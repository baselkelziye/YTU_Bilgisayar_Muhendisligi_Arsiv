# Ders 14 Genişletilmiş Notu: Proje Sunumları: Depo, İnsan Kaynakları, Sipariş Takibi ve Proje Yönetimi Bilgi Sistemleri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Yapısı: Proje Sunumları
- 2. Depo Yönetim Bilgi Sistemi
- 3. İnsan Kaynakları Personel Yönetim Sistemi
- 4. Satış Temsilcileri için Sipariş Yönetim ve Takip Sistemi
- 5. Küçük ve Orta Ölçekli Şirketler için Proje Yönetim Sistemi
- 6. Depo ve Satış Yönetim Sistemi
- 7. Sunumlardan Çıkan Genel Dersler
- Örnek Sorular

## 1. Dersin Yapısı: Proje Sunumları

Bu ders, dönem boyunca hazırlanan yönetim bilgi sistemi projelerinin sunumuna ayrıldı. Yeni bir teori anlatılmadı; bunun yerine derste görülen proje yaşam döngüsünün aşamaları (ön inceleme, fizibilite, sistem analizi, sistem tasarımı, gerçekleştirme ve test) gerçek projeler üzerinde uygulanmış olarak görüldü. Her grup önce projenin amacını ve kapsamını, sonra fizibilite çalışmasını (teknik, ekonomik, yasal, zaman ve alternatif fizibilite), ardından analiz ve tasarım modellerini (use case, sınıf diyagramı, varlık-ilişki diyagramı, veri akış diyagramı) anlattı ve en sonda uygulamanın canlı bir gösterimini yaptı.

Hoca sunumları dinlerken özellikle şu noktalara müdahale etti: alternatif fizibilitenin ne olduğu, ekonomik fizibilitede fayda tarafının unutulmaması, karşılaştırma tablolarındaki modüllerin gerçekten anlaşılmış olması ve sunumun ayrıntıda boğulmaması. Bu müdahaleler aşağıda ilgili sunumların içinde ve 7. bölümde toplanmıştır.

## 2. Depo Yönetim Bilgi Sistemi

### 2.1 Amaç ve kapsam

İlk grup bir depo yönetim bilgi sistemi sundu. Amaç, bir firmanın kendi depolarındaki ürünlerin eklenmesini, çıkarılmasını ve stok kontrolünü yapabilmesi ve belirli raporlara erişebilmesiydi. Grup, bir firmanın birden çok deposu olabileceğini düşünerek sistemi çoklu depo için tasarladı.

### 2.2 Yasal fizibilite

Yasal fizibilitede 6698 sayılı Kişisel Verilerin Korunması Kanunu (KVKK) ele alındı. Yazılım kişisel veri tutmadığı için yasal bir sakınca görülmedi. Veri güvenliği konusunda ise sistemin Azure ya da Google Cloud gibi bir bulut hizmeti üzerinde çalışacağı, dolayısıyla bu firmaların güvenlik güvencesinden yararlanılacağı belirtildi.

### 2.3 Teknik fizibilite: veritabanı ve dil seçimi

Teknik fizibilite üç daldan oluşuyordu. İlki veritabanı seçimiydi. Grup veritabanlarını yaygın olanlar ve daha az yaygın olanlar diye ikiye ayırdı (ekrandan, 00:05:00):

| Yaygın olanlar | Daha az yaygın olanlar |
|---|---|
| İlişkisel veritabanları | Açık kaynak veritabanları |
| Nesne odaklı veritabanları | Bulut veritabanları |
| Dağıtılmış veritabanları | Dağıtılmış veritabanları |
| Veri ambarları | Çoklu model veritabanı |
| NoSQL veritabanları | Belge/JSON veritabanı |
| Grafik veritabanları | Kendi kendini yöneten veritabanları |
| OLTP veritabanları | OLTP veritabanları |

Sunan öğrenci, veritabanı seçiminin tamamen projenin ihtiyacına bağlı olduğunu, bugün en çok kullanılan veritabanlarının veriyi tablolarda satır ve sütunlar halinde modellediğini ve çoğunun veri yazma ve sorgulama için SQL kullandığını söyledi. Bu noktada hoca araya girdi:

> **Hocanın vurgusu:** Hoca, veritabanı türlerinin tek tek anlatılmasını değil, seçilen ürünle ilişkili benzer ürünlerin anlatılmasını istediğini belirtti. Alternatif fizibilite, piyasadaki benzer ürünlerin karşılaştırılmasıdır.

İkinci dal yazılım dili seçimiydi. Ölçütler; geniş bir geliştirici kitlesi, hatalara kolay çözüm bulunabilmesi, piyasada yaygınlık, nesne yönelimli olma ve farklı işletim sistemlerinde çalışabilmeydi. Üç aday belirlendi:

- **C++:** hızlı, ama kodlaması zor olduğu için elendi.
- **C#:** kolay, görsel arayüz hazırlamada daha iyi ve gelişmiş bir IDE'ye sahip; ama grup yalnız Windows'ta çalıştığını ve IDE'sinin ücretli olduğunu düşündüğü için elendi.
- **Java:** ölçütlere en uygun bulunarak seçildi.

### 2.4 Ekonomik fizibilite

Grup, kendisini bu ürünü geliştirip satacak bir firma gibi düşünerek giderleri araştırdı. Gider kalemleri:

- Veritabanı ve bulut hizmeti alımı: her ay 500 ile 1000 dolar arası.
- Bakım ve ince ayar için bir veritabanı uzmanı.
- Masaüstü ve mobil uygulama için yazılımcılar (grafikte Yazılımcı 1 ve Yazılımcı 2).
- Ürünü firmalara tanıtıp eğitim verecek bir eğitmen.
- Yalnız ilk ay ödenen tek seferlik yazılım masrafları.

