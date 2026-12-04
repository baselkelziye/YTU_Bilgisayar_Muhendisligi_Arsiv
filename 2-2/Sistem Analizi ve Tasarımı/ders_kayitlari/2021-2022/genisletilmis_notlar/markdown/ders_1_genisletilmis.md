# Ders 1 Genişletilmiş Notu: Bilgi Sistemi Türleri, Tarafları ve Geliştirme Süreci

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Gündemi ve Bilgi Sistemlerinin Amaçları
- 2. Bilgi Sistemi Türleri Piramidi
- 3. İşlemsel Bilgi Sistemleri
- 4. Ofis Otomasyon Sistemleri ve Bilgi Tabanlı İş Sistemleri
- 5. Yönetim Bilgi Sistemleri ve Karar Destek Sistemleri
- 6. Üst Yönetim Bilgi Sistemleri
- 7. Türlerin Özeti ve Bilgi Sistemleri Arası Etkileşim
- 8. Bilgi Sisteminin Tarafları
- 9. Bilgi Sistemi Geliştirme Süreci
- 10. Süreç Modelleri
- Örnek Sorular

## 1. Dersin Gündemi ve Bilgi Sistemlerinin Amaçları

Ders üç başlıktan oluşur (ekrandan, 00:05:00): bilgi sistemi türleri, bilgi sisteminin tarafları ve bilgi sistemi geliştirme süreci. İlk başlıkta türlerin neden ayrıldığı, farkları, amaçları ve hangi kullanıcılara hizmet ettikleri ele alınır. İkinci başlıkta bir bilgi sistemi projesini büyük bir şemsiye gibi düşünüp bu projede yer alan bütün paydaşların rollerine, görevlerine, sorumluluklarına ve taşımaları gereken özelliklere bakılır. Üçüncü başlıkta bir bilgi sisteminin hangi adımlarla geliştirildiği ve bunun için önerilmiş süreç modelleri, ayrıntısına girmeden tanıtılır. Hoca süreç modellerinin ayrıntısının yazılım mühendisliği dersinde görüleceğini belirtti.

Önceki dersteki tanım hatırlatıldı: bir bilgi sisteminin mutlaka bir amacı vardır. Sıfır ya da daha fazla girdisi olur ve bu girdiler genellikle veri olarak adlandırılır. Bilgi sistemi bu verileri işler, saklar, dağıtır ya da başka işlemlerden geçirir ve sonunda işlenmiş, ilişkilendirilmiş bilgi olarak çıktı üretir.

Bilgi sistemlerinin amaçları türüne göre farklılaşır. Hocanın saydığı amaçlar şunlardır:

- Belli bir problemin analizi ve durumunun belirlenmesi.
- Bir işletme, hastane ya da okul gibi bir kurumun günlük işlerinin yürütülmesine destek olmak, hatta bu işleri tamamen üstlenmek.
- Ürünün tasarımından prototiplemesine, testlerine, üretimine ve üretim kontrolüne kadar süreçlerin yürütülmesi ve takibi.
- Yönetim faaliyetlerine destek: anlamlı çıktılar, ileriye dönük öngörüler ve mevcut durumun çeşitli kırılımlarda raporlanması.
- Karmaşık nesnelerin canlandırılması, kontrolü ve koordinasyonu.
- Karar almaya destek.

Yani tek bir amaç yoktur; türler farklılaştıkça amaçlar da hizmet edilen kitlenin beklentilerine göre özelleşir.

## 2. Bilgi Sistemi Türleri Piramidi

Hoca dört seviyeli bir piramitle altı bilgi sistemi türünü gösterdi (ekrandan, 00:10:00). Piramidin solunda türler, içinde her seviyenin örnek işleri, tabanında ise işletmenin birimleri yer alır.

| Seviye (alttan üste) | Tür | Slayttaki örnek işler |
|---|---|---|
| İşlemsel seviyedeki sistemler | İşlemsel Bilgi Sistemleri (İBS) | Sipariş takibi, sipariş işleme, makine kontrolü, tesis/fabrika programlama, hammadde hareketleri kontrolü, nakit yönetimi, bordro yönetimi, borçlar muhasebesi, alacaklar muhasebesi, tazminat, eğitim ve geliştirme, işçi kaydı tutma |
| Bilgi seviyesindeki sistemler | Bilgi Tabanlı İş Sistemleri (BTİS), Ofis Otomasyon Sistemleri (OOS) | Bilgisayar destekli tasarım/üretim, simülasyon, sanal gerçeklik, kelime işlem, doküman yönetimi, elektronik takvim |
| Yönetim seviyesindeki sistemler | Yönetim Bilgi Sistemleri (YBS), Karar Destek Sistemleri | Satış yönetimi, satış bölge analizi, envanter kontrolü, üretim programlama, yıllık bütçeleme, maliyet analizi, yatırım analizi, fiyat/kâr analizi |
| Stratejik seviye sistemleri | Üst Yönetim Bilgi Sistemleri (ÜBS) | 5 yıllık satış tahmini, 5 yıllık plan, 5 yıllık bütçe planlama, kâr planlama, iş gücü planlaması |

Piramidin tabanındaki birimler: satış ve pazarlama, üretim, finans, muhasebe, insan kaynakları.

> **Ders sonrası not:** Slaytta karar destek sistemlerinin kısaltması "DDS" olarak yazılıydı. Hoca bunun yanlış yazıldığını, İngilizce adın Decision Support Systems olduğunu söyledi. Türkçe kısaltma ise sonraki slaytlarda da kullanıldığı gibi KDS'dir.

Hoca seviyeleri çalışan profilleriyle de eşleştirdi. En alttaki işlemsel seviye, işin doğrudan yapıldığı, "mavi yaka" diye anılabilecek çalışanların da yoğun kullandığı kısımdır. Bilgi seviyesi mühendislik ve tasarım gibi doğrudan üretim olmayan ama üretime yönelik çalışmaların yapıldığı, "beyaz yaka"nın çalıştığı kısımdır. Bunun üstü yönetim kademesi, en üstü ise "patron kademesi" diye nitelenen üst yönetimdir.

## 3. İşlemsel Bilgi Sistemleri

İşlemsel bilgi sistemleri (İBS, İngilizce Transaction Processing Systems, TPS) piramidin en altındaki, en geniş seviyeyi oluşturur. Bir üretim fabrikası düşünüldüğünde stok, hammadde, satış, pazarlama, üretim, finans, muhasebe, insan kaynakları ve yönetim gibi bütün birimlere hizmet edebilirler. Doğrudan kullanıcıları bütün departmanlarda, her seviyedeki insanlardır. Günlük işlerin yapılmasını sağlarlar ve bilgi sistemlerinin amaçlarının çoğunu karşılarlar. Hocaya göre günlük hayatta karşılaştığımız ve adı genellikle "bilgi sistemi" diye biten sistemlerin çoğu işlemsel bilgi sistemidir.

Slayttaki tanım (ekrandan, 00:30:00): işlemsel bilgi sistemleri başka sistemlere giriş ve temel oluşturur. İşlenmiş veriyi sınıflar, saklar, bakımını yapar, değiştirir, güncelleştirir ve geri çağırır. Slayttaki akış şöyledir:

```text
Girdiler : Veri toplama, hazırlama, giriş
    |
    v
İşlem    : Saklama, geri çağırma, sınıflama, sıralama, güncelleme
    |
    v
Çıktılar : Raporlar, sorgu cevapları, diğer sistem girdileri, ürün
```

Slayttaki örnekler: satış izleme, envanter düzenleme, fatura hazırlama, kartlı geçiş.

### 3.1 Örnek: Öğrenci Bilgi Sistemi

Hoca en tanıdık örnek olarak üniversitenin öğrenci bilgi sistemini verdi. Girdileri öğrenci, ders ve akademisyen bilgileridir; bunlar sisteme tanıtılır. İşlemler arasında ders planının oluşturulması, öğrencinin seçtiği derslere kaydının yapılması, ders listelerinin gösterilmesi, öğretim üyesinin sınav tanımlaması, not girmesi, sınav ağırlıklarını değiştirmesi ve dönem sonunda başarı durumunun hesaplanmasını talep etmesi vardır. Çıktılar harf notları ve puan karşılıklarıdır; bunlar ilgili yerlere işlenip kaydedilir. Böylece günlük işlerin yapıldığı tipik bir işlemsel bilgi sistemi ortaya çıkar.

### 3.2 Diğer Örnekler

