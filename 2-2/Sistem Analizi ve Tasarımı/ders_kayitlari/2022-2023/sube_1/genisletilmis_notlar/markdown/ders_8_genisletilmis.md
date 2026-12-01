# Ders 8 Genişletilmiş Notu: Yapı Diyagramı, Ardışıl Diyagram ve Girdi, Çıktı, Veri Saklama, Ara Birim Tasarımı

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Tasarım ile kodun uyumu
- 2. Yapı diyagramı: tanım ve elemanlar
- 3. Yapı diyagramında döngü ve durum kontrolü
- 4. Örnek senaryo: ödeme hesaplama
- 5. Yapı diyagramının çizimi ve CASE araçları
- 6. Ardışıl diyagram tekrarı
- 7. Dersin konu akışının tekrarı: genel ve ayrıntılı tasarım
- 8. Çıktı tasarımı
- 9. Girdi tasarımı ve girdinin kodlanması
- 10. Veri saklama ortamı tasarımı
- 11. Kullanıcı ara birimi tasarımı
- Örnek Sorular

## 1. Tasarım ile Kodun Uyumu

Ders, dönem projesindeki bir maddeyle ilgili soruyla başlıyor: tasarım diyagramlarıyla kodun uygunluğu nasıl sağlanacak ve gösterilecek? Hocanın cevabı tasarım ve kodlama arasındaki izlenebilirliği (traceability) anlatıyor.

Genel tasarımda seçilen yaklaşıma göre iki diyagramdan biri çizilir: klasik (yapısal) yaklaşımda yapı diyagramı, nesneye yönelik yaklaşımda ardışıl (sequence) diyagram. Herkes bütün diyagramları çizmez; seçilen yaklaşımın diyagramı çizilir. Bu diyagram ile yazılan kod birbiriyle uyumlu olmalıdır. Örneğin ardışıl diyagramda nesnelerin sisteme giriş sırası bir şekilde çizilmişken kodun akışı başka türlü ilerliyorsa bu uyumsuzluktur.

İki yön düşünülebilir: çizdiğini kodlamak ya da kodladığına uygun çizmek. Hoca ikincisinin doğru olmadığını vurguluyor: tasarım nasıl yapıldıysa kod ona uygun yazılmalıdır. Yapı diyagramında modül hiyerarşisi nasıl ilerliyorsa, ardışıl diyagramda nesneler sisteme hangi sırayla giriyorsa kod da aynı biçimde ilerlemelidir.

> **Hocanın vurgusu:** "Şekil olsun diye" bir diyagram çizip sonra kodu bildiğiniz gibi yazmayın; kod tasarımı izlemelidir.

Aynı konuda dersin sonunda bir soru daha geliyor: daha önce benzer bir konuda yazılmış hazır bir kodun üzerine geliştirme yapılabilir mi? Hoca, önceki bilgi birikiminin işe yarayacağını ama var olan koda tasarımı uydurmaya çalışmanın işi zorlaştıracağını söylüyor. Önerisi, kodun ekibin tasarımına göre yeniden yazılmasıdır; aksi hâlde tasarım koda uydurulmaya çalışılır ve ekip çalışması içinden çıkılmaz hâle gelir.

## 2. Yapı Diyagramı: Tanım ve Elemanlar

Hoca, kitaptaki şekillerde veri akışı, döngüler ve kontrol yapısının yeterince belirgin olmadığını, bu yüzden geçen hafta anlattığı mimari tasarımı dersin ardışıl diyagram ve yapı diyagramı uygulama föyü üzerinden netleştirmek istediğini söylüyor. Föy, daha önce dersin laboratuvar uygulamaları için hazırlanmıştır. İçindekiler şöyledir (ekrandan, 00:15:00):

- Ardışıl Diyagram Nedir ve Neden Kullanılır
  - Ardışıl Diyagram Elemanları
  - MS Visio ile Ardışıl Diyagram Çizimi
  - Violet UML ile Ardışıl Diyagram Çizimi
- Yapı Diyagram Nedir ve Neden Kullanılır
  - Yapı Diyagram Elemanları
  - MS Visio ile Yapı Diyagram Çizimi

Klasik yaklaşımla çalışıldığında yapı diyagramları genel tasarım sırasında oluşturulduğu için ardışıl diyagramdan önce yapı diyagramı ele alınıyor.

### 2.1 Tanım

