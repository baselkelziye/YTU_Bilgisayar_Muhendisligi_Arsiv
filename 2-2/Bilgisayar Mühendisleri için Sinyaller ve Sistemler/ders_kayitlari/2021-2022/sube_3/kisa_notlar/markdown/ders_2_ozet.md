# Ders 2 Çalışma Özeti

## Genel Konular

- Görüntünün matris olarak gösterimi ve depolama boyutu
  - Gri tonlu bir görüntü, her elemanı bir piksel değeri olan bir matristir. Değer büyüdükçe ton beyaza, küçüldükçe siyaha yaklaşır; 8 bitlik bir görüntüde 0 siyah, 255 beyazdır.
  - Ses sinyali zamana göre değişirken ($s(t)$), görüntü konuma göre değişir: $I(m,n)$, yani iki boyutlu bir sinyaldir.
  - Görüntüyü saklamak için gereken bit sayısı: genişlik $\times$ yükseklik $\times$ piksel başına bit. Tahtadaki $6 \times 4$'lük örnekte $6 \cdot 4 \cdot 8 = 192$ bit.
  - Uydu görüntülerinde çözünürlük (piksel sayısı), MR gibi biyomedikal görüntülerde bit derinliği (örneğin 14 bit) yüksektir; ikisi de depolama alanını büyütür.
- Sinyal ve sistem kavramı
  - Sinyal, bir fiziksel büyüklük hakkında bilgi taşıyan matematiksel fonksiyondur (ses, gerilim, fren kablosundaki gerilme, enzim konsantrasyonu, radyo sinyali vb.).
  - Sistem, giriş sinyallerini istenen çıkış sinyallerine dönüştüren yapıdır (radyo alıcısı, modem, telefon). Birden çok girişi ve çıkışı olabilir.
  - Örnekler: yay-kütle sistemi (çubuğun konumu $x(t)$ giriş, kütlenin konumu $y(t)$ çıkış), ardışık iki tank sistemi, hücresel telefon haberleşmesi.
  - Bir sistem alt sistemlerden oluşabilir. Kaskat bağlamada bir sistemin çıkışı diğerinin girişidir.
  - Sinyallerde bağımsız değişken çoğunlukla zamandır; bağımlı değişken sinyalin kendi değeridir (gerilim, basınç vb.).
- Neden frekans düzlemi?
  - Fourier'in temel fikri: herhangi bir sinyal, farklı frekans ve genlikteki sinüzoidlerin toplamı olarak yazılabilir.
  - Piyano akoru örneği: zaman düzleminde dalga biçimine bakmak notalar hakkında bilgi vermez; frekans düzleminde tepe noktaları hangi frekansların (notaların) bulunduğunu gösterir.
  - Doğrusal sistemlerin analizi: giriş ve diferansiyel denklemler frekans düzlemine taşınır, transfer fonksiyonu ile çarpılarak çıkış bulunur, ters dönüşümle zaman düzlemine dönülür.
  - Kontrol: hız sabitleyici örneğinde hata $K$ kazancıyla çarpılıp gaza dönüşür; $K$ çok büyükse hız salınım yapabilir.
  - Sinüzoid: sinüs ve kosinüsün ortak adıdır; biri diğerinin ötelenmiş halidir.
- Sinyallerin sınıflandırılması
  - Sürekli zaman $f(t)$ / ayrık zaman $f[n]$ (yalnız tam sayı indislerde değer).
  - Analog (zamanda ve genlikte sürekli) / dijital (zamanda ve genlikte ayrık). A/D dönüşümü: örnekleme, kuantalama (nicemleme), kodlama.
  - Periyodik ($f(t) = f(t+T)$) / aperiyodik.
  - Nedensel (negatif zamanda sıfır), ters nedensel (pozitif zamanda sıfır), nedensel olmayan.
  - Çift ($f(t) = f(-t)$) / tek ($f(t) = -f(-t)$); her sinyal çift ve tek kısımlarının toplamıdır.
  - Deterministik / rastgele (gürültü gibi).
