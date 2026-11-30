# Ders 4 Genişletilmiş Notu: Dosya İşlemleri: Akışlar, fopen Modları ve Dosya Kopyalama Deneyleri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dosya Girdi/Çıktısı ve Akış Kavramı
- 2. Standart Akışlar
- 3. Metin Modu ve İkili Mod
- 4. FILE Yapısı, Dosya İşaretçisi ve Dosya Konum Göstergesi
- 5. EOF ve NULL Sabitleri
- 6. fopen ve Erişim Modları
- 7. Okuma ve Yazma Fonksiyon Aileleri
- 8. Tamponlama ve Okuma-Yazma Geçiş Kuralı
- 9. fclose ve Kaynakları Geri Vermek
- 10. Uygulama 1: Karakter Karakter Kopyalama
- 11. Uygulama 2: Satır Satır Kopyalama
- 12. Uygulama 3: Blok Blok Kopyalama
- 13. Deneylerin Toplu Sonucu
- Örnek Sorular

## 1. Dosya Girdi/Çıktısı ve Akış Kavramı

Bu derste dosya işlemleri (file input/output) ele alındı. Girdi ve çıktı, bilgisayarın belleği odak alınarak düşünülür: girdi, dosyadan belleğe gelen veridir; çıktı, bellekten dosyaya giden veridir. Komut satırı işlemlerinde de mantık aynıdır: girdi kullanıcıdan belleğe, çıktı bellekten ekrana gider.

Her programlama dilinin girdi/çıktı konusunda kendine özgü tanımları vardır. C mümkün olduğunca yaygın, geniş ve standart olmak ister. Ama çok farklı boyutta ve yetenekte donanımlar ve işletim sistemleri arasında ortak çalışan girdi/çıktı yazmak kolay değildir. Bu yüzden derste her zaman olduğu gibi ortak standartlar üzerinden konuşuldu; yine de beklenmedik durumlar olabileceği için denemenin (sınamanın) önemi vurgulandı.

Farklı platformlar arasında tek biçimli bir yapı sağlamak için diller genelde bir akış (stream) yapısı getirir. C'de bütün girdi/çıktı işlemleri, her biri bir dosya ya da aygıtla ilişkilendirilmiş akışlar üzerinden yapılır. Slayttaki ilkeler şunlardı (ekrandan, 00:15:00):

- C, terminal, teyp sürücüsü ya da diskteki dosya gibi aygıtlar arasında ayrım yapmaz.
- Bütün durumlarda girdi/çıktı, dosyalarla ya da aygıtlarla ilişkilendirilmiş akışlar üzerinden yapılır.
- Akış sıralı bir bayt dizisidir; tek boyutlu bir karakter dizisi gibi düşünülebilir.
- Bir dosyaya ya da aygıta okuma/yazma, akıştan veri okumak ya da akışa veri yazmak demektir.
- Girdi/çıktı yapabilmek için bir akışı bir dosya ya da aygıtla ilişkilendirmek gerekir. Bu, `FILE` adlı yapı türünden bir işaretçi tanımlanarak yapılır.

Akış sözcüğü elektrik akımı anlamında değil, nehir akışı anlamında düşünülmelidir: içinden sıra sıra baytlar akar. Önemli olan bu baytların nasıl, hangi sırayla ve hangi büyüklükte (tek tek mi, kaç baytlık bloklar hâlinde mi) alınıp aktarılacağıdır. Bir başka soru da akışın ucundaki kaynağın rastgele erişime izin verip vermediğidir. Hoca örnek olarak eskiden yaygın olan teyp kasetlerini verdi: bunlar rastgele erişime izin vermez, yalnız sıralı erişim yapılabilir. C, bu farklı ortamların en büyük ortak paydasına hitap etmeye çalışır.

Akışın iç yapısına derste fazla girilmedi. C, akışa erişmek için `FILE` türünden bir işaretçi yapısı tanımlamıştır. Bu türle çalışan çeşitli fonksiyonlar üzerinden işlemler yürütülür; yapının kendisinden çok onunla neler yapıldığı incelendi.

## 2. Standart Akışlar

Her ortamda varsayılan olarak üç akış vardır:

- `stdin`: standart girdi.
- `stdout`: standart çıktı.
- `stderr`: standart hata.

Kullanıcıdan bilgi alınırken aslında standart girdi akışı kullanılır. `scanf` bunu özellikle belirtmesek de arka planda komut satırına bağlı `stdin` üzerinden yapar. `stdout` ise komut satırı ekranına, yani konsola bağlıdır. Eski ana bilgisayarlarda standart girdi bir kart okuyucu, standart çıktı bir satır yazıcısı (line printer), standart hata ise sistem sorumlusuna acil mesaj gönderen bir aygıt olabilirdi.

Dosyalarla çalışırken komut satırı fonksiyonlarının çok benzerleri kullanılır: başlarına `f` harfi gelen `fprintf`, `fscanf` gibi fonksiyonlar.

## 3. Metin Modu ve İkili Mod

Bir akışa ya metin (text) modunda ya da ikili (binary) modda erişilir; hangisinin kullanılacağı senaryoya göre seçilir.

### 3.1 Metin modu

Bir insanın açıp okuyup anlayabileceği metinlerle (kelime işlem türü çalışmalar) ya da kendi içinde mantıksal biçimi olan ama arka planda metin tabanlı olan dosyalarla (HTML, CSS, JSON, XML) çalışılacaksa metin modu kullanılır.

Metin modunda her okuma ya da yazma komutu varsayılan olarak `\n` (yeni satır) karakteriyle ve `\0` (null) karakteriyle ilgilenir. Ancak farklı işletim sistemleri satırları farklı biçimlerde sakladığı için her satırın illa yeni satır karakteriyle bitmesi gerekmez; bu kural genelde geçerlidir ama istisnaları vardır. Kaynakta satırlar `\n` ile bitmese bile çalışma zamanı fonksiyonlarının okuma sırasında bunu eklediği söylenir; hoca buna güvenmeden önce denemeyi, sonra kodu ona göre yazmayı önerdi. Çalışma zamanı fonksiyonları satır sonu karakterlerini değiştirebilir; örneğin `\n` yerine satır başı (carriage return) karakteri koyabilir. Slayttaki sonuç cümlesi şuydu: bir sistemde çalışan programlar başka bir sistemde tam olarak aynı biçimde çalışmayabilir.

### 3.2 İkili mod

İkili mod da bazı açılardan sisteme bağlıdır, ama en azından şu garanti vardır: derleyici gelen ya da giden baytları hiçbir biçimde yorumlamaz, bitleri göründükleri gibi okur ve yazar. Yorumlama ve işleme tamamen programcıya kalır. Slayttaki maddeler (ekrandan, 00:20:00):

- İkili akışlar, satır yapısı olmayan ve dosyanın içeriğini birebir korumanın önemli olduğu metin dışı veriler için kullanılır.
- Dosyanın satır yapısını korumak daha önemliyse metin akışı kullanılmalıdır.
- Üç standart akış (`stdin`, `stdout`, `stderr`) metin modunda açılır.
- UNIX ortamlarında metin ve ikili mod arasındaki fark yüzeyseldir, çünkü UNIX bütün veriyi ikili veri olarak ele alır.
- Yine de UNIX ortamında programlarken başka sistemlere taşımada çıkabilecek zorluklara dikkat edilmelidir.

