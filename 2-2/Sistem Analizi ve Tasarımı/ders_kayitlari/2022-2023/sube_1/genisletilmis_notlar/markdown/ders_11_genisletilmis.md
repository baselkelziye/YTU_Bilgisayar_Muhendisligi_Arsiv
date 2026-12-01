# Ders 11 Genişletilmiş Notu: Kodlama, Test ve Yeni Sisteme Geçiş

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Bilgi Sistemi Geliştirme Sürecinde Son Aşamalar
- 2. Kodlama ve Programlama Dilinin Seçimi
- 3. Kaliteli Yazılımın Özellikleri
- 4. Kalitenin Güvence Altına Alınması
- 5. Test Basamakları
- 6. Hata Ayıklama (Debug)
- 7. Saydam Kutu ve Kara Kutu Testi
- 8. Kullanıma Hazırlık ve Eğitim
- 9. Yeni Sisteme Geçiş Yöntemleri
- 10. Kalite Özelliklerinin Tekrarı: Kim İçin Önemli?
- 11. Tekrar: Analiz ve Tasarımda Kullanılan Diyagramlar
- Örnek Sorular

## 1. Bilgi Sistemi Geliştirme Sürecinde Son Aşamalar

Ders, bilgi sistemi geliştirme sürecinin son aşamalarına ayrılmıştır. Hoca önce süreci hatırlatır: bir bilgi sistemi geliştirilirken birdenbire program yazılmaz, adım adım ilerlenir. Önce problem belirlenir, sonra fizibilite analizi ve sistem analizi yapılır, ardından sistem tasarımı gelir. Veri yapısının ve veri tabanının oluşturulması tasarımın içindedir. Analiz, tasarım ve gerçekleştirme dendiğinde gerçekleştirme kodlamayı ve veri tabanının hazırlanmasını kapsar. Kodlamanın ardından test yapılır, en sonunda da sistem kullanıma hazırlanır.

Ekranda gösterilen akış şeması kodlamadan sonraki adımları şöyle özetler (ekrandan, 00:10:00 ve 00:15:00):

```text
(Sistem Gereksinimleri)
        | Kabul
        v
   [Kodlama] ------------------> Programlar
        ^   | Kabul
        |   v
 Revizyon <Denetim>
            | Kabul
            v
   [Test: * Modüller
          * Genel
          * Onaylama] ----------> Test Planı ve İşlemleri
            |
            v
(Sistem Kullanıma Hazır)
```

Hocanın anlatımıyla: analiz ve tasarım yapılıp sistem gereksinimleri alındıktan sonra kodlama yapılır ve programlar ortaya çıkar. Kod yazıldıkça gözden geçirilir (denetim); düzeltme gerekiyorsa revizyonla kodlamaya dönülür. Bitmiş kod, test verisi kullanılarak test edilir. Modüller test edilir, ardından bütünlük testi ve onay testi yapılır ve sistem kullanıma hazır hale gelir.

## 2. Kodlama ve Programlama Dilinin Seçimi

Kaynak kod denince akla program satırları gelir. Kodlamanın ayrıntısı programlama ve algoritma derslerinde görüldüğü için hoca burada yalnız sistem geliştirme açısından önemli noktalara değinir.

### 2.1 Dil seçiminin ölçütleri

Programlama dili şu ölçütlere göre seçilir:

- Genel uygulama alanı (program hangi alanda çalışacak),
- Algoritmanın karmaşıklık durumu,
- Veri yapısı,
- Yazılımın kullanılacağı ortam,
- Uygulama koşulları,
- Personelin bilgi düzeyi.

Hoca son ölçütü bir örnekle açıklar: yazılacak uygulama için belki Python daha uygundur; ama iş hızlı bitmeliyse ve ekip Python bilmeyip onu yeni öğrenecekse ekibin bildiği başka bir dil seçilebilir. Büyük projelerde tek bir dil yetmeyebilir; sistemin bir tarafı bir dille, başka bir tarafı başka bir dille gerçekleştirilebilir.

