# Ders 1 Genişletilmiş Notu: Sistem Özellikleri ve Dürtü Yanıtı ile Konvolüsyona Giriş

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Temel İşaretlerin Hatırlatılması
- 2. Sistem Kavramı ve Blok Diyagramları
- 3. Temel Sistemler
- 4. Sistemlerin Birbirine Bağlanması ve Geri Besleme
- 5. Doğrusallık
- 6. Bellek ve Nedensellik
- 7. Zamanla Değişmezlik
- 8. Kararlılık (BIBO)
- 9. Bir Kontrol Örneği ve Tersinirlik
- 10. Diferansiyel ve Fark Denklemleriyle Tanımlanan Sistemler
- 11. Dürtü Yanıtı
- 12. Konvolüsyon İntegrali ve Özellikleri
- Örnek Sorular
- Dersin Toparlaması

## 1. Temel İşaretlerin Hatırlatılması

Ders, bir önceki bölümde görülen temel işaretlerin hatırlatılmasıyla başladı. Önceki bölümde işaretler üzerindeki temel işlemler (genlikte ölçekleme, zamanda öteleme, zamanda ters çevirme) ve temel işaret türleri anlatılmıştı. Bu bölümde artık sistemler ele alınacak.

Birim basamak işareti ayrık zamanda $u[n]$, sürekli zamanda $u(t)$ ile gösterilir (ekrandan, 00:10:00):

$$
u(t),\,u[n] = \begin{cases} 1, & t,n \ge 0 \\ 0, & t,n < 0 \end{cases}
$$

Bir öğrencinin cevabında da geçtiği gibi, $u$ ile çarpılan bir işaret $t<0$ için sıfırlanır, $t\ge 0$ için olduğu gibi kalır. Bu yüzden parçalı tanımlı bir işaret, birim basamak yardımıyla tek bir ifadeyle yazılabilir.

Birim dürtü (Dirac delta) $\delta(t)$, $\delta[n]$ ise yalnız sıfır anında sıfırdan farklıdır. Sürekli zamandaki ideal dürtü, aslında çok küçük bir $\varepsilon$ aralığında tanımlı bir darbenin limiti olarak düşünülür. Bu $\varepsilon$ her seferinde yazılmaz. Dürtü, bir sisteme anlık olarak bir enerji verip sistemin o ana verdiği tepkiyi görmeyi sağlar. Nasıl davrandığını bilmediğimiz bir sisteme zamanda ötelenmiş çok sayıda dürtü uygularsak sistemin davranışını görebiliriz. Hoca bunu "sistemin röntgenini çekmek" diye benzetti. Bu davranışa sistem fonksiyonu denir. Ayrık zamanda $h[n]$, sürekli zamanda $h(t)$ ile gösterilir.

## 2. Sistem Kavramı ve Blok Diyagramları

Sistem en basit tanımıyla bir giriş işaretini bir çıkış işaretine dönüştüren yapıdır. Yani bir eşleme (map) işlemi yapar. Bu bir bilgisayar programı da olabilir, analog bir devre de. Sistem kavramı sosyal bilimlerden fen bilimlerine kadar hemen her alanda karşımıza çıkar. Bu derste anlaşılacak olan, bir giriş işaretini bir çıkış işaretine dönüştüren yapıdır.

Ders kapsamında tek girişli ve tek çıkışlı sistemler konuşulur. Bağımsız değişken tektir ($t$ ya da $n$). $x(t)$ girer, $y(t)$ çıkar. İşaret iki değişkene, örneğin $x(t,\alpha)$'ya bağlı olsaydı başka konular konuşulurdu.

Gösterimde $y=S_x$ biçimi kullanılır. Buradaki $x$ bir alt indistir, çarpma değildir. $x$'e bağlı bir $S$ sistemi ve onun çıkışı $y$ anlamına gelir. Sistemler çoğunlukla blok diyagramlarıyla gösterilir. Oklu çizgiler işaretleri, kutular sistemin kendisini gösterir. Okun yönü neyin giriş, neyin çıkış olduğunu söyler.

### 2.1 Grafiksel programlama

Hoca blok diyagramlarının aslında bir programlama mantığı olduğunu söyledi. Şimdiye kadar programlar kodla yazıldı. Grafiksel programlamada ise bloklar bir araya getirilerek program yazılır. Arka planda yine kod çalışır ve sonunda makine koduna dönüşür. MATLAB'in Simulink'i ve LabVIEW bu tür araçlardır. Haberleşme, kontrol ve makine mühendisliğinde çok kullanılırlar. Buradaki amaç kod yazmak değil, simülasyon yapmaktır. Sistemin girdileri ve çıktıları teorik olarak bilinir, sonuç doğru mu diye bakılır.

Hoca ekranda Simulink ile kurulmuş, sürükle-bırak bloklardan oluşan modeller gösterdi (ekrandan, 00:15:00). Örneklerden biri bir PID denetleyicisiydi. Oransal, integral ve türev olmak üzere üç temel parametre vardır. Bunların kendi optimizasyonu ve kodu vardır, ama bu aracı kullanan kişinin amacı o kodu yazmak değildir.

## 3. Temel Sistemler

### 3.1 Ölçekleme sistemi

Ölçekleme sistemi $y(t)=a\,x(t)$ genlik üzerinde bir ölçekleme yapar. Burada $x$ bir vektör olduğu için $y$ de bir vektördür. Bir öğrenci çıkışın matris olup olamayacağını sordu.

**Soru:** Çıkış bir matris olabilir mi? **Cevap:** Bir boyutlu bir girdiden iki boyutlu bir çıktı üreten sistemler düşünülebilir. Ama bu derste giriş de çıkış da tek boyutlu bir vektör olacaktır, hem sürekli hem ayrık zamanda.

$a$ katsayısına kazanç ya da ölçekleme faktörü denir:

- $|a|>1$ ise sistem kuvvetlendiricidir (amplifier).
- $|a|<1$ ise sistem sönümlendiricidir (attenuator). Örneğin genliği 10 olan bir işaret $0.2\,x(t)$ ile 2'ye düşer.
- $a<0$ ise sistemin tersleyici etkisi vardır.

Kazanç her zaman pozitif düşünülmemelidir. Simülasyon yazılımlarında ölçekleme bloğu farklı sembollerle (daire ya da üçgen) gösterilebilir. Sembolün biçimi $a$'nın işaretiyle ilgili değildir.

### 3.2 Türev ve integral alıcılar

Türev alıcı $y(t)=x'(t)$, işaretin zaman içindeki değişimini gösterir (ekrandan, 00:20:00). Hoca bir hata örneği verdi. $t=0$ anında hata 0.5 birim, $t=0.01$ anında 0.6 birimse aradaki fark pozitiftir. Bu, hatanın arttığını gösterir.

İntegral alıcı:

$$
y(t)=\int_a^t x(\tau)\,d\tau \qquad (a \text{ çoğunlukla } 0 \text{ ya da } -\infty)
$$

İntegral, işaretin şu ana kadarki alanını hesaplar. Hoca bunu şu ana kadar oluşan birikimi bir bütün olarak değerlendirmeye benzetti. Örneğin dokuz tane 1 değerinden oluşan ayrık bir işaretin "integrali" (toplamı) 9'dur. Üst sınırda $t$ bulunduğu için karışıklık olmasın diye integral değişkeni olarak $\tau$ kullanılır.

