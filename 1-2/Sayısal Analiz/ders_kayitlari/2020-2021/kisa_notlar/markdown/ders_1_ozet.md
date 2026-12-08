# Ders 1 Çalışma Özeti: Sayısal Analize Giriş, Analitik ve Sayısal Çözüm

## Genel Konular

- Dersin amacı ve yeri
  - Sayısal analiz, matematik bilgisi (türev, integral, lineer cebir) ile algoritma bilgisi arasında köprü kuran bir derstir.
  - Hemen bütün mühendislik bölümlerinde "sayısal analiz", "sayısal yöntemler", "numerik analiz" gibi adlarla okutulur, çünkü analitik yöntemlerle çözülemeyen problemler sayısal yöntemlerle çözülür.
  - Yöntemlerin çoğu için hazır fonksiyon ve paket programlar vardır; dersten alınması gereken, yöntemlerin mantığını ve algoritmasını kavramaktır.
- Problemden denkleme: havuz problemi
  - Her problemin çözümünde ilk iş, verilerden bir denklem (model) kurmaktır.
  - Musluklar havuzu $T_1$, $T_2$ sürede dolduruyor, $T_3$ sürede boşaltıyorsa birim zamandaki iş $\frac{1}{T_1}+\frac{1}{T_2}-\frac{1}{T_3}$ olur; bu iş $t$ süre yapılınca havuz dolar.
  - Tahtadaki genel biçim: $\left(\frac{1}{t_1}+\frac{1}{t_2}-\frac{1}{t_3}\right)\cdot t=V$ ($V$: havuzun hacmi).
  - Gerçek sistemlerde denklem, değişkenin türevlerini de içerebilir; tahtadaki örnek: $y=f(x)=y''+y'x+2x$ (bir ortamın sıcaklığı gibi).
- Analitik çözüm ve sınırları
  - Analitik çözüm: bilinenleri bir tarafa, bilinmeyenleri bir tarafa toplayıp kâğıt üzerinde kesin sonuca ulaşmaktır.
  - $\int e^{-5t}\,dt$ gibi integraller kolayca çözülür; $\sin 5t\, e^{-5t}$ Euler formülüyle çözülebilir; çarpanlar arttıkça (arctan, üstel, $2^t$) elle çözüm pratik olmaktan çıkar.
  - Bilinmeyenin her iki tarafta trigonometrik/üstel fonksiyonlar içinde geçtiği denklemler klasik yöntemlerle çözülemez: tahtadaki örnekler $\sin^2 5t+e^{3t}=2^t$ ve $t^2\sin 5t=\cos 5t\cdot e^{5t}$.
- Sayısal (nümerik) çözüm
  - Bilinmeyene değer verilir (0, sonra 0,01 artırımla vb.), sonuç kontrol edilir, tekrarlı (iteratif) süreçle çözüme yaklaşılır.
  - Kesin çözüm (exact solution) çoğunlukla elde edilemez; kesin çözüme belli bir $\varepsilon$ hata kadar yakın olan çözüm (optimum solution) aranır.
  - Arama, rastgele deneme değil sistematik bir arama algoritmasıdır (doğrusal arama, ikili arama, interpolasyon arama gibi); her adımda bir öncekinden daha iyi değer bulunmalıdır.
- Sistem modeli ve mühendislik uygulaması
  - Sistem modeli, girişlerden çıkışları üreten fonksiyondur; tek ya da çok değişkenli, doğrusal ya da doğrusal olmayan olabilir.
  - Akıllı sera örneği: seranın ısıl modeli kurulmuş, simülasyonu yapılmış, mikrodenetleyici bu modele uygun kontrol sinyali üretmiş, sıcaklık telefondan izlenip ayarlanmış.
  - Newton'un soğuma denklemi: adli tıpta iki ölçülen sıcaklıktan ölüm saatinin tahmininde kullanılır; hem diferansiyel denklem hem sayısal analiz konusudur.
- Dersin konuları
  - Nümerik hesaplamalar ve hatalar: kesme, bağıl, mutlak, yuvarlama hatası.
  - Doğrusal olmayan eşitliklerin çözümü: açık yöntemler (Newton-Raphson, basit iterasyon, sekant), kapalı yöntemler (grafik, aralık yarılama/bisection, regula falsi).
  - Sayısal integral ve sayısal türev.
  - Matrisler: alt/üst üçgen, birim, köşegen, bant matris; transpoze, determinant, ters alma.
  - Doğrusal denklem sistemleri ($a_{11}x_1+a_{12}x_2=c_1$, $a_{21}x_1+a_{22}x_2=c_2$ gibi): dolaysız yöntemler (Cramer, Gauss eliminasyonu, Gauss-Jordan eliminasyonu, yoğunlaştırılmış yok etme (compact elimination): Cholesky), dolaylı yöntemler (Jacobi iterasyonu, Gauss-Seidel).
  - Lineer olmayan (2 ya da 3 değişkenli) denklem takımları: Taylor serisi açılımı (kısmi türev) yaklaşımı.
  - Sonlu farklar: ileri, geri, merkezi farklar; birinci, ikinci, üçüncü... dereceden farklar; sonlu fark tabloları.
  - Eğri uydurma: enterpolasyon (Gregory-Newton, Lagrange formülleri) ve regresyon (en küçük kareler; en küçük karelerde polinom, lineer olmayan/üstel ve trigonometrik fonksiyonlar).
  - Adi diferansiyel denklemlerin sayısal çözümü.
