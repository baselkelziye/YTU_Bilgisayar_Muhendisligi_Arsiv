# Ders 3 Genişletilmiş Notu: Sistem Analistinin Rolü, Fizibilite Türleri, Ekonomik Fizibilite Yöntemleri ve MS Project ile Gantt-PERT Uygulaması

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Önceki Konuların Tekrarı: Bilgi Sistemi Türleri ve Taraflar
- 2. Sistem Analistinin Görevleri ve Becerileri
- 3. Bilgi Sistemi Geliştirme Aşamaları ve Süreç Modelleri
- 4. Ön İnceleme ve Teknik Fizibilite
- 5. Ekonomik Fizibilite
- 6. Zaman Fizibilitesi: PERT, CPM ve Gantt
- 7. Sosyal, Yönetim ve Yasal Fizibilite
- 8. Farklı Çözüm Önerilerinin Değerlendirilmesi
- 9. Uygulama: Gantt ve PERT Kavramlarının Tekrarı
- 10. Uygulama: MS Project ile Bitirme Projesi Planı
- Örnek Sorular
- Dersin Toparlaması

## 1. Önceki Konuların Tekrarı: Bilgi Sistemi Türleri ve Taraflar

Ders, önceki iki haftanın kısa bir özetiyle başladı. İlk hafta sistem kavramı tanımlanmış, ikinci hafta bilgi sisteminin ne olduğu, hangi adımlardan oluştuğu ve hangi türlerinin bulunduğu anlatılmıştı. Kurumlarda kullanılan bilgi sistemleri hiyerarşik bir yapı oluşturur: işlemsel bilgi sistemleri (Transaction Processing System, TPS), yönetim bilgi sistemleri (Management Information System, MIS), karar destek sistemleri (Decision Support System, DSS) ve üst yönetim bilgi sistemleri. Bu sistemler birbirine veri sağlar ve kurumun farklı yönetim kademelerine hizmet eder.

Yeni bir bilgi sistemi geliştirilirken çalışan taraflar da hatırlatıldı: kullanıcı, yönetici (ekrandaki ders kitabında proje yöneticisi ve üst düzey/işletme yöneticisi olarak ikiye ayrılıyor), programcı ya da yazılım geliştirici, sistem analisti ve bilgi sistemi destek personeli (ekrandan, 00:10:00). Büyük ölçekli projelerde projenin uzun vadeli başarısı için gereken kriterlerin belirlenmesinden ve proje ekibinin yönetiminden proje yöneticisi sorumludur.

Bu noktada CASE kavramı yeniden anıldı. CASE (Computer Aided Software Engineering), bilgisayar destekli yazılım mühendisliği demektir; hem yazılım geliştiricilerin hem de sistem analistlerinin bu araçları bilmesi gerekir. Ekranda gösterilen ders kitabı sayfasında örnek araçlar şöyle sıralanıyordu (ekrandan, 00:15:00):

- CASE araçları: Rational Rose, Visual Analyst.
- Sistem geliştirmede kullanılan yazılım paketleri: Microsoft Access, VisualAge, PowerBuilder.
- Bütünleşik geliştirme ortamları (IDE): Sun Forte Java, Microsoft Visual Studio .Net.

Bu araçlar program üretimi, test, konfigürasyon yönetimi, yazılım kütüphanesi yönetimi, dokümantasyon desteği ve proje yönetimi sağlar.

Destek personeli de hatırlatıldı: operasyonel sistemin çalışmasını sağlayan personel denince yalnız tekniker düzeyindeki çalışanlar değil, ağın, güvenliğin ve donanımın çalışmasını sağlayan mühendisler de kastedilir. Temel tanımlar arasında iş analisti ve sistem analisti gibi roller de vardır.

## 2. Sistem Analistinin Görevleri ve Becerileri

### 2.1 Köprü rolü ve problem çözümü

Sistem analisti, yazılım geliştiren grup ile işi isteyen grup (kullanıcılar) arasındaki köprüdür. İşin ihtiyaçlarının ve sorunlarının ortaya konmasına ve problemin çözümüne yardımcı olur. Problem çözümünde analistin yaptıkları sırayla şunlardır:

- Problemin ne olduğunu araştırmak ve anlamak.
- Problemin çözüm maliyetini belirlemek; bu, dersin ana konusu olan fizibilite analizidir.
- Çözümün maliyetine karşılık sağlayacağı faydaları belirlemek.
- Çözüm ihtiyaçlarını belirlemek ve alternatif çözümleri ortaya koymak.
- Alternatifler arasından en iyi çözümü belirlemek.
- Seçilen çözümün ayrıntılarını analiz etmek.
- Sonuçların elde edildiğinden emin olmak, yani başta istenenlere doğru gidilip gidilmediğini izlemek.

### 2.2 Analistin bilgi ve becerileri

Analist, sistemin hedeflerini, kalite faktörlerini, üretim ihtiyaçlarını, maddi ve zaman kısıtlarını ve sorunu doğru anlamalı, karşı tarafa da doğru anlatabilmelidir. Bunun için dört bilgi alanı sayıldı:

- **Analitik düşünme:** Sistemin çözeceği problemi anlamak ve büyük resmi kaybetmeden sistemin parçalarını inceleyebilmek. Analistin görevi yalnız problemi belirlemek değil, çözüm alternatiflerini de belirlemektir.
- **Teknik bilgi ve beceri:** İşletim sistemleri, veri tabanı yönetimi, haberleşme protokolleri ve programlama dilleri. Analist bunları bilmelidir ki bilgi sisteminde neyin yapılıp neyin yapılamayacağını yorumlayabilsin. Ekrandaki kitap sayfası, analistin teknik bilginin yanında projenin nasıl planlanıp yönetileceğini, analiz, tasarım, gerçekleştirme ve test işlemlerinin nasıl yapılacağını da bilmesi gerektiğini belirtiyordu (ekrandan, 00:15:00).
- **Yönetim ve iş (business) bilgisi:** Müşterinin isteklerini anlayabilmek, hangi departmanda hangi işin yapıldığını bilmek. Kaynak yönetimi, proje yönetimi ve risk yönetimi bilgisi de bu kapsamdadır. Kitapta bu başlık "Yönetim ve İş Bilgi, Beceri" olarak geçiyor ve analistin kurumun işleyişine, organizasyon yapısına, sektörüne, hedeflerine ve kurum kültürüne hâkim olması gerektiğini söylüyordu.
- **İnsan ilişkileri:** Yönetim kademesiyle, ekip içindeki kişilerle ve yazılımın geliştirileceği kullanıcılarla iletişim. Kullanıcının ne dediğini ve ne istediğini anlamak için doğru soru sorabilme, verilen cevapları anlayabilme ve iletişim kurabilme yeteneği gerekir.

## 3. Bilgi Sistemi Geliştirme Aşamaları ve Süreç Modelleri

Bilgi sistemi (yazılım) geliştirme sürecinin aşamaları şöyle sıralandı:

- **Problemin tanımı:** Problemi ve ihtiyaçları ortaya koymak.
- **Fizibilite çalışması:** Projenin kapsamını ve hedeflerini ortaya koyarak olabilirliğini belirlemek. Fizibilite "olurluluk" demektir; çözüme ulaştıracak yolların olurluluğunu anlamaktır.
- **Analiz (sistem analizi):** Problemin çözümlerini ortaya koymak.
- **Genel tasarım:** Sistemin nasıl gerçekleşeceğini belirlemek.
- **Ayrıntılı tasarım:** Genel tasarımda belirlenen sisteme ait alt sistemleri tanımlamak.
- **Gerçekleştirme:** Programı yazmak, yüklemek ve test etmek.
- **Kullanım ve bakım:** Sistem kullanıma geçer, ardından bakım süreci başlar.

