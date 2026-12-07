# Ders 11 Genişletilmiş Notu: Proje Önerisi Sunumları ve Geri Bildirim (II)

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin biçimi
- 2. Birinci öneri: akıllı sınıfta gerçek zamanlı dikkat ve duygu takibi
- 3. İkinci öneri: sığırlarda topallığın görüntü işleme ve yapay zekâ ile tespiti
- 4. Üçüncü öneri: müzik dinleme alışkanlıklarından duygu durumu tahmini
- 5. Üçüncü sunuma geri bildirim: girdi, çıktı, başarı ölçümü ve slayt
- 6. Dördüncü öneri: Türkçe sahte haber tespiti
- 7. Beşinci öneri: market stok optimizasyonuyla gıda israfının azaltılması
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin biçimi

Bu kayıt, dönem boyunca hazırlanan araştırma projesi önerilerinin sunulduğu son Zoom oturumudur. Öğrenci grupları önerilerini TÜBİTAK 1001 başvuru yapısına göre hazırlamıştır ve sırayla ekran paylaşarak sunar. Ekranda paylaşılan slaytlar ve köşede o an konuşan kişinin kamerası görünür (ekrandan, 00:05:00 ve 00:40:00). Bazı gruplar PowerPoint sunucu görünümünü (bir sonraki slayt önizlemesi ve süre sayacıyla), bazıları ise tarayıcıda açılmış bir PDF'i paylaşır (ekrandan, 00:20:00 ve 00:45:00).

Derste beş öneri sunulur. Her sunumun ardından hoca sorular sorar ve geri bildirim verir. Önerilerin içeriği öğrencilerin planlarıdır; bu not onları dersteki sırayla aktarır. Dersin asıl öğretici kısmı, hocanın girdi-çıktı tanımı, başarı ölçümü ve slayt tasarımı hakkındaki sorularıdır (özellikle Bölüm 5). Bazı teknik ifadelerin düzeltmeleri "Ders sonrası not" bloklarında verilmiştir.

## 2. Birinci öneri: akıllı sınıfta gerçek zamanlı dikkat ve duygu takibi

### 2.1 Problem ve amaç

Birinci grubun önerisi, akıllı bir sınıf ortamında öğrencilerin dikkat ve duygu durumlarını gerçek zamanlı analiz eden bir sistemdir. Amaç, öğretmenin yalnız konu anlatıp geçmemesi, hangi öğrencinin derse ne kadar ilgili olduğunu ve nasıl hissettiğini anlık görebilmesidir. Grup sistemi bir duygu analizinin ötesinde, yoklama alma gibi ek işlevlerle ve ileride öğrencinin hangi derslerden keyif aldığına göre alan seçimine yardım edecek çıktılarla da düşünür. Analiz yalnız öğrencilere değil öğretmenlere de yöneliktir: hangi öğretmenin derslerinde dikkat ve motivasyonun daha yüksek olduğu görülebilir.

Proje özeti slaytı şöyledir (ekrandan, 00:05:00): "Literatürdeki eksiklikleri gideren, etik odaklı bir eğitim çözümü"; anahtar başlıklar görüntü işleme, yüz tanıma, dikkat takibi, gerçek zamanlı ve eğitim teknolojileri.

### 2.2 Özgün değer ve teknik hedefler

Grup, çalışmayı özgün kılan yönleri şöyle sıralar:

- **Çoklu sinyal:** Yüz ifadesi ya da baş pozisyonu gibi tekil veriler yerine yüz ifadeleri, göz hareketleri ve beden postürü birlikte değerlendirilir; böylece dikkat ve duygu durumu daha doğru yorumlanır.
- **Gerçek zamanlılık:** Analiz sonuçları anında öğretmene iletilir. Grup bunu, sonradan rapor veren klasik öğrenme analitiği yazılımlarından ayıran özellik olarak sunar; öğretmen sınıf içi duruma anında müdahale edebilir.
- **Etik ve mahremiyet odaklı tasarım:** Yüz tanıma verileri yalnız yoklama için kullanılacak, duygu analizi sonuçları bireysel değil anonim ve toplu olarak işlenecektir.
- **Yerli veri:** Türkçe konuşan öğrencilerin davranışına uygun modeller üretilerek yerli eğitim teknolojilerine katkı hedeflenir.

Teknik hedefler: dikkat ve duygu durumunu yüksek doğrulukla tanıyan bir derin öğrenme modeli; not alma, esneme, telefonla ilgilenme gibi davranışların otomatik kategorize edilmesi ve bunların dikkat seviyesiyle ilişkisinin değerlendirilmesi; sonuçların görsel bir gösterge paneliyle öğretmene sunulması; sistemin gerçek bir sınıfta pilot olarak uygulanması ve öğretmenlerin bundan ne ölçüde yararlandığının değerlendirilmesi; gizlilik ve güvenlik ilkelerine uygun veri işleme.

### 2.3 Yöntem ve süreç yönetimi

Yöntem slaytı dört adımlıdır (ekrandan, 00:10:00): veri toplama, derin öğrenme, sistem entegrasyonu, pilot uygulama; alt satırda "modüler bir yaklaşımla yenilikçi teknolojiler entegre ediliyor" yazar.

- **Veri toplama:** Sınıflara kameralar yerleştirilir ve veri gerçek zamanlı aktarılır. Gözetimli (supervised) öğrenme yapılacağı için veri etiketlenmelidir. Etiketleme öğrenci ve akademisyenlerin katılımıyla yapılacaktır: öğrenci uykulu mu, uyuyor mu, dikkatle mi dinliyor, sıkılmış mı, heyecanlı mı gibi etiketler süreç içinde netleşecektir.
- **Derin öğrenme:** Hazır eğitilmiş modeller alınır; bu modellerde öğrenilmiş ağırlıklar zaten vardır. Transfer öğrenme ile toplanan ve etiketlenen veri üzerinde ince ayar (fine-tuning) yapılarak probleme daha uygun, doğruluğu daha yüksek bir model elde edilir.
- **Sistem entegrasyonu:** Gerçek zamanlı gelen veri modelle sınıflandırılır, bir veritabanında tutulur; akademisyenlere içgörü sunmak için ön yüz (front-end) ve arka yüz (back-end) yazılır, sonuçlar görselleştirme araçlarıyla bir gösterge panelinde yayımlanır.
- **Pilot uygulama:** Sistem bazı okullarda denenir ve geri bildirimle iyileştirilir.

Süreç yönetimi için grup, iş paketlerini ve zaman çizelgesini ekip üyelerinin yetkinliklerine (veri bilimi ve yapay zekâ, arka yüz, ön yüz) göre oluşturduğunu söyler.

