# Ders 4 Genişletilmiş Notu: SDLC Tekrarı, Süreç Modelleri ve Analizde Bilgi Toplama

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Sistem analizi, sistem tasarımı ve sistem analisti
- 2. Sistem düşüncesi ve bilgi sistemi türleri (tekrar)
- 3. Sistem analistinin bilgi ve yetenekleri
- 4. Proje kavramı ve sistem geliştirme yaşam döngüsü
- 5. Fizibilite çalışmasının tekrarı
- 6. Analiz ve tasarımın önemi: salıncak örneği
- 7. Bilgi sistemi geliştirme süreci ve süreç modelleri
- 8. Sistem analizi aşaması
- 9. Bilgi toplama: görüşme ve anket
- Örnek Sorular
- Dersin Toparlaması

## 1. Sistem analizi, sistem tasarımı ve sistem analisti

Ders, önceki haftalarda işlenen konuların bir tekrarıyla başlar. Hoca bu tekrarı dersin yardımcı kaynaklarından biri olan *The World of Modern System Analysis and Design* kitabının ilk bölüm slaytları üzerinden yapar. Dersin diğer kaynağı, nesneye yönelik yaklaşımı da içeren Türkçe bir Sistem Analizi ve Tasarımı kitabıdır.

Slayttaki tanımlar şöyledir (ekrandan, 00:10:00):

- **Sistem analizi (System Analysis):** bilgi sisteminin ne yapması gerektiğini anlama ve ayrıntılı olarak belirleme süreci.
- **Sistem tasarımı (System Design):** bilgi sisteminin birçok bileşeninin nasıl gerçekleştirileceğini ayrıntılı olarak belirleme süreci.
- **Sistem analisti (System Analyst):** iş problemlerini (bilgi teknolojisini içeren) çözmek için analiz ve tasarım tekniklerini kullanan uzman.
- **Dersin teması:** etkin bilgi sistemi geliştirmek, bilgisayar programı yazmaktan çok daha fazlasıdır; problemleri anlamak ve bilgisayar teknolojisinin en iyi nereye "oturduğunu" bilmek gibi bilişsel beceriler gerektirir.

Hoca bu ayrımı iki soruyla özetler. Sistem analizi "ne?" sorusuna cevap verir: bilgi sistemi geliştireceğimiz sistemin işleyişi nedir, nasıl bir süreç yürür? Sistem tasarımı ise "nasıl?" sorusuna cevap verir: bu sistemin üzerine bilgi sistemini hangi şekilde kurmalıyız, temel parçaları nasıl oluşturacağız?

Analistin hedefi bir iş probleminin ne olduğunu ve nasıl çözüleceğini anlamak, anlatmak ve müşteri ile bilgi sistemi geliştiricileri arasında köprü kurmaktır. Analistin problem çözme yaklaşımı şu adımlardan oluşur:

- Problemi araştırmak ve anlamak.
- Çözümün faydalarını ve maliyetini belirlemek.
- Mümkün (alternatif) çözümleri ortaya koymak ve en iyisini belirlemek.
- Seçilen çözümün ayrıntılarını analiz etmek ve tasarlamak.
- Çözümü gerçekleştirmek ve istenen sonucun elde edilip edilmediğini izlemek.

Analist bu aşamaların hepsinde görev alır.

## 2. Sistem düşüncesi ve bilgi sistemi türleri (tekrar)

### 2.1 Genel sistem tanımı

Bir sistemin girdileri ve çıktıları vardır; sistemin ortamla bir sınırı vardır; sistem alt sistemlerden oluşur ve elemanları arasında ilişkiler vardır. Genel sistem teorisi sistemlerin nasıl oluştuğuyla ilgilenir: her sistem alt sistemleri kapsar, sistemin özellikleri ve yaptığı işler, sınırları, girdileri ve çıktıları ve alt sistemler arası ilişkiler tanımlanmalıdır.

Slayttaki "sistem düşüncesi" maddeleri (ekrandan, 00:15:00):

- Bir şeyi sistem olarak tanımlayabilmek.
- Alt sistemleri belirleyebilmek.
- Sistemin özelliklerini ve işlevlerini belirlemek.
- Sınırların nerede olduğunu (ya da nerede olması gerektiğini) belirlemek.
- Sistemin girdilerini ve çıktılarını belirlemek.
- Alt sistemler arasındaki ilişkileri belirlemek.

### 2.2 Sistemi ortamıyla birlikte incelemek

Bir sistem incelenirken katmanlı yapısı göz önüne alınır. Örneğin bir müşteri destek sistemi kurulacaksa, bu sistemin ilişkili olduğu diğer sistemler, onu içeren şirket ve şirketteki diğer sistemler de incelenmelidir. Benzer şekilde bir öğrenci bilgi sistemi, öğrenci sisteminin içinde yer alır; onun ortamı da bütün üniversite sistemidir. Bilgi sistemini doğru kurabilmek için bunların hepsinin yapısı anlaşılmalıdır. Slayt panelindeki şekilde sistemin çevresi, sistem sınırı, sistemin elle yürütülen kısmı ve otomatik kısmı (otomasyon sınırı) iç içe gösterilir (ekrandan, 00:15:00).