Sipariş takibi ve işleme, bir makinenin kontrolü, tesisin ya da fabrikanın haftalık iş planı gibi programlanması, hammaddelerin kontrolü, finans tarafında nakit yönetimi, muhasebede bordro üretimi, borç ve alacakların takibi işlemsel sistemlerdir. Örneğin bir firma on bankayla çalışıyorsa, müşterilerin bazı bankalara para yatırması ve firmanın bazı bankalardan ödeme yapması gibi hareketlerin bir araya getirilip yönetilmesi gerekir; bunu yapan muhasebe sistemi bir işlemsel bilgi sistemidir. İnsan kaynaklarında izinlerin, eğitimlerin ve çalışanların takibi, maaş ya da işten çıkarmada tazminat hesabı da aynı gruptadır.

### 3.3 Örnek: Kartlı Geçiş Sistemi

Hoca, bir kartlı geçiş sisteminin bile işlemsel bilgi sistemi olduğunu adım adım gösterdi:

- Veri toplama: Üniversite kapısındaki turnikede RFID çipli akıllı kart okutulur. Sistem etiketin seri numarasını okuyup merkeze gönderir. Bu numara klavyeyle de girilebilirdi; kart okutmak işi daha kolay ve hızlı yapar.
- İşlem: Seri numarasının kime ait olduğuna, bu öğrencinin sistemde tanımlı olup olmadığına ve girişini engelleyen bir durum bulunup bulunmadığına bakılır.
- Çıktı: Giriş uygunsa turnikenin yeşil ışığı yanar, kilidi açılır ve döner. Ayrıca içerideki toplam öğrenci sayısı bir artar ve bu bilgi bir rapora ya da yönetim bilgi sistemine gönderilebilir.
- Çıkışta aynı işlemler tersinden yapılır.

Sistem fiziksel bir donanım (turnike, kart okuyucu) kullansa da girdi, işlem ve çıktı yapısıyla bir işlemsel bilgi sistemi olarak formüle edilir.

## 4. Ofis Otomasyon Sistemleri ve Bilgi Tabanlı İş Sistemleri

Piramidin ikinci seviyesi bilgi seviyesidir. Burada iki tür vardır: ofis otomasyon sistemleri ve bilgi tabanlı iş sistemleri (Knowledge Based Systems). İkisi de bilgiyle çalıştığı için bu seviyeye konur.

### 4.1 Ofis Otomasyon Sistemleri

Ofis otomasyon sistemleri günlük ofis işlerini yapmayı sağlar: yazı yazmak, elektronik hesap tablosu hazırlamak, çalışanların ve departmanların iş takvimini takip etmek, toplantı yapmak (dersin yapıldığı görüntülü görüşme ortamı da buna örnektir), doküman yönetimi, haberleşme ve e-posta. Hoca Microsoft Office, OpenOffice ve LibreOffice gibi paketleri, kelime işlemci, hesap tablosu, sunum ve e-posta programlarını, faks ve telekonferansı, görüntülü görüşme ve mesajlaşma uygulamalarını örnek verdi.

Hoca burada bir soru sordu ve kendisi cevapladı: ofis otomasyon sistemleri de günün sonunda birer işlemsel bilgi sistemi değil midir? Gerçekten de girdi olarak yazdığımız metni, hesap tablosundaki sayıları ya da takvime yazdığımız toplantıları alırlar. Bunları işlerler: örneğin toplantı saatinden on dakika ya da yarım saat önce hatırlatma yaparlar, belirli bir konuda e-posta gelince bildirim gönderebilirler. Çıktı da üretirler: hesap tablosundan grafik oluşturmak gibi.

Yine de ofis otomasyonu ayrı bir tür olarak konumlandırılır. Bunun iki nedeni vardır:

- Belli bir işlem için değil, çok genel amaçlı tasarlanmıştır. Bir fabrikada da bir eğitim kurumunda da hiçbir değişiklik yapmadan kullanılabilir. Bir fabrikaya özel yapılmış işlemsel bilgi sistemi ise alınıp bir üniversitede kullanılamaz.
- Doğrudan bilgiyle etkileşir; bu yüzden ikinci seviyede tutulur.

### 4.2 Bilgi Tabanlı İş Sistemleri

Bilgi tabanlı iş sistemleri bilgiyi kullanarak iş üretilmesini sağlar. Hocanın örneği: yangın söndürme cihazı üreten bir firma, genelde silindir biçiminde olan söndürücü yerine küp biçiminde, saplı yeni bir söndürücü tasarlamak istiyor. Bu tasarımı dijital ortamda yapmayı sağlayan CAD (bilgisayar destekli tasarım) uygulamaları, örneğin AutoCAD ya da SolidWorks benzeri araçlar, tam bir bilgi tabanlı iş sistemidir. Çünkü hem kullanıcının hem başka girdilerin sağladığı bilgiyi kullanarak bir işe yönelik çıktı, yani bir tasarım üretir. Bu ürünün bir makine tarafından üretilmesini ve üretiminin kontrolünü sağlayan CAM (bilgisayar destekli üretim) sistemleri de bu gruptadır.

Simülasyon da bu türün işidir: "şu girdiler değişirse ne olur" sorusu para piyasası ya da üretim planlaması için sorulabilir. Örneğin bir hammadde gelmediğinde ya da doğal gaz azaldığında üretimin ve maliyetlerin nasıl değişeceği simüle edilebilir. Sanal ve artırılmış gerçeklik uygulamaları da bilgi seviyesindeki sistemler arasında sayılır.

Hoca ilerleyen slaytta şunu da vurguladı: bu sistemler insanın yerini almaz, tasarımı yine insan yapar. Bilgi tabanlı iş sistemleri özel bir işlemsel bilgi sistemi gibidir ama yalnız bilgiyle çalışır ve seviyesi üretimden çok üretim öncesidir.

## 5. Yönetim Bilgi Sistemleri ve Karar Destek Sistemleri

Piramidin üçüncü seviyesi yönetim seviyesidir. Burada da iki tür vardır: yönetim bilgi sistemleri (YBS, Management Information Systems, MIS) ve karar destek sistemleri (KDS, Decision Support Systems). Bunlar doğrudan yöneticilerin kullandığı sistemlerdir; işlerin yapılması ya da üretim faaliyetlerine girdi sağlanması için değildir.

### 5.1 Yönetim Bilgi Sistemleri

Yönetim bilgi sistemlerinin temel amacı bir şirketin, kuruluşun ya da üniversitenin işleyişinin, işlerin doğru gidip gitmediğinin ve planlamanın doğru yapılıp yapılmadığının takibi, kontrolü ve raporlanmasıdır. Gerektiğinde karar desteği de sağlar. En önemli işi durumun dashboard'lar aracılığıyla görsel ve sayısal olarak raporlanmasını sağlamak, gerektiğinde karar destek sistemiyle birlikte öngörüler sunmaktır.

Hoca yönetim bilgi sistemlerini birkaç boyuttan inceledi:

- İşlem boyutu: Uygulamaların veritabanları ya da bir veritabanı yönetim sistemi kullanılır. Esas işler rapor üretmek, veri üzerinde analiz yapmak ve karar desteği için kullanılacak verileri üretmektir.
- Yönetim boyutu: Alt yönetim (şef kademesi) işlemleri kontrol etmek için kullanır; örneğin işlemsel sistemlerin ve üretim hattının doğru çalışıp çalışmadığına, verilerin güncel olup olmadığına bakar. Orta yönetim (müdür kademesi) satış, pazarlama, muhasebe ve üretim ekipleri arasında kaynak paylaşımının düzgün yapılıp yapılmadığını analiz eder. Genel müdür seviyesinde stratejik plan ve hedefler için kullanılabilir.
- İşlev boyutu: Birimler arasındaki bilgi farklılıklarını dengeler ve bilgi akışını sağlar; örneğin satış birimindeki bazı bilgilerin muhasebe ya da stok birimiyle paylaşılması trafiğini yürütür.

Yönetim bilgi sistemleri ayrı üniversite programlarının konusu olacak kadar geniş bir alandır.

### 5.2 Karar Destek Sistemleri

Karar destek sistemleri işlemsel bilgi sistemlerini dinler: çıktılarını izler ya da bunları bir veri ambarında takip eder. Geçmiş verilerle çalışarak öğrenmiş bir modeli çalıştırır ve kullanıcının talep ettiği girdiye göre oluşacak çıktıyı sunar. Burada makine öğrenmesi teknikleri sıkça kullanılır.