### 3.3 Zamanda öteleme ve konvolüsyon sistemi

Zamanda öteleme sistemi $y(t)=x(t-t_0)$, önceki bölümde işaretlerde görülen ötelemeyi yapan bir sistemdir. $t_0>0$ ise gecikme sistemi, $t_0<0$ ise öne alma (öngörü) sistemi diye adlandırılır.

Konvolüsyon sistemi (ekrandan, 00:25:00):

$$
y(t)=\int x(t-\tau)\,h(\tau)\,d\tau
$$

Burada $h$ verilmiş bir fonksiyondur. Hoca sezgi için şu örneği verdi. Sistem "$2x$" olsun. Girişe tek bir sayı (örneğin 3) verilirse çıkış bir çarpmayla bulunur. Girişe $[3,\,4,\,5,\,6]$ gibi bir vektör verilirse, bu vektör bir polinom gibi düşünülür: $6+5x+4x^2+3x^3$. O zaman iş basit bir çarpma olmaktan çıkar ve polinom çarpmasına benzer. Bu işlem konvolüsyondur. Ayrıntısı sonraki derste anlatılacaktır.

Konvolüsyonun önemi şuradadır. Sistemin karakteristiği $h[n]$ ya da $h(t)$ biliniyorsa, herhangi bir $x[n]$ ya da $x(t)$ girişinin çıkışı $y[n]$, $y(t)$ konvolüsyonla bulunur. Bunun şartı sistemin doğrusal ve zamanla değişmez (LTI) olmasıdır.

### 3.4 Çok girişli sistemler

Birden fazla girişli sistemler de tasarlanabilir. Toplama sistemi iki işareti toplar, fark sistemi çıkarır. Örneğin $[1,2,3]$ ile $[4,5,6]$ işaretlerinin toplamı karşılıklı elemanların toplamıdır. Çarpma sistemi de eleman eleman (elementer) çarpma yapar ve sonuç yine bir işarettir.

### 3.5 Ayrık zamanlı bir sistem örneği

Ayrık zamanlı sistemlerin girişi de çıkışı da ayrık işaretlerdir. Gösterimde yalnız parantez değişir, $t$ yerine $n$ gelir. Örnek olarak faiz sonrası ay sonunda banka hesabındaki para miktarı verildi. Önceki ayın bakiyesi aylık faizle (yüzde 1 için $1.01$ katsayısıyla) çarpılır, üzerine o ay yatırılan ya da çekilen para eklenir.

<!-- BELİRSİZ: Slaytın karesi yok. Denklem büyük olasılıkla $y[n]=1.01\,y[n-1]+x[n]$ biçimindedir; hoca önce "0.1 ile çarpıyoruz" deyip sonra 1.01'e düzeltti. -->

## 4. Sistemlerin Birbirine Bağlanması ve Geri Besleme

Birbirine bağlı sistemler seri (kaskat) ya da paralel bağlanabilir.

- Seri bağlantı bileşke fonksiyon gibidir. $f \circ g$ için $f(g(x))$ yazıldığı gibi, iki sistem art arda gelince $y=F(G(x))$ olur.
- Paralel bağlantıda iki sistemin çıkışları toplanır.

### 4.1 Geri besleme

Bir sistemle amaca yönelik bir iş yapmak, örneğin bir kontrol sistemi kurmak için geri besleme gerekir. Geri besleme, çıkışın girişe yansıtılmasıdır (ekrandan, 00:30:00):

$$
y=F(x-Gy)
$$

Çıkış $y$, bir $G$ sisteminden geçirilip girişten çıkarılır. $F$'nin girişine artık $x$ değil, $x-Gy$ verilir. Bu yapı kontrol sistemlerinin vazgeçilmezidir.

Hoca geri beslemeyi hatanın türevine benzetti. $t$ anında yapılan hata ile $t+\varepsilon$ anında yapılan hata karşılaştırılır. Sonra öğrencilere öğrenen bir sistemin hata–zaman grafiğinin nasıl olması gerektiğini sordu. Cevap azalan bir grafikti. Hata önce biraz dalgalanır, sonra zamanla azalarak bir değere oturur (ekrandan, 00:30:00).

Yalnız türeve bakmanın bir eksiği vardır. Sistem yalnız iki ardışık anı karşılaştırır ve önceki hataların toplamından habersiz kalır. Geçmiş hataları da hesaba katmak için integral kullanılır. Girişe $x-y$ farkı verilip integrali alınır. Belli bir $\alpha$ anından $t$ anına kadarki hataların toplamı elde edilir. Bu ifadenin türevi alınırsa aynı sistem bir diferansiyel denklem olarak da yazılabilir.

<!-- BELİRSİZ: Bu slaytın karesi yok. Denklem büyük olasılıkla $y(t)=\int_\alpha^t \big(x(\tau)-y(\tau)\big)d\tau$ ve türev biçimi $y'(t)=x(t)-y(t)$'dir. -->

Hoca bunu günlük hayata bağladı. Türev, daha önce yapılan bir hatayı tekrar yapmamaktır. İntegral ise şimdiye kadarki tecrübelere bakarak karar vermektir. İkisi bir araya gelince sistem daha somut ve daha iyi öğrenen bir hale gelir. Dönemin ilk haftasındaki havuz örneği de hatırlatıldı. Havuz musluktan doldurulur ve bir sensör dolduğunu söyler. Havuz dolar dolmaz musluğu kapatmak yerine, belli bir seviyeden sonra akış hızını düşürmek gerekir. Böylece su taşmaz ve ziyan olmaz. Bu günlük hayatta uyguladığımız bir geri beslemedir.

## 5. Doğrusallık

Bundan sonra sistemlerin özelliklerine geçildi. İlk özellik doğrusallıktır (ekrandan, 00:35:00). Bir $F$ sistemi şu iki özelliği sağlıyorsa doğrusaldır:

1. **Homojenlik (çarpımsallık, ölçeklenebilirlik):** $x$ herhangi bir işaret, $a$ herhangi bir skaler ise $F(ax)=aF(x)$.
2. **Süperpozisyon (toplamsallık):** $x$ ve $\tilde{x}$ herhangi iki işaret ise $F(x+\tilde{x})=F(x)+F(\tilde{x})$.

Sözle ifade edersek, ölçeklemeyi sistemden önce ya da sonra yapmak aynı sonucu verir. Toplamayı sistemden önce ya da sonra yapmak da aynı sonucu verir.

> **Hocanın vurgusu:** Doğrusallık için iki şartın ikisi de sağlanmalıdır. Ayrık matematik diliyle aralarında VE bağlacı vardır, VEYA yoktur.

İki şart tek adımda da sınanabilir (ekrandan, 01:05:00):

$$
x(t)=a\,x_1(t)+b\,x_2(t) \;\Rightarrow\; y(t)=a\,y_1(t)+b\,y_2(t)
$$

Doğrusallık blok diyagramlarıyla da ifade edilir (ekrandan, 00:50:00). Girişi önce $a$ ile ölçekleyip $F$'den geçirmek ile önce $F$'den geçirip sonra $a$ ile ölçeklemek aynı çıkışı vermelidir. Aynı şekilde $x_1$ ile $x_2$'yi önce toplayıp $F$'den geçirmek ile ayrı ayrı $F$'den geçirip sonra toplamak aynı çıkışı vermelidir.

