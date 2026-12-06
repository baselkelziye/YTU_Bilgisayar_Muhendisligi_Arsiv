# Ders 12 Genişletilmiş Notu: Öğrenci Girişim Projesi Sunumları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin biçimi
- 2. Sunum 1: Yapay zekâ destekli akıllı priz
- 3. Sunum 2: Sanal gerçeklikle sanal gezinti hizmeti
- 4. Sunum 3: IoT ile akıllı ev otomasyon sistemi kurulumu
- 5. Sunum 4: "Simple" sağlıklı yaşam mobil uygulaması
- 6. Sunum 5: "Hezarfen" uçak bakım, onarım ve yönetim yazılımı
- Dersin Toparlaması

## 1. Dersin biçimi

Bu kayıt bir Zoom oturumudur ve önceki derste başlayan öğrenci sunumlarının devamıdır. Hocanın kamerası kapalıdır (ekrandan, 00:05:00); hoca konu anlatmaz, yalnız grupları sırayla çağırır ve her sunumun sonunda "sorusu olan var mı?" diye sorar. Bu derste hiçbir sunumdan sonra soru gelmez ve hoca sunumlar hakkında yorum yapmaz.

Gruplar, dönem boyunca hazırladıkları iş fikirlerini bir TÜBİTAK girişimcilik destek başvurusu biçiminde sunar; bazı slaytlarda TÜBİTAK logosu yer alır (ekrandan, 00:55:00). Önceki derslerde proje önerisinin bölümleri (sorun ve ihtiyaç, yenilikçi yön, rakip analizi, iş paketleri, risk, finansal plan) üzerinde durulmuştu. Bu derste bu bölümlerin öğrenci projelerinde nasıl doldurulduğu görülür. Aşağıda beş sunum sunuluş sırasıyla verilmiştir.

## 2. Sunum 1: Yapay zekâ destekli akıllı priz

### 2.1 IoT tanımı ve sorun

Grup projesini "yapay zekâ ile desteklenmiş nesnelerin interneti ve akıllı ev" olarak tanıtır. Nesnelerin interneti (Internet of Things, IoT), fiziksel nesnelerin birbirleriyle ya da daha büyük sistemlerle bağlantılı olduğu bir iletişim ağıdır. Bunun olabilmesi için ortada bir nesne bulunmalı ve bu nesne internete bağlanabilmelidir.

Sorun ve ihtiyaç bölümünde günlük hayattan örnekler verilir. Evde olmadığımız zamanlarda açık kalan bir kahve makinesi can ya da mal kaybına yol açabilir; açık kalan bir klima ya da ütü ekonomik ve çevresel zarar doğurur. Açık kalan tek bir ampul küçük bir sarfiyat gibi görünse de toplumun tamamı düşünüldüğünde büyük bir kayıptır. Konfor tarafında da sabah uyandığımızda çayın ya da kahvenin hazır olması, ev sıcaklığının ayarlanmış olması gibi kolaylıklar istenir.

### 2.2 Çözüm fikri ve teknolojik doğrulama

Grup, bilgi teknolojileri ve yapay zekâdaki gelişmelerle akıllı ev ürünlerinin yaygınlaştığını, ancak yeni akıllı ürün satın almanın pahalı olduğunu söyler. Fikirleri şudur: neredeyse bütün elektrikli cihazlar enerjiyi prizden aldığı için priz ile cihaz arasına konacak akıllı bir aparat birçok ihtiyaca cevap verebilir. Komutlar bulut üzerindeki sunucularda çalışan makine öğrenmesi ve derin öğrenme yöntemleriyle otomatik olarak üretilecektir.

Ürün slaytı (ekrandan, 00:10:00) sistemi şöyle tanımlar:

- Sistem, bir modem üzerinden internete erişen bir akıllı priz ile bütün kural ve yapay zekâ işlemlerinin yapılacağı bulut yapısından oluşur.
- Bulut yapısı Türkiye'deki veri merkezlerinde barındırılacaktır.
- Kurallar, ayarlar, yapay zekâ, eşleştirme, verilerin analiz edilip kural önerileri sunulması gibi bütün işlemler, internet erişimi olan herhangi bir mobil cihaz üzerinden buluttaki sistemlerle kontrol edilecektir.

İkinci konuşmacı ürünün nasıl çalıştığını anlatır. Prizin üzerinde bir eşleşme butonu ve bulut bağlantısı için bir cihaz kimliği vardır; bulut kimliği ve bağlantı bilgisi ürünün üzerinde yazılıdır. Priz Wi-Fi ile eşleştirildikten sonra buluta otomatik bağlanır. Makine öğrenmesi, veri ambarı ve cihaz yönetimi bulutta yapılır; arada başka bir aparata ihtiyaç yoktur. Kullanıcı buluttaki kurallara telefon, bilgisayar ya da televizyondaki bir web tarayıcısından erişebilir. Mobil uygulama da olacaktır, ama ilk aşamada web arayüzü hedeflenir.

### 2.3 Pazar verileri

