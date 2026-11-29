# Ders 9 Genişletilmiş Notu: Seminer Sunumları: Mobil Robotlarda Yol Bulma, URL Tabanlı Oltalama Tespiti ve NLP için Graf Oluşturma

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

Bu derste üç öğrenci seminer sunumu yaptı. Birinci sunum mobil robotlar, yol bulma ve engelden sakınma algoritmaları üzerine bir literatür taramasıydı. İkinci sunum sahte URL'lerle yapılan oltalama (phishing) saldırılarının makine öğrenmesiyle tespitini anlattı. Üçüncü sunum doğal dil işlemede (NLP) graf oluşturma yöntemlerini karşılaştıran bir derleme çalışmasıydı. Hoca her sunumdan sonra sorular sordu. Aşağıda sunumların teknik içeriği ve hocanın akademik geri bildirimleri dersteki sırayla verilmiştir.

## İçindekiler

- 1. Mobil robotlara giriş
- 2. Mobil robot türleri
- 3. Yol bulma ve lokalizasyon
- 4. Yol bulma algoritmaları
- 5. Engelden sakınma algoritmaları
- 6. Birinci sunum üzerine soru
- 7. Sahte URL'ler ve oltalama senaryosu
- 8. Oltalamaya karşı savunma yöntemleri
- 9. Makine öğrenmesi tabanlı URL tespiti
- 10. İkinci sunum üzerine soru-cevap
- 11. NLP'de graf kullanımı
- 12. Graf oluşturmanın zorlukları
- 13. Statik, dinamik ve hibrit graf oluşturma
- 14. Üçüncü sunum üzerine soru-cevap
- Örnek Sorular

## 1. Mobil robotlara giriş

Birinci sunum üç bölümden oluştu: mobil robot türleri, yol bulma algoritmaları ve engelden sakınma algoritmaları.

Robot kelimesi ilk kez 1921'de Çek oyun yazarı Karel Čapek'in "Rossum's Universal Robots" (R.U.R.) adlı oyununda kullanıldı. Günümüzdeki tanımlar için iki sözlük verildi. Webster sözlüğüne göre robot, bilgisayar yardımıyla kontrol edilebilen ya da otomatik çalışan ve insanların yaptığı işleri yerine getiren araçtır. Oxford sözlüğüne göre karmaşık bir dizi işlevi otomatik olarak icra edebilen makinedir.

Kendi kendine çalışabilen makine kavramı 13. yüzyılda El Cezeri'nin mekanik cihazların bilgisine dair kitabında tarif edilmiştir; El Cezeri sibernetiğin öncüsü olarak da anılır. Robotların insanlara iş yükünde yardımcı olduğu ilk uygulamalar 18. yüzyıl dokuma tezgâhlarında görülür. İlk programlanabilir makine patenti 1954'te George Devol tarafından alınmıştır.

> **Ders sonrası not:** Altyazıda adlar "Karel Katekin", "Rosum Universal Robots" ve "George Deo" diye geçiyor; doğru yazımları Karel Čapek, Rossum's Universal Robots ve George Devol'dur.

Mobil robotlar hareket kabiliyetleri sayesinde endüstri, savunma, afet, tarım ve uzay gibi insanların ulaşamadığı ya da güvenlik riski taşıyan alanlarda kullanılır. Kontrol biçimine göre üçe ayrılır: bir insan tarafından uzaktan kullanılan, yarı otonom ve tamamen otonom hareket eden robotlar.

<!-- BELİRSİZ: Altyazıda üç kontrol biçimi "haptik, otonom, yarı otonom" diye geçiyor; ilkinin uzaktan (insan tarafından) kontrol anlamında kullanıldığı bağlamdan anlaşılıyor. -->

## 2. Mobil robot türleri

Sunumda mobil robotlar beş gruba ayrıldı: insansız kara araçları, insansız hava araçları, insansız deniz araçları, bina içi otonom taşıma araçları ve otonom sürü mobil robot sistemleri.

### 2.1 İnsansız kara araçları

Slayttaki tanım (ekrandan, 00:05:00): İnsansız kara araçları, zemin ile temas halinde olan ve üzerinde insan bulundurmadan uzaktan veya otonom olarak yönetilen araçlardır. İlk çalışmalar askeri alanda, tehlikeli bölgelerde insan kaybını azaltmak amacıyla keşif, mühimmat taşıma ve karşı saldırılarda bulunma görevlerinde kullanılmıştır.

Bugün bu araçlar insansı, köpek benzeri ya da tekerlekli biçimlerde olabilir. Tarihsel gelişim şöyle aktarıldı:

- 1915: Fransızların geliştirdiği uzaktan kumandalı "Torpille Terrestre", bu alanda bilinen ilk örnek.
- 1920'ler: radyo frekansıyla kontrol edilen ilk araçlar.
- 1930'lar: Sovyetlerin başka bir tanktan uzaktan kontrol edilen Teletank'ı.
- İkinci Dünya Savaşı: İngilizlerin Matilda'sı ve Almanların küçük tank biçimindeki Goliath'ı.
- Yapay zekâ ile kontrol edilen ilk insansız kara araçlarından Shakey.