### 2.4 Yaygın etki ve sonuçların yayılımı

Yaygın etki dört başlıkta toplanır: öğretmene destek (öğretmen anlatım biçimini öğrencilerin tepkisine göre revize edebilir), akademik başarı (odak süresi, öğretmenle iletişim ve derse ilginin artmasıyla), dijital dönüşüm (önce yükseköğretim kurumlarında, ardından Milli Eğitime bağlı okullarda) ve etik teknoloji (verilerin güvenle saklanıp yalnız eğitim amaçlı kullanılmasıyla ailelerin güveninin kazanılması).

Proje sonuçlarının yayılımı slaytında beş başlık vardır (ekrandan, 00:15:00): prototip sistem (kamera ve yazılımla birlikte paket halinde sınıf kurulumu; okulun altyapısının bunu kaldırabilmesi gerekir), akademik makaleler (sistemin nasıl geliştirildiği ve sonuçları), çalıştaylar (okul yönetimi ve öğretmenlere sistemin tanıtılması ve geri bildirim alınması), açık kaynak ve eğitim kurumları ile akademik dünyayla paylaşım.

### 2.5 Hocanın soruları

Hoca anlatımı ve slaytları beğenir: slaytlarda çok fazla metin yoktur ve grup okumadan anlatmıştır. Ardından fikrin uygulanabilirliğini sorar. Grup, bazı sınıflarda hocalarla anlaşarak kamera sistemiyle görüntü toplamayı ve önceden eğitilmiş modelleri kendi görüntüleriyle ince ayarlamayı planladığını söyler. Hoca adım adım ne olacağını sorar: önce yüzler tanınacak, ardından duygu analizi yapılacak, model eğitildikten sonra sonuçlar bir gösterge panelinde akademisyenlere sunulacaktır. Grup, amacın öğretmenlere farkındalık kazandırmak ve daha etkileşimli bir sınıf oluşturmak olduğunu ekler. Hoca bunu "öğretmen kendisi bakmak yerine sistem ona örneğin şu öğrencinin sıkıldığını söyleyecek" diye özetler ve fikri beğendiğini belirtir.

> **Hocanın vurgusu:** Az metinli slaytlar ve slaytı okumadan yapılan anlatım iyi bir sunumun özellikleridir.

## 3. İkinci öneri: sığırlarda topallığın görüntü işleme ve yapay zekâ ile tespiti

### 3.1 Problem ve özgün değer

İkinci grubun önerisinin başlığı "Sığırlarda Topallığın Görüntü İşleme ve Yapay Zekâ ile Tespiti"dir (ekrandan, 00:20:00). Sunum içeriği: problemin tanımı, özgün değerler, hedef ve amaçlar, yöntem, projenin çıktıları ve etkileri.

Topallık, süt sığırlarında hem hayvan sağlığını hem işletmenin verimliliğini olumsuz etkileyen ciddi bir sorundur. Grubun aktarımına göre geç fark edildiğinde süt verimi %15-20 oranında düşebilir ve üreme problemleri artabilir. Bugün kullanılan yöntemler genellikle görsel değerlendirmeye dayanır; bu yöntemler hem öznel hem uzun vadede sürdürülebilir değildir. Grup, yerli çiftlik koşullarına uygun ve erken teşhis yapabilen bir sistem önerir.

Özgün değer olarak yalnız video görüntülerinin değil, hayvanın davranışsal ve üretimle ilgili verilerinin de birlikte analiz edilmesi öne çıkarılır. Grup, mevcut sistemlerin çoğunun tek bir veri türüyle çalıştığını, çoklu veri kaynağıyla daha güvenilir ve açıklanabilir sonuçlar hedeflediğini söyler.

### 3.2 Hedef ve amaçlar

Slayttaki hedefler (ekrandan, 00:25:00): tasarım ve sistem geliştirme tarafındaki hedefler; performans değerlendirme ve doğrulama tarafındaki hedefler. Amaçlar: veri kaynaklarının entegre edilmesiyle geliştirilecek bir yapay zekâ sistemi ile erken teşhis; hayvancılıkta dijitalleşme yönünde ulusal bir model oluşturulması.

Tasarım tarafında önce literatürdeki çalışmaların güçlü ve zayıf yönleri incelenecek, sonra görüntü işleme teknikleriyle hayvanların duruş, yürüyüş ve davranış örüntüleri belirlenecektir. Doğrulama tarafında modelin doğruluğu ve güvenilirliği veteriner hekimlerin topallık skorlarıyla karşılaştırılacaktır.

### 3.3 Yöntem

Yöntem slaytı beş sütundan oluşur (ekrandan, 00:30:00):

| Adım | İçerik |
|---|---|
| 01 Veri toplama | Saha gözlemleriyle toplanacak görüntü ve sensör verileri; açık kaynaklı veri setleri (CowScreeningDB) |
| 02 Görüntü işleme | Video verilerinin karelere ayrılması; ineklerin YOLOv5 algoritmasıyla tespit edilmesi; OpenPifPaf ile poz/iskelet tahmini |
| 03 Makine öğrenmesi | Özellik (feature) çıkarımı; skorlama (locomotion score), CatBoost; model performansının değerlendirilmesi |
| 04 Mobil/web arayüzü | Riskli hayvan sayısı; gerçek zamanlı bildirimler; hayvan bazlı raporlar ve genel sürü sağlığı özetleri; önceki verilerle karşılaştırmalı analiz; raporlama |
| 05 Sistem geri bildirimi ile sürekli öğrenme | Sürekli öğrenme ile doğruluk payının artırılması; tahminlerin yeniden optimizasyonu |

**Veri toplama.** Grup, veri toplamayı yapay zekâ sisteminin en önemli aşaması olarak görür. Çiftliğe yerleştirilecek kameralarla (örneğin sağımhane çıkış yoluna konan bir kamerayla) ineklerin her gün doğal yürüyüşleri kaydedilecek, adım atış biçimleri sürekli yakalanacaktır; bu, sürekli bir veteriner gözlemini dijital ortamda taklit etmek gibidir. Görüntü verisi, literatürde kullanılan giyilebilir sensörlerle (bacak ya da boyna takılan cihazlarla adım sayısı ve adım şiddeti gibi) desteklenecektir. Ayrıca farklı çiftliklerden toplanmış sensör, hareket ve video verilerini içeren açık kaynaklı CowScreeningDB veri setinden yararlanılacaktır.

