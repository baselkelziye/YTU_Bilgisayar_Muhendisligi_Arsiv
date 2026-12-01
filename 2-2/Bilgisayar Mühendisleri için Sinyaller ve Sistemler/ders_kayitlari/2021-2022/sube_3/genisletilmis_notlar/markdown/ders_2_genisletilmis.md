# Ders 2 Genişletilmiş Notu: Görüntü Sinyali, Frekans Düzlemi, Sinyallerin Sınıflandırılması ve Sinyal Dönüşümleri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Görüntünün Matris Gösterimi ve Depolama Boyutu
- 2. Sinyal ve Sistem Kavramı
- 3. Neden Frekans Düzlemi?
- 4. Sinyallerin Sınıflandırılması
- 5. Örnek: Bir Sinyalin Özellikleri ve MATLAB ile Çizimi
- 6. Sistem Türleri ve Örnekleme
- 7. Sinyal Dönüşümleri
- 8. Periyodik Sinyaller ve Karmaşık Sayılar
- 9. Sinyal Enerjisi ve Gücü
- 10. Sinüzoidal, Karmaşık Üstel ve Üstel Sinyaller
- 11. Python ve MATLAB Uygulamaları
- Örnek Sorular

## 1. Görüntünün Matris Gösterimi ve Depolama Boyutu

Hoca derse, önceki derste atladığı bir konuyu beyaz tahta üzerinden kısaca anlatarak başladı: görüntülerin bilgisayarda nasıl tutulduğu.

Gri tonlu (siyah-beyaz) bir görüntü MATLAB ya da benzeri bir programa yüklendiğinde bir tablo, daha doğrusu bir matris olarak görünür. Matrisin her elemanı görüntünün bir pikselidir. Örneğin $I$ görüntüsünün (1,1) konumunda 20, başka bir konumunda 150, bir başkasında 200 değeri olabilir.

Ses sinyali zamana göre değişir ve $s(t)$ diye gösterilir; bağımsız değişken açıkça zamandır. Görüntüde ise değer konuma göre değişir. Satır ve sütun indisleri $m$ ve $n$ olmak üzere görüntü $I(m,n)$ biçiminde yazılır; yani hem $m$'ye hem $n$'ye bağlıdır.

Piksel değeri büyüdükçe ton beyaza, küçüldükçe siyaha yaklaşır. 8 bitlik bir görüntüde ölçek şöyledir: 0 siyah, 255 beyaz, aradaki değerler gri tonlar.

### 1.1 Depolama için gereken bit sayısı

Hoca şu soruyu sordu: Görüntünün boyutu $W \times H$ olsun ve her piksel için 8 bit ayrılsın. Bu görüntüyü saklamak için kaç bit gerekir? Bir öğrenci 192 cevabını verdi. Hoca bunun tahtadaki $6 \times 4$'lük matris için doğru olduğunu söyledi (ekrandan, 00:15:00: tahtada sütunlara bölünmüş bir dikdörtgen matris çizimi):

$$6 \cdot 4 \cdot 8 = 192 \text{ bit}$$

Genel formül ise şudur:

$$\text{bit sayısı} = W \times H \times b$$

Burada $W$ genişlik, $H$ yükseklik, $b$ piksel başına bit sayısıdır (bit derinliği). Bu formül depolama alanını etkileyen bütün etkenleri gösterir:

- Uydu görüntüsünde çözünürlük, yani piksel sayısı çok yüksektir.
- Uydu ya da MR gibi biyomedikal görüntülerde bit derinliği 8 değil, daha yüksektir (örneğin 14 bit).
- Hem çözünürlük hem bit derinliği yüksekse görüntü bellekte çok yer kaplar.

## 2. Sinyal ve Sistem Kavramı

Hoca ikinci sunumdan devam etti. Sinyaller haberleşmede ve bilgi aktarımında çok kullanılır: bulunduğumuz ortamdaki radyo sinyalleri, telefon kablosundan gelen sinyal, modeme Ethernet kablosuyla gelen internet sinyali, ses, elektriksel gerilim. Sinyal kavramını bir uygulama alanıyla kısıtlamak mümkün değildir.

Sinyalin tanımı: **herhangi bir fiziksel büyüklük hakkında bilgi taşıyan matematiksel fonksiyondur.** Bisikletin fren kablosundaki gerilme, bir hücredeki enzim konsantrasyonu gibi örnekler verilebilir. Görüntü de bir sinyaldir; iki değişkene bağlı olduğu için iki boyutlu bir sinyaldir.

### 2.1 Sistemler

Radyo sinyallerinden söz ediyorsak, radyo alıcısı bir sistemdir: girişine FM sinyali gelir, çıkışında ses verir ve istenen FM yayını dinlenir. Modem ve telefon da sistem örnekleridir. Genel tanım: **sistem, giriş sinyallerini istenen çıkış sinyallerine dönüştüren yapıdır.** Bir sistemin tek değil birden çok girişi ve çıkışı olabilir.

Hoca slayttaki örnekleri anlattı:

- **Yay-kütle sistemi:** Bir çubuğa bir yay, yayın ucuna bir kütle bağlıdır. Çubuğun konumu $x(t)$, kütlenin konumu $y(t)$ olsun. Çubuk yukarı kaldırıldığında kütle aşağı yukarı salınmaya başlar. Sistemin matematiksel denklemleri modele yerleştirilirse, herhangi bir giriş için çıkışın nasıl olacağı sistem çalıştırılmadan simüle edilebilir. Hoca sistem modellemenin en güzel yanının bu olduğunu söyledi.
- **Tank sistemi:** Bir musluktan belirli bir debiyle akan su önce bir tanka, sonra ikinci bir tanka boşalır; ikinci tankın ucundan çıkan akış hızı $r_2(t)$'dir. Belirli bir giriş verildiğinde çıkışın nasıl değiştiği slaytta gösterildi.
- **Hücresel telefon haberleşmesi:** Kendi telefonumuza konuşuruz, ses başka bir telefona aktarılıp orada yeniden ses olarak çıkar.

Bu örnekler sinyal ve sistemlerin yalnız bilgisayar mühendisliğiyle sınırlı olmadığını gösterir: mekanik, akustik ve başka türde sistemler olabilir.

### 2.2 Alt sistemler ve kaskat bağlama

Ses iletimini tek bir sistem gibi görsek de içinde alt parçalar vardır. Telefon sesi mikrofonla alır, analog-dijital dönüştürücüyle sayısallaştırır ve elektromanyetik dalgalarla baz istasyonuna gönderir. Sinyal istasyondan istasyona, alıcıya en yakın olana aktarılır ve oradan yine elektromanyetik dalgalarla diğer telefona iletilir. Bunların her biri bir sistemdir ve onların da alt sistemleri vardır.

**Kaskat bağlama**, bir sistemin çıkışının diğerinin girişine bağlanmasıdır. Örnekte telefon sisteminin çıkışı bir kulenin girişi, o kulenin çıkışı başka bir kulenin girişi olur.

