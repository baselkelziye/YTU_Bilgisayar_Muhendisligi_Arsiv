# Ders 6 Genişletilmiş Notu: DFD Uygulaması, Nesneye Yönelik Analiz ve Sistem Tasarımına Giriş

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Veri akış diyagramı uygulaması: ders kayıt sistemi
- 2. Karar tablosu, karar ağacı ve veri sözlüğünün tekrarı
- 3. Nesneye yönelik analizin temel kavramları
- 4. Kullanım senaryoları (use case)
- 5. Kavramsal sınıf diyagramı
- 6. Sistem tasarımına giriş
- 7. Ön tasarım: altyapı, donanım ve yazılım alımı
- 8. Yapı diyagramı (structure chart)
- Örnek Sorular
- Dersin Toparlaması

## 1. Veri akış diyagramı uygulaması: ders kayıt sistemi

Ders, bir önceki hafta verilen veri akış diyagramı (DFD) alıştırmasının değerlendirilmesiyle başladı. Alıştırmada bir üniversitenin ders kayıt sistemi için taslak (bağlam) diyagramı ve ayrıntılı veri akış diyagramlarının çizilmesi isteniyordu. İki öğrenci çözümlerini ekranda gösterdi; hoca her birini DFD kurallarına göre inceledi.

### 1.1 Birinci çözüm: taslak diyagram

Taslak diyagramda dış varlıklar öğrenci, bölüm ve öğretim üyesidir; üçü de "ders kayıt sistemi" adlı tek işlemle veri alışverişi yapar. Sistem öğrenciye seçebileceği ders listesini sunar, bölüm sisteme açılacak derslerin bilgisini verir. Öğretim üyesinin ilişkisi konusunda hoca bir düzeltme yaptı: öğretim üyesi sınıf listesini sisteme vermez; sistemden dersi alan öğrencilerin listesini alır ve not girişini yapar. Hocaya göre bu düzeltme dışında veri kaynakları doğru belirlenmişti.

### 1.2 Birinci çözüm: 1. düzey DFD

Birinci düzey diyagram dört işlem ve üç veri deposundan oluşur (ekrandan, 00:05:00):

| Öğe | Ad |
|---|---|
| İşlem 1.0 | Ders Seçimi İnceleme ve Kredi Hesabı |
| İşlem 2.0 | Öğrenci Kaydı İşleme |
| İşlem 3.0 | Açılacak Dersleri İşleme |
| İşlem 4.0 | Sınıf Listesi İşleme |
| D1 | Açık Dersler |
| D2 | Müfredat |
| D3 | Öğrenci Bilgi Deposu |
| Dış varlıklar | Öğrenci, Bölüm, Öğretim Üyesi |

Veri akışları diyagramdaki sırayla şöyledir:

- Bölüm → 3.0: açılacak derslerin bilgileri.
- D2 Müfredat → 3.0: müfredat bilgileri (öğrencinin bölümünün müfredatı, krediler).
- 3.0 → Öğrenci: seçilebilir ders listesi.
- 3.0 → D1 Açık Dersler: ders bilgileri.
- Öğrenci → 1.0: seçilmiş dersler.
- D2 Müfredat → 1.0: kredi bilgileri.
- D1 Açık Dersler → 1.0: ders saati ve kontenjan bilgisi.
- 1.0 → 2.0: doğrulanmış ders seçimi (ders saati çakışması gibi kontroller yapıldıktan sonra).
- 2.0 → D3: alınan dersler; D3 → 2.0: öğrenci bilgileri.
- 2.0 → D1: öğrenci ders kaydı (dersi alan öğrenci olarak kayıt).
- D1 → 4.0: öğrenci kayıtları.
- 4.0 → Öğretim Üyesi: dersi alan öğrenciler; Öğretim Üyesi → 4.0: sınıf listesi (notlarla).
- 4.0 → Bölüm: sınıf listesi.

Diyagramda D1, D2 ve Bölüm birden fazla yerde çizildiği için tekrar çizilen kopyaların köşesine küçük bir çizgi çekilmiştir.

Hoca diyagramı kurallar açısından denetledi. Bir dış varlıktan başka bir dış varlığa doğrudan veri gitmemektedir; bir veri deposundan başka bir veri deposuna da doğrudan veri gitmemektedir. Ayrıca önceki derste söylemediği bir kuralı ekledi: bir veri deposu ya da veri kaynağı diyagramda ikinci kez kullanılıyorsa bu, köşeye bir çizgi çekilerek gösterilir. Bu kural hem saklama ortamları hem dış varlıklar için geçerlidir.

### 1.3 Birinci çözüm: 2. düzey DFD

İkinci düzeyde 2.0 Öğrenci Kaydı İşleme açılmıştır (ekrandan, 00:10:00). İçinde iki alt işlem vardır:

- 2.1 Öğrencinin Aldığı Derslerin Kaydedilmesi: 1.0'dan doğrulanmış ders seçimini alır, D3 Öğrenci Bilgi Deposu'na alınan dersleri yazar.
- 2.2 Öğrencinin Dersi Alanlar Listesine Eklenmesi ve Kontenjanın Güncellenmesi: doğrulanmış ders seçimini ve D3'ten öğrenci bilgilerini alır, D1 Açık Dersler'e öğrenci ders kaydını yazar ve kontenjanı günceller.

Hoca burada iki alt işlem arasında doğrudan bilgi gidip gitmediğini sordu. Gitmemektedir: 2.1 veriyi saklama ortamına kaydeder, 2.2 aynı saklama ortamındaki veriyi kullanır. Bu bakış açısıyla diyagram kurallara uygundur.

### 1.4 İkinci çözüm: daha sade bir kapsam

