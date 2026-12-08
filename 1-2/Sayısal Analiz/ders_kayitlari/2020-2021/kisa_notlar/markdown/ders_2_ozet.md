# Ders 2 Çalışma Özeti: Sayı Gösterimi, Anlamlı Basamak, Hata Türleri ve Taylor-Maclaurin Serileri

## Genel Konular

- Sayısal analizin amacı ve sistem modeli
  - Bir sistem, girişe (input) karşılık çıkış (output) üreten bir $f$ fonksiyonu olarak düşünülür. Bu fonksiyona sistemin modeli, transfer fonksiyonu, eşitlik ya da bağıntı denebilir.
  - Model elde edildikten sonra çoğu zaman çözülmesi gerekir. Basit denklemler analitik yolla çözülür; örneğin $y' + x = 0$ için $dy = -x\,dx$ yazılıp integral alınır ve $y = -\frac{x^2}{2} + C$ bulunur.
  - Gerçek hayattaki denklemler karmaşıktır ve klasik yöntemlerle çoğu zaman çözülemez. Bu durumda değer vererek yaklaşık çözüm üreten sayısal yöntemlere başvurulur.
  - $\sqrt{17}$ örneği: $4^2 = 16 < 17 < 25 = 5^2$ olduğundan kök 4 ile 5 arasındadır. Bu aralıkta sistematik bir aramayla yaklaşılır. Kök irrasyonel olduğundan belli bir hassasiyette durulur.
- Arama algoritmaları ile benzetme
  - Doğrusal (sıralı) arama: kitapta 75. sayfayı birinci sayfadan başlayıp tek tek bakarak aramak.
  - İkili arama (binary search): ortadan bölüp hedefin bulunduğu yarıda devam etmek. Yarılama (bisection) yönteminin temeli budur.
  - İnterpolasyon araması: sayfa numarasına bakıp hedefin yerini tahmin ederek doğrudan oraya yakın bir yeri açmak.
- Sayı sistemleri ve taban dönüşümü
  - Bilgisayar sayıları ikilik (binary) sistemde tutar. Günlük hayatta onluk sistem kullanılır. Sekizlik (octal) ve onaltılık (hexadecimal) sistemler ikilik sayıları kısaltmak için kullanılır.
  - İkilikten 4'lük, 8'lik ve 16'lık tabana geçişte bitler sağdan 2'li, 3'lü ve 4'lü gruplanır (ekrandan, 00:30:00): $(1001110101)_2 = (21311)_4 = (1165)_8 = (275)_{16}$.
  - Onluk tabana geçiş için basamak değerleri tabanın kuvvetleriyle çarpılıp toplanır: $(tzyx)_2 = t\cdot 2^3 + z\cdot 2^2 + y\cdot 2^1 + x\cdot 2^0$.
  - Onluk sistemin yaygın olmasının sebebi, ezberlenmesi gereken sembol sayısının az olması ve sistemin herkesçe kabul görmüş olmasıdır. Roma rakamlarında sıfır yoktur, sistematiği düzensizdir ve işlem yapmak zordur.
- Anlamlı basamak (significant digit)
  - Bir sayıyı anlamlı kılan rakamlardır. Bir ölçümün güvenilirliğini gösterir. Anlamlı basamak ne kadar çoksa gerçek değere o kadar yakın olunur.
  - İlk sıfırdan farklı rakamdan önceki sıfırlar anlamlı değildir. İki anlamlı rakam arasındaki sıfırlar anlamlıdır.
  - Örnek: $2/3 = 0,666666\ldots$ beş anlamlı basamakla $0,66667$ olur.
- Kayan noktalı (floating point) gösterim
  - Genel biçim $m \cdot b^e$: $m$ mantis, $b$ sayı sisteminin tabanı, $e$ üs. Önüne işaret gelebilir.
  - Normalize biçimde virgülün solunda tek basamak (0) bulunur, anlamlı rakamlar virgülün sağına yazılır (ekrandan, 00:40:00): $156,78 \to 0,15678 \cdot 10^3$, $67,42 \to 0,6742 \cdot 10^2$, $0,00125 \to 0,125 \cdot 10^{-2}$.
  - Bilgisayarda bu gösterimin standardı IEEE 754'tür: ilk bit işaret, sonra üs, sonra mantis. 32 bitlik tek duyarlıklı (single precision) ve 64 bitlik çift duyarlıklı (double precision) biçimleri vardır.