Sinyaller matematiksel fonksiyon olduğu için bağımsız değişkenleri (çoğunlukla zaman) ve bağımlı değişkenleri (sinyalin kendi değeri: gerilim, ses basıncı vb.) vardır.

## 3. Neden Frekans Düzlemi?

Hoca bu ders kapsamında çoğunlukla frekans düzlemi ve Fourier dönüşümüyle çalışılacağını söyledi ve buna neden ihtiyaç duyulduğunu anlattı.

Fourier dönüşümünün temel söylediği şudur: **herhangi bir sinyal, sinüzoidlerin birleşimi olarak yazılabilir.** Burada tek bir sinüs düşünülmemelidir; karmakarışık bir sinyal, örneğin konuşma sesi de olabilir. Bu sinyal, farklı frekans ve genlikteki sinüs fonksiyonlarının toplamıyla elde edilebilir.

Slayttaki örnekte $\omega_1$ frekansında 0,1, $\omega_2$ frekansında 0,7, $\omega_3$ frekansında 0,2 genlikli bileşenler vardır:

$$f(t) = 0{,}1\sin\omega_1 t + 0{,}7\sin\omega_2 t + 0{,}2\sin\omega_3 t$$

Bileşenler ayrı ayrı çizilip toplandığında alttaki karmaşık sinyal elde edilir.
<!-- BELİRSİZ: Bu örneğin formülü altyazıdan alındı, slaytın karesi yok. Hocanın burada andığı "Ghost" adlı kavram altyazıdan anlaşılamadı. -->

Frekans düzleminin yararları (hoca ayrı ayrı açıkladı):

- Birçok sinyali basitleştirir ve anlamayı kolaylaştırır.
- Kolay bir gösterimi vardır.
- Doğrusal sistemler frekans düzleminde çok daha kolay çözülür; sistemin karakteristiği de frekans ekseninde çıkarılabilir.
- Doğrusal sistemlerin kontrolüne imkân verir.

### 3.1 Sinüzoid nedir?

Hoca "sinüzoid" denince ne anlaşıldığını sordu. Sinüsün yanı sıra kosinüs de sinüzoiddir; ikisine birlikte sinüzoid denir, çünkü kosinüs sinüsün ötelenmiş halidir ve biçimleri neredeyse aynıdır.

### 3.2 Piyano akoru örneği

Konservatuvar giriş sınavlarında sınav yapan kişi piyanoda birkaç notaya birlikte basar, adaydan notaları duyup söylemesini ister. Bu zor bir iştir, ama Fourier dönüşümüyle kolayca yapılabilir.

Slaytta (ekrandan, 00:35:00) üstteki grafik 0-3,5 saniye arasındaki dalga biçimidir. Yaklaşık 0,5. saniyeye kadar sinyal yoktur; o anda birkaç notaya birlikte basılır. Basıldığı anda genlik yüksektir (yaklaşık 0,3), sonra giderek söner. Alttaki grafik 0,7-0,8 saniye aralığına yakınlaştırılmış halidir: sinüse benzeyen, iniş çıkışlı bir yapı görülür. Ama bu görüntü notalar hakkında hiçbir bilgi vermez.

Sinyalin frekans dönüşümü alınırsa yatay eksen artık zaman değil frekans olur ve sinyalde hangi frekans bileşenlerinin bulunduğu görülür. Sonuç simetriktir. Yakından bakıldığında yaklaşık 200-300 Hz'de ve 550 Hz'de tepeler görülür; bu frekanslar hangi notalara karşılık geliyorsa o notalara basılmıştır.

Bir başka güzel yanı: sinyal ne kadar uzun olursa olsun (örneğin 10 dakikalık bir ses), Fourier dönüşümü sinyalin genel frekans karakterini gösterir. Zaman düzleminde ise uzun bir sinyalin neresine bakılacağı bilinmez ve bakılsa da frekansla ilgili bilgi çıkarılamaz.

### 3.3 Doğrusal sistemlerin analizi

Bir arabanın frene basıldıktan sonra ne zaman duracağı merak edilsin. Bu, fren sisteminden arabanın ağırlığına kadar birçok değişkene bağlıdır. Sistemi tasarlayanlar giriş ile çıkış arasındaki ilişkiyi diferansiyel denklemlerle modeller. Bu denklemleri çözmek ve bir girişe çıkışın nasıl tepki vereceğini anlamak zordur.

Slayttaki akış (ekrandan, 00:40:00):

```text
Giriş (kaldırım, basamak biçiminde) --> Araba dinamiği (diferansiyel denklemler) --> Çıkış (salınımlı yerleşme)
        |                                      |                                        ^
        v                                      v                                        |
Frekans düzleminde giriş  --> Transfer fonksiyonu (kolay çözüm, çarpma) --> Frekans düzleminde çıkış
```

Giriş ve diferansiyel denklemler frekans düzlemine taşınır. Diferansiyel denklemlerin frekans düzlemindeki karşılığı doğrudan transfer fonksiyonunu verir. Frekans düzlemindeki giriş transfer fonksiyonuyla çarpılarak çıkışın frekans düzlemindeki karşılığı bulunur. Ters dönüşümle zaman düzlemindeki çıkışa dönülür.

Hoca, "doğrudan girişten çıkışa gitmek varken neden bu kadar dolambaçlı yol izliyoruz" sorusuna şöyle cevap verdi: Doğrudan yolu elle çözmek, yorumlamak ya da simüle etmek çok zordur. Frekans düzleminde ise işlem çarpmaya indirgenir ve sonuç kolayca bulunur.

### 3.4 Kontrol: hız sabitleme

Basit bir modelde arabaya ne kadar gaz verilirse o kadar hıza ulaşılır. Ama hız sabitleyicide gaz verilirken istenen hıza yaklaşılıp yaklaşılmadığı bilinmez. Bu yüzden kapalı çevrim (geri beslemeli) sistem kullanılır: çıkıştaki hız ölçülür ve girişe geri beslenir. İstenen hız ile ölçülen hız arasındaki fark hatadır. Hata $K$ kazancıyla çarpılarak gaz komutuna dönüşür; hata büyükse daha çok gaz verilir ve hız istenen değere yaklaşır.

Bu yapı basit ve kullanışlı görünse de beklenen davranışı tutturamayabilir. $K$ çok büyükse hız istenen değerin bir üstüne çıkar, bir altına düşer; yani salınım olur ve araba kesik kesik hızlanıp yavaşlar.

## 4. Sinyallerin Sınıflandırılması

Hoca bu konuların bilindiğini ama tekrar etmenin yararlı olacağını söyledi.

### 4.1 Sürekli zaman ve ayrık zaman

Sürekli zaman sinyalinin bağımsız değişkeni zamandır ve sinyal zamanın her noktasında bir değer alır (ekrandan, 00:45:00: "A continuous-time signal will contain a value for all real numbers along the time axis").

