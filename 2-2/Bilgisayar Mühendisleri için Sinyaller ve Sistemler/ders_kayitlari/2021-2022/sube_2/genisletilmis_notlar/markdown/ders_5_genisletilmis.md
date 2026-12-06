# Ders 5 Genişletilmiş Notu: Ayrık Zamanlı Fourier Dönüşümü ve Z Dönüşümü

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dönüşümlerin Genel Tablosu
- 2. Ayrık Zamanlı Fourier Dönüşümü (DTFT)
- 3. Z Dönüşümünün Tanımı
- 4. $a^n u[n]$ ve Sol Taraflı Karşılığı: Yakınsama Bölgesi
- 5. ROC Kuralları ve Kararlılık
- 6. Gecikme Özelliği ve Polinom Gösterimi
- 7. Konvolüsyonun Z Dönüşümüyle Hesaplanması
- 8. Slaytlardan Örnekler: Polinom Gösterimi, Kuvvet Serisi, Kaskad Sistemler
- 9. Sıfırlar, Kutuplar ve Frekans Yanıtı
- 10. Filtreler: Ortalama Filtresi ve Geri Beslemeli Fark Denklemi
- 11. Temel Z Dönüşümü Çiftleri
- 12. Basit Kesirlerle Ters Z Dönüşümü
- 13. Fark Denkleminden Sistem Fonksiyonu ve Dürtü Yanıtı
- 14. Sıfır-Kutup Diyagramı Örneği
- 15. Diğer Özellikler: Fark, Türev, Ölçekleme, Genişletme
- 16. Basamak Yanıtı, Birinci Dereceden IIR Sistem ve Frekans Yanıtı
- Örnek Sorular

## 1. Dönüşümlerin Genel Tablosu

Hoca derse önceki haftaların genel çerçevesini hatırlatarak başladı. İşaretler ve sistemler sürekli zamanlı ve ayrık zamanlı olarak iki gruba ayrılır; bu yüzden frekans düzlemindeki araçlar da iki grupta ayrı incelenir. Sürekli zamanda ($t$) periyodik işaretler için Fourier serisi, periyodik olmayan işaretler için Fourier dönüşümü kullanılır. Bu derste bunların ayrık zamandaki karşılığına, ayrık zamanlı Fourier dönüşümüne (discrete time Fourier transform, DTFT; Türkçe kısaltmasıyla AZFD) bakılacak.

Fourier dönüşümünün bir sorunu vardı: İntegral bazı işaretlerde sonsuza ıraksar (divergence). Sürekli zamanda bu sorunu Laplace dönüşümü çözüyordu. Ayrık zamanda aynı rolü Z dönüşümü üstlenir. Z dönüşümü, ayrık zamanlı işaretleri ve sistemleri analiz ederken kullanılan temel yöntemlerden biridir.

Sürekli zamanda Fourier dönüşümü

$$X(\omega)=\int_{-\infty}^{\infty}x(t)\,e^{-j\omega t}\,dt$$

biçimindedir. $\omega=2\pi f$ yazılarak $f$ cinsinden de ifade edilebilir. Dönüşümün var olması için işaretin mutlak integrallenebilir (absolutely integrable) olması, yani $\int|x(t)|\,dt<\infty$ olması gerekir. Bu sağlanmadığında Laplace dönüşümü $X(s)$ kullanılır; $s=\sigma+j\omega$'dır ve Laplace dönüşümüyle birlikte bir yakınsama bölgesi (region of convergence, ROC) bilgisi gelir. İntegral ancak bu bölgede alınabilir.

Hoca gösterimleri de toparladı (ekrandan, 00:15:00):

- $h(t)$: dürtü yanıtı (impulse response).
- $H(\omega)$ (ya da $H(j\omega)$): sistemin frekans yanıtı (frequency response).
- $H(s)$: transfer fonksiyonu.

Aynıları ayrık zamanda da geçerlidir. Ayrık zamanda frekans büyük omega ($\Omega$) ile yazılır: $h[n]$ dürtü yanıtı, $H(\Omega)$ frekans yanıtı, $H(z)$ ise sistem fonksiyonu ya da transfer fonksiyonudur. Laplace'ın yerine Z dönüşümü gelir.

## 2. Ayrık Zamanlı Fourier Dönüşümü (DTFT)

### 2.1 Tanım

Hoca DTFT'yi sürekli zamandaki formülden yola çıkarak kurdu. İntegral yerine toplam, $dt$ yerine $n$ üzerinden toplama, $e^{-j\omega t}$ yerine $e^{-j\Omega n}$ gelir (ekrandan, 00:20:00):

$$X(\Omega)=\sum_{n=-\infty}^{\infty}x[n]\,e^{-j\Omega n}$$

Ters dönüşüm, $\Omega$'ya göre $2\pi$ uzunluğundaki bir aralıkta alınan integralle yapılır:

$$x[n]=\frac{1}{2\pi}\int_{2\pi}X(\Omega)\,e^{j\Omega n}\,d\Omega$$

Hoca, sürekli zamandakiyle aynı sıkıntının burada da olduğunu söyledi: Toplam sonsuza gidiyorsa dönüşüm hesaplanamaz.

### 2.2 Örnek: $\delta[n]$

$\delta[n]$ yalnız $n=0$ anında $1$, diğer anlarda $0$ değerini alır. Toplamda yalnız $n=0$ terimi kalır ve $e^{0}=1$ olduğundan (ekrandan, 00:20:00):

$$X(\Omega)=\sum_{n=-\infty}^{\infty}\delta[n]\,e^{-j\Omega n}=1\cdot 1=1$$

### 2.3 Örnek: $u[n]$

$u[n]$ için toplam $n=0$'dan başlar: $1+\frac{1}{e^{j\Omega}}+\frac{1}{e^{j2\Omega}}+\cdots$ diye sonsuza kadar gider. Hoca bu toplamın sonucunu ekranda $\pi\delta(\Omega)+\frac{1}{1+e^{-j\Omega}}$ olarak yazdı (ekrandan, 00:20:00).

> **Ders sonrası not:** Ekranda paydada $1+e^{-j\Omega}$ yazıyor; doğrusu büyük olasılıkla $1-e^{-j\Omega}$'dır. Standart sonuç $U(\Omega)=\frac{1}{1-e^{-j\Omega}}+\pi\sum_{k}\delta(\Omega-2\pi k)$ biçimindedir; $\delta$ terimi $2\pi$ periyotla tekrarlanır.

### 2.4 Örnek: $a^n u[n]$

$x[n]=a^n u[n]$ için $u[n]$ yüzünden toplam $n=0$'dan başlar:

$$X(\Omega)=\sum_{n=0}^{\infty}a^n e^{-j\Omega n}=\sum_{n=0}^{\infty}\left(a\,e^{-j\Omega}\right)^n=\frac{1}{1-a\,e^{-j\Omega}}$$

Burada $n$ ortak üs olarak dışarı alındı ve geometrik seri formülü uygulandı. Hoca sonucu sürekli zamandaki $e^{-at}u(t)\rightarrow\frac{1}{s+a}$ benzeri sonuca benzetti.