- Sinyal dönüşümleri
  - Genlik ölçekleme $A\,x(t)$, zamanda ölçekleme $x(bt)$, ayrık zamanda alt örnekleme $x[2n]$ ve üst örnekleme $x[n/2]$, zamanda tersleme $x(-t)$, öteleme $x(t \mp t_1)$ ve bunların birleşimi.
- Periyodik sinyaller, karmaşık sayılar ve Euler açılımı, sinyal enerjisi ve gücü, sinüzoidal, karmaşık üstel ve üstel sinyaller
- Python (NumPy, Matplotlib) ve MATLAB ile sinyal çizimi, örnekleme-kuantalama gösterimi ve MATLAB ile ses üretimi

## Hocanın Özellikle Vurguladığı Kısımlar

- Sürekli ve ayrık zaman gösterimi
  - Sürekli zamanda yuvarlak parantez ve $t$, ayrık zamanda köşeli parantez ve $n$ kullanılır; $n$ örnek indisidir ve yalnız tam sayı değer alır.
- Periyodiklik için sinyalin $-\infty$'dan $+\infty$'a kadar tekrar etmesi gerekir
  - $t \ge 1$ için başlayan bir sinüs bu yüzden aperiyodiktir.
- Zamanda ölçekleme
  - $b > 1$ sinyali sıkıştırır, $0 < b < 1$ yayar.
- Ölçekleme ve ötelemenin birlikte yapılması (sık yapılan hata)
  - Önce ölçekleyip sonra ötelemek güvenlidir. Önce ötelenecekse, parantez içindeki toplam öteleme miktarı kadar ötelenmelidir; önce $t$'yi öteleyip sonra 2 ile çarpmak hatalıdır.
- Euler açılımı dönem boyunca defalarca kullanılacak
  - $e^{j\varphi} = \cos\varphi + j\sin\varphi$; Fourier ve Laplace dönüşümlerinin temelinde bu üstel yapı vardır.
- Ayrık zamanlı bir sinüzoidi çizebilmek önemli
  - $n$ yalnız tam sayı değer alır; her $n$ için değer tek tek hesaplanır.
- Bilgisayarda gerçek bir sürekli sinyal yoktur
  - Her şey ayrıktır; örnek sayısı çok artırılınca sürekliye yaklaşılır.

## Kısa Tekrar Notları

- Görüntü depolama: $W \times H \times b$ bit.
- Sinyal: bilgi taşıyan fonksiyon; sistem: sinyali istenen sinyale dönüştüren yapı.
- Frekans düzleminin yararları: sinyali basitleştirme ve anlama, kolay gösterim, doğrusal sistemleri çarpma ile çözme, kontrol tasarımı.
- Çift kısım: $f_e(t) = \frac{1}{2}[f(t) + f(-t)]$; tek kısım: $f_o(t) = \frac{1}{2}[f(t) - f(-t)]$; $f = f_e + f_o$.
- $f(t) = \sin(2\pi t)/t$ ($t \ge 1$), $0$ ($t < 1$): sürekli zaman, analog, aperiyodik, sonsuz uzunlukta, nedensel, ne çift ne tek, deterministik.
- Örnekleme: $x[n] = x(nT)$, $T$ örnekleme periyodu; örnekleme frekansı en az en yüksek frekansın iki katı olmalı.
- $x[2n]$: her ikinci örnek alınır (alt örnekleme, decimation); $x[n/2]$: aradaki örnekler sıfır ya da interpolasyonla doldurulur (üst örnekleme).
- $x(t - t_1)$, $t_1 > 0$: gecikme (sağa kayma); $x(t + t_1)$: ilerleme (sola kayma). $\sin t = \cos(t - \pi/2)$.
- Karmaşık sayı: $r = \sqrt{x^2 + y^2}$, $\varphi = \tan^{-1}(y/x)$.
- Enerji: $E_x = \lim_{T\to\infty}\int_{-T}^{T}|x(t)|^2\,dt$; güç: $P_x = \lim_{T\to\infty}\frac{1}{2T}\int_{-T}^{T}|x(t)|^2\,dt$.
- Gücü sıfır olan sinyal enerji sinyalidir; enerjisi sonsuz olan sinyal güç sinyalidir.
- $\omega = 2\pi f$: açısal frekans (rad/s), $f$: frekans (Hz).
- $\cos(\omega t - \theta)$: kosinüs sağa kayar.
- $e^{\sigma t}$: $\sigma < 0$ ise azalır, $\sigma > 0$ ise artar; sinüsle çarpılınca sönümlü ya da büyüyen salınım elde edilir.
- Python'da `stem` ayrık, `plot` sürekli görünümlü çizim yapar; MATLAB'da `sound(s, fs)` sinyali ses olarak çalar.

