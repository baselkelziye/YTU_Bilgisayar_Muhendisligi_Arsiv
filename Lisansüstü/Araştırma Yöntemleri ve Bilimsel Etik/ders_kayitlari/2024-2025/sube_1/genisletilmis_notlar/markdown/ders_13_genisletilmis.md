# Ders 13 Genişletilmiş Notu: Öğrenci Proje Önerisi Sunumları: Yapay Zekâ Destekli Atık Ayrıştırma, İş Güvenliği İzleme ve Öğrenci Dikkat Takibi

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Oturumun Yapısı
- 2. Birinci Proje: Yapay Zekâ ve Çoklu Sensörle Atık Ayrıştırma
- 3. Birinci Projeye Yöneltilen Soru
- 4. İkinci Proje: Yapay Zekâ ve Büyük Veri Destekli Gerçek Zamanlı İş Güvenliği İzleme
- 5. İkinci Projeye Yöneltilen Soru
- 6. Üçüncü Proje: Öğrenci Dikkat ve Duygu Durumu Takibi
- Örnek Sorular
- Dersin Toparlaması

## 1. Oturumun Yapısı

Bu ders çevrim içi (Zoom) bir oturumdur ve öğrenci gruplarının dönem boyunca hazırladıkları araştırma projelerini sunduğu haftalardan biridir. Projeler TÜBİTAK proje önerisi biçiminde hazırlanmıştır; slaytlarda başvuru formundaki iş paketi tablosu, iş-zaman çizelgesi ve yaygın etki tabloları kullanılır. Oturumda üç grup sunum yapar. Oturumu yürüten hoca ilk iki sunumun sonunda kısa sorular sorar.

Sunumlar bir proje önerisinin standart akışını izler:

- Proje özeti ve problem tanımı
- Özgün değer (mevcut çözümlerle karşılaştırma)
- Amaç ve hedefler
- Yöntem
- Proje yönetimi: iş paketleri, iş-zaman çizelgesi, risk yönetimi, araştırma olanakları
- Yaygın etki: bilimsel, ekonomik ve toplumsal etkiler, çıktıların paylaşılması

Bu not sunumların teknik içeriğini genel ifadelerle aktarır. Sunan öğrencilerin kişisel bilgileri nota alınmamıştır.

## 2. Birinci Proje: Yapay Zekâ ve Çoklu Sensörle Atık Ayrıştırma

### 2.1 Problem

Projenin adı "Dijital atık ayırma ve yapay zekâ algılamalarıyla geri dönüşüm süreçlerinin iyileştirilmesi"dir. Proje, yapay zekâ, görüntü işleme ve sensör teknolojilerinin bir araya getirilmesiyle daha verimli ve sürdürülebilir bir atık yönetim sistemi kurmayı ele alır.

Grup problemi şu gözlemlerle ortaya koyar:

- Şehirleşme ve nüfus artışıyla atık miktarı ciddi biçimde artmıştır.
- Türkiye'de atık ayrıştırma hâlâ büyük ölçüde el emeğiyle yapılmaktadır; bu, verimi ve doğru sınıflandırmayı sınırlar, geri dönüştürülebilir malzemenin bir kısmı kaybolur.
- Grubun aktardığı değerlere göre Türkiye'de geri kazanım oranı yaklaşık %30, AB ortalaması yaklaşık %59'dur. Grup bu farkı otomasyon ve sensör destekli sistemlerin önemine bağlar.
- Otomatik sistemlerde bile önemli oranda insan müdahalesi gerekebilmektedir. <!-- BELİRSİZ: Altyazıda "%30-60 oranında 50 müdahale" geçiyor; oran ve müdahale ifadesi tam anlaşılmıyor. -->
- İnsanlar tek tür atıkta yaklaşık %90 başarı sağlarken yapay zekâ destekli karma atık ayrıştırmada bu oran %95-99'a çıkabilmektedir.
- Atık işleme sırasında oluşan toksik gaz ve kimyasallar çalışanlar için sağlık riski oluşturur.

Ardından iki grafik gösterilir: biri ABD'deki, diğeri Türkiye'deki atık bertaraf yöntemlerinin dağılımı. Grubun anlatımına göre ABD'de geri kazanım ve geri dönüşümün toplamı %50'yi aşarken Türkiye'de atığın yaklaşık %67'si depolama (gömme) yöntemiyle bertaraf edilmektedir. Proje bu farkı azaltmayı hedefler.

### 2.2 Özgün değer

Özgün değer slaytı üç başlık içerir (ekrandan, 00:15:00):

- **Entegrasyon:** Farklı teknolojilerin uyum içinde çalışması ile optimum süreç.
- **Yenilikçi algılama sistemleri:** Gelişmiş sensör ve görüntü işleme teknolojileriyle atıkların hızlı ve doğru biçimde sınıflandırılması.
- **Süreç iyileştirme:** Manuel yöntemlere göre daha verimli ve sürdürülebilir bir yapı.

Grup bunu sözlü olarak açar. Geleneksel kamera kullanımının ötesinde kızılötesi, optik ve manyetik sensörler birlikte değerlendirilir (çoklu sensör entegrasyonu). Atığın içinde yanıcı sıvı varsa kızılötesi sensör bunu tespit edebilir; metal içeren atıkları manyetik sensörler ayırır. Sistem, farklı geri dönüşüm tesislerine ve sektörlere uyarlanabilen modüler bir yapıda tasarlanır; böylece kurulum maliyeti ölçeklenebilir olur. Literatürde gelişmiş yapay zekâ ve sensörlerle %95'in üzerinde ayrıştırma doğruluğu gösterildiği, projenin bu eşiği daha da yukarı taşımayı hedeflediği belirtilir.

