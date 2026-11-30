# Ders 7 Çalışma Özeti

## Genel Konular

- Olasılık teorisinde limit teoremleri (giriş)
  - Limit teoremleri olasılık teorisinin temel sonuçlarıdır; tek tek gözlemlerin davranışı ile toplu (ortalama, toplam) davranış arasında köprü kurar ve istatistiksel çıkarımın temelini oluşturur (ekrandan, 00:20:00).
  - Derste iki ana teorem işlendi: Büyük Sayılar Yasası (LLN) ve Merkezi Limit Teoremi (CLT). İkisi de istatistiğin, oradan da mühendislik ve finans uygulamalarının dayanağıdır.
- Örneklem ortalaması (sample mean)
  - $X_1, X_2, \dots, X_n$ bağımsız ve aynı dağılımlı (i.i.d.) rastgele değişkenler olsun. Örneklem ortalaması (ekrandan, 00:25:00):
    - $\bar{X} = \dfrac{X_1 + X_2 + \dots + X_n}{n}$
  - Özellikleri (ekrandan, 00:25:00):
    - $\mathbb{E}[\bar{X}] = \mathbb{E}[X_1] = \mu$
    - $\mathrm{Var}(\bar{X}) = \dfrac{\mathrm{Var}(X_1)}{n} = \dfrac{\sigma^2}{n}$
  - $\mu$ ve $\sigma^2$ anakütlenin (popülasyonun) gerçek, teorik ortalaması ve varyansıdır; frekansçı yaklaşımda bunlar hiçbir zaman tam bilinmez, örneklemden hesaplanan $\bar{X}$ ile tahmin edilir.
  - $n \to \infty$ iken $\mathrm{Var}(\bar{X}) \to 0$ olur ve $\bar{X}$ gerçek ortalamaya yaklaşır. Bu yüzden toplanabildiği kadar çok gözlem toplamak tahmini iyileştirir.
- Zayıf Büyük Sayılar Yasası (WLLN)
  - Teorem: $X_1, \dots, X_n$ i.i.d. ve beklenen değeri sonlu, $\mathbb{E}[X_i] = \mu < \infty$ olsun. Her $\epsilon > 0$ için (ekrandan, 00:30:00):
    - $\displaystyle \lim_{n\to\infty} P(|\bar{X} - \mu| \ge \epsilon) = 0$
  - Bu, $\bar{X} \xrightarrow{p} \mu$ diye yazılır: "örneklem ortalaması olasılıkta $\mu$'ye yakınsar".
  - Yani $\bar{X}$'in $\mu$'den $\epsilon$'dan fazla sapma olasılığı sıfıra, $\epsilon$ içinde kalma olasılığı bire gider.
  - $< \infty$ gösterimi "sonlu" demenin kısa yoludur.
  - İspat (sonlu varyans varsayımıyla), Chebyshev eşitsizliğiyle (ekrandan, 00:30:00):
    - $P(|\bar{X} - \mu| \ge \epsilon) \le \dfrac{\mathrm{Var}(\bar{X})}{\epsilon^2} = \dfrac{\sigma^2/n}{\epsilon^2} = \dfrac{\sigma^2}{n\epsilon^2} \to 0$, $n \to \infty$
    - $\sigma^2$ ve $\epsilon$ sabittir; sabit bölü $n$ sıfıra gider.
  - Görselleştirme: üç simülasyonda ($\mu = 1$) örneklem büyüklüğü 0'dan 200'e çıktıkça örneklem ortalamaları 1 çevresindeki dalgalanmayı bırakıp 1'e yakınsıyor (ekrandan, 00:40:00).
