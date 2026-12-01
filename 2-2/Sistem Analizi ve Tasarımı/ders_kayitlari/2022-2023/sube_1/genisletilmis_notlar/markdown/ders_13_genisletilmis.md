# Ders 13 Genişletilmiş Notu: Dönem Projesi Sunumları: Yaklaşıma Göre Analiz ve Tasarım Diyagramları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Sunumların yapısı
- 2. Araç çağırma (taksi) sistemi: tasarım var, analiz yok
- 3. Vatandaş bilgi sistemi: veri akış diyagramı düzeyleri
- 4. Bulut tabanlı oyun abonelik sistemi: yapısal yaklaşım ve yapı diyagramı
- 5. Futbol kulübü ve akademisi yönetim sistemi: nesneye yönelik analiz ve tasarım
- 6. Polis merkezi kayıt sistemi: ekonomik fizibilitede fayda
- 7. Çevrim içi yemek siparişi sistemi: kilometre taşı ve diyagram seçimi
- 8. İnsan kaynakları yönetim sistemi: düzeyleri karışan veri akış diyagramı
- Örnek Sorular
- Dersin Toparlaması

## 1. Sunumların yapısı

Bu ders dönem projesi sunumlarına ayrıldı. Gruplar sistemlerini hazırladıkları rapor ya da slaytlar üzerinden anlattı; her grupta farklı üyeler farklı bölümleri sundu. Hoca sunumları dinlerken her grupta aynı soruları sordu: yazılımı hangi yaklaşımla (yapısal ya da nesneye yönelik) hazırladınız, analizde ve tasarımda hangi diyagramları çizdiniz, gereksinimleri nasıl topladınız, ekonomik fizibilitede neyi hesapladınız.

Raporların ortak iskeleti dersin bütününde işlenen sistem geliştirme sürecini izliyordu:

- Problemin tanımı ve ön inceleme (önceleme) raporu
- Proje ekip yapısı ve organizasyon şeması (müşteri, proje yöneticisi, sistem analisti, sistem tasarımcısı, yazılım geliştirici, veri tabanı sorumlusu)
- Müşteri ile yapılan toplantıların raporları
- Fizibilite raporları: teknik (yazılım, donanım, iletişim), ekonomik, zaman, sosyal, yasal, yönetim; bazı gruplarda fizibilite matrisi
- Zaman planı: Gantt diyagramı, PERT diyagramı, kilometre taşları
- Sistem analizi ve sistem tasarımı diyagramları
- Gerçekleştirme: fiziksel veri tabanı ve kodlama
- Test ve müşteri değerlendirmesi

Grupların çoğu müşteri rolünü bir ekip üyesine canlandırmıştı. Gruplar toplantıları genellikle her aşamanın sonunda yaptıklarını, bu toplantıları aynı zamanda kilometre taşı olarak kullandıklarını anlattı.

## 2. Araç çağırma (taksi) sistemi: tasarım var, analiz yok

### 2.1 Fizibilite

İlk grup, bilinen bir araç paylaşım uygulamasına benzeyen bir taksi çağırma sistemi tasarlamıştı. Organizasyon şemasında üst yönetimde proje sahibi olan müşteri, bir proje yöneticisi, bilgi teknolojileri departmanında Java geliştiricileri ve sistem analisti, ayrıca pazarlama ve test departmanları vardı.

Fizibilite raporunun yasal fizibilite kısmı ekranda şöyleydi (ekrandan, 00:05:00):

- Türkiye'de bu tür uygulamaya getirilen erişim engeli 2020 yılında istinaf kararıyla iptal edilmiştir; şu an benzer bir uygulamaya getirilen yasal kısıtlama yoktur.
- Ulaştırma sektörü ilgili bakanlık tarafından yönetilir; taksi lisansı, sürücü lisansı, ücretler ve hizmet kalitesi bu düzenlemelerin kapsamındadır. Proje ekibi gerekli izin ve onayları almalıdır.
- Sistem kullanıcıların kişisel verilerini toplayacağı için KVKK (Kişisel Verilerin Korunması Kanunu) gereği veri koruma ve gizlilik düzenlemelerine uymalıdır.
- Mevcut araç paylaşım sistemlerinin patent ve fikri sınai hakları ihlal edilmemelidir.

Yönetim fizibilitesinde yönetimin yolculuk trendlerini, müşteri tercihlerini ve arz-talep dengesini analiz etmesi, sürücü değerlendirmelerine göre ücret yüzdesini hesaplaması ve müşteri geri bildirimlerini takip etmesi gerektiği yazılmıştı. Ekonomik kısımda gider kalemleri ve kaç kilometrede, ne kadar sürede başa baş noktasına gelineceği gösterildi.

Hoca diğer fizibiliteleri geçmelerini söyleyip alternatif fizibilite matrisi olup olmadığını sordu; grup matris hazırlamamıştı. Hoca ayrıca var olan benzer sistemi inceleyip incelemediklerini ve kendi sistemlerinin farkının ne olacağını sordu. Grup, alanda çok sayıda patent bulunduğu için özgün bir fark ortaya koyamadığını söyledi. Hoca bu durumda bile "daha dar bir çevreye hizmet edeceğiz" gibi bir farkın tanımlanabileceğini belirtti.

### 2.2 Sınıf ve ardışıl diyagram

Grup nesneye yönelik çalışmıştı. Sınıf diyagramında yalnız iki sınıf vardı: taksi sınıfı ve uygulamanın grafik arayüz sınıfı. Grup başta birçok modülle başladığını, sonra verimlilik gerekçesiyle hepsini bu sınıflarda topladığını anlattı.

Ardışıl diyagram ekranda şöyleydi (ekrandan, 00:10:00). Katılımcılar: Actor, `:TaxiAppGUI`, `:Taxi`.

```text
Actor        -> :TaxiAppGUI : Clicks 'Book Taxi' button
:TaxiAppGUI  -> :TaxiAppGUI : bookTaxi()
Actor        -> :TaxiAppGUI : coordinate inputs
:TaxiAppGUI  -> :TaxiAppGUI : findBestMatch(x, y)
:TaxiAppGUI  -> :Taxi       : isAvailable()
:Taxi       --> :TaxiAppGUI : availability status
:TaxiAppGUI  -> :Taxi       : Set the best match as unavailable
:TaxiAppGUI --> Actor       : confirmation message and fare amount
:TaxiAppGUI  -> :TaxiAppGUI : calculateFare()
Actor        -> :TaxiAppGUI : tip amount
:TaxiAppGUI  -> :TaxiAppGUI : calculateDistance()
:TaxiAppGUI --> Actor       : total amount
```

