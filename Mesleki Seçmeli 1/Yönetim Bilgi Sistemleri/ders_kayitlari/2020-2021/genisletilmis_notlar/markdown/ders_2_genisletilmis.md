# Ders 2 Genişletilmiş Notu: Bilgi Sistemi Projelerinde Planlama Aşaması, Proje Yönetimi ve Fizibilite

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin kapsamı ve kurumsal uygulamalar
- 2. Sistem ve bilgi sistemi kavramlarının tekrarı
- 3. Bilgi sistemi tipleri
- 4. Sistem analistinin bilgi ve becerileri
- 5. Kurum stratejisi ve bilgi sistemi planlaması
- 6. Sistem geliştirme projesi ve yaşam döngüsü
- 7. Proje yönetimi ve proje rolleri
- 8. Projenin başlatılması ve planlama aşaması
- 9. Problem tanımı: müşteri destek sistemi örneği
- 10. Fizibilite ve maliyet-fayda analizi
- 11. Proje takviminin geliştirilmesi: PERT/CPM ve Gantt
- 12. Ek hazırlıklar ve fizibilite kontrol listesi
- Örnek Sorular

## 1. Dersin kapsamı ve kurumsal uygulamalar

Ders, önceki haftanın kısa bir tekrarıyla başlar. Hoca önce dersin içeriğini hatırlatır. Sistem, bilgi sistemi ve bilgi sistemi tipleri öğrencilerin sistem analizi dersinden bildiği konulardır; bu derste bunların üzerine işletme tarafı eklenecektir. İçerikte şu başlıklar vardır: işletme ortamında bilgi sistemlerinin etkisi, işletme yönetim kademeleri ve yönetim düzeyleri, işletme organizasyonu, temel işletmecilik fonksiyonları, kurumsal uygulamalar ve bütünleşik iş süreçleri.

Kurumsal uygulamalar slaytta beş başlık olarak verilir (ekrandan, 00:10:00):

- Müşteri ilişkileri yönetimi
- Tedarik zinciri yönetimi
- Muhasebe-finans yönetimi
- İnsan kaynakları
- Satış ve pazarlama

Bunlara ek olarak bütün bu uygulamaların yönetimini kapsayan uygulamalar da ele alınacaktır. Kurumsal bilgi yönetimi başlığında bilgi yönetim sistemleri (knowledge management systems) ve kurumsal yapay zekâ uygulamaları işlenecektir. Kurumlarda karar verme süreçleri başlığında karar destek sistemleri açılarak veri madenciliği (data mining) ve veri ambarı (data warehouse) hakkında temel bilgi verilecektir. Veri madenciliği ayrı bir seçmeli ders olduğundan burada yalnız temel düzeyde tutulacak, altındaki veri ambarı yapısından söz edilecektir. Son olarak işletme bilgi sistemlerinin planlanması, kurumsal strateji ve bilgi sistemi proje yönetimi de dersin konusudur. Hoca bu derste proje yönetimine önceden bir özet çıkaracağını, ayrıntılarına sonra döneceğini söyler.

## 2. Sistem ve bilgi sistemi kavramlarının tekrarı

Sistem, birbiriyle ilişkili ve bir amacı gerçekleştirmek üzere bir araya gelmiş elemanlar topluluğudur. Sosyal bir sistem de biyolojik bir sistem de bu tanıma uyar. Sistem analizi dersinde üniversite ve hastane sistemleri örnek olarak incelenmişti. Bilgi sistemi ise bilgi toplama, depolama ve elde edilen bilginin kullanıma sunulması için bir araya gelen elemanlar topluluğudur.

Sistemde fonksiyonel parçalar, sistem sınırı ve otomasyon sınırı tanımlanır. Sistem sınırının dışında sistemin çevresi (ortamı) bulunur. Üniversite örneğinde sistemin bütün parçaları sistem sınırının içindedir; bunun içinde de sistemin daha iyi çalışmasını sağlayacak bilgi sistemini çevreleyen otomasyon sınırı vardır.

### 2.1 Sistemin genel gösterimi

Slayttaki "General Depiction of a System" şeklinde (ekrandan, 00:15:00) bir elips sistem sınırını (boundary) gösterir. İçinde daireyle gösterilen alt sistemler (subsystem) vardır, alt sistemler arasında çift yönlü oklarla ilişkiler (interrelationship) çizilmiştir. Sınırın dışından içeri giren oklar girdileri (input), içeriden dışarı çıkan oklar çıktıları (output) gösterir. Buna göre bir sistemi tanımlamak için:

- Sınırları tanımlanmalıdır.
- Alt sistemleri ve gerçekleştirdikleri işlevler belirlenmelidir.
- Alt sistemler arasındaki ilişkiler tanımlanmalıdır.
- Sisteme giren girdiler ve sistemden çıkan çıktılar tanımlanmalıdır.

### 2.2 İşletmeden bir örnek

Hoca işletmeden bir müşteri destek sistemini örnek verir. Bu sistem üretim sistemiyle ve envanter yönetim sistemiyle ilişkidedir. Kendi içinde de alt sistemlere ayrılır: müşterilerin kaydedildiği ve bilgilerinin güncellendiği müşteri bakım alt sistemi, müşterinin verdiği siparişlerin girildiği sipariş giriş alt sistemi ve katalog alt sistemi. Bunların hepsi müşteri destek sisteminin altında yer alır ve dışarıdaki üretim ile envanter sistemleriyle bağlantı kurar.

## 3. Bilgi sistemi tipleri

Hoca bu çerçevede bilgi sistemi tiplerini hatırlatır (ekrandan, 00:20:00):

