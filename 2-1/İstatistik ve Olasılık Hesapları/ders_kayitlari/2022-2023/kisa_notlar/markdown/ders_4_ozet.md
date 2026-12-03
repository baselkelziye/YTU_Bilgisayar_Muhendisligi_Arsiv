# Ders 4 Çalışma Özeti

## Genel Konular

- Gama dağılımı (devam)
  - Gama dağılımının iki parametresi vardır: $\lambda$ (üstel dağılımdaki oran parametresiyle aynı) ve $\alpha$ (olay sayısı). Üstel dağılım tek bir olay için bekleme süresini, gama dağılımı $\alpha$ tane olay için bekleme süresini modeller.
  - Yoğunluk fonksiyonu: $f(x) = \dfrac{\lambda^\alpha}{\Gamma(\alpha)}\, x^{\alpha-1} e^{-\lambda x}$, $x > 0$. Formülün ezberlenmesi gerekmediği söylendi.
  - Gama fonksiyonu: $\Gamma(\alpha) = \int_0^\infty x^{\alpha-1} e^{-x}\,dx$, $\alpha > 0$ (ekrandan, 00:15:00). Kısmi integrasyonla $\Gamma(\alpha+1) = \alpha\,\Gamma(\alpha)$ elde edilir; $\alpha$ tam sayıysa $\Gamma(\alpha+1) = \alpha!$ olur.
  - $\alpha = 1$ iken gama yoğunluğu üstel dağılımın yoğunluğuna dönüşür.
- Gama dağılımının beklenen değeri ve varyansı
  - $\alpha$ tam sayıysa gama rastgele değişkeni $\alpha$ tane bağımsız $\text{Exponential}(\lambda)$ değişkeninin toplamıdır (ekrandan, 00:20:00).
  - Buradan $E(X) = \alpha/\lambda$ ve $\text{Var}(X) = \alpha/\lambda^2$ bulunur.
  - Ders sonrası not: Hoca tahtada (ekrandan, 00:25:00) ve sözlü olarak varyansı $\alpha^2/\lambda^2$ diye verdi. Doğrusu $\alpha/\lambda^2$'dir, çünkü bağımsız değişkenlerin toplamının varyansı varyansların toplamıdır: $\alpha \cdot \frac{1}{\lambda^2}$.
- Gama yoğunluğunun şekli
  - $\alpha < 1$: yoğunluk sıfır yakınında çok büyüktür, sonra azalır.
  - $\alpha = 1$: üstel dağılım; $x=0$'da değeri $\lambda$'dır, azalarak sıfıra gider.
  - $\alpha > 1$: sıfırdan başlar, tepe yapar, sonra azalır; normal dağılıma benzer bir görünüm alır (ekrandan, 00:25:00).
  - Şekil çeşitliliği sayesinde gama dağılımı yalnız zaman değil, fiziksel büyüklükler için de kullanılabilir.
- Gama olasılıklarının hesaplanması
  - Gama dağılımının CDF'si için analitik bir çözüm yoktur; olasılıklar bilgisayar programlarıyla ya da istatistik kitaplarındaki tablolarla hesaplanır (ekrandan, 00:30:00).
  - Gama-Poisson formülü: $T \sim \text{Gamma}(\alpha, \lambda)$, $\alpha$ olayın gerçekleşme süresi ve $X$, $t$ süresindeki olay sayısı (Poisson) ise $P(T > t) = P(X < \alpha)$ ve $P(T \le t) = P(X \ge \alpha)$ (ekrandan, 00:35:00). Poisson olasılıkları daha kolay hesaplandığından bu eşitlikten yararlanılır.
  - İntegral doğrudan da alınabilir; genellikle kısmi integrasyon gerekir.
- Normal dağılım
  - $X \sim \text{Normal}(\mu, \sigma)$, $f(x) = \dfrac{1}{\sigma\sqrt{2\pi}}\, e^{-\frac{(x-\mu)^2}{2\sigma^2}}$ (ekrandan, 00:40:00).
  - Çan biçiminde, $\mu$ etrafında simetrik bir yoğunluktur. $\sigma$ küçüldükçe olasılık $\mu$ çevresinde toplanır, büyüdükçe yayılır.
  - $E(X) = \mu$, $\text{Var}(X) = \sigma^2$; bu yüzden $\sigma$ standart sapmadır.
- Standart normal dağılım
  - $Z \sim \text{Normal}(\mu = 0, \sigma = 1)$, $f(z) = \dfrac{1}{\sqrt{2\pi}}\, e^{-z^2/2}$ (ekrandan, 00:45:00).
  - Dönüşüm: $Z = \dfrac{X - \mu}{\sigma}$ ve tersi $X = \mu + \sigma Z$ (ekrandan, 00:50:00).
  - Normal dağılımın CDF'sinin de analitik çözümü yoktur. Bilgisayar programları ya da kitapların sonundaki tablolar kullanılır; tablolar yalnız standart normal dağılımın CDF'sini verir. Standart normal CDF'si $\Phi$ ile gösterilir (ekrandan, 00:55:00).