### 2.2 Yapısal kodlama ve okunabilirlik

Yapısal kodlama, kodlama stiliyle ilgilidir: kolay okunan ve çok karmaşık dallanmaları olmayan programlar yazmak demektir. Okunabilirliği artırmak için:

- Kodu ve yapılan işi anlatan açıklama satırları eklenir. Bu satırlar özellikle daha sonra bakım yapacak kişilerin kodu anlaması içindir.
- Kod, programlama dilinin yazım düzenine uygun yazılır.
- İsimlendirmeler anlamlı seçilir.

## 3. Kaliteli Yazılımın Özellikleri

Testin nasıl yapılacağına geçmeden önce hoca "kaliteli yazılım" ile ne anlatıldığını sorar ve ekrandaki listeyi açıklar (ekrandan, 00:20:00 ve 00:50:00):

- **Doğruluk:** spesifikasyonlara uygunluk ve müşteri isteklerini karşılama derecesi. Yazılım istenen gereksinimlere uygun olmalıdır.
- **Güvenirlik:** tasarlanan işlevleri istenilen duyarlıkta yerine getirme olanağı. Yazılım işi yapıyor olabilir; ama hangi doğruluk ve duyarlılık düzeyinde yaptığına bakmak gerekir.
- **Verimlilik:** programın işlevlerini yerine getirmek için kullandığı bilgi işlem kaynaklarının miktarı. Kaynaklar iyi kullanılmalıdır.
- **Güvenlik:** yetkisiz kişilerin yazılıma müdahalesini ya da veri girişini önleme olanağı.
- **Kullanışlılık:** öğrenme, işletme, girdi hazırlama ve çıktı yorumlamada kolaylık derecesi.
- **Hata bulma kolaylığı:** hatanın yerini bulma ve düzeltme kolaylığı.
- **Esneklik:** yazılımda değişiklik yapma kolaylığı.
- **Sınama kolaylığı:** yazılımın doğruluğunun sınanmasındaki kolaylık.
- **Taşınabilirlik:** programın farklı donanımlarda ve yazılım sistemi ortamlarında kullanılma olanağı; örneğin bir işletim sisteminden başkasına taşınabilmesi.
- **Tekrar kullanılabilirlik:** yazılımın tamamının ya da bir bölümünün farklı bir uygulamada kullanılma olanağı.
- **Bağlanabilirlik:** bir sistemin başka sisteme bağlanma olanağı. Hoca bunu İngilizce "interoperability" kavramının karşılığı olarak verir: sistemin başka yazılım sistemleriyle uyumlu çalışıp çalışmadığı.

Bütün bunlar kalitenin gerekleridir. Hocanın ekranındaki metin, bu faktörlerin doğrudan ölçülemediğini ve bazı ölçütlere bağlı olarak ifade edildiğini de belirtir; hoca bu formülü derste ayrıntılandırmaz (bkz. Bölüm 10).

## 4. Kalitenin Güvence Altına Alınması

Yazılımın yüksek kalitede geliştirilmesi için doğrudan programlamayla başlanmamalıdır. Analize ve tasarıma, ayrıca test aşamasına önem verilmelidir. İşi doğru anlamak (gereksinim analizi) ve doğru tasarlamak, yukarıda sayılan kalite özelliklerini sağlamanın temelidir.

Kalitenin sağlanması için gözden geçirme yapılır. Hoca daha önce de gösterilmiş bir şekli hatırlatır: yazılım geliştirme süreci ilerledikçe hatayı bulma ve bertaraf etme gideri artar, hatayı bulma olasılığı ise düşer. Bu yüzden hatalar mümkün olduğunca erken bulunmalıdır.

> **Hocanın vurgusu:** Yazılım geliştirildikçe geliştirilen kısım gözden geçirilmelidir. Planda görülen kilometre taşları (milestone) buna göre konmalıdır: gereksinim analizi bittiğinde bir gözden geçirme, tasarım bittiğinde bir gözden geçirme, kodlama bittiğinde bir gözden geçirme yapılırsa daha kaliteli yazılım üretme şansı olur.