**Görüntü işleme.** Videolar karelere ayrılır; böylece videonun her anında ineğin hangi pozisyonda olduğu analiz edilebilir. Her karede inekler YOLOv5 nesne tespit algoritmasıyla bulunur; algoritma nesnenin etrafına bir sınırlayıcı kutu çizerek "inek nerede?" sorusunu cevaplar. Ardından OpenPifPaf ile iskelet çıkarımı yapılır. Grup, OpenPifPaf'ın normalde insanlar üzerinde iyi çalışan bir poz tahmini algoritması olduğunu, aynı prensiplerin ineklere uyarlanabileceğini düşündüğünü söyler. Bacak eklemleri, kalça, diz, sırt ve omurga gibi kilit noktalar bulunarak bir "çöp adam" şekli elde edilir. Bu iskeletten bacağın ne kadar kaldırıldığı, adım uzunluğu, sırtın eğimi gibi nicel değerler çıkarılır.

<!-- BELİRSİZ: Altyazıda kameranın konacağı yer "ağır çıkış yolu" diye geçiyor (00:25:52); bağlama göre sağımhane çıkış yolu kastediliyor olabilir. -->

**Makine öğrenmesi.** Toplanan verilerden yürüyüş örüntüsü, sırt eğimi, baş yüksekliği, adım uzunluğu ve simetrisi gibi öznitelikler çıkarılır; bunlar hayvanın hareket dinamiklerini ve duruşunu nicel olarak tanımlar ve modelin eğitim verisini oluşturur. Bu özellikler bir makine öğrenmesi modeline girdi olarak verilir ve her hayvan için bir topallık risk skoru hesaplanır. Grup bu iş için CatBoost'u önerir; gerekçesi, kategorik verileri diğer modellere göre daha etkin işlemesi ve az veri ön işlemeyle yüksek performans sunmasıdır.

**Değerlendirme.** Modelin başarısı duyarlılık (sensitivity), özgüllük (specificity) ve Cohen'in kappa katsayısıyla ölçülecektir. Kappa, model çıktısının veterinerlerin verdiği skorlarla ne kadar uyumlu olduğunu ölçmek için kullanılır.

<!-- BELİRSİZ: Altyazıda "Fons Kappa" geçiyor (00:31:50); bağlama göre Cohen'in kappa katsayısı kastediliyor. -->

> **Ek bilgi (derste anlatılmadı):** Cohen'in kappa katsayısı iki değerlendiricinin (burada model ve veteriner) aynı örneklere verdiği kategorik etiketlerin uyumunu, şans eseri beklenen uyumu düşerek ölçer: $\kappa = \frac{p_o - p_e}{1 - p_e}$. Burada $p_o$ gözlenen uyum oranı, $p_e$ şans eseri beklenen uyum oranıdır. $\kappa = 1$ tam uyumu, $\kappa = 0$ şanstan farksız uyumu gösterir.

**Arayüz ve sürekli öğrenme.** Sonuçlar çiftçi, veteriner ya da sürü sahibine mobil ve web arayüzleriyle ulaştırılır: hayvanların sağlık durumu bir kontrol panelinden izlenir, riskli durumlarda gerçek zamanlı bildirim gelir, hayvan bazlı veriler takip edilir. Veterinerlerin sisteme girdiği gözlem ve teşhisler modelin doğruluğunu kontrol etmek için kullanılır; modelin tahmini veterinerin gözlemiyle uyuşmuyorsa model yeniden optimize edilir. Bu sürekli öğrenme yapısı sistemi zamanla daha güvenilir kılar.

### 3.4 Çıktılar ve hocanın değerlendirmesi

Projenin çıktıları üç başlıkta toplanır (ekrandan, 00:35:00): bilimsel/akademik çıktılar (literatürde yapılmamış bir yapay zekâ modeli), ekonomik/ticari/sosyal çıktılar (mobil arayüz, gerçek çiftlik verisiyle çalışan yerli bir model, sahada toplanmış örnek veri seti ve görsel arşiv) ve araştırmacı yetiştirilmesi ile yeni projelere yönelik çıktılar (veteriner hekim ile bilgisayar mühendisinin birlikte çalıştığı disiplinler arası bir çalışma).

Hoca sunumu beğenir: konu gerçekten farklı ve özgündür; grup da okumadan, düzgün anlatmıştır.

## 4. Üçüncü öneri: müzik dinleme alışkanlıklarından duygu durumu tahmini

### 4.1 Problem ve fikir

Üçüncü grubun konusu, dijital müzik platformlarındaki dinleme alışkanlıklarına dayalı, yapay zekâ destekli duygu durumu tahminidir. Grup, müzik uygulamalarında "mutsuz hissettiğinizde" ya da "enerji veren" gibi duruma göre çalma listelerinin yaygınlaştığını, ancak bunların kullanıcının kendi verisine dayanmadığını söyler. Önerinin amacı, kullanıcıyı rahatsız etmeden (anket ya da geri bildirim istemeden) Spotify API üzerinden hangi şarkıların, hangi sıklıkla, ne zaman dinlendiğini kullanarak duygu durumunu tahmin etmektir. Grup, duygu durumunun depresyon gibi ruh sağlığı sorunlarıyla ilişkili olması nedeniyle bu çalışmanın toplumsal katkısı olduğunu düşünür; uzun vadede psikolojik danışmanlara ve ruh sağlığı uygulamalarına geri bildirim sağlamayı da hedefler.

### 4.2 Literatürdeki boşluk ve özgün katkı

Slayt üç blok içerir (ekrandan, 00:40:00):

- **Literatürdeki yaklaşımların sınırlılıkları:** Mevcut çalışmalar genellikle manuel etiketleme, kısa vadeli tahminler ya da içerik temelli analizlere odaklanmıştır. Kullanıcıdan duygu bildirimi alınması ya da davranışsal verilerin göz ardı edilmesi gibi sınırlılıklar vardır.
- **Yöntemsel zayıflıklar:** Çoğu çalışma statik sınıflama yapar ve zaman içindeki değişkenliği analiz etmez. Kullanıcı davranışından çok içerik temelli analizlere ağırlık verilmiştir.
- **Projenin özgün katkıları:** Kullanıcıdan aktif veri toplamadan doğal etiketleme yapar; zaman serisi temelli yapay zekâ modelleriyle duygu değişimini izler; sürdürülebilir bir çerçeve sunar.

