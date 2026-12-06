# Ders 2 Çalışma Özeti

## Genel Konular

- Dersin yapısı
  - Asıl ders yaklaşık 00:07'de başlar; öncesi bekleme kısmıdır. 01:15 ile 01:27 arası aradır.
  - Ders tamamen uygulamalıdır: MATLAB üzerinde ses işleme (gürültü süzme) ve görüntü işleme (2B konvolüsyonla filtreleme) örnekleri yapılır ve her adımın sinyaller ve sistemler teorisindeki karşılığı konuşulur.
- Sistem bakışı ve gürültü süzme problemi
  - Tek girişli tek çıkışlı sistem: $x(t) \rightarrow h(t) \rightarrow y(t)$. Sistemin davranışı birim dürtü yanıtı $h(t)$ içinde gömülüdür; uygun $h$ seçilerek sese yankı eklenebilir ya da gürültü süzülebilir.
  - Senaryo: telefonda konuşurken ortam gürültüsü sesin üstüne eklenir (toplamsal gürültü, additive noise). Telefonun "noise cancellation" yapması gerekir.
  - Model (ekrandan, 00:50:00): $y_{mic}(t) = x(t) + n(t)$, örnek giriş $x(t) = 2\cos(2\pi 10^3 t)$, $0$ ile $3$ s arası; gürültü $n(t) \sim \mathcal{N}(0,1)$.
  - Plan: (a) $x(t)$, $y_{mic}(t)$ ve $n(t)$'yi zamanda ve frekansta incele ("düşünme aşaması"); (b) nasıl bir $h(t)$ seçilmeli; (c) zamanda konvolüsyonla çözüm üret.
- Sesin zaman ve frekans düzleminde incelenmesi (MATLAB)
  - `audioread` ile ses ve örnekleme frekansı `fs` okunur (örnekteki piyano sesinde $f_s = 48000$ Hz); ilk 200000 örnek alınır, `sound(X,fs)` ile çalınır, `plot(X)` ile çizilir.
  - Yatay eksen zaman değil örnek indeksidir. İlk yaklaşık 10000 örnek sessizdir; her notaya basıldığında oluşan titreşim zamanla söner.
  - Ham dalga biçiminden frekans bilgisi okunamaz; Fourier dönüşümü sinyali sinüslerin toplamı olarak gösterir.
  - `fft` ayrık zamanda Fourier dönüşümünü hesaplar ve karmaşık sayılar verir; bu yüzden genlik `abs` ile çizilir. `fftshift` sıfır frekansı ortaya alır; kullanılmazsa spektrum yanlış yorumlanır.
  - Piyano sesinin bileşenleri yaklaşık 2 kHz'e kadardır.
- Beyaz Gauss gürültüsü ekleme
  - `awgn(X, SNR)` sinyale toplamsal beyaz Gauss gürültüsü ekler. Gauss dağılımının iki parametresi vardır: ortalama ve standart sapma.
  - SNR (sinyal gürültü oranı) düştükçe ses kalitesi bozulur.
  - "Beyaz" gürültü her frekansı eşit şiddette bozar. Bu yüzden spektrumda genliği küçük olan bileşenler (ör. yaklaşık 2100 Hz) gürültü içinde kaybolur, büyük genlikli baskın bileşenler korunur.
- Frekans düzleminde filtreleme
  - Öneri: $|f| > 3000$ Hz olan bileşenleri sıfırla, gerisini koru, sonra ters FFT al (`ifftshift`, `ifft`).
  - Bu, $|f| \le 3000$ Hz'de $H(f)=1$, dışında $H(f)=0$ olan ideal alçak geçiren filtreyle çarpmaktır: $Y(f) = X(f)\,H(f)$, sonra ters Fourier dönüşümü.
  - Sonuç: gürültü kısmen süzülür; 3 kHz altındaki gürültü kalır.