Mevcut sistemlerle karşılaştırma tablosunda dört ölçüt kullanılır:

- **Sensör kullanımı:** Rakip sistemler çoğunlukla tek sensör kullanırken bu projede kızılötesi, optik ve manyetik sensörler aynı anda devrededir.
- **Yapay zekâ ve algoritma:** Rakipler temel düzeyde sınıflandırma yaparken proje derin öğrenme modelleriyle çok sayıda atık türünü birlikte tanımayı hedefler.
- **Uyarlanabilirlik:** Sabit düzenek yerine ekleme-çıkarma yapılabilen modüler yapı.
- **Kurulum maliyeti:** Ölçeklenebilir yapı sayesinde daha düşük ilk yatırım.

### 2.3 Amaç ve hedefler

- Yapay zekâ, optik sistemler ve sensörlerin entegre kullanımını sağlamak.
- Manuel iş gücüne duyulan ihtiyacı azaltmak; çalışan güvenliğini ve iş sağlığını iyileştirmek.
- Türkiye'deki yaklaşık %30'luk geri dönüşüm oranını AB ortalaması olan %59'un üzerine çıkarmak.
- Ulusal ve küresel geri dönüşüm politikalarına katkı sağlayacak örnek bir çözüm modeli geliştirmek.
- Atıkları daha doğru sınıflandırarak çevresel ve ekonomik fayda yaratmak: daha temiz çevre, daha düşük maliyet, daha az enerji tüketimi, daha güvenli çalışma koşulları.

### 2.4 Yöntem: bileşenler ve makine öğrenmesi

"Proje Tanımı ve Amaç" slaytında (ekrandan, 00:20:00) proje amacı şöyle verilir: atıkların yapay zekâ desteğiyle otomatik olarak ayrıştırılması için bir geri dönüşüm sistemi geliştirmek; sensörler, görüntü işleme teknolojileri ve ayrıştırma makineleriyle verimlilik sağlamak.

Kullanılacak bileşenler: atık taşıma bandı (literatürde konveyör bant), özel tasarlanmış ayırma makineleri, sensörler, kamera sistemleri ve elektronik kontroller. Grup, mevcut ayırma makinelerine kendi sensörlerini ve yapılarını ekleyerek daha küçük alanda daha çok iş yapmayı hedefler. Projenin katkısı, mekanik ayırma makineleri ile kendi geliştirecekleri yapay zekâ yazılımını tek bir yapıda birleştirmektir.

Aynı slayttaki üç sütun:

| Kütüphaneler | Model mimarileri | Model başarı değerlendirme |
|---|---|---|
| TensorFlow | EfficientNet | ImageNet |
| PyTorch | MobileNetV2 | Veri seti |
| | ResNet | |
| | VGG | |

Model seçiminde ana ölçüt, insandan daha hızlı ama doğruluğu düşürmeden çalışmaktır. EfficientNet sınıflandırma çalışmalarında literatürde sık kullanıldığı ve kullanılacak donanımda saniyede daha çok ve daha doğru algılama sağlayacağı düşünüldüğü için ilk önceliktir; MobileNet, ResNet ve VGG alternatiftir. Bunlar yeterli olmazsa modeller özelleştirilecek ya da sıfırdan eğitilecektir.

Sistemin farklı ölçeklerde ve alanlarda çalışabilmesi için genelleme yeteneğinin yüksek olması gerekir. Bu nedenle model önce ImageNet üzerinde eğitilecek, ardından açık kaynak atık veri setleri ve grubun toplayacağı verilerle transfer öğrenme yoluyla probleme uyarlanacaktır.

> **Ek bilgi (derste anlatılmadı):** Transfer öğrenmede büyük ve genel bir veri setinde (ör. ImageNet) eğitilmiş bir modelin öğrendiği görsel özellikler yeni bir göreve aktarılır. Genellikle modelin son katmanları yeni sınıflara göre değiştirilir ve alana özgü daha küçük bir veri setiyle ince ayar yapılır. Bu yöntem az veriyle daha iyi başarım ve daha kısa eğitim süresi sağlar.

Slayttaki akış diyagramı ("Makine Öğrenimi Süreci") beş kulvardan oluşur: veri seti toplama, veri seti işleme, model oluşturma, model değerlendirme, sonuçlar. Diyagramdaki adımlar kabaca şöyledir (ekrandan, 00:20:00; küçük yazılar tam okunmuyor):

```text
Veri seti topla
-> Hangi kütüphane? (TensorFlow / PyTorch / diğer)
-> Hangi algoritma? (Keras / ResNet / VGG / diğer)
-> Toplanan veri seti ile model eğit
-> Plastik, cam, kumaş ve metal gibi nesneleri algıla
-> Başarılı mı?
     evet  -> modeli kaydet -> sonuçlar
     hayır -> algoritmaları ve kütüphaneleri ayarla / yeni algoritma ve kütüphane kullan
              -> yeniden eğit -> yeniden algıla -> Başarılı mı? (döngü)
```

Grup bu sürecin geri beslemeli bir döngü olduğunu vurgular: istenen başarım elde edilmezse diğer mimariler denenir, veri setinde değişiklik varsa ele alınır. Değerlendirmede referans nokta, yalnız kamera açısından %95 doğruluktur; bunun üstüne çıkılıp çıkılamadığına bakılacaktır.

### 2.5 İzleme arayüzü

