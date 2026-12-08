# Ders 4 Çalışma Özeti: ER Tasarım Örnekleri, Genelleme ve İlişkisel Modele Giriş (Anahtarlar ve Bütünlük Kısıtları)

## Genel Konular

- ER diyagramı tasarım örnekleri
  - Örnek 5 (futbol müsabakası): Oyuncu, Takım ve Oyun varlıkları; "ait", "ev", "misafir" ve "oynar" bağıntıları (ekrandan, 00:05:00).
  - Örnek 6 (banka hesabı işlemleri): Hesap güçlü, İşlem zayıf varlık; gün ve saat kısmi anahtar, gerekirse saniye eklenir (ekrandan, 00:30:00).
  - Örnek 7 (Elmasri/Navathe, Figure 3.17): AIRPORT, AIRPLANE_TYPE, AIRPLANE, FLIGHT, FLIGHT_LEG, LEG_INSTANCE, FARE ve SEAT varlıklarından oluşan uçuş veritabanı (ekrandan, 00:40:00).
  - Bir tasarımı gereksinim listesinden çizmek kadar, hazır diyagramdan gereksinim listesini çıkarmak (tersine mühendislik) da çalışılmalıdır.
- Genelleme ve özelleştirme (EER) örnekleri
  - Örnek 9: EMPLOYEE'nin üç ayrı özelleştirmesi; {SECRETARY, TECHNICIAN, ENGINEER} ayrık ve kısmi, {MANAGER}, {HOURLY_EMPLOYEE, SALARIED_EMPLOYEE} ayrık ve tam (ekrandan, 01:05:00).
  - Örnek 10: PART'ın MANUFACTURED_PART ve PURCHASED_PART alt tiplerine örtüşen (overlap, "o") ve tam özelleştirmesi (ekrandan, 01:10:00).
  - Örnek 11: Üniversite veritabanında PERSON → EMPLOYEE, ALUMNUS, STUDENT; STUDENT_ASSISTANT'ın iki üst sınıfı var (çoklu kalıtım) (ekrandan, 01:15:00).
  - Örnek 13: Müzik şirketi için UML diyagramı; Artist alt tipleri, Song, Rendition (yorum) ve Instrument arasında üçlü bağıntı (ekrandan, 01:20:00).
- İlişkisel veri modeli (Relational Model)
  - Codd'un 1970'te IBM'de tanımladığı, bugün en yaygın kullanılan veri modeli.
  - Her şey katalogda (şemada) tanımlı olduğu için deterministik ve hızlıdır; şemasız NoSQL daha esnek, ama doğruluk ve performans her zaman aynı değildir.
  - Bildirim esaslıdır (deklaratif): SQL "ne istediğimi" söyler, "nasıl yapılacağını" söylemez. Fiziksel ve mantıksal veri bağımsızlığı sağlar.
- İlişkisel modelin temel kavramları
  - İlişki (relation) = tablo; satır = tuple (çoklu); sütun = nitelik (attribute); domain = olası değerler kümesi.
  - Şema $R(A_1, \dots, A_n)$; derece = nitelik sayısı; durum (state) = belli bir andaki tuple kümesi.
  - $r(R) \subset dom(A_1) \times \dots \times dom(A_n)$.
  - NULL: bilinmeyen ya da uygulanamayan değer.
- İlişkisel modelde kısıtlar
  - Üç ana kısıt: anahtar kısıtı, varlık bütünlük kısıtı, ima (referans) bütünlük kısıtı. Bunlara ek olarak domain kısıtı ve semantik kısıtlar.
  - Süper anahtar, anahtar (minimal süper anahtar), aday anahtar, birincil anahtar.
  - Yabancı anahtar ve ihlal durumunda yapılacaklar: reject, cascade, set null, set default.
  - SQL'de kısıt tanımlama: NOT NULL, PRIMARY KEY, UNIQUE, FOREIGN KEY ... REFERENCES, ON DELETE / ON UPDATE.

## Hocanın Özellikle Vurguladığı Kısımlar

- Tasarım bir melekedir, çok örnek çözerek kazanılır
  - Tasarımın yaklaşık %70-80'i kurallarla belirlenir, kalanı tasarımcının tecrübesine kalır.
  - Tasarım ağacın çekirdeği gibidir. Çekirdekteki hata bütün sisteme yansır: veritabanı yanlış çalışmaz, ama "ağacın ömrü kısa olur".