İkinci öğrencinin çözümünde taslak diyagramda öğretmenler verdikleri dersleri sisteme bildirir, öğrenciler ders kayıt formunu doldurur, kabul edilen kayıtlardan sınıf listeleri oluşur. Birinci düzeyde öğretmenlerin verdiği dersler alınır, hangi derslerin açılacağına karar verilip ders listeleri saklanır; sınıf kapasitelerine göre kontenjanlar belirlenip saklanır; öğrenciler kontenjan ve ders listelerine göre kayıt formunu doldurup derse kaydolur; sonunda sınıf listeleri oluşturulur.

Hoca bu çözümde bölümün işin içine katılmadığını belirtti. Böylece sistem farklı bir kısıtla kurulmuş olur: ders listeleri ve kontenjanlar bölüm yerine doğrudan öğretim üyelerinin girdiği bilgiyle belirlenir. Çözüm daha sadedir, ama kurallara uygun olduğu ve sistemin bütününü kapsadığı için o da doğrudur. Alıştırmada en basit hâlin istendiğini, not girişinin eklenip eklenmemesinin serbest olduğunu hatırlattı. Bu çözümde sistem basit olduğu için birinci düzey gerekli ayrıntıyı zaten vermiş, ikinci düzeye ihtiyaç kalmamıştır.

> **Hocanın vurgusu:** Önemli olan diyagramın kurallara uygun olması ve işin kapsamını tam oluşturmasıdır; ayrıntı düzeyi çözüme göre değişebilir.

## 2. Karar tablosu, karar ağacı ve veri sözlüğünün tekrarı

Hoca konuya geçmeden önce önceki derste kalınan yeri özetledi. DFD için fatura hazırlama örneği yapılmıştı. Ardından karar tabloları anlatılmıştı: hangi kararların alınacağı ve hangi durumların bulunduğu bir tabloda gösterilir.

Önceki derste kullanılan örnek, disiplin cezası, not ortalaması ve giriş puanına göre öğrencilerin burs alıp alamayacağını ve hangi tür burs alacağını belirleyen bir karar tablosuydu. $n$ tane soru (durum) varsa tabloda en fazla $2^n$ kolon olabilir. Bu örnekte 3 durum olduğu için en fazla $2^3 = 8$ kolon beklenir. Ancak bir durum "önemsiz durum" yaratır: öğrenci disiplin cezası almışsa diğer koşullar ne olursa olsun "burs alamaz" kararı uygulanır. Bu yüzden tablo 5 kolona iner.

Aynı if bloklarını tanımlamak için ağaç yapısı da kullanılabilir. Karar ağaçlarında sorular ve sorulara verilen cevaplarla dallanarak işlem yürütülür.

Veri sözlüğü (data dictionary), bilişim maddelerinin içeriğini bilgi planlarına uygun olarak tanımlamak amacıyla düzenlenir. Yalnız DFD'deki bilgileri değil, ER diyagramlarındaki veri tanımlamaları dahil bütün bilgileri içerir. Kaydettiği bilgiler veri deposuyla, veri akışıyla (hangi işlemden hangi işleme bilgi gittiği), işlemlerin tanımlarıyla ve veri yapısıyla ilişkilidir. Veri elemanı, veri saklama ortamı, veri akışı ve işlemler için girişler yapılır; örneğin bir işlem için hangi girdilerle hangi işlemin gerçekleştiği ve hangi çıktının üretildiği yazılır.

## 3. Nesneye yönelik analizin temel kavramları

Sistem tasarımına geçmeden önce hoca, gereksinim analizinin nesneye yönelik yaklaşımla nasıl yapıldığına geçti. Temel kavramlar nesneye yönelik programlama dersinde de görüldüğü için burada bir tekrar yapıldı, çünkü bu kavramlar analiz diyagramlarında kullanılacaktır.

### 3.1 Sınıf ve nesne

Sınıf, aynı özellik ve işlemlere sahip nesne kümesi için yapılan bir tanımlamadır. Sınıfta tanımlanan işlemler o sınıftan türetilen nesnelerde gerçekleştirilir. UML'de bir sınıf üç bölmeli bir kutuyla gösterilir: sınıfın adı, özellikleri ve işlemleri. Nesnelere uygulanacak işlemler mesaj ya da metot olarak da adlandırılır.

Sistem analizi sırasında önce kavramsal sınıf diyagramı oluşturulur; bu diyagram hangi nesnelerin birbirleriyle nasıl ilişkide olduğunu gösterir.

Ekrandaki örnekte iki sınıf vardır (ekrandan, 00:20:00):

| Mimar | Yapı |
|---|---|
| Ad : String | Ad : String |
| Soyad : String | Yer : String |
| DogumTarih : Date | YapımTarih : Date |
| OlumTarih : Date | Yapan : Mimar |

Bir sınıfın özellikleri yalnız basit veri tiplerinden oluşmak zorunda değildir; bir özellik başka bir sınıftan tanımlanmış bir nesne de olabilir. Yapı sınıfının "Yapan" özelliği Mimar tipindedir. Sınıflar arasındaki bu ilişkiye "sahip olma" (has-a) ilişkisi denir.

### 3.2 Çokluk (multiplicity)

İki sınıf arasındaki ilişkinin her ucunda kaç nesnenin ilişkide olabileceği yazılır. Satış ve satış kalemi gibi sınıflar arasındaki ilişkiler bu şekilde gösterilir. Olası değerler şunlardır:

- 0..1: hiç ilişki olmayabilir, olursa en fazla bir nesneyle.
- 0..* : hiç olmayabilir ya da çok sayıda nesneyle.
- 1: tam olarak bir nesneyle (birebir).
- 1..* : en az bir, en çok çok sayıda nesneyle (bire çoklu).