Sistem çalışırken sensörlerden, geri dönüşüm oranlarından ve enerji tüketiminden çok miktarda veri gelecektir. Bunları izlemek için kullanıcı dostu bir web arayüzü planlanır. Arayüzden donanım kontrol edilebilecek, istatistikler alınabilecek ve hatalar analiz edilebilecektir. Modeller tesisin ömrü boyunca bu istatistiklerle beslenerek geliştirilmeye devam edecektir.

### 2.6 İstatistiksel yöntemler ve sensör verisinin yorumlanması

Slayttaki ifade (ekrandan, 00:25:00): "Regresyon analizi, faktör analizi ve varyans analizi gibi yöntemlerle atık ayrıştırma süreçlerinin optimizasyonu."

Grup gerekçeyi şöyle açıklar: sensörler yalnız veri sağlar, "bu bir plastiktir" gibi bir yanıt vermez. Örneğin ışığın kırılma indisini ölçen bir optik sensörün ölçümünün hangi faktörlere bağlı olduğu ve hangi atık sınıfları için ayırt edici olduğu bu analizlerle belirlenecektir. Kızılötesi sensör, patlayıcı ya da yanıcı maddelerin kimyasal özelliklerine duyarlıdır. Grubun verdiği örnek: içinden su içilip atılan bir plastik bardağın içinde ne olduğu bugünkü otomasyon sistemlerinde belirlenemediği için bu tür atıklar, patlayıcı madde olma olasılığı dışlanamadığından geri dönüşüme sokulmadan ayrılmaktadır. Grup, kızılötesi sensörlerin bu amaçla kullanımının literatürde yeni araştırıldığını belirtir ve kamerayla birlikte kullanıldığında bu atıkların geri kazanılabileceğini savunur.

> **Ek bilgi (derste anlatılmadı):** Varyans analizi (ANOVA), bir ölçümün ortalamasının iki ya da daha fazla grup arasında anlamlı biçimde farklı olup olmadığını test eder; burada örneğin bir sensör ölçümünün atık sınıflarına göre farklılaşıp farklılaşmadığını sınamak için kullanılabilir. Faktör analizi, çok sayıda ölçülen değişkeni daha az sayıda gizil faktörle özetler. Regresyon analizi ise bir çıktı değişkenini girdi değişkenleriyle ilişkilendiren bir model kurar.

Görüntü modeli ve sensör verisine dayalı diğer modeller, makine öğrenmesindeki topluluk (ensemble) yöntemiyle birleştirilecektir: tek bir modele dayanmak yerine bütün modellerin yanıtları karşılaştırılarak, kameranın tek başına ayırt edemeyeceği, tıpatıp aynı görünen atıklar da (yanıcılık faktörü dahil) daha yüksek doğrulukla ayrıştırılacaktır.

### 2.7 Tesiste kullanılacak makineler

Slaytta altı makine gösterilir (ekrandan, 00:25:00) ve grup bunları akış sırasıyla anlatır:

- **Poşet açma makinesi:** Atıklar tesise poşetler içinde geldiği için önce poşetlerin açılması gerekir.
- **Trommel elek:** Farklı boyutlarda delikleri olan, boru hattı biçiminde dönen bir elek. Atıklar deliklerden geçerken boyutlarına göre mekanik olarak sınıflandırılır.
- **Eddy akım ayrıştırıcısı:** Manyetik ayırmada bütün metaller çekilir; farklı akım değerleriyle farklı metal türleri ayrı ayrı çekilerek ayrı ayrı geri kazanılabilir.
- **Balistik ayrıştırıcı:** Plastiklerin farklı türleri farklı dönme açısı, atalet ve ivmeye sahiptir; balistik ayrıştırıcı bu özelliklere göre atıkları farklı hatlara yönlendirir.
- **Optik ayrıştırıcı:** Normalde yalnız kamerayla algılama yapar; projede kızılötesi ve ışık sensörleri de eklenerek özelleştirilecek, en sonda robot kollarla ayrıştırma yapılacaktır.
- **Presleme makinesi:** Plastik, kumaş gibi atıkları sıkıştırarak taşıma ve depolama maliyetini azaltır.

### 2.8 Tesis yerleşim planı

Grup basit bir tesis yerleşim planı önerir. Atık bir uçtan girer, sırasıyla makinelerden geçer; aralarda optik sistemler ve robot kollar bulunur. Yapı modülerdir: örneğin küçük bir alanda yalnız plastik ve metal ayrıştırılacaksa trommel eleğe gerek yoktur, bu makine çıkarılarak sistem çalışmaya devam eder. Hatlar paralelleştirilerek anlık işleme kapasitesi artırılabilir.

### 2.9 İş paketleri

Proje süresi 24 ay olarak planlanmış ve süreç 8 iş paketine ayrılmıştır. İş paketi tablosu (ekrandan, 00:30:00):

| İP | İş paketi | Hedef |
|---|---|---|
| 1 | Proje yönetimi, proje hedeflerinin belirlenmesi ve iş akışlarının analizi | Projenin planlanması, organize edilmesi ve yönetilmesi |
| 2 | Görüntü işleme yöntemi ile atıkların algılanması | Atıkların görüntü işleme teknikleriyle doğru sınıflandırılması ve miktarının belirlenmesi |
| 3 | Elektrik, sensör ve otomasyon sistemlerinin tasarımı ve entegrasyonu | Verimli ve güvenilir elektrik, sensör ve otomasyon sistemleri tasarlamak ve projenin gereksinimlerine uygun entegre etmek |
| 4 | Yazılım ve donanım entegrasyonunun sağlanması | Cihazların haberleşmesi, uygun arayüzler, özelleştirilmiş yazılım, sensör ve veri toplama araçlarının entegrasyonu |
| 5 | Fabrika düzeni ve iş akışlarının optimizasyonu | Tesis, ayrıştırma araçları, iş istasyonları (bantlar), taşıma ve depolamanın fiziksel konum ve performans açısından koordinasyonu |
| 6 | Üretim süreçlerinin verimlilik analizi ve iyileştirilmesi | Sürecin anlaşılması, verimlilik sorunlarının tanımlanması ve iyileştirme önerileri |
| 7 | Sistem takibi için arayüz oluşturulması | Donanım takibi ve işletme sürecinin yönetimi için arayüz |
| 8 | Ekipmanların enerji verimliliğini sağlamak için optimizasyon çalışmaları | Enerji tüketimini ve işletme maliyetlerini düşürmek, çevresel etkileri azaltmak |

