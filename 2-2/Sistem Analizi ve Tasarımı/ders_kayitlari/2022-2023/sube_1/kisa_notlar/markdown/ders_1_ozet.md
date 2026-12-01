# Ders 1 Çalışma Özeti

## Genel Konular

- Dersin amacı ve kapsamı
  - Ders, bir sistemin içinde bilgi sisteminin yerini, hangi bilgi sistemi tiplerinin bulunduğunu ve bir bilgi sistemini geliştirmek için hangi işlerin yapıldığını öğretmeyi hedefler.
  - Asıl hedef, bir ekip içinde bir bilgi sistemini baştan sona (ön inceleme, fizibilite, analiz, tasarım, veri tabanı, kodlama, test, geçiş) tasarlayıp gerçekleştirebilmektir.
  - Aynı adlı dersler başka bölümlerde farklı içeriktedir: elektrik mühendisliğinde devrelerin sistem analizi, endüstri mühendisliğinde endüstriyel sistemin elemanları, işletmede temel bilgisayar bilgisi ağırlıklıdır. Bu derste odak bilgi sistemidir.
- Dersin konu akışı (ekrandan, 00:05:00)
  - Giriş ve sistem tanımı; sistem tipleri, sistem tarafları ve sistem geliştirme süreci (şelale / doğrusal model).
  - Ön inceleme, fizibilite (olurluluk) çalışmaları ve zaman fizibilitesi (Gantt ve PERT diyagramı uygulaması).
  - Sistem analizi: veri toplama, iş analizi, kullanım senaryoları; veri modelleme ve fonksiyonel çözümleme; nesneye yönelik çözümleme; veri akış diyagramları.
  - Sistem tasarımı: mimari tasarım (yapı diyagramı, ardışıl diyagram); girdi, çıktı, veri yapısı ve arabirim tasarımları.
  - Veri tabanı tasarımı (giriş düzeyinde veri modelleme), kodlama, test süreçleri, yeni sisteme geçiş, bakım ve destek süreçleri; örnek vaka çalışması.
- Ön inceleme ve fizibilite
  - Ön incelemede mevcut sistem (varsa eski bilgi sistemi ya da elle yürütülen sistem), donanım envanteri, kullanılan yazılımlar ve müşterinin neden memnun olmadığı incelenir.
  - Sonunda ya yeni sistem ya da mevcut sistemin bakımı kararı verilir. Bir problemin birden fazla çözüm yolu vardır; her birinin olurluluğu (fizibilitesi) değerlendirilir.
  - Zaman fizibilitesi: analiz, tasarım ve teslimin ne zaman yapılacağının planlanması.
- Analiz ile tasarım arasındaki fark
  - Analizde problem farklı bakış açılarından anlaşılmaya çalışılır; tasarımda toplanan bilgilere göre çözümün modeli kurulur.
- Sistemin tanımı ve yapısı
  - Sistem, bir hedef ya da amacı gerçekleştirmek üzere bir arada çalışan, birbiriyle ilişkili parçalardan oluşan, girdi ve çıktıları olan, sınırları belirlenmiş bir bütündür.
  - Sistem yapısının öğeleri: girdi, çıktı, bileşen, ilişki, ortam, sınır, arabirim.
- Sistem hiyerarşisi
  - Sistemler hiyerarşiktir: her sistemin bir üst sistemi ve onu oluşturan alt sistemleri vardır.
- Bileşen, ilişki, amaç
  - Bileşen fiziksel (araba motoru) ya da bir faaliyet (pazarlama) olabilir; ilişki bileşenler arası her tür ve yöndeki akıştır; amaç bir gereksinimi karşılamaktır.
- Geri besleme
  - Girdi, işlem, çıktı zincirinde çıktılar ölçülür, değerlendirilir; sonuca göre girdiler ya da işlemler iyileştirilir.
- Örnek sistemler: üniversite, hastane, şehir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Sistem tanımının üç temel öğesi
  - Bir sistem tanımı içinde mutlaka bileşenler, bileşenler arasındaki ilişkiler ve amaç yer almalıdır.
- Analiz ile tasarımı karıştırmamak
  - Analiz "problem nedir?" sorusunu, tasarım "çözüm nasıl kurulur?" sorusunu cevaplar. Analizde olayla ilgili farklı kişilerden (kasiyer, stok sorumlusu, müşteri vb.) bilgi toplanır.