- Basamak azaltma (chopping): kesme ve yuvarlama
  - Kesme (truncate): istenen basamaktan sonrası atılır. Yuvarlama (round): atılan ilk basamak 5 ya da daha büyükse son basamak bir artırılır.
  - $\pi = 3,141592654$ için 4 ondalık basamakta (4D) kesme $3,1415$, yuvarlama $3,1416$ verir (ekrandan, 00:45:00). Yuvarlama hatası $3,1415 - 3,1416 = -1 \cdot 10^{-4}$ olur.
  - "S" anlamlı basamak sayısını (significant), "D" virgülden sonraki basamak sayısını (decimal) gösterir.
- Kayan noktalı sayılarla işlemler
  - Toplama ve çıkarmada üsler eşitlenir, 10'un kuvveti ortak paranteze alınır: $3,12 \cdot 10^1 + 4,26 \cdot 10^1 = 7,38 \cdot 10^1 = 0,738 \cdot 10^2$ (ekrandan, 01:30:00).
  - Çarpmada mantisler çarpılır, üsler toplanır. Bölmede mantisler bölünür, üsler çıkarılır. Sonuç normalize biçime getirilir.
- Doğruluk (accuracy) ve hassaslık (precision)
  - Doğruluk, hesaplanan ya da ölçülen değerin gerçek değere ne kadar uyduğudur. Hassaslık, hesaplanan ya da ölçülen değerlerin kendi aralarında ne kadar uyumlu olduğudur.
  - Hedef tahtası şekli (ekrandan, 01:25:00): (a) yanlış ve belirsiz, (b) doğru ve belirsiz, (c) yanlış ve hassas, (d) doğru ve hassas.
  - Test örneği: 1000 kişiden 700'üne pozitif, 300'üne negatif denmiştir. Doğru tespit $600 + 250$ kişi olduğundan doğruluk $\frac{850}{1000} = 0,85$ olur.
- Hata ve yanlış
  - Hata, gerçek değer ile hesaplanan (tahmin edilen) değer arasındaki farktır. Büyüklüğü önemli olduğundan çoğu zaman mutlak değeri alınır.
  - Yanlış, hesaplamadan değil dikkatsizlikten doğar: rakamların yer değiştirmesi, tekrar eden rakamın yanlış okunması (62238 yerine 62338), tablo satır ve sütununun karıştırılması, ondalık noktanın yanlış okunması.
- Sayısal analizdeki dört hata türü
  - Kesme hatası (truncation error): sonsuz seri açılımının sonlu sayıda terimle kesilmesinden doğan hata.
  - Bağıl hata (relative error): $\dfrac{\text{gerçek değer} - \text{hesaplanan değer}}{\text{gerçek değer}}$, genelde yüzde olarak verilir.
  - Mutlak hata (absolute error): işaret bilgisi atılmış hata büyüklüğü.
  - Yuvarlama hatası (round-off error): gerçek değer ile yuvarlanmış değer arasındaki fark.
- Taylor ve Maclaurin serileri
  - Sonsuz kez türevlenebilen bir $f$ fonksiyonu $x_0$ noktasında $f(x) = \sum_{n=0}^{\infty} \frac{f^{(n)}(x_0)}{n!}(x - x_0)^n$ biçiminde yazılabilir. Buna Taylor açılımı denir.
  - $x_0 = 0$ alınırsa Maclaurin açılımı elde edilir. Maclaurin, Taylor'ın özel bir hâlidir (ekrandan, 01:40:00).
  - Polinomlar sonlu sayıda türevden sonra sıfırlanır. $e^{ax}$, $\sin bx$, $\cos cx$ gibi fonksiyonlar ise sonsuz kez türevlenebilir.
  - $e^x$ için $x = 1$ noktasında ilk dört terim: $e + e(x-1) + \frac{e(x-1)^2}{2} + \frac{e(x-1)^3}{6}$ (ekrandan, 01:45:00).
  - $\cos x$'in Maclaurin açılımı: $1 - \frac{x^2}{2} + \frac{x^4}{24} - \cdots$ (ekrandan, 01:50:00).