- **İşlemsel bilgi sistemi (Transaction Processing System, TPS):** Gerçekleşen temel işlemleri kaydeden ve düzenleyen sistemlerdir. Tek bir uygulama bir TPS ile gerçekleştirilebilir; ATM'den para çekme ya da bir satış işlemini gerçekleştiren sistem bu türe örnektir. <!-- BELİRSİZ: 00:17:48'de geçen bir diğer TPS örneği ("board draw sistemi") anlaşılamadı. -->
- **Yönetim bilgi sistemi (Management Information System, MIS):** Daha geniş bir yönetim sistemidir. Alttaki TPS'lerden ya da diğer otomasyon sistemlerinden bilgi alarak işletmenin bütününün yönetimini sağlar.
- **Üst yönetim bilgi sistemi (Executive Information System, EIS):** Hiyerarşinin en tepesindedir. Yönetim bilgi sisteminden ve karar destek sisteminden alınan bilgileri süzer, özetler, sınıflar ve stratejik birimlere uygun biçimde sunar. Stratejik kararlar için önceki yıllara ait bilgileri arşivleyip bu arşivi kolay kullanılır hâle getirir. Slayta göre bu bilgi kurumun veritabanından ya da borsa raporları gibi dış kaynaklardan gelebilir.
- **Karar destek sistemi (Decision Support System, DSS):** İnsanın karar vermesine destek olan uygulamalardır. "What if" (ne olur eğer) senaryoları oluşturarak ve simülasyonlar düzenleyerek kullanıcının seçeneklerin olası etkisini incelemesini sağlar. Uzman sistemler ve bilgi tabanlı (knowledge-based) sistemlerle doğrudan ilişkilidir.

Ders içindeki soru-cevapta hoca bir ayrımın altını çizer: insan kaynakları, ekonomi ya da üretim gibi alanlar bilgi sistemi tipi değil, bilgi sisteminin **uygulama alanlarıdır**. Bilgi sistemi tipleri TPS, MIS, DSS, EIS gibi sınıflardır; bir öğrenci ofis otomasyonunu da bu sınıflar arasında anmıştır.

## 4. Sistem analistinin bilgi ve becerileri

İşletmelerde bilgi sistemi uygulamaları üzerinde çalışırken sistem analistinin yaptığı işleri yapmak durumunda kalınabilir. Teknik bilgi ve yetenekler (veritabanı, iletişim, genel bilgisayar yapısı, ağlar) bilgisayar mühendisinde zaten vardır. Hocaya göre bunların yanında iki alan daha önemlidir.

### 4.1 İşletmecilik bilgisi ve yetenekleri

Bu dersin amacı bu tarafı güçlendirmektir. Analistin şu sorulara cevap verebilmesi beklenir:

- Bir organizasyonda ne tür aktiviteler, süreçler ve işlemler gerçekleşir?
- Organizasyon nasıl yapılanmıştır, nasıl yönetilir, yönetim düzeyleri nelerdir?
- Organizasyonda yapılan işin tipi nedir? Bir hastanede ya da bir bankada hangi işlemler yürür?
- Aktörler kimlerdir, yani kimler görev alır?
- Bir organizasyonun başarısını ne sağlar?
- Kurumun stratejileri ve planları nelerdir? Kurum kültürü ve kurum geleneği ne anlama gelir?

### 4.2 İnsan bilgisi ve iletişim becerileri

Slayta göre en önemli kişilerarası beceri açık ve etkili iletişim kurmaktır (ekrandan, 00:25:00). Analist ekip üyeleri ve müşterilerle birlikte çalıştığı için insanları anlamalıdır: insanların nasıl düşündüğü, nasıl öğrendiği, değişime nasıl tepki verdiği, nasıl iletişim kurduğu ve nasıl çalıştığı (aktiviteler ve aktörler). Bu bilgi iki yönde kullanılır: kendi ekibi içindeki çalışmada ve yazılımın geliştirileceği müşteri kurumla ilişkilerde.

Müşteri kurumla çalışırken görüşme yapma, gözlem yapma ve görüşmelerden elde edilen bilgileri listeleme becerileri gerekir. Hoca iyi bir dinleyici olmanın değerini vurgular: iyi dinleyen analist, görüştüğü kişinin isteklerini ve yaptığı işin tanımını daha doğru raporlar ve listeler. Ayrıca yapılan çalışmanın raporlanması ve sunulması için iyi yazılı ve sözlü sunum becerisi gerekir. Müşteri ekibe dahil edildiğinde ekibin tamamının uyum içinde çalışması sağlanmalıdır.

## 5. Kurum stratejisi ve bilgi sistemi planlaması

### 5.1 Organizasyon şeması

Bir kurumda çalışmaya başlarken ilk iş organizasyon yapısını incelemektir. Organizasyon şeması genel yönetim kademeleri hakkında bilgi verir: kim hangi işle uğraşır, finans, pazarlama ya da satış sistemleriyle ilgili sorular olduğunda hiyerarşi nasıl işler. Sistemlerin yapılanması kurulurken ilişkileri doğru tanımlamak için bu şema sürekli göz önünde tutulmalıdır.

Hoca, yeni bir bilgi sistemi kurma sürecinin bazen bir **reorganizasyon** süreciyle birleştirilebileceğini belirtir. Kurumun mevcut bir organizasyon şeması olsa da yöneticiler bu yapının memnun olmadıkları yanlarını bildirip yeni bir düzenleme isteyebilir. Bu durumda bilgi sistemini kuran ekip ile işletme ekibi birlikte çalışır ve yeni düzen üzerinde çalışacak bilgi sistemini kurar; yapının değişimi ile bilgi sisteminin kurulması aynı anda yürür.

Örnek olay olarak kullanılan Rocky Mountain Outfitters (RMO), kayak ve doğa sporları malzemesi satan, birçok şubesi olan bir firmadır. Organizasyon şemasında bir başkana bağlı olarak ürün ve dağıtım, finans ve sistemler, pazarlama ve satış kolları yer alır (ekrandan, 00:30:00).

### 5.2 Bilgi sistemleri departmanı

Örnek firmanın bilgi sistemleri departmanı iki temel ekipten oluşur:

- **Sistem destek ekibi:** Tüm bilgi sistemi uygulamalarının çalışmasını sağlayan altyapıdan sorumludur.
- **Sistem geliştirme ekibi:** Proje yöneticileri, sistem analistleri ve programcılardan oluşur.

