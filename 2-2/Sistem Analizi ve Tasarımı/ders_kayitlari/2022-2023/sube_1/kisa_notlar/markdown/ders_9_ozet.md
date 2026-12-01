# Ders 9 Çalışma Özeti

## Genel Konular

- Tasarım aşamasının tekrarı: genel tasarım ve ayrıntılı tasarım
  - Genel tasarımda donanım altyapısı hazırlanır ve yazılımın planı (modüller) çıkarılır. Klasik yaklaşımda yapı diyagramı, nesneye yönelik yaklaşımda ardışıl (sequence) diyagram ve tasarım sınıf diyagramı kullanılır; sürekli saklanacak veri için ER diyagramı oluşturulur.
  - Ayrıntılı tasarımın kapsamı: çıktı tasarımı, girdi tasarımı, veri tabanı (veri saklama ortamı) tasarımı, program tasarımı ve ara birim tasarımı.
- Çıktı tasarımının hedefleri (ekrandan, 00:10:00)
  - Belirlenen amaca hizmet etme, kullanıcı için anlamlı olma, uygun miktarda olma, çıktıların hangi kullanıcılara dağıtılacağının doğru belirlenmesi, çıktının zamanında sağlanması (günlük, aylık, yıllık ya da koşula bağlı raporlar), doğru çıktı yönteminin (ortamının) seçilmesi.
  - Çıktı, izlenmeyi kolaylaştırmak için alfabetik, kronolojik ya da maliyete göre sıralanabilmeli; kabul edilebilir sınırları (örneğin bir tahlil sonucunda normal değer aralığını) göstermelidir. Grafik çıktılarda renk, ölçek ve işaretler amaca göre seçilir.
- Girdi tasarımı ve kodlama
  - Hedefler: etkinlik, doğruluk, basitlik. Ekran, kullanıcının hata yapmadan ve rahat veri gireceği biçimde hazırlanır.
  - Kodlama: girdi bilgisinin sınıflama, sayma, sıralama ve hesaplamaya uygun olması için kodla tarif edilmesi (örnek: hastalık bilgisi, eğitim düzeyi). Kodlar anlamlı olmalı, kolay değişmemeli, tekrarlanmamalı, birbirine çok benzeyip karışıklığa yol açmamalı.
  - Ekran tasarımında renk kullanımı (ekrandan, 00:05:00): en kolay okunan beş renk grubu sarı üzerine siyah, beyaz üzerine yeşil, beyaz üzerine mavi, mavi üzerine beyaz, siyah üzerine sarı; en zor okunanlar yeşil üzerine kırmızı ve kırmızı üzerine mavi.
- Veri saklama ortamı (veri tabanı) tasarımı (ekrandan, 00:15:00)
  - Veri tasarımında ilk iş, gereksinim analizi aşamasında tanımlanan veri varlıklarının mantıksal gösterimlerinin seçilmesidir.
  - Hedefler: verinin kullanıcı istediği anda kullanılabilir olması, doğru ve uyumlu olması (veri bütünlüğü), güncellemenin etkin yapılabilmesi, bilgi geri çağırmanın amaca uygun ve etkin olması.
  - Veri bütünlüğü: ekleme, silme ve değişikliklerin kayıt altında ve tutarlı olması; örneğin kayıt sırasında donanım arızası olsa bile veri tabanı yönetim sistemi verinin tutarlılığını korumaya yardım eder.
- Kullanıcı ara birim tasarımı (ekrandan, 00:20:00)
  - Kullanıcıyla etkileşim ekranları (bekleme, hata mesajı vb.) aynı yapıda olmalı; etkinlik, hataları azaltma, veri giriş hızını artırma, ergonomi ve kullanıcının alışkanlıklarına uygunluk hedeflenir.
  - Ara birim problemleri: bilginin düzensiz yığınlar hâlinde görünmesi, görevler arası geçişin uyumsuz olması, komut terminolojisinin karmaşık olması, hata mesajlarının açıklayıcı olmaması, el kitaplarının anlaşılmaz derecede karmaşık olması.
- Varlıkların özellikleri: ilişki ve atribüt
  - Varlık (entity): hakkında sürekli bilgi tutulacak şey (öğrenci bilgi sisteminde öğrenci, ders, öğretim üyesi, bölüm).
  - Atribüt: varlık hakkında tutulan tek bir bilgi parçası (öğrenci numarası, ad soyad, bölüm).
  - İlişki: varlıklar arasındaki doğal bağ; iki yönlüdür; sayısal (kardinalite) ve zorunluluk/seçimlik yönü vardır; birli, ikili, üçlü ve n'li olabilir. ER diyagramında üçlü ve n'li ilişkiler ikili ilişkilere dönüştürülür.
