# Ders 7 Genişletilmiş Notu: Fourier Serisi: Sinüzoidal Ayrıştırma, Üç Gösterim ve Spektrum

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Konumuz nerede: konvolüsyondan frekans düzlemine
- 2. Sinüzoitlerle sentez ve neden kosinüs
- 3. Frekans düzleminin kullanım alanları
- 4. Harmonikler, temel frekans ve zamanla değişen frekans
- 5. Frekans diyagramları ve sentez örnekleri
- 6. Euler formülü ve kosinüsün karmaşık üstel yazımı
- 7. Faz bilgisi ve sinüsün spektrumu
- 8. Spektrum örneği: genlik, faz ve frekansı birlikte gösterme
- 9. Ünlü harf sentezi ve fazın anlamı
- 10. Fourier serisinin motivasyonu
- 11. Fourier serisinin üç biçimi
- 12. Fourier serisi katsayılarının analitik bulunması
- 13. Örnek: dikdörtgen darbe dizisi
- 14. Tek ve çift işaretler
- 15. Fourier serisi spektrumu ve Parseval
- 16. Örnek: üstel parçalı periyodik işaret
- 17. Vize sorularının çözümü
- Örnek Sorular

## 1. Konumuz nerede: konvolüsyondan frekans düzlemine

Şimdiye kadar sinyallerin ne olduğu, sinyal ve sistem özellikleri görüldü. Sonra sistemler doğrusal ve zamanla değişmeyen (DZD) sistemlere daraltıldı ve bu sistemler üzerinde giriş-çıkış ilişkisini veren konvolüsyon işlemi tanımlandı. Bu dersten itibaren, hocanın deyişiyle "daha özelleştirilmiş bir konvolüsyon" olan ve bizi frekans düzlemine götüren dönüşümlere geçilir: önce Fourier serisi ve Fourier dönüşümü, sonra onun genelleştirilmiş hâli olan Laplace dönüşümü, ayrık zamanlı karşılığı olan ayrık zamanlı Fourier dönüşümü ve onun genelleştirilmiş hâli olan Z dönüşümü.

Fourier analizinin amacı, sürekli zamandaki herhangi bir $x(t)$ işaretini basit ve bilinen kosinüs işaretleri cinsinden yazmaktır. Bunu yapmak için işaretin içindeki her bileşenin genliği $A_k$, frekansı $f_k$ ve fazı $\varphi_k$ bulunmalıdır. Bu işleme ayrıştırma (decomposition) denir.

## 2. Sinüzoitlerle sentez ve neden kosinüs

Dersin ilk slaytı farklı frekanslı sinüzoitlerin toplanmasıyla sentezi gösterir (ekrandan, 00:20:00):

$$x(t)=\sum_{k=1}^{N}A_k\cos(2\pi f_k t+\varphi_k)$$

Burada $A_k$ genlik, $f_k$ frekans, $\varphi_k$ fazdır. İkinci başlık "spektrum gösterimi"dir: farklı frekansları grafikte göstermek.

Neden kosinüs? Hoca birkaç neden saydı:

- Kosinüs en bilinen, en doğal ve en basit sinyallerden biridir. Tek bir kosinüs genlik, faz, zaman ve frekans bilgisini birlikte taşır.
- Konvolüsyonda $t$ önce $\tau$'ya çevrilir, sonra $-\tau$ yapılırdı. Sinüzoidal işaret periyodik ve düzgün olduğundan bu tür kaydırma ve çevirmelerde biçimi bozulmaz.
- Frekans düzleminde çok sade görünür. Zaman düzlemindeki dirac delta $\delta(t)$ yalnız $t=0$'da değer alıyordu. Bir kosinüsün frekans düzlemindeki karşılığı da buna benzer: $f_1$ frekanslı bir bileşen, frekans ekseninde $f_1$'de duran bir çizgidir; tahtada $\delta(f-f_1)$ biçiminde gösterildi (ekrandan, 00:20:00).

## 3. Frekans düzleminin kullanım alanları

Frekans düzlemine geçmenin pratik faydası, zaman düzleminde görünmeyen ayırt edici özellikleri ortaya çıkarmasıdır.

- **Ses analizi:** Erkek, kadın ya da çocuk sesi, sağlıklı ya da hasta (örneğin zatürreli) sesi ayırt etmek için literatürde kullanılan özelliklerin (feature) çoğu frekans düzleminden çıkarılır. İşaret ses olmak zorunda değildir; amaç ne ise ona göre işaret incelenir.
- **DTMF (telefon tuş sesleri):** Her tuş iki frekansın toplamından oluşan bir tondur. Hoca internetten bir görsel açtı: 9 tuşu 1477 Hz ve 852 Hz'in toplamıdır, diğer tuşlar da benzer biçimde kodlanır. Bir ses dosyası parçalara bölünür, her parçanın frekans bileşenlerine bakılır ve hangi tuşlara basıldığı çözülür (decode).
- **Gürültü giderme:** Bir konuşmanın arkasında matkap sesi varsa matkabın frekansı bulunur. Sesin frekans düzlemine geçilir ve o frekanstaki bileşenin katsayısı ($A_k$) sıfırlanır. Böylece gürültü ortadan kalkar.

Hoca "dönüşüm" kavramını teknik resimdeki görünüşlerle anlattı: bir parçaya önden bakınca bir dikdörtgen, yandan bakınca başka bir dikdörtgen, üstten bakınca başka bir şekil görülür. Kulakla duyulan bir ses ya da bir değerin gün içindeki değişimi zaman düzleminden bakmaktır, ama bu her zaman yeterli bilgi vermez. Frekans düzlemi, işarete farklı bir açıdan bakmanın yollarından biridir.

## 4. Harmonikler, temel frekans ve zamanla değişen frekans

Frekansları birbirinin tam katı olan sinüzoitlerin toplamına harmonik işaret denir (ekrandan, 00:25:00):

$$x(t)=A_0+\sum_{k=1}^{N}A_k\cos(2\pi k f_0 t+\varphi_k),\qquad f_k=k f_0$$

- $f_0$ **temel frekanstır** (fundamental frequency). $f_1=1\cdot f_0$, $f_2=2\cdot f_0$, ..., $f_k=k\cdot f_0$ diye gider.
- Frekansı sıfır olan bileşene **DC bileşen** denir; formüldeki $A_0$ budur.
- Frekans spektrumunda DC bileşen $f=0$'da, birinci, ikinci, üçüncü bileşenler $f_0$'ın katlarında çizilir. Her harmoniğin bulunması gerekmez: önündeki $A_k$ sıfırsa o bileşen "vardır ama yok gibi görünür". Tahtadaki çizimde ikinci bileşen genliği sıfır olduğu için boş kaldı.

Temel frekans, elimizdeki frekansların en büyük ortak bölenidir:

$$f_0=\gcd(f_1,f_2,\dots,f_n)$$

Örneğin 100 Hz ve 250 Hz'lik iki bileşen varsa temel frekans 50 Hz'dir.

Frekans zamanla da değişebilir. Slayttaki örnek chirp işaretidir: $x(t)=\cos(\alpha t^2)$. Bir kuşun cıvıltısı gibi sesler böyledir. Bunu inceleyen yöntemler (spektrogram, slaytta `specgram.m` ve `plotspec.m`) sayısal işaret işleme dersinin konusudur. Normal frekans düzleminde zaman bilgisi kaybolur; yalnız frekans içeriği elde edilir.

## 5. Frekans diyagramları ve sentez örnekleri

