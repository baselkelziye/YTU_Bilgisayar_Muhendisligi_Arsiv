# Ders 1 Genişletilmiş Notu: Sistem ve Sinyal Kavramları, Analog-Dijital Dönüştürme ve MATLAB'a Giriş

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Adı, Kapsamı ve Kaynakları
- 2. Dersin Büyük Resmi: Sürekli ve Ayrık Zaman
- 3. Sistem Kavramı
- 4. Geri Beslemeli Sistemler
- 5. Dijital Sistem, Sürekli ve Ayrık Zaman Sinyali
- 6. Sinyal Kavramı ve Kullanım Alanları
- 7. Sensörden Hoparlöre: ADC, İşleme ve DAC
- 8. Fourier Domeni: Analiz, Sentez ve Filtreleme
- 9. Analog ve Dijital İşleme
- 10. Analog-Dijital Dönüştürme: Örnekleme, Kuantalama, Kodlama
- 11. Veri Boyutu Hesapları
- 12. MATLAB'a Giriş: Sinyal Üretmek ve Dinlemek
- Örnek Sorular

## 1. Dersin Adı, Kapsamı ve Kaynakları

### 1.1 Neden "Bilgisayar Mühendisleri için"?

Sinyaller ve sistemler dersi elektrik-elektronik ile elektronik ve haberleşme mühendisliği bölümlerinde de okutulur. Orada konu çoğunlukla sinyallerin haberleşmede kullanılması amacıyla, ayrıntılı teorik bilgilerle işlenir ve kitapların çoğu da bu içeriğe sahiptir. Bu derste içerik bir bilgisayar mühendisinin işini görecek şekilde güncellenmiştir; ödevler ve çalışmalar da bu doğrultuda seçilir. Dersin kaynakları İngilizcedir, çünkü hocaya göre Türkçede bu konuda doyurucu bir kitap henüz yoktur.

### 1.2 Konu akışı

Dersin çoğunda sinyaller ve sistemler konuşulacak: sinyal nedir, matematiksel gösterimleri nelerdir, sinüzoidal sinyaller, bu sinyallerin örneklenmesi, spektrum analizi ve sürekli ile ayrık zamandaki sistemlerin analizi. Ardından konvolüsyon, Fourier analizi, ayrık Fourier analizi, Laplace dönüşümleri ve Z dönüşümleri gelir. Diferansiyel denklemler uygulama düzeyinde kullanılacak, çözüm tekniklerine tamamen girilmeyecek.

> **Hocanın vurgusu:** Konvolüsyon sinyaller ve sistemler teorisinin tam ortasında yer alır, çok önemli bir kavramdır. Yapay zekadaki evrişimli sinir ağlarının (CNN) temeli burada anlatılır ve birçok yerde mülakat sorusu olarak karşınıza çıkabilir.

Hoca, bu derste görülen konuların ileride kullanılmayacağı düşüncesinin doğru olmadığını özellikle belirtti.

### 1.3 Sinyal işleme ve yapay zeka

Yapay zeka yokken sinyaller ve sistemler teorisi üzerine kurulu birçok uygulama vardı ve bunlar tamamen fiziksel bilgilerle sonuca gidiyordu. Konuşmayı metne çevirme (speech to text) ya da çok gürültülü bir sinyali süzerek kalitesini artırma sinyal işleme ile yapılıyordu. Yapay zekanın hayatımıza girmesiyle iki alan birleşti. Herhangi bir yapay zeka uygulamasında modelin girişi bir sinyaldir: bir metinden görüntü üreten bir modelde giriş metin, çıkış görüntüdür ve ikisi de birer sinyaldir (işarettir). Sinyal denince her zaman tek boyutlu bir şey düşünülmemelidir.

### 1.4 Dersin hedefleri ve araçlar

Slayttaki hedefler (ekrandan, 00:30:00): öğrenciler sinyallerin ve sistemlerin matematiksel tanımlarını anlayacak ve bu tanımları bilgisayarda gerçekleyebilecek (MATLAB, Octave, Scilab, R, Python); üniversite MATLAB lisansı sağlar. Amaç, örneğin size bir ses verildiğinde bu sesi istediğiniz gibi işleyebilmenizdir. Ders bitince bir görüntü (iki boyutlu bir sinyal) üzerinde Fourier analizi gibi işlemler yapabileceksiniz; ama dersin konusu görüntü işleme değildir, bu bir giriş dersidir. Hoca derslerde MATLAB ve Python'u karışık kullanacak; ödevlerde ikisi de kabul edilir.

MATLAB arayüzünde komut penceresine (Command Window) komut yazılır, oluşan değişkenlerin boyutu, tipi ve değerleri sağdaki çalışma alanında (Workspace) görülür, yapılan işlemlerin geçmişi Command History'de tutulur. MATLAB çoğunlukla teoriyi kurmak ya da temel bir kod oluşturmak için kullanılır; asıl ürün kodu C++ ya da Python gibi dillerde canlıya alınır. Ücretsiz alternatifler Scilab ve Octave'dır; R için RStudio, Python için Spyder kullanılabilir.

Sinyaller ve sistemlerin devamı olarak seçmeli Sayısal İşaret İşleme (Digital Signal Processing) dersi alınabilir.

### 1.5 Kaynaklar

Ders notları birkaç kitabın karması olarak hazırlanmıştır, çünkü bazı kitaplar tamamen haberleşmeye, bazıları sayısal işaret işlemeye eğilir. Birinci kitap *Signal Processing First*'tür. En temel kaynaklardan biri Oppenheim ve Willsky'nin *Signals and Systems* kitabıdır (Oppenheim, Willsky, Nawab, 2. baskı, Prentice Hall, 1997; ekrandan, 00:35:00); MATLAB uygulamaları da içerir. Schaum serisinin *Signals and Systems* çözümlü soru kitabı ve çevrimiçi ücretsiz erişilebilen bir sinyaller ve sistemler kitabı da önerildi.

## 2. Dersin Büyük Resmi: Sürekli ve Ayrık Zaman