Hocanın örneği: bir ürünün fiyatını takip eden siteler, her satıcıdaki fiyatı, son üç ya da altı aydaki en yüksek ve en düşük fiyatı gösterir. Bazıları geçmiş fiyat verilerinin gidişatına bakarak birkaç gün sonrası için fiyat tahmini de verir. Karar destek sistemi tam olarak böyle çalışır. Bu sonucu kullanabilir ya da "beğenmedim" deyip atabilirsiniz; karar destek sistemi yalnız destek olur, yol gösterir.

Fiyat-kâr analizi, maliyet analizi, üretim planlaması ve bölgesel satış analizi araçları da karar destek sistemleridir. Hoca burada bir ayrım yaptı: yalnız mevcut verilerin izlendiği bir dashboard karar desteği sunmaz, yalnız bilgi sunar; buna analitik raporlama denir. Haftalık, günlük, bölgesel, yıllık, satıcı ya da bayi türüne göre kırılımlar yaratılabilen ve buna göre çıktılar üretilen ortamlar ise karar destek sistemine dönüşür.

Slayttaki tanım (ekrandan, 00:35:00):

- Planlı ya da plansız karar vermek için tüm aşamaları destekleyen sistemdir.
- Raporlardan çıkan planlı bilgi akışı ile çözüme özeldir. Bu bilgi akışı örneğin yönetim bilgi sistemlerinin raporları olabilir; başka veri kaynakları da olabilir.
- İçerebilecekleri: özelleştirilmiş programlama dili; istatistiksel, optimizasyon, olasılık ve finans analizleri; veritabanı; grafik gösterim; tahmin, hedef arama, rapor.

Özelleştirilmiş programlama dili, kullanıcının kendi betiğini yazıp özel bir sorgu diliyle yeni bir model oluşturabilmesi anlamına gelir. Günümüzde Python ailesi çok kullanılır; hoca scikit-learn gibi kütüphanelerle birçok makine öğrenmesi algoritmasının karar destek ürünlerinde kullanıldığını söyledi. Veriyle çalıştığı için bir veritabanına, verileri görselleştirmek için grafik gösterim araçlarına, tahminleme ve belirli bir hedefi tutturmak için gereken parametrelerin bulunması (hedef arama) ile bileşke raporlar için de araçlara ihtiyaç duyar.

Slayttaki yapı diyagramı (ekrandan, 00:35:00):

```text
+-----------------------------------------------+
|  [Veri] <-----------------> [Karar Modelleri] |
|     ^                              ^          |
|      \                            /           |
|       v                          v            |
|        [Karmaşık Yazılım Sistemi]             |
+-------------------^---------------------------+
                    |
                    v
               [Kullanıcı]
```

Kullanıcı yalnız karmaşık yazılım sistemiyle muhataptır. Bu sistem çalışırken veri alıp verir ve karar modellerini (temel istatistik, finansal seri analizi ya da makine öğrenmesi modelleri) kullanarak kullanıcıya bir sonuç verir. Örneğin "bu ürünün fiyatı şu kadar olur" ya da "tanesinden şu kadar kâr elde etmek için üretim maliyetinin şu kadar olması gerekir" gibi bir tahmin üretir. Kullanıcı bunu kullanmak zorunda değildir.

### 5.3 Uzman Sistemler

Slaytta soru işaretiyle verilen uzman sistemler, karar destek sistemlerinin özel bir hâlidir. Uzman sistem, bir işin karar destek çıktılarıyla otomatik olarak yapılmasını ve sürdürülmesini sağlar.

Hocanın örneği: bir uzman sistem üretim bilgi sisteminden gelen bilgileri, yani her saat kaç parça üretildiğini dinliyor. Stokları, stok yenileme aralıklarını ve hammaddelerin nasıl geldiğini de gözlüyor. Üretim hızının arttığını, stok harcama hızına karşılık stok besleme hızının düşük kaldığını görünce "daha sık sipariş vermem gerekiyor" çıktısını üretiyor. Sipariş sıklığını bir haftadan altı ya da beş güne indiriyor ve sipariş işlemlerinin otomatik olarak bu aralıkla çalışmasını sağlayacak biçimde işleri yeniden düzenliyor.

Fark şudur: karar destek sistemi yalnız çıktı üretir, kullanıp kullanmamak bize kalır. Uzman sistem de aynı şekilde çıktı üretir ama bu çıktıyı bir geri besleme mekanizması gibi kullanarak sistemdeki başka işleri otomatik olarak değiştirir. Yani süreci insan eli değmeden iyileştiren sistemlerdir.

> **Ek bilgi (derste anlatılmadı):** Literatürde "uzman sistem" terimi daha çok, bir alan uzmanının bilgisini kurallar biçiminde saklayıp çıkarım motoruyla sonuç üreten yapay zekâ sistemleri için kullanılır. Derste ise terim, karar destek çıktısını otomatik olarak uygulayan sistemler anlamında kullanıldı.

## 6. Üst Yönetim Bilgi Sistemleri

Piramidin en üstündeki turuncu alan üst yönetimdir: CEO, CTO, CFO gibi "C" harfiyle başlayan yöneticiler, yönetim kurulu başkanı, sahipler ve kurucu ortaklar. Üst yönetim bilgi sistemleri her şeyin tepesindedir ve stratejik seviyede çalışır. Cevap aradıkları sorular şunlardır: nasıl bir iş gücü planlaması yapılmalı, kâr nasıl artırılır, beş yıllık strateji nasıl oluşturulmalı, beş yılda neler satılır, yeni bir pazara girilmeli mi, bu pazar ne kadar kâr getirir ya da ne kadar maliyet doğurur, bütçe nasıl planlanmalı. Bunun için alttaki bütün sistemlerden beslenirler.

Kullanıcıları az olduğu için örnekleri de azdır ve genellikle kuruma özel geliştirilirler. Üst yönetim çoğu zaman tek bir işle ilgilenmeyip farklı sektörlere de girdiği için bu sistemler dış kaynaklardan rakip ve pazar bilgisi de toplar. "İlaç sektörüne girelim mi", "elektrik üretimi sektörüne girelim mi" gibi stratejik kararlar için hem şirket grubunun eski bilgileriyle hem de dışarıdan toplanan rakip bilgileriyle çalışarak stratejik karar desteği üretirler.

Slayttaki ayrıntılar (ekrandan, 00:40:00):

- Stratejik seviyede: işletme dışı veriler; YBS + KDS ile işletme içi verileri alır; veri madenciliği: OLAP, drill down analizleri.
- Hedefler: işletmenin performansı ve rakip aktivite takibi, sorunların görülmesi, fırsatların değerlendirilmesi, ileriye dönük tahmin yapılması.

Slayttaki diyagram:

| Kaynak | İçerik |
|---|---|
| İşletme içi veri | İBS ve YBS verileri, finansal veriler, ofis sistemleri, modelleme analiz |
| İşletme dışı veri | Rakipler, borsa, yasal düzenlemeler |
| ÜBS uçbirimi (çıktı) | Grafikler, arayüzler, rapor ve ekranlar |

Sorunların öngörülmesi için öngörüsel (predictive) analizler kullanılır. Sonuçta üst yönetim, grafikler, arayüzler ve raporlarla birlikte stratejik yatırım kararlarında yol gösterici karar destek çıktıları alır.

## 7. Türlerin Özeti ve Bilgi Sistemleri Arası Etkileşim

### 7.1 Türlerin Özet Tablosu

Hoca bir tabloyla bütün türlerin girdilerini, işlemlerini, çıktılarını ve kullanıcılarını özetledi. Aşağıdaki tablo hocanın anlatımından kurulmuştur. <!-- BELİRSİZ: özet tablonun slaytı karelerde görülmedi; hücreler altyazıdaki anlatımdan alındı -->

| Tür | Girdi | İşlem | Çıktı | Kullanıcı |
|---|---|---|---|---|
| İşlemsel bilgi sistemleri | İşlemler, olaylar | Bölüm 3'teki işlemler | Ayrıntılı raporlar, listeler, özetler | İşletim personeli, şef seviyesi |
| Ofis otomasyon sistemleri | Her tür doküman | — | — | Sekreterler, muhasebeciler, alt kademe yöneticiler |
| Bilgi tabanlı iş sistemleri | Tasarım özellikleri, bilgi tabanı | Modelleme, simülasyon | — | Uzmanlar, teknik personel |
| Yönetim bilgi sistemleri | Kayıtlar, veri ve modeller | Raporlama, modelleme, temel analizler | — | — |
| Karar destek sistemleri | — | Analiz | Özel raporlar, tahminler, simülasyonlar | Uzmanlar, yöneticiler, orta kademe yönetim |
| Üst yönetim bilgi sistemleri | — | Stratejik ve öngörüsel analizler (kârlılık, maliyet, pazar) | — | Üst yönetim |