- Kalitede süreklilik
  - Geri beslemeye dayalı değerlendirme bir kez yapılıp bırakılmaz; belli aralıklarla tekrarlanır. Bütün kalite kavramlarında süreklilik esastır.
- Hiyerarşik gösterim
  - Karmaşık bir sistem tek parça incelenmez, alt sistemlere ayrılır. Hiyerarşi iç içe kutular (daireler) ya da ağaç yapısıyla gösterilebilir; hangisi kullanışlıysa o seçilir.
- Bilgi sistemi konusu seçimi
  - Çok kullanılmış konular (kütüphane, otel, hastane bilgi sistemi) yerine, gerçek hayatta bilgi toplanabilecek, çevredeki küçük kurumların işini kolaylaştıracak özgün konular tercih edilmelidir.

## Kısa Tekrar Notları

- Sistem = amaç + bileşenler + bileşenler arası ilişkiler + girdi/çıktı + sınır.
- Ortam: sistemle etkileşen diğer sistemlerin bulunduğu dış dünya. Sınır sistemi ortamdan ayırır; arabirim sınırdaki bağlantı noktasıdır.
- Üst sistem / alt sistem: üniversite → fakülteler → bölümler → araştırma grupları.
- Bileşen: fiziksel ya da faaliyet. İlişki: zamansal, neden-sonuç, enerjinin korunumu, mantıksal ya da matematiksel.
- Amaç: insan yapısı her nesne bir gereksinimden doğar; amaç bu gereksinimi karşılamaktır.
- Üniversite: girdi yeni öğrenciler, yeni öğretim üyeleri, geri bildirimler; çıktı mezunlar ve bilimsel yayınlar; ilişkileri yönetmelikler belirler.
- Hastane: girdi sağlık hizmeti talepleri ve kaynaklar; çıktı sunulan hizmetler, gelirler, istatistikler ve tutum değişiklikleri.
- Geri besleme: çıktı ölçülür → değerlendirilir → girdi ya da işlem iyileştirilir → tekrar ölçülür.
- MÜDEK (ulusal) ve ABET (uluslararası) mühendislik programı değerlendirme ölçütleri, geri beslemeye dayalı kalite sistemlerine örnektir.
- Bilgi sistemi geliştirme süreci: ön inceleme → fizibilite → analiz → tasarım → veri tabanı → kodlama → test → geçiş → bakım/destek.

## Detaylı Açıklamalar

Dersin bakış açısı tek bir programı yazmaktan bir bilgi sistemini bütün olarak kurmaya yükselir. Bir bilgi sistemi geliştirilirken önce mevcut durum incelenir (ön inceleme): daha önce bir bilgi sistemi var mı, donanım envanteri ve kullanılan yazılımlar neler, müşteri neden memnun değil, sistemin tıkandığı nokta nedir. Bu incelemenin sonunda ya yeni bir sistem kurulmasına ya da mevcut sistemin onarılarak sürdürülmesine karar verilir. Problemin birden fazla çözüm yolu (donanım ve yazılım alternatifleri) ortaya konur ve her birinin olurluluğu değerlendirilir. Zaman fizibilitesinde sürecin ne zaman başlayacağı, analizin, tasarımın ve teslimin ne zaman yapılacağı planlanır; bunun için Gantt ve PERT diyagramları kullanılır.

Analiz aşamasında problem farklı muhatapların gözünden anlaşılmaya çalışılır. Hocanın örneğinde bilgisayar destekli bir fatura hazırlama uygulamasında kasadaki kişi, malın stokta olup olmadığını izleyen kişi, sayımı yapan kişi ve müşteri gibi farklı taraflar vardır. Her birinin ihtiyacını ve işin nasıl yürüdüğünü anlamak için bu kişilerden veri toplanır, sonra veri modelleme ve fonksiyonel çözümleme ile analiz edilir. Tasarımda ise bu bilgilere göre yazılımın adımları ve modelleri kurulur: klasik yaklaşımda yapı diyagramı (structure diagram), nesneye yönelik yaklaşımda ardışıl (sequence) diyagramlar oluşturulur; ayrıca girdi, çıktı, veri yapısı ve arabirim tasarımları yapılır. Sonraki adımlar veri tabanı tasarımı, kodlama standartları, test süreçleri, eski sistemden yeni sisteme geçişin hazırlığı ve yürütülmesi, kullanım sırasında bakım (maintenance) ve destektir.

