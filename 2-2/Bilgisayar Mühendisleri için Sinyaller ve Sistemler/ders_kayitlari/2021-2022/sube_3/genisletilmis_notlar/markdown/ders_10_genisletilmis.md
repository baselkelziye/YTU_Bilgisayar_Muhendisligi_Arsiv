# Ders 10 Genişletilmiş Notu: Laplace Dönüşümü: Tanım, Yakınsama Bölgesi, Özellikler ve Ters Dönüşüm

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Fourier Dönüşümünün Alınamadığı Bir İşaret
- 2. Laplace Dönüşümüne Geçiş
- 3. Laplace Dönüşümünün Tanımı ve İlk Örnek
- 4. Aynı Dönüşüm, Farklı İşaret: Yakınsama Bölgesinin Önemi
- 5. ROC Kuralları, Kutuplar ve Sıfırlar
- 6. Ters Laplace Dönüşümüne Giriş ve Basit Kesirler
- 7. İki Taraflı Laplace Dönüşümünün Özellikleri
- 8. Diferansiyel Denklemlere Uygulama: Birinci Mertebe
- 9. Temel Dönüşüm Çiftleri ve Özelliklerle Türetme
- 10. Ters Laplace Dönüşümü Örnekleri
- 11. RC Devresinin Çözümü ve Yüksek Mertebeden Türevler
- 12. Basit Kesirler, Kutup-Sıfır Diyagramı ve Kararlılık
- 13. Ek Örnekler: Transfer Fonksiyonu ve ROC'a Göre Ters Dönüşüm
- 14. Katlı ve Karmaşık Kökler
- 15. Başlangıç ve Son Değer Teoremleri
- Örnek Sorular

## 1. Fourier Dönüşümünün Alınamadığı Bir İşaret

Önceki derste sürekli zamanlı Fourier dönüşümü işlenmişti. Bu ders, Fourier dönüşümünün her zaman bir sonucu olmadığını gösteren bir örnekle başladı. İşaret

$$
x(t)=e^{5t}u(t)
$$

olsun. Dönüşüm tablodan değil, doğrudan tanımdan hesaplanır:

$$
X(\omega)=\int_{-\infty}^{\infty}e^{5t}u(t)\,e^{-j\omega t}\,dt=\int_{0}^{\infty}e^{(5-j\omega)t}\,dt=\frac{e^{(5-j\omega)t}}{5-j\omega}\Bigg|_{0}^{\infty}.
$$

$u(t)$ nedeniyle alt sınır $0$ olur. Üst sınırda $e^{5t}$ sonsuza gider, alt sınır ise $\dfrac{1}{5-j\omega}$ verir. Sonuç sonsuzdur. Bir işaretin Fourier dönüşümünün var olması için integralinin sonlu olması gerekir; burada öyle değildir, yani bu işaretin Fourier dönüşümü yoktur. İşaret çizilirse $t$ büyüdükçe sürekli artan bir eğridir ve altındaki alan da sınırsız büyür.

Buradan şu soru doğar: Bu tür işaretleri başka bir yolla, belli koşullar altında analiz edebilir miyiz? Cevap Laplace dönüşümüdür. Laplace dönüşümü Fourier dönüşümünün genelleştirilmiş bir halidir.

## 2. Laplace Dönüşümüne Geçiş

Hoca dersin genel haritasını hatırlattı (ekrandan, 00:15:00). Sürekli zamanda diferansiyel denklemler, ayrık zamanda fark denklemleri vardır. Sürekli zamanda integral, ayrık zamanda toplam kullanılır. Sürekli zamanda Fourier serisi ve Fourier dönüşümüyle frekans yanıtı incelendi. Sürekli zamanlı sistemler için genelleştirilmiş dönüşüm Laplace dönüşümüdür. Ayrık zamandaki karşılığı Z dönüşümüdür.

Slaytta Fourier dönüşümünün hangi koşullarda kullanılabildiği özetlendi (ekrandan, 00:20:00):

- Sistem sıfır durumdadır (zero state).
- Dürtü yanıtı $\displaystyle\int_{-\infty}^{\infty}|h(t)|\,dt<\infty$ koşulunu sağlar.
- Giriş $\displaystyle\int_{-\infty}^{\infty}|x(t)|\,dt<\infty$ koşulunu sağlar.

Son iki koşula "mutlak integrallenebilirlik" (absolutely integrable) denir. Slayttaki notlara göre sinüzoidler ve birim basamak bu koşulu sağlamadığı halde Fourier ile işlenebilen birkaç istisnadandır. Frekans yanıtı yalnız bu üç koşul altında kullanılabilen bir araçtır. Laplace dönüşümü ise bu koşullar sağlanmadığında da kullanılabilir.

Hoca Laplace dönüşümünün iki kullanımından söz etti. Birincisi sıfır durumlu, doğrusal ve zamanla değişmez sistemlerde transfer fonksiyonu üzerinden analizdir; burada işaret mutlak integrallenebilir olmayabilir. İkincisi sıfır olmayan başlangıç durumlu sistemlerin diferansiyel denklemler yoluyla çözümüdür.

## 3. Laplace Dönüşümünün Tanımı ve İlk Örnek

### 3.1 Tanım

Fourier integralinde $e^{-j\omega t}$ çekirdeği vardır. Integral ıraksadığında bunu aşmak için $j\omega$'nın yanına sabit bir gerçel sayı $\sigma$ eklenir ve

$$
s=\sigma+j\omega
$$

tanımlanır. Laplace dönüşümü

$$
X(s)=\int_{-\infty}^{\infty}x(t)\,e^{-st}\,dt
$$

olur. $s$'nin bir gerçel kısmı ($\sigma$) ve bir sanal kısmı ($\omega$) vardır. Bu bir integral dönüşümü olduğu için integralden sonra $t$'ler gider, sonuçta yalnız $s$ kalır.

Dönüşüm iki biçimde yapılır. İki taraflı (bilateral) dönüşümde sınırlar $-\infty$ ile $+\infty$'dur. Tek taraflı (unilateral) dönüşümde sınırlar $0$ ile $\infty$'dur. İşarette $u(t)$ ya da $u(-t)$ gibi çarpanlar olduğunda sınırlar buna göre daralır.

Sonuç, yatay ekseni gerçel kısım ($\sigma$), dikey ekseni sanal kısım ($j\omega$) olan $s$ düzleminde incelenir. Bu düzlemde sistemin kutupları, sıfırları ve integralin alınabildiği bölge, yani yakınsama bölgesi (Region of Convergence, ROC) gösterilir.

### 3.2 Örnek: $e^{-bt}u(t)$

Slayttaki örnek (ekrandan, 00:25:00): $x(t)=e^{-bt}u(t)$, $b\in\mathbb{R}$. Bu nedensel (causal) bir işarettir. Tanımdan:

$$
X(s)=\int_0^\infty e^{-bt}e^{-st}\,dt=\int_0^\infty e^{-(s+b)t}\,dt=\frac{-1}{s+b}\Big[e^{-(s+b)t}\Big]_{t=0}^{t=\infty}=\frac{-1}{s+b}\Big[\lim_{t\to\infty}e^{-(s+b)t}-1\Big].
$$

Kritik olan limittir. Üst sınırda üs $-(s+b)\cdot\infty$ olur. Parantez içi pozitifse $e^{-\infty}=\dfrac{1}{e^{\infty}}=0$ olur ve sorun çıkmaz. Negatifse terim sonsuza gider ve integral alınamaz. Bu yüzden koşul $\mathrm{Re}\{s\}+b>0$'dır. Alt sınırda $e^0=1$ gelir. Sonuç

$$
X(s)=\frac{1}{s+b},\qquad \mathrm{Re}\{s\}=\sigma>-b .
$$

Paydayı sıfır yapan $s=-b$ kritik noktadır. Bu noktanın sağındaki bütün değerler için dönüşüm geçerlidir. $\sigma>-b$ seçildiğinde $e^{-(\sigma+b)t}$ sönen bir işarettir ve integrali bir yerde sonlanır. $\sigma<-b$ seçilirse işaret büyür ve integral alınamaz.

