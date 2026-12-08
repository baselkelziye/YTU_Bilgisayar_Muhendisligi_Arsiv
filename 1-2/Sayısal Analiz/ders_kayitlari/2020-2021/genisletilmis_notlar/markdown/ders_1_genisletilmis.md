# Ders 1 Genişletilmiş Notu: Sayısal Analize Giriş, Analitik ve Sayısal Çözüm

> Bu not, ders kaydının altyazısından ve ekran görüntülerinden hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin amacı ve yeri
- 2. Problemden denkleme: havuz problemi
- 3. Analitik çözüm ve sınırları
- 4. Sayısal çözüm, kesin çözüm ve optimum çözüm
- 5. Sistem modeli: akıllı sera ve Newton'un soğuma denklemi
- 6. Dersin konularına genel bakış
- 7. Sayısal türev: dizinin türevi
- 8. Türev, integral ve kontrol sistemleri
- 9. Matris işlemleri ve doğrusal sistemler
- 10. Eğri uydurma: interpolasyon ve regresyon
- 11. Sayısal analiz nedir: bilgisayarın avantajları
- 12. Analitik ve sayısal yöntemlerin karşılaştırılması
- Örnek Sorular

## 1. Dersin amacı ve yeri

Sayısal analiz dersi, önceki matematik derslerinde (lise matematiği, kalkülüs) öğrenilen türev, integral ve lineer cebir bilgisini algoritmayla birleştirip farklı bir bakış açısı kazandırmayı amaçlar. Ders, matematik bilgisi ile algoritma bilgisi arasında bir köprü olarak düşünülebilir.

Farklı üniversitelerin mühendislik bölümlerinin müfredatlarına bakıldığında bu ders "sayısal analiz", "sayısal yöntemler", "numerik analiz", "numerik yöntemler" gibi adlarla hemen her bölümde, genellikle ilk yıllarda karşımıza çıkar. Bunun nedeni, bütün mühendislik dallarının geleneksel (analitik) denklem çözme yöntemleriyle çözemedikleri problemleri sayısal yöntemlerle çözmesidir.

Günümüzde bu yöntemlerin çoğu için hazır fonksiyonlar ve paket programlar vardır: girdi verilir, sonuç alınır. Bu yüzden yöntemler ezberlenecek şeyler değildir. Dersten alınması gereken, yöntemlerin "ruhunu" öğrenmek ve algoritma bilgisine bir şeyler katmaktır.

> **Hocanın vurgusu:** Algoritma ezberlenerek öğrenilmez. Kendi proje yaptırdığı öğrencilerde de en çok gördüğü şey algoritmanın ne kadar önemli olduğudur.

Ders slayt üzerinden değil, büyük ölçüde grafik tablette yazarak ve soru çözerek işlenecek bir derstir; çünkü içeriği matematiksel işlemlerden oluşur.

## 2. Problemden denkleme: havuz problemi

Sayısal analizin ne olduğunu anlatmak için hoca liseden bilinen havuz problemiyle başladı. Bir havuzda üç musluk olsun: $T_1$ ve $T_2$ musluğu havuzu dolduruyor, $T_3$ musluğu boşaltıyor. Her musluğun havuzu ne kadar sürede doldurduğu ya da boşalttığı biliniyor. Havuz boşken üç musluk birden açılırsa havuz ne zaman dolar?

Burada sürekli bir dolma ve aynı anda bir boşalma vardır. Çözüm için verilerden bir denklem kurmak gerekir. Birinci musluk birim zamanda havuzun $\frac{1}{T_1}$'ini, ikinci musluk $\frac{1}{T_2}$'sini doldurur; üçüncü musluk $\frac{1}{T_3}$'ünü boşaltır. Birim zamanda yapılan iş bu kesirlerin toplamıdır ve bu iş $t$ süre yapıldığında havuz dolar:

$$\left(\frac{1}{T_1}+\frac{1}{T_2}-\frac{1}{T_3}\right)t = 1 \ \text{(bir havuz)}$$

Tahtada musluklar $T_1$, $T_2$ (üstte, dolduran) ve $T_3$ (altta, boşaltan) olarak çizildi, süreleri $t_1$, $t_2$, $t_3$ ile gösterildi ve havuzun hacmi $V$ ile adlandırıldı; denklem $\left(\frac{1}{t_1}+\frac{1}{t_2}-\frac{1}{t_3}\right)\cdot t = V$ biçiminde yazıldı (ekrandan, 00:45:00).

### 2.1 Sayısal örnek

Birinci musluk havuzu 3 saatte, ikinci musluk 4 saatte dolduruyor, üçüncü musluk 5 saatte boşaltıyor. 3, 4 ve 5'in ortak katı 60'tır. Kesirler 20, 15 ve 12 ile genişletilir:

$$\frac{1}{3}+\frac{1}{4}-\frac{1}{5}=\frac{20}{60}+\frac{15}{60}-\frac{12}{60}=\frac{23}{60}$$

Hoca sayılar "kötü geldiği" için havuzu 46 alıp $\frac{23}{60}t=46$ denklemini yazdı ve $t=120$ buldu (tahtada $V=46$ ve kutu içinde $t=120$; ekrandan, 00:45:00).

İkinci yol hız üzerinden düşünmektir: havuz 60 birim kabul edilirse birinci musluk saatte 20, ikinci 15 birim doldurur (yapıcı etki), üçüncü 12 birim boşaltır (yıkıcı etki). Tahtada bu $+20V$, $+15V$, $-12V$ diye yazıldı. Net hız $35-12=23$ birim/saattir.

> **Ders sonrası not:** Hoca havuzu "46" alıp $t=120$ buldu; bu, kesir olarak verilen hızlarla havuz hacmini karıştırır. Doğrusu havuzu 1 birim almaktır: $\frac{23}{60}t=1 \Rightarrow t=\frac{60}{23}\approx 2{,}61$ saat. Hız yolunda da (havuz 60 birim, net hız 23 birim/saat) $t=\frac{60}{23}$ saat bulunur. Sürenin birimi, verilen sürelerin birimiyle aynıdır.

Bu problemin genel çözümü, sayısal sonuçtan çok bu denklemi kurabilmektir. Bütün yöntemlerde ortak olan şey bir denklem üretmek zorunda olmamızdır.

### 2.2 Türev içeren denklemler

Denklem her zaman bu kadar basit olmayabilir. Zamana bağlı bir sistemde $y=f(x)$ yalnız $x$'in şu anki değerine değil, $y$'nin türevlerine de bağlı olabilir. Tahtaya örnek olarak şu yazıldı (ekrandan, 00:45:00):

$$y=f(x)=y''+y'x+2x$$

Bir ortamın sıcaklığı ya da başka bir fiziksel durum böyle bir denklemle anlatılabilir. Her durumda önce denklem (denklem sistemi) kurulur, sonra problem bu denklem çözülerek çözülür.

## 3. Analitik çözüm ve sınırları

