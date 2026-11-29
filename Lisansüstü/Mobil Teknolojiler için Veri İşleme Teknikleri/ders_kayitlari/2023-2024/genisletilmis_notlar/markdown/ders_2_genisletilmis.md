# Ders 2 Genişletilmiş Notu: Mobil Uygulama Ekosistemi, Akıllı Telefon Sensörleri ve Enerji Tüketimi

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Mobil uygulama kategorileri ve kullanım istatistikleri
- 2. Sosyal medya verisi ve çoklu öznitelik uzayı
- 3. Mobil dünyanın temel sorunları ve mobil web
- 4. Mobil uygulama geliştirme teknikleri ve cross-platform araçlar
- 5. Mobil güvenlikte araştırma konuları
- 6. Sensör kavramı ve sensör türleri
- 7. Otonom araçlarda sensörler ve sensör füzyonu
- 8. Akıllı telefon sensörleri
- 9. Donanımsal, yazılımsal ve sanal sensörler
- 10. Enerji tüketimi
- 11. Sağlık ve spor alanında sensörler
- 12. Konum yetenekleri
- Örnek Sorular

## 1. Mobil uygulama kategorileri ve kullanım istatistikleri

Ders, önceki derste konuşulan mobil işletim sistemleri ve uygulama geliştirme tekniklerinin devamı olarak mobil uygulama kategorileriyle başladı. Slayttaki grafik, etkin uygulamaların kategorilere göre payını gösteriyordu (ekrandan, 00:10:00):

| Kategori | Pay | Kategori | Pay |
|---|---|---|---|
| Games | %21,53 | Shopping | %2,65 |
| Business | %10,11 | Finance | %2,48 |
| Education | %8,67 | Book | %2,32 |
| Lifestyle | %8,62 | Social Networking | %2,3 |
| Utilities | %6,24 | Music | %2,28 |
| Entertainment | %5,72 | Sports | %2,13 |
| Travel | %3,76 | Photo & Video | %2,02 |
| Food & Drink | %3,75 | Medical | %1,93 |
| Health & Fitness | %3,48 | Reference | %1,93 |
| Productivity | %3,13 | News | %1,81 |

Oyun alanı her yıl liderliğini pekiştiriyor. Hem en kalabalık hem de gelir açısından en yüksek alan olduğu için girişimlerin önemli bir bölümü burada yoğunlaşıyor; oyun geliştirmede Unity öne çıkıyor. Oyunun arkasından iş, eğitim ve yaşam tarzı gibi günlük hayatı yakından etkileyen alanlar geliyor.

Hoca bu sıralamanın neden önemli olduğunu şöyle açıkladı: Bir mobil uygulama geliştirilecekse önce hangi alana hitap edildiği belirlenmelidir. Bu baştaki karar, uygulamanın marketteki tanıtımını, seçilecek anahtar kelimeleri ve kullanıcı aradığında uygulamanın karşısına çıkıp çıkmamasını etkiler. Ayrıca bir uygulama bir ülkede tutarken başka bir ülkede tutmayabilir (hocanın örneği: Kore'de tutan bir uygulama Amerika'da tutmayabilir). Mobil dünyada çok fazla uygulama olduğu için yalnız teknik olarak iyi bir uygulama yazmak yetmez; pazar analizi de dikkatle yapılmalıdır.

Bunu bir girişim örneğiyle somutlaştırdı: okul öncesi ve okul çağındaki çocukların gelişimine oyunlarla katkı sağlamayı amaçlayan bir uygulama. Uygulama başta pek karşılık bulmamış, toplulukta kabul görmesi uzun sürmüş; girişimciler okullara gitmiş, uygulamayı iyileştirmek için doktorlarla görüşmüş, uygulamaya ilgili konularda bilgi veren bir web sitesi hazırlayıp kullanıcıları oradan uygulamaya yönlendirmek gibi farklı taktikler denemişler. Hocanın çıkardığı ders: Bir şirkette mobil uygulama hayata geçirilecekse teknik ekip kadar bu tanıtım ve konumlandırma işlerine de kafa yorulmalıdır.

İkinci slayt, Ocak 2021 verisiyle zamanın kategorilere dağılımını gösteriyordu (ekrandan, 00:15:00):

- Mobil cihazda günde ortalama geçirilen süre: 4 saat 10 dakika.
- Sosyal medya ve iletişim uygulamaları: %44.
- Video ve eğlence uygulamaları: %26.
- Oyunlar: %9.
- Diğer uygulamalar: %21.

Sosyal medya ve eğlence birlikte yaklaşık %70 eder ($44 + 26 = 70$). Bu alanda boşluk bulmaya çalışan çok kişi var, ama rakip uygulamaların sayısı ve gücü yüksek olduğu için farklı bir şey getirmek gerekiyor.

Dersin ilerleyen bölümünde 2016 yılına ait benzer bir grafik de gösterildi (kaynak: App Annie; kategoriler Games, Social Networking, Entertainment, Music, Education, Other). Orada da oyunların önde olduğu, sosyal ağ uygulamalarının hemen arkadan geldiği görülüyordu (ekrandan, 00:20:00).

## 2. Sosyal medya verisi ve çoklu öznitelik uzayı

### 2.1 Platformların evrimi

Sosyal medya platformları temel fikirlerine göre ayrışır: YouTube'da video paylaşımı, Twitter'da hızlı mesaj paylaşımı, Instagram'da hayatımızdan kareler öne çıkar. Ama bu uygulamalar ilk amaçlarının ötesine evrildi: YouTube'da artık bir tür televizyon kanalları var, Instagram'da daha çok ürün reklamına yönelik içerik görülüyor, Twitter ise kişisel gazetecilik gibi değerlendirilebilir. Bu içeriklerin altında kirli veriler ve uygunsuz içerikler de bulunabiliyor.

Bilgisayar mühendisliği son yıllarda bu içeriklerle çok uğraşıyor; hem doğal dil işleme hem görüntü ve video işleme tarafında çok sayıda çalışma var. Hocanın verdiği örnek: Bir kişinin attığı tweet'ler incelenerek o kişinin intihara ne kadar meyilli olduğunu önceden tespit etmeye çalışan bir çalışma.

### 2.2 Finansal tahmin örneği

Hoca öğrencilere bu alanda örnek uygulama sordu, cevap gelmeyince kendisi bir örnek verdi. Finansal alanda doların ya da borsanın nereye gideceğini tahmin etmek çok önemlidir. Klasik yaklaşım istatistiksel trend analizleri ve teknik analizdir: destek noktası, direnç noktası ve kırılım noktaları belirlenir. Ama bazı ülkelerde gidişatı yalnız ekonomik göstergeler belirlemez; belirli demeçler ve kararlar sonrasında döviz ya da borsa yukarı ya da aşağı hareket edebilir. Bu durumda Twitter'da ya da gazetelerde verilen demeçlerin ve haberlerin içeriği incelenerek teknik göstergeler dışında bir bilgiyle tahmin yapılabilir.

### 2.3 Çoklu öznitelik uzayı (multi-feature space)

Bu örnek, günümüzde giderek yaygınlaşan bir yaklaşıma bağlanıyor: tahminleri birden fazla öznitelik uzayından toplanan bilgiyle yapmak. Hocanın ikinci örneği trafik akış hızı tahminiydi. Normalde yalnız hız bilgileri kullanılır; ama hızı etkileyen başka öznitelik uzayları da vardır:

- Meteorolojik veriler.
- Kaza bilgileri.
- Yol bakım çalışmaları.
- Etkinlikler (maç, konser, miting).

> **Hocanın vurgusu:** Standart tahmin özniteliklerinin yanında dolaylı ya da doğrudan etkileyen ama kullanılmamış öznitelik uzaylarını denemek çok önemlidir. Daha önce hesaba katılmamış ya da katılması zor öznitelikleri ilişkilendirmek başarıyı genellikle ciddi oranda olumlu yönde etkiler. Bundan sonraki çalışmalarda ve tezlerde bu çoklu uzay mantığı yeni bakış açıları getirecektir.

## 3. Mobil dünyanın temel sorunları ve mobil web

### 3.1 Cihaz ve işletim sistemi parçalanması

Slayttaki "Prominent Challenges" başlığı altında iki madde vardı (ekrandan, 00:20:00): Device Fragmentation ve Operating System Fragmentation. Slaytta farklı boyutlarda telefonlar ile Android, Windows, Apple ve BlackBerry logoları yer alıyordu.

Cihaz parçalanması (device fragmentation), çok sayıda cihazın farklı ekran çözünürlüklerine, farklı ekran boyutlarına ve farklı batarya özelliklerine sahip olması demektir. Bu, geliştirilen uygulamanın özellikle buton yerleşimi ve görünümü açısından çok daha kararlı bir tasarıma ihtiyaç duyması anlamına gelir. Hocaya göre yaklaşık beş yıl öncesine kadar bu ciddi bir sorundu: Bir uygulama farklı ekran boyutlarında kullanıcıyı tatmin etmeyen görünümlere sahip olabiliyordu. Sonra Android'in Material Design yapısı ve ortaya atılan yeni fikirlerle bu standart bir kullanım haline geldi.

İşletim sistemi parçalanması (operating system fragmentation) mobil işletim sistemleri arasındaki farklardır, ama bu farklar giderek azalıyor. Bugün iki temel işletim sistemi var ve daha durağan bir dünyadan söz edilebiliyor. Windows ve BlackBerry'nin olduğu dönemde, bu platformlardaki uygulamaların diğer platformlardaki yetenekleri sunamaması gibi sorunlar vardı; kullanıcılar bu yüzden o telefonları pek tercih etmedi ve bir dönem atak yapılsa da arkası gelmediği için bu platformlar zamanla ortadan kalktı.

### 3.2 Responsive tasarım ve mobil web

Hoca, sayfanın tabletteki, telefondaki ya da bilgisayardaki ekrana göre kendini konumlandırmasına ne dendiğini sordu. Bir öğrencinin cevabı doğruydu: **Responsive Design**. Mobil web uygulaması geliştirmek aslında web uygulaması geliştirmekten farklı değildir; responsive tasarım sayesinde uygulama telefonda da büyük bir bilgisayar ekranında da düzgün görüntülenir.

### 3.3 HTML5

**Soru (hocadan):** HTML teknolojisi uzun yıllardır var; HTML5 ne getirdi? **Cevap (bir öğrenci):** HTML5 ile JavaScript'in istemci tarafında güçlü biçimde birlikte çalışması, istemcide yapılabilen işlerin kapasitesini genişletti. Sunucuda hazırlanıp gönderilen bir sayfayı görüntülemek yerine kullanıcılar birçok işlemi uygulama kullanır gibi tarayıcıda yapabiliyor.

