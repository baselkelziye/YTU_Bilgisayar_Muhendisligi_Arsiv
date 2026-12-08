# Ders 5 Genişletilmiş Notu: Perl'de Örüntü Eşleme ve Düzenli İfadeler, Tek Satırlık Programlar, Veri Kümesi İndirme, Protein Veri Bankası, Veritabanları ve Web Teknolojileri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Perl'de Örüntü Eşleme ve Yer Değiştirme
- 2. Düzenli İfade Öğeleri
- 3. Düzenli İfade Kavramı
- 4. Değişken Kapsamı ve Katılık
- 5. Perl Tek Satırlık Programları
- 6. Başka Program Çalıştırma, İstisna Yönetimi ve Sıralama
- 7. HERE Belgeleri
- 8. Veri Kümelerini İndirme
- 9. Protein Veri Bankası ve Yapı Belirleme Yöntemleri
- 10. Veritabanı Kavramları
- 11. Dizi Erişim Sistemleri ve Veri Biçimleri
- 12. Web Teknolojileri
- Örnek Sorular
- Dersin Toparlaması

## 1. Perl'de Örüntü Eşleme ve Yer Değiştirme

Ders, önceki derste başlayan Perl anlatımının kaldığı yerden devam eder. Hocaya göre Perl'in en önemli özelliklerinden biri sunduğu eşleme (matching) ve yer değiştirme (substitution) olanaklarıdır. Perl'deki eşleme işlemleri çok güçlüdür ve Perl'in biyoenformatikte bu kadar popüler olmasının nedeni de budur.

Perl ile yazılan hemen her betikte bir tür örüntü eşleme bulunur, çünkü çoğu zaman bir şeyi arar, bulduğumuzda da bir işlem yaparız: ya bulduğumuzu değiştiririz ya da başka bir şey yaparız. Eşleme ve yer değiştirme, veriyi anında düzenlemenin yoludur. Biyoenformatikte veri genellikle karakter dizisi (string) ya da karakter dizisi dizileri biçimindedir; bu yüzden bu işlemler alanın temel araçlarındandır.

Hoca web sayfası örneğini de verdi: Perl ile web sayfası tasarlanırken HTML şablonları açılır ve ziyaretçiye özgü bilgiler bu şablonlara yerleştirilir. Bunu yapmanın yolu da önce eşleme, sonra yer değiştirmedir.

### 1.1 Bağlama işleci

Bir örüntü eşleme yapmak için üç şey gerekir (ekrandan, 00:10:00):

- içinde arama yapılan metin,
- aranan örüntü,
- örüntüyü aranan metne bağlamanın bir yolu.

Basit örnek: bir dizgi değişkeninin "success" değerine sahip olup olmadığını görmek istiyoruz. Perl'de bu şöyle sınanır (ekrandan, 00:10:00):

```perl
$word = "success";
if ( $word =~ m/success/ ) {
    ...
}
```

Önce `$word` adlı skaler değişkene "success" dizgisi atanır; dizgi olduğunu göstermek için çift tırnak kullanılır. Sonra değişkenin bu sözcükle eşleşip eşleşmediği denetlenir; eşleşme varsa bir mesaj, yoksa başka bir mesaj yazdırılır. Hoca burada üç parçaya dikkat çekti:

- `=~` **bağlama işlecidir** (binding operator). Aranan dizgiyi aramayı tanımlayan örüntüye bağlar, ikisini ilişkilendirir ve aramanın yapılmasını sağlar.
- `m/success/` yapısı **eşleme işlecidir**. `m` eşleme (matching) anlamına gelir.
- İki eğik çizgi **ayraçtır** (delimiter); belirtilen örüntüyü çevreler.

Bu küçük betik `$word` değişkeninin içeriğini örüntüyle eşleştirmeye çalışır; aynıysa eşleştiğini, değilse "success" bulunamadığını yazar. Genel olarak eşleme ifadesinin değeri eşleşme varsa 1, yoksa 0'dır. Hoca bu tür bir denetimi başka dillerde de muhtemelen çok yapmış olan öğrencilerin Perl sözdizimini onlarla karşılaştırabileceğini söyledi.

### 1.2 Olumsuz eşleme

Bazen örüntünün eşleşmesinden çok eşleşmemesi ilgimizi çeker. Bu durumda şu yazılabilir (ekrandan, 00:15:00):

```perl
if ( ! $string =~ m/search text/ ) ...
```

Perl'de "değil" ünlem işaretiyle gösterilir. Ancak Perl'in sloganına uygun olarak ("bir işi yapmanın her zaman birden çok yolu vardır") bir de **olumsuz bağlama işleci** `!~` vardır. Bağlama işlecindeki eşittir işareti yerine ünlem konur:

```perl
if ( $string !~ m/search text/ ) ...
```

Bu işleç, arama metninin örüntüyle eşleşmemesini sınar.

## 2. Düzenli İfade Öğeleri

