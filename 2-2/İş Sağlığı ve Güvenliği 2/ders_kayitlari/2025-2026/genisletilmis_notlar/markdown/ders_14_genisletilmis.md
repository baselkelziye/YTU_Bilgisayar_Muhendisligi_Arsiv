# Ders 14 Genişletilmiş Notu: Makinelerin Elektrik Donanımı ve Güvenli Kullanımı (IEC 60204-1)

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Son Modül: Makinelerin Elektrik Donanımı
- 2. Güç Kaynağı, Besleme ve Ana Şalter
- 3. Elektrik Çarpılmasına Karşı Korunma
- 4. Gerilim, Akım, Tasarım ve Montaj
- 5. Koruma Cihazları
- 6. Elektrikle Çalışan Makinelerin Güvenli Kullanımı
- 7. Periyodik Kontroller, Bakım ve Arıza Tespiti
- 8. Sık Yapılan Hatalar ve Önlemleri
- Örnek Sorular

## 1. Son Modül: Makinelerin Elektrik Donanımı

Bu ders dönemin son dersiydi. Önceki derslerde İş Sağlığı ve Güvenliği Genel Müdürlüğünün yayımladığı makine emniyeti (makine risk değerlendirmesi) eğitim modülleri işlenmişti; bu derste beşinci ve son modül anlatıldı. Doküman, Genel Müdürlük logolu bir PDF olarak ekranda gösterildi (ekrandan, 00:15:00).

Modülün dayandığı standart, makinelerin elektrik donanımına ilişkin IEC 60204-1 standardıdır (ekrandan, 00:25:00). Hoca standardın temel amacını, makinelerin elektrikli donanımının güvenli tasarlanması, güvenli kullanılması ve bakımının doğru yapılması olarak özetledi. Standart; sabit (taşınmaz) makinelerin elektrikli ekipmanına, programlanabilir elektronik ekipmana ve makineye ait elektrikli ekipmanın beslemesine, beslemenin bağlandığı noktadan itibaren uygulanır. Kısacası makinelerin güvenliğini artırmak için tasarlanmış bir standarttır.

> **Ders sonrası not:** Altyazıda standardın adı "6204", "N6204", "MN60-204", "VEC 6204" gibi bozuk biçimlerde geçiyor. Karede doğru adı IEC 60204-1 olarak görülüyor (ekrandan, 00:25:00). Avrupa ve Türk standardı karşılığı büyük olasılıkla EN 60204-1 / TS EN 60204-1'dir.

## 2. Güç Kaynağı, Besleme ve Ana Şalter

### 2.1 Güç kaynağı ve besleme

Makinelerin ana enerji beslemesi tek bir kaynaktan yapılır. Elektronik ekipmanların beslenmesi gibi nedenlerle farklı voltaj seviyelerine enerji ihtiyacı duyulursa, bu farklı voltaj seviyeleri ana enerji kaynağından türetilmelidir. Enerji beslemesinin yapıldığı kabloların doğrudan ana şaltere bağlanması önerilir (ekrandan, 00:15:00).

Hoca bu noktada ana şalter (sigorta) bölümünde bir de kaçak akım rölesi bulunması gerektiğini söyledi ve ikisinin görevini ayırdı.

> **Hocanın vurgusu:** Kaçak akım rölesi insanı, sigorta ise makineyi (cihazı) korur. Bunu unutmayın.

### 2.2 Ana şalter

Makinelerin enerjisini kesmek için kullanılan ana şalterler kolay erişilebilecek bir yere monte edilmelidir. Önerilen montaj yüksekliği 60 cm ile 170 cm arasındadır (ekrandan, 00:15:00). Slaytta, asma kilitle kilitlenebilen kırmızı-sarı döner kollu bir ana şalter fotoğrafı yer alıyordu.

### 2.3 Ana şalter kapatıldığında enerjili kalması gerekebilen kısımlar

Ana şalter kapatıldığında bile bazı devrelerin enerjili kalması gerekebilir. Slayttaki liste şöyledir (ekrandan, 00:15:00):

