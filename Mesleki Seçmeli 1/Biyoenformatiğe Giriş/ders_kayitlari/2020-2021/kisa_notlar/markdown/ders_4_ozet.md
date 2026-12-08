# Ders 4 Çalışma Özeti: Perl ve Python'a Giriş: Programlama Yapıları, Hata Ayıklama, Girdi/Çıktı, Değişkenler ve Operatörler

## Genel Konular

- Programlama kavramı ve adım adım iyileştirme
  - Programlama, bir problemi çözmek için istenen işi yapan programları oluşturma yöntemidir; problem önce algoritmaya, sonra programlama dili ifadelerine dönüştürülür.
  - Adım adım iyileştirmede (stepwise refinement) problem tanımı alt görevlere, alt görevler daha küçük alt görevlere bölünür; bu süreç doğrudan yazılabilecek talimatlara inene kadar sürer. Bu süreçte hata ayıklama (debugging) özellikle önemlidir.
- Üç temel programlama yapısı (ekrandan, 00:10:00)
  - Sıralı (sequential): alt görev 1 bitince alt görev 2'ye geçilir.
  - Koşullu (conditional): test koşulu doğruysa bir alt görev, yanlışsa diğeri yapılır.
  - Yinelemeli (iterative): koşul doğru olduğu sürece alt görev tekrar tekrar yapılır. Slayttaki örnek: "Dosyanın her elemanını kontrol et ve eşleşen karakterleri say" görevi, "kontrol edilecek karakter kaldı mı?" sorusuyla dönen bir döngüye ("sonraki karakteri kontrol et, eşleşirse say") dönüştürülür.
- Neden program yazılır?
  - Elle yapılacak bilgisayar işlerini otomatikleştirmek, zaman kazanmak, aynı analizi çok sayıda veri dosyasında çalıştırmak, yeni analiz yöntemleri geliştirmek.
- Perl ve Python karşılaştırması (ekrandan, 00:15:00)
  - Perl: temelleri kolay öğrenilir; metinle çalışmak için güçlü fonksiyonları vardır (arama ve çıkarma, değiştirme, birleştirme); başka programları denetleyebilir; ücretsizdir ve bütün işletim sistemlerinde vardır; biyoenformatikte en popüler dildir; çok sayıda hazır modülü vardır; nesneye yönelik programlamayı destekler; platformlar arası uyumludur.
  - Python: öğrenmesi ve kullanması kolaydır; olgun ve destekleyici bir topluluğu vardır; yüzlerce kütüphane ve çatı (framework) sunar; ücretsizdir; çok yönlülük, verimlilik, güvenilirlik, esneklik ve hız sağlar; büyük veri, makine öğrenmesi ve bulut bilişimin ana dilidir; baştan tamamen nesneye yönelik tasarlanmıştır; platformlar arası uyumludur.
  - Gerçek zamanlı, çok hızlı algoritmalar için Python yerine Julia gibi diller öne çıkar.
- Perl ve Python'un kökeni
  - Perl, "Practical Extraction and Report Language" kısaltmasıdır. Larry Wall tarafından metin işleme amacıyla bir "yapıştırıcı dil" (glue language) olarak başlatılmış, Unix ile bağları güçlüdür. Biyolojideki ana veri karakter/metin olduğu için biyologlar tarafından da genişletilmiştir. Mottosu: "Bir işi yapmanın birden fazla yolu vardır."
  - Python bir kısaltma değildir; adını Monty Python komedi grubundan alır. 1980'lerin sonunda Guido van Rossum tarafından ABC dilinin ardılı olarak tasarlanmıştır. Felsefesinden örnekler: "Güzel, çirkinden iyidir", "Açık, örtük olandan iyidir", "Basit, karmaşıktan iyidir", "Karmaşık, girift olandan iyidir", "Okunabilirlik önemlidir".
