# Ders 13 Genişletilmiş Notu: Proje Sunumları: Sipariş İşleme, Ticari Otomasyon ve İnsan Kaynakları Sistemlerinde Fizibilite ve Tasarım

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Yapısı: Yönetim Bilgi Sistemi Proje Sunumları
- 2. Birinci Proje: Sipariş İşleme Sistemi
- 3. İkinci Proje: Ticari Otomasyon Sistemi
- 4. Üçüncü Proje: İnsan Kaynakları Yönetim Bilgi Sistemi
- 5. Hocanın Genel Değerlendirmesi: Alternatif Fizibilite Tablosu
- Örnek Sorular

## 1. Dersin Yapısı: Yönetim Bilgi Sistemi Proje Sunumları

Bu ders, dönem boyunca hazırlanan yönetim bilgi sistemi projelerinin sunumlarına ayrıldı. Gruplar bir işletme fonksiyonu için (sipariş işleme, ticari otomasyon, insan kaynakları) küçük bir bilgi sistemi geliştirdi ve bunu bir rapor ve sunumla anlattı. Sunumların ortak iskeleti, dönem içinde derste işlenen sistem geliştirme adımlarını izliyordu:

- Sistemin amacı ve kapsamı.
- Piyasadaki benzer hazır yazılımların incelenmesi (en az üç ürün).
- Fizibilite analizleri: teknik, zaman, ekonomik, yasal, yönetim (bazı gruplarda iletişim).
- Risk analizi tablosu.
- Gereksinim analizi: işlevsel ve işlevsel olmayan gereksinimler, kullanıcı arayüzü, kullanım senaryoları.
- Tasarım modelleri: UML sınıf, kullanım durumu, veri akış, durum ve ER diyagramları.
- Uygulamanın canlı gösterimi.

Hoca her sunumdan sonra özellikle bir noktaya döndü: hazır ürünlerle kendi ürünün aynı tabloda karşılaştırılması. Bu nedenle not, her projeyi bu iskelete göre anlatıp sonunda hocanın değerlendirmesini toplar.

## 2. Birinci Proje: Sipariş İşleme Sistemi

### 2.1 Hazır sipariş işleme yazılımlarının incelenmesi

Grup, sipariş işleme sistemlerinin her birinin kendine özgü avantajları ve dezavantajları olduğunu, bir şirketin kendine en uygun sistemi seçerken temel ihtiyaçlarını esas alması gerektiğini belirterek başladı. Üç ürün incelendi.

**NetSuite.** Gerçek mağaza, çevrim içi mağaza ve başka kanallardan gelen siparişleri işleyebilen bir sipariş yönetim sistemidir; sunumda Oracle'ın ürünü olduğu söylendi. Slayttaki artı ve eksiler şöyleydi (ekrandan, 00:05:00):

- Artılar: muhasebe, ERP, envanter, e-ticaret gibi birçok kategoriyi kapsar; çok işlevsel ve kişiselleştirilebilir; güvenilirdir ve kesintisiz hizmet sağlar; kurulum aşaması çok az zaman alır.
- Eksiler: yazılım bazı kişilere karmaşık gelebilir, bu yüzden eğitim sırasında ekstra dikkat ister; küçük iş yerleri için fazla pahalı olabilir.

Sunumcu, karmaşıklığın aslında çok işlevli ve kişiselleştirilebilir olmanın bir bedeli olduğunu vurguladı: kapsam arttıkça arayüz de ağırlaşır.

**TradeGecko.** Birden çok satış kanalı ve sipariş karşılama sağlayıcısı kullanan işletmeler için sipariş ve envanter yönetimi yazılımıdır. Arayüzü NetSuite'e göre daha sade ve basittir.

- Artılar: tam envanter kontrolü; dünya genelinde esnek ödeme işlemleri; e-ticaret çözümleriyle güçlü entegrasyonlar; ürün ekleme ve ilişki yönetiminde hızlı ve rahat kullanım.
- Eksiler: POS (satış noktası) desteği olmadığı için yüz yüze satışları yönetmede zayıftır; malzeme listesi ve harmanlama gibi üretim döngüleri için tasarlanmadığından üreticiler platformu kullanışlı bulmayabilir; stoksuz satışı desteklemez.

**ShipBob.** E-ticaret işletmelerinin envanteri tek bir sistemden izlemesine, siparişleri yönetmesine ve verilere erişmesine olanak tanır. Arayüzü TradeGecko'ya benzer.

- Artılar: sipariş karşılama (fulfillment) hizmetlerini teknolojiyle birleştirerek hızlı teslimat sağlar; işlemlerin tam kontrolünü verir; siparişin girebileceği bütün durumlar izlenebilir; popüler e-ticaret platformlarıyla entegredir.
- Eksiler: satıcıyla iletişim bir iki gün sürebilir.

### 2.2 Teknik ve ekonomik fizibilite tablolarında karşılaştırma

Grup üç ürünü önce bir teknik fizibilite tablosunda karşılaştırdı. Tablonun sütunlarında şu sonuçlar anlatıldı:

- Ek sistem gereksinimi: NetSuite başka bir sistem ya da platforma ihtiyaç duymaz; TradeGecko satış kanallarını, para birimlerini ve konumları tek bir kontrol panelinde birleştirir; ShipBob envanteri tek sistemden izletir ve verilere erişim sağlar.
- Başarı: üçü de kendi alanında ilk ona giren yazılımlardır.
- Uygunluk: NetSuite küçük bir e-ticaret sitesi için aşırı olabilir (pahalı ve karmaşık); TradeGecko uluslararası depolardaki envanter verilerini birbirine bağlar ve toptan satış yapan işletmeler için yararlıdır; ShipBob'da siparişten sonra toplama, paketleme, nakliye ve iade tek platformdan izlenir.
- Kullanım: NetSuite ilk kullanımda müşteriye özel eğitim gerektirir; TradeGecko fulfillment teknolojisine kendisi sahip olmasa da bu teknolojiye sahip sistemlere kolayca entegre olur; ShipBob hızlı ölçeklenmesiyle ürün geliştirme ve marka büyümesi gibi stratejik faaliyetlere zaman bırakır.