- Bakım onarım çalışmalarında kontrol paneli ve makine aydınlatması için kullanılan devreler.
- Bakım onarım çalışmaları için kullanılan araç gereçleri enerjilendirmek için kullanılan fiş-priz devreleri.
- Otomatik şalterlerde kullanılan düşük gerilim bobinlerinin besleme devreleri.
- Operasyon amacıyla enerjili bırakılması gereken ısıtıcılar ve sıcaklık kontrollü ölçüm devreleri. <!-- BELİRSİZ: bu maddenin devamı ve listenin kalanı karede kesik -->

Hoca anlatımda bunlara kilitleme (koruma) amaçlı kullanılan kontrol devrelerini de ekledi: ana şalter kapatılsa bile bu devrelerin açık kalması ve kontrol edilebilir olması gerekir.

### 2.4 Enerji uyarıcısı ve kontrol kalemi benzetmesi

Ana şalter kapatıldığında enerjili kalan devreler için, devrede hâlâ enerji bulunduğunu belirten bir uyarıcı olmalıdır. Hoca bunu kontrol kalemiyle açıkladı. Kontrol kaleminin genel mantığı, bir noktada elektrik olup olmadığını tespit etmektir. Makinedeki uyarıcı da aynı işi görür.

Burada önemli olan, elektrik yokken de bir şeyin yanmasıdır. Gösterge yalnız elektrik varken yanarsa, hiçbir şey yanmadığında bunun elektriğin olmamasından mı yoksa göstergenin bozulmasından mı kaynaklandığı anlaşılamaz. Bu yüzden devrede elektrik varsa kırmızı, yoksa yeşil yanan bir uyarıcı tercih edilmelidir.

> **Hocanın vurgusu:** Elektrik yokken hiçbir şeyin yanmaması yanıltıcıdır; gösterge her durumda bir renk göstermelidir.

## 3. Elektrik Çarpılmasına Karşı Korunma

### 3.1 Çarpılma türleri

Elektrik çarpılmaları üç gruba ayrılır:

- Doğrudan temasla oluşan çarpılmalar.
- Yalıtım hatası sonucu enerji altında kalan iletken kısımlara temasla oluşan çarpılmalar.
- Artık voltaj nedeniyle oluşan çarpılmalar.

> **Ek bilgi (derste anlatılmadı):** Birinci tür literatürde "doğrudan temas", ikinci tür "dolaylı temas" olarak da anılır: normalde gerilimsiz olan bir metal gövde yalıtım bozulunca gerilim altında kalır. Artık voltaj ise büyük olasılıkla enerji kesildikten sonra kondansatör gibi elemanlarda bir süre kalan gerilimi anlatır.

### 3.2 Elektrik akımının insan vücuduna etkileri

Hoca akım arttıkça vücutta görülen etkileri sıraladı. Hissedilme sınırının altındaki küçük akımlarda elde gıdıklanma hissedilir. Daha yüksek akımlarda kas kontrolü kaybolur ve kas kasılması akım kesilene kadar devam eder. Akım daha da artınca kalp durması ve bilinç kaybı görülür ve sonuç ölüme kadar gidebilir.

<!-- BELİRSİZ: akım eşik değerleri altyazıda "1 milyar amper altı" ve "2 amper yukarısı" diye bozuk geçiyor; ilgili an için kare yok. Birincisi büyük olasılıkla 1 mA (miliamper). -->

> **Ders sonrası not:** Altyazıdaki "1 milyar amper" ifadesi bir Whisper bozmasıdır; hissedilme sınırı için verilen değer büyük olasılıkla 1 mA civarıdır. İkinci eşik ("2 amper") de büyük olasılıkla miliamper mertebesinde bir değerdir; amper mertebesindeki akımlar bu sınıflandırmanın çok üstündedir.

## 4. Gerilim, Akım, Tasarım ve Montaj

### 4.1 Gerilim ve akım gereksinimleri

