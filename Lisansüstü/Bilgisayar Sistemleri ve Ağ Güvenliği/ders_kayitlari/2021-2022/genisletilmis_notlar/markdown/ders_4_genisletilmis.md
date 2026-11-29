# Ders 4 Genişletilmiş Notu: Fiziksel ve Altyapı Güvenliği

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin yeri ve planı
- 2. Mantıksal, fiziksel ve tesis güvenliği
- 3. Fiziksel güvenliğin gereksinimleri
- 4. Fiziksel güvenlik tehditleri: üç grup
- 5. Çevresel tehditler
- 6. Teknik tehditler
- 7. İnsan kaynaklı tehditler
- 8. Önleme ve etki azaltma önlemleri
- 9. Fiziksel güvenlik ihlallerinden kurtarma
- 10. Fiziksel ve mantıksal güvenliğin bütünleştirilmesi
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin yeri ve planı

Ders, güvenliğin yönetimsel yönünü işleyen bölümün üçüncü konusudur. İki ders önce BT sistemlerinin yönetimi ve risk değerlendirmesinin standartlara göre nasıl yapıldığı, bir önceki derste ise bu değerlendirmeye dayanarak BT güvenlik kontrollerinin, planlarının ve prosedürlerinin nasıl hazırlandığı anlatılmıştı. Hoca bu derste ve sonraki derslerde aynı yapının üzerine inşa etmeye devam edileceğini söyler. Soru şudur: bilgi sistemleri güvenliği yönetimsel olarak nasıl yönetilir ve sistem bir bütün olarak nasıl güvenli kılınır?

Bu dersin konusu fiziksel ve altyapı güvenliğidir. Hoca bunu bilgisayarcıların en çok ihmal ettiği konu olarak tanıtır. Pek çok kurumda en güzel odalar halkla ilişkilere, insan kaynaklarına ya da finans birimine verilirken BT birimi ve sistem odası bodrum katlardaki köhne, havasız ve rutubetli odalara yerleştirilir. Bu ortamda sistemlerin küf, rutubet ya da havasızlık yüzünden zarar görme ihtimali vardır. Bu yüzden bir BT sisteminin güvenliği bir bütün olarak değerlendirilmelidir:

- Sistemin mantıksal güvenliği,
- içinde saklanan verinin güvenliği,
- sistemin bulunduğu fiziksel yapının ve altyapının güvenliği,
- sistemi kullanan, işleten ve bakımını yapan insanların güvenliği.

Slayttaki ders planı (ekrandan, 00:35:00):

- Genel bakış (Overview)
- Fiziksel güvenlik tehditleri (Physical Security Threats)
- Fiziksel güvenlik önleme ve etki azaltma önlemleri (Prevention and Mitigation Measures)
- Fiziksel güvenlik ihlallerinden kurtarma (Recovery from Physical Security Breaches)
- Örnek: bir kurumsal fiziksel güvenlik politikası (Example: A Corporate Physical Security Policy)
- Fiziksel ve mantıksal güvenliğin bütünleştirilmesi (Integration of Physical and Logical Security)

Hoca planın mantığını şöyle açıklar: tehditler önce değerlendirilip gruplandırılır, çünkü her birine karşı amaç aynıdır. Önce tehdidin oluşmasını engellemek, oluşursa etkisini azaltmak, azaltılamadıysa tehdidi ortadan kaldırıp sistemi tekrar çalışır hale getirmek. Bu dört adım hem fiziksel hem mantıksal güvenlikte ayrı ayrı ele alınır.

> **Hocanın vurgusu:** Güvenlik planlaması yalnız mantıksal düzeyde kalmamalı; fiziksel tehditlerin her biri için ayrı eylem planı yapılmalıdır. Fiziksel olarak zarar görmüş bir sistemi mantıksal olarak işletmek mümkün değildir.

## 2. Mantıksal, fiziksel ve tesis güvenliği

Slayt üç güvenlik türünü ayırır (ekrandan, 00:40:00).

**Mantıksal (lojik) güvenlik** bilgisayar tabanlı veriyi yazılım tabanlı ve iletişim tabanlı tehditlere karşı korur. Bilgisayarda çalışan yazılımların, verilerin ve bilgisayar sistemleri arasındaki iletişimin güvenliği bu kapsamdadır. Önceki derslerde konuşulan tehditler ve bunlara karşı konan karşı önlemler (countermeasure) bu tür güvenliğe aittir.

**Fiziksel güvenlik** altyapı güvenliği olarak da adlandırılır. Veriyi içeren bilgi sistemlerini ve bu sistemleri kullanan, işleten ve bakımını yapan insanları korur. Mantıksal güvenliği bozabilecek her türlü fiziksel erişimi ya da izinsiz girişi önlemek zorundadır. Hoca bunu şöyle açıklar: bir veri merkezine ya da sistemin bulunduğu bir konuma yapılacak yetkisiz bir fiziksel müdahale, mantıksal sistemin de çalışmamasına yol açar.

**Tesis güvenliği** (premises security) kurumsal ya da tesis güvenliği olarak da bilinir. Bütün bir alandaki, tesisteki ya da binalardaki insanları ve varlıkları korur. Genellikle yasalar, yönetmelikler ve güven (fiduciary) yükümlülükleri gereği zorunludur; hoca bunu hukuki, yönetmeliksel ya da firmanın anlaşmalarından doğan bir zorunluluk olarak anlatır. Çevre güvenliği, erişim kontrolü, duman ve yangın algılama, yangın söndürme, bazı çevresel korumalar ve genellikle gözetleme sistemleri, alarmlar ve güvenlik görevlileri sağlar. Hoca bunları hırsızlığa, yangına, sele ve depreme karşı kurulan; güvenlik kameraları, kapalı devre kamera sistemleri, özel güvenlik ve alarmlarla sağlanan önlemler olarak örnekler.