## 5. Test Basamakları

Hoca test şekillerini önce genel olarak sayar: fonksiyonel test, performans testi, dayanıklılık testi, yapısal test. Ardından yazılımın test edilme basamaklarının geliştirme süreciyle paralel ilerlediğini anlatır: sistem tasarımından sonra kodlama yapılır; kodlamadan sonra birim testi, birim testinden sonra bütünlük testi, sonra da onaylama testi gelir.

### 5.1 Birim testi

Birim testinde hazırlanan kodun içinde hata olup olmadığı incelenir: algoritma hataları, kod hataları ve program akış yollarındaki hatalar. Birim testi, kaynak program gözden geçirildikten ve derleyicinin bulduğu söz dizimi hataları düzeltildikten sonra yapılır. Yazılım tasarımına dayanarak hatalar bulunmaya çalışılır. Her modül, yani en küçük birim, için ayrı bir birim testi yapılır.

### 5.2 Bütünlük (bütünleme) testi

Birim testinden geçen modüller birleştirilir ve bütünlük testi yapılır. Ekrandaki metin bu testin neden gerektiğini açıklar (ekrandan, 00:25:00): modüller bağımsız değildir; birbirlerine ya da bir donanım öğesine veya işlemciye bağlıdır. Bu bağlantı "yazılım arabirimi" (software interface) ile sağlanır. Modüller birleştirilirken şu sorunlar ortaya çıkabilir:

- veri kaybı,
- dikkatsizlik nedeniyle modüllerin birbirini ters etkilemesi,
- alt fonksiyonlar birleştirildiğinde beklenen ana fonksiyonun gerçekleşmemesi,
- her birinde göze alınabilen hata toleranslarının eklenerek büyümesi,
- genel veri yapılarının sorun yaratması.

Bu hata ve sorunları bulup gidermek için modüller birleştirilerek ana program oluşturulurken bütünleme testi uygulanır. Bütünleme testi iki biçimde yapılır: bütün olarak sınama ve artırmalı sınama. Hoca artırmalı bütünlemenin aşağıdan yukarı ya da yukarıdan aşağı yapılabileceğini söyler.

### 5.3 Onay testi ve sistem testleri

Onay testinde bütünleştirilmiş yazılımın kullanıcı belgelerine göre doğru çalışıp çalışmadığı test edilir. İşletim sistemi çevresiyle ve veri tabanı çevresiyle uyumuna da bakılır. Sistem testleri şunlardır:

- **Güvenlik testi:** güvenlik bir kalite özelliği olduğu gibi, yazılımın dış ortamdaki kişilerden ve zararlardan korunup korunamadığı da test edilir.
- **Dayanıklılık testi:** sistemin hacim bakımından ya da anormal biçimde yüklenmesi durumunda dayanıklı olup olmadığı ölçülür.
- **Performans testi:** cevap süresinin uygun olup olmadığına bakılır.

### 5.4 Test sürecinin sırası

Hoca test sürecini sıraya dizer: kodlamaya karşılık birim testi, ardından bütünlük testi, sistem testi ve onay testi (kullanıcı kabul testi). Bu sırayla test işleri tamamlanmış olur ve sistemin kullanıma hazırlanması aşamasına geçilir.

> **Hocanın vurgusu:** Testle ilgili bilinmesi gereken iki bölüm vardır. Birincisi test sürecinde işlemlerin sırası: birim testi, bütünlük testi, sistem testi, kullanıcı kabul testi. İkincisi bu testlerin hangi tipte yapıldığı: saydam kutu ya da kara kutu.

## 6. Hata Ayıklama (Debug)