### 2.3 Geri besleme

Hoca slaytta olmasa da geri beslemeyi hatırlatır: çıktılar incelenip değerlendirilir; bu değerlendirmeyle girdiler ve sistemin iç işlemleri, elemanları iyileştirilir. Genel sistem teorisinde buna geri besleme (feedback) denir.

### 2.4 Bilgi sistemi türleri

- İşlemsel bilgi sistemi (Transaction Processing System, TPS).
- Yönetim bilgi sistemi (Management Information System, MIS).
- Üst yönetim bilgi sistemi (Executive Information System, EIS): yöneticilerin belirsizlik altında karar vermesine destek olur.
- Karar destek sistemi (Decision Support System, DSS): "what if" (ya şöyle olursa) analizleri yapılabilir.

## 3. Sistem analistinin bilgi ve yetenekleri

Analistte üç tür bilgi ve yetenek bulunmalıdır:

- **Teknik bilgi:** yazılım geliştirme ortamları, programlama dilleri, veri tabanı yönetim sistemleri. Analist bunları bilmelidir ki hangisinin kullanılacağına, hangi şirketle çalışılacağına, müşterinin isteğinin nasıl yapılacağına ya da yapılıp yapılamayacağına karar verebilsin.
- **İşletmecilik bilgisi:** organizasyon yapısı, birimler, bunların nasıl yönetildiği, yönetim kademeleri.
- **İnsan ilişkileri (iletişim):** müşterinin problemini anlayabilmek için doğru soruları soran, cevapları iyi raporlayan, anlaşılır kontrol listeleri hazırlayan biri olmak gerekir. İnsanların nasıl düşündüğünü, öğrendiğini, iletişim kurduğunu ve işlerini nasıl yaptığını anlayabilmek; görüşme, dinleme ve gözlem yapabilmek; iyi yazabilmek ve sunum yapabilmek; ekip içinde çalışabilmek. Yazılım geliştirme artık tek kişilik bir iş değil, ekip işidir.

Hocaya göre problemin ne olduğunu anlamak için problemle ilgili kişilerin isteklerini, beklentilerini ve işlerini nasıl yaptıklarını doğru anlattırmak, doğru dinlemek ve doğru raporlamak çok önemlidir.

Kitaptaki tipik iş unvanları (programcı-analist, iş sistemleri analisti, son kullanıcı analisti, sistem tasarımcısı, yazılım mühendisi, sistem mimarı vb.) ve bir sistem analisti iş ilanı örneği de gösterilir (ekrandan, 00:20:00). İlandaki adaydan beklenen, kullanıcı problemlerinde birincil arayüz olmak, uygulama geliştirme grubunun teknik sorularını cevaplamak, kullanıcı birimleriyle öncelikleri belirlemek ve otomasyonla süreç iyileştirme önerileri sunmaktır.

Kitapta bir kurumda hangi bilgi sistemlerinin hangi sırayla kurulacağını belirleyen bir iş stratejisi örneği de vardır. Kişilerin ihtiyaçlarını anlamak için önce kurumun organizasyon şeması incelenir: var olan sistemler nelerdir, hangi sistemler gereklidir, sistem geliştirmede kimler çalışır? Buradan hangi sistemin ne zaman kurulacağını gösteren bir iş sırası çıkar.

## 4. Proje kavramı ve sistem geliştirme yaşam döngüsü

### 4.1 Proje nedir?

Sistem geliştirme bir projedir. Proje, başı ve sonu olan, başlangıç ve bitiş süresi belli, tek bir iş değil birden çok aktiviteye bölünen ve önceden tanımlanmış bir ürün ya da sonuç üreten iştir. Projenin iki olmazsa olmazı vardır:

- Önceden tanımlanmış bir hizmet, sonuç ya da gözle görünür bir ürün.
- Planlanmış bir başlangıç ve bitiş tarihi; içindeki aktivitelerin de kendi başlangıç ve bitiş tarihleriyle sıralanması.

Hoca "ürün" denince yalnız yazılım ya da kod düşünülmemesi gerektiğini vurgular: bir üniversitenin 100. yıl kutlamalarının organizasyonu da bir projedir. Yeni bir bilgi sistemi oluşturmak da projedir: üretilecek şey bilgi sistemidir; alt işler analiz, tasarım ve gerçekleştirmedir ve bunların ne zaman başlayıp biteceği planda belirtilir.

### 4.2 SDLC aşamaları

Sistem geliştirme yaşam döngüsü (System Development Life Cycle, SDLC), yeni bir bilgi sistemi geliştirme sürecini ve yöntemini anlatan genel bir terimdir; yapı, yöntem, kontrol ve kontrol listeleri sağlar. İlişkili etkinlikler aşamalar hâlinde düzenlenir (ekrandan, 00:25:00):

