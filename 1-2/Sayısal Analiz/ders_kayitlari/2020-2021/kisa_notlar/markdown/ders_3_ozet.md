# Ders 3 Çalışma Özeti: Doğrusal Olmayan Denklemlerin Çözümü ve Grafik Yöntemi

## Genel Konular

- Taylor serisi ve kesme hatası (önceki konunun tekrarı)
  - Taylor açılımı $f(x)=f(x_0)+f'(x_0)(x-x_0)+\frac{f''(x_0)}{2!}(x-x_0)^2+\frac{f'''(x_0)}{3!}(x-x_0)^3+\dots$ biçimindedir; $x_0=0$ noktasındaki açılıma Maclaurin açılımı denir (ekrandan, 00:10:00).
  - Taylor serisi bir fonksiyonu bilinen terimlerin toplamına ayırır (decomposition). Sonsuz terim için fonksiyonun sonsuz kez türevlenebilir olması gerekir; $e^x$ buna örnektir.
  - Dördüncü dereceden bir polinom en fazla dört kez anlamlı türevlenir. Dördüncü türeve kadar açıldığında kesme hatası oluşmaz; üçüncü türevde kesilirse kesme hatası oluşur.
- Doğrusal (lineer) ve doğrusal olmayan denklemler
  - $y=ax+b$ biçimindeki fonksiyonlar doğrusaldır. $ax^2+bx+c$, $e^x$, $\sin x$ ve bunların toplamları, çarpımları doğrusal değildir.
  - Bir fonksiyonu $f(x)=0$ biçiminde yazınca eşitlik elde edilir; bu eşitliğin çözümü fonksiyonun köklerini bulmaktır.
  - Sayısal analiz, analitik çözümü olmayan üç alanda kullanılır: diferansiyel denklemler, belirli integral ve doğrusal olmayan bir, iki, ... bilinmeyenli denklemler (ekrandan, 00:15:00).
- Analitik çözüm ile sayısal çözüm
  - $4x-16=0$ doğrusal bir bilinmeyenli denklemdir: $4x=16$, $x=4$ (ekrandan, 00:30:00).
  - $x^2-4x=0$ doğrusal değildir ama analitik çözülür: $x(x-4)=0$, $x=0$ ya da $x=4$. Genel ikinci derece denklemde $\Delta=b^2-4ac$ ve $x_{1,2}=\frac{-b\pm\sqrt{\Delta}}{2a}$ kullanılır (ekrandan, 00:35:00).
  - $x^4-5x^3+7x+1=0$, $x^2+\sin x+e^{3x}=0$, $x^3+e^x\tan x+1/x=0$ ve iki bilinmeyenli $x+\sin y=0$ gibi denklemlerde analitik yol tıkanır (ekrandan, 00:40:00).
  - Analitik yöntemler tam sonuç verir; sayısal analiz belli bir hatayla yaklaşık sonuç verir.
- İteratif arama ve yakınsama
  - Sayısal yöntemler değişkene bir başlangıç değeri verip aramayı yineleyerek ilerler. $t+1$. iterasyonun sonucu $t$. iterasyondan daha iyi olmalı, yani hata azalmalıdır.
  - Hata–iterasyon grafiğinde başta parametreler oturmadığı için dalgalanma olur, sonra hata azalarak sıfıra yaklaşır; belli bir $\varepsilon$ değerinde arama kesilir. Buna yakınsama (convergence) denir.
- Sıfır geçişi (zero crossing) teoremi
  - $f(x)$, $[a,b]$ aralığında sürekli ve $f(a)$ ile $f(b)$ ters işaretliyse $(a,b)$ aralığında en az bir gerçek kök vardır (ekrandan, 00:45:00).
  - $f(a)$ ve $f(b)$ ters işaretli olsa bile fonksiyon aralıkta sürekli değilse kök bulunmayabilir. İşaret değişimi yoksa aralık ne kadar daraltılsa da kök yakalanamaz.
