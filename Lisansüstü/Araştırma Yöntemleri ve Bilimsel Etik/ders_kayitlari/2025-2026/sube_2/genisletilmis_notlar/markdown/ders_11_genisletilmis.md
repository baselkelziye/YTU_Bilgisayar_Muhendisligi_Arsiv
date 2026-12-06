# Ders 11 Genişletilmiş Notu: TÜBİTAK 1512 Proje Önerisi Sunumları ve Değerlendirme

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Oturumun biçimi ve sunumda iletişim
- 2. Yerli döviz transfer sistemi önerisi
- 3. Deprem riski ve kentsel dönüşüm platformu önerisi
- 4. Kurutma makinesi suyunun geri kazanımı önerisi
- 5. Çok modaliteli duygu analizi platformu önerisi
- 6. Yapay zeka destekli işe alım ve yetkinlik platformu önerisi
- 7. VR ve sensör destekli fobi terapisi platformu önerisi
- 8. Hocanın genel değerlendirmesi
- Örnek Sorular
- Dersin Toparlaması

## 1. Oturumun biçimi ve sunumda iletişim

Bu kayıt yeni bir konu anlatımı değildir. Dönem boyunca hazırlanan TÜBİTAK 1512 proje önerilerinin sunulduğu ilk oturumdur. Gruplar sunum takvimindeki sıraya göre ekranlarını paylaşıp önerilerini anlatır; her sunumdan sonra soru-cevap için zaman ayrılır. Hoca sunumlar sırasında yorum yapmamayı tercih eder: bir gruba verilen geri bildirimin sonraki grupların sunumunu değiştirmesini istemez, herkesin hazırlandığı hâliyle sunmasını ister. Bütün değerlendirmeyi dersin sonuna bırakır (bkz. Bölüm 8).

Oturumun başında hoca sunumun yalnız slaytlardan ibaret olmadığını hatırlatır. Sunumun bir kısmı karşıdakiyle iletişimdir: refleksler, hâl ve hareket, çevrimiçi ortamda kameranın açık olması gibi unsurlar bu iletişimin parçasıdır. Önceki derslerde konuşulan sunum teknikleri burada uygulamaya dökülür.

> **Hocanın vurgusu:** Sunum teknikleri yalnız bilinmekle kalmamalı, uygulanmalıdır; dinleyiciyle iletişim sunumun ayrılmaz bir parçasıdır.

> **Ek bilgi (derste anlatılmadı):** TÜBİTAK 1512 "Teknogirişim Sermayesi Destekleme Programı" (bugünkü adıyla Bireysel Genç Girişim / BiGG) büyük olasılıkla girişimcilerin teknoloji tabanlı iş fikirlerini aşamalı olarak destekleyen bir programdır. Başvuruda iş fikri, yenilikçi yön, iş paketleri, bütçe ve ticarileşme planı değerlendirilir.

## 2. Yerli döviz transfer sistemi önerisi

İlk grup, Türk bankaları arasındaki döviz transferlerinde SWIFT yerine kullanılabilecek yerli bir döviz transfer sistemi önerir. Amaç, komisyon ve ücretlerin yurt dışındaki aracı kurumlara gitmesini önlemek, transferleri hızlandırmak ve maliyeti düşürmektir.

### 2.1 Mevcut durum ve sorun tespiti

Grup mevcut durumu beş başlıkta özetler (ekrandan, 00:05:00):

- Gecikme: SWIFT üzerinden yapılan döviz transferleri 2-3 gün sürüyor ve işlemleri yavaşlatıyor; yurt dışındaki resmi tatiller süreyi daha da uzatabiliyor.
- Yüksek maliyet: aracı (muhabir) bankaların ücretleri transfer maliyetini artırıyor ve son kullanıcıya yansıyor.
- Döviz kuru riski: çok günlük ödemeler göndericiyi kur kayıplarına maruz bırakıyor.
- Sınırlı şeffaflık ve izlenebilirlik: işlem bir listeye takıldığında gönderen taraf süreçten geç haberdar oluyor; mevcut model risk yönetimini ve müşteri memnuniyetini engelliyor.
- Operasyonel verimsizlik: süreç karmaşıklığı genel giderleri ve gecikmeleri artırıyor.

Grup, yüksek tutarlı ve yurt dışına yapılan transferlerde uluslararası düzenlemeler gereği SWIFT'in kullanılmaya devam edeceğini, önerinin yurt içindeki bankalar arası döviz transferlerini hedeflediğini vurgular.

### 2.2 Çözüm ve proje kapsamı