<!-- BELİRSİZ: 1920'lerdeki radyo kontrollü aracın adı altyazıda "Chandler" diye geçiyor; doğrulanamadı. -->

> **Ders sonrası not:** Sunumda Shakey'in 1960'ta DARPA tarafından geliştirildiği söylendi. Shakey büyük olasılıkla 1966-1972 arasında Stanford Araştırma Enstitüsü'nde (SRI) DARPA desteğiyle geliştirilmiştir.

### 2.2 İnsansız hava araçları

İHA'lar insansız uçuş özelliğine sahip hava araçlarıdır; savunma, yangın tespiti, keşif ve hobi amaçlı kullanılırlar. Uzaktan kumandayla ya da otonom olarak kontrol edilebilirler. Otonom kullanımda görev tanımı, yol ve hedefler belirtilir ve aracın herhangi bir insan müdahalesi olmadan amaca ulaşması beklenir. Haritalama ve orman yangını tespitiyle başlayan kullanım bugün görüntü kaydetmeden lojistiğe ve tarımsal ilaçlamaya kadar genişlemiştir. Dış ortamda GPS gibi konum sistemleriyle, iç ortamda ise ağ sinyalleri, kamera, lazer, kızılötesi ve LiDAR gibi sensörlerle konumlanırlar.

### 2.3 İnsansız deniz araçları

İnsansız deniz araçları, kara ve hava araçlarına göre daha yavaş ve daha geç gelişmiştir; su üstündeki enerji ve hareket sorunları bu yavaşlığın sebepleri arasında gösterildi. Son yıllarda bu sorunlar aşıldıkça gelişim hızlanmıştır. İlk örnekler 1950'lerde ABD ve İngiltere'nin mayın temizleme ve keşif için geliştirdiği uzaktan kumandalı araçlardır. ABD donanmasının insansız bir deniz aracı 1966'da kaybolan bir atom bombasını çıkarmayı başarmıştır. Bugün bilimsel çalışmalarda, ticari petrol aramalarında ve deniz tabanı haritalamada birçok su üstü ve su altı insansız araç kullanılır.

### 2.4 Bina içi otonom taşıma araçları

Bina içinde kullanılan, yük taşıyan, otonom hareket eden ve şarjı bittiğinde kendi kendine şarj istasyonuna giden araçlardır. Evlerde kullanılan robot süpürgeler ve mutfak robotları örnek verildi.

### 2.5 Otonom sürü mobil robot sistemleri

Birden fazla aynı özellikteki robottan oluşan robot gruplarına sürü robot sistemi denir. Amaç tek robotlu sistemlerin yeteneklerini genişleterek etkinliği artırmaktır. Slayttaki gerekçe (ekrandan, 00:10:00): tek robotlu sistemler maliyet, hareket kısıtlılığı, enerji gereksinimini karşılayamama, tek sistemin getirdiği işlem yükü ve kapasite sorunları, büyüyen ve ağırlaşan yapılar, hatalara karşı alternatif oluşturamama ve bozulma durumunda görev kesintileri gibi sorunlar getirmiştir. Doğadaki arı, karınca, balık gibi canlıların verilen görevleri işbirliği içinde daha etkin yapma davranışlarından esinlenerek tekli robotların sorunlarına alternatif oluşturan çoklu sistemler geliştirilmiştir.

Sürü robotlardan beklenen, mevcut kaynakları en iyi şekilde kullanarak görevi sağlam, esnek ve ölçeklenebilir biçimde tamamlamalarıdır. Başlıca sorunları iletişim, çarpışmadan kaçınma, ortak hareket planlama, grup yerleşimi, görev paylaşımı, robot sayısı ve ortam dinamiklerine grup halinde yanıt vermedir.

## 3. Yol bulma ve lokalizasyon

Yol bulma, iki nokta arasında en kısa ve en az maliyetle gidilebilecek yolun belirlenmesidir. Tanım basit görünse de robotun bunu yapabilmesi için karmaşık işlemler gerekir: otonom bir robot bir noktadan diğerine giderken algılama, lokalizasyon, yol bulma ve engelden sakınma görevlerini birlikte yerine getirmelidir.

Lokalizasyon, robotun kendi konumunu bilmesidir. Dış ortamda bu GPS ile yapılabilir; iç ortamda robot bir harita çıkarıp kendini bu harita üzerinde konumlandırır. İki haritalama yaklaşımı anlatıldı:

- Izgara tabanlı haritalama: ortam hücrelere bölünür, engeller ve robot bu ızgara üzerinde izlenir; ortam bilgisi bir matris olarak elde edilir. Harita ne kadar ayrıntılıysa bilgiyi tutmak o kadar maliyetli ve zor olur, ama elde edilen harita da o kadar ayrıntılıdır.
- Öznitelik tabanlı haritalama: ortamdaki nesnelerin şekli ve konumuna göre kurulan haritalardır. Öznitelikler robotun konumunu belirlemede yer gösterici (landmark) olarak kullanılır. Kapı, pencere gibi doğal yer göstericiler olabileceği gibi yapay yer göstericiler de kullanılabilir.