- Python ile örneklem ortalaması simülasyonu
  - Gerçek ortalama $\mu = 3$; her gözlem $\mu$ artı rastgele bir hatadır. Hata `magnitude*2*(random.random()-0.5)` ile $[-5, 5]$ aralığında düzgün dağılımlı üretildi (ekrandan, 00:50:00).
  - `sample(n)` $n$ gözlemlik örneklem, `sample_mean` ortalama, `sample_variance` $n-1$'e bölen örneklem varyansı, `sample_of_sample_means(n, m)` $m$ tane örneklem ortalaması üretir (ekrandan, 01:15:00 ve 02:00:00).
  - Her çalıştırmada farklı bir örneklem ortalaması çıktığı için örneklem ortalaması kendisi bir rastgele değişkendir; $\mathbb{E}[\bar{X}]$ ve $\mathrm{Var}(\bar{X})$, örneklem ortalamalarının ortalaması ve varyansıyla tahmin edildi.
  - $n$ büyüdükçe örneklem ortalamalarının ortalaması 3'e yaklaştı, varyansı sıfıra indi (ör. $n = 200000$ için yaklaşık $4{,}43 \times 10^{-5}$; ekrandan, 02:00:00).
- Örneklem varyansı
  - $S^2 = \dfrac{1}{n-1}\sum_{i=1}^{n} (X_i - \bar{X})^2$; anakütle varyansını tahmin eder. $n$ yerine $n-1$'e bölmenin nedeni ileride işlenecek.
- Merkezi Limit Teoremi (CLT)
  - Teorem: $X_1, \dots, X_n$ i.i.d., $\mathbb{E}[X_i] = \mu < \infty$ ve $0 < \mathrm{Var}(X_i) = \sigma^2 < \infty$ olsun. Normalleştirilmiş değişken (ekrandan, 01:35:00):
    - $Z_n = \dfrac{\bar{X} - \mu}{\sigma/\sqrt{n}} = \dfrac{X_1 + X_2 + \dots + X_n - n\mu}{\sqrt{n}\,\sigma}$
  - $Z_n \xrightarrow{d} Z \sim \mathcal{N}(0,1)$, yani dağılımda standart normale yakınsar. Eşdeğeri: $\lim_{n\to\infty} P(Z_n \le x) = \Phi(x)$, her $x \in \mathbb{R}$ için. $\Phi$ standart normalin birikimli dağılım fonksiyonudur.
  - $\sigma/\sqrt{n}$, örneklem ortalamasının standart sapmasıdır; yani $\bar{X}$'ten kendi ortalaması çıkarılıp kendi standart sapmasına bölünür.
  - Anlamı: yeterince çok rastgele değişkenin toplamı (ya da ortalaması) yaklaşık normal dağılır. Sonuç çok geneldir: $X_i$ kesikli, sürekli ya da karışık olabilir; asıl dağılım çarpık, düzgün vb. herhangi bir biçimde olabilir.
- CLT örneği: Bernoulli'den normale (ekrandan, 01:40:00)
  - $X_i \sim$ Bernoulli($p$): $\mathbb{E}[X_i] = p$, $\mathrm{Var}(X_i) = p(1-p)$.
  - Toplam $Y_n = X_1 + \dots + X_n \sim$ Binom($n, p$).
  - $Z_n = \dfrac{Y_n - np}{\sqrt{np(1-p)}} \xrightarrow{d} \mathcal{N}(0,1)$. Slayttaki $n = 10$, $p = 0{,}5$ binom histogramı şimdiden çan eğrisine benzer.
- CLT'nin uygulanma adımları ve süreklilik düzeltmesi (ekrandan, 01:45:00)
  - 1) Rastgele değişkeni toplam olarak yaz: $Y = X_1 + \dots + X_n$. 2) $\mathbb{E}[Y] = n\mu$ ve $\mathrm{Var}(Y) = n\sigma^2$ bul. 3) Normalleştir: $Z = \dfrac{Y - n\mu}{\sqrt{n}\,\sigma}$. 4) $Z \approx \mathcal{N}(0,1)$ kabul et.
  - Süreklilik düzeltmesi: kesikli bir değişkene sürekli bir dağılımla yaklaşırken tek bir noktanın olasılığı sürekli dağılımda 0 olur. Bu yüzden $P(Y = 2)$ yerine $P(1{,}5 < Y < 2{,}5)$ alınır:
    - $P(a \le Y \le b) \approx P\left(\dfrac{a - 0{,}5 - n\mu}{\sqrt{n}\,\sigma} \le Z \le \dfrac{b + 0{,}5 - n\mu}{\sqrt{n}\,\sigma}\right)$
