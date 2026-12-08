# Ders 4 Genişletilmiş Notu: ER Tasarım Örnekleri, Genelleme ve İlişkisel Modele Giriş (Anahtarlar ve Bütünlük Kısıtları)

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. ER tasarımı üzerine genel düşünceler
- 2. Örnek 5: Futbol müsabakası veritabanı
- 3. Örnek 6: Banka hesabı işlemleri
- 4. Örnek 7: Uçuş ve rezervasyon veritabanı
- 5. Genelleme ve özelleştirme örnekleri
- 6. Örnek 13: Müzik şirketi (UML)
- 7. İlişkisel veri modeline giriş
- 8. İlişkisel modelin temel kavramları
- 9. Formal tanımlar, durum ve kartezyen çarpım
- 10. İlişkisel modelde kısıtlar
- 11. Anahtar kısıtı: süper anahtar, anahtar, aday ve birincil anahtar
- 12. Varlık bütünlük kısıtı
- 13. İma (referans) bütünlük kısıtı
- 14. Semantik kısıtlar, ihlaller ve SQL'de kısıt tanımlama
- Örnek Sorular
- Dersin Toparlaması

## 1. ER tasarımı üzerine genel düşünceler

Dersin ilk saati, önceki haftalarda öğrenilen ER (varlık-bağıntı) kurallarıyla küçük dünyaların modellenmesine ayrıldı. Hoca derste ve değerlendirmelerde daha çok klasik ER gösterimini kullandıklarını, UML sınıf diyagramlarının da bilinmesinde fayda olduğunu söyledi. Hangisini kullanmak gerektiği bir alışkanlık ve tercih meselesidir.

Hocaya göre tasarımın yaklaşık %70-80'i öğrenilen kurallarla belirlenir, geri kalan kısmı tasarımcının tecrübesine ve "melekesine" kalır. Slaytlarda gereksinim listesi ile diyagram yan yana durduğu için örnekler kolay görünür. Önemli olan, diyagram kapalıyken gereksinim listesinden çizimi kendi başına yapabilmek ve tasarımdaki boşlukları yakalayıp kapatmaktır.

Hoca tasarımın önemini bir ağaç benzetmesiyle anlattı: çekirdek bozuksa ağaç meyve verse bile meyveleri çürür. Veritabanının ilk adımı tasarımdır ve buradaki kararlar sistemin her yerini etkiler. Tek çizgi mi çift çizgi mi, yapay anahtar mı zayıf varlık mı gibi kararlarda "yanlış" bir seçim çoğu zaman veritabanını çalışmaz hale getirmez, ama gereksiz tekrar (redundancy) ve performans kaybı doğurur, yani "ağacın ömrü kısalır".

> **Hocanın vurguladığı nokta:** Slaytlardaki on-on beş örnekle yetinmeyin. Ne kadar çok örnek çözerseniz tasarım melekesi o kadar kolay kazanılır.

## 2. Örnek 5: Futbol müsabakası veritabanı

### 2.1 Gereksinimler ve slayttaki diyagram

Slayttaki gereksinimler şunlardır (ekrandan, 00:05:00):

- Birden çok oyuncu içeren takımlar arasında, iki takımın yer aldığı oyunlarla ilgili bilgiler tutulmak isteniyor. Bir oyuncu en fazla bir takımın elemanı olabilir.
- Her oyunda hangi takımların yer aldığı (hangisinin ev sahibi, hangisinin misafir olduğu), oyunun tarihi ve sonucu tutuluyor.
- Her oyunda takımın hangi oyuncularının yer aldığı izleniyor.

Slayttaki ER diyagramının metin karşılığı:

- `oyuncu` N — `ait` — 1 `takım` (iki tarafta da çift çizgi)
- `takım` 1 — `ev` — N `oyun`; bağıntının niteliği `skor`
- `takım` 1 — `misafir` — N `oyun`; bağıntının niteliği `skor`
- `oyuncu` M — `oynar` — N `oyun`
- `oyun` varlığının anahtarı `PK`, bileşik nitelik: `tarih`, `sonuç`

Hoca, iki skor niteliğinin maç sonucunu verdiğini örnekle açıkladı: ev sahibi 2, misafir 3 gol attıysa maç 2-3 bitmiştir.

### 2.2 Katılım (tek çizgi / çift çizgi) incelemesi

Oyuncu–takım bağıntısı 1:N'dir: bir takımın birden çok oyuncusu vardır, bir oyuncu en fazla bir takımdadır. Bağıntının yanındaki "1" toplam takım sayısını değil, bir oyuncunun bağlı olabileceği takım sayısını (kardinaliteyi) gösterir.

Hoca slayttaki çift çizginin oyuncu tarafında ufak bir hata olduğunu söyledi. "En fazla bir takım" ifadesi 0 ya da 1 demektir. Hiçbir takımla sözleşmesi olmayan oyuncular olabileceği için oyuncu tarafı tek çizgi (kısmi katılım) olmalıdır. Takım tarafında ise çift çizgi makuldür, çünkü bir takım varsa mutlaka oyuncusu vardır.

**Soru:** Soruda katılım belirtilmemişse tek çizgi mi çift çizgi mi çizilir? **Cevap:** Metinle çelişmediği ve makul olduğu sürece ikisi de kabul edilir. Buradaki metin "en fazla bir" dediği için oyuncu tarafı tek çizgi olmalıdır.

Ev ve misafir bağıntılarında takım tarafının tek çizgi olması doğrudur: yeni kurulan bir takım henüz hiç ev sahibi olarak oynamamış olabilir, bu yüzden çift çizgi hatta yanlış olur. Oyun tarafında ise bir oyun ortaya çıktıysa mutlaka iki takımı vardır, bir takım kendisiyle maç yapamaz. Bu yüzden oyun tarafı her iki bağıntıda da çift çizgi olmalıdır; slaytta bu da eksikti. Oyuncu–oynar–oyun bağıntısında oyuncu tarafı tek çizgidir, çünkü yeni gelmiş bir oyuncu henüz hiç oynamamış olabilir.

Hoca, oyuncu ve takım niteliklerinin diyagramda hiç yazılmadığını, bunun da bir eksik olduğunu belirtti. Bu kısım kolaydır: oyuncu için kimlik numarası, takım için takım adı anahtar olabilir (bir ülkede aynı adla ikinci bir takım kurulamaz).

### 2.3 Oyun için anahtar arayışı ve zayıf varlık çözümü

Asıl zor kısım oyunun anahtarıdır. Gereksinimde oyun için yalnız tarih ve sonuç tutuluyor. Tarih saniyesine kadar tutulsa bile aynı anda başlayıp aynı skorla biten iki maç olabilir. Bu yüzden (tarih, sonuç) oyunu tek başına belirlemez. Bunu anahtar yapmak için "bir günde yalnız bir maç oynanır" gibi gerçekçi olmayan, küçük dünyayı aşırı budayan varsayımlar gerekir.

İlk akla gelen çözüm yapay bir anahtar (oyun numarası) eklemektir. Hoca bunu tercih etmedi: her yapay anahtar sisteme yük getirir. Milyonlarca kayıt olan bir tabloya yeni kayıt eklenirken o anahtarın daha önce olup olmadığı denetlenmelidir. Bunun için hızlı yapılar olsa da yine bir maliyettir. Tasarımda ne kadar az birincil anahtar varsa o kadar verimlidir.

Önerilen daha iyi çözüm, oyunu **zayıf varlık** yapmaktır. Oyunun güçlü varlıkları iki takımdır, yani ev ve misafir bağıntılarının ikisi de tanımlayıcı bağıntı olur. Ayırt edici (kısmi) nitelik tarihtir: "şu iki takım arasında şu tarihte oynanan oyun" tektir. Tarih gün olarak tutuluyorsa varsayım "iki takım aynı gün iki maç yapmaz" olur, ki bu çok daha makuldür. Oyunun anahtarı iki takımın anahtarlarından ve tarihten oluşur. Önceki örneklerde zayıf varlığın tek bir güçlü varlığı vardı; burada iki güçlü varlığın anahtarı gelir.

Tasarımın tamamlanması için, takımın bütün kadrosunun değil, o maçta gerçekten oynayan oyuncuların izlenmesi gerekir. Bu yüzden oyuncu ile oyun arasındaki M:N `oynar` bağıntısı gereklidir; yalnız takım–oyun bağıntılarıyla bu bilgi tutulamaz.

**Soru:** Oyunun zayıf varlık olmasına nereden vardık, soruda bu belirtilmiyor. **Cevap:** Belirtilmez; tasarımcı bunu anahtar arayarak bulur. Varlıkları birbirinden ayırt edecek bir niteliğe ihtiyaç vardır, tıpkı okulda herkesin farklı bir numarası olması gibi. Oyuncu ve takım için anahtar bulmak kolaydır. Oyunda ise tarih ve sonuç yetmediği için oyunu güçlü varlıklara bağlamak gerekir.