Grup, IoT pazarının hızla büyüdüğünü göstermek için istatistik sitelerinden ve bir iş haberleri sitesinden veriler aktarır: IoT pazar gelirinin 2017'de 100 milyar dolar, 2019'da 212 milyar dolar olduğu, 2025'te 1,6 trilyon dolara ulaşmasının beklendiği; internete doğrudan bağlı IoT cihaz sayısının 2018'de 22 milyar olduğu ve 2025'te 38 milyara çıkmasının beklendiği; başka bir kaynağa göre 2025'te 55 milyardan fazla IoT cihazı olacağı söylenir.

> **Ders sonrası not:** Konuşmacı cihaz sayısı için "38 milyar dolar" der; söz konusu olan cihaz sayısıdır, birim büyük olasılıkla "38 milyar cihaz" olmalıdır.

### 2.4 Rakip analizi

Rakip tablosu (ekrandan, 00:15:00) yerli (Vestel, Arçelik) ve yabancı (Samsung, Xiaomi) firmaları proje çıktısıyla karşılaştırır:

| Ölçüt | Vestel | Arçelik | Samsung | Xiaomi | Proje çıktısı |
|---|---|---|---|---|---|
| Menşei | Yerli | Yerli | Güney Kore | Çin | Yerli |
| Akıllı priz | Değil | Evet | Evet | Evet | Evet |
| Akım koruması | - | - | Yok | Var | Var |
| Yapay zekâ | Yok | Yok | Yok | Düşük oranda | Yüksek |
| Web üzerinden yönetim | Yok | Yok | Yok | Var | Var |
| Direkt bulut bağlantısı | Yok | Yok | Yok | Bazı modellerde | Var |
| Maliyet | Orta | Yüksek | Çok yüksek | Yüksek | Orta |

Grup bu tabloyu şöyle yorumlar. Vestel'in ürünü tam bir akıllı priz değildir; bir yere bağlanmaz, yalnız cihaz üzerinden açılıp kapatılabilir. Türkiye'de elektrik sık gidip geldiği için ürüne akım koruması eklenmek istenmiştir; Vestel ve Arçelik bunu maliyet nedeniyle kullanmamış, Samsung'da da yoktur, Xiaomi'de vardır. Projeyi diğerlerinden ayıran en önemli özellik yapay zekânın kullanılmasıdır; Xiaomi bunu yalnız düşük oranda başlatmıştır. Ayrıca diğer firmaların ürünleri bir ağ geçidine (gateway) ihtiyaç duyarken projedeki priz doğrudan internete bağlanarak gerçek bir IoT cihazı gibi verisini buluta gönderir. Maliyet Türkiye şartlarında orta düzeydedir.

### 2.5 Hedef kitle, gelir modeli ve zaman planı

Hedef kitle internet erişimi olan bütün evlerdir. Gelir modeli cihaz bazlı fiyatlandırmadır; bulut erişimi ayrıca ücretlendirilmez, ürünle birlikte 5 yıl desteklenir, bu süreden sonra ek özelliklere erişilemez. İlk yıl 500 müşteri ve 99 TL satış fiyatı hedeflenir; bu da $500 \times 99 = 49.500$ TL ciro eder. Enflasyon ve bazı bileşenlerin yurt dışından gelmesi nedeniyle fiyatın her yıl artarak dördüncü yılın sonunda 200 TL'ye ulaşması beklenir; dördüncü yılın sonunda yıllık 1500 adet satış ve yaklaşık 300 bin TL ciro öngörülür.

> **Ders sonrası not:** 1500 adet × 200 TL = 300.000 TL eder; sunumdaki dördüncü yıl cirosu bu çarpımla tutarlıdır.

Toplam proje süresi 12 aydır: prototipleme dahil cihaz geliştirme yaklaşık 10 ay, tasarım ve iyileştirme 2 ay olarak planlanır. (Konuşmacı önce 9 ay, sonra 10 ay der; 10 + 2 = 12 olduğu için 10 ay toplamla tutarlıdır.)

## 3. Sunum 2: Sanal gerçeklikle sanal gezinti hizmeti

### 3.1 İş fikri

İkinci grup projesini bir sosyal girişim, bir tür yardımlaşma projesi olarak tanıtır: bir ürün üretmezler, bir sistem kurarlar. Sunum akışı şöyle verilir: ekibin tanıtımı, iş fikrinin özeti, sanal gerçeklik (VR) teknolojisinin kullanım alanları, projenin hedeflediği alanlar, hedef kitle, rakip analizi, ticari beklenti ve finansal plan.

İş fikri slaytı (ekrandan, 00:20:00): çeşitli kısıtlar nedeniyle seyahat etme ya da bir yeri gezme imkânı bulunmayan kişilere, gönüllülerin 720 derece VR kameralarla kaydettiği görüntüleri sanal gerçeklik gözlükleriyle izletmek; böylece hem psikolojik rahatlama hem de kısıtları aşarak gezme ihtiyacının karşılanması. Gezilecek yerler grup tarafından ya da müşterinin isteğine göre seçilir; turistik yerler, açık ve kapalı alanlar olabilir. Slayta göre günümüzde VR kameralarla gerçeğe yakın görüntü kaydedilebildiği için proje teknolojik olarak yapılabilirdir; kulaklıklar ve ses ortamıyla gerçekçilik artırılabilir.