- Seriler, ayrıştırma (decomposition) ve Fourier
  - Karmaşık bir fonksiyon ya da işaret, daha basit ve bilinen bileşenlerin toplamı olarak yazılır. Buna ayrıştırma denir.
  - Fourier serisi, herhangi bir işareti sinüs ve kosinüslerin toplamı olarak yazar. Kare dalga sonsuz sayıda sinüzoidin toplamıdır. Bilgisayarda sonsuz terim toplanamadığından baskın (düşük frekanslı, yüksek genlikli) bileşenlerden sonra kesilir.
  - Telefon tuşları (DTMF) iki sinüsün toplamıdır. Örneğin 5 tuşu 770 Hz ve 1336 Hz sinüslerinin toplamıdır (ekrandan, 02:20:00).
- MATLAB ve Python
  - MATLAB, değişkenleri matris olarak tutan yorumlanan bir dildir. Vektör işlemleri işlemcide paralel yapılabildiğinden döngüsüz vektör işlemleri hızlıdır.
  - Ders, $e^x$'in ilk dört Maclaurin terimini MATLAB'de çizdirerek gerçek eğriyle karşılaştırdı (ekrandan, 02:50:00).
  - Python için sayısal yöntemleri anlatan açık erişimli bir kitap tavsiye edildi. Kitapta sayısal türev, integral ve kübik spline interpolasyonu örnekleri vardır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Normalize kayan noktalı biçim
  - Ödev ve sınav sorularında kayan noktalı bir sayı gerektiğinde virgülün solunda 0, sağında anlamlı rakamlar olan biçim kullanılmalıdır.
  - Üs bilgisi, gereksiz sıfırları mantiste saklamak yerine üste tutulur. Böylece aynı bit sayısında daha çok anlamlı rakam saklanır.
- Kesme hatasında nerede durulacağı
  - Kesme noktası problemin hassasiyet beklentisine göre seçilir. Örneğin kulağın ayırt edemediği bir fark için daha az terim kullanmak hesaplama yükünü azaltır.
  - Her ek terim, döngüde bir tur daha demektir. Bu yüzden hassasiyet ile hesaplama karmaşıklığı arasında denge kurulur.
- Bağıl hatanın önemi
  - Aynı mutlak hata, ölçülen büyüklüğe göre çok farklı anlam taşır. 1 cm'lik hata 100 m için önemsiz, 10 cm için önemlidir.
- Hata ile yanlış farklıdır
  - Doğru bir algoritmada hata olağandır. Yanlış ise dikkatsizlikten doğar ve kabul edilemez.
- Örnek soru tipi
  - Bir fonksiyonun Taylor ya da Maclaurin açılımını belli sayıda terim yazıp kesme hatasını, gerçek hatayı ve bağıl hatayı bulmak. Türevleri kolay alınan fonksiyonlar seçilir.

## Kısa Tekrar Notları

- Sayısal analiz, analitik çözümü olmayan problemlere değer vererek yaklaşık çözüm üretir.
- İkilikten 4'lük, 8'lik, 16'lık tabana geçişte sağdan 2'li, 3'lü, 4'lü gruplama yapılır.
- Baştaki sıfırlar anlamlı değildir. Anlamlı rakamlar arasındaki sıfırlar anlamlıdır.
- Kayan noktalı biçim $m \cdot b^e$. Normalize biçimde $0,\ldots \cdot 10^e$ yazılır.
- Kesme: fazla basamaklar atılır. Yuvarlama: atılan ilk basamak $\geq 5$ ise son basamak artırılır.
- Doğruluk gerçek değere yakınlık, hassaslık ölçümlerin birbirine yakınlığıdır.
- Hata = gerçek değer − hesaplanan değer. Bağıl hata = hata / gerçek değer.
- Dört hata türü: kesme, bağıl, mutlak, yuvarlama.
- Taylor: $\sum \frac{f^{(n)}(x_0)}{n!}(x-x_0)^n$. Maclaurin: $x_0 = 0$.
- $e^x = 1 + x + \frac{x^2}{2} + \frac{x^3}{6} + \cdots$, $\cos x = 1 - \frac{x^2}{2} + \frac{x^4}{24} - \cdots$
- $e^{1,5}$ için 3. dereceden Maclaurin değeri $4,1875$, kesme hatası yaklaşık $0,2942$.
- Bir işareti örneklemek için en yüksek frekans bileşeninin en az 2 katı hızla örnek alınır.