- Normal dağılım örnekleri
  - Gelir örneği: $\mu = 900$, $\sigma = 200$ için $P(600 < X < 1200) = \Phi(1.5) - \Phi(-1.5) = 0.9332 - 0.0668 \approx 0.8664$.
  - Ters CDF örneği: en yoksul %3'ün üst sınırı $x = 900 + 200 \cdot (-1.88) = 524$.
- Merkezi limit teoremi (MLT, Central Limit Theorem)
  - Çok sayıda rastgele değişken toplandığında toplamın dağılımı yaklaşık normaldir (ekrandan, 01:35:00).
  - $S_n = X_1 + \dots + X_n$; $X_i$ bağımsız, $E(X_i) = \mu_0$, $\text{Var}(X_i) = \sigma_0^2$ ise $n \to \infty$ için $S_n$ yaklaşık $\text{Normal}(\mu = n\mu_0,\ \sigma^2 = n\sigma_0^2)$ dağılır (ekrandan, 01:40:00).
  - Pratikte $n \ge 30$ ise MLT kullanılabilir.
  - Disk örneği: 300 görüntü, ortalama 1 GB, standart sapma 0.5 GB, boş alan 330 GB. $S_{300} \approx \text{Normal}(300, 75)$, $P(S_{300} \le 330) = \Phi(3.46) \approx 0.9997$.
- Normal yaklaşımı (binom, gama, negatif binom)
  - Binom, Bernoulli değişkenlerinin; gama, üstel değişkenlerin; negatif binom, geometrik değişkenlerin toplamıdır. Bu yüzden $n$ (ya da $\alpha$) büyükse normal dağılımla yaklaşık hesaplanabilirler.
  - Binom için: $X \sim \text{Binomial}(n, p)$ ise $X \approx \text{Normal}(\mu = np,\ \sigma^2 = np(1-p))$ (ekrandan, 02:05:00). Büyük $n$ için $\binom{n}{x}$ içindeki faktöriyeller ($3000!$ gibi) hesaplanması zor sayılardır.
- Süreklilik düzeltmesi (continuity correction)
  - Kesikli bir dağılım sürekli bir dağılımla yaklaşık hesaplanırken gerekir (ekrandan, 02:10:00).
  - Sürekli dağılımda tek noktanın olasılığı sıfırdır; kesikli $x$ değeri $[x - \tfrac12,\ x + \tfrac12]$ aralığıyla temsil edilir: $P(X = x) \approx P(x - \tfrac12 < Y < x + \tfrac12)$ (ekrandan, 02:15:00).
  - $P(X \le x) \approx P(Y \le x + \tfrac12)$; $P(3 < X \le 5) \approx P(3.5 < Y < 5.5)$; $P(3 < X < 5) \approx P(3.5 < Y < 4.5)$.
  - Sürekli bir dağılım (ör. gama) başka bir sürekli dağılımla (normal) yaklaşık hesaplanırken düzeltme gerekmez: $P(3 < X \le 5) \approx P(3 < Y < 5)$.

## Hocanın Özellikle Vurguladığı Kısımlar

- Normal dağılım ve standart normal dağılım
  - Hoca bu konuların çok önemli olduğunu ve not alınması gerektiğini söyledi. Standart normale dönüştürme ve $\Phi$ tablosundan okuma bütün hesapların temelidir.
- Merkezi limit teoremi
  - Hoca MLT'nin çok önemli olduğunu iki nedenle açıkladı: toplamlar ve ortalamalar hesaplamalarda çok sık kullanılır; ayrıca binom, gama ve negatif binom gibi dağılımlar toplam olduğundan büyük parametrelerde normal ile yaklaşık hesaplanabilir.
  - $X_i$'lerin bağımsız ve aynı beklenen değer ile varyansa sahip olması gerektiği sonradan eklendi.
- Tablo okuma
  - Standart normal tablosunun okunmasının bilinmesi gerektiği vurgulandı; örnek olarak 3.46 değerinin tabloda aranıp 0.9997'nin bulunması önerildi.
- Süreklilik düzeltmesi yalnız kesikli bir dağılım sürekli bir dağılımla yaklaşık hesaplanırken kullanılır.

## Kısa Tekrar Notları

- Gama$(\alpha, \lambda)$: $\alpha$ olay için bekleme süresi; $\alpha$ tam sayıysa $\alpha$ tane üstel değişkenin toplamı; $E = \alpha/\lambda$, $\text{Var} = \alpha/\lambda^2$.
- $\Gamma(\alpha+1) = \alpha\Gamma(\alpha)$; tam sayı için $\Gamma(\alpha+1) = \alpha!$; $\alpha=1$ ise üstel dağılım.
- Gama-Poisson: $P(T > t) = P(X < \alpha)$, $P(T \le t) = P(X \ge \alpha)$.
- Normal$(\mu, \sigma)$: simetrik çan eğrisi, $E = \mu$, $\text{Var} = \sigma^2$.
- $Z = (X - \mu)/\sigma$, $X = \mu + \sigma Z$; $\Phi$ = standart normal CDF.
- $P(a < X < b) = \Phi\!\left(\frac{b-\mu}{\sigma}\right) - \Phi\!\left(\frac{a-\mu}{\sigma}\right)$.
- Ters CDF: $F(x) = p$ ise $x = \mu + \sigma\,\Phi^{-1}(p)$.
- MLT: $S_n \approx \text{Normal}(n\mu_0,\ n\sigma_0^2)$, $n \ge 30$.
- Binom yaklaşımı: $\text{Normal}(np,\ np(1-p))$.
- Süreklilik düzeltmesi: kesikli → sürekli geçişte $\pm\tfrac12$; sürekli → sürekli geçişte yok.

