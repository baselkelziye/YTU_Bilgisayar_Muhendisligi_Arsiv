# Ders 1 Genişletilmiş Notu: Giriş, Veri Tabanı ve VTYS Temel Kavramları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Amacı: Küçük Dünyaları Makineye Taşımak
- 2. Kaynaklar ve Konuların Sırası
- 3. Neden Veri Tabanı Sistemleri Karmaşık?
- 4. Veri Nedir?
- 5. Veri Tabanı Nedir? Altı Madde
- 6. Veri Tabanının Büyüklüğü: Amazon Örneği
- 7. NoSQL, Veri Ambarları ve Bellek İçi Veri Tabanları
- 8. VTYS Nedir ve Hangi Olanakları Sağlar?
- 9. Transaction, Eşzamanlılık ve Kurtarma
- 10. İş Kısıtlamaları ve Güvenlik
- 11. Genel VT/VTYS Yapısı: Dört Dosya Tipi
- 12. Bazı Terimler
- Örnek Sorular

## 1. Dersin Amacı: Küçük Dünyaları Makineye Taşımak

Veri tabanı dersi bir veri yapıları dersi değil, bir tasarım dersidir. Ön koşulu yoktur. Dersin iki ana hedefi vardır. Birincisi SQL'i en az orta seviyede, neredeyse "gözü kapalı" yazabilmektir. İç içe sorgular gibi ileri örnekler de görülecektir, ama gerçek hayatta çok karmaşık sorgular nadiren kullanılır; asıl hedef pratik ve orta seviyede SQL yazabilmektir. Hoca bunu şöyle anlattı: bilgi işlem birimindeki bir memur bile basit SQL sorguları yazabiliyorsa, bir bilgisayar mühendisi bunu hiç zorlanmadan yapabilmelidir.

İkinci hedef veri tabanının tasarlanmasıdır. Bir üniversite düşünelim: bir bölümde 20-30, fakültede 100-150, bütün üniversitede yüzlerce ders vardır; bunların hocaları ve öğrencileri vardır. Öğrenciler bölümlere ve fakültelere bağlıdır, yemekhanede kartla yemek yer, yurtlarda kalır, servisleri kullanır. Bir insan aynı anda birçok "küçük dünya" ile ilişkilidir. Tasarımın amacı bu küçük dünyaları önce kağıda (ER ya da UML diyagramlarıyla), sonra kağıttan makineye taşımaktır.

Makinenin kısıtları vardır: ana belleği, diski, ekranı bellidir. Gerçek dünyada ise her şey olabilir. Bir öğrenci okulu bırakıp yıllar sonra geri dönebilir, bitiremeyebilir. Bunlar istisnalardır. 150 öğrencinin 130'u normal akışta ilerlerken 15-20'si böyle istisnai durumlar yaşar. Bütün istisnaları modele katmaya çalışmak sistemi çok zorlaştırır ve maliyetine değmeyebilir; ama normal akıştaki çoğunluk için sistem "tıkır tıkır" çalışmalıdır. Tasarımda bu dengeyi kurmak gerekir.

Tasarım araçları olarak ER diyagramları, genişletilmiş ER (extended ER) ve UML kullanılır. UML (Unified Modeling Language) yazılım mühendisliğiyle ortak bir çatı kurmak için geliştirilmiştir. Veri tabanı literatüründe ER daha önce kabul gördüğü için kitapların çoğu tasarımı ER ile anlatır; derste de ağırlık ER'dedir.

## 2. Kaynaklar ve Konuların Sırası

İlk slaytta üç kaynak listelenmiştir (ekrandan, 00:25:00):

- Prof. Dr. Ünal Yarımağan, *Veri Tabanı Sistemleri*. Hoca bu Türkçe kitabı tasarım örnekleri bakımından çok beğendiğini ve tavsiye ettiğini söyledi.
- Elmasri, Navathe, *Fundamentals of Database Systems*, 5th ed., Addison Wesley.
- Edward Sciore, *Database Design and Implementation*, 2009, John Wiley.

Bunlara ek olarak hoca kameraya, kapağında inekler bulunan ve birçok üniversitenin veri tabanı dersinde ana kitap olarak kullanılan bir kitabı gösterdi ("Cow Book").

<!-- BELİRSİZ: Bu kitabın adı altyazıda "Kornel Üniversitesi'nin kitabı", "Kov Book" diye geçiyor; kitap kamerada gösterildi, slaytta yazmıyor. -->

> **Ek bilgi (derste anlatılmadı):** Veri tabanı literatüründe "Cow Book" adıyla bilinen kitap büyük olasılıkla Ramakrishnan ve Gehrke'nin *Database Management Systems* kitabıdır; kapağında inek resmi bulunur.

Hoca kitapların birbirini tamamladığını söyledi. Sciore'un kitabı modellemede UML kullanır ve bu kısım hocanın pek hoşuna gitmemiştir; ama SQL'i ve sistem gerçeklemeyi çok sade anlatır. Elmasri bütün konularda iyidir; son baskısında SQL'i en başa almış, ilişkisel modeli ve ilişkisel cebiri sonra anlatmıştır. Klasik sıra ise ER, ilişkisel model, ilişkisel cebir ve ardından SQL'dir. Bu ders klasik sırayı izler: önce tasarım, dönem ortasına doğru SQL.

Veri tabanı kitapları genelde iki bölüme ayrılır. İlk bölüm mantıksal tasarımdır, yani küçük dünyanın modellenmesi. İkinci bölüm fiziksel tasarım ve sistemin gerçeklenmesidir: eşzamanlılık, veri tabanı kurtarma, tampon havuzu, sorgu işleme ve optimizasyon, kaynak kullanımı. Bu ikinci kısım bölümdeki ayrı bir seçmeli derste (veri tabanı sistem gerçekleme) işlenir.

Bu dersin konuları slaytta şöyle listelenmiştir (ekrandan, 00:35:00):