- Zamanda konvolüsyonla filtreleme: ortalama filtresi
  - 3 noktalı ortalama (ekrandan, 01:10:00): $y[n] = \dfrac{x[n-1] + x[n] + x[n+1]}{3}$, $h[n] = \tfrac13\delta[n+1] + \tfrac13\delta[n] + \tfrac13\delta[n-1]$.
  - MATLAB'da `h = 1/3*ones(1,3)`; genel olarak `h = 1/M*ones(1,M)`. Çıkış `conv(Y,h)`.
  - $M=15$ idare eder bir sonuç verir; $M=57$ ile gürültü çok daha iyi süzülür.
  - Süzülmüş sinyal orijinale göre kaymış görünür. Hoca bunu sistemin faz yanıtıyla açıkladı.
  - Ders sonrası not: Simetrik $M$ noktalı ortalama filtresinin fazı doğrusaldır; bütün frekansları aynı miktarda, $(M-1)/2$ örnek geciktirir. `conv(Y,h)` tam çıkış verdiği (uzunluk $200000+57-1 = 200056$, ekrandan 01:00:00) için $M=57$'de kayma 28 örnektir. Hocanın tepe farkından ölçtüğü yaklaşık 43 örnek kaba bir okumadır. `conv(Y,h,'same')` kullanılırsa kayma oluşmaz.
  - Dikdörtgen $h[n]$'nin frekans yanıtı sinc benzeridir.
- MATLAB Filter Designer ile FIR alçak geçiren filtre
  - $f_s = 48000$ Hz, geçirme bandı sonu 3000 Hz, durdurma bandı başı 5000 Hz: geçiş bandı yumuşaktır, durdurma bandında yaklaşık $-80$ dB zayıflatma vardır, derece 61'dir.
  - Ders sonrası not: Hoca 61. dereceden filtre için "61 değerli vektör" dedi; $N$. dereceden FIR filtrenin $N+1$ katsayısı vardır (ekranda 1215. derece için `h` boyutu $1\times1216$, 01:15:00).
  - Durdurma bandı 3100 Hz yapılınca derece 1215'e çıkar. Keskin geçiş, uzun dürtü yanıtı demektir; ideal (dikdörtgen) filtrenin zamandaki karşılığı sonsuz uzunlukta bir sinc'tir.
  - Uzun $h$, konvolüsyonda daha fazla çarpma ve daha fazla hesap yükü demektir.
  - Katsayılar workspace'e export edilip `conv` ile uygulanır; kesim frekansı veriye göre seçilmelidir (ör. 2000/2100 Hz).
- Görüntü: iki boyutlu sinyal
  - `imread` ile görüntü matris olarak okunur; `cameraman.tif` $256\times256$ `uint8`, değerler 0-255. Koyu bölgelerde değer düşük (ör. 12-15), parlak bölgelerde yüksek (ör. 230).
  - Ses tek boyutludur (değer zamana/örneğe göre değişir); görüntüde değer iki eksenli konuma göre değişir.
- 2B ortalama filtresi
  - $3\times3$ çekirdek: tüm elemanları $1/9$. Çekirdek görüntü üzerinde kaydırılır, karşılıklı elemanlar çarpılıp toplanır, sonuç pencerenin merkezine yazılır (ekrandan, 01:35:00 ve 01:40:00).
  - MATLAB'da `conv2(I, h)`; `uint8` görüntü önce `double`'a çevrilmelidir.
  - Homojen bölgeler değişmez, kenarlar yumuşar (bulanıklaşma). Çekirdek boyutu $k$ büyüdükçe bulanıklık artar ($k=21$, $41$).
- Kenar bulma çekirdekleri
  - $\begin{bmatrix}-1&-2&-1\\0&0&0\\1&2&1\end{bmatrix}$ homojen bölgede 0, kenarda büyük genlik verir; yatay kenarları bulur. Transpozu dikey kenarları bulur. İki sonucun mutlak değerleri toplanınca tüm kenarlar görünür (plaka görüntüsü örneği).
  - Kenar çekirdeği yüksek geçiren, ortalama filtresi alçak geçiren filtredir.
- Delta ile konvolüsyon ve keskinleştirme
  - $x(t) * \delta(t) = x(t)$, $x(t) * \delta(t-2) = x(t-2)$; merkezinde 1 olan çekirdek görüntüyü değiştirmez.
  - Orijinal görüntüye kenar bilgisi eklenirse keskinleştirilmiş görüntü elde edilir.
- Konvolüsyonel sinir ağları (CNN)
  - Elle seçilen $h$ yerine derin öğrenme filtre katsayılarını eğitimle öğrenir. Örnek mimari (ekrandan, 02:00:00): $32\times32$ giriş, $5\times5$ konvolüsyon ($28\times28$), $2\times2$ alt örnekleme ($14\times14$), $5\times5$ konvolüsyon ($10\times10$), $2\times2$ alt örnekleme ($5\times5$), tam bağlı katmanlar ve sınıflandırma.
  - Her filtre farklı bir öznitelik çıkarır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Sistemin her şeyi $h$'dedir
  - Ses ya da görüntü fark etmez: giriş, çıkış ve aradaki $h$ (dürtü yanıtı, görüntü işlemede "çekirdek/kernel") aynı çerçevedir. Amaca göre $h$ seçilir: yankı, gürültü süzme, bulanıklaştırma, kenar bulma.