- Kurulum ve yardım (ekrandan, 00:25:00)
  - Perl: perl.org, önerilen IDE Padre; kurulum kontrolü `perl -v`; modül kurmak için önce `cpan App::cpanminus`, sonra `cpanm Module::Name`.
  - Python: python.org; IDE'ler Spyder, PyCharm, Thonny, Atom, Jupyter; kontrol `python --version`; paket kurma `python -m pip install SomePackage`.
  - IDE şart değildir; herhangi bir metin düzenleyicide yazılıp komut satırından çalıştırılabilir (`perl dosya.pl`, `python dosya.py`).
  - Perl'de bir fonksiyonun yardımı komut satırından `perldoc -f print` ile alınır; Python'da önce `python` ile çalışma ortamına girilip `help()` kullanılır.
- Perl ve Python yorumlanan mı, derlenen mi?
  - Hocaya göre ikisi de Java'ya benzer biçimde ara bir yerdedir: program bir kerede okunup derlenir, doğrudan makine kodu yerine sanal makine kodu (bytecode) üretilir ve bir çalışma ortamında yürütülür. Bu yüzden betik (scripting) dilleri olarak da anılırlar ve platformlar arası uyumludurlar.
- İlk program ve deyimler
  - Perl'de her deyim noktalı virgülle biter; derleyici noktalı virgülü satır sonu değil deyim sonu olarak yorumlar. `\n` yeni satırdır.
  - Python'da deyim sonu karakteri gerekmez; çift tırnak yerine tek tırnak da geçerlidir.
  - Shebang satırı: `#! /usr/bin/perl -w`. `#` ile başlayan satırlar yorumdur; ama ilk satırdaki `#!` birleşimi Unix'e dosyanın hangi yorumlayıcıya verileceğini söyler (ekrandan, 00:55:00). Windows'ta gerekmez.
- Hata ayıklama
  - Perl `-c` anahtarı: betiği çalıştırmadan derlemeyi dener, sözdizimi hatalarını bulur (ekrandan, 00:40:00).
  - Perl `-w` anahtarı: olası sorunlar için uyarı verir (anlamsal hataları bir ölçüde yakalar). `-c` ve `-w` birlikte kullanılabilir.
  - `use strict` pragması: bütün değişkenlerin kullanılmadan önce tanımlanmasını zorunlu kılar. Pragma, derleyicinin girdiyi nasıl işleyeceğini belirten dil yapısıdır.
  - Python'da `print` ile ara değerleri yazdırmanın yanında yerleşik hata ayıklayıcı `pdb` vardır: `import pdb; pdb.set_trace()` satırına gelindiğinde komut istemi açılır ve `list`, `up`, `down`, `step`, `next`, `break` gibi komutlar kullanılır (ekrandan, 00:50:00).
- Yineleme ve seçim (Perl)
  - Perl'de temel döngü yapısı `while`'dır. Koşulu hep doğru olan döngü sonsuza kadar çalışır, Ctrl+C ile durdurulur.
  - Seçim yapısı C'deki `if ... elsif ... else` biçimine çok benzer.
  - "Tek mi çift mi" programının üç sürümü: düzenli yazılmış, aynı kodun okunması zor biçimde sıkıştırılmış hali ("terrible") ve `%` (mod) operatörüyle kısaltılmış hali.
- Veri dosyalarını işleme ve standart akışlar
  - `getlines` programı `<>` ile veri okur. Argümansız çalışınca klavyeden (standart girdi) okur; komut satırında dosya adları verilirse bu dosyaların içeriğini sırayla okuyup yazdırır. Dosyalar Perl programı olsa bile çalıştırılmaz, veri olarak okunur.
  - Program adından sonra gelen öğelere komut satırı argümanları (parametreleri) denir.
  - Her programın en az üç standart akışı vardır: STDIN (varsayılan klavye), STDOUT (varsayılan ekran), STDERR (hata mesajları, varsayılan ekran).
  - `>` yönlendirme operatörü çıktıyı ekrandan dosyaya yönlendirir.