Test sadece hataları bulur; hataların giderilmesi debug (debugging) işlemidir. Hatanın düzeltilmesini zorlaştıran durumlar vardır: belirti ile neden programın farklı yerlerinde olabilir, ya da bir hata düzeltilen başka bir hata yüzünden ortaya çıkabilir. Ekrandaki listede başka zorlaştırıcı durumlar da sayılır (ekrandan, 00:35:00):

- belirtinin gözden kaçan bir insan hatasından oluşması,
- belirtinin işlem sorunu olmaktan çok zamanlama sorunu olması,
- gerçek zamanlı sistemlerde girdi koşullarının doğru olarak yinelenmesinin güç olması,
- belirtinin kesintili olması.

Hata nedenleri bu durumlara göre incelenerek düzeltme yoluna gidilir. Hata nedeni doğrudan bulunamazsa bilimsel yöntemler kullanılır: tümdengelim (deduction), tümevarım (induction) ve geriye dönüş (backtracking, geriye doğru izleme). Ekrandaki metne göre en çok kullanılan geriye dönüş yönteminde, kaynak programda hatanın bulunduğu yerden nedeni bulunana kadar geriye gidilir (ekrandan, 00:35:00).

Böylece test yoluyla hatalar bulunur, debug ile düzeltilir ve elde hatalardan arınmış bir program olur. Ekrandaki metin bir çekince de ekler: sınamalar sonunda yazılımın spesifikasyonlara uygun çalıştığı ve performans gereksinimlerini karşıladığı kanıtlanmış olur, ama yazılım yine de bulunamamış ya da düzeltilememiş hatalar içerebilir (ekrandan, 00:35:00).

## 7. Saydam Kutu ve Kara Kutu Testi

Testler iki tipte yapılır: kara kutu testi ve saydam kutu testi.

### 7.1 Saydam kutu testi

İngilizce adı "white box" olan bu teste, yaptığı iş nedeniyle saydam kutu denir: iç yapı test edilir. Bir modüldeki bütün bağımsız yolların en az bir kez çalıştırılacağı garanti edilir. Ekrandaki metne göre ayrıca (ekrandan, 00:30:00):

- bütün mantıksal kararların "doğru" ve "yanlış" durumları denenir,
- bütün döngülerin kendi içinde ve çevresinde işlerliği sağlanır,
- iç veri yapıları denenerek geçerlilikleri güvence altına alınır.

Saydam kutu testinde en çok kullanılan iki teknik temel yollar testi ve döngü testidir.

**Temel yollar testi:** İşlemsel tasarımın mantıksal karmaşıklığı ölçülür ve bu ölçüye göre uygulama yolları için bir temel grup oluşturulur. Bu grubu denemek için bir test programı düzenlenir; test programları programdaki her deyimi en az bir kez çalıştırır (ekrandan, 00:30:00). Hocanın anlatımıyla: test verisi, algoritmanın bütün akış yollarından geçmeyi sağlayacak şekilde hazırlanır.

> **Ek bilgi (derste anlatılmadı):** Temel yollar testinde "mantıksal karmaşıklık" genellikle çevrimsel karmaşıklık (cyclomatic complexity) ile ölçülür. Akış grafiğinde kenar sayısı $E$, düğüm sayısı $N$ ise $V(G) = E - N + 2$ büyük olasılıkla bağımsız yol sayısının üst sınırını verir; her bağımsız yolu çalıştıran bir test durumu hazırlanır.

**Döngü testi:** Bir döngü içinde tek giriş ve tek çıkışla soyutlanmış yollar ayrıca bir döngü olarak sınanır. Amaç döngü içindeki başlama hatalarını, indeksleme ve artırma hatalarını ve döngüyü sınırlama hatalarını bulmaktır. Test sonunda döngü yapısının geçerliliği onaylanmış olur. Döngüler dört biçimde olabilir: basit, iç içe yuvalanmış, birbirine bağlı ve yapısal olmayan (ekrandan, 00:30:00). Hoca döngülerin başlangıç ve bitiş noktalarının ve birbirine bağlı olmalarının test edildiğini söyler.

### 7.2 Kara kutu testi