Önerilen sistemde veriler yurt içinde kalır, işlemler JSON biçimli API'ler üzerinden hızlı yapılır, arada aracı olmadığı için ek ücret kesilmez ve süreç bankacılık düzenleyicisinin denetimine açık olduğu için şeffaftır. Hedefler üç ana unsura dayanır: maliyet, hız ve şeffaflık (güvenilirlik). Grup aktarım sürelerinin dakikalara, transfer maliyetinin SWIFT'e kıyasla onda bire kadar inebileceğini öne sürer.

Proje kapsamı dört modül olarak tanımlanır (ekrandan, 00:15:00):

- Mesajlaşma katmanı (güvenli FX mesaj aktarımı): bankalar arasında FX transfer mesajlarını gönderir, güvenli JSON tabanlı API'ler kullanır, mesaj bütünlüğünü ve kimlik doğrulamasını sağlar.
- Takas (clearing) katmanı (yurt içi mutabakat ve uzlaşma): yurt içi bir takas odası işletir; örnek olarak Takasbank ya da lisanslı bir finansal teknoloji kuruluşu verilir; işlemleri uzlaştırır.
- Kayıt ve denetim modülü (izlenebilirlik): işlem günlüklerini zaman damgalarıyla yakalar, ilgili tarafları, tutarları ve para birimini kaydeder, adli denetim ve uyuşmazlık çözümünü destekler.
- Uyumluluk modülü (yasal ve gizlilik kontrolleri): merkez bankasının gerekliliklerini karşılar, MASAK raporlama gerekliliklerine ve veri gizliliği için KVKK'ya uygundur.

### 2.3 Kapsam dışı alanlar, plan ve riskler

Grup, projenin sınırlarını netleştirmek için kapsam dışında kalan alanları ayrı bir slaytta gösterir (ekrandan, 00:20:00): gişe ekranları gibi müşteriye dönük arayüzler ve entegrasyonları, FATF ve SEPA gibi uluslararası uyumluluk konuları bu aşamada ele alınmaz; odak Türkiye'deki temel döviz transferi altyapısıdır; dışarıda kalan alanlar gelecekteki aşamalara ya da ayrı projelere bırakılır.

Zaman çizelgesi 15 aya yayılır; son aşamada prototip analizi, sistem performansı ve ekonomik etki raporu hazırlanıp paydaşlarla paylaşılır. Riskler arasında düzenleyici kurumlarla iletişim ve onay gecikmeleri, teknoloji performans eksiklikleri ve yeniliğe karşı piyasa kabul direnci sayılır; güvenlik tarafında ISO 27001 ve sızma (penetrasyon) testleri anılır.

Sunum sırasında grup "ülkede kara paranın aklanmasıyla ilgili çalışmalar var" anlamına gelen bir cümle kurunca hoca araya girer. Kayıt altındaki bir sunumda yanlış anlaşılmaması için doğrusunun "kara paranın aklanmasının engellenmesine yönelik çalışmalar" olduğunu belirtir.

> **Hocanın vurgusu:** Sunumda, hele kayıt altındayken, cümleler yanlış anlaşılmayacak biçimde dikkatle kurulmalıdır.

## 3. Deprem riski ve kentsel dönüşüm platformu önerisi

İkinci sunum, vatandaşların yaşadıkları ya da yaşamayı planladıkları binaların depreme karşı ne kadar güvenli olduğunu şeffaf biçimde öğrenmelerini sağlayacak bir platform önerir.

### 3.1 Problem ve çözüm

Problem maddeler hâlinde verilir (ekrandan, 00:30:00): vatandaş doğru bilgiye ulaşamıyor; binaların risk seviyeleri şeffaf değil; belediyelerde teknik ekip yükü çok yüksek; kentsel dönüşüm süreçleri yavaş ve belirsiz; süreç takibi karmaşık; konut seçiminde deprem riski hesaba katılmıyor. Grup ayrıca resmî denetim süreçlerinin yavaş ilerlediğini ve kamu kurumlarının yürüttüğü süreçlerin vatandaşa açık olmadığını söyler.

Çözümde kullanıcı uygulamaya giriş yapar, binanın fotoğrafını çekip yükler. Evrişimli sinir ağı (CNN) tabanlı bir görüntü analiz modeli kolon ve kirişlerdeki çatlaklar başta olmak üzere hasar belirtilerini analiz eder. Bu analiz, coğrafi bilgi sistemi (CBS) üzerindeki zemin, yoğunluk ve deprem risk katmanlarıyla birleştirilir; yani yalnız binanın görünümüne değil, çevresel riske de bakılır. Risk belirli bir eşiğin üzerindeyse sistem belediyeye otomatik uyarı gönderir; belediyenin teknik ekibi sahada doğrulama yapıp sonucu sisteme işler. Vatandaş başvurusunun aşamalarını (başvuru alındı, analiz, belediye doğrulaması, sonuç) izleyebilir.

