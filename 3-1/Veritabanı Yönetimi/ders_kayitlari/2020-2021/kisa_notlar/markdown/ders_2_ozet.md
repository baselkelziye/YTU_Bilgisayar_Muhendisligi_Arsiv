# Ders 2 Çalışma Özeti: VTYS Mimarisi, Veri Modelleri ve Varlık-Bağıntı Modeline Giriş

## Genel Konular

- VTYS'nin tanımı ve sistemin karmaşıklığı
  - VTYS, veri tabanıyla ilgili işletimsel gereksinimleri karşılayan sistem seviyesinde, karmaşık ve merkezi bir yazılımdır (ekrandan, 00:10:00).
  - Çok sayıda kullanıcıya eşzamanlı ve güvenli hizmet verir; veriyi güvenilirliği en düşük, mekanik bir ortam olan diskte saklar.
  - Bütün işlemler veriyi diskten ana belleğe getirip orada yapar; bu, tutarsız kopyalar oluşturabildiği için karmaşıklığın en önemli kaynağıdır.
  - Bu yüzden VTYS'ler genelde sistem programlama dilleriyle (çoğunlukla C) yazılır.
- Genel VT/VTYS yapısı: dört dosya tipi
  - Veri dosyaları: veri, sisteme özgü, sıkıştırılmış biçimde saklanır; açılıp okunacak düz bir metin dosyası değildir.
  - İndeks dosyaları: hızlı erişim sağlayan küçük veri yapılarıdır; verinin özetini (kopyasını) tutar.
  - Log dosyaları: öncelikle verinin doğruluğu ve kurtarılması içindir; güvenlik/anomali tespiti ikinci sıradadır.
  - Veri sözlüğü (metadata, katalog): şema bilgisi, dosya büyüklükleri, değer dağılımı gibi istatistikler; sorgu optimizasyonu bunları kullanır.
- Temel terimler
  - Uygulama programı: VT'ye dışarıdan erişen program (C++, Java, Python ya da VTYS'nin kendi ortamı, ör. stored procedure).
  - Sorgu: veriyi silmeden okuma, yani "retrieve".
  - Transaction: birden fazla VT eylemi içeren program parçası; ACID (atomiklik, tutarlılık, izolasyon, dayanıklılık) kriterlerini sağlamalıdır.
- Veri modeli ve tasarım aşamaları
  - Veri modeli: gerçek dünya verisini kavramsal ve mantıksal seviyede düzenlemek için kullanılan yapı ve kavramlar bütünü; veriler arası ilişkileri ve kısıtlamaları tanımlar.
  - Kavramsal modeller: E-R, (E)ER, UML. Mantıksal modeller: ilişkisel model, nesne modeli, nesne-ilişkisel model, XML.
  - Genel tasarım adımları: kavramsal tasarım, mantıksal düzenleme, veri tipleri ve değer aralıkları, bütünlük kısıtlamaları, fiziksel tasarım tercihleri, kullanıcılar ve güvenlik.
  - Veri modeli kategorileri: kavramsal (high-level), uygulama/temsil (representational, ör. ilişkisel) ve fiziksel (low-level). Ders ilk ikisini kapsar.
- Şema ve durum (instance)
  - Şema: VT'nin tanımı (tablolar, nitelikler, veri tipleri, kısıtlamalar, fonksiyonlar, trigger'lar).
  - Durum (state, instance, snapshot): belirli bir anda VT'de saklanan gerçek veri.
  - Örnek: Üniversite Öğrenci-Ders Sistemi (STUDENT, COURSE, PREREQUISITE, SECTION, GRADE_REPORT).
- Sorgu ve güncelleme örnekleri
  - Tek tablolu sorgular, join gerektiren çok tablolu sorgular, küme fonksiyonları (sayma) ve gruplama.
  - Güncellemeler: UPDATE (not girme), INSERT (yeni şube açma) ve şema değişikliği (DDL).
  - SQL hem DDL (create/drop table, create schema) hem DML (insert, update, delete, select-from-where) sağlar.
