# Ders 4 Genişletilmiş Notu: Perl ve Python'a Giriş: Programlama Yapıları, Hata Ayıklama, Girdi/Çıktı, Değişkenler ve Operatörler

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Programlama Kavramı ve Temel Yapılar
- 2. Biyoenformatikte Perl ve Python
- 3. Kurulum, Yardım ve Programların Çalıştırılması
- 4. Perl ve Python Yorumlanan mı, Derlenen mi?
- 5. İlk Program ve Hata Ayıklama
- 6. Perl'de Deyimler, Yineleme ve Seçim
- 7. Veri Dosyalarını İşleme ve Komut Satırı Argümanları
- 8. Düzenli İfadelere Giriş
- 9. Girdi/Çıktı Akışları ve Dosya Tanıtıcıları
- 10. Perl Değişkenleri
- 11. Dize ve Dizi Fonksiyonları
- 12. Perl Operatörleri
- 13. Alt Programlar
- Örnek Sorular
- Dersin Toparlaması

## 1. Programlama Kavramı ve Temel Yapılar

Ders, önceki derste programlama dillerinin sınıflandırıldığı yerden devam eder. Programlama, bir problemi çözmek için istenen işlevi yerine getiren programları oluşturma yöntemleri olarak tanımlanır. Bir problemi çözmek için program yazmak, aslında problemi bir algoritmaya dönüştürüp bu algoritmayı dilin ifadeleriyle (statement) gerçekleştirmek demektir.

### 1.1 Adım adım iyileştirme

Program yazmış herkesin farkında olmadan uyguladığı yöntem adım adım iyileştirmedir (stepwise refinement). Problem tanımıyla başlanır; görev biraz daha basit alt görevlere, her alt görev daha küçük alt görevlere bölünür. Bu bölme, doğrudan yazılabilecek talimatlara inene kadar sürer. Hoca bu süreçte hata ayıklamanın (debugging) özellikle önemli olduğunu, ilerleyen kısımda Perl'de hata ayıklamayı göstereceğini söyledi.

### 1.2 Üç temel yapı

Bir problemi çözmek için program yazarken temelde üç yapı kullanılır:

- **Sıralı (sequential):** Görev alt görevlere bölünür; alt görev 1 tamamlanınca alt görev 2'ye geçilir, o bitince sıradakine.
- **Koşullu (conditional):** Bir test koşulu vardır; sonuç doğruysa bir alt görev, yanlışsa diğer alt görev yapılır.
- **Yinelemeli (iterative):** Test koşulu doğru olduğu sürece bir alt görev tekrar tekrar yapılır.

Yinelemeli yapı için slaytta biyoenformatiğe yakın bir örnek vardı (ekrandan, 00:10:00). Tek kutuda yazılan "Dosyanın her elemanını kontrol et ve eşleşen karakterleri say" görevi şu döngüye açılır:

```text
        +-------------------------------+
        |                               |
        v                               |
  [kontrol edilecek karakter kaldı mı?] |
        | Doğru                         |
        v                               |
  [sonraki karakteri kontrol et,        |
   eşleşirse say] ----------------------+
        
  Yanlış -> döngüden çık
```

### 1.3 Neden program yazarız?

Hoca program yazmanın nedenlerini şöyle sıraladı: elle yapılacak bilgisayar işlerini otomatikleştirmek ve zaman kazanmak; aynı analizi çok sayıda veri dosyası üzerinde çalıştırmak; veriyi işleyip karar vermek; yeni analiz yöntemleri geliştirmek. <!-- BELİRSİZ: Altyazının bu kısmı (00:10:31-00:11:04) bozuk; nedenlerin bir kısmı bağlamdan kuruldu. -->

## 2. Biyoenformatikte Perl ve Python

Yüzden fazla programlama dili vardır; bazıları çok eski, bazıları az kullanılan, bazıları çok popülerdir. Biyoenformatik bağlamında Perl çok popülerdir ve alanın ana dilidir; bu yüzden derste Perl işlenir. Python ise yükselen bir yıldızdır. Python yalnız biyoenformatiğe özgü değildir, her alana uygulanabilir ama günümüzde özellikle yapay zekâ ve veri biliminde kullanılır. Hoca öğrencilerin Python'u başka derslerde öğrendiğini varsayarak Python'a derin girmeyeceğini, ağırlıklı olarak Perl ile devam edeceğini, gerektiğinde Python ile karşılaştıracağını söyledi.

### 2.1 Neden Perl, neden Python?

Slayttaki karşılaştırma (ekrandan, 00:15:00):

| Perl | Python |
|---|---|
| Temelleri oldukça kolay öğrenilir | Öğrenmesi ve kullanması kolaydır |
| Metinle çalışmak için güçlü fonksiyonlar: arama ve çıkarma, değiştirme, birleştirme | Olgun ve destekleyici bir Python topluluğu |
| Başka programları denetleyebilir | Yüzlerce Python kütüphanesi ve çatısı (framework) |
| Ücretsiz, bütün işletim sistemlerinde var | Ücretsiz, çoğu işletim sisteminde var |
| Biyoenformatikte en popüler dil | Çok yönlülük, verimlilik, güvenilirlik, esneklik ve hız |
| Çok sayıda hazır "modül" | Büyük veri, makine öğrenmesi ve bulut bilişim |
| Nesneye yönelik programlamayı destekler | Tamamen nesneye yönelik |
| Platformlar arası uyumlu | Platformlar arası uyumlu |

Hoca Perl'in nesneye yönelik bir dil olarak tasarlanmadığını ama nesne yönelimine bir ölçüde destek verdiğini vurguladı. Python ise baştan tamamen nesneye yönelik bir dil olarak geliştirilmiştir. Python yeni bir dil olmasına rağmen artık olgun ve iyi desteklenen bir dildir. Ancak Python, özellikle gerçek zamanlı uygulamalarda çok hızlı algoritmalar geliştirmek için tasarlanmamıştır; bu amaçla veri bilimi alanında hız için optimize edilmiş Julia adlı bir dil vardır.

### 2.2 Perl'in kökeni

Perl, "Practical Extraction and Report Language" (pratik çıkarma ve raporlama dili) kısaltmasıdır. Metin işleme fonksiyonlarının bir parçası olarak Larry Wall tarafından yazılmıştır; hoca bunun NASA'nın Jet Propulsion Laboratory'sinde (JPL) olduğunu söyledi. Unix sistemleri üzerinde doğduğu için Unix ile çok bağlantısı vardır. Başlangıçta Larry Wall ve çalışma arkadaşlarının e-postaları ve metin belgelerini düzenlemesi için bir "yapıştırıcı dil" (glue language) olarak ortaya çıkmıştır; metin işlemedeki gücü buradan gelir. Sonra pek çok kişi, bu arada biyologlar da dili genişletmiştir; çünkü biyolojinin ana veri kaynağı karakter ve metindir.

> **Ders sonrası not:** Hoca Perl'in JPL'de yazıldığını söyledi. Yaygın kaynaklara göre Larry Wall Perl'i büyük olasılıkla 1987'de Unisys'te çalışırken geliştirmeye başlamıştır; JPL ile ilişkilendirme bazı eski ders kitaplarında geçer.

Perl birçok dilin en iyi özelliklerini birleştirir; bu yüzden öğrenciler Perl'deki yapıların çoğunu tanıdık bulacaktır. Perl'in mottosu "Bir işi yapmanın birden fazla yolu vardır"dır (There is more than one way to do it). Hoca bir görevi Perl'de en az üç, dört, beş yolla yapabileceğinizi söyledi.

