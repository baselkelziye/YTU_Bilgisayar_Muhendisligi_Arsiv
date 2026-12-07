# Ders 10 Genişletilmiş Notu: Girişim Projesi Sunumları: Süreç Tasarımı, Kekemelik Terapisi, E-Eczane ve Sesli Alışveriş Asistanı

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Oturumun Yapısı
- 2. Sunum 1: Sonlu Durum Makinesi ile Süreç Tasarımı
- 3. Sunum 2: Kekeleyen Bireyler İçin Akıcı Konuşma Terapisi Uygulaması
- 4. Sunum 3: E-Eczane Yönetim Sistemi
- 5. Sunum 4: Görme Engelli Bireyler İçin Sesli Alışveriş Uygulaması
- 6. Hocanın Sunumlara Yönelttiği Eleştiriler
- 7. Örnek Sorular
- 8. Dersin Toparlaması

## 1. Oturumun Yapısı

Bu ders bir Zoom oturumudur ve konu anlatımı içermez. Önceki derslerde üzerinde çalışılan teknogirişim proje önerisi biçiminde hazırlanmış iş fikirleri, gruplar halinde ekran paylaşımıyla sunulur. Hoca grupları sırayla çağırır, paylaşım hakkını verir ve her sunumun sonunda soru olup olmadığını sorar. Bu derste dört grup sunum yapar.

Sunumların ortak iskeleti, önceki derslerde proje önerisi formu için konuşulan başlıklarla örtüşür: iş fikrinin çıkış noktası ve ihtiyaç, ürünün ya da sistemin işleyişi, kullanılacak yöntem ve teknolojiler, rakip analizi, hedef pazar, iş paketleri ve zaman planı, gelir modeli, finansman ve kâra geçiş noktası. Bu nedenle sunumlar, bir proje önerisinin bu başlıklarının uygulamada nasıl doldurulduğunu gösteren örnekler olarak okunabilir.

## 2. Sunum 1: Sonlu Durum Makinesi ile Süreç Tasarımı

### 2.1 Sonlu durum makinesi nedir?

Sunum, sonlu durum makinesinin (finite state machine) tanımıyla başlar: sınırlı sayıda durumdan, durumlar arasındaki geçişlerden ve eylemlerin birleşmesinden oluşan bir davranış modelidir. Modelin öğeleri şöyle tanımlanır:

- **Durum (state):** Yaşam döngüsündeki bir adımın durumu.
- **Olay (event):** İki durumu birbirine bağlayan, geçişi tetikleyen olay.
- **Eylem (action):** Bir duruma gelindiğinde o durum için yapılacak iş.
- **Koşul (condition):** Geçiş için gerekli şart.

Slaytta durum geçiş diyagramının gösterimi verilir (ekrandan, 00:05:00). "State 1" ile "State 2" arasındaki ok üzerinde `event (attrs) [cond] / action1` yazar: olay, varsa öznitelikleri, köşeli parantez içinde koşul ve eğik çizgiden sonra geçişte yapılacak eylem. Hedef durumun içinde ise şu satırlar bulunur:

```text
State 2
  entry/action     (duruma girerken yapılan eylem)
  do: activity     (durumdayken süren etkinlik)
  event/action3    (durumdan çıkmadan bir olaya verilen tepki)
  exit/action4     (durumdan çıkarken yapılan eylem)
```

> **Ek bilgi (derste anlatılmadı):** Bu gösterim UML durum makinesi diyagramlarındaki standart gösterimdir. Ok üzerindeki etiket genel olarak `tetikleyici [koruma koşulu] / eylem` biçimindedir; koruma koşulu sağlanmazsa olay gelse bile geçiş olmaz.

### 2.2 Neden böyle bir sisteme ihtiyaç var?

Grup ihtiyacı üç başlık altında toplar:

- **Karmaşık iş süreçlerinin tasarımı:** Karmaşık bir süreci anlatırken diyagram çizmek, süreçte eksik olup olmadığını ve ihtiyaç analizinin tam olup olmadığını çok daha verimli biçimde ortaya çıkarır.
- **Gerçek zamanlı çalışma:** Bir olay gerçekleştiğinde duruma geçiş anlık olmalıdır. Örnek: bir banka müşterisi kredi kartı başvurusu yaparken 18 yaş şartını sağlamıyorsa dönüş o anda verilmelidir; bazı yazılımlarda olduğu gibi bir gün bekletilmemelidir.
- **Yüksek bakım ve lisans maliyeti:** Sistem bir AR-GE projesi olarak yerli kaynaklarla geliştirilecek, kullanılan üçüncü taraf sistemler lisans gerektirmeyen açık kaynak yazılımlar olacaktır.

Bunların yanında yazılım geliştirme bağımlılığının azalması, esnek süreç tasarımı ve revizyonların kolay takibi de yarar olarak sayılır. Yazılım bağımlılığının azalması şu anlama gelir: iş ekipleri bir diyagram üzerinden sıfırdan tasarım yapabilir ve mevcut tasarımı düzenleyebilir. Bu düzenleme parametrik bir değerin değiştirilmesi kadar basit ya da sürece karmaşık yeni bir durum eklenmesi kadar kapsamlı olabilir; her iki durumda da geliştirme maliyeti olmadan, yalnız diyagram çizilerek ya da düzeltilerek yapılır.

### 2.3 Temel yapı taşları

