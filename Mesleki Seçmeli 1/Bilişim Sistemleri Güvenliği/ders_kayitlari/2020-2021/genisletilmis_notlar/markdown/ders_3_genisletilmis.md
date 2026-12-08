# Ders 3 Genişletilmiş Notu: Kontrol Akışını Ele Geçirme Saldırılarına Karşı Savunmalar

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Geçen Haftanın Özeti: Kontrol Ele Geçirme Saldırıları
- 2. Asıl Hata: Veri ile Kontrolün Karıştırılması
- 3. Saldırıları Önlemenin Yolları
- 4. Platform Savunması: Belleği Çalıştırılamaz Yapmak (DEP)
- 5. Return Oriented Programming (ROP)
- 6. Platform Savunması: ASLR
- 7. Platform Savunması: kBouncer
- 8. Çalıştırılabilir Dosyayı Güçlendirmek: StackGuard ve Kanarya
- 9. ProPolice ve Visual Studio /GS
- 10. Exception Handler Saldırısı: SAFESEH ve SEHOP
- 11. Daha Kötüsü: Kanaryanın Bayt Bayt Çıkarılması
- 12. Libsafe ve Shadow Stack
- 13. Control Flow Integrity (CFI)
- Örnek Sorular
- Dersin Toparlaması

## 1. Geçen Haftanın Özeti: Kontrol Ele Geçirme Saldırıları

Önceki derste kontrolü ele geçirme (control hijacking) saldırıları en temel hâlinden başlayarak incelenmişti. Bu dersin konusu bu saldırılara karşı hangi savunmaların uygulanabileceğidir. Hoca önce geçen haftayı kısaca hatırlattı (ekrandan, 00:05:00):

- **Stack smashing:** Dönüş adresinin ya da bir fonksiyon işaretçisinin üzerine yazılması. "Smash" ezmek demektir; ezilen şey dönüş adresidir. Dönüş adresi değiştirilirken çalıştırılacak kod parçası da aynı girdiyle gönderilir.
- **Heap spraying:** Nesne yönelimli ortamda bütün nesnelerin ve veri yapılarının tutulduğu heap'e çok uzun bir NOP kızağı ve arkasına saldırı kodu (genel adıyla shell kod) püskürtülerek heap taşmasının güvenilir biçimde sömürülmesi.
- **Use after free:** Saldırganın serbest bırakılmış bir kontrol yapısına yazması ve kurban programın bu yapıyı kullanması. Internet Explorer 11 örneğinde bu görülmüştü.
- **Integer overflow** ve **format string zafiyetleri.**

Bu saldırıların bir kısmı yalnız sunucu tarafında değil, istemci tarafında da geçerlidir. Türü ne olursa olsun hepsi kontrolü ele geçirir. Hoca, tedbir üretmeden önce saldırının nasıl yapıldığını bilmenin yetmediğini, neden oluştuğunu da anlamak gerektiğini söyledi. Amaç, sistem ya da uygulama tasarlarken bu hatalara baştan düşmemek ve daha dayanıklı sistemler kurmaktır.

## 2. Asıl Hata: Veri ile Kontrolün Karıştırılması

Slaytın başlığı hatayı tek cümleyle söyler: "The mistake: mixing data and control" (ekrandan, 00:10:00). Bir verinin kullanılabilmesi için anlamlandırılması gerekir. İki sistem etkileştiğinde (bir fonksiyon çağrısında argüman gönderip sonuç almak ya da bir web tarayıcısıyla sunucunun haberleşmesi gibi) gidip gelen verinin ne olduğunu ve alan tarafın onu nasıl değerlendireceğini anlatan bilgi de paylaşılmalıdır. Buna kontrol bilgisi denir.

### 2.1 In-band ve out-of-band kontrol

Kontrol bilgisini paylaşmanın iki yolu vardır:

- **In-band kontrol:** Verinin nasıl değerlendirileceği, ne anlama geldiği ve nasıl bir cevap beklendiği gibi kontrol bilgisi veriyle aynı kanaldan gönderilir.
- **Out-of-band kontrol:** Kontrol bilgisi ayrı bir kanaldan gönderilir.

In-band çoğu zaman işe gelir, çünkü haberleşmeyi sağlayan kanal zaten vardır ve kontrol için de kullanılabilir. Ama aşağıdaki örnekte görüleceği gibi bu, çok ciddi sorunlara yol açabilir. Out-of-band yaklaşım veriyi ve kontrolü ayırdığı için bu tür sorunların çıkma olasılığı daha düşüktür.

### 2.2 Captain Crunch düdüğü

Slayttaki sarı düdüğün adı Captain Crunch'tır (ekrandan, 00:10:00). ABD'de uzun yıllar hem şehir içi hem eyaletler arası telefon görüşmeleri tek bir şirket, AT&T, üzerinden yapılıyordu. Yerel görüşmeler ücretsizdi, şehirlerarası ya da eyaletlerarası görüşme ise ücretliydi. Yerel dışı bir numara çevrildiğinde karşı santralle bağlantı kuruluyor, ama ankesörlü telefona para ya da jeton atılıp ödeme bilgisi karşıya ulaşana kadar gerçek görüşme başlatılmıyordu.

Ödeme bilgisi, insan kulağının duymadığı özel bir frekanstaki sesle iletiliyordu. Karşı santral bu sinyali duyunca öbür uçta ödeme yapıldığını anlayıp görüşmeyi başlatıyordu. Dikkat edilmesi gereken nokta şudur: Bizim konuştuğumuz ses ile santralin ödemeyi anladığı sinyal aynı hattan, aynı kanaldan gidiyordu; yani in-band sinyalleme yapılıyordu. Birisi bu frekansı tespit etti ve bu düdük üflendiğinde tam o frekansta, duyulmayan bir ses üretiyordu. Numara aranıyor, santral ödemeyi beklerken ahizeye düdük üfleniyor, santral de ödeme yapıldı sanıyordu. Normalde bu bilgi para atılınca yerel santral tarafından üretilmeliydi; ama hat kullanıcıya da açık olduğu için yapay olarak üretilebiliyordu.

Hoca bu olayın buffer overflow ile benzerliğinin "inanılmaz yüksek" olduğunu vurguladı. Saldırının tarihi 1971'dir (ekrandan, 00:15:00: "1971: AT&T learns never to mix control and data"). İlk buffer overflow saldırısı ise 1980'lerin başındadır; arada yalnızca 10-11 yıl vardır. AT&T kontrol bilgisini başka bir yoldan göndermeyi bulup bu saldırıyı engelledi. Ancak buffer overflow'da, zamanında alınmış ve bugün artık değiştirilemeyen tasarım kararları yüzünden bu saldırıları tamamen ortadan kaldırmak mümkün değildir.

> **Hocanın vurgusu:** Tasarım yaparken in-band ve out-of-band kontrole çok dikkat edin. Gerekmedikçe veri ile kontrolü birbirine karıştırmayın; karıştırmak zorundaysanız karşı tedbirleri düzgün alın.

### 2.3 Bellekte veri ve kontrol akışının karışması

Aynı sorun stack frame'de de vardır (ekrandan, 00:20:00):

```text
| local variables | SFP | ret addr | arguments |
|<------------------ stack frame ------------------>|
        veri (taşan tampon) dönüş adresinin üzerine yazar
```

Dönüş adresi kullanıcı olarak beni ilgilendirmez; işlemcinin geri dönmek için kullandığı bir kontrol bilgisidir. Oysa argümanlara ve yerel değişkenlere erişmem gerekir, çünkü fonksiyona aktarılan değerleri kullanırım ve ara değerleri yerel değişkenlerde tutarım. Demek ki yerel değişken ve argüman kullanıcıya ait veridir, dönüş adresi kontrol kısmıdır. Bunlar yan yana durduğunda kullanıcıya açık kısım kontrol verisini değiştirebilir ve buffer overflow gerçekleşir.

Slaytta ayrıca, veri ile kodun karışmasının yaygın bir web zafiyeti olan XSS'in (cross-site scripting) de nedeni olduğu yazıyordu. Internet Explorer 11 saldırısında da durum aynıydı: use after free ile boşa çıkarılan vtable'ın yerine JavaScript ile aktarılan değişken denk düşürülüyor, oraya vtable biçimine uygun adresler konuyordu. Sistem vtable'ın boşa çıkarıldığını fark etmediği için olması gereken adres yerine saldırganın adresini kullanıyordu. Web tarafında kaynak kod gelir, yerelde çevrilerek çalışır hâle getirilir; bir kısmı değişken, bir kısmı koddur. Hoca, 1971'deki hatanın 1980'lerde başka biçimde ve yıllar sonra web betiklerinin tasarımında yeniden yapıldığını, insan doğası gereği kolaya kaçıldığı için bazı derslerin bir türlü alınamadığını söyledi.