- (1) Proje planlama aşaması
- (2) Analiz aşaması
- (3) Tasarım aşaması
- (4) Gerçekleştirme (implementation) aşaması
- (5) Destek aşaması

Slaytın notu: klasik yaşam döngüsünde bu aşamalar sıralıdır, ama varyasyonları vardır. Hoca bunun yazılım geliştirme süreç modelleri konusuna bağlandığını söyler: sıralı modelde biri biter diğeri başlar, ama her zaman böyle olmayabilir. Aşamalar kitaptaki şekilde de ardışık bulutlar olarak gösterilir (ekrandan, 00:35:00).

**Planlama aşaması** (ekrandan, 00:30:00):

- Problemi (ve kapsamını) tanımla.
- Proje fizibilitesini doğrula.
- Proje takvimini çıkar.
- Projeye eleman görevlendir.
- Projeyi başlat.

Kapsam tanımlanıp fizibilite çalışması yapıldıktan sonra plan gözden geçirilir; onay alırsa proje başlatılır. Takvim olarak Gantt ve PERT diyagramları hazırlanır.

**Analiz aşaması:** yeni sistemin kurulacağı yapıdaki işlerin nasıl yürüdüğünü, iş süreçlerinin ne olduğunu anlamak birinci hedeftir. Ardından gereksinimler tanımlanır, prototip oluşturulur, öncelikli gereksinimler belirlenir, alternatif çözümler değerlendirilir ve sonuçlar yönetimle gözden geçirilir. Önce görüşme ve gözlemle bilgi toplanır, sonra raporlar ve diyagramlarla sistem tanımlanır, gereksinimler önceliklendirilir.

**Tasarım aşaması:** çözüm ortaya konur: ağ yapısı, arayüzler (ara birimler), veri tabanı ve kontroller tasarlanır.

**Gerçekleştirme aşaması:** kod yazılır, test edilir, prototip oluşturulur, veri dönüşümü ve kurulum yapılır; yani uygulamaya geçilir. Ardından **destek aşaması** gelir.

Her aşamada planlama, analiz ve tasarım etkinlikleri desteklenerek kontrol altında tutulur. Tipik bir projede planlamada daha az kişi çalışır, analiz ve tasarımda daha fazla, en fazla kişi ise gerçekleştirme aşamasında (kod geliştirme, veri tabanı hazırlama) çalışır.

## 5. Fizibilite çalışmasının tekrarı

Hoca bu bölümde öğrencilere soru sorarak önceki haftanın fizibilite konusunu hatırlatır.

### 5.1 Ekonomik fizibilite

Ekonomik fizibilite gelir-gider karşılaştırmasıdır: bilgi sistemi ne kadar maliyetle yaratılacak (gider), sistemi kullanmadan önceki duruma göre ne kadar kazanç sağlanacak (gelir, fayda)? Bunlar paraya dökülerek maliyet-fayda analizi yapılır. Geri dönüş süresi gibi analizler bu kapsamdadır.

Maliyetler iki türlüdür: geliştirme maliyeti ve işletim maliyeti. Maliyet kalemleri: çalışan ücretleri, donanım, eğitim, ek donanım ihtiyaçları, yazılım, lisanslar, destek çalışanları. Çalışan ücretleri, her çalışanın ne kadar süre çalışacağı ve ne kadar ücret aldığıyla hesaplanır. Ayrıca sistemi çalıştırmak için yıllık işletim maliyeti hesaplanır.

Faydalar da iki türlüdür:

- **Görünür faydalar (tangible benefits):** otomasyon sayesinde daha az elemanla çalışma ve işletim giderlerinin düşmesi, hata oranının azalması, daha hızlı işlem, envanter kayıplarının azalması, muhasebe kayıtlarının daha hızlı oluşması, kağıt harcamalarının azalması.
- **Görünmeyen faydalar (intangible benefits):** artan müşteri memnuniyeti, örneğin bir hasta uygulamasında hastanın daha güvenli işlem görmesi gibi; gözle görülen bir ürün ortaya çıkarmayan ama mali durumu ve memnuniyeti artıran faydalar.

Slayttaki fizibilite çalışması adımları (ekrandan, 00:40:00):

- Her maliyet kategorisi tahmin edilir.
- Ücretler, personel gereksinimine göre hesaplanır.
- Ekipman, yazılım lisansı, eğitim gibi diğer maliyetler tahmin edilir.
- Geliştirme maliyetleri ve yıllık işletim maliyetlerinin özeti çıkarılır.
- Faydaların özeti çıkarılır.
- Net bugünkü değer (NPV), örneğin 5 yıllık dönem için, fayda ve maliyetlerin bugünkü değeri olarak hesaplanır.
- Projeye devam edilip edilmeyeceğine karar verilir.

### 5.2 Ekonomik terimler

Slayttaki terimler (ekrandan, 00:45:00):