- **Doğrusal sistem örnekleri:** ölçekleme, türev alıcı, integral alıcı, kayan ortalama, zamanda öteleme, konvolüsyon, modülatör, örnekleyici.
- **Doğrusal olmayan sistem örnekleri:** işaret dedektörü, çarpıcı (bazen), karşılaştırıcı, nicemleyici, uyarlamalı filtre.

### 5.1 Örnek: $y(t)=2x(t)$

Bu örnek ekrandaki grafik tablete yazılarak çözüldü (ekrandan, 00:40:00).

1. Homojenlik. Girişe $x(t)$ verilince çıkış $2x(t)$ olur. Girişe $a\,x(t)$ verilirse çıkış $2a\,x(t)$ olur. İlk çıkışı $a$ ile çarparsak $a\cdot 2x(t)=2a\,x(t)$ buluruz. İkisi eşittir, şart sağlanır.
2. Süperpozisyon. $x_1(t)$ girişi $2x_1(t)$, $x_2(t)$ girişi $2x_2(t)$ çıkışını verir. $x_1(t)+x_2(t)$ girişi $2\big(x_1(t)+x_2(t)\big)$ çıkışını verir. Bu, $2x_1(t)+2x_2(t)$'ye eşittir.

İki şart da sağlandığı için sistem doğrusaldır. $x(t)$ yerine $x[n]$, $y(t)$ yerine $y[n]$ yazılırsa aynı sonuç ayrık zamanda da geçerlidir.

### 5.2 Örnek: $y(t)=x(t)+3$

Bu sistem girişin genlik değerlerine 3 ekleyip çıkışa yansıtır. Bir öğrenci doğrusal olmadığını söyledi. Hoca fonksiyon gibi düşünmemek gerektiğini hatırlattı. Fonksiyonda $x$ tek bir skaler değişken gibi görülür. Burada ise $t$ de, $x(t)$ de, $y(t)$ de birer vektördür ve kurallar uygulanmalıdır.

1. Homojenlik. Girişe $\alpha x(t)$ verilirse çıkış $\alpha x(t)+3$ olur. İlk çıkışı $\alpha$ ile çarparsak $\alpha\big(x(t)+3\big)=\alpha x(t)+3\alpha$ buluruz. İkisi eşit değildir.
2. Süperpozisyon. $x_1$ girişi $x_1+3$, $x_2$ girişi $x_2+3$ çıkışını verir. Toplam giriş $x_1+x_2+3$ çıkışını verir. Ayrı çıkışların toplamı ise $x_1+x_2+6$'dır. Eşitlik yoktur.

İki şart da sağlanmadığı için sistem doğrusal değildir.

Hoca burada önemli bir noktaya dikkat çekti. $y=2x+3$ fonksiyon olarak bir doğru denklemidir (ekrandan, 00:45:00). $x=0$ için $y=3$, $y=0$ için $x=-3/2$ olur. Doğru $(0,\,3)$ ve $(-3/2,\,0)$ noktalarından geçer. Ama bu bir **afin** fonksiyondur. İşaret ve sistem açısından doğrusal değildir.

Ardından tek adımlı test aynı sistemle ($y=2x(t)+3$) gösterildi. Girişe $\alpha x_1(t)+\beta x_2(t)$ verilirse çıkış şu olur:

$$
2\alpha x_1(t)+2\beta x_2(t)+3
$$

Ayrı ayrı uygulanan girişlerin çıkışları toplanırsa:

$$
\big(2\alpha x_1(t)+3\big)+\big(2\beta x_2(t)+3\big)=2\alpha x_1(t)+2\beta x_2(t)+6
$$

Sabit 3'ler eşitliği bozar. Tek adımlı test zor gelirse iki şart adım adım sınanabilir.

### 5.3 Örnek: Modülatör, $y(t)=x(t)\cos(2\pi f t)$

Modülatör işareti belli bir çarpanla çarpıp başka bir biçime sokar. Antenlerde ve veri aktarımında, modülasyon ve demodülasyonda kullanılır (ekrandan, 00:55:00). Hoca öğrencilere $\cos(2\pi f t)$'nin alabileceği değer aralığını sordu. Cevap $-1$ ile $1$ arasıydı. Birim çember hatırlatıldı. Açı arttıkça kosinüs $1$'den $-1$'e, oradan tekrar $1$'e döner, hiçbir zaman bu aralığın dışına çıkmaz. Dolayısıyla bu çarpan, $y(t)=\alpha\,x(t)$ sistemindeki gibi girişi ölçekleyen bir katsayıdır.

1. Homojenlik. $\alpha x(t)$ girişi $\alpha x(t)\cos(2\pi f t)$ çıkışını verir. $\alpha y(t)=\alpha\,x(t)\cos(2\pi f t)$ ile aynıdır.
2. Süperpozisyon. $\cos(2\pi f t)\big(x_1(t)+x_2(t)\big)=\cos(2\pi f t)\,x_1(t)+\cos(2\pi f t)\,x_2(t)$.

Sistem doğrusaldır.

> **Hocanın vurgusu:** Buradaki $t$'ye aldanmamak gerekir. $t$ giriş değildir, zamanı ifade eder (örneğin $t=0.8$ saniye). Doğrusallık sınanırken değiştirilen şey giriş $x(t)$'dir, $t$ değildir.

Aynı slaytta kare alan sistem $y(t)=x^2(t)$ da verildi. Bu sistem doğrusal değildir. Gösterilmesi ödev olarak bırakıldı (bkz. Örnek Sorular).

### 5.4 Örnek: $y(t)=t\,x(t)$

Aradan sonra slayttaki bu örnek çözüldü (ekrandan, 01:10:00).

1. Homojenlik. $y_1(t)=t\,x_1(t)$ olsun. Girişe $\alpha x_1(t)$ verilirse çıkış $y_2(t)=t\,x_1(t)\,\alpha$ olur. $\alpha\,y_1(t)=\alpha\,t\,x_1(t)$ ile eşittir.
2. Süperpozisyon. $y_1(t)=t\,x_1(t)$, $y_2(t)=t\,x_2(t)$ ve $y_3(t)=t\big(x_1(t)+x_2(t)\big)$ olsun. $y_1(t)+y_2(t)=t\,x_1(t)+t\,x_2(t)=y_3(t)$.

Sistem doğrusaldır.

**Soru:** Neden $t$ yerine bir şey koymuyoruz? **Cevap:** Çünkü $t$ girişimiz değildir. Giriş $x(t)$'dir.

Bu sistem $x(t)$ işaretini zamanla ölçekler. Zaman arttıkça ölçekleme katsayısı da artar. Hoca bunu sonsuza kadar kuvvetlendirme yapabilen bir kuvvetlendiriciye benzetti.

### 5.5 Doğrusallık neden önemli?

Doğrusal davranan sistemler bir şekilde, doğrusal olmayanlar başka bir şekilde incelenir. Hoca sayısal analizdeki doğrusal denklem takımlarını hatırlattı. Doğrusal sistemlerde tam çözüm bulunabilirken doğrusal olmayanlarda çoğunlukla yaklaşık çözümle yetinilir. İleride doğrusal sistemler zamanla değişmez sistemlerle bir araya getirilip konvolüsyon tanımlanacaktır.