Sunucu bunları açar: Literatürde kullanıcıya bir şarkıdan sonra "bu şarkı seni mutlu mu etti, üzdü mü?" diye anket yapılarak manuel etiketleme yapılır ya da şarkı sözleri analiz edilir; bu durumda kişinin şarkıyı nasıl dinlediği değil şarkının içeriği ön plandadır. Oysa bir şarkının nasıl dinlendiği de duygu durumu hakkında bilgi verir: bir şarkıyı baştan sona kesintisiz dinlemek o şarkıyla duygusal bir bağ kurulduğunu gösterebilir. Ayrıca ruh hali sabit değildir; sabah enerjik, öğleden sonra dingin, akşam melankolik hissedilebilir. Bir kez verilen etiket statik kaldığı için bu değişim göz ardı edilir. Öneri, LSTM ve GRU gibi zaman serisi modelleriyle dinleme alışkanlığını saatlik, günlük ve haftalık izlemeyi hedefler. Veriler anonimleştirilerek ve kişisel bilgi tutulmadan işlenecektir.

### 4.3 Veri kaynağı ve doğal etiketleme

Veri kaynağı üç başlıkta anlatılır: Spotify API (dinlenen şarkılar, çalma listeleri, dinleme saatleri, atlama oranları, tekrar oynatma sıklığı gibi davranışsal verilere erişim), mikro davranışlar (şarkının ne kadar dinlendiği, atlama, tekrar oynatma, günün hangi saatinde dinlendiği) ve veri güvenliği (anonimleştirme, şifreleme).

Doğal etiketleme ve ön işleme slaytı şöyledir (ekrandan, 00:45:00):

- **Playlist analizi:** Duygu temalı çalma listeleri (örneğin "Enerjik Sabahlar") analiz edilir.
- **Şarkı öznitelikleri:** BPM, enerji, valans gibi öznitelikler Spotify API ile alınır.
- **Otomatik etiketleme:** Çalma listesi temaları ve şarkı öznitelikleri kullanılarak etiketleme yapılır.
- Kullanıcının o anda dinlediği müziğe göre ruh hali tahmini yapılır. Eksik veriler normalize edilir ve ileri-geri doldurma gibi tekniklerle tamamlanır. Veriler analiz öncesi zaman serisi biçimine dönüştürülür.

Örneğin "Peaceful Piano" listesinden dinleyen bir kullanıcı rahatlama modunda, "Enerjik Sabahlar" dinleyen bir kullanıcı daha enerjik bir ruh halinde olarak etiketlenebilir. Bu süreç kullanıcı müdahalesi olmadan arka planda işler.

### 4.4 Modelleme, altyapı ve arayüz

Ruh hali anlık değil, zamanla değişen bir yapı olarak ele alındığı için klasik sınıflandırma modelleri yerine sıralı veriyle çalışan zaman serisi modelleri seçilmiştir: LSTM, GRU ve Transformer. Bu modellerle geçmiş dinleme davranışından hem şu anki hem bir sonraki ruh hali tahmin edilmek istenir. Bir sonraki slaytın önizlemesinde "Modelleme Yaklaşımımız" başlığı altında zaman serisi modelleme, kullanılacak modeller (LSTM, GRU, Transformer) ve performans değerlendirme (ROC-AUC, F1 skoru, doğruluk gibi metrikler) maddeleri görülür (ekrandan, 00:45:00). Modelin güvenilirliği için çapraz doğrulama ve hiperparametre optimizasyonu uygulanacaktır.

Teknik altyapı: Python; veri analizi için Pandas ve NumPy; makine öğrenmesi için scikit-learn; derin öğrenme için TensorFlow ve Keras; LSTM ve Transformer eğitimi yoğun işlem gücü gerektirdiği için GPU destekli sunucular; sürüm kontrolü için GitHub; anonimleştirme ve şifreleme.

Arayüz slaytı (ekrandan, 00:50:00): kullanıcı etkileşimi web tabanlı bir uygulamayla sağlanacak; duygu durumu grafikleri ve öneriler sunulacak; pilot kullanıcılarla yapılan testlerden geri bildirim alınacaktır. Tahmin edilen duygu durumu zaman içindeki değişimi gösteren grafiklerle sunulur; sistem o andaki duygu durumuna göre müzik de önerir (örneğin yorgun ya da gergin algılanan kullanıcıya daha rahatlatıcı parçalar).

### 4.5 Proje yönetimi, yaygın etki ve riskler

Proje yönetimi slaytı (ekrandan, 00:55:00): proje süresi 36 ay, 8 iş paketi. İş paketleri ve sorumluları:

| İP | İş paketi adı | Kim(ler) tarafından |
|---|---|---|
| 1 | Veri toplama altyapısının kurulması | Veri bilimi uzmanı, danışman |
| 2 | Davranışsal verilerin toplanması ve ön işleme | Veri bilimi uzmanı |
| 3 | Doğal etiketleme yönteminin geliştirilmesi | Veri bilimi uzmanı, danışman |
| 4 | Model eğitimi ve optimizasyonu | Modelleme uzmanı, yürütücü |
| 5 | Model değerlendirme ve karşılaştırmalı analiz | Modelleme uzmanı |
| 6 | Sonuçların görselleştirilmesi ve arayüz geliştirme | Arayüz geliştirici, yürütücü |
| 7 | Bilimsel yayın ve yaygınlaştırma süreçleri | Yürütücü, tüm araştırmacılar |
| 8 | Açık bilim platformlarına entegrasyon ve kod paylaşımı | Yürütücü, veri bilimi uzmanı |

Slayttaki açıklamaya göre her iş paketinin belirli hedefi, çıktısı ve zamanlaması vardır; iş paketleri ekip üyelerinin uzmanlık alanlarına göre dağıtılmıştır; yürütücü koordinasyonu sağlarken araştırmacılar modelleme, analiz ve raporlamayı üstlenir.

Yaygın etki: çıktıların ulusal ve uluslararası konferanslara (ISMIR, NeurIPS, INTERSPEECH örnekleri verilir) gönderilmesi; bireylerin dijital davranışlarının kendileri hakkında ne söylediğine dair farkındalık; öneri sistemlerine ve dijital ruh sağlığı uygulamalarına entegrasyon; kodların açık kaynak paylaşılması.

Riskler ve alternatif senaryolar (ekrandan, 01:00:00):

- **Teknik riskler:** Spotify API erişiminde sınırlama olasılığı, veri formatlarının beklenenden farklı olması.
- **Yöntemsel riskler:** Model performansının düşük kalması, etiketleme süreçlerinde duygu temsilinin zayıf olması.
- **Çözüm stratejileri:** Mock (sahte) veri üretimi, veri artırma teknikleri, alternatif etiketleme sistemleri, hiperparametre optimizasyonu.