Hoca, işaretin içindeki sinüzoidal bileşenlerin frekanslarının bir şekilde bulunabildiğini, çünkü sonsuz sayıda sinüzoit olmadığını ve bunun konvolüsyona benzer bir işlemle tespit edilebildiğini söyledi. Bunu göstermek için bir internet sayfasındaki konvolüsyon animasyonunu açtı: iki aynı darbe işaretinin konvolüsyonunda tam üst üste geldikleri noktada bir tepe oluşur. Bu tepe, iki işaret arasındaki benzerliğin en yüksek olduğu yerdir. Derin öğrenmedeki konvolüsyonel ağlar da özellik çıkarımını bu fikirle yapar.

Fourier serisinde işaret, Euler formülü gereği içinde kosinüs ve sinüs bulunan $e^{-j\omega t}$ biçimli işaretlerle "karşılaştırılır". Sinüzoitleri ayrıca çevirmeye gerek yoktur. Hangi frekanslarda benzerlik yüksekse işaretin içinde o frekans bileşenleri vardır; sonra bu bileşenlerin katsayıları bulunur. Bu işlem bir periyot boyunca yapılmalıdır, bu yüzden Fourier serisi periyodik işaretlere uygulanır. Periyodik olmayan işaretler için Fourier dönüşümü konuşulacaktır.