## 6. Bellek ve Nedensellik

Slayttaki tanımlar şöyledir (ekrandan, 01:15:00):

- **Belleksiz sistem:** çıkış yalnız o anki girişe bağlıdır. Örnekler: ideal kuvvetlendirici, mekanik bir sistemde ideal dişli, aktarma ya da kaldıraç.
- **Bellekli sistem:** çıkış girişin geçmiş ya da gelecek değerlerine bağlıdır. Örnekler: kondansatör ve bobin gibi enerji depolayan devre elemanları, mekanik sistemlerde yaylar ya da hareketli kütleler.
- **Nedensel sistem:** çıkış girişin yalnız geçmiş ya da o anki değerlerine bağlıdır. Örnek: her gerçek fiziksel devre ya da mekanik sistem.

Belleksiz bir sistemde $y(t)$ yalnız $x(t)$'ye bağlıdır. İçinde $x(t+1)$ ya da $x(t-1)$ olmaz. $y(t)=x(t-1)+x(t)$ yazılırsa $t-1$ anındaki girişin de bir yerde saklanması gerekir, yani bellek gerekir. Bellekli sistem örnekleri olarak ekrana $y(t)=x(t+1)$ ve $y(t)=x(t-1)+3x(t+1)$ yazıldı (ekrandan, 01:15:00).

### 6.1 Gelecekteki girişi kullanmak mümkün mü?

Hoca $y(t)=x(t+1)$ gibi bir sistemin gerçeklenip gerçeklenemeyeceğini sordu.

**Soru:** Girişin $t+1$ anındaki değerini çıkışta $t$ anında kullanmak mümkün mü? **Cevap:** Bir öğrenci, değerler bellekte saklanırsa biraz gecikmeyle olabileceğini söyledi. Hoca burada geçmişten değil, gelecekten bahsedildiğini hatırlattı. Böyle bir sistem matematiksel olarak yazılabilir, ama gerçeklenemez, çünkü $t+1$ anı henüz gelmemiştir. Hoca bunu şakayla açıkladı: Böyle bir sistem olsaydı borsadan şans oyunlarına kadar geleceği bilmek mümkün olurdu. Üç saat sonraki sıcaklığa ya da üç dakika sonraki altın fiyatına göre bugünden çıktı üretmek mümkün değildir.

Uygulamada mümkün olan, geçmiş değerleri kullanmaktır (ekrandan, 01:20:00):

$$
y(t)=x(t-2)+x(t-1)
$$

Bu sistem bellekli ve gerçeklenebilirdir. Geçmiş değerler bellekte tutulur ve toplanır. Hoca yankıyı örnek verdi. $t$ anında bağırırsınız, yankıyı daha sonra duyarsınız. Yankı sistemi $y(t)=x(t-\alpha)$ gibi girişin önceki bir değerine bağlıdır.

> **Hocanın vurgusu:** Belleklilik çıkışın **girişe** nasıl bağlı olduğuyla ilgilidir. Sık yapılan bir hata, $y(t)=2y(t-1)$ gibi bir ifadeyi girişin geçmiş değerine bağlı sanmaktır. Bu ifadede giriş yoktur. Belleklilik sınanırken bakılacak yer $x$'tir.

Tahmin yapan bir sistem de geçmiş verilerden yola çıkar. Hoca $y(t)=3y(t-2)+x(t-3)$ örneğini yazdı. Geleceğin verisi giriş olarak alınamaz, ama geçmiş verilerle tahmin yapılabilir.

> **Ders sonrası not:** Hoca kondansatör için internetten bir denklem gösterip bunun yalnız $t$ anına bağlı olduğunu, dolayısıyla belleksiz olduğunu söyledi. Hemen ardından slaytta kondansatörün bellekli bir eleman olarak verildiğine değindi. Kondansatör gerilimi $v(t)=\frac{1}{C}\int_{-\infty}^{t} i(\tau)\,d\tau$ geçmişteki bütün akımlara bağlıdır. Bu yüzden doğrusu, kondansatörün (ve bobinin) bellekli olmasıdır.

Özetle, verilen eşitlikte çıkış yalnız $x(t)$'ye bağlıysa sistem belleksizdir. $x$'in yanında $t-1$, $t+1$ gibi kaymalar varsa sistem belleklidir.

### 6.2 Nedensel sistemler

Hoca "causal" kelimesini İngilizcedeki "because" (çünkü) ile ilişkilendirdi. "X olduğu için Y oldu" cümlesinde neden önce gelir, sonuç sonra. Çıkış girişin yalnız mevcut ve geçmiş değerlerine bağlıysa sistem nedenseldir. Örnek: $y(t)=x(t)+x(t-1)$. Girişte $t+1$ gibi bir terim varsa sistem nedensel değildir. Bir şeyin nedeni ondan önce olmalıdır.

> **Ders sonrası not:** Hoca "her nedensel sistem bellekli, her bellekli sistem nedensel değil" anlamında bir cümle kurdu. Doğrusu: her bellekli sistem nedensel değildir (örneğin $x(t+1)$ içeren sistem), ama nedensel bir sistem belleksiz de olabilir. Örneğin $y(t)=6x(t)$ hem belleksiz hem nedenseldir. Her belleksiz sistem nedenseldir.

Slayttaki örnekler (ekrandan, 01:25:00):

| Sistem | Nedensel mi? | Açıklama |
| :--- | :---: | :--- |
| $y(t)=2x(t)+5x(t-3)-x(t+2)$ | Hayır | $x(t+2)$ terimi girişin gelecekteki değeridir. |
| $y[n]=3x[n]-x[n-7]$ | Evet | O anki ve 7 adım önceki örneğe bakar. |
| $y(t)=6x(t)$ | Evet | Yalnız o anki girişe bağlıdır (belleksiz). |
| $y(t)=2x(t-4)\cos(t+5)$ | Evet | Girişin 4 birim önceki değerine bakar. $\cos(t+5)$ giriş değil, $x$'in önündeki zamana bağlı bir katsayıdır. |

## 7. Zamanla Değişmezlik

Bir sisteme $x(t)$ uygulandığında çıkış $y(t)$ olsun. Giriş $t_0$ kadar geciktirildiğinde, yani $x(t-t_0)$ uygulandığında çıkış $y(t-t_0)$ oluyorsa sistem zamanla değişmezdir (time invariant). Gecikme parametresine $\tau$ ya da $t_0$ denir.

Algoritma şöyledir:

1. Girişe $x_1(t)$ uygula, $y_1(t)$ çıkışını bul.
2. Girişi geciktir: $x_2(t)=x_1(t-t_0)$ uygula ve $y_2(t)$ çıkışını bul.
3. Birinci çıkışı geciktir: $y_1(t-t_0)$. Bu, $y_2(t)$'ye eşit mi?

Doğrusallık sınanırken $x$ üzerinde değişiklik yapılıyordu. Burada ise $x$'in kendisine dokunulmaz, zamanda $t_0$ kadarlık bir kaydırma yapılır.