Hoca ayrıca sınıfa, oyunun güçlü varlığının takım yerine oyuncu olup olamayacağını sordu, ama derste cevap verilmedi.

## 3. Örnek 6: Banka hesabı işlemleri

Slayttaki gereksinim (ekrandan, 00:30:00): "Bir banka hesabına ait işlemler hakkında işlem zamanı (gün, saat), işlem tipi ve miktar bilgileri tutuluyor."

Bir hesapta para yatırma, para çekme gibi birden çok işlem olur. Para başka hangi hesaba gitti, işlemi kim yaptı gibi bilgiler tutulmaz; küçük dünya bilerek küçük tutulmuştur. Hesap için hesap numarası kolay bir birincil anahtardır.

İşlem için anahtar aranırken nitelikler tek tek ve birlikte denenir:

- Miktar anahtar olamaz, aynı miktarda birden çok işlem olur.
- Tip anahtar olamaz.
- Gün ya da saat anahtar olamaz.
- Hepsi birlikte bile olamaz: farklı hesaplarda aynı saat içinde aynı miktar ve tipte işlem olabilir.

Bu yüzden İşlem zayıf varlıktır, güçlüsü Hesap'tır. Slayttaki ilk çözüm (metin karşılığı):

- `hesap` 1 — `ait` (tanımlayıcı) — N `işlem` (çift çerçeve)
- `işlem` nitelikleri: `miktar`, `tip`, `GS` (bileşik: `gün`, `saat`)
- Not: gün ve saat kısmi anahtardır (partial key).

Bu çözüm, aynı hesap üzerinde aynı saat içinde ikinci bir işlem yapılmaması koşuluyla geçerlidir. Koşul kalkınca kısmi anahtara saniye eklenir: `GSS` (gün, saat, saniye). Slayt notuna göre bu durumda da farklı hesaplarda aynı saniye içinde aynı miktar ve tipte işlem olabilir; ama zayıf varlıkta anahtar hesap numarasıyla birlikte düşünüldüğü için bu sorun değildir. Aynı hesapta aynı saniyede birden çok işlem de mümkünse ayırt edici nitelik yetmez ve en sonunda yapay bir işlem numarası eklenmelidir.

Genel ilke: önce nitelikler anahtar olmaya yetiyor mu diye bakılır. Yetmiyorsa varlık zayıf yapılmaya çalışılır. Bu da mümkün değilse yapay birincil anahtar eklenir.

**Soru:** Saatten sonra doğrudan saniye eklendi, dakika atlandı; bu yanlış olmadı mı? **Cevap:** Dakika eklense varsayım "bir hesapta bir dakika içinde en fazla bir işlem" olurdu; sorunun özü değişmez. Saniye ise "bir saniyede en fazla bir işlem" demektir ve gerçeğe daha yakındır.

## 4. Örnek 7: Uçuş ve rezervasyon veritabanı

Bu örnek Elmasri/Navathe kitabının Figure 3.17'sidir (ekrandan, 00:40:00). Hoca bu sefer tersine mühendislik yaptı: önce diyagrama bakıp küçük dünyayı çıkardı, aradan sonra da gereksinim listesini okuyup diyagramla karşılaştırdı.

Diyagramın metin karşılığı:

- `AIRPORT` (AirportCode, Name, City, State)
- `AIRPLANE_TYPE` (TypeName, Max_seats, Company); `AIRPORT` M — `CAN_LAND` — N `AIRPLANE_TYPE`
- `AIRPLANE` (AirplaneId, Total_no_of_seats); `AIRPLANE_TYPE` 1 — `TYPE` — N `AIRPLANE`
- `FLIGHT` (Number, Airline, Weekdays)
- `FLIGHT_LEG` (zayıf, kısmi anahtar LegNo); `FLIGHT` 1 — `LEGS` — N `FLIGHT_LEG`
- `FLIGHT_LEG` ile `AIRPORT` arasında `DEPARTURE_AIRPORT` (Scheduled DepTime) ve `ARRIVAL_AIRPORT` (Scheduled ArrTime), 1:N
- `FARE` (zayıf; Code, Amount, Restrictions); `FLIGHT` 1 — `FARES` — N `FARE`
- `LEG_INSTANCE` (zayıf; Date, No_of_avail_seats); `FLIGHT_LEG` 1 — `INSTANCE_OF` — N `LEG_INSTANCE`
- `LEG_INSTANCE` ile `AIRPORT` arasında `DEPARTS` (DepTime) ve `ARRIVES` (ArrTime)
- `AIRPLANE` 1 — `ASSIGNED` — N `LEG_INSTANCE`
- `SEAT` (zayıf; SeatNo); `LEG_INSTANCE` 1 — `RESERVATION` (CustomerName, CPhone) — N `SEAT`
- Slayt notları: (1) Ayak (leg, segment), bir uçuşun aktarmasız parçasıdır. (2) Leg instance, bir ayağın belirli bir tarihteki gerçekleşmesidir.

### 4.1 Diyagramın yorumu

Uçak tipi normalde bir nitelik olarak tanımlanır (yolcu, kargo, model gibi). Burada ise her tip uçak her havalimanına inemez; örneğin kargo uçağının inemeyeceği pistler vardır. Bu yüzden tip ayrı bir varlık olmuş, anahtarı TypeName olmuş ve havalimanlarıyla M:N bir bağıntı kurulmuştur.

Uçuş birden çok ayaktan oluşabilir. Hoca bunu uzak bir ülkeye aktarmalı gitmekle örnekledi: yolculuk tek seferde değil, birden çok adımda yapılır. Her ayağın planlanan bir hali vardır: kalkış ve varış havalimanları ile planlanan saatler. Bu bilgi bilette ya da satın alma sırasında görülür. Ayağın belirli bir tarihteki gerçekleşmesi (leg instance) ise gerçek kalkış ve varış saatlerini tutar. Planlanan ile gerçek değer arasındaki fark rötardır: 5 dakika geç kalkış, 10 dakika erken iniş gibi. Normal şartlarda gerçekleşmede de aynı havalimanlarına inilir.

Leg instance'a bir uçak atanır; aktarmalı bir yolculukta farklı ayaklarda farklı uçaklar kullanılır. O uçaktaki koltuklar numaralanmıştır. Rezervasyonda yalnız müşterinin adı ve telefonu tutulur, ayrı bir müşteri varlığı yoktur.

### 4.2 Koltuğun anahtarı

Bu tasarımda hiçbir varlık için yapay anahtar tanımlanmamış. FLIGHT_LEG, LEG_INSTANCE ve SEAT zayıftır ve çift çizgili tanımlayıcı bağıntılar izlenerek sonunda FLIGHT'a bağlanır. Bir koltuğun anahtarı (SeatNo, Date, LegNo, Number) olur: şu uçuşun şu ayağının şu tarihteki gerçekleşmesindeki şu koltuk.

Hoca başka bir tasarım olasılığını da tartıştı. Koltuk uçağa bağlanabilirdi; o zaman yine zayıf olurdu ve anahtarı (uçak numarası, koltuk numarası) olurdu, fatura–satır numarası örneğindeki gibi. Çünkü koltuk numaraları (1A, 1B, 2C gibi) farklı uçaklarda tekrar eder. Bu tasarımda ise koltuk, belirli bir yolculuğun koltuğu olarak tanımlanmıştır, çünkü aynı koltuğu bir yolculukta bir müşteri, başka bir yolculukta başka bir müşteri kullanır.

Hoca, plan ile gerçekleşmeyi ayıran bu kalıbın başka küçük dünyalarda da kullanılabileceğini söyledi. Örneğin otobüs ya da tren seferlerinde ayak olmayabilir, ama planlanan ve gerçekleşen kalkış ve varış saatleri yine olur.

Örnek 8 (kapsamlı bir ER örneği) derste atlandı ve öğrencilere bırakıldı.

## 5. Genelleme ve özelleştirme örnekleri

### 5.1 Örnek 9: Çalışanlar

Slayttaki diyagram (ekrandan, 01:05:00), Elmasri/Navathe Figure 4.1:

- `EMPLOYEE` (Name: Fname, Minit, Lname; Ssn; Birth_date; Address)
- Özelleştirme 1 (`d`, tek çizgi): `SECRETARY` (Typing_speed), `TECHNICIAN` (Tgrade), `ENGINEER` (Eng_type)
- Özelleştirme 2: `MANAGER`; `MANAGER` — `MANAGES` — `PROJECT`
- Özelleştirme 3 (`d`, çift çizgi): `SALARIED_EMPLOYEE` (Salary), `HOURLY_EMPLOYEE` (Pay_scale); `HOURLY_EMPLOYEE` — `BELONGS_TO` — `TRADE_UNION`
- Slayt notu: IS-A bağıntısında zorunlu katılım çift çizgi, zorunlu olmayan tek çizgiyle; ayrıklık yuvarlak içinde `d`, örtüşme `o` ile gösterilir.

