# Ders 3 Genişletilmiş Notu: Paketler, Bilgi Gizleme, static/final, Kurucular ve İlk Car Sınıfı

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Önceki dersin tekrarı: sınıf, nesne, üye, durum
- 2. Paketler
- 3. Görünürlük kuralları ve bilgi gizleme
- 4. Bir sınıfın UML sınıf şemasında gösterimi
- 5. Erişim metotları ve adlandırma gelenekleri
- 6. Üyelerin özel durumları: static ve final
- 7. Kurucu ve sonlandırıcı metotlar
- 8. Nesnenin tanımlanması ve ilklendirilmesi
- 9. Varsayılan kurucu ve aşırı yükleme
- 10. Denetim akışı ve main metodu
- 11. Eclipse'te ilk bütüncül örnek: Car sınıfı
- 12. Örneğin çeşitlendirilmesi: null, durum eşitliği ve nesne aynılığı
- 13. Sınıf şeması ile kodun eşleştirilmesi
- Örnek Sorular

## 1. Önceki dersin tekrarı: sınıf, nesne, üye, durum

Ders, bir önceki derste yapılan nesneye yönelime girişin hızlı bir tekrarıyla başladı. Nesneye yönelik bir program, adından da anlaşılacağı gibi, nesneler üzerinden düşünülür. Program, nesnelerin birbirlerinin metotlarını çağırmasıyla yürür. Bir nesnenin davranışını kodlamak için ise sınıf kodu yazılır.

Sınıfın çekirdeğinde nesnenin verisi bulunur. Bu verilere üye alan (member field) denir. Veriyi saran ve onunla ayrılmaz bir bütün oluşturan metotlara da üye metot (member method) denir. Kısaca "üye" (member) denildiğinde hem üye alanlar hem üye metotlar kastedilir. "Sınıf" (class) yerine "tip" ya da "tür" (type) de denebilir.

Bir nesnenin bütün üye alanlarının belli bir andaki değerleri bir küme olarak düşünüldüğünde, bu kümeye nesnenin durumu (state) denir.

Nesnenin üyelerine doğrudan erişilmez, metotları üzerinden erişilir. Erişimin iki amacı olabilir: değeri okuyup öğrenmek (getting) ya da değiştirmek (setting). Bu metotların adları `get` ya da `set` ile başlar ve alan adıyla devam eder.

Hoca, üye alanlardan birinin tekil tanımlayıcı (unique identifier) olmasının önemini yeniden vurguladı ve bunu dönem boyunca sık sık hatırlatacağını söyledi. Arabanın tekil tanımlayıcısı plaka numarası, öğrencinin öğrenci numarası, çalışanın sicil numarasıdır (ekrandan, 00:10:00).

Metot çağırma biçimi `nesne.metotAdi(...)` şeklindedir. Metotlar yapısal programlamadaki C fonksiyonlarına benzer, ama bir nesnenin metodu o nesnenin üye alanlarıyla birlikte çalışır. Metoda parametre olarak başka bir nesne verilmişse, o nesnenin üye alanlarına da onun erişim metotları üzerinden ulaşılabilir.

Bu çağrının UML etkileşim (sıralama, sequence) şemasındaki gösterimi de hatırlatıldı. Nesne bir dikdörtgen içinde, altı çizili olarak `nesneAdı:SınıfAdı` biçiminde yazılır. Dikdörtgenden aşağı inen kesikli çizgi nesnenin yaşam çizgisidir. Bir nesne yalnız bir metot çalıştırdığı sürece faaldir, diğer zamanlarda bellekte hazır bekler. Metodun çalıştığı süre yaşam çizgisi üzerinde ince bir dikdörtgenle gösterilir. Metot bitince dönüş kesikli bir okla çizilir. `getPlate` gibi değer döndüren bir metotta dönen değer okun üstüne yazılır.

## 2. Paketler

### 2.1 Paket kavramı

Belli bir ortak amaca yönelik sınıflar, paket (package) adı verilen yapılar altında toplanabilir (ekrandan, 00:15:00). Paketler mantıksal yapılardır, ama sabit diskteki dosya sisteminde fiziksel karşılıkları da vardır. Sınıfları bir pakette toplamak, onların ortak bir amaca hizmet ettiğini belirtir. Daha sonra aynı amaca yönelik bir iş yapılacağında, o paketteki sınıflar `import` komutuyla başka sınıf kodlarına dahil edilebilir.

### 2.2 UML'de paket gösterimi

UML sınıf şemasında paket bir klasör simgesiyle gösterilir. Klasörün üst etiketine paket adı, içine o pakette yer alan sınıflar yazılır. Slayttaki örnek şöyledir (ekrandan, 00:15:00):

```text
package1
├── ClassA
├── ClassB
└── package2
    └── ClassC
```

Yani `package1` paketi `ClassA` ve `ClassB` sınıflarını ve `package2` adlı bir alt paketi içerir. `package2` içinde de `ClassC` sınıfı vardır.

### 2.3 import ile sınıf ekleme

Bu yapıdaki sınıflar başka bir sınıf koduna `import` anahtar sözcüğüyle eklenir (ekrandan, 00:15:00):

```java
import package1.ClassA;
import package1.*;
import package1.package2.*;
```

`import package1.ClassA;` yazıldığında `package1` içindeki `ClassA` sınıfı koda eklenmiş olur. Artık bu türden nesneler oluşturulup kullanılabilir. Paket kalabalıksa sınıfları tek tek eklemek yerine `import package1.*;` yazılarak paketteki bütün sınıflar eklenebilir.

Hoca, `*` ile eklemenin bellek israfına yol açmadığını vurguladı. Java sanal makinesi bir sınıfın bayt kodunu yalnızca ihtiyaç duyulduğu anda yükler. `import package1.*;` yazılıp yalnız `ClassA` kullanılırsa, `ClassB`'nin bayt kodu boş yere yüklenmez.

Bilinmesi gereken bir ayrıntı var: alt paketlerdeki sınıflar `*` ile otomatik olarak eklenmez. `import package1.*;` ile `ClassA` ve `ClassB` kullanılabilir, ama `package2` içindeki `ClassC` kullanılamaz. Onun için `import package1.package2.*;` ya da `import package1.package2.ClassC;` yazılmalıdır.

### 2.4 Aynı adlı sınıflar ve tam ad

Paketlemenin bir yararı daha vardır. Aynı paket içinde aynı adlı iki sınıf olamaz, ama farklı paketlerde aynı adlı sınıflar olabilir. Örneğin Java'nın `java.io` paketinde zaten bir `File` sınıfı vardır. Bu sınıfı geliştirip kendi `File` sınıfınızı yazmak isteyebilirsiniz ve "File" sizin sınıfınız için de çok uygun bir addır. Kendi sınıfınızı Java'nın kendi kütüphanesine değil, kendi paketinize, örneğin `com.fileWizard` paketine koyarsınız. Böylece `java.io.File` ve `com.fileWizard.File` çakışmadan bir arada bulunur (ekrandan, 00:15:00).

Dikkat edilmesi gereken tek nokta şudur: Aynı sınıf kodu içinde hem `java.io.File` hem `com.fileWizard.File` kullanılacaksa, sınıf adının geçtiği her yerde paket adıyla birlikte tam ad (fully qualified class name) yazılmalıdır. Yoksa yalnız `File` yazıldığında hangisinin kastedildiği belirsiz kalır.

### 2.5 Paket hiyerarşisi ve klasörler

Paket hiyerarşisi, depolama ortamında klasör hiyerarşisi olarak görünür. `com.fileWizard` paketindeki `File` sınıfının kaynak kodu, proje dizini içinde `com` klasörü, onun altında `fileWizard` klasörü ve onun içinde `File.java` dosyası olarak durur (ekrandan, 00:15:00):

```text
com.fileWizard.File  ->  com\fileWizard\File.java
```

IDE bu klasörleri kendisi oluşturur. IDE kullanılmıyorsa klasörler elle açılıp dosya oraya konmalıdır.

## 3. Görünürlük kuralları ve bilgi gizleme

### 3.1 Aynı sınıftan nesneler

Nesneye yönelimin çekirdek kurallarından biri şudur: Bir nesne kendi bütün üyelerine elbette erişebilir. Bunun yanında kendisiyle aynı sınıftan (aynı türden) olan diğer bütün nesnelerin üyelerine de hiçbir kısıtlama olmadan erişebilir (ekrandan, 00:25:00). Aynı türden nesneler arasında erişimi kısıtlamanın yolu yoktur, dil bunu desteklemez. Ancak bir nesnenin bazı üyeleri, farklı türden nesnelerin erişemeyeceği biçimde gizlenebilir.

### 3.2 Bilgi gizleme ilkesi

