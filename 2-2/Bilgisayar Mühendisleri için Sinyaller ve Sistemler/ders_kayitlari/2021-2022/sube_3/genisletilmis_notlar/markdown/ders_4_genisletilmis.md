# Ders 4 Genişletilmiş Notu: Sistemler, Sistem Bağlantıları ve Sistem Özellikleri; Dürtü Yanıtına Giriş

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Sistem Kavramı ve Gösterimi
- 2. Temel Sistem Örnekleri
- 3. Sistemlerin Bağlanması
- 4. Doğrusallık
- 5. Hafıza ve Nedensellik
- 6. Zamanla Değişmezlik
- 7. Kararlılık (BIBO)
- 8. Tersinebilirlik
- 9. Sistem Özellikleri Tablosu
- 10. Diferansiyel ve Fark Denklemleriyle Tanımlanan Sistemler
- 11. Keyfi Sinyallere Yanıt ve Dürtü Yanıtı
- Örnek Sorular
- Dersin Toparlaması

## 1. Sistem Kavramı ve Gösterimi

Önceki derslerde ağırlıklı olarak sinyaller konuşuldu; bu derste sistemler daha ayrıntılı incelenir. En genel anlamda sistem, giriş sinyallerini alıp istenen çıkış sinyallerine dönüştüren yapıdır. Olaya fonksiyon gözüyle de bakılabilir: sistem, giriş sinyallerindeki bilgiyi çıkış sinyallerine eşleyen (map eden) bir fonksiyondur. Tanım bilerek genel tutulur, çünkü sistem bir elektrik devresi, bir radyo ya da gömülü bir sistem olabilir.

### 1.1 Giriş ve çıkış sayısına göre sistemler

- **SISO** (single-input, single-output): bir giriş, bir çıkış.
- **MISO** (multiple-input, single-output): birden fazla giriş, bir çıkış.
- **SIMO** (single-input, multiple-output): bir giriş, birden fazla çıkış. Hocanın örneği televizyondur: kumandaya basılır (tek giriş), hem görüntü hem ses alınır.
- **MIMO** (multiple-input, multiple-output): çok giriş, çok çıkış.

Ders, lisans düzeyinde ve olabildiğince sade kalmak için SISO sistemler üzerinden ilerler; ama diğer türlerin de var olduğu akılda tutulmalıdır (ekrandan, 00:10:00).

> **Ders sonrası not:** Altyazıda SISO açılımı "Single Output Systems", tek giriş-çok çıkış türü "miso" diye geçiyor; bunlar büyük olasılıkla Whisper bozmasıdır. Doğrusu SISO = single-input single-output, tek giriş-çok çıkış = SIMO'dur.

### 1.2 Gösterim

Girişi $x$, çıkışı $y$ olan bir $S$ sistemi için

$$y = Sx \quad \text{ya da} \quad y = S(x)$$

yazılır; bu, $S$ sisteminin $x$ girişine etki ederek $y$ çıkışını ürettiği anlamına gelir. $Sx$ yazımı lineer cebirdeki çarpıma benzese de genel olarak çarpma anlamına gelmez (ekrandan, 00:10:00). $S$ fonksiyonunun içine $x$ konmuş gibi okunmalıdır.

### 1.3 Blok diyagramları

Sistemler genellikle blok diyagramlarıyla gösterilir. Gerçekte $S$ çok büyük bir sistem olabilir; örneğin bir aracın fren sisteminde yağ pompası, ABS fren yönetim sistemi gibi pek çok alt parça vardır. Bu karmaşık yapıyı tek bir kutu olarak modellemek işlemleri basitleştirir ve alt sistemlerle uğraşmayı gereksiz kılar.

> **Hocanın vurgusu:** Kutulara giren ve kutulardan çıkan oklar kablo değil, sinyaldir. Kutular sistemleri gösterir.

## 2. Temel Sistem Örnekleri

### 2.1 Ölçekleme sistemi

$$y(t) = a\,x(t)$$

Slayttaki sınıflandırma (ekrandan, 00:15:00):

- $|a|>1$ ise **yükselteç** (amplifier),
- $|a|<1$ ise **zayıflatıcı** (attenuator),
- $a<0$ ise **tersleyen** (inverting) sistem,
- $a$ kazanç (gain) ya da ölçek çarpanı (scale factor) diye adlandırılır.

Blok diyagramında içine $a$ yazılmış bir kare, üçgen ya da daire ile gösterilir; en yaygın sembol, kazanç eklendiğini anlatan üçgendir. Kutunun içinde zamana ya da $x$'e bağlı bir şey olmayıp yalnız $a$ yazıyorsa, bu bir çarpma işlemi olarak anlaşılır. Basit bir kullanım sesin genliğini artırmak ya da azaltmaktır.

### 2.2 Türev alıcı ve integratör

Türev alıcı sistem $y(t)=\frac{d}{dt}x(t)$, blokta $d/dt$ ile gösterilir. İntegratör ise

$$y(t)=\int_a^t x(\tau)\,d\tau$$

biçimindedir; $t$ anına kadar $x$'in altında kalan alanı toplayıp çıkışa verir. Alt sınır $a$ genellikle $-\infty$ ya da $0$ seçilir, çoğunlukla $0$. Bu iki sistem birbirinin tersidir.

Hoca, bu blokların tek başına kullanıldığı bir sistemin pek olmadığını, ama sistemlerin genellikle türev ve integral içerdiğini belirtti: fizikte doğadaki olaylar türev ya da integralle ifade edildiği için, sistemleri ifade ederken de bunlara sıkça başvurulur.

### 2.3 Zamanda öteleme sistemi

$$y(t)=x(t-T)$$

$y(t)=x(t)$ olsaydı giriş anında çıkışa yansırdı. Eksi işareti sinyalin $T$ kadar sağa ötelendiğini gösterir. Örnek: girişinde bir buton, çıkışında bir LED olan bir devrede, butona basıldıktan 5 saniye sonra LED'in yanması isteniyorsa bu bir zamanda öteleme (gecikme) sistemidir.

### 2.4 Konvolüsyon sistemi

$$y(t)=\int x(t-\tau)\,h(\tau)\,d\tau$$

Burada $h$ verilen bir fonksiyondur; slaytta bunun hakkında ileride çok daha fazla şey duyulacağı yazıyor (ekrandan, 00:20:00). Bir fonksiyonun başka bir fonksiyonla etkileşime girmesi ve bu etkileşimlerin toplamının çıkışı oluşturması gibi düşünülebilir.

**Soru:** (Hoca sordu) Konvolüsyon ya da evrişim kelimesini daha önce duydunuz mu? **Cevap:** Bir öğrenci "basitçe çarpıp toplamak" dedi; hoca bunun doğru yöne gittiğini söyledi.