- Veri modellerinin tarihçesi
  - Ağ ve hiyerarşik modeller (1970 öncesi), ilişkisel model (1970, E.F. Codd), nesne yönelimli ve nesne-ilişkisel modeller, XML (yeni nesil hiyerarşik), NoSQL.
- VT kullanıcıları ve diller
  - Yönetici (DBA), tasarımcı, sistem analisti, uygulama yazılımcısı, son kullanıcılar; ayrıca VTYS'yi yazan sistem yazılımcıları.
  - Erişim yolları: komut konsolu, gömülü SQL, API ile prosedür çağrısı (JDBC), VTYS'nin kendi prosedür dili (PL/SQL, PL/pgSQL), IDE'ler.
  - Sistem araçları (utilities): toplu yükleme ve dönüşüm, yedekleme, yeniden düzenleme, raporlama, performans izleme.
- Niye VTYS? Dosya işleme niye yetersiz?
  - Dosya işlemede veri tanımı (metadata) programın içindedir, indeks yoktur; VTYS'de aynı iş tek satırlık bir SQL ile yapılır.
  - VTYS'nin temel kavramları: üst veri, güçlü veri yapıları ve tampon kullanımı, program-veri ve program-operasyon bağımsızlığı, çoklu görünüm, paylaşım ve çoklu hareket işleme.
  - Avantajlar ve VTYS'nin gereksiz ya da yetersiz olduğu durumlar.
- Mimari
  - Basitleştirilmiş VT sistem ortamı ve sorgunun işlenme akışı (derleme, katalog kontrolü, optimizasyon, çalışma zamanı işlemcisi).
  - Üç şema mimarisi (iç, kavramsal, dış seviye) ve fiziksel/mantıksal veri bağımsızlığı.
  - Merkezi, iki katmanlı ve üç katmanlı istemci-sunucu mimarileri; bağlantı havuzu.
  - VTYS'lerin sınıflandırılması.
- Varlık-Bağıntı (ER) modeline giriş
  - VT tasarım süreci ve veri tabanı yaşam döngüsü, görünüm bütünleştirme, normalizasyon ve denormalizasyon.
  - Varlık, varlık kümesi, nitelik, değer alanı (domain), bağıntı ve bağıntı kümesi.
  - ER gösterimi: anahtar nitelik, birleşik (composite) nitelik, çok değerli nitelik, ikili bağıntı ve N:N eleman sayısı.

## Hocanın Özellikle Vurguladığı Kısımlar

- Log dosyası denince akla önce kurtarma gelmeli
  - Log dosyalarının ilk amacı verinin doğruluğu ve kurtarılmasıdır. Hoca, eski ders notlarında ilk sıraya güvenliği yazdığını ve bunun yanlış olduğunu belirtti.
  - Pratik bir ezber önerdi: indeks denince hız, log denince kurtarma akla gelmeli.
- Disk ile ana bellek arasındaki fark
  - Disk, ana belleğe göre yaklaşık 100 bin kat yavaştır. Hoca bunu "4-5 saniye ile 24 saat arasındaki fark" diye somutlaştırdı.
  - Verinin diskten belleğe taşınması tutarsız kopyalar doğurur; sistemi karmaşıklaştıran asıl etken budur.
- Kavramsal tasarımın sağlam yapılması
  - Tasarım süreci geri beslemelidir, ama yıllar sonra kavramsal tasarımı değiştirmek çok zordur. Fiziksel tasarım (indeks seçimi gibi) ise kolayca değiştirilebilir.
- Katalog sistemin en sık erişilen noktasıdır
  - Sorgu işlemenin her aşaması katalog bilgisine başvurur; bu yüzden katalog performans açısından ayrıca ele alınmalıdır.
- VTYS her zaman doğru seçim değildir
  - Tek kullanıcılı, basit, değişmeyen, gerçek zamanlı ya da yalnız sıralı erişim gerektiren durumlarda eşzamanlılık ve kurtarma modülleri gereksiz yük getirir.