Bu adımları farklı biçimlerde düzenleyen yazılım geliştirme süreç modelleri de kısaca anıldı. Klasik süreç olan şelale (waterfall) modelinde analiz, tasarım, kodlama ve test sırayla yapılır; biri bitince diğeri başlar. Bunun dışında model oluşturma (prototip), RAD ve spiral modeller vardır. Son yıllarda yazılım geliştirme büyük ölçüde çevik (agile) yaklaşımlara geçmiştir. Hoca bu modellerin üzerinden daha sonra geçileceğini söyledi. <!-- BELİRSİZ: altyazıda "RAT model" geçiyor; büyük olasılıkla RAD (Rapid Application Development, hızlı uygulama geliştirme) kastediliyor. -->

## 4. Ön İnceleme ve Teknik Fizibilite

Yazılım geliştirme sürecinin ilk işlemi ön inceleme ve fizibilite çalışmasıdır. Fizibilite çalışmasının amacı projenin olabilirliğini araştırmaktır.

Fizibilite aşamasında önce **ön inceleme** yapılır. Burada sorulan sorular çok geneldir:

- Projeye gerçekten ihtiyaç var mı?
- Geliştirilmesi için neye ihtiyaç var?
- Ne kadar süreye ihtiyaç var?
- Tahmini bütçe nedir?

Bu sorular daha sonra fizibilite analizi ilerledikçe ayrıntılandırılır; örneğin süre sorusu zaman fizibilitesinde ayrıntılı olarak ele alınır.

**Teknik fizibilitede** şu sorulara karar verilir: Günümüzdeki yazılım ve donanım imkânlarıyla bu soruna çözüm bulunabilir mi? Bulunabilirse hangi yollarla bulunabilir? Yani önce çözümün mümkün olup olmadığına, sonra çözüm yollarının neler olduğuna bakılır.

## 5. Ekonomik Fizibilite

### 5.1 Tanım ve maliyet kalemleri

Ekonomik fizibilite, yazılım geliştirme işinin ekonomik açıdan olurluluğunu araştırır. Yeni bir proje bir risk, yani bir maliyet getirir. Ekrandaki kitap sayfasına göre yeni projenin ekonomik riski araştırılır, geliştirilecek sisteme ait bütün maliyetler hesaplanarak maliyet-fayda analizi yapılır ve önerilen sistemin ekonomik açıdan uygun olup olmadığına karar verilir (ekrandan, 00:20:00).

Hoca ekonomik fizibilitenin yalnız maliyetin araştırılması olmadığını vurguladı: Bu maliyetle ne kadar kâr sağlanabileceği ve çözümün faydasının ne olacağı da sorulur. Bu yüzden yapılan analize maliyet-fayda analizi denir.

Gerçekleştirilecek sisteme ait maliyetler arasında şunlar yer alır:

- Kullanılacak donanım ve yazılım harcamaları.
- Personel harcamaları: sistem analisti, sistem tasarımcısı, programcı gibi çalışanların adam-saat ücretleri.

Bu maliyetlerin yatırım yapıldıktan ne kadar süre sonra geri döneceği çeşitli fayda-maliyet analizleriyle hesaplanır. Ekranda sayılan yöntemler şunlardır (ekrandan, 00:20:00): bugünkü değer (net present value, NPV), iç verim oranı (internal rate of return, IRR), başabaş noktası (break-even) ve geri ödeme süresi. Kitaba göre hangi yöntem kullanılırsa kullanılsın asıl amaç, bugün yapılan birim yatırımın gelecekte kaç birim olacağını hesaplamaktır.

### 5.2 Bugünkü değer yöntemi

Bugünkü değer yöntemi farklı dönemlerdeki nakit giriş ve çıkışları arasındaki ilişkiyi paranın zaman değerini dikkate alarak inceler. Bugün yapılan yatırımın karşılığı ileride alınır; örneğin bugün yapılan harcamanın, sistemin sonucu iki yıl sonra alındığında bugünkü karşılığının ne olduğu bulunmak istenir. Bunun için yatırımın gelecekte oluşturacağı öngörülen nakit akışları bugünkü değere indirgenir. Nakit akışlarının bugünkü değeri başlangıç yatırım tutarından büyükse yatırım kabul edilebilir; ama elde edilecek kârın bugünkü değer cinsinden hesaplanması gerekir.

> **Hocanın vurgusu:** Bu formülü ezberlemeniz gerekmiyor; ama bugünkü değerin neyle ilgili olduğunu ve ekonomik fizibilite için hangi analizlerin yapıldığını bilmeniz gerekiyor.

<!-- BELİRSİZ: Bugünkü değer formülü ekranda gösterildi ama 5 dakikalık karelere girmedi. Sonraki karede yalnız formüldeki R_t'nin "t yılındaki net getiri" olduğu okunuyor (ekrandan, 00:25:00). -->

> **Ek bilgi (derste anlatılmadı):** Net bugünkü değer genellikle $NPV = \sum_{t=0}^{n} \dfrac{R_t}{(1+i)^t}$ biçiminde yazılır; burada $R_t$, $t$ yılındaki net nakit akışı (getiri), $i$ ise iskonto oranıdır. $NPV > 0$ ise yatırım, iskonto oranında beklenen getiriden fazlasını sağlıyor demektir. Ekrandaki kitap formülü büyük olasılıkla bu yapıdadır.

### 5.3 İç verim oranı

İç verim oranı yatırımın ömrünü dikkate alır. Bir yazılım projesi için yazılım geliştirmeye ve donanım almaya para ayrıldığında bu yatırım için bir kârlılık oranı belirlenir. Bu oran, yatırım maliyetinin yatırımın yıllar itibarıyla elde ettiği gelirlere göre ifade edilmesiyle hesaplanır.

> **Ek bilgi (derste anlatılmadı):** İç verim oranı, net bugünkü değeri sıfır yapan iskonto oranıdır. IRR, yatırımcının beklediği getiri oranından büyükse yatırım genellikle kabul edilir.

### 5.4 Başabaş noktası

Başabaş noktası, bir projenin işletme aşamasına geçtikten sonra toplam gelirinin toplam giderlerini ne zaman karşılayacağını gösterir. Ekrandaki tanıma göre bu, toplam satışlarla toplam giderlerin birbirine eşit olduğu satış tutarı, satış miktarı ya da kapasite kullanım oranını bulmak için kullanılan bir yöntemdir. Sistemin maliyeti ve sistemden sağlanacak faydalar (gelirler) aynı grafik üzerinde gösterilir; iki eğrinin çakıştığı nokta başabaş noktasıdır ve bu noktadan sonra sistemin geliri maliyetinden yüksek olur (ekrandan, 00:25:00).

Ekrandaki "Başabaş Noktası Grafiği" şöyledir (ekrandan, 00:25:00):