- Yöntemlerin sınıflandırılması (ekrandan, 00:50:00)
  - Kapalı yöntemler (bracketing methods): Grafik Yöntemi, Aralık Yarılama (Bisection), Regula-Falsi (False Position / Yanlış Nokta / Lineer İnterpolasyon). Kök alt ve üst sınırla belirlenen bir aralıktadır; iterasyonla gerçek değere yaklaşıldığı için bunlara yakınsak yöntemler de denir.
  - Açık yöntemler: Newton-Raphson, Basit İterasyon, Secant (Kiriş). Tek başlangıç değeri ya da kökü kıskaca almayan iki başlangıç değeri kullanırlar; bazen ıraksarlar, yakınsadıklarında kapalı yöntemlerden hızlıdırlar.
  - Yöntem seçerken köklerin gerçek ya da sanal olması, kök için yaklaşık değer bilinip bilinmemesi ve tek denklem mi denklem takımı mı çözüldüğü dikkate alınır.
- Ortalama değer teoremi
  - $[a,b]$ aralığında sürekli (ve türevlenebilir) bir fonksiyon için $f'(c)=\frac{f(b)-f(a)}{b-a}$ olacak şekilde aralıkta en az bir $c$ vardır; kirişin eğimi bir noktadaki teğetin eğimine eşittir (ekrandan, 01:05:00).
- Ara değer teoremi
  - $[a,b]$ aralığında sürekli bir fonksiyon $f(a)$ ile $f(b)$ arasındaki her değeri aralıktaki bir $c$ noktasında alır. Aranan değer sıfır alınınca kök aramanın temeli olur: $f(a)\cdot f(b)<0$ ise $a$ ile $b$ arasında $f(x)=0$ yapan en az bir $x$ vardır.
- Süreklilik ve süreksizlik (ekrandan, 01:20:00)
  - Bir noktada süreklilik: $\lim_{x\to a^+}f(x)=\lim_{x\to a^-}f(x)=f(a)$. Limitin varlığı gerekli şarttır ama yeterli değildir.
  - Süreksizlik tanımsızlıklarda (ör. $\frac{2x-1}{x-3}$ için $x=3$) ve parçalı fonksiyonların parçalanma noktasında görülür.
- Grafik yöntemi
  - $x_0$ başlangıç noktasından $\Delta x$ adımlarla ilerlenir; $f(x_0)\cdot f(x_0+\Delta x)<0$ olunca bu aralıkta kök olabilir, $\Delta x$ yarıya indirilir ve arama işaret değişiminin başladığı noktadan sürdürülür (ekrandan, 01:25:00).
  - Durma koşulu olarak $\Delta x\le\varepsilon$, iterasyon sayısı ya da $f(x)$'in sıfıra yakınlığı kullanılabilir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Sıfır geçişi kavramı
  - Hemen bütün kök bulma yöntemleri bu teoremden türetilir; bilgisayar mühendisinin "ters işaretli" ifadesinin ötesinde zero crossing kavramını bilmesi gerektiği vurgulandı.
  - İki koşul birlikte gerekir: aralıkta süreklilik ve işaret değişimi.
- Sürekliliğin önemi
  - Verilen aralıkta tanımsızlık, süreksizlik ya da parçalı fonksiyon olmamalıdır; sıfır geçişi yalnız sürekli durumda kabul edilir. Her noktada süreklilik, türev alınabilmenin de ön şartıdır ve gradient descent gibi arama yöntemleri buna dayanır.
- $\Delta x$ bir fonksiyon değil, sabit bir sayıdır
  - İşaret değişimi olmadığı sürece aynı $\Delta x$ ile ilerlenir; işaret değişimi görülünce $\Delta x$ güncellenir (yarıya iner). Bu, ikili aramaya (binary search) benzer.
- Yöntemlerin kodlanması
  - Grafik yöntemi iç içe döngüdür: içte işaret değişimi olana kadar dönen bir `while`, dışta durma koşuluna kadar süren iterasyon döngüsü. Yöntemlerin C ile kendi başına kodlanması önerildi.
- Sabit iterasyon sayısı yerine hata ölçütü
  - Yalnız iterasyon sayısıyla durmak doğru sonuca ulaşmayı garanti etmez; $\Delta x$'in ya da hatanın belli bir $\varepsilon$ altına düşmesi daha hassas bir ölçüttür.