Hoca bu cevabı çok iyi bir tarif olarak değerlendirdi ve şunları ekledi: HTML5 hem sunucu tarafında yapılan birçok işi standartlaştırmak hem de istemcinin yeteneklerini artırmak adına büyük bir adım oldu. Özellikle multimedya alanında katkısı büyük. Önceki HTML sürümleri multimedyayı zorlaştırıyordu ve bunun karşılığı bugün ölü bir teknoloji olan Flash'tı. Flash çok kaynak tükettiği için bazı sitelerin açılması uzun sürüyor, yüklenirken hatalar oluşuyordu. HTML5 Flash'ın yerini aldı ve bu sorunların çoğu ortadan kalktı.

## 4. Mobil uygulama geliştirme teknikleri ve cross-platform araçlar

### 4.1 Tekniklerin tekrarı

Önceki derste konuşulan geliştirme teknikleri kısaca tekrar edildi:

- **Native:** Platformun yapısal ya da nesneye dayalı programlama dilleriyle yazılır.
- **Web tabanlı:** HTML, CSS ve JavaScript ile yazılır.
- **Hibrit:** Native bir konteyner içine konan web uygulamasıdır. Konteyner uygulamanın markete yüklenip oradan indirilmesini sağlar; uygulama ise öğrenmesi ve uygulaması kolay web teknolojileriyle geliştirilir. Böylece iki yapının temel özellikleri bir arada kullanılır. Çok yaygın olduğu söylenemez.
- **Cross-platform:** Tek kod tabanıyla iki platformda birden uygulama çıkarılır.

Hangi tekniğin seçileceği uygulamanın ihtiyacına göre belirlenir. Cihazın kamerası, sensörleri gibi teknik özelliklerinin yoğun kullanılması gerekmiyorsa ve performans kaygısı yoksa native uygulamaya çok ihtiyaç duyulmaz. Bir fikri hızla ortaya çıkarmak ve iki platformda aynı anda görünür olmak isteniyorsa cross-platform tercih edilebilir. Son dönemde bu alanda iki lider var: React Native ve Flutter.

### 4.2 Cross-platform araçların avantajları

Slayttaki maddeler (ekrandan, 00:30:00) ve hocanın açıklamaları:

- **Reduction of required skills:** Ortak programlama dilleri kullanıldığı için çok yüksek yetenekli yazılımcılara ihtiyaç azalır; daha standart bir geliştiriciyle uygulama çıkarılabilir.
- **Reduction of coding:** Kaynak kod bir kez yazılır ve her desteklenen işletim sistemi için derlenir. Hoca bunu Python ile C karşılaştırmasına benzetti: Python'da 3 satırda yazılan bir şey C'de belki 30 satır tutar; cross-platform araçlarda da aynı mantıkla daha az kod yazılır ve tek kod birden fazla platform için çıktı üretir.
- **Reduction of development time and long term maintenance costs:** Native'de iki platformdaki sürüm değişiklikleri bakım maliyetlerini yükseltir; cross-platform'da tek noktadan yönetildiği için uzun vadeli bakım maliyeti düşer.
- **Decrement of API knowledge:** Her işletim sisteminin API'lerini değil, yalnız seçilen aracın sunduğu API'leri bilmek yeter. Native yazıldığında donanım API'leri hakkında çok daha fazla bilgi gerekir.
- **Greater ease of development:** Her işletim sistemi için ayrı native uygulama yazmaya göre geliştirme daha kolaydır.
- **Increment of market share:** İlgili iş modeli için pazar payı artar ve yatırım getirisi (ROI) yükselir; hem daha fazla kişiye ulaşılır hem de dağıtım daha hızlı olur.

### 4.3 Dezavantajlar

Cross-platform araçlar performans açısından daha zayıf kalabilir: daha büyük kod üretebilir, daha fazla enerji tüketebilir ve yapılan işe bağlı olarak sensör ya da kamera kullanımı gibi bazı yetenekleri native kadar iyi uygulayamayabilir. Platformların API'leri her geçen gün artırılıyor ve cross-platform araçlar bunların bir kısmını kullanabiliyor; ama daha alt seviye işler yapılacaksa kullanıcı deneyiminde ve enerji tüketiminde sorunlar ortaya çıkmaya başlıyor.

### 4.4 Seçim ölçütleri

Bir cross-platform aracı seçerken değerlendirilecekler:

- Kaç işletim sistemini desteklediği. Eskiden önemliydi (BlackBerry, Windows Mobile varken); artık çok sayıda mobil işletim sistemi olmadığı için büyük bir ölçüt değil.
- Lisanslı olup olmadığı.
- Hangi programlama dilini kullandığı. Ekibin yatkın olduğu dili kullanan bir araçla devam etmek avantaj sağlayabilir.
- Donanım yeteneklerini kullanmak için sunulan native API'lerin çeşitliliği ve bunlara hangi düzeyde erişilebildiği. Her araç cihazın yeteneklerini aynı düzeyde kullanmaya izin vermez; kamera gibi noktalarda bu iyi araştırılmalıdır.
- IDE desteği. Kod yazarken öneriler sunan ve geliştirmeyi hızlandıran IDE'ler önemlidir.

### 4.5 Araçlar ve kullanım oranları

Slayttaki liste (ekrandan, 00:35:00): Xamarin, PhoneGap, React Native, Sencha Touch, Flutter, Ionic, Native Script, Appcelerator Titanium, Apache Cordova, Unity 3D, Qt, 5App.

Aynı slayttaki grafik, geliştiricilerin kullandığı araçları katılımcı yüzdesiyle veriyordu:

| Araç | Pay |
|---|---|
| React Native | %42 |
| Flutter | %30 |
| Cordova | %29 |
| Ionic | %28 |
| Xamarin | %26 |
| Unity | %12 |
| PhoneGap | %11 |
| NativeScript | %11 |
| Apache Flex | %5 |
| Dojo | %4 |

Yüzdelerin toplamı 100'ü aştığı için grafik büyük olasılıkla birden fazla araç seçilebilen bir ankete dayanıyor.

Hoca, React Native ve Flutter'ın yaklaşık beş yıl önce çıktığını, ondan önce daha çok Ionic, Xamarin gibi araçların konuşulduğunu hatırlattı. İki aracın arkasında Facebook ve Google gibi büyük destekçilerin olması onları öne çıkardı. <!-- BELİRSİZ: Hoca bugün cross-platform uygulamaların ne kadarının React Native ve Flutter ile geliştirildiğine dair bir oran söyledi; altyazıda "4T3" diye bozuk geçiyor. --> Xamarin, C# ile geliştirilebilen ve Windows geliştiricileri için ortaya atılmış bir ortamdır. Cross-platform araçlar zamanla dönüşüyor: İlk dönemin araçlarından PhoneGap bugün geride kalmış durumda; Cordova da hibrit uygulama geliştirmeye yarayan eski sayılabilecek bir araç. Hocaya göre önümüzdeki yıllarda React Native ve Flutter'ın liderliği kaybedecek gibi görünmüyor; tıpkı Apple ve Google'ın iOS ve Android ile baskın bir ortam oluşturması gibi.

## 5. Mobil güvenlikte araştırma konuları

### 5.1 Replay saldırıları

Mobil dünyada güvenlik çok önemli ve yeni uygulama alanları var. Bunlardan biri replay saldırılarıdır: Kullanıcının sesi kaydedilir, sonra kullanıcı konuşmuyorken bu kayıt başka bir cihazdan çalınarak sanki kendisi konuşuyormuş gibi şifre ya da kimlik doğrulama mekanizması aşılmaya çalışılır.

Hoca öğrencilere, kişinin kendisinin mi konuştuğunu yoksa kaydının mı oynatıldığını nasıl anlayabileceğimizi sordu. Öğrencilerden gelen fikirler ve hocanın değerlendirmesi:

- Jest ve mimikler: Hoca senaryonun yalnız ses üzerinden olduğunu, görüntü olmadığını hatırlattı.
- Kayıttaki sesin daha robotik olması: Hoca "olabilir, güzel bir başlangıç" dedi.
- Duraksamalar: O da bir fikir olarak kabul edildi.

Hocanın vurguladığı nokta: Cihaz hoparlöründen çıkan sesin frekans aralığıyla kişinin kendi konuşurken ürettiği sesin frekans aralığı, mikrofona ulaşan ses açısından farklılık gösterir. Cihaz kaydedilmiş sesi çalarken kendi çıkış biriminden ürettiği ses, insanın ses tellerinden çıkan sesten farklıdır. Bu fark hemen ve kesin söylenebilecek kadar bariz değildir, ama bu tür analizlerle sesin analog bir insandan mı yoksa dijital bir cihazdan mı çıktığı ortaya konabilir.

**Soru:** Bazı ses formatları kayıpsız kayıt yapıyor. Örnekleme frekansı çok yüksek bir cihazla kaydedilmişse frekansa dayalı bu yöntem kolayca aşılamaz mı? Birkaç yöntemin birleşimiyle karar vermek daha doğru olmaz mı? **Cevap:** Hoca bunun çok doğru olduğunu, frekans farkının yalnız bir başlangıç noktası olduğunu söyledi. İkinci araştırma yönü, konuşma sırasında doğal olarak oluşan gürültüyle telefonun dijital olarak ürettiği sesteki gürültü arasındaki farktır; bu gürültülerin ayrımının tespit edilmesi üzerine de çalışılıyor. Ama bu bir hırsız-polis oyunudur: Bunu çözen bir sistem ortaya konduktan sonra karşı taraf belirli gürültüler ekleyerek ya da temizleyerek tespitten kaçacak bir sistem kurabilir.

### 5.2 Canlılık tespiti ve biyometrik kimlik tanıma

Hoca konuyu filmlerden bir örnekle dramatize etti: Eskiden parmak iziyle giriş yapılan sistemlerde kesilmiş bir parmakla giriş yapılmaya çalışılması, buna karşı parmağın sıcaklığının ölçülmesi. Bugün yüz tanımada (face ID) kameraya bir kişinin resmi tutularak sistem kandırılmaya çalışılıyor; önemli olan görüntüdeki kişinin canlı mı yoksa bir görsel mi olduğunu anlamak. Bu konuda çok ciddi çalışmalar yürütülüyor ama hırsız-polis oyunu sürüyor. Biyometrik kimlik tanıma (biometric identification) bu açıdan kritik bir alan.

### 5.3 Sürekli kimlik doğrulama

Güncel konulardan biri de sürekli kimlik doğrulamadır (continuous authentication). Kullanıcının telefonu kullanış biçiminden, sanal klavyeyi kullanış biçiminden ve ağırlıklı olarak ivmeölçer, jiroskop ve manyetometre verisinden yararlanılır. Bu veriler önceki derslerde konuşulan pencereleme (windowing) mantığıyla, örneğin 15, 20 ya da 30 saniyelik periyotlarla analiz edilir ve her periyotta kullanıcının gerçekten o kişi olup olmadığı doğrulanır.