Sekreter, teknisyen ve mühendis grupları ayrıktır (disjoint). Bu özelleştirme tam değildir, yani bu üç gruptan hiçbirinde olmayan çalışanlar (örneğin memur) olabilir. Maaşlı/saatlik ayrımı ise tamdır: her çalışan ya maaşlı ya saatlik ücretlidir.

Farklı özelleştirmeler birbirinden bağımsızdır. Bu yüzden bir mühendis aynı zamanda yönetici olabilir, ama aynı anda teknisyen olamaz. Bu tasarıma göre bir sekreter de yönetici olabilir; gerçekçi olmasa da diyagram buna izin verir. Yönetici maaşlı da saatlik de olabilir.

Maaşlı (kadrolu) bir çalışan sendikaya üye olamaz. Çünkü maaşlı ve saatlik grupları ayrıktır ve BELONGS_TO bağıntısı yalnız saatlik (sözleşmeli) çalışanlar için tanımlıdır. Özelleştirmenin bir faydası budur: özelleştirme olmasaydı BELONGS_TO bağıntısı EMPLOYEE ile TRADE_UNION arasında kurulurdu ve çalışanların belki yalnız %10-20'si bu bağıntıyla ilgili olurdu. Bağıntıyı yalnız ilgili alt sınıfa bağlamak küçük dünyayı daha doğru ifade eder. Aynı şekilde projeleri yalnız yöneticiler yönetebilir; ancak mühendis olan bir yönetici de proje yönetebilir.

Hoca, böyle bir diyagram için 5-6 maddelik bir gereksinim listesi yazabilmenin ve tersine, gereksinim listesinden diyagramı çizebilmenin önemini vurguladı.

### 5.2 Örnek 10: Örtüşen özelleştirme

Slayttaki diyagram (ekrandan, 01:10:00), Figure 4.5:

- `VEHICLE` (Vehicle_id, Price, License_plate_no) → `d` → `CAR` (Max_speed, No_of_passengers), `TRUCK` (No_of_axles, Tonnage)
- `PART` (Part_no, Description) → `o` (çift çizgi) → `MANUFACTURED_PART` (Manufacture_date, Batch_no, Drawing_no), `PURCHASED_PART` (Supplier_name, List_price)

Hoca parça örneği üzerinde durdu. Part_no ve Description her iki alt tip için geçerlidir. Her parça mutlaka iki gruptan birindedir (tam katılım). Gruplar örtüşür: aynı numaralı bir parça, örneğin bir araba parçası, bazen fabrikada üretilir, bazen tedarik edilir.

Hoca bu örneklerde niteliklerin ve anahtarların geri planda kaldığını, ama tasarımda bunların da mutlaka yazılması gerektiğini belirtti.

### 5.3 Örnek 11: Üniversite veritabanı

Slayttaki diyagram (ekrandan, 01:15:00), Figure 4.7:

- `PERSON` (Name, Sex, Address, Ssn, Birth_date) → `o` (çift çizgi) → `EMPLOYEE` (Salary), `ALUMNUS`, `STUDENT` (Major_dept)
- `ALUMNUS`: çok değerli bileşik nitelik `Degrees` (Year, Degree, Major)
- `EMPLOYEE` → `d` (çift çizgi) → `STAFF` (Position), `FACULTY` (Rank), `STUDENT_ASSISTANT` (Percent_time)
- `STUDENT` → `STUDENT_ASSISTANT` (ikinci üst sınıf)
- `STUDENT` → `d` (çift çizgi) → `GRADUATE_STUDENT` (Degree_program), `UNDERGRADUATE_STUDENT` (Class)
- `STUDENT_ASSISTANT` → `d` (çift çizgi) → `RESEARCH_ASSISTANT` (Project), `TEACHING_ASSISTANT` (Course)
- Sağdaki Figure 4.6: `ENGINEERING_MANAGER`, hem `ENGINEER` hem `MANAGER` alt sınıfıdır.

Üniversitedeki her kişi mezun, çalışan ya da öğrenci gruplarından en az birindedir ve gruplar örtüşür. Bir mezun aynı okulda öğretim elemanı olarak çalışabilir, ya da lisans mezunu olup aynı yerde yüksek lisans yapan bir öğrenci olabilir. Hoca, örtüşmenin daha esnek, ayrıklığın ise daha güçlü bir varsayım olduğunu ve daha dikkatli kullanılması gerektiğini söyledi. Mezunun dereceleri çok değerli bir niteliktir: hangi yıl, hangi bölümden, hangi derece.

STUDENT_ASSISTANT'ın iki üst sınıfı vardır: hem EMPLOYEE'nin hem STUDENT'ın niteliklerini almak için böyle kurulmuştur. PERSON'ın bütün nitelikleri, altındaki bütün varlıklar için geçerlidir.

Hoca niteliklerin miras alınmasını sorularla inceledi:

- Bir RESEARCH_ASSISTANT'ın Rank niteliği olabilir mi? Olamaz. STAFF, FACULTY ve STUDENT_ASSISTANT ayrıktır; Rank yalnız FACULTY'ye aittir. Aynı nedenle Position da olamaz.
- Bir TEACHING_ASSISTANT'ın Salary niteliği olabilir mi? Olur. TEACHING_ASSISTANT, STUDENT_ASSISTANT üzerinden EMPLOYEE'den Salary'yi, STUDENT'tan Major_dept'i alır, kendisinin de Course niteliği vardır.

> **Ders sonrası not:** Altyazıda bu nitelik "renk" diye geçiyor. Karede FACULTY'nin niteliği "Rank" olduğu için burada Rank yazıldı.

## 6. Örnek 13: Müzik şirketi (UML)

Hoca büyük bir veritabanının küçük dünyanın alt parçaları ayrı ayrı modellenip sonra birleştirilerek tasarlandığını anlattı. Bir müzik dağıtım şirketi örneğinde bir müzik kısmı (gruplar, şarkıcılar, besteciler, söz yazarları, müzisyenler, enstrümanlar, şarkılar) ve bir medya ve dağıtım kısmı (albüm, CD, parça sayısı, stüdyo, yayıncı, satış yapılacak mağazalar) vardır.

Slayttaki UML diyagramı (ekrandan, 01:20:00):

- Sol taraf:
  - `Group` 0..* ◇— 2..* `Artist` (kümeleme)
  - `Artist` üst sınıfının alt sınıfları `Composer`, `Lyricist`, `Musician`
  - `Composer` 1..* — 1..* `Song`; `Lyricist` 0..* — 1..* `Song`
  - `Song` 1 — * `Rendition`
  - `Rendition` *, `Musician` *, `Instrument` * arasında üçlü bağıntı (elmas)
- Sağ taraf:
  - `Group` ve `Artist` — `Music Media`; `Music Media` — `Publisher`, `Studio`, `Producer`
  - `Music Media` üst sınıfının alt sınıfları `Album` ve `CD`; ikisi de `Track` ile bileşim (dolu elmas); `Track` — `Rendition`

Bir şarkının bir ya da daha çok bestecisi vardır. Söz yazarı tarafında alt sınır 0'dır, yani sözsüz, yalnız ezgiden oluşan bir şarkı olabilir. Besteci sayılmak için en az bir şarkı bestelemiş olmak gerekir.

Hoca "rendition" kelimesinin anlamını sınıfa sordu; bir öğrenci "yorum" anlamına geldiğini söyledi. Bir müzisyen bir enstrümanla bir şarkının bir yorumunu yapar; başka bir müzisyen aynı şarkıyı örneğin piyanoyla çalarak başka bir yorum yapar. Üçlü bağıntının her ucu "çok"tur:

- Bir müzisyen aynı enstrümanla bir şarkının birden çok yorumunu yapabilir.
- Bir müzisyen aynı enstrümanla birçok şarkıyı yorumlayabilir.
- Bir yorumda aynı enstrümanı birden çok müzisyen kullanabilir.

Sağ taraftaki medya kısmının müzik kısmıyla birleştirilmesi (artist ve grubun medyaya bağlanması) slaytta ayrıntılı gösterilmemiştir.

Hoca ER bölümünü şöyle kapattı: az sayıda yapı taşı (varlık, bağıntı, nitelik, zayıf varlık, özelleştirme) öğrenildi ve bunlarla çok sayıda küçük dünya modellenebilir.

## 7. İlişkisel veri modeline giriş

