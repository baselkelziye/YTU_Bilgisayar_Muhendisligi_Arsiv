# Ders 3 Genişletilmiş Notu: IT Güvenlik Kontrolleri, Planları ve Prosedürleri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Yönetimsel konular içinde bu dersin yeri
- 2. BT güvenlik yönetimi kontrolleri ve uygulama süreci
- 3. Güvenlik kontrolü kavramı
- 4. Kontrol sınıflandırması: yönetimsel, operasyonel, teknik
- 5. Teknik güvenlik kontrollerinin yapısı
- 6. Kontrol türleri: destekleyici, önleyici, algılama ve kurtarma
- 7. Standartlardaki kontrol listeleri: NIST SP 800-53 ve ISO/IEC 27002
- 8. Kalan risk
- 9. Maliyet-fayda analizi ve yönetimin kararı
- 10. BT güvenlik planı
- 11. Uygulama planı örneği: İnternet yönlendiricisi
- 12. Güvenlik planının uygulanması
- 13. İzleme ve bakım
- 14. Örnek olay: Silver Star Mines uygulama planı
- Dersin Toparlaması

## 1. Yönetimsel konular içinde bu dersin yeri

Dersin bu bölümünde güvenliğin yönetimsel yönü işlenir. Slayttaki ana başlık "Yönetimsel konular"dır ve beş alt başlık içerir (ekrandan, 00:20:00):

- 4.1 BT güvenlik yönetimi ve risk değerlendirmesi (IT Security Management and Risk Assessment)
- 4.2 BT güvenlik kontrolleri, planları ve prosedürleri (IT Security Controls, Plans and Procedures), bu dersin konusu
- 4.3 Fiziksel ve altyapı güvenliği (Physical and Infrastructure Security)
- 4.4 İnsan kaynakları güvenliği (Human Resources Security)
- 4.5 Güvenlik denetimi (Security Auditing)

Önceki derste her varlık için tehditler çıkarılmış, riskler seviyelendirilmiş ve bir risk kaydı oluşturulmuştu. Ancak güvenlik yönetimi bununla bitmez, sürekli bir süreçtir. Bu derste ikinci adıma geçilir: belirlenen risklere karşı kontrollerin planlanması, prosedürlerin belirlenmesi, planın kurulması (implementasyonu) ve sonrasında izlenmesi. Hoca bunu "her şey kâğıt üstünde değil, bir de bunun hayata geçirilmesi var" diye özetledi. Bu çerçevede sırasıyla güvenlik kontrolleri ve önlemleri, BT güvenlik planı, planın kurulumu ve planın 7/24 nasıl izlenip sürekli geliştirileceği anlatılır. Ders, önceki derste kullanılan kurgusal Silver Star Mines (Gümüş Yıldız Madenleri) örneğiyle biter.

## 2. BT güvenlik yönetimi kontrolleri ve uygulama süreci

Slayttaki şekil (Şekil 15.1, BT güvenlik yönetimi kontrolleri ve uygulaması) süreci üç adımda gösterir (ekrandan, 00:25:00):

```text
Adım 1: Riskleri önceliklendir (Prioritize Risks)
        Yönetim risk kaydını gözden geçirir (management review of risk register)
            |
            v
Adım 2: Risklere yanıt ver (Respond to Risks)
        - Risk yanıtını belirle (kabul, kaçınma, azaltma, paylaşma)
        - Önerilen kontrol seçeneklerini değerlendir
        - Kontrolleri seç
        - Uygulama planını geliştir
        - Seçilen kontrolleri uygula
            |
            v
Adım 3: Riskleri izle (Monitor Risks)
```

### 2.1 Adım 1: Riskleri önceliklendirme

Hoca, BT güvenlik yönetiminin maliyet etkin olması gerektiğini yeniden hatırlattı. Her varlığın kurum için bir değeri ve kabul edilebilecek bir risk seviyesi vardır. Bu yüzden riskler önce seviyelendirilip önceliklendirilir.

### 2.2 Adım 2: Risklere yanıt verme

Önce riske karşı nasıl bir yanıt verileceğine karar verilir. Dört seçenek vardır:

- Riski kabul etmek (accept): risk kabul edilebilir düzeydeyse bir önlem alınmaz.
- Riskten kaçınmak (avoid).
- Riskin etkisini azaltmak (mitigate).
- Riski paylaşmak (share).

<!-- BELİRSİZ: 00:23:34 civarında hoca riski kabullenme durumunu açıklarken bir terim söylüyor; altyazıda bozuk ("Riske FK ... risk A'm üstünü ödediğimiz"), terim çıkarılamadı. -->