Hoca bu yapının farklı da olabileceğini ekler: tasarım sırasında çalışacak yazılım mühendisleri ya da bir veritabanı uzmanı da geliştirme ekibinde yer alabilir. Firmanın mevcut sistemleri ofis sistemleri, dağıtım sistemleri, sipariş sistemleri, insan kaynakları sistemi ve muhasebe-finans sistemleridir; hedef bu sistemleri genişletmek ve iyileştirmektir.

### 5.3 Teknolojik mimari plan ve uygulama mimari planı

Stratejik planlamanın iki parçası vardır:

- **Teknolojik mimari plan:** İşletme uygulamaları için altyapının nasıl kurulacağı; istemci-sunucu (client-server) mimarisinin, internet yapısının ve web uygulamalarının nasıl oluşturulacağı.
- **Uygulama mimari planı:** Müşteri destek sistemi, envanter yönetim sistemi gibi sistemlerin mevcut sistemlerin üzerine nasıl ekleneceği; hangi uygulamanın önce başlayacağı, birbiriyle ilişkisi ve önemi.

Örnek firmanın uygulama mimari planı slaytta bir zaman çizelgesi olarak verilir (ekrandan, 00:35:00):

| Sıra | Sistem | Plan |
|---|---|---|
| 1 | Tedarik zinciri yönetimi (SCM) | Danışman destekli yeni geliştirme; ürün geliştirme, ürün tedariki, üretim ve envanter yönetimini bütünleştirir |
| 2 | Müşteri destek sistemi (CSS) | Yeni geliştirme; SCM ile bütünleşen sipariş işleme ve karşılama sistemi; posta, telefon ve doğrudan müşteri erişimini destekler |
| 3 | Stratejik bilgi yönetim sistemi (SIMS) | Paket çözüm; tedarik zinciri ve müşteri destek bilgisini stratejik ve operasyonel karar için çıkarır ve analiz eder |
| 4 | Perakende mağaza sistemi (RSS) | Müşteri destek sistemiyle bütünleşebilen paket çözüm |
| 5 | Muhasebe/finans sistemi | Paket intranet çözümü |
| 6 | İnsan kaynakları sistemi | Paket intranet çözümü |

Bütün bu sistemler kurum verisini bütünleştiren yeni bir dağıtık veritabanının çevresinde yer alır. Hocanın anlattığına göre uygulama mimari planı şu soruları cevaplar: yapılacak uygulamaların temel yapısı ne olmalı, nasıl bir çözüm isteniyor, hangi sırayla yapılmaları daha uygun, hangisi başka bir yerden paket çözüm olarak alınacak, hangisi kurum için geliştirilecek. Bu planlama kurum yöneticileri, bilgi sistemi geliştiricileri ve destek ekibindeki uzmanların birlikte fikir oluşturmasıyla kararlaştırılır. Şirket verisinin nasıl tutulacağına ve veritabanı yapılanmasına da bu aşamada karar verilir.

## 6. Sistem geliştirme projesi ve yaşam döngüsü

Aradan sonra hoca kaldığı yeri hatırlatır: kurumun uygulama stratejisi belirlenmiş, hangi uygulamanın hangi sırayla başlatılacağı ve hangisinin paket olarak alınacağı planlanmıştır. Şimdi bu uygulamalardan biri için bir sistem geliştirme projesinin nasıl yürüyeceğine bakılır.

Slayttaki tanımlar şöyledir (ekrandan, 00:55:00):

- **Proje:** Başı ve sonu olan, önceden belirlenmiş bir sonuç ya da ürün ortaya koyan planlı girişim.
- **Bilgi sistemi geliştirme projesi:** Bir sistem ortaya koyan planlı girişim.
- Her yeni sistemin geliştirilmesindeki temel etkinlikler: **analiz** (bilgi ihtiyaçlarını anlamak), **tasarım** (ihtiyaçlara dayanarak sistem mimarisini tanımlamak), **gerçekleştirme** (sistemin fiilen inşa edilmesi).

Bu etkinlikler sistem geliştirme yaşam döngüsü (system development life cycle, SDLC) kapsamında yürür. Kaliteden ödün vermeden bir sistem geliştirmek için hangi yapının ve yöntemlerin kullanılacağı, istek listesinin ne olduğu gibi bilgiler toplanır. Temel aşamalar şunlardır:

- Proje planlama aşaması
- Analiz aşaması
- Tasarım aşaması
- Gerçekleştirme (implementation) aşaması
- Destek aşaması

Klasik yaşam döngüsünde bu aşamalar ardışıktır, ama çeşitleri vardır; aşamalar birbiriyle eş zamanlı da yürüyebilir. Spiral model ve Unified Process gibi süreç modelleri aşamaları daha fazla alt başlığa böler; çevik (agile) yöntemler de kullanılmaya başlanmıştır ve planlama ile analizde süreç modeline göre farklılaşmalar vardır.

### 6.1 Planlama aşaması

Planlamada önce problem ve proje kapsamı tanımlanır, yani hangi alanda bir bilgi sistemi geliştirileceği belirlenir. Ardından projenin fizibilitesi ortaya konur, iş listesi ve takvim çıkarılır, kadro görevlendirilir ve proje başlatılır. Hoca planlama aşamasına sonraki derslerde ayrıntılı döneceğini söyler.

### 6.2 Analiz aşaması

Analizin temel amacı yeni sistemin bilgi ihtiyaçlarını ve işleme gereksinimlerini anlamak ve belgelemektir (ekrandan, 01:00:00). Hocanın sistem analizinden beri sorduğu soru budur: sistem nedir, ne yapar? Bunu anlayıp tasarımı yapacak kişiler için belgelemek gerekir. Slayttaki etkinlikler:

- Bilgi toplamak (görüşme, okuma, gözlem, yerinde inceleme)
- Sistem gereksinimlerini raporlar ve diyagramlarla tanımlamak
- Gereksinimleri keşfetmek için prototip oluşturmak
- Gereksinimleri önceliklendirmek
- Alternatif çözümler üretmek ve değerlendirmek
- Önerileri yönetimle gözden geçirmek

### 6.3 Tasarım aşaması