### 2.3 Python'un kökeni ve felsefesi

Python bir kısaltma değildir; adını Monty Python komedi grubundan alır. 1980'lerin sonunda Guido van Rossum tarafından ABC programlama dilinin ardılı olarak tasarlanmış, baştan nesneye yönelik bir dil olarak kurgulanmıştır. Hoca o tarihteki güncel kararlı sürümün 3.9.2 olduğunu söyledi. Python'un temel felsefesinden birkaç ilke:

- Güzel, çirkinden iyidir.
- Açık, örtük olandan iyidir.
- Basit, karmaşıktan iyidir.
- Karmaşık, girift olandan iyidir.
- Okunabilirlik önemlidir.

Hocaya göre Python'un çok basit ve açık bir dil olması bugünkü popülerliğinin bir nedenidir.

### 2.4 Kullanım alanları

Perl'in kullanım alanları: web sayfaları üretmek için CGI programlama; güçlü metin işleme, yani bir kaynaktan veri çıkarıp başka bir biçime aktarma; veritabanlarına kolay erişim için DBI modülü; veri yönetimi; internet programlama; sistem yönetimi görevlerini otomatikleştirme.

> **Ders sonrası not:** Altyazıda CGI "common graphic interface" diye geçiyor; doğrusu Common Gateway Interface'tir.

Python'un güçlü yönleri: güçlü matematiksel işlem olanakları (NumPy), bu nedenle veri bilimi ve makine öğrenmesinin dili olması; metin işleme; hızlı uygulama geliştirme. Hoca Python'un mühendislik işlerinde MATLAB ortamının yerini almaya güçlü bir aday olduğunu söyledi. Python sistem araçları, internet programlama ve veritabanı programlama için de kullanılır. Özetle Perl'de ya da başka dillerde yapılabilen hemen her şey Python'da da yapılabilir.

## 3. Kurulum, Yardım ve Programların Çalıştırılması

### 3.1 Kurulum

Slayttaki kurulum bilgileri (ekrandan, 00:25:00):

- **Perl:** `https://www.perl.org/`. Önerilen IDE Padre (Perl Application Development and Refactoring Environment). Kurulum kontrolü `perl -v`. Modül kurmayı kolaylaştırmak için önce `cpan App::cpanminus`, sonra istenen modül `cpanm Module::Name` ile kurulur (örnek: `cpanm Hardware::Simulator`).
- **Python:** `https://www.python.org/`. IDE'ler: Spyder, PyCharm, Thonny, Atom, Jupyter. Kurulum kontrolü `python --version`. Paket kurma `python -m pip install SomePackage`.

Hoca Perl'in son sürümlerinin birkaç yıl eski olduğunu, Perl topluluğunun yine de dili desteklediğini ve yeni sürümler gelebileceğini söyledi. Perl'de genişletilmiş fonksiyonlara modül, Python'da genellikle paket denir.

Hoca komut satırında (`cmd`) `perl -v` ve Python sürüm komutunu çalıştırarak sürümleri gösterdi; makinede Python 3.9 kuruluydu.

### 3.2 IDE gerekli mi?

Ne Perl ne de Python IDE gerektirir. Windows'un basit metin düzenleyicisi dahil herhangi bir düzenleyiciyle kod yazılabilir; deneyimli programcılar çoğu zaman böyle çalışır. Dosya uygun uzantıyla kaydedilip komut satırından çalıştırılır. Perl dosyaları için genellikle `.pl` uzantısı kullanılır; Python dosyaları için `.py`. Çalıştırma:

```text
perl programadi.pl
python programadi.py
```

Komut satırında doğru dizinde olmak gerekir. Hoca Windows'taki komut istemini eski DOS ortamının Windows'a gömülü hali olarak tanıttı.

### 3.3 Yardım alma

Perl'de bir fonksiyon hakkında bilgi almak için doğrudan komut satırında `perldoc -f fonksiyon` yazılır; örneğin `perldoc -f print`, `print` fonksiyonunun yardım metnini gösterir. Perl'de anahtar kelimeyle fonksiyon arama gibi başka olanaklar da vardır.

Python'da komut satırından doğrudan yardım isteme olanağı yoktur; önce `python` yazılarak Python çalışma ortamına girilir, sonra `help()` fonksiyonu kullanılır. `help()` özel bir yardım arayüzüne geçer, orada istenen konu sorulur. Hoca bunu Perl ile Python arasındaki ana farklardan biri olarak gösterdi. Daha fazlası için ilgili kılavuzlara ve kitaplara bakılmasını önerdi.

## 4. Perl ve Python Yorumlanan mı, Derlenen mi?

**Soru (hoca sordu):** Perl ve Python, dilleri çalışma ortamına göre sınıflandırdığımızda yorumlanan (interpreted) mı yoksa derlenen (compiled) diller midir?

**Cevap:** Bir öğrenci Python'un yorumlanan bir dil olduğunu söyledi. Hoca bunun kısmen doğru olduğunu belirtti: Perl ve Python yorumlanan dil olarak kullanılabilir, ama daha çok Java gibi sınıflandırılırlar; yani hem yorumlanan hem derlenen, ikisinin arasında dillerdir. Perl ve Python'un derleme yaklaşımı Java'ya çok benzer. Yorumlayıcı programı bir kerede okuyup derler; bu aşamada belirli bir makine kodu üretmez, Java'da olduğu gibi bytecode denen özel bir sanal makine kodu üretir. Bu kodu çalıştırmak için bir çalışma ortamı (runtime environment) gerekir. Bu diller betik (scripting) dilleri olarak da bilinir.

Perl ve Python'un platformlar arası uyumluluğu bu özellikten gelir: derlenen kod belirli bir işlemciye değil sanal makineye yönelik olduğu için platformdan bağımsızdır. Hocaya göre "Perl birçok dilin en iyi özelliklerini alır" sözünün bir anlamı da budur.

> **Ders sonrası not:** Python kaynak kodu gerçekten bytecode'a (`.pyc`) derlenip Python sanal makinesinde yürütülür. Perl ise programı bellekte bir iç yapıya (op ağacı) derleyip hemen yorumlar; Java'daki gibi ayrı, taşınabilir bir bytecode dosyası üretmez. İki dilin ortak yanı, programın önce bütünüyle derlenip sonra çalıştırılmasıdır.

## 5. İlk Program ve Hata Ayıklama

### 5.1 İlk program

Hoca not defteri benzeri bir düzenleyicide yazdığı tek satırlık Perl programını çalıştırdı (ekrandan, 00:35:00):

```perl
print "1. merhaba\n 2. hello\n  3. selam\n";
```

`\n` satır sonu karakteridir; bu yüzden üç ifade alt alta yazılır. Perl'de her deyim noktalı virgülle biter. Hoca yanlış dizinde çalıştırınca dosyanın bulunamadığı hatasını da gösterdi. Hocanın vurgusuyla amaç programlama öğretmek değil, kavramı göstermektir.

Aynı programın Python sürümü çok benzer bir yapıdadır; ana fark Python'un noktalı virgül gibi bir deyim sonu karakteri gerektirmemesidir. Ayrıca çift tırnak yerine tek tırnak da geçerlidir.

### 5.2 Tırnak karakteri tuzağı

Hoca Windows düzenleme ortamlarında tırnak eklerken dikkat edilmesi gereken bir noktayı gösterdi: bazı düzenleyiciler düz tırnak yerine görünüşte benzeyen başka bir ("akıllı") tırnak karakteri koyar. Bu iki karakter farklıdır; Python programında bu karakter kullanılırsa deyim çalışmaz. Hoca örnekte düz tırnaklı iki satırın çalıştığını, üçüncüsünün çalışmadığını gösterdi.