> **Hocanın vurgusu:** Gecikme yalnız **girişe** uygulanır. Sistemin denklemindeki $n$ ya da $t$ değiştirilmez, çünkü sisteme müdahale edilemez.

### 7.1 Örnek: $y[n]=n\,x[n]$

Slayttaki örnek (ekrandan, 01:30:00):

1. Girişe $x_1$ uygulandığında çıkış $y_1[n]=n\,x_1[n]$ olur.
2. Giriş $n_0$ kadar geciktirilirse: $x_2[n]=x_1[n-n_0] \rightarrow y_2[n]=n\,x_1[n-n_0]$. Burada başta çarpan $n$ olduğu gibi kalır.
3. Çıkış aynı miktar geciktirilirse: $y_1[n-n_0]=(n-n_0)\,x_1[n-n_0]$.

$$
y_1[n-n_0]=(n-n_0)\,x_1[n-n_0] \neq n\,x_1[n-n_0]=y_2[n]
$$

Sonuçlar uyuşmadığı için sistem **zamanla değişir** (time variant).

Sezgisel açıklama da verildi. Sistem $n=0$ anındaki örneği 0 ile, $n=1$'deki örneği 1 ile, $n=2$'deki örneği 2 ile çarpar. Giriş örneğin bir birim basamaksa çıkış bir rampaya dönüşür. Sistem işareti zamana bağlı olarak değiştirir. Eşitlik sağlansaydı sistem zamanla değişmez olacaktı.

## 8. Kararlılık (BIBO)

Hoca kararlılığı (stability) yazılımlardaki "stable sürüm" kavramına benzetti. Oturmuş, güvenilir çalışan sürüm gibi. Anahtar ifade **sınırlı giriş, sınırlı çıkış**tır (bounded input, bounded output: BIBO). Sınırlı bir girişe karşılık sınırlı bir çıkış elde ediliyorsa sistem kararlıdır.

Giriş sınırlı olsun:

$$
|x(t)| \le M < \infty
$$

Girişe sonsuz değer vermek zaten pek mümkün değildir. Sonsuz giriş verilirse çıkışın da sonsuz olması çok olasıdır. Önemli olan, giriş sonluyken çıkışın da sonlu kalmasıdır.

- $y(t)=e^{x(t)}$: Giriş $M$ ile sınırlıysa çıkış $e^{M}$ ile sınırlıdır. Çıkış hiçbir zaman sonsuza gitmez. Sistem BIBO kararlıdır.
- $y(t)=t\,x(t)$: Giriş sınırlı olsa da $t$ sonsuza giderken giriş büyütüle büyütüle sonsuza yaklaşabilir. Sistem kararlı değildir.

## 9. Bir Kontrol Örneği ve Tersinirlik

### 9.1 Hız sabitleyici (cruise control)

Bir arabanın hız kontrol sistemi incelendi (ekrandan, 01:35:00). İstenen bir referans hız $x$ vardır. Arabanın elde ettiği hız $y$ ise hız göstergesinden okunur. Hata $e=x-y$'dir. Hata bir $k$ kazancıyla çarpılıp gaz olarak arabaya ($H$) verilir:

$$
y=H\big(k(x-y)\big)
$$