- Dikey eksen: Maliyet. Yatay eksen: Birim.
- **Sabit Maliyetler:** Yatay bir doğru. Sistem kullanılmaya başlamadan önce harcanan donanım, yazılım ve geliştirme personeli giderleridir.
- **Toplam Maliyetler:** Sabit maliyet düzeyinden başlayıp birim arttıkça yavaşça yükselen doğru. Toplam maliyet, sabit maliyet ile sistemi çalıştırmak için harcanan giderlerin toplamıdır.
- **Toplam Gelir:** Sıfırdan başlayıp daha dik yükselen doğru. Başlangıçta sistem henüz kullanılmadığı için gelir yoktur; kullanıldıkça gelire katkısı olur.
- **Başabaş Noktası:** Toplam gelir ile toplam maliyet doğrularının kesiştiği nokta (kesikli dikey çizgiyle işaretli).

Hoca bunu bir paket program örneğiyle anlattı: Paket program hazırlamak için bir maliyet harcanır. Program farklı kurumlara ve kişilere satıldıkça bu maliyet karşılanır ve belli sayıda satıştan sonra sistem kendini karşılar; bu nokta başabaş noktasıdır.

**Soru:** Sabit maliyet, işi ilk başta kurmak için gereken maliyet mi? **Cevap:** Evet. Donanım satın alınır, yazılım geliştirilir ve kullanıma geçilir; yazılımı geliştirmek ve donanımı almak için harcanan para sabit maliyettir. Çalıştırma aşamasında ise destek personeli ve işlem akışı gibi harcamalar vardır; toplam maliyet, sabit maliyet ile çalıştırma maliyetinin toplamıdır.

### 5.5 Geri ödeme süresi

Geri ödeme süresi, yatırımın yapılıp yapılmayacağını anlamak için en çok kullanılan yöntemlerden biridir. Yazılımı geliştirmek için harcanan maliyetin, elde edilen faydayla kaç yıl sonra karşılanacağını gösterir. Başabaş grafiğindeki toplam gelir ve toplam maliyet yıllara vurulursa yatırımın kaç yılda kendini ödeyeceği bulunur. Ekrandaki temel formül (ekrandan, 00:30:00):

$$\text{Geri Ödeme Süresi} = \frac{\text{Yatırım Tutarı}}{\text{Yıllık Nakit Akışı}}$$

Burada yıllık nakit akışı, yatırımın işletmeye açılması sonucunda elde edilen yıllık faydadır.

Hoca bu formüllerin amacının, çalışılan bir şirkette yeni bir yazılım ya da bilgi sistemi projesine girilirken hangi değerlendirmelerin yapıldığına ve hangi yöntemlerin kullanıldığına yabancı kalmamak olduğunu söyledi.

> **Hocanın vurgusu:** Ekonomik fizibilite "attığımız taş ürküttüğümüz kurbağaya değecek mi?" sorusunun cevabıdır; yalnız maliyete değil, bu maliyetle elde edilecek ürünün ne kadar gelir getireceğine bakılır.

## 6. Zaman Fizibilitesi: PERT, CPM ve Gantt

### 6.1 Zaman fizibilitesinin amacı

Zaman fizibilitesinde belirlenen süre çerçevesinde önerilen projenin tamamlanıp tamamlanamayacağı araştırılır. Bu amaçla birçok teknik kullanılır; en yaygın olanları PERT ve Gantt teknikleri ve bunlar için çizilen diyagramlardır (ekrandan, 00:30:00). Hoca bu konunun yazılım mühendisliği dersinde yazılım proje yönetimi kapsamında da görüleceğini belirtti.

Zaman fizibilitesinde sorulan sorular şunlardır: Hangi işler var? Problemi anlamak, sistem analizinde modelleri kurmak, veri akış diyagramlarını ve ER diyagramlarını oluşturmak için ne kadar süre ayrılmalı? Bu işlerin başlama ve bitiş süreleri en az ne kadar olmalı? Hangi yoldan gidilirse daha etkili çalışılır? Zaman fizibilitesi kaynak yönetimiyle iç içedir; Gantt ve PERT diyagramları ikisini birlikte planlamayı sağlar. Bu diyagramları kolay oluşturmak için proje yönetim paketleri vardır; derste Microsoft Project kullanılır.

Hoca öğrencilerin ekip projelerinden örnek verdi: Bir ekip kurulur, konu belirlenir, iş anlaşılır, modelleme yapılır, diyagramlar çizilir, kod geliştirilir ve ekip içinde etkileşim olur. Bu süreyi doğru planlamak ve yapılabilir hedefler koymak gerekir.

### 6.2 PERT

Ekrandaki kitap sayfasına göre PERT (Program Evaluation and Review Technique), ilk kez 1954 yılında NASA tarafından POLARIS füzesinin yapımında kullanılmıştır. Zaman, araç, maliyet ve kontrol gereklerine en iyi şekilde cevap veren PERT, aralarındaki ilişki ve tarih sayesinde bir nihai ürünün (burada bir sistemin) oluşmasını sağlayan birçok faaliyetin ağ şeklinde düzenlenmesinden oluşan bir yöntemdir (ekrandan, 00:30:00). PERT dışında CPM (Critical Path Method) gibi yöntemler de vardır, ama derste uygulamalarda PERT kullanılır.

PERT'in tercih edilme nedeni sürelerin belirsizliğidir. Bir analizin, tasarımın ya da kodlamanın ne kadar süreceği, bütün adımları dakikasıyla belli olan kimyasal bir proses gibi kesin değildir. "Sistem analizini şu kadar sürede yapabiliriz, en kötü şu kadar sürer, en yaklaşık süre budur" denebilir. Böyle bir belirsizlik varsa her iş adımının süresinde PERT kullanmak daha doğrudur, çünkü PERT bu sürelerin ağırlıklı ortalamasını alır.

PERT ağıyla planlamada kullanılan süre tahminleri (ekrandan, 00:30:00):

- **İyimser süre ($S_i$):** Normal şartlarda gecikme ve aksama olmadan işlemin tamamlanması için gereken en kısa süre.
- **Kötümser süre ($S_k$):** Aksama ve gecikmeleri de dikkate alan en uzun süre.
- **En yaklaşık süre ($S_e$):** Normal gecikme ve aksamaları kabul eden, iyimser ile kötümser süre arasındaki süre.

Her işlem için beklenen süre ($S_b$) şu formülle bulunur; hoca en olası sürenin 4 ile çarpıldığını ve toplamın 6'ya bölündüğünü söyledi:

$$S_b = \frac{S_i + 4\,S_e + S_k}{6}$$

> **Ders sonrası not:** Karede formül "Sb = ( Si + Se + Sk ) / 6" olarak görünüyor ve $S_e$'nin önündeki 4 katsayısı okunmuyor (ekrandan, 00:30:00). Hocanın sözlü anlatımı ve standart PERT formülü 4 katsayısını içerir; doğrusu yukarıdaki biçimdir.

Hoca beklenen sürenin yanında sürelerin ne kadar değişim gösterdiğinin de hesaplanması gerektiğini belirtti.

> **Ek bilgi (derste anlatılmadı):** PERT'te bir işin süre varyansı genellikle $\sigma^2 = \left(\dfrac{S_k - S_i}{6}\right)^2$ ile hesaplanır. Kritik yol üzerindeki işlerin varyansları toplanarak projenin belirli bir sürede bitme olasılığı tahmin edilebilir.

### 6.3 PERT ağında mantıksal sıra ve alternatif yollar