- Dağıtık ve kolay ölçeklenebilir bir yazılım mimarisi.
- Bellek içi (in-memory) veri tabanıyla gerçek zamanlı olay işleme. Sunumdaki gerekçe: gerçek zamanlı çalışabilmek için her olayda veritabanına sorgu atıp beklemek kabul edilemez; işlem bellekte tutulan bilgiler üzerinden yapılmalıdır.
- Açık kaynak, lisanssız üçüncü taraf sistemler.
- Geliştirme dili olarak Java (insan kaynağının bulunabilirliği ve güncel teknolojiye uygunluğu nedeniyle).
- Olaylar ve işlenecek kayıtlar hem geleneksel SQL veritabanında hem de gecikme yaşanmaması için önbellekte tutulur; bunun için Redis ve Apache Ignite anılır.

### 2.4 Çalışma yapısı ve bonus örneği

Çalışma yapısı slaytında (ekrandan, 00:10:00) şu bileşenler ve numaralı akış görülür:

```text
Süreç tasarım kullanıcıları
  -> (1) Süreç Tasarım Kullanıcı Arayüzü -> State Machine Manager
Uç Birim Sistemleri <-(2)-> Entegrasyon Adaptörü
  -> (4) Apache Kafka -> (5) State Machine Manager
State Machine Manager
  - Start --event--> State Machine Manager --exit--> End
  - In-Memory katman (Apache Ignite)
  - PostgreSQL veritabanı
State Machine Manager -> (6) Uç Birim Sistemleri
```

Uç birim sistemler bankanın kendi sistemleridir. Entegrasyon adaptörü, bu sistemlerden servisle bilgi alınmasını ya da onların bilgi göndermesini sağlayan katmandır. Gelen olaylar Apache Kafka'da kuyruğa alınır ve kuyruktaki olaylar State Machine Manager'a iletilir.

Örnek senaryo şöyledir: banka, üç giyim alışverişi yapan müşteriye bonus vermeyi planlar ve bu süreç diyagram olarak State Machine Manager'a kaydedilir. Müşterinin birinci alışverişi geldiğinde durum bilgisi işlenir ve "birinci alışveriş" bilgisi kayıtlarda tutulur; birinci alışveriş için tanımlı bir koşul olmadığından eylem yapılmaz. İkinci alışverişte de aynı şey olur. Üçüncü alışveriş geldiğinde koşul sağlanır, eylem çalışır ve sonuç, tasarlanan şekilde uç birim sistemlere iletilir; yani bankaya müşteriye bonus verilmesi için bildirim gönderilir.

Bellek içi çalışmanın nedeni her zaman anlık dönüş alabilmektir; ama veri kaybını önlemek için veriler periyodik olarak PostgreSQL veritabanına yazılır.

### 2.5 Pazar, plan ve bütçe

- **Pazar:** Yerli üretim ve sıfır lisans maliyetiyle düşük maliyet hedeflenir. Gerçek zamanlı çalışma özelliğinin özellikle finansal kuruluşların ve telekomünikasyon şirketlerinin kampanya düzenleme ihtiyacını karşılayacağı söylenir; beş yılda pazarda hâkimiyet hedeflenir.
- **Zaman planı:** Yaklaşık 7 ay. Haziranda bir aylık işletme kuruluşu ve analiz, temmuzdan başlayarak dört aylık yazılım geliştirme, yazılım sürecinin sonuna doğru başlayan iki aylık test ve pazarlama-satış süreci; ürünün aralıkta pazara sunulması.
- **Yatırım modeli:** Geliştirici maliyeti 1. yıl 240 bin TL, 2. yıl 360 bin TL, 3. yıl 480 bin TL; donanım maliyeti ilk yıl dizüstü bilgisayar ve ekranlar için 60 bin TL, sonraki yıllarda öngörülemeyen eksikler için 40 bin TL.
- **Gelir modeli:** Ürün satış fiyatı ilk yıl 750 bin TL, ikinci yıl 1 milyon TL, üçüncü yıl 1,2 milyon TL, dördüncü yıl 1,5 milyon TL; dördüncü yılda 20 satış hedeflenir. <!-- BELİRSİZ: önceki yılların satış adedi altyazıda net değil -->

Bu sunumdan sonra soru gelmez.

## 3. Sunum 2: Kekeleyen Bireyler İçin Akıcı Konuşma Terapisi Uygulaması

### 3.1 Kurucular ve girişim başarısı

Grup, bir girişimin en önemli başarı ölçütlerinden birinin kurucuları olduğunu düşündüğü için sunuma kurucuları tanıtan bir slaytla başlar: kuruculardan birinin girişim ve iş fikri tecrübesi, diğerinin ise konuya dair uzmanlığı ve deneyimi, girişimin başarılı olabileceğine gerekçe olarak gösterilir.

### 3.2 Kekemelik nedir?

Slayttaki tanım (ekrandan, 00:20:00):

- Konuşmadaki akıcılık bozukluklarından biridir.
- Genellikle 2-5 yaş arasında başlar; kendiliğinden (spontane) iyileşme göstermeyen kekeleyen bireylerde yaşam boyu sürebilir.
- Nörofizyolojik, genetik ve psikososyal faktörlere dayanır.
- Terapisi dil ve konuşma terapistleri tarafından yapılır.
- Sebebi tam olarak bilinmez ve kesin bir terapisi ya da tedavisi yoktur. Kekemelik parmak izi gibidir: her bireyin kekemeliği farklıdır.

Slayttaki görsel üç kekemelik türünü "masa" kelimesi üzerinden gösterir:

- **Hece tekrarı:** "mamama...masa".
- **Ses uzatma:** "maaa...masa".
- **Blok:** ".......masa"; ses çıkmaz, kelime bir süre sonra doğrudan söylenir.

Bloklara halk arasında "tik" diye bilinen ikincil davranışlar eşlik edebilir: göz kapama, bakışı yana kaçırma, başı yana atma gibi.

### 3.3 Terapi yaklaşımları

Modern kekemelik terapisi duygusal, gelişimsel, bilişsel, sosyal, motor ve dilsel faktörleri birlikte kapsar. Sunumda terapinin beş evresi şöyle anlatılır:

- **Kabul:** Kişinin kekelediğini kabul etmesi.
- **Duyarsızlaştırma:** Kişinin kekelerken yaşadığı heyecanın azaltılması. Kişi heyecanlandığı ortamlara gider, bilerek kekeler ve heyecanı düşene kadar bunu sürdürür. Terapinin başında bu ortamlar danışanla birlikte belirlenir ve çalışma heyecanın düşük olduğu ortamdan yüksek olduğu ortama doğru ilerler.
- **Modifikasyon:** Kekemeliği azaltan konuşma yöntemlerinin öğretilmesi.
- **Stabilizasyon:** Öğrenilen yöntemlerin kalıcı ve kararlı hale getirilmesi.
- **Koruma:** Terapi bittikten sonra danışanın kendi kendine yaptığı çalışmalar. Kekemelik terapisi bir anlamda ömür boyu sürer; örneğin duyarsızlaştırma ve modifikasyon çalışmaları hayat boyu yapılmalıdır.

Bir başka yaklaşım, kişinin kekelemeyeceği bir konuşma tarzı geliştirmesine dayanır: yavaş ve ritimli konuşma ya da ilk heceyi uzatarak konuşma gibi. Bu yaklaşımda kekemelikten kaçma vardır, kabul ve duyarsızlaştırma yoktur; sunumda bu yöntemlerin başarısı düşük olduğu için pek popüler olmadığı söylenir.

### 3.4 Terapi başarısının ölçülmesi

Slayta göre (ekrandan, 00:25:00) terapinin başarısı, kekemeliğin kişinin hayatına olan olumsuz etkilerini ne kadar azalttığıyla ölçülür. Terapi başında çıkarılan planda bireyin beklentileri belirlenir ve terapi sonunda bu beklentilere ne kadar yaklaşıldığına bakılır. Bugün bu ölçüm, bireye doldurtulan ölçekler ve hem kendisinden hem çevresinden alınan bilgilerle yapılır.

Slayttaki tabloda bir çalışmada ölçeklerin terapi başında, 6. ayda ve 12. ayda doldurtulduğu görülür. Değerler ortalama (standart sapma) biçimindedir:

| Ölçek | Terapi öncesi | 6. ay | p (öncesi-6) | 12. ay | p (öncesi-12) |
|---|---|---|---|---|---|
| WASSP toplam | 99,1 (23,2) | 77,3 (27,3) | < .001 | 79,5 (27,4) | < .001 |
| WASSP kekeleme davranışları | 34,4 (7,4) | 28,5 (9,7) | < .001 | 29,6 (9,2) | < .001 |
| WASSP kekemeliğe dair düşünceler | 11,86 (4,2) | 9,44 (4,0) | .004 | 10,17 (4,5) | .044 |
| WASSP kekemeliğe dair duygular | 22,7 (8,1) | 16,3 (7,1) | < .001 | 16,2 (7,5) | .001 |
| WASSP kekemelik nedeniyle kaçınma | 13,4 (5,0) | 10,2 (5,0) | .002 | 9,6 (4,5) | .002 |
| WASSP kekemeliğin dezavantajları | 17,3 (6,2) | 12,6 (5,4) | < .001 | 13,7 (6,4) | < .001 |
| OASES-A toplam | 2,8 (0,6) | 2,4 (0,6) | < .001 | 2,5 (0,7) | < .001 |
| OASES-A genel bilgi | 3,1 (0,5) | 2,5 (0,4) | .003 | 2,6 (0,5) | .001 |
| OASES-A kekemeliğe tepkiler | 3,0 (0,7) | 2,5 (0,7) | < .001 | 2,6 (0,7) | .001 |
| OASES-A günlük iletişim | 2,8 (0,8) | 2,5 (0,8) | .013 | 2,5 (0,8) | .007 |
| OASES-A yaşam kalitesi | 2,6 (0,8) | 2,1 (0,7) | < .001 | 2,2 (0,8) | < .001 |
| HADS-A (kaygı) | 7,2 (3,9) | 5,8 (4,3) | .011 | 5,9 (3,7) | .026 |

Sunumda iki ölçekten söz edilir: bir kekemelik öz değerlendirme ölçeği ve bir yaşam doyumu ölçeği. Puanlardaki değişime bakılarak ne kadar gelişme kaydedildiği değerlendirilir. Ancak burada bir sorun vardır: danışan yanlış bilgi verebilir. Terapiden sıkılmış olabilir ya da duyarsızlaştırma yapmak istemediği ortamlar olabilir; bu yüzden terapiyi erken bitirmek isteyip ölçeği yanlış doldurabilir ve terapisti yanlış yönlendirebilir. Sunuma göre bu yaygın bir sorundur.

> **Ek bilgi (derste anlatılmadı):** Tablodaki p değerleri, büyük olasılıkla aynı kişilerin terapi öncesi ve sonrası puanlarını karşılaştıran eşleştirilmiş testlerden gelir. Puanların 6. aydan 12. aya hafifçe yükselmesi, terapi sonrası koruma evresinin neden önemli olduğunu gösteren bir eğilim olarak okunabilir.

