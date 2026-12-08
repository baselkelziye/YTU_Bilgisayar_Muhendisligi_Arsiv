# Ders 5 Çalışma Özeti: Perl'de Örüntü Eşleme ve Düzenli İfadeler, Tek Satırlık Programlar, Veri Kümesi İndirme, Protein Veri Bankası, Veritabanları ve Web Teknolojileri

## Genel Konular

- Perl'de örüntü eşleme (pattern matching) ve yer değiştirme
  - Biyoenformatikte veri çoğunlukla karakter dizisi (string) biçimindedir; bir şeyi arayıp bulunca değiştirmek ya da başka bir işlem yapmak hemen her Perl betiğinde vardır.
  - Örüntü eşleme için üç şey gerekir: aranan metin, aranan örüntü ve ikisini bağlayan bir yol.
  - Bağlama işleci `=~`, eşleme işleci `m/.../`; eşleşme varsa ifade 1, yoksa 0 değerini verir.
  - Olumsuz eşleme: `! $string =~ m/.../` ya da olumsuz bağlama işleci `!~`.
- Düzenli ifade (regular expression) öğeleri
  - `( )` gruplama, `*` sıfır ya da daha çok tekrar, `+` en az bir tekrar, `?` sıfır ya da bir tekrar.
  - `[ ]` tek karakterlik sınıf, `{ }` tekrar sayısını kesin belirtme, `^` başa, `$` sona sabitleme, `|` "veya".
  - Özel karakterler (`+?.*^$()[]{}|\` ve çoğu zaman `/`) ters bölüyle kaçırılır; `\d` = `[0-9]`, `\s` boşluk, `\t`, `\n`, `\r`, `\f`, `\xHH` onaltılık karakter.
  - `/i` niteleyicisi eşlemeyi büyük/küçük harfe duyarsız yapar.
  - Düzenli ifadeler metin örüntülerini belirsizlik olmadan tanımlamanın standart yoludur; Perl'de dile gömülü, Python'da paketle gelir.
- Değişken kapsamı ve katılık (strictness)
  - `my` ile tanımlanan sözcüksel (lexical) değişken tanımlandığı yerden bloğun sonuna kadar yaşar; `our` küresel değişken tanımlar.
  - `use strict;` her değişkenin kullanılmadan önce tanımlanmasını zorunlu kılar; `use subs` ile alt yordamlar önceden bildirilir.
- Perl tek satırlık programları (one-liners)
  - `#! /usr/bin/perl -w` satırı Unix/Linux içindir, `-w` uyarıları açar.
  - `-e` anahtarı tırnak içindeki kodu komut satırından hemen çalıştırır; Windows'ta dış tırnak çift, iç tırnak tek olmalıdır.
  - `-n` kodu her girdi satırı için bir döngü içine alır; `-p` ayrıca her satırı yazdırır.
- Perl'den başka program çalıştırma, hata yakalama, sıralama ve HERE belgeleri
  - `system` ile başka program çağrılır; çıktısı standart çıktıya gider.
  - `die` ve `eval` ile istisna (exception) yönetimi yapılır.
  - `sort` ve `reverse` yerleşik işlevleri; belgeler için `perldoc -f <işlev>`.
  - HERE belgesi (`<<ETİKET ... ETİKET`) çok satırlı metni tek seferde tanımlar ve yazdırır; dinamik HTML üretiminde yararlıdır.
- Veri kümelerini indirme
  - Yerel kopyanın artıları: erişim kolaylığı, hız, güvenilirlik, esneklik, güvenlik.
  - Eksileri: eskiyen veri (anlık görüntü), depolama yükü, yerel hesaplama gücünün yetmemesi.
  - Yöntemler: EMBOSS gibi dizi analiz programları, Linux `wget`, Perl betikleri.
- Protein Veri Bankası (PDB)
  - Biyolojik makromoleküllerin 3B yapılarını tutar; 1971'e uzanan en eski biyobilim veri depolarından biridir.
  - Yapılar X-ışını kristalografisi ve NMR ile belirlenir; iki yöntem birbirini tamamlar.
  - İki dosya biçimi: düz metin PDB biçimi (eski) ve mmCIF (yeni, yapılandırılmış).
  - Önemli alanlar: HEADER, TITLE, COMPND, SOURCE, KEYWDS, AUTHOR, REVDAT, JRNL, REMARK, DBREF, SEQRES, HELIX/SHEET, ATOM.
  - Free R değeri modelin gözlenen X-ışını verisine uyumunu ölçer; ne kadar düşükse uyum o kadar iyidir.
- Veritabanları
  - Veritabanı ilişkili tablolardan, tablo satırlardan, satır sütunlardaki veri öğelerinden oluşur; sütun adları ve tür kısıtları metaveri (şema) olarak adlandırılır.
  - Tek tablolu tasarım tekrara ve tutarsızlığa yol açar; tabloyu bölüp ilişkilendirmek ilişkisel veritabanının temelidir (RDBMS).
  - Kişisel, kurumsal ve açık kaynak veritabanı sistemleri; SQL'in iki bileşeni DDL ve DML; Perl'de DBI modülü.
- Dizi erişim sistemleri (SRS) ve veri biçimi uyarısı
- Web teknolojileri
  - Altyapı: web sunucusu, web istemcisi (tarayıcı), HTTP, HTML içerik, istemci/sunucu tarafı programlama, arka uç veritabanı.
  - Web sayfası üretimi: elle HTML, hazır araçlar, dinamik üretim (Perl CGI modülü, taint modu).
  - Web otomasyonu: Perl Mechanize modülü ile tekrar eden web erişimlerinin otomatikleştirilmesi.

## Hocanın Özellikle Vurguladığı Kısımlar

- Örüntü eşleme Perl'in biyoenformatikte popüler olmasının ana nedenidir
  - Hemen her betikte bir arama-bulma-değiştirme işlemi bulunur; Perl bu konuda Python'dan çok daha güçlüdür.
- Platform farkları
  - Aynı tek satırlık program Unix/Linux'ta tek tırnakla, Windows'ta çift tırnakla çalışır; tırnaklar ters kullanılırsa Windows "string terminator bulunamadı" hatası verir.
- Yerel veri kopyasının bedeli
  - Veri sürekli güncelleniyorsa yerel kopya eskir; çok büyük veri ya da ağır hesaplama için uzak (bulut, yüksek başarımlı hesaplama) kaynaklar daha uygun olabilir.
- PDB anlatımının amacı
  - PDB dosyalarındaki bilginin çıkarılması düzenli ifade ve örüntü eşleme ile yapılır; konu bu yüzden derse bağlanmıştır.
- Var olan veri biçimlerine uyun
  - Kusursuz olmasa bile yerleşik biçimleri kullanmak veriyi işlemeyi kolaylaştırır; alanı köklü biçimde değiştirmiyorsa yeni biçim yaratılmamalıdır.
- Biyoenformatik çok disiplinlidir
  - Programlama, matematik, istatistik, görselleştirme, biyoloji ve veritabanı bilgisi birlikte gerekir.

## Kısa Tekrar Notları

- `=~` bağlama, `!~` olumsuz bağlama, `m/.../` eşleme işleci; sonuç 1 ya da 0.
- `*` 0+, `+` 1+, `?` 0/1, `{n}` kesin tekrar, `[ ]` sınıf, `^` baş, `$` son, `|` veya.
- `/10.2/` "10Q2", "1052", "10.2" ile eşleşir; `/10\.2/` yalnız "10.2" ile.
- `\d` = `[0-9]`; `/i` harf duyarsız.
- `use strict;` altında `my` ile tanımlanmayan değişken derleme hatası verir.
- `perl -e '...'` tek satırlık program; Windows'ta `perl -e "..."`.
- `perl -ne 'print if /desen/' dosya` deseni içeren satırları yazar (Unix `grep` benzeri).
- `die` / `eval` istisna yönetimi; `sort`, `reverse` sıralama; `perldoc -f sort` belge.
- HERE belgesi çok satırlı metni tek `print` ile yazdırır.
- PDB: X-ışını ve NMR yapıları; PDB düz dosya ve mmCIF; free R düşükse model iyi.
- DBREF satırı başka veritabanlarına çapraz başvuru verir; ikinci alan PDB kimliğidir.
- Veritabanı: tablo, satır, sütun, şema; ilişkisel model; SQL = DDL + DML; Perl'de DBI.
- Web: sunucu, istemci, HTTP, HTML; Perl'de CGI ve Mechanize.

## Detaylı Açıklamalar

### Bağlama ve eşleme işleçleri

Ders, önceki derste başlayan Perl anlatımının devamıdır. Ekrandaki ilk örnekte bir skaler değişkene `"success"` değeri atanır ve `if ( $word =~ m/success/ ) { ... }` ile bu değerin örüntüyle eşleşip eşleşmediği denetlenir (ekrandan, 00:10:00). Burada `=~` bağlama işlecidir: aranan metni örüntüye bağlar ve aramayı başlatır. `m` eşleme (matching) anlamına gelir, iki eğik çizgi örüntüyü çevreleyen ayraçlardır. Eşleşme olursa ifadenin değeri 1, olmazsa 0 olur.

Olumsuz eşlemede ilgilendiğimiz şey örüntünün eşleşmemesidir. Bunun için `if ( ! $string =~ m/search text/ ) ...` yazılabilir; Perl'in "bir işi yapmanın birden çok yolu vardır" anlayışına uygun olarak olumsuz bağlama işleci de vardır: `if ( $string !~ m/search text/ ) ...` (ekrandan, 00:15:00).

### Düzenli ifade öğeleri

Gruplama için normal parantez kullanılır. `*` önceki öğenin sıfır, bir ya da çok kez geçebileceğini, `+` en az bir kez geçmesi gerektiğini, `?` sıfır ya da bir kez geçebileceğini belirtir. Hoca `*` işaretini DOS'taki joker karakter kullanımına benzetti (`x.*` ile x adlı bütün uzantılı dosyaları listelemek). Köşeli parantez tek karakterlik bir sınıfla eşleşir, küme parantezi tekrar sayısını kesin belirtir. Örüntüler normalde metnin herhangi bir yerinde eşleşir; `^` örüntüyü başa, `$` sona sabitler: `^at` örüntüsü "attention" ile eşleşir, "flat" ile eşleşmez.

<!-- BELİRSİZ: 00:16-00:18 arasında slaytta gösterilen tekrar ve karakter sınıfı örnek desenleri (ör. "friend", "front and back", "1001" gibi örnekler) altyazıdan tam çıkarılamadı, o anın karesi yok. -->

Ters bölü kuralı ekranda şöyle verildi (ekrandan, 00:20:00): `+?.*^$()[]{}|\` karakterleri ve çoğu zaman `/` olduğu gibi alınmaları için ters bölüyle kaçırılmalıdır.

- `/10.2/` → "10Q2", "1052" ve "10.2" ile eşleşir (nokta herhangi bir karakterdir).
- `/10\.2/` → "10.2" ile eşleşir, "10Q2" ya da "1052" ile eşleşmez.
- `/\*+/` → bir ya da daha çok yıldızla eşleşir.
- `/A:\\DIR/` → `A:\DIR` ile eşleşir.
- `/\/usr\/bin/` → "/usr/bin" ile eşleşir.

Ters bölü bir harften önce gelirse özel anlam kazanır; çoğunlukla bir karakter sınıfının kısa biçimidir: `\d` = `[0-9]`. `\s` boşluk karakteridir; `\t` sekme, `\n` yeni satır, `\r` satır başı, `\f` sayfa besleme anlamına gelir; `\x` ve ardından iki onaltılık rakam bir karakteri onaltılık kodla belirtir. Dikey çizgi `|` "veya" anlamındadır: kullanıcının cevabı "y", "yes" gibi seçeneklerden biriyse onay mesajı yazdırılır.

Hoca bu örneği bir dosyaya klavyeden girdi alma satırı ekleyerek komut isteminde çalıştırdı (ekrandan, 00:25:00 ve 00:50:00). Desenin sonundaki `i` niteleyicisi varken "y", "Y", "yes", "YeS" girdileri "Affirmative!" çıktısını verdi; `i` silinince "Y" girdisi kabul edilmedi. Çünkü Perl büyük/küçük harfe duyarlıdır, `/i` eşlemeyi duyarsız yapar.

<!-- BELİRSİZ: Gösterilen betikteki desenin tam metni karede okunamadı; "y", "yes" ve benzeri seçenekleri "|" ile birleştiren bir desen olduğu altyazı ve çıktılardan anlaşılıyor. -->

### Düzenli ifade kavramı

Perl'deki bütün örüntü eşleme düzenli ifadelere dayanır. Düzenli ifade (regex, regexp) belirli sözdizimi kurallarına göre bir dizgi kümesini tanımlayan ya da onunla eşleşen dizgidir; karakterler, metakarakterler ve işleçlerden oluşur. Metin düzenleyiciler ve birçok araç metni bu örüntülerle arar ve işler. Perl'de bu yetenek dile gömülüdür; Python'da ayrı bir paketle sağlanır. Hocaya göre Perl bu bakımdan Python'dan çok daha üstündür.

### Değişken kapsamı ve katılık

`my` ile tanımlanan sözcüksel değişken tanımlandığı yerden içinde bulunduğu bloğun sonuna kadar yaşar. Değişkenleri tanımlamak isteğe bağlıdır, ama program büyüdükçe daha sıkı kuralları zorlamak hataları önler. `use strict;` satırı programın başına eklenince Perl, çalıştırmadan önce her değişkenin tanımlandığını denetler; bu, C gibi geleneksel dillere benzer bir davranıştır. Ekrandaki örnekte (ekrandan, 00:35:00):

```perl
# bestrict - demonstrating the effect of strictness.
use strict;
$message = "This is the message.\n";
print $message;
```

`$message` ne sözcüksel (`my`) ne de küresel (`our`) olarak tanımlandığı için program derlenmez ve Perl katılık kurallarının çiğnendiğini bildirir. Satır `my $message = "This is the message.\n";` yapılınca program çalışır. Alt yordamlar da `use subs` yönergesiyle programın başında bildirilebilir.

<!-- BELİRSİZ: 00:30-00:33 arasında altyazı anlamsız Türkçe çeviriye dönmüş; bu aralıktaki değişken türleri ve kapsam anlatımının ayrıntısı çıkarılamadı. -->

### Tek satırlık programlar

Perl, Larry Wall'un NASA JPL'deki işlerini kolaylaştırmak için yazdığı betiklerden doğmuştur; kısa işleri uzun program yazmadan komut satırında tek satırla yapmak bu kültürün parçasıdır. Unix/Linux'ta Perl betikleri genelde `#! /usr/bin/perl -w` satırıyla başlar; `-w` (warning) şüpheli programlama alışkanlıklarında uyarı verir. `-e` (execute) anahtarı tek tırnak içindeki kodu çalıştırır; örneğin `perl -e 'use ExampleModule'` bir modülün doğru kurulup kurulmadığını denetler (ekrandan, 00:40:00).

Windows'ta tırnaklar ters kullanılmalıdır (ekrandan, 00:45:00):

```text
Unix/Linux: perl -e 'print "Hello from a Perl one-liner.\n";'
Windows:    perl -e "print 'Hello from a Perl one-liner.\n';"
Unix/Linux: perl -e 'printf("%0.2f\n", 30000 * .12);'
Windows:    perl -e "printf('%0.2f\n', 30000 * .12);"
```

Hoca Unix biçimini Windows'ta çalıştırınca "Can't find string terminator" hatası aldı, tırnaklar değişince komut çalıştı. Slayttaki `printf` örneğinde fazladan bir açılış parantezi vardı ve sözdizimi hatası verdi; parantez düzeltilince sonuç `3600.00` oldu (ekrandan, 00:50:00). Windows çıktısında `\n` tek tırnak içinde olduğu için yeni satır yerine `\n` olarak yazıldı. Hoca Python'un etkileşimli ortamının hesap makinesi gibi kullanılabildiğini, Perl'de bunun yerine böyle tek satırlık `print`/`printf` komutlarının kullanılabileceğini gösterdi.

`-n` anahtarı tek satırlık programı her girdi satırı için bir döngü içine alır. `perl -ne 'print if /desen/' dosya` dosyayı baştan sona okur, deseni içeren satırları yazdırır; Unix'teki `grep` komutuyla aynı işi yapar. Hoca bunu bir şiir dosyası üzerinde denedi. `-p` anahtarı her satırı ayrıca yazdırır; `perl -npe 'last if /\d{4}$/' dosya` türünde bir komut slaytta "dört rakamla bitmeyen satırları yazdırır" diye açıklandı.

> Ders sonrası not: `-p` ile `last` birlikte kullanılınca Perl, sonu dört rakamla biten ilk satıra kadar olan satırları yazar ve orada durur; sonraki satırlar (dört rakamla bitmeyenler dahil) yazılmaz. Bu davranış küçük bir dosyada perl ile denendi. Yalnız dört rakamla bitmeyen bütün satırları yazdırmak için `perl -ne 'print unless /\d{4}$/' dosya` kullanılmalıdır. <!-- BELİRSİZ: slayttaki desenin tam metni karede görülmedi; altyazıdan `\d` ve dört rakam bilgisi çıkarıldı. -->

Komut satırı anahtarlarının tam listesi için `perl -h`, bir işlevin belgesi için `perldoc -f sort` ya da `man sort` kullanılabilir.

### Başka program çalıştırma, istisna yönetimi, sıralama

Perl içinden başka bir programı çağırmanın en az üç yolu vardır; `system` ile çağrılan `dir` programının çıktısı normal standart çıktı olduğu için ekranda görünür (ekrandan, 01:10:00). Uzun çalışan bir programın beklenmedik bir hatada çökmesini önlemek için istisna yönetimi gerekir: bir dosya açılamazsa `die` işlevi bu durumu denetimli biçimde ele alır; `eval` ile daha iyi yönetim yapılabilir.

<!-- BELİRSİZ: Teneffüs sonrası 00:55 ile 01:10 arasında altyazı yok; başka program çalıştırmanın üç yolundan yalnız `system` altyazıda adıyla geçiyor. -->

Perl'in yerleşik `sort` ve `reverse` işlevleri vardır. `sort` diziyi alfabetik olarak A'dan Z'ye sıralar, `reverse sort` ters sırada verir; `sort` içine karşılaştırma ifadesi verilerek farklı sıralamalar elde edilir. Hoca bir dosyanın satırlarını sıralayan betiği şiir dosyasında çalıştırdı: satırlar A'dan Z'ye dizildi ama şiirin anlamı bozuldu.

### HERE belgeleri

Çok satırlı bir metni ekrana yazmanın geleneksel yolu her satır için ayrı `print` yazmaktır. HERE belgesiyle metin bir skaler değişkene `<<ETİKET` ile başlayıp aynı etiketle biten blok olarak atanır ve tek `print` ile yazdırılır; daha kısa yol `print <<ETİKET;` ile metni doğrudan yazdırmaktır. Her üç yol aynı çıktıyı verir. HERE belgeleri özellikle dinamik HTML sayfaları üretirken yararlıdır.

### Veri kümelerini indirme

Web'den veri indirmek etkileşimli bir iştir; tek dosya için uygundur ama binlerce dosya (örneğin derin öğrenme için) gerektiğinde zahmetlidir. Sık kullanılan veri kümelerini yerelde saklamanın artıları: erişim kolaylığı, hız (yerel erişim uzaktan erişimden çok daha hızlıdır), güvenilirlik (bağlantı kopması işi baştan başlatmaya zorlamaz), esneklik ve güvenlik (uzak sunucuyla veri alışverişi hassas veriyi saldırıya açar). Eksileri (ekrandan, 01:30:00):

- Eskiyen veri: yerel kopya, veri kümesinin belli bir andaki anlık görüntüsüdür; bir noktada güncellenmesi gerekir.
- Depolama: bazı veri kümeleri çok büyüktür; slayta göre PDB yaklaşık 4 GB'tır ve küçük veritabanlarından biridir, bu yüzden birden çok kopya saklamak pratik değildir.
- Başarım: ağır hesaplamalar için yerel bilgisayar yetersiz kalabilir; hoca bitcoin madenciliğini örnek verdi. Bulut ve yüksek başarımlı hesaplama merkezleri paralel hesaplama sunar.

İndirme EMBOSS gibi dizi analiz programlarıyla, Linux'taki GNU `wget` programıyla (FTP adresinden tek satırla) ya da istisna yönetimi de içeren bir Perl betiğiyle yapılabilir.

### Protein Veri Bankası ve yapı belirleme yöntemleri

PDB, bilinen protein yapılarını içeren bir veri bankasıdır; yapısal çalışmalarda, örneğin bir proteine bağlanıp işlevini değiştiren küçük moleküllerin (ilaç) tasarımında kullanılır. Atomların konumunu yararlı doğrulukla belirleyen iki ana yöntem vardır:

- X-ışını kristalografisi: kristal X-ışınına tutulur, ışınlar belirli yönlere kırınır. Kırınan ışınların açı ve şiddeti ölçülerek elektron yoğunluğunun 3B görüntüsü kurulur; buradan atomların ortalama konumları, kimyasal bağları ve düzensizlikleri belirlenir. Vitaminler, ilaçlar, proteinler ve DNA gibi nükleik asitlerin yapısı bu yolla bulunmuştur; Watson ve Crick'in çift sarmal yapısı da X-ışını kristalografisiyle ortaya çıkmıştır (ekrandan, 01:40:00). Virüs kapsidleri gibi büyük yapılar da (çocuk felci virüsü, hepatit B virüsü örnekleri) bu yöntemle çözülür. Sakıncaları: virüs parçacıklarından kristal elde etmek zordur ve örnek fizyolojik olmayan ortama konduğu için işlevle ilgisiz yapı değişiklikleri oluşabilir.
- Nükleer manyetik rezonans (NMR): kristal kullanılmaz, protein deney boyunca çözelti içinde kalır. Güçlü manyetik alan çekirdekleri iki spin durumundan birine hizalar, radyo frekansı darbeleri bazı çekirdekleri öbür duruma çevirir. Soğurulan enerji düşük olduğu için protein zarar görmez. Çekirdekler normal duruma dönerken radyo frekansı yayar; bu yayımın zamanlaması elektronik çevreye bağlıdır ve görüntü bu bilgiden kurulur. Sakıncası incelenebilen protein boyutunun sınırlı olmasıdır. İki yöntemle bulunan yapılar genelde tutarlıdır, bu yüzden birlikte kullanılırlar.

PDB 1971'e uzanan en eski biyobilim veri depolarından biridir; önceden yapılar dergilerde yayımlanır, araştırmacılar bunları bilgisayara elle girerdi. Hoca bugün çevrimiçi literatürden bu bilgiyi doğal dil işleme teknikleriyle çıkarmanın büyük bir alan olduğunu belirtti. Yıllık yayımlanan ve toplam yapı sayısını gösteren grafikte toplam sayı 2019'da yaklaşık 150.000'e ulaşmıştır (ekrandan, 01:50:00). İki dosya biçimi vardır: araştırmacıların hâlâ yaygın kullandığı, yapılandırılmamış düz metin PDB biçimi ve onun yerini alması için tasarlanmış, yüksek düzeyde yapılandırılmış mmCIF biçimi. Örnek olarak X-ışınıyla belirlenmiş 1LQT (bir oksidoredüktaz enzimi) ve NMR ile belirlenmiş tiyoredoksin yapıları gösterildi.

PDB dosyasının önemli alanları (ekrandan, 01:55:00):

| Alan | Anlamı |
| --- | --- |
| HEADER | Yapının kısa tanımı, tarih ve PDB kimlik kodu |
| TITLE | Yapının başlığı |
| COMPND | Yapının kısa ayrıntıları |
| SOURCE | Yapının geldiği organizma |
| KEYWDS | Yapıyı tanımlayan yararlı sözcükler |
| AUTHOR | Yapıyı veritabanına koyan bilim insanları |
| REVDAT | Son düzeltme tarihi |
| JRNL | Yapıyı anlatan yayın |
| REMARK 1-999 | Deney yöntemlerinin ayrıntıları |
| DBREF | Başka veritabanlarına çapraz başvurular |
| SEQRES | Resmi amino asit dizisi |
| HELIX / SHEET | İkincil yapı bölgeleri |
| ATOM | Atomların koordinatları |

Tablonun ilk yedi satırı ekrandan alındı; REVDAT'tan sonraki alanlar altyazıdaki anlatımdan çıkarıldı ve kısaltmaları PDB biçimindeki yaygın adlarla yazıldı.

Yapısal arıtma (structural refinement), model yapıyı elektron yoğunluk haritasına yinelemeli olarak oturtma sürecidir ve ayrıntıları REMARK 3 satırlarında tutulur. Ekrandaki örnekte R değeri 0,134, free R değeri 0,153 ve free R test kümesi sayısı 2200'dür (ekrandan, 02:00:00). Free R değeri model ile gözlenen X-ışını yansıma verisi arasındaki uyumu ölçer; değer düştükçe uyum artar. Hoca bu değeri bulan bir Perl programını gösterdi ve PDB anlatımının düzenli ifadelerle bağlantısının bu olduğunu vurguladı.

DBREF alt bölümü başka biyoenformatik veritabanlarına çapraz başvuru verir; satırdaki ikinci değer PDB kimliğidir ve araştırmacılar ile otomatik ayrıştırıcılar kaydın hangi yapıya ait olduğunu buradan anlar. Ekrandaki örneklerden biri: `DBREF 1LQT A 1 456 GB 13882996 AAK47528 1 456` (ekrandan, 02:15:00). ATOM satırları sabit sütunludur: 1-6 kayıt adı, 7-11 atom seri numarası, 13-16 atom adı, sonra zincir kimliği, kalıntı sıra numarası ve Ångström cinsinden dik x, y, z koordinatları gelir. Bu veriyi analizde kullanmak için ayrıştırma gerekir; hoca bunun için eşleme ve bağlama işleçlerini kullanan bir Perl alt yordamı ve koordinat çıkarma programı gösterdi.

Veritabanlarında artıklık (redundancy) da bir sorundur: farklı gruplar aynı protein yapısını çalışıp neredeyse aynı bilgiyi üretmişse ve üçü de veritabanına girmişse artıklık oluşur. Depolama sınırlı olduğu için bu istenmez.

### Veritabanı kavramları

Modern bilgisayar sistemleri büyük miktarda yapılandırılmış veri saklar ve bu veri bir veritabanı sisteminde tutulur. Veritabanı bir ya da daha çok ilişkili tablodan, tablo satırlardan oluşur; her satır-sütun kesişiminde bir veri öğesi bulunur. Bir sütundaki bütün öğeler aynı türde olmalıdır (ilk sütun tarihse her satırın ilk sütunu tarihtir). Sütunlara açıklayıcı adlar verilir (örneğin keşif tarihi ve bilim insanı) ve her sütuna tür kısıtı konur; bu bilgiye metaveri ya da şema denir. Tabloya keşfin kendisi için yeni bir sütun eklemek tablo yapısının güncellenmesini gerektirir.

Tek tablolu tasarımın sorunları: bir bilim insanının çok sayıda keşfi varsa kimlik bilgisi her satıra tekrar girilmelidir; bu zaman alır, aynı biçimde girmek zordur ve bilgi değişince bütün satırlar değiştirilmelidir. Çözüm tabloyu iki ilişkili tabloya bölmektir. Bir tablodaki veriyi diğerine ilişkilendirmek modern veritabanı kuramının temelidir; bu yüzden ilişkisel veritabanı yönetim sistemlerinden (RDBMS) söz edilir.

Veritabanı sistemi bir ya da daha çok veritabanını tanımlama ve işleme mekanizması sağlayan programdır: veritabanı, tablo ve sütun oluşturur, veri ekler, siler, günceller; veri aranır, sıralanır, dilimlenir, çapraz başvurulur, rapor ve hesap üretilir. Ölçeğe göre:

- Kişisel sistemler: PC'de çalışır (Access, Paradox, FileMaker, dBase) (ekrandan, 02:30:00).
- Kurumsal sistemler: çok büyük veriyi verimli saklar, pahalıdır (Ingres, SQL Server, Informix, Oracle).
- Açık kaynak sistemler: genelde ücretsizdir (PostgreSQL, MySQL).

Seçimde saklanacak veri miktarı, projenin kişisel mi ortak mı olduğu ve ayrılabilecek bütçe belirleyicidir. SQL (Structured Query Language) veritabanı dilidir ve iki bileşeni vardır: veritabanını oluşturan veri tanımlama dili (DDL) ve oluşturulmuş veriyi değiştiren, güncelleyen, silen veri işleme dili (DML). MySQL modern, SQL destekli, açık kaynaklı bir sistemdir. Perl'de veritabanı programlamak için CPAN'dan alınan DBI (database independent interface) modülü kullanılır.

### Dizi erişim sistemleri ve veri biçimleri

Dizi erişim sistemleri (Sequence Retrieval System, SRS) dizileri kolayca almak için kullanılan programlardır; hocaya göre ilk SRS, Lion Biosciences şirketi tarafından geliştirilmiştir.

> Ders sonrası not: SRS büyük olasılıkla ilk olarak EMBL'de geliştirilmiş, daha sonra Lion Bioscience tarafından ticari olarak sürdürülmüştür.

Hocanın uyarısı: zorunlu olmadıkça yeni bir veri biçimi yaratılmamalı, kusursuz olmasa da yerleşik kurallara uyulmalıdır.

### Web teknolojileri

Web teknolojileri 1991'de başlamış, son 30 yılda çok gelişmiştir. Geliştirme altyapısının bileşenleri (ekrandan, 02:45:00):

- Web sunucusu: bilgisayara yüklendiğinde veri ve uygulamaların (topluca içerik) yayımlanmasını sağlayan program (Apache, Jigsaw, Microsoft IIS).
- Web istemcisi: sunucudan içerik isteyip grafik pencerede gösteren, kullanıcının içerikle etkileşmesini sağlayan program; yaygın adı web tarayıcısıdır (Chrome, Firefox, Netscape).
- Taşıma protokolü: sunucu ve istemcinin iletişim kuralları, HTTP.
- İçerik: HTML ile oluşturulur.
- İstemci tarafı ve sunucu tarafı programlama, arka uç veritabanı teknolojisi.

Web sayfası üç yolla oluşturulur: metin düzenleyiciyle elle HTML yazarak (statik sayfa), Dreamweaver ya da Office gibi hazır araçlarla, ve her erişimde değişmesi gereken sayfalar için sunucu tarafı programlamayla dinamik olarak. Perl'de HERE belgeleriyle HTML üretilebilir, CGI (Common Gateway Interface) modülü web sayfası oluşturmayı kolaylaştırır; her erişimde güncel saati gösteren sayfa dinamik sayfa örneğidir. Güvenlik için Perl taint modu sunar. Bir web sayfasına yüzlerce kez elle erişmek yerine Perl'in Mechanize modülü ve düzenli ifadelerle erişim otomatikleştirilebilir; bu, örneğin belirli bir protein hakkında internetten bilgi toplamak için yararlıdır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
