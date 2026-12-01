# Ders 10 Genişletilmiş Notu: Uygulama: Spor Salonu Sisteminin Fizibilite, Analiz ve Tasarım Adımları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Uygulamanın amacı ve problemin tanımı
- 2. Sistem analizi ve tasarımı adımları
- 3. Fizibilite çalışması
- 4. Gereksinim analizi: veri toplama ve use case
- 5. Veri akış diyagramları ve veri sözlüğü
- 6. Varlık ilişki (ER) diyagramı
- 7. Sistem tasarımı: yapı diyagramı
- 8. Sistem tasarımı: sınıf diyagramı ve ardışıl diyagram
- 9. Değerlendirme ve kullanılan araçlar
- Örnek Sorular
- Dersin Toparlaması

## 1. Uygulamanın amacı ve problemin tanımı

Bu ders, öğrencilerin dönem projelerine destek olmak için öne alınmış bir uygulama oturumudur. Önceki derslerde ayrı ayrı görülen fizibilite, gereksinim analizi ve tasarım diyagramları, tek bir örnek sistem üzerinde baştan sona uygulanır. Amaç, bir projenin analiz ve tasarımının ilk aşamadan başlayarak adım adım nasıl yürütüldüğünü ve diyagramlarının nasıl çizildiğini göstermektir.

### 1.1 Örnek sistem: spor salonu

Örnek, fitness aletlerinin bulunduğu bir bölümü ve ayrıca aerobik, step, pilates, dans gibi dersleri olan bir spor salonudur. Bugünkü durumda üye olmak isteyen kişiler salona gelir, üyelik ve branş kayıtları elle alınır ve salonun kendi bilgisayarında yerel olarak saklanır. Salon bu işleyişi çevrim içi bir platforma taşımak ister: potansiyel müşteriler sistemi incelesin, kendileri üye olsun, üye olduktan sonra istedikleri branşa kaydolsun.

Slayttaki problem tanımı şöyledir (ekrandan, 00:10:00): Hizmet vermekte olan bir spor salonu, artan müşteri sayısı ve genişleyen ders içerikleri sebebiyle yeni bir yönetim sistemine ihtiyaç duymaktadır. Var olan sistemde müşteriler salona giderek bilgi almakta ve kaydolmakta, kayıtlar yönetim tarafından yerel olarak depolanmaktadır; bu durum zaman kaybı oluşturmakta ve yönetimi zorlaştırmaktadır. Salon, kişilerin çevrim içi üye olup çeşitli derslere ait sınıfların takvim ve eğitmen bilgilerini görüntüleyebilmesini ve istedikleri sınıflara kaydolabilmesini istemektedir. Yönetim tarafından belirlenen derslerin tarih ve saat bilgileri ile oluşturulan sınıfların kapasite bilgileri üyelerce görüntülenebilmelidir. Eğitmenler de sisteme kişisel bilgilerini girip güncelleyebilmeli ve eğiticisi oldukları sınıfların katılımcı bilgilerini görüntüleyebilmelidir.

### 1.2 Ek gereksinimler ve aktörler

Sözlü olarak eklenen gereksinimler ücretlendirmeyle ilgilidir. Bir üyelik ücreti alınır ve bu ücretle fitness bölümü süresiz kullanılabilir. Dans, pilates gibi ders alınan sınıflar ise ek ücretlidir. Bu derslerde herkese sabit bir grup dersi seçeneğinin yanında isteyene özel ders seçeneği de sunulmak istenir; ücretler buna göre farklı hesaplanıp müşteriye gösterilmelidir.

Sistemin üç kullanıcı grubu vardır:

- Yönetim: üyelik başvurularını onaylar; derslere ait sınıfları gün, saat, kontenjan ve eğitmen bilgisiyle oluşturur ve gerektiğinde günceller.
- Üye: kişisel bilgilerini girip üye olur; sınıfların takvim ve eğitmen bilgisini görür; kontenjan varsa sınıfa kaydolur; isterse özel ders talep eder.
- Eğitmen: kendi bilgilerini girip günceller; ders verdiği sınıfın katılımcı bilgilerini görür.

## 2. Sistem analizi ve tasarımı adımları

Uygulamada izlenen adımlar slaytta üç başlıkta toplanır (ekrandan, 00:15:00):

1. Fizibilite (olabilirlik) araştırması: teknik, ekonomik, zaman vb. yönlerden sistemin olabilitesi araştırılır ve formatına uygun olarak dokümante edilir.
2. Gereksinim analizi: müşteriyle yapılacak görüşmeler sonucu elde edilen veriler modellenerek tasarım aşamasının temeli oluşturulur.
3. Sistem tasarımı: sistem, belirlenen gereksinimler doğrultusunda yapısal olarak net şekilde ifade edilerek gerçekleştirme aşamasına hazır hâle getirilir.

Analiz ekibinin rolü şöyle anlatılır: yazılımı yapacak taraf, spor salonundan gelen talep üzerine müşteriyle her yönden ayrıntılı görüşür ve topladığı verileri modeller. Analiz ve tasarımın bu kadar ayrıntılı yürütülmesinin nedeni bir sonraki aşamanın, yani yazılımın gerçekleştirilmesinin sorunsuz geçmesidir. Bütün riskler, olası sıkıntılar ve gereken modüller baştan düşünülmeli, müşterinin beklentileri net alınmalıdır. Aksi hâlde gerçekleştirme sırasında müşterinin "ben bunu böyle istemiyordum" demesi ciddi zaman ve para kaybına yol açar. Bu yüzden her şey şematize edilip dokümante edildikten sonra gerçekleştirmeye geçilir.

## 3. Fizibilite çalışması

Fizibilite altı yönden incelenir: teknik, ekonomik, zaman, sosyal, yönetim ve yasal.

### 3.1 Teknik fizibilite

Teknik fizibilitede sistemin hayata geçirilmesinde kullanılacak yazılım ve donanım birimleri ayrıntılı olarak belirlenir. Bu, hem ekonomik fizibiliteye girdi sağlar hem de var olan altyapının işe uygun olup olmadığını gösterir.