Bu zor bir konudur; henüz çok yüksek başarı sağlanabilmiş ve genelleştirilebilmiş değil. Daha çok bankacılık uygulamalarında kullanılıyor. Amaç şudur: Bir açıktan dolayı uygulamaya giriş yapılmış olsa bile sistem kontrolü sürdürür ve kullanım biçimi farklıysa (özellikle klavyedeki yazma hızı ve yazma karakteristiği) "bu telefonun sahibi değilsin" der.

Buradaki temel zorluk: Elinizde telefon sahibinin verisi vardır, ama telefonu yüz ya da bin farklı kişi ele geçirebilir ve onların her birinin kullanım karakteristiğine sahip değilsiniz. Yani diğer kişileri de sisteme öğretip gözetimli (supervised) bir ayrım yapma şansı yoktur. Bu nedenle yarı gözetimli (semi-supervised) ya da gözetimsiz (unsupervised) yöntemler, yani anomali tespitine yönelik yöntemler geliştirmek gerekir.

## 6. Sensör kavramı ve sensör türleri

### 6.1 Sensör neden önemli?

İkinci sunuma geçen hoca, bir akıllı telefonun "akıllı" olmasının en önemli nedenlerinden birinin üzerindeki sensörler olduğunu söyledi. Benzetmesi şuydu: İnsanların hayatla ilgili karar vermesini mümkün kılan şey beş duyu organıdır; bunlar olmasaydı insanlar da hayvanlar da hayatta kalamazdı. Aynı şey çevresel zeka sistemleri, IoT cihazları, sensör ağları ve akıllı telefonlar için geçerlidir; hatta bütün akıllı sistemler için. Akıllı olabilmeleri için çevresel bilgileri algılamaları (sense etmeleri) gerekir; bunun yolu da bugün yüze yakın, belki daha fazla büyüklüğün ölçülebilmesidir.

### 6.2 Sensör tanımı

**Soru (hocadan):** Sensörü nasıl tanımlarsınız? **Cevap (bir öğrenci):** Çevresel değişiklikleri algılayan cihazlar. Hoca cevabı beğendi ve küçük bir ekleme yaptı: Sensör, çevremizde gerçekleşen fiziksel değişimi **çıktı olarak üretebilen** cihazdır. Örnekler:

- Işık sensörü ışığın değişimini çıktı olarak üretir.
- Yakınlık sensörü bir nesnenin hangi uzaklıkta olduğunu ya da yakın, orta, uzak gibi bir mesafe sınıfını söyler.
- Gaz sensörü, renk sensörü, LIDAR, sıcaklık sensörü.

Bu sensörlerin bir kısmı görece büyük, bir kısmı teknolojik gelişmelerle oldukça küçültülmüştür. Telefonların küçülmesinin altında yatan nedenlerden biri de sensörlerin zamanla küçülmesidir; ivmeölçer ve manyetometre gibi sensörler çok küçüktür. Kalp atış sensörleri kalp atış hızını belirleyebilir. Bugün bu tür sensörlerin hemen hepsi akıllı telefonlarda kullanılabiliyor.

### 6.3 Slayttaki sensör türleri

Slayttaki sınıflandırma (ekrandan, 00:50:00): Vision and Imaging, Temperature, Radiation, Proximity, Pressure, Position, Photoelectric, Particle, Motion, Metal, Level, Leak, Humidity, Gas and Chemical, Force, Flow, Flaw, Flame, Electrical, Contact ve Non-Contact sensörler. Yanındaki görselde LM35 (sıcaklık), renk, gaz, alkol, duman, LDR (ışık), termistör, yakınlık, yağmur, PIR, su akış, IR alıcı, ultrasonik, kalp atış, IR (geçirgen ve yansıtıcı tip), dokunma, nem, fototransistör, jiroskop ve toprak nemi sensörleri vardı.

Bir sonraki slaytta 72 maddelik ayrıntılı bir liste vardı (ekrandan, 01:00:00); hoca yaklaşık 70 sensör olduğunu ve bazılarının kendi içinde alt kırılımları bulunduğunu söyledi. Listeden örnek olarak araba sensörlerini (listede 21. sırada) açtı: CAN veriyolundan gelen bilgiler, örneğin motor devri, yakıt seviyesi ve lastik basıncı, her biri ayrı bir sensördür. Otonom araçlardan söz ediliyorsa bu sensörler olmazsa olmazdır.

### 6.4 Telefona takılabilen sensörler

**Soru (hocadan):** Telefonun üzerinde bulunmayan ama kullanılabilme ihtimali olan ya da bir arayüz aracılığıyla ek aparatla kullanılabilen sensörler var mı? Öğrencilerin örnekleri:

- Telefonun şarj girişine takılarak kullanılan termal kameralar (ticari telefonlarda yerleşik olarak bulunmuyor). Hoca bunu iyi bir örnek olarak kabul etti.
- Kameraya takılan balık gözü lensler. Hoca bunun da bir örnek olduğunu ama kastettiği şeyin bu olmadığını söyledi.

Hocanın kastettiği sağlık kitleriydi: Bu sensörlerle örneğin kandaki şeker değeri ölçülebilir ve kişilerin bilgileri uzaktan doktora aktarılarak teşhis konması amaçlanır. Bunlar telefonun arayüzü üzerinden bağlanan sensör kitleriyle mümkün hale geliyor.

### 6.5 Uzaktan sağlık izleme

Hoca, bir doktorun telefona gelen akıllı cihaz uyarılarından şikâyetçi olduğunu aktardı: Hastadan gelen bir uyarıyla teşhis ve tedavi beklendiğini, ama henüz bu noktada olunmadığını söylemiş. Akıllı saatler bugün nefes düzenindeki farklılık, kalp krizi öncesindeki ritim düzensizliği ve oksijen ölçümü gibi anormal durumları tespit edebiliyor; oksijen ölçümü COVID döneminde çok kritikti. Bunlar destek sistemleri olarak çok kullanılıyor ve ek bir cihaz almadan, yalnız giyilebilir bir saatle takip edilebiliyor.

Sonraki adım bu bilgilerin bir araya getirilerek daha kapsamlı tanılar konması. Doktorun "henüz o noktada değiliz" dediği yer burası: Oksijen ölçümü ayrı, kalp ritmi düzensizliği ayrı yapılıyor. Bu bilgileri birlikte kullanan sistemler üretmek için doktorlarla ortak çalışma gerekiyor: Hangi veriler ışığında karar verilebilir? Hoca, uzaktaki bir hastaya hangi sensörlerle hangi tanıların konabileceğinin henüz kapsamlı çalışılmamış, iyi bir araştırma konusu olduğunu söyledi.

### 6.6 Dijitalleşmenin riski ve yedekli sensörler

Hoca dijitalleşmenin yarattığı bir soruna dikkat çekti: Arabalarda yazılımsal sorunlar nedeniyle sistemin kendi kendini yeniden başlatması, bir anda ekranların kararması ve göstergelerdeki bütün değerlerin kaybolması. Elektronik cihazlarda bu tür sorunların olasılığı mekanik cihazlara göre çok daha yüksektir; hocaya göre bu önümüzdeki yılların en büyük problemlerinden biri olacak.

Uçaklarda (aviyonik) ve sensör ağlarında genel çözüm, aynı sensörden en az iki tane yerleştirmek, onlardan alınan verileri birbiriyle doğrulamak ve biri bozulduğunda diğeriyle devam edebilmektir. Hocanın sıklık karşılaştırması: Çok sayıda uçuş incelendiğinde motor arızası onlar mertebesinde görülürken sensör arızası yüzler ya da binler mertebesinde görülür. Ama sensörler yedekli olduğu için bu sorunlar genelde çözülebilir.

## 7. Otonom araçlarda sensörler ve sensör füzyonu

Son yıllarda öne çıkan önemli sensörler LIDAR ve radardır; bunlar otonom araçların ilerlerken etrafındaki engelleri tespit etmesine büyük katkı sağlar.

**Soru (hocadan):** Bir otonom araçta sürüş açısından olmazsa olmaz sensörler hangileri? Öğrencilerin cevapları ve hocanın onayları:

- Radar ve LIDAR.
- Kameralar (görsel tabanlı).
- Ultrasonik sensörler: özellikle yakın mesafede, park ederken.
- GPS.

**Soru (hocadan):** LIDAR varken neden görüntü kullanıyoruz, ya da görüntü varken neden LIDAR? Öğrencilerin cevapları:

- LIDAR üç boyutlu haritalama yapar.
- Derinlik bilgisi gerekir. Hoca bunu bir örnekle açtı: Bir trafik tabelasının ne kadar yakında olduğunu kameradan anlamak zordur, çünkü küçük ve büyük tabelalar vardır ve tabelanın gerçek boyutu bilinmez. Mesafeyi ölçmek için böyle bir sensör gerekir.
- Kameranın sağlayıp LIDAR'ın sağlamadığı bilgi: renk ve doku.

Hocanın bağladığı nokta: LIDAR nesneyi tespit eder ve mesafe bilgisini verir. Nesnenin **ne olduğu** bilgisini (hayvan mı, insan mı, hareketli bir nesne mi, yaşlı biri mi, araba mı, motosiklet mi) ise kamerada yapılan görüntü analiziyle çıkarırız. İki sensör birbiriyle iş birliği içinde sonuç üretir.

Hoca bunu ilerideki aktivite tanıma konusuna bağladı: Yapılacak işlerde tek bir sensör yeterli olmayabilir. Mümkün olduğunca az sensörle iş çözülmek istenir, ama bazen birden fazla sensör gerekir. Bazen de bir sensörün maliyeti çok yüksektir (kamera, GPS); onun yerine birden fazla düşük maliyetli sensör kullanılır. Örneğin kişinin hareketlerini takip ederken eskiden birçok çalışmada GPS kullanılıyordu. Sonra araştırmalar, GPS'in maliyeti nedeniyle ivmeölçer, manyetometre ve jiroskop kullanılarak GPS'in tespit ettiği bilginin büyük kısmının daha az maliyetle elde edilebildiğini gösterdi. GPS yalnız gerekli koşullarda, kişinin araç değiştirdiği, otobüse bindiği, yürüdüğü, bisiklete bindiği anlarda hareket değişimini tespit etmek için kullanılabilir. Derste aktarılan bir çalışmada, GPS kullanmadan yalnız ivmeölçer, manyetometre ve jiroskopla kişinin hangi ulaşım aracında olduğunun %90'ın üzerinde başarıyla tespit edilebildiği söylendi.

> **Hocanın vurgusu:** Topladığınız verinin hangi maliyetle toplandığı ve sensörün kendi maliyeti belirleyicidir. Mümkün olduğunca düşük maliyetli ve düşük enerji harcayan sensörler kullanmakta fayda var.

## 8. Akıllı telefon sensörleri