> **Hocanın vurgusu:** Koda tırnak koyarken düzenleyicinin otomatik değiştirdiği karakterlere dikkat edin; düz tırnak kullanılmalıdır.

### 5.3 Perl'de hata ayıklama: `-c` anahtarı

Perl'in güçlü hata ayıklama olanakları vardır. Komut satırında `-c` anahtarı kullanılınca derleyiciye programı çalıştırmadan olası hataları denetlemesi söylenir (ekrandan, 00:40:00):

```text
perl -c scriptname
```

Bu komutla Perl betiği derlemeye çalışır ama çalıştırmaz. Program doğruysa "syntax OK" iletisi gelir; sonuç üretilmez, yalnız sözdizimi denetlenir.

Hocanın gösterdiği sözdizimi hataları:

- Bir dizenin kapanış çift tırnağı unutulursa Perl "Can't find string terminator" hatası verir: dize çift tırnakla başlamıştır ve başka bir çift tırnakla bitmelidir, bu tırnak eksiktir.
- Başka bir hatalı örnekte "operatör beklenen yerde dize bulundu" (String found where operator expected) iletisi çıkar.
- Fonksiyon adının yanlış yazılması da bu tür hatalardandır: kod size doğru görünür ama çalışmaz.

<!-- BELİRSİZ: Bu kısımda altyazı (00:41:50-00:42:47) ağır biçimde bozuk; hatalı örnek dosyaların tam içeriği karelerde görünmüyor. -->

### 5.4 Anlamsal hatalar ve `-w` anahtarı

Bazen sözdizimi tamamen doğrudur, derleyici hata bulamaz; ama programda mantıksal hata vardır. Bunlara anlamsal (semantic) hata denir. Perl anlamsal hataları da bir ölçüde denetler. Hocanın örneğinde, sözdizimi açısından kusursuz ama hiçbir iş yapmayan bir betik `-c` ile denetlenince bir sorun görünmedi; çalıştırıldığında da hiçbir sonuç vermedi. `-w` (warning) anahtarı ise Perl'e betikte sorun olabilecek şeyler için uyarı vermesini söyler. `-w` ile çalıştırınca Perl, değeri hiçbir yerde kullanılmayan bir sabit için uyarı verdi.

`-c` ve `-w` anahtarları birlikte kullanılabilir; böylece hem sözdizimi hataları hem olası mantıksal hatalar denetlenir.

### 5.5 `use strict` pragması

Perl daha sıkı bir yaklaşım kullanmaya da izin verir. Betiğin başına `use strict` satırı konursa Perl'e daha yüksek bir standarda uymaya hazır olduğunuz söylenmiş olur; özellikle bütün değişkenleri kullanmadan önce bildirmeyi kabul edersiniz. Perl tipsiz (typeless) bir dildir; Python'da olduğu gibi değişkenleri programın başında bildirmek gerekmez. C gibi klasik dillerde ise değişkenlerin tipi baştan bildirilir. Bu serbestlik programcıya özgürlük verir; ama çok uzun programlarda neler olduğunu görebilmek için değişkenleri bildirmek gerekebilir. Perl bu esnekliği de sunar.

Pragma, derleyicinin girdiyi nasıl işleyeceğini belirten bir dil yapısıdır.

### 5.6 Python'da hata ayıklama

Python'da klasik yaklaşım her dilde yapılabilen şeydir: şüphelenilen yerlere `print` deyimleri koyup belirli aşamalarda değişken değerlerine bakmak. Bunun yanında Python'un `pdb` (Python debugger) adlı yerleşik bir hata ayıklayıcısı vardır (ekrandan, 00:50:00):

- `pdb`, işin asıl kısmını yapan, komut satırı arayüzlü basit bir araçtır.
- En kolay kullanımı, üzerinde çalışılan koda şu satırı eklemektir:

  ```python
  import pdb; pdb.set_trace()
  ```

- Yorumlayıcı bu satıra gelince program çalıştırılan terminalde bir komut istemi açılır. Bu, genel bir Python istemidir ama `list(l)`, `up`, `down(d)`, `step(s)`, `next(n)`, `break(b)` gibi yeni komutlar içerir.

> **Ders sonrası not:** Slaytta `up` komutunun kısaltması `p` olarak yazılmış; pdb'de `up` komutunun kısaltması `u`'dur, `p` ifadenin değerini yazdırma komutudur.

Hoca bir örnek çalıştırdı (ekrandan, 01:00:00). Program kullanıcıdan bir sayı alıyor, sayıya göre ileti yazıyordu. Hata ayıklama satırı eklenmiş sürümde sayı 2 girilince "Positive number" yazdı. 0 girilince "Zero" yazdı ve program sıfır durumunda `pdb.set_trace()` satırına geldiği için `(Pdb)` istemine geçti. Hoca oturumu kapattığında program `bdb.BdbQuit` ile sonlandı. Hocanın gösterdiği fark şudur: `print` ile hata ayıklama ile hata ayıklama moduna geçme ayrı yaklaşımlardır.

## 6. Perl'de Deyimler, Yineleme ve Seçim

### 6.1 Shebang satırı ve yorumlar

Bazı Perl programlarının ilk satırında şu ifade görülür (ekrandan, 00:55:00):

```perl
#! /usr/bin/perl -w
```

`#` ile başlayan her satır yorumdur ve Perl tarafından yok sayılır. Ancak ilk satırın başında `#` ve `!` birlikte geldiğinde Unix'e dosyanın nasıl çalıştırılacağı söylenir. Buna shebang satırı denir. Bu örnekte dosya `/usr/bin/perl` dizinindeki Perl yorumlayıcısına verilmelidir. Windows'ta bu satır kullanılmaz; derste yazılan programlarda da gerekmez.

### 6.2 Deyimler

Perl'de ve hemen bütün programlama dillerinde programın her satırına deyim (statement) denir. Perl deyimleri noktalı virgülle biter; derleyici noktalı virgülü gördüğünde bunu satır sonu olarak değil deyim sonu olarak yorumlar. `print` fonksiyonu diğer dillerde olduğu gibi verilen metni ekrana yazar; `\n` pek çok dilde olduğu gibi satır sonu (yeni satır) demektir.

Hoca aynı çıktıyı veren programı farklı biçimlerde yazarak bu noktayı gösterdi: tek satırlık program sekiz ayrı deyime bölünebilir, ya da birden çok deyim tek satıra yazılabilir; sonuç aynıdır. Hoca bunun akıllıca bir programlama yolu olmadığını, yalnız farkı göstermek için yapıldığını belirtti.

### 6.3 Yineleme (tekrar)

Tekrar her dilde vardır; bazı diller `for`, bazıları `do`, bazıları `while` kullanır. Perl'de tekrarı kurmanın ana yapısı `while`'dır.

**Soru (hoca sordu):** Ekrandaki program çalıştırılınca ne olur?

**Cevap:** Program bir saniye bekleyip iletiyi yazar ve bunu sonsuza kadar sürdürür; kendiliğinden durmaz. Durdurmak için Ctrl+C (ya da Ctrl+Z) kullanılır. Programın çıktısında "Welcome to the Wonderful World of Bioinformatics!" satırı tekrar tekrar yazılmış, Ctrl+C sonrasında "Terminating on signal SIGINT(2)" iletisi görünmüştü (ekrandan, 01:25:00).