Gerilim seçiminde cihazların nominal gerilim değerleri standarda uygun olarak belirlenmelidir. Hoca burada hangi standardın makine emniyetiyle ilgili olduğunu sordu ve cevabı hatırlattı: 60204 kodlu standart.

Kablolar ve diğer bileşenler, makinenin çalışması sırasında geçireceği akıma uygun seçilmelidir; aksi halde aşırı ısınma ve güvenlik riskleri ortaya çıkabilir. Güç kaynağı, aşırı akım koruması, topraklama ve sıfırlama ekipmanların elektriksel güvenliğini sağlamak için kritik öneme sahiptir. Hoca topraklama ile sıfırlamanın benzer olduğunu ama tam olarak aynı şey olmadığını belirtti. Topraklama hatları, elektriksel arıza sırasında kullanıcıları korur ve cihazın güvenli çalışmasını sağlar.

> **Ek bilgi (derste anlatılmadı):** Topraklamada cihaz gövdesi ayrı bir koruma iletkeniyle toprağa bağlanır. Sıfırlamada ise gövde şebekenin nötr iletkenine bağlanır, böylece gövdeye kaçak olduğunda kısa devre akımı oluşup sigortanın atması sağlanır. İkisi de dolaylı temasa karşı korumayı amaçlar ama bağlantı biçimleri farklıdır.

### 4.2 Tasarım ve montaj: kablo seçimi ve renk kodları

Tasarım ve montaj kısmında kablo seçimi, kablo yönlendirmesi, kablo renk kodları ve etiketleme ele alındı. Hoca renk kodlarını slayttan okudu; altyazıdan anlaşılabilenler şunlardır:

- Düz siyah kablo: AC ve DC güç devreleri.
- Bir renk doğru akım (DC) devrelerini ifade eder. <!-- BELİRSİZ: rengin adı altyazıda yok -->
- Turuncu: ana şalter kapatıldığında enerjili kalan devreler.
- Çizgili (şeritli) kablolar. <!-- BELİRSİZ: anlamı altyazıda yok; hoca kontrol edip söyleyeceğini belirtti -->
- Nötr iletken için ayrı bir renk kullanılır.
- Üç faz besleme için kullanılan çok damarlı kablolarda L1, L2 ve L3 için ayrı renkler kullanılır; L3 gridir. <!-- BELİRSİZ: L1 ve L2 renkleri altyazıda bozuk ("L1K ve L2CR"); bu an için kare yok -->

> **Ek bilgi (derste anlatılmadı):** IEC 60204-1'in önerdiği iletken renkleri büyük olasılıkla şöyledir: siyah AC ve DC güç devreleri, kırmızı AC kumanda devreleri, mavi DC kumanda devreleri, turuncu ana şalter kapalıyken dış kaynaktan beslenmeye devam eden kilitleme devreleri, yeşil-sarı (şeritli) koruma iletkeni, açık mavi nötr. Üç fazlı beslemede IEC 60445'e göre L1 kahverengi, L2 siyah, L3 gridir.

## 5. Koruma Cihazları

Slayttaki koruma cihazları şunlardır (ekrandan, 00:20:00):

- Koruma röleleri: kısa devre ve aşırı akım durumlarını algılar ve sistemin güvenliğini sağlar.
- Güvenlik röleleri: acil durumlarda makinenin güvenli bir şekilde durmasını sağlar ve operatörlerin güvenliğini artırır.

Topraklama konusu da bu bölümde kısaca hatırlatıldı.

## 6. Elektrikle Çalışan Makinelerin Güvenli Kullanımı

Bu bölüm dokümanın 4. başlığıdır: "Elektrikle Çalışan Makinelerin Güvenli Kullanımı" (ekrandan, 00:20:00).

### 6.1 Eğitim ve bilgilendirme

Kullanıcı eğitimi üç parçadan oluşur (ekrandan, 00:20:00):