Aradan sonra telefon üzerindeki sensörler tek tek ele alındı. Hoca, bu konudan sonra sensörlerden toplanan verilerin nasıl işlendiğini ve özniteliklerin nasıl çıkarıldığını konuşacaklarını söyledi.

### 8.1 Yakınlık sensörü (proximity)

Yakınlık sensörü telefonun bir nesneye olan uzaklığı hakkında bilgi verir. Telefonda temel görevi telefonun kulağa yaklaştırıldığını anlayıp ekranı kapatmaktır. Ekranı kapatmanın iki amacı vardır:

- Enerji tasarrufu.
- Yanlışlıkla bir tuşa basılmasının engellenmesi.

Slayttaki açıklamaya göre sensör, insan gözünün göremediği kızılötesi bir ışın gönderir; bu ışın yakındaki bir nesneden yansır ve IR dedektörü tarafından algılanır (ekrandan, 01:20:00).

**Soru (hocadan):** Proximity sensörü başka nerede kullanılıyor? **Cevap (bir öğrenci):** Arabaların park sensörleri de temelde aynı işi yapıyor, ama menzili daha uzun. Hoca düzeltti: Arabalarda kullanılan park sensörleri ultrasonik sensörlerdir; nedeni daha hassas ve daha uzun mesafede ölçüm yapabilmeleridir. Genelde ön ve arkada, köşe noktalara olmak üzere dört noktaya yerleştirilir. Öğrencinin söylediğine yakın olan sensör pasif kızılötesi (Passive Infrared, PIR) sensördür: Binalarda, apartman merdiven boşluklarında hareket olup olmadığını anlayıp ışıkları yakmak için kullanılır. Aktif ve pasif türleri vardır; pasif olanı daha çok kullanılır, aktif olanı daha maliyetlidir.

**Soru (hocadan):** Yakınlık sensörü değer olarak ne üretir? Hoca cevabı kendisi verdi: Sensörün santimetre cinsinden mesafe söyleme yeteneği olabilir, ama telefonlarda genellikle "yakın" ve "uzak" biçiminde ayrık (discrete) veri üretir; sürekli (continuous) bir mesafe değeri üretmez. Her ikisi de mümkündür. Kullanılan teknoloji kızılötesidir.

### 8.2 Işık sensörü (light sensor)

Işık sensörü telefonlarda sık kullanılır; her telefonda olmasa da çoğunda vardır. Ortam ışığını algılar ve buna göre ekran parlaklığını belirler: ortam aydınlıkken parlaklığı artırır, karanlıkta azaltır. Basit ama kritik bir sensördür, çünkü hem göz ve okuma konforunu iyileştirir hem de boşuna enerji tüketimini önler. Slayttaki ilginç bilgi: Üst düzey bazı Samsung Galaxy telefonlar beyaz, kırmızı, yeşil ve mavi ışığı ayrı ayrı ölçebilen gelişmiş bir ışık sensörü kullanır (ekrandan, 01:20:00).

**Soru (hocadan):** Işık sensörünün birimi nedir? **Cevap (bir öğrenci):** Lümen ya da lüks. Hoca "lüks ve lümen" diyerek onayladı.

> **Ek bilgi (derste anlatılmadı):** Lümen bir kaynaktan çıkan toplam ışık akısının, lüks ise bir yüzeye düşen aydınlık düzeyinin (lümen/m²) birimidir. Telefon ortam ışığı sensörleri değeri büyük olasılıkla lüks cinsinden verir.

### 8.3 Barometre

Barometre bir dönem özellikle Android telefonlarda yoğun olarak vardı, sonra çoğu üretici kullanmayı bıraktı. Telefonda yerleşik olarak bulunan bir sensördür ve atmosfer basıncını ölçer. Slayttaki açıklama: Üst düzey telefonlarda bulunan barometrenin ölçtüğü veri, cihazın deniz seviyesinden ne kadar yüksekte olduğunu belirlemek için kullanılır ve bu da GPS doğruluğunu artırır (ekrandan, 01:25:00).

**Soru (hocadan):** Barometre telefonda ne işe yarar? Öğrencilerin cevapları:

- Konumu daha kesin belirlemek için kullanıldığı bir çalışmadan söz edildi.
- Dronelarda GPS'e güvenilemediği, sapıttığı durumlarda (örneğin GPS'ten saçma bir yükseklik verisi geldiğinde) yüksekliği barometreyle doğruluyorlar; özellikle insansız hava araçlarında sinyal karıştırma sık oluyor.

Hoca ikinci cevabın yüzde yüz doğru olduğunu, dronelarda sinyal karıştırma ve hava şartlarından kaynaklı sinyal bozulmaları nedeniyle barometrenin çok kritik olduğunu söyledi. Telefonlarda ise asıl kullanım kapalı alan konumlandırmadır (indoor localization): Kişinin bina içinde hangi katta olduğunu ya da yukarı-aşağı hareket ettiğini anlamak için basınca bakılır. Yatay hareketler başka yollarla tespit edilebilirken dikey hareketler daha zordur; sağlık uygulamaları merdiven çıkmayı adım sekansından göstermeye çalışsa da barometre bunda daha belirleyicidir. Ama insanlar telefonla çok yükseklik değiştirmediği için, maliyet ve yer nedeniyle bu sensör zamanla telefonlarda devre dışı kaldı.

Hocanın ticari kullanım örneği: Alışveriş merkezlerinde kişilerin hareketliliğini takip etmek. İlk örneklerden biri, havanın nemli olması nedeniyle insanların sürekli kapalı alanlarda bulunduğu bir ülkede yapılmış: Bir firma, birlikte hareket eden beş kişilik bir öğrenci grubunu tespit ettiğinde onlara "üç pizza alana iki pizza bedava" gibi bir kampanya mesajı gönderiyor. Yani grupların birlikte hareketinden yola çıkılarak alışveriş merkezi içindeki konumlarına ve rotalarına göre yönlendirme yapılıyor. Barometrede katlar arasındaki değişim rahatlıkla görülebildiği için "üçüncü katta indirim var" gibi mesajlar verilebiliyordu.

Barometrenin birimi bar ya da pascal cinsindendir.

### 8.4 Manyetometre

Manyetometre çok basit ama çok etkili bir sensördür. Slayttaki açıklama: Dijital pusula genelde manyetometreye dayanır ve telefona Dünya'nın manyetik alanına göre basit bir yönelim bilgisi verir; böylece telefon kuzeyin nerede olduğunu bilir ve haritaları fiziksel yönelime göre döndürebilir (ekrandan, 01:30:00).

Hoca bunun ötesinde manyetometrenin hareket tespitinde ivmeölçer ve jiroskopun çok önemli bir destekçisi olduğunu vurguladı: Çıkarıldığında mutlaka bir başarı düşüşü yaşanır.

**Soru (hocadan):** Manyetometrenin birimi nedir? Bir öğrenci açı (derece) önerdi; hoca bunun jiroskop için düşünülebileceğini söyledi. Doğru cevap **tesla**dır; telefonlarda küçük etkileşimler ölçüldüğü için genelde **mikrotesla** olarak geçer.

**Soru (hocadan):** Manyetometre aslında neyi ölçer; kuzeye gitmiyorsak bulunduğumuz yerde değerini ne belirler? Öğrencilerin cevapları: gerçek kuzeye göre sapma, manyetik alan, Dünya'nın çevresindeki manyetik alan. Hoca fiziksel olarak bulunulan alanda neyin etkili olduğunu sordu ve bir öğrencinin cevabını onayladı: **metal yoğunluğu**.

Örneğin metroyla seyahat ediliyorsa oradaki metal yoğunluğu yüksek olduğu için manyetometre farklı bir değer üretir. Bu yüzden manyetometre, kişinin hangi araçla seyahat ettiğine dair bilgiye çok önemli bir katkı sağlar. Öte yandan taşınan anahtarların ve metal eşyaların fazlalığı bilgiyi kirleten gürültü (noise) oluşturabilir. Sonuç olarak manyetometre hem kutba göre konum ve yön bulmaya yardım eder hem de ortamdaki metal yoğunluğundan çıkarım yapmayı sağlar; birçok kaynakta hareket (motion) sensörleri arasında gösterilir.

### 8.5 İvmeölçer

Slayttaki açıklama (ekrandan, 01:35:00): İvmeölçerler (gravity sensors) ivmeyi, yani hızın değişim oranını ölçen cihazlardır; akıllı telefonlarda yönelim değişikliklerini algılayıp ekranın dönmesini sağlarlar, yani telefonun yukarıyı aşağıdan ayırt etmesine yardım ederler. Bütün ivmeölçerlerin iki temel parçası vardır:

- İvmesi ölçülecek nesneye bağlı bir gövde (housing).
- Gövdeye bağlı olduğu halde hareket edebilen bir kütle.

Slayttaki örnek: Bir yay ve ağır bir top düşünün. Gövde yukarı hareket ettirildiğinde top geride kalır ve yayı gerer; yayın ne kadar gerildiği ölçülürse yerçekimi kuvveti hesaplanabilir. Hoca, slayttaki çizimde kapasitif yapının ve hareket sırasında kütlenin ölçümü nasıl etkilediğinin gösterildiğini söyledi.

İvmeölçer genelde 3 eksenlidir (X, Y, Z); tek eksenli olanı da vardır. Teknik olarak **lineer ivmeölçer** yerçekiminden bağımsız değerler üretir. Lineer olmayan, varsayılan bir ivmeölçer ise ivmeyi yerçekimiyle birlikte verir. İvmeölçerin birimi m/s²'dir; derece cinsinden değer üretmez (derece ya da açısal değer jiroskopla ilgilidir).

#### Kalibrasyon sorusu

**Soru (hocadan):** Bir telefondaki ivmeölçerin doğru çalıştığından nasıl emin olursunuz? Bir öğrenci telefonu düz bir zemine koyup, küçük oynamaları taban değer (bias) olarak kabul edip, sonra belli bir açıyla çevirip değerlere bakmayı önerdi. Hoca önce ivmeölçer değerinin derece cinsinden olmadığını hatırlattı, sonra soruyu daralttı: Telefon düz ve yere paralel bir zemine konduğunda X, Y, Z eksenlerinde ne okumayı beklersiniz?

Bir öğrenci, dururken ivme beklenmeyeceği için hepsinin sıfır olmasını önerdi. Hoca "yerçekimini hesaba kattınız mı?" diye sordu. Doğru cevap: Bir eksen yerçekimini gösterecek, yani **9,81 m/s² civarında** bir değer okunacak; diğer eksenler sıfır civarında olacak. Değerler tam olarak bu sayılar olmaz, ama etrafında olmalıdır. Hocanın deneyimi: Bir telefonla çalışırken telefon masaya konduğunda 8,8 civarında bir değer görülmüş; bu, sensörün kalibrasyonunda bir sorun olduğunu gösteriyordu.

#### Serbest düşüş sorusu