**Nota yazısı bir zaman-frekans diyagramıdır** (ekrandan, 00:30:00). Slayttaki portede yatay eksen zaman, dikey eksen frekanstır. Karede bir nota "A-440" (440 Hz'lik la) olarak işaretlenmiştir. Nota sırası hangi frekansın ne zaman çalınacağını, diyez gibi işaretler de frekans bilgisini söyler.

**Sentez örnekleri:** Amaç karmaşık sinyalleri sentezleyebilmektir: otobüslerdeki anonslar, müzik notalarını seslendirmek, üç teli kullanıp akor oluşturmak, insan sesi sentezlemek. Ünlü harflerde (vowel) baskın frekanslar vardır. Teorik olarak bütün sinyaller sinüzoitlerin toplamıyla üretilebilir: sinüzoidal bileşenler tespit edilirse işaret mükemmele yakın üretilir. Pratikte sonuç her zaman kusursuz olmaz.

Hoca bu kısmı şöyle bağladı: sentez kolaydır, analiz zordur. Analizde çok fazla matematiksel işlem gerekir ve işaret periyodik değilse Fourier serisi ile yapmak mümkün olmayabilir.

## 6. Euler formülü ve kosinüsün karmaşık üstel yazımı

> **Hocanın vurgusu:** Euler formülü bu ders için bilinmesi gereken en önemli formüllerden biridir. Sınavlarda diğer formüller verilir ama bu formül verilmez.

$$e^{j\omega t}=\cos\omega t+j\sin\omega t$$

$-\omega t$ yazılınca kosinüs çift olduğu için aynı kalır, sinüs tek olduğu için eksi dışarı çıkar:

$$e^{-j\omega t}=\cos\omega t-j\sin\omega t$$

Yani yalnız ilk formülü bilmek yeterlidir; ikincisinde araya eksi gelir. İki formül taraf tarafa toplanınca sinüsler, çıkarılınca kosinüsler gider:

$$\cos\omega t=\frac{e^{j\omega t}+e^{-j\omega t}}{2},\qquad \sin\omega t=\frac{e^{j\omega t}-e^{-j\omega t}}{2j}$$

Karmaşık düzlemde kosinüs gerçel eksende, sinüs sanal eksende çizilir. Bu temel karmaşık sayı ve trigonometri bilgilerinin tekrar edilmesi önerildi.

### 6.1 Uygulama: $A\cos(7t)$

Slayttaki örnek (ekrandan, 00:35:00):

$$A\cos(7t)=\frac A2e^{j7t}+\frac A2e^{-j7t}$$

Biri pozitif frekanslı, biri negatif frekanslı, her birinin genliği işaretin yarısı olan iki karmaşık üstel elde edildi. Geri dönüş de kontrol edildi: Euler ile açılınca

$$\frac A2\left[(\cos7t+j\sin7t)+(\cos7t-j\sin7t)\right]=\frac A2\cdot2\cos7t=A\cos7t$$

olur; $j\sin7t$ terimleri birbirini götürür.

### 6.2 Negatif frekans gerçekte var mı?

Hocaya göre bu uygulamaya bağlıdır. Doppler radarı örneği verildi: radar bir araca sinyal gönderir, yansıyan sinyalin frekansındaki kaymanın işaretine bakılarak aracın yaklaşıp uzaklaştığı söylenebilir. Yaklaşan ve uzaklaşan trenin sesindeki frekans değişimi de aynı olaya bir örnektir.

> **Ek bilgi (derste anlatılmadı):** Gerçel bir işaretin spektrumundaki negatif frekanslar, karmaşık üstel gösterimin matematiksel sonucudur; pozitif ve negatif frekanstaki katsayılar birbirinin eşleniğidir ve toplamları gerçel kosinüsü verir. Doppler'de ise yaklaşan hedefin yansıttığı sinyalin frekansı artar, uzaklaşanınki azalır; frekans kaymasının işareti hareket yönünü gösterir.

## 7. Faz bilgisi ve sinüsün spektrumu

Fazı da gösterebilmek için $j$'nin üstel yazımı kullanılır. $\frac{1}{j}$'nin payı ve paydası $j$ ile çarpılırsa $\frac{j}{j^2}=-j$ olur. Ayrıca

$$e^{j0.5\pi}=\cos(0.5\pi)+j\sin(0.5\pi)=0+j\cdot1=j$$

olduğundan (kosinüs 90 sıfır, sinüs 90 bir) $j=e^{j0.5\pi}$ ve $\frac1j=-j=e^{-j0.5\pi}$ yazılabilir (ekrandan, 00:40:00). Buna göre sinüsün karmaşık üstel yazımı:

$$A\sin(7t)=\frac{A}{2j}e^{j7t}-\frac{A}{2j}e^{-j7t}=\frac12Ae^{-j0.5\pi}e^{j7t}+\frac12Ae^{j0.5\pi}e^{-j7t}$$

- Pozitif frekansın fazı $-0.5\pi$'dir.
- Negatif frekansın fazı $+0.5\pi$'dir.

Hoca, frekans pozitifken fazın negatif, frekans negatifken fazın pozitif çıkmasının sorun olmadığını belirtti. Bir kosinüs 90 derece kaydırılınca sinüslü bir işaret elde edilir; bu fazlar onun karşılığıdır.

Genel durumda faz $\varphi$ zamana bağlı değildir, bu yüzden üstel çarpan olarak dışarı alınabilir:

$$A\cos(\omega t+\varphi)=A\,\frac{e^{j(\omega t+\varphi)}+e^{-j(\omega t+\varphi)}}{2}=\frac12Ae^{j\varphi}e^{j\omega t}+\frac12Ae^{-j\varphi}e^{-j\omega t}$$

Bu sayede frekansa göre genlik değişimi ve frekansa göre faz değişimi ayrı ayrı incelenebilir.

> **Ders sonrası not:** Hoca $A\cos(7t)$'nin frekansı için "7 bölü 2" dedi. Açısal frekans $\omega=7$ rad/s'dir; hertz cinsinden frekans $f=\omega/(2\pi)=7/(2\pi)$ Hz olur.

## 8. Spektrum örneği: genlik, faz ve frekansı birlikte gösterme

Zaman ekseninde genlik, faz ve frekans aynı grafikte gösterilemez; frekans ekseninde gösterilebilir. $A\cos(7t)$ için frekans ekseninde $+7$ ve $-7$'de birer bileşen çizilir; boyları genliği, yanlarına yazılan değer fazı gösterir.

Daha büyük örnekte bir DC bileşen ve iki sinüzoit vardır. Bileşenler tabloya toplandı (ekrandan, 00:45:00):

| Frekans | Genlik | Faz |
|---|---|---|
| $-250$ Hz | 4 | $-\pi/2$ |
| $-100$ Hz | 7 | $+\pi/3$ |
| $0$ Hz | 10 | 0 |
| $100$ Hz | 7 | $-\pi/3$ |
| $250$ Hz | 4 | $+\pi/2$ |

Slayttaki not: DC, sıfır frekanslı bileşenin başka bir adıdır; gerçel $x(t)$ için DC bileşenin fazı her zaman $0$ ya da $\pi$'dir. Hoca derste DC bileşenin hem frekansının hem fazının sıfır olduğunu söyledi. Ayrıca $+f$ ve $-f$'deki katsayıların birbirinin karmaşık eşleniği olduğu vurgulandı.

> **Ek bilgi (derste anlatılmadı):** DC bileşenin fazının $\pi$ olması, DC değerin negatif olduğu durumu anlatır: $-10=10e^{j\pi}$. Pozitif DC için faz sıfırdır.

Tablodan ifade şöyle kurulur: her bileşen için genlik $\times\,e^{j\,\text{faz}}\times e^{j2\pi f t}$ yazılır. Frekans hertz cinsinden verildiği için açısal frekansa $2\pi f$ ile geçilir (ekrandan, 00:50:00):

$$x(t)=10+7e^{-j\pi/3}e^{j2\pi(100)t}+7e^{j\pi/3}e^{-j2\pi(100)t}+4e^{j\pi/2}e^{j2\pi(250)t}+4e^{-j\pi/2}e^{-j2\pi(250)t}$$

**Gerçel sinüzoitlere dönüş.** 100 Hz'lik çift için 7 parantezine alınırsa

$$7\left[e^{j(2\pi100t-\pi/3)}+e^{-j(2\pi100t-\pi/3)}\right]=7\cdot2\cos(2\pi100t-\pi/3)$$

olur; Euler ile açılınca sinüslü terimler birbirini götürür. Aynısı 250 Hz için yapılınca:

$$x(t)=10+14\cos(2\pi\,100\,t-\pi/3)+8\cos(2\pi\,250\,t+\pi/2)$$

Bu sonuç python ile sayısal olarak doğrulandı.

**Kısa yol:** $\pm f$ çiftindeki katsayının genliği 7 ise kosinüsün genliği bunun iki katı, 14'tür. Faz, pozitif frekanstaki fazdır: 100 Hz için $-\pi/3$, 250 Hz için $+\pi/2$. Bu kısa yolun işlemesi için üstteki ifadenin $2\pi f t$ biçiminde yazılmış olması gerekir. İfade örneğin $e^{j500t}$ biçimindeyse $500=2\pi f$'den $f=250/\pi$ Hz bulunur.

**Temel frekans sorusu:** Hoca öğrencilere bu işaretin temel frekansını sordu; bir öğrenci 50 Hz cevabını verdi. Frekanslar 100 ve 250 olduğundan en büyük ortak bölenleri 50'dir. Yani 50, 100, 150, 200, 250, ... Hz'lik harmonikler aslında vardır ama 50, 150, 200 Hz'lik bileşenlerin genliği sıfırdır. Temel frekans cinsinden 100 Hz ikinci harmonik ($2\times50$), 250 Hz beşinci harmoniktir ($5\times50$). Elde edilen $A_0=10$, $A_1=14$, $A_2=8$, frekanslar ve fazlar ($-\pi/3$, $+\pi/2$) işaretin ayırt edici özellikleri olarak kullanılabilir.

Hoca bu genel biçimin daha sıkıştırılmış bir yazımını da gösterdi: karmaşık katsayılar $X_k$ olarak tanımlanıp işaret, karmaşık toplamın gerçel kısmı olarak yazılabilir; burada $\mathrm{Re}\{z\}=\frac{z+z^*}{2}$ özelliği kullanılır.

## 9. Ünlü harf sentezi ve fazın anlamı

Slayttaki örnekte sentetik bir ünlü harf ("ah" sesi) beş sinüzoit bileşenden üretildi. Her bileşenin frekansı ve $X_k$ katsayısı (genliği ve fazı) verilmişti. Yapılacak iş, her bileşeni kosinüs olarak yazıp beş parçayı toplamak ve elde edilen $x(t)$'yi seslendirmektir. MATLAB'daki hazır `sound` fonksiyonu ile bu ses çalınabilir.

Genlik spektrumu ve faz spektrumu çizildi (ekrandan, 00:55:00). Genlik spektrumunda yaklaşık $\pm200$, $\pm400$, $\pm500$, $\pm1600$ ve $\pm1700$ Hz civarında çizgiler vardır; en büyükleri $\pm500$ Hz civarındadır. Faz spektrumu $-\pi/2$ ile $\pi/2$ arasında değerler alır ve pozitif ve negatif frekanslarda ters işaretlidir. <!-- BELİRSİZ: bileşenlerin tam frekans ve genlik değerleri karede yalnız grafikten okunabildi; tablo görülmedi. -->

**Fazın anlamı:** $5\cos(2\pi100t+90^\circ)$ işaretine $t=0$'da bakalım. Kosinüs normalde $t=0$'da en büyük değerini (burada 5) alır, ama $\cos90^\circ=0$ olduğu için işaret $t=0$'da sıfırdır. Demek ki işaret 90 derece kaydırılmıştır (ileri ya da geri, $-90$ da aynı yorumu verir). Faz bu kaymayı anlatır.

Beş bileşen toplanıp çizildiğinde periyodik bir dalga biçimi elde edilir; çizimde 10 ms'lik bir kısım gösterilmiştir ve bir noktadan sonra dalga kendini tekrar eder. Seslendirilen sesin kusursuz olmaması örnekleme frekansından kaynaklanabilir.

## 10. Fourier serisinin motivasyonu

Sinyaller ve sistemler gerçek dünya problemleriyle uğraşır. Bir sistemin nasıl davrandığı (kararlı mı, belli bir girişe $t=100$ anında ne çıkış verir) analiz edilmek istenir. Bunun için sistemin modeli kurulur. Hoca'ya göre model kurmak yüzde 99 diferansiyel denklem yazmak demektir: ikinci türev, birinci türev, fonksiyonun kendisi ve giriş $x(t)$ içeren bir denklem. Bize lazım olan ise $y(t)=f(x(t))$ biçiminde bir ifadedir.

Böyle bir denklem, $x+2=8$ gibi bilinenleri bir tarafa toplayarak çözülemez, çünkü $y$, $y'$ ve $y''$ birlikte bilinmemektedir. Diferansiyel denklem çözüm yöntemleri gerekir ve bu kısmen zordur. Frekans düzlemine geçilerek diferansiyel denklem çözmeden, cebirsel denklem çözer gibi sonuca ulaşılabilir. Ayrıca zaman düzleminde görülemeyen bazı özellikler frekans düzleminde kolayca görülür. Örneğin BIBO (sınırlı giriş, sınırlı çıkış) kararlılığı bazı sistemlerde zaman düzleminde çok zor, frekans düzleminde çok kolay belirlenir.

Slayttaki fikir (ekrandan, 01:00:00): giriş sinüzoitlerin doğrusal birleşimi ise

$$x(t)=A_1\cos(\omega_1t+\phi_1)+A_2\cos(\omega_2t+\phi_2)+A_3\cos(\omega_3t+\phi_3)+\cdots,\quad -\infty<t<\infty$$

doğrusallık (süperpozisyon) sayesinde her terim ayrı ayrı işlenir ve her giriş sinüzoidi bir çıkış sinüzoidi verir:

$$y(t)=B_1\cos(\omega_1t+\theta_1)+B_2\cos(\omega_2t+\theta_2)+B_3\cos(\omega_3t+\theta_3)+\cdots$$

Yani işareti sinüzoidal parçalara ayırmak diferansiyel denklemi çözmeyi kolaylaştırır; slayta göre bu Fourier'nin büyük fikriydi. Fourier, herhangi bir işaretin sonsuz sayıda sinüs ve kosinüs cinsinden yazılabileceğini matematiksel olarak göstermiştir. Bu derste periyodik işaretler için Fourier serisi, periyodik olmayanlar için Fourier dönüşümü kullanılacaktır.

**İşaret üzerinde değişiklik:** Bir işaretin genlikleri ya da fazları değiştirilerek biçimi değiştirilebilir. Slayttaki örnekte üç sinüzoidin toplamında önce fazlar sabit tutulup $A_1$ ve $A_2$ değiştirildi, sonra genlikler sabit tutulup fazlar değiştirildi; ikinci durumda dalga biçimi sanki simetriği alınmış gibi göründü. Sinüzoitler periyodik olduğu için toplamları da periyodiktir. Teoride parçaların toplamı işaretin kendisini verir; pratikte bilgisayar uygulamalarında genelde işaretin yüzde 90-95'ini oluşturan bileşenler yeterli görülür.

Ayrıştırma için işaretin periyodik olması, temel frekansın bilinmesi ve fazlarla genliklerin bulunması gerekir. Temel açısal frekans periyottan bulunur: $\omega_0=2\pi f_0=2\pi/T$.

## 11. Fourier serisinin üç biçimi

Fourier serisi birbirine tamamen eşdeğer üç farklı biçimde yazılır (ekrandan, 01:05:00). Her biri aynı bilgiyi farklı gösterir. Hangisinin kullanılacağı kısmen tercihe, kısmen yapılmak istenen işe bağlıdır; ikisi de deneyimle gelir. Biri bilinince diğer ikisi trigonometrik özdeşliklerle bulunur.

> **Hocanın vurgusu:** Karmaşık üstel biçim daha kolaydır, bu yüzden önerilir; örnekler genelde onun üzerinden çözülür. Sorularda biçimlerin nasıl türetildiği sorulmaz.

### 11.1 Genlik-faz biçimi

$$x(t)=A_0+\sum_{k=1}^{\infty}A_k\cos(k\omega_0t+\phi_k)$$

Temel frekans biliniyorsa katlarıyla çarpılır; frekans ve faz bilgileriyle kosinüslerin sonsuz toplamı kurulur.

### 11.2 Karmaşık üstel biçim

Genlik-faz biçimindeki her terime Euler formülü $\cos\theta=\frac12[e^{j\theta}+e^{-j\theta}]$ uygulanır (ekrandan, 01:15:00):

$$x(t)=\underbrace{A_0}_{\triangleq c_0}+\left[\underbrace{\tfrac{A_1}{2}e^{j\phi_1}}_{\triangleq c_1}e^{j1\omega_0t}+\underbrace{\tfrac{A_1}{2}e^{-j\phi_1}}_{\triangleq c_{-1}}e^{j(-1)\omega_0t}\right]+\left[\underbrace{\tfrac{A_2}{2}e^{j\phi_2}}_{\triangleq c_2}e^{j2\omega_0t}+\underbrace{\tfrac{A_2}{2}e^{-j\phi_2}}_{\triangleq c_{-2}}e^{j(-2)\omega_0t}\right]+\cdots$$

Parantez içindeki katsayılar $t$'ye bağlı değildir, sabit sayılardır; bunlara $c_k$ denir. $c_{-k}$, $c_k$'nin karmaşık eşleniğidir. Üstel kısımlar $e^{jk\omega_0t}$ biçimindedir. Sonuç:

$$x(t)=\sum_{k=-\infty}^{\infty}c_ke^{jk\omega_0t}$$

### 11.3 Sinüs-kosinüs biçimi

Genlik-faz terimi kosinüsün toplam formülüyle açılır:

$$A_1\cos(\omega_0t+\phi_1)=A_1\cos\phi_1\cos(\omega_0t)-A_1\sin\phi_1\sin(\omega_0t)$$

$A_1\cos\phi_1$ ve $-A_1\sin\phi_1$ sabit sayılardır; kosinüslü katsayıya $a_1$, sinüslü katsayıya $b_1$ denir. Bütün terimler için:

$$x(t)=a_0+\sum_{k=1}^{\infty}\left[a_k\cos(k\omega_0t)+b_k\sin(k\omega_0t)\right]$$

### 11.4 Biçimler arası dönüşümler

Slayttaki ilişki şeması (ekrandan, 01:35:00) üç biçimi şöyle bağlar. Genlik-faz biçimi "gerçek dünya fikirlerini düşünmek için", üstel biçim "matematik yapmak için" ($c_k$'ler fazör gibidir), sinüs-kosinüs biçimi "bazı özel senaryolar için" en uygunudur.

| Dönüşüm | Formüller |
|---|---|
| Genlik-faz → üstel | $c_0=A_0$, $c_k=\frac12A_ke^{j\theta_k}$, $c_{-k}=\frac12A_ke^{-j\theta_k}$ |
| Üstel → genlik-faz | $A_0=c_0$, $A_k=2\lvert c_k\rvert$, $\theta_k=\angle c_k$ |
| Genlik-faz → sinüs-kosinüs | $a_0=c_0$, $a_k=A_k\cos\theta_k$, $b_k=-A_k\sin\theta_k$ |
| Sinüs-kosinüs → genlik-faz | $A_0=a_0$, $A_k=\sqrt{a_k^2+b_k^2}$, $\theta_k=\tan^{-1}(-b_k/a_k)$ |
| Sinüs-kosinüs → üstel | $c_0=a_0$, $c_k=\frac12(a_k-jb_k)$, $c_{-k}=\frac12(a_k+jb_k)$ |
| Üstel → sinüs-kosinüs | $a_0=c_0$, $a_k=2\,\mathrm{Re}\{c_k\}$, $b_k=-2\,\mathrm{Im}\{c_k\}$ |

Hoca en çok üstel biçimden sinüs-kosinüs biçimine geçişi ($a_k=2\,\mathrm{Re}\{c_k\}$, $b_k=-2\,\mathrm{Im}\{c_k\}$) kullandıklarını söyledi. Sıfırıncı terimlerin diğerlerinden farklı olması DC bileşenden kaynaklanır: $c_0=A_0=a_0$, katsayı ikiye bölünmez. Formüllerin ezberlenmesine çok gerek olmadığını da ekledi.

### 11.5 Örnek: hazır genlik-faz biçimindeki işaret

Slayttaki örnek (ekrandan, 01:30:00):

$$x(t)=\cos(t)+0.5\cos(4t+\pi/3)+0.25\cos(8t+\pi/2),\qquad \omega_0=1$$

İşaret zaten genlik-faz biçimindedir. $1\cdot\omega_0$'lık terim $A_1$'dir. 2. ve 3. harmonik yoktur; 4 rad/s'lik terim $A_4$, 8 rad/s'lik terim $A_8$'dir.

- Genlik-faz: $A_1=1$, $A_4=0.5$, $A_8=0.25$ (diğer $A_k$ sıfır); $\theta_1=0$, $\theta_4=\pi/3$, $\theta_8=\pi/2$. DC bileşen yoktur.
- Üstel: $c_0=A_0$ olduğundan $c_0=0$. $c_k=\frac12A_ke^{j\theta_k}$:
  - $c_1=c_{-1}=0.5$ ($\theta_1=0$ olduğu için $e^{j0}=1$).
  - $c_4=0.25e^{j\pi/3}$, $c_{-4}=0.25e^{-j\pi/3}$.
  - $c_8=0.125e^{j\pi/2}$, $c_{-8}=0.125e^{-j\pi/2}$.

$$x(t)=\left[0.5e^{jt}+0.5e^{-jt}\right]+\left[0.25e^{j\pi/3}e^{j4t}+0.25e^{-j\pi/3}e^{-j4t}\right]+\left[0.125e^{j\pi/2}e^{j8t}+0.125e^{-j\pi/2}e^{-j8t}\right]$$

- Sinüs-kosinüs: $a_k=A_k\cos\theta_k$, $b_k=-A_k\sin\theta_k$.
  - $a_1=1\cdot\cos0=1$, $b_1=-1\cdot\sin0=0$.
  - $a_4=0.5\cos(\pi/3)=0.5\cdot0.5=0.25$; hoca bunu $\cos60^\circ$ üzerinden hesapladı.
  - $b_4=-0.5\sin(\pi/3)\approx-0.433$.
  - $a_8=0.25\cos(\pi/2)=0$, $b_8=-0.25\sin(\pi/2)=-0.25$.

$$x(t)=\cos t+0.25\cos4t-0.433\sin4t-0.25\sin8t$$

> **Ders sonrası not:** Slaytta $b_4=0.43$ ve $b_8=0.25$ yazıyor ve son satırda $+0.25\sin(8t)$ var. Slayttaki $b_k=-A_k\sin\theta_k$ formülüyle $b_4=-0.433$, $b_8=-0.25$ bulunur. $0.25\cos(8t+\pi/2)=-0.25\sin(8t)$ olduğundan doğru açılım yukarıdaki gibidir; python ile özgün işaretle karşılaştırıldı (en büyük fark yaklaşık $3\times10^{-7}$, yuvarlamadan).

Bu örnekte işaret hazır verildiği için sentez de dönüşüm de kolaydır. Asıl soru, bir işaret verildiğinde katsayıların analitik olarak nasıl bulunacağıdır.

## 12. Fourier serisi katsayılarının analitik bulunması

Bir işaret verildiğinde Fourier serisi katsayıları şu adımlarla bulunur:

1. İşaretin periyodik olup olmadığına bakılır. Periyodik olması, bütün $t$ değerleri için $x(t+T)=x(t)$ sağlayan bir $T$ bulunması demektir. Bu $T$ periyottur.
2. Temel periyot bulunur: sınavda örneğin bir kare dalga ya da basit bir üçgen dalga verilir ve kaç birim aralıkla kendini tekrar ettiğine bakılır.
3. Temel frekans $\omega_0=2\pi/T$ ile bulunur. Birimi radyan/saniyedir (pay radyan, payda saniye).
4. Herhangi bir noktadan başlayarak bir periyot boyunca integral alınır. Bu, dersin başında konuşulan konvolüsyona benzeyen integraldir:

$$c_k=\frac1T\int_{t_0}^{t_0+T}x(t)\,e^{-jk\omega_0t}\,dt$$

Bu integral $k$'nın bütün tam sayı değerleri için katsayıları verir. $k=0$ için $e^{0}=1$ olur ve integral

$$c_0=\frac1T\int_{t_0}^{t_0+T}x(t)\,dt$$

biçimine iner. Bu, DC offset ya da DC bileşen denen, frekansı sıfır olan bileşenin katsayısıdır.

$c_k$'ler bulunduktan sonra $a_k=2\,\mathrm{Re}\{c_k\}$ ve $b_k=-2\,\mathrm{Im}\{c_k\}$ ile sinüs-kosinüs biçimine geçilir. Doğrudan da hesaplanabilir: $a_0$ yine bir periyottaki ortalamadır, $a_k$ için $x(t)\cos(k\omega_0t)$'nin, $b_k$ için $x(t)\sin(k\omega_0t)$'nin bir periyot boyunca integrali alınır. Ancak $c_k$'ler bulununca bunlar da bulunmuş olacağından derste bu yolla soru çözülmeyecektir.

> **Ek bilgi (derste anlatılmadı):** Doğrudan sinüs-kosinüs formülleri yaygın olarak $a_0=\frac1T\int_T x(t)\,dt$, $a_k=\frac2T\int_T x(t)\cos(k\omega_0t)\,dt$, $b_k=\frac2T\int_T x(t)\sin(k\omega_0t)\,dt$ biçimindedir; $a_k$ ve $b_k$'deki $2/T$ çarpanı, $a_k=2\,\mathrm{Re}\{c_k\}$ ilişkisinden gelir.

**Sık kullanılacak integral.** Hoca öğrencilere $\int e^{\alpha x}dx$'in sonucunu sordu ($\alpha$ pozitif ya da negatif olabilir).

**Soru:** Sonuç $e^{x}/\alpha$ mı? **Cevap:** Hayır, $\dfrac{e^{\alpha x}}{\alpha}$'dır. Üstel aynen yazılır, $x$'in önündeki sabite bölünür. Bu integral çok kullanılacaktır.

## 13. Örnek: dikdörtgen darbe dizisi

Slayttaki örnek (ekrandan, 01:40:00): yüksekliği 1 olan darbeler $[0,1]$, $[-2,-1]$, $[2,3]$, ... aralıklarında bulunur, aralarda işaret sıfırdır.

**Periyot ve temel frekans.** İşaret 2 saniyelik aralıklarla kendini tekrar ettiği için periyodiktir ve $T=2$'dir. Temel frekans:

$$\omega_0=\frac{2\pi}{T}=\frac{2\pi}{2}=\pi\ \text{rad/s}$$

**İntegral sınırları.** Bir periyot boyunca herhangi iki nokta arasında analiz yapmak yeterlidir. İntegral sınırları kritik noktalara göre en az parçaya bölünerek seçilir: $t_0=0$ seçilip $[0,1]$ ve $[1,2]$ aralıklarına ayrılır.

$$c_k=\frac12\int_0^2x(t)e^{-jk\pi t}dt=\frac12\left[\int_0^1 1\cdot e^{-jk\pi t}dt+\int_1^2 0\cdot e^{-jk\pi t}dt\right]=\frac12\int_0^1e^{-jk\pi t}dt$$

İkinci integralin bir hükmü yoktur. Kalan integral alınır:

$$c_k=\frac12\left[\frac{1}{-jk\pi}e^{-jk\pi t}\right]_0^1=\frac{1}{-2jk\pi}\left[e^{-jk\pi}-1\right]$$

Paydayı karmaşıklıktan kurtarmak için pay ve payda $j$ ile çarpılır: paydada $-j\cdot j=1$ olur, payda $j$ kalır (ara adım eklendi):

$$c_k=\frac{j}{2k\pi}\left[e^{-jk\pi}-1\right]$$

**$e^{-jk\pi}$'nin değeri.** $e^{-jk\pi}=\cos k\pi-j\sin k\pi$'dir. Birim çemberde $k\pi$ açısı tek $k$ için ($\pi$, $3\pi$, $5\pi$) $-1$ noktasına, çift $k$ için ($2\pi$, $4\pi$) $+1$ noktasına düşer; sinüs her durumda sıfırdır. Yani

$$e^{-jk\pi}=\begin{cases}1, & k\ \text{çift}\\ -1, & k\ \text{tek}\end{cases}$$

- $k$ çift ve sıfırdan farklıysa köşeli parantez $1-1=0$ olur, $c_k=0$.
- $k$ tekse köşeli parantez $-2$ olur: $c_k=\dfrac{j}{2k\pi}(-2)=-\dfrac{j}{k\pi}$.

> **Hocanın vurgusu:** Bu formül $k=0$ için geçerli değildir (paydada $k$ var); $c_0$ ayrıca hesaplanmalıdır.

$$c_0=\frac12\int_0^1 1\cdot e^{-j0\pi t}dt=\frac12\int_0^1 1\,dt=\frac12$$

$c_0$, işaretin bir periyottaki alanının $T$'ye bölümüdür: alan $1\times1=1$, $T=2$, sonuç $\frac12$. Alan hesabıyla da bulunabilir. Özet (ekrandan, 01:45:00):

$$c_k=\begin{cases}\dfrac12, & k=0\\[4pt] 0, & k\ \text{çift},\ k\ne0\\[4pt] -\dfrac{j}{k\pi}, & k\ \text{tek}\end{cases}$$

**Sinüs-kosinüs biçimine geçiş.** $a_0=c_0=\frac12$. $c_k$'lerin ($k\ne0$) gerçel kısmı yoktur, bu yüzden $a_k=2\,\mathrm{Re}\{c_k\}=0$ ($k\ne0$). Tek $k$ için $\mathrm{Im}\{c_k\}=-\frac{1}{k\pi}$ olduğundan $b_k=-2\cdot\left(-\frac{1}{k\pi}\right)=\frac{2}{k\pi}$; çift $k$ için $b_k=0$.

$$a_k=\begin{cases}\dfrac12, & k=0\\[4pt] 0, & k\ne0\end{cases}\qquad b_k=\begin{cases}0, & k\ \text{çift}\\[4pt] \dfrac{2}{k\pi}, & k\ \text{tek}\end{cases}$$

$$x(t)=\frac12+\frac{2}{1\pi}\sin(1\omega_0t)+\frac{2}{3\pi}\sin(3\omega_0t)+\frac{2}{5\pi}\sin(5\omega_0t)+\cdots$$

Çift harmoniklerin olmaması, genliklerinin sıfır olması demektir. Üstel biçimde de yazılabilir:

$$x(t)=\cdots+\frac{-j}{-3\pi}e^{-j3\omega_0t}+\frac{-j}{-1\pi}e^{-j1\omega_0t}+\frac12+\frac{-j}{1\pi}e^{j1\omega_0t}+\frac{-j}{3\pi}e^{j3\omega_0t}+\cdots$$

Katsayılar python ile sayısal integralle doğrulandı ($c_1\approx-0.3183j$, $c_3\approx-0.1061j$, $c_5\approx-0.0637j$, çift $k$ için sıfır).

> **Ders sonrası not:** Hoca sinüs-kosinüs biçimine geçerken bir an "$C_0$ sıfır iken $A_0$ da sıfır olacak" dedi; slaytta ve yukarıdaki hesapta $a_0=c_0=\frac12$'dir.

Hoca, $\omega_0=1$ alınıp bu toplamın MATLAB'da çizdirilmesini önerdi: terim sayısı arttıkça kare dalgaya yaklaşan bir şekil görülür.

**Faz bilgisi.** Fazlar $\theta_k=\angle c_k$'den bulunur. Tek $k$'ler için $c_k$ negatif sanal olduğundan faz $-\pi/2$'dir; çift $k$'lerde ve $k=0$'da faz bilgisi yoktur. $-\pi/2$ fazlı kosinüs sinüse eşittir; bu, kosinüsü sinüs biçiminde yazmanın bir diğer yoludur.

## 14. Tek ve çift işaretler

Ayrıştırma, işareti kosinüs ve sinüsler cinsinden yazma işidir. Kosinüs çift, sinüs tek bir fonksiyondur. Buradan iki kolaylık çıkar:

- İşaret çiftse içinde sinüs bileşeni olmaz: $b_k=0$ olur ve $c_k$'ler gerçel sayılardan oluşur.
- İşaret tekse içinde kosinüs bileşeni olmaz: $a_k=0$ olur, $c_k$'ler sanaldır ve faz $\pm\pi/2$ kadardır.

Faz bilgisinden çok, bu durumun tespit edilebilmesi önemlidir. Dikdörtgen darbe dizisi örneği ne tek ne çifttir, bu yüzden kısa yol doğrudan kullanılamaz: $a_k$'ler ($k\neq0$) sıfır çıktı, üstel katsayılar sanal oldu ve faz $\pm\pi/2$ bulundu.


## 15. Fourier serisi spektrumu ve Parseval

Fourier serisi katsayıları bulununca spektrum çizilebilir (ekrandan, 01:50:00).

**Genlik-faz biçiminden: tek taraflı spektrum.**

- Yalnız pozitif frekanslar çizilir.
- $k>0$ için $A_k\ge0$; $A_0$ pozitif ya da negatif olabilir.
- $\theta_k$ radyan cinsindendir; $\theta_0=0$.

**Üstel biçimden: çift taraflı spektrum.**

- Her frekansın negatif karşılığı da çizilir ($k=\dots,-2,-1,0,1,2,\dots$).
- $c_k$'ler karmaşık olduğu için genlikleri $|c_k|$ alınır (sanal kısımdan kurtulmak için). Bütün $k$ için $|c_k|\ge0$'dır ve genlik spektrumu çift simetriktir.
- $\angle c_k$ radyan cinsindendir; $\angle c_0=0$ ya da $\pm\pi$; $\angle c_k=-\angle c_{-k}$ olduğundan faz spektrumu tek simetriktir.
- İki biçim $c_k=\frac12A_ke^{j\theta_k}$, $c_{-k}=\frac12A_ke^{-j\theta_k}$ ($k=1,2,3,\dots$) ile bağlanır.

Sınavda böyle bir işaret verilip basit bir spektrum, yani frekansa göre genlik değişimi çizdirilebilir. Spektrum hesabı özellik çıkarımında çok önemlidir. Hoca şu gözlemi de yaptı: frekans arttıkça genlik iyice azalır; baskın bileşenler düşük frekanslardadır ve bir yerden sonra yüksek frekanslı bileşenler önemsizleşir.

**Parseval teoremi.** Hoca bunun bu dersin konusu olmadığını belirterek kısaca değindi: ortalama güç zaman düzleminde hesaplanabildiği gibi frekans düzleminde de hesaplanabilir. Fourier serisi katsayılarının karelerinin toplamı zamandaki ortalama güce karşılık gelir; zaman düzlemine tekrar geçmeye gerek kalmaz.

> **Ek bilgi (derste anlatılmadı):** Periyodik işaretler için Parseval bağıntısı $P=\dfrac1T\int_T|x(t)|^2dt=\sum_{k=-\infty}^{\infty}|c_k|^2$ biçimindedir. Örneğin dikdörtgen darbe dizisinde sol taraf $\frac12$'dir; sağ taraf $\frac14+2\sum_{k>0,\ k\ \text{tek}}\frac{1}{k^2\pi^2}=\frac14+\frac14=\frac12$ verir.

## 16. Örnek: üstel parçalı periyodik işaret

Hoca bir örneğin daha üzerinden hızlıca geçti; bunun iki yıl önce sınavda sorulduğunu söyledi. İşaret yine periyodiktir: $0\le t<1$ aralığında $x(t)=e^{-t}$, $1\le t<2$ aralığında $0$. Periyot $T=2$, temel frekans $\omega_0=\pi$'dir.

$$c_k=\frac12\int_0^2x(t)e^{-jk\pi t}dt=\frac12\int_0^1e^{-t}e^{-jk\pi t}dt=\frac12\int_0^1e^{-(1+jk\pi)t}dt$$

Üslü sayıların özelliğiyle üsler birleştirildi; $t$'nin önündeki $-(1+jk\pi)$ ifadesi integral sonucunda paydaya geçer:

$$c_k=\frac12\cdot\frac{1-e^{-(1+jk\pi)}}{1+jk\pi}=\frac{1-e^{-1}e^{-jk\pi}}{2(1+jk\pi)}$$

$e^{-jk\pi}=\cos k\pi-j\sin k\pi$'de sinüs her zaman sıfırdır; kosinüs tek $k$ için $-1$, çift $k$ için $+1$'dir. Yani $e^{-jk\pi}=(-1)^k$ ve

$$c_k=\frac{1-(-1)^ke^{-1}}{2(1+jk\pi)}$$

Örneğin $k=1$ için $(-1)^1=-1$ olduğundan:

$$c_1=\frac{1+e^{-1}}{2(1+j\pi)}$$

$c_{-1}$ de benzer biçimde ($k=-1$ konarak) bulunur. Sınavda böyle bir işaret verilip "ilk iki $c_k$ katsayısını yazınız, bu katsayılardan $a_k$ ve $b_k$'leri bulunuz" denebilir. Bu işaretin genlik ve faz spektrumları da $c_k$'ler üzerinden çizildi.

Sonuç python ile sayısal integralle doğrulandı: $c_0\approx0.3161$ ($=\frac{1-e^{-1}}{2}$), $c_1\approx0.0629-0.1977j$, $c_{-1}\approx0.0629+0.1977j$.

## 17. Vize sorularının çözümü

Dersin sonunda ara sınav soruları ve çözümleri ekranda gösterildi. Sorular ve çözümler aşağıdaki "Örnek Sorular" bölümünde verilmiştir. Hocanın genel uyarıları şunlardır:

- Zaman dönüşümünde önce öteleme, sonra ölçekleme ya da tersleme yapılırsa işlem daha rahat olur. Her dönüşüm $t$ üzerinde yapılır; $x(2t)$ elde edildikten sonra $t$ yerine $t-1$ konursa $x(2t-2)$ olur, bu yaygın bir hatadır.
- Konvolüsyon yalnız DZD sistemlerde tanımlı bir giriş-çıkış işlemidir; doğrusal olmayan sistemin çıkışı konvolüsyonla bulunamaz.
- Konvolüsyonda işaretlerin bağıntısı $t$ cinsinden yazılmalıdır ($x(t)=t/3$ gibi); $x(t)$ ifadesinin içinde $x$ kullanmak anlamsızdır. İntegral değişkeni ($\tau$ ya da $\lambda$) ile $t$ karıştırılmamalı, integral sınırları doğru yazılmalıdır.

## Örnek Sorular

### Soru 1: Zaman dönüşümü (ekrandan, 01:55:00)

Sürekli zamanlı $x(t)$ işareti grafikle verilmiştir. Karedeki grafiğe göre $x(t)$:

| Aralık | $x(t)$ |
|---|---|
| $t<-2$ | 0 |
| $-2\le t<-1$ | $-1$'den $0$'a doğrusal artan ($x(t)=t+1$) |
| $-1\le t<0$ | 1 |
| $0\le t<1$ | 2 |
| $1\le t\le2$ | $2$'den $0$'a doğrusal azalan ($x(t)=4-2t$) |
| $t>2$ | 0 |

Aşağıdaki işaretleri çiziniz: a) $f(t)=x(2t-1)$, b) $g(t)=5x(-t+1)$.