### 2.4 Harvard mimarisi çözüm olur mu?

**Soru:** Von Neumann yerine Harvard mimarisi kullanılırsa bu sorun çözülür mü?
**Cevap:** Hayır. Komutların ayrı bir yerden getirilmesi işi çözmez, çünkü dönüş adresi yine ortak alanda (stack'te) tutulur. Hoca, Harvard yapısında gerçeklenmiş olan ARM işlemcilerinin de bu saldırıya açık olduğunu söyledi.

Asıl yapılması gereken, en basit kontrol verisi olan dönüş adresinin kullanıcının müdahale edebileceği bir alanda tutulmamasıydı. Örneğin iki stack işaretçisi olabilirdi: biri yalnız argümanlara ve yerel değişkenlere erişmek için, öbürü dönüş adresi için. Ancak bunun donanım yükü çok fazladır; maliyet ve tümleşik devrenin kaplayacağı fiziksel alan yüzünden o dönemde bu yol seçilmedi ve tek stack işaretçisiyle ilerlendi. Bugün doğrudan iki stack işaretçisi yoktur ama shadow stack mantığı vardır (Bölüm 12). Shadow stack, mevcut stack işaretçisini gölgeler; onun sürekli kullanılan bir kopyası gibi düşünülmemelidir.

### 2.5 Saldırı modeli ve "regression"

Saldırı modelinde saldırganın belleğin her adresini okuyup yazabileceğini kabul etmek zorundayız. Teorik ve pratik olarak ispatlanmadıkça "bu bölgeye saldırgan erişemez" demek gerçekçi değildir: bugün erişemiyor olabilir ama yarın bir yöntem bulunabilir ya da ileride gelen bir teknolojik değişiklik saldırgana bu imkânı verebilir. Hoca, çok işe yarayan bir yöntemin başka bir sorunun çaresi olarak kullanılmasının saldırganların "ekmeğine yağ ve bal sürdüğü" bir örneği ileride vereceğini söyledi.

Buna **regression** denir: Yalnızca iyi şeyleri bir araya getirerek daha iyisini üretmeye çalışırken, ortaya çıkan şey mevcut durumdan daha kötü, geriye gitmiş (regress etmiş) bir durum olabilir. İleriye (progress) değil, geriye gidilmiştir. Bu yüzden her şeyin en iyisini bir arada kullanmak her zaman çözüm değildir.

## 3. Saldırıları Önlemenin Yolları

Kontrol ele geçirme saldırılarını önlemenin üç yolu vardır (ekrandan, 00:25:00):

1. **Hataları düzeltmek (fix bugs)**
   - *Yazılımı denetlemek (audit):* Var olan hataları düzeltmek için önce onları bulmak gerekir. Kodlar 100-200 satır değil, milyonlarca satır olabilir; bu insan gücüyle yapılamaz. Bu yüzden Coverity, Infer gibi açık kaynak ya da ticari otomatik araçlar kullanılır. Bunların nasıl analiz yaptığı ileride görülecektir.
   - *Type-safe bir dilde yeniden yazmak:* Java, Go, Rust gibi. Ama mevcut (legacy) kod için zordur.
2. **Platform savunmaları:** Kodun çalıştığı ortam, yani işlemci, donanım, işletim sistemi ve donanımı kullanan yazılım düzeyinde savunma mekanizmaları kurmak.
3. **Çalıştırılabilir dosyayı güçlendirmek:** Uygulamanın içine, çalışma zamanında devreye girip overflow açıklarının kullanıldığı durumları fark edecek kod yerleştirmek. Bu yöntem, bazı özel durumlar dışında, kaynak kodun elde olmasını ve yeniden derlenmesini gerektirir. Platform savunmasında yeniden derleme gerekebilir de gerekmeyebilir de.

### 3.1 Type-safe dil ne demektir?

C'de boolean tanımı çok basittir: değer sıfırsa false, sıfır değilse true'dur. Değer karakter, integer, float ya da double olabilir; negatif ya da pozitif fark etmez. Bu şartlarda C'de gerçek bir bool tipinden söz edilemez. Java'da ise `boolean` diye bir tip vardır; bu tipteki değişkene 0, 1, 7 ya da 10.8 atanamaz. Yalnız `true`, `false` ya da sonucu true/false olan bir mantıksal işlem (küçük mü, büyük mü, eşit mi) atanabilir. Böyle bir dil type-safe sayılır; Java, Go ve Rust böyledir.

Ancak burada da bir sorun vardır: Java'nın, Go'nun ve Rust'ın çalışma ortamları C/C++ üzerine kuruludur ve günümüzde kullanılan işletim sistemlerinin neredeyse tamamının temelinde C ve C++ vardır. Dilin kendisi ve ürettiği kod sağlam olsa bile alttaki sistem kütüphanelerinin ve çalışma ortamının açıkları yüzünden sorun çıkabilir. Ayrıca mevcut kodu baştan yazmak zaman, emek ve kod olgunluğu açısından çok masraflıdır.

Hoca bu yüzden birinci yolun denetim kısmının, elimizdeki durumu ve neyle mücadele edeceğimizi görmek için yapılabileceğini; yeniden yazmanın ise ancak başka çarenin kalmadığı çok özel durumlarda uygulanabileceğini söyledi. Ders bundan sonra diğer iki yola odaklandı.

### 3.2 Savunmalar saldırıyı neye dönüştürür?

İkinci ya da üçüncü yol hangisi uygulanırsa uygulansın, saldırı sonucunda sistemin tamamen ele geçirilmesini (complete breach) engeller; ama bunu yaparken saldırıyı hizmet engellemeye (Denial of Service) dönüştürür. Tam ele geçirme hiçbir zaman tercih edilecek bir seçenek olmadığı için DoS'a razı olmak gerekir.

> **Hocanın vurgusu:** Zamanında alınmış, çok eskiye dayanan ve bir gecede değiştirilemeyecek tasarım kararları yüzünden, buffer overflow ve çevresindeki saldırılara karşı alınan tedbirlerin yüzde 99,9'u tam ele geçirmenin DoS'a dönüştürülmesiyle sonuçlanır.

## 4. Platform Savunması: Belleği Çalıştırılamaz Yapmak (DEP)

Saldırgan, karşı uygulamanın girdi kabul ettiği noktadan (attack vector) yalnız girdi değil, çalışacak kodu da gönderir. Bu kod stack'e yazılır ve orada çalışır.

> **Hocanın vurgusu:** Saldırı noktasına "attack vector" denir. Bu terimler artık gözü kapalı kullanılması gereken terimlerdir.

Intel'in assembly mantığında kod segmenti komutları, veri segmenti üzerinde işlem yapılacak veriyi, stack segmenti ise fonksiyona aktarılan argümanları ve yerel değişkenleri tutar; bir de ekstra segment vardır. Stack ya da veri segmentinden komut çalıştırmak uygun değildir; Intel'in belgeleri de bunu söyler. Ama bu saldırılar ortaya çıkıp çözüm gerekene kadar donanım düzeyinde böyle bir tedbir alınmamıştı.

Hoca burada Intel mimarisinin son kullanıcıya davranışı açısından açık olduğunu anlattı: komutlar, etkiledikleri bayraklar, başlangıç adresi, kesme vektörleri belgelidir. Bu yüzden AMD, Intel mimarisini birebir yansıtan bir işlemci ailesi geliştirebilmiştir ve Intel'de çalışan kod AMD'de, AMD'de çalışan kod Intel'de çalışabilir. Bugün tüm mobil cihazlarda ARM kullanılır ve büyük olasılıkla masaüstü, dizüstü ve sunucularda da yaygınlaşacaktır.

### 4.1 Sayfalar ve çalıştırılamaz biti

Bellek, daha kolay yönetilip sanallaştırılabilsin diye eşit parçalara bölünür; bu bölme hem donanımda fiziksel olarak hem yazılımda mantıksal olarak yapılır. Mantıksal parçalara **sayfa (page)** denir. Bir sayfa ya kod, ya veri içerir ya da stack olarak kullanılır. İşlemci üreticileri stack ya da veri olarak kullanılan sayfanın kod içermesini engelleyen bir donanım tedbiri aldı: kod içeren sayfa çalıştırılabilir (executable), diğerleri çalıştırılamaz (non-executable) olarak işaretlenir. Çalıştırılamaz bir sayfadan komut alınıp çalıştırılmak istenirse kesme oluşur ve çalıştırma yarıda kesilir. Bu sayede stack'e gönderilen saldırı kodu işletim sistemi tarafından değil, doğrudan işlemci tarafından durdurulur.

Slayttaki bilgiler (ekrandan, 00:35:00 ve 00:40:00):

- Amaç: stack ve heap'i çalıştırılamaz işaretleyerek saldırı kodunun çalışmasını engellemek.
- AMD64'te **NX**, Intel x86'da **XD** (2005), ARM'da **XN** biti. Hepsi aynı anlamdadır; ticari marka nedeniyle farklı adlar almıştır (non-executable, execution disabled, execution not permitted).
- Her sayfa tablosu girdisinde (Page Table Entry, PTE) bir öznitelik bitidir.
- Kullanım: Linux, OpenBSD; Windows'ta DEP (Data Execution Prevention), XP SP2'den (2004) beri.
- Visual Studio: `/NXCompat[:NO]`.
- Sınırlamalar: bazı uygulamalar çalıştırılabilir heap ister (JIT gibi); Return Oriented Programming ile kolayca atlatılır.

Microsoft bu özelliğin işletim sistemindeki karşılığına DEP adını verir: veri çalıştırılamaz, yalnız komut çalıştırılır.

**Soru:** Saldırgan bu biti değiştiremez mi?
**Cevap:** Biti değiştirmek için işletim sistemi düzeyinde yetki gerekir. İşletim sistemi ele geçirilirse değiştirilebilir; ama uzaktan bir kullanıcı olarak, ele geçirilen uygulama en yetkili kullanıcıyla çalışsa bile işletim sistemi düzeyinde olmadığı için bunu yapmak çok zordur. İmkânsız değildir ama işi çok zorlaştırır.

### 4.2 Derleyiciler ve NXCompat

İncelemeler, Microsoft'un derleyicilerinin de stack çalıştırılabilirmiş gibi, segment sınırlarını pek dikkate almadan kod ürettiğini gösterdi. Microsoft bu yüzden Visual Studio'ya bir anahtar ekledi: NX uyumluluğu "yes" ise stack yalnız stack olarak kullanılır; "no" ise derleyicinin ürettiği kod da stack'i çalıştırma için kullanabilir.

### 4.3 Sınırlamalar: JIT ve Lisp

- **Java'nın Just-in-Time derlemesi:** Çalışmakta olan bir sınıf, çalışma ortamı kesintiye uğratılmadan güncellenip devreye alınabilir. Bu, özellikle kurumsal uygulamalarda kesintisiz güncelleme için öngörülmüştür. Her şey dinamik olarak heap'te gerçekleştiği için bu derleme mantığı çalıştırılabilir heap ister.
- **Lisp:** Adı "List Processor"dan gelir; uzun yıllar Prolog ile birlikte yapay zekâda uzman sistemler geliştirmek için kullanıldı. Listeler üzerinde dinamik ve özyinelemeli işlemlerin çok farklı derinliklerde yapılmasını sağlar (derinlik öncelikli ve genişlik öncelikli arama gibi). Mühendislerin çoğunun kullandığı AutoCAD, şekilleri uç uca eklenen vektörlerle çizer ve bu vektörler liste oluşturur. AutoCAD'i geliştirenler, yapay zekâ yapmasalar da liste işleme yapacakları için temeli Lisp üzerine kurdular. Buradaki temel fonksiyonların çalışması için stack'te çalıştırmaya izin verilmesi gerekir.

Bu yüzden kısıtın uygulama bazında açılıp kapatılabilmesi gerekir. Windows'taki DEP ayarlarında iki seçenek vardır: "yalnız temel Windows programları ve servisleri için DEP'i aç" ve "seçtiklerim dışındaki tüm programlar ve servisler için DEP'i aç". İkincisinde AutoCAD ya da Java çalıştırılıyorsa bunlar listeye eklenip dışarıda bırakılabilir.

Hoca ayrıca Windows XP'de DEP'in, stack'te çalıştırma yaptığı için Windows Explorer'ın (Internet Explorer değil, Windows'un grafik kullanıcı arayüzü) çalışmasını durdurduğu bir ekranı gösterdi. Bu, tedbirin yalnız işletim sistemi düzeyinde alınmasının yetmediğini; uygulamaların ve çalışma ortamının da buna uyumlu hâle getirilmesi gerektiğini gösterir.

## 5. Return Oriented Programming (ROP)

DEP yönetilebilir sınırlamalara sahiptir, ama hocanın deyişiyle "daha felaket bir şey" vardır: Return Oriented Programming. Adı fonksiyonel ya da nesne yönelimli programlama gibi programlama yaklaşımlarıyla hiç ilgili değildir; tamamen siber güvenliğe özgü bir terimdir. Anlamı, stack'te kod çalıştırmadan, dönüş adresini değiştirerek program akışını değiştirmektir. Slaytın alt başlığı: "Control hijacking without injecting code" (ekrandan, 00:45:00).

### 5.1 `call` olmadan bir fonksiyona gitmek

Bir fonksiyon çağrılırken önce `push` komutlarıyla argümanlar stack'e konur. Sonra `call` komutuyla gidilecek adres belirtilir; `call`'un çalışmasının parçası olarak işlemci dönüş adresini otomatik olarak argümanların hemen arkasına yazar. Kontrol çağrılan programa geçer, o da frame işaretçisini düzenleyip ilerler.

Ama bir fonksiyona geçmenin tek yolu `call` değildir (`jmp` de vardır ama geri dönülmesi gerekir). Argümanlar nasıl stack'e konuyorsa, gidilmek istenen adres de stack'e konabilir. Sonra `ret` komutu çalıştırılır; `ret`, stack işaretçisinin gösterdiği adresi alıp oraya gider. Böylece kontrol akışı `call` kullanılmadan, dönüş adresi üzerinden değiştirilmiş olur.

### 5.2 Sistem çağrıları ve libc

İşletim sisteminde bir programın çalıştırılmasını sağlayan sistem çağrısı `exec`'tir (execute'un kısaltması). Sistem çağrıları doğrudan değil, arada bir kütüphane (C ya da C++ kütüphanesi) aracılığıyla kullanılır. Kütüphane fonksiyonu çağrılır, gerekli düzenlemeleri yapıp sistem çağrısını tetikler, dönüşte de çağırana geri döner. Programcı sistem çağrısı yaptığını fark etmez bile; bir fonksiyonun adını yazmaktan farkı yoktur.

Bir program başlatmak için programın adı string olarak `exec`'e verilmelidir. Slayttaki örnekte bu `/bin/sh`, yani `bin` klasöründeki shell'dir. String olduğu için adresi aktarılır.

### 5.3 Saldırının kuruluşu

Slayttaki düzen (ekrandan, 00:45:00):

```text
stack            libc.so
+-----------+    +-----------+
| args      |    |           |
| ret-addr  |    | exec()    |
| sfp       |    | printf()  |
|           |    |           |
| local buf |    | "/bin/sh" |
+-----------+    +-----------+
```

Saldırgan yerel tamponu (local buf) taşırarak:

- dönüş adresine `exec` fonksiyonunun adresini,
- argüman (args) alanına `"/bin/sh"` dizesini gösteren işaretçiyi yazar.

Fonksiyon `ret` ile dönerken dönüş adresini alır ve `exec`'ten çalışmaya başlar. `exec`'e `call` ile değil `ret` ile gelinmiştir. `exec`, çalıştıracağı programın adını öğrenmek ister; adın işaretçisi argüman alanındadır. `call` ile gidilmediği için stack frame bozulmamıştır; stack işaretçisine göre bütün adreslemeler birebir doğrudur. İşaretçi `/bin/sh`'yi gösterdiği için `exec` bir shell çalıştırır.

Çalıştırılan kod libc'nin içindedir; stack'ten yalnız argüman alınmıştır, stack'te hiçbir komut çalıştırılmamıştır. Hoca bunu "stack'i çalıştırılamaz yapmak için harcanan bütün emekler çöp oldu" diye özetledi, ama hemen ardından bunun abartılı bir ifade olduğunu açıkladı.

### 5.4 Hattı müdafaa değil, sathı müdafaa

Saldırıları engellemek için tek bir mekanizmaya güvenmek anlamlı değildir. Hoca bunu askerî bir benzetmeyle anlattı: Tek bir çizgi hâlinde savunma varsa ve bu çizgi delinirse savunmasız kalınır. Ama birbirinin önüne arkasına yerleştirilmiş, satha yayılmış birden fazla savunma hattı varsa düşmanın hepsini tek tek aşması gerekir.

> **Hocanın vurgusu:** ROP, stack'in çalıştırılamaz olması için donanım, işletim sistemi ve uygulama geliştirme düzeyinde alınan tedbirleri atlatsa bile bu tedbirleri kullanmaktan asla vazgeçmemeliyiz. Bir senaryoda tedbiri unutursak saldırgan "nasıl olsa her sistem korunuyor" demez, şansını dener ve saldırısı başarılı olur.

### 5.5 ROP ayrıntılı: shell'i sokete bağlamak

Uzaktan saldırıda karşı uygulamaya bir TCP/IP soketi üzerinden bağlıyızdır. Açılan shell'e komut gönderebilmek ve sonuçlarını alabilmek için shell'in standart girdi ve çıktısının bu soketle ilişkilendirilmesi gerekir. Her programın bir standart girdisi, bir standart çıktısı ve isterse kullanacağı bir standart hata çıktısı vardır; bunların dosya tanımlayıcıları sırasıyla 0, 1 ve 2'dir. `dup2` bu ilişkilendirmeyi yapan sistem çağrısıdır (adındaki 2'nin nedeni işletim sistemleri dersinde anlatılacaktır). Slayttaki çağrı dizisi (ekrandan, 00:55:00):