Yol bulma algoritmaları ortam hakkındaki bilgiye göre ikiye ayrılır. Çevre hakkında tam bilgi varsa ve engellerin konumları önceden biliniyorsa çevrim dışı yol bulma algoritması kullanılır. Bilgi kısıtlıysa algoritma robotun algılayıcılarına dayanarak çalışmak zorundadır; bunlara çevrim içi yol bulma algoritmaları denir. Bu durumda robot ortamı önceden tanımadan, doğrudan sensörleriyle yolunu bulur.

## 4. Yol bulma algoritmaları

Yol bulma için Dijkstra, A*, D* ve potansiyel alan metodu gibi algoritmalar; optimizasyon amaçlı geliştirilmiş genetik algoritma ve karınca kolonisi gibi yöntemler kullanılır. Bunlar genellikle graf teorisi ve yapay zekâ tabanlı algoritmalardır. Her birinin avantajı ve dezavantajı vardır; hangisinin kullanılacağı probleme göre belirlenmelidir.

- Dijkstra algoritması: 1959'da Dijkstra tarafından geliştirilen ilk algoritmalardandır. Başlangıç düğümünden hedef düğüme en kısa yolu bulur. Sunumda verimsiz olarak değerlendirildiği söylendi.
- A* algoritması: 1968'de geliştirilmiş sezgisel bir yol bulma algoritmasıdır. Toplam mesafe hesaplanırken gerçek mesafenin yanında sezgisel (tahmini) mesafe de dikkate alınır.
- Karınca algoritması: slayttaki tanıma göre (ekrandan, 00:15:00) karınca kolonisi algoritması, karınca kolonisi ve karıncaların davranışlarından esinlenerek geliştirilmiş bir yol bulma algoritmasıdır. Hiçbir görsel ipucu olmaksızın karıncaların gerçek yaşamda yiyecek kaynağından yuvalarına kadar olan en kısa mesafeyi bulma yöntemlerini baz alır. Karıncalar yiyecek ararken iz bırakan bir madde salgılar; bir yoldan ne kadar çok karınca geçerse diğer karıncalar da o yolu o kadar çok takip eder.
- Genetik algoritma: 1975'te Holland tarafından ortaya konmuştur. 1992'de Koza tarafından programlamaya uygulanarak genetik programlama adını almıştır. Genetik bilimine dayanır: iyi özelliklerin korunması ve kötü özelliklerin elenmesi modellenir.

> **Ders sonrası not:** Sunumda karıncaların "hormon" salgıladığı söylendi; bu maddeye feromon denir. Altyazıda "Koda" diye geçen ad büyük olasılıkla genetik programlamayı yaygınlaştıran John Koza'dır.

> **Ek bilgi (derste anlatılmadı):** A* algoritmasında her düğüm için $f(n) = g(n) + h(n)$ hesaplanır; $g(n)$ başlangıçtan $n$'ye kadar gerçek maliyet, $h(n)$ ise $n$'den hedefe sezgisel tahmindir. $h(n) = 0$ alınırsa algoritma Dijkstra'ya dönüşür. Sunumda "gerçek mesafenin yanı sıra sezgisel mesafe" diye anlatılan bu toplamdır.

## 5. Engelden sakınma algoritmaları

Yol bulma algoritmaları bir rota üretse bile robot hareket ederken önüne dinamik olarak bilinmeyen bir engel çıkabilir. Engelden sakınma algoritmaları robotun bu engele çarpmadan ilerlemesini sağlar. Robot üzerindeki sensörler, LiDAR ya da kameradan gelen görüntüler işlenerek engel tanınır ve kaçınılır.

### 5.1 Böcek (Bug) algoritmaları

En bilinen ve en basit yöntemlerdir; Bug1, Bug2 ve DistBug olmak üzere üç türü anlatıldı.

- Bug1: en basit engelden sakınma algoritmasıdır. Robot yolu üstündeki bir engelle karşılaşınca engelin etrafını tamamen dolaşır. Tam turu attıktan sonra hedefe en uygun ayrılma noktasını bulur ve hedefe doğru ilerler.
- Bug2: Bug1'e göre daha etkilidir. Robot yine engelin etrafında döner, ama tam tur atmaz; başlangıçta izlediği hedef doğrultusundaki çizgiyi takip eder ve bu çizgiye yeniden geldiğinde engelden ayrılarak ilerler.
- DistBug: Bug2'den de etkili çalışır. Engelin etrafında dönerken daha kısa bir yol bulursa önceki çizgiyi takip etmeden bu yoldan devam eder, yani kendine yeni bir yol çizer.

<!-- BELİRSİZ: Üçüncü algoritmanın adı altyazıda "disk bug" ve "Dizbock" diye geçiyor; DistBug olduğu bağlamdan çıkarıldı. -->

### 5.2 Potansiyel alan yöntemi

Robotun çalışma alanının yapay bir potansiyel alanla dolu olduğu kabul edilir. Hedef çekici bir vektör oluşturur ve robot hedefe doğru çekilir; engeller ise itici vektörler olarak robotu iter. Yöntemin en zayıf noktası U harfi biçimindeki engellerin tuzağına düşmesidir.

