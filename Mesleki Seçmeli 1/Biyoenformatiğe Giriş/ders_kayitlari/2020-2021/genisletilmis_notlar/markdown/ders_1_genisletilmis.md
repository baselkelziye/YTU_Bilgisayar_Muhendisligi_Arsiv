# Ders 1 Genişletilmiş Notu: Biyoenformatiğin Tanımı, Kapsamı ve Uygulama Alanları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Yaklaşımı ve Alanın Bilgisayar Mühendisliğiyle İlişkisi
- 2. Biyomühendislik Şemsiyesi ve Alt Alanları
- 3. Biyoenformatik Nedir? Tanımlar
- 4. Merkezi Dogma ve Biyoenformatiğin Perspektifleri
- 5. Gerekli Disiplinler, In Silico ve Kullanılan Teknikler
- 6. Veri Kaynakları ve Dilbilimle İlişki
- 7. Bilgisayar Bilimi ile Biyolojinin Doğal Bağı: Turing Makinesi ve DNA Hesaplama
- 8. Biyoenformatiğe Giden Yol ve Uygulama Alanları
- 9. Hesaplamalı Biyolojinin Kapsamı: Genomik, Proteomik, Yapısal Biyoenformatik
- 10. Veri Büyümesi, İlaç Geliştirme ve Kişiye Özel İlaç
- Örnek Sorular

## 1. Dersin Yaklaşımı ve Alanın Bilgisayar Mühendisliğiyle İlişkisi

Dersin ilk bölümü Türkçe bir girişti; akademik içeriğe geçmeden önce hoca, bir öğrencinin biyoenformatiğin iş olanaklarıyla ilgili sorusu üzerine alanın bilgisayar mühendisliğiyle ilişkisini anlattı. Hocaya göre biyoenformatik, bir dönem "geleceğin mesleği" olarak görülen, sonra ilginin kısmen yapay zekâ, makine öğrenmesi ve siber güvenlik gibi alanlara kaydığı ama önemini yitirmemiş bir alandır; yapay zekâ kavramlarıyla birlikte yeniden önem kazanmaktadır.

Asıl vurgu şuydu: Bilgisayar mühendisi, bilgisayar bilimci ya da yazılımcı için verinin hangi alandan geldiği çok fark etmez. Size ham bir veri gelir ve siz o veriden bilgi çıkarmak için algoritmalar geliştirir, uygularsınız. Bu veri genetik bir bilgi, sosyal medyadan toplanmış veriler ya da bir metin olabilir; kullanılan yöntemler "üç aşağı beş yukarı" aynıdır. Bu açıdan biyoenformatik, temel derslerde öğrenilen algoritmaların ve bilgilerin uygulama alanlarından biridir; alana yönelik bir ders olarak düşünülebilir. Bu kapsamda kazanılan bilgi ve deneyim başka alanlara da rahatlıkla aktarılabilir.

> **Hocanın vurgusu:** Bu ders biyoenformatik araçlarını kullanmayı öğreten bir ders değildir. Bilgisayar mühendisliği bakışıyla bu araçların kullanıcısı değil geliştiricisi olmanız gerekir; ders bu yönü işlemeye çalışacaktır.

Hoca, "araç" denince çoğu kişinin hazır, kullanıma hazır bir yazılımı anladığını; bazı biyoenformatik derslerinin yalnız bu araçları öğrettiğini, ama bu dersin amacının bu olmadığını söyledi. Derste biyoenformatikteki bazı temel problemler ve bunların algoritmik çözümleri işlenecek; bunun için Perl ya da Python kullanılacak (MATLAB, C, Java gibi başka diller de kullanılabilir).

## 2. Biyomühendislik Şemsiyesi ve Alt Alanları

Hoca biyoenformatiği tanımlamadan önce onu içine alan geniş alanı, biyomühendisliği (bioengineering) tanıttı. Biyomühendislik büyük bir şemsiyedir ve altında birçok alt alan vardır. "Bio" ile başlayan bir disiplin gördüğümüzde, onun bir şekilde biyolojiyle ya da canlılarla ilgili olduğunu hemen anlamalıyız.

Slaytta biyomühendislik büyük bir elips olarak çizilmiş, alt alanlar içinde kümeler halinde gösterilmişti (ekrandan, 01:05:00):

| Alt alan | Slayttaki öğeler |
|---|---|
| Biyomalzemeler (Biomaterials) | biyouyumlu (biocompatible), ajanlar, kimyasal kompozitler, nanoparçacıklar |
| Görüntüleme (Imaging) | ultrason, BT/röntgen (CT, X-RAY), MR, empedans |
| Sinyal işleme (Signal Processing) | EEG, EKG, EMG, ultrason |
| Biyomekanik (Biomechanic) | implantlar, yapay organlar |
| Mikro ve nano sistemler | MEMS, sensörler, SoC, kablosuz |
| Rehabilitasyon ve tanı | simülasyon, modelleme, enstrümantasyon |
| Tespit ve kestirim | yapay zekâ, bulanık mantık, yapay sinir ağları |
| Biyoenformatik | e-sağlık, tele-tıp, DNA dizileme |

### 2.1 Biyomalzemeler

Biyomalzemeler, biyouyumluluk, ajanlar, kimyasal kompozitler ya da nanoparçacıklarla ilgilenen bir alt disiplindir. Dersin ilerleyen kısmında hoca biyomalzemeyi biyolojik dokuyla uyumlu malzeme olarak tanımladı; ortopedide ya da doku değişiminde kullanılır. Örneğin yapay deri, bozulmuş derinin yerini ideal olarak alması gereken bir biyomalzemedir.

### 2.2 Görüntüleme: Bir "Altıncı Duyu"

Hoca görüntülemenin ne olduğunu sınıfa sordu, cevap gelmeyince bir tıbbi tanı örneği üzerinden anlattı. Doktorlar bir hastanın sağlık durumunu (kalp yetmezliği, böbrek sorunu vb.) teşhis etmek için önce sorular sorar: Nereniz ağrıyor, ne hissediyorsunuz? Ama bir noktada ne hasta ne de doktor içeride ne olduğunu bilebilir, çünkü insanın çevreden bilgi edinmek için yalnız beş duyusu vardır.

Hoca beş duyunun kullanımının yaşla değiştiğini anlattı: Yeni doğan bebek annesini ve diğerlerini çoğunlukla koku ile tanır; biraz büyüyünce her şeyi ağzına atarak tatma ve dokunma ile keşfeder; belli bir yaştan sonra işitmeye tepki verir. Yetişkinlikte ise ana bilgi kanalı görmedir: Normal bir yetişkin mevcut bilginin %80'inden fazlasını görme yoluyla edinir.

Doktor normalde vücudun içini göremez. Kalbi stetoskopla dinleyebilir ama göğüs açılmadan göremez; ameliyatla göğsü açmak ise istenen bir şey değil, akla gelecek son şeydir. Bunun yerine görüntüleme cihazları kullanılır. Bu yüzden biyomedikal mühendislikte görüntüleme bir **altıncı duyu** gibidir: İnsanın görme yeteneğini genişletir. Görüntüleme, vücudun iç yapısını görselleştirmek için fizikten yararlanır:

- **Ultrason:** ses kullanır.
- **Röntgen (X-ray):** radyasyon kullanır.
- **Manyetik rezonans görüntüleme (MR):** malzemelerin manyetik özelliklerini kullanır.
- **Empedans görüntüleme:** dokuların empedansını kullanır.

Bu yalnız biyomedikal için geçerli değildir; malzeme biliminde de bir taşın içindeki elementleri belirlemek için malzeme görüntülemesi kullanılır. Görüntüleme başlı başına büyük bir alandır ve tıbbi görüntüleme gibi ayrı dersleri vardır; bu derste işlenmeyecek.

