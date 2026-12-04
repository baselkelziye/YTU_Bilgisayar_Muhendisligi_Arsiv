# Ders 4 Çalışma Özeti

## Genel Konular

- Konvolüsyonun tekrarı
  - Doğrusal ve zamanla değişmez (LTI, sürekli zaman) ya da doğrusal ve ötelemeyle değişmez (LSI, ayrık zaman) bir sistemin herhangi bir girişe cevabı, sistemin dürtü yanıtı üzerinden bulunur.
  - Dürtü yanıtı: girişe $\delta(t)$ ya da $\delta[n]$ verildiğinde alınan çıkıştır; $h(t)$ ya da $h[n]$ ile gösterilir.
  - Çıkış: $y(t)=x(t)*h(t)$, $y[n]=x[n]*h[n]$.
  - Konvolüsyon, doğrusallık ve zamanla değişmezlik özelliklerinden türer: girişi ötelenmiş dürtülerin toplamı olarak düşünüp her birinin cevabı toplanır.
  - Özellikler: yer değiştirme (komütatif), birleşme (asosyatif), dağılma, türev ve integral özellikleri.
- Sürekli zamanda grafik konvolüsyon (ekrandan, 00:10:00 ve 00:15:00)
  - $y(t)=\int_{-\infty}^{\infty}x(\tau)h(t-\tau)\,d\tau$.
  - Adımlar: değişkeni $\tau$ yap, kısa olan işareti ters çevir, uç noktaları bul, $t$'yi kaydırarak bölgeleri belirle, her bölgede çarp ve integral al.
  - Örnek: $x(t)=2$ ($0\le t\le 2$), $h(t)=3$ ($0\le t\le 1$). Sonuç: $0$, $6t$, $6$, $-6t+18$, $0$.
