# Ders 3 Çalışma Özeti

## Genel Konular

- Yönetimsel konular içinde bu dersin yeri (ekrandan, 00:20:00)
  - Yönetimsel konular beş başlıktan oluşur: BT güvenlik yönetimi ve risk değerlendirmesi, BT güvenlik kontrolleri, planları ve prosedürleri, fiziksel ve altyapı güvenliği, insan kaynakları güvenliği, güvenlik denetimi (auditing).
  - Önceki derste varlıklar, tehditler ve risk seviyeleri çıkarılmıştı. Bu ders ikinci adımdır: kontrollerin planlanması, prosedürlerin belirlenmesi, kurulum (implementasyon), izleme ve bakım.
  - Güvenlik yalnız kâğıt üstünde bir plan değildir; planın hayata geçirilmesi ve 7/24 izlenip sürekli iyileştirilmesi gerekir.
- BT güvenlik yönetimi kontrolleri ve uygulama süreci (ekrandan, 00:25:00)
  - Adım 1, riskleri önceliklendirme: yönetim risk kaydını (risk register) gözden geçirir. Güvenlik yönetimi maliyet etkin olmalıdır; her varlığın bir değeri ve kabul edilebilir bir risk seviyesi vardır.
  - Adım 2, risklere yanıt verme:
    - Risk yanıtını belirleme: kabul etme (accept), kaçınma (avoid), etkisini azaltma (mitigate), paylaşma (share).
    - Önerilen kontrol seçeneklerini değerlendirme (her seçeneğin farklı bir maliyeti vardır; örneğin güvenlik duvarı almak ya da kullanıcıları eğitmek).
    - Kontrolleri seçme.
    - Uygulama planını geliştirme.
    - Seçilen kontrolleri uygulama.
  - Adım 3, riskleri izleme: alınan önlemlere karşı neyin gerçekleşip neyin gerçekleşmediği izlenir, plan sürekli gözden geçirilir.
- Güvenlik kontrolü kavramı
  - Tanım: güvenlik zafiyetinin oluşmasını ya da kötüye kullanılmasını önlemek veya ortadan kaldırmak, oluşması durumunda zararı en aza indirmek, doğru aksiyonları belirleyip raporlayabilmek için kullanılan her türlü eylem, cihaz, prosedür ve yöntem. Kısaca "kontrol" denir.
  - Tanım ilgili standart dokümanlarından (ISO/IEC 27000 serisi, NIST dokümanları) gelir.
- Kontrol sınıflandırması: yönetimsel, operasyonel, teknik (ekrandan, 00:30:00)
  - Yönetimsel kontroller (management controls): güvenlik politikaları, planlama, kılavuzlar ve standartlara odaklanır. Bunlar operasyonel ve teknik kontrollerin seçimini etkiler; amaç kayıp riskini azaltmak ve kurumun misyonunu korumaktır. Yönetimin ele alması gereken konulardır.
  - Operasyonel kontroller (operational controls): güvenlik politikaları ve standartlarının doğru uygulanmasını ve kullanılmasını, güvenlik operasyonlarında tutarlılığı ve tespit edilen operasyonel eksikliklerin düzeltilmesini sağlar. Sistemlerden çok kişiler tarafından uygulanan mekanizma ve prosedürlerdir.
  - Teknik kontroller (technical controls): sistemlerdeki donanım ve yazılım güvenlik yeteneklerinin doğru kullanımıdır. Basitten karmaşığa uzanan, kritik ve hassas veriyi, bilgiyi ve BT sistem işlevlerini korumak için birlikte çalışan önlemlerdir.
- Teknik güvenlik kontrollerinin yapısı (altyazıdan)
  - Sistemin bir tarafında kaynaklar (varlıklar), diğer tarafında bunları kullanan kullanıcılar ya da süreçler bulunur.
  - Önleme amaçlı: erişim kontrolünün uygulanması, kimliklendirme ve kimlik doğrulama, korumalı iletişim (bilginin ifşasını, değiştirilmesini, başka bilgiyle yer değiştirmesini ve tekrar gönderilerek sistemin manipüle edilmesini önler).
  - Algılama ve kurtarma amaçlı: sızma tespiti, denetim kayıtlarının (audit) tutulması, bütünlüğün doğrulanması, saldırıdan sonra eski duruma dönme.
  - Destekleyici: kriptografik anahtar yönetimi, güvenlik yönetimi, sistem korumaları, süreçlerin ayrılması ve yalıtılması.
  <!-- BELİRSİZ: Bu şeklin karesi yok; şeklin tam yerleşimi ve kutu adları altyazıdan kurulmuştur. -->