<!-- BELİRSİZ: Sonsuz döngü programının kaynak kodu karelerde görünmüyor; altyazıya göre döngü koşulu hep doğrudur ve her turda bir saniye beklenir. -->

Hoca bu mekanizmayı anlatırken programcıların "loop" (döngü) sözcüğünü kullandığını, bunun hem isim hem fiil olduğunu söyledi; sonsuza kadar dönen bir program iyi bir uygulama değildir.

### 6.4 Sabitler ve değişkenlere ilk bakış

Bir sonraki örnekte iki sabit tanımlanır. Perl'de bir sabite yalnızca değer atanır, "tamsayı" gibi bir tip bildirilmez; programın başında 1 ve 0 değerleri atanmıştır. Perl değişkenin tipini atanan değerin tipine bakarak belirler. Perl büyük-küçük harfe duyarlıdır: büyük harfli `TRUE` ile küçük harfli `true` iki farklı sabittir.

Skaler değişkenler dolar işaretiyle (`$`) gösterilir; örneğin `$name`, `$address`. Bunlar karakter dizisi ya da başka türde veri tutabilir.

Bu sürümde döngü daha iyi bir çalışmaya sahiptir: koşul sayesinde ileti 10 kez yazdırılıp program durur. <!-- BELİRSİZ: Bu programın kodu karelerde görünmüyor; altyazı (01:03:55-01:04:35) bozuk. -->

### 6.5 Seçim

Seçim, programlamanın temel yapı taşlarından biridir. Seçim mekanizması programın birkaç olası eylem yolundan birini seçmesini sağlar (ekrandan, 01:05:00). Perl'de seçim deyiminin genel biçimi C'dekine çok benzer: bir koşul doğruysa bir şey, değilse başka bir şey yapılır. Hoca bunu "Perl birçok dilin en iyi yanlarını alır" sözüyle bağladı. Ardından `while` yapısı içinde `if` kullanımına bir örnek verdi.

### 6.6 "Bir işi yapmanın birden fazla yolu": tek-çift programı

Hoca Perl'in mottosunu bir sayının tek mi çift mi olduğunu yazan programın üç sürümüyle gösterdi:

1. Düzenli yazılmış, her deyimi ayrı satırda olan sürüm.
2. Aynı programın sıkıştırılmış, düzensiz yazılmış "terrible" sürümü. Ekranda veya kâğıtta yer kazandırabilir ama sonradan okumak çok zordur; önerilmez.
3. `%` (modül) operatörünü kullanan daha kısa sürüm. Bu operatör bölümden kalanı verir: örneğin 5'in 2'ye bölümünden kalan 1'dir.

"terrible" sürümün kodu ekranda göründü (ekrandan, 01:30:00):

```perl
#! /usr/bin/perl -w
# The 'terrible' program - a poorly formatted 'oddeven'.
use constant HOWMANY => 4; $count = 0;
while ( $count < HOWMANY ) { $count++;
if ( $count == 1 ) { print "odd\n"; } elsif ( $count == 2 )
{ print "even\n"; } elsif ( $count == 3 ) { print "odd\n"; }
else # at this point $count is four.
{ print "even\n"; } }
```

Program sayaç 1'den 4'e kadar giderken sırasıyla `odd`, `even`, `odd`, `even` yazar (ajan Perl ile çalıştırdı; `perl -c` "syntax OK" verdi).

> **Hocanın vurgusu:** Aynı işi yapan birden fazla sürüm arasından en iyisini seçmek programcının becerisidir; iyi bir dil belirli bir problem için en iyi çözümü sunabilmelidir ve Perl bunu sağlar.

## 7. Veri Dosyalarını İşleme ve Komut Satırı Argümanları

<!-- BELİRSİZ: 01:10-01:25 arasında altyazıda konuşma yok; bu sürede ekranda aynı "Processing Data Files" başlığı duruyor. Büyük olasılıkla ara verildi. -->

### 7.1 getlines programı

`getlines` adlı küçük program standart girdiden veri okuyup ekrana yazar. Argümansız çalıştırılınca bir şey girilmesini bekler; varsayılan girdi, aksi belirtilmedikçe klavyedir. Hoca sırayla bir sayı, bir karakter, bir dize ve kesirli bir sayı girdi; program her birini aynen geri yazdı ve hiçbirinde itiraz etmedi (ekrandan, 01:25:00). Program Ctrl+C ile sonlandırıldı. Hocanın vurgusu, Perl'in (ve Python'un) değişkene gelen verinin tipini ayırt etmeye zorlamamasıydı.

<!-- BELİRSİZ: getlines programının kaynak kodu karelerde görünmüyor; hoca "patterns" programının yapısının getlines'a benzediğini söylediği için büyük olasılıkla `while ($line = <>) { print $line; }` biçimindedir. -->

### 7.2 Standart girdi, çıktı ve hata

Standart girdinin yanında standart çıktı da vardır; bu, normalde bilgisayar ekranıdır. Çıktı yeri belirtilmezse çıktı ekrana gider. Bir de standart hata vardır: hata iletilerinin gösterildiği varsayılan yer, aksi belirtilmedikçe yine ekrandır. Bunlar için C'dekine çok benzer dosya tanıtıcıları kullanılır: STDIN, STDOUT, STDERR.

### 7.3 Komut satırında dosya adı vermek

**Soru (hoca sordu):** `perl getlines.pl oddevent.pl` komutu çalıştırılınca ne olur?

**Cevap:** Bir öğrenci, önce `getlines.pl`'in, onun bitince ikinci programın çalışacağını tahmin etti. Hoca komutu çalıştırdı: ekranda ikinci dosyanın metni, düzenleyicide görünenle tıpatıp aynı olarak yazıldı (ekrandan, 01:30:00). Yani komut iki programı sırayla çalıştırmaz. `getlines` veriyi klavye yerine bir sonraki argümandan, yani dosyadan okur. Dosya bir Perl programı olsa bile veri dosyası olarak ele alınır ve içeriği okunup yazdırılır. Standart girdi artık bu veri dosyası olmuştur.

> **Ders sonrası not:** Hoca dosyanın tamamının `$line` değişkenine atandığını söyledi. `while ($line = <>)` yapısında her turda bir satır okunur; dosyanın tamamı satır satır işlenerek yazdırılır.

**Soru (hoca sordu):** Komut satırında birden fazla, örneğin üç dosya adı verilirse ne olur?

**Cevap:** Program bu dosyaları sırayla çalıştırmaz, sırayla okur. Hocanın denemesinde önce tek-çift programının metni, sonra "merhaba" yazdıran programın metni, sonra yineleme programının metni sırayla yazdırıldı.

`getlines` standart girdiyi kullandığı için varsayılan olarak klavyeden okur; adı verilmiş bir disk dosyasıyla çalıştırılırsa dosyanın içeriğini girdi olarak kullanır ve birden fazla dosya adı verilebilir. Programcılar komut satırında program adından sonra gelen öğelerin listesine programın komut satırı argümanları (parametreleri) der.

## 8. Düzenli İfadelere Giriş

Perl'in içinde, düzenli ifade (regular expression) ya da örüntü eşleme teknolojisini yoğun kullanan ikinci bir "dil içinde dil" vardır. Bu, Perl'in en güçlü yanıdır. Perl'in çevrim içi belgeleri düzenli ifadeyi "bir örüntüyü tanımlayan dize" olarak tanımlar. Hoca düzenli ifadelerin bilgisayar biliminde bütün bir yıllık dersi dolduracak kadar geniş bir konu olduğunu söyledi. Örüntü neyin eşleşmesinin istendiğini tanımlar; örüntüyü bulma işini Perl üstlenir.