## Detaylı Açıklamalar

- **Görüntü ve sinyal.** Ders, önceki derste atlanan görüntü konusuyla başladı. MATLAB gibi bir programda açılan gri tonlu bir görüntü bir matristir; matrisin her elemanı bir pikseldir. Ses sinyali yalnız zamana bağlı olduğu için tek boyutludur. Görüntü ise satır ($m$) ve sütun ($n$) olmak üzere iki koordinata bağlıdır, bu yüzden iki boyutlu bir sinyaldir. 8 bitlik bir görüntüde piksel 0 (siyah) ile 255 (beyaz) arasında değer alır, aradaki değerler gri tonlardır. Görüntünün tamamı için gereken bit sayısı piksel sayısıyla piksel başına bit sayısının çarpımıdır. Tahtadaki $6 \times 4$'lük matris için bu $6 \cdot 4 \cdot 8 = 192$ bittir. Genel formül genişlik $\times$ yükseklik $\times$ bit derinliğidir. Uydu görüntüsünde çözünürlük, MR görüntüsünde bit derinliği (örneğin 14 bit) yüksek olduğu için bu görüntüler çok yer kaplar.

- **Sistemler.** Bir sistem, girişine gelen sinyali istenen çıkışa dönüştürür. FM sinyalini alıp sese çeviren radyo alıcısı tipik bir örnektir. Yay-kütle sisteminde çubuğun konumu $x(t)$ yukarı kaldırılınca kütlenin konumu $y(t)$ salınmaya başlar. Sistemin matematiksel modeli bilinirse herhangi bir giriş için çıkış, sistem çalıştırılmadan simüle edilebilir; modellemenin en büyük yararı budur. Hücresel telefon haberleşmesinde ses mikrofonla alınır, analog-dijital dönüştürücüyle sayısallaştırılır, elektromanyetik dalgalarla baz istasyonuna gider, oradan alıcıya en yakın istasyona aktarılır ve karşı telefonda yeniden ses olur. Tek kutu gibi görünen bu sistem kaskat bağlı alt sistemlerden oluşur.

- **Frekans düzlemi.** Fourier dönüşümü, karmaşık bir sinyalin farklı frekans ve genlikteki sinüzoidlerin toplamı olduğunu söyler. Slayttaki örnekte üç sinüs ($0{,}1\sin\omega_1 t$, $0{,}7\sin\omega_2 t$, $0{,}2\sin\omega_3 t$) toplanarak karmaşık bir sinyal elde edilir. Piyano akoru örneğinde (ekrandan, 00:35:00) yaklaşık 0,5. saniyede birkaç notaya birlikte basılır, genlik önce yüksektir sonra söner. Zaman düzleminde yakınlaştırılmış dalga biçimi notalar hakkında bilgi vermez. Frekans düzleminde ise yaklaşık 200-300 Hz ve 550 Hz civarında tepeler görülür; bunlar basılan notalara karşılık gelir. Sinyal ne kadar uzun olursa olsun Fourier dönüşümü genel frekans karakterini gösterir. Araba dinamiği örneğinde (ekrandan, 00:40:00) giriş (kaldırım, basamak biçiminde) ve diferansiyel denklemler frekans düzlemine taşınır. Frekans düzlemindeki giriş transfer fonksiyonuyla çarpılarak çıkış kolayca bulunur, ters dönüşümle zaman düzlemindeki çıkışa dönülür. Hız sabitleyicide istenen hız ile ölçülen hız arasındaki hata $K$ ile çarpılarak gaza dönüştürülür; $K$ çok büyükse hız istenen değerin üstüne ve altına salınabilir.