### 2.3 Hocanın eleştirisi: analiz diyagramı eksik

Hoca use case diyagramını görmek istedi; grupta use case de veri akış diyagramı da yoktu. Grup, nesneye yönelik yaklaşımda UML diyagramı varsa use case'e gerek olmadığını sandığını söyledi. Hoca bunu düzeltti:

- Yapısal yaklaşım kullanılıyorsa ve veri akış diyagramı varsa use case olmaz.
- Nesneye yönelik yaklaşımda analiz use case ile yapılır.
- Kısacası "ya veri akış diyagramı ya use case diyagramı olacak".

Sınıf diyagramı ve ardışıl diyagram tasarımı gösterir. Hoca "Bunlar tasarımı gösteriyor, analizi görmek istiyorum" dedi. Bu grubun raporunda analiz aşamasını gösteren bir diyagram yoktu.

Toplantı raporlarında prototip sunumu, müşteri değerlendirmelerinin bir çevrim içi formla toplanması, buna göre prototipin geliştirilmesi, test planının oluşturulması ve son toplantıda testlerin değerlendirilip teslimin yapılması anlatıldı.

## 3. Vatandaş bilgi sistemi: veri akış diyagramı düzeyleri

### 3.1 Sistem ve modüller

İkinci grup vatandaşın kişisel verilerini tek uygulamada görüntülediği bir vatandaş bilgi sistemi geliştirmişti. Giriş TC kimlik numarasıyla yapılıyordu. Raporun ön bilgi kısmında alt modüller şöyleydi (ekrandan, 00:15:00):

- Vergi Sistemi: vatandaşın kayıtlı vergilerinin (fatura, sigorta, varlıklarına ilişkin vergiler vb.) görüntülendiği ve ödendiği modül.
- Askerlik Sistemi: mevcut askerlik durumunun (askerlik çağı öncesi, muaf, tecilli vb.) görüntülendiği ve uygunsa müracaat yapılabildiği modül (tecil bozma).
- İkametgah Sistemi: ikamet adresinin görüntülendiği ve değiştirilebildiği modül.
- Eğitim Sistemi: okuduğu ya da bitirdiği eğitim kurumlarının listelendiği ve öğrenci belgesinin sorgulandığı modül.
- Varlık Sistemi: vatandaşın sahip olduğu varlıkların listelendiği modül.

Grup hem veri akış diyagramlarını hem use case'i hem de UML diyagramlarını çizmişti. Hoca yazılımın Java ile nesneye yönelik hazırlandığını öğrenince "her şey var" diyerek devam etmelerini istedi.

Ekip iki alt gruba ayrılmıştı: sistem analizi ve tasarımı (sistem analisti, proje müdürü) ile uygulama geliştirme (veri tabanı, yazılımcı). Gantt diyagramında analiz, tasarım ve geliştirme-test aşamaları ve her aşamanın sonundaki toplantılar vardı. Grup, baklava biçimli işaretlerin bir sürecin bitip ötekinin başladığını gösterdiğini anlattı (bunlar kilometre taşlarıdır).

Fizibilite kısmında grup her fizibiliteyi ayrı yazmak yerine fizibilite matrisi üzerinden seçtiği sistemi analiz etmişti. Üç sistem önerisi arasından Java ve SQL Server kullanan öneri seçilmişti; kullanılacak yazılımlar ücretsiz olduğu için ekonomik bir sorun görülmemişti. Zaman fizibilitesi Gantt diyagramına göre 58 gündü. Yasal fizibilitede vatandaş bilgilerinin gizliliği öne çıktı ve KVKK kapsamında koruma sağlanacağı belirtildi.

### 3.2 Taslak ve birinci düzey veri akış diyagramı

Taslak diyagramda yalnız Vatandaş ve Vatandaş Bilgi Sistemi vardı: vatandaş sisteme kişisel bilgilerini, güncellenecek veri seçimini ve modül seçimini gönderiyor, sistem de modül bilgisini geri veriyordu.

Birinci düzey veri akış diyagramı ekranda şöyleydi (ekrandan, 00:20:00):

