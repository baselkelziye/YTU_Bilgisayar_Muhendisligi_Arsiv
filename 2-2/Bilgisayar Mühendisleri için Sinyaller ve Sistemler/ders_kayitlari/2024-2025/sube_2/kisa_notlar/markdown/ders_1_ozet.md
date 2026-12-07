# Ders 1 Çalışma Özeti

## Genel Konular

- Kayıt düzeni
  - Asıl ders yaklaşık 00:10:30'da başlar, öncesi bekleme kısmıdır. 01:04:45 ile 01:21:00 arası aradır.
- Dersin kapsamı ve konu akışı
  - Sinyal ve sistem kavramlarının matematiksel tanımı; sürekli (analog) ve ayrık işaretler, ikisi arasındaki geçişi sağlayan örnekleme.
  - Sistem analizinde iki durum ayrılır: geçici hal (kaynak bağlandığı andaki davranış) ve sürekli hal (giriş kararlı hale geldikten sonraki davranış).
  - Sinüzoidler: frekansları birbirinin katı olan sinüzoid ailesi, üç boyutlu uzaydaki birim vektörler gibi birbirine diktir (çarpımlarının integrali sıfırdır). Her sinyal bu ailenin doğrusal birleşimi olarak yazılabilir.
  - Spektrum (frekans) gösterimi ve zaman-frekans gösterimi; örnekleme ve örtüşme (aliasing).
  - Doğrusal zamanla değişmeyen (LTI) sistemler, zaman domeninde diferansiyel/fark denklemleri.
  - Fourier serisi (periyodik işaretler), Fourier dönüşümü (periyodik olmayan işaretler), ayrık zamanlı Fourier dönüşümü (DTFT).
  - Laplace dönüşümü (sürekli sistemlerin geçici ve sürekli hali) ve Z dönüşümü (ayrık sistemler için aynısı).
- Araçlar ve kaynaklar
  - MATLAB (komut penceresi, Workspace, Command History, çalışma klasörü), Octave (açık kaynak MATLAB alternatifi), Scilab, R, Python (Spyder, Anaconda).
  - Ana kitap *Signal Processing First*; ek kaynaklar: Oppenheim *Signals and Systems*, McGraw-Hill *Signals and Systems* (MATLAB uygulamaları), Schaum's *Signals and Systems* (çözümlü problemler), *Signals and Systems for Dummies*, Richard Baraniuk'un çevrim içi *Signals and Systems* kitabı. <!-- BELİRSİZ: Son iki yazar/yayıncı adı altyazıda "Shams" ve "Richard Brunjuk" diye geçiyor; Schaum's ve Baraniuk olarak düzeltildi, slayttan doğrulanmadı. -->
- Sinyal ve sistem örnekleri (ekrandan, 01:25:00)
  - RC devresi: giriş kaynak gerilimi $V_s$, çıkış devre akımı $i(t)$ ya da kapasite gerilimi $v(t)$.
  - Uydu görüntüsü: iki boyutlu uzamsal sinyal $I(x,y)$; pikseller nedeniyle ayrık.
  - "YES" kelimesinin ses sinyali: bir boyutlu, zamana bağlı sinyal.
- Zaman ve frekans gösterimi
  - Zaman gösteriminde zaman çözünürlüğü yüksek, frekans bilgisi yoktur; frekans gösteriminde frekans çözünürlüğü yüksek, zaman bilgisi yoktur. İdeal olan zaman-frekans gösterimidir.
  - Frekans gösterimi salınım değil, her frekans bileşeninin taşıdığı güç (zarf) gösterir.
  - Bant sınırlı sinyal, doğrusal frekans artışlı sinyal, frekansı karesel değişen chirp sinyali.
- Sistem kavramı
  - Belirli bir amaç için etkileşen alt bileşenlerden oluşan bütün; giriş, süreç, çıkış ve gerekirse geri besleme (ekrandan, 02:00:00).
  - Açık çevrim ve kapalı çevrim; konveyör bant ve hız sabitleyici (cruise control) örnekleri.
  - Model: sistemin matematiksel tanımı. Çıkış/giriş oranı zaman domeninde diferansiyel denklem, frekans ($\omega$) uzayında polinom oranı (yalnız sürekli hal), en genel olarak Laplace ($s$) ya da Z ($z$) uzayında verilir.