- Atribütler ve değerler (ekrandan, 00:25:00)
  - Bir müşteri varlığında bütün müşterilerin aynı atribütleri (müşteri no, ad, soyad, ev telefonu, iş telefonu) vardır; her kayıt bu atribütler için farklı değer alır.
- Veri varlıkları ve nesnelerin karşılaştırılması (ekrandan, 00:30:00)
  - Veri varlıkları işlemlerden ayrıdır: girdi ve çıktı, ayrı işlemler (process 1, 2, 3) tarafından kullanılır, sonuç veri varlığına yazılır. Geleneksel yaklaşımda ER diyagramıyla modellenir, ilişkisel veri tabanıyla gerçekleştirilir.
  - Nesneler veriyi ve bu veriyi işleyen metotları tek birimde sarmalar (encapsulation). İşlemler mesajlarla tetiklenir. Sınıf bir şeyin tipidir, nesne belirli bir örnektir, metotlar nesnenin davranışlarıdır.
- ER diyagramında kardinalite gösterimi (ekrandan, 00:35:00)
  - Birebir, bire çoklu (1:N), çokluya çoklu (N:M) ilişki ve zorunluluk/seçimlik: "tam olarak bir (zorunlu)", "sıfır ya da bir (seçimlik)", "bir ya da çok (zorunlu)", "sıfır ya da çok (seçimlik)".
  - Basit ERD (ekrandan, 00:55:00): bir müşteri sıfır ya da çok sipariş verebilir; bir sipariş tam olarak bir müşteri tarafından verilmiş olmalıdır.
  - Atribütleri gösterilmiş ERD (ekrandan, 00:40:00): Müşteri (Cust number*, Name, Bill address, Home phone, Office phone), Sipariş (Order ID*, Order date, Amount), Sipariş kalemi (Item ID*, Quantity, Price). Yıldız tanımlayıcıyı (anahtarı) gösterir. Müşteri–Sipariş: bir müşteri sıfır ya da çok; Sipariş–Sipariş kalemi: bir siparişte en az bir kalem.
- Birincil ve yabancı anahtar
  - Birincil anahtar (primary key) boş olamaz ve tekrarlanamaz; her varlıkta bulunmalıdır.
  - Yabancı anahtar (foreign key) başka bir varlığın anahtarıdır, varlıklar arası bağlantıyı sağlar (siparişteki müşteri numarası gibi).
- Sınıf diyagramı tekrarı
  - Genelleştirme/özelleştirme hiyerarşisi (motorlu taşıt: kamyon, araba, traktör), bütün-parça (aggregation) ilişkisi (ekrandan, 00:45:00: bilgisayar ile işlemci, ana bellek, disk, klavye, monitör).
  - Sınıf sembolü: sınıf adı, atribütler, metotlar.
  - Banka hesabı sınıf diyagramı (ekrandan, 00:50:00): Customer 1 — 0..* Account; Account'tan SavingsAccount ve CheckingAccount kalıtımla türer (genelleştirme oku).
  - Kursa kayıt örneği: öğrenci ile ders grubu arasında iki yönde de sıfır ya da çok ilişkisi ve kayıtla ilgili not bilgisini tutan bir ara (ilişki) sınıfı.
- Chen notasyonu ile ER diyagramı (ekrandan, 01:15:00)
  - Varlıklar dikdörtgen, ilişki (fiil) eşkenar dörtgen, atribütler elips; birincil anahtar altı çizili.
  - Öğrenci–Dersler çokluya çoklu ilişkisi, araya "Notlar" ilişki tablosu (vize, final atribütleriyle) konarak çözülür.

## Hocanın Özellikle Vurguladığı Kısımlar

- Çokluya çoklu ilişki doğrudan bırakılmaz
  - Araya bir ilişki tablosu yerleştirilerek iki adet bire çoklu ilişkiye indirgenir. İlişki tablosu, iki varlığın birincil anahtarlarını yabancı anahtar olarak ve ilişkinin kendi atribütlerini (vize, final notu) içerir.