"Aylara Göre Giderler" grafiğinde 8 ay boyunca bu kalemler sütunlarla gösterildi; tablo notunda hesabın asgari brüt ücret 2943 TL ve dolar 7,64 TL alınarak yapıldığı yazıyordu (ekrandan, 00:10:00). Grafikte ilk ayda tek seferlik yazılım masrafı da yer alırken, son aylarda yalnız hizmet alımı ve danışmanlık ile veritabanı uzmanı giderleri kalıyordu.

> **Ders sonrası not:** Altyazıda dolar kuru "764 dolar" diye geçiyor; karede doğrusu "Dolar 7.64 TL" olarak okunuyor.

Ürünün iki şekilde satılabileceği düşünüldü: **her şey dahil** paket (veritabanı ve bulut hizmeti grubun) ya da firmanın **kendi veritabanını** kullandığı paket. İkinci durumda 8. ayda ne bulut hizmetine ne de veritabanı uzmanına gerek kalacağı için grubun bu müşteriye ilişkin sürekli maliyeti sıfıra iniyordu.

Başa baş noktası analizinde:

- Her şey dahil ürün 25.000 TL'ye satılırsa 8. ayda kendini amorti ediyordu.
- Diğer ürün 10.000 TL'ye satılırsa 10. ayda başa baş noktasına geliyordu.

<!-- BELİRSİZ: Başa baş hesabının ara değerleri (aylık toplam maliyetler) karelerde okunamadığı için doğrulanamadı. -->

### 2.5 Zaman fizibilitesi

Zaman planı konunun belirlenmesiyle başlayıp fizibilite, sistem analizi, sistemin kodlanması ve raporla biten bir tablo olarak verildi.

### 2.6 Diğer yazılımlarla karşılaştırma (alternatif fizibilite)

Grup beş benzer yazılım seçti ve her birinin eksiklerini kendi ürünüyle karşılaştırdı:

- **Birinci yazılım:** temel ihtiyaçların çoğunu karşılıyor, ama uygulama içinde tam bir arama işlevi yok; örneğin tek bir ürünü aramak mümkün değil. Kullanıcı deneyimi (UX) zayıf: kullanıcılar ilk girişte neyin nerede olduğunu bulamıyor, buton yapısı karışık ve renkler anlamsız.
- **İkinci yazılım:** her küçük işlem için ayrı bir pencere açıyor. Bazı durumlarda bu avantaj olabilir, ama genel kullanımda yorucu ve zaman alıcı. Grubun ürünü tek pencere üzerinden daha sade (minimalist) çalışıyor.
- **Üçüncü yazılım:** arayüzü çok eski; buna karşılık barkod sistemiyle iyi çalışıyor. En büyük dezavantajı çoklu depoyu desteklememesi; tek depolu bir işletme için çözüm olabiliyor.
- **Dia Depo Takip** (ekrandan, 00:15:00): içinde çok sayıda modül (tahsilat, muhasebe vb.) var. Bu modüller de isteniyorsa öne çıkar; yalnız depo ve stok yönetimi isteniyorsa grubun sade ürünü daha verimli.
- **Beşinci yazılım:** depo yönetimiyle ilgili raporlama zayıf; eklenmiş bir ürünün stok miktarı güncellenemiyor, bunun yerine her seferinde yeni ürün kaydı oluşturmak gerekiyor. Diğer modüllerle sıkı entegre olduğu için stok girişinde çok fazla bilgi isteniyor; bu da zaman kaybı yaratıyor.

<!-- BELİRSİZ: Birinci, ikinci, üçüncü ve beşinci yazılımın adları altyazıda bozuk ("EBS", "aynı bir küp", "SaraSoft", "Workif") ve ilgili anların karesi yok; beşincisi büyük olasılıkla Workcube'dur. -->

Bu karşılaştırmanın ardından bir **SWOT analizi** yapıldı: bütün yazılımların güçlü yönleri, zayıf yönleri, fırsatları ve tehditleri bir tabloya döküldü. Son olarak bir **karşılaştırma matrisi** kuruldu: grup kendi belirlediği değerlendirme ölçütlerine ağırlık verdi, her yazılımı puanladı ve sıraladı. Grubun yazılımı 6,7 puan aldı ve en yakın rakibinin 0,5 puan önünde çıktı.

> **Ek bilgi (derste anlatılmadı):** Ağırlıklı puanlama matrisinde her ölçütün ağırlığı ile o ölçütten alınan puan çarpılır ve çarpımlar toplanır. Ağırlıkları değerlendiren kişi belirlediği için sonuç öznel kalabilir; bu yüzden ağırlıkların gerekçesinin de yazılması iyi bir uygulamadır.

### 2.7 Use case diyagramı ve kullanım senaryosu

Use case diyagramında sisteme yalnız depo yöneticisinin girebildiği, müdahale gerektiğinde yazılımcının devreye girdiği belirtildi. Depo yöneticisinin işlevleri: seçilen depoya ürün ekleme, stok girişi ve çıkışı, depoların ürünlerini görüntüleme, günlük işlemler, tükenen ürünler, ürün silme, ürün arama ve depodaki ürünleri kategoriye göre filtreleme.

Ardından bir kullanım senaryosu (use case senaryosu) örneği verildi: **Ürün ekleme.**

