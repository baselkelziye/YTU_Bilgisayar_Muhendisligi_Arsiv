# Ders 4 Genişletilmiş Notu: Destek Vektör Makineleri (SVM) ve Yapay Sinir Ağları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Önceki Dersin Tekrarı: Naive Bayes
- 2. SVM'in Temel Fikri: Doğrusal Ayırıcı
- 3. Hangi Doğru? Ayırıcı Seçimi Üzerine Tartışma
- 4. Destek Vektörleri ve Maksimum Marjin
- 5. Esnek Marjin (Soft Margin) SVM
- 6. Kernel Yöntemi
- 7. Sık Kullanılan Kerneller ve Kernel Birleştirme
- 8. SVM Hiperparametreleri: C ve Gamma
- 9. Hiperparametre Ayarı: Eğitim, Doğrulama ve Test
- 10. Çok Sınıflı SVM: Bire Karşı Hepsi
- 11. SVM'in Genel Değerlendirmesi
- 12. Yapay Sinir Ağları ve Türleri
- 13. Yapay Nöron ve Lojistik Regresyon
- 14. Öğrenme: İleri Besleme, Maliyet ve Geri Yayılım
- 15. Gradyan İnişi Türleri
- 16. Bias, Nöron Sayısı ve Aşırı Öğrenme
- 17. Aktivasyon Fonksiyonları, Kayıp Fonksiyonları ve Dropout
- 18. Yapay Sinir Ağlarının Değerlendirmesi
- 19. Derin Öğrenme mi, Klasik Yöntemler mi?
- Örnek Sorular

## 1. Önceki Dersin Tekrarı: Naive Bayes

Ders, sınıflandırma yöntemlerine kaldığı yerden devam etti. Daha önce en yakın komşu algoritması, karar ağaçları ve olasılık temelli yöntemler konuşulmuş, olasılık temelli yöntemlerde Naive Bayes ayrıntılı incelenmişti. Hoca önce Naive Bayes'in nasıl çalıştığını öğrencilere sordu (00:02:10).

**Soru:** Naive Bayes ne yapıyordu, neyi kullanıyordu? **Cevap:** Bayes teoremini kullanır ve özniteliklerin birbirinden bağımsız olduğunu varsayar. Bayes teoremi koşullu olasılığa dayanır. Sınıflandırmada her özniteliğin o sınıf içinde görülme olasılığı, yani koşullu olasılığı hesaplanır. İki olay birbirinden bağımsızsa birlikte görülme olasılıkları olasılıkların çarpımıdır; bu yüzden Naive Bayes koşullu olasılıkları çarpar ve sınıf kararını bu çarpıma göre verir.

Bu dersin konusu yine sınıflandırmadır: önce Destek Vektör Makineleri (Support Vector Machine, SVM), sonra yapay sinir ağları.

## 2. SVM'in Temel Fikri: Doğrusal Ayırıcı

SVM, bu derse kadar konuşulan algoritmalar (karar ağaçları, en yakın komşu, yapay sinir ağları) arasında en yeni olanıdır; 1990'larda yaygınlaşmıştır. Yapay sinir ağlarının karmaşıklığı ve işlemci kapasitesi sorunları nedeniyle yaygın kullanılamadığı yıllarda en başarılı algoritmaların başında geliyordu ve bugün de birçok problemde iyi sonuç vermektedir.

Temel fikir basittir: sınıflandırmayı bir doğrusal ayırıcı ile yapabilir miyiz? İki boyutlu bir düzlemi ikiye bölmek için bir doğru, üç boyutlu bir uzayı bölmek için bir düzlem gerekir. Genel adıyla bu ayırıcıya hiperdüzlem (hyperplane) denir.

Slaytta düzlem bir noktalar kümesi olarak verildi (ekrandan, 00:05:00):

$$\mathbf{p} = \mathbf{a} + s\mathbf{u} + t\mathbf{v}, \qquad (s,t) \in \mathbb{R}$$

Burada $\mathbf{a}$ orijin ile düzlemdeki herhangi bir nokta arasındaki vektördür, $\mathbf{u}$ ve $\mathbf{v}$ düzlemdeki paralel olmayan iki doğrudur. Alternatif gösterim:

$$(\mathbf{p}-\mathbf{a})\cdot\mathbf{n} = 0 \;\Leftrightarrow\; \mathbf{p}\cdot\mathbf{n} = \mathbf{a}\cdot\mathbf{n}$$

Burada $\mathbf{n}$ normal vektördür ve slayttaki nota göre yalnız bu vektör çarpımını bulmak yeterlidir.

### 2.1 Tahtadaki örnek

Hoca Microsoft Whiteboard üzerinde $x_1$, $x_2$ eksenli bir düzleme artı ve eksi sınıflarından noktalar çizdi ve aralarından bir doğru geçirdi (ekrandan, 00:10:00). Sonra sınıfı bilinmeyen yeni bir $x$ noktası ekledi.

**Soru:** Bu $x$ noktasının sınıfını tahmin etmek için eğitim noktalarına yeniden ihtiyaç var mı? **Cevap:** Yok; yalnız doğruyu bilmek yeterlidir. Nokta doğrunun bir tarafındaysa artı, öbür tarafındaysa eksi sınıfındadır.

Demek ki öğrenilen model doğrunun kendisidir. Veri madenciliği ya da makine öğrenmesi açısından öğrenme, bu doğrunun tespit edilmesidir. Bunun bir avantajı vardır: canlı sistemde gelen bir nokta, doğruya göre konumuna bakılarak çok hızlı sınıflandırılır.

## 3. Hangi Doğru? Ayırıcı Seçimi Üzerine Tartışma

İki grubun arasından kaç farklı doğru geçebilir? Öğrencilerin hepsinin tahmin ettiği gibi sonsuz sayıda (00:10:27). Slaytta bu durum şöyle özetlendi: "Training verileri doğrusal olarak ayrılabilirse, perceptronun belirli doğrusal ayırıcıları bulması garanti edilir. Peki hangisi en optimum?" Grafikte kırmızı ve mavi noktaların arasından geçen birkaç farklı doğru gösterildi (ekrandan, 00:25:00).

Doğrunun yerini veri noktalarının belirlemesi gerekir; ama nasıl? Hoca seçenekleri öğrencilerle tartıştı.

- **Hata toplamını en küçük yapmak:** Bir öğrenci noktaların doğruya uzaklığının karelerinin toplamını en küçük yapmayı önerdi. Hoca bunun bir optimizasyon problemi olduğunu, bir uzaklık ölçüsünün en küçük ya da en büyük yapılacağını onayladı; önceki yöntemlerde de hatalar toplamı bir maliyet (cost) fonksiyonu olarak alınıyordu.
- **Sınıf ortalamalarının ortasından geçirmek:** Her sınıfın merkez noktası bulunup doğru iki merkezin ortasından geçirilebilir. Ama aykırı değerler (outlier) varsa merkez kayar; sınıfların dağılım şekli doğrunun yerini çok etkiler ve bazı noktalar yanlış sınıflanır.
- **Medyanların ortasından geçirmek:** Hoca tahtada bir örnek çizerek medyanların da benzer sorun doğurduğunu gösterdi; yine bazı noktalar yanlış tarafta kaldı.
- **Varyansı hesaba katmak:** Bir öğrenci medyanlar arasındaki doğru üzerine izdüşüm alınarak sınıf içi varyansın hesaplanmasını önerdi. Hoca bunun da olabileceğini, ama varyansı büyük olan sınıfın doğruyu kendine çekeceğini, yani bir yanlılık ekleyeceğini söyledi.
- **Eğimi veriden öğrenmek:** $y = ax + b$ gibi bir doğrunun eğimi veriden öğrenilebilir; ama tek sınıf olsaydı bu işe yarardı, burada iki sınıf vardır ve eğimi hangi noktaların belirleyeceği sorusu açıkta kalır.

## 4. Destek Vektörleri ve Maksimum Marjin

Hoca tahtaya yeni bir veri çizdi ve şunu sordu: doğrunun konumuna doğruya yakın noktaların mı yoksa uzak noktaların mı etkisi olmalı (00:19:52)? Cevap: yakın noktaların. Doğrunun öbür tarafı başka bir sınıftır; belirsizlik yaratan, sınıfın diğer sınıfa geçtiği yerdeki noktalardır. Sınıfın içindeki ya da uzak köşesindeki bir noktanın doğrunun geçeceği yere etkisi yoktur.

Bu uç noktalara destek vektörleri (support vectors) denir (ekrandan, 00:20:00; tahtada bu noktalar daire içine alındı). Algoritmanın adı da buradan gelir. İki taraftaki destek vektörlerinden geçen birer sınır çizilir ve ayırıcı, bu iki sınır arasındaki mesafe en büyük olacak şekilde seçilir. Bu koşulu sağlayan yalnız bir doğru vardır.

