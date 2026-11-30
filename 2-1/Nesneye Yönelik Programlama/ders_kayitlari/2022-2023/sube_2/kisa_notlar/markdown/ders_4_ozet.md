# Ders 4 Çalışma Özeti

## Genel Konular

- `Math` sınıfının statik metotları
  - `Math.random()`: `public static double` döndürür, değer $[0, 1)$ aralığındadır (0 dahil, 1 hariç). Başka bir aralık gerekiyorsa sonuç çarpılıp toplanarak ölçeklenir.
  - `abs`, `max`, `min` aşırı yüklenmiş (overloaded) metotlardır: aynı ad, farklı parametre türleri. Slayttaki `<primitive>` gösterimi hocanın kendi gösterimidir ve "aynı ilkel tür hem parametrede hem dönüşte olabilir" demektir; bir endüstri standardı değildir (ekrandan, 00:15:00).
  - `ceil` yukarı yuvarlar ($3.1 \to 4$), `floor` aşağı yuvarlar ($3.9 \to 3$), `round` olağan yuvarlama yapar ($3.5 \to 4$, $3.1 \to 3$).
  - `sqrt` karekök hesaplar. Negatif sayıda istisna oluşmaz, sonuç `NaN` (not a number) olur.
- `java.util.Random` sınıfı (ekrandan, 00:20:00)
  - Bilgisayarlar sözde rastgele (pseudo-random) sayı üreteçleri kullanır. `Math.random()` doğrudan kullanılırsa JRE bir `Random` nesnesi oluşturur ve JVM'in bütün ömrü boyunca onu kullanır.
  - `Random` nesnesinin statik olmayan metotları: `nextBoolean()`, `nextDouble()` ve `nextFloat()` ($[0.0, 1.0)$), `nextInt()`, `nextInt(int bound)` ($[0, bound)$), `nextLong()`.
  - Daha iyi rastgelelik için uygun bir tohum (seed) değeri kullanılabilir; ayrıntısı derste işlenmedi.
  - Örnek: sayılabilir bir şeyin adedi negatif olamayacağı için `nextInt()` sonucunun mutlak değeri alınır. 1 ile 10 arası bir sayı için `nextInt(10) + 1` kullanılır.
  - Ders sonrası not: Slaytta `nextInt()` için $(-2^{32}, 2^{32})$, `nextLong()` için $[0, 2^{48})$ yazıyor; hoca da `nextLong`'un 0'dan başladığını söyledi. Doğrusu: `nextInt()` bütün `int` değerlerini, yani $[-2^{31}, 2^{31}-1]$ aralığını üretir; `nextLong()` negatif değerler de döndürebilir (48 bitlik tohum kullandığı için büyük olasılıkla bütün `long` değerlerini üretemez). Hoca 1–10 aralığı için önce "üst sınır 9 verip 1 eklenir" dedi, sonra 10 verip 1 eklemeyi anlattı; doğrusu `nextInt(10) + 1`'dir.
- Konsoldan girdi alma: `Scanner` sınıfı
  - Yazdırma için `print`, `println` ve C'deki `printf` ile aynı biçimlendiricileri kullanan `printf` vardır.
  - Java bütün girdi/çıktı kaynaklarını (konsol, dosya, ağ bağlantısı, GUI bileşeni) aynı kütüphanelerle modeller; bu yüzden `System.in` doğrudan kullanılması zordur. JDK 5'ten beri `java.util.Scanner` bu işi kolaylaştırır.
  - Nesne `new Scanner(System.in)` ile oluşturulur; `nextLine()`, `nextInt()`, `nextFloat()`, `nextDouble()` gibi metotlarla girdi alınır; iş bitince `close()` çağrılır.
  - `close()` unutulursa Eclipse "resource leak" uyarısı verir.
- `+` işlecinin soldan sağa değerlendirilmesi
  - `"..." + age + 1` ifadesinde sol işlenen bir `String` olduğu için her `+` birleştirme yapar; yaş olarak örneğin 20 girilince "21" yerine "201" çıkar. Toplama önce yapılsın diye `(age + 1)` parantez içine alınır (ekrandan, 00:35:00 ve 00:40:00).
- `nextInt()` ardından `nextLine()` sorunu
  - Önce ilkel bir değer (`nextInt`), sonra `nextLine` ile metin okunursa metin boş string olarak gelir, kullanıcıya yazma fırsatı verilmez.
  - Çözüm: araya, sonucu hiçbir yere atanmayan fazladan bir `in.nextLine();` eklemek (ekrandan, 00:40:00).