PERT hazırlanırken olaylar mantıksal bir sıra izler: önce sistem analizi, sonra tasarım, sonra gerçekleştirme yapılır; her iş kendinden önceki işler bittikten sonra başlar. Bu yüzden PERT diyagramını oluştururken hangi süreç modelinin kullanılacağı da önemlidir. Şelale modeli kullanılırsa olaylar arka arkaya dizilir: analiz biter, tasarım başlar; tasarım biter, gerçekleştirme başlar.

Ama her şey böyle doğrusal gitmez; alternatif yollar olabilir. Ekrandaki örnekte bir ağdaki üç yol ve süreleri verilmişti (ekrandan, 00:40:00):

| Yol | Olay sırası | Toplam süre |
|---|---|---|
| 1. yol | 1-2-5-7-8 | 19 hafta |
| 2. yol | 1-4-6-7-8 | 15 hafta |
| 3. yol | 3-4-6-7-8 | 13 hafta |

<!-- BELİRSİZ: Bu yolların ait olduğu ağ çizimi ve tek tek faaliyet süreleri karelere girmedi; yalnız yol listesi okunuyor. -->

> **Ek bilgi (derste anlatılmadı):** Bir ağda başlangıçtan bitişe en uzun süren yol kritik yoldur ve projenin en kısa bitiş süresini belirler. Bu örnekte en uzun yol 1-2-5-7-8 (19 hafta) olduğu için kritik yol büyük olasılıkla budur; diğer yollardaki işlerde bolluk vardır.

Hoca bu tekniklerin yalnız yazılıma özgü olmadığını vurguladı: Kimya projesi, inşaat projesi, seçim çalışmaları ya da bir ürün tanıtım projesi için de aynı planlama yapılır. Süre çoğu zaman belirleyicidir: Tanıtımı temmuzda yapılacak bir ürünün hazırlığı çok iyi yapılsa bile ağustosta biterse hiçbir anlamı kalmaz.

> **Hocanın vurgusu:** Zaman planı çok önemlidir. Bir iş ne kadar iyi yapılırsa yapılsın, son tarihten sonra biterse hedef kaçırılmış olur.

### 6.4 CPM ile karşılaştırma

PERT'in alternatifi CPM'dir. CPM'de her faaliyetin tek bir (ortalama) süresi bellidir ve o süre kullanılır. PERT ise süreler belirsizken de iyi çalışan yöntemdir.

### 6.5 Gantt çizelgesi ve kilometre taşları

Gantt çizelgesi, problemin tanımından sistemin işletilmesine kadar olan süre içinde gerçekleştirilecek bütün aktivitelerin ne zaman başlayıp ne zaman biteceğini gösterir. Ayrıca sistemin geliştirme sürecindeki önemli durak noktaları, yani kilometre taşları (milestone) da gösterilir (ekrandan, 00:40:00).

Kilometre taşı, bilgi sistemi geliştirme sürecinin dönüm noktalarıdır. Sistem analizinin bitmesi birinci önemli adım, tasarımın bitmesi ikinci önemli adım, gerçekleştirmenin tamamlanması bir başka adımdır. Daha ayrıntılı bakılırsa alt adımlara da kilometre taşı yerleştirilebilir. Hoca bunu hayattaki dönüm noktalarına benzetti.

Ekrandaki kitap sayfasına göre MS Project gibi otomatik proje çizelge araçları, proje verisi bir işlem ağı (PERT ya da CPM) biçiminde verildiğinde otomatik olarak şu çıktıları üretebilir (ekrandan, 00:40:00 ve 00:45:00):

- Yapılacak işleri tarih sırasıyla, durak yerlerini (kilometre taşlarını) ve iş yoğunluğunun az olduğu işlemleri gösteren bir Gantt çizelgesi.
- Her işlemin süresini, en erken ve en geç başlama-bitiş tarihlerini gösteren bir görev durumu çizelgesi.
- İşlem sırasına göre görev paylaşımını gösteren bir çizelge.
- Üzerinde kritik yolu koyu çizgilerle belirleyen bir işlem ağı. Kritik yol, hiç gecikme olmadan ilerlemesi gereken yoldur.

Ekrandaki "Şekil 5.3: Gantt Çizelgesi" örneğinde satırlarda etkinlikler, sütunlarda "Proje Süreci Zamanlaması" başlığı altında tarihler (15.7.03'ten 27.2.04'e kadar) vardır; her etkinlik bir yatay çubukla gösterilir (ekrandan, 00:45:00). Etkinlikler sırasıyla şunlardır:

1. Alıcılarla ilk görüşme
2. Ürünün tanımlanması
3. Sistem analizi
4. Donanım ve yazılım işlevleri
5. Revizyon
6. Yazılım proje planlaması
7. Projenin izlenmesi
8. Ön tasarım
9. Test planlaması ve uygulama
10. Ayrıntılı tasarım
11. Tasarımın denetimi
12. Kodlama
13. Birim testleri
14. Yazılımların birleştirilmesi
15. Belgelendirme
16. Kabul kontrolü ve testi

Çizelgede bazı etkinlikler iç içedir. Örneğin projenin izlenmesi, proje planlamasından başlayarak projenin sonuna kadar süren uzun bir çubuktur. Test planlaması ve uygulama, ön tasarımla başlar ve kesintili olarak projenin farklı dönemlerinde (birkaç ayrı çubuk hâlinde) devam eder. Ayrıntılı tasarım ön tasarım bittikten sonra başlar.

## 7. Sosyal, Yönetim ve Yasal Fizibilite

Şimdiye kadar teknik, ekonomik ve zaman fizibilitesi görüldü. Projenin olurluluğuna başka açılardan da bakılır.

**Sosyal fizibilite:** Önerilen sistemin kullanıcılar tarafından kabul edilip edilmeyeceği araştırılır; bu amaçla önerilen sistemden doğrudan etkilenecek kullanıcı grupları incelenir (ekrandan, 00:45:00). Donanımı yenilikçi, yazılımı çok etkin bir sistem kurulmuş olabilir; ama kullanıcı ona alışkın değilse sistem başarısız olabilir.

Hocanın sık verdiği örnek bankalardan geliyor: Yıllar önce banka çalışanlarının daha hızlı çalışması için dokunmatik ekranlar konmuş ve donanım yenilenmiş. Ama çalışanlar klavye kullanmaya alışmış ve klavyede hız kazanmış oldukları için dokunmatik ekranlar her şeyi yavaşlatmış ve proje başarısız olmuş. Buradan çıkan ders, bilgi sistemine bütün olarak bakmak, donanım araçlarını da doğru seçmek ve hedef kitleyi göz önünde bulundurmaktır: Bu sistemi kim kullanacak?

**Yönetim fizibilitesi:** Yeni sistemin organizasyonla, özellikle üst yönetimle ilişkisine bakılır. Üst yönetim bu çözümü ve projeyi uygun buluyor ve destekliyor mu?

> **Hocanın vurgusu:** Projelerin başarılı olması için üst yönetimin tam desteğini almak çok önemlidir.

**Yasal fizibilite:** Önerilen sistemin yasalara uygunluğu araştırılır; patent, lisans gibi haklar var mı, sorun çıkarır mı? Ekrandaki kitap metninde işletmenin yaptığı anlaşmalar ve uluslararası ticaret hukuku gibi yasal konular da sayılıyordu (ekrandan, 00:50:00).