Tabloda "—" olan hücreler derste sözlü olarak söylenmedi.

### 7.2 Bilgi Sistemleri Arası Etkileşim

Slayttaki diyagram (ekrandan, 00:45:00) türler arasındaki bilgi akışını oklarla gösterir:

| Kaynak | Hedef |
|---|---|
| İşlemsel Bilgi Sistemleri (İBS) | YBS, KDS, BTİS ve OOS |
| Bilgi sistemleri (BTİS ve OOS) | YBS, KDS |
| Yönetim Bilgi Sistemleri (YBS) | BTİS ve OOS, KDS, ÜBS |
| Karar Destek Sistemleri (KDS) | ÜBS |
| Üst Yönetim Bilgi Sistemleri (ÜBS) | (yalnız alır) |

Hocanın yorumu:

- İşlemsel bilgi sistemleri en alttadır. Çalışmak için başka bir türden girdiye ihtiyaç duymazlar, yalnız çıktı üretirler. Karar destek ve yönetim bilgi sistemleri rapor, analiz ve tahmin sonuçlarını üretmek için bilgiyi buradan, örneğin üretim ve satış süreçlerinden alır. Bilgi tabanlı sistemler ve ofis otomasyonu da buradan girdi alır. Bu düğümden bütün oklar dışarı çıkar.
- Karar destek sistemleri birçok türden bilgi alır ama yalnız bir türü besler: üst yönetim bilgi sistemlerini.
- Yönetim bilgi sistemleri karar destek sistemlerine rapor sunar, bilgi tabanlı sistemleri ve gerektiğinde ofis uygulamalarını besler, bu sistemlerden de bilgi alır. Üst yönetim bilgi sistemlerini mutlaka beslemek durumundadır.
- Üst yönetim bilgi sistemleri hep alıcıdır. Ortadaki türler hem alıcı hem vericidir.

## 8. Bilgi Sisteminin Tarafları

Bir bilgi sisteminin tarafları şunlardır: kullanıcı (müşteri), yöneticiler, sistemin oluşturulmasında rol alan sistem analistleri ve sistem tasarımcıları (alt kırılımlarıyla), yazılımcılar ve sistemin çalışması ile bakımı boyunca, yani bütün hayatı boyunca eğitim, bakım ve her türlü konuda destek veren destek personeli. Hoca bu altı rolü, alt kırılımlarıyla birlikte daha fazla rolü, sırayla açtı.

### 8.1 Kullanıcı

Slayttaki maddeler (ekrandan, 00:50:00): sistemin varoluş sebebi, en önemli parça; müşteri; sistemden beklentileri tam belirlenmeli; sistemin nasıl başarıya ulaşacağı tespit edilmeli; teknik değil, işlev ve kullanım önemli.

Kullanıcı sistemi talep eden, kullanacak olan ve sistemin esas faydayı sağlayacağı taraftır. Kullanıcının aklı başında olmalıdır; yani hedeflenen sistemden beklentilerini tam olarak belirleyebilmeli ve ifade edebilmelidir. Taleplerini ne kadar muğlak, ucu açık ve anlaşılmaz biçimde iletirse o kadar tehlikeli bir kullanıcıdır. Çünkü analiz tamamlandıktan sonra bile "ben bunu dememiştim", "bu iş böyle olmuyor", "biz bu işi böyle yapmıyoruz" diyerek işlerin baştan yapılmasına yol açabilir.

Kullanıcı gözünde sistemin teknik ayrıntılarının, çok özel durumlar dışında, hiçbir önemi yoktur. Uygulamanın Java, C ya da .NET teknolojileriyle yazılması, monolitik ya da mikroservis mimarisinde kurulması, bulutta mı yerel sunucuda mı çalıştığı onu ilgilendirmez. Hocanın benzetmesiyle sistem bir kara kutudur: bilgisayarımız kodlarımızı çalıştırsın, görüşmelerimizi yapabilelim, günlük işlerimizi görelim yeter; içinde hangi marka işlemci olduğu kullanıcı olarak önemli değildir. Kullanıcı için en önemli şey beklentilerinin karşılanmasıdır; karşılanıyorsa sistemi başarılı sayar. Bu yüzden başarı kriterlerinin ne olduğu ve nasıl ölçüleceği en başta kullanıcıyla birlikte belirlenmelidir.

> **Hocanın vurgusu:** Müşteri her zaman haklıdır, ama müşteriyi yönlendirebilmek de gerekir. İsteklerini anlatamayan ve işe tam hakim olmayan bir kullanıcıyı bir şekilde bizim düzeltmemiz gerekir.

### 8.2 Yönetici

Bilgi sistemlerinde iki tür yönetici vardır (ekrandan, 00:55:00): proje yöneticisi ve üst düzey yönetici.

Proje yöneticisi daha teknik bir roldür ve proje ekibinin başındadır. Analistten programcıya, testçiden tasarımcılara kadar bilgi sistemini geliştiren bütün ekibi yönetir. Esas amacı verilen kaynakları (insan kaynağı, zaman, yazılım ve donanım altyapısı gibi teknik kaynaklar) etkin kullanarak projenin bu kısıtlar altında kullanıcının isteklerini karşılayacak biçimde başarıya ulaşmasını sağlamaktır. Bunun için ekibi sevk ve idare etmeli, iş kırılım yapısını belirleyebilmeli, işlerin plana uygun yürümesini sağlamalı, gerektiğinde yönlendirme ve güncelleme yapmalıdır. Slayttaki maddeler: projenin başarıya ulaşması, proje ekibinin sevk ve idaresi, işlev ve plan önemli.

Hoca proje yöneticiliğinin bir anda olunacak bir rol olmadığını vurguladı. Önce diğer rollerden geçilir, yapılan işler deneyimlenir; bütün süreç hakkında bilgi sahibi olunduğunda, her işin aşağı yukarı nasıl yapılacağı, ne kadar süreceği ve ne kadar insan kaynağı gerektireceği tahmin edilebildiğinde ve gerektiğinde müdahale edebilecek donanıma ulaşıldığında proje yöneticisi olarak çalışılabilir.

Hoca ek bilgi olarak Project Management Institute'un (PMI) programlarından söz etti. Proje yönetimi bilgi birikimini toplayan kapsamlı bir kitap (PMBOK, Project Management Body of Knowledge) birkaç yılda bir yenilenir; bu kitaba dayanan sınavı geçenler sertifika alır ve sertifikalı proje yöneticisi olduklarını gösterebilir. Hocaya göre bu sertifika yazılım şirketlerinde proje yöneticiliğinde öne geçmeyi sağlar.

> **Ders sonrası not:** Hoca sertifikayı "PMI sertifikası" diye andı. PMI'ın en bilinen proje yöneticiliği sertifikası büyük olasılıkla PMP'dir (Project Management Professional); PMI sertifikayı veren kurumun adıdır.

Üst düzey yöneticiye sponsor da denir. Bilgi sisteminin geliştirilmesi için gereken kaynakları sağlayan kişidir; örneğin bilgi işlem direktörü ya da genel müdür yardımcısı. Bir proje için örneğin altı ya da sekiz personel, bir iş planına göre zaman, altyapı, donanım ve test ortamı gerekir; bunların hepsi maliyettir. Bu maliyetlerin karşılanmasını ve iş planlarının şirket içindeki diğer işlerle birlikte organize edilmesini sağlayan, yani projeyi finanse eden taraf üst düzey yöneticidir. Teknik ayrıntılarla pek ilgilenmez. Onun için önemli olan iş planı, plandaki ilerleme, verilen sözlerin ne kadarının yerine getirildiği ve diğer işlerle projelerin birlikte ne kadar iyi yürütüldüğüdür. Plana ve takvime uygun, hedeflenen işleri yapan bir sistem üretildiyse, hatta ayrılan kaynaklardan biraz tasarruf da edildiyse proje onun için başarılıdır. Slayttaki maddeler: sistemin geliştirilmesi için gerekli kaynak sağlayıcı, maliyet ve fayda önemli.

### 8.3 Sistem Analisti