- Sayısal türevin dizi üzerinde anlamı
  - Türev tanımı: $f'(x) \approx \frac{f(x+h)-f(x)}{h}$.
  - Bir dizide en küçük adım bir indistir ($h=1$); türev dizisi ardışık elemanların farkıyla elde edilir: $d[i]=a[i+1]-a[i]$.
  - Sıcaklık dizisinin türevi sıcaklığın değişim hızını, ikinci türevi bu hızın değişimini verir.
- Türev, integral ve kontrol
  - Türev fark, integral toplam demektir.
  - Kontrol sisteminde referans değere ulaşırken yapılan hatalar toplanır (integral) ve önceki hatayla farkı (türev) izlenerek hata küçültülür.
- Matrislerin önemi
  - Robot kolunda her eklem için bir dönüşüm (rotasyon/transformasyon) matrisi tutulur; matrislerin çarpımı uç noktanın konumunu, ters matris ise geriye doğru hesabı verir.
- İnterpolasyon ve regresyon
  - İnterpolasyonda üretilen fonksiyon bütün veri noktalarından geçer; regresyonda geçmek zorunda değildir, veri üzerinde toplam hatayı en aza indirir.
  - Slayttaki tanım: enterpolasyon, hatasız veri noktalarının arasındaki ara noktaları belirlemek için kullanılır; tablo hâlinde verilen bilgiler için geçerlidir; noktalardan doğrudan geçen bir eğri uydurulup ara değerler tahmin edilir.
  - İnterpolasyon noktalar arasında "ezberleme" yapabilir; spline gibi parçalı interpolasyon aralıkları küçültür.
  - Uygulama: görüntüyü büyütünce piksel aralarının doldurulması, düşük kare hızlı videoya ara karelerin eklenmesi.
  - Regresyon: $y=ax+b$ için $\hat{y}$ ile $y$ arasındaki hatayı en küçük yapan $a$ ve $b$ aranır; kısmi türevler sıfıra eşitlenir. İkinci derece, üstel ($a\cdot 2^{bx}$) ve trigonometrik ($a\sin bt$) modellerde de parametreler aynı mantıkla bulunur.
- Sayısal analizin tanımı
  - Analitik çözümü mümkün olmayan problemlerin bilgisayar yardımıyla, belli bir hata ile, iteratif olarak çözülmesidir.
  - Slayttaki tanım: geniş çapta matematik problemlerinin ve mühendislik sistemlerinin çözümü için kullanılan metotlar topluluğu; fiziksel bir sistemin matematiksel gösterilimini sağlar. Sayısal yöntemler yüksek matematiği basit aritmetik işlemlere indirger.
  - Bilgisayarın üç temel avantajı: hız, hafıza (saklama), verilen işi hatasız yapma.
- Analitik ve sayısal yöntem (slayt tablosu)
  - Analitik (teori): sonuçlar süreklidir; matematiksel fonksiyon olarak çözüm üretir, sonra veriler için sayısal değere çevrilir; karışık olmayan problemlerde kullanılır; tek ve kesin sonuç verir.
  - Sayısal (deneysel): sonuçlar kesiklidir ve daima sayısaldır; analitik çözümü olmayan problemlerde kullanılır; iteratif yaklaşık çözüm üretir, hassasiyet adım sayısı artırılarak sağlanır; çözümden sonra hata analizi yapılır.
- Minimum noktası örneği
  - Analitik: $y=x^2-3x+2$, $y'=2x-3=0 \Rightarrow x=1{,}5$, $y=-0{,}25$.
  - Nümerik: yalnız tablo vardır ($x$: 1,0 … 2,0; $y$: 0, −0,16, −0,24, −0,24, −0,16, 0); minimum, değişime bakılarak 1,4 ile 1,6 arasında aranır.
- Sayıların gösterilimi (ekranda kaldı, sonraki derse bırakıldı)
  - Taban 10, 2, 8, 16; anlamlı dijit örneği (5S): $2/3=0{,}66667$, $\sqrt{2}=1{,}4142$.