- **Net bugünkü değer (Net present value):** yeni bir sistem gibi bir yatırımın dolar cinsinden fayda ve maliyetlerinin bugünkü değeri. Slayttaki örnek: bir yıl sonra alınacak 100 $, 0,06 iskonto oranıyla bugün yalnız 94,34 $ eder. İskonto oranı, gelecekteki değerleri bugünkü değere eşitleyen NPV hesabında kullanılır.
  - Doğrulama: $\dfrac{100}{1+0{,}06} = \dfrac{100}{1{,}06} \approx 94{,}34$ (python ile kontrol edildi).
- **Geri ödeme süresi ya da başa baş noktası (Payback period, breakeven point):** dolar faydalarının dolar maliyetlerini karşıladığı süre.
- **Yatırımın geri dönüşü (Return on Investment, ROI):** yeni sistem gibi bir yatırımdan elde edilen yüzde kazancın ölçüsü:

$$\text{ROI} = \frac{\text{tahmini dönem faydaları} - \text{tahmini dönem maliyetleri}}{\text{tahmini dönem maliyetleri}}$$

- **Görünür faydalar:** dolar cinsinden ölçülebilen ya da tahmin edilebilen faydalar.
- **Görünmeyen faydalar:** sağlanan ama sayısal olarak ölçülemeyen ya da doğru tahmin edilemeyen faydalar.

Hoca bugünkü değeri şöyle açıklar: 5 yıl sonra elde edilecek faydanın bugünkü parayla değeri hesaplanır; böylece bugünkü parayla yapılan harcamaların ne kadarının karşılanacağı anlaşılır.

Kitaptaki örnek şirket (kayak ve spor malzemeleri satan bir firma) için maliyet-fayda tablosu üzerinden her yılın faydası, iskonto faktörü, faydaların bugünkü değeri, ilk yıla tek kalem olarak yazılan geliştirme maliyeti, işletim maliyetleri ve bunların bugünkü değerleri anlatılır. Ardından fayda ve maliyetlerin net bugünkü değeri, geri ödeme süresi (yaklaşık 2 yıl) ve 5 yıllık dönem için yatırımın geri dönüşü gösterilir. <!-- BELİRSİZ: tablo karelerde görünmüyor; altyazıdaki geliştirme maliyeti ("1336 dolar"), "her yıl yüzde on" indirim ve "2 yıl artı 2 gün" geri ödeme süresi doğrulanamadı. -->

### 5.3 Zaman fizibilitesi

Zaman fizibilitesinde hangi zaman dilimlerinde hangi işlerin yapılacağını belirlemek için iki diyagram kullanılır: **Gantt diyagramı** ve aktiviteler arasındaki ilişkiyi gösteren **PERT diyagramı**. Proje takvimi çıkarılırken aşamalar, aktiviteler ve görevler listelenir: örneğin problemin tanımlanmasının ve fizibilitenin hangi alt işleri var, kaç gün sürer, kaç kişiyle yapılır? Alt aktiviteler sıralanır (iş listesi), birbirinin yerine geçebilecek ya da paralel yürüyebilecek işler belirlenir, sonra PERT ve Gantt diyagramları çizilir ve görevlendirmeler yapılır.

> **Hocanın vurgusu:** PERT ve Gantt diyagramlarını karıştırmayın. İkisi de bir projenin zaman ve kaynak takibi için kullanılır; bu proje bir köprü yapımı ya da bir kutlama hazırlığı da olabilir.

### 5.4 Alternatif fizibilite

Bir problemin tek bir çözümü yoktur; birkaç çözüm önerisi olabilir. Alternatif fizibilitede bu öneriler listelenir, her biri teknik, ekonomik, sosyal ve zaman fizibilitesi gibi farklı açılardan ele alınıp puanlanır ve aralarından en uygunu seçilir. Yani alternatif fizibilite, hangi çözüm yolunun daha iyi, daha "olur" olduğunun belirlenmesidir.

### 5.5 Fizibilite raporu ve analize geçiş

Fizibilite dokümantasyonu için bir kontrol listesi hazırlanabilir: projenin amacı, alanı ve hedefleri, şu anki durum, önerilen çözüm, kullanılacak ekipman ve veri tabanları; bunlardan sonra maliyetler ve iş listesi. Raporun son kısımları takvim ve sonraki adımdır: bir sonraki aşamaya (analiz) geçilip geçilmeyeceği ya da projenin iptal edilmesi önerilir. Önerilen proje bu noktada gözden geçirilir; onay alırsa planlama aşamasından analiz aşamasına geçilir (ekrandan, 00:50:00).

## 6. Analiz ve tasarımın önemi: salıncak örneği

Aradan sonra hoca, yazılım dünyasında klasikleşmiş salıncak karikatürünü gösterir (ekrandan, 01:05:00). Karelerde müşterinin nasıl anlattığı, proje liderinin nasıl anladığı, analistin nasıl tasarladığı ve programcının nasıl yazdığı ayrı ayrı çizilmiştir; her biri bir öncekinden farklı bir salıncaktır.