- Yakınsama türleri
  - Dört tür: dağılımda yakınsama (en zayıf), olasılıkta yakınsama, hemen hemen kesin (almost sure) yakınsama ve ortalamada ($L^r$) yakınsama. Hemen hemen kesin yakınsama ve ortalamada yakınsama, olasılıkta yakınsamadan güçlüdür.
  - Dağılımda yakınsama: $X_n \xrightarrow{d} X$, eğer $F_X$'in sürekli olduğu noktalarda $\lim_{n\to\infty} F_{X_n}(x) = F_X(x)$. CLT bunun örneğidir.
  - Olasılıkta yakınsama: $X_n \xrightarrow{p} X$, eğer her $\epsilon > 0$ için $\lim_{n\to\infty} P(|X_n - X| \ge \epsilon) = 0$ (ekrandan, 02:15:00). WLLN tam olarak budur: $\bar{X}_n \xrightarrow{p} \mu$.
  - Hemen hemen kesin yakınsama: $X_n \xrightarrow{a.s.} X$, eğer $P(\{\omega : \lim_{n\to\infty} X_n(\omega) = X(\omega)\}) = 1$. Yani hemen her sonuç $\omega$ için $X_1(\omega), X_2(\omega), \dots$ sayı dizisi $X(\omega)$'ya yakınsar.
    - Güçlü Büyük Sayılar Yasası (SLLN) bunun örneğidir: i.i.d. ve $\mathbb{E}[X_i] = \mu$ sonlu ise $\bar{X}_n \xrightarrow{a.s.} \mu$.
  - Ortalamada yakınsama: $X_n \xrightarrow{L^r} X$ ($r \ge 1$), eğer $\lim_{n\to\infty} \mathbb{E}[|X_n - X|^r] = 0$ (ekrandan, 02:20:00). $r = 2$ ise ortalama kare yakınsaması (mean-square convergence) denir.
    - Örnek: $X_n \sim$ Uniform($0, 1/n$) ise $\mathbb{E}[|X_n - 0|] = \mathbb{E}[X_n] = \dfrac{1}{2n} \to 0$, yani $X_n \xrightarrow{L^1} 0$.

<!-- BELİRSİZ: Dağılımda yakınsama, hemen hemen kesin yakınsama ve SLLN slaytlarının karesi yok; tanımlar altyazıdaki anlatımdan standart gösterimle yazıldı. -->

## Hocanın Özellikle Vurguladığı Kısımlar

- Örneklem sayısının önemi
  - $\mathrm{Var}(\bar{X}) = \sigma^2/n$ olduğu için gözlem sayısı arttıkça tahminin varyansı küçülür ve tahmin gerçek ortalamaya yaklaşır. Hoca bunu hem formülle hem simülasyonla gösterdi.
- Ortalama ile örneklem ortalaması farkı
  - $\mu$ anakütlenin teorik ortalamasıdır ve bilinmez; $\bar{X}$ örneklemden hesaplanan bir tahmin edicidir ve kendisi de bir rastgele değişkendir.
- WLLN'nin ispatı doğrudan Chebyshev eşitsizliğinden gelir
  - $\sigma^2/(n\epsilon^2)$ ifadesinde pay sabittir, $n$ büyüdükçe ifade sıfıra gider.
- Merkezi Limit Teoreminin önemi ve genelliği
  - Hoca CLT'yi "çok önemli" diye niteledi: toplamlar, asıl dağılım ne olursa olsun, $n$ yeterince büyükse yaklaşık normaldir ve çok sayıda uygulaması vardır.
- Süreklilik düzeltmesi
  - Kesikli bir değişkene sürekli (normal) dağılımla yaklaşırken her zaman yapılmalıdır; alt sınırdan 0,5 çıkarılır, üst sınıra 0,5 eklenir.
- Kitaptaki örnek ve problemlere bakılması
  - Hoca CLT ve yakınsama konularında kitaptaki örnekleri ve problemleri çalışmayı önerdi.

## Kısa Tekrar Notları