- Sayısal sistemler ve analog-sayısal dönüşüm
  - Dönüştürücü (transducer): bir enerji tipini başka bir enerji tipine çevirir (mikrofon, hoparlör, motor, sıcaklık sensörü).
  - Mikrofon, ADC, sayısal sistem, DAC, hoparlör zinciri (ekrandan, 01:45:00).
  - Dört sinyal tipi: zamanda ve genlikte sürekli (analog), zamanda sürekli genlikte ayrık, zamanda ayrık genlikte sürekli, zamanda ve genlikte ayrık (sayısal).
  - Gösterim: sürekli işaret $x(t)$, ayrık işaret $x[n]$.
  - ADC'nin dört adımı: filtreleme, örnekleme, nicemleme (kuantalama), ikili kodlama (ekrandan, 02:25:00).
  - Örnekleme yöntemleri: ideal (impuls), doğal (natural), düz tepeli tut-örnekle (flat-top sample and hold).
  - Nyquist: $f_s \ge 2 f_{max}$.
  - Nicemleme bölgeleri, nicemleme hatası, ADC çözünürlüğü.
  - Bit, nibble, byte, word; ikiye tümleyen; kayan nokta; bellek birimleri; gerekli bit sayısı.

## Hocanın Özellikle Vurguladığı Kısımlar

- Analog sinyal hem zamanda hem genlikte sürekli olmalıdır
  - Sonsuz küçük zaman aralıklarında da değeri olmalı ve herhangi bir genlik değerini alabilmelidir.
  - Analog sinyal bilgisayar belleğinde kayıpsız saklanamaz. Sayısal sistemde saklanan veri mutlaka zamanda ve genlikte ayrıklaştırılmıştır.
- Frekans gösterimi bir dalga şekli değildir
  - Zaman boyutundaki sinyalin şekliyle frekans boyutundaki karşılığı doğrudan birbirini gerektirmez; ikisini benzer hayal etmek yanlıştır.
- Örneklemeden önce filtreleme gerekir
  - Örnekleme, sinyalin bir impuls dizisiyle çarpılmasıdır. Frekans uzayında spektrum kopyaları üst üste binerse örtüşme (aliasing) oluşur. Bant sınırlayıcı filtre bunu önler.
- Nyquist örnekleme frekansı
  - Bilgi kaybı olmadan geri dönüşüm için en az sinyalin en yüksek frekansının iki katı ile örneklemek gerekir.
- Bellek birimleri ikinin kuvvetidir
  - 1 kilobyte $=2^{10}=1024$ byte; metrik birimlerdeki 1000'lik katlarla karıştırılmamalı.

## Kısa Tekrar Notları

- Sistem: giriş, süreç (model), çıkış, gerekirse geri besleme.
- Açık çevrim: çıkış ölçülmez. Kapalı çevrim: çıkış ölçülür, referansla farkı (hata) kontrolcüye verilir.
- Fourier serisi periyodik, Fourier dönüşümü periyodik olmayan işaretler içindir; ikisi de sürekli hali inceler. Geçici hal için sürekli tarafta Laplace, ayrık tarafta Z dönüşümü kullanılır.
- Analog: zaman ve genlik sürekli. Sayısal: zaman ve genlik ayrık.
- ADC adımları: filtreleme, örnekleme, nicemleme, kodlama.
- $f_s = 1/T_s$; Nyquist: $f_s \ge 2f_{max}$. $f_s=f$ ile örneklenen sinüs bilgi kaybeder.
- Alçak geçiren sinyal: $0$'dan $f_{max}$'a kadar bileşen içerir, $f_s \ge 2f_{max}$ yeterlidir. Bant geçiren sinyalde farklı bir kural vardır (sonraki derslerde).
- Nicemleme: bölge genişliği $\Delta = (V_{max}-V_{min})/L$; temsil değeri bölge ortasıdır.
- $L$ seviye için $\lceil \log_2 L \rceil$ bit gerekir.
- $N$ bitlik ADC çözünürlüğü: $V_{aralık}/2^N$. 12 bit, 0-10 V için yaklaşık 0,0024 V.
- 8 bit ikiye tümleyende 11111111 $= -1$.
- Nibble 4, byte 8, word 16 bit. Float 32 bit (tek duyarlık), double 64 bit (çift duyarlık).

## Detaylı Açıklamalar

### Sinyal, sistem ve frekans gösterimi

Sistem denince bir giriş, bir çıkış ve aradaki matematiksel tanım (sistem dinamiği) akla gelmelidir. RC devresinde giriş kaynak gerilimi, çıkış kapasite gerilimidir. DC giriş verildiğinde çıkış üstel bir fonksiyon olabilir, sinüzoidal giriş verilip bir süre beklendiğinde çıkış yine sinüzoidal olabilir. Yani çıkış hem sistemin matematiksel tanımına hem de girişe bağlıdır. Bu devre açık çevrim bir sistemdir. Dengede durmaya çalışan iki tekerlekli bir robotta ise ivme ölçerden gelen bilgi geri besleme olarak kontrolcüye verilir.