Bu nedenle bilgi gizleme ilkesine (information hiding principle) uyulur. Nesnenin üye alanları onun en temel bilgisidir ve iç yapısını en derinden belirleyen bileşendir. Bir nesnenin iç yapısı farklı türden nesnelere açılmak istenmez. Bir nesne başka bir nesneyi kullanmak için onun iç yapısını bilmek zorunda kalırsa, kullanılan nesnede yapılan en ufak değişiklik onu kullanan bütün nesnelerde ayrıntılı değişiklikler gerektirir. Bu da işi çok zorlaştırır.

Slayttaki tanıma göre, bir nesnenin iç işleyişiyle ilgili üyeler farklı türden nesnelerden gizlenir. Böylece bir nesne, başka bir nesneyi kullanmak için onun iç ayrıntılarını bilmek zorunda kalmaz (ekrandan, 00:25:00).

### 3.3 Televizyon benzetmesi

Hoca ilkeyi televizyon örneğiyle anlattı. Televizyon izlemek için onun nasıl çalıştığını bilmek gerekmez. LCD bir ekran, her biri kırmızı, yeşil ve mavi bileşenlerden oluşan kristal noktacıkların bir ızgarada dizilmesinden ve bunlara ayrı ayrı gerilim uygulanmasından oluşur. Eski katot ışınlı tüplü televizyonlarda ise arkadaki elektron tabancası ekranın arkasındaki fosfor tabakasını satır satır tarayarak görüntüyü saniyede onlarca kez yeniden oluşturur. Hoca, bu anlatımı dinlerken bile sıkıldığımızı, izlemek için bunların hiçbirini bilmek zorunda olmamamız gerektiğini söyledi.

Bilinmesi gereken tek şey, televizyonun temel işlevlerinin uzaktan kumandayla yürütüldüğü ve kumandadaki birkaç evrensel tuş işaretidir: açma/kapama, kanal değiştirme, ses açma/kısma. Slaytta da belirtildiği gibi, LCD ya da plazma gibi yeni teknolojilerle üretilen televizyonlar için kullanıcının yeniden eğitilmesi gerekmez (ekrandan, 00:25:00). Kullanılan şey iç yapısı bilinmeden kullanılabiliyorsa, ona kara kutu olarak erişiliyor demektir ve kullanımı kolaylaşır.

### 3.4 Borç para benzetmesi

Hoca, teknik olarak tam doğru olmasa da akılda kalıcı olduğu için ikinci bir örnek verdi. Bir öğrenci cüzdanını evde unutmuş ve hocadan borç para istiyor. Hoca parayı verir; öğrenci sonra iade eder ya da etmez. Burada öğrenci, hocanın "borç verme" metodunu çağırmış ve karşılığında bir miktar para almıştır.

Hoca ise kredi kartını ve şifresini öğrenciye vermez. Kart, hocanın mali durumuna doğrudan erişim sağlar. Öğrenci kartı alıp hesaptaki parayı görebilir; kart verilseydi ya fazladan para çekme ayartısı ya da hesabın az olduğunu görüp şaşırma gibi istenmeyen durumlar doğabilirdi. Slayttaki ifadeyle, arkadaşınıza borç verirken ya cüzdanınızı açıp parayı verirsiniz ya da vermezsiniz; maaşınızı ya da PIN numaranızı söylemek zorunda değilsiniz (ekrandan, 00:25:00).

Hoca benzetmenin sınırını da belirtti. Öğrenci ve öğretmen burada farklı sınıflardan nesneler gibi düşünüldüğü için örnek işliyor. İkisi aynı sınıftan nesneler olsaydı, kurala göre birbirlerinin bütün üyelerine istedikleri gibi erişebilirlerdi. Gerçek hayatta bu bir kaos olurdu, ama nesneye yönelik programlamada temel çalışma biçimi budur: farklı türden nesnelerin erişimi kısıtlanabilir, aynı türden nesnelerinki kısıtlanamaz.

### 3.5 Erişim belirteçleri

En temel iki erişim kuralı şunlardır (ekrandan, 00:35:00):

- `public` (kamuya açık): Public üyelere erişim kısıtlaması yoktur. Herhangi bir türden nesne bu üyeye erişebilir.
- `private` (özel): Farklı sınıflardan nesneler bir nesnenin private üyelerine erişemez.

Ek olarak iki kural daha vardır. Slaytta bunlardan bu derste sorumlu olunmadığı yazıyor (ekrandan, 00:35:00):

- `protected`, UML'de `#` ile gösterilir. Kalıtımla ilgili bir kuraldır. Hoca, alt sınıftan nesneler için public, kalıtım hiyerarşisi dışındaki sınıflar için private gibi davrandığını söyledi. Kalıtım doğru kullanılırsa protected üyelere ihtiyaç kalmayacağını, bu yüzden tercih edilmeyeceğini ekledi.
- `package`, UML'de `~` ile gösterilir. Java'ya özgüdür ve ne yazık ki Java'nın varsayılan kuralıdır. Package üyeler aynı paketteki bütün nesneler için public, diğer paketlerdeki sınıfların nesneleri için private gibi davranır. Bir üyenin önüne `public`, `private` ya da `protected` yazılmazsa üye package görünürlüğünde sayılır.

> **Ders sonrası not:** Hoca `protected`'ı "alt sınıflar için public, diğerleri için private" diye özetledi. Slaytta da yazdığı gibi Java'da `protected` üyeler alt sınıfların yanı sıra aynı paketteki bütün sınıflara da açıktır ("visible to package and subclasses", ekrandan, 00:35:00).

### 3.6 Package görünürlüğünün sakıncası

Hoca, package kuralının neden doğru olmadığını açıkladı. Kaynak kod dağıtılırken `.class` dosyaları dağıtılır, istenirse bunlar bir `.jar` paketinde toplanır. Jar paketi oluşturulurken bir komut satırı parametresiyle paket mühürlenmezse, herhangi bir kullanıcı pakete kendi yazdığı bir sınıfın `.class` dosyasını ekleyebilir. Bu sınıf, paketteki sınıfların package görünürlüğünde kalmış üye alanlarına istediği gibi erişebilir ve bütün işi bozabilir. Bu yüzden üye alanlar mutlaka `private` tanımlanır.

> **Hocanın vurgusu:** Üye alanlar her zaman `private` tanımlanır. Üye metotlar çoğunlukla `public` tanımlanır, ama iç yapıyla doğrudan ilgili metotlar `private` yapılır. Hoca bu kurala uyulmamasını ciddi bir hata saydığını belirtti.

### 3.7 Bilgi gizleme kusursuz uygulanamaz

Ne kadar uyulmaya çalışılsa da bilgi gizleme ilkesi her zaman mükemmel biçimde hayata geçirilemez (ekrandan, 00:40:00). Bir nesne başka bir nesnenin metodunu çağırıyorsa, o metot public ve üye alanlar private olsa bile, ikisi arasında bir bağımlılık oluşmuştur. Kullanılan nesnenin kaynak kodunda yapılan değişikliklerin onu kullanan nesnelerde hata ya da istenmeyen yan etki oluşturma olasılığı hiçbir zaman sıfır değildir. Ama ilkeye uyulmasaydı durum çok daha kötü olurdu. İlkeye ne kadar uyulursa, bir değişiklikten etkilenen sınıf sayısı ve dolayısıyla değişikliği tamamlamak için gereken kodlama yükü o kadar azalır. Bunun için üye alanlar private, gerekli erişim metotları public tanımlanır.

## 4. Bir sınıfın UML sınıf şemasında gösterimi

Erişim kuralları da öğrenildikten sonra bir sınıf UML sınıf şemasında bütün ayrıntılarıyla gösterilebilir. Sınıf, üç bölmeli (kompartımanlı) büyük bir dikdörtgendir (ekrandan, 00:35:00):

```text
+------------------------------------------------------------+
| ClassName                                                  |
+------------------------------------------------------------+
| - aPrivateField : TypeOfField                              |
+------------------------------------------------------------+
| + aPublicVoidMethod( )                                     |
| + aPublicMethod( ) : ReturnType                            |
| + aMethodWithOneParameter( param1 : Param1Type )           |
| + manyParameteredMethod( param1 : P1Type, param2 : P2Type )|
+------------------------------------------------------------+
```

- **Üst bölme:** Yalnız sınıf adı yazılır. İleride soyut sınıf ve arayüz gibi kavramlarda buraya bir iki sözcük daha eklenecek, en fazla o kadar.
- **Orta bölme:** Üye alanlar yazılır. Önce erişim kuralı yazılır: `+` public, `-` private. Bilgi gizleme ilkesi gereği üye alanlar her zaman private tanımlandığı için bunlar `-` ile başlar. Hoca, buradaki eksinin PowerPoint ya da Word'deki madde imi olmadığını, "private" anlamına geldiğini vurguladı. Üye alan `alanAdı : alanTürü` biçiminde yazılır; plaka numarası için `- plate : String` gibi. Kodda sıra değişir (önce tür, sonra ad), ama UML'de bu sıra kullanılır. Birden fazla üye alan alt alta yazılır.
- **Alt bölme:** Üye metotlar listelenir. Metotlar genellikle public tanımlanır, çünkü bir nesnenin kullanılabilmesi için en az bir public metodu olmalıdır. Bütün metotları private olan bir nesne anlamsızdır. Ama nesnenin çalışmasına yönelik kritik metotlar çekinmeden private yapılır.