- **Aktör:** depo yöneticisi.
- **İlgililer ve beklentiler:** depoya eklenecek ürünün stokta zaten bulunmaması.
- **Ön koşul:** aynı barkod ve isimde bir ürünün olmaması; depo yöneticisinin ürün bilgisini (ürün kimliği, ürün adı vb.) eksiksiz ve doğru girmesi.
- **Son koşul:** ürünün depoya eklenmiş olması.
- **Ana akış:** depo yöneticisi uygulamaya giriş yapar, eklemek istediği ürünün adını, barkod numarasını ve stok adedini girer; isterse ürünün daha önce eklenip eklenmediğini barkodla arayarak kontrol eder; bilgiler tamamsa butona basar ve ürünü depoya ekler.
- **Alternatif akış:** depo yöneticisi barkodu ya da başka bir bilgiyi yanlış girerse sistem hata mesajı verir.

Hoca burada bütün senaryoların tek tek anlatılmasına gerek olmadığını, bir örneğin yeterli olduğunu söyledi.

### 2.8 Analiz için UML kavramsal sınıf diyagramı

Grup üç sınıflı bir kavramsal sınıf diyagramı gösterdi (ekrandan, 00:20:00):

```text
Depo
  - urunler[] : Urun
  - islemler[] : Islem

Urun
  - urun_id : String
  - urun_adi : String
  - urun_fiyati : String
  - urun_miktari : double
  - urun_kategorisi : String
  - guncelleme-tarihi : Date

islem
  - islem_id
  - urun_id
  - urun_miktari : double
  - urun_gc : String
  - islem-tarihi : Date
  - islem-saati : Time

İlişkiler:
  Depo 1 ---- 0..* Urun
  Depo 1 ---- 0..* islem
```

Bir depoda birden fazla ürün (hiç olmayabilir de) bulunabileceği için ürün tarafında `0..*`, bir ürünün yalnız bir depoda olabileceği için depo tarafında `1` çokluğu kullanıldı. Aynı mantık işlemler için de geçerli. Tasarım sınıf diyagramında depo için bilgi görüntüleme, ürün için ekleme, silme, listeleme, arama ve filtreleme, işlem için günlük rapor ve işlem kayıtları fonksiyonları yer aldı.

> **Ders sonrası not:** Karede `urun_fiyati` alanının tipi `String` olarak görünüyor. Fiyat üzerinde hesap yapılacağı için sayısal bir tip (örneğin `double` ya da para birimi için ondalık tip) büyük olasılıkla daha uygundur.

### 2.9 Uygulama gösterimi

Canlı gösterimde şunlar görüldü:

- Depo 1, Depo 2 gibi depolar seçildiğinde o deponun ürünleri listeleniyor.
- Yeni ürün kaydı, hangi depo seçiliyse o depoya yapılıyor; kategori (örneğin hijyen) seçiliyor. Yeni eklenen ürün miktarı sıfır olarak geliyor. Aynı barkodla tekrar eklenmek istenirse sistem bu barkodda bir ürün olduğunu bildiriyor.
- Depodaki toplam ürün miktarı ve ürün çeşidi sayısı görülebiliyor.
- Kategoriye göre filtreleme ve barkodla arama yapılıyor; olmayan bir barkod arandığında hata mesajı veriliyor.
- Stok giriş-çıkış kaydıyla, örneğin satılan bir ürünün 40 adet çıkışı yapılıyor.
- Günlük raporlarda o gün depoya giren ve çıkan işlemler tarih ve saatleriyle tutuluyor.
- Tükenen ürünler (miktarı sıfır olanlar) ayrı listeleniyor ki tedarikçiden yeniden alınabilsin ya da üretilebilsin. "Stoku azalan ürünler" olarak bitenler ve 50'den az kalanlar düşünüldü.
- Ürün silme; silinmiş bir ürün tekrar silinmek istenirse "böyle bir barkoda sahip ürün bulunamadı" mesajı.
- Günlük raporlar ve tükenen ürünler, üst yönetime aktarılmak üzere metin dosyası olarak yazdırılabiliyor.

## 3. İnsan Kaynakları Personel Yönetim Sistemi

### 3.1 Amaç ve ön araştırma

İkinci grup, insan kaynakları departmanının kullanabileceği bir personel yönetim sistemi sundu. Sunum altı bölümden oluşuyordu. Ön araştırmada piyasadaki İK yazılımları incelendi. Modül karşılaştırmasında personel yönetimi ve işe alım bütün ürünlerde vardı.

Hoca karşılaştırma tablosundaki bazı modülleri sordu:

**Soru:** Çalışan portalı nedir?
**Cevap:** Çalışanların temel bilgilerinin şirketteki çalışanlar tarafından takip edilmesini sağlayan modüldür. Hoca, çalışanların bazı bilgilerini kendilerinin değiştirebildiğini ekledi.

**Soru:** Entegrasyon uyumluluğu, diğer uygulamalarla uyumluluk mu demek?
**Cevap:** Evet; ürün ERP ile entegrasyon ve ERP çözümleriyle uyumluluk sunuyor.

**Soru:** Bütçe simülasyonu nasıl bir şey?
**Cevap:** Ücret senaryoları modülüyle çalışan sayısında yapılan değişikliklerin bütçeye etkisini görmeyi sağlıyor. <!-- BELİRSİZ: Cevabın sonu altyazıda yarım kalıyor. -->

### 3.2 Ücret, platform ve sistem gereksinimi karşılaştırması

Ekrandaki tablo şöyleydi (ekrandan, 00:30:00):