Karar verildikten sonra oluşturulan yanıt planında önerilen kontrol seçenekleri değerlendirilir. Bu seçeneklerin her birinin farklı bir maliyeti vardır. Hocanın örneğinde bir seçenek sisteme bir güvenlik duvarı (firewall) almak, bir başka seçenek kullanıcıları sistemi daha bilinçli kullanmaları için eğitmektir. Seçenekler listelenip maliyetleriyle değerlendirildikten sonra hangi kontrollerin uygulanacağı seçilir, bir uygulama planı geliştirilir ve seçilen kontroller hayata geçirilir.

### 2.3 Adım 3: Riskleri izleme

Kontroller uygulandıktan sonra iş bitmez. Riskler sürekli izlenir; alınan önlemlere karşı neyin gerçekleşip neyin gerçekleşmediği takip edilir ve plan sürekli değerlendirilip gözden geçirilir. Bu plan, BT yönetiminde kullanılan yöntemlerin genel çerçevesidir.

## 3. Güvenlik kontrolü kavramı

Önceki derste ISO/IEC 27000 serisi verilmişti; bu standartlar güvenlikle ilgili hemen hemen bütün konuları tanımlar. Güvenlik kontrolünün tanımı da bu tür standart dokümanlarından gelir.

Güvenlik kontrolü (security control), güvenlik zafiyetinin oluşmasını ya da kötüye kullanılmasını önlemek veya ortadan kaldırmak, oluşması durumunda zararı en aza indirmek ve doğru aksiyonları belirleyip raporlayabilmek için kullanılan her türlü eylem, cihaz, prosedür ve diğer yöntemdir. Kısaca "kontrol" denir. Bu tanım çok geniş bir kavramı kapsar: bir politika belgesi de, bir güvenlik duvarı da, bir yedekleme prosedürü de birer kontroldür.

> **Ders sonrası not:** Hoca ISO 27000 serisinden "RFC dokümanları" diye söz etti. ISO/IEC 27000 serisi IETF RFC'si değil, ISO/IEC tarafından yayımlanan standartlardır.

## 4. Kontrol sınıflandırması: yönetimsel, operasyonel, teknik

Kontroller üç sınıfa ayrılır. Slayttaki tanımlar şöyledir (ekrandan, 00:30:00):

### 4.1 Yönetimsel kontroller (management controls)

- Güvenlik politikalarına, planlamaya, kılavuzlara ve standartlara odaklanır. Bunlar, kayıp riskini azaltmak ve kurumun misyonunu korumak için operasyonel ve teknik kontrollerin seçimini etkiler.
- Yönetimin ele alması gereken konularla ilgilidir.

Hoca bunu şöyle açıkladı: sistemi güvenli hale getirmek için politikalar uygulanır, planlamalar yapılır, kılavuzlar ve standartlar (örneğin bilgi güvenliği için 27000 serisi) kullanılır. Riski azaltmaya, kurumun misyonunu, itibarını ve sürekliliğini korumaya yönelik oluşturulan her türlü plan, kılavuz ve politika yönetimsel kontrol kapsamındadır.

### 4.2 Operasyonel kontroller (operational controls)

- Güvenlik politikaları ve standartlarının doğru uygulanmasını ve kullanılmasını, güvenlik operasyonlarında tutarlılığı ve tespit edilen operasyonel eksikliklerin düzeltilmesini sağlar.
- Sistemlerden çok kişiler tarafından uygulanan mekanizma ve prosedürlerle ilgilidir.
- Bir sistemin ya da sistemler grubunun güvenliğini iyileştirmek için kullanılır.

Yani yönetimsel düzeyde belirlenen politika ve standartların sahada doğru uygulanmasını sağlayan, güvenliği gerçekleştiren kişilerle ilgili her türlü mekanizma ve prosedür operasyonel kontroldür.

### 4.3 Teknik kontroller (technical controls)

- Sistemlerdeki donanım ve yazılım güvenlik yeteneklerinin doğru kullanımını içerir.
- Basitten karmaşığa uzanan, kritik ve hassas veriyi, bilgiyi ve BT sistem işlevlerini korumak için birlikte çalışan önlemlerdir.

## 5. Teknik güvenlik kontrollerinin yapısı

<!-- BELİRSİZ: Bu bölümde anlatılan şeklin karesi yok (00:30:41-00:34:05). Şeklin yerleşimi ve kutu adları altyazıdan kurulmuştur; kesin adlar doğrulanamadı. -->

Hoca teknik güvenlik kontrollerini katmanlı bir şekil üzerinden anlattı. Şekilde kontroller belli amaçlara göre renklendirilmiştir. Sistemin bir tarafında kaynaklar, yani korunacak varlıklar bulunur; diğer tarafında bu varlıkları kullanan kullanıcılar ya da süreçler bulunur. İletişim halindeki cihazlar da varlıklara erişiyor olabilir. Kullanıcı ile kaynak arasındaki yol üzerinde şu kontroller yer alır:

- Erişim kontrolünün uygulanması: kullanıcının kaynağa erişimini denetler.
- Sızma tespiti: saldırgan erişim kontrolü mekanizmasını aşarak sisteme sızabilir; bunu tespit etmek için ayrı bir mekanizma gerekir.
- Denetim (audit): sürekli kayıt (log) tutulur.
- Bütünlüğün doğrulanması.
- Saldırı durumunda güvenlik ihlalinin algılanması ve sistemin eski haline döndürülmesi (kurtarma).
- Korumalı iletişim: iletişim güvenli bir kanal üzerinden yapılır. Amaç bilginin sızmasını (ifşa), bilginin değiştirilmesini, bilginin başka bir bilgiyle yer değiştirmesini ve aynı bilginin birden fazla kez tekrar gönderilerek sistemin manipüle edilmesini önlemektir.
- Kimliklendirme ve kimlik doğrulama (identification and authentication).

Bu kontrollerin altında onları destekleyen temel yetenekler bulunur:

- Bilginin bütünlüğü ve gizliliği için kriptografik şifreleme ve şifrelemede kullanılan anahtarların yönetimi.
- Güvenlik yönetimi (security administration).
- Sistemin korunması: süreçlerin birbirinden ayrılması ve yalıtılması gibi yöntemler.

Hoca bu şekli, teknik güvenlik kontrolü süreçlerini önleme, algılama-kurtarma ve destek olarak seviyelendiren ve katmanlandıran iyi bir özet olarak niteledi.

> **Ek bilgi (derste anlatılmadı):** Bu şekil büyük olasılıkla NIST SP 800-30 kaynaklı "teknik güvenlik kontrolleri" şeklidir. O şekilde kontroller üç grupta toplanır: destekleyici (kimliklendirme, anahtar yönetimi, güvenlik yönetimi, sistem korumaları), önleyici (kimlik doğrulama, yetkilendirme, erişim kontrolünün uygulanması, inkâr edilemezlik, korumalı iletişim, işlem gizliliği) ve algılama-kurtarma (denetim, sızma tespiti ve önleme, bütünlük kanıtı, güvenli duruma dönme, virüs tespiti ve temizleme).

## 6. Kontrol türleri: destekleyici, önleyici, algılama ve kurtarma

Yönetimsel, operasyonel ve teknik kontrollerin birini ya da hepsini ayrı ayrı uygulamak, bütünsel bir güvenlik elde etmek için gereklidir. Bu sınıfların her biri, amacına göre şu türlerde kontroller içerebilir (ekrandan, 00:35:00):

- Destekleyici kontroller (supportive controls): yaygın, genel ve temel teknik BT güvenlik yetenekleridir; birçok başka kontrolle ilişkilidir ve onlar tarafından kullanılır. Hoca bunu, kullanılan kontrol mekanizmalarıyla geliştirilen BT güvenlik yeteneğini destekleyen kontroller olarak açıkladı.
- Önleyici kontroller (preventative controls): güvenlik politikalarını ihlal etme ya da bir zafiyeti istismar etme girişimlerini engelleyerek güvenlik ihlalinin oluşmasını önlemeye odaklanır.
- Algılama ve kurtarma kontrolleri (detection and recovery controls): güvenlik ihlaline verilen yanıta odaklanır. Güvenlik politikalarının ihlali, ihlal girişimi ya da tespit edilen bir zafiyet istismarı konusunda uyarır ve sonuçta kaybedilen bilgi işlem kaynaklarını geri getirme yolları sağlar. Hoca bunları sızma ya da istismar oluştuğunda algılamaya ve sonrasında sistemi eski haline döndürmeye yönelik kontroller olarak anlattı.

## 7. Standartlardaki kontrol listeleri: NIST SP 800-53 ve ISO/IEC 27002

### 7.1 NIST SP 800-53

<!-- BELİRSİZ: NIST SP 800-53 tablosunun karesi yok (00:36:50-00:39:35). Liste altyazıdan kurulmuştur; altyazıda 00:37:53-00:38:19 ve 00:39:03-00:39:14 arası okunmuyor, bu aralıklardaki kontrol aileleri eksik olabilir. -->

NIST'in SP 800-53 güvenlik kontrolleri dokümanındaki liste, yönetimsel, operasyonel ve teknik olmak üzere üç gruba ayrılabilir. Hocanın saydığı örnekler:

- Yönetimsel: kontrolün planlanması, program yönetimi, risk değerlendirmesi, güvenlik değerlendirmesi ve yetkilendirme, sistem ve hizmet edinimi.
- Operasyonel (sistemi kullanan ya da kullanacak kişilerle ilgili): bakım faaliyetleri, medyanın korunması (teyp, disk ya da harici ortamlar ve sistem donanımlarının kullanımı), personel güvenliği, fiziksel ve çevresel koruma, sistem ve bilgi bütünlüğü.
- Teknik: kullanıcıların sisteme erişimiyle ilgili erişim kontrolü, sistem ve iletişim koruması.