Sinyaller ve sistemler kendi içinde iki gruba ayrılır. Bazı sistemler sürekli zaman sinyalleriyle çalışır; bunlara sürekli zaman sistemleri denir. Bazıları ise ayrık zaman sinyalleriyle çalışır. Gerçek hayattaki sinyallerin çoğu sürekli zaman formundadır. Bunları dijital bir ortama aktarmak için örneklemek ve kuantalamak gerekir; büyük resimdeki örnekleme teorisi (sampling theory) kısmı bunu gösterir. Böylece sürekli zaman sinyali ayrık zaman sinyaline dönüştürülebilir.

Dersin büyük kısmı sürekli zaman sinyallerinin ve sistemlerinin teorisine odaklanır. Ayrık zaman tarafına da girilecek, ancak ayrıntısı seçmeli Sayısal İşaret İşleme dersindedir.

## 3. Sistem Kavramı

### 3.1 Tanım

Hoca önce öğrencilere sistemden ne anladıklarını sordu. Sohbetten gelen cevaplar "farklı bileşenlerin aynı amaç için çalışması" ve "belli birimlerden oluşan, bir ya da birden fazla amaca hizmet eden bütün" idi. Hoca bunları doğru buldu: önemli olan, sistemin tanımlanmış bir amaç için bir iş yapmasıdır. Slayttaki tanım (ekrandan, 00:45:00) şudur: sistem, parçalardan oluşan bir bütündür ve

- parçalar ya da bileşenler düzenli bir şekilde birbirine bağlıdır,
- parçalar sistemin içinde olmaktan etkilenir (ve sistemden ayrılınca değişir),
- bütün bir şey yapar,
- bütün, bir kişi tarafından özel ilgi alanı olarak tanımlanmıştır.

Sistem kelimesi her disiplinde kullanılır: inşaat mühendisi yaptığı yapıya, makine mühendisi kurduğu makineye, yazılım mühendisi bir program kümesine, elektrik mühendisi kurduğu devreye sistem der. Bölümün kendi derslerinde de sistem analizi, işletim sistemleri ve gömülü sistemler gibi farklı sistem anlayışları vardır.

### 3.2 Alt sistemler: modern araba

Modern bir arabada yaklaşık 100'ün üstünde mikrodenetleyici bulunur. Cam açma düğmesine basıldığında camı genel bir işlemci açmaz; yalnız o iş için ayrılmış bir mikrodenetleyici vardır. Farları ve klima motorunu da ayrı mikrodenetleyiciler kontrol eder. Bunların her biri bir alt sistemdir ve araba bu alt sistemlerden oluşan büyük bir sistemdir. Sistem bu kadar karmaşık olabileceği gibi bir alarm ya da adım sayar kadar basit de olabilir.

### 3.3 Sistemin kutu gösterimi ve denklemi

Sistem basitleştirmek için bir kutu olarak çizilir (ekrandan, 00:50:00). Örnek: ses yükseltme sistemi. Girişe zamanla değişen bir $x(t)$ sinyali gelir, sistem bunu yükseltip çıkışa verir. Hoca bunun matematiksel olarak nasıl yapılacağını sordu; cevap "genliği artırarak" oldu. Bütün değerler 10 ile çarpılırsa sinyal büyür:

$$y(t) = 10\,x(t)$$

Bu, sistemin denklemidir ve kutunun içinde ne olduğunu anlatır. Örneğin $t = 0$ anında $x(t) = 10$ ise $y(t) = 100$ olur (ekrandan, 00:50:00). Bu işlem her zaman anı için yapılır.

### 3.4 Giriş ve çıkış sayısına göre sistemler

- **SISO (Single Input, Single Output):** Bir giriş, bir çıkış. Ses yükseltici bu türdendir.
- **MISO (Multiple Input, Single Output):** Stüdyoda bas, vokal ve piyanonun önüne birer mikrofon konur, sesler işlenip tek bir çıkışta birleştirilir.
- **SIMO (Single Input, Multiple Output):** Tek bir ses girişinden hem erkek sesi hem çocuk sesi gibi iki çıkış üretilir.
- **MIMO (Multiple Input, Multiple Output):** Çok girişli, çok çıkışlı sistemler.

Sistem çok genel bir kavramdır ve her türlü yapılandırılabilir.

## 4. Geri Beslemeli Sistemler

### 4.1 Neden geri besleme?

Genel sistem şemasında giriş, işlem ve çıkışın yanında çoğu zaman bir geri besleme (feedback) yolu da bulunur. Hoca geri beslemeye ne zaman ihtiyaç duyulacağını sordu. Öğrencilerden "hata oluştuğunda" ve "dengede kalması gereken sistemlerde" cevapları geldi; hoca bunları doğru buldu.

Klima örneği: oda sıcaklığı ayarlanan bir değerin (ör. 22 derece) altına düşünce klima çalışsın, üstüne çıkınca dursun isteniyor. Kontrol olmazsa motor sürekli çalışır. Bunu önlemek için ortamın sıcaklığı bir sensörle ölçülüp geri beslenmelidir. Sıcaklık 16, 17, 18, 19 diye ayar değerine yaklaştıkça hata azalır ve motor daha yavaş çalıştırılabilir. Motor yalnız aç-kapa çalışıyorsa ayar değerine yaklaşıldığında kesilir. Özetle, bir sistemi uygun şekilde açıp kapatabilmek için çıkıştan geri besleme almak gerekir.

### 4.2 Arabalarda hız sabitleme sistemi

Slayt (ekrandan, 00:55:00): giriş işareti referans hız, rüzgar ve yokuş durumu; çıkış işareti arabanın hızıdır. Blok şema şöyledir:

```text
Kullanıcı arayüzü (aç/kapa, hız ayarla, artır/azalt)
        |
        v
Referans hız --(+)--> Hata --> Controller --> Throttle --> Plant (car) --+--> Velocity
                ^ (-)                          Wind, Hills ---^           |
                |                                                         |
                +------------------ Velocity sensor <---------------------+
```