- Ayrık zamanda konvolüsyon toplamı
  - $y[n]=\sum_{k=-\infty}^{\infty}x[k]h[n-k]$.
  - Tablo yöntemi: bir işaret ters çevrilip birer birer kaydırılır, örtüşen değerler çarpılıp toplanır.
  - $[1,2,3]*[2,3]=[2,7,12,9]$.
  - $y[n]=x[n]+x[n-1]+x[n-2]$ sisteminde $h[n]=\delta[n]+\delta[n-1]+\delta[n-2]$; $x[n]=0.5\delta[n]+2\delta[n-1]$ için $y[n]=[0.5,\ 2.5,\ 2.5,\ 2]$ ($n=0$'dan başlar) (ekrandan, 00:25:00 ve 00:30:00).
  - Çıkışın aralığı: $x$ ve $h$ aralıklarının uç noktaları toplanarak bulunur (polinom çarpımına benzer).
  - $x[n]=\alpha^n u[n]$, $h[n]=u[n]$, $0<\alpha<1$: $y[n]=\dfrac{1-\alpha^{n+1}}{1-\alpha}u[n]$ (ekrandan, 00:40:00).
- Sürekli zamanda konvolüsyon örnekleri
  - $x(t)=e^{-\alpha t}u(t)$, $h(t)=u(t)$: $y(t)=\dfrac{1}{\alpha}\left(1-e^{-\alpha t}\right)u(t)$, $\alpha>0$.
  - Örnek-2 (ekrandan, 00:45:00): $x(t)=1$ ($0<t<T$), $h(t)=t$ ($0<t<2T$). Beş bölge çıkar.
- Sistem modelleme (ekrandan, 00:55:00 ve 01:00:00)
  - Gerçek dünya sistemlerinin matematiksel modeli çoğunlukla diferansiyel denklemdir.
  - Devre kuralları (R, L, C eleman denklemleri, KVL, KCL, gerilim bölücü) ve mekanik kurallar (kütle, yay, sönüm, kuvvetler toplamı) diferansiyel denkleme götürür.
  - İki bilgisayar arasındaki kablo bir RC devresiyle modellenir; giriş $x(t)$ sayısal veriyi taşıyan gerilim, çıkış $y(t)$ alıcıdaki gerilimdir.
  - Otomobil süspansiyonu dördüncü mertebeden bir denkleme götürür.
- Diferansiyel denklemler (ekrandan, 01:05:00)
  - Sabit katsayılı ve doğrusal olmayan terim içermeyen denklem LTI sistemi tanımlar.
  - Sınıflandırma: mertebe, doğrusallık, homojenlik, adi (ODE) ve kısmi (PDE).
  - Toplam cevap = sıfır giriş cevabı + sıfır durum cevabı (ekrandan, 01:10:00).
  - Sıfır giriş cevabı karakteristik denklemin kökleriyle bulunur: $y_{zi}(t)=\sum_i c_i e^{\lambda_i t}$.
  - Katlı kök, karmaşık kök durumları ve modların davranışı (ekrandan, 01:25:00).
- Ödevde geçen akademik noktalar
  - Ayrık konvolüsyonu hazır fonksiyon kullanmadan yazmak; sonucu hazır fonksiyonla karşılaştırmak.
  - Ayrık işaret `stem` ile çizilir; sıfır noktası ve eksenler doğru olmalıdır.
  - Doğrudan konvolüsyon $O(N^2)$ karmaşıklıktadır; hazır fonksiyonların daha hızlı olmasının nedeni Fourier dönüşümü konusunda görülecektir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Çıkışı bulmak için önce dürtü yanıtı bulunur.
  - En sık hata, giriş değerlerini doğrudan sistem denklemine koymaya çalışmaktır. Önce $x$ yerine $\delta$ konup $h[n]$ bulunur, sonra konvolüsyon yapılır.
- İntegral sınırları $t$'nin aralığıyla karıştırılmamalıdır.
  - $1\le t\le 2$ bölgesinde integral $1$'den $2$'ye değil, $t-1$'den $t$'ye alınır. Bu hata çok yapılır.
- Ters çevrilecek işaret olarak daha kısa ya da daha basit olan seçilir; integral sınırlarını belirlemek kolaylaşır.
- Konvolüsyonun en büyük olduğu bölge, iki işaretin birbirine en çok benzediği bölgedir.
- Sınav soruları analizi kolay işaretlerle (kare dalga, üçgen, üstel) gelir; amaç konvolüsyonun mantığını anlamaktır.
- Ayrık zamanda çalışıldığı unutulmamalıdır; çizimde sıfır noktası ve eksenler doğru olmalıdır.
- Karakteristik denklemle basit bir diferansiyel denklemin çözümü bu dersin konusu olarak da sorulabilir.

## Kısa Tekrar Notları

- LTI/LSI sistemde $y=x*h$; $h$, $\delta$ girişine verilen cevaptır.
- Grafik konvolüsyon: ters çevir, kaydır, örtüşmeyi bul, bölge bölge integral al.
- $x=2$ ($[0,2]$), $h=3$ ($[0,1]$): $y=6t$ ($0\le t\le1$), $6$ ($1\le t\le2$), $18-6t$ ($2\le t\le3$), diğer yerlerde $0$.
- $[1,2,3]*[2,3]=[2,7,12,9]$.
- $[0.5,2]*[1,1,1]=[0.5,2.5,2.5,2]$; $y[4]=0$, $y[2]=2.5$.
- $x$ $[M,N]$, $h$ $[K,L]$ aralığındaysa $y$ $[M+K,\ N+L]$ aralığındadır.
- $\alpha^n u[n]*u[n]=\dfrac{1-\alpha^{n+1}}{1-\alpha}u[n]$: kümülatif toplam, $\dfrac{1}{1-\alpha}$'ya yaklaşır.
- $e^{-\alpha t}u(t)*u(t)=\dfrac{1}{\alpha}(1-e^{-\alpha t})u(t)$.
- Örnek-2: $y=\tfrac12t^2$; $Tt-\tfrac12T^2$; $-\tfrac12t^2+Tt+\tfrac32T^2$; $0$.
- Sabit katsayı → zamanla değişmez; doğrusal olmayan terim yok → doğrusal.
- Toplam cevap = sıfır giriş (giriş $0$, verilen başlangıç koşulları) + sıfır durum (başlangıç koşulları $0$, verilen giriş).
- $\lambda^2+3\lambda+2=0\Rightarrow\lambda=-1,-2$; $y_{zi}=c_1e^{-t}+c_2e^{-2t}$.
- $\lambda^2+6\lambda+9=(\lambda+3)^2$ katlı kök: $y_{zi}=(c_1+c_2t)e^{-3t}$.
- Gerçek kök $\sigma>0$ büyür, $\sigma=0$ sabit, $\sigma<0$ söner; karmaşık kökte salınım ve zarf aynı kurala uyar.

## Detaylı Açıklamalar

- **Konvolüsyonun mantığı:** Bir LTI sisteme ötelenmiş dürtüler verildiğinde her biri ötelenmiş bir $h$ üretir. Herhangi bir giriş, ağırlıklı ve ötelenmiş dürtülerin toplamı (sürekli zamanda integrali) olarak yazılabildiği için çıkış da bu cevapların toplamıdır. Bu, doğrusallık ve zamanla değişmezliğin birlikte kullanılmasıdır. Ayrık zamanda kaydırma birer birer yapıldığı için toplam, sürekli zamanda çok küçük kaydırmalar yapıldığı için integral elde edilir.
- **Grafik konvolüsyon örneği:** $x(\tau)=2$ ($0\le\tau\le2$), $h(-\tau)=3$ ($-1\le\tau\le0$) (ekrandan, 00:10:00). $h(t-\tau)$ penceresi $[t-1,t]$ aralığındadır. $t<0$ iken örtüşme yoktur ve integrand $0$ olduğu için sınırların önemi kalmaz. $0\le t\le1$ iken $\int_0^t 6\,d\tau=6t$ (ekrandan, 00:15:00). $1\le t\le2$ iken pencere tamamen $x$'in içindedir: $\int_{t-1}^{t}6\,d\tau=6$. $2\le t\le3$ iken $\int_{t-1}^{2}6\,d\tau=18-6t$. $t>3$ iken yine $0$. Çıkış yamuk biçimindedir: önce doğrusal artar, sonra sabit kalır, sonra doğrusal azalır. Sabit bölge iki işaretin en çok benzediği bölgedir.
- **Ayrık konvolüsyon (tablo yöntemi):** $[1,2,3]$ ile $[2,3]$ konvolüsyonunda $[2,3]$ ters çevrilerek $[3,2]$ yapılır ve kaydırılır. Örtüşme yokken $0$, sonra $1\cdot2=2$, $1\cdot3+2\cdot2=7$, $2\cdot3+3\cdot2=12$, $3\cdot3=9$, sonra yine $0$ bulunur. Sonuç $[2,7,12,9]$'dur; ilk örtüşmenin olduğu yer sıfır noktasıdır.
- **Sistem denkleminden çıkış:** $y[n]=x[n]+x[n-1]+x[n-2]$ için girişe $\delta[n]$ konur: $h[n]=\delta[n]+\delta[n-1]+\delta[n-2]$, yani $n=0,1,2$'de $1$. Giriş $x[n]=0.5\delta[n]+2\delta[n-1]$ olduğunda dağılma özelliğiyle $y[n]=0.5h[n]+2h[n-1]=0.5\delta[n]+2.5\delta[n-1]+2.5\delta[n-2]+2\delta[n-3]$ bulunur (ekrandan, 00:30:00).
  - Ders sonrası not: Tablo yöntemiyle yapılan ilk hesapta ekrana $y[n]=[2,\ 2.5,\ 2.5,\ 0.5]$ yazıldı (ekrandan, 00:25:00). Bu dizi ters sıradadır; doğrusu, hocanın birim dürtü yöntemiyle de bulduğu $[0.5,\ 2.5,\ 2.5,\ 2]$'dir ($n=0$'dan başlar). numpy ile doğrulandı.