Sözlü anlatımdan ek ayrıntılar:

- İP 1 başlangıç adımıdır; kapsam, iş akışları, zaman çizelgesi, risk yönetimi ve ilerleme takibi burada belirlenir; süresi 4 ay.
- İP 2 kameralar ve derin öğrenme teknikleriyle farklı şekil ve boyuttaki atıkların sınıflandırılmasıdır; süresi 5 ay; ilk aşamada ResNet gibi bir derin öğrenme modeli kullanılması öngörülür.
- İP 3 bir önceki iş paketi sürerken başlar ve toplam 6 ay sürer. Sensörlerden alınan veriler motor sürücüler aracılığıyla bant hareketini yönetir; kontrol için programlanabilir denetleyiciler kullanılacaktır. <!-- BELİRSİZ: Altyazıda "PIC gibi kontrolcüler" geçiyor; PIC mikrodenetleyici mi PLC mi kastedildiği anlaşılmıyor. -->
- İP 4 grubun en önemli gördüğü iş paketidir: donanım ile yazılım arasındaki iletişimi, veri ve malzeme akışını yönetir. Raspberry Pi ve OpenCV gibi teknolojilerin kullanılması öngörülür.
- İP 5 iki ayrı dönemde yürütülecek, toplam 7 ay sürecektir; tesis yerleşimi, bant yerleşimleri ve ayrıştırma istasyonlarının sıralaması ele alınır.
- İP 6'da makine parkının iyileştirilmesi ve bakım planları dahil operasyonel verimlilik artırılır.
- İP 7'de tesisin çalışma durumunu ve performans raporlarını gösteren bir web arayüzü geliştirilir; kesintisiz çalışma için bir güç altyapısı öngörülür. <!-- BELİRSİZ: Altyazıda "ABS altyapısı" geçiyor; büyük olasılıkla kesintisiz güç kaynağı (UPS) kastediliyor. -->
- İP 8'de proses hızı ve performansı korunarak enerji tüketimi azaltılır; web tabanlı bir enerji yönetim sistemiyle tasarruf ve maliyet izlenir.

### 2.10 Risk yönetimi ve araştırma olanakları

Grup altı risk belirlemiş ve her biri için B planı hazırlamıştır:

| Risk | B planı |
|---|---|
| Kullanılan algoritma ve teknolojilerin yeterli hız ve doğruluğu gösterememesi | Farklı parametrelerle modeli iyileştirmek |
| Model veriminin düşük olması | Farklı model seçenekleri (bir önceki riske benzer çözüm) |
| Sensörlerin hatalı ya da sistemle uyumsuz olması | Önceden entegrasyon testleri, farklı ve yedek sensörler |
| Elektrik kesintileri ve güç dalgalanmaları | Regülatör gibi ekipmanlarla kesinti süresini ve arızayı en aza indirmek |
| Ekipman arızaları ve onarım gecikmeleri | Sürekli takip ve düzenli bakım |
| Veri kaybı ve güvenlik açıkları | Düzenli periyotlarla yedekleme, güvenlik açıklarının tespiti, sürekli destek |

Araştırma olanakları olarak dizüstü ve masaüstü bilgisayarlar, kameralar ve kızılötesi, sıcaklık gibi sensörler ile TensorFlow ve Python gibi yazılım araçları sayılır. <!-- BELİRSİZ: Altyazıda "4 adet dizüstü, 4 adet basaüstü kamera, kızıl ötesi, basaç, sıcaklık" geçiyor; ekipman listesi ve sayıları tam anlaşılmıyor, "basaç" büyük olasılıkla basınç sensörü. -->

### 2.11 Yaygın etki

Yaygın etki tablosu üç sütundan oluşur (ekrandan, 00:35:00):

| Bilimsel/Akademik | Ekonomik/Ticari/Sosyal | Araştırmacı yetiştirilmesi ve yeni projeler |
|---|---|---|
| Proje süresince 2 makale ve 1 bildiri hedefi: Ulusal Çevre Bilimleri Araştırma Dergisi (UCBAD), Sürdürülebilir Çevre Dergisi, Ulusal ve Uluslararası Çevre Mühendisliği Kongresi | Maliyet azaltma, artan gelir, yerel ve uluslararası rekabet gücü; yeni iş modelleri (endüstriyel ortaklıklar, marka itibarı); artan çevre bilinci, istihdam fırsatları, sosyal faydalar | Disiplinlerarası deneyim, teknoloji kullanımı; pilot projeler, fonlar ve işbirlikleri, eğitim programları, yeni uygulama alanları |