Hoca bu öğelerin çoğunun başka dillerde de bulunduğunu, yalnız bazı karakterlerin dilden dile değişebileceğini söyledi (örneğin "değil" için bazı dillerde başka işaretler kullanılır, Perl'de ünlem kullanılır).

### 2.1 Gruplama ve tekrar belirteçleri

- **Normal parantez** örüntü öğelerini gruplar.
- **`*` (yıldız):** önceki karakter, öğe ya da öğe grubu sıfır, bir ya da çok kez geçebilir. Hoca bunu DOS'taki joker karaktere benzetti: DOS'ta `x.*` yazınca adı x olan bütün dosyalar, uzantısı ne olursa olsun listelenirdi.
- **`+` (artı):** önceki öğe ya da grup en az bir kez geçmelidir.
- **`?` (soru işareti):** önceki öğe sıfır ya da bir kez geçer.

<!-- BELİRSİZ: 00:16-00:17 arasında slaytta bu belirteçler için örnek desenler ve eşleştikleri dizgiler (altyazıda "friend", "front and back", "11", "101", "1001" gibi parçalar) gösterildi; o anın karesi olmadığı ve altyazı bozuk olduğu için desenler tam aktarılamadı. -->

### 2.2 Karakter sınıfları, tekrar sayısı ve sabitleme

- **Köşeli parantez** tek karakterlerden oluşan bir sınıfla eşleşir. Köşeli parantezin içinde başa konan `^` ile sınıfta olmayan karakterler eşlenir; slaytta rakam olmayan karakterlerle eşleşen bir örnek gösterildi.
- **Küme parantezi** tekrar eden alanların daha kesin belirtilmesini sağlar; slayttaki örnek altı rakamdan oluşan herhangi bir diziyle eşleşiyordu. Hoca bunların yalnızca örnek olduğunu, binlerce olasılık bulunduğunu vurguladı.
- **Sabitleme:** örüntüler sabitlenmedikçe metnin herhangi bir yerinde eşleşebilir ("yüzer"). Köşeli parantezin dışındaki `^` örüntüyü başa, `$` sona sabitler. Örneğin başa sabitlenmiş `at` örüntüsü "attention" ile eşleşir, "flat" ile eşleşmez.

### 2.3 Ters bölü ile kaçırma

Ekrandaki kural şudur (ekrandan, 00:20:00): diğer karakterler kendileriyle eşleşir, ama `+?.*^$()[]{}|\` karakterleri ve çoğu zaman `/` olduğu gibi alınmaları için ters bölüyle (`\`) kaçırılmalıdır. Ekrandaki örnekler:

| Desen | Eşleştiği / eşleşmediği |
| --- | --- |
| `/10.2/` | "10Q2", "1052" ve "10.2" ile eşleşir |
| `/10\.2/` | "10.2" ile eşleşir, "10Q2" ya da "1052" ile eşleşmez |
| `/\*+/` | bir ya da daha çok yıldızla eşleşir |
| `/A:\\DIR/` | `A:\DIR` ile eşleşir |
| `/\/usr\/bin/` | "/usr/bin" ile eşleşir |

İlk satırda nokta kaçırılmadığı için "herhangi bir karakter" anlamına gelir; bu yüzden "10Q2" ve "1052" de eşleşir. İkinci satırda `\.` gerçek nokta karakteridir. Bu iki satırın sonuçları perl ile denendi ve doğrulandı.

### 2.4 Ters bölünün özel anlamları

Ters bölü harf ya da rakam gibi bir alfasayısal karakterden önce gelirse dizi özel anlam kazanır; bu genelde köşeli parantezli bir karakter sınıfının kısa biçimidir. Örneğin `\d`, `[0-9]` rakam sınıfıyla aynıdır (ekrandan, 00:20:00). Diğer kaçış dizileri:

- `\s`: boşluk karakteri (white space),
- `\t`: sekme (tab),
- `\n`: satır sonu ya da yeni satır,
- `\r`: satır başı (carriage return),
- `\f`: sayfa besleme (form feed),
- `\x` ve ardından iki onaltılık rakam: karakteri onaltılık kodla belirtir.

Hoca yeni satır karakterini deyimlerin sonunda sık kullandığımızı hatırlattı.

### 2.5 Dikey çizgi ve harf duyarsız eşleme

Dikey çizgi `|` "veya" anlamındadır. Slayttaki örnekte kullanıcının cevabı "y", "yes" ya da benzeri seçeneklerden biriyse ekrana onay mesajı yazdırılıyordu. Hoca bunu denemek için bir dosyaya klavyeden girdi alan bir satır ve bir `print` ekleyip komut isteminde çalıştırdı (ekrandan, 00:25:00):

- "y" girince çıktı "Affirmative!" oldu.
- "Y" girince de "Affirmative!" oldu.

Hoca desenin sonundaki küçük `i` harfine dikkat çekti ve onu silip yeniden çalıştırdı. Bu kez "Y" girdisi kabul edilmedi, çıktı "not" oldu (ekrandan, 00:50:00). `i` geri konunca "yes" ve "YeS" girdileri yine "Affirmative!" verdi. Açıklama: Perl büyük/küçük harfe duyarlıdır; desenin sonundaki `i` Perl'e büyük ya da küçük harfin fark etmeyeceğini söyler, yani eşlemeyi harf duyarsız yapar.

<!-- BELİRSİZ: Çalıştırılan betikteki desenin tam metni karede okunamadı; "y" ve "yes" seçeneklerini "|" ile birleştiren, sonunda `i` niteleyicisi olan bir desen olduğu altyazıdan ve ekrandaki çıktılardan anlaşılıyor. -->

Hoca slayttaki başka bir örnekte de `i` kullanılınca bir desenin farklı harf biçimlerinin hepsiyle eşleştiğini, `i` olmadan yalnız tek biçimle eşleştiğini söyledi ve Perl'de buna benzer yüzlerce örüntü eşleme olanağı bulunduğunu belirtti. Öğrencilerin klavyeden bir şey girip bu deyimle sınayan küçük betikler yazarak bunları kendilerinin denemesini önerdi.

## 3. Düzenli İfade Kavramı

Perl'deki bütün örüntü eşleme düzenli ifade (regular expression) kavramına dayanır. Düzenli ifadeler bilgisayar biliminin önemli bir parçasıdır ve yalnız bu konuya ayrılmış kitaplar vardır. Hocanın verdiği tanımlar:

- Düzenli ifadeler, neredeyse her metin örüntüsünü belirsizlik olmadan ifade etmenin standart yoludur.
- Bir karakter dizgileri kümesinden belirli dizgileri seçme mekanizmasıdır.
- Bir arama örüntüsünde bir dizgiyi ya da dizgi grubunu tanımlayan karakterler, metakarakterler ve işleçler kümesidir.
- Joker karakterler ve işlemler içeren, bir ya da daha çok olası dizgiden oluşan bir kümeyi tanımlayan dizgidir.

Kısaca regex ya da regexp diye yazılan düzenli ifade, belirli sözdizimi kurallarına göre bir dizgi kümesini tanımlayan ya da onunla eşleşen bir dizgidir. Birçok metin düzenleyici ve araç, metni belirli örüntülere göre aramak ve işlemek için düzenli ifadeleri kullanır.

Pek çok programlama dili dizgi işleme için düzenli ifadeleri destekler. Perl'de bu yetenek dilin içindedir; Python'da yerleşik değildir, ama düzenli ifadeleri kolayca kullanmayı sağlayan paketleri vardır. Hocaya göre bu bakımdan Perl, Python'dan çok daha üstündür.

## 4. Değişken Kapsamı ve Katılık

<!-- BELİRSİZ: 00:30-00:33 arasında altyazı anlamsız Türkçe çeviriye dönmüş; Perl değişken türleri (skaler, dizi, hash) ve tanımlanmadan kullanılabilen değişkenler hakkındaki anlatımın ayrıntısı çıkarılamadı. -->

Perl'de değişkenler tanımlanmadan kullanılabilir. `my` anahtar sözcüğüyle tanımlanan **sözcüksel (lexical) değişken**, Perl'de çok kullanılan bir değişken türüdür: tanımlandığı yerden içinde bulunduğu bloğun sonuna kadar yaşar. Varsayılan olarak `my` kullanmak isteğe bağlıdır, ama kodu daha sıkı kurallara uymaya zorlayabilirsiniz. Buna **katılık (strictness)** denir ve programın başına şu satır eklenerek açılır:

```perl
use strict;
```

Bu, Perl'i C gibi geleneksel dillere benzetir: değişkenler kullanılmadan önce tanımlanmalıdır. Neden gereklidir? Programlar büyüdükçe yönetmek zorlaşır; büyük programlarda daha sıkı kurallar hataları önler. Katılık açıkken Perl, program çalışmadan önce her değişkenin tanımlanıp tanımlanmadığını denetler. Ekrandaki örnek (ekrandan, 00:35:00):

```perl
# bestrict - demonstrating the effect of strictness.
use strict;
$message = "This is the message.\n";
print $message;
```

Bu kodda `$message` skaleri ne sözcüksel (`my`) ne de küresel (`our`) değişken olarak tanımlanmıştır. Program çağrılınca Perl katılık kurallarının çiğnendiğinden yakınır ve program derlenmez. Doğru kod `my` içerir:

```perl
use strict;
my $message = "This is the message.\n";
print $message;
```

Böylece `$message` sözcüksel değişken olur ve program düzeltildikten sonra çalışarak mesajı ekrana yazar. İlk sürümün derleme hatası verdiği perl ile denendi.

Alt yordamlar için de benzer bir yönerge vardır: `use subs` ile alt yordamlar programın başında bildirilir. Normalde bir alt yordam doğrudan `sub ad` biçiminde tanımlanıp kullanılabilir; ama katılık açıldıktan sonra alt yordamı çağırmadan önce bu bildirimi yapmak gerekir.

## 5. Perl Tek Satırlık Programları

### 5.1 Kökeni ve temel anahtarlar

Hoca Perl'in kökenini hatırlattı: Perl, NASA JPL laboratuvarında çalışan Larry Wall'un mesajlarını kolayca düzenlemek için yazdığı betiklerle başlamıştır. Muhtemelen komut isteminde tek satırla epey iş yapan çok sayıda kısa program yazmıştır. Uzun bir program ya da betik yazmak yerine kolay işleri komut satırında tek satırla yapma kavramına **tek satırlık program (one-liner)** denir.

Perl programları çoğu zaman şu satırla başlar (ekrandan, 00:40:00):

```text
#! /usr/bin/perl -w
```

Bu satır Unix ve Linux makineler içindir. Hoca Perl'in yorumlanmasında platformdan platforma küçük farklar olduğunu, Perl'in Windows'ta aynı kod için Unix/Linux'tan farklı davranabileceğini, bu yüzden derste bu satırı kullanmanın gerekmediğini söyledi. `-w` (warning) anahtarı, hata ayıklama konusunda görüldüğü gibi, Perl'e programcı şüpheli bir programlama alışkanlığı gösterdiğinde uyarı vermesini söyler.

`-e` anahtarı (execute) Perl'e tek tırnak içindeki program deyimlerini çalıştırmasını söyler. Anahtarlar genelde işlevlerinin ilk harfinden adlandırılır. Örneğin şu komut bir modülün doğru kurulup kurulmadığını denetler (ekrandan, 00:40:00):

```text
perl -e 'use ExampleModule'
```

### 5.2 Windows'ta tırnak farkı

Tek tırnak kuralı Unix ve Linux içindir. Windows'ta dış tırnak olarak tek tırnak yerine çift tırnak kullanılmalıdır. Ekrandaki örnekler (ekrandan, 00:45:00):

```text
Unix/Linux: perl -e 'print "Hello from a Perl one-liner.\n";'
Windows:    perl -e "print 'Hello from a Perl one-liner.\n';"
```

Tek satırlık kod doğrudan komut satırından hemen çalıştırılmak üzere Perl'e verilir. Hoca Unix biçimini Windows komut isteminde çalıştırdı ve beklentinin aksine çıktı yerine "Can't find string terminator ... anywhere before EOF" hatası aldı (ekrandan, 00:50:00). Tırnakların yerini değiştirdiğinde (dışta çift, dizgi ayracı olarak tek tırnak) komut çalıştı. Hoca Windows'un tek ve çift tırnakları Unix/Linux'tan farklı yorumladığını fark etmenin zaman aldığını, farklı platformlarda program yazanların bu farklı davranışlara dikkat etmesi gerektiğini söyledi.

> **Ek bilgi (derste anlatılmadı):** Windows çıktısında satır sonundaki `\n` yeni satır olarak değil, düz metin olarak görünür (ekranda `Hello from a Perl one-liner.\n` yazıldı). Bunun nedeni Perl'in tek tırnaklı dizgilerde `\n` gibi kaçış dizilerini yorumlamamasıdır; kaçış dizileri yalnız çift tırnaklı dizgilerde işlenir.

### 5.3 Hesap makinesi olarak kullanma

Python'da `python` yazınca Python çalışma ortamına geçilir; burada sonlandırıcı (noktalı virgül gibi) gerekmeden hesap makinesi gibi işlem yapılabilir (hoca `4+4` yazıp `8` sonucunu aldı, Ctrl+Z ile çıktı). Perl'de böyle bir ortam yoktur; bunun yerine tek satırlık programla `print` ya da `printf` içinde her türlü hesap yapılabilir. Ekrandaki örnek (ekrandan, 00:45:00):

```text
Unix/Linux: perl -e 'printf("%0.2f\n", 30000 * .12);'
Windows:    perl -e "printf('%0.2f\n', 30000 * .12);"
```

Slayttaki ilk sürümde `printf` sonrasında kapanmayan fazladan bir açılış parantezi vardı; hoca bunun bir hata olduğunu, çalıştırınca sözdizimi hatası beklediğini söyledi. Komut gerçekten "syntax error ... Execution of -e aborted due to compilation errors" verdi; parantez silinince sonuç `3600.00` oldu (ekrandan, 00:50:00). Hesap: $30000 \times 0{,}12 = 3600$, `%0.2f` biçimi iki ondalık basamakla 3600.00 yazar (perl ile doğrulandı). `printf`, yaygın `print`'in belirtilen biçimde yazdıran bir çeşididir.

`-e` anahtarının komut satırında bu şekilde kullanılması Perl dünyasında **tek satırlık program** diye bilinen şeyi oluşturur.

### 5.4 Döngülü tek satırlık programlar

Tek satırlık programlarda kullanılabilecek birçok anahtar vardır. `-n` anahtarı `-e` ile birlikte kullanılınca tek satırlık program sanki bir döngü içine alınmış gibi işlenir. Slayttaki örnek bir desenin EMBL veri dosyasında geçip geçmediğine bakıyordu:

```text
perl -ne 'print if /desen/' dosya
```

Hoca bunu kendi klasöründeki bir şiir dosyası üzerinde denedi: tırnakları Windows için çift tırnağa çevirdi, şiirde geçen iki sözcüğü `|` ile birleştiren bir desen yazdı. Program dosyayı okur, yukarıdan aşağı satır satır ilerler, verilen desenleri arar ve bulduğu satırları yazdırır. Bu tek satırlık programın karşılığı birkaç satırlık küçük bir koddur. Perl Unix'ten çok şey ödünç almıştır; Unix'te aynı işi `grep` komutu yapar.

Daha fazla seçenek de vardır. Slayttaki ikinci örnek `-n`, `-p` ve `-e` anahtarlarını birlikte kullanıyordu:

```text
perl -npe 'last if /\d{4}$/' embl.data
```

Slaytta bunun EMBL veri dosyasından "dört rakamla bitmeyen satırları yazdırdığı" söyleniyordu. Bu komutun geleneksel programdaki karşılığı beş satır kadardır; aynı işi `grep` ile yapmak biraz daha zordur.

<!-- BELİRSİZ: Slayttaki desenin tam metni karede görülmedi; altyazıdan `\d` ve "dört rakam" bilgisi alındı, desen bu bilgiyle yazıldı. -->

> **Ders sonrası not:** Slayttaki açıklama tam doğru değildir. `-p` her satırı yazdırır, `last` ise döngüyü bitirir; bu yüzden komut sonu dört rakamla biten **ilk** satıra kadar olan satırları yazar ve orada durur (o satır ve sonrası yazılmaz). Küçük bir deneme dosyasında perl ile denendi: "abc / def 1234 / ghi / jkl 5678" satırlarından yalnız "abc" yazıldı. Dört rakamla bitmeyen bütün satırları yazdırmak için `perl -ne 'print unless /\d{4}$/' dosya` kullanılmalıdır.

Komut satırı seçeneklerinin hepsini anlatacak zaman yoktu; hoca bunları Perl'in web sayfasındaki "Perl one-liner" belgelerinden aldığını, aranarak bulunabileceğini söyledi.

## 6. Başka Program Çalıştırma, İstisna Yönetimi ve Sıralama

<!-- BELİRSİZ: Teneffüsten sonra 00:55 ile 01:10 arasında altyazıda içerik yok; "Running Other Programs From Perl" başlıklı anlatımın ilk kısmı ve Perl'den program çağırmanın üç yolundan ikisi altyazıda geçmiyor. -->

### 6.1 Perl'den başka program çalıştırma

Hoca Perl içinden bir programı çağırmanın en az üç yolu olduğunu söyledi. Ekrandaki `pinvoke` adlı örnek program `use strict;` ile başlıyor, `my $result` gibi değişkenlere sonuç atıp `print` ile yazdırıyordu; komut isteminde çalıştırılınca Windows'un `dir` komutunun çıktısını, yani klasördeki dosyaların listesini verdi (ekrandan, 01:10:00). `system` çağrısı `dir` programının çalışmasını sağlar; `dir`'in çıktısı normal standart çıktı olduğu için ekranda görünür. Hoca slayttaki sonucun başka bir zamanda üretildiği için kendi çıktısından farklı göründüğünü belirtti.

> **Ek bilgi (derste anlatılmadı):** Perl'de dış program çağırmanın yaygın üç yolu `system`, ters tırnak (backtick) ve `qx//` işlecidir. `system` programın çıkış durumunu döndürür ve çıktı doğrudan ekrana gider; ters tırnak ve `qx//` ise programın çıktısını bir dizgi olarak döndürür, bu yüzden çıktı bir değişkene atanabilir.

### 6.2 İstisna yönetimi: die ve eval

Uzun bir program çalışırken bir hata olursa programın beklenmedik biçimde çökmesini istemeyiz; hatadan kurtulabilmek gerekir. Örneğin bir dosya açılmaya çalışılıyor ve dosya yoksa, programda bir denetim de yoksa program büyük olasılıkla çalışmayı durdurur. Bunun yerine `die` işlevi kullanılır; bu, durumu denetlemeyi, yani istisnaları (exception) yönetmeyi sağlar. Durumu daha iyi ele almak için `eval` işlevi de kullanılabilir. Bu konuya **istisna yönetimi** (exception handling) denir.

### 6.3 Sıralama: sort ve reverse

Sıralama, ilk programlama derslerinde öğretilen ve her dilde en çok kullanılan temel algoritmalardan biridir. Perl'in bunun için güçlü yerleşik işlevleri vardır: `sort` ve `reverse`. Slayttaki sonuçlarda:

- yerleşik `sort` alt yordamıyla dizi alfabetik olarak, A'dan Z'ye artan sırada sıralandı;
- `sort` içine farklı karşılaştırma ifadeleri konarak Z'den A'ya sıralama gibi çeşitlemeler elde edildi;
- aynı sonuç `reverse sort` ile de elde edildi.

Herhangi bir işlev hakkında daha fazla belge için komut satırında `perldoc -f sort` yazılır; bu, belgeyi ekrana basar. `perl -h` Perl'in komut satırı anahtarlarını listeler. Yardım almanın başka bir yolu da `man sort` yazmaktır.

Hoca bir disk dosyasının satırlarını artan sırada sıralayan bir betiği, daha önceki şiir dosyası üzerinde çalıştırdı. Bütün satırlar A'dan Z'ye sıralandı, ama şiirin içeriği bozuldu. Türkçe karakterler komut isteminde doğru basılmadı. Bu örnek sıralamanın nasıl çalıştığını gösteriyordu.

## 7. HERE Belgeleri

Bir program içinde birkaç satırlık bir metni olduğu gibi ekrana yazdırmak istediğimizi düşünelim. Geleneksel yol her satır için ayrı bir `print` deyimi kullanmaktır; çalıştırınca istenen metin ekrana basılır, ama her satır için `print` yazmak gerekir. Bunu her dilde yapabilirsiniz.

Perl'in **HERE belgesi** (here document) mekanizmasıyla iş kısalır (ekrandan, 01:20:00). İkinci yolda bir skaler değişken tanımlanır, metin tam görünmesi istendiği gibi yazılır ve belirlenen anahtar sözcükle bitirilir; sonra bu skaler değişken yazdırılır. Hoca örnekte değişkene "shotgun message" benzeri bir ad verdi. Çıktı tamamen aynıdır, ama `print` defalarca yazılmaz.

Üçüncü ve daha iyi yol, `print` deyiminin hemen ardından HERE belgesini başlatıp metni yazmak ve aynı anahtar sözcükle bitirmektir. Çalıştırınca yine aynı çıktı elde edilir.

> **Ek bilgi (derste anlatılmadı):** Perl'de HERE belgesinin genel biçimi `print <<END; ... metin ... END` şeklindedir; bitiş etiketi kendi satırında, satır başında ve başlangıçtaki etiketle birebir aynı yazılmalıdır. Etiket çift tırnaklı yazılırsa (`<<"END"`) metindeki değişkenler yerine konur.

HERE belgeleri özellikle dinamik HTML belgeleri üretirken yararlıdır; hoca web sayfalarına ileride kısaca değinileceğini söyledi.

## 8. Veri Kümelerini İndirme

### 8.1 Neden yerel kopya?

Web'den veri indirmek araştırmada, işte ve öğrenimin bir aşamasında hemen herkesin yaptığı bir iştir. Bu iş çok etkileşimli bir mekanizma gerektirir: tek tek veri dosyalarını indirmek için çok uygundur, ama çok sayıda dosya için zahmetlidir. Hoca derin öğrenme çalışmasını örnek verdi: binlerce veri dosyası gerekebilir ve her birini sırayla indirmek çok zaman alır. Veri kaynaklarını internet üzerinden kolayca bütünleştiren teknolojiler vardır; ama sık kullanılan veri kümelerini indirip yerelde saklamak çoğu zaman daha kullanışlıdır. Bugün bulut sistemlerinde indirmeden çalışmak da mümkündür, ama bu her zaman yapılamayabilir.

Veri kümelerini indirip yerelde saklamanın artıları:

- **Erişim kolaylığı:** veri yerel makinededir, gerektiğinde hemen alınır; bulutta ise her seferinde oturum açmak gerekir ve bu sorun yaratabilir.
- **Hız:** yerel veriye erişip üzerinde işlem yapmak genellikle uzaktaki veriye erişmekten çok daha hızlıdır.
- **Güvenilirlik:** uzaktan erişimde internet bağlantısı kopabilir ve iş baştan başlatılmak zorunda kalınabilir.
- **Esneklik.**
- **Güvenlik:** her uzak bağlantı bir güvenlik sorunu getirir; çok hassas bir veriyle çalışırken uzak bir sunucuyla veri alışverişi başlayınca o veri güvenlik ihlallerine açık hale gelir.

### 8.2 Yerel kopyanın sakıncaları

Ekrandaki liste (ekrandan, 01:30:00):

- **Eskiyen veri (stale data):** yerel kopya, veri kümesinin belli bir andaki tek seferlik anlık görüntüsüdür; bir aşamada daha yeni veriyle güncellenmesi ya da değiştirilmesi gerekir. Veri düzenli güncelleniyorsa üzerinde çalışılan veri güncel olmayabilir; veriyi başkası sağlıyorsa bu bağımlılık sorun olur.
- **Depolama:** veri bir yerde saklanmalıdır ve bazı veri kümeleri çok büyüktür. Slayta göre Protein Veri Bankası (PDB) yaklaşık 4 GB'tır ve küçük veritabanlarından biridir; dolayısıyla PDB'nin birden çok kopyasını saklamak çoğu zaman pratik değildir. Hoca PDB'nin her gün büyüdüğünü, hepsini indirmek isteyenin yeterli depolama alanı bulamayacağını söyledi. Bulut sistemleri bireylerin karşılayamayacağı kadar büyük, ölçeklenebilir depolama sunar; daha çok ödeyen daha çok alan alır.
- **Başarım (performance):** yerel çalışmanın daha hızlı olabileceği söylense de hesaplama gücü bakımından bazı algoritmalar yerelde yeterince hızlı çalışmayabilir. Hoca güncel bir örnek olarak bitcoin madenciliğini verdi: sıradan masaüstü bilgisayarla çok uzun sürer, süper bilgisayarlar ya da bulut sistemleri gerekir. Uzak sitelerde paralel hesaplama sistemleri ve küçük kurumların ya da bireylerin karşılayamayacağı yüksek başarımlı hesaplama vardır; bu durumda veriyi yerele çekmek yerine uzakta işlemek avantajlı olabilir.

### 8.3 İndirme yöntemleri

Veri kümeleri birçok yolla indirilebilir; hoca anlatımı biyoenformatik bağlamıyla sınırladı:

- **Yerleşik dizi analiz programları:** örneğin EMBOSS; web sayfasından erişilebilir ve belirli veritabanlarından veri indirmek için özel araçları vardır.
- **Unix/Linux `wget` programı:** GNU yazılım vakfından ücretsiz alınabilir; Windows'ta değil Linux sistemlerinde kullanılır. Veri kümesinin yeri biliniyorsa Linux makinesine tek bir satırla FTP sitesinden indirme yaptırılabilir. Hoca Linux'a özgü ayrıntıları atladı.
- **Perl betiği:** slaytta PDB veri kümesinden veri indiren, istisna yönetimi de içeren basit bir Perl betiği gösterildi.

## 9. Protein Veri Bankası ve Yapı Belirleme Yöntemleri

PDB, bilinen bütün proteinleri içeren bir veri bankasıdır. Proteinin ne yaptığını ve nasıl yaptığını inceleyen yapısal çalışmalarda kullanılır; örneğin proteine bağlanıp işlevini değiştiren küçük bir molekülün, yani bir ilacın tasarımında. Hoca bu veritabanlarının bilgiyi nereden aldığını açıkladı: bir biyomolekülün yapısı hakkında bilgi edinmenin birçok yolu vardır, ama atomların konumunu yararlı bir doğrulukla belirleyen iki ana yöntem X-ışını kristalografisi ve nükleer manyetik rezonanstır (NMR).

### 9.1 X-ışını kristalografisi

X-ışını kristalografisi moleküllerin üç boyutlu yapısını belirleme tekniğidir; molekül resimlerinde görülen 3B yapılar bu yolla elde edilir. Molekülün 3B yapısını atom çözünürlüğünde ortaya koyan güçlü bir araçtır. Hoca bunu yansıyan enerjiyi kullanan yöntemlerden ayırdı: burada malzemenin kırınım (diffraction) özelliği kullanılır. Kristaldeki moleküllerin ya da atomların periyodik dizilişinden X-ışını saçılmasıyla elde edilen kırınım deseninden elektron yoğunluğu yeniden kurulur.

Süreç basitçe şöyledir: bir X-ışını kaynağı, incelenen kristal ve bir dedektör vardır. Kristal X-ışınına tutulunca ışınları birçok belirli yöne kırar ve bir kırınım deseni oluşur. Kırınan ışınların açıları ve şiddetleri ölçülerek kristallograf, kristaldeki elektron yoğunluğunun 3B resmini üretir.

Bu elektron yoğunluk görüntüsünden atomların kristaldeki ortalama konumları, kimyasal bağları, düzensizlikleri ve başka bilgiler belirlenebilir (ekrandan, 01:40:00). Yöntem vitaminler, ilaçlar, proteinler ve DNA gibi nükleik asitler dahil pek çok biyolojik molekülün yapısını ve işlevini ortaya çıkarmıştır. Hocaya göre genetik çalışmalardan gelen bilginin günümüzde patlamasının nedeni budur. James Watson ve Francis Crick'in keşfettiği DNA çift sarmal yapısı da X-ışını kristalografisiyle ortaya çıkmıştır; hoca bunun rastlantısal bir keşif olmadığını vurguladı.

Görüntü yeniden kurma teknolojisindeki son gelişmeler X-ışını kristalografisini virüs parçacıkları gibi çok daha büyük yapıların analizine uygun hale getirmiştir (ekrandan, 01:40:00). Slayttaki örnekler X-ışınıyla elde edilmiş virüs kapsid yapılarıydı: çocuk felci (polio) virüsü ve hepatit B virüsü.

Yöntemin sakıncaları:

- Virüs parçacıklarından kristal elde etmek zordur; kristal ise yöntemin ön koşuludur.
- Yöntem genellikle örneklerin fizyolojik olmayan ortamlara konmasını gerektirir; bu da zaman zaman işlevle ilgisiz biçim (konformasyon) değişikliklerine yol açabilir. Hocanın açıklamasıyla, canlı değil ölü virüsle çalışılır; işlevini yitiren virüste yapısal bozulmalar da oluşabilir ve bu yanlış bilgiye yol açar.

### 9.2 Nükleer manyetik rezonans (NMR)

NMR'de kristal kullanılmaz; protein deney boyunca çözelti içinde kalır. Güçlü ve düzgün bir manyetik alan, proteinin atom çekirdeklerini iki spin durumundan birine hizalar. Bir dizi radyo frekansı darbesi bazı çekirdekleri bir spin durumundan diğerine çevirerek bu düzeni bozar. Soğurulan toplam enerji düşük olduğu için protein zarar görmez ve normal işlevini sürdürür. Sonunda çevrilmiş spin durumları normal duruma geri hizalanır ve bu sırada çekirdekler bir radyo frekansı darbesi yayar; görüntü bu yayılan sinyalden kurulur.

Enerjinin yeniden yayılmasının zamanlaması elektronik çevreye bağlıdır; bu çevrenin bir özelliği çevredeki çekirdeklerin elektrostatik perdeleme etkisidir. Çekirdekler ve onları bağlayan bağlar, spin sönüm özelliklerinden tanınabilir. Hoca görüntülemede kullanılan birçok bilgi taşıyan değişken olduğunu söyledi: yeniden hizalanma süresi, yayılan enerji miktarı gibi. Fiziğin ayrıntısına girmedi.

NMR'nin sorunu incelenebilen protein boyutudur: X-ışını kristalografisine göre oldukça düşüktür, ama gelişmektedir. Hocanın aktardığı bilgiye göre bu sınır en fazla yaklaşık 200 amino asitlik proteinlerdi; hoca günümüzde NMR yöntemlerinin çok daha yetenekli olduğunu ekledi.

İki yöntem birbirini tamamladığı için çoğu zaman birlikte kullanılır. X-ışını kristalografisi ve NMR ile belirlenen protein yapıları karşılaştırıldığında genelde birbiriyle tutarlıdır ve biyolojik olarak akla yatkındır; iki yöntem birbirinin sonucunu doğrular.

### 9.3 PDB'nin içeriği ve tarihçesi

PDB, daha önce belirlenmiş biyolojik yapıların büyük bir koleksiyonunu içerir. Yapının nasıl belirlendiğine dair deney ayrıntılarını, daha fazla bilgi için bakılacak yayınları ve diğer veritabanlarını, türetilmiş verileri de içerir. Bu bilgilerin PDB'de bulunması amaçlansa da bazı kayıtlarda eksik, tamamlanmamış ya da yanlış olabilir. Hoca eksik, eksik tamamlanmış ya da yanlış veriyle başa çıkmanın veri biliminin konusu olduğunu belirtti.

PDB, 1971'e uzanan en eski biyobilim veri depolarından biridir. Başlangıçta X-ışını kristalografisiyle belirlenen protein yapılarının 3B koordinatlarını saklıyordu. PDB'den önce yapılar genellikle dergilerde yayımlanırdı; düzenli bir veritabanı yoktu ve internet ile hesaplama teknolojisi bu kadar gelişmemişken birçok araştırmacı bilgiyi elle kendi bilgisayarlarına yeniden girerdi. Hoca bugün çevrimiçi literatürü tarayıp bu verileri doğal dil işleme teknikleriyle çıkarmanın büyük bir araştırma alanı olduğunu, kütüphaneleri elle taramak yıllar alacakken bir algoritmanın bu işi yapabileceğini, literatür çevrimiçiyse arama işlemlerinin otomatikleştirilebileceğini söyledi.

İlk benimsenen PDB veri dosyası biçimi sekiz sütun genişliğinde düz bir metin dosyasıydı; hocaya göre veritabanı adını bile hak etmiyordu. Bugün PDB'deki yapılar X-ışını kristalografisi ya da NMR ile belirlenir. PDB'deki kayıt sayısının yaklaşık 40 yıldaki büyümesi ekrandaki grafikte görülür (ekrandan, 01:50:00): yatay eksende 1976-2019 yılları, dikey eksende kayıt sayısı vardır; yıllık yayımlanan yapı sayısı ve toplam yapı sayısı iki ayrı renkle gösterilmiştir. Toplam sayı 1990'ların ortasına kadar çok düşükken sonra hızla artar ve 2019'da yaklaşık 150.000'e ulaşır; yıllık yayımlanan sayı 2010'larda 10.000 dolayındadır. Hoca büyümenin bugün de sürdüğünü söyledi.

### 9.4 PDB dosya biçimleri ve örnek yapılar

PDB, birbirine dönüştürülebilen iki biçimden birini kullanır:

- **Özgün PDB düz dosya biçimi:** genel ve oldukça yapılandırılmamış bir biçimdir. Başlangıç biçimi olduğu için araştırmacılar hâlâ yaygın kullanır; biyologlar "PDB dosyası" ya da "PDB biçimi" derken bu düz dosya biçimini kastederler.
- **mmCIF:** özgün düz dosya biçiminin yerini alması için tasarlanmış, yüksek düzeyde yapılandırılmış modern biçimdir; "yeni PDB biçimi" olarak anılır.

Örnek yapılar: 1LQT, X-ışını kristalografisiyle üretilmiş bir oksidoredüktaz enzim yapısıdır; ikinci örnek NMR ile üretilmiş tiyoredoksin protein yapısıydı. Slaytlarda bu yapıların 3B görselleri vardı. Hoca bunların yeniden kurulmuş görüntüler olduğunu, protein ve amino asit çalışmalarında her türlü görselleştirmenin bilgisayar biliminin bir alanı olan görselleştirme teknikleriyle yapıldığını ve bu konuya ileride bir-iki hafta ayrılabileceğini söyledi.

PDB yapı dosyaları internette birçok siteden indirilebilir; slaytta bir başlangıç sitesi ve Avrupa yansısını barındıran biyoenformatik enstitüsünün bağlantısı gösterildi.

### 9.5 PDB dosyasının önemli alanları

PDB veri dosyasında dizinleme, kaynakça verisi, dikkate değer özellikler, koordinatlar gibi bölümler vardır. En önemli alanların kısa tanımı (ekrandan, 01:55:00):

| Alan | Anlamı |
| --- | --- |
| HEADER | Yapının kısa tanımı, tarih ve PDB kimlik kodu |
| TITLE | Yapının başlığı |
| COMPND | Yapının kısa ayrıntıları |
| SOURCE | Yapının hangi organizmadan geldiği |
| KEYWDS | Yapıyı tanımlayan yararlı sözcük ve ifadeler |
| AUTHOR | Yapıyı veritabanına koyan bilim insanları |
| REVDAT | Son düzeltmenin tarihi |

Hoca bu alanların bir tür metaveri olduğunu söyledi; veri dosyası zaman zaman güncellendiği için düzeltme tarihi tutulur. Anlatımın devamında şu alanlar geçti (alan kısaltmaları PDB biçimindeki yaygın adlarla yazıldı, bu kısım ekranda görülmedi):

- **JRNL:** yapıyı anlatan bir ya da daha çok literatür kaynağı; bir yapı keşfedilince genelde yayımlanır ve bu alan o yayını gösterir.
- **REMARK 1 - REMARK 999:** yapıyı belirlemek için kullanılan deney yöntemlerinin ayrıntıları.
- **DBREF:** diğer veritabanlarına çapraz bağlantılar; aynı yapı başka veritabanlarında da bulunabilir.
- **SEQRES:** yapının resmi amino asit dizisi.
- **HELIX / SHEET:** proteinde bulunan ikincil yapı bölgelerinin ayrıntıları.
- **ATOM:** protein yapısındaki ya da su, kofaktör gibi diğer moleküllerdeki belirli bir atomun koordinatları.

Bir protein üzerinde ileri analiz yapacak kişi bu veritabanından o protein hakkında çok sayıda bilgiye zaten sahip olur. Bu bilginin veri dosyalarından çıkarılması örüntü eşleme ile yapılır; hoca bu tartışmayı derse koymasının nedeninin düzenli ifadeler ve örüntü eşleme kavramlarıyla bağlantı kurmak olduğunu açıkça söyledi.

### 9.6 Free R değeri ve çözünürlük

Slaytta yapının çözünürlüğü ile free R değeri arasındaki ilişkiyi inceleyen iki temsili örnek vardı; ikisi de X-ışını kristalografik yapılarının kalitesinin ölçüleridir. **Free R değeri**, model ile gözlenen X-ışını yansıma verisi arasındaki uyumu ölçen bir kalite ölçütüdür. Free R değeri ne kadar düşükse model ile gözlenen veri arasındaki uyum o kadar iyidir.

Hoca bunu şöyle açıkladı: elimizde protein yapılarının hesaplamalı bir modeli ve bu tekniklerden biri ya da ikisiyle gözlenmiş gerçek yapılar vardır. Modeli örneğin bir virüsün yayılmasıyla ilgili bir çalışmada kullanacaksak modelin doğru olması gerekir; free R değeri modellemenin kalitesini söyler.

**Yapısal arıtma** (structural refinement), model yapıyı elektron yoğunluk haritasına yinelemeli olarak oturtma sürecidir; bu arıtmanın ayrıntıları REMARK etiketinin 3. türünde saklanır. Ekrandaki alıntı (ekrandan, 02:00:00):

```text
REMARK 3 FIT TO DATA USED IN REFINEMENT.
REMARK 3 CROSS-VALIDATION METHOD : THROUGHOUT
REMARK 3 FREE R VALUE TEST SET SELECTION : RANDOM
REMARK 3 R VALUE (WORKING + TEST SET) : 0.134
REMARK 3 R VALUE (WORKING SET) : 0.134
REMARK 3 FREE R VALUE : 0.153
REMARK 3 FREE R VALUE TEST SET SIZE (%) : NULL
REMARK 3 FREE R VALUE TEST SET COUNT : 2200
```

Bu örnekte R değeri 0,134, free R değeri 0,153'tür; arıtmada çapraz doğrulama kullanılmış, test kümesi rastgele seçilmiş ve 2200 yansımadan oluşmuştur. Hoca bu değeri dosyadan bulan bir Perl programını ayrıntısına girmeden gösterdi; bu, veritabanlarının nasıl kullanılacağına bir örnekti.

> **Ek bilgi (derste anlatılmadı):** Free R değeri, arıtmaya hiç katılmayan küçük bir yansıma alt kümesi (test kümesi) üzerinden hesaplanır; R değeri ise arıtmada kullanılan verinin tamamı ya da çalışma kümesi üzerinden hesaplanır. Bu yüzden free R modelin veriye aşırı uydurulup uydurulmadığını gösteren daha tarafsız bir ölçüttür ve genelde R değerinden biraz yüksek çıkar (bu örnekte 0,153 > 0,134).

### 9.7 Artıklık

Hoca veritabanlarının çoğu zaman artık (redundant) olduğunu söyleyip artıklığın ne olduğunu sordu (bkz. Örnek Sorular). Açıklaması: bir veritabanında farklı kaynaklardan gelen A, B ve C proteinleri olsun; bunların aynı protein yapısı olduğu anlaşılıyor. Büyük olasılıkla üç farklı grup aynı yapıyı çalışmış ve neredeyse aynı bilgiyi üretmiştir. Üçü de veritabanına konursa veritabanında artıklık olur. Kaynaklar ve depolama sınırlı olduğu için bu çoğu zaman istenmez.

### 9.8 Veritabanı çapraz başvuruları ve koordinat bölümü

PDB, veritabanı adlarının ve kısaltma kodlarının bir tablosunu yayımlar. **DBREF** alt bölümü diğer biyoenformatik veritabanlarına çapraz başvuruların listesini verir; bu, araştırmacıların biyolojik veri kümelerini bütünleştirmesini kolaylaştırır. DBREF satırındaki ikinci değer PDB tanımlayıcısıdır; araştırmacılar ve otomatik ayrıştırma programları bu değere bakarak kaydın hangi yapıya ait olduğunu anlayabilir. Ekrandaki örnek satırlar (ekrandan, 02:15:00):

```text
DBREF 1LQT A 1 456 GB 13882996 AAK47528 1 456
DBREF 1LQT B 1 456 GB 13882996 AAK47528 1 456

DBREF 1AFI 1 72 SWS P04129 MERP_SHIFL 20 91

DBREF 1M7T A 1 66 SWS P10599 THIO_HUMAN 0 65
DBREF 1M7T A 67 106 SWS P00274 THIO_ECOLI 68 107
```

DBREF satırlarındaki alanlar soldan sağa belirli anlamlar taşır. Hoca bu ayrıntıları ve veri bölümünün açıklamalarını hızla geçti.

Koordinat verisi, başlıklardaki açıklama bilgisine göre oldukça düzenlidir. 1LQT X-ışını yapısının koordinat bölümünden alınan satırlar slaytta gösterildi; sayıların anlamı veri kümesinin açıklamasında verilmiştir. Sütunların belirli anlamları vardır:

| Sütunlar | Anlamı |
| --- | --- |
| 1-6 | Kayıt adı |
| 7-11 | Atom seri numarası |
| 13-16 | Atom adı |
| ... | Zincir tanımlayıcısı, kalıntı sıra numarası, kalıntı ekleme kodu |
| ... | Ångström cinsinden dik x, y ve z koordinatları |

Bu veriyi analizde kullanmadan önce veritabanından ayrıştırma (parsing) teknikleriyle çıkarmak gerekir. Slaytta bunun için bir Perl alt yordamı ve basit bir koordinat çıkarma programı vardı; hoca programda çok sayıda eşleme ve bağlama işleci kullanıldığına dikkat çekti ve programın sonucunu gösterdi.

## 10. Veritabanı Kavramları

Hoca öğrencilerin veritabanını başka derslerde ayrıntılı gördüğünü, burada yalnız kendi veritabanı anlayışını biyoenformatik bağlamında vereceğini söyledi.

### 10.1 Tablo, satır, sütun ve şema

Birçok modern bilgisayar sistemi büyük miktarda **yapılandırılmış** veri saklar; anahtar sözcük "yapılandırılmış"tır. Bu veri genellikle bir veritabanı sisteminde tutulur (ekrandan, 02:20:00).

- **Veritabanı**, bir ya da daha çok ilişkili tablonun koleksiyonudur.
- **Tablo**, bir ya da daha çok veri satırının koleksiyonudur.
- **Satır**, sütunlara dizilmiş bir ya da daha çok veri öğesinin koleksiyonudur; her satır-sütun kesişiminde bir veri öğesi bulunur.

Böylece tek veriden satırlara, satırlardan tablolara, tablolardan veritabanına giden hiyerarşik bir yapı oluşur. Bir satırın ilk sütunu bir tarih tutuyorsa her satırın ilk sütunu da tarih tutmalıdır; ikinci sütun bir ad tutuyorsa geri kalanlar da ad olmalıdır. Slayttaki örnek tablo iki sütunluydu: ilk sütun tarih, ikinci sütun ad.

Veritabanının önemli bir özelliği yapılandırılmış olmasıdır. Her sütuna açıklayıcı bir ad verilebilir; örnekte sütunlar "keşif tarihi" ve keşfi yapan "bilim insanı" olarak adlandırıldı. Bu yapı ayrıca her sütundaki veri öğesinin belirli bir türde olmasını gerektirir: keşif tarihi geçerli bir tarih, bilim insanı ise adı gösteren bir dizgi olmalıdır. Sütun adı ve tür kısıtı bilgisine genellikle **metaveri** ya da **şema** denir.

Keşifler tablosuna keşfin kendisini de eklemek için yeni bir sütun gerekir; böylece tarih, keşfeden ve keşif olmak üzere üç ilişkili sütun olur. Yeni sütunun eklenmesi tablonun yapısının güncellenmesini gerektirir.

### 10.2 Tek tablolu veritabanlarının sorunu

Bütün bilgiyi tek tabloda tutmak başka sorunlar doğurur (ekrandan, 02:25:00):

- Bir bilim insanı çok sayıda keşiften sorumluysa kimlik bilgisi ona başvuran her satıra girilmelidir; bu zaman alır ve israftır.
- Kimlik bilgisi her eklendiğinde daha önce eklenenle tam aynı biçimde girilmelidir; ne kadar çaba harcanırsa harcansın bu doğruluğa ulaşmak çoğu zaman çok zordur.
- Bilim insanının kimlik bilgisi değişirse onun keşiflerine başvuran her satır değiştirilmelidir; bu angaryadır ve istenmez.

Bu "her şey tek tabloda" sorununu çözmek için keşifler tablosu iki tabloya bölünür; her tablonun kendi sütun adları ve tür kısıtları vardır. Böylece daha düzenli tablolar elde edilir. Bir tablodaki veriyi diğer tablodaki veriyle ilişkilendirmek modern veritabanı kuramının temelidir. Bu, bu kadar çok modern veritabanı teknolojisinin neden **ilişkisel veritabanı yönetim sistemi** (RDBMS) diye adlandırıldığını da açıklar. Birbiriyle ilişkili olacak şekilde tasarlanmış tablolar topluluğuna veritabanı denir; bu, veritabanının modern anlayışıdır.

### 10.3 Veritabanı sistemi

**Veritabanı sistemi**, bir ya da daha çok veritabanını tanımlama ve işleme mekanizması sağlayan bilgisayar programı ya da program grubudur. Bir veritabanı sistemi:

- veritabanlarının, tabloların ve sütunların oluşturulup adlandırılmasını ve yapıların tanımlanmasını sağlar;
- veritabanındaki veriyi ekleme, silme, güncelleme ve veriyle etkileşim mekanizmaları sunar;
- tablolardaki verinin aranmasını, sıralanmasını, dilimlenmesini ve çapraz başvurulmasını sağlar;
- rapor üretir ve hesap yapar.

### 10.4 Mevcut veritabanı sistemleri

Veritabanı sistemleri birçok ölçüte göre sınıflandırılabilir; hoca ölçeğe göre bir sınıflama verdi:

- **Kişisel veritabanı sistemleri:** PC'lerde çalışmak üzere tasarlanmıştır; Access, Paradox, FileMaker, dBase (ekrandan, 02:30:00). Maliyetleri makuldür, birkaç yüz dolar düzeyindedir.
- **Kurumsal veritabanı sistemleri:** çok büyük miktarda verinin verimli saklanması ve alınması için tasarlanmıştır. Bireylerin karşılayamayacağı kadar pahalıdır (yüz binlerce, bazen milyonlarca dolar); yalnız büyük kurum ve şirketler kullanır. Örnekler: Ingres, SQL Server, Informix, Oracle.
- **Açık kaynak veritabanı sistemleri:** genelde ücretsizdir, özellikle Linux altında kullanılır; PostgreSQL, MySQL.

Bir veritabanı sistemi seçerken temel etkenler:

- saklanacak veri miktarı (en önemli etken),
- verinin küçük bir kişisel projeyi mi yoksa büyük bir ortak projeyi mi desteklediği,
- veritabanı sistemi almak için ne kadar bütçe ayrılabileceği; hoca kişisel bilgisayarda kullanılacak bir sistem için binlerce, milyonlarca harcamanın anlamsız olduğunu söyledi.

### 10.5 SQL, MySQL ve Perl DBI

SQL (Structured Query Language), veritabanlarının dilidir ve veriyi tanımlamak için kullanılır. Hoca SQL'in sağladığı iki olanağı öğrencilere sordu (bkz. Örnek Sorular). Bir veritabanı için önce onu oluşturmak, sonra işleyebilmek gerekir:

- **Veri tanımlama dili (DDL):** veritabanını oluşturmak için kullanılır; veritabanı oluşturma mekanizması sağlar.
- **Veri işleme dili (DML):** oluşturulmuş veritabanını işlemeyi sağlar; tablolardaki veriyle çalışma mekanizması sunar. Veritabanı oluşturulduktan sonra veri öğelerine gidip değiştirmek, güncellemek, silmek için DML gerekir.

MySQL modern, yetenekli ve SQL destekli bir veritabanı sistemidir; açık kaynaktır ve MySQL web sitesinden ücretsiz indirilebilir (ekrandan, 02:35:00). Birçok Linux sisteminde önceden kurulu gelir, Windows'a da kurulabilir. Slaytta SwissProt ve EMBL gibi daha önce anılan veri dosyalarıyla SQL'de veritabanı oluşturma örnekleri vardı; hoca bunları ayrıntısına girmeden geçti.

Hoca burada biyoenformatiğin çok disiplinli bir alan olduğunu vurguladı: programlama, matematik, istatistik, bilgisayarla görselleştirme, biyoloji, veritabanı, düzenli ifadeler gibi birçok alanda bilgi gerektirir; birçok farklı alanla tanışık olmak gerekmesi biyoenformatiğin gerçek bir zorluğudur.

Çıktıyı ve girdiyi özelleştirmek için veritabanını bir programlama ortamı içinden programlayabilmek gerekir. Perl bunu paketlerle sağlar: Perl modüllerinin dağıtım sitesi CPAN'dan alınan **DBI** (database interface ya da database independent interface) modülü veritabanlarını kolayca işlemeyi sağlar. DBI kurulduktan sonra Perl ile veritabanı oluşturulabilir ve işlenebilir; slaytta veritabanı adı, kullanıcı ve parola değişkenleriyle bağlantı kuran örnek bir işlev vardı.

## 11. Dizi Erişim Sistemleri ve Veri Biçimleri

Biyoenformatikte önemli bir program grubu da **dizi erişim sistemleri**dir (Sequence Retrieval System, SRS); dizileri kolayca almak için kullanılırlar. Bu programların bir kısmı veritabanlarını kuran araştırma merkezlerince, bir kısmı biyoenformatik alanı için program üreten ticari şirketlerce geliştirilmiştir. Hoca böyle bir şirket olarak Lion Biosciences'ı andı ve SRS'nin ilk olarak bu şirket tarafından geliştirildiğini söyledi. Slaytta bir SRS veritabanı seçim sayfası örneği vardı; hoca slaytlardaki bazı bağlantıların artık çalışmıyor olabileceğini belirtti.

> **Ders sonrası not:** Hoca SRS'nin ilk olarak Lion Biosciences tarafından geliştirildiğini söyledi; SRS büyük olasılıkla ilk olarak EMBL'de geliştirilmiş, daha sonra Lion Bioscience tarafından ticari olarak sürdürülmüştür.

Hocanın bu kısımdaki önemli uyarısı veri biçimleriyle ilgiliydi:

> **Hocanın vurgusu:** Kesinlikle gerekmedikçe yeni bir veri biçimi yaratmayın. Çoğu durumda kusursuz olmasa bile yerleşik kurallara uyarsanız veriyi işlemek çok daha kolay olur. Ancak sizin veri gösterim yönteminiz alanı köklü biçimde değiştirecekse durum farklıdır.

## 12. Web Teknolojileri

### 12.1 Web geliştirme altyapısı

Biyoenformatikte yoğun kullanılan bir başka teknoloji web teknolojileridir. Web teknolojileri 1991'de başlamış ve son 30 yılda büyük bir gelişme göstermiştir (hoca önce "20 yıl önce" deyip 30 yıl olarak düzeltti). Web teknolojileri bir geliştirme altyapısı gerektirir; bileşenleri (ekrandan, 02:45:00):

- **Web sunucusu:** bir bilgisayar sistemine yüklendiğinde veri ve uygulamaların yayımlanmasını sağlayan programdır. Yayımlanan bunlara topluca **içerik** (content) denir. Örnekler: Apache, Jigsaw, Microsoft IIS.
- **Web istemcisi:** bir web sunucusundan içerik isteyip bunu grafik bir pencerede gösteren, kullanıcının içerikle etkileşmesini sağlayan programdır. Yaygın adı **web tarayıcısıdır**; Chrome, Netscape, Firefox birer web istemcisi yazılımıdır.
- **Taşıma protokolü:** web sunucusu ile istemcinin birbiriyle iletişim kurarken kullandığı dildir; sunucu ve istemcinin uyması gereken kuralları tanımlar. Bu, HTTP'dir (hypertext transfer protocol). Hoca öğrencilerin bunu veri iletişimi dersinde göreceğini söyledi.
- **İçerik:** HTML (hypertext markup language) adlı özel bir dille oluşturulur.
- Bu altyapının uzantıları olarak **istemci tarafı programlama** ve **sunucu tarafı programlama**, ayrıca veriyi istemciye sunmak için **arka uç veritabanı teknolojisi**.

> **Ders sonrası not:** Hoca HTTP'nin açılımını "hypertext transport protocol" olarak söyledi; doğru açılım "hypertext transfer protocol"dür.

### 12.2 Web sayfası oluşturmanın üç yolu

- **Elle oluşturma:** bir metin düzenleyici kullanılır; HTML kodu yazmayı biliyorsanız yalnız HTML ile statik bir web sayfası kodlayabilirsiniz.
- **Hazır araçlar:** Dreamweaver gibi paketler, Microsoft Office ya da başka üçüncü taraf programlarla çok grafiksel web sayfaları hazırlanabilir.
- **Dinamik oluşturma:** sayfaya her erişildiğinde değişmesi gereken sayfalar elle hazırlanamaz; bunun için sunucu tarafı web programlama gerekir. PHP gibi herhangi bir web programlama dili, Perl de kullanılabilir.

Perl ile HTML sayfası üretmek için HERE belgeleri kullanılabilir. Slaytta önce Composer adlı bir web sayfası hazırlama programıyla oluşturulmuş basit bir HTML sayfası, ardından aynı sayfayı HERE belgesiyle üreten bir Perl programı vardı; bu hâlâ statik bir sayfadır. Perl ayrıca web sayfası oluşturmayı kolaylaştıran **CGI** modülünü sunar. Dinamik sayfa için slayttaki örnek o anki saat ve tarihi gösteren bir sayfaydı: sayfaya her erişildiğinde zaman değiştiği için sayfa da değişmelidir ve bunun programlanması gerekir.

> **Ders sonrası not:** Altyazıda CGI'nin açılımı "Common Gate Interface" olarak geçiyor; doğru açılım "Common Gateway Interface"dir.

Web sayfalarında güvenlik önemlidir. Perl daha güvenli seçenekler için bazı işlevler sunar; buna **taint modu** denir. Hoca bu konunun ayrıntısına girmedi.

### 12.3 Web otomasyonu

Bir web sayfasındaki bir veri öğesine yüz kez erişmek gerektiğini düşünelim; bunu elle yapmak çok zaman alır. Bunun yerine Perl'in web otomasyon yeteneğiyle bu erişim otomatikleştirilebilir. Bunun için Perl'in **Mechanize** modülü kullanılır. Bir web sayfasına sık sık erişmek gerekiyorsa Mechanize ile sayfaya erişilir ve düzenli ifadelerle istenen şey denetlenir. Slaytta böyle bir otomasyon programı örneği vardı. Program çalıştırıldığında işini otomatik olarak yapar; bu özellikle internetteki veriye erişmek için yararlıdır. Örneğin belirli bir protein hakkında bilgi arıyorsanız aramayı otomatikleştirip programı başlatır ve sonuçları beklersiniz.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:41:56): Windows komut isteminde `perl -e 'print "Hello from a Perl one-liner.\n";'` çalıştırılırsa ekrana "Hello from a Perl one-liner." yazılır mı?

