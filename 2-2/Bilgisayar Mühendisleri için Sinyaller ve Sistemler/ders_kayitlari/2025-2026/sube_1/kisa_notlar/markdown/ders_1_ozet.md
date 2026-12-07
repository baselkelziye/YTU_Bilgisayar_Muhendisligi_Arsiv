# Ders 1 Çalışma Özeti

## Genel Konular

- Asıl ders yaklaşık 00:10'da başlar. Kaydın başı bekleme kısmıdır. 01:05 ile 01:22 arası ders arasıdır.
  - Dersin konusu konvolüsyondur (kitabın 4. bölümü). Önceki derste sinyal türleri, sinyal işlemleri ve sistem özellikleri (nedensellik, kararlılık vb.) işlenmişti.
- Karmaşık girişlere sistem yanıtı
  - $y(t)=4x(t)$ gibi hafızasız bir sistemde çıkış, girişin aynı andaki değerinden bulunur: $x(5)=10$ ise $y(5)=40$ (ekrandan, 00:15:00).
  - $y(t)=4x(t)-2x(t+3)$ gibi sistemlerde çıkışı her $t$ için ayrı ayrı hesaplamak gerekir; örneğin $x(-5)=x(-2)=1$ için $y(-5)=4\cdot 1-2\cdot 1=2$ (ekrandan, 00:20:00).
  - Giriş-çıkış denklemine bakarak sistemin ne yaptığını (yankı ekleme, kontrast artırma vb.) anlamak kolay değildir.
- Dürtü yanıtı (impulse response)
  - Sistem kapalı bir kutu gibi düşünülür. Girişe en basit sinyal olan dürtü $\delta$ verilir; çıkışta elde edilen sinyal dürtü yanıtıdır ve $h$ ile gösterilir.
  - Denklemden dürtü yanıtı bulmak için $x$ görülen her yere $\delta$ yazılır: $h(t)=4\delta(t)-2\delta(t+3)$ (ekrandan, 00:25:00).
  - $\delta(t)$ çok kısa bir aralıkta tanımlıdır ve $\int_{-\infty}^{\infty}\delta(t)\,dt=1$.
  - $\delta[n]$: $n=0$ iken 1, diğer yerlerde 0.
  - Ayrık örnek: $y[n]=14x[n-20]+2x[n-2]$ için $h[n]=14\delta[n-20]+2\delta[n-2]$. Çizimde $n=2$'de 2, $n=20$'de 14 genlikli iki örnek vardır (ekrandan, 00:25:00).
  - Dürtü yanıtı kısa sürmek zorunda değildir; süresi ve biçimi sistemin karakterine bağlıdır.
- Zamanla değişmezlik ve doğrusallık (tekrar)
  - Zamanla değişmez sistemde $\delta(t-\tau)$ girişi $h(t-\tau)$ çıkışını verir; yanıt yalnız ötelenir (ekrandan, 00:30:00).
  - Gecikmeli dürtüye verilen yanıtın biçimi değişiyorsa sistem zamanla değişendir.
  - Doğrusallık: homojenlik (ölçekleme, $ax\to ay$) ve süperpozisyon ($x_1+x_2\to y_1+y_2$).
- Bir sinyalin dürtüler cinsinden yazılması
  - Ekrandaki örnek: $x[-1]=1$, $x[0]=1$, $x[1]=2$, $x[2]=0.5$, $x[5]=100$, diğer yerler 0 (ekrandan, 00:40:00).
  - $x[n]=1\cdot\delta[n+1]+1\cdot\delta[n]+2\,\delta[n-1]+0.5\,\delta[n-2]+100\,\delta[n-5]$.
  - Her katsayı $x$'in o noktadaki değeridir, genel biçim: $x[n]=\sum_{k=-\infty}^{\infty}x[k]\,\delta[n-k]$.
  - Sürekli zamanda toplam integrale döner: $x(t)=\int_{-\infty}^{\infty}x(\tau)\,\delta(t-\tau)\,d\tau$.
- Konvolüsyonun türetilmesi (LTI sistemler)
  - Sistem doğrusal ve zamanla değişmez (LTI) ise: $a_0\delta(t)\to a_0h(t)$, $a_0\delta(t)+a_1\delta(t-1)\to a_0h(t)+a_1h(t-1)$.
  - $x(\tau)\delta(t-\tau)\to x(\tau)h(t-\tau)$; hepsi toplanınca konvolüsyon integrali elde edilir:
    - $y(t)=\int_{-\infty}^{\infty}x(\tau)\,h(t-\tau)\,d\tau$ (konvolüsyon integrali).
    - $y[n]=\sum_{k=-\infty}^{\infty}x[k]\,h[n-k]$ (konvolüsyon toplamı) (ekrandan, 00:50:00).
  - Her $t$ (ya da $n$) değeri için integral/toplam ayrı hesaplanmalıdır; bu yüzden grafiksel yöntem kullanılır.