> **Ek bilgi (derste anlatılmadı):** U biçimli engelin içinde çekici ve itici kuvvetlerin bileşkesi sıfıra yaklaşabilir; robot bu yerel minimumda durur ya da salınır. Bu yüzden potansiyel alan yöntemi çoğu zaman global bir planlayıcıyla birlikte kullanılır.

### 5.3 Vektör alan histogramı

Robot sensörleriyle çevresindeki nesneleri algılar ve engellerin yönlere göre dağılımını bir histogram olarak çizer. Histogramda bir eşik (threshold) seviyesi vardır; robot eşiğin altında kalan, yani geçebileceği yönleri seçerek engelden sakınır.

### 5.4 Kabarcık bandı tekniği

Slayttaki tanım (ekrandan, 00:20:00): Kabarcık, bir robotun engellere çarpmaksızın herhangi bir yönde serbestçe ilerleyebileceği boş alan olarak tanımlanır. Kabarcık, robotun haritası ve mesafe bilgileri ile birlikte robotun basitleştirilmiş bir modeli olarak oluşturulur. Robotun fiziki şeklinin izdüşümü kabarcığın büyüklüğünü belirler. Oluşturulan kabarcıklar robotun ilk pozisyonundan son pozisyonuna kadar ilerletilerek robotun yol boyunca karşılaşacağı serbest alanlar tespit edilebilir. Robot bir engel gördüğünde kendi izdüşümüne göre engele çarpmayacağı yolu adım adım bularak ilerler.

### 5.5 Dinamik pencere yaklaşımı

Dinamik pencere yaklaşımı robotun kinematiğini dikkate alan bir engelden sakınma yöntemidir. Belirli kısa zaman dilimlerinde robotların dairesel yaylar biçiminde hareket ettiği varsayılır. Önce bir sonraki örnekleme periyodunda kullanılacak veriler (robotun ivmelenme gibi özellikleri) ele alınır ve bu periyotta ulaşılabilecek hareketler değerlendirilir.

## 6. Birinci sunum üzerine soru

Hoca sunumdan sonra araştırmada ne yapılmaya çalışıldığını sordu: sunumda birçok algoritmadan bahsedildi; amaç yeni bir yaklaşım mı, yeni bir algoritma mı, bunların bir birleşimi mi, yoksa çalışma henüz o aşamada değil mi? Sunan öğrenci çalışmanın henüz başında olduğunu ve şimdilik bu algoritmaları araştırdığını belirtti.

> **Hocanın vurgusu:** Bir seminer çalışmasında algoritmaları tanıtmanın ötesinde, önerilecek katkının (yeni algoritma, yeni yaklaşım ya da mevcutların birleşimi) netleşmesi gerekir.

## 7. Sahte URL'ler ve oltalama senaryosu

İkinci sunum internet kullanımının büyümesiyle başladı. Slayttaki grafiğe göre dünya genelindeki internet kullanıcı sayısı (milyar) şöyledir (ekrandan, 00:25:00):

| Yıl | 2018 | 2019 | 2020 | 2021* | 2022* | 2023* |
|---|---|---|---|---|---|---|
| Kullanıcı (milyar) | 3,9 | 4,2 | 4,5 | 4,7 | 5 | 5,3 |

Bu verilere göre 2018'den 2023'e artış yaklaşık $(5{,}3 - 3{,}9)/3{,}9 \approx \%36$'dır (python ile kontrol edildi). Sunumda bu artışın sebepleri olarak pandemi, e-ticaretin büyümesi, 5G'nin yaygınlaşması ve IoT sektörünün gelişmesi sayıldı. Büyüyen ekosistem kullanıcıya fayda sağlar (IoT cihazları, e-ticaret, sağlık sistemleri), ama saldırganlar için de daha geniş bir saldırı yüzeyi oluşturur; bu yüzden saldırılar da artmıştır.

### 7.1 URL'nin yapısı

URL, tarayıcıya verdiğimiz, gitmek istediğimiz adrestir ve üç parçaya ayrılır:

- Protokol: HTTP ya da HTTPS; kanalın güvenli (şifreli) olup olmadığını belirtir.
- Alan adı (hostname): DNS kaydıyla IP adresine çözülen adres kısmı.
- Dosya adı/yolu: alan adından sonra gelen uzantı kısmı.

Bu parçaların her birinde sahtecilik yapılabilir.

### 7.2 Örnek senaryo

Sunumda sahte (spoof edilmiş) bir URL örneği gösterildi. Bilinçli bir kullanıcı bile önce adresin başına bakıp HTTPS gördüğünde güvende olduğunu düşünebilir. Oysa kanalın güvenli olması, gidilen adresin güvenilir olduğu anlamına gelmez.