Kosinüs sinyalinin genel biçiminde:

- Kosinüsün önündeki katsayı genliktir (amplitude).
- $t$'nin yanındaki katsayı $2\pi f$, yani açısal frekans $\omega$'dır.
- Sabit terim $\theta$ faz açısıdır.

Ayrık zaman sinyali ise yalnız eşit aralıklı noktalarda değer alır; genellikle sürekli bir sinyalin örneklenmesiyle elde edilir. Gösterimdeki fark önemlidir:

- Sürekli zamanda sinyal yuvarlak parantezle ve $t$ ile yazılır: $f(t)$.
- Ayrık zamanda köşeli parantezle ve $n$ ile yazılır: $f[n]$. $n$ örnek indisidir. Örneğin $f[0]$ sıfırıncı örneğin, $f[-2]$ eksi ikinci örneğin değeridir.

### 4.2 Analog ve dijital

Analog sinyal hem zamanda hem genlikte süreklidir. (Sürekli zaman sinyalinde yalnız zamanın sürekli olması aranır.) Dijital sinyal hem zamanda hem genlikte ayrıktır: yalnız belirli seviyeleri alabilir. Hocanın tahtadaki örneğinde dijital sinyal yalnız 0, 1 ve 2 seviyelerini alıyordu.

Analog-dijital dönüşümünün adımları bu ilişkiyi netleştirir:

- Örnekleme: sinyal zamanda ayrık hale gelir.
- Kuantalama (nicemleme): genlik belirli seviyelere çekilir.
- Kodlama: dijital sinyal elde edilir.

### 4.3 Periyodik ve aperiyodik

Bir fonksiyon

$$f(t) = f(t + T)$$

eşitliğini sağlıyor, yani kendini $T$ aralıklarla tekrar ediyorsa periyodiktir ve $T$ periyottur. Örneğin kosinüsün periyodu $2\pi$'dir. Kendini tekrar etmeyen sinyaller aperiyodiktir.

### 4.4 Nedensel, ters nedensel ve nedensel olmayan

Slayttaki tanımlar (ekrandan, 00:50:00):

- **Nedensel (causal):** bütün negatif zamanlarda sıfırdır; sağ yanlıdır.
- **Ters nedensel (anticausal):** bütün pozitif zamanlarda sıfırdır.
- **Nedensel olmayan (noncausal):** hem pozitif hem negatif zamanda sıfırdan farklı değerler alır.

Hoca bu sınıflandırmanın ileride işe yarayacağını söyledi.

### 4.5 Çift ve tek sinyaller

Çift sinyal düşey eksene göre simetriktir:

$$f(t) = f(-t)$$

Tek sinyal ise şu eşitliği sağlar:

$$f(t) = -f(-t)$$

Her sinyal, çift ve tek kısımlarının toplamı olarak yazılabilir:

$$f_e(t) = \frac{1}{2}\left[f(t) + f(-t)\right], \qquad f_o(t) = \frac{1}{2}\left[f(t) - f(-t)\right], \qquad f(t) = f_e(t) + f_o(t)$$

**Örnek.** Slayttaki bir $f(t)$ sinyalinin çift ve tek kısımları bulundu. Önce $f(t)$ ve zamanda terslenmiş $f(-t)$ yan yana çizilir, sonra nokta nokta toplanır:

- $t = -1$'de $f$ 1, $f(-t)$ 0 değerini alıyor: toplam 1.
- $t = 0$'da ikisi de 1: toplam 2.
- $t = 1$'de toplam 1.