## Kısa Tekrar Notları

- Kök bulmak, $f(x)=0$ eşitliğini çözmektir.
- Analitik yöntem tam sonuç verir; sayısal yöntem belli bir hatayla yaklaşık sonuç verir.
- Sıfır geçişi teoremi: $[a,b]$'de sürekli ve $f(a)f(b)<0$ ise $(a,b)$'de en az bir gerçek kök vardır.
- Kapalı yöntemler: Grafik, Bisection, Regula-Falsi. Açık yöntemler: Newton-Raphson, Basit İterasyon, Secant.
- Ortalama değer teoremi: $f'(c)=\frac{f(b)-f(a)}{b-a}$.
  - $f(x)=x^2+5$, $[1,5]$: ortalama değer $6$, $2c=6$, $c=3$.
  - $f(x)=x^3+2x-5$, $[-1,1]$: ortalama değer $3$, $3c^2+2=3$, $c=\pm 1/\sqrt{3}$.
- $x^3-5x+1=0$ için $f(1)=-3<0$, $f(3)=13>0$; $[1,3]$'te en az bir kök vardır.
- Grafik yöntemi: $x_0$'dan $\Delta x$ adımlarla ilerle, işaret değişince $\Delta x\leftarrow\Delta x/2$, $\Delta x\le\varepsilon$ olunca dur.
- $f(x)=x^2-6x+5$, $x_0=1.5$, $\Delta x=0.75$ örneğinde altı iterasyonda kök yaklaşık $5.0$ bulunur.
- Durma ölçütleri: kullanıcının verdiği iterasyon sayısı, $\Delta x>\varepsilon_1$ olduğu sürece dönmek, $|0-f(x)|$ hatasının bir $\varepsilon$ altına düşmesi.

## Detaylı Açıklamalar