### 2.3 Biyomekanik

Biyomekanik çoğunlukla rehabilitasyon mühendisliğiyle ilişkilidir; implantlar ve yapay organlar gibi biyolojik bir sistemin mekanik yönleriyle ilgilenir.

### 2.4 Sinyal İşleme

Sinyal işleme, biyolojik bir sistemde var olan bilginin çıkarılmasıyla ilgilenen yöntem ve teknikleri kapsar ve görüntülemeyle de ilişkilidir. Biyolojik sistemin belirli bileşenlerinden belirli sinyaller elde edilir:

- **EEG (elektroensefalogram):** beyin sinyalleri.
- **EKG (elektrokardiyogram):** kalpten gelen sinyaller.
- **EMG (elektromiyogram):** kaslardan gelen sinyaller.
- **Ultrason:** akan kan, göğüs ya da kalp hareketi gibi hareketli bileşenler hakkında bilgi edinmek için.

Sinyal işlemenin ve görüntü işlemenin temel amacı, ilgili biyolojik doku ya da bileşenden gizli bilgiyi çıkarıp o dokunun durumunu anlamaktır.

### 2.5 Mikro ve Nano Sistemler, Kablosuz Teknolojiler

Bu alan MEMS (mikro elektromekanik sistemler) gibi, vücut dokularından bilgi almak için minyatürleştirilmiş sistemleri kapsar. Sensörler buradadır ve hoca şunu vurguladı: Sensör yoksa ölçüm sistemi yoktur; sensör olmadan görüntü işleme ve sinyal işleme anlamsız kalır. Çip üzerinde bir hesaplama sisteminin gerçeklenmesi (SoC) de bu alandadır. Kablosuz teknolojiler de önemlidir: Bir ölçüm sistemi kablolardan kurtuldukça hareket serbestliği artar; bu, ölçüm sistemlerinde istenen bir özelliktir.

### 2.6 Rehabilitasyon ve Tanı, Tespit ve Kestirim

Rehabilitasyon ve tanı alanı hastalıkların benzetimi ve modellenmesiyle, ilgili enstrümantasyonla ilgilenir. Tespit ve kestirim (detection and estimation) alanı ise günümüzde giderek daha çok yapay zekâ, bulanık mantık, yapay sinir ağları ve diğer karar verme sistemlerine dayanmaktadır.

### 2.7 Biyoenformatik ve Alanların İç İçeliği

Son alt alan biyoenformatiktir: e-sağlık, tele-tıp ya da DNA dizileme gibi konularla ilgilenir ve bu dersin konusudur. Hoca alanları sınırları belli kümeler olarak tanımlasa da birçok araştırmada bu alt alanların birleştiğini; bir çalışmada görüntüleme, biyoenformatik, sinyal işleme, tespit-kestirim ve sensörlerle aynı anda uğraşmak gerekebileceğini söyledi.

## 3. Biyoenformatik Nedir? Tanımlar

### 3.1 Giriş: Büyüyen Bir Alan

Hocanın gösterdiği giriş slaytında iki görsel yan yana gösterildi: İnternetin bağlantı haritası ve insan protein etkileşimleri haritası. Slaydın mesajı, biyolojik ilkeleri genom ölçeğinde biyoenformatik araçlarıyla anlamaya çalıştığımızdır (ekrandan, 01:15:00).

"Bioinformatics" anahtar kelimesiyle yapılan Google araması yıllar içinde artan sayıda sonuç vermiştir; slaytta 2008, 2016, 2018 ve bir önceki yıla ait değerler vardı ve son değer 40 milyonun üzerindeydi. Hoca derste canlı bir arama yaptı ve yaklaşık 34,4 milyon sonuç çıktı. Sayı, arama motorunun güncellemelerine ya da kullanılan motora göre inip çıkar, ama genel eğilim alanın büyüdüğünü gösterir.

Biyoenformatikle eş anlamlı kullanılan terimler de vardır: **hesaplamalı biyoloji** (computational biology), **hesaplamalı moleküler biyoloji** ve **biyohesaplama** (biocomputing). Aynı kavramlar ve tartışmalar bu başlıklar altında da karşınıza çıkar.

### 3.2 Bilgisayar Gerektirmeyen Bir Disiplin

İlk tanım şuydu (ekrandan, 01:20:00): Biyoenformatik, biyolojik sistemlerde bilginin moleküler düzeyden başlayarak nasıl temsil edildiğini ve aktarıldığını inceleyen bir çalışmadır ve **bilgisayar gerektirmeyen** bir disiplindir.

Hoca sınıfa sordu: Bilgisayar gerektirmiyorsa neden çalışalım? Cevap gelmeyince kendisi açıkladı. Bu ifade yalnız biyoenformatik için değil, birçok alan için geçerlidir. Bir denklemi kâğıt kalemle çözebilirsiniz, ama bilgisayarla çok daha kolay çözersiniz. Modern dijital bilgisayarlar yaygınlaşmadan önce genetik analizle uğraşanlar kâğıt kalem kullanıyordu; hoca DNA bilgisini kâğıda basıp A, C, G, T harflerine dökmeye çalışanları gördüğünü anlattı. Zamanla bu işte bilgisayar kullanılmaya başlandı. Slayttaki benzetme de aynıdır: Deney sonuçlarını laboratuvar defterine kaydetmek mümkündür, ama bu bir romanı bilgisayar ve kelime işlemci yerine kâğıt kalemle yazmaya benzer.

Daha sonra hoca bu noktaya geri döndü: Biyoenformatik uygun olduğu her yerde bilgisayar kullanır. Bilgisayar zorunlu değildir, ama çok büyük miktarda veriyi kısa sürede ve kesin biçimde işlemeyi sağlayarak biyolojik verinin anlaşılmasını büyük ölçüde hızlandırır.

### 3.3 NIH Tanımı

Ulusal Sağlık Enstitüleri (NIH) tanımına göre biyoenformatik, "biyolojik, tıbbi, davranışsal ya da sağlık verisinin kullanımını genişletmek için **hesaplamalı araçların** ve yaklaşımların araştırılması, geliştirilmesi ya da uygulanmasıdır; bu veriyi edinmek, saklamak, düzenlemek, analiz etmek ya da görselleştirmek için kullanılanlar da buna dahildir" (ekrandan, 01:25:00). Hoca slaytta "computational tools" ve "data" kelimelerini daire içine aldı.

- **Hesaplamalı araçlar:** Bir hesaplamalı araç varsa onu birinin geliştirmesi gerekir; bilgisayar mühendisi olarak bu kişi sizsiniz.
- **Veri:** Veri varsa ondan bilgi çıkarmak için araçlar ve yaklaşımlar gerekir. Bu, veri bilimine ve dolaylı olarak yine size işaret eder; çünkü günümüzde veriden bilgi çıkarmak çoğunlukla dijital bilgisayarlarla yapılır.
- **Edinme (acquire):** Bir tür algılama sistemi, ön işleme, veri hazırlama ve biçimlendirme gerektirir.
- **Saklama (store):** Bilginin güvenli, güvenilir ve anlaşılır bir formatta saklanması; temelde veritabanları.
- **Düzenleme ve analiz (organize, analyze):** Daha fazla bilgi çıkarmak için ek algoritmalar.
- **Görselleştirme (visualize):** Bilgisayar biliminin bir alt alanıdır; elde edilen bilgiyi son kullanıcıya en etkili biçimde aktaran yöntemlerin hepsi.

Hocanın sonucu: Bu tanımdaki kavramların çoğu doğrudan bilgisayar mühendisinin becerileri ve ilgi alanlarıyla ilgilidir.