| Özellikler | Logo J-HR | Genom | Zoho People | İK Personel |
|---|---|---|---|---|
| Ücret | Ana paket 6950+KDV TL; çalışan artışı 2800+KDV TL | (boş) | Essential paket çalışan başı $0.83 aylık; Professional paket çalışan başı $1.66 aylık | Ücretsiz |
| Kullanım | Ana paket Türkçe ve İngilizce; her ek dil desteği (3650+KDV) TL | Düzenli bakım ve güncellemelerle kullanım kolaylığı artırılıyor | Türkçe dahil 18 dil | Kullanıcı dostu arayüz, kolay kullanım |
| Platform | Web | Web | Web ve mobil | Windows, Linux |
| Sistem gereksinimi | 16 GB RAM, 10 GB disk | (boş) | Windows, macOS, Linux, Android, iOS; Internet Explorer 11+, Firefox 27+, Chrome 30+ | (boş) |

Sunumda Logo J-HR'ın yıllık ücretlendirme yaptığı, kurulum ve destek için ek ücret istediği; Logo J-HR, Genom ve Zoho People'ın ortak noktasının web üzerinde çalışmak olduğu belirtildi. Zoho People kişi başına fiyatlandırdığı için büyük bir şirket çok fazla ödeyecektir; bu yüzden küçük şirketler için daha mantıklı olabilir.

### 3.3 Fizibilite

Teknik fizibilitede dil olarak Java seçildi (çoklu platform desteği nedeniyle), geliştirme ortamı IntelliJ IDEA, veritabanı olarak daha hızlı ve kolay çözüm için H2 kullanıldı. Minimum ve önerilen donanım gereksinimleri (RAM, SSD, ekran çözünürlüğü) listelendi. <!-- BELİRSİZ: Donanım değerleri altyazıda bozuk ("2 GB, 3.5 ... 8 GB") ve o anın karesi yok. --> Zaman fizibilitesinde görev paylaşımı yapıldığı anlatıldı.

Ekonomik fizibilitede grup yalnız giderleri sundu. Hoca burada şu soruyu sordu:

**Soru:** Bu projenin faydasını düşündünüz mü?
**Cevap:** Grup, ileride reklam alınıp kullanıma geçilirse gelir elde edilebileceğini söyledi.

> **Hocanın vurgusu:** Ekonomik fizibilite denince yalnız gider anlaşılmamalıdır; projenin faydası da değerlendirilmelidir.

> **Ek bilgi (derste anlatılmadı):** Ekonomik fizibilitede maliyetler (geliştirme, donanım, personel, bakım) ile faydalar (gelir artışı, maliyet tasarrufu, zaman kazancı, daha iyi karar verme gibi somut ve somut olmayan kazançlar) karşılaştırılır. Geri ödeme süresi, başa baş noktası ve net bugünkü değer bu karşılaştırmada sık kullanılan ölçülerdir.

### 3.4 Use case ve gereksinim analizi

Sistem İK personelinin kullanımı için tasarlandığından use case diyagramında aktör İK personelidir; bazı işlemler veritabanına eriştiği için diyagramın sağında veritabanı da yer alır. İK personeli üç ana kısma erişir:

- **Personel:** personel ekleme, düzenleme, çıkarma.
- **Eğitim:** eğitim ekleme, silme, listeleme.
- **Maaş:** maaş çarpanı düzenleme, maaş hesaplama.

Maaş hesaplama dışındaki işlemler veritabanına erişir; maaş hesaplama elindeki bilgilerle yapılır.

Gereksinim analizi iki grupta verildi (ekrandan, 00:35:00):

- **Fonksiyonel:** Personel (ekleme, düzenleme, çıkarma); Eğitim (ekleme, düzenleme, listeleme); Maaş (hesaplama, maaş çarpanı düzenleme).
- **Fonksiyonel olmayan:** kullanılabilirlik, güvenilirlik, kullanıcı dostu arayüz, gizlilik.

### 3.5 Tasarım ve uygulama

Tasarımda bileşenlerin tekrar kullanılabilir olmasına dikkat edildi: örneğin bugün bir eğitim modülü varken yarın yeni bir modül eklenmek istenirse kodda çok sorun çıkmamalıdır. Bir İK sistemi çok farklı kullanıcı tipleri tarafından kullanılacağı için bu da gözetildi. Veritabanı tasarımında gereksiz (yinelenen) bilgi tutmamaya ve en az yer kaplamaya özen gösterildi.

Uygulamada kullanıcı adı ve şifreyle girilen bir giriş ekranından sonra üç sekme vardı: personel düzenleme, bordro işlemleri ve eğitim düzenleme. Yeni personel eklenirken ad, soyad, telefon, e-posta, departman (üretim, satış, muhasebe gibi), rol (ekip üyesi, yönetici vb.) ve işe başlama tarihi giriliyordu. Maaş, önceden belirlenen katsayılarla hesaplanıyordu: işe başlama tarihine göre yıllık maaş çarpanı, departmana göre çarpan ve role (kademeye) göre fark. Bordro ekranında departman bazında toplam maaşlar görülüyordu. Eğitim sekmesinde eğitim adı, alanı, tarihi, günü ve süresi girilerek eğitim ekleniyordu.

## 4. Satış Temsilcileri için Sipariş Yönetim ve Takip Sistemi

### 4.1 İş gücü, zaman planı ve benzer ürünler

Üçüncü grup, satış temsilcilerinin kullanacağı bir sipariş yönetim ve takip sistemi sundu. Organizasyon şemasında görev dağılımı ve zaman planı verildi: ön inceleme ve fizibilite için 5 gün, sistem analizi için 8 gün, tasarım için 9 gün.