- Yapay anahtar yerine mümkünse zayıf varlık
  - Her birincil anahtar sisteme yük getirir: yeni kayıt eklenirken o anahtarın daha önce olup olmadığı denetlenir.
  - Nitelikler anahtar olmaya yetmiyorsa varlık önce zayıf yapılmaya çalışılır. Bu da yetmezse yapay bir numara (ör. işlem numarası) eklenir.
- Tek çizgi / çift çizgi (katılım) kararları gereksinim metnine göre verilir
  - "En fazla bir takımın elemanı olabilir" ifadesi 0 ya da 1 demektir. Bu yüzden oyuncu tarafı tek çizgi olmalıdır; slayttaki çift çizgi ufak bir hatadır.
  - Metinde belirtilmeyen yerlerde makul olduğu sürece iki seçim de kabul edilir.
- Anahtar ve kısıt tanımları sınavda sorulur
  - Hoca, anahtar kısıtı, varlık bütünlük kısıtı ve ima bütünlük kısıtı tanımlarının ve ihlal örneklerinin mutlaka bilinmesini istedi.
  - Süper anahtar ile anahtar arasındaki fark ancak örneklerle yerine oturur.
- NULL karşılaştırması
  - NULL = NULL sorusunun cevabı ne True ne False, yine NULL'dur.
  - Tabloda çok fazla NULL varsa tasarımda bir eksik olabilir, örneğin özelleştirme yapılmamıştır.
- Yabancı anahtar mantıksal bir bağlantıdır
  - Fiziksel bir işaretçi değildir. Bu yüzden kayıtlar diskte yer değiştirebilir, ama bütünlüğü sistemin denetlemesi gerekir.

## Kısa Tekrar Notları