```c
dup2(s, 0)                 // map stdin to socket
dup2(s, 1)                 // map stdout to socket
execve("/bin/sh", 0, 0);
```

Bu üç çağrının ortak noktası, her birinin C kütüphanesinden erişilebilen bir fonksiyon olması ve her birine yalnız ihtiyaç duyduğu argümanların aktarılmasıdır. Taşma dizesi şöyle kurulur:

1. Birinci dönüş adresi `dup2`'yi gösterir, argümanları `s` ve `0`'dır.
2. `dup2`'den `ret` ile dönülünce hemen üstteki ikinci yapıya gelinir: dönüş adresi yine `dup2`, argümanları `s` ve `1`.
3. Buradan dönülünce üçüncü yapı: dönüş adresi `execve`, argümanı `/bin/sh`'nin adresi.

Böylece üç dönüş adresi ve üç argüman yapısı gönderilir. Geri dönüşleri sağlayan `ret` komutlarını saldırgan yazmaz; onlar kütüphane fonksiyonlarının kendi sonlarındadır. Stack yine yalnız stack gibi kullanılmış, argümanları ve dönüş adreslerini tutmuştur; çağrılar `call` ile değil `ret` ile tetiklenmiştir. Hoca, aslında adının "Return Instruction Oriented Programming" olabileceğini ama araya "instruction" koymaya gerek olmadığını söyledi. Slaytta bunun Intel assembly düzeyindeki animasyonlu açıklaması da vardı; hoca ayrıntısına girmedi.