Kısaca, fiziksel güvenlik bilgiyi işleyen, depolayan ve ileten sistemlerin ve iletişim ortamlarının fiziksel olarak korunmasıdır.

## 3. Fiziksel güvenliğin gereksinimleri

Hoca fiziksel güvenlikte iki gereklilik sayar.

Birincisi, **fiziksel altyapının zarar görmeye ve yok olmaya karşı korunmasıdır**. Burada fiziksel altyapıdan kastedilenler şunlardır:

- Bilgi sisteminin donanımı,
- bilgi sisteminin fiziksel tesisi,
- sistemi destekleyen imkânlar: iletim hatları, elektrik altyapısı, iklimlendirme altyapısı,
- sistemi işleten ve bakımını yapan personel.

İkincisi, **fiziksel altyapının kötüye kullanılmasından doğacak zararın önlenmesidir**. Hocanın saydığı kötüye kullanım örnekleri:

- Vandallık ve kasıtlı zarar verme,
- hırsızlık: sistemin bir parçasının çalınması, bilginin kopyalanması ya da servislerin çalınması,
- BT sistemine yetkisiz girişler.

## 4. Fiziksel güvenlik tehditleri: üç grup

Fiziksel güvenlik tehditleri, bilgi sistemlerini tehdit eden fiziksel durumlar ve olaylardır; sistemin durumuna, yapısına ve işlevine yöneliktir. Slayt bunları üç gruba ayırır (ekrandan, 00:45:00):

- Çevresel tehditler (Environmental threats)
- Teknik tehditler (Technical threats)
- İnsan kaynaklı tehditler (Human-caused threats)

## 5. Çevresel tehditler

### 5.1 Doğal afetler

Çevresel tehditlerin başında doğal afetler gelir. Hoca, okyanuslara kıyısı olan ABD'de tornadolar, hurricane'ler, depremler, kar fırtınaları, aşırı soğuklar, yıldırım ve sellerin sık görüldüğünü, bunların insan eliyle değil doğanın işi olarak gerçekleştiğini söyler. Bu afetler üç parametreyle değerlendirilir: uyarı, tahliye ve süre. Güvenlik önlemi alınacaksa önce uyarı imkânı, sonra tahliye planı, sonra olayın süresi dikkate alınmalıdır.

Slayttaki tablo (ekrandan, 00:50:00; kaynak: ComputerSite Engineering, Inc.):

| Afet | Uyarı | Tahliye | Süre |
|---|---|---|---|
| Tornado | Önceden potansiyel uyarısı var; yere özgü değil | Yerinde kalınır | Kısa ama şiddetli |
| Hurricane | Önceden belirgin uyarı | Tahliye gerekebilir | Saatlerden birkaç güne |
| Deprem | Uyarı yok | Tahliye edilemeyebilir | Kısa; artçı şok tehdidi sürer |
| Buz fırtınası / tipi | Genellikle birkaç gün önceden uyarı | Tahliye edilemeyebilir | Birkaç gün sürebilir |
| Yıldırım | Sensörler dakikalar önceden uyarabilir | Tahliye gerekebilir | Kısa ama tekrarlayabilir |
| Sel | Genellikle birkaç gün önceden uyarı | Tahliye edilemeyebilir | Saha uzun süre yalıtılmış kalabilir |

Hocanın tabloya eklediği açıklamalar:

- **Tornado:** Haberlerde ABD'nin bir bölgesine kasırga geleceği duyurulur; potansiyel bilinir ama hangi noktayı vuracağı belirtilemez. Tahliye yoktur; pencereler kapatılıp geçmesi beklenir. Yarım saat, bir iki saat gibi kısa sürede geçer.
- **Hurricane:** Gelmeden önce daha belirgin uyarılar gelir. Daha uzun sürdüğü için tahliye planı da hesaba katılmalıdır; birkaç saatten birkaç güne sürebilir.
- **Deprem:** Bazı akademik çalışmalar atmosferik olaylar ya da yerin elektromanyetik yapısındaki değişimlerle depremi dakikalar ya da saatler önceden tahmin edebildiğini öne sürse de, saatini ve büyüklüğünü belirten kesin bir uyarı yöntemi yoktur. Bina yıkılabileceği için tahliye imkânı bulunmayabilir. İlk sarsıntı genellikle bir dakikanın altındadır, sonrasında artçı şoklar devam eder.
- **Kar ve buz fırtınası:** Genellikle birkaç gün önceden uyarı yapılır. Tahliye edilemeyebilir ama birkaç gün içinde geçer.
- **Yıldırım:** Sensörlerle önceden sezilebilir. Altyapıya vereceği zarar düşünülerek tahliye gerekebilir ve bunun planı yapılmalıdır. Tekrarlayabilir ama çok kısa sürer.
- **Sel:** Binanın ve altyapının konumuna bağlıdır. Birkaç gün önceden tahmin edilebilse de çoğu zaman iş işten geçmiş olur. Hoca, birkaç yıl önce İstanbul'da bir telekom operatörünün veri merkezinin bir alt geçit yakınında sel yüzünden ciddi zarar gördüğünü ve operatörün altyapısının birkaç gün çöktüğünü hatırlatır. Önlem olarak sistemin ve onu destekleyen sistemlerin sel ve sudan etkilenmeyecek şekilde yalıtılmış bir yerde kurulması önerilir.