### 3.2 VR teknolojisinin kullanım alanları

Grup VR'ın temel kullanım alanlarını sıralar:

- Eğitim: En verimli ve en sık kullanım alanıdır. Pilotluk, kaptanlık gibi acemiyken denenmesi hayati risk taşıyan beceriler öğrencilere ve stajyerlere sanal ortamda risksiz biçimde öğretilir.
- Sağlık: Yeni başlayan bir hekim canlı organ üzerinde işlem yapamayacağı için cerrahi uygulamalar VR ortamında, el hareketleri izlenerek çalışılır.
- Mimarlık ve inşaat: Üç boyutlu canlandırma, yapı tamamlanmadan önce gösterilerek ön satış ya da onay almak için pazarlama amaçlı kullanılır.
- Kültür ve turizm: Müze sayfalarındaki 3B müze gezintileri gibi; projeye en yakın, ama sabit bir biçimi.
- Eğlence: Oyun ve filmlerde kullanıcıyı içerikte yaşıyormuş gibi hissettirmek.

Örnek olarak bir video oynatılır (ekrandan, 00:25:00): Havelsan'ın VR teknolojisiyle geliştirdiği paraşüt simülatörü ile askerlere paraşüt pratiği kazandırılmaktadır. Grup, paraşüt ya da uçak deneyimini isteyip korkusu ya da imkânı olmayanlar için de benzer bir deneyimin bir kez kaydedilip sonra izletilebileceğini söyler.

### 3.3 Hedef kitle ve rakip analizi

İkinci konuşmacı eğitim alanının genişletilebileceğini (ör. tıpta ameliyat eğitimi), doğal güzellikler, müzeler ve tarihi mekânların gezdirilebileceğini, tiyatro, sinema ya da konser gibi etkinliklere de katılım sağlanabileceğini anlatır. Hedef kitle: yatağa bağımlı hastalar, huzurevindeki yaşlılar, yetiştirme yurdunda yaşayan çocuklar, yurt dışına çıkmak isteyip maddi nedenlerle ya da zaman bulamadığı için çıkamayanlar.

Rakip analizi:

- VR oyun merkezleri: Amaç kullanıcıya duygusal haz vermektir, ama hizmetten yararlanmak için işletmeye fiziksel olarak gitmek gerekir; yatağa bağımlı biri için bu mümkün değildir, dolayısıyla hedef kitle kısıtlıdır.
- Önceden kaydedilmiş hazır görüntüler sunan ABD merkezli bir şirket: Görüntüler müşterinin istediği yerlerde değil, şirketin belirlediği yerlerde kaydedilir.
- Google'ın sokak görüntüsü uygulaması: Sınırlı alanlarda VR desteği vardır, ama görüntüler araçla kaydedildiği için yürüme hissi vermez; insan yürüme hızından hızlı kaydedildiğinden görüntü akışı gerçek dışıdır ve kapalı alanlar ya da aracın giremediği yerler kaydedilemez.
- 3B müze gezintileri: Sabit ve kısıtlı alanlarda kayıt yapılır; hizmet alanı ve ticari gelir imkânı sınırlıdır.

### 3.4 Ticari beklenti ve sürdürülebilirlik

Ticari beklenti slaytı (ekrandan, 00:30:00) gelir yollarını şöyle sıralar:

- Kaydedilmiş görüntüleri izleyenlerden hizmet ücreti alınacaktır.
- Görüntüler kaydedilirken reklam veren işletmelerin afişlerinin görüntüde görünmesi sağlanarak gelir elde edilecektir.
- Fizik tedavi, psikolojik tedavi gibi alanlardan başlayarak sağlık sektörüne hizmet sunulacak; toplu hizmet verilen sağlık işletmelerinden gelir elde edilecektir.
- Kullanılan sanal gerçeklik gözlüğü ve kameralar üzerine reklam giydirilerek gelir elde edilecektir.

Grup iş fikrinin en güçlü yanının sürdürülebilirlik olduğunu söyler. Her aşamada yeni cihaz almak gerekmez; aynı cihazlar birden fazla müşteri için kullanılabildiğinden donanım ihtiyacı giderek azalır. Zamanla kayıtlı görüntü sayısı arttıkça yeni kayıt ihtiyacı da azalır; böylece maliyet yıllar içinde düşer ve kâr artar. Teknoloji geliştikçe hizmet kalitesinin, VR'a ilgi arttıkça da müşteri kitlesinin büyüyeceği öngörülür.