Ortaokuldan beri yapılan denklem çözme işi şudur: bilinenler bir tarafa, bilinmeyenler bir tarafa toplanır, sadeleştirilir ve bilinmeyen bulunur. Buna **analitik çözüm** (analitik denklem çözümü) denir; kâğıt üzerinde, elle yapılan çözümdür.

Peki her denklem analitik olarak çözülebilir mi? Hoca bunu "Analitik denklem çözümü" başlığı altında giderek zorlaşan integrallerle gösterdi (ekrandan, 00:50:00).

### 3.1 Birinci integral

$$y=\int_{-8}^{-3} e^{-5t}\,dt=\left.\frac{e^{-5t}}{-5}\right|_{-8}^{-3}$$

Bunun integrali $\frac{e^{-5t}}{-5}$'tir; belirli integral olduğu için sınırlar yerine konur ve sonuç çıkar. Hoca sınırları önce "−3'ten −8'e" diye söyledi, sonra "−8'den −3'e olacak" diye düzeltti; tahtadaki son hâlde alt sınır −8, üst sınır −3'tür.

### 3.2 İkinci integral

$$y=\int_{3}^{8} \sin 5t\; e^{-5t}\,dt$$

Bir öğrenci kısmi integrasyon (integration by parts) önerdi. Hoca buna gerek olmadığını, $\sin 5t$'nin üstel ifadeler cinsinden yazılabileceğini gösterdi; yerine konunca integral, üslü sayılarla yapılan işlemlere dönüşür ve çözülür.

> **Ders sonrası not:** Tahtada $\sin 5t=\dfrac{e^{5t}-e^{-5t}}{2j}$ yazıldı (ekrandan, 00:50:00); üslerde $j$ unutulmuştur. Doğrusu $\sin 5t=\dfrac{e^{j5t}-e^{-j5t}}{2j}$'dir ($j$ sanal birim).

### 3.3 Üçüncü integral

$$y=\int \arctan t\;\sin 5t\; e^{-5t}\; 2^{t}\,dt$$

Bir öğrenci bunun da kısmi integrasyonla çözülebileceğini söyledi. Hoca kabul etti: belki 5, belki 7 kez kısmi integrasyon yapılarak çözülür. Ama normal şartlarda bunu elle çözmek "akıl kârı değildir". Ya bir hesaplayıcı ya da çevrimiçi çözücüler kullanılır; MATLAB, Python gibi dillerdeki sembolik kütüphaneler bu integralin analitik sonucunu algoritmik olarak verebilir. Tahtada bu integralin sınırları yazılmadı; belirsiz integral olarak verildi (ekrandan, 00:50:00).

### 3.4 Analitik çözümü olmayan denklem

Hoca integrallerden sonra bir denklem yazıp çerçeve içine aldı (ekrandan, 00:50:00):

$$\sin^2 5t+e^{3t}=2^t$$

Bir öğrenci, $\sin 5t$ için yazılan Euler ifadesinin karesini $\sin^2 5t$ yerine koyup kare açılımı ve logaritmayla bir şeyler çıkarılabileceğini önerdi. Hoca bunu kabul edip denklemi zorlaştırdı (ekrandan, 00:55:00):

$$t^2\sin 5t=\cos 5t\cdot e^{5t}$$

Burada Euler ifadesini doğrudan kullanmak yine sonuç vermez, çünkü kosinüslü taraf da bilinmeyene bağlıdır.

Böyle bir denklemde bilinenler bir tarafa, bilinmeyenler bir tarafa toplanamaz; neredeyse her şey bilinmeyenden oluşur. Denklem diferansiyel denklem de olmadığı için diferansiyel denklem çözme yöntemleri de uygulanamaz.

## 4. Sayısal çözüm, kesin çözüm ve optimum çözüm

Analitik çözümün yapılamadığı durumlarda **nümerik (sayısal) çözüm** yapılır. Bilinmeyene değer verilir: önce $t=0$, sonra $t=1$ ya da 0'dan başlayıp 0,01 artırımla başka değerler. Tahtada bunun için iki eğri çizildi (biri iki tarafın birini, öteki diğerini temsil eden), üzerlerinde denenen noktalar işaretlendi ve yanına $t=0$, $t=0{,}01$ yazıldı (ekrandan, 00:55:00). Bu tekrarlı (iteratif) süreçlerle denklemin sayısal çözümünü bulmak bu dersin en önemli konularından biridir.

İntegral de böyledir. İntegral iki nokta arasında bir fonksiyonun altında kalan alandır; tek ya da çok değişkenli olabilir. Fonksiyon çok karmaşıksa, elektronik hesaplayıcılar ve hazır fonksiyonlar olmadan hesaplamak çok zordur. Problem bu integral hesaplanınca çözülecekse, integral sayısal yöntemlerle hesaplanır.

### 4.1 Exact solution ve optimum solution

Sayısal yöntemlerle çözerken **exact solution** (kesin çözüm, sıfır hatalı çözüm) her zaman mümkün değildir. Bunun yerine **optimum solution** aranır: kesin çözüme belli bir $\varepsilon$ hata değeri kadar yakın olan çözüm. Tahtada "exact solution" yanına çarpı işareti konmuş, altına "optimum solution" yazılmış ve ikisinin arasındaki fark $\varepsilon$ ile gösterilmiştir (ekrandan, 00:55:00).

Optimizasyon konusu da buradan türer. Basit bir fonksiyonun minimum, maksimum noktaları türevle bulunur: birinci ve ikinci türevlere bakılır. Ama fonksiyonda süreksizlik noktaları, yani türev almanın mümkün olmadığı noktalar varsa türev işe yaramaz; optimizasyon algoritmaları devreye girer. Optimizasyon artık sayısal analizden ayrılmış yeni bir bilim gibidir; ayrı dersleri ve ilişkili yapay zekâ teknikleri vardır. Bu derste temelleri atılır.

> **Hocanın vurgusu:** Bilinmesi gereken özet şudur: analitik yöntemlerle çözülemeyen bir denklemin sayısal yöntemlerle, belli bir hata ile çözülmesi süreçlerine sayısal analiz denir.

### 4.2 Optimum çözüme ulaştığımızı nasıl anlarız?

**Soru:** Değer vererek optimum çözümü bulacağımızı söylediniz; optimum çözüme ulaştığımızı nasıl bileceğiz?

**Cevap:** Her adımda bir değer verilir ve iki tarafın eşit olup olmadığına bakılır. Eşit değilse başka bir değer verilir. Bu işlem belli bir hataya ulaşılana kadar tekrar edilir. Örneğin denklem $2T+3=7T$ olsun (tahtada $2t+3=7t$; ekrandan, 01:15:00) ve denklem çözmeyi bilmiyormuşuz gibi davranalım (sınavda beş seçenekten birini yerine koymak gibi):

- $T=0$: sol taraf $2\cdot 0+3=3$, sağ taraf $7\cdot 0=0$; fark 3 birim.
- $T=1$: sol taraf $5$, sağ taraf $7$; fark 2 birim.