> **Çözüm (derste verilen):** a) Sağa 1 ötele, sonra 2 ile ölçekle (sıkıştır). Önce $x(t-1)$ elde edilir; sonra $t$ yerine $2t$ konur ve $x(2t-1)$ bulunur. Ters sırada yapılırsa $x(2t)$'den sonra $t$ yerine $t-0.5$ konmalıdır. b) 1 ötele, zamanda tersle ve genliği 5 ile çarp.

Karedeki çözüm grafikleri ve hesap şöyledir (ara adım eklendi):

| $f(t)=x(2t-1)$ aralığı | Değer |
|---|---|
| $-0.5\le t<0$ | $-1$'den $0$'a doğrusal |
| $0\le t<0.5$ | 1 |
| $0.5\le t<1$ | 2 |
| $1\le t\le1.5$ | $2$'den $0$'a doğrusal |
| diğer | 0 |

| $g(t)=5x(-t+1)$ aralığı | Değer |
|---|---|
| $-1\le t<0$ | $0$'dan $10$'a doğrusal |
| $0\le t<1$ | 10 |
| $1\le t<2$ | 5 |
| $2\le t\le3$ | $0$'dan $-5$'e doğrusal |
| diğer | 0 |

### Soru 2: Sistem özellikleri (ekrandan, 02:00:00)