Genel değerlendirmede grup, kullanıcıdan aktif veri toplamadan pasif dijital davranışlardan duygu tahmini yapmanın yenilikçi olduğunu, kullanıcıdan ek çaba istemediği için uygulanabilir olduğunu ve müzik platformlarının öneri algoritmalarına ya da ruh sağlığı izleme sistemlerine entegre edilebileceğini söyler. Akıllı saatte geçmiş nabız verisinin görülebilmesi gibi ruh halinin de geriye dönük izlenebileceği benzetmesini yapar.

## 5. Üçüncü sunuma geri bildirim: girdi, çıktı, başarı ölçümü ve slayt

### 5.1 Girdi ve çıktı nedir?

Hoca sunumun ortasında modelin ne yapacağını sorar: girdi ne, çıktı ne, nasıl bir model? Grubun cevabı şudur: kullanıcının geçmiş müzik dinleme verileri girdi olarak alınır; LSTM gibi modellerle kullanıcının hangi duygu durumundayken ne tür müzik dinlediği öğrenilir; çıktı olarak hem gelecekteki olası duygu durumu tahmin edilir hem de o anki duygu durumuna göre parça önerilir.

### 5.2 Başarı nasıl ölçülecek?

Hoca ardından başarı ölçümünün nasıl yapılacağını, neyin ölçüleceğini sorar ve performans değerlendirme slaytını yeniden açtırır. Grup, F1 skoru gibi metriklerle tahminin ne kadar doğru olduğunu ölçeceklerini söyler. Hoca, ROC-AUC, F1 skoru ve doğruluğun sınıflandırma metrikleri olduğunu, bir model sınıflandırma modeli olduğunda kullanıldığını hatırlatır ve net bir cevap ister: neyin kategorize edileceği, çıktının hangi kategoriler olacağı ve bu sınıflandırmanın doğruluğunun bu metriklerle ölçüleceği açıkça söylenmelidir.

Hoca sorularının eleştiri amacı taşımadığını, konuya ilgi duyduğu ve öneriyi geliştirmeye yönelik sorduğunu belirtir. Grup son olarak şu kurguyu verir: kullanıcının üzgün olduğu durumlarda ve mutlu olduğu durumlarda dinlediği müzikler belirlenir ve bu duygu durumlarına göre sınıflandırılır; o an dinlenen müzik bu sınıflarla eşleştirilerek duygu durumu tahmin edilir ve doğruluk bu şekilde ölçülür. Hoca cevabın geliştirilebileceğini söyler.

> **Hocanın vurgusu:** Bir modelin başarı ölçütünü verirken yalnız metrik adlarını saymak yetmez. Modelin girdisi, çıktısı (hangi sınıflar), neyin sınıflandırılacağı ve bu sınıflandırmanın hangi metrikle ölçüleceği net olarak söylenmelidir.

> **Ek bilgi (derste anlatılmadı):** Accuracy doğru sınıflanan örneklerin oranıdır. Precision, pozitif tahmin edilenlerin ne kadarının gerçekten pozitif olduğunu; recall, gerçek pozitiflerin ne kadarının yakalandığını ölçer. F1 bu ikisinin harmonik ortalamasıdır: $F_1 = \frac{2PR}{P+R}$. ROC-AUC, sınıflandırıcının farklı eşiklerde pozitifleri negatiflerden ayırma yeteneğini tek bir sayıyla özetler.

### 5.3 Slayt tasarımı

Hoca bazı slaytlarda yazıların çok küçük olduğunu (örneğin iş paketi tablosu) ve büyük paragraflar bulunduğunu söyler. Slaytlarda daha büyük punto ve daha az metin olmalıdır: birkaç kelimelik, örneğin beşer kelimelik 3-4 madde yeterlidir. Grup, slaytı okuyan birinin de tanımları görebilmesi için cümleleri bilerek eklediğini söyler. Hoca, ayrıntının slayta yazılmaması, sunan kişi tarafından anlatılması gerektiğini; dinleyicinin şekilleri görmesinin önemli olduğunu tekrarlar. Grubun anlatımını yine de beğendiğini, metin daha az olsa daha iyi olacağını belirtir.

> **Hocanın vurgusu:** Slaytta büyük paragraf olmaz; büyük punto, az kelimeli birkaç madde ve şekiller kullanılır, ayrıntı sözlü anlatılır.

Hoca ayrıca çevrim içi sunumda kameranın açık olması gerektiğini hatırlatır.

## 6. Dördüncü öneri: Türkçe sahte haber tespiti

### 6.1 Problem ve kapsam

Dördüncü grup, dijital dünyadaki sahte haber sorununa karşı yapay zekâ tabanlı bir çözüm önerir. Sosyal medyada bilgi çok hızlı yayılır ama doğruluğu çoğu zaman sorgulanmaz. Önerinin kapsamı Türkçe içeriklere odaklanan bir modeldir. Grup iki teknolojiyi açıklar: doğal dil işleme, bilgisayarın insan dilini yalnız kelime olarak değil anlam ve yapı olarak incelemesini sağlar; makine öğrenmesi ise binlerce doğru ve sahte haber örneğinden aradaki farkları öğrenir. Haberler; dil yapısı, kelime seçimi, kaynak güvenilirliği ve içerik tutarlılığı gibi parametrelere göre değerlendirilir.

Projenin amacı Türkçe haberlerde yanlış ve yanıltıcı haberlerin yayılmasını önlemektir. Bunun için %50 doğru ve %50 sahte haberden oluşan yaklaşık 5000 haberlik bir veri seti oluşturulacaktır. Grup, İngilizce için bu tür uygulamalar bulunduğunu ama Türkçe için çok az olduğunu söyler. Hiciv amaçlı haber siteleri, gerçek habere benzeyen ama dikkatle okununca yanlış olduğu anlaşılan içeriklere örnek verilir.

### 6.2 Modeller, araştırma sorusu ve hipotezler

Veri seti dört farklı transformer tabanlı dil modeli üzerinde ayrı ayrı eğitilecektir: ConvBERT, BERTurk, mBERT ve DistilBERT (ekrandan, 01:10:00). Slayttaki tanıma göre transformer tabanlı dil modeli, doğal dil işlemede metinleri anlama ve üretmede başarılı bir mimaridir; geleneksel yapılar yerine öz dikkat (self-attention) mekanizmasıyla kelimeler arasındaki ilişkileri daha etkili öğrenir. Grup başlangıçta GPT'yi de beşinci model olarak düşündüğünü ama Türkçe haberlerde kullanmayı uygun görmediği için dört modelde kaldığını söyler.