İlgili disiplin olan hesaplamalı biyoloji de benzer biçimde tanımlanır: veri analitiği ve kuramsal yöntemlerin, matematiksel modellemenin ve hesaplamalı benzetim tekniklerinin biyolojik, davranışsal ve sosyal sistemlerin incelenmesinde geliştirilmesi ve uygulanması.

### 3.4 Webopedia Tanımı

Bir başka kaynağa (Webopedia) göre biyoenformatik, bilgisayar teknolojisinin biyolojik bilginin yönetimine uygulanmasıdır. Hoca burada iş olanakları sorusuna geri döndü: Verinin kaynağı biyoloji olsa da bilginin yönetimi ve hesaplama teknolojilerinin uygulanması diğer alanlardakiyle hemen hemen aynıdır. Daha özel olarak bu, biyolojik araştırmayı kolaylaştırmak ve hızlandırmak için bilgisayar veritabanları ve algoritmaları geliştirme bilimidir. Biyoenformatik, insan genomunun dizisini belirleyen İnsan Genom Projesi gibi insan genomu araştırmalarında ve genetik bilgiyi hastalıkları anlamak için kullanmada yoğun olarak kullanılır. Yeni ilaçlar için yeni moleküler hedeflerin belirlenmesinde de yaygındır; yeni ilaç keşfi bu tekniklerin yoğun kullanıldığı büyük bir alandır.

### 3.5 NHGRI Tanımı ve Hocanın İtirazı

Ulusal İnsan Genomu Araştırma Enstitüsü (NHGRI) tanımı: "Biyoenformatik, nükleik asit ve protein dizisi verisinde bulunan bilginin edinimi, saklanması, gösterimi ve analiziyle ilgilenen biyoloji dalıdır" (ekrandan, 01:30:00).

> **Hocanın vurgusu:** Bu tanım biraz yanıltıcıdır. Biyoenformatik yalnız biyolojinin bir dalı değildir; bir tür bilgisayar biliminin de dalıdır.

### 3.6 İki Tanım Yaklaşımı: Bilgi Akışı ve Bilimsel Yöntem

Slaytta iki tanım yaklaşımı daha vardı. Birincisi biyoenformatiği moleküler biyolojinin merkezi dogmasını izleyen bir **bilgi akışı** olarak görür; bu, bilgi kuramı açısından yorumlanabilir. İkincisi bilimsel yönteme dayalı olarak aktarılan bilgi akışıdır ve şu problemleri kapsar:

- Yazılım tasarlamak, doğrulamak ve paylaşmak: bilgisayar mühendisinin sorumluluğu.
- Veriyi saklamak ve paylaşmak: bilgisayar mühendisinin sorumluluğu.
- Tekrarlanabilir araştırma iş akışları yürütmek: kısmen bilgisayar mühendisinin sorumluluğu.
- Deneyleri yorumlamak: daha çok biyoloğun ya da alan uzmanının sorumluluğu.

Hocanın vardığı sonuç: Tanımın yarıdan fazlası doğrudan size, yani bilgisayar mühendisine işaret eder; bu yüzden alan hesaplamayla çok yakından ilgilidir.

## 4. Merkezi Dogma ve Biyoenformatiğin Perspektifleri

### 4.1 Merkezi Dogma: Birinci Perspektif Hücre

Slaytta iki şerit vardı (ekrandan, 01:35:00):

- **Moleküler biyolojinin merkezi dogması:** DNA → RNA → protein → hücresel fenotip.
- **Genomiğin merkezi dogması:** genom → transkriptom → proteom → hücresel fenotip.

Hoca genomu kodlama kuramı ya da kriptoloji açısından da görmeyi önerdi: Genom bir tür şifreleme sistemidir; canlıya ait bilgi genoma, yani genomik bilgiye kodlanmıştır. Bu kod transkripsiyonla RNA'ya dönüştürülür, RNA işlenerek protein elde edilir ve sonunda hücresel fenotip ortaya çıkar. Transkripsiyon, translasyon ve protein sentezi adımları moleküler biyolojinin merkezi dogmasını oluşturur.

Slayttaki maddeler: Biyoenformatiğin birinci perspektifi hücredir; biyoenformatik, biyolojinin moleküler dizi verisinin ortaya çıkmasıyla dönüşmesi sonucunda bir disiplin olarak doğmuştur. Hoca bu sürecin nasıl işlediğini gösteren YouTube animasyonlarını önerdi ve kendisinin biyolog olmadığını, amacının arkadaki biyolojiyi ayrıntılı vermek olmadığını, bu kavramlardan hızlıca geçeceklerini söyledi.

### 4.2 İkinci Perspektif: Organizma

<!-- BELİRSİZ: 01:36-01:38 arası altyazı bozuk Türkçe çeviri olarak çıkmış ve bu slaydın karesi yok. Anlaşılan kısım aşağıda; ayrıntılar kesin değil. -->

İkinci perspektif tek bir organizmadır: Bir kişinin genomu, genleri, RNA transkriptleri ve protein ürünleriyle açıklanır. Tek bir organizma için biyoenformatik araçları gelişim süreci boyunca değişimleri, vücut bölgelerine göre farklılıkları ve fizyolojik ya da patolojik durumlarla değişimi incelemek için kullanılabilir. Hoca kanseri örnek verdi: Normalde belli bir karakteristiği olması gereken bir dokuda bir şey olur ve doku karakteristiğini kesin biçimde değiştirir; buna kanser denir. Genetik araştırmalarla belirli bir kanserin nedenleri anlaşılmaya çalışılabilir.

### 4.3 Üçüncü Perspektif: Yaşam Ağacı

Üçüncü perspektif yaşam ağacıdır (ekrandan, 01:40:00). Slaytta bakteriler, arkeler ve ökaryotlar olmak üzere üç büyük dal içeren bir filogenetik ağaç vardı. Slayttaki açıklamaya göre biyoenformatiğin kapsamı Dünya'daki bütün yaşamı içerir; yaşam tanımının sınırında duran virüsler ağaçta gösterilmez. Hoca virüslerin bazen canlı sayılmadığını, kendisi için ise canlı olduğunu ekledi. Bütün türler için moleküler dizi verisinin toplanması ve analizi, her organizmayı oluşturan DNA'nın tamamını, yani genomu tanımlamamızı sağlar. Hoca bu ağacın da biyoenformatik araştırmalarla oluşturulduğunu ve ayrıntısının ilerideki derslerde anlatılacağını söyledi.

### 4.4 Pratik Tanım ve Büyük Veri

Pratik açıdan biyoenformatik, çok büyük miktarda verinin **toplanması, işlenmesi, analiz edilmesi ve aktarılmasını** içeren bir bilimdir (ekrandan, 01:45:00).

Hoca burada "büyük veri" kavramına değindi ve büyük verinin özelliklerini sordu. Büyük veri genellikle "3V" ile tanımlanır (bazen 5V); altyazıda "volume" ve "variety" geçiyor. Hoca bu büyük veri tanımlarının genetik analize çok iyi uyduğunu söyledi. <!-- BELİRSİZ: 01:41-01:44 arası altyazı bozuk Türkçe çeviri; üçüncü V'nin adı ve hocanın ayrıntılı açıklaması okunamıyor, karesi yok. -->

> **Ek bilgi (derste anlatılmadı):** Büyük verinin 3V'si genellikle hacim (volume), çeşitlilik (variety) ve hız (velocity) olarak sayılır. 5V tanımında bunlara büyük olasılıkla doğruluk (veracity) ve değer (value) eklenir.

## 5. Gerekli Disiplinler, In Silico ve Kullanılan Teknikler

### 5.1 Disiplinler Arası Bir Alan