Bu doküman kolayca indirilebilir. Hoca listenin içine tek tek girmeye gerek olmadığını, ama planlama yapılırken her başlığın içinin doldurulması gerektiğini söyledi ve birkaç örnek verdi:

- Medya koruma (media protection): disk, teyp gibi ortamlara, veri tabanlarına ve kaynaklara erişimle ilgili prosedürler ve politikalar; medyanın etiketlenmesi, depolanması, taşınması ve imha edilmesi.
- Bakım (maintenance): sistem bakımıyla ilgili kontroller, bakımda kullanılacak araçlar, bakımı yapacak personel, bakım zamanı, bunların planlanması, bakım politikaları ve prosedürleri.
- Olay müdahalesi (incident response): olay oluştuğunda verilecek yanıtla ilgili eğitimler, bunların test edilmesi ve uygulanması.

Planlama, güvenlik planlaması, politika ve prosedürlerin ya da kuralların belirlenmesi de bu dokümanda ayrıntılı olarak verilmiştir.

### 7.2 ISO/IEC 27002

Önceki derste verilen ISO standartları arasında ISO/IEC 27002 güvenlik kontrollerini kategoriler halinde tanımlar. Slayttaki liste (ekrandan, 00:40:00):

| Kategori | Amaç |
|---|---|
| Güvenlik politikaları | Bilgi güvenliği politikalarının iş gereksinimlerini desteklemesini ve ilgili yasa ve düzenlemelere uymasını sağlamak |
| Bilgi güvenliği organizasyonu | Güvenlik politikalarının uygulanmasını denetleyen bir yönetim çerçevesi sağlamak, mobil cihazların güvenliğini sağlamak |
| İnsan kaynakları güvenliği | Çalışanların ve yüklenicilerin güvenlik politikalarını anlamasını ve uymasını sağlamak; işten ayrılma ya da görev değişikliğinde kurumun çıkarlarını korumak |
| Varlık yönetimi | Korunacak varlıkları belirlemek ve sorumlulukları tanımlamak; medyadaki bilginin yetkisiz ifşasını, değiştirilmesini, kaldırılmasını ya da yok edilmesini önlemek |
| Erişim kontrolü | Bilgiye ve bilgi işleme olanaklarına erişim yetkilerini tanımlamak; yetkili erişimi sağlamak, yetkisiz erişimi önlemek; kullanıcıları kimlik doğrulama bilgilerini korumaktan sorumlu tutmak |
| Kriptografi | Gizlilik, bütünlük ve özgünlük hizmetleri için kriptografik yazılım ve donanımın doğru ve etkin kullanımını sağlamak |
| Fiziksel ve çevresel güvenlik | Bilgi işleme olanaklarını korumak için politikalar tanımlamak; güvenli alanlara fiziksel erişimi yönetmek; varlıkların kaybını, hasarını, çalınmasını ve kurum operasyonlarının kesintiye uğramasını önlemek |
| Operasyon güvenliği | Bilgi işleme olanaklarının işletiminin politikalara uymasını sağlamak; kötü amaçlı yazılıma ve veri kaybına karşı koruma, olayları kaydetme ve kanıt üretme, operasyonel sistemlerin bütünlüğü, teknik zafiyetlerin istismarını önleme |
| İletişim güvenliği | Ağ ekipmanını ve kurum içinde ya da dış bir tarafla aktarılan bilgiyi korumak |
| Sistem edinimi, geliştirme ve bakımı | Güvenlik politikaları ve prosedürlerinin sistemin bütün ömrü boyunca uygulanmasını sağlamak |
| Tedarikçi ilişkileri | Tedarikçilerle yapılan anlaşmaların güvenlik politikası gereksinimlerini karşılamasını sağlamak; uyumu izlemek ve değerlendirmek |
| Bilgi güvenliği olay yönetimi | Raporlama ve belgeleme dahil, güvenlik olaylarını yönetecek bir olay yönetimi yeteneği kurmak |
| Bilgi güvenliğinin sürekliliği | Güvenlik politikalarının kurumun iş sürekliliği yönetim sistemlerine dahil edilmesini sağlamak |
| Uyum (compliance) | Bilgi güvenliğiyle ilgili yasal, düzenleyici ve sözleşmesel yükümlülüklere uyulmasını; sistemlerin ve personelin güvenlik politikalarına uymasını sağlamak |

Bu listelerin ayrıntıları ilgili ISO ve NIST dokümanlarında bulunabilir.

## 8. Kalan risk

Sistem canlı bir bütündür ve sürekli izlenir. İzleme sonucunda güvenliği artırmaya yönelik yeni bir kural oluşturulabilir ya da mevcut bir kural iyileştirilebilir. Bunların amacı oluşabilecek zararı düşürmektir. Slayttaki şekil (Şekil 15.3, Kalan risk) yeni ya da iyileştirilmiş kontrollerin riski üç yoldan etkilediğini gösterir (ekrandan, 00:45:00):

