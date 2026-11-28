# Ders 12 Genişletilmiş Notu: TÜBİTAK 1001 Proje Önerisi Sunumları ve Geri Bildirimler

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin yapısı ve sunum iskeleti
- 2. Sosyal medya platformlarında kötü içerik tespiti
- 3. Otonom sistemlere yönelik siber saldırıların tespiti ve önlenmesi
- 4. Akıllı ev uygulamalarında makine öğrenmesi başarım ölçütleri
- 5. Akdeniz anemisinin makine öğrenmesiyle tespiti
- 6. Geri bildirimlerden çıkan genel ilkeler
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin yapısı ve sunum iskeleti

Bu derste konu anlatımı yapılmaz. Gruplar, dönem boyunca hazırladıkları araştırma projesi önerilerini TÜBİTAK 1001 (Bilimsel ve Teknolojik Araştırma Projelerini Destekleme Programı) başvuru formunun yapısına göre sunar. Kayıt bir Zoom oturumudur; gruplar ekran paylaşarak slayt gösterir, hoca her sunumdan sonra sorular sorar ve bazen grubun yüklediği raporu ekrana getirterek rapor üzerinden geri bildirim verir. Bu derste dört öneri sunulur.

Sunumların hepsi aynı iskeleti izler:

- Özgün değer: konunun önemi, problemin tanımı, literatürdeki durum, amaç ve hedefler, araştırma soruları.
- Yöntem: kapsam, girdi ve çıktılar, kullanılacak algoritmalar, akış diyagramı.
- Proje yönetimi: iş paketleri (adı, hedefi, başarı ölçütü, yapılacak işler, ara çıktılar, süre), zaman planı, risk yönetimi tablosu (risk ve B planı), araştırma olanakları.
- Yaygın etki: öngörülen çıktılar (bilimsel/akademik, ekonomik/ticari/sosyal, araştırmacı yetiştirme ve yeni proje), paylaşım etkinlikleri, öngörülen etkiler ve kalkınma planıyla ilişkisi; bir grupta bütçe.

Bu iskelet, iş paketi slaytlarında da açıkça görülür. Örneğin bir iş paketi slaytı "İP Adı", "İP Hedefi", "İP Kapsamında Yapılacak İşler/Görevler", "Kim(ler) Tarafından Gerçekleştirileceği", "İP'nin Başarı Ölçütü", "Ara Çıktılar" ve süre alanlarından oluşur (ekrandan, 00:35:00).

## 2. Sosyal medya platformlarında kötü içerik tespiti

### 2.1 Problem ve özgün değer

İlk öneri, sosyal medyada kullanıcıların raporladığı kötü içerikli görüntülerin otomatik değerlendirilmesidir. Kullanıcılar uygunsuz bir paylaşımı şikâyet ettiğinde platform bu içeriği şikâyet sebebiyle karşılaştırır; bu karşılaştırma bugün büyük ölçüde insan gücüyle yapılır ve her zaman doğru sonuç vermez. Grup bu adımı yapay zekâya taşımayı önerir. Slayttaki özgün değer maddeleri iki tanedir (ekrandan, 00:10:00): YOLO ile nesne tespiti ve birden fazla platforma hizmet veren bağımsız bir servis oluşturmak. Grup, benzer çalışmaların tek bir platforma (ör. yalnız bir video platformu ya da yalnız metin) odaklandığını, kendilerinin farklı platformlara entegre edilebilen bir servis sunduğunu söyler.

Sunum sırasında bir öğrenci "gerekli durumlarda nasıl bir aksiyon alınacak?" diye sorar. **Cevap:** Raporlanan görüntü gerçekten şikâyet edilen içeriği barındırıyorsa görüntü platformdan otomatik olarak kaldırılır.

### 2.2 Yöntem ve akış diyagramı

Sistemin girdisi raporlanan görüntü ve kullanıcının yazdığı şikâyet açıklamasıdır (bazı uygulamalar raporlarken "neden raporluyorsunuz" diye bir açıklama alanı sunar). Akış diyagramı slaytta şöyledir (ekrandan, 00:15:00):

```text
BAŞLA
  -> Görüntü ve açıklamayı al
  -> Görüntü üzerinde nesne tespiti uygula
  -> Karar: Tespit edilen kelimeler açıklamada mevcut mu?
       Evet  -> Sonucu ilet
       Hayır -> Görüntüyü sınıflandırma modelinde tahminle -> Sonucu ilet
  -> BİTİŞ
```

Birinci aşamada bıçak, silah gibi zararlı olabilecek nesneler tespit edilir ve tespit edilen nesne adlarının şikâyet açıklamasında geçip geçmediği denetlenir. Her zararlı içerik bir nesne olmadığı için (ör. çatışma ya da kan görüntüsü) tek aşama yeterli görülmez; ilk aşamada bir şey bulunamazsa görüntü bütün olarak ikinci aşamadaki sınıflandırma modeline verilir. Bu model "kötü içerik içerir / içermez" olmak üzere iki sınıf üretir. Çıktının nasıl kullanılacağı servisi entegre eden geliştiriciye bırakılır.

