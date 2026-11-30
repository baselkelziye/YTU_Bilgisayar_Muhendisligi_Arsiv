# Ders 13 Genişletilmiş Notu: Mekanik Korumalar, Güvenlik Mesafeleri ve Güvenlik Bileşenleri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Kaynak Doküman ve Yasal Dayanak
- 2. Koruma Tanımları: Statik ve Dinamik Koruma
- 3. Koruma Türleri ve Uygulama Örnekleri
- 4. Üç Temel Standart: 12100, 14120 ve 13857
- 5. Koruyucu Seçiminde Dikkat Edilecekler ve Risk Azaltma Akışı
- 6. Sabit ve Hareketli Koruyucu Çeşitleri
- 7. Güvenlik Mesafeleri (TS EN ISO 13857)
- 8. Güvenlik Bileşenleri ve Hatalı Uygulamalar
- 9. Ara Kilitleme Tertibatları (TS EN ISO 14119)
- 10. Makinelerde Manipülasyon ve Güvenlik Kültürü
- 11. Montaj-Demontaj Hataları ve Kontrol Sistemi İzleme
- 12. Elektro-Hassas Koruyucu Donanımlar ve Fonksiyonel Emniyet
- 13. Robot Hücresi Çitleri
- Örnek Sorular

## 1. Kaynak Doküman ve Yasal Dayanak

Ders, İş Sağlığı ve Güvenliği Genel Müdürlüğünün resmî belge olarak yayımladığı makine risk değerlendirmesi eğitim modüllerinin devamıdır. Önceki derste risk değerlendirmesi işlenmişti; bu derste Modül 3 (mekanik korumalar) ve Modül 4 (güvenlik bileşenleri ve teknolojileri) bitirildi. Ekranda paylaşılan doküman "Makine Koruma ve Uluslararası Standartlar" başlıklı bölümle başlıyordu (ekrandan, 00:05:00).

Dokümana göre makine koruma, çalışanların güvenliğini sağlamak için makinelere yönelik çeşitli koruyucu önlemleri içerir. Bu önlemler makinenin tehlikeli kısımlarına erişimi engelleyerek kazaları önlemeyi hedefler; uluslararası standartlar da bu önlemlerin nasıl uygulanacağına rehberlik eder. Makine emniyetinin tasarımı ve risk değerlendirmesi için temel standart TS EN ISO 12100'dür; koruma tanımları ve türleri de bu standart üzerinden anlatıldı.

Yasal dayanak ekranda şöyle yazıyordu: makine koruyucuları, 6331 sayılı İş Sağlığı ve Güvenliği Kanunu'nun 30. maddesi kapsamında yayımlanan yönetmelikler başta olmak üzere, İş Ekipmanlarının Kullanımında Sağlık ve Güvenlik Şartları Yönetmeliği'ne uygun şekilde sağlık ve güvenlik yönünden uyulması gerekli asgari şartları taşımalıdır (ekrandan, 00:05:00). Hoca, 30. maddenin kanunun en uzun maddelerinden biri olduğunu, maddenin ayrıntıların bakanlıkça çıkarılacak yönetmeliklerle düzenleneceğini söylediğini anlattı. 6331 sayılı kanun bir şemsiye kanundur; makine koruyucularına ilişkin ayrıntılar onun altındaki yönetmeliklerde yer alır.

Hoca standart kısaltmalarını da hatırlattı: ISO uluslararası standardı, EN Avrupa normunu (European Norm), TS ise Türk standardını gösterir.

## 2. Koruma Tanımları: Statik ve Dinamik Koruma

Makine koruma genellikle iki ana kategoride ele alınır (ekrandan, 00:05:00):

| Kategori | Tanım | Örnek |
|---|---|---|
| Statik koruma | Makinenin tehlikeli bölümlerini fiziksel olarak çevreleyen sabitlenmiş fiziksel bariyerler. Çalışma döngüsü boyunca tehlikeli bölgeye erişimi tamamen engeller. | Hareketli dişlileri veya kayışları tamamen kapatan metal kafesler ya da paneller |
| Dinamik koruma | Makinenin tehlikeli hareketleriyle etkileşimli, hareketli veya kilitleme mekanizmalarına sahip koruyucular. Gerektiğinde açılabilir, ama açıldığında tehlikeli hareketi durduran ya da başlamasını engelleyen güvenlik sistemleriyle bütünleşiktir. | Makine kapağı açıldığında makineyi durduran güvenlik anahtarlı (interlock switch) kapaklar |

Hoca ayrımı kelimelerin anlamından açıkladı: "statik" zaten sabitlenmiş demektir, "dinamik" ise hareketlidir.

## 3. Koruma Türleri ve Uygulama Örnekleri

Dokümana göre makine emniyetinde kullanılan koruma türleri TS EN ISO 12100 Makine Emniyeti - Tasarım için Genel Prensipler - Risk Değerlendirmesi ve Risk Azaltma standardındaki risk azaltma hiyerarşisi içinde yer alır. TS EN ISO 14120 Makine Emniyeti - Koruyucular - Tasarım ve Konstrüksiyon için Genel Gerekler standardı ise koruyucuların tasarımı ve yapımı için ayrıntılı gereksinimleri tanımlar (ekrandan, 00:05:00).

### 3.1 Sabit koruyucular

TS EN ISO 14120'ye göre sabit koruyucular kalıcı olarak sabitlenmiş koruyuculardır. Uygulama örnekleri, bir konveyör sistemi veya robot hücresi etrafındaki tel kafesler ya da metal panellerdir. Hoca dokümandaki görselde sarı renkli kafesi statik korumaya örnek olarak gösterdi.

### 3.2 Kilitli (hareketli) koruyucular

Hoca "hareketli" kelimesinin yanlış anlaşılmaması gerektiğini vurguladı: hareketli koruyucu sürekli oynayan bir parça olmak zorunda değildir; bir kapağın açılıp kapanması bile hareketli koruyucu tanımına girer. TS EN ISO 14120'ye göre kilitli koruyucular, makine çalışırken tehlikeli alanlarına erişimi engelleyen ve ancak makine tamamen durduğunda açılabilen ya da koruyucu açıkken makinenin çalışmasını engelleyen koruyuculardır. Bunlar TS EN ISO 14119 ara kilitleme standardına göre tasarlanır.