**Soru:** $a$'yı neden aşağıya (paydaya) aldık? **Cevap:** Hoca ara adımda yazdığı ifadenin karıştığını kabul etti ve düzeltti. İfade $\left(\frac{a}{e^{j\Omega}}\right)^n$ biçiminde düşünülürse geometrik seri formülünden sonuç doğrudan gelir; uzun ispata gerek yoktur, tablolar vardır.

> **Ders sonrası not:** Hoca konuşurken sonucu bir an $\frac{1}{1-a\,e^{j\Omega}}$ diye söyledi; doğrusu üssü negatif olan $\frac{1}{1-a\,e^{-j\Omega}}$'dır.

Bu sonucun bir şartı vardır: $|a|<1$ olmalıdır. $a$ örneğin $2,3,4,5$ olsaydı $a^n$ üstel olarak büyür ve toplam sonsuza giderdi. $0<a<1$ ise $a^n$ küçülen bir dizidir ve toplam alınabilir.

Hoca DTFT'nin kullanım alanlarını da hatırlattı: Ayrık konvolüsyonu zamanda "ters çevir, kaydır, çarp, topla" diye hesaplamak yerine işaretlerin Fourier dönüşümleri alınır, çarpılır, ters dönüşümle sonuç bulunur. Ayrık zamanda diferansiyel denklem yerine fark denklemleri (difference equations) vardır ve bunlar da bu yolla çözülebilir.

## 3. Z Dönüşümünün Tanımı

Z dönüşümü, Fourier dönüşümünün daha genel hâlidir (ekrandan, 00:25:00):

$$X(z)=\sum_{n=-\infty}^{\infty}x[n]\,z^{-n},\qquad z=r\,e^{j\Omega}$$

$z$ karmaşık bir sayıdır. $r=1$ alınırsa $z=e^{j\Omega}$ olur ve Z dönüşümü doğrudan DTFT'ye dönüşür. Hoca $r$'nin aslında işarete uygulanan bir ölçekleme katsayısı olduğunu ve Z düzleminde bir çember tanımladığını söyledi.

Hoca bu konuda çok sık karşılaşılacak kuralı ayrıca yazdı:

$$\sum_{n=0}^{\infty}r^n=\frac{1}{1-r},\qquad |r|<1$$

Laplace dönüşümünde ROC düzlemi sağ taraflı ve sol taraflı olarak bölüyordu. Z dönüşümünde ise ROC çemberlerle ifade edilir.

## 4. $a^n u[n]$ ve Sol Taraflı Karşılığı: Yakınsama Bölgesi

### 4.1 Sağ taraflı işaret: $x[n]=a^n u[n]$

$$X(z)=\sum_{n=0}^{\infty}a^n z^{-n}=\sum_{n=0}^{\infty}\left(a z^{-1}\right)^n=\frac{1}{1-a z^{-1}}$$

Pay ve payda $z$ ile çarpılırsa aynı ifade $\frac{z}{z-a}$ olarak da yazılır. İkisi de aynı şeydir.

Hoca sıfır ve kutup kavramlarını Laplace'tan hatırlattı: Kutup paydayı sıfırlayan, sıfır ise payı sıfırlayan değerdir. $\frac{z}{z-a}$ biçiminde $z=a$'da bir kutup, $z=0$'da bir sıfır görülür.

ROC'u bulmak için serinin yakınsama şartına bakılır:

$$|a z^{-1}|<1\ \Rightarrow\ \left|\frac{a}{z}\right|<1\ \Rightarrow\ |z|>|a|$$

Yani ROC, $a$'daki kutbun tanımladığı çemberin dışıdır. Hoca Z düzlemini gerçel ve sanal eksenleriyle çizdi, kutbu ve sıfırı işaretledi, kutuptan geçen çemberi çizdi (ekrandan, 00:40:00).

### 4.2 Sol taraflı işaret: $x[n]=a^n u[-n-1]$

Farkı görmek için hoca aynı cebirsel ifadeyi veren bir başka işaret aldı (ekrandan, 00:35:00):

$$X(z)=\sum_{n=-\infty}^{\infty}a^n u[-n-1]\,z^{-n}=\sum_{n=-\infty}^{-1}a^n z^{-n}=\sum_{n=-\infty}^{-1}\left(a z^{-1}\right)^n$$

$u[-n-1]$ yalnız $n\le -1$ için $1$'dir. Toplamın sınırları $n\to -n$ ile çevrilir:

$$\sum_{n=1}^{\infty}\left(a^{-1}z\right)^n=\sum_{n=0}^{\infty}\left(a^{-1}z\right)^n-1=\frac{1}{1-a^{-1}z}-1$$

Bu serinin yakınsaması için $|a^{-1}z|<1$, yani $|z|<|a|$ gerekir. Sağ taraflı işarette $|z|>|a|$ bulunmuştu; burada ROC kutbun tanımladığı çemberin içidir.

> **Ders sonrası not:** Altyazıda son sadeleştirme net değil. $\frac{1}{1-a^{-1}z}-1=\frac{a^{-1}z}{1-a^{-1}z}=\frac{z}{a-z}=-\frac{z}{z-a}$ olur. Yani $a^nu[-n-1]$'in dönüşümü $-\frac{z}{z-a}$'dır; standart tablolarda bu yüzden $-a^nu[-n-1]\leftrightarrow\frac{1}{1-az^{-1}}$, $|z|<|a|$ çifti yer alır. Sağ ve sol taraflı işaretler aynı cebirsel ifadeyi (işaret farkıyla) verir; onları ayıran ROC'tur.

## 5. ROC Kuralları ve Kararlılık

Hoca ROC ile ilgili notları ekrana yazdı (ekrandan, 00:40:00):

- Sağ taraflı dizilerde ROC, en büyük kutbun tanımladığı çemberin dışındadır. (Ayrık işaret bir dizi olduğu için "dizi" deniyor.)
- Sol taraflı dizilerde ROC, en küçük kutbun tanımladığı çemberin içindedir.
- İki taraflı dizilerde ROC iki çember üzerinden incelenir: iki çemberin arasında olabilir; ayrıca bakmak gerekir.
- ROC birim çemberi içeriyorsa sistem kararlıdır. Laplace'ta ROC'un $j\omega$ eksenini içermesi gerekiyordu; burada birim çemberi içermesi gerekir.
- Sağ taraflı (nedensel) sistemler için bütün kutuplar birim çemberin içindeyse sistem BIBO kararlıdır. Sağ taraflı sistemler $u[n]$, $u(t)$ gibi davranan, yani nedensel sistemlerdir.

> **Hocanın vurgusu:** Bir işaretin ya da sistemin BIBO kararlılığını $t$ ya da $n$ düzleminde bulmak zordur; Z düzleminde bu çok daha rahat elde edilir.