- **Taylor açılımında kesme hatası.** Taylor serisinin mantığı, bir fonksiyonu türevleriyle kurulan terimlerin toplamı olarak yazmaktır. Sonsuz kez türevlenebilen $e^x$ gibi bir fonksiyon için terim sayısı arttıkça açılım fonksiyonun kendisine yaklaşır. Bilgisayarda sonsuz terim alınamaz, bu yüzden bir yerde kesilir ve kesme hatası oluşur. Dördüncü dereceden bir polinomda beşinci ve sonraki türevler sıfırdır. Derste $x=0$'dan başlayıp $h=1$ adımıyla $f(1)$ değeri dördüncü dereceye kadar hesaplandı. Başlangıçta $f(0)=1.2$, $f'(0)=-0.25$ idi ve bütün terimler toplanınca gerçek değer olan $0.2$ elde edildi. Dört terim alındığı için kesme hatası çıkmadı; üçüncü derecede kesilseydi hata olacaktı. <!-- BELİRSİZ: Örnekteki polinom karede görünmüyor; altyazıdaki değerler ($f(0)=1.2$, $f(1)=0.2$, $f'(0)=-0.25$) büyük olasılıkla $f(x)=-0.1x^4-0.15x^3-0.5x^2-0.25x+1.2$ fonksiyonuna aittir. -->

- **Doğrusal olmayan denklemler nerede karşımıza çıkar?** Mühendislikte bir sistemi (bir yerin sıcaklık kontrolü, bir robotun kontrolü gibi) tasarlamak için önce sistemin modeli kurulur. Model çoğu zaman bir diferansiyel denklem ya da başka bir doğrusal olmayan denklemdir. $y''+ay'+y=0$ gibi katsayıları sabit ve terimleri birinci dereceden olan diferansiyel denklemler doğrusaldır; terimlerin kuvvetleri ya da çarpımları girince doğrusallık bozulur. Belirli integral de çok terimli, karmaşık bir integrand için analitik olarak hesaplanamaz hâle gelir. Bir ve iki bilinmeyenli doğrusal olmayan denklemler ise bu dersin konusudur. İki bilinmeyenli doğrusal bir sistemin çözülebilmesi için en az iki denklem gerekir ve katsayı oranları ($a_1/a_2$, $b_1/b_2$, $c_1/c_2$) birbirinden farklı olmalıdır.

- **Analitik çözümün sınırı.** $4x-16=0$ gibi doğrusal bir denklemin çözümü, sabit terimi karşıya atıp katsayıya bölmekten ibarettir; programlamada bu, fonksiyonun tersini almak gibi kodlanmalıdır. İkinci derece denklemlerde diskriminant formülü vardır. Dördüncü dereceden $x^4-5x^3+7x+1=0$ için sabit terimin çarpanlarını ($\pm1$) deneyerek bir kök bulunabilir: $x=-1$ yazınca $1+5-7+1=0$ olur, yani $x=-1$ bir köktür. Kalan üçüncü derece çarpan için yine uğraşmak gerekir ve karmaşık kök olup olmadığı ayrı bir sorundur. $x^2+\sin x+e^{3x}=0$ gibi üstel ve trigonometrik terimlerin karıştığı denklemlerde bu yol da tıkanır. Bu noktada sayısal yöntemler devreye girer.

- **Yakınsama ve hata grafiği.** İteratif yöntemlerde her adımda hata ölçülür. Başta parametreler kaba ayarlanır (ör. $x$'e önce 5, sonra 1, sonra 3 vermek gibi), bu yüzden hata dalgalanır. Sonra ince ayara geçilir ve hata azalarak sıfıra yaklaşır. Hata belirlenen $\varepsilon$ değerinin altına düşünce arama durdurulur. Gradient descent örneğinde de minimum noktaya önce büyük adımlarla, sonra giderek küçülen adımlarla yaklaşılır; grafik yöntemindeki $\Delta x$'in küçültülmesi bu fikre benzer.

- **Sıfır geçişi ile kök arama.** Fonksiyon $a$ noktasından başlayarak adım adım ilerlerken bir noktada değeri pozitiften negatife (ya da tersine) geçerse, son iki nokta arasında bir kök vardır. Adımlar sıfır noktasını atlayabilir, ama işaret değişimi kökün yerini ele verir. Aralık daraltıldıkça köke yaklaşılır. Aralıkta birden fazla kök olabilir; algoritma ilerletilerek diğerleri de bulunabilir. Fonksiyon aralıkta sürekli değilse (ör. dikey asimptotu olan bir fonksiyon) işaret değişse bile kök olmayabilir.

- **Ortalama değer teoremi örnekleri.** $f(x)=x^2+5$ için $[1,5]$ aralığında ortalama değer $\frac{f(5)-f(1)}{5-1}=\frac{30-6}{4}=6$'dır. $f'(x)=2x$ olduğundan $2c=6$, $c=3$ bulunur ve $3\in[1,5]$'tir (ekrandan, 01:05:00). $f(x)=x^3+2x-5$ için $[-1,1]$ aralığında $\frac{f(1)-f(-1)}{1-(-1)}=\frac{-2-(-8)}{2}=3$ bulunur. $f'(x)=3x^2+2$ olduğundan $3c^2+2=3$, $c^2=1/3$, $c=\pm\frac{1}{\sqrt3}$ elde edilir; ikisi de $[-1,1]$ içindedir (ekrandan, 01:10:00).

- **Ara değer teoremi ile kök varlığı.** $x^3-5x+1=0$ denkleminin $[1,3]$ aralığında en az bir kökü olduğunu göstermek için önce fonksiyonun sürekli olduğu belirtilir: polinomdur, tanımsızlık yoktur, parçalı değildir, $(-\infty,+\infty)$'da süreklidir. Sonra $f(1)=1-5+1=-3<0$ ve $f(3)=27-15+1=13>0$ hesaplanır. $f(1)\cdot f(3)<0$ olduğundan aralıkta en az bir kök vardır (ekrandan, 01:15:00).

- **Süreklilik ve parçalı fonksiyonlar.** Kalemi kaldırmadan çizilebilen fonksiyon süreklidir. $f(x)=\frac{2x-1}{x-3}$ için $f(3)$ yoktur, $x=3$ kesin süreksiz noktadır. $f(x)=2x-1\;(x>5)$, $f(x)=x+1\;(x\le5)$ parçalı fonksiyonunda $\lim_{x\to5^+}f(x)=9$, $\lim_{x\to5^-}f(x)=6$, $f(5)=6$ olduğundan $x=5$'te süreksizlik vardır (ekrandan, 01:20:00). Parçalı bir fonksiyonda her parça ayrı ayrı sürekli olabilir ve her biri için ayrı sayısal analiz yapılabilir. $f(x)=2x-1$ ise her yerde süreklidir.

- **Grafik yöntemi algoritması.** (ekrandan, 01:25:00)
  - 1) $x_0=A$ alınır, $f(x_0)$'ın işareti bulunur.
  - 2) $f(x_0+\Delta x)$ hesaplanır. $f(x_0)\cdot f(x_0+\Delta x)<0$ ise $(x_0,\,x_0+\Delta x)$ aralığında kök olabilir; $\Delta x$ güncellenir ($\Delta x\leftarrow\Delta x/2$).
  - 3) İşaret değişimi yoksa $f(x_0+2\Delta x)$, $f(x_0+3\Delta x)$, ... ile devam edilir.
  - Durma koşulu sağlanana kadar bu süreç tekrarlanır.