Slayttaki tanım (ekrandan, 01:50:00): Biyoenformatik, biyolojik veriyi anlamak için **yöntemler ve yazılım araçları** geliştiren disiplinler arası bir alandır; biyolojik veriyi analiz etmek ve yorumlamak için **bilgisayar bilimi, istatistik, matematik ve mühendisliği** birleştirir.

İyi bir biyoenformatikçi olmak için gereken arka plan:

- **Biyoloji:** Tabii ki ana alanlardan biridir.
- **Bilgisayar bilimi:** Bilgisayar mühendisi olarak becerilerinizle doğrudan ilgilidir.
- **İstatistik:** Algoritmaların çoğu istatistiksel yaklaşımlara dayandığı için iyi bir istatistik bilgisi gerekir.
- **Matematik:** Birçok hesaplama kavramının sağlam matematiksel temeli vardır; hesaplamanın kendisi Boole matematiğine dayanır. Örneğin kriptoloji çalışmak isteyen modüler aritmetik ve sayılar kuramında yetkin olmalıdır.
- **Mühendislik:** Hocanın sık verdiği örnek: Bir bilgisayar mühendisi bir algoritmayı kodlayabilmelidir, ama bir algoritmayı kodlayan herkes mühendis değildir; mühendislik başka bir şeydir.
- **Kimya ve fizik:** Biyolojik bir sistemin nasıl çalıştığını anlamak için kimyayı iyi bilmek gerekir, çünkü hücreler arasındaki birçok ilişki elektrokimyasal etkileşimlerle olur. Sinir hücreleri arasındaki iletişim de elektriksel etkinlikle gerçekleştiği için elektrik bilgisi gerekir. Alanlar birbirine çok karışmıştır.

### 5.2 In Silico

Slayttaki ifade (ekrandan, 01:55:00): Biyoenformatik, biyolojik sorguların matematiksel ve istatistiksel tekniklerle **in silico** analizinde kullanılmıştır. Hoca "in silico"nun ne demek olduğunu sordu; bir öğrenci silisyumla ilgili olduğunu tahmin etti. Slayttaki açıklamaya göre in silico Latince "silisyumda" demektir ve "bilgisayarda ya da bilgisayar benzetimiyle yapılan" anlamında kullanılır. Biyoloji laboratuvarlarında biri "in silico deney" dediğinde, benzetimle ya da bilgisayarda yapılan bir deneyi kasteder.

Hoca bu örnekle her alanın kendi terminolojisi olduğunu, bir alanı iyi anlamak için bu terimleri bağlamında kullanabilmek gerektiğini vurguladı. Tıp literatüründe yoğun kullanılan benzer iki terim olan **in vivo** ve **in vitro**'yu öğrencilerin kendilerinin araştırmasını istedi.

### 5.3 Birincil Amaç: Ham Veriden Gizli Bilgiyi Çıkarmak

Slayta göre biyoenformatiğin birincil amacı biyolojik süreçlerin anlaşılmasını artırmaktır; bu amaca ulaşmak için hesaplama yoğun tekniklerin geliştirilmesine ve uygulanmasına odaklanır.

> **Hocanın vurgusu:** Sinyal işleme, istatistiksel veri analizi ve burada, bütün bu tekniklerin ana amacı ham veriden, verinin geldiği kaynakla ilgili bilgiyi çıkarmaktır. Bilgi işlem yapmadan çıkarılabiliyorsa sorun yok; ama çoğu durumda bilgi gizlidir ve onu ortaya çıkarmak isteriz.

Hoca bunu EKG örneğiyle açıkladı: EKG sinyaliyle kalbin elektriksel etkinliği elde edilir; doktor genel örüntüye bakar. Normalin ne olduğu birçok istatistiksel ve görsel çalışmayla zaten bilinmektedir. Normal örüntüden bir sapma varsa doktor kalp krizi geçirdiğinizi, bir tıkanıklık olduğunu ya da kalbin bir bölümünün düzgün çalışmadığını söyleyebilir. Daha fazla bilgi çıkarmak istenirse sinyal bilgisayar algoritmalarıyla analiz edilir; bu biyomedikal sinyal işlemedir. Aynı kavram biyoenformatikte de geçerlidir: Çıkarılan DNA bilgisi daha ileri işlenerek başka proteinlerle ya da DNA molekülleriyle ilişkisi ya da hastalıkla ilişkili bir mutasyon taşıyıp taşımadığı belirlenebilir.

### 5.4 Kullanılan Teknikler

Biyoenformatikte kullanılan teknikler:

- **Örüntü tanıma.**
- **Veri madenciliği:** Veri işleme ya da istatistiksel veri analiziyle veriden bilgi çıkarmak.
- **Makine öğrenmesi algoritmaları.**
- **Görselleştirme.**

> **Hocanın vurgusu:** Görselleştirme burada çok önemlidir. Son bilgiyi son kullanıcıya düzgün ve etkili biçimde aktaramazsanız, veri madenciliği, makine öğrenmesi ya da başka ne yaptıysanız, önceki bütün analizler anlamsız kalır.

Biyolojik veriyi analiz ederek anlamlı bilgi üretmek; çizge kuramı, yapay zekâ, yumuşak hesaplama, veri madenciliği, sinyal işleme, görüntü işleme ve bilgisayar benzetiminden gelen algoritmaları kullanan yazılımlar yazmayı ve çalıştırmayı gerektirir. Bu algoritmalar da ayrık matematik, kontrol kuramı, sistem kuramı, bilgi kuramı ve istatistik gibi kuramsal temellere dayanır. Hoca bunların hepsinin bilgisayar mühendisinin alanları olduğunu söyledi.

## 6. Veri Kaynakları ve Dilbilimle İlişki

### 6.1 Veri Nereden Gelir?

Biyoenformatik, biyolojik verinin bilgisayarla analizinden bilgi türetir. Bu veri şunlardan oluşabilir (ekrandan, 02:05:00):

- **Genetik kodda saklı bilgi.**
- **Çeşitli kaynaklardan deney sonuçları:** Bir yayın, kitap, monografi, web sitesi ya da belirli bir veritabanı olabilir; ücretsiz veri alınabilen yüzlerce veritabanı vardır.
- **Hasta istatistikleri:** Fizyolojik ve biyokimyasal parametreler, kan değerleri, aile öyküsü, hastanın kendi ağrı deneyimleri, coğrafi bilgiler.
- **Bilimsel literatür.**

Hoca, buraya kadar verinin yalnız genetik koddan geldiği izleniminin oluşmuş olabileceğini, oysa bunun verinin yalnız bir kısmı olduğunu belirtti. Biyoenformatikteki araştırma, bu verinin **saklanması, geri getirilmesi (retrieval) ve analizi** için yöntem geliştirmeyi kapsar.

### 6.2 Hızla Gelişen ve Disiplinlerarası Bir Dal

Slayta göre biyoenformatik; enformatik, istatistik, matematik, kimya, biyokimya, fizik ve dilbilimden teknik ve kavramlar kullanan, hızla gelişen bir biyoloji dalıdır. Hoca slaytlardaki bazı ifadelerin on beş yılı aşkın süre önce yazıldığını, alanın bugün oldukça gelişmiş olduğunu söyledi.

### 6.3 Neden Dilbilim?

Hoca dilbilimin, özellikle doğal dil işleme (NLP) kavramlarının biyoenformatikte neden yaygın kullanıldığını sordu. Bir öğrenci bazı verilerin karakter dizisi olarak temsil edilebileceğini söyledi. Hoca iki nedeni birlikte verdi:

- Veri kaynaklarından biri bilimsel literatürdür; bu, doğrudan doğal dil işlemenin birçok kavramına işaret eder.
- Verinin büyük kısmı genetik koddan gelir ve genetik kod temsil açısından çoğunlukla bir metin dizisidir (string). Metin dizileriyle uğraşan her şey dilbilimin konusuna girer.