- **Çıkışın aralığı:** $h$ $[0,2]$, $x$ $[0,1]$ aralığındaysa çıkış $[0,3]$ aralığındadır. Bu, $x^0,x^1,x^2$ dereceli bir polinomla $x^0,x^1$ dereceli bir polinomun çarpımının en çok 3. dereceden olmasına benzer. Genel olarak $x$ $[M,N]$, $h$ $[K,L]$ aralığındaysa çıkış $[M+K,\ N+L]$ aralığındadır. Örneğin $h$ $[-1,2]$ olsaydı çıkış $[-1,3]$ olurdu.
  - Ders sonrası not: Hoca genel formülde üst sınırı "$N+L-1$" diye söyledi. Uç noktalarla yazıldığında doğrusu $N+L$'dir; "$-1$" eleman sayısı için geçerlidir: çıkışın uzunluğu, iki uzunluğun toplamının bir eksiğidir.
- **Üstel ve basamak:** $x[n]=\alpha^n u[n]$, $h[n]=u[n]$ için $x[k]h[n-k]$ yalnız $0\le k\le n$'de $\alpha^k$'dır. Bu yüzden $y[n]=\sum_{k=0}^{n}\alpha^k=\dfrac{1-\alpha^{n+1}}{1-\alpha}$ ($n\ge0$). Bu bir kümülatif toplamdır: $1$, $1+\tfrac12$, $1+\tfrac12+\tfrac14$, ... ($\alpha=\tfrac12$ için) azalarak artar ve $\tfrac{1}{1-\alpha}$ değerine oturur.
  - Ders sonrası not: Hoca $\alpha=2$ için kümülatif toplamı $2,6,14,30$ diye saydı. $2^n u[n]$ dizisi $1,2,4,8,16,\dots$ olduğundan doğrusu $1,3,7,15,31$'dir ($2^{n+1}-1$). numpy ile doğrulandı.