- Nedensellik ve integral sınırları
  - Nedensel sistemde çıkış yalnız şimdiki ve geçmiş girişe bağlıdır. Dürtü yanıtıyla eşdeğer tanım: $t<0$ için $h(t)=0$.
  - Örnek: $y(t)=4x(t)+2x(t-2)$ nedenseldir; $h(t)=4\delta(t)+2\delta(t-2)$ yalnız sağ tarafta değer alır.
  - Nedensel sistem: $y(t)=\int_{-\infty}^{t}x(\tau)h(t-\tau)\,d\tau$ (ekrandan, 01:00:00).
  - Nedensel giriş ($t<0$ için $x=0$): alt sınır 0 olur. İkisi birden nedenselse sınırlar $0$ ile $t$ arasıdır.
- Konvolüsyonun özellikleri (ekrandan, 01:05:00)
  - Değişme: $x*h=h*x$. Birleşme: $[x*h_1]*h_2=x*[h_1*h_2]$. Dağılma: $x*[h_1+h_2]=x*h_1+x*h_2$.
  - Ardışık iki sistem, dürtü yanıtları konvolüsyonla birleştirilerek tek bir sisteme indirgenebilir.
  - Türev ve integral özellikleri slaytta vardı ama derste ayrıntısına girilmedi.
- Grafiksel konvolüsyon
  - $\int x(\tau)\,d\tau$ eğrinin altındaki alandır; konvolüsyon, $x(\tau)h(t-\tau)$ çarpımının altındaki alandır.
  - Bir sinyal sabit tutulur, diğeri zamanda aynalanır ($h(-\tau)$) ve $t$ kadar kaydırılır; çarpımın alanı $y(t)$'yi verir.
  - MATLAB konvolüsyon demolarıyla sürekli ve ayrık durum gösterildi.
  - Ayrık örnek: $x[n]=\{2,2,1\}$ ($n=0,1,2$), $h[n]=3$ ($n=0..4$) $\Rightarrow y[n]=\{6,12,15,15,15,9,3\}$ ($n=0..6$) (ekrandan, 01:50:00 ve 02:15:00).
  - Sürekli örnek: $x(t)=2$ ($0\le t\le2$), $h(t)=3$ ($0\le t\le1$) için bölgelere göre $y(t)$: $0$, $6t$, $6$, $18-6t$, $0$ (ekrandan, 02:05:00 ve 02:10:00).
- Uygulamalar
  - Amortisör tasarımı, yankı ekleme, görüntü keskinleştirme/bulanıklaştırma (2B konvolüsyon).
  - Konvolüsyonel sinir ağları (CNN): filtre katsayılarını veriden öğrenir; el yazısı rakam sınıflandırma örneği Colab defterinde çalıştırıldı.

## Hocanın Özellikle Vurguladığı Kısımlar

- Konvolüsyon dersin en önemli konularındandır ve dönem boyunca kullanılacaktır.
  - Bu yüzden sinyalin dürtüler cinsinden yazılması ve türetme ayrıntılı anlatıldı.
- $h$ harfi bundan sonra her zaman dürtü yanıtını gösterir.
- Konvolüsyon yalnız doğrusal ve zamanla değişmez (LTI) sistemlerde kullanılabilir.
  - Türetmede hem doğrusallık (genlik çarpanı) hem zamanla değişmezlik (öteleme) kullanılır.
- Nedenselliğin iki eşdeğer yorumu vardır: denklemde yalnız şimdiki/geçmiş giriş kullanılması ya da $t<0$ için $h(t)=0$ olması.
- Hangi sinyalin aynalanacağı sonucu değiştirmez; kısa olanı aynalamak hesabı kolaylaştırır.
- Sürekli zamanda her $t$ için ayrı integral almak yerine bölgeler (hiç kesişme, kısmi, tam, kısmi, hiç) belirlenir ve integral $t$'ye bağlı yazılır.
- Aynalanmış sinyalde $h(t-\tau)$ ifadesi kafa karıştırabilir: $h(2-\tau)=h(-(\tau-2))$ olduğu için pozitif $t$ sağa kaydırır.

