# Ders 4 Çalışma Özeti

## Genel Konular

- Sistem kavramı ve gösterim
  - Sistem, giriş sinyallerini çıkış sinyallerine dönüştüren yapıdır; giriş sinyallerini çıkış sinyallerine eşleyen bir fonksiyon olarak da görülebilir.
  - Giriş/çıkış sayısına göre SISO, MISO, SIMO ve MIMO sistemler vardır; derste tek girişli, tek çıkışlı (SISO) sistemler üzerinde durulur.
  - Gösterim: $y=Sx$ ya da $y=S(x)$. $Sx$ yazımı genel olarak çarpma anlamına gelmez (ekrandan, 00:10:00).
  - Blok diyagramlarında kutular sistemleri, oklar sinyalleri gösterir; oklar kablo değildir.
- Temel sistem örnekleri
  - Ölçekleme sistemi: $y(t)=ax(t)$. $|a|>1$ ise yükselteç (amplifier), $|a|<1$ ise zayıflatıcı (attenuator), $a<0$ ise tersleyen sistem; $a$ kazanç ya da ölçek çarpanıdır. Blok diyagramında kare, üçgen ya da daire ile gösterilir (ekrandan, 00:15:00).
  - Türev alıcı $y(t)=\frac{d}{dt}x(t)$ ve integratör $y(t)=\int_a^t x(\tau)\,d\tau$ ($a$ genelde $-\infty$ ya da $0$).
  - Zamanda öteleme sistemi: $y(t)=x(t-T)$; giriş $T$ kadar sağa ötelenir (butona basıldıktan 5 saniye sonra yanan LED örneği).
  - Konvolüsyon sistemi: $y(t)=\int x(t-\tau)h(\tau)\,d\tau$, $h$ verilen bir fonksiyon (ekrandan, 00:20:00).
  - Çok girişli sistemler: toplayıcı $y=x_1+x_2$, fark alıcı $y=x_1-x_2$, çarpıcı $y=x_1x_2$ (ekrandan, 00:25:00).
  - Ayrık zaman örneği: ay sonundaki banka hesabı; çıkış, önceki ayın faizli bakiyesi ile o ayki net para girişinin toplamıdır.
- Sistemlerin bağlanması
  - Seri (kaskat): $w=F(x)$, $y=G(w)=G(F(x))=GFx$; blok diyagramı ile cebirsel yazımın sırası terstir (ekrandan, 00:30:00).
  - Paralel: $y=Fx+Gx$.
  - Geri besleme: $e=x-G(y)$, $y=F(x-Gy)$ (ekrandan, 00:35:00).
  - Örnek: integratör ve $a$ kazançlı geri besleme ile $y(t)=\int (x-ay)\,d\tau$, türev alınınca $\dot y=x-ay$.
- Doğrusallık
  - Ölçeklenebilirlik (homojenlik) ve toplanabilirlik (süperpozisyon) birlikte sağlanmalıdır: $ax_1+bx_2 \to ay_1+by_2$ (ekrandan, 00:40:00).
  - Doğrusal örnekler: ölçekleme, türev, integral, zamanda öteleme, konvolüsyon, modülasyon. Doğrusal olmayanlar: karşılaştırıcı, kuantalayıcı.
  - Modülatör $y(t)=x(t)\cos(2\pi ft)$ doğrusaldır; kare alıcı $y(t)=x^2(t)$ doğrusal değildir (ekrandan, 00:45:00).
  - Modülasyonun amacı: bilgiyi yüksek frekansa taşımak; $\lambda=c/f$ olduğundan frekans artınca dalga boyu ve gereken anten boyu kısalır, sinyaller birbirine karışmaz.
- Doğrusallık testi örnekleri
  - $y(t)=t\,x(t)$: $y_3=t(ax_1+bx_2)=ay_1+by_2$, doğrusaldır.
  - $y(t)=x^2(t)$: $y_3=a^2y_1+b^2y_2+2abx_1x_2 \ne ay_1+by_2$, doğrusal değildir (ekrandan, 00:50:00).