### 5.2 Fujita tornado şiddet ölçeği

ABD'de bu afetler sık görüldüğü için ayrıntılı ölçekler geliştirilmiştir: tornado için Fujita ölçeği, hurricane için Saffir-Simpson ölçeği. Fujita ölçeği tornadoları rüzgâr hızına göre F0-F5 arasında sınıflar (ekrandan, 00:55:00):

| Kategori | Rüzgâr hızı (mph) | Rüzgâr hızı (km/h) | Hasarın tanımı |
|---|---|---|---|
| F0 | 40-72 | 64-116 | Hafif hasar: bacalarda hasar, kırılan dallar, devrilen sığ köklü ağaçlar, hasarlı tabelalar |
| F1 | 73-112 | 117-180 | Orta hasar: alt sınır hurricane rüzgâr hızının başlangıcıdır; çatı kaplamaları sökülür, mobil evler temelinden itilir ya da devrilir, hareket eden araçlar yoldan itilir |
| F2 | 113-157 | 181-252 | Büyük hasar: evlerin çatıları uçar, mobil evler parçalanır, yük vagonları devrilir, büyük ağaçlar kırılır ya da kökünden sökülür, hafif cisimler füze gibi savrulur |
| F3 | 158-206 | 253-332 | Ağır hasar: sağlam evlerin çatıları ve bazı duvarları yıkılır, trenler devrilir, ormandaki ağaçların çoğu kökünden sökülür, ağır araçlar yerden kalkıp savrulur |
| F4 | 207-260 | 333-418 | Yıkıcı hasar: sağlam evler yerle bir olur, zayıf temelli yapılar bir mesafe savrulur, arabalar fırlatılır, büyük cisimler füze gibi uçar |
| F5 | 261-318 | 419-512 | İnanılmaz hasar: sağlam çerçeveli evler temelinden kalkıp uzağa taşınarak dağılır, otomobil boyutunda cisimler 100 yardadan fazla uçar, ağaçların kabuğu soyulur |

mph ile km/h sütunlarının tutarlı olduğu python ile kontrol edildi (1 mph ≈ 1,609 km/h; küçük yuvarlama farkları dışında aynı).

> **Ders sonrası not:** Hoca F0 için önce "40 ile 70 kilometre" dedi, sonra düzeltip 64-116 km/h verdi; 40-72 değeri mph cinsindendir. Hoca ayrıca F5'teki 419-512 km/h rüzgârın "neredeyse ses hızına yaklaştığını" söyledi; deniz seviyesinde ses hızı yaklaşık 1235 km/h olduğundan bu hız ses hızının yarısından da azdır.

Hoca bu ölçeklerin bir güvenlik dersinde neden anlatıldığını şöyle açıklar: sistemin bulunduğu bölgedeki tehdit düzeyine göre tahliye planı ve bina tasarımı belirlenmelidir. Fırtınalı bir bölgede yapının nasıl kurulacağı ya da deprem bölgesinde binanın şekli, yapısı ve konumu BT sisteminin güvenliğini doğrudan etkiler.

### 5.3 Saffir-Simpson hurricane ölçeği

Saffir-Simpson ölçeği hurricane'leri kategori 1'den kategori 5'e kadar rüzgâr hızına göre sınıflar. Hoca kategori 5 için rüzgâr hızının yaklaşık 240 km/h'nin üzerinde olduğunu, fırtına kabarmasının yaklaşık 5 metre olduğunu ve potansiyel etkinin felaket (catastrophic) düzeyinde değerlendirildiğini söyler. <!-- BELİRSİZ: Saffir-Simpson tablosu karelerde görünmüyor; değerler yalnız altyazıdan alındı, diğer kategorilerin değerleri derste okunmadı. -->

> **Ek bilgi (derste anlatılmadı):** Güncel Saffir-Simpson ölçeğinde kategori 5 sınırı büyük olasılıkla 157 mph (yaklaşık 252 km/h) ve üzeridir; eski tablolarda bu sınır 155 mph (yaklaşık 249 km/h) olarak verilirdi. Fırtına kabarması değerleri ise 2010'dan sonra ölçekten çıkarılmıştır.

### 5.4 Uygun olmayan sıcaklık

Ortam sıcaklığı hem yangın hem de iklimlendirmede çalışma aralığının belirlenmesi için önemli bir parametredir. Slayttaki tablo, uzun süre maruz kalınan ortam sıcaklığında hasarın başlayabileceği değerleri verir (ekrandan, 01:00:00; kaynak: ABD Ulusal Yangından Korunma Birliği, NFPA):

| Bileşen ya da ortam | Hasarın başlayabileceği sürekli ortam sıcaklığı |
|---|---|
| Disketler, manyetik bantlar vb. | 38 °C (100 °F) |
| Optik ortamlar | 49 °C (120 °F) |
| Sabit disk ortamı | 66 °C (150 °F) |
| Bilgisayar donanımı | 79 °C (175 °F) |
| Tehlikeli gerilim taşıyan kabloların termoplastik yalıtımı | 125 °C (257 °F) |
| Kâğıt ürünleri | 177 °C (350 °F) |