## Kısa Tekrar Notları

- Dürtü yanıtı: $\delta$ girişine sistemin verdiği çıkış, $h(t)$ ya da $h[n]$. Denklemde $x$ yerine $\delta$ yazılarak bulunur.
- $x[n]=\sum_k x[k]\delta[n-k]$: her sinyal ağırlıklı ve ötelenmiş dürtülerin toplamıdır.
- LTI sistem çıkışı: $y=x*h$.
  - Sürekli: $y(t)=\int_{-\infty}^{\infty}x(\tau)h(t-\tau)\,d\tau$.
  - Ayrık: $y[n]=\sum_{k=-\infty}^{\infty}x[k]h[n-k]$.
- Nedensel sistem: üst sınır $t$. Nedensel giriş: alt sınır 0.
- Özellikler: değişme, birleşme, dağılma. Ardışık sistemlerin toplam dürtü yanıtı $h_1*h_2$.
- Grafiksel yöntem: yaz ($i$ ya da $\tau$ ekseninde), aynala, kaydır, çarp, topla/integral al.
- Pratik ayrık yöntem: biri sabit yazılır, diğeri ters çevrilip altına yazılır ve birer birer kaydırılarak karşılıklı çarpımlar toplanır.
- Sürekli durumda beş bölge: hiç kesişme, kısmi, tam, kısmi, hiç kesişme.
- Konvolüsyon sonucunun uzunluğu: ayrık örnekte 3 ve 5 uzunluklu dizilerden 7 uzunluklu dizi çıktı.

## Detaylı Açıklamalar