Tasarımda amaç çözümü tasarlamaktır; henüz gerçekleştirmek değildir. Kullanıcı arayüzleri, sistem arayüzleri ve veritabanı tasarlanır; gerektiğinde prototip oluşturularak uygulama altyapısı tasarlanır.

### 6.4 Gerçekleştirme aşaması

Bilgi sistemi oluşturulur, test edilir ve kurulur. Etkinlikler: yazılım bileşenlerinin (modüllerin) kodlanması ve test edilmesi, prototiplerin geliştirilmesi, verinin dönüştürülmesi, eğitim ve belgeleme, sistemin kurulumu. Veri dönüştürme, daha önce var olan bir uygulama yenileniyorsa gerekir: eski sistemde kullanılan veri yeni uygulamada kullanılabilir hâle getirilir.

### 6.5 Aşamaların zaman içindeki yayılımı

Proje planlama tamamlandıktan sonra planın izlenmesi sürer; proje yöneticileri uygulamayı takip eder. Analiz aşaması bittikten sonra da ek analiz etkinlikleri için analiz ekibi devrede kalır. Tasarım, gerçekleştirme ve destek aşamaları konfigürasyon yönetimi ve bakım yönetimiyle devam eder. Proje ekibinde proje yöneticisi ve iş analistleri bulunur; tasarım sırasında veritabanı ve ağ uzmanları gibi teknik uzmanlarla birlikte çalışılır. Ekip proje boyunca diğer destek uzmanlarından da yardım alır.

## 7. Proje yönetimi ve proje rolleri

Slayttaki tanımlar (ekrandan, 01:05:00):

- **Proje yöneticisi:** Ekibin işleyişinden birinci derecede sorumlu kişi.
- **Proje yönetimi:** Planlanan sonuca önceden belirlenmiş takvim ve bütçe içinde ulaşmak için diğer insanları organize etmek ve yönlendirmek.
- **İyi yönetici:** Nasıl planlayacağını, planı nasıl uygulayacağını bilen, sorunları önceden görüp sapmalara göre ayar yapan kişi. Hoca değişikliklere kolay uyum sağlamayı da ekler.
- **Müşteri (client):** Projeyi finanse eden kişi ya da grup; hoca bunu hem mali desteği sağlayan hem de sistemin sahibi olacak kurum temsilcisi diye açıklar.
- **Gözetim komitesi (oversight committee):** Projeyi gözden geçiren ve yönlendiren grup.
- **Kullanıcı (user):** Sistemi kullanacak kişi ya da grup.

Çevik proje yönetiminde ayrıca bir proje koordinatörü tanımlanır; bu kişi de ekibin çalışmalarından ve projenin tamamlanmasından sorumludur. Daha küçük uygulamalarda proje yöneticisinin yerini sistem analisti alabilir.

### 7.1 Proje yöneticisinin görevleri

Slayttaki "Tasks of a Project Manager" listesi (ekrandan, 01:10:00):

- **Planlama ve organizasyon**
  - Projenin kapsamını belirlemek
  - Ayrıntılı iş listesi ve takvimle bir plan geliştirmek
- **Yönlendirme**
  - Projenin yürütülmesini yönlendirmek
  - Projeyi izlemek; kilometre taşlarının (milestones, projedeki kilit olaylar) karşılandığından emin olmak
- **Projenin genel kontrolü**
  - Projeyi planlamak ve organize etmek
  - Kilometre taşlarını ve teslim edilecekleri (deliverables) tanımlamak
  - İlerlemeyi izlemek
  - Kaynakları atamak ve rolleri belirlemek
  - Metodolojileri tanımlamak
  - Sorunları önceden görmek ve personeli yönetmek

Hoca, bu tür projelerde kaynak denince ağırlıklı olarak insan kaynağının anlaşılması gerektiğini, kaynak atamanın da kişilerin görev ve rollerini belirlemek olduğunu belirtir.

## 8. Projenin başlatılması ve planlama aşaması

### 8.1 Projeler nasıl başlar?

Slayttaki üç yol (ekrandan, 01:20:00):

- **Yukarıdan aşağı (top-down):** Proje uzun vadeli stratejik planın parçası olarak başlar. Misyon ya da amaç bildirimine dayanarak genellikle bilgi teknolojisi içeren rekabetçi bir iş stratejisi oluşturulur. Örnek firma daha rekabetçi olmak için müşteri desteğini iyileştirmek ister ve sistemlerini internet tabanlı olarak yeniden geliştirmeye yönelir.
- **Aşağıdan yukarı (bottom-up):** Ortaya çıkan acil bir ihtiyacı karşılamak için başlar.
- **Dış etken:** Örneğin vergi yapısındaki bir değişiklik faturalama sistemini etkileyebilir.

Hoca yukarıdan aşağı durumu uygulama mimari planı üzerinden açıklar. Stratejide önce tedarik zinciri yönetimi, sonra müşteri destek sistemi, sonra stratejik bilgi sistemi diye bir sıra belirlenmişti. Yukarıda stratejik bir karar verilir: şu proje şimdi başlayacak, proje yöneticisi şu kişi olacak, yanında şu kişiler çalışacak. Bu durumda proje yöneticisi önce iş stratejisi açısından uygulamanın amacını anlamalı, projenin hedeflerini öğrenmek için müşteriden destek almalı ve projedeki sistemin bağlı olduğu ya da ileride kurulacak diğer sistemlerin stratejik olarak nasıl planlandığını takip etmelidir. Aşağıdan yukarı durumda ise proje yöneticisinin kafasında bir proje vardır; teklifini yapar ve proje alttaki ihtiyaçlar tanımlanarak başlatılır.

### 8.2 Planlama aşamasının adımları

Planlama aşamasında sırasıyla:

- Problem tanımlanır.
- Projenin fizibilitesi ortaya konur.
- Proje iş listesi ve takvimi oluşturulur.
- Projeye kadro atanır.
- Proje başlatılır.

### 8.3 Problemin tanımlanması