Laplace dönüşümünde Fourier'den farklı olarak sonucun yanında ek bir koşul (ROC) da yazılır. Tablolarda iki bilgi birlikte bulunmalıdır.

- $b>0$ ise ROC $j\omega$ eksenini içerir; bu durumda hem Fourier hem Laplace dönüşümü vardır.
- $b<0$ ise ROC $j\omega$ eksenini içermez; Fourier dönüşümü yoktur, ama kısıtlı koşul altında Laplace dönüşümü vardır.

### 3.3 Fourier ile Laplace arasındaki bağ

Fourier dönüşümünde $j\omega$ yerine $\sigma+j\omega$ konunca Laplace dönüşümü elde edilir. $\sigma=0$ seçilirse Laplace dönüşümü Fourier dönüşümüne eşit olur. Yani ROC $j\omega$ eksenini içeriyorsa Fourier dönüşümü Laplace dönüşümünün içindedir ve $s$ yerine $j\omega$ konarak doğrudan bulunur. Örneğin $\dfrac{1}{s+a}$, ROC $j\omega$ eksenini içeriyorsa $\dfrac{1}{j\omega+a}$ Fourier dönüşümüne karşılık gelir.

## 4. Aynı Dönüşüm, Farklı İşaret: Yakınsama Bölgesinin Önemi

Ters dönüşüme geçmeden önce ROC'un önemini gösteren iki örnek çözüldü (ekrandan, 00:35:00).

### 4.1 Sağ taraflı işaret

$x(t)=e^{-at}u(t)$, $a>0$:

$$
X(s)=\int_{-\infty}^{\infty}e^{-at}u(t)e^{-st}dt=\int_0^\infty e^{-(a+s)t}dt=\frac{-e^{-(s+a)t}}{s+a}\Bigg|_0^\infty=0+\frac{1}{s+a}=\frac{1}{s+a}.
$$

Üst sınırda sıfır gelmesi için $s+a>0$, yani $\mathrm{Re}\{s\}>-a$, $\sigma>-a$ olmalıdır. Paydayı sıfırlayan $\sigma+a=0$, yani $\sigma=-a$ noktası kutuptur ve çarpı ($\times$) ile gösterilir. ROC kutbun sağındaki yarı düzlemdir.

### 4.2 Sol taraflı işaret

$x_2(t)=-e^{-at}u(-t)$:

$$
X(s)=\int_{-\infty}^{\infty}-e^{-at}u(-t)e^{-st}dt=\int_{-\infty}^{0}-e^{-(a+s)t}dt=\frac{e^{-(s+a)t}}{s+a}\Bigg|_{-\infty}^{0}=\frac{1}{s+a}-0=\frac{1}{s+a}.
$$

$u(-t)$ nedeniyle integral $-\infty$ ile $0$ arasındadır. $t=0$'da $e^0=1$ gelir. $t=-\infty$'da terimin sıfıra gitmesi için üsteki ifadenin $-\infty$ olması gerekir; bu da $s+a<0$, yani $\sigma<-a$ demektir. Sonuç yine $\dfrac{1}{s+a}$'dır ama ROC bu kez kutbun solundaki yarı düzlemdir.

İki işaret farklı, dönüşümleri aynıdır. Ayırt edici olan ROC'tur. $\sigma<-a$ ROC'u sol taraflı (sıfırdan küçük zamanlarda var olan) bir işarete, $\sigma>-a$ ROC'u sağ taraflı bir işarete karşılık gelir. Ters dönüşümde hangi işarete dönüleceği bu bilgiden anlaşılır.

> **Hocanın vurgusu:** Bu kısmın çok iyi anlaşılması gerekir; ters dönüşümde de ROC'a bakarak hangi işarete dönüleceğine karar verilecek.

## 5. ROC Kuralları, Kutuplar ve Sıfırlar

Hoca ROC ile ilgili notları elle yazdı (ekrandan, 00:40:00):

- ROC $j\omega$ eksenini kapsıyorsa Fourier dönüşümü mevcuttur. Örneğin $a>0$ iken $\sigma=0$ seçilebildiği için $e^{-at}u(t)$'nin Fourier dönüşümü vardır.
- $s=-a$ için $\dfrac{1}{s+a}$ sonsuzdur. Bu nokta sistemin kutbudur (pole) ve $\times$ ile gösterilir.
- Laplace dönüşümünde payı sıfır yapan değerler sistemin sıfırlarıdır (zero) ve $\circ$ ile gösterilir.
- $x(t)$ sağ taraflı ise ROC en büyük kutbun sağındadır.
- $x(t)$ sol taraflı ise ROC en küçük kutbun solundadır.

### 5.1 Örnek: iki kutuplu işaret

$$
x(t)=3e^{-2t}u(t)-2e^{-t}u(t)
$$

Doğrusallık nedeniyle her terimin dönüşümü ayrı alınır. $e^{at}$'nin dönüşümü $\dfrac{1}{s-a}$ olduğundan üsteki işaret eksi ise paydada artı, artı ise eksi gelir:

$$
X(s)=\frac{3}{s+2}-\frac{2}{s+1}.
$$

İki terim de sağ taraflıdır (integral sınırları $0$ ile $\infty$). Birinci terim için $\sigma>-2$, ikinci terim için $\sigma>-1$ gerekir (ekrandan, 00:45:00). Kutuplar $-2$ ve $-1$'dedir. İşaret sağ taraflı olduğundan ROC en büyük kutbun, yani $-1$'in sağıdır: $\sigma>-1$. Bu bölge $j\omega$ eksenini içerdiği için Fourier dönüşümü de vardır.

Ortak payda alınırsa:

$$
X(s)=\frac{3(s+1)-2(s+2)}{(s+2)(s+1)}=\frac{s-1}{(s+2)(s+1)} .
$$

Payı sıfırlayan $s-1=0$'dan $s=1$'de bir sıfır vardır. Bu bilgilerle işaretin kutup-sıfır diyagramı çizilir: $-2$ ve $-1$'de çarpı, $1$'de daire, ROC $-1$'in sağı.

Buradan bir not daha çıkar: ROC kutup içermez, sıfır içerebilir. Bu örnekte $s=1$'deki sıfır ROC'un içindedir.

## 6. Ters Laplace Dönüşümüne Giriş ve Basit Kesirler