### 8.1 Bildirimsel ve yordamsal diller

Bu vesileyle dillerin başka bir sınıflandırması verildi:

- **Bildirimsel (declarative) dil:** Programcı ne istendiğini belirtir, teknoloji sonucu kendisi bulur.
- **Yordamsal (procedural) dil:** Programcı sonuca tam olarak nasıl ulaşılacağını belirtir, teknoloji talimatları körü körüne uygular.

Kullanılan dillerin çoğu yordamsaldır. Perl ise bu açıdan ikisi de olabilir; yine ara bir dildir. Hoca Python'un da büyük olasılıkla aynı olduğunu tahmin ettiğini söyledi.

### 8.2 patterns programı

Düzenli ifadeleri tanıtmak için kullanılan program (ekrandan, 01:40:00):

```perl
#! /usr/bin/perl -w

# The 'patterns' program - introducing regular expressions.

while ( $line = <> )
{
    print $line if $line =~ /even/;
}
```

**Soru (hoca sordu):** Program "terrible" dosyasıyla çalıştırıldı. Basılan çıktıyı dosyanın kendisiyle karşılaştırın; program ne yapıyor?

**Cevap:** Bir öğrencinin doğru bulduğu cevaba göre program içinde "even" geçen satırları bulup yazdırır, "even" içermeyen satırları yazdırmaz. Hoca programı ardından "even" sözcüğü geçmeyen bir hoş geldin dosyasıyla çalıştırdı; hiçbir şey yazdırılmadı.

Ajanın Perl ile denemesinde `patterns` programı 6.6'daki "terrible" kodunda üç satırı yazdırdı: yorum satırı ("oddeven" içinde "even" geçiyor) ve `print "even\n"` içeren iki satır.

Programın yapısı `getlines` programına benzer; fark döngü gövdesindeki koşullu `print` deyimidir. Burada `if` diğer dillerden farklı biçimde deyimin sonuna yazılmıştır: "`$line` örüntüyle eşleşiyorsa `$line`'ı yazdır". Yani skaler `$line` değişkeninin içeriği yalnız ve yalnız "even" örüntüsünü içeriyorsa gösterilir.

- `=~` **bağlama operatörü** (binding operator): değişkeni aranan örüntüye bağlar, yani bir şeyi örüntüyle karşılaştırır.
- Örüntüyü çevreleyen `/` karakterleri **sınırlayıcıdır** (delimiter); aranacak örüntüyü sınırlar.

Hoca bağlama operatörünün pek çok seçeneği olduğunu, hepsinin dersin kapsamı dışında kaldığını, amacın Perl'in güçlü yanını tanıtmak olduğunu söyledi; düzenli ifadeler için slaytta bağlantılar verdi.

## 9. Girdi/Çıktı Akışları ve Dosya Tanıtıcıları

### 9.1 Akışlar

Programa giren veri girdi (input), programın ürettiği veri çıktıdır (output); programcılar ikisine kısaca G/Ç (I/O) der. G/Ç olanaklarına çoğu zaman akış (stream) denir: girdi akışı, çıktı akışı. Her programın en az üç standart akışı vardır:

- **STDIN (standart girdi):** Verinin programa girdiği varsayılan yer. Genellikle klavyedir ama, görüldüğü gibi, bir disk dosyası da olabilir.
- **STDOUT (standart çıktı):** Programın veriyi gönderdiği varsayılan yer. Genellikle ekrandır ama disk dosyası da olabilir.
- **STDERR (standart hata):** Hata iletilerinin varsayılan yeri, yine ekran.

### 9.2 STDIN ile iki sayıyı toplama

Slayttaki program (ekrandan, 01:50:00):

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

STDIN yazmak zorunlu değildir; `<>` da aynı işi görür, çünkü varsayılan zaten standart girdidir. Slayttaki nota göre `$a` gibi bir değişken yazılmazsa Perl varsayılan skaler değişken `$_`'yi kullanır.

**Örnek çalıştırma:** Hoca 13 ve 5 girdi; beklenen sonuç 18'di ve program "The sum of the numbers that you entered is 18" yazdı.

### 9.3 Yönlendirme

Standart çıktı, programın dışından yönlendirme operatörleriyle değiştirilebilir. `>` yönlendirme operatörü kullanılınca çıktı ekran yerine örneğin bir dosyaya gider. Hoca programı çıktıyı bir dosyaya yönlendirerek çalıştırdı: ekranda hiçbir şey görünmedi, çünkü istem iletileri de dosyaya gidiyordu. 4 ve 5 girdikten sonra dosyayı açtığında istemlerle birlikte "The sum of the numbers that you entered is 9" satırı vardı.

### 9.4 chomp neden gerekli?

**Soru (hoca sordu):** Programdaki iki `chomp` satırı satır sonu karakterini siliyor. Toplamadan önce bunu neden silmemiz gerekiyor?

**Cevap:** Sayı girip Enter'a (satır başı) basınca değişkene bir satır sonu karakteri de eklenir. Hocaya göre bu değişkenler üzerinde işlem yapmadan, onları sayısal hale getirmek için bu karakterin silinmesi gerekir. Hoca `chomp` satırlarını devre dışı bırakıp denedi; düzenleyicide `chomp` satırlarının ve okunan değerleri hemen yazdıran `print` satırlarının yorum yapılıp açıldığı görülüyor (ekrandan, 01:55:00). <!-- BELİRSİZ: Denemenin sonucu altyazıda anlaşılmıyor (01:57:45-01:58:19). -->

> **Ders sonrası not:** Perl sayısal işlemde dizenin sonundaki satır sonu karakterini görmezden gelir; `"13\n" + "5\n"` yine 18 verir (ajan Perl ile denedi). `chomp` yapılmazsa fark, değer yazdırıldığında (fazladan satır sonu) ve dize karşılaştırmalarında (`eq`) ortaya çıkar. Yine de girişten okunan satırları `chomp` ile temizlemek iyi bir alışkanlıktır.

### 9.5 Dosya tanıtıcıları

Program çalışırken bir dosyayla çalışmak için dosya tanıtıcısı (filehandle) kullanılır; yapı C'dekiyle hemen hemen aynıdır. Bir program çalışırken dosya açıp içeriğini değiştirip geri yazacak ve başka işlere devam edecekse bu yöntem kullanılır. Bir Perl programının içinden belirli bir dosyaya çıktı yazmak için (ekrandan, 02:00:00):

- Kullanılacak dosya, ona bir tanıtıcı açılarak belirtilir.
- `print` deyiminde varsayılan STDOUT yerine yeni tanıtıcı kullanılır.
- İş bitince tanıtıcı kapatılır.

```perl
open OUTPUT, ">output.txt";
print OUTPUT "hello world\n";
close OUTPUT;
```

Hoca bu yapıyla basit bir web sayfası (bir `index.html` dosyası) oluşturan bir örnek de gösterdi. <!-- BELİRSİZ: 02:00-02:05 arasında altyazı yanlış dilde ve ağır bozuk; web sayfası örneğinin ayrıntıları ve dosya açma kipleri anlatımı tam çıkarılamadı. -->

Bozuk altyazıdan anlaşılabildiği kadarıyla hoca dosya açma kiplerini C ile karşılaştırdı: C'de okuma için `r`, yazma için `w`, ekleme için `a` kullanılır; Perl'de bunların karşılığı dosya adının önüne konan karakterlerdir.

