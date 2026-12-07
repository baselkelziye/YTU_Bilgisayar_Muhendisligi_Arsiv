# Ders 1 Çalışma Özeti

## Genel Konular

- Asıl ders yaklaşık 00:16'da başlar. Öncesinde kayıtta konuşma yoktur.
- Dersin adı ve kapsamı
  - Elektrik-elektronik ve haberleşme bölümlerindeki "Sinyaller ve Sistemler" dersi çoğunlukla haberleşme amaçlı ayrıntılı teoriye eğilir. Bu ders içeriği bir bilgisayar mühendisinin ihtiyaç duyacağı şekilde güncellenmiştir.
  - Dersin konuları: sinyaller ve matematiksel gösterimleri, sinüzoidal sinyaller, örnekleme, spektrum analizi, sürekli ve ayrık zamanlı sistemlerin analizi, konvolüsyon, Fourier analizi, ayrık Fourier analizi, Laplace dönüşümü, uygulama düzeyinde diferansiyel denklemler ve Z dönüşümü.
  - Konvolüsyon sinyaller ve sistemler teorisinin merkezindedir; yapay zekadaki evrişimli sinir ağlarının (CNN) temeli de bu kavramdır.
  - Dersin amacı (ekrandan, 00:30:00): sinyallerin ve sistemlerin matematiksel tanımlarını anlamak ve bunları bilgisayarda gerçeklemek (MATLAB, Octave, Scilab, R, Python).
  - Yapay zeka öncesinde konuşmayı metne çevirme ya da gürültülü sinyali süzme gibi işler tamamen sinyal işlemeyle yapılıyordu. Bugün iki alan birlikte kullanılır: her yapay zeka modelinin girişi ve çıkışı birer sinyaldir (ör. metinden görüntü üreten bir modelde giriş metin, çıkış görüntü).
- Kaynaklar
  - *Signal Processing First*, Oppenheim ve Willsky'nin *Signals and Systems* (2. baskı, Prentice Hall, 1997) kitabı (ekrandan, 00:35:00), Schaum serisinin çözümlü soru kitabı ve çevrimiçi ücretsiz erişilebilen bir sinyaller ve sistemler kitabı. Ders notları bu kaynakların karmasıdır.
  - Araçlar: MATLAB (üniversite lisansı), ücretsiz alternatifler Scilab ve Octave, R için RStudio, Python için Spyder.
- Dersin büyük resmi
  - Sinyaller ve sistemler sürekli zaman ve ayrık zaman olarak iki kola ayrılır. Gerçek hayattaki sinyallerin çoğu sürekli zamandadır; dijital ortama aktarmak için örneklenip kuantalanmaları gerekir.
  - Bu dersin ağırlığı sürekli zaman tarafındadır. Ayrık zaman tarafının ayrıntısı seçmeli Sayısal İşaret İşleme (DSP) dersindedir.
- Sistem kavramı
  - Tanımlı bir amacı gerçekleştirmek için birlikte çalışan bileşenler kümesidir. İnşaat, makine, yazılım ve elektrik mühendisleri bu kelimeyi kendi bakış açılarıyla kullanır.
  - Slayttaki tanım (ekrandan, 00:45:00): parçalar düzenli bir şekilde birbirine bağlıdır, parçalar sistemde olmaktan etkilenir, bütün bir iş yapar ve bütün bir kişi tarafından özel ilgi alanı olarak tanımlanmıştır.
  - Örnekler: modern bir arabada 100'ün üstünde mikrodenetleyici vardır (cam, far, klima için ayrı); her biri bir alt sistemdir.
  - Sistem bir kutu olarak çizilir: ses yükseltme sistemi $y(t) = 10\,x(t)$ (ekrandan, 00:50:00).
  - Giriş/çıkış sayısına göre: SISO, MISO, SIMO, MIMO.
- Geri besleme (feedback)
  - Çıkıştan ölçüm alınıp hataya göre sistemin davranışı ayarlanır. Örnekler: oda sıcaklığını sabit tutan klima ve arabalardaki hız sabitleme sistemi (ekrandan, 00:55:00).