Hata 3 birimden 2 birime düşmüştür; değer belli miktarlarla değiştirilerek bu süreç iteratif olarak sürdürülür. Bu deneme-yanılma gibi görünür ama belli bir sistematiği vardır.

> **Ek bilgi (derste anlatılmadı):** Bu denklemin kesin çözümü $T=0{,}6$'dır ($3=5T$); bu değerde iki taraf da 4,2 olur. Fark 3'ten 2'ye inerken işaret değiştirdiği için kök 0 ile 1 arasındadır; aralık yarılama gibi kapalı yöntemler bu bilgiyi kullanır.

"İteratif" kelimesi kod yazılacağını ima eder: bir döngüyle tekrarlı bir **arama** programı yazılır. Bu arama doğrusal arama (linear search), ikili arama (binary search) ya da interpolasyon araması gibi bir algoritma olabilir; amaç optimum çözümü aramaktır.

### 4.3 Hata türleri

Kesin çözüme ulaşılamadığı için sayısal analizde temelde dört hata türünden söz edilir: **kesme hatası**, **bağıl hata**, **mutlak hata** ve **yuvarlama hatası**. Kesme hatasına örnek olarak Taylor ya da Maclaurin açılımı verildi: açılım sonsuza kadar gider; 5 terim kullanılınca bir hata, 10 terim kullanılınca başka bir hata elde edilir. Ayrıntılar sonraki derstedir.

## 5. Sistem modeli: akıllı sera ve Newton'un soğuma denklemi

### 5.1 Denklem çözmek bilgisayar mühendisi için neden önemli?

Hoca, eskiden bilgisayar mühendisleri için daha önemli olan bu dersin bugün yazılıma yönelen bilgisayar mühendisleri için önemini sorguladı: kontrol ve elektronik mühendisleri bu alanla kendi içinde uğraşır, bilgisayar mühendisleri çoğu zaman yazılım desteği verir. Yine de konunun önemini göstermek için çok disiplinli bir tasarım projesinden örnek verdi.

### 5.2 Akıllı sera örneği

Projede, sıcaklığı uzaktan (telefonla) kontrol edilen ölçekli bir sera tasarlanmıştır. Seranın fiziksel yapısı (levha malzemesi ve kalınlığı, boyutları, dış ortamla ilişkisi, yetiştirilecek bitkiler) bellidir. Seranın ne kadar ve hangi hassasiyetle ısıtılacağını bulmak için bir denklemin, yani seranın **matematiksel modelinin** ortaya konması gerekir.

Derste projenin tanıtım videosu izlendi. Videonun bir anında, hızlandırılmış olarak, Simulink "Scope" penceresinde dış ortam sıcaklığı (ambient_temp) ile sera sıcaklığı ve referans sıcaklık (greenhouse_temp, ref_temp) grafikleri, yanında sunucu ile seranın haberleşme çıktıları ve telefon uygulamasında üç seranın anlık sıcaklığı ve açık/kapalı durumu görülüyor (ekrandan, 01:05:00). Videoda anlatılan akış şöyledir:

- Sera benzetimi Simulink ortamında yapılmıştır.
- Şebeke gerilimi kontrollü bir gerilime çevrilip ısıtıcı modeline verilir; ısıtıcıdan çıkan ısı enerjisi ve dış ortam sıcaklığı sera modeline girer.
- Bu iki bloktan çıkan fiziksel sıcaklık sinyali bir sıcaklık sensöründe elektrik sinyaline dönüştürülür.
- Elektrik sinyali mikrodenetleyiciye gelir; burada hem haberleşme hem de kontrol sinyali üretilir.
- Güç, triyak ile kontrol edilir; sıfır geçiş dedektörüyle senkronize kontrol sinyali gönderilerek ısıtıcıya verilen güç ayarlanır.
- Sera seri port üzerinden bir sunucuyla haberleşir; telefon uygulamasından hedef sıcaklık gönderilir, anlık sıcaklık alınır.
- Hedef sıcaklık düşürülünce ya da ısıtıcı kapatılınca sera sıcaklığı dış ortam sıcaklığına kadar düşer, daha aşağı inemez.

Hoca bu örnekte mikrodenetleyicinin yaptığı işin aslında o denkleme uygun olarak girişe uygun çıktı üretmek olduğunu vurguladı. Seranın matematiksel modeli bir denklem ya da fonksiyondur; tek ya da iki değişkenli, doğrusal ya da doğrusal olmayan olabilir. Bu fonksiyon üzerinde giriş ve çıkışları kontrol eden bir denetleyici (bir bilgisayar) vardır. Projede kontrol tasarımı, simülasyon, haberleşme protokolleri, güç elektroniği (sera 220 V ile, mikroişlemci 5-12 V ile çalışır) gibi birçok modül olsa da işin kilit noktası **sistemin modelini oluşturmaktır**.

### 5.3 Sistem modeli

Sistem modeli kabaca şudur: sisteme (kaç tane olursa olsun) girişler verilir ve belli çıktılar elde edilir. Bu girişlerden çıkışları üreten fonksiyonu bulmak, yani model tasarımı, asıl önemli olan iştir. Tahtada bu, soldan birkaç giriş oku ($I$) alan, içinde soru işareti olan bir kutu ve sağdan çıkan oklar ($O$) olarak çizildi; kutunun içi, bulunması gereken modeldir (ekrandan, 01:10:00).

### 5.4 Newton'un soğuma denklemi

Hoca öğrencilerden Newton'un soğuma denklemini araştırmalarını istedi. Bu denklem örneğin adli tıpta ölüm saatinin tahmininde kullanılır: belli bir saatte cesedin sıcaklığı ölçülür, bir süre sonra yeniden ölçülür; kütle gibi başka bilgilerle birlikte ölümün ne zaman olduğu tahmin edilir. Bu hem bir diferansiyel denklem hem de bir sayısal analiz konusudur.

> **Ek bilgi (derste anlatılmadı):** Newton'un soğuma yasası, bir cismin sıcaklığının değişim hızının cisim ile ortam arasındaki sıcaklık farkıyla orantılı olduğunu söyler: $\frac{dT}{dt}=-k\,(T-T_{\text{ortam}})$. Çözümü $T(t)=T_{\text{ortam}}+(T_0-T_{\text{ortam}})e^{-kt}$ biçimindedir; iki ölçümden $k$ bulunup geriye doğru zaman hesaplanır.

### 5.5 Yöntemlerin birbiriyle ilişkisi

Dersin ilk konuları, kurulan denklemleri optimum biçimde çözmeyi amaçlayan yöntemlerden oluşur. Her zaman belli bir hata olacak ve bu hata küçültülecektir. Hoca yöntemleri felsefi akımlara benzetti: bir yöntem diğerinin eksiğini görür ve onu kapatmak için yeni bir şey önerir. Hepsi kullanılır ve hepsi duruma özeldir; hangi yöntemin hangi duruma uygulanacağına dair kesin bir kural yoktur. En az hatayı, en uygun sonucu hangi yöntem veriyorsa o kullanılır.