Alt sınır 0 ise ilişki seçimliktir: nesne diğer sınıfın hiçbir elemanıyla ilişkide olmayabilir. Alt sınır 1 ise en az bir elemanla mutlaka ilişkide olmalıdır.

### 3.3 Kümeleme ve kompozisyon

Kümeleme (aggregation) ve kompozisyon (composition), sınıflar arasındaki parça-bütün ilişkileridir. Farkları şudur: kümelemede alt parçalar yalnız o sınıfa ait üyeler değildir, kendi başlarına da kullanılabilir. Kümeleme, bütün tarafta içi boş bir eşkenar dörtgenle gösterilir. Ekrandaki örnekte yığın ile liste arasında kümeleme ilişkisi vardır.

Kompozisyonda ise parçalar bütünden bağımsız bir anlam ifade etmez. Bir kitap ile kitabın kısım ve bölümleri bu türdendir: bölümler kitaptan ayrı bir anlam taşımaz. Kompozisyon içi dolu bir eşkenar dörtgenle gösterilir.

> **Ders sonrası not:** Hoca bir yerde kümeleme ve kompozisyon işaretleri için "içi boş/dolu dikdörtgen" dedi; doğrusu, kendisinin de hemen öncesinde ve sonrasında söylediği gibi, içi boş ya da dolu eşkenar dörtgendir.

### 3.4 Genelleştirme ve çok şekillilik

Genelleştirme, genel tanımlar içeren bir ana sınıfla alt sınıflar arasındaki ilişkidir. Örneğin bir banka müşterisi kurumsal müşteri de olabilir, şahıs müşteri de. Genelleştirme ana sınıf tarafında içi boş bir üçgenle gösterilir (ekrandan, 00:25:00):

| Sınıf | Özellikler ve işlemler | Rol |
|---|---|---|
| Müşteri | ad : String, adres : String, krediHesapla() : Money | Ana sınıf |
| KurumsalMüşteri | krediDerecesi : int, krediLimiti : Money, krediHesapla() : Money | Alt sınıf |
| ŞahsiMüşteri | krediKartTipi : String | Alt sınıf |

Çok şekillilik (polymorphism), bir sınıftan yaratılmış nesnelerin aynı mesaja farklı tepkiler verebilmesidir. Bu örnekte "krediHesapla" işlemi farklı müşteriler için farklı hesaplanır. Ekrandaki kitap metnine göre ŞahsiMüşteri ana sınıftaki krediHesapla() metodunu olduğu gibi kullanır; KurumsalMüşteri ise bu metodu kendi ihtiyacına göre yeniden tanımlar. Bu yeniden tanımlamaya geçersiz kılma (overriding) denir.

## 4. Kullanım senaryoları (use case)

Nesneye yönelik sistem analizi denince akla sınıf diyagramlarının kavramsal gösterimi ve kullanım senaryoları gelir. Kullanım senaryoları hem bir diyagram hem bir belge olarak hazırlanır.

### 4.1 Tanımlar

UML'de sistemin davranışı, yani dış olaylara verdiği tepkiler ve dışarıdan görülebilen, test edilebilen davranışları kullanım senaryolarıyla gösterilir. Senaryolar, anlamlı bir sonuca ulaşmak için aktörler ile sistem arasında gerçekleşen olaylardır. Aktör, bir senaryoyla etkileşime geçen kişi, kavram ya da donanım birimidir. Önce aktörler (birinci aktör ve diğerleri), sonra gerçekleşen işlemler tanımlanır. Algoritmadan bilinen adımlar burada aktörlerin gerçekleştirdiği alt işlemler olarak sıralanır.

Ekrandaki kitap metnine göre kullanım senaryoları UML'de elipsle gösterilir; senaryonun adı elipsin içine ya da altına yazılır. Genelde aktörler senaryolarla etkileşimdedir; bir senaryo başka bir senaryoyla da ilişkili olabilir, ama bir aktörün doğrudan başka bir aktörle etkileşimde olması önerilmez (ekrandan, 00:30:00).

> **Hocanın vurgusu:** Bir aktör işle ilgili gibi görünse bile hiçbir senaryoyla ilişkisi kurulamıyorsa, o aktörün diyagramda işi yoktur.

Kullanım senaryosu modellemesinde ana aktöre yardım eden yardımcı aktörler de bulunabilir.

### 4.2 Kahve satış sitesi örneği

Örnek sistem bir kahve satış sitesidir. Site hazır kahve satar; müşteri özel kahve siparişi de verebilir. Bir alışverişte birden fazla kahve siparişi verilebilir. Siparişi tamamlamak için teslimat ve ödeme formları doldurulur, ödeme yapılır, ödeme doğrulanınca kahve depodan alınarak müşteriye teslim edilir. Hoca bu metnin mantıksal sıralamasına göre yedi alt işlemin belirlendiğini gösterdi. Birinci aktör müşteri, ikinci aktör depodaki kişidir.

Kullanım senaryosu diyagramı (ekrandan, 00:30:00):

- Aktörler: Müşteri (birinci aktör), Depo.
- Müşteri ile ilişkili senaryolar: Kahve Seçimi, Özel Kahve Oluşturma, Bilgi Girişi, Sipariş Verme, Sipariş Teslimatı.
- Depo ile ilişkili senaryo: Sipariş Teslimatı.
- Senaryolar arası ilişkiler:
  - Özel Kahve Oluşturma ---«extend»---> Kahve Seçimi
  - Sipariş Verme ---«include»---> Bilgi Girişi
  - Sipariş Teslimatı ---«include»---> Fatura Basımı