Zaman planına göre iş fikri yaklaşık iki yıl içinde <!-- BELİRSİZ: süre altyazıda bozuk ("ikisinin içerisinde"); 20. ay ifadesinden iki yıl olduğu düşünüldü --> hayata geçirilecektir. Bu sürede marka adı ve logonun belirlenmesi, ofisin hazırlanması, malzeme ve personel temini, bulut ortamının seçilip kurulması, mobil uygulamanın geliştirilmesi, kargo firmasının seçimi, ürün paketlerinin hazırlanması, partner ve yatırım araştırması ve reklam çalışmaları yapılır; hizmetin 20. ay civarında kullanılmaya başlanması planlanır.

## 4. Sunum 3: IoT ile akıllı ev otomasyon sistemi kurulumu

### 4.1 Ev otomasyonu ve temel kavramlar

Üçüncü grup projesini IoT teknolojileri kullanılarak akıllı ev sistemleri kurulumu olarak tanıtır. Proje tanıtımı slaytı (ekrandan, 00:35:00): ev otomasyonu, elektronik ve bilgi teknolojisini birleştirerek evdeki farklı görevleri kontrol etmektir; son yıllarda yeni teknolojiler ve yapay zekâdaki ilerleme basit bir otomatik evi akıllı hale getirmiştir. Ev otomasyonu sıcaklığın ayarlanması, garaj kapılarının açılıp kapanması, merkezi kilitleme gibi günlük ev görevleri için temel otomatik çözümdür.

Ev otomasyonunun temel amaçları enerji verimliliği, güvenlik ve eğlencedir. Piyasada bunların farklı kısımlarını karşılayan cihazlar vardır, ama sorun bu cihazların birbiriyle etkileşime girmemesidir. Akıllı ev, cihazlarla bağlantı kurmak için IoT'yi kullanır; kablosuz ağın avantajı esneklik, basitlik ve maliyet verimliliğidir.

Grup temel kavramları tanımlar:

- IoT (nesnelerin interneti): Nesnelerin birbirleriyle ya da daha büyük sistemlerle bağlantılı olduğu iletişim ağı; internetsiz de çalışabilen cihazların yeteneklerini bir üst seviyeye taşır.
- Akıllı cihaz: IoT teknolojisini kullanan cihaz; internete bağlanıp birbirleriyle veri alışverişi yapabilir, uzaktan izlenip kontrol edilebilir ve birbirlerini harekete geçirebilir.
- Akıllı ev: Mobil uygulamalara bağlı IoT cihazları içeren herhangi bir ev; kullanıcı aydınlatmadan güvenlik sistemlerine kadar birçok şeyi kontrol edebilir.

### 4.2 Akıllı evin avantajları

- Güvenlik: Kablosuz hareket sensörleri ve akıllı kilitlerle alarm sistemleri kurulabilir; duman ve karbon monoksit dedektörleriyle kazaların önüne geçilir.
- Enerji verimliliği: Banyoda açık unutulan ışık uzaktan kapatılabilir; cihazların günün belirli saatlerinde otomatik kapanması sağlanabilir; elektrik tüketimi izlenip fark edilmeyen su kaçakları tespit edilebilir.
- Konfor: Eve gelmeden önce kışın sıcak, yazın serin bir ortam hazırlanabilir.
- Kolaylık: Uzaktan erişimle yakınlar için kapı kilidi açılabilir, ev sıcaklığı önceden ayarlanabilir.

### 4.3 Müşteri gereksinimleri ve toplantılar

Bir projeyi tamamlamak için müşteri ile hizmet sağlayıcı arasında toplantılar gerekir; bu toplantılar gereksinim ve kısıtların anlaşılmasını sağlar. Grup, akıllı ev otomasyon sistemi kurmak için dört toplantı öngörür:

1. Müşteriyle ilk görüşme: kaç sistemin otomatikleştirileceği, merkezi kontrol istenip istenmediği, kablosuz mu kablolu mu olacağı ve bütçe gibi gereksinimler belirlenir.
2. Proje ekibiyle toplantı: müşterinin sorun tanımı, ihtiyacı ve bunun nasıl karşılanacağı ele alınır.
3. Müşteriyle son toplantı: riskler ve tehditler tartışılır, gerekirse müzakere yapılır.
4. Ekip içi son toplantı: projenin farklı aşamaları planlanır.

Gereksinim tablosu (ekrandan, 00:40:00):

| Gereklilik | Tanım | Öncelik | İş üzerindeki etki |
|---|---|---|---|
| Cihazların uyumluluğu | Cihaz birbiriyle ve piyasada bulunan diğer önemli ürünlerle uyumlu olmalıdır. | Çok yüksek | Uyumluluğu sağlamak için aynı marka ve aynı satıcının ürünlerini satın almanız gerekir. |
| Kolay kontrol edilebilir | Sistem, merkezi uzaktan kumanda veya akıllı telefon uygulaması ile kolayca kontrol edilebilir olmalıdır. | Yüksek | Kullanılan cihazların API'sini kullanırken özel bir program tasarlamanız gerekiyor. |
| Güvenlik ve güç | Cihazlar, herhangi bir hasara ve herhangi bir teknolojik ihlale karşı yeterince güçlü olmalıdır. | Çok yüksek | Güvenlik ve güç, önceki gereksinimlerde zaten dikkate alındığından çok fazla etkilemez. |