Slayta göre $k$ çok büyükse ($H$'ye bağlı olarak) bu sistem kararsızlaşabilir. Pozitif hata gaz verir. Hız gecikmeyle değiştiği için hız hedefi aşar. Negatif hata gazı keser. Hız yine gecikmeyle değiştiği için bu kez hedefin altına iner. Bu döngü tekrar eder.

Sistemin özellikleri:

- **Nedensel:** Gelecekteki gazı şimdiden basmak mümkün değildir. Üç saniye sonranın gazı şimdi basılamaz.
- **Bellekli:** Çıkış geriye yansıtılıyor, geçmiş değerler kullanılıyor.
- Doğrusallığı ise $H$'nin denklemi yerine yazılarak ayrıca incelenir.

### 9.2 Tersinirlik

Bir sistemin çıkışından ters işlemle tekrar giriş elde edilebiliyorsa sistem tersinirdir (invertible). Sistemin tersi sistemle kaskat bağlanınca birim (identity) sistem elde edilir ve $x$'ten tekrar $x$ bulunur. Örnek: $y(t)=4x(t)$ sisteminin tersi $x(t)=\tfrac14 y(t)$'dir. Bu, ters fonksiyon gibi düşünülebilir.

Her sistemin tersi yoktur. Hoca modüler aritmetikten örnek verdi: 2'nin mod 26'da tersi yoktur. $2\cdot k \bmod 26$ değerleri sırayla hesaplanır: $2\cdot0=0$, $2\cdot1=2$, $2\cdot2=4$, $2\cdot3=6$, $2\cdot4=8$, ... Bu değerler hep çift sayılardır ve hiçbir zaman 1 olmaz. Bu yüzden şifreleme (kriptoloji) sistemlerinde tersi alınabilen yöntemler seçilmelidir. Aksi halde şifrelenen veri geri elde edilemez.

> **Ek bilgi (derste anlatılmadı):** Bir $a$ sayısının mod $m$'de tersi ancak $\gcd(a,m)=1$ ise vardır. $\gcd(2,26)=2$ olduğu için 2'nin tersi yoktur. Örneğin $\gcd(3,26)=1$ olduğundan 3'ün tersi vardır ($3\cdot 9=27\equiv 1$).

## 10. Diferansiyel ve Fark Denklemleriyle Tanımlanan Sistemler

Bazı sistemler doğrusal ya da doğrusal olmayan cebirsel denklemlerle ifade edilemez. Bunları diferansiyel denklemlerle ifade etmek gerekir. Hoca yaş problemlerini hatırlattı. Bu tür problemlerde önce bir denklem kurulur. Bu denklemler bir ya da iki bilinmeyenli, birinci ya da daha yüksek dereceden, polinom, köklü ya da üslü olabilir. Ama hiçbirinde türev yoktur. Diferansiyel denklemde ise aranan değişkenin türevi de denklemde bulunur. Girişin türevini almak kolaydır, çünkü giriş bilinir. Bilinmeyen çıkışın türevini içeren bir denklemi çözmek ise zordur.

### 10.1 LCCODE

Birçok sistem doğrusal sabit katsayılı adi diferansiyel denklemle (linear constant coefficient ordinary differential equation, LCCODE) tanımlanır (ekrandan, 01:40:00):

$$
a_n y^{(n)}(t)+\cdots+a_1 y'(t)+a_0 y(t)=b_m x^{(m)}(t)+\cdots+b_1 x'(t)+b_0 x(t)
$$

Başlangıç koşulları $y^{(n-1)}(0),\;\dots,\;y'(0),\;y(0)$ verilir. Bu koşullar, $x(t)$ verildiğinde $y(t)$'yi belirler.

- $n$ sistemin mertebesidir (order).
- $b_0,\dots,b_m$ ve $a_0,\dots,a_n$ sistemin katsayılarıdır. Katsayılar $t$'ye bağlı değilse sabit katsayılı (doğrusal katsayılı) denklem denir.

### 10.2 Örnekler

- Ölçekleme sisteminde türev yoktur, cebirsel bir denklemdir.
- İntegral alıcı: $y'(t)=x(t)$. $y$'yi bulmak için iki tarafın integrali alınır.
- Türev alıcı: $y(t)=x'(t)$.
- Geri beslemeli sistem: çıkış girişe yansıtıldığı için türevi alınan ifadenin içinde çıkışın kendisi de vardır. Bilinenler bir tarafa, bilinmeyenler diğer tarafa ayrılamaz. Bu yüzden iki tarafın integralini alarak çözülemez. Matematikçilerin farklı yöntemleri vardır. Bu derste daha basit yöntemler kullanılacaktır.
- RLC devresi: ikinci mertebeden türev içerir. RL ya da RC devresi birinci mertebedendir. Katsayıları sabit ama diferansiyel denklemle tanımlanan doğrusal bir sistemdir.
- Mekanik sistem (ekrandan, 01:45:00): Kütlesi $m$ olan araba gövdesi, $k$ katsayılı yaylar ve $b$ katsayılı amortisörler üzerinde durur. Giriş $x$ yolun yüksekliği, çıkış $y$ arabanın yüksekliğidir. Bu model süspansiyon sistemini ya da deprem sırasındaki bir binayı temsil edebilir. Newton yasalarından ikinci mertebeden bir LCCODE çıkar.

> **Ek bilgi (derste anlatılmadı):** Bu süspansiyon modelinin standart denklemi büyük olasılıkla $m\,y''(t)+b\,y'(t)+k\,y(t)=b\,x'(t)+k\,x(t)$ biçimindedir. Yay ve amortisör kuvvetleri, gövde ile yol arasındaki göreli yer değiştirmeye ve hıza bağlıdır.

### 10.3 Fark denklemleri

Diferansiyel denklem sürekli zamana aittir. Ayrık zamandaki karşılığı fark denklemidir (difference equation). Hoca "differential" ile "difference" kelimelerinin farklı olduğuna dikkat çekti. Bu denklemler ayrık matematikte özyinelemeli algoritmaların analizinde de kullanılacaktır.

Türevin tanımı şöyledir:

$$
f'(x)=\lim_{h\to 0}\frac{f(x+h)-f(x)}{h}
$$

Sürekli zamanda $h$ çok küçük seçilir. Ayrık zamanda ise $x$ en az birer birer artabilir, yani $h$ en az 1'dir. O zaman türev şu farka dönüşür:

$$
\frac{f[n+1]-f[n]}{1}=f[n+1]-f[n]
$$

Bu, önceki dönem görülen sayısal türevle aynı fikirdir. Türev bir çıkarma işlemine, yani bir fark denklemine dönüşmüştür.

Örnek olarak çıkışın gecikmiş halinin girişe yansıtıldığı bir sistem verildi. Burada çıkış, girişin bir önceki değeri ile çıkışın bir önceki değerinin bir katsayıyla çarpımından oluşur.

<!-- BELİRSİZ: Bu slaytın karesi yok. Altyazıda "x[n] - a·y[n]" ve ardından "bir önceki değerler" geçiyor; denklem büyük olasılıkla $y[n]=x[n-1]-a\,y[n-1]$ biçimindedir. -->

Fibonacci dizisi de bir fark denklemidir:

$$
y[n]=y[n-1]+y[n-2],\qquad y[0]=0,\; y[1]=1
$$

Buradan $y[2], y[3], y[4], \dots$ sırayla bulunur: 0, 1, 1, 2, 3, 5, 8, 13, ...

> **Ders sonrası not:** Hoca, girişin yalnız o anki değerini ve çıkışın geçmiş değerlerini içeren bir fark denklemini belleksiz saydı. Gerekçesi, girişin geçmiş ya da gelecek değerinin bulunmamasıydı. Oysa $y[n]=x[n]+a\,y[n-1]$ gibi bir sistemde $y[n-1]$ de $x[n-1]$'e, o da daha öncekilere bağlıdır. Yani çıkış girişin geçmiş değerlerine dolaylı olarak bağlıdır. Böyle özyinelemeli sistemler bellekli kabul edilir.

## 11. Dürtü Yanıtı

Sistemler bellekli/belleksiz, zamanla değişen/değişmeyen, doğrusal/doğrusal olmayan, nedensel/nedensel olmayan ve kararlı/kararsız diye sınıflandırıldı. Bu sınıflandırma sayesinde bazı sistemlerin karakteristiği daha kolay belirlenir ve bazı işlemler daha kolay yapılır.

Şimdiye kadar $\delta$ ve $u$ gibi basit işaretler konuşuldu. Ama genellikle daha karmaşık işaretlerin yanıtı merak edilir (ekrandan, 01:50:00). Örneğin $0$ ile $4$ arasında genliği 1 olan bir darbe bir $T\{\}$ sisteminden geçince yükselip alçalan yumuşak bir çıkış oluşur. Karmaşık bir girişin çıkışını bulmak için kullanılacak yöntem **birim dürtü yanıtı**dır (impulse response).

Sisteme $t_0$ anında bir dürtü uygulamak, aslında sistemden o anda bir örnek almak demektir. Dürtü $t_0$ kadar geciktirilirse yanıt da $t_0$ anında görülür. Dürtü yanıtı $h(t)$ ile gösterilir. Hoca $h$ için hem "transfer fonksiyonu" hem "dürtü yanıtı" dedi.

> **Ek bilgi (derste anlatılmadı):** Terim olarak dürtü yanıtı zaman düzlemindeki $h(t)$'dir. Transfer fonksiyonu ise onun Laplace dönüşümü $H(s)$'dir. Frekans yanıtı $H(\omega)$ da Fourier dönüşümüdür. Üçü aynı sistemi farklı düzlemlerde tanımlar.

### 11.1 Zamanla değişmezliğin kolaylığı

Sistem zamanla değişmezse, $\tau$ kadar geciktirilmiş bir dürtünün yanıtı yalnızca $\tau$ kadar kaydırılmış $h$'dir (ekrandan, 01:55:00):

$$
h_\tau(t)=h(t-\tau)
$$

Bu durumda her gecikme için ayrı bir $h_\tau$ ile uğraşmak gerekmez. $\delta(t)$ girişi $h(t)$'yi, $\delta(t-\tau)$ girişi ise aynı dalga biçimini $\tau$ kadar gecikmiş olarak, yani $h(t-\tau)$'yu verir. Hoca burada zamanla değişmezliğin güzelliğini vurguladı. Sistemin karakteristiği bu sayede çok daha rahat belirlenir.

### 11.2 Genişletilmiş doğrusallık

Doğrusallık homojenlik ile süperpozisyonun bir aradalığıdır. Bu, iki giriş yerine $n$ girişe genişletilebilir. $x_1, x_2, \dots, x_n$ girişleri $a_1,\dots,a_n$ katsayılarıyla ölçeklenip toplanarak sisteme verilirse, sistem doğrusal olduğu sürece toplam sembolü sistemin dışına çıkabilir. Sonuç, ayrı ayrı çıkışların aynı katsayılarla ağırlıklı toplamıdır. Toplamın yerine integral konulduğunda da aynı mantık geçerlidir.

## 12. Konvolüsyon İntegrali ve Özellikleri

### 12.1 Konvolüsyonun elde edilmesi

Birim dürtünün örnekleme özelliği kullanılarak herhangi bir $x(t)$ işareti sonsuz tane ötelenmiş dürtünün ağırlıklı integrali olarak yazılabilir:

$$
x(t)=\int_{-\infty}^{\infty}x(\tau)\,\delta(t-\tau)\,d\tau
$$

Bu işaret sisteme verilir. Doğrusallık nedeniyle integral ve $x(\tau)$ katsayıları sistemin dışına çıkar. Zamanla değişmezlik nedeniyle $\delta(t-\tau)$'nun yanıtı $h(t-\tau)$ olur. Sonuç (ekrandan, 02:00:00):

$$
y(t)=\int_{-\infty}^{\infty}x(\tau)\,h(t-\tau)\,d\tau
$$

Slayttaki grafiksel gösterim şöyledir (ekrandan, 02:00:00):

| Giriş | Çıkış |
| :--- | :--- |
| $\delta(t)$ | $h(t)$ |
| $\delta(t-\tau)$ | $h(t-\tau)$ |
| $\big(x(\tau)\,d\tau\big)\,\delta(t-\tau)$: $x(t)$'nin $\tau$ anındaki ince bir dilimi | $\big(x(\tau)\,d\tau\big)\,h(t-\tau)$: aynı biçimde, ölçeklenmiş ve $\tau$ kadar kaymış yanıt |
| $x(t)$: bütün dilimlerin toplamı | $y(t)$: bütün kaymış ve ölçeklenmiş yanıtların toplamı |

Hoca bunu şöyle özetledi. Sisteme eksi sonsuzdan artı sonsuza kadar, her biri bir öncekine göre kaydırılmış ve $x$'in o anki değeriyle ağırlıklandırılmış dürtüler uygulanır. Her dürtünün yanıtı bir çarpmadır: $x(\tau)$ sabit bir sayı ($\alpha$ gibi), $h$'nin o anki değeri de başka bir sayıdır ($\beta$ gibi). Bütün bu çarpımlar toplanınca sistemin çıkışı elde edilir.

> **Hocanın vurgusu:** Doğrusal ve zamanla değişmez bir sistemde girişin çıkışını bulmak için giriş ile dürtü yanıtının konvolüsyonu alınır. Bu kesinlikle bir çarpma değildir, çarpımların toplamıdır, yani bir integraldir. Dürtü yanıtı $h(t)$ bilinmeden $y(t)$ kesinlikle bulunamaz.

Konvolüsyon integralinde önce $t$'den $\tau$'ya bir değişken dönüşümü yapılır. Sonra $h$ ötelenir ve aynı zamanda zamanda ters çevrilir ($h(t-\tau)$'da $\tau$'nun önünde eksi işareti vardır). Hoca bunu önceki derste $x(t)$'den $x(-t+5)$'in elde edilmesine benzetti.

### 12.2 Frekans düzleminde konvolüsyon

Konvolüsyonun daha kısa bir yolu, frekans düzlemine geçmektir (ekrandan, 02:05:00). $x(t)$'nin Fourier dönüşümü $X(\omega)$, Laplace dönüşümü $X(s)$, sistemin frekans yanıtı $H(\omega)$ ve transfer fonksiyonu $H(s)$ olsun:

$$
Y(\omega)=H(\omega)X(\omega) \;\leftrightarrow\; y(t)=\mathcal{F}^{-1}\{H(\omega)X(\omega)\}
$$

$$
\mathcal{F}^{-1}\{X(\omega)H(\omega)\}=x(t)*h(t), \qquad \mathcal{L}^{-1}\{X(s)H(s)\}=x(t)*h(t)
$$

$$
x(t)*h(t)=\int_{-\infty}^{\infty}x(\tau)\,h(t-\tau)\,d\tau
$$

Zaman düzlemindeki konvolüsyon, frekans düzleminde bir çarpmaya dönüşür. İşaretin frekans düzlemindeki karşılığı bulunabiliyorsa integrale gerek kalmadan sonuç çarpmayla elde edilir. Bu dönüşümler tersinir olduğu için ters dönüşümle tekrar zaman düzlemine dönülür. Ayrıntıları ileriki derslerde anlatılacaktır.

> **Ders sonrası not:** Slaytta Laplace satırı $y[n]=\mathcal{L}^{-1}\{H(s)X(s)\}$ diye yazılmış. Laplace dönüşümü sürekli zamanlı işaretler içindir. Doğrusu büyük olasılıkla $y(t)=\mathcal{L}^{-1}\{H(s)X(s)\}$'dir.

### 12.3 Nedensel sistem ve nedensel giriş

Genel konvolüsyon integrali eksi sonsuzdan artı sonsuza alınır. Sistem nedensel ise $h(t)$, $t<0$ için sıfırdır. Aksi halde gelecekteki değerlere bağlılık oluşurdu. Bu yüzden $h(t-\tau)$, $\tau>t$ için sıfırdır ve integralin üst sınırı $t$ olur:

$$
y(t)=\int_{-\infty}^{t}x(\tau)\,h(t-\tau)\,d\tau
$$

Giriş de nedensel ise, yani $t<0$ için $x(t)=0$ ise alt sınır da $0$ olur:

$$
y(t)=\int_{0}^{t}x(\tau)\,h(t-\tau)\,d\tau
$$

Böylece integralin sınırları makul bir aralığa daralır. Hoca ayrıca işaretin dalga biçimine göre sınırların değişebileceğini söyledi. Örneğin işaret yalnız 0 ile 5 saniye arasında tanımlıysa sınır olarak sonsuz değil 5 yazılır.

### 12.4 Konvolüsyonun özellikleri

- **Değişme:** $x(t)*h(t)=h(t)*x(t)$.
- **Birleşme:** Üç işaretin konvolüsyonunda hangi ikisiyle başlandığı önemli değildir.
- **Dağılma:** Konvolüsyon toplama üzerine dağılır.
- **Türev:** Konvolüsyonun türevi, işaretlerden birinin türevinin diğeriyle konvolüsyonuna eşittir.
- **İntegral:** $\int_{-\infty}^{t}$ integrali de benzer biçimde işaretlerden yalnız birine uygulanabilir.

Hoca ilk üç özelliğin çok, dördüncünün kısmen kullanılacağını, beşincinin ise bu derste pek kullanılmayacağını söyledi.

### 12.5 Dürtü yanıtını ölçmek ve basamak yanıtı

Slayttaki örnek bir LTI sistemin dürtü yanıtının ölçülmesiyle ilgilidir (ekrandan, 02:10:00). $\delta(t)$ girişi doğrudan $h(t)$'yi verir. Ama bu pratikte zor olabilir. Giriş genliği çoğunlukla sınırlıdır ve çok kısa bir darbenin enerjisi çok azdır. Yaygın bir alternatif, birim basamak girişi $u(t)$'ye verilen yanıtı, yani **basamak yanıtı** $s(t)$'yi ölçmektir.

Değişme ve türev özellikleri kullanılarak $h(t)$ basamak yanıtından elde edilir. $s(t)=u(t)*h(t)$ olduğundan, $s(t)$'nin türevi $u'(t)*h(t)=\delta(t)*h(t)=h(t)$ olur. Yani konvolüsyonun türevini almak da, önce $u(t)$'nin türevini alıp sonra konvolüsyon yapmak da aynı sonucu verir.

### 12.6 Konvolüsyon uygulamaları

Hoca ayrıntısı sonraki derste anlatılacak bir sürekli zaman konvolüsyon örneğinin sonucunu gösterdi. Bir giriş ile bir dürtü yanıtının konvolüsyonu rampa benzeri bir çıkış veriyordu. Ardından ayrık konvolüsyon da kısaca gösterildi. Hocaya göre ayrık konvolüsyon daha kolaydır.

<!-- BELİRSİZ: Bu iki örneğin (sürekli ve ayrık konvolüsyon) girişleri ve sonuçları karelerde yok; yalnız çıkışın rampa benzeri olduğu söyleniyor. -->

Konvolüsyon görüntülere de uygulanır. Bir görüntüye uygulanan filtre (çekirdek) sistemdir, görüntü ise giriştir. Bulanıklaştırma, kenar bulma ya da keskinleştirme (sharpen) bu yolla yapılır. Ekranda keskinleştirme filtresinin animasyonu gösterildi. Günümüzdeki derin öğrenmede de görüntülere konvolüsyonlar uygulanarak, el yazısı tanıma ve OCR gibi sistemlerde ayırt edici özellikler bulunur.

## Örnek Sorular

**Soru 1** (ekrandan, 00:40:00): $y(t)=2x(t)$ sistemini doğrusallık açısından inceleyiniz.

> **Çözüm:** Homojenlik: $a\,x(t)\rightarrow 2a\,x(t)=a\cdot 2x(t)$, sağlanır. Süperpozisyon: $x_1+x_2 \rightarrow 2(x_1+x_2)=2x_1+2x_2$, sağlanır. Sistem doğrusaldır.

**Soru 2** (derste sözlü, 00:40:03; ekrandan, 00:45:00): $y(t)=x(t)+3$ (ve tek adımlı testte $y(t)=2x(t)+3$) sistemi doğrusal mıdır?

> **Çözüm:** $\alpha x \rightarrow \alpha x+3 \neq \alpha x+3\alpha$. $x_1+x_2 \rightarrow x_1+x_2+3 \neq x_1+x_2+6$. İki şart da sağlanmaz. Sistem afindir, doğrusal değildir.

**Soru 3** (derste sözlü, 00:46:16; ekrandan, 00:55:00): $y(t)=x^2(t)$ ya da $y[n]=x^2[n]$ sistemi doğrusal mıdır? (Ödev olarak bırakıldı.)

> **Çözüm (derste verilmedi):** Homojenlik: $\alpha x \rightarrow \alpha^2x^2 \neq \alpha x^2$ ($\alpha\neq 0,1$ için). Süperpozisyon: $(x_1+x_2)^2=x_1^2+2x_1x_2+x_2^2 \neq x_1^2+x_2^2$. İki şart da sağlanmaz, sistem doğrusal değildir. Sonuç rastgele işaretlerle sayısal olarak da (numpy) doğrulandı.

**Soru 4** (ekrandan, 00:55:00): Modülatör $y(t)=x(t)\cos(2\pi f t)$ doğrusal mıdır? Ayrıca $\cos(2\pi f t)$ hangi aralıkta değer alır?

> **Çözüm:** $\cos(2\pi f t)\in[-1,1]$, girişi ölçekleyen zamana bağlı bir katsayıdır. $\alpha x \rightarrow \alpha x\cos(2\pi f t)=\alpha y$. $\cos(2\pi f t)(x_1+x_2)=\cos(2\pi f t)x_1+\cos(2\pi f t)x_2$. Sistem doğrusaldır.

**Soru 5** (ekrandan, 01:05:00): $y(t)=t\,x(t)$ sistemini doğrusallık açısından inceleyiniz.

> **Çözüm:** $\alpha x_1 \rightarrow t\,\alpha x_1=\alpha\,y_1$. $x_1+x_2 \rightarrow t(x_1+x_2)=y_1+y_2$. Sistem doğrusaldır.

**Soru 6** (derste sözlü, 01:13:58): $y(t)=x(t+1)$ gibi, girişin gelecekteki değerini kullanan bir sistem gerçeklenebilir mi?

> **Çözüm:** Matematiksel olarak yazılabilir, ama gerçeklenemez. $t+1$ anındaki giriş $t$ anında henüz yoktur. Gerçeklenebilir olan, geçmiş değerleri kullanan sistemlerdir, örneğin $y(t)=x(t-2)+x(t-1)$.

**Soru 7** (ekrandan, 01:25:00): Aşağıdaki sistemlerin nedensel olup olmadığını belirleyiniz: $y(t)=2x(t)+5x(t-3)-x(t+2)$; $y[n]=3x[n]-x[n-7]$; $y(t)=6x(t)$; $y(t)=2x(t-4)\cos(t+5)$.

> **Çözüm:** Birincisi $x(t+2)$ terimi yüzünden nedensel değildir. Diğer üçü nedenseldir. $\cos(t+5)$ bir giriş değeri değil, katsayıdır.

**Soru 8** (ekrandan, 01:30:00): $y[n]=n\,x[n]$ sistemini zamanla değişmezlik açısından inceleyiniz.

> **Çözüm:** $x_1[n-n_0] \rightarrow y_2[n]=n\,x_1[n-n_0]$. Oysa $y_1[n-n_0]=(n-n_0)\,x_1[n-n_0]$. İkisi eşit değildir, sistem zamanla değişir. Sonuç numpy ile örnek bir girişte de doğrulandı.

**Soru 9** (derste sözlü, 01:37:01): 2 sayısının mod 26'da tersi var mıdır?

> **Çözüm:** $2k \bmod 26$ ($k=0,\dots,25$) yalnız çift değerler alır ve hiçbir zaman 1 olmaz. Bu yüzden ters yoktur (python ile doğrulandı).

**Soru 10** (derste sözlü, 00:29:16): Öğrenen bir sistemin hata–zaman grafiği nasıl olmalıdır?

> **Çözüm:** Azalan bir grafik olmalıdır. Hata başta dalgalanabilir, ama zamanla azalıp bir değere oturur.

## Dersin Toparlaması

Bu derste sistem kavramı tanımlandı ve sistemler blok diyagramlarıyla gösterildi. Temel sistemler (ölçekleme, türev, integral, öteleme, konvolüsyon, toplama ve çarpma) ile seri, paralel ve geri beslemeli bağlantılar anlatıldı. Ardından sistemlerin temel özellikleri örneklerle incelendi: doğrusallık (homojenlik ve süperpozisyon), bellek, nedensellik, zamanla değişmezlik, BIBO kararlılığı ve tersinirlik. Diferansiyel denklemlerle (LCCODE) ve onların ayrık karşılığı olan fark denklemleriyle tanımlanan sistemlere de kısaca değinildi.

Dersin son kısmı, doğrusal ve zamanla değişmez sistemlerin neden özel olduğunu gösterdi. Böyle bir sistemin dürtü yanıtı $h(t)$ biliniyorsa, herhangi bir girişin çıkışı konvolüsyon integraliyle bulunur: $y(t)=\int x(\tau)h(t-\tau)\,d\tau$. Frekans düzleminde bu işlem bir çarpmaya dönüşür. Sonraki derste konvolüsyonun matematiğine, integral hesaplarına ve sayısal örneklerine ayrıntılı olarak girilecektir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