Teknoloji yığını olarak CBS analizi için PostGIS, mobil harita için Mapbox, hem Android hem iOS için Flutter, arka uç için FastAPI ya da Node.js, veri güvenliği için SSL ile şifreleme ve KVKK uyumu sayılır.

### 3.2 Yenilikçi yön ve teknik doğrulama

Yenilikçi yön ayrı bir slaytta toplanır (ekrandan, 00:35:00): hibrit yapay zeka modeli (görsel ve yapısal veri), bina seviyesinde risk haritalandırma, süreç takibi sağlayan ilk platform, vatandaş geri bildirimli doğrulama, sigorta ve emlak sektörleriyle entegrasyon ve yapay zeka çıktılarının belediye tarafından doğrulanması. Grup, yapay zeka çıktısının doğrudan kabul edilmediğini, sahada teknik ekip tarafından onaylandığını; kullanıcı sayısı arttıkça verinin ve modelin iyileştiğini vurgular.

Teknik başarının ölçülebilir ölçütlerle doğrulanması planlanır:

- Görsel analiz motoru bina hasarlarını %85 doğrulukla tespit edecek.
- Yapay zeka sonuçlarının konumu CBS risk katmanlarıyla 10 metrenin altında hata payıyla eşleşecek.
- En az 500 binada test yapılacak; yapay zeka sonuçları belediyenin teknik raporlarıyla karşılaştırılacak.
- Platformun erişilebilirliği belirli bir oranın altına düşmeyecek. <!-- BELİRSİZ: altyazıda "195'in altına" geçiyor; büyük olasılıkla %99,5 gibi bir erişilebilirlik oranı kastedildi, karede görülmedi. -->
- Kullanılabilirlik testinde 90 ve üzeri puan hedefleniyor.
- Bu adımlarla teknoloji hazırlık seviyesi 7'ye (TRL 7) ulaşılacak.

> **Ek bilgi (derste anlatılmadı):** Teknoloji Hazırlık Seviyesi (TRL), bir teknolojinin olgunluğunu 1'den 9'a kadar ölçen bir ölçektir. TRL 7 büyük olasılıkla sistem prototipinin gerçek kullanım ortamında gösterilmesine karşılık gelir.

### 3.3 Pazar, rakipler, iş modeli ve plan

Hedef müşteriler belediyeler (şeffaflık ve teknik personel yükünün azalması), sigorta şirketleri (risk priminin daha doğru hesaplanması), emlak sektörü (bina güvenlik raporlarının satış ve kiralamaya değer katması) ve ev sahipleri ile vatandaşlardır. Rakip analizinde e-Devlet tabanlı riskli yapı sorgulama hizmetinin yalnız mevcut resmî verileri gösterdiği, vatandaş katkısı ve süreç takibi sunmadığı; yabancı bir deprem uygulamasının ise erken uyarı odaklı olup kentsel dönüşüm odağı taşımadığı belirtilir.

Gelir modeli üç kalemlidir: belediyelere yıllık lisans ve bakım, sigorta ve emlak sistemlerine API kullanımı başına ücret, hak sahipleri ve emlak sektörü için premium abonelik ve ayrıntılı rapor.

İş paketleri dört başlıktır (ekrandan, 00:40:00): yapay zeka görüntü analizi geliştirme ve doğrulama, CBS risk haritası modülü geliştirme ve doğrulama, mobil ticari prototip geliştirme, pilot uygulama doğrulaması ve ticarileşme hazırlığı. Paketler kısmen paralel ilerlediği için toplam süre 12 aydır.

Grup toplam 850 bin TL bütçe ister; dağılım personel %42, yazılım geliştirme ve danışmanlık %29, altyapı yaklaşık %20, test ve doğrulama %6,5, seyahat %1,7 olarak verilir.

> **Ders sonrası not:** Altyazıda okunan yüzdelerin toplamı $42 + 29 + 20 + 6{,}5 + 1{,}7 = 99{,}2$ eder; büyük olasılıkla altyapı payı ya da başka bir kalem sözlü olarak yuvarlanmıştır. Bütçe slaytı karede görülmedi.

## 4. Kurutma makinesi suyunun geri kazanımı önerisi

Üçüncü sunum, çamaşır kurutma makinesinden dışarı atılan ve görece temiz sayılabilecek suyun filtrelenip tuvalet rezervuarında yeniden kullanılmasını öneren bir modüldür (ekrandan, 00:45:00).

### 4.1 Gerekçe ve sistemin çalışması

Grup, evde tüketilen temiz suyun yaklaşık %20-30'unun lavabo ve rezervuarda israf edildiğini söyleyerek başlar. Sistemde kurutma makinesinden gelen su bir kanal aracılığıyla filtreden geçer ve 2-3 litrelik bir hazneye dolar. Rezervuarın suya ihtiyacı olduğunda sensör ve şamandıra yardımıyla su rezervuara aktarılır.