Sinyal tek boyutlu (ses), iki boyutlu (görüntü, $I(x,y)$) ya da daha çok boyutlu olabilir. Ayrıklık zamanda ya da uzamda olabilir. "YES" kelimesinin ses sinyalinde sesli harf kısmı daha periyodik ve düşük frekanslı, "S" sesi kısmı daha yüksek frekanslı ama düşük genliklidir.

Hoca iki soru sordu. İlki, "YES" sinyalinin frekans karşılığının nasıl görüneceğiydi. Sinyalin ortalaması sıfır olduğu için (DC bileşen yok) frekans gösterimi sıfırdan başlamaz. Düşük frekanslarda (sesli harf) yüksek, yüksek frekanslarda (Y ve S sesleri) düşük genlikli, belirli bir frekansın üstünde bileşen içermeyen bir zarf elde edilir. İkincisi, frekansı doğrusal artan ve belirli bir zaman aralığıyla sınırlı bir sinüzoidin frekans ve zaman-frekans karşılığıydı. Frekans gösteriminde en düşük ve en yüksek frekans arasında yaklaşık sabit bir genlik görülür, ama hangi frekansın ne zaman olduğu bilinmez. Zaman-frekans düzleminde ise frekans zamanla doğrusal artan bir çizgi olarak görünür (ekrandan, 01:40:00). Belirli bir frekans bandında bileşen içeren bu tür sinyallere bant sınırlı sinyal denir. Chirp sinyalinde frekans zamanla karesel değişir.

### Sistem modeli

Sistem bir kara kutu (black box) gibi düşünülür ve farklı girişlere verdiği çıkışlarla tanımlanır. Mekanik bir sistemde giriş tork, çıkış açısal hız olabilir. Açık çevrimde çıkış ölçülmez, istenen değere ulaşıldığı varsayılır. Kapalı çevrimde çıkış ölçülüp geri beslenir. Konveyör bantta yük arttıkça hız düşer; bir enkoderle hız ölçülüp gerilim artırılarak referans hız korunur. Hız sabitleyicide yokuşta hız düşünce referans ile ölçülen hız arasındaki fark hata terimi olarak kontrolcüye verilir ve kontrolcü gaz miktarını artırır.

Sistemin modeli çıkış/giriş oranıyla verilir. Zaman domeninde bu bir diferansiyel denklemdir. Frekans ($\omega$) uzayında iki polinomun oranı gibi kompakt bir gösterim elde edilir, ama yalnız sürekli hali verir. En genel model, sürekli sistemde çıkışın Laplace dönüşümünün girişin Laplace dönüşümüne oranıdır ($s$ karmaşık bir sayıdır). Ayrık sistemde aynı rolü Z uzayı oynar.

### Analog-sayısal dönüşüm

Sayısal sistemin girişleri ve çıkışları ayrıktır. Bugünkü bilgisayarlar ikili (binary) çalışır: lojik 0 yaklaşık 0 V, lojik 1 örneğin 5 V'tur. Fiziksel büyüklük önce bir dönüştürücüyle elektriksel işarete çevrilir, sonra örneklenir, nicemlenir ve kodlanır. İşlenen sayısal veri DAC ile tekrar elektriksel işarete ve bir dönüştürücüyle fiziksel büyüklüğe çevrilir. DAC çıkışı, bir sonraki örneğe kadar değer tutulduğu için basamaklıdır.

Ekrandaki sayısallaştırma örneğinde (ekrandan, 02:20:00) 0-10 aralığındaki sürekli işaret birer saniye aralıklarla örneklenir ve birer birimlik seviyelere yuvarlanır. $t=2$ anındaki 2,7 değeri en yakın seviye olan 3'e atanır. Örnekler $t=0,1,\dots,9$ için 0, 2, 3, 2, 1, 0, 1, 2, 5, 8 olarak okunur.

Örtüşme: örnekleme frekans uzayında spektrumun impuls konumlarına kopyalanmasıdır. Kopyaların kuyrukları üst üste binerse sinyal farklı frekanslarda algılanır. Örnekleme frekansı değiştirilemiyorsa önce bant sınırlayıcı filtre uygulanır. Pratikte anlık (impuls) örnekleme mümkün olmadığından değer bir süre tutulur (flat-top) ya da örnekleme aralığında sinyalin zarfı izlenir (natural). Örnekleme frekansı sinyal frekansına eşitse ($f_s=f$) sinüs geri elde edilemez; $f_s=2f$ Nyquist oranıdır, $f_s=4f$ aşırı örneklemedir (ekrandan, 02:35:00).

Kayıp kaynakları: örnekleme aralığı nedeniyle detay kaybı, örnek anındaki ölçüm hatası ve nicemleme hatası. Nicemleme bölgeleri arttıkça hata azalır, ama bit sayısı ve veri hızı artar. Kodlamada sık görülen genliklere kısa, seyrek görülenlere uzun kodlar vermek de mümkündür.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