## 7. Bilgisayar Bilimi ile Biyolojinin Doğal Bağı: Turing Makinesi ve DNA Hesaplama

### 7.1 İlişkinin Nedenleri

Slayta göre bilgisayar bilimi ile biyoloji arasındaki ilişki birkaç nedenle doğaldır. Birincisi, biyolojik verinin olağanüstü üretim hızı zorluklar doğurur: Muazzam miktarda veri saklanmalı, analiz edilmeli ve erişilebilir kılınmalıdır. Saklama veritabanı sistemlerine ve ilgili teknolojilere, analiz ise veri madenciliği, veri işleme ve sinyal işlemeye karşılık gelir. <!-- BELİRSİZ: 02:05:57-02:06:24 arası altyazı bozuk; slayttaki diğer gerekçeler okunamıyor. --> Bir diğer neden DNA dizisi ile bilgisayar programı arasındaki benzerliktir: DNA'nın bir Turing makinesini temsil ettiği gösterilebilir.

### 7.2 Turing Makinesi

Hoca Turing makinesini hatırlayan olup olmadığını sordu; bir öğrenci durumlar ve bir durumdan diğerine geçişler olduğunu hatırladı. Hoca bunun bir tür bilgi akışı temsili olduğunu söyledi. Turing makinesi, şifre makinesi Enigma ile tanınan İngiliz matematikçi Alan Turing tarafından tanımlanmıştır; Turing, modern hesaplama sistemlerinin temel ilkelerini ilk tanımlayan kişi kabul edilir.

Turing makinesi herhangi bir hesaplama sistemini benzetebilir ve üç temel öğeden oluşur:

- **Kontrol birimi.**
- **Şerit (tape):** Üzerinde veri (ve program) bulunur; veri saklama kavramıdır.
- **Okuma-yazma kafası:** Şerit boyunca hareket eder ve kontrol birimine bilgi aktarır, ondan bilgi alır.

> **Ek bilgi (derste anlatılmadı):** Turing, İkinci Dünya Savaşı sırasında Alman Enigma şifre makinesinin mesajlarını çözme çalışmalarıyla tanınır; Turing makinesi kavramını büyük olasılıkla 1936'da yayımladığı bir makalede tanımlamıştır.

### 7.3 Merkezi Dogma Bilgi Akışı Olarak

Merkezi dogmaya bu gözle bakıldığında DNA zinciri bir şerit gibidir ve bilgi bu şeride kodlanmıştır (ekrandan, 02:10:00; 02:15:00). Slayttaki şemada süreç şöyle gösteriliyordu:

```text
Replikasyon   : DNA (kodlayan iplik TATACAGA, kodlamayan iplik ATATGTCT)
                -> aynı diziye sahip iki DNA kopyası
Transkripsiyon: (çekirdekte) DNA'daki TAC -> RNA'da AUG
Translasyon   : (sitoplazmada) mRNA kodonu AUG <-> tRNA antikodonu TAC,
                ribozomda amino asitler zincire eklenir -> protein
```

Slayttaki metin: DNA hücre çekirdeğinde mesajcı RNA'ya (mRNA) transkribe edilir; mRNA da sitoplazmada proteine translasyonla çevrilir. Burada yapısal perspektiften gösterilen merkezi dogma, bir **bilgi akışı** perspektifinden de anlatılabilir (ekrandan, 02:15:00).

Hoca translasyonda üç harflik **kodonların** kullanıldığını, bu harflerin DNA yapısını oluşturan kimyasal maddelere karşılık geldiğini söyledi; translasyonun sonunda son ürün olarak protein elde edilir. Kimya kısmının kendi uzmanlığının dışında kaldığını, bunun Turing makinesine bir benzetme olduğunu belirtti.

> **Ek bilgi (derste anlatılmadı):** Slayttaki şemada transkripsiyon satırında RNA "nRNA" olarak yazılmıştır; büyük olasılıkla çekirdekteki (nükleer) ilk RNA ürünü kastedilir. Bu ürün işlendikten sonra sitoplazmaya mesajcı RNA (mRNA) olarak geçer.

### 7.4 DNA Hesaplama

Hoca DNA hesaplama (DNA computing) kavramından söz etti: DNA'nın bazı hesaplama ya da bilimsel problemleri çözmek için bir hesaplama makinesi olarak kullanıldığı araştırmalar vardır. DNA ile mantık fonksiyonları gerçeklenebilir; bu fikir genişletilirse bir DNA bilgisayarı elde edilir. Ama "bilgisayar" kelimesi yanıltmamalıdır: Bu, masanızda duran ikilik sisteme dayalı bir kutu değil, yalnız biyokimya laboratuvarlarında deney yapılabilen bir deney tüpüdür. Bu tüpler birçok bilimsel problemi çözmek ya da algoritma gerçeklemek için kullanılabilir, ancak henüz pratik değildir.

Günümüz bilgisayarlarının bazı sınırları vardır ve muhtemelen bu sınırlara yaklaşılmaktadır; bu yüzden kuantum hesaplama, optik hesaplama, DNA hesaplama gibi yeni teknikler araştırılmaktadır. Ama hiçbiri günümüz bilgisayarlarının yerini alamamıştır; kimse masasında bir kuantum ya da DNA bilgisayarı olduğunu söyleyemez. Bunun nedeni Örnek Sorular bölümünde ele alınmıştır.

## 8. Biyoenformatiğe Giden Yol ve Uygulama Alanları

### 8.1 Biyoenformatiğe Giden Yol

Slayttaki adımlar (ekrandan, 02:25:00):

1. Biyoloji öğrenmek: Derinlemesine değil, temel düzeyde biyoloji yeterlidir.
2. İlginizi çeken bir problem seçmek ve onun üzerinde denemeler yapmak.
3. Biyoenformatik araçlarını bulmak ve öğrenmek.
4. Bir programlama dili öğrenmek: Herhangi biri olabilir, zaten bildikleriniz de olur.
5. Bilgisayarınızda deneyler yaparak farklı programlama tekniklerini öğrenmek.

### 8.2 Uygulama Alanları

Biyoenformatik neden önemlidir? Uygulama alanları şunlardır (ekrandan, 02:30:00):

- **Tıp:** Biyoenformatik çalışmalarının büyük kısmı genel olarak tıp bağlamında yapılır.
- **İlaç tasarımı (pharmaceutical drug design):** İlaçların geliştirilmesi.
- **Toksikoloji:** Zehirli maddelerle ilgilenen, kimya bakış açısına dayalı alan.
- **Moleküler evrim:** Evrimle ilgili çalışmalar.
- **Biyosensörler.**
- **Biyomalzemeler.**
- **Biyolojik hesaplama modelleri:** DNA hesaplama da buradadır.

### 8.3 Sensör, Dönüştürücü ve Biyosensör

Hoca sensörün ne olduğunu sordu. Öğrencilerden gelen "sinyal yakalayan bir bileşen" ve "fiziksel bir şeyi ölçen" cevaplarının kısmen doğru olduğunu söyledi. Temelde sensör bir **bilgi dönüştürme aygıtıdır**; daha kesin söylemek gerekirse bir **dönüştürücüdür** (transducer).

- **Dönüştürücü:** Bir alandaki bilgiyi ya da değişkeni alıp başka bir alana çeviren genel bir aygıttır.
- **Sensör:** Fiziksel bir büyüklüğü alıp **elektriksel sinyale** çeviren dönüştürücüdür. Çıkışın elektriksel olmasının nedeni, sinyalin bilgisayar ortamında işlenebilmesidir; bilgisayar elektriksel sinyallerle çalışır. Sensör çıkışı bazı ön işleme adımlarından sonra bilgisayarda işlenir.
- **Biyosensör:** Bir tür biyouyumluluğu olan sensördür; biyolojik bir parametreyi alıp elektriksel sinyale çeviren bir biyolojik sistemdir. Canlı bir hücre bile sensör işlevi görebilir.

