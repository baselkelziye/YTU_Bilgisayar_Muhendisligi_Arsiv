# Ders 2 Genişletilmiş Notu: Sayı Gösterimi, Anlamlı Basamak, Hata Türleri ve Taylor-Maclaurin Serileri

> Bu not, ders kaydının altyazısından ve ekran görüntülerinden hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin konu planı ve sayısal analizin amacı
- 2. Yaklaşık çözüm ve arama algoritmaları
- 3. Sayı sistemleri ve taban dönüşümleri
- 4. Anlamlı basamak ve kayan noktalı gösterim
- 5. Basamak azaltma: kesme ve yuvarlama
- 6. Kayan noktalı sayılarla işlemler
- 7. Doğruluk ve hassaslık
- 8. Hata ve yanlış
- 9. Hata türleri ve Taylor-Maclaurin serileri
- 10. Bağıl hata, mutlak hata ve yuvarlama hatası
- 11. Serilerin kullanımı: ayrıştırma, Fourier ve örnekleme
- 12. MATLAB ve Python ile sayısal hesaplama
- Örnek Sorular

## 1. Dersin konu planı ve sayısal analizin amacı

Ders, önceki haftada anlatılan konu planının kısa bir tekrarıyla başladı. Dönem boyunca sırasıyla eşitliklerin (denklemlerin) çözümü, sayısal integral ve sayısal türev, eğri uydurma başlığı altında interpolasyon ve regresyon, matrislerle temel işlemler, sonlu farklar ve zaman kalırsa adi diferansiyel denklemlerin sayısal çözümü işlenecek (ekrandan, 00:10:00). Ekrandaki konu slaydında matrisler kısmı matris tanımı, alt ve üst üçgen, birim, köşegen ve bant matrisler, transpoz, determinant ve ters alma; doğrusal sistemler kısmı ise doğrudan yöntemler (Cramer, Gauss eliminasyonu, Gauss-Jordan, Cholesky) ve dolaylı yöntemler (Jacobi iterasyonu, Gauss-Seidel) olarak listelenmiştir. Doğrusal olmayan denklem takımları için Taylor serisi açılımı yaklaşımı, sonlu farklar için ileri, geri ve merkezi farklar da plandadır.

Matrisler özellikle matrisin tersinin alınmasında ve denklem takımlarının çözülmesinde çok kullanılır. Adi diferansiyel denklemler başlı başına bir ders konusudur, ama hoca nasıl çözüldüklerine kısaca değineceğini söyledi. Bunun sebebi, sonraki dönemlerde özyinelemeli (recursive) algoritmaların analizinde fark denklemlerinin (difference equation), sinyaller ve sistemlerde ise hem diferansiyel hem fark denklemlerinin kullanılmasıdır.

### 1.1 Sistemin modeli

Denklem kurup çözmenin amacı, bir sistemin modelini ya da çalışma biçimini ortaya koymaktır. Bir sistemin modeli bilinirse o sistemden daha sonra tahmin yapılabilir. Elimizde bir veri seti vardır: belli sayıda giriş (input) ve bunlara karşılık gelen çıkışlar (output). Girişe karşılık çıkış üreten bu $f$ fonksiyonunun birçok adı vardır:

- sistemin modeli,
- transfer fonksiyonu (daha çok kontrol sistemlerinde kullanılır),
- eşitlik ya da bağıntı,
- sistemin birim impuls cevabı (sonraki dönemlerde görülecek).

Matematiksel açıdan bu kavramlar arasında farklar vardır, ama bu derste hepsi aynı anlamda kullanılır: girişi çıkışa dönüştüren fonksiyon. Bu fonksiyon önce elde edilmeli, sonra gerekirse çözülmelidir.

### 1.2 Analitik çözümün sınırı

Hoca, birinci ve ikinci türevleri birbirine çarpılarak birleşen doğrusal olmayan bir diferansiyel denklem örneği verdi ve böyle bir denklemin klasik yollarla çözülüp çözülemeyeceğini sordu. <!-- BELİRSİZ: Sözlü verilen denklemin tam biçimi altyazıdan okunamıyor ("y'nin ikinci türevi artı y çarpı y'nin türevi artı y x eşittir 0" benzeri). --> Basit bir örnek analitik olarak çözülebilir:

$$y' + x = 0 \;\Rightarrow\; \frac{dy}{dx} = -x \;\Rightarrow\; dy = -x\,dx \;\Rightarrow\; y = -\frac{x^2}{2} + C$$

Burada diferansiyelden kurtulmak için iki tarafın integrali alınır. Denklemler karmaşıklaştıkça diferansiyel denklem çözme yöntemlerine geçilir. Bir noktadan sonra bu yöntemler de işe yaramaz. Çünkü birinci ya da ikinci dereceden denklemleri çözerken kullandığımız "bilinenler bir tarafa, bilinmeyenler bir tarafa" ya da "diskriminant hesapla" gibi yollar, belli özel durumlar için geliştirilmiş kolaylaştırıcı yöntemlerdir ve her zaman çalışmaz. Gerçek hayattaki birçok problem kaotik ve karmaşık denklemler içerir. Bir sistemin modeli böyle bir denklemse, köklerini bulmadan daha ileri gidilemez. Sayısal analiz burada devreye girer.

## 2. Yaklaşık çözüm ve arama algoritmaları

### 2.1 $\sqrt{16}$ ve $\sqrt{17}$

Hoca önce $\sqrt{16}$'nın kaç olduğunu sordu. Cevap 4'tür. Bunun ispatı, $4 \cdot 4 = 16$ olması ya da karekökün tanımı gereği $\sqrt{16} = 16^{1/2} = (4^2)^{1/2} = 4^1$ olmasıdır. Ardından $\sqrt{17}$'nin nasıl bulunacağı soruldu.

**Soru:** $y = \sqrt{17}$ yazıp iki tarafın karesini alırsak ve $17 = 16 + 1 = 4^2 + 1^2$ diye ayırırsak sonuca gidebilir miyiz? **Cevap:** Bu yalnızca $y^2 = 4^2 + 1^2$ eşitliğini, yani bir dik üçgen ilişkisini verir; $y$'nin sayısal değerini vermez.

Bir öğrencinin önerdiği yol doğru yöndedir: $4^2 = 16 < 17 < 25 = 5^2$ olduğundan $\sqrt{17}$, 4 ile 5 arasındadır. Bu aralıkta bir değer seçilir, karesi alınır ve 17 ile arasındaki farka bakılır. Örneğin $4$ için fark $17 - 16 = 1$'dir. $4,1$ için fark küçülür. Bu böyle sürdürülür ve fark iyice azalınca belli bir iterasyon sayısında durulur.

**Soru:** $\sqrt{17}$ nasıl bir sayıdır? **Cevap:** İrrasyoneldir. Virgülden sonraki kısmı sonsuza kadar sistematiksiz gider. Bu yüzden $\pi$ sayısında olduğu gibi belli bir hassasiyette kesilir. Yani sonuç her zaman belli bir hatayla elde edilir.

**Soru:** 4,5 ile karşılaştırıp küçükse 4,25 ile, büyükse 4,75 ile karşılaştırarak gitmek daha iyi olmaz mı? **Cevap:** Bu, ikili arama (binary search) mantığıdır. Aralığı yarılaya yarılaya gitmek, ileride görülecek yarılama (bisection) yönteminin de temelidir.

### 2.2 Arama algoritmaları: kitap benzetmesi

Hoca yaklaşık 200 sayfalık bir kitapta 75. sayfanın aranmasını örnek verdi:

- **Doğrusal (sıralı, sequential) arama:** Birinci sayfadan başlanır, 75 mi diye bakılır, değilse ikinci sayfaya geçilir. Tek tek ilerlenir. Pek mantıklı bir yöntem değildir.
- **İkili arama:** Kitabın tam ortasında bir ayraç olduğu kabul edilir. Orta sayfa 100'dür, 75 bundan küçüktür, o hâlde 0-100 aralığına bakılır. Ortası 50'dir, 75 daha büyüktür, yukarı yarıya geçilir. Böyle devam ederek 75'e ulaşılır. Ancak elimizde kitabın ortasını gösteren bir ayraç her zaman olmaz.
- **İnterpolasyon araması:** Günlük hayatta yaptığımız şeydir. Sayfa numaralarına bakarak hedefin yaklaşık yerini tahmin eder, elimizle hızlıca karıştırarak doğrudan o bölgeyi açarız.

İnterpolasyon teknikleri görüldükçe bu arama algoritmaları da çeşitlendirilebilir. Hoca bu dersin hem matematik hem algoritma bilgisine katkı sağladığını vurguladı.

## 3. Sayı sistemleri ve taban dönüşümleri

Bilgisayar sistemlerinde hafıza ve işlem elemanları ikilik (binary) sistemle çalışır. Günlük hayatta ise onluk (decimal) sistem kullanılır. Bu yüzden ikilikten sekizlik (octal), onaltılık (hexadecimal) ve onluk sisteme geçişi bilmek gerekir.