- Sorgu cümlesinden sorgu tipini sezmek
  - "Her dersin kaç şubesi var?" gibi bir cümle gruplama sorgusudur; birden fazla tablo geçiyorsa büyük olasılıkla join gerekir. Bu sezgiyi geliştirmek dersin hedeflerindendir.
- ER'de anahtar ve biriciklik
  - Altı çizili nitelik bütün varlıklarda farklı değer alır. Birden fazla anahtar olabilir; birincil anahtar ancak ilişkisel modele geçerken seçilir.

## Kısa Tekrar Notları

- VTYS: sistem seviyesinde, karmaşık, merkezi yazılım. İşletim sistemi ya da uygulamalar VT'ye doğrudan erişemez, yalnız VTYS üzerinden erişir.
- Dört dosya: veri, indeks (hız), log (kurtarma, doğruluk), veri sözlüğü (metadata, istatistik).
- Sorgu = retrieve (kopyalayarak okuma). Transaction = birden çok VT eylemi içeren program parçası, ACID.
- Veri modeli kategorileri: kavramsal, uygulama (ilişkisel), fiziksel.
- Şema = yapı, durum (instance) = belirli andaki veri.
- SQL: DDL (create, drop) + DML (select, insert, update, delete).
- İlişkisel model 1970'te E.F. Codd tarafından önerildi; nesne-ilişkisel kavramlar SQL:1999 ile standarda girdi.
- Program-veri bağımsızlığı: metadata programdan ayrı. Program-operasyon bağımsızlığı: arayüz aynı kalırken içerik değişebilir.
- Üç şema: iç (nasıl saklanıyor), kavramsal (içeride ne var), dış (nasıl kullanılıyor).
- Fiziksel veri bağımsızlığı: iç şema değişse de üst katmanlar etkilenmez. Mantıksal veri bağımsızlığı: kavramsal şema değişse de dış görünümler etkilenmez.
- Üç katmanlı mimaride uygulama sunucusu, sınırlı sayıdaki VT bağlantısını çok sayıda kullanıcıya paylaştırır (connection pooling).
- ER: dikdörtgen = varlık kümesi, elips = nitelik, altı çizili = anahtar, çift elips = çok değerli, alt nitelikli elips = birleşik, eşkenar dörtgen = bağıntı.
- Domain = veri tipi + değer aralığı (ör. yaş için tamsayı ve 0-100).

## Detaylı Açıklamalar

VTYS'nin karmaşıklığı birkaç kaynaktan gelir. Çok sayıda kullanıcı aynı anda erişir, veri büyük ve yavaş bir saklama ortamında (diskte) durur, elektrik kesintisi ya da disk arızası gibi durumlarda verinin kurtarılması gerekir ve bütün işlemler veriyi diskten ana belleğe getirerek yapılır. Bellekteki kopya değiştiğinde disktekiyle tutarsız bir durum oluşur; değişikliğin diske doğru yazılması sistemin sorumluluğundadır. Bu kontroller sistem seviyesinde yazılım gerektirdiğinden endüstriyel VTYS'ler düşük seviyeli dillerle yazılır.

Bir VTYS dört tip dosya yönetir. Veri dosyaları veriyi sisteme özgü, sıkıştırılmış bir düzende tutar; bu, program-veri bağımsızlığının bir parçasıdır. İndeks dosyaları veri dosyalarının özetini tutan küçük yapılardır. Veriyi tekrarlarlar, ama hızlı arama bu sayede mümkün olur; hoca bunları ağacın bütün programını taşıyan çekirdeğe benzetti. Log dosyaları kurtarma ve veri bütünlüğü içindir. Veri sözlüğü ise şemayı ve tablo büyüklüğü, değer dağılımı gibi istatistikleri tutar. Sorgu optimizasyonu, sistemin en karmaşık modülü olarak, bu istatistiklere dayanır. NoSQL sistemlerinde şemasız bir yapı tercih edildiği için veri sözlüğü zorunlu değildir.