Ekonomik fizibilite tablosunda aylık lisans ücretleri karşılaştırıldı (ekrandan, 00:10:00):

| Ürün | Küçük işletme (aylık) | Büyük işletme (aylık) |
|---|---|---|
| NetSuite | \$999 + \$99 kullanıcı başı | \$999 + \$99 kullanıcı başı |
| TradeGecko | \$199 | \$599 |
| ShipBob | \$1499 | \$1499 |

NetSuite'in tek paketi vardır: taban ücret ve her ek kullanıcı için ayrı ücret. TradeGecko'nun birçok paketinden "küçük işletme" ve "büyük işletme" paketleri alındı. ShipBob'un ücretlendirmesi karmaşık olduğu için tek hesaplık fiyat yazıldı.

Bu noktada hoca, üç ürünün incelenmesinin iyi yapıldığını söyleyip kendi geliştirilecek ürünün de bunlarla kıyaslanıp kıyaslanmadığını sordu. Grup, kendi ürününün fizibilitesini sonraki slaytlarda verdiklerini söyledi (bkz. Örnek Sorular).

### 2.3 Kendi sistemin fizibilitesi

**Teknik fizibilite** yazılım ve donanım olarak ikiye ayrıldı. Yazılımda projenin hızlı gerçekleştirilmesi için hazır bileşenleri olan MVC çatısı, geliştirme ortamı olarak Microsoft Visual Studio, veritabanı olarak MS SQL seçildi. Donanımda grubun elindeki bilgisayarların (işlemci, bellek, grafik kartı, disk) araştırma, tasarım ve gerçekleme aşamaları için yeterli olduğu belirtildi.

**Zaman fizibilitesi** bir Gantt diyagramıyla verildi. İş paketleri şunlardı: piyasadaki yazılımların incelenmesi ve ön araştırma (yaklaşık üç gün, bütün üyeler), veritabanı tablolarının oluşturulması (yaklaşık dört gün), web uygulamasının ön yüz kodlaması (yaklaşık bir hafta), arka yüz kodlaması (yaklaşık bir hafta), rapor hazırlama ve test (bütün üyeler). Ayrıca düzenli toplantılarla ilerleme tartışıldı.

**Yasal fizibilite** olarak projenin fikir ve sanat eserleri kanunuyla korunan hiçbir eserin hakkını ihlal etmediği belirtildi.

> **Ders sonrası not:** Sunumda kanun numarası "1846" diye geçiyor; Türkiye'deki Fikir ve Sanat Eserleri Kanunu 5846 sayılıdır. Altyazıdaki rakam büyük olasılıkla ya sunumcunun dil sürçmesi ya da Whisper hatasıdır.

**Ekonomik fizibilite** olarak sistemin kurulumunun kolay olduğu, tasarım ve kodlamada kullanılan geliştirme ortamları ve kütüphanelerin ücretsiz olduğu, donanım maliyetinin en çok 5 yıllık kullanım varsayımıyla aylık yaklaşık 18 dolar hesaplandığı söylendi.

### 2.4 Gereksinim analizi

Fizibiliteden sonra ürün ve bileşenleri için gereksinim analizi metni yazıldı. Slayttaki gereksinimler (ekrandan, 00:15:00):

- Kullanıcı sisteme kullanıcı adı ve şifresi ile giriş yapabilmelidir.
- Sisteme kayıtlı müşterilerin isim, soyisim ve e-posta adres bilgileri kullanıcı tarafından görüntülenebilir olmalıdır.
- Tedarikçi ismi, telefon numarası, e-posta adresi ve açık adres bilgileri görüntülenebilir olmalıdır; kullanıcı istediği tedarikçiyi sistemden silme hakkına sahip olmalıdır.
- Ürün ismi ve ürün kategorisi bilgileri görüntülenebilir olmalıdır.
- Kullanıcı yeni sipariş ekleyebilir, var olan siparişleri görüntüleyebilir, siparişleri iptal edebilir olmalıdır.
- Müşteri ismi, sipariş tarihi, adres, telefon numarası, teslimat tarihi, ürün satıcı ismi, ürün miktarı, kargo ücreti, ödeme tipi ve sipariş durumu bilgileriyle yeni siparişler sisteme eklenmelidir.
- Sipariş numarası, sipariş tarihi, sipariş durumu, ürün ismi ve toplam ücret kullanıcıya tablo halinde gösterilmelidir; seçilen sipariş için teslimat tarihi, ödeme tipi, müşteri adresi, müşteri telefonu ve kargo ücreti ayrıntılı görüntülenebilmelidir.
- Siparişler sipariş numarası, tedarikçi, müşteri ve ürün bilgilerine göre filtrelenebilir olmalıdır.

Bu kalıp ("… görüntülenebilir olmalıdır", "… eklenmelidir"), derste anlatılan işlevsel gereksinim yazımının tipik örneğidir: her madde sistemin ne yapacağını test edilebilir biçimde söyler.

### 2.5 Tasarım: UML sınıf diyagramı

Sistemde ürün, kategori, siparişler, tedarikçi, müşteri ve kullanıcılar sınıfları vardı; sınıfların özellikleri ve özellik tipleri diyagramda gösterildi. Anlatılan ilişkiler:

- Sistem ile kullanıcılar, müşteriler ve ürün sınıfları arasında ilişkilendirme (association).
- Kategori ile ürün arasında bileşim (composition).
- Siparişler ile tedarikçi, müşteri ve ürün arasında yine bileşim.

