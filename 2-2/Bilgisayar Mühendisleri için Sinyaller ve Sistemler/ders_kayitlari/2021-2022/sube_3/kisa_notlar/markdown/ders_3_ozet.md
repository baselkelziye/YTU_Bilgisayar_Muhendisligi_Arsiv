# Ders 3 Çalışma Özeti

## Genel Konular

- Geçen haftanın tekrarı ve sinyal sınıflandırma örneği
  - $x(t)=e^{-t}$ ($t\ge 0$), $x(t)=0$ ($t<0$) sinyalinin enerjisi, gücü ve türü (analog/sayısal, sürekli/ayrık, tek/çift, nedensel, deterministik/rastgele) birlikte bulundu.
  - Ayrık zamanlı bir sinyalin enerjisi toplam ile hesaplandı.
- Analog ve sayısal işaretlerin ayrımı
  - Analog: sürekli zaman ve sürekli genlik. Sayısal: ayrık zaman ve ayrık genlik.
  - ADC içindeki üç adım: örnekleme (zamanı ayrıklaştırır), kuantalama/nicemleme (genliği ayrıklaştırır), kodlama.
- MATLAB uygulaması: tren sesi ve kuantalama
  - Hazır `train` sesi yüklendi, dinlendi, çizildi; genliği 2 ile çarpıldı.
  - Ses 4, 2 ve 32 seviyeye kuantalanarak seviye sayısının ses kalitesine etkisi gösterildi.
- Sönümlü ve büyüyen sinüzoidler
  - $x(t)=e^{\sigma t}\cos(\omega t+\theta)$; üstel bir sinyal ile kosinüsün eleman eleman çarpımı.
  - MATLAB'da $e^{-0.02t}$ ile bir sinüsün çarpımı çizildi; `.*` (eleman eleman çarpım) vurgulandı.
- Karmaşık üstel sinyaller ve Euler formülü
  - $e^{j\varphi}=\cos\varphi+j\sin\varphi$; reel ve sanal kısımlar ayrı çizilir.
- Temel sinyaller
  - Birim basamak $u(t)$ ve $u[n]$, MATLAB'da `stem` ile çizimi.
  - Örnek: $u[n-5]$ ve $10u[n-5]+10u[n+5]$ çizimi; aynı ifadenin sürekli zaman karşılığı.
  - Parçalı fonksiyonları $u(t)$ ile çarpım ya da fark olarak yazma; $u(t)-u(t-1)$ ile darbe.
  - Birim dikdörtgen $\mathrm{rect}(t)$, birim rampa $r(t)$, birim üçgen $\Delta(t)$.
- Temel sinyallerden karmaşık sinyal kurma: darbeli Doppler RF dalga formu
  - Kayan ve ölçeklenen dikdörtgen darbelerin toplamı ile bir kosinüs taşıyıcının çarpımı.
- Birim dürtü (delta) fonksiyonu
  - Tanım, gösterim (ok), ayrık karşılığı $\delta[n]$.
  - Ötelenmiş dürtülerin çizimi, eleme (sifting/örnekleme) özelliği, integral sınırları.
  - Fiziksel yorum: çekiç darbesi, sopanın topa vurması, kondansatörün anlık şarjı.
  - Dürtü içeren bir fonksiyonun integrali ve birim basamağın türevi.

## Hocanın Özellikle Vurguladığı Kısımlar

- Sinyal sorusunda önce sinyali çizin.
  - Çizim, integral sınırlarını ve sinyalin türünü görmeyi kolaylaştırır.
- Analog/sayısal ile sürekli/ayrık zaman ayrımı sık karıştırılıyor.
  - Analog ve sayısal ayrımı genliğe de bakar; sürekli ve ayrık ayrımı yalnız zamana bakar.
- MATLAB'da iki vektörü eleman eleman çarpmak için `.*` kullanılır.
  - `*` matris çarpımı yapmaya çalışır ve $1\times N$ boyutlu iki vektörde boyut hatası verir.
- Euler formülü sürekli kullanılacak, çok önemli.
- Dürtü fonksiyonu bu dersin belki de en önemli fonksiyonu.
  - Dürtünün "değeri" değil, altındaki alan 1'dir; $t+1+\delta(t)$ gibi bir ifadede dürtü ayrı bir ok olarak çizilir.
  - Eleme özelliğinde dürtünün yeri integral aralığının içinde olmalıdır.
- Enerjinin birimi sinyalin neyi temsil ettiğine bağlıdır.
  - Sinyal bilinmiyorsa birim yazılmaz; akım ya da gerilim olsaydı joule anlamlı olabilirdi.

## Kısa Tekrar Notları