Problem tanımında önce sistemin hangi işletme problemine ve hangi işletme ihtiyacına cevap vereceği, faydasının ne olacağı bir paragraf hâlinde yazılır ve gözden geçirmenin sonuçları eklenir. Ardından beklenen sistem yetenekleri (yeni sistem neleri sağlayacak) ve proje kapsamı (scope of the project) tanımlanır. Son olarak sistem analizinden bilinen genel bir özet diyagram çizilir.

> **Hocanın vurgusu:** Bu noktada genel bir use case diyagramı da çizilebilir, ama sistemin genel yapısı bağlam (context) diyagramıyla daha kolay ifade edilir. Nesneye yönelik geliştirme yapılacak olsa bile başlangıç bir bağlam diyagramıyla yapılabilir.

## 9. Problem tanımı: müşteri destek sistemi örneği

### 9.1 İhtiyaç bildirimi ve beklenen faydalar

Örnek firmada satış işlemlerini değiştirmek için çalışmaya müşteri destek sistemiyle başlanır. Slayttaki ihtiyaç bildirimi şöyledir (ekrandan, 01:25:00): Katalog satışları firmada küçük bir deneme olarak başlamış, kısa sürede hızla büyüyen bir bölüme dönüşmüştür. Destek başlangıçta elle yürütülen işlemlerle ve sipariş alma ile karşılamaya yardımcı basit hazır programlarla sağlanmıştır. Pazardaki fırsatlar nedeniyle firma kapsamlı bir stratejik planlama başlatmıştır. Yeni stratejik planın bir parçası, satış, müşteri desteği ve envanter için uzun vadeli hedefleri destekleyecek yeni bilgi sistemlerinin geliştirilmesidir. Yeni müşteri destek sistemi, kurulacak kritik sistemlerin ilkidir.

Hoca bunu şöyle özetler: daha önce müşteriler ve hangi müşteriye hangi satışın yapıldığı tutuluyordu; şimdi bunun envanterle, müşteri desteğiyle ve satışlarla ilişkilendirilerek iyileştirilmesi isteniyor. Bu uzun vadeli bir planlamadır.

Beklenen iş faydaları (ekrandan, 01:25:00):

- Siparişlerin elle işlenmesinden kaynaklanan hataları azaltmak
- Daha hızlı sipariş işleme ile siparişlerin karşılanmasını hızlandırmak
- Posta ve telefonla sipariş işlemlerinde personel düzeyini korumak ya da azaltmak
- İnternet üzerinden yeni bir satış kanalı açmak
- Çok satan ve yavaş satan ürünleri izleyerek devri artırmak
- Kapsamlı müşteri desteği ve bilgisiyle müşteri sadakatini artırmak

Hoca ayrıca müşterilere hizmet veren görevliler hakkında da bilgi tutulacağını, çünkü bu görevlilerin prim işlemlerinin de sistemde yürütüleceğini ekler. Küçük bir firma olarak başlayan şirket internet satışına geçecek, bunun için yeni bir internet kanalı açılacaktır. Satışlar izlenerek ileride yeni potansiyel satışlar bulmak için akıllı uygulamalara doğru gidilecektir.

### 9.2 Sistemin hedefleri

Müşteri destek sistemi şu hedefleri karşılayacaktır:

- Çevrim içi müşteriye destek verecek.
- Geleneksel müşteriyi kaybetmemek için katalogdan ve telefonla sipariş verme gibi eski yollar da sürecek.
- Siparişler hem internet müşterisi hem diğer müşteriler için izlenecek.
- Müşteri sorgulamaları yapılabilecek; örneğin bir müşterinin belirli tarihler arasında neler aldığı sorgulanabilecek.
- Yeni siparişler için kargo (gönderim) şirketiyle iletişim kurulacak ve siparişin hangi aşamada olduğu takip edilecek. <!-- BELİRSİZ: 01:27:11'de geçen "24 saat" ifadesinin hedefin tam metnindeki karşılığı (ör. 24 saat içinde gönderim) altyazıdan net değil. -->
- Satış analizleri ve pazar talepleriyle ilişkilendirme yapılacak.

### 9.3 Bağlam diyagramı

Hoca, müşteri destek sisteminin bu işleri yapmak için hangi dış varlıklarla ilişkide olacağını bir bağlam diyagramı üzerinden anlatır:

| Dış varlık | Sistemle ilişki |
|---|---|
| Müşteri | Yeni sipariş verme, sipariş izleme, siparişi geri çekme (iade) |
| Pazarlama | Promosyon paketleri için arşiv bilgisiyle destek |
| Banka | Müşterinin bankadan yaptığı ödemelerle ilgili ilişkiler |
| Kargo firması | Sipariş ayrıntılarının gönderilmesi, siparişin izlenmesi |
| Satış | Satış raporları, performans raporları (satıcıların prim ayrıntıları) |
| Yönetim | Yalnız sistemden yönetime giden ok; yönetimden bilgi alınmaz, yönetime bilgi gönderilir |

<!-- BELİRSİZ: Bağlam diyagramının kendisi incelenen karelerde görünmüyor; tablo yalnız altyazıdaki anlatımdan kuruldu, okların tam etiketleri doğrulanamadı. -->

Hocaya göre bağlam diyagramı, uygulamanın hedefleri belirlenip genel tanımı verildikten sonra proje planlama aşamasında sistemin genel yapısını göstermek için iyi bir araçtır.

## 10. Fizibilite ve maliyet-fayda analizi

### 10.1 Fizibilite türleri

Fizibilite, projenin ne kadar yapılabilir olduğunu belirlemektir. Slayttaki "Confirming Project Feasibility" listesi (ekrandan, 01:30:00):

- **Ekonomik fizibilite:** Maliyet-fayda analizi.
- **Örgütsel ve kültürel fizibilite:** Örneğin bilgisayar okuryazarlığının düşük olması, iş kaybı korkusu.
- **Teknolojik fizibilite:** Önerilen teknolojik gereksinimler ve mevcut uzmanlık.
- **Takvim fizibilitesi:** Sabit bir süre ya da son tarih içinde işin ne kadar iyi yapılabileceği (slayttaki örnek: Y2K projeleri).
- **Kaynak fizibilitesi:** Ekibin, bilgisayar kaynaklarının ve destek personelinin bulunabilirliği; ek kaynağa ihtiyaç olup olmadığı.