**Soru (hocadan):** Normal çalışan, yerçekimini de içeren değer döndüren bir ivmeölçeri olan telefon 10. kattan aşağı atılıyor (sürtünme ihmal ediliyor). Telefonun gösterdiği ivme nedir?

Öğrencilerin cevapları: Bir öğrenci serbest düşüşte ivmenin sabit kalıp yerçekimi ivmesine eşit olacağını, yani düz düşüyorsa bir eksenin 9,8 göstereceğini söyledi; diğer öğrenciler de aynı fikirdeydi.

**Cevap (hoca):** Bu cevap doğru değil. Telefon düşerken bütün eksenler **sıfır** gösterir. Telefon masada hareketsizken 9,81 gösterir, çünkü masa telefona yerçekimine karşı bir kuvvet uygular. Telefon yerçekimiyle birlikte hareket ederken, yani serbest düşüş (free fall) yaparken, ölçülen değer sıfır olur. Burada sözü edilen, dışarıdan bakan bir gözlemcinin hesapladığı ivme değil, telefonun gösterdiği değerdir.

Öğrencilerin cevabı ne zaman doğru olurdu? Lineer ivmeölçerin değerlerine bakılsaydı. Lineer ivmeölçer uygulanan kuvveti her zaman yerçekimsiz olarak verir: masada sıfır, düşerken 9,81 gösterir. Ama birçok ivmeölçer uygulamasında ve telefonun varsayılan ivmeölçerinde değerler yerçekimi ivmesi katılarak gösterilir. Masadaki telefonun 9,81 göstermesinin nedeni budur.

Özetle:

| Durum | Varsayılan ivmeölçer | Lineer ivmeölçer |
|---|---|---|
| Masada hareketsiz | Bir eksende yaklaşık 9,81, diğerleri yaklaşık 0 | Bütün eksenler yaklaşık 0 |
| Serbest düşüş | Bütün eksenler yaklaşık 0 | Düşüş yönünde yaklaşık 9,81 |

> **Hocanın vurgusu:** Gösterim biçimleri farklıdır ve sensör kullanılırken hangisinin kullanıldığı bilinmelidir; aksi halde yanlış sonuç çıkarılır.

> **Ek bilgi (derste anlatılmadı):** İvmeölçer kütle ile gövde arasındaki göreli kuvveti ölçtüğü için "özgül kuvvet" (proper acceleration) okur. Serbest düşüşte kütle ve gövde aynı ivmeyle düştüğü için yay gerilmez ve okuma sıfırdır; masada ise masanın tepki kuvveti nedeniyle 1 g okunur. Bu yüzden telefonlarda düşme tespiti genelde ivme büyüklüğünün kısa süre sıfıra yaklaşmasına bakılarak yapılır.

### 8.6 Jiroskop

Jiroskop, belirli bir eksen etrafında hangi hızla dönme hareketi gerçekleştiğini ölçen sensördür. Bilgiyi radyan bölü saniye (rad/s) cinsinden verir. Hareket tespitinde kullanılan temel sensörlerden biridir.

### 8.7 Termometre ve nem ölçer

Telefonlarda nem ölçer artık pek yoktur. Sıcaklık sensörü de ortam sıcaklığından çok cihazın iç aksamındaki sıcaklığı ölçmek için vardır. Bir öğrencinin eklediği gibi bataryanın sıcaklığını izlemek çok önemlidir; hoca bunun birkaç kötü deneyimden sonra devreye alındığını söyledi.

### 8.8 Biyometrik ve çevresel sensörler

Biyometrik tarafta parmak izi okuyucu vardır. Telefon dışındaki IoT uygulamalarında hava kalitesi, havadaki nem, oksijen ve karbondioksit seviyesi ölçümleri önem kazandı. Çalışma ortamlarında ölçülen değerlere göre havalandırmayı çalıştırmak ve içeri temiz hava basmak bu sistemlerin olmazsa olmazıdır. Hoca, şehirde yaşayan insanların önemli bir bölümünün hava kirliliği nedeniyle akciğer sorunları yaşadığını gösteren sağlık araştırmalarına değindi; bu yüzden daha fazla ölçüm yapılması ve buna yönelik sistemler geliştirilmesi kritik. Slaytta bir hava nemi sensörü görseli vardı (ekrandan, 01:40:00).

### 8.9 Pedometre ve kalp atış hızı ölçümü

Pedometre (adım ölçer) bugün telefonlarda, önceki fiziksel sensörlerin verileriyle hesaplanarak sanal olarak elde edilebiliyor; ayrı bir cihaz olarak da vardır. Eskisi kadar kullanılmıyor, çünkü akıllı saatler adım ölçer olarak bu işi üstlendi.

**Soru (hocadan):** Telefonlar kalp atış hızını kalp atış sensörü dışında hangi teknikle ölçüyor? Hoca cevabı verdi: Parmak kameraya konuyor ve uygulama parmaktaki değişimden kalp atış hızını çıkarıyor. Bir öğrenci bunu slayttaki Samsung telefonda gördüğünü, sonra ortadan kalktığını söyledi; slaytta kamera yanında kalp atış sensörü bulunan bir telefon görseli vardı (ekrandan, 01:45:00). Hoca bu ölçümün belirli bir fikir verdiğini ama çok hassas olmasının beklenmediğini söyledi. Bir başka öğrenci bu tür ölçümün akıllı saat ve bilekliklerin neredeyse hepsinde olduğunu, bazı yeni telefonlarda da hâlâ bulunduğunu ekledi.

Hoca bunun bir pazarlama stratejisi olduğunu açıkladı: Bazı telefonlara varsayılan sensörlerin dışında özel bir sensör eklenerek "akıllı saatiniz yoksa kalp atışınızı telefonla kontrol edin" denir ve bu amaca yönelik bir segment telefon yaratılıp satışı sağlanır. Sağlıkla ilgili ölçümler büyük ölçüde akıllı saatlere geçmiş durumda.

### 8.10 Radyasyon sensörü

Radyasyon sensörü özellikle nükleer santrallerin çevresinde, röntgen ve diş röntgeni gibi tıbbi cihazların yaydığı radyasyonun ölçülmesinde kullanılır (slaytta bir UV radyometre görseli vardı, ekrandan 01:50:00).

**Soru (hocadan):** Uçak yolculuklarında da radyasyona maruz kalıyoruz; bunun nedeni nedir? Öğrencilerden uçuş radarıyla iletişim ve atmosfer basıncını dengeleme sistemleri gibi tahminler geldi. Hoca cevabın çok basit olduğunu söyledi ve bir öğrencinin cevabını onayladı: **güneş ışınlarından gelen radyasyon**. Atmosferin üst katmanlarına çıkıldıkça bu ışınlara daha fazla maruz kalınır; bir koruyucu kalkan olsa da bu etki vardır. Hoca bu yüzden gece uçuşlarının daha az radyasyona maruz kalınan uçuşlar olduğunu söyledi.

**Soru:** O zaman pilotlar ve kabin görevlileri nasıl etkileniyor? **Cevap:** Hoca bunun çok büyük bir miktar olmadığını, normal çalışan bir vücudun bunu büyük ölçüde atabildiğini, ama sık uçanlarda risk olasılığının daha yüksek olduğunun söylenebileceğini, bu konuda uzman olmadığını belirtti.

> **Ders sonrası not:** Hoca uçuşlardaki radyasyonun tamamen güneş ışınlarından geldiğini ve gece uçuşlarının daha az radyasyon içerdiğini söyledi. Uçuş yüksekliğindeki dozun büyük kısmı büyük olasılıkla galaksi kaynaklı kozmik ışınlardan gelir; Güneş'in katkısı özellikle güneş patlamalarında belirginleşir. Bu yüzden gece ve gündüz uçuşları arasındaki doz farkı büyük olasılıkla sanıldığı kadar büyük değildir; dozu daha çok uçuş yüksekliği, enlem ve süre belirler.

### 8.11 Mikrofon ve kamera

Mikrofon ve kamera bizim için çok değerli iki sensördür; biri göz, biri kulak gibi düşünülebilir (ekrandan, 01:50:00). Ortamdan toplanan bu verilerle çok iş yapılır, ama ikisi de gizlilik (privacy) ve güvenlik riskleri taşır: Her istenen görüntü kullanılamaz, her ortamdan ses toplanamaz. Ayrıca bu bilgiler manipüle edilebilir. Bu yüzden sensör verisinin manipüle edilebilirliği ve bunun nasıl önleneceği üzerine çok çalışma var; örneğin verinin hash değerinin çıkarılması gibi çözümler. Her çözüme karşı bir saldırı tekniği de geliştiriliyor.

Hoca, önceki bir derste konuşulan bir konuyu hatırlattı: Bazı zararlı yazılımlar sandbox ortamında kendini gizler, normal bir telefonda ise açığa çıkarır. Araştırmacılar da sandbox'ı normal bir telefon gibi davrandırmaya çalışıyor. Bunun için ivmeölçer ve jiroskop gibi sensörlerin değerlerini de taklit edebilmek gerekiyor; yani yalnız görüntü değil, sensör verisi de manipüle edilebilir ve taklit edilebilir olmalı.

Hocanın öngörüsü: Sensör değerlerinin manipüle edilerek yanlış kararlara yol açılması, önümüzdeki on yılların saldırı teknikleri arasına girecek. Hedef uçak, otonom araç ya da fabrika gibi büyük sistemler olabilir; örneğin yanlış verilerle yangın alarmı üretilip kaynakların boşa tüketilmesi. Bu, kaynağı sürekli taleple meşgul edip kullanılamaz hale getiren DDoS saldırılarının mantığına benzer; burada sensör değerleri değiştirilerek karşı tarafa olmayan bir durum senaryosu üretilir.

## 9. Donanımsal, yazılımsal ve sanal sensörler

### 9.1 Hardware ve software sensör

Enerji grafiğinde orientation sensörünün tüketiminin yüksek çıkması üzerine (bkz. 10. bölüm) hoca, bu sensörün eskiden donanım sensörü olarak kullanıldığını, şimdi yazılım sensörü olduğunu söyledi ve hardware ile software sensörün ne olduğunu sordu.

**Cevap (bir öğrenci):** Hardware sensör fiziksel olarak telefona eklenen donanımsal bir parçadır. Software sensör ise örneğin oyunda ekranın yan döndüğünü işletim sisteminin fiziksel bir sensör olmadan anlaması gibidir.

Hoca örneğin doğru yerden başladığını ama ifadenin düzeltilmesi gerektiğini söyledi:

- **Hardware sensör:** Donanımsal bir yapısı vardır.
- **Software sensör:** Donanımsal sensörlerin değerlerini kullanarak çıktı üreten yazılımsal sensördür. Örneğin orientation sensörü ivmeölçer, manyetik alan ve jiroskop verisini kullanır.