- **Sürekli üstel örnek:** $x(t)=e^{-\alpha t}u(t)$, $h(t)=u(t)$. $h$ ters çevrilir. $t<0$ iken örtüşme yoktur. $t\ge0$ iken $y(t)=\int_0^t e^{-\alpha\tau}d\tau=\dfrac{1}{\alpha}(1-e^{-\alpha t})$. Sonuç $\alpha>0$ için sınırlıdır ve $\tfrac1\alpha$'ya yaklaşır.
- **Örnek-2:** $x(t)=1$ ($0<t<T$), $h(t)=t$ ($0<t<2T$) (ekrandan, 00:45:00). Daha kısa olduğu için $x$ ters çevrilebilir; slaytta $h$ ters çevrilmiştir. Beş bölge vardır:
  - $t<0$: $y(t)=0$.
  - $0\le t<T$: $y(t)=\int_0^t (t-\tau)\,d\tau=\tfrac12t^2$.
  - $T\le t<2T$: $y(t)=\int_0^T (t-\tau)\,d\tau=Tt-\tfrac12T^2$.
  - $2T\le t<3T$: $y(t)=\int_{t-2T}^{T}(t-\tau)\,d\tau=-\tfrac12t^2+Tt+\tfrac32T^2$ (ekrandan, 00:50:00).
  - $t\ge3T$: $y(t)=0$.
  - Önce hızlı (parabolik) artış, sonra doğrusal artış, sonra hızlı azalma görülür. İki kare dalganın konvolüsyonundaki sabit bölge burada yoktur, çünkü $h$ kendisi artan bir işarettir. Sonuçlar sympy ile doğrulandı; bölge sınırlarında süreklidir.
- **Sistem modelleme:** Mühendislikte tasarım için sistemin sayısal davranışını önceden kestirmek gerekir; bunun için matematiksel model gerekir (ekrandan, 00:55:00). Devrede R için $v=Ri$, L için $v=L\,\tfrac{di}{dt}$, C için $\tfrac{dv}{dt}=\tfrac1C i$; mekanikte kütle $M\tfrac{d^2p}{dt^2}$, yay $k_s p$, sönüm $k_d\tfrac{dp}{dt}$. Bu kurallar her iki alanda da diferansiyel denkleme götürür.
  - Ders sonrası not: Slaytta bobin denklemi $v(t)=L\,(di(t)/di)$ diye yazılmış; doğrusu $v(t)=L\,\dfrac{di(t)}{dt}$'dir.
  - İki bilgisayar arasındaki kablo (koaksiyel ya da bükümlü çift) kilometre başına direnç ve iletkenler arası kapasite taşır. Basit modelde gönderici ideal bir gerilim kaynağı, kablo seri R ve paralel C, alıcı sonsuz giriş direnci olarak düşünülür (ekrandan, 01:00:00). Giriş $x(t)$, 0 ve 1 bitlerini 0 V ve 5 V olarak taşıyan bir kare dalgadır. Bu RC devresinin denklemi $\dfrac{dy(t)}{dt}+\dfrac{1}{RC}y(t)=\dfrac{1}{RC}x(t)$ biçimindedir (sağ taraf, KVL ve $i=C\,dy/dt$ ile kuruldu; ara adım eklendi).