- $\bar{X} = \frac{1}{n}\sum X_i$, $\mathbb{E}[\bar{X}] = \mu$, $\mathrm{Var}(\bar{X}) = \sigma^2/n$.
- WLLN: $\lim_{n\to\infty} P(|\bar{X} - \mu| \ge \epsilon) = 0$, yani $\bar{X} \xrightarrow{p} \mu$; ispatı Chebyshev ile.
- CLT: $Z_n = \frac{\bar{X} - \mu}{\sigma/\sqrt{n}} \xrightarrow{d} \mathcal{N}(0,1)$.
- CLT adımları: toplam yaz, $n\mu$ ve $n\sigma^2$ bul, normalleştir, standart normal tablosu ya da yazılımla olasılığı bul.
- Süreklilik düzeltmesi: $P(a \le Y \le b) \approx P\left(\frac{a - 0{,}5 - n\mu}{\sqrt{n}\sigma} \le Z \le \frac{b + 0{,}5 - n\mu}{\sqrt{n}\sigma}\right)$.
- Simetriden: $P(-a < Z < a) = 2\Phi(a) - 1$.
- Banka örneği: $P(90 < Y < 110) \approx 2\Phi(1{,}41) - 1 \approx 0{,}8414$.
- İletişim örneği: $P(Y > 120) \approx 1 - \Phi(2{,}16) \approx 0{,}0154$ (yaklaşık %1,5).
- Yakınsama gücü: dağılımda < olasılıkta < hemen hemen kesin; ortalamada ($L^r$) da olasılıkta yakınsamadan güçlüdür.
- CLT dağılımda yakınsamanın, WLLN olasılıkta yakınsamanın, SLLN hemen hemen kesin yakınsamanın örneğidir.
- $r = 2$ için $L^r$ yakınsaması ortalama kare yakınsamasıdır.

## Detaylı Açıklamalar

- Örneklem ortalaması ve simülasyon
  - Hoca örneklem ortalamasını tanımladıktan sonra Python'da küçük bir simülasyon yazdı. Gerçek ortalaması $\mu = 3$ olan bir büyüklük her ölçümde rastgele bir hatayla gözleniyor: `observe()` fonksiyonu `mu + rand()` döndürüyor, `rand()` ise `magnitude*2*(random.random()-0.5)` ile $[-\text{magnitude}, \text{magnitude}]$ aralığında düzgün dağılımlı bir hata üretiyor (magnitude = 5, yani gözlemler $-2$ ile $8$ arasında). Önce $n = 2$ gözlemlik örneklemlerin ortalamaları 3'ten epey uzak çıktı (ör. 4,34; 0,73; 1,41; ekrandan, 00:55:00). $n = 20$, $200$, $2000$, $20000$'e çıkıldıkça ortalama 3'e çok yaklaştı (ör. $n = 20000$ için 3,0032; ekrandan, 01:00:00).
  - Her çalıştırmada farklı bir ortalama çıkması, örneklem ortalamasının bir rastgele değişken olduğunu gösterir. Bu yüzden hoca `sample_of_sample_means(n, m)` ile $m$ tane örneklem ortalaması üretti; bunların ortalaması $\mathbb{E}[\bar{X}]$'i, örneklem varyansı da $\mathrm{Var}(\bar{X})$'i tahmin eder. $m = 100$ ile $n$ büyütüldükçe örneklem ortalamalarının ortalaması 3,00'a, varyansı ise sırasıyla yaklaşık 0,04 ($n = 200$), $10^{-4}$ mertebesi ($n = 20000$) ve $4{,}43\times10^{-5}$ ($n = 200000$) değerlerine indi (ekrandan, 02:00:00).
  - Ders sonrası not: Hoca magnitude değerinin varyansla mı standart sapmayla mı ilgili olduğundan emin olmadığını söyledi. $[-a, a]$ aralığında düzgün dağılımın varyansı $a^2/3$'tür; $a = 5$ için $\sigma^2 \approx 8{,}33$ ve $\mathrm{Var}(\bar{X}) = 8{,}33/n$ olur. Bu, $n = 200$ için 0,042 ve $n = 200000$ için $4{,}2\times10^{-5}$ eder; ekrandaki simülasyon sonuçlarıyla uyumludur (python ile kontrol edildi). Yani magnitude, standart sapmanın $\sqrt{3}$ katıdır.