Hoca temel mantığı çamaşır makinesi benzetmesiyle anlattı. Çamaşır makinesini başlattıktan sonra, henüz su dolmadan kapağı açıp yeni bir çamaşır ekleyebilirsiniz. Ama içine su dolduktan sonra kapak açılmaz; makine ancak suyu boşaltıp durduktan sonra kapağın açılmasına izin verir. Kapağı açmak için kırmanız gerekir. Bu da günlük hayattaki bir makine koruyucusudur. Hoca bunun yalnız anlamayı kolaylaştırmak için verilmiş bir örnek olduğunu, konunun endüstriyel alanlar olduğunu belirtti.

Endüstriyel uygulama örnekleri ekranda şöyleydi (ekrandan, 00:10:00):

- Bir freze tezgâhındaki işleme alanı koruma kapakları: kapaklar kapalıyken makine çalışır; açıldığında makinenin çalışması durur veya engellenir.
- Bir pres makinesinin girişindeki menteşeli kapaklar veya sürgülü kapılar: kapı açıldığında presin çalışması durur.

### 3.3 Algılama tipi koruyucu cihazlar (sensörler ve fotoelektrik sistemler)

TS EN ISO 12100'e göre bu tür koruyucular tehlikeli bir bölgeye insan yaklaşımını veya vücut uzvunun girişini algılayan ve makineyi güvenli bir duruma getiren güvenlik bileşenleridir. Fiziksel bir bariyerden çok algılama prensibiyle çalışırlar. Uygulama örnekleri (ekrandan, 00:10:00):

- Robotik çalışma alanlarında kullanılan lazer tarayıcılar (alan tarayıcılar): belirlenen güvenlik alanına bir kişi girdiğinde robotu acil olarak durdurur.
- Bir presin veya montaj hattının giriş/çıkışında kullanılan ışık perdeleri: perdeden geçen herhangi bir nesne veya uzuv (örneğin bir el veya kol) algılandığında makine derhal durur.
- Makine çevresindeki basınç matları veya güvenlik paspasları: üzerine basıldığında makineyi durdurur.

Dokümana göre bu koruma türleri tek başına veya bir kombinasyon halinde kullanılabilir; seçilecek tür risk değerlendirmesi sonuçlarına, makinenin tipine, kullanım şekline ve olası tehlikelere bağlıdır.

### 3.4 Robotikleşme üzerine

Hoca algılama tipi koruyucuların otomasyon tarafına yakın olduğunu ve bilgisayar mühendisliği öğrencilerinin ilgisini çekebileceğini söyledi. Makine koruma giderek insanın daha az müdahil olduğu otomasyona doğru gidiyor. Robotik çözümlerde insan tehlikeli bölgede çalıştırılmaz; böylece kaza riski insanı oradan ayırarak ortadan kaldırılır. Robotikleşme aynı zamanda kaliteyi de artırır: robot düşünmediği için belli bir standardın dışına çıkmaz, ne programlandıysa onu yapar; standardın altına düşmez, kendiliğinden üstüne de çıkmaz. Hoca endüstrinin bugün robotikleşme yönünde ilerlediğini belirtti.

## 4. Üç Temel Standart: 12100, 14120 ve 13857

Dokümanın "Mekanik Korumalar ve Uluslararası Standartlar" bölümünde TS EN ISO 12100'ün 3.27 maddesinde korumalarla ilgili tanımların, 6.3 maddesinde koruyucular ve tamamlayıcı koruyucu tedbirlerle ilgili konuların yer aldığı belirtildi (ekrandan, 00:10:00). Güvenlik mesafeleri ise TS EN ISO 13857'de açıklanır.

Hoca üç standardın görev paylaşımını şöyle özetledi:

| Standart | Görevi | Hocanın özeti |
|---|---|---|
| TS EN ISO 12100 | Risk değerlendirmesi, sistemdeki tehlikelerin belirlenmesi, güvenli tasarım | Teşhis |
| TS EN ISO 14120 | Sabit ve hareketli koruyucuların (fiziksel kalkanların) tasarımı ve yapımı için genel gerekler | Koruma (bariyer) |
| TS EN ISO 13857 | Seçilen bariyerin tehlikeden ne kadar uzağa yerleştirileceği | Konumlandırma |

## 5. Koruyucu Seçiminde Dikkat Edilecekler ve Risk Azaltma Akışı

### 5.1 Genel prensipler

Dokümanın "Koruyucu Seçimi ve Uygulamasında Dikkat Edilmesi Gerekenler" bölümüne göre TS EN ISO 14120, bir koruyucuyu seçerken ve uygularken göz önünde bulundurulacak genel prensipleri belirler; bu prensipler koruyucunun etkinliğini, dayanıklılığını ve kullanıcı güvenliğini sağlamayı amaçlar (ekrandan, 00:15:00). Koruyucu tasarımı risk değerlendirmesiyle uyumlu olmalı ve riski ortadan kaldırmalıdır.

Hoca burada en önemli noktanın, kullanılacak koruyucunun işe ne kadar uygun olduğu olduğunu söyledi: bu bariyer kullanılırken onu kullanan çalışanın güvenliğini gerçekten sağlıyor mu, yoksa ek bir tehlike mi yaratıyor? Risk değerlendirmesinin temel mantığı, korumak için getirilen bir şeyin fazladan bir risk ya da tehlike doğurmamasıdır.

### 5.2 ESPE ve PL/SIL

Bazı makineler yüksek hızda çalışan veya yüksek risk taşıyan hareketli parçalara sahip olduğundan, fiziksel koruyucuların yanı sıra veya bunlara ek olarak ESPE (Electro-Sensitive Protective Equipment, elektro-hassas koruyucu ekipman) gibi algılama tabanlı güvenlik sistemleri gerekebilir. ESPE cihazları tehlikeli bölgelere insan erişimini algılayarak makineyi durduran veya yavaşlatan güvenlik bileşenleridir. Bu cihazların seçimi, risk değerlendirmesi sonucu belirlenen tehlike seviyesine ve istenen performans seviyesine (PL) veya güvenlik bütünlük seviyesine (SIL) göre yapılmalıdır (ekrandan, 00:15:00).

Dokümandaki uygulama örneği (hoca bu örneği geçti, ekranda okunabiliyordu): iki iş parçasını elektrik ark kaynağıyla birleştiren bir robot hücresinde, operatörün kaynak bölgesine yaklaşmasını algılamak için ışık perdeleri, lazer tarayıcılar veya güvenlik paspasları kullanılmalıdır. Kaynak arkının yaydığı zararlı ışınlara karşı TS EN ISO 12100'e göre yeterli optik yoğunluğa sahip pencereler veya perdelikler de koruyucunun parçası olmalıdır. ESPE cihazlarının konumlandırması TS EN ISO 13855 Makine Emniyeti - Güvenlik Cihazlarının Konumlandırılması İçin Güvenlik Mesafeleri standardına göre hesaplanmalıdır (ekrandan, 00:15:00).