Aynı gereksinimler çalışanlar ve satıcı açısından da değerlendirilir: çalışanlar uygun cihazları seçip entegrasyonu sağlamalıdır; satıcı ise aynı marka ve yüksek kaliteli cihaz satışından kâr elde eder.

### 4.4 Proje çıktıları, maliyet ve iş dağılımı

Projenin hedefi müşteri memnuniyetini esas alan, uyumlu, uygun maliyetli ve enerji verimli bir akıllı ev kurulumu; kurulumdan sonra güvenli bir ev ortamı ve evdeki otomasyonu tek dokunuşla kontrol eden bir sistemdir. Başarı için önemli çıktılar: modern ve uyumlu cihazların kurulumu, öngörülen sürede uygun maliyetli bir sistem sunulması, erken eğitim ve sonrasında destek, olası saldırılara karşı artırılmış güvenlikle merkezi olarak kontrol edilen bir sistem.

Maliyet, kullanılan kaynaklara, özellikle cihazların kalitesine ve uyumluluğuna bağlıdır. Kontrol uygulaması için açık kaynak yazılım ve çerçeveler, donanım için Raspberry Pi ve Arduino gibi kartlar kullanılarak maliyet düşük tutulabilir. İş dağılımı gereksinim toplantılarıyla başlar; planlama, cihaz seçimi, geliştirme, cihazların satın alınıp entegre edilmesi, kurulum ve müşteriye sistemin kullanımına dair eğitimle devam eder.

## 5. Sunum 4: "Simple" sağlıklı yaşam mobil uygulaması

### 5.1 Fikir ve içerik

Dördüncü grubun projesi, sağlıklı yaşam için basit işlevler sunan "Simple" adlı bir mobil uygulamadır. Sunum akışı: ekip, Simple'ın ne olduğu, motivasyon, rakip analizi, iş modeli, yöntemler, başarı kriterleri, iş paketleri, bütçe. Ekip slaytında ekip üyeleri ve projedeki görevleri (koordinatörlük, finans ve pazarlama, yazılım geliştirme, entegrasyon, UI/UX tasarım) tanıtılır (ekrandan, 00:45:00).

Uygulama, yoğun iş temposu yüzünden kendine vakit ayıramayan insanların sağlıklı yaşama daha kolay ulaşmasını amaçlar. Ana hizmetler:

- Diyetisyen eşliğinde beslenme danışmanlığı
- Kişisel antrenörlerle spor eğitimi
- Uzman psikologlarla psikolojik danışmanlık

Ek olarak uygulama sosyal bir platform da olacaktır: harekete teşvik eden aktiviteler, sosyal gruplar ve kullanıcıların birbirleriyle etkileşebileceği, fotoğraf paylaşım uygulamalarına benzer bir sosyal akış.

### 5.2 Motivasyon ve rakip analizi

Motivasyon olarak pandemiyle birlikte insanların günlük yaşamında ve ruh halinde değişiklikler olduğu belirtilir. Grup, bir sosyal hizmet araştırmaları dergisinde yayımlanmış, COVID-19 pandemisinin toplumsal etkilerini inceleyen bir anket araştırmasına dayanır: katılımcıların egzersiz ve sağlıklı beslenme çabasının %56,9, sosyal medya kullanma isteğinin %59,1 oranında arttığı, uyumakta zorlanma oranının %62,7 olduğu aktarılır. Bu bulgular, destek hizmetleriyle sosyal paylaşımı birleştiren bir uygulamanın sürdürülebilir olabileceği düşüncesine dayanak yapılır.

Rakip analizinde beslenme odaklı bir uygulama, popüler bir antrenman uygulaması ve bir psikolojik danışmanlık uygulaması incelenir. Beslenme uygulamasında kalori hesabı ve ne yenmesi gerektiğine dair yönlendirme vardır, ama bu çevrim dışı ve kişiselleştirilmemiştir; Simple'da ise danışmanla birebir iletişim vardır. Antrenman uygulamasındaki çevrim içi etkinlikler bir topluluğa yöneliktir, kişiye özel değildir. Psikolojik danışmanlıkta rakiple benzer hizmet verilir. Sosyal akış ve sosyal aktivite grupları rakiplerde yoktur.

### 5.3 İş modeli ve teknik yöntem

İş modeli üç adımdır: alanında uzman kişilerle (psikolog, diyetisyen, sporcu) görüşülerek platforma katılmaları sağlanır; uzmanlar ana hizmet başlıkları altında uzmanlık alanlarına göre kategorilendirilir; son kullanıcıya basit sorular sorularak talebine uygun hizmet ve kategoriye göre uzmanlar önerilir, böylece kullanıcı ile uzman buluşturulur.

Teknik tarafta uygulamanın hem iOS hem Android'de yer alması hedeflenir; grup araştırmasında mobil uygulama kullanımının web'e göre arttığını gözlemlediğini söyler. Android tarafında Kotlin, iOS tarafında Swift kullanılacak; veritabanında SQL ve NoSQL birlikte kullanılacak; geliştirme ortamı olarak iOS için Xcode, diğer tarafta VS Code; tasarım için Figma tercih edilecektir.