Sürücü 100 km/sa hızdayken sabitleme tuşuna basar ve referans 100 olur. Araba gerçekte 90 km/sa ile gidiyorsa bu bilgi tekerlek üzerindeki hız sensöründen öğrenilir ve geri beslenir. Aradaki fark, yani hata, 10 km/sa'dir. Kontrolcü alt sistemi hata büyükse gaza daha çok, küçükse daha az basar; gaza basma oranını hataya göre belirler. Araba da ayrı bir sistem olarak modellenmiştir: gaza, rüzgara ve yokuşa göre bir hız üretir. Bu hız tekrar geri beslenir. Hız 90'dan 95'e, 98'e çıktıkça hata azalır ve gaz belli bir oranda sabitlenir. Bu örnek hem geri beslemenin neden kullanıldığını hem de bir sinyaller ve sistemler probleminin ne kadar karmaşık olabileceğini gösterir.

## 5. Dijital Sistem, Sürekli ve Ayrık Zaman Sinyali

### 5.1 Dijital sistem

Günümüzde neredeyse yalnız dijital sistemler kullanılır, çünkü veri depolama başta olmak üzere birçok avantajları vardır. Slayttaki tanım (ekrandan, 01:00:00): dijital sistem ayrık bilgi kümesini (girişler) ve ayrık iç bilgiyi (sistem durumu, system state) alır, ayrık bir bilgi kümesi (çıkışlar) üretir. Ayrık (discrete) girişten kasıt dijitalleştirilmiş veridir.

### 5.2 Sürekli zaman sinyali $x(t)$ ve ayrık zaman sinyali $x[n]$

Ders boyunca $x(t)$ sürekli zaman sinyali (continuous time signal), $x[n]$ ayrık zaman sinyali (discrete time signal) olarak adlandırılacak.

- **Sürekli zaman:** $t$ sonsuz hassasiyette bir değer olabilir. Örneğin $x(t) = \cos(2\pi t)$ fonksiyonunda $t = 1{,}114$ verilirse grafikten karşılık gelen değer okunur; fonksiyon her noktada süreklidir.
- **Ayrık zaman:** $n$ yalnız tam sayı değerler alabilir: $0, 1, 2, 3, 4$ olabilir ama $3{,}5$ olamaz. Yatay eksen $n$'dir ve sinyal yalnız bu noktalarda tanımlıdır; aldığı değerler de belirli seviyelerle sınırlıdır.

Ayrık sinyal sıralı bir dizi olarak verilebilir. Örneğin giriş $[2, 5, 10, 15]$ ise 10 ile çarpan bir sistem $[20, 50, 100, 150]$ çıkışını verir. Sayısal sinyalleri işlemek ve anlamak daha kolaydır, çünkü bir vektör ya da matrisle çalışılır; sürekli zaman sinyalinde işin teorisiyle daha çok uğraşılır.

### 5.3 Bilgisayar bir dijital sistemdir

Bilgisayara klavye, fare tıklaması ya da mikrofon yoluyla girişler gelir; içeride işlenir ve çıkış üretilir. Örneğin çevrim içi bir görüşmede mikrofondan ses, kameradan görüntü alınıp karşı tarafa gönderilir, karşı tarafın bilgileri de ekrana ve hoparlöre gelir. Her sistemin en az bir girişi ve bir çıkışı vardır; bu yüzden her şey bu kavramla değerlendirilebilir.

## 6. Sinyal Kavramı ve Kullanım Alanları

### 6.1 Tanım

Sinyal (işaret), herhangi bir fiziksel büyüklük hakkında bilgi taşıyan bir değişkendir; ya da fiziksel bir büyüklük hakkında bilgi taşıyan matematiksel fonksiyonlardır. Sinyaller zamana ya da başka bir eksene göre değişen çıktılar üretir.

### 6.2 Örnekler

Slayt (ekrandan, 01:20:00) bir RC devresi gösterir: kaynak $V_s$, direnç $R$, kondansatör $C$; $i(t)$ devredeki akım işareti, $v(t)$ kapasite üzerindeki gerilim işaretidir. Devreye gerilim uygulayıp uygulamama kararı ($V_s$) giriş, kapasite gerilimi çıkış olarak düşünülürse tam bir sistem elde edilir. Hoca $i(t)$'yi $t = 0$ anından sonra başlayan kosinüs benzeri periyodik bir dalga olarak çizdi.

Aynı slayttaki ikinci örnek "YES" kelimesinin ses sinyalidir: dikey eksen genlik (yaklaşık $-0{,}2$ ile $0{,}2$ arası), yatay eksen 0'dan 16 000'e kadar örnek numarasıdır. Kelimeyi söylemek 10 000 saniye sürmez; bu eksen saniyede çok sayıda örnek alınmasından kaynaklanır. Hoca saniyede belki 44 000 örnek alındığını, bu durumda kelimenin yaklaşık çeyrek saniyede söylendiğini belirtti. Bu yüzden bu sinyal aslında bir ayrık sinyal $x[n]$ gibi düşünülebilir: örneğin $x[6000]$ sorgulanınca 0,11 gibi bir değer döner.

### 6.3 Tek ve iki boyutlu sinyaller

Akım ve ses sinyallerinde her zaman anında tek bir değer vardır: bunlar tek boyutlu sinyallerdir ve $\mathbb{R}\to\mathbb{R}$ bir fonksiyon gibi düşünülebilir. Görüntüde ise iki konum vardır: $x$ ve $y$ ekseni. $(100, 100)$ noktasının parlaklığını öğrenmek için $I(100, 100)$ sorgulanır; $(50, 150)$ için de aynı şekilde. Görüntü iki girdi alıp bir çıktı (parlaklık) verdiği için $\mathbb{R}^2\to\mathbb{R}$ bir fonksiyondur. Sinyalin "matematiksel fonksiyon" olarak tanımlanması bu yüzdendir.

### 6.4 Kullanım alanları

Slayttaki kullanım alanları (ekrandan, 01:25:00): görüntü, müzik, tıbbi veri gibi verilerin sıkıştırılması; müzik sistemlerinde üç boyutlu ses izlenimi; cep telefonu haberleşme sistemleri; otomatik yüz ve ses tanıma; çocuklarla etkileşim kurabilen robotlar; uçak ve savaş simülasyonları; makine öğrenmesi ve yapay zeka.