### 4.2 Hedef kitle ve rakiplerle karşılaştırma

Hedef kitle üç aşamada düşünülür: önce çevre bilinci yüksek, tasarruf odaklı son kullanıcılar; ardından sistem duvara gömülü olduğu için inşaat aşamasında karar veren inşaat firmaları (teşvikle); son olarak yeni konut projeleri ve beyaz eşya üreticileri için entegre ya da lisanslı çözüm. Grup, ileride gri su kullanımını teşvik eden bir düzenleme gelirse projenin daha da öne çıkacağını düşünür.

Mevcut alternatiflerle karşılaştırma bir tabloyla verilir (ekrandan, 00:50:00):

| Özellik | Manuel taşıma | Büyük gri su sistemleri | Önerilen modül |
|---|---|---|---|
| Kurulum zorluğu | Yok | Çok yüksek (tesisat tadilatı) | Düşük (tak-çalıştır) |
| Maliyet | Sıfır | Çok yüksek | Orta/düşük |
| Otomasyon | Yok | Kompleks | Basit ve güvenilir |
| Su kalitesi | Filtresiz | Değişken | Yüksek ve stabil |

### 4.3 Yol haritası, bütçe ve gelir modeli

18 aylık yol haritası çizilir: ilk 4 ay konsept ve teknik hazırlık (CAD ortamında tasarım, filtre ve sensör konseptlerinin seçimi), sonraki 7 ay geliştirme ve prototipleme (çift katmanlı kontrol algoritması), kalan aylar pazara hazırlık ve ticarileşme (endüstriyel tasarım, maliyet optimizasyonu, patent başvurusu, büyük firmalarla pazar doğrulaması). Üretimde Ar-Ge şirket içinde, seri üretim taşeron ve şirket içi karma bir modelle yapılacaktır.

Bütçe kalemleri: personel 450 bin TL (yaklaşık %50), hizmet alımı 180 bin TL, alet-teçhizat-yazılım 135 bin TL, malzeme 90 bin TL, diğer giderler 45 bin TL. <!-- BELİRSİZ: altyazıda toplam "9000 liralık" diye geçiyor; kalemlerin toplamı 450 + 180 + 135 + 90 + 45 = 900 bin TL olduğu için büyük olasılıkla toplam 900 bin TL'dir. Bütçe slaytı karede görülmedi. --> Gelir modelinde asıl getirinin modülden çok, düzenli değiştirilmesi gereken yedek filtrelerden gelmesi hedeflenir (ilk yıl 750 modül, 1500 yedek filtre öngörüsü).

## 5. Çok modaliteli duygu analizi platformu önerisi

Dördüncü sunum, bireylerin duygu durumunu metin, ses, yüz ifadesi ve davranış verileri gibi birden fazla kaynaktan analiz eden yapay zeka tabanlı bir platform önerir. Amaç duygusal değişimleri sayısallaştırıp kişiye kendini anlama, stres yönetimi ve öz bakım için kişiselleştirilmiş öneriler sunmaktır. Sunum, ekip yetkinlikleri, pazar ihtiyacı, teknik mimari, rekabet, iş modeli, proje planı ve finansal yapı sırasıyla ilerler; platformun kullanıcı deneyimi kısa bir videoyla gösterilir.

### 5.1 İhtiyaç analizi

Grup ihtiyacı sayısal verilerle gerekçelendirir: pandemi sonrası depresyon ve kaygı oranlarındaki artış, ruh hâlindeki bozulmaların çoğu zaman 6-12 ay geç fark edilmesi, tek modaliteye dayanan dijital çözümlerin doğruluğunun %63-70 düzeyinde kalması, literatürde çok modaliteli yaklaşımların doğruluğu %82-90 bandına çıkarması ve yabancı modellerin Türkçede yaklaşık %15 performans kaybetmesi. Bir slaytta her 10 gençten 3'ünün kaygı belirtileri bildirdiği, bireylerin %52'sinin dijital sağlık hizmetlerini güvenilir bulduğu, %65'inin sağlık bilgilerini mobil uygulamalardan takip ettiği yazılıdır ve bir çubuk grafikte mobil sağlık uygulaması kullanım oranları gruplara göre (genel internet kullanıcıları, üniversite öğrencileri, ergenler, kadın kullanıcılar, erkekler) gösterilir; verilerin kaynakları slaytta belirtilmiştir (ekrandan, 01:00:00).

### 5.2 Çözüm, yerelleştirme ve iş modeli