Senaryo şöyle işler: saldırgan e-posta ya da SMS ile bir metin hazırlar, örneğin "Amazon'dan size kupon tanımladık, bu adresten giriş yaparak kullanabilirsiniz". Kullanıcı bilinçsizse ya da dikkatsizse, adresteki tek bir harf farkını fark etmeyebilir ya da yalnız HTTPS'e bakıp güvenebilir. Kullanıcı adı ve parolasıyla giriş yaptığında saldırgan hesap bilgilerini ele geçirir. Aynı senaryo çok daha değerli veriler için de uygulanabilir.

## 8. Oltalamaya karşı savunma yöntemleri

Sunumda geçmişten bugüne üç savunma yaklaşımı anlatıldı (ekrandan, 00:30:00):

- Kara liste tespiti (Blacklist Detection): en eski ve en temel yöntemdir. Kullanıcılar sahte bir adresi bildirdiğinde adres kara listeye alınır; başka bir kullanıcı o adrese gitmek istediğinde erişemez ya da "zararlı içerikli bir siteye yönlendiriliyorsunuz" gibi bir uyarı görür. Bu gerçek bir çözüm değildir: ilk kurban yine etkilenir ve sıfırıncı gün (zero-day) saldırıları engellenemez.
- Kural tabanlı tespit (Rule-Based Detection): örneğin kullanıcının yalnız HTTPS sitelere yönlenmesine izin verilir, HTTP'de uyarı çıkar; ya da "URL'de tire geçiyorsa veya alan adı 50 karakterden uzunsa sahte olabilir" gibi kurallar konur. Ancak HTTPS de tam güvence değildir ve saldırganlar bu kuralları atlatmak için yöntemlerini sürekli günceller.
- Makine öğrenmesi tabanlı tespit (Machine Learning Based Detection): bugün en çok kullanılan ve en verimli yaklaşımdır.

## 9. Makine öğrenmesi tabanlı URL tespiti

Yöntemin akışı slaytta dört kutuyla gösterildi (ekrandan, 00:35:00):

```text
DATASET -> Öznitelik Çıkarımı -> Makine Öğrenmesi -> SONUÇ
```

### 9.1 Veri seti

En temel gereksinim, hem temiz hem de sahte (zararlı) URL'leri içeren ve etiketlenmiş bir veri setine sahip olmaktır. Sunumda kullanılan veri setinde zararlı URL'ler PhishTank'ten, temiz URL'ler Yandex Search API ile toplanmıştır; yaklaşık %50-%50 dağılımlı yaklaşık 73.000 URL içerir. Veri setinin ilk satırlarında tire ve özel karakter kullanımı göze çarpıyordu. Bunlar tek başına tespit yöntemi değildir, ama ipucu verir; her biri makine öğrenmesi modelinde bir sütunu temsil eder.

### 9.2 Öznitelik çıkarımı

Etiketli veri tek başına bir anlam ifade etmez; hangi özelliklere bakılacağının belirlenmesi gerekir. Sunumda 8'i doğrudan URL adreslerinden, 11'i URL adreslerini işleyerek olmak üzere 19 öznitelik kullanıldı.

URL'yi işlemek, dış kaynaklardan sorgu yaparak URL hakkında bilgi toplamak demektir. Örneğin WHOIS sorgusuyla alan adının ne zaman ve ne kadar süreliğine satın alındığı öğrenilir. Üç aylığına alınmış bir alan adı saldırıya daha yatkın olabilir; üç yıllığına alınmış bir alan adını alan kişi daha uzun vadeli düşünmüştür ve adresin temiz olma olasılığı daha yüksektir. Bu da tek başına kesin bir hüküm vermez (üç aylık alınan bir alan adı mutlaka sahtedir denemez), ama modelde bir sütun olur.

Diğer işlemler: URL bölünüp parçalanır, özel karakterler ve kelimeler ayıklanır, kelimeler sözlüklerle eşleştirilir. Parçalanan kelimeler tek başına anlamlı mı, sözlükte bulunuyor mu, sözlükteki iki kelimenin birleşmesiyle mi oluşmuş, içinde benzer kelimeler var mı, sözlükteki bir kelimeye benzeme oranı kaçtır gibi sorulara bakılır. Daha fazla öznitelik çıkarılabilir, ancak modele katkı sağlamayanlar elendi.

### 9.3 Ön işleme ve modeller

Slayttaki açıklama (ekrandan, 00:35:00): öznitelik çıkarımı ardından oluşan sütunlardaki satırlar 0-1'lerden ya da bazı sütunlarda olduğu gibi aralığı birbirine yakın sayılardan oluşmaktadır. Bu yüzden herhangi bir encoding işlemine gerek duyulmadan yalnızca ölçekleyici kullanılarak verilerin birbirine yakın bir paterne getirilmesi yeterli olmuştur; bunun için standart scaler kullanılmıştır. Ölçeklenmiş verilerin 1/4'ü test için ayrılmış, kalanı eğitim kümesi olarak verilmiştir. Veriler dört farklı algoritma ile değerlendirilmiştir: Random Forest, Decision Tree, XGBoost ve Deep Learning.

Yaklaşık 73.000 URL için bu bölme yaklaşık 18.250 test ve 54.750 eğitim örneği demektir (python ile kontrol edildi).