Neden en büyük mesafe? Ayırıcı artılara doğru kaymış olsaydı, ortaya yakın bazı artılar test anında eksi diye sınıflanırdı. Eksilere doğru kaymış olsaydı, ortaya yakın eksiler artı diye sınıflanırdı. İki tarafa da en uzak olan doğru bu hatayı en aza indirir ve tek bir çözüm verir. Bu, en geniş doğrusal ayırmayı yapan doğrudur.

> **Ders sonrası not:** Hoca algoritmanın bir Rus bilim insanı tarafından 1990'lar civarında ortaya atıldığını söyledi; altyazıda ad bozuk yazılmıştır. Bu kişi büyük olasılıkla Vladimir Vapnik'tir. Temel fikir büyük olasılıkla 1960'lara uzanır; kernel ve esnek marjinli bugünkü yaygın biçim 1990'larda yayımlanmıştır.

Hoca, derin öğrenme yaygınlaşana kadar SVM'in görüntü işleme gibi birçok problemde en başarılı algoritmalardan biri olduğunu ekledi.

Bir öğrencinin sorusu üzerine, iki taraftaki sınırların her zaman tam paralel olmadığı, veride girip çıkmalar olabileceği ve modelin bunları da öğrenebileceği belirtildi; bu durumda birazdan anlatılacak esnek marjin sürümü kullanılır.

**Soru:** Destek vektörü dediğimiz şey, işaretlenen noktaların kendisi mi, yoksa onların oluşturduğu bir vektör mü? **Cevap:** Noktaların kendisidir. Bir nokta zaten vektörel bir biçimdir; daire içine alınan mavi ve kırmızı noktalar destek vektörleridir ve sayıları çok olabilir.

SVM'in üç anahtar fikri şöyle sayıldı:

- Optimizasyon kullanarak hatayı en aza indiren bir hiperdüzlem bulmak.
- Bunu en geniş marjini sağlayacak şekilde yapmak.
- Veri doğrusal ayrılamıyorsa kernel yöntemini kullanmak.

> **Ek bilgi (derste anlatılmadı):** Ayırıcı $\mathbf{w}\cdot\mathbf{x} + b = 0$ ve sınırlar $\mathbf{w}\cdot\mathbf{x} + b = \pm 1$ olarak yazıldığında iki sınır arasındaki mesafe $2/\|\mathbf{w}\|$ olur. Bu yüzden marjini en büyük yapmak, $\|\mathbf{w}\|$'yi (pratikte $\frac{1}{2}\|\mathbf{w}\|^2$'yi) en küçük yapmakla aynı problemdir.

## 5. Esnek Marjin (Soft Margin) SVM

Bazen bazı artılar eksilere, bazı eksiler artılara çok yakın ya da onların içine girmiş olabilir. Bu durumda doğrusal bir ayırıcı çizmek mümkün değildir. Bunun için bir esneklik tanımlanır; buna soft margin sürümü denir.

Slaytın başlığı "Anahtar Fikir #1: Esnekliğe izin ver: Soft margin SVM"dir (ekrandan, 00:30:00). Şekilde üç paralel doğru vardır: $\mathbf{w}\cdot\mathbf{x}+b = +1$, $\mathbf{w}\cdot\mathbf{x}+b = 0$ ve $\mathbf{w}\cdot\mathbf{x}+b = -1$. Yanlış tarafa geçen dört noktanın sınıra uzaklığı $\xi_1, \xi_2, \xi_3, \xi_4$ olarak işaretlenmiştir. Slayttaki problem:

$$\min_{\mathbf{w},b,\xi} \sum_j \xi_j \qquad \text{koşul: } (\mathbf{w}\cdot\mathbf{x}_j + b)\,y_j \geq 1 - \xi_j, \;\; \forall j, \;\; \xi_j \geq 0$$

$\xi_j$'lere gevşek değişkenler (slack variables) denir. Slayttaki notlar:

- "Yeniden bir doğrusal programlama problemi var ve en verimli çözüm bulunabilir."
- Her veri noktası için: marjin değeri $\geq 1$ ise önemli değil; marjin değeri $< 1$ ise doğrusal ceza uygula.

Hocanın anlatımıyla: belli sayıda eksinin sağa ya da artının sola geçmesi bir hatadır, ama bu kadarını göze alabileceğimizi varsayarız. Karşı tarafa geçmiş bu noktalar görmezden gelinir ya da kabul edilir, destek vektörleri kalan noktalar üzerinden çizilir. Böyle esnetilmeseydi SVM'i bu tür verilerde kullanmak pek mümkün olmazdı.

Hoca slayttaki iki örneği karşılaştırdı. Soldaki veride bir üçgen karşı tarafa geçmiştir; bu nokta gevşek değişken olarak kabul edilip bir doğru çizilebilir. Sağdaki veride ise hiçbir doğru iş görmez.

**Soru:** Sağdaki veri için bir doğru çizilebilir mi? **Cevap:** Çizilemez. Bir öğrenci sohbetten boyut artırmak gerektiğini yazdı; bir başka öğrenci doğru yerine bir eğri, ya da birkaç doğrunun birleşimi gerektiğini söyledi. Hoca, boyut artırılıp üç boyuta çıkılırsa artık doğru değil düzlemle kesilebileceğini ve bunun mümkün olduğunu söyledi. Kernel yöntemi tam olarak bunu yapar.

## 6. Kernel Yöntemi

Slaytın başlığı "Anahtar Fikir #3: Kernel Kullanımı"dır: "Veri doğrusal olarak ayrılmazsa kernel numarası kullanılıp çözüm bulunabilir." Şekilde quadratic kernel ile orijinal $x$-uzayında çizilen doğrusal olmayan bir ayırıcı (yay biçiminde bir eğri) gösterilir (ekrandan, 00:35:00).

### 6.1 Gauss kernel ile dönüşüm

Hoca tahtaya ortada kırmızı noktalar, çevresinde çok sayıda mavi nokta olan bir veri çizdi. Bu veri hiçbir doğruyla ayrılamaz; ancak bir çemberle ayrılabilir, o da doğrusal değildir.

Çözüm için kırmızıların merkezine bir referans noktası seçilir; buna landmark ($l$) denir. Sonra her nokta şu kernel ile dönüştürülür (ekrandan, 00:40:00):

$$K = \frac{1}{e^{\|v-l\|^2/(2\sigma^2)}} = \exp\!\left(-\frac{\|v-l\|^2}{2\sigma^2}\right)$$

Buna Gauss kernel ya da radyal tabanlı fonksiyon (Radial Basis Function, RBF) denir. Her nokta, landmark'a olan uzaklığına göre yeni bir değere dönüşür. $\sigma$ standart sapmadır.

- **Landmark'a çok yakın nokta:** $v$ ile $l$ arasındaki fark sıfıra yaklaşır. Payda $e^0 = 1$ olur, $K = 1/1 = 1$ çıkar. Kırmızı noktaların hepsi tam 1 değil ama 1'e yakın değerler alır.
- **Landmark'tan uzak nokta:** Hoca uzaklığı 5 birim aldı. $5^2 = 25$ büyük bir sayıdır, standart sapma küçükse payda $e^{20}$ gibi çok büyük bir sayı olur ve $K$ sıfıra yaklaşır. Uzaklık biraz artınca bile değer hızla sıfıra iner; mavi noktaların hepsi 0'a yakın değerler alır.

> **Ders sonrası not:** Uzaklık 5 iken üssün 20 olması için $25/(2\sigma^2) = 20$, yani $\sigma \approx 0.79$ gerekir; hocanın verdiği $e^{20}$ kabaca bir örnektir. Örneğin $\sigma = 1$ alınırsa $K = e^{-12.5} \approx 3.7\times10^{-6}$ çıkar; sonuç yine sıfıra çok yakındır (python ile hesaplandı).

Bir öğrenci, böylece verinin bir Gauss eğrisi üzerine eşlendiğini, kırmızıların tepede kaldığını ve yatay olarak kesilebileceğini söyledi; hoca bunu onayladı. Dönüştürülmüş uzayda kırmızılar 1 civarında, maviler 0 civarındadır ve aradan bir doğruyla (iki boyutta) ya da düzlemle bölünebilir. Veri bir üst boyuta taşınmış gibi olur.

Asıl kazanç şudur: boyut artırmak ciddi bir hesaplama maliyeti getirir, ama Gauss kernel ile eşleme yapıldığında boyut gerçekten artırılmadan boyut artırılmış gibi bir etki elde edilir. Yeni bir $x$ noktası geldiğinde kernel ile eşlenir; 0'a yakınsıyorsa dış sınıfa, 1'e yakınsıyorsa iç sınıfa atanır.

### 6.2 Birden çok landmark

Hoca veriyi genişletti: iki ayrı kırmızı öbek, çevrelerinde maviler (ekrandan, 00:50:00).