Hoca diyagramı şöyle okudu: Müşteri kahve seçimi yapar. Sipariş vermek istiyorsa önce bilgi girişi yapmalıdır; ama daha önce bilgi girdiyse sipariş verirken bunu tekrarlamasına gerek yoktur, bilgiler yalnızca getirilir. Bu yüzden bilgi girişi sipariş vermenin içinde tanımlanır (include). Kahve seçimi yaparken müşteri kendi karışımını (blend) oluşturmak isterse kahve seçimi özel kahve oluşturmayla genişletilir (extend). Sipariş teslimatı gerçekleştiğinde fatura basımı da bunun içinde yapılır (include). Depo, sipariş teslimatını gerçekleştiren birimdir; hoca Depo ile Sipariş Teslimatı arasındaki okun aslında ters yönde olması gerektiğini söyledi. <!-- BELİRSİZ: Hocanın okun yönüyle ilgili düzeltmesinin tam olarak hangi yönü kastettiği altyazıdan net değil (00:30:51). -->

### 4.3 Senaryolar arası ilişkiler

Sınıf diyagramında nesneler arasındaki ilişkiler gibi, kullanım senaryoları arasında da üç ilişki vardır:

- İçerme (include): bir senaryonun başka bir senaryoyu kullandığını belirtir. Sipariş verme senaryosunun içinde müşterinin ödeme ve teslimat bilgisini girmesi de vardır.
- Genişletme (extend): senaryo doğal akışına göre hazırlanır; bu akışa bir farklılaştırma ya da ek yapılmak istenirse senaryolar arasında extend belirtilir.
- Özelleştirme: sınıflar arasındaki türeme ilişkisine benzer şekilde senaryolar da türetilebilir. Örneğin ödeme işlemi kredi kartıyla, nakit, havaleyle ya da yerinde ödemeyle yapılabilir; ödeme şekilleri genişletilirse özelleştirme eklenir.

### 4.4 Kullanım senaryosu belgesi

Her senaryo, algoritmaya benzer bir akış tanımı içeren bir senaryo belgesiyle ayrıntılandırılır. Hoca belgeyi inceleme için ekranda bir süre bıraktı, sonra satır satır anlattı. Kitaptaki tablo şöyledir (ekrandan, 00:35:00):

| Alan | İçerik |
|---|---|
| Senaryo KS1 | Sipariş verme |
| Birinci Aktör | Müşteri |
| İlgililer ve Beklentileri | Kahve Sitesi: Müşterinin siparişi doğru ve eksiksiz kaydedilmeli, ödeme ve teslimat bilgileri doğru alınmalı. Depo: Siparişteki kahve miktarları doğru ve eksiksiz olmalı. |
| Ön Koşullar | Müşteri alışveriş sitesinde olmalı, sunulan seçenekler ile istediği kahveyi oluşturmalıdır. |
| Son Koşullar | Ödeme ve teslimat bilgileri doğrulanmıştır. Müşterinin siparişi sistem veritabanına teslimat yapılmak üzere kaydedilmiştir. |
| Ana akış | 1. Müşteri sipariş etmek istediğini belirtir. 2. Müşteri teslimat için adını ve adresini, teslimat bilgilerinden farklıysa fatura bilgilerini girer. 3. Müşteri ödeme şeklini seçer ve gerekli ödeme bilgilerini girer. 4. Sistem sipariş için benzersiz bir tanımlayıcı kod üretir, müşteri hesap bilgileri ile birlikte kaydeder. |
| Alternatif akış | 2a-3a: Müşteri gerekli tüm bilgileri sağlamadan siparişi tamamlar. Sistem bir hata mesajı vererek eksik olan bilgilerin tamamlanmasını ister. |

Bütün adımlar normal yürüyorsa ana akış baştan sona işler ve biter. Bir problem çıkarsa alternatif akış devreye girer. Örnekte yalnız bir problem (eksik bilgi) tanımlanmıştır; gerçek sistemlerde başka problemler de olabilir. Kitap metnine göre gerçek belgeler genellikle bu kadar kısa değil, daha açıklayıcı yazılır.

Genelde modellemede kullanım senaryoları yeterlidir. Çok karmaşık bir işlemde anlaşılabilirliği artırmak için bazı maddelere sözleşmeler (contracts) eklenir. Sözleşmeler, ön koşullar sağlandığında sistemin nasıl işlediğini ve son durumunu daha açıklamalı biçimde tarif eder.

> **Hocanın vurgusu:** Yapısal yaklaşım istendiğinde veri akış diyagramlarının hiyerarşik sırada ve kabaca bir ER diyagramının çizilmesi istenebilir. Nesneye yönelik analiz istendiğinde kahve sitesine benzer bir olay verilip use case diyagramının çizilmesi ve use case belgesinin yazılması istenebilir. Belgenin nasıl yazıldığını bu yüzden iyi inceleyin.

## 5. Kavramsal sınıf diyagramı

### 5.1 Amaç ve yöntem

Nesneye yönelik analizde sistemin iç durumu sınıf modeliyle tanımlanır. Kavramsal sınıf diyagramında uygulamada hangi sınıfların bulunduğu, aralarındaki ilişkilerin türü ve her sınıfın özellikleri belirtilir; işlemler tarafına girilmez.

Sınıf adayları kullanım senaryosundaki isimlerden çıkarılır. Sipariş verme senaryosunda müşteri, sipariş, teslimat bilgileri (ad, adres), fatura bilgileri, ödeme şekli ve ödeme bilgileri, veritabanı gibi isimler geçer. Bu isimler kullanılarak sınıf diyagramı çizilir. Hangi diyagramdan başlanacağı alışkanlığa ve çalışma biçimine bağlıdır: ekip önce sınıf diyagramını da çizebilir, önce kullanım senaryolarından da başlayabilir. Önce sınıflar ve özellikleri, sonra sınıflar arasındaki bağlantılar belirlenir; bunlar önce kâğıt üzerinde çalışılıp sonra sınıf diyagramına dönüştürülür. Bağlantılar arasında kümeleme, kompozisyon ya da genelleştirme olup olmadığı ve ilişkilerin sayısal karşılığı (çokluk) da gösterilir.