### 3.5 Önerilen çözüm

Grup, kekeleyen bireylerin bugün yalnızca terapistlerden destek aldığını; bir uygulamayla kişilerin kendi başlarına ya da birbirleriyle etkileşerek bu sorunun üzerine gidebileceğini düşündüğünü anlatır. Önerilen mobil uygulamanın bileşenleri:

- Akıcı konuşma tekniklerinin (örneğin ilk heceyi uzatma) uygulama üzerinden öğretilmesi.
- Tekniğin doğru uygulanıp uygulanmadığının doğal dil işleme ve sayısal görüntü işleme yöntemleriyle denetlenmesi.
- Kekeleyen bireylerin kendi aralarında kuracağı sohbet ve kitap okuma gruplarıyla, duyarsızlaştırma çalışmalarının sosyal terapi grupları içinde yapılması.
- Terapistler için bir portal: online terapi sürecini kolaylaştırma, tedavi ve gelişimi takip etme, görüşme sırasında danışana test gönderme. Sunum, hiçbir uygulamanın bir terapistin yerini tutamayacağını özellikle belirtir.

Yenilikçi yön olarak şunlar sayılır: Türkiye'de kekeleyen bireylere özel, Türkçe destekli akıcı konuşma pratiği öğreten bir uygulama yoktur; yurt dışındaki uygulamalarda da kekemeliğe eşlik eden davranışları görüntüden tespit eden bir sistem yoktur. Ayrıca Türkçe kekemelik ses ve görüntü veri tabanı çok zayıftır; grup, uygulamayla birlikte sonraki çalışmalara temel olacak bir veri tabanı oluşturmayı hedefler.

### 3.6 Hedef pazar ve rakip analizi

Hedef kitle, makalelerde nüfusun yaklaşık yüzde birinin kekeleyen bireylerden oluştuğu bilgisine dayanarak yaklaşık 313 bin kişi olarak verilir. <!-- BELİRSİZ: altyazıda "313.330 kişilik" ve ardından "130 kişilik" geçiyor; hangi alt kitlenin hesaplandığı net değil --> Grup, bu büyük kitlenin küçük bir kısmına ulaşmanın bile ticari başarı için yeterli olacağını savunur.

Rakip analizi tablosu (ekrandan, 00:30:00):

| Ölçüt | Dil ve konuşma terapistleri (yerli) | Diksiyon uygulaması (yerli) | Yabancı uygulama D | Yabancı uygulama E | Proje çıktısı |
|---|---|---|---|---|---|
| Kekeleyenlere özel pratikler | Var 10/10 | Yok | Var 8/10 | Var 8/10 | Var 8/10 |
| Konuşmanın doğrulanması | Var 10/10 | Var 7/10 | Yok | Var 10/10 | Var 9/10 |
| Ücret | 300 TL/saat | Ücretsiz | 1020 TL/yıl | 105 TL/ay | 200 TL/ay, 1200 TL/yıl |
| Ulaşılabilirlik | Randevulu | Her zaman | Her zaman + randevulu | Her zaman + randevulu | Her zaman + randevulu |
| Eşlik eden davranış ve kaygı tespiti | Var 8/10 | Yok | Yok | Yok | Var 10/10 |
| Kekemelik şiddetinin ölçülmesi | Var 10/10 | Yok | Yok | Var 7/10 | Var 8/10 |
| Türkçe dil desteği | Var | Var | Yok | Yok | Var |
| Raporlama | Var 7/10 | Var 5/10 | Var 6/10 | Var 7/10 | Var 10/10 |

Sunumdaki açıklamalara göre terapistler kekeleyenlere özel teknikleri uygular ama her zaman ulaşılabilir değildir (haftada bir, randevuyla) ve raporlama terapiste kalır; danışan başka bir terapiste geçtiğinde geçmiş gelişimini gösteren bir belge taşıyamaz. Yerli diksiyon uygulaması kekeleyenlere özel değildir. Yabancı uygulamalardan biri yalnız teknikleri öğretir, ses ya da görüntü analiziyle doğrulama yapmaz; diğeri yatırım almış, konuşma doğrulaması olan en ciddi rakip olarak görülür ama Türkçe desteği yoktur ve raporlaması kısıtlıdır. Projenin farkı, görüntü işleme ve mümkünse akıllı saatten alınan nabız ve vücut sıcaklığı verisiyle kaygı düzeyinin ölçülmesidir; kaygı düzeyi kekemeliğin gelişiminde önemli bir etkendir.

### 3.7 Danışmanlık, pazarlama ve üretim planı

Grup, terapi, video işleme ve doğal dil işleme alanlarında uzman akademisyenlerden danışmanlık almayı; toplanacak veriler kişisel veri niteliği taşıdığı için kişisel verilerin korunması konusunda bir danışmanlık şirketiyle çalışmayı planlar. Bir kıdemli yazılım geliştirici ve bir yazılım geliştirici istihdam edilecektir.

Pazarlama planı: kekeleyen bireyleri ve terapistleri hedefleyen sosyal medya reklamları, arama motoru optimizasyonu, terapist ve dernek ziyaretleri.

Üretim planı (ekrandan, 00:35:00):

- Kekemelik şiddetinin ölçülmesi modelinin oluşturulması.
- Kekemelik terapisi pratiklerinin uygulama içi tasarımı.
- Yazılım tasarımı.
- Yazılım geliştirme, test ve yayın.
- Yazılım bakım ve güncelleme çalışmaları.
- Reklam, pazarlama ve satış.