**Soru:** Bu durumda yaklaşım çalışır mı, ne yapılabilir? **Cevap:** Bir öğrencinin önerdiği gibi birden fazla landmark kullanılır.

İkinci öbeğin merkezine $l_2$ konur, ilk landmark $l_1$ olur. İki kernel tanımlanır:

$$K_1 = \frac{1}{e^{\|u-l_1\|^2/(2\sigma^2)}}, \qquad K_2 = \frac{1}{e^{\|u-l_2\|^2/(2\sigma^2)}}$$

SVM artık $K_1 + K_2$'ye bakar. Hesaplar:

- Mavi bir nokta: iki landmark'a da uzaktır; $K_1 \approx 0$, $K_2 \approx 0$, toplam $\approx 0$.
- İkinci öbekteki kırmızı bir $u$ noktası: $l_1$'e uzaklığı çok büyüktür, payda tahtada $e^{250}$ olarak yazıldı; $K_1 = 1/e^{250} \approx 0$. $l_2$'nin tam yanındadır, $K_2 \approx 1$. Toplam $0 + 1 = 1$ (ekrandan, 00:50:00).

Yani her kırmızı nokta kendi landmark'ından katkı alır, öbüründen almaz; toplamda yine 1'e yakın değerler çıkar. Birden çok kernel bileşeni birleştirildiğinde de aynı mantıkla yukarıdakiler artı, aşağıdakiler eksi diye ayrılır (ekrandan, 00:55:00; tahtada dönüştürülmüş uzayda iki sınıfı ayıran yatay bir çizgi çizildi).

## 7. Sık Kullanılan Kerneller ve Kernel Birleştirme

Tek bir kernel yoktur. Veri yuvarlak, Gauss biçiminde dağılıyorsa Gauss kernel uygundur; polinom biçiminde ya da sinüs-kosinüs gibi dağılıyorsa başka kerneller seçilir. Slayttaki liste (ekrandan, 00:45:00):

- $d$ boyutlu polinomlar: $K(\mathbf{u},\mathbf{v}) = (\mathbf{u}\cdot\mathbf{v})^d$
- $d$'ye kadar boyutlu polinomlar: $K(\mathbf{u},\mathbf{v}) = (\mathbf{u}\cdot\mathbf{v}+1)^d$
- Gaussian kernel: $K(\vec u,\vec v) = \exp\!\left(-\dfrac{\|\vec u-\vec v\|_2^2}{2\sigma^2}\right)$; paydaki terim Öklid uzaklığıdır.
- Sigmoid: $K(\mathbf{u},\mathbf{v}) = \tanh(\eta\,\mathbf{u}\cdot\mathbf{v}+\nu)$
- "Radial basis ve daha birçok kernel çeşidi mevcut. Aktif araştırma alanı."

İki boyutta verinin şekli çizilip kernel seçilebilir, ama üç, dört, beş boyutta bu zordur. Şekil hakkında bir öngörü varsa kernel buna göre seçilir; yoksa farklı kerneller ve farklı dereceler denenir. Hoca ayrıca doğrusal, polinom ve RBF kernellerle elde edilen ayırıcıları karşılaştıran bir görsel gösterdi.

**Soru:** Farklı kernel tipleri birlikte kullanılabilir mi, hepsinin Gauss olması gerekmez mi? **Cevap:** Kullanılabilir, ama genelde verinin dağılımına göre tek bir kernel seçilir. Seçilen kernelin birden çok bileşeni olabilir (örnekteki iki Gauss bileşeni ya da iki farklı polinom gibi).

**Soru:** Kernel sayısı ve kernel tipi gibi değerler parametre midir? **Cevap:** Evet, bunlar hiperparametredir. Model optimize edilirken kernel tipi ve diğer parametreleri hiperparametre olarak belirlenir.

## 8. SVM Hiperparametreleri: C ve Gamma

SVM'i düzenlileştirmek (regularization) için iki önemli parametre daha vardır: cost ($C$) ve gamma ($\gamma$).

### 8.1 C (cost)

$C$, yanlış sınıflandırmayı temsil eden bir ceza parametresidir. Düzenlileştirme yapılmazsa model uç noktalar arasındaki bölgeyi çok sıkı alır; boşluk sıkıştırılırsa model test aşamasında başarılı çalışmayabilir.

- $C$ büyükse eğitimde yanlış sınıflandırmanın maliyeti yüksektir. Hata payını azaltmak için model ayırıcıya en yakın, en uçtaki vektörleri seçer; aradaki boşluk azalır.
- $C$ küçükse hatanın maliyeti düşüktür; model kenar boşluklarındaki noktaları da hesaba katar, hatalara biraz göz yumar ve boşluğu genişletir.

<!-- BELİRSİZ: 00:52:54 civarında hoca "modelin dağılımına çok fazla güvenimiz yoksa daha büyük C değeri seçilir" diyor; bu cümlenin hangi duruma işaret ettiği altyazıdan net değil. -->

$C$ değerinin standart bir karşılığı yoktur; eğitim ve test başarısı arasında fark oluşmaması için grid search ya da random search ile farklı değerler denenir.

### 8.2 Gamma

$\gamma$, özellikle RBF (Gauss) kernel kullanılırken devreye giren sabit bir katsayıdır ve aşırı öğrenmeyi (overfitting) engellemeye yardım eder. Gauss çemberinin ne kadar esnetileceğini, yani sınıf geçişlerinin dar mı geniş mi olacağını belirler.

- $\gamma$ çok büyükse etki alanının yarıçapı yalnız destek vektörlerinin kendisini içerir; geçişler çok daralır ve $C$ ile yapılan düzenleme bile aşırı öğrenmeyi tam önleyemez.
- $\gamma$ çok küçükse model çok kısıtlı olur ve verideki karmaşıklığı yakalayamaz; etki bölgesi bütün veri kümesine yayılabilir.

$\gamma$ yalnız RBF için geçerlidir; $C$ ise bütün kernellerde kullanılan bir hiperparametredir. İkisi farklı kombinasyonlarla denenerek aşırı öğrenmeyi önleyecek bir ayar bulunur.

**Soru:** Gamma ile cost'un farkı tam olarak nedir, ikisi aynı şeyi ifade ediyor gibi geliyor. **Cevap:** Gamma yalnız RBF (Gauss) için geçerlidir; formülde bir katsayı olarak yer alır ve Gauss çemberinin ne kadar dar olacağını, yani yalnız dar bir alandaki değerlerin mi yoksa dıştakilerin de mi iç sınıfa dahil edileceğini belirler. Soruyu soran öğrenci bunu "dağılımın üst kısmının yassılığı" olarak özetledi ve hoca onayladı: sivri mi yassı mı bir geçiş olacağını belirler. Cost ise RBF, doğrusal ve diğer bütün kernellerde kullanılır ve esneklik sağlar: yanlış sınıflandırmanın maliyeti çok yüksekse model garanti uç noktaları seçer; maliyet düşükse esneklik genişler ve bu, test aşamasında aşırı öğrenmeyi azaltabilir.

> **Ek bilgi (derste anlatılmadı):** Yaygın kütüphanelerde RBF kernel genelde $K(\mathbf{u},\mathbf{v}) = \exp(-\gamma\|\mathbf{u}-\mathbf{v}\|^2)$ biçiminde yazılır; derste gösterilen formülle karşılaştırılınca $\gamma = 1/(2\sigma^2)$ olur. Bu yüzden $\gamma$ büyüdükçe $\sigma$ küçülür ve Gauss eğrisi sivrileşir.

## 9. Hiperparametre Ayarı: Eğitim, Doğrulama ve Test

Bir öğrenci sohbetten SVM eğitiminde doğrulama (validation) kümesi kullanılıp kullanılamayacağını sordu. Hoca, hiperparametre ayarı yapılacaksa zaten böyle yapılması gerektiğini söyledi ve tahtada gösterdi (ekrandan, 01:05:00).

Örnek bölme:

- Verinin %20'si test kümesi olarak ayrılır.
- %20'si doğrulama kümesi olarak kullanılır.
- Eğitim için %60 kalır. Bu kısımda k-katlı çapraz doğrulama (k-fold cross-validation) yapılabilir.

Eğitim kısmında farklı hiperparametreler denenir: $C$ için 0.1, 1, 10, 100 gibi değerler, $\gamma$ için 0.1, 1, 10 gibi değerler ve kernel tipi. Hangisinin en başarılı olduğu doğrulama kümesiyle ölçülür. Örneğin en uygun değerler $C = 0.1$, $\gamma = 10$ ve RBF kernel çıkmış olsun. Bu modelin gerçekten iyi olup olmadığını görmek için, hiperparametre optimizasyonu sırasında hiç görülmemiş test verisiyle sınamak gerekir. Bu yüzden veri üçe bölünür.