### 3.1 Onluk sisteme geçiş

İkilik bir sayının rakamları sağdan sola $x, y, z, t$ ise karşılığı basamak değerleriyle bulunur (ekrandan, 00:30:00):

$$(t\,z\,y\,x)_2 = t \cdot 2^3 + z \cdot 2^2 + y \cdot 2^1 + x \cdot 2^0$$

Bu toplam onluk sistemdeki değerdir. Buradan başka bir tabana (örneğin sekizliğe) geçilebilir.

### 3.2 Gruplayarak geçiş

İkilikten 4'lük, 8'lik ve 16'lık tabana geçmenin daha kısa bir yolu vardır. Bitler sağdan başlayarak sırasıyla ikişerli, üçerli ve dörderli gruplanır, her grup kendi değerine çevrilir. Eksik kalan soldaki grubun başına sıfır eklenmiş kabul edilir. Ekrandaki örnek (ekrandan, 00:30:00):

| Taban | Gruplama | Sonuç |
|---|---|---|
| 4 | `10 01 11 01 01` | $(21311)_4$ |
| 8 | `1 001 110 101` | $(1165)_8$ |
| 16 | `10 0111 0101` | $(275)_{16}$ |

Hepsi $(1001110101)_2$ sayısının karşılığıdır ve onluk sistemde 629'a eşittir (python ile kontrol edildi). İkilik sistemde 10 basamakla yazılan sayı 4'lük sistemde 5, 8'lik sistemde 4, 16'lık sistemde 3 basamakla yazılır. Onluk sisteme doğrudan gruplama ile geçilmez; basamak değerleri yöntemi kullanılır ya da önce 4'lük, 8'lik veya 16'lık tabana geçilip oradan onluğa çevrilir. Hangi yoldan gidilirse gidilsin aynı sonuç elde edilir.

### 3.3 Neden onluk sistem?

**Soru:** 16'lık sistem sayıları daha kısa yazdığına göre neden günlük hayatta 16'lık ya da 200'lük sistem kullanmıyoruz? **Cevap:** Öğrenciler on parmağımız olmasını ve her taban için o kadar sembol gerektiğini söyledi. Hoca bunu genelleştirdi: 200'lük bir sistem için 200 ayrı sembol ezberlemek gerekirdi. Bize küçüklükten 10 sembol öğretildi ve bu 10 rakam işimizi görüyor. Ayrıca bir sayı sisteminin herkes tarafından benimsenmesi gerekir. Onluk sistem yerleşmiş ve kabul görmüştür; farklı yazı sistemlerinde bile rakam sembolleri birbirine çok benzer.

Hoca, sembol sistemini değiştirmenin zorluğuna Roma rakamlarını örnek verdi. Roma rakamlarında 1, 2, 3'ten sonra 4 için yeni bir sembol (V) devreye girer; 9'da (IX), 50'de (L) yine yeni semboller gelir (ekrandan, 00:35:00). Bir sistematik vardır, ama örüntüsünü bulmak zordur. Ayrıca sıfır olmadığı için toplama gibi işlemler yapmak çok zordur. Hoca, bir sayının Roma rakamı karşılığını bulan bir programın C'de iyi bir alıştırma olabileceğini söyledi.

Hoca bu derste ikilik dönüşümlerin çok kullanılmayacağını, dersin daha çok matematikle ilgili olduğunu belirtti.

## 4. Anlamlı basamak ve kayan noktalı gösterim

### 4.1 Anlamlı basamak

Bir sayıya bakıldığında kaç rakamın onu anlamlı kıldığı sorusu "anlamlı basamak" (significant digit) kavramını verir. Kurallar şöyledir:

- İlk sıfırdan farklı rakamdan önceki sıfırlar anlamlı değildir (örneğin $0,6667$'deki baştaki 0).
- İki anlamlı rakam arasındaki sıfırlar anlamlıdır.

Örnek: $\frac{2}{3} = 0,666666\ldots$ devirli bir ondalıktır. Beş anlamlı basamakla $0,66667$ yazılır. $\sqrt{2}$ de sonsuza giden bir sayıdır; beş anlamlı basamakla yazıldığında da belli bir hata içerir.

Hoca anlamlı basamağı bir ölçüm örneğiyle de açıkladı. Analog bir göstergeden bir hız okunurken herkes "49 gibi" ya da "48 gibi" der. Gerçek değer 49 değil, 49 virgül bir şeydir. Anlamlı basamak, sayısal bir değerin güvenilirliğini göstermek için geliştirilmiştir. Ne kadar çok anlamlı basamak varsa gerçek değere o kadar yakın olunur.

### 4.2 Kayan noktalı (floating point) gösterim

Sayıları hem bilgisayarda hem günlük hesaplarda belli bir biçimde yazmak anlaşılırlığı artırır. Kayan noktalı gösterimin genel biçimi (ekrandan, 00:40:00):

$$m \cdot b^{e}$$

Burada $m$ mantis (significand), $b$ kullanılan sayı sisteminin tabanı, $e$ işaretli üstür (exponent). Sayının işareti varsa öne yazılır. Bellekte bu üç bilgi işaret, işaretli üs ve mantis alanları olarak tutulur.

Bilgisayardaki standart IEEE 754 gösterimidir. Aynı mantıkla sayıyı 0 ve 1'lerle yazar: ilk bit işarettir, ardından üs, kalan kısım mantistir. 32 bitlik biçime tek duyarlıklı (single precision), 64 bitlik biçime çift duyarlıklı (double precision) denir.

### 4.3 Normalize biçim

Hangi sistem olursa olsun, kayan noktalı sayılar virgülün solunda tek basamak (genellikle 0) olacak, anlamlı rakamlar virgülün sağına gelecek şekilde yazılır. Ekrandaki örnekler (ekrandan, 00:40:00):

- $156,78 \to 0,15678 \cdot 10^3$ (virgül 3 basamak sola kaydı, bu yüzden $10^3$ ile çarpılır),
- $67,42 \to 0,6742 \cdot 10^2$. Aynı sayı $6,742 \cdot 10^1$ ya da $0,06742 \cdot 10^3$ diye de yazılabilir, ama en anlamlısı ilkidir; gereksiz sıfır taşınmaz,
- $0,00125 \to 0,125 \cdot 10^{-2}$,
- $-5,026 \cdot 10^{-17} = -50,26 \cdot 10^{-18} = -0,5026 \cdot 10^{-16}$.

Kural, en az virgül kaydırmasıyla virgülün solunda 0 kalacak ve anlamlı rakamlar sağa gelecek biçimi bulmaktır.

> **Hocanın vurgusu:** Sınav ya da ödev sorularında böyle bir sayıyla uğraşılacaksa bu normalize biçim kullanılmalıdır.

Hoca bunun nedenini de açıkladı: sayıyı bit cinsinden yazarken gereksiz sıfırları mantiste saklamak yer israfıdır. Bu bilgiyi üste saklamak daha mantıklıdır; böylece aynı alanda daha fazla anlamlı rakam tutulabilir.

## 5. Basamak azaltma: kesme ve yuvarlama

İrrasyonel sayılar sistematiksiz biçimde uzayıp gider. Bu yüzden bir yerde kesilmeleri gerekir. Buna "chopping" denir; kelime bıçakla doğramak, parçalara ayırmak anlamı taşır. İki yolu vardır (ekrandan, 00:45:00):

- **Yuvarlama (round):** Son tutulacak basamağın sağındaki rakam 5 ya da daha büyükse son basamak bir artırılır, 5'ten küçükse olduğu gibi bırakılır.
- **Kesme (truncate):** İstenen basamaktan sonrası doğrudan atılır.

Ekrandaki örnek: $\pi = 3,141592654$.

- 4 ondalık basamağa (4D) kesme: $3,1415$.
- 4 ondalık basamağa yuvarlama: dördüncü basamak 5, sağındaki rakam 9 olduğundan 5 bir artar: $3,1416$.

Her iki sonuçta da 5 anlamlı rakam vardır. Örneğin $03,1415$ biçiminde başa bir sıfır eklenseydi bu sıfırın hiçbir anlamı olmazdı.

Kesme ile yuvarlama arasındaki fark yuvarlama hatasıdır (round-off error):

$$T - R = 3,1415 - 3,1416 = -1 \cdot 10^{-4}$$

### 5.1 Kesme ve yuvarlama tablosu

Derste aşağıdaki tablo öğrencilere tek tek soruldu (ekrandan, 00:50:00; doldurulmuş hâli ekrandan, 01:05:00). "3S" 3 anlamlı basamak, "3D" virgülden sonra 3 basamak demektir.

| Sayı | Kesme 3S | Kesme 3D | Yuvarlama 3S | Yuvarlama 3D |
|---|---|---|---|---|
| 34,78219 | 34,7 | 34,782 | 34,8 | 34,782 |
| 3,478219 | 3,47 | 3,478 | 3,48 | 3,478 |
| 0,3478219 | 0,347 | 0,347 | 0,348 | 0,348 |
| 0,03478219 | 0,034 | 0,034 | 0,035 | 0,035 |

Derste verilen açıklamalardan bazıları:

- $34,78219$, 3S kesme: 3, 4 ve 7 alınır. Kesme yapıldığı için 8'in bir etkisi yoktur: $34,7$.
- $0,3478219$, 3D kesme: virgülden sonra 3 basamak alınır, 8219'un önemi yoktur: $0,347$.
- $3,478219$, 3S yuvarlama: 3, 4, 7 alınır; 7'nin sağındaki 8, 5'ten büyük olduğundan $3,48$.
- $0,03478219$, 3D yuvarlama: normalde $0,034$; ama sağdaki 7 yüzünden $0,035$.
- $34,78219$, 3D yuvarlama: $34,782$; sağdaki 1 yuvarlamayı etkilemez.

Hoca, Türkçedeki ondalık virgül ile İngilizcedeki ondalık noktanın farklı olmasının bazı yerlerde karışıklık yarattığını da belirtti.

### 5.2 $0,03478219$ satırı üzerine tartışma

Aradan sonra bu satır tartışıldı (ekrandan, 01:15:00 ve 01:20:00).

**Soru:** En alt satırda baştaki sıfırdan sonraki sıfır da etkisiz değil mi, 3S kesme sonucu $0,0347$ olmamalı mı? **Cevap:** Hoca önce, sayı kayan noktalı biçimde değil normal ondalık biçimde yazıldığı için bu sıfırın sayının değerini belirlediğini, kaldırılırsa sayının on kat büyüyeceğini ($0,034$ yerine $0,34$) söyledi.

Öğrenciler, internetteki kaynakların ve fizik derslerinin baştaki sıfırları anlamlı saymadığını, sayının birim değiştirilerek ya da $10$'un kuvvetiyle çarpılarak yazılabileceğini belirtti. Hoca da kayan noktalı biçimde düşünüldüğünde $0,047$ gibi bir sayının iki anlamlı rakamı olduğunu ($0,47 \cdot 10^{-1}$), $1,047$'nin ise dört anlamlı rakamı olduğunu kabul etti. Tablodaki sorunun büyük olasılıkla yalnız bu satırda olduğunu, 3S sütunlarında 7'nin de yazılması gerektiğini söyledi ve konuyu kontrol edeceğini belirtti.

> **Ders sonrası not:** Yaygın kurala göre ilk sıfırdan farklı rakamdan önceki sıfırlar anlamlı değildir. Bu yüzden $0,03478219$ için 3S kesme $0,0347$, 3S yuvarlama $0,0348$ olmalıdır. Tablodaki $0,034$ ve $0,035$ yalnız 2 anlamlı basamak içerir. 3D sütunlarındaki $0,034$ ve $0,035$ ise doğrudur.

**Soru:** $3,47$ gibi bir sonuçta sona bir sıfır yazmak gerekir mi? **Cevap:** Gerekmez. Sıfır eklense de bir şey değişmez, ama yazmaya gerek yoktur.

## 6. Kayan noktalı sayılarla işlemler

Tabloya eklenen örnekte dört sayının kayan noktalı gösterimi soruldu (ekrandan, 01:20:00):

| Sayı | Normalize gösterim |
|---|---|
| 12,35 | $0,1235 \cdot 10^{2}$ |
| 0,80059 | $0,80059 \cdot 10^{0}$ |
| 296,844 | $0,296844 \cdot 10^{3}$ |
| 0,00519 | $0,519 \cdot 10^{-2}$ |

Virgül sola kaydırıldıkça sayının değeri düşer. Bunu dengelemek için üs aynı miktarda artırılır. Virgül sağa kaydırılınca üs azaltılır. Böylece aradaki sıfırlar yok edilir, bilgi üste saklanır.

### 6.1 Toplama ve çıkarma

Üslü sayılar doğrudan toplanamaz; ortak parantez mantığıyla hareket edilir. Örneğin $2^2 \cdot 3 + 2^3 \cdot 3$ biçimindeki bir toplamda üsler farklı olduğu için doğrudan bir şey yapılmaz. Üsler eşitse 10'un kuvveti ortak paranteze alınır, mantisler toplanır, sonuç normalize edilir (ekrandan, 01:30:00):

$$3,12 \cdot 10^1 + 4,26 \cdot 10^1 = 7,38 \cdot 10^1 \;\to\; 0,738 \cdot 10^2$$

### 6.2 Çarpma ve bölme

Çarpma daha serbest bir işlemdir: mantisler çarpılır, üsler toplanır, sonra sonuç normalize edilir. Bölme de benzerdir: mantisler bölünür, üsler çıkarılır (ekrandan, 01:30:00):

$$4,27 \cdot 10^1 \times 3,68 \cdot 10^2 = 15,7136 \cdot 10^3$$

$$\frac{4,27 \cdot 10^1}{3,68 \cdot 10^2} = 1,1603 \cdot 10^{-1} \;\to\; 0,11603 \cdot 10^{0}$$

Bölmede virgül bir basamak sola kayınca ($1,1603 \to 0,11603$) üs bir artar ve $10^0$ olur. Hoca slayttaki bu adımın eksik yazıldığını belirtip düzeltti.

> **Ders sonrası not:** Slaytta çarpma sonucunun normalize hâli $0,157136 \cdot 10^{-5}$ yazılmıştı. Virgül bir basamak sola kaydığı için doğrusu $15,7136 \cdot 10^3 = 0,157136 \cdot 10^{4}$ olmalıdır ($42,7 \times 368 = 15713,6$, python ile kontrol edildi).

Hoca, bu dersteki hesaplamalar için bilimsel modda bir hesap makinesinin işe yarayacağını da söyledi.

## 7. Doğruluk ve hassaslık

İki kavram ekranda şöyle tanımlandı (ekrandan, 01:25:00):

- **Doğruluk (accuracy):** Hesaplanan ya da ölçülen değerin gerçek değere ne kadar uyduğunu ifade eder.
- **Hassaslık (precision):** Hesaplanan ya da ölçülen değerlerin kendi aralarında ne kadar uyumlu olduklarını ifade eder.

Slayttaki hedef tahtası şeklinde yatay eksende doğruluk, dikey eksende hassaslık artar. Dört durum vardır:

- (a) Yanlış ve belirsiz: atışlar dağınık ve merkezden uzak.
- (b) Doğru ve belirsiz: atışlar merkezin çevresinde ama dağınık.
- (c) Yanlış ve hassas: atışlar birbirine yakın ama merkezden uzak bir köşede kümelenmiş.
- (d) Doğru ve hassas: atışlar merkezde sıkı biçimde kümelenmiş.

### 7.1 Test sonucu örneği

Hoca bir hastalık testi üzerinden örnek verdi. 1000 kişiye test yapılmış, 700 kişiye pozitif, 300 kişiye negatif denmiştir. Gerçek durumlar da bilinmektedir (ekrandan, 01:25:00):

| | Gerçekte pozitif | Gerçekte negatif |
|---|---|---|
| Tahmin pozitif | 600 | 100 |
| Tahmin negatif | 50 | 250 |

Pozitif denen 700 kişinin 600'ü gerçekten hastadır, 100'üne hasta olmadığı hâlde hasta denmiştir. Negatif denen 300 kişinin 250'si gerçekten sağlıklıdır, 50'si hasta olduğu hâlde eve gönderilmiştir. Doğruluk, doğru teşhis edilenlerin oranıdır:

$$\text{doğruluk} = \frac{600 + 250}{1000} = 0,85$$

Hassasiyet tarafında ise pozitif işaretlenenlerin kaçının gerçekten pozitif olduğuna ($\frac{600}{700}$) ya da negatif işaretlenenlerin kaçının gerçekten negatif olduğuna ($\frac{250}{300}$) bakılır. Hoca bu oranlardan F ölçütü (F-measure) denen bir metriğin hesaplandığını söyledi.

> **Ders sonrası not:** Hoca F ölçütünün bu oranların geometrik ortalaması olduğunu söyledi. Yaygın tanımda F1 skoru, kesinlik (precision) ile duyarlılığın (recall) harmonik ortalamasıdır.

## 8. Hata ve yanlış

**Hata (error):** Gerçek (actual) değerden tahmin edilen (predicted), gözlenen (observed) ya da hesaplanan (calculated) değerin çıkarılmasıdır. Çoğu zaman mutlak değeri alınır, çünkü mutlak değer hatanın büyüklüğü hakkında bilgi verir ve işareti göz ardı eder.

Hoca bunu bir sıcaklık sistemiyle açıkladı. Sistem çalıştırıldığında istenen sıcaklığa hemen ulaşılmaz; belli bir süre sonra oturur. Bu süreçteki hataların toplanması gerekir, çünkü hatalar ne kadar iyi toplanırsa sistem o kadar iyi eğitilebilir. Eğitim için hataların sayısal büyüklüğüne ihtiyaç vardır, işaretine değil. İşaretli toplanırsa pozitif ve negatif hatalar birbirini götürür ve eğitim yanlış sonuca gider.

**Yanlış (mistake):** Elde edilen sonucu yanlış yorumlamaktan ya da yanlış yazmaktan kaynaklanır. Burada bir hesaplama yoktur. Örnekler:

- rakamların yer değiştirmesi,
- tekrar eden rakamların yanlış okunması ($62238$ yerine $62338$),
- tablolarda satır ve sütunların karıştırılması,
- ondalık noktasının yanlış okunması,
- bir adımda 5 bulunan sonucun bir sonraki adıma 7 diye aktarılması.

Bir algoritma mantıksal olarak doğruysa hata olur ve bu normaldir; özellikle sayısal analiz algoritmalarında böyledir. Ama yanlış (örneğin kodun hatalı yazılması) kabul edilmez. Bu derste daha çok hata ile ilgilenilir.

## 9. Hata türleri ve Taylor-Maclaurin serileri

Hata, gerçek değer ile hesaplanan değer arasındaki farktır. Örneğin $f(x) = x^2$ için $x = 5$'te gerçek değer 25'tir. Bir algoritma 10 bulduysa 15 birimlik bir hata vardır. Bu bir sistem modeli olabilir: modele giriş olarak 5 verilmiş, algoritma 10 bulmuştur; gerçek değeri bulmak kolaydır ve sistemin ne kadar hatalı olduğu görülür.

Sayısal analizde dört hata türü kullanılır:

- **Kesme hatası (truncation error):** Biraz önceki kesme işlemine benzer, ama sonsuza giden seri açılımlarının belli sayıda terimle sınırlanmasından doğan hatadır.
- **Bağıl hata (relative error):** Gerçek değerden ne kadarlık bir sapma olduğunu, genellikle yüzde olarak gösterir.
- **Mutlak hata (absolute error):** Hataların işaretlerine bakılmaksızın elde edilen büyüklüğüdür. Bir sistemde art arda A, B ve C birimlik hatalar oluşursa toplam hata $A + B + C$ olarak düşünülür.
- **Yuvarlama hatası (round-off error):** Virgüllü bir sayı yuvarlandığında oluşan hatadır.

### 9.1 Fourier serisi ile sezgi

Kesme hatasını anlamak için Taylor ve Maclaurin serilerini hatırlamak gerekir. Hoca önce elektronikte çok kullanılan Fourier serileriyle bir sezgi verdi (ekrandan, 01:35:00). Fourier serisine göre herhangi bir sinyal (sayısal ya da analog) sonsuz sayıda sinüs ve kosinüs cinsinden yazılabilir.

- 1 kHz'lik tek bir sinüs işaretinin frekans alanında tek bir bileşeni vardır.
- 2 kHz'lik bir sinüs için bileşen 2 kHz'e kayar.
- İkisinin toplamı olan bir işaretin frekans alanında iki bileşeni vardır.

Kare dalgaya, sonsuz sayıda sinüzoid toplanarak ulaşılır. Ama bilgisayarda sonsuz terim eklemek mümkün değildir; bellek sonludur ve algoritmaların da sonlu olması istenir. Bu yüzden seri bir yerde kesilir. Baskın bileşenler genelde düşük frekanslarda ve yüksek genliklidir; frekans arttıkça bileşenler sönümlenir. Bir ses işaretinde insan kulağı 20 kHz'in üstünü duymadığı için o bileşenleri almaya gerek yoktur.

Taylor ve Maclaurin serilerinde de seri sonsuza kadar açılmaz; ilk 4, 5 ya da 10 terim alınır. Bu terimlerin toplamı ile gerçek değer arasındaki fark kesme hatasını verir.

### 9.2 Sonsuz kez türevlenebilme

Taylor-Maclaurin serilerinin önemli bir şartı, fonksiyonun sonsuz kez türevlenebilir olmasıdır. Bir polinomun türevi bir noktadan sonra sıfırlanır: örneğin üçüncü dereceden bir polinomun dördüncü türevi sıfırdır ve sonrası hep sıfırdır. Sonsuz kez türevlenebilen fonksiyonlara örnekler $e^{ax}$, $\sin bx$, $\cos cx$'tir.

Trigonometrik fonksiyonlarda türev döngüseldir: $\sin x$'in türevi $\cos x$, $\cos x$'in türevi $-\sin x$, $-\sin x$'in türevi $-\cos x$'tir. Ne kadar türev alınırsa alınsın sonuç sıfıra gitmez. $e^{2x}$ için türevler $2e^{2x}$, $4e^{2x}$, $8e^{2x}$ biçiminde gider; $n$'inci türev $2^n e^{2x}$'tir ve üstel olarak büyür. Böyle fonksiyonları doğrudan hesaplamak zor olabilir; seri açılımıyla daha rahat ifade edilirler.

### 9.3 Taylor ve Maclaurin açılımı

Ekrandaki tanım (ekrandan, 01:40:00):

- $f(x)$ fonksiyonunun $x = x_0$ noktasındaki seri açılımına **Taylor açılımı** denir.
- $f(x)$ fonksiyonunun $x = 0$ noktasındaki seri açılımına **Maclaurin açılımı** denir.

Ekrandaki küme şeklinde Maclaurin açılımı, Taylor açılımının içinde küçük bir alt küme olarak gösterilir.

**Soru:** Taylor açılımında $x_0$ yerine sıfır yazarsak aynı şey olmuyor mu? **Cevap:** Aynen öyle. Maclaurin açılımı, Taylor açılımının $x_0 = 0$ yazılmış hâlidir; bir alt küme gibi düşünülür.

Hoca Taylor açılımını terim terim kurdu:

$$f(x) = f(x_0) + \frac{f'(x_0)}{1!}(x - x_0) + \frac{f''(x_0)}{2!}(x - x_0)^2 + \frac{f'''(x_0)}{3!}(x - x_0)^3 + \cdots$$

İlk terimde aslında $\frac{f^{(0)}(x_0)}{0!}(x - x_0)^0$ vardır. Sıfırıncı mertebeden türev fonksiyonun kendisidir, $0! = 1$ ve $(x - x_0)^0 = 1$ olduğu için bu terim yalnız $f(x_0)$ diye yazılır. Toplam sembolüyle:

$$f(x) = f(x_0) + \sum_{i=1}^{\infty} \frac{f^{(i)}(x_0)}{i!}(x - x_0)^i = \sum_{n=0}^{\infty} \frac{f^{(n)}(x_0)}{n!}(x - x_0)^n$$

Seri sonsuza kadar giderse fonksiyonun gerçek değerine ulaşılır. $x_0 = 0$ yazılırsa Maclaurin açılımı elde edilir:

$$f(x) = f(0) + f'(0)\,x + \frac{f''(0)}{2!}x^2 + \frac{f'''(0)}{3!}x^3 + \cdots$$