Kelimenin tıptaki karşılığı beyindeki kıvrımlardır. Hoca ayrıca derin öğrenmedeki CNN'i (Convolutional Neural Network, evrişimli sinir ağı) örnek verdi: oradaki konvolüsyon bu dersteki konvolüsyonla birebir ilişkilidir.

> **Hocanın vurgusu:** Konvolüsyon bu derste çok sık kullanılacak ve çok önemli bir kavramdır; şimdilik yalnız bir sistem türü olarak tanıtılıyor.

### 2.5 Çok girişli sistemler

Girişler $x_1(t)$, $x_2(t)$, çıkış $y(t)$ olmak üzere (ekrandan, 00:25:00):

- **Toplayıcı** (summing system): $y(t)=x_1(t)+x_2(t)$; blokta içinde $+$ olan daire.
- **Fark alıcı** (difference system): $y(t)=x_1(t)-x_2(t)$; toplama düğümünde $x_2$ girişinin yanında eksi işareti.
- **Çarpıcı** (multiplier system): $y(t)=x_1(t)\,x_2(t)$; içinde $\times$ olan daire.

**Soru:** (Hoca sordu) Toplayıcı sistem gerçek hayatta nerede kullanılır? **Cevap:** Bir öğrenci hesap makinesi dedi. Hoca kendi örneğini ekledi: dinlenen şarkıların çok büyük kısmında her enstrüman ayrı kanalda kaydedilir, sonra kayıtlar toplanır, en son şarkıcı bu birleşik sesin üzerine okur. Her enstrüman bir giriş, şarkı ise toplam çıkıştır.

Fark alıcı çoğunlukla hata hesabında kullanılır; örneğin istenen hız ile anlık hız arasındaki fark.

**Soru:** (Hoca sordu) Çarpıcı sisteme örnek? **Cevap:** Önceki derste Doppler radar sinyalini elde ederken $x_1$ ve $x_2$ girişleri çarpılmıştı.

### 2.6 Ayrık zamanlı bir sistem örneği: banka hesabı

Ayrık zamanlı sistemler de aynı mantıkla çalışır. Ay sonundaki banka hesabı örneğinde bakiye zamanın her anında değil, her ay sonunda hesaplandığı için sistem ayrıktır. $x[n]$ ay boyunca hesaba net para girişi (yatırılan eksi çekilen), $y[n]$ ay sonundaki bakiye olsun. Bu ayki bakiye, önceki bakiyenin faizle çarpılmış hali ile o ay yatırılan net paranın toplamıdır:

$$y[n]=(1+r)\,y[n-1]+x[n]$$

<!-- BELİRSİZ: Bu denklemin slayttaki tam yazımı karelerde görülmedi; denklem anlatımdan kurulmuştur, faiz oranı simgesi r burada seçilmiştir. -->

## 3. Sistemlerin Bağlanması

Büyük bir sistem alt sistemlerden oluşur ve günümüz sistemlerini tek parça halinde modellemek çoğunlukla mantıklı değildir; çok sayıda sistem arka arkaya getirilip analiz edilir. Hoca bunu dirençlerin ve kondansatörlerin devrede bağlanmasına benzetti.

### 3.1 Seri (kaskat) bağlantı

$x$ önce $F$ sistemine girer, çıkışı $w$ olur; $w$ de $G$'ye uygulanır ve $y$ çıkar (ekrandan, 00:30:00):

$$w=F(x), \qquad y=G(w)=G(F(x))=GFx$$

Slayttaki not: blok diyagramındaki sıra ile cebirsel yazımdaki sıra terstir (diyagramda önce $F$, yazımda $G$ önde).

Günlük örnek: karanlık bir ortamda çekilen fotoğrafı paylaşmadan önce düzenleme programında önce parlaklık artırılır, sonra kontrast artırılır, en sonda bir filtre uygulanır. Her işlem bir sistemdir ve birinin çıkışı diğerinin girişidir. Derin öğrenmede de arka arkaya konvolüsyon uygulanır: birinci konvolüsyonun çıkışı ikinciye, ikincinin çıkışı üçüncüye girer; bu zincir uzun olduğu için "derin" ağ denir.

### 3.2 Paralel bağlantı

Üst koldaki sinyal $F(x)$, alt koldaki $G(x)$'tir; çıkış bunların toplamıdır:

$$y=Fx+Gx$$

Karşınıza seri ve paralel bağlantıların her türlü birleşimi çıkabilir (seri bir yapının arkasına paralel, paralelin arkasına seri vb.). Dirençlerle kurulabilecek çok sayıda kombinasyon gibi, sistemlerle de çok sayıda kombinasyon kurulabilir; hepsi aynı yöntemle, sinyalleri adım adım izleyerek çözülür.

### 3.3 Geri besleme

$$y=F(x-Gy)$$

**Soru:** (Hoca sordu) Geri besleme ne amaçla kullanılır? **Cevap:** Bir öğrenci "hatayı giderek azaltmak için" dedi. Hoca açıkladı: bir şeyi değiştirmek isteriz, ama değiştirdiğimiz şeyin gerçekte hangi değere ulaştığını bilmeyiz; bu yüzden çıkıştan anlık geri bildirim alıp girişe besleriz. Kontrol sistemlerinde hatayı en aza indirmek için kullanılır.

Denklemi kurmak için sinyaller izlenir (ekrandan, 00:35:00):

1. Çıkış $y$, $G$ bloğuna girer; $G$'nin çıkışı $G(y)$ olur.
2. Toplama düğümünde $G(y)$ girişine eksi işareti konmuştur, bu yüzden hata $e=x-G(y)$ olur.
3. $e$, $F$ bloğuna girer ve çıkış $y=F(e)=F(x-Gy)$ olur.

Slayttaki genel notlar: blok diyagramları sistem bağlantılarını sembolik olarak anlatmanın bir yoludur; aynı şey sinyaller arasındaki denklemlerle de yazılabilir ve blok diyagramı ile denklemler arasında gidip gelinebilir.

### 3.4 Örnek: geri beslemeli integratör

İleri yolda bir toplayıcı ve bir integratör, geri besleme yolunda $a$ kazançlı bir ölçekleme sistemi olsun. Geri besleme kolunun çıkışı $a\,y$, toplayıcının çıkışı $x-a\,y$ olur. Bunun integrali çıkıştır:

$$y(t)=\int_{-\infty}^{t}\big(x(\tau)-a\,y(\tau)\big)\,d\tau$$

(alt sınır $0$ ya da $-\infty$ olabilir). İki tarafın türevi alınırsa