- **Biyomedikal sinyaller:** MR, tomografi, akciğer filmi, kalp ritmi.
- **Uydu görüntüleri ve sıkıştırma:** Yer gözlem uyduları alçak (LEO) ya da yer eşzamanlı (GEO) yörüngelerde dolaşırken gördükleri alanın sürekli fotoğrafını çeker, bu görüntüleri bir haberleşme uydusu üzerinden yeryüzüne indirir (ekrandan, 01:25:00, tahtadaki çizim). Tek bir uydu günde yaklaşık 5 TB veri indirebilir ve bu verilerin hepsi saklanır. Hastanelerde de hastaların röntgen ve MR görüntüleri ileride takip için saklanmalıdır. Bu yüzden sıkıştırma büyük veri çağında da çok önemli bir konudur ve sinyaller ve sistemlerin bir alt dalı gibi düşünülebilir.
- **Üç boyutlu ses:** Sinemadaki mikrofon ve hoparlör yerleşimi ile insan üzerindeki etkinin araştırılması.
- **Hücresel haberleşme:** Telefon mikrofonundan alınan analog ses dijitale çevrilir, kodlanıp baz istasyonuna, oradan karşı tarafın en yakın baz istasyonuna ve kullanıcıya iletilir.
- **Yüz ve ses tanıma:** Akla yapay zeka gelse de kavram olarak sinyaller ve sistemlerin içindedir.

## 7. Sensörden Hoparlöre: ADC, İşleme ve DAC

Hoca bu şemanın bütün dersin hikayesini anlattığını söyledi (ekrandan, 01:30:00):

```text
Konuşan kişi -> Mikrofon -> x(t) (sürekli zaman, analog) -> ADC
  -> x[n] (ayrık zaman, dijital) -> Dijital sistem (işleme, depolama)
  -> y[n] -> DAC -> y(t) (analog) -> Hoparlör
```

Konuşmanın ses titreşimleri başka bir enerji formundadır. Mikrofon bu enerjiyi elektriksel sinyale çevirir. Mikrofon yerine başka sensörler de olabilir: bir roketteki basınç bir basınç sensörüyle, bir kameraya gelen ışık CCD (Charge Coupled Device) sensörüyle elektriksel sinyale dönüştürülür. CCD'deki her pikselde ışık bir kondansatörü şarj eder; çok ışık çok, az ışık az şarj demektir. Böylece parlaklık ölçülmüş olur.

Sensör çıkışı sürekli zaman sinyali $x(t)$'dir. Ama bilgisayarlar ve telefonlar dijital olduğu için sinyalin ayrık hale, $x[n]$'e dönüştürülmesi gerekir. Bu işleme analog-dijital dönüştürme (Analog to Digital Conversion, ADC) denir. Dijital sistemde konuşmacı tanıma, ses yükseltme, eko ekleme gibi işlemler yapılabilir ve sinyal depolanabilir. Sonuç hoparlörden dinlenmek istenirse $y[n]$ tekrar sürekli zaman sinyali $y(t)$'ye çevrilmelidir, çünkü hoparlör girişinde sürekli zaman sinyali ister. Bu da dijital-analog dönüştürmedir (DAC).

### 7.1 Tipik bir ölçüm sistemi

Slayttaki ölçüm zinciri (ekrandan, 01:45:00):

```text
Fizyolojik ya da dış enerji -> Transducer -> Amplifier/Detector -> Analog Signal Processing
  -> [Bilgisayar: Analog-to-Digital Converter -> Signal Storage or Buffering
      -> Signal Processing -> Display]
```

Dönüştürücüler (transducer) fiziksel büyüklüğü enerji formunu değiştirerek elektriksel sinyale çevirir. Bu sinyal çok zayıf olabilir; daha iyi algılanması için analog bir yükselteç ya da dedektör eklenir. Biyomedikalde sık görülen örnek nabızdır: nabız bilgisi basınçla alınır ama çok zayıftır, yükseltilmesi gerekir; çevreden gelen gürültü bir filtreyle süzülür. Sonra bilgisayarda analogdan dijitale çevrilir, depolanır ya da tamponlanır, işlenir ve ekranda gösterilir.

## 8. Fourier Domeni: Analiz, Sentez ve Filtreleme

Bir öğrenci sohbetten modüler ses sentezleme kitleriyle ilgili bir soru yazdı; hoca bir örnek ya da link gelirse dersin sonunda bakabileceklerini söyledi ve konuyu ses analizi ve sentezine bağladı.

Hoca üç mikrofonlu bir sistem çizdi (ekrandan, 01:35:00):

$$m_1(t) = \cos(2\pi\,100\,t),\quad m_2(t) = \cos(2\pi\,50\,t),\quad m_3(t) = \cos(2\pi\,20\,t)$$

Sistem bunları toplar: $y = m_1 + m_2 + m_3$. $y(t)$ dinlenebilir ve çizdirilebilir, ama zamanda yalnız sinyallerin karışmış hali görülür; hangi frekansların hangi oranda bulunduğu anlaşılmaz. Bunun için sinyal başka bir uzaya, Fourier domenine taşınır. Fourier domeni örneğin 100 Hz'de 2 birimlik, 50 Hz ve 20 Hz'de 1'er birimlik bir bileşen olduğunu söyler.

<!-- BELİRSİZ: Hoca Fourier domeni anlatımında 100 Hz bileşenin genliğini 2 olarak söyledi, oysa tahtadaki $m_1$'in katsayısı 1'dir. Örnek büyük olasılıkla genlik farkını göstermek için sözlü değiştirildi. -->

Hoca bunu bir limonataya benzetti: limonatayı içen kişi, içine ne kadar limon, ne kadar nane konduğu söylenmese de tadına bakarak oranları anlar. Ses ve görüntü için de aynı şey geçerlidir: sesin içinde hangi tonlar var ve nasıl dağılmış, Fourier domeninde görülür.

Fourier domeninde istenmeyen bir bileşen silinebilir. Örneğin 50 ve 20 Hz tutulup 100 Hz silinir ve ters dönüşümle zamana geri dönülür; bu işleme filtreleme denir. Zamandan Fourier domenine geçiş **analiz**, geri dönüş **sentez**dir; analiz ve sentez denklemleriyle iki yönlü geçiş yapılır. Bir sinyalin Fourier domeni katsayılarını saklayarak sıkıştırma da yapılabilir; JPEG görüntü sıkıştırma arka planda bu tür katsayıları kaydetmeye dayanır.