Hoca anlatımında ekonomik, teknik, zaman ve kaynak fizibilitesini sayar; örgütsel-kültürel fizibilite slaytta yer alır.

### 10.2 Ekonomik fizibilite

Slayttaki tanıma göre ekonomik fizibilite, sistemin geliştirilmesine yapılacak yatırımın maliyetli olmaktan çok faydalı olup olmayacağını görmek için maliyetlerle faydaları karşılaştıran analizdir.

> **Hocanın vurgusu:** Projelere bazen tek taraflı bakılır. Yalnız projenin ne getireceği değil, maliyetinin ne olduğu da hesaplanmalı ve ikisi kıyaslanmalıdır; ekonomik fizibilite aslında bir maliyet-fayda değerlendirmesidir.

**Maliyetler** iki gruptur:

- **Geliştirme maliyetleri:** Çalışanların ücretleri, kullanılacak cihazlar ve bilgisayarlar, kurulum için gerekenler, lisanslar.
- **İşletim maliyetleri:** Sistemin sürdürülmesi için gereken bakım desteği, altyapının sürekliliğinin sağlanması gibi kaynaklar.

**Faydalar** da iki gruptur:

- **Görünen (ölçülebilir) faydalar:** Otomasyon nedeniyle eleman sayısının azalması, işletim harcamalarının azalması, hata oranının düşmesi, işlemlerin hızlanması, para kaybının önlenmesi, muhasebe ve kredi işlemlerinin iyileşmesi, envanterle ilgili kayıpların azalması, müşteri destek sisteminin üretim ve diğer uygulamalarla ilişkilendirilmesi.
- **Görünmeyen (ölçülemeyen) faydalar:** Müşteri memnuniyetinin artması, daha iyi destek verilmesi.

Hoca bir projenin görünmeyen maliyetleri de olabileceğini ekler: geçiş döneminde çalışanların üretkenliğinin düşmesi, müşteri ve satış kaybı gibi. Bunlar da maliyet hesabında dikkate alınmalıdır.

### 10.3 Fizibilite çalışmasının yürütülmesi

Slayttaki adımlar (ekrandan, 01:35:00):

- Her maliyet kategorisi tahmin edilir.
- Ücretler, kadro ihtiyacına göre hesaplanır.
- Cihaz, yazılım lisansları ve eğitim gibi diğer maliyetler de tahmin edilir.
- Geliştirme maliyetleri ve yıllık işletim maliyetlerinin özeti çıkarılır.
- Faydaların özeti çıkarılır.
- Fayda ve maliyetlerin bugünkü değeri olan net bugünkü değer (NPV) örneğin 5 yıllık bir dönem için hesaplanır.
- Projeye devam edilip edilmeyeceğine karar verilir.

Hoca NPV'yi şöyle açıklar: örneğin 5 yıllık bir sınır konmuşsa, kurulan müşteri destek sisteminin 5 yılda şirkete parasal olarak ne getireceği bugünkü parayla hesaplanır.

### 10.4 Örnek: geliştirme maliyetleri özeti

Örnek firmanın müşteri destek sistemi için geliştirme maliyetleri özeti (ekrandan, 01:50:00):

| Gider kategorisi | Tutar (dolar) |
|---|---|
| Ücretler | 496.000 |
| Cihaz/kurulum | 385.000 |
| Eğitim | 78.000 |
| Tesis | 57.000 |
| Altyapı giderleri (utilities) | 152.000 |
| Destek personeli | 38.000 |
| Seyahat/çeşitli | 112.000 |
| Lisanslar | 18.000 |
| **Toplam** | **1.336.000** |

Kalemlerin toplamı: $496 + 385 + 78 + 57 + 152 + 38 + 112 + 18 = 1336$ bin dolar; slayttaki toplamla uyuşur. Hocanın belirttiği gibi en büyük kalem çalışanlara ayrılan miktardır.

### 10.5 Örnek: personel kalemi ayrıntısı

Proje tekliflerinde her kalem alt başlıklarıyla ayrıca izlenebilir. Personel kaleminin ayrıntısı (ekrandan, 01:55:00):

| Görev | Süre | Maaş | Toplam |
|---|---|---|---|
| Proje yöneticisi | 12 ay | 90.000 | 90.000 |
| Sistem analisti (3) | 9 ay | 75.000 | 168.750 |
| Programcı (6) | 7 ay | 50.000 | 175.000 |
| Ağ tasarımcısı | 5 ay | 70.000 | 29.166 |
| | | | **462.916** |

Tablodaki toplamlar, maaş sütununun **yıllık** maaş olduğu varsayımıyla şu formülle elde edilir (ara adım eklendi):

$$\text{Toplam} = \text{yıllık maaş} \times \frac{\text{ay}}{12} \times \text{kişi sayısı}$$

- Proje yöneticisi: $90\,000 \times \frac{12}{12} \times 1 = 90\,000$
- Sistem analisti: $75\,000 \times \frac{9}{12} \times 3 = 168\,750$
- Programcı: $50\,000 \times \frac{7}{12} \times 6 = 175\,000$
- Ağ tasarımcısı: $70\,000 \times \frac{5}{12} \times 1 = 29\,166{,}67 \approx 29\,166$
- Genel toplam: $90\,000 + 168\,750 + 175\,000 + 29\,166{,}67 = 462\,916{,}67 \approx 462\,916$

> **Ders sonrası not:** Hoca tabloyu anlatırken "bir sistem analisti, 3 programcı, 6 ağ tasarımcısı" ve "75 bin lira aylığı" dedi. Tabloya göre 3 sistem analisti, 6 programcı ve 1 ağ tasarımcısı vardır; tutarlar dolar cinsindendir ve maaş sütunu aylık değil yıllık maaştır (toplamlar ancak bu şekilde tutar).

Hoca ayrıca toplamların adam-ay kavramına bağlı olarak değişebileceğini söyler: bir sistem analistinin bir ayda yüzde 100 verimle mi, yoksa daha düşük bir adam-ay oranıyla mı çalışacağı maliyeti etkiler. Böylece her bütçe kaleminde hangi tür kaynağa ne kadar ayrıldığı ayrıntılı görülebilir.