**Soru:** Hiperparametreler yalnız eğitim ve test kümesiyle, test kümesi üzerinde optimize edilseydi ne olurdu? **Cevap:** Veri sızıntısı (data leakage) problemi ortaya çıkardı. Hiperparametreler optimize edilirken test verisi görülmüş olur; model de onu öğrenir ve test verisi eğitime sızar. Bu durumda elde edilen test başarısı gerçekçi olmaz.

## 10. Çok Sınıflı SVM: Bire Karşı Hepsi

SVM yalnız iki sınıf için mi geçerlidir? Hayır; üç ya da daha çok sınıfta da çalışır. Bunun için bire karşı hepsi (one vs all) yaklaşımı kullanılır (ekrandan, 01:00:00). Üç sınıf varsa tek bir doğru yetmez, üç doğru gerekir.

Slayttaki "3 sınıflandırıcı eğitimi":

- $-$ vs $\{o, +\}$, ağırlıklar $w_-$
- $+$ vs $\{o, -\}$, ağırlıklar $w_+$
- $o$ vs $\{+, -\}$, ağırlıklar $w_o$

Kategori tahmini:

$$\hat y \leftarrow \arg\max_k \; w_k\cdot x + b_k$$

Hocanın anlatımıyla: önce bir sınıf tek başına, diğer ikisi birlikte başka bir sınıf kabul edilip onları ayıran doğru çizilir. Sonra ikinci sınıf için, sonra üçüncü sınıf için aynısı yapılır. Yeni noktanın sınıfı tek bir doğruya göre değil, bu doğruların birlikte değerlendirilmesiyle bulunur. Slaytta ayrıca "Potansiyel problem nedir?" sorusu yer alıyordu.

**Soru:** Sınıf sayısı arttıkça model sayısı da artmıyor mu; her sınıf için ayrı model mi eğitiliyor? **Cevap:** Toplamda bir model eğitilir, yalnız doğru sayısı artar. İki sınıfta tek doğru yeter; üç ve daha fazla sınıfta her sınıf için bir doğru çizilir. Soruyu soran öğrenci bunu, her sınıfı diğer bütün sınıflardan ayıran bir doğru olduğu ve sınıfın bu doğruların kesişimiyle belirlendiği şeklinde özetledi; hoca onayladı.

## 11. SVM'in Genel Değerlendirmesi

- Birçok uygulamada başarılı sonuç verir; özellikle büyük derin öğrenme kapasitesi yoksa iyi bir seçenektir. Karmaşık problemleri çözebilir.
- Eğitilmiş modelin uygulanması hızlıdır: yalnız doğruya (düzleme) kernel ile birlikte bakılarak karar verilir.
- Naive Bayes ve karar ağacına göre eğitim süresi daha uzundur; bir öğrencinin sohbetten belirttiği gibi veri boyutu ve satır sayısı arttıkça eğitim ciddi zaman alabilir. Yapay sinir ağlarına göre eğitim daha kısadır.
- Boyut sayısı (örneğin metinlerdeki gömme vektörlerinin boyutu) arttıkça SVM daha çok zorlanır.
- SVM de derin öğrenme gibi bir kara kutu sayılır; içini takip etmek kolay değildir.

> **Ders sonrası not:** Hoca SVM için de "milyonlarca parametre eğitmesi gerekiyor" dedi. Milyonlarca parametre büyük olasılıkla derin öğrenme modelleri için geçerlidir; SVM'de model ağırlık vektörü ve destek vektörlerinin katsayılarıyla tanımlanır. SVM'in yorumlanmasının zor olması asıl olarak kernel ile dönüştürülmüş uzayda çalışmasından kaynaklanır.

## 12. Yapay Sinir Ağları ve Türleri

Aradan sonra yapay sinir ağlarına geçildi. Yapay sinir ağları da SVM ve diğer yöntemler gibi hem regresyonda hem sınıflandırmada kullanılabilir.

Yapay sinir ağları (Artificial Neural Network, ANN) ile derin öğrenme (deep learning) sık karıştırılır, ama farklı şeyler değildir; ikisi de yapay sinir ağıdır. Fark, ne kadar derin bir ağ kullanıldığı ve özellik çıkarımının otomatik yapılıp yapılmadığıdır:

- Az sayıda gizli katmanlı, özellik seçimini kullanıcının yaptığı yapıya çok katmanlı algılayıcı (Multi-Layer Perceptron, MLP) ya da yapay sinir ağı denir.
- Özellikleri kendisi seçen, çok sayıda katmana sahip yapıya derin öğrenme denir.

Slaytta üç tür listelendi (ekrandan, 01:25:00): Multi Layer Perceptron, Recurrent Neural Network, Convolutional Neural Network. Hangisinin kullanılacağını verinin tipi belirler.

### 12.1 MLP: yapısal veri

Hoca tahtaya $x_1, x_2, \dots, x_n$ öznitelikli ve yes/no gibi bir $y$ çıktısı olan basit bir veri tablosu çizdi. Öznitelikler birbirinden bağımsız varsayılır; tahmin edilen $y$ bunlara bağlı değişkendir. Sayısal, sürekli değerlerden oluşan böyle yapısal verilerde her girdinin etkisi ayrı ayrı göz önüne alınır ve klasik MLP kullanılır; çıktıda 0 ya da 1 gibi bir tahmin yapılır.

### 12.2 RNN: sıralı veri

Bu yaklaşım her zaman uygun değildir. Örneğin zamana göre değişen bir hisse fiyatı (ya da ciro, kâr) serisinde bir sonraki $t+1$ noktasındaki değer, önceki hareketin şekline bağlıdır; düzenli düşen bir seri birden çok uzak bir noktaya sıçramaz. Yani her veri noktası öncekinden bağımsız değildir; veri sıralıdır.

Aynı durum metin için de geçerlidir. Hoca aynı kelimelerle kurulmuş ama kelimelerin yeri değiştirilmiş iki ifade yazdı (ekrandan, 01:35:00; tahtada "data love ..." ve altında "Sıralı veri" yazıyor).

<!-- BELİRSİZ: Tahtadaki iki ifadenin tam metni karede kısmen okunuyor ("data love ..."); altyazıda "data mining" geçiyor. -->

**Soru:** Kelimeler aynı ama yerleri değişti; bu iki cümle aynı şeyi mi anlatıyor? **Cevap:** Hayır. Özniteliklerin (kelimelerin) kendisi aynıdır, ama konumları değişince anlam değişir. Doğal dillerde dilbilgisi vardır ve hangi kelimeden sonra hangisinin geleceği belli bir mantığa bağlıdır.

Hoca Türkçeden bir örnek de verdi: "Ben evden okula yürümeyi çok seviyorum" cümlesindeki "seviyorum" kelimesinin sonundaki ek, cümlenin başındaki "ben"e bağlıdır; "sen" olsaydı "seviyorsun", "o" olsaydı "seviyor" olacaktı. Bağımlılık yalnız yakın kelimeler arasında değil, cümlenin başıyla sonu arasında da olabilir.

Bu bağımlılığı yakalamak için önceki noktaların etkisinin hafızada tutulması gerekir. Tekrarlayan sinir ağları (Recurrent Neural Network, RNN) bunu yapar. RNN'lerin önemli bir sorunu vardır: mesafe uzadıkça baştaki kelimelerin etkisi giderek azalır. Buna kaybolan gradyan problemi (vanishing gradient problem) denir ve uzun yıllar ciddi sorun çıkarmıştır. Çözüm olarak RNN'lerin iki gelişmiş sürümü kullanılır: LSTM ve GRU (Gated Recurrent Unit). Bunların mimarisi daha karmaşıktır; hafıza tuttukları için baştaki kelimenin etkisini sona kadar taşırlar. İki yönlü (bi-directional) sürümleri de vardır: cümlenin başındaki kelimenin sonu etkilediği gibi sondaki kelimenin başı etkilemesini de inceler (örneğin bi-directional LSTM).

> **Hocanın vurgusu:** Sıralı verilerde standart yapay sinir ağı (MLP) kullanılmaz, çünkü veri noktaları arasında bağımlılık vardır; RNN, LSTM ve GRU gibi modeller uygundur.

### 12.3 CNN: görüntü verisi

Görüntü verisi nitelik olarak farklıdır. Bir görüntüye yakından bakıldığında piksel görülür. İnsan bir resimdeki 3'ü, 8'i, 4'ü ya da bir çöp adamı hızla tanır, çünkü geçmişte çok örnek görmüştür; bilgisayar için bu kolay değildir. Görüntü binlerce pikselden oluşur, her piksel kırmızı, yeşil ve mavi (RGB) bileşenlerinden oluşan sayılardır. Resim satır satır tarandığında örneğin 0.1, 0.4, 0.6, 0.5, 0.3, 0, 0, ... gibi değerler çıkar; her piksel bir öznitelik olur.