Yazılım tarafında sistem nesneye dayalı bir yaklaşımla geliştirilecektir: arka uçta Java, ön yüzde JavaScript. Donanım tarafı bu örnekte daha önemlidir, çünkü salonun donanımı yetersizdir: yalnız depolama amaçlı kullanılan eski bir bilgisayar vardır ve işlerin çoğu kâğıt üzerinde yürümüştür. Yönetim artık üyelik onayları, eğitmen bilgileri gibi birçok işi çevrim içi yapacağı için güçlü ve hızlı bir bilgisayara ve bir server'a ihtiyaç vardır.

Teknik fizibilite tablosunda her donanım birimi bir satırdır: birimin adı ve ardından bellek, CPU, GPU, depolama gibi teknik özellikleri, hatta kapladığı alan (boyutları). Server'ın ardından masaüstü bilgisayar (RAM, depolama, boyut) ve router gibi diğer birimler aynı şekilde alt alta yazılır. Ders projelerinde de kendi bilgisayarınızı kullanacaksanız onun teknik özellikleri yazılır.

Tablonun sonunda gelecekteki seçeneklere dair birkaç cümle eklenebilir. Örneğin şu an server kullanılacağı söylenirken ileride sistemin buluta taşınabileceği belirtilebilir; ancak bu ayrı bir maliyet doğuracağı için (aylık kira gibi) ayrı bir hesap gerektirir.

<!-- BELİRSİZ: Teknik fizibilite tablosunun satırları ve donanım özellikleri yakalanan karelerde görünmüyor; yalnız anlatım aktarıldı. -->

### 3.2 Ekonomik fizibilite

Ekonomik fizibilite, teknik tarafta belirlenen yazılım ve donanım masraflarına iş gücü gibi diğer gider kalemlerinin eklenip toplam maliyetin görüldüğü adımdır. Slayttaki tanım (ekrandan, 00:20:00): sistemin yazılım-donanım masrafları ile kullanılacak iş gücüne ait ücretlerin hesaplandığı adımdır; şirketin geliştirilecek sistemle ne kadar sürede başabaş noktasına ulaşıp kâra geçebileceği tahmin edilir.

| Gider kalemi | Ücret |
|---|---|
| Yazılım araçları | Ücretsiz |
| Server | 5.000 $ |
| Router | 300 $ |
| Bilgisayar | 2500 $ × 2 |
| Yazılım şirketi | 10.000 $ |
| Toplam | 20300 $ |

Yazılım şirketi kalemi, aracı konumdaki firmanın yazılımı küçük bir yazılım evine yaptıracağı varsayımından gelir. Toplam adım adım şöyledir:

- Bilgisayarlar: $2 \times 2500 = 5000$ dolar.
- Donanım toplamı: $5000 + 300 + 5000 = 10300$ dolar.
- Yazılım şirketi eklenince: $10300 + 10000 = 20300$ dolar (yazılım araçları ücretsizdir).

### 3.3 Zaman fizibilitesi ve Gantt çizelgesi

Zaman fizibilitesinin temeli proje planıdır. Önceki bir uygulamada görülen Gantt çizelgesi burada hatırlatılır. İşler ana başlıklara ve alt işlere ayrılır, her birine gün olarak süre verilir. Elmas biçimindeki satırlar kilometre taşlarıdır; bir ana iş bittikten sonra yapılacak bir toplantı ya da görüşmeyi temsil eder. Her işi kimin üstleneceği de belirtilebilir.

İşler arasındaki öncüllükler şöyle kurulur:

- Öncüllük sütununa yalnız bir satır numarası yazmak, o satırdaki iş bittikten sonra bu işin başlayacağı anlamına gelir (bitiş-başlangıç). Örneğin "3" yazılan bir iş, 3 numaralı gereksinim belirleme işi bitince başlar; 7. satırda "6" yazıyorsa 6 bitince 7 başlar.
- Başlangıç-başlangıç ilişkisine gecikme eklenebilir: iki iş birlikte başlar ama ikincisi birincinin başlamasından bir gün sonra başlar.

Çizelge, kırılımlar ve başlangıç tarihi verildiğinde toplam süreyi ve bitiş tarihini otomatik hesaplar. Projenin ne kadar süreceği maliyeti de etkiler: çalışanlara ödenecek ücret ve şirketin o sırada başka proje alıp alamayacağı süreye bağlıdır. Bu yüzden zaman planı ayrıntılı düşünülerek yapılmalıdır. Örnekteki çizelge bu sisteme özel değil, analiz, tasarım ve geliştirme aşamalarını genel olarak gösterir; kendi projelerinizde modül tasarımı, kodlama, test gibi daha belirgin işler yazılabilir.

<!-- BELİRSİZ: Gantt çizelgesinin satırları, süreleri ve öncüllükleri yakalanan karelerde görünmüyor. -->

### 3.4 Yazılım geliştirme modelinin seçimi

Zaman planlanırken yazılım geliştirme modeli de seçilir. Slayt (ekrandan, 00:25:00): gerçekleştirilen çalışmanın büyüklüğüne ve hedeflerine göre seçilen yazılım geliştirme modelleri farklılık gösterir; spor salonu uygulamasında Waterfall (şelale) modeli kullanılmıştır.

Şelale modelinde önce analiz bitirilir, sonra tasarım, sonra geliştirme ve testler yapılır, en sonunda proje teslim edilir. Bir adım tamamlanmadan diğerine geçilmez. Bu, her aşamanın dikkatle ve doğru yürütüldüğü, sorun çıkmayacağı varsayımıyla ilerlemek demektir, çünkü geri dönmek ciddi zaman ve para kaybıdır. Spiral gibi modellerde ise geri bildirim alınır, neyin değişeceğine ve ekleneceğine bakılır ve aynı süreç bir tur daha geçilir.

Hangi modelin seçileceği projeye ve ekibin tecrübesine bağlıdır. Ekip daha önce benzer bir sistemi başka bir firma için yapmışsa süreci baştan adım adım planlayabilir; şelale bu durumda uygundur. Yeni şeylerin denendiği Ar-Ge projelerinde ise dene, geri bildirim al, yeniden dene biçiminde başa dönebilen modeller tercih edilebilir.