Metotların yazımı şu kurallara uyar:

- Parametre almayan ve bir şey döndürmeyen metotta ad yazılır ve boş da olsa parantezler eklenir: `+ aPublicVoidMethod( )`. Parantezler yazılmazsa, türü belirtilmemiş bir üye alanla karıştırılabilir.
- Parametre almayıp değer döndüren metotta parantezden sonra iki nokta üst üste ve dönüş tipi yazılır: `+ aPublicMethod( ) : ReturnType`.
- Parametre alan metotta parametreler, üye alanlarda olduğu gibi `parametreAdı : parametreTürü` biçiminde parantez içine yazılır. Birden fazla parametre virgülle ayrılır.

## 5. Erişim metotları ve adlandırma gelenekleri

Erişim metotlarına accessor ya da access method da denir. Hoca daha çok "setter ve getter" demeyi tercih ettiğini söyledi. Üye alanın adı `member` ise getter metodu `getMember`, setter metodu `setMember` olarak adlandırılır.

Java'da sınıf adları dışında her şey küçük harfle başlatılır, yalnız sınıf adları büyük harfle başlar. Böylece kaynak kodda büyük harfle başlayan bir ad görüldüğünde onun sınıf adı olduğu hemen anlaşılır. Birden fazla sözcükten oluşan adlarda ikinci sözcükten itibaren her sözcük büyük harfle başlar. Büyük harfler sözcüğün içinde deve hörgücü gibi çıkıntı oluşturduğu için buna camel casing denir.

### 5.1 Car sınıfının tasarımı

Bu kurallarla, ilk derste sözü edilen araba sınıfı tasarlandı (ekrandan, 00:45:00). Arabanın başka hiçbir üyesi olmasa bile, tekil tanımlayıcılık sağlayan bir üye alanı olmalıdır: plaka numarası.

```text
+-----------------------+
| Car                   |
+-----------------------+
| - plate : String      |
+-----------------------+
| + getPlate( ) : String|
| + setPlate( String )  |
+-----------------------+
```

- Üye alan `plate`, private ve `String` türündedir.
- `getPlate` plakayı öğrenmeye yarayan erişim metodudur. Parametre almasına gerek yoktur, çünkü araba kendi plakasını bilir. Plakayı geri döndürdüğü için `: String` yazılır.
- Bir aracın plakası zamanla değişebilir (başka sahibe geçtiğinde ya da başka nedenlerle). Bu yüzden `setPlate` setter metodu eklenir. Yeni plakayı parametre olarak alır. Metodun setter olduğu ve hangi alanı değiştirdiği adından belli olduğu için parametre adı yazılmamıştır. Bu kısa bir gösterimdir. Birden fazla parametre alan metotlarda her parametrenin adı yazılmalıdır.

Slayta göre erişim izinleri kolayca değiştirilebilir (ekrandan, 00:45:00). Plakanın değiştirilmesi istenmiyorsa `setPlate` silinir ya da private yapılır; o zaman başka hiçbir nesne bir arabanın plakasını değiştiremez. Yalnız aynı paketteki sınıfların değiştirebilmesi isteniyorsa `setPlate` package görünürlüğüne çekilir. Hoca bunun tavsiye ettiği bir şey olmadığını, yalnız örnek olsun diye söylediğini belirtti.

## 6. Üyelerin özel durumları: static ve final

Temel slogan şuydu: Her nesne farklı bir bireydir, her nesnenin durum bilgisi kendisine özeldir. Bazı durumlarda bunun aksine davranmak gerekebilir.

### 6.1 static üye alanlar

Aynı türden nesnelerin bile durumu farklıdır. Ancak bazen belli bir türden nesnelerin hepsinin ortak bir alanı paylaşması istenir (ekrandan, 01:05:00). Anahtar sözcük "share", yani paylaşmaktır: `static` "ortak olarak kullanılan" anlamına gelir. Bir üye alanın önüne `static` yazılırsa, bu alan o türden bütün nesneler tarafından ortak kullanılır. Alan bir nesne için değiştirildiğinde, bütün nesneler için değişmiş olur. Bu hem bellek tasarrufu hem mantıksal tutarlılık sağlar.

Slayttaki örnek: her otomobilin dört tekerleği vardır (ekrandan, 01:05:00). Bir araba yarışı oyunu hazırlandığını ve ekranda birden fazla araba çizileceğini düşünelim. Bir tekerleğin kırılması gibi senaryolar oyuna dahil edilmediyse her araba için dört tekerlek çizilir. Veri, en ilgili olduğu nesnede tutulmalıdır; tekerlek sayısı arabalarla ilgili olduğu için `Car` sınıfında yer almalıdır.

Bu alan sıradan bir üye alan olarak konursa, örneğin 4 baytlık bir `int` ya da 2 baytlık bir `short` olarak, yüzlerce araba için yüzlerce ayrı bellek alanı ayrılır ve hepsinde aynı değer saklanır. Bu doğru bir kullanım değildir. Alan `static` yapılırsa tek bir yer ayrılır ve bütün nesneler oraya bakar. Üstelik hiçbir araba nesnesi ötekilerden bağımsız olarak "benim üç tekerleğim var" diyemez.

### 6.2 static üye metotlar

Önceki derste iki farklı insan nesnesine adları sorulduğunda farklı yanıtlar alınmıştı. Ama bazen aynı türden bütün nesnelerin ortak bir davranışı paylaşması istenir. Bu durumda ilgili üye metot `static` tanımlanır.

Hoca iki benzetme yaptı. Birincisi, bir askeri okulda yoklama yapılırken belli bir numara okunduğunda bütün öğrencilerin ayağa kalkıp aynı cevabı vermesi geleneğidir. İkincisi eski bir Türk filminden: Bizans zindanındaki bütün Osmanlı esirleri, gardiyanın "Karamurat kim?" sorusuna asıl kişiyi ele vermemek için "Karamurat benim" diye cevap verir. Aynı mesaja, aynı metot çağrısına, hepsi aynı cevabı verir.

### 6.3 static üyelere sınıf üzerinden erişim

Static bir üye (alan ya da metot) o sınıfın bütün nesneleri tarafından paylaşıldığına göre, ona nesne üzerinden erişmek gerekmez. Static üyeler sınıfa bağlıdır, nesneden bağımsız gibi düşünülebilir. Her nesne için ayrı yer ayrılmaz; eşleştirme sınıfın bellekteki kodu üzerinden yapılır. Bunun koddaki karşılığı, static üyelere `SınıfAdı.üyeAdı` biçiminde erişilebilmesidir (ekrandan, 01:05:00).

### 6.4 final üye alanlar

`static` "ortak kullanım", `final` ise "bir kez değer atanır, sonra değiştirilemez" demektir. Hoca, Türkçeye çevrilince ("durağan", "son") bu iki sözcüğün karıştığını, anlamların akılda böyle kalmasını istediğini söyledi.

Normalde bir nesnenin üye alanları setter metotlarıyla istenildiği zaman, istenildiği kadar değiştirilir. Ama bazen bir alanın değerinin sabit kalması istenir (ekrandan, 01:15:00). Tekil tanımlayıcıların değiştirilmesi çoğu zaman istenmez: plaka değişebilir, ama öğrenci numarası, personelin sicil numarası ya da T.C. kimlik numarası bir kez atandıktan sonra değişmez. Böyle bir alan tanımlanırken `final` sözcüğü yazılır.

Final bir alana yalnız bir kez değer atanabilir. Bu atama genellikle nesne ilk oluşturulduğunda, yani kurucu (constructor) metotta yapılır. Slayttaki örnek şasi numarasıdır: araba fabrikadan çıkarken şasi numarası kasaya kazınır ve sonradan değiştirilemez (ekrandan, 01:15:00).

### 6.5 final üye metotlar

Final üye metotların anlamını açıklamak için kalıtımı bilmek gerekir. Hoca, bilenler için kısaca söyledi: final metotlar yeniden tanımlanamaz (override edilemez). Konu kalıtımda ayrıntılı işlenecek.

### 6.6 final ve static birlikte, UML gösterimi

Bir üye hem final hem static olabilir. Kullanım amaçları farklı olduğu ve birbiriyle çelişmediği için ikisinden yalnız birinin seçilmesi gerekmez.

UML sınıf şemasında üye alan `ad : Tür` biçiminde yazıldıktan sonra küme parantezi içinde özel durum belirtilir: `{final}`, `{static}` ya da ikisi birlikteyse `{final, static}`. Metotlarda da dönüş tipinden sonra aynı biçimde yazılır. Buradaki küme parantezleri metot gövdesi değildir. Hoca, standardı belirleyenlerin metot gövdesi için kullanılan bir karakteri bu iş için seçmesini pek anlamlı bulmadığını, ama standardın böyle olduğunu söyledi.