> **Ek bilgi (derste anlatılmadı):** UML'de ilişkilendirme iki sınıfın birbirini tanıdığını gösteren genel bağdır. Bileşim ise güçlü bir "parçası olma" ilişkisidir: parça, bütün olmadan var olamaz ve bütün silinince parça da silinir. Bileşim içi dolu bir eşkenar dörtgenle çizilir.

### 2.6 Tasarım: veri akış diyagramları

Veri akış diyagramlarından üç düzey hazırlandı. **Bağlam diyagramı** kullanıcı ile sistem arasındaki en temel ilişkiyi gösterir: kullanıcı giriş bilgilerini verir, sistem kayıtlı siparişlerin bilgilerini kullanıcıya aktarır, kullanıcı yeni sipariş bilgisi girebilir ve güncel bilgiyi geri alır.

**Alt düzey diyagramda** yalnız siparişler sayfası ayrıntılandırıldı: giriş yapan kullanıcıya veritabanından işlemde ya da reddedilmiş siparişler çekilip gösterilir; kullanıcı bir butonla yeni sipariş bilgisi girer, sistem bunu veritabanına kaydeder ve güncel hali yeniden kullanıcıya iletir.

**0. düzey veri akış diyagramı** bütün sistemi süreçlere böler (ekrandan, 00:20:00):

| Süreç | Adı | Girdi / çıktı (diyagramdaki akışlar) |
|---|---|---|
| 2.0 | Kullanıcıyı Kontrol Et | Kullanıcı Bilgisi alır; geçersizse "Geçersiz Kullanıcı" ile geri döner, geçerliyse Kullanıcı Giriş Bilgileri 2.1'e gider |
| 2.1 | Arayüzü Göster | Ürünler, Alıcılar, Satıcılar ve Mevcut Siparişler ekranlarına dağıtır |
| 2.2 | Siparişleri Göster | Veritabanından Sistemdeki Mevcut Sipariş Bilgileri; kullanıcıya Sipariş Bilgileri |
| 2.3 | Satıcıları Göster | Mevcut Satıcı Bilgileri; Satıcı Silme Talebi alır |
| 2.4 | Mevcut Ürünleri Göster | Mevcut Ürün Bilgileri; Ürünleri Görüntüleme İsteği alır |
| 2.5 | Alıcıları Göster | Mevcut Alıcı Bilgileri; Alıcıları Görüntüleme İsteği alır |
| 2.6 | Yeni Sipariş Oluştur | Yeni Sipariş Bilgileri veritabanına yazılır |
| 2.7 | Satıcı Sil | Silinecek Satıcı Bilgisi; veritabanından Güncel Satıcı Verileri |
| 2.8 | Çıkış Yap | Çıkış Talebi alır |
| 2.9 | Sipariş Reddet | Sipariş Red Talebi alır; Güncel Sipariş Verileri döner |

Diyagramda veri deposu olarak "Order Processing System Database" birkaç yerde tekrarlanır; dış varlık olarak birden çok "Kullanıcı" kutusu çizilmiştir.

Sistemde iki kullanıcı türü tanımlandı. **Yönetici (admin)** dört sayfaya erişir: ürünler (veritabanından çekilip gösterilir), alıcılar yani müşteriler (görüntülenir), satıcılar yani tedarikçiler (her tedarikçinin altında bir silme butonu vardır; basılınca kayıt veritabanından silinir ve güncel liste gösterilir) ve siparişler (görüntüleme, yeni sipariş oluşturma ve siparişi reddetme; reddetme siparişin durumunu veritabanında "reddedilmiş" olarak değiştirir). **Normal kullanıcı** ise sipariş takip desteği veren bir çalışandır ve yalnız siparişleri görüntüleyebilir.

### 2.7 Tasarım: durum diyagramı

Durum diyagramı, veri akışında anlatılan adımların durumlar halinde gösterimidir (ekrandan, 00:25:00):

```text
Başlangıç → Login
Login → [User not valid] → Login
Login → [Normal user] → Home → [List orders] → Orders → Home
Home (normal) → [Logout] → Bitiş
Login → [Admin user] → Home (yönetici)
Home (yönetici) → [List orders] → Orders
    Orders → [Generate new order] → Generate → Orders
    Orders → [Edit order status] → Edit → Orders
    Orders → [Back home] → Home
Home (yönetici) → çatallanma → [List products] → Products
                             → [List buyers]   → Buyers
                             → [List sellers]  → Sellers
    Sellers → [Suspend seller] → Suspend → Sellers
    Products / Buyers / Sellers → [Back home] → Home
Home (yönetici) → [Logout] → Bitiş
```

Sunumcu, yöneticinin siparişler sayfasında temel düzeyde kayıtlı siparişleri görebildiğini, yeni sipariş ekleyebildiğini ve siparişin durumunu güncelleyebildiğini; tedarikçiler sayfasında satıcıyı sistemden kaldırabildiğini; alıcıları ve ürünleri listeleyebildiğini özetledi.

### 2.8 Tasarım: ER diyagramı

ER diyagramında sistemde yedi tablo olduğu söylendi. Kullanıcılar tablosu yalnız sisteme giriş amacıyla tasarlanmıştır. Siparişler tablosu temel sipariş bilgilerini, ürün bilgilerini, alıcı ve satıcı bilgilerini tutar. İlişkiler:

- Ürün – tedarikçi: çoka çok. Bir ürün birçok satıcı tarafından satılabilir, bir satıcının birçok ürünü olabilir.
- Kategori – ürün: bir kategoriye sıfır ya da çok sayıda ürün ait olabilir; bir ürün yalnız bir kategoriye aittir.
- Ürün – sipariş: bir sipariş bir ürüne aittir; bir ürün birçok siparişte yer alabilir.
- Müşteri – sipariş: bir sipariş yalnız bir müşteriye aittir; bir müşterinin sıfır ya da çok sayıda siparişi olabilir.