Araştırma sorusu: sosyal medya ve dijital haber platformlarında yayımlanan Türkçe haberlerin doğruluğu, transformer tabanlı dil işleme modelleriyle ne ölçüde tespit edilebilir; hangi model sahte haber tespitinde en yüksek sınıflandırma başarısını sağlar? Hipotezler: transformer tabanlı modeller Türkçe haberlerde sahte ve gerçek haber ayrımını yüksek doğrulukla yapabilir; Türkçeye özel eğitilmiş modeller daha yüksek başarı sağlar; metinlerin dilsel özellikleri (sözcük çeşitliliği, cümle uzunluğu, anlam bütünlüğü) başarıyı etkiler. Grup, kendi küçük ön denemelerinde BERTurk ile yaklaşık %83 doğruluğa ulaşıldığını aktarır ve bunu uygulanabilirliğin göstergesi olarak sunar.

### 6.3 Yöntem

Yöntem bölümünün başlıkları (ekrandan, 01:15:00): araştırma tasarımı, veri toplama süreci, etiketleme süreci, ön işleme, modelleme süreci, bağımlı ve bağımsız değişkenler, analiz yöntemleri, karşılaştırmalı değerlendirme, yöntem seçiminin gerekçesi ve literatür dayanağı, ön çalışmalar, araştırma yöntemine ilişkin akış şeması.

- **Araştırma tasarımı:** Proje deneysel bir araştırma çerçevesindedir; amaç doğru ve sahte haberleri ayırt eden bir sınıflandırma sistemi geliştirmek ve transformer tabanlı modelleri karşılaştırmaktır.
- **Veri toplama:** Haber kaynaklarından ve sosyal medyadan yaklaşık 5000 haber toplanacaktır. Hedef %50-%50 dengedir, ancak bulunan kaynaklara göre %49-%51 gibi küçük sapmalar olabilir. Doğru haberler için haber ajanslarından da yararlanılacaktır.
- **Etiketleme:** Haberler doğrulama platformlarındaki sonuçlar referans alınarak, çapraz kontrol ve uzman görüşüyle manuel olarak etiketlenecektir.
- **Ön işleme:** Tokenizasyon (metni parçalara ayırma), tüm harfleri küçük harfe çevirme, anlamsız kelimelerin (durak kelimeler) ve noktalama işaretlerinin atılması, lemmatizasyon. Grup bu adımların daha yüksek başarı sağladığını söyler.
- **Bağımsız ve bağımlı değişkenler:** Bağımsız değişken, doğruluğu bilinmeyen haber metinleridir; bağımlı değişken, haberin sahte olup olmadığını gösteren model çıktısıdır.

<!-- BELİRSİZ: Altyazıda ön işleme adımlarının adı "Punction Cleaning and Lemonization" diye geçiyor (01:17:22); büyük olasılıkla "punctuation cleaning and lemmatization" kastediliyor. -->

**Analiz yöntemleri** (ekrandan, 01:20:00): model çıktıları accuracy (doğruluk oranı), precision, recall ve F1-score ile değerlendirilecektir. Slayta göre bu metriklerin her biri, özellikle dengesiz veri kümelerinde (örneğin sahte haberlerin az olduğu senaryolarda) model başarımını daha adil biçimde değerlendirmeyi sağlar (Sasaki, 2007).

**Karşılaştırmalı değerlendirme:** Elde edilen F1 skorları hem eşleştirilmiş t testiyle (ortalama farkı) hem de Wilcoxon işaretli sıralar testiyle (medyan) karşılaştırılarak hangi modelin Türkçeye daha uygun olduğu belirlenecektir.

<!-- BELİRSİZ: Altyazıda testlerin adları bozuk ("P3T testle hem de Bilkaks'ın saygı renk testle", 01:20:03); bağlama göre eşleştirilmiş t testi ve Wilcoxon işaretli sıralar testi kastediliyor. -->

Modelleme kısmında sunucu transformer yapısını şöyle anlatır: modelde bir kodlayıcı (encoder) ve bir kod çözücü (decoder) vardır; kodlayıcı aldığı kelimeyi vektöre dönüştürür ve kod çözücüye verir; böylece kelimeler arası bağlantılar daha rahat yakalanır. Türkçeye daha uygun olduğu için çalışmanın BERTurk ile sürdürülmesi planlanır.

> **Ders sonrası not:** Sunumda transformer yapısı "encoder ve decoder" diye anlatıldı. Önerideki BERT ailesi modelleri (ConvBERT, BERTurk, mBERT, DistilBERT) yalnız kodlayıcı (encoder) katmanlarından oluşur; kod çözücü içermez. Kodlayıcı-kod çözücü yapısı özgün transformer'da ve çeviri gibi metin üretme görevlerinde kullanılır.

Araştırma akışı: veri toplama → veri temizleme ve ön işleme → veri setinin etiketlenmesi → transformer modellerinin eğitimi → model performans ölçümü ve karşılaştırma → prototip sistem tasarımı → sonuçların yayılımı.

### 6.4 İş paketleri, çıktılar ve etki

İş-zaman çizelgesi (ekrandan, 01:25:00) 36 aylık bir tablo üzerinde dört iş paketi gösterir:

| İP | İş paketi adı | Projenin başarısındaki önemi | Kim(ler) tarafından | Aylar |
|---|---|---|---|---|
| 1 | Veri toplama ve etiketleme | %90 | Tüm ekip paydaşları | 1-3 |
| 2 | Model eğitimi ve optimizasyon | %90 | Tüm ekip paydaşları | 4-7 |
| 3 | Sistem entegrasyonu | %85 | Tüm ekip paydaşları + yazılımcı | 8-9 |
| 4 | Yaygınlaştırma | %80 | Tüm ekip paydaşları + reklam kanalları | 10-12 |

İlk üç ayda güvenilir Türkçe kaynaklardan veri toplanıp elle kontrol edilecek ve etiketleme kuralları (neye göre doğru ya da sahte denileceği) standartlaştırılacaktır; yeterli haber bulunamaması bu aşamanın riskidir ve süre uzayabilir. Model eğitimi için dört ay öngörülür; donanım yetersizliği ve bilgi eksikliği risk olarak belirtilir. Entegrasyon için bir yazılımcıyla iki aylık bir süreç, yaygınlaştırma için bir tanıtım ekibi düşünülür. Grup, sosyal medyada haberin doğruluğunu soran kullanıcılara cevap veren mevcut bir yapay zekâ asistanını örnek gösterir ve benzer bir sistem hedefler.