### 5.4 Başarı kriterleri

Başarı kriterleri slaytı (ekrandan, 00:50:00):

- 100K üzeri indirme
- Google Play Store'da ve App Store'da uygulama puanının 4+ olması
- Uygulama içerisinde en az 30 dk zaman geçirme ve sosyal akışın aktif kullanılması
- Satın alınan hizmetlerin periyodik olarak yeniden alınması
- Kullanıcıların danışmanlık seanslarını 30 dakikadan önce terk etmemeleri
- Yoğun işlem trafiğinde %99 oranında erişim sıkıntısı ve veri kaybının olmaması

Bu kriterlerin hepsi ölçülebilir niceliklerle ifade edilmiştir; bir başvuruda başarı ölçütlerinin bu biçimde sayısal verilmesi değerlendirmeyi kolaylaştırır.

> **Ek bilgi (derste anlatılmadı):** Son kriterdeki "%99 oranında erişim sıkıntısı olmaması" ifadesi, hizmet düzeyi anlaşmalarında (SLA) kullanılan erişilebilirlik (availability) kavramına karşılık gelir. %99 erişilebilirlik yılda yaklaşık 3,65 günlük kesintiye izin verir; bu yüzden kritik sistemlerde genellikle %99,9 ya da üzeri hedeflenir.

### 5.5 İş paketleri ve bütçe

Yazılım geliştirme ve UX tasarımı için yaklaşık 4 ay, testler için 3 ay ayrılır; pazarlama ve iş geliştirme danışmanlarıyla anlaşma ve pazarlama faaliyetleri son 2 aya planlanır. Bütçe kalemleri:

- Personel giderleri: 234.000 TL
- Alet, teçhizat, yazılım ve yayın giderleri (iki Mac bilgisayar, bir iPhone): 56.334 TL
- Hizmet alımı (yaklaşık iki aylık sosyal medya ajansı desteği): 40.000 TL
- Genel giderler (5 aylık fatura vb.): 5.000 TL

Toplam: $234.000 + 56.334 + 40.000 + 5.000 = 335.334$ TL; sunumda söylenen toplamla tutarlıdır.

## 6. Sunum 5: "Hezarfen" uçak bakım, onarım ve yönetim yazılımı

### 6.1 Şirket profili ve ihtiyaç

Son grup, adını Hezarfen Ahmet Çelebi'den alan, 2022'de kurulmuş varsayılan bir havacılık yazılımı şirketi kurgular. Ürün, uçak bakım, onarım ve yönetim (MRO) süreçleri için web tabanlı bir yazılımdır; grup Türkiye'de bu tür yerli bir yazılım bulunmadığını fark ettiklerini söyler. Yazılım filo ve ekip yönetimi ile kârlılık takibine de destek verir; içinde dönemsel raporlama, parça fiyatları ve teknisyen adam-saat ödemeleri gibi kalemleri izleyen bir finans modülü vardır.

Şirket profili slaytı (ekrandan, 00:55:00): "Hezarfen, tüm havacılık ihtiyaçlarını tek bir çatı altında toplayarak çözüm sunar." Sol sütunda teknolojik geliştirmeler, ihtiyaçların analizi, danışmanlık servisleri, kullanıcı eğitimleri, veri güvenliği, sistem özelleştirmeleri ve 7/24 destek; sağ sütunda şirketin birincil önceliğinin müşteri memnuniyeti olduğu, projelerin planlandığı zamanda teslim edilmesinin başarıyı kanıtladığı ve şirketin finansal yükümlülüklerini yerine getirdiği yazılıdır.

### 6.2 Modüller ve mobil bileşen

Yazılımın başlıca modülleri: mühendislik yönetimi, risk yönetimi, yer (hat) bakım hizmetleri, ikmal ve envanter yönetimi, bakım planlama, ekip yönetimi, kalite kontrol, mobil ve kiosk, finans. Kiosk, hangar gibi ortamlarda kullanılan, dokunmatik ekranlı, internete bağlı, barkod okuyabilen ayaklı bir bilgisayardır.

Hezarfen Mobile slaytı (ekrandan, 01:00:00) dört bileşen gösterir:

- Kâğıtsız bakım: iş emri operasyonları, ekip takibi, iş akış sistemleri, malzeme talepleri
- E-doküman: dijital imza, e-doküman düzenleyici, bulgu yönetim sistemi, mühür basımı
- Cross-platform: iOS, Android, duyarlı tasarım, bulut ortamı desteği, çevrim dışı destek, anlık bildirimler, gerçek zamanlı mesajlaşma
- Envanter operasyonları: envanter hareketleri, stok takibi, parça istekleri, ekipman takibi