> **Ek bilgi (derste anlatılmadı):** İlişkisel veritabanında çoka çok ilişki doğrudan tutulamaz; iki tablonun anahtarlarını içeren bir ara (bağlantı) tabloyla iki bire çok ilişkiye bölünür. Sınıf diyagramında altı sınıf, ER diyagramında yedi tablo sayılması büyük olasılıkla bu ara tablodan kaynaklanır.

### 2.9 Uygulama gösterimi

Uygulama açıldığında sayfalara erişmek için giriş yapmak zorunludur. Yetkili kullanıcı ana sayfadan siparişleri, müşterileri, tedarikçileri ve ürünleri görebilir. Siparişler listesinde verilme tarihi, durum, ürün, adet ve toplam ücret görünür; bir siparişe tıklanınca ayrıntılar açılır; sipariş numarasına ya da ürün adına göre arama yapılabilir.

Canlı örnekte yeni bir sipariş oluşturuldu (ekrandan, 00:30:00): sipariş numarası ve varış tarihi form gönderildikten sonra sistem tarafından üretiliyordu, sipariş tarihi o günün tarihiyle dolu geliyordu; müşteri, adres, ürün, satıcı, miktar ve kargo ücreti elle girildi. Birim fiyatı 10 TL olan bir üründen 2 adet ve 10 TL kargo ücretiyle toplam şöyle hesaplandı:

$$2 \times 10\ \text{TL} + 10\ \text{TL} = 30\ \text{TL}$$

Sistem toplamı kendisi hesapladı ve 30 TL gösterdi. Ardından yetkili kullanıcı siparişi iptal etti (altyazıda "iptal olmuyor" diye geçiyor; bağlamdan iptalin gerçekleştiği anlaşılıyor). <!-- BELİRSİZ: 00:30:46 civarında "bu sipariş iptal olmuyor" ifadesi büyük olasılıkla "iptal oluyor" olmalı. --> Tedarikçiler sayfasında uygun olmayan bir tedarikçi yetkili kullanıcı tarafından sistemden kaldırıldı.

Yetkisiz kullanıcı örneği olarak destek hattında çalışan biri gösterildi: müşteri sipariş bilgisini sorduğunda sipariş numarasıyla arama yapıp bilgiyi görüntüleyebilir, gerekirse sipariş de oluşturabilir.

### 2.10 Hocanın değerlendirmesi

Hoca çalışmayı genel olarak başarılı buldu ve üç farklı sistemi inceleyip karşılaştırmalarını olumlu karşıladı. Sonraki sunumlar için bir ekleme istedi: kendi sistemin bu ürünlere göre iyi ve kısıtlı yanları. Kendi sistem elbette daha kısıtlı olacaktır, ama bu kısıtlılığın nerelerde olduğunun belirtilmesi gerekir.

## 3. İkinci Proje: Ticari Otomasyon Sistemi

### 3.1 Sistemin amacı ve proje yönetimi

İkinci grup bir ticari otomasyon sistemi geliştirdi: stok takibi, fatura işlemleri, cari işlemler, raporlama ve bazı konularda grafiksel analiz. Proje dört toplantıyla yürütüldü: ilkinde görev dağılımı (proje yöneticisi, sistem analisti, uygulama geliştirici rolleri), ikincisinde sistem gereksinimleri ve kapsam, üçüncüsünde veritabanı tasarımı ve kullanıcı arayüzü, dördüncüsünde projenin son durumu tartışıldı.

### 3.2 Benzer sistemler

Raporda üç sistem incelendi (ekrandan, 00:35:00):

- **TeamGram:** müşteri ilişkileri yönetimi, yapılacak işlerin takibi ve satış süreçlerinin verimli yönetimi için çevrim içi bir iş aracıdır. Kullanan şirketler kendilerine özel bir sosyal ağa sahip olur ve işletmede olup biteni kolayca izler; bu sayede normalde uzun eğitim gerektiren küçük işletmeler hızla uyum sağlar. Dezavantajı sık değişen fiyat politikaları ve yüksek fiyatlardır.
- **DİA (Değişime İlk Adım):** muhasebe, üretim yönetimi ve stok yönetiminin yanı sıra e-dönüşüm tarafında özel entegratör olarak hizmet verir. Avantajı ucuz olmasıdır; dezavantajı müşteri ilişkilerine yeterince önem vermemesidir.
- **Uzman Yazılım:** stok takip, irsaliye, fatura, cari ve çek/senet modüllerinden oluşur. Avantajı tek seferlik ücretle ömür boyu lisans alınabilmesidir.

Raporun fiyat karşılaştırma tablosu (ekrandan, 00:35:00):

| Ürün | Fiyat |
|---|---|
| TeamGram | Aylık 259 ₺ |
| DİA (Değişime İlk Adım) | Aylık 120 ₺ |
| Uzman Yazılım | Tek seferlik ömür boyu lisans 1700 ₺ |

### 3.3 Fizibilite

- **Yazılım fizibilitesi:** işletim sistemi Windows 10, veritabanı MS SQL, geliştirme dili C# (grup dili zaten bildiği için yeni bir dil öğrenmeye gerek duymadı), geliştirme ortamı yaygın ve kararlı olduğu için Visual Studio 2019.
- **Donanım fizibilitesi:** üç orta seviye bilgisayar; donanım fiyatları tabloda verildi.
- **İletişim fizibilitesi:** o yıl yüz yüze görüşülemediği için Discord ve WhatsApp gibi çevrim içi araçlar kullanıldı.
- **Zaman fizibilitesi:** projenin belirlenmesi, görev paylaşımı toplantısı, araştırma süreci, veritabanı yönetim sistemi ve programlama dili seçimi toplantısı, GUI ve veritabanı tasarımı toplantısı, ardından kodlama. Ara raporun hazırlanmasına ikinci toplantıdan itibaren başlandı.
- **Ekonomik fizibilite:** maliyet tablosu (ekrandan, 00:40:00):