Alternatif fizibilitede üç benzer ürün karşılaştırıldı. Karşılaştırma ölçütleri arasında ürün ve stok bilgisine erişim, müşteri bilgisine erişim, ekip yönetimi, sanal POS uygulaması, hazır sipariş oluşturma ve uygulama platformu (hepsi mobil) vardı. Fiyat bilgisine yalnız bir üründe ulaşılabildi: 5 kullanıcı için aylık 550 TL. <!-- BELİRSİZ: Karşılaştırılan ürünlerin adları altyazıda bozuk ("Space Plus", "SDR mobile", "Phobix"; fiyat için "Salesforce") ve karşılaştırma tablosunun karesi yok. -->

### 4.2 Use case diyagramı

Tek aktör satış temsilcisidir. İşlevleri (ekrandan, 00:45:00):

- Ürün listeleme
- Ürün detay inceleme
- Sipariş oluşturma
- Sipariş listeleme
- Müşteri ekleme
- Müşteri görüntüleme
- Tüm siparişleri görüntüleme
- Temsilci girişi

### 4.3 UML sınıf diyagramı ve varlık-ilişki diyagramı

UML sınıf diyagramı bir ürünün sipariş edilme sürecini modelliyordu. Bir üründen birden fazla sipariş verilebilir. Sınıflar ve sunumda sayılan alanlar:

- **Ürün siparişi:** ürün kimliği (product ID), sipariş kimliği (order ID), adet, fiyat.
- **Sipariş:** sipariş kimliği, müşteri kimliği (customer ID), sipariş zamanı.
- **Ürün:** kimlik, ad, fiyat, stok durumu (stokta var mı yok mu).
- **Müşteri:** kimlik, şirket adı, telefon numarası, adres.
- **Stok:** stok kimliği, ürün kimliği, kalan miktar.

Varlık-ilişki diyagramı, UML diyagramının hemen hemen benzeriydi; siparişler, ürünler, müşteriler, stok durumları ve ürün siparişleri varlıkları bir uygulama üzerinden birlikte yönetiliyordu.

> **Ek bilgi (derste anlatılmadı):** Sipariş ile ürün arasındaki ilişki çoktan çoğadır (bir siparişte birden çok ürün, bir ürün birden çok siparişte). İlişkisel modelde bu ilişki, "ürün siparişi" gibi bir ara tabloyla (iki yabancı anahtar ve adet, fiyat gibi ilişki nitelikleri) çözülür. Grubun tasarımı bu kalıba uymaktadır.

### 4.4 Bağlam ve ayrıntılı veri akış diyagramı

Özet akış diyagramında satış temsilcisi müşteri ve ürün listesi, sipariş oluşturma gibi işlemlerle sipariş yönetim ve takip sistemine veri gönderir; sistem de ürün, müşteri ve sipariş bilgisini temsilciye geri döndürür.

Ayrıntılı veri akış diyagramı şöyleydi (ekrandan, 00:50:00):

```text
Süreçler:
  1.0 Giriş Yap
  2.0 Profil Bilgileri
  3.0 Müşteri Görünle Veya Listele
  4.0 Ürün Listeleme Veya Görüntüleme
  4.0 Müşteri Oluştur
  5.0 Stok Bilgisi Aktar
  6.0 Siparişleri Listele Veya Görüntüle
  7.0 Sipariş Oluşturma

Veri depoları: Ürünler, Müşteriler, Stok, Siparişler, Giriş
Dış varlık: Müşteri Temsilcisi

Akışlar:
  Müşteri Temsilcisi --Sisteme Giriş--> 1.0 --Giriş Yapan Temsilci Bilgisi--> Giriş
  Giriş --Temsilci Bilgileri--> 2.0 --Temsilci Bilgileri--> Müşteri Temsilcisi
  Müşteri Temsilcisi --Müşteri Bilgileri--> 4.0 Müşteri Oluştur --Müşteri Bilgileri--> Müşteriler
  Müşteriler --Müşteri Bilgileri--> 3.0 --Müşteri Bilgileri--> Müşteri Temsilcisi
  Stok --Stok Bilgisi--> 5.0 --Stok Bilgisi--> 4.0 Ürün Listeleme
  Ürünler --Ürün Bilgileri--> 4.0 Ürün Listeleme --Ürün Bilgileri--> Müşteri Temsilcisi
  Müşteri Temsilcisi --Sipariş Oluştur--> 7.0
  Ürünler --Ürün Bilgileri--> 7.0 ;  Müşteriler --Müşteri Bilgileri--> 7.0
  7.0 --Sipariş Bilgisi--> Siparişler --Sipariş Bilgisi--> 6.0 --Sipariş Bilgisi--> Müşteri Temsilcisi
```

> **Ders sonrası not:** Diyagramda iki ayrı sürece aynı numara (4.0) verilmiş. Veri akış diyagramında her sürecin numarası tekil olmalıdır.

Sunumdaki anlatıma göre: temsilci önce müşteri oluşturur, müşteri bilgileri veri deposuna kaydedilir, listeleme ya da görüntüleme seçildiğinde bilgiler temsilciye geri gelir. Giriş yapıldığında sistem girişe göre profil bilgilerini gösterir. Sipariş oluşturmada ürün ve müşteri bilgileri gelir, temsilci sipariş bilgisini girer ve bunlar birleştirilerek sipariş oluşturulur. Stok bilgisi sisteme aktarılır ve ürün listeleme ekranından erişilir.

### 4.5 Ekran tasarımı ve uygulama

Arayüzde ana sayfa, ürün listesi (ürün detay ekranına bağlanır), müşteri listesi (müşteri detay ekranına bağlanır), sipariş sayfası (geçmiş siparişler ve sipariş detayları), arama sayfası ve yeni sipariş oluşturma sayfası (müşteri seçim ve ürün seçim alt ekranları) vardı. Bütün işlemler veritabanına REST API ile kaydediliyordu.