Giriş-çıkış ilişkisi $y(t)=3x^2(t)+5t\,x(t)$ olan sistemin doğrusallık, zamanla değişmezlik, bellek, nedensellik ve kararlılık özelliklerini inceleyiniz. b) Bu sistemin çıkışı konvolüsyonla hesaplanabilir mi? <!-- BELİRSİZ: soru metninin tamamı karede görünmedi; sistem denklemi çözüm satırından ($y_2(t)=3x(t-T)^2+5(t-T)x(t-T)$) ve altyazıdan kuruldu. -->

> **Çözüm (derste verilen):**
>
> - Doğrusallık: $x_1$ ve $x_2$'nin toplamı verildiğinde çıkış, ayrı ayrı çıkışların toplamına eşit olmaz (kare terim yüzünden). Sistem doğrusal değildir. Yalnız toplamsallığın ya da yalnız çarpımsallığın bozulduğunu göstermek de yeterlidir.
> - Zamanla değişmezlik: Girişi $T$ kadar ötelenmiş işaretin çıkışı $3x^2(t-T)+5t\,x(t-T)$'dir. Çıkışın $T$ kadar ötelenmişi ise $y(t-T)=3x^2(t-T)+5(t-T)x(t-T)$'dir. İkisi eşit olmadığı için sistem zamanla değişendir.
> - Bellek: Yalnız o andaki giriş kullanılır; sistem belleksizdir (hafızasızdır).
> - Nedensellik: Gelecekteki girişe ihtiyaç yoktur; sistem nedenseldir.
> - Kararlılık: Derste ve cevap anahtarında sınırlı giriş için çıkışın sınırlı kaldığı, sistemin BIBO kararlı olduğu söylendi.
> - b) Konvolüsyon yalnız DZD sistemlerde tanımlıdır. Sistem doğrusal olmadığı için konvolüsyon hesabı kullanılamaz.