<!-- BELİRSİZ: Bu gösterimin anlatıldığı slayt hazır karelerde yer almıyor; gösterim altyazıdan aktarıldı. -->

## 7. Kurucu ve sonlandırıcı metotlar

### 7.1 Kurucu metot

Kurucu (constructor) metotlar çok özel metotlardır. Bir nesne oluşturulacağı zaman programcı tarafından açıkça çağrılırlar (ekrandan, 01:25:00). Görevleri, nesnenin üye alanlarına ilk değerlerini atamaktır. Slaytta da yazdığı gibi derste kuruculara özel bir ilgi gösterilecek: varsayılan kurucuyla yetinilmeyecek, her sınıfa kurucu kodlanacak.

> **Hocanın vurgusu:** Bir sınıfın UML şemasında kurucu metot gösterilmemiş olabilir; şemalarda bazı ayrıntılar kasten gizlenebilir. Ama her sınıfta mutlaka bir kurucu bulunmalıdır. Nesnelerin bir tekil tanımlayıcısı olacağı ve tekil tanımlayıcısı olmayan bir nesne oluşturmak anlamsız olduğu için, kurucu bu tanımlayıcıyı parametre olarak almalıdır. Sınıfın kodu yazılırken bu kurucu şemada olmasa bile eklenmelidir.

Türkçe kaynaklarda constructor için üç çeviri görülür: ilklendirici, yapılandırıcı ve kurucu. "İlklendirici" adı, kurucunun en önemli görevi olan ilk değer atamasından gelir. Hoca "kurucu"yu tercih ettiğini söyledi; "constructor" ile "kurucu" benzer seslerle başladığı için daha doğal geliyor. "Yapılandırıcı"ya ise çok sıcak bakmadığını belirtti: bir nesne bir kez kurulur, ama sonra normal metotlarla durumu değiştikçe "yapılandırılmaya" devam edebilir.

### 7.2 Sonlandırıcı metot ve atık toplayıcı

Sonlandırıcı (finalizer) metot, bir nesne bellekten tamamen silineceği zaman Java sanal makinesi tarafından örtük olarak çağrılan metottur (ekrandan, 01:25:00). Kurucu kodda `new ...` yazılarak çağrılır, sonlandırıcı ise kaynak kodda çağrılmaz. Çünkü Java'da bellek yönetimi Java sanal makinesine bırakılmıştır.

C'de ve veri yapıları dersinde `malloc` ile dinamik bellek yönetimi yapılıyordu. Java'da bunu programcı yapmaz. Bir ağaç ya da bağlı liste yapısına istenildiği kadar eleman eklenebilir, gerekli bellek ayırma işlemlerini JVM otomatik yapar. Nesnelerin silinmesi de otomatiktir ve JVM bir nesneyi silerken sonlandırıcısını çağırır. Bir sınıfa sonlandırıcı yazılacaksa adı `finalize` olur; parametre almaz ve bir şey döndürmez: `public void finalize() { ... }`.

Hoca, sonlandırıcının çalıştığını bir deneyle görmeye çalışmanın kolay olmadığını söyledi. JVM çalışırken arka planda ayrı bir iş parçacığında (thread) atık toplayıcı (garbage collector) çalışır. Atık toplayıcı, artık hiçbir referansın göstermediği nesneleri hemen silmez, bir tabloda "silinebilir" olarak işaretler. Gerçek silme işlemi, uygulamaya ayrılan bellek azalmaya başlayınca yapılır. Hoca, varsayılan olarak bir Java uygulamasına 256 MB ayrıldığını, birkaç kilobaytlık nesnelerle bu sınıra yaklaşmak için yüz binlerce nesne oluşturmak gerektiğini söyledi. Bellek yönetimi programcının sorumluluğunda olmadığı için slaytta da yazdığı gibi sonlandırıcılar derste daha fazla işlenmeyecek.

> **Ders sonrası not:** Güncel JVM'lerde varsayılan en büyük yığın (heap) boyutu sabit 256 MB değildir; büyük olasılıkla fiziksel belleğin bir kesri (genellikle dörtte biri) olarak belirlenir ve `-Xmx` seçeneğiyle değiştirilir.

> **Ek bilgi (derste anlatılmadı):** `finalize` metodu Java 9'dan itibaren kullanımdan kaldırılmış (deprecated) olarak işaretlenmiştir. Ne zaman çağrılacağı, hatta çağrılıp çağrılmayacağı garanti edilmediği için kaynak temizleme işlerinde `try-with-resources` gibi yöntemler önerilir.

## 8. Nesnenin tanımlanması ve ilklendirilmesi

### 8.1 Kurucu kuralları

Kurucu metotların kuralları şunlardır (ekrandan, 01:30:00):

- **Public olurlar.** Kurucu private olursa o sınıftan nesne oluşturulamaz. Nesneye yönelik programda her şey nesnelerin metotlarının çağrılmasına dayandığı için, kendisinden nesne oluşturulamayan bir sınıfın çoğu zaman anlamı yoktur. Hoca, private kurucunun anlamlı olduğu niş durumlar bulunduğunu ama bu derste onlara girilmeyeceğini söyledi.
- **Adları sınıf adıyla aynıdır.** Bir metodun kurucu olarak algılanması için adının sınıf adıyla aynı olması gerekir. Bu yüzden kurucu adları büyük harfle başlar.
- **Return ve dönüş tipi yoktur.** Kurucu bir nesne oluşturmak için kullanılsa da gövdesinde `return` kullanılmaz ve kurucuya dönüş tipi yazılmaz, `void` bile yazılmaz. Yalnız `public`, sınıf adı ve parantez içindeki parametreler yazılır.
- **Final alanlara değer atamak için en uygun yerdir.**
- **`new` anahtar sözcüğüyle çağrılırlar.**

Slayttaki örnek:

```java
kitt = new Car();
```

Burada `kitt`, daha önce bir yerde `Car kitt;` biçiminde tanımlanmış bir referanstır (belki bir üye alan). Eşittir işaretinin sağında `new` ile kurucu çağrılır. Sınıf adı büyük harfle başlar ve bu çağrı hiçbir parametre almayan varsayılan kurucuyu çağırır.

### 8.2 İlklendirme (instantiation)

Bir nesneyi tanımlamak onu kullanmak için yetmez, kurucusu çalıştırılarak ilklendirilmesi (örneğinin oluşturulması, instantiation) gerekir (ekrandan, 01:35:00).

`kitt = new Car();` çağrısının UML sıralama şemasındaki gösterimi şöyledir:

```text
        +----------+
        | kitt:Car |      (altı çizili)
        +----------+
             :
    new      :
  ---------->[ ]        <- kurucu çalışıyor (ince dikdörtgen)
             [ ]
  <- - - - - [ ]        <- oluşturulan nesne geri döner
             :
```

Nesnenin adı `kitt`, türü `Car`'dır ve altı çizilidir. Kurucunun adı her zaman sınıf adıyla aynı olduğu için, çağrı okunun üstüne yalnızca `new` yazılır. Kurucu çalışır ve oluşturulan nesne geri döner.

### 8.3 Referansın tanımlandığı yer ve kapsam

`kitt` nesnesinin nerede tanımlandığına göre iki olasılık vardır (ekrandan, 01:35:00):

```java
// Kod gösterimi 1: üye alan olarak
public class AClass {
    private Car kitt;

    someMethod( ) {
        kitt = new Car();
    }
}

// Kod gösterimi 2: geçici nesne/değişken olarak
public class AnotherClass {
    someMethod( ) {
        Car kitt = new Car();
    }
}
```

Birinci gösterimde `kitt` üye alan olarak (private) tanımlanmış ama henüz ilklendirilmemiştir. Bir nesne ilklendirilmeden kullanılamaz. Sınıfın bir metodunda `kitt = new Car();` komutu verildikten sonra `kitt.metotAdi()` biçiminde kullanılabilir.

İkinci gösterimde `kitt` bir metodun içinde geçici bir nesne olarak tanımlanmış ve tanımlandığı satırda ilklendirilmiştir. İstenseydi tanım ve ilklendirme iki ayrı satırda da yazılabilirdi.

Burada yapısal programlamadaki kapsam (scope) kavramı hatırlatıldı: bir değişkenin geçerli olduğu aralık. Birinci gösterimde `kitt` bir üye alan olduğu için, `AClass` türünden ait olduğu nesne yaşadığı sürece bellekte geçerlidir. İkinci gösterimde ise `kitt` yalnız `someMethod` çalıştığı sürece anlam taşır. Metot bitince referans geçersiz olur, atık toplayıcı nesneyi silinebilir olarak işaretler. Bellek tükenmeye yüz tutana kadar nesne bir kenarda kalır ama artık ona erişilemez.

## 9. Varsayılan kurucu ve aşırı yükleme