Uygulama React Native ile yazıldı; React Native tek bir kod tabanından hem iOS hem Android uygulaması çıkarmayı sağlar. Gösterim bir iPhone simülatöründe yapıldı: temsilci kullanıcı adı ve şifreyle giriyor, ana sayfada müşterileri için oluşturduğu siparişleri ve toplam satışı görüyor; siparişler ekranında hangi firmaya hangi üründen kaç adet satıldığı, firma detayında yetkili, telefon ve adres; ürünler ekranında stok adedi, fiyat ve ürünü sipariş etmiş firmalar; müşteriler ekranında temsilcinin müşterileri listeleniyor. Sipariş oluşturma ekranında firma seçiliyor, ürün ekleniyor, adet yazılıyor; toplam ürün adedi ve toplam fiyat canlı güncelleniyor ve sipariş kaydediliyor (ekrandan, 00:55:00).

## 5. Küçük ve Orta Ölçekli Şirketler için Proje Yönetim Sistemi

### 5.1 Amaç ve benzer ürünler

Dördüncü sunum tek kişilik bir projeydi: küçük ve orta ölçekli yazılım şirketleri ya da dijital ajanslar için projelerin takibini ve görev atamalarını hızlı ve verimli yapmayı sağlayan bir proje yönetim sistemi. Gerekçe olarak dosya ve yazışmaların tek ortamda toplanması, görev ve proje planlamasının, raporlamanın ve takibin kolaylaşması ve bu alandaki yazılımların neredeyse hepsinin yabancı kaynaklı olması gösterildi.

Benzer ürünler (ekrandan, 01:00:00):

| Ücretlendirme (yıllık) | Trello | Jira | Basecamp |
|---|---|---|---|
| | 210 $ | 168 $ | 1188 $ |

Genel özellikler: proje takibi, raporlama ve planlama; görev yönetimi ve iş akışı oluşturma; iş takvimleri ve kullanıcı yönetimi; takım iletişimi (mesajlaşma, dosya paylaşma).

> **Ders sonrası not:** Altyazıda Jira 160 dolar, Basecamp 1100 dolar diye geçiyor; karedeki tabloda 168 $ ve 1188 $ yazıyor.

Fizibilite sonrası karşılaştırmada **farklılıklar**: benzer ürünler CRM'lerle ilişkili çalışabiliyor, ücretlendirme politikaları var, kendi sunucu hizmetlerini de veriyor, iOS ve Android mobil uygulamaları var (sunulan sistemde yok). **Benzerlikler**: proje raporlama, takvim ve takip, mesajlaşma, görev yönetimi; mobil uygulama yerine mobil cihazlardan erişim için duyarlı (responsive) tasarım; proje ve göreve özel dosya paylaşımı.

### 5.2 Ekonomik ve teknik fizibilite

Geliştirme aşamasında sistemin ortalama 6500 TL'lik bir bilgisayarla çalışabildiği, Visual Studio Community ve MSSQL kullanıldığı, MSSQL'in sunucu hizmeti alındığında hizmete dahil olduğu belirtildi. Yazılımda Microsoft ürünleri tercih edildi: Windows tabanlı 4 GB RAM'li bir bilgisayar yeterli oldu, ASP.NET teknolojisi Visual Studio Community üzerinde kullanıldı. Sistem web tabanlı olduğu için Chrome, Firefox, Opera, Brave, Internet Explorer gibi modern tarayıcılarla erişilebiliyor. Ön yüzde HTML ve JavaScript kullanıldı. <!-- BELİRSİZ: Ön yüzde ek olarak kullanılan kütüphanenin adı altyazıda "unlar.js" diye bozuk geçiyor. -->

### 5.3 Kullanıcı hiyerarşisi ve süreç

Sistemde kullanıcılar hiyerarşiktir:

- **Admin:** sistemin yöneticisidir; yönetici (executive) oluşturabilir.
- **Yönetici:** en üst düzey yetkilere sahiptir; yönetici, şef ve çalışan oluşturabilir, ek olarak raporlama yapabilir.
- **Şef:** yalnız çalışan oluşturabilir; yeni projeler yaratır, projelere ait alt görevler tanımlar, görev ataması yapar, kullanıcıların ve projelerin takvimlerini görür, projeleri planlar.
- **Çalışan:** en az yetkili kullanıcıdır; kendine görev alır ve tamamlar, görev üzerinde mesajlaşır ve dosya paylaşır.

Her projenin kendi raporu, forum tarzı bir mesajlaşma paneli ve dosya paylaşım paneli vardır; görevlerin de ayrı mesajlaşma ve dosya panelleri vardır. Proje ve görev takibini kolaylaştırmak için takvim biçiminde, alt görevlerin ve ayrıntılarının etkileşimli görülebildiği bir gösterim gerekir. Projeler sürekli güncelleneceği için bir yerde yapılan değişikliğin diğer kullanıcılara anında yansıması gerekir; bunun için gerçek zamanlı iletişim (real time communication) kullanılmalıdır. <!-- BELİRSİZ: Gerçek zamanlı iletişim için kullanılan teknoloji altyazıda "sinyallerle" diye geçiyor; büyük olasılıkla ASP.NET'in SignalR kütüphanesidir. -->

Akış diyagramında her görevin bir projeye bağlı olması zorunludur. Görev durumu değiştiğinde şefe bildirim gider; şef, tamamlanan görevi onaylar ya da geri gönderir. Böylece görev için bir **onay döngüsü** oluşur: çalışan "teslim et" (deliver) der, şef ya geri gönderir (return) ve görev yeniden yapılır ya da onaylar.