## 6. Dersin konularına genel bakış

Bölümün ders tanıtım sayfasındaki içerik: sayısal analizle modelleme ve mühendislik problemlerinin çözümü, nümerik yaklaşımlar, hata kavramları, denklem çözümleri, polinom köklerinin bulunması, doğrusal denklem sistemlerinin çözümü, doğrusal olmayan denklem takımlarının çözümü, sayısal integral, interpolasyon, eğri uydurma, sayısal türev ve diferansiyel denklemlerin çözümü. Kitap zorunlu değildir; farklı üniversitelerin sayısal/numerik analiz ders notları ve örnek problemleri de kaynak olarak kullanılabilir.

Slayttaki konu listesi üzerinden şu başlıklar sayıldı:

- **Denklem köklerinin bulunması:** bir model üretip o modelden denklemin köklerini bulmak.
- **Nümerik hesaplamalar ve hatalar:** kesme, bağıl, mutlak, yuvarlama.
- **Doğrusal olmayan eşitliklerin çözümü:**
  - Açık yöntemler: Newton-Raphson, basit iterasyon, sekant.
  - Kapalı yöntemler: grafik yöntemi, aralık yarılama (bisection), regula falsi.
- **Sayısal integral** ve **sayısal türev.**
- **Matrisler:** matris tanımı; alt/üst üçgen, birim, köşegen ve bant matris; matris transpozesi, determinant, tersini (inverse) alma.
- **Doğrusal sistemlerin çözümü:**
  - Dolaysız (direct) yöntemler: Cramer, Gauss eliminasyon yöntemi, Gauss-Jordan eliminasyon yöntemi, yoğunlaştırılmış yok etme (compact elimination): Cholesky yöntemi.
  - Dolaylı (indirect) yöntemler: Jacobi iterasyonu, Gauss-Seidel.
- **Lineer olmayan (2 ya da 3 değişkenli) denklem takımlarının çözümü:** Taylor serisi açılımı (kısmi türev) yaklaşımı.
- **Sonlu farklar:** ileri/geri/merkezi farklar; birinci, ikinci, üçüncü... dereceden ileri/geri/merkezi farklar; sonlu fark tabloları (ileri/geri/merkezi fark için).
- **Eğri uydurma:** interpolasyon ve regresyon.
- **Adi diferansiyel denklemler.**

Matrisler ve doğrusal sistemler slaytında (ekrandan, 01:25:00) "Doğrusal Cebirsel Denklemler" başlıklı bir el yazısı kutu da vardır: verilen $a$'lar ve $c$'ler için

$$a_{11}x_1+a_{12}x_2=c_1,\qquad a_{21}x_1+a_{22}x_2=c_2$$

sisteminden $x_1$ ve $x_2$ çözülür. Yanındaki grafikte iki doğru $x_1$-$x_2$ düzleminde çizilmiş, kesişme noktası "çözüm" diye işaretlenmiştir.

## 7. Sayısal türev: dizinin türevi

Türev alma kuralları (çarpımın, bölümün, toplamın, trigonometrik fonksiyonların türevi) bellidir. Ama türevi alınacak fonksiyon çok karmaşıksa ya da elimizde fonksiyon değil yalnız ölçülmüş değerler varsa başka yöntemlere başvurulur.

Bir C dizisinde belli zaman aralıklarıyla ölçülmüş bir ortamın sıcaklık değerleri tutulsun; dizide $n$ eleman, indisler $0, 1, 2, \dots, n-1$ olsun. Dizi çizdirildiğinde sürekli bir eğri değil, ayrık noktalar elde edilir. Tahtada $N$ elemanlı (sıcaklık) dizi kutucuklarla, üzerinde $0, 1, 2, \dots, N-1$ indisleriyle çizildi; altına sürekli bir eğri ve bu eğriden alınmış dikey örnek çizgileri, onun altına da $x$ ve $x+h$ noktalarındaki $f(x)$ ve $f(x+h)$ değerlerini gösteren bir grafik çizildi (ekrandan, 01:20:00).

Türevin tanımı hatırlanırsa: $x$ noktasındaki görüntü $f(x)$, $x$'e çok küçük bir $h$ artırımı verildiğindeki görüntü $f(x+h)$'tir; aradaki eğim türevi verir:

$$f'(x)\approx\frac{f(x+h)-f(x)}{h}$$

Dizide $h$'nin olabildiğince küçük seçilmesi gerekir. Dizide en küçük artırım bir indistir; 0,5 indis diye bir şey yoktur. Bu yüzden $h=1$ alınır (daha büyük alınabilir, ama türev daha az hassas olur):

$$f'(x)\approx f(x+1)-f(x)$$

Bu, dizinin ikinci elemanından birincisini, üçüncüsünden ikincisini, dördüncüsünden üçüncüsünü çıkararak yeni bir dizi oluşturmak demektir. Hoca ilk elemanın karşılığının sıfır kalacağını söyledi. Elde edilen dizi **türev dizisidir**; fonksiyonun türevini almış gibi olunur. Bir for döngüsüyle hesaplanıp yeni bir diziye kaydedilir.

Sıcaklık konum gibi düşünülürse türev dizisi sıcaklığın zamanla nasıl değiştiğini (hız), bunun bir kez daha türevi ise hızdaki değişimi (ivme) verir. İleri yönlü, geri yönlü farklar ve başka teknikler sonraki derslerde işlenecektir.

**Soru (hocadan):** Böyle bir şeyi daha önce kullanan, bilen var mı; bunun nasıl bir faydası olur?

**Cevap:** Hoca karar destek sistemlerinde ve sıcaklık kontrolünde bunun doğrudan kullanıldığını belirtti.

## 8. Türev, integral ve kontrol sistemleri

> **Hocanın vurgusu:** Türev aslında fark, integral de toplam demektir.

Bir yerin sıcaklığını kontrol eden bir sistemde bir referans sıcaklık (örneğin 25 derece) vardır. Bu sıcaklığa ulaşılırken hatalar yapılır. Bu hatalar sürekli toplanır, yani integrali alınır. Hoca bunu günlük hayatla ilişkilendirdi: belli bir tecrübeye ulaşana kadar sürekli hata yaparız ve bu hataları toplarız; buna tecrübe deriz. Yaptığımız hata bir öncekinden az olmalıdır; bu da daha çok öğrendiğimizi, referans değere daha yakın olduğumuzu gösterir. Hataların toplanması ve bir önceki duruma göre farkının alınıp en aza indirilmesi bir kontrol sistemi tekniğidir ve mühendislikte çok kullanılır.

> **Ek bilgi (derste anlatılmadı):** Bu anlatım, kontrol mühendisliğinde yaygın PID denetleyicisinin fikrine karşılık gelir: hatanın kendisi (P), hataların toplamı yani integrali (I) ve hatanın değişimi yani türevi (D) birlikte kullanılarak kontrol sinyali üretilir.