## 6. Platform Savunması: ASLR

Bu durumda NX, XD ya da XN bitinin, mimari ne olursa olsun büyük bir önemi kalmaz, çünkü saldırgan çekirdek ve C kütüphanesi düzeyini bilir; `exec`'in, `dup2`'nin adresinin nerede olduğunu bilir. Çözüm **Address Space Layout Randomization (ASLR)**'dir (ekrandan, 01:00:00): süreç belleğindeki bütün kodun yeri rastgele kaydırılır, böylece saldırgan doğrudan `exec` fonksiyonuna atlayamaz.

Süreçlerin adres uzayında her şeyin yeri sabittir: paylaşılan kütüphaneler, heap, çalıştırılabilir dosya belirli adreslerden itibaren yüklenir. ASLR ile çekirdek ve çalışma ortamı aynı olsa bile bu adresler sistemden sisteme farklılaşır. Saldırganın kendi bildiği adres ile saldıracağı sistemdeki adres farklı olur ve `ret` ile oraya gidemez.

### 6.1 Windows 7 ve Windows 8

Windows 7 temelde 32 bitliktir (istenirse 64 bit kurulabilir). 32 bitte çok fazla rastgeleleştirme yapılamaz; 8 bitlik rastgelelik seçilmiştir. 64 KB'lık adımlarla 8 bit rastgelelik, kütüphanenin 16 MB'lık bir bellek alanı içinde herhangi bir yere yerleştirilebilmesi demektir:

$$2^8 \times 64\,\text{KB} = 256 \times 65\,536\,\text{B} = 16\,777\,216\,\text{B} = 16\,\text{MB}$$

Windows 8'de varsayılan mimari 64 bittir ve 24 bitlik rastgelelik seçilmiştir; 8 bitin sağladığı 256 seçeneğe göre çok daha fazla olasılık vardır. Linux'ta da 32 ve 64 bit için benzer çözüm vardır; Linux'un 32 bitlik sürümü Windows'unkine göre daha esnektir ve 8 bitten fazla rastgelelik kullanır.

> **Ders sonrası not:** Hoca 24 bitin "1024 × 1024, yaklaşık 1 milyon" olasılık sağladığını söyledi. Doğrusu $2^{24} = 16\,777\,216$, yani yaklaşık 16,7 milyondur; 1024 × 1024 = $2^{20}$'dir.

Windows 7'de bir sorun daha vardır: rastgeleleştirme sistem açılışında bir kez yapılır; değişmesi için yeniden başlatma gerekir. Windows'un son kullanıcı ve sunucu sürümleri paraleldir; sunucu sürümünde de yalnız 8 bit vardır. Sunucuların ne kadar seyrek kapatıldığı düşünülürse 256 olasılığın hepsini denemek çok hızlı yapılabilir; rastgeleleştirmenin nasıl yapıldığı bulunup adresler hesaplanabilir.

### 6.2 ASLR örneği

İki açılışta kütüphaneler farklı yerlere yüklenir (ekrandan, 01:05:00):

| Kütüphane | Açıklama | 1. açılış | 2. açılış |
|---|---|---|---|
| ntlanman.dll | Microsoft Lan Manager | 0x6D7F0000 | 0x6DA90000 |
| ntmarta.dll | Windows NT MARTA provider | 0x75370000 | 0x75660000 |
| ntshrui.dll | Shell extensions for sharing | 0x6F2C0000 | 0x6D9D0000 |
| ole32.dll | Microsoft OLE for Windows | 0x76160000 | 0x763C0000 |

Hoca, değişen kısmın 64 KB'lık adımlara karşılık gelen bayt olduğunu söyledi. Farklar gerçekten 64 KB'nin (0x10000) tam katıdır: `ntlanman.dll` için 0x2A0000 (42 adım), `ntmarta.dll` için 0x2F0000 (47 adım), `ole32.dll` için 0x260000 (38 adım) (python ile doğrulandı).

Bir adres kaydırıldığında stack, heap, paylaşılan kütüphaneler ve ana imaj (base image) da ona göre kaydırılmalıdır. Hoca, Windows 7'nin bazı şeyleri geçiş sürecinin parçası olarak böyle yaptığını düşünebileceğimizi; Windows 8 ile hem 64 bit mimariye geçildiğini hem de sistemde yüklü bütün modüller için ASLR'nin istisnasız kullanıldığını söyledi.

### 6.3 Diğer rastgeleleştirme teknikleri

Literatürde sistem çağrılarının ve komut kümesinin rastgeleleştirilmesi de araştırılmıştır. Mantık olarak güzel yaklaşımlardır ama işlemci üreticileri tarafından ticari olarak kabul görmemiştir: donanıma ek yük getirir, tasarımı zorlaştırır ve hem donanım hem yazılım desteği gerektirir. Bir çözümün zaman, emek ve para açısından aşırı maliyete yol açmadan uygulanabilmesi gerekir. Sonuçta ASLR, hem işlemci üreticileri hem işletim sistemi geliştiricileri tarafından kabul edilmiş yöntemdir.

## 7. Platform Savunması: kBouncer

Bu alandaki çalışmalar yalnız ASLR'de yoğunlaşmamıştır; 2003-2005'te başlayıp bir süre durduktan sonra yaklaşık on yıl sonra yeniden canlanan çalışmalar vardır. Bunlardan biri kBouncer'dır. "Bouncer" fedai demektir: gece kulüplerinin önünde kimin girip giremeyeceğine karar veren iri yarı kişi. "k" ise kernel'den gelir. Uygulamalar çekirdeğe hizmet almak için gelir; kötü niyetli uygulamalar da hizmet alıyormuş gibi gelip sistemi ele geçirmeye çalışır. kBouncer bunu engellemeye çalışır.

Slayttaki düzen (ekrandan, 01:10:00):

```text
[pop rdi; ret] -> [pop rsi; ret] -> [pop rax; ret] -> [syscall; ret] -> |kBouncer| -> kernel
```

- **Gözlem (anormal yürütme dizisi):** `ret`, bir `call`'u izlemeyen bir adrese döner.
- **Fikir:** Sistem çağrısından önce, önceki her `ret`'in anormal olmadığını denetlemek.
- **Nasıl:** Intel'in Last Branch Recording (LBR) yapısı.

Mantık basittir: ROP ile `exec`'e gidilip iş yapıldıktan sonra `ret` ile dönülür. Normal çağrılmış bir fonksiyonda dönülen adresin bir önceki komutu `call` olmalıdır. Saldırgan ROP kullandıysa bu komut `call` değildir; bu bir anomalidir ve tespit edilirse uygulamanın istediği sistem çağrısını yapması engellenir.