Grup dergi ve kongreyi, ön araştırmasında yararlandığı makale ve bildirilerin bu yayın organlarından gelmesi nedeniyle seçtiğini açıklar. Ekonomik açıdan otomatik ayrıştırmayla iş gücü, enerji ve maliyet düşecek, ham madde geri kazanımı artacak; geri dönüştürülebilir malzemenin daha etkin ayrıştırılmasıyla satış ve lisanslama yoluyla yeni gelir kaynakları oluşabilecektir. Proje çevre, yazılım, bilgisayar ve endüstri mühendisliğine dokunduğu için disiplinlerarası bir deneyim sunar; farklı belediyelerle pilot projeler ve ulusal ya da Avrupa fon programları (ör. TÜBİTAK, Horizon Europe) yoluyla genişletilebilir.

Toplumsal açıdan doğru ayrıştırma, çevre kirliliğinin azalması ve enerji tasarrufu doğrudan etkilerdir; geri dönüşüm bilincinin yaygınlaşması dolaylı bir etkidir. Ulusal güvenlik açısından enerji verimliliği ve kaynak tasarrufu stratejik alanlarda dışa bağımlılığı azaltır. Grup etkilerin büyük kısmının proje sonrasında ortaya çıkmasını bekler: çevresel iyileşme ve toplumsal farkındalığın proje sonrası ilk 6 ayda, ekonomik etkilerin ise yaklaşık bir yıl içinde kademeli olarak hissedilmesi öngörülür.

Çıktıların paylaşılması tablosu (ekrandan, 00:40:00):

| Etkinlik türü | Paydaş / olası kullanıcılar | Zaman |
|---|---|---|
| Toplantı | İlgili belediyeler | 12. ve 24. aylarda |
| Ulusal ve uluslararası konferans sunumu | Ulusal ve Uluslararası Çevre Mühendisliği Kongresi | 12. ayda |
| Ulusal ve uluslararası yayın | UCBAD, Sürdürülebilir Çevre Dergisi | 10. ve 20. aylarda |
| Araştırma raporu | Çevre, Şehircilik ve İklim Değişikliği Bakanlığı ve ilgili belediyeler | 24. ayda |
| Web sayfası ve sosyal medya | Ülke geneli (çevre kirliliği ve atık süreci bilinci) | Proje boyunca ve proje bitiminden 1 yıl sonrasına kadar |

## 3. Birinci Projeye Yöneltilen Soru

**Soru:** Sunumda hedef olarak %95 gibi bir skor ve bunun üzerine çıkmak belirtildi. Bu değer nasıl belirlendi?

**Cevap:** Grup, açık kaynak projeleri incelediklerini ve bu alandaki çalışmalarda belirli bir sınıf kümesinde ortalama en fazla %95 civarında doğruluğa ulaşıldığını gördüklerini söyledi. Veri setini genişleterek, modeli değiştirerek ve diğer sensörleri de kullanarak bu değeri geçmeyi hedefliyorlar. Geri dönüşüm oranı tarafında ise en yüksek oranlardan birinin tam otomatik sistemle yaklaşık %70 olduğunu, AB ortalamasının %59 olduğunu ve bunların üstüne çıkmayı hedeflediklerini ekledi.

**Soru:** Bu skorlara proje metninde yer verdiniz mi?

**Cevap:** Grup, bir dokümantasyonlarının bulunduğunu, sunum görsele hitap etsin diye rakamlara az yer verdiklerini, ayrıntıların proje belgesinde, iş paketleri bölümündeki grafikte ve özette bulunduğunu söyledi.

## 4. İkinci Proje: Yapay Zekâ ve Büyük Veri Destekli Gerçek Zamanlı İş Güvenliği İzleme

### 4.1 Proje özeti ve amaç

Proje özeti slaytı (ekrandan, 00:45:00) şöyledir: çalışma, iş yerlerinde iş güvenliği ihlallerini ve ekipman arızalarını gerçek zamanlı tespit edebilecek yapay zekâ destekli bir sistem geliştirmeyi amaçlar. Kamera görüntüleri ve sensör verileri analiz edilerek tehlikeli davranışlar, koruyucu ekipman eksiklikleri ve ekipman arızaları hızla tespit edilecektir. YOLOv5 ve YOLOv8 nesne algılama algoritmalarıyla tehlikeler belirlenirken Transformer tabanlı mimari zaman serisi verilerinde örüntü analizi yapacaktır. Apache Kafka ile veri akışı optimize edilecek, kullanıcı dostu bir dashboard ile ihlaller ve riskler görselleştirilecektir. Temel amaç iş kazalarını azaltmak ve işletme verimliliğini artırmaktır.

### 4.2 Özgün değer

Grup kendi yaklaşımını benzer projelerle karşılaştırır. Kendi sisteminde sabit kameralardan yüksek çözünürlüklü görüntüler alınır; en yakın rakiplerden birinin drone ile düşük çözünürlüklü fotoğraflar kullandığını belirtir. Zero-shot detection ve active learning birlikte kullanılır; active learning, sistemi sürekli daha yüksek kaliteye taşıyan bir yöntem olduğu için seçilmiştir. Ek olarak bir dashboard ve iş sağlığı-güvenliği birimlerine SMS ve telefonla bildirim gönderen bir mekanizma planlanır. <!-- BELİRSİZ: Altyazıda "farklı projelerde Age Yolo'nun kullanıldığını" geçiyor; hangi YOLO sürümü ya da türevi kastedildiği anlaşılmıyor. -->

### 4.3 Transformer tabanlı örüntü analizi

Sabit kameralardan gelen veriler sıralı (zaman serisi) veridir. Transformer tabanlı mimari bu verilerde örüntü tanıma yapacak; örüntü analizi burada anomali tespiti anlamına gelir. Amaç, anomali tespitiyle ihlalleri hızla bulmak ve ilgili birimlere, olay büyümeden önleyici bildirimler göndermektir.

### 4.4 Büyük veri altyapısı ve sunucular