Sistem analisti dersin odak noktasıdır; dersin adı da sistem analiziyle başlar. Sonrasında tekniğin üzerine kurulacağı, doğru yapılması gereken aşamayı yürüttüğü için kilit bir roldür. Hoca öğrencilerin proje ekiplerinde de analist rolünün diğerlerinden biraz daha fazla iş üstlenebileceğini söyledi.

Analist ne oturup kodlama yapacak kadar teknik, ne de yalnız müşteriye ve kazandırdığı paraya bakan, bilgi sistemini yalnız bir araç gören bir iş birimi çalışanıdır. İkisinin arasında gidip gelen, tahterevalli gibi bir roldür. Hem işletmenin bilgilerine ve yönetimine hem de teknik tarafta bilgi sistemlerine hakim olmalıdır. İşletmenin sorunlarını, ihtiyaçlarını ve iş akışlarını bilmeli ya da belirleyebilmeli, yani iş analizi yapabilmelidir. Bu iş ihtiyacını bir bilgi sistemi çözümüne götürecek, nasıl bir ürün ya da sistem ortaya çıkması gerektiğine dair temel kararları verecek kadar teknik birikime sahip olmalıdır. Bir problemi gördüğünde anlamalı, ayrıntılarını görmeli ve metodolojiye uygun bir çatı, yani analiz modelini ortaya koyabilmelidir.

#### Bir Analistin Problem Çözümü

Slayttaki akış (ekrandan, 01:00:00):

```text
Problemi araştırmak ve anlamak
  -> Çözümün maliyetine karşılık faydaları belirlemek
  -> Çözümün ihtiyaçlarını belirlemek
  -> Alternatif çözümleri belirlemek
  -> En iyi çözümü belirlemek
  -> Seçilen çözümün ayrıntılarını belirlemek
  -> Çözümü uygulamak
  -> İstenilen sonuçların elde edildiğinden emin olmak için izlemek
```

Analist problem çözerken standart bir yol izler: önce problemi araştırıp anlar, maliyet-fayda analizi yapar, çözüm için gereken özel ihtiyaçları belirler, alternatif çözüm yollarını ortaya koyar. Bunların içinden, maliyet-fayda analizini de göz önüne alarak, duruma göre en iyi çözümü seçer. Sonra bu çözümü ayrıntılandırır, uygulanmasını sağlar ve gerçekten beklenen çözümün oluştuğundan, sürecin uygun işlediğinden emin olmak için izler.

#### Analistin Beceri ve Görevleri

Analistin becerileri dört ana başlıkta incelenir.

Birincisi analitik düşünme bilgi ve becerisidir. Hoca analistin mühendislik temelli olmasının bu beceriyi kazanmayı kolaylaştırdığını söyledi. Analist problemi belirleyip düzgün tanımlayabilmeli, parçalara ayırıp parçaları tanımlayabilmeli, parçalar arasındaki ilişkileri birlikte düzgün çalışacak biçimde kurabilmelidir. Tek bir çözüm değil farklı alternatifler geliştirebilmeli ve bunları aynı düzlemde, eş ağırlıklı olarak değerlendirip karşılaştırabilmelidir.

İkincisi teknik bilgi ve beceridir. <!-- BELİRSİZ: bu beceri başlığının slayttaki tam adı karelerde görülmedi --> Donanım altyapısı, programlama dilleri, işletim sistemleri, veritabanı yönetim sistemleri, bilgisayar ağları ve haberleşme protokolleri hakkında en azından temel bilgi, sistemin gerektirdiği özel konularda da bilgi sahibi olmalıdır ki çözüm üretebilsin. Farklı teknolojilerin kullanım amaçlarını, nasıl kullanıldıklarını ve diğer sistemlerle nasıl entegre edilebileceklerini bilmelidir. Yalnız analizi değil, tasarım, gerçekleştirme ve test dahil sürecin tamamını bilmelidir; çünkü testler sonunda analizi karşılayıp karşılamadığına göre değerlendirilecektir.

Kalan iki başlık slayttadır (ekrandan, 01:15:00):

- Yönetim ve iş bilgi-becerisi: işin işleyişine ve organizasyon yapısına hakim olmalı; sektör, hedefler, stratejiler, planlar ve kurum kültürüne bağlı değerleri bilmeli; kaynak yönetimi, proje yönetimi, risk yönetimi ve değişim yönetimi bilgisi olmalı.
- İnsan ilişkileri: müşteri ihtiyaçlarını ve isteklerini, kullanıcıların işleri nasıl yaptığını ve davranış biçimlerini belirleyebilmeli; tüm çalışanların becerileri, bilgi ve teknolojileri ile ilgili fikri olmalı; rahat iletişim kurmalı, dinlemeli, sorunları anlamalı; ilerlemeleri belgelemeli ve paydaşlara aktarmalı.

Hoca "o departman ne iş yapıyor bilmiyorum" gibi bir sözün bir analist için kabul edilemeyeceğini, herkesin ne yaptığının bilinmesi gerektiğini söyledi. Kaynak, proje, risk, değişim ve konfigürasyon yönetimi aslında proje yöneticisinin görevleridir; ama analistin bunları bilmesi analiz modelini oluşturmak için artı değerdir.

Diğer rollerin de benzer becerilere ihtiyacı olduğunu kabul eden hoca, analistin farkını bir benzetmeyle açıkladı: analist iş birimi (müşteri) tarafı ile teknik taraf arasında bir köprüdür. Bu köprü çökerse iki taraf birbiriyle konuşamaz; çünkü bir taraf çok teknik, diğeri çok iş odaklıdır, kimse diğerinin ayrıntılarında boğulmak istemez. Arada iki tarafı da anlayan, iki tarafın kaprislerini çekip onları yola getirebilen, adaptör görevi gören birinin olması gerekir.

> **Hocanın vurgusu:** Sistem analisti iş tarafı ile teknik taraf arasındaki köprüdür; bu köprü çökerse iki taraf birbiriyle konuşamaz.

### 8.4 Sistem Tasarımcıları

Sistem tasarımcıları geniş bir gruptur: yazılım mimarları, veritabanı yöneticileri, ağ mimarları, web (ön yüz) mimarları, grafik sanatçıları, güvenlik uzmanları ve kullanılacak özel teknolojilerin uzmanları.

Yazılım mimarı ana tasarımcı roldür. Bilgi sistemi sonuçta çalışan bir yazılımdır ve bir bilişim modeline ihtiyaç duyar; bu modeli kurgulayan rol yazılım mimarıdır. Bu da doğrudan seçilen bir rol değildir. Yazılım geliştirme tarafında çalışan biri, yalnız saf kod ya da verilen görevi yerine getiren kod yazmak yerine daha modüler, birbiriyle konuşan ve entegre olabilen sistemler kurmaya yöneldikçe ve farklı ortamlarda çalışan yazılımları deneyimledikçe, yeni bir problem için en uygun mimariyi ve altyapıyı seçebilir hâle gelir. Bu seviyeye gelince artık kodlamayı değil mimari tasarımı üstlenir. Bunun için bol tecrübe gerekir; genel yazılım mimarilerinin hepsine hakim olmak, hangi problem için hangi mimarinin daha iyi çalışacağını bilmek, dağıtık sistemlerde kaynakların nasıl çalıştığını ve veri yönetimini iyi bilmek gerekir.

> **Hocanın vurgusu:** Yazılım mimarlığı zaman içinde birikimle kazanılan bir roldür; "yazılım mimarı olarak mezun oldum" diye bir şey yoktur.

Diğer tasarımcı rolleri:

- Veritabanı yöneticileri: Veritabanı tasarımından sonra veritabanı programcıları tabloları ve saklı yordamları (stored procedure) oluşturur. Veritabanı yöneticileri ise bilginin durduğu veritabanlarının çalışır ve düzgün kullanılır olduğunu garanti eder, gerekli optimizasyon ve konfigürasyon ayarlarını yapar.
- Ağ mimarları: Özellikle dağıtık sistemlerde ya da başka sistemlerle konuşması gereken bilgi sistemlerinde ağ altyapısının protokollerini, güvenliğin güvenlik uzmanlarıyla birlikte nasıl sağlanacağını, trafiğin nasıl yönetileceğini ve varsa yük dengelemesini tasarlar.
- Web (ve mobil) mimarları: Ön yüz (frontend) tarafında kullanıcıya yönelik ekranları ve tasarımları yapar.
- Grafik sanatçıları: Temalar, renkler, butonlar, kaydırma ekranları gibi görsel tasarımları yapar.
- Güvenlik uzmanları: Yazılım, ağ ve bilgi güvenliği konularında diğer tasarım ve yönetici rollerine destek olur.
- Özel teknoloji uzmanları: Örneğin biyometrik veri sağlayan bir cihazın nasıl haberleştiğine dair özel bir uzmanlık gerekiyorsa bu kişiler de alt rol olarak yer alır.