Kâğıtsız bakımın gerekçesi şöyle anlatılır: bir uçağın bakımı için teknisyenin ilgili bölümün iş yöntemlerini ve iş sırasını kâğıda basması, uçağın başına dönüp bu sıraya göre çalışması gerekir. Bu hem kâğıt israfına hem adam-saat kaybına yol açar. Mobil cihazlarla (iOS ya da Android, tablet ya da telefon) iş emirleri, ekip takibi, iş akışları ve malzeme talepleri doğrudan cihazdan yapılır.

E-doküman tarafında dijital imza vardır. Havacılıkta bakım işini yapan teknisyen yetkili mührünü belgeye basmak zorundadır. Mührün kendisi elbette dijital ortama aktarılamaz; bunun yerine onaylanmış dijital bir kopyası bulunur ve teknisyen bunu e-dokümanlara basar.

Hangarlar büyüktür ve bazı noktalarda internet çekmeyebilir. Bu yüzden uygulama çevrim dışı çalışabilir; tablet internet çeken bir bölgeye geldiğinde cihazın yerel veritabanında tuttuğu bilgiler Wi-Fi üzerinden canlı sisteme otomatik aktarılır. Anlık bildirimler (push notification) gerçek zamanlı olabilmek için internet bağlantısı gerektirir.

Envanter tarafında teknisyen uçakta çalışırken bir malzemeye ya da takıma ihtiyaç duyarsa doğrudan tabletten talep oluşturur ve malzeme hazır olunca ilgili yerden alır. Mobil sistem olmasaydı teknisyen parçayı belirleyip takım deposuna kadar gidecek, sorumludan fiziksel olarak isteyip beklemek zorunda kalacaktı.

### 6.3 Proje gerekçesi ve hedef pazar

Gerekçe dört maddede toplanır: bir uçağın ağır bakımı ortalama bir ay sürebilir ve teknisyenler için yoğun bir dönemdir; bakım alanları kısıtlıdır ve yapılan işlemler yazılı formlarla, fiziksel kopyalarla takip edilir; bu nedenle sektörde kâğıtsız (paperless) yönteme ihtiyaç doğmuştur; günümüz teknolojisinde bu süreçler mobil cihazlarda yönetilebilecek kadar basitleşmiştir.

Hedef pazar: dünyada yüzden fazla bakım-onarım kuruluşu ve havayollarında yaklaşık 25 bin hava aracı olduğu tahmin edilir; bakım harcamaları, parça değişimi ve adam-saat nedeniyle havayollarının diğer harcamalarına göre büyük paya sahiptir. Pazar payları: ABD %35 (Boeing ve Lockheed Martin gibi üreticilerin bulunması nedeniyle), Avrupa %26, Asya-Pasifik %17 (ağırlıkla Hindistan kaynaklı bir yazılım), diğer bölgeler %22. ABD'de ve Avrupa'da öne çıkan birer rakip yazılım vardır. Grubun hedefi, kalan %22'lik dilimde yenilikçi çözüm arayan havayolu ve kargo şirketleridir. ($35 + 26 + 17 + 22 = 100$.)

### 6.4 Projenin amacı ve yenilikçi yönleri

Projenin amacı slaytı (ekrandan, 01:05:00): web tabanlı Hezarfen hava araçlarının bakım, onarım ve yönetimi teknik süreç takip ve uygulama yazılımının mobil platformlarda (iOS/Android), dijital imza, e-doküman ve elektronik tahtalar üzerinde kâğıtsız biçimde çalışması kapsamında şu sistemlerin tasarımı ve uygulanması hedeflenir:

- Mobil sistem altyapısı
- Anlık bildirim ve iş akış yönetim sistemleri
- Veri güvenliği, yedekleme ve senkronizasyon sistemleri
- Dijital imza, e-doküman ve e-board sistemleri
- Ekip yönetim ve takip sistemleri
- Kalite kontrol sistemleri

Yenilikçi yönler olarak şunlar sayılır: hangar içinde yakın mesafede kablosuz çalışan kişi tanıma, görev dağılımı, ekip planlama ve iş takibi için yazılımın dokunmatik tahtalara entegre edilmesi; mobil cihazlardaki dijital imza ile teknisyenlerin sivil havacılık otoritesince verilen yetki mühürlerini kullanabilmesi; yazılımın bütün marka ve modellerdeki mobil cihazlarla çalışabilmesi; uçak üreticilerinin bakım dokümanlarının SGML ve PDF olarak sisteme entegre edilmesi; bölge ve dil desteğiyle kullanıcı dostu arayüz.

### 6.5 İş akışı ve mimari

İş akış şemasında dört rol vardır: planlamacı, teknisyen, depo sorumlusu ve süpervizör. Teknisyen uçağın başında tabletten bir malzeme istediğinde istek depo sorumlusuna ve ilgili rollere iletilir. Depo sorumlusu malzemenin depoda olup olmadığına bakar; yoksa satın alma departmanına iletip hemen alınmasını ister ya da alternatif bir malzeme varsa onu teknisyene bildirir.