**Soru:** O zaman şimdiye kadar işlenen sensörlerin hepsi fiziksel mi? Software sensörler bir tür algoritma mı; örneğin yüz tanıma bir algoritma ama bir işlev yerine getiriyor? **Cevap:** Hoca bunun tam olarak öyle olmadığını söyleyip örneklerle açıkladı:

- İvmeölçer fiziksel donanımından aldığı değerlerle gerçekleşen hareketin değerini üretir. Şimdiye kadar hep yerçekimini de hesaba katan genel ivmeölçerden söz edildi.
- **Lineer ivmeölçer** donanımsal olarak bir cihazda bulunabilir ve yalnız eksenlerdeki fiziksel hareket değişimini ölçebilir. Ya da genel ivmeölçerin değerinden yerçekimini yazılımla çıkararak değer üretebilir; bu çıkarma işini yazılımla yapan sensör bir software sensördür. Böyle bir sensör serbest düşüşte 9,81, masadaki telefonda bütün eksenlerde sıfır gösterir.
- **Pedometre** bir yazılımsal sensördür: İvmeölçer, jiroskop ve manyetometreden gelen veriyi kullanır ve kaç adım atıldığını söyler. Adım sayısını birebir ölçen bir sensör değildir; diğer sensörlerden gelen bilgiyi alıp bir hesaplamayla değer üretir.
- **Orientation sensörü** de hareket sensörlerinden bilgiyi alıp telefonun dikey mi yatay mı olduğunu yazılımsal olarak söyler. Eskiden bunun için ayrı bir donanım sensörü vardı.

Android'deki sensörlerin önemli bir kısmı software sensördür. Diğer sensörlerden aldığı bilgiyle iş yapabilen bir sensör için ayrı bir donanım konmaz; örneğin bir ivmeölçer varken ikinci bir ivmeölçer eklenmez, veri yazılımla çıkarılıp temizlenerek verilir. Bu yerden de kazanç sağlar.

### 9.2 Sanal sensör (virtual sensor)

**Soru (hocadan):** Hardware ve software sensörün yanında bir de sanal sensör kavramı var. Buna ne örnek verirsiniz? Hoca kendisi örneklendirdi:

- Yüz tanıma yaparken kişinin duygu durumuyla ilgili bir değer (mutlu, üzgün, kızgın, nötr) üreten bir sensör kullanılmak istense, bu bir sanal sensör olurdu; kişinin yüz bilgileri kullanılarak bu bilgi üretilmiş olurdu.
- Hava durumunun yağmurlu, karlı ya da parçalı bulutlu olduğunu söyleyen bir sensör yoktur. Sıcaklık, nem, rüzgar, basınç ve bulut durumu gibi fiziksel ölçümler birlikte yoğrularak bu bilgi ortaya çıkar. Bu tür sensörler sanal sensör olarak geçer.

Sanal sensör, sensör bilgileri kullanılarak yeni bir bilgi üretme biçimidir ve birçok uygulamada farkında olmadan kullanılıyor.

### 9.3 Sinyal gücü (RSSI) sensör verisi olarak

**Soru (hocadan):** Burada çok konuşmadığımız, sensör verisi olarak kullanılabilecek başka neler var? Doğrudan fiziksel bir durumu algılamayan ama aldığı bilgi karar vermeyi destekleyen veriler düşünülmeli. Hocanın örneği Wi-Fi sinyalleri ve baz istasyonundan gelen sinyalin gücüydü: RSSI (Received Signal Strength Indicator).

**Soru (hocadan):** RSSI bilgisini nasıl kullanırsınız? **Cevap (öğrenciler):** Mesafe tahmini için; kullanıcıya baz istasyonuna göre göreceli konum bilgisi vermek için. Hoca bunları onayladı ve daha önce konuşulan bir sağlık konusunu hatırlattı: Baz istasyonu uzaktaysa telefonun çıkış gücü yükselir ve kullanıcı konuşma sırasında daha fazla radyasyona maruz kalır. Bu yüzden kullanıcıya bulunduğu bölgenin konuşma için uygun olup olmadığı bilgisi verilebilir, hatta bu bilgi haritalanabilir.

**Soru (hocadan):** Amatör denizciler ya da yelkenciler için RSSI ya da çıkış gücü nasıl kullanılabilir? Bir öğrenci farklı bir örnek verdi: Afet uyarı mesajları, telefonda GPS olmasa bile baz istasyonunun konumu bilindiği için o bölgedeki telefonlara gönderilebiliyor. Hoca bunu güzel bir katkı olarak kabul etti ve kendi örneğini açıkladı: Denizde baz istasyonu olmadığı için bazı bölgelerde telefon çekmez (kör noktalar). Uydu telefonu olmayan, günlük tekne gezisi yapan biri acil bir durumda telefon ihtiyacı duyabilir. Telefon sinyallerinden bir harita çıkarılabilirse yelkencilere ve tekne sahiplerine hangi koylarda telefonun çektiği, hangisinde daha az çektiği bilgisi verilebilir; bu birçok kişinin hayatını kurtarabilir.

Bir öğrenci, operatörlerin kapsama haritalarının kesinlikle olduğunu ama ticari oldukları için paylaşılmadığını söyledi. Hoca katıldı: Buradaki amaç ticari olmayan, çok yüksek doğrulukta olmasa da genel fikir veren bir harita. Bu, ileride konuşulacak **crowdsourcing / crowdsensing** konusuna bağlanır: Çok sayıda kişiden bu bilgi toplanırsa harita kendiliğinden, ayrı bir çaba harcamadan oluşturulabilir.

## 10. Enerji tüketimi

### 10.1 Sensörlerin enerji tüketimi

İlk grafik (ekrandan, 02:00:00), dört senaryoda (Stationary Indoor, Moving Indoor, Stationary Outdoor, Moving Outdoor) ivmeölçer, manyetik alan, yakınlık, ortam ışığı, orientation ve GPS sensörlerinin güç tüketimi payını yüzde olarak gösteriyordu. Karedeki çubuklardan okunan yaklaşık değerler:

- GPS (turuncu): Stationary Indoor yaklaşık %45, Moving Indoor yaklaşık %46, Stationary Outdoor yaklaşık %51, Moving Outdoor yaklaşık %53.
- Manyetik alan: dört senaryoda yaklaşık %12-13.
- Orientation: durağan iç mekânda yaklaşık %7, hareketli iç mekânda yaklaşık %13, dış mekânda yaklaşık %9-12.
- İvmeölçer, yakınlık ve ortam ışığı: yaklaşık %6-8.

Hocanın yorumu: Bariz enerji tüketimi GPS tarafındadır. Temel hareket sensörleri arasında manyetik alan ölçen manyetometre biraz daha yüksek değer üretir; bu özellikle hareket halinde, hem iç hem dış mekânda biraz artar. Orientation sensörünün tüketimi de belirgindir, çünkü diğer sensörlerden gelen veriyi işler.

### 10.2 Telefonun genel güç tüketimi

İkinci slayttaki iki grafik (ekrandan, 02:10:00):

- **Figure 2, askıda (suspended) durum:** Toplam güç 68,6 mW. En büyük pay GSM'dir (yaklaşık 30 mW); ardından CPU (yaklaşık 12-13 mW), grafik (yaklaşık 8-9 mW), Wi-Fi (yaklaşık 7 mW) gelir.
- **Figure 3, arka ışık kapalı boşta (idle) durum:** Toplam güç 268,8 mW. En büyük pay grafiktir (yaklaşık 83 mW); ardından GSM (yaklaşık 58 mW), LCD (yaklaşık 48 mW), CPU (yaklaşık 37 mW) ve ses (yaklaşık 28 mW) gelir.

Hoca iki grafiğin ölçeklerinin farklı olduğuna dikkat çekti; GSM her iki durumda da üst sıralardadır. İki durumun toplam güçleri arasındaki oran $268{,}8 / 68{,}6 \approx 3{,}9$'dur (python ile hesaplandı).

Telefonun genel enerji tüketimini oluşturan başlıca kalemler:

- GPS (bu deneyde dikkate alınmamış).
- Ekran parlaklığı. Hoca bunun çok önemli olduğunu vurguladı.
- Haberleşme (GSM ya da Wi-Fi). GSM belirgin biçimde daha fazla enerji harcar. Bu yüzden telefon işletim sistemleri uzun yıllardır daha önce bağlanılan bir Wi-Fi bulunduğunda otomatik olarak ona geçer.

### 10.3 Wi-Fi taramasını enerji için yönetmek

**Soru (hocadan):** Wi-Fi'ye otomatik geçişin açık olması, telefonun sürekli sinyal araması demektir. Bunu siz yönetseydiniz daha az enerji tüketmek için nasıl yönetirdiniz?

**Cevap (bir öğrenci):** Kullanım alışkanlıklarına göre. Kişinin evde ya da işte bir Wi-Fi'si varsa ve hafta içi belirli saatlerde (örneğin akşam 10'da) o noktada olacağı biliniyorsa o saatlerde daha sık aranır; zaten bağlıysa aramaya gerek yoktur. Wi-Fi olmayan bir yerde olacağı düşünülen saatlerde daha seyrek aranır.

Hoca bunu güzel bir anlatım olarak değerlendirdi ve dinamik taramanın birçok alanda kullanılan bir fikir olduğunu söyledi; CPU tarafında da voltaj ve frekans ölçekleme (voltage scaling, frequency scaling) adaptif olarak yapılır. Wi-Fi her saniyede, her 5 ya da 10 saniyede bir sorgulanabilir, ama her sorgu enerji tüketimi demektir. Sorgulama adaptif hale getirilir ve kullanıcının Wi-Fi'yi hangi saatlerde, nerede kullandığı bilgisi katılırsa sıklık bazen dakikada bir, bazen beş dakikada bir olabilir; böylece ciddi enerji kazancı sağlanır.

> **Hocanın vurgusu:** Telefonla ilgili birçok çözüm adaptif yaklaşımdan geçer. Standart, periyodik işlerle bu verimi sağlamak pek mümkün değildir.

### 10.4 Ekran parlaklığı ve ekran tipi

Slayttaki grafik (ekrandan, 02:15:00), ekran arka ışığının gücünü parlaklık düzeyine göre gösteriyordu (Figure 4). Yatay eksen 0-255 arası parlaklık düzeyi, dikey eksen mW cinsinden güçtür. Güç, düşük düzeylerde yavaş ve yaklaşık doğrusal artarken 100 civarından sonra hızla yükselir; en yüksek düzeyde yaklaşık 410 mW'a ulaşır. Hoca bunu "orta seviyeye kadar daha lineer, sonra daha dramatik, kuadratik bir artış" diye özetledi.

**Soru (hocadan):** Telefonda kullanılan ekranın tipi enerji tüketiminde önemli mi; mantık olarak neyi tercih etmek daha uygun olur?