```text
                         +--> Hata ve kusur sayısını azaltma ----+
Yeni ya da iyileştirilmiş|                                       |
kontroller --------------+--> Hedefe yönelik bir kontrol ekleme -+--> Kalan risk
                         |                                       |
                         +--> Etkinin büyüklüğünü azaltma -------+
```

Bu yollardan sonra geriye kalan risk, kalan risktir (residual risk). Hoca, kontrollerin bir amacının da oluşacak zararın şiddetini azaltmak olduğunu vurguladı. Ancak her önlem kendi içinde yeni bir risk doğurur. Örneğin bir yere güvenlik duvarı konup gerekli politikalar sisteme yerleştirildiğinde bu yeni cihaz yeni riskler getirir. Yeni bir personel alınıp yeni görevler ve roller tanımlandığında bu da yeni bir risk kaynağıdır. Bunların hepsinin planlanması gerekir ve bu döngü sürekli devam eder.

## 9. Maliyet-fayda analizi ve yönetimin kararı

Bir kurumda güvenlik yönetimini inceleyip tedbirleri ve bir analizi içeren bir rapor hazırlamanız istendiğini düşünün. Bu çalışmanın amacı kurumun mevcut kaynaklarını en iyi biçimde kullanmasını ve yönetmesini sağlamaktır. Analiz nitel (öznel değerlendirmeler) ya da nicel (rakamsal) olabilir.

Hazırlanan rapor bir maliyet ortaya koyar: cihaz maliyeti, personel maliyeti gibi. Bu maliyetler, kontrolün riski azaltmadaki etkisine göre değerlendirilmelidir. Analiz şunları içermelidir:

- Risk tanımlanıp varlığın zarar görmesi ya da bilginin sızması durumunda kuruma çıkacak maliyet hesaplanır.
- Kontrol kurulursa ne kadarlık riskin hangi maliyetle bertaraf edildiği gösterilir.
- Kontrol kullanılırsa ve kullanılmazsa riskin maliyeti ortaya konur.

Hoca bu karşılaştırmanın "siyah ile beyaz gibi, gece ile gündüz gibi" açık olması gerektiğini söyledi.

> **Hocanın vurgusu:** Analiz yönetimin önüne konur ve karar yönetimindir. Yönetici riski ne kadar düşürmek istediğine ve ne kadarlık maliyeti göze aldığına karar verir. Kontrollerin tamamını uygulayabilir ya da hesaplamaya göre belli bir riski göze alarak bir kısmını seçebilir.

## 10. BT güvenlik planı

Güvenlik planı temelde neyin yapılacağını, bunun hangi kaynaklarla yapılacağını ve kim tarafından yapılacağını verir. Slayttaki içerik (ekrandan, 00:50:00):

- Ayrıntılarını verdiği şeyler: ne yapılacak (what will be done), hangi kaynaklar gerekli (what resources are needed), kim sorumlu (who is responsible).
- Amaç: risk profilinde belirlenen eksiklikleri gidermek için gereken eylemleri ayrıntılandırmak.
- İçermesi gerekenler:
  - Riskler, önerilen kontroller ve eylem önceliği.
  - Seçilen kontroller ve gereken kaynaklar.
  - Sorumlu personel ve uygulama tarihleri.
  - Bakım gereksinimleri.

> **Hocanın vurgusu:** BT güvenlik planı bu üç sorunun (ne, hangi kaynakla, kim) cevabını açık ve net biçimde ortaya koymalıdır. Planın içermesi gereken dört madde de aslında bu üç sorunun cevabıdır.

## 11. Uygulama planı örneği: İnternet yönlendiricisi

Hoca güvenlik planının nasıl doldurulacağını bir uygulama planı tablosu üzerinden gösterdi (ekrandan, 01:00:00):

| Alan | İçerik |
|---|---|
| Risk (varlık/tehdit) | İnternet yönlendiricisine saldırgan (hacker) saldırısı |
| Risk seviyesi | Yüksek |
| Önerilen kontroller | Dışarıdan telnet erişimini kapat; ayrıcalıklı komut kullanımının ayrıntılı denetimini yap; güçlü yönetici parolaları için politika belirle; yönlendirici yapılandırma dosyası için yedekleme stratejisi belirle; yönlendirici yapılandırması için değişiklik kontrol politikası belirle |
| Öncelik | Yüksek |
| Seçilen kontroller | Önerilen bütün kontrolleri uygula; ilgili prosedürleri güncelle ve etkilenen personeli eğit |
| Gereken kaynaklar | Yönlendirici yapılandırmasını değiştirip doğrulamak ve politikaları yazmak için 3 gün BT ağ yöneticisi zamanı; ağ yönetim personeli için 1 gün eğitim |
| Sorumlu kişiler | Baş ağ sistem yöneticisi, kurumsal BT destek ekibi |
| Başlangıç-bitiş tarihi | 6 Şubat 2017 - 9 Şubat 2017 |
| Diğer notlar | Yapılandırmanın ve politika kullanımının periyodik test edilmesi ve gözden geçirilmesi gerekir |