## Hocanın Özellikle Vurguladığı Kısımlar

- Bilinmesi gereken özet tanım
  - Analitik yöntemlerle çözülemeyen bir denklemin sayısal yöntemlerle belli bir hata ile çözülmesi süreçlerine sayısal analiz denir.
- Algoritma ezberlenmez
  - Algoritma bilgisi kavrayarak ve pratikle kazanılır; hazır kod bulmak kolaydır ama hangi yöntemin hangi sırayla ve hangi parametreyle (kaçıncı türev, kaçıncı derece polinom) kullanılacağını bilmek gerekir.
- Yöntemler birbirini tamamlar
  - Yöntemler felsefi akımlar gibidir: her biri bir öncekinin eksiğini kapatmak için önerilmiştir. Hangi yöntemin hangi durumda kullanılacağına dair kesin bir kural yoktur; en az hatayı veren yöntem seçilir.
- Bilgisayar hata yapmaz, arıza yapar
  - Yanlış sonuç çoğunlukla programcının hatasıdır (ör. $x+2$ yerine $x+3$ kodlamak, C'de değişkene ilk değer vermemek).
- Sayısal çözüm yaklaşık çözümdür
  - Kesin çözüm yerine belli bir hata ile yakın çözüm bulunur; hassasiyeti en çok belirleyen şey iterasyon (adım) sayısıdır.
- Dersin sonraki derslerle bağı
  - Sinyaller ve sistemler, sayısal işaret işleme, görüntü işleme derslerinde buradaki bilgiler doğrudan kullanılır.

## Kısa Tekrar Notları

- Sayısal analiz: analitik çözümü olmayan problemlerin bilgisayarla, iteratif ve belli bir hata ile çözümü.
- Problem çözmenin ilk adımı denklem (model) kurmaktır.
- Exact solution: hatasız kesin çözüm. Optimum solution: kesin çözüme $\varepsilon$ kadar yakın çözüm.
- Sayısal çözüm sistematik bir aramadır; her adım bir öncekinden iyi olmalıdır.
- Dört hata türü: kesme, bağıl, mutlak, yuvarlama.
- Açık yöntemler: Newton-Raphson, basit iterasyon, sekant. Kapalı yöntemler: grafik, bisection, regula falsi.
- Dizi türevi: $d[i]=a[i+1]-a[i]$ ($h=1$).
- İnterpolasyon bütün noktalardan geçer; regresyon hatayı en aza indirir.
- Analitik yöntem: sürekli sonuç, fonksiyon biçiminde çözüm. Sayısal yöntem: kesikli (ayrık), daima sayısal sonuç, yaklaşık çözüm.
- Bilgisayarın avantajları: hız, hafıza, hatasız işlem.

## Detaylı Açıklamalar

- **Denklem kurmak.** Havuz probleminde üç musluğun havuzu doldurma/boşaltma süreleri $T_1$, $T_2$, $T_3$ ise birim zamanda yapılan iş $\frac{1}{T_1}+\frac{1}{T_2}-\frac{1}{T_3}$'tür. Sayısal örnekte süreler 3, 4 ve 5 saattir: $\frac{1}{3}+\frac{1}{4}-\frac{1}{5}=\frac{20+15-12}{60}=\frac{23}{60}$. Aynı problem hız üzerinden de kurulabilir: ortak kat 60 alınınca musluklar 20, 15 ve 12 birim hızla çalışır, net hız 23 birimdir. Önemli olan sayısal sonuç değil, bu denklemi kurabilmektir.
  - Ders sonrası not: Hoca sayıları sadeleştirmek için havuzu "46" alıp $\frac{23}{60}t=46$'dan $t=120$ buldu. Musluk hızları havuzun kesri olarak verildiği için havuz 1 birim alınmalıdır: $\frac{23}{60}t=1 \Rightarrow t=\frac{60}{23}\approx 2{,}61$ saat. Hız yolunda da (havuz 60 birim, net hız 23 birim/saat) sonuç aynıdır.
- **Analitik çözümün sınırı.** $\int_{-8}^{-3} e^{-5t}\,dt=\left[\frac{e^{-5t}}{-5}\right]_{-8}^{-3}$ kolayca hesaplanır. $\int_3^8 \sin 5t\, e^{-5t}\,dt$ kısmi integrasyonla ya da $\sin 5t$ Euler formülüyle üstel ifadelere çevrilerek çözülür. $\arctan t$, $\sin 5t$, $e^{-5t}$ ve $2^t$ çarpımının integrali de belki birçok kez kısmi integrasyonla çözülür, ama bu elle yapılacak iş değildir; sembolik kütüphaneler (MATLAB, Python) ya da çevrimiçi çözücüler kullanılır.
  - Ders sonrası not: Tahtada $\sin 5t$ için $\frac{e^{5t}-e^{-5t}}{2j}$ yazıldı; doğrusu $\sin 5t=\frac{e^{j5t}-e^{-j5t}}{2j}$'dir.
  - Tahtadaki son hâlde ilk integralin alt sınırı −8, üst sınırı −3'tür; üçüncü integral sınırsız (belirsiz integral) yazıldı.
- **Çözülemeyen denklem ve iteratif yaklaşım.** Bilinmeyenin iki tarafta da fonksiyonlar içinde geçtiği denklemlerde (tahtada $\sin^2 5t+e^{3t}=2^t$ ve $t^2\sin 5t=\cos 5t\cdot e^{5t}$ yazıldı) bilinenleri bir tarafa toplamak mümkün değildir. Bu durumda bilinmeyene değer verilir, iki tarafın farkı (hata) izlenir ve değer sistematik olarak değiştirilir. Basit bir gösterim olarak $2T+3=7T$ denklemi çözmeyi bilmiyormuş gibi ele alındı: $T=0$'da sol taraf 3, sağ taraf 0 (fark 3); $T=1$'de sol 5, sağ 7 (fark 2). Değer belli adımlarla değiştirilerek fark küçültülür. Bu tekrarlı süreç bir program (döngü) ile yazılır.
- **Optimizasyon bağlantısı.** Basit bir fonksiyonun minimum/maksimumu türevle bulunur; süreksiz, her noktada türevi alınamayan fonksiyonlarda türev işe yaramaz ve optimizasyon algoritmaları devreye girer. Optimizasyon artık sayısal analizden ayrılmış bir alan gibidir ve yapay zekâ teknikleriyle ilişkilidir; temeli bu derste atılır.
- **Dizi üzerinde sayısal türev.** Belli zaman aralıklarıyla ölçülmüş sıcaklıklar bir C dizisinde tutulsun. Türev tanımında $h$ çok küçük olmalıdır; dizide en küçük adım bir indistir, $h=1$ alınır ve türev $f(x+1)-f(x)$ olur. Her eleman bir sonrakinden çıkarılarak yeni bir dizi (türev dizisi) elde edilir; bu bir for döngüsüyle yapılır. Türev dizisi sıcaklığın değişim hızını, onun türevi ivmeyi verir. İleri ve geri yönlü farklar ile başka teknikler sonraki derslerde işlenecektir.
- **Matrisler ve robot kolu.** Robot kolunun her eklemi (omuz, dirsek, bilek, parmak) için bir dönüşüm matrisi saklanır. Matrisler çarpılarak dirsekteki bir hareketin parmak ucunun konumunu nasıl değiştirdiği bulunur; tersten gitmek, yani uçtaki değişimden eklem hareketini bulmak için matrisin tersi alınır.
- **Regresyon fikri.** $(0,3)$, $(1,5)$, $(4,8)$ gibi $x$-$y$ çiftlerinden $y=ax+b$ doğrusu üretmek $a$ ve $b$'yi bulmak demektir. Ölçülen $y$ ile modelin verdiği $\hat{y}$ arasındaki fark $\varepsilon$ hatasıdır; bu hatayı en küçük yapan $a$ ve $b$, hatanın $a$'ya ve $b$'ye göre kısmi türevleri sıfıra eşitlenerek bulunur (ayrıntısı ileride). Model ikinci dereceden ise $a$, $b$, $c$ bulunur. Bu yöntem finans, hava durumu ve müzik türü tahmini gibi problemlerde kullanılır.
- **Analitik ve sayısal yöntemlerin karşılaştırılması.** Analitik yöntem sürekli sonuç verir: bulunan fonksiyona istenen değer verilerek çıktı hesaplanır; karmaşık olmayan problemlere uygundur. Sayısal yöntemde sonuçlar kesiklidir: sürekli bir veri bilgisayarda saklanamaz, örneklenir ve aradaki ayrıntı kaybolur. Sonuçlar daima sayısaldır, iteratif yöntemler kullanılır, yaklaşık çözüm bulunur ve bir hata analizi yapılır. Veriden bir model (pattern) kurulur, hata kabul edilebilir düzeyin altına inince model yeni gelen veriler için kullanılır.
  - Analitik örnek: $y=x^2-3x+2$ parabolünün türevi sıfıra eşitlenerek tepe noktası $x=1{,}5$, $y=-0{,}25$ bulunur; nümerik yaklaşımda yalnız $x$-$y$ tablosu vardır.
  - <!-- BELİRSİZ: "x² - 5x·cos x + e^x" ve "ln x + x³ + tan 2x" örneklerinin tam biçimi ve slayttaki x değerleri karelere denk gelmedi; altyazıdan alındı. -->

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