> **Ek bilgi (derste anlatılmadı):** JPEG büyük olasılıkla Fourier dönüşümünün kendisini değil, ona yakın bir dönüşüm olan ayrık kosinüs dönüşümünü (DCT) kullanır. Fikir aynıdır: frekans katsayılarının önemli olanları saklanır, küçük olanlar atılır.

## 9. Analog ve Dijital İşleme

**Soru:** Analog sinyali dijitale çevirmeden işleyen, analog çalışan sistemler var mı? **Cevap:** Eskiden hep böyleydi; dijital sistemler pahalı, üretimi zor ve az yaygındı.

Hoca bir analog ses inceltme sistemi tasarımını anlattı (ekrandan, 01:40:00). Önce kağıt üzerinde, giriş $m_1(t)$'yi çıkış $y(t)$'ye götürecek bir denklem kurulur:

$$y(t) = m_1(t) + \frac{\partial m_1(t)}{\partial t} + \dots$$

Denklemde ikinci türev ve katsayılar da bulunabilir; yani bir diferansiyel denklem çıkar. Bu denklemi gerçeklemek için devreye direnç ve türev alma işi için kondansatör eklenir. Denklem ikinci dereceden olduğu için iki direnç-kondansatör hücresi gerekir. Sonuçta yalnız tek bir iş için tasarlanmış, analogdan analoga çalışan bir sistem elde edilir.

Hoca analog sistemin avantajını ve dezavantajlarını sordu. Öğrencilerden "veri kaybı yok" ve "programlanabilir değil" cevapları geldi.

- **Avantajlar:** Veri kaybı yoktur. Çok hızlı çalışır: dönüştürme gecikmesi olmadığından giriş anında çıkışa gelir. Bu yüzden haberleşmede hızlı iletim amacıyla analog sistemler hâlâ kullanılır.
- **Programlanamaz:** Sesi kalınlaştırmak gibi yeni bir iş için sistem analizi baştan yapılmalı, denklemin devre karşılığı bulunmalı ve elemanlar değiştirilmelidir. İyi bir sistem için denklemin derecesi yüksek olur ve devre direnç, kapasite, bobin eklendikçe çok büyür.
- **Kararlı değildir:** Direnç ısındığında aynı değeri göstermez (ör. 110 değerli bir direnç ısınınca 98 gibi davranabilir); elemanların toleransları vardır.
- **Depolama zordur:** Ancak manyetik bant ya da kaset gibi ortamlara kaydedilebilir.

Dijitale geçilmesinin sebebi depolayabilmek, iyi işleyebilmek ve yalnız kodu değiştirerek istenen işlemi yapabilmektir. Bilgisayarda bir ses dosyası yüklenir, bir sayıyla çarpılır, üstüne başka bir ses eklenir; hepsi koddan değiştirilebilir.

## 10. Analog-Dijital Dönüştürme: Örnekleme, Kuantalama, Kodlama

### 10.1 Analog ve dijital sinyal

Analog sinyal sürekli bir değişkendir ve sonsuz çözünürlüğe sahiptir. Onu ayrık bir diziye dönüştürürken bir şeyler kesinlikle kaybedilir, ama karşılığında daha verimli bir işleme yaklaşımı kazanılır. Sürekli zaman sinyali yuvarlak parantezle gösterilir ve normal `plot` ile çizilir. Ayrık sinyal köşeli parantezle $x[n]$ yazılır, yatay ekseni $n$'dir ve yalnız tam sayılarda değeri vardır; `stem` ile çizilir. Örneğin $x[0]=0$, $x[1]=2$, $x[2]=3$ ise sinyal bir dizi ya da vektör olarak tanımlanabilir ve dijital sinyal işleme bu vektör üzerinde yapılır.

**Soru:** Analog-dijital dönüştürme kavramını daha önce gördünüz mü? **Cevap:** Öğrenciler mantık devreleri dersinde gördüklerini söyledi.

### 10.2 Üç aşama

Hocaya göre ADC'nin üç aşaması vardır: örnekleme, kuantalama ve kodlama (ekrandan, 01:55:00; slayttaki PCM kodlayıcı şeması: Sampling → Quantizing → Encoding → Digital data).

<!-- BELİRSİZ: Slayt başlığında "ADC consists of four steps to digitize an analog signal" yazıyor (ekrandan, 01:50:00), hoca ise üç aşama sayıyor. Dördüncü adım slaytta görünmüyor; büyük olasılıkla örnekleme öncesi filtreleme ya da örnekle-tut adımıdır. -->

> **Hocanın vurgusu:** Dersin bu kısmı önemlidir. Analog sinyalin iki temel özelliği vardır: zamanda süreklidir (continuous in time) ve genlikte süreklidir (continuous in amplitude).

Herhangi bir $t$ anında (ör. $t = 1{,}112$) fonksiyona sonsuz çözünürlükte bir değer verilebilir ve çıkışta da sonsuz çözünürlükte bir değer alınır. Sinyal hem zamanda hem genlikte ayrıklaştırılmalıdır.

### 10.3 Örnekleme

Analog sinyal belirli aralıklarla örneklenir. Örnekleme periyodu $T_s = 0{,}1$ s ise her 0,1 saniyede bir örnek alınır (ekrandan, 01:55:00). 0,1 s'deki örnek birinci, 0,2 s'deki ikinci örnektir; zaman ekseni örnek eksenine dönüşür. 0,3 s'de alınan örnek için $0{,}3 = 3 \times T_s = 3 \times 0{,}1$ olduğundan bu örnek $n = 3$'tür:

$$x[n] = x(nT_s)$$

Frekans ile periyot ters orantılıdır:

$$f_s = \frac{1}{T_s} = \frac{1}{0{,}1} = 10\ \text{Hz}$$

Yani saniyede 10 örnek alınır.

### 10.4 Kaç örnek almalı? Nyquist kriteri

Hoca ses sinyali için saniyede kaç örnek alınması gerektiğini sordu. Bir öğrenci çok büyük bir sayı önerdi, bir başkası az alınırsa sesin robot gibi kesik kesik olacağını, ne kadar çok alınırsa o kadar iyi olduğunu söyledi. Bir başka öğrenci insanın duyduğu frekans aralığına göre seçilmesi gerektiğini yazdı.