- Hafıza ve nedensellik
  - Hafızasız sistem: çıkış yalnız o anki girişe bağlıdır (ör. $5x(t)$, ideal yükselteç, ideal dişli). Hafızalı: geçmiş ya da gelecek girişlere de bağlıdır (kondansatör, bobin, yay) (ekrandan, 00:55:00).
  - Nedensel sistem: çıkış yalnız geçmiş ve o anki girişlere bağlıdır; gerçek fiziksel devreler ve mekanik sistemler nedenseldir.
  - Gelecek değer ($x(t+2)$ gibi) içeren sistem nedensel değildir; zamanın kendisinin bir fonksiyonu (ör. $\cos t$) nedenselliği bozmaz.
- Zamanla değişmezlik
  - $y(t)=Fx(t)$ ise her $\tau$ için $y(t-\tau)=Fx(t-\tau)$ olmalıdır (ekrandan, 01:00:00).
  - Örnek: $y[n]=n\,x[n]$; girişi geciktirince $n\,x[n-n_0]$, çıkışı geciktirince $(n-n_0)x[n-n_0]$ çıkar; zamanla değişen sistemdir.
- Kararlılık (BIBO)
  - $|x(t)|\le M_x<\infty$ olan her giriş için $|y(t)|\le M_y<\infty$ ise sistem sınırlı giriş sınırlı çıkış (BIBO) kararlıdır (ekrandan, 01:05:00).
  - $y(t)=e^{x(t)}$ kararlı; $y(t)=t\,e^{x(t)}$ kararsız (ekrandan, 01:20:00).
  - Hız sabitleme (cruise control) örneği: kazanç $K$ çok büyükse hız hedefin çevresinde salınır, sistem kararsızlaşır.
- Tersinebilirlik
  - $y=Fx$ ise $x=F^{INV}y$ olacak bir ters sistem vardır; $F^{INV}F=I$ (ekrandan, 01:25:00).
  - Örnekler: $y=4x$ için ters sistem $1/4$ ile çarpar; şifreleme/çözme, QR kod, kayıpsız sıkıştırma.
- Sistem özellikleri tablosu (ayrık zaman) (ekrandan, 01:30:00)
  - Derste $y[n]=x[n]+C$ ($C\ne0$) çözüldü: hafızasız, nedensel, BIBO kararlı, zamanla değişmez, doğrusal değil.
- Diferansiyel ve fark denklemleriyle tanımlanan sistemler
  - LCCODE: $a_ny^{(n)}+\dots+a_1y'+a_0y=b_mx^{(m)}+\dots+b_1x'+b_0x$; $n$ sistemin derecesi, $a_i,b_i$ katsayılar; başlangıç koşulları $y^{(n-1)}(0),\dots,y(0)$ (ekrandan, 01:35:00).
  - Katsayı seçimiyle ölçekleme ($a_0=1,b_0=a$), integratör ($a_1=1,b_0=1$), türev alıcı, geri beslemeli integratör ($a_1=1,a_0=a,b_0=1$) elde edilir.
  - Seri RLC devresi: $LC\,y''+RC\,y'+y=x$ (ikinci derece).
  - Kütle-yay-sönümleyici (süspansiyon): ikinci derece, $a_0,a_1,a_2,b_0,b_1$ sıfırdan farklı (ekrandan, 01:45:00).
  - Ayrık zamanda türevlerin yerini gecikmeler alır, fark denklemleri ortaya çıkar. Örnek: $e[n]=x[n]-ay[n]$, $y[n]=e[n-1]$, yani $y[n]=x[n-1]-ay[n-1]$ (ekrandan, 01:50:00).
- Keyfi sinyallere yanıt ve dürtü yanıtı (5. sunuma giriş)
  - Amaç: sistemi bir kez tanıyıp her girişe çıkışı hesaplayabilmek (ekrandan, 02:00:00).
  - Dürtü yanıtı $h_\tau=H(\delta_\tau)$: $\tau$ anındaki dürtüye $t$ anındaki çıkış, $h(t,\tau)$ (ekrandan, 02:05:00).
  - Örnek: $y(t)=3x(t)+5x(t-2)$ için $h(t)=3\delta(t)+5\delta(t-2)$ (ekrandan, 02:10:00).
  - Dürtü yanıtı her zaman $\tau=0$'daki dürtüye göre tanımlanır; $h(2)=H(\delta(2))$ yazmak yanlıştır.
  - LTI (doğrusal zamanla değişmez) sistemde dürtü $\tau$ kadar kayınca yanıt da $\tau$ kadar kayar; doğrusallık $N$ girişe genişletilir: $\sum a_kx_k \to \sum a_ky_k$.