Çıktılar: ilk bir-iki yılda bir makale ve bir sempozyum bildirisi, iki-üç yılda prototip; yüksek lisans öğrencisi yetiştirilmesine katkı. Uygulama alanları: öncelikle sosyal medya, ayrıca yayın düzenleyici kurumlar ve itibarını yalan haberlere karşı korumak isteyen şirketler. Sosyo-ekonomik ve kültürel katkı slaytına göre (ekrandan, 01:30:00) sahte haberlerin yayılımını azaltmak dijital toplumda güven ortamı oluşturur, vatandaşların bilinçli içerik tüketmesini sağlar, yanlış bilginin neden olduğu kutuplaşma ve önyargıları hafifletir, nefret söylemi ve manipülasyonla mücadeleye dolaylı destek verir, salgın, afet ya da acil durumlarda yanlış bilginin yol açabileceği paniği önler ve resmi kurumların doğru bilgi paylaşımını destekler.

<!-- BELİRSİZ: Altyazıda uygulamayı kullanabilecek bir kurumun adı bozuk ("Rütücpon'u", 01:27:49); büyük olasılıkla yayın düzenleyici bir kurum kastediliyor. -->

Hoca sunumu beğendiğini söyler.

## 7. Beşinci öneri: market stok optimizasyonuyla gıda israfının azaltılması

### 7.1 Problem, araştırma sorusu ve özgün değer

Beşinci grubun konusu, gıda israfını önlemek için market stok optimizasyonudur. Araştırma sorusu: perakende satış noktalarında (marketlerde) gıda israfı makine öğrenmesi ve veri analitiğiyle nasıl azaltılabilir, azaltılabilir mi? Grup, gıda israfının herkesin bildiği ama süregelen, hatta tüketim alışkanlıklarının değişmesiyle artma eğiliminde olan bir sorun olduğunu söyler. Yaklaşım, tüketici ihtiyaç ve taleplerine gerçek zamanlıya yakın cevap veren dinamik bir stok yönetimidir. Pilot çalışmalar farklı tüketici profillerine sahip satış noktalarında yapılacaktır. Uzun vadeli hedef, yöntemin ilaç gibi bozulabilir ürün içeren diğer sektörlere de yaygınlaştırılmasıdır.

Özgün değer: mevcut çalışmalarda bir ya da iki algoritmanın çalıştırıldığı ve bütün değişkenlerin dikkate alınmadığı görülür. Örneğin "yaz gelince dondurma tüketimi artar" gibi genel bir kural, satış noktasının tüketici profili ya da alım gücü dikkate alınmadan bütün noktalara uygulanır. Öneride her satış noktası için birden fazla kriter farklı algoritmalarla değerlendirilir; böylece her satış noktasının stok yönetimi için ayrı bir "kimlik" oluşturulur.

### 7.2 Yöntemler

Yöntemler slaytı (ekrandan, 01:35:00):

- **Araştırma tasarımı:** Satış verilerinin analizi; talep tahminleri ve stok seviyelerinin değerlendirilmesi: dinamik bir model.
- **Bağımsız değişkenler:** Satış verileri, fiyatlandırma, promosyonlar, son kullanım tarihleri, sezonluk değişimler.
- **Bağımlı değişkenler:** Talep tahminleri, stok seviyeleri, gıda israfı oranları.
- **Veri toplama yöntemleri:** Satış tarihleri, ürün türleri, fiyatlandırmalar ve kampanya bilgileri → geçerlilik ve tutarlılık sağlanması.
- **Analiz yöntemleri:** Zaman serisi analizi, makine öğrenimi teknikleri, stok optimizasyonu.
- **İstatistiksel yöntemler:** ARIMA ve üstel düzleştirme (exponential smoothing) ile çapraz doğrulama.
- **Ön çalışma:** Literatürdeki diğer çalışmalara kıyasla daha esnek ve sürdürülebilir bir çözüm.
- **Başarı kriterleri:** Gıda israfında azalma, farklı sektörlere uyarlanabilirlik.

Sunucu iki yöntemi şöyle ayırır: ARIMA daha geniş bir zaman aralığını kapsar; üstel düzleştirme daha güncel verilere ağırlık verir. Örnek olarak yoğurt verilir: yoğurt genel olarak çok tüketilen bir üründür (geniş zaman aralığındaki eğilim), ancak yaz aylarında bozulma riski nedeniyle tüketimi azalabilir (güncel değişim). İki bakış birlikte kullanılarak talep tahmini yapılacaktır.

> **Ders sonrası not:** Sunumda ARIMA "sezonluk değişimleri öngörmeyen" bir yöntem olarak anlatıldı. Temel ARIMA mevsimselliği doğrudan modellemez; mevsimsellik için mevsimsel ARIMA (SARIMA) ya da mevsimsel üstel düzleştirme (Holt-Winters) kullanılır. Üstel düzleştirmenin özelliği, yakın tarihli gözlemlere geçmiştekilerden daha büyük ağırlık vermesidir.

### 7.3 İş çizelgesi ve iş paketleri

İş çizelgesi: literatür taraması; veri toplama, temizleme ve işleme; talep tahmini ve stok optimizasyonu modelinin geliştirilmesi; pilot uygulama noktalarının belirlenmesi ve pilot uygulama; çıktıların değerlendirilmesi.

- **Literatür taraması:** Önceki araştırmaların eksiklerini ve akla gelmeyen artılarını bulmak; risk, perakende sektörünün büyüklüğü nedeniyle veriye tam erişimin mümkün olmayabilmesidir.
- **Veri toplama ve ön işleme:** Tekrar eden ve biçimsiz veriler ayıklanarak modele uygun biçime getirilir; dağınık veri ek maliyet ve süre doğurur.
- **Talep tahmini ve stok modeli:** Birbirine bağlıdır; bir bakkal ile büyük bir zincir marketin talebi aynı değildir, ölçeğe göre modellemek gerekir.

Talep tahmini modeli geliştirme iş paketinin tablosu (ekrandan, 01:40:00):

| Sütun | İçerik |
|---|---|
| Hedef | Talep tahmini yapan model geliştirilecek, markete özel stok stratejileri ile envanter optimize edilecektir |
| Yapılacak işler | Geçmiş satış verileri toplanıp analiz edilir; uygun makine öğrenimi yöntemleri seçilir; stok yönetimi stratejileri geliştirilir; veri temizliği yapılır ve model doğruluğu değerlendirilir |
| Görev dağılımı | Araştırmacı: model geliştirme, ML yöntemleri; danışman: metodolojik denetim; yardımcı: veri toplama, temizlik, analiz; bursiyer: veri düzenleme, tamamlama, ön işleme |
| Başarı ölçütü | Modelin gerçek satış verileriyle %90'ın üzerinde uyumlu olması; modelin stok yönetimini optimize ederek gıda israfını %15 azaltması |
| Risk yönetimi | Veri kalitesi sorunları, verilerin eksik veya hatalı olması → veri iyileştirme ve ek önlemler; modelin yetersiz performansı → alternatif makine öğrenimi yöntemleri ve optimizasyon teknikleri |