$z=re^{j\Omega}$'daki $e^{j\Omega}$ terimi, $\Omega$ değiştikçe gerçel ve sanal kısmı $-1$ ile $+1$ arasında değişen bir değer alır ve birim çemberi tanımlar. ROC'un birim çembere göre konumu buradan yorumlanır.

## 6. Gecikme Özelliği ve Polinom Gösterimi

Hoca önce Laplace'taki gecikme özelliğini sordu: $x(t)$'nin Laplace dönüşümü $X(s)$ ise, $x(t-\alpha)$'nın dönüşümü ne olur? Bir öğrenci $X(s)$ cevabını verdi, gecikme için de bir tahmin yaptı. Hoca sonucun bir üstel çarpan olduğunu söyledi (ekrandan, 00:40:00).

> **Ders sonrası not:** Hoca "$e$ üzeri alfa ile çarpmış oluyor" dedi; doğrusu $x(t-\alpha)\leftrightarrow e^{-\alpha s}X(s)$'tir.

Ayrık zamanda gecikme $n-1$, $n-n_0$ diye yazılır ve Z dönüşümünde karşılığı $z^{-n_0}$ ile çarpmaktır (ekrandan, 01:00:00):

$$x[n-1]\ \Longleftrightarrow\ z^{-1}X(z),\qquad x[n-n_0]\ \Longleftrightarrow\ z^{-n_0}X(z)$$

Hoca bunu örnek üzerinden gösterdi. $\delta[n]$'nin Z dönüşümü $1$'dir. $\delta[n-1]$ için toplamda yalnız $n=1$ terimi kalır ve sonuç $z^{-1}$ olur. $\delta[n]$'nin sonucu olan $1$ de aslında $z^{0}$'dır. Benzer biçimde $\delta[n+2]\rightarrow z^{2}$'dir.

> **Hocanın vurgusu:** Bu özellik çok kullanılacak. Herhangi bir işaret $\delta$'lar cinsinden yazılıp Z dönüşümünde polinom biçimine getirilebilir. Ayrık konvolüsyonun en kolay yolu polinom çarpımıdır.

## 7. Konvolüsyonun Z Dönüşümüyle Hesaplanması

Hoca konvolüsyon örneğini ekranda çözdü (ekrandan, 00:45:00). Giriş $x[n]=[1,\ 1]$, sistem $h[n]=[2,\ 3]$; ikisinin de ilk elemanı $n=0$'dadır.

**Zaman düzleminde:** $h$ ters çevrilip kaydırılır, karşılıklı çarpılıp toplanır. Önce yalnız $1\cdot2=2$, sonra $1\cdot3+1\cdot2=5$, sonra $1\cdot3=3$ bulunur. Sonuç $[2,\ 5,\ 3]$'tür.

**Z düzleminde:** İşaretler $\delta$'larla yazılır:

$$x[n]=\delta[n]+\delta[n-1],\qquad h[n]=2\delta[n]+3\delta[n-1]$$

$$X(z)=z^{0}+z^{-1},\qquad H(z)=2z^{0}+3z^{-1}$$

Konvolüsyon Z düzleminde çarpmaya karşılık gelir, $Y(z)=X(z)H(z)$:

$$Y(z)=(z^{0}+z^{-1})(2z^{0}+3z^{-1})=2z^{0}+3z^{-1}+2z^{-1}+3z^{-2}=2z^{0}+5z^{-1}+3z^{-2}$$

Bu, $2\delta[n]+5\delta[n-1]+3\delta[n-2]$'nin Z dönüşümüdür. Yani $y[n]$, $n=0$'da $2$, $n=1$'de $5$, $n=2$'de $3$ birimdir. Sonuç zaman düzlemindekiyle aynıdır (python `numpy.convolve` ile $[2,5,3]$ doğrulandı).

> **Ders sonrası not:** Hoca son değeri söylerken "$n=-2$ anında üç birim" dedi; doğrusu $n=2$'dir ($3z^{-2}$ terimi).

## 8. Slaytlardan Örnekler: Polinom Gösterimi, Kuvvet Serisi, Kaskad Sistemler

### 8.1 Z dönüşümü neden kullanılır?