- Kontrol türleri (ekrandan, 00:35:00)
  - Destekleyici kontroller (supportive): yaygın, genel, temel teknik BT güvenlik yetenekleridir; birçok başka kontrolle ilişkilidir ve onlar tarafından kullanılır.
  - Önleyici kontroller (preventative): güvenlik politikalarını ihlal etme ya da bir zafiyeti istismar etme girişimlerini engelleyerek güvenlik ihlalinin oluşmasını önlemeye odaklanır.
  - Algılama ve kurtarma kontrolleri (detection and recovery): ihlale verilen yanıta odaklanır; ihlal ya da ihlal girişimi konusunda uyarır ve kaybedilen bilgi işlem kaynaklarını geri getirme yolları sağlar.
- NIST SP 800-53 güvenlik kontrolleri (altyazıdan)
  - Yönetimsel: planlama, program yönetimi, risk değerlendirmesi, güvenlik değerlendirmesi ve yetkilendirme, sistem ve hizmet edinimi.
  - Operasyonel: bakım, medya koruma, personel güvenliği, fiziksel ve çevresel koruma, sistem ve bilgi bütünlüğü, olay müdahalesi (incident response).
  - Teknik: erişim kontrolü, sistem ve iletişim koruması.
  <!-- BELİRSİZ: Bu tablonun karesi yok; altyazıda operasyonel ve teknik kontrollerin bir kısmı okunmuyor (00:37:53-00:38:19 ve 00:39:03-00:39:14). -->
- ISO/IEC 27002 güvenlik kontrolleri (ekrandan, 00:40:00)
  - Güvenlik politikaları, bilgi güvenliği organizasyonu, insan kaynakları güvenliği, varlık yönetimi, erişim kontrolü, kriptografi, fiziksel ve çevresel güvenlik, operasyon güvenliği, iletişim güvenliği, sistem edinimi-geliştirme-bakımı, tedarikçi ilişkileri, bilgi güvenliği olay yönetimi, bilgi güvenliğinin sürekliliği, uyum (compliance).
- Kalan risk (residual risk) (ekrandan, 00:45:00)
  - Yeni ya da iyileştirilmiş kontroller üç yoldan etki eder: hata ve kusur sayısını azaltmak, hedefe yönelik bir kontrol eklemek, etkinin büyüklüğünü azaltmak. Sonuçta geriye kalan risk kalan risktir.
  - Her yeni önlem (yeni cihaz, yeni personel, yeni görev ve roller) kendi içinde yeni riskler getirir; döngü sürekli devam eder.
- Maliyet-fayda analizi
  - Amaç, kurumun mevcut kaynaklarını en iyi biçimde kullanmasıdır. Analiz nicel (rakamsal) ya da nitel olabilir.
  - Her kontrolün cihaz ve personel maliyeti, riski azaltmadaki etkisine göre değerlendirilir. Kontrol uygulanırsa ve uygulanmazsa oluşacak maliyet açıkça ortaya konur.
  - Son karar yönetimindir: bütün kontrolleri uygulayabilir ya da belli bir riski göze alarak bir kısmını seçebilir.
- BT güvenlik planı (ekrandan, 00:50:00)
  - Üç sorunun cevabını verir: ne yapılacak, hangi kaynaklarla yapılacak, kim sorumlu.
  - Amaç, risk profilinde belirlenen eksiklikleri gidermek için gereken eylemleri ayrıntılandırmaktır.
  - İçermesi gerekenler: riskler, önerilen kontroller ve eylem önceliği; seçilen kontroller ve gereken kaynaklar; sorumlu personel ve uygulama tarihleri; bakım gereksinimleri.
- Uygulama planı örneği: İnternet yönlendiricisi (ekrandan, 01:00:00)
  - Tablo aşağıdaki "Detaylı Açıklamalar" bölümündedir.
- Güvenlik planının uygulanması (ekrandan, 01:05:00)
  - Plan dokümanı her seçilen kontrol için yapılacakları, sorumlu personeli, kaynakları ve zaman dilimini içerir.
  - Belirlenen personel yeni ya da iyileştirilmiş kontrolleri kurar; bu, yapılandırma değişikliği, yazılım/donanım yazılımı (firmware) güncellemesi ya da yeni sistem kurulumu gerektirebilir; yeni ya da genişletilmiş prosedürler de geliştirilebilir. Yönetim bu personeli desteklemeli ve izlemelidir.
  - Kurulum tamamlanınca yönetim sistemi operasyonel kullanıma açmayı yetkilendirir.