### 5.4 Proje planı

Proje planı beş aşamada verildi ve bir Gantt şemasıyla gösterildi (ekrandan, 01:05:00):

- Sistem ihtiyaçlarının ve tasarımının belirlenmesi
- Veritabanının oluşturulması
- Web servislerin yazılması
- Ön yüz (front-end) fazının tamamlanması
- Testler ve hata ayıklama (debugging) fazının tamamlanması

Gantt şemasında sistem ihtiyaçları ve teknik fizibilite, sistem çatısı (proje mimarisi, veritabanı), sistem tasarımı (web servislerinin ve arayüz taslağının belirlenmesi), web servislerin yazılması (login, proje ve görev servisleri) ve ön yüzün tamamlanması (proje, görev, raporlama ve takvim ekranları) iç içe görevler olarak yer aldı. Web servislerinin yazılmasıyla ön yüzün yazılması eş zamanlı yürütüldü; bir servis hazır olunca hemen ön yüze bağlanması zaman açısından avantajlı bulundu.

### 5.5 Uygulama gösterimi

Giriş ekranından sonra solda projeler, görevler, takvim ve kullanıcılar sekmeleri vardı. Yeni proje açıklama, başlangıç ve bitiş tarihiyle ekleniyor; proje forumunda mesajlaşma ve dosya aktarımı yapılıyor, her işlem diğer kullanıcılara bildirim olarak düşüyor. Proje raporunda pasta grafikle (pie chart) projedeki görevlerin durumlarına göre sayıları gösteriliyor ve rapor PDF olarak alınabiliyor. Görev listesinde renkli işaretler görevin durumunu gösteriyor (yeşil: onaylanmış); görevler projeye, kullanıcıya, duruma ve içeriğe göre filtrelenebiliyor (ekrandan, 01:10:00). Bir görevin yanındaki simge alt görevleri olduğunu gösteriyor. Onaylanan görevler için performans ölçütü olarak küçük bir sayaç tutuluyor.

## 6. Depo ve Satış Yönetim Sistemi

Son sunumu eksik katılımlı bir grup yaptı; uygulamanın kodu gösterilemedi, sunum rapor üzerinden yürüdü. Hoca önce şu soruyu sordu:

**Soru:** Depo yönetimini seçmişsiniz; bu konuda fizibilite çalışmasıyla ilgili bir şeyler var mı?
**Cevap:** Fizibilite çok karşılaştırmalı olmasa da yapıldı. Sistem personel, müşteri, ürün, tedarik ve talep yönetimi gibi alt sistemlerle düşünülmüştü; zaman fizibilitesi analiz, tasarım ve gerçekleştirme aşamalarıyla planlanmıştı.

Fizibilitenin içeriği:

- **Teknik:** dil olarak C#, ortam olarak Visual Studio; veritabanı için SQL Server araçları uygun bulundu. <!-- BELİRSİZ: Veritabanı aracının adı altyazıda "Maya Studio" diye bozuk; büyük olasılıkla SQL Server Management Studio. --> Programın yaklaşık 1 GB bellek ve 1 GHz işlemcili bir bilgisayarda çalışabileceği düşünüldü.
- **Yasal:** Kişisel Verilerin Korunması Kanunu'na bağlı kalındığı sürece yasal engel bulunmadı.
- **Ekonomik:** 5 bilgisayar mühendisi ve onların kullanacağı 5 bilgisayar (her biri yaklaşık 6.000-7.000 TL) öngörüldü. Mühendis maaşı aylık ortalama 7.000 TL alınınca düzenli aylık gider $5 \times 7.000 = 35.000$ TL olur. İncelenen rakip muhasebe programının aylık ücreti 800 TL idi. Grup küçük ve orta işletmeler için daha ucuz bir çözüm olarak aylık 100 TL ücret düşündü: bir müşteri ortalama 5 yıl bağlanabilirse firma başına toplam $100 \times 12 \times 5 = 6.000$ TL gelir elde edilir (sunumda "kâr" diye anıldı).

> **Ders sonrası not:** 6.000 TL, gider düşülmeden hesaplanmış toplam abonelik gelirdir; kâr bulunması için bu müşteriye düşen geliştirme ve işletme giderlerinin çıkarılması gerekir.

Hoca ardından şunu sordu:

**Soru:** Use case diyagramına geçmeden önce depo yönetimiyle ilişkili başka uygulamaların kıyaslamasını yapamamış mıydınız?
**Cevap:** Yalnız bir rakip ürünün sayfasına bakılmıştı.

Use case diyagramlarında admin girişi her işlemin önkoşuluydu. Admin personel bilgisi girip silebiliyor, marka ve kategori ekleyebiliyor; müşteri, ürün, satış, depo ve tedarikçi işlemlerinde listeleme, ekleme, silme ve güncelleme yapabiliyordu. İki diyagram use case ilişkilerine iyi bir örnekti (ekrandan, 01:20:00):

```text
Use Case-8:
  Admin -- Admin Kayıt
  Admin -- Admin Giriş -- Satış İşlemleri -- Satış yap
  Satış yap --<<include>>--> Sepete Ekle

Use Case-9:
  Admin -- Admin Kayıt
  Admin -- Admin Giriş -- Satış Rapor İşlemleri -- Tarih Belirle
  Bugün --<<extend>>--> Tarih Belirle
```

Sunumdaki açıklamaya göre satış yapabilmek için sepette ürün bulunması zorunludur; bu yüzden "Satış yap", "Sepete Ekle"yi içerir (`include`). Satış raporu için tarih belirlenir; isteğe bağlı olarak bugünün tarihini doğrudan çeken "Bugün" işlevi bu adımı genişletir (`extend`).