- Düzenli ifadelere giriş (ekrandan, 01:40:00)
  - `patterns` programı: `print $line if $line =~ /even/;` yalnız "even" içeren satırları yazar.
  - `=~` bağlama (binding) operatörü, değişkeni bir örüntüyle karşılaştırır; örüntüyü çevreleyen `/` karakterleri sınırlayıcıdır (delimiter).
  - Bildirimsel (declarative) dil "ne istendiğini", yordamsal (procedural) dil "sonuca nasıl ulaşılacağını" tanımlar; Perl düzenli ifadeleriyle ikisinin arasındadır.
- Dosya tanıtıcıları (filehandle)
  - `open OUTPUT, ">output.txt"; print OUTPUT "hello world\n"; close OUTPUT;` (ekrandan, 02:00:00).
  - `DNA` dosyasını satır satır okuyup `DNAcopy` dosyasına kopyalama örneği (ekrandan, 02:05:00).
  - Dosya açılamazsa programın kontrolsüz çökmemesi için `die`, uyarı için `warn` kullanılır; açılan tanıtıcı kapatılmalıdır.
- Perl değişkenleri
  - Perl "tipsiz" bir dildir: değişkenin tipini bildirmeye zorlamaz; tip, atanan değere göre belirlenir. Üç yerleşik tür vardır: skaler, dizi, hash.
  - Skaler (`$`): tek değer tutar (dize, tamsayı, kayan noktalı sayı, nesne, referans, hatta bütün bir dosya).
  - Dizi (`@`): `@desimal = ("bir", "iki", "uc", ... "dokuz");` Elemanlara `$desimal[0]` ile erişilir; indeks 0'dan başlar. Bir dizide farklı tipler karışık bulunabilir (C'den farklı olarak).
  - Diziye eleman ekleme: `$#desimal` son indeksi verir; `$desimal[$#desimal + 1] = "on";` ya da `push` fonksiyonu.
  - Hash (`%`), ilişkisel (associative) dizidir: değerleri indeksle değil anahtarla ilişkilendirir. Tek değere `$hash{anahtar}` ile erişilir. `keys`, `values`, `delete`, `exists` fonksiyonları vardır.
- Dize ve dizi fonksiyonları
  - `length` dize uzunluğunu, `index` bir karakterin ilk konumunu, `rindex` sağdan ilk (yani son) konumunu verir.
  - `qw` boşlukla ayrılmış kelimeleri diziye çevirir; `split(//, $dize)` dizeyi karakter dizisine çevirir.
- Perl operatörleri
  - Aritmetik: `+ - * / % **`; atama: `= += -= *= /= %= **=`; artırma/azaltma: `++ --`.
  - Dize birleştirme `.` ve `.=`.
  - Sayısal karşılaştırma: `== != < > <= >=`; dize karşılaştırma: `eq ne gt lt ge le`.
  - Mantıksal: `&&` (VE), `||` (VEYA), `!` (DEĞİL) (ekrandan, 02:40:00).
- Alt programlar (subroutine)
  - Perl'de fonksiyonlara alt program denir; `sub` ile başlar, argüman listesi alır, deyimleri yürütür ve `return` ile sonucu ana programa döndürür. Örnek: üçgen alanını hesaplayan alt program.

## Hocanın Özellikle Vurguladığı Kısımlar

- Derste ana dil Perl'dir; Python, öğrencilerin başka derslerde gördüğü varsayılarak yalnız karşılaştırma için anılır.
  - Perl, metin işlemedeki gücü nedeniyle biyoenformatikte en yaygın dildir; Python ise veri bilimi ve yapay zekânın ana dilidir.
- Hata ayıklama çok önemlidir.
  - Sözdizimi hataları (`-c`) ile anlamsal/mantıksal hatalar (`-w`) ayrımına dikkat edilmelidir: sözdizimi doğru olan bir program hiçbir şey yapmayabilir.
- Windows düzenleyicilerinin otomatik koyduğu "akıllı" tırnak karakterleri koda yapıştırılırsa program çalışmaz; düz tırnak kullanılmalıdır.
- Perl'de dizi indeksi 0'dan başlar; 0. indeks birinci elemandır, onuncu elemanın indeksi 9'dur.
- `chomp` ile girişteki satır sonu karakteri silinmelidir: klavyeden sayı girip Enter'a basınca değişkene satır sonu karakteri de eklenir.
- Perl'in mottosu "bir işi yapmanın birden fazla yolu vardır"; iyi bir dil programcıya en uygun çözümü seçme olanağı vermelidir.
- Kodu okunaklı yazmak gerekir; "terrible" sürüm aynı sonucu verse de okunması zordur.