### 5.3 Koruyucu seçimi

Koruyucu seçimi, makinenin tehlikelerini ve ilgili riskleri kapsayan ayrıntılı bir risk değerlendirmesi sonucunda yapılmalıdır. Koruyucular makinenin türü, tehlikeli bölgenin özellikleri (tehlikenin şiddeti, maruziyet sıklığı ve süresi) ve potansiyel tehlikelere göre seçilir. Örneğin sac işleyen mekanik preslerde hareketli zımba ile kalıp arasındaki ezilme, kesme ve sıkışma risklerine karşı dayanıklı ve güvenilir koruyucular kullanılmalıdır (ekrandan, 00:15:00).

### 5.4 Risk azaltma akışı

Hoca dokümandaki bir şemayı bir kontrol listesi gibi okudu. Akış şöyledir: <!-- BELİRSİZ: Şemanın karesi yok; akış altyazıdaki anlatımdan kuruldu. -->

```text
Doğası gereği güvenli tasarım önlemleriyle risk azaltma
  -> Risk uygun şekilde azaltıldı mı?
       Evet -> Başka tehlike ortaya çıktı mı?
                 Hayır -> Sonraki tehlikeye geç
       Hayır -> Koruyucular ve tamamlayıcı koruyucu önlemlerle risk azaltma
                 -> Risk uygun şekilde azaltıldı mı?
                      Evet -> (yeni tehlike kontrolü, sonra) sona
                      Hayır -> Kullanım bilgisi ile risk azaltma
                                -> Risk uygun şekilde azaltıldı mı?
                                     Hayır -> Risk değerlendirme sürecini baştan tekrarla
```

Hoca bu akışın makineye özel olduğunu, ama genel olarak bir riski değerlendirirken önce işe uygunluğa, sonra yeni tehlike doğup doğmadığına bakıldığını söyledi. Bir şeyi korumak için yapıyorsak o işlevi görmesi gerekir; o işi yapacak kişiye ek bir tehlike ya da risk doğurmamalıdır, yoksa yapılan işin anlamı kalmaz. Kısa vadede bir çözüm getiriliyorsa bu çözüm başka bir sorun doğurmamalıdır.

## 6. Sabit ve Hareketli Koruyucu Çeşitleri

### 6.1 Sabit koruyucular

Sabit koruyucular, çalışanın makinenin hareket eden parçaları, çalışma noktası ve güç aktarma aksamı ile istenmeyen temasını önleyen sabit makine koruyucularıdır. Bunlar ancak alet kullanılarak veya korumanın takıldığı bağlantı elemanlarının (örneğin vidaların) sökülmesiyle açılabilecek ya da çıkarılabilecek şekilde sabitlenmiştir. Ekranda gösterilen konveyör çizimindeki sarı kafes, kişilerin yanlışlıkla da olsa ellerini makinenin içine sokmasını engellemek için yapılmış bir sabit koruyucudur (ekrandan, 00:20:00).

Hoca burada algılama tipi koruyucularla bağlantı kurdu: eğer tehlikeli alanda çalışılacaksa ve oraya yetkisiz bir kişi (kartı ya da anahtarı olmayan biri) girerse, ya da belli bir noktadan sonra kazanın kaçınılmaz olduğu biliniyorsa, oraya sensörler yerleştirilir; makine otomatik olarak durur ve çalışanın sıkışması, elini, kolunu ya da bacağını kaptırması engellenir.

Sabit koruyucunun iki çeşidi anlatıldı:

- Sabit muhafaza: tehlikeli bölgeye her yönden erişimi engelleyen, tehlikeli alanın etrafında tam bir bariyer oluşturan koruyucu. Hoca konveyör görselinde tehlikeli bölgeyi göstererek bunun kişilerin elini, parmağını kaçırmasını önlediğini anlattı.
- Mesafeli sabit koruyucu: tehlikeli bölgeyi tamamen kapatmayan, ancak boyutları ve bölgeye olan uzaklığı nedeniyle erişimi engelleyen veya azaltan koruyucu. Etkinliği TS EN ISO 13857'de belirtilen güvenlik mesafelerine bağlıdır. Hoca görseldeki çitlerin içindeki makineye ve elektrik bölümüne yetkisiz kişinin girmesinin yasak olduğunu vurguladı.

### 6.2 Hareketli koruyucular

Hareketli koruyucular genellikle mekanik parçalarla makine çevresine veya bitişikteki sabit bir elemana bağlanır. İki tür gösterildi:

- Elle hareket ettirilebilen koruyucular: görseldeki örnekte yalnız çıkan ürüne müdahale edilir, içerideki prosese müdahale edilemez.
- Dışarıdan bir güçle hareket ettirilen koruyucular: örnekteki kapak yukarı ve aşağı hareket eder, bir kontrol noktasından yönetilir; açılıp kapanır ve işlem bitiminde tehlikeli bölgeyi yeniden kapatır. Çalıştırılması için yetkili bir kişi gerekir. Kesim noktasının belirli bir mesafeden daha uzakta kalması ve kişinin oraya elini sokamaması gerekir.

### 6.3 Kilitleme tertibatlı koruyucular

Kilitleme tertibatlı koruyucular, makinenin kontrol sistemine bir güvenlik şalteri, manyetik algılayıcı, RFID (altyazıda "rift" olarak bozulmuş) ve benzeri bir elemanla bağlanmış hareketli koruyuculardır. Bu sistemler TS EN ISO 14119 Makine Emniyeti - Koruyucularla İlişkili Ara Kilitleme Tertibatları - Seçim ve Tasarım için Prensipler standardına uygun olmalıdır. Özellikleri:

- Koruyucu kapatılana kadar makinenin tehlike yaratan fonksiyonları devre dışıdır ve çalıştırılamaz.
- Koruyucunun kapatılması, tehlikeli bölge içindeki hareketli parçaların çalışmasını tek başına başlatmaz.
- Tehlikeli hareketler, tehlikeli bölgeye erişilmeden önce durdurulmalıdır.
- Durdurma butonu, çalışılan noktaya mümkün olduğunca yakın olmalıdır.

Hoca durdurma butonunun yakınlığını şöyle gerekçelendirdi: çalışan elini, kolunu ya da saçının bir parçasını makineye kaptırabilir; bu risk gerçekleştiği anda makineyi hemen durdurabilmek için orada bir stop (durdurma) butonu bulunmalıdır.

### 6.4 Kilitleme tertibatlı ve kilitlenebilen koruyucular