Kara kutu testi dışarıdan bakarak, iç yapıyı ve program kodunu görmeden yapılan testtir. Sistemin mantıksal elemanlarından çok, dışarıdan verilen veriye nasıl bir sonuç verdiğiyle ilgilenilir. Sistem bir kara kutudur: iç yapısı bilinmez; yalnız hangi işi yaptığı ve hangi veri aralıklarında girdi aldığı bilinir. Giriş sınama verisi dışarıdan verilir; normal girdilerin yanında anormal davranışa sebep olabilecek girdiler de verilir. Tepki olarak alınan çıktılar değerlendirilir: hangi girdiye karşı hangi çıktı alınıyor?

Kara kutu testinde veri uzayının daha etkin bir test için nasıl bölüneceği de önemlidir. Amaç ara birim hatalarının ve performans hatalarının ortaya çıkmasıdır.

## 8. Kullanıma Hazırlık ve Eğitim

Testler tamamlandıktan sonra sistem kullanıma hazırlanır. Bu aşamada üç iş vardır:

- Kullanıcıların hatalı işlem yapmamaları için eğitilmesi,
- Var olan sistemdeki dosyaların ya da veri tabanının dönüştürülmesi ve yeni sistemde kullanılabilir hale getirilmesi,
- Eski sistemden yeni sisteme geçiş yöntemine karar verilmesi.

Hoca ERP gibi konuların burada işlenmeyeceğini, yönetim bilgi sistemleri dersinde görüleceğini söyler.

### 8.1 Eğitim

Geçişte önce kurumun elemanlarına hem bilgisayarla hem de hazırlanan sistemle ilgili eğitim verilir. Eğitim kullanıcı grubuna göre değişir; bazı gruplara daha fazla eğitim gerekebilir. Eğitim kademelendirilir: yönetim seviyesindekiler, çalışanlar ve daha yetkin çalışanlar için ayrı gruplar oluşturulur. Ekrandaki metin bunu şöyle açıklar (ekrandan, 00:40:00): sistem ne kadar fonksiyonel ve verimli olursa olsun doğru kullanılmazsa anlam taşımaz. Eğitim alacaklar gruplara ayrılır ve her grup için amaca göre program düzenlenir. Gruplar genelde üçtür:

- **Sistemle ilgilenecekler:** işletim sistemiyle ve program modüllerinin yapısıyla ilgili daha fazla bilgi verilir. Bu grup da kendi içinde işletim sisteminden sorumlu olanlar ve gerektiğinde yazılıma müdahale edecekler olarak ikiye ayrılabilir.
- **Uç kullanıcılar:** sistemde gerçekleştirebilecekleri işlemler, bu işlemler için hangi modülü kullanacakları ve modüllere menüler üzerinden nasıl erişecekleri öğretilir.
- **Üst yönetimdekiler.**

Eğitimden sonra eski sistemden yeni sisteme veri dönüşümü yapılır ve geçiş yöntemine karar verilir.

## 9. Yeni Sisteme Geçiş Yöntemleri

Beş geçiş yöntemi vardır: doğrudan, paralel, dereceli, prototip ve dağıtılmış geçiş. Ekranda yöntemler eski sistem ile yeni sistem arasındaki küçük şekillerle gösterilir.

### 9.1 Doğrudan geçiş

Belirlenen bir tarihten itibaren eski sistem tamamen bırakılarak yeni sisteme geçilir. Bir T gününde eski sistemin kullanımı bırakılacağı için eğitimin ve veri tabanı dönüşümünün çok iyi hazırlanmış olması gerekir.

### 9.2 Paralel geçiş

Eski sistem ve yeni sistem belirlenen bir süre boyunca birlikte çalışır. İki sistemdeki verilerin birbirini tutması için kullanıcılar her işlemi hem eski hem yeni sistemde yapmak zorundadır. Bu çift işlem, süre boyunca vakit alır ve insanları daha fazla yorar; ama geçişte kuşku kalmaması isteniyorsa tercih edilir.