Birden çok firmadan veri toplanacağı için çok miktarda anlık verinin işlenmesi gerekir. Büyük veri uygulamalarında genellikle AWS ya da Azure gibi bulut altyapıları kullanılır; grup ise güvenilirlik ve depolama maliyeti nedeniyle sunucuları kendisi kurmayı seçmiştir. Uygun fiyatlı oldukları için HP'nin 11. nesil sunucuları tercih edilmiştir. Sunucuların sanallaştırılması için Proxmox Virtual Environment kullanılacaktır: bu yazılım sunucuyu daha küçük sanal makinelere böler, örneğin 256 GB bellekli bir sunucuyu 16 GB'lık birden çok sanal bilgisayara ayırır.

"Veri Yönetimi ve Depolama Altyapısı" slaytı (ekrandan, 00:50:00): veri yönetimi için Apache Kafka ve Zookeeper tabanlı ölçeklenebilir bir sistem tasarlanmış, veri akışları Kafka'nın topic ve partition mekanizmalarıyla optimize edilmiştir. Kameralardan alınan gerçek zamanlı görüntü verileri Kafka ile toplanıp zero-shot detection ve active learning teknikleriyle YOLO modelleri eğitilecektir. Depolama için HPE ProLiant DL380 Gen11 sunucusunda RAID-10 yapılandırmalı, 7.68 TB SSD tabanlı bir altyapı kullanılacaktır; SSD'ler hızlı okuma/yazma ve düşük gecikmeyle veri güvenliğini ve gerçek zamanlı işleme kapasitesini artıracaktır.

Kafka'nın çalışma biçimi yayınla-abone ol (publish-subscribe) modeliyle anlatılır: veriler topic'lere yazılır, veri isteyen firmalar ilgili topic'e abone olur. Örneğin sunucuda işlenen görüntüde bir inşaat alanında baretsiz çalışan biri tespit edilirse bu sinyal topic'e gönderilir ve o topic'i izleyen firma iş sağlığı-güvenliği uyarısını doğrudan alır.

Depolama ayrıntıları: her sunucuda yerleşik 4 SSD vardır, buna ek olarak 4 SSD daha takılabilir; SSD'ler 7.68 TB'lıktır. Bütçe nedeniyle üç sunucu seçilmiştir.

> **Ders sonrası not:** Bir öğrenci görüntü verilerinin Apache Hadoop'un dağıtık dosya sistemi HDFS ile farklı bilgisayarlarda depolanacağını söyledi; aynı dakikalarda ekranda duran slaytta ise "Hadoop HDFS yerine SSD tabanlı bir yapı tercih edilerek" yazıyor (ekrandan, 00:50:00). Sunumdaki bu çelişki kayıtta giderilmedi; büyük olasılıkla raporun son sürümünde HDFS'ten vazgeçilmiştir.

> **Ek bilgi (derste anlatılmadı):** RAID-10, diskleri önce ikişer ikişer aynalayıp (RAID-1) sonra bu aynalı çiftler üzerinde veriyi şeritleyen (RAID-0) bir yapılandırmadır. Bir diskin arızasında veri kaybolmaz ve okuma/yazma hızı artar; buna karşılık kullanılabilir kapasite toplam ham kapasitenin yarısıdır.

### 4.5 Model eğitimi ve başarım ölçümü

İlk aşamada veriler etiketli olmayacaktır. İlk etiketleme zero-shot detection ile yapılacak, model eğitildikten sonra başarımı düşükse ya da daha da artırılmak isteniyorsa active learning ile sürekli öğrenmeye devam edilecektir.

İki YOLO sürümü birlikte seçilmiştir. YOLOv5 literatürde yaygın kullanılmış, başarısı kanıtlanmış bir modeldir. YOLOv8 daha yenidir ve başarı oranı daha yüksektir, ama altyapısında eksikler olabilir; sorun çıkarsa YOLOv5 ile devam edilecektir. Grup bu iki modeli diğer YOLO sürümlerinden ayıran özelliğin hız ve doğruluk dengesi olduğunu söyler.

Doğruluk; recall, precision ve F1 skoru gibi klasik makine öğrenmesi ölçütleriyle analiz edilecek, sonuca göre iyileştirme yapılacaktır.

> **Ek bilgi (derste anlatılmadı):** Precision (kesinlik), modelin "ihlal" dediği örneklerin ne kadarının gerçekten ihlal olduğunu; recall (duyarlılık), gerçek ihlallerin ne kadarının yakalandığını ölçer: $\text{Precision} = \frac{TP}{TP+FP}$, $\text{Recall} = \frac{TP}{TP+FN}$. F1 skoru ikisinin harmonik ortalamasıdır: $F_1 = \frac{2 \cdot \text{Precision} \cdot \text{Recall}}{\text{Precision} + \text{Recall}}$. İş güvenliği gibi kaçırılan olayın pahalı olduğu uygulamalarda recall özellikle önemlidir.

### 4.6 Erken uyarı, görselleştirme ve güvenlik

Sistem proaktif ve eş zamanlı bir erken uyarı sistemi olacaktır: bir güvenlik ihlali tespit edildiğinde kullanıcı SMS, e-posta ya da dashboard üzerinden hemen bilgilendirilir. Raporlama bir görselleştirme aracıyla dashboard üzerinden yapılacaktır. <!-- BELİRSİZ: Altyazıda "Ki bana gibi görselleştirme araçları" geçiyor; büyük olasılıkla Kibana kastediliyor. -->

Güvenlik iki katmanda ele alınır:

- **Fiziksel güvenlik:** Sunucularda parmak izi, göz okuyucu gibi biyometrik erişim kontrolü, şifreleme sistemleri ve 24 saat gözetim.
- **Siber güvenlik:** Verilerin SSL/TLS ile şifreli gönderilmesi, güvenlik duvarları, IDS ve IPS. Bu sistemler ağ trafiğini izler; olumsuz bir durumda IDS uyarı mesajı gönderir, IPS ise ayrıca saldırıyı yapan trafiği durdurarak önlem alır.

### 4.7 İş-zaman çizelgesi

İş-zaman çizelgesi (ekrandan, 00:55:00) 36 aylık bir takvim üzerinde beş iş paketi gösterir:

| İP | İş paketi | Başarıdaki önemi (%) | Aylar |
|---|---|---|---|
| 1 | Altyapı ve sistem kurulumu | 30 | 1-14 |
| 2 | Veri toplama ve yönetimi | 10 | 15-28 |
| 3 | Model geliştirme ve eğitim | 30 | 18-31 |
| 4 | Erken uyarı sistemi ve görselleştirme | 10 | 23-36 |
| 5 | Sürekli iyileştirme ve optimizasyon | 20 | 23-36 |

Her iş paketi 14 ay sürer ve önem yüzdelerinin toplamı 100'dür (python ile kontrol edildi). Çizelgede iş paketleri kısmen örtüşür: veri toplama sürerken model geliştirme başlar, son iki iş paketi paralel yürür.

Sözlü anlatıma göre altyapı ve sistem kurulumu, sistemin endüstriyel ortama bağlı çalışacağı için kritik görülmüş ve 14 ay ayrılmıştır. Veri toplama, yapay zekâ modelinin çalışması için temel kabul edilir ("verisiz bir yapay zekâ modeli düşünülemez"). Model geliştirme paketinde toplanan verilerle modeller eğitilip endüstriyel kullanıma hazırlanır. Erken uyarı sistemi can ve mal kayıplarını önlemeye yöneliktir; son pakette endüstriyel ortamdaki gelişmelere göre optimizasyon ve iyileştirme yapılır.

### 4.8 Yaygın etki ve araştırma olanakları

Grup projenin toplumsal, ekonomik ve ulusal güvenlik etkilerini sıralar:

- **Toplumsal:** Asıl odak insan sağlığı ve can güvenliğidir; endüstriyel ortamlarda çalışanların güvenliği artar, iş sağlığı ve güvenliği kültürünün yaygınlaşmasıyla çalışanların ve işverenlerin refahı artar, sürdürülebilir çevre ve enerji yönetimi desteklenir.
- **Ekonomik:** Slaytta inşaat, üretim ve madencilik yazılıdır, ama sistem başka sektörlerde de iş güvenliği süreçlerini iyileştirebilir; teknoloji tabanlı istihdam ve ürünün ihracat potansiyeli bir gelir kaynağı olabilir.
- **Ulusal güvenlik:** Büyük veri ve yapay zekâ projelerinde siber güvenliğe önem verilmesi ulusal siber güvenliği güçlendirir ve ekonomik kayıpları azaltır.

Araştırma olanakları olarak üniversitenin yapay zekâ ve veri analitiği laboratuvarının altyapısından veri işleme, model eğitimi ve başarım değerlendirmesi için yararlanılacağı belirtilir. Proje çıktılarının yüksek lisans ve doktora tezlerine katkı sunması ve uluslararası işbirliği projelerine temel oluşturması beklenir.

## 5. İkinci Projeye Yöneltilen Soru

**Soru:** Bilimsel makale gibi bir yayın planınız var mıydı?

**Cevap:** Grup yayın planının raporda yer aldığını, sunuma eklemediklerini söyledi. Literatür taramasında aynı problemin büyük veri kullanmayan ya da yalnız inşaat çalışanlarına yönelik sürümlerini gördüklerini, kendi katkılarının büyük veriyle birlikte zero-shot learning ile ilk etiketleme ve active learning ile farklı modeller eğitilerek hem daha başarılı hem de çalışılan ortama uyum sağlayan bir sistem kurmak olduğunu anlattılar: firmaya ilk kurulum yapıldığında elde eğitilmiş bir model yoktur; kameralardan gelen veri önce zero-shot learning ile etiketlenir, etiketlenen veri mevcut verinin üzerine eklenir ve active learning ile yeni modeller eğitilir. Bir başka grup üyesi, literatürdeki birçok projede endüstriyel ortamlarda zaten bulunan sabit güvenlik kameralarının görüntüleri kullanılırken siber güvenlik denetiminin bulunmadığını, bu eksikliği gördükleri için projeye siber güvenlik ve altyapı tabanlı bir sistem eklediklerini belirtti.

## 6. Üçüncü Proje: Öğrenci Dikkat ve Duygu Durumu Takibi

### 6.1 Problem ve amaçlar

Üçüncü proje "öğrenci devamlılık takibi ve duygu durumu izleme için görüntü işleme ve derin öğrenme tabanlı bir sistem tasarımı"dır. Sunan öğrenci, eğitimin bir ülkenin gelişmesindeki önemini ve verimi düşüren unsurların tespit edilip çözülmesinin öğrencilere olumlu etkisini problem olarak koyar. Proje yapay zekâ teknolojileriyle öğrencilerin öğrenme verimini artırmayı hedefler.

Amaçlar:

- Öğrencilerin derse dikkat düzeyini analiz ederek dersin hangi bölümlerinde dikkatin dağıldığını tespit etmek.
- Öğretmenlerin, anlatımlarındaki değişikliklerin öğrenci dikkatini nasıl etkilediğini görerek anlatım tekniklerini iyileştirmelerine yardımcı olmak.
- Sınıfta dikkat dağınıklığına yol açabilecek unsurların tespit edilip çözülmesine yardımcı olmak.