Nesne tespiti için hazır bir YOLO (You Only Look Once) modeli kullanılacaktır. Slaytta YOLO'nun "diğer nesne tespiti algoritmalarının aksine problemi sınıflandırma problemi olarak değil regresyon problemi olarak ele aldığı" yazar (ekrandan, 00:25:00). İkinci aşama için evrişimli sinir ağı (CNN) seçilir; CNN'ler evrişim, havuzlama (pooling) ve tam bağlantılı katmanlardan oluşur, görüntülerdeki örüntüleri iyi yakalar ve klasik makine öğrenmesi yöntemlerine göre ön işleme ve elle öznitelik çıkarma ihtiyacını büyük ölçüde ortadan kaldırır. CNN, grubun kendi toplayacağı görüntülerle eğitilecektir.

> **Ek bilgi (derste anlatılmadı):** YOLO, görüntüyü bir ızgaraya bölüp her hücre için kutu koordinatlarını ve sınıf olasılıklarını tek bir ağ geçişinde doğrudan tahmin eder; bu yüzden "tek aşamalı" bir dedektördür ve kutu koordinatlarının tahmini bir regresyon problemidir. İki aşamalı yöntemler (R-CNN ailesi) önce aday bölgeler üretip sonra bunları sınıflandırır.

### 2.3 İş paketleri, riskler ve çıktılar

İş paketleri: veri toplama, veri ön işleme, modelin eğitilmesi, modelin optimize edilmesi, sistemin oluşturulması, sistemin testi ve optimizasyonu. Grup veri toplamayı en kritik paket olarak görür, çünkü veri olmadan model kurulamaz. Riskler tablosunda iki risk vardır: eğitilen modelin yüksek doğruluk vermemesi (tedbir: daha fazla veri toplamak, veri aşamasına dönüp modeli farklı yöntemlerle eğitmek) ve toplanan verinin problem amacıyla uyuşmaması (tedbir: veri toplamayı tekrarlamak). Öngörülen çıktı, çeşitli sosyal medya uygulamalarının kullanabileceği bir yazılım servisidir (ekrandan, 00:20:00); beklenen etki, içerik denetim iş yükünün ve süresinin azalması ve platformlara güvenin artmasıdır.

### 2.4 Hocanın geri bildirimi

Hoca önce literatür sorusunu sorar: raporda literatür çalışması yoktur, bu tarz bir çalışma daha önce hiç yapılmamış mıdır? Grup benzer çalışmaların tek platform üzerine olduğunu söyleyince hoca şunu vurgular: yenilik bu karşıtlıktan çıkacaksa, o çalışmalar kaynak gösterilerek anlatılmalı ve "bunlar şunları yapmış, şu eksikleri var, biz bu eksiği kapatacak şunu öne sürüyoruz" denmelidir. Bir arkadaşları benzer çalışmalar olduğunu söylemiş ama bunun arkası gelmemiştir.

> **Hocanın vurgusu:** Bir şeye yeni diyebilmek için ya daha önce eşi benzeri olmadığını ya da var olanın farklı bir versiyonunu önerdiğinizi, önceki çalışmalara dayanarak göstermeniz gerekir.

İkinci eleştiri yöntem ayrıntısıdır. "YOLO kullanacağız" denmiştir, ama YOLO'nun birçok sürümü vardır; hangisinin kullanılacağı, girdinin ve çıktının ne olacağı, bu sürümün neden seçildiği yazılmalıdır. Hoca bunun bir proje başvurusu olduğunu, üstü kapalı ve genel ifadelerin red sebeplerinin en belirgini olduğunu, böyle yazılırsa çalışmanın özgün değerinin kalmayacağını söyler. Bu eleştirilerin kötü bir iş yapıldığı için değil, eksiklerin görülmesi için yapıldığını, özellikle doktora yapacak olanların yayın ve proje süreçlerinde aynı eleştirilerle karşılaşacağını ekler. Son olarak sunumda süre dağılımının dengesiz olduğunu, giriş bölümünün çok kısa kaldığını belirtir.

## 3. Otonom sistemlere yönelik siber saldırıların tespiti ve önlenmesi

### 3.1 Problem

İkinci öneri, otonom sistemlere (otonom araçlar, tıbbi robotlar, uzay keşif araçları, dronlar, gelecekteki otonom raylı sistemler) yönelik siber saldırıların tespiti ve önlenmesi için kullanılabilecek teknolojilerin araştırılmasıdır. Sistemler karmaşıklaştıkça saldırılara daha açık hale gelir; internete bağlı olmaları ve hassas veri içermeleri onları cazip hedef yapar. Slaytta siber saldırıların veri hırsızlığından fiziksel hasara kadar zarar verebileceği yazar ve fiziksel hasara örnek olarak Stuxnet verilir (ekrandan, 00:30:00): sunucuya göre bu zararlı yazılım nükleer tesislerdeki santrifüjleri tasarlandıklarından yüksek hızlarda çalıştırarak yıllarca fark edilmeden hasar vermiştir.

### 3.2 İş paketleri

Proje bir yıllık ve yedi iş paketlidir. İlk paket risk analizidir (dört ay): otonom sistemlerin hangi saldırılara maruz kaldığı, hangi zafiyetleri olduğu, bunların nasıl kapatılabileceği araştırılır; çıktılar saldırı türleri listesi, grafiksel analizler ve bir akademik makaledir. Ardından her biri iki ay süren beş teknoloji paketi gelir: yapay zekâ (sistemin kendini korumayı öğrenmesi), veri şifreleme ve kriptografi, güçlü kimlik doğrulama, ağ güvenliği ve genel siber güvenlik (bileşenlerin, kontrol bilgisayarlarının, haberleşme kartlarının incelenmesi). Son paket testtir: risk analizinde bulunan zafiyetlere yeniden saldırılır, yeni zafiyet yaratılıp yaratılmadığına bakılır ve teknik bir analiz raporu hazırlanır.