### 9.3 Dereceli geçiş

Yeni sistem önce belli işlevleriyle kullanılmaya başlanır. Zaman içinde yeni sistemin diğer işlevleri de aşamalı olarak aktarılır ve sistem bütünleştirilir. Ekrandaki metne göre yeni sistem tüm fonksiyonlarıyla kullanılmaya başladığı andan itibaren eski sistem kullanımdan kaldırılır (ekrandan, 01:00:00). Şekilde eski sistem ile yeni sistem arasındaki sınır eğik bir çizgidir: eski sistemin payı giderek azalır, yeni sistemin payı giderek artar (ekrandan, 01:00:00).

Hoca dersin sonunda bunu bir örnekle açar: bütün bölümlerde kullanılan bir öğrenci bilgi sistemi önce yalnız çok temel işlemleri yapar, örneğin öğrencileri kaydeder ve not girişlerini alır; sonra çeşitli belgeleri üretme gibi işlevler eklenir. Yani sisteme yeni fonksiyonlar tek tek eklenir.

### 9.4 Prototip geçiş

Ekrandaki metne göre prototip geçiş, dereceli geçişe göre daha organize bir yapıdadır: sistemin bir prototipi oluşturulup küçük bir bölüm için kullanıma geçirilir; prototipin çalışmasından elde edilen sonuçlara göre sistemde gerekli düzenlemeler yapıldıktan sonra tamamen yeni sisteme geçilir (ekrandan, 01:00:00). Şekilde eski sistem kutusunun altında ince bir "Prototip" şeridi, yanında da yeni sistem kutusu vardır.

Hoca şekli şöyle yorumlar: prototip bir bölümde eski sistemle birlikte çalıştığı için bir tür paralel çalışma vardır; prototipin denenmesinden sonra yeni sisteme geçiş ise doğrudan geçiş gibidir. Prototip, doğrudan geçişe hazırlanmak için bir süre çalıştırılır.

### 9.5 Dağıtılmış geçiş

Dağıtılmış geçişte kurumun her bölümünde aşamalı olarak tek tek geçiş söz konusudur. Sistem belirli periyotlarla genel olarak değerlendirilir ve bakımı yapılır (ekrandan, 00:45:00). Şekilde eski sistemden yeni sisteme basamak basamak yükselen bir merdiven vardır; her basamak bir bölümün geçişidir.

> **Hocanın vurgusu:** Dereceli geçiş ile dağıtılmış geçiş karıştırılmamalıdır. Dağıtılmış geçişte kurumun bölümleri yeni sisteme tek tek geçer. Dereceli geçişte ise yeni sistem belli işlevlerle kullanılmaya başlar ve fonksiyonlar tek tek eklenir.

## 10. Kalite Özelliklerinin Tekrarı: Kim İçin Önemli?

Geçiş yöntemlerinden sonra hoca dersin başındaki kalite özelliklerine döner ve öğrencilere sorar. Bir öğrenci kullanıcı gözüyle arayüzün iyi olması, girdi ve çıktının anlaşılır olması, beklenmedik durumlara ve hatalara karşı önlem alınması gerektiğini söyler; hoca bunu ekran düzenlerinin uygunluğu ve dayanıklılık olarak özetler. Öğrenci kodun optimize ve anlamlı olması gerektiğini de ekler; hoca bunun içeriden bakıldığında olması gerekenler olduğunu belirtir.

Hoca ardından listeyi kimin için önemli olduklarına göre gruplar (ekrandan, 00:50:00):