- `Car` sınıfında plakanın kullanıcıdan alınması (ekrandan, 00:45:00 ve 00:50:00)
  - UML'de `main` her zaman statiktir, bu yüzden sınıf şemasında altı çizilmez; `main` dışındaki statik ve/veya `final` üyeler şemada açıkça gösterilmelidir.
  - Plaka doğrudan kurucu çağrısına verilir: `aCar = new Car( input.nextLine() );`. Kurucuya iki string gerekseydi her biri için ayrı istem yazdırılıp geçici değişkenlere alınırdı.
- Üye alana doğrudan erişim ve bilgi gizleme
  - `main`, `Car` sınıfının içindeyse `private` üye alana doğrudan erişebilir, çünkü sınıf kendi üyelerine erişebilir. Aynı kod başka bir sınıfa taşınınca derleme hatası verir; değişiklik ancak `setPlate` ile yapılabilir.
  - `setter` metodu plaka biçimine uymayan değerleri reddedebilir (örneğin düzenli ifadelerle); bu, ders kapsamında değildir.
- Metot parametreleri: "call-by-value-of-references" (ekrandan, 01:10:00)
  - İlkel parametreler değerle aktarılır (call-by-value): metot içindeki değişiklik metottan dönünce kalmaz.
  - Nesne parametrelerde nesnenin durumunu değiştiren işlemler kalıcıdır; yalnız parametreye yeni bir nesne atamak (kurucu çağırmak) ya da referansları takas etmek kalıcı olmaz.
  - Sarmalayıcılar (wrapper) ilkel olmasa da call-by-value gibi davranır.
  - Diziler ilkel olmayan tür gibi davranır: başka bir sınıftaki metotla dizinin ilk ve son elemanı takas edilince değişiklik kalıcı olur, çıktı `5 2 3 4 1` (ekrandan, 02:10:00).
  - Kullanımdan kalkmış (deprecated) metotlar ileriki JDK sürümlerinde kaldırılabilir; daha iyi yolları vardır ya da hata/güvenlik sorunları taşırlar.
- Denetim akışı yapıları (ekrandan, 01:25:00)
  - `if / else if / else`, `for`, `while`, `do-while`, `switch-case` C ile aynı söz dizimiyle Java'da da vardır; derste tekrar edilmedi.
- Nesneler arası ilişkiler
  - Nesneye yönelik bir program nesnelere mesaj göndererek (metot çağırarak) çalışır; bir nesnenin başka bir nesneye mesaj gönderebilmesi için aralarında bir ilişki olmalıdır.
  - Beş temel ilişki: association, dependency, aggregation, composition, inheritance. Associative class ayrı tutulmadı.
  - Kalıtım dışındakiler aslında nesneler arası ilişkilerdir; kalıtım sınıf düzeyinde bir ilişkidir.
- Association (sahiplik, ownership) (ekrandan, 01:30:00 ve 01:35:00)
  - Mesaj gönderebilen nesne, mesajın alıcısını üye alan olarak tutar. Örnek: müşteri ve siparişleri.
  - Gösterim: düz gövdeli, açık uçlu ok. Ok yönü kimin kime mesaj gönderebileceğini gösterir; iki uçta ok varsa iki yönlü ilişkidir.
  - Ok yoksa ya iki yönlü bağlantı vardır ya da yön henüz düşünülmemiştir.
  - Kardinalite: `*` sıfır ya da daha fazla, `1..*` bir ya da daha fazla, `1` yalnız bir, `1..11` 1 ile 11 arası (iki uç dahil).
- Gizli bilgi (hidden information) (ekrandan, 01:40:00)
  - `Customer 1 → * Order` şeması, `Customer` içinde `- orders[] : Order` üye alanı olan şemayla aynıdır.
- Dependency (bağımlılık) (ekrandan, 01:45:00)
  - Özü: bir metodun parametresi olmak ya da sahiplik olmadan geçici kullanım. Gösterim: kesik çizgili, açık uçlu ok.
  - Hem sahiplik hem bağımlılık varsa yalnız ağır olan, yani sahiplik gösterilir.