- **Sınıflandırma örneği.** $f(t) = \sin(2\pi t)/t$ ($t \ge 1$), $f(t) = 0$ ($t < 1$) sinyali (ekrandan, 01:00:00) sürekli zamanlıdır (her $t$ için değer hesaplanabilir), analogdur, aperiyodiktir (yalnız $t = 1$'den başlar, tekrar sonsuza uzanmaz), nedenseldir (sağ yanlı), simetrisi olmadığı için ne çift ne tektir ve bir formülle tanımlandığı için deterministiktir. Genliğin zamanla azalmasının sebebi paydadaki $t$'dir: sinüs $[-1, 1]$ aralığında kalır, $t$ büyüdükçe bölüm küçülür.

- **Dönüşümler.** $x(bt)$'de $b > 1$ ise sinyal $b$ kat sıkışır (örneğin $[-2, 2]$ aralığı $x(2t)$'de $[-1, 1]$ olur), $0 < b < 1$ ise yayılır. Ayrık zamanda $y[n] = x[2n]$ için $y[0] = x[0]$, $y[1] = x[2]$, $y[2] = x[4]$ olur (ekrandan, 01:30:00); aradaki örnekler kaybolur. Bu alt örneklemedir; büyük bir görüntüyü ikişer piksel atlayarak küçültmek buna örnektir. $y[n] = x[n/2]$'de tek $n$ değerlerinde $x$'in tanımı yoktur; bu boşluklar sıfırla ya da komşuların ortalamasıyla (interpolasyon) doldurulur (ekrandan, 01:35:00). Görüntüye yakınlaştırma (zoom) bu işlemle yapılır: A ile B pikselleri arasına $(A+B)/2$ yazılır. Öteleme $x(t - t_1)$'de sinyal sağa kayar ve gecikmiş olur; $x(t + t_1)$'de sola kayar. Ayrık zamanda öteleme tam sayı örnek kadardır (ekrandan, 01:40:00).

- **Enerji ve güç.** Direnç üzerinde harcanan enerji $E_R = \lim_{T\to\infty}\int_{-T}^{T} i^2(t)R\,dt$'dir. $R = 1\,\Omega$ alınarak sinyal enerjisi $E_x = \lim_{T\to\infty}\int_{-T}^{T}|x(t)|^2\,dt$ tanımlanır (ekrandan, 01:50:00). Güç, enerjinin zaman aralığına ($2T$) bölünmüş ortalamasıdır.

- **Python ve MATLAB uygulamaları.** Python'da `np.linspace(-0.02, 0.05, 30)` ile 30 örnek üretilip `plt.stem(t, 325*np.sin(2*np.pi*40*t))` ile ayrık çizim yapıldı (ekrandan, 02:10:00). Örnek sayısı 100'e çıkarılınca çizim sıklaştı, `plot` ile sürekli görünüm elde edildi. `subplot` ile $e^{j2\pi 50 t}$'nin gerçel kısmı (kosinüs) ve sanal kısmı (sinüs) alt alta çizildi (ekrandan, 02:15:00). MATLAB'da genliği 10 olan bir sinüsün örneklenip 4 seviyeli kuantalayıcıdan geçirilmesi gösterildi (ekrandan, 02:20:00); üstel azalan bir sinyal, bir sinüs ve ikisinin eleman eleman çarpımı (sönümlü sinüs) üç alt grafikte çizildi (ekrandan, 02:25:00). Son olarak `sound` komutuyla 2 kHz ve 400 Hz'lik sinüsler ses olarak çalındı; frekans düşünce ses daha pes duyuldu.
  - Ders sonrası not: Hoca kuantalama adımını "20 bölü 4, yani 7,5" diye söyledi; $20/4 = 5$'tir. Ekrandaki kuantalanmış değerler $\pm 2{,}5$ ve $\pm 7{,}5$'tir; 7,5 adım değil, en dış seviyedir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
