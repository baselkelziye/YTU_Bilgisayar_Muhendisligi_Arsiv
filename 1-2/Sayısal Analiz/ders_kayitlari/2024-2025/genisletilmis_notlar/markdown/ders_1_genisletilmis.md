# Ders 1 Genişletilmiş Notu: Sayısal Türev ve Sayısal İntegral (Yamuk Yöntemi)

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Sayısal türeve neden ihtiyaç duyulur?
- 2. Geri, ileri ve merkezi farklarla türev
- 3. Ayrık verinin türevi ve örüntüler
- 4. Yapay zekâdan bir sezgi örneği
- 5. Taylor serisiyle çok noktalı türev
- 6. Sayısal integral ve Newton-Cotes fikri
- 7. Yamuk (trapez) yöntemi
- Örnek Sorular
- Dersin Toparlaması

## 1. Sayısal türeve neden ihtiyaç duyulur?

Ders, önceki derste başlanan sayısal türev konusuyla devam ediyor. Hoca önce sayısal türevin tek başına bir amaç olmadığını, birçok hesaplamanın içinde bir ön işlem olarak karşımıza çıktığını vurguluyor. En tanıdık örnek Newton-Raphson yöntemidir:

$$x_{t+1} = x_t - \frac{f(x_t)}{f'(x_t)}$$

Bu formülü kullanmak için her iterasyonda paydadaki $f'(x_t)$ değerini hesaplamak gerekir. Bunun klasik yolu, fonksiyonun analitik türevini alıp türev ifadesinde değişkeni yerine koymaktır. Ama fonksiyon karmaşıksa temel türev kurallarını uygulamak zahmetli hale gelir. Buna karşılık fonksiyonun kendisinin değerini hesaplamak her zaman kolaydır: fonksiyon sinüs, üstel ya da logaritmik olsun, sayıyı yerine koyar, sonucu bulursunuz. Sayısal türev, türevi bu kolay hesaplanan değerlerden yaklaşık olarak elde etmeyi sağlar.

Yaklaşım doğrudan türevin tanımından gelir. Bir $x$ noktasında $\Delta x$ (ya da $h$) kadar bir artım verildiğinde, fonksiyonun görüntüsündeki değişimin girdideki değişime oranı türevdir:

$$f'(x) = \lim_{h \to 0} \frac{f(x+h) - f(x)}{h}$$

Sayısal hesapta limit alınmaz; bunun yerine $h$ çok küçük bir değer seçilir. Hoca genelde 0.01 ya da 0.001 gibi değerlerin seçildiğini, projelerde de $h$'nin kullanıcıdan alınmasının isteneceğini söylüyor. $h$ ne kadar küçük seçilirse, hesaplanan oran gerçek eğime o kadar yakın olur.

## 2. Geri, ileri ve merkezi farklarla türev

Referans noktası $x_i$ alındığında, yanındaki noktanın hangi taraftan seçildiğine göre üç yaklaşım vardır.

### 2.1 Geri farklar

$x_i$'nin biraz gerisindeki $x_{i-1}$ noktası kullanılır (ekrandan, 00:05:00):

$$f'(x_i) \approx \frac{\Delta f(x)}{\Delta x} = \frac{f(x_i) - f(x_{i-1})}{x_i - x_{i-1}} = \frac{f(x_i) - f(x_i - h)}{h}$$

İki nokta arasındaki uzaklık $h$ olduğunda payda doğrudan $h$ olur. $h$ kullanıcıdan alındığı için payda bellidir; iki fonksiyon değerinin farkını $h$'ye bölmek yaklaşık türevi verir.

### 2.2 İleri farklar

Bu kez $x_i$'nin $h$ kadar ilerisindeki nokta kullanılır:

$$f'(x_i) \approx \frac{f(x_i + h) - f(x_i)}{h}$$

Hocanın örneği: $f'(3)$ isteniyor ve $h = 0.01$ ise $f(3)$ ve $f(3.01)$ hesaplanır, aradaki fark $0.01$'e bölünür.

### 2.3 Merkezi farklar

$x_i$'nin $h$ kadar gerisindeki ve $h$ kadar ilerisindeki iki nokta kullanılır (ekrandan, 00:10:00):

$$f'(x_i) \approx \frac{f(x_{i+1}) - f(x_{i-1})}{x_{i+1} - x_{i-1}} = \frac{f(x_i + h) - f(x_i - h)}{2h}$$

Merkezi fark görüntüdeki değişimi biraz daha geniş bir bölgede dikkate alır ve zaman zaman daha doğru sonuç verir. Ancak hoca, "hangisi daha iyidir" diye kesin bir matematiksel kanıt olmadığını, bazı fonksiyonlarda ileri ya da geri farkın daha başarılı olabileceğini belirtiyor. Merkezi fark bir anlamda iki yaklaşımı birden karşılıyor gibidir.

### 2.4 $e^x$ örneği

Ekrandaki soru: $f(x) = e^x$ fonksiyonunun $x = 1$ noktasındaki türevini $h = 0.1$ kullanarak üç yöntemle hesaplayınız (ekrandan, 00:15:00).

- Geri fark: $\frac{e^{1.0} - e^{0.9}}{0.1}$
- İleri fark: $\frac{e^{1.1} - e^{1.0}}{0.1}$
- Merkezi fark: $\frac{e^{1.1} - e^{0.9}}{0.2}$
- Analitik çözüm: $f'(1) = e \approx 2.7183$

Hoca slayttan ileri fark için yaklaşık 2.86, geri fark için yaklaşık 2.59 değerlerini okudu. Python ile hesaplanan değerler: ileri fark ≈ 2.8588, geri fark ≈ 2.5868, merkezi fark ≈ 2.7228. Slayttaki grafikte $[-2, 2]$ aralığında dört eğri çizilmiş: ileri fark eğrisi analitik eğrinin üstünde, geri fark eğrisi altında, merkezi fark eğrisi ise analitik eğrinin neredeyse üzerinde kalıyor.

Hoca bunun nedenini $e^x$'in düzgün, tek biçimli (uniform) bir fonksiyon olmasıyla açıklıyor. Parçalı ya da daha karmaşık davranan bir fonksiyon olsaydı merkezi fark bu kadar iyi sonuç vermeyebilirdi.

> **Ders sonrası not:** Hoca merkezi farkın analitik çözüme "birebir oturduğunu" söyledi. Merkezi fark 2.7228 çıkar; analitik değer 2.7183'e çok yakındır, ama tam eşit değildir (fark ≈ 0.0045). İleri ve geri farkların hatası ise yaklaşık 0.13–0.14'tür.

## 3. Ayrık verinin türevi ve örüntüler

### 3.1 Ayrık dizide $h$

Bir öğrencinin sorusu üzerine hoca, türev tanımındaki "çok küçük $h$" fikrinin ayrık veride nasıl uygulanacağını anlatıyor. Bilgisayarda bir sinyal, örneğin kaydedilen bir konuşma sesi, sonsuz sayıda değer içeremez; bellekte sonlu sayıda örnek olarak saklanır. Bu bir dizidir, C'deki dizilerden farkı yoktur. Hoca tahtaya 4, 3, 7, 18, 6 dizisini ve bunun çubuk grafiğini çiziyor (ekrandan, 00:10:00).

Sürekli bir fonksiyonda $x$'ten sonraki değer sonsuz yakındır; 0.001, 0.0001 diye sonsuza kadar küçültülebilir. Ayrık dizide ise bir elemandan sonraki değer bir sonraki indistir. Bu yüzden $h$ en az 1 seçilebilir ve ileri fark formülü

$$f'(x) \approx \frac{f(x+1) - f(x)}{(x+1) - x} = f(x+1) - f(x)$$

haline gelir. Yani bir dizinin türevi, ikinci elemandan birinciyi, üçüncüden ikinciyi çıkarmaktır. 4, 3, 7, 18, 6 dizisinin farkları $-1, 4, 11, -12$ olur.

### 3.2 Örüntü soruları

Hoca bunu örüntü sorularıyla ilişkilendiriyor. 1, 4, 9, 16 dizisinde sıradaki sayı 25'tir, çünkü dizi $x^2$ fonksiyonunu gösterir. Farklar alınırsa:

- Birinci farklar: 3, 5, 7, 9. Bu $2x + 1$ gibi davranır; yani $x^2$'nin türevi olan $2x$'e benzer.
- İkinci farklar: 2, 2, 2. Sabittir; $x^2$'nin ikinci türevi de 2'dir.
- Üçüncü farklar: 0.

Ayrık farklar gerçek türevle birebir örtüşmez ama yaklaşık olarak örtüşür. Hoca, bu farkları bir denkleme çevirip katsayıları bulabilmenin örüntü tanıma problemlerinin çoğunu çözdüğünü söylüyor.

Ama her örüntü matematiksel bir işlemle tanımlanmaz; bazen mantıksal bir işlem söz konusudur. Hocanın örneği "karesini al, rakamları ters çevir" kuralıdır: 1, 4, 9, 61 (16'nın tersi), ardından 52 (25'in tersi) gelir. Bu tür kurallarda fark ya da türev almak işe yaramaz.

## 4. Yapay zekâdan bir sezgi örneği

Hoca çok noktalı türevin ayrık verilerde çok işe yaradığını göstermek için yapay zekâdan bir örnek veriyor (ekrandan, 00:20:00).

Bir metnin duygusunun olumlu ya da olumsuz olduğunu, ya da konusunun siyaset, spor, ekonomi olduğunu tahmin etmek için makine öğrenmesi kullanılır. Ama makine öğrenmesi doğrudan metinle çalışamaz; metnin sayısal, tablo biçiminde (Excel benzeri, nümerik) bir temsile çevrilmesi gerekir. Basit bir yol şöyledir:

- Örneğin yüz metindeki bütün kelimeler bir sözlüğe toplanır (bağlaçlar atılır, tekil-çoğul gibi biçimler birleştirilir). Diyelim ki yaklaşık 3000 farklı kelime çıktı ve her birine bir numara verildi.
- Her metin için 3000 uzunluklu bir satır yazılır: kelime metinde geçiyorsa 1, geçmiyorsa 0.
- Her satırın yanına metnin etiketi (siyaset, ekonomi, spor) yazılır ve buradan bir tahmin modeli kurulur.

Bu yöntem yalnız hangi kelimelerin geçtiğine bakar; kelimeler arasındaki öncelik-sonralık ilişkisini, bir kelimenin diğerinden üç mü beş mi kelime önce geldiğini kaybeder. Bu yüzden çok başarılı değildir. Hoca eski kelime kelime çeviri sistemlerini de bu mantığa benzetiyor.

Günümüz dil modelleri ise her kelimenin kendinden önceki ve sonraki kelimelerle ilişkisine, yani komşuluğuna bakar: üç önceki, beş önceki, gerekirse yirmi önceki kelime. Hocanın örneği: "increase" fiilini niteleyen bir zarf seçerken "önemli ölçüde" ya da "hafifçe" gibi kelimeler doğaldır, "utangaç bir şekilde" gibi alakasız bir zarf kullanılmaz. Hoca bu komşuluk ilişkisine bakmayı çok noktalı türev fikrine benzetiyor.

> **Ek bilgi (derste anlatılmadı):** Buradaki ilişki bir benzetmedir. Anlatılan 0/1 temsili literatürde "kelime torbası" (bag of words) olarak bilinir. Modern dil modelleri kelime sırasını ve bağlamı öğrenilen ağırlıklarla modeller; bu modellerin eğitiminde türev (gradyan) hesabı da kullanılır, ama bağlam ilişkisi doğrudan sonlu fark formülüyle kurulmaz.

## 5. Taylor serisiyle çok noktalı türev

### 5.1 Taylor serisi ve kesme hatası

Çok noktalı türev formüllerinin nasıl türetildiğini görmek için Taylor serisi kullanılır (ekrandan, 00:25:00). Bir fonksiyonun $x_i + \Delta x$ civarındaki değeri, $x_i$ civarındaki değerinin kuvvetleri cinsinden yazılabilir:

$$f(x_i + \Delta x) = f(x_i) + \frac{\Delta x}{1!}f'(x_i) + \frac{\Delta x^2}{2!}f''(x_i) + \frac{\Delta x^3}{3!}f'''(x_i) + \ldots + \frac{\Delta x^n}{n!}f^{(n)}(x_i)$$

Seri pratikte bir noktada kesilir; bu kesmeden doğan hataya kesme hatası denir. Slayta göre kesilen noktadan sonraki hatanın mertebesi, kesilen noktadaki $\Delta x$'in mertebesine eşittir. Hangi noktada kesildiğine göre farklı çok noktalı türev formülleri elde edilir.

Hoca, ikinci türevi birinci türev formülünü iki kez uygulayarak bulmanın (önce $f$'ten $f'$'ye, sonra $f'$'den $f''$'ye geçmenin) çok zahmetli olacağını, Taylor yaklaşımının bunu doğrudan verdiğini söylüyor.

### 5.2 Üç noktalı ileri fark: birinci türev

$f(x)$'in $x_i + h$ ve $x_i + 2h$ civarındaki değerleri ikinci kuvvete kadar açılır (ekrandan, 00:30:00):

$$f(x_i + h) = f(x_i) + \frac{h^1 f'(x_i)}{1!} + \frac{h^2 f''(x_i)}{2!}$$

$$f(x_i + 2h) = f(x_i) + \frac{(2h)^1 f'(x_i)}{1!} + \frac{(2h)^2 f''(x_i)}{2!}$$

Burada bilinmeyen iki şey vardır: $f'(x_i)$ ve $f''(x_i)$. Fonksiyon değerleri ve $h$ bilinir. Bu yüzden iki terime kadar açmak gerekir; yalnız birinci türev isteniyor olsaydı tek terimde kesmek yeterdi. Birinci türevi bulmak için $f''$ terimlerini yok etmek gerekir. Birinci denklemde $\frac{h^2}{2}$, ikincisinde $\frac{4h^2}{2} = 2h^2$ katsayısı olduğundan birinci denklem $-4$ ile çarpılır:

$$-4f(x_i + h) = -4f(x_i) - 4h\,f'(x_i) - 2h^2 f''(x_i)$$

$$f(x_i + 2h) = f(x_i) + 2h\,f'(x_i) + 2h^2 f''(x_i)$$

İki denklem toplanınca $f''$ terimleri birbirini götürür:

$$-4f(x_i + h) + f(x_i + 2h) = -3f(x_i) - 2h\,f'(x_i)$$

(ara adım eklendi)

$f'(x_i)$ yalnız bırakılınca:

$$f'(x_i) = \frac{1}{2h}\left[-3f(x_i) + 4f(x_i + h) - f(x_i + 2h)\right], \qquad f'_i = \frac{1}{2h}\left[-3f_i + 4f_{i+1} - f_{i+2}\right]$$

Bu, Taylor serisinden elde edilen ileri fark formülüdür: bulunulan nokta, bir sonraki nokta ve ikinci sonraki nokta dikkate alınarak yaklaşık türev hesaplanır. $f(x_i)$, $f(x_i + h)$, $f(x_i + 2h)$ hepsi hesaplanabilir, $h$ zaten kullanıcıdan alınır.

### 5.3 Üç noktalı ileri fark: ikinci türev

İkinci türevi bulmak için birinci türevi alıp bir daha türevini almaya gerek yoktur. Bu kez $f'$ terimleri yok edilmelidir. Birinci denklem $-2$ ile çarpılır:

$$-2f(x_i + h) = -2f(x_i) - 2h\,f'(x_i) - h^2 f''(x_i)$$

İkinci denklemle toplanınca $-2h f'$ ile $+2h f'$ gider, $f(x_i)$ katsayısı $-2 + 1 = -1$ olur, $f''$ katsayısı $-h^2 + 2h^2 = h^2$ olur:

$$f(x_i + 2h) - 2f(x_i + h) = -f(x_i) + h^2 f''(x_i)$$

Buradan, birinci türev hesaplanmadan ikinci türev formülü elde edilir:

$$f''_i = \frac{1}{h^2}\left[f_i - 2f_{i+1} + f_{i+2}\right]$$

Son biçim ara adım olarak eklendi; katsayılar python ile doğrulandı.

### 5.4 Geri farklar ve merkezi farklar

Bir öğrenci $2h$ yerine $3h$ kullanılıp kullanılamayacağını sordu. Hoca, olabilecek en yakın noktaların seçildiğini, $3h$'nin ancak üçüncü dereceden türev isteniyorsa mantıklı olacağını, çok uzak noktaların türevin tanımından uzaklaştıracağını söyledi.

Geri farklarda $x_i$'den $h$ ve $2h$ kadar geriye gidilir. İleri farklarda katsayılar $-3, 4, -1$ iken geri farklarda $3, -4, 1$ olur:

$$f'_i = \frac{1}{2h}\left[3f_i - 4f_{i-1} + f_{i-2}\right]$$

**Soru:** $x_i + h$ ile $x_i - h$ birlikte kullanılabilir mi? **Cevap:** Evet, bu merkezi farklarla çok noktalı türev hesabıdır. $f(x_i - h)$ açıldığında $h$'nin tek kuvvetli terimleri eksi işaretli gelir; birinci türev yok edilmek isteniyorsa ona göre, ikinci türev yok edilmek isteniyorsa ona göre katsayılarla çarpılır.

### 5.5 Üçüncü dereceye kadar açılım (ödev)

Üçüncü dereceden bir türev için $x_i + h$, $x_i + 2h$, $x_i + 3h$ (geri farkta $-h$, $-2h$, $-3h$) açılır ve üç denklem elde edilir. Hem birinci hem ikinci türev terimlerini yok edecek katsayıları bulmak biraz uğraştırıcıdır ama yapılabilir. Hoca bunu ödev olarak bıraktı (ekrandan, 00:35:00):

$$f'_i = \frac{1}{6h}\left[-11f_i + 18f_{i+1} - 9f_{i+2} + 2f_{i+3}\right]$$

$$f''_i = \frac{1}{h^2}\left[2f_i - 5f_{i+1} + 4f_{i+2} - f_{i+3}\right]$$

$$f'''_i = \frac{1}{h^3}\left[-f_i + 3f_{i+1} - 3f_{i+2} + f_{i+3}\right]$$

Hoca katsayıların, mutlak değer olarak bakıldığında, binom katsayılarına benzediğine dikkat çekti (ikinci türevde 1, 2, 1; üçüncü türevde 1, 3, 3, 1). Bunun nedeni ileride "sonlu farklar aritmetiği" konusunda görülecek.

> **Ders sonrası not:** Slaytta bu formüller "3 noktalı" diye adlandırılıyor, ama her formül $f_i, f_{i+1}, f_{i+2}, f_{i+3}$ olmak üzere dört nokta kullanır. "3" büyük olasılıkla Taylor serisinin 3. kuvvete kadar açılmasını kastediyor.

### 5.6 Formül tabloları ve hata türü

Çok noktalı türev formüllerinin tabloları ders kitabında vardır. Hoca bunların ezberlenmesi gerekmediğini, örneğin beşinci dereceden türevin katsayıları gerekirse sınavda verileceğini söylüyor.

> **Hocanın vurgusu:** Bu şekilde yapılan türev hesabının hatası kesme hatasıdır, çünkü Taylor açılımı belli bir yerde durdurulur.

### 5.7 Bir programlama sorusu

Bir öğrenci bu hesabın programda nasıl yapılacağını sordu. Hoca bir polinom örneği verdi (altyazıda "$x^3 - 7x^2 + 8x$" gibi duyuluyor) <!-- BELİRSİZ: polinomun tam ifadesi altyazıdan kesin çıkmıyor, kare yok -->: türevin $x = 2$ noktasında istendiğini, bunun analitik yolla da kolay olduğunu söyledi. Sayısal hesapta ise yalnız fonksiyonun değerleri gerekir: $f(2)$, geri farklar için $f(1.9)$ ve $f(1.8)$. Polinom yapılar (structure) ya da dizilerle saklanırsa, genel (jenerik) bir değer hesaplama fonksiyonu $f(2)$'yi hesaplayabildiği gibi $f(1.9)$'u da hesaplar; geriye yalnız toplama, çıkarma ve çarpma kalır.

> **Hocanın vurgusu:** Sayısal analiz, karmaşık bir problemi lise matematiğiyle bilgisayara çözdürmenin adıdır; zor kısmı yalnız algoritmayı yazmaktır.

## 6. Sayısal integral ve Newton-Cotes fikri

### 6.1 Neden sayısal integral?

Sayısal türev, türevi zor hesaplanan fonksiyonlara yaklaşık türev bulmayı sağlıyordu. Sayısal integral de benzer biçimde, hesaplaması zor ya da kapalı biçimde hesaplanamayan integraller için kullanılır. Hoca $\int e^x\,dx$'in belirsiz integralinin kolay olduğunu, ama $\int_0^\infty e^x\,dx$'in sonsuza gittiğini hatırlatıyor. $e^{x^2}$ gibi bazı fonksiyonlarda ise belirli bir aralıktaki (örneğin 2'den 10'a) integralin değeri hesaplanmak istenir.

> **Ek bilgi (derste anlatılmadı):** Hoca bazı fonksiyonların "integrali yok" dedi. Daha doğru ifade, $e^{x^2}$ gibi fonksiyonların ilkel fonksiyonunun temel fonksiyonlarla kapalı biçimde yazılamamasıdır; belirli integralin değeri yine de vardır ve sayısal olarak hesaplanır.

### 6.2 Newton-Cotes formülleri

$\int_a^b f(x)\,dx$'i yaklaşık hesaplama fikirlerinin bütününe sayısal integrasyon denir. Bu derste Newton-Cotes formülleri üzerinde durulacak (ekrandan, 01:05:00). Fikir şudur: zor bir $f(x)$ fonksiyonu, integrali çok kolay alınan bir polinoma çevrilir:

$$\int_a^b f(x)\,dx \approx \int_a^b f_n(x)\,dx, \qquad f_n(x) = a_0 + a_1x + a_2x^2 + \ldots + a_nx^n$$

Polinomun integrali basittir: üssü bir artırılır, artırılan sayıya bölünür. Polinom doğru, parabol ya da kübik olarak uydurulabilir; bunların her biri Newton-Cotes için bir alt başlıktır. Pratikte en fazla dördüncü ya da beşinci dereceye çıkılır.

Hoca sayısal integrali şöyle tanımlıyor: integral kuralları, kısmi integrasyon, değişken dönüşümü gibi yollarla çıkmayan bir integrali, integralin geometrik yorumundan (belirli integral alandır) yola çıkarak ve bunu matematiksel olarak iyileştirerek çözmek.

## 7. Yamuk (trapez) yöntemi

### 7.1 Tek yamuk

$f(a)$ ve $f(b)$ hesaplanabilir; bunlar eğrinin $a$ ve $b$'deki noktalarıdır. Bu iki noktadan dik doğrular indirilir ve iki nokta bir doğruyla birleştirilirse, iki dik açısı olan, alt tabanı $f(a)$, üst tabanı $f(b)$, yüksekliği $b - a$ olan bir yamuk oluşur (ekrandan, 01:10:00). Hoca neden dikdörtgen değil de yamuk dendiğini, uçlardaki yüksekliklerin farklı olabileceğiyle açıklıyor. Yamuğun alanı:

$$A = \frac{(f(a) + f(b))(b - a)}{2}$$

Hoca bunun aslında bir doğru uydurmak olduğunu vurguluyor: $(a, f(a))$ ile $(b, f(b))$ noktalarından geçen $y = mx + n$ doğrusunun $a$'dan $b$'ye integrali, bu yamuğun alanıyla birebir aynıdır (ekrandan, 01:15:00).

### 7.2 İki ve daha fazla yamuk

Tek yamukta hata büyük çıkar. $a$ ile $b$'nin orta noktası $c = \frac{a+b}{2}$ alınır ve iki yamuk çizilirse:

$$A_1 = \frac{(f(a) + f(c))(c - a)}{2}, \qquad A_2 = \frac{(f(c) + f(b))(b - c)}{2}$$

$A_1 + A_2$'nin hatası tek yamuğun hatasından azdır. Dikkat edilirse $f(c)$ iki formülde de geçer. Aralık üçe, dörde, beşe bölündükçe aradaki değerler iki formülde birden yer alır ve toplam gerçek alana çok daha yakın olur. Hoca on, on beş parçada hatanın çok küçük değerlere indiğini söylüyor.

### 7.3 Parabol uydurma (Simpson'a giriş)

Doğru yerine eğri de uydurulabilir. Hoca $a$ ile $c$ arasına bir parabol çiziyor. Parabol $\alpha x^2 + \beta x + \gamma$ biçimindedir (harfler, $a, b, c$ noktalarıyla karışmasın diye Yunanca seçildi). Üç katsayıyı bulmak için üç nokta gerekir: $a$, $c$ ve bunların tam ortası (tahtada "$ac$" diye adlandırılan nokta). Bu üç noktada fonksiyon değerleri bilindiği için $\alpha, \beta, \gamma$ bulunur ve parabolün integrali kolayca alınır (ekrandan, 01:15:00). Aynı işlem $c$ ile $b$ arası için de yapılır ve iki alan toplanır.

Genel kural: doğru uydurmak için en az iki, parabol için üç, kübik için dört nokta gerekir. Simpson 1/3 ve 3/8 kuralları parabol ve kübik polinom uydurmaya dayanır. Hoca üçüncü dereceden fazlasına gerek olmadığını, bunun fazlasıyla yeterli olduğunu söylüyor. Simpson kurallarının ayrıntısı sonraki derse bırakıldı.

### 7.4 Bileşik yamuk formülü

$a$ ile $b$ arası $n$ eşit parçaya bölünür. Parça genişliği

$$h = \frac{b - a}{n}$$

olur; $a$, $b$ ve $n$ bilindiği için $h$ doğrudan hesaplanır. Noktalar $a, a+h, a+2h, \ldots$ ve bunların görüntüleri $y_0 = f(x_0)$, $y_1 = f(x_0 + h)$, $y_2 = f(x_0 + 2h)$, ... olur. Her bölme noktasından dikler çıkarılıp eğriyi kestikleri noktalar doğrularla birleştirilirse $n$ yamuk elde edilir (ekrandan, 01:20:00):

$$S_1 = \tfrac{1}{2}h(y_0 + y_1), \quad S_2 = \tfrac{1}{2}h(y_1 + y_2), \quad S_3 = \tfrac{1}{2}h(y_2 + y_3), \quad \ldots, \quad S_n = \tfrac{1}{2}h(y_{n-1} + y_n)$$

Toplam alan $S = S_1 + S_2 + \ldots + S_n$'dir. $\frac{h}{2}$ ortak paranteze alınınca baştaki ve sondaki değerin bir kez, aradaki değerlerin iki kez geçtiği görülür:

$$S = \frac{h}{2}\left[y_0 + 2(y_1 + y_2 + \ldots + y_{n-1}) + y_n\right] = h\left[\frac{y_0 + y_n}{2} + \sum_{k=1}^{n-1} y_k\right]$$

Aradaki terimlerin başındaki 2, $\frac{1}{2}$ ile sadeleştiği için bu terimler doğrudan $h$ ile çarpılır. Bu formül kodlandığında, $a$'dan $b$'ye sürekli olan her fonksiyonun integrali hesaplanabilir.

> **Hocanın vurgusu:** En sık yapılan hata, her alt aralıkta (örneğin 0'dan 0.25'e, 0.25'ten 0.5'e) analitik integral alıp toplamaktır. Böyle bir trapez yöntemi yoktur; zaten analitik hesap yapmamak için sayısal yönteme başvuruyoruz. Yapılması gereken yalnız düğüm noktalarında fonksiyon değerlerini hesaplayıp formüle koymaktır.

## Örnek Sorular

### Soru 1

(ekrandan, 00:15:00) $f(x) = e^x$ fonksiyonunun $x = 1$ noktasındaki türevini $h = 0.1$ kullanarak geri, ileri ve merkezi farklar yöntemleriyle hesaplayınız.

> **Çözüm:** Geri fark $\frac{e^{1} - e^{0.9}}{0.1} = \frac{2.71828 - 2.45960}{0.1} \approx 2.5868$. İleri fark $\frac{e^{1.1} - e^{1}}{0.1} = \frac{3.00417 - 2.71828}{0.1} \approx 2.8588$. Merkezi fark $\frac{e^{1.1} - e^{0.9}}{0.2} \approx 2.7228$. Analitik çözüm $e \approx 2.7183$. Derste ileri fark ≈ 2.86 ve geri fark ≈ 2.59 olarak okundu; ara değerler python ile hesaplandı.

### Soru 2

(derste sözlü, 00:35:44) Bir fonksiyonun $x = 2$'deki yaklaşık türevini $h = 0.1$ ile önce basit ileri farkla, sonra üç noktalı ileri fark formülüyle bulunuz. <!-- BELİRSİZ: sorudaki fonksiyon altyazıdan çıkmıyor ve o anın karesi yok; hoca sonucun yaklaşık 8 olmasını beklediğini söyledi -->

> **Çözüm (derste anlatılan yol):** Basit ileri fark $\frac{f(2.1) - f(2)}{0.1}$. Üç noktalı ileri fark $\frac{-3f(2) + 4f(2.1) - f(2.2)}{2 \cdot 0.1} = \frac{-3f(2) + 4f(2.1) - f(2.2)}{0.2}$. Fonksiyon değerleri yerine konup hesaplanır; hoca iki sonucun da 8'e yakın çıkmasını beklediğini söyledi.

### Soru 3

(ekrandan, 00:35:00, ödev) Taylor serisini 3. dereceden kuvvetlerine göre açarak ileri fark yönteminin türev yaklaşımlarının aşağıdaki gibi olduğunu ispatlayınız: $f'_i = \frac{1}{6h}[-11f_i + 18f_{i+1} - 9f_{i+2} + 2f_{i+3}]$, $f''_i = \frac{1}{h^2}[2f_i - 5f_{i+1} + 4f_{i+2} - f_{i+3}]$, $f'''_i = \frac{1}{h^3}[-f_i + 3f_{i+1} - 3f_{i+2} + f_{i+3}]$.

> **Çözüm (derste verilmedi):** $f_{i+k} = f_i + kh f'_i + \frac{(kh)^2}{2}f''_i + \frac{(kh)^3}{6}f'''_i$ ($k = 1, 2, 3$) yazılır. Aranan formül $c_0 f_i + c_1 f_{i+1} + c_2 f_{i+2} + c_3 f_{i+3}$ biçimindedir. Her türev mertebesi $j = 0, 1, 2, 3$ için $\sum_k c_k \frac{k^j h^j}{j!}$ katsayısı, istenen türevde 1, diğerlerinde 0 olmalıdır. Örneğin $f'_i$ için $c_0 + c_1 + c_2 + c_3 = 0$, $c_1 + 2c_2 + 3c_3 = 1/h$, $c_1 + 4c_2 + 9c_3 = 0$, $c_1 + 8c_2 + 27c_3 = 0$ çözülünce $(c_0, c_1, c_2, c_3) = \frac{1}{6h}(-11, 18, -9, 2)$ bulunur. Aynı sistem sağ tarafı $f''$ ve $f'''$ için değiştirilerek çözülünce $\frac{1}{h^2}(2, -5, 4, -1)$ ve $\frac{1}{h^3}(-1, 3, -3, 1)$ çıkar. Üç katsayı takımı ajan tarafından python ile doğrulandı.

### Soru 4

(ekrandan, 01:25:00) $\int_0^1 \frac{1}{1+x^2}\,dx$ integralini $n = 4$ alarak trapez yöntemi ile hesaplayınız.

> **Çözüm:** $x_0 = 0$, $x_n = 1$, $h = (1 - 0)/4 = 0.25$. Değer tablosu (ekrandan, 01:25:00):
>
> | $i$ | $x_i$ | $f(x_i)$ |
> |---|---|---|
> | 0 | 0 | 1 |
> | 1 | 0.25 | 0.94118 |
> | 2 | 0.5 | 0.8 |
> | 3 | 0.75 | 0.64 |
> | 4 | 1 | 0.5 |
>
> Uçlar: $\frac{h}{2}(y_0 + y_4) = 0.125 \cdot 1.5 = 0.1875$. Aradakiler: $h(y_1 + y_2 + y_3) = 0.25 \cdot 2.38118 = 0.59530$. Toplam $S \approx 0.78279$. Gerçek değer $\arctan 1 = \pi/4 \approx 0.78540$ (hoca "45 derece, yaklaşık 0.78" dedi); hata ≈ 0.0026. Hoca $n = 9$ alınırsa hatanın 0.001'den küçük olacağını söyledi; python ile $n = 9$ için $S \approx 0.78488$ ve hata ≈ 0.0005 bulundu.

## Dersin Toparlaması

Bu derste sayısal türev konusu tamamlandı ve sayısal integrale geçildi. Türev için önce geri, ileri ve merkezi farklar hatırlatıldı ve $e^x$ örneğiyle karşılaştırıldı; ayrık verilerde $h$'nin en az 1 olabileceği ve türevin ardışık farklara dönüştüğü gösterildi. Ardından Taylor serisi ikinci kuvvete kadar açılarak üç noktalı ileri fark formülleri türetildi: uygun katsayıyla çarpıp toplayarak istenmeyen türev terimi yok ediliyor ve hem birinci hem ikinci türev doğrudan fonksiyon değerlerinden hesaplanıyor. Üçüncü dereceye kadar açılımla elde edilen dört noktalı formüller ödev olarak bırakıldı; bu yöntemlerin hatası kesme hatasıdır.

Sayısal integralde Newton-Cotes fikri, yani zor fonksiyonun yerine integrali kolay bir polinom koymak anlatıldı. Doğru uydurmak tek yamuğa karşılık gelir; aralığı $n$ parçaya bölmek bileşik yamuk formülünü verir ve $\int_0^1 \frac{dx}{1+x^2}$ örneğinde $n = 4$ ile yaklaşık 0.7828 bulundu. Parabol ve kübik uydurmaya dayanan Simpson 1/3 ve 3/8 kuralları bir sonraki derste ele alınacak.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