Ters Laplace dönüşümü aslında ROC içinde bir doğru boyunca alınan karmaşık bir kontur integralidir ($X(s)e^{st}$'nin integrali). Bu yol zordur. Bunun yerine bilinen dönüşüm kurallarından yararlanılır: $X(s)$ basit kesirlere ayrılır ve her parça Laplace tablosundan geri çevrilir. Bu yüzden basit kesirlere ayırma iyi bilinmelidir.

Hocanın verdiği genel kalıplar:

- Farklı birinci dereceden çarpanlar: $\dfrac{s+5}{(s-3)(s-7)}=\dfrac{A}{s-3}+\dfrac{B}{s-7}$; $A$ ve $B$ bulunur.
- Paydada ikinci dereceden, çarpanlara ayrılmayan bir çarpan varsa (örneğin $s^2+5s-7$ türü), onun payı bir derece düşük olur: $Cs+D$.
- Katlı kök varsa, örneğin $(s-7)^2$, hem $\dfrac{B}{s-7}$ hem $\dfrac{E}{(s-7)^2}$ terimi yazılır.

Hoca, kalkülüs derslerinde Laplace ve basit kesirler üzerine hazırlanmış kısa bir özetin örnek çözümler için yararlı olduğunu söyledi.

## 7. İki Taraflı Laplace Dönüşümünün Özellikleri

Fourier ile Laplace arasındaki bağ nedeniyle özellikler Fourier özelliklerine benzer (ekrandan, 00:45:00).

- **Doğrusallık:** $ax(t)+by(t)\leftrightarrow aX(s)+bY(s)$. Önceki örnekte iki parçalı işaretin dönüşümü bu yüzden ayrı ayrı alındı.
- **Zamanda kaydırma:** $x(t-c)\leftrightarrow e^{-cs}X(s)$. Gecikmiş işaret ayrı bir işaret gibi düşünülmeden $e^{-cs}$ ile çarpılır. Fourier'deki $e^{-j\omega c}$ ile karşılaştırılabilir; $s=\sigma+j\omega$ olduğu unutulmamalıdır.
- **Zamanda türev:** Fourier'de türev $j\omega$ ile çarpmaydı. Laplace'ta $j\omega$ yerine $s$ geldiği için türev $s$ ile çarpmadır: $\dfrac{dx}{dt}\leftrightarrow sX(s)$.
- **Zamanda integral:** İntegrali alınmış bir fonksiyonun Laplace'ını yeniden hesaplamaya gerek yoktur; $X(s)$ $\dfrac{1}{s}$ ile çarpılır.

> **Hocanın vurgusu:** Türev deyince $s$ ile çarp, integral deyince $s$'ye böl. Diferansiyel denklemlerin Laplace ile çözümünde bu çok kolaylık sağlar.

- **Zaman ölçekleme:** $g(at)\leftrightarrow\dfrac{1}{|a|}G\!\left(\dfrac{s}{a}\right)$ (ekrandan, 02:05:00).
- **$t^n$ ile çarpma:** $s$ düzleminde $n$'inci türev alınır ve $(-1)^n$ ile çarpılır: $t^n x(t)\leftrightarrow(-1)^n\dfrac{d^n X(s)}{ds^n}$.
- **$e^{at}$ ile çarpma:** $s$ düzleminde kaydırma; $s$ yerine $s-a$ yazılır.
- **Sinüs ve kosinüs ile çarpma:** $s$ düzleminde $j\omega_0$ kadar bir artı, bir eksi kaydırma yapılır; sinüste iki terimin farkı, kosinüste toplamı alınır.

> **Ek bilgi (derste anlatılmadı):** Standart biçimleri $x(t)\cos\omega_0t\leftrightarrow\tfrac12\big[X(s-j\omega_0)+X(s+j\omega_0)\big]$ ve $x(t)\sin\omega_0t\leftrightarrow\tfrac{j}{2}\big[X(s+j\omega_0)-X(s-j\omega_0)\big]$ şeklindedir. Slayttaki tam ifade karelerde görülmedi.

Hoca bu özelliklerin ezberlenmesini değil öğrenilmesini istedi. Örneğin bir $x(t)$'nin dönüşümü $X(s)$ verilmişse ve $t^3x(t)$ istenirse, $X(s)$'in üçüncü türevi alınıp $(-1)^3$ ile çarpılır.

### 7.1 Konvolüsyon ve transfer fonksiyonu

En önemli özelliklerden biri konvolüsyondur (ekrandan, 00:50:00):

$$
x(t)*h(t)\leftrightarrow X(s)H(s).
$$

Üç kavram birbirine karıştırılmamalıdır: $h(t)$ dürtü yanıtı (impulse response), $H(\omega)$ frekans yanıtı (frequency response), $H(s)$ transfer fonksiyonudur (transfer function). Transfer fonksiyonu frekans yanıtının genel halidir. Yöntem şöyledir: $x(t)$'nin Laplace'ı alınıp $X(s)$, $h(t)$'nin Laplace'ı alınıp $H(s)$ bulunur. Konvolüsyon yerine $Y(s)=X(s)H(s)$ çarpımı yapılır. Sonra $y(t)=\mathcal{L}^{-1}\{Y(s)\}$ ile girişe karşı sistemin davranışı görülür.

## 8. Diferansiyel Denklemlere Uygulama: Birinci Mertebe

Önceki derslerde diferansiyel denklemler görülmüş ama çözülmemişti. Laplace dönüşümü denklemi cebirsel bir denkleme çevirdiği için artık çözülebilir. Çözüm iki parçaya ayrılır: başlangıç koşulundan gelen kısım ve girişten gelen (konvolüsyon, dürtü yanıtı) kısım.

Örnek olarak birinci mertebeden diferansiyel denklemle ifade edilen RC ya da RL devreleri düşünülür. Devrenin denklemi $y$'nin türevi, kendisi ve girişten oluşur. Kondansatörün başlangıç gerilimi $y(0^-)$ olarak verilir; giriş nedenseldir ($t<0$ için $x(t)=0$).

Slayttaki adımlar (ekrandan, 00:55:00):

1. Her iki tarafın Laplace dönüşümü alınır: $\mathcal{L}\Big\{\dfrac{dy}{dt}+ay(t)\Big\}=\mathcal{L}\{bx(t)\}$.
2. Doğrusallık kullanılır: $\mathcal{L}\Big\{\dfrac{dy}{dt}\Big\}+a\mathcal{L}\{y\}=b\mathcal{L}\{x\}$.
3. Başlangıç koşulu hesaba katılarak türev özelliği uygulanır: $\big[sY(s)-y(0^-)\big]+aY(s)=bX(s)$.
4. Cebirsel denklem $Y(s)$ için çözülür.

Türevin dönüşümünde $y(0^-)$'nin çıkarılmasının nedeni, tek taraflı dönüşümde sistemin $t=0$ öncesindeki değerlerinin hariç tutulmasıdır. $Y(s)$ ortak paranteze alınırsa $Y(s)(s+a)-y(0^-)=bX(s)$ olur. İki taraf $s+a$'ya bölünür:

$$
Y(s)=\underbrace{\frac{y(0^-)}{s+a}}_{\text{sıfır giriş çözümü}}+\underbrace{\frac{b}{s+a}X(s)}_{\text{sıfır durum çözümü}} .
$$

İlk terim başlangıç koşulundan (kondansatörden) gelir ve "zero-input solution" adını alır. İkinci terim girişten gelir ve "zero-state solution" adını alır. Toplamları sistemin girişe verdiği tam yanıttır. Slayttaki nota göre $\dfrac{1}{s+a}$ iki parçada da yer alır ve $s+a$ karakteristik polinomdur. Zor kısım $Y(s)$'in ters dönüşümünü bulmaktır; ters dönüşüm alınınca $y(t)$ bulunur ve sistemin hangi anda nasıl davrandığı görülür.

## 9. Temel Dönüşüm Çiftleri ve Özelliklerle Türetme

### 9.1 Temel çiftler

Hoca pratik kuralları tahtaya yazdı (ekrandan, 01:00:00). Tablo sınavda verilebilir ama bunları pratik olarak bilmek soruları hızlandırır.

| İşaret | Laplace dönüşümü | Derste verilen örnek |
|---|---|---|
| Sabit $a$ | $\dfrac{a}{s}$ | $\mathcal{L}\{5\}=\dfrac{5}{s}$ |
| $t^n$ | $\dfrac{n!}{s^{n+1}}$ | $\mathcal{L}\{t^3\}=\dfrac{3!}{s^4}=\dfrac{6}{s^4}$ |
| $e^{at}$ | $\dfrac{1}{s-a}$ | $\mathcal{L}\{e^{-5t}\}=\dfrac{1}{s+5}$, $\mathcal{L}\{e^{5t}\}=\dfrac{1}{s-5}$ |
| $\delta(t)$ | $1$ | |
| $\sin at$ | $\dfrac{a}{s^2+a^2}$ | $\mathcal{L}\{\sin 5t\}=\dfrac{5}{s^2+25}$ |
| $\cos at$ | $\dfrac{s}{s^2+a^2}$ | $\mathcal{L}\{\cos 7t\}=\dfrac{s}{s^2+49}$ |

Sabit için integralde $a\,e^{-st}$ yazılınca $\dfrac{a}{s}$ elde edilir. Dirac deltanın dönüşümü $1$'dir, çünkü $\delta(t)$ yalnız $t=0$'da etkilidir ve orada $e^{-s\cdot0}=1$'dir; iki tane delta olsaydı sonuç $2$ olurdu. Bu aşamada ROC dikkate alınmadı, çünkü işaret iki taraflı da olabilir; gerçek bir işaretten söz edildiğinde ROC elbette dikkate alınır.

> **Ders sonrası not:** Hoca kosinüs için önce "$s^2$ bölü $s^2+a^2$" dedi ve tahtaya da paya $s^2$ yazdı (ekrandan, 01:00:00). Doğrusu $\mathcal{L}\{\cos at\}=\dfrac{s}{s^2+a^2}$'dir; hemen ardından $\cos 7t$ örneğinde doğru biçim ($\dfrac{s}{s^2+49}$) kullanıldı.

Sinüs ve kosinüste paydada $s^2$'li bir ifade görülür; üstel ve polinom dönüşümlerinde böyle bir şey yoktur. Paydaki sayı her zaman paydadakine uymaz. Örneğin $\dfrac{10}{s^2+9}$ ifadesinde payda $s^2+3^2$'dir, yani $\sin 3t$'yi gösterir. Payda $3$ olsaydı doğrudan $\sin 3t$ olurdu; $3$ ile çarpıp $3$'e bölerek $\dfrac{10}{3}\sin 3t$ bulunur. Payda sabit bir sayı varsa sinüs, $s$'li bir ifade varsa kosinüs düşünülür.

### 9.2 Özelliklerle türetme

Bu çiftlerden ve özelliklerden yeni dönüşümler türetildi (ekrandan, 01:05:00):

- $\mathcal{L}\{e^{at}t\}$: Doğrudan integral zordur. Önce $\mathcal{L}\{t\}=\dfrac{1!}{s^2}=\dfrac{1}{s^2}$ bulunur. $e^{at}$ ile çarpmak, $s$ görülen yere $s-a$ yazmak demektir: $\dfrac{1}{(s-a)^2}$.
- $\mathcal{L}\{e^{3t}t^3\}$: Önce $\mathcal{L}\{t^3\}=\dfrac{3!}{s^4}=\dfrac{6}{s^4}$, sonra $s\to s-3$: $\dfrac{6}{(s-3)^4}$.
- $\mathcal{L}\{e^{at}\sin at\}$: Laplace integrali üç çarpanlı uzun bir integral olurdu. Bunun yerine $\sin at\leftrightarrow\dfrac{a}{s^2+a^2}$ alınıp $s\to s-a$ yazılır: $\dfrac{a}{(s-a)^2+a^2}$.
- Tersten okuma örneği: $\dfrac{4}{(s-4)^2+16}$ ifadesi $\sin 4t$'nin $e^{4t}$ ile çarpılmış halidir.
- $\mathcal{L}\{e^{at}\cos at\}$: Önce kosinüs, sonra kaydırma: $\dfrac{s-a}{(s-a)^2+a^2}$.
- $\mathcal{L}\{t\sin 2t\}$: Ya sinüsle çarpma ya da $t$ ile çarpma özelliği kullanılabilir; ikincisi daha kısadır. $\sin 2t\leftrightarrow\dfrac{2}{s^2+4}$. Birinci türev: $\dfrac{d}{ds}\Big[2(s^2+4)^{-1}\Big]=-2\cdot 2s\,(s^2+4)^{-2}=\dfrac{-4s}{(s^2+4)^2}$. $(-1)^1$ ile çarpılınca

$$
\mathcal{L}\{t\sin 2t\}=\frac{4s}{(s^2+4)^2}.
$$

Hoca bunun ters dönüşümünü bulmanın daha zor olduğunu belirtti. (Sonuç sympy ile doğrulandı.)

## 10. Ters Laplace Dönüşümü Örnekleri

Aradan sonra ters dönüşüm örneklerine geçildi. Integral almak yerine bilinen çiftleri tersten düşünmek yeterlidir (ekrandan, 01:20:00 ve 01:25:00).

### 10.1 Polinom ve üstel terimler

- $\mathcal{L}^{-1}\Big\{\dfrac{1}{s^2}\Big\}=t$, çünkü $\mathcal{L}\{t\}=\dfrac{1!}{s^{1+1}}$.
- $\mathcal{L}^{-1}\Big\{\dfrac{1}{s^3}\Big\}=\dfrac{t^2}{2!}$. $s^3$, $t^2$'nin dönüşümünü gösterir; ama $t^2$'nin dönüşümünde payda $2!$ olmalıydı. Demek ki işaret $2!$'e bölünmüştür. Genlik bilgisi de dikkate alınmalıdır.
- $\mathcal{L}^{-1}\Big\{\dfrac{4}{s^6}\Big\}=4\cdot\dfrac{t^5}{5!}$. $s^6$, $t^5$'i gösterir; payda $5!$ olmadığı için işaret $5!$'e bölünmüş ve $4$ ile çarpılmıştır.
- $\mathcal{L}^{-1}\Big\{\dfrac{1}{s-5}\Big\}=e^{5t}$, $\mathcal{L}^{-1}\Big\{\dfrac{1}{s+5}\Big\}=e^{-5t}$. Burada kare yoktur, $s$'nin yanında doğrudan bir sabit vardır.

### 10.2 Sinüs ve kosinüs

- $\mathcal{L}^{-1}\Big\{\dfrac{1}{s^2+25}\Big\}=\dfrac{\sin 5t}{5}$. Payda $5$ olsaydı $\sin 5t$ olurdu; $5$'e bölünmüştür.
- $\mathcal{L}^{-1}\Big\{\dfrac{s}{s^2+7}\Big\}=\cos\sqrt7\,t$. Paydadaki sabitin karesi alınmış hali olduğu için açısal frekans $\sqrt7$'dir. Payda $3s$ gibi bir katsayı olsaydı, o katsayı öne çarpan olarak çıkardı: $\mathcal{L}^{-1}\Big\{\dfrac{3s}{s^2+7}\Big\}=3\cos\sqrt7\,t$.

### 10.3 Çarpımlı (kaydırılmış) terimler

- $\mathcal{L}^{-1}\Big\{\dfrac{1}{(s-3)^2}\Big\}=te^{3t}$. Kare $t$'li bir ifadeyi ($\tfrac{1!}{s^2}$) gösterir; $s$ yerine $s-3$ gelmesi $e^{3t}$ ile çarpıldığını gösterir.
- $\mathcal{L}^{-1}\Big\{\dfrac{2}{(s+4)^2}\Big\}=2te^{-4t}$. $2$ öndeki çarpandır, $s+4$ ise $e^{-4t}$ ile çarpımı gösterir.
- $\mathcal{L}^{-1}\Big\{\dfrac{1}{(s+2)^3}\Big\}=\dfrac{t^2}{2!}e^{-2t}$.
- $\mathcal{L}^{-1}\Big\{\dfrac{1}{(s+a)^2+9}\Big\}=\dfrac{\sin 3t}{3}e^{-at}$. $s^2+9$ payda $3$ olsaydı $\sin 3t$ olurdu; $3$'e bölünmüş ve $e^{-at}$ ile çarpılarak kaydırılmıştır.
- $\mathcal{L}^{-1}\Big\{\dfrac{s+1}{(s+1)^2+7}\Big\}=e^{-t}\cos\sqrt7\,t$. Paydada $s-1$ olsaydı $e^{t}$ ile çarpım olurdu.

(Bu sonuçlar sympy ile doğrulandı.)

### 10.4 Basit kesirlere ayırma örneği

Karmaşık bir rasyonel ifade doğrudan tablodan okunamaz:

$$
\mathcal{L}^{-1}\Big\{\frac{2s-3}{s^2+3s+2}\Big\}.
$$

Paydada hem $s^2$ hem $s$ terimi vardır; $\dfrac{2s}{s^2+3s+2}-\dfrac{3}{s^2+3s+2}$ diye bölmek de işe yaramaz. Payda $(s+2)(s+1)$ olarak çarpanlarına ayrılır:

$$
\frac{2s-3}{(s+2)(s+1)}=\frac{A}{s+2}+\frac{B}{s+1}\quad\Rightarrow\quad A(s+1)+B(s+2)=2s-3 .
$$

- $s=-1$ verilirse $A$'lı terim gider: $B\cdot1=-2-3=-5$, $B=-5$.
- $s=-2$ verilirse $B$'li terim gider: $A\cdot(-1)=-4-3=-7$, $A=7$.

$$
\frac{2s-3}{s^2+3s+2}=\frac{7}{s+2}-\frac{5}{s+1}\ \Rightarrow\ 7e^{-2t}-5e^{-t}.
$$

> **Hocanın vurgusu:** Basit kesirlere ayırma kalkülüs konusudur ve bilinmesi gerekir; sınavda gelirse "bilmiyorum" deyip geçmek mümkün değildir.

## 11. RC Devresinin Çözümü ve Yüksek Mertebeden Türevler

### 11.1 RC devresi, birim basamak girişi

8. bölümdeki denklemde RC devresi için $a=b=\dfrac{1}{RC}$'dir ve giriş $x(t)=u(t)$ alınır. $u(t)$ sıfırdan büyük zamanlarda $1$'dir ve $\mathcal{L}\{1\}=\dfrac{1}{s}$ olduğundan $X(s)=\dfrac1s$ olur. Böylece (ekrandan, 01:30:00):

$$
y(t)=\mathcal{L}^{-1}\Big\{\frac{y(0^-)}{s+1/RC}\Big\}+\mathcal{L}^{-1}\Big\{\frac{1/RC}{(s+1/RC)\,s}\Big\}.
$$

Birinci kısım kolaydır. $y(0^-)=\alpha$ denirse $\dfrac{\alpha}{s+1/RC}$, $\alpha e^{-t/RC}u(t)$'ye döner. Bu sıfır giriş çözümüdür.

İkinci kısım basit kesirlere ayrılır: $\dfrac{A}{s}+\dfrac{B}{s+1/RC}$. Pay birinci dereceden bir paydaya karşılık geldiği için sabittir. Sonuç

$$
\frac{1/RC}{(s+1/RC)\,s}=\frac{1}{s}-\frac{1}{s+1/RC}\ \Rightarrow\ u(t)-e^{-t/RC}u(t)=\Big[1-e^{-t/RC}\Big]u(t).
$$

$\mathcal{L}^{-1}\{1/s\}$ matematiksel olarak $1$'dir ama işaret $t\ge0$'da tanımlı olduğundan $u(t)$ yazılır. Hoca, sol taraflı yorumda bunun $-u(-t)$ olacağını söyleyip $u(t)$ ile $-u(-t)$'nin grafiklerini çizerek farkı gösterdi. $u(t)$, devreye $t=0$'da enerji verildiğini, sistemin o andan sonra çalıştığını ifade eder.

Sonucun yorumu: $t=0$'da $e^0=1$ olduğundan $1-1=0$ çıkar; devre ilk çalıştırıldığında önceden akım geçmediği için değer sıfırdır. $t\to\infty$'da $e^{-\infty}=0$ olduğundan değer $1$'e gider. Yani çıkış zamanla $1$'e doğru artar. Belli bir andaki değer, örneğin $t=100$, $t$ yerine konarak bulunur. Tam yanıt (total response) başlangıç koşulu kısmı ile giriş kısmının toplamıdır.

### 11.2 Yüksek mertebeden türevlerin dönüşümü

İkinci mertebeden bir devre (örneğin RLC) için ikinci türevin dönüşümü gerekir. Matematikçi gözüyle $y'(t)$'nin dönüşümü $sY(s)$'tir. Fakat devre $t=0$'da çalıştırıldığında önceki değerler hariç tutulmak istenirse başlangıç değerleri çıkarılır. Hoca bunu tekrarlı uygulamayla türetti (ekrandan, 01:35:00):

$$
y(t)\to Y(s),\qquad y'(t)\to sY(s)-y(0^-),
$$

$$
y''(t)\to s\,\mathcal{L}\{y'\}-y'(0^-)=s^2Y(s)-sy(0^-)-y'(0^-),
$$

$$
y'''(t)\to s\,\mathcal{L}\{y''\}-y''(0^-)=s^3Y(s)-s^2y(0^-)-sy'(0^-)-y''(0^-).
$$

Her türevde bir öncekinin önüne $s$ konur ve o türevin $0^-$ değeri çıkarılır. Dördüncü, beşinci türevler de aynı yolla bulunur.

İkinci mertebeden denklemde $y''$ yerine bu ifade yazılır. Giriş nedensel olduğundan girişin önceki değerleri sıfır kabul edilir; ama devrenin içinde önceden değerler olabilir, bu yüzden yalnız çıkışın başlangıç değerleri çıkarılır. Sonra $X(s)$'li ve $Y(s)$'li terimler ayrı ayrı ortak paranteze alınır. Böyle bir soruda $y(0^-)$ ve $y'(0^-)$ sayı olarak verilir. $Y(s)$ ile $X(s)$ arasındaki bağıntı rasyonel bir ifade çıkar; basit kesirlere ayrılır, sonra üstel, sinüs, kosinüs ya da $t$'li terimlerin ters dönüşümleri alınır. $n$'inci mertebede yalnız işlem uzar, yöntem aynıdır.

Pay ve paydayı $N(s)$ ve $D(s)$ olarak düşünürken basit kesirler olabildiğince sade paydalara indirgenir ki sinüs, kosinüs ve üstel terimler kolayca tanınsın. Slaytta parçalara sıfır giriş yanıtı (zero-input response), geçici yanıt (transient response), kalıcı durum yanıtı (steady-state response) ve bunların genelinde sıfır durum yanıtı (zero-state response) adları verilir; hoca bu adların bilinmesinin yeterli olduğunu söyledi. $Y(s)$ ile $X(s)$ arasındaki bağıntı sistemin transfer fonksiyonu $H(s)$'tir ve diferansiyel denklem çözmeden, denklemin Laplace dönüşümünden bulunur.

## 12. Basit Kesirler, Kutup-Sıfır Diyagramı ve Kararlılık

### 12.1 "Ters yönden" motivasyon

Slayttaki örnek (ekrandan, 01:40:00):

$$
Y(s)=\frac{2}{s+3}+\frac{4}{s+5}+2 .
$$

Sondaki sabit $2$'ye "doğrudan terim" (direct term) denir. Bu biçimde ters dönüşüm hemen okunur: $2e^{-3t}+4e^{-5t}$ ve $2\delta(t)$. Ortak payda alınırsa

$$
Y(s)=\frac{2(s+5)+4(s+3)+2(s+3)(s+5)}{(s+3)(s+5)}=\frac{2s^2+22s+52}{s^2+8s+15}
$$

bulunur.

> **Ders sonrası not:** Slaytta pay $2s^2+22s+47$ yazıyor ve hoca da bunu okudu. $2(s+5)+4(s+3)+2(s^2+8s+15)=2s^2+22s+52$ olduğundan doğru pay $2s^2+22s+52$'dir (python ile kontrol edildi).

Amaç bu birleşik biçimden basit kesir biçimine geri dönmektir. Basit kesir biçimi kutupları ($-3$ ve $-5$) doğrudan gösterir; birleşik biçimde kutup ve sıfır kolay görülmez. Payın sıfırları da sistemin sıfırlarıdır.

### 12.2 Farklı gerçel kökler

Doğrudan terim, katlı kök ve karmaşık kök olmayan bir örnekte payda $(s+1)(s+2)$'dir. Her kutup için bir rezidü bulunur: $r_1$ için $s=-1$, $r_2$ için $s=-2$ konur. Slayttaki rezidüler $r_1=-4$ ve $r_2=7$'dir; sonuç $\big(-4e^{-t}+7e^{-2t}\big)u(t)$ olur. <!-- BELİRSİZ: Bu örneğin başlangıçtaki X(s) ifadesi karelerde görülmedi; rezidüler altyazıdan alındı. -->

Burada $u(t)$ yazılması işaretin sağ taraflı varsayıldığını gösterir. ROC olarak $\sigma$ için farklı bir koşul verilseydi $u(t)$'ler değişirdi; şimdilik sağ taraflı durum düşünüldü.

### 12.3 Karmaşık kutup ve sıfırlar

Hoca bir transfer fonksiyonunun kutup ve sıfırlarını $s$ düzleminde işaretledi: paydadaki $(s+1-j)$ ve $(s+1+j)$ çarpanları $s=-1+j$ ve $s=-1-j$'de iki kutup, paydaki $(s+3-j)$ ve $(s+3+j)$ benzeri çarpanlar $-3\pm j$ civarında sıfırlar verir. <!-- BELİRSİZ: Örneğin tam ifadesi ve ek bir kutbun konumu altyazıda net değil; kare yok. -->

### 12.4 Kararlılık notları

Hoca şu notları ekledi (ekrandan, 01:45:00):

- Sistemin sağ yarı düzleminde (yani $j\omega$ ekseninin sağında) kutup varsa sistem kararsızdır. Kutup sonsuzluk demektir ve sonsuzluk BIBO kuralını bozar.
- ROC $j\omega$ eksenini kapsıyorsa Fourier dönüşümü vardır, yani integral sonsuza gitmez; sistem BIBO (bounded-input bounded-output) kararlıdır.

> **Ders sonrası not:** "Sağ yarı düzlemde kutup varsa kararsız" kuralı nedensel (sağ taraflı) sistemler için geçerlidir. Genel ölçüt ikinci maddedir: ROC $j\omega$ eksenini içeriyorsa sistem BIBO kararlıdır.

Kararlılık bazen zaman düzleminde ölçülemez; frekans düzlemine geçip kutup-sıfır diyagramı çizilir. ROC $j\omega$ eksenini kapsıyor ve orada kutup yoksa sistem BIBO kararlıdır.

### 12.5 Kutup-sıfır diyagramı ve frekans yanıtı

Sıfırlar sistemin o noktada sıfıra ulaştığını, kutuplar sonsuza gittiğini gösterir. Frekans yanıtı istenirse $s$ yerine $j\omega$ konur ve frekans yanıtının grafiği kutup-sıfır diyagramından kolayca çıkarılabilir. Slayttaki gözlem: kutup $j\omega$ eksenine yaklaştıkça frekans yanıtına etkisi artar ve daha keskin tepeler oluşur. <!-- BELİRSİZ: Bu slaytların grafikleri karelerde görülmedi. -->

Hoca slayttaki Laplace tablosunda ROC bilgisinin eksik olduğunu, örneğin $\dfrac{1}{s+b}$ için $\sigma$ ile $b$ arasındaki ilişkinin de yazılması gerektiğini söyledi. ROC, aynı dönüşüme sahip iki farklı işareti ayırt etmeyi sağlar.

## 13. Ek Örnekler: Transfer Fonksiyonu ve ROC'a Göre Ters Dönüşüm

Ders, ikinci kaynak olan M. J. Roberts'ın slaytlarından örneklerle sürdü.

### 13.1 Diferansiyel denklemden transfer fonksiyonu

Sistem (ekrandan, 01:50:00):

$$
y''(t)+3y'(t)+7y(t)=x'(t)-5x(t).
$$

Sıfır başlangıç koşullarıyla dönüşüm alınır: $s^2Y(s)+3sY(s)+7Y(s)=sX(s)-5X(s)$. Ortak paranteze alınınca $Y(s)(s^2+3s+7)=X(s)(s-5)$ olur. İki taraf $X(s)$'e ve $s^2+3s+7$'ye bölünür:

$$
H(s)=\frac{Y(s)}{X(s)}=\frac{s-5}{s^2+3s+7}.
$$

Slaytta bu sistemin Direct Form II blok diyagramı da vardır: iki integratör ($s^{-1}$), geri besleme katsayıları $3$ ve $7$ (girişteki toplayıcıya eksi işaretle), ileri besleme katsayıları $1$ ve $-5$. Payda çarpanlarına gerçel sayılarla ayrılmaz; ters dönüşüm için düzenleme ya da polinom bölmesi gerekir.

> **Ek bilgi (derste anlatılmadı):** $s^2+3s+7$'nin kökleri $-\tfrac32\pm j\tfrac{\sqrt{19}}{2}$'dir. Paydayı $(s+\tfrac32)^2+\tfrac{19}{4}$ biçiminde tam kareye tamamlamak, 14.2'deki yöntemle sönümlü sinüs ve kosinüs terimlerine götürür.

### 13.2 Sağ ve sol taraflı işaretler

Slaytta sağ taraflı işaretin bir $t_0$ noktasından pozitif yöne doğru var olduğu, sol taraflı işaretin ise negatif yöne doğru var olduğu gösterildi. Önceki iki örnekteki gibi birinde ROC bir $\alpha$ değerinin sağı, diğerinde bir $\beta$ değerinin solu olur. ROC $j\omega$ eksenini içeren işaretin hem Laplace hem Fourier dönüşümü vardır; içermeyenin yalnız Laplace dönüşümü vardır. Slayttaki tabloda ROC da yazılıdır: $u(t)\leftrightarrow\dfrac1s,\ \sigma>0$; $e^{-\alpha t}u(t)\leftrightarrow\dfrac{1}{s+\alpha},\ \sigma>-\alpha$.

### 13.3 İki taraflı işaret

$$
x(t)=e^{-t}u(t)+e^{2t}u(-t).
$$

Birinci terim $\dfrac{1}{s+1}$ verir ve sağ taraflı olduğu için $\sigma>-1$'dir. İkinci terim sol taraflıdır: $-\dfrac{1}{s-2}$, $\sigma<2$. Kutuplar $-1$ ve $2$'dedir; ROC ikisinin arasındaki şerittir: $-1<\sigma<2$. Hoca bu tür sorularda bazen işaretin verilip dönüşümün, bazen dönüşümün verilip işaretin istenebileceğini söyledi.

### 13.4 ROC'a göre ters dönüşüm

$$
X(s)=\frac{4}{s+3}-\frac{10}{s-6}.
$$

Görünüşte $4e^{-3t}$ ve $-10e^{6t}$ terimleri vardır, ama hangi işaret olduğuna ROC karar verir. Kutuplar $-3$ ve $6$'dadır.

- $-3<\sigma<6$: Birinci terim için $\sigma>-3$ olduğundan sağ taraflı, ikinci terim için $\sigma<6$ olduğundan sol taraflıdır. Sol taraflı terimde $-u(-t)$'den gelen eksi, öndeki eksiyle artı olur: $x(t)=4e^{-3t}u(t)+10e^{6t}u(-t)$.
- $\sigma>6$: ROC iki kutbun da sağında olduğu için iki terim de sağ taraflıdır: $x(t)=4e^{-3t}u(t)-10e^{6t}u(t)$.
- $\sigma<-3$: ROC iki kutbun da solunda olduğu için iki terim de sol taraflıdır: $x(t)=-4e^{-3t}u(-t)+10e^{6t}u(-t)$ (ekrandan, 01:55:00).

### 13.5 MATLAB ile transfer fonksiyonu

MATLAB'da transfer fonksiyonu pay ve payda polinomlarının katsayıları verilerek oluşturulabilir. Örneğin pay $s^2+4$ ise katsayılar $[1\ 0\ 4]$'tür; $s$ teriminin katsayısı sıfırdır. Elde edilen transfer fonksiyonundan kutup-sıfır diyagramı da çizdirilebilir. <!-- BELİRSİZ: Slayttaki MATLAB örneğinin payda polinomu ve komutları karelerde görülmedi. -->

## 14. Katlı ve Karmaşık Kökler

### 14.1 Farklı gerçel kökler ve katlı kök

Farklı gerçel köklerde $\dfrac{N(s)}{D(s)}=\dfrac{K_1}{s-p_1}+\dfrac{K_2}{s-p_2}+\cdots$ yazılır; her terim $K_ie^{p_it}$'ye döner. Katsayılar $s$ yerine ilgili kutup konarak bulunur; slayttaki örnekte $s$ yerine $-4$ ve $-9$ kondu.

Katlı kökte, örneğin $(s+4)^2$, o kutup için iki terim yazılır. Slayttaki örnek:

$$
H(s)=\frac{10s}{(s+4)^2(s+9)},\qquad \sigma>-4 .
$$

$$
H(s)=\frac{K_{12}}{(s+4)^2}+\frac{K_{11}}{s+4}+\frac{K_2}{s+9}.
$$

- $K_{12}$: $s=-4$ konarak $\dfrac{10s}{s+9}\Big|_{s=-4}=\dfrac{-40}{5}=-8$.
- $K_{11}$: Katlı kökte türev gerekir: $\dfrac{d}{ds}\Big[\dfrac{10s}{s+9}\Big]_{s=-4}=\dfrac{90}{(s+9)^2}\Big|_{s=-4}=\dfrac{18}{5}$ (ara adım eklendi).
- $K_2$: $\dfrac{10s}{(s+4)^2}\Big|_{s=-9}=\dfrac{-90}{25}=-\dfrac{18}{5}$.

ROC $\sigma>-4$ olduğu için işaret sağ taraflıdır:

$$
h(t)=\Big[\tfrac{18}{5}e^{-4t}-8t\,e^{-4t}-\tfrac{18}{5}e^{-9t}\Big]u(t).
$$

Kare terimden dolayı $-8$ katsayılı terim $t$'li bir ifadedir: $t$'nin dönüşümü $\dfrac{1}{s^2}$, $+4$ kayması ise $e^{-4t}$ ile çarpımdan gelir. (Paydaki $10s$ ifadesi, altyazıdaki $-8$, $18/5$, $-18/5$ değerleriyle uyumludur ve sympy ile doğrulandı.) <!-- BELİRSİZ: Bu slaytın karesi yok; pay altyazıdaki katsayılardan çıkarıldı. -->

### 14.2 Polinom bölmesi ve doğrudan terim

Payın derecesi paydanınkine eşitse önce polinom bölmesi yapılır. Slayttaki örnekte ifade bölmeyle

$$
10-\frac{130s+360}{(s+9)(s+4)}
$$

biçimine indirgendi; bu da $10\delta(t)$ ve iki üstel terim verir. <!-- BELİRSİZ: Altyazıda katsayılar "32" ve "160" olarak geçiyor; kare yok. --> 

> **Ders sonrası not:** Bu ayrışım $\dfrac{10s^2}{(s+4)(s+9)}$'dan geliyorsa $\dfrac{10s^2}{(s+4)(s+9)}=10+\dfrac{32}{s+4}-\dfrac{162}{s+9}$ olur, yani büyük olasılıkla $h(t)=10\delta(t)+\big(32e^{-4t}-162e^{-9t}\big)u(t)$'dir; altyazıdaki "160" büyük olasılıkla Whisper hatasıdır (python ile kontrol edildi).

### 14.3 Karmaşık kökler: üç yöntem

Slayttaki örnek (ekrandan, 02:00:00):

$$
G(s)=\frac{s}{(s-3)(s^2-4s+5)},\qquad \sigma<2 .
$$

**Yöntem 1 (karmaşık basit kesirler):** $s^2-4s+5=(s-2+j)(s-2-j)$ olduğundan

$$
G(s)=\frac{3/2}{s-3}-\frac{(3+j)/4}{s-2+j}-\frac{(3-j)/4}{s-2-j},\qquad \sigma<2,
$$

$$
g(t)=\Big(-\tfrac32e^{3t}+\tfrac{3+j}{4}e^{(2-j)t}+\tfrac{3-j}{4}e^{(2+j)t}\Big)u(-t).
$$

$\sigma<2$ olduğundan ROC bütün kutupların ($2\pm j$ ve $3$) solundadır, bu yüzden bütün terimler sol taraflıdır. Birbirinin eşleniği olan iki karmaşık üstel terim toplanınca kosinüse benzer; slaytta bu yolla gerçel bir ifadeye geçilir.

**Yöntem 2 (tam kareye tamamlama):** $s^2-4s+5$ paydası, $s$ katsayısının yarısının karesi eklenip çıkarılarak $(s-2)^2+1$ yazılır ($s^2-4s+4$ ve kalan $1$). $s-3$ terimi ayrılınca kalan kısım

$$
-\frac32\cdot\frac{s-5/3}{(s-2)^2+1}=-\frac32\left[\frac{s-2}{(s-2)^2+1}+\frac{1/3}{(s-2)^2+1}\right]
$$

olur. Birinci parça $e^{2t}$ ile kaydırılmış $\cos t$, ikinci parça $e^{2t}$ ile kaydırılmış ve $\tfrac13$ ile çarpılmış $\sin t$'dir. $\tfrac{3/2}{s-3}$ terimi de $e^{3t}$'li kısmı verir. Sol taraflı yorumla:

$$
g(t)=\Big[-\tfrac32e^{3t}+\tfrac32e^{2t}\cos t+\tfrac12e^{2t}\sin t\Big]u(-t).
$$

İki yöntem aynı sonucu verir; $\tfrac{3+j}{4}e^{(2-j)t}+\tfrac{3-j}{4}e^{(2+j)t}=\tfrac{e^{2t}}{2}(3\cos t+\sin t)$'dir (sympy ile doğrulandı).

**Yöntem 3 (gerçel katsayılı basit kesirler):** Birinci dereceden çarpana $A$, ikinci dereceden çarpana $Bs+C$ yazılır:

$$
\frac{s}{(s-3)(s^2-4s+5)}=\frac{A}{s-3}+\frac{Bs+C}{s^2-4s+5}\ \Rightarrow\ s=A(s^2-4s+5)+(Bs+C)(s-3).
$$

$s$ yerine değerler verilerek $A=\tfrac32$, $B=-\tfrac32$, $C=\tfrac52$ bulunur (ara adım eklendi); bu da $-\tfrac32\cdot\dfrac{s-5/3}{s^2-4s+5}$ ile aynı noktaya gelir.

> **Hocanın vurgusu:** Böyle bir ifade verildiğinde önce paydanın tam kareye tamamlanıp tamamlanamayacağına bakılmalıdır. Tam kare görülemezse üçüncü yöntem kullanılır. İkinci yöntem bilinen cebirsel yöntemlere yakın olduğu için karmaşık sayılı açılımdan daha kolaydır.

> **Ders sonrası not:** Altyazıda bu örnekte "$e^{-3t}$" geçiyor; slayta göre doğrusu $e^{3t}$'dir (kutup $s=3$).

## 15. Başlangıç ve Son Değer Teoremleri

Slayttaki özellik tablosunda $s$ düzleminde türev almanın zamanda $-t$ ile çarpmaya karşılık geldiği de hatırlatıldı: $-t\,g(t)\leftrightarrow\dfrac{d}{ds}G(s)$ (ekrandan, 02:05:00).

Başlangıç değer ve son değer teoremleri, zaman düzlemine geçmeden sistemin ilk ve son davranışını bulmayı sağlar:

$$
g(0^+)=\lim_{s\to\infty}sG(s),\qquad g(\infty)=\lim_{s\to0}sG(s).
$$

Devre $t=0$'da çalıştırıldığında beklenen sonuç $sG(s)$'te $s\to\infty$ limitiyle, $t\to\infty$'daki değer ise $s\to0$ limitiyle bulunur.

Slayttaki örnekte paydası $s^2+\omega^2$ olan bir $X(s)$ için $sX(s)$'te $s\to0$ limiti $0$ verir. <!-- BELİRSİZ: Örneğin tam ifadesi ve hocanın yorumu altyazıda bozuk; kare yok. -->

> **Ders sonrası not:** Paydası $s^2+\omega_0^2$ olan bir $X(s)$'in kutupları $j\omega$ eksenindedir (örneğin $\sin\omega_0t\,u(t)$). Bu durumda $\lim_{t\to\infty}x(t)$ yoktur ve son değer teoremi uygulanamaz; $s\to0$ limitinin verdiği $0$ işaretin son değeri değildir. Teorem yalnız $sX(s)$'in bütün kutupları sol yarı düzlemdeyken geçerlidir.

Hoca slayttaki ek örneklerin (tek ve iki taraflı dönüşüm, kutup-sıfır örnekleri) sınav ve dersi öğrenmek için yeterli olacağını söyledi. Sonraki derste ayrık zamanlı Fourier dönüşümüne geçilecek.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:16:06): $x(t)=e^{5t}u(t)$ işaretinin Fourier dönüşümünü tanımdan hesaplayın.

> **Çözüm:** $X(\omega)=\int_0^\infty e^{(5-j\omega)t}dt=\dfrac{e^{(5-j\omega)t}}{5-j\omega}\Big|_0^\infty$. Üst sınırda $e^{5t}\to\infty$ olduğundan integral ıraksar; Fourier dönüşümü yoktur.

**Soru 2** (ekrandan, 00:25:00): $x(t)=e^{-bt}u(t)$'nin Laplace dönüşümünü ve ROC'unu bulun.

> **Çözüm:** $X(s)=\dfrac{1}{s+b}$, $\sigma>-b$.

**Soru 3** (ekrandan, 00:35:00): $x_1(t)=e^{-at}u(t)$ ve $x_2(t)=-e^{-at}u(-t)$'nin Laplace dönüşümlerini ve ROC'larını bulun.

> **Çözüm:** İkisi de $\dfrac{1}{s+a}$; $x_1$ için $\sigma>-a$, $x_2$ için $\sigma<-a$.

**Soru 4** (ekrandan, 00:45:00): $x(t)=3e^{-2t}u(t)-2e^{-t}u(t)$'nin Laplace dönüşümünü, ROC'unu, kutup ve sıfırlarını bulun.

> **Çözüm:** $X(s)=\dfrac{s-1}{(s+2)(s+1)}$, ROC $\sigma>-1$; kutuplar $-2,-1$; sıfır $1$. ROC $j\omega$ eksenini içerdiği için Fourier dönüşümü vardır.

**Soru 5** (ekrandan, 01:00:00 ve 01:05:00): Aşağıdakilerin Laplace dönüşümlerini bulun: $5$, $t^3$, $e^{-5t}$, $e^{5t}$, $\sin 5t$, $\cos 7t$, $e^{at}t$, $e^{3t}t^3$, $e^{at}\sin at$, $e^{at}\cos at$, $t\sin 2t$.

> **Çözüm:** $\dfrac5s$; $\dfrac{6}{s^4}$; $\dfrac{1}{s+5}$; $\dfrac{1}{s-5}$; $\dfrac{5}{s^2+25}$; $\dfrac{s}{s^2+49}$; $\dfrac{1}{(s-a)^2}$; $\dfrac{6}{(s-3)^4}$; $\dfrac{a}{(s-a)^2+a^2}$; $\dfrac{s-a}{(s-a)^2+a^2}$; $\dfrac{4s}{(s^2+4)^2}$.

**Soru 6** (ekrandan, 01:25:00): Ters Laplace dönüşümlerini bulun: $\dfrac{1}{s^2}$, $\dfrac{1}{s^3}$, $\dfrac{4}{s^6}$, $\dfrac{1}{s-5}$, $\dfrac{1}{s+5}$, $\dfrac{1}{s^2+25}$, $\dfrac{3s}{s^2+7}$, $\dfrac{1}{(s-3)^2}$, $\dfrac{2}{(s+4)^2}$, $\dfrac{1}{(s+2)^3}$, $\dfrac{1}{(s+a)^2+9}$, $\dfrac{s+1}{(s+1)^2+7}$.

> **Çözüm:** $t$; $\dfrac{t^2}{2}$; $\dfrac{t^5}{30}$; $e^{5t}$; $e^{-5t}$; $\dfrac{\sin5t}{5}$; $3\cos\sqrt7\,t$; $te^{3t}$; $2te^{-4t}$; $\dfrac{t^2}{2}e^{-2t}$; $\dfrac{\sin3t}{3}e^{-at}$; $e^{-t}\cos\sqrt7\,t$ (sağ taraflı varsayımla).

**Soru 7** (derste sözlü, 01:25:46): $\mathcal{L}^{-1}\Big\{\dfrac{2s-3}{s^2+3s+2}\Big\}$ nedir?

> **Çözüm:** $\dfrac{7}{s+2}-\dfrac{5}{s+1}\Rightarrow 7e^{-2t}-5e^{-t}$ (sağ taraflı).

**Soru 8** (ekrandan, 01:50:00): $y''(t)+3y'(t)+7y(t)=x'(t)-5x(t)$ sisteminin transfer fonksiyonunu bulun.

> **Çözüm:** $H(s)=\dfrac{s-5}{s^2+3s+7}$.

**Soru 9** (derste sözlü, 01:52:07): $x(t)=e^{-t}u(t)+e^{2t}u(-t)$'nin Laplace dönüşümünü ve ROC'unu bulun.

> **Çözüm:** $X(s)=\dfrac{1}{s+1}-\dfrac{1}{s-2}$, ROC $-1<\sigma<2$.

**Soru 10** (ekrandan, 01:55:00): $X(s)=\dfrac{4}{s+3}-\dfrac{10}{s-6}$'nın ters Laplace dönüşümünü (a) $-3<\sigma<6$, (b) $\sigma>6$, (c) $\sigma<-3$ için bulun.

> **Çözüm:** (a) $4e^{-3t}u(t)+10e^{6t}u(-t)$; (b) $4e^{-3t}u(t)-10e^{6t}u(t)$; (c) $-4e^{-3t}u(-t)+10e^{6t}u(-t)$.

**Soru 11** (ekrandan, 02:00:00): $G(s)=\dfrac{s}{(s-3)(s^2-4s+5)}$, $\sigma<2$ için $g(t)$'yi bulun.

> **Çözüm:** $g(t)=\Big[-\tfrac32e^{3t}+\tfrac32e^{2t}\cos t+\tfrac12e^{2t}\sin t\Big]u(-t)$.

## Dersin Toparlaması

Bu derste, Fourier dönüşümünün alınamadığı işaretlerden yola çıkılarak Laplace dönüşümü tanıtıldı. $s=\sigma+j\omega$ ile integrale bir sönüm çarpanı eklenir ve integralin yakınsadığı $\sigma$ değerleri yakınsama bölgesini (ROC) verir. Aynı $X(s)$'in sağ ve sol taraflı iki farklı işarete karşılık gelebileceği, aradaki farkın yalnız ROC'tan anlaşıldığı gösterildi. ROC kuralları (en büyük kutbun sağı, en küçük kutbun solu, kutup içermeme, $j\omega$ ekseni ve BIBO kararlılık), kutup ve sıfırlar, temel dönüşüm çiftleri ve özellikler (doğrusallık, kaydırma, türev, integral, $t^n$ ve $e^{at}$ ile çarpma, konvolüsyon) işlendi.

Ters dönüşüm için tabloyu tersten okuma, basit kesirlere ayırma, katlı kökler, polinom bölmesi ve karmaşık köklerde tam kareye tamamlama örnekleri çözüldü. Laplace dönüşümünün diferansiyel denklemleri cebirsel denkleme çevirdiği, çözümün sıfır giriş ve sıfır durum kısımlarına ayrıldığı RC devresi üzerinde gösterildi. Başlangıç ve son değer teoremleriyle ders tamamlandı. Sonraki derste ayrık zamanlı Fourier dönüşümüne geçilecek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