- Banka gişesi örneği (ekrandan, 01:50:00)
  - Bir gişe memuru müşterilere birbirinden bağımsız hizmet veriyor; her müşterinin hizmet süresi $X_i$ için $\mathbb{E}[X_i] = 2$ dakika, $\mathrm{Var}(X_i) = 1$. $Y$ 50 müşteriye hizmet için toplam süre; $P(90 < Y < 110)$ isteniyor.
  - $Y = X_1 + \dots + X_{50}$, $\mathbb{E}[Y] = 50 \times 2 = 100$, $\mathrm{Var}(Y) = 50 \times 1 = 50$, $\mathrm{SD}(Y) = \sqrt{50} \approx 7{,}07$.
  - $P(90 < Y < 110) = P\left(\frac{90 - 100}{7{,}07} < Z < \frac{110 - 100}{7{,}07}\right) = P(-1{,}41 < Z < 1{,}41) = \Phi(1{,}41) - \Phi(-1{,}41) = 2\Phi(1{,}41) - 1 \approx 2(0{,}9207) - 1 = 0{,}8414$.
  - $2\Phi(a) - 1$ eşitliği simetriden gelir: iki kuyruğun her birinin alanı $A$, ortadaki alan $B$ ise $2A + B = 1$ ve $\Phi(a) = A + B$; buradan $B = 2\Phi(a) - 1$.
  - Hoca $\Phi$ değerlerini tablo yerine Python'da `scipy.stats.norm.cdf` ile buldu; `cdf(1.41) - cdf(-1.41)` çıktısı $0{,}84146$ oldu (ekrandan, 02:05:00). Kitap bu değerler için MATLAB fonksiyonu veriyor, eski kitaplarda ise tablo bulunur.
  - Ders sonrası not: Hoca anlatırken sınır değerini birkaç kez "1,45" diye söyledi; slayttaki ve koddaki doğru değer $10/7{,}07 \approx 1{,}41$'dir.
- Dijital iletişim örneği (ekrandan, 02:10:00)
  - Paket başına 1000 bit gönderiliyor; her bit bağımsız olarak $p = 0{,}1$ olasılıkla hatalı. 120'den fazla hata olma olasılığı isteniyor.
  - $X_i \sim$ Bernoulli(0,1), $Y = \sum_{i=1}^{1000} X_i \sim$ Binom(1000; 0,1), $\mathbb{E}[Y] = 100$, $\mathrm{Var}(Y) = 90$.
  - Süreklilik düzeltmesiyle: $P(Y > 120) = P(Y \ge 121) \approx P\left(Z \ge \frac{120{,}5 - 100}{\sqrt{90}}\right) = P\left(Z \ge \frac{20{,}5}{9{,}49}\right) = P(Z \ge 2{,}16) = 1 - \Phi(2{,}16) \approx 1 - 0{,}9846 = 0{,}0154$; yaklaşık %1,5.
  - Hoca 120 yerine 120,5 kullanılmasının süreklilik düzeltmesi olduğunu vurguladı.
- Yakınsama türleri arasındaki ilişki
  - Dağılımda yakınsama yalnız birikimli dağılım fonksiyonlarının yakınsamasıdır ve en zayıf türdür. Olasılıkta yakınsama, $X_n$ ile $X$'in farkının büyük olma olasılığının sıfıra gitmesidir. Hemen hemen kesin yakınsama her (olasılığı 1 olan kümedeki) sonuç için sayı dizisinin yakınsamasıdır. Ortalamada yakınsama ise farkın $r$'inci mutlak momentinin sıfıra gitmesidir.
  - Ders sonrası not: Hoca Uniform($0, 1/n$) örneğinde ifadenin "sonsuza gittiğini" söyledi; doğrusu $\frac{1}{2n} \to 0$'dır (slaytta da böyle). Hoca SLLN'de de "$n$'ye yakınsar" dedi; doğrusu $\mu$'ye yakınsar.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