Kavramsal tasarımdan sonra makineye yaklaşılır: önce kâğıt üzerinde tablolar belirlenecek, sonra `CREATE TABLE`, `INSERT` ve ilişkisel cebir gelecek. Slaytlardaki örnekler ve tanımlar Elmasri/Navathe kitabından alınmış ve Türkçeleştirilmiştir. Bölümün konu başlıkları (ekrandan, 01:25:00):

- İlişkisel Veri Modeli (Relational Model)
- İlişkisel Model'de Kısıtlamalar (Constraints)
- İlişkisel Model'de Şema (Schemas) ve Olgu
- Dönüştürme: (E)ER → İlişkisel Model; varlık kümelerinin, bağıntı kümelerinin, genellemelerin ve kümelemelerin dönüştürülmesi

### 7.1 Neden ilişkisel model?

İlişkisel model günümüzde en yaygın kullanılan veri modelidir ve birçok veritabanı sistemi onun üzerine kuruludur. Hızlıdır, çünkü her şey deterministiktir: modellenen küçük dünya bir katalogda (şemada) keskin tanımlarla tutulur ve sistem bu kısıtlar içinde çok hızlı çalışır.

Katalog ve şema kaldırılınca daha esnek bir yapı ortaya çıkar. NoSQL veritabanları buna örnektir ve gerçek hayatın kısıtsız yapısını bazı noktalarda daha iyi modeller. Ancak bu sefer doğruluk zayıflayabilir ya da performans her zaman ilişkisel model kadar iyi olmayabilir.

### 7.2 Bildirim esaslı veri işleme

İlişkisel model bildirim esaslı (deklaratif) veri işlemeye imkân sağlar. SQL bir programlama dili değil, bir sorgulama dilidir: kullanıcı ne istediğini söyler, nasıl yapılacağını söylemez. C gibi bir dilde veri yapılarını ve algoritmaları kendiniz tanımlamanız gerekir. SQL'de ise 3-4 satırlık, en kapsamlısı belki 20 satırlık bir cümleyle çok iş yapılır. Arka planda sunucu cümlenin sözdizimsel ve anlamsal analizini yapar, onu değerlendirir ve bir yürütme planı çıkarır; kullanıcı bunlardan habersizdir.

Kullanıcı verinin nasıl yerleştirildiğiyle ve ona nasıl erişildiğiyle ilgilenmez. Böylece ilişkisel model, önceki derslerde anlatılan fiziksel ve mantıksal veri bağımsızlığını başarıyla sağlar. Bilgisayar bilmeyen biri bile basit SQL yazabilir.

### 7.3 Tarihçe

Model, IBM Research'te Edgar F. Codd tarafından 1970'te yayımlanan bir makaleyle tanımlandı ve Codd ACM Turing Ödülü'nü aldı. O dönemde System R ve Ingres gibi ilk ilişkisel sistemler geliştirildi. Hoca, bölümde kullanılan PostgreSQL'in kökeninin Ingres'e dayandığını ve bu eski sistemlerin C ile yazıldığını söyledi.

> **Ders sonrası not:** Hoca önce modelin 1981'de, sonra ödülün "80'de" alındığını söyledi. Codd'un makalesi 1970 tarihlidir ("A Relational Model of Data for Large Shared Data Banks"); Turing Ödülü'nü 1981'de almıştır. Model, ders tarihi itibarıyla yaklaşık 50 yıllıktır.

> **Ek bilgi (derste anlatılmadı):** PostgreSQL'in adı, Ingres'in ardından Berkeley'de başlatılan "Post-Ingres" (POSTGRES) projesinden gelir. Yani PostgreSQL, Ingres'in yeniden adlandırılmış hali değil, onu izleyen ayrı bir projedir.

## 8. İlişkisel modelin temel kavramları

### 8.1 İlişki, satır ve sütun

İlişkisel veri modeli ilişki (relation) kavramı üzerine kurulmuştur. İlişki, özünde matematiksel bir kavram olan küme (set) üzerine bina edilmiştir. Slayta göre (ekrandan, 01:30:00) ilişkisel yaklaşımın gücü, ilişkiler teorisi ve biçimsel temeller üzerine oturmasından gelir. Pratikte SQL tabanlı standart bir model vardır, ama biçimsel model ile pratik model arasında önemli farklar bulunur. Biçimsel modelin tamamen gerçeklenmesi oldukça zor ve nadirdir; bu yüzden veritabanı ürünleri birbirinden farklıdır. Kullanıcı veritabanındaki bütün veri ve bağıntıları tablolar (çizelgeler) biçiminde görür. Kavramsal tasarımdaki her varlık ve her bağıntı tabloya dönüşür, tablolar da diskteki dosyalar olur.

Slayttaki tanımlar (ekrandan, 01:35:00):

- İlişkisel model veriyi ilişkiler topluluğu olarak modeller.
- İlişki (relation), iki boyutlu bir değerler tablosudur.
- İlişkide bir satır kümesi vardır; satırlara tuple (çoklu) da denir.
- Satır tekrarına izin verilmez. Satırlar bir küme oluşturduğu için sıralı olmaları gerekmez.
- Her satırdaki veri elemanları belirli gerçekleri, yani bir nesneyi ya da bağıntıyı gösterir.
- Her kolon bir niteliği gösterir; kolon başlığı o kolondaki verinin anlamını belirtir.
  - Nitelik yalın değer içermelidir; çok değerli niteliğe izin yoktur.
  - Her nitelik bir tanım kümesinin (domain, type) elemanlarından bir değer alır.
  - Niteliklerin satır içindeki sırası önemli değildir: <0,a> satırı <a,0> ile aynıdır, yeter ki değerin hangi niteliğe ait olduğu belli olsun.

Formal modelde satırlar kümedir ve tekrar etmez. Gerçek sistemlerde ise bir tabloya aynı satır birden çok kez girilebilir, anahtar tanımlamak zorunlu değildir. Bu yapıya bag (torba) denir; gerçek veritabanları bag esaslıdır.

### 8.2 Atomik değer ve çok değerli nitelik

Formal tanıma göre adres gibi alt parçalar içeren bir değer pek uygun değildir, ama gerçek hayatta şehir, mahalle ve apartman genellikle tek bir alana yazılır. Benzer şekilde arabanın renkleri gibi çok değerli bir nitelik tek bir alana "kırmızı, beyaz, siyah" diye yazılabilir. Sonra veritabanı dışında bir metin işleyiciyle ayrıştırılabilir, ama bu formal modelin dışına çıkmaktır. ER'de çok değerli olarak çizilen nitelik, ilişkisel modele dönüşürken farklı biçimde, büyük ihtimalle ayrı bir tabloyla ifade edilecektir; bu dönüşümler ileride görülecek.

### 8.3 Terimler

Tablo, ilişki (relation) ve çizelge aynı anlamdadır. Satır = tuple = row; sütun = nitelik = attribute = column. Hoca, ilişkisel modelde her şeyin aslında bir "ilişki" olduğunu, ama bunun ER'deki bağıntıyla karışmaması için daha çok "tablo" dendiğini söyledi.

### 8.4 NULL

Bazı nitelik değerleri NULL olabilir. NULL tam anlamıyla belirsizlik demektir: değer o satır için geçerli olmayabilir (örneğin bir çalışanın ofis numarası olmayabilir) ya da var olup bilinmiyor olabilir. Var olup olmadığı da, varsa değeri de bilinmez.

Bu yüzden bir NULL başka bir NULL'a eşit değildir. "NULL = NULL?" sorusunun cevabı ne True ne False'tur; yine NULL'dur, çünkü iki tanımsızın karşılaştırılması tanımsız bir sonuç verir.

### 8.5 Tablonun anahtarı

Varlık kümelerinde olduğu gibi her tablonun da satırları tek tek ayırt edebilecek bir anahtarı olmalıdır. Anahtar ya niteliklerden belirlenir ya da yapay olarak eklenir. Kavramsal tasarım tam yapıldıysa anahtarlar ilişkisel modele geçerken zaten bellidir; birden çok anahtar varsa burada yalnız birincil anahtar seçimi yapılır.

### 8.6 Şema ve derece

Slayttaki tanımlar (ekrandan, 01:40:00):