$$\dot y(t)=x(t)-a\,y(t)$$

elde edilir. <!-- BELİRSİZ: Bu örneğin slaydı karelerde görülmedi; denklemler anlatımdan kurulmuştur. -->

## 4. Doğrusallık

Doğrusallık bu ders için çok önemlidir: belirli bir haftadan sonra hep doğrusal zamanla değişmez sistemlerle çalışılacak ve bütün hesaplar buna göre yapılacaktır.

### 4.1 Tanım

Slayttaki tanım (ekrandan, 00:40:00): İki ya da daha fazla işaretin toplamından oluşan bir girişe olan yanıtı, giriş işaretini oluşturan bileşenlere verilen yanıtların toplamına eşit olan sistemlere doğrusal sistemler denir. Doğrusal sistemler şu iki özelliğin **ikisini de** sağlamalıdır:

1. **Ölçeklenebilirlik** (homojenlik): $x$'i $a$ ile çarpıp sisteme vermek ile $x$'i sisteme verip çıkışı $a$ ile çarpmak aynı sonucu verir.
2. **Toplanabilirlik** (süperpozisyon): girişleri toplayıp sisteme vermek ile her birini ayrı ayrı verip çıkışları toplamak aynı sonucu verir. Stüdyodaki kanal kayıtları gibi düşünülebilir.

İkisi birlikte:

$$a\,x_1(t)\to a\,y_1(t),\qquad b\,x_2(t)\to b\,y_2(t)\quad\Longrightarrow\quad a\,x_1(t)+b\,x_2(t)\to a\,y_1(t)+b\,y_2(t)$$

Hocanın tahtaya çizdiği örnek: $x(t)\to y(t)$ biliniyorsa, doğrusal bir sistemde $5x(t)$ girişi $5y(t)$ çıkışını verir; girişe ne kadar ölçek uygulanırsa çıkışta da o ölçek görülür.

### 4.2 Doğrusal ve doğrusal olmayan sistem örnekleri

Ölçekleme, türev alma, integral alma, zamanda öteleme, konvolüsyon ve modülasyon doğrusal sistemlerdir. Karşılaştırıcı ve kuantalama devresi doğrusal değildir.

### 4.3 Modülasyon

Modülasyon, bir sinyali yüksek frekanslı bir kosinüsle çarpmaktır. Böylece sinyaldeki bilgi o frekansa taşınır; radyodaki AM (amplitude modulation, genlik modülasyonu) bu mantıkla çalışır, FM (frekans modülasyonu) de aynı kapsamdadır.

**Soru:** (Hoca sordu) Sesi neden yüksek frekansa taşırız? **Cevap:** Hoca $\lambda=c/f$ bağıntısını yazdı: ışık hızı $c$ sabit olduğundan frekans arttıkça dalga boyu kısalır ve sinyal çok daha kısa antenlerle alınabilir. Sesi kendi frekansında göndermeye kalksaydık, birincisi başka seslerle karışırdı; ikincisi, almak için çok uzun antenler gerekirdi. Radyo her yerden ve makul boyda antenlerle dinlenebilmeli, bu yüzden uygun bir frekans bandı seçilir.

> **Ders sonrası not:** Hoca ses frekansında gönderim için "80-100 metrelik anten" gerektiğini söyledi. $\lambda=c/f$ ile 1 kHz'lik bir ses için dalga boyu $3\times10^8/10^3=300$ km, 1 MHz'lik bir AM taşıyıcı için 300 m çıkar (python ile hesaplandı). Yani ses frekansında gereken anten boyu büyük olasılıkla kilometreler mertebesindedir; birkaç yüz metrelik dalga boyları AM yayın bandına karşılık gelir.

Slayttaki iki çarpıcı örneği (ekrandan, 00:45:00):

- **Modülatör olarak çarpıcı:** $y(t)=x(t)\cos(2\pi ft)$ doğrusaldır. $t$ yerine bir değer konduğunda kosinüs sabit bir sayı olur; yani $x$ yalnızca bir katsayıyla çarpılmaktadır.
- **Kare alıcı olarak çarpıcı:** $x$ kendisiyle çarpılır, $y(t)=x^2(t)$ doğrusal değildir.

### 4.4 Doğrusallık testi: $y(t)=t\,x(t)$

Yöntem her zaman aynıdır:

1. Bir kenara $x_1(t)\to y_1(t)=t\,x_1(t)$ ve $x_2(t)\to y_2(t)=t\,x_2(t)$ yazılır.
2. Yeni giriş tanımlanır: $x_3(t)=a\,x_1(t)+b\,x_2(t)$.
3. Sisteme verilir:
$$y_3(t)=t\,x_3(t)=t\big(a\,x_1(t)+b\,x_2(t)\big)=a\,t\,x_1(t)+b\,t\,x_2(t)=a\,y_1(t)+b\,y_2(t)$$
4. Girişteki ölçek ve toplam kombinasyonu çıkışta da aynen görüldüğü için sistem **doğrusaldır**.

<!-- BELİRSİZ: Bu örneğin slaydı karelerde görülmedi; adımlar anlatımdan kurulmuştur. -->

### 4.5 Doğrusallık testi: $y(t)=x^2(t)$

Slayttaki çözüm (ekrandan, 00:50:00):

1. Giriş tanımlandı: $x_3(t)=a\,x_1(t)+b\,x_2(t)$; ayrıca $x_1\to y_1=x_1^2$, $x_2\to y_2=x_2^2$.
2. Giriş fonksiyonda yerine konuldu:
$$\begin{aligned}
y_3(t)&=x_3^2(t)=\big(a\,x_1(t)+b\,x_2(t)\big)^2\\
&=a^2x_1^2(t)+b^2x_2^2(t)+2ab\,x_1(t)x_2(t)\\
&=a^2y_1(t)+b^2y_2(t)+2ab\,x_1(t)x_2(t)
\end{aligned}$$
3. Doğrusal olsaydı $y_3(t)=a\,y_1(t)+b\,y_2(t)=a\,x_1^2(t)+b\,x_2^2(t)$ olması gerekirdi. Sonuçlar uyuşmuyor: birincisi fazladan $2ab\,x_1x_2$ terimi var, ikincisi katsayılar $a,b$ yerine $a^2,b^2$.
4. **Doğrusal bir sistem değildir.**

### 4.6 "$y=ax+b$ doğrusal mı?" sorusu