Etiketli veri kullanıldığı için denetimli (supervised) öğrenme yöntemleri seçildi, denetimsiz yöntemlere girilmedi. Sonuçların değerlendirilmesinde accuracy tek başına yeterli görülmedi; precision, F-ölçüsü ve sensitivity değerleri de raporlandı. Sunumda doğruluğun %90'ı aştığı ve başka yaklaşık 20 bin örneklik bir veri setinde yapılan testte %88'in üzerinde sonuç alındığı söylendi.

> **Ek bilgi (derste anlatılmadı):** StandardScaler her sütunu $z = (x - \mu)/\sigma$ dönüşümüyle ortalaması 0, standart sapması 1 olacak biçimde ölçekler. Sensitivity, recall ile aynı şeydir: $TP/(TP+FN)$; precision $TP/(TP+FP)$, F-ölçüsü ise ikisinin harmonik ortalamasıdır.

## 10. İkinci sunum üzerine soru-cevap

**Soru:** URL'lerden makine öğrenmesi yapmak zor bir iş; URL'deki içerik bir modeli eğitmek için yeterli genel bilgi sağlıyor mu? Öznitelik olarak yalnız URL'nin içeriği mi var?

**Cevap:** Hem doğrudan URL metninden alınan öznitelikler hem de WHOIS sorguları gibi farklı araçlarla elde edilen öznitelikler kullanılıyor; model kararını bunların hepsinin birleşimine göre veriyor. Özniteliklerin her biri tek başına anlamsız görünse de birlikte değerlendirildiğinde yüksek başarı elde edildi.

> **Hocanın vurgusu:** Bu problemi çözmek için başka özniteliklere de ihtiyaç vardır; yalnız URL'ye dayanmak çok başarılı olmayabilir. URL'de anlamlı kelimeler bulunması şart değildir, URL çok uzun ya da çok kısa olabilir; uzunluk bir bilgi verir ama yeterli değildir. Ayrıca URL'ler kısaltma servisleriyle (short URL) başka bir alan adı altında gizlenebilir.

**Soru:** Model yeni türdeki URL'lerde çalışıyor mu? URL desenleri zamanla değişiyor; hatalar daha çok nerede oluyor, model ne tür örneklerde hata yapıyor?

**Cevap:** Yanlış pozitifler kaçınılmaz olarak oluşuyor; bütün şartları sağlayan tamamen temiz URL'ler de var. Uygulamada (ör. şirketlerde) ikinci bir kontrol yapılabilir ve sonuçlar geri besleme olarak kullanılabilir; bunun üzerinde çalışılıyor.

## 11. NLP'de graf kullanımı

Üçüncü sunum, son yıllarda makine öğrenmesinde önemli bir konu haline gelen grafların NLP alanındaki kullanımı üzerine bir derleme çalışmasıydı.

Graf, verilerin düğümler ve kenarlar arasındaki ilişkilerle görselleştirildiği, çok karmaşık sistemleri tanımlayabilen ve modelleyebilen genel bir dildir. NLP'de graf kullanılmasının sebebi, grafların makine öğrenmesi algoritmalarının metinleri daha iyi anlamasına, analiz etmesine ve işlemesine yardım etmesidir; graf üzerinde sorgulama da yapılabilir.

Slaytta bir bilgi grafı örneği gösterildi (ekrandan, 00:40:00). Grafta kişi, kurum (enstitü ve üniversite), şehir ve ders tipinde düğümler vardı; her düğümün tip, ad, kuruluş yılı, nüfus gibi nitelikleri bir kutuda veriliyordu. Düğümler "works at", "works with", "teaches", "lives in" ve "located in" gibi etiketli kenarlarla bağlanıyordu. Sunucu ayrıca bir şirketin e-posta grubundan elde edilmiş metin verilerinin farklı tipte düğümler içeren bir grafa dönüştürülmüş halini de anlattı. Bu örnekler küçüktü; gerçek graflar çok daha büyük ve karmaşıktır.

Grafların genel kullanım alanları: sosyal ağlar, biyolojik ağlar, finansal işlemler, biyomedikal alan, dolandırıcılık tespiti, trafik tahmini, konuşma tanıma ve tavsiye sistemleri. Örneğin Facebook, Twitter, LinkedIn gibi sosyal ağlardaki ilişkiler ya da borsada hisse senetleri arasındaki ilişkiler graflarla analiz edilebilir. NLP'de ise metin analizi, anlamsal rol etiketleme, ilişki çıkarımı ve duygu analizi gibi görevlerde graflar kullanılır.

<!-- BELİRSİZ: NLP kullanım alanları arasında altyazıda "cinsiyet tespiti" de geçiyor; Whisper bozması olabilir, nota alınmadı. -->

Sunumun amacı şöyle açıklandı: graf oluşturma yöntemlerini, özellikle dinamik ve hibrit graf oluşturmayı odağına alan ve bunları statik yöntemle karşılaştıran pek fazla çalışma bulunmamaktadır. Derleme, statik ve dinamik yöntemlerle bunların birleşimi olan hibrit yöntemi inceleyerek alanda çalışanlara rehber olmayı amaçlıyor.

## 12. Graf oluşturmanın zorlukları