Aynı rakam farklı biçimlerde yazılabilir; bir sürü farklı 3 vardır ama hepsinin örtüşen belli kısımları vardır. Konvolüsyonel sinir ağı (Convolutional Neural Network, CNN) bu ortak özellikleri (örneğin belli bölgelerdeki kavisli şekiller) kendisi öğrenir. 8'in bir kısmı 3'e benzer ama başka bölgeleri doludur; 5 de biraz benzer ama farklı tarafları vardır. Bunu öğrenebilmesi için çok sayıda örnek verilmesi gerekir.

CNN'in yapısı iki kısımdır: önce konvolüsyon kısmı çeşitli filtrelerle (çerçevelerle) temel özellikleri çıkarır, sonra çıkan özellikler düzleştirilip (flatten) normal bir MLP'ye verilir ve sınıflandırma yapılır (örneğin kedi/köpek ya da hangi rakam olduğu). Max pooling ve dropout gibi ayrıntılar ayrı bir derste işlenecek kadar geniştir. CNN metin için de kullanılabilir: çok sayıda öznitelikten daha az sayıda önemli özniteliğe sıkıştırıcı bir etki yapar.

**Soru:** Bu işlem bir özellik seçimi (selection) mi, yoksa özellik çıkarımı (extraction) mı? **Cevap:** Çıkarımdır, çünkü konvolüsyonda bir fonksiyon (filtre) uygulanarak dönüştürme yapılır. Hoca tahtada gösterdi (ekrandan, 01:45:00): pikseller bölündükten sonra bir kutucuk (çerçeve) alınır; tahtadaki 2x2 çerçevede 0.3, 0.5, 0.3 ve 0.7 değerleri vardır. Bunların en büyüğü (0.7) tek değere indirilir; başka bir fonksiyon da uygulanabilir. İç içe çok sayıda çerçeve uygulanarak veri küçültülür ama en önemli özellikler korunur. Sonunda bir matris elde edilir ve bu matris tek boyuta indirilir; örneğin 100.000 piksellik bir görüntü 5.000 özniteliğe inebilir. Ardından MLP ile sınıflandırma yapılır.

> **Ders sonrası not:** Hoca çerçeveyi "dörde dört" diye tarif etti; tahtadaki çerçeve 2x2'dir (dört değer). Bir bölgedeki en büyük değeri seçme işlemi CNN'de büyük olasılıkla max pooling adını alır; konvolüsyon ise filtre ağırlıklarıyla çarpıp toplama işlemidir. Hoca "buna flattening deniyor, yani bir convolution" dedi; düzleştirme (flattening) büyük olasılıkla konvolüsyondan ayrı, matrisi tek boyutlu vektöre çeviren son adımdır.

Derste bundan sonra MLP kısmı ayrıntılı işlendi. Yapay sinir ağları görüntü işleme, doğal dil işleme, regresyon ve sınıflandırma gibi çok geniş bir alanda kullanılır.

## 13. Yapay Nöron ve Lojistik Regresyon

Yapay sinir ağlarının ilk çıkışı 1950'lere uzanır. Fikir biyolojik beyinden gelir: nöronlar birbirine sinyal aktararak düşünce oluşur ve öğrenme bu aktarım sırasında sinyallerin dönüştürülmesiyle gerçekleşir. Hoca biyolojik tarihin çok önemli olmadığını, yapının benzediğini söylemenin yeterli olduğunu belirtti.

Tek bir düğüme nöron ya da perceptron denir; ikisi aynı şeydir. Nöronun önünde birçok girdi (öznitelik) vardır ve her birinin bir ağırlığı vardır. Nöron bunların doğrusal bir birleşimini alır, bir dönüşüm uygular ve sonucu bir sonraki nörona iletir. Tahtadaki çizim (ekrandan, 01:50:00): girdiler $x_1, x_2, x_3, \dots, x_n$, ağırlıklar $w_1, w_2, \dots, w_n$, ayrıca bir bias girdisi; nöronun içinde $\Sigma$ ve çıkışta aktivasyon fonksiyonu (activation function). Hesaplanan değer:

$$f(w_1x_1 + w_2x_2 + w_3x_3 + \dots + w_nx_n + \text{bias})$$

Çıktı seçilen aktivasyon fonksiyonuna göre bir aralığa sıkıştırılır; tahtadaki örnek çıktı 0.59'dur.

### 13.1 Sigmoid ve lojistik regresyon

Aktivasyon fonksiyonu sigmoid ise tek nöron lojistik regresyon olur; lojistik regresyon da bir sınıflandırma modeli olarak kullanılabilir. Sigmoid S biçimli bir eğridir; 0 ile 1 arasında değer verir ve ortası 0.5'tir (ekrandan, 02:10:00):

$$\sigma(z) = \frac{1}{1+e^{-z}}, \qquad z = \sum_i w_ix_i = \mathbf{w}^T\mathbf{x}$$

Çıktı 0.5'in üstündeyse sınıf 1, altındaysa sınıf 0 kabul edilir. $\mathbf{w}^T$ transpozu, matris çarpımı yapıldığı için kullanılır.

Lojistik regresyonun öğrendiği şey ağırlıkların etkisidir. Hocanın örneğinde girdiler yaş, maaş ve evlilik durumu, tahmin edilen şey sahtekârlıktır. Fonksiyon bu girdilerin katkısını ölçerek karar verir; ağırlıklar örneğin 0.2, 0.3, 0.01, 0.9, 1.1 gibi değerler olabilir. Model bu ağırlık değerlerinin kendisidir. Öğrenildikten sonra yeni gelen herhangi bir $x_1, x_2, x_3$ birleşimi için $y'$ tahmin edilir.

### 13.2 Çok katmanlı ağ

Nöron bir tane değil de çok sayıda olunca yapay sinir ağı oluşur (ekrandan, 01:55:00): girdi katmanı (input layer), bir ya da daha çok gizli katman (hidden layer) ve çıktı katmanı (output layer). Girdi ve çıktı görülebilir, aradaki katmanların içi görülmez. Her bağlantının bir ağırlığı vardır ($w_{11}, w_{12}, w_{13}, \dots$). Katman ve nöron sayısı arttıkça ağırlık sayısı artar; bütün bu ağırlıklar öğrenilerek 0-1 gibi (ya da çok sınıflı) bir tahmin yapılır.

### 13.3 Slayttaki ANN örneği

Slaytta (ekrandan, 02:15:00) üç ikili girdi ($X_1, X_2, X_3$) ve bir çıktı ($Y$) içeren bir tablo ile bir "kara kutu" (black box) gösterildi. Kara kutunun içinde girdi düğümleri, her birinin çıktı düğümüne ağırlığı 0.3 ve eşik $t = 0.4$ vardır:

$$Y = I(0.3X_1 + 0.3X_2 + 0.3X_3 - 0.4 > 0), \qquad I(z) = \begin{cases} 1 & z \text{ doğruysa} \\ 0 & \text{değilse} \end{cases}$$

| $X_1$ | $X_2$ | $X_3$ | $Y$ | $0.3(X_1+X_2+X_3) - 0.4$ |
|---|---|---|---|---|
| 1 | 0 | 0 | 0 | $-0.1$ |
| 1 | 0 | 1 | 1 | $0.2$ |
| 1 | 1 | 0 | 1 | $0.2$ |
| 1 | 1 | 1 | 1 | $0.5$ |
| 0 | 0 | 1 | 0 | $-0.1$ |
| 0 | 1 | 0 | 0 | $-0.1$ |
| 0 | 1 | 1 | 1 | $0.2$ |
| 0 | 0 | 0 | 0 | $-0.4$ |

Son sütun derste hesaplanmadı (ara adım eklendi). Python ile kontrol edildi: sekiz satırın hepsinde formülün çıktısı tablodaki $Y$ ile aynıdır. Kural kısaca şudur: en az iki girdi 1 ise $Y = 1$.