Kendi oluşturduğumuz, örneğin bir `struct` yapısından kayıtlar yazıp okuyorsak genelde ikili mod kullanılır.

İkili modda yapılan işlemler genel olarak metin modundakilerden daha hızlıdır. Metin modunda metnin UTF gibi kodlamalarla ikiliye çevrilmesi gerekebilir; bu bir ek yük getirir. Donanım en alt düzeyde zaten 0 ve 1 ile, yani ikili çalıştığı için ikili mod genelde daha hızlıdır.

Bütün akışlar varsayılan olarak metin modunda açılır. İkili mod isteniyorsa bu, dosya `fopen` ile açılırken özellikle belirtilir.

## 4. FILE Yapısı, Dosya İşaretçisi ve Dosya Konum Göstergesi

Herhangi bir dosya işlemi yapabilmek için bir akışı bir dosyayla ilişkilendirmek gerekir. Derste doğrudan aygıtlarla değil, belirli bir dosya üzerinden çalışıldı. (Slaytlarda sık sık aygıttan söz edilmesinin nedeni, UNIX'te her şeyin bir aygıt/dosya olarak ele alınmasıdır.) Bunun için `FILE` türünden bir işaretçi tanımlanır.

`FILE` yapısının ayrıntılarını merak eden `stdio.h` başlık dosyasını kurcalayabilir. Orada dosyanın adı, erişim modu ve sıradaki karakteri gösteren bir işaretçi gibi alanlar görülür. Erişim modu önemlidir: dosyaya okumak için mi, yazmak için mi, yoksa sonuna eklemek için mi erişildiğini belirtir. Bu ayrıntılar gerçeklemeye bağlı (implementation dependent) olabilir ve yapının sunduğu bazı bilgilere doğrudan erişilemeyebilir.

Slayttaki maddeler (ekrandan, 00:25:00):

- Programda tanımlanması gereken dosya işaretçisi, `fopen()` fonksiyonunun döndürdüğü akış kimliğini tutar.
- Akıştan okumak, akışa yazmak ya da akışı kapatmak için dosya işaretçisi kullanılır.
- Bir program aynı anda birden fazla akış açabilir, ama her gerçekleme eşzamanlı akış sayısına bir sınır koyar.
- Her `FILE` yapısının alanlarından biri, bir sonraki karakterin okunacağı ya da yazılacağı baytı gösteren dosya konum göstergesidir (file position indicator).
- Dosyadan okudukça ya da dosyaya yazdıkça işletim sistemi dosya konum göstergesini bir sonraki baytı gösterecek biçimde ayarlar.

Aynı anda kaç akış açılabileceği konusunda hoca kesin bir sayı vermedi. Bir döngü içinde örneğin 64 farklı dosya işaretçisiyle 64 ayrı dosya oluşturmaya çalışılarak üst sınır keşfedilebilir. Ama sıradan programlarda birkaç dosya işaretçisinden fazlasına pek gerek olmaz; aynı anda onlarca dosyayı karşıya yükleyen bir dosya paylaşım uygulaması gibi durumlar başkadır.

Burada iki ayrı kavram vardır. Dosya işaretçisi (file pointer) hangi dosyayla çalışıldığını, dosya konum göstergesi (file position indicator) ise o anda o dosyanın hangi baytında olunduğunu söyler. Hoca, "dosya işaretçisi" derken `FILE` türünden işaretçiyi kastettiğini, ağzından "konum işaretçisi" kaçarsa bunun dosya konum göstergesi anlamına geldiğini belirtti. Dosya konum göstergesine doğrudan erişilemez; bazı erişme yolları vardır ama taşınabilirlikleri sıfırdır. Dosyada sırayla değil de belirli bir yere gitmek gerekiyorsa yapılması gereken, rastgele erişim (random access) yöntemini kullanmaktır.

> **Hocanın vurgusu:** Dosya işaretçisi ile dosya konum göstergesini birbirine karıştırmayın.

## 5. EOF ve NULL Sabitleri

Dosya işlemlerinde de temel kitaplık `stdio.h`'tır. İçinde iki önemli sabit vardır:

- `NULL`: Daha önce bellek ayırma konusunda görüldü. `malloc` ya da `calloc` bellek ayıramazsa `NULL` işaretçi döndürür ve standart uygulamamız "bellek yok" deyip programdan çıkmaktır.
- `EOF` (end of file): İlgili dosya işaretçisinin bağlı olduğu dosyanın ya da akışın sonuna ulaşılıp ulaşılmadığını bildirir. Sona ulaşıldıysa ilgili fonksiyon `EOF` değerini döndürür, ulaşılmadıysa başka bir değer döndürür.

## 6. fopen ve Erişim Modları

Hangi amaçla olursa olsun bir dosyayı açmak için önce `fopen` fonksiyonu kullanılır. İki parametre alır: birincisi dosya adı, ikincisi erişim modu. Erişim modunda hem metin modu mu ikili mod mu olduğu, hem de okuma mı, yazma mı, ekleme mi amaçlandığı belirtilir.

Metin modunu ifade eden `t` harfi yazılmazsa dosya zaten varsayılan olarak metin modunda açılır. Mod harfleri büyük/küçük harfe duyarlıdır; küçük harf kullanılmalıdır. Slayttaki tablo (ekrandan, 00:30:00):

| Mod | Anlamı |
|---|---|
| `"r"` | Var olan bir metin dosyasını okumak için açar. Okuma dosyanın başından yapılır. |
| `"w"` | Yazmak için yeni bir metin dosyası oluşturur. Dosya zaten varsa sıfır uzunluğa kesilir. Dosya konum göstergesi başlangıçta dosyanın başındadır. |
| `"a"` | Var olan bir metin dosyasını ekleme modunda açar. Yalnız dosya sonu konumuna yazılabilir. Dosya konum göstergesi açıkça taşınsa bile yazma dosya sonunda yapılır. |
| `"r+"` | Var olan bir metin dosyasını okuma ve yazma için açar. Dosya konum göstergesi başlangıçta dosyanın başındadır. |
| `"w+"` | Okuma ve yazma için yeni bir metin dosyası oluşturur. Dosya zaten varsa sıfır uzunluğa kesilir. |
| `"a+"` | Var olan bir dosyayı açar ya da yenisini oluşturur, ekleme modunda. Dosyanın her yerinden okunabilir, ama yalnız dosya sonu işaretine yazılabilir. |

Hocanın anlatımıyla:

- Yalnız `r` kullanılırsa dosya okuma amaçlı açılır. Bir dosyayı baştan okumak en anlamlısı olduğu için dosya konum göstergesi otomatik olarak dosyanın başına yerleştirilir.
- Yazma amaçlı erişmek için `w` kullanılır. Aynı adlı dosya zaten varsa dosyanın eski hâli silinir ve hiçbir biçimde geri alınamaz. Yazarken genelde temiz bir sayfa açıp baştan yazmak istendiği için dosya konum göstergesi başa konur.
- Dosyanın mevcut hâlinin sonuna ekleyerek yazmak isteniyorsa `a` (append) kullanılır. Konum göstergesi dosyanın mevcut hâlinin sonuna gider. Yazdıkça ileri gider; geri alınabilir, ama geri alınabilecek en erken yer dosyanın açıldığı andaki son noktasıdır.
- `r` ile okuma için açılan dosyaya yazılamaz, `a` ile ekleme için açılan dosyadan okunamaz.
- Bu katılığı esnetmek için `+` karakteri eklenir. `r+` ile dosyaya hem okumak hem yazmak için erişilir; konum göstergesi yine başa yerleşir. `w+` ile de iki amaçla çalışılır, ama aynı adlı dosya varsa yine silinir. `a+` ile hem sona eklenebilir hem okunabilir; her yerden okunabilir, ama yazma ancak dosyanın açıldığı andaki sonundan sonrasına yapılabilir.

İkili modda aynı işlemler için harfin yanına `b` eklenir: `rb`, `wb`, `ab`. `+` içeren modlar için de `rb+`, `wb+`, `ab+` yazılır. Slaytta da ikili modların, mod adına `b` eklenmesi dışında tamamen aynı olduğu, örneğin ikili bir dosyayı okumak için `"rb"` kullanılacağı yazıyordu.

İkinci bir tablo aynı bilgiyi özellik bazında veriyordu (ekrandan, 00:35:00). Örneğin akıştan okuma yapılacaksa `r`, `r+`, `w+` ya da `a+` kullanılabilir:

| Özellik | r | w | a | r+ | w+ | a+ |
|---|---|---|---|---|---|---|
| Dosya açılmadan önce var olmalı | * |  |  | * |  |  |
| Eski dosya sıfır uzunluğa kesilir |  | * |  |  | * |  |
| Akıştan okunabilir | * |  |  | * | * | * |
| Akışa yazılabilir |  | * | * | * | * | * |
| Akışa yalnız sonuna yazılabilir |  |  | * |  |  | * |

**Soru:** Mevcut dosyanın önceki hâlinin başına da yazmak istersem ne yapmalıyım?
**Cevap:** İşin kolayı birden fazla akış kullanmaktır, ama aynı dosyaya aynı anda birden fazla akış açılmamalıdır. Örneğin önce dosya okuma amaçlı açılır, `w` ile açılmış ikinci bir dosyaya kopyası çıkarılır, dosyalar kapatılır; sonra baştaki yazma işlemleri yapılıp ardından eski içerik eklenir. Yani birden fazla akış kullanan, ama aynı dosyaya aynı anda birden fazla dosya işaretçisi açmayan çözümler kurulur.

**Soru:** `b` harfini `+` işaretinin sağına yazsak olur mu?
**Cevap:** Bu gerçeklemeye bağlıdır. Hocanın hatırladığı ve en yaygın olan kullanım `+` işaretini en sağa koymaktır (`"rb+"`); denenip görülmesi önerildi.

> **Ek bilgi (derste anlatılmadı):** C standardı hem `"rb+"` hem `"r+b"` yazımını tanımlar; ikisi aynı anlamdadır.

## 7. Okuma ve Yazma Fonksiyon Aileleri

`fopen` bir dosya işaretçisi döndürür. Bu işaretçinin `NULL` olup olmadığı mutlaka kontrol edilmelidir. Belirtilen dosya olmayabilir, dosya vardır ama okuma hakkı olmayabilir, ya da dosya görünür ama bozulmuştur; başka nedenler de olabilir.

Yazmak için `fprintf` kullanılabilir; `%s`, `%d`, `%c` gibi biçim dizgileri burada da aynı biçimde kullanılır. `printf`'in karşılığı `fprintf`, `scanf`'in karşılığı `fscanf`'tir. Bunlara alternatif olarak farklı erişim yöntemleri sunan fonksiyonlar da vardır:

- Karakter karakter: Bir metin dosyasını karakter karakter okumak için `getc`, tek tek karakter yazarak ilerlemek için `putc` kullanılır.
- Satır satır: Bir satır okumak için `fgets` (file get string), bir satır yazmak için `fputs` kullanılır.
- Blok blok: İkili modda kayıt kayıt okumak ve yazmak için `fread` ve `fwrite` kullanılır. Örneğin bir `struct` yapısıyla kendi kayıtlarımızı oluşturup yazıyorsak tercih edilecek yöntem budur.

İlk iki ailenin daha çok metin modunda anlamı vardır. Her yöntemin avantajları ve dezavantajları derste denemelerle gösterildi.

## 8. Tamponlama ve Okuma-Yazma Geçiş Kuralı

### 8.1 Geçiş kuralı

Bazı modlarda bir dosyadan hem okunabilir hem yazılabilir. Ancak bir akıştan okuyup ardından aynı akışa yazmak peş peşe yapılamaz. Okuma bittikten sonra şu üç fonksiyondan biri çağrılmalı, ancak ondan sonra yazılmalıdır; yazmadan okumaya geçerken de aynı kural geçerlidir (ekrandan, 00:40:00):

- `fseek`: Akış içinde dosya konum göstergesini belli bir bayta taşır.
- `rewind`: Dosya konum göstergesini dosyanın en başına alır.
- `fflush`: Tampon belleği boşaltmaya zorlar.

Slayta göre bu üç fonksiyon, tamponları boşaltan tek girdi/çıktı fonksiyonlarıdır; bu yüzden geçişlerde kullanılmaları gerekir.

### 8.2 Tampon bellek neden var?

İşin doğası gereği bellek sistemi ile dosya sistemi çok farklı hızlarda çalışır: bellek erişimi çok hızlı, dosya erişimi çok yavaştır. Hoca önce şehir şebekesinden gelen yoğun suyun mutfağa gelene kadar giderek hızı düşürülen borulardan geçmesini örnek verdi, sonra şu benzetmeyi yaptı: Eskiden yangın söndürmek için insanlar elden ele kovayla su taşırdı. Bu insanlardan biri yorulup ayak uyduramazsa bazı kovaları alamaz, kovalar düşer ya da dökülür. Bunu engellemenin bir yolu ona destek olacak birkaç kişi daha koymaktır. Bu kişiler bir tampon bölge oluşturur ve suyun dökülmesini engeller.

Dosya sistemleri de böyle çalışır. Bellekten çok hızlı gelen veri doğrudan dosya sistemine gönderilmez. Dosya sistemine erişmek isteyen birden fazla uygulama olacaktır; aynı dosyaya olmasa bile farklı dosyalardan okumak ya da farklı dosyalara yazmak istenebilir. Bunlar aynı diskteyse disk bu kadar yoğun isteği karşılayamaz. Bu yüzden hem donanımlar hem işletim sistemleri tampon bellek (İngilizce cache memory) kullanır.

Eski tip dönen manyetik sabit disklerde diskin performansını belirleyen etkenlerden biri üzerindeki tampon bellekti; diskler 128 MB, 512 MB, en büyükleri 1-2 GB kadar RAM tampon bellek içerebilir. Yoğun yazma işlemleri olacaksa yazılacak bilgiler önce bu tamponda bekletilir. Disk kafası ilgili yere konumlanıp önceki işlemleri bitirince sıradaki işi tampondan alır. Okumada da işletim sistemi bazı tahmin yöntemleriyle diskten bazı baytları önceden belleğe çekebilir ve uygulamaya bu baytları bellekten verebilir. Bunlar sistemin kendi yaptığı iyileştirmelerdir.

Örneğin yazma komutları verildikten sonra okuma yapılacaksa, yazılacak veri henüz dosyaya yazılmamış ve tamponda bekliyor olabilir. `fflush` tamponun boşaltılmasını zorlar, boşalmamışsa en azından boşalana kadar beklenmesini sağlar. Bu hem çıktı hem girdi açısından düşünülebilir.

### 8.3 Bellekte biriktirme seçeneği

Slayta göre bellek sıkıntısı yoksa girdi akışından veri okunabilir, çıktı verisi bellekte oluşturulup tutulabilir ve en sonunda çıktı akışına yazılabilir. Bellek sıkıntısı varsa ne kadar boş bellek varsa bir seferde o kadar bayt okunup başka bir akışa o kadar bayt olarak yazılabilir.

Girdi ve çıktı akışları aynı dosyayı gösterebilir, ama okunan dosya ona yazılmadan önce kapatılmalıdır. Hangi mod kullanılırsa kullanılsın (`a+`, `r+`, `w+`, ikili sürümleri), iki farklı dosya işaretçisi aynı dosyayı gösteriyorsa yukarıdaki üç fonksiyon da kurtarmaz. Önce birinci dosya işaretçisiyle yapılacak iş yapılır, o işaretçi kapatılır, sonra diğer işlemlere geçilir.

## 9. fclose ve Kaynakları Geri Vermek

Dosya kapatmak için `fclose` kullanılır. Tek parametre alır: daha önce açılabilmiş, `NULL` olmayan bir dosya işaretçisi. Akışı kapatır ve aynı zamanda tampon belleği boşaltır.

Aynı anda açılabilecek akış sayısında bir sınır olabileceği için kullanılmayan dosyaları kapatmak önemlidir. Programdan çıkarken kapatmak daha da önemlidir. Önceki haftalarda görüldüğü gibi karmaşık işaretçi aritmetiği yapılırken bir yıldızı ya da parantezi yanlış yere koymak programın donup kalmasına yol açabilir. O sırada bir dosya işaretçisi, hele yazma modunda açık kalmışsa ve program komut satırı penceresi kapatılarak ya da Ctrl+C ile zorla sonlandırılırsa, dosyaya yazılanlar kaybolabilir ve geri almanın hiçbir yolu yoktur.

> **Hocanın vurgusu:** `main` fonksiyonundan `exit` ya da `return` ile çıkmadan önce iki işi kesinlikle unutmayın: ayrılan belleği geri vermek (`free`) ve dosya işaretçilerini `fclose` ile kapatmak. Hangisinin önce yapılacağı akışa göre seçilebilir. Veri kaybı çok ciddi bir sorundur.

## 10. Uygulama 1: Karakter Karakter Kopyalama

### 10.1 Senaryo

Farklı erişim modlarını, dosya açmayı, kapatmayı, okumayı ve yazmayı uygulamalı görmek için senaryo bir dosyanın kopyasını almaktı. Bu iş hem metin modunda hem ikili modda yapıldı; metin tarafında karakter karakter ve satır satır kopyalama, sonra blok blok kopyalama denendi. Her sürüm üç tür dosya üzerinde çalıştırıldı:

- Bir metin dosyası (`sss.txt`): kelime işlemcinin otomatik metin oluşturma özelliğiyle üretilmiş üç paragraflık bir içerik.
- Bir PDF dosyası (`sss.pdf`): PDF çok hassas bir ikili biçimdir; tek bir bayt eksik, fazla ya da hatalı olursa dosya açılamaz. Yarım inmiş bir PDF, indiği kadarıyla açılmaz.
- Bir Word dosyası (`sss.docx`): o da ikili bir biçimdir ve kritik hatalara karşı hassastır.

Hedef dosyalar `ddd.txt`, `ddd.pdf`, `ddd.docx` adlarıyla oluşturuldu.

### 10.2 Kod

Programın başında iki sabit tanımlandı: başarısızlık için `FAIL` 0, başarı için `SUCCESS` 1. `copyfile` fonksiyonu iki karakter işaretçisi alır: girdi dosyasının adını içeren `infile` ve çıktı dosyasının adını içeren `outfile`. Bir dosyadan diğerine kopyalama yapılacağı için iki ayrı akışa, yani iki ayrı dosya işaretçisine ihtiyaç vardır: `fp1` ve `fp2`. Kod (ekrandan, 00:55:00; açma satırlarındaki modlar anlatımdan):

```c
#include <stdio.h>
#include <stdlib.h>
#define FAIL 0
#define SUCCESS 1
int copyfile(char * infile, char * outfile){
  FILE *fp1, *fp2;
  if ((fp1 = fopen(infile, "rb")) == NULL) {
    printf("Could not open the input file\n"); return FAIL;
  }
  if ((fp2 = fopen(outfile, "wb")) == NULL) {
    printf("Could not open the output file\n"); fclose( fp1 ); return FAIL;
  }
  while (!feof( fp1 ))
    putc( getc(fp1), fp2 );
  fclose(fp1); fclose(fp2); return SUCCESS;
} //to be continued with the main method

int main(){
  char infl[100], outfl[100];
  int result;
  printf("enter name of the input file\n");  scanf("%s", infl);
  printf("enter name of the output file\n"); scanf("%s", outfl);

  result=copyfile(infl, outfl);
  if(result == SUCCESS)
    printf("input file is copied to the output file \n");
  if(result == FAIL)
    printf("input file could not be copied to the output file \n");
  system("pause"); return 0;
}
```

<!-- BELİRSİZ: copyfile fonksiyonunun açma satırları karelerde görünmüyor; "rb" ve "wb" modları ile ilk hata mesajı anlatımdan ve sonraki örneklerin aynı yapıdaki kodundan kuruldu. -->

Akış şöyledir:

- İlk dosya okuma (`r`) ve ikili (`b`) modda açılır. Bir karakter bir bayt olduğu için bayt bayt okunup bayt bayt yazılacaktır. Açılamazsa dosya işaretçisi `NULL` olur; "girdi dosyası açılamadı" denip `FAIL` döndürülür.
- İkinci dosya yazma (`w`) ve ikili (`b`) modda açılır. Açılamazsa ilk açılan dosya kapatılır, sonra `FAIL` döndürülür. Hoca bu kapatmanın önemli olduğunu vurguladı.
- `feof` fonksiyonu, dosya işaretçisinin gösterdiği akışın sonuna gelinip gelinmediğini söyler. Sona gelinmişse sıfır olmayan (doğru) bir değer, gelinmemişse sıfır döndürür.
- Sona gelinmediği sürece `getc` ile `fp1`'den bir karakter alınır ve alınır alınmaz `putc` ile `fp2`'ye yazılır. Bu, kaynak dosyada okunacak bayt kalmayana kadar tekrarlanır.
- Sonunda iki dosya da kapatılır ve başarı kodu döndürülür.

`main` fonksiyonunda kaynak ve hedef dosya adlarını tutmak için 100 karakterlik iki dizi tanımlandı. Dinamik bellek yönetimiyle uğraşmadan dosya işlemlerine odaklanmak için basit tutuldu.

### 10.3 Tam yol, göreli yol ve çalışma dizini

Bir öğrenci 100 karakterin çok olup olmadığını sordu. Hoca bunun duruma göre değiştiğini anlattı: dosya, programın çalıştığı konumdan bağımsız belirli bir konumdan okunacaksa dosyanın tam yolunu (full path), yani dizinleriyle birlikte bütün adını yazmak gerekir; bu da uzun olabilir. Uygulama ile dosyalar birbirine yakın konumdaysa göreli yol (relative path) kullanılabilir.

Dosya gezgininde dosya adı uzantılarını göster ayarı açılınca dosyanın asıl adının `sss.txt` olduğu görülür. Dosyanın adı ve uzantısı, son nokta karakterinden sonraki karakterlerle ayrılır; programda dosyaya bu tam adla ulaşılmalıdır.

Programın IDE'den mi komut satırından mı çalıştırıldığına göre varsayılan çalışma dizini farklı olabilir; farklı IDE'ler de farklı davranabilir. Derste program IDE'den çalıştırılıp yalnız `sss.txt` ve `ddd.txt` adları verilince "girdi dosyası açılamadı" mesajı geldi ve kopyalama yapılmadı. Aynı program, çalıştırılabilir dosyanın bulunduğu dizinde açılan bir komut satırından çalıştırılınca dosya açıldı ve kopyalandı (ekrandan, 01:10:00):

```text
C:\DevCpp4\code>Hafta13p.exe
enter name of the input file
sss.txt
enter name of the output file
ddd.txt
input file is copied to the output file
Press any key to continue . . .
```

### 10.4 Sonuçlar

**Metin dosyası, ikili mod:** Kopya genel olarak doğruydu, ama hedef dosyanın sonuna fazladan bir karakter eklenmişti: üstünde iki nokta olan bir `y` (`ÿ`). Hoca neden eklendiğini o an araştırmanın zahmetli olacağını söyledi; çıkarılacak ders, metin dosyasını ikili modda açıp bayt bayt kopyalamanın genelde doğru çalıştığı, ama sonunda küçük bir sorun çıkabileceğiydi. Dosyanın sonundaki boş satırların (fazla Enter'ların) buna yol açıp açmadığını görmek için boş satırlar silinip tekrar denendi; `ÿ` yine eklendi. Döngüde EOF'tan bir bayt önce durmak için o konumu bütün platformlarda hassas biçimde bulmak neredeyse imkânsız olduğundan, hoca metin dosyasının ikili modda açılmamasını önerdi.

> **Ders sonrası not:** Fazladan karakterin nedeni döngünün yapısıdır. `feof` ancak bir okuma dosya sonunu geçmeye çalışıp başarısız olduktan sonra doğru döner. Son gerçek bayt okunduğunda `feof` hâlâ yanlıştır; döngü bir kez daha döner, `getc` `EOF` (-1) döndürür ve `putc` bu değeri `0xFF` baytı olarak yazar. Bu bayt Windows'un Latin kod sayfasında `ÿ` diye görünür. Kod Linux'ta `gcc -Wall` ile derlenip (`system("pause")` kaldırılarak) 20 baytlık bir metin dosyasıyla denendi; kopya 21 bayt oldu ve son baytı `0xFF` çıktı. Bu yüzden fazla bayt yalnız metin dosyasına değil her dosyaya eklenir.

> **Ek bilgi (derste anlatılmadı):** Doğru kalıp, okunan değeri `int` bir değişkende tutup `EOF` ile karşılaştırmaktır: `int c; while ((c = getc(fp1)) != EOF) putc(c, fp2);`. Değişken `char` olursa `0xFF` baytı `EOF` ile karıştırılabilir. Bu sürüm derlenip denendi; hem metin dosyasını hem içinde rastgele baytlar olan bir ikili dosyayı birebir kopyaladı.

**PDF, ikili mod:** Kopya sorunsuz açıldı, üç paragraf eksiksizdi ve fazladan bir şey eklenmemişti. PDF içinde metin olsa da dosyanın kendisi ikili biçimde olduğu için ikili modda kopyalamak başarılı oldu. (Sona eklenen tek baytı PDF okuyucu tolere etmiş olmalı; büyük olasılıkla.)

**Word dosyası, ikili mod:** Kopya açılamadı; Word dosyada sorun olduğunu söyledi. Kurtarma seçeneğiyle açılabildi. Hoca, kullanılan Word sürümünün eski olduğunu, yeni bir sürümün bu küçük hatayı onarabileceğini söyledi. Sonuç: Word belgesi bu yöntemle kopyalanırsa işe yaramaz.

**Metin modunda aynı kod:** `"rb"`/`"wb"` yerine `"r"`/`"w"` yazılarak denendi. Metin dosyasının sonuna yine `ÿ` eklendi. PDF ilk denemede kopyalanamadı, çünkü hedef `ddd.pdf` o sırada PDF okuyucuda açıktı ve okuyucu dosyayı kilitlemişti; `fopen` yazma için açamadı. Kaynak `sss.pdf` ise bozulmadı, çünkü kod güvenli yazılmıştı. Okuyucu kapatılıp tekrar denenince kopya oluştu ama düzgün değildi. Word dosyası da bozuldu ve kurtarılamadı. Hoca bunu mantıklı buldu: bu dosyalar özünde ikili biçimdedir ve metin modunda kopyalama onlara uygun değildir.

> **Ek bilgi (derste anlatılmadı):** Windows'ta metin modunda okuma sırasında `\r\n` çiftleri `\n`'e, yazma sırasında `\n` karakterleri `\r\n`'e çevrilir; ayrıca metin modunda okurken `0x1A` (Ctrl+Z) baytı dosya sonu sayılabilir. İkili bir dosyada bu baytlar rastgele bulunduğu için metin modunda kopyalama dosyayı bozar.

### 10.5 getc/putc ile fgetc/fputc

Slayta göre (ekrandan, 01:15:00) akışa bir karakter okuyup yazan dört fonksiyon vardır:

- `getc()`: akıştan bir karakter okuyan bir makro.
- `fgetc()`: `getc()` ile aynı, ama fonksiyon olarak gerçeklenmiş.
- `putc()`: akışa bir karakter yazan bir makro.
- `fputc()`: `putc()` ile aynı, ama fonksiyon olarak gerçeklenmiş.

`getc()` ve `putc()` genelde makro olarak gerçeklenir, `fgetc()` ve `fputc()` ise fonksiyon olmaları garanti olan sürümlerdir. Makro oldukları için `putc` ve `getc` genelde çok daha hızlı çalışır; slayta göre `fgetc` ve `fputc`'den neredeyse iki kat hızlıdır. Ancak makro oldukları için yan etki sorunlarına açıktırlar; slayttaki tehlikeli çağrı örneği `putc('x', fp[j++]);` idi. Argüman yan etkili işleçler içeriyorsa `fgetc()` ya da `fputc()` kullanılmalıdır. Hoca, fonksiyonlarda bazı tür denetimi avantajları olduğunu ama pratikte büyük fark olmadığını, makro ile fonksiyon farkının dosyalar konusundan sonra ayrıca konuşulacağını söyledi.

Hoca ayrıca dosya işaretçisi de bir işaretçi olduğu için onu dizi işleciyle ya da `++` ile ilerletmeye çalışmanın riskli olduğunu, bazı yerlerde çalışsa bile her yerde çalışma olasılığının çok düşük olduğunu, bununla hiç uğraşılmaması gerektiğini söyledi.

Hoca slaytta `getc`'in dönüş değerini `EOF` ile karşılaştıran bir döngü seçeneğinin de çalışmadığını, nedeninin slaytta birkaç sözcükle yazıldığını söyledi ve ayrıntısına girmedi.

<!-- BELİRSİZ: Bu seçeneğin gösterildiği slayt karelerde okunamıyor; slayttaki kodun tam biçimi ve çalışmama gerekçesi doğrulanamadı. -->

> **Ders sonrası not:** Okunan değer `int` bir değişkende tutulduğunda `(c = getc(fp1)) != EOF` kalıbı çalışır (yukarıdaki ek bilgi bloğundaki deneme). Slayttaki sorun büyük olasılıkla değişkenin `char` tanımlanması ya da dönüş değerinin saklanmadan iki kez `getc` çağrılması gibi bir ayrıntıdan kaynaklanıyordu.

Kodda `getc`/`putc` yerine `fgetc`/`fputc` yazılıp aynı denemeler yapıldı, önce metin modunda, sonra ikili modda. Sonuçlar değişmedi: metin dosyasının sonuna yine `ÿ` eklendi, PDF yalnız ikili modda düzgün kopyalandı, Word dosyası yine açılamadı ve bu kez kurtarılamadı.

## 11. Uygulama 2: Satır Satır Kopyalama

### 11.1 Kod

Bu sürümde yalnız `copyfile` fonksiyonunun gövdesi değişti, `main` aynı kaldı (ekrandan, 01:20:00 ve 01:25:00):

```c
#include <stdio.h>
#define FAIL 0
#define SUCCESS 1
#define LINESIZE 100
int copyfile(char * infile, char * outfile){
  FILE *fp1, *fp2; char line[LINESIZE];
  if ((fp1 = fopen(infile, "r" )) == NULL) {
    printf("Could not open the input file\n"); return FAIL;
  }
  if ((fp2=fopen (outfile, "w" )) == NULL) {
    printf("Could not open the output file\n"); fclose( fp1 ); return FAIL;
  }
  while (fgets ( line, LINESIZE-1, fp1 ) != NULL)
    fputs( line, fp2 );
  fclose(fp1); fclose(fp2); return SUCCESS;
} //the main method will be the same as the previous example
```

Slayttaki açıklama kutusu, farkın `while` döngüsünde ve gövdesinde olduğunu söylüyordu. Satır satır okunacağı için karakter türünden `line` dizisi eklendi. Bir satırın en fazla kaç karakter olabileceğini bilmek gerekir; burada `LINESIZE` 100 alındı.

### 11.2 Satır uzunluğu sınırı

Örnek metin dosyasındaki bir paragraf 100 karakterden uzun muydu? Hoca bunu kelime işlemcinin sayma özelliğiyle kontrol etti; paragrafın boşluklar dahil karakter sayısı 100'ü açıkça geçiyordu.

Ekranda bir paragrafın birkaç satıra yayılmış görünmesi, onun birkaç satır olduğu anlamına gelmez. Not defterinde sözcük kaydırma kapatılınca görüldüğü gibi, gerçek yeni satır yalnız paragraf sonunda başlar; paragrafın tamamı tek bir satırdır. Yani satır için olabilecekten daha az yer ayrılmıştı, buna rağmen bu yüzden sorun çıkmadı. Hoca, sorun çıkacaksa dosya biçimleri yüzünden çıkacağını söyledi.

### 11.3 fgets ve fputs

`gets` varsayılan olarak standart girdiden okur; dosya için `fgets` ve `fputs` kullanılır. `fgets` parametreleri:

- Birinci parametre: okunanın yazılacağı tampon bellek alanı (dizi).
- İkinci parametre: en fazla kaç karakter okunacağı; ayrılan alanın boyutuna uyulmalıdır.
- Üçüncü parametre: hangi dosya işaretçisinden okunacağı.

`fgets` yeni satır karakterini ya da EOF'u görene kadar ya da en fazla karakter sayısına ulaşana kadar okumaya devam eder. En az bir karakter okuyabildiyse `NULL` döndürmez; hiç karakter okuyamadıysa `NULL` döndürür. Böylece `fgets` kullanılarak dosyanın sonuna gelinip gelinmediği bu biçimde kontrol edilir. `NULL` değilse dosya sonuna gelinmemiştir ve okunan veri `fputs` ile hedefe yazılır. Sonunda iki dosya da kapatılır.

`fgets` diziye yazdığı karakterlerin sonuna otomatik olarak bir null karakteri (`'\0'`) ekler. EOF'a ulaşmadıysa ilk argümanı, yani `s` dizisini geri döndürür.

**Soru:** `fgets` diziyi zaten geri döndürüyorsa neden ayrıca parametre olarak veriyoruz? Yalnız dönüş değerini kullansak olmaz mı?
**Cevap:** Hocanın görüşüne göre parametre olarak verilen dizi daha sağlam çalışır; başka platformlarda dönüş değerinin düzgün olmayabileceğini düşündüğünü söyledi.

Slayttaki satır girdi/çıktısı ve `fgets`/`gets` karşılaştırması (ekrandan, 01:35:00):

- `fputs()` prototipi: `fputs(char *s, FILE stream)`. `fputs()`, birinci argümanla belirtilen diziyi ikinci argümanla belirtilen akışa yazar.
- Kod örneğinde ikili bir dosyayı satır girdi/çıktısıyla kopyalamak bozuk bir dosya üretti.
- `gets()` satırları `stdin`'den okuyan fonksiyondur.
- İki fonksiyon da yazılan son karakterden sonra bir null karakteri (`'\0'`) ekler.
- Ancak `gets()` sonlandırıcı yeni satır karakterini diziye yazmaz; `fgets()` ise yeni satır karakterini (ya da dosyanın son satırını aldıysa EOF'u) diziye dahil eder.
- Ayrıca `fgets()` okunacak en fazla karakter sayısını belirtmeye izin verir, `gets()` ise yeni satır ya da EOF görene kadar sınırsız okur.

> **Ders sonrası not:** Slayttaki prototip eksik yazılmış; standart prototip `int fputs(const char *s, FILE *stream);` biçimindedir, yani ikinci parametre bir `FILE *` işaretçisidir.

> **Ek bilgi (derste anlatılmadı):** `gets()` okunacak karakter sayısını sınırlayamadığı için taşma açığı yaratır ve C11 standardından çıkarılmıştır; yerine `fgets(dizi, boyut, stdin)` kullanılır.

Hoca `puts`'un da dosya işaretçisi almadığını, konsolla çalıştığını ve dosya işlemlerinde mutlaka `fgets`/`fputs` kullanılması gerektiğini belirtti. Standart girdiyi bir dosyaya yönlendirebilen (örneğin UNIX tabanlı) bir ortamda `gets` ile de denenebileceğini söyledi.

### 11.4 Sonuçlar

**Metin modu:** Metin dosyası birebir kopyalandı ve sonda hiçbir ek karakter oluşmadı. Satır mantığıyla okumak, karakter karakter okumaktan daha iyi çalıştı. PDF kopyası açılamadı (dosya biçimi bozuk), Word dosyası da açılamadı ve kurtarılamadı.

**İkili mod:** Hoca, ikili modda açılan bir dosyanın `fgets`/`fputs` ile satır satır işlenip işlenemeyeceğini görmek için modları `"rb"`/`"wb"` yaptı. Metin dosyası yine sorunsuz kopyalandı, ek karakter yoktu. PDF kopyası bozuk demese de hiçbir içerik göstermedi; Word dosyası açılamadı ve onarılamadı.

Sonuç: özünde ikili olan dosyaları, metin modunda da ikili modda da açılsa, `fgets`/`fputs` ile işlemek doğru değildir. Hoca bunun nedeninin büyük olasılıkla `fgets`'in eklediği `'\0'` karakteri olduğunu söyledi.

> **Ders sonrası not:** Daha kesin neden şudur: ikili dosyalarda `0` değerli baytlar sık bulunur. `fgets` bu baytları da diziye okur, ama `fputs` diziyi ilk `'\0'` karakterine kadar yazar; o parçanın geri kalanı hedefe hiç yazılmaz. Kod derlenip içinde `0` baytları bulunan 3005 baytlık bir dosyayla denendi; kopya 2212 bayt çıktı. Aynı kod metin dosyasını birebir kopyaladı.

## 12. Uygulama 3: Blok Blok Kopyalama

### 12.1 Blok boyutu ve performans

Okunan donanımın ve işletim sisteminin hangi blok boyutuyla çalıştığı biliniyorsa ve işlemler tamamen aynı boyutta bloklarla yapılırsa en iyi performans alınır. Ancak kullanılan işletim sistemi sürümünün blok erişimde kaç baytlık bloklar kullandığını bulmak kolay bir iş değildir. En azından okuma ve yazma için kendi belleğinden bir blok tampon ayırıp onu kullanmak daha başarılı çalışan bir kod sağlayabilir.

### 12.2 fread ve fwrite

Blok modunda girdi/çıktı için `fread` ve `fwrite` kullanılır. `fread` parametreleri:

- Birinci parametre: okunan içeriğin belleğe yerleştirileceği alanı gösteren işaretçi.
- İkinci parametre: bir bloğun (bir elemanın) kaç bayt olduğu.
- Üçüncü parametre: bu bloklardan kaç tane okunmak istendiği.
- Dördüncü parametre: hangi dosya işaretçisinden okunacağı.

`fwrite` de tamamen aynı parametreleri aynı sırayla alır.

Dosyada kaç kayıt olduğu biliniyorsa, örneğin dosyanın başına ilk içerik olarak 4 baytlık bir tam sayıyla kayıt sayısı yazılmışsa, kayıtların hepsi eleman sayısı parametresi verilerek bir seferde okunabilir. Ama hem blok performansını kazanmak hem de daha sade ve güvenli bir kod yazmak için dosya sonuna gelene kadar bir blok okuyup bir blok yazmak en sağlam yoldur.

`fread`'in önemli bir ayrıntısı dönüş değeridir. `size_t` türünden bir değer döndürür: tam olarak kaç eleman okuyabildiğini. Seçilen blok boyutu, dosyanın bayt sayısını tam bölmeyebilir. Dosya sonuna gelinmediyse dönen değer üçüncü parametreyle aynıdır; aksi hâlde üçüncü argümandan küçük olur. Slayttaki maddeler (ekrandan, 01:40:00):

- `fread()` gerçekten okunan eleman sayısını döndürür; bir hata olmadıkça ya da EOF durumuyla karşılaşılmadıkça bu, üçüncü argümanla aynı olmalıdır.
- `fwrite()`, `fread()`'in aynasıdır; aynı argümanları alır, ama akıştan diziye eleman okumak yerine diziden akışa eleman yazar.
- `fread()` ve `fwrite()` içindeki blok boyutları, yapılan aygıt girdi/çıktı işlemi sayısını etkilemez. Örneğin tampon boyutu 1024 bayt olabilir. Okuma işleminde belirtilen blok boyutu yalnız 512 bayt ise işletim sistemi yine diskten 1024 bayt getirip bellekte saklar. Ama `fread()`'e yalnız ilk 512 bayt verilir. Bir sonraki `fread()` çağrısında işletim sistemi kalan 512 baytı başka bir disk erişimi yapmak yerine bellekten getirir.

Dosya sistemleri de belirli blok boyutu kadar okur. İşletim sistemi gereğinden fazla bayt okumuş olsa bile programa dosyada olmayan baytları vermez; artan kısmı kendisi yönetir ve EOF tam olarak doğru yerde algılanır. Kullanılan blok boyutunun diskin ya da işletim sisteminin blok boyutuyla denk gelip gelmemesi doğruluk açısından sorun yaratmaz.

Döngü kurulurken `fread`'in döndürdüğü okunan eleman sayısı bir değişkene kaydedilir ve bu değişken blok boyutuna eşit olduğu sürece okumaya devam edilir. Dosya sonuna gelince yapılan son okumada bu sayı blok boyutundan küçük olur ve döngüden çıkılır. Bu durumda döngüden sonra, bloğu tam doldurmayan ama anlamlı veri içeren son kısım da `fwrite` ile çıktı akışına yazılmalıdır.

> **Hocanın vurgusu:** Döngüden sonraki son `fwrite` satırını unutmayın. Hoca bunu küçük bir kaptan büyük bir kaba bardak bardak su aktarmaya benzetti: son bardak yarısına ya da üçte birine kadar dolmuş olsa da boşa atılmaz, aktarılması gereken yere aktarılır.

### 12.3 Kod

Bu sürümde `copyfile` tamamen değişti, `main` aynı kaldı. Başta yine `FAIL` ve `SUCCESS` kodları, ek olarak bir `BLOCKSIZE` sabiti vardır. Veri türü her yerde `char` yazmak yerine `DATA` adıyla tanımlandı (ekrandan, 01:45:00):

```c
typedef char DATA;

int copyfile(char * infile, char * outfile){
  FILE *fp1, *fp2; int num_read; char block[BLOCKSIZE];
  if ((fp1 = fopen( infile, "rb" )) == NULL){
    printf( "Error opening file %s for input.\n", infile ); return FAIL;
  }
  if ((fp2 = fopen( outfile, "wb" )) == NULL){
    printf( "Error opening file %s for output.\n", outfile );
    fclose(fp1); return FAIL;
  }
  while ((num_read = fread( block, sizeof(DATA), BLOCKSIZE, fp1 )) == BLOCKSIZE)
    fwrite( block, sizeof(DATA), num_read, fp2 );
  fwrite( block, sizeof(DATA), num_read, fp2 ); //notice this line!
  fclose(fp1); fclose(fp2);
  if (ferror(fp1)) { printf( "Error reading file %s\n", infile ); return FAIL; }
  return SUCCESS;
} //the main method will be the same as the previous example
```

<!-- BELİRSİZ: Dosyanın başındaki #include ve #define satırları karelerde görünmüyor; BLOCKSIZE sabitinin değeri doğrulanamadı. -->

`typedef char DATA;` satırının amacı şudur: ileride karakter dışında bir şey, örneğin `typedef struct {...} DATA;` biçiminde tanımlanmış kendi kayıtlarımız okunacaksa yalnız bu tanım değiştirilir; kodun geri kalanında düzenleme yapmak gerekmez. Dosya açma mantığı öncekilerle aynıdır: biri okuma, biri yazma için, bu kez ikili modda açılır. Metin dosyalarını blok blok okumanın pek anlamı yoktur; asıl odak ikili moddur, ama metin modunun nasıl davrandığı da denendi. En son kalan kısım yazıldıktan sonra dosyalar kapatılır, okuma hatası olduysa bir hata mesajı verilir.

> **Ders sonrası not:** Ekrandaki kodda `ferror(fp1)` çağrısı `fclose(fp1)`'den sonra yapılıyor. Kapatılmış bir akış üzerinde `ferror` çağırmak tanımsız davranıştır; hata kontrolü `fclose`'dan önce yapılmalıdır. Kod bu düzeltmeyle, `#include <stdio.h>`, `FAIL`/`SUCCESS` tanımları ve `BLOCKSIZE` 512 alınarak önceki `main` ile birlikte `gcc -Wall` ile derlendi ve denendi; hem metin dosyasını hem 3005 baytlık ikili dosyayı birebir kopyaladı.

### 12.4 Sonuçlar

**İkili mod:** Metin dosyası düzgün kopyalandı, sona fazladan karakter eklenmedi. PDF de sorunsuz kopyalandı: başında eksik yoktu, sonunda fazladan ya da garip bir karakter yoktu. Word dosyasının kopyası ise açılamadı ve kurtarılamadı; hoca ikili modda olmasına rağmen bunun olmasını ilginç buldu.

> **Ders sonrası not:** İkili modda blok kopyalama dosyayı bayt bayt aynen çıkarmalıdır; yukarıdaki denemede de öyle oldu. Word dosyasının açılamaması büyük olasılıkla kopyalama kodundan değil, derste kullanılan ortamdan (örneğin Word'ün o dosya adıyla önceki bozuk kopyayı hâlâ tutması ya da eski sürümü) kaynaklanıyordu; kayıttan doğrulanamadı.

**Metin modu:** `b` harfleri silinip tekrar denendi. Metin dosyası açıldı ve fazladan bir şey eklenmedi. PDF ve Word dosyaları kopyalanamadı. Hoca bunu beklediğini söyledi: blok erişim metin modu için değil ikili mod için uygundur.

## 13. Deneylerin Toplu Sonucu

Derste yapılan denemelerin sonuçları (hocanın ekranda gördüğü ve söylediği biçimiyle):

| Yöntem | Mod | Metin dosyası | PDF | Word (docx) |
|---|---|---|---|---|
| `getc`/`putc` | ikili | sonda `ÿ` | düzgün | açılamadı (kurtarılabildi) |
| `getc`/`putc` | metin | sonda `ÿ` | bozuk | bozuk |
| `fgetc`/`fputc` | metin | sonda `ÿ` | bozuk | bozuk |
| `fgetc`/`fputc` | ikili | sonda `ÿ` | düzgün | açılamadı |
| `fgets`/`fputs` | metin | düzgün | bozuk | bozuk |
| `fgets`/`fputs` | ikili | düzgün | içerik yok | bozuk |
| `fread`/`fwrite` | ikili | düzgün | düzgün | açılamadı |
| `fread`/`fwrite` | metin | düzgün | bozuk | bozuk |

Hocanın toparlaması şuydu: özünde metin olan dosyalar hangi modda açılırsa açılsın genelde rahatça kopyalanabildi; tek sorun karakter karakter yazmada metin dosyasının sonuna bir karakter eklenmesiydi. İkili biçimdeki dosyalara ise dizgi (satır) mantığıyla değil, ikili modda erişmek gerekir.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:33:11): Mevcut bir dosyanın önceki içeriğinin başına yeni veri yazmak istiyorsak ne yapmalıyız?

> **Çözüm:** Aynı dosyaya aynı anda birden fazla dosya işaretçisi açılmaz. Dosya okuma modunda açılıp içeriği `w` ile açılan başka bir dosyaya kopyalanır, iki dosya da kapatılır. Ardından hedef dosya `w` ile açılıp önce yeni veri, sonra kopyadaki eski içerik yazılır. (Adımların ayrıntısı hocanın anlatımından derlendi.)

**Soru 2** (derste sözlü, 00:34:38): İkili mod harfi `b`, `+` işaretinin sağına yazılabilir mi?

> **Çözüm:** Hocaya göre gerçeklemeye bağlıdır ve en yaygın kullanım `+`'yı en sağa koymaktır (`"rb+"`). C standardına göre `"r+b"` yazımı da geçerlidir ve aynı anlamdadır (büyük olasılıkla bütün standart uyumlu derleyicilerde).

**Soru 3** (derste sözlü, 01:02:47): Karakter karakter kopyalama programı (`while (!feof(fp1)) putc(getc(fp1), fp2);`) metin dosyasının sonuna neden `ÿ` karakteri ekliyor ve bunu önlemek için ne yapılmalı?

> **Çözüm (derste verilmedi):** `feof` ancak bir okuma dosya sonunu geçmeye çalışıp başarısız olduktan sonra doğru döner. Son bayttan sonra döngü bir kez daha çalışır, `getc` `EOF` (-1) döndürür ve `putc` bunu `0xFF` olarak yazar; bu bayt Windows'un Latin kod sayfasında `ÿ` görünür. Çözüm: `int c; while ((c = getc(fp1)) != EOF) putc(c, fp2);`. İki sürüm de `gcc -Wall` ile derlenip denendi: ilki 20 baytlık dosyayı 21 bayt (son bayt `0xFF`) kopyaladı, ikincisi birebir kopyaladı.

**Soru 4** (derste sözlü, 01:28:55): İkili modda açılan bir dosya `fgets`/`fputs` ile satır satır doğru biçimde kopyalanabilir mi?

> **Çözüm:** Derste metin dosyası kopyalanabildi, PDF ve Word dosyaları kopyalanamadı. İkili dosyalardaki `0` baytları `fputs` tarafından dizgi sonu sayıldığı için verinin bir kısmı yazılmaz; bu yüzden ikili dosyalar satır fonksiyonlarıyla kopyalanmamalıdır.

**Soru 5** (derste sözlü, 01:32:25): `fgets` okuduğu diziyi zaten döndürüyorsa diziyi neden parametre olarak da veriyoruz?

> **Çözüm:** Hocanın görüşüne göre parametre olarak verilen dizi daha sağlam çalışır. `fgets` çağıranın ayırdığı belleğe yazar; dönüş değeri yalnız başarıyı (aynı dizinin adresi) ya da başarısızlığı (`NULL`) bildirir. Bu yüzden dönüş değeri, döngüde dosya sonu kontrolü için kullanılır.

## Dersin Toparlaması

Bu derste C'de dosya işlemlerinin temeli kuruldu. Bütün girdi/çıktının akışlar üzerinden yapıldığı, akışlara `FILE *` türünden dosya işaretçisiyle erişildiği ve dosya konum göstergesinin bunlardan ayrı bir kavram olduğu görüldü. `fopen` ile `r`, `w`, `a`, `r+`, `w+`, `a+` modları ve ikili sürümleri, okuma ile yazma arasında geçerken `fseek`/`rewind`/`fflush` kuralı, tampon belleğin varlık nedeni ve programdan çıkmadan `fclose` ile `free` yapmanın önemi işlendi.

Uygulama bölümünde tek bir kopyalama senaryosu üç yöntemle (karakter, satır, blok) ve iki modla (metin, ikili) metin, PDF ve Word dosyaları üzerinde denendi. Metin dosyaları genelde her yöntemle kopyalanabildi; ikili dosyalar için ikili mod ve karakter ya da blok erişimi gerektiği görüldü. `feof` tabanlı döngünün sona fazladan bayt eklemesi ve `fread` döngüsünden sonra kalan kısmı yazma zorunluluğu dersin önemli ayrıntılarıydı. Hoca, makrolar ile fonksiyonlar arasındaki farkın dosyalar konusundan sonra ayrıca ele alınacağını söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