Hoca önce oda sıcaklığı örneğini verdi: sıcaklık bir anda değişmez, kademeli değişir. Saniyede bir milyon örnek almaya gerek yoktur; saniyede bir, hatta iki saniyede bir örnek yeterlidir, çünkü ölçülen değer (ör. 26 derece) değişmemektedir.

Asıl ölçüt sinyalin frekansıdır. Sinyal hızlı değişiyorsa bu değişimleri yakalamak için daha sık, yavaş değişiyorsa daha seyrek örneklenir. Nyquist kriterine göre örnekleme frekansı sinyalin maksimum frekansının iki katından büyük seçilmelidir:

$$f_s > 2 f_{max}$$

Örneğin maksimum frekansı 100 Hz olan bir sinyal için $f_s$ 200 Hz'den büyük seçilmelidir. Gereğinden fazla örneklenirse dijital veri boşuna büyür ve onu işleyen sistem (ör. içerideki bir konvolüsyon işlemi) bir yerine bir milyon veriyle uğraşır.

Slayt (ekrandan, 02:05:00) bir sinüsün farklı örnekleme oranlarında geri elde edilmesini gösterir; solda gerçek sinyal, sağda örnekleme sonrası:

| Durum | Örnekleme frekansı | Sonuç |
|---|---|---|
| a. Nyquist oranında örnekleme | $f_s = 2f$ | Her tepe ve çukurdan bir örnek; üçgen dalga biçiminde geri elde edilir |
| b. Aşırı örnekleme (oversampling) | $f_s = 4f$ | Tepe, çukur ve sıfır geçişleri yakalanır |
| c. Yetersiz örnekleme (undersampling) | $f_s = f$ | Sinyalin biçimi kaybolur, çok daha yavaş bir dalga görünür |

İki katın altında örneklenirse işaretin formu kaybolur; bu hiç istenmez. Bu yüzden her durumda işaret frekansının iki katından büyük bir örnekleme frekansı önerilir.

### 10.5 Örnekle-tut devresi

Günümüzde kullanılan örnekleme yapısını hoca şöyle çizdi: giriş sinyali ile bir kondansatör arasında bir anahtar vardır. Anahtar $T_s$'nin her katında, yani $nT_s$ anlarında kapanıp açılır. Kapandığında giriş gerilimi kondansatörü şarj eder; açıldığında kondansatör o anki genlik değerini tutar ve bir sonraki örneklemeye ($2T_s$) kadar korur. Sonraki anda yeni gerilim seviyesine çıkılır. Bu "örnekle ve tut" (sample and hold) işlemi sinyali zamanda ayrık hale getirir; ardından kuantalama yapılır. Slaytta ideal ve doğal (natural) örnekleme gibi üç örnekleme yolu da sayıldı.

### 10.6 Kuantalama

Örnekleme yalnız zamanda ayrıklaştırır (sampling in time). Örneklenmiş genlik değeri hâlâ $1{,}22375\ldots$ gibi sonsuz çözünürlüklüdür (ekrandan, 02:00:00) ve bilgisayarda tutulamaz. Bu yüzden genlikler belirli seviyelere çekilir; slayttaki kuantalanmış sinyalde 8 seviye vardır. İki seviyenin arasında kalan bir değer en yakın seviyeye çekilir.

Hocanın örneğinde seviyeler $10, 20, \dots, 100$ gibidir ve 75 değeri 70'e çekilir.

<!-- BELİRSİZ: 75, 70 ile 80'e eşit uzaklıktadır; hangi seviyeye çekileceği yuvarlama kuralına bağlıdır. Hoca seviyeleri sayarken 90'ı atladı; büyük olasılıkla 10'dan 100'e 10 seviye kastedildi. -->

### 10.7 Kodlama

Seviyeler belli olduktan sonra bir sözlük kurulur. 10 sembol varsa 4 bitle tutulabilir ($2^3 = 8 < 10 \le 16 = 2^4$): birinci seviyeye $0000$, ikinciye $0001$, üçüncüye $0010$ verilir. Böylece veri dijitalleşmiş olur.

> **Hocanın vurgusu:** Örnekleme zamanda, kuantalama genlikte ayrıklaştırır. Dijital veri bu aşamaların hepsinden geçmiş veridir. Ayrık zaman sinyali (discrete time signal) ise yalnız örneklenmiş sinyaldir; ikisi aynı şey değildir. Ayrık zaman sinyali için yalnız örneklemek yeterlidir.

### 10.8 Seviye sayısı ve çözünürlük

Örneklemede en önemli faktör örnekleme periyodu ya da frekansı, kuantalamada ise kaç seviyeye bölündüğüdür. $B$ bitlik kuantalama $L = 2^B$ seviye verir; 12 bitlik kuantalama $2^{12}$ seviye demektir. Telefon kameraları ve ses dijitalleştiren yapılar da belirli bir seviye sayısıyla çalışır.

> **Ders sonrası not:** Hoca 8 bitin "$2^8$'den 255 seviye" verdiğini söyledi; doğrusu $2^8 = 256$ seviyedir (0 ile 255 arası değerler).

Örnek: $-20$ V ile $+20$ V arasında değişen bir sinyal önce örneklenir; örnekler $18{,}12$ gibi küsuratlı değerlerdir. 2 bitlik kuantalamada $2^2 = 4$ seviye vardır ve her örnek en yakın seviyeye atanır. 3 bitlik kuantalamada $L = 2^3 = 8$ seviye olur ve 40 V'luk aralık 8'e bölünür:

$$\Delta = \frac{20 - (-20)}{8} = 5\ \text{V}$$

$[-20, -15)$ aralığındaki değerler orta nokta $-17{,}5$ V'a, $[-15, -10)$ aralığındakiler $-12{,}5$ V'a çekilir. Son olarak her aralığa bir kod verilir.

<!-- BELİRSİZ: Altyazıda iki aralığa da "001" kodu verilmiş görünüyor (02:08:50); büyük olasılıkla ilk aralık $000$, ikincisi $001$ olarak kastedildi. -->

### 10.9 Görüntüde kuantalamanın etkisi