Hoca ayrıca bir eğitim verisi örneğini anlattı: bir öğrencinin kaç saat çalıştığı, IQ değeri, eğitim durumu ve cinsiyeti gibi girdilerden dersi geçip geçmeyeceği tahmin ediliyor. Ağırlıklar öğrenildikten sonra ileri besleme yapılır; örnekteki çıktı 0.31 olduğu için (0.5'in altında) öğrencinin kalacağı tahmin edilir.

## 14. Öğrenme: İleri Besleme, Maliyet ve Geri Yayılım

Hoca geri yayılımın (backpropagation) hesaplamasına ayrıntılı girmeyeceğini, genel mantığını anlatacağını söyledi.

### 14.1 İleri besleme

İleri besleme (feed-forward) aşamasında yaş, maaş gibi girdiler ağırlıklarla çarpılır, aktivasyondan geçirilir ve bir sonraki nörona aktarılır; bu işlem çıktı nöronuna kadar sürer ve sonunda bir tahmin yapılır.

### 14.2 Hata ve toplam maliyet

Ağırlıklar nasıl öğrenilir? Tahtadaki eğitim tablosunda öznitelikler $x_1, x_2, x_3, \dots, x_n$ ve $y$ değerleri vardır; ilk satır 0, 10, 5, 100, 9 değerleri ve $y = 1$'dir (ekrandan, 02:00:00). Başta ağırlıklar bilinmez; rastgele atanır ya da basitlik için hepsine 1 verilir. Bu satırın girdileri ağırlıklarla çarpılıp ileri taşınır; diyelim ki sonuçta 0.1 tahmin edildi, oysa gerçek değer 1'di. Aradaki fark hatadır.

Ağırlıklar biraz değiştirilip yeniden denenir; ikinci satırda gerçek değer ile tahmin arasındaki fark biraz azalır, üçüncüde yine değişir. Bütün satırlar için hatalar toplanınca toplam maliyet elde edilir (ekrandan, 02:05:00):

$$\text{toplam cost} = \frac{1}{2}\sum_{i=1}^{n}(y_i - y_i')^2$$

Amaç bu toplam hatayı en küçük yapacak $w_{ij}$ ağırlıklarını bulmaktır. Bazı ağırlıklar artacak, bazıları azalacaktır. Bu bir optimizasyon problemidir ve türev ile çözülür.

### 14.3 Geri yayılım

Geri yayılım (geri besleme), ağırlıkları geriye doğru hafif hafif oynatarak en uygun değerleri bulur. Bunu zincir kuralıyla türev alarak yapar: hata çıktıdan girdiye doğru aktarılırken her ağırlığa göre türev alınır ve ağırlıklar güncellenir.

### 14.4 Öğrenme oranı ve gradyan inişi

Bütün ağırlık kombinasyonlarını denemek mümkün değildir; seçenek sayısı sonsuzdur. Bunun için öğrenme oranı (learning rate) diye bir parametre belirlenir; tahtadaki örnek değer 0.01'dir (ekrandan, 02:05:00). Türevler alındıktan sonra katsayılar güncellenirken çok büyük adımlar da çok küçük adımlar da sorun çıkarır; öğrenme oranı adımın büyüklüğünü belirler. Tahtadaki gösterim:

$$w_{t+1} = w_t \mp \text{learning rate}$$

Hoca tahtaya maliyetin ağırlığa göre değişimini gösteren U biçimli bir eğri çizdi.

**Soru:** İlk denemede hata yüksekti, parametreleri güncelledikten sonra hata düştü. Doğru yolda mıyız, yoksa parametreleri diğer yönde mi değiştirmeliyiz? **Cevap:** Maliyetin yüksek olması doğru tahmin edememek demektir; amaç maliyeti sıfıra yaklaştırmaktır, yani $y$ ile $y'$ arasındaki farkların kareleri toplamının küçülmesidir. Hata düştüyse aynı yönde devam edilir.

Bu yöntemin adı gradyan inişidir (gradient descent). Gradyan inişi türevle eğimi ölçer: belli bir öğrenme oranı kadar gidildikten sonra hata artıyorsa yanlış yöne gidilmiştir ve ters yöne dönülür; azalıyorsa aynı yönde devam edilir. Bu işlem tekrarlana tekrarlana eğim sıfır olduğu noktaya gelinir. Orada durulur.

**Soru:** Sıfıra gelindikten sonra devam etmeye gerek var mı? **Cevap:** Bir öğrenci yerel minimuma takılmış olunabileceğini söyledi. Hoca bunun bir yerel minimum olabileceğini, ama normalde orada durulduğunu açıkladı; çünkü o nokta global minimumsa devam edildiğinde yanlışlıkla çıkılıp hata büyütülebilir.

Yapay sinir ağlarında yerel minimuma yakınsama potansiyel bir risktir. Hoca tahtaya iki çukurlu bir eğri çizdi: asıl hedef global minimumdur, ama başlangıç noktasına göre yerel minimuma ulaşılmış olabilir.

## 15. Gradyan İnişi Türleri

### 15.1 Batch gradient descent

Bütün eğitim verisini bir kerede alır; ağırlıkları güncellemek için verinin tamamının ortalama gradyanını bulur ve o yönde ilerler. Avantajı, epoch sayısı arttıkça kaybın (loss) düzgün biçimde azalması ve sonunda sabitlenmesidir (yakınsama). Dezavantajı, en küçük bir ağırlık güncellemesi için bile bütün verinin gradyanının hesaplanmasıdır; büyük verilerde eğitim inanılmaz yavaşlar.

### 15.2 Stochastic gradient descent

Her ağırlık güncellemesinde rastgele seçilen tek bir girdi kaydını kullanır. Kayıp eğrisi düzgün değildir; düşer, yükselir, yine düşer. Belli bir noktaya yakınsamayabilir ve epoch'ların nerede kesileceği önemli hale gelir. Ama rastgelelik bir avantaj sağlar: başlangıç noktasına göre batch yöntemi kesin olarak yerel minimuma giderken, stokastik yöntemde rastgele seçilen kayıtlar global minimuma yaklaşma şansını artırır.

### 15.3 Mini-batch gradient descent

Bütün veri yerine (örneğin 100 bin kayıt yerine) 30 ya da 60 kayıtlık küçük gruplar kullanılır. İki yaklaşımın avantajını birleştirir: tek kayda göre olmadığı için dalgalanmalar azalır, gruplardaki rastgelelik global minimuma yaklaşma şansını artırır ve batch yöntemi kadar yüksek bir maliyet ödenmez. Tahtadaki tabloda birkaç satırın birlikte daire içine alınması bu gruplamayı gösterir (ekrandan, 02:20:00).

Mini-batch'te farklı gruplar paralel olarak hesaplanabilir. GPU kullanmanın avantajı budur: çok sayıda parametrenin gradyanı farklı işlemcilerde aynı anda hesaplanır ve eğitim çok hızlanır. Derin öğrenme CPU'da da eğitilebilir ama paralellik imkanı az olduğu için çok yavaştır. Üç yöntem de kullanılabilir; büyük verilerde genelde mini-batch tercih edilir.

## 16. Bias, Nöron Sayısı ve Aşırı Öğrenme

### 16.1 Bias neden gerekli?

Bias olmasaydı nöronun çıktısı yalnız $x_i w_i$ çarpımlarının toplamı olurdu. Bias, aktivasyon fonksiyonunu sağa ya da sola kaydırır; fonksiyonun biçimini değiştirmez ama nereden geçeceğini belirler.

Hoca bunu doğrusal regresyonla açıkladı: $y = mx + b$. Burada $m$ ağırlıklar, $x$ girdiler gibidir; $b$ ise kesişim (intercept) değeridir.

**Soru:** Bu $b$ katsayısı olmasaydı bütün regresyon doğruları nereden geçerdi? **Cevap:** Orijinden. $b$ sayesinde doğru yukarıdan ya da aşağıdan geçebilir; $b = 0$ ise orijinden geçer. Bu terim olmasa her doğru orijinden geçmek zorunda kalırdı.

Nöronlarda da bias eklenmezse aktivasyon fonksiyonu orijine bağlı kalır; küçük sağa sola kaymalar modelin esnekliğini sağlar. Bias sabit bir değerdir; güncellenen onun katsayısıdır. Önemli olan modelin ağırlıkları doğru öğrenmesidir.

### 16.2 Neden çok sayıda nöron?

Hoca sahtekârlık örneğine döndü: her sahtekâr birbirinin aynısı değildir. Biri cimri olduğu için, biri lükse düşkün olduğu için, biri kumar alışkanlığı yüzünden sahtekârlık yapıyor olabilir; girdileri ve özellikleri farklıdır. Farklı nöronlar verideki bu farklı örüntüleri kodlar, yani bazı nöronlar bazı özellikleri daha iyi öğrenir. Nöron sayısı arttıkça modelin karmaşıklığı öğrenme potansiyeli artar.

**Soru:** Model gerekenden çok karmaşıklaşırsa hangi problemle karşılaşılır? **Cevap:** Aşırı öğrenme (overfitting). Veri ve çözülmek istenen problem basitken çok derin, çok katmanlı bir model kullanılırsa aşırı öğrenme riski doğar.

## 17. Aktivasyon Fonksiyonları, Kayıp Fonksiyonları ve Dropout

### 17.1 Aktivasyon fonksiyonları

- **Sigmoid:** 0 ile 1 arasında değer verir.
- **tanh:** $-1$ ile 1 arasında değer verir; sigmoide benzer ama geçişi daha keskindir.
- **ReLU:** $\max(0, z)$; negatif değer gelirse 0, değilse doğrusal değer verir.
- **Leaky ReLU:** negatif de olabilir, ama negatif kısımda çok küçük bir katsayıyla.
- **ELU, Maxout** gibi başka sürümler de vardır.

Hangisinin en iyi olduğu veriye göre değişir; bazen sigmoid, bazen tanh, bazen ReLU daha iyi çalışır. ReLU birçok problemde daha genellenebilir sonuç verdiği için öne çıkar, ama tek bir doğru seçim yoktur.

Çok katmanlı algılayıcı (multi-layer perceptron) adı, çok katmanlı nöron yapısı anlamına gelir. Çok daha fazla katman kullanılan derin ağlara derin öğrenme (DNN) denir; mantık olarak yeni bir şey değildir, yalnız katman sayısı derinleşir. Görüntü işleme, doğal dil işleme ve zaman serisi tahmini gibi karmaşık problemlerde derinliğin katkısı vardır, ama aşırı öğrenme riski de taşır.

### 17.2 Kayıp fonksiyonu ve eğitim amacı

Kayıp (loss) fonksiyonu çeşitli ölçülerle tanımlanabilir; genelde ortalama karesel hata (mean squared error) kullanılır. Cross-entropy de çok yaygındır. Slaytta eğitim bir optimizasyon problemi olarak verildi (ekrandan, 02:25:00):

$$J(\theta) = \arg\min_\theta \frac{1}{T}\sum_t l\big(f(\mathbf{x}^{(t)};\theta),\, y^{(t)}\big) + \lambda\,\Omega(\theta), \qquad \theta = W_1, W_2, \dots, W_n$$

İlk terim kayıp fonksiyonu (loss function), ikinci terim düzenleyicidir (regularizer). Slayttaki notlar: öğrenme bir optimizasyon olarak ele alınır; sınıflandırma problemlerinde sınıflandırma hatası en küçük yapılmak istenir; kayıp fonksiyonu bazen optimize etmek istediğimiz şeyin yerine geçen bir vekil (örneğin bir üst sınır) olarak görülebilir.

### 17.3 Dropout

Aşırı öğrenmeyi önlemek için kullanılan bir düzenlileştirme yaklaşımıdır: rastgele seçilen bazı nöronlar devre dışı bırakılır.

**Soru:** Cross-entropy ile ortalama karesel hata arasında neye göre seçim yapılmalı; verinin içeriğinin etkisi var mı? **Cevap:** Standart bir cevabı yoktur; deneme yanılmayla seçilir. Verinin elbette etkisi vardır, ama "şu veride bu daha iyi olur" denebilecek açık bir kural yoktur; bunlar yalnız farklı fonksiyonları en küçük yapar. Tek şart fonksiyonun türevlenebilir olmasıdır, çünkü minimizasyon türevle yapılır.

### 17.4 Gradyan inişinin sınırlılığı

Hoca gradyan inişinin bir dezavantajını da belirtti: yöntem en iyi konveks durumlarda çalışır; başka biçimlerde global minimumu bulamayabilir. Ama ortalamada çoğu durumda iyi çalışır: ya doğrudan global minimuma yakınsar ya da ulaşılan yerel minimum da işi görür.

> **Ders sonrası not:** Hoca "konveks olmak zorunda, konkav (dış bükey) şekillerde çözüm sağlayamıyor" dedi. Doğrusu büyük olasılıkla şudur: gradyan inişi konveks bir kayıp fonksiyonunda global minimumu bulmayı garanti eder; konveks olmayan (birden çok çukuru olan) fonksiyonlarda yerel minimuma takılabilir. Yapay sinir ağlarının kayıp fonksiyonu genelde konveks değildir, yine de pratikte iyi sonuç verir.

Geri yayılımda ağırlıklar zincir kuralıyla türev alınarak güncellenir. Mini-batch'te örneğin 8 satırın ortalama hatasını en küçük yapacak şekilde, stokastikte tek bir satıra göre, batch'te ise bütün veriye (100 bin, 500 bin, 1 milyon satır) göre güncelleme yapılır; sonuncusu bu yüzden pahalı ve yavaştır.

## 18. Yapay Sinir Ağlarının Değerlendirmesi

Slayttaki "Neural Network Sınıflandırıcı" özeti (ekrandan, 02:35:00):

- Zayıflıkları:
  - Uzun eğitim süresi.
  - Ağ topolojisi veya "yapı" gibi tipik olarak en iyi deneysel olarak belirlenen bir dizi parametre gerektirir.
  - Kötü yorumlanabilirlik: öğrenilen ağırlıkların ve ağdaki "gizli birimlerin" arkasındaki sembolik anlamı yorumlamak zordur.
- Güçlü tarafları:
  - Gürültülü (noise) verilere toleransı yüksek.
  - Eğitim setinde görülmemiş kalıpları sınıflandırma yeteneği.
  - Sürekli değerli girdi ve çıktılar için çok uygun.
  - Çok çeşitli gerçek dünya verileri üzerinde başarılı.
  - Algoritmalar doğası gereği paraleldir.
  - Sinir ağlarından kuralların çıkarılması için son zamanlarda teknikler geliştirilmiştir.

Hocanın açıklamaları: Veri ve ağ yapısı büyüdükçe öğrenilecek ağırlık sayısı dramatik biçimde artar ve her parametre deneysel olarak öğrenildiği için maliyet ve eğitim süresi yükselir. Yapay sinir ağları çok veri ister; parametre sayısı arttıkça onları iyi öğrenmek için çok veri gerekir, yoksa aşırı öğrenme olur. Yorumlanabilirlik zayıftır: karar ağacında en üstteki özniteliğin en önemli olduğu söylenebilir ve "evli olan ve vergi iadesi alan kişiler sahtekârlık yapmaz" gibi kurallar türetilebilir; yapay sinir ağında ise yalnız ağırlıklar vardır. Aynı durum SVM için de geçerlidir.

Güçlü yanlarından en önemlisi, karmaşık problemleri yüksek başarıyla çözebilmesidir. Derin öğrenmeyle birlikte öznitelikleri de veriden kendisi öğrenebilir. Kategorik değerler one-hot kodlama gibi yöntemlerle dönüştürülmelidir; sürekli değerlerle daha iyi çalışır. Görüntü, ses ve metin gibi çok farklı problemlerde başarılıdır ve paralel işleme çok uygundur. Daha az veriyle öğrenmeyi hedefleyen kapsül ağlar (capsule networks) gibi yeni yaklaşımlar ve açıklanabilirliği artıran teknikler gelişmektedir.

## 19. Derin Öğrenme mi, Klasik Yöntemler mi?

Hoca bir kural önerdi:

- Problem basitse derin öğrenmeye gerek yoktur; karar ağaçları, SVM, lojistik regresyon ya da Naive Bayes gibi basit algoritmalar işi çözebilir.
- Problem çok karmaşıksa derin öğrenme gerekli olabilir; problem karmaşıklaştıkça diğer modellerin başarısı düşer ve derin öğrenme öne çıkar.

> **Hocanın vurgusu:** Önce iyi bildiğiniz, daha basit modellerle başlayın; belli bir düzeye ulaşamıyorsanız karmaşık modelleri deneyin. Çoğu zaman lojistik regresyon, SVM ya da random forest gibi karar ağacı yapıları en iyi çalışan yöntem olabilir; hem az maliyetle eğitilir hem de daha iyi yorumlanabilir. Derin öğrenmenin eğitim maliyeti (süre, GPU, ekonomik ve elektrik maliyeti) yüksektir; gereksiz karmaşık model aşırı öğrenmeyle daha kötü sonuç da verebilir. Derin öğrenme her şeyi çözmez.

### 19.1 Dersin sonundaki sorular

**Soru:** Öğrenme oranı model içinde adaptif olarak değiştirilebiliyor. Mantıken eğim yüksekken büyük öğrenme oranıyla hızla minimuma yaklaşılması, minimuma yaklaştıkça öğrenme oranının küçülmesi beklenir. Ama okuduğum bir yazıda tersinin, yani eğim yüksekken küçük, düzleşince büyük öğrenme oranının kullanıldığı anlatılıyordu. Bunun sebebi nedir? **Cevap:** Bunu optimizer'lar yapar; kullanılan kütüphanelerde öğrenme oranı otomatik ve adaptif olarak artar ya da azalır, çoğu zaman azalır. Eğimle aşağı inilirken başta öğrenme oranı yüksektir, sonra yavaş yavaş yakınsanır. Ama farklı tepelere ulaşılmışsa, oradan inmek için öğrenme oranının çok küçük olması iyi değildir; tepeyi aşabilmek için artması gerekir. Algoritma hatanın bir önceki adıma göre artıp azalmasına (eğime) bakar: hata artıyorsa yanlış yöne gidilmiştir, öğrenme oranı artırılıp ters yöne inilir; doğru yöne gidiliyorsa öğrenme oranı azaltılır, çünkü çok büyük kalırsa minimum kaçırılabilir.

> **Ders sonrası not:** Hocanın tarif ettiği davranış genel bir sezgidir. Yaygın adaptif optimizer'lar (AdaGrad, RMSProp, Adam gibi) büyük olasılıkla her parametrenin adımını o parametrenin geçmiş gradyanlarının büyüklüğüne göre ölçekler: sürekli büyük gradyan alan parametrenin adımı küçülür, küçük gradyan alanınki görece büyür. Öğrencinin okuduğu "eğim yüksekken küçük, düzken büyük adım" ifadesi büyük olasılıkla bu ölçeklemeye karşılık gelir.

**Soru:** ReLU negatif girdide 0 verir, bu yüzden geri yayılımda ölü nöronlar çalışmaz; Leaky ReLU negatife düşebildiği için o nöronlar çalışmaya devam eder. Daha az nöron kaybedildiği için Leaky ReLU'nun daha iyi çalışması beklenmez mi; neden varsayılan olarak ReLU kullanılıyor? **Cevap:** Leaky ReLU'da şöyle bir sorun vardır: aslında ölmesi gereken nöron ölmez. Bazı nöronlar gerçekten hiçbir şey öğrenmez ama negatif değerlerle gürültü üretir. ReLU bunu önler; değer 0 olunca o nöronun etkisi kalkar. Bir öğrencinin belirttiği gibi ReLU bu anlamda bir düzenlileştirme etkisi yapar.

## Örnek Sorular

Aşağıdaki sorular derste sözlü sorulan ya da ekranda gösterilen sorulardır.

**1.** (derste sözlü, 00:08:07) SVM bir ayırıcı doğru öğrendikten sonra sınıfı bilinmeyen yeni bir $x$ noktası geliyor. Bu noktanın sınıfını bulmak için eğitim noktalarına ihtiyaç var mı?

> **Çözüm (derste verildi):** Yok. Öğrenilen model doğrunun kendisidir; noktanın doğrunun hangi tarafında kaldığına bakmak yeterlidir.

**2.** (ekrandan, 00:25:00; derste sözlü, 00:10:11) Doğrusal ayrılabilen iki sınıfın arasından kaç farklı ayırıcı doğru geçebilir? Bunlardan hangisi en optimumdur?

> **Çözüm (derste verildi):** Sonsuz sayıda doğru geçebilir. SVM, iki taraftaki destek vektörlerine olan uzaklığı (marjini) en büyük yapan tek doğruyu seçer.

**3.** (derste sözlü, 00:19:52) Ayırıcı doğrunun konumunu doğruya yakın noktalar mı, uzak noktalar mı belirlemeli?

> **Çözüm (derste verildi):** Yakın noktalar. Sınıfların birbirine yaklaştığı yerdeki uç noktalar (destek vektörleri) belirleyicidir; sınıfın içindeki uzak noktaların etkisi yoktur.

**4.** (derste sözlü, 00:32:26) Ortada bir sınıf, çevresinde halka biçiminde başka bir sınıf bulunan veri için bir doğru çizilebilir mi? Nasıl çözülür?

> **Çözüm (derste verildi):** Doğru çizilemez. Veri bir üst boyuta taşınırsa bir düzlemle kesilebilir; kernel yöntemi (örneğin Gauss kernel) bunu boyutu gerçekten artırmadan yapar.

**5.** (derste sözlü, 00:38:47) Gauss kernel $K = 1/e^{\|v-l\|^2/(2\sigma^2)}$ ile, landmark'a çok yakın bir $v$ noktası için ($\|v-l\| \to 0$) $K$ kaç olur? Uzaklık büyüdükçe ne olur?

> **Çözüm (derste verildi):** $K = 1/e^0 = 1$. Uzaklık büyüdükçe payda çok büyür ve $K$ hızla 0'a yaklaşır.

**6.** (derste sözlü, 00:46:30) İçteki sınıf tek bir öbek değil de iki ayrı öbekse Gauss kernel yaklaşımı çalışır mı?

> **Çözüm (derste verildi):** Her öbeğe bir landmark konur ve kernel $K_1 + K_2$ alınır. İkinci öbekteki bir nokta için $K_1 \approx 1/e^{250} \approx 0$, $K_2 \approx 1$, toplam $\approx 1$; maviler için toplam $\approx 0$ olur ve ayrım korunur.

**7.** (ekrandan, 01:00:00) Bire karşı hepsi (one vs all) sınıflandırmada potansiyel problem nedir?

> **Çözüm (derste verilmedi):** Büyük olasılıkla şu sorunlar kastedilmektedir: (a) üç ayrı sınıflandırıcının çıktıları birbirinden bağımsız eğitildiği için farklı ölçeklerde olabilir ve $\arg\max$ karşılaştırması yanıltıcı olabilir; (b) uzayda hiçbir sınıflandırıcının pozitif demediği ya da birden çoğunun pozitif dediği belirsiz bölgeler oluşabilir; (c) her sınıflandırıcıda bir sınıf geri kalan bütün sınıflara karşı eğitildiği için sınıf dengesizliği ortaya çıkar.

**8.** (derste sözlü, 01:06:06) Hiperparametreler ayrı bir doğrulama kümesi yerine doğrudan test kümesi üzerinde optimize edilirse ne olur?

> **Çözüm (derste verildi):** Veri sızıntısı (data leakage) olur. Test verisi hiperparametre seçimi sırasında görülmüş olur, eğitime sızar ve ölçülen test başarısı gerçekçi olmaz. Bu yüzden veri eğitim (örneğin %60), doğrulama (%20) ve test (%20) olarak üçe bölünür.

**9.** (derste sözlü, 01:30:04) Aynı kelimelerle kurulmuş iki cümlede kelimelerin yeri değiştirilirse cümleler aynı anlamı taşır mı? Bu, hangi tür yapay sinir ağının gerektiğini nasıl etkiler?

> **Çözüm (derste verildi):** Taşımaz; doğal dilde konum önemlidir, veri sıralıdır. Bu yüzden standart MLP yerine RNN, LSTM ya da GRU kullanılır.

**10.** (ekrandan, 02:15:00) Ağırlıkları 0.3 ve eşiği $t = 0.4$ olan nöron için $Y = I(0.3X_1 + 0.3X_2 + 0.3X_3 - 0.4 > 0)$. Tablodaki girdiler için çıktıyı hesaplayın.

> **Çözüm (derste verilmedi):** $0.3(X_1+X_2+X_3) - 0.4$ değeri, hiç 1 yoksa $-0.4$, bir tane 1 varsa $-0.1$, iki tane 1 varsa $0.2$, üç tane 1 varsa $0.5$'tir. Yalnız pozitif değerlerde $Y = 1$ olur; yani en az iki girdi 1 ise $Y = 1$. Bu sonuç slayttaki tablonun sekiz satırının hepsiyle uyuşur (python ile kontrol edildi; ayrıntı Bölüm 13.3'teki tabloda).

**11.** (derste sözlü, 02:17:39) Doğrusal regresyon $y = mx + b$'de $b$ (bias) terimi olmasaydı bütün regresyon doğruları nereden geçerdi?

> **Çözüm (derste verildi):** Orijinden. Bias, doğrunun (nöronda aktivasyon fonksiyonunun) sağa sola ya da yukarı aşağı kaymasını sağlar.

**12.** (derste sözlü, 02:20:42) Yapay sinir ağında nöron ve katman sayısı gerekenden çok artırılırsa hangi problemle karşılaşılır?

> **Çözüm (derste verildi):** Aşırı öğrenme (overfitting).

## Dersin Toparlaması

Bu derste sınıflandırma yöntemlerine iki güçlü modelle devam edildi. SVM, iki sınıfı ayıran sonsuz sayıdaki doğru arasından, sınıfların kenarındaki destek vektörlerine olan uzaklığı en büyük yapan tek doğruyu seçer. Sınıflar tam ayrılamıyorsa gevşek değişkenlerle esnek marjin kullanılır. Veri doğrusal ayrılamıyorsa kernel yöntemi, örneğin landmark'lara uzaklığa dayanan Gauss kernel, veriyi boyutu gerçekten artırmadan ayrılabilir hale getirir. SVM'de $C$ ve $\gamma$ gibi hiperparametreler, veri sızıntısını önlemek için ayrı bir doğrulama kümesiyle seçilir. Çok sınıflı problemler bire karşı hepsi yaklaşımıyla çözülür.

İkinci bölümde yapay sinir ağları anlatıldı: veri tipine göre MLP, RNN (LSTM/GRU) ve CNN; ağırlıklı toplam ve aktivasyondan oluşan nöron; sigmoid aktivasyonlu tek nöronun lojistik regresyon olması; ileri besleme, kareler toplamı maliyeti, zincir kuralıyla geri yayılım ve öğrenme oranı; batch, stokastik ve mini-batch gradyan inişi; bias, aktivasyon ve kayıp fonksiyonları ile dropout. Son olarak yapay sinir ağlarının güçlü ve zayıf yanları karşılaştırıldı ve önce basit modellerle başlanması önerildi. Hoca bagging ve boosting yöntemlerinin zaman kalırsa dönem sonunda, kümeleme yöntemlerinin ise büyük olasılıkla sonraki derste işleneceğini söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