## Kısa Tekrar Notları

- Üç temel yapı: sıralı, koşullu, yinelemeli.
- Perl = Practical Extraction and Report Language; Python adını Monty Python'dan alır.
- Kontrol: `perl -v`, `python --version`; yardım: `perldoc -f fonksiyon`, Python'da `help()`.
- Perl deyimleri `;` ile biter; Python'da gerekmez.
- `perl -c` sözdizimi denetimi, `perl -w` uyarılar, `use strict` değişken bildirimi zorunluluğu.
- Python hata ayıklayıcısı: `import pdb; pdb.set_trace()`.
- Shebang: `#! /usr/bin/perl -w`.
- STDIN, STDOUT, STDERR; `<>` ve `<STDIN>` okuma, `>` yönlendirme.
- `=~ /örüntü/` bağlama operatörü ile düzenli ifade eşleme.
- `open`, `print TANITICI`, `close`; hata için `die`, uyarı için `warn`.
- `$` skaler, `@` dizi, `%` hash; `$#dizi` son indeks; `push` ile ekleme.
- `length`, `index`, `rindex`, `qw`, `split`.
- Sayılar için `==`, dizeler için `eq`; mantıksal `&& || !`.
- Alt program: `sub ad { ... return ...; }`.

## Detaylı Açıklamalar

- **Adım adım iyileştirme ve yinelemeli yapı:** Biyoenformatikte sık görülen bir görev, bir dosyadaki karakterleri kontrol edip belirli karakterlerin sayısını bulmaktır. Bu görev tek kutuda "her elemanı kontrol et ve eşleşenleri say" diye yazılır, sonra yinelemeli yapıya açılır: "Kontrol edilecek karakter kaldı mı?" sorusu doğruysa sonraki karakter kontrol edilip eşleşirse sayılır ve soruya geri dönülür; yanlışsa döngüden çıkılır (ekrandan, 00:10:00).
- **Perl ve Python'un çalışma modeli:** Hoca bu iki dili yalnız yorumlanan dil saymanın kısmen doğru olduğunu söyledi. Kaynak kod önce bir kerede okunup ara bir koda (bytecode) çevrilir, sonra çalışma ortamında yürütülür. Java'daki bu yaklaşım platform bağımsızlığını sağlar; Perl ve Python'un platformlar arası uyumluluğu da buradan gelir.
  - **Ders sonrası not:** Python kaynak kodu gerçekten bytecode'a (`.pyc`) derlenip Python sanal makinesinde çalıştırılır. Perl ise kodu bellekte bir iç yapıya (op ağacı) derleyip hemen yorumlar; Java gibi taşınabilir bir bytecode dosyası üretmez. Ortak nokta "önce bütün programın derlenmesi, sonra çalıştırılması"dır.
- **İlk program:** `merhaba.pl` dosyasında tek satır vardır (ekrandan, 00:35:00):

  ```perl
  print "1. merhaba\n 2. hello\n  3. selam\n";
  ```

  `\n` satır sonu olduğu için üç ifade alt alta yazdırılır. Aynı program Python'da noktalı virgülsüz yazılır ve tek tırnak da kullanılabilir.