- VT nedir?
- VTYS nedir?
- Veri modeli nedir?
- Örnek bir veri tabanı: ÜNİVERSİTE
- VT kullanıcıları
- VT programlama dilleri
- VTYS olanakları ve dosya-işleme sisteminden farkları
- VTYS ana işlevsel modülleri
- VTYS 3-şema mimarisi ve veri bağımsızlığı
- VT kullanım/erişim mimarileri (2-katlı, 3-katlı)
- VT türleri

Hoca, işletim sisteminin zaten bir dosya işleme sistemi sağladığını, buna rağmen işletim sistemine rakip olabilecek karmaşıklıkta bir VTYS'ye neden ihtiyaç duyulduğunu sorarak konuları bağladı. Mimari kavramlar (veri bağımsızlığı, katmanlı mimariler) "apartmanın iskeleti" gibidir: ilk duyulduğunda tam oturmaz, başka dersler ve çalışmalarla geri besleme yapıldıkça anlaşılır. Dersin amaçları VTYS'nin temel kavramlarını anlamak, ilişkisel sorgu dili SQL'i öğrenmek ve uygulamak, bir ilişkisel VTYS kullanarak veri tabanı tasarlamak, gerçeklemek ve üzerinde sorgulama yapmaktır.

## 3. Neden Veri Tabanı Sistemleri Karmaşık?

Hoca, ilk zamanlarda veri tabanı sistemlerinin neden bu kadar karmaşık olduğunu kendisinin de merak ettiğini anlattı. Bir tuşa basınca dünyanın başka bir yerindeki, terabaytlarca veri içindeki bir kayda anında ulaşılır. Arada iletişim gecikmesi vardır, dosyalar birden çok diske dağılmıştır. Bunun hızlı olabilmesi arka planda çok iyi bir düzenleme gerektirir. Big Data, IoT gibi güncel konuların altında da hep aynı sorular vardır: veri nerede ve nasıl saklanacak, nasıl modellenecek, nasıl erişilecek? Ortam değiştikçe modelin biçimi değişir ama temel dert aynıdır. Dosyaların fiziksel tasarımı da bu soruların parçasıdır: açılıp okunabilen ASCII dosyaları mı, yoksa rastgele erişilebilen bayt dosyaları (random access file) mı kullanılacak?

**Soru:** Veri tabanı gerçeklemesinden kastedilen, MySQL gibi bir veri tabanını sıfırdan yazmak mı? **Cevap:** Hayır. Sistem gerçeklemeyle kastedilen, kullanıcının yazdığı tek satırlık SQL sorgusunun arka planda nasıl çalıştığıdır. Dosyalarda milyonlarca kayıt varken aranan kayıt sırayla aranırsa saatler sürer; demek ki arka planda hızlı erişim sağlayan veri yapıları vardır. Ayrıca aynı anda binlerce, milyonlarca kişi hem okuma hem yazma yapmaktadır. Veriye hem hızlı hem doğru erişilmelidir: 100 lira gönderip yalnız 50 liranın gitmesi kabul edilemez. Sistem gerekli tedbirleri almazsa veri bütünlüğünün bozulması küçük bir ihtimal değildir, çünkü ortam çok karışıktır. Google'da yapılan bir aramanın da arada önbellekler olsa bile sonunda Bigtable gibi devasa bir depoya gittiği örneği verildi.

Hoca bu alanın bir meslek, bir çalışma dalı olduğunu ve iyice kavranmasının yıllar sürdüğünü söyledi. Yapay zekâ ve makine öğrenmesi gibi bugün popüler olan alanlar da 30-40 yıllık bir birikime dayanır; veri saklama ve erişimi de büyük veri ve IoT sistemlerinin merkezinde, yerine oturmuş veri yapıları ve algoritmalardan oluşan büyük bir birikimdir.

## 4. Veri Nedir?

Slayttaki ilk tanım şudur (ekrandan, 00:40:00): veri, bir anlamı olan ve kaydedilebilen gerçeklerdir (bir kişinin ismi, adresi, telefon numarası vs.).

Bilgisayarda veri ikili (binary) olarak saklanır. Tek bir bit tek başına bir şey ifade etmez; ama kodlanmış bir bit dizisi bir harfe karşılık gelir, harfler yan yana gelince bir ismi ifade eder. Yani veri, yapı taşları bir araya geldiğinde bir gerçeği ifade eder.

Slayttaki ikinci tanım ANSI tanımıdır: veri, olguların, kavramların veya talimatların insan tarafından veya otomatik yolla, iletişim, yorumlama ve işleme amacına uygun bir biçimde ifadesidir. Buradaki "otomatik yolla" vurgusu önemlidir. Veri yalnız birinin form doldurması ya da `INSERT INTO` komutu yazmasıyla oluşmaz; makineler, cep telefonları, bütün bilgi işleme cihazları sürekli veri üretir. JSON verisi buna örnektir: Macintosh ve Windows gibi farklı sistemler JSON sayesinde ortak, taşınabilir bir veri dili konuşur.

## 5. Veri Tabanı Nedir? Altı Madde

Slayttaki tanıma göre (ekrandan, 00:40:00) veri tabanı:

- Birden çok uygulama tarafından kullanılan,
- Gereksiz yinelemelerden arınmış,
- Düzenli bir şekilde saklanan,
- Birbiriyle ilişkili (uyumlu olarak),
- Sürekli, fakat statik olmayan,
- Belirli bir amaç için bir araya getirilmiş

veri topluluğudur ("küçük bir dünya"). Örnek: şirket, bakanlık, üniversite, market stok takip.

Hoca tanımın bütün meseleyi çevrelediğini, bunun dersin sonuna doğru daha iyi anlaşılacağını söyledi. Her madde veri tabanının bir özelliğine, aynı zamanda sistemin bir yönüne bakar; hepsi bir bütün olarak düşünülmelidir.

### 5.1 Birden Çok Uygulama ve Birçok Kişi