Bu toplam $\frac{1}{2}$ ile çarpılır, yani bütün genlikler ikiye bölünür (sonuç: $t=-1$'de 0,5, $t=0$'da 1, $t=1$'de 0,5; ara adım eklendi). Tek kısım için aynı işlem çıkarmayla yapılır ve yine $\frac{1}{2}$ ile çarpılır. Bulunan çift ve tek kısımlar toplanınca sinyalin kendisi geri elde edilir.
<!-- BELİRSİZ: Örnekteki f(t) sinyalinin tam biçimi ekranda gösterildi, karesi yok; yalnız altyazıda söylenen nokta değerleri yazıldı. -->

### 4.6 Deterministik ve rastgele

Slayttaki tanım (ekrandan, 00:55:00): Deterministik sinyalin her değeri bir matematiksel ifade, kural ya da tabloyla belirlenmiştir. Rastgele sinyalin değerleri kesin tanımlı değildir, bir miktar değişkenlik gösterir. Slaytta ayrık bir sinüs (deterministik) ve gürültülü benzeri (rastgele) alt alta gösterilmişti.

Bu derste hep deterministik sinyallerle çalışılacak. Gürültü rastgele sinyale örnektir. Deterministik bir sinyalin 75. saniyedeki değeri $t$ yerine 75 yazılarak bulunur; rastgele sinyalde o anki duruma göre farklı değerler gelebilir.

## 5. Örnek: Bir Sinyalin Özellikleri ve MATLAB ile Çizimi

Slayttaki soru (ekrandan, 01:00:00):

$$f(t) = \begin{cases} \sin(2\pi t)/t, & t \ge 1 \\ 0, & t < 1 \end{cases}$$

Hoca bunun bir sınav sorusu olabileceğini söyleyip sırayla sordu:

- **Analog mu, dijital mi?** Bir öğrenci analog dedi; doğrudur.
- **Ayrık mı, sürekli mi?** Süreklidir: herhangi bir $t$ için, örneğin $t = 1{,}12$ için, $f(t)$ hesaplanabilir.
- **Periyodik mi?** Bir öğrenci periyodik dedi; hoca yanıldığını söyledi. Sinyal $t < 1$'de sıfırdır, sinüs ancak $t = 1$'den sonra başlar. Periyodiklik için sinyalin $-\infty$'dan $+\infty$'a kadar tekrar etmesi gerekir. Bu sinyal aperiyodiktir.
- **Nedensel mi?** Sağ yanlı olduğu için nedenseldir.
- **Çift mi, tek mi?** Simetrisi olmadığı için ne çift ne tektir; sol tarafı tamamen sıfır, sağ tarafında değerler vardır.
- **Deterministik mi?** Formülle tanımlandığı için deterministiktir.

Slayttaki cevap: sürekli zaman, analog, aperiyodik, sonsuz uzunlukta, nedensel, ne çift ne tek ve tanım gereği deterministik.

### 5.1 MATLAB ile çizim

Hoca slayttaki MATLAB kodunu anlattı:

- İlk üç satır her betikte yazılır: `clc` komut ekranını temizler, `clear all` değişkenleri siler, `close all` açık grafik pencerelerini kapatır.
- Fonksiyon parçalı olduğu için zaman da iki parçaya bölünür: $-10$'dan 1'e kadar ve 1'den 10'a kadar. `başlangıç:adım:bitiş` gösterimi bir vektör üretir; örneğin 1'den 10'a 0,01 adımla $1, 1{,}01, 1{,}02, \dots$ Böylece aralık çok küçük parçalara bölünür ve çizimde her yatay değere karşılık gelen düşey değer işaretlenir.
- İki zaman parçası arka arkaya eklenir. $t \ge 1$ kısmında `sin(2*pi*t1)./t1`, $t < 1$ kısmında `zeros` ile sıfır yazılır.
- `plot(time_axis, my_signal)` ile çizilir; `xlabel`, `ylabel` ve `title` ile eksen adları (Time, Amplitude) ve başlık verilir.
<!-- BELİRSİZ: MATLAB kod slaytının karesi yok; kod satırları altyazıdaki anlatımdan kuruldu, değişken adları kesin değil. -->

Çizimde sinyal $t = 1$'den sonra giderek söner. Hoca nedenini sordu: paydada $t$ vardır. Sinüs $-1$ ile 1 arasında değer alır; $t$ büyüdükçe bölüm küçülür, bu yüzden genlik azalır.

## 6. Sistem Türleri ve Örnekleme

Aradan sonra hoca üçüncü sunuma geçti. Ayrık zamanlı sinyalin indisleri tam sayıdır; sürekli zaman sinyalinde $t$ herhangi bir değer (örneğin 1,12) alabilir.

Sistemler giriş ve çıkış sinyallerinin türüne göre sınıflandırılır (ekrandan, 01:20:00):

- **Sürekli zaman sistemi:** girişi ve çıkışı sürekli zamanlıdır. Örnek: AM (Amplitude Modulation) ve FM (Frequency Modulation) radyo, tamamen mekanik araba. Bilgisayarlar yokken de radyolar vardı.
- **Ayrık zaman sistemi:** girişi ve çıkışı ayrık zamanlıdır. Örnek: bilgisayar oyunu, MATLAB; günlük hayattaki dijital cihazlar.
- **Hibrit sistemler** (A/D, D/A dönüştürücüler): örneğin elektronik kontrol üniteli (ECU) modern arabalar, ticari ve askeri uçakların çoğu.

### 6.1 Örnekleme

Sürekli zamandan ayrık zamana geçişin ilk adımı örneklemedir. $t$ yerine $nT$ yazılır:

$$x[n] = x(nT)$$

- $n = 0$: $t = 0$ anı, $x[0]$ (sıfırıncı örnek).
- $n = 1$: $t = T$ anı, $x[1]$.
- $n = 2$: $t = 2T$ anı, $x[2]$.

Yani her $T$ anında ($T$, $2T$, $3T$, ...) alınan değerler sırayla bir diziye aktarılır. $T$ örnekleme periyodudur; buna karşılık gelen frekans örnekleme frekansıdır. Hoca örnekleme frekansının en az ne olması gerektiğini sordu; bir öğrencinin cevabını onayladı: sinyaldeki en yüksek frekansın en az iki katı.

## 7. Sinyal Dönüşümleri

Hoca, en karmaşık durumda bir $x(t)$ verilip örneğin $10\,x(2t - 5)$'in çizilmesinin istenebileceğini söyledi. Bunlar matematikteki fonksiyon dönüşümleriyle yapılır; slayt her dönüşümün sinyale etkisini ayrı ayrı inceliyor.

### 7.1 Genlik ölçekleme

$A\,x(t)$: sinyal bir $A$ sayısıyla dışarıdan çarpılır, yalnız genlik değişir. $2x(t)$ istenirse bütün genlik değerleri 2 ile çarpılır. Gerçek hayatta ses seviyesini artırmak ya da çok yüksek gelen sesi düşürmek buna karşılık gelir. Ayrık zamanda da aynısı geçerlidir ve daha da kolaydır: her örnek ayrı ayrı ölçeklenir (0 olan 0 kalır, yaklaşık 0,5 olan yaklaşık 1 olur, yaklaşık 1 olan yaklaşık 2 olur).

### 7.2 Zamanda ölçekleme

$x(bt)$, $b > 0$:

- $b > 1$ ise sinyal zamanda $b$ kat **sıkışır**.
- $0 < b < 1$ ise sinyal **yayılır**.

Slayttaki örnekte $x(t)$ yaklaşık $-2$'den 2'ye uzanıyor, genliği 2. $x(2t)$'de $[-2, 2]$ aralığı $[-1, 1]$'e sıkışır. $b < 1$ olduğunda ise sinyal zamana göre yayılır. Hoca bu kuralların ezberlenmesi gerekmediğini, matematiksel olarak çıkarılabileceğini, ama genel davranışı bilmenin yorum için yararlı olduğunu söyledi.

### 7.3 Ayrık zamanda alt örnekleme

$y[n] = x[2n]$ için $n$'ye değer verilir (ekrandan, 01:30:00):

$$y[0] = x[0], \quad y[1] = x[2], \quad y[2] = x[4], \quad \dots$$

$y$'nin değerleri $x$'in ikişer atlanarak alınan örnekleridir. Slayttaki ifadeyle $x[nk]$, $x[n]$'in her $k$'ıncı örneğini alır, aradaki örnekler kaybolur ve dizi kısalır. Buna **alt örnekleme (downsampling)** ya da **seyreltme (decimation)** denir.

Hoca bunun günlük hayatta nerede kullanıldığını sordu ve cevabı kendisi verdi: $4 \times 4$'lük bir görüntü düşünülsün (gerçekte çok büyük bir görüntüyü temsil ediyor). Boyutu $2 \times 2$'ye düşürmek için her iki eksende ikişer atlanarak A, B, C, D pikselleri alınır; diğer pikseller hiç kullanılmaz. Büyük bir veriyi küçültmek için (yalnız görüntüde değil) alt örnekleme uygulanabilir.

### 7.4 Ayrık zamanda üst örnekleme

$y[n] = x[n/2]$ (ekrandan, 01:35:00):

- $y[0] = x[0]$.
- $y[1] = x[1/2]$: $x$ yalnız tam sayı indislerde tanımlı olduğu için burada değer yoktur, boşluk oluşur.
- $y[2] = x[1]$, ama $y[3]$ yine hesaplanamaz.

$[-2, 2]$ aralığı $[-4, 4]$'e genişler. Slayttaki ifadeyle $x[n/m]$'de ara örnekler sentezlenmelidir: sıfır konur ya da **interpolasyon** yapılır; dizi uzar. Örneğin $-4$ ile $-2$'deki değerlerin ortalaması alınarak $-3$'teki değer doldurulabilir; başka interpolasyon teknikleri de vardır. Buna **üst örnekleme (upsampling)** ya da interpolasyon denir.

Hoca kullanım alanını sordu (bir öğrenci DLSS teknolojisini önerdi; hoca bilmediğini söyledi). Hocanın örneği görüntüye yakınlaştırmadır: $2 \times 2$'lik A, B, C, D pikselli bir görüntü büyütülürken A ile B arasına $(A+B)/2$, B ile D arasına $(B+D)/2$ yazılır. Yakınlaştırmanın altında bu basit interpolasyon vardır.

### 7.5 Zamanda tersleme

$x(-t)$: sinyalin düşey eksene göre simetriği alınır. Ayrık zamanda da aynıdır.

### 7.6 Zamanda öteleme

$t_1 > 0$ için:

- $x(t - t_1)$: sinyal $t_1$ kadar sağa kayar, **gecikmiş** sinyaldir.
- $x(t + t_1)$: sinyal sola kayar, **ilerlemiş** (önce gelen) sinyaldir.

Belirleyici olan $t_1$'in önündeki işarettir. Örnekte tepesi $t = 0$'da 2 olan bir sinyal 1 saniye sağa kaydırılınca tepe 1 saniye sonra görülür; bu yüzden "gecikmiş" denir.

Kosinüs ve sinüs birbirinin ötelenmiş halidir:

$$\sin t = \cos\left(t - \frac{\pi}{2}\right)$$

Parantez içinde $-\pi/2$ olduğu için kosinüs $\pi/2$ kadar sağa kaydırılırsa sinüs elde edilir.

Ayrık zamanda zaman gecikmesi yerine **örnek gecikmesi** söz konusudur (ekrandan, 01:40:00): $n_1 > 0$ tam sayı olmak üzere $x[n - n_1]$ gecikmiş, $x[n + n_1]$ ilerlemiş sinyaldir; kayma tam sayı örnek kadardır. Slaytta $x[n]$ (0'da 2, $\pm 1$'de 1), $x[n+1]$ (bir örnek sola) ve $x[n-1]$ (bir örnek sağa) gösterildi.

### 7.7 Ölçekleme ve ötelemenin birlikte yapılması

Hoca bir sınav sorusu olarak ölçekleme ve ötelemenin birlikte yapıldığı bir örnek gösterdi ve iki yol anlattı:

- **Önce ölçekle, sonra ötele (scale first, then shift):** Önce 2 ile sıkıştırılır; önündeki katsayı 2 olduğu için sinyalin aralığı yarıya iner (örnekteki sinyal $-0{,}5$ ile $0{,}5$ arasına gelir). Genlik değişmez, çünkü genlik ölçeklemesi yoktur. Sonra sıkıştırılmış sinyal $t$ cinsinden yazılan öteleme kadar kaydırılır.
- **Önce ötele, sonra ölçekle:** Sık yapılan hata, $t$'yi 1 ötelemek ve sonra 2 ile sıkıştırmaktır; bu yanlıştır. Önce ötelenecekse, parantez içindeki **toplam öteleme miktarı** kadar ötelenmelidir. Örnekte bu 2 birimdi: sinyal 2 birim sağa kaydırılır (tepesi 0 yerine 2'ye gelir), sonra 2 ile sıkıştırılır ve aynı sonuç elde edilir.