## 9. Matris işlemleri ve doğrusal sistemler

Matrisler programlama ve algoritma derslerinde çok kullanılır, ama çoğunlukla en küçük ya da en büyük elemanı bulmak gibi basit işlerde. Bu derste transpoz, determinant ve ters matris gibi işlemler önem kazanır.

Hoca bunu robot koluyla örnekledi. El bir robot gibi düşünülürse her eklem (parmak eklemleri, bilek, dirsek, omuz) robotun bir parçasıdır. Her eklemin konum ve hareket bilgisi bir **dönüşüm (transformasyon) matrisinde** saklanır; rotasyon ve transformasyon matrisleri kullanılır. Bu matrisler birbiriyle çarpılınca dirsekteki ya da omuzdaki bir hareketin sonucunda parmak ucunun konumunun nasıl değiştiği hesaplanır. Tersten gitmek, yani parmak oynadığında geri bildirimle eklem hareketini öğrenmek için sürekli çarpımlar olduğundan matrisin tersini almak gerekir.

Doğrusal sistemlerin çözümünde dolaysız yöntemler (Cramer, Gauss eliminasyonu, Gauss-Jordan, Cholesky) ve dolaylı yöntemler (Jacobi, Gauss-Seidel) işlenecektir.

## 10. Eğri uydurma: interpolasyon ve regresyon

Eğri uydurma, günümüzde yapay zekânın çok uğraştığı alanlardan biridir; en temeli regresyondur. Elimizde toplanmış veriler (örneğin bir milyon tane finans verisi) olsun. Bu verilerden bir model tahmin edilir; yeni bir $x$ değeri geldiğinde ona karşılık gelecek $y$ değeri tahmin edilir. Finans tahminleri, hava durumu tahminleri, dinletilen bir müziğin türünün ya da ona en yakın müziklerin tahmini bu tür problemlerdir. Veriye en az hatayla yakın bir doğru ya da eğri üretilir; bu eğri bir fonksiyon verir ve yeni veri bu fonksiyonla belli bir hatayla tahmin edilir.

Eğri uydurma slaytındaki başlıklar (ekrandan, 01:30:00):

- **Enterpolasyon:** Gregory-Newton enterpolasyon formülleri, Lagrange enterpolasyon formülleri. Hoca slaytta yalnız bu ikisinin olduğunu, başka yöntemlerden de bahsedeceğini söyledi.
- **Regresyon (sayısal yaklaşım yöntemleri):** en küçük kareler yaklaşımı; en küçük karelerde polinom yaklaşımı; en küçük karelerde lineer olmayan fonksiyonların kullanımı (üstel modeller); en küçük karelerde trigonometrik fonksiyonların kullanımı.

Slayttaki tanım: **Enterpolasyon**, hatasız veri noktalarının arasında kalan ara noktaları belirlemek için kullanılır. Tablo hâlinde verilen bilgiler için geçerlidir. Veri noktalarından doğrudan geçen bir eğri uydurmak ve bu eğriyi kullanarak ara değerleri tahmin etmektir.

Slayttaki iki grafik farkı gösterir: soldaki "Regresyon" grafiğinde dağınık noktaların arasından geçen tek bir doğru, sağdaki grafikte ise bütün noktalardan geçen kıvrımlı bir eğri vardır.

### 10.1 İnterpolasyon ile regresyonun farkı

- **İnterpolasyonda** üretilen fonksiyon bütün veri noktalarından geçmek zorundadır.
- **Regresyonda** üretilen doğru ya da eğri bütün noktalardan geçmek zorunda değildir; orijinal veri seti üzerinde minimum hataya ulaşmak zorundadır.

İnterpolasyon bir tür "ezberleme" yapabilir: iki nokta arasında fonksiyon, bir sonraki noktadan da geçeceğini bildiği için ona göre şekillenir; gerçek veride iki nokta arasında bir sürpriz (ani değişim) varsa bu kaybolur. Regresyonda ezberleme daha azdır. Bu hatayı azaltmak için daha çok veri kullanılabilir ya da aralıklar daha küçük parçalara bölünerek her aralık ayrı ele alınabilir (spline interpolasyon).

### 10.2 İnterpolasyonun uygulamaları

Hoca bir görüntüyü büyüterek gösterdi: yaklaştıkça görüntü bulanıklaşır, pikselleşir. Yani orijinal veride bazı ayrıntılar saklanmamıştır. Daha fazla ayrıntı görmek için pikseller arasındaki değişimden yola çıkarak ara değerler doldurulur; önceki tek boyutlu işlemin iki boyutlu hâlidir. Örneğin pembeden mora birden geçen bir bölgede geçiş yumuşatılırsa ara renklerin sayısı artar ve yaklaşınca daha çok ayrıntı görülür.

Asıl yaygın kullanım videodur. Video, saniyede 24 civarında görüntünün art arda gösterilmesidir; eski kayıtlarda bu sayı belki 10'dur. Saniyedeki 10 kareyi interpolasyonla 40'a çıkarmak aradaki geçişi yumuşatır ve video daha net görünür. Bellekte kaplanan yer artar ama kalite de artar.

### 10.3 Regresyon

Regresyon da benzer mantıktadır ama daha çok tahmin işlerinde kullanılır; en küçük kareler, polinom, doğrusal olmayan fonksiyonlar, üstel modeller gibi yöntemler işlenecektir.

Elimizde $x$ ve $y$ değerleri olsun: 0 girmiş 3 çıkmış, 1 girmiş 5 çıkmış, 4 girmiş 8 çıkmış. Bu verilerden $y=ax+b$ doğrusu üretmek, $a$ ve $b$'yi tespit etmek demektir; çünkü $x$'ler ve $y$'ler bellidir, doğru için bulunacak iki parametre vardır. $a$ ve $b$ öyle seçilmelidir ki modelin verdiği $\hat{y}$ (y şapka) ölçülen $y$'ye yakın olsun. $\hat{y}-y$ farkı (ya da mutlak değeri) $\varepsilon$ hatasıdır ve minimum olmalıdır. Bu hatayı $a$ ve $b$ belirler; hatayı en küçük yapan $a$ ve $b$ kısmi türevlerle bulunur: $a$'ya ve $b$'ye göre türevler alınıp sıfıra eşitlenir. Ayrıntılar ileride işlenecektir.

Model ikinci dereceden ($y=ax^2+bx+c$) seçilirse $a$, $b$ ve $c$ bulunmalıdır. Üstel bir model (ör. $a\cdot 2^{bx}$) ya da trigonometrik bir model (ör. $a\sin bt$) seçilirse yine $a$ ve $b$ tespit edilir. Deneysel sonuçlar bu tipe girer. Bu anda ekrandaki slaytta sayısal bir veri tablosu yoktur; (0,3), (1,5), (4,8) çiftleri sözlü verilmiştir (ekrandan, 01:35:00).