- Temel eğitim: operatörler iş sağlığı ve güvenliği, makinelerin işleyişi, güvenlik özellikleri ve acil durum prosedürleri hakkında eğitim almalıdır. Eğitim, potansiyel risklerin anlaşılmasını ve güvenli kullanımın sağlanmasını destekler.
- Güvenlik talimatları: kullanım kılavuzları ve güvenlik talimatları operatörlere makinelerin güvenli kullanımı hakkında bilgi sağlar; kılavuzların anlaşılır ve erişilebilir olması önemlidir.
- Kullanım kılavuzları: kılavuzlar makinenin kurulumu, çalıştırılması, bakımı ve güvenlik talimatlarını içermeli ve kullanıcıların makineyi doğru kullanmasını sağlamalıdır.

Hoca, temel eğitimin amacının kişiyi bilgilendirmek ve güvenli bir çalışma ortamında bulunduğunu anlamasını sağlamak olduğunu söyledi. Eğitimin ardından kişiye bir form verilip eğitimi tamamladığı belgelenebilir ve ancak bundan sonra çalışmaya başlaması sağlanabilir.

> **Hocanın vurgusu:** Prosedür kısmı işin en önemli kısmıdır. Eğitim ve bilgilendirme yapılsa da talimatların karşı tarafa açık ve net aktarılması gerekir; karşı tarafın anlamadığı hiçbir şey tam anlamıyla yapılmış sayılmaz.

### 6.2 Güvenlik prosedürleri

Slayttaki güvenlik prosedürleri (ekrandan, 00:20:00):

- Acil durdurma butonları: tehlikeli durumlarda makinenin hızlı bir şekilde durdurulmasını sağlar; kolayca erişilebilir bir konumda bulunmalıdır.
- Acil durum prosedürleri: operatörlerin hızlı ve etkili yanıt vermesini sağlar; düzenli olarak gözden geçirilmeli ve tatbik edilmelidir. Acil durum planı hazırlanmalı, ekipleri belirlenmeli ve çalışanların görüş seviyesine uygun yükseklikte ve görünür şekilde asılmalıdır.

### 6.3 Çalışma sırasında güvenlik

- Kişisel koruyucu donanım: operatörler makine çalışırken uygun kişisel koruyucu donanım (KKD) kullanmalıdır; KKD iş kazalarını önler.
- Erişim kontrolü: makineye yalnızca yetkili kişilerin erişimine izin verilmelidir; güvenlik bariyerleri ve kontroller operatörlerin tehlikeli bölgelere erişimini engeller.
- Elektrik çalışmaları için çalışma izin formu: slayttaki tanıma göre çalışma alanının düzenli ve temiz bırakılması, sökülmüş parçaların ve ekipmanın eski haline getirilmesi gibi konuları kapsar (ekrandan, 00:20:00). <!-- BELİRSİZ: maddenin devamı karede kesik -->

Hoca çalışma izin formunun neden gerektiğini bir senaryoyla anlattı. Bir makinenin içinde bakım yapılacağı için elektrik kesilmiştir. Erişim kontrolü yalnız yetkili kişilerin girmesini sağlar; ama yetkili bir kişi bile bakımdan haberdar olmayabilir, örneğin e-postalarını kontrol etmemiştir. Makinenin çalışmadığını görüp şalteri açarsa içeride bakım yapan kişi hayatını kaybedebilir.

Bu yüzden çalışma izin formu düzenlenir ve form ile birlikte o işten sorumlu bir süpervizör belirlenir. Çalışma sırasında sigortaya ya da şaltere görsel bir etiket ya da kilit takılır. Böylece başka biri şalteri açamaz ya da orada çalışma olduğunu anlar ve buna göre davranır; içerideki kişi de bakımını rahatça yapabilir.

## 7. Periyodik Kontroller, Bakım ve Arıza Tespiti

### 7.1 Periyodik kontroller