Veri tabanını bir veri tabanı uzmanı da, dünyanın başka bir yerindeki biri de, 80 yaşında biri de kullanabilir. Kullandıkları uygulamalar farklı programlama dilleriyle yazılmış olabilir; grafik bir arayüz, bir konsol ya da bir IDE olabilir. Veri tabanı herkese açıktır: üniversite veri tabanı öğrenciye, hocaya, dekana, rektöre hizmet eder.

### 5.2 Gereksiz Yinelemelerden Arınmış

Hoca burada sınıfa bir soru sordu: bir kişinin kaydı bölümde, dekanlıkta, yemekhanede, özlük işlerinde ayrı ayrı tutulursa bunun bir faydası ya da zararı var mı?

**Soru (hocadan):** Aynı verinin birden çok yerde tutulmasının faydası ve zararı nedir? **Cevap (öğrencilerden):** Veri kaybolursa başka yerde yedeği olur; join işlemine gerek kalmadığı için veriye daha hızlı erişilir; ama veriyi güncellemek zorlaşır.

Hoca cevapları değerlendirdi. İlk akla gelebilecek dezavantaj yer kaybıdır, ama saklama ortamları ucuzladığı için bu artık geri planda kalmıştır. Asıl önemli nokta güncellemedir ve sistemin karmaşıklığının temel dinamiği budur. Kişinin adresi değiştiğinde bütün kopyalar "sihirli değnek" gibi aynı anda değişmez. Bu süre içinde bir uygulama eski adresi, başka bir uygulama yeni adresi görür; sistem tutarsız kalır. Veri doğruluğu (data integrity) riske girer. Ayrıca on kopyayı birden güncellemek zorunda kalan sistem hantallaşır.

Hızlı erişim argümanı için hoca, join ihtiyacının kesin olarak ortadan kalkmayacağını, ama genel olarak bir veri ne kadar çok yerde varsa ona rastlama olasılığının o kadar arttığını söyledi. Demek ki yinelemenin iki uç noktası vardır: ne tek bir yerde olmalı ne de her yerde. Yineleme olacaktır, ama gereksiz yineleme olmayacaktır.

Gerekli yinelemelere iki örnek verildi:

- **Yabancı anahtar:** Başka bir tablonun birincil anahtarının bir kopyasıdır. İlişkisel modelde iki tabloyu birbirine bağlamak için gereklidir.
- **İndeks organizasyonları:** Ana dosyanın yanındaki, ana dosyanın belki yüzde biri ya da binde biri büyüklüğündeki küçük dosyalardır. Ana dosyadaki kayıtların bir kısmını tekrar tutarlar, ama hızlı erişim için gereklidirler.

Yani veri tabanında yineleme vardır, ama "kıvamında" bir yinelemedir. Yabancı anahtarlar bu derste ayrıntılı görülecektir; indeksler ise büyük olasılıkla ayrıntılı işlenmeyecektir.

### 5.3 Düzenli Bir Şekilde Saklanan

Hoca bir öğrenciye "düzenli saklama"dan ne anlaşıldığını sordu. Öğrenciler, verinin sonradan okunabilmesi ve analiz edilebilmesi için düzenli olması gerektiğini, hangi verinin nerede olduğunun belli olmasını, öğrenci kayıtlarını sınıflar gibi üst gruplara bağlayarak mantıksal bir düzen kurulabileceğini söylediler. Hoca bunun mantıksal seviyede bir düzenleme olduğunu kabul etti: üniversitedeki bütün öğrenciler yerine bilgisayar mühendisliği öğrencileri, onların da içinden bu dersi alan 90 öğrenci gibi.

Sonra fiziksel düzene geçti. Yalnız not ortalamalarından oluşan bir dizi düşünelim: ilk eleman 3.02, ikinci 2.6, üçüncü 3.9 gibi. Bu dizi karmaşık görünür. Düzenlemek için yapılacak ilk şey küçükten büyüğe sıralamaktır. Veri tabanı tablosunun düzenli saklanması da ilk olarak sıralı saklanması demektir: yaşa, ortalamaya, isme ya da adrese göre.

**Soru (hocadan):** Bir dizinin sıralı olmasının faydası nedir? **Cevap:** Aranan eleman daha hızlı bulunur, çünkü ikili arama (binary search) kullanılabilir.

İkili arama logaritmik adımda sonuç verir ve bu çok önemli bir iyileşmedir: milyonlarca kayda tek tek bakmak yerine birkaç on adımda "zıplayarak" sonuca ulaşılır.

> **Ders sonrası not:** Hoca 10 milyon kayıt için ikili aramanın 16-17 adım süreceğini söyledi. $\log_2(10^7) \approx 23{,}3$ olduğundan doğrusu yaklaşık 23-24 adımdır. 16-17 adım yaklaşık 100 bin kayda karşılık gelir ($\log_2(10^5) \approx 16{,}6$). Hocanın 10 bin kayıt için söylediği 13-14 adım ise doğrudur ($\log_2(10^4) \approx 13{,}3$).

**Soru (hocadan):** Daha da iyisi var mı, kayda tek adımda ulaşabilir miyim? **Cevap (sohbetten bir öğrenci):** Hash tablosu ile.

Hoca bu cevabı takdir etti. Arkada kullanılan hash fonksiyonu mükemmele yakınsa ve çarpışmalar çok azsa, hash tablosu ile kayda dosya büyüklüğünden bağımsız olarak doğrudan ulaşılır. Bu, dersin başındaki "bir anda nasıl erişiyoruz" sorusuna kısmi bir cevaptır. Ancak veri tabanlarında arka planda daha çok ağaç organizasyonları, yani B-ağacı (k-yollu arama ağaçları) kullanılır. Bunun nedeni yalnız nokta sorgusu değil aralık sorgusu da yapılmasıdır; aralık sorgularında hash'in başarısı çok düşer. Bu yüzden genel kullanımı daha yaygın olan B-ağacı tercih edilir.

### 5.4 Birbiriyle İlişkili (Uyumlu Olarak)