- Bir varlığın nitelikleri anahtar olmaya yetmiyorsa varlık zayıf olabilir. Zayıf varlığın anahtarı = güçlü varlık(lar)ın anahtarı + ayırt edici (kısmi) nitelik.
- Futbol örneğinde Oyun, iki güçlü varlığa (ev sahibi ve misafir takım) bağlanır. Ayırt edici nitelik tarihtir.
- Banka örneğinde İşlem'in kısmi anahtarı (gün, saat) ya da (gün, saat, saniye) olur. Aynı saniyede de işlem olabiliyorsa yapay işlem numarası gerekir.
- Uçuş örneği: FLIGHT → FLIGHT_LEG (ayak, aktarmasız parça) → LEG_INSTANCE (belirli bir tarihteki gerçekleşme) → SEAT. Hepsi zayıftır ve sonunda FLIGHT'a bağlanır.
- Ayrık (d) özelleştirmede bir varlık yalnız bir alt sınıfta olabilir. Örtüşen (o) özelleştirmede birden çok alt sınıfta olabilir. Çift çizgi tam (total), tek çizgi kısmi katılım demektir.
- Alt sınıf, üst sınıfın bütün niteliklerini miras alır. Bağıntıyı yalnız ilgili alt sınıfa bağlamak (ör. BELONGS_TO yalnız HOURLY_EMPLOYEE için) tasarımı güçlendirir.
- İlişki = tuple kümesi. Formal modelde satır tekrarı yoktur (set); gerçek sistemler tekrara izin verir (bag).
- Niteliklerin değerleri atomiktir. Satır içindeki nitelik sırası önemli değildir: <0,a> ile <a,0> aynı satırdır.
- Domain = veri tipi + format (ör. VARCHAR(25), 10 basamaklı telefon numarası, DATE biçimi).
- dom(A1)={0,1} ve dom(A2)={a,b,c} ise en çok 2·3 = 6 tuple olabilir. Her durum bu kartezyen çarpımın bir alt kümesidir.
- Süper anahtar: satırları ayırt eden herhangi bir nitelik kümesi. Anahtar: minimal süper anahtar.
- Aday anahtarlar = bütün minimal süper anahtarlar. Birincil anahtar bunlardan seçilir, genelde en küçüğü.
- CAR örneği: {State, Reg#} ve {SerialNo} anahtardır. {SerialNo, Make} süper anahtardır, ama anahtar değildir.
- Varlık bütünlüğü: birincil anahtarın hiçbir niteliği NULL olamaz.
- İma bütünlüğü: yabancı anahtar değeri, başvurulan tablodaki mevcut bir birincil anahtar değeridir ya da NULL'dur. Yabancı anahtar kendi tablosunun birincil anahtarının parçasıysa NULL olamaz.
- Semantik kısıtlar (iş kuralları), ör. "bir çalışan bütün projelerde haftada en çok 56 saat çalışır". Bunlar trigger ya da saklı yordamla sağlanır.
- İhlal durumunda işlem reddedilir, yapılıp kullanıcı uyarılır ya da cascade / set null / set default ile düzeltilir.

## Detaylı Açıklamalar

- **Futbol örneği (Örnek 5).** Gereksinimler şunlar:
  - Takımlarda birden çok oyuncu vardır ve bir oyuncu en fazla bir takımdadır.
  - Her oyunda bir ev sahibi ve bir misafir takım vardır; tarih ve sonuç tutulur.
  - Her oyunda hangi oyuncuların oynadığı izlenir.

  Slayttaki diyagram (ekrandan, 00:05:00) şöyledir:
  - oyuncu N – ait – 1 takım, iki tarafta da çift çizgi.
  - takım 1 – ev – N oyun ve takım 1 – misafir – N oyun; iki bağıntının da "skor" niteliği var.
  - oyuncu M – oynar – N oyun.
  - oyun'un PK'sı tarih ve sonuçtan oluşan bileşik nitelik.

  Hoca bu tasarımda üç düzeltme önerdi:
  - Oyuncu tarafı tek çizgi olmalıdır, çünkü takımsız oyuncu olabilir.
  - Oyun tarafı ev ve misafir bağıntılarında çift çizgi olmalıdır, çünkü her oyunda iki takım bulunmak zorundadır.
  - Tarih ve sonuç birlikte bile oyunu tek başına belirlemez, çünkü aynı anda aynı skorla biten iki maç olabilir. Oyun zayıf varlık yapılmalı ve iki takıma bağlanmalıdır. Ayırt edici nitelik tarihtir. Bunun için iki takımın aynı gün (ya da aynı saatte) iki maç yapmadığı varsayılır.
- **Banka örneği (Örnek 6).** Hesap 1 – ait – N İşlem; İşlem'in nitelikleri miktar, tip, gün ve saat (ekrandan, 00:30:00).
  - Miktar, tip, gün ve saat bir arada bile işlemi tek başına belirlemez. Bu yüzden İşlem zayıftır ve güçlüsü Hesap'tır.
  - (gün, saat) kısmi anahtardır. Bu çözüm, aynı hesapta aynı saat içinde ikinci bir işlem yapılmaması koşuluyla geçerlidir.
  - Bu koşul kalkınca saniye eklenir: GSS = (gün, saat, saniye).
  - Bir öğrenci dakikanın atlandığını sordu. Hoca, dakikanın eklenebileceğini, ama sorunun özünün değişmediğini söyledi. Saniye düzeyi, "bir hesapta bir saniyede en çok bir işlem" varsayımını daha gerçekçi kılar.
- **Uçuş veritabanı (Örnek 7).**
  - Her havalimanına her uçak tipi inemez. Bu yüzden tip ayrı bir varlık (AIRPLANE_TYPE, anahtarı TypeName) olarak tanımlanmış ve AIRPORT ile M:N CAN_LAND bağıntısı kurulmuştur.
  - FLIGHT birden çok FLIGHT_LEG'den (aktarmasız uçuş parçası) oluşur. FLIGHT_LEG planlanan kalkış ve varış havalimanlarını ve zamanlarını tutar (Scheduled DepTime, Scheduled ArrTime).
  - LEG_INSTANCE, bir ayağın belirli bir tarihteki gerçekleşmesidir. Gerçek DepTime/ArrTime değerleri burada tutulur; planlananla aradaki fark rötardır. Bu instance'a bir AIRPLANE atanır (ASSIGNED).
  - SEAT, LEG_INSTANCE'a RESERVATION bağıntısıyla bağlıdır (CustomerName, CPhone).
  - Bir koltuğun anahtarı (SeatNo, Date, LegNo, Flight Number) olur. Hiç yapay anahtar kullanılmamış, zincir zayıf varlıklarla kurulmuştur.
  - Hoca, aynı "plan + gerçekleşme" kalıbının otobüs ve tren seferleri gibi başka küçük dünyalarda da kullanılabileceğini söyledi.
- **Genelleme örnekleri.**
  - Örnek 9'da sekreter, teknisyen ve mühendis ayrıktır, ama mühendis aynı zamanda yönetici olabilir, çünkü bunlar ayrı özelleştirmelerdir.
  - Maaşlı ve saatlik çalışan ayrımı ayrık ve tamdır. Maaşlı bir çalışan sendikaya (TRADE_UNION) bağlanamaz, çünkü BELONGS_TO yalnız HOURLY_EMPLOYEE için tanımlıdır.
  - Örnek 11'de STUDENT_ASSISTANT hem EMPLOYEE'den hem STUDENT'tan nitelik alır. Bu yüzden bir TEACHING_ASSISTANT'ın Salary, Major_dept ve Course nitelikleri olabilir.
  - STAFF, FACULTY ve STUDENT_ASSISTANT ayrık olduğu için bir RESEARCH_ASSISTANT'ın Rank ya da Position niteliği olamaz.
- **İlişkisel model ve domain.**
  - Domain veri tipi ile formatın birleşimidir. Örneğin müşteri adı VARCHAR(25) ise en çok 25 karakter saklanabilir; daha uzun değer ya reddedilir ya kırpılır.
  - X'in domaininde 10, Y'nin domaininde 20 değer varsa tablo en çok 10·20 = 200 farklı satır içerebilir. Her durum bu 200 kombinasyonun bir alt kümesidir.
- **Anahtarlar ve kısıtlar.**
  - CAR(State, Reg#, SerialNo, Make, Model, Year) şemasında bütün nitelikler birlikte bir süper anahtardır, ama minimal değildir (ekrandan, 02:15:00).
  - {State, Reg#} anahtardır, çünkü kayıt numarası yalnız bir eyalet içinde tektir. {SerialNo} de anahtardır.
  - İki aday anahtardan küçük olan SerialNo birincil anahtar seçilir (ekrandan, 02:25:00).
  - ER'de altı çizili nitelikler bütün anahtarları gösterir; tabloda ise yalnız seçilen birincil anahtarın altı çizilir.
  - Birincil anahtar dışındaki bir niteliğe de NOT NULL konabilir (ör. doğum tarihi). Bu, o niteliği anahtar yapmaz.
- **İma bütünlüğü.**
  - STUDENT.MajorId, DEPT.DId'ye mantıksal olarak bağlanır (ekrandan, 02:30:00).
  - Yabancı anahtar, başvurulan tabloda olmayan bir değere (ör. 40) güncellenirse sistem bu güncellemeyi reddetmelidir.
  - Birincil anahtar birden çok nitelikten oluşuyorsa, ona başvuran yabancı anahtar da aynı sayıda nitelikten oluşur.
- **COMPANY şemasında kısıtlar** (ekrandan, 02:40:00).
  - DEPT_LOCATIONS'ın anahtarı (Dnumber, Dlocation)'dır; ikisi de NULL olamaz.
  - Dnumber hem yabancı anahtardır hem birincil anahtarın parçasıdır. Bu yüzden yabancı anahtar olmasına rağmen NULL olamaz.
  - Super_ssn ise NULL olabilir.
- **SQL'de kısıt tanımlama** (ekrandan, 02:45:00).

```sql
CREATE TABLE DEPT (
  DNAME VARCHAR(10) NOT NULL,
  DNUMBER INTEGER NOT NULL,
  MGRSSN CHAR(9) DEFAULT '000',
  MGRSTARTDATE CHAR(9),
  PRIMARY KEY (DNUMBER),
  UNIQUE (DNAME),
  FOREIGN KEY (MGRSSN) REFERENCES EMP
    ON DELETE SET DEFAULT ON UPDATE CASCADE);
```

- Slayttaki notla birlikte: DEPT ve EMP birbirine başvurduğu için bu iki komut hiçbir sırayla doğrudan çalıştırılamaz. İma kısıtları, tablolar oluşturulduktan sonra ALTER TABLE ile eklenir. Aynı durum DROP TABLE için de geçerlidir.
- Ders sonrası not: Hoca Codd'un Turing Ödülü'nü "80'de" aldığını söyledi; doğrusu 1981'dir. CAR örneğinde hoca "Make" niteliğini üretim tarihi diye yorumladı; doğrusu üretici markadır. 11 basamaklı TC kimlik numarası için sınıfta "11 üzeri 10" dendi; 11 ondalık basamakla en çok $10^{11}$ farklı değer yazılabilir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