- Sürekli zaman enerjisi: $E=\int_{-\infty}^{\infty}|x(t)|^2\,dt$. Ayrık zaman: $E=\sum_{n=-\infty}^{\infty}|x[n]|^2$.
- Güç: $P=\lim_{T\to\infty}\dfrac{1}{2T}\int_{-T}^{T}|x(t)|^2dt$; enerji sonluysa $P=0$.
- $e^{-t}u(t)$ için $E=0.5$, $P=0$; analog, sürekli, ne tek ne çift, nedensel, deterministik.
- Nedensellik: $t<0$ için $x(t)=0$.
- Deterministik sinyalin her andaki değeri formülden bulunur; rastgele sinyalin bir sonraki değeri bilinemez (zar örneği).
- Kuantalama seviyesi arttıkça ses orijinale yaklaşır; 4 seviye çok bozuk, 32 seviye neredeyse orijinal.
- $\sigma<0$: sönümlü, $\sigma>0$: büyüyen sinüzoid.
- $u(t)=1$ ($t\ge0$), $0$ ($t<0$). $u[n-5]$: sağa 5 birim kayma; içini sıfıra eşitleyip başlangıç noktası bulunur.
- $\mathrm{rect}(t)=1$, $|t|\le 1/2$; genişlik 1, genlik 1, çift sinyal.
- $r(t)=t\,u(t)$; $r(t)=\int_{-\infty}^{t}u(\tau)\,d\tau$.
- $\Delta(t)=1-|t|$, $|t|<1$; dışında 0.
- Darbeli Doppler: $\sum_{n=-2}^{2}A\,\mathrm{rect}\!\left(\frac{t-nT}{\tau}\right)\cos(\omega t)$.
- $\int_{-\infty}^{\infty}\delta(t)\,dt=1$; $\int f(t)\delta(t-t_0)\,dt=f(t_0)$.
- $\int_a^b\delta(t)\,dt=1$ yalnız $a<0<b$ ise; aralık 0'ı içermiyorsa 0.
- $\dfrac{du(t)}{dt}=\delta(t)$, $\int_{-\infty}^{t}\delta(\tau)\,d\tau=u(t)$.
- Dürtü içeren fonksiyonun integralinde her dürtüde dürtünün genliği kadar sıçrama olur.

## Detaylı Açıklamalar

- **Sinyal sınıflandırma örneği.** $x(t)$, $t<0$ için 0 ve $t\ge0$ için $e^{-t}$ olarak verildi. Çizildiğinde sinyal $t=0$'da 1'den başlayıp azalarak sıfıra yaklaşır. Enerji integralinin sınırları, sinyal $t<0$'da sıfır olduğu için $[0,\infty)$ olur: $E=\int_0^\infty e^{-2t}dt=-\tfrac12\left[e^{-\infty}-e^{0}\right]=0.5$ (ekrandan, 00:25:00). Enerji sonlu olduğundan güç $P=\lim_{T\to\infty}E/(2T)=0$ çıkar: sabit bir sayı sonsuza bölünür. Sinyal her $t$ için değer aldığından analog ve süreklidir; sıfıra göre simetrisi olmadığından ne tek ne çifttir; $t<0$ için sıfır olduğundan nedenseldir; formülle tanımlı olduğundan deterministiktir.
- **Ayrık zaman enerjisi.** Değerleri $x[0]=-1$, $x[1]=1$, $x[2]=0$, $x[3]=-2$ olan (başka yerlerde 0) bir ayrık sinyalin enerjisi integral yerine toplamla bulunur: $E=1+1+0+4=6$. Verilmeyen değerler sıfır kabul edilir, bu yüzden toplamın sınırları 0 ile 3 arasına daralır.
- **Analog ve sayısal işaretler.** Slayttaki dört grafikte yalnız sürekli zaman ve sürekli genlikli olan analogdur; ayrık zaman ve ayrık genlikli olan sayısaldır (ekrandan, 00:30:00). Sürekli zaman ve ayrık genlikli (basamaklı) bir sinyal de sürekli zaman sinyalidir. Sayısal örnekte genlik yalnız birkaç seviye (0, 1, 2) alır; bu kuantalanmış bir çıktıdır.
- **Tren sesi ve kuantalama.** MATLAB'daki hazır `train` verisi yüklendiğinde 12880 örnekli `y` vektörü ve örnekleme frekansı `Fs = 8192` Hz gelir (ekrandan, 00:35:00). Ses yaklaşık 1,57 saniyedir. Çizimde ilk "düdük" yaklaşık 0–0,5 s, ikincisi yaklaşık 0,6–1,5 s arasındadır. `y` 2 ile çarpılınca ses yükselir ve genlik $[-2,2]$ aralığına çıkar. Kuantalama kodu (ekrandan, 00:40:00):

  ```matlab
  yQuantized = zeros(1,length(y));
  Qstep = (1 - (-1))/4;
  for i = 1:length(y)
     yQuantized(i) = floor(y(i)/Qstep)*Qstep + Qstep/2;
  end
  ```

  Sinyalin aralığı $[-1,1]$ olduğundan 4 seviyede adım 0,5 olur ve seviyeler $-0.75, -0.25, 0.25, 0.75$ çıkar. Tam $y=1$ olan örnekler $1.25$'e gider; hocanın "bazı noktalarda üste çıkıyor, onları dikkate almayın" dediği budur. Seviye 2'ye inince ses daha da bozulur, 32'ye çıkınca neredeyse orijinal duyulur. Günümüz telefonlarındaki ADC'ler $2^{12}$ mertebesinde seviye kullanır.