Özetle fizibilitede şunlara bakılır: Yazılım ve donanım açısından teknik olarak yapılabilir mi? Ekonomik olarak uygun mu? Zaman açısından mümkün mü? Yasal bir problemi var mı? Kullanıcıların çalışma hayatına uygun mu? Yönetim için uygun mu?

## 8. Farklı Çözüm Önerilerinin Değerlendirilmesi

### 8.1 Aday sistemler matrisi

Bilgi sistemi geliştirme tek çözümlü bir iş değildir. Bir problemin farklı donanım konfigürasyonları ve farklı yazılım yapılarıyla birçok çözümü olabilir. Bu nedenle sistem analisti her çözüm önerisi için önceki bölümde anlatılan fizibilite çalışmasını ayrı ayrı yapar. Hoca buna alternatif fizibilite dedi.

İlk yöntem **aday sistemler matrisidir**. Bu matriste sistemlerin temel özellikleri açısından benzerlikleri ve farklılıkları ortaya konur; sütunlar aday sistemleri, satırlar özellikleri temsil eder (ekrandan, 00:50:00). Ekrandaki "Tablo 2: Aday Sistemler Matrisi"nin yapısı:

| Özellik | Önerilen Sistem 1 | Önerilen Sistem 2 | Önerilen Sistem 3 |
|---|---|---|---|
| Teknoloji: sistemin teknik alt yapısı | | | |
| Ara Birim: sistemin kullanıcılarla ve diğer sistemlerle olan iletişimi | | | |
| Veri: sisteme hangi verilerin nasıl girileceği ve buna göre elde edilen çıktılar | | | |

Kitap metnine göre karşılaştırılan temel özellikler arasında teknoloji, ara birim, veri, işlem ve coğrafi yapı yer alır. Önce teknik fizibilite bu satırlar üzerinden ayrıntılandırılır, ardından her aday için ekonomik fizibilite (ne kadara mal olacak, ne kadar kâr getirecek) ve zaman fizibilitesi (hangisi ne zaman bitecek) karşılaştırılır. Buna göre bir sıralama yapılır ve teknik, ekonomik, zaman ya da sosyal açıdan hangisinin öne çıkacağına karar verilir.

### 8.2 Ağırlıklı puanlama örneği

Derste üç aday sistemli bir örnek gösterildi. Adayların her birinde farklı bir yazılım altyapısı ya da veri tabanı yönetim sistemi olabilir; hazır bir paket alınabilir ya da farklı bir sistemle geliştirilebilir. Her fizibilite türü için bir ağırlık ve her aday için bir puan verilir (ekrandan, 00:55:00):

| Kriter | Ağırlık | Önerilen Sistem 1 | Önerilen Sistem 2 | Önerilen Sistem 3 |
|---|---|---|---|---|
| Teknik Fizibilite | %30 | Ürünün son sürümü yalnız 6 haftadır piyasada, gelişimi risk taşıyor; entegrasyon için C++ bilen eleman ya da eğitim gerekli. Puan: 50 | Mevcut teknik personelin yalnız PowerBuilder tecrübesi var; proje yöneticisi sistemi MS Visual Basic'e çevirmenin basit, VB bilen eleman bulmanın daha kolay ve ucuz olduğuna inanıyor. Puan: 95 | Şirkette MS SQL Server kullanılıyor; PowerBuilder'ın yeni sürümlerinin SQL Server ile uyumunun belli olmaması risk taşıyor. Puan: 60 |
| Ekonomik Fizibilite | %30 | Yaklaşık 350.000 $, geri dönüş 4,5 yıl, net getiri 210.000 $. Puan: 60 | Yaklaşık 418.040 $, geri dönüş 3,5 yıl, net getiri 306.748 $. Puan: 85 | Yaklaşık 400.000 $, geri dönüş 3,3 yıl, net getiri 325.500 $. Puan: 90 |
| Zaman Fizibilitesi | %10 | 3 aydan az. Puan: 95 | 9-12 ay. Puan: 80 | 9 ay. Puan: 85 |

Hoca ekonomik açıdan en iyi adayın üçüncü sistem olduğunu (en kısa geri dönüş, en yüksek net getiri), zaman açısından ise hazır alınacak birinci sistemin daha kısa sürdüğünü belirtti. Tabloda bir de operasyonel (işletim) fizibilite satırı vardı; hoca bunun sosyal fizibiliteyle eş anlamlı kullanıldığını, kullanıcıların sistemi nasıl işleteceğine baktığını söyledi.

<!-- BELİRSİZ: Operasyonel fizibilite satırının ağırlığı ve puanları ile toplam puan satırı karelere girmedi. Görünen üç ağırlığın toplamı %70 olduğundan kalan %30'un büyük olasılıkla operasyonel fizibiliteye ait olduğu düşünülebilir. -->

Yalnız görünen üç satırla ağırlıklı ara toplam şöyle hesaplanır (ara adım eklendi; python ile doğrulandı):

- Sistem 1: $0{,}30 \cdot 50 + 0{,}30 \cdot 60 + 0{,}10 \cdot 95 = 15 + 18 + 9{,}5 = 42{,}5$
- Sistem 2: $0{,}30 \cdot 95 + 0{,}30 \cdot 85 + 0{,}10 \cdot 80 = 28{,}5 + 25{,}5 + 8 = 62$
- Sistem 3: $0{,}30 \cdot 60 + 0{,}30 \cdot 90 + 0{,}10 \cdot 85 = 18 + 27 + 8{,}5 = 53{,}5$

Bu ara toplamlar operasyonel fizibilite puanı eklenmeden hesaplandığı için kesin sıralamayı vermez.

> **Hocanın vurgusu:** Toplama bakıldığında hangi adayın öne çıktığı görülür; ama burada yalnız sayılar değil, yorumlama da önemlidir. Sayılar yalnız bir başlangıç sağlar.

## 9. Uygulama: Gantt ve PERT Kavramlarının Tekrarı

Aradan sonra dersin uygulama bölümü bir asistan tarafından yürütüldü. Önce Gantt ve PERT kavramları kısa slaytlarla tekrar edildi, sonra MS Project üzerinde bir uygulama yapıldı.

### 9.1 Gantt çizelgesi

Gantt çizelgesi 1910'larda proje planlama ve kontrolü için Henry Gantt tarafından önerilmiş bir diyagramdır ve adını da ondan alır (ekrandan, 01:10:00). Gantt çizelgesinde projenin işlem adımlarına faaliyet denir. Her faaliyetin süresi, başlangıç-bitiş zamanları ve bu faaliyet için hangi kaynakların kullanılacağı diyagramdan çıkarılabilir. Böylece Gantt çizelgesiyle hem zaman hem kaynak kontrolü sağlanır.

Slayttaki örnek bir kitap satış web sitesi projesiydi. Proje analiz, tasarım, geliştirme ve test gibi ana adımlara, bunlar da alt adımlara bölünmüştü. Her işlem için kaç gün süreceği, başlangıç ve bitiş tarihleri, öncülleri (hangi işlemden sonra başlayacağı) ve atanan kaynak gösteriliyordu; örneğin fizibilite çalışmasına "Analist-1", gereksinimlerin belirlenmesine "Analist-2" atanmıştı.