| Görev tanımı | Çalışacak birim sayısı | Çalışma süresi (gün) | Birim fiyat (₺) | Toplam maliyet (₺) |
|---|---|---|---|---|
| Proje Yöneticisi | 1 | 43 | 200 | 8.600 |
| Uygulama Geliştiricisi | 1 | 43 | 100 | 4.300 |
| Sistem Analisti | 1 | 43 | 100 | 4.300 |
| Bilgisayar | 3 | 43 | 5.000 | 15.000 |
| Windows 10 Professional | 3 | 43 | 200 | 600 |
| Microsoft Office Word | 3 | 43 | 160 | 480 |
| **Toplam Maliyet** | | | | **18.295** |

Personel satırlarında toplam = birim sayısı × gün × günlük ücret (ör. $1 \times 43 \times 200 = 8.600$), donanım ve yazılım satırlarında toplam = adet × birim fiyattır (ör. $3 \times 5.000 = 15.000$).

> **Ders sonrası not:** Sunumda toplam maliyet 18.295 ₺ diye söylendi ve tabloda da böyle yazıyor. Satırlar toplandığında $8.600 + 4.300 + 4.300 + 15.000 + 600 + 480 = 33.280$ ₺ çıkıyor (python ile kontrol edildi). Tablonun toplam satırı büyük olasılıkla hatalıdır.

- **Yönetim fizibilitesi:** sistem, kurumdaki bilginin paylaşımını ve bilgiye ulaşımı kolaylaştırmak için tasarlandı. Yönetimin yeni sisteme bakışı ve destek düzeyi önemlidir; gücünü yitirmek istemeyen bir yönetici sisteme karşı çıkabilir. Bu yüzden yöneticinin tam desteğini almak için, yönetici dışında kimsenin erişemeyeceği ve değiştiremeyeceği bilgileri içeren özel bir yönetici hesabı tasarlandı (ekrandan, 00:40:00).

> **Ek bilgi (derste anlatılmadı):** Yönetim fizibilitesinde aranan, sistemin üst yönetim tarafından sahiplenilmesidir. Değişim yönetimi literatüründe üst yönetim desteğinin olmaması, bilgi sistemi projelerinin başarısızlık nedenlerinin başında sayılır.

### 3.4 Risk analizi

Proje geliştirme aşamasında ortaya çıkabilecek hataların yazılımı olumsuz etkilemesini en aza indirmek için bir risk analizi tablosu hazırlandı (ekrandan, 00:40:00):

| Risk | Etkisi | Olasılık |
|---|---|---|
| Zaman | Çok yüksek | Yüksek |
| Bütçe | Çok yüksek | Yüksek |
| Yönetim | Çok yüksek | Düşük |
| Yasal | Çok yüksek | Düşük |
| Araçlar | Orta | Orta |
| Organizasyon | Yüksek | Yüksek |
| Personel | Yüksek | Yüksek |

Raporda zaman riski, planlamadaki yanlış görev paylaşımı nedeniyle projenin öngörülen sürede bitmemesi; bütçe riski, gerçekçi olmayan bütçe hesabı nedeniyle maliyetin ileride artması olarak tanımlandı.

### 3.5 Hocanın alternatif fizibilite sorusu

Bu noktada hoca, alternatif fizibilitenin bir tablo olarak oluşturulup oluşturulmadığını sordu. Grup böyle bir tablo yapmadıklarını söyledi. Hoca raporun "benzer sistemler" kısmına döndürdü ve şunu açıkladı: projeyi verirken derslerde hep istediği, incelenen üç ürünü bir alternatif fizibilite analizi tablosunda buluşturmak ve dördüncü bir sütun ya da satır olarak kendi geliştirilecek yazılımı eklemekti. Kendi yazılım tabii ki profesyonel olmayacaktır, ama neleri kapsayacağı bu ürünlere göre görünmelidir.

Grup, hedeflerinin küçük işletmeler olduğunu, incelenen ürünlerin çok kapsamlı ve profesyonel ekiplerce geliştirildiğini, kendilerinin bu ürünlerden yapabilecekleri küçük modülleri seçerek uygulamayı ortaya çıkardıklarını açıkladı. Hoca bunun uygulamayı anlatırken söylenebileceğini, ama tablonun beklendiğini yineledi.

### 3.6 Uygulama gösterimi

Uygulamanın ana sayfası, yöneticinin sisteme girer girmez görmesi gerekenlere göre tasarlandı (ekrandan, 00:45:00):

- **10 adet sınırı altında kalan ürünler:** stok sayısı 10'un altına düşen bütün ürünler listelenir (örnekte fırın 1, laptop 3, mouse 5, tost makinesi 5, buhar makinesi 7).
- **Ajanda:** görüşmelerin hangi tarihte ve saatte, hangi başlıkla yapılacağı.
- **Son 10 hareket:** hangi ürünün kime, kaç adet, hangi fiyatla satıldığı (ör. 10 adet × 2000 = 20000, 5 adet × 30 = 150).
- **Fihrist:** kişi ve firma telefonları.
- **Döviz kurları:** Merkez Bankası'ndan günlük olarak çekilir.

Üst menüde ana sayfa, ürünler, stoklar, müşteriler, firmalar, personeller, giderler, kasa, bankalar, rehber, faturalar, hareketler, ürün raporu, firma raporu ve ayarlar sekmeleri vardı. Gösterilen işlevler:

- Ürünler: ürün ekleme (örnekte ad, marka, model, adet, alış fiyatı 6000 ve satış fiyatı 9000 girildi), güncelleme ve silme.
- Stoklar: ürün stokları veritabanından çekilir; firmaların şehirlere göre dağılımı ve marka dağılımı grafiklerle gösterilir.
- Müşteriler ve firmalar: ekleme/çıkarma, firmaya özel indirim kodu, adres ve yetkili bilgileri.
- Personeller: çalışan bilgileri tabloda tutulur.
- Kasa: aylara göre toplam tutar, maaş toplamı, müşteri ve firma sayıları, şehir dağılımı; su, doğalgaz ve internet faturası gibi giderlerin grafiksel analizi ve aylık gider listesi.
- Faturalar: seri, sıra no gibi bilgilerle fatura girişi ve fatura kalemlerinin ürünle ilişkilendirilmesi.
- Raporlama: hangi ürünün ne kadar satıldığı ya da stokta olduğu, hangi firmalarla çalışıldığı raporlanıp yazdırılabilir ve kaydedilebilir. Grup, raporlamayı sistemin kendileri için en önemli yanı olarak gösterdi.
- Ayarlar: kullanıcı tanımlama ve şifre değiştirme.

## 4. Üçüncü Proje: İnsan Kaynakları Yönetim Bilgi Sistemi

### 4.1 Sistemin yapısı ve amaçları

Üçüncü grup işletmelerde kullanılan genel uygulamalardan bir insan kaynakları yönetim bilgi sistemi geliştirdi. Sistem üç alt sistemden oluşur: işe alım yönetimi, maaş bordrosu yönetimi ve izin yönetimi. Yaklaşım şuydu: piyasada farklı yazılım evlerinin sattığı üç ürün karşılaştırmalı incelendi, bu ürünlerdeki eksiklikler gözlendi, eksikliklerin giderildiği kullanıcı dostu bir yazılım tasarlandı; bunun için proje planı, gereksinim analizi ve tasarım modeli oluşturuldu.

Hoca sunumun başında, grubun bir insan kaynakları platformunun içinden belli modülleri seçip seçmediğini sordu; grup sistemi bu modüller üzerine kurduklarını söyledi.

Hedeflenen özellikler, çalışma dünyasının değişen doğası gereği işe alım ve personel seçimi, izinler, bordro yönetimi ve organizasyonun yeniden yapılandırması konularında planlama yapabilmekti:

- **İşe alım modülü:** başvurulara ait görüşmelerin takibi, istenen ölçütlere göre aday seçme, işe alım sürecinin takibi ve kontrolü.
- **Maaş bordrosu modülü:** resmi ya da şirket içi raporların kolayca alınması, bordro hesabında aylık ya da haftalık ödeme türlerinin hesaplanması.
- **İzin yönetimi modülü:** personelin izin bilgilerinin ayrıntılı izlenmesi, yıllık izin hak edişleri ve kullanılan yıllık izinlerin takibi.

### 4.2 Benzer sistemler ve alternatif fizibilite tablosu

Üç ürün incelendi:

- **Zenefits:** eleman alımı, raporlama, belgeleme gibi temel İK uygulamaları.
- **BambooHR:** çalışan kayıtları, sosyal haklar yönetimi, raporlama, belge depolama, izin yönetimi, şirket takvimi.
- **Üçüncü ürün:** işe alım ve işten ayrılma, elektronik belge yönetimi, görev yönetimi, iş akışı ve onay. <!-- BELİRSİZ: ürün adı altyazıda "RipLink" diye geçiyor; kareden doğrulanamadı. -->

Karşılaştırma ölçütleri önce belirlendi: kullanım kolaylığı, yazılım kapsam oranı, bulut desteği, kullanılabilen sistemler, kullanılabilen platform, şirket ölçeği, yazılım desteği ve eğitim. Tablodan çıkan sonuçlar: kullanım kolaylığı orta ya da kötü, yazılım desteğinin telefonla verilmediği ürünler var, bazılarında bordro/maaş yönetimi yok, mobil uygulamalarda eksiklik ve aksaklıklar var. Grubun uygulaması bu eksiklikleri gidermeyi hedefledi. <!-- BELİRSİZ: alternatif fizibilite tablosunun hücre değerleri incelenen karelerde görünmüyor; yalnız altyazıdaki özet aktarıldı. -->

### 4.3 Fizibilite ve risk analizi

- **Teknik fizibilite:** uygulamayı geliştirmek için gereken en düşük donanım ölçüleri ve tercih edilen ölçüler belirlendi.
- **Zaman fizibilitesi:** proje grubunun belirlenmesiyle başlayıp piyasadaki yazılımların incelenmesi ve üçünün seçilmesi, bu ürünler için fizibilite tablosu, kendi projenin fizibilitesi ve proje planı, sistemin gerçeklenmesi ve raporun teslimiyle biten bir süreç.
- **Ekonomik fizibilite:** projenin gerçeklenmesi için tahmini bir fiyat belirlendi.
- **Yasal fizibilite:** kullanılan bütün programlar yasal ve lisanslıdır; sistemin yasal hakları proje yetkililerindedir.

Risk analizi tablosu (ekrandan, 01:10:00):

| Risk ID | Adı | Türü | Etkisi | Olasılık |
|---|---|---|---|---|
| 1 | Kullanışlılık | Teknik | Büyük | Orta |
| 2 | Araçlar | Teknik | Orta | Orta |
| 3 | Organizasyon | Proje | Büyük | Düşük |
| 4 | Personel | Proje | Büyük | Yüksek |