Bunu yazılımla her seferinde araya girerek yapmak uygulamayı kabul edilemez biçimde yavaşlatır ve başka sorunlara da yol açar. Komut yürütme düzeyinde bir şey olduğu için işlemcinin yapması gerekir. İşlemciler başarımı artırmak için dal öngörüsü (branch prediction) kullanır: bir `if`'in doğru koluna mı yanlış koluna mı gidileceğini önceden kestirip o koldaki komutları hazırlar. Intel'in son dönem işlemcilerinde (i3, i5, i7, i9) bunun için Last Branch Recording vardır: son dallanmanın nereye yapıldığını ve öngörüyle örtüşüp örtüşmediğini kaydeder, istatistiksel bir modelle sonrakini kestirir. Son 16 dallanma işlemcide MSR adlı özel bir yazmaç kümesinde tutulur. Bu yazmaçlar yalnız komut yürütülürken güncellenir; onlara yazabilen bir komut yoktur. Biz ise onları `rdmsr` ile okuyabiliriz.

kBouncer, çekirdekten hizmet alınmadan önceki 16 `ret`'in normal olduğunu, yani dönülen adreslerden önceki komutun `call` olduğunu garanti eder. Uygulamada hiçbir değişiklik gerekmez ve 16 kaydı ard arda denetlemek çok kolaydır. Neden 16? Çünkü donanım 16 tanesini tutar.

Saldırgan 16 normal görünen kaydın ardına 17.'yi koyarsa bu yöntem de atlatılabilir. Hoca, atlatılamayacak yöntem olmadığını; önemli olanın birden çok yöntemi tutarlı ve birbirine ters düşmeyecek biçimde uygulayıp saldırıyı zorlaştırmak olduğunu yineledi.

## 8. Çalıştırılabilir Dosyayı Güçlendirmek: StackGuard ve Kanarya

Aradan sonra ders, saldırıya uğrayan uygulamanın kendisinin güçlendirilmesine geçti: "Control Hijacking Defenses: Hardening the executable" (ekrandan, 01:15:00). Amaç, saldırı karşısında kontrol akışının değişmesi yerine en azından uygulamanın sonlandırılmasıdır. Çalışma zamanında uygulanan pek çok kontrol mekanizması vardır, ama endüstrinin bunları kabul edip uygulaması gerekir. Kabul görmüş ve bugün uygulanan çözüm StackGuard'dır (ekrandan, 01:35:00):

- Birçok çalışma zamanı denetim tekniği vardır; yalnız taşma korumasıyla ilgili olanlar ele alınır.
- Çözüm 1: StackGuard. Stack bütünlüğü için çalışma zamanı testleri; stack frame'lere "kanarya" gömülür ve fonksiyon dönmeden önce bütünlükleri doğrulanır.

```text
       Frame 2                          Frame 1
| local | canary | sfp | ret | str || local | canary | sfp | ret | str |  <- stack'in tepesi
```

### 8.1 Neden tek bir değer?

Dersin başındaki iki stack işaretçisi fikrine benzer biçimde şu düşünülebilir: fonksiyona girerken stack'in yapısı bir kenara kaydedilir, dönüşte bozulup bozulmadığı denetlenir. Ama aktarılan argüman sayısına ve yerel değişkenlerin miktarına göre başarım çok değişir: argümanı olmayan, yerel değişkeni az fonksiyonlarda hızlı, çok olanlarda yavaş çalışır. Bunun yerine daha pratik ve başarımı öngörülebilir bir çözüm üretilmiştir.

### 8.2 Kanarya benzetmesi

Yönteme kanarya yöntemi denir. Kömür madenlerinde gaz kaçağı ölümcül sonuçlar doğurur. Bugünkü sensörler yokken, kuşların, özellikle kanaryaların kaçak gaza insandan daha hassas olduğu ve çok az miktarda bile bayılıp öldükleri görülmüştü. Madenciler yanlarında kafeslerde kanaryalarla inerdi; kuşlar hayatta kaldıkça sorun yoktu, bayılır ya da ölürlerse bir kaçak olduğu anlaşılır ve maden hemen boşaltılırdı.

Stack'te de dönüş adresini korumak için, dönüş adresinin hemen öncesine, yerel değişkenlerle frame işaretçisi (SFP) arasına bir değer konur. Saldırgan bu değeri bilmez; yerel değişken üzerinden dönüş adresine ulaşırken onu da değiştirir. Fonksiyondan dönerken bu değer denetlenir; konulan değer değilse stack'te değişiklik olmuştur ve dönüş yapılmaz. Argüman ve yerel değişken sayısından bağımsız olarak yalnız bir değerin denetlenmesiyle iş çözülür.

### 8.3 Kanarya türleri

Slayttaki türler (ekrandan, 01:40:00):

- **Random canary:**
  - Program başlarken rastgele bir dize seçilir.
  - Kanarya dizesi her stack frame'e yazılır.
  - Fonksiyondan dönmeden önce kanarya doğrulanır; değişmişse programdan çıkılır. Olası sömürü DoS'a dönüşür.
  - Bozmak için saldırganın o anki rastgele dizeyi öğrenmesi gerekir.
- **Terminator canary:** Kanarya = {0, newline, linefeed, EOF}.
  - String fonksiyonları sonlandırıcının ötesine kopyalamaz.
  - Saldırgan stack'i bozmak için string fonksiyonlarını kullanamaz.

String fonksiyonları sıfır, yeni satır, satır besleme ya da dosya sonu ile karşılaşınca kopyalamayı bitirir; terminator canary bunu kullanır. Etkili olması için taşmanın mutlaka bir string fonksiyonuyla yapılması gerekir; random canary ise daha genel bir koruma sağlar. Terminator canary'de dönüşte bir şey denetlemeye gerek yoktur, çünkü onun ötesine kopyalama yapılamadığı bilinir; bu yüzden başarım etkilenmez. Random canary'de ise hem değeri yazmak hem denetlemek başarımı etkiler.

### 8.4 Maliyet ve zayıflık

Uygulamanın yeniden derlenmesi gerekir. İlk düzenleme GCC'de yapıldı. En çok saldırı alan servislerden Apache web sunucusunda denendiğinde başarımda yaklaşık %8'lik bir düşüş görüldü; bu kabul edilebilir bir değerdir.

Ama saldırgan kanarya değerini bir yolla öğrenirse koruma anlamını yitirir. Geçen haftaki format string zafiyeti çoğu zaman kod akışını değiştirmeye değil, stack yapısı dâhil uygulamaya ait değerlerin dışarı sızdırılmasına (gizlilik, privacy ihlali) yol açıyordu. Böyle bir zafiyeti olan uygulamadan kanarya değeri elde edilebilir. Bunu önlemek için kanaryanın sürekli güncellenmesi gerekir.

**Soru (hocanın bir öğrenciye yönelttiği):** Yeniden derleme neden gerekli?
**Cevap:** Kanarya değeri stack frame'e kendiliğinden yerleşmez; oraya yerleştirecek kodun derleyici tarafından eklenmesi gerekir. Bu yüzden kaynak kodun elde olması ve yeniden derlenmesi gerekir.

## 9. ProPolice ve Visual Studio /GS

### 9.1 ProPolice

IBM, StackGuard'ı alıp üzerinde düzenleme yaptı; bu önce ProPolice adıyla ortaya çıktı, sonra stack protector oldu. Hoca, yapılan değişikliği bir ortamdaki eşyaların enerji akışına göre yerleştirilmesini öngören doğu felsefesi Feng Shui'ye benzetti: burada da stack'teki öğeler en iyi korumayı verecek biçimde yeniden yerleştirilir.

IBM'in mantığı şudur: kanarya, SFP'yi ve özellikle dönüş adresini korumak için oradadır. Dönüş adresini korumaya neden ihtiyaç duyuyoruz? Dizi (array) yapısındaki değişkenler yüzünden: bir tampona yazılırken sınırlarının dışına taşılır ve dönüş adresi ezilir. O hâlde kullanıcının kaynak koddaki yazım sırasına bakmaksızın:

- fonksiyon içindeki dizi tipindeki değişkenler (yerel string tamponları) kanaryanın hemen dibine alınır,
- tek bir karakter, integer, double, float ya da struct gibi dizi olmayan değişkenler onların altına konur,
- argümanlardaki işaretçilere erişmek için kanaryanın ötesine geçmek gerekmesin diye işaretçi argümanların birer kopyası aşağıya indirilir.

Böylece kanarya üst tarafla alt taraf arasında gerçek bir sınır, bir duvar oluşturur. Slayttaki düzen (ekrandan, 01:45:00):

```text
String Growth (yukarı)
  args
  ret addr
  SFP
  CANARY
  local string buffers
  local non-buffer variables    } işaretçiler, ama dizi yok
  copy of pointer args
Stack Growth (aşağı)
```