- **Uç kullanıcı için:** doğruluk, güvenirlik (reliability), verimlilik, güvenlik, kullanışlılık. Örneğin bir oyun programı alındığında içinde bir sürü hata (bug) olmaması, oyunun tarif ettiğini yapması (doğruluk) beklenir. Belli bir hassasiyet derecesinde kesin sonuç vermesi (güvenirlik) özellikle mühendislik hesaplama programlarında önemlidir. Performansın iyi olması, cevap süresinin kısa olması, belleği çok kullanmaması verimliliktir. Başka kişilerin sızamaması, örneğin bir öğrenci sistemine istem dışı müdahale yapılamaması güvenliktir. Öğrenmenin, işletmenin, girdi hazırlamanın ve çıktıyı yorumlamanın kolay olması, raporların anlaşılır olması kullanışlılıktır.
- **Yazılımcılar, yani bakımı yapacak kişiler için:** hata bulma kolaylığı, esneklik, sınama kolaylığı.
- **Büyük kurumlarda programı operatör olarak işletenler (ve bakımcılar) için:** taşınabilirlik (farklı donanımlara kolay aktarılabilme), tekrar kullanılabilirlik (yazılımın tamamının ya da bir kısmının başka yerde kullanılabilmesi), bağlanabilirlik. Tek kişilik kullanımda bu işleri uç kullanıcı kendisi yapar.

Bağlanabilirlik için hoca, Türkçe karşılığını tam veremediğini, kavramın "interoperability", yani birlikte çalışabilirlik olduğunu söyler: kurumdaki başka ERP yazılımlarıyla ve diğer yazılımlarla veri alışverişi yapabilmek. Bu kalite faktörleri ileride yazılım mühendisliği dersinde McCall modeli adıyla ayrıntılı görülecektir; bu yüzden ekrandaki formül derste işlenmez. Faktörler bazı yazılım ölçütleri cinsinden de ifade edilebilir.

> **Ek bilgi (derste anlatılmadı):** McCall kalite modeli büyük olasılıkla kalite faktörlerini ürünün işletimi (doğruluk, güvenirlik, verimlilik, bütünlük/güvenlik, kullanışlılık), ürünün gözden geçirilmesi (bakım kolaylığı, esneklik, sınanabilirlik) ve ürünün taşınması (taşınabilirlik, tekrar kullanılabilirlik, birlikte çalışabilirlik) olarak üç grupta toplar. Ekrandaki metinde geçtiği gibi her faktör, doğrudan ölçülmeyip bazı ölçütlere bağlı doğrusal bir bileşim olarak ifade edilir.

Kaliteyi sağlamak için gözden geçirme yapıldığı, hata bulma giderinin süreç ilerledikçe arttığı ve hatayı bulma olasılığının düştüğü bu noktada bir kez daha hatırlatılır (bkz. Bölüm 4).

## 11. Tekrar: Analiz ve Tasarımda Kullanılan Diyagramlar

Dersin sonunda hoca önceki haftalarda görülen diyagramlarla ilgili sorular sorar. Derste önce yapısal (klasik) yaklaşım, sonra nesneye yönelik yaklaşım görülmüştür.

- **Yapısal yaklaşımda analiz:** veri akış diyagramı çizilir. Bir öğrenci yapı diyagramı cevabını verir; hoca yapı diyagramının da yapısal yaklaşımla çizildiğini, ama analizde değil, mimari (genel) tasarım sırasında çizildiğini belirtir. Yapı diyagramı, tasarlanacak yazılımın hangi modüllerden oluşacağını gösterir ve veri akış diyagramından dönüştürülerek çizilir.
- **Veri modeli:** veri tabanı yapısı ER (varlık-ilişki) diyagramıyla gösterilir. Bir uygulamada hangi varlıkların bulunduğu ve aralarında nasıl ilişkiler olduğu gösterilir. ER diyagramı sistem analizinde kabaca, tasarımda ayrıntılı olarak çizilir.
- **Nesneye yönelik yaklaşımda analiz:** kullanım senaryosu (use case) diyagramları ve use case belgeleri hazırlanır; veri modeli için kavramsal sınıf diyagramı (class diagram) çizilir. Tasarımda ise ardışıl (sequence) diyagramlar kullanılır.