<!-- BELİRSİZ: Örnekteki ifadenin tam biçimi karede görülemedi. Anlatıma göre büyük olasılıkla x(2t-2) = x(2(t-1)) biçimindeydi: önce sıkıştırılıp 1 birim sağa kaydırılıyor ya da önce 2 birim sağa kaydırılıp sıkıştırılıyor. -->

> **Ek bilgi (derste anlatılmadı):** $x(at - b)$ biçimindeki bir ifadede güvenli yol, ifadeyi $x\big(a(t - b/a)\big)$ diye yazmaktır. Önce $x(t)$, $b$ kadar sağa kaydırılıp $x(t-b)$ elde edilir, sonra $t$ yerine $at$ konarak sıkıştırılır. Ya da önce $x(at)$ elde edilip $b/a$ kadar sağa kaydırılır. İki yol da aynı sonucu verir.

Hoca sınava hazırlık için bir $x(t)$ sinyali üzerinden üç farklı dönüşümün istendiği deneme soruları da verdi; bunların kontrol edilmeyeceğini, öğrencilerin kendi aralarında çözebileceğini söyledi.
<!-- BELİRSİZ: Deneme sorularının içeriği ekranda gösterildi, karesi yok. -->

## 8. Periyodik Sinyaller ve Karmaşık Sayılar

### 8.1 Periyodik sinyal ve periyodik uzatma

Slayttaki örnekte (ekrandan, 01:45:00) periyodu 1 olan bir $x(t)$ ve onun 1 birim ötelenmiş hali $x(t-1)$ alt alta çizilmiş. Her periyotta sinyal yaklaşık $-1$'den başlayıp hızla yükselir ve 1'e yaklaşır; gri taralı tek periyot $x(t)$'de $[-0{,}5, 0{,}5]$ aralığında, $x(t-1)$'de $[0{,}5, 1{,}5]$ aralığındadır. Periyot 1 olduğu için 1 birim öteleme aynı sinyali verir:

$$x(t) = x(t + T) \;\Rightarrow\; x(t) = x(t+1) = x(t-1)$$

Hoca tahtaya $x(t) = x(t+T)$ yazdı. Yaygın periyodik sinyaller sinüs ve kosinüstür.

**Periyodik uzatma (periodic extension):** Tek bir periyot boyunca tanımlı bir sinyal, uç uca kopyalanarak periyodik hale getirilebilir. Bunun için sinyalin sürekli tekrar ettiği matematiksel olarak yazılır. Hoca bunun ilerideki derslerde lazım olabileceğini söyledi.

### 8.2 Karmaşık sayılar

Günlük hayatta her şeyi gerçel sayılarla ölçüyor gibiyiz, ama örneğin radar görüntülerinde karmaşık sayılar vardır ve haberleşmede karmaşık sayılar çok etkin kullanılır.

Karmaşık sayı iki biçimde gösterilir:

- Kartezyen gösterim: $z = x + jy$ (gerçel eksende $x$, sanal eksende $y$).
- Kutupsal (üstel) gösterim: $z = r e^{j\varphi}$.

Hoca $r$'nin nasıl bulunacağını sordu; bir öğrenci Pisagor teoremiyle dedi:

$$r = \sqrt{x^2 + y^2}, \qquad \varphi = \tan^{-1}\frac{y}{x}$$

$r$ vektörün genliği, $\varphi$ gerçel eksenle yaptığı açıdır.

### 8.3 Euler açılımı

$$e^{j\varphi} = \cos\varphi + j\sin\varphi$$

Üstte $j$ bulunması fonksiyonun karmaşık üstel olduğunu gösterir. Gerçel kısmı $\cos\varphi$, sanal kısmı $\sin\varphi$'dir.

> **Hocanın vurgusu:** Euler açılımı dönem sonuna kadar belki onlarca kez kullanılacak; bu yüzden çok net anlaşılmalı. Fourier dönüşümü alınırken sinyal bu yapıya benzer bir üstelle çarpılır; Laplace dönüşümünde ve Gauss formüllerinde de üstel fonksiyonlar vardır.

## 9. Sinyal Enerjisi ve Gücü