### 8.4 Gerekli Beceriler

Hoca gerekli becerileri tekrarladı: Bilgisayar bilimi, moleküler biyoloji ve istatistikten birinde ya da çoğunda sağlam temel gerekir. Biyoenformatiğin kullanıldığı alana göre ek bilgi de gerekebilir; örneğin ilaç tasarımında çalışacaksanız kimyada iyi olmalısınız.

## 9. Hesaplamalı Biyolojinin Kapsamı: Genomik, Proteomik, Yapısal Biyoenformatik

### 9.1 Kapsam Şeması

Slayttaki şema iç içe kümelerden oluşuyordu (ekrandan, 02:35:00):

```text
Hesaplamalı biyoloji (en dış küme)
  Biyoenformatik
    Genomik
    Proteomik
      Yapısal biyoenformatik (proteomiğin içinde küçük küme)
    Genomik ile proteomiğin kesişimi: fonksiyonel genomik
```

Hesaplamalı biyoloji ile biyoenformatik bazen eş anlamlı kullanılsa da biyoenformatik genellikle daha dar bir alanı ifade eder. Biyoenformatik daha çok hesaplama bilimine, hesaplamalı biyoloji daha çok biyolojiye yöneliktir. Genomik genlerle ve genlerin yapısıyla, proteomik ise merkezi dogmanın sonunda ortaya çıkan proteinlerle ve bu süreçlerle ilgilenir. Proteomiğin içinde proteinlerin yapısal yönünü anlamaya çalışan yapısal biyoenformatik bulunur.

### 9.2 Fonksiyonel Genomik

Genomik ile proteomiğin kesişimi fonksiyonel genomiktir ve çok daha fazla biyoenformatik becerisi gerektirir. Fonksiyonel genomik yapısal biyoenformatikten çok daha zordur: Bir proteinin yapısını anlayabilirsiniz, ama kimyasal bileşim açısından yapısı tamamen aynı olan bazı proteinlerin işlevleri tamamen farklı olabilir. Muhtemelen bu proteinleri işlevsel olarak farklı kılan başka etkiler vardır. Bu, protein etkileşimlerinin ya da gen ağı analizinin konusudur: Genleri tek tek analiz edebilirsiniz, ama farklı genler arasındaki etkileşimler farklı bir işlevsellik ortaya çıkarabilir. Hoca burada dersin başında gösterilen protein etkileşim ağı resmini hatırlattı; bu etkileşimi anlamak çok önemlidir ve fonksiyonel genomiğin konusudur.

### 9.3 Genomik

Latince kökenli "-ics" eki "bir şeyin çalışması, bilimi" anlamına gelir: ekonomi ekonominin, genomik genomun, enformatik bilginin çalışmasıdır. **Genom**, bir organizmadaki genetik materyalin (DNA) tamamıdır. **Genomik**, bir organizmadaki bütün genleri ve aralarındaki ilişkileri, onların büyüme ve gelişme üzerindeki birleşik etkisini belirlemek için inceler.

Genomik, 1990'ların sonunda insan genomunu haritalama yarışıyla dünyanın dikkatini çekti. İnsan Genom Projesi Nisan 2003'te tamamlandı ve bir insanın eksiksiz genetik planı ilk kez kullanıma açıldı. Hoca alanın bu süre içinde çok olgunlaştığını söyledi.

> **Ders sonrası not:** Hoca, 1990'ların sonundan bu yana "neredeyse 30 yıl" geçtiğini söyledi. Ders 2021'de verildiği için geçen süre yaklaşık 22-25 yıldır.

### 9.4 "Junk" DNA ve "Rastgele" Sinyal

2003'te insan genomu çözüldü, ama genomun bileşenlerinin çoğu **junk** (çöp) olarak kabul edilir; yalnız çok küçük bir kısmının işlevi anlaşılmıştır. Hoca burada insanın ilginç bir eğilimine dikkat çekti: Bir şeyi anlamadığımızda, alana göre ona bilgi kuramında "rastgele", genetik çalışmalarda "çöp" deriz.

> **Hocanın vurgusu:** Genetik kodun büyük kısmı nasıl çöp olabilir? Bu kodların orada bulunmasının mutlaka nedenleri vardır, ama işlevlerini ve diğer genlerle ilişkilerini henüz anlamıyoruz. Çöp olsalardı orada olmazlardı. Bilgi kuramında da yaklaşım aynıdır: Anlamadığımız sinyale rastgele deriz.

### 9.5 Proteomik

Proteomik, bir organizmada, sistemde ya da biyolojik bağlamda üretilen proteinlerin bütününün, yani **proteomun** geniş ölçekli çalışmasıdır. Örneğin bir türün ya da bir organın proteomundan söz edilebilir. Proteom sabit değildir: Hücreden hücreye farklıdır ve zamanla değişir; hoca, kimyasal bileşimi aynı olsa bile böyle olduğunu hatırlattı. Proteom bir ölçüde altta yatan transkriptomu yansıtır; ancak protein etkinliği, ilgili genin ifade düzeyine ek olarak birçok etkenle düzenlenir. Hoca bu tanımın protein-protein etkileşimine işaret ettiğini söyledi.

Proteomik şunları araştırmak için kullanılır:

- Proteinlerin ne zaman ve nerede ifade edildiği.
- Protein üretim, yıkım ve kararlı durum bolluğu hızları.
- Proteinlerin nasıl değiştirildiği, örneğin fosforilasyon gibi translasyon sonrası değişiklikler.
- Proteinlerin hücre içi bölmeler arasındaki hareketi.
- Proteinlerin metabolik yolaklara katılımı.
- Proteinlerin birbiriyle nasıl etkileştiği.

Bu çalışmalar birçok biyolojik soruya önemli bilgi sağlayabilir: Belirli bir proteinle (örneğin tümör baskılayıcı p53 proteiniyle) hangi proteinler etkileşir? Hangi proteinler bir hücre içi bölmede yer alır? Hangi proteinler bir biyolojik sürece katılır?

### 9.6 Yapısal Biyoenformatik

Yapısal biyoenformatik ya da yapısal genomik (ekrandan, 02:45:00), biyoenformatiğin proteinler, RNA ve DNA gibi biyolojik makromoleküllerin **üç boyutlu yapısının analizi ve tahminiyle** ilgilenen dalıdır. Makromoleküllerin 3B yapısıyla ilgili genellemelerle uğraşır: genel katlanmaların ve yerel motiflerin karşılaştırılması, moleküler katlanma, evrim ve bağlanma etkileşimlerinin ilkeleri, yapı-işlev ilişkileri. Hem deneysel olarak çözülmüş yapılarla hem de hesaplamalı modellerle çalışır.

Hoca burada daha önce önerdiği YouTube videolarını hatırlattı. Bu videolar proteinlerin işleyişi sırasında çekilmiş gerçek görüntüler değil, kavramsal canlandırmalardır. Bu yapıları ve etkileşimleri görselleştirebilmek için önce onları iyi anlamak gerekir; bunun için de çok sayıda biyoenformatik tekniği uygulanmalıdır. Bu yüzden görselleştirme yalnız biyoenformatikte değil, genel olarak bilgisayar biliminde önemli bir kavramdır ve bu videolar görselleştirmenin iyi bir örneğidir.

### 9.7 Fonksiyonel Genomik Tanımı