- İzleme ve bakım (ekrandan, 01:10:00)
  - Güvenlik yönetimi döngüsel bir süreçtir: yeni önlemler, yeni yazılımlar, yeni personel ve saldırganların yeni yöntemleri sürekli yeni riskler doğurur.
  - Kontrollerin uygulanmasını izleyen denetim mekanizmaları gerekir; bunlar politikaların güncellenmesine ve yeni politikalar oluşturulmasına yardım eder.
  - Bakımın amacı kontrollerin amaçlandığı gibi çalışmasını sağlamaktır. Görevler: kontrollerin periyodik gözden geçirilmesi, kontrollerin yeni gereksinimlere göre güncellenmesi, sistem değişikliklerinin kontrolleri etkilememesi, yeni tehdit ve zafiyetlerin ele alınması.
  - Kontrol listeleri (checklist): uygun politika ve planlar oluşturulmuş mu, uygun kontroller seçilmiş mi, kontroller uygun biçimde kurulmuş ve kullanılıyor mu?
  - Her değişiklik başka bir risk yaratabilir; değişikliğin diğer sistemlere ve uygulamalara etkisi değerlendirilmelidir.
- Örnek olay: Silver Star Mines uygulama planı (ekrandan, 01:15:00)
  - Önceki derste risk seviyeleri çıkarılan kurgusal maden şirketi için önerilen ve seçilen kontroller belirlenir. Tablo aşağıda.

## Hocanın Özellikle Vurguladığı Kısımlar

- Güvenlik sürekli bir süreçtir
  - Kurulum bitince iş bitmez; riskler sürekli izlenir, plan sürekli gözden geçirilir. Her yeni önlem yeni bir risk kaynağıdır.
- Güvenlik planı üç soruyu açık ve net yanıtlamalıdır
  - Ne yapılacak, hangi kaynaklarla, kim tarafından.
- Maliyet-fayda analizi "gece ile gündüz gibi" açık olmalıdır
  - Kontrol uygulanırsa ve uygulanmazsa oluşacak maliyet net biçimde gösterilmelidir; karar yönetimindir.
- Yönetimin iradesi
  - Yönetimin iradesi ve desteği olmadan güvenlik planlamasında ciddi bir başarı elde edilemez.
- Değişikliklerin bütünsel etkisi
  - Küçük bir güncellemenin (örneğin bir yazılım çalışma ortamı sürümü) diğer sistem ve uygulamalara etkisi ayrı ayrı değerlendirilmelidir.

## Kısa Tekrar Notları

- Süreç: riskleri önceliklendir, risklere yanıt ver (yanıt belirle, seçenekleri değerlendir, kontrol seç, plan geliştir, uygula), riskleri izle.
- Risk yanıtları: kabul, kaçınma, azaltma, paylaşma.
- Kontrol sınıfları: yönetimsel (politika, plan, standart), operasyonel (kişilerce uygulanan prosedürler), teknik (donanım ve yazılım yetenekleri).
- Kontrol türleri: destekleyici, önleyici, algılama ve kurtarma.
- Standartlar: NIST SP 800-53 ve ISO/IEC 27002 kontrol listeleri.
- Kalan risk: kusurları azalt, hedefli kontrol ekle, etkiyi azalt; geriye kalan risk kalan risktir.
- Güvenlik planı: riskler ve öncelik, seçilen kontroller ve kaynaklar, sorumlular ve tarihler, bakım gereksinimleri.
- Uygulama tamamlanınca sistemi operasyonel kullanıma yönetim açar.
- Bakım görevleri: periyodik gözden geçirme, güncelleme, değişikliklerin kontrolleri etkilememesi, yeni tehditleri ele alma.

## Detaylı Açıklamalar

- Kontrol sınıflandırması ile kontrol türleri farklı iki eksendir. Sınıflandırma kontrolün kim tarafından ve hangi düzeyde uygulandığını (yönetim, kişiler, teknik sistemler) anlatır; türler ise kontrolün amacını (destekleme, önleme, algılama ve kurtarma) anlatır. Bütünsel bir güvenlik için bu kontrollerin birlikte uygulanması gerekir.
- Medya koruma ve bakım, plan içinde ayrıntılandırılması gereken başlıklara örnektir. Medya korumada disk, teyp gibi ortamlara ve veri tabanlarına erişim prosedürleri ve politikaları, medyanın etiketlenmesi, depolanması, taşınması ve imha edilmesi planlanır. Bakımda kullanılacak araçlar, bakımı yapacak personel, bakım zamanı ve bakım politikaları planlanır. Olay müdahalesinde ise olay anında verilecek yanıtla ilgili eğitimler, bunların test edilmesi ve uygulanması yer alır.
- Uygulama planı örneği, İnternet yönlendiricisine yönelik saldırı riski (ekrandan, 01:00:00):