- **Sönümlü sinüzoid MATLAB örneği.** $t$ $-100$'den $100$'e 0,02 adımla tanımlandı (10001 örnek), `x1 = exp(-0.02*t)`, `x2 = sin(10*pi*t/250)`, `x3 = x1.*x2` yazıldı ve `plot(t,x3)` ile genliği zamanla azalan bir sinüs elde edildi (ekrandan, 00:50:00). Üsteki işaret artı olsaydı genlik giderek büyürdü.
- **Karmaşık üstel.** $e^{\sigma t}e^{j(\omega t+\theta)}=e^{\sigma t}\cos(\omega t+\theta)+j\,e^{\sigma t}\sin(\omega t+\theta)$. İşaret karmaşık olduğu için doğrudan çizilmez; reel kısım (kosinüs, $t=0$'da tepeden başlar) ve sanal kısım (sinüs, $t=0$'da sıfırdan başlar) ayrı çizilir. $\sigma$'nın işareti iki bileşenin birlikte sönümlenip büyüyeceğini belirler.
- **Birim basamak örnekleri.** $f[n]=u[n-5]$, $n\ge5$ için 1'dir. $g[n]=10u[n-5]+10u[n+5]$ iki parçanın toplamı olarak çizilir: $n<-5$ için 0, $-5\le n<5$ için 10, $n\ge5$ için 20 (ekrandan, 01:10:00). Aynı ifade sürekli zamanda yazılsaydı $-5$'te 10'a, $5$'te 20'ye çıkan basamaklı bir fonksiyon olurdu.
- **Rampa ve basamak ilişkisi.** $r(t)=\int_{-\infty}^{t}u(\tau)d\tau$. $t=1$'deki rampa değeri $u$'nun 1'e kadarki alanı, yani 1'dir; $t=2$'de 2'dir. Basamak sabit kaldığı için alan sabit hızla artar ve rampanın eğimi sabittir.
- **Darbeli Doppler dalga formu.** Uydulara takılan bir radarda kullanılan bu sinyal, $\tau$ süre açık kalan ve $T$'de bir tekrarlanan kosinüs parçalarından oluşur (ekrandan, 01:25:00). Önce genliği $A$, genişliği $\tau$ olan darbe $A\,\mathrm{rect}(t/\tau)$ ile yazılır (genlikte ölçekleme ve zamanda ölçekleme). Sonra $-2T,-T,0,T,2T$'ye kaydırılarak (ör. $-2T$ için $A\,\mathrm{rect}((t+2T)/\tau)$) beş darbe toplanır ve $\cos(\omega t)$ ile çarpılır: $\sum_{n=-2}^{2}A\,\mathrm{rect}((t-nT)/\tau)\cos(\omega t)$ (ekrandan, 01:30:00).
- **Birim dürtü.** $t=0$'da çok büyük, uzaklaştıkça küçük değer alan ve altındaki alanı 1 olan her fonksiyon dürtü gibi davranabilir; bu yüzden tek bir dürtü şekli yoktur. Genişlik $\epsilon$ küçüldükçe yükseklik büyür. Grafikte ok ile gösterilir (ekrandan, 01:35:00). $t+1+\delta(t)$ fonksiyonunda dürtü ayrı bir ok olarak çizilir; hoca $t=0$'daki değeri, dürtüyü 1 kabul ederek $0+1+1=2$ diye yorumladı. Ayrık karşılık $\delta[n]$ yalnız $n=0$'da 1'dir ve `stem` ile kolayca çizilir.
- **Eleme özelliği.** $\int_{-\infty}^{\infty}f(t)\delta(t)dt=f(0)$, $f$ sıfırda sürekli olmak koşuluyla (ekrandan, 01:45:00). Dürtü sıfır dışında sıfır olduğundan $f$'in yalnız $t=0$ civarındaki değeri kalır. Sabit katsayı integral dışına çıkar; iki fonksiyonun çarpımı olursa sonuç $f(0)g(0)$ olur. Dürtü $t_0$'a kaydırılırsa $f(t_0)$ elde edilir. İntegral aralığı 0'ı içermiyorsa sonuç 0'dır; uç noktalardan biri 0 ise belirsizdir (ekrandan, 01:50:00).
- **Dürtülü fonksiyonun integrali.** $x(t)=1+\delta(t-1)-2\delta(t-2)$ ve $y(t)=\int_0^t x(\tau)d\tau$ için $y$, 0'dan 1'e eğimi 1 olan rampa gibi artar, $t=1$'de 1 sıçrayarak 2'ye çıkar, $t=2$'ye kadar 3'e yükselir, $t=2$'de 2 düşerek 1'e iner ve artmaya devam eder (ekrandan, 02:00:00). Basamağın türevi ise $t=0$'daki ani değişimi gösteren $\delta(t)$'dir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