İlk satışın 8 ay sonra yapılması planlanır.

### 3.8 Finansman ve gelir

Başlangıç yatırımı ve işletme sermayesiyle toplam ihtiyaç yaklaşık 1.733.000 TL olarak tahmin edilir. Finansman kaynakları:

- Öz kaynak: 1.200.000 TL. <!-- BELİRSİZ: altyazıda "1.200.000 TL, 1.500.000 TL" diye iki tutar geçiyor; toplamla tutarlı olan 1.200.000 TL alındı -->
- Hibe desteği: 360.000 TL.
- KOSGEB girişimcilik destek programı: 330.000 TL.
- Toplam: $1.200.000 + 360.000 + 330.000 = 1.890.000$ TL (ara adım eklendi).

Gelir tarafında, ağustostan itibaren satışa başlanacağı için ilk yıl danışan üyeliklerinden 450 bin TL; ikinci yıl 5,4 milyon TL, üçüncü yıl 10,8 milyon TL danışan üyeliği geliri öngörülür. Bu rakamlar ilk yıl 1.000, ikinci yıl 3.000, üçüncü yıl 6.000 kullanıcıya ulaşılmasına dayanır. Terapist üyeliğinden ilk yıl ücret alınmayacak; ikinci yıl 50, üçüncü yıl 100 terapist hedeflenir. İlk yıl başlangıç yatırımı nedeniyle yaklaşık 933 bin TL gelir-gider açığı vardır; başa baş noktasının ikinci yılın ortasında yakalanması beklenir. Şirketin teknoparkta kurulması, kurumlar vergisi istisnası nedeniyle vergi öncesi kâra olumlu etki eder.

Sunumun ardından hocanın finansman kaynaklarına dair yorumu Bölüm 6'dadır.

## 4. Sunum 3: E-Eczane Yönetim Sistemi

### 4.1 Fikir

İş fikrinin çıkış noktası, pandemi döneminde gıda, giyim ve elektronik gibi alanlarda hızla büyüyen çevrimiçi alışverişe karşın sağlık alanında benzer bir gelişme olmamasıdır. Hastalık ya da sokağa çıkma kısıtlaması gibi durumlarda ilacın kapıya getirilmesi fikri belirleyici olmuştur. Uygulama, hızlı teslimat yapan market uygulamalarının mantığıyla çalışacak ve kullanıcıların eczaneye gitmeden ilaç temin etmesini sağlayacaktır.

### 4.2 Özellikler ve işleyiş

Slayttaki özellikler (ekrandan, 00:45:00):

- **Konum tabanlı arama:** Kullanıcı yakınındaki eczaneleri ve nöbetçi eczaneleri bulur.
- **Reçete yönetimi:** Kullanıcı reçetelerini uygulama üzerinden gönderir, reçeteli ilaçlarını yönetir ve yeniler.
- **Reçete doğrulama:** Eczacı reçeteyi doğrular; böylece ilacın doğru verildiğinden ve güvenli kullanıldığından emin olunur. Hastaneden verilen reçete koduyla ilaç alınabildiği gibi reçetesiz ürünler de bulunur.

İşleyiş şöyle anlatılır: kullanıcı kimlik numarası ve şifresiyle giriş yapar. Reçeteli ilaç için doktorun verdiği reçete koduyla ilaçlar listelenir. Her ilaç yakındaki eczanede bulunmayabileceğinden ilacın en yakın hangi eczanede olduğu gösterilir; stokta yoksa istenen eczaneden talep edilip takip edilebilir. Kullanıcı adres seçer, sepeti onaylayıp öder, teslimat zamanını belirler ve teslimatı ve kuryeyi uygulamadan izler. Ayrıca ilaç içerikleri ve kullanım talimatları görülebilir; "Eczacıya Sor" bölümünden ayrıntılı bilgi alınabilir; medikal ürünler ve takviye gıdalar da satılır. Eczaneler için stok takibi ve ürün bilgilerini düzenleme arayüzü geliştirilecektir.

### 4.3 Yöntemler

- **Mobil uygulama geliştirme:** Telefondan kolay erişim.
- **Veritabanı yönetimi:** Kullanıcı ve ürün verilerinin verimli saklanması.
- **E-ticaret altyapısı:** Çevrimiçi ödeme ve sipariş yönetimi.
- **GPS teknolojisi:** Kuryelerin konum takibi, müşteriye en yakın kuryenin yönlendirilmesi, teslimat süresinin kısaltılması.
- **Otomatik bildirim sistemleri:** Sipariş durumu ve teslimat zamanı bildirimleri.
- **Yapay zekâ ve makine öğrenmesi:** Müşteri tercihleri ve geçmiş siparişlerden öneri ve destek.
- **Sosyal medya pazarlaması:** Daha fazla kullanıcıya ulaşmak için reklam.

### 4.4 İş-zaman çubuğu

Slayttaki iş-zaman çubuğu (ekrandan, 00:50:00) 2023 Mayıs - 2024 Nisan arasını kapsar:

| İş paketi | Faaliyetler | Dönem |
|---|---|---|
| 1. İşletme kuruluşu | Marka ismi bulunması, işletme yeri bulunması, işletme kuruluşu, personel planlama, malzeme-donanım tedariki | Mayıs |
| 2. Gereksinim analizi | Personel görev dağılımının yapılması (Haziran), bütçenin belirlenmesi (Haziran-Temmuz) | Haziran-Temmuz |
| 3. Yazılım ve donanım | Yazılım gereksinimlerinin, standartlarının ve tasarımlarının belirlenmesi, kodlama süreci (Temmuz); entegrasyon analizi (Ağustos-Ekim); test analizi (Ağustos-Kasım) | Temmuz-Kasım |
| 4. Pazarlama | Pazar araştırması (Kasım), satış stratejisi (Kasım-Ocak), satış stratejisi uygulaması (Ocak-Nisan) | Kasım-Nisan |

Her iş paketi için izlenecek parametreler de sayılır. Marka adı için benzersizlik, akılda kalıcılık, telaffuz kolaylığı ve alan adı uygunluğu; işletme yeri için güvenilirlik, müşteri potansiyeli ve kira-satın alma maliyeti; personel planlama için iş tanımları, nitelikler, maaşlar, sigorta ve sosyal haklar; malzeme tedariki için ekipman özellikleri, marka, fiyat ve tedarikçi seçimi. Yazılım tarafında gereksinimlerin doğruluğu ve analizlerin eksiksizliği, standartlara uygunluk, kodlama ve testin etkinliği, bütçe ve zamanlama performansı, müşteri memnuniyeti; pazarlamada müşteri talepleri, pazar büyüklüğü, hedef segmentler, fiyatlandırma ve satış performansı izlenir.

### 4.5 Rakip analizi ve pazarlama

Grup, benzer işi yapan şirketlerin bir-iki günlük kargo süresiyle çalıştığını, hızlı kurye teslimatı mantığında rakip bulunmadığını söyler. Yaklaşık 160 eczanenin bulunduğu bir ilçe pilot bölge olarak seçilmiş ve maliyetler buna göre düzenlenmiştir; şirket büyüdükçe hizmetin önce şehrin bir yakasına, sonra bütün şehre yayılması hedeflenir. Pazarlama stratejisi sosyal medya, e-posta ve iş birlikleridir.

Sunumun ardından sohbetten gelen bir soru, reçeteli ilacın çevrimiçi satışının yasal durumunu sorar (Bölüm 7).

## 5. Sunum 4: Görme Engelli Bireyler İçin Sesli Alışveriş Uygulaması

### 5.1 Fikir

Grup, hazır giyim (perakende) sektöründe görme engelli bireylerin alışveriş deneyiminde bir eksiklik fark ettiğini ve bu bireylerin alışveriş anını kolaylaştıracak sesli bir mobil uygulama tasarladığını anlatır. Senaryo şöyledir: görme engelli birey mağazada bir tişörtü uygulamanın kamera açısına aldığında, etiketin üzerindeki yazılar (beden, kumaş içeriği, fiyat) sesli olarak okunur. İkinci aşamada uygulama ürünün kendisini tanıyıp yarım kollu olup olmadığını, desenini ve rengini de anlatacaktır.

Proje iki aşamada düşünülür: önce daha kolay olduğu düşünülen etiket okutma, sonra ürünün kendisinin tanınması. İç etiketlerde ve fiyat etiketlerinde hazır kalıp cümleler bulunduğu, etiketlerin hep aynı kelimelerle ve aynı sırayla yazıldığı belirtilir; bu, etiket okuma işini kolaylaştıran bir özelliktir.

### 5.2 Yöntem

- Etiketteki metni sese dönüştüren bir uygulama (metinden sese).
- Ürün görüntüsünü tanıyıp kullanıcıya aktaracak bir yapay zekâ ya da öğrenme modeli; bu konuda dışarıdan destek alınacaktır.
- Makine öğrenmesi modeli için perakende sektöründe etiketlerde en sık kullanılan kelimelerin belirlenmesi, bu kelimelerin modele tanıtılması ve seslendirmelerin test edilmesi.
- İleride ürün çeşitliliğinin artırılması ve üç boyutlu ürün tanıma.

### 5.3 İş-zaman grafiği

Slayttaki grafik (ekrandan, 01:00:00):

| Proje adımı | Faaliyet | Başlama | Bitiş |
|---|---|---|---|
| 1. Proje analiz/kurulum işlemleri | Malzeme/donanım alınması | 01.06.2023 | 30.06.2023 |
| | Yazılım ve modelleme için personel alınması | 01.06.2023 | 15.07.2023 |
| 2. Makine öğrenmesi modelinin kurulması | Perakende sektöründe en çok kullanılan kelimelerin belirlenmesi | 16.07.2023 | 15.08.2023 |
| | Belirlenen kelimelerin modele tanıtılması ve testlerin yapılması | 16.08.2023 | 30.11.2023 |
| | Seslendirmelerin yapılması ve test edilmesi | 01.12.2023 | 1.3.2024 |
| 3. Uygulama yazılımı | Gereksinim ve özellik analizi | 01.02.2024 | 1.4.2024 |
| | Arayüzlerin hazırlanması ve optimize edilmesi | 1.4.2024 | 01.08.2024 |
| | Uygulamanın test edilmesi | 01.08.2024 | 01.09.2024 |
| Canlıya alma ve yaygınlaştırma | Mobil mağazalara uygulamanın yüklenmesi | 01.09.2024 | 15.09.2024 |
| | Reklam ve tanıtım faaliyetleri | 15.09.2024 | 30.11.2024 |

Grup, en zorlayıcı aşama olduğu için model kurma aşamasını; görme engelli bireylerin kullanabileceği arayüzün tasarımı gerektiği için de gereksinim analizini uzun tuttuğunu açıklar.