Föydeki tanım (ekrandan, 00:20:00): yapı diyagramı, sistemdeki (yazılımdaki) yönetilebilir seviyedeki her bir parçanın (modülün) fonksiyonunu görüntülemek için kullanılan diyagramdır. Modüllerin her biri belirli bir görevi (fonksiyonu) gerçekleştirir. Yapısal programlamada (structured programming) kullanılan bu diyagramlar program modüllerini bir ağaç yapısı şeklinde gösterir. Her modül bir dikdörtgenle gösterilir ve modülün adı dikdörtgenin içine yazılır. Ağaç yapısı modüller arası ilişkileri ve akışı gösterir.

Hoca bunu genel tasarımın hedefleriyle bağlıyor. Genel tasarımın iki temel hedefi vardır:

- Bilgi sisteminin donanım altyapısının hazırlanması, siparişinin verilmesi ve kurulumu.
- Yazılımın yapısının, yani modül hiyerarşisinin belirlenmesi: hangi modüller, hangi hiyerarşide, hangi işleri gerçekleştirecek. Yapısal programlama kullanılıyorsa bu modüllerin ağaç yapısında nasıl dizileceği burada açıklanır.

### 2.2 Modül ve kontrol modülü

Şekil 10'da yapı diyagramında modül kontrolü gösterilir (ekrandan, 00:20:00):

```text
              [Module 1]            (kontrol modülü)
             /     |     \
   [Module 1.1] [Module 1.2] ||Module 1.3||   (|| ||: kütüphane modülü)
```

"Module 1" alt modüllere ulaştığı için kontrol modülüdür (control module). Alt modüller Module 1'in kontrolü çerçevesinde soldan sağa sırayla çalışır: önce 1.1, sonra 1.2, sonra 1.3. Module 1.1 ve 1.2 bu sistem için hazırlanmış modüllerdir. "Module 1.3"ün kenarlarında iki dikey çizgi vardır; bu, kütüphane modülüdür (library module). Kütüphane modülü birden fazla yerden ve farklı kontrol modülleriyle ilişkili olabilen, genel amaçlı olarak hazırlanmış, platform aynı olmak koşuluyla farklı yazılımlarda kullanılabilen bir modüldür.

### 2.3 Veri ve kontrol akışı

Yapı diyagramı biraz daha ayrıntılandırılırsa modüller arasındaki veri akışı da gösterilir. Bir modülden diğerine ya veri akışı ya da kontrol akışı olur. Föydeki tanım: Şekil 11'deki içi boş oklar veri akışını gösterir; okun yönü aynı zamanda akışın yönüdür. İçi dolu oklar ise kontrol akışıdır ve işlemin tamamlandığını ve/veya işlem onayını gösterir (ekrandan, 00:20:00).

Şekil 11'deki örnek müşteri verisinin bakımıdır:

| Üst modül | Alt modül | Aşağı giden | Yukarı dönen |
|---|---|---|---|
| Maintain Customer Data | Check Customer Status | Customer Number (veri) | Customer Status (veri) |
| Maintain Customer Data | Update Customer File | Customer Charges (veri) | Account Overdue (kontrol, dolu uçlu ok) |

Yani müşteri bilgisi alt modüle gönderiliyor, orada işlenip sonuç ana modüle geri gönderiliyor. Müşteri verisinin bakımı, müşteri durumunun kontrol edilmesi ve müşteri dosyasının güncellenmesi alt işlemleriyle gerçekleşir.

## 3. Yapı Diyagramında Döngü ve Durum Kontrolü

Föye göre yapı diyagramında durum kontrolü elmas şeklinde, döngü ise kavisli ok şeklinde gösterilir (ekrandan, 00:20:00). Daha önce modüllerin soldan sağa sırayla çalıştırıldığını söylemiştik; ama tanım gereği bazı modüller sürekli tekrarlanacaksa bunlar bir döngü içinde gösterilir, bazıları da bir karar sonucunda seçilir.

### 3.1 Döngü: öğrenci not raporu