Ağ güvenliği paketinin slaytı (ekrandan, 00:35:00): hedef "otonom sistem ağlarının incelenmesi ve mevcut eksikliklerin keşfedilmesi"; yapılacak işler ağların incelenmesi, varsa eksikliklerin giderilmesi, yeni bir ağ modeli tasarımı; başarı ölçütü ağların analizi, zafiyetlerin keşfi ve iyileştirme yöntemlerinin bulunması; ara çıktılar ağ topolojisi ile zafiyet ve test metotları listesi; süre iki ay.

Sunumda şifreleme ve kimlik doğrulama için bir ödünleşim öne çıkarılır: çok güçlü bir şifreleme ya da çok sıkı bir erişim denetimi veriyi korurken sisteme erişimi yavaşlatabilir ve servisin işleyişini zorlaştırabilir; bu yüzden güvenlik ile verimlilik birlikte değerlendirilmelidir. Ağ tarafında ise her otonom sistemin (ör. birbiriyle kablosuz haberleşen dron sürüsü ile kablolu haberleşen raylı sistem) ağ yapısının farklı olduğu vurgulanır.

### 3.3 Risk yönetimi

Her iş paketi için risk ve B planı tanımlanır. Örnekler:

- Risk analizi: verilerin güvenilir olmaması ve analizde teknik sorunlar; tedbir olarak veri toplama araçlarının önceden test edilmesi, kalite kontrol, alternatif analiz yöntemleri.
- Yapay zekâ: algoritmanın hatalı karar vermesi; tedbir olarak önceden belirlenmiş bir denetim mekanizması, manuel müdahale ya da insan gözetimi.
- Veri şifreleme: algoritma zayıflığı, veri kaybı ya da çalınması; tedbir olarak düzenli güncelleme, açıkların izlenmesi, düzenli yedekleme.
- Güçlü kimlik doğrulama (ekrandan, 00:40:00): yetkisiz erişime karşı çok faktörlü kimlik doğrulama, güvenlik duvarları ve ağ izleme, yetkilendirme süreçlerinin sıkılaştırılması; saldırı sonucu hizmet kesintisine karşı yedekli ve yüksek erişilebilir altyapı, saldırı tespit ve önleme sistemleri, acil durum kurtarma planları.
- Test: test planının yetersiz kalması; tedbir olarak planın gözden geçirilmesi ve ek test senaryoları.

### 3.4 Yaygın etki

Beklenen çıktılar akademik makaleler ve bu alanda çalışacak lisansüstü öğrenciler için bir başlangıç kaynağıdır. Sunumun sonunda gerekçe olarak istatistikler verilir (ekrandan, 00:45:00): Türkiye'de 2022'de 1,5 milyondan fazla siber saldırı gerçekleştiği ve bir veri ihlalinin 2019 itibarıyla ortalama maliyetinin 3,92 milyon dolar olduğu; saldırıların önlenmesinin ekonomik katkı ve ulusal güvenliğe katkı sağlayacağı söylenir.

### 3.5 Hocanın geri bildirimi

Risk sunumu sırasında hoca araya girer: slayttaki risk tablosu ile rapordaki risk yönetim tablosunun birinci ve ikinci sütunları birbirini tutmamaktadır; slaytta raporda olmayan maddeler vardır ve madde numaraları (1.1, 1.2 gibi) karışmıştır. Sunum ile rapor tutarlı olmalıdır.

Sunumdan sonra hoca grubun raporunu ekrana getirtir ve 1001 formundaki özgün değer tanımını okur: özgün değer yazılırken projenin bilimsel kalitesi, farklılığı ve yeniliği, hangi eksikliği nasıl gidereceği veya hangi soruna nasıl bir çözüm getireceği veya ilgili bilim ya da teknoloji alanlarında kavramsal, kuramsal veya metodolojik olarak ne gibi özgün katkılarda bulunacağı literatüre atıf yapılarak açıklanır. Raporda bu açıklama yoktur.

> **Hocanın vurgusu:** Bu bir araştırma makalesi (derleme) olabilir, ama bir proje önerisinde söylenen her şeyin yöntemsel ve algoritmik bir karşılığı olmalıdır. "Şifreleme kullanacağız, en uygun yöntemi seçeceğiz" demek çok yuvarlaktır; fonu verecek kişi hangi yöntemin kullanılacağını görmek ister. "Genel bir inceleme yapmak istedik" ifadesi de projenin kapsamıyla ilgili bir yanılgıyı gösterir.

Hoca ayrıca istatistik slaytının yerini sorar: projenin gerekçesi sona değil girişe konmalıdır. Gerekçe başta verilir, ardından bu gerekçeyi dolduracak yöntem, teknik ve çözüm önerileri adım adım anlatılır, sonra iş paketleri, risk analizi ve çıktılar gelir; sona dönüp yeniden gerekçe vermek akışı bozar. Sayısal değerlerin kaynakları da verilmelidir. Grup sonda bir hatırlatma yapmak istediğini söyleyince hoca, bunun ders anlatmak olmadığını, sunum süresinin kısıtlı olduğunu ve zamanı iyi kullanmak gerektiğini belirtir.