Hoca bir ara "doğrusal bir denklem söyleyin" diye sordu ve $y=ax+b$ cevabını aldı. Ardından bir öğrenci sohbetten bunun doğrusal bir sistem olup olmadığını sordu. Hoca, bunun matematikte doğrusal denklem diye adlandırıldığını, ama sistem olarak ayrıca sorgulanması gerektiğini söyledi; doğrusallığı $y=ax+b$ ile kıyaslayarak değil, 4.1'deki tanımla sınamak gerektiğini vurguladı. Ders sonunda $y[n]=x[n]+C$ sistemi üzerinden bunun doğrusal olmadığı gösterildi (Bölüm 9).

> **Hocanın vurgusu:** Doğrusallık sınanırken her zaman $a\,x_1+b\,x_2$ girişi verilip çıkışın $a\,y_1+b\,y_2$ olup olmadığına bakılır.

## 5. Hafıza ve Nedensellik

Slayttaki tanımlar (ekrandan, 00:55:00):

- **Hafızasız sistem:** çıkış yalnız o anki girişe bağlıdır. Örnekler: ideal yükselteç; mekanik sistemde ideal dişli, aktarma organı ya da kaldıraç.
- **Hafızalı sistem:** çıkış geçmişteki ya da gelecekteki girişlere de bağlıdır. Örnekler: kondansatör ve bobin gibi enerji depolayan devre elemanları; mekanik sistemlerde yaylar ya da hareketli kütleler.
- **Nedensel sistem:** çıkış yalnız geçmiş ya da o anki girişlere bağlıdır. Gerçek her fiziksel devre ya da mekanik sistem nedenseldir.

Örneğin $y(t)=5x(t)$ hafızasızdır: $t$ anındaki çıkış için girişin yalnız $t$ anındaki değeri kullanılır. Yanına $x(t-5)$ eklenirse sistem hafızalı olur, çünkü artık başka bir andaki değer de gerekir; $x(t+5)$ eklemek de aynı sonucu verir.

Nedensellik felsefesi: doğadaki olayların çoğu bir nedene bağlıdır (bir ağacın çıkması orada önceden bir tohum olduğunu gösterir); yani o anki ve geçmiş değerlerle ilişkilidir.

> **Hocanın vurgusu:** İki ayrı soru sorulur: birincisi sistem hafızalı mı hafızasız mı; ikincisi sistem nedensel mi değil mi.

### 5.1 Hafıza ve nedensellik örnekleri

Derste slayttaki birkaç sistem üzerinden konuşuldu:

- O anki değer dışında başka anlardaki değerleri de kullanan sistem hafızalıdır; muhtemelen bu değerleri tutmak için hafızada yer ayırır. Yalnız o anki değere bağlı olan sistem hafızasızdır.
- Hem o anki, hem geçmiş, hem de gelecek bir değeri kullanan sistem nedensel değildir. Hocanın açıklaması: $t=5$ için $x(5-3)=x(2)$ geçmiş değerdir, sorun yok; ama $x(5+2)=x(7)$ değeri 5. saniyede hesap yapılırken henüz bilinmez.
- $y(t)=6x(t)$ nedenseldir. Bir öğrenci "değildir" dedi; hoca tanımda "geçmiş **veya** o anki" ifadesi olduğunu hatırlattı: yalnız o anki değere bağlı olmak da nedenselliği sağlar.
- Kosinüs içeren bir örnekte $t$, kosinüs fonksiyonunun içinde yer alıyordu. Hoca, $\cos t$'nin her an hesaplanabildiğini, saklanması gerekmediğini, belirleyici olanın çıkışın girişin hangi anlardaki değerlerine bağlı olduğu olduğunu söyledi; giriş yalnız önceki değerlerine bağlı olduğu için sistem nedenseldir.

<!-- BELİRSİZ: Hafıza ve nedensellik örneklerinin slayttaki denklemleri karelerde görülmedi; ilk örneğin x(t-3) ve x(t+2) içerdiği anlatımdan çıkarılmıştır, kosinüslü örneğin tam ifadesi bilinmiyor. -->

## 6. Zamanla Değişmezlik

Slayttaki tanım (ekrandan, 01:00:00): Girişteki bir zaman kayması çıkışta aynı zaman kaymasını üretiyorsa sistem zamanla değişmezdir. Bir $F$ sistemi için

$$y(t)=Fx(t)\quad\Longrightarrow\quad y(t-\tau)=Fx(t-\tau)\qquad \text{her }\tau\text{ için.}$$

Hocanın sezgisel örneği: kapalı bir tabletin açma tuşuna basıldığında 20 saniyede açıldığını düşünün. İki gün sonra yine 20 saniyede açılıyorsa sistem zamanla değişmezdir. Daha genel olarak, bir girişe hemen cevap veren bir sisteme girişi 5 saniye geç verirseniz çıkış da 5 saniye geç gelmelidir.

### 6.1 Örnek: $y[n]=n\,x[n]$

1. $x_1[n]$ uygulanınca $y_1[n]=n\,x_1[n]$ (bunu sabit tutuyoruz).
2. Girişi $n_0$ kadar geciktirip yeni giriş olarak veriyoruz: $x_2[n]=x_1[n-n_0]$. Çıkış: $y_2[n]=n\,x_2[n]=n\,x_1[n-n_0]$.
3. Çıkışı $n_0$ kadar geciktiriyoruz: $y_1[n-n_0]=(n-n_0)\,x_1[n-n_0]$.
4. $n\,x_1[n-n_0]\ne(n-n_0)\,x_1[n-n_0]$; girişi geciktirmekle çıkışı geciktirmek aynı sonucu vermiyor.
5. Sistem **zamanla değişendir**.

Rastgele bir dizi ile yapılan sayısal denemede de bu sistemin doğrusal ama zamanla değişen olduğu doğrulandı (python ile). <!-- BELİRSİZ: Bu örneğin slaydı karelerde görülmedi; adımlar anlatımdan kurulmuştur. -->

## 7. Kararlılık (BIBO)

Kararlılık çoğu mühendislik uygulamasında önemlidir; çalışan bir sistemin kararsızlığa düşmemesi istenir. Kararlılığın pek çok tanımı vardır; derste kullanılan tanım şudur (ekrandan, 01:05:00): sınırlı bir giriş

$$|x(t)|\le M_x<\infty$$

her zaman sınırlı bir çıkış

$$|y(t)|\le M_y<\infty$$

veriyorsa ($M_x$, $M_y$ sonlu pozitif sayılar) sistem **sınırlı giriş sınırlı çıkış (BIBO, bounded input bounded output) kararlıdır**. Çıkışın sonsuz olup olmaması iki şeye bağlıdır: girişe ve sisteme. Sistemin kendisini incelemek için giriş sınırlı varsayılır; sistem bu sınırlı girişi sonsuza götürürse kararsız, sonlu bir değerde tutarsa kararlıdır.