Hocanın gösterdiği şekilde (Şekil 12'nin sağ yanı) öğrenci not raporlarının oluşturulması anlatılıyor (ekrandan, 00:25:00). Bir modülde her öğrencinin notu alınır, bir diğerinde genel ortalama hesaplanır, en son rapor oluşturulur. Not alma ve ortalama hesaplama modülleri bir döngü içinde çalışır: dosyanın sonuna erişilene kadar her kayıttan bir not okunur.

```text
Not raporu oluştur (ana modül)
  (döngü: dosya sonuna kadar)
    -> Get Student Grades   : Student Number aşağı, Grades yukarı, End of File yukarı
    -> Ortalamaya ekle / ortalama not hesapla
  -> Not raporu / derece raporu oluştur
```

Ana modülden öğrenci numarası gönderilir, not geri gelir, ortalamaya eklenir; böylece öğrencinin genel (mezuniyet ya da o sınıfa kadarki) not ortalaması hesaplanır. Döngüden çıkan sonuçlara göre not raporu ve derece raporu oluşturulur. <!-- BELİRSİZ: döngü şeklinin yalnız "Get Student Grades" kutusu ve Grades, Student Number, End of File okları karede okunuyor; diğer kutuların adları görünmüyor. -->

Buradaki ana fikir şudur: soldan başlayarak sağa doğru bütün modüller yalnızca ardışık olarak çalıştırılmaz; aynı zamanda bir döngü içinde de gösterilebilirler.

### 3.2 Durum kontrolü: envanter parçalarını sıralama

Şekil 12'nin sol yanında durum kontrolü gösterilir (ekrandan, 00:25:00):

```text
            [Sort Inventory Parts]
                     <>            (elmas: durum kontrolü)
          /          |          \
[Sort By Part Name] [Sort By Part Number] [Sort By Inventory Value]
```

Bir sorgu ya da mantıksal ifade sonucunda bir değerlendirme yapılır: envanter parçaları isme göre mi, parça numarasına göre mi, yoksa envanter değerine göre mi (örneğin azdan çoğa) sıralanacak? Burada bir if sorusu vardır ve farklı seçenekler ayrı alt modüllerle gösterilir. Föydeki açıklamaya göre durum kontrolü, kontrol modülünün alt modüllerinin seçenekleri olduğunu gösterir.

### 3.3 Özet: yapı diyagramındaki üç temel yapı

Hoca bu bölümü şöyle bağlıyor:

- Veri ve kontrol akışı: hiyerarşik olarak modülden modüle aktarılan veri ve kontrol.
- Modüllerin çağrılması: alt modüllerin soldan sağa işletilmesi.
- Nasıl çağrıldıkları: modüller bir döngü içinde çağrılabilir ya da bir karşılaştırma işleminin, hangi modülün çalışacağını belirleyen mantıksal bir değer üretmesiyle seçilebilir.

## 4. Örnek Senaryo: Ödeme Hesaplama

Föydeki "Örnek Senaryo 1" bir bordro, yani çalışan ücretinin (ödemesinin) hesaplanmasıdır (ekrandan, 00:30:00). Şekil 13'te "Ödeme Hesapla" kontrol modülünün altında 4 farklı modül bulunur:

| Alt modül | Aşağı giden veri | Yukarı dönen veri |
|---|---|---|
| Ana Ödeme Hesapla | Çalışma saati, İş tipi | Ana ödeme |
| Fazla Mesai Ücreti Hesapla | Çalışma saati | Ek ödeme |
| Vergi Hesapla | İş tipi | Vergi tutarı |
| Dördüncü (kesinti) modülü | Kesinti bilgisi | Kesinti tutarı |

<!-- BELİRSİZ: dördüncü modülün kutusu ve okların yönü karede kesik; "Kesinti tutarı" ve "Kesinti bilgisi" etiketleri okunuyor, modülün tam adı okunmuyor. -->

Anlatıma göre akış şöyle ilerler: önce çalışma saati ve çalışma (işçi) tipi alınıp ana ödeme hesaplanır. Ardından fazla mesai yapıldıysa çalışma saatiyle ek ödeme hesaplanır. Bu değerler "Ödeme Hesapla" modülüne gönderilir ve toplam ödeme (ana ödeme ile fazla mesai ödemesi) bulunur. Sonra kontrol modülü çalışan tipini belirterek vergi tutarını hesaplatır.

Föydeki açıklama bu şekli programlamaya bağlar: "Ödeme Hesapla" ana modülü alt modülleri kullanarak işlevsellik kazanır. Modüllerin aldıkları veriler fonksiyonlardaki parametrelere, ürettikleri veriler dönüş değerine (return value) denk gelir. Senaryodaki 4 modül birbirinden bağımsız olarak belirtilmiştir. Yapı diyagramında akış aynı seviyedeki alt programlar için soldan sağa doğrudur, ama alt programlar birbirinden bağımsız olabilir (ekrandan, 00:30:00).

Hoca bunu bir ayrıntıyla açıyor: örneğin "Ana Ödeme Hesapla"nın kendi alt modülü varsa, akış sağa geçmeden önce aşağı iner, o alt işlemleri (alt modülleri) çalıştırır, sonra sağa doğru devam ederek diğer hesapları yapar.

> **Ek bilgi (derste anlatılmadı):** Bu gezinme sırası, ağacın derinlik öncelikli (depth-first) ve soldan sağa dolaşılmasına karşılık gelir. Yapısal bir programda kontrol modülü, alt modülleri sırayla çağıran bir fonksiyondur; her çağrı kendi alt çağrılarını tamamlamadan geri dönmez.

## 5. Yapı Diyagramının Çizimi ve CASE Araçları

Föyde yapı diyagramının MS Visio 2016 ile çizimi adım adım verilir (ekrandan, 00:35:00). Kullanıcı sırasıyla New, Software seçerek yazılım alanındaki diyagramları görür, Program Structure ile yapı diyagramını seçer ve Create adımıyla yeni bir yapı diyagramı oluşturur. Şekil 18'de Visio'daki yapı diyagramı kontrolleri şöyle özetlenir:

| Visio şekli | Anlamı |
|---|---|
| Function/subroutine | Kontrol modülü |
| Function w/ invocation | Alt modül |
| Invocation | Bağlantılar |
| Data flow | Veri akışı |
| Flag flow | Kontrol akışı |
| Flowchart Shapes | Döngü ve diğer kontroller |
| Conditional Invocation | Durum kontrolü |

Yapı diyagramından taslak koda dönüşüm de yapılabilir: bir yapı diyagramı verilip CASE araçları aracılığıyla taslak kaynak kod oluşturulması istenebilir. Bunun için diyagramda hangi fonksiyonun çalışacağı, hangi verinin gönderileceği, hangi parametrelerin toplanacağı belirtilir.

Günümüzde daha çok nesneye yönelik yazılım geliştirme tekniği kullanıldığı için bununla ilgili CASE araçları çok fazladır; ardışıl diyagram dahil bütün UML diyagramlarını çizmeye yardımcı olan açık kaynaklı araçlar vardır. Önerilen araçlardan biri Violet'tır, ama başka bir yazılım da kullanılabilir.

Hoca Visio ile Violet arasındaki farkı şöyle açıklıyor: Visio yalnızca standart bir çizim ortamı sağlar, güçlü bir CASE tarafı yoktur; yazılım geliştirmede yönlendirme ve denetim yapmaz, yalnız standart sembolleri doğru kullanmaya yardımcı olur. Violet gibi araçlar ise denetim de sağlayabilir.

## 6. Ardışıl Diyagram Tekrarı

Ardışıl diyagramlar etkileşim diyagramlarıdır. Etkileşime katılan paydaşlar, nesneler ve varlıklar en üstte sıralanır; bunlar sınıflardan oluşturulan nesnelerdir.

- **Yaşam çizgisi:** her nesnenin altındaki dikey çizgidir. Bu sütunların uzunluğunun önemli olup olmadığı sık sorulur; yaşam çizgisi, o işi gerçekleştirirken hangi nesnenin (hangi sınıf ya da objenin) o anda etkin olduğunu gösterir.
- **Mesaj:** nesneler arasındaki iletişimi gösterir; işlemin hangi mesajla başladığı ve hangi nesneden hangi nesneye gittiği bir okla belirtilir. Föyde Şekil 2'de farklı mesaj tipleri verilir: mesaj, öz mesaj (self message) ve dönüş mesajı (ekrandan, 00:40:00).

### 6.1 Örnek senaryo: otobüs bileti rezervasyonu

Föydeki senaryo (ekrandan, 00:40:00): bir yolcunun yolculuk etmek istediği seferi, o sefere ait otobüsü ve otobüsteki koltuğu seçmesini sağlayan ve bilgileri rezervasyon bilgisi olarak kaydeden bir sistem tasarlanmak isteniyor. Senaryonun ana akışı:

- 1. Yolcu seyahat bilgilerini girer ve bu bilgilere ait otobüs seferleri sistem tarafından gösterilir.
- 2. Yolcu bir otobüs seçer.
- 3. Yolcu seçilen otobüste bir koltuk seçer ve sistem koltuğun uygunluğunu kontrol eder.
- 4. Yolcu seçimlerini yaptıktan sonra rezervasyon bilgilerini girer ve sistem kaydı gerçekleşir.

Şekil 3'te ilk adımın ardışıl diyagramı vardır. Nesneler Yolcu, Rezervasyon Ekranı ve Planlama Kontrolü'dür. Mesajlar karede şöyle okunuyor:

| Sıra | Gönderen → Alan | Mesaj | Tür |
|---|---|---|---|
| 1 | Yolcu → Rezervasyon Ekranı | seferBilgileriGir(parametre) | mesaj |
| 2 | Rezervasyon Ekranı → Planlama Kontrolü | seferBilgileriniAl(parametre) | mesaj |
| 3 | Planlama Kontrolü → Rezervasyon Ekranı | seferBilgileri | dönüş mesajı (kesikli ok) |
| 4 | Rezervasyon Ekranı → Rezervasyon Ekranı | gosterSeferBilgileri(seferBilgileri) | öz mesaj |

<!-- BELİRSİZ: mesaj adları karede küçük yazılmış; yazımları yaklaşık okunuyor. -->

Hoca akışı şöyle anlatıyor: rezervasyon nesnesi sisteme bir mesajla girer, kendi işlemini gerçekleştirir, planlama tarafına gider ve farklı bir mesajla geri döner. Föyde bu diyagram rezervasyon ve planlama yönetim ekranlarıyla rezervasyonun tamamını içerecek biçimde genişletilir. Ayrıca MS Visio'da yeni bir UML sequence diyagramının oluşturulması ve Violet ile çizimi de föyde gösterilir.

## 7. Dersin Konu Akışının Tekrarı: Genel ve Ayrıntılı Tasarım

Ardından hoca ders planı üzerinden şimdiye kadar görülenleri tekrar ediyor (ekrandan, 00:45:00 ve 01:05:00):

- Giriş, genel bilgiler, sistem tanımı.
- Sistem tipleri, tarafları, sistem geliştirme süreci (şelale); sistem analistinin görev ve yetenekleri.
- Ön inceleme, fizibilite çalışmaları, zaman fizibilitesi. Zaman fizibilitesi aslında projenin planlanması aşamasındaki işlerdir; bu çerçevede Gantt diyagramı görüldü.
- Sistem analizi: veri toplama, iş analizi, kullanım senaryoları; veri modelleme, fonksiyonel çözümleme; nesneye yönelik çözümleme.
- Sistem tasarımı: mimari tasarım (yapı diyagramı, ardışıl diyagram); girdi, çıktı, veri yapısı ve ara birim tasarımları.
- Sonraki konular: veri tabanı tasarımı; kodlama, test süreçleri, yeni sisteme geçiş, bakım ve destek süreçleri; örnek vaka çalışması.

Geçen hafta hiyerarşik girdi-işlem-çıktı (HIPO) diyagramı görülüp ayrıntılı tasarıma geçilmişti. Tasarım ikiye ayrılır:

- **Genel tasarım:** donanım altyapısı oluşturulur ve sistemin genel olarak hangi modüllerden oluştuğunu gösteren yapılar kullanılır. Nesneye yönelik yaklaşımda bu ardışıl diyagramla, klasik (yapısal) yaklaşımda yapı diyagramıyla gösterilir; yapı diyagramı bir modül haritası gibidir. Mimari tasarım genel tasarımın başlıklarından biridir.
- **Ayrıntılı tasarım:** girdi, çıktı, saklama ortamları, program tasarımı ve ara birim tasarımı.

Kaynak olarak hocanın gösterdiği ders kitabının ilgili bölümü (8.2 ve devamı) ekranda açılıyor.

## 8. Çıktı Tasarımı

Çıktı tasarımı, bilgi sisteminin kullanıcılara verdiği bilginin tasarımıdır. Sistem analistleri en faydalı çıktıyı elde etmek için kullanıcılarla etkileşimli çalışır. Çıktının nasıl olması gerektiği şöyle sıralanıyor:

- Belirlenen amaca hizmet etmesi (amaca uygunluk).
- Kullanıcı için anlamlı olması.
- Uygun miktarda (sayıda) olması.
- Hangi kullanıcılara dağıtılacağının belirlenmesi (uygun dağıtım).
- Zamanının belirlenmesi ve zamanında temin edilmesi (günlük mü, aylık mı).
- Doğru çıktı yönteminin ve ortamının seçilmesi.

Çıktılar kullanıcıyı etkileyecek, yönlendirecek biçimde düzenlenir: bilgiler alfabetik, kronolojik ya da maliyete göre sıralanabilir, kabul edilebilir sınırlar gösterilebilir. Grafikle gösterilecekse grafiğin tipi, rengi ve ölçeği ayarlanmalıdır. Hocanın örneği: işletmecilikte stok bilgileri gösterilirken minimum stok seviyesine yaklaşmış malzemeler kırmızıyla gösterilebilir; pasta grafikte bütçe kalemleri farklı renklerle ayrılabilir. Yönetim bilişim sistemlerinde ve karar destek sistemlerinde ekran çıktılarının kullanıcıyı etkileyecek şekilde yönlendirilmesi önem kazanır (ekrandan, 00:50:00).

## 9. Girdi Tasarımı ve Girdinin Kodlanması

### 9.1 GIGO ve girdinin özellikleri

Kitaptaki tanım (ekrandan, 00:50:00): girilen verinin kalitesi, çıktı olarak elde edilen bilginin kalitesini belirler. Bilgi işlemede "hatalı veri girerseniz hatalı çıktı alırsınız" (Garbage In Garbage Out, GIGO) kuralı geçerlidir. Bu yüzden kullanıcının hatalı giriş yapmasını engelleyecek ekran yapıları oluşturulmalıdır. İyi tasarlanan girdiler şu amaçları sağlamalıdır:

| Özellik | Açıklama (kitaptan) |
|---|---|
| Etkinlik | Form ve ekran görüntülerinin yönetim bilgi sisteminde belli bir amacının olması |
| Doğruluk | Sistem analizinde tanımlanan tüm işlemleri yerine getirmesi |
| Kullanım kolaylığı | Bilgi girişinin kullanıcıların fazla zamanını almaması ve ergonomik olması |
| Uyumluluk | Bir formdan diğerine ya da ekran görüntüsüne geçişte düzenin değişmemesi |
| Basitlik | Gereksiz ayrıntıya yer verilmemesi ve karmaşık olmaması |
| Çekicilik | Ekran ve form yapılarının güzel görünmesi |

### 9.2 Girdinin kodlanması

Hoca öğrencilere girdinin kodlanmasının ne olduğunu soruyor; cevap gelmeyince kendisi açıklıyor (Örnek Sorular'a bakın). Buradaki kodlama program kodu değildir. Bir ekrandan bilginin hızlı ama doğru girilmesi istendiğinde sayısal olmayan bir bilgi sayısala dönüştürülerek girilir. Örnek: eğitim durumu alanında 1 ilkokulu, 2 ortaokulu, 3 liseyi, 4 üniversiteyi gösterir. Bu bir kodlama sistemidir ve analiz sırasında müşteriyle birlikte kararlaştırılır. Amaç, bilgileri bilgisayar ortamında daha rahat tutmak, sınıflamayı ve kullanmayı kolaylaştırmaktır.

İyi bir kodlama sisteminin özellikleri:

- Mümkün olduğunca kısa olmalı.
- Rahat okunur olmalı.
- Kolay değişmeyecek biçimde olmalı; yani müşteriyle baştan karar verilmiş olmalı.
- Tekrarlanmamalı; her sınıf için tekil olmalı.
- Sonradan eklemeler için arada boşluklar bırakılmalı, araya eleman eklenmesine izin verilmeli.
- Anlam taşıyabilmeli.

Hocanın en iyi örneklerden biri olarak verdiği örnek hastalık kodlama sistemidir: her hastane bilgi sisteminde kişinin hastalığı girilir ve hangi kodun neyi gösterdiği standart olmalıdır. Hoca, en iyi kodlama sisteminin nasıl olacağını inceleyen sınıflama sistemlerinin ayrı bir bilim dalı konusu olduğunu ekliyor.

> **Ek bilgi (derste anlatılmadı):** Hastalık kodlamada uluslararası standart olarak büyük olasılıkla Dünya Sağlık Örgütü'nün ICD (International Classification of Diseases) sınıflaması kullanılır. Bu tür hiyerarşik kodlarda üst düzey harf ya da rakam grubu ana sınıfı, sonraki haneler alt sınıfları gösterir; bu da araya yeni kod eklemeye yer bırakır.

### 9.3 Formlar ve ekran tasarımı

Bazen bilgiler önce kâğıt formlara doldurulur, sonra bilgisayara aktarılır. Bu durumda ekran yapısıyla formlar arasında ilişki olmalı, kolay doldurulması için birbiriyle uyumlu olmalıdır. Ekran tasarımında şunlar önem kazanır (ekrandan, 00:55:00):

- Gereksiz bilgi bulunmaması, pencereler içinde girilecek bilgilerle ilgili açıklamalar olması gibi **kolay kullanım ve basitlik**.
- Bilgi toplama formları ve diğer ekran görünümleri ile **uyumluluk**.
- Ekrandan ekrana geçme ve başlık kolonunu sabit tutarak diğer kolonları kaydırma şeklinde **hareket kolaylığı**; ekrandaki bilgi doldurma sırasıyla imlecin (cursor) hareketi arasında bir düzen olmalıdır.
- Tüm ekranların belli bir düzene uygun hazırlanması ve imleç yapısı, font tipinin seçimi ile **çekici ekran tasarımı**; özellikle gözü yormaması.

Kolay okunan renk çiftleri olarak sarı üzerine siyah, beyaz üzerine yeşil ve mavi üzerine beyaz sayılıyor; bazı renk kullanımlarının ise gözü çok yorduğu belirtiliyor. Girdi tasarımında etkin kodlama, verimli veri girişi ve doğruluğa (validation, verification) önem verilmelidir.

## 10. Veri Saklama Ortamı Tasarımı

Dosyalarda, veri tabanı yapısında, yani veriyi saklanan ortamlarda nasıl bir tasarım beklenir? Verinin kullanıcının istediği anda kullanılabilmesi (kolay ve hızlı erişim), doğru ve uyumlu olması, yani bir güncelleme yapıldığında bunun doğru yapılması beklenir. Dosya kullanılsa da beklentiler aynıdır. Özetle bir veri saklama ortamından beklenenler:

- Veri bütünlüğü: yapılan güncellemelerin ve bilgi girişlerinin birbiriyle tutarlı olması.
- Kullanışlı ve etkin veri.
- Çabuk erişilebilen veri (hızlı erişim).
- Etkin güncelleme.
- Bilgiyi geri çağırmanın hızlı olması ve anlamlı bilgi alma.

Veri saklama ortamı bunları sağlayacak biçimde tasarlanmalıdır. Veri tabanı tasarımı ayrı bir konu olarak daha sonra ele alınacaktır.

## 11. Kullanıcı Ara Birimi Tasarımı

Kullanıcı ara birimi genellikle bir ekran formudur. Kullanıcıya şunları sağlar:

- Bilgisayarın girdiyi kabul edip etmediğini bildiren mesajlar.
- Girilenin doğru formda olup olmadığını gösterme.
- İşlemde beklemek gerektiğini ya da işlemin tamamlandığını bildiren cevap ara birimleri.
- Girdi ve çıktı yapılarının açıklamaları.

Ara birimler etkin, verimli, kullanıcıların görüşlerini yansıtan ve ergonomik olmalıdır. Genellikle önce bir prototip hazırlanır ve kullanıcıyla birlikte incelenerek karar verilir.

Kitapta ara birimlerin mühendislik modeli ve kullanıcı görev modeli olmak üzere iki farklı modele göre tasarlandığı da yazılıdır (ekrandan, 01:00:00). Mühendislik modeli, sistemi tanıyan kişilerin sistemin tüm işlevlerine ulaşabilmesi ve tam denetim altında tutabilmesi için kullanılır. Kullanıcı görev modeli ise kullanıcının gerçekleştirmesi gereken işlevler için kısa yollar, yönlendirmeler ve yardım menüleriyle kolay erişim sağlayan, hata yapmayı önleyen ve hızlı öğrenilen ara birimler geliştirmek için kullanılır; bu ara birimleri geliştirmek daha karmaşıktır.

### 11.1 Ara birimlerde oluşan problemler

Kitaptaki listeye göre (ekrandan, 01:00:00):

- Bilginin düzensiz görünümde yığınlar şeklinde olması. Hangi ekrandan hangi ekrana geçileceği bir şema ile belirlenmeli ve görünüm tutarlılığına dikkat edilmelidir.
- Kullanıcının yürütmesi gereken çeşitli görevler arasındaki geçişin uyumlu olmaması. Örneğin bir muhasebe kaydının girilmesi ile bir muhasebe çıktısının alınması ekranları birbirine uyumlu olmalıdır.
- Ekran üzerindeki komutlarda kullanılan terminolojinin karmaşık olması; komutlarda terminoloji karışıklığı ve farklılığı olmamalıdır.
- Sistem tarafından verilen hata mesajlarının açıklayıcı olmaması.
- El kitaplarının anlaşılmaz derecede karmaşık olması; menülerin de karmaşık olmaması gerekir.

Nesneye yönelik yaklaşımın bu konudaki kavramları daha önceki derslerde ele alınmıştı. Böylece ara sınava kadar görülmesi gereken konular tamamlanmış oluyor: mimari tasarımdaki eksik nokta (yapı diyagramının veri akışı, döngü ve kontrol yapıları) tamamlandı; ayrıntılı tasarımdan girdi, çıktı, veri yapısı ve ara birim tasarımları görüldü. Veri tabanı tasarımı daha sonra ele alınacak.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:50:31): Girdi tasarımında "kodlama" ne demektir? (Program kodu kastedilmiyor.)

> **Çözüm (derste verildi):** Girdinin kodlanması, sayısal olmayan bir bilginin önceden kararlaştırılmış sayısal (ya da kısa) kodlarla girilmesidir. Örneğin eğitim durumu için 1 ilkokul, 2 ortaokul, 3 lise, 4 üniversite. Amaç bilgiyi hızlı ve doğru girmek, bilgisayarda rahat tutmak ve sınıflamayı kolaylaştırmaktır. Kodlar müşteriyle baştan kararlaştırılır; kısa, okunur, kolay değişmeyen, her sınıf için tekil olmalı ve ekleme için aralarında boşluk bırakılmalıdır. Örnek: hastalık kodlama sistemleri.

**Soru 2** (derste sözlü, 00:07:19): Bir projede "kodun tasarım diyagramlarına ve belgelere uygunluğu sağlanmalı ve gösterilmelidir" maddesi ne anlama gelir, nasıl sağlanır?

> **Çözüm (derste verildi):** Seçilen yaklaşıma göre çizilen yapı diyagramı (yapısal) ya da ardışıl diyagram (nesneye yönelik) ile kod birbiriyle uyumlu olmalıdır. Yapı diyagramındaki modül hiyerarşisi ya da ardışıl diyagramdaki nesnelerin sisteme giriş ve mesajlaşma sırası kodda aynı biçimde izlenebilmelidir. Doğru yön tasarıma uygun kod yazmaktır; koddan sonra koda uyan diyagram çizmek doğru değildir.

**Soru 3** (ekrandan, 00:20:00): Yapı diyagramında içi boş uçlu ok, içi dolu uçlu ok, elmas ve kavisli ok neyi gösterir?

> **Çözüm (derste verildi):** İçi boş uçlu ok veri akışını, içi dolu uçlu ok kontrol akışını (işlemin tamamlandığını ya da onayını) gösterir; okun yönü akışın yönüdür. Elmas durum (karar) kontrolünü, kavisli ok döngüyü gösterir. Kenarlarında iki dikey çizgi olan modül kutusu kütüphane modülüdür.

## Dersin Toparlaması

Bu derste önce mimari tasarımın eksik kalan yanı tamamlandı: yapı diyagramında modül hiyerarşisi, kontrol ve kütüphane modülleri, veri ve kontrol akışı okları, döngü ve durum kontrolü envanter sıralama, öğrenci not raporu ve ödeme hesaplama örnekleriyle netleştirildi; modüllerin aldığı ve ürettiği verilerin fonksiyon parametreleri ve dönüş değerleriyle ilişkisi kuruldu. Visio ve Violet gibi araçlarla çizim, CASE araçlarıyla taslak kod üretimi ve ardışıl diyagramın elemanları (nesneler, yaşam çizgisi, mesaj, öz mesaj, dönüş mesajı) otobüs rezervasyonu senaryosu üzerinden tekrar edildi. Tasarım ile kod arasındaki izlenebilirliğin önemi vurgulandı.

İkinci bölümde ayrıntılı tasarımın girdi, çıktı, veri saklama ve ara birim başlıkları ele alındı: çıktının amaca uygun, anlamlı ve zamanında olması; girdinin GIGO ilkesine göre hatayı önleyecek biçimde tasarlanması ve kodlanması; ekran tasarımında kolay kullanım, uyumluluk, hareket kolaylığı ve çekicilik; veri saklama ortamında bütünlük, hızlı erişim ve etkin güncelleme; ara birimlerde prototiple kullanıcı katılımı ve tutarlı görünüm. Bir sonraki akademik konu veri tabanı tasarımıdır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