Ekrandaki kitap sayfasında, gereksinimlerde geçen bir kavramın gerçekten sınıf olarak gerçekleştirilip gerçekleştirilmeyeceğini belirlemek için şu sorular listelenir (ekrandan, 00:40:00):

1. Kavramla ilgili veri saklanması gerekiyor mu?
2. Değişik değerler alabilecek farklı özellikleri var mı?
3. Kavramdan birçok nesne türeyebilir mi?
4. Uygulamanın kapsama alanı içinde mi?
5. Kavramın sınırları iyi çizilmiş mi, tanımı tam yapılabiliyor mu?

Aynı sayfaya göre özellikler genellikle basit veri tiplerinden oluşur; özellik olarak düşünülen kavram daha karmaşık tipteyse büyük ihtimalle ayrı bir sınıf adayıdır.

### 5.2 Kahve sitesi sınıf diyagramı

Ekrandaki diyagram (ekrandan, 00:45:00) şu sınıfları içerir:

| Sınıf | Özellikler |
|---|---|
| Kahve Sitesi | (özellik yazılmamış) |
| Müşteri | ad : String, telefon : String, email : String |
| Kahve | tanım : String, birimFiyat : Money |
| Sipariş | tarih : Date, teslimAdres : String, durum : String |
| Sipariş Kalemi (soyut, italik) | miktar : int |
| ÖzelKalem | içerik : List, özelFiyat : Money |
| StandartKalem | stdFiyat : Money |
| Fatura | tarih : Date, adres : String, IDno : int |
| Ödeme | miktar : Money, tarih : Date, tip : String |

İlişkiler:

| İlişki | Uç 1 | Uç 2 | Tür |
|---|---|---|---|
| Kahve Sitesi – Müşteri | 1 | * | İlişkilendirme |
| Kahve Sitesi – Kahve | 1 | * | İlişkilendirme |
| Müşteri – Sipariş | 1 | 0..1 | İlişkilendirme |
| Sipariş – Sipariş Kalemi | 1 | 1..* | İlişkilendirme |
| Sipariş – Fatura | 1 | 0..1 | İlişkilendirme |
| Sipariş – Ödeme | 1 | 1 | İlişkilendirme |
| Kahve – Sipariş Kalemi | | | Kümeleme (içi boş eşkenar dörtgen) |
| Sipariş Kalemi – ÖzelKalem, StandartKalem | | | Genelleştirme (içi boş üçgen) |

Hoca diyagramı şöyle açıkladı. Bir kahve sitesi birçok müşteriye hitap eder; yıldız "çok" anlamındadır. Bir kahve sitesinde çok sayıda kahve tanımlanır. Bir müşteri hiç sipariş vermemiş olabilir ya da farklı tarihlerde çok sayıda sipariş vermiş olabilir.

> **Ders sonrası not:** Diyagramda Müşteri–Sipariş ilişkisinin sipariş ucunda 0..1 yazıyor; hoca bunun aslında yıldız (0..*) olması gerektiğini söyledi, çünkü bir müşteri birden fazla sipariş verebilir.

Bir sipariş verilmiş ama faturası henüz hazırlanmamış olabilir; bu yüzden fatura ucu 0..1'dir. Sipariş verilince ödemenin yapılmış olması gerekir; bu yüzden Sipariş–Ödeme ilişkisi birebirdir. Bir sipariş birden fazla sipariş kalemine sahiptir. Bir kahve bir sipariş kalemi içinde bulunabilir; bir sipariş kalemi (özel kalem olduğunda) birden fazla kahveyi de içerebilir. Kahvelerin her birinin ayrıca kendi tanımı ve anlamı olduğu için bu bir kümeleme ilişkisidir; eşkenar dörtgenin içi dolu olsaydı kompozisyon olurdu. Ekrandaki kitap metnine göre ÖzelKalem birçok kahve nesnesinden oluştuğu için içinde kahveleri tutan bir liste yapısına (içerik : List) ihtiyaç duyulmuştur.

Sipariş kalemi standart kalem ya da özel kalem olabilir. Özel kalemin içeriği farklıdır ve fiyat hesabı ayrı yapılır. Bu bir genelleştirmedir.

Arada hoca, sınıf diyagramındaki ilişkilerin nesneye yönelik programlama dersinde UML diyagramları olarak da görüldüğünü, burada bir tekrar yapıldığını belirtti. Ayrıca karar şemaları, karar tabloları ve karar ağaçlarının nesneye yönelik yaklaşımla yapılan uygulamalarda da kullanılabileceğini söyledi: bunlar nesne ya da sınıf kavramından ve yapısal yaklaşımdan bağımsız olarak uygulamanın içindeki karar mekanizmalarını anlatır. Nesneye yönelik analizde bunlara ek olarak sınıf diyagramı, use case diyagramı ve use case belgesi kullanılır.

## 6. Sistem tasarımına giriş

### 6.1 Tanım: analiz ile tasarım farkı

Ekrandaki kitap bölümü sistem tasarımını şöyle tanımlar: belirlenmiş olan bir dizi gereksinimin ana sistem içerisinde işlevsel bir öğe hâline getirilmesi, başka bir deyişle yazılım şekline dönüştürülmesi (ekrandan, 00:55:00). Yani tasarım, gereksinimleri yazılıma aktarılabilecek hâle getirmektir.