- Birincil anahtar ve yabancı anahtar doğru yerleştirilmeli
  - Veri tabanı denince ilk akla gelmesi gereken kavramlar; uygulamalarda (projelerde) doğru yerleştirilmeleri gerekir.
- ER diyagramının tek bir gösterimi yoktur
  - Kaz ayağı (crow's foot) gösterimi, Chen gösterimi, ilişki çizgisine 1/N/M yazma ya da fiil adı yazma gibi farklı gösterimler vardır. Chen gösterimi daha çok öğretimde kullanılır. Projede hangi gösterim kullanılacağı serbesttir.
- "Büyük üçgen ok" genelleştirmedir
  - Alttan yukarı bakıldığında genelleştirme, üstten aşağı bakıldığında alt sınıfların üst sınıfın özelliklerini devralması (kalıtım) görülür.

## Kısa Tekrar Notları

- Ayrıntılı tasarım: çıktı, girdi, veri tabanı, program, ara birim tasarımı.
- Girdi hedefleri: etkinlik, doğruluk, basitlik; kodlama sınıflama ve saymayı kolaylaştırır.
- Veri tabanı tasarım hedefleri: kullanılabilirlik, doğruluk ve bütünlük, etkin güncelleme, etkin geri çağırma.
- Varlık = hakkında bilgi tutulan şey; atribüt = tek bilgi parçası; ilişki = varlıklar arası bağ.
- Kardinalite: 1:1, 1:N, N:M; zorunluluk: zorunlu (en az bir) / seçimlik (sıfır olabilir).
- Müşteri 1 — 0..N Sipariş; Sipariş 1 — 1..N Sipariş kalemi.
- Birincil anahtar: boş değil, tekrarsız. Yabancı anahtar: başka varlığın anahtarı.
- N:M ilişki → ilişki tablosu (iki yabancı anahtar + ilişkinin atribütleri).
- Chen: dikdörtgen varlık, eşkenar dörtgen ilişki, elips atribüt, altı çizili anahtar.
- Veri varlığında veri ve işlemler ayrı; nesnede veri ve metotlar birlikte (encapsulation).
- Sınıf diyagramında boş üçgen ok genelleştirme/kalıtım, eşkenar dörtgen uç bütün-parça ilişkisi.

## Detaylı Açıklamalar

- **Tasarımdan veri tabanına geçiş.** Ders, önceki haftalarda görülen tasarım aşamasını toparlayarak başlar. Genel tasarımda sistemin donanım altyapısı ve yazılımın modül planı belirlenir; nesneye yönelik yaklaşımda hangi nesnelerin hangi işlemlere gireceği ardışıl diyagramla, sınıfların yapısı tasarım sınıf diyagramıyla gösterilir. Ayrıntılı tasarımda ise çıktılar, girdiler, veri tabanı, program ve kullanıcı ara birimi tek tek tasarlanır. Bu dersin asıl konusu, sistemde sürekli saklanacak verinin hangi yapıda tutulacağını belirleyen veri tabanı tasarımıdır.

- **Çıktı ve girdi tasarımı.** Çıktı tasarımının hedefleri kitapta bir şekil olarak verilir (Şekil 8.7, ekrandan, 00:10:00): merkezde "Tasarım", çevresinde "Amaca uygun olma", "Anlamlı olma", "Uygun sayıda olma", "Uygun dağıtımı sağlama", "Zamanında temin etme" ve "Etkin çıktı yöntemi". Çıktının sorunlara çözüm getirmesi beklenir: kolay izlenmesi için sıralanması, kabul edilebilir sınırları göstermesi (bir tahlil sonucunda normal değerlerin verilmesi gibi). Girdi tasarımında amaç kullanıcının hata yapmadan, hızlı ve doğru veri girmesidir. Uzun metin hâlinde girilen bilgiler (hastalık adı gibi) karışacağı, sınıflanması ve sayılması zorlaşacağı için kodlanır. Ekran tasarımında zemin ve kalem renkleri zıt renklerden seçilmeli, aşırı parlak ve koyu renklerden kaçınılmalıdır (ekrandan, 00:05:00).

- **Veri tabanı tasarımının hedefleri.** Veri yapısının tasarlanması sistem tasarımında ilk ele alınan ve en önemli görevlerden biridir; veri yapısı program yapısını ve işlemlerin karmaşıklığını etkilediği için tasarımın kalitesini belirler (ekrandan, 00:15:00). Veri her an kullanılabilir, doğru ve tutarlı olmalı, kolayca güncellenebilmeli ve istenen bilgi amaca uygun biçimde geri çağrılabilmelidir. Veri bütünlüğü, eklemelerin, silmelerin ve değişikliklerin tutarlı biçimde kayda geçmesidir; veri tabanı yönetim sistemleri, örneğin kayıt sırasında bir donanım arızasında bile bütünlüğün korunmasına yardım eden yapılara sahiptir.

- **Varlık, atribüt, ilişki.** Analiz sırasında önce hangi varlıklar hakkında bilgi tutulacağı belirlenir. Öğrenci bilgi sisteminde öğrenciler, dersler, öğretim üyeleri ve bölümler böyle varlıklardır. Her varlığın atribütleri vardır: öğrenci için numara, ad soyad, bölüm. Slayttaki tabloda (ekrandan, 00:25:00) bütün müşterilerin aynı atribütlere (Customer ID, First name, Last name, Home phone, Work phone) sahip olduğu, her müşterinin ise bu atribütler için kendi değerini taşıdığı görülür (101, 102, 103 numaralı üç müşteri). İlişki iki varlık arasındaki bağdır ve iki yönde okunur.

- **Kardinalite ve zorunluluk.** Kaz ayağı gösteriminde (ekrandan, 00:35:00) çizgi ucundaki dik çizgi "bir", daire "sıfır", üç çatallı uç "çok" anlamına gelir. Bir müşteri hiç sipariş vermemiş olabilir ya da çok sipariş vermiş olabilir: müşteriden siparişe "sıfır ya da çok (seçimlik)". Bir sipariş ise mutlaka bir ve yalnız bir müşteriye bağlıdır: siparişten müşteriye "tam olarak bir (zorunlu)". Genişletilmiş örnekte (ekrandan, 00:40:00) siparişten sipariş kalemine "bir ya da çok (zorunlu)" ilişki vardır, çünkü kayıtlı bir siparişin en az bir kalemi olmalıdır.

- **Birincil ve yabancı anahtar.** Yıldızla (kaz ayağı gösteriminde) ya da altı çizili yazılarak (Chen gösteriminde) işaretlenen birincil anahtar, her kaydı tek olarak tanımlar: boş olamaz ve başka kayıtta tekrarlanamaz. Siparişte, siparişi veren müşterinin numarası yabancı anahtar olarak bulunur. Chen örneğinde öğrenci ve dersler varlıklarındaki "bölüm" atribütü, ayrı bir Bölüm varlığının (bölüm kodu, adı, telefonu, bölüm başkanı) anahtarıdır; hoca bunu üstü çizili yazarak yabancı anahtar olarak işaretlemiştir.

- **Chen notasyonu ve çokluya çoklu ilişki.** Hoca bir çizim tahtasında Chen gösterimiyle bir ER diyagramı çizer (ekrandan, 01:15:00): öğrenci varlığı (NO altı çizili, ADSOY, BÖLÜM üstü çizili), dersler varlığı (DKOD altı çizili, DAD, BÖLÜM üstü çizili) ve aralarında "notlar" ilişkisi (vize, final). Bir öğrenci çok ders, bir ders çok öğrenci alabildiği için ilişki çokluya çokludur. Bu durumda ilişki yalnız bir fiil değil, kendi atribütleri olan bir ilişki tablosudur. Notlar tablosunda vize ve final notlarının yanında öğrenci numarası ve ders kodu da yabancı anahtar olarak bulunur; böylece hangi öğrencinin hangi dersten hangi notu aldığı belirlenir.

- **Sınıf diyagramı ile ER diyagramının karşılaştırılması.** Sınıf diyagramı ER diyagramına benzer ama sınıflar atribütlerin yanında metotları da içerir ve genelleştirme, bütün-parça gibi ek ilişki türleri vardır. Banka hesabı örneğinde (ekrandan, 00:50:00) Account sınıfı accountNumber, balance, dateOpened atribütlerini ve makeDeposit, makeWithdrawal metotlarını taşır. SavingsAccount (interestRate, calculateInterest) ve CheckingAccount (checkStyle, minimumBalance) bu üç atribütü kalıtımla alır, yalnız kendilerine özgü olanları ekler. Customer ile Account arasında "1" ve "0..*" çoklukları vardır: bir müşterinin hiç hesabı olmayabilir ya da çok hesabı olabilir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