Slayta göre bu düzen işaretçi argümanları ve yerel işaretçileri tampon taşmasından korur. ProPolice GCC 3.4.1'den beri vardır (`-fstack-protector`). Hocanın anlatımına göre bugün GCC sürümlerinde bu standart seçenektir: devre dışı bırakılmadıkça bütün fonksiyonların giriş ve çıkışı kanaryayla korunur ve derleme sırasında yukarıdaki yeniden düzenleme otomatik yapılır.

### 9.2 Visual Studio /GS

Microsoft, Visual Studio'da bu yapıyı aldı: IBM'in ProPolice'i ve random canary bir arada. Slaytta "[since 2003]" yazar (ekrandan, 01:50:00):

- Derleyici /GS seçeneği: ProPolice ile random canary'nin birleşimi.
- Cookie uyuşmazsa varsayılan davranış `_exit(3)` çağırmaktır.

Fonksiyon girişi (prolog):

```text
sub  esp, 8                            // allocate 8 bytes for cookie
mov  eax, DWORD PTR ___security_cookie
xor  eax, esp                          // xor cookie with current esp
mov  DWORD PTR [esp+8], eax            // save in stack
```

Fonksiyon çıkışı (epilog):

```text
mov  ecx, DWORD PTR [esp+8]
xor  ecx, esp
call @__security_check_cookie@4
add  esp, 8
```

Adım adım:

1. Stack'te kanaryanın kendisi için 8 baytlık yer ayrılır. Microsoft terminolojisinde kanaryaya **cookie** denir.
2. Standart cookie değeri `eax`'e alınır.
3. `eax`, o anki stack işaretçisi `esp` ile XOR'lanır.
4. Sonuç `[esp+8]`'e kaydedilir.
5. Dönüşte `[esp+8]`'deki değer `ecx`'e alınır ve yeniden `esp` ile XOR'lanır.
6. Normalde `ecx`'te asıl security cookie değeri oluşmalıdır; `__security_check_cookie` bunu denetler.
7. Doğruysa kontrol aşağıya bırakılır, `esp` 8 artırılarak düzenlenir ve sorunsuz dönülür. Hatalıysa uygulama 3 çıkış koduyla sonlanır.

XOR en basit simetrik şifreleme yöntemidir: XOR mod 2 toplamadır ve mod 2 toplama mod 2 çıkarmaya eşittir. Aynı değerle iki kez XOR'landığında ilki toplama, ikincisi çıkarma gibi davranır ve orijinal değere varılır; biriyle şifrelenir, aynı işlem tekrarlanarak çözülür:

$$(c \oplus e) \oplus e = c$$

Bu yapının güzelliği şudur: security cookie sabittir ama `esp` sürekli değişir; fonksiyonun hangi aşamada, nerede çağrıldığına bağlı olarak rastgele görünen bir kanarya elde edilir.

> **Hocanın vurgusu:** Microsoft ortamında bir uygulama 3 değeriyle sonlanıyorsa stack bütünlüğünde (stack integrity) sorun vardır; kanarya değeri değişmiştir.

Hocanın anlatımına göre Visual Studio 2010 ile bu seçimlik olmaktan çıktı: bir fonksiyon için özellikle istenmediği belirtilmedikçe bütün fonksiyonlarda uygulanır.

**Soru (sohbetten):** Kanaryanın bulunduğu bölgeye yazma izni yok mu? Kanarya dönüşte değişmiş mi diye mi denetleniyor?
**Cevap:** Kanaryaya yazma engeli yoktur; taşma onu da ezer. Yöntemin özü, dönüşten önce değerin değişip değişmediğinin denetlenmesidir. Hoca bunun ayrıntılı anlatıldığını hatırlatıp anlaşılmayan bir şey olduğunda o anda sorulmasını istedi.

## 10. Exception Handler Saldırısı: SAFESEH ve SEHOP

Microsoft, bu yapıyı C# gibi nesne yönelimli ortamlarda da kullanmak ve kanaryayla yalnız dönüş adresini değil exception handler adreslerini de korumak istedi. /GS stack frame'inde exception handler'lar SFP'nin altına, kanaryanın üstüne konur; slayta göre kanarya hem dönüş adresini hem exception handler frame'ini korur (ekrandan, 01:55:00):

```text
String Growth (yukarı)
  args
  ret addr             }
  SFP                  } kanarya ret-addr'i ve exception handler frame'ini korur
  exception handlers   }
  CANARY
  local string buffers
  local non-buffer variables    } işaretçiler, ama dizi yok
  copy of pointer args
Stack Growth (aşağı)
```

### 10.1 SEH yapısı

Exception handling hiyerarşiktir, en özelden en genele doğru denetlenir. Bir try-catch bloğunda oluşan özel duruma karşılık gelen bir satır varsa onun belirttiği yere gidilir; yoksa bir üsttekine. Yani özelden genele birden çok exception handler vardır ve bunlar bağlı listeyle birbirine bağlıdır: her kayıt bir işaretçiyle bir sonrakini gösterir. Dispatcher denen küçük bir kod parçası listeyi dolaşıp hangi handler tam denk düşüyorsa onun çalışmasını sağlar; aslında bir fonksiyon işaretçisine atlamış olur. Son kaydın `next` alanı −1'dir. Bu yapıya **Structured Exception Handling (SEH)** frame denir.

### 10.2 Sorun: koruma anları farklı

Kanarya denetimi fonksiyondan dönülürken, yani `ret` komutunda yapılır. Exception ise fonksiyonun herhangi bir anında oluşabilir: sıfıra bölme, dosya sonuna gelme, dosyadan okuyamama gibi. Fonksiyonun sonuna gelinmeden başka bir yere gidilmesine yol açar. O hâlde tampon taşıp SEH kaydındaki `next` ve `handler` alanlarının üzerine yazar, oraya saldırı kodunun adresini koyar ve ilgili exception'ı tetiklerse, kanarya değeri denetlenmeden o adrese gidilir.

Hocanın "komik mi üzücü mü" diye nitelediği nokta şudur: kanarya değerinin değişmesi de bir exception'dır. Yani kanaryayı değiştirmek saldırgan için exception'ı tetiklemenin en garantili yoludur ve exception tetiklendiğinde nereye gidileceğini zaten taşma ile kendisi yazmıştır. Böylece dönüş adresini korumak için çalışan mekanizma exception handler adreslerini korumada işe yaramaz hâle gelir, çünkü ikisinin koruma yaptığı anlar farklıdır. Microsoft bunu böyle ayarladığında ard arda pek çok başarılı saldırı düzenlendi.

### 10.3 İki çözüm

Slayttaki çözümler (ekrandan, 02:00:00):