<!-- BELİRSİZ: 02:45:31-02:46:19 arası altyazı bozuk Türkçe çeviri; slaydın karesi yok. Aşağıdaki tanım okunabilen kelimelerden kurulmuştur. -->

Fonksiyonel genomik, gen işlevini ve etkileşimlerini açıklamak için genom ve transkriptom projelerinin ürettiği büyük veriden yararlanan bir moleküler biyoloji alanıdır. Genomik bilginin statik yönlerinden (DNA dizisi ve yapıları gibi) çok gen transkripsiyonu, translasyonu ve protein-protein etkileşimleri gibi dinamik yönlere odaklanır.

## 10. Veri Büyümesi, İlaç Geliştirme ve Kişiye Özel İlaç

### 10.1 Biyoenformatiğe İlgi ve Verinin Üstel Büyümesi

Hoca bu slaydın biraz eski olduğunu, hazırlandığı dönemde biyoenformatiğin özellikle Avrupa'da akademik ve ticari olarak çok popüler bir konu olduğunu anlattı; bunda genetik araştırmalardaki gelişmelerin, örneğin klonlanan koyun Dolly'nin etkisi olduğunu söyledi. ABD ve İngiltere'de biyoenformatik becerisi olan bilgisayar bilimcilere, özellikle araştırma pozisyonlarında, çok talep olduğunu; COVID-19 salgınının ve aşı çalışmalarının alanın popülerliğini yeniden artırdığını ekledi.

> **Ders sonrası not:** Altyazıda Dolly'nin üretildiği kurum bozuk biçimde ("Roswell") geçiyor; Dolly, Edinburgh'daki Roslin Enstitüsü'nde büyük olasılıkla 1996'da doğmuştur.

Hesaplamalı biyolojinin rolünü göstermek için slaytta GenBank'taki baz çifti sayısının yıllara göre büyümesi verildi (ekrandan, 02:50:00). Değerler milyon baz çifti cinsindendir:

| Yıl | 1982 | 1983 | 1984 | 1985 | 1986 | 1987 | 1988 | 1989 | 1990 |
|---|---|---|---|---|---|---|---|---|---|
| Milyon bç | 1 | 2 | 3 | 5 | 10 | 16 | 24 | 35 | 49 |

| Yıl | 1991 | 1992 | 1993 | 1994 | 1995 | 1996 | 1997 | 1998 | 1999 |
|---|---|---|---|---|---|---|---|---|---|
| Milyon bç | 72 | 101 | 157 | 217 | 385 | 652 | 1160 | 2009 | 3841 |

Hoca büyümenin üstel olduğunu ve özellikle COVID ve aşı çalışmalarıyla hâlâ sürdüğünü söyledi. Tablodan bakıldığında (ara adım eklendi) 1998'den 1999'a veri yaklaşık $3841/2009 \approx 1{,}91$ kat artmıştır; 17 yılda ortalama yıllık büyüme çarpanı $(3841/1)^{1/17} \approx 1{,}62$'dir, yani veri yaklaşık her 1,4 yılda ikiye katlanmıştır.

### 10.2 Tıptaki Örnekler

Tıp önemli bir uygulama alanıdır. Bu bağlamda kalıtsal genetik hastalıklar düşünülebilir; artık birçok hastalığın (örneğin diyabet) ebeveynlerden, atalardan genetik olarak geçtiği bilinmektedir. Viral hastalıklar da önemlidir: Hoca, bir yıldır hayatımızı tamamen değiştiren basit bir virüsün dünya çapındaki etkisini hatırlattı. Bakteriler de her zaman sorundur: Bir bakteri anlaşılıp önlemi alındığında bir başkası ortaya çıkar.

### 10.3 İlaç Geliştirme Yaşam Döngüsü

Slayttaki zaman çizelgesi (ekrandan, 02:55:00):

| Aşama | Açıklama |
|---|---|
| Keşif | 2-10 yıl |
| Klinik öncesi test | laboratuvar ve hayvan testleri |
| Faz I | 20-30 sağlıklı gönüllü; güvenlik ve dozaj kontrolü |
| Faz II | 100-300 hasta gönüllü; etkinlik ve yan etki kontrolü |
| Faz III | 1000-5000 hasta gönüllü; uzun süreli kullanıma tepkilerin izlenmesi |
| FDA incelemesi ve onayı | düzenleyici otoritenin onayı |

Hoca süreci şöyle anlattı: İlaç adayı olabilecek bir maddenin keşfi 2 ila 10 yıl sürer; belirli bir hastalık için birçok aday madde olabilir. Ardından madde laboratuvarda ve hayvanlarda test edilir; bu yaklaşık 2 yıl sürer. Klinik öncesi testi geçen madde Faz I'de bir popülasyonda denenir; istatistiksel olarak kabul edilebilir olması için en az 20-30 kişi gerekir ve amaç maddenin ilaç olarak uygulanabilirliğini kontrol etmektir. Faz II'de popülasyon büyütülür ve daha çok test yapılır; Faz III'te maddeyi ilaç olarak doğrulamak için daha da fazla örnek kullanılır. Sonunda ABD'de FDA, Türkiye'de ve diğer ülkelerde ilgili otoriteler ilacın kullanımını onaylar. Toplam süre normalde yaklaşık **15 yıldır**. Genellikle yüzlerce ya da binlerce maddeyle başlanır ve sonunda yalnız iki üç madde ilaç olur.

Bu uzun süreç büyük yatırım gerektirir. Üstelik bir ilaç şirketi olarak ürettiğiniz ilacın piyasaya çıktıktan sonraki testlerde etkisiz bulunması ya da kabul edilemez yan etkileri olması durumunda 15 yıllık çalışmayı tamamen bırakmak zorunda kalabilirsiniz.

<!-- BELİRSİZ: 02:56:13-02:56:50 arasında altyazıda maliyet "600 to 700 million" ve "5,000 to 10,000 bileşik taranır, 250 öncü aday klinik öncesi teste girer, 5 ilaç adayı klinik teste girer, ... 1 ilaç onaylanır" geçiyor; ara yüzdeler ve para birimi net değil, slaydın karesi yok. -->

Süreç nasıl hızlandırılabilir? Biyoenformatik çalışmalarının önemli bir kısmı bununla ilgilenir: Bazı aşamalarda, örneğin hayvan ya da klinik denemeler yerine, yoğun modelleme ve benzetim kullanılabilir. Bu, ekonomide önemli bir kavram olan **pazara çıkış süresini** (time to market) kısaltır.

### 10.4 Kişiye Özel İlaç: "Killer Application"

Biyoenformatiğin ve ilaç çalışmalarının henüz ulaşılamamış ideal hedefi **kişiye özel ilaçtır** (personalized medicine). Slayta göre biyoteknoloji endüstrisinde her araştırmacı ve girişimci bir sonraki "killer app"i geliştirmeyi ya da keşfetmeyi umar (ekrandan, 03:00:00).

Bugün hastalıklara yaklaşımda çoğunlukla jenerik ilaçlar kullanılır: Doktor raftaki bir ilacı yazar ve hemen bütün hastalar aynı ilacı alır. Oysa gerçekte aynı hastalık yoktur: Adı kanser ya da grip olsa da her birey hastalığa farklı yanıt verir. İdeal olarak her bireyin tedavisi farklı olmalıdır; bana verilecek ilaç size verilecekten farklı olmalıdır. Hoca bunun aslında eski bir yaklaşım olduğunu anlattı: Geçmişte ilaç fabrikaları yoktu; bir rahatsızlığınız olduğunda size özel hazırlanmış bir ilaç verilirdi ve o ilaç genellikle başkasına verilmezdi. Modern zamanda ilaçlar büyük miktarlarda üretilip pazarlanır, ama ideal uygulama yine kişiye özel ilaçtır ve biyoenformatik çalışmalarının büyük emeği buna gider.