Bu madde modellenen şeyin bir "küçük dünya" olduğunu söyler: bir üniversite veri tabanı, bir market stok takibi, bir bakanlığın personel yönetimi ya da bir fabrika. Orada birbiriyle uyumlu, ilişkili varlıklar vardır ve modellenmeye çalışılan bu dünyadır.

### 5.5 Sürekli, Fakat Statik Olmayan

Saklama ortamlarına bakıldığında ana bellek ve disk vardır. Makine kapatıldığında veri diskte kalır; disk manyetik olarak saklar, veri 15-20 yıl durabilir. Yani disk uçucu değildir (non-volatile), ana bellek ise uçucudur (volatile). Ama veri tabanı tamamen statik de değildir: teyp gibi yalnız arşiv amacıyla verinin yığıldığı ve hiç değiştirilmediği bir ortam değildir. Ana bellek, disk ve teyp sıralamasında disk ikisinin ortasında durur. Veri kalıcıdır ama SQL ile kayıtlar değiştirilebilir.

### 5.6 Belirli Bir Amaç İçin Bir Araya Getirilmiş

Bir öğrenci, belirli bir amaç için veriyi çekerken ilgili verilerin ilgili tablolarda bulunması gerektiğini, böylece amaca uygun tablolara rahatça erişilebileceğini söyledi. Hoca ise daha genel bir yorum yaptı: veri saklanır, çünkü sorgulanacaktır. Teyp bile olsa veri bir gün aranmak için saklanır. Bu kadar modelleme yapılıp tablolar düzenli saklanıyorsa amaç onları sorgulamaktır ve bu sorgulamanın verimli olması gerekir. Hoca bunu insan hafızasına benzetti: dün ne yediğimiz, geçen hafta ne yaptığımız beynimizde kaydedilir ve bunları sonradan sorgularız.

## 6. Veri Tabanının Büyüklüğü: Amazon Örneği

Slaytta (ekrandan, 01:30:00) şu maddeler yer alır:

- VT'na yeni bilgi en kısa zamanda yansıtılmalı.
- VT büyüklüğü için bir kısıtlama yok.
- Örnek: Amazon.com
  - 2 teraB ($10^{12}$ B)
  - 20 milyon kitap
  - 200 sunucu bilgisayar üzerinde kayıtlı
  - Günlük 15 milyon kullanıcı
  - Yaklaşık 100 admin

Hoca bu sayıların 2010-2011 yıllarına ait olduğunu, bugün çok daha büyük veri tabanları bulunduğunu belirtti. Veri tabanı tek bir diskte olabileceği gibi birçok bilgisayara dağıtılmış da olabilir. Gerçek zamanlı bir sistem olmalıdır: gönderilen bir sorgunun cevabı iki gün sonra kargoyla değil, anında gelmelidir.

Bu büyüklükte bir sistemde 100 kadar yönetici koordineli çalışır, çünkü sistemin farklı modülleri ayrı uzmanlık ister: eşzamanlılık, sorgu optimizasyonu, iş yüküne göre sistem ayarı gibi. Sistemin performansı grafik araçlarla izlenir. Amazon gibi ticari bir sitenin hizmet dışı kalmaması gerekir; bunun için sistemin darboğaz ya da sıkışıklık oluştuğunda önceden işaret vermesi, yöneticilerin de donanımsal ya da yazılımsal tedbiri bilmesi gerekir.

## 7. NoSQL, Veri Ambarları ve Bellek İçi Veri Tabanları

### 7.1 NoSQL

**Soru (sohbetten):** NoSQL nedir? **Cevap:** NoSQL "not only SQL" demektir. İlk akla gelen anlamı dağıtık veri tabanıdır, ama asıl amaç esnek veri karakteristiklerinin olduğu ortamlara cevap vermektir.

Hoca bir şehir haritası örneği verdi. Şehirde binlerce, milyonlarca mobil araç her 30-60 saniyede bir veri üretir. Bu GPS verisi uzamsal bir veridir, çok hızlı büyür ve güncelleme sıklığı çok yüksektir. Sorgular da uzayda yoğunlaşabilir: bir yerde kaza olduğunda trafik birimindeki sorgular bir anda o bölgeye toplanır, zamana ve konuma göre değişir. Bu tür veri ilişkisel modelle yapılamaz değildir, ama ilişkisel modelin katı kuralları vardır: öğrenci tablosunun nitelikleri bellidir, öğretmen tablosu bellidir, her şey "strict"tir. Sosyal medya da benzer şekilde esnek bir ortamdır.