> **Çözüm:** Yazılmaz. Windows tek ve çift tırnakları Unix/Linux'tan farklı yorumlar ve komut "Can't find string terminator" hatası verir (ekrandan, 00:50:00). Windows'ta dış tırnak çift, iç tırnak tek olmalıdır: `perl -e "print 'Hello from a Perl one-liner.\n';"`. Bu biçimle komut çalışır.

**Soru 2** (ekrandan, 00:45:00): `perl -e "printf ('%0.2f\n', 30000 * .12;"` komutu ne verir, nasıl düzeltilir?

> **Çözüm:** `printf` sonrasındaki açılış parantezi kapanmadığı için sözdizimi hatası verir. Hoca parantezi silip `perl -e "printf '%0.2f\n', 30000 * .12;"` biçiminde çalıştırdı ve sonuç `3600.00` oldu (ekrandan, 00:50:00). $30000 \times 0{,}12 = 3600$; `%0.2f` iki ondalık basamak yazar.

**Soru 3** (derste sözlü, 02:00:20): Veritabanında artıklık (redundancy) ne demektir?

> **Çözüm:** Hoca cevabı şöyle verdi: farklı kaynaklardan gelen A, B, C proteinlerinin aslında aynı protein yapısı olduğu anlaşılırsa ve üçü de veritabanına konmuşsa veritabanında artıklık vardır. Aynı bilgi birden çok kez saklanır; kaynaklar ve depolama sınırlı olduğu için istenmez.

