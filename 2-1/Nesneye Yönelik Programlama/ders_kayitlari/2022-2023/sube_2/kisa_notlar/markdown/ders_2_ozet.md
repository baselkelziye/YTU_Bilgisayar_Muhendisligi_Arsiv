# Ders 2 Çalışma Özeti

## Genel Konular

- UML çizim aracı: Violet UML
  - Violet UML, kendisi de bir Java uygulaması olan, çalıştırılabilir bir `.jar` dosyası biçiminde dağıtılan hafif bir UML çizim aracıdır. Bir `.jar` dosyası birden çok `.class` dosyasını paket yapısıyla bir araya getirir; içindeki bir sınıf ana uygulama olarak belirlenir ve dosyaya çift tıklanınca o sınıfın `main` metodu çalışır.
  - Araçta sınıf ve sıralama (sequence) şemaları çizilir. Sağdaki panelden bileşen seçilip tuvale bırakılır, çift tıklanınca özellikleri açılır. Şema kendi dosya biçiminde kaydedilebilir ve resim olarak dışa aktarılabilir.
  - Araç koddan şema üretmez, şemadan kod da üretmez; yalnız çizim içindir. Daha kapsamlı açık kaynak bir seçenek olarak ArgoUML anıldı.
- Nesne, öznitelik ve metot
  - Nesneye yönelik programlamanın temel öğesi nesnedir. Kod gerçek bir problemi çözmek için yazılır; problem alanındaki her gerçek dünya varlığı programda bir nesneyle temsil edilir.
  - Nesnenin öznitelikleri o varlığa ait verilerdir. Varlığın yapabildiği ya da varlık üzerinde yapılabilen eylemler metot olarak kodlanır. Metotlar fonksiyonlara benzer ama nesneye yönelimin ek kurallarına uyar.
  - Kapsülleme (encapsulation): bir nesnenin verisi ile metotları birbirinden ayrılamaz ve veriye yalnız metotlar üzerinden erişilir (ekrandan, 00:25:00).
  - Aksi belirtilmedikçe bir metot kendi nesnesinin verisiyle çalışır. Parametre verilirse parametreler de kullanılabilir; parametre ilkel bir değer ya da başka bir nesne olabilir.
- Sınıf
  - Sınıf, nesneleri tanımlayan bir kalıptır. Program sınıflar olarak kodlanır ama asıl işi nesneler yapar. Benzetme: sınıf kurabiye kalıbı, nesneler kurabiyelerdir (ekrandan, 00:30:00).
  - Sınıf `class` anahtar sözcüğü, bir ad ve süslü parantezler arasındaki kodla yazılır. Yorumlar C'deki gibidir: `//` tek satır, `/* ... */` çok satır.
- Örnek: belirli bir araba nesnesi
  - Öznitelikler: model, plaka, renk, kilometre, sahip, fiyat vb. Plaka, nesnenin mantıksal benzersiz tanımlayıcısıdır (UID).
  - Hangi özniteliklerin kodlanacağı problem alanına bağlıdır: araç tescil sisteminde plaka, marka, model, yıl, motor bilgisi gerekir; otopark ücretlendirme uygulamasında plaka, giriş-çıkış zamanı ve saatlik ücret yeterlidir, renk gerekmez.
  - Sınıf örneği: `Automobile`; arabaların özniteliklerini ve metotlarını tanımlayan program kodu. Bir programda istenen sayıda sınıf yazılabilir ve her sınıftan istenen sayıda nesne yaratılabilir.
- İlkel ve ilkel olmayan öznitelikler
  - İlkel (primitive) öznitelik tek bir bilgi birimidir: tam sayı, gerçel sayı, mantıksal değer, tek bir karakter.
  - İlkel olmayan öznitelik başka bir sınıftan nesnedir: arabanın sahibi bir `Person` nesnesidir; model yılı ise ilkel bir tam sayıdır.
- Terminoloji (ekrandan, 00:45:00)
  - Veri = üye alan (member field) = alan (field) = nitelik (attribute).
  - Durum (state): bir nesnenin bütün üye alanlarının herhangi bir andaki değerleri kümesi.
  - Görev = eylem = fonksiyon = metot = üye metot (member method). Derste "fonksiyon" yerine "metot" denir.
  - Üyeler (members) = üye alanlar + üye metotlar.
  - Sınıf = tür/tip (type). `o`, `C` sınıfının nesnesiyse "`o`, `C`'nin bir örneğidir (instance of)" denir.