> **Ders sonrası not:** Kararlılık sonucu düzeltilmelidir. $5t\,x(t)$ terimi $t$ ile çarpıldığı için sınırlı bir giriş sınırsız çıkış verebilir: $x(t)=1$ için $y(t)=3+5t$ olur ve $t\to\infty$'da sınırsız büyür. Bu yüzden sistem BIBO kararlı değildir.

### Soru 3: Boşluk doldurma ve doğru/yanlış (ekrandan, 02:00:00)

a) 5 dakikalık bir müzik Hi-Res Audio kalitesinde (96 kHz) kaydedilecektir. Bu işlemin kayıpsız olması için müzik içindeki enstrümanlar en fazla ...... frekansa sahip olmalıdır.

> **Çözüm (derste verilen):** Örnekleme frekansı 96 kHz ise örneklenecek işaretin en yüksek frekansı bunun yarısı, 48 kHz olmalıdır. Soru tersinden sorulmuştur: 500 Hz'lik bir işaret en az 1000 Hz ile örneklenmelidir.

b) Analog işaretlerin sayısal işarete dönüştürülmesinde meydana gelecek kayıp miktarı örnekleme frekansı veya nicemleme seviyesi ile doğru orantılıdır. (Doğru / Yanlış)

> **Çözüm (derste verilen):** Yanlış. Kayıp, örnekleme frekansı ve nicemleme seviyesiyle ters orantılıdır: ne kadar sık örneklenir ve ne kadar çok bit kullanılırsa hata o kadar azalır.