## Hocanın Özellikle Vurguladığı Kısımlar

- $y=Sx$ çarpma değildir
  - $S$ girişe uygulanan bir işlemdir; $S(x)$ biçiminde okunmalıdır.
- Konvolüsyon dersin en önemli kavramlarından biridir
  - Evrişimli sinir ağları (CNN) aynı işlemi kullanır; derin ağlar seri bağlı konvolüsyon katmanlarıdır.
- Doğrusallığı test etme yöntemi
  - $x_1\to y_1$, $x_2\to y_2$ yazılır, $x_3=ax_1+bx_2$ sisteme verilir, sonuç $ay_1+by_2$ ile karşılaştırılır. Kafadan karar vermek yerine bu yolu izlemek önerildi.
  - $y=ax+b$ biçimindeki "doğrusal denklem" ile doğrusal sistem karıştırılmamalı; sabit terim doğrusallığı bozar.
- Hafıza ve nedensellik ayrı sorulardır
  - Önce hafızalı/hafızasız, sonra nedensel/nedensel değil sorulur.
- Zamanla değişmezlik ve doğrusallık ileride hep varsayılacak
  - Dersin geri kalanı LTI sistemler üzerine kuruludur.
- Dürtü yanıtı sıfırdaki dürtüye göre bulunur
  - Girişe kaydırılmış değil, $t=0$ merkezli dürtü konur.

## Kısa Tekrar Notları

- Sistem: giriş sinyalini çıkış sinyaline eşleyen fonksiyon; $y=S(x)$.
- SISO / MISO / SIMO / MIMO.
- Seri: $y=G(F(x))$; paralel: $y=Fx+Gx$; geri besleme: $y=F(x-Gy)$.
- Doğrusal = ölçeklenebilir + toplanabilir.
- $x(t)\cos(2\pi ft)$ doğrusal, $x^2(t)$ doğrusal değil, $x[n]+C$ doğrusal değil, $t\,x(t)$ doğrusal.
- Hafızasız: yalnız o anki giriş. Nedensel: geçmiş ve o anki giriş.
- Zamanla değişmez: girişteki gecikme çıkışta aynen görülür; $n\,x[n]$ zamanla değişir.
- BIBO: sınırlı giriş, sınırlı çıkış; $e^{x(t)}$ kararlı, $t\,e^{x(t)}$ kararsız.
- Tersinebilir: $F^{INV}F=I$.
- LCCODE ile ölçekleme, türev, integral, RLC devresi ve süspansiyon tanımlanabilir; ayrık zamanda fark denklemleri.
- $y(t)=3x(t)+5x(t-2)\Rightarrow h(t)=3\delta(t)+5\delta(t-2)$.

## Detaylı Açıklamalar

- Sistem kavramı çok geneldir: bir elektrik devresi, radyo, gömülü sistem ya da bir aracın fren sistemi aynı biçimde modellenebilir. Fren sisteminde pompalar, ABS gibi pek çok alt parça vardır, ama analizde hepsi tek bir kutu olarak ele alınır; böylece alt sistemlerle uğraşmadan giriş-çıkış ilişkisine odaklanılır. Derste tek girişli tek çıkışlı sistemler incelenir; televizyon (tek giriş, görüntü ve ses çıkışı) gibi çok çıkışlı ya da çok giriş-çok çıkışlı sistemlerin de var olduğu akılda tutulmalıdır.

- Temel sistemlerden ölçekleme sistemi bir sesi yükseltmek ya da kısmak için kullanılabilir. Türev ve integral bloklarının tek başına kullanıldığı bir sistem nadirdir, ama doğadaki olaylar türev ve integralle ifade edildiğinden gerçek sistemler bu blokları içerir. Toplayıcı sisteme örnek olarak stüdyo kaydı verildi: her enstrüman ayrı kanalda kaydedilir, sonra sesler toplanarak şarkı oluşturulur. Fark alıcı, istenen değer ile ölçülen değer arasındaki hatayı bulmakta kullanılır (istenen hız ile anlık hız). Çarpıcı sistem, önceki derste Doppler radar sinyalini elde ederken kullanılmıştı.