### 9.1 Varsayılan kurucu

Hiç parametre almayan kurucuya varsayılan kurucu (default constructor) denir. Sınıfa hiç kurucu kodlanmazsa bir varsayılan kurucu otomatik eklenir. Bu kurucu kaynak koda yazılmaz, yalnız bayt koda eklenir ve programcıdan bağımsız işleri, örneğin nesne için bellekte yer ayrılmasını yapar.

> **Ders sonrası not:** Hoca varsayılan kurucuyu Java sanal makinesinin eklediğini söyledi. Varsayılan kurucuyu derleme sırasında derleyici (`javac`) bayt koda ekler, çalışma sırasında JVM eklemez.

Varsayılan kurucu bu dersin işine yaramaz. Mantıklı her problem örneğinde nesnelerin tekil tanımlayıcıları ya da belirli alanların ilk değerleri olması gerekecek. Bu yüzden derste her zaman bir ya da daha fazla parametreli kurucu yazılacak. Parametreli bir kurucu kodlandığında otomatik varsayılan kurucu eklenmez. Böylece nesne oluştururken programcının yazdığı kuruculardan birinin çağrılması zorunlu hale gelir. Arka plandaki bellek yönetimi işleri yine otomatik yapılır; kurucu yazmak bunları da yazmayı gerektirmez.

### 9.2 Kurucu ve metot aşırı yükleme

Bir sınıfta birden fazla kurucu olabilir, ama bunların farklı türde ya da sayıda parametre alması gerekir. Aynı sayıda ve aynı türde parametre alan iki metot, kurucu olsun ya da olmasın, tanımlanamaz. Aynı adlı ama farklı parametre listesine sahip birden fazla metot ise tanımlanabilir.

Birden fazla kurucu kodlanmasına constructor overloading denir. Hoca "overload" sözcüğünü "aşırı yükleme" yerine "çoklu metot tanımlama" diye çevirmeyi tercih ettiğini, çünkü ortada bir aşırılık olmadığını söyledi. Aşırı yükleme yalnız kurucular için değil, normal üye metotlar için de yapılabilir.

## 10. Denetim akışı ve main metodu

### 10.1 Denetim akışı

Denetim akışı (control flow), program komutlarının yürütülme sırasıdır (ekrandan, 01:40:00). Normalde komutlar yazıldıkları sırayla yürütülür, ama `if` ile dallanmalar, `for` ve `while` gibi döngülerle tekrarlar yapılarak akış karmaşıklaşır; algoritmaları kodlamak için de bu gereklidir. Slayta göre komutların yazılma sırası ile yürütülme sırası aynı olmak zorunda değildir ve özellikle nesneye yönelik programlamada bu iki sıra neredeyse her zaman farklıdır. Bir sınıfta metotların hangi sırayla yazıldığı önemli değildir, önemli olan çağrılma sıralarıdır. Neyse ki akışın başlangıç noktasını belirlemek kolaydır.

### 10.2 main metodu

C dilinde başlangıç noktası `main` fonksiyonuydu. Nesneye yönelik programlamada da başlangıç noktası `main` metodudur (ekrandan, 01:45:00). Herhangi bir sınıfa `main` metodu eklenebilir. Bir projede ya da pakette `main` içeren birden fazla sınıf olabilir. Eclipse gibi bir IDE'de hangi sınıfa sağ tıklanıp "Run As > Java Application" denirse, o sınıfın `main` metodu çağrılır.

`main` metodunun imzası şöyledir:

```java
public static void main(String[] args)
```

- **public:** Private olsaydı anlamı olmazdı. Java sanal makinesi ya da başka bir kod bu metodu çağırabilmelidir ki akış başlayabilsin.
- **static:** Program yeni başlarken henüz hiçbir nesne oluşturulmamıştır. Oysa hep nesnelerin metotları çağrılacak. Bu bir yumurta-tavuk sorunudur. Static metotlar nesne üzerinden değil sınıf üzerinden çağrılabildiği için bu kısır döngü kırılır.
- **void:** Bir şey döndürmez. C'deki gibi bir çıkış kodu döndürmeye gerek yoktur. Bir sorun olursa bu, ileriki haftalarda işlenecek istisna yönetimiyle (exception handling) belirtilir. Hoca bunu bir kısıtlama değil, bir kolaylık olarak görmek gerektiğini söyledi.
- **String[] args:** Her biri bir `String` nesnesi olan argümanlar dizisidir. Yapısal programlamadaki gibi, program komut satırından çalıştırılırken adından sonra verilen parametrelerin her biri bu dizinin bir elemanı olur. Eleman sayısının ayrıca verilmesine gerek yoktur, çünkü Java'da `diziAdi.length` ile dizinin boyu öğrenilir.

Slayta göre `main` metodunun görevi ilk nesneleri oluşturmak ve programın yürütülmesini başlatmaktır. Nesneye yönelik bir program, nesneler arasında gönderilen mesajlardan oluşur. Bir sınıfta `main` metodunun bulunması, bu metodun her zaman kullanılacağı anlamına gelmez.

Blok ya da gövde, birden fazla komut içeren ve küme parantezleri arasında gösterilen kod parçasıdır: sınıf bloğu, metot bloğu, döngü bloğu, `if` bloğu gibi.

## 11. Eclipse'te ilk bütüncül örnek: Car sınıfı

### 11.1 Proje ve paket

Hoca hazır kodu göstermek yerine önce sınıf şemasını birlikte tasarlayıp sonra koda dökmeyi tercih etti. Eclipse'te "File > New > Java Project" ile yeni bir proje oluşturdu ve çalışma dizini (workspace) için varsayılan konumu bıraktı. Eclipse bu konumu kullanıcının ev dizininde açar. JRE olarak kurulu JDK (sürüm 15) seçili kaldı. Komut satırında `javac -version` yazılarak kurulu sürüm görülebilir. Modül bilgisi dosyasının (`module-info`) oluşturulmasına gerek olmadığı, çok modüllü bir çalışma yapılmayacağı söylendi. Kaynak dosyaların tutulduğu `src` klasörü altında `hafta02` adında bir paket oluşturuldu (ekrandan, 02:05:00).

### 11.2 Sınıf şeması

Tasarlanan şema şöyledir (ekrandan, 02:05:00):

```text
+------------------------------+
| Car                          |
+------------------------------+
| - plate : String             |
+------------------------------+
| + Car( plateNr : String )    |
| + getPlate( ) : String       |
| + setPlate( String )         |
| + introduceSelf( )           |
| + main( String[ ] )          |
+------------------------------+
```

- Tek üye alan, tekil tanımlayıcı olan plaka: private, `String` türünde.
- Kurucu metot: adı sınıfla aynı, public. Atanacak plaka numarasını `plateNr : String` parametresiyle alır.
- Getter `getPlate`: parametre almaz, plakayı `String` olarak döndürür.
- Setter `setPlate`: yeni plakayı `String` parametre olarak alır. Kurucudaki gibi parametre adı da yazılabilirdi, ama metodun adından anlamı belli olduğu için yazılmadı.
- `introduceSelf` ("kendini tanıt"): nesnenin ekrana kendisi hakkında bilgi yazmasını sağlar. Kendi bilgilerini yazacağı için parametre almaz.
- `main`: programın başlangıç noktası, `String` dizisi parametre alır. Hoca, şemada `{static}` yazılmasa da `main`'in static olduğunun herkesçe bilindiğini söyledi.

### 11.3 Sınıfın kodlanması

Paketin üstüne sağ tıklanıp "New > Class" ile `Car` sınıfı oluşturuldu. Eclipse `main` metodunu otomatik oluşturma seçeneği sunsa da hoca bunu kullanmadı ve metotları elle yazmayı alışkanlık edinmeyi önerdi, çünkü kod kağıt üzerinde de yazılabilmelidir. Eclipse `package hafta02;` satırını ve `public class Car { }` gövdesini kendisi ekledi.

Üye alan yazılırken kodda önce tür sonra ad gelir: `private String plate;`. Kurucu public'tir, dönüş tipi yazılmaz, adı sınıf adıdır, `String plateNr` parametresini alır ve gövdesinde parametreyi üye alana atar: `plate = plateNr;`. Getter metodu `public String getPlate( )` imzasıyla yazılır ve `return plate;` ile plakayı döndürür. Setter metodu bir şey döndürmediği için `void`'dir.

### 11.4 this anahtar sözcüğü

Setter yazılırken parametrenin adı da `plate` verildi ve gövdeye `plate = plate;` yazıldı. Eclipse bu satırı sarı bir uyarı işaretiyle ve sarı tırtıklı alt çizgiyle işaretledi. Hoca renklendirmeye de dikkat çekti: üye alan olan `plate` mavi, parametre olan `plate` ise düz renkteydi ve eşitliğin iki tarafında da düz renk vardı (ekrandan, 02:15:00).