c) $64\times64$ boyutlu bir ikon dosyası 256 farklı renk içermektedir. Bu dosya bellekte ...... KiloBayt yer kaplar.

> **Çözüm (derste verilen):** 256 renk 8 bit, yani 1 bayt demektir. $64\times64\times1=2^{12}$ bayt $=2^2\times2^{10}$ bayt $=4$ KB. "$2^{12}$ KB" cevabı çok büyük ve yanlıştır. (Python ile doğrulandı: $64\cdot64\cdot8/8/1024=4$.)

d) Sayısal bir işaretin $x[n]$ örnek sayısını üç katına çıkarmak için $x[n/3]$ dönüşümü yapılabilir. (Doğru / Yanlış)

> **Çözüm (derste verilen):** Doğru. $x[n/3]$ işareti açar (genişletir).

e) $y[n]=y[n-1]+x[n]+x[n-1]$ sistemi bellekli / belleksiz ve nedensel / nedensel olmayan bir sistemdir.

> **Çözüm (derste verilen):** Belleklidir, çünkü $n-1$ anındaki değerlere ihtiyaç duyar. Nedenseldir, çünkü yalnız şimdiki ve geçmiş değerleri kullanır.

f) $y(t)=\sin(500\pi t)$ analog işareti $f_s=500$ Hz ile örneklendiğinde ...... sayısal işareti elde edilir. Bu işlem sonunda örtüşme (aliasing) oluşur / oluşmaz.