Hoca periyodik kontrollerin işin en önemli noktalarından biri olduğunu söyledi. İş ekipmanlarının bakımı, onarımı ve periyodik kontrolleri; ilgili ulusal ve uluslararası standartlarda belirlenen aralıklarda ve kriterlerde, imalatçı verileri ile tekniğin gerekleri dikkate alınarak yapılır.

Kontrol aralığı ekipmana göre değişir. Özel bir durum belirtilmemişse periyodik kontrol genellikle yılda bir yapılır; bazı ekipmanlarda aralık 10 yıla kadar uzayabilir. Hoca, İş Ekipmanlarının Kullanımında Sağlık ve Güvenlik Şartları Yönetmeliği'nde öngörülen aralıkların genellikle 1 yıldan 10 yıla kadar değiştiğini söyledi. Ufak tefek sorunların da yakalanması için bu kontroller aksatılmamalıdır.

<!-- BELİRSİZ: hoca yönetmeliğin "4. maddesi"nden söz etti; madde numarası kareden doğrulanamadı -->

> **Ek bilgi (derste anlatılmadı):** Söz konusu yönetmelikte periyodik kontrol süreleri ve kriterleri büyük olasılıkla madde metninden çok yönetmeliğin eklerinde (Ek-III) tablo halinde verilir.

Kontrolü gerçekleştiren kişinin EKİPNET kayıt numarasının bulunması gerekir. EKİPNET, bu kontrollerin kayıtlarının tutulduğu uygulamadır ve kayıtların burada yapılması gerekir.

### 7.2 Bakım, temizlik ve onarım

İş ekipmanları ve bileşenlerine yapılan her türlü revizyon, tamir ve benzeri işlemler (bunlardan biri ya da birkaçının birlikte uygulanması) bakım kapsamındadır. Elektriksel ekipmanlar için düzenli bir bakım ve kontrol planı oluşturulmalıdır; bu plan ekipmanların düzenli bakımının yapılmasını sağlar.

### 7.3 Arıza tespiti ve sorun giderme

Elektriksel arızaların doğru tespiti için analiz yöntemleri kullanılır; bu yöntemler sorunun köküne inerek etkili çözüm sunar. Hocaya göre periyodik kontroller, testler, güvenlik önlemleri ve prosedürler belli bir standart ve sistemle yapılırsa arıza olasılığı düşer, olan arızalar da daha kolay tespit edilir.

Sorun giderme ve onarımda yedek parça önemli bir konudur. Makine çok eskidiyse eski malzemeyi bulmak zorlaşır, tedarik de sorun olabilir. Bu yüzden anı kurtaran geçici çözümler yerine, gerekirse makine bir gün kapalı kalsa bile en doğru ve kalıcı çözüm aranmalıdır.

### 7.4 Güvenlik kontrolleri ve testler

Güvenlik kontrollerinde test prosedürleri uygulanır. Bu testlerin temel amacı ekipmanın güvenli çalışıp çalışmadığını belirlemektir. Test sonuçları bir raporla değerlendirilir ve bu rapor gelecekteki kontroller için veri sağlar.

<!-- BELİRSİZ: altyazıda test adı "yıldız testleri" diye geçiyor; hangi test olduğu anlaşılamadı, kare yok -->

## 8. Sık Yapılan Hatalar ve Önlemleri

Dokümanın son bölümünde sık yapılan hatalar, her biri için tehlike ve önleme olarak verildi (ekrandan, 00:25:00):