Kullanışlılık riski en önemli öncelik seçildi, çünkü incelenen üç ürün kullanışlılıkta orta ve kötü not almıştı. Raporda bu risk için şöyle yazıyordu: sistemin kolay tasarlanması kullanışlılığını artıracaktır; kolay kullanım odaklı tasarım hem sistemin kolay anlaşılmasını hem de kullanılma oranını yükseltecektir. Araçlar riski için de geliştirmede kullanılacak araçların yazılımcılarca iyi bilinmesi gerektiği, aksi halde teslimatın gecikeceği yazıyordu (ekrandan, 01:10:00).

### 4.4 Sistem gereksinimleri

- **Kullanıcı arayüzü:** şirket yöneticilerine yöneliktir; yetkili kişi işe alım, bordro ve izin yönetimi işlerini kolayca yapabilmelidir.
- **İşlevsel gereksinimler:** sistem izin yönetimine, bordro yönetimine ve işe alım yönetimine izin vermelidir. Kullanım senaryoları çalışana izin verme, bordro düzenleme, maaş ödemesi, çalışan ekleme ve çalışan çıkarma için hazırlandı.
- **İşlevsel olmayan gereksinimler:** performans, güvenilirlik, görünüm ve kullanım, sürdürülebilirlik ve taşınabilirlik, kullanılabilirlik, operasyonel ve yasal gereksinimler.

### 4.5 Diyagramlar

**Kullanım durumu diyagramı** beş aktörle kuruldu: çalışan, başvuran, İK, muhasebeci ve bölüm yöneticisi. Çalışan; çalışma, maaş alma, izin alma gibi kullanım durumlarıyla sisteme bağlanır. Bölüm yöneticisi yönetme ve proje üstlenme durumlarında çalışanla birlikte "bölüm" içinde birleşir. Muhasebeci ve İK, insan kaynakları yönetimi içinde maaş hesaplama, izin yönetimi ve işe alma durumlarında birleşir. Başvuran da işe başvuru ile işe alım durumunda yer alır.

**Durum diyagramı** (ekrandan, 01:15:00):

```text
Başlangıç → İşe Başvuru → İşe Alım
İşe Alım → Bölüme Yerleştirme
    Bölüme Yerleştirme → Proje Ekibe Katılma → Bitiş
    Bölüme Yerleştirme → İzin İstemi → İzin Oluşturma → Bitiş
İşe Alım → Maaş Hesabı → Maaş Ödemesi → Bitiş
```

**Davranış (etkinlik) diyagramında** akış işe başvurudan başlar, ardından uygunluk sorgulaması gelir: sorgulamadan geçemeyen aday yeniden başvuru adımına döner; işe alınan çalışan bölüme yerleştirilir ve muhasebe, izin yönetimi ve bölüm yönetimi alanlarına yönlendirilir. Muhasebede maaş ödemesi, bölüm yönetiminde yöneticinin onu proje ekibine alması, izin yönetiminde izin talebi ve izin oluşturma yer alır.

**Veritabanı tasarımında** çalışan, bölüm ve proje tablolarına bordro, izin, başvuran ve bağımlı tabloları bağlandı. Çalışanın maaşı bordro üzerinden, izin durumları izin tablosu üzerinden kaydedilir. Başvurular bölüm üzerinden incelenir; proje de çalışana ve bölüme bağlı kaydedilir. Çalışan tablosunda kendine dönen bir ilişki vardır: İK görevlisi de bir çalışandır ve proje ekibi çalışanlardan oluşur. Bölüm ile çalışan arasında "bölüm için çalışır" ve "bölümdeki çalışanları yönetir" ilişkileri bulunur.

### 4.6 Uygulama gösterimi

Gösterim önceden kaydedilmiş bir video üzerinden yapıldı.

- **İşe alım yönetimi:** "Adaylar" ve "Boş pozisyonlar" alt menüleri vardır. Önce bir boş pozisyon açıldı (örnekte bilgisayar mühendisi), işe alım sorumlusu atanıp kaydedildi. Sonra adaylar kısmından yeni bir aday eklendi: kişisel bilgiler, başvurduğu pozisyon, isteğe bağlı özgeçmiş ve çalıştığı alanlara ait anahtar kelimeler (ör. yapay zeka). Aday listede "işleme alındı" durumunda görünür; mülakattan sonra adayın adına tıklanıp "eylem seç → işe al" denir ve onaylanır. Kontrol için eleman yönetimi modülünde çalışan listesine bakılır; işe alınan kişi orada görünür (ekrandan, 01:20:00).
- **Eleman yönetimi:** mülakat olmadan, dışarıdan doğrudan çalışan eklenebilir (ad, soyad, çalışan kimliği, fotoğraf).
- **Bordro yönetimi:** her meslek unvanı için önceden bir maaş aralığı tanımlanmıştı. Örnekte "engineer" unvanı için aralık 4000 ile 6000 arasıydı; çalışana aylık ödeme türünde, Türk lirası para biriminde 5500 maaş atandı.
- **İzin yönetimi:** her çalışana yıllık 15 gün izin hakkı eklenmişti. Bir çalışan seçilip izin türü olarak hastalık seçildi; çalışanın 10 günlük izin hakkı görüldü. Çalışana 2 günlük izin verildi ve izin listesinde kalan hak 8 gün olarak göründü:

$$10 - 2 = 8\ \text{gün}$$

İzin onaylanmazsa iptal edilebilir; bir şey yapılmazsa izin günü geldiğinde kullanılmış sayılır.

> **Ders sonrası not:** Sunumcu önce "1 günlük izin verdim" dedi, sonra listede 2 günlük izin ve 8 gün kalan hak gösterdi. Hesap 2 gün üzerinden tutarlıdır; "1 gün" büyük olasılıkla dil sürçmesidir. Yıllık 15 gün tanımlanıp seçilen çalışanda 10 gün görünmesi de büyük olasılıkla izin türüne (hastalık) özgü ayrı bir hak tanımından kaynaklanır; altyazıda açıklanmadı.