Hoca, özellikle depolama ve yedekleme için kullanılan eski tip manyetik bantların ve esnek disklerin saklandığı ortamın bu sıcaklığın üzerine çıkmaması gerektiğini vurgular. Termoplastik yalıtım malzemesi, kablolardaki ve anakartlardaki yalıtımdır.

> **Ders sonrası not:** Hoca manyetik ortamlar için önce "40 derece" dedi, sonra 38 dereceye düzeltti; slayttaki değer 38 °C'dir.

### 5.5 Yangın ve duman

Hoca, yine ABD yangın birliğinin verilerine dayanan bir grafikle yangın süresine göre ulaşılan sıcaklığı anlatır: bir saat süren bir yangında sıcaklık yaklaşık 900 °C'ye, 7-8 saatlik uzun yangınlarda 1200-1300 °C'ye kadar çıkabilir. <!-- BELİRSİZ: yangın süresi-sıcaklık grafiği karelerde görünmüyor; değerler altyazıdan. -->

Bu sıcaklıkların önemi, malzemelerin tutuşma ve erime sıcaklıklarıyla birlikte düşünülünce ortaya çıkar (ekrandan, 01:05:00):

| Sıcaklık | Etki |
|---|---|
| 260 °C / 500 °F | Odun tutuşur |
| 326 °C / 618 °F | Kurşun erir |
| 415 °C / 770 °F | Çinko erir |
| 480 °C / 896 °F | Yalıtımsız çelik dosya dolabı bükülüp içindekileri açığa çıkarır |
| 625 °C / 1157 °F | Alüminyum erir |
| 1220 °C / 2228 °F | Dökme demir erir |
| 1410 °C / 2570 °F | Sert çelik erir |

Hoca kurşunun erime sıcaklığını lehimle ilişkilendirir: anakart 326 °C'ye çıkarsa lehimler erir.

> **Ders sonrası not:** Slayttaki 415 °C değerinin Fahrenheit karşılığı python ile hesaplandığında 779 °F çıkar; slaytta 770 °F yazar. Diğer satırların °C-°F dönüşümleri tutarlıdır. Hoca 480 °C satırını "çelik yapılar bükülmeye başlar" diye okudu; slayttaki ifade yalıtımsız çelik bir dosya dolabıdır. Dökme demir ve sert çelik için hocanın söylediği 1200 ve 1400 değerleri slayttaki 1220 ve 1410 değerlerinin yuvarlanmışıdır.

Hoca bu tabloların kullanımını şöyle anlatır: sistemin bulunduğu binanın çelik konstrüksiyon olup olmadığı, kapı ve doğramaların alüminyum, ahşap ya da çelikten mi yapıldığı, yalıtım malzemelerinin neden yapıldığı listelenmelidir. Böylece yangın durumunda ne kadar sürede, nereye zarar geleceği ve hangi sıcaklıklara çıkılabileceği bilinir ve buna göre bir eylem planı hazırlanır. Altyapıda ahşap kullanılmışsa veri merkezi yangına karşı çok hassastır. Donanımda lehim ve yalıtım malzemesi, binada alüminyum doğrama varsa, bir saatlik bir yangın yalnız donanımı değil fiziksel altyapıyı da tamamen kullanılamaz hale getirebilir.

### 5.6 Su

Suyun ana zararı elektriksel kısa devredir. Anakartlarda ve bilgisayar bileşenlerinde, açık soğutma nedeniyle kapalı olmayan ve hava ile yalıtılan birçok nokta vardır. Buraya su gelmesi kısa devreye ve donanımın kullanılamaz hale gelmesine yol açar.

Hoca suyun sistem odasına ulaşmasının iki yolunu anlatır. Birincisi sulu yangın söndürme sistemleridir: duman ya da sıcaklık algılandığında tavandaki vanalardan su püskürten sistemler. Küçük bir yangın belki üflenerek bile söndürülebilecekken suyun vereceği zarar yangınınkinden çok daha büyük olur; sistem odasında gazlı ya da vakumlu söndürme yapılmalıdır. Sulu söndürme sisteminin gerçek bir yangında ya da kazayla devreye girmesi ciddi bir risktir.

> **Hocanın vurgusu:** Sistem odasında sulu söndürme sistemine dikkat edin; suyun zararı yangının zararından büyük olabilir.

İkinci yol su iletim hatlarıdır. Sistem odasının yakınından geçen borular zamanla deforme olup delinebilir ya da patlayabilir. En büyük risk soğuk havalarda boru içindeki suyun donmasıdır: su donunca genleşir ve hat eklem yerlerinden patlar.

Selde ise suyun kendisi kadar, hatta daha fazla zararı geride kalan çamur verir. Çamur özellikle donanımın hareketli parçalarına zarar verir.

### 5.7 Kimyasal, radyolojik ve biyolojik tehlikeler

Slayttaki maddeler (ekrandan, 01:10:00):

- Kasıtlı saldırıdan ve kazayla boşalmadan kaynaklanan tehdit oluştururlar.
- Boşalan maddeler havalandırma sisteminden ya da açık pencerelerden, ışınım durumunda çevre duvarlarından içeri girebilir.
- Sel de biyolojik ya da kimyasal kirleticiler getirebilir.

Hocanın örnekleri: gazlı söndürme ya da vakumlu sistem kurulduysa bunun kazayla boşalması operatörler için ciddi tehdittir. Elektriksel sistemlerden kaynaklanan yüksek frekanslı ve yüksek şiddetli elektromanyetik ışınım donanıma zarar verebilir. Biyolojik tehdit derken böcek, fare, sıçan gibi canlılar kastedilir: sistem odasında elektrikli donanımın üzerinde gezen hayvanların çarpılması, ölmesi ve çürümesi kısa devreye yol açabilir.