Hoca farklı bit derinliklerindeki gri tonlu görüntüleri gösterdi. Kameranın sensörü 1 bitlik olsaydı görüntü $2^1 = 2$ seviyeyle, yani yalnız siyah ve beyazla ifade edilirdi. 2 bitlik sensör $2^2 = 4$ seviye verir: siyah, koyu gri, açık gri ve beyaz. Günümüz görüntülerinin çoğu 8 bitliktir; bazı uydu görüntüleri 12 bitliktir ve gri tonları çok yumuşak geçer.

## 11. Veri Boyutu Hesapları

### 11.1 ADC çözünürlüğü

Slayttaki soru: 12 bitlik bir ADC'nin girişi 0 ile 10 V arasında değişiyor; doğruluğu (çözünürlüğü) nedir? Seviye sayısı $L = 2^{12} = 4096$'dır. Aralık $10 - 0 = 10$ V'tur:

$$\Delta = \frac{10}{2^{12}} = \frac{10}{4096} \approx 0{,}0024\ \text{V}$$

> **Ek bilgi (derste anlatılmadı):** Bazı kaynaklar çözünürlüğü $\dfrac{V_{max}-V_{min}}{2^B - 1}$ olarak tanımlar; 12 bit için fark çok küçüktür ($10/4095 \approx 0{,}00244$ V).

### 11.2 Ses dosyasının boyutu

Soru (ekrandan, 02:15:00): 10 s uzunluğunda, 16 bit çözünürlükte, $f_s = 44\,000$ Hz olan sıkıştırılmamış bir ses ne kadar yer kaplar? Öğrencilerden "$44 \times 10 \times 16$, hepsini çarparım" gibi cevaplar geldi; hoca doğru yolda olduklarını söyledi.

- Bir örnek 16 bit ile tutulur.
- Saniyede 44 000 örnek alınır (44 000 sample per second, ya da 44 kilosample per second).
- Bir saniyede $44\,000 \times 16 = 704\,000$ bit.
- 10 saniyede bunun 10 katı:

$$10 \times 44\,000 \times 16 = 7\,040\,000\ \text{bit} = 880\,000\ \text{bayt} \approx 0{,}88\ \text{MB}$$

Bitten bayta, kilobayta ya da megabayta çevirmek ayrı bir adımdır.

### 11.3 Renkli görüntünün boyutu

Soru: 100 × 100 çözünürlüğünde, piksel başına 8 bit derinlikte renkli bir görüntü ne kadar yer kaplar? Renkli görüntü kırmızı, yeşil ve mavi bantları içerir. Gri tonlu görüntü $100 \times 100 \times 1$ boyutlu bir matristir, renkli görüntü ise $100 \times 100 \times 3$:

$$100 \times 100 \times 3 \times 8 = 240\,000\ \text{bit} = 30\,000\ \text{bayt}$$

Bu sıkıştırılmamış durumdur; sıkıştırma bu dersin konusu değildir.

> **Hocanın vurgusu:** Bu tarz sorular çeşitlendirilebilir ve sınavlarda karşınıza çıkabilir.

## 12. MATLAB'a Giriş: Sinyal Üretmek ve Dinlemek

### 12.1 Temel komutlar

`clear all` (ya da `clear`) çalışma alanındaki değişkenleri siler, `clc` komut penceresini temizler (ekrandan, 02:20:00). `x = 1` yazılınca $x$ çalışma alanında görünür. `y = ones(1, 8)` gibi bir komutla sekiz tane 1'den oluşan bir vektör üretilir. `plot(y)` sinyali sürekli çizgi olarak, `stem(y)` ise her örnekte ayrı bir çubuk olarak, yani dijital sinyal gibi çizer.

### 12.2 100 Hz'lik kosinüs

Hoca bir kosinüsün sesini duymak için yeni bir betik (`.m` dosyası) açtı. Ekrandaki kod (ekrandan, 02:25:00):

```matlab
Fs = 8000;
t = 0:1/Fs:1;
f = 100;
x = cos(2*pi*f*t);
plot(x);
```

Sinyal $x(t) = \cos(2\pi f t)$ biçimindedir. Hoca önce $f_s$'yi kullanmadan $x$'i yazıp bunun doğru olup olmadığını sordu; bir öğrenci $t$'nin tanımlı olmadığını söyledi. $t$, 0'dan 1'e $1/F_s$ adımlarla tanımlanınca kosinüs örneklenmiş olur. Hoca önce $F_s = 10$ alıp $t$'nin $0, 0{,}1, 0{,}2, \dots$ ilerlediğini kontrol etti. $F_s = 8000$ için $t$ vektörü 8001 elemanlıdır (0 ve 1 dahil); hoca bunu yaklaşık 8000 örnek olarak yorumladı. Grafik yakınlaştırılınca kosinüs dalgaları görünür.

### 12.3 Sesi dinlemek

`sound(x, Fs)` komutu vektörü verilen örnekleme oranıyla çalar. Derste önce 1000 Hz, sonra 500 Hz'lik ses dinletildi. Ardından 1000, 2000 ve 3000 Hz'lik üç kosinüs toplanarak farklı bir ses elde edildi; katsayılar değiştirilerek sesle oynanabilir.

### 12.4 Hazır tren sesi

MATLAB'da hazır bir tren sesi vardır. `ses = load('train.mat');` ile yüklenince `ses` adında bir yapı (struct) oluşur (ekrandan, 02:30:00). İçinde 12 880 × 1 boyutlu `y` vektörü ve $F_s = 8192$ Hz vardır; yani ses bir saniyeden biraz uzundur ($12\,880 / 8192 \approx 1{,}57$ s). `plot(ses.y)` ile çizilir, `sound(ses.y, ses.Fs)` ile dinlenir; yapının elemanlarına noktayla erişilir.

**Soru:** Dijital sentezleyiciler de bu şekilde mi üretiliyor? **Cevap:** Dijital bir ses (ör. robot sesi) bu şekilde üretilebilir. Ters yönde de çalışılır: insanların farklı harfleri ve sesleri söylerken hangi frekansları çıkardığı önce analiz edilir, bu analize dayanarak her sesin yapısı kurulur ve istenildiği gibi değiştirilir.

Genliği düşürmek için ses bir sayıyla çarpılır (ör. `output = 0.1*ses.y`) ve `output` çalınır.