### 7.1 Örnek: $y(t)=e^{x(t)}$ ve $y(t)=t\,e^{x(t)}$

(ekrandan, 01:15:00 ve 01:20:00)

- $y(t)=e^{x(t)}$: $|x(t)|<\infty$ ise üs sonlu bir sayıdır, sonlu bir sayının üsteli de sonludur. Çıkış sınırlı kalır; sistem **BIBO kararlıdır**.
- $y(t)=t\,e^{x(t)}$: $e^{x(t)}$ kısmının sınırlı olduğu garanti edilir, ama $t$ için bir garanti yoktur. $t\to\infty$ giderken çıkış sınırsız büyüyebilir; sistem **kararsızdır**. İki sistem arasındaki tek fark bu $t$ çarpanıdır.

**Soru:** $t+e^{x(t)}$ gibi toplam biçiminde olsaydı da aynı şey söylenir miydi? **Cevap:** Evet; $t$ sonsuza yakın değerler aldığında yine kararlılık bozulur. $t$ yerine 5 ya da 10 gibi sabit bir sayı olsaydı sorun olmazdı.

**Soru:** (Sohbetten) $e^{x(t)}$'in kararlılığı neden kesin? **Cevap:** Tanım gereği $x(t)$'nin sınırlı olduğu önsel bilgi olarak verilir. Sonlu bir değerin üsteli de sonludur; dolayısıyla çıkış sınırlıdır. Fark yaratan, ikinci sistemde zamana bağlı $t$ ifadesinin ortaya çıkmasıdır.

### 7.2 Örnek: hız sabitleme (cruise control)

Araçlardaki hız sabitleme sisteminde sürücü bir hedef hız ayarlar (ör. 100 km/sa). Anlık hız ölçülür (ör. 40 km/sa), ikisi arasındaki hata hesaplanır:

$$e=100-40=60$$

Bu hata bir $K$ kazancıyla çarpılıp gaz komutu olarak yorumlanır. Kararlılığı etkileyen en önemli etken $K$'dir.