### 5.4 Şirket yapısı, pazar ve rekabet

Proje yazılım sektöründedir. Görme engelli bireyler uygulamanın kullanıcısıdır; perakende sektörü ise hem tedarikçi hem müşteri olabilir, çünkü perakendecinin temel hedefi müşteri memnuniyetini ve alışveriş deneyimini en üst seviyeye çıkarmaktır. Grup, herkese eşit alışveriş deneyimi sunmayı hedefler ve ileride perakende firmalarıyla ortak çalışmayı ya da onlara satış yapmayı öngörür.

Rekabet tarafında, bir hazır giyim markasının bir sosyal girişimle birlikte, fiyat etiketini okutarak ürün bilgisini sesli veren benzer bir uygulama denediği, ama bunun yaygınlaşmadığı anlatılır. <!-- BELİRSİZ: marka ve uygulama adları altyazıda bozuk --> Grup bunu, o dönemde yazılım ve mobil erişimin bugünkü kadar gelişmemiş olmasına bağlar.

İşin niteliği slaytına göre (ekrandan, 01:05:00): uygulamanın hayata geçirilmesi için bir danışman yazılım firmasıyla çalışılacak; ürünün amacı, hedef kitlesi ve kullanım amacı firmaya ayrıntılı aktarılacak. Yazılım kaynaklı hatalar, beklemeler ve problemler sözleşme içinde değerlendirilecek, firmayla düzenli toplantılarla proje takip edilecek, sözleşmede ödeme planı yer alacaktır. Kurulacak şirket iki ortaklı, %50-%50 paylı bir anonim şirkettir; anonim şirketin seçilme nedeni ileride hissedar sayısını artırma isteği ve anonim şirketlerde hissedar sayısına üst sınır olmamasıdır.

Ciro tahmininde ülkede bir milyondan fazla görme engelli birey bulunduğu bilgisi kullanılır; bu sayı, uygulamayı kullanabilecek yaş aralıklarına göre süzülerek dört yıla dağıtılmış bir müşteri tahminine çevrilir. Gelir; indirme, uygulama içi reklamlar ve ortalama ürün fiyatı üzerinden hesaplanır. Başlangıç için 200 bin TL TÜBİTAK hibesi ve 100 bin TL kredi öngörülür; şirket ev ofis olarak düşünüldüğünden işletme giderleri düşüktür.

### 5.5 Kâra geçiş noktası tablosu

Finansal plan slaytındaki tablo (ekrandan, 01:10:00), yıllara göre:

| Kalem | 1. yıl | 2. yıl | 3. yıl |
|---|---|---|---|
| Satış gelirleri | 240.000,00 | 450.000,00 | 765.000,00 |
| İşletme giderleri | 392.260,00 | 310.420,00 | 326.436,00 |
| Amortismanlar | 2.770,00 | 2.770,00 | 2.770,00 |
| Vergi öncesi kâr | -155.030,00 | 136.810,00 | 435.794,00 |
| Vergiler (%20) | 0,00 | 27.362,00 | 87.158,80 |
| Vergi sonrası kâr | -155.030,00 | 109.448,00 | 348.635,20 |
| Amortisman (geri eklenir) | 2.770,00 | 2.770,00 | 2.770,00 |
| Net nakit akışı 1 | -152.260,00 | 112.218,00 | 351.405,20 |
| İşletme sermayesi | 32.688,33 | 25.868,33 | 27.203,00 |
| Sabit yatırım | 48.255,00 | 0,00 | 0,00 |
| Kâra geçiş için net nakit akışı 2 | -233.203,33 | 86.349,67 | 324.202,20 |
| Toplam net nakit akımları | -233.203,33 | -146.853,67 | 177.348,53 |

Tablonun hesap adımları (2. yıl üzerinden):

- Vergi öncesi kâr = satış gelirleri - işletme giderleri - amortisman: $450.000 - 310.420 - 2.770 = 136.810$ TL.
- Vergi: $136.810 \times 0{,}20 = 27.362$ TL; vergi sonrası kâr $= 109.448$ TL. Zarar yılında (1. yıl) vergi doğmaz.
- Amortisman nakit çıkışı gerektirmeyen bir gider olduğu için geri eklenir: $109.448 + 2.770 = 112.218$ TL.
- İşletme sermayesi ve sabit yatırım düşülür: $112.218 - 25.868{,}33 = 86.349{,}67$ TL.
- Toplam net nakit akımı birikimli toplamdır: $-233.203{,}33 + 86.349{,}67 = -146.853{,}66$ TL; tablo yuvarlamayla -146.853,67 TL verir. Üçüncü yılda $-146.853{,}67 + 324.202{,}20 = 177.348{,}53$ TL ile pozitife geçilir (ara adımlar eklendi; python ile doğrulandı).

Sunumda yıllık kâra ikinci yılda geçildiği söylenir; birikimli nakit akımı ise üçüncü yılda pozitif olur. Grup, başlangıç yatırımını düşük tuttuğunu, yatırım artırılırsa kâra geçme süresinin kısalacağını belirtir.

Sunumun ardından iki soru gelir (Bölüm 7).

## 6. Hocanın Sunumlara Yönelttiği Eleştiriler

Hoca bu derste konu anlatmaz, ama birkaç kısa yorumla ve soruyla (bir soru da dinleyen bir öğrenciden gelir) proje önerisinin hangi yerlerinin zayıf kaldığına dikkat çeker:

- **Soru sorma ve tartışma:** Sunumlardan sonraki uzun sessizliklerin kimseye bir şey kazandırmadığını, soru sorulmadığında hem sunanların hem dinleyenlerin bu tartışmadan yararlanamadığını söyler.
- **Finansman kaynaklarının gerçekçiliği:** Kekemelik projesinde öz kaynakların çok yüksek gösterilmesini ironik bir dille karşılar: öz kaynaklara "bayıldığını", "para problem değil" denmiş olduğunu söyler. Grup, girişim kuracaksa bir şeyleri riske atmak gerektiğini savunur. Buradan çıkan ders, finansman tablosunun yalnız aritmetik olarak değil, gerçekçilik açısından da değerlendirileceğidir.
- **Yasal ve etik uygunluk:** E-eczane sunumunda reçeteli ilacın çevrimiçi satışının yasak olduğu, grubun "izinleri bakanlıktan almış gibi varsaydık" diye cevap vermesiyle ortaya çıkar. Hoca bu cevaba kısaca "Bilimsel Etik dersi" diye karşılık verir; yani yasal bir engeli varsayımla geçiştirmek, bu dersin konusu olan etik ve dürüstlük ilkeleriyle bağdaşmaz.

> **Hocanın vurgusu:** Bir proje önerisinde yasal izin gerektiren bir adım "alınmış varsayılarak" geçilemez; yasal ve etik uygunluk projenin bir parçasıdır.

- **Gider kalemlerinin tutarlılığı:** Görme engelliler projesinde bir öğrenci, yıllık işletme giderinin bu ölçekte bir uygulama için çok düşük göründüğünü ve istihdam mı yapılacağının yoksa hizmet mi alınacağının net olmadığını sorar (Bölüm 7, Soru 2).
- **Başarısızlık riski:** Benzer girişimlerin duyulmadan kaybolduğunu söyleyen gruba, bu projeyi neyin farklı kılacağını sorar.

## 7. Örnek Sorular

**Soru 1** (derste sözlü, sohbetten okunan soru, 00:53:51): E-eczane uygulamasında reçeteli ilaçlar çevrimiçi satılabilir mi?

> **Cevap (derste verilen):** Grup, yasal olarak reçeteli ilaçların çevrimiçi platformlarda satışının yasak olduğunu, reçeteyle doktordan yazılan hiçbir ilacın internetten satılmadığını kabul eder; projeyi gerekli izinler bakanlıktan alınmış varsayımıyla kurduğunu söyler. Hoca bu varsayımı "Bilimsel Etik dersi" diyerek eleştirir (bkz. Bölüm 6).

**Soru 2** (derste sözlü, bir öğrenci soruyor, 01:07:48): Yıllık işletme gideri yaklaşık 310 bin TL görünüyor. Bu uygulamayı geliştirirken istihdam mı sağlayacaksınız, yoksa bir yazılım şirketinden hizmet mi alacaksınız?

> **Cevap (derste verilen):** Grup bir danışman yazılım firmasıyla çalışacağını; maliyeti bir-iki kişilik adam-gün üzerinden, proje bazlı sözleşme olarak hesapladığını söyler. Şirket ev ofis olarak çalışacağı ve kurucular ilk yıl kendilerine düşük pay ayırdığı için giderler düşük görünür; işletme giderinin büyük kısmı danışman firmaya ödenecek tutardır. Soruyu soran, bu bütçeyle böyle bir uygulamanın kaç kişiyle ve hangi firmadan alınabileceğinden emin olmadığını belirtir.

**Soru 3** (derste sözlü, hoca soruyor, 01:09:54): Daha önceki benzer projelerin duyulmadığını ve başarısız olduğunu söylediniz. Sizin bilinmenizi ve başarısız olmamanızı ne sağlayacak?

> **Cevap (derste verilen):** Grup üç şeye dayanır: bugün sosyal medya ve etkileyici kişiler sayesinde insanlara ulaşmanın çok kolay olması (eski girişimler bu araçları yeterince kullanmamıştı); görme engelli bireylerin içinde yer aldığı sivil toplum kuruluşlarıyla iletişim; perakende firmalarının kendi reklam kanallarının kullanılması. Ayrıca önceki denemenin pandemi döneminde alışverişin çevrimiçine kaymasından olumsuz etkilenmiş olabileceğini ekler.

## Dersin Toparlaması

Bu derste dört grup, proje önerisi formatında hazırladıkları girişim fikirlerini sundu: bankacılık ve telekomünikasyon gibi alanlarda gerçek zamanlı kampanya süreçlerini sonlu durum makinesiyle tasarlamayı sağlayan bir platform, kekeleyen bireyler için ölçüm ve takip odaklı bir terapi uygulaması, hızlı teslimatlı bir e-eczane sistemi ve görme engelli bireyler için etiket okuyan sesli bir alışveriş asistanı. Sunumlar; ihtiyaç tanımı, sistem mimarisi, rakip analizi tablosu, iş-zaman çizelgesi ve kâra geçiş tablosu gibi bileşenlerin bir öneride nasıl somutlaştırılabileceğini gösterdi.

Hocanın kısa yorumları ise önerinin teknik kısmı kadar ekonomik ve etik kısmının da sorgulanacağını hatırlattı: finansman kaynakları gerçekçi olmalı, gider kalemleri yapılacak işle tutarlı olmalı, yasal bir engel varsayımla geçiştirilmemeli ve önceki başarısız denemeler varsa projeyi neyin farklı kılacağı açıkça gösterilmelidir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