- UML gösterimi
  - Sınıf şemasında dikdörtgen bir sınıftır ve içine sınıf adı yazılır.
  - Sıralama şemasında dikdörtgen bir nesnedir; içine `nesneAdı : SınıfAdı` yazılır ve altı çizilir. Üç yazım vardır: `:Car` (ad önemsizse), `aCar` (tür addan anlaşılıyorsa), `kitt : Car` (tam yazım).
  - UML etkileşim şemaları iki türdür: sıralama şemaları ve işbirliği (collaboration) şemaları. Derste sıralama şemaları kullanılır (ekrandan, 00:50:00).
- Her nesne ayrı bir bireydir (ekrandan, 01:10:00)
  - Aynı türden iki nesnenin öznitelik türleri aynı, değerleri yani durumları farklıdır. Durumları aynı olsa bile bellekte farklı yerlerde dururlar. JVM her nesneye programcıya görünmeyen evrensel benzersiz bir tanımlayıcı (UUID) verir.
  - Aynı türden iki nesne aynı mesaja farklı yanıt verebilir, çünkü durumları farklıdır. Aynı nesnenin aynı metodu farklı parametrelerle çağrılırsa da sonuç farklı olabilir.
- Nesneye mesaj gönderme ve üye erişimi (ekrandan, 01:15:00)
  - Bir nesnenin metodunu çağırmak, o nesneye mesaj göndermek demektir. Amaç ya nesneye bir iş yaptırmak ya da bir üyesine erişmektir.
  - Üye alana değerini değiştirmek (setting) ya da okumak (getting) için erişilir. Bunun için erişim (accessor) metotları, yani setter ve getter metotları yazılır.
  - Nesneye yönelik program, nesneler arasında gönderilen mesajlar olarak çalışır.
- Sıralama şemasında metot çağrısı (ekrandan, 01:20:00)
  - `kitt.getPlate();` çağrısında istemci nesne (`client`), `kitt : Car` nesnesine `getPlate()` mesajı gönderir; `kitt` plakasını döndürür.
  - Nesnenin altındaki kesikli çizgi yaşam çizgisidir; metodun çalıştığı süre dikdörtgenle gösterilir. Çağrı oku üstüne metot adı yazılır, dönüş kesikli okla gösterilir ve üzerine dönen değer isteğe bağlı yazılır. Şemada aşağı inmek zamanın ilerlemesi demektir.
  - Nesne kendisini kimin çağırdığını bilmez; görevi kendisini çağırana hizmet etmektir.
- Paketler (ekrandan, 01:25:00)
  - Sınıflar, ortak bir amaca hizmet edenler bir araya gelecek biçimde paketlerde gruplanır. UML'de paket, adı küçük "kulağına" yazılan bir klasör simgesidir.
  - `import package1.ClassA;` tek sınıfı, `import package1.*;` paketteki bütün sınıfları ekler. Yıldız alt paketleri kapsamaz; alt paket için `import package1.package2.*;` gerekir.
  - Yıldızlı içe aktarmanın yan etkisi yoktur; JVM yalnız çalışma anında başvurulan sınıfları yükler.
  - Farklı paketlerde aynı adlı sınıflar çakışmaz (`java.io.File`, `com.fileWizard.File`). İkisi aynı dosyada kullanılırsa tam nitelikli ad yazılmalıdır.
  - Dosya yolu paket hiyerarşisini yansıtır: `com.fileWizard.File` sınıfı `src/com/fileWizard/File.java` dosyasındadır.
- Görünürlük kuralları ve bilgi gizleme (ekrandan, 01:40:00)
  - Bir nesne kendi bütün üyelerine ve aynı sınıftan diğer nesnelerin bütün üyelerine erişebilir; bu kısıtlanamaz.
  - Bilgi gizleme ilkesi: nesnenin iç işleyişiyle ilgili üyeleri farklı türden nesnelerden gizlenir; böylece bir nesne diğerini kara kutu gibi, iç ayrıntılarını bilmeden kullanır.
  - Erişim belirteçleri: `public` (kısıtlama yok, UML'de `+`) ve `private` (farklı türden nesneler erişemez, UML'de `-`).
  - Ek kurallar: `protected` (`#`, kalıtımla ilgili; pakete ve alt sınıflara açık) ve Java'ya özgü paket görünürlüğü (`~`, aynı paketteki sınıflara açık). Hiçbir belirteç yazılmazsa Java'da varsayılan paket görünürlüğüdür.