Şelale modelinde de sorun çıkabilir. O zaman sorunun bulunduğu faza dönülür: tasarımda bir sıkıntı görülürse tasarıma dönülüp düzeltilir, ardından sonraki aşamalar buna göre düzenlenir; geliştirmede görülürse geliştirmeye dönülür, düzeltme sonrası testler yapılıp bakıma geçilir. Amaç her durumda en doğru ve kusursuz projeye ulaşmaktır.

### 3.5 Sosyal fizibilite

Sosyal fizibilitede sistemin insanlar tarafından kullanılıp kullanılmayacağı, talep görüp görmeyeceği, benzerlerinin daha önce yapılıp yapılmadığı ve rakiplerin durumu incelenir. Bu önemli bir denetimdir: insan kendi bakış açısıyla bir fikrin kesin tutacağını düşünebilir, ama anket ve görüşmelerle hedef kitlenin fikri alındığında aslında böyle bir şeye ihtiyaç duyulmadığı ortaya çıkabilir. Derste verilen örnekte, trafikte taksiye alternatif olarak motosikletle yolcu taşıma fikri, motosiklet sevenlere çok iyi görünse de insanlarla konuşulduğunda çoğunun motosikleti güvenli bulmadığı ve kullanmak istemediği anlaşılmıştır.

Spor salonu için slayttaki değerlendirme (ekrandan, 00:30:00): çevrim içi üyelik içeren spor salonu sisteminin farklı spor salonlarınca kullanıldığı görülmüştür; internet kullanım oranı yüksek yaş gruplarının salona üye olduğu düşünüldüğünde sosyal açıdan kabul edilebilir bir sistem geliştirileceği söylenebilir. Rakiplerin de bu tür sistemlere geçmiş olması, sistemin gerekli hatta zorunlu olduğunu gösterir.

### 3.6 Yönetim fizibilitesi

Kurumsal firmalarda küçük takımlar bir işi kolaylaştıracak ya da optimize edecek projeler önerir. Planlanan işin üst yönetim tarafından onaylanması gerekir; yalnız birkaç kişinin ya da alt seviye yönetimin değil, bütün yönetimin onayı ve isteğiyle yürütülmelidir. Aksi hâlde proje başladıktan sonra, örneğin verilerin dışarıyla paylaşılamayacağı anlaşıldığında, yarıda kesilebilir. Bu yüzden baştan "bu projeyi öneriyoruz, yönetimin onayı ve isteği var" diye planlanmalıdır.

Slayt (ekrandan, 00:35:00): Çevrim içi spor salonu sistemi yönetimin isteği ve desteği doğrultusunda gerçekleştirilmektedir; dolayısıyla yönetimsel bir sorun yaşanmayacağı öngörülmektedir.

### 3.7 Yasal fizibilite

Sistemin kurallara uygun olduğu, yasal olarak hiçbir şeyin ihlal edilmediği gösterilir. Kişisel veri işlenen ya da veri madenciliği yapılan projelerde verilerin kişilerin rızasıyla alınıp alınmadığı baştan belirlenmelidir ki ileride şikâyet ya da yasal bir sorun çıkmasın. Üyelik sistemleri bu yüzden genellikle kullanıcıya bir onay metni kabul ettirir. Spor salonu örneğinde üyelik sırasında kişisel verilerin korunmasına ilişkin bir form sunulup onay alınacağı yazılır ve yasal açıdan sorun olmayacağı belirtilir.

### 3.8 Fizibilite matrisi ve yaklaşımın seçimi