Platform çok modaliteli bir yapay zeka mimarisine, erken uyarı mekanizmasına ve kişiye özel öneri motoruna dayanır. Örneğin yüksek stres tespit edildiğinde nefes egzersizi, akşam rutini için mavi ışık filtresi, haftalık hedefler doğrultusunda doğa yürüyüşü önerilebilir. Grup, gösterilen performans değerlerinin kendi oluşturdukları bir veri seti ve erken prototip testlerine dayanan ilk sonuçlar olduğunu, gerçek kullanıcı verisiyle kapsamlı doğrulamanın proje sürecinde yapılacağını belirtir.

Yerelleştirmenin anlamı Türkçenin duygu bildiren deyimleriyle açıklanır: "yüreğim pırpır etti", "kafam kazan gibi oldu" gibi ifadelerin anlaşılıp analiz edilmesi gerekir. Ayrıca kullanıcının paylaştığı günlük rutin ve kişisel hassasiyetler dikkate alınarak ona uygun meditasyon türleri ve akşam etkinlikleri önerilir.

İş modeli abonelik tabanlıdır: 14 günlük ücretsiz deneme, ardından bireysel kullanıcılar için aylık ya da yıllık premium plan, kurumsal müşteriler (çalışanları için) için API erişimi ve raporlama panelleri içeren paketler. Proje planı 12 aylık bir Gantt şemasıyla verilir: ilk 4 ay altyapı ve veri hazırlığı (mobil uygulamanın MVP'si, bulut analiz altyapısı, pilot veri toplama), 3. aydan itibaren çok modaliteli modellerin geliştirilmesi, 9. aydan sonra ticari prototip ve erken uyarı ile öneri modüllerinin testleri, 12. ayda performans değerlendirmesi ve raporlama.

## 6. Yapay zeka destekli işe alım ve yetkinlik platformu önerisi

Beşinci sunum, TÜBİTAK 1512 kapsamında yapay zeka destekli bir potansiyel ve yetkinlik öngörü platformu önerir.

### 6.1 Motivasyon ve mevcut yaklaşımlar

Bireyler açısından potansiyelin ölçülememesi, geri bildirim kaynaklarının kısıtlı olması ve yanlış kariyer kararlarının motivasyonu düşürmesi; kurumlar açısından yetkinlik bazlı değerlendirme sistemlerinin eksikliği ve potansiyel ölçmede zaman alıcı, maliyetli, hata payı yüksek manuel yöntemler problem olarak tanımlanır.

Mevcut teknolojiler üç yaklaşımda incelenir:

- Video analizi: adayın mimik ve ses tonundan karakter analizi yapılıp teknik yetkinlik ölçülür.
- Oyunlaştırılmış değerlendirme: mini oyunlarla adayın bilişsel özellikleri ölçülür.
- Kural tabanlı sohbet botları: basit soru-cevap mantığıyla ön eleme yapılır; hızlıdır ama derinlemesine analiz sağlamaz.

Grup, Türkiye pazarındaki ürünlerin çoğunun temel bir aday takip sistemi (ATS) düzeyinde kaldığını, CV'lerin ilan anahtar kelimelerine göre elenmesi yüzünden potansiyelli adayların kaybolabildiğini söyler.

### 6.2 Önerilen yapı

Sistem iki yönlü kurgulanır. İlk yönde insan kaynakları uzmanı ilanı oluştururken sistem ona sorular yönelterek pozisyon için ideal aday profilini, önyargılardan (ör. cinsiyet, yaş) arındırılmış biçimde çıkarır. İkinci yönde aday yalnız CV'si üzerinden değerlendirilmez: CV'den çıkarımlar yapılır, aday profiline uygunluğu ölçecek sorular adaya özgü olarak üretilir ve aday doğru pozisyona yönlendirilir.

Ürün ve hizmetler ayrı listelenir (ekrandan, 01:20:00):

- Ürünler: yapay zekaya dayalı işe alım otomasyon platformu, çift yönlü diyalog ve analiz motoru, açıklanabilir karar destek paneli (İK dashboard), adil eşleştirme algoritması (fairness module).
- Hizmetler: otonom aday değerlendirme hizmeti, akıllı ilan ve profilleme hizmeti, API entegrasyon hizmeti (kurumsal), veri analitiği ve içgörü raporlaması.

### 6.3 Aşamalar, başarı ölçütleri ve iş paketleri

İlk hedef, yapay zeka modüllerinin kavram kanıtını (proof of concept) yapıp çalışan bir ön prototip (MVP) elde etmektir; ardından hibrit mikroservis mimarisi, önyargıdan uzak profilleme algoritması, ilanlar ve adayların vektör veritabanı üzerinden eşleştirilmesi ve web hizmeti olarak arka uç ile ön uç geliştirmesi gelir. Birinci yılın sonunda satılabilir bir ürün hedeflenir.

Başarı ölçütleri üç başlıkta toplanır (ekrandan, 01:25:00): yapay zeka ve model performansı, sistem ve teknik performans (%95-97 erişilebilirlik hedefi), ticari ve kullanıcı deneyimi. Beş iş paketi şunlardır: veri toplama ve veri setlerinin oluşturulması; verilerin veritabanına ve yapay zeka sistemine entegrasyonu; ön uç ve arka uç yazılımlarının kodlanması; anlaşmalı bir ya da iki firmayla gerçek mülakat simülasyonu yapılan pilot test ve geri bildirime göre iyileştirme; fiyatlandırma stratejisi ve tanıtım dokümantasyonu. Pazarlama üç yıla yayılır (pilot, satışların artırılması, kurumsal yıllık lisans). Giderlerde iki geliştirici, donanım, geliştirme ortamı ve depolama, dil modeli hizmet bedeli, haftada yarım gün akademisyen danışmanlığı ile KVKK ve hukuk danışmanlığı yer alır.

## 7. VR ve sensör destekli fobi terapisi platformu önerisi

Altıncı sunum, fobi ve kaygı terapisinde sanal gerçeklik (VR) ile fizyolojik sensörleri birleştiren bir platform önerir.

### 7.1 Problem ve çözüm

Problem üç maddede tanımlanır (ekrandan, 01:35:00): gerçek hayatta maruz bırakma zor, maliyetli ve risklidir; terapistler hastanın fizyolojik tepkilerini nesnel olarak ölçemez; mevcut VR uygulamaları klinik veri sunmaz, çoğu yalnız görsel bir deneyimdir.

Çözümde danışan VR ortamında kontrollü olarak fobisine maruz bırakılır; aynı anda ter, nabız ve göz takibi gibi sensörlerle fizyolojik verileri anlık toplanır. Uyarlamalı (adaptif) terapi motoru, sensör verisine göre ortamın zorluk seviyesini otomatik ayarlar. Grubun örneği: kapalı alan fobisi olan bir kişi önce büyük bir odaya girer; sensörler olumsuz tepki göstermezse motor zorluğu artırır ve kişi giderek daha dar alanlarda (ör. bir uçağın içinde) bulunur. Terapist bir panel üzerinden durumu gerçek zamanlı izler, seans sonrası rapor alır.

Akış şeması metin olarak şöyledir:

```text
Hasta VR gözlüğünü takar
  -> Senaryo çalışmaya başlar
  -> Sensörler fizyolojik verileri toplar
  -> Veriler veri analiz motoruna gider
  -> Adaptif motor ortamı (zorluk seviyesini) günceller
  -> Seans sonunda rapor oluşturulur
```

Grup, sistemi bir bakıma yalan makinesine benzetir: danışanın tepkileri ölçülüp doğru yöntemlerle analiz edilir. Yenilikçi yön, birden fazla sensörün VR ile birleştirilmesi ve gerçek zamanlı veri işlemeyle uyarlamalı terapi sunulmasıdır; yabancı rakiplerin yalnız VR tabanlı olduğu, sensör entegrasyonu sunmadığı belirtilir.

### 7.2 Plan ve finansal yapı

Zaman planı 20 aydır: ilk 6 ayda sensör entegrasyonu ve alfa prototip, 4. aydan itibaren senaryoların eklenmesi, 4-14. aylar arasında senaryoların çoğu, adaptif motor, terapist paneli ve beta prototip, 12. aydan itibaren klinik testler, ardından revizyon ve ticari prototip. Teknik aşamalar sensör doğrulama ve kalibrasyonu, VR performans ölçümü ve adaptif motorun eşik değerlerinin belirlenmesidir.

Finansal plan karede şöyledir (ekrandan, 01:45:00): toplam proje bütçesi 728.000 TL; personel 376.000 TL; alet, teçhizat ve yazılım 245.700 TL; hizmet 60.000 TL; malzeme, seyahat ve genel giderler kalan kısım; 4. yılın sonunda öngörülen ciro 4,4 milyon TL. Kalan kısım $728.000 - (376.000 + 245.700 + 60.000) = 46.300$ TL eder (ara adım eklendi). Grup yalnız yazılım tarafının (panel, veri işleme, adaptif motor) sorumluluğunu alacağını, VR gözlük ve sensörlerin bakımının kendilerinde olmayacağını vurgular. Ticarileştirme için üniversite ve kliniklerle pilot projeler, kongre ve fuarlar, dijital pazarlama düşünülür.

## 8. Hocanın genel değerlendirmesi

### 8.1 Dinleyicinin soru sorması

Dördüncü sunumdan sonra hoca, sunumlar boyunca dinleyicilerin neredeyse hiç soru sormadığına dikkat çeker. Anlatılan her şeyin karşı tarafa yüzde yüz geçtiğini düşünmez; sunumlarda açık kalan pek çok nokta vardır ve bir dinleyicinin bunları sorması gerekir. Soru sormak karşıdakini kötü duruma düşürmek ya da zorlamak için değildir; tersine, önceden ayarlanmış, "sen bana bunu sorarsın" türünden ısmarlama sorular da istenmez. Beklenen, gerçek anlamda bir etkileşimdir.

> **Hocanın vurgusu:** Soru-cevap sunumun parçasıdır; dinleyici olarak gerçek bir etkileşim kurmak beklenir.

### 8.2 Raporlarda görülen sorunlar

Bütün sunumlar bitince hoca, herkesin kendi raporuna ve sunumuna bakıp pay çıkarması gereken genel geri bildirimler verir. Henüz bütün raporları okumamış olsa da göz attığı bazılarında şu sorunları görür:

- 15 ya da 18 aylık tanımlanmış bir projede yalnız bir tane, üç aylık bir iş paketi bulunması; yani süre ile iş planının tutarsız olması.
- Hiçbir başarı ölçütünün somut ve takip edilebilir biçimde tanımlanmamış olması.

### 8.3 1512'nin hedefleriyle uyum ve "ayakları yere basan" fikir

Derste yapılan bir 1512 simülasyonudur; bu yüzden öneriler 1512'nin hedefleriyle uyumlu olmalıdır. Hoca fikrin büyüklüğünün önemli olmadığını, isterseniz basit bir ürün de olabileceğini ama mutlaka gerçekçi olması gerektiğini söyler. Şu sorular cevaplanmalıdır: nasıl yapacaksınız, hangi yöntemi kullanacaksınız, mevcutta neler var ve siz onlardan nasıl daha iyi olacaksınız? "Biz daha iyi olacağız" ya da "bizimki daha ucuz" demekle bu iddia kanıtlanmış olmaz.

Hocanın sayısal örneği: piyasada biri bir malı beş birime satıyorsa ve siz bunu dört birime satabileceğinizi düşünüyorsanız, maliyetinizi ve dört birime sattığınızda hâlâ kâr edip edemeyeceğinizi hesaplayabiliyor olmanız gerekir. Bu yalnız somut bir ürün için değil, bir hizmet için de geçerlidir. Hoca bunu, televizyondaki uzun tartışma programlarında dayanaksız büyük rakamların ortaya atılmasına benzeterek abartır: proje önerisinde bu tür somut olmayan açıklamalar değil, düzgün ve ayakları yere basan hesaplar beklenir. Sunumunun sonunda kendisine "test süreciniz başladı mı" diye sorduğu grubun en azından bir hazırlığının olduğunu da ekler.

> **Hocanın vurgusu:** "Daha iyi" ya da "daha ucuz" iddiası rakamlarla, sayılarla ve hesaplarla ortaya konmalıdır.

### 8.4 Jüriye sunum

Hoca 1512 sürecini hatırlatır: önce iş fikri kısaca anlatılıp bir eleme geçilir, ikinci aşamada kapsamlı rapor verilir, ardından bir jüriye sunum yapılır. İlk günün heyecanıyla bazı sunumlar sanki yalnız hocaya ya da arkadaşlara anlatılıyormuş gibi yapıldı; oysa karşıda bir jüri vardır. Aynı nedenle bu tür bir sunumda başka ekiplere gönderme yapılamaz, çünkü gerçek bir değerlendirmede "diğerleri" yoktur: her ekip kendi sunumunu jüriye yapar ve süreç devam eder.

### 8.5 Ekip içinde paylaşım ve akış

Yapılan işlerin, sunum dahil, ekip içinde belli bir paylaşımla yapılması beklenir. Organizasyon ekibe kalmıştır: bir kişi ilk 5-10 dakikayı, diğeri kalanını kullanabilir; ya da bölümlere göre 2-3-5 dakikalık parçalarla dönüşümlü ilerlenebilir. Önemli olan bunun bir akış içinde olmasıdır. Bir kişinin devamlı diğerinin anlatamadığı, eksik bıraktığı yerleri tamamlamaya çalışması ve sık sık söz kesmesi dışarıdan bakıldığında hoş durmaz.

### 8.6 Görsel bütünlük ve içerikte kalmak

Sunumda kullanılan bütün malzemeler bir bütünlük taşımalıdır. Hocanın benzetmesiyle, birkaç slayt boyunca güzel giden bir sunumun ortasında, rengârenk bir bina duvarının bir parçasının beyaz badanayla kapatılması gibi tarzı uymayan tuhaf grafikler olmamalıdır.

Son olarak hoca, tekrarla ilgili bir uyarı yapar. Slaytlarda anlatılanın altı doldurulmadığında sunum zayıf ve itici bir hâle gelir. Bu yüzden slaytlardaki içerikte kalmak önemlidir; bunun dışına çıkılıyorsa söylenecek şeyin daha önce anlatılmadığından emin olunmalıdır. "Bunu zaten şurada söylemiştik, şu şöyleydi" gibi ifadeler organizasyonsuzluğu temsil eder.

> **Hocanın vurgusu:** Sunumdaki malzeme görsel olarak tutarlı olmalı, slaytların altı doldurulmalı ve aynı şey gereksiz yere tekrar edilmemelidir.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:43:30): Hoca, deprem riski platformunu sunan gruba sorar: "Bu test süreciniz başladı mı?"