Graflar birçok alanda başarılı olsa da, özellikle graf oluşturma aşamasında hâlâ birçok zorluk vardır. Slayttaki iki temel sorun (ekrandan, 00:45:00): metin gibi verilerin graflara dönüştürülmesi zordur; yüksek kaliteli ve göreve özgü bir graf oluşturmak büyük miktarda alan uzmanlığı ve insani çaba gerektirir. Uzman ihtiyacı ek maliyet ve zaman demektir. Aynı slaytta bir metindeki kelimelerin düğüm, birlikte geçmelerinin kenar olduğu yönsüz ve ağırlıksız bir kelime grafı örneği vardı.

Diğer zorluklar sırayla şöyle anlatıldı:

- Veri bütünlüğü: veri setinin doğruluğu, eksiksizliği ve hatasızlığı gözetilmelidir. Ön işleme ile çözülebilir, ama bu da graf oluşturmayı zorlaştıran ek bir adımdır.
- Veri boyutu: büyük ölçekli veri setlerinde grafı oluşturmak ve yönetmek çok fazla bellek ve hesaplama gücü ister.
- Veri karmaşıklığı: verilerin birbirine karmaşık biçimde bağlı olduğu veri setlerinde graf oluşturmak zordur.
- Düzgün olmayan veri formatları: farklı kaynaklardan farklı formatlarda gelen verilerin birleştirilmesi gerekir.
- Optimal graf yapısının seçimi: kullanılan veri setine uygun doğru graf yapısını seçmek önemlidir ve her zaman kolay değildir.

## 13. Statik, dinamik ve hibrit graf oluşturma

Graf oluşturma, bir veri setini graf yapısına dönüştürme sürecidir. Sunumda bir makaleden alınan taksonomi anlatıldı: NLP için GNN'ler sistematik olarak dört eksende düzenlenir.

- Graf oluşturma (Graph Construction): üç farklı yöntem içerir.
- Graf temsili öğrenme (Graph Representation Learning).
- Kodlayıcı-çözücü modeller: graph-to-sequence, graph-to-tree, graph-to-graph.
- NLP'de grafların kullanıldığı uygulama alanları.

Sunum bu şemanın graf oluşturma kısmına, yani iki ana yöntem olan statik ve dinamik graf oluşturmaya ve bunların birleşimi olan hibrit graf oluşturmaya odaklandı.

### 13.1 Statik graf oluşturma

Slayttaki maddeler (ekrandan, 00:50:00): manuel olarak tanımlanmış kurallar kullanılır; statik graf oluşturma, veri kümesinin bir anlık görüntüsünü kullanarak bir graf yapısı oluşturma sürecidir; bu graf zaman içinde değişmez; statik graf inşası genellikle sabit veya yavaş değişen veri kümeleri üzerinde kullanılır.

Graf yapısı ön işleme sırasında kurulur. Veri seti güncellendiğinde ya da değiştiğinde graf değişmez; bu yöntemin dezavantajıdır. Slayttaki sınırlamalar:

- Yoğun insani çaba ve uzmanlık gereklidir.
- Manuel olarak inşa edilen graf yapısı hataya eğilimli olabilir.
- Graf oluşturma aşaması ve graf temsili öğrenme aşaması ortak olduğundan hatalar düzeltilemez ve sonraki aşamalarda birikebilir; bu da performansın düşmesine neden olabilir.

### 13.2 Dinamik graf oluşturma

Dinamik graf oluşturma, statik yöntemin zorluklarının üstesinden gelmek için insan çabasına ve uzmanlığına ihtiyaç duymadan graf oluşturmayı amaçlar. Statik yöntemin tersine, zamanla değişen veri setine göre graf da değişir ve güncellenir.

Örnekler: bir sosyal ağdaki ilişkileri temsil eden graf yapısına yeni bir kullanıcı eklendiğinde ya da kullanıcıların ilişkileri güncellendiğinde dinamik graf oluşturma kullanılabilir. Konuşma anlama çalışmalarında da kullanılabilir, çünkü bir konuşmayı anlamak için yalnız o anki cümlenin anlamı değil, önceki cümlelerin anlamları da önemlidir.

### 13.3 Hibrit graf oluşturma

Hibrit yöntem iki yaklaşımı birleştirir ve aynı anda kullanır. Önce statik graf oluşturma yöntemiyle temel bir graf kurulur, sonra dinamik graf oluşturma yöntemiyle bu graf güncellenir. Son yıllardaki çalışmalarda önerilen bir yöntemdir; literatürdeki çalışmalar statik ve dinamik grafların birleştirilmesini ya da farklı grafların bir araya getirilerek melez graf oluşturulmasını öneriyor. Sunucuya göre son 3-4 yılda hibrit yöntemin iyi sonuçlar verdiğini gösteren çalışmalar artmıştır.

### 13.4 Karşılaştırma