| Süreç | Vatandaştan gelen | Veri deposu ile alışveriş |
|---|---|---|
| 1.0 Üye Girişi | TC Kimlik No (Vatandaş'a Üye Girişi Onayı döner) | D1 Vatandaşlar'a TC Kimlik No |
| 2.0 Modül Görüntüleme | Modül Seçimi (Vatandaş'a Modül Bilgisi döner) | D1 Vatandaşlar'a Modül İsmi, D1'den Modül Bilgisi |
| 3.0 Vergi Ödeme | Vergi Seçimi | D2 Vergiler'e Vergi İsmi, D2'den Ödenecek Tutar |
| 4.0 Tecil Bozma | Askerlik | D3 Askerlik Durumu'ndan Onay; D4 İkametgah'tan Askerlik Şubesi |
| 5.0 İkamet Değişme | Yeni İkametgah | D4 İkametgah'a Yeni İkametgah |
| 6.0 Eğitim Belgesi Sorgulama | Eğitim Kurumu | D5 Eğitim Durumu'na Kurum Adı, D5'ten Belge |

Grup ikinci düzey diyagramlarda her alt işlemi ayrıntılandırmıştı. Hoca birinci düzey ile ikinci düzeyin farkını sordu. Varılan cevap: birinci düzeyde bütün sistem görülür; bir sürecin daha fazla ayrıntısı varsa o ayrıntı ikinci düzeyde gösterilir.

### 3.3 Use case ve eksik aktör

Use case diyagramında yalnız Vatandaş aktörü vardı (üye girişi, modül bilgisi görüntüleme vb.). Hoca başka aktörlerin de olması gerektiğini, vergiyi kime ödediğini, bir görevli ya da yönetici olup olmadığını sordu. Grup müşteriyle konuşup yönetici paneline gerek görmediğini söyledi. Hoca panel olmasa bile vatandaşın vergi ödemesi gibi işlemlerini takip edecek birinin olduğunu belirtti; alt modüllerin her birinin ayrı bir sistem olabileceğini, bunların da dış sistem olarak değerlendirilebileceğini ekledi.

### 3.4 Tasarım ve gerçekleştirme

Yapı diyagramı sade bulundu. Nesneye yönelik tasarımda her modülün ayrı sınıfı vardı; işlemler vatandaş üzerinden yürüdüğü için fonksiyonların çoğu ana sınıfla etkileşiyordu. ER diyagramında beş tablo vardı: vatandaş (ad, soyad, cinsiyet, ikamet, doğum tarihi gibi genel bilgiler), eğitim bilgileri, vergiler, varlıklar ve askerlik. TC kimlik numarası vatandaş tablosunun anahtarıydı ve diğer tablolara bu alanla bağlanılıyordu.

Gerçekleştirme bölümünde (ekrandan, 00:25:00) veri tabanı yönetim sistemi olarak PostgreSQL kullanıldığı, veri bütünlüğü için kısıtların (constraints) tanımlandığı, kodlamanın Java ile yapıldığı ve müşterinin onayıyla komut istemi üzerinden bir arayüz tasarlandığı yazıyordu. Müşteri değerlendirmesinde programın JAR dosyasıyla komut satırından çalıştığı, kullanıcının TC kimlik numarasıyla giriş yapıp varlık, eğitim, askerlik ve vergi modüllerine erişebildiği ve hatalı girdide yönlendirme yapıldığı belirtilmişti.

## 4. Bulut tabanlı oyun abonelik sistemi: yapısal yaklaşım ve yapı diyagramı

### 4.1 Sistem, fizibilite ve proje planı

Üçüncü grup, kullanıcının tek bir abonelik ücretiyle oyun kütüphanesindeki oyunlara fiziksel ya da dijital kopya almadan ve güçlü bir bilgisayara ihtiyaç duymadan bulut üzerinden erişebildiği bir sistem tasarlamıştı. Alt sistemler: hesap oluşturma, kayıtlı hesap girişi, arkadaşlık işlemleri, oyunlara giriş ve oyun tavsiye etme.

Grup gereksinim analizini müşteriyle toplantılar yaparak yaptığını, fizibilitede en çok teknik fizibilite üzerinde durduğunu anlattı. Teknik fizibilite yazılım, donanım ve iletişim fizibilitesinden oluşuyordu; veri tabanı olarak PostgreSQL seçilmişti. Donanım fizibilitesi slaytında sunucu özellikleri listelenmişti (ekrandan, 00:30:00): Dell PowerEdge R740; Intel Xeon Gold 6130 (16 çekirdek, 2,1 GHz, 22 MB önbellek); 64 GB DDR4 ECC RAM (2666 MHz, 24 yuva); 2 TB SATA HDD ve 512 GB NVMe SSD; 10/100/1000 Mbps Ethernet ve 4 adet Gigabit Ethernet bağlantı noktası; 750 W çift güç kaynağı. Hoca bu ayrıntıya gerek olmadığını söyledi.

Ekonomik fizibilitede başlangıç ve aylık giderler (yazılım, sunucu, router, bilgisayar, çalışan ücretleri) ile abonelik gelirleri hesaplanmış, altıncı ayda başa baş noktasına gelineceği bulunmuştu. Hoca bu grubun yalnız gideri değil geliri de düşündüğünü olumlu karşıladı.

Zaman fizibilitesi için Gantt diyagramı MS Project ile çizilmiş, PERT diyagramı Gantt'tan çıkarılmıştı. Grup Gantt'ın faaliyetleri ve sürelerini görsel olarak gösterdiğini, PERT'in belirsizlikleri ve bağımlılıkları dikkate aldığını söyledi. Süreç modeli olarak sürekli geri beslemeli yinelemeli şelale modeli seçilmişti. Plan ekip oluşturma, proje başlangıcı, problem tanımı, fizibilite, genel tasarım, ayrıntılı tasarım ve gerçekleştirme adımlarından oluşuyordu; sistem bittikten sonra 90 günlük bir bakım dönemi de eklenmişti. Kaynak atamaları yapılmış, modül bitimlerindeki toplantılar kilometre taşı olarak işaretlenmişti. Hoca kilometre taşlarının gösterilmesini ve alternatif sistemleri karşılaştıran fizibilite matrisinin hazırlanmasını beğendi.

### 4.2 Analiz: veri akış diyagramı

Grup yapısal bir yaklaşımla çalışmıştı. Hoca bunun üzerine doğrudan veri akış diyagramına geçmelerini istedi. Diyagramlar Visual Paradigm ile çizilmişti; kullanıcı bilgileri, arkadaşlık işlemleri ve oyunu oynamak için kuyruğa alma gibi süreçler gösterildi. Hoca veri akış diyagramlarını güzel buldu.

### 4.3 Tasarım: ER diyagramı ve yapı diyagramı

Yapısal programlama yapıldığı için tasarımda ER diyagramı ve yapı diyagramı çizilmişti. ER diyagramı veri nesneleri (varlıklar) arasındaki ilişkileri ve özellikleri gösteriyordu. Varlıklar: kullanıcı, ödeme bilgisi, oyun, arkadaşlık ve kullanıcının oyunları. Kullanıcının nitelikleri ad, soyad, kullanıcı kimliği, takma ad, şifre, e-posta ve kayıt tarihi gibi alanlardı.

Yapı diyagramı ekranda şöyleydi (ekrandan, 00:35:00):

```text
Ana modül (sistem)
├── Giriş Ekranı        [yukarı: Kullanıcı Bilgileri (veri), aşağı: Doğrulama (kontrol)]
│   └── Kayıt Olma Penceresi        [yukarı: Kullanıcı Bilgileri, aşağı: Onay]
│       └── Kullanıcı Kaydı Veritabanı   [yukarı: Kayıt Bilgileri, aşağı: Kayıt Onayı]
└── Ana Pencere          [aşağı: Profil Bilgisi (veri)]
    ├── Oyun Seçme Penceresi        [Oyun Bilgileri]
    │   └── Oyunlar Listesi Veritabanı   [yukarı: Oyun Bilgisi, aşağı: Doğrulama]
    └── Arkadaş Ekleme Penceresi    [Arkadaş Bilgileri]
        └── Arkadaş Listesi Veritabanı   [yukarı: Arkadaş Bilgisi, aşağı: Ekleme Onayı]
Giriş Ekranı ....(noktalı çizgi, Profil Bilgisi).... Ana Pencere
```

Grup yapı diyagramının yapısal öğeler arasındaki ilişkileri ve sistemin mimarisini, ana modül ile alt modüller arasındaki veri akışını gösterdiğini söyledi. Hoca diyagramda döngü olup olmadığını sordu; grup döngüye gerek görmediğini, yalnız giriş ekranı ile ana pencere arasında bir bağlantı kurduğunu söyledi.

> **Ek bilgi (derste anlatılmadı):** Yapı diyagramında oklar üzerindeki içi boş daireli küçük oklar modüller arasında taşınan veriyi (data couple), içi dolu daireli oklar ise kontrol bilgisini ya da bayrağı (control flag) gösterir. Ekrandaki diyagramda "Doğrulama", "Onay" ve "Ekleme Onayı" dolu daireyle, "Kullanıcı Bilgileri" ve "Oyun Bilgisi" boş daireyle çizilmiştir. Döngü (tekrar) genellikle birden çok modül çağrısını saran eğri bir okla, seçim (koşullu çağrı) ise elmas simgesiyle gösterilir.

### 4.4 Veri tabanı ve müşteri değerlendirmesi

Veri tabanında dört tablo vardı: kullanıcı, arkadaşlık, kullanıcı-oyun ve oyun. Kullanıcı tablosunda e-posta ve takma ad alanlarına tekil olma (unique) kısıtı konmuştu. Arkadaşlık tablosu iki kullanıcı arasındaki ilişkiyi tutuyor ve üç durum alıyordu: onay bekliyor, arkadaş, engelli. Kullanıcı-oyun tablosu kullanıcının hangi oyunları oynadığını ve oynama süresini tutuyordu. Oyun tablosunda oyun adı, eklenme tarihi ve kategori vardı; oyun tavsiyesi kategoriye göre yapılıyordu.

Hoca müşteri değerlendirmesinin yanlış anlaşıldığını belirtti: değerlendirme geliştiricinin kendi değerlendirmesi değil, projeyi isteyen müşteri konumundaki kişinin sonucu nasıl gördüğüdür.

## 5. Futbol kulübü ve akademisi yönetim sistemi: nesneye yönelik analiz ve tasarım

### 5.1 Problem tanımı ve toplantılar

Problem tanımı slaytı şöyleydi (ekrandan, 00:40:00): futbol kulüpleri ve akademiler sporcuların yeteneklerini geliştirdiği, eğitim aldığı ve rekabetçi ortamlarda müsabakalara katıldığı kurumlardır; bu kurumların yönetimi karmaşıktır. Tanımlanan problemler:

- Üye yönetimi: kulüp ve akademi üyelerinin (sporcular, antrenörler, sağlık ekibi vb.) kaydedilmesi, takip edilmesi ve bilgilerinin güncellenmesi.
- Takım yönetimi: farklı yaş gruplarındaki takımların oluşturulması, teknik direktör ya da antrenör kaydı.
- Finans yönetimi: bütçe planlaması, gelir ve gider takibi.

İlk toplantıda sisteme yönetici, koç ve oyuncu olmak üzere üç farklı kullanıcı türünün gireceği, her birinin hangi verilere erişeceği belirlenmiş; sistemin kurulacağı ofiste teknik inceleme yapılmış, bilgisayar ve yeterli hızda router olmadığı görülmüştü. İkinci görüşmede müşteri performanstan memnun kalmış ama arayüz olmadığı için kullanımın zor olduğundan yakınmış; sonraki sürüm için arayüz tasarlanmasına karar verilmişti. Hoca grubun bilgiyi nasıl topladığını, kulüp yönetimiyle ilgili birinden bilgi alıp almadığını sordu; grup kendi bildiklerinden yola çıktığını söyledi.

### 5.2 Fizibilite ve zaman planı

Teknik fizibilitede sistemin nesneye yönelik yaklaşımla programlanacağı ve arka planın Java ile geliştirileceği yazılmıştı. Ekonomik fizibilitede giderler sunucu, router, bilgisayar ve yazılım fiyatlarıydı; gelir olarak başlangıçta 30 öğrencinin her birinden 500 dolar üyelik ücreti alınacağı varsayılmıştı. Bu, $30 \times 500 = 15000$ dolarlık bir başlangıç geliri demektir (ara adım eklendi).

Zaman fizibilitesi MS Project ile hazırlanan Gantt diyagramıyla yapılmıştı (ekrandan, 00:45:00):

| WBS | Görev | Süre | Başlangıç | Bitiş |
|---|---|---|---|---|
| 0 | Futbol Akademisi Sistemi | 31 gün | 15-04-23 | 22-05-23 |
| 1 | Analiz | 6 gün | 15-04-23 | 22-04-23 |
| 1.1 | Fizibilite Çalışması | 4 gün | 15-04-23 | 19-04-23 |
| 1.2 | Gereksinimlerin Belirlenmesi | 3 gün | 19-04-23 | 21-04-23 |
| 1.3 | Analiz Bitimi Toplantı | 0 gün | 22-04-23 | 22-04-23 |
| 2 | Tasarım | 10 gün | 23-04-23 | 04-05-23 |
| 2.1 | Ön Tasarım | 3 gün | 23-04-23 | 25-04-23 |
| 2.2 | Ayrıntılı Tasarım | 5 gün | 28-04-23 | 03-05-23 |
| 2.3 | Tasarım Bitimi Toplantı | 0 gün | 04-05-23 | 04-05-23 |
| 3 | Kodlama ve Test | 13 gün | 07-05-23 | 21-05-23 |
| 3.1 | Kodlama | 10 gün | 07-05-23 | 18-05-23 |
| 3.2 | Sistem Testi | 4 gün | 17-05-23 | 20-05-23 |
| 3.3 | Kullanıcı Testi | 2 gün | 20-05-23 | 21-05-23 |
| 4 | Proje Teslim Toplantısı | 0 gün | 22-05-23 | 22-05-23 |

Süresi 0 gün olan toplantılar kilometre taşlarıdır. Sosyal fizibilitede benzer üyelik sistemlerinin akademilerde kullanıldığı ve internet kullanım oranının yüksekliği; yasal fizibilitede üyelerin paylaştığı kişisel verilerin korunacağı; yönetim fizibilitesinde sistemin yönetimin isteği ve desteğiyle geliştirildiği belirtildi. Fizibilite matrisinde iki sistem önerisi karşılaştırıldı: daha üst düzey bilgisayarla 15.800 dolar, standart bilgisayarla 15.000 dolar; süre 31 ya da 32 gün; dil olarak nesneye yönelik programlamayı destekleyen Java, C# ya da C++.

### 5.3 Gereksinim analizi ve veri toplama

Gereksinim analizi, ürün geliştirmede paydaşların ihtiyaçlarını anlamak için yapılan görev ve faaliyetlerden oluşur; projenin başarısı büyük ölçüde ona bağlıdır. Fizibilite adımında elde edilen bilgiler incelenir, var olan kaynaklar gözden geçirilir. Grup veri toplama için bir anket örneği hazırlamıştı: sistem kurumsal bir işletmede kullanılacağı için sorular konu hakkında önceden bilgilendirilmiş yönetici ve çalışanlara sorulacaktı. Mülakat önce 2-3 açık uçlu soruyla başlayıp ardından çoktan seçmeli sorularla devam edecek şekilde (grubun deyişiyle tümden gelim düzeninde) kurgulanmıştı; amaç mülakatın kolay başlamasıydı.

Use case diyagramında aktörler menajer, koç ve oyunculardı. Her use case için bir kullanım senaryosu belgesi hazırlanmıştı.

### 5.4 Kavramsal sınıf diyagramı

Kavramsal sınıf diyagramı, iç tasarım ayrıntısı olmadan gereksinimleri karşılayacak sınıfları, niteliklerini ve sınıflar arası bağlantıları gösterir; tasarıma geçmeden önceki ilk çizimdir. Ekrandaki diyagram (ekrandan, 00:50:00):

| Sınıf | Nitelikler |
|---|---|
| Coach | contract, salary |
| Player | contract, age, nation, foot |
| Takim | expenses, income |
| Trainer | salary, contract, field |
| Medic | salary, field |
| Manager | (nitelik yazılmamış) |

İlişkiler:

- Takim (1) ile Player (*): bir takımda çok oyuncu.
- Takim (1) ile Trainer (*) ve Medic (*): bir takımda çok antrenör ve sağlıkçı.
- Takim ile Coach (1): takımın bir koçu.
- Coach'tan Takim'a kesikli bağlantı "Player add/remove"; Coach'tan Player'a kesikli bağlantı "Set Position".
- Manager'dan Takim'a kesikli bağlantı "Set Coach/Medic | Extend Contracts" ve "Display Expenses".

### 5.5 Sınıf diyagramı ve ardışıl diyagramlar

Tasarımdaki sınıf diyagramında oyuncular profesyonel oyuncular ve öğrenci oyuncular olarak ikiye ayrılıyordu: öğrenci oyuncular akademiye ücret ödüyor, profesyonel oyunculara maaş veriliyordu. Ayrıca koç (teknik direktör), yönetici (menajer), antrenör ve sağlıkçı sınıfları vardı.

Üç ardışıl diyagram çizilmişti:

- Menajer: koç, antrenör ve sağlıkçı atama; koç, antrenör ve oyuncu sözleşmesini uzatma; giderleri ve gelirleri görüntüleme.
- Antrenör: takıma oyuncu ekleme ve silme, oyuncuyu adıyla arama, oyuncunun pozisyonunu belirleme, mevcut oyuncuları listeleme, şu anda oynaması uygun olmayan oyuncuları listeleme.
- Oyuncu: kişisel verileri, aylık kazancı ve borç durumunu görüntüleme.

Hoca grubun nesneye yönelik tasarım yaptığını, buna uygun olarak use case, kavramsal sınıf diyagramı, sınıf diyagramı ve ardışıl diyagramlarının bulunduğunu teyit etti.

## 6. Polis merkezi kayıt sistemi: ekonomik fizibilitede fayda

### 6.1 Problem ve gereksinimler

Problem tanımı slaytı (ekrandan, 00:55:00): nüfus artışıyla vaka sayısı artmış; polis merkezi hem organizasyonu ve bilgiye ulaşmayı kolaylaştırmak hem de güvenliği sağlamak için belgeleri sanal ortamda saklama kararı almıştır. Fiziksel arşiv bilgiye ulaşımı zorlaştırır ve zaman kaybı yaratır. Personel, vaka, suçlu, ihbar, bölge ve devriye bilgileri bir veri tabanında saklanıp web sitesinden erişilebilir olmalıdır. Yönetici girişiyle veriler değiştirilebilmeli, personel girişiyle yalnız devriye görüntüleme ve ihbar etme yapılabilmelidir.

Hoca gereksinimleri gerçek kişilerle konuşarak toplayıp toplamadıklarını sordu; grup gerçek kişilerle görüşmemişti. Grup sistem basit olduğu için tek bir toplantı raporu hazırlamıştı. Toplantıda alınan gereksinimler: suçlu, bölge, personel, devriye ve vakalar için yöneticinin bilgi ekleyip düzenleyip silebileceği liste sayfaları; ihbar listesi sayfasında ihbar numarasıyla arama, gönderen personel, başlık ve bölge bilgisi; her liste öğesinden ayrıntı sayfasına geçiş (ör. bir suçlunun bağlı olduğu vakalar); personel ihbar sayfasında başlık ve metinle ihbar gönderme; sitenin iki ayda hazır olması. Teknik kararlar: ön yüz için HTML, CSS ve JavaScript, arka uç için JavaScript, kodun çalıştırılması ve dosyaların yayımlanması için bir bulut hizmeti, veri tabanı için PostgreSQL tabanlı bir bulut veri tabanı.

### 6.2 Fizibilite ve fayda tartışması

Teknik fizibilite slaytı (ekrandan, 01:00:00): sistem fonksiyonel programlamayla, ön yüzde ve arka yüzde JavaScript kullanılarak bir web sitesi olarak gerçekleştirilecek; polis istasyonunda web sitesini görüntüleyebilen bilgisayarlar zaten vardır; proje tamamen bulutta çalışacağı için sunucuya ihtiyaç yoktur.

Ekonomik fizibilitede yazılım araçları ücretsizdi; aylık maliyet bulut hizmeti için yaklaşık 20 dolar ve veri tabanı için yaklaşık 25 dolardı. Yazılım geliştirme maliyeti yaklaşık 10.000 dolardı. İki yıllık toplam maliyet:

$$10000 + 24 \times (20 + 25) = 10000 + 1080 = 11080 \text{ dolar}$$

Grup bunu önce "yaklaşık 11 bin", sonra "11.080 dolar" olarak verdi; iki değer tutarlıdır (hesap python ile doğrulandı).

Hoca ekonomik fizibilitenin yalnız giderden ibaret olup olmadığını sordu. Grup gelir kısmının eksik olduğunu, kamu sistemi olduğu için gelir beklemediğini söyledi. Hoca "Maliyet var ama fayda ne?" diye sordu; bir öğrencinin "halkın güvenliği" cevabını kabul etti: gelir olmasa bile sistemin bir faydası tanımlanmalıdır.

> **Hocanın vurgusu:** Ekonomik fizibilite denince gelir ve gider, yani maliyete karşılık fayda anlaşılır. Yalnız harcamaları yazmak yetmez.

Zaman fizibilitesinde Gantt diyagramına göre ön hazırlık, sistem analizi ve tasarımı, kodlama ve test aşamalarından oluşan yaklaşık 55 günlük bir süre öngörülmüştü. Sosyal fizibilitede kullanıcıların benzer arayüzlü sistemleri daha önce kullanmış olması, yönetim fizibilitesinde projenin polis merkezi yönetimiyle görüşülerek başlatılması, yasal fizibilitede müşterinin sağladığı yasal düzenlemelere uyum ele alındı.

Fizibilite değerlendirme tablosu (ekrandan, 01:05:00):

| Değerlendirme | Puan |
|---|---|
| Teknik fizibilite | 8 |
| Ekonomik fizibilite | 7 |
| Zaman fizibilitesi | 4 |
| Sosyal fizibilite | 6 |
| Yönetim fizibilitesi | 3 |
| Yasal fizibilite | 5 |
| Gereksinim Analizi | 40 |
| Sistem Tasarımı | 30 |

Grup teknik fizibiliteye mevcut teknolojinin gereken işlevleri karşılayabilmesi nedeniyle yüksek, yönetim fizibilitesine sistemi yönetmenin yüksek koordinasyon gerektirmesi nedeniyle düşük puan verdiğini açıkladı. Puan ölçeğinin nasıl seçildiği sunumda açıklanmadı.

### 6.3 Yaklaşım ile diyagramların uyumsuzluğu

Hoca grubun nesneye yönelik mi yapısal mı çalıştığını sordu. Grup yapısal yaklaşımla kodladığını, ama use case, kullanım senaryoları, veri akış diyagramları, yapı diyagramı ve ER diyagramı çizdiğini söyledi. Hoca şu değerlendirmeyi yaptı:

- Use case çizildiyse nesneye yönelik çalışmak daha uygundur.
- Yapısal yaklaşımla çalışıldıysa yalnız veri akış diyagramları, yapı diyagramı ve veri tabanı tasarımı verilmeliydi.
- Use case'e gerek yoktu, çünkü analiz veri akış diyagramıyla verilmişti. Ardışıl diyagram da zaten yoktu.

Hoca "Herkes her şeyin farkında ama onu anlamak istiyorum" diyerek amacının ekibin yaklaşım-diyagram ilişkisini kavrayıp kavramadığını görmek olduğunu belirtti.

## 7. Çevrim içi yemek siparişi sistemi: kilometre taşı ve diyagram seçimi

### 7.1 Sistem ve veri akış diyagramları

Bu grup restoranları bir araya getiren, menüden seçim yapılıp adrese kuryeyle teslim edilen bir çevrim içi yemek siparişi uygulaması geliştirmişti. Toplantıda uygulamanın tanıtımı, özellikleri (restoran seçme, menüden seçim, sipariş verme), arayüz tasarımı, temel fonksiyonların kodlanması ve pazarlama (reklam, promosyon, indirim) konuşulmuştu.

Taslak veri akış diyagramında iki dış varlık vardı: çalışan ve müşteri. Müşteri restoran bilgi sisteminden menü alıp ödeme yapıyor, çalışan malzeme ya da ürün değişikliği yapıp mevcut durumu öğreniyordu.

Birinci düzey veri akış diyagramı (ekrandan, 01:15:00):

| Süreç | Girdi akışı | Çıktı akışı |
|---|---|---|
| 1.0 Menü Yönetim Kaydı | Çalışan'dan Ürün Ekleme/Çıkarma | D1 Menü'ye Menü Değişiklikleri |
| 2.0 Ürün Stok Sistemi | Çalışan'dan Ürün Eksiltme/Artırma; D2 Depo'dan Mevcut Ürün Sayısı | D2 Depo'ya Mevcut Ürün Sayısı |
| 3.0 Satış Sistemi | Müşteri'den İstenilen Ürünler; D1'den Mevcut Ürünler; D3 Kurye listesi'nden Kuryeler; D2'den Mevcut Ürün Sayısı | Müşteri'ye Teslim Edilen Ürünler |
| 4.0 Restoran Seçimi | Müşteri'den Tercih Edilen Restoran; D1'den Mevcut Ürünler | Müşteri'ye Menüler |

Diyagramda ayrıca D4 Restoranlar deposundan Müşteri'ye doğrudan "Mevcut Restoranlar" akışı çizilmişti.

> **Ek bilgi (derste anlatılmadı):** Veri akış diyagramı kurallarına göre bir veri deposu doğrudan bir dış varlığa bağlanmaz; depo ile dış varlık arasındaki her akış bir süreçten geçmelidir. Ekrandaki D4 Restoranlar ile Müşteri arasındaki doğrudan akış bu kurala uymaz; akış büyük olasılıkla 4.0 Restoran Seçimi süreci üzerinden çizilmeliydi. Hoca derste bu noktaya değinmedi.

Hoca grubun hangi yaklaşımla çalıştığını sordu; grup nesneye yönelik çalıştığını ve C# kullandığını söyledi. Hoca bu durumda use case diyagramı mı veri akış diyagramı mı olduğunu sordu. Grup use case'in de olduğunu, sınıf ve ardışıl diyagramların ise ekipten ayrılan bir üye nedeniyle hazırlanamadığını söyledi.

### 7.2 Kilometre taşı nedir?

Hoca Gantt diyagramının nerede hazırlandığını ve kilometre taşları (milestone) olup olmadığını sordu, ardından "Milestone nedir?" diye sınıfa yöneltti. Öğrencilerden gelen "kilit bir işlem" ve "yapılmadan ilerlenemeyecek işlem" cevaplarını kabul etmedi. "Nerede olduğumuzu belirten işaretler" cevabına yakın bir tanım verdi: kilometre taşı, sürecin önemli dönüm noktalarıdır; orada durulup geriye bakılır, "buraya kadar nasıl geldim" diye değerlendirilir.

Hoca bunu hayattan bir benzetmeyle açıkladı: liseye giriş sınavı, üniversiteye başlama ve üniversiteyi bitirme bir insanın kilometre taşlarıdır. Her birinde "buraya kadar ne yaptık, bundan sonra ne yapacağız" sorusu sorulur. Yazılım ve sistem geliştirmede de durum aynıdır: analiz bittiğinde durulur, iyi bir yerde olunup olunmadığına bakılır ve tasarıma nasıl başlanacağı planlanır.

> **Ek bilgi (derste anlatılmadı):** Gantt diyagramlarında kilometre taşları genellikle süresi sıfır olan görevler olarak tanımlanır ve baklava (elmas) simgesiyle gösterilir. Bu derste sunulan Gantt diyagramlarında aşama sonu toplantıları bu biçimde işaretlenmişti.

### 7.3 Final için diyagram seçimi

Use case diyagramına geçilirken hoca bütün sınıfa şu soruları yöneltti: yapısal yaklaşımda analiz için hangi diyagramlar, tasarım için hangi diyagramlar çizilir; nesneye yönelik yaklaşımda analizde ve tasarımda hangi diyagramlar çizilir?

> **Hocanın vurgusu:** Bunlar önemlidir; diyagramlar ekibin ortak anlaşma dilidir. Bunları şekil olsun diye değil, anlamlı çizmek gerekir. Sınav için bunları çalışın.

Use case diyagramı ekranda şöyleydi (ekrandan, 01:20:00):

- Aktör Çalışan:
  - "Ürün bilgisi görüntüle" ile bağlı; bu kullanım durumu "Ürün ekle", "Ürün sil" ve "Ürün bilgisi güncelle" ile ilişkili.
  - "Depo bilgisi görüntüle" ile bağlı; bu kullanım durumu "Ürün miktarı azalt" ve "Ürün miktarı arttır" ile ilişkili.
- Aktör Müşteri: "Restoran seç" ve "Ürün seç".

### 7.4 Yapı diyagramı ve ER diyagramı

Grubun yapı diyagramında kullanıcı restoranları listeliyor, uygulama restoran listesini gönderiyor, veri tabanı restoran bilgisini uygulamaya gönderiyordu. Hoca yapı diyagramının anlamını şöyle açıkladı: program çalışırken akış her zaman düz değildir, dallanmalar olur; yapı diyagramı modüllerin çalışma sırasının nasıl olacağını gösterir. Bu diyagramı normal yapı diyagramından uzak buldu. Diyagramı hazırlayan öğrenci bütün işlemlerin sırayla yürüdüğünü düşündüğü için dallanma koymadığını söyledi. Hoca işlemler sıralı olsa bile dallanmaların soldan sağa doğru gösterildiğini belirtti.

ER diyagramında kullanıcı (ad, soyad, kimlik, telefon), sipariş, restoran ve menü varlıkları vardı. Kodlama C# ile, veri tabanı SQL Server ile yapılmıştı; tablolar kullanıcı, sipariş, kurye, menü ve restorandı. Hoca ER diyagramında kurye tablosunun eksik olduğunu fark etti.

Müşteri değerlendirmesi için hoca, var olan ticari uygulamalarla karşılaştırma yapılabileceğini, "orada şöyle oluyor ama biz amatör bir program olduğu için basitleştirdik" gibi bir değerlendirme yazılabileceğini söyledi. Grup, kuryenin canlı konumdan takibi gibi özelliklerin kendi sistemlerinde olmadığını belirtti.

## 8. İnsan kaynakları yönetim sistemi: düzeyleri karışan veri akış diyagramı

Son grup Python ile bir insan kaynakları yönetim sistemi geliştirmişti; veri tabanı olarak kullanıcıların kolayca erişip paylaşabilmesi için bir Excel dosyası kullanılmıştı. Toplantılar çevrim içi bir sohbet platformunda yapılmıştı. Gantt diyagramında planlama, sistem analizi, tasarım, gerçekleştirme ve test aşamaları vardı.

Taslak veri akış diyagramı elle çizilmişti (ekrandan, 01:30:00): Excel dosyası/veri tabanından ana fonksiyona çalışan bilgileri geliyor; ana fonksiyon yüz tanıma modülünden tanınmış görüntüyü, maaş yönetimi modülüne çalışan bilgisini, belge üretim modülüne çalışan bilgisini gönderiyor; belge üretimi çalışana e-posta gönderiyor; filtrelenmiş çalışanlar arayüze, oradan yöneticiye gidiyor. Hoca taslak diyagramda tek bir sistemin ve dış kaynakların bulunması gerektiğini hatırlattı ve diyagramdakilerin kaynak olup olmadığını sordu; grup alt sistemlerini yazdığını söyledi.

Birinci düzey diyagramlar alt sistemler için ayrı ayrı çizilmişti. Belge üretim diyagramında ana fonksiyondan çalışan kimliği alınıyor, veri çerçevesinde (data frame) o çalışan bulunuyor, e-posta bilgileri alınıp bir şablon dolduruluyor ve SMTP sunucusu üzerinden gönderiliyordu. Hoca bu diyagramın "ne ikinci düzey ne birinci düzey" olduğunu, iki düzeyin karışımı olup kurallara uymadığını söyledi. İkinci düzeyde belge üretiminin komut satırı arayüzü ayrıntılandırılmıştı: veri çerçevesinde arama yapılıp istenen filtreyle çalışan satırları çıkarılıyordu.

Yapı diyagramında filtreleme modülünden filtrelenmiş veri çerçevesinin görüntüleme modülüne gittiği, ana modülden görüntü dosyasının yüz tanıma modülüne gittiği, yüz tanıma modülünün önceden eğitilmiş model dosyalarını model eğitimi modülünden aldığı gösterildi. ER diyagramında tek bir varlık vardı: çalışan (kimlik, departman, maaş, iş tanımı gibi alanlar). Kodlama yapısal yaklaşımla Python'da yapılmış, veriler Excel'den okunup işlendikten sonra yine Excel'e yazılmıştı. Müşteri değerlendirmesinde komut satırı arayüzünün pek kullanışlı olmadığı, arayüzün web ya da masaüstüne taşınmasının daha iyi olacağı belirtilmişti.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:08:49 ve 00:10:08): Nesneye yönelik çalışan bir grup yalnız sınıf diyagramı ve ardışıl diyagram sunuyor. Analiz hangi diyagramla gösterilmeliydi?

> **Cevap (derste verildi):** Sınıf ve ardışıl diyagram tasarımı gösterir. Nesneye yönelik yaklaşımda analiz use case (kullanım senaryosu) diyagramıyla gösterilir. Yapısal yaklaşımda ise analiz veri akış diyagramıyla yapılır; ikisi birlikte çizilmez: "ya veri akış diyagramı ya use case diyagramı olacak."

**Soru 2** (derste sözlü, 00:20:27): Birinci düzey veri akış diyagramı ile ikinci düzey arasındaki fark nedir?

> **Cevap (derste verildi):** Birinci düzeyde bütün sistem, yani bütün ana süreçler, veri depoları ve dış varlıklar görülür. Bir sürecin daha fazla ayrıntısı varsa o süreç ikinci düzeyde ayrı bir diyagramla açılır.

**Soru 3** (derste sözlü, 00:35:28): Yapı diyagramınızda hiç döngü yok muydu?

> **Cevap (öğrenci):** Döngüye gerek görülmedi; yalnız giriş ekranı ile ana pencere arasında bir bağlantı kuruldu. Hoca bu cevabı kabul etti.

**Soru 4** (derste sözlü, 01:00:48 ve 01:01:27): Ekonomik fizibilite yalnız giderden mi oluşur? Gelir beklemeyen bir sistemde maliyete karşılık fayda nedir?

> **Cevap (derste verildi):** Ekonomik fizibilite gelir ve gideri, yani maliyete karşılık faydayı kapsar. Gelir beklemeyen bir polis merkezi sisteminde fayda, örneğin halkın güvenliğidir.

**Soru 5** (derste sözlü, 01:06:00 ve 01:07:48): Yapısal yaklaşımla kodlanan bir sistemde hangi diyagramlar verilmelidir?

> **Cevap (derste verildi):** Analizde veri akış diyagramları; tasarımda yapı diyagramı ve veri tabanı tasarımı (ER diyagramı). Use case'e gerek yoktur; use case çiziliyorsa nesneye yönelik çalışmak daha uygundur.

**Soru 6** (derste sözlü, 01:17:24): Milestone (kilometre taşı) nedir?

> **Cevap (derste verildi):** Kilit işlem ya da yapılmadan ilerlenemeyen iş değildir. Sürecin önemli dönüm noktasıdır; orada durup "buraya kadar nasıl geldim, bundan sonra ne yapacağım" diye bakılır. Hayattaki örnekleri liseye giriş, üniversiteye başlama ve mezuniyettir; sistem geliştirmede örneğin analizin bitişidir.

**Soru 7** (derste sözlü, 01:19:25): Yapısal yaklaşımda analiz ve tasarım için hangi diyagramlar çizilir? Nesneye yönelik yaklaşımda analiz ve tasarım için hangi diyagramlar çizilir?

> **Çözüm (derste bu oturumda toplu cevap verilmedi; hocanın sunumlar sırasındaki açıklamalarından derlendi):**
>
> - Yapısal yaklaşım, analiz: veri akış diyagramları (taslak, birinci düzey, ikinci düzey).
> - Yapısal yaklaşım, tasarım: yapı diyagramı ve veri tabanı tasarımı (ER diyagramı).
> - Nesneye yönelik yaklaşım, analiz: use case diyagramı ve kullanım senaryoları; kavramsal sınıf diyagramı.
> - Nesneye yönelik yaklaşım, tasarım: ardışıl (sequence) diyagram ve sınıf diyagramı (sürekli saklanacak veri için ER diyagramı).

**Soru 8** (derste sözlü, 01:20:45): Yapı diyagramı neyi gösterir ve dallanmalar nasıl çizilir?

> **Cevap (derste verildi):** Yapı diyagramı modüllerin çalışma sırasını ve aralarındaki akışı gösterir. Program her zaman düz akmaz, dallanmalar olur; işlemler sıralı olsa bile dallanmalar soldan sağa doğru gösterilir.

**Soru 9** (derste sözlü, 01:29:55): Taslak veri akış diyagramında neler bulunur?

> **Cevap (derste verildi):** Yalnız tek bir sistem ve onunla veri alışverişi yapan dış kaynaklar (dış varlıklar) bulunur. Alt sistemler taslak diyagramda değil, birinci düzeyde süreç olarak gösterilir.

## Dersin Toparlaması

Bu derste dönem boyunca işlenen sistem analizi ve tasarımı süreci, öğrenci projeleri üzerinden baştan sona tekrar edildi: ön inceleme ve toplantı raporları, fizibilite türleri, Gantt ve PERT ile zaman planı, analiz ve tasarım diyagramları, gerçekleştirme, test ve müşteri değerlendirmesi. Hocanın sunumlarda en çok üzerinde durduğu nokta, diyagramların seçilen yaklaşımla uyumlu olmasıydı. Yapısal yaklaşımda analiz veri akış diyagramlarıyla, tasarım yapı diyagramı ve ER diyagramıyla yapılır. Nesneye yönelik yaklaşımda analiz use case ile, tasarım ardışıl diyagram ve sınıf diyagramıyla yapılır. Veri akış diyagramı ile use case aynı projede birlikte gerekmez.

Bunun yanında ekonomik fizibilitenin maliyet kadar faydayı da içermesi gerektiği, kilometre taşının sürecin dönüm noktası olduğu, veri akış diyagramı düzeylerinin karıştırılmaması ve yapı diyagramında dallanmaların gösterilmesi vurgulandı. Hoca final sınavı için iki yaklaşımda analiz ve tasarım aşamalarında hangi diyagramların çizildiğini çalışmayı önerdi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