Tek bir sistem önermek gerekmeyebilir; farklı dil ya da platformlarla birkaç alternatif çıkabilir (örneğin birinde Java, birinde C#, birinde Python). Her alternatif için teknik özellikler, maliyet, zaman çizelgesi, sosyal, yönetimsel ve yasal durum ayrı ayrı değerlendirilir ve bir matriste karşılaştırılır. Seçim önceliğe göre yapılır: proje acilse ve maliyet sorun değilse en hızlı alternatif, zaman sorunu yoksa ve kazanç önemliyse ekonomik açıdan en uygun alternatif seçilir. Örnekte 1 numaralı sistem tercih edilmiştir.

<!-- BELİRSİZ: Fizibilite matrisinin içeriği yakalanan karelerde görünmüyor. -->

Matrisin özetinde nesneye dayalı yaklaşımın seçilme gerekçeleri yazılır:

- Proje sınıflara, yani küçük modüllere bölündüğü için bir değişiklik yalnız ilgili sınıfta yapılır, bütün projeyi değiştirmek gerekmez.
- Metotlar ve sınıflar bir kez yazıldığı için uzun tekrarlı kodlardan kurtulunur; bu zaman kazandırır.
- Planlama ve yazma aşamalarında iş bölümü kolay yapılır.
- Veri metotlar aracılığıyla korunur; veriyi herkes istediği gibi değiştiremez.

## 4. Gereksinim analizi: veri toplama ve use case

### 4.1 Gereksinim analizinin amacı ve veri toplama

Fizibilite tamamlanıp raporlar çıkarıldıktan sonra sistemin neye ihtiyacı olduğu ve ne yapması gerektiği toplanır. Slayt (ekrandan, 00:40:00): ön inceleme ve fizibilite adımında elde edilen bilgilere ait raporlar incelenir, sistemde var olan kaynaklar gözden geçirilir, yapılan ayrıntılı görüşmeler sonucu sistem ihtiyaçları belirlenerek modellemeler yapılır ve tasarım aşamasının temelleri oluşturulur. Bu aşamada veri toplama yöntemi olarak açık uçlu ve kapalı uçlu sorulardan oluşan bir anket kullanıcılara uygulanmıştır.

Ankette sorulan sorulara örnekler sözlü olarak verilir: var olan sistemde bir sorun yaşıyor musunuz, çevrim içi sisteme geçmek sorunları çözüyor mu, bu sistemde hangi modüllere ihtiyaç duyuyorsunuz. Açık uçlu bir soru da rakiplerde görülen ve beğenilen özellikleri sorar. Sorular projenin içeriğine göre ayrıntılandırılır. Anket hem salon kullanıcılarına hem de salonda çalışan ve işleri yürüten kişilere uygulanır. Bunun nedeni, analistin salonun (ya da örneğin bir üniversitenin) iç işleyişinde hangi sorunların yaşandığını kendi başına bilememesidir; bu bilgiye ancak kişilerle yapılan ayrıntılı görüşmelerle ulaşılır.

### 4.2 Use case diyagramı

Toplanan verilerden sonra use case'ler, yani kullanım senaryoları çıkarılır. Diyagramda bir sistem (sınır dikdörtgeni), aktörler ve aksiyonlar (senaryolar) vardır. Aktörler sistemin kullanıcılarıdır; senaryolar elipsle gösterilir.

Spor salonu use case diyagramı (ekrandan, 00:45:00), sistem sınırı "Spor Salonu Sistemi":

| Aktör | Bağlı olduğu senaryolar |
|---|---|
| Üye | Üye Olma, Sınıf Bilgisi Görüntüleme, Sınıfa Kaydolma, Ödeme |
| Eğitmen | Katılımcıları Görme, Bilgi Güncelle |
| Yönetim | Sınıf Oluşturma |

Senaryolar arasındaki ilişkiler:

- Sınıfa Kaydolma `<<include>>` Sınıf Bilgisi Görüntüleme: kesikli ok Sınıfa Kaydolma'dan Sınıf Bilgisi Görüntüleme'ye gider.
- Özel Ders `<<extend>>` Sınıfa Kaydolma: kesikli ok Özel Ders'ten Sınıfa Kaydolma'ya gider.

Üye önce üye olur, sonra bir derse kaydolur; hangi sınıfa hangi gün gideceğini görmek için sınıf bilgilerini görüntüler; ne kadar ödediğini ve ne kadar ödeyeceğini görmek ister. Bu diyagram bir taslaktır; gerçek bir projede yönetimin ödemeleri ve bilgileri görüntülemesi gibi daha birçok senaryo eklenir.

### 4.3 Include ve extend ilişkileri

Include, bir senaryonun diğerini gerektirdiği durumda kullanılır. Bir sınıfa kaydolmadan önce o sınıfın eğitmeni, tarihi, saati, süresi gibi bilgilerin görülmesi gerekir; ancak kontenjan varsa kayıt yapılabilir. Burada "sınıf bilgisi görüntüleme" üyenin kendi sınıfı değil, sistemin sunduğu sınıfların listesidir. Bu nedenle "sınıfa kaydolma, sınıf bilgisi görüntülemeyi include eder (içerir)": kaydolma işinin içinde önce görüntüleme yapılmış olması vardır.

> **Ders sonrası not:** Anlatım sırasında ilişkinin yönü önce ters açıklandı (kaydolmanın görüntülemeden önce gerektiği gibi), ardından düzeltildi. Doğru okuma slayttaki gibidir: ok, temel senaryodan (Sınıfa Kaydolma) dahil edilen senaryoya (Sınıf Bilgisi Görüntüleme) gider.

Extend ise bir senaryonun genişletilmesidir. Sınıfa kaydolurken üye dersi grup dersi yerine kendisine özel almak isteyebilir. Bu seçenek, kaydolma senaryosunu genişleten bir eklentidir: "özel ders, sınıfa kaydolmayı extend eder". Buradaki extend, kalıtımdaki extends anahtar sözcüğüyle karıştırılmamalıdır; anlamı tamamen genişletmedir.

> **Hocanın vurgusu:** Include ve extend'de okların yönü çok önemlidir: "bu iş şu işi extend eder" ve "bu iş şu işi include eder" diye doğru okunmalıdır.

### 4.4 Kullanım senaryosu dokümantasyonu

Diyagramdaki her elips bir iştir ve içi ayrıntılıdır; her senaryonun adımları, aktörleri ve koşulları bir tabloyla dokümante edilir. Tablonun yedi satırı vardır:

- Senaryo: senaryonun adı.
- Birinci aktör: işi doğrudan gerçekleştiren.
- İlgililer ve beklentiler: senaryodan etkilenen diğer taraflar ve beklentileri.
- Ön koşullar: senaryodan önce yapılmış olması gerekenler.
- Son koşullar: senaryonun tamamlandığının nereden anlaşılacağı.
- Ana akış: işin numaralı adımlarla nasıl yapıldığı.
- Alternatif akış: ana akıştaki bir adımda sorun olursa ne yapılacağı.

Ödeme senaryosu örneği (ekrandan, 00:50:00):

| Alan | İçerik |
|---|---|
| Senaryo | Ödeme |
| Birinci aktör | Üye |
| İlgililer ve beklentiler | Üyeler doğru hesaplanan ücretleri sorunsuz şekilde çevrim içi sistem üzerinden ödemek ister. |
| Ön koşullar | Kişiler üye olmalı ve sistemde çevrim içi bulunmalıdır. |
| Son koşullar | Ödeme bilgileri doğrulanmıştır. |
| Ana akış | 1. Üye, ödenecek toplam tutarı görüntüler. 2. Ödenecek tutar için kredi kartı bilgileri ile fatura bilgilerini girer. 3. Üyenin onayı ile ödeme gerçekleşir. |
| Alternatif akış | 2a: Üyenin verdiği bilgilerde yanlışlık olması durumunda sistem hata mesajı vererek bilgileri yeniden girmesini ister. |

Ön koşul, kişinin üye olması ve sisteme giriş yapmış olmasıdır. Son koşulda kullanıcıya ekranda bir bildirim gösterilir ya da e-postayla makbuz gönderilir. Ana akış daha da ince kırılabilir; örneğin telefona gelen doğrulama kodunun girilmesi ayrı bir adım olarak yazılabilir. Alternatif akış 2a, 2. adımdaki kart bilgisi hatasını, limit yetersizliğini ya da başka bir sorunu karşılar: sistem hata mesajı verir, girilenleri siler ve yeniden girilmesini ister. Böylece ana akışta çıkabilecek sorunlar önceden tahmin edilip yapılacak iş belirlenir.

## 5. Veri akış diyagramları ve veri sözlüğü

### 5.1 Bağlam diyagramı (sıfırıncı seviye)

Gereksinim analizinin bir diğer parçası veri akış diyagramıdır (DFD). İlk seviyesi sıfırıncı seviye ya da bağlam (context) diyagramı diye geçer. Bu diyagramda sistemin tamamı tek bir işlem olarak (0 numarayla) çizilir; çevresinde sistemle veri alışverişi yapan varlıklar ve aralarındaki veri akışları gösterilir. Veri depoları bu seviyede yer almaz.

<!-- BELİRSİZ: Bağlam diyagramının kendisi yakalanan karelerde görünmüyor; varlıkların ve akışların adları aktarılamadı. -->

### 5.2 Birinci seviye DFD

Birinci seviyede bağlam diyagramındaki tek işlemin içi açılır. Her işlem 1.0, 2.0, 3.0 ... diye numaralanır ve varlıklarla, veri depolarıyla nasıl iletişim kurduğu gösterilir. Veri depoları, veri tabanındaki tablolar gibi verinin tutulduğu yerler olarak düşünülebilir; işlemler veriyi depodan alır, işler ve depoya yazar.

Spor salonu birinci seviye DFD'si (ekrandan, 00:55:00 ve 01:00:00). Varlıklar: Üye, Yönetim, Eğitmen. Veri depoları: D1 Üyeler, D2 Sınıf Bilgileri, D3 Ücretler, D4 Eğitmenler.

| İşlem | Gelen akışlar | Giden akışlar |
|---|---|---|
| 1.0 Üye Olma | Üye'den Kişisel Bilgiler; Yönetim'den Üyelik Onayı | D1'e Üye Bilgileri |
| 2.0 Sınıf Oluşturma | Yönetim'den Sınıf Bilgileri | D2'ye Sınıf Bilgileri |
| 3.0 Ödeme Yapma | Üye'den Ücret; D3'ten Ödenecek Tutar | D3'e Ödenen Tutar |
| 4.0 Sınıf Bilgileri Görüntüleme | Üye'den Sınıf Seçimi; D2'den Sınıf Bilgisi | Üye'ye Sınıf Bilgisi |
| 5.0 Sınıfa Kaydolma | Üye'den Sınıf Seçimi | D2'ye Üye Bilgisi |
| 6.0 Katılımcıları Görüntüleme | D2'den Katılımcılar | Eğitmen'e Katılımcı Listesi |
| 7.0 Bilgilerini Güncelleme | Eğitmen'den Bilgiler | D4'e Eğitmen Bilgisi |

Anlatımın akışı şöyledir. Üye kişisel bilgilerini gönderir ve 1.0 Üye Olma işlemi bu bilgileri Üyeler deposuna yazar; böylece kişinin kaydı yapılır. Yönetim sınıf bilgilerini girerek 2.0 Sınıf Oluşturma'yı yürütür ve bilgiler Sınıf Bilgileri deposunda saklanır. Eğitmen, katılımcıları bu depodan alan 6.0 işlemiyle katılımcı listesini görür. 3.0 Ödeme Yapma, Ücretler deposundan ödenecek tutarı alır, ödenen tutarı oraya yazar ve kişiye ne kadar ödediğini, ne kadar kaldığını gösterir. 4.0'da üye bir sınıf seçer ve o sınıfın bilgisi depodan alınıp üyeye gösterilir. 5.0'da üyenin seçtiği sınıfa ait üye bilgisi Sınıf Bilgileri deposuna kaydedilir; bu sayede eğitmen katılımcıları görebilir. 7.0'da eğitmen bilgilerini girer ve güncel bilgi Eğitmenler deposuna yazılır.

> **Hocanın vurgusu:** Bir işlemin yalnız girişi olamaz; mutlaka bir çıkışı da olmalıdır. Örneğin 4.0 Sınıf Bilgileri Görüntüleme, depodan aldığı sınıf bilgisini üyeye gönderir.

### 5.3 İkinci seviye DFD

İkinci seviyede birinci seviyedeki bir işlem alt işlemlerine kırılır; alt işlemler 1.1, 1.2 ... gibi numaralanır. Örnekte 3.0 Ödeme Yapma açılır. Üyeden gelen ücret verisiyle başlayan akışta önce toplam ücretin (ödenecek tutarın) hesaplanması gerekir; bu hesapta kişinin önceki ödemeleri düşülür. Ardından hesaplanan toplam, ödemenin alınması alt işlemine gider. Son olarak ödenen tutar ve kalan borç hesaplanarak işlem tamamlanır. Böylece birinci seviyede tek kutu olarak görünen ödeme yapma, üç ayrı alt işlemden oluşur.

<!-- BELİRSİZ: İkinci seviye diyagram yakalanan karelerde görünmüyor; alt işlemlerin numaraları (3.1, 3.2, 3.3 olması beklenir) ve akış etiketleri doğrulanamadı. -->

### 5.4 Veri sözlüğü

Use case'de her elips için ayrıntılı bir doküman yazıldığı gibi DFD'deki her yapı (veri akışı, varlık, işlem, veri deposu) için de bir veri sözlüğü çıkarılır. Bunun bir nedeni, aynı adın birden çok yerde geçebilmesidir (örneğin "sınıf bilgisi" birkaç akışta geçer); bu adın neyi temsil ettiği, neyi tuttuğu ve neyi taşıdığı tanımlanmalıdır.

Veri akışı örneği (sözlü anlatım):

| Alan | İçerik |
|---|---|
| İsim | Kişisel Bilgiler |
| Tanım | Üye olacak kişinin sisteme vermesi gereken bilgiler: ad, soyad, yaş, kilo gibi kişisel veriler ve iletişim bilgileri |
| Nereden-nereye | Üye varlığından 1.0 Üye Olma işlemine |
| Veri yapısı | Kompozit |

Kompozit veri yapısı, akışın tek bir değer (yalnız telefon numarası gibi) değil, ad, numara, adres gibi farklı türde birden çok veri taşıdığı anlamına gelir.

Veri deposu örneği (ekrandan, 01:05:00):

| Alan | İçerik |
|---|---|
| İsim | Sınıf Bilgileri |
| Tanım | Sınıflarda hangi dersin verildiği, eğitmen-katılımcı bilgisi ile takvim bilgileri |
| Miktar | Günlük ortalama 10 giriş |

Miktar satırı, depoya ne kadar veri gireceğinin tahminidir.

## 6. Varlık ilişki (ER) diyagramı

ER diyagramı veri tabanı tasarımında sıkça kullanılır. Veri tabanında her veri grubu bir tabloda tutulur; tablo, sütunları bilgi alanları, satırları kayıtlar olan bir Excel sayfası gibi düşünülebilir. Üye tablosunun sütunları üyenin nitelikleridir (attribute). Nesneye yönelik tarafta bunlar sınıfın değişkenlerine karşılık gelir.

Spor salonu ER diyagramı (ekrandan, 01:10:00):

| Varlık | Nitelikler |
|---|---|
| Üye | Ad Soyad, Yaş, Boy-Kilo, İletişim Bilgisi |
| Sınıf | İsim, Kapasite, Yer, Tarih-Saat |
| Eğitmen | Ad Soyad, Yaş, Branş |
| Muhasebe | Ödenen Tutar, Borç |
| Yönetim | (nitelik gösterilmemiş) |

| İlişki | Bağladığı varlıklar | İlişkinin niteliği |
|---|---|---|
| Kaydol | Üye – Sınıf | Kayıt tarihi |
| Ders Ver | Sınıf – Eğitmen | |
| Sınıf Oluştur | Yönetim – Sınıf | |
| Ödeme Yap | Üye – Muhasebe | |
| Raporla | Muhasebe – Yönetim | |

Gösterim: varlıklar dikdörtgen, nitelikler elips, ilişkiler eşkenar dörtgendir.

### 6.1 İlişki tablosu fikri

Üye ve sınıf bilgileri iki ayrı tabloda satır satır tutulur. Kimin hangi sınıfa kaydolduğu ise üçüncü bir ilişki tablosunda tutulur ve bu tablo çok az veri içerir: yalnız kişinin kimliği (salonun verdiği üye numarası ya da kimlik numarası) ve sınıfın kimliği. Bu iki alan üzerinden hem üyenin bütün bilgilerine (iletişim bilgisi vb.) hem de sınıfın bütün bilgilerine ulaşılabilir. Üniversitenin ders kayıt sistemi de böyledir: "şu numaralı öğrenci şu kodlu dersi aldı" bilgisi tutulur; dersin hocası, yeri, günü ve saati ders tablosundan bulunur.

Bunun yerine her kayıt satırına kişinin bütün bilgileriyle dersin bütün bilgilerini yazmak, aynı bilgilerin on-on beş sütunluk satırlarda tekrar tekrar yazılmasına yol açar. İlişki tablosu bu tekrarı önler, tasarımı temizler ve kodlamayı kolaylaştırır. İlişki tablosunun kendi nitelikleri de olabilir; örneğin Kaydol ilişkisi kaydın hangi tarihte yapıldığını tutabilir.

Diyagramdaki diğer ilişkiler: sınıfa bir eğitmen atanır (Ders Ver; eğitmenin branşı hangi dersleri verebileceğini gösterir), yönetim sınıfı oluşturur, muhasebe üyenin yaptığı ödemeleri tutar ve ödenen tutar ile kalan borcu hesaplar, muhasebe ile yönetim arasında raporlama ilişkisi vardır.

> **Ek bilgi (derste anlatılmadı):** Üye ile Sınıf arasındaki Kaydol ilişkisi, bir üyenin birden çok sınıfa, bir sınıfın birden çok üyeye sahip olabildiği çoktan çoğa (N:M) bir ilişkidir. İlişkisel veri tabanında çoktan çoğa ilişkiler, iki tablonun birincil anahtarlarını yabancı anahtar olarak taşıyan böyle bir ara tabloyla gerçekleştirilir.

## 7. Sistem tasarımı: yapı diyagramı

Analiz bittikten sonra tasarımda önce, sistemdeki modüller ve yapısal öğeler arasındaki ilişkileri gösteren yapı diyagramı çizilir. Bu diyagram özellikle C gibi yapısal bir programlama diliyle geliştirmede gereklidir: bir işin alt işleri, onların da alt işleri ve hangi verinin nereye gidip geldiği görülür, program parçalı olarak kavranır.

Spor salonu yapı diyagramı (ekrandan, 01:15:00):

```text
Spor Salonu
├── Üye Olma
├── Üye Girişi Yapma
│   └── Sınıf Bilgileri Görüntüleme
│       └── Sınıfa Kaydol
│           ◇ (seçim)
│           ├── Grup Dersine Katıl
│           └── Özel Ders Al
└── Sınıf Oluşturma
```

Modüller arasındaki düz oklar çağırma ilişkisini, yani ana modülün alt modülleri kullanmasını gösterir. Okların yanındaki küçük daireli oklar ise modüller arasında akan veri ya da kontrol bilgisidir:

| Bağlantı | Akış | Tür |
|---|---|---|
| Spor Salonu – Üye Olma | Üyelik Bilgileri | Veri (içi boş daire) |
| Spor Salonu – Üye Olma | Üyelik Onayı | Kontrol (içi dolu daire) |
| Spor Salonu – Üye Girişi Yapma | Kullanıcı Bilgileri | Veri (içi boş daire) |
| Spor Salonu – Üye Girişi Yapma | Doğrulama | Kontrol (içi dolu daire) |
| Spor Salonu – Sınıf Oluşturma | Sınıf Bilgileri | Veri (içi boş daire) |
| Üye Girişi Yapma – Sınıf Bilgileri Görüntüleme | Sınıf Seçimi | Veri (içi boş daire) |
| Sınıf Bilgileri Görüntüleme – Sınıfa Kaydol | Sınıf Seçimi | Veri (içi boş daire) |
| Sınıfa Kaydol – Grup Dersine Katıl / Özel Ders Al | (etiketsiz) | Veri (içi boş daire) |

Üye olurken sisteme bilgiler gönderilir. Geri dönen, içi dolu daireli ok bir veri değil, bir kontrolün yapıldığına ya da işin gerçekleştiğine dair onaydır: üyelik gerçekleşmiş ve onay gelmiştir. Üye girişinde kullanıcı adı ve şifre gibi kullanıcı bilgileri gönderilir ve yine içi dolu daireli bir okla doğrulama gelir. Sınıf oluşturmada sınıf bilgileri gönderilir; bu işi yönetim yürütür.

Sınıf bilgisi görüntüleme ve kaydolma, üye girişinin altındadır, çünkü bunlar için önce sisteme giriş yapılmış olmalıdır. Bu, use case'deki include ilişkisiyle de uyumludur: kaydolmadan önce sınıf bilgisi görüntülenir. Sınıfa Kaydol'un altındaki elmas bir seçimi gösterir: tek bir yol yoktur, üye ya grup dersine katılır ya da özel ders alır. Elmas yalnız diyagramın sonunda değil, "ya bu ya şu" seçeneği olan her yerde kullanılabilir.

## 8. Sistem tasarımı: sınıf diyagramı ve ardışıl diyagram

Yapı diyagramı daha çok yapısal yaklaşım için önemlidir. Bu projede nesneye dayalı yaklaşım seçildiği için asıl önemli olan nesneler arası ilişkileri gösteren ardışıl (sequence) diyagram ve ondan önce sınıf diyagramıdır.

### 8.1 Sınıf diyagramı

Sınıf diyagramı, sınıfların hangi bilgileri tuttuğunu, bir sınıfın nesnesinin başka hangi sınıfta kullanıldığını ve hangi metotlarla hangi işleri yaptığını gösterir. Nesneye yönelik programlamadan bilindiği gibi UML'de bir sınıf üçe bölünmüş bir kutudur: en üstte sınıf adı, ortada sınıfın değişkenleri (nesnenin nitelikleri), en altta metotlar.

Spor salonu sınıf diyagramında anlatılan sınıflar:

- Üye: numara, isim, yaş, boy, kilo.
- Sınıf: ID, sınıfta verilen ders ve kaydolan üyelerin listesi.
- Ders (soyut sınıf): isim, saat ücreti ve saat ücretini veren bir metot. Aerobik, Dans ve Pilates bu sınıftan kalıtımla türer; ortak alanlar kod tekrarından kaçınmak için soyut sınıfta toplanır.
- Yönetim, Eğitmen ve Üyelik sınıfları; Üyelik, üyenin ne zaman üye olduğu gibi bilgileri tutabilir.

İlişkiler: bir eğitmenin birden fazla sınıfı olabilir; bir üyenin bir üyeliği vardır; Sınıf ile Üye arasında aggregation vardır. Aggregation, association'ın biraz daha güçlü bir biçimidir; elmasın bulunduğu taraf bütünü gösterir: bir sınıfta birden fazla üye bulunur.

<!-- BELİRSİZ: Sınıf diyagramının kendisi yakalanan karelerde görünmüyor; nitelik ve metot adları, çokluklar altyazıdan aktarıldı. -->

> **Hocanın vurgusu:** Tasarım aşamasında olunduğu için sınıf diyagramında metotlar mutlaka belirtilmelidir. Analiz aşamasında da sınıf diyagramı çizilebilir, ama orada metot bilgisi vermek şart değildir.

### 8.2 Ardışıl (sequence) diyagram

Ardışıl diyagram nesneler üzerinden çizilir: bir nesnenin hayat döngüsünün nerede başladığını, hangi metotları hangi parametrelerle çağırdığını ve hangi bilgilerin geri döndüğünü gösterir.

Gösterim kuralları:

- Üstteki kutular nesnelerdir. `ad:Sınıf` biçiminde yazılır: iki noktadan önce nesnenin adı, sonra ait olduğu sınıf (örneğin `üye:Üye`, Üye sınıfına ait üye nesnesi).
- Nesneyi başka bir yerde kullanmak gerekmiyorsa yalnız sınıf adı yazılabilir (`:SporSalonu`). Nesne bir metoda parametre olarak gönderilecekse ona ad vermek iyi bir gösterimdir.
- Kesikli dikey çizgiler nesnenin yaşam çizgisidir; nesne işe girdiği anda bu çizgi üzerine bir etkinlik kutusu çizilir.

Spor salonu ardışıl diyagramı (ekrandan, 01:20:00). Slayttaki açıklama: sistemdeki bir üyenin üye olma, sınıfa kaydolma ve ücret görüntüleme işlemlerinde hangi metot çağrılarının ne şekilde gerçekleştirildiğine dair bir ardışıl diyagram örneği.

```text
Nesneler: üye:Üye | :SporSalonu | sınıf:Sınıf | ders:Ders

 1. üye:Üye      ->  :SporSalonu  : üyeOl(üye)
 2. :SporSalonu  --> üye:Üye      : onay                       (dönüş)
 3. üye:Üye      ->  sınıf:Sınıf  : getSınıfBilgisi()
 4. sınıf:Sınıf  --> üye:Üye      : sınıfBilgileri             (dönüş)
 5. üye:Üye      ->  sınıf:Sınıf  : Kaydol(üye)
 6. üye:Üye      ->  :SporSalonu  : borcOgren
 7. :SporSalonu  ->  sınıf:Sınıf  : getOdenecekTutar
 8. sınıf:Sınıf  ->  ders:Ders    : getSaatUcreti
 9. ders:Ders    --> sınıf:Sınıf  : saatUcreti                 (dönüş)
10. sınıf:Sınıf  ->  sınıf:Sınıf  : getKatılımSüresi            (kendine çağrı)
11. sınıf:Sınıf  --> :SporSalonu  : saatUcreti*katılımSüresi   (dönüş)
12. :SporSalonu  --> üye:Üye      : borc                       (dönüş)
```

Akışın açıklaması: Üye, `üyeOl` metoduyla kendi bilgilerini (ad, soyad, iletişim bilgileri) spor salonuna gönderir ve onay döner. Sınıf bilgisini görmek için sınıf nesnesi üzerinden `getSınıfBilgisi` çağrılır ve sınıf bilgileri döner. Sınıfı gördükten sonra üye, `Kaydol` metoduna kendisini parametre olarak göndererek o sınıfa kaydedilir.

Borç hesabı daha uzun bir yoldan geçer, çünkü bilgiler farklı nesnelerde tutulur. Ders tanımında (örneğin pilates) saat ücreti tutulur; sınıf tanımında ise hangi tarihte, hangi eğitmenin hangi dersi vereceği ve haftalık katılım süresi tutulur, ücret tutulmaz. Bu yüzden üye `borcOgren` ile spor salonuna başvurur; spor salonu sınıftan `getOdenecekTutar` ister; sınıf ilgili dersten `getSaatUcreti` ile saat ücretini alır; ardından kendi tuttuğu katılım süresini `getKatılımSüresi` ile alır (örneğin haftada iki ya da üç saat). Sınıf artık tek bir değer değil, iki değerin çarpımını döndürür:

$$\text{borç} = \text{saatÜcreti} \times \text{katılımSüresi}$$

Bu sonuç spor salonuna, oradan da borç olarak üyeye ulaşır.

> **Hocanın vurgusu:** Ardışıl diyagramda sıralama doğru verilmelidir. Diyagram bir zaman çizelgesidir; üye önce üye olur, sonra kaydolur, sonra borcunu öğrenir ve çağrılar yukarıdan aşağı bu sırayla çizilir.

## 9. Değerlendirme ve kullanılan araçlar

### 9.1 Aşamaların önem puanları

Son adımda fizibilite, analiz ve tasarım aşamalarının bu proje için önemi yüzde olarak puanlanır. Bir aşamanın önemini bilmek, o aşamaya ne kadar dikkat ve ayrıntı ayrılacağını belirler. Slayttaki tablo (ekrandan, 01:25:00), puanlama 100 üzerindendir:

| Aşama | Alt başlık | Puan |
|---|---|---|
| Fizibilite çalışması | Teknik fizibilite | 8 |
| | Ekonomik fizibilite | 7 |
| | Zaman fizibilitesi | 7 |
| | Sosyal fizibilite | 2 |
| | Yönetim fizibilitesi | 3 |
| | Yasal fizibilite | 3 |
| Gereksinim analizi | | 40 |
| Sistem tasarımı | | 30 |

Kontrol: fizibilite toplamı $8 + 7 + 7 + 2 + 3 + 3 = 30$; genel toplam $30 + 40 + 30 = 100$. Slayta göre adımlar bu projedeki önemlerine göre puanlanmıştır ve puanlar projenin hedefine, büyüklüğüne ve hitap ettiği kitleye göre değişir.

### 9.2 Özet ve araçlar

Projede teknik ihtiyaçlar (server, router, bilgisayar, yazılım) belirlenmiş, şelale modeli seçilmiş, analizde use case'ler ve veri akışları, tasarımda sınıf ve ardışıl diyagramlar çizilmiştir. Böylece sistem gerçekleştirme aşamasına hazır hâle gelmiştir.

Use case, sınıf ve sequence diyagramlarını çizmek için sıkça Violet UML kullanılır; masaüstüne kurulan, birkaç megabaytlık bir araçtır. Bunun dışında çevrim içi çizim siteleri de vardır.

## Örnek Sorular

### Soru 1 (derste sözlü, 00:31:21)

**Soru:** Bir proje grubu, sunucu ve internet programlaması bilmediği için çevrim içi değil, çevrim dışı dosyalar üzerinde çalışan bir masaüstü sistem tasarlayacaktır. Sosyal açıdan bakınca bu biçimiyle pek gerekli bir sistem gibi görünmüyor. Sosyal fizibilite bölümüne ne yazılabilir?

**Cevap:** Sosyal fizibilite, dersin projesi olarak eldeki kaynaklarla yapılabilen sınırlı uygulamaya göre değil, projenin gerçekte hitap ettiği sistemin mantığına göre yazılır. Örneğin bir kurumun çalışanlarının anlık işlem yapabildiği bir yönetim sisteminde, işlemlerin hızlı yürütülmesi, onay ve ödemelerin en pratik biçimde sistemden görüntülenebilmesi gibi hayatı ve kullanımı kolaylaştıran yönler savunulabilir. Uygulamanın şu an masaüstü ve çevrim dışı olması sosyal fizibiliteyi düşürmek için gerekçe yapılmaz; hayal edilen gerçek sistem üzerinden yazılır.

## Dersin Toparlaması

Bu uygulama dersinde, yerel ve elle tutulan kayıtlarını çevrim içi bir platforma taşımak isteyen bir spor salonu için sistem analizi ve tasarımının bütün adımları tek bir örnekte gösterildi. Önce altı yönlü fizibilite yapıldı: teknik (yazılım ve donanım birimleri), ekonomik (toplam 20300 dolarlık gider tablosu), zaman (Gantt çizelgesi ve şelale modeli), sosyal, yönetim ve yasal fizibilite; alternatifler bir fizibilite matrisinde karşılaştırıldı ve nesneye dayalı yaklaşımın gerekçeleri yazıldı. Gereksinim analizinde anketle veri toplandı; use case diyagramı include ve extend ilişkileriyle çizildi, ödeme senaryosu yedi satırlık bir tabloyla dokümante edildi; birinci ve ikinci seviye veri akış diyagramları ile veri sözlüğü ve ER diyagramı hazırlandı.

Tasarımda yapı diyagramıyla modül hiyerarşisi, veri ve kontrol akışları ve seçimler; sınıf diyagramıyla sınıflar, soyut ders sınıfı ve aggregation; ardışıl diyagramla da üye olma, kaydolma ve borç öğrenme sırasında nesneler arasındaki metot çağrıları gösterildi. Son olarak aşamaların bu proje için önem puanları verildi. Uygulama, dönem projelerinde aynı adımların ve diyagramların nasıl hazırlanacağına örnek olarak sunuldu.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