- Bir öğrenci yüksek yenileme hızlı ekranların daha fazla güç kullandığını söyledi. Hoca bunun doğru olduğunu ekledi; son dönemde bazı telefonlar yenileme frekansını dinamik yapıyor: Kullanılırken yüksek, kullanılmazken düşük yenileme hızına geçilerek ciddi tasarruf ve daha uzun pil ömrü sağlanıyor.
- Bir başka öğrenci, tam ekran video izlerken siyah bölgelerin siyah ışıkla aydınlatılmak yerine o bölgedeki piksellerin kapatılabileceğini söyledi. Hoca "bravo, gelmek istediğim nokta buydu" dedi.

Bu, her piksel için ayrı diyot kullanan OLED gibi teknolojilerdir: Arka planda ortak bir aydınlatma yerine her diyot tek tek yakılıp söndürülür. Siyah bölgedeki diyot yakılmadan kullanılır; hem daha kaliteli siyah elde edilir hem de ekranın pil tüketimi düşer. Öğrencinin eklediği gibi, siyah için hiçbir şey yanmadığından güçlü bir kontrast oluşur. Dezavantajları da vardır: Bir pikselin bozulması görüntüyü olumsuz etkiler, her pikselin tek tek kontrolü daha karmaşık ve maliyetli bir yapı gerektirir. Hocaya göre maliyet hâlâ yüksek olduğu için çok yaygın değil; işletim sistemlerinin ve uygulamaların koyu (dark) temalarını verimli kılan da bu yapıdır.

### 10.5 Farklı kullanım senaryoları

Hoca slaytlardaki farklı senaryoları kısaca gösterdi (bu grafiklerin çoğu kareye girmedi):

- Video oynatmada arka ışık parlaklığı arttıkça enerji tüketimi belirgin biçimde artar; hoca %100 parlaklık ile %67 arasındaki farkın çok büyük olduğunu söyledi. <!-- BELİRSİZ: Bu figürün sayısal değerleri kareye girmedi. -->
- SMS gönderirken güç dağılımı (ekrandan, 02:20:00; Figure 10, toplam güç arka ışık hariç 302,2 mW).
- Telefon görüşmesi sırasında GSM şebekesi üzerinden haberleşmenin tüketimi; hocaya göre görüşme toplamda video izlemeden daha fazla enerji tüketiyor.
- E-posta senaryosu (ekrandan, 02:20:00; Figure 12, toplam güç arka ışık hariç GPRS üzerinden 610,0 mW, Wi-Fi üzerinden 432,4 mW). Bu da GSM/GPRS üzerinden haberleşmenin Wi-Fi'ye göre daha pahalı olduğunu gösterir.

### 10.6 Günlük enerji kullanımı

Son tablo (ekrandan, 02:20:00) beş kullanım senaryosunda bileşenlerin toplam güçteki yüzde payını ve pil ömrünü veriyordu:

| Senaryo | GSM | CPU | RAM | Graphics | LCD | Backlight | Rest | Pil ömrü (saat) |
|---|---|---|---|---|---|---|---|---|
| Suspend | 45 | 19 | 4 | 13 | 1 | 0 | 19 | 49 |
| Casual | 47 | 16 | 4 | 12 | 2 | 3 | 16 | 40 |
| Regular | 44 | 14 | 4 | 14 | 4 | 7 | 13 | 27 |
| Business | 51 | 11 | 3 | 11 | 4 | 11 | 10 | 21 |
| PMD | 31 | 19 | 5 | 17 | 6 | 6 | 14 | 29 |

Satır toplamları yuvarlama nedeniyle 98-101 arasındadır (python ile kontrol edildi). Hocanın yorumu: GSM kullanımları senaryolar arasında birbirine yakın, CPU kullanımları da öyle. Asıl fark arka ışıktan (backlight) gelir; telefon sık kullanıldıkça parlaklık pil tüketimini doğrudan etkiler ve iki kata varan bir fark yaratır. Tabloda en uzun (Suspend, 49 saat) ile en kısa (Business, 21 saat) pil ömrü arasındaki oran $49/21 \approx 2{,}33$'tür (python ile hesaplandı).

### 10.7 Android platformundaki sensörler

Son slaytlarda Android platformunun desteklediği sensörler gösterildi. Hocanın aktardığına göre:

- İvmeölçer, ortam sıcaklığı, jiroskop ve ışık sensörü donanım sensörleridir.
- Yerçekimi (gravity) sensörü yazılım ya da donanım olabilir.
- Bazı sensörler hem yazılım hem donanım olarak bulunabilir.
- Sıcaklık ve nem sensörleri bazı telefonlarda bulunmayabilir.

<!-- BELİRSİZ: Android sensör tablosu kareye girmedi; liste altyazıdan kuruldu ve eksik olabilir. -->

## 11. Sağlık ve spor alanında sensörler

### 11.1 Kestirimci bakım ve kestirimci sağlık

Kalp atış ölçümü üzerinden hoca kestirimci bakım (predictive maintenance) kavramına geçti. Sağlıkta bunun karşılığı kestirimci sağlık kontrolüdür: Örneğin kalp atışındaki ve oksijen seviyesindeki değişiklikleri takip edip kalp krizi olmadan olma ihtimalini tespit etmek ve önlem alınmasını sağlamak. Bu bir araştırma konusu ve henüz çok verimli olduğu söylenemez. Diğer örnekler:

- Yürüyüşteki değişiklikten kişinin düşme ihtimalini önceden öngörüp kişiyi ya da yakınını uyarmak.
- Göz kapaklarının kapanmasına bakarak araçta uykuya dalmadan önce uyuklama riskini tespit etmek.

Endüstride amaç şudur: Fabrikalardaki cihazların belli periyotlarla bakıma alınması gerekir, ama bir de arızalanma ihtimalleri vardır. Üzerlerindeki sensörlerden, özellikle titreşim (vibrasyon) verisinden anomali tespiti yapılarak makinenin her an arıza verebileceği anlaşılır ve arıza olmadan bakıma alınarak ömrü uzatılır. Arıza olduktan sonra yapılan bakım çok daha uzun sürer. Hava durumunu önceden kestirip inşaat ve asfalt dökme gibi yol bakım işlerini planlamak da aynı mantığın bir örneğidir.

> **Hocanın vurgusu:** Tespit etmekten (detect) önce öngörmek (predict) daha önemli bir bakış açısıdır. Kestirimci bakım tek bir alana indirgenemez ve tez çalışmaları için farklı pencereler açabilecek bir konudur.

### 11.2 Spor bilimi

Sensörler spor biliminde de çok kullanılıyor. Futbol ve basketbol takımlarında kas yorgunluğuna yönelik ölçümler yapılıyor; bu ölçümlere göre antrenman programları belirleniyor ve sporcunun bir sonraki maçta oynayıp oynamayacağına karar verilebiliyor. Tenis gibi bireysel sporlarda sanal antrenörler, vuruş kalitesini ve biçimini yorumlayıp geri bildirim veriyor; kol saati üzerinden bile tenis oynarken vuruş gücünün ve şeklinin doğruluğu hakkında çıkarım yapılabiliyor.

Sağlık sensörleriyle sporcu olmayan kişilerin de izlenmesi önemli: Örneğin halı sahada efor harcayan birinin ne kadar zorlandığını ve kalp atışında anomali olup olmadığını tespit edip onu uyarmak. Hoca bu alanların açık ve çalışılabilir araştırma alanları olduğunu söyledi. Slaytta telefonlarla ölçülebilen sağlık büyüklükleri sıralanmıştı (ekrandan, 02:25:00): vücut sıcaklığı, kan şekeri, kalp atış hızı, kandaki oksijen satürasyonu, vücut yağ oranı ve stres düzeyi.

## 12. Konum yetenekleri

Slayttaki konum yetenekleri listesi (ekrandan, 02:25:00):

- **GPS:** 20-50 m hassasiyet; 2D konum için 3, 3D konum için 4 uydu; kapalı alanda çalışmaz ve bataryayı tüketir.
- Baz istasyonu üçgenlemesi (cell tower triangulation).
- Wi-Fi ağı üçgenlemesi (Wi-Fi network triangulation).
- Kapalı alan konumlandırma (indoor locationing).
- RFID.
- Extended Large Tag NFC.

GPS (Global Positioning System) dış mekân konumlandırmada ilk tercihtir. Hoca üçgenleme (triangulation) mekanizmasının kullanıldığını ve en az 3 uydudan gelen sinyale bağlı olarak konumun kesinleştirildiğini söyledi. Sorunları bataryayı çok tüketmesi ve iç mekânda çalışmamasıdır.

> **Ders sonrası not:** Hoca GPS konumunun uydulardan gelen sinyal gücüne bağlı olarak belirlendiğini söyledi. GPS büyük olasılıkla sinyal gücünü değil, her uydudan gelen sinyalin ulaşma süresinden hesaplanan uzaklıkları kullanır (trilaterasyon); alıcı saatindeki hatayı da çözmek gerektiği için 3D konum için 4 uydu gerekir. Slayttaki "2D için 3, 3D için 4 uydu" bilgisi de bunu gösterir.

**Soru (hocadan):** Kapalı alan konumlandırma (indoor localization) nasıl yapılır? **Cevap (bir öğrenci):** İvmeölçer ve jiroskopla göreceli konum bulunur; konumu bilinen bazı cihazlar varsa onlardan da yararlanılır. Hoca onayladı: Wi-Fi erişim noktaları özelinde de bu yapılabilir; kişinin erişim noktalarından aldığı sinyallerle konumlandırılmasına bakılır.

Kullanılan bir teknoloji daha vardır: **Beacon**'lar. Beacon teknolojisi bazı yerlerde hâlihazırda kullanılıyor ve başarılı çalışıyor, ama çok fazla kurulum (deployment) gerektiriyor. Markete girildiğinde hangi bölümde ne kadar vakit geçirildiği, mağazada hangi ürünlere bakıldığı bu yolla izlenebilir.

**Soru (hocadan):** Beacon hangi haberleşme teknolojisini kullanır? **Cevap:** Bluetooth Low Energy. Bluetooth üzerinden gönderilen sinyallerle kişinin hareket ettiği bölgedeki konumu, orada ne kadar kaldığı ya da durduğu belirlenir.

Beacon'ları belli bölgelere belli sıklıkla yerleştirmek gerekir; bu maliyetlidir ve ortamda çok sayıda beacon sinyali oluşmasına yol açar. Restoranlarda garsonsuz hizmet için masalara beacon koymak bir çözümdür; daha ucuz alternatifi QR koddur: Siparişin hangi masadan geldiği QR kodla da takip edilebilir. Fark şudur: Beacon kullanıcı hiçbir şey yapmadan, pasif olarak konumu tespit eder; QR kodda ise kullanıcının kodu taratması gibi bir işlem yapması gerekir.

### 12.1 RSSI ve izinler