Hoca analiz ile tasarım arasındaki farkı sınıfa sordu. Sistem analizinde "ne?" sorusuna cevap verilir: üzerinde çalışılacak, yazılımı hazırlanacak sistem nedir, bu sistemin ihtiyaçları nelerdir? Sistem tasarımında ise gereksinimlerin yazılım ortamına nasıl aktarılacağına karar verilir, yani "nasıl?" sorusuna cevap verilir.

> **Hocanın vurgusu:** Analiz "ne?" sorusuna, tasarım "nasıl?" sorusuna cevap verir.

### 6.2 Ön tasarım ve ayrıntılı tasarım

Sistem tasarımı ön tasarım ve ayrıntılı tasarım olmak üzere iki aşamada gerçekleştirilir. Kitaptaki akış şeması şöyledir (ekrandan, 01:00:00; şemanın üst kısmı karede görünmüyor, hocanın anlatımından tamamlandı):

```text
Sistem gereksinimleri
   |
   v
Veri yapıları, modüllere ayırma, kısıtların tanımı  --> Ön Tasarım Raporu
   |
   v
İnceleme --(Revizyon)--> önceki adıma geri dön
   | Kabul
   v
Modüllerin ayrıntılı tanımı  --> Ön Tasarım + Ayrıntılı Tasarım belgeleri
   |
   v
İnceleme --(Revizyon)--> modüllerin ayrıntılı tanımına geri dön
   | Kabul
   v
Sistem Tasarım Raporları
```

Ön tasarımda veri yapıları, modüllere ayırma ve kısıtların tanımlanması yapılır ve bir ön tasarım raporu hazırlanır. Ön tasarıma genel tasarım da denir. Rapor yeterli olgunlukta değilse incelenir, yeniden düzenlenir ve tasarım raporu ortaya çıkana kadar bu döngü sürer.

Hoca burada iki kavramı sohbet penceresine de yazarak tanıttı:

- SRS (Software Requirements Specification): gereksinim analizi sonucunda elde edilen belge.
- SDS (Software Design Specification): yazılım tasarımı oluşturulduktan sonra elde edilen ayrıntılı belge.

Ön tasarımdan sonra modüllerin ayrıntılı tanımı yapılır ve ön tasarım raporundan ayrıntılı tasarım raporuna geçilir. Ayrıntılı tasarımda yazılımdaki modüller, veri tabanı, işlemler ve ekran düzenleri ayrı ayrı oluşturulur; yani veri tabanı tasarımı, ekran tasarımı, girdi tasarımı ve işlem tasarımı (modüllerin ayrıntılı tanımı) yapılır. Bu da incelenir; kabul edilirse sistem tasarım raporları hazırlanmış olur. Bütün bunlar SDS üzerinde tanımlanır.

Ön tasarımda sistemin belirlenmiş amaç ve hedeflere nasıl ulaşabileceğine ilişkin yapı belirtilir: sistem nasıl bir donanım ortamında ve nasıl bir yapıda geliştirilecek, hangi modüllere ve alt parçalara ayrılacak? Ayrıntılı tasarımda ise modüller tek tek açıklamalı olarak belirtilir; dosyalar, ekran görüntüleri ve raporlar daha ayrıntılı tasarlanır. Ayrıntılı tasarım artık kodlamaya hazır hâle getirilmiştir ve yarı ürünler olarak tanımlanabilir.

## 7. Ön tasarım: altyapı, donanım ve yazılım alımı

### 7.1 Genel tasarımın görevi

Genel (ön) tasarımda sistemin altyapısı belirlenir, sistem mimarisi oluşturulur ve sistem gereksinimleri girdi olarak alınarak analizden tasarıma geçilir. Bütün bilgisayar ortamının tasarımı yapılacağı için bilgi sisteminde kullanılacak altyapı ele alınır: var olan bilgisayar donanımının ne kadarı kullanılacak, yeni ürünler nasıl satın alınacak? Fizibilite çalışmasında belirlenen yapı burada gerçekleştirilir.

Adımlar kitaptaki akış şemasında şöyledir (ekrandan, 01:10:00):

```text
Var olan Bilgisayar Donanım ve Yazılım Envanterini Belirleme
   |
   v
İşyüklerinin Tahmini
   |                       |
   v                       v
Donanımı Değerlendirme   Yazılımı Değerlendirme
   |                       |
   v                       v
Satıcı Firmayı Belirleme
   |
   v
Finansal Satın Alım Türünü Belirleme
```

### 7.2 Envanter belirleme

Envanter, işletmecilikte bir yapının elde bulunanlarının listesidir; örneğin stok için de ürün envanteri çıkarılır. Tasarım aşamasında elde hangi bilgisayarların bulunduğu ve yeni sistemde bunların ne kadarının kullanılabileceği belirlenir. Amaç, sistemi geliştirmek için gereken donanım parçalarının ne kadarının eldekilerle karşılanabileceğini anlamaktır. Kitaba göre sistem analisti var olan sistemin altyapısının durumunu görmek için şunları belirlemelidir (ekrandan, 01:05:00):

1. Teçhizatın modeli ve üreticisi.
2. Teçhizatın durumu (kullanılmıyor, bakıma ihtiyacı var, çalışır durumda vb.).
3. Teçhizatın yaşı.
4. Teçhizatın planlanan yaşı.
5. Teçhizatın işletme içindeki fiziksel yeri.
6. Teçhizattan sorumlu çalışan veya bölüm.
7. Teçhizatın finansal durumu (işletmenin kendi malı, kiralık, leasing yapılmış vb.).

Envanter listesi elde edildikten sonra önerilen sistem için gerekli altyapıyla kıyaslanır ve yeni altyapının sistem ihtiyaçlarını nasıl karşılayacağı planlanır.