- **/SAFESEH (linker bayrağı):** Bağlayıcı, güvenli exception handler'ların tablosunu içeren bir ikili dosya üretir; sistem listede olmayan bir exception handler'a atlamaz.
- **/SEHOP (platform savunması, Windows Vista SP1'den beri):**
  - Gözlem: SEH saldırıları genellikle SEH listesindeki "next" girdisini bozar.
  - SEH listesinin tepesine kukla (dummy) bir kayıt eklenir.
  - Exception oluştuğunda dispatcher listeyi dolaşır ve kukla kaydın yerinde olduğunu doğrular; değilse süreci sonlandırır.

Hoca SAFESEH'i şöyle anlattı: derleme sırasında kullanıcının kodladığı bütün exception handler'lar toplanır, kod üretimi sırasında adresleri bir listeye indirgenir; exception için bir yere gidilecekse o adresin listede olup olmadığına bakılır. Ama nesne yönelimli ortamlarda o kadar çok try-catch kullanılır ki liste doğal olarak büyür ve denetimin başarım maliyeti artar.

SEHOP'ta ise listenin başındaki `next`'i −1 olan kukla kayıt, tıpkı kanarya gibi özel olarak yerleştirilir. Dispatcher bir adrese gidip gitmeyeceğine karar verirken yalnız bu kaydı denetler; uzun listelerde arama yapmaya gerek kalmaz. Sonuçta dönüş adresi için kanarya kullanılmasına benzer biçimde exception handling listesi için de bir kanarya kullanılmış olur. İkisinin tetiklenme anı farklı (biri `ret` ile, biri exception ile) olduğu için aynı kanarya ikisini koruyamaz; bu yüzden özelleşmiş bir çözüm gerekir. SEHOP, SAFESEH'e göre daha yüksek başarımla koruma sağlar.

> **Ders sonrası not:** Hoca SAFESEH listesini derleyicinin ürettiğini söyledi; slayta göre bu bir bağlayıcı (linker) bayrağıdır ve tabloyu bağlayıcı üretir.

Kanarya yaklaşımı iyi olsa da bütün saldırı olasılıklarına çözüm üretmez. Heap tarafı (heap spraying) burada hiç konuşulmamıştır; integer overflow da hâlâ başarılı saldırı için kullanılabilir, çünkü burada yalnız buffer overflow üzerinden gidilmiştir. Microsoft ortamlarında /GS tek başına yeterli değildir; mutlaka SAFESEH ya da SEHOP ile birlikte kullanılmalıdır.

## 11. Daha Kötüsü: Kanaryanın Bayt Bayt Çıkarılması

Senaryoyu daha da karamsar yapan bir durum vardır (ekrandan, 02:05:00):

- Çökmeden kurtulmak için yaygın bir tasarım: süreç çöktüğünde, erişilebilirlik için otomatik olarak yeniden başlatılır.
- Kanarya çoğu zaman değişmez; nedeni yeniden başlatmanın `fork` ile yapılmasıdır.
- Tehlike: kanaryanın bayt bayt çıkarılması.

İşletim sistemlerinde bir uygulamayı başlatmak için `fork` sistem çağrısı vardır; çalışan uygulamanın kopyasını çıkarır. Farklı bir uygulama çalıştırılacaksa içeriği `exec` ile değiştirilir. Saldırı altındaki bir sistem servisinin başına bir şey geldiğinde otomatik yeniden başlaması istenir. Uygulama kendini `fork` ile çoğaltır; yine kendisi olacağı için `exec` ile güncellemez, yalnız kendini yeniden başlatır. En yüksek başarımlı yöntem budur. Ancak kanarya yalnız yeni bir çalıştırılabilir devreye alındığında güncellenir; burada mevcut çalıştırılabilirin kopyası kullanıldığı için kanarya aynı kalır.

### 11.1 Saldırının adımları

Slayttaki örnekte kanarya değeri "CANARY" gibi 6 karakterdir:

| Deneme | Taşan bayt(lar) | Sonuç |
|---|---|---|
| 1 | `A` + ANARY | çökme |
| 2 | `B` + ANARY | çökme |
| 3 | `C` + ANARY | çökme yok |
| 4 | `C A` + NARY | çökme yok |

Saldırgan dönüş adresine dokunmaz; yalnız yerel tamponu bir bayt taşırır. Dönüşte çöktüyse o bayt yanlıştır, değiştirilir; çökmediyse o baytın değeri bulunmuştur. Sonra yanındaki bayt taşırılır, ilk bayt bir önceki adımda bulunan değere eşitlenir. Baytların metin ya da 0-255 arası ikili değer olması fark etmez. Adım adım böyle bir servisten kanarya çıkarılabilir.

### 11.2 Deneme sayısı

/GS örneğinde kanarya 8 bayt, yani 64 bitti. Kaba kuvvetle $2^{64} \approx 1{,}8 \times 10^{19}$ olasılığı denemek çok uzun sürer. Bayt bayt yöntemde her bayt 8 bittir, 256 olasılık vardır ve 8 bayt vardır:

$$8 \times 256 = 2048$$

Yani en kötü durumda yaklaşık 2000 denemeyle kanarya bulunur.

Aynı mantık ASLR'deki rastgelelik değerini bulmak için de kullanılabilir. 24 bit çok büyük görünür ($2^{24} = 16\,777\,216$ olasılık), ama 24 bit aslında 3 tane 8 bittir:

$$3 \times 256 = 768$$

Bir tarafta milyonlarca deneme, öbür tarafta 768 deneme vardır (sayılar python ile doğrulandı).

> **Hocanın vurgusu:** Güvenlik tedbirleri oluştururken bile bu tedbirlerin güvenlik açısından analizini yapmamız gerekir.

## 12. Libsafe ve Shadow Stack

### 12.1 Libsafe

Uygulama yeniden derlenemiyorsa, güvensiz olduğu bilinen fonksiyonların güvenli sürümleri sisteme dinamik olarak yüklenir. Bu yapıya **libsafe** denir. Miras kalan ama değiştirilemeyen uygulamaların kullanıldığı, imkânların kısıtlı olduğu durumlarda faydalıdır. Yalnız string fonksiyonlarıyla ilgilidir ve şu denetimi yapar: frame işaretçisi ile hedef (destination) arasındaki mevcut alan, kaynaktaki dizenin uzunluğundan büyük mü?

$$|\text{frame-pointer} - \text{dest}| > \text{strlen}(\text{src})$$

Taşmaya yol açmayacak kadar alan varsa kopyalama yapılır; yoksa kopyalama yapılmaz ve uygulama durdurulur.

### 12.2 Shadow stack

Dönüş adresi farklı bir stack işaretçisiyle ayrı bir yere de kaydedilir, dönüşte denetlenir. Uygulama uyumluluğu için dönüş adresi o ayrı yerden kullanılmaz; yalnız dönüşte karşılaştırma için kullanılır. Böylece dönüş adresinin üzerine yazılıp yazılmadığı doğrudan anlaşılır. Kanarya yerine en başta dönüş adresinin kendisini denetlemek de düşünülebilirdi; ama bu, adresin iki yere saklanmasını gerektirir ve yazılımla yapılırsa başarımı düşürür. Shadow stack mekanizmasında bunu işlemci donanım düzeyinde yapar: dönüş adresini kendisi iki yere birden yazar. Dönüşte, alışık olunan stack'teki (SFP ve argümanların yanındaki) dönüş adresi ile shadow stack işaretçisinin gösterdiği adres karşılaştırılır; eşitse sorun yoktur. Shadow stack alanının kullanıcıya açık olmayan, işletim sisteminin denetimindeki bir alan olması gerekir. Intel'in bunun için CET mekanizması vardır (Bölüm 13).

## 13. Control Flow Integrity (CFI)

CET ve kBouncer, Control Flow Integrity'nin alt konularıdır; bu çok eskiden, 2005'ten beri çalışılan bir konudur. Slayt: "Ultimate Goal: ensure control flows as specified by code's flow graph" (ekrandan, 02:10:00). Hedef, kontrol akışının kodun öngördüğü akışın dışına çıkmasını engellemektir.

Problemin tanımı çok basit, çözümü çok zordur. Bunu yüzde yüz garanti etmek için bir kod parçası (3-5 satır değil, 10 bin, 100 bin, milyon satır olabilir) alınır, içindeki olası bütün geçerli kod akışları çıkarılır. Çalışma sırasında karşılaşılan akışın bunlarla uyumlu olup olmadığı denetlenir; uyumsuzsa uygulamada sorun vardır ve uygulama durdurulur. Slayttaki örnekte bir oturum yapısındaki paket işleyici (`packet handler`) dinamik olarak çağrılır: derleme anında olası çağrı hedeflerinin listesi çıkarılır, çalışma anında çağrıdan önce işleyicinin geçerliliği denetlenir. kBouncer bunun en basit ama olabildiğince etkili, donanım destekli hâlidir. Çok sayıda akademik çalışma vardır; bir kısmı endüstri tarafından kabul görmüştür.

### 13.1 Windows Control Flow Guard (CFG)

Hoca CFG'nin mantık olarak SAFESEH'ten farkı olmadığını söyledi. Programdaki bütün fonksiyon adresleri, hızlı karşılaştırılabilmesi için bitmask biçiminde bir veri yapısında tutulur. Slayttaki assembly örneğinde bir dolaylı çağrı vardır: bir işaretçinin değeri `esi`'ye yüklenir, yani bu bir fonksiyon işaretçisidir. `call esi`'den önceki satırlar olmasaydı adres yüklenir, çağrılır ve kim bilir nereye gidilirdi. Bu satırlarda adres `ecx`'e aktarılır ve `__guard_check_icall` ile denetlenir; listede yoksa çağrıya izin verilmez, varsa devam edilir (ekrandan, 02:15:00, kodun bir kısmı açılır kutunun arkasında kalmış).

<!-- BELİRSİZ: CFG slaytındaki assembly kodunun tamamı karede açılır bir kutunun altında kalmış; yalnız "call @_guard_check_icall@4" ve "call esi" satırları okunuyor. -->

### 13.2 Intel CET

Yeni nesil Intel işlemcilerinde `ENDBRANCH` komutu vardır. Dolaylı `jmp` ya da `call` komutlarının gittiği adreste ilk komut `ENDBRANCH` olmalıdır. Örneğin `call eax` ile çağrılan adresteki ilk komut `ENDBRANCH` ise sorun yoktur; değilse sorun vardır. Bu komutları derleyici belirli noktalara yerleştirir. Kod üretimi sırasında biraz daha büyük kod üretilir ama yürütme sırasında çok az başarım kaybıyla doğru bir adrese gidilip gidilmediğine karar verilir. Akıllı bir saldırgan `ENDBRANCH`'i istediği yere yerleştirmenin yolunu bulup bunu atlatabilir; yüzde yüz garantili değildir ama işi zorlaştırır. CFG ve CET çoğu zaman birlikte kullanılır.

### 13.3 Geçerli ama yanlış fonksiyon

CFG ve CET'in zayıflığı slaytta şöyle özetlenir (ekrandan, 02:15:00):

- Saldırganın geçerli ama yanlış bir fonksiyona atlamasını engellemez.
- Doğru bir kontrol akış grafiğini statik olarak kurmak zordur.

Gidilen adres olası adreslerden biridir ve orada `ENDBRANCH` de vardır; ama oraya o sırada, o anda gidilmemesi gerekir. Hangi adresten hangisine gidilebileceğini izlemek neredeyse imkânsızdır, çünkü kodu çalıştırmadan, yalnız kaynak kodun statik analiziyle olası bütün akışlar bulunamaz. Bazı şeylerden feragat edilir; slaytta bu yüzden CFG'ye "CFI'ın yoksul adam sürümü" (poor man's version) denir, çünkü tam CFI çok fazla işlem gücü ve önden yapılacak iş ister.

Örnek: Bir oturumda el sıkışma (handshake) sonrası login handler çağrılır, kullanıcı adı ve parolayı denetler; doğruysa data handler'a gidilir. Böylece kimliği doğrulanmamış (ve dolayısıyla yetkisiz) birinin veriye erişmesi engellenir. Saldırgan, Internet Explorer 11 örneğindeki gibi bir buffer overflow ile bu yapının üzerine yazar; işaretçi artık login handler'ı değil doğrudan data handler'ı gösterir. Sistemde "data handler yalnız login handler'dan çağrılabilir" bilgisi yoktur; yalnız login handler'ın, check credentials'ın ve data handler'ın geçerli olduğu bilinir. Sistem açısından sorun yoktur, ama uygulama açısından bağlanan kişi kullanıcı adı ve parola kullanmadan veriye erişmiştir.

### 13.4 Kriptografik CFI

Bunu önlemek için Cryptographic Control Flow Integrity önerilmiştir. Dersin başındaki varsayım geçerlidir: saldırgan bellekteki herhangi bir yeri okuyup yazabilir; buna rağmen programın akışı değiştirilememelidir. Yapılan şudur:

- Her geçerli adresin yanına kriptografik olarak üretilmiş bir mesaj doğrulama kodu (MAC), yani güvenli bir özet değeri konur: AES ile üretilen 64 bitlik bir MAC.
- Adres kullanılmadan önce MAC doğrulanır; adresin doğru olup olmadığı ortaya çıkar.
- Kritik nokta anahtar (K) değeridir. Anahtar bellekte saklanmaz, işlemci üzerindeki korunan yazmaçlarda saklanır.

Böylece saldırgan login handler'ı data handler ile değiştirmek için data handler'ın adresini alabilir, ama bu adres için geçerli AES-MAC değerini üretemez. Sistem "data handler doğru ama MAC yanlış" diyerek oraya gitmez.

> **Ders sonrası not:** Hoca kriptografik CFI'nin ilk kez ARM işlemcilerinde uygulandığını ve anahtarın ARM'a özel "XMM" yazmaçlarında tutulduğunu söyledi. XMM yazmaçları Intel/AMD x86 işlemcilerinin SSE yazmaçlarıdır; CCFI çalışması büyük olasılıkla x86'daki AES-NI komutları ve XMM yazmaçları üzerine kurulmuştu. ARM'daki benzer donanım desteği büyük olasılıkla daha sonra gelen işaretçi doğrulama (pointer authentication) özelliğidir.

Hoca, akademik çalışmalara paralel olarak işlemci üreticilerinin de bu korumaları en hızlı yapacak donanım tedbirlerini aldığını; ama bunun bedelinin daha karmaşık çalışma ortamları, daha büyük kod ve bu denetimlere harcanan başarım olduğunu söyledi.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:13:55): Captain Crunch düdüğüyle yapılan saldırının tarihi nedir ve hangi tasarım hatasını sömürür?