> **Cevap (derste verildi):** Grup, sürecin henüz başlamadığını, projenin 2026'da başlatılmasının planlandığını söyler. Hoca bunun bir sorun olmadığını, ancak anlatımın bir noktadan sonra sanki iş yapılmış ve pilot uygulamaya başlanmış gibi bir izlenim verdiğini belirtir. Ders çıkarımı: planlanan işler öneride gelecek zamanla, yapılmış işlerden ayrılarak anlatılmalıdır.

**Soru 2** (derste sözlü, 01:29:26): Bir öğrenci işe alım platformunu sunan gruba sorar: CV'lerin çoğu insan kaynakları uzmanının önüne gelmeden aday takip sistemlerinde (ATS) eleniyor. Önerilen sistemde ATS'den geçme ya da ATS uyumluluğu gibi bir durum olacak mı, yoksa İK uzmanları CV'leri yeniden bir ATS'ye sokmak zorunda kalacak mı?

> **Cevap (derste verildi):** Grup, sistemi tam da ATS'lerin güvenilir sonuç vermemesi üzerine kurguladıklarını söyler. ATS'ler yalnız aranan kelimeyi bulur (ör. bir Java geliştirici ilanında "Java" ve nesne yönelimli programlama kavramlarını arar). Önerilen sistemde CV önce doğal dil işleme yöntemleriyle incelenir ve ilandan bağımsız bir aday profili çıkarılır; ardından bu profilin İK'nın oluşturduğu ilanla ne kadar benzeştiği hesaplanır. Bu orana ve uyumlu olunan noktalara göre adaya özgü sorular üretilir; aday çoktan seçmeli değil, doğal dille cevap verdiği bir değerlendirmeye girer. Amaç, adayı uçtan uca değerlendirip iddia ettiği yetkinliklerin altını doldurup dolduramadığını anlamaktır.