- $K=1$ gibi makul bir kazançta 60 birimlik gaz verilir, hız artar (ör. 60'a çıkar), hata küçülür, gaz azalır; hız 70, 80 diye yaklaşarak hedefe oturur.
- $K=10^6$ gibi çok büyük bir kazançta $60\times10^6$ birimlik gaz komutu çıkar; pratikte gaz sonuna kadar basılır. Hız 40'tan bir anda örneğin 80'e, sonra 120'ye çıkar; hata eksi olunca sistem hızı düşürür, 80'e iner, yine hedefin altında kalınca 120'ye çıkar. Hız hiç sabitlenemez; sistem kararsızdır.

Hoca, en eski hız sabitleme sistemlerinin kısmen bu şekilde belirli bir hız aralığında gidip geldiğini, günümüzdekilerin ise hızı çok dar bir bantta takip edebildiğini söyledi. <!-- BELİRSİZ: Hız sabitleme blok diyagramının slayttaki hali karelerde görülmedi. -->

## 8. Tersinebilirlik

Slayttaki tanım (ekrandan, 01:25:00): Giriş sinyali çıkış sinyalinden geri elde edilebiliyorsa sistem tersinebilirdir. $F$ tersinebilir bir sistem ve $y=Fx$ ise

$$x=F^{INV}y=F^{INV}Fx$$

olacak biçimde bir $F^{INV}$ ters sistemi vardır; yani $F^{INV}F=I$ (birim/özdeşlik operatörü). Blok diyagramında $x\to F\to y\to F^{INV}\to x$ zinciri çizilir. Hoca bunu bir matrisin tersiyle çarpımının birim matrisi vermesine benzetti.

**Soru:** (Hoca sordu) Günlük hayatta nerede kullanılır? **Cevap:** Bir öğrenci QR kod dedi: bir bağlantı önce QR koda çevrilir, sonra kod okunup bağlantı geri elde edilir. Hoca şifrelemeyi ekledi: bir askeri haberleşmede ses $F$ şifreleme işleminden geçer, çıkan $Y$ sinyalini başkası yakalasa da yorumlayamaz; $F$'yi ve dolayısıyla tersini (anahtarı) bilen taraf sinyali geri elde eder. Üçüncü örnek kayıpsız sıkıştırmadır: görüntü sıkıştırılıp $Y$'ye dönüştürülür, açma yöntemleriyle $X$ geri elde edilir.

Her sistemin tersi yoktur. Basit bir örnek: $y(t)=4x(t)$ sisteminin tersi $1/4$ ile çarpan sistemdir; çıkış dörde bölününce giriş aynen geri gelir.

> **Ders sonrası not:** Hoca türev ve integral için "sistemde türev alsanız ya da integral alsanız, ters sistemde türev alsanız" dedi; burada büyük olasılıkla türevin tersinin integral, integralin tersinin türev olduğunu kastetti. Türev alıcı sabit terimi kaybettirdiği için tam tersinebilmek ek bir koşul (ör. başlangıç değeri) gerektirir.

## 9. Sistem Özellikleri Tablosu

Slaytta ayrık zamanlı yedi sistemin beş özelliğinin (doğrusal, zamanla değişmez, hafızasız, nedensel, BIBO kararlı) doldurulacağı bir tablo gösterildi (ekrandan, 01:30:00). Hoca tabloyu kendi kendinize çalışmanız için bıraktı ve yalnız ilk satırı derste çözdü.

### 9.1 Derste çözülen satır: $y[n]=x[n]+C$, $C\ne0$

- **Hafızasız mı?** Evet. Çıkış girişin yalnız o anki değerine bağlıdır; yanında $x[n-1]$ gibi bir terim yoktur.
- **Nedensel mi?** Evet. O anki değere bağlıdır.
- **Kararlı mı?** Evet. $C$ sabit olduğundan $x[n]$ sınırlıysa $y[n]$ de sınırlıdır.
- **Zamanla değişmez mi?** Evet. Giriş $n_0$ kadar ötelenince çıkışın da $n_0$ kadar ötelendiği kolayca görülür.
- **Doğrusal mı?** Hayır:
  - $x_1[n]\to y_1[n]=x_1[n]+C$, $x_2[n]\to y_2[n]=x_2[n]+C$.
  - $x_3[n]=a\,x_1[n]+b\,x_2[n]$ verilince $y_3[n]=a\,x_1[n]+b\,x_2[n]+C$.
  - Oysa $a\,y_1[n]+b\,y_2[n]=a\,x_1[n]+b\,x_2[n]+(a+b)\,C$.
  - İkisi uyuşmuyor; sorun $C$ teriminden kaynaklanır. Sistem **doğrusal değildir**.

> **Hocanın vurgusu:** Bu özellikler kafadan söylenebilir, ama gösterilen adım adım yolu izlemek konuyu anlamak için daha yararlıdır.

Tablonun geri kalanı Örnek Sorular bölümünde derste verilmeyen çözümüyle yer alıyor.

## 10. Diferansiyel ve Fark Denklemleriyle Tanımlanan Sistemler

### 10.1 LCCODE

Sürekli zamanlı sistemlerin çoğu doğrusal, sabit katsayılı adi diferansiyel denklemlerle (LCCODE, linear constant coefficient ordinary differential equation) tanımlanır (ekrandan, 01:35:00):

$$a_n y^{(n)}(t)+\dots+a_1 y'(t)+a_0 y(t)=b_m x^{(m)}(t)+\dots+b_1 x'(t)+b_0 x(t)$$

Başlangıç koşulları $y^{(n-1)}(0),\dots,y'(0),y(0)$ verildiğinde, verilen $x(t)$ için $y(t)$ belirlenir.

- $n$ sistemin **derecesidir** (order).
- $b_0,\dots,b_m,a_0,\dots,a_n$ sistemin **katsayılarıdır**.

Doğrusallık her terimin önünde sabit bir katsayı olmasından ve terimlerin ağırlıklı toplanmasından gelir; "sabit katsayılı" ifadesi de buradan gelir. Başlangıç koşulları sıfır alınarak doğrusal bir sistem üzerinden devam edilebilir. Her sistemin (fren, hız sabitleme vb.) katsayıları kendine özgüdür.

Bu denklem çıkışın ve türevlerinin, giriş ve türevleriyle ilişkisini verir; ama doğrudan "$y(t)$ şudur" demez. $y(t)$'yi bulmak için diferansiyel denklem çözmek gerekir; derste bu iş ileride Laplace dönüşümü ile daha kolay yapılacaktır.

### 10.2 Katsayı seçimiyle temel sistemler

Hoca slayttaki denklemin üzerinde katsayıları işaretleyerek gösterdi (ekrandan, 01:40:00):

- **Ölçekleme** $y=a\,x$: $a_0=1$, $b_0=a$, diğer bütün katsayılar 0.
- **İntegratör** $y'=x$: $a_1=1$, $b_0=1$, diğerleri 0.
- **Türev alıcı** $y=x'$: tersi, yani $a_0=1$, $b_1=1$.
- **Geri beslemeli integratör** $y'+a\,y=x$: $a_1=1$, $a_0=a$, $b_0=1$. Bu, Bölüm 3.4'te bulunan $\dot y=x-a\,y$ denklemiyle aynıdır.

### 10.3 Seri RLC devresi

$x(t)$ gerilim kaynağı; gerilim bobin, direnç ve kondansatör üzerinde paylaşılır. Kondansatör gerilimi çıkış $y(t)$'dir. Kirchhoff gerilim yasasıyla:

$$x(t)=v_L+v_R+v_C=L\frac{di}{dt}+R\,i+y(t)$$

Kondansatör akımı $i=C\frac{dv}{dt}=C\,y'(t)$ olduğundan, akım görülen her yere bu yazılırsa

$$LC\,y''(t)+RC\,y'(t)+y(t)=x(t)$$

bulunur (ara adımlar anlatımdan kurulmuştur; sonuç python ile kontrol edildi). Bu ikinci dereceden bir LCCODE'dir: $a_0=1$, $a_1=RC$, $a_2=LC$, $b_0=1$. <!-- BELİRSİZ: RLC devresinin slaytı karelerde görülmedi; hoca y'nin birinci türevinin katsayısını yalnız "A1" diye andı. -->

### 10.4 Mekanik sistem: süspansiyon

Slayttaki şekil (ekrandan, 01:45:00): üstte $m$ kütlesi (araç gövdesi), altta yol; arada $k$ sabitli yay ve $b$ sabitli sönümleyici (amortisör). Giriş $x$ yolun dikey yer değiştirmesi, çıkış $y$ gövdenin yüksekliğidir. Slayta göre aynı model bir depremde binayı da temsil edebilir.

Yol düz ise gövde hareket etmez; yolda çukur varsa $x$ değişir ve gövde de aşağı yukarı hareket eder. İyi bir süspansiyonda $y$ neredeyse hiç değişmez.

**Soru:** (Hoca sordu) $y$ yer değiştirme ise birinci türevi neyi gösterir? **Cevap:** Hızı. İkinci türevi ivmeyi gösterir; $m\,y''$ kuvvettir.

Yay kuvveti ve sönümleme (damping) kuvveti yazılıp kuvvetler eşitlenince yine ikinci dereceden bir LCCODE elde edilir; $a_0,a_1,a_2$ ile $b_0,b_1$ katsayıları sıfırdan farklıdır. Hoca ayrıntıya girmeye gerek olmadığını, denklemin kuvvet dengesinden çıktığını bilmenin yeterli olduğunu söyledi.

> **Ek bilgi (derste anlatılmadı):** Yay kuvveti $-k(y-x)$, sönümleyici kuvveti $-b(y'-x')$ alınırsa $m\,y''+b\,y'+k\,y=b\,x'+k\,x$ elde edilir. Bu yazım hocanın söylediği katsayı yapısıyla ($a_2=m$, $a_1=b$, $a_0=k$, $b_1=b$, $b_0=k$) uyumludur; slayttaki yazım büyük olasılıkla budur.

### 10.5 Ayrık zaman: fark denklemleri

Ayrık zamanlı sistemlerde işler biraz daha kolaydır: diferansiyel denklemler fark denklemlerine dönüşür; türevlerin yerini bir adım ($n-1$) ya da iki adım geciktirilmiş değerler alır. Hoca, ayrık zamanda çalışmanın pek çok açıdan daha kolay ve avantajlı olduğunu, ama sürekli tarafın da mutlaka bilinmesi gerektiğini söyledi.

Örnek (ekrandan, 01:50:00): Girişte bir toplayıcı, ardından "1 adım geciktir" bloğu, çıkıştan girişe $a$ kazançlı bir geri besleme kolu vardır.

1. Geri besleme kolunun çıkışı $a\,y[n]$'dir.
2. Gecikme bloğunun girişi: $e[n]=x[n]-a\,y[n]$.
3. Çıkış, $e$'nin bir adım gecikmiş halidir: $y[n]=e[n-1]$.
4. $n$ yerine $n-1$ yazılırsa:
$$y[n]=x[n-1]-a\,y[n-1]$$

## 11. Keyfi Sinyallere Yanıt ve Dürtü Yanıtı

Molanın ardından beşinci sunuma geçildi. Bu sunumun büyük kısmı konvolüsyonla ilgilidir; ama konvolüsyona doğrudan girmek kafa karıştırabileceği için önce bir altyapı kuruldu.

### 11.1 Soru: keyfi bir girişe yanıt nasıl bulunur?

Slayt (ekrandan, 02:00:00): Şimdiye kadar $\delta[n]$, $\delta(t)$ gibi basit sinyallere yanıtlara bakıldı; ama asıl ilgilenilen daha karmaşık sinyallere verilen yanıttır. Şekilde $x(t)$, $0\le t\le4$ aralığında genliği 1 olan bir dikdörtgen darbedir; $T\{\}$ sisteminden geçince $y(t)$ sıfırdan başlayıp yükselen, yaklaşık $t=4$ civarından sonra azalan, sonra kısa süre sıfırın biraz altına inip sıfıra yaklaşan bir çıkıştır.

| Sinyal | Biçim (şekilden) |
|---|---|
| $x(t)$ | $t\in[0,4]$ için 1, başka yerde 0 |
| $y(t)$ | $t=0$'da 0'dan başlar, yükselir, düzleşir, yaklaşık 4'ten sonra düşer, küçük bir negatif çukurdan sonra 0'a yaklaşır |

Hedef, sistemin bilgisini bir kez çıkarıp, herhangi bir $x(t)$ uygulandığında çıkışı bu bilgiyle hesaplayabilmektir. Bunun için girişi bileşenlerine ayırmak mantıklıdır; ilk karşılaşılan kavram dürtü yanıtıdır (impulse response).

### 11.2 Dürtü yanıtı

Slayt (ekrandan, 02:05:00): Doğrusal bir sistemin dürtü yanıtı $h_\tau(t)$, sistemin $\tau$ anındaki bir dürtüye $t$ anında verdiği çıkıştır:

$$h_\tau=H(\delta_\tau)$$

Slayt bu ifadenin dikkatle yorumlanması gerektiğini belirtiyor. Şekilde iki durum var:

- Giriş $\delta(t)$ (dürtü $0$'da) → çıkış $h(t,0)$: $t=0$'dan başlayan, önce pozitif bir tepe yapan, sonra negatife inip sönen bir dalga.
- Giriş $\delta(t-\tau)$ (dürtü $\tau$'da) → çıkış $h(t,\tau)$: $\tau$ civarından başlayan, farklı biçimde bir dalga.

Dürtü $\delta(t)$, sıfır anında altında kalan alan 1 olacak biçimde çok yüksek genlikli bir işarettir. Girişe tek bir "tık" verildiğinde çıkışın da dürtü olması gerekmez; bu yüzden sistemler genelleştirilir. Yalnız $y(t)=x(t)$ olsaydı dürtünün yanıtı da dürtü olurdu.

İki parametre ($t$ ve $\tau$) başta kafa karıştırabilir. Dürtü $\tau$ kadar sağa kaydırılırsa merkezi $\tau$'ya gelir (dürtünün içinin sıfır olması $t=\tau$ demektir). Sistem zamanla değişmezse, girişi $\tau$ kadar geciktirmek çıkışı da $\tau$ kadar geciktirir. Ama genel bir sistemin zamanla değişmez olup olmadığı bilinmediği için gösterim genel tutulur: $h(t,\tau)$.

Herhangi bir giriş, ölçeklenmiş ve kaydırılmış dürtülerin toplamı olarak yazılabilir. Sistem doğrusalsa, girişi 5 ile çarpmak çıkışı 5 ile, 6 ile çarpmak çıkışı 6 ile çarpar; bileşenleri ayrı ayrı uygulayıp çıkışları toplamak, toplam girişi uygulamakla aynı sonucu verir. Konvolüsyon hesabı bu fikirden doğacaktır.

### 11.3 Örnek: $y(t)=3x(t)+5x(t-2)$ sisteminin dürtü yanıtı

(ekrandan, 02:10:00) Dürtü yanıtı, girişe dürtü uygulandığında elde edilen çıkıştır. $x(t)$ yerine $\delta(t)$ yazılır:

$$h(t)=3\,\delta(t)+5\,\delta(t-2)$$

Slayttaki uyarı: giriş dürtüsü $\tau=0$'da varsayılır, $h=h_0=H(\delta_0)$. Dürtü yanıtını örneğin $t=2$ anında öğrenmek istiyorsak $h(2)=H(\delta(2))$ yazmak **yanlıştır**. Birincisi $\delta(2)$ sıfır gibidir, dolayısıyla $H(0)$ da sıfır olur. İkincisi $h(2)$'nin değeri yalnız $t=2$'deki giriş değerine değil, giriş dalga biçiminin tamamına bağlıdır. Şekilde $\delta(t)$ girişine karşılık $h(t,0)$ eğrisi ve onun $t=2$'deki değeri $h(2,0)$ işaretlenmiştir.

> **Hocanın vurgusu:** Dürtü yanıtı her zaman sıfır merkezli $\delta(t)$ girişine göre bulunur; girişe kaydırılmış dürtü konmaz.

### 11.4 LTI sistemlerin iki avantajı

Bundan sonra hep doğrusal zamanla değişmez (LTI, linear time invariant) sistemler varsayılacaktır.

1. **Zamanla değişmezlik:** $t=0$'daki dürtüye yanıt $h(t)$ ise, dürtü $\tau$ kadar sağa kayınca yanıt da $\tau$ kadar sağa kayar: $h(t,\tau)=h(t-\tau)$. İlişki çok basitleşir.
2. **Doğrusallık:** $a\,x_1+b\,x_2\to a\,y_1+b\,y_2$ (homojenlik ve süperpozisyon) iki girişten $N$ girişe genişletilebilir:
$$\sum_{k=1}^{N}a_k\,x_k \;\to\; \sum_{k=1}^{N}a_k\,y_k$$
Toplamın 1'den 2'ye gittiği durum önceki formülü verir. Hoca buna "artırılmış doğrusallık" dedi ve toplam sembolünün ayrık zamanda kullanıldığını, sürekli zamanda toplamın yerini integralin alacağını söyledi.

> **Ders sonrası not:** Hoca toplamlı formülün "sadece ayrık zamanlı sistemlerde geçerli" olduğunu söyledi. Sonlu sayıda girişin doğrusal birleşimi için bu toplam sürekli zamanlı sistemlerde de geçerlidir; integral, büyük olasılıkla sürekli zamanda girişi sonsuz sayıda kaydırılmış dürtünün sürekli toplamı olarak yazma (konvolüsyon integrali) bağlamında gereklidir.

<!-- BELİRSİZ: 11.4'teki slaytlar karelerde görülmedi; formül anlatımdan kurulmuştur. -->

Hoca son olarak sinyaller ve sistemlerin altyapısının ve felsefesinin ağır olduğunu, ileride görülecek karmaşık formüllerin nereden geldiğini anlamak için bu temelin önemli olduğunu belirtti.

## Örnek Sorular

**Soru 1** (ekrandan, 00:50:00): $y(t)=x^2(t)$ sistemini doğrusallık açısından inceleyiniz.

> **Çözüm (derste verildi):** $x_3=a\,x_1+b\,x_2$ için $y_3=a^2y_1+b^2y_2+2ab\,x_1x_2$; olması gereken $a\,y_1+b\,y_2$ ile uyuşmuyor. Doğrusal değildir (ayrıntı Bölüm 4.5).

**Soru 2** (derste sözlü, 00:46:14): $y(t)=t\,x(t)$ sistemi doğrusal mıdır?

> **Çözüm (derste verildi):** $y_3=t(a\,x_1+b\,x_2)=a\,y_1+b\,y_2$. Doğrusaldır.

**Soru 3** (derste sözlü, 01:02:07): $y[n]=n\,x[n]$ sistemini zamanla değişmezlik açısından inceleyiniz.

> **Çözüm (derste verildi):** Girişi geciktirince $n\,x[n-n_0]$, çıkışı geciktirince $(n-n_0)\,x[n-n_0]$; eşit değil. Zamanla değişendir.

**Soru 4** (ekrandan, 01:20:00): $y(t)=e^{x(t)}$ ve $y(t)=t\,e^{x(t)}$ sistemleri BIBO kararlı mıdır?

> **Çözüm (derste verildi):** Birincisi kararlıdır (sonlu sayının üsteli sonludur). İkincisi kararsızdır ($t\to\infty$ için çıkış sınırsız büyüyebilir).

**Soru 5** (ekrandan, 02:10:00): $y(t)=3x(t)+5x(t-2)$ sisteminin dürtü yanıtını bulunuz.

> **Çözüm (derste verildi):** $x(t)=\delta(t)$ konur: $h(t)=3\,\delta(t)+5\,\delta(t-2)$.

**Soru 6** (ekrandan, 01:30:00): Aşağıdaki ayrık zamanlı sistemler için doğrusal, zamanla değişmez, hafızasız, nedensel ve BIBO kararlı olup olmadıklarını belirleyiniz.

| Sistem | Tanım |
|---|---|
| Sabit kayma (constant offset) | $y[n]=x[n]+C,\ C\ne0$ |
| Zaman kayması (time shift) | $y[n]=x[n-n_d]$ |
| Kare alma (squaring) | $y[n]=x^2[n]$ |
| Biriktirici (accumulator) | $y[n]=\sum_{k=-\infty}^{n}x[k]$ |
| Sıkıştırıcı (compressor) | $y[n]=x[Mn],\ M>1$ |
| Fark alıcı (differentiator) | $y[n]=x[n]-x[n-1]$ |
| Bir fark denklemi | $y[n]=x[n]+y[n-1]$ |

Derste yalnız ilk satır çözüldü: doğrusal değil, zamanla değişmez, hafızasız, nedensel, BIBO kararlı.

> **Çözüm (derste verilmedi):** Aşağıdaki tablo standart tanımlarla ajan tarafından dolduruldu; doğrusallık ve zamanla değişmezlik sütunları rastgele dizilerle python'da sayısal olarak denendi. Fark denkleminde sistemin başlangıçta durgun olduğu ($y[-\infty]=0$) varsayıldı.
>
> | Sistem | Doğrusal | Zamanla değişmez | Hafızasız | Nedensel | BIBO kararlı |
> |---|---|---|---|---|---|
> | $x[n]+C$ | Hayır | Evet | Evet | Evet | Evet |
> | $x[n-n_d]$ | Evet | Evet | Hayır ($n_d\ne0$) | $n_d\ge0$ ise evet | Evet |
> | $x^2[n]$ | Hayır | Evet | Evet | Evet | Evet |
> | $\sum_{k=-\infty}^{n}x[k]$ | Evet | Evet | Hayır | Evet | Hayır |
> | $x[Mn]$ | Evet | Hayır | Hayır | Hayır | Evet |
> | $x[n]-x[n-1]$ | Evet | Evet | Hayır | Evet | Evet |
> | $x[n]+y[n-1]$ | Evet | Evet | Hayır | Evet | Hayır |
>
> Biriktirici ve fark denklemi aslında aynı sistemdir; birim basamak girişi ($|x|\le1$) için çıkış $n+1$ olarak sınırsız büyüdüğünden kararsızdırlar. Sıkıştırıcıda $n>0$ için $x[Mn]$ gelecekteki bir değerdir, bu yüzden nedensel değildir; girişi bir adım kaydırmak çıkışı $M$'ye bağlı farklı biçimde kaydırdığı için zamanla değişendir.

**Soru 7** (derste sözlü, 00:44:00): Ses sinyali neden yüksek frekanslı bir taşıyıcıyla modüle edilerek gönderilir?

> **Çözüm (derste verildi):** $\lambda=c/f$; frekans artınca dalga boyu ve gereken anten boyu kısalır; ayrıca farklı yayınlar farklı frekans bantlarına taşınarak birbirine karışmaz.

## Dersin Toparlaması

Bu derste sistem kavramı genel bir fonksiyon olarak tanımlandı, temel sistemler (ölçekleme, türev, integral, öteleme, konvolüsyon, toplayıcı, fark alıcı, çarpıcı) ve bunların seri, paralel ve geri beslemeli bağlantıları incelendi. Ardından sistem özellikleri sırasıyla ele alındı: doğrusallık (ölçeklenebilirlik ve toplanabilirlik), hafıza, nedensellik, zamanla değişmezlik, BIBO kararlılık ve tersinebilirlik. Her özellik için adım adım bir sınama yöntemi örneklerle gösterildi. Sürekli zamanlı sistemlerin çoğunun LCCODE ile, ayrık zamanlı sistemlerin fark denklemleriyle tanımlandığı; ölçekleme, integratör, RLC devresi ve süspansiyon sistemlerinin aynı genel denklemin özel halleri olduğu görüldü.

Dersin sonunda beşinci sunuma geçilerek keyfi bir girişe yanıtın nasıl bulunacağı sorusu soruldu ve dürtü yanıtı tanıtıldı. LTI sistemlerde kaydırılmış dürtülerin yanıtlarının kaydırılmış $h(t)$ olması ve doğrusallığın çok sayıda girişe genişletilmesi, bir sonraki derste LTI sistemlerin çıkışını konvolüsyonla hesaplamanın temelini oluşturacak.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