> **Çözüm (derste verilen):** $t$ yerine $n/f_s$ yazılır: $\sin(500\pi\cdot n/500)=\sin(\pi n)$. İşaretin frekansı 250 Hz'dir, örnekleme frekansı bunun iki katı olduğu için örtüşme oluşmaz denildi.

> **Ders sonrası not:** Tam sayı $n$ için $\sin(\pi n)=0$'dır (python ile kontrol edildi); yani bu örnekleme sonunda bütün örnekler sıfır çıkar ve işaret kaybolur. Örnekleme teoremi kesin olarak $f_s>2f_{\max}$ ister. $f_s=2f_{\max}$ sınır durumdur ve sinüs için örneklerin hepsi sıfıra düşebilir.

### Soru 4: Konvolüsyon (ekrandan, 02:00:00 ve 02:05:00)

$x(t)$, $0\le t\le3$ aralığında $0$'dan $1$'e doğrusal artan rampa (dışında sıfır), $v(t)$, $-1\le t\le1$ aralığında 1 olan dikdörtgen darbe (dışında sıfır) olarak verilmiştir. İşaretlerin bağıntısını yazınız, $y(t)=x(t)*v(t)$ sonucunu adım adım hesaplayınız ve oluşan $y(t)$ işaretini yaklaşık olarak çiziniz.

> **Çözüm (derste verilen):**
>
> **Bağıntılar:** $x(t)=t/3$ ($0\le t\le3$), $v(t)=1$ ($-1\le t\le1$). Basamak fonksiyonu $u(t)$ ile yazmak da kabul edildi.
>
> **Hazırlık:** Değişken dönüşümü yapılır ($t\to\lambda$). Kısa olan işaret ($v$) terslenir ve $t$ kadar kaydırılır; $v(t-\lambda)$'nın kenarları $t-1$ ve $t+1$ olur. Önce $-\infty$'a götürülüp sağa doğru gezdirilir.
>
> - **Durum 1, $t<-1$:** Örtüşme yoktur, $y(t)=0$.
> - **Durum 2, $-1\le t\le1$:** Örtüşme $0$ ile $t+1$ arasındadır:
>   $y(t)=\int_0^{t+1}1\cdot\frac{\lambda}{3}d\lambda=\left[\frac{\lambda^2}{6}\right]_0^{t+1}=\frac{(t+1)^2}{6}$.
> - **Durum 3, $1\le t\le2$:** Darbe tamamen rampanın içindedir:
>   $y(t)=\int_{t-1}^{t+1}\frac{\lambda}{3}d\lambda=\left[\frac{\lambda^2}{6}\right]_{t-1}^{t+1}=\frac{2t}{3}$.
> - **Durum 4, $2\le t\le4$:** Darbe rampadan çıkmaya başlar:
>   $y(t)=\int_{t-1}^{3}\frac{\lambda}{3}d\lambda=\left[\frac{\lambda^2}{6}\right]_{t-1}^{3}=-\frac{t^2-2t-8}{6}$.
> - **Durum 5, $t\ge4$:** Örtüşme yoktur, $y(t)=0$.
>
> $$y(t)=\begin{cases}0, & t<-1\\ (t+1)^2/6, & -1\le t\le1\\ 2t/3, & 1\le t\le2\\ -(t^2-2t-8)/6, & 2\le t\le4\\ 0, & t>4\end{cases}$$
>
> **Çizim:** $-1$'den $1$'e parabolik artış ($0$'dan $2/3$'e), $1$'den $2$'ye doğrusal artış ($2/3$'ten $4/3$'e), $2$'den $4$'e parabolik azalış ($4/3$'ten $0$'a), sonra sıfır.

Sonuç python ile sayısal konvolüsyonla karşılaştırıldı; parçalar birbirine sürekli bağlanır ($t=1$'de $2/3$, $t=2$'de $4/3$, $t=4$'te $0$).

> **Ders sonrası not:** Hoca son parçayı sözlü olarak "$t^2-2t-8$" diye okudu; ekrandaki çözümde başında eksi işareti ve $1/6$ çarpanı vardır: $-(t^2-2t-8)/6$.

### Soru 5: Temel frekans (derste sözlü, 00:48:47)

$x(t)=10+14\cos(2\pi\,100\,t-\pi/3)+8\cos(2\pi\,250\,t+\pi/2)$ işaretinin temel frekansı kaçtır?

> **Çözüm (derste verilen):** Frekansların en büyük ortak böleni alınır: $\gcd(100,250)=50$ Hz. 100 Hz ikinci, 250 Hz beşinci harmoniktir; diğer harmoniklerin genliği sıfırdır.

### Soru 6: Sık kullanılan integral (derste sözlü, 01:35:35)

$\int e^{\alpha x}\,dx$ nedir? ($\alpha$ pozitif ya da negatif olabilir.)

> **Çözüm (derste verilen):** $\dfrac{e^{\alpha x}}{\alpha}+C$. Sabit terim derste yazılmadı.

## Dersin Toparlaması

Bu derste frekans düzlemine giriş yapıldı. Herhangi bir işaretin genliği, frekansı ve fazı belli kosinüslerin toplamı olarak yazılabileceği, bunun ses analizi, DTMF çözme ve gürültü giderme gibi işlerde ayırt edici özellik sağladığı gösterildi. Euler formülüyle kosinüs ve sinüs, pozitif ve negatif frekanslı iki karmaşık üstelin toplamı olarak yazıldı; faz bu üstellerin katsayısına $e^{\pm j\varphi}$ çarpanı olarak girdi. Temel frekansın frekansların en büyük ortak böleni olduğu, harmoniklerin bunun katları olduğu öğrenildi. Fourier serisinin genlik-faz, karmaşık üstel ve sinüs-kosinüs biçimleri ve aralarındaki dönüşümler kuruldu. Katsayılar, bir periyot boyunca alınan $c_k=\frac1T\int_T x(t)e^{-jk\omega_0t}dt$ integraliyle dikdörtgen darbe dizisi ve üstel parçalı işaret için hesaplandı. Tek ve çift işaretlerdeki kolaylıklar ile tek ve çift taraflı spektrumun özellikleri görüldü.

Dersin son kısmında ara sınavdaki zaman dönüşümü, sistem özellikleri, örnekleme ve bellek, konvolüsyon soruları çözüldü. Sonraki derste dikdörtgen darbe dizisine benzer bir örneğin MATLAB'da kodlanması ve ardından Fourier dönüşümüne geçilmesi planlandı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