Sorun şudur: Bilgisayarlar akıllı aletler değildir, her şeyin tek tek anlatılması gerekir. Derleyici, `plate` adını görünce en içteki, koda en yakın tanıma, yani parametreye bakar. Böylece parametrenin değeri yine parametrenin üstüne atanır ve üye alan olan `plate`'e hiçbir değer atanmaz.

Bunu çözmek için `this` kullanılır. `this`, metodu çağrılan nesneyi gösteren özel bir referanstır. `main` içinde bir ya da birkaç araba nesnesi oluşturulup `setPlate` çağrıldığında, metodun içindeki `this` o çağrıyı alan nesnedir. `this.plate` de "metodu çağrılan bu nesnenin `plate` üye alanı" anlamına gelir, çünkü gösterim `nesne.üye` biçimindedir.

```java
public void setPlate( String plate ) {
    this.plate = plate;
}
```

Artık eşitliğin solundaki `this.plate` üye alanı, sağdaki `plate` ise parametreyi gösterir ve parametre olarak gelen bilgi üye alana yazılır. Hoca, kurucuda bu sorunu bilerek yaşamadığını açıkladı: işi basitten başlatıp adım adım karmaşıklaştırmak için kurucuda parametre adını (`plateNr`) alan adından farklı seçmişti. Bu yüzden orada sıradan bir atama yeterli oldu. Ad aynılığı varsa üye alanı belirtmek için mutlaka `this.` yazılmalıdır.

**Soru:** Aynı şeyi kurucuda da yapabilir miyiz?
**Cevap:** Evet. Kurucu ya da herhangi bir metotta parametre adıyla üye alan adı aynıysa, üye alanın başına `this.` yazılarak ikisi ayırt edilir.

### 11.5 introduceSelf ve System.out.println

`introduceSelf` public ve `void` bir metottur, ekrana yazı yazar. Hoca bu noktada `System.out.println` ifadesini çözümledi:

- `System` büyük harfle başladığı için bir sınıf adıdır. Eclipse'te üzerine gelindiğinde bunun `java.lang` paketindeki `System` sınıfı olduğu, yararlı alan ve metotlar içerdiği, ilklendirilemeyeceği ve standart giriş, standart çıkış ve hata çıkışına erişim sağladığı yazıyor. Sınıf, Java'nın ilk sürümünden beri vardır.
- Metotlar nesneler üzerinden çağrılır, dolayısıyla `out` bir nesnedir. Sınıf adından sonra `.out` yazılabildiğine göre `out`, `System` sınıfının **static** bir üye alanıdır; nesne üzerinden değil sınıf adı üzerinden erişilmiştir. Bu nesne standart çıkışla, yani komut satırıyla ilişkilidir.
- `out` nesnesinin `print` ve `println` metotları vardır. `print` parametre olarak aldığı içeriği yazar. `println` ise içeriği yazdıktan sonra bir satır sonu karakteri basar, böylece sonraki çıktı alt satırdan devam eder.

Önce `"My license plate is " + this.plate` yazıldı (ekrandan, 02:20:00). Hoca, plakanın dört farklı biçimde eklenebileceğini söyledi: `plate`, `this.plate`, `getPlate()`, `this.getPlate()`. Bir nesne kendi üye alanına kendi metotlarının içinden istediği gibi erişebilir. `introduceSelf` içinde `plate` adında başka bir parametre ya da yerel değişken olmadığı için `this.` yazmak gerekmez ama yazmanın sakıncası da yoktur. Dört biçimin birbirine göre bir üstünlüğü yoktur. Hoca, sonra çizilecek sıralama şemasında ayrıntı göstermek için getter'lı biçimi seçti (metot olduğu için parantezlerin unutulmaması gerektiğini de hatırlattı).

**Soru:** Plakayı `set` ile her değiştirdiğimizde yeni plakayı döndürecek, değil mi?
**Cevap:** Evet. `main` içinde araba belli bir plakayla oluşturulacak, kendini tanıtacak, sonra plakası değiştirilecek ve yeniden kendini tanıttığında yeni plakası görülecek.

### 11.6 main metodu ve ilk çalıştırma

`main` metodunun imzası yazılırken hoca dizi gösterimine değindi: C gösteriminde köşeli parantezler dizi adından sonra yazılır (`String args[]`), Java ise köşeli parantezlerin dizi adının solunda (`String[] args`) yazılmasına da izin verir. İkisi de geçerlidir.

`main` içinde önce bir `Car` nesnesi tanımlanıp ilklendirildi. Nesneye `aCar` adı verildi. Kurucu bir `String` parametre beklediği için `new Car()` yazmak hata verir: parametreli bir kurucu yazıldığı için varsayılan kurucu artık otomatik eklenmez. Hoca, sınıfa varsayılan kurucu eklenmemesi gerektiğini, çünkü her arabanın bir plakası olması gerektiğini ve bunu zorlamanın en doğru yolunun bütün kurucuların plaka almasını sağlamak olduğunu vurguladı. Kullanıcıdan girdi alma henüz görülmediği için plaka elle yazıldı. Tanım ve ilklendirme iki satırda da (`Car aCar;` ve `aCar = new Car(...)`) yazılabilirdi. Ardından `introduceSelf` çağrıldı, plaka `setPlate` ile değiştirildi ve `introduceSelf` yeniden çağrıldı. Eclipse'in otomatik tamamlama listesinde `finalize` metodu da görünüyordu, ama hoca onun programcı tarafından değil atık toplayıcı tarafından çağrıldığını hatırlattı.

Sınıfın bu aşamadaki tam kodu (ekrandan, 02:25:00 ve 02:35:00):

```java
package hafta02;

public class Car {
    private String plate;

    public Car( String plateNr ) {
        plate = plateNr;
    }
    public String getPlate( ) {
        return plate;
    }
    public void setPlate( String plate ) {
        this.plate = plate;
    }
    public void introduceSelf() {
        System.out.println("My license plate is " + this.getPlate());
    }
    public static void main(String args[]) {
        Car aCar = new Car("34 RA 440");
        aCar.introduceSelf();
        aCar.setPlate("06 ANK 06");
        aCar.introduceSelf();
    }
}
```

"Run As > Java Application" ile çalıştırılınca çıktı şöyle oldu (ekrandan, 02:25:00):

```text
My license plate is 34 RA 440
My license plate is 06 ANK 06
```

Araba önce `34 RA 440` plakasıyla oluşturuldu ve kendini öyle tanıttı. Sonra plakası değiştirildi ve ikinci tanıtımda yeni plakasını gösterdi. Bu kod, ajan tarafından `java` komutunun tek dosya kaynak kodu modunda çalıştırıldı ve aynı çıktıyı verdi.

**Soru:** `Car aCar = new Car(...)` satırında `aCar`'ın solundaki `Car` ile `new`'den sonraki `Car` karıştı. Hangisi ne?
**Cevap:** Tanım her zaman "tür ve ad" biçimindedir. Geçici bir değişken tanımlarken `int i` yazıldığında `int` türdür, `i` addır. Burada da soldaki `Car` nesnenin sınıfı (türü), `aCar` nesnenin adıdır. Kurucunun adı sınıf adıyla aynı olmak zorunda olduğu için kurucunun adı da `Car`'dır. Kurucu `new` ile çağrıldığı için `new`'den sonraki `Car`'ın kurucu olduğu anlaşılır; ayrıca parantez açılıp parametre verilmesi de bunun bir metot çağrısı olduğunu gösterir. Verilen parametre, kurucunun beklediği `String` parametreye aktarılır. Nesne adı serbestçe seçilebilir, ama alan, metot ve nesne adları uzun da olsa anlamlı olmalıdır, kod okunurken ne olduğu kolayca anlaşılmalıdır. Hoca bu yüzden `c` gibi bir ad yerine `aCar` adını seçtiğini söyledi. Slaytlardaki `kitt` adı da konuşan, yapay zekalı bir arabanın yer aldığı eski bir dizinden gelmektedir.

**Soru:** 18. satırı (main metodunun imzasını) açıklayabilir misiniz?
**Cevap:** Programın bir başlangıç noktası olmalıdır. C'de bu `main` fonksiyonuydu. Java'da da bir sınıfa bu imzayla `main` eklenip o sınıf çalıştırıldığında yürütme `main`'in ilk komutuyla başlar. `public`, her türden nesnenin, JVM'nin ya da başka bir kodun bu metodu çağırabilmesi içindir. `static`, ortak kullanım demektir: static bir metot, hangi nesne üzerinden çağrıldığından bağımsız olarak hep aynı davranır. Farklı `Car` nesnelerinin `getPlate` ve `introduceSelf` metotları farklı sonuç verir, çünkü plakaları farklıdır. Bu yüzden static metotların içinde (static olmayan) üye alanlar doğrudan kullanılamaz; hoca ayrıntısının sonra konuşulacağını söyledi. Ayrıca program başlarken hiçbir nesne yoktur. Projede yalnız `Car` sınıfı vardır ve varsayılan kurucusu da yoktur; `main` bir nesne üzerinden çağrılsaydı bu nesne nasıl oluşturulacaktı? Bu yumurta-tavuk açmazını kırmak için `main` static tanımlanmıştır. `void`, bir şey döndürmediği anlamına gelir. Bir hata olursa ya bir istisna (exception) oluşturulur ya da ekrana bir açıklama yazılıp `return` ya da `System.exit` ile çıkılır. Metodun adı C'de olduğu gibi `main`'dir. `args` ise komut satırı parametreleridir.