### 7.3 İş yükü tahmini ve donanım değerlendirme

İş yükü tahmininde her bilgisayarın hangi işte kullanıldığı, kimin kullandığı ve ne kadar yüklendiği incelenir. Donanım değerlendirmede, önerilen sistemde bir donanımın ne olarak kullanılabileceğine bakılır; kiralamanın mı satın almanın mı uygun olduğuna karar vermek için maliyet karşılaştırması yapılır. Böylece donanımın nerede ve nasıl kullanılacağı belirlenir.

### 7.4 Yazılım değerlendirme ve satıcı seçimi

Yazılım değerlendirmede eldeki paket yazılımlar ve alınacak yazılım için değerlendirme ölçütleri belirlenir: yazılımın gereksinimleri, performans ve verimlilik, kullanım kolaylığı, hangi işleri yerine getireceği, girdi ve çıktı seçenekleri. Değerlendirilen yazılım bir işletim sistemi, bir CASE aracı ya da bir veri tabanı yönetim sistemi olabilir.

Hoca burada CASE aracının ne olduğunu sordu: CASE, Computer Aided Software Engineering (bilgisayar destekli yazılım mühendisliği) demektir; yazılım geliştirme sürecinde yardımcı olan destek araçlarına CASE araçları denir.

Bu ürünlerin hangi satıcı firmalardan alınabileceği araştırılır. Her firma ürün kalitesi, garanti, yazılım desteği, kurulum yapıp yapmadığı, eğitim verip vermediği ve bakım yapıp yapmadığına göre değerlendirilir; buna göre hangi firmadan alınacağına karar verilir.

### 7.5 Alım aşaması

Alım aşaması da tasarım sırasında gerçekleştirilir. Donanım ve yazılım finansal olarak üç yoldan edinilebilir: satın alma, leasing ve kiralama. Hangisi daha uygun gelirse o yol seçilir.

## 8. Yapı diyagramı (structure chart)

### 8.1 DFD'den yapı diyagramına

Yapısal yaklaşımda mimari tasarım yapı diyagramıyla gösterilir. Hoca bir veri akış diyagramını göz önüne getirmeyi önerdi: DFD'de sistem işlemlere ve alt işlemlere ayrılır; yapı diyagramında da ön tasarım sırasında modüller ve modüllerin alt başlıkları belirtilir. Modüller ve alt modüller tanımlanır; aralarında veri girişi ve veri akışının nasıl olacağı, hangi modülün hangi modüle hangi veriyi göndereceği, hangi modülde işlenen verinin yukarıya gönderileceği gösterilir. Birden fazla modülden biri bir if kuralına göre çalıştırılacaksa bunun nasıl olacağı da belirtilir. Örnek olarak bir envanter güncelleme ve raporlama programında envanter güncelleme altında kaç işlem bulunduğu bu şekilde görülebilir.

Yapı diyagramı, sistemin alt modülleri arasındaki ilişki ve etkileşimi bir şema ile açıklar.

> **Hocanın vurgusu:** Tasarımın tek bir çözümü yoktur; yapı diyagramlarının birden fazla doğru çözümü olabilir.

DFD'deki her işlem yapı diyagramında her zaman bir modüle eşit değildir; bazı alt işlemler birleştirilerek tek bir modülde gösterilebilir. Ancak DFD'deki işlemlerin hepsinin yapı diyagramında bir modüle bağlanabilmesi gerekir: "bu işlem şu modülde yapılıyor" denebilmelidir. Hoca, önceki hafta görülen hasta faturalarının belirlenmesi uygulamasının ön tasarımının da bu şekilde bir yapı diyagramıyla gösterilebileceğini söyledi.

### 8.2 Gösterim öğeleri

Ekrandaki "Structure Chart Örneği"nde (ekrandan, 01:15:00) bir ana modül altta üç modüle ayrılır; bu alt modüllerden biri başka bir alt modülü ya da fonksiyonu çağırarak, bir diğeri de başka bir modülü çağırarak işini yapar. <!-- BELİRSİZ: Ekrandaki örneğin modül ve veri adları bulanık olduğu için okunamıyor (01:15:00, 01:20:00). -->

Hocanın anlattığı gösterim öğeleri şunlardır:

- Bağlantılar üzerindeki küçük oklar: içinin boş ya da dolu olmasına göre veri akışı ya da kontrol akışı ayırt edilir. Hangi verinin aktığı veri tanımlamalarında belirtilir.
- Çağrı türü: bir fonksiyonun mu çağrıldığı yoksa bağımsız bir modülün mü çağrıldığı da diyagramda gösterilir.
- Sıralı çalışma: alt modüllerin her ikisi de sırayla işlenecekse soldan sağa doğru işlenir.
- Koşullu çağrı: üst modülden çıkan bağlantının birleşme noktasında bir eşkenar dörtgen varsa, koşula göre ya bir alt modül ya diğeri çağrılır.
- Döngü: bağlantılar bir yarım daire ile birleştirilirse alt modüller bir döngü içinde çalıştırılır.

> **Ek bilgi (derste anlatılmadı):** Yapı diyagramı geleneğinde büyük olasılıkla içi boş daireli küçük ok "veri çifti" (data couple), içi dolu daireli küçük ok "kontrol bayrağı" (control flag) olarak okunur. Veri çifti modüller arasında işlenecek veriyi, kontrol bayrağı ise bir koşulun sonucunu (örneğin "kayıt bulunamadı") taşır.