- Tek yönlü sahiplik örneği: `Person` ve `Car` (ekrandan, 01:50:00)
  - `Person`: `- name : String`, `- car : Car`, `+ Person(name : String)`, `getName`, `getCar`, `setCar`, `introduceSelf() : String`. İlişki `Person 1 owns → 0..1 Car`.
  - `0..1` olmasının nedeni kurucunun araba almamasıdır; araba sonradan `setCar` ile verilir.
  - `introduceSelf` artık konsola yazmak yerine `String` döndürür.
  - `MainProgram01` ile `Person` ve `Car` arasında bağımlılık vardır (kesik ok).
- Kodlama ve `null` denetimi (ekrandan, 02:20:00 ve 02:45:00)
  - Arabası olmayan kişide `car.getPlate()` çağrısı `NullPointerException` verir.
  - Çözüm: `if (car != null)` ile denetleyip plaka bilgisini yalnız araba varsa eklemek.
- UML sıralama şeması: `introduceSelf` (ekrandan, 02:35:00 ve 02:45:00)
  - Nesne kutusu `:Person` (belirli değil, herhangi bir nesne) ve `car : Car` biçiminde yazılır, altı çizilir.
  - `getName()` aynı nesneye kendi kendine mesaj olarak, `getPlate()` `car : Car` nesnesine mesaj olarak çizilir; `plate` ve `info` dönüş okları kesik çizgilidir.
  - Koşullu çağrı köşeli parantezle gösterilir: `[car != null] getPlate()` ya da kısaca `[notNull]`.

## Hocanın Özellikle Vurguladığı Kısımlar

- `Scanner` nesnesinin `close()` metodu her durumda çağrılmalı.
- `"..." + age + 1` ifadesinde toplama için parantez gereklidir; aksi halde birleştirme yapılır.
- İlkel değerden sonra `nextLine` okunacaksa araya fazladan bir `nextLine()` konmalı.
- UML şemalarında ok uçları her zaman çizilmeli; ok yönü ilişkinin yönünü gösterir.
- İlişkiler sınıf şemasında çizilse de nesneler cinsinden düşünülmeli.
- Şemadaki gizli bilgi fark edilmeli: `1 → *` sahiplik, sahip sınıfta bir dizi üye alan ve ona eleman ekleyen/çıkaran metotlar demektir.
- Kurucu imzası ile kardinalite birbirine bağlıdır: yalnız `Person(String, Car)` kurucusu olsaydı ilişki `1` olurdu; `Person(String)` varken `0..1` kalır.
- Sıralama şemasında metot çağrıları arasında dikey boşluk bırakılmalı; bir çağrı onu çağıran mesajın üstünden başlayamaz, çünkü dikey eksen zamandır.
- Koşullu çağrının koşulu köşeli parantezle mutlaka yazılmalı.

## Kısa Tekrar Notları

- `Math.random()` $[0,1)$; `ceil`, `floor`, `round`, `sqrt` (negatifte `NaN`).
- `Random`: `nextInt(bound)` $[0, bound)$; 1–10 için `nextInt(10) + 1`.
- `Scanner in = new Scanner(System.in); ... in.close();`
- `"x" + a + 1` birleştirir, `"x" + (a + 1)` toplar.
- `nextInt()` sonrası `nextLine()` boş gelir: araya fazladan `nextLine()`.
- İlkel: değerle; nesne: durum değişikliği kalıcı, yeniden atama/takas kalıcı değil; wrapper: değerle gibi; dizi: nesne gibi.
- İlişkiler: association (düz çizgi, açık ok, sahiplik), dependency (kesik çizgi, açık ok, parametre ya da geçici kullanım).
- Sahiplik bağımlılığı geçersiz kılar (ownership overrides dependency).
- `0..1` kardinalite: kurucuda o tür parametre yok, `setter` var.
- `null` denetimi: `if (car != null)`.
- Sıralama şemasında koşul: `[car != null] getPlate()`.

## Detaylı Açıklamalar