Veri modeli, küçük bir gerçek dünya parçasını önce kağıda (ER/UML ile kavramsal tasarım), sonra makineye (ilişkisel tablolar ile mantıksal tasarım) aktarmaya yarar. Küçük dünyada varlıklar (öğrenci, ders, bölüm, hoca gibi özneler) ve aralarındaki eylemler, yani bağıntılar (öğrenci dersi alır, ders bölümde açılır) vardır. Bir bağıntı ikiden fazla varlığı da içerebilir: "öğrenci dersi hocadan aldı" cümlesinde üç varlık vardır. Hocaya göre ER tasarımının yaklaşık %80'i nettir; geri kalan %10-20'lik kısımda yapılan ince seçimler ileride performansı doğrudan etkiler.

Üniversite Öğrenci-Ders Sistemi örneğinde (ekrandan, 00:30:00) şema beş tablodan oluşur: STUDENT(Name, Student_number, Class, Major), COURSE(Course_name, Course_number, Credit_hours, Department), PREREQUISITE(Course_number, Prerequisite_number), SECTION(Section_identifier, Course_number, Semester, Year, Instructor), GRADE_REPORT(Student_number, Section_identifier, Grade). Örneğin 85 numaralı şube MATH2410 dersinin 2004 güz şubesidir ve hocası yalnız adıyla tutulmuştur; ayrı bir hoca tablosu yoktur. Bu, tasarımda hoca ayrıntılarının gerekli görülmediğini gösterir. Bu küçük dünyada saklanmayan bir bilgi sorgulanamaz.

Dosya işleme ile VTYS karşılaştırmasında (ekrandan, 01:25:00) 1997'de mezun olan öğrencilerin adlarını bulmak için Java ile yazılmış uzun bir dosya okuma kodu ile tek satırlık bir SQL sorgusu yan yana gösterilir:

```sql
select SName from STUDENT where GradYear = 1997
```

Java kodunda dosyanın biçimi ve mezuniyet yılının hangi alanda olduğu programın içine gömülüdür, indeks kullanılmaz ve dosya satır satır okunur. VTYS'de ise bu bilgiler katalogdadır; uygun bir indeks varsa sistem onu kendisi kullanır.

Üç şema mimarisinde (ekrandan, 02:05:00) iç seviye verinin nasıl saklandığını (indeksler, erişim yolları), kavramsal seviye bütün kullanıcı topluluğu için VT'nin yapısını ve kısıtlarını, dış seviye ise farklı kullanıcıların görünümlerini tanımlar. Fiziksel veri bağımsızlığına örnek olarak aynı SQL sorgusu yıllar sonra daha iyi indeksler ve optimizasyonla daha hızlı çalışır, ama sorgunun kendisi değişmez. Mantıksal veri bağımsızlığına örnek olarak STUDENT tablosu "current student" ve "alumni" diye ikiye bölünse bile dış görünümlerdeki fonksiyonların adları ve kullanımı aynı kalır; yalnız içleri, yani eşlemeleri değişir.

ER modelinde (ekrandan, 02:40:00) CAR varlık kümesinin iki anahtarı vardır: Vehicle_id ve birleşik Registration(State, Number). Farklı eyaletlerde aynı numara olabilir, aynı eyalette birçok araç olabilir; ama State ve Number ikilisi birlikte tekrar edemez. Color çok değerlidir (bir aracın birden çok rengi olabilir), Model ve Year tek değerlidir. DEPARTMENT kümesinde Locations çok değerlidir, çünkü bir bölümün birden çok yeri olabilir. ÖĞRENCİ ile DERS arasındaki bağıntı N:N'dir: bir öğrenci birçok ders alabilir, bir ders birçok öğrenci tarafından alınabilir. Bağıntıya "R" gibi anlamsız bir ad yerine "alır" ya da "kaydolur" gibi anlamlı bir ad verilmelidir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