Hoca yapı diyagramlarıyla ilgili daha fazla ayrıntının sonraki derste verileceğini, ardından nesneye yönelik yaklaşımla tasarıma geçileceğini söyledi.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:00:18; çözümler ekrandan, 00:05:00 ve 00:10:00): Bir üniversitenin ders kayıt sistemi için taslak veri akış diyagramını, 1. düzey veri akış diyagramını ve gerekiyorsa bir işlemin 2. düzey veri akış diyagramını çiziniz. Not girişi isteğe bağlıdır; en basit hâli yeterlidir.

> **Çözüm (derste gösterilen bir öğrenci çözümü):** Taslak diyagramda dış varlıklar Öğrenci, Bölüm ve Öğretim Üyesidir. 1. düzeyde 1.0 Ders Seçimi İnceleme ve Kredi Hesabı, 2.0 Öğrenci Kaydı İşleme, 3.0 Açılacak Dersleri İşleme, 4.0 Sınıf Listesi İşleme işlemleri ile D1 Açık Dersler, D2 Müfredat, D3 Öğrenci Bilgi Deposu kullanılır; akışlar Bölüm 1.2'deki listededir. 2.0 işlemi 2. düzeyde 2.1 (alınan derslerin D3'e kaydı) ve 2.2 (dersi alanlar listesine ekleme ve kontenjan güncelleme, D1'e yazma) olarak açılır. Hoca tek düzeltme olarak öğretim üyesinin sınıf listesini vermediğini, dersi alan öğrencileri alıp not girişi yaptığını belirtti.

**Soru 2** (derste sözlü, 00:10:18): Ders kayıt sisteminin 2. düzey DFD'sindeki iki alt işlem (2.1 ve 2.2) arasında doğrudan bilgi akışı var mı? Kurallara uygun mu?

> **Cevap (derste verildi):** Doğrudan akış yoktur. 2.1 alınan dersleri veri saklama ortamına kaydeder, 2.2 aynı saklama ortamındaki veriyi kullanır. İşlemler depo üzerinden haberleştiği için diyagram kurallara uygundur.

**Soru 3** (derste sözlü, 00:55:29): Sistem analizinde hangi soruya, sistem tasarımında hangi soruya cevap veririz?

> **Cevap (derste verildi):** Analizde "ne?" sorusuna cevap verilir: üzerinde çalışılacak sistem nedir ve ihtiyaçları nelerdir? Tasarımda "nasıl?" sorusuna cevap verilir: bu gereksinimler yazılım ortamına nasıl aktarılacaktır?

**Soru 4** (derste sözlü, 01:07:25): CASE aracı nedir?

> **Cevap (derste verildi):** Computer Aided Software Engineering; yazılım geliştirme sürecinde yardımcı olan destek araçlarıdır.

**Soru 5** (derste sözlü, 01:17:51): Önceki alıştırmada geliştirdiğiniz ayrıntılı veri akış diyagramını bir yapı diyagramına dönüştürünüz.

> **Çözüm (derste verilmedi):** Soru 1'deki öğrenci çözümünden yola çıkan olası bir yapı diyagramı aşağıdadır; tasarımın tek doğru çözümü yoktur. DFD'deki dört işlem birer alt modüle, 2.0'ın alt işlemleri de 2.0 modülünün alt modüllerine bağlanmıştır.
>
> ```text
> Ders Kayıt Sistemi (ana modül)
> |-- Açılacak Dersleri İşle (3.0)
> |     in: açılacak ders bilgileri, müfredat   out: seçilebilir ders listesi
> |-- Ders Seçimini İncele ve Kredi Hesapla (1.0)   [her öğrenci için döngü]
> |     in: seçilmiş dersler, kredi, ders saati ve kontenjan
> |     out: doğrulanmış ders seçimi
> |-- Öğrenci Kaydını İşle (2.0)   [seçim doğrulandıysa: koşullu çağrı]
> |     |-- Alınan Dersleri Kaydet (2.1)
> |     |-- Dersi Alanlar Listesine Ekle ve Kontenjanı Güncelle (2.2)
> |-- Sınıf Listesini İşle (4.0)
>       out: dersi alan öğrenciler, sınıf listesi
> ```

## Dersin Toparlaması

Ders, ders kayıt sistemi alıştırmasının iki farklı çözümü üzerinden DFD kurallarının (varlıktan varlığa ve depodan depoya doğrudan akış olmaması, tekrar çizilen öğelerin köşe çizgisiyle işaretlenmesi) uygulamasıyla başladı. Karar tablosu, karar ağacı ve veri sözlüğü kısaca tekrar edildikten sonra nesneye yönelik analize geçildi: sınıf, çokluk, kümeleme, kompozisyon, genelleştirme ve çok şekillilik kavramları hatırlatıldı; kahve satış sitesi örneğinde kullanım senaryosu diyagramı (include ve extend ilişkileriyle), sipariş verme senaryo belgesi ve kavramsal sınıf diyagramı incelendi. Nesneye yönelik analizin çıktıları sınıf diyagramı, use case diyagramı ve use case belgesidir; karar tabloları ve ağaçları her iki yaklaşımda da kullanılabilir.

Dersin ikinci kısmında sistem tasarımına geçildi. Analiz "ne?", tasarım "nasıl?" sorusunu cevaplar. Tasarım ön tasarım ve ayrıntılı tasarım aşamalarından oluşur; analizin belgesi SRS, tasarımın belgesi SDS'dir. Ön tasarımda envanter belirleme, iş yükü tahmini, donanım ve yazılım değerlendirme, satıcı seçimi ve finansal edinme türünün (satın alma, leasing, kiralama) belirlenmesi yapılır; mimari ise yapısal yaklaşımda yapı diyagramıyla gösterilir. Sonraki derste yapı diyagramlarının ayrıntılarına, ardından nesneye yönelik tasarıma geçilecektir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