- Seri bağlantıya günlük örnek fotoğraf düzenlemedir: önce parlaklık, sonra kontrast artırılır, en sonda bir filtre uygulanır; her işlem bir sistemdir ve birinin çıkışı diğerinin girişidir. Geri besleme sisteminin amacı, çıkışı ölçüp girişe geri vererek hatayı azaltmaktır; kontrol sistemlerinde sık kullanılır. Toplama düğümündeki eksi işaretine dikkat edilmelidir: hata $e=x-G(y)$ olur.

- Doğrusallık testi her zaman aynı adımlarla yapılır. $y(t)=t\,x(t)$ için $x_3=ax_1+bx_2$ verildiğinde $y_3=t\,a\,x_1+t\,b\,x_2=ay_1+by_2$ çıkar; sistem doğrusaldır. $y(t)=x^2(t)$ için açılımda $a^2$, $b^2$ katsayıları ve fazladan $2abx_1x_2$ terimi çıkar; sistem doğrusal değildir. $y[n]=x[n]+C$ için $y_3=ax_1+bx_2+C$ olurken $ay_1+by_2=ax_1+bx_2+(a+b)C$ olur; sabit terim yüzünden doğrusal değildir.

- Nedensellikte "geçmiş **veya** o anki" ifadesi önemlidir: yalnız o anki değere bağlı bir sistem ($6x(t)$ gibi) de nedenseldir. İçinde $\cos t$ gibi bir zaman fonksiyonu olan sistemde $\cos t$ her an hesaplanabildiği için saklanması gerekmez; belirleyici olan girişin hangi anlardaki değerlerinin kullanıldığıdır.

- Zamanla değişmezlik sezgisi: kapalı bir tablet bugün 20 saniyede açılıyorsa iki gün sonra da 20 saniyede açılmalıdır; girişi 5 saniye geç verirseniz çıkış da 5 saniye geç gelmelidir.

- Hız sabitleme örneğinde hedef 100 km/sa, anlık hız 40 km/sa ise hata 60'tır; bu hata $K$ kazancıyla çarpılıp gaz komutu olur. $K=1$ gibi makul bir kazançta hız hedefe giderek yaklaşır. $K=10^6$ gibi çok büyük bir kazançta gaz sonuna kadar basılır, hız örneğin 80'den 120'ye fırlar, sonra hata eksi olunca 80'e düşer; hız hiç sabitlenemez ve sistem kararsız davranır.

- LCCODE, çok farklı sistemleri tek bir genel denklemle tanımlar. Seri RLC devresinde Kirchhoff gerilim yasasıyla $x=L\,i'+R\,i+y$ yazılır, kondansatör akımı $i=C\,y'$ yerine konunca $LC\,y''+RC\,y'+y=x$ bulunur (python ile kontrol edildi). Süspansiyon örneğinde giriş yolun yer değiştirmesi $x(t)$, çıkış gövdenin yer değiştirmesi $y(t)$'dir; $y'$ hız, $y''$ ivmedir ve kuvvet dengesinden ikinci derece bir denklem çıkar. Bu denklemler doğrudan $y(t)$'yi vermez; ileride Laplace dönüşümü ile çözülecektir. <!-- BELİRSİZ: RLC ve süspansiyon slaytlarının kendisi karelerde görülmedi; RLC denklemi anlatımdan kurulmuştur. -->

- Dürtü yanıtı, keyfi bir girişe çıkışı hesaplamanın anahtarıdır. Genel bir doğrusal sistemde $\tau$ anındaki dürtünün yanıtı $h(t,\tau)$ iki parametrelidir. Sistem zamanla değişmezse kaydırılmış dürtünün yanıtı da aynı miktarda kayar; doğrusal olduğu için ölçeklenmiş ve kaydırılmış dürtülerin yanıtları toplanabilir. Bir sonraki derste bu fikirden konvolüsyon toplamı ve integrali elde edilecektir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