Bu koruyucularda koruyucu kapatılana ve kilitlenene kadar makinenin tehlike yaratan fonksiyonları devre dışıdır ve çalıştırılamaz. Ayrıca tehlikeli hareket tamamen ortadan kalkana kadar koruyucu kapak kilitli kalır ve açılamaz. Hoca bunun otomasyon tarafına daha yakın bir çözüm olduğunu söyledi.

## 7. Güvenlik Mesafeleri (TS EN ISO 13857)

### 7.1 Standardın amacı ve antropometri

Ekrandaki başlık: TS EN ISO 13857 Makine Emniyeti - Alt ve üst uzuvların tehlikeli bölgelere ulaşmasını önlemek için güvenlik mesafeleri. Standardın amacı, tehlikeli bölgelere parmak, el, kol, ayak-bacak gibi vücut uzuvlarının erişimini önlemek için gerekli koruyucu kapatmaların tasarım ve montaj ölçüleri hakkında bilgi vermektir (ekrandan, 00:25:00).

Güvenlik mesafeleri, insan vücudunun farklı kısımlarının antropometrik boyutlarına, tehlikeli bölgelerin boyutlarına ve bu bölgelerin zemine veya çalışma platformuna göre konumlarına göre belirlenir. Hoca antropometrik ölçünün, o iş yerinde çalışan erkek bireylerin %95'lik değerine göre alınması gerektiğini söyledi; erkek ve kadınlar arasında boy ve kilo açısından fizyolojik farklar olduğundan tasarımın erkek nüfusuna göre yapılmasının ergonomik açıdan daha doğru olacağını ekledi.

> **Ders sonrası not:** Hoca "%95'lik ortalama" dedi; %95'lik değer bir ortalama değil, büyük olasılıkla 95. yüzdelik (persentil) değeridir, yani çalışanların %95'inin bu ölçünün altında kaldığı değer.

### 7.2 Yüksekte bulunan tehlikeli bölgeler

Ekrandaki şekilde 1 tehlikeli bölgeyi, 2 referans zemini, $h$ tehlikeli bölge yüksekliğini gösterir. Risk değerlendirmesine göre (ekrandan, 00:25:00):

- Tehlikeli bölgede risk seviyesi düşük ise $h$ yüksekliği en az 2500 mm olmalıdır.
- Tehlikeli bölgede risk seviyesi yüksek ise $h$ yüksekliği en az 2700 mm olmalıdır.

> **Ders sonrası not:** Hoca bu değerleri "25 cm'ye 27 cm" diye çevirdi; doğrusu 2500 mm = 250 cm = 2,5 m ve 2700 mm = 270 cm = 2,7 m'dir.

### 7.3 Koruyucu yapı üzerinden erişimin engellenmesi

Ekrandaki şekilde bir kişi koruyucu yapının üzerinden uzanmaktadır. Şeklin açıklamaları (ekrandan, 00:25:00):

1. 1 nolu bölge: üst uzuv erişim alanı.
2. 2 nolu bölge: üst uzvun erişemediği tehlikeli bölge.
3. $h_h$: üst uzvun erişim alanına en yakın tehlikeli bölge yüksekliği.
4. $h_{ps}$: koruyucu yapı yüksekliği.
5. $s_h$: üst uzuv erişim alanına en yakın olan tehlike bölge noktasının yatay mesafesi.

Standardın tablosu, koruyucu yapının yüksekliği ile tehlikeli bölgenin yüksekliğine karşılık gelen yatay mesafeyi verir. Hoca iki notu aktardı: 1000 mm'den alçak koruyucu yapılar vücudun hareketini yeterince kısıtlayamadığından tabloya dahil edilmemiştir; 2500 mm'nin üzerindeki tehlikeli bölgeler için standardın 4.2.1 maddesine bakılmalıdır. Risk analizi sonucu risk seviyesi yüksek bulunursa TS EN ISO 13857'nin Tablo 2'sine bakılır.

### 7.4 Örnek senaryo

Hoca bir örnek senaryo gösterdi. Şekilde operatörün uzuvla erişebileceği en yakın tehlikeli bölgenin yüksekliği, koruyucunun yüksekliği ve tehlikeli bölgenin yatay mesafesi harflerle (A, B, C) gösteriliyordu. Ölçülerden biri 1350 mm, koruyucu yüksekliği 1500 mm idi. Tabloda 1350 mm'ye karşılık gelen tam satır olmadığı için güvenli tarafta kalmak adına 1400 mm satırı seçildi; 1500 mm de tabloda 1400 ile 1600 arasında kaldığı için yine güvenli tarafta kalmak adına 1400 mm sütunu seçildi. Satır ve sütunun kesiştiği hücreden güvenlik mesafesi 1100 mm olarak okundu. <!-- BELİRSİZ: Örnek senaryonun ve Tablo 2'nin karesi yok. Altyazıda A, B, C harflerine karşılık gelen değerler karışık okunuyor ("A yüksekliğimiz 1350", "C değeri 1350 mm", "B değeri 1500 mm"); kesişim değeri 1100 mm olarak söylendi. Senaryodaki kişinin boyu altyazıda "1.5 metre" diye geçiyor ve aradaki mesafe "150, yani 15 santim" deniyor; bu değerler doğrulanamadı. -->

Hoca tabloların ezberlenmesine gerek olmadığını, yalnız ne yapıldığının ve temel değerlerin bilinmesinin yeterli olduğunu söyledi. Ardından hareket sınırlamasıyla erişimin engellenmesine ilişkin Tablo 3'ün değerlerine de bakılabileceğini belirtti.

### 7.5 Tehlikeli bölgeye tüm vücut erişimi

Ekrandaki metin (ekrandan, 00:30:00):

- Slot tipi açıklıklarda $e > 180$ mm olan ve kare veya yuvarlak açıklıkları $e > 240$ mm olan koruyucu yapılar, tehlikeli bölgeye tüm vücudun erişimine izin verebileceğinden ek koruyucu önlemler alınması gerekir.
- Tablo 2'ye göre yüksekliği 1400 mm'den az olan koruyucu yapılar, özellikle tüm vücudun tehlikeli bölgeye erişim riski varsa, ek koruyucu önlemler olmadan kullanılmamalıdır. Bu durumlarda diğer güvenlik cihazları (ışık perdeleri, basınç matları) veya prosedürel önlemler (kilit-etiketleme) düşünülmelidir.