Hocanın bu örnekten çıkardığı dersler:

- Programcı, proje yöneticisi ve analist kadar müşterinin de görevi önemlidir. Çevik süreçlerin en önemli özelliği müşterinin de ekibe dahil edilmesidir.
- Müşteri işini iyi açıklamalı, ama ilk başta aşırı ayrıntılı bir açıklama yapmamalıdır. Analist gereken ayrıntıyı yakalayabilmelidir. Basit bir salıncak için çok ayrıntılı ifadeler kullanılırsa müşterinin bambaşka bir şey istediği sanılabilir.
- Proje lideri anlatılanı basitleştirerek kendi bakışıyla anlar; analist de bunu proje yöneticisinin anlattığından çok farklı tasarlayabilir. Tasarımı yanlış algılayan programcı da kodu çok farklı yazabilir.
- Bu yüzden her geçişte "doğru anladın mı, doğru anlattın mı?" kontrolü olmalıdır.
- Dokümantasyon yoksa sonradan bakıldığında hiçbir şey anlaşılmaz. Analiz, tasarım ve kodlama aşamalarında tarafların birbiriyle iletişimi çok önemlidir. Farklı süreç modelleri bu iletişimi sağlamak için geliştirilmiştir.

## 7. Bilgi sistemi geliştirme süreci ve süreç modelleri

### 7.1 Bilgi sistemi geliştirme süreci

Hoca ikinci olarak dersin kendi Türkçe slaytına geçer. Sistemin geliştirilmesi için izlenen süreç ve uyulan metodoloji şu tabloda özetlenir (ekrandan, 01:10:00):

| Adım | İşlem | Çıktılar |
|---|---|---|
| Problemin tanımı | Problemi ortaya koymak | İhtiyaçlar belirlenir |
| Fizibilite çalışması | Projenin kapsamı ve hedefleri ortaya konarak olabilirliğini belirlemek | Fizibilite çalışması raporu |
| Analiz | Problemin çözümlerini ortaya koymak | Çözümün lojik modeli |
| Genel tasarım | Sistemin nasıl gerçekleştirileceğini belirleme | Sistemin maliyeti ve üst düzey dizaynı |
| Ayrıntılı tasarım | Genel tasarımda belirlenen sisteme ait alt sistemlerin tanımlanması | Sistemin özellikleri ve ayrıntılı tasarım |
| Gerçekleştirme | Programı yazma, yükleme ve test | Çalışan sistem ve dokümantasyon |
| Bakım | Sistemin bakımını yaparak desteklemek | Çalışan sistem |

Bu adımlar yalnız doğrusal (şelale) süreç modelinde ardışık yürür. Diğer modellerin hepsinde de analiz, tasarım, gerçekleştirme ve test vardır, ama sıralamaları ve işleyişleri farklıdır. Bu farklı düzenlemelere **süreç modelleri** denir; ayrıntısı yazılım mühendisliği dersinde görülür.

Slayttaki süreç modelleri listesi:

- Klasik süreç (şelale, waterfall)
- Model oluşturma (prototip model)
- RAD modeli
- Evrimsel süreçler: artımlı model, spiral model, aykırı programlama (XP)

Hoca bugün yazılım geliştirme süreçlerini iki gruba ayırır: ilk örneği şelale olan **klasik süreçler** (şelale, prototip, RAD, artımlı, spiral) ve **çevik (agile) süreçler**. XP ile çevik süreçlere geçilir.

### 7.2 Şelale (waterfall) modeli

Analiz, tasarım, kodlama, test ve bakım aşamaları sırayla yürür; biri bitince diğeri başlar ve her biri bir sonrakine bilgi akışı gönderir. Her aşamanın sonunda bir kontrol yapılır. Her aşamanın bittiği nokta, bilgi sistemi geliştirme sürecinin bir **kilometre taşıdır (milestone)**; bu kavram Gantt diyagramı konusunda da geçmişti.

### 7.3 Model oluşturma (prototip model)

Adımlar: gereksinimlerin belirlenmesi, taslak tasarım, model oluşturma ve yazılımın üretimi. Gereksinimlerin alınması ve taslak tasarımın bir model üzerinde denenmesi bir çevrim oluşturur; bu çevrim prototiptir. Klasik süreçte müşteriye yazılımın nasıl çalışacağı gösterilemez; prototip model bunu sağlamak için geliştirilmiştir. Gereksinimler prototip üzerinden netleştirilir, asıl yazılım üretimi daha sonra daha iyi araçlarla yapılır.

### 7.4 RAD (Rapid Application Development) modeli

Slayttaki maddeler (ekrandan, 01:15:00):