Hoca `args`'ı iki örnekle somutlaştırdı. Bir eklentisi sorun çıkaran bir tarayıcı, kısayolunun hedefine güvenli kip parametresi eklenerek o kipte başlatılabilir; uygulama açılırken bu parametreye bakar ve gereğini yapar. Benzer biçimde komut satırında `javac -version` yazıldığında derleyici bir şey derlemeye çalışmaz, yalnız sürümünü yazar. Yalnız `javac` yazıldığında ise kullanım biçimini listeler: önce seçenekler, sonra derlenecek kaynak dosyaların adları. Program adından sonra boşlukla ayrılarak yazılan her sözcük `args` dizisinin bir elemanı olur.

## 12. Örneğin çeşitlendirilmesi: null, durum eşitliği ve nesne aynılığı

### 12.1 İkinci bir nesne

`main` metodunun sonuna `anotherCar` adlı ikinci bir `Car` nesnesi `35 İZ 35` plakasıyla eklendi ve kendini tanıtması sağlandı. Çıktının üçüncü satırında ikinci araba kendi plakasını yazdı. Eclipse'te en son çalıştırılan sınıfı yeniden çalıştırmak için doğrudan "Run" düğmesine basılabilir. Ardından tanım ve ilklendirme iki satıra ayrıldı ve yine düzgün çalıştığı görüldü.

### 12.2 İlklendirilmemiş nesne ve NullPointerException

Hoca, bir nesnenin kurucusu çağrılmadan kullanılamayacağını göstermek için ilklendirme satırını yorum satırı yaptı. Derleyici bunu hemen yakaladı: `anotherCar` yerel değişkeninin ilklendirilmediğini söyleyen bir derleme hatası verdi ve program çalıştırılmadı. Hoca, Eclipse'in eski sürümlerinde belki bunun çalıştırılabileceğini söyledi.

Sonra tanım `Car anotherCar = null;` olarak değiştirildi ve derleme hatası kalktı. Hoca burada önemli bir bilgi verdi: ilklendirilmemiş nesne referanslarının değeri `null`'dur ve bir nesnenin kurucusu çağrılarak ilklendirilip ilklendirilmediği, değerinin `null` olup olmadığına bakılarak sınanır.