- Bir ilişki şeması $R(A_1, A_2, \dots, A_n)$ biçiminde gösterilir. $R$ ilişki adı, $A_1, \dots, A_n$ nitelikleridir.
- İlişkinin derecesi, şemadaki nitelik sayısıdır.
- Örnek: CUSTOMER(Cust-id, Cust-name, Address, Phone#). İlişki adı CUSTOMER, derecesi 4.
- İlişki bir tuple kümesidir. Bir tuple, açılı parantez içinde yazılan sıralı bir değerler kümesidir ve her değer uygun domainden gelir.
- CUSTOMER ilişkisindeki bir satır 4-tuple'dır, yani dört değerden oluşur: müşteri numarası, ad, adres ve telefon.

Hoca "4-tuple" ifadesinin dört tane tuple değil, dört değerden oluşan tek bir tuple demek olduğunu vurguladı. Normalizasyon konusu bu dönem dersten çıkarıldığı için formal gösterimler sınırlı kullanılacaktır.

### 8.7 Domain

Domain, bir niteliğin veri tipi ile formatının birlikte tanımıdır; veri tipi tek başına daha dar bir kavramdır. Örnekler:

- Telefon numarası: ondalık rakamlardan oluşan, 10 basamaklı bir değer.
- Tarih: veri tipi DATE, ama format da belirtilmelidir (yıl-ay-gün mü, gün-ay-yıl mı).
- Müşteri adı: `VARCHAR(25)`. Tip VARCHAR, format en fazla 25 karakter. Daha uzun bir ad girilirse sistemin ayarına göre ya reddedilir ya da yalnız ilk 25 karakteri kaydedilir. 10 karakterlik bir ad girildiğinde kalan 15 baytın boş kalıp kalmaması fiziksel gerçeklemeye bağlıdır.

Nitelik adları, niteliğin tablodaki rolünü anlatacak biçimde verilmelidir. Tablo ve nitelik adları x, y, z gibi olursa sorgulayanlar ve diğer kullanıcılar için anlam taşımaz.

## 9. Formal tanımlar, durum ve kartezyen çarpım

Bir ilişkinin durumu (state, instance), onun belli bir andaki gerçek değeridir; uçuş örneğindeki "instance" kavramına benzer. Formal olarak durum, niteliklerin domainlerinin kartezyen çarpımının bir alt kümesidir.

Slayttaki tanımlar (ekrandan, 02:00:00):

- $r(R) \subset dom(A_1) \times dom(A_2) \times \dots \times dom(A_n)$
- $R(A_1, \dots, A_n)$ ilişkinin şemasıdır.
- $r(R)$, R'nin belirli bir durumudur ("value" ya da "population"); bir tuple kümesidir: $r(R) = \{t_1, t_2, \dots, t_n\}$, her $t_i$ bir n-tuple'dır.
- $t_i = \langle v_1, v_2, \dots, v_n \rangle$, her $v_j \in dom(A_j)$.

**Hocanın sözlü örneği:** R tablosunun X ve Y nitelikleri olsun; X'in domaininde 10, Y'nin domaininde 20 farklı değer bulunsun.

- Olası bütün satırlar kartezyen çarpımdır: $10 \times 20 = 200$ kombinasyon.
- Herhangi bir durum bu 200 kombinasyonun bir alt kümesidir: 0 satır, 40 satır, 80 satır olabilir.
- Satırlar küme olduğu için tekrar edemez. Bu yüzden tablo en fazla 200 satırlık olabilir.

**Slayttaki örnek** (ekrandan, 02:00:00):

- Verilen: $dom(A_1) = \{0, 1\}$, $dom(A_2) = \{a, b, c\}$.
- Kartezyen çarpım: $\{\langle 0,a\rangle, \langle 0,b\rangle, \langle 0,c\rangle, \langle 1,a\rangle, \langle 1,b\rangle, \langle 1,c\rangle\}$, yani $2 \times 3 = 6$ olası satır.
- Olası bir durum: $r(R) = \{\langle 0,a\rangle, \langle 0,b\rangle, \langle 1,c\rangle\}$. Üç tane 2-tuple içerir. Tablonun derecesi 2 olduğu için her biri 2-tuple'dır.

Bütün değerler atomik (bölünemez) kabul edilir. Bilinmeyen ya da o tuple için uygulanamayan değerleri göstermek için özel NULL değeri kullanılır.

Hoca NULL'un istenen bir şey olmadığını ekledi. Bir tabloda çok fazla NULL varsa tasarımda bir hata akla gelmelidir. Sık görülen iki neden şunlardır:

- Özelleştirme yapılmamıştır. Yalnız bazı alt varlıklar için anlamlı olan nitelikler bütün varlıklar için tanımlanmıştır. Özelleştirme yapılsaydı her nitelik yalnız ilgili alt varlıkta tanımlanır ve NULL olmazdı.
- Bağıntıda kısmi katılım vardır. Bağıntıya katılmayan birçok varlık için ilgili alanlar NULL olur.

Bu durumlarda ya tasarım iyileştirilir ya da NULL kaçınılmaz olarak kabul edilir.

Gösterim: bir $t$ tuple'ının $A_i$ niteliğinin değeri $t[A_i]$ ya da $t.A_i$ ile gösterilir. Hoca bunu C'deki yapıların (struct) alanlarına nokta ile erişilmesine benzetti.

### 9.1 Veritabanı şeması

Bir küçük dünyadaki tablo şemalarının bir araya gelmesiyle veritabanı şeması oluşur: $S = \{R_1, R_2, \dots, R_n\}$. Derslerde iki örnek veritabanı kullanılacak: COMPANY (şirket) ve öğrenci kayıt veritabanı.

COMPANY şeması tabloları, nitelikleri ve anahtarları gösterir. Yabancı anahtarlar ise oklarla gösterilir, örneğin DEPARTMENT'taki Dno'nun ve Mgr_ssn'nin EMPLOYEE.Ssn'ye işaret etmesi. EMPLOYEE'nin anahtarı Ssn'dir; DEPT_LOCATIONS'ın anahtarı iki nitelikten oluşur. Bu anahtarların ER'den nasıl çıkarıldığı dönüşüm kurallarında görülecek.

### 9.2 Formal ve informal terimler

| Informal terim (pratik) | Formal terim |
|---|---|
| Tablo (table) | İlişki (relation) |
| Kolon başlığı | Nitelik (attribute) |
| Kolondaki bütün olası değerler | Domain |
| Satır (row) | Tuple |
| Tablo tanımı | İlişki şeması (schema) |
| Doldurulmuş tablo | İlişkinin durumu (state) |

Domain'e örnek olarak TC kimlik numarası tartışıldı: 11 rakamdan oluşur ve her basamakta 0-9 arası rakam bulunur. Bir öğrenci, numaraların bir kontrol formülüne göre üretildiğini, dolayısıyla bütün sayıların geçerli olmadığını hatırlattı; hoca bunun olabileceğini söyledi.

> **Ders sonrası not:** Sınıfta olası değer sayısı "11 üzeri 10" diye geçti. 11 ondalık basamakla en çok $10^{11}$ farklı değer yazılabilir. Gerçek domain, kontrol basamakları nedeniyle büyük olasılıkla bundan daha küçüktür.

## 10. İlişkisel modelde kısıtlar

Model, modellenen küçük dünyanın kısıtlarından oluşur. Slayttaki tanım (ekrandan, 02:05:00): "Kısıtlar, bütün geçerli ilişki durumlarında sağlanması gereken koşullardır."

İlişkisel modelde üç ana kısıt türü vardır:

- Anahtar kısıtı (key constraint)
- Varlık bütünlük kısıtı (entity integrity constraint)
- İma bütünlük kısıtı (referential integrity constraint)

Bunlara ek olarak:

- **Domain kısıtı:** Bir tuple'daki her değer, niteliğinin domaininden gelmelidir ya da izin veriliyorsa NULL olmalıdır. Örneğin yaş integer olabilir, ama ayrıca 0 ile 100 arasında olacak diye bir kısıt konabilir.
- **Semantik kısıtlar** (iş kuralları, business rules): O küçük dünyanın anlamına ve bağlamına özgüdür. Öğrenci veritabanından örnekler: harcını yatırmamış öğrenci kayıt yapamaz; ön koşul dersini geçmemiş öğrenci o dersi alamaz. Bu kurallar başka bir küçük dünyaya taşınamaz.

> **Hocanın vurgusu:** Anahtar kısıtı, varlık bütünlük kısıtı ve ima bütünlük kısıtı adlarını ve tanımlarını mutlaka bilin. Bunlar sınavlarda sorulur: "burada hangi kısıt ihlal ediliyor?" gibi. Tanımlar karmaşık değildir, ama çoğu zaman yerine oturmaz.

Özetle: anahtar kısıtı her tabloda satırları ayırt eden bir anahtar olmasını, varlık bütünlük kısıtı bu anahtarın NULL olmamasını, ima bütünlük kısıtı ise tabloların birbirine geçerli biçimde başvurmasını ister.

## 11. Anahtar kısıtı: süper anahtar, anahtar, aday ve birincil anahtar

### 11.1 Tanımlar

Slayttaki tanımlar (ekrandan, 02:15:00):

- **Süper anahtar (superkey):** R'nin öyle bir nitelik kümesi SK'dir ki, geçerli hiçbir $r(R)$ durumunda iki tuple SK için aynı değere sahip olmaz. Yani farklı $t_1, t_2$ için $t_1[SK] \neq t_2[SK]$ olur ve bu her geçerli durumda sağlanmalıdır.
- **Anahtar (key):** Minimal süper anahtardır. Anahtar K'den herhangi bir nitelik çıkarılırsa kalan küme artık süper anahtar değildir, yani teklik özelliğini kaybeder.

Süper anahtar gevşek bir tanımdır: satırları ayırt etmesi yeter. Anahtar ise bunu en az sayıda nitelikle yapar. Örneğin üç nitelikten oluşan bir küme minimal süper anahtarsa, bu niteliklerden herhangi biri çıkarıldığında küme anahtar olma özelliğini kaybeder.

Bir tabloda birden çok minimal süper anahtar olabilir: biri iki, biri üç, biri dört nitelikten oluşabilir. Bütün minimal süper anahtarlara **aday anahtar** (candidate key) denir. Bunlardan biri seçilir ve **birincil anahtar** (primary key) olur.

Hangi aday anahtar seçilmeli? Genel kural en küçüğünü, yani en az nitelikli olanı seçmektir. Fiziksel tasarım birincil anahtar üzerine kurulur ve küçük anahtarın takibi daha kolaydır; bu, veritabanı performansını doğrudan etkiler. Seçimi veritabanı tasarımcısı ya da yöneticisi yapar.

> **Hocanın vurgusu:** Bu derste çok matematik yok, ama mantıksal düşünme var. Tanımlar ilk bakışta kolay görünür, örneklendirmeye kalkınca zorlaşır. Tanımları iyice anlayıp örneklerle pekiştirmek gerekir, çünkü ilişkisel cebir ve SQL bu tanımlar üzerine kurulacak.

### 11.2 CAR örneği

CAR(State, Reg#, SerialNo, Make, Model, Year) şeması (ekrandan, 02:15:00):

1. **Bir süper anahtar:** Tablo güçlü bir varlıktan geliyorsa bütün nitelikler birlikte satırları ayırt eder. {State, Reg#, SerialNo, Make, Model, Year} bir süper anahtardır, hatta gerekenden fazladır. İçinde kayıt numarası ve seri numarası olduğu için aynı değerlere sahip ikinci bir satır olamaz.
2. **Birinci anahtar {State, Reg#}:** Kayıt numaraları bir eyalet (şehir) içinde tektir, ama farklı eyaletlerde tekrar edebilir; her şehrin numaraları 1'den başlayabilir. State çıkarılırsa Reg# farklı şehirlerde tekrar eder. Reg# çıkarılırsa State binlerce kez tekrar eder. İkisi birlikte tekrar etmez, yani küme minimaldir. Hoca bunu, zayıf varlıklarda anlatılan "her lisede numaraların yeniden başlaması" örneğine benzetti.
3. **İkinci anahtar {SerialNo}:** Seri numarası bütün dünyadaki arabalar için tektir, bilgisayarlardaki MAC adresi ya da fabrika çıkış seri numarası gibi. Tek nitelikli olduğu için açıkça minimaldir.
4. Make, Model ve Year anahtar olamaz; aynı yıl aynı modelden çok sayıda araç üretilir.
5. Böylece iki aday anahtar vardır. Daha küçük olan SerialNo birincil anahtar seçilir.

Slayttaki genel sonuçlar:

- İki anahtar da aynı zamanda CAR'ın süper anahtarıdır.
- {SerialNo, Make} bir süper anahtardır, ama anahtar değildir, çünkü minimal değildir.
- Her anahtar bir süper anahtardır; tersi doğru değildir.
- Bir anahtarı içeren her nitelik kümesi süper anahtardır.
- Minimal bir süper anahtar aynı zamanda bir anahtardır.
- {Make, Model} ya da {Make, Model, Year} süper anahtar bile değildir.

> **Ders sonrası not:** Hoca "Make" niteliğini fabrika üretim tarihi diye yorumladı. Elmasri/Navathe'deki CAR örneğinde Make üretici markadır (Ford, Toyota gibi; ekrandan, 02:25:00). Sonuç değişmez: Make anahtar değildir.

**Soru:** Süper anahtarı, içinde anahtarın da bulunduğu herhangi bir kombinasyon diye anlamıştım. Bu kümeye Model'i de eklesem yine süper anahtar olur mu? **Cevap:** Evet. Anahtar olma özelliğini kaybeder, ama süper anahtar olarak kalır.

Ön koşul olarak tablonun güçlü bir varlıktan geldiği varsayıldı. Bütün nitelikler birlikte bile satırları ayırt etmiyorsa varlık zayıftır. O zaman güçlü varlığın anahtarı ile ayırt edici nitelik birlikte kullanılır.

**Soru:** Diyagramlarda süper anahtar ile anahtarın gösterimi farklı mı? **Cevap:** ER diyagramında yalnız altı çizilir; bu, niteliğin minimal süper anahtar (anahtar) olduğunu gösterir. ER'de birden çok niteliğin altı çizili olabilir, çünkü bütün anahtarlar belirtilir. İlişkisel tablo tanımında ise yalnız seçilen birincil anahtarın altı çizilir. `CREATE TABLE` komutunda da örneğin `PRIMARY KEY (ID)` diye yazılır.

### 11.3 Birincil anahtarın rolü

Slayttaki ifadeler (ekrandan, 02:25:00):

- Bir ilişkinin birden çok aday anahtarı varsa biri keyfî olarak birincil anahtar seçilir ve altı çizilir. CAR(State, Reg#, <u>SerialNo</u>, Make, Model, Year) şemasında SerialNo seçilmiştir.
- Birincil anahtar değeri ilişkideki her tuple'ı tek olarak tanımlar ve tuple'ın kimliğini oluşturur.
- Bir tuple'a başka bir tuple'dan başvurmak için de kullanılır. Bu yüzden teklik özelliği başka tablolardan başvuru için de önemlidir.
- Genel kural en küçük aday anahtarın seçilmesidir, ama bu her zaman uygulanamaz; seçim bazen özneldir. Örneğin tek nitelikli birden çok aday anahtar varsa biri seçilir.

Slayttaki CAR tablosunun (Figure 5.4) iki aday anahtarı License_number ve Engine_serial_number'dır; tablodaki örnek değerler bunların her satırda farklı olduğunu gösterir.

Tabloda hiç aday anahtar bulunamıyorsa ve varlık zayıf yapılmak istenmiyorsa, yani başka bir varlığa bağlanmak istenmiyorsa, yapay bir anahtar (örneğin sıra numarası) eklenebilir. Bu yanlış değildir, veritabanı doğru çalışır. Ancak her birincil anahtarın takibi sisteme yük getirdiği için, işi zayıf varlıkla görebilmek sistem yükü açısından daha iyidir.

## 12. Varlık bütünlük kısıtı

Varlık bütünlük kısıtına göre birincil anahtarın hiçbir niteliği NULL olamaz. Burada anahtar denince birincil anahtar kastedilir; süper anahtar pratikte işe yaramaz.

Gerekçe şudur: birincil anahtar kolonunda bütün değerler farklı olsun, ama bir tanesi NULL olsun. İkinci bir NULL eklendiğinde ikisinin farklı olup olmadığı bilinemez, karşılaştırmanın sonucu da NULL'dur. Bu belirsizliği ortadan kaldırmak için birincil anahtar NULL içeremez. Birincil anahtar birden çok nitelikten oluşuyorsa bu niteliklerin hiçbiri NULL olamaz.

Slayttaki formal ifade: S şemasındaki her ilişki şemasının birincil anahtar nitelikleri, R'nin hiçbir tuple'ında NULL olamaz.

Birincil anahtarın parçası olmayan nitelikler de NULL alamayacak şekilde kısıtlanabilir (`NOT NULL`). Örneğin doğum tarihi: kayda geçen her kişinin bir doğum tarihi vardır, bu yüzden NOT NULL konabilir. Ama bu, doğum tarihinin tek olmasını, yani anahtar olmasını gerektirmez. Tekliği istenen anahtar dışı nitelikler için ayrıca `UNIQUE` kısıtı kullanılır.

## 13. İma (referans) bütünlük kısıtı

### 13.1 Tanım

Önceki kısıtlar tek bir tabloyla ilgilidir. İma bütünlük kısıtı ise iki tablo arasındadır. ER'deki bağıntılar ilişkisel modelde yabancı anahtarlar olarak şekillenir. Başvuran tablo (referencing relation, $R_1$) ile başvurulan tablo (referenced relation, $R_2$) vardır.

Slayttaki ifadeler (ekrandan, 02:30:00):

- $R_1$'deki tuple'ların FK (yabancı anahtar) nitelikleri, $R_2$'nin PK (birincil anahtar) niteliklerine başvurur.
- $t_1[FK] = t_2[PK]$ ise $R_1$'deki $t_1$ tuple'ı $R_2$'deki $t_2$ tuple'ına başvurur.
- İma bütünlük kısıtı, ilişkisel şemada $R_1.FK$'den $R_2$'ye yönlü bir okla gösterilebilir.
- **Kısıtın ifadesi:** $R_1$'deki yabancı anahtar kolonunun (ya da kolonlarının) değeri şunlardan biri olabilir:
  - $R_2$'deki mevcut bir birincil anahtar değeri, ya da
  - NULL. Bu ikinci durumda FK, $R_1$'in kendi birincil anahtarının parçası olmamalıdır.

Yabancı anahtara ayrıca NOT NULL konmuşsa NULL olamaz.

### 13.2 Mantıksal bağlantı

Slayttaki örnek (ekrandan, 02:30:00): STUDENT tablosundaki MajorId kolonu, DEPT tablosundaki DId kolonuna başvurur. İki öğrencinin MajorId değeri 20'dir; DEPT'te DId = 20 olan satır vardır (math).

Hoca bu bağlantının tamamen mantıksal olduğunu vurguladı; arada fiziksel bir işaretçi (pointer) yoktur. Fiziksel tasarımda kayıtlar verimlilik için kolayca yer değiştirebilir. Fiziksel bir bağlantı olsaydı, bir kaydın yeri değiştiğinde ona işaret eden bütün işaretçilerin de güncellenmesi gerekirdi. Bağlantı mantıksal olduğu için bütünlüğü sistem denetlemelidir.

**Örnek:** DEPT'te 1'den 30'a kadar bölüm numaraları olsun. STUDENT tablosundaki 20 değeri 19 yapılırsa, 19 DEPT'te varsa sorun yoktur. Değer 40 yapılırsa DEPT'te 40 olmadığı için ima bütünlük kısıtı ihlal edilir. Sistem bu kısıtı varsayılan olarak denetlemeli ve güncellemeyi reddetmelidir: "40 yok, neye işaret ediyorsun?"

Yabancı anahtarın büyüklüğü, başvurduğu birincil anahtarın büyüklüğüne eşit olmalıdır. Başvurulan tablonun birincil anahtarı iki nitelikten oluşuyorsa yabancı anahtar da iki nitelikten oluşur ve var olan bir anahtar ikilisine işaret etmelidir. Çoğu zaman birincil anahtar tek niteliklidir.

## 14. Semantik kısıtlar, ihlaller ve SQL'de kısıt tanımlama

### 14.1 Semantik kısıt örneği

COMPANY veritabanında çalışanların projeleri ve departmanları izlenir. Slayttaki semantik kısıt örneği: "Bir çalışanın çalıştığı bütün projelerdeki haftalık saat toplamı en fazla 56 olabilir." Böyle bir kural anahtar, varlık bütünlüğü ya da ima bütünlüğü gibi yerleşik kısıtlarla ifade edilemez. Ayrıca bir trigger, fonksiyon ya da saklı yordam (stored procedure) yazmak gerekir. Bunlar SQL'den sonraki konularda görülecek.

### 14.2 İhlal durumunda yapılacaklar

Bir kısıt ihlal edildiğinde sistem şu yollardan birini izleyebilir:

- İşlemi reddeder (reject, restrict) ve kullanıcıya geri döndürür.
- İşlemi yapar, ama kullanıcıyı ihlal hakkında bilgilendirir.
- İhlali düzeltmek için ek güncellemeler tetikler: `CASCADE`, `SET NULL`, `SET DEFAULT`. Bu durumda işlem yapılır, tutarlılık için arka planda zincirleme başka işlemler de yapılır.
- Hatayı düzeltecek, kullanıcının tanımladığı rutinleri çalıştırır.

SQL ile şu kısıtlar tanımlanabilir:

- `NOT NULL`: niteliğin NULL olamayacağı.
- `PRIMARY KEY`: birincil anahtar.
- `UNIQUE`: birincil anahtar olmayan bir nitelik ya da nitelik grubunun tekliği. Birincil anahtar zaten tek olduğu için ayrıca UNIQUE yazmaya gerek yoktur.
- `FOREIGN KEY ... REFERENCES ...`: yabancı anahtar.

### 14.3 COMPANY şemasındaki kısıtlar

Slayttaki COMPANY ilişkisel şema diyagramı (ekrandan, 02:40:00), metin olarak (altı çizili nitelikler birincil anahtardır):

- EMPLOYEE(Fname, Minit, Lname, <u>Ssn</u>, Bdate, Address, Gender, Salary, Super_ssn, Dno)
- DEPARTMENT(Dname, <u>Dnumber</u>, Mgr_ssn, Mgr_start_date)
- DEPT_LOCATIONS(<u>Dnumber</u>, <u>Dlocation</u>)
- PROJECT(Pname, <u>Pnumber</u>, Plocation, Dnum)
- WORKS_ON(<u>Essn</u>, <u>Pno</u>, Hours)
- DEPENDENT(<u>Essn</u>, <u>Dependent_name</u>, Gender, Bdate, Relationship)
- Yabancı anahtar okları:
  - Super_ssn, Mgr_ssn, WORKS_ON.Essn, DEPENDENT.Essn → EMPLOYEE.Ssn
  - Dno, DEPT_LOCATIONS.Dnumber, Dnum → DEPARTMENT.Dnumber
  - Pno → PROJECT.Pnumber

Slayta göre her ilişki şeması bir nitelik adları satırı olarak gösterilir, ilişkinin adı üstüne yazılır, birincil anahtarın altı çizilir ve yabancı anahtar, başvurulan tabloya yönlü bir okla gösterilir.

Bu şemadaki kısıtlar:

- **Anahtar kısıtı:** Ssn, EMPLOYEE'de tekrar edemez. DEPT_LOCATIONS'ta (Dnumber, Dlocation) ikilisi tekrar edemez; örneğin 100 numaralı departmanın İstanbul konumu iki kez girilemez.
- **Varlık bütünlüğü:** Ssn NULL olamaz. Dnumber ve Dlocation da birincil anahtarın parçası oldukları için NULL olamaz. Aynı şekilde DEPENDENT'ta Essn ve Dependent_name NULL olamaz.
- **İma bütünlüğü:** Super_ssn'in değeri EMPLOYEE'deki Ssn değerlerinden biri ya da NULL olmalıdır. Yabancı anahtar normalde NULL olabilir. Ancak DEPT_LOCATIONS.Dnumber hem yabancı anahtardır hem birincil anahtarın parçasıdır; varlık bütünlüğü nedeniyle NULL olamaz. WORKS_ON'daki Essn ve Pno da ikisi birlikte birincil anahtarı oluşturduğu için yabancı anahtar olmalarına rağmen NULL olamaz.

Bu şemanın ER diyagramından nasıl çıkarıldığı, dönüşüm kuralları anlatılırken gösterilecek.

### 14.4 CRUD işlemleri ve kısıtlar

Pratikte CRUD diye bilinen işlemler (Create, Read, Update, Delete), formal modeldeki SQL DDL ve DML işlemlerine karşılık gelir. Okuma (retrieve) veritabanını değiştirmez, bu yüzden hiçbir kısıtı ihlal etmez. Ekleme (insert), silme (delete) ve değiştirme (update/modify) ise tabloyu değiştirir. Bu işlemler anahtar, varlık bütünlüğü ve ima bütünlüğü kısıtlarını ihlal edebilir ve sistemin bu ihlallere nasıl cevap vereceği tanımlanmalıdır.

### 14.5 SQL'de kısıtların tanımlanması

Slayttaki SQL kodu (ekrandan, 02:45:00):

```sql
CREATE TABLE DEPT (
  DNAME        VARCHAR(10) NOT NULL,
  DNUMBER      INTEGER     NOT NULL,
  MGRSSN       CHAR(9)     DEFAULT '000',
  MGRSTARTDATE CHAR(9),
  PRIMARY KEY (DNUMBER),
  UNIQUE (DNAME),
  FOREIGN KEY (MGRSSN) REFERENCES EMP
    ON DELETE SET DEFAULT ON UPDATE CASCADE);

CREATE TABLE EMP (
  ENAME    VARCHAR(30) NOT NULL,
  ESSN     CHAR(9),
  BDATE    DATE,
  DNO      INTEGER DEFAULT 1,
  SUPERSSN CHAR(9),
  PRIMARY KEY (ESSN),
  FOREIGN KEY (DNO) REFERENCES DEPT
    ON DELETE SET DEFAULT ON UPDATE CASCADE,
  FOREIGN KEY (SUPERSSN) REFERENCES EMP
    ON DELETE SET NULL ON UPDATE CASCADE);
```

DEPT tablosunda birincil anahtar, UNIQUE ve yabancı anahtar kısıtları tanımlanmış, ayrıca ihlal durumunda yapılacaklar belirtilmiştir:

- `ON DELETE SET DEFAULT`: Başvurulan EMP tablosunda ilgili satır silinirse, yabancı anahtar artık var olmayan bir değere işaret eder, yani ima bütünlüğü ihlal edilir. Bu durumda yabancı anahtar varsayılan değere ('000') çekilir.
- `ON UPDATE CASCADE`: Başvurulan tablodaki anahtar değeri güncellenirse, bu değişiklik zincirleme olarak yabancı anahtara da yansıtılır.

Slayttaki önemli not: Bu iki DDL komutu hiçbir sırayla (önce DEPT sonra EMP ya da tersi) doğrudan çalıştırılamaz. İkisi birbirine başvurur ve bir ima, henüz var olmayan bir tabloya işaret edemez. Bu yüzden ima kısıtları, temel tablolar oluşturulduktan sonra `ALTER TABLE ...` komutuyla eklenir. Aynı durum `DROP TABLE` için de geçerlidir.

> **Ek bilgi (derste anlatılmadı):** Bu sorunun tipik çözümü şudur: önce iki tablo yabancı anahtarsız oluşturulur, sonra örneğin `ALTER TABLE DEPT ADD FOREIGN KEY (MGRSSN) REFERENCES EMP(ESSN);` ile kısıt eklenir. Silerken de önce kısıtlar kaldırılır ya da PostgreSQL'de `DROP TABLE ... CASCADE` kullanılır.

İhlal örneklerinin bu tablolar üzerinden incelenmesi ve ER'den ilişkisel modele dönüşüm kuralları bir sonraki derse kaldı.

## Örnek Sorular

**Soru 1** (ekrandan, 00:05:00): Birden çok oyuncu içeren takımlar arasında, iki takımın yer aldığı oyunlarla ilgili bilgiler tutulmak isteniyor. Bir oyuncu en fazla bir takımın elemanı olabilir. Her oyunda hangi takımın ev sahibi, hangisinin misafir olduğu, oyunun tarihi ve sonucu tutuluyor. Her oyunda takımın hangi oyuncularının yer aldığı izleniyor. ER diyagramını çiziniz.

> **Çözüm (derste tartışılan):** Oyuncu N — ait — 1 Takım; oyuncu tarafı tek çizgi, takım tarafı çift çizgi. Oyun zayıf varlıktır. Takım 1 — ev — N Oyun ve Takım 1 — misafir — N Oyun tanımlayıcı bağıntılardır; oyun tarafları çift çizgi, takım tarafları tek çizgidir. Skorlar bu bağıntılarda tutulur. Oyunun ayırt edici niteliği tarihtir; anahtarı (ev sahibi takım, misafir takım, tarih) olur. Oyuncu M — oynar — N Oyun bağıntısı, o maçta oynayanları tutar.

**Soru 2** (ekrandan, 00:30:00): Bir banka hesabına ait işlemler hakkında işlem zamanı (gün, saat), işlem tipi ve miktar bilgileri tutuluyor. Bu olayı izleyen ER diyagramını çiziniz.

> **Çözüm (slayttan):** Hesap 1 — ait — N İşlem; İşlem zayıf varlıktır. Kısmi anahtar (gün, saat) olur. Bu çözüm, aynı hesapta aynı saat içinde ikinci bir işlem yapılmamasına dayanır. Koşul kalkarsa kısmi anahtar (gün, saat, saniye) olur. Aynı hesapta aynı saniyede de işlem olabiliyorsa yapay bir işlem numarası gerekir.

**Soru 3** (derste sözlü, 01:13:15–01:14:35; diyagram ekrandan, 01:15:00): Üniversite veritabanında (Figure 4.7) bir RESEARCH_ASSISTANT'ın Rank niteliği olabilir mi? Bir TEACHING_ASSISTANT'ın Salary niteliği olabilir mi?

> **Çözüm (derste verilen):** RESEARCH_ASSISTANT'ın Rank'i olamaz, çünkü STAFF, FACULTY ve STUDENT_ASSISTANT ayrıktır ve Rank yalnız FACULTY'ye aittir; aynı nedenle Position da olamaz. TEACHING_ASSISTANT'ın Salary'si olabilir, çünkü STUDENT_ASSISTANT üzerinden EMPLOYEE'nin niteliklerini miras alır. Ayrıca STUDENT'tan Major_dept'i alır, kendi niteliği de Course'tur.

**Soru 4** (derste sözlü, 01:06:22): Örnek 9'da maaşlı bir çalışan bir sendikaya (TRADE_UNION) üye olabilir mi?

> **Çözüm (derste verilen):** Olamaz. SALARIED_EMPLOYEE ile HOURLY_EMPLOYEE ayrıktır ve BELONGS_TO bağıntısı yalnız HOURLY_EMPLOYEE için tanımlıdır.

**Soru 5** (derste sözlü, 02:11:35; şema ekrandan, 02:15:00): CAR(State, Reg#, SerialNo, Make, Model, Year) tablosu için bir süper anahtar, anahtarlar (aday anahtarlar) ve birincil anahtar belirleyiniz.

> **Çözüm (derste verilen):** Bütün nitelikler birlikte bir süper anahtardır. Anahtarlar, yani minimal süper anahtarlar, {State, Reg#} ve {SerialNo}'dur; ikisi aday anahtardır. Daha küçük olan {SerialNo} birincil anahtar seçilir. {SerialNo, Make} süper anahtardır, ama anahtar değildir. {Make, Model} süper anahtar değildir.

**Soru 6** (ekrandan, 02:00:00): $dom(A_1) = \{0,1\}$ ve $dom(A_2) = \{a,b,c\}$ olan $R(A_1, A_2)$ için bütün olası tuple'ları ve olası bir durumu yazınız.

> **Çözüm (slayttan):** $dom(A_1) \times dom(A_2) = \{\langle 0,a\rangle, \langle 0,b\rangle, \langle 0,c\rangle, \langle 1,a\rangle, \langle 1,b\rangle, \langle 1,c\rangle\}$, yani 6 tuple. Olası bir durum $r(R) = \{\langle 0,a\rangle, \langle 0,b\rangle, \langle 1,c\rangle\}$'dir; bu üç tane 2-tuple içerir.

**Soru 7** (derste sözlü, 02:40:59): COMPANY şemasında DEPT_LOCATIONS.Dnumber yabancı anahtar olduğu için NULL olabilir mi?

> **Çözüm (derste verilen):** Olamaz. Dnumber, (Dnumber, Dlocation) birincil anahtarının bir parçasıdır ve varlık bütünlük kısıtı, birincil anahtar niteliklerinin NULL olmasını yasaklar. Super_ssn gibi birincil anahtarın parçası olmayan bir yabancı anahtar ise NULL olabilir.

## Dersin Toparlaması

Dersin ilk yarısında ER tasarımı örneklerle pekiştirildi. Futbol ve banka örnekleri, nitelikler anahtar olmaya yetmediğinde yapay anahtar eklemeden önce zayıf varlık çözümünün nasıl arandığını gösterdi. Uçuş veritabanı, planlanan ve gerçekleşen durumları ayıran büyük ölçekli bir tasarımın zayıf varlık zinciriyle nasıl kurulduğunu gösterdi. Çalışan, parça ve üniversite örneklerinde ayrık/örtüşen ve tam/kısmi özelleştirme, nitelik mirası ve bağıntıların ilgili alt sınıfa bağlanması incelendi. Müzik örneği ise UML gösterimi ve üçlü bağıntıyla küçük dünyaların parça parça modellenmesini gösterdi.

İkinci yarıda ilişkisel modele geçildi. İlişki, tuple, nitelik, domain, şema, derece ve durum kavramları tanımlandı. Bir durumun, domainlerin kartezyen çarpımının alt kümesi olduğu gösterildi; NULL'un anlamı ve sorunları tartışıldı. Ardından modelin üç temel kısıtı işlendi: süper anahtar, anahtar, aday anahtar ve birincil anahtar ile anahtar kısıtı; birincil anahtarın NULL olamayacağını söyleyen varlık bütünlüğü; yabancı anahtarın mevcut bir birincil anahtar değerine işaret etmesini ya da NULL olmasını isteyen ima bütünlüğü. Semantik kısıtlar, ihlal durumunda yapılacaklar ve bunların SQL'de nasıl tanımlandığı gösterildi. Bir sonraki derste ihlal örnekleri ve ER'den ilişkisel modele dönüşüm kuralları ele alınacak, ardından ilişkisel cebir ve SQL'e geçilecek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