> **Çözüm:** 1971. Ödeme yapıldığını bildiren kontrol sinyali, konuşmayla aynı hattan (in-band) iletiliyordu; hat kullanıcıya açık olduğu için düdükle aynı frekans üretilip ödeme yapılmış gibi gösterilebiliyordu. Hata veri ile kontrolün karıştırılmasıdır.

**Soru 2** (derste sözlü, 00:19:06): Von Neumann yerine Harvard mimarisi kullanmak buffer overflow sorununu çözer mi?

> **Çözüm:** Hayır. Komutlar ayrı yerden getirilse de dönüş adresi kullanıcıya açık stack'te tutulmaya devam eder. Harvard yapısındaki ARM işlemcileri de bu saldırıya açıktır.

**Soru 3** (derste sözlü, 00:31:23): Intel'de stack segmentinden ya da veri segmentinden komut çalıştırılabilir mi? Donanım bunu engelliyor muydu?

> **Çözüm:** Belgelere göre bu segmentler komut çalıştırmaya uygun değildir, ama bu saldırılar ortaya çıkana kadar donanım düzeyinde bir engel yoktu. Engel daha sonra sayfa tablosu girdisindeki NX/XD/XN bitiyle getirildi.

**Soru 4** (derste sözlü, 00:48:20): ROP ile `/bin/sh` çalıştırmak için dönüş adresine ve argüman alanına ne yazılır?

> **Çözüm:** Dönüş adresine libc'deki `exec` fonksiyonunun adresi, argüman alanına `"/bin/sh"` dizesini gösteren işaretçi yazılır. Fonksiyon `ret` ile dönünce `exec` çalışır ve stack'te hiçbir komut yürütülmez.

**Soru 5** (ekrandan, 00:55:00): Uzaktan saldırıda `/bin/sh`'nin girdi ve çıktısını sokete bağlamak için ROP zinciri nasıl kurulur?

> **Çözüm:** Üç dönüş adresi ve üç argüman grubu sırayla yerleştirilir: `dup2` + (s, 0), `dup2` + (s, 1), `execve` + (`"/bin/sh"`, 0, 0). Her fonksiyonun sonundaki `ret` bir sonraki yapıya geçişi sağlar.

**Soru 6** (derste sözlü, 01:07:17): Normal çağrılmış bir fonksiyondan dönülen adresin bir önceki komutu ne olmalıdır? kBouncer bunu nasıl kullanır?

> **Çözüm:** `call` olmalıdır. kBouncer, sistem çağrısından önce LBR'deki son 16 dallanmayı okuyup her dönüş hedefinin önünde `call` olduğunu doğrular; değilse sistem çağrısını engeller.

**Soru 7** (derste sözlü, 01:41:46): StackGuard kanaryası neden uygulamanın yeniden derlenmesini gerektirir?

> **Çözüm:** Kanarya stack frame'e kendiliğinden yerleşmez; fonksiyon girişinde yazan ve çıkışında denetleyen kodun derleyici tarafından eklenmesi gerekir. Bu yüzden kaynak kod gerekir.

**Soru 8** (ekrandan, 02:05:00): `fork` ile yeniden başlatılan bir servisteki 8 baytlık kanarya, bayt bayt çıkarma ile en kötü durumda kaç denemede bulunur? 24 bitlik ASLR için aynı yöntem kaç deneme gerektirir?

> **Çözüm:** Her bayt için en çok 256 deneme: $8 \times 256 = 2048$ (kaba kuvvette $2^{64}$). 24 bitlik ASLR için $3 \times 256 = 768$ (kaba kuvvette $2^{24} = 16\,777\,216$).

## Dersin Toparlaması

Bu derste önceki haftada görülen kontrol ele geçirme saldırılarının ortak kökü olarak veri ile kontrolün aynı kanalda karıştırılması gösterildi; 1971'deki Captain Crunch düdüğü ile stack'teki dönüş adresinin ezilmesi arasındaki benzerlik bunu somutlaştırdı. Önleme yolları üç başlıkta toplandı: hataları düzeltmek (denetim araçları ve type-safe diller), platform savunmaları (DEP, ASLR, kBouncer) ve çalıştırılabilir dosyayı güçlendirmek (StackGuard kanaryası, ProPolice, /GS, SAFESEH/SEHOP, libsafe, shadow stack). Her savunmanın bir karşı hamlesi de görüldü: DEP'i ROP, kanaryayı SEH saldırısı ve bayt bayt çıkarma, CFG ve CET'i "geçerli ama yanlış" fonksiyona atlama atlatır. Kriptografik CFI bu son açığı adresleri anahtarı işlemcide saklanan bir MAC ile bağlayarak kapatmaya çalışır.

Dersin ana dersi, hiçbir yöntemin tek başına yeterli olmadığı, savunmaların çoğunun tam ele geçirmeyi hizmet engellemeye dönüştürdüğü ve birbirini tamamlayan çok katmanlı bir savunmanın (sathı müdafaa) gerektiğidir. Güvenlik tedbirlerinin kendileri de güvenlik analizinden geçirilmelidir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