Sinyaller sürekli/ayrık diye ayrıldığı gibi enerji sinyali ve güç sinyali diye de ayrılır. Önce bir sinyalin enerjisinin nasıl hesaplandığı tanımlanır. Çıkış noktası bir dirençten geçen akımdır (ekrandan, 01:50:00). Dirençte harcanan güç $i^2R$'dir; enerji için bunun zamana göre integrali alınır:

$$E_R = \lim_{T\to\infty}\int_{-T}^{T} i^2(t)\,R\,dt \quad \text{(joule)}$$

Hesabı basitleştirmek ve sinyal işlemeye uygun hale getirmek için $R = 1\,\Omega$ alınır:

$$E_i = \lim_{T\to\infty}\int_{-T}^{T} i^2(t)\,dt$$

Karmaşık olabilecek bir $x(t)$ sinyali için sinyal enerjisi:

$$E_x = \lim_{T\to\infty}\int_{-T}^{T} |x(t)|^2\,dt$$

Slaytta belirtildiği gibi, çoğu uygulamada bu gerçek bir enerji değildir; sinyallerin çoğu 1 ohm'luk bir dirence uygulanmaz.

Enerjinin zamana göre ortalaması sinyalin **gücüdür**. Zaman aralığı $-T$'den $T$'ye, yani toplam $2T$ olduğu için:

$$P_x = \lim_{T\to\infty}\frac{1}{2T}\int_{-T}^{T} |x(t)|^2\,dt$$

Sınıflandırma:

- Gücü sıfır çıkan sinyal güç sinyali değil, **enerji sinyalidir**.
- Enerjisi sonsuz çıkan sinyal **güç sinyalidir**.

> **Ek bilgi (derste anlatılmadı):** Daha kesin tanımla, enerji sinyalinin enerjisi sonlu ve sıfırdan büyüktür ($0 < E_x < \infty$, bu durumda $P_x = 0$). Güç sinyalinin gücü sonlu ve sıfırdan büyüktür ($0 < P_x < \infty$, bu durumda $E_x = \infty$). Bazı sinyaller (örneğin sürekli büyüyen bir üstel) ikisine de girmez.

## 10. Sinüzoidal, Karmaşık Üstel ve Üstel Sinyaller

### 10.1 Sinüzoidal sinyaller

Sinüzoidal sinyal kosinüs ya da sinüs biçimindedir:

$$x(t) = A\cos(\omega t + \theta)$$

En önemli terimler genlik ($A$), faz açısı ($\theta$) ve frekanstır. $\omega = 2\pi f$ açısal frekanstır ve birimi rad/s'dir; $f$ ise (normal) frekanstır ve birimi Hz'dir. İki terim karıştırılmamalıdır.

$\cos\omega t$'nin tepesi $t = 0$'dadır. $\cos(\omega t - \theta)$'da eksi işaret olduğu için sinyal sağa kayar; iki tepe arasındaki mesafe $\theta$'ya karşılık gelen kaymadır.

### 10.2 Ayrık zamanlı sinüzoid

Slayttaki genel ifade (ekrandan, 01:55:00):

$$x[n] = A\cos(\omega n + \varphi)$$