**İş kırılım yapısı (Work Breakdown Structure, WBS):** Her faaliyet alt faaliyetlere bölünebilir. Örneğin analiz faaliyetinin altında fizibilite çalışması, gereksinimlerin belirlenmesi ve analiz birim toplantısı yer alabilir.

Faaliyetler için başlangıç tarihi ve süre verildiğinde bitiş tarihi otomatik hesaplanır. Bir işin başlangıcı başka bir işe bağlı olabilir; bu bağlılık öncül olarak tanımlanır ve MS Project başlangıç ile bitiş tarihlerini buna göre ayarlar.

### 9.2 Faaliyetler arası ilişkiler

Dört tür ilişki vardır:

- **Bitiş-Başlangıç (Finish to Start):** Bir faaliyetin başlaması için bağlı olduğu faaliyetin tamamlanmış olması gerekir. Örnek: Tasarımın başlaması için analizin bitmiş olması.
- **Başlangıç-Başlangıç (Start to Start):** Bir faaliyetin başlaması için bağlı olduğu faaliyetin de başlamış olması gerekir. Örnek: Birim testlerinin başlaması için geliştirme aşamasının başlamış olması.
- **Bitiş-Bitiş (Finish to Finish):** Bir faaliyetin tamamlanması için bağlı olduğu faaliyetin de tamamlanmış olması gerekir. Örnek: Birim testlerinin bitmesi için kodlamanın bitmiş olması.
- **Başlangıç-Bitiş (Start to Finish):** Bir faaliyetin tamamlanması için bağlı olduğu faaliyetin başlamış olması gerekir.

### 9.3 Kritik yol, kilometre taşı ve bolluk

Kritik yoldaki işlemler uzarsa projenin bitiş süresi de uzar. Gantt şemasında kritik işlemler kırmızı gösterilir; bir Gantt şemasında kırmızı çubuk görülünce bunun kritik bir işlem olduğu anlaşılmalıdır.

Kilometre taşları süresi sıfır olarak tanımlanan görevlerdir; MS Project süresi sıfır girilen görevi otomatik olarak kilometre taşı kabul eder. Örneğin bitirme projesinde bir danışman toplantısı kilometre taşı olabilir: Bir günden kısa süren kısa bir toplantıyla, örneğin literatür taraması adımı değerlendirilir.

Bolluk (slack), kritik yol üzerinde bulunmayan esnek faaliyetlerin zamanlamasında yapılabilecek kayma miktarıdır. Kritik olmayan faaliyetler mavi renkle gösterilir; bu faaliyetlerde proje süresini etkilemeden yapılabilecek öteleme miktarı olan bolluk, gri uzun bir çizgiyle ifade edilir (ekrandan, 01:15:00). Slayttaki örnek Gantt şemasında kırmızı çubuklarla Analist-1, Analist-2, Yazılımcı-1, Yazılımcı-2 ve Test Uzmanı görevleri, aralarda kilometre taşı tarihleri (31.03, 9.04, 29.04) ve sonda mavi bir "kritik olmayan iş" ile onun yanındaki "bolluk miktarı" çizgisi gösteriliyordu.

### 9.4 Kaynaklar

Kaynak, proje faaliyetlerinin ilerleyebilmesi için ihtiyaç duyulan her şeydir: insan, ekipman, para. Kaynaklar kişiler ya da materyaller olabilir. MS Project ile faaliyetler ve proje geneli için ayrıntılı kaynak ataması yapılabilir; örneğin yazılımcının, analistin ve test uzmanının saatlik ya da haftalık ücreti girilir. Ücretler girildikten sonra Gantt şeması üzerinden projenin maliyeti ayrıntılı olarak görülebilir.

### 9.5 PERT diyagramı

PERT diyagramı proje yönetimi ve analizi için kullanılan istatistiksel bir araçtır ve graf temellidir: Projedeki faaliyetler düğümlerle, faaliyetler arasındaki bağlantılar kenarlarla gösterilir. Gantt çizelgesi faaliyetlerin paralelliğini göstermekte başarılıdır; PERT diyagramı ise paralelliği göstermekte Gantt'a göre biraz yetersiz kalır. PERT diyagramında da kritik görevler kırmızı, kritik olmayan görevler mavi gösterilir; kilometre taşı elmasa benzeyen bir şekilledir.

## 10. Uygulama: MS Project ile Bitirme Projesi Planı

### 10.1 Proje özet görevi ve literatür taraması

Uygulamada örnek olarak bir bitirme projesi planlandı; asistan bitirme projelerinde Gantt şeması istendiğini, bu örneğin öğrencilerin kendi projelerinde de işine yarayacağını söyledi. MS Project'te boş bir proje açıldı ve "Biçim" menüsünden "Proje Özet Görevi" işaretlendi; böylece en üstte projenin toplam süresini, başlangıç ve bitişini gösteren bir özet satır (BitProjesi2023) oluştu.

İlk ana görev "Literatür Taraması" oldu. Altına farklı veri tabanlarının incelenmesi alt görevleri eklendi: IEEE (3 gün), Elsevier (3 gün), SpringerLink (3 gün) ve Google Scholar (4 gün). Görevler "Otomatik Zamanla" ile zamanlandı; tarihler elle de girilebilir ama otomatik zamanlama, süre verildikten sonra tarihleri kendisi ayarladığı için daha kolaydır.

Sonra bir "ÇÇY" (Çalışma Çözümleme Yapısı, yani WBS) sütunu eklendi. Bu sütun kırılımları numaralandırır: Literatür taraması 1, alt görevleri 1.1, 1.2, 1.3, 1.4, 1.5 olur. Alt görevler eklendiğinde üst görevin süresi otomatik hesaplanır. Öncül verilmeden önce bütün alt görevler aynı gün başladığı için literatür taramasının süresi en uzun alt görev olan Google Scholar'ın süresi kadar (4 gün) görünür; öncüller eklenince bitiş tarihi değişir.

### 10.2 Öncüller ve kaynak ataması

Öncüller "Öncüller" sütununa görev kimlik numarası yazılarak ya da göreve çift tıklayıp açılan pencerenin "Öncüller" sekmesinden girilir. Örnekte SpringerLink incelemesine IEEE (kimlik 2) bitmeden başlanmaması, Google Scholar incelemesine Elsevier (kimlik 3) bitmeden başlanmaması istendi.

"Kaynak Adları" sütununa kişi adları yazılarak kaynak ataması yapıldı; örnekte iş paylaşımı iki hayalî kişi (Ali ve Veli) arasında yapıldı: IEEE ve SpringerLink Ali'ye, Elsevier ve Google Scholar Veli'ye. Ekip projelerinde iş paylaşımı bu şekilde gösterilebilir.

Literatür taramasının sonunda bir **Danışman Toplantısı** eklendi ve süresi 0 gün girildi; MS Project bunu otomatik olarak kilometre taşı kabul etti. Bu görevin iki öncülü var: Google Scholar incelemesi (kimlik 5) bittikten bir gün sonra ve SpringerLink incelemesi (kimlik 4) bittikten sonra. Öncül alanına "5TB+1 gün;4" yazıldı: "TB" bitiş-başlangıç ilişkisi, "+1 gün" bir günlük öteleme, noktalı virgül ise ikinci öncülün ayıracıdır (ekrandan, 01:25:00 ve 01:30:00).