### 10.6 İşletim maliyetleri ve faydaların paraya çevrilmesi

Geliştirme maliyetinin yanında işletim maliyeti de özetlenir: cihazların ve bilgisayarların bakımı, bakım ücretleri, programlama desteği gibi. Faydalar da paraya çevrilir: posta ile sipariş departmanının etkinliğinin artması, telefonla sipariş biriminde çalışan sayısının azalması, envanter ve temin ilişkilerindeki maliyetlerin azalması gibi. Önce faydalara bakılır, sonra bu faydaların maliyete değip değmediği kontrol edilir.

### 10.7 NPV, geri ödeme süresi ve ROI

Maliyet-fayda analizinde net bugünkü değer, geri ödeme süresi (payback) ve yatırımın getirisi (return on investment, ROI) hesaplanır. Geliştirme sırasında henüz fayda elde edilmez; fayda birinci, ikinci, üçüncü yılda ortaya çıkar. Bu yüzden yıllara göre kümülatif NPV hesaplanır, maliyetlerin miktarı ve geri ödeme süresi bulunur; 5 yıllık dönemde yatırımın ne kadar geri döneceği kümülatif tutarlardan elde edilir. Hoca bunu iktisattaki yatırım planlamasına benzetir: yapılan yatırım iki yıl sonra ne kadar kâr getirmiş olacak? Geri ödeme süresi, yatırımın yapılan harcamaları ne zaman karşılayacağını, yani başabaş noktasını gösterir.

Slayttaki terimler (ekrandan, 02:00:00):

- **Net bugünkü değer (net present value):** Yeni bir sistem gibi bir yatırımın dolar cinsinden fayda ve maliyetlerinin bugünkü değeri. Slayttaki örnek: $0{,}06$ iskonto oranıyla bir yıl sonra alınacak 100 dolar bugün yalnız 94,34 dolar eder; NPV hesabında gelecekteki değerleri bugünkü değere eşitlemek için iskonto oranı kullanılır.

$$\frac{100}{1{,}06} \approx 94{,}34$$

- **Geri ödeme süresi ya da başabaş noktası (payback period, breakeven point):** Dolar cinsinden faydaların dolar cinsinden maliyetleri karşıladığı zaman.
- **Yatırımın getirisi (ROI):** Yeni bir sistem gibi bir yatırımdan elde edilen yüzdesel kazancın ölçüsü.

$$\text{ROI} = \frac{\text{dönem faydaları} - \text{dönem maliyetleri}}{\text{dönem maliyetleri}}$$

- **Ölçülebilir faydalar (tangible benefits):** Para cinsinden ölçülebilen ya da tahmin edilebilen faydalar.
- **Ölçülemeyen faydalar (intangible benefits):** Ortaya çıkan ama nicel olarak ölçülemeyen ya da doğru tahmin edilemeyen faydalar.

Hoca NPV için bir örnek de verir: bir ekipte iki çalışanın azalması, o çalışanların maliyeti paraya çevrilerek fayda olarak gösterilebilir. Ölçülemeyen faydalar doğrudan ölçülemez ama yaklaşık olarak tahmin edilebilir; hoca bunları "dolaylı faydalar" diye de Türkçeleştirir.

> **Ders sonrası not:** Hoca ROI'yi sözlü olarak "faydaların tahmin edilen zaman periyodunun maliyetlerinkinden çıkarılması" diye açıkladı. Slayttaki formüle göre fark (fayda eksi maliyet) ayrıca maliyete bölünür; ROI bir orandır.

## 11. Proje takviminin geliştirilmesi: PERT/CPM ve Gantt

Planlamanın bir sonraki adımı proje iş listesinin ve takviminin geliştirilmesidir. Slayttaki adımlar (ekrandan, 02:05:00):

1. Her etkinlik için tek tek görevleri belirlemek (yukarıdan aşağı ya da aşağıdan yukarı yaklaşım).
2. Her görevin büyüklüğünü (süre ve kaynak) tahmin etmek; iyimser, kötümser ve beklenen süreler.
3. Görevlerin sırasını belirlemek.
4. Görevleri takvime yerleştirmek.

Gösterim yöntemleri:

- **PERT/CPM (Project Evaluation and Review Technique / Critical Path Method):** Görevler ya da etkinlikler arasındaki ilişkileri gösterir; hangi görevlerin eş zamanlı yapılabileceğini ve kritik yolu tanımlar.
- **Gantt şeması:** Her görevin takvim bilgisini bir çubukla gösterir; takvimi iyi gösterir ama bağımlılıkları o kadar iyi göstermez.

Hoca bu konuları sistem analizi ve yazılım mühendisliği derslerindeki ödevlerden hatırlatır. Gantt şeması çizmek için önce iş listesi hazırlanır; örneğin proje planlama aşaması için problemin tanımlanması, iş listesinin üretilmesi, fizibilite çalışmasının yapılması ve ekibin görevlendirilmesi gibi alt başlıkların kaç gün süreceği ve hangi kaynakla yapılacağı belirlenir.

### 11.1 PERT diyagramı

PERT diyagramında görevler dikdörtgenlerle gösterilir ve aralarındaki sıra (ardışıklık) ilişkisi belirtilir. Eş zamanlı yapılabilecek işler farklı yollar üzerinde gösterilir. Amaç kritik yolu bulmaktır: kritik yol birbirine bağımlı işleri gösteren yoldur ve bu yol üzerinde bolluk süresine (slack time) izin verilmez. Diğer yollarda bekleme ya da bolluk süresi olabilir.

### 11.2 Gantt şeması

Gantt şemasında her görev yatay bir çubukla gösterilir; çubukların uzunluğu gün ya da hafta birimiyle işaretlenir ve takvim bilgisi kolayca okunur. Takip aşamasında tamamlanmış işler renklendirilerek gösterilebilir. Görevler birbiriyle ilişkilendirilebilir; bir değişiklik yapıldığında hangi işin yüzde yüzünün bittiği, hangisinin ne kadarının kaldığı şema üzerinde izlenir. Hoca bu takibin MS Project gibi bir araçla yapılabileceğini ve bir proje planını baştan sona izleyebilecek düzeyde bu aracın denenmesi gerektiğini söyler.