- UML sınıf şemasında üyeler (ekrandan, 01:45:00)
  - Dikdörtgenin üç bölmesi vardır: sınıf adı, üye alanlar, üye metotlar.
  - Alan yazımı: `- alanAdı : Tür`. Metot yazımı: `+ metot()`, `+ metot() : DönüşTürü`, `+ metot(param1 : Tür1, param2 : Tür2)`.
- Erişim metotları ve adlandırma
  - Getter alanın değerini okur, setter değiştirir. Adlandırma: `get`/`set` küçük harfle başlar, ardından alan adı büyük harfle başlayarak bitişik yazılır (`getPlate`, `setPlate`). Java'da yalnız sınıf adları büyük harfle başlar.
  - Örnek tasarım (ekrandan, 01:55:00): `Car` sınıfı, `- plate : String`, `+ getPlate() : String`, `+ setPlate(String)`.
  - Getter parametre almaz çünkü nesne kendi durumunu bilir; setter alanla aynı türde bir parametre alır ve bir şey döndürmez. Plakanın değiştirilmemesi istenirse `setPlate` kaldırılır ya da `private` yapılır.
- Özel durumlar: `static` ve `final` (ekrandan, 02:05:00 ve 02:10:00)
  - `static` üye alan: bir türün bütün nesnelerinin ortak paylaştığı alandır. Örnek: her arabanın 4 tekerleği vardır; bu değer her nesnede ayrı ayrı saklanırsa bellek boşa harcanır. Erişim `SınıfAdı.üyeAdı` biçimindedir.
  - `static` üye metot: bir türün bütün nesnelerinin aynı davranışı paylaşmasıdır. `SınıfAdı.metot()` ile çağrılır. Nesne üzerinden çağrılırsa uyarı alınır.
  - `static` metot içinde yalnız `static` üyeler kullanılabilir; sıradan bir nesne kullanılacaksa parametre olarak verilir ya da metot içinde geçici olarak yaratılır.
  - `final` üye alan: değeri yalnız bir kez atanır ve nesnenin ömrü boyunca değişmez; atama genelde nesne yaratılırken yapılır (örnek: fabrikada kazınan şasi numarası). `final` metotlar kalıtımda yeniden tanımlanamaz (override edilemez).
  - Bir alan hem `static` hem `final` olabilir. Yalnız bu durumda alan `public` yapılabilir; evrensel sabitler (pi, yerçekimi ivmesi, ışık hızı) böyle modellenir.
  - UML'de bu özellikler süslü parantez içinde yazılır: `{static}`, `{final}`, ikisi birden virgülle.
- Kurucu ve sonlandırıcı metotlar (ekrandan, 02:20:00)
  - Kurucu (constructor) metot, nesne yaratılırken programcı tarafından açıkça çalıştırılır ve üye alanlara ilk değer atar. Derste kuruculara özellikle önem verilir, çünkü her nesneye yaratılırken benzersiz tanımlayıcısı verilmelidir.
  - Sonlandırıcı (finalizer) metot `finalize` adını taşır, parametre almaz, bir şey döndürmez ve nesne bellekten silinmeden önce JVM tarafından örtük olarak çalıştırılır. Java'da bellek yönetimini programcı değil JVM yapar; çöp toplayıcı gereksiz nesneyi önce silinmeye uygun diye işaretler, bellek azaldığında gerçekten siler. Derste sonlandırıcılar ayrıca işlenmeyecek.