## Detaylı Açıklamalar

Derse sayısal analizin neden gerektiğiyle başlandı. Bir sistemin modeli, girişi çıkışa dönüştüren bir fonksiyondur. Bu model bilinirse sistemin yeni girişlere vereceği cevap tahmin edilebilir. Ancak model çoğu zaman çözülmesi zor bir denklem olarak ortaya çıkar. $y' + x = 0$ gibi birinci dereceden basit bir diferansiyel denklem, değişkenleri ayırıp integral alarak çözülür. Denklem karmaşıklaştıkça diferansiyel denklem çözme yöntemleri de yetmez, çünkü bu yöntemler belli özel durumlar için geliştirilmiş kolaylaştırıcı yollardır. <!-- BELİRSİZ: Hocanın sözlü verdiği doğrusal olmayan ikinci mertebe diferansiyel denklem örneğinin tam biçimi altyazıdan okunamıyor ("y'' + y·y' + y·x = 0" benzeri). --> $\sqrt{17}$ örneğinde, kökün 4 ile 5 arasında olduğu bilinir. Bu aralıkta deneme yapılır ve $y^2$ ile 17 arasındaki fark küçülene kadar devam edilir. Sonuç irrasyonel olduğundan belli bir hassasiyette durulur. Hoca bu aramanın doğrusal arama, ikili arama ya da interpolasyon araması mantığıyla yapılabileceğini anlattı. İkili arama mantığı, ileride görülecek yarılama yönteminin temelidir.

Sayıların gösterimi kısmında ikilik sistemden diğer tabanlara geçiş gösterildi. $(1001110101)_2$ sayısı sağdan ikişerli gruplanınca $(21311)_4$, üçerli gruplanınca $(1165)_8$, dörderli gruplanınca $(275)_{16}$ olur (ekrandan, 00:30:00). Hepsi onluk sistemde 629'a eşittir (python ile kontrol edildi). Taban büyüdükçe sayı daha kısa yazılır, ama daha çok sembol ezberlemek gerekir. Onluk sistemin yerleşik olmasının sebebi budur. Roma rakamları ise düzensiz sistematiği ve sıfırın olmaması yüzünden işlem yapmaya uygun değildir.

Anlamlı basamak, bir değerin güvenilirliğini gösteren rakamlardır. Kayan noktalı gösterimde sayı $m \cdot b^e$ biçiminde yazılır ve virgülden önce yalnız 0 kalacak şekilde normalize edilir. Basamak azaltmanın iki yolu vardır: kesme ve yuvarlama. Derste dört sayı için 3 anlamlı basamak (3S) ve 3 ondalık basamakla (3D) kesme ve yuvarlama sonuçları tablo hâlinde bulundu (ekrandan, 01:05:00). Bu tabloda $0,03478219$ satırı tartışıldı. Slayttaki cevap 3S için kesmede $0,034$, yuvarlamada $0,035$ idi. Öğrenciler baştaki sıfırların anlamlı sayılmadığını, bu yüzden cevabın $0,0347$ ve $0,0348$ olması gerektiğini söyledi. Hoca konuyu tekrar kontrol edeceğini belirtti.

> **Ders sonrası not:** Yaygın kurala göre baştaki sıfırlar anlamlı değildir. Bu yüzden $0,03478219$ sayısı 3 anlamlı basamakla kesilince $0,0347$, yuvarlanınca $0,0348$ olur. Slayttaki $0,034$ ve $0,035$ yalnız 2 anlamlı basamak içerir.

Kayan noktalı işlemlerde toplama ve çıkarma için üsler eşitlenir. Çarpma ve bölmede mantisler çarpılır ya da bölünür, üsler toplanır ya da çıkarılır, sonra sonuç normalize edilir. Bölme örneğinde $1,1603 \cdot 10^{-1}$ normalize edilince $0,11603 \cdot 10^{0}$ olur.