**Soru 4** (derste sözlü, 02:32:30): SQL'in sağladığı iki olanak nedir?

> **Çözüm:** Veritabanını oluşturmak için veri tanımlama dili (DDL) ve oluşturulmuş veritabanındaki veriyi değiştirmek, güncellemek, silmek için veri işleme dili (DML). Derste DML cevabını bir öğrenci verdi, hoca onayladı.

**Soru 5** (derste sözlü, 02:44:30): Bir web istemcisi örneği verin.

> **Çözüm:** Chrome, Netscape, Firefox; yani web tarayıcıları. Web istemcisinin yaygın adı web tarayıcısıdır.

**Soru 6** (derste sözlü, 02:46:50): Web sunucusu ile istemcinin iletişim kurarken kullandığı taşıma protokolü nedir? Tarayıcının adres satırının başında görünen kısım neyi gösterir?

> **Çözüm:** Adres satırının başındaki kısım kullanılan protokolü tanımlar; bu HTTP'dir (adres satırında HTTPS olarak da görülebilir). Sunucu ve istemcinin uyması gereken kuralları belirler.

**Soru 7** (derste sözlü, 02:57:21): Her sabah belirli saatlerde değişen bir haber sitesi statik mi, dinamik mi? Değişiklik elle yapılıyorsa statik sayılmaz mı?