Sistem, bir amacı gerçekleştirmek için bir arada çalışan, birbiriyle ilişkili parçalardan oluşan, girdi ve çıktıları olan, sınırları belirlenmiş bir bütündür. Slayttaki şekilde (ekrandan, 01:00:00) bir sınır çizgisi içinde birkaç bileşen ve bunlar arasında ilişki okları vardır; dışarıdan girdi gelir, dışarıya çıktı gider, sınırın dışı ortamdır ve sistem diğer sistemlerle sınırdaki arabirim üzerinden ilişki kurar. Slayttaki tanımlar (ekrandan, 01:05:00):

- Bileşen: sistemin elemanıdır. Bir arabanın motoru gibi fiziksel olabileceği gibi bir işletmede pazarlama gibi bir faaliyet de olabilir.
- İlişki: sistemin bileşenleri arasındaki her tür ve yöndeki akıştır. Zamansal, neden-sonuç, enerjinin korunumu, mantıksal ya da matematiksel olabilir.
- Amaç: insan yapısı olan her nesne belli bir gereksinimden doğmuştur; temelde amaç bu gereksinimleri karşılamaktır. Amaçların gerçekleştirilmesi, insan-makine sistemlerini yaratmak için harcanan ekonomik kaynakların ekonomik bir doğrulamasıdır.

Üniversite örneğinde girdiler yeni giren öğrenciler, yeni katılan öğretim üyeleri ve staj yerlerinden gelen formlar gibi geri bildirimlerdir. Mevcut öğrenciler ve öğretim üyeleri, bölümler (alt sistemler), laboratuvarlar, araştırma grupları, mekânlar, kütüphanedeki kitaplar, ders müfredatları bileşenlerdir. Bileşenler arasındaki ilişkileri (öğrencinin, öğretim üyesinin ve üniversitenin karşılıklı sorumlulukları) yönetmelikler belirler. Ortamda öğrenciler ve aileleri, mezunların çalıştığı ve öğrencilerin staj yaptığı iş yerleri, öğrenci gönderen liseler vardır; üst sistem olarak Yükseköğretim Kurulu ve diğer üniversiteler sayılabilir. Çıktılar mezunlar ve öğretim üyelerinin bilimsel yayınları, araştırma raporlarıdır. Üniversitenin kalitesi çıktılara (mezunların ne kadar ve ne kadar hızlı iş bulduğuna) bakılarak sorgulanır.

Geri beslemede çıktılar üzerinde ölçüm yapılır, değerlendirilir ve buna göre ya girdiler ya da sistemin içindeki işlemler ve ilişkiler iyileştirilir. MÜDEK (Türkiye'deki mühendislik programları için) ve ABET (uluslararası) bu tür değerlendirme ölçütleridir: öğrencilerin, öğretim üyelerinin memnuniyeti, staj yerlerinin ve mezunları çalıştıran kurumların görüşleri, yayınlar değerlendirilir, tavsiyeler verilir ve sonuca göre sertifika verilir ya da verilmez. Değerlendirme birkaç yılda bir tekrarlanarak süreklilik sağlanır. Hocanın örneğinde böyle bir değerlendirmede disiplinlerarası çalışma eksikliği görülünce farklı bölümlerden öğrencilerin birlikte proje geliştirdiği bir ders eklenmiştir; bu, çıktıdan gelen geri beslemeyle işlemin iyileştirilmesine örnektir.

Hastane örneğinde girdiler sağlık hizmeti talepleri, gerekli kaynaklar (iş gücü, sağlık görevlileri, doktorlar, yatırım, teknoloji), toplumun davranış değerleri, formaliteler, yetkiler ve yöneticilik yetenekleridir. Bu kaynaklar dönüştürme işlemleriyle çıktılara çevrilir: hastalara sunulan hizmetler ve hastane gelirleri; ayrıca hizmetlerin geliştirilmesi için istatistikler ve tutumların olumlu yönde değişmesi geri besleme niteliğindedir. Karmaşık bir sistem olduğu için hastane hasta bakım sistemi, hasta destek sistemi, halkla ilişkiler sistemi gibi alt sistemlere ayrılır.

Şehir örneği sistem hiyerarşisini gösterir (ekrandan, 01:25:00): şehrin içinde caddeler, caddelerin içinde binalar, her binanın içinde ısıtma, enerji, su, güvenlik ve aydınlatma sistemleri bulunur. Aynı şekilde bir şirketin departmanları da hiyerarşik bir yapıyla gösterilebilir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