- Dijital sistem ve sinyal türleri
  - Dijital sistem ayrık girişleri ve iç durumu (system state) alıp ayrık çıkışlar üretir (ekrandan, 01:00:00).
  - Sürekli zaman sinyali $x(t)$: $t$ her gerçel değeri alabilir. Ayrık zaman sinyali $x[n]$: $n$ yalnız tam sayıdır.
- Sinyal kavramı
  - Fiziksel bir büyüklük hakkında bilgi taşıyan değişken ya da matematiksel fonksiyondur.
  - Örnekler: RC devresindeki akım $i(t)$ ve kapasite gerilimi $v(t)$, "YES" kelimesinin ses sinyali (ekrandan, 01:20:00), görüntü.
  - Ses tek boyutludur ($\mathbb{R}\to\mathbb{R}$); görüntü iki boyutludur ($\mathbb{R}^2\to\mathbb{R}$): $(x, y)$ konumu için parlaklık verir.
  - Kullanım alanları: veri sıkıştırma (uydu ve tıbbi görüntüler), üç boyutlu ses, cep telefonu haberleşmesi, yüz ve ses tanıma, yapay zeka.
- ADC-DSP-DAC zinciri
  - Sensör (mikrofon, basınç sensörü, kamera CCD'si) fiziksel büyüklüğü elektriksel sinyale çevirir: $x(t)$. ADC ile $x[n]$ elde edilir, dijital sistemde işlenir, DAC ile tekrar analog sinyale çevrilip hoparlöre verilir.
- Fourier domeni, analiz ve sentez
  - Zaman domeninde birbirine karışmış frekansları görmek için sinyal Fourier domenine taşınır (analiz), orada işlenir ve ters dönüşümle geri getirilir (sentez). Bir frekans bileşenini silmek filtrelemedir. JPEG de dönüşüm katsayılarını saklama fikrine dayanır.
- Analog ve dijital işleme karşılaştırması
  - Analog sistem: çok hızlıdır, veri kaybı yoktur; ama programlanamaz, eleman toleransları yüzünden kararsızdır, depolama zordur.
  - Dijital sistem: depolanabilir, kolay işlenir, yalnız kod değiştirerek yeni işlem yapılabilir.
- Analog-dijital dönüştürme
  - Analog sinyal hem zamanda hem genlikte süreklidir. Örnekleme zamanda, kuantalama genlikte ayrıklaştırır, kodlama her seviyeye bit dizisi atar.
  - Örnekleme periyodu $T_s$, örnekleme frekansı $f_s = 1/T_s$. $T_s = 0{,}1$ s için $f_s = 10$ Hz (ekrandan, 01:55:00).
  - Nyquist kriteri: $f_s > 2 f_{max}$. $f_s = 4f$ aşırı örnekleme, $f_s = f$ yetersiz örneklemedir (ekrandan, 02:05:00).
  - Örnekle-tut devresi: anahtar her $nT_s$ anında kapanıp kondansatörü şarj eder, gerilim bir sonraki örneğe kadar tutulur.
  - $B$ bitlik kuantalama $L = 2^B$ seviye verir; çözünürlük toplam aralık bölü $L$'dir.
- Veri boyutu hesapları ve MATLAB'a giriş
  - Ses: süre × örnekleme oranı × bit derinliği. Görüntü: satır × sütun × kanal × bit derinliği.
  - MATLAB'da kosinüs sinyali üretilip `sound` ile dinlendi, hazır `train.mat` sesi yüklendi, genliği değiştirildi ve gecikmeli kopya eklenerek yankı benzeri bir etki denendi.

## Hocanın Özellikle Vurguladığı Kısımlar

- Konvolüsyon dersin en önemli kavramlarından biridir; CNN'in temelidir ve mülakatlarda sorulabilir.
- Gösterim kuralı: sürekli zaman sinyali yuvarlak parantezle $x(t)$, ayrık zaman sinyali köşeli parantezle $x[n]$ yazılır. Sürekli sinyal `plot`, ayrık sinyal `stem` ile çizilir.
- Ayrık zaman sinyali ile dijital sinyal aynı şey değildir: yalnız örneklemek ayrık zaman sinyali için yeterlidir; dijital veri örnekleme, kuantalama ve kodlamanın hepsinden geçmiş veridir.
- Örnek sayısı sinyale bağlıdır: oda sıcaklığı gibi yavaş değişen bir sinyal için saniyede milyonlarca örnek gereksizdir; hızlı değişen sinyal daha sık örneklenmelidir. Gereğinden fazla örnek veriyi büyütür ve işleme yükünü artırır.
- Nyquist'in altında örneklenirse sinyalin biçimi kaybolur; bu yüzden her durumda sinyal frekansının iki katından büyük bir örnekleme frekansı önerilir.
- Veri boyutu hesabı soruları çeşitlendirilebilir ve sınavlarda karşınıza çıkabilir.

## Kısa Tekrar Notları

- Sistem: tanımlı bir amaç için birlikte çalışan bileşenler; kutu olarak çizilir, girişi ve çıkışı vardır.
- SISO, MISO, SIMO, MIMO: giriş ve çıkış sayısına göre sınıflama.
- Geri besleme: çıkış ölçülür, referansla farkı (hata) kontrolcüye verilir.
- Sinyal: bilgi taşıyan fonksiyon. Ses $\mathbb{R}\to\mathbb{R}$, görüntü $\mathbb{R}^2\to\mathbb{R}$.
- $x(t)$: sürekli zaman; $x[n]$: ayrık zaman, $n \in \mathbb{Z}$.
- Zincir: sensör → $x(t)$ → ADC → $x[n]$ → işleme → DAC → hoparlör.
- ADC: örnekleme (zaman) → kuantalama (genlik) → kodlama (bit).
- $f_s = 1/T_s$; Nyquist: $f_s > 2 f_{max}$.
- $B$ bit → $L = 2^B$ seviye; çözünürlük $= \dfrac{V_{max}-V_{min}}{2^B}$.
- 12 bit, 0-10 V ADC: $10/4096 \approx 0{,}0024$ V.
- 10 s, 16 bit, 44 000 Hz ses: $7\,040\,000$ bit $= 880\,000$ bayt.
- 100×100 renkli, 8 bit: $100\cdot100\cdot3\cdot8 = 240\,000$ bit $= 30\,000$ bayt.
- Fourier domeni: analiz (zaman → frekans), sentez (frekans → zaman), filtreleme ve sıkıştırma için kullanılır.

## Detaylı Açıklamalar

- **Sistemin denklemi.** Ses yükseltme sistemi girişteki her değeri 10 ile çarpar: $y(t) = 10\,x(t)$. Örneğin bir $t_0$ anında $x(t_0) = 10$ ise $y(t_0) = 100$ olur (ekrandan, 00:50:00). Bu denklem kutunun içinde ne olduğunu anlatır. Stüdyoda bas, vokal ve piyano mikrofonlarını tek çıkışta birleştiren düzen MISO; tek bir sesten hem "erkek" hem "çocuk" sesi üreten düzen SIMO örneğidir.
- **Hız sabitleme sistemi.** Slayttaki blok şemada (ekrandan, 00:55:00) giriş işaretleri referans hız, rüzgar ve yokuş durumu; çıkış işareti arabanın hızıdır. Referans hız (ör. 100 km/sa) ile hız sensöründen gelen ölçüm (ör. 90 km/sa) karşılaştırılır; aradaki 10 km/sa'lik hata kontrolcüye (Controller) girer. Kontrolcü hata büyükse gaza daha çok, küçükse daha az basar (Throttle). Araba (Plant) da rüzgar ve yokuş etkisiyle bir hız üretir ve bu hız tekrar geri beslenir. Hız 95, 98 diye yaklaştıkça hata azalır ve gaz sabitlenir.

  ```text
  Referans hız --(+)--> Hata --> Controller --> Throttle --> Plant (car) --> Velocity
                 ^(-)                                  Wind, Hills --^         |
                 |                                                             |
                 +------------------- Velocity sensor <------------------------+
  ```

- **Sürekli ve ayrık zaman.** $x(t) = \cos(2\pi t)$ gibi bir fonksiyona $t = 1{,}114$ gibi herhangi bir değer verilebilir. $x[n]$'de ise $n$ yalnız $0, 1, 2, 3, \dots$ olabilir, $3{,}5$ olamaz. Ayrık bir sinyal bir dizi olarak verilebilir: girişi $[2, 5, 10, 15]$ olan 10 kat yükseltici çıkışta $[20, 50, 100, 150]$ verir. Bu yüzden ayrık sinyaller vektör ve matris olarak kolayca işlenir.
- **Görüntü bir fonksiyondur.** Bir gri tonlu görüntüde $(100, 100)$ ya da $(50, 150)$ koordinatı verilince o pikselin parlaklığı elde edilir. İki girdi, bir çıktı olduğu için görüntü $\mathbb{R}^2\to\mathbb{R}$ bir fonksiyondur.
- **Fourier domeni örneği.** 100 Hz, 50 Hz ve 20 Hz'lik üç kosinüs toplanırsa ($y = m_1 + m_2 + m_3$, ekrandan, 01:35:00) zamanda yalnız karışmış dalga görülür. Fourier domeninde ise hangi frekansın hangi genlikte olduğu okunur. Hoca bunu bir limonatanın içinde ne kadar limon ve nane olduğunu tadarak bulmaya benzetti. İstenmeyen 100 Hz bileşeni silinip ters dönüşüm alınırsa filtreleme yapılmış olur.
- **Analog sistem tasarımı.** Analog bir ses inceltme sistemi için önce kağıt üzerinde $y(t)$ ile $m_1(t)$ ve türevlerini içeren bir diferansiyel denklem kurulur (ekrandan, 01:40:00: $y(t) = m_1(t) + \frac{\partial m_1(t)}{\partial t} + \dots$). Denklemin her türev terimi bir direnç-kondansatör hücresiyle gerçeklenir; ikinci dereceden denklem iki hücre ister. Sesi kalınlaştırmak gibi yeni bir iş için devrenin baştan tasarlanması gerekir.
- **Örnekleme örneği.** $T_s = 0{,}1$ s ile $0{,}1$, $0{,}2$, $0{,}3$ s anlarında örnek alınır. $0{,}3 = 3 \times T_s$ olduğu için bu örnek $n = 3$'e karşılık gelir: $x[n] = x(nT_s)$. Örnekleme frekansı $f_s = 1/0{,}1 = 10$ Hz'dir, yani saniyede 10 örnek alınır (ekrandan, 01:55:00).
- **Kuantalama ve kodlama.** Örneklenmiş genlik $1{,}22375\ldots$ gibi sonsuz çözünürlüklü bir değerdir (ekrandan, 02:00:00); bilgisayarda tutulamaz, en yakın seviyeye çekilir. 10 seviyelik bir sözlük 4 bitle kodlanabilir ($0000$, $0001$, $0010$, ...). $-20$ ile $+20$ V arasındaki bir sinyal 3 bitle kuantalanırsa $2^3 = 8$ seviye ve $40/8 = 5$ V çözünürlük elde edilir; $[-20, -15)$ aralığı orta nokta $-17{,}5$ V'a, $[-15, -10)$ aralığı $-12{,}5$ V'a çekilir. Bit sayısı arttıkça seviye sayısı üstel olarak artar. 1 bitlik bir kamera yalnız siyah ve beyaz, 2 bitlik kamera 4 gri tonu verir; günümüz görüntüleri çoğunlukla 8 bit, bazı uydu görüntüleri 12 bittir.
- **MATLAB ile ilk sinyal.** Ekrandaki kod (ekrandan, 02:25:00):

  ```matlab
  Fs = 8000;
  t = 0:1/Fs:1;
  f = 100;
  x = cos(2*pi*f*t);
  plot(x);
  ```

  `t` vektörü 8001 elemanlıdır. `sound(x, Fs)` ile ses dinlenir; derste 1000 Hz, 500 Hz ve 1000+2000+3000 Hz'lik toplamlar dinletildi. Hazır `train.mat` dosyasında 12 880 örnek ve $F_s = 8192$ Hz vardır (ekrandan, 02:30:00). Yankı denemesinde ses, kendisinin 299 örnek kaydırılmış ve 0,5 ile ölçeklenmiş bir kopyasıyla toplandı (ekrandan, 02:35:00); hoca asıl yankının konvolüsyonla yapıldığını söyledi.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