## 12. Ek hazırlıklar ve fizibilite kontrol listesi

### 12.1 Kadro ve projenin başlatılması

Slayttaki "Further Preparations" (ekrandan, 02:10:00):

- **Projeye kadro sağlamak**
  - Kaynak planı geliştirmek
  - Teknik personeli belirlemek ve talep etmek
  - Kullanıcı tarafından belirli kişileri belirlemek ve talep etmek
  - Proje ekibini iş gruplarına ayırmak
  - Ön eğitim ve ekip oluşturma çalışmaları yapmak
- **Projeyi başlatmak**
  - Gözetim komitesi son onayı verir
  - Fonlar serbest bırakılır ve proje duyurulur

### 12.2 Fizibilite çalışması için kontrol listesi

Proje planlama aşamasında fizibilite belgesini hazırlarken sorulacak sorular (ekrandan, 02:15:00):

- **Proje isteğinin tarihçesi:** Kim istedi? Ne zaman istedi? Ne bekliyorlardı? Müşteri (projeyi finanse eden kişi ya da grup) temsilcileri kimlerdi?
- **Amaç ve kapsam:** Proje neyi başarmak istiyor, neyi kapsıyor, sınırları nedir; yazılım ve donanım gereksinimleri nelerdir?
- **Mevcut durum:** Hangi alanlar ele alınıyor, ilgili kişiler kimler, şu anki problemlere nasıl yaklaşılıyor, bu alanda şu anda neler yapılıyor?
- **Önerilen çözüm:** Kullanılacak cihazlar nelerdir, veritabanı ve dosya kapasitesi nedir?
- **Maliyet ve fayda:** Proje tamamlandığında faydalar ne olacak, maliyet ne olacak, fayda-maliyet dengesi nasıl olmalı?

Hocaya göre proje planından kastedilen de budur: bu soruların cevapları bütün iş listelerine ek olarak verilir.

## Örnek Sorular

**Soru 1** (derste sözlü, 01:10:17): Sistem nedir?

> **Cevap (derste bir öğrenci verdi, hoca onayladı):** Sistem, birçok parçanın belirli bir amaç için bir araya gelmesidir.

**Soru 2** (derste sözlü, 01:10:30): Bir sistemde nasıl bir yapılanma vardır?

> **Cevap (derste bir öğrenci verdi, hoca onayladı):** Sistemin bir ortamı (çevresi) ve sınırları vardır; alt sistemleri ve alt sistemler arasında iç ilişkiler vardır; sisteme girdiler ve sistemden çıktılar vardır.

**Soru 3** (derste sözlü, 01:11:31): Bilgi sistemi tiplerini sayınız.

> **Cevap (derste verildi):** İşlemsel (kayıt/veri işleme) bilgi sistemleri (TPS), yönetim bilgi sistemleri (MIS), karar destek sistemleri (DSS), üst yönetim bilgi sistemleri (EIS); bir öğrenci ofis otomasyonunu da andı. Hoca, insan kaynakları, ekonomi ya da üretim gibi cevapların bilgi sistemi tipi değil uygulama alanı olduğunu belirtti.

**Soru 4** (derste sözlü, 01:13:22 ve 01:14:05): Üst yönetim bilgi sistemi (Executive Information System) hangi bilgi sistemlerinden girdi alır?

> **Cevap (derste verildi):** Yönetim bilgi sisteminden ve karar destek sisteminden. Slayta göre kurum veritabanı ve borsa raporları gibi dış kaynaklar da EIS'i besleyebilir (ekrandan, 00:20:00).

**Soru 5** (derste sözlü, 02:13:45): PERT diyagramı bize neyi anlatır?

> **Çözüm (derste verilmedi):** Soru sorulan öğrenciye ulaşılamadığı için derste cevaplanmadı. Dersin anlatımına göre PERT diyagramı görevleri (dikdörtgenler) ve aralarındaki sıra/bağımlılık ilişkilerini gösterir; eş zamanlı yapılabilecek işleri farklı yollar üzerinde gösterir ve bolluk süresine izin verilmeyen kritik yolu bulmaya yarar.

**Soru 6** (derste sözlü, 02:15:53): Gantt diyagramı nedir?

> **Cevap (derste bir öğrenci verdi, hoca onayladı):** Bir projede yapılacak adımların sıralandığı, başlangıç ve bitişlerinin ve kilometre taşlarının belirlendiği diyagramdır. Slayta göre her görevin takvim bilgisi bir çubukla gösterilir; takvimi iyi, bağımlılıkları daha zayıf gösterir.

## Dersin Toparlaması

Bu derste önce sistem, bilgi sistemi, bilgi sistemi tipleri ve sistem analistinin teknik, işletmecilik ve insan ilişkileri becerileri tekrar edildi. Ardından bir kurumda bilgi sistemi projelerinin rastgele değil, organizasyon şeması, teknolojik mimari plan ve uygulama mimari planı üzerinden stratejik bir sırayla başlatıldığı örnek bir firma üzerinden gösterildi. Sistem geliştirme yaşam döngüsünün aşamaları, proje yöneticisinin rolü ve görevleri ile projelerin yukarıdan aşağı, aşağıdan yukarı ya da dış etkenle başlatılma yolları ele alındı.

Dersin ağırlığı planlama aşamasındaydı: problemin ve kapsamın tanımlanması (ihtiyaç bildirimi, beklenen faydalar, bağlam diyagramı), fizibilite türleri, maliyet-fayda analizi (geliştirme ve işletim maliyetleri, ölçülebilir ve ölçülemeyen faydalar, NPV, geri ödeme süresi, ROI), PERT/CPM ve Gantt ile takvim oluşturma, kadro hazırlığı ve fizibilite kontrol listesi. Hoca planlama aşamasına ve proje yönetimine sonraki derslerde daha ayrıntılı döneceğini belirtti.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