Hoca, kimyasal tehditlerin neden fiziksel güvenlik konusu olduğunu açıklar: fiziksel güvenlik yalnız donanımın değil, BT sistemini işleten ve bakımını yapan personelin de güvenliğidir. Gaz ya da kimyasal bulaşma nedeniyle operatörlerin zehirlenip sistemi kullanamaz hale gelmesi de fiziksel tehdittir.

### 5.8 Toz ve canlı istilası

Slayttaki karşılaştırma (ekrandan, 01:15:00):

| Toz | Canlı istilası |
|---|---|
| Çoğu zaman göz ardı edilir | Geniş bir canlı yelpazesini kapsar |
| Dönen depolama ortamları ve bilgisayar fanları hasara en açık parçalardır | Yüksek nem küf ve mantara yol açabilir |
| Havalandırmayı da tıkayabilir | Özellikle ahşap ve kâğıda saldıran böcekler |
| Ani toz girişi şunlardan doğabilir: yakındaki bir binanın kontrollü yıkımı, döküntü taşıyan rüzgâr fırtınası, binadaki inşaat ya da bakım işleri | |

Hoca tozun ayakkabılarla, açık pencerelerden, yakındaki inşaatlardan ve bina içindeki küçük tadilatlardan (örneğin duvara matkapla dübel deliği açmak) geldiğini söyler; "yoktan var olmaz, o toz çıkıyorsa bir yere gidecek" diye vurgular. Toz fanların ve hareketli parçaların çalışmasını engeller; ikincil olarak bilgisayarın soğutulamamasına ve aşırı ısınmasına yol açar. İklimlendirme filtrelerini tıkayarak ortamın da soğutulamamasına neden olabilir. Canlılar ise yüksek nemde çoğalır ve elektronik cihazların çalışamaz hale gelmesine, elektriğe kapılıp ölmeleri halinde kısa devreye yol açabilir.

## 6. Teknik tehditler

Teknik tehditlerin merkezinde elektrik vardır, çünkü BT sistemi elektrikle çalışır (ekrandan, 01:45:00). Slayttaki güç sorunları:

- **Düşük gerilim** (under-voltage): gerilim düşüşleri, kısmi kesintiler (brownout) ve tam kesintiler; hizmeti keser.
- **Yüksek gerilim** (over-voltage): dalgalanmalar, arızalar, yıldırım; çipleri yakabilir.
- **Gürültü**: güç hatlarındaki gürültü cihazın çalışmasını bozabilir.

Hoca düşük gerilimi şöyle örnekler: belirli bir akım için yapılmış bir prize üçlü priz üstüne üçlü priz takılarak çekilen akım artırılırsa gerilim düşümü artar ve kablo ısınır. Bu hem yangın riski hem düşük gerilim riski doğurur; düşük gerilimde AC-DC dönüştürücüler düşük gerilim üretir ve cihazlar zarar görebilir. Yüksek gerilim yıldırım düşmesi ya da gerilim dalgalanmalarından doğar.

Gürültüyü hoca Faraday'ın indüksiyon yasasıyla açıklar: manyetik alan içinde hareket eden ya da değişen bir manyetik alana maruz kalan iletkende gerilim indüklenir. Bu gerilim cihaza zarar verecek düzeyde olabilir ya da iletilen sinyali değiştirebilir. STP ya da BNC kablolu bir iletim hattındaki bu dalgalanmalar, iletilen bitlerin karşı tarafta farklı algılanmasına yol açar.

**Elektromanyetik girişim (EMI)** kutusundaki maddeler (ekrandan, 01:45:00):

- Güç hattı boyunca gürültü, motorlar, fanlar, ağır ekipman, diğer bilgisayarlar, cep telefonları, mikrodalga röle antenleri ve yakındaki radyo istasyonları,
- gürültü hem boşlukta hem de güç hatları boyunca yayılabilir,
- bilgisayarlarda aralıklı sorunlara yol açabilir.

Hoca örnek olarak yakındaki güçlü bir radyo istasyonunun gürültüsünün sinyalin doğru iletilmemesine, çakışmalara, paket kayıplarına ve hatalara yol açabileceğini söyler. Gürültü bilgisayarın içindeki bileşenlere de zarar verebilir.

## 7. İnsan kaynaklı tehditler

Slayttaki maddeler (ekrandan, 01:50:00):

- Daha az tahmin edilebilir, önlemleri aşacak şekilde tasarlanır, başa çıkılması daha zordur.
- Şunları içerir:
  - Yetkisiz fiziksel erişim: bilgi varlıkları genellikle kısıtlı alanlarda bulunur; bu erişim hırsızlık, vandallık ya da kötüye kullanım gibi başka tehditlere yol açabilir.
  - Ekipman ya da veri hırsızlığı: gizli dinleme (eavesdropping) ve hat dinleme (wiretapping) bu gruptadır; içeriden biri ya da yetkisiz erişim kazanmış bir dışarıdan biri tarafından yapılabilir.
  - Ekipman ya da veriye vandallık.
  - Kaynakların kötüye kullanımı.