Hoca slaytlara geçti. Z dönüşümü, ayrık zamanlı işaret ve sistemleri polinomlarla ifade ederek analizi kolaylaştırır. Örneğin 10 000 değerli bir ses verisine ortalama işlemi uygulayan bir filtre, Z dönüşümüyle polinom biçiminde yazılabilir ve algoritma olarak çok daha kolay hâle gelir. Şimdiye kadar üç düzlem kullanıldı: $n$ düzlemi (işaretler C'deki diziler gibi gösterilir), Fourier (frekans) düzlemi ve bunları daha kapsamlı inceleyen Z düzlemi.

Hoca ses analizinden bir örnek anlattı: İnsan ses yolu (vocal tract) fizyolojik ve anatomik yapısıyla Z düzleminde bir formül olarak modellenir. Bu model, sesin üretilme biçimini ve ayırt edici özelliklerini bulmakta kullanılır. Sayısal işaret işleme, ses ve konuşma işleme, görüntü işleme gibi derslerde bu konuların ayrıntısına girilir.

Frekans düzleminde hem $j$ hem $\Omega$ bulunduğu için ifadeler karışabilir; Z düzlemi daha derli toplu ve kolay bir hesaplama sağlar. Sıfır-kutup diyagramı da sistemin kararlılığını ve karakteristiğini incelemek için iyi bir yöntemdir.

### 8.2 Eşdeğer gösterimler (ekrandan, 00:50:00)

Slaytta $h[n]=\delta[n]-\delta[n-1]$ sistemi ve eşdeğer frekans düzlemi gösterimi vardı:

$$H(e^{j\hat\omega})=\sum_n h[n]\,e^{-j\hat\omega n}=1-e^{-j\hat\omega}$$

Hoca bunu ödevdeki yankı sistemine bağladı: Bir konuşma işaretine işaretin kendisi ($1$ katsayılı) ve 400 örnek sonra $0.4$ katsayılı, biraz daha ileride yine $0.4$ katsayılı kopyalar ekleyen bir sistem, konvolüsyonla iki yankı ekler. Böyle sistemlerin frekans düzlemi gösterimi toplam sembolü yüzünden "güzel değildir"; Z düzleminde daha kompakt yazılır.

<!-- BELİRSİZ: Yankı sistemindeki katsayılar altyazıdan alındı ("bir değerini alıyor, bir de 400'de 0.4, ileride bir de 0.4"); bu kısmın karesi yok. -->

### 8.3 Polinom gösterimi ve sıfırıncı örneğin yeri

Hoca, $h[n]$ doğrudan $n=0$'dan başlıyorsa $H(z)$'nin toplam sembolüne gerek kalmadan $z^{0},z^{-1},z^{-2},\dots$ katsayılarıyla yazılacağını söyledi. Sıfırıncı örnek başka bir yerde olsaydı pozitif üsler ($z^{2}$, $z^{1}$) de gelirdi; bu yüzden sıfır noktasına ayrıca dikkat etmek gerekir. Slayttaki bir örnekte işaret $n<-1$'de sıfırdı ve dönüşümü $2z^{0}+4z^{-1}+6z^{-2}+\cdots$ biçimindeydi. $z^{-k}$'nın katsayısı, $n=k$ anındaki örneği verir.

<!-- BELİRSİZ: Bu slayt örneğinin tam dizisi karelerde görünmüyor; yalnız altyazıdaki 2, 4, 6 katsayıları aktarıldı. -->

### 8.4 $0.8^n u[n]$

Slaytta değerleri $0.8$'in kuvvetleri biçiminde azalan bir işaret vardı: $x[n]=0.8^n u[n]$. Seriye açılıp geometrik seri formülü uygulanır:

$$X(z)=\sum_{n=0}^{\infty}0.8^n z^{-n}=\frac{1}{1-0.8z^{-1}}=\frac{z}{z-0.8}$$

İlk biçimde sıfır görünmez, ikinci biçimde $z=0$'daki sıfır görünür. Her iki biçimde de $0.8$'de bir kutup vardır. Kutup birim çemberin içindedir; bu kararlılık hakkında yorum yapmayı sağlar.

### 8.5 Kuvvet serisiyle ters dönüşüm (ekrandan, 00:55:00)

$X(z)=\frac{1}{z+1.2}$ verilmiş ve $x[n]$ isteniyor. Pay ve payda $z^{-1}$ ile çarpılır, sonra seri açılımı yapılır:

$$X(z)=\frac{1}{z+1.2}=\frac{z^{-1}}{1+1.2z^{-1}}=z^{-1}\left(1+1.2z^{-1}\right)^{-1}$$

$$=z^{-1}\left\{1+(-1.2z^{-1})+(-1.2z^{-1})^2+(-1.2z^{-1})^3+\cdots\right\}$$

$$=z^{-1}-1.2z^{-2}+1.44z^{-3}-1.728z^{-4}+\cdots$$

Buna göre $n=0$'dan başlayarak $x[n]$ değerleri $0,\ 1,\ -1.2,\ 1.44,\ -1.728,\ \dots$'dir (python ile $(-1.2)^{n-1}u[n-1]$ değerleri olarak doğrulandı).

> **Hocanın vurgusu:** Bu dönüşümleri iki yönde de yapabiliyor olmak lazım.

> **Ek bilgi (derste anlatılmadı):** Bu açılım $|1.2z^{-1}|<1$, yani $|z|>1.2$ için geçerlidir; bu da sağ taraflı (nedensel) çözümü seçer. Kutup $-1.2$ birim çemberin dışında olduğu için bu dizi büyüyerek salınır ve mutlak toplanabilir değildir.

### 8.6 Sistem fonksiyonu ve konvolüsyon toplamı

$H(z)$, sistemin dürtü yanıtının Z dönüşümüdür ve sistem fonksiyonu ya da transfer fonksiyonu diye anılır. Ayrık konvolüsyon toplamı $y[n]=\sum_k h[k]\,x[n-k]$'dır. Geciktirilmiş $x[n-k]$ terimleri Z düzleminde $z^{-k}$ ile çarpmaya karşılık gelir. Örneğin $6x[n]$ terimi $6$, $5x[n-1]$ terimi $5z^{-1}$, $x[n-2]$ terimi $z^{-2}$ olur.

### 8.7 Bir birim geciktirme örneği

Slaytta $h[n]=\delta[n-1]$, yani bir birim geciktirme sistemi vardı. Giriş bu sistemden geçince $x[n-1]$ olur. Bunu yapmak yerine $X(z)$ bulunup $z^{-1}$ ile çarpılabilir ve ters dönüşüm alınabilir: $Y(z)=z^{-1}X(z)$. Sonlu bir dizide bu, dizinin başına bir $0$ koymak ve diğer örnekleri birer adım kaydırmak demektir; $n=0$'daki $3$ değeri $n=1$'e kayar.

<!-- BELİRSİZ: Slayttaki giriş dizisi karelerde görünmüyor; altyazıda gecikmeli dizinin katsayıları "3, 4, 1, 5, 9" diye geçiyor, eksik okunmuş olabilir. -->

### 8.8 Negatif indeksler

**Soru:** Uygulamalarda neden $n=-3$, $n=-5$ gibi negatif indeksler kullanmıyoruz? **Cevap:** Matematiksel olarak kullanılabilir. Ancak bilgisayarda, örneğin C dilinde dizilerde negatif indeks yoktur; indeksler sıfırdan başlar. Kaydedilmiş bir işaretin negatif zamandaki değeri olmaz, sıfırdan itibaren başlar. Nedensellik ise sistemlerle ilgili bir kavramdır.

### 8.9 Konvolüsyon ve kaskad sistemler

Slaytta bir konvolüsyon örneği önce zaman düzleminde, sonra Z dönüşümüyle çözülmüştü: Girişin ve dürtü yanıtının dönüşümleri ($1+z^{-1}+z^{-2}+\cdots$ ve $1+2z^{-1}+3z^{-2}+\cdots$ biçiminde) çarpılır, $Y(z)$ bulunur, ters dönüşümle $y[n]$ dizi ve $\delta$ biçiminde yazılır.

<!-- BELİRSİZ: Bu slayt örneğinin dizileri ve sonucu karelerde yok; altyazıda sonuç "1, 1, 1, 2, 2, 2" diye bozuk geçiyor. -->

Kaskad (art arda bağlı) sistemlerde $y[n]$'yi bulmak için zaman düzleminde önce $h_1[n]*h_2[n]$, sonra girişle konvolüsyon yapmak gerekir; bu uzun bir işlemdir. Z düzleminde ise eşdeğer sistem doğrudan çarpımdır: $H(z)=H_1(z)H_2(z)$. Slayttaki örnekte iki sistemin çarpımı $1-z^{-2}$ çıkıyordu; yani $y[n]=x[n]-x[n-2]$. Bir ses dizisini iki birim öteleyip kendisinden çıkarmak demektir; bu bir fark sistemidir.

<!-- BELİRSİZ: Kaskad örneğindeki $H_1(z)$ ve $H_2(z)$ karelerde görünmüyor; sonuç altyazıdan ("1 çarpı z üzeri eksi 2", "iki birimi öteleyin, birbirinden çıkarın") kuruldu. -->

## 9. Sıfırlar, Kutuplar ve Frekans Yanıtı

Aradan sonra hoca "Zeros of H(z) and the Frequency Domain" bölümüne geçti (ekrandan, 01:10:00). $z=re^{j\Omega}$ olduğundan $z$ yerine $e^{j\hat\omega}$ konursa $H(z)$'den frekans yanıtı elde edilir (ekrandan, 01:15:00):

$$H(z)=\sum_{k=0}^{M}b_k z^{-k}\quad\xrightarrow{\ z=e^{j\hat\omega}\ }\quad H(e^{j\hat\omega})=\sum_{k=0}^{M}b_k\left(e^{j\hat\omega}\right)^{-k}=\sum_{k=0}^{M}b_k e^{-j\hat\omega k}$$

Katsayılar iki düzlemde aynıdır. Elde $h[n]$ varken frekans yanıtını bulmak zor olabilir; önce $H(z)$ bulunur, sonra frekans düzlemine geçilir. Hoca ekranda toplamın $-\infty$'dan $+\infty$'a değil, $k=0$'dan $M$'ye alındığını işaretledi: Her durumda sonsuz toplam kullanılamaz, çünkü sonsuza gitme durumu vardır.

Hoca alçak geçiren filtreyi (low-pass filter) hatırlattı: İşaretin Fourier dönüşümü alınır, bir kesim frekansı belirlenir; bu frekansın altındaki bileşenleri geçiren, üstündekileri geçirmeyen bir $H(\omega)$ ile $X(\omega)$ çarpılır. Belli frekansları bastıran filtreler (reject) de aynı mantıkla çalışır. Z dönüşümünde de filtrenin $H(z)$'si alınıp çarpma yapılır.

Sıfır ve kutuplar: $H(z)$'yi sıfır yapan değerler sıfırlar, sonsuz yapan değerler kutuplardır. Slayttaki üçüncü dereceden bir FIR örneğinde sıfırlar karmaşık düzlemde (birim çember üzerinde) çıkıyordu; sıfırda üç kutup vardı. Hoca, ifade $z^{-1}$'in polinomu olarak yazıldığında kutupların doğrudan görülemediğini, pay ve payda $z^3$ ile çarpılınca $\frac{z^3+\cdots}{z^3}$ biçiminde üç kutbun $z=0$'da olduğunun görüldüğünü anlattı. Aynı yöntem $\frac{1}{1-0.8z^{-1}}=\frac{z}{z-0.8}$ örneğinde de kullanılmıştı.

<!-- BELİRSİZ: Üçüncü dereceden örneğin katsayıları karelerde yok; altyazıda sıfırlar için "1" ve "1 bölü 2 ... kökleri" geçiyor. -->

## 10. Filtreler: Ortalama Filtresi ve Geri Beslemeli Fark Denklemi

### 10.1 Üç noktalı ortalama filtresi (ekrandan, 01:20:00)

Hoca bir sayı dizisi ve $\left[\frac13,\ \frac13,\ \frac13\right]$ filtresi aldı. Filtre dizinin başından itibaren kaydırılır; her konumda karşılıklı değerler çarpılıp toplanır ve sonuç o noktaya yazılır. Dizinin ilk üç değeri $1,2,3$ ise:

$$1\cdot\tfrac13+2\cdot\tfrac13+3\cdot\tfrac13=\tfrac{6}{3}=2$$

Bu bir ortalama filtresidir: İşaretteki sivri, keskin noktaları yuvarlatır, geri kalan kısımları hemen hemen aynı bırakır. Aynı sonuç sürekli kaydırmak yerine iki dizinin Z dönüşümleri çarpılıp ters dönüşüm alınarak da bulunur. Hoca bunu kodla ya da Z dönüşümüyle elle denemeyi önerdi.

### 10.2 Geri beslemeli fark denklemi

Slayttaki denklem (ekrandan, 01:20:00):

$$y[n]=a_1\,y[n-1]+b_0\,x[n]+b_1\,x[n-1]$$

Bu bir geri beslemeli (feedback) fark denklemidir: Önceki çıkışlar mevcut girişlerle toplanır. Hoca bunu da bir yankıya benzetti. MATLAB'in `filter` fonksiyonu bu işi yapar. Slayttaki örnekte giriş katsayıları $3,\ -2$, çıkış katsayıları $1,\ -0.8$ idi:

$$y[n]=0.8\,y[n-1]+3\,x[n]-2\,x[n-1]$$

Her terimin Z dönüşümü alınır: $y[n]\rightarrow Y(z)$, $y[n-1]\rightarrow z^{-1}Y(z)$, $x[n]\rightarrow X(z)$. $Y(z)/X(z)$ oranı, Laplace'ta olduğu gibi $H(z)$'yi verir. $H(z)$, sistemin nasıl davranacağını söyleyen fonksiyondur. Slaytlarda bunun rekürsif olarak ($y[0]$, $y[1]$, ... tek tek) hesaplandığı örnekler de vardı; hoca Z dönüşümünün bunu çok daha rahat yaptığını söyledi.

### 10.3 Birinci dereceden IIR sistemin dürtü yanıtı

Dürtü yanıtı $h[n]=b_0\,a_1^n u[n]$ ise:

$$H(z)=\sum_{n=0}^{\infty}b_0\,a_1^n z^{-n}=b_0\sum_{n=0}^{\infty}\left(a_1z^{-1}\right)^n=\frac{b_0}{1-a_1z^{-1}},\qquad |z|>|a_1|$$

Bu bir IIR (sonsuz dürtü yanıtlı) filtredir. Girişte ve çıkışta gecikme olan başka IIR filtreler için de aynı Z dönüşümü kuralları uygulanır.

## 11. Temel Z Dönüşümü Çiftleri

Hoca, ters Z dönüşümü integralinin zor olduğunu, bu yüzden Laplace'ta olduğu gibi dönüşüm çiftlerini bilmenin yeterli olduğunu söyledi ve temel çiftleri yazdı (ekrandan, 01:25:00):

| $x[n]$ | $X(z)$ | ROC |
|---|---|---|
| $\delta[n]$ | $1$ | tüm $z$ |
| $u[n]$ | $\dfrac{1}{1-z^{-1}}=\dfrac{z}{z-1}$ | $\lvert z\rvert>1$ |
| $\delta[n-m]$ | $z^{-m}$ | |
| $a^n u[n]$ | $\dfrac{1}{1-az^{-1}}=\dfrac{z}{z-a}$ | $\lvert z\rvert>\lvert a\rvert$ |
| $n\,a^n u[n]$ | $\dfrac{az^{-1}}{(1-az^{-1})^2}$ | $\lvert z\rvert>\lvert a\rvert$ |
| $\cos(\omega_0 n)\,u[n]$ | $\dfrac{1-\cos\omega_0\,z^{-1}}{1-2\cos\omega_0\,z^{-1}+z^{-2}}$ | $\lvert z\rvert>1$ |

$n\,a^nu[n]$ için hoca Laplace'taki kuralı hatırlattı: Zamanda $t$ ile çarpım, $s$ düzleminde türeve karşılık geliyordu. Burada da $n$ ile çarpım, $z$'ye göre türev almayı gerektirir. Kosinüs çiftinin çok gerekli olmadığını da ekledi.

> **Ek bilgi (derste anlatılmadı):** $u[n]$ ve $\cos(\omega_0n)u[n]$ satırlarındaki ROC'lar tabloda derste söylenmedi; kutuplar birim çember üzerinde olduğu için sağ taraflı bu işaretlerde ROC büyük olasılıkla $|z|>1$'dir.

## 12. Basit Kesirlerle Ters Z Dönüşümü

Verilen $X(z)$ bilinen çiftlerden hiçbirine benzemiyorsa, Laplace'taki gibi basit kesirlere ayrılır. Örnekte payda $(1-\frac14z^{-1})(1-\frac13z^{-1})$ ve ROC $|z|>\frac13$ idi:

$$X(z)=\frac{A}{1-\frac14z^{-1}}+\frac{B}{1-\frac13z^{-1}}$$

Payda eşitlenip $z$ yerine uygun değerler verilerek $A=1$, $B=2$ bulunur. Hoca bu hesabı uzun uzun yapmadı, Laplace'takiyle aynı olduğunu söyledi.

<!-- BELİRSİZ: Örneğin payı altyazıda ve karelerde okunmuyor. $A=1$, $B=2$ ile pay $(1-\frac13z^{-1})+2(1-\frac14z^{-1})=3-\frac56z^{-1}$ olmalıdır (ara adım eklendi, python ile doğrulandı). -->

$$X(z)=\frac{1}{1-\frac14z^{-1}}+\frac{2}{1-\frac13z^{-1}}$$

Önceki çiftlere bakılır: $\frac{1}{1-az^{-1}}\leftrightarrow a^nu[n]$. Birinci terimde $a=\frac14$, ikincide $a=\frac13$'tür. ROC $|z|>\frac13$, yani en büyük kutbun dışı olduğu için işaret sağ taraflıdır ve $u[n]$ kullanılır:

$$x[n]=\left(\frac14\right)^n u[n]+2\left(\frac13\right)^n u[n]$$

Burada $2$, ikinci bileşenin genliğidir.

## 13. Fark Denkleminden Sistem Fonksiyonu ve Dürtü Yanıtı

Bu sefer diferansiyel denklem yerine fark denklemi verildi:

$$y[n]-\frac12\,y[n-1]=x[n]+\frac13\,x[n-1]$$

$H(z)$ isteniyor. $H(z)=\frac{Y(z)}{X(z)}$'dir. Her terimin Z dönüşümü alınır: $y[n]\rightarrow Y(z)$, $y[n-1]\rightarrow z^{-1}Y(z)$, $x[n]\rightarrow X(z)$, $x[n-1]\rightarrow z^{-1}X(z)$. Ortak parantezler alınır:

$$Y(z)\left(1-\tfrac12z^{-1}\right)=X(z)\left(1+\tfrac13z^{-1}\right)\ \Rightarrow\ H(z)=\frac{1+\frac13z^{-1}}{1-\frac12z^{-1}}$$

Ters dönüşüm için ifade ikiye ayrılır:

$$H(z)=\frac{1}{1-\frac12z^{-1}}+\frac13\cdot\frac{z^{-1}}{1-\frac12z^{-1}}$$

Birinci terim bilinen çifttir: $\left(\frac12\right)^n u[n]$. Soruda sistemin sağ taraflı olduğu verildiği için doğrudan $u[n]$ yazılır. İkinci terimde fark $z^{-1}$ çarpanıdır. $z^{-1}$ bir birim gecikme demektir; bu yüzden $n$ yerine $n-1$, $u[n]$ yerine $u[n-1]$ yazılır:

$$h[n]=\left(\frac12\right)^n u[n]+\frac13\left(\frac12\right)^{n-1}u[n-1]$$

İlk değerler $h[0]=1$, $h[1]=\frac12+\frac13=0.8\overline{3}$, $h[2]=0.41\overline{6}$, ... olur (python ile fark denklemi dürtü girişiyle çözülerek doğrulandı).

> **Ders sonrası not:** Hoca $z^{-1}$ çarpanını açıklarken bir an "bir türevdi" dedi, sonra "zamanda gecikme" diye düzeltti. Doğrusu zamanda bir birim gecikmedir.

Bu sisteme örneğin $x[n]=u[n]$ girişi uygulanırsa iki yol vardır: zaman düzleminde konvolüsyon ya da $H(z)$ ile $u[n]$'nin Z dönüşümünü çarpıp $Y(z)$'yi bulmak, sonra ters dönüşümle $y[n]$'ye geçmek.

> **Hocanın vurgusu:** Bu önemli bir soru tipidir, karşınıza bir yerlerde gelecek.

## 14. Sıfır-Kutup Diyagramı Örneği

Hoca bir örnek daha çözdü (ekrandan, 01:35:00 ve 01:40:00):

$$x[n]=7\left(\frac13\right)^n u[n]-6\left(\frac12\right)^n u[n]$$

Sistemin sıfırları ve kutupları isteniyor. Her terimin dönüşümü ayrı ayrı alınır:

$$X(z)=7\cdot\frac{1}{1-\frac13z^{-1}}-6\cdot\frac{1}{1-\frac12z^{-1}}=7\cdot\frac{z}{z-\frac13}-6\cdot\frac{z}{z-\frac12}$$

Bu hâliyle bırakılmaz; paydalar eşitlenir:

$$X(z)=\frac{7z\left(z-\frac12\right)-6z\left(z-\frac13\right)}{\left(z-\frac13\right)\left(z-\frac12\right)}$$

Payda iki kutup gösterir: $z=\frac13$ ve $z=\frac12$. Hoca bunları birim çemberle birlikte çizdi. İki terim de $u[n]$ içerdiği için sağ taraflıdır. Kural: sağ taraflı dizilerde ROC en büyük kutbun çemberinin dışıdır. En büyük kutup $\frac12$ olduğundan ROC $|z|>\frac12$'dir.

Sıfırlar için pay sıfıra eşitlenir. Hoca önce payı açtı: $7z^2-\frac{7z}{2}-6z^2+\frac{6z}{3}=z^2-\frac72z+2z$. Çarpanlarına ayırmakta zorlanınca $z$ parantezine alarak tekrar yaptı:

$$z\left(7z-3.5\right)-z\left(6z-2\right)=z\left(z-1.5\right)=z\left(z-\tfrac32\right)$$

Sonuç:

$$X(z)=\frac{z\left(z-\frac32\right)}{\left(z-\frac13\right)\left(z-\frac12\right)}$$

Sıfırlar $z=0$ ve $z=\frac32$, kutuplar $z=\frac13$ ve $z=\frac12$'dir (python ile pay polinomunun kökleri $0$ ve $1.5$ olarak doğrulandı). Hoca bunları $n$ düzleminden bulmanın mümkün olmadığını, bu tarz soruların çıkabileceğini söyledi.

## 15. Diğer Özellikler: Fark, Türev, Ölçekleme, Genişletme

Hoca özellikleri kısaca tekrar etti.

**Zamanda fark (differentiation / difference in time).** Ayrık işarette $n$'ye göre türev yerine birinci fark alınır: $x[n]-x[n-1]$. Z düzleminde karşılığı:

$$x[n]-x[n-1]\ \Longleftrightarrow\ X(z)-z^{-1}X(z)=\left(1-z^{-1}\right)X(z)$$

**Z düzleminde türev (difference in z domain).** İşaret $n$ ile çarpılırsa $X(z)$'nin $z$'ye göre türevi alınır, önüne eksi konur:

$$n\,x[n]\ \Longleftrightarrow\ -z\,\frac{dX(z)}{dz}$$

> **Ders sonrası not:** Altyazıda bu formül "eksi $X(z)$ çarpı $dz$" diye bozuk geçiyor; standart biçim büyük olasılıkla yukarıdaki $-z\,\frac{dX(z)}{dz}$'dir. $n\,a^nu[n]$ çifti bu kuraldan elde edilir.

**Ölçekleme (scaling).** İşaret $a^n$ ile çarpılırsa:

$$a^n x[n]\ \Longleftrightarrow\ X\!\left(\frac{z}{a}\right),\qquad \text{ROC: } |a|\,R$$

**Zamanda genişletme (time scale).**

$$x\!\left[\frac{n}{m}\right]\ \Longleftrightarrow\ X\!\left(z^{m}\right)$$

Hoca bunların ispatlarının gerekli olmadığını, cebirsel işlem ve temel kuralları bilmenin yeterli olduğunu söyledi.

> **Ek bilgi (derste anlatılmadı):** $x[n/m]$ ifadesi yalnız $n$, $m$'nin katı olduğunda tanımlıdır; diğer $n$ değerlerinde işaret sıfır kabul edilir. Bu "araya sıfır ekleme" işlemidir.

## 16. Basamak Yanıtı, Birinci Dereceden IIR Sistem ve Frekans Yanıtı

### 16.1 Basamak yanıtı (ekrandan, 01:45:00)

$y[n]=a_1y[n-1]+b_0x[n]$ sistemine $x[n]=u[n]$ uygulanırsa ne elde edilir? Hoca $x[n]$ yerine doğrudan $u[n]$ yazmanın olmayacağını, konvolüsyonla ya da Z düzleminde çarpımla bulunacağını söyledi. Slayttaki tablo, rekürsif hesabı gösteriyordu:

| $n$ | $x[n]$ | $y[n]$ |
|---|---|---|
| $n<0$ | $0$ | $0$ |
| $0$ | $1$ | $b_0$ |
| $1$ | $1$ | $b_0+b_0(a_1)$ |
| $2$ | $1$ | $b_0+b_0(a_1)+b_0(a_1)^2$ |
| $3$ | $1$ | $b_0(1+a_1+a_1^2+a_1^3)$ |
| $4$ | $1$ | $b_0(1+a_1+a_1^2+a_1^3+a_1^4)$ |

Z düzleminde girişin ve sistemin dönüşümleri çarpılıp ters dönüşüm alınarak aynı sonuç bulunur. Hoca geometrik seri ve geometrik dizi formüllerine bakmayı önerdi; derste genellikle $|a|<1$ iken $\frac{1}{1-a}$ biçimindeki basit durumlar incelenir.

> **Ek bilgi (derste anlatılmadı):** Tablodaki toplam kapalı biçimde $y[n]=b_0\,\frac{1-a_1^{\,n+1}}{1-a_1}\,u[n]$ olarak yazılabilir ($a_1\neq1$).

### 16.2 Birinci dereceden IIR sistem: $H(z)$, sıfır ve kutup

Genel sistem $y[n]=a_1y[n-1]+b_0x[n]+b_1x[n-1]$ için:

$$H(z)=\frac{b_0+b_1z^{-1}}{1-a_1z^{-1}}=\frac{b_0}{1-a_1z^{-1}}+\frac{b_1z^{-1}}{1-a_1z^{-1}}$$

Ters dönüşüm:

$$h[n]=b_0\,a_1^{\,n}\,u[n]+b_1\,a_1^{\,n-1}\,u[n-1]$$

İkinci terimde $z^{-1}$ çarpımı olduğu için $n$ yerine $n-1$ gelir.

Sayısal örnek $y[n]=0.8y[n-1]+3x[n]-2x[n-1]$ için hoca adımları tek tek yazdı:

$$Y(z)=0.8\,z^{-1}Y(z)+3X(z)-2z^{-1}X(z)$$

$$Y(z)\left(1-0.8z^{-1}\right)=X(z)\left(3-2z^{-1}\right)\ \Rightarrow\ H(z)=\frac{Y(z)}{X(z)}=\frac{3-2z^{-1}}{1-0.8z^{-1}}$$

Bu, sistem fonksiyonu ya da transfer fonksiyonudur. Hoca bunun "frekans yanıtı" diye adlandırılmadığını, çünkü içinde henüz frekans olmadığını vurguladı; $z$ yerine $e^{j\hat\omega}$ konunca frekans yanıtı olur. Bir girişin $X(z)$'si bununla çarpılırsa $Y(z)$ doğrudan bulunur, sonra ters dönüşümle çıkış elde edilir. Dürtü yanıtı $h[n]=3(0.8)^nu[n]-2(0.8)^{n-1}u[n-1]$ olur; ilk değerler $3,\ 0.4,\ 0.32,\ 0.256,\dots$ (python ile doğrulandı).

Sıfır ve kutup: Pay ve payda $z$ ile çarpılırsa $\frac{b_0z+b_1}{z-a_1}$ olur. Kutup $z=a_1$, sıfır $b_0z+b_1=0$'dan $z=-\frac{b_1}{b_0}$'dır. Kutuplar Z düzleminde sonsuza götüren noktalardır. Slayttaki örnekte $0.8$'de bir kutup, $-1$'de bir sıfır vardı.

### 16.3 Frekans yanıtı ve birim çember

$H(z)$ bulunduktan sonra frekans yanıtı için $z$ yerine $e^{j\hat\omega}$ konur. Frekans yanıtı karmaşık bir sayıdır; genlik spektrumunu çizmek için $|H(e^{j\hat\omega})|^2$ alınarak sanal kısımdan kurtulunur ve kosinüslü bir ifade elde edilir.

Birim çember ile $\hat\omega$ ilişkisi:

- $\hat\omega=0$: $z=e^{0}=1$.
- $\hat\omega=\pm\pi$: $z=e^{\pm j\pi}=\cos\pi\pm j\sin\pi=-1$.
- $\hat\omega=\pm\frac{\pi}{2}$: kosinüs bileşeni sıfırdır, $z=\pm j$.

Hoca MATLAB'de bir sistemin $H(z)$'sinin üç boyutlu görünümünü çizen hazır fonksiyonlar olduğunu söyledi. $H(z)=\frac{1}{1-0.8z^{-1}}$ örneğinde yüzey $z\approx0.8$'de sonsuza gider (kutup). Pay ve payda $z$ ile çarpılırsa $\frac{z}{z-0.8}$ olur ve $z=0$'daki sıfır görülür.

> **Hocanın vurgusu:** Sınavda sıfır-kutup diyagramında sık yapılan hata, kutbu gösterip sıfırı göstermemektir. $\frac{1}{1-0.8z^{-1}}$ biçiminde sıfır görünmez; $\frac{z}{z-0.8}$ biçimine getirince görünür. Buna dikkat edin.

### 16.4 Sinüzoidal giriş ve kaskad sistem

Giriş her zaman $a^nu[n]$ ya da $u[n]$ olmak zorunda değildir. Slayttaki örnekte bir $H(z)$ verilmiş ve bir kosinüs girişinin çıkışı sorulmuştu (ekrandan, 01:55:00). Hoca, $X(z)$ ile $H(z)$ çarpılıp ters dönüşüm alınınca çıkışın yine iki taraflı bir kosinüs olduğunu, ifadede faz ve genlik bilgisinin göründüğünü söyledi. Son olarak kaskad sistemlerde $H_1$ ile $H_2$'nin çarpılarak eşdeğer sistemin oluşturulduğunu tekrar etti.

## Örnek Sorular

**Soru 1** (ekrandan, 00:45:00): $x[n]=[1,\ 1]$ ve $h[n]=[2,\ 3]$ (ilk elemanlar $n=0$'da) için $y[n]=x[n]*h[n]$'yi Z dönüşümüyle bulun.

> **Çözüm:** $X(z)=1+z^{-1}$, $H(z)=2+3z^{-1}$. $Y(z)=(1+z^{-1})(2+3z^{-1})=2+5z^{-1}+3z^{-2}$. Ters dönüşüm: $y[n]=2\delta[n]+5\delta[n-1]+3\delta[n-2]=[2,\ 5,\ 3]$.

**Soru 2** (ekrandan, 00:55:00): $X(z)=\frac{1}{z+1.2}$ ise $x[n]$'nin ilk değerlerini kuvvet serisiyle bulun.

> **Çözüm:** $X(z)=z^{-1}(1+1.2z^{-1})^{-1}=z^{-1}-1.2z^{-2}+1.44z^{-3}-1.728z^{-4}+\cdots$. $n=0$'dan başlayarak $x[n]=0,\ 1,\ -1.2,\ 1.44,\ -1.728,\dots$

**Soru 3** (derste sözlü, 01:27:08): $X(z)$'nin paydası $(1-\frac14z^{-1})(1-\frac13z^{-1})$ ve ROC $|z|>\frac13$'tür. Basit kesirlere ayırarak ters dönüşümü bulun.

<!-- BELİRSİZ: Payın tam ifadesi altyazıda ve karelerde okunmuyor; aşağıdaki çözüm derste bulunan $A=1$, $B=2$ değerlerine dayanır. -->

> **Çözüm:** $X(z)=\frac{1}{1-\frac14z^{-1}}+\frac{2}{1-\frac13z^{-1}}$. ROC sağ taraflı işaret gösterir: $x[n]=\left(\frac14\right)^nu[n]+2\left(\frac13\right)^nu[n]$.

**Soru 4** (derste sözlü, 01:29:53): $y[n]-\frac12y[n-1]=x[n]+\frac13x[n-1]$ sağ taraflı sisteminin $H(z)$'sini ve $h[n]$'sini bulun.

> **Çözüm:** $H(z)=\frac{1+\frac13z^{-1}}{1-\frac12z^{-1}}$, $h[n]=\left(\frac12\right)^nu[n]+\frac13\left(\frac12\right)^{n-1}u[n-1]$.

**Soru 5** (ekrandan, 01:40:00): $x[n]=7\left(\frac13\right)^nu[n]-6\left(\frac12\right)^nu[n]$ işaretinin Z dönüşümünü, sıfırlarını, kutuplarını ve ROC'unu bulun.

> **Çözüm:** $X(z)=\frac{z(z-\frac32)}{(z-\frac13)(z-\frac12)}$. Sıfırlar $0$ ve $\frac32$, kutuplar $\frac13$ ve $\frac12$, ROC $|z|>\frac12$.

**Soru 6** (ekrandan, 01:20:00 ve 01:50:00): $y[n]=0.8y[n-1]+3x[n]-2x[n-1]$ sisteminin $H(z)$'sini, sıfırını ve kutbunu bulun.

> **Çözüm:** $H(z)=\frac{3-2z^{-1}}{1-0.8z^{-1}}=\frac{3z-2}{z-0.8}$. Kutup $z=0.8$, sıfır $z=\frac23$. Dürtü yanıtı $h[n]=3(0.8)^nu[n]-2(0.8)^{n-1}u[n-1]$.

**Soru 7 (Pop quiz)** (ekrandan, 01:55:00): $H(z)=\frac{2+2z^{-1}}{1-0.8z^{-1}}$ veriliyor. (a) Dürtü yanıtı $h[n]$'yi bulun. (b) $x[n]=\cos(0.25\pi n)$ girişi için çıkış $y[n]$'yi bulun.

> **Çözüm (derste verilmedi):** (a) $H(z)=\frac{2}{1-0.8z^{-1}}+\frac{2z^{-1}}{1-0.8z^{-1}}$ olduğundan $h[n]=2(0.8)^nu[n]+2(0.8)^{n-1}u[n-1]$; ilk değerler $2,\ 3.6,\ 2.88,\ 2.304,\dots$ Sıfır $z=-1$, kutup $z=0.8$. (b) Giriş her zaman var olan bir kosinüs olduğundan çıkış, frekans yanıtının $\hat\omega=0.25\pi$'deki değeriyle bulunur: $H(e^{j\pi/4})=\frac{2+2e^{-j\pi/4}}{1-0.8e^{-j\pi/4}}\approx5.18\,e^{-j1.309}$. Buna göre $y[n]\approx5.18\cos(0.25\pi n-1.309)$, yani faz yaklaşık $-0.4166\pi$ ($\approx-75^\circ$) olur (python ile hesaplandı ve fark denklemi uzun bir kosinüsle çalıştırılarak doğrulandı).

## Dersin Toparlaması

Bu derste ayrık zamanlı işaretler için frekans düzlemi araçları tamamlandı. Önce DTFT tanımlandı ve $\delta[n]$, $u[n]$, $a^nu[n]$ örnekleriyle toplamın yakınsamadığı durumlar görüldü. Ardından Z dönüşümü, DTFT'nin $z=re^{j\Omega}$ ile genelleştirilmiş hâli olarak tanıtıldı. Aynı cebirsel ifadenin sağ ve sol taraflı işaretlere ait olabileceği, bunu ROC'un belirlediği gösterildi. ROC kuralları ve kararlılık şartı (ROC'un birim çemberi içermesi, nedensel sistemde kutupların birim çemberin içinde olması) yazıldı.

Dersin ikinci yarısında Z dönüşümünün pratik gücü işlendi: Gecikme $z^{-1}$ ile çarpmadır, konvolüsyon polinom çarpımıdır, kaskad sistemler çarpımla birleşir. Fark denklemlerinden $H(z)$ bulundu, basit kesirlere ayırma ve tablo çiftleriyle ters dönüşüm yapıldı, sıfır-kutup diyagramları çizildi ve $z=e^{j\hat\omega}$ ile frekans yanıtına geçildi. Hoca sıfır-kutup diyagramında sıfırların da gösterilmesi gerektiğini ve fark denkleminden dürtü yanıtı bulmanın önemli bir soru tipi olduğunu vurguladı. Ders, kalan konuların başka bir çevrim içi oturumda sürdürüleceği söylenerek kapandı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