- Kurucu kuralları (ekrandan, 02:25:00)
  - Kurucular `public` olur, adı sınıf adıyla aynıdır (büyük harfle başlar), gövdesinde `return` yoktur ve dönüş türü yazılmaz (`void` da yazılmaz).
  - `final` alanlara değer atamak için en uygun yer kurucudur. Kurucu `new` ile çağrılır: `kitt = new Car();`.
  - Parametresiz kurucu varsayılan kurucudur. Programcı hiç kurucu yazmazsa derleyici varsayılan kurucuyu `.class` dosyasına ekler; parametreli bir kurucu yazılırsa eklemez. İkisi birden istenirse ikisi de açıkça yazılır.
  - Aynı adlı, parametre sayısı ya da türleri farklı birden çok kurucu yazılmasına kurucu aşırı yüklemesi (constructor overloading) denir.
- Nesnenin örneklenmesi (ekrandan, 02:30:00)
  - Bir nesneyi tanımlamak yetmez, kurucusu çalıştırılarak örneklenmesi (instantiate) gerekir. Sıralama şemasında nesneye gelen okun üstüne metot adı yerine `new` yazılır.
  - İki durum vardır: nesne bir sınıfın üye alanıdır (`private Car kitt;` tanımlanır, bir metotta ya da kurucuda `kitt = new Car();` yapılır) ya da bir metot içinde geçici değişken olarak aynı satırda tanımlanıp yaratılır (`Car kitt = new Car();`).

## Hocanın Özellikle Vurguladığı Kısımlar

- Sıralama şemasında nesne adının altını çizmek
  - Altı çizilmeyen `Car` yazısı sınıfla karışır. Hoca bunun bir dil kuralı olduğunu ve sınavda önemli olduğunu birkaç kez tekrarladı.
- Üye alanlar `private`, gerekli metotlar `public`
  - Bilgi gizlemeye uymak için bütün üye alanlar `private` tanımlanır, gerekli erişim metotları `public` yazılır. Hoca bunun sınavlarda arandığını vurguladı. Yalnız `static final` alanlar `public` olabilir.
  - Belirteç yazılmazsa Java varsayılan olarak paket görünürlüğü verir; bu istenen bir durum değildir.
- Bilgi gizlemeye uymamanın sonucu
  - Bir sınıfın iç ayrıntısına bağımlı başka sınıflar varsa, o sınıftaki değişiklik bağımlı sınıflarda bulunması zor hatalara yol açar. Kurala ne kadar uyulursa değişiklik o kadar az sınıfı etkiler.
- Her sınıfın benzersiz tanımlayıcıyı alan bir kurucusu olmalı
  - Sınavda verilen sınıf şemasında kurucu gösterilmese bile her sınıfın, benzersiz tanımlayıcıyı parametre olarak alan bir kurucusu olduğu bilinmeli; sınıf kodu yazılırken kurucu da yazılmalı, bir sınıf kullanılırken önce bu kurucuyla nesne yaratılmalı.
- `static` ile `final` karıştırılmamalı
  - `final`: bir kez ata, değiştirme. `static`: ortak kullanım. Hoca Türkçe karşılıklarla düşünüldüğünde ikisinin kolay karıştırıldığını söyledi.
- Her nesne ayrı bir bireydir
  - Aynı türden nesneler aynı mesaja durumları farklı olduğu için farklı yanıt verir. `static` metot bunun bilinçli bir istisnasıdır.

## Kısa Tekrar Notları

- Nesne = gerçek dünya varlığı; öznitelikler = veri, metotlar = eylemler.
- Kapsülleme: veri ve metotlar ayrılmaz, veriye metotla erişilir.
- Sınıf = kalıp, nesne = o kalıptan çıkan örnek (instance).
- Durum = nesnenin bütün alanlarının o anki değerleri.
- UID: aynı türden nesneleri ayırt eden alan (arabada plaka).
- Sınıf şeması: üç bölmeli dikdörtgen (ad, alanlar, metotlar); `-` private, `+` public, `#` protected, `~` paket.
- Sıralama şeması: `ad : Tür`, altı çizili; yaşam çizgisi kesikli; aşağısı zaman; dönüş kesikli ok; yaratma oku üstünde `new`.
- `import paket.*` alt paketleri kapsamaz.
- Getter/setter adlandırması: `getPlate`, `setPlate`.
- `static`: ortak alan/davranış, `SınıfAdı.üye` ile erişilir; `static` metotta yalnız `static` üyeler.
- `final`: bir kez atanır; `static final` alan `public` olabilir (sabitler).
- Kurucu: `public`, sınıfla aynı ad, dönüş türü yok, `new` ile çağrılır; varsayılan kurucu parametresizdir.
- `finalize` JVM tarafından örtük çağrılır; derste kullanılmayacak.