Hoca insanı davranışı tahmin edilmesi çok zor bir varlık olarak tanımlar. Önlemi alması gereken insanın kendisi de bir tehdittir. Patronuna kızmış, morali bozuk, maaşını yetersiz bulan, terfi edemeyen, maddi çıkarı olan ya da başka yerden daha yüksek maaşlı teklif almış bir çalışan potansiyel tehdittir. Bu yüzden insan kaynaklı tehditler teknik tehditlerden daha karmaşık ve çok parametreli bir sorundur. Örnekler: sistem odasına ya da binaya yetkisiz girme, bir cihazın çalınması. Çalınan cihaz satılabilir ya da casusluk ve dinleme için kullanılabilir. Sonuç cihazlara, belgelere ve verilere zarar verilmesi ya da kaynakların kötüye kullanılması olabilir.

## 8. Önleme ve etki azaltma önlemleri

Slayttaki önlemler (ekrandan, 01:55:00):

- Önleme yollarından biri bulut bilişim kullanımıdır.
- Uygun olmayan sıcaklık ve nem: çevre kontrol ekipmanı, güç kaynağı.
- Yangın ve duman: alarmlar, önleyici tedbirler, yangın etkisini azaltma; duman dedektörleri, sigara yasağı.
- Su: hatların yönetimi, ekipmanın konumu, kesici sensörler.
- Diğer tehditler: uygun teknik karşı önlemler, toz girişinin sınırlanması, haşere kontrolü.

Hoca bulut bilişimi risk yönetimiyle ilişkilendirir. Risk değerlendirmesi derslerinde riskin transfer edilebileceği, azaltılabileceği ya da kabullenilebileceği görülmüştü. Sistemi buluta taşımak riski transfer etmektir: depremden, yangından, selden, elektrik dalgalanmasından, donanım ya da veri hırsızlığından kaynaklanan fiziksel riskler bulut sağlayıcıya geçer.

Diğer önlemleri hoca şöyle açar: sıcaklık ve nem kontrolü için klima, online UPS ve gerilim dalgalanmalarına karşı regülatör konabilir. Yangın ve dumana karşı alarm ve söndürme sistemi kurulur, sistem odasında sigara içilmesi yasaklanır. Su hatlarının geçtiği yerlere göre donanımın konumu ayarlanır ya da suyu algıladığı anda elektriği kesip sistemi yalıtan otomatik devre kesici sensörler konur. Toza ve gürültüye karşı temiz oda kurulabilir; böceklere karşı ilaçlama yapılır ve giriş noktaları kapatılır.

Teknik tehditlere karşı her kritik cihaza UPS konabilir. Elektromanyetik girişime karşı Faraday kafesiyle kalkanlama yapılabilir; hoca duvarların kurşun levhalarla kaplanarak dış elektromanyetik etkiden korunmayı örnek verir.

İnsan kaynaklı tehditlere karşı hocanın saydığı önlemler: kilit mekanizmaları, özellikle diskler gibi taşınabilir donanıma takip cihazları, güvenlik donanımlarının güç anahtarlarıyla kontrolü, izinsiz giriş sensörleri, alarmlar ve sistemi 7/24 gerçek zamanlı uzaktan izleyen güvenlik kameraları. <!-- BELİRSİZ: insan kaynaklı tehditlere karşı önlem slaytı karelerde görünmüyor; altyazıda bir madde "ekranlar" olarak geçiyor, anlamı doğrulanamadı. -->

> **Ek bilgi (derste anlatılmadı):** Faraday kafesi, iletken bir kabuğun dış elektrik alanlarını iç bölgeden uzak tutması ilkesine dayanır. Kalkanlamada genellikle bakır ya da çelik gibi iletken malzemeler ve topraklama kullanılır; kurşun daha çok iyonlaştırıcı ışınıma karşı tercih edilir.

## 9. Fiziksel güvenlik ihlallerinden kurtarma

Bütün önlemler alınsa da bir fiziksel güvenlik açığı oluşabilir. Bundan geri dönüş için slayttaki maddeler (ekrandan, 02:00:00):

**Kurtarmanın en temel unsuru yedekliliktir (redundancy):**

- Veri kaybından kurtarmayı sağlar.
- İdeal olarak bütün önemli veriler saha dışında (off-site) bulunmalı ve olabildiğince sık güncellenmelidir.
- Toplu (batch) şifreli uzak yedekleme kullanılabilir.
- Kritik durumlar için işletimi anında devralmaya hazır bir uzak sıcak saha (hot site) kurulabilir.

**Fiziksel ekipman hasarından kurtarma:**

- Hasarın türüne ve temizliğe bağlıdır.
- Felaketten kurtarma uzmanları gerekebilir.

Hoca yedeğin yerini vurgular: yedek alınıp aynı yerde tutulursa bir hırsızlıkta, yangında ya da depremde asıl disk ve yedek disk birlikte kaybolur. İdeal olan, rutin aralıklarla, sistemin bulunmadığı başka bir konumda yedek almaktır. Yedeğin gizliliği için şifreleme yapılır. Ekipman tarafında kurtarma hasarın boyutuna bağlıdır: deprem binayı yıktıysa geri dönüş yeni bir bina yapmaktır; sel baskını olduysa ortamın temizlenmesi ve zarar gören cihazların yenilenmesidir. Bunun için teknik bir kurtarma planı (recovery plan) hazırlanmalıdır.

Ders planında yer alan "örnek kurumsal fiziksel güvenlik politikası" başlığı derste ayrıca anlatılmadı; ders kurtarmadan doğrudan bütünleştirme konusuna geçti.