Sonsuz terim yazılamayacağı için "ilk 5 terim" ya da "sıfırdan farklı ilk 4 terim" alınır. Bu durumda gerçek değerden oluşan sapma kesme hatasıdır. Hoca, Maclaurin açılımının Fourier serisiyle bir benzerliği olduğunu ve bunu ileride anlatabileceğini söyledi.

### 9.4 Örnek: $e^x$'in $x = 1$'deki Taylor açılımı

Soru: $f(x) = e^x$ fonksiyonunun $x = 1$ noktasındaki Taylor açılımının ilk dört terimini yazınız (ekrandan, 01:45:00).

$e^x$'in bütün türevleri yine $e^x$'tir: $f'(x) = f''(x) = f'''(x) = e^x$. Bu yüzden $x_0 = 1$'de hepsi $e$ değerini alır.

- 1. terim: $f(1) = e$. Bu sabit bir sayıdır; bütün açılımlarda ilk terim sabittir.
- 2. terim: $f'(1)(x - 1) = e(x - 1)$
- 3. terim: $\dfrac{f''(1)(x - 1)^2}{2!} = \dfrac{e(x - 1)^2}{2}$
- 4. terim: $\dfrac{f'''(1)(x - 1)^3}{3!} = \dfrac{e(x - 1)^3}{6}$

$$e^x \approx e + e(x - 1) + \frac{e(x - 1)^2}{2} + \frac{e(x - 1)^3}{6}$$

İlk terim sabit bir doğrudur; her yeni terim eklendikçe toplam $e^x$ eğrisine yaklaşır. Sonsuz toplam tam olarak $e^x$'i verir. Hoca bunu bir programda yazıp terim sayısı artırılarak çizdirilirse eğrinin nasıl yaklaştığının görülebileceğini söyledi.

Bu sırada $e^x$'in grafiği konuşuldu. **Soru:** $e^x$'in grafiği nasıldır? **Cevap:** Negatif tarafta sıfıra yaklaşarak soldan gelir, $y$ eksenini 1'de keser ve sağa doğru hızla yükselir. Bazı öğrenciler ilk anda $\ln x$ grafiğiyle karıştırdı; grafik çizilerek doğrulandı.

### 9.5 Örnek: $\cos x$'in Maclaurin açılımı

Soru: $f(x) = \cos x$ fonksiyonunun Maclaurin açılımının sıfırdan farklı ilk 3 terimini bulunuz. Taylor açılımı için $x = 0$ yapılmalıdır (ekrandan, 01:50:00).

Türevler: $f'(x) = -\sin x$, $f''(x) = -\cos x$, $f'''(x) = \sin x$, $f^{(4)}(x) = \cos x$.

- 1. terim: $f(0) = \cos 0 = 1$
- 2. terim: $f'(0)(x - 0) = 0 \cdot x = 0$
- 3. terim: $\dfrac{f''(0)(x - 0)^2}{2!} = \dfrac{-1 \cdot x^2}{2} = -\dfrac{x^2}{2}$
- 4. terim: $\dfrac{f'''(0)(x - 0)^3}{3!} = \dfrac{0 \cdot x^3}{6} = 0$
- 5. terim: $\dfrac{f^{(4)}(0)(x - 0)^4}{4!} = \dfrac{1 \cdot x^4}{24} = \dfrac{x^4}{24}$

$$\cos x \approx 1 - \frac{x^2}{2} + \frac{x^4}{24} - \cdots$$

Sıfırdan farklı ilk üç terim $1$, $-\frac{x^2}{2}$ ve $\frac{x^4}{24}$'tür. İkinci terim olan $-\frac{x^2}{2}$ aşağı bakan bir paraboldür. Hoca terimlerin işaretleri bir kenara bırakılırsa $\frac{x^{n-1}}{(n-1)!}$ biçiminde bir düzenle ilerlediğini, işaretlerin ise artı ve eksi olarak değiştiğini belirtti. Bu terimler toplandıkça kosinüs eğrisine yakın bir sonuç elde edilir.

Hoca bu işleme **ayrıştırma (decomposition)** dendiğini ve özellikle Fourier dönüşümü ile Fourier serilerinde çok kullanılacağını vurguladı. Ses ya da görüntü gibi herhangi bir işaret, bilinen en basit temel işaretler cinsinden yazılabilirse analizi kolaylaşır. Hocaya göre en temel işaret kosinüstür; sinüs, kosinüse 90° faz eklenerek elde edilir.

### 9.6 Genel formül ve derece kavramı

"Üçüncü dereceden Taylor polinomu" $x^3$'lü terime kadar, "dördüncü dereceden Taylor polinomu" $x^4$'lü terime kadar açılım demektir. Maclaurin için de aynı şey söylenir. Genel formül:

$$\sum_{n=0}^{\infty} \frac{f^{(n)}(x_0)}{n!}(x - x_0)^n$$

Slaytlarda $x = 4$ ve $x = 2$ noktalarındaki Taylor serileri ile ikinci dereceden Taylor polinomu örnekleri de vardı; hepsi aynı formüle yerine koyarak bulunur. <!-- BELİRSİZ: Bu ek slayt örneklerinin fonksiyonları ekranda görülemedi. -->

### 9.7 Kesme hatası

$e^x$'in Maclaurin açılımı (ekrandan, 01:55:00):

$$e^x = 1 + x + \frac{x^2}{2} + \frac{x^3}{6} + \frac{x^4}{24} + \frac{x^5}{120} + \cdots$$

İlk birkaç terim alınarak hesaplanan değer "hesaplanan değer"dir. $e^x$'in gerçek değeri terimlerin tamamının toplamıdır. Kesilen kısım **kesme hatası**dır. Hesaplanan değerle kesme hatası arasında bir oran vardır. Örneğin hesaplanan değer gerçek değerin %95'ine ulaştıysa ve bu, problemin hassasiyeti ve doğruluğu için yeterliyse kesme hatası ihmal edilebilir (negligible).

**Soru:** Kesme hatasının bir kıstası var mıdır, bir bilgisayarcı olarak seriyi nerede kesmeliyiz? **Cevap:** Öğrenci, çözülen problemin hassasiyetine göre değiştiğini söyledi; hoca bunu onayladı. Beklentimize göre değişir. Örneğin müzik üzerinde bir analiz yapılıyorsa ve kulak %95 ile %90 hassasiyet arasındaki farkı algılamıyorsa %90 kullanmak daha iyidir, çünkü her terim hesaplama karmaşıklığını (computational complexity) artırır.

Kodla düşünüldüğünde her terim için döngü bir tur daha döner. Her turda $x$'in kuvvetini ve faktöriyeli baştan hesaplamak iyi bir algoritma değildir; $x^2$ bir yerde saklanıp $x^3$'ü bulmak için kullanılabilir. Bu yük ya algoritmik bir iyileştirmeyle ya da sayısal analizdeki hassasiyet seçimiyle azaltılır.

### 9.8 Örnek: $e^{1,5}$'in 3. dereceden Maclaurin açılımıyla hesabı

Soru: $e^{1,5}$ değerini 3. dereceden Maclaurin seri açılımını yaparak hesaplayınız (ekrandan, 01:55:00).

3. dereceden açılım $x^3$'lü terime kadar gider:

$$S = 1 + x + \frac{x^2}{2} + \frac{x^3}{6}$$

$x = 1,5$ için (ara adım eklendi):

- $1$
- $x = 1,5$
- $\frac{x^2}{2} = \frac{2,25}{2} = 1,125$
- $\frac{x^3}{6} = \frac{3,375}{6} = 0,5625$

$$S = 1 + 1,5 + 1,125 + 0,5625 = 4,1875$$

Gerçek değer hesap makinesiyle $e^{1,5} \approx 4,4817$ bulunur. Kesme hatası:

$$|e^{1,5} - S| \approx 4,4817 - 4,1875 = 0,2942$$

Sayısal sonuçlar python ile kontrol edildi.

### 9.9 Örnek: dördüncü dereceden polinomun Taylor açılımı

Hoca, $x_0 = 0$'dan başlanarak ve $h = 1$ alınarak $f(1)$ değerinin 4. dereceye kadar Taylor açılımıyla yaklaşık hesaplandığı bir örnek gösterdi. Fonksiyon 4. dereceden bir polinomdu. $f(0) = 1,2$ idi ve 1. dereceden açılımla $1,2 - 0,25 = 0,95$ bulundu.

<!-- BELİRSİZ: Polinomun katsayıları ekranda görülemedi; altyazı bozuk ("X üzeri 4, X yukarı, 20, X artı 1"). Verilen ara değerler büyük olasılıkla f(x) = -0,1x^4 - 0,15x^3 - 0,5x^2 - 0,25x + 1,2 polinomuna aittir. -->

Fonksiyon büyük olasılıkla $f(x) = -0,1x^4 - 0,15x^3 - 0,5x^2 - 0,25x + 1,2$'dir; gerçek değer $f(1) = 0,2$ olur. Bu polinom için açılım derecesi arttıkça yaklaşım şöyle gider (python ile hesaplandı):

| Derece | Yaklaşık $f(1)$ | Kesme hatası |
|---|---|---|
| 0 | 1,2 | −1,0 |
| 1 | 0,95 | −0,75 |
| 2 | 0,45 | −0,25 |
| 3 | 0,3 | −0,1 |
| 4 | 0,2 | 0 |

Hocanın vurguladığı nokta şudur: terim sayısı arttıkça fark sürekli azalır. Fonksiyonun kendisi en çok $x^4$ içerdiği için 4. dereceye gelindiğinde hata sıfır olur; daha ileri açılım yapılamaz, çünkü sonraki türevler sıfırdır.

### 9.10 Örnek: $\cos(\pi/5)$

Ardından $\cos(\pi/5)$ değeri 4. dereceye kadar Maclaurin açılımıyla hesaplandı. 4. dereceye kadar beş terim vardır:

$$\cos x \approx 1 + 0 - \frac{x^2}{2} + 0 + \frac{x^4}{24}$$

Bu sefer 4. derece fonksiyonun bütün durumlarını ifade etmez; hata illaki olur ve sıfır olmaz. Önceki örnekte hata sıfır olabiliyordu, çünkü fonksiyon 4. dereceden bir polinomdu. <!-- BELİRSİZ: Slayttaki sayısal sonuçlar ekranda görülemedi. --> Python ile hesaplandığında $x = \pi/5 \approx 0,6283$ için yaklaşık değer $0,809102$, gerçek değer $0,809017$, fark yaklaşık $-8,5 \cdot 10^{-5}$'tir.

> **Hocanın vurguladığı soru tipi:** Bir fonksiyonun Taylor ya da Maclaurin serisini açın, beş terim ilerleyin ve beş terim sonunda oluşan kesme hatasını hesaplayın. Bunun kodu da yazılabilir.

## 10. Bağıl hata, mutlak hata ve yuvarlama hatası

### 10.1 Bağıl hata

Gerçek değer ve hesaplanan değer biliniyorsa (ekrandan, 02:00:00):

$$\text{Bağıl hata} = \frac{\text{Gerçek değer} - \text{Hesaplanan değer}}{\text{Gerçek değer}}$$

Bağıl hatanın küçük olması hedeflenir. İşaret yön bilgisini, büyüklük ise oranı gösterir. Örneğin 8 beklenirken 10 bulunduysa $\frac{8 - 10}{8} = -0,25$ olur; eksi işaret beklenenden fazla bir sonuç tahmin edildiğini gösterir.

**Model örneği:** Elde bir veri seti var: 1 girince 1, 2 girince 8, 3 girince 27, 5 girince 125 çıkıyor. Yani arkada $x^3$ var, ama bunu henüz bilmiyoruz. İnterpolasyon, regresyon ya da yapay sinir ağı gibi bir yöntemle bir model kuruldu. Bu model 2 girişine 6 üretti. Gerçek değer $2^3 = 8$ olduğundan:

$$\text{Bağıl hata} = \frac{8 - 6}{8} = 0,25$$

Yani %25'lik bir hata vardır ve beklenenden daha az bir sonuç gelmiştir. Artı ve eksinin anlamı "az mı, çok mu bekliyorduk" bakışına göre yorumlanır.

**$e$ sayısı örneği:** $e$ sayısının yaklaşık değeri 2,718 olarak kullanılmaktadır. Bu yaklaşık değer hesabındaki bağıl hata nedir?

$$\frac{e - 2,718}{e} \approx 1,03 \cdot 10^{-4}$$

Bu yaklaşık $0,0001$ mertebesinde bir bağıl hatadır. Python ile hesaplanan değer $1,0368 \cdot 10^{-4}$'tür; derste verilen $1,03 \cdot 10^{-4}$ bu değerin kesilmiş hâlidir.

### 10.2 Hesaplanan değerin mertebesi

Bağıl hatada hesaplanan değerin mertebesi önemlidir. 1 cm'lik bir hata 100 m için önemsizken 10 cm için önemlidir (ekrandan, 02:15:00). Hoca bunu kumaş ile altın kesme benzetmesiyle açıkladı: kumaşı 1 cm fazla kesmek önemsizdir, ama altını 1 mm fazla kesmenin anlamı çok farklıdır.

**Köprü ve perçin örneği:** Bir köprü ve perçinin uzunluklarını ölçmekle görevlendirildiğinizi ve bunları sırasıyla 9999 cm ve 9 cm olarak ölçtüğünüzü kabul edin. Gerçek değerler sırasıyla 10000 cm ve 10 cm ise her iki durum için (a) gerçek hatayı ve (b) bağıl hatayı yüzdesel olarak hesaplayınız (ekrandan, 02:15:00).

a) Gerçek hata:

- Köprü: $e_g = 10000 - 9999 = 1$ cm
- Perçin: $e_g = 10 - 9 = 1$ cm

b) Bağıl hata:

- Köprü: $e_b = \frac{1}{10000} \cdot 100 = \%0,01$
- Perçin: $e_b = \frac{1}{10} \cdot 100 = \%10$

İki durumda da gerçek hata 1 cm'dir, ama "ikisinin hatası aynı" denemez. Bağıl hata bu yüzden daha önemlidir.

> **Ders sonrası not:** Slaytta perçin için $e_b = (1 - 9) \cdot 100$ yazılmıştı. Hoca da fark ettiği gibi doğrusu $\frac{1}{10} \cdot 100 = \%10$'dur.

Hoca, sorularda türev bilgisinin test edilmeyeceğini, türevi kolay bulunan fonksiyonların seçileceğini belirtti. Tipik bir soru, bir ölçüm sonucunda ya da bir fonksiyonun Taylor açılımında belli adım ilerledikten sonra gerçek hatayı ve bağıl hatayı bulmaktır.

### 10.3 Mutlak hata

Mutlak hata, bağıl hatanın bir anlamda mutlak değeridir; işaret bilgisi kaldırılır.

**Örnek:** $f(x) = x^2 - 3x$ denklemi veriliyor. $x = 2$ değerini bu fonksiyona koyup hesaplayan biri sonucu 10 buluyor. Bu işlemdeki mutlak hata nedir? (ekrandan, 02:25:00)

- Gerçek değer: $f(2) = 4 - 6 = -2$
- Hesaplanan değer: $f(2) = 10$

$$\text{Mutlak hata} = \left| \frac{-2 - 10}{-2} \right| = \left| \frac{-12}{-2} \right| = 6$$

Hoca mutlak hatanın bağıl hata üzerinden değil, doğrudan gerçek hata üzerinden de tanımlandığını ekledi:

$$\text{Mutlak hata} = |x_{\text{gerçek}} - x_{\text{hesaplanan}}| = |x_{\text{hesaplanan}} - x_{\text{gerçek}}|$$

Örneğin 3 beklenirken 8 geldiyse "−5'lik hata" değil, "5 birimlik hata" denir.

> **Ders sonrası not:** Yaygın terminolojide $|x_{\text{gerçek}} - x_{\text{hesaplanan}}|$ mutlak hata, $\left|\frac{x_{\text{gerçek}} - x_{\text{hesaplanan}}}{x_{\text{gerçek}}}\right|$ ise mutlak bağıl hata diye adlandırılır. Bu tanımla örnekteki mutlak hata $|-2 - 10| = 12$, mutlak bağıl hata 6 (yani %600) olur.

### 10.4 Yuvarlama hatası

Yuvarlama hatası, gerçek değerden yuvarlama sonrası oluşan değerin farkıdır. Örneğin virgülden sonra 2 basamak isteniyorsa sayı kesilerek $27,35$, yuvarlanarak $27,36$ elde edilebilir. Gerçek değerden yuvarlanmış değer çıkarılınca yuvarlama hatası bulunur. Derste virgülden sonra 3 basamağa yuvarlama yapılan bir alıştırma da hızlıca çözüldü. <!-- BELİRSİZ: 27,35 örneğinin özgün sayısı ve 3 basamaklı yuvarlama alıştırmasındaki sayılar ekranda görülemedi; altyazıda yalnız "352", "0,24", "176" gibi parçalar var. -->

**Soru:** Yanlış ile hata arasındaki fark neydi? **Cevap:** Yanlış, bir şeyin farklı yorumlanmasıdır; kasıtlı olabilir ya da olmayabilir. Ortada bir hesaplama yoktur: sayıyı yanlış okumak, klavyeye yanlış aktarmak, tablodaki satır ve sütunları karıştırmak gibi. Hata ise hesaplamanın doğal sonucudur. Doğru bir algoritmada hata normaldir, yanlış kabul edilmez.

## 11. Serilerin kullanımı: ayrıştırma, Fourier ve örnekleme

**Soru:** Taylor-Maclaurin serileri nerede kullanılır? **Cevap:** Bu tür seriler, karmaşık bir fonksiyonu daha basit, bilinen fonksiyonlar ya da elemanlar cinsinden yazmak için kullanılır. Örneğin $\cos x$'in değerini bulmak için ya bir tabloya bakmak ya da birim çember ve üçgen bilgisi kullanmak gerekir. Oysa $1$, $\frac{x^2}{2}$, $\frac{x^4}{24}$ gibi terimlerin değeri $x$ yerine konarak kolayca bulunur. Ayrıştırma bu kolaylığı sağlar. Ayrıca anlam çıkarmayı da sağlar: bir sinyal analiz edildiğinde en baskın frekansın hangisi olduğu ya da işaretin ilk %90'ını hangi frekansların oluşturduğu görülebilir.

### 11.1 DTMF örneği

Hoca telefon tuşlarına basarak her tuşun farklı bir ton ürettiğini dinletti. Buna DTMF (Dual Tone Multi Frequency) denir. Bütün telefon tuşları iki sinüzoidin toplamı olarak kodlanmıştır (ekrandan, 02:20:00):

| | 1209 Hz | 1336 Hz | 1477 Hz | 1633 Hz |
|---|---|---|---|---|
| 697 Hz | 1 | 2 | 3 | A |
| 770 Hz | 4 | 5 | 6 | B |
| 852 Hz | 7 | 8 | 9 | C |
| 941 Hz | * | 0 | # | D |

Örneğin 5 tuşu, 770 Hz'lik bir sinüs ile 1336 Hz'lik bir sinüsün toplamıdır. Bir ses kaydından hangi tuşa basıldığını bulmak için sesin ayrıştırılması gerekir; bu Fourier serileriyle yapılır. Arkasındaki integral gibi daha ciddi matematik sonraki dönemlerde görülecektir. Seslerden duygu analizi gibi uygulamalarda da önce sesin analiz edilmesi gerekir. Serilerin nihai amacı, karmaşık bir veriyi, işareti ya da fonksiyonu belli bir hata karşılığında daha basit fonksiyonlar cinsinden yazmaktır.

### 11.2 Örnekleme

**Soru:** Analog bir dalgayı dijitale çevirirken alınması gereken örnek sayısını belirlemek için kabul edilebilir hata Taylor-Maclaurin ile mi bulunur? **Cevap:** Hayır, örneklemede bu seriler kullanılmaz. Önce frekans analizi yapılır ve işaretin içindeki en yüksek frekans bileşeni bulunur. Örnekleme, bu en yüksek frekansın en az 2 katı hızla yapılır.

İnsan kulağının duyma aralığı 20 Hz ile 20 kHz arası kabul edilir. 20 kHz'in en az 2 katı 40 kHz'tir; yani işareti geri dönüştürülebilir biçimde saklamak için saniyede en az 40000 örnek almak gerekir. Hoca, kaliteli müzik kayıtlarında 4 dakikalık bir parçanın on milyonlarca örnekten oluşan bir dizi olduğunu belirtti.

> **Ders sonrası not:** Hoca 40 kHz'i CD kalitesi olarak anlattı. CD ses kaydında örnekleme frekansı büyük olasılıkla 44,1 kHz'tir; DVD ve stüdyo kayıtlarında 48 kHz ve üstü kullanılır. 44,1 kHz ile 4 dakikalık tek kanallı bir kayıt yaklaşık 10,6 milyon, stereo kayıt yaklaşık 21 milyon örnek içerir.

Hoca, ders kayıtlarını 2 kat hızda dinlemenin mümkün olduğunu, ama bir müziği 2 kat hızda dinlemenin anlaşılmaz olduğunu söyledi ve bunu örnekleme ve frekans kavramlarıyla ilişkilendirdi: hız artınca frekanslar değişir ve kulak bazı tonları ayırt edemez hâle gelir. <!-- BELİRSİZ: Hocanın bu açıklamadaki konuşma ve müzik frekans aralıklarıyla ilgili ifadeleri altyazıda tutarsız. -->

> **Ek bilgi (derste anlatılmadı):** En yüksek frekansın en az iki katıyla örnekleme kuralı Nyquist-Shannon örnekleme teoremi olarak bilinir. Bu sınırın altında örnekleme yapılırsa yüksek frekanslar düşük frekanslar gibi görünür; buna örtüşme (aliasing) denir.

## 12. MATLAB ve Python ile sayısal hesaplama

Taylor ve Maclaurin serileri için herhangi bir programlama dilinde, Excel'de ya da hesap makinesinde hesap yapılabilir. Ama bunlar algoritmik olarak iyileştirme bekleyen problemlerdir. İyi algoritmalar daha önce kodlanmış ve hazır kütüphaneler hâline getirilmiştir. En yaygın kullanılanları MATLAB ve Python'dur.

### 12.1 MATLAB ve vektör işlemleri

MATLAB günümüzde bir programlama dili olarak kabul edilir. Yorumlanan (interpreted) bir dildir ve matris tabanlıdır: her değişken arka planda bir matris olarak saklanır. Bunun sebebi günümüz işlemcilerinin matris ve vektör işlemlerini paralel yapabilmesidir.

Örneğin 100 elemanlı iki dizi toplanacaksa, klasik yöntem başlangıcı, bitişi ve adım sayısı belli bir `for` döngüsüdür. Günümüz işlemcileri ise iki vektörü alıp elemanlarını karşılıklı olarak tek adımda toplayabilir. Hoca bunu saat çevrimi (clock cycle) ile açıkladı: işlemci belli bir frekansla (örneğin 4,9 GHz) sinyal üretir ve her sinyalde bir işlem adımı ya da bir yazmaca (register) değer aktarımı yapılır. Günümüz işlemcilerinde bu mekanizma birden fazladır ve paralel işlem (parallel processing) sayesinde $n$ adımlık bir iş tek adıma indirilebilir. Oyun motorları gibi etkileşimi yüksek uygulamalarda güçlü işlemcilerin ve grafik işlemcilerinin vektörel işlem yapabilmesi bu yüzden önemlidir.

### 12.2 Yapay sinir ağı örneği

Hoca MATLAB Online'da bir sinüs fonksiyonunu tahmin etmeyi öğrenen basit bir yapay sinir ağı kodunu çalıştırdı (ekrandan, 02:35:00). `start.m` dosyası ağırlıkları (`w1`, `w2`), eğilimleri (`b1`, `b2`) ve öğrenme oranını (`alfa = 0.1`) atıyor; gizli katmanda `logsig`, çıkışta `purelin` (yani $y = x$) fonksiyonu kullanıyor; hatayı `error = data(i,2) - output2` ile hesaplayıp ağırlıkları geri yayılımla güncelliyor. `iteratif.m` ise belli bir hataya ulaşana kadar örnekler üzerinden tekrar tekrar dönüyor: 20 örnek varsa 21. örneğe ulaşıldığında başa dönülüyor. Yapay sinir ağlarının çalışma mantığı budur; örnekler sürekli verilir ve sistem kendini sürekli günceller.

Test sonucunda hedef eğri (kırmızı) ile ağın öğrendiği eğri (mavi) aynı grafikte çizildi. Hata çok yüksek bir değerden başlayıp iterasyonlar boyunca çok küçük değerlere indi. Hoca aynı kodun C'de de yazılabileceğini, MATLAB'in bu örnekteki avantajının grafik çizdirmek olduğunu söyledi.

### 12.3 MATLAB dokümantasyonu: interpolasyon ve eğri uydurma

MATLAB'in yardım ve dokümantasyon sayfaları konuları örnekleriyle anlatır. İnterpolasyon sayfasında, belli veri noktalarından geçen bir eğri ya da yüzey uydurularak tahmin yapıldığı görülür. Yöntemler arasında doğrusal interpolasyon (iki noktası bilinen doğru denkleminin genelleştirilmesi), en yakın komşu (nearest neighbor) ve çok kullanılan kübik spline vardır. Bir polinom eğri uydurma örneğinde nüfus sayımı verisine farklı dereceden polinomlar uyduruluyor ve artıklar (residual) ile hatalar inceleniyordu (ekrandan, 02:40:00). Hoca bunun interpolasyondan çok regresyon gibi çalıştığını belirtti.

Hoca, çalışma sorusu isteyenler için şunu önerdi: MATLAB'de bir fonksiyon (örneğin $x^2 + 3x - 5$) metin olarak verildiğinde köklerini bulan fonksiyonlar vardır; bunun benzerini C'de yazmaya çalışmak iyi bir alıştırmadır.

### 12.4 Python kitabı

MATLAB ücretlidir. Hoca daha genel kullanımı olan Python'u tavsiye etti ve Berkeley Üniversitesi'nin çevrimiçi yayımlanmış, sayısal yöntemleri Python ile anlatan kitabını tanıttı. Kitap temel programlamadan (döngüler, Matplotlib ile grafik) başlar; sayısal türev ve sayısal integral (Riemann integrali, yamuk ve Simpson kuralları) gibi konuların teorisini özetleyip uygulamasını gösterir. Kübik spline interpolasyonu örneğinde $x = 0, 1, 2$ için $y = 1, 3, 2$ verisinden parça parça üçüncü dereceden eğriler üretilir; 0-1 ve 1-2 aralıkları için ayrı denklemler bulunur. Bu bulunan parçalı fonksiyon, dersin başında konuşulan "kara kutunun içindeki model"dir.

### 12.5 $e^x$'in Maclaurin yaklaşımının MATLAB'de çizimi

Hoca $e^x$ ile ilk dört Maclaurin teriminin toplamını MATLAB'de karşılaştırdı (ekrandan, 02:50:00). Komutlar:

```matlab
clear
X = 1:0.1:10;          % 1'den 10'a 0.1 adımla vektör
Y = exp(X);            % gerçek değer
plot(Y)
y1 = 1;
y2 = X;
y3 = (X.*X)/2;         % eleman eleman çarpım
y4 = (X.*X.*X)/6;
yy = y1 + y2 + y3 + y4;
plot(Y)
hold on
plot(yy, 'r')          % yaklaşımı kırmızı çiz
```

Küçük `x` ile yazılan ilk denemeler "tanımsız değişken" hatası verdi; MATLAB büyük ve küçük harfe duyarlıdır. `.*` operatörü vektörlerde eleman eleman çarpım yapar. Grafikte iki eğri arasında belirgin bir fark görüldü. Hoca terim sayısı bir döngüyle artırılırsa yaklaşımın $e^x$'e yaklaşacağını söyledi. Ayrıca MATLAB'in sembolik kütüphanesiyle $x$ sembolik değişken olarak tanımlanıp terimlerin sembolik hesaplanabileceğini gösterdi.

> **Ders sonrası not:** Hoca farkın kodda bir hatadan kaynaklanmış olabileceğini söyledi. Ekrandaki kod doğrudur. Fark, $x$ aralığı 10'a kadar uzandığı için kesme hatasının büyümesinden doğar: $x = 10$'da $e^{10} \approx 22026$ iken ilk dört terimin toplamı yaklaşık $227,7$'dir (python ile kontrol edildi). Maclaurin açılımı $x = 0$ çevresinde iyi yaklaşır, uzaklaştıkça daha çok terim gerekir.

Ders sonunda bir öğrenci aynı terimleri Desmos'ta çizdirerek ekranında paylaştı; $e^x$ eğrisi ile terimlerin toplamı karşılaştırıldı.

> **Hocanın vurgusu:** MATLAB ve Python'un gösterilme amacı birinci sınıf öğrencilerinin bu dilleri öğrenmesi değildir. Amaç, derste görülen teorik kısımların nasıl uygulandığını görmek ve ilginç örnekleri C'ye uyarlamaya çalışmaktır. Fourier serilerinde de herhangi bir sinyal verip seriye açarak benzer uygulamalar yapılacaktır.

> **Ek bilgi (derste anlatılmadı):** MATLAB'de `X*X` matris çarpımıdır ve $1 \times n$ boyutlu iki vektör için boyut hatası verir; `X.*X` ise eleman eleman çarpımdır. Aynı şekilde `X.^3` ile eleman eleman üs alınabilir.

## Örnek Sorular

**1. (derste sözlü, 00:16:35)** $\sqrt{17}$ değerini nasıl bulursunuz?

$4^2 = 16 < 17 < 25 = 5^2$ olduğundan kök 4 ile 5 arasındadır. Bu aralıkta adım adım ya da ikili aramayla değerler denenir, karesi alınıp 17 ile farkına bakılır. Fark yeterince küçülünce durulur. Sonuç irrasyonel olduğundan belli bir hassasiyette kesilir.

**2. (derste sözlü, 00:31:56)** 4786 sayısını Roma rakamıyla yazınız.

> **Çözüm (derste verilmedi):** $4786 = 4000 + 700 + 80 + 6$. Standart Roma rakamları 3999'a kadar tanımlıdır; 4000 için yaygın bir yol M'yi dört kez yazmaktır: MMMM + DCC + LXXX + VI = MMMMDCCLXXXVI.

**3. (ekrandan, 00:30:00)** $(1001110101)_2$ sayısını 4'lük, 8'lik ve 16'lık tabana çeviriniz.

Sağdan ikişerli gruplama: $10\,01\,11\,01\,01 \to (21311)_4$. Üçerli: $1\,001\,110\,101 \to (1165)_8$. Dörderli: $10\,0111\,0101 \to (275)_{16}$. Onluk karşılığı 629'dur.

**4. (ekrandan, 00:50:00)** Aşağıdaki sayıları 3 anlamlı basamak (3S) ve 3 ondalık basamakla (3D) kesiniz ve yuvarlayınız: $34,78219$; $3,478219$; $0,3478219$; $0,03478219$.

Çözüm 5.1'deki tablodadır (ekrandan, 01:05:00). Son satırın 3S sütunları için 5.2'deki ders sonrası nota bakınız ($0,0347$ ve $0,0348$).

**5. (ekrandan, 01:20:00)** $12,35$; $0,80059$; $296,844$; $0,00519$ sayılarının kayan noktalı gösterimi nedir?

$0,1235 \cdot 10^2$; $0,80059 \cdot 10^0$; $0,296844 \cdot 10^3$; $0,519 \cdot 10^{-2}$.

**6. (ekrandan, 01:30:00)** $3,12 \cdot 10^1 + 4,26 \cdot 10^1$, $4,27 \cdot 10^1 \times 3,68 \cdot 10^2$ ve $\frac{4,27 \cdot 10^1}{3,68 \cdot 10^2}$ işlemlerini yapıp sonucu normalize biçimde yazınız.

$0,738 \cdot 10^2$; $0,157136 \cdot 10^4$; $0,11603 \cdot 10^0$.

**7. (ekrandan, 01:25:00)** 1000 kişilik bir testte pozitif denen 700 kişiden 600'ü, negatif denen 300 kişiden 250'si doğru teşhis edilmiştir. Doğruluk oranı nedir?

$\frac{600 + 250}{1000} = 0,85$.

**8. (ekrandan, 01:45:00)** $f(x) = e^x$'in $x = 1$ noktasındaki Taylor açılımının ilk dört terimini yazınız.

$e + e(x - 1) + \frac{e(x - 1)^2}{2} + \frac{e(x - 1)^3}{6}$ (ayrıntı 9.4'te).

**9. (ekrandan, 01:50:00)** $f(x) = \cos x$'in Maclaurin açılımının sıfırdan farklı ilk 3 terimini bulunuz.

$1 - \frac{x^2}{2} + \frac{x^4}{24}$ (ayrıntı 9.5'te).

**10. (ekrandan, 01:55:00)** $e^{1,5}$ değerini 3. dereceden Maclaurin seri açılımını yaparak hesaplayınız.

$1 + 1,5 + 1,125 + 0,5625 = 4,1875$. Gerçek değer $\approx 4,4817$, kesme hatası $\approx 0,2942$.

**11. (derste sözlü, 01:58:18)** $\cos(\pi/5)$ değerini 4. dereceye kadar Maclaurin açılımıyla hesaplayınız ve hatayı bulunuz.

> **Çözüm (derste verilmedi):** $x = \pi/5 \approx 0,628319$ için $1 - \frac{x^2}{2} + \frac{x^4}{24} \approx 0,809102$. Gerçek değer $\cos(\pi/5) \approx 0,809017$. Kesme hatası $0,809017 - 0,809102 \approx -8,5 \cdot 10^{-5}$ (python ile hesaplandı).

**12. (derste sözlü, 02:00:47)** Bir model 2 girişi için 6 üretiyor; gerçek fonksiyon $x^3$'tür. Bağıl hata nedir?

$\frac{8 - 6}{8} = 0,25$, yani %25.

**13. (derste sözlü, 02:02:40)** $e$ sayısının yaklaşık değeri 2,718 olarak kullanılmaktadır. Bu yaklaşık değer hesabındaki bağıl hata nedir?

$\frac{e - 2,718}{e} \approx 1,04 \cdot 10^{-4}$ (derste kesilmiş hâliyle $1,03 \cdot 10^{-4}$ verildi).

**14. (ekrandan, 02:15:00)** Köprü ve perçin 9999 cm ve 9 cm ölçülmüş, gerçek değerler 10000 cm ve 10 cm'dir. Gerçek hatayı ve yüzde bağıl hatayı bulunuz.

Gerçek hata ikisinde de 1 cm. Bağıl hata köprü için %0,01, perçin için %10.

**15. (ekrandan, 02:25:00)** $f(x) = x^2 - 3x$ için $x = 2$'yi fonksiyona koyan biri sonucu 10 buluyor. Mutlak hata nedir?

Gerçek değer $-2$. Derste $\left|\frac{-2 - 10}{-2}\right| = 6$ bulundu. $|x_g - x_h|$ tanımıyla mutlak hata 12'dir (10.3'teki nota bakınız).

**16. (derste sözlü, 02:20:46)** İnsan kulağının duyabildiği en yüksek frekans 20 kHz ise ses en az hangi hızla örneklenmelidir?

En yüksek frekansın en az 2 katı: 40 kHz, yani saniyede en az 40000 örnek.

## Dersin Toparlaması

Bu derste sayısal analizin temel yapı taşları işlendi. Sayıların farklı tabanlarda nasıl gösterildiği, anlamlı basamak kavramı ve kayan noktalı normalize gösterim ele alındı. Bir sayının basamakları kesme ya da yuvarlama ile azaltıldığında ortaya çıkan fark, sayısal hesaplamadaki ilk hata kaynağı olarak tanıtıldı. Ardından doğruluk ile hassaslık, hata ile yanlış ayrımı yapıldı ve sayısal analizdeki dört hata türü (kesme, bağıl, mutlak, yuvarlama) örneklerle hesaplandı.

Dersin merkezinde Taylor ve Maclaurin serileri vardı. Sonsuz kez türevlenebilen bir fonksiyon bu serilerle basit terimlerin toplamı olarak yazılır. Seri sonlu sayıda terimde kesildiğinde kesme hatası oluşur ve nerede durulacağı, hassasiyet beklentisi ile hesaplama yükü arasındaki dengeye göre seçilir. Aynı ayrıştırma fikri Fourier serilerinde, DTMF gibi işaret analizi uygulamalarında ve örnekleme kuralında karşımıza çıkar. Son olarak MATLAB ve Python'da bu kavramların uygulanması gösterildi. Bir sonraki derste yeni bir slayt ile yeni konuya geçilecek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