Kurucu çağrılmadan program çalıştırıldığında ilk iki satır (aCar'ın plaka değişikliği öncesi ve sonrası) yazıldı, ama sonra kırmızı yazılarla bir istisna (exception) oluştu. Java terminolojisinde aykırı duruma istisna denir. Çıktı şöyleydi (ekrandan, 02:40:00):

```text
My license plate is 34 RA 440
My license plate is 06 ANK 06
Exception in thread "main" java.lang.NullPointerException: Cannot invoke "hafta02.Car.introduceSelf()" because "anotherCar" is null
        at hafta02.Car.main(Car.java:25)
```

<!-- BELİRSİZ: İstisna satırının sonu karede ekran dışına taşıyor; "is null" kısmı altyazıdaki anlatımdan ("aslında null") tamamlandı. -->

`main` iş parçacığında (thread) bir `NullPointerException` oluştu. Hoca, her istisnanın aslında bir sınıf olduğunu, bu istisnanın `java.lang` paketinde bulunduğunu ve kendi istisnalarımızı oluşturmayı ileride göreceğimizi söyledi. Mesaj, `Car` sınıfının `introduceSelf` metodunun çağrılamadığını, çünkü `anotherCar`'ın `null` olduğunu söylüyor. İstisna oluştuğu anda program akışı sonlandı ve kalan komutlar yürütülmedi. Mesaj, istisnanın 25. satır çalıştırılırken oluştuğunu da gösteriyor. Asıl kaynak ise kurucunun çağrılmadığı 23-24. satırlardır. İlklendirme satırı geri açılınca nesne önce `null` olsa da sonra ilklendirildiği için sorun kalmadı ve ikinci araba plakasını gösterebildi.

### 12.3 Durum eşitliği

Hoca, iki arabanın plakasını eşitlemenin doğru bir şey olmadığını ama yapılabileceğini gösterdi (ekrandan, 02:45:00):

```java
anotherCar.setPlate(aCar.getPlate());
```

Burada `aCar`'ın plakası alınıp `anotherCar`'a atanır. Aynı plakalı iki nesne oluşur. Buna rağmen `aCar` ve `anotherCar` bellekte farklı nesnelerdir: durum bilgileri aynıdır ama nesneler ayrıdır. Bu yüzden birinin plakası sonradan değiştirilirse öteki etkilenmez. Hoca bunu göstermek için `aCar`'ın plakasını ayrıca değiştirdi; iki araba kendini tanıttığında farklı plakalar göründü. Sonra bu satır kaldırılarak iki plaka yeniden aynı bırakıldı.

İki nesnenin farklı olduğunu göstermek için bir kesme noktası (breakpoint) konup program hata ayıklama (debug) kipinde çalıştırıldı. Eclipse, izlenecek değişkenler eklenmeden o anda geçerli nesneleri "Variables" panelinde gösterdi (ekrandan, 02:45:00):

```text
Name            Value
args            String[0]  (id=20)
aCar            Car        (id=21)
  plate         "06 ANK 06" (id=28)
anotherCar      Car        (id=23)
  plate         "06 ANK 06" (id=28)
```

`aCar` için kimlik 21, `anotherCar` için 23 görünüyor; yani bunlar farklı nesneler. `args` dizisi de ayrı bir nesnedir. Hoca, bu kimlikleri Eclipse'in kendisinin verdiğini söyledi. Nesnenin üstüne tıklandığında `hafta02.Car@11438d26` gibi bir değer görünür. Bellekteki farklı nesneler için bu onaltılık değerler farklıdır. İki nesnenin `plate` alanlarının kimlikleri ise aynıdır (28): her iki alan bellekteki aynı `String` nesnesini göstermektedir, çünkü plaka doğrudan diğer arabadan alınıp atanmıştır.

> **Ders sonrası not:** Hoca onaltılık değerin JVM'nin atadığı evrensel tekil bir kimliğin (UUID) özet fonksiyonundan geçirilmesiyle elde edildiğini söyledi. Java nesnelerinin böyle bir UUID'si yoktur. `Car@11438d26` biçimindeki değer, `Object.toString()`'in ürettiği "sınıf adı @ `hashCode()` değerinin onaltılık yazımı"dır. Varsayılan `hashCode` farklı nesneler için genellikle farklıdır, ama bu kesin olarak garanti edilmez.

### 12.4 Nesne ataması ve nesne aynılığı

Sonra hoca nesne atamasını gösterdi:

```java
anotherCar = aCar;
```

Bu satır, `aCar` nesnesinin tamamını `anotherCar` referansına atar. Artık bellekte yalnız bir nesne vardır, ama onu gösteren iki referans (işaretçi) bulunur. Birinde yapılan değişiklik ikisini birden etkiler, çünkü ikisi de bellekte aynı yeri gösterir. `aCar.setPlate("35 İZ 35");` yazılıp iki araba kendini tanıttığında ikisi de `35 İZ 35` yazdı. Burada durum eşitliği değil, iki referansın aynı nesneyi göstermesi söz konusudur. Debug kipinde de iki referansın aynı kimliğe sahip olduğu görüldü.

Hoca iki kavramı adlandırdı: önceki halde **durum eşitliği** (object state equality), bu halde ise **nesne aynılığı** (object identity) vardır.

### 12.5 == ile karşılaştırma

Son olarak iki referansın aynı nesneyi gösterip göstermediği bir `if` ile sınandı:

```java
if (aCar == anotherCar)
    System.out.println("Two cars are exactly the same object.");
else
    System.out.println("Two objects are different.");
```

<!-- BELİRSİZ: if bloğunun yazıldığı an hazır karelerde yok; ilk mesajın tam metni altyazıdan alındı, else mesajı ekrandan doğrulandı (02:50:00). -->

`anotherCar = aCar;` atamasından sonra çalıştırıldığında `if` kolu yürütüldü ve "Two cars are exactly the same object." yazıldı. Atama kaldırılıp `anotherCar` ayrı bir nesne olarak, aynı `35 İZ 35` plakasıyla oluşturulduğunda ise plakalar aynı olmasına rağmen çıktı "Two objects are different." oldu (ekrandan, 02:50:00). Çünkü `==` nesne referansları için durumları değil, bellekte aynı yeri gösterip göstermediklerini karşılaştırır.

Ajan iki durumu tek programda birleştirerek denedi: farklı nesnelerde `Two objects are different.`, atamadan sonra iki satır `My license plate is 35 İZ 35` ve `Two cars are exactly the same object.` çıktısı alındı.

> **Ek bilgi (derste anlatılmadı):** İki nesnenin durumlarının eşit olup olmadığını karşılaştırmak için Java'da genellikle `equals` metodu kullanılır. `String` gibi sınıflar `equals`'ı içerik karşılaştıracak biçimde tanımlar. Kendi sınıflarımızda durum eşitliği için `equals` metodunu yeniden tanımlamak gerekir.

## 13. Sınıf şeması ile kodun eşleştirilmesi

Ders sonunda hoca sunum kipine geçip slayttaki sınıf şemasıyla kaynak kodu renkli kalemle eşleştirdi (ekrandan, 02:55:00). Slaytta önce sınıf şemasının çizilmesi, sonra şema ile kodun eşleştirilmesi, kodun da düzgün girintilenmesi (pretty printing) ve camel casing'e uyması öneriliyor. Slayttaki kod şöyledir:

```java
package nyp01a;
public class Car {
    private String plate;
    public Car( String plateNr ) {
        plate = plateNr;
    }
    public String getPlate() {
        return plate;
    }
    public void setPlate(String plate) {
        this.plate = plate;
    }
    public void introduceSelf( ) {
        System.out.println( "My plate: " + getPlate() );
    }
    public static void main( String[] args ) {
        Car aCar;
        aCar = new Car( "34 RA 440" );
        aCar.introduceSelf( );
    }
}
```

<!-- BELİRSİZ: Slayttaki paket adı karede çizimlerin altında kalıyor; "nyp01a" olarak okundu. -->

Eşleştirmeler şöyledir:

- Şemanın üst bölmesindeki `Car`, koddaki `public class Car` sınıf adına karşılık gelir.
- Şemadaki `-` işaretleri koddaki `private` belirtecine karşılık gelir. Kural gereği alan private olacağı için şemada eksi çizilir; şemada eksi olduğu için de kodda private yazılır.
- `- plate : String` alanındaki `plate` adı ve `String` türü, koddaki `private String plate;` satırına karşılık gelir.
- `+` işaretleri koddaki `public` belirtecine karşılık gelir.
- `+ Car( plateNr : String )` satırındaki `Car` kurucunun adıdır. Sınıf adı da `Car` olduğu için iki ad aynıdır, ama sınıf satırındaki `Car` sınıf adı, kurucu satırındaki `Car` kurucu metot anlamındadır. `plateNr` parametre adı ve `String` türü de koddaki parametreye karşılık gelir.
- `+ setPlate( String )` satırındaki `String`, koddaki parametrenin türüdür. Şemada parametre adı yazılmamıştır; tek parametreli bir setter'da bu serbesttir. Şemada dönüş tipi boş bırakıldığı, yani metot bir şey döndürmediği için kodda `void` yazılır.
- `+ main( String[ ] )` satırındaki `+` koddaki `public`, `main` metodun adıdır. Dönüş tipi yazılmadığı için kodda `void` yer alır. Aslında sonuna küme parantezi içinde `{static}` yazılması gerekirdi, ama `main`'in static olduğu çok iyi bilindiği için şemada yazılmamıştır.

Hoca, bu tür eşleştirmeleri tahtada kalemle çizerek anlatmanın daha kolay olduğunu, ama sözlerini ve çizdiği çizgileri takip etmenin akılda kalmaya yardım edeceğini söyledi. Kod ile sıralama şeması karşılaştırmasının bir sonraki derste yapılacağını belirtti.

## Örnek Sorular

**1.** (derste sözlü, 02:15:46) Kurucu metotta parametre adı üye alan adıyla aynı verilirse ne yapılmalıdır?

> **Çözüm:** Kurucuda da, diğer metotlarda olduğu gibi, üye alan `this.` ile belirtilir. Örneğin `public Car(String plate) { this.plate = plate; }`. `this` yazılmazsa `plate = plate;` ataması parametreyi kendi üstüne atar ve üye alan ilk değerini almaz.

**2.** (derste sözlü, 02:23:05) `Car` sınıfında yalnız `Car(String plateNr)` kurucusu varken `new Car()` yazılırsa ne olur? Sınıfa varsayılan kurucu eklenmeli midir?

> **Çözüm:** Parametreli bir kurucu yazıldığı için varsayılan kurucu otomatik eklenmez, `new Car()` derleme hatası verir. Varsayılan kurucu eklenmemelidir, çünkü her arabanın bir plakası olmalıdır. Bunu zorlamanın doğru yolu, sınıfın bütün kurucularının plakayı parametre olarak almasıdır.

**3.** (derste sözlü, 02:25:12) `Car aCar = new Car("34 RA 440");` satırında soldaki `Car`, `aCar` ve `new`'den sonraki `Car` neyi gösterir?

> **Çözüm:** Soldaki `Car` nesnenin türü (sınıfı), `aCar` nesnenin (referansın) adıdır; `int i` tanımındaki `int` ve `i` gibi. `new`'den sonraki `Car(...)` ise kurucu metot çağrısıdır: kurucunun adı sınıf adıyla aynıdır, `new` ile çağrılır ve parantez içindeki `"34 RA 440"` kurucunun `String` parametresine aktarılır.

**4.** (derste sözlü, 02:28:03) `public static void main(String args[])` imzasındaki her bir sözcüğün anlamı nedir?

> **Çözüm:** `public`: JVM ya da başka bir kod tarafından çağrılabilmesi için. `static`: program başlarken hiçbir nesne olmadığından, metodun nesne olmadan, sınıf üzerinden çağrılabilmesi için. `void`: geriye değer döndürmez; hata durumları istisnalarla bildirilir. `main`: başlangıç metodunun geleneksel adı. `String args[]`: komut satırından verilen parametreler dizisi; eleman sayısı `args.length` ile öğrenilir.

**5.** (ekrandan, 02:40:00) Aşağıdaki `main` gövdesi çalıştırılırsa ne olur? (`Car` sınıfı yukarıdaki gibidir.)

```java
Car aCar = new Car("34 RA 440");
aCar.introduceSelf();
aCar.setPlate("06 ANK 06");
aCar.introduceSelf();
Car anotherCar = null;
anotherCar.introduceSelf();
```

> **Çözüm:** İlk iki çağrı `My license plate is 34 RA 440` ve `My license plate is 06 ANK 06` yazar. `anotherCar` ilklendirilmediği için değeri `null`'dur ve `anotherCar.introduceSelf()` çağrısı `java.lang.NullPointerException` istisnasına yol açar. İstisna oluştuğu anda program sonlanır. `Car anotherCar;` yazılıp hiç değer atanmasaydı ise kod derlenmezdi, çünkü yerel değişkenin ilklendirilmediği derleme sırasında yakalanır.

**6.** (ekrandan, 02:50:00) `aCar` ve `anotherCar` ayrı ayrı `new Car("35 İZ 35")` ile oluşturulursa `aCar == anotherCar` ifadesi ne verir? `anotherCar = aCar;` atamasından sonra ne verir?

> **Çözüm:** İlk durumda iki ayrı nesne vardır; durumları aynı olsa da `==` referansları karşılaştırdığı için sonuç `false` olur ve "Two objects are different." yazılır. Atamadan sonra iki referans aynı nesneyi gösterir, sonuç `true` olur ve "Two cars are exactly the same object." yazılır. Ajan bu iki durumu çalıştırarak doğruladı.

## Dersin Toparlaması

Bu derste nesneye yönelik programlamanın temel yapı taşları tamamlandı. Paketlerin sınıfları ortak amaçla gruplandırdığı ve dosya sisteminde klasörlere karşılık geldiği görüldü. Bilgi gizleme ilkesi gereği üye alanların her zaman private, dışarıya hizmet veren metotların public tanımlandığı ve bunun UML sınıf şemasında `-` ve `+` ile gösterildiği öğrenildi. `static`'in ortak kullanım, `final`'in tek seferlik atama anlamına geldiği, kurucuların nesnenin ilk değerlerini atadığı ve her sınıfa tekil tanımlayıcıyı alan bir kurucu yazılması gerektiği vurgulandı. `main` metodunun neden `public static void` olduğu açıklandı.

Dersin son bölümünde bu kavramların hepsi Eclipse'te yazılan `Car` sınıfında bir araya geldi. Alan ve parametre adı çakıştığında `this` kullanımı, `System.out.println`'in sınıf, static alan ve nesne olarak çözümlenmesi, ilklendirilmemiş referansın `null` olması ve `NullPointerException`, durum eşitliği ile nesne aynılığı arasındaki fark ve `==` karşılaştırması uygulamalı olarak görüldü. Sınıf şeması ile kodun eşleştirilmesi yapıldı; kod ile sıralama şeması karşılaştırmasının bir sonraki derste ele alınacağı belirtildi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