## Detaylı Açıklamalar

- Kapsülleme ve yapısal programlamayla fark
  - C'de bir `struct` bir varlığın verisini bir arada tutar, ama fonksiyonlar bu yapıya ait değildir; en fazla parametre olarak yapı alır ya da yapı yaratırlar. Veri ve fonksiyon ilişkili ama ayrıdır. Nesneye yönelimde ise nesnenin verisi ve metotları bir bütündür; başka türden nesnelerin bu veriye erişimi nesneye yönelim kurallarıyla, istenildiği kadar kısıtlanabilir. Hocanın slayttaki çizimi bunu gösterir: ortada veri, çevresinde metotlar vardır ve dışarıdan veriye çizilen her çizgi mutlaka bir metottan geçer.
- Problem alanına göre öznitelik seçimi
  - Aynı gerçek dünya varlığı farklı uygulamalarda farklı özniteliklerle modellenir. Araç tescil sistemi için arabanın sahibi, marka, model, yıl gibi alanları önemlidir; arabanın başka birine satılması ya da ticari/özel olarak işaretlenmesi birer eylemdir. Otopark uygulamasında ise plaka, giriş ve çıkış zamanı ile saatlik ücret yeterlidir; abonelik varsa saatlik değil aylık ücret alınır. Her iki durumda da plaka benzersiz tanımlayıcı olarak kalır.
- "Her nesne ayrı bir bireydir" örneği
  - İki kiralık filo arabası aynı model, aynı renk, aynı yaşta olabilir, ama plakaları farklıdır. Bir sahtekâr plakaları ve hatta şasi numaralarını aynı yapsa bile birinci arabanın motoru çalıştırıldığında ikincisininki çalışmaz: ikisi ayrı nesnedir. Benzer biçimde bir sınıftaki her öğrenci bir `Student` örneğidir; hoca her birine aynı soruyu ("adın ne?") sorduğunda farklı yanıt alır, çünkü durumları farklıdır.
- Bilgi gizleme benzetmeleri
  - Televizyon izlemek için katot ışınlı tüpün ya da yeni ekran teknolojilerinin nasıl çalıştığını bilmek gerekmez; kumandadaki güç, ses ve kanal tuşlarının evrensel işaretlerini bilmek yeter. Araba sürmek için motorun iç yapısını bilmek gerekmez; direksiyon ve pedallar yeter. Borç isteyen birine para verilir ya da verilmez; maaş, banka hesabı ya da kart şifresi paylaşılmaz. Hoca son örneğin tam doğru olmadığını da belirtti: aynı türden nesneler birbirinin bütün üyelerine erişebildiği için, insanlar kod olsaydı birbirinin her bilgisine erişebilirdi; örnek yalnız akılda kalsın diye verildi.
- `static` alanın gerekçesi
  - Üçüncü şahıs görünümlü bir araba yarışı oyununda her araba çizilirken dört tekerlek çizilir. Tekerlek sayısı her `Car` nesnesinde ayrı bir alan olarak tutulursa, 100 araba için aynı değer 100 kez saklanır. Global değişken kullanmak yasak olduğundan çözüm, alanı `static` yapıp bütün nesnelerin tek bir kopyayı paylaşmasıdır; erişim `Car.wheelCount` biçimindedir.
- `static` metot benzetmesi
  - Hoca Türkçe bir benzetme yaptı: eski bir filmde zindandaki bütün esirler "Kahraman kim?" sorusuna aynı yanıtı, "benim" der. Aynı metot çağrısına aynı türden bütün nesnelerin aynı davranışı göstermesi isteniyorsa metot `static` yazılır.
- Kurucunun yeri
  - Örneklenen nesne bir sınıfın üye alanıysa alan `private Car kitt;` diye tanımlanır, değer bir metotta ya da kurucuda `kitt = new Car();` ile verilir. Nesne yalnız bir metot içinde geçici olarak gerekiyorsa `Car kitt = new Car();` ile aynı satırda tanımlanıp yaratılır. Derste parametresiz kurucu yalnız konuya giriş için kullanıldı; normalde kurucuya plaka gibi benzersiz tanımlayıcı verilir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