Hedefler:

- Ders sırasında öğrencilerin duygularını, baş hareketlerini ve nereye ne kadar baktıklarını ölçerek derse ilgilerini analiz edebilen bir yapay zekâ modeli geliştirmek.
- Bu modelle bir ders kaydında öğrencinin hangi zaman aralıklarında dikkatinin dağıldığını tespit eden bir sistem geliştirmek.
- Modeli gerçek ders kayıtlarında kullanarak doğruluğunu artırmak ve eğitim alanındaki yapay zekâ çalışmalarına katkı sağlamak.

### 6.2 İş paketleri ve yöntem

İş paketleri sırasıyla şöyledir:

- Görüntüleri toplayıp modele beslenmeye hazır hale getiren bir modülün geliştirilmesi.
- Toplanan görüntülerin etiketlenerek bir veri seti oluşturulması.
- Duygu tespit sisteminin geliştirilmesi.
- Bakış tespit sisteminin geliştirilmesi.
- İki sistemin çıktısından öğrencinin dikkatini tahmin eden algoritmanın geliştirilmesi.
- Testler ve proje çıktılarının analizi.

Görüntüler hem önceden kaydedilmiş videolardan hem canlı görüntü akışından elde edilecektir. Testler kademeli yapılacaktır: önce dersten bağımsız görüntülerle modeller eğitilip sınanacak, sistem tamamlandığında gerçek ders ortamından alınan video kayıtları, en son da canlı görüntüler kullanılacaktır.

Metodoloji slaytındaki tanımlar (ekrandan, 01:05:00):

- **Duygu tespit sistemi:** Görüntüdeki yüzler tespit edilir ve farklı duygulardaki yüz ifadeleriyle eğitilmiş bir modelle kişinin duygusu tahmin edilir.
- **Bakış takibi sistemi:** Verilen görüntüdeki yüzlerin özellikleri çıkarılıp bir regresyon modeli aracılığıyla kişinin hangi tarafa baktığını tahmin edecek sistem geliştirilecektir.
- **Dikkatsizlik tahmini:** Duygu tespit ve bakış takibi sistemlerinden elde edilen veriler doğrultusunda kişinin hangi tarafa ne kadar baktığı hesaplanacak ve hangi anlarda derse odaklandığı tahmin edilecektir.

Yani dikkat tahmini, kişinin hangi yöne, hangi duyguyla ve ne kadar süre baktığı ölçütlerinin birleştirilmesiyle yapılır.

### 6.3 Yaygın etki

Beklenen etkiler: yapay zekâ ile eğitim veriminin artırılarak ülke genelinde eğitim düzeyinin yükseltilmesi ve buna bağlı refah artışı, eğitim kalitesinin artmasıyla bireylerin özel eğitime harcadığı miktarın azalması ve projenin eğitim alanındaki sonraki yapay zekâ çalışmaları için bir araştırma kaynağı olması. Bu sunumdan sonra soru sorulmamıştır.

## Örnek Sorular

Bu derste ekranda soru gösterilmedi; aşağıdaki sorular oturumu yürüten hocanın sunumlardan sonra sözlü olarak sorduğu sorulardır.

1. (derste sözlü, 00:40:50) Proje önerinizde hedef başarım olarak %95 ve üzeri bir doğruluk belirttiniz. Bu hedef değeri nasıl belirlediniz?
   - Derste verilen cevap: Hedef, açık kaynak çalışmalarda belirli bir sınıf kümesinde ulaşılmış en yüksek değerlerden biri olduğu için seçildi; daha geniş veri seti, model değişiklikleri ve ek sensörlerle bu değerin geçilmesi hedefleniyor.
2. (derste sözlü, 00:42:00) Bu sayısal hedeflere proje metninde yer verdiniz mi?
   - Derste verilen cevap: Ayrıntılar sunumda değil, proje belgesinde (özet ve iş paketleri bölümü) yer alıyor.
3. (derste sözlü, 00:57:22) Projeniz için bilimsel makale gibi bir yayın planınız var mı?
   - Derste verilen cevap: Plan raporda var; katkı, literatürdeki büyük veri kullanmayan ve siber güvenlik denetimi içermeyen çalışmalara karşı büyük veri, zero-shot ve active learning birleşimi ile siber güvenlik ve altyapı entegrasyonu üzerine kuruluyor.

## Dersin Toparlaması

Bu oturumda üç grup, TÜBİTAK proje önerisi biçiminde hazırladıkları araştırma projelerini sundu: çoklu sensör ve derin öğrenmeyle atık ayrıştırma, büyük veri ve nesne algılamayla gerçek zamanlı iş güvenliği izleme ve görüntü işlemeyle öğrenci dikkat takibi. Her sunum bir önerinin standart parçalarını gösterdi: sayısal göstergelerle desteklenen problem tanımı, mevcut çözümlerle karşılaştırılan özgün değer, araçları ve değerlendirme ölçütleri belirtilmiş bir yöntem, süreleri ve önem yüzdeleri verilmiş iş paketleri, B planlı risk tablosu ve yayın, ekonomik ve toplumsal etkileri kapsayan yaygın etki bölümü.

Hocanın soruları önerinin iki noktasına yöneldi: sayısal hedeflerin (ör. %95 doğruluk) neye dayanarak belirlendiği ve projenin bilimsel yayın planı. İki soru da proje önerisindeki iddiaların literatüre dayandırılması ve yaygın etki bölümünde somut çıktıların tanımlanmasıyla ilgilidir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