"Biçim" menüsünde "Kritik Görevler" ve "Bolluk" kutuları işaretlenmeden kritik görevler görünmez. İşaretlendikten sonra Elsevier ve Google Scholar (Veli'nin görevleri) kırmızı, IEEE ve SpringerLink (Ali'nin görevleri) mavi oldu ve SpringerLink görevinin yanında bolluk çizgisi göründü (ekrandan, 01:30:00).

**Soru:** Danışman toplantısına konan öncülde bir sorun var mı? İki farklı öncül koyduk, iki öncül olunca nasıl ayarlanıyor? **Cevap:** İki öncül, toplantının iki veri tabanı incelemesi de bittikten sonra başlaması demektir. Bir günlük öteleme yalnız bolluğun nasıl oluştuğunu göstermek için eklendi; öteleme olmadan doğrudan "4;5" de yazılabilirdi.

> **Ders sonrası not:** Asistan SpringerLink görevindeki bolluğun bir günlük ötelemeden kaynaklandığını söyledi. Ötelemeden önce de bir günlük bolluk vardır, çünkü Google Scholar (4 gün) SpringerLink'ten (3 gün) bir gün uzun sürer ve ikisi aynı anda başlar. Bir günlük öteleme bu bolluğu bir gün daha artırır (ara adım eklendi).

**Soru:** İlk paralel işlerde Ali'nin işi kritik değilken Veli'ninki kritik görünüyor; bunun sebebi nedir? **Cevap:** Öncüllerden ve sürelerden dolayı. Veli'nin Elsevier işi bitince yine Veli'nin 4 gün süren Google Scholar işi başlar; bu zincir daha uzun olduğu için kritiktir. Asistan kritik görev oluşsun diye Google Scholar'a özellikle 4 gün verdiğini söyledi.

**Soru:** Yani Ali'nin ilk işi biraz gecikse bile Ali'nin boş vakti olduğu için kritik olmuyor, değil mi? **Cevap:** Evet. MS Project kritik görevleri verilen sürelere göre belirler. Planlama elle yapılsa kritik görevler doğrudan görülemeyebilirdi; MS Project'te süreler ve öncüller girildikten sonra hangi görevin kritik olduğunu ve bolluk sürelerini araç kendisi hesaplar. Öncüller değiştirilerek kritik görevlerin nasıl değiştiği denenebilir.

### 10.3 Veri seti oluşturma

Projenin görüntü işleme üzerine olduğu varsayılarak ikinci ana görev "Veri Seti Oluşturma" eklendi. Ana görevin süresi girilmedi; alt görevler girildikten sonra araç kendisi hesapladı. Alt görevler:

- **Görüntü Toplama (5 gün):** Danışman toplantısından (kimlik 6) sonra başlar.
- **Görüntü Etiketleme (8 gün):** Görüntü toplamayla aynı anda başlar; öncül alanına "8BB" yazıldı, yani kimlik 8 ile başlangıç-başlangıç ilişkisi. Görüntüler toplanırken bir yandan da etiketlenir.

Asistan, öğrenci projelerinin ölçeği küçük olduğu için zamanın şimdilik kolay kontrol edilebileceğini, ama çok kişinin farklı işler yaptığı iş hayatındaki projelerde Gantt diyagramlarının çok daha önemli hâle geleceğini belirtti.

### 10.4 Ara rapor yazımı ve uygulama

Üçüncü ana görev "Ara Rapor Yazımı" oldu. Alt görevleri girintilenerek (Biçim menüsünden) bu görevin altına alındı:

- **Özet-Giriş (4 gün)**
- **Method (3 gün)**
- **Rapor Teslimi (0 gün):** Raporun danışmana teslimi; bu da bir kilometre taşıdır. Öncülleri Özet-Giriş ve Method'dur (öncül alanında "11;12").
- **Uygulama (20 gün)**

Ara rapor yazımının iki öncülü verildi: görüntü etiketleme (kimlik 9) bittikten bir gün sonra ve görüntü toplama (kimlik 8) bittikten sonra; öncül alanı "9TB+1 gün;8" oldu. Ara rapor, veri seti işleri bittikten sonra yazılabileceği için bu işlerle aynı anda yürütülmez. Asistan öncüllerin projeye ve işlerin paralelliğine göre değişeceğini, her öğrencinin kendi projesine uygun öncüller vermesi gerektiğini vurguladı.

<!-- BELİRSİZ: Asistan uygulamanın rapor tesliminden sonra yapılacağını söyledi, ama son karelerde "Uygulama" görevinin öncül alanı boş ve görev ara rapor yazımıyla aynı gün (31.03.23) başlıyor (ekrandan, 01:40:00). -->

### 10.5 Çalışma haftasının değiştirilmesi

Gantt şemasında cumartesi ve pazar günleri gri gösterilir; MS Project varsayılan olarak pazartesi-cuma çalışıldığını kabul eder. Hafta sonunu çalışma günü yapmak için "Proje" menüsünden "Çalışma Zamanını Değiştir" açılır, "Çalışma Haftaları" sekmesinde cumartesi ve pazar seçilir, "belirli çalışma zamanları için gün ayarla" seçeneği işaretlenerek çalışma saatleri girilir. Bu değişiklikten sonra görevlerin süreleri (gün sayıları) değişmez, yalnız başlangıç ve bitiş tarihleri değişir; hafta sonu da çalışıldığı için proje daha erken biter.

Hafta sonu eklendikten sonraki son plan şöyledir (ekrandan, 01:40:00 ve 01:45:00):

| Kimlik | ÇÇY | Görev | Süre | Başlangıç | Bitiş | Öncüller | Kaynak |
|---|---|---|---|---|---|---|---|
| 0 | 0 | BitProjesi2023 | 37 gün | Sal 14.03.23 | Çar 19.04.23 | | |
| 1 | 1 | Literatür Taraması | 8 gün | Sal 14.03.23 | Sal 21.03.23 | | |
| 2 | 1.1 | IEEE | 3 gün | Sal 14.03.23 | Per 16.03.23 | | Ali |
| 3 | 1.2 | Elsevier | 3 gün | Sal 14.03.23 | Per 16.03.23 | | Veli |
| 4 | 1.3 | SpringerLink | 3 gün | Cum 17.03.23 | Paz 19.03.23 | 2 | Ali |
| 5 | 1.4 | Google Scholar | 4 gün | Cum 17.03.23 | Pzt 20.03.23 | 3 | Veli |
| 6 | 1.5 | Danışman Toplantısı | 0 gün | Sal 21.03.23 | Sal 21.03.23 | 5TB+1 gün;4 | |
| 7 | 2 | Veri Seti Oluşturma | 8 gün | Çar 22.03.23 | Çar 29.03.23 | | |
| 8 | 2.1 | Görüntü Toplama | 5 gün | Çar 22.03.23 | Paz 26.03.23 | 6 | |
| 9 | 2.2 | Görüntü Etiketleme | 8 gün | Çar 22.03.23 | Çar 29.03.23 | 8BB | |
| 10 | 3 | Ara Rapor Yazımı | 20 gün | Cum 31.03.23 | Çar 19.04.23 | 9TB+1 gün;8 | |
| 11 | 3.1 | Özet-Giriş | 4 gün | Cum 31.03.23 | Pzt 3.04.23 | | |
| 12 | 3.2 | Method | 3 gün | Cum 31.03.23 | Paz 2.04.23 | | |
| 13 | 3.3 | Rapor Teslimi | 0 gün | Pzt 3.04.23 | Pzt 3.04.23 | 11;12 | |
| 14 | 3.4 | Uygulama | 20 gün | Cum 31.03.23 | Çar 19.04.23 | | |