- `fftshift` kullanmayı unutmayın
  - Kullanılmazsa spektrum yüksek frekanslarda değer varmış gibi görünür.
- Frekansta çarpma, zamanda konvolüsyon
  - Frekans düzleminde $X(f)H(f)$ ile yapılan süzme ile zamanda $x * h$ ile yapılan süzme aynı teorinin iki yüzüdür. Bu derste ikisi de uygulandı.
- Keskin filtre bedelsiz değildir
  - Geçiş bandı daraldıkça filtre derecesi (dürtü yanıtı uzunluğu) ve hesap yükü büyür.
- Görüntüyü `double`'a çevirin
  - `uint8` ile konvolüsyon yapmak sık yapılan bir hatadır.

## Kısa Tekrar Notları

- Toplamsal gürültü modeli: $y(t) = x(t) + n(t)$.
- `X = fft(x)` karmaşıktır; çizim `abs(fftshift(X))` ile yapılır. Frekans ekseni: `f = (-L/2:L/2-1)*fs/L`.
- Beyaz gürültü: bütün frekanslarda eşit güç. Küçük genlikli spektral bileşenler önce kaybolur.
- İdeal alçak geçiren filtre: $|f|\le f_c$'de 1, dışında 0. Zamanda karşılığı sonsuz uzun sinc'tir.
- $M$ noktalı ortalama filtresi: $h[n] = \frac1M$ ($M$ örnek). Alçak geçirendir. $M$ büyüdükçe süzme (ve bulanıklık) artar.
- FIR filtrede geçiş bandı daraldıkça derece artar (örnekte 61'den 1215'e).
- 2B ortalama: $3\times3$, hepsi $1/9$. Kenar çekirdeği: satırları $[-1,-2,-1]$, $[0,0,0]$, $[1,2,1]$; transpozu diğer yöndeki kenarlar içindir.
- Homojen bölgede kenar çekirdeği 0 verir; kenarda büyük genlik verir (örnekte $-400$).
- Kenar çekirdeği yüksek geçiren, ortalama çekirdeği alçak geçirendir.
- $x * \delta = x$; $x(t) * \delta(t-t_0) = x(t-t_0)$.
- CNN: filtre katsayıları öğrenilir; konvolüsyon ve alt örnekleme katmanları öznitelik çıkarır.

## Detaylı Açıklamalar