> **Ek bilgi (derste anlatılmadı):** UML'de `include`, temel kullanım durumunun her çalıştığında içerilen davranışı da zorunlu olarak çalıştırdığını gösterir; ok, temel durumdan içerilen duruma doğrudur. `extend` ise genişleten durumun belirli bir koşulda temel duruma isteğe bağlı davranış eklediğini gösterir; ok, genişleten durumdan temel duruma doğrudur. Use Case-9'daki "Bugün → Tarih Belirle" yönü bu kurala uygundur.

## 7. Sunumlardan Çıkan Genel Dersler

Bu dersteki sunumlar ve hocanın soruları, bir bilgi sistemi projesinin değerlendirilmesinde şu noktaları öne çıkardı:

- **Alternatif fizibilite:** benzer ürünlerin özellik, fiyat, platform ve kullanım açısından karşılaştırılmasıdır. Bir tabloya yazılan her modülün ne işe yaradığı açıklanabilmelidir. Teknolojik altyapı seçimi (veritabanı, dil) teknik fizibilitenin konusudur, alternatif fizibilitenin değil.
- **Ekonomik fizibilite:** giderlerle birlikte fayda da gösterilmelidir; başa baş noktası ve gelir modeli (paket satışı, aylık abonelik, kullanıcı başı fiyat) bu değerlendirmenin parçasıdır.
- **Yasal fizibilite:** kişisel veri işleyen ya da işlemeyen her sistem KVKK açısından değerlendirilir.
- **Karşılaştırma araçları:** özellik tablosu, SWOT analizi ve ağırlıklı puanlı karşılaştırma matrisi birlikte kullanılabilir.
- **Analiz ve tasarım modelleri:** use case diyagramı ve senaryosu (aktör, ön koşul, son koşul, ana ve alternatif akış), sınıf diyagramı ve çokluklar, varlık-ilişki diyagramı, veri akış diyagramı ve ekran tasarımı, sistemin farklı yönlerini gösterir.
- **Sunum:** bütün senaryoları ya da bütün teknolojileri tek tek anlatmak yerine bir örnek ve temel kararların gerekçesi yeterlidir.

## Örnek Sorular

1. (derste sözlü, 00:28:28) Bir İK yazılımı karşılaştırma tablosundaki "çalışan portalı" modülü nedir?

   > **Çözüm:** Çalışanların kendi temel bilgilerini görüp izleyebildiği ve bazı bilgilerini kendilerinin değiştirebildiği modüldür.

2. (derste sözlü, 00:28:50) Karşılaştırma tablosundaki "entegrasyon uyumluluğu" ne anlama gelir?

   > **Çözüm:** Ürünün diğer uygulamalarla, özellikle ERP çözümleriyle entegre ve uyumlu çalışabilmesidir.

3. (derste sözlü, 00:29:06) "Bütçe simülasyonu" nasıl bir modüldür?

   > **Çözüm:** Ücret senaryolarıyla çalışan sayısında yapılan değişikliklerin bütçeye etkisini önceden görmeyi sağlar. <!-- BELİRSİZ: Sunumdaki cevap altyazıda yarım kalıyor. -->

4. (derste sözlü, 00:33:23) Yalnız gider tablosu içeren bir ekonomik fizibilitede eksik olan nedir? Bu projenin faydası nedir?

   > **Çözüm:** Fayda tarafı eksiktir. Hoca ekonomik fizibilitenin yalnız gider olarak anlaşılmaması gerektiğini vurguladı; sunan grup fayda olarak ileride reklam geliri elde edilebileceğini söyledi.

5. (derste sözlü, 01:15:03) Depo yönetimi konulu bir projede fizibilite çalışmasında neler olmalıdır?

   > **Çözüm (sunumdan):** Teknik (dil, veritabanı, donanım), yasal (KVKK), ekonomik (gider ve gelir), zaman fizibilitesi ve benzer ürünlerle karşılaştırma (alternatif fizibilite).

6. (derste sözlü, 01:18:16) Use case diyagramına geçmeden önce depo yönetimiyle ilişkili başka uygulamaların kıyaslaması yapıldı mı?

   > **Çözüm:** Sunan grup yalnız bir rakip ürünü inceleyebilmişti. Hocanın sorusu, analiz modellerine geçmeden önce alternatif fizibilitenin (benzer ürün karşılaştırması) yapılması gerektiğini gösterir.

## Dersin Toparlaması

Bu derste dört grup ve bir bireysel proje, yönetim bilgi sistemi projelerini sundu: çok depolu bir depo yönetim sistemi, bir insan kaynakları personel yönetim sistemi, satış temsilcileri için mobil bir sipariş takip sistemi, küçük ve orta ölçekli şirketler için web tabanlı bir proje yönetim sistemi ve bir depo-satış yönetim sistemi. Her sunum, dönem boyunca görülen proje yaşam döngüsünü izledi: ön inceleme, teknik-ekonomik-yasal-zaman fizibilitesi, benzer ürünlerle karşılaştırma, gereksinim analizi, use case, sınıf, varlık-ilişki ve veri akış diyagramları, ekran tasarımı ve uygulama.

Hocanın soruları iki noktada yoğunlaştı: alternatif fizibilitenin benzer ürünlerin karşılaştırılması olduğu ve ekonomik fizibilitede giderle birlikte faydanın da gösterilmesi gerektiği. Sunumlarda görülen SWOT analizi, ağırlıklı karşılaştırma matrisi, kullanım senaryosu kalıbı ve `include`/`extend` ilişkileri, derste anlatılan analiz araçlarının somut uygulamalarıdır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