| Alan | İçerik |
|---|---|
| Risk (varlık/tehdit) | İnternet yönlendiricisine saldırgan saldırısı |
| Risk seviyesi | Yüksek |
| Önerilen kontroller | Dışarıdan telnet erişimini kapat; ayrıcalıklı komut kullanımının ayrıntılı denetimini yap; güçlü yönetici parolası politikası belirle; yönlendirici yapılandırma dosyası için yedekleme stratejisi belirle; yönlendirici yapılandırması için değişiklik kontrol politikası belirle |
| Öncelik | Yüksek |
| Seçilen kontroller | Önerilen bütün kontrolleri uygula; ilgili prosedürleri güncelle ve etkilenen personeli eğit |
| Gereken kaynaklar | Yönlendirici yapılandırmasını değiştirip doğrulamak ve politikaları yazmak için 3 gün ağ yöneticisi zamanı; ağ yönetim personeli için 1 gün eğitim |
| Sorumlu kişiler | Baş ağ sistem yöneticisi ve kurumsal BT destek ekibi |
| Başlangıç-bitiş tarihi | 6 Şubat 2017 - 9 Şubat 2017 |
| Diğer notlar | Yapılandırmanın ve politika kullanımının periyodik test edilmesi ve gözden geçirilmesi gerekir |

  - Yönlendirici internete açık olduğu ve e-posta sunucusu, veri tabanı ve web sunucusuna gelen talepler onun üzerinden geçtiği için risk yüksektir. Telnet erişimi kapatılır, çünkü yapılandırma telnetle değiştirilebilir. Yapılandırma yedeği, değişiklik olduğunda sıfırdan yapılandırma yerine yedekten yüklemeyi sağlar.
  - Yönetim, istenen kontrolleri gerçekleştirmenin büyük bir maliyeti olmadığı için hepsini uygulamaya karar vermiştir. Tarih aralığı 4 iş gününe (pazartesi-perşembe) karşılık gelir; 3 günlük yapılandırma işi ile 1 günlük eğitim bu aralığa sığar.
- Silver Star Mines uygulama planı (ekrandan, 01:15:00):

| Risk (varlık/tehdit) | Risk seviyesi | Önerilen kontroller | Öncelik | Seçilen kontroller |
|---|---|---|---|---|
| Bütün riskler (genel olarak geçerli) | - | 1. Sunucular için yapılandırma ve periyodik bakım politikası; 2. Kötü amaçlı kod (spam, casus yazılım) önleme; 3. Sunucularda denetim kayıtlarının izlenmesi, analizi, azaltılması ve raporlanması; 4. Acil durum planlaması ile olay müdahalesi politika ve prosedürleri; 5. Sistem yedekleme ve kurtarma prosedürleri | 1 | 1-5 |
| SCADA düğümlerinin ve ağının güvenilirliği ve bütünlüğü | Yüksek | 1. Saldırı tespit ve yanıt sistemi | 2 | 1 |
| Saklanan dosya ve veri tabanı bilgisinin bütünlüğü | Aşırı (extreme) | 1. Kritik dokümanların denetimi; 2. Doküman oluşturma ve saklama politikası; 3. Kullanıcı güvenlik eğitimi | 3 | 1-3 |
| Finans, satın alma ve bakım/üretim sistemlerinin erişilebilirliği ve bütünlüğü | Yüksek | - | - | (genel kontroller) |
| E-postanın erişilebilirliği, bütünlüğü ve gizliliği | Yüksek | 1. Acil durum planlaması: yedek e-posta hizmeti | 4 | 1 |

  - Veri tabanı riskinin "aşırı" olmasının nedeni, veri tabanı kaybedilirse her şeyin kaybedilmesidir. Seçilen kontroller sütunu yönetimin tercihini gösterir.
- Ders sonrası not: Hoca ISO/IEC 27000 serisinden "RFC dokümanları" diye söz etti; 27000 serisi IETF RFC'si değil, ISO/IEC standartlarıdır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