Dokümanda ISO/TR 20218-2 Ek A'dan bir örnek de vardı: endüstriyel robotlarda güvenlik dizaynı teknik raporuna göre bir robot hücresinde manuel yükleme alanının, tüm vücudun tehlikeli bölgeye girişini önleyecek şekilde boyutlandırılması. Şekildeki işaretler: 1 giriş için basamak olarak kullanılmasını önlemek amacıyla eklenen eğimli yüzeyler, 2 açıklık boyutlarını sınırlamak için eklenen yapılar, A iş parçası, B girişi engelleyen dairesel açıklık (en fazla 240 mm); şekilde C için 240 mm, D için 180 mm ölçüleri ile 1000 mm ve 1400 mm yükseklik çizgileri görülüyordu (ekrandan, 00:30:00).

## 8. Güvenlik Bileşenleri ve Hatalı Uygulamalar

### 8.1 Modül 4'ün içeriği

Modül 4 "güvenlik bileşenleri ve teknolojileri" başlığını taşır. İçeriği: güvenlik bileşenlerine ihtiyaçlar, güvenlik teknolojileri (özellikle güvenlik kontrol sistemleri), makinelerde manipülasyon ve elektriğe duyarlı koruyucular.

Güvenlik bileşenleri ve uygulama alanları:

- Kilitleme cihazları: hareketli parçaların bulunduğu yerlerde kapakların açılmasını engellemek için kullanılır.
- Işık perdeleri: hassas bölgelerde, özellikle erişimin kolay olmadığı veya sürekli kontrol edilmeyen alanlarda tercih edilir.
- Çift el kontrol cihazları: operatörün makineye yaklaşmadan güvenli şekilde çalışmasını sağlar. Hocaya göre amaç, çalışanın makineye fazla yaklaşmamasını sağlamaktır.
- Acil durdurma düğmesi: risk gerçekleştiği anda makineyi durdurmak için.

### 8.2 Hatalı uygulamalar ve koruyucu tertibatlar

Ekrandaki metne göre hatalı uygulamalar güvenlik sistemlerinin etkinliğini ciddi şekilde etkileyebilir ve kazalara yol açabilir. Koruyucu tertibatlar şu hususlar dikkate alınarak tasarlanmalı ve kumanda sistemine adapte edilmelidir (ekrandan, 00:35:00):

- Hareketli parçalar operatörün erişim alanı içindeyken çalışmaya başlamamalı.
- Çalışanlar hareketli parçalara erişememeli.
- Koruyucu tertibatların parçalarından birinin olmaması veya arızalanması durumunda hareketli parçaların çalışmaya başlaması önlenmeli ya da çalışanlar durdurulmalı.

Koruyucu tertibatlar yalnızca bilinçli bir eylem ile ayarlanabilmelidir. Hoca bunu, birinin merak edip kurcalamasıyla ayarın değişmemesi gerektiği şeklinde açıkladı; endüstriyel alanlarda merak nedeniyle böyle durumlar yaşanabildiğini söyledi.

### 8.3 Kilitle-etiketle (LOTO)

Hoca daha önceki derslerde gösterdiği kilitle-etiketle uygulamasını hatırlattı. Türkçesi "etiketle, kilitle, emniyet al ve denetle", İngilizcesi lockout/tagout (LOTO) şeklindedir. Bakım yapılan makine ya da elektrik aksamına bir etiket asılır; etikette orada çalışma olduğu ve saatin kaça kadar süreceği yazar. Çalışan oradan çıkmadan sistem çalıştırılamaz. Bu, renklendirilmiş kilitlerle kurulan çok basit bir sistemdir, ama kazaları önlemede çok etkilidir; özellikle elektrikli sistemlerde ve makinelerde kullanılır.

## 9. Ara Kilitleme Tertibatları (TS EN ISO 14119)

### 9.1 Tanım ve tipler

Makine güvenliğinde, iş hayatında sıkça kullanılan "anahtar" mekanizmalarının karşılığı ara kilitleme cihazı (interlocking device) olarak adlandırılır. TS EN ISO 14119 Makinalarda güvenlik - Koruyucular ile beraber olan ara kilitleme tertibatları - Tasarım ve seçim için prensipler standardı, ara kilitleme tertibatlarının tasarım, seçim ve uygulama ilkelerini açıklar ve çalışma prensiplerine göre cihazları kategorilere ayırır (ekrandan, 00:35:00):

| Tip | Tanım |
|---|---|
| Tip 1 | Mekanik olarak çalışan, kodlanmamış (uncoded) aktüatöre sahip cihazlar |
| Tip 2 | Mekanik olarak çalışan, kodlu (coded) aktüatöre sahip cihazlar. Koruyucu üzerindeki kodlu dil (actuator) pozisyon anahtarına belirli bir biçimde girerek doğrudan mekanik temas sağlar; koruyucu açıldığında bu temas kesilir ve stop komutu üretilir. |

Her iki durumda da koruyucu kapı açıkken açık kontaklar devreyi keser ve makine çalışmaz. Kapalı kontak ise kapı pozisyonunu izleme görevi yapar. Her iki anahtar da cebri açma özelliğine sahiptir: yay kırılması veya kontak yapışması gibi arıza durumlarında koruyucu dili mekanizmayı zorla açarak kontakları açık konuma getirir; böylece tehlikeli hareketlere enerji iletimi engellenir. Bu anahtarlar hassas cihazlardır; montajları üretici kataloglarındaki kurallara uygun yapılmalı ve periyodik kontrollerle ayarlarının bozulmadığı doğrulanmalıdır (ekrandan, 00:35:00).

Hoca ayrıca Tip 1 ve Tip 2'nin mekanik, Tip 3 ve Tip 4'ün temassız olduğunu, Tip 5'in de "trapped key" (hapsedilmiş anahtar) sistemi olarak geçtiğini söyledi.

> **Hocanın vurgusu:** Ara kilitleme cihazlarında yalnızca Tip 1 ve Tip 2'yi bilmeniz yeterli olacaktır.

> **Ders sonrası not:** TS EN ISO 14119 büyük olasılıkla dört tip tanımlar: Tip 1 kodsuz mekanik, Tip 2 kodlu mekanik, Tip 3 kodsuz temassız, Tip 4 kodlu temassız. Hapsedilmiş anahtar (trapped key) sistemleri ayrı bir "Tip 5" değil, büyük olasılıkla Tip 2 kapsamında ele alınır.

### 9.2 Tasarım ve kurulum kuralları

Hocanın aktardığı tasarım ve kurulum kuralları:

- Ara kilitleme tertibatı üretici talimatlarına uygun, sağlam ve yerinden oynamayacak şekilde monte edilmelidir.
- Bakım, onarım ve kontrol işlemleri kolay yapılabilmelidir.
- Öngörülen çevresel koşullara ve mekanik darbeye dayanıklı olmalıdır.
- Manipülasyona karşı koruma önlemleri bulunmalıdır. Hoca bunu hem yazılımsal açıdan (security) hem de araya farklı bir cisim konularak cihazın kandırılmasına karşı koruma olarak açıkladı.
- Aktivasyon mesafeleri tasarım limitleri içinde olmalıdır.
- Üretici izin vermedikçe ara kilitleme cihazı mekanik stop (dayanak) olarak kullanılmamalıdır. <!-- BELİRSİZ: Altyazıda "mekanik stop olarak kullanılmalıdır" geçiyor; anlam bakımından "kullanılmamalıdır" olması gerektiği düşünüldü. -->
- Koruyucunun hiza veya ayar bozulmalarında oluşan boşluklardan insan uzvunun girmesi mümkün olmamalıdır.
- Söküm işlemleri yalnızca yetkili kişilerce, özel aletlerle yapılmalıdır.
- Tip 1 ve Tip 2 cihazlarda stop komutu doğrudan ara kilit ile koruyucu teması sonucunda üretilmeli, kontaklar devreyi doğrudan açmalıdır.

## 10. Makinelerde Manipülasyon ve Güvenlik Kültürü

### 10.1 Tanım

Manipülasyon kandırma, aldatma gibi anlamlar taşır. Makine güvenliğinde koruyucu önlemleri devreden çıkarma, işe yaramaz hale getirme veya atlama demektir. Bir makine koruyucusunun, tasarımcının öngörmediği bir şekilde veya başka hiçbir önlem alınmaksızın devreden çıkarılması olarak tanımlanır. Hoca tanımı DGUV ve IFA kaynaklarına dayandırdı ve 2006 yılında Almanya'da makine kullanıcıları arasında yapılan bir araştırmada takım tezgâhlarının önemli bir kısmının manipülasyona uğradığının görüldüğünü, bu sayının bugün daha da arttığını söyledi. <!-- BELİRSİZ: Oran altyazıda "137'lere" diye bozulmuş; büyük olasılıkla %37. -->

### 10.2 Manipülasyonu özendiren durumlar

Ekrandaki metne göre bir makinenin sürekli güvenli çalışması için koruyucu tedbirlerin mümkün olduğu kadar makinenin kolay kullanılmasına izin vermesi ve planlanan kullanımı engellememesi önemlidir; aksi takdirde makineden azami düzeyde yararlanmak için koruyucu önlemlerin manipülasyonu olasılığı söz konusudur. Bu nedenle makine risk analizinde manipülasyonu özendirecek hususlar da hesaba katılmalıdır. Örnekler (ekrandan, 00:40:00):

- Koruyucu üretimi yavaşlattığında ya da kullanıcının başka bir faaliyetini veya tercihini engellediğinde,
- Koruyucu önlemin uygulanması zor olduğunda,
- Operatör dışındaki kişiler tehlike bölgesine müdahale ettiklerinde,
- Koruyucu tedbir kullanıcı tarafından onaylanmadığında veya fonksiyonuna uygun olduğu kabul edilmediğinde (eğitim eksikliği),
- Koruyucunun manipüle edilmesi kolay olduğunda,
- Üretim baskısı olduğunda veya üretim adedi artışını özendirecek sistemler uygulandığında,
- İş güvenliği kültürü eksikliğinde.

Ekranda bu bölümün altında "Makinelerde manipülasyon örnekleri" başlıklı dört fotoğraf yer alıyordu.

### 10.3 Hocanın yorumu: hız ve güvenlik

Hoca bu maddelerin özetini şöyle verdi: makine çalışmıyor ya da yavaş çalışıyor, ama işin hızlanması gerekiyor. Makinenin zayıf noktasını bilen bir çalışan bunu kullanarak işi hızlandırabilir; ama hızlı olmak her zaman iyi olmak demek değildir. Kişi koruyucuyu manipüle edip işi hızlandırırken güvenliği azaltır.

> **Hocanın vurgusu:** Hız genellikle güvenliğin düşmanı olarak kabul edilir.

Hoca manipülasyonun dışarıdan hacklenme biçiminde de olabileceğini, ama iç tarafta bir çalışanın makineyi hızlandırmak için ek bir aparat ya da ek bir kuvvet sağlayacak bir şey eklemesinin hem makinenin ömrünü kısalttığını hem güvenliği azalttığını, bu yüzden yapılmaması ve denetlenmesi gerektiğini söyledi.

### 10.4 Elektrik dışındaki enerji beslemesi

Dokümanın bu kısmında makinelerin elektrik ve kumanda sistemleri dışındaki enerji kaynakları da ele alındı. Bu kaynaklar ikiye ayrılır (ekrandan, 00:40:00):

- Rüzgâr, kömür ve su gibi doğal kaynaklar,
- Hidrolik (basınçlı yağ), pnömatik (basınçlı hava), içten yanmalı motorlar gibi makineler tarafından üretilen kaynaklar.

### 10.5 Manipülasyonu önleme

Manipülasyonu önlemeye yönelik çözümler olarak kodlu şalter dili, zor şalter ve kayar yapı tasarımı anıldı. Kodlu şalterde bir kod tanımlanır; bu kod değiştirilmeye çalışılırsa durum algılanır ve şalter atar, yani makine çalışmayı keser.

### 10.6 Güvenlik kültürü bir normalleşmedir

Hoca bu önlemlerin hepsinin güvenlik kültürünü artırmaya yönelik olduğunu söyledi ve kültür kavramını açıkladı: kültür aslında bir normalleşmedir. Bir davranış bir ortamda normal kabul ediliyorsa, o ortamın kültürünü gösterir. Manipülasyon bir iş yerinde doğru ve yapılması gereken bir şey olarak görülüyorsa bu da bir kültürdür; hoca burada güvenli ya da güvensiz demediğini, normal kabul edildiği için kültür olduğunu vurguladı. Ama manipülasyon birkaç kişinin kimsenin bilmediği, gizlediği bir şeyse kültür sayılmaz. Bu nedenle makinelerde manipülasyonu önlemenin temeli, iş güvenliği kültürünün o iş yerinde oturmasıdır.

## 11. Montaj-Demontaj Hataları ve Kontrol Sistemi İzleme

### 11.1 Montaj ve demontaj hataları

Hoca dersin başından beri söylenen bir ilkeyi hatırlattı: iş sağlığı ve güvenliği en temelden kurulmalıdır, aksi halde sonrasında sürekli bir düzeltmeyle uğraşılır. Makineler üretim aşamasından sonra da kurulum, taşıma, bakım veya ayar gibi işlemler sırasında monte ya da demonte edilebilir. Bu işlemler sırasında oluşabilecek tehlikeler risk analizinde dikkate alınmalı ve gerekli önlemler düşünülmelidir.