| Hata | Tehlike | Önleme |
|---|---|---|
| Yanlış kurulum | Elektriksel arızalara ve güvenlik risklerine yol açabilir; kurulum hataları makine performansını etkileyebilir. | Kurulum sırasında standartlara ve talimatlara uyulmalı; eğitimli personelin yaptığı kurulum riskleri azaltır. |
| 6.2 İzinsiz değişiklikler | Elektriksel sistemlerde izinsiz değişiklikler güvenlik sorunlarına yol açabilir ve ekipman performansını etkileyebilir. | Tüm değişiklikler yetkili personel tarafından onaylanmalı ve standartlara uygun olmalı. |
| 6.3 Yetersiz bakım | Bakım eksiklikleri ekipman arızalarına ve güvenlik açıklarına yol açabilir; ekipmanın ömrünü kısaltır, performansını etkiler. | Düzenli bakım ve kontrol programları uygulanmalı, tüm bakım işlemleri dikkatlice yapılmalı. |
| 6.4 Yanlış kullanım | Kullanım talimatlarına uyulmaması iş kazalarına ve güvenlik risklerine yol açabilir; ekipmanın verimliliğini ve güvenliğini azaltır. | Operatörler makineleri kullanım talimatlarına uygun kullanmalı ve güvenlik prosedürlerine uymalı. |

<!-- BELİRSİZ: ilk satırın başlığı (6.1) karede görünmüyor; "yanlış kurulum" adı tehlike metninden çıkarıldı -->

Modülün sonuç paragrafına göre IEC 60204-1 standardı, makinelerin elektrikli ekipmanlarının güvenliğini ve performansını sağlamak için önemli bir kılavuz sunar. Elektrik tasarımı, güvenli kullanım ve bakım konularında standartlara uyum hem iş güvenliğini hem de makine performansını artırır. Eğitim, doğru kurulum, düzenli bakım ve güvenlik prosedürleri makinelerin güvenli ve verimli çalışmasını sağlamak için kritik öneme sahiptir. Periyodik kontrol ve bakımlar, İş Ekipmanlarının Kullanımında Sağlık ve Güvenlik Şartları Yönetmeliği'ne uygun şekilde yetkili kişilerce gerçekleştirilmelidir (ekrandan, 00:25:00).

Hoca modülün genel mesajını, işi zamanında yapmanın önemi olarak özetledi: periyodik kontroller, testler ve güvenlik prosedürleri düzenli yapılırsa arıza ve kaza olasılığı baştan düşürülür.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:15:58): Kontrol kaleminin genel mantığı nedir?

> **Cevap (derste verildi):** Bir noktada elektrik olup olmadığını tespit etmektir. Makinedeki enerji uyarıcıları da aynı mantıkla çalışır; elektrik varken kırmızı, yokken yeşil yanan bir gösterge, hiçbir şeyin yanmamasının "gösterge bozuk" anlamına gelebileceği belirsizliği ortadan kaldırır.

**Soru 2** (derste sözlü, 00:17:44): Makinelerin elektrik donanımı ve makine emniyetiyle ilgili olarak bu modülde hangi standart esas alınıyor?

> **Cevap (derste verildi):** 60204 kodlu standart, yani IEC 60204-1 (ekrandan, 00:25:00).

## Dersin Toparlaması

Bu derste makine emniyeti modüllerinin sonuncusu olan makinelerin elektrik donanımı modülü işlendi. IEC 60204-1 standardı çerçevesinde besleme ve ana şalter kuralları (farklı voltajların ana kaynaktan türetilmesi, 60–170 cm montaj yüksekliği, şalter kapalıyken enerjili kalabilen devreler ve bunların uyarıcıları), elektrik çarpılması türleri ve akımın vücuda etkileri, kablo seçimi ve renk kodları, koruma ve güvenlik röleleri ele alındı. Ardından güvenli kullanım için eğitim, talimat, kılavuz, acil durdurma, KKD, erişim kontrolü ve çalışma izin formu; son olarak periyodik kontroller, EKİPNET kaydı, bakım, arıza tespiti ve sık yapılan dört hata (yanlış kurulum, izinsiz değişiklik, yetersiz bakım, yanlış kullanım) anlatıldı.

Dersin ana fikri, makine güvenliğinin tek seferlik bir önlem değil; doğru tasarım, açık prosedürler ve düzenli kontrolle sürdürülen bir sistem olduğudur. Bu ders aynı zamanda dönemin önceki modüllerini (makine mevzuatı, risk değerlendirmesi, mekanik korumalar ve güvenlik bileşenleri) tamamlayan son halkadır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