### 10.4 Diferansiyel denklemler

Adi ve kısmi diferansiyel denklemlere de bakılacaktır. Adi diferansiyel denklemde tek bir bağımsız değişken vardır (örneğin yalnız $t$'ye bağlı bir durum); bunların sayısal çözüm yöntemleri işlenecektir.

## 11. Sayısal analiz nedir: bilgisayarın avantajları

Sayısal analiz, analitik çözümü mümkün olmayan problemlerin bilgisayarlar ve hesaplayıcılar yardımıyla çözülmesi ve bunun matematik ve mühendislik uygulamalarında yapılmasıdır.

"Sayısal Analiz Nedir?" slaytında şunlar yazar (ekrandan, 01:40:00):

- Bilgisayar teknolojisindeki hızlı gelişmeler ve bilgisayarın pratikte mühendisliğe uygunluğu birçok yönden mühendislik eğitimini etkilemiştir.
- Geniş çapta matematik problemlerinin ve mühendislik sistemlerinin çözümü için kullanılan metotlar topluluğudur.
- Fiziksel bir sistemin matematiksel gösterilimini sağlamaktır:
  - güçlü bir problem çözme aracıdır,
  - analitik yollardan çözülmesi imkânsız olan denklem sistemlerinin çözümünde kullanılır,
  - birçok probleme hazır programlarla yaklaşılamaz; problemimizi çözecek programı kendimiz yazabiliriz.
- Sayısal yöntemler, yüksek matematiği basit aritmetik işlemlere indirger.

**Soru (hocadan):** Bilgisayar kullanmanın problem çözmede sağladığı temel avantajlar nelerdir?

**Cevap:** Öğrencilerden gelen cevaplar ve hocanın toparlaması:

- **Hız:** Bir öğrenci "işlem kapasitesi" dedi ve bunu bir insanın yapabileceğinden çok daha fazla işlemi çok daha kısa sürede yapmak diye açtı. Hoca vurguyu "kısa sürede" kısmına koydu: $250\cdot 500^2$ gibi bir işlemi biz de yapabiliriz, ama bilgisayar sayısal devreler sayesinde çok daha hızlı yapar.
- **Hatasız işlem:** Bir öğrenci, uzun ve insanın hata yapma olasılığı yüksek işlerde bilgisayarın (kod doğru yazıldıysa) hata yapmadığını söyledi. Hoca bunu "bilgisayar arıza yapar, hata yapmaz" diye özetledi. $y=x+2$ hesaplanmak istenip yanlışlıkla $x+3$ kodlanırsa bilgisayar 1 için 4, 2 için 5 verir; kendisine söyleneni hatasız yapar. Yanlış sonuç programcının hatasıdır; özellikle C'de değişkenlere ilk değer verilmemesinden kaynaklanan hatalar sık görülür.
- **Hafıza:** İnsan birçok şeyi aklında tutamaz; bilgisayar verileri saklar. İteratif bir çözümün defterler dolusu ara sonucu birkaç megabaytta saklanabilir.

Hız, hafıza ve hatasız işlem sayesinde fiziksel bir sistemin matematiksel gösterimi (denklemi) kurulur ve bu denklem, analitik olarak çözülemiyorsa sayısal yöntemlerle çözülür. Gerçek dünyadaki problemlerin çoğu havuz problemi gibi elle çözülebilecek kadar basit değildir; karmaşık denklemler bilinen yöntemlerle, bilgisayar kullanılarak iteratif biçimde çözülür.

## 12. Analitik ve sayısal yöntemlerin karşılaştırılması

Slayt başlığı: "Mühendislik problemlerinin çözümünde iki yol kullanılır. Analitik (Teori): sonuçlar süreklidir. Sayısal (Deneysel): sonuçlar kesiklidir." Slayttaki karşılaştırma tablosu (ekrandan, 01:45:00):

| Analitik | Sayısal |
|---|---|
| Matematiksel fonksiyonlar olarak çözüm üretirler, daha sonra bu çözümler bazı veriler için sayısal değere dönüştürülür. | Analitik çözümü olmayan (karışık) problemlerin çözümünde kullanılır. |
| Karışık olmayan problemlerin çözümünde kullanılır. | Sonuçlar daima sayısaldır. |
| Tek ve kesin bir sonuç elde edilir. | Yaklaşık çözüme ulaşmak için iteratif bir çözüm kullanılır. |
| | Yaklaşık bir çözüm üretirler; bu yaklaşık çözümlerin hassasiyeti adım sayısı artırılarak sağlanır. |
| | Problemin çözümü yaklaşık olarak bulunduğunda hata analizi yapılır. |

Hoca slaytın kenarına sürekli bir eğri ve onun örneklenmiş noktalarını, $e^x$ değerlerinin belli adımlarla alınmış noktalarda saklandığı bir dizi çizerek kesikliliği gösterdi.

### 12.1 Sürekli ve kesikli sonuç

Analitik yöntemlerde sonuçlar **süreklidir**. Bir denklem çözülünce bir değer ya da $y=3x+5$ gibi bir fonksiyon bulunur; bu fonksiyona herhangi bir değer verilerek farklı çıktılar elde edilir.

Sayısal yöntemlerde sonuçlar **kesiklidir** (ayrıktır): 0 verildi şu çıktı, 1 verildi şu çıktı gibi; aradaki değerler yoktur. Sürekli bir veri bilgisayarda doğrudan saklanamaz; üzerinde örnekleme yapılır, alınan örnekler saklanır ve aradaki ayrıntılar kaybolur. Matematiksel olarak sonsuz kez örnekleme yapılırsa sürekli veriye ulaşılır ama bilgisayarda sonsuzluk mümkün değildir. Örneğin $e^x$'in türevi analitik olarak bilinir; ama elde $e^x$'in $x=0, 1, 2$ ya da $x=0{,}01, 0{,}001$ gibi noktalardaki değerlerini tutan bir dizi varsa, dizide bir kayıp vardır ve türevi de belli bir kayıpla bulunur.

### 12.2 Fonksiyon biçiminde çözüm

Analitik yöntemde çözüm matematiksel bir fonksiyon olarak üretilir ve sayısal değerler bu fonksiyondan hesaplanır; havuz problemi gibi karışık olmayan problemlerde kullanılır. Hoca bağımlı ve bağımsız değişken ayrımını hatırlattı: $y=x+3$'te $x$ bağımsız, $y$ bağımlı değişkendir. Bu ifade "gelen sıcaklık değerine 3 birim ekle" anlamında zamana bağlı yazılırsa $y(t)=x(t)+3$ olur. Burada $x(t)$ aslında zamana bağlı bir dizidir (vektör); ona 3 eklenerek başka bir dizi elde edilir. Elektronik sistem de aslında bir toplama devresiyle referans sıcaklığa 3 birim ekleyip ısıtıcıyı ona göre çalıştırıyor gibi düşünülebilir. Analitik çözümde böyle bir fonksiyon bulunur ve farklı değerler verilerek kullanılır.

### 12.3 Sayısal yöntemin özellikleri

Sayısal çözümde böyle bir fonksiyon her zaman bulunamaz ya da bulunan fonksiyon bu kadar kolay çözülemez. Sayısal yöntemlerde:

- sonuçlar daima sayısaldır,
- iteratif yöntemler kullanılır,
- yaklaşık bir çözüm üretilir ve buna bağlı bir hata ortaya çıkar,
- hata, hassasiyet artırılarak en aza indirilir; hassasiyeti belirleyen en önemli etken **iterasyon (adım) sayısının** fazla olmasıdır.

Derste çözüme bir, iki, üç adım elle yaklaşılacaktır; gerçekte çözüm belki 300 adım ister, bu da ancak kodla yapılır.

### 12.4 Hata analizi ve model

Gerçek değere göre ne kadar hata olduğunu bulmak için istatistiğe benzer bir bakış kullanılır. Elimizde toplanmış bir veri seti vardır; bu veriden bir model (pattern) tasarlanır; interpolasyon ya da regresyon gibi. Bu modelden bir hata (error) hesaplanır; hemen bütün yöntemlerde bu vardır. Hata kabul edilebilir bir miktarın altına düşünce model yeni gelen veriler için kullanılır: elde 1000 veri varken 1001'inci veri gelince artık tasarlanan model üzerinde kullanılabilir.

### 12.5 Analitik ve nümerik yaklaşım örnekleri

Slayt: "Mühendislikte en fazla ihtiyaç duyulan, bir fonksiyonun minimum veya maksimum noktasının bulunmasıdır. Analitik yaklaşımda fonksiyonun türevi alınır ve sıfıra eşitlenir." (ekrandan, 01:50:00)

$$y=x^2-3x+2,\qquad y'=2x-3,\qquad 2x-3=0 \Rightarrow x=\tfrac{3}{2}=1{,}5,\qquad y(1{,}5)=-0{,}25$$

Yani parabolün tepe (minimum) noktası $(1{,}5;\ -0{,}25)$'tir.

Sonraki slayt: "Nümerik yaklaşımda ise $x$'in belli aralık içinde olacağı tahmin edilir." Elde yalnız şu tablo vardır (ekrandan, 01:50:00):

| $x$ | 1,0 | 1,2 | 1,4 | 1,6 | 1,8 | 2,0 |
|---|---|---|---|---|---|---|
| $y$ | 0 | −0,16 | −0,24 | −0,24 | −0,16 | 0 |

Hoca tablonun altına $1{,}4$ ile $1{,}6$ arasını gösteren bir okla "$x=1{,}5$" yazdı ve yanına "$y=$" yazıp bıraktı: elde fonksiyon olmadığı için $y=$ diye bir şey yazılamaz. Önce bir yöntemle bir fonksiyon uydurulur ya da $x$ ile $y$ arasındaki değişime bakılarak minimum, maksimum, optimum noktaları bulunur. Tablodaki değerler simetriktir; en küçük $y$ değerleri 1,4 ve 1,6'da olduğu için minimum bu ikisinin arasındadır.

Analitik çözümü olmayan eşitliklere slayttan iki örnek verildi: $x^2$, $5x\cos x$ ve $e^x$ terimlerini içeren bir eşitlik ve $\ln x + x^3 + \tan 2x$ içeren bir denklem. Bunlarda bilinenleri bir tarafa toplamak, değişken dönüşümü yapmak, türev ya da integral almak işe yaramaz. Bunun yerine $x$'e değerler verilir (slaytta $x=-1{,}30$, $0$, $0{,}5$ gibi değerler için sonuçlar vardı) ve hatanın sıfıra ne zaman yaklaştığına bakılır. Gerçek sayılar üzerinde arama uzayı sonsuzdur; bu yüzden arama öyle yapılmalıdır ki, ikili aramada olduğu gibi, her adımda bulunan değer bir öncekinden daha iyi olsun. Sürekli iyileştiren bir arama işlemi sayısal yöntemlerin temelidir.

<!-- BELİRSİZ: bu iki denklemin tam biçimi ve slayttaki x değerleri/sonuçları, eldeki 5 dakikalık karelerin hiçbirine denk gelmedi; altyazıdan alındı. -->

### 12.6 Sayıların gösterilimi (ekranda gösterildi, sonraki derse bırakıldı)

Hoca derse kapanırken 12. slayda kadar geldiğini, sayıların gösterimiyle ilgili kısmı daha sonra özetleyeceğini söyledi. Ekranda kalan "Sayıların Gösterilimi" slaytında şunlar vardı (ekrandan, 01:55:00):

- Base 10 (decimal), Base 2 (binary), Base 8 (octal), Base 16 (hexadecimal).
- **Anlamlı (significant) dijit.** Örnek: 5 anlamlı basamak (5S) ile $2/3=0{,}\overline{6}=0{,}66667$ ve $\sqrt{2}=1{,}4142135=1{,}4142$.

### 12.7 Algoritmanın yeri

Ders sonunda hoca, öğrencilerin C'de bir denklemi metin (string) olarak alıp ayrıştıran ve verilen $x$ değeri için sonucunu hesaplayan basit bir komut satırı arayüzü üzerinde çalışmaya başlamalarını önerdi. Örneğin kullanıcı "2x+3" ya da $x^2$ için "x^2" girer; program yaygın fonksiyonları (sin gibi) string işlemleriyle ayrıştırır ve verilen değeri yerine koyup sonucu hesaplar. Sonra her yöntem için bir menü eklenir.

> **Hocanın vurgusu:** Hazır kod bulup çalıştırmak zor değildir; Python, MATLAB gibi dillerin hazır kütüphaneleri vardır ve her şeyi sıfırdan yazmak gerekmez. Ama hangi yöntemin bulmacanın hangi parçası olduğunu, işlemlerin hangi sırayla yapılacağını (görüntü işlemede önce gürültü mü giderilecek, sonra kenar mı bulunacak) ve parametrelerin ne olacağını (kaçıncı türev, kaçıncı dereceden polinom) bilmek gerekir.

Bu dersin bilgileri ikinci sınıftaki sinyaller ve sistemler, ardından sayısal işaret işleme ve görüntü işleme derslerinde doğrudan kullanılır; hazır fonksiyonlar kullanılsa bile buradaki mantık geçerlidir.

## Örnek Sorular

### Soru 1: Havuz problemi (derste sözlü, 00:39:50; tahtada, ekrandan, 00:45:00)

Bir havuzu birinci musluk 3 saatte, ikinci musluk 4 saatte dolduruyor; üçüncü musluk dolu havuzu 5 saatte boşaltıyor. Havuz boşken üç musluk birden açılırsa havuz kaç saatte dolar?

**Çözüm (derste kurulan denklem):** Birim zamandaki iş $\frac{1}{3}+\frac{1}{4}-\frac{1}{5}=\frac{23}{60}$'tır. Derste hoca havuzu 46 alarak $t=120$ buldu; bu sonuç hatalıdır (bkz. Bölüm 2.1'deki ders sonrası not).