- **Sözdizimi ve anlamsal hata:** Kapanış çift tırnağı unutulursa `perl -c` "Can't find string terminator" hatası verir. Bir dize sabitinin tek başına deyim olarak yazılması sözdizimi açısından doğrudur, `-c` "syntax OK" der, program çalışır ama hiçbir şey yapmaz. `-w` ile çalıştırıldığında Perl "Useless use of a constant ... in void context" uyarısını verir (uyarı metni ajan tarafından Perl ile denendi). <!-- BELİRSİZ: Derste gösterilen hatalı örnek dosyaların tam içeriği karelerde görünmüyor. -->
- **pdb örneği:** Hoca kullanıcıdan sayı alan küçük bir Python programını çalıştırdı. Sayı 2 girildiğinde "Positive number", 0 girildiğinde "Zero" yazdırıldı. Programın, sayı sıfır olduğunda `import pdb; pdb.set_trace()` satırına giden sürümünde ise 0 girilince `(Pdb)` istemi açıldı; hoca oturumu kapatınca `bdb.BdbQuit` ile çıkıldı (ekrandan, 01:00:00).
- **getlines ve komut satırı argümanları:** `perl getlines.pl` argümansız çalıştırılınca klavyeden girilen her satırı (1, q, 1.56 gibi) aynen geri yazar; sayı, karakter, dize, kesirli sayı arasında ayrım yapmaz (ekrandan, 01:25:00). `perl getlines.pl oddevent.pl` komutu iki programı sırayla çalıştırmaz; ikinci dosyayı veri olarak okuyup içeriğini ekrana yazar (ekrandan, 01:30:00). Üç dosya adı verilirse üçünün içeriği sırayla yazdırılır.
- **Düzenli ifade örneği:** `patterns` programı (ekrandan, 01:40:00):

  ```perl
  #! /usr/bin/perl -w
  # The 'patterns' program - introducing regular expressions.
  while ( $line = <> )
  {
      print $line if $line =~ /even/;
  }
  ```

  "terrible" programı bu programa veri olarak verilince yalnız "even" geçen satırlar yazdırıldı; "even" içermeyen bir hoş geldin dosyasında hiçbir şey yazdırılmadı.
- **Standart girdi ve chomp:** İki sayıyı toplayan program (ekrandan, 01:50:00):

  ```perl
  print "Enter a number: ";
  $a = <STDIN>;     #<> is okay too
  print "Enter another number: ";
  $b = <STDIN>;     #<> is okay too
  chomp $a;  #  chomp : removes \n from string
  chomp $b;  #  chomp : removes \n from string
  $c = $a + $b;
  print "The sum of the numbers that you entered is $c";
  ```

  13 ve 5 girilince sonuç 18 oldu. Çıktı `>` ile dosyaya yönlendirildiğinde ekranda istem görünmedi; 4 ve 5 girildikten sonra dosyada toplam 9 yazıyordu. Slayttaki nota göre `$a` yazılmazsa varsayılan değişken `$_` kullanılır.
  - **Ders sonrası not:** Perl, sayısal işlemde sondaki satır sonu karakterini görmezden gelir; `"13\n" + "5\n"` yine 18 verir (ajan Perl ile denedi). `chomp`'ın asıl etkisi değeri yazdırırken ve dize karşılaştırırken görülür.
- **Dizi örneği ve son indeks:** `@desimal = ("bir", "iki", "uc", ... "dokuz");` dizisinde `$desimal[0]` "bir"dir. Yeni eleman `$desimal[$#desimal + 1] = "on";` ile eklenir (ekrandan, 02:20:00).
  - **Ders sonrası not:** Hoca örnekte son indeksin 9, yeni elemanın indeksinin 10 olacağını söyledi. "bir"den "dokuz"a 9 eleman varsa son indeks 8'dir; "on" 9. indekse, yani 10. eleman olarak eklenir (ajan Perl ile denedi).
- **Hash'in tanımı:** Hoca bir yerde hash'i "dizilerin dizisi ya da çok boyutlu dizi" diye andı, sonra doğru tanımı verdi.
  - **Ders sonrası not:** Hash çok boyutlu dizi değildir; anahtar-değer çiftleri tutan ilişkisel dizidir (Python'daki sözlüğe benzer).
- **Dize karşılaştırma:** `gt` ve `lt` dizeleri karakter sırasına göre karşılaştırır; küçük harfler büyük harflerden "büyüktür".
  - **Ders sonrası not:** Altyazıda "a ile başlayan, c ile başlayandan büyüktür" deniyor; doğrusu tersidir, `"a" lt "c"` doğrudur.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