## 10. Fiziksel ve mantıksal güvenliğin bütünleştirilmesi

### 10.1 Bütüncül bakış

Bir BT sistemi, bir fiziksel donanım üzerinde çalışır; donanım bir odadadır, oda bir binada, bina bir kurumdadır. Kullanıcılar, veritabanındaki bilgiler ve ağ donanımı birlikte ayakta durmalıdır. Bu yüzden mantıksal kavramın yanında fiziksel kavrama da dikkat edilir: sisteme güvenlik duvarları ya da biyometrik erişim kontrolüyle giriş korunuyorsa, o güvenlik duvarının bulunduğu konumun da fiziksel güvenliği sağlanmalıdır.

Hoca, birçok algılama ve önleme cihazının merkezi bir kontrol yapısına bağlanmasının daha etkin olduğunu ve bu bütünleştirmenin fiziksel ve mantıksal güvenlik işlevlerinin birlikte değerlendirilmesi ve kullanılması anlamına geldiğini söyler.

### 10.2 FIPS 201 PIV sistem modeli

Bu bütünleştirme için bir standart vardır: FIPS 201, kişisel kimlik doğrulama (Personal Identity Verification, PIV). ABD federal kurumları ve yüklenicileri için PIV kartını tanımlar. Hoca derste 201-1 sürümünü anar ve güncel sürümün 2022'de yayımlanan 201-3 olduğunu, internetten açık olarak indirilebildiğini söyler.

Slayttaki model (ekrandan, 02:05:00; "Figure 16.2 FIPS 201 PIV System Model") üç alt sistemden oluşur:

**PIV kart çıkarma ve yönetimi (PIV Card Issuance and Management):**

- Kimlik profili çıkarma ve kayıt (identity profiling & registration),
- kart basma ve bakım (card issuance & maintenance),
- anahtar yönetimi (key management),
- PKI dizini ve sertifika durum yanıtlayıcısı (PKI directory & certificate status responder).

Bu üç süreç sırayla birbirine bağlıdır (kayıt → kart basma → anahtar yönetimi → PKI dizini). Hoca bu kısmı kimliğin doğrulanması, kartların basılması ve anahtarların yönetilmesi olarak özetler; açık anahtarların tutulduğu dizin sertifika ve yetkilendirme bilgisini verir.

**PIV ön yüzü (PIV Front End):**

- Kart okuyucu/yazıcı,
- PIV kart,
- PIN giriş cihazı,
- biyometrik okuyucu.

Kullanıcı karta, PIN'e ve biyometrik okuyucuya (parmak izi, göz, yüz) etkileşir. Ön yüzden gelen bilgi hem kart çıkarma kısmına (kayıt ve bakım için) hem erişim kontrolüne gider.

**Erişim kontrolü (Access Control):**

```text
Fiziksel erişim kontrolü:
  I&A  ->  Yetkilendirme (Authorization)  <-  Yetkilendirme verisi
                     |
                     v
              Fiziksel kaynak

Mantıksal erişim kontrolü:
  I&A  ->  Yetkilendirme (Authorization)  <-  Yetkilendirme verisi
                     |
                     v
              Mantıksal kaynak

I&A = Identification and Authentication (tanımlama ve kimlik doğrulama)
```

Şekildeki gösterim kuralları: oklar bilgi akışının yönünü, dikdörtgenler süreçleri, yamuk ve silindir şekilleri bileşenleri gösterir; koyu gölge PIV alt sistemlerini, açık gölge ilişkili alt sistemleri belirtir.

Hoca fiziksel erişim kontrolünü kişinin iddia ettiği kişi olduğunun doğrulanması ve ardından yetkilendirilmesi olarak açıklar. Fiziksel kaynaklar diskler, bantlar ya da donanımlardır. Aynı yapı mantıksal tarafta da geçerlidir: bir bilgisayara ya da yönlendiriciye giriş yapılırken tanımlama, erişim kontrolü ve yetkilendirme adımları uygulanır; mantıksal kaynaklar CPU, disk alanı, veriler ve tablolardır. Hoca bunların erişim kontrolünün iki yüzü olarak değerlendirilmesi gerektiğini hatırlatır.

### 10.3 Örnek: büyük bir market zinciri

Hoca bütünleştirmeyi büyük bir market zinciri ya da büyük bir şirket örneğiyle anlatır. Merkezde PIV, erişim kontrolü ve yetkilendirme veritabanları vardır. Binaya fiziksel giriş biyometrik okuyucular ve kartlarla yapılır. Kasalar da sisteme bağlanarak akıllı kartla alışveriş yapılabilir. Kartları basan otorite fotoğrafı çeker, kartı basar ve programlar, biyometrik verileri girer. Kullanıcıların sisteme girişleriyle ilgili dizin hizmeti (Active Directory), insan kaynakları veritabanı ve stok gibi diğer veritabanları bu sisteme bütünleşik çalışır. Hoca bunu BT yönetiminden çok bilginin yönetimi olarak görülmesi gereken bütüncül bir yaklaşım olarak niteler. <!-- BELİRSİZ: bu örneğin şekli karelerde görünmüyor; anlatım altyazıdan. -->

### 10.4 Korunan alanların güvenlik ve kontrol dereceleri (FM 3-19.30)

FM 3-19.30 standart belgesi korunan alanları güvenlik ve kontrol derecesine göre dört sınıfa ayırır (ekrandan, 02:10:00):