- **Bileşen tabanlı.**
- **İş modelleme:** iş sürecinde hangi bilgiyi kim üretiyor? Üretilen bilgi nereye gidiyor ve kim tarafından işleniyor?
- **Veri modelleme:** veri kaynakları arasındaki iletişim (bilgi akışı) nasıl?
- **Süreç modelleme:** veri kaynaklarının ve veri akışı gerektiren işlemlerin arasında tanımlanması.
- **Uygulama üretimi:** 4. kuşak teknik modüllerinin yeniden kullanımı (reuse), yazılım otomatik araçlarının kullanılması.
- **Test etme:** RAD yeniden kullanımı desteklediği için pek çok modül zaten test edilmiştir. Test süresi kısalır; yalnız yeni modüller test edilir ve test sürecinin önemli kısmı arabirim testlerine ayrılır.

> **Hocanın vurgusu:** RAD modelinin bir koşulu vardır: yazılım evi birden fazla ekip kurabilecek zenginlikte olmalı, hızlı geliştirme gerekmeli ve geliştirilecek sistem alt modüllere ayrılabilmelidir. Her modülü bir ekip yapar ve sonunda modüller birleştirilir.

### 7.5 Evrimsel süreçler: artımlı ve spiral model

Evrimsel süreçlerde prototipten sürüme doğru bir evrim vardır. Spiral modelde her turda şu dilimler yer alır:

- Müşteriyle iletişim (müşterinin ne istediğinin anlaşılması)
- Planlama
- Risk analizi
- Tasarım ve geliştirme
- Yapım (gerçekleştirme)
- Müşterinin test etmesi ve değerlendirmesi

Model, şekli nedeniyle spiral adını alır ve kademe kademe ilerler. İçteki turda kavram geliştirilir (prototip), sonraki turda yeni ürün geliştirilip kullanıma sunulur, ardından ürün zenginleştirme (eklemeler) ve bakım turları gelir; her turda aynı dilimler tekrarlanır.

### 7.6 Aykırı programlama (XP, Extreme Programming)

XP'nin ilkeleri hocanın anlatımıyla şöyledir:

- Ekip içinde daha fazla iletişim.
- Müşteriyle daha fazla iletişim; müşterinin de ekip içinde yer alması.
- Basitlik ilkesi (salıncak örneğindeki aşırı ayrıntılı anlatımın yanlış anlaşılmasına karşı).
- Hızlı değerlendirme: geliştirme, uygulama ve işi parçalara bölme aşamalarında mümkün olduğunca hızlı üretim; yazılım için bu, kodun daha hızlı geliştirilmesi demektir.

Hoca bu bölümün, bilgi sistemi geliştirme aşamalarının farklı dizilişlerle ve farklı çalışma ekipleriyle nasıl süreç modellerine dönüştüğünü göstermek için yapılan bir tekrar olduğunu belirtir.

## 8. Sistem analizi aşaması

### 8.1 Tanım ve amaç

Sistem analizi aşamasına yazılım mühendisliğinde **gereksinim analizi (requirement analysis)** denir. Sistem analizi, ana sistem öğelerinin ve işlevlerinin ele alınarak ayrıntılı tanımlanmasıdır; üzerinde program yazılacak sistemin ne olduğunun anlaşılmasıdır. Bu aşamada:

- Hedefler ayrıntılandırılır, müşteri ihtiyaçları belirlenir.
- Fizibilite raporları dikkatlice gözden geçirilir.
- Konuyla ilgili teknik terimler incelenir.
- Proje grubu içindeki görev dağılımı yeniden gözden geçirilir.
- Planın takibi için bilgi sistemi geliştirme planı elde tutulur ve denetlenir.

### 8.2 Var olan sistemin incelenmesi

Ders kitabındaki ilgili sayfa (ekrandan, 01:25:00): sistem analizinin başarıya ulaşması için sistemi çok iyi anlamak gerekir; analist uzman bir araştırmacı gibi davranmalıdır. Sistemin nasıl çalıştığını ve çalışma maliyetini anlamak sistem analizinin en önemli bölümüdür. Analist var olan sisteme hakim olmalı ve şu konularda bilgi sahibi olmalıdır:

- Var olan bilgi kaynakları
- Var olan sistemde kullanılan donanım ve yazılım
- İşlemlerde kullanılan bilgi
- İç ve dış bilginin birbirini nasıl etkilediği
- İşlenecek olan bilginin miktarı
- Sistem döngüsü ve süresi

Hoca, bugün hemen her işte bilgisayar kullanıldığı için var olan sistemin altyapısının eskiyip kullanılamaz hâle gelmiş olabileceğini, bu yüzden donanım ve yazılımın incelenmesi gerektiğini söyler.

**Hastane örneği.** Bir hastane sizden yeni bir bilgi sistemi istesin. Sorulacak sorular:

- Bu hastanede daha önce bilgisayar kullanılıyor muydu? Hangi işler için, hangi seviyede? Hangi donanım ve yazılım kullanılıyordu?
- İşlemlerde kullanılan bilgi nedir; hastanın hangi bilgileri tutuluyor?
- Hastane içi ve hastane dışı bilgiler nelerdir, birbirini nasıl etkiler? Örneğin hastayla ilgili hangi bilgiler Sağlık Bakanlığı'na gönderiliyor?
- İşlenecek bilginin miktarı nedir? Poliklinik hizmetlerinde hastanın saklanması gereken minimum bilgiler nelerdir, bunlar en fazla kaç karakterdir? Günde, haftada kaç hasta geliyor? Buna göre ne büyüklükte bir veri tabanı gerekir ve bunu yönetmek için hangi tür veri tabanı yönetim sistemi uygundur?
- Güncel bilgi sistemde ne kadar süre saklanmalı? Arşivlenen bilgiler nerede kullanılıyor?
- Hangi raporlar, hangi formatta üretiliyor? Sistem personeli var mı? Bunların maliyeti yaklaşık hesaplanabilir mi?

> **Hocanın vurgusu:** Hastayla ilgili hangi bilgilerin sürekli saklanacağını düşünürken aslında veri tabanı yapısını aklınızdan geçiriyorsunuz; bilgi miktarından veri tabanı büyüklüğünü ve uygun yönetim sistemini çıkaracak hesapları yapabilmeniz gerekiyor.

### 8.3 Analizde yöntem

Analizde diyagramlarla çalışılıp toplantılarda müşteriye bu diyagramlar üzerinden bilgi verilebilir ya da müşteriden bilgi alınabilir; ya da bir prototip oluşturulup onun üzerinden tartışılabilir. Genel bilgi görüşmelerle (interview) toplanır ve notlar alınır; ayrıntılar için prototip üzerinden çalışılabilir.

Kitaptaki analiz akış şeması hocanın anlatımıyla şöyledir:

```text
Ana sistemin yazılım öğelerini incele
  -> Kaynaklar, yapılabilirlik ve zaman tespiti
  -> İdari inceleme (gözden geçirme) ve yazılım planı
  -> Gereksinimler biliniyor mu?
       Hayır -> Prototip oluştur -> Müşteriyle görüş -> Değerlendir -> (döngü)
       Evet  -> Yazılım gereksinimleri raporu
  -> Gereksinimlerin incelenmesi -> Tasarıma geçiş
```

<!-- BELİRSİZ: akış şemasının kendisi karelerde görünmüyor; adımlar altyazıdaki anlatımdan kuruldu. -->

Gereksinimler anlaşılana kadar bir model oluşturulup müşteriye sorulur; bu döngü sonunda yazılım gereksinimleri rapor hâline getirilir. Organizasyonda küçük değişiklikler isteniyorsa bunlar da bu aşamada ele alınır.

## 9. Bilgi toplama: görüşme ve anket

### 9.1 Görüşme (interview)

Bilgi toplamanın ilk yolu kişisel görüşmedir: bireylerin karşılıklı görüşmesi. Görüşmeye giderken:

- Amaçlar saptanır.
- Gereken veriyi elde etmek için kiminle görüşüleceği belirlenir. Örneğin bir muhasebe uygulamasında birimde birçok kişi çalışır; süreçte ilk ele alınacak işi kim yapıyor, onunla ya da o işi daha iyi anlatabilecek iş analistiyle görüşülür.
- Görüşmenin zamanı ve yeri tespit edilir.
- Sorular ve soru tipleri belirlenir.

Kullanıcıdan bilgi, görüşme planlanarak ya da anket yapılarak alınabilir.

### 9.2 Yapılandırılmış ve yapılandırılmamış sorular

- **Yapılandırılmış sorular:** önceden düşünülüp bir hedef ortaya konarak o hedefe ulaşmak için hazırlanan sorular. Değerlendirilmesi kolaydır ve daha az zaman alır.
- **Yapılandırılmamış sorular:** önceden hazırlanmayan, o anda işi yapan kişinin cevaplarına göre akla gelen, kendiliğinden sorulan sorular.

Hoca bu ayrımın ankette açık uçlu ve kapalı uçlu sorular ayrımına benzediğini, ama yalnız ona indirgenmemesi gerektiğini söyler: amaç ilk başta kişiye yaptığı işi anlattırmaktır.

<!-- BELİRSİZ: altyazıda bir yerde yapılandırılmamış sorular için "önceden hazırlanan sorular" deniyor; bağlamdan bunun konuşma hatası olduğu ve kastedilenin "önceden hazırlanmayan" olduğu anlaşılıyor. -->

### 9.3 Açık uçlu ve kapalı uçlu sorular

Ankette iki tür soru vardır. Açık uçlu sorularda cevaplayıcı kendi ifadeleriyle cevap verir. Kapalı uçlu sorularda ise sorular ve verilecek cevaplar önceden hazırlanıp gruplanmıştır. Hoca bunu sınavlardaki şıklı sorular ile klasik (yazılı cevaplı) sorulara benzetir.

**Açık uçlu soruların özellikleri:**