- **Diferansiyel denklem ve LTI:** $a_n\dfrac{d^ny}{dt^n}+\dots+a_0y=b_m\dfrac{d^mf}{dt^m}+\dots+b_0f$ biçimindeki denklemde katsayılar sabitse sistem zamanla değişmez, doğrusal olmayan terim (ör. $f^n(t)$, $y^n(t)$, türevlerin birbiriyle çarpımı) yoksa doğrusaldır (ekrandan, 01:05:00). Mertebe en yüksek türevin derecesidir. Tek bağımsız değişken varsa adi (ODE), iki ya da daha fazla bağımsız değişken varsa kısmi (PDE) diferansiyel denklemdir.
- **Sıfır giriş cevabı:** Doğrusallık sayesinde toplam cevap, sıfır giriş cevabı ile sıfır durum cevabının toplamıdır (ekrandan, 01:10:00). Sıfır giriş cevabı homojen çözümdür: $f(t)=0$ alınır, $Q(D)y_{zi}=(D^n+a_{n-1}D^{n-1}+\dots+a_0)y_{zi}=0$ çözülür. $y=ce^{\lambda t}$ denendiğinde $Q(\lambda)=0$ karakteristik denklemi çıkar; her kök bir mod $e^{\lambda_i t}$ verir. $r$ katlı bir kök $e^{\lambda t},\ te^{\lambda t},\dots,t^{r-1}e^{\lambda t}$ modlarını verir. Kök $\sigma+j\omega$ karmaşıksa mod $e^{\sigma t}e^{j\omega t}$'dir: $\sigma<0$ sönen, $\sigma=0$ sabit genlikli, $\sigma>0$ büyüyen salınım (ekrandan, 01:25:00).
  - Ders sonrası not: Slaytta karmaşık kök modu $e^{\lambda_i t}=e^{\sigma_i t}+e^{j\omega_i t}$ diye yazılmış; doğrusu çarpımdır: $e^{\lambda_i t}=e^{\sigma_i t}e^{j\omega_i t}$.
  - Ders sonrası not: Hoca üç katlı kök için "$t$, $t^2$, $t^3$" çarpanları dedi; $r$ katlı kökte çarpanlar $1,t,\dots,t^{r-1}$ olduğundan üç katlı kök için doğrusu $1$, $t$, $t^2$'dir.
- **Örnekler:** $(D^2+3D+2)y=\dots$ için $\lambda^2+3\lambda+2=0$, kökler $-1,-2$: $y_{zi}=c_1e^{-t}+c_2e^{-2t}$; derste başlangıç koşullarından $c_1=-5$, $c_2=5$ bulundu. $(D^2+6D+9)y=\dots$ için $(\lambda+3)^2=0$ katlı kök: $y_{zi}=(c_1+c_2t)e^{-3t}$; derste $c_1=3$, $c_2=2$ bulundu. Karmaşık kökler olduğunda çözüm karmaşık üstellerle yazılır, sonra katsayılar bulunur. <!-- BELİRSİZ: Bu örneklerin başlangıç koşulları ve karmaşık kök örneğinin denklemi ekranda/karelerde okunamadı; katsayılar altyazıdan alındı. -->
- **Genel akış:** Fiziksel problem → şematik model → diferansiyel denklem → denklemin çözümü (dürtü yanıtı) → konvolüsyonla herhangi bir girişe cevap. Ayrık zamandaki karşılığı fark denklemleridir ve ileride görülecektir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