- Ses işleme uygulaması
  - Problem bir telefon senaryosuyla kurulur. Mikrofon sesimizi alırken ortam gürültüsü de sesin üstüne eklenir; karşı tarafa gönderilecek sesin gürültüden arındırılması gerekir. Bunun için ses bir sistemden geçirilir ve sorun, bu sistemin $h$'sinin nasıl seçileceğidir. Ortamda gerçek gürültü olmadığı için gürültü bilgisayarda rastgele sayılarla (sentetik olarak) üretilip eklenir.
  - Önce temiz ses incelenir. `audioread` hem örnekleri hem örnekleme frekansını döndürür; hesap uzamasın diye ilk 200000 örnek alınır. Dalga biçiminde sessiz bir başlangıç, notalara basıldıkça oluşan ve zamanla sönen titreşimler görülür. Yakından bakınca dalganın birkaç sinüsün toplamı gibi davrandığı, ilerledikçe frekansının değiştiği fark edilir. Ama zaman düzleminden frekans içeriği okunamaz. Bu yüzden FFT alınır. FFT çıktısı karmaşık olduğu için genliği çizilir (`abs(3+4i)` = 5 örneği). `fftshift` olmadan sıfır frekans dizinin başında kalır ve grafik yanlış yorumlanır. Kaydırılmış spektrumda piyano sesinin enerjisinin yaklaşık 2 kHz'e kadar olduğu görülür.
  - Sonra `awgn(X,25)` ile gürültü eklenir. Zaman düzleminde gürültülü sinyal, orijinalin etrafında rastgele salınan bir eğridir; sessiz başlangıç bile artık sıfır değildir. Frekans düzleminde gürültü bütün frekanslara yayılmış bir taban oluşturur. SNR düşürülünce bu taban yükselir; genliği küçük bileşenler (ör. yaklaşık 2100 Hz) gürültüden ayırt edilemez hale gelir, baskın bileşenler ise korunur. Ses bu yüzden hâlâ anlaşılır.
  - İlk çözüm frekans düzleminde yapılır: $|f|>3000$ Hz bölgesi sıfırlanır, ters FFT ile ses geri elde edilir. Bu, ideal alçak geçiren bir $H(f)$ ile çarpmaktır ve sinyaller dersinde gördüğümüz $Y(f)=X(f)H(f)$ ilişkisinin doğrudan uygulamasıdır. Sonuç kısmen başarılıdır; 3 kHz altındaki gürültü olduğu gibi kalır. Bir öğrencinin düşük frekansları süzme önerisine, bunun sesin kendi bileşenlerini de yok edeceği yanıtı verilir.
  - İkinci çözüm zamanda yapılır: ortalama filtresi. 3 noktalı ortalama alıcının dürtü yanıtı üç tane $1/3$ değerinden oluşur ve MATLAB'da `1/3*ones(1,3)` diye yazılır. Gürültü sıfır ortalamalı olduğu için yerel ortalama gürültüyü bastırır. Filtre uzunluğu 15'ten 57'ye çıkınca ses belirgin şekilde düzelir. Çizimde süzülmüş sinyalin orijinale göre kaydığı görülür; hoca birkaç tepe arasındaki farkı ölçerek kaba bir gecikme (yaklaşık 43 örnek) buldu ve bunu filtrenin faz yanıtının frekansa göre farklı gecikmeler eklemesiyle açıkladı.
  - Daha iyi filtre için MATLAB'ın Filter Designer uygulaması gösterilir. Geçirme bandı sonu 3000 Hz, durdurma bandı başı 5000 Hz seçilince 61. dereceden bir FIR filtre çıkar. Durdurma bandı 3100 Hz yapılınca derece 1215 olur. Sebep: frekansta keskin (dikdörtgene yakın) bir filtre, zamanda sinc gibi çok uzun bir dürtü yanıtı gerektirir. Uzun $h$ konvolüsyonda daha çok çarpma demektir.
- Görüntü işleme uygulaması
  - Görüntü, her pikselin bir gri ton değeri olduğu bir matristir (`uint8`, 0-255). Sesle temel fark boyuttur: görüntü iki boyutlu bir sinyaldir; değer hem sağa hem aşağı giderken değişir.
  - 1B ortalamanın 2B karşılığı $3\times3$, elemanları $1/9$ olan çekirdektir. Çekirdek sol üst köşeden başlayarak kaydırılır, satır bitince bir alta geçilir. Slayttaki örnekte ilk değerler 0, 10, 20, 30 çıkar (ör. üç tane 90'ın toplamı $270$, $270/9 = 30$). `conv2` ile uygulanınca homojen bölgeler aynı kalır, kenarlarda değer kademeli düşer; görüntü bulanıklaşır. Yalnız bir bölgeye uygulanırsa (ör. yüz) o bölge bulanıklaştırılır; çekirdek büyüdükçe yalnız siluet kalır.
  - Kenar çekirdeğinde homojen bir $3\times3$ bölge (hepsi 200) için sonuç $-200-400-200+200+400+200 = 0$ olur. Üst iki satırı 100, alt satırı 0 olan bir kenar bölgesi için sonuç $-100-200-100 = -400$ olur; genliği büyüktür. Bu çekirdek yatay kenarları, transpozu dikey kenarları bulur; mutlak değerlerin toplamı bütün kenarları verir. Kenarlar, görüntünün değişim içeren, yani yüksek frekanslı bölgeleridir; bu yüzden kenar çekirdeği yüksek geçiren, ortalama çekirdeği alçak geçiren filtredir.
  - Delta ile konvolüsyon sinyali değiştirmez, kaydırılmış delta ile konvolüsyon sinyali kaydırır. Orijinal görüntüye kenar bilgisi eklenerek keskinleştirme yapılabilir.
  - Derin öğrenmede (CNN) çekirdekler elle seçilmez; eğitim sırasında istenen çıkışa ulaşacak şekilde güncellenir. Her katmanda çok sayıda farklı filtre, görüntünün farklı özniteliklerini çıkarır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