### 11.1 Risk ve önerilen kontroller

Varlık, kurum ağını dış dünyaya bağlayan İnternet yönlendiricisidir. Tehdit, saldırganların bu yönlendiriciye saldırmasıdır. Risk yüksektir, çünkü yönlendirici internete tamamen açıktır: içerideki e-posta sunucusuna, veri tabanına ve web sunucusuna gelen talepler onun üzerinden geçer.

Önerilen kontrollerin gerekçeleri hocanın anlatımıyla şöyledir:

- Dış arabirimden telnet erişimi kapatılır, çünkü yönlendiricinin yapılandırması telnet ile yapılabilir. Böylece mevcut yapılandırmanın dışarıdan değiştirilmesinin önüne geçilir.
- Kimlerin yetkili olduğu ve hangi aşamada neyi nasıl kullanacağıyla ilgili ayrıntılı denetim (auditing) yapılır.
- Sözlük saldırısına (dictionary attack) ve diğer yöntemlere karşı daha dayanıklı olması için yönetici parolasına daha sıkı bir politika tanımlanır.
- Yapılandırma dosyası için yedekleme stratejisi belirlenir. Yapılandırma değiştiğinde yönlendirici sıfırdan yapılandırılmak yerine yedekten yüklenebilir.
- Yönlendirici yapılandırması için değişiklik kontrol politikası belirlenir.

Bunların hepsi dış yönlendiriciye gelebilecek saldırılara karşı alınabilecek önlemlerdir. Risk yüksek olduğu için öncelik de yüksektir.

### 11.2 Seçilen kontroller, kaynaklar ve sorumlular

Bu örnekte yönetim, istenen kontrollerin büyük bir satın alma gerektirmediğini (yeni bir yönlendirici alınması gibi) görerek hepsinin uygulanmasına karar vermiştir. Aksiyon planı, bütün kontrollerin uygulanması, ilgili prosedürlerin güncellenmesi ve bu değişiklikten etkilenecek personelin eğitilmesidir. Hoca, eğitimin de bir zaman ve maliyet olduğunu, örneğin yönetici parolasını belirleyecek ya da yedek alacak kişinin eğitilmesi gerektiğini vurguladı.

Kaynaklar: ağ yöneticisinin yönlendirici yapılandırmasının yedeklenmesi, daha ayrıntılı denetim kaydı alınması ve politikaların yazılması için 3 günü ve bunu kullanacak ve denetleyecek personel için 1 günlük eğitim. Eğitim operasyonel kontrolün bir parçasıdır. Sorumlu olarak baş ağ sistem yöneticisi ve kurumsal BT destek ekibi yazılmıştır. İş 6 Şubat'ta başlar; 3 günlük yapılandırma işi ve 1 günlük eğitim bu aralıkta yapılır. Diğer tavsiye, periyodik testlerin yapılması ve yapılandırma ile politikanın güncel tutulmasıdır.

Tarih aralığı kontrolü (ara adım eklendi): 6 Şubat 2017 pazartesi, 9 Şubat 2017 perşembe gününe denk gelir. Aralık iki uç dahil 4 gündür; bu da 3 gün yapılandırma işi ile 1 gün eğitimin toplamına eşittir.

## 12. Güvenlik planının uygulanması

Plan hazırlandıktan sonra kuruluma (implementasyona) geçilir. Slaytta üç aşama vardır (ekrandan, 01:05:00):

- BT güvenlik planı dokümanı şunları belgeler: her seçilen kontrol için yapılması gerekenler, sorumlu personel, kaynaklar ve zaman dilimi.
- Belirlenen personel:
  - Yeni ya da iyileştirilmiş kontrolleri uygular.
  - Sistem yapılandırma değişiklikleri, yükseltmeler (yazılım ya da donanım yazılımı, firmware) ya da yeni sistem kurulumu gerekebilir.
  - Yeni ya da genişletilmiş prosedürlerin geliştirilmesi de gerekebilir.
  - Yönetim tarafından desteklenmeli ve izlenmelidir.
- Kurulum tamamlandığında yönetim sistemi operasyonel kullanım için yetkilendirir.