Tablodaki tarihler kontrol edildi (python ile): 14.03.2023 ile 19.04.2023 arası, iki uç dahil 37 gündür; bu da hafta sonlarının artık çalışma günü sayıldığını gösterir. Google Scholar 20.03'te bitip bir günlük ötelemeyle danışman toplantısı 21.03'e düşer; görüntü etiketleme 29.03'te bitip bir günlük ötelemeyle ara rapor yazımı 31.03'te başlar. Ara rapor yazımının 20 günlük süresi, en uzun alt görevi olan 20 günlük uygulamadan gelir.

### 10.6 Kaynak sayfası ve maliyet

"Görünüm" menüsünden "Kaynak Sayfası"na geçildi. Görevlere yazılan Ali ve Veli otomatik olarak kaynak listesine eklenmiş ve adlarının baş harfleri kısaltma olarak kullanılmıştı. Her kaynağa haftalık 30 birim ücret girildi. Gantt çizelgesine dönülüp kaynak bilgisine bakıldığında Ali'nin 3 günlük bir işinin maliyetinin 18 olduğu görüldü; araç haftalık ücretten saatlik ya da günlük maliyeti kendisi hesaplar.

Hesap (ara adım eklendi; python ile doğrulandı): Haftalık 30 birim, haftada 5 iş günü varsayımıyla günde $30/5 = 6$ birimdir; 3 günlük iş $3 \cdot 6 = 18$ birim eder. Saatlik bakılırsa haftada 40 saat ile saat ücreti $30/40 = 0{,}75$, 3 günlük (24 saatlik) iş yine $0{,}75 \cdot 24 = 18$ birimdir.

### 10.7 Gantt'tan PERT diyagramına geçiş

Genişletilmiş Gantt görünümünde her ana adım (literatür taraması, veri seti oluşturma, ara rapor yazımı) kalın bir özet çizgisiyle, kilometre taşları elmas işaretiyle ve tarihleriyle (21.03, 3.04) görünür (ekrandan, 01:45:00).

PERT diyagramına geçmek için Türkçe MS Project'te "Ağ Diyagramı" görünümü seçilir (İngilizce sürümde "Network Diagram"). Bu görünümde en üstte projenin adı, kaç gün sürdüğü, başlangıç ve bitiş tarihleri bulunur; altında literatür taraması, veri seti oluşturma gibi görevler ve aralarındaki bağlantılar yer alır. Örneğin IEEE'den sonra SpringerLink incelemesinin, ardından danışman toplantısının geldiği görülür; danışman toplantısı kilometre taşı olduğu için farklı (elmasa benzer) bir şekilde gösterilir.

PERT diyagramında işler arasındaki ilişkiler görülebilir, ama işlerin paralelliği net görülmez. Gantt diyagramında ise paralellik, süreler ve kaynak ataması çok daha rahat izlenir. Gantt görünümüne tek tıklamayla geri dönülebilir.

Asistan MS Project'in öğrenci e-postasıyla ücretsiz indirilebildiğini ve ara projeler ile bitirme projelerinin raporlarında Gantt şemasının kullanılabileceğini belirtti.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:55:30): Ekonomik fizibilite nedir?

> **Cevap (derste bir öğrenci cevapladı, hoca tamamladı):** Ekonomik fizibilite, bir işin maddi boyutunun ne kadar yapılabilir olduğunu, gelirinin maliyetleri karşılayıp karşılamayacağını ve ileride ne kadar gelir getireceğini ölçer. Hoca ekledi: Yalnız maliyete bakılmaz; o maliyetle yapılan projenin sonunda elde edilen ürünün ne kadar gelir getireceğiyle kıyaslama yapılır. Bu kıyaslama için bugünkü değer, iç verim oranı, başabaş noktası ve geri ödeme süresi analizleri kullanılır.

**Soru 2** (derste sözlü, 00:57:36): Gantt diyagramı nedir?

> **Çözüm (derste verilmedi; soru cevapsız kaldı, cevap aynı dersin anlatımından derlendi):** Gantt diyagramı, problemin tanımından sistemin işletilmesine kadar gerçekleştirilecek bütün faaliyetlerin ne zaman başlayıp ne zaman biteceğini zaman ekseni üzerinde çubuklarla gösteren çizelgedir. Faaliyetlerin süreleri, öncülleri, atanan kaynaklar, kilometre taşları (süresi sıfır olan dönüm noktaları), kritik yol ve bolluklar Gantt diyagramında gösterilir. Faaliyetlerin paralelliğini PERT diyagramından daha iyi gösterir.

**Soru 3** (ekrandan, 00:40:00): Bir PERT ağında üç yol ve süreleri 1-2-5-7-8 = 19 hafta, 1-4-6-7-8 = 15 hafta ve 3-4-6-7-8 = 13 hafta olarak verilmiştir. Hangi yol izlenmelidir ve proje en erken kaç haftada biter?

> **Çözüm (derste verilmedi):** Ekranda yalnız yolların süreleri gösterildi, soru olarak çözülmedi. Ağdaki bütün yollar tamamlanmadan proje bitemeyeceği için projenin en kısa bitiş süresini en uzun yol belirler. En uzun yol 1-2-5-7-8 (19 hafta) olduğundan bu yol kritik yoldur ve proje en erken 19 haftada biter. Diğer yollarda bolluk vardır: 2. yolda $19 - 15 = 4$ hafta, 3. yolda $19 - 13 = 6$ hafta (yolların ortak işleri olmadığı varsayımıyla).

## Dersin Toparlaması

Bu derste bilgi sistemi geliştirme sürecinin ilk aşaması olan fizibilite çalışması ele alındı. Sistem analistinin kullanıcı ile geliştirici arasındaki köprü rolü ve sahip olması gereken analitik, teknik, iş ve insan ilişkileri becerileri hatırlatıldıktan sonra fizibilite türleri tek tek incelendi. Teknik fizibilite çözümün mevcut yazılım ve donanımla mümkün olup olmadığına bakar. Ekonomik fizibilite maliyet-fayda analizini bugünkü değer, iç verim oranı, başabaş noktası ve geri ödeme süresi gibi yöntemlerle yapar. Zaman fizibilitesi projenin süresinde bitip bitmeyeceğini PERT, CPM ve Gantt teknikleriyle araştırır. Sosyal, yönetim ve yasal fizibilite ise kullanıcı kabulünü, üst yönetim desteğini ve yasal uygunluğu inceler. Birden çok aday sistem varsa bunlar aday sistemler matrisiyle ve ağırlıklı puanlamayla karşılaştırılır; sayılar karar için bir başlangıçtır, yorumla birlikte kullanılır.

Uygulama bölümünde Gantt çizelgesi, faaliyet ilişkileri, kritik yol, kilometre taşı, bolluk ve kaynak kavramları tekrar edildi ve MS Project ile örnek bir bitirme projesi planı adım adım kuruldu: görevler, iş kırılım yapısı, öncüller ve ötelemeler, kaynak ataması ve maliyet, çalışma haftasının değiştirilmesi ve Gantt'tan PERT (ağ) diyagramına geçiş. Bu araçlar, derste ve ekip projelerinde zaman fizibilitesini somut olarak planlamak için kullanılacaktır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