| Yöntem | Graf nasıl kurulur | Uygun veri |
|---|---|---|
| Statik | Manuel kurallarla, anlık görüntüden, bir kez | Sabit ya da yavaş değişen veri setleri |
| Dinamik | İnsan uzmanlığı olmadan, veri değiştikçe güncellenir | Güncellenen ve büyük ölçekli veri setleri |
| Hibrit | Statik temel graf + dinamik güncelleme | Güncellenen veri setleri |

Sonuç slaytına göre (ekrandan, 00:55:00) çalışma NLP'deki çeşitli graf oluşturma yöntemlerine ayrıntılı bir genel bakış sunuyor, avantaj ve dezavantajlarına değiniyor, graf tabanlı NLP için çeşitli problemleri kategorize edip tartışıyor ve grafların kullanım alanlarını inceliyor. GNN topluluğu metin/bilgi gösterimi, bilgi çıkarma, içerik analizi ve soru cevaplama gibi birçok ortak ilgi alanını paylaştığı için bu derlemenin GNN'ler üzerine araştırmaları teşvik edebileceği belirtildi.

## 14. Üçüncü sunum üzerine soru-cevap

**Soru:** Graf verilerinde en temel sorun verinin graf biçimine dönüştürülmesi ve sonra incelenmesidir. Veri graf yerine başka bir formatta tutulup doğal dil işleme işlemleri öyle yapılsaydı, hangi avantajlar kaybedilirdi? Grafa dönüştürmenin avantajları nelerdir?

**Cevap:** Grafların metin verilerinde kullanılması makine öğrenmesi algoritmalarının metni daha iyi anlamasına yardımcı olur. Ayrıca alanda çalışan kişilerin verinin bütününü ve veriler arasındaki ilişkileri graf üzerinde görebilmesi önemli bir kolaylıktır.

> **Hocanın vurgusu:** Graf temsili kullanılan bir çalışmada, verinin başka bir biçimde tutulmasına göre grafın ne kazandırdığı açıkça gerekçelendirilmelidir.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:21:19): Yol bulma ve engelden sakınma algoritmalarını inceleyen bir araştırmada amaç yeni bir yaklaşım mı, yeni bir algoritma mı, yoksa mevcut algoritmaların bir birleşimi mi?

> Derste verilen cevap: Çalışmanın henüz başlangıç aşamasında olduğu ve şimdilik algoritmaların araştırıldığı söylendi. Hocanın sorusu, seminer çalışmasında önerilecek katkının netleşmesi gerektiğini vurguluyordu.

**Soru 2** (derste sözlü, 00:36:15): Yalnız URL içeriğinden makine öğrenmesiyle oltalama tespiti yapmak için URL yeterli bilgi sağlar mı?

> Derste verilen cevap: Doğrudan URL metninden çıkarılan özniteliklere ek olarak WHOIS gibi dış sorgulardan elde edilen öznitelikler kullanıldı; model kararını bunların birleşimine göre veriyor. Hoca URL'de anlamlı kelime bulunmasının şart olmadığını, uzunluğun sınırlı bilgi verdiğini ve kısaltılmış URL'lerin sorun çıkarabileceğini ekledi.

**Soru 3** (derste sözlü, 00:38:18): Model yeni türdeki URL desenlerinde çalışıyor mu? Model daha çok ne tür örneklerde hata yapıyor?

> Derste verilen cevap: Yanlış pozitifler kaçınılmaz olarak oluşuyor; uygulamada ikinci bir kontrol ve geri besleme ile bu azaltılabilir.

**Soru 4** (derste sözlü, 00:55:43): Veriyi graf biçimine dönüştürmenin, başka bir formatta tutmaya göre avantajları nelerdir?

> Derste verilen cevap: Graflar makine öğrenmesi algoritmalarının metni daha iyi anlamasına yardımcı olur ve veriler arasındaki ilişkilerin bütüncül olarak görülmesini sağlar.

## Dersin Toparlaması

Bu derste üç seminer sunumu izlendi. Birinci sunum mobil robot türlerini (kara, hava, deniz, bina içi ve sürü robotlar), lokalizasyon ve haritalama yaklaşımlarını, Dijkstra, A*, karınca kolonisi ve genetik algoritma gibi yol bulma algoritmalarını ve böcek algoritmaları, potansiyel alan, vektör alan histogramı, kabarcık bandı ve dinamik pencere gibi engelden sakınma yöntemlerini tanıttı. İkinci sunum, HTTPS'in tek başına güvence olmadığını gösteren sahte URL senaryosundan yola çıkarak kara liste ve kural tabanlı yöntemlerin sınırlarını ve URL metninden ve dış sorgulardan çıkarılan özniteliklerle yapılan makine öğrenmesi tabanlı tespiti anlattı. Üçüncü sunum NLP'de graf kullanımını, graf oluşturmanın zorluklarını ve statik, dinamik ve hibrit graf oluşturma yöntemlerini karşılaştırdı.

Hocanın soruları seminer çalışmaları için ortak ilkelere işaret ediyordu: çalışmanın katkısı (yeni algoritma, yeni yaklaşım ya da birleşim) net olmalı, kullanılan özniteliklerin ve temsillerin yeterliliği ve gerekçesi açıklanmalı, model yeni ve farklı verilerde sınanıp hataları analiz edilmelidir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