> **Ders sonrası not:** Slayttaki çarpma örneğinde $15,7136 \cdot 10^3$ normalize edilince $0,157136 \cdot 10^{-5}$ yazılmıştı. Doğrusu $0,157136 \cdot 10^{4}$ olmalıdır ($42,7 \times 368 = 15713,6$, python ile kontrol edildi).

Doğruluk ve hassaslık, ölçümün iki ayrı niteliğidir. Doğruluk gerçek değere yakınlığı, hassaslık ise tekrarlanan sonuçların birbirine yakınlığını gösterir. Hata, gerçek değerle hesaplanan değer arasındaki farktır. Yanlış ise hesaplamayla ilgisi olmayan, dikkatsizlikten doğan bir durumdur.

Sayısal analizde dört hata türü kullanılır. Kesme hatası en önemlilerinden biridir ve Taylor-Maclaurin serileriyle anlaşılır. Taylor açılımı, sonsuz kez türevlenebilen bir fonksiyonu bir $x_0$ noktası çevresinde polinom terimlerinin toplamı olarak yazar. $x_0 = 0$ için buna Maclaurin açılımı denir. Bilgisayarda sonsuz terim toplanamaz. Seri belli bir terimde kesilir, kesilen terimlerin toplamı kesme hatasıdır. Örneğin $e^{1,5}$ değeri 3. dereceden Maclaurin açılımıyla $1 + 1,5 + \frac{1,5^2}{2} + \frac{1,5^3}{6} = 4,1875$ bulunur. Gerçek değer yaklaşık $4,4817$ olduğundan kesme hatası yaklaşık $0,2942$'dir (python ile kontrol edildi). Fonksiyon 4. dereceden bir polinomsa 4. dereceye kadar açılınca hata sıfır olur. $\cos(\pi/5)$ gibi bir değerde ise hata hiçbir zaman tam sıfır olmaz.

Bağıl hata, hatanın gerçek değere oranıdır. Köprü ve perçin örneğinde iki ölçümün gerçek hatası 1 cm'dir. Ancak köprü için bağıl hata $\%0,01$, perçin için $\%10$'dur (ekrandan, 02:15:00). Mutlak hata, hatanın işaretsiz büyüklüğüdür. $f(x) = x^2 - 3x$ için $x = 2$'de gerçek değer $-2$ iken biri sonucu 10 bulursa $\left|\frac{-2 - 10}{-2}\right| = 6$ elde edilir (ekrandan, 02:25:00). Hoca mutlak hatanın $|x_{\text{gerçek}} - x_{\text{hesaplanan}}|$ olarak da tanımlandığını ekledi. Yuvarlama hatası, gerçek değerden yuvarlanmış değerin çıkarılmasıyla bulunur.

Serilerin asıl kullanım amacı ayrıştırmadır. Karmaşık bir fonksiyon ya da işaret, değeri kolay hesaplanan basit terimlerin toplamı olarak yazılır. Fourier serisi bunu sinüs ve kosinüslerle yapar. Telefon tuşlarının sesleri (DTMF) iki sinüsün toplamı olduğundan, sesin frekans bileşenlerine bakılarak hangi tuşa basıldığı bulunabilir. Bir analog işaret sayısala çevrilirken örnekleme hızı, işaretteki en yüksek frekansın en az iki katı seçilir. İnsan kulağının üst sınırı 20 kHz kabul edilirse en az 40 kHz örnekleme gerekir.

Son bölümde MATLAB ve Python tanıtıldı. MATLAB'de $x$ vektörü `X=1:0.1:10` ile oluşturuldu, $e^x$ ile ilk dört Maclaurin teriminin toplamı aynı grafikte çizdirildi (ekrandan, 02:50:00). İki eğri arasında belirgin fark görüldü.

> **Ders sonrası not:** Hoca bu farkın kodda bir hatadan kaynaklanmış olabileceğini söyledi. Ekrandaki kod doğrudur. Fark, $x$ aralığı 10'a kadar uzandığı için kesme hatasının büyümesinden doğar: $x = 10$'da $e^{10} \approx 22026$ iken ilk dört terimin toplamı yaklaşık $227,7$'dir (python ile kontrol edildi).

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