## Detaylı Açıklamalar

- Ders, önceki derste başlayan sürekli dağılımlar konusunun devamıdır. Düzgün ve üstel dağılımdan sonra gama dağılımına geçilmişti. Gama dağılımı $\alpha$ tane nadir olayın gerçekleşmesi için geçen süreyi modeller. Tam sayı $\alpha$ için gama değişkeni $\alpha$ tane bağımsız $\text{Exponential}(\lambda)$ değişkeninin toplamı olarak yazılabilir. Beklenen değerin doğrusallığından $E(X) = \alpha \cdot \frac{1}{\lambda}$ bulunur. Bağımsız değişkenlerin toplamının varyansı varyansların toplamıdır; bu yüzden $\text{Var}(X) = \alpha \cdot \frac{1}{\lambda^2}$ olur. Hoca burada sabitin varyanstan karesi alınarak çıktığını söyleyip $\alpha^2/\lambda^2$ yazdı. Bu, $\alpha$ tane farklı bağımsız değişkenin toplamı ile tek bir değişkenin $\alpha$ katı karıştırıldığı için yapılmış bir hatadır.
- Gama dağılımında olasılık hesabı zordur, çünkü CDF analitik olarak yazılamaz. Üç yol gösterildi: bilgisayar programları ya da tablolar, Gama-Poisson formülü ve integralin kısmi integrasyonla doğrudan alınması. Gama-Poisson formülünün mantığı şöyledir: $\alpha$'ncı olayın $t$'den sonra gerçekleşmesi, $t$ süresinde $\alpha$'dan az olay olması demektir. Bu yüzden $P(T > t) = P(X < \alpha)$ yazılır.
- Normal dağılım iki parametrelidir ve parametreleri doğrudan ortalama ile standart sapmadır. Standart normal dağılım ($\mu=0$, $\sigma=1$) bir referans dağılımdır. Herhangi bir normal değişken önce $\mu$ çıkarılarak merkeze kaydırılır, sonra $\sigma$'ya bölünerek ölçeklenir. Kitaplardaki tablolar yalnız $\Phi$ için hazırlanmıştır, çünkü $\mu$ ve $\sigma$ her değeri alabileceğinden her normal için ayrı tablo yapılamaz.
- Gelir örneğinde 600 ve 1200 sınırları $z = -1.5$ ve $z = 1.5$'e dönüşür. İstenen oran $\Phi(1.5) - \Phi(-1.5) = 0.9332 - 0.0668 = 0.8664$'tür. Devam sorusunda en yoksul %3'ün sınırı soruldu. Bu bir ters CDF sorusudur: $\Phi(z) = 0.03$ koşulunu sağlayan $z$ tablodan $-1.88$ okunur ve $x = 900 + 200 \cdot (-1.88) = 524$ bulunur.
- Merkezi limit teoremi, bağımsız ve aynı ortalama ile varyansa sahip değişkenlerin toplamının, $n$ büyüdükçe normal dağılıma yaklaştığını söyler. Toplamın ortalaması $n\mu_0$, varyansı $n\sigma_0^2$'dir. Disk örneğinde 300 görüntünün toplam boyutu yaklaşık $\text{Normal}(300, 75)$ dağılır. 330 GB'lık boş alanın yetme olasılığı $\Phi\!\left(\frac{330 - 300}{\sqrt{75}}\right) = \Phi(3.46) \approx 0.9997$'dir. Ortalamalar da toplamın bir sabite bölünmesi olduğundan büyük $n$ için normal dağılır.
- Binom dağılımında büyük $n$ için $\binom{n}{x}$ hesabı çok büyük faktöriyeller gerektirir. Binom değişkeni Bernoulli değişkenlerinin toplamı olduğundan MLT ile $\text{Normal}(np, np(1-p))$ kullanılabilir. Kesikli bir dağılım sürekli bir dağılımla yaklaşık hesaplandığında süreklilik düzeltmesi yapılmalıdır. Kesikli $x$ değeri sürekli dağılımda $x - \frac12$ ile $x + \frac12$ arasındaki alanla temsil edilir. Eşitsizliğin kesin mi kesin değil mi olduğuna göre $\pm\frac12$ seçilir. Gama gibi sürekli bir dağılım normal ile yaklaşık hesaplandığında düzeltmeye gerek yoktur.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