NoSQL bu katılığı esnetmek için ortaya çıkmıştır. Şema yoktur; tablolar yerine anahtar-değer (key-value), doküman ya da graf tabanlı modeller kullanılır. Çıkış noktası esneklik ve çeşitliliktir (büyük verinin 3V'sindeki çeşitlilik). Hoca, olayın reklam ve pazarlama yönünün de güçlü olduğunu, "SQL bitti" gibi bir durumun kesinlikle söz konusu olmadığını vurguladı.

### 7.2 Veri Ambarları

İlişkisel modelin kısıtlarından açılım yapmanın bir başka yolu veri ambarlarıdır. Büyük veri burada saklanır; en çok aranan bilgiler önceden hesaplanır (pre-computed) ve çok boyutlu küplerde saklanır. Bunlar OLAP küpleri, çok boyutlu (multi-dimensional) küpler ya da hibrit küpler olarak karşımıza çıkar.

### 7.3 Bellek İçi (In-Memory) Veri Tabanları

**Soru (sohbetten):** Bellek içi veri tabanları sürekliliği nasıl sağlar? **Cevap:** Yine diske yazarak. Veri tabanı ana belleğe sığıyorsa küçük dünyanın tamamı belleğe alınır; böylece disk erişim kaygısı azalır ve sistem gerçeklemedeki bazı yüklerden kurtulunur. Ancak süreklilik için küçük dünyanın toplu olarak diske yazılması gerekir. Bu sistemler son yıllarda iş dünyasında, özellikle hızlı rapor üretilen OLAP sistemlerinde yaygınlaşmıştır, çünkü ana bellek çok hızlıdır.

## 8. VTYS Nedir ve Hangi Olanakları Sağlar?

Slayttaki tanım şudur (ekrandan, 01:40:00): veri tabanı sistemi ile ilgili her türlü işletimsel gereksinimi karşılamak için kullanılan **sistem seviyesinde**, **karmaşık**, **merkezi** yazılım sistemine VTYS denir.

Hoca "merkezi" kelimesinin şart olmadığını, dağıtık veri tabanları da bulunduğunu söyledi. Önemli olan sistem seviyesinde olmasıdır ve bu yüzden karmaşıktır: bütün kullanıcı profillerine cevap vermesi gerekir ve sistemin bütün kaynaklarını kullanır. Ana bellek, disk ve işlemci ortak kaynaklardır; birçok kişinin ve sorgunun bunları "kardeşçe" paylaşması gerekir.

Slayta göre VTYS genel olarak şu olanakları sağlar:

- VT tanımlanması, gerçeklenmesi (oluşturulması), kullanımı, paylaşımı.
- Kontrollü veri tekrarı.
- Sorgu işlemede verimli erişim metotlarını kullanır.
- Çoklu kullanıcılı hizmet, veri kurtarma ve yedekleme imkânı sağlar.
- Farklı kullanıcı arayüzlerine imkân sağlar.
- Üst seviyeli karmaşık iş kısıtlamalarının tanımlanması, gerçeklenmesi ve sağlanmasına olanak sağlar.
- Güvenlik tanımlamaları ve sağlanmasını kontrol eder.

Ayrıca: VT sistemine, gerek işletim sistemi gerek diğer kullanıcılar (uygulama programları gibi) doğrudan erişemez; ancak VTYS üzerinden erişebilir.

### 8.1 Kontrollü Veri Tekrarı

Bu, veri tabanı tanımındaki "gereksiz yinelemelerden arınma" maddesinin sistem tarafındaki karşılığıdır. İndekslerde kontrollü bir veri tekrarı vardır. Sistem çok erişilen yerleri izleyerek arka planda otomatik indeks oluşturabilir. Otomatik sistem yönetimi (automatic system administration) bugün de bir araştırma konusudur.

### 8.2 Verimli Erişim Metotları

Bu da "düzenli saklama" maddesinin sistemdeki yansımasıdır. Akılda tutulması gereken iki kavram indeks yapılarıdır: ağaç organizasyonları ve hash organizasyonları. Ağaç yapıları sıralama esaslıdır; ikili aramaya benzerler ama ikiden fazla dallanırlar (k dallı). Hash ise sıralama esaslı değildir. İkisi de verimli erişim metotlarıdır ve sorgu işlemede olmazsa olmazdır. Sistem ancak bunlarla gerçek zamanlı olabilir; aksi halde veri ne kadar düzenli saklanırsa saklansın sistem bir arşivden farksız olur.

### 8.3 Farklı Kullanıcı Arayüzleri

Kullanıcı profilleri farklıdır. Birçok kişi web sayfasındaki bir formu doldururken aslında veri tabanını kullandığının farkında bile değildir; girdiği bilgi en sonunda bir veri tabanı sorgusuna dönüşür. Veri tabanı ortamının içinde ise konsollar vardır. VTYS kullanıcı tipine göre kullanıcı dostu arayüzler ya da konsol ortamı sağlar.

### 8.4 İşletim Sistemi ve VTYS

VT sistemi kendi içinde bağımsız bir sistemdir; bir "sistem içinde sistem"dir. İşletim sistemi kaynakları VTYS'ye bir bütün olarak verir: örneğin "sana 3 GB ana bellek veriyorum, istediğin gibi kullan" der; işlemci zamanlamasında da VTYS'ye yüksek öncelik verebilir. Oracle, SQL Server, MongoDB gibi sistemlerin sıralamada öne çıkmasının nedeni kendilerine verilen kaynakları daha iyi kullanmalarıdır. Kitaplarda bu sistemlerin gerçeklenme esasları büyük ölçüde bellidir; fark, kodun ve algoritmaların ne kadar iyi gerçeklendiğindedir.

> **Hocanın vurgusu:** Gerek işletim sistemi gerek kullanıcılar veri tabanına doğrudan erişemez; erişim yalnız VTYS üzerinden, kontrollü biçimde olur.

## 9. Transaction, Eşzamanlılık ve Kurtarma

Çok kullanıcılı hizmet, eşzamanlılık, veri kurtarma ve yedekleme sistemin karmaşıklığını çok artıran konulardır. Yedeklemenin önemi açıktır: disk fiziksel olarak bozulduktan sonra veriyi kurtarmak çok zordur; diskin bir aynası (mirror) olsaydı veri oradan alınabilirdi. Ama disk arızası olmasa bile kurtarma gereklidir.

Bunu anlamak için hoca bir rezervasyon örneği verdi. Bir şehre uçakla gidilecek ve orada otelde kalınacak; uçak ve otel rezervasyonu birlikte yapılıyor. Bu iki işlem bir bütündür ve "ya hep ya hiç" çalışmalıdır. Otel ayarlanıp uçak alınamazsa ya da uçak alınıp kalacak yer olmazsa iş olmamış demektir.

Program anlık çalışmaz, bir süreci vardır. Ana bellek erişimi nanosaniye mertebesindeyken disk erişimi milisaniye mertebesindedir; disk ana bellekten yaklaşık $10^6$ kat yavaştır. Bu süre içinde elektrik kesilirse ne olur? Uçak rezervasyonu yapılmış ve para çekilmiş, otel yapılmamış olabilir. Hoca, kodda uçak kısmı önce yazılmış olsa bile çalışma sırasında bunun tersinin de olabileceğini ekledi. Ya da program bitmiş gibi görünür ama iki rezervasyon da kalıcı olarak yapılmamıştır.

Birden çok disk erişimi, yani birden çok veri tabanı işlemi gerektiren bu program parçacıklarına **hareket (transaction)** denir. Transaction bir bütün halinde çalışmalıdır. Arada disk arızası ya da elektrik kesintisi olursa bütünlük bozulur ve geri sarılması gerekir. Sistemin, işlemin hangi tutarsız durumda kaldığını bilip geri sarmayı garanti etmesi gerekir. Eşzamanlılık ve kurtarma sistemin en karmaşık iki modülüdür ve sistemin karmaşıklığını belki iki katına çıkarır.

> **Hocanın vurgusu:** Ayrı ayrı doğru yazılmış programlar birlikte çalıştığında 100 lira gönderilip yalnız 50 liranın gitmesi gerçekten mümkündür. Bu bir şaka değildir; sistem bunu önlemek için arka planda tedbir alır.

## 10. İş Kısıtlamaları ve Güvenlik

### 10.1 Üst Seviyeli İş Kısıtlamaları

Küçük dünyada yalnız varlıklar ve aralarındaki bağlantılar yoktur; gerçek hayatı yansıtmak için kurallar da vardır: "şu olursa şunu yap" gibi. Bu kurallar statik veri tabanına hareket katar. Üniversite örneğinde, not ortalaması belli bir sınırın altındaki öğrencinin tekrar alması gereken dersler ya da bir dersi almak için ön koşul dersini geçmiş olma şartı bu tür kısıtlardır. Öğrenci ders seçerken sistem arka planda ön koşulun sağlanıp sağlanmadığına bakar; bunu ne öğrenci ne de yönetici elle yapar. Bu kontrol sisteme bir saklı yordam (stored procedure) ya da tetikleyici (trigger) olarak yüklenmiştir. VTYS böyle fonksiyonlar yazma ortamı sağlar ve derste örneklendirilecektir.

### 10.2 Güvenlik

Çok kullanıcılı bir sistemde her kullanıcının görebileceği ve değiştirebileceği alanlar farklıdır. Örneğin sınav soruları sisteme önceden yüklenir ama öğrenciler onları sınav saati gelince görebilir. Bir derse yalnız o dersi alan öğrenciler katılabilir, o dersi yalnız ilgili hoca anlatabilir. Banka verisinde ya da devlet kurumlarının verisinde kısıtlar çok daha sıkıdır; verinin bir kısmını belki tek bir kişi görebilir ya da değiştirebilir. Okuma yetkisi ile değiştirme yetkisi ayrıdır: herkes görebilir ama yalnız belli kişiler değiştirebilir. Veri tabanlarında farklı güvenlik protokolleri vardır ve derste güvenlik konusu da işlenecektir.

## 11. Genel VT/VTYS Yapısı: Dört Dosya Tipi

Slayttaki şekil (ekrandan, 02:10:00) şöyledir: en üstte "kullanıcılar" yazar ve iki ok aşağı, kırmızı **VTYS** kutusuna iner. VTYS'nin altında bir disk silindiri vardır; silindirin içinde dört kutu bulunur:

```text
        kullanıcılar ....
            \        /
             v      v
        +------------------+
        |       VTYS       |
        +------------------+
        (  disk silindiri  )
        |  Veri sözlüğü    |
        |  log dosyaları   |
        |  İndex dosyaları |
        |  Veri dosyaları  |
        (__________________)
```

Şeklin yanındaki maddeler:

- Veri sözlüğü, veri tabanı tanımlarının (metada) saklandığı dosyalardır.
- İndex dosyaları, fiziksel erişim dosyalarıdır.
- Log dosyaları verinin doğruluk ve kurtarılması amaçlı dosyalardır.

Kullanıcılar dosyalara yalnız VTYS üzerinden erişir; kimse kalkıp veri dosyasını açıp içine bakamaz. Bu dosyalar Word dosyası gibi ASCII dosyaları değildir; rastgele erişimin (random access) hızlı yapılabildiği bayt yığınlarıdır. Biçimlerini yalnız sistem bilir, çünkü kayıtları o biçimde yazan odur. Güvenlik seviyesine göre bu dosyalar hiç açılamayabilir de.

**Soru (sohbetten):** Bu dosyalar şifrelenmiş halde mi saklanır? **Cevap:** Güvenlik seviyesine göre açılması hiç mümkün olmayabilir ya da sıkıştırılmış saklanmış olabilir. Açılsa bile içinde anlamsız karakterler görülür, çünkü bunlar belli bir biçimde saklanmış ikili dosyalardır. Disk ile ana bellek arasında integer, double, float gibi tipler değil bir bayt dizisi gider. Bir C programının random access dosyaya kayıt yazdığını düşünelim: kaydın içinde ne olduğunu yalnız o programı yazan bilir; başka biri dosyayı açınca baytları nasıl yorumlayacağını bilemez. VTYS de bu dosyaları kendine özgü bir biçimde ve ciddi oranda sıkıştırarak yazar.

> **Hocanın vurgusu:** Veri tabanı sistemindeki dosya tipleri, bunların ne işe yaradığı ve veri sözlüğünün ne olduğu sınavlarda sorulabilen konulardır; ana hatlarıyla bilinmelidir. Slaytlar özet olduğu için not almak önerildi.

### 11.1 Veri Dosyaları

Verinin kendisinin saklandığı dosyalardır: öğrencilerin olduğu büyük bir dosya, üniversite veri tabanında bölüm kayıtlarının olduğu dosya gibi.

### 11.2 İndeks Dosyaları

**Soru (hocadan):** İndeks dosyaları ne amaçla kullanılır? **Cevap (sohbetten bir öğrenci):** Veriye erişimi kolaylaştırmak için.

Hoca cevabı doğru buldu ama daha kuvvetli ifade edilmesi gerektiğini söyledi: indeks dosyaları "olsa da olur olmasa da olur" değildir, olmazsa olmazdır. Bir tabloda en çok birincil anahtar (primary key) üzerinden erişim yapıldığı için sistem birincil anahtar üzerinde otomatik indeks oluşturur. Kullanıcı başka nitelikler üzerinde de indeks oluşturabilir; aramaların yoğunlaştığı niteliklerde sistem de otomatik indeks kurabilir. Sistem ancak indeks dosyaları sayesinde gerçek zamanlı çalışır; yoksa büyük bir dosyada aranan kayıt birinci, ikinci, üçüncü diye sırayla aranır ve bu çok zaman alır.

### 11.3 Log Dosyaları

**Soru (hocadan):** Log dosyaları nedir, neden tutulur? **Cevap (sohbetten öğrenciler):** İşlem kayıtlarının tutulmasıdır; tutarlılık için, verilerin bozulup bozulmadığını kontrol etmek için.

Hoca cevapları doğru buldu ve şöyle bağladı: indeks sistemin hızıyla, log ise verinin doğruluğu ve tutarlılığıyla ilgilidir. Rezervasyon örneğinde elektrik kesilip işlem yarıda kaldığında sistem tekrar ayağa kalkınca veri tabanını tutarlı bir noktaya ancak log dosyalarına bakarak taşıyabilir. Eklemeler, silmeler, güncellemeler ve okumalar kullanıcı farkında olmadan arka planda loglanır.

Log dosyalarının kendine özgü özellikleri vardır: yalnız sonuna eklenir (append-only) ve sıralı taranır (sondan başa ya da baştan sona). Log dosyalarında belirli bir kayda doğrudan gidilmez, üzerlerinde indeks yoktur. Veri dosyaları ise gerçekten rastgele erişimlidir ve buna indeks dosyaları imkân sağlar.

### 11.4 Veri Sözlüğü (Data Dictionary, Metadata)

Hoca bir öğrenciye veri sözlüğünü sordu; öğrenci bir fikri olmadığını söyledi. Hoca açıkladı: veri sözlüğü de hızla, yani optimizasyonla ilgilidir. Bir SQL sorgusu çalışmadan önce bir sorgu planı oluşturulmalıdır. Sorgunun `FROM` cümlesindeki A, B, C tablolarının hangi sırayla açılıp okunacağına, hangi erişim yapılarının ve indekslerin kullanılacağına karar verilir. Bu seçimler yanlış yapılırsa, yani yanlış indeks kullanılırsa, indeks hiç kullanılmazsa ya da gereksiz yere kullanılırsa sorgu binlerce kat yavaşlayabilir. Bu ince ayar (fine tuning) oldukça karmaşıktır ve bugün akademik olarak çok çalışılan bir konudur; hangi indeksin kullanılacağını tahmin etmek için makine öğrenmesi algoritmaları bile kullanılabilir.

İndeks hız kazandırır ama yer kaplar ve bir veri tekrarıdır; dolayısıyla güncellemede yük getirir. Kullanılmayan indeksler sisteme yük olmaya devam ettiği için çıkarılmalıdır. İndekslerin eklenmesi, çıkarılması ve izlenmesi ile ilgili kayıtlar veri sözlüğünde tutulur.

**Soru (sohbetten):** Veri sözlüğü yalnız veri tabanı hakkındaki bilgiler mi? **Cevap:** Evet, veriyle ilgili üst veridir. Hoca üniversite veri tabanı için örnekler verdi:

- Veri tabanında 5 tablo var ve adları şunlardır.
- Öğrenci tablosunda isim, soyad, adres gibi nitelikler vardır.
- Bu niteliklerin veri tipleri: isim `varchar(10)`, adres `varchar(100)`, ortalama `double`.
- Tablonun büyüklüğü kaç megabayttır, diskte kaç sayfa kaplar.
- Bir niteliğin değer dağılımı: not ortalaması 0-4 arasındaysa en çok nerede yoğunlaşıyor.
- Niteliklere ne sıklıkla erişildiği.

Disk sayfası kavramı işletim sistemlerinden bilinir: diskten 1 bayt okunamaz, 4 KB ya da 8 KB'lık sayfalar okunur. Tablonun kaç sayfa kapladığı ve değer dağılımı gibi istatistikler, örneğin ortalama niteliği üzerindeki bir sorguda indeksin kullanılıp kullanılmayacağına karar vermek için kullanılır ve sorgu işleme süresini önemli ölçüde etkiler. Bu konuların ayrıntısı sistem gerçekleme dersinde işlenir; bu derste dosyaların amacını ana hatlarıyla bilmek yeterlidir.

## 12. Bazı Terimler

Ders, veri modeline geçmeden önce bazı terimlerle bitti.

<!-- BELİRSİZ: "Bazı Terimler" slaytının karesi yok; aşağıdaki tanımlar hocanın anlatımından kuruldu, slayttaki tam ifadeler doğrulanamadı. -->

- **Uygulama programı:** Veri için istek ya da sorgu göndererek veri tabanına erişen programdır. Bu program bir saklı yordam olabilir; saklı yordam dili veri tabanının kendi sağladığı, `for` ve `while` gibi yapıları olan ama C kadar kapsamlı olmayan, daha mütevazı bir dildir. Program daha üst seviyede gelişmiş bir uygulama da olabilir. Amaç veriye erişmek ve sorgulamaktır.
- **Sorgu:** Veri tabanından verinin çekilmesidir (retrieve). Hoca İngilizcedeki "retrieve" kelimesinin "get" ya da "copy" kelimelerinden daha doğru bir karşılık olduğunu belirtti. Sorgu ile veri üzerinde işlem de yapılabilir: kayıt eklenebilir, silinebilir, niteliklerin değeri değiştirilebilir.
- **Transaction (hareket, iş):** Birden çok veri tabanı işleminin bir arada çalışması gereken program parçacığıdır. ACID kriterlerine göre çalışmalıdır: atomiklik (atomicity), tutarlılık (consistency), yalıtım (isolation), kalıcılık (durability). Bunları sistem otomatik olarak sağlar.

> **Ek bilgi (derste anlatılmadı):** ACID'in harfleri kısaca şöyle açıklanır: atomiklikte transaction'ın ya bütün işlemleri yapılır ya hiçbiri; tutarlılıkta transaction veri tabanını tutarlı bir durumdan yine tutarlı bir duruma taşır; yalıtımda eşzamanlı transaction'lar birbirinin ara sonuçlarını görmez; kalıcılıkta onaylanmış (commit edilmiş) bir transaction'ın sonucu arıza olsa bile kaybolmaz.

## Örnek Sorular

**1. (derste sözlü, 01:01:13)** Bir kişinin kaydının birçok dosyada (bölüm, dekanlık, yemekhane, özlük işleri) ayrı ayrı tutulmasının faydası ve zararı nedir?

> **Çözüm (derste verildi):** Fayda: veri kaybolursa yedeği olur; join ihtiyacı azalabilir ve veriye rastlama olasılığı arttığı için erişim hızlanabilir. Zarar: yer kaybı (saklama ucuzladığı için ikinci planda) ve asıl olarak güncelleme sorunu. Adres değiştiğinde bütün kopyalar aynı anda güncellenmez, sistem bir süre tutarsız kalır, veri bütünlüğü riske girer ve sistem hantallaşır. Bu yüzden yineleme "kıvamında" olmalıdır; yabancı anahtar ve indeks gerekli yinelemelerdir.

**2. (derste sözlü, 01:12:24)** Bir dizinin sıralı olması ne fayda sağlar? Daha iyisi var mı?

> **Çözüm (derste verildi):** Sıralı dizide ikili arama ile logaritmik adımda arama yapılır. Daha iyisi hash tablosudur: iyi bir hash fonksiyonuyla kayda dosya büyüklüğünden bağımsız olarak doğrudan ulaşılır. Ancak aralık sorguları için hash zayıf kaldığından veri tabanlarında çoğunlukla B-ağacı kullanılır.

**3. (derste sözlü, 01:17:16)** Veri tabanı tanımındaki "sürekli fakat statik olmayan" ifadesinden ne anlıyoruz?

> **Çözüm (derste verildi):** Veri diskte saklandığı için makine kapansa da kalır (non-volatile; ana bellek ise volatile). Ama veri tabanı teyp gibi değişmeyen bir arşiv değildir; SQL ile kayıtlar güncellenebilir.

**4. (derste sözlü, 01:20:27)** "Belirli bir amaç için bir araya getirilmiş" ifadesinden ne anlıyoruz?

> **Çözüm (derste verildi):** Veri sorgulanmak için saklanır. Bu kadar modelleme yapılıp veri düzenli saklanıyorsa amaç onu verimli biçimde sorgulamaktır.

**5. (derste sözlü, 01:24:42)** Bellek içi (in-memory) veri tabanları sürekliliği nasıl sağlar?

> **Çözüm (derste verildi):** Veri tabanının tamamı ana bellekte tutulur, ama süreklilik için veri toplu olarak diske yazılır.

**6. (derste sözlü, 01:30:20)** NoSQL nedir?

> **Çözüm (derste verildi):** "Not only SQL" demektir. IoT, sosyal medya, GPS gibi hızlı büyüyen, sık güncellenen ve esnek verilerde ilişkisel modelin katı şemasını esnetmek için ortaya çıkmıştır. Tablo yerine anahtar-değer, doküman ya da graf tabanlı modeller kullanılır. SQL'in yerini almaz.

**7. (derste sözlü, 02:09:03)** Veri tabanı sistemi içindeki dosya tipleri nelerdir ve ne işe yarar?

> **Çözüm (derste verildi):** Veri dosyaları (verinin kendisi), indeks dosyaları (fiziksel erişim, hız; birincil anahtar üzerinde otomatik indeks), log dosyaları (verinin doğruluğu ve kurtarılması; append-only, sıralı taranır), veri sözlüğü (metadata: tablo ve nitelik tanımları, veri tipleri, boyut, sayfa sayısı, değer dağılımı, erişim sıklığı; sorgu optimizasyonunda kullanılır).

**8. (derste sözlü, 02:23:39)** Üniversite veri tabanı için metadata bilgileri neler olabilir?

> **Çözüm (derste verildi):** Tablo sayısı ve adları, her tablonun nitelikleri (isim, soyad, adres), niteliklerin veri tipleri (`varchar(10)`, `varchar(100)`, `double`), tablonun megabayt olarak büyüklüğü ve kaç disk sayfası kapladığı, nitelik değerlerinin dağılımı (ör. not ortalamasının 0-4 arasında nerede yoğunlaştığı) ve erişim sıklıkları.

## Dersin Toparlaması

Bu ilk derste veri tabanı dersinin iki ekseni çizildi: küçük dünyaları ER/UML gibi araçlarla modelleyip makineye taşımak ve SQL'i rahatça yazabilmek. Veri ve veri tabanı tanımlandı. Veri tabanı tanımının altı maddesi tek tek tartışıldı: yinelemenin neden kontrollü olması gerektiği, düzenli saklamanın sıralama, ikili arama, hash ve B-ağacı ile ilişkisi, diskin kalıcı ama değiştirilebilir oluşu ve verinin sorgulanmak için saklandığı. Ardından VTYS'nin sistem seviyesinde karmaşık bir yazılım olduğu, sağladığı olanaklar ve veri tabanına yalnız VTYS üzerinden erişilebildiği görüldü. Rezervasyon örneğiyle transaction, eşzamanlılık ve kurtarmanın neden sistemin en karmaşık modülleri olduğu anlatıldı. Son olarak diskteki dört dosya tipi (veri, indeks, log, veri sözlüğü) ve bazı temel terimler işlendi.

Bir sonraki derste veri modeli konusuyla devam edilecek ve ardından iki-üç hafta sürecek ER modellemeye geçilecektir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