### 8.5 Yazılımcılar

Slayttaki maddeler (ekrandan, 01:20:00): sistemi yazanlar; iş süreçleri ve problem gereksinimlerini bilgisayar diline çevirir; analist (tasarımcı) girdilerini kullanır; sistemin çalışan hâlini üretir; CASE araçları ile kod üretimi kolaylaştı; kod optimizasyonu ve entegrasyon önemli; sistem programcıları; veritabanı programcıları; test personeli.

Yazılımcılar analiz modelini ve tasarım modelini alıp çalışan koda dönüştürür. Birçok IDE ve CASE aracı kod üretimini kolaylaştırmıştır: analiz ve tasarım modelleri düzgün kurulmuşsa kodun şablonları büyük ölçüde oluşur, geriye metotların içindeki algoritmaları kodlamak kalır. Günümüzde en önemli konular optimize kod yazabilmek ve entegrasyonu kolay birimler hâlinde kod üretebilmektir.

Sistem programcıları derleyici, yorumlayıcı, uygulama sunucusu ya da veritabanı sunucusu gibi sistem seviyesindeki yazılımların gerekli kodlamasını ya da konfigürasyonunu yapar. Bu iş veri için yapılıyorsa rol veritabanı programcısı olarak adlandırılır.

Test personeli yazılımcıların çıktılarını test eder ve genellikle ayrı konumlandırılır. Yeterli kaynak yoksa yazılımcılar birbirinin ya da kendi kodunu test eder.

> **Hocanın vurgusu:** Kendi yazdığınız kodu test etmek doğru bir yol değildir, çünkü insan kendi hatasını her zaman göremez. Test için ayrı bir ekip ya da personel bulundurmak her zaman daha doğru çözümdür.

### 8.6 Destek Personeli

Destek personeli çalışan sistemin devamlılığını ve sürekliliğini sağlar; sistemin yaşam ömrü boyunca gereken destek etkinliklerinden sorumludur. Slayttaki sorumluluklar (ekrandan, 01:25:00) ve hocanın açıklamaları:

- Ağ iletişimi: Ağın canlı, ayakta ve sürdürülebilir kalması.
- Donanım: Donanım altyapısının çalışır olması ve hizmet vermesi.
- Yazılım ve parametreleri: Yazılımın parametrik ayarlarının yapılması ve güncellenmesi.
- Çıktıları düzenleme.
- Ürün desteği: Genel amaçlı, son kullanıcıya ya da çok sayıda müşteriye dağıtılan bir ürünse nasıl kullanılacağına ve hataların nasıl çözüleceğine dair destek; çağrı merkezi gibi.
- Güvenlik: Güvenlik güncellemeleri ve yamalar.
- Web arayüzleri: Çalışır ve düzgün kalmaları; sorun çıkarsa analiz, tasarım ve yazılım ekibine bildirilmesi.
- Dış sistem entegrasyonları: Gereken konfigürasyonların yapılması, kontrolü ve entegrasyonların çalışmaya devam etmesi.

## 9. Bilgi Sistemi Geliştirme Süreci

Bilgi sistemi geliştirme süreci, bir bilgi sistemini geliştirmek için izlenen sürecin, zaman içinde yapılanların, her adımda yapılacak işlerin ve bunların hangi desene ya da metodolojiye sahip olduğunun tanımıdır. Çeşitli süreç modelleri vardır; hangisi olursa olsun aşağıdaki tablodaki adımlar bir şekilde (birleşerek ya da değişerek) yer alır.

Slayttaki tablo (ekrandan, 01:30:00), başlık: "Sistemin geliştirilmesi için izlenen süreç ve uyulan metodoloji":

| Adım | İşlem | Çıktılar |
|---|---|---|
| Problemin tanımı | Problemi ortaya koymak | İhtiyaçlar belirlenir |
| Fizibilite çalışması | Projenin kapsamı ve hedefleri ortaya konarak olabilirliğini belirlemek | Fizibilite çalışması raporu |
| Analiz | Problemin çözümlerini ortaya koymak | Çözümün lojik modeli |
| Genel tasarım | Sistemin nasıl gerçekleştirileceğini belirleme | Sistemin maliyeti ve üst düzey dizaynı |
| Ayrıntılı tasarım | Genel tasarımda belirlenen sisteme ait alt sistemlerin tanımlanması | Sistemin özellikleri ve ayrıntılı tasarım |
| Gerçekleştirme | Programı yazma, yükleme ve test | Çalışan sistem ve dokümantasyon |
| Bakım | Sistemin bakımını yaparak desteklemek | Çalışan sistem |

Hocanın adım adım açıklaması:

- Problemin tanımı: Başlangıç aşamasıdır. Bir problemin olması ve ortaya konması gerekir. İhtiyaçların ne olduğu, ne yapılmaya çalışıldığı ve nasıl bir çözüm arandığı net biçimde tanımlanır.
- Fizibilite çalışması: Projenin kapsamı ve hedefi daha net ortaya konur. Alternatiflerle birlikte değerlendirilerek işin yapılıp yapılamayacağı, yapılabilirse nasıl yapılacağı, hangi yolun neye mal olacağı ve en doğru yolun hangisi olduğu belirlenir.
- Analiz: Problem ve işin nasıl yapıldığı öğrenilmiştir; bunu teknik tarafa dönüştürmek için hazırlık yapılır. Ortaya çözüme yönelik bir problem modeli çıkar. Hoca bunun "çözüm modeli" yerine "çözüme yönelik problemin modeli" diye adlandırılmasının daha doğru olacağını söyledi.
- Tasarım: Genellikle iki aşamada yapılır. Genel (üst düzey) tasarımda analizde ortaya çıkan ayrıntılar ışığında fizibilitede seçilen yolun gerçekten çalışması için neyin değişmesi ve eklenmesi gerektiği belirlenir ve fiziksel bir tasarıma dönüştürülür. Ayrıntılı tasarımda ön yüz, arka yüz, haberleşme altyapısı, veri iletimi ve depolama altyapısı, yazılım modülleri ve sistem parçalarıyla her şeyin ne olacağı ve nasıl çalışacağı tasarlanır.
- Gerçekleştirme: Kodlama, devreye alma için ilk yükleme ve testler yapılır. Sonunda çalışan bir sistem ve düzgün bir dokümantasyon beklenir.
- Bakım: Süreç burada durmuş gibi görünür ama durmaz. Sistem hayatı boyunca bakım evresinde kalır; yeni bir ihtiyaç, değişen bir istek ya da bulunan bir hata nedeniyle önceki safhalara dönüp güncelleme yapmak gerekebilir.

### 9.1 Yaşam Döngüsü

Hoca ardından bir yaşam döngüsü şeması gösterdi. <!-- BELİRSİZ: yaşam döngüsü şemasının slaytı karelerde görülmedi; adımlar altyazıdan alındı --> Bu şemada adların biraz değiştiği görülür:

```text
Kapsam ve planlama -> Analiz -> Tasarım -> Gerçekleştirme (test dahil)
  -> Kurulum ve dağıtım -> Operasyon ve bakım -> (yeniden başa)
```

Kapsam ve planlama, ön inceleme, problemin tanımı ve fizibilite aşamalarını kapsar. Tasarım tek aşamada toplanmıştır. Gerçekleştirmede test ayrıca belirtilmiştir. Önceki tabloda gerçekleştirmenin içinde sayılan kurulum ve dağıtım burada ayrı bir süreçtir. Sonra sistem devrede kalır ve operasyon sürecince bakım etkinlikleri sürer. Döngü kendini hiç durmadan tekrar eder. Bu şekilde çalışılıyorsa yalnız bir süreç modeli değil, sürekli kendini tekrar eden bir yaşam döngüsü içinde olunduğu söylenebilir.

## 10. Süreç Modelleri

Hoca en çok bilinen süreç modellerini sıraladı: klasik süreç (waterfall), bunun varyantları olan model (prototip) oluşturma ve artımlı model; evrimsel süreçlerden spiral model; nesneye yönelik geliştirmenin temel taşlarından Rational Unified Process (RUP); aşırı programlama (Extreme Programming, XP) ve çevik süreçler. Ders kapsamında genel olarak klasik süreçle ilerlenecektir.