Burada $A$ genlik, $\omega$ frekans, $\varphi$ fazdır. Slaytta, $n$ yalnız tam sayı değer aldığı için bu fonksiyonun yalnız $2\pi/\omega$ rasyonel bir sayıysa periyodik olduğu belirtiliyor; altında bir ayrık kosinüs örneği (0'da 1 değerli) çizilmiş.

Hoca örnek olarak $x[n] = 10\cos(2n)$'i nasıl çizeceğimizi sordu. Ayrık zamanlı işarette $n$ yalnız tam sayı değer alır; değerler sırayla hesaplanır:

| $n$ | $10\cos(2n)$ |
|---|---|
| $-2$ | $10\cos(-4) \approx -6{,}54$ |
| $-1$ | $10\cos(-2) \approx -4{,}16$ |
| $0$ | $10\cos 0 = 10$ |
| $1$ | $10\cos 2 \approx -4{,}16$ |
| $2$ | $10\cos 4 \approx -6{,}54$ |
| $3$ | $10\cos 6 \approx 9{,}60$ |

Hoca derste hesap makinesi olmadığı için değerleri tam işaretleyemedi ve açıların radyan olduğunu hatırlattı; tablodaki sayısal değerler sonradan python ile hesaplandı (ara adım eklendi). Bu noktalar çizildiğinde kosinüsün ayrık zamandaki biçimi görülür.

> **Hocanın vurgusu:** Ayrık zamanlı bir sinüs sinyalini çizebilmek çok önemli.

> **Ek bilgi (derste anlatılmadı):** Slayttaki koşula göre $10\cos(2n)$ için $2\pi/\omega = \pi$ rasyonel olmadığından bu dizi periyodik değildir; noktalar bir kosinüs zarfı üzerinde durur ama aynı değerler hiçbir tam sayı adımında tam olarak tekrar etmez.

### 10.3 Karmaşık üstel sinyal

Euler açılımında $\varphi$ yerine $\omega t + \theta$ konursa:

$$e^{j(\omega t + \theta)} = \cos(\omega t + \theta) + j\sin(\omega t + \theta)$$

Bir fonksiyon iki bilinen fonksiyonun karmaşık toplamı olur. Buna **karmaşık sinüzoid** ya da **karmaşık üstel işaret** denir. Gerçel kısmı kosinüs terimi, sanal kısmı sinüs terimidir.

### 10.4 Üstel sinyaller

$e^{\sigma t}$ biçimindeki sinyallerde:

- $\sigma < 0$ ise sinyal üstel olarak azalır ($e^{-t} = 1/e^{t}$).
- $\sigma > 0$ ise üstel olarak artar.

Üstel bir sinyal bir sinüzoidle çarpılırsa giderek büyüyen ya da sönen bir salınım elde edilir:

$$x(t) = e^{\sigma t}\cos(\omega t + \theta)$$

Kosinüs sürekli aynı seviyede salınır; değişimi yaratan, önündeki üstel çarpandır ve $\sigma$'nın işareti her şeyi belirler.

## 11. Python ve MATLAB Uygulamaları

Son aradan sonra hoca uygulamaya geçti. İlk derste söylendiği gibi paket programlar kullanılabilir; Python'da da yazılabilir. Bu yüzden hem Python hem MATLAB örneği gösterdi.

### 11.1 Python ile ayrık sinyal çizimi

Gerekli kütüphaneler NumPy (sinüs, $\pi$ gibi matematiksel işlemler) ve Matplotlib'dir (çizim). Hoca PyCharm kullandığını, istenen IDE'nin kullanılabileceğini söyledi. Ekrandaki kod (ekrandan, 02:10:00):

```python
import numpy as np
import matplotlib.pyplot as plt

t=np.linspace(-0.02,0.05,30)
plt.stem(t, 325*np.sin(2*np.pi*40*t));

plt.xlabel('t');
plt.ylabel('Amplitude');
plt.title("Disc. Signal plotting using Python, Numpy and Matplotlib");
plt.xlim([-0.02,0.05]);
plt.show()
```

- `np.linspace(-0.02, 0.05, 30)`: $-0{,}02$ ile $0{,}05$ arasını, uçlar dahil 30 örneğe böler (uçların arasında 28 örnek daha üretir).
- Asıl çizimi iki satır yapar. Çizilen sinyal genliği 325, frekansı 40 Hz olan $325\sin(2\pi \cdot 40\,t)$'dir.
- `stem` ayrık zaman çizimi, `plot` sürekli görünümlü çizim yapar.
- Diğer satırlar eksen adı, başlık ve $x$ sınırları içindir; `show` çizimi gösterir.

Çıktıda tepe değerinin 300'ün üzerinde (325) olduğu ve eksenin $-0{,}02$'den $0{,}05$'e uzandığı görüldü. Örnek sayısı 100'e çıkarılınca örnekler sıklaştı. `stem` yerine `plot` yazılınca sinyal sürekliymiş gibi çizildi.

**Soru:** Bilgisayar sisteminde sürekli bir sinyal olur mu? **Cevap:** Olmaz; bilgisayarda tutulan her şey ayrıktır. Ama örnek sayısı çok yüksek tutulursa çok küçük aralıklarla sürekliye yaklaşılır ve neredeyse saf bir sinüs elde edilir.

### 11.2 Karmaşık sinyalin gerçel ve sanal kısmı

Ekrandaki kod (ekrandan, 02:15:00):

```python
t=np.linspace(-0.02,0.05,100);
plt.subplot(2,1,1);
plt.stem(t, np.exp(2j*np.pi*50*t).real);
plt.xlabel('t');
plt.ylabel('Real X(t)');
plt.title(r'Real part of $x(t)=e^{j 100 \pi t}$');
plt.xlim([-0.02,0.05]);
plt.subplot(2,1,2);
plt.stem(t, np.exp(2j*np.pi*50*t).imag);
plt.xlabel('t');
plt.ylabel('Imag X(t)');
plt.title(r'Imaginary part of $x(t)=e^{j 100 \pi t}$');
plt.xlim([-0.02,0.05]);
plt.subplots_adjust(left=0.1,
                    bottom=0.1,
                    right=0.9,
                    top=1.2,
                    wspace=0.4,
                    hspace=0.4)
plt.show()
```

`subplot` bir figürü alt grafiklere böler; bir sayfanın üstüne bir çizim, altına başka bir çizim yapmak gibidir. Çizilen sinyal $x(t) = e^{j2\pi \cdot 50\,t} = e^{j100\pi t}$'dir.

Hoca beklentiyi önce sordu: Euler açılımına göre gerçel kısım kosinüs, sanal kısım (`.imag`) sinüs olmalı. Çıktıda gerçel kısım $t = 0$'da 1 değerini aldı (kosinüs gibi), sanal kısım sinüs gibi davrandı. İki grafiğin alt alta çizilmesi karşılaştırmayı kolaylaştırdı.

Çıkarımlar: Matplotlib ile tek pencerede birden çok çizim yapılabilir; `stem` ile ayrık, `plot` ile sürekli görünümlü çizim yapılır. Hoca MATLAB ya da Python'dan birini seçip birkaç uygulama yapmayı önerdi.

### 11.3 MATLAB: örnekleme ve kuantalama

Hoca, önceki hafta anlatılan sürekli sinyalin ayrık hale getirilmesini gösteren bir MATLAB kodu paylaşacağını söyledi (ekrandan, 02:20:00):

- $x(t) = 10\sin t$, $0$ ile $2\pi$ arasında çok küçük adımlarla tanımlanır. Gerçekte sürekli değildir, ama çok sık örneklendiği için pürüzsüz bir sinüs gibi görünür; `plot` ile çizilir.
- Belirli anlarda örneklenerek zamanda ayrık hale getirilir: her 4000 örnekte bir örnek alınır (`xSampled`). Karede örneklenmiş değerler $0$-$6$ aralığında, $+4$ ile $-10$ arasında görülüyor.
- Kuantalama (nicemleme): genliği 10 olan sinüs $-10$ ile $10$ arasında değer alır. 4 seviyeli bir kuantalayıcı için adım $\Delta = 20/4$'tür. Karedeki `xQuantized` grafiğinde değerler yalnız $\pm 2{,}5$ ve $\pm 7{,}5$ seviyelerindedir.

> **Ders sonrası not:** Hoca adımı "20 bölü 4, yani 7,5" diye söyledi; doğrusu $\Delta = 20/4 = 5$'tir. Ekrandaki dört seviye ($-7{,}5$, $-2{,}5$, $2{,}5$, $7{,}5$) aralarında 5'er birim olan seviyelerdir; 7,5 adım değil, en dıştaki seviyedir.

### 11.4 MATLAB arayüzü ve sönümlü sinüs

MATLAB ekranında kod genellikle ortadaki editörde yazılır; sağda çalışma alanı (workspace) değişkenlerin durumunu gösterir. Komut penceresi (Command Window) hesap makinesi gibi kullanılabilir: `a = 2`, `b = 3`, `a*b` yazılınca 6 bulunur.

Çalıştırılan kodda `subplot(3,1,...)` ile üç grafik alt alta çizildi (ekrandan, 02:25:00):

- Kırmızı: üstel azalan sinyal ("Exponential signal"), 1'den başlayıp sıfıra iner.
- Mavi: sinüs sinyali ("Sinusoidal signal").
- Yeşil: ikisinin eleman eleman çarpımı; sönümlü sinüs.

Çizim komutlarında tırnak içindeki karakter rengi belirler (kırmızı, mavi, yeşil). Üstel azalan bir sinyal ile sürekli bir sinüs eleman eleman çarpılınca giderek sönen bir sinüs elde edilir.

### 11.5 MATLAB ile ses üretimi

MATLAB'da sinyal oluşturup çizmenin yanı sıra ses de üretilebilir. Hoca önce `clear all` ile çalışma alanındaki eski değişkenleri sildi. Sonra 0'dan 2 saniyeye kadar bir zaman vektörü ve $s = 10\sin(2\pi \cdot 2000\,t)$ (2 kHz) sinyali tanımladı. Çok fazla örnek olduğu için çizimde yakınlaştırma yapmadan sinüs görülmez.

Sesi çalmak için `sound(s, fs)` kullanılır; ikinci argüman örnekleme frekansıdır (saniyedeki örnek sayısı). Hoca örnekleme frekansı olarak 10.000 girdi.

> **Ders sonrası not:** Hoca zaman adımını "0.001" diye söyledi ama saniyede 10.000 örnek ve 2 saniyede yaklaşık 20.000 örnek olduğunu belirtti. 0,001 adım saniyede 1000 örnek verir; saniyede 10.000 örnek için adımın büyük olasılıkla 0,0001 olması gerekir. Ayrıca 2 kHz'lik sinüsün doğru temsil edilmesi için örnekleme frekansı 4 kHz'den büyük olmalıdır.
<!-- BELİRSİZ: Bu adımda yazılan kodun karesi yok; zaman adımının gerçekte ne yazıldığı doğrulanamadı. -->

Frekans 400 Hz'e düşürülünce ses daha pes duyuldu. Farklı sinüsler birleştirilerek (örneğin ikinci bir sinüs 15 ile çarpılıp eklenerek) iki sinüsün toplamı da dinlenebilir.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:17:02): $W \times H$ boyutlu, her pikseli 8 bitle tutulan gri tonlu bir görüntüyü saklamak için kaç bit gerekir? Tahtadaki görüntü $6 \times 4$'lüktür.

> **Çözüm:** Bit sayısı $= W \times H \times b$. $6 \times 4$'lük görüntü için $6 \cdot 4 \cdot 8 = 192$ bit.

**Soru 2** (derste sözlü, 00:33:39): Sinüzoid ne demektir?

> **Çözüm:** Sinüs ve kosinüs fonksiyonlarının ortak adıdır; kosinüs sinüsün ötelenmiş halidir.

**Soru 3** (ekrandan, 01:00:00): $f(t) = \sin(2\pi t)/t$ ($t \ge 1$), $f(t) = 0$ ($t < 1$) sinyalinin özelliklerini yazın (analog/dijital, sürekli/ayrık, periyodik/aperiyodik, nedensel/değil, çift/tek, deterministik/rastgele).

> **Çözüm:** Sürekli zaman, analog, aperiyodik (yalnız $t \ge 1$'de tanımlı salınım, sonsuza uzanan tekrar yok), sonsuz uzunlukta, nedensel (sağ yanlı), ne çift ne tek (simetri yok), deterministik.

**Soru 4** (derste sözlü, 01:04:09): Bu sinyalin çiziminde sinüs neden giderek azalıyor?

> **Çözüm:** Paydada $t$ vardır. Sinüs $[-1, 1]$ aralığında kalırken $t$ büyüdükçe $\sin(2\pi t)/t$ küçülür.

**Soru 5** (derste sözlü, 01:22:36): Bir sinyali iyi elde edebilmek için örnekleme frekansı en az ne olmalıdır?

> **Çözüm:** Sinyaldeki en yüksek frekansın en az iki katı.

**Soru 6** (derste sözlü, 01:30:36): Alt örnekleme ($x[2n]$) günlük hayatta nerede kullanılabilir?

> **Çözüm:** Büyük bir görüntünün (ya da verinin) boyutunu küçültmek için: örneğin $4 \times 4$'lük görüntüde her iki eksende ikişer atlanarak $2 \times 2$'lik görüntü elde edilir.

**Soru 7** (derste sözlü, 01:34:31): Üst örnekleme ($x[n/2]$) ve interpolasyon nerede kullanılabilir?

> **Çözüm:** Görüntüye yakınlaştırmada: küçük görüntünün pikselleri arasına komşu piksellerin ortalaması ($(A+B)/2$ gibi) yazılarak görüntü büyütülür.

**Soru 8** (derste sözlü, 01:40:18): Verilen bir $x(t)$ için zamanda ölçekleme ve ötelemenin birlikte bulunduğu bir ifadeyi çizin.
<!-- BELİRSİZ: İfadenin tam biçimi karede görülemedi; anlatıma göre büyük olasılıkla x(2t-2) idi. -->

> **Çözüm:** Önce 2 ile sıkıştırıp sonra öteleme yapılabilir ya da önce parantez içindeki toplam öteleme miktarı (örnekte 2 birim) kadar sağa kaydırılıp sonra 2 ile sıkıştırılabilir. Önce $t$'yi 1 öteleyip sonra 2 ile sıkıştırmak hatalıdır.

**Soru 9** (derste sözlü, 01:46:48): $z = x + jy$ karmaşık sayısının genliği $r$ ve açısı $\varphi$ nasıl bulunur?

> **Çözüm:** Pisagor teoremiyle $r = \sqrt{x^2 + y^2}$; açı $\varphi = \tan^{-1}(y/x)$.

**Soru 10** (derste sözlü, 01:54:40): $x[n] = 10\cos(2n)$ sinyali nasıl çizilir?

> **Çözüm:** $n$ yalnız tam sayı değer alır. $x[0] = 10$, $x[\pm 1] = 10\cos 2 \approx -4{,}16$, $x[\pm 2] = 10\cos 4 \approx -6{,}54$, $x[3] = 10\cos 6 \approx 9{,}60$ (açılar radyan). Bu noktalar `stem` biçiminde işaretlenir; sayısal değerler derste hesaplanmadı, python ile bulundu.

**Soru 11** (derste sözlü, 02:16:02): $x(t) = e^{j2\pi \cdot 50\,t}$'nin gerçel ve sanal kısımları çizildiğinde ne görülmesi beklenir?

> **Çözüm:** Euler açılımına göre gerçel kısım $\cos(100\pi t)$ ($t = 0$'da 1), sanal kısım $\sin(100\pi t)$ ($t = 0$'da 0). Python çıktısı bunu doğruladı.

## Dersin Toparlaması

Bu derste önce görüntünün iki boyutlu bir sinyal olarak matrisle gösterimi ve depolama boyutu ($W \times H \times b$) ele alındı. Ardından sinyal ve sistem tanımları örneklerle (yay-kütle, tank, hücresel haberleşme) tekrar edildi ve frekans düzleminin neden kullanıldığı piyano akoru, araba dinamiği ve hız sabitleyici örnekleriyle açıklandı. Sinyaller sürekli/ayrık, analog/dijital, periyodik/aperiyodik, nedensel/ters nedensel/nedensel olmayan, çift/tek ve deterministik/rastgele diye sınıflandırıldı. Bir örnek sinyalin bütün özellikleri bulunup MATLAB ile çizildi.

İkinci bölümde sistem türleri ve örnekleme ($x[n] = x(nT)$) ile genlik ölçekleme, zamanda ölçekleme, alt ve üst örnekleme, tersleme ve öteleme dönüşümleri işlendi. Ölçekleme ile ötelemenin birlikte yapılmasındaki sık hata vurgulandı. Periyodik sinyaller, karmaşık sayılar ve dönem boyunca sürekli kullanılacak Euler açılımı, sinyal enerjisi ve gücü, sinüzoidal, karmaşık üstel ve üstel sinyaller anlatıldı. Son bölümde Python ve MATLAB ile ayrık ve sürekli görünümlü çizim, karmaşık üstelin gerçel ve sanal kısımları, örnekleme-kuantalama ve MATLAB ile ses üretimi gösterildi. Hoca, Euler açılımının ilerideki Fourier ve Laplace dönüşümlerinin temelinde olduğunu söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