## 4. Akıllı ev uygulamalarında makine öğrenmesi başarım ölçütleri

### 4.1 Problem ve amaç

Üçüncü öneri akıllı ev uygulamalarıyla ilgilidir. Akıllı evlerde makine öğrenmesi enerji tüketimini analiz edip tasarruf önermek, arızaları önceden tahmin etmek, sıcaklığı ve konforu yönetmek gibi işlerde kullanılır. Grubun tespit ettiği sorun, akıllı ev sistemlerinin performansını değerlendirecek ölçütlerin standartlaşmamış olmasıdır; literatürde güvenlik, enerji ya da su tüketimi üzerine ayrı ayrı çok çalışma vardır ama hepsini bir arada ele alan çalışma bulunamamıştır. Slayttaki amaç (ekrandan, 00:55:00): akıllı ev uygulamalarında kullanılan makine öğrenmesi yöntemlerinin başarı değerlendirme ölçütlerini belirlemek ve bu ölçütlerle akıllı ev sistemlerinin performansını artırmak. Önerilen ölçütler enerji tüketimi, konfor (sıcaklık, hava kalitesi), güvenlik, verimlilik ve bakımdır.

### 4.2 Yöntem

Uygulamalar önce gruplara ayrılır: fiziksel güvenlik ve hırsızlık önlemleri, enerji verimliliği ve tasarruf, acil durum (kaza, yardım çağrısı) ve konfor/kişisel tercihler. Her uygulamayı tek bir kural ya da soru setiyle ölçmek yetersiz kalacağı için her grup için ayrı senaryo ve ölçüt setleri tanımlanır ve makine öğrenmesi modeli olabildiğince çok test senaryosuyla eğitilir. Örneğin güvenlik grubunda, eve girenin meşru yolla mı yoksa zorla mı girdiği ve uygulamanın tepkisi (polisi ya da itfaiyeyi araması, kapıyı kilitlemesi, alarmı çalıştırması, tepki süresi) değerlendirilir.

Planlanan arayüz slaytta şöyledir (ekrandan, 01:00:00): kullanıcı başarım ölçümü yapılacak akıllı ev uygulamasının grubunu bir açılır listeden seçer (ör. "Fiziksel Güvenlik ve Hırsızlık Çözümleri"); makine öğrenmesinin seçtiği senaryolar listelenir ("Evin boş olduğu bir anda eve normal giriş yapılmadığı durumda ev içinde insan hareketi tespit edilmesi", "Saldırı amaçlı zorla eve girme denemesi"); sonunda uygulamanın başarı sonucu verilir (örnekte "%86 (Çok Başarılı)").

Puan ölçeği (ekrandan, 01:20:00):

| Başarım oranı | Değerlendirme |
|---|---|
| %100 - %85 | Çok başarılı |
| %84 - %70 | Başarılı |
| %69 - %50 | Kabul edilebilir |
| %49 ve altı | Başarısız |

Grup %50 eşiğini "zar atsak bile %50 şansımız var" diye gerekçelendirir. Uygulama Python ile ve NumPy kütüphanesi kullanılarak yazılacak, farklı işletim sistemlerinde çalışacak şekilde paketlenecek ve yeni senaryolarla eğitilmeye devam edecektir.

### 4.3 Proje yönetimi ve yaygın etki