Ders sonunda bir öğrenci, Android ve iOS'ta kamera ve mikrofon için izin istendiğini ama RSSI almak için bir izin görmediğini belirtip bunun varsayılan olarak alınıp alınamayacağını sordu. Hoca ezbere yüzde yüz emin olmadığını, ama RSSI'nin alınabildiğini bildiğini söyledi; izinlerin Android tarafında sürekli değiştiğini, RSSI'nin kişiyle ilgili doğrudan bir bilgi vermediği için gizli bir bilgi sayılmadığını belirtti.

**Soru:** Konum bilgisi kişisel bilgi değil mi? RSSI dolaylı olarak hangi baz istasyonuna yakın olunduğunu, yani bölgeyi gösterir. **Cevap:** Hoca, RSSI'nin doğrudan konum vermediğini, bu bilgiyi zaten operatörün bildiğini, izinsiz alan kötü amaçlı bir uygulamanın bununla GPS gibi nokta konum elde edemeyeceğini söyledi. Öğrenci bölgenin daraldığını hatırlatınca hoca bunun doğru olduğunu kabul etti ve konuyu kendisinin de kontrol edeceğini söyledi.

> **Ders sonrası not:** Hoca RSSI okumanın büyük olasılıkla bir izin kısıtı olmadan yapılabildiğini söyledi ve kontrol edeceğini belirtti. Android'de Wi-Fi tarama sonuçlarına (erişim noktalarının RSSI değerleri dahil) erişmek büyük olasılıkla konum izni gerektirir, çünkü bu sonuçlar kullanıcının konumunu çıkarmaya yeter. Baz istasyonu bilgilerine erişim için de benzer konum izinleri istenir.

## Örnek Sorular

Bu bölümdeki sorular derste hocanın öğrencilere sözlü olarak sorduğu sorulardır.

**1. (derste sözlü, 00:21:24)** Sayfanın tablet, telefon ya da bilgisayar ekranına göre kendini konumlandırması yaklaşımına ne denir?

> **Çözüm (derste verildi):** Responsive Design. Mobil web uygulaması, responsive tasarım sayesinde farklı ekranlarda düzgün görüntülenir.

**2. (derste sözlü, 00:37:54)** Sesli kimlik doğrulamada kişinin kendisinin mi konuştuğunu, yoksa kaydedilmiş sesinin bir cihazdan mı oynatıldığını nasıl anlayabiliriz?

> **Çözüm (derste verildi):** Cihaz hoparlöründen çıkan sesin frekans aralığı, insanın kendi sesinin frekans aralığından farklıdır; bu fark analiz edilebilir. İkinci yöntem, doğal konuşmadaki gürültü ile cihazın dijital olarak ürettiği gürültü arasındaki farkı tespit etmektir. Tek başına hiçbiri kesin değildir; saldırgan gürültü ekleyip çıkararak tespiti atlatmaya çalışabilir.

**3. (derste sözlü, 00:58:17 ve 00:59:03)** Bir otonom araçta olmazsa olmaz sensörler hangileridir? LIDAR varken neden kamera kullanılır?

> **Çözüm (derste verildi):** Radar, LIDAR, kamera, ultrasonik sensör ve GPS. LIDAR nesnenin varlığını ve mesafesini verir; kamera renk ve doku bilgisiyle nesnenin ne olduğunu (insan, hayvan, araç) ortaya koyar. İkisi birlikte karar üretir.

**4. (derste sözlü, 01:18:36)** Telefondaki yakınlık sensörü değer olarak ne üretir?

> **Çözüm (derste verildi):** Santimetre cinsinden mesafe üretebilecek yeteneği olsa da telefonlarda genellikle "yakın/uzak" biçiminde ayrık değer üretir. Kızılötesi teknoloji kullanır.

**5. (derste sözlü, 01:20:20, 01:27:51)** Işık sensörünün ve manyetometrenin birimleri nedir?

> **Çözüm (derste verildi):** Işık sensörü lüks (lümen de anıldı), manyetometre tesla (telefonlarda mikrotesla). Derste ayrıca barometre için bar ya da pascal, jiroskop için rad/s, ivmeölçer için m/s² verildi.

**6. (derste sözlü, 01:29:03)** Kuzeye gitmiyorsak bulunduğumuz yerde manyetometrenin değerini ne belirler?

> **Çözüm (derste verildi):** Ortamdaki metal yoğunluğu. Metroda manyetometre farklı değer üretir; bu yüzden ulaşım aracı tespitine katkı sağlar. Anahtar gibi metal eşyalar gürültü oluşturur.

**7. (derste sözlü, 01:32:20)** Düz ve yere paralel bir zemine konan telefonun (varsayılan) ivmeölçeri X, Y, Z eksenlerinde ne okur?

> **Çözüm (derste verildi):** Bir eksen yerçekimi nedeniyle yaklaşık 9,81 m/s², diğer iki eksen yaklaşık 0 okur. Bu değerden belirgin sapma (örneğin 8,8) kalibrasyon sorununa işaret eder.

**8. (derste sözlü, 01:34:02)** Telefon 10. kattan aşağı atılıyor (sürtünme ihmal). Varsayılan ivmeölçer ne gösterir?

> **Çözüm (derste verildi):** Bütün eksenler yaklaşık 0 gösterir, çünkü telefon serbest düşüş yapar. 9,81 cevabı ancak lineer ivmeölçer için doğrudur; lineer ivmeölçer masada 0, serbest düşüşte 9,81 gösterir.

**9. (derste sözlü, 01:41:15)** Telefonlar kalp atış sensörü dışında hangi teknikle kalp atış hızını ölçer?

> **Çözüm (derste verildi):** Parmak kameraya konur ve uygulama parmaktaki değişimden kalp atış hızını çıkarır. Ölçüm fikir verir ama çok hassas değildir.

**10. (derste sözlü, 01:47:11)** Uçak yolculuklarında maruz kalınan radyasyonun nedeni nedir?

> **Çözüm (derste verildi):** Hocaya göre güneş ışınlarından gelen radyasyon; atmosferin üst katmanlarında bu ışınlara daha fazla maruz kalınır. Konuyla ilgili düzeltme için 8.10'daki ders sonrası nota bakın.

**11. (derste sözlü, 01:55:27)** Hardware sensör ile software sensör arasındaki fark nedir? Örnek veriniz.

> **Çözüm (derste verildi):** Hardware sensör fiziksel bir donanımdır (ivmeölçer, jiroskop, ışık, sıcaklık). Software sensör donanımsal sensörlerin değerlerini kullanarak çıktı üretir: orientation (ivmeölçer, manyetik alan, jiroskop), lineer ivmeölçer (yerçekimi yazılımla çıkarılmış), pedometre.

**12. (derste sözlü, 02:00:30)** Sanal (virtual) sensöre ne örnek verilebilir?

> **Çözüm (derste verildi):** Yüz görüntüsünden duygu durumu (mutlu, üzgün, kızgın, nötr) üreten bir sensör; sıcaklık, nem, rüzgar, basınç ve bulut bilgisinden "yağmurlu/karlı/parçalı bulutlu" hava durumu üreten bir sensör.

**13. (derste sözlü, 02:03:27 ve 02:05:13)** RSSI bilgisi nasıl kullanılabilir? Amatör denizcilerin yararına nasıl kullanılır?

> **Çözüm (derste verildi):** Mesafe ve göreceli konum tahmini, bölgenin konuşma için uygunluğu (baz istasyonu uzakken çıkış gücü ve radyasyon artar). Denizde telefonun çekmediği kör noktalar olduğundan, çok kişiden toplanan sinyal verisiyle (crowdsensing) koylarda telefonun nerede çektiğini gösteren bir kapsama haritası çıkarılabilir; bu acil durumlarda hayat kurtarabilir.

**14. (derste sözlü, 02:10:27)** Telefonun sürekli Wi-Fi araması enerji tüketir. Bu süreci daha az enerji harcayacak şekilde nasıl yönetirsiniz?

> **Çözüm (derste verildi):** Sorgulama sıklığını adaptif yapmak: kullanıcının Wi-Fi'yi hangi saatlerde ve nerede kullandığı bilgisine göre bazen dakikada bir, bazen beş dakikada bir aramak; zaten bağlıysa aramamak.

**15. (derste sözlü, 02:13:17)** Telefonda kullanılan ekranın tipi enerji tüketimini nasıl etkiler?

> **Çözüm (derste verildi):** Dinamik yenileme hızı kullanılmadığı anlarda yenilemeyi düşürerek tasarruf sağlar. Her pikselin kendi diyotla aydınlatıldığı OLED gibi ekranlarda siyah pikseller kapatıldığı için koyu içerik ve koyu temalar daha az enerji harcar.

**16. (derste sözlü, 02:24:31 ve 02:25:35)** Kapalı alan konumlandırma nasıl yapılır? Beacon'lar hangi haberleşme teknolojisini kullanır?

> **Çözüm (derste verildi):** İvmeölçer ve jiroskopla göreceli konum, Wi-Fi erişim noktalarından alınan sinyallerle konumlandırma ve beacon'lar. Beacon'lar Bluetooth Low Energy kullanır.

## Dersin Toparlaması

Ders iki parçadan oluştu. İlk parçada mobil uygulama ekosisteminin pazarı (kategoriler, kullanım süreleri), cihaz ve işletim sistemi parçalanması, responsive tasarım ve HTML5, mobil geliştirme teknikleri ve özellikle cross-platform araçların avantaj, dezavantaj ve seçim ölçütleri ele alındı; React Native ve Flutter'ın bugünkü liderliği vurgulandı. Ardından replay saldırıları, canlılık tespiti ve sürekli kimlik doğrulama gibi mobil güvenlik araştırma konuları tartışıldı; sürekli kimlik doğrulamanın gözetimli öğrenmeyle değil anomali tespitiyle ele alınması gerektiği belirtildi.

İkinci parçada sensörler işlendi: sensörün tanımı, sensör türleri, otonom araçlarda LIDAR ve kameranın birbirini tamamlaması, ardından yakınlık, ışık, barometre, manyetometre, ivmeölçer, jiroskop ve diğer telefon sensörleri birimleri ve kullanım alanlarıyla anlatıldı. İvmeölçerin masada ve serbest düşüşte ne gösterdiği, varsayılan ve lineer ivmeölçer farkı üzerinden ayrıntılı tartışıldı. Hardware, software ve virtual sensör ayrımı, RSSI'nin sensör verisi olarak kullanımı, sensörlerin ve telefon bileşenlerinin enerji tüketimi (GPS'in ve ekran parlaklığının ağırlığı, adaptif yaklaşımlar), sağlık ve spor uygulamaları ve konum yetenekleri ile ders tamamlandı. Hoca bir sonraki derste sensör verilerinin ön işlenmesi, öznitelik çıkarımı, sınıflandırma ve kümeleme gibi veri işleme adımlarına geçileceğini söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