Mimari şöyle anlatılır: bir mobil sunucu anlık bildirimleri veritabanı sunucusuyla ilişkilendirir; uygulama sunucusu da aynı veritabanı üzerinde çalıştığı için teknisyen, depo sorumlusu, planlamacı ve yönetici bütün değişiklikleri anlık görür. Cihazlar e-board'larla, yani büyük dokunmatik ekranlarla entegre çalışır; tablette yapılan işlemler bu ekranlarda görüntülenip kontrol edilebilir ve yöneticiler genel bir görünüm elde eder.

### 6.6 Ar-Ge sürecinde kullanılacak araçlar

Araç ve yöntemler slaytı (ekrandan, 01:10:00):

1. Ionic Framework: hibrit framework, zengin plugin, dokümantasyon ve topluluk desteği, push notification sunucusu sağlaması. Tek kod tabanıyla iOS ve Android'e aynı anda yazılım geliştirip dağıtmaya imkân verir.
2. RESTful web sunucusu: veri akışını HTTP protokolü üzerinden sağlayarak platform bağımsız, esnek ve hafif bir yapı oluşturulması.
3. Apache Flume: Oracle veritabanındaki verinin mobil platformlara aktarımının sağlanması.
4. WebSocket: e-board'un kullanıcıyla etkileşime geçmesi, bildirim sunucusu ve mobil cihazlar arasında anlık veri senkronizasyonu.
5. Hezarfen Daemon: e-board ile haberleşme için web sunucusu oluşturulması.
6. Hezarfen Bluetooth Device Manager: e-board'un çevredeki mobil cihazlarla bağlantı kurması; grup burada da bir IoT yapısı olduğunu belirtir.

> **Ders sonrası not:** Altyazıda bu araç "Apache Film" olarak geçer; slayta göre doğru adı Apache Flume'dur.

> **Ek bilgi (derste anlatılmadı):** Apache Flume aslen büyük miktarda günlük (log) ve olay verisini toplayıp taşımak için geliştirilmiş bir veri akış aracıdır; ilişkisel veritabanı ile başka sistemler arasında toplu veri aktarımı için genellikle Apache Sqoop gibi araçlar da kullanılır. WebSocket ise istemci ile sunucu arasında tek bir TCP bağlantısı üzerinden çift yönlü, sürekli açık bir iletişim kanalı sağlayan protokoldür; anlık bildirim ve senkronizasyon için bu yüzden tercih edilir.

### 6.7 Ekonomik getiri tahmini

Grup hesaplarını bir tolerans payıyla yaptığını belirtir. Mobil platformlar dahil ürünün ortalama satış bedeli 2.300.000 TL, ortalama proje maliyeti 1 milyon TL olarak varsayılır. İlk yıl farklı deneyimler kazanmak için bir kargo firması ve bir yolcu havayolu olmak üzere iki yerli müşteriyle anlaşma hedeflenir; ilk yılın sonunda tahmini ciro 3 milyon TL'dir. İlk müşterilere (launch customer) indirim uygulanacaktır. Üçüncü yılın sonunda 13 müşteriye ulaşmak ve 35.750.000 TL ciro hedeflenir; bunlar arasında yurt dışı müşteriler de olacaktır.

> **Ders sonrası not:** Liste fiyatıyla 2 müşteri $2 \times 2.300.000 = 4.600.000$ TL eder; sunumdaki 3 milyon TL büyük olasılıkla ilk müşteri indirimini yansıtır. 13 müşteri liste fiyatıyla $13 \times 2.300.000 = 29.900.000$ TL eder; 35.750.000 TL'lik hedef büyük olasılıkla bakım-destek gelirleri ya da fiyat artışı gibi kalemleri de içerir, ancak sunumda bu ayrıştırma verilmez. Bir başvuruda getiri tahmininin hangi varsayımlardan hesaplandığının açıkça gösterilmesi gerekir.

## Dersin Toparlaması

Bu derste beş grup, TÜBİTAK girişimcilik başvurusu biçiminde hazırladıkları iş fikirlerini sundu: yapay zekâ destekli bir akıllı priz, yatağa bağımlı ve gezme imkânı olmayan kişiler için VR ile sanal gezinti hizmeti, IoT tabanlı akıllı ev kurulumu, uzmanlarla kullanıcıyı buluşturan bir sağlıklı yaşam uygulaması ve uçak bakımını kâğıtsız hale getiren bir havacılık yazılımı. Hoca bu derste konu anlatmadı ve sunumlara yorum yapmadı; sunumlardan sonra soru da gelmedi.

Sunumlar, önceki derslerde ele alınan proje önerisi bölümlerinin uygulamadaki karşılığını gösterir: sorun ve ihtiyacın günlük örneklerle ortaya konması, teknolojik yapılabilirlik, ölçüt × rakip tablosuyla rakip analizi, gereksinimlerin öncelik ve etkiyle tablolanması, ölçülebilir başarı kriterleri, iş paketleri ve süreler, gelir modeli ve bütçe. Notlardaki "Ders sonrası not" maddeleri, sayısal tahminlerin varsayımlarıyla birlikte ve tutarlı verilmesinin neden önemli olduğunu gösterir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