### 10.1 Klasik Süreç: Waterfall

Slayttaki iki şema (ekrandan, 01:35:00):

```text
Sol şema : Requirements analysis -> Design -> Implementation -> Testing -> Maintenance
Sağ şema : Requirement Collection -> Feasibility Study -> Design -> Coding
           -> Testing -> Installation -> Maintenance
```

Geliştirme süreci adımlarının her biri teker teker işletilir; biri bitmeden diğerine geçilmez. Gereksinim analizi biter, tasarıma geçilir; tasarım biter, gerçekleştirmeye geçilir; gerçekleştirme biter, teste; test biter, bakıma geçilir. Şelaleden akan su gibi yukarıdan aşağıya ilerlediği için bu modele klasik süreç ya da waterfall (şelale) modeli denir. Basamak sayısı dört ya da beş olmak zorunda değildir; sağdaki şemada olduğu gibi artırılabilir. Önemli olan geri dönüşün olmamasıdır.

Bu model günümüzün yazılım geliştirme gereksinimlerine pek uygun değildir, ama bazı projeler için çok uygundur. Kontratlı bir işte müşteri ne istediğini çok iyi bilir ve açıkça yazmıştır; askeri bir proje ya da şartnamesi olan bir devlet ihalesi gibi. Beklenen her şey somut olarak yazılmışsa waterfall işletilebilecek en güzel modeldir: problem tanımlıdır, iyi bir analiz modeli, ondan iyi bir tasarım, ondan çalışan bir ürün çıkarılır; testlerle eksik ve yanlışlar giderilir, sonra devreye alınıp bakıma geçilir. İstekler muğlak, değişken ve zamanla farklılaşıyorsa ise sürekli geri dönüş gerekeceği için waterfall bu işin doğasına aykırıdır.

> **Hocanın vurgusu:** Waterfall bazı projelerde çok iyidir, ama günümüzün yazılım geliştirme dinamiklerinde birçok proje için kullanılamayacak bir modeldir.

### 10.2 Artımlı Model (İteratif Waterfall)

Hoca slayt sırasının karıştığını, önce iteratif waterfall'un, yani artımlı modelin geldiğini belirtti. Artımlı modelde yine gereksinimler, tasarım, gerçekleştirme, test, entegrasyon ve birim/sistem testleri, devreye alma ve bakım adımları vardır; fark, geriye dönüşlerin olmasıdır. <!-- BELİRSİZ: artımlı model şemasının slaytı karelerde görülmedi; adım adları altyazıdan alındı -->

Bir iterasyon ilerlenir ve ortaya temel bir ürün, örneğin sürüm 1 çıkar. Sonuçlarına göre gerekli aşamaya ya da en başa dönülüp değişiklikler yapılır ve analiz, tasarım, gerçekleştirme, test, devreye alma süreci yeniden işletilir. Bu ikinci iterasyon, ikinci sürümdür. Örneğin yalnız tasarıma kadar dönmek yeterliyse tasarımda değişiklik yapılır, yeniden gerçekleştirilip test edilir ve devreye alınır. Böylece sürüm sürüm, her iterasyonda gerekiyorsa en başa, gerekiyorsa ortalarda bir yere dönülerek süreç tekrar işletilir. Buna iteratif waterfall ya da artımlı süreç denir.

### 10.3 Model (Prototip) Oluşturma

Slayttaki şema (ekrandan, 01:40:00):

```text
Gereksinimlerin Derlenmesi -> Taslak Tasarım -> Model Oluşturma
  -> Gereksinimlerin İşlenmesi -> Yazılımın Üretimi

Geri dönüşler:
  Model Oluşturma    -> Taslak Tasarım, Gereksinimlerin Derlenmesi
  Yazılımın Üretimi  -> Gereksinimlerin İşlenmesi, Gereksinimlerin Derlenmesi
```

Bu da aslında bir waterfall'dur, ama içinde döngüler vardır. Gereksinimler derlenir, taslak tasarım yapılır ve bir model, yani prototip oluşturulur. Bu prototipten sonra tasarıma ya da analize kadar geri gidilip model güncellenebilir; böylece prototip evrimleşir. Sonra gereksinimlerin karşılanıp karşılanmadığı kontrol edilir ve yazılım üretilir. Üretimden sonra yine gereksinimlerin işlenmesine ya da en başa dönülebilir. Döngü şöyle özetlenebilir: modeli geliştir, kontrol et, üret; yeterli değilse geri gel, modeli birkaç kez güncelle, yeniden üret. Prototip nihai ürüne dönüşene kadar bu döngü sürer. Bu da iteratif bir süreçtir.

### 10.4 Spiral Model

Spiral model evrimsel süreçlerin en bilinenidir. Günümüzde çok yaygın olmasa da çevik süreçlerin atası sayılabilir. <!-- BELİRSİZ: spiral model şemasının slaytı karelerde görülmedi; fazlar altyazıdan alındı -->

Spiralin her turunda altı faz vardır: müşteri iletişimi, planlama, risk analizi, mühendislik faaliyetleri, yapım ve yayım (değişim), müşteri değerlendirmesi. Döngü içten başlar:

- Kavram geliştirme turu: Önce müşteriyle konuşulup fikir alınır, problemin tanımı öğrenilir. Küçük bir planlama, yani gereksinim analizi yapılır. Ardından risk analizi gelir: bir şeylerin değişmesi gerekiyor mu, en riskli işler mümkün olduğunca öne alınabilir mi diye bakılır ve iş sırası değiştirilebilir. Hoca bunu risk güdümlü üretim olarak nitelendirdi. Sonra tasarım ve mühendislik faaliyeti, kodlama ve gerçekleştirme, en sonda müşterinin değerlendirmesi gelir.
- Yeni ürün geliştirme turu: Kavram üzerinde anlaşıldıysa spiral ikinci sarmala geçer; aynı altı faz yeniden işletilir.
- Ürünü zenginleştirme turları: Üçüncü ve sonraki turlarda ürün zenginleştirilir. Bu tur birkaç kez dönülebilir; müşteri değerlendirmesi sonunda ürün beklentileri karşılayınca bakıma geçilir.
- Bakım turu: Müşteriyle iletişim sürer; bir şeyin değişmesi ya da eklenmesi gerekirse aynı altılı süreç yeniden işletilir.

### 10.5 Rational Unified Process (RUP)

RUP tamamen nesneye yönelik bir dünyadan söz eder. Artımlı ve iteratif çalışır; kullanım senaryoları (use case) ön plandadır ve mimari yapı merkeze alınır. Hoca RUP'un çok kapsamlı bir kaynağı olduğunu, ayrıntısıyla anlatılmasının birkaç dönem süreceğini söyledi ve yalnız kabaca anlattı.

Proje dört ana faza ayrılır: Inception (başlangıç), Elaboration (genişletme), Construction (üretim) ve Transition (geçiş, devreye alma). Her faz bir ya da birkaç iterasyondan oluşur. Slayttaki şemada (ekrandan, 01:45:00) satırlar iterasyonlar, sütunlar iş akışlarıdır (workflows); karelerin büyüklüğü o iş akışına harcanan zamanla orantılıdır ("size of square relative to time spent on workflow"). Şemada toplam on iterasyon vardır: Inception 1-2, Elaboration 3-4, Construction 5-8, Transition 9-10.

Karelerin yaklaşık büyüklükleri (B: büyük, O: orta, K: küçük, ç: çok küçük, boş: yok):

| İterasyon | Faz | Requirements | Analysis | Design | Implementation | Test |
|---|---|---|---|---|---|---|
| 1 | Inception | O | K | ç | ç | ç |
| 2 | Inception | B | O | ç | ç | ç |
| 3 | Elaboration | B | B | K | ç | ç |
| 4 | Elaboration | O | O | B | K | ç |
| 5 | Construction | K | O | B | B | O |
| 6 | Construction | ç | K | O | B | O |
| 7 | Construction | ç | ç | O | B | B |
| 8 | Construction |  | ç | K | O | B |
| 9 | Transition |  | ç | ç | K | K |
| 10 | Transition |  | ç | ç | ç | K |

<!-- BELİRSİZ: kare büyüklükleri ekrandaki şemadan göz kararı okundu; harf dereceleri yaklaşıktır -->