**Soru 3** (derste sözlü, 01:47:56): Bir öğrenci fobi terapisi platformunu sunan gruba sorar: Bütçede 60.000 TL'lik bir hizmet bedeli görülüyor. Bu bedel psikiyatri ve psikolog kliniklerinden mi alınacak, yoksa danışan bunu ayrı bir hizmet bedeli olarak mı ödeyecek?

> **Cevap (derste verildi):** Grup, hizmetin kliniklere verileceğini, ücretin danışandan değil klinikten talep edileceğini, klinikteki satış stratejisinin tamamen kliniğe kalmış olduğunu söyler.

## Dersin Toparlaması

Bu oturumda dönem projesi olarak hazırlanan TÜBİTAK 1512 proje önerilerinden altısı sunuldu. Öneriler farklı alanlardan (finansal altyapı, deprem riski, su tasarrufu, ruh sağlığı, işe alım, VR terapisi) gelse de ortak bir iskelet taşıyordu: problem ve mevcut durum, çözüm ve yenilikçi yön, teknik doğrulama ve başarı ölçütleri, pazar ve rakip analizi, iş modeli, iş paketleri ve zaman planı, bütçe ve riskler. Bazı sunumlar kapsam dışı alanları açıkça yazmak, rakiplerle karşılaştırma tablosu kullanmak ya da başarıyı yüzde, hata payı, test sayısı gibi ölçülebilir hedeflerle tanımlamak gibi iyi örnekler verdi.

Hocanın genel değerlendirmesi bu iskeletin içinin nasıl doldurulacağına odaklandı: iş paketleri proje süresiyle tutarlı, başarı ölçütleri somut ve takip edilebilir olmalı; "daha iyi" ve "daha ucuz" iddiaları hesapla gösterilmeli; planlanan iş yapılmış gibi anlatılmamalı; sunum bir jüriye yapılıyormuş gibi, ekip içinde akıcı bir paylaşımla, görsel bütünlük içinde ve gereksiz tekrar olmadan yapılmalı. Dinleyicilerden de gerçek bir etkileşim, yani anlamadıkları noktaları soran sorular beklendi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