- Cevaplayıcılara önceden hazırlanmış seçenekler yerine kendi görüşlerini yazma imkânı verir; daha yaratıcı cevaplar sağlar.
- Anketlerde çok fazla kullanılmamalıdır: cevapları sınıflamak, gruplamak zordur; sınır konmazsa boş bırakılabilir.
- Kapalı uçlu soruları destekleyecek ve ayrıntılandıracak şekilde birkaç tane olmalıdır.

**Kapalı uçlu soruların avantajları** (ekrandan, 01:35:00):

- Cevaplayıcılar bir rakamı ya da seçeneği işaretlemeyi bir paragraf yazmaktan çok daha hızlı ve kolay bulur; değerlendirilmesi de hızlıdır.
- Kodlanmaları ve bilgisayara veri girişleri sorunsuzdur.
- Cevap olasılıklarını anketin amacıyla ilgili seçeneklerle sınırlarlar.
- Herkese aynı bakış açısını vererek cevapların yorumlanmasını daha güvenilir kılarlar.
- Cevaplayıcının hafızasına yardımcı olurlar. Örnek: "Son bir yıl içinde şirketin düzenlediği hangi eğitimlere katıldınız?" sorusu kapalı uçlu verilirse eğitim programlarının listesi cevaplayıcıya unuttuğu bilgileri hatırlatır.

**Kapalı uçlu soruların dezavantajı:** cevaplayıcı, gerçek duygusunu yansıtmasa bile seçeneklerden birini işaretleyebilir. Ayrıca kişilerin düşünceleri hakkında çok fazla derinlik katmaz, daha az ayrıntı verir.

Karşılaştırma:

| Özellik | Açık uçlu | Kapalı uçlu |
|---|---|---|
| Hazırlama | Kolay | Zor |
| Analiz | Zor | Kolay |
| Derinlik | Geniş perspektifte derinlik sağlar | Az derinlik, az ayrıntı |
| Tamamlama süresi | Daha uzun | Daha hızlı |

### 9.4 Görüşmenin planlanması

Görüşmeye giderken soru sıralaması yapılır ve sorular planlanır: örneğin açık uçlu sorularla başlanır, kapalı uçlu sorularla devam edilir ve sonda yine bir iki açık uçlu soru sorulur. Sıra müşterinin yapısına göre belirlenir.

> **Hocanın vurgusu:** Analizin en önemli tarafı bilgi toplamadır: doğru bilgiyi doğru yollarla toplamak.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:26:26): Ekonomik fizibilite nedir?

> **Cevap (derste verildi):** Bilgi sisteminin maliyeti (gider) ile sistemi kullanmanın sağlayacağı faydanın (gelir, kazanç) paraya dökülerek karşılaştırılmasıdır; yani maliyet-fayda analizidir. Geliştirme ve işletim maliyetleri, görünür ve görünmeyen faydalar, NPV, geri ödeme süresi ve ROI bu kapsamda incelenir.

**Soru 2** (derste sözlü, 00:28:53): Zaman fizibilitesinde hangi zaman dilimlerinde hangi işlerin yapılacağını belirlemek için hangi diyagramlar kullanılır?

> **Cevap (derste verildi):** Gantt diyagramı ve aktiviteler arasındaki ilişkiyi gösteren PERT diyagramı.

**Soru 3** (derste sözlü, 00:29:55): Alternatif fizibilite nedir?

> **Cevap (derste verildi):** Bir problemin birden çok çözüm önerisi listelenir; her biri teknik, ekonomik, sosyal ve zaman fizibilitesi açısından değerlendirilip puanlanır ve en uygun (en "olur") çözüm yolu seçilir.

**Soru 4** (ekrandan, 00:45:00): %6 iskonto oranıyla bir yıl sonra alınacak 100 $'ın bugünkü değeri nedir?

> **Cevap (slaytta verildi):** $100/1{,}06 \approx 94{,}34$ $. (python ile doğrulandı)

## Dersin Toparlaması

Bu derste önce sistem analizi, sistem tasarımı ve sistem analisti kavramları, sistem düşüncesi, bilgi sistemi türleri ve analistin teknik, işletmecilik ve insan ilişkileri yetenekleri tekrar edildi. Proje kavramı ve SDLC'nin beş aşaması (planlama, analiz, tasarım, gerçekleştirme, destek) hatırlatıldı; ekonomik, zaman ve alternatif fizibilite ile NPV, geri ödeme süresi ve ROI terimleri yeniden ele alındı. Salıncak örneği üzerinden taraflar arası iletişimin ve dokümantasyonun önemi gösterildi; ardından bilgi sistemi geliştirme sürecinin adımları ve şelale, prototip, RAD, spiral ve XP süreç modelleri özetlendi.

Dersin yeni kısmı analiz aşamasıdır: var olan sistemin (bilgi kaynakları, donanım/yazılım, bilgi miktarı, raporlar) incelenmesi ve bilgi toplama yöntemlerinden görüşme ile anket. Yapılandırılmış/yapılandırılmamış ve açık/kapalı uçlu sorular karşılaştırıldı. Bir sonraki derste toplanan bilgilerin nasıl modelleneceğine geçilecektir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