Sunucu sözlü olarak, pilot bir noktada stok yönetiminin zaten %80 başarılı olduğu varsayılırsa %5-10'luk ek bir iyileşmenin bile başarı sayılması gerektiğini söyler. Pilot uygulamada büyük, orta ve küçük ölçekli farklı satış noktaları seçilmelidir; yalnız büyük ölçekli yerler seçilirse modelin küçük ölçekli işletmelerdeki başarısı doğrulanamaz.

### 7.4 Altyapı, çıktılar ve yayılım

Araştırma altyapısı: Python; veri işleme için Pandas ve NumPy; makine öğrenmesi için scikit-learn ve ikinci bir kütüphane; PostgreSQL veritabanı; IoT sensörlerinden gelen verinin bir kuyruk teknolojisiyle veritabanına aktarılması; Power BI gibi bir raporlama aracıyla görselleştirme. Çıktılar: veritabanıyla bütünleşik bir prototip, pilot uygulamalardan teknik rapor, kullanım senaryolarının belgelenmesi ve açık kaynaklı bir sürüm.

<!-- BELİRSİZ: Altyazıda makine öğrenmesi kütüphaneleri "Stricitlone ve G-Bus" diye geçiyor (01:43:03); ilki büyük olasılıkla scikit-learn, ikincisi büyük olasılıkla XGBoost. -->

Hedef kitle ve yayılım slaytı (ekrandan, 01:45:00):

1. Akademisyenler ve araştırmacılar: makaleler, konferanslar ve seminerlerle; yeni araştırmaların gelişmesi ve modelin akademik çalışmalarla doğrulanması.
2. Politika yapıcılar ve kamu kurumları (çevre ve tarım bakanlıkları): raporlar, sunumlar, politika önerileri ve toplantılarla; sürdürülebilir gıda ve atık yönetimi politikaları.
3. Özel sektör (perakende, tedarikçiler, üreticiler, lojistik şirketleri): çalıştaylar, seminerler, iş birlikleri ve vaka analizleriyle; stok optimizasyonuyla israfın azaltılması ve kârlılığın artırılması.
4. Bireyler (tüketiciler ve toplum): sosyal medya kampanyaları ve toplumsal etkinliklerle; israfı azaltmaya yönelik bilinç.
5. Sivil toplum kuruluşları: iş birlikleri ve proje sunumlarıyla; kampanyalarda proje bulgularının kullanılması.

Genel yayılım yöntemi olarak akademik yayınlar, basın bültenleri, seminerler ve sosyal medya kampanyaları belirtilir. Beklenen kazanım, gıda israfı ve stok yönetimi konusunda farkındalık oluşturmak ve marketlerde israfın somut olarak azaldığını görmektir.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:16:41): Akıllı sınıf önerisi yapılabilir mi? Tam olarak ne yapılacak; öğrencilerin görüntüleri mi alınacak, yüz tanıma yapılacak, sonra ne olacak?

> **Cevap (derste verilen):** Grup, sınıflarda kamera sistemiyle görüntü toplanacağını; önce yüzlerin tanınacağını, ardından duygu analizi yapılacağını (sıkılmış, uyukluyor, dikkatle dinliyor gibi etiketlerle); önceden eğitilmiş modellerin kendi görüntüleriyle ince ayarlanacağını ve model eğitildikten sonra sonuçların görselleştirme araçlarıyla bir gösterge panelinde akademisyenlere sunulacağını söyler. Hoca bunu, öğretmenin kendisi bakmak yerine sistemin ona hangi öğrencinin sıkıldığını söylemesi olarak özetler.

**Soru 2** (derste sözlü, 00:49:33): Müzik ve duygu durumu önerisinde girdi ne, çıktı ne, nasıl bir model kullanılacak?

> **Cevap (derste verilen):** Girdi, kullanıcının geçmiş müzik dinleme verileridir. LSTM gibi zaman serisi modelleriyle kullanıcının hangi duygu durumundayken ne dinlediği öğrenilir. Çıktı, gelecekteki olası duygu durumu tahmini ve o anki duygu durumuna göre parça önerisidir.

**Soru 3** (derste sözlü, 00:51:32 ve 00:52:09): Başarı ölçümü nasıl olacak, neyi ölçecek? Performans değerlendirmesinde neyin performansı değerlendirilecek?

> **Cevap (derste verilen):** Hoca, ROC-AUC, F1 skoru ve doğruluğun sınıflandırma metrikleri olduğunu hatırlatır ve şu biçimde net bir cevap bekler: model şu kategorileri üretecek, şunlar sınıflandırılacak ve bu sınıflandırmanın doğruluğu bu metriklerle ölçülecek. Grup son olarak üzgün ve mutlu olunan durumlarda dinlenen müziklerin sınıflandırılacağını, o an dinlenen müziğin bu sınıflarla eşleştirilerek duygu durumunun tahmin edileceğini ve doğruluğun buna göre ölçüleceğini söyler; hoca cevabın geliştirilebileceğini belirtir.

## Dersin Toparlaması

Bu derste beş araştırma projesi önerisi sunuldu: akıllı sınıfta gerçek zamanlı dikkat ve duygu takibi, sığırlarda topallığın YOLOv5, OpenPifPaf ve CatBoost ile tespiti, Spotify verisinden zaman serisi modelleriyle duygu durumu tahmini, transformer tabanlı modellerle Türkçe sahte haber tespiti ve ARIMA ile üstel düzleştirmeye dayalı market stok optimizasyonu. Önerilerin hepsi TÜBİTAK 1001 yapısını izleyerek problem, özgün değer, amaç ve hedefler, yöntem, iş paketleri, iş-zaman çizelgesi, riskler ve yaygın etki bölümlerini içeriyordu.

Hocanın sorularından çıkan temel ders şudur: bir model önerisinde girdi, çıktı ve başarı ölçütü açık ve somut tanımlanmalıdır; metriklerin adını saymak yetmez, çıktının hangi sınıflar olacağı ve neyin hangi metrikle ölçüleceği söylenmelidir. Sunuşta az metinli, büyük puntolu slaytlar ve slaytı okumadan yapılan anlatım iyi örnek olarak gösterildi. Bu ilkeler, önceki derslerde anlatılan proje önerisi bölümleri ve sunum teknikleriyle doğrudan bağlantılıdır ve önceki sunum dersindeki geri bildirimleri tamamlar.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