Hocanın yorumu: ilk iterasyonda iletişim ve gereksinim işi çok, analiz biraz, diğerleri neredeyse yoktur. İlerledikçe gereksinim toplama ve analiz azalır, tasarım artar; üretime doğru tasarım ve gerçekleştirme büyür, en sonda test ağırlık kazanır. Ağırlık bir balon gibi aşağı doğru kayar, ama her iterasyonda hepsinden biraz yapılır. Son iterasyonun sonunda sürecin tamamlandığı söylenir.

RUP'ta her safha için ayrı modeller de vardır: kullanım senaryosu modeliyle başlanır; analiz modeli oluşturulur; tasarım modeli kullanım senaryosu modelinin gerçekleştirilmesini sağlar; sonra fiziksel bir tasarıma geçilip gereksinimler gerçek parçalara dağıtılır (dağıtım); her parçanın içindeki bileşenlerle nasıl gerçekleştirildiği modellenir; en son bir test modeliyle bütün gereksinimlerin nasıl test edildiği ortaya konur. Fikirden ürüne giden yoldaki her şey her safhada farklı diyagramlarla ifade edilir.

### 10.6 Aşırı Programlama (Extreme Programming, XP)

Hoca XP'yi yazılım geliştirmenin değişmesi gerektiğini savunan bir kitlenin ortaya koyduğu bir yaklaşım olarak tanıttı. Slayttaki içerik (ekrandan, 01:50:00):

| 4 temel değer | 12 pratik |
|---|---|
| İletişim | Sistem metaforu |
| Basitlik | Ekip üyesi müşteri |
| Geri besleme | Kısa aralıklı yayımlar |
| Cesaret | Planlama oyunu |
| | Basit tasarım |
| | Ortak kod mülkiyeti |
| | Kodlama standartları |
| | Eşli programlama |
| | Test |
| | Sürekli tümleştirme |
| | Devamlı yeniden tasarım |
| | Devam ettirilebilir hız: 40 saat/hafta |

Temel değerlerin açıklaması: ekip içi ve ekip dışı iletişim herkesin benimsemesi gereken bir değerdir; karmaşık kodlar yerine basit parçalarla geliştirilmelidir; müşteri geri beslemesi dahil bir geri besleme mekanizması mutlaka olmalıdır; gerektiğinde cesur olunmalıdır.

Hocanın öne çıkardığı yenilikler:

- Müşteri de ekip üyesidir; iş biriminden biri geliştirme ortamının içinde yer alır.
- Kısa aralıklı yayımlar: Scrum'daki bir ya da iki haftalık sabit iterasyonlarla sürekli yeni sürüm çıkarma fikri ilk kez burada ortaya çıkmıştır.
- Kod birinin değil, bütün ekibindir (ortak kod mülkiyeti); kodlama standartlara uygun yapılmalıdır.
- Eşli programlama: tek kişi yerine iki kişi bir bilgisayar başında tek bir kodu geliştirir; bunun daha etkili bir ürün çıkaracağı savunulur.
- Sürekli tümleştirme: günümüzdeki CI/CD süreçlerinin buradan doğduğu söylenebilir.
- Sabit hız: haftada 40 saat çalışılıyorsa her hafta bu işe sabit olarak 40 saat ayrılır.

Hoca 12 pratiğin ayrıntılı incelenmesini ve XP'nin günümüzün çevik süreçlerine nasıl çıkış noktası olduğunun görülmesini istedi.

> **Ders sonrası not:** Hoca XP'den "Extreme Programming manifestosu" diye söz etti. Çevik yazılım geliştirme manifestosu (Agile Manifesto) büyük olasılıkla ayrı bir belgedir; XP ise bu manifestodan önce ortaya çıkmış ve onu etkilemiş bir yöntemdir.

### 10.7 Çevik Süreçler ve Scrum

Günümüzde çevik (agile) manifestoya uygun olarak en yaygın kullanılan süreç modeli Scrum'dır. Hocaya göre Scrum waterfall'un neredeyse tam tersidir ve aşırı programlamanın esaslarını temel alır. Ekibin önemini, sabit hızı, sürekli üretimi ve sürekli entegrasyonu öne çıkarır. Her iterasyonun sonunda bir gözden geçirme, her yeni iterasyonun başında planlama, her günün başında kısa bir toplantıyla gün planı yapılır. Belirli projeler için çok iyi çalışır; kontratlı bir işe de uydurulabilir ama bu biraz zorlama olur. Kanban ve yalın (lean) süreçler gibi başka yaklaşımlar da vardır; bunların ayrıntısına bu derste girilmeyecektir.

## Örnek Sorular

Derste ekranda soru gösterilmedi. Aşağıdakiler hocanın derste sözlü olarak sorup kendisinin cevapladığı sorulardır.

**Soru 1** (derste sözlü, 00:15:22): Ofis otomasyon sistemleri de günün sonunda birer işlemsel bilgi sistemi değil midir? Öyleyse neden ayrı bir tür olarak gösterilir?

> **Cevap (derste verildi):** Evet, ofis otomasyon sistemleri de girdi alır (yazılan metin, hesap tablosundaki sayılar, takvimdeki toplantılar), bunları işler (hatırlatma, bildirim) ve çıktı üretir (grafikler, sonuçlar); bu yönüyle birer işlemsel bilgi sistemi sayılabilir. Ayrı gösterilmelerinin nedeni, belli bir işlem için değil çok genel amaçlı tasarlanmaları ve her kurumda hiç değiştirilmeden kullanılabilmeleridir. Bir fabrikaya özel yapılmış işlemsel bilgi sistemi ise bir üniversitede kullanılamaz. Ayrıca doğrudan bilgiyle etkileştikleri için piramidin ikinci seviyesine konurlar.

**Soru 2** (derste sözlü, 01:15:41): Sistem analistinin sahip olması gereken bu beceriler diğer roller için de gerekmez mi? Analisti farklı kılan nedir?

> **Cevap (derste verildi):** Diğer rollerin de bu becerilere ihtiyacı vardır. Ama sistem analisti iş birimi (müşteri) tarafı ile teknik taraf arasında köprü görevi görür. Bir taraf çok teknik, diğeri çok iş odaklı olduğu için bu köprü çökerse iki taraf birbiriyle konuşamaz. Bu yüzden analistin iki tarafı da anlayan ve iki tarafı da yola getirebilen bir adaptör olması gerekir.

**Soru 3** (derste sözlü, 00:43:14): Bilgi sistemi türleri arasındaki etkileşim diyagramında hangi tür yalnız çıktı verir, hangisi yalnız girdi alır?

> **Cevap (derste verildi):** İşlemsel bilgi sistemleri çalışmak için başka bir türden girdiye ihtiyaç duymaz; yönetim bilgi sistemlerine, karar destek sistemlerine, bilgi tabanlı iş sistemlerine ve ofis otomasyon sistemlerine yalnız çıktı verir. Üst yönetim bilgi sistemleri ise yalnız alıcıdır; yönetim bilgi sistemlerinden ve karar destek sistemlerinden beslenir. Karar destek sistemleri birçok türden bilgi alır ama yalnız üst yönetim bilgi sistemlerini besler. Ortadaki türler hem alır hem verir.

## Dersin Toparlaması

Bu derste bilgi sistemleri üç açıdan ele alındı. İlk olarak, hizmet ettikleri seviyeye göre altı tür tanıtıldı: günlük işleri yürüten işlemsel bilgi sistemleri; bilgiyle çalışan ofis otomasyon ve bilgi tabanlı iş sistemleri; yöneticilerin kullandığı yönetim bilgi sistemleri ve karar destek sistemleri; stratejik kararlar için üst yönetim bilgi sistemleri. Bu türlerin girdileri, işlemleri, çıktıları ve kullanıcıları ile aralarındaki bilgi akışı incelendi. Bilgi akışı tabandaki işlemsel sistemlerden tepedeki üst yönetim sistemlerine doğrudur. İkinci olarak, bir bilgi sistemi projesinin tarafları ele alındı: kullanıcı, proje yöneticisi ve üst düzey yönetici, iş ile teknik arasında köprü olan sistem analisti, tasarımcılar, yazılımcılar ve destek personeli. Üçüncü olarak, problem tanımından bakıma uzanan geliştirme adımları ve bu adımları farklı biçimlerde düzenleyen süreç modelleri (waterfall, artımlı model, prototip, spiral, RUP, XP, Scrum) tanıtıldı.

Hoca bir sonraki derste ön inceleme safhasına ve fizibilite çalışmasına, özellikle zaman fizibilitesine geçileceğini söyledi (ekrandan, 01:55:00).

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