Ekrandaki metne göre risk kaynağı olabilecek parçaların montaj-demontajında oluşabilecek hatalar parçaların tasarım ve üretimi sırasında ortadan kaldırılmalıdır; bu başarılamıyorsa makine gövdesi, parça veya koruyucu üzerinde bilgi verilmelidir. Örneğin tasarımda parçaların şekli yanlış yönde takılamayacak biçimde olabilir, bağlantı parçalarının ölçüleri farklı yapılabilir veya özel el aletleri kullanılabilir. Tasarımda önlem alınamıyorsa kolay ayırt edilebilir, farklı renk kodları veya özel işaretler konulmuş bağlantı parçaları gibi önlemler devreye alınmalıdır (ekrandan, 00:45:00).

### 11.2 Ara kilitleme tertibatlarında güvenlik ve kontrol sistemi izleme

Ekrandaki metne göre (ekrandan, 00:45:00):

- Makinenin tehlike bölgesine bir kişinin girmesi veya çıkması gerekiyorsa ara kilitleme tertibatına bir acil durum kaçış düzeni (escape release) eklenmelidir; bu düzen bölge içinde kalan kişinin yardımsız çıkabilmesini sağlar.
- Ara kilitleme tertibatlarının durumu makine kontrol sistemi tarafından sürekli izlenmelidir. Tehlikeli fonksiyonların çalışmasına yalnızca iki sinyalin eşzamanlı doğrulanmasıyla izin verilmelidir: "Koruyucu kapalı" ve "Ara kilitleme cihazı yerinde ve etkin".
- Elektromanyetik ara kilitleme cihazlarında koruyucunun kapalı kalmasını sağlayan manyetik tutma kuvveti de izlenmelidir.
- Elektromanyetik kilit zor kullanılarak açılabiliyorsa tehlikeli fonksiyonlar hemen yeniden başlatılmamalıdır; "reset" sonrasında bile çalışmaya başlamadan önce bir gecikme süresi ("penalty delay") önerilir. Nedeni, elektromanyetik kilitlerin mekanik kilitler gibi hasar görmeden zorla açılabilmesi ve bu durumda yetkisiz müdahaleye karşı caydırıcı bir güvenlik aralığının gerekmesidir.

### 11.3 Manipülasyona karşı tasarım

Ara kilitleme tertibatları manipülasyona karşı dirençli olacak şekilde tasarlanmalı ve makineye entegre edilmelidir. Bu, TS EN ISO 12100'de belirtilen "makine ve süreçlerin manipülasyonu teşvik edecek faktörlerin en aza indirilmesi" prensibiyle uyumludur. Tasarım, makine operasyonları, bakım, ayar ve temizlik gibi makine ömrü boyunca yapılan faaliyetler sırasında en az müdahale gerektirecek şekilde yapılmalıdır (ekrandan, 00:45:00).

Hoca, temassız ara kilitleme cihazlarının yeterli önlem alınmadıkça kullanılmaması gerektiğini, çünkü temassız olmanın kolayca manipüle edilebilmek anlamına geldiğini belirtti. Özet olarak:

- Ara kilitleme tertibatı yalnızca "koruyucu kapalı" ve "cihaz yerinde" sinyalleri geldiğinde çalışmaya izin vermelidir.
- Elektromanyetik kilitlerin hem kuvveti hem durumu izlenmelidir.
- Manipülasyona dirençli tasarım esas alınmalı; özellikle temassız tip cihazlar ek önlem alınmadan kullanılmamalıdır.

## 12. Elektro-Hassas Koruyucu Donanımlar ve Fonksiyonel Emniyet

### 12.1 Elektro-hassas koruyucu donanımlar (ESPE)

Elektriğe duyarlı koruyucu donanımlar, insan veya insan uzuvlarını algılayan ve makine kontrol sistemine uygun bir sinyal gönderen donanımların genel adıdır. Makineyi durdurmak, varlık algılamak ve makinenin çalışmasını yeniden başlatmak amaçlarıyla kullanılabilir. Çeşitleri: ışık veya ışın perdeleri, tarama cihazları, kamera tabanlı koruma sistemleri, basınca duyarlı paspaslar ve hassas algılama alanları. Hoca dokümandaki görselde basınca duyarlı paspas örneğini gösterdi.

Bu donanımların üç temel fonksiyonu vardır:

1. Tehlikeli bölgeye girişi algılamak,
2. İzleme ve kontrol yapmak,
3. Çıkış sinyali üretmek.

Hoca bu donanımlarla ilgili standart numaralarını (IEC 61496 serisi, IEC 62061 vb.) okudu ve göz gezdirilmesi gereken noktalardan biri olduğunu söyledi. <!-- BELİRSİZ: Standart numaraları altyazıda bozuk ("6261, 62061, 61496 ve 61496 4.2 ve 3"); karesi yok. -->

### 12.2 Fonksiyonel emniyet

Emniyet kontrol sistemleriyle ilgili standartlar olarak EN ISO 13849-1 ve -2 ile IEC 62061 anıldı; hoca bunların ayrıntısını bilmenin gerekmediğini söyledi. <!-- BELİRSİZ: Altyazıda ayrıca "62004" ve "61500" gibi bozuk numaralar geçiyor; karesi yok. -->

Fonksiyonel emniyette iki hata türü ayrıca ele alınır:

- Sistematik hatalar: fonksiyonel emniyet yönetimi, fonksiyonel emniyet planı, emniyet gereksinimleri, yazılım geliştirme modeli ve doğrulama adımlarıyla kontrol edilmelidir.
- Olası donanım arızaları: EN ISO 13849-1'e ve IEC 62061'e göre bağlantı mimarisinin belirlenmesi ve olası donanım arızalarının hesaplanması önem taşır.

> **Ek bilgi (derste anlatılmadı):** Fonksiyonel emniyet, bir güvenlik fonksiyonunun (örneğin kapak açılınca motoru durdurma) arızalara rağmen gerektiğinde doğru çalışma güvencesidir. EN ISO 13849-1 bu güvenceyi performans seviyesi (PL, a-e) ile, IEC 62061 ise güvenlik bütünlük seviyesi (SIL) ile ifade eder.

### 12.3 PL hesaplama kriterleri

Ekrandaki "Tanımlar ve Hesaplama Kriterleri (EN ISO 13849-1)" listesinde parametreler iki gruba ayrılmıştı (ekrandan, 00:50:00):

Gerekli performans seviyesi PLr'yi belirleyen parametreler:

1. Performans seviyesinin belirlenmesinde kullanılan parametreler,
2. Yaralanmanın şiddeti,
3. Tehlikenin bölgede bulunma sıklığı ve maruz kalma süresi.

Gerçekleşen performans seviyesi PL'yi belirleyen parametreler:

4. Tehlikeden kaçınma olasılığı,
5. Emniyet kumanda mimarisi (kategori),
6. Hata teşhis yeteneği (Diagnostic Coverage, DC),
7. Meydana gelebilen ortak arızalar (Common Cause Failure, CCF),
8. Komponentlerin güvenilirliği, tehlikeli arızaların ortalama zamanı (MTTFd),
9. Emniyet kumanda yazılımı (emniyet PLC'si varsa),
10. Sistematik arızalar,
11. Çevresel faktörler ve operasyonel etkenler.

### 12.4 Emniyet fonksiyonlarının tespiti ve PLr belirlenmesi

PLr bir risk grafiğiyle belirlenir. Grafik üç soruya dayanır (ekrandan, 00:50:00):

| Soru | Anlamı | Seçenekler |
|---|---|---|
| S (Severity) | Yaralanmanın şiddeti | S1 = hafif, S2 = ağır |
| F (Frequency) | Tehlikeli bölgede bulunma sıklığı | F1 = az, F2 = fazla |
| P (Probability) | Tehlikeden kaçınma olasılığı | P1 = mümkün, P2 = imkânsız |

Grafik, "risk azaltımına güvenlik fonksiyonlarının katkısının değerlendirilmesi için başlangıç noktası"ndan başlar ve sırasıyla S, F, P dallarına ayrılır. Hoca her basamakta iki seçenek olduğunu, sonuçta a, b, c, d, e harfleriyle gösterilen gerekli performans seviyesine ulaşıldığını anlattı. Ekrandaki grafiğin dalları:

| Yol | PLr |
|---|---|
| S1 - F1 - P1 | a |
| S1 - F1 - P2 | b |
| S1 - F2 - P1 | b |
| S1 - F2 - P2 | c |
| S2 - F1 - P1 | c |
| S2 - F1 - P2 | d |
| S2 - F2 - P1 | d |
| S2 - F2 - P2 | e |

Grafiğin üst ucunda "risk azaltımına düşük katkı" (a), alt ucunda "risk azaltımına yüksek katkı" (e) yazıyordu. Yani şiddet, sıklık ve kaçınılamazlık arttıkça güvenlik fonksiyonundan beklenen performans seviyesi yükselir.

> **Hocanın vurgusu:** PLr'nin, S, F ve P'nin ve PL'nin neyi ifade ettiğini bilmeniz yeterli olacaktır.

## 13. Robot Hücresi Çitleri

Dersin sonunda hoca robot hücrelerinin çevresindeki çitlere (fence) örnek videolar gösterdi. Temel amaç, robotun çalıştığı alana kimsenin girmemesidir. Çitler genellikle sarı ve siyah, bazen kırmızı renktedir; bu bir standart değildir ama amaç dikkat çekmek olduğu için bu renkler tercih edilir. Ayrıca gösterilen bir videoda çitsiz çalışan bir istifleme (paletleme) robotu vardı; videodaki açıklamaya göre bu robot insanla işbirliği içinde çalışmak üzere tasarlanmıştı (ekrandan, 00:55:00). <!-- BELİRSİZ: Hocanın bu videoya ilişkin cümlesi altyazıda bozuk ("inancelikli bir robotik"); büyük olasılıkla insan-robot işbirlikli robot kastediliyor. -->

Hoca bu sistemlerin amacını, çalışanın alana girip müdahale etmemesi ve sistemin yalnız dışarıdan, otomasyon sistemi ya da kontrol paneli ve ekran üzerinden yönetilmesi olarak özetledi.

> **Ek bilgi (derste anlatılmadı):** İşbirlikli robotlar (cobot), insanla aynı alanda çalışabilmek için hız ve kuvvet sınırlaması gibi önlemlerle tasarlanır; bu tür uygulamaların güvenlik gereksinimleri ISO 10218 ve ISO/TS 15066 gibi belgelerde büyük olasılıkla ayrıca tanımlanır.

## Örnek Sorular

Bu derste öğrencilere soru sorulmadı. Aşağıdaki soru, derste ekranda gösterilen örnek senaryodan alınmıştır.

**Örnek 1** (ekrandaki örnek senaryo, derste sözlü çözüm, 00:27:00): TS EN ISO 13857 Tablo 2'ye göre güvenlik mesafesi belirlenecektir. Senaryoda ölçülerden biri 1350 mm, koruyucu yapı yüksekliği 1500 mm'dir. Tabloda bu değerler tam olarak yoksa hangi satır ve sütun seçilir, güvenlik mesafesi ne olur?

> **Çözüm:** Derste güvenli tarafta kalmak için 1350 mm yerine 1400 mm satırı, 1500 mm yerine 1400 mm sütunu seçildi ve kesişim hücresinden güvenlik mesafesi 1100 mm okundu. <!-- BELİRSİZ: Senaryonun ve tablonun karesi yok; değerler altyazıdan alındı. -->

## Dersin Toparlaması

Bu derste makine korumanın yasal dayanağı (6331 sayılı Kanun md. 30 ve İş Ekipmanlarının Kullanımında Sağlık ve Güvenlik Şartları Yönetmeliği) ve standart çerçevesi işlendi. Koruyucular statik ve dinamik olarak ikiye ayrıldı; sabit, kilitli ve algılama tipi koruyucular örnekleriyle anlatıldı. TS EN ISO 12100'ün riski teşhis ettiği, TS EN ISO 14120'nin koruyucuyu tanımladığı, TS EN ISO 13857'nin ise koruyucunun nereye konacağını belirlediği vurgulandı. Güvenlik mesafelerinde yüksek bölge için 2500/2700 mm, tüm vücut erişimi için 180/240 mm ölçütleri öne çıktı.

Modül 4'te güvenlik bileşenleri, ara kilitleme tertibatlarının Tip 1 ve Tip 2'si, manipülasyon ve onu önlemede güvenlik kültürünün rolü, kontrol sistemi izleme gereklilikleri, elektro-hassas koruyucu donanımlar ve EN ISO 13849-1'e göre PLr belirleme anlatıldı. Dersin ana fikri, getirilen her koruyucu önlemin işe uygun olması, yeni bir tehlike doğurmaması ve hız uğruna devre dışı bırakılmayacak şekilde tasarlanmasıdır. Hoca bir sonraki derste genel bir tekrar yapılacağını belirtti.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