## 5. Hocanın Genel Değerlendirmesi: Alternatif Fizibilite Tablosu

Üç sunum boyunca hocanın tekrar tekrar döndüğü konu alternatif fizibilite tablosuydu. İnsan kaynakları grubunun sunumunda da hoca tabloyu yeniden açtırdı ve kendi yazılımın aynı ölçütlere göre (kapsam, destek, kullanılan sistemler) tabloya eklenmesini önerdi. Grup, tablodan eksiklikleri çıkardıklarını ve kendi yazılımlarında kullanım kolaylığının iyi olacağını, bordro yönetiminin de bulunacağını söyledi; hoca bunu kabul etti.

Hocanın istediği yapı şöyle özetlenebilir:

- Satırlarda (ya da sütunlarda) incelenen üç hazır ürün ve dördüncü olarak kendi geliştirilen ürün.
- Diğer eksende karşılaştırma ölçütleri: kapsam, kullanım kolaylığı, platform ve bulut desteği, şirket ölçeği, yazılım desteği, eğitim ihtiyacı, maliyet.
- Kendi ürün profesyonel ürünlerden daha kısıtlı olacaktır; amaç bu kısıtların ve kendi ürünün öne çıktığı yanların açıkça görünmesidir.

Hoca ayrıca kapsamlı bir hazır ürünün her kurum için en uygun seçim olmadığını sunumlardaki örneklerle bağladı: NetSuite küçük bir e-ticaret işletmesi için pahalı ve karmaşık, TeamGram ve DİA gibi ürünlerde fiyat ya da müşteri ilişkisi sorunları vardı. Fizibilite, kurumun kendi ihtiyacına göre yapılır.

> **Ek bilgi (derste anlatılmadı):** Alternatif fizibilite, satın alma, kiralama (SaaS), dış kaynak kullanımı ve kurum içinde geliştirme seçeneklerini aynı ölçütlerle karşılaştırıp birini gerekçeli seçmeyi amaçlar. Ölçütlere ağırlık verilerek bir puanlama modeli kurulabilir; dersin önceki haftalarında işlenen puanlama modelleri bu karşılaştırmaya uygulanabilir.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:10:36): Üç farklı hazır ürünün incelemesini yapmışsınız. Kendi geliştireceğiniz ürünün de bunlarla kıyaslamasını, bunlara göre farkını oluşturdunuz mu?

> **Cevap (derste verilen):** Grup, kendi ürününün fizibilitesini sonraki slaytlarda verdiklerini söyledi. Hocanın sonradan yaptığı açıklamaya göre beklenen, kendi ürünün de hazır ürünlerle aynı tabloda, aynı ölçütlerle karşılaştırılmasıdır.

**Soru 2** (derste sözlü, 00:39:09): Fizibiliteyi verirken alternatif fizibiliteyi bir tablo olarak oluşturdunuz mu?

> **Cevap (derste verilen):** Grup böyle bir tablo yapmadığını söyledi. Hoca, üç hazır ürünü bir alternatif fizibilite tablosunda buluşturup dördüncü sütun ya da satır olarak kendi yazılımı eklemenin istendiğini açıkladı.

**Soru 3** (derste sözlü, 01:13:26): Tablodaki ölçütlere göre kendi yazılımınızın kapsamı, desteği ve kullandığı sistemler nedir?

> **Cevap (derste verilen):** Grup, tablodan hazır ürünlerin eksiklerini çıkardığını söyledi: bazısında bordro/maaş yönetimi yoktu ve kullanım kolaylığı orta-kötüydü. Kendi yazılımlarında kullanım kolaylığı iyi olacak ve bordro yönetimi bulunacaktı; bu yüzden risk tablosunda kullanışlılık en öncelikli risk seçilmişti.

**Soru 4** (ekrandan, 00:40:00): Ticari otomasyon grubunun maliyet tablosundaki satırlardan toplam maliyeti hesaplayın.

> **Çözüm (derste verilmedi):** Personel: $1 \times 43 \times 200 = 8.600$, $1 \times 43 \times 100 = 4.300$, $1 \times 43 \times 100 = 4.300$. Donanım ve yazılım: $3 \times 5.000 = 15.000$, $3 \times 200 = 600$, $3 \times 160 = 480$. Toplam $8.600 + 4.300 + 4.300 + 15.000 + 600 + 480 = 33.280$ ₺ (python ile kontrol edildi). Tabloda yazan 18.295 ₺ bu toplamla uyuşmuyor.

## Dersin Toparlaması

Bu derste üç grup, dönem boyunca işlenen sistem geliştirme adımlarını kendi projelerine uyguladı. Sipariş işleme grubu hazır ürünleri artı-eksi listeleri, teknik ve ekonomik fizibilite tablolarıyla karşılaştırdı ve sistemini sınıf, veri akış, durum ve ER diyagramlarıyla modelledi. Ticari otomasyon grubu fizibiliteyi teknik, zaman, ekonomik, yönetim ve iletişim boyutlarında ele aldı, riskleri etki ve olasılıkla puanladı ve raporlama ağırlıklı bir uygulama gösterdi. İnsan kaynakları grubu hazır ürünlerin eksiklerini kendi sisteminin hedefi yaptı, kullanışlılığı birinci risk seçti ve işe alımdan maaş ödemesine giden süreci durum diyagramıyla gösterdi.

Hocanın bütün gruplara verdiği ortak mesaj, alternatif fizibilite analizinin yalnız hazır ürünleri değil kendi geliştirilen ürünü de aynı tabloda içermesi ve kendi ürünün güçlü ve kısıtlı yanlarının açıkça yazılmasıdır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