Kişiye özel ilaç döngüsü birçok enformatik tekniği içerir: hasta geçmişi ve tıbbi önemi olan tedaviler, genetik çalışmalarla elde edilen gen ifadeleri, laboratuvardan doku örnekleri, genetik bilginin ön işlenmesinde yoğun kullanılan bir donanım-yazılım tekniği olan **mikrodizi** (microarray) teknolojisi, örüntü tanıma algoritmaları, literatürden ve hasta istatistiklerinden gelen veriler. Bu hedef yüksek verimli tarama (high-throughput screening), çok hızlı mikrodizi teknolojisi ve hızlı işlem sistemleri gibi yüksek başarımlı sistemler gerektirir. Hoca bu uygulamaya henüz ulaşılamadığını, çalışmaların sürdüğünü söyledi.

> **Hocanın vurgusu:** Biyoteknolojide bu "killer application"a ulaşmak büyük ölçüde bilgisayar teknolojisine ve ilgili algoritmalara bağlıdır.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:50:23): Görüntüleme (imaging) nedir, biyomühendislikteki rolü nedir?

> **Cevap:** Görüntüleme, vücudun içini açmadan görmeyi sağlayan, fiziğe dayalı (ultrason, röntgen, MR, empedans) yöntemlerin tümüdür. İnsan bilginin çoğunu görmeyle edindiği ve doktor hastanın içini göremediği için görüntüleme, görme yeteneğini genişleten bir "altıncı duyu" işlevi görür.

**Soru 2** (derste sözlü, 00:53:02): İnsanın çevresinden bilgi edinmek için kullandığı beş duyu nedir ve yetişkinde ana bilgi kanalı hangisidir?

> **Cevap:** Görme, işitme, koklama, tatma ve dokunma. Kullanımları yaşla değişir; yetişkinde ana kanal görmedir ve bilginin %80'inden fazlası görmeyle edinilir.

**Soru 3** (ekrandan, 01:20:00): Biyoenformatik bilgisayar gerektirmeyen bir disiplinse neden çalışılır, bilgisayar neden kullanılır?

> **Cevap:** Bir denklemin kâğıt kalemle de çözülebilmesi gibi biyoenformatik de bilgisayarsız yapılabilir; ama bilgisayar çok büyük miktarda veriyi kısa sürede ve kesin biçimde işleyerek biyolojik verinin anlaşılmasını büyük ölçüde hızlandırır.

**Soru 4** (ekrandan, 01:55:00): "In silico" ne demektir?

> **Cevap:** Latince "silisyumda" demektir; "bilgisayarda ya da bilgisayar benzetimiyle yapılan" anlamında kullanılır. In silico deney, benzetimle ya da bilgisayarda yapılan deneydir.

**Soru 5** (derste sözlü, 01:52:15): Tıp literatüründe sık geçen "in vivo" ve "in vitro" terimleri ne anlama gelir?

> **Çözüm (derste verilmedi):** In vivo ("canlıda") deneyin canlı bir organizmanın içinde yapıldığını, in vitro ("camda") ise deney tüpü, petri kabı gibi canlı dışındaki kontrollü bir ortamda yapıldığını anlatır. In silico ile birlikte bu üç terim deneyin yapıldığı ortamı belirtir.

**Soru 6** (derste sözlü, 02:03:20): Dilbilim, özellikle doğal dil işleme, biyoenformatikle neden ilişkilidir?

> **Cevap:** Birincisi, veri kaynaklarından biri bilimsel literatürdür ve bu doğrudan doğal dil işlemenin konusudur. İkincisi, verinin büyük kısmı genetik koddan gelir ve genetik kod temsil olarak bir metin dizisidir; metin dizileriyle uğraşan her şey dilbilimin konusuna girer.

**Soru 7** (derste sözlü, 02:06:42): Turing makinesi nedir, DNA ile ilişkisi nedir?

> **Cevap:** Turing makinesi herhangi bir hesaplama sistemini benzetebilen soyut bir makinedir ve üç öğeden oluşur: kontrol birimi, veri bulunan şerit ve şerit boyunca hareket edip kontrol birimiyle bilgi alışverişi yapan okuma-yazma kafası. Merkezi dogmada DNA zinciri bilginin kodlandığı bir şerit gibidir; bu yüzden DNA bilgi akışı açısından bir Turing makinesine benzetilir.

**Soru 8** (derste sözlü, 02:12:23): DNA bir bilgisayar gibi işlev görebiliyorsa DNA bilgisayarları neden pratik değildir?

> **Cevap:** Bir öğrenci maliyeti söyledi; hoca bunun kısmen doğru olduğunu, asıl engelin kullanıcıyla arayüz olduğunu söyledi. DNA bilgisayarı bir deney tüpüdür; sonuçları almak ve onu kullanmak için iyi bir kimyacı olmak ve laboratuvarda kimyasal deney yapmak gerekir. Oysa günümüz bilgisayarlarını sıradan biri birkaç saatlik eğitimle kullanmaya başlayabilir. Maliyet de ayrı bir engeldir.

**Soru 9** (derste sözlü, 02:27:59): Sensör nedir? Biyosensör ondan nasıl ayrılır?

> **Cevap:** Sensör, fiziksel bir büyüklüğü elektriksel sinyale çeviren bir dönüştürücüdür (transducer); çıkışı elektrikseldir, çünkü bilgisayar elektriksel sinyallerle çalışır. Biyosensör biyouyumlu bir yapıdır ve biyolojik bir parametreyi elektriksel sinyale çevirir; canlı bir hücre bile sensör olabilir.

**Soru 10** (derste sözlü, 02:57:22): Bir ürünün ideal pazara çıkış süresi (time to market) kuramsal olarak ne olmalıdır?

> **Cevap:** Sıfır. Rekabet yarışında ürünün hemen pazarda olması istenir. Pratikte bu imkânsızdır; amaç süreyi olabildiğince kısaltmaktır. Biyoenformatik, ilaç geliştirmede modelleme ve benzetimle bu süreyi kısaltmaya yardım eder.

## Dersin Toparlaması

Bu giriş dersinde biyoenformatik önce biyomühendislik şemsiyesi içinde konumlandırıldı; görüntüleme, sinyal işleme, biyomekanik, mikro-nano sistemler ve tespit-kestirim gibi komşu alanlarla iç içe geçtiği gösterildi. Ardından NIH, NHGRI ve diğer kaynaklardan tanımlar verildi ve hepsinde ortak bir mesaj vurgulandı: Biyoenformatik ilke olarak bilgisayar gerektirmese de veriyi edinme, saklama, düzenleme, analiz etme ve görselleştirme adımlarının hepsi bilgisayar mühendisinin alanıdır ve bu dersin amacı araç kullanmak değil araç geliştirmektir. Merkezi dogma hem yapısal hem bilgi akışı perspektifinden anlatıldı, DNA bir Turing makinesine benzetildi ve DNA hesaplamanın neden henüz pratik olmadığı tartışıldı.

Dersin ikinci yarısında hesaplamalı biyolojinin kapsamı (biyoenformatik, genomik, proteomik, yapısal biyoenformatik, fonksiyonel genomik) ve uygulama alanları işlendi. Biyolojik verinin üstel büyümesi, yaklaşık 15 yıl süren ilaç geliştirme süreci ve biyoenformatiğin nihai hedefi olan kişiye özel ilaç ele alındı. Hoca bunların hâlâ giriş niteliğinde olduğunu, sonraki derslerde giriş konularına devam edileceğini ve ilerleyen haftalarda biyoenformatik problemlerinin algoritmik çözümlerine geçileceğini söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