> **Çözüm (hocanın cevabı):** Tasarıma bağlıdır. Haberler bir haber ajansından otomatik olarak çekiliyorsa sayfa dinamiktir; biri her sabah ya da gece belli saatte gidip sayfayı elle güncelliyorsa sayfa günlük olarak statiktir. Hoca saat uygulamasını da örnek verdi: kuramsal olarak birini koyup her an saati elle değiştirmek mümkündür, ama uygulamada saat gösteren bir sayfa dinamik olmadan yapılamaz. Hocaya göre günümüzün haber kaynakları büyük olasılıkla haberleri sürekli dinamik olarak yüklemektedir.

## Dersin Toparlaması

Bu derste Perl'in biyoenformatikte neden bu kadar kullanıldığının arkasındaki temel araç, yani örüntü eşleme ve düzenli ifadeler ele alındı: bağlama (`=~`) ve olumsuz bağlama (`!~`) işleçleri, eşleme işleci `m//`, tekrar belirteçleri, karakter sınıfları, sabitleme, ters bölüyle kaçırma ve `/i` ile harf duyarsız eşleme. Ardından büyük programlarda hataları önleyen `use strict` ve `my` ile değişken kapsamı, komut satırında hızlı iş görmeyi sağlayan tek satırlık programlar (ve Windows ile Unix arasındaki tırnak farkı), başka programları çağırma, `die`/`eval` ile istisna yönetimi, `sort`/`reverse` ile sıralama ve HERE belgeleri gösterildi.

Dersin ikinci yarısında bu araçların biyolojik veriye nasıl uygulandığı görüldü. Veri kümelerini yerelde saklamanın artı ve eksileri tartışıldı; PDB'nin içeriği, yapıları belirleyen X-ışını kristalografisi ve NMR yöntemleri, PDB dosya biçimleri ve alanları, free R gibi kalite ölçütleri ve bu bilginin örüntü eşleme ile nasıl çıkarıldığı anlatıldı. Son olarak ilişkisel veritabanı kavramları, SQL ve Perl DBI, dizi erişim sistemleri ve dinamik web sayfaları ile web otomasyonu dahil web teknolojileri biyoenformatik bağlamına yerleştirildi. Hoca bu dersle Perl ve biyoenformatiğin teknolojik tarafına ilişkin anlatımı tamamladığını belirtti.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