- **Konsol girdisi ve `+` işleci.** `ConsoleIOv1` programında önce ad (`nextLine`), sonra yaş (`nextInt`) okunur ve `"Hello, " + name + ". Next year, you'll be " + (age + 1) + "."` yazdırılır. Parantez kaldırılınca `+` işleçleri soldan sağa değerlendirilir. İlk `+` solunda string gördüğü için birleştirme yapar, sonuç da string olur; sonraki her `+` de solunda string gördüğü için yaş ve 1 sırayla metne eklenir. Böylece örneğin 20 yaş için "201" çıkar. Türkçe karakter ve boşluk içeren adlar `nextLine` ile sorunsuz okunur; hoca bunun C'de sorun çıkardığını hatırlattı.
- **`nextInt` sonrası `nextLine`.** `ConsoleIOv2`'de soruların sırası değiştirilip önce yaş, sonra ad sorulunca ad boş string gelir; `null` ya da istisna oluşmaz. Hoca bunu JDK 5'ten beri düzeltilmeyen bir hata olarak anlattı: sınıf eski bir kütüphaneye dayandığı için düzeltilmemiş, ticari uygulamalar komut satırından girdi almadığı için de üzerinde durulmamış. Çözüm sonucu atanmayan fazladan bir `in.nextLine();` satırıdır.
  - Ders sonrası not: Hoca bu davranışı bir hata (bug) olarak anlattı. Büyük olasılıkla daha doğru açıklama şudur: `nextInt()` yalnız sayıyı okur, Enter tuşunun bıraktığı satır sonu karakterini girdi akışında bırakır; ardından gelen `nextLine()` bu boş satırı okuyup hemen döner. Bu, belgelenmiş bir davranıştır; çözüm yine fazladan bir `nextLine()` çağrısıdır.
- **Parametre aktarımı.** C'de iki ayrı mekanizma vardı: normal parametre ile call-by-value, işaretçi ile call-by-reference. Java ikisinin karışımıdır. İlkel parametrede metot içinde yapılan değişiklik metot bitince kaybolur. Nesne parametrede nesnenin durumunu değiştiren komutlar kalıcıdır; yalnız parametrenin gösterdiği adresi değiştiren işlemler (yeni nesne atamak, referans takası) kalıcı olmaz. `MethodParametersTest1` örneğinde ilkel artırma (3 → 3), sarmalayıcı artırma (5 → 5), ilkel takas ve sarmalayıcı takas denemelerinin hepsinde "Before" ve "After" değerleri aynı kaldı (ekrandan, 01:20:00). Değerler sınıfın üye alanlarında tutulup takas edildiğinde takas gerçekten gerçekleşti.
- **Dizi parametresi.** `{1, 2, 3, 4, 5}` dizisi başka bir sınıftaki metoda verilip `0` ve `length - 1` indisli elemanlar takas edildiğinde sonuç `5 2 3 4 1` olur; dizi nesne gibi davranır.
- **Association ve kardinalite.** Hoca sahipliği bir ders ile öğrencileri arasındaki ilişkiyle örnekledi: bir ders en az 10, en fazla 100 öğrenciyle açılabiliyorsa ilişkinin öğrenci tarafına `10..100` yazılır. `Customer 1 → * Order` şemasında müşteri sınıfında `Order` türünden bir dizi bulunmalı; ileride liste ve tablo gibi yapılar da kullanılacak.
- **Bağımlılık.** `A` sınıfında `B` türünden üye alan yokken `A`'nın bir metodu `B` türünden parametre alıyorsa ya da metot gövdesinde geçici bir `B` nesnesi oluşturuluyorsa `A`'dan `B`'ye kesik çizgili açık ok çizilir. `B` türünden bir üye alan da varsa çizgi düz olur.
- **`Person`–`Car` kodu.** `Person` sınıfı Eclipse'in "Generate Constructor using Fields" ve "Generate Getters and Setters" özellikleriyle oluşturuldu; otomatik eklenen `super()` çağrısı kalıtımla ilgili olduğu için silindi. `introduceSelf` önce bir `info` stringi kurar, `car != null` ise plakayı ekler ve `info`'yu döndürür. Döndürülen string konsola yazılabilir, dosyaya kaydedilebilir.
- **Sıralama şeması.** Violet UML'de bir mesaj okunun bir nesneden başlaması gerektiği için soldaki geçici bir nesneden `introduceSelf()` çağrısı çizildi; elle çizerken bu geçici nesne çizilmez. `getName()` çağrısı aynı nesnede iç içe bir etkinlik çubuğu oluşturur. `getPlate()` basit bir getter olduğu için içinde başka çağrı yoktur. Bir etkinlik çubuğunun bitişi metodun bitişidir; kendi kendine çağrıdan sonra ayrıca kesik dönüş oku çizilmez.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