> **Çözüm (derste verilmedi):** Havuz 1 birim alınır: $\frac{23}{60}t=1 \Rightarrow t=\frac{60}{23}\approx 2{,}61$ saat (yaklaşık 2 saat 37 dakika). Python ile doğrulandı.

### Soru 2: Bu integral analitik olarak çözülebilir mi? (derste sözlü, 00:45:21; tahtada, ekrandan, 00:50:00)

$$y=\int_{-8}^{-3} e^{-5t}\,dt$$

**Çözüm (derste verilen):** Evet; $\int e^{-5t}dt=\frac{e^{-5t}}{-5}$, sınırlar yerine konur.

> **Çözüm (derste verilmedi):** $y=\left[\frac{e^{-5t}}{-5}\right]_{-8}^{-3}=\frac{e^{40}-e^{15}}{5}\approx 4{,}71\times 10^{16}$. Python ile doğrulandı.

Devamında aynı soru $\int_3^8 \sin 5t\,e^{-5t}\,dt$ (Euler formülüyle çözülebilir) ve $\int \arctan t\,\sin 5t\,e^{-5t}\,2^t\,dt$ (çok sayıda kısmi integrasyon gerekir, pratikte sembolik araçlarla çözülür) için soruldu.

### Soru 3: Bu denklemler analitik olarak çözülebilir mi? (ekrandan, 00:50:00 ve 00:55:00)