> **Hocanın vurgusu:** Diyagramlar yalnız iyi bir şekil çizmek için değildir. Hangisinin ne için kullanıldığı, analizde mi tasarımda mı çizildiği, ne anlattığı ve hangi süreçte anlattığı bilinerek hazırlanmalıdır.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:13:18): Bilgi sistemi geliştirme sürecinde programın kodlama aşamasına gelene kadar hangi işlemler gerçekleştirilir?

> **Cevap (derste verildi):** Önce problem belirlenir, fizibilite analizi ve sistem analizi yapılır, ardından sistem tasarımı yapılır; veri yapısı ve veri tabanı tasarımın içinde oluşturulur. Sonra kodlamaya geçilir; kodlamayı test ve sistemin kullanıma hazırlanması izler.

**Soru 2** (derste sözlü, 00:45:08): Kaliteli yazılım denince hangi özellikler ortaya çıkar? Bir uygulama aldığınızda kaliteli demek için nelere bakarsınız?

> **Cevap (derste verildi):** Doğruluk, güvenirlik, verimlilik, güvenlik, kullanışlılık (uç kullanıcı açısından); hata bulma kolaylığı, esneklik, sınama kolaylığı (bakım yapacak yazılımcılar açısından); taşınabilirlik, tekrar kullanılabilirlik, bağlanabilirlik (kurumda sistemi işletenler açısından).

**Soru 3** (derste sözlü, 00:49:55): Hata bulma kolaylığı, esneklik ve test edilebilirlik kim açısından önemlidir?

> **Cevap (derste verildi):** Yazılımcılar, yani yazılımın bakımını sonradan yapacak kişiler açısından.

**Soru 4** (derste sözlü, 00:59:37): Yapısal (klasik) yaklaşımla sistem analizi yaparken hangi diyagramlar çizilir?

> **Cevap (derste verildi):** Veri akış diyagramı. Yapı diyagramı da yapısal yaklaşıma aittir ama tasarım (mimari tasarım) sırasında çizilir ve veri akış diyagramından dönüştürülür.

**Soru 5** (derste sözlü, 01:01:55): Veri tabanı yapısı, yani veri modeli hangi diyagramla gösterilir?

> **Cevap (derste verildi):** ER (varlık-ilişki) diyagramıyla; analizde kabaca, tasarımda ayrıntılı çizilir.

**Soru 6** (derste sözlü, 01:03:27): Nesneye yönelik yaklaşımla sistem analizi aşamasında hangi diyagramlar çizilir?

> **Cevap (derste verildi):** Kullanım senaryosu (use case) diyagramları ve use case belgeleri, veri modeli için kavramsal sınıf diyagramı. Tasarımda ise ardışıl diyagramlar çizilir.

## Dersin Toparlaması

Bu derste bilgi sistemi geliştirme sürecinin son aşamaları tamamlandı. Kodlamada dil seçiminin ölçütleri ve okunabilir, yapısal kod yazmanın önemi görüldü. Kaliteli yazılımın on bir özelliği tanımlandı ve bu özelliklerin uç kullanıcı, bakımcı ve sistemi işleten açısından gruplandığı gösterildi. Kalitenin, analiz ve tasarıma önem verilerek ve her aşama sonunda gözden geçirme yapılarak sağlanacağı, hataların erken bulunmasının maliyeti düşürdüğü vurgulandı. Test basamakları (birim, bütünlük, sistem, onay testi), test tipleri (saydam kutu ve kara kutu) ve testin hatayı yalnız bulduğu, giderme işinin debug olduğu anlatıldı.

Son olarak sistemin kullanıma hazırlanması ele alındı: kullanıcı eğitimi, veri dönüşümü ve beş geçiş yöntemi (doğrudan, paralel, dereceli, prototip, dağıtılmış). Ders, yapısal ve nesneye yönelik yaklaşımlarda analiz ve tasarımda hangi diyagramların çizildiğinin tekrarıyla kapandı; kalite faktörlerinin ayrıntısının ileride yazılım mühendisliği dersinde McCall modeliyle görüleceği belirtildi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