- **Grafik yöntemi örneği: $f(x)=x^2-6x+5$, $x_0=1.5$, $\Delta x=0.75$.** Fonksiyon $(x-5)(x-1)$ olarak yazılabilir, gerçek kökleri $1$ ve $5$'tir. Değerler ekrandan alınıp python ile doğrulandı (ekrandan, 01:35:00 ve 01:45:00).
  - 1. iterasyon ($\Delta x=0.75$): $f(1.5)=-1.75$, $f(2.25)=-3.43$, $f(3)=-4$, $f(3.75)=-3.43$, $f(4.5)=-1.75$, $f(5.25)=+1.0625$. İşaret $4.5$ ile $5.25$ arasında değişti.
  - 2. iterasyon ($\Delta x=0.375$): $f(4.5)=-1.75$, $f(4.875)=-0.4844$, $f(5.25)=+1.0625$. Kök $[4.875,\,5.25]$'te.
  - 3. iterasyon ($\Delta x=0.1875$): $f(4.875)=-0.4844$, $f(5.0625)=0.2539$.
  - 4. iterasyon ($\Delta x\approx0.094$): $f(4.875)=-0.4844$, $f(4.969)=-0.1230$, $f(5.063)=0.2559$.
  - 5. iterasyon ($\Delta x=0.047$): $f(4.969)=-0.1230$, $f(5.016)=0.064$.
  - 6. iterasyon ($\Delta x=0.0235$): $f(4.969)=-0.1230$, $f(4.9925)=-0.0299$, $f(5.016)=0.0640$.
  - $\varepsilon=0.0236$ alınırsa $\Delta x=0.0235$ bu değerin altına düştüğü için altıncı iterasyonda durulur ve kök yaklaşık $5.0$ bulunur (ekrandan, 01:50:00 ve 01:55:00). Diğer kök ($x=1$) için geriye doğru aramak ya da farklı bir $x_0$ ve $\Delta x$ seçmek gerekir.

- **Durma ölçütleri.** Derste üç ölçüt önerildi: (1) kullanıcının verdiği iterasyon sayısı (ör. $n=10$); sonuca ulaşmayı garanti etmez. (2) $\Delta x>\varepsilon_1$ olduğu sürece aramayı sürdürmek. (3) Hedef çıktı sıfır olduğu için $|0-f(x)|$ farkını hata olarak almak ve bu hatanın bir $\varepsilon$ değerinin altına düşmesini beklemek; sıfıra bölünemediği için bağıl hata yüzdesi yerine küçük bir eşik değeri kullanılır. İterasyon sayısı bir sayaçla tutulup kaç adımda sonuca ulaşıldığı da raporlanabilir. Sonuç, soruda istenen anlamlı basamak ya da ondalık basamak sayısına göre yuvarlanır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