$$\text{(a)}\ \sin^2 5t+e^{3t}=2^t \qquad\qquad \text{(b)}\ t^2\sin 5t=\cos 5t\cdot e^{5t}$$

**Çözüm (derste verilen):** (a) için bir öğrenci, $\sin 5t$'nin Euler ifadesinin karesini yerine koyup kare açılımı ve logaritmayla ilerlemeyi önerdi. (b)'de bilinmeyen hem trigonometrik hem üstel ifadelerin içinde iki tarafta da geçtiği için bilinenler bir tarafa toplanamaz; denklem diferansiyel denklem de değildir. Bu tür denklemler $t$'ye değer verilerek ($t=0$, $t=0{,}01$, ...) sayısal olarak çözülür.

> **Çözüm (derste verilmedi):** (a) $t=0$'da iki taraf da 1'dir, yani $t=0$ bir köktür. $t>0$ için $e^{3t}>2^t$ ve $\sin^2 5t\ge 0$ olduğundan başka pozitif kök yoktur; negatif tarafta ise sonsuz sayıda kök vardır (en yakını $t\approx-0{,}084$). (b) $t=0$'da sol taraf 0, sağ taraf 1'dir; en küçük pozitif kök $t\approx 0{,}3101$'dir, sonraki kökler yaklaşık $0{,}9409$, $1{,}5706$, $2{,}1991$'dir. Kökler $[-3, 3]$ aralığında ince tarama ve aralık yarılama ile Python'da bulundu.

### Soru 4: Deneme ile denklem çözümü (derste sözlü, 01:13:24; tahtada, ekrandan, 01:15:00)

$2T+3=7T$ denklemini çözmeyi bilmediğimizi varsayalım. $T$'ye değer vererek nasıl ilerleriz?

**Çözüm (derste verilen):** $T=0$'da sol taraf 3, sağ taraf 0 (fark 3); $T=1$'de sol 5, sağ 7 (fark 2). Değer belli adımlarla değiştirilerek fark sistematik olarak küçültülür.

> **Çözüm (derste verilmedi):** Kesin çözüm $T=0{,}6$'dır; iki taraf da 4,2 olur. Python ile doğrulandı.

### Soru 5: Bilgisayarın temel avantajları (derste sözlü, 01:38:35)

Bilgisayar kullanmanın problem çözmede sağladığı temel avantajlar nelerdir?

**Çözüm (derste verilen):** Hız (işlemleri çok daha kısa sürede yapmak), hafıza (verileri saklamak) ve hatasız işlem (kendisine söyleneni hatasız yapmak; "bilgisayar arıza yapar, hata yapmaz").

### Soru 6: Bir fonksiyonun minimum noktası, analitik ve nümerik (ekrandan, 01:50:00)

$y=x^2-3x+2$ fonksiyonunun minimum noktasını analitik yaklaşımla bulun. Fonksiyon bilinmeyip yalnız aşağıdaki tablo verilseydi nümerik yaklaşımda ne yapılırdı?

| $x$ | 1,0 | 1,2 | 1,4 | 1,6 | 1,8 | 2,0 |
|---|---|---|---|---|---|---|
| $y$ | 0 | −0,16 | −0,24 | −0,24 | −0,16 | 0 |

**Çözüm (derste verilen):** $y'=2x-3=0 \Rightarrow x=1{,}5$, $y(1{,}5)=-0{,}25$. Nümerik yaklaşımda $x$'in belli bir aralıkta olacağı tahmin edilir; tablodaki değişime bakılarak minimum 1,4 ile 1,6 arasında, $x=1{,}5$ civarında aranır ya da önce verilere bir fonksiyon uydurulur.

> **Çözüm (derste verilmedi):** Tablodaki değerler $y=x^2-3x+2$ ile birebir uyuşur (Python ile doğrulandı). 1,4 ve 1,6'daki eşit değerler ($-0{,}24$) ve simetri, minimumun tam ortada, $x=1{,}5$'te olduğunu gösterir.

## Dersin Toparlaması

Bu giriş dersinde sayısal analizin neden gerekli olduğu anlatıldı. Her problemin çözümü bir denklem (model) kurmakla başlar; havuz problemi gibi basit durumlarda denklem analitik olarak çözülür. Ama karmaşık integraller ya da bilinmeyenin her iki tarafta fonksiyonlar içinde geçtiği denklemler elle çözülemez. Bu durumda bilinmeyene değerler verilip hata izlenerek iteratif, sistematik bir arama yapılır; kesin çözüm yerine kesin çözüme belli bir $\varepsilon$ kadar yakın optimum çözüm bulunur. Akıllı sera örneği, gerçek mühendislik sistemlerinde işin kilit noktasının sistem modelini kurmak ve bu modeli çözmek olduğunu gösterdi.

Dersin konuları (hata türleri, doğrusal olmayan denklemlerin açık ve kapalı yöntemlerle çözümü, sayısal türev ve integral, matris işlemleri ve doğrusal sistemler, sonlu farklar, interpolasyon ve regresyon, diferansiyel denklemler) tanıtıldı; dizi üzerinde sayısal türev, interpolasyonun görüntü ve videodaki kullanımı ve regresyonda hatayı en aza indiren parametre arayışı ön örnek olarak işlendi. Sonraki derste hata kavramlarıyla (kesme, bağıl, mutlak, yuvarlama hatası) devam edilecektir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