### 12.5 Yankı denemesi

Ekrandaki kod (ekrandan, 02:35:00):

```matlab
ses = load('train.mat');
plot(ses.y);
output = ses.y(1:end-300+1) + 0.5*ses.y(300:end);
sound(output, ses.Fs);
```

Hoca öğrencilere bunun ne yaptığını sordu; bir öğrenci "tersten ve düzden aynı anda çalıyor" dedi. Hoca yankı eklemek istediğini açıkladı: kapalı bir ortamda konuşurken daha önce çıkan ses duvara çarpıp mevcut sesin üstüne biner. Kodda ses, kendisinin 299 örnek kaydırılmış ve 0,5 ile ölçeklenmiş bir kopyasıyla toplanır; çıkış $12\,880 - 300 + 1 = 12\,581$ örnek uzunluğundadır.

> **Ders sonrası not:** $k$'inci çıkış örneği $y[k] + 0{,}5\,y[k+299]$'dur; iki kopya arasında 299 örnek, yani $F_s = 8192$ Hz'de yaklaşık 36,5 ms fark vardır.

Hoca gerçek yankının bu şekilde değil, daha çok konvolüsyonla yapıldığını ve bunun ileride görüleceğini söyledi. Ses sinyali tek boyutlu olduğu için görmek ve yorumlamak kolaydır; bir konuşma sesi de aynı şekilde yüklenip incelenebilir, çalınabilir ve değiştirilebilir.

## Örnek Sorular

**1.** (derste sözlü, 01:54:05) Bir ses sinyali için saniyede kaç örnek almalıyız? Az alırsak ne olur, çok alırsak ne olur?

> **Cevap (derste verildi):** Örnek sayısı sinyalin frekansına bağlıdır. Nyquist kriterine göre $f_s > 2f_{max}$ seçilmelidir. Az örnekte sinyalin biçimi kaybolur; çok örnekte veri boşuna büyür ve işleme yükü artar. Oda sıcaklığı gibi yavaş değişen sinyaller çok seyrek örneklenebilir.

**2.** (ekrandan, 01:55:00) Örnekleme periyodu $T_s = 0{,}1$ s ise örnekleme frekansı nedir ve $t = 0{,}3$ s'de alınan örnek hangi $n$'ye karşılık gelir?

> **Cevap (derste verildi):** $f_s = 1/0{,}1 = 10$ Hz. $0{,}3 = 3 \times 0{,}1$ olduğu için $n = 3$.

**3.** (derste sözlü, 02:12:06) 12 bitlik bir analog-dijital dönüştürücünün girişi 0 ile 10 V arasında değişiyor. Doğruluğu nedir?

> **Cevap (derste verildi):** $L = 2^{12} = 4096$ seviye; $\Delta = 10/4096 \approx 0{,}0024$ V.

**4.** (ekrandan, 02:15:00) 10 s uzunluğunda, 16 bit çözünürlükte, $f_s = 44\,000$ Hz olan ses ne kadar yer kaplar?

> **Cevap (derste verildi):** $10 \times 44\,000 \times 16 = 7\,040\,000$ bit $= 880\,000$ bayt.

**5.** (derste sözlü, 02:16:54) 100 × 100 çözünürlüğünde, piksel başına 8 bit derinlikte renkli bir görüntü ne kadar yer kaplar?

> **Cevap (derste verildi):** $100 \times 100 \times 3 \times 8 = 240\,000$ bit $= 30\,000$ bayt.

**6.** (derste sözlü, 02:18:08) 320 × 640 çözünürlüğünde, 8 bitlik renkli bir kamerayla 10 saniye video kaydı alınıyor. Sıkıştırılmamış kayıt ne kadar yer kaplar?

> **Çözüm (derste verilmedi):** Soruda kare hızı verilmedi; hoca soruyu ödev gibi bıraktı. Saniyedeki kare sayısı $F$ ise boyut $320 \times 640 \times 3 \times 8 \times F \times 10$ bittir. Örneğin $F = 30$ kare/s varsayılırsa $1\,474\,560\,000$ bit $= 184\,320\,000$ bayt $\approx 184{,}3$ MB olur (python ile hesaplandı).

**7.** (ekrandan, 02:35:00) `output = ses.y(1:end-300+1) + 0.5*ses.y(300:end);` satırı ne yapar?

> **Cevap (derste verildi):** Sesi, kendisinin kaydırılmış ve 0,5 ile ölçeklenmiş bir kopyasıyla toplayarak yankıya benzer bir etki üretir. Gerçek yankı konvolüsyonla modellenir.

## Dersin Toparlaması

Bu ilk derste sinyaller ve sistemlerin temel kavramları tanıtıldı. Sistem, tanımlı bir amaç için birlikte çalışan bileşenler olarak tanımlandı, kutu gösterimi ve $y(t) = 10\,x(t)$ gibi bir sistem denklemi verildi, SISO/MISO/SIMO/MIMO ayrımı ve geri beslemenin rolü klima ve hız sabitleme örnekleriyle anlatıldı. Sinyal, bilgi taşıyan bir fonksiyon olarak ele alındı; sesin tek, görüntünün iki boyutlu olduğu, sürekli zaman sinyali $x(t)$ ile ayrık zaman sinyali $x[n]$ arasındaki fark ve sensörden hoparlöre uzanan ADC-işleme-DAC zinciri gösterildi. Fourier domeninin analiz, sentez, filtreleme ve sıkıştırmadaki yerine kısaca değinildi.

Dersin ikinci yarısı analog-dijital dönüştürmeye ayrıldı: örnekleme (zamanda ayrıklaştırma, $f_s = 1/T_s$, Nyquist kriteri $f_s > 2f_{max}$, örnekle-tut), kuantalama (genlikte ayrıklaştırma, $L = 2^B$ seviye) ve kodlama. Bunlara dayanarak ADC çözünürlüğü ile ses ve görüntü dosyalarının boyutu hesaplandı. Son olarak MATLAB'da kosinüs sinyalleri üretilip dinlendi ve hazır bir tren sesi üzerinde genlik değiştirme ve yankı denemesi yapıldı. Hoca yankının asıl olarak konvolüsyonla modellendiğini ve bunun ileriki derslerde ele alınacağını belirtti.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