- **Dürtü yanıtı neden gerekli?** $y(t)=4x(t)-2x(t+3)$ gibi bir sistemde, girişe kare dalga ya da üstel azalan bir dalga verildiğinde çıkışı bulmak için her zaman anında denklemi ayrı ayrı uygulamak gerekir. Ayrıca denklem, sistemin ne iş yaptığını doğrudan göstermez. Hoca bunu karpuz seçmeye benzetti: karpuzun içini bilmediğimiz için ona kısa bir vuruş yaparız ve çıkan sese bakarak karpuzu değerlendiririz. Sisteme de çok kısa süreli, alanı 1 olan $\delta$ girişi verilir; çıkışta oluşan $h(t)$ sistemi karakterize eder. Köprü örneğinde anlık bir rüzgar darbesi köprüyü bir süre salındırır; yanıtın süresi ve biçimi yapının kendisine bağlıdır.
- **Ayrık dürtü yanıtı örneği (ekrandan, 00:25:00).** $y[n]=14x[n-20]+2x[n-2]$ için $x$ yerine $\delta$ yazılır: $h[n]=14\delta[n-20]+2\delta[n-2]$. $\delta[n-20]$ içini sıfır yapan değer $n=20$'dir, orada 14 genlikli bir örnek vardır; $\delta[n-2]$ ise $n=2$'de 2 genlikli bir örnek verir. Diğer tüm $n$ değerlerinde $h[n]=0$'dır.
- **Zamanla değişmezlik ve dürtü yanıtı (ekrandan, 00:30:00).** Zamanla değişmez bir sistemde $\delta(t-\tau)$ girişi $h(t-\tau)$ çıkışını verir; yani yanıt, biçimi korunarak $\tau$ kadar sağa kayar. Slayttaki bir örnekte gecikmeli dürtünün yanıtı aynı biçimi korumuyordu (bir öğrencinin sohbetten belirttiği gibi negatif kısmı yoktu); bu yüzden o sistem zamanla değişendir.
- **Sinyalin dürtülerle yazılması (ekrandan, 00:40:00).** Tahtadaki işaret $x[-1]=1$, $x[0]=1$, $x[1]=2$, $x[2]=0.5$, $x[5]=100$ değerlerinden oluşur. Her örnek, uygun genlikle çarpılmış ve ötelenmiş bir dürtüdür: $x[n]=\delta[n+1]+\delta[n]+2\delta[n-1]+0.5\delta[n-2]+100\delta[n-5]$. Katsayılar aslında $x$'in kendi değerleridir ($x[-1]$, $x[0]$, $x[1]$, $x[2]$, $x[5]$). $k=5$ için terim $x[5]\delta[n-5]$ olur; tüm $k$'lar için genelleştirince $x[n]=\sum_{k=-\infty}^{\infty}x[k]\delta[n-k]$ elde edilir. Burada $x[k]$ dürtünün genliğini, $\delta[n-k]$ konumunu söyler. Sürekli zamanda $k$ yerine $\tau$, toplam yerine integral gelir.
- **Konvolüsyon integralinin türetilmesi (ekrandan, 00:45:00 ve 00:50:00).** LTI sistemde $\delta(t)\to h(t)$ ise doğrusallıktan $a_0\delta(t)\to a_0h(t)$, zamanla değişmezlikten $a_1\delta(t-1)\to a_1h(t-1)$ olur ve süperpozisyonla bunlar toplanır. Girişin her küçük parçası $x(\tau)\delta(t-\tau)$ biçimindedir; $x(\tau)$ sabit bir genlik olduğundan çıkışı $x(\tau)h(t-\tau)$ olur. Bütün parçaların katkısı toplanınca $y(t)=\int_{-\infty}^{\infty}x(\tau)h(t-\tau)\,d\tau$ (konvolüsyon integrali), ayrık zamanda $y[n]=\sum_k x[k]h[n-k]$ (konvolüsyon toplamı) çıkar. Bundan sonra soruda $x(t)$ ve $h(t)$ verilip $y(t)$'nin konvolüsyonla hesaplanması istenebilir.
- **Nedensellik ve sınırlar (ekrandan, 01:00:00).** Nedensel sistemde $t<0$ için $h(t)=0$'dır, dolayısıyla $\tau>t$ iken $h(t-\tau)=0$ olur. İntegral $\tau=t$ noktasında ikiye bölündüğünde ikinci parça sıfırdır ve üst sınır $t$ olur. Giriş nedenselse ($t<0$ için $x(t)=0$) alt sınır 0'a çekilir. İkisi birlikte geçerliyse $y(t)=\int_0^t x(\tau)h(t-\tau)\,d\tau$.
- **Grafiksel konvolüsyon fikri (ekrandan, 01:30:00).** $\int x(t)\,dt$, eğrinin altındaki alandır: 0 ile 1 arasında 2 genlikli dikdörtgen için $\int_0^1 2\,dt=2t\,\big|_0^1=2$. Konvolüsyonda ise $x(\tau)$ sabit kalır, $h(-\tau)$ aynalanmış hal, $h(t-\tau)$ ise bunun $t$ kadar kaydırılmış halidir. Örneğin $y(0)=\int x(\tau)h(-\tau)\,d\tau$. MATLAB demosunda (2 genlikli darbe ile 1 genlikli darbe) kesişme başlayınca çıkış artar, tam kesişmede sabit kalır, kısmi kesişmede yeniden azalır; sonuç bir yamuktur.
- **Ayrık grafiksel örnek (ekrandan, 02:15:00, 01:45:00, 01:50:00).** $x[n]$: $n=0,1,2$'de $2,2,1$; $h[n]$: $n=0..4$'te 3. Slaytta $x$ aynalanmıştır (kısa olan). $n<0$ için kesişme yoktur, $y[n]=0$. $n=0$: $3\cdot2=6$. $n=1$: $3\cdot2+3\cdot2=12$. $n=2$: $3\cdot1+3\cdot2+3\cdot2=15$. $n=3,4$: tam kesişme, 15. Sonra elemanlar dışarı çıkar: $y[5]=9$, $y[6]=3$, $n\ge7$ için 0 (son iki değer python ile doğrulandı).
- **Sürekli grafiksel örnek (ekrandan, 02:05:00 ve 02:10:00).** $x(\tau)=2$ ($0\le\tau\le2$), $h(t)=3$ ($0\le t\le1$); kısa olan $h$ aynalanır. $h(t-\tau)$'nun sol kenarı $t-1$, sağ kenarı $t$'dir. Bölgeler: $t<0$ için $y=0$; $0<t\le1$ için $y=\int_0^t 6\,d\tau=6t$; $1<t\le2$ için $y=\int_{t-1}^{t}6\,d\tau=6$; $2<t\le3$ için $y=\int_{t-1}^{2}6\,d\tau=18-6t$; $t>3$ için $y=0$.
- **Uygulamalar.** Amortisör tasarımında yay için dürtü yanıtı bulunur, farklı yol girişleri konvolüsyonla denenir. Yankı sistemi farklı seslere uygulanabilir. Görüntüde bir filtre (şablon) tüm görüntü üzerinde gezdirilir; filtreye göre keskinleştirme ya da bulanıklaştırma olur. CNN'ler konvolüsyon ve örnek azaltma (max pooling) katmanlarını art arda kullanır ve filtre katsayılarını veriden öğrenir; sabit bir sistem yerine sistemin parametreleri öğrenilir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