| Sınıf | Tanım |
|---|---|
| Kısıtlamasız (Unrestricted) | Tesisin güvenlik ilgisi olmayan alanı |
| Kontrollü (Controlled) | Kısıtlı alanın, genellikle sınırlı ya da dışlama alanının yakınındaki ya da çevresindeki kısmı. Giriş, erişim ihtiyacı olan personelle sınırlıdır. İçerideki hareket her zaman kontrol edilmez, çünkü yalnız girmek güvenlik varlığına erişim sağlamaz. İdari kontrol, emniyet ya da sınırlı veya dışlama alanı için derinlemesine güvenlikte tampon bölge olarak kullanılır |
| Sınırlı (Limited) | Güvenlik varlığına yakın kısıtlı alan. Kontrolsüz hareket güvenlik varlığına erişime izin verebilir. Refakat ve diğer iç kısıtlamalar sınırlı alan içinde erişimi önleyebilir |
| Dışlama (Exclusion) | Güvenlik varlığını içeren kısıtlı alan. Kontrolsüz hareket güvenlik varlığına doğrudan erişim sağlar |

Hoca bu sınıfları şöyle yorumlar: kısıtlamasız alanda herhangi bir güvenlik kontrolü yoktur. Kontrollü alana kimliği olan herkes ya da ziyaretçi girebilir; kısıtlama yalnız kimin, hangi amaçla girdiğiyle ilgilidir. Sınırlı alana kontrollü alana giren herkes giremez, ancak birinin refakatinde girilebilir. Dışlama alanına yalnız bir ya da birkaç yetkili kişi girebilir. Hocanın gösterdiği erişim kontrol modeline göre içe doğru gidildikçe kontroller birikir: dıştaki alana kimlik kontrolü olmadan girilir, kontrollü alana kimlik kontrolüyle, sınırlı alana biyometrik kontrolle, dışlama alanına ise şifre ve biyometrik kontrolün birlikte uygulandığı daha sıkı bir denetimle girilir. <!-- BELİRSİZ: erişim kontrol modeli şekli karelerde görünmüyor; katman-kontrol eşleşmesi altyazıdan kuruldu. -->

## Örnek Sorular

Derste ekranda soru gösterilmedi. Aşağıdaki sorular hocanın derste sözlü olarak sorup kendisinin cevapladığı sorulardır.

**Soru 1** (derste sözlü, 00:42:33): Fiziksel güvenlik neleri içerir?

> **Cevap:** İki gereksinimi vardır: fiziksel altyapının (donanım, tesis, iletim hattı, elektrik ve iklimlendirme altyapısı, personel) zarar görmeye ve yok olmaya karşı korunması ve fiziksel altyapının kötüye kullanılmasından (vandallık, hırsızlık, bilginin kopyalanması, servis hırsızlığı, yetkisiz giriş) doğacak zarara karşı korunması.

**Soru 2** (derste sözlü, 00:57:08): Tornado ve hurricane ölçekleri bir bilgisayar güvenliği dersinde neden önemlidir?

> **Cevap:** Sistemin bulunduğu bölgedeki afet tehdidine göre tahliye planı, binanın şekli, yapısı ve konumu belirlenmelidir. Fiziksel olarak zarar gören bir sistem mantıksal olarak işletilemez.

**Soru 3** (derste sözlü, 01:05:26): Suyun BT donanımına verdiği zararın ana kaynağı nedir ve su sistem odasına nasıl ulaşabilir?

> **Cevap:** Ana zarar elektriksel kısa devredir. Su, sulu yangın söndürme sistemlerinin (gerçek yangında ya da kazayla) devreye girmesiyle ya da yakından geçen su borularının delinmesi, patlaması veya donup genleşerek eklem yerlerinden çatlamasıyla gelebilir; selde ayrıca geride kalan çamur zarar verir.

**Soru 4** (derste sözlü, 01:46:39): Yüksek gerilim neye yol açar ve neden oluşabilir?

> **Cevap:** Çiplerin yanmasına yol açabilir; yıldırım düşmesi ya da gerilim dalgalanmaları nedeniyle oluşur.

## Dersin Toparlaması

Bu derste bilgi sistemleri güvenliğinin fiziksel boyutu işlendi. Mantıksal güvenliğin yazılım ve iletişim tabanlı tehditlere, fiziksel güvenliğin bilgi sistemlerine ve onları kullanan insanlara, tesis güvenliğinin ise bütün tesisteki insan ve varlıklara odaklandığı görüldü. Fiziksel tehditler çevresel (doğal afetler, sıcaklık, yangın, su, kimyasal/radyolojik/biyolojik tehlikeler, toz ve canlı istilası), teknik (elektrik sorunları ve EMI) ve insan kaynaklı (yetkisiz erişim, hırsızlık, vandallık, kötüye kullanım) olarak gruplandı. Her grup için önleme ve etki azaltma önlemleri, ardından yedekliliğe dayanan kurtarma yöntemleri ele alındı.

Son bölümde fiziksel ve mantıksal güvenliğin FIPS 201 PIV modeliyle nasıl tek bir kimlik ve erişim kontrol altyapısında birleştirilebileceği ve FM 3-19.30'daki alan sınıflarıyla erişimin katman katman nasıl sıkılaştırıldığı gösterildi. Hoca, yönetimsel konuların lisansüstü düzeyde sistemi üstten yönetmek açısından önemli olduğunu ve ilerleyen derslerde şifrelemeye daha ayrıntılı girileceğini belirtti.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