> **Ek bilgi (derste anlatılmadı):** Perl'de `open` ile okuma için `<` (ya da hiçbir şey), yazma için `>` (dosya varsa üzerine yazar), sonuna ekleme için `>>` kullanılır. Bu, C'deki `r`, `w`, `a` kiplerine karşılık gelir.

**DNA dosyasını kopyalama örneği** (ekrandan, 02:05:00): `DNA` dosyasından okuyup her satırı `DNAcopy` dosyasına kopyalamak:

```perl
open IN, "DNA";
open OUT, ">DNAcopy";
while ($line = <IN>)
{
    print OUT $line;
}
```

Burada `while` deyimi, daha önce görüldüğü gibi, dosyadan satır okunabildiği sürece döner.

### 9.6 die ve warn

Bir programın içinde açılmaya çalışılan dosya yoksa, dosyayı doğrudan açmaya çalışmak programı çökertir: hata verilir ve program durur. Programın denetim altında kalması ya da çalışmaya devam edebilmesi isteniyorsa `die` fonksiyonu kullanılır. Açılan bir dosya tanıtıcısı kapatılmalıdır; aksi halde bellekte istenmeyen açık kaynaklar kalır. Olası hatalar için uyarı vermek üzere `warn` fonksiyonu da kullanılabilir.

> **Ek bilgi (derste anlatılmadı):** Yaygın kullanım `open(IN, "DNA") or die "Dosya açılamadı: $!";` biçimindedir. `die` iletiyi STDERR'e yazıp programı denetimli biçimde sonlandırır; `warn` iletiyi yazar ama programı durdurmaz.

Hoca buraya kadar anlatılan kavramların öğrencilerin diğer dillerden zaten tanıdığı şeyler olduğunu, Perl'in bazı özelliklerinin ise başka dillerde gerçekleştirilmesinin zor olduğunu söyledi; imkânsız değil, çünkü basit bir assembly diliyle bile her şey yapılabilir, ama çaba ister.

## 10. Perl Değişkenleri

Perl, değişkenlere veri depolamak için bellek kullanır. Perl tipsiz bir dildir: programcıyı değişkende depolanan verinin tipini ayırt etmeye ya da değişkenleri kullanmadan önce bildirmeye zorlamaz. Yine de Perl'in değişken türleri vardır; üç yerleşik tür sağlar:

- Skaler değişkenler (daha önce görüldü),
- Diziler (her dil dizileri işleyebilmelidir),
- Hash değişkenleri.

> **Ders sonrası not:** Hoca hash'i burada "dizilerin dizisi ya da çok boyutlu dizi" olarak andı; ilerleyen anlatımda doğru tanımı verdi. Hash çok boyutlu dizi değildir; anahtar-değer çiftlerini tutan ilişkisel dizidir (bkz. 10.4).

### 10.1 Skaler değişkenler

Perl'de en temel değişken türü, başka birçok dilde olduğu gibi skaler değişkendir (ekrandan, 02:10:00). Tek bir değer tutar; bu değer dize, tamsayı, kayan noktalı sayı, nesne, referans ya da daha önce görüldüğü gibi bütün bir dosya dahil her türlü veri olabilir. Skaler değişkenler dolar işaretiyle başlar ve yalnız alfasayısal karakterlerden oluşur.

Hocanın geçerli atama örnekleri üzerinden yaptığı açıklamalar:

- Çift tırnak içindeki değer bir dizedir; çift tırnak çoğu dilde dizeyi gösterir.
- Bir sayı tırnaksız atanırsa kayan noktalı sayı olur; aynı sayı tırnak içinde yazılırsa artık sayı değil, rakamlardan ve noktadan oluşan bir dizedir.
- Tamsayı da atanabilir.

Skaler değişkenin tipi kendisine atanan değerle belirlenir: dize atanırsa dize, karakter atanırsa karakter, kayan noktalı sayı atanırsa kayan noktalı, tamsayı atanırsa tamsayı, işaretli tamsayı atanırsa işaretli tamsayı olur. Uzun bir dize de doğrudan atanabilir. <!-- BELİRSİZ: Skaler atama örneklerinin tam metni karelerde görünmüyor. -->

### 10.2 Dizi değişkenleri

Diziler her dilin en temel kavramlarındandır. Birden fazla veriyi tek bir değişkende depolamak ama bu verilere yine de tek tek, bağımsız olarak erişebilmek istendiğinde kullanılır (ekrandan, 02:15:00). Perl'de dizi, adının önündeki `@` işaretiyle skaler değişkenlerden ayrılır. Dizi, parantez içinde virgülle ayrılmış değer listesi verilerek ilklendirilebilir:

```perl
@desimal = ("bir", "iki", "uc", ... "dokuz");
@array = ( 1, 2 );
@values = ( $x, $y, 3, 5);
```

İlk dizi bir dize dizisi, ikincisi tamsayı dizisidir. Üçüncüsü karışıktır: tipi bilinmeyen iki skaler değişken (dize, karakter, tamsayı ya da kayan noktalı olabilir) ve iki tamsayı içerir. Dizinin her elemanı bir skalerdir.

Önce boş bir dizi oluşturup elemanları sonradan köşeli parantez operatörüyle atamak da mümkündür.

> **Hocanın vurgusu:** Dizinin tek bir elemanına başvururken skaler değişkenlerdeki gibi dolar işareti kullanılır, çünkü her eleman bir skalerdir. Örneğin `$desimal[0]`, `@desimal` dizisinin ilk elemanı olan "bir"dir.

Perl'de indeks sıfırdan başlar; bazı diller birden başlar (hoca MATLAB'in birden başladığını söyledi). Python da Perl gibi sıfırdan başlar. Sıfır indeksi "sıfırıncı eleman" değil birinci elemandır; köşeli parantez içindeki sayıya dizi indeksi denir ve onuncu elemanın indeksi 9'dur.

C, C++ gibi diller dizinin bütün elemanlarının aynı tipte olmasını ister (hepsi tamsayı, hepsi karakter ya da hepsi dize); C'de bir tamsayıyla kayan noktalı sayıyı ya da bir karakterle dizeyi aynı dizide karıştırmak hata verir. Perl'de ise bütün tipler tek dizide karışabilir; hoca Python'un da böyle olduğunu söyledi. Örneğin dizinin ilk elemanı dize, ikincisi tamsayı, üçüncüsü kayan noktalı sayı olabilir.

### 10.3 Diziye eleman ekleme

Dizinin sonuna bir eleman eklemek için dizinin son indeksini bilmek gerekir. Dizi adının önüne konan `$#` özel simgesi son indeks numarasını verir (ekrandan, 02:20:00):

```perl
$last_index = $#desimal;
$desimal[ $last_index + 1 ] = "on";
```

ya da tek satırda:

```perl
$desimal[ $#desimal + 1 ] = "on";
```

Üçüncü seçenek `push` fonksiyonudur; verilen dizeyi var olan dizinin sonuna doğrudan ekler. Dizileri işlemek için başka birçok seçenek vardır; başvuru kitabına bakılmalıdır.

> **Ders sonrası not:** Hoca örnekte son indeksin 9, yeni elemanın indeksinin 10 olacağını söyledi. Dizi "bir"den "dokuz"a 9 eleman içeriyorsa `$#desimal` 8'dir; "on" 9. indekse yazılır ve dizinin 10. elemanı olur (ajan Perl ile denedi).

### 10.4 Hash değişkenleri