Plan altı ay ve altı iş paketidir: (1) karşılaştırma için başarı ölçütlerinin belirlenmesi; hedef toplum, çevre, sağlık ve erişilebilirlik gibi konuları gözeterek somut ve ölçülebilir parametreler bulmak, başarı ölçütü en az beş somut ve deneysel nitelikte parametre (ekrandan, 01:05:00); (2) algoritmaların incelenmesi ve uygun olanın seçilmesi (en az üç yöntem); (3) deney ve gözlem ortamının kurulması (gerekirse GPU'lu bilgisayar); (4) algoritmaların sınanması ve raporlanması; (5) sonuçların başarı ölçütlerine uygunluğunun incelenmesi; (6) sonuçların analiz edilip makale ve bildiri olarak paylaşılması. Riskler: temiz ve işlenebilir veri seti bulunamaması (tedbir: kendi sensörleriyle veri toplamak) ve donanım eksikliği (tedbir: ücretli uzak bilgisayar platformları).

Yaygın etki bölümü 1001 tablolarıyla sunulur (ekrandan, 01:10:00 ve 01:15:00): bilimsel çıktı olarak saygın bir dergide yayımlanabilecek bir makale taslağı ve kongre bildirileri (6-12 ay); ekonomik çıktılar (enerji faturasında tasarruf, evin değerinin artması); sosyal çıktılar (yaşlı ve engellilerin bağımsız yaşamı, çevre dostu davranışlar); yeni tez ve proje konuları; toplantı, çalıştay, web sayfası ve fuar gibi paylaşım etkinlikleri; yaşam kalitesine, sürdürülebilir çevre ve enerjiye, refah ve eğitime katkı ile ekonomik etkiler.

### 4.4 Hocanın geri bildirimi

Hoca önce NumPy'yi sorar: NumPy ile makine öğrenmesi nasıl yapılacaktır? Grup NumPy'yi yardımcı kütüphane olarak kastettiklerini söyler. Hoca et kesmek için bıçak kullanıldığı, tırnak makasıyla et kesilmeyeceği benzetmesini yapar: NumPy'nin makine öğrenmesiyle doğrudan değil dolaylı bir ilişkisi vardır ve asıl kütüphane söylenmeden yardımcı kütüphaneyi söylemenin anlamı yoktur. Ekip olarak çalışılıyorsa üyelerin birbirinin yazdığını doğrulaması gerekir.

> **Ek bilgi (derste anlatılmadı):** NumPy, Python'da çok boyutlu dizi ve sayısal hesaplama kütüphanesidir. Makine öğrenmesi modelleri genellikle scikit-learn, TensorFlow ya da PyTorch gibi kütüphanelerle kurulur; bunlar da altta NumPy dizilerini ya da benzer tensör yapılarını kullanır.

İkinci eleştiri kapsamın belirsizliğidir: hangi akıllı cihazın kontrol edileceği, ele alınan problemin ne olduğu ve hangi makine öğrenmesi yöntemlerinin kullanılacağı belli değildir; öneri bir araştırma çalışması gibi genel kalmıştır. Üçüncüsü puan ölçeğidir: çıktı iki durumluysa hangi metrikten (doğruluk, kesinlik, duyarlılık) söz edildiği belirtilmemiştir; ölçüt belli olmadan "%70 başarılı, %85 çok başarılı" denemez. Dördüncüsü süredir: hoca altı ayda bu projenin bitip bitmeyeceğini sorar; yalnız ölçütleri belirlemenin bile 4-5 ay sürebileceğini, veri toplamayla birlikte belirli bir cihaz üzerinde 12-18 ayın daha makul olduğunu söyler.

Grup enerji tarafında aylık faturaya bağlı olarak lineer regresyon kullanılabileceğini söyleyince hoca faktörlerin belli olup olmadığını sorar; belirlenmediği anlaşılınca belirlenmemiş faktörler üzerinden proje önerisi yapılamayacağını belirtir.

> **Hocanın vurgusu:** Öneride her şey belli olmalıdır. "Karar ağacı algoritmasını kullanacağım; öznitelikleri şunlar olacak: cihazın saatlik kullanımı, günde kaç saat kullanıldığı, cihazın hacmi..." Bunlar raporda verilmezse okuyan kişi öneriyi projenin amacına hizmet eden bir öneri olarak algılayamaz.

## 5. Akdeniz anemisinin makine öğrenmesiyle tespiti

### 5.1 Problem ve literatür

Dördüncü öneri, Akdeniz anemisinin (beta talasemi) makine öğrenmesiyle tespitidir. Hastalık kalıtsaldır; hemoglobin üretimindeki bir bozukluktan kaynaklanır ve vücutta demir birikmesine yol açabilir. Kritik nokta, belirtilerin (çabuk yorulma, solgunluk) demir eksikliği anemisiyle karışabilmesi ve bunun teşhiste zaman ve maliyet kaybına yol açmasıdır.

Literatür slaytında dört çalışma özetlenir (ekrandan, 01:25:00):

- 2020 tarihli bir çalışmada komşuluk bileşen analizi (NCA) ile %97 başarıya ulaşılmış; SVM ve KNN'de başarı %97'nin altında kalmış.
- 2020 tarihli bir başka çalışmada lojistik regresyon, KNN, SVM, ELM ve düzenlileştirilmiş ELM ile %95,59 doğruluk elde edilmiş.
- 2021 tarihli bir çalışmada SVM, gradyan artırma ve rastgele ormandan oluşan bir topluluk modeli %93 doğruluğa ulaşmış.
- 2021 tarihli bir çalışmada C4.5 ağacı %88,56, Naive Bayes %82,49, yapay sinir ağı %85,95 doğruluk vermiş.

> **Ders sonrası not:** Sunumda %97'nin SVM ve KNN ile elde edildiği, daha sonra da Naive Bayes'in %88'de, yapay sinir ağının %82'de kaldığı söylendi. Slayta göre %97 komşuluk bileşen analiziyle elde edilmiştir (SVM ve KNN bunun altındadır); %88,56 C4.5'e, %82,49 Naive Bayes'e, %85,95 yapay sinir ağına aittir.

Özgün değer olarak dört madde sayılır: farklı algoritma kombinasyonları ve hassas parametre optimizasyonuyla literatürdeki doğrulukları aşmak; sağlık kuruluşlarıyla protokoller yaparak önceki çalışmalardan çok daha büyük bir veri seti oluşturmak; sağlık kuruluşlarından merkez laboratuvara sürekli veri akışı sağlayan bir sunucu altyapısı kurmak; sağlık çalışanlarının veri girişi yapıp sonuç alabileceği web tabanlı bir uygulama geliştirmek. Araştırma soruları: makine öğrenmesi yöntemleri geleneksel yöntemlerin yerine kullanılabilir mi, literatürdeki doğrulukların üzerine çıkılabilir mi, sistem tüm sağlık paydaşlarınca etkin biçimde kullanılabilir mi?

### 5.2 Yöntem

Yöntem iş paketleriyle eşleştirilmiş aşamalardan oluşur:

- Sağlık kuruluşlarıyla (hastane, laboratuvar) toplantılar yapılıp kapsam ve sorumlulukları belirleyen protokollerin imzalanması.
- Kuruluşlarda gerekli internet ve sunucu altyapısının kurulması ve geçmiş ile güncel verileri merkez laboratuvara aktaracak çift yönlü bir web servisin yazılması (ekrandan, 01:35:00).
- Ön işleme (ekrandan, 01:30:00): ham veri doğrudan modele verilemez. Verilerin temizlenmesi (tekrarlanan, ilgisiz ya da eksik verilerin kaldırılması, aykırı değerlerin ve hataların düzeltilmesi) ve dönüştürülmesi (temel bileşen analiziyle boyut azaltma, kategorik verilerin one-hot kodlanması).
- Veri setinin eğitim, test ve doğrulama olarak ayrılması: tabakalı örnekleme (stratified sampling) ve k katlı çapraz doğrulama (k-fold cross-validation); amaç genelleme yeteneğini artırmaktır.
- Model eğitimi: lojistik regresyon, komşuluk bileşen analizi, KNN, SVM, ELM ve rastgele orman. Literatürde düşük kalan Naive Bayes ve yapay sinir ağları kullanılmayacaktır.
- Optimizasyon: topluluk öğrenmesi ve hiperparametre optimizasyonu (grid search, çapraz doğrulama). Hedef en az %90, nihai amaç literatürü aşan (state of the art) bir modeldir. Sunucu, sağlıkta %97'nin bile yetersiz kalabileceğini, çünkü bunun 100 tahminden yaklaşık 3'ünün yanlış olması anlamına geldiğini söyler. Değerlendirme ölçütleri doğruluk, kesinlik, duyarlılık, F1 skoru ve özgüllüktür; çıktı ikilidir (hasta/değil).
- Web tabanlı uygulama: hemşire ve doktorların veri girişi yapacağı, modelin entegre edileceği ve sonucu kuruluşa geri gönderecek bir uygulama; performans ve güvenlik testlerinden sonra canlıya alınması.

> **Ek bilgi (derste anlatılmadı):** İkili sınıflandırmada doğruluk $(TP+TN)/(TP+TN+FP+FN)$, kesinlik $TP/(TP+FP)$, duyarlılık $TP/(TP+FN)$, özgüllük $TN/(TN+FP)$ ve F1 skoru kesinlik ile duyarlılığın harmonik ortalamasıdır. Tıbbi tarama problemlerinde hastaları kaçırmamak için duyarlılık çoğu zaman doğruluktan daha önemli görülür.

### 5.3 Proje yönetimi, riskler ve yaygın etki

Proje 15 ay ve altı iş paketidir: protokoller (1-3. aylar), altyapı ve veri toplama (2-5), ön işleme (4-9), model eğitimi (6-11), performans değerlendirme ve optimizasyon (8-13), uygulama geliştirme, test ve yayınlama (13-15). Riskler ve tedbirler: farklı disiplinlerden paydaşlarla ortak dil kuramama (talepleri doğru anlamak için demo gösterimleri), altyapı maliyetinin öngörülenden yüksek çıkması (sponsor desteği), ham verilerde hata (birden çok kaynaktan alınan verilerin çapraz kontrolü), eğitimin çok uzun sürmesi (sisteme grafik işlemci eklenmesi), hedef başarıya ulaşılamaması (parametrelerin değiştirilip optimizasyonun tekrarı), sunucunun çökmesi (bakım-onarım anlaşmaları).

Yaygın etki tablosunda (ekrandan, 01:40:00) bilimsel çıktı olarak tıp alanında bir dergide makale, ekonomik çıktı olarak geliştirilen uygulamanın patentlenmesi, araştırmacı yetiştirme çıktısı olarak da benzer projelere (nadir genetik hastalıkların ya da diyabetin tespiti) örnek oluşturması yer alır. Paylaşım etkinlikleri paydaş kuruluşlarla toplantı, üç günlük seminer ve proje web sayfasıdır. Toplumsal etki erken teşhisle toplum sağlığına katkı, ekonomik etki hastanelerin teşhis masraflarının azalmasıdır. Bütçe 1001 kalemlerine göre (makine-teçhizat, sarf malzemesi, hizmet alımı, temsil ve tanıtma, seyahat) yaklaşık 563 bin TL olarak sunulur.

<!-- BELİRSİZ: Bütçe alt kalemlerinin bazı sayıları altyazıda bozuk (günlük araç kirası, toplam kilometre, yakıt fiyatı). Temsil-tanıtma kalemleri tek tek toplandığında 32.000 TL ediyor, sunumda bu kalemin toplamı 27.000 TL olarak söyleniyor; genel toplam büyük olasılıkla 27.000 TL ile tutarlı. -->

### 5.4 Hocanın geri bildirimi

Hoca kaynakça slaytını açtırır (ekrandan, 01:45:00) ve makalelerde kan verisinin nasıl kullanıldığını sorar. Verinin tam kan sayımı (hemogram) sonuçları olduğu, büyük ölçüde sayısal parametrelerden (MCV, MPV gibi) oluştuğu netleşir.

Sonra yapay sinir ağının düşük başarısını sorar: bu hangi yapay sinir ağıdır? Grup makalede yalnızca "yapay sinir ağı" yazdığını söyler. Hoca bunun makalenin yetersizliğini gösterdiğini belirtir: bir makale çok katmanlı algılayıcı mı, ileri beslemeli ağ mı kullandığını, geri yayılımla mı eğittiğini, optimizasyonda Levenberg-Marquardt gibi bir yöntem kullanıp kullanmadığını vermelidir. Yapay sinir ağları çok sayıda hiperparametresi olan modellerdir; veriyi doğrudan bir araca verip ayrıntıya inmeden alınan düşük bir başarı yöntemin sınırını göstermez. Uygun kullanıldığında çok yüksek başarı verebilirler ve derin öğrenmeyle birlikte modern yapay zekânın temelini oluştururlar.

Hoca daha yüksek başarı elde eden çalışmaların ne yaptığını, aynı veri setini kullanıp kullanmadığını da sorar; grup bu ayrıntılarda eksik olduklarını kabul eder. Ardından topluluk öğrenmesine geçilir.

**Soru:** Topluluk (ensemble) derken sayılan modellerin (rastgele orman, ELM, KNN vb.) her birinin "hasta" ya da "değil" kararına bakıp çoğunluğu mu alacaksınız, yoksa başka bir topluluk yaklaşımı mı? **Cevap:** Öğrenci, modellerin birbirinin çıktısını girdi olarak kullanabileceği daha yapısal bağlantılar olabileceğini ve boosting, bagging, rastgele alt uzaylar gibi tekniklerin kullanılabileceğini söyler. Hoca, sayılan yöntemler arasında topluluk yöntemi olarak yalnız rastgele ormanın bulunduğunu ve rastgele ormanın zaten bagging'in en bilinen örneği olduğunu hatırlatır.

> **Ek bilgi (derste anlatılmadı):** Bagging, eğitim verisinden yerine koymalı örneklemlerle birçok model eğitip kararlarını oylamayla birleştirir; rastgele orman buna her bölünmede rastgele öznitelik alt kümesi seçmeyi ekler. Boosting modelleri sırayla eğitir ve her yeni model öncekilerin hata yaptığı örneklere ağırlık verir. Bir modelin çıktısını başka bir modele girdi yapan yaklaşım ise yığınlama (stacking) olarak bilinir.

Son olarak hoca, kanın mikroskop görüntüsünü alıp görüntü işleme ve derin öğrenmeyle analiz eden çalışmalara bakılıp bakılmadığını sorar. Tıpta hücre sayımı için bilinen teknikler yapay zekâyla otomatikleştirilmektedir; hücre görüntülerine doğrudan görüntü işleme, sinyal işleme ve makine öğrenmesi uygulayan yaklaşımlar da vardır. Hoca bunların literatür olarak incelenmesini önerir ve grubun genel olarak ayrıntılı araştırma yaptığını belirtir.

## 6. Geri bildirimlerden çıkan genel ilkeler

Hocanın dört sunuma verdiği geri bildirimler, TÜBİTAK 1001 gibi bir araştırma projesi önerisi yazarken uyulması gereken ilkeler olarak toplanabilir:

- Özgün değer literatüre atıfla kurulur. Benzer çalışmalar kaynaklarıyla anlatılır, eksikleri gösterilir ve önerinin bu eksiği nasıl kapattığı açıklanır. "Benzer çalışma bulamadık" tek başına kabul edilmez.
- Yöntem somut olur. Algoritma ve sürümü, girdi ve çıktılar, öznitelikler ve seçim gerekçesi yazılır. "En uygun yöntemi seçeceğiz" ya da "genel bir inceleme yapacağız" gibi ifadeler bir proje önerisine değil bir derlemeye aittir ve reddin en belirgin sebeplerindendir.
- Başarı ölçütü ölçülebilir olur. Hangi metriğin kullanılacağı ve hangi değerin neden başarı sayılacağı belirtilir.
- Araçlar doğru adlandırılır. Yardımcı bir kütüphaneyi ana araç gibi sunmak hatadır; ekip üyeleri birbirinin yazdığını denetler.
- Zaman planı iş yüküyle uyumlu olur. Veri toplama ve ölçüt belirleme gibi adımların süresi gerçekçi tahmin edilir.
- Sunum ile rapor tutarlı olur; tablolar ve numaralandırma örtüşür.
- Akış mantıklı olur: gerekçe ve istatistikler girişte, kaynaklarıyla verilir; ardından yöntem, iş paketleri, riskler ve çıktılar gelir. Sunum süresi bölümler arasında dengeli dağıtılır.
- Literatür derinlemesine okunur. Bir makaledeki sonuç, yöntemin hangi ayrıntılarla uygulandığı bilinmeden genellenmez; ayrıntı vermeyen makaleler temkinle değerlendirilir.

## Örnek Sorular

1. (derste sözlü, 00:22:38) Önerinizde literatür çalışması yok. Bu tarz bir çalışma daha önce hiç yapılmamış mı; benzer çalışmalar varsa özgün değerinizi nasıl göstermelisiniz?

> **Cevap (derste verildi):** Benzer çalışmalar (ör. yalnız tek platforma odaklananlar) kaynak gösterilerek anlatılmalı, eksikleri belirtilmeli ve önerinin bu eksikleri nasıl kapattığı açıklanmalıdır; yenilik bu karşıtlıktan çıkar.

2. (derste sözlü, 00:24:26) "YOLO kullanacağız" demek yöntem bölümü için yeterli mi?

> **Cevap (derste verildi):** Hayır. YOLO'nun birçok sürümü vardır; hangi sürümün, hangi girdi ve çıktıyla, neden seçildiği yazılmalıdır. Genel ifadeler proje reddinin en belirgin sebeplerindendir.

3. (derste sözlü, 00:48:15) Projenin gerekçesini ve istatistiklerini veren slayt sunumun sonunda yer alıyor. Bu slayt nereye konmalıdır?

> **Cevap (derste verildi):** Girişe. Gerekçe başta verilir; ardından onu dolduracak yöntem, iş paketleri, risk analizi ve çıktılar adım adım anlatılır. Sayısal değerlerin kaynakları gösterilir.

4. (derste sözlü, 01:16:26) NumPy ile makine öğrenmesi nasıl yapılacak?

> **Cevap (derste verildi):** NumPy makine öğrenmesiyle yalnız dolaylı ilişkili bir sayısal hesaplama kütüphanesidir; öneride asıl makine öğrenmesi kütüphanesi ve yöntemi belirtilmelidir.

5. (derste sözlü, 01:19:05) Çıktınız iki durumlu ise başarı yüzdesi derken hangi metrikten söz ediyorsunuz ve %70 ya da %85 eşiklerini neye göre belirlediniz?

> **Cevap (derste verildi):** Doğruluk, kesinlik ya da duyarlılıktan hangisinin kullanılacağı ve eşiklerin dayanağı belirtilmelidir; ölçüt belli olmadan bu eşikler anlamsızdır.

6. (derste sözlü, 01:19:48) Böyle ayrıntılı bir proje altı ayda bitebilir mi?

> **Cevap (derste verildi):** Hocaya göre hayır; ölçütleri belirlemek bile 4-5 ay sürebilir, veri toplamayla birlikte belirli bir cihaz üzerinde 12-18 ay daha makuldür.

7. (derste sözlü, 01:20:45) Enerji tahmini için lineer regresyon kullanılacaksa faktörler belli mi?

> **Cevap (derste verildi):** Belirlenmemiş faktörlerle öneri yapılamaz; kullanılacak öznitelikler (ör. cihazın günlük kullanım süresi, hacmi) raporda tek tek yazılmalıdır.

8. (derste sözlü, 01:43:45) Literatürdeki makalelerde kan verisi nasıl kullanılmış, verinin türü nedir?

> **Cevap (derste verildi):** Tam kan sayımı (hemogram) sonuçları; MCV, MPV gibi büyük ölçüde sayısal parametreler.

9. (derste sözlü, 01:44:41) Yapay sinir ağının düşük başarı verdiği çalışmada hangi yapay sinir ağı kullanılmış?

> **Cevap (derste verildi):** Makalede yalnız "yapay sinir ağı" yazıyor. Hoca, ağ türü (çok katmanlı algılayıcı, ileri beslemeli), eğitim yöntemi (geri yayılım) ve optimizasyon (ör. Levenberg-Marquardt) verilmeden sonucun yorumlanamayacağını ve bunun makalenin yetersizliğini gösterdiğini söyledi.

10. (derste sözlü, 01:47:34) Topluluk (ensemble) öğrenmesi derken modellerin kararlarının çoğunluğuna mı bakılacak, yoksa başka bir topluluk yaklaşımı mı kullanılacak?

> **Cevap (derste verildi):** Öğrenci boosting, bagging ve rastgele alt uzayları saydı; hoca, sayılan yöntemlerden yalnız rastgele ormanın topluluk yöntemi olduğunu ve bagging'in en bilinen örneği olduğunu hatırlattı.

11. (derste sözlü, 01:48:54) Kanın mikroskop görüntüsünü alıp görüntü işleme ve derin öğrenmeyle tespit yapan çalışmalara baktınız mı?

> **Cevap (derste verildi):** Grup ayrıntılı bakmamıştı. Hoca, hücre sayımını yapay zekâyla otomatikleştiren ve hücre görüntülerine doğrudan görüntü işleme ve derin öğrenme uygulayan çalışmaların literatürde incelenmesini önerdi.

## Dersin Toparlaması

Bu derste dört grup, TÜBİTAK 1001 formatında araştırma projesi önerilerini sundu: sosyal medyada iki aşamalı (nesne tespiti + görüntü sınıflandırma) kötü içerik tespiti, otonom sistemlerin siber güvenliği, akıllı ev uygulamaları için makine öğrenmesi başarım ölçütleri ve hemogram verilerinden Akdeniz anemisi tespiti. Sunumlar özgün değer, yöntem, proje yönetimi ve yaygın etki bölümlerini izledi ve dönem boyunca anlatılan 1001 yapısının uygulamadaki karşılığını gösterdi.

Dersin asıl öğretici kısmı hocanın geri bildirimleriydi. Özgün değer literatüre atıfla kurulmalı, yöntem algoritma sürümü, girdi-çıktı ve özniteliklere kadar somutlaştırılmalı, başarı ölçütleri ölçülebilir metriklere dayanmalı, zaman planı gerçekçi olmalı, rapor ile sunum tutarlı olmalı ve gerekçe girişte verilmelidir. Literatürü okurken de makalelerin yöntem ayrıntılarına bakılmalı, ayrıntı vermeyen sonuçlar temkinle değerlendirilmelidir. Sunumlar bir sonraki derste kalan gruplarla sürecektir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