Hoca yeni prosedürlerin neden gerektiğini şöyle açıkladı: planlama sırasında dikkate alınmamış ya da kurulum sırasında ortaya çıkan riskler olabilir; tanımlanan personel bunlara karşı süreç içinde yeni prosedürler de geliştirebilmelidir. Ayrıca yönetimin denetim ve destek ihtiyaçlarına yanıt verecek personel de tanımlanır. Kurulum bittiğinde sistem, yeni plana göre yönetimin iradesiyle kullanıma açılır.

> **Hocanın vurgusu:** Bu tür güvenlik planlamasında yönetimin iradesi yoksa ciddi bir başarı elde etmek mümkün değildir.

## 13. İzleme ve bakım

### 13.1 Güvenlik yönetimi döngüsel bir süreçtir

Kurulumdan sonra da iş bitmez, çünkü güvenlik yönetimi döngüsel bir süreçtir. Yeni tedbirler ve yeni yazılımlar yeni riskler doğurur. Yalnız BT yönetimi tedbir almaz, saldırganlar da sürekli yeni yöntemler bulmaya çalışır. Yeni personel gelir, yeni bilgisayarlar katılır. Böylece BT sistemi ve kaynaklar üzerindeki risk ortamı sürekli değişir ve bu değişime karşı verilen yanıtın da sürekli geliştirilmesi gerekir.

Sadece sistemi kurmak yeterli değildir; kontrollerin uygulanmasını takip edecek, sızma ve saldırıyı izleyecek mekanizmalara da ihtiyaç vardır. Bu denetim ve izleme mekanizmaları, güvenlik kurulumundaki değişikliklerin değerlendirilmesine, politikaların güncellenmesine ve iyileştirilmesine, gerekirse yeni politikalar oluşturulmasına yardım eder. Bunlar da BT güvenliği kapsamında değerlendirilip plana eklenmelidir; aksi halde zafiyet ve sızmalara açık kalma olasılığı artar. Bu izleme şunları içerir: güvenlik kontrollerinin bakımı, güvenlik politikalarının sürekli kontrolü, yapılandırma yönetimi ve yapılandırma değişiklikleri, saldırı durumunda yapılması gereken işlemler.

### 13.2 Bakım

Slayttaki içerik (ekrandan, 01:10:00):

- Uygulanan kontrollerin doğru çalışmaya ve uygun olmaya devam ettiğinden emin olmak için sürekli bakım ve izleme gerekir.
- Amaç kontrollerin amaçlandığı gibi çalışmasını sağlamaktır.
- Görevler:
  - Kontrollerin periyodik gözden geçirilmesi.
  - Kontrollerin yeni gereksinimleri karşılayacak biçimde yükseltilmesi.
  - Sistem değişikliklerinin kontrolleri etkilememesi.
  - Yeni tehdit ve zafiyetlerin ele alınması.

Hoca bakımın amacını sistemin istenen biçimde ve istenen performansta çalışmasını garanti etmek olarak özetledi. Bütün kontrollerin periyodik incelenmesini bir kontrol listesi (checklist) gibi düşünmeyi önerdi. Kontroller yeni ihtiyaçlara göre güncellenirken bunun diğer kontrolleri etkileyip etkilemediği de kontrol edilmelidir. Kontrol listesinde sorulacak sorulara örnekler:

- Yapılan kontroller sonucunda uygun politikalar ve planlar oluşturulmuş mu?
- Gerekli ve uygun kontroller seçilmiş mi?
- Bu kontroller uygun biçimde kurulmuş ve kullanılıyor mu?

### 13.3 Değişikliklerin dengesi

Hoca bunun bir denge olduğunu söyledi: güvenliği artırmaya yönelik yapılan her değişiklik başka bir risk oluşturabilir. Önerilen değişiklikler resmi (formal) ya da gayri resmi (informal) olabilir. Değişiklikler ve testler sistemi ve diğer uygulamaları etkilemeyecek biçimde yapılmalı, etkisi değerlendirilmelidir. Sistem başka sistemleri de etkiliyor olabileceği için bir iyileştirme ya da güncelleme başka sistemlerle ilişkili olabilir.

Hocanın örneği: bir sistemde Java güncellemesi yapıldığında, aynı sürüme bağlı diğer uygulamalarda da gerekli uyum sağlanmazsa onlarda sorun çıkar. Bu yüzden hem donanımda hem uygun sürümdeki yazılımların her birinde güncellemenin ayrı ayrı kurulduğundan ve diğerlerinin çalışmasını engellemediğinden emin olunmalıdır. Küçük bir değişikliğin bile bütün sistemlere etkisi ayrı ayrı değerlendirilmelidir.

<!-- BELİRSİZ: Java örneğinin ortası altyazıda eksik (01:13:25-01:13:35); örneğin tam kurgusu çıkarılamadı. -->

## 14. Örnek olay: Silver Star Mines uygulama planı

Önceki derste kurgusal Silver Star Mines şirketinin varlıkları için riskler ve etkileri (yüksek, orta, düşük) belirlenmişti. Bu derste bu risklere karşı olası kontroller tanımlanır. Slayttaki tablo (ekrandan, 01:15:00):