Hash değişkenleri daha karmaşık değişkenlerdir; ilişkisel (associative) diziler olarak da bilinir. Sıradan diziler gibi birden çok değer depolarlar; ilişkiseldirler çünkü elemanların değerlerini bir indeksle değil adlarla, yani anahtarlarla (key) ilişkilendirirler. Anahtarları programcı kendisi oluşturabilir ve bunlara indeks gibi başvurabilir.

Hash'i diğer değişken türlerinden ayırmak için yüzde işareti (`%`) kullanılır; adı `%` ile başlayan her değişken hash olarak yorumlanır. Örneğin `%person` boş bir hash olabilir. Hocanın örneğinde bir kişiye ait soyadı, ad ve e-posta gibi alanlar vardı; yaş, adres, telefon numarası gibi başka alanlar da eklenebilir. Hash'in tek tek değerlerine, dizilerdeki gibi, ama köşeli yerine süslü parantezle erişilir; başına `%` değil `$` konur, çünkü tek bir değer skalerdir.

> **Ek bilgi (derste anlatılmadı):** Hash tanımında anahtar ve değer `=>` ile eşlenir, örneğin `%person = ("name" => "...", "email" => "...");`. Tek değere `$person{"name"}` ile erişilir. Python'daki sözlük (dict) aynı fikrin karşılığıdır.

Hash'ler için de fonksiyonlar vardır:

- `keys`: hash'in bütün anahtar adlarını dizi olarak döndürür.
- `values`: hash'in bütün değerlerini dizi olarak döndürür.
- `delete`: bir anahtarı ve değerini hash'ten siler (örneğin e-posta alanını silmek).
- `exists`: belirli bir anahtar hash'te gerçekten varsa doğru değer döndürür.

Başka birçok fonksiyon vardır; Perl başvuru kaynaklarına bakılmalıdır.

## 11. Dize ve Dizi Fonksiyonları

Dizeler karakter dizileri olarak yorumlanabilir. Perl özellikle metni işlemekte güçlü bir dildir ve metinler genellikle karakter dizileri ya da dizelerdir (ekrandan, 02:25:00).

- `length`: dizenin uzunluğunu, yani içindeki karakter sayısını döndürür.
- `rindex`: bir karakterin dizedeki konumunu sağdan aramaya başlayarak bulur, yani son geçtiği konumu verir.
- `index`: `rindex` yerine kullanılabilir; karakterin baştan aranarak bulunan ilk konumunu verir. Hocanın örneğinde soru işaretiyle biten bir dizede `index` ile soru işaretinin konumu bulundu.

Hoca slayttaki örnekte düzenleyicinin otomatik olarak düz tırnak yerine başka bir simge koyduğunu, orada düz tek tırnak olması gerektiğini ve bir noktalı virgülün de düzeltilmesi gerektiğini belirtti.

Bir dize, kaç karakter içerirse içersin tek bir skaler değişkendir. Bu skaler bir diziye çevrilebilir:

- `qw` operatörü ile: bu durumda karakterler (öğeler) boşlukla ayrılmış olmalıdır.
- `split` fonksiyonu ile: dize, iki eğik çizgi arasına yazılan ayırıcıya göre bölünür. Ayırıcı virgülse virgül, tek boşluksa boşluk yazılır. Hocanın örneğindeki gibi iki eğik çizginin arası boş bırakılırsa (`split(//, $dize)`) dize karakterlerine ayrılır.

### 11.1 Biyoenformatik örneği: ubikitin öncülü

Slayttaki örnek (ekrandan, 02:30:00): İnsan ubikitininin amino asit dizisi

```text
MQIFVKTLTGKTITLEVEPSDTIENVKAKIQDKE
GIPPDQQRLIFAGKQLEDGRTLSDYNIQKESTLH
LVLRLRGG
```

İnsan UBC geni, bu dizinin dokuz doğrudan tekrarından ve C ucunda ek bir valin (V) kalıntısından oluşan bir öncül (precursor) kodlar. Görev: Perl kullanarak öncülün dizisini oluşturmak, uzunluğunu, yaklaşık molekül ağırlığını ve mRNA'daki karşılık gelen nükleotit sayısını hesaplamak ve sonuçları yazdırmak. Hoca örnek betiklerin ayrıntısına girmedi; dizinin karakter dizisine çevrildiğini ve her karakterin (amino asidin) ağırlık değerleriyle gerekli hesapların yapıldığını söyledi. Aynı hesabı yapan ikinci bir örnek betik de gösterildi. Çözüm aşağıda Örnek Sorular bölümündedir.

## 12. Perl Operatörleri

Veri üzerinde işlem yapmak için operatörler gerekir. Perl'in operatörleri diğer dillerdekilere, özellikle C'dekilere çok benzer.

### 12.1 Aritmetik operatörler

Toplama, çıkarma, çarpma, bölme gibi aritmetik operatörler neredeyse bütün dillerde ortaktır; bazı diller simge yerine ayrılmış sözcükler kullanır. Perl'de mod (`%`) ve üs alma operatörü de vardır; üs alma bazı dillerde farklı bir simgeyle yazılır.

Bu operatörler deyimlerde matematiksel bir ifade gibi kullanılır. İki değişkenin toplamını üçüncü bir değişkende saklamak için (ekrandan, 02:35:00):

```perl
$adrevenue=20;
$sales=10;
$total_revenue = $adrevenue + $sales;
```

Genellikle işlemin her öğesi bir skaler değişkendir.

### 12.2 Atama, artırma ve azaltma operatörleri

- `=`: normal atama
- `+=`: ekle ve ata; `-=`: çıkar ve ata
- `*=`: çarp ve ata; `/=`: böl ve ata
- `%=`: mod al ve ata; `**=`: üs al ve ata
- `++`: değişkene bir ekler; `--`: değişkenden bir çıkarır

### 12.3 Dize operatörleri

Nokta (`.`) dizeleri birleştirir, `.=` birleştirip atar. Hoca bazı dillerin (örneğin MATLAB) benzer birleştirme işlemleri olduğunu söyledi. İki skaler birleştirildiğinde arada boşluk olmaz ("hello" ve "world" birleşince "helloworld"); boşluk istenirse arada tek boşluktan oluşan üçüncü bir skaler de birleştirilir.

### 12.4 Sayısal karşılaştırma operatörleri

İki sayıyı karşılaştırmak için kullanılır; dizeleri karşılaştırmak için kullanılamaz. Genellikle bir kod bloğunu ya da döngüyü başlatan koşullu deyimlerde yer alırlar:

- `==` eşit, `!=` eşit değil (Perl'de "değil" ünlem işaretidir)
- `>` büyük, `<` küçük
- `>=` büyük ya da eşit, `<=` küçük ya da eşit

### 12.5 Dize karşılaştırma operatörleri

Sayısal karşılaştırmalara çok benzer ama dizelerle çalışır:

- `eq` eşit, `ne` eşit değil
- `gt` büyük, `lt` küçük
- `ge` büyük ya da eşit, `le` küçük ya da eşit

`gt` ve `lt` dizeleri karakter sırasına göre karşılaştırır. Küçük harfler büyük harflerden "büyüktür"; bu yüzden küçük harfle başlayan bir sözcük, büyük harfle başlayan aynı sözcükten büyük sayılır.

> **Ders sonrası not:** Altyazıda "küçük a ile başlayan bir şey, c ile başlayandan büyüktür" deniyor. Doğrusu tersidir: sözlük sırasında a, c'den önce gelir, yani `"a" lt "c"` doğrudur (ajan Perl ile denedi). Küçük harflerin büyük harflerden büyük olması ise doğrudur (`"a" gt "A"`), çünkü ASCII'de küçük harflerin kodu daha büyüktür.

### 12.6 Mantıksal operatörler

Birden çok koşulu denetlemek gerektiğinde kullanılır (ekrandan, 02:40:00):

| Operatör | İşlev |
|---|---|
| `&&` | VE (AND) |
| `\|\|` | VEYA (OR) |
| `!` | DEĞİL (NOT) |

Örneğin bir sayının 10'dan küçük ya da eşit ve sıfırdan büyük olup olmadığı tek bir deyimle `&&` kullanılarak denetlenebilir.

## 13. Alt Programlar

Fonksiyon, bir argüman listesi verilerek kolayca yapılandırılabilen deyimler topluluğudur. Bazı dillerde alt program (subroutine), bazılarında fonksiyon denir; Perl'de fonksiyonlara alt program denir. Genel sözdizimi şöyledir: alt program `sub` ile başlar, alt programa aktarılacak bir argüman listesi vardır, normal programdaki gibi deyimler yer alır ve genellikle alt programın sonucunu ana programa döndüren bir `return` deyimi bulunur.

Hocanın örneği üçgenin alanını hesaplayan bir alt programdı. Uzun bir programda birçok yerde farklı girdilerle alan hesaplamak gerekiyorsa bir alan alt programı yazılır ve gerektiğinde kullanılır. Alt program bir kenarı ve yüksekliği alır, alanı bu ikisinin çarpımının yarısı olarak hesaplar ve ana programa döndürür; ana programda tek satırla çağrılır. <!-- BELİRSİZ: Alt program örneğinin kodu karelerde görünmüyor. -->

> **Ek bilgi (derste anlatılmadı):** Bu tür bir alt program Perl'de örneğin `sub area { my ($base, $height) = @_; return $base * $height / 2; }` biçiminde yazılabilir ve `$alan = area($taban, $yukseklik);` ile çağrılır. Argümanlar alt programa özel `@_` dizisiyle gelir.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:28:12): Perl ve Python yorumlanan diller midir, yoksa derlenen diller mi?

> **Çözüm (derste verildi):** İkisi de arada yer alır. Java'ya benzer biçimde program önce bir kerede okunup ara bir koda derlenir, sonra bir çalışma ortamında yürütülür. Bu nedenle betik dili olarak da anılırlar ve platformlar arası uyumludurlar (ayrıntı ve düzeltme için bkz. Bölüm 4).

**Soru 2** (derste sözlü, 00:58:37): `while` döngüsünün koşulu hiç yanlış olmayan, her turda bir saniye bekleyip bir hoş geldin iletisi yazan program çalıştırılınca ne olur?

> **Çözüm (derste verildi):** Program iletiyi sonsuza kadar yazar, kendiliğinden durmaz; Ctrl+C ile kesilir.

**Soru 3** (ekrandan, 01:30:00): `perl getlines.pl oddevent.pl` komutu çalıştırılınca ne olur? Komut satırında üç dosya adı verilirse ne değişir?

> **Çözüm (derste verildi):** İki program sırayla çalıştırılmaz. `getlines` veriyi klavye yerine argümandaki dosyadan okur ve ikinci programın metnini aynen yazdırır. Üç dosya adı verilirse üç dosyanın içeriği sırayla okunup yazdırılır.

**Soru 4** (ekrandan, 01:40:00): Aşağıdaki `patterns` programı bir dosyayla çalıştırıldığında ne yazdırır?

```perl
while ( $line = <> )
{
    print $line if $line =~ /even/;
}
```

> **Çözüm (derste verildi):** Yalnız içinde "even" geçen satırları yazdırır; "even" içermeyen satırlar yazdırılmaz. "even" hiç geçmeyen bir dosyada çıktı boştur.

**Soru 5** (ekrandan, 01:50:00): İki sayıyı toplayan programda `chomp $a;` ve `chomp $b;` satırları neden var?

> **Çözüm (derste verildi):** Sayı girildikten sonra Enter'a basılınca değişkene satır sonu karakteri de eklenir; `chomp` bu karakteri siler. Hoca bunun toplama yapmadan önce gerektiğini söyledi; Perl'in sayısal dönüşümde sondaki satır sonunu görmezden geldiğine ilişkin düzeltme için bkz. 9.4.

**Soru 6** (ekrandan, 02:30:00): İnsan ubikitininin 76 amino asitlik dizisi verilmiştir. İnsan UBC geni, bu dizinin dokuz doğrudan tekrarı ve C ucunda ek bir valinden (V) oluşan bir öncül kodlar. Perl ile öncülün dizisini oluşturun; uzunluğunu, yaklaşık molekül ağırlığını ve mRNA'daki karşılık gelen nükleotit sayısını hesaplayıp yazdırın.

> **Çözüm (derste verilmedi):** Ajan, slayttaki dizinin 76 amino asit olduğunu Python ile doğruladı.
>
> - Öncül dizisi: ubikitin dizisi 9 kez art arda yazılır, sonuna `V` eklenir. Perl'de örneğin `$precursor = $ubiquitin x 9 . "V";`.
> - Uzunluk: $9 \times 76 + 1 = 685$ amino asit.
> - mRNA'daki kodlayıcı nükleotit sayısı: her amino asit bir kodonla (3 nükleotit) kodlanır, $685 \times 3 = 2055$ nükleotit. Durdurma kodonu da sayılırsa $2055 + 3 = 2058$ nükleotit.
> - Yaklaşık molekül ağırlığı: amino asit başına ortalama 110 Da alınırsa $685 \times 110 = 75\,350$ Da, yani yaklaşık 75 kDa. Her kalıntının ortalama kütlesiyle ayrıntılı hesap yaklaşık 77 000 Da (yaklaşık 77 kDa) verir (ajan Python ile hesapladı).
>
> Derste hesapta hangi ağırlık değerlerinin kullanıldığı görünmüyor; bu yüzden sonuç kullanılan tabloya göre biraz değişebilir.

## Dersin Toparlaması

Bu derste programlamanın temel yapıları (sıralı, koşullu, yinelemeli) ve adım adım iyileştirme hatırlatıldıktan sonra biyoenformatikte kullanılan iki dil, Perl ve Python, karşılaştırıldı. Perl'in metin işlemedeki gücü ve biyoenformatikteki yaygınlığı, Python'un ise veri bilimi ve yapay zekâdaki yeri vurgulandı. Kurulum, yardım alma ve programları komut satırından çalıştırma gösterildi. Perl'de `-c`, `-w` ve `use strict` ile, Python'da `pdb` ile hata ayıklama örneklerle anlatıldı. Ardından Perl'in `while` ve `if/elsif/else` yapıları, komut satırı argümanlarıyla dosya okuma, `=~` ile düzenli ifade eşleme, standart akışlar, yönlendirme ve dosya tanıtıcıları işlendi. Son bölümde skaler, dizi ve hash değişkenleri, dize fonksiyonları, operatörler ve alt programlar tanıtıldı; ubikitin öncülü örneğiyle bu araçların biyolojik dizilere nasıl uygulanacağı gösterildi.

Hoca Perl'e girişin bir sonraki derste tamamlanacağını, ardından biyoenformatik konularına geçilip bu problemlerin çözümünde Perl'in kullanılacağını söyledi. Öğrencilere slaytları alıp Perl ve Python'u kurmalarını ve kavramları denemelerini önerdi; Perl'i öğrenmenin programlama bilgisine farklı bir bakış ve zenginlik katacağını belirtti.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