| Risk (varlık/tehdit) | Risk seviyesi | Önerilen kontroller | Öncelik | Seçilen kontroller |
|---|---|---|---|---|
| Bütün riskler (genel olarak geçerli) | - | 1. Sunucular için yapılandırma ve periyodik bakım politikası; 2. Kötü amaçlı kod (spam, casus yazılım) önleme; 3. Sunucularda denetim kayıtlarının izlenmesi, analizi, azaltılması ve raporlanması; 4. Acil durum planlaması ile olay müdahalesi politika ve prosedürleri; 5. Sistem yedekleme ve kurtarma prosedürleri | 1 | 1, 2, 3, 4, 5 |
| SCADA düğümlerinin ve ağının güvenilirliği ve bütünlüğü | Yüksek | 1. Saldırı tespit ve yanıt sistemi | 2 | 1 |
| Saklanan dosya ve veri tabanı bilgisinin bütünlüğü | Aşırı (extreme) | 1. Kritik dokümanların denetimi; 2. Doküman oluşturma ve saklama politikası; 3. Kullanıcı güvenlik eğitimi | 3 | 1, 2, 3 |
| Finans, satın alma ve bakım/üretim sistemlerinin erişilebilirliği ve bütünlüğü | Yüksek | - | - | (genel kontroller) |
| E-postanın erişilebilirliği, bütünlüğü ve gizliliği | Yüksek | 1. Acil durum planlaması: yedek e-posta hizmeti | 4 | 1 |

Hocanın açıklamaları:

- İlk satırda sistemin kendisi bir varlık olarak düşünülür ve bütün riskler için genel uygulamalar sıralanır: kötü amaçlı kodun önlenmesi, sunucu etkinliklerinin izlenmesi, analiz edilmesi ve raporlanması, acil durum planlaması ve sistem yedeklemesi. Önceliği 1'dir ve yönetim beşini de seçmiştir.
- SCADA sistemi ağ düğümlerine bağlıdır ve bu düğümlerin güvenilirliği ile bütünlüğü yüksek risk taşır, çünkü saldırıya uğrayabilir. Önerilen kontrol bir saldırı tespit ve yanıt sistemi (IDS/IPS) kurulmasıdır. Genel kontrollerden sonra geldiği için önceliği 2'dir ve önerilen cihazın alınması seçilmiştir.
- Dosya ve veri tabanı bilgisinin bütünlüğü "aşırı" seviyededir, çünkü veri tabanı kaybedilirse her şey kaybedilir. Kritik dokümanlar üzerinde denetim mekanizması kurulması, dokümanların oluşturulması ve saklanmasıyla ilgili etkin politikalar ve kullanıcıların güvenlik konusunda eğitilmesi önerilmiştir. Önceliği 3'tür ve üçü de seçilmiştir.
- Finansal sistemler için ayrıca bir kontrol önerilmemiştir; genel kontroller uygulanır.
- E-posta sisteminin gizliliği, bütünlüğü ve erişilebilirliği yüksek risktir. Bunun için acil durum planlaması kapsamında yedek bir e-posta hizmetinin devreye alınması önerilmiştir.
- En sağdaki "seçilen kontroller" sütunu yönetimin tercihidir.

## Dersin Toparlaması

Bu derste, önceki derste yapılan risk değerlendirmesinin devamı olarak risklere nasıl yanıt verileceği işlendi. Süreç riskleri önceliklendirme, risklere yanıt verme (yanıtı belirleme, kontrol seçeneklerini değerlendirme, kontrol seçme, uygulama planı geliştirme ve uygulama) ve riskleri izleme adımlarından oluşur. Kontroller yönetimsel, operasyonel ve teknik olarak sınıflandırılır; amaçlarına göre de destekleyici, önleyici ya da algılama-kurtarma kontrolleridir. Kontrollerin ayrıntılı listeleri NIST SP 800-53 ve ISO/IEC 27002 dokümanlarında bulunur. Her kontrol riski azaltır ama geriye bir kalan risk bırakır ve kendisi de yeni riskler getirir; hangi kontrollerin uygulanacağına maliyet-fayda analizine bakarak yönetim karar verir.

Seçilen kontroller, ne yapılacağını, hangi kaynaklarla ve kim tarafından yapılacağını gösteren BT güvenlik planına yazılır. İnternet yönlendiricisi ve Silver Star Mines örnekleri bu planın nasıl doldurulacağını gösterdi. Plan uygulandıktan sonra sistemi yönetim kullanıma açar; ardından kontroller sürekli izlenir, bakımı yapılır ve her değişikliğin diğer sistemlere etkisi değerlendirilir. Güvenlik yönetimi bu yüzden bitmeyen, döngüsel bir süreçtir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
