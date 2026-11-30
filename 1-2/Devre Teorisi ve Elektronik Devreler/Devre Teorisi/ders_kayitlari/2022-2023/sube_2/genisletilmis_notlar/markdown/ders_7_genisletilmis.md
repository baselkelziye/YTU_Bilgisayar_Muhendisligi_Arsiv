# Ders 7 Genişletilmiş Notu: RC ve RL Devreleri (Birinci Dereceden Devreler) ve İşlemsel Kuvvetlendiriciye Giriş

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Enerji Depolayan Elemanların Hatırlatılması ve Birinci Dereceden Devreler
- 2. Doğal Cevap: Kaynaksız RC Devresi
- 3. Doğal Cevap: Kaynaksız RL Devresi
- 4. Tekillik Fonksiyonları: Basamak, Darbe ve Rampa
- 5. Zorlanmış (Basamak) Cevap: RC ve RL Devrelerinin Şarjı
- 6. Tam Cevap: Şarj ve Deşarjın Birlikte Olduğu Devreler
- 7. Çözümlü Geçici Durum Örnekleri
- 8. İşlemsel Kuvvetlendirici (Op-Amp): Yapı ve Parametreler
- 9. İdeal Op-Amp Kabulleri
- 10. Op-Amp Devreleri
- Örnek Sorular
- Dersin Toparlaması

## 1. Enerji Depolayan Elemanların Hatırlatılması ve Birinci Dereceden Devreler

Ders, bir önceki haftada görülen enerji depolayan elemanların kısa bir tekrarıyla başladı. Kondansatör (kapasitans) enerjiyi gerilim, yani potansiyel farkı biçiminde depolar ve bu gerilimi deşarj ederek geri verir. Bobin (indüktans) ise enerjiyi akım üzerinden, oluşturduğu manyetik alanda depolar. DC kaynaklı devrelerde kondansatör geriliminin, bobinde ise akımın sürekli (kesintisiz) olması gerektiği hatırlatıldı. Alternatif akımda bu iki elemanın şarj ve deşarjının birbirini tetikleyip rezonansa girebileceği, bunun ileride görüleceği belirtildi.

Bu haftanın konusu, bu elemanların dirençli devrelerde nasıl davrandığıdır. Devrede bir direnç (ya da direnç grubu) bulunmak zorundadır; aksi halde depolanan enerjinin harcanacağı, devrenin sönümleneceği bir yol olmaz.

- **RC devresi:** Bir ya da birden fazla direnç ile bir ya da birden fazla kondansatörden oluşan devre. Analiz eşdeğer direnç ve eşdeğer kapasitans üzerinden yapılır.
- **RL devresi:** Direnç(ler) ve bobin(ler)den oluşan devre. Enerji akım üzerinden depolandığı için şarj ve deşarjda akım değişimi izlenir.
- **Birinci dereceden devre (first order circuit):** RC ve RL devrelerinin denklemi tek bir türev içerir. Hem bobin hem kondansatör içeren RLC devrelerinde iki kez türev alındığından ikinci dereceden devreler (second order circuit) ortaya çıkar.

Derste iki tür cevap incelendi: kaynak olmadan depolanmış enerjinin boşaldığı **doğal cevap** (deşarj eğrisi) ve bir bağımsız kaynağın elemanı yüklediği **zorlanmış cevap** (şarj eğrisi).

## 2. Doğal Cevap: Kaynaksız RC Devresi

### 2.1 Doğal cevabın tanımı

Doğal cevap (natural response), devrede hiçbir dış kaynak yokken depolanmış enerjinin davranışıdır. Kondansatör ya da bobin, cevabın ölçülmeye başladığı $t=0$ anından çok önce bir enerji depolamıştır; $t>0$ için bu enerji direnç üzerinden harcanır. Devredeki akım ve gerilimler zamanla sönümlenir, sonunda depolanmış hiçbir gerilim ya da akım kalmaz ve eleman tamamen deşarj olur. Slaytta bu, "dış uyarı kaynağı olmadan devrenin davranışı" diye tanımlanmıştı (ekrandan, 00:10:00).

### 2.2 Denklemlerin çıkarılması

Devrede yalnız bir kondansatör C ve bir direnç R vardır; kondansatör gerilimi $V_C$, direnç gerilimi $V_R$'dir (ekrandan, 00:15:00).

- **KVL:** Kondansatör burada üreten (enerji veren), direnç tüketen elemandır. İki eleman aynı iki düğüm arasında olduğundan $V_C=V_R$.
- **KCL:** Kondansatörün deşarj akımı, direnç akımının tam tersi yönündedir: $I_C+I_R=0$, yani $I_R=-I_C$.

Kondansatör akımı $I_C=C\dfrac{dV_C}{dt}$, direnç akımı $I_R=V_R/R=V_C/R$'dir. KCL'de yerine konursa:

$$C\frac{dV_C}{dt}+\frac{V_C}{R}=0 \quad\Rightarrow\quad \frac{dV_C}{V_C}=-\frac{1}{RC}\,dt$$

İki tarafın integrali alınırsa $\ln V_C=-\dfrac{t}{RC}+\text{sabit}$ olur. Logaritmadan kurtulmak için iki tarafın üsteli alınır:

$$V_C(t)=V_0\,e^{-t/\tau},\qquad \tau=RC,\qquad V_0=V_C\big|_{t=0},\quad t\ge 0$$

Burada $RC$ çarpımına kısaca $\tau$ (zaman sabiti) denir ve üs $-t/\tau$ biçiminde yazılır.

Slayttaki diğer bağıntılar (ekrandan, 00:15:00):

$$I_R(t)=-I_C(t)=\frac{V_0}{R}e^{-t/\tau}$$

$$p_R(t)=V_RI_R=\frac{V_0^2}{R}e^{-2t/\tau}$$

$$w(t)=\int_0^t p_R(t)\,dt=\frac{CV_0^2}{2}\left[1-e^{-2t/\tau}\right]$$

Güçte gerilim ve akımın üstel terimleri çarpıldığından üsler toplanır ve $-2t/\tau$ elde edilir; bunun unutulmaması gerektiği söylendi. Enerji, birim zamanda harcanan gücün integralidir. Slaytın notuna göre gerilimler eşit, akımlar zıt işaretli olduğundan direncin harcadığı güç kondansatörün bıraktığı güçtür.

### 2.3 Zaman sabiti ve eşdeğer direnç

$\tau=RC$'deki R tek bir direnç olmak zorunda değildir. Devrede paralel bir direnç daha ya da karmaşık bir direnç ağı varsa, kondansatörün uçlarından bakıldığında görülen eşdeğer direnç kullanılır. Slayttaki ifadeyle, zaman sabiti bulunurken R çoğunlukla kondansatör uçlarındaki Thevenin eşdeğer direncidir: kondansatör çıkarılır ve uçlarından $R_{Th}$ bulunur (ekrandan, 00:20:00).

Başlangıç gerilimi $V_0$ ise devreye uzun süre (en az $5\tau$ boyunca) bağlı kalan bir DC kaynağın kondansatörde bıraktığı gerilimdir. DC kalıcı durumda (steady state) kondansatör açık devre gibi davrandığı için, bu gerilim kondansatör uçlarındaki açık devre gerilimidir (ekrandan, 00:20:00). Bobin ise DC kalıcı durumda kısa devre gibi davranır.

### 2.4 Eğrinin yorumu, $\tau$ ve $5\tau$ kuralı

$t=0$ anında $e^{0}=1$ olduğundan $V_C(0)=V_0$'dır; süreç başladığı anda kondansatör üzerindeki gerilim başlangıç değeridir. $t$ arttıkça eğri önce hızlı, sonra giderek yavaşlayarak azalır.

- **Bir $\tau$ sonunda:** Gerilimin başlangıç değerinin yaklaşık %36,8'ine indiği söylendi. Hocanın örneği: 100 V'tan başlayan kondansatör bir $\tau$ sonunda yaklaşık 36 V'a iner.
- **$5\tau$ sonunda:** Gerilimin %99'dan fazlası boşalmıştır. Bu yüzden kondansatörün tamamen deşarj olması isteniyorsa yaklaşık $5\tau=5RC$ kadar beklemek gerekir.

> **Ders sonrası not:** Hoca bir noktada "tek tau'luk zamanda girişteki gerilimin yüzde 35'ini bitirmiş oluyor" dedi. Doğrusu, bir $\tau$ sonunda gerilimin $e^{-1}\approx 0{,}368$'i, yani yaklaşık %36,8'i **kalır**; yaklaşık %63,2'si boşalmıştır. Hocanın verdiği 100 V'tan 36 V'a inme örneği bu doğru değerle uyumludur. $5\tau$ sonunda kalan oran $e^{-5}\approx 0{,}0067$'dir (yaklaşık %99,3 boşalmış).

Kaynaksız RC devresinde akım, gerilim bulunduktan sonra $I_R=V_C/R$'den, kondansatör akımı da bunun eksi işaretlisinden bulunur.

## 3. Doğal Cevap: Kaynaksız RL Devresi

Bu kez devrede bir bobin L ve bir direnç R vardır. Bobin $t=0$'dan çok önce manyetik alan oluşturarak üzerinde bir akım biçiminde enerji depolamıştır (ekrandan, 00:25:00).

Bobinin polarizasyonu dirençle aynıdır; bu yüzden kondansatörlü devrenin tersine akımlar aynı yönde ve eşittir ($I_L=I_R$), gerilimler ise zıt işaretlidir ve toplamları sıfırdır:

$$V_L+V_R=0,\qquad V_L=L\frac{dI_L}{dt},\qquad V_R=RI_R=RI_L$$

Yerine konursa $L\dfrac{dI_L}{dt}+RI_L=0$, yani $\dfrac{dI_L}{I_L}=-\dfrac{R}{L}dt$ olur. Logaritma ve üstel alma adımlarıyla:

$$I_L(t)=I_0\,e^{-(R/L)t}=I_0\,e^{-t/\tau},\qquad \tau=\frac{L}{R},\qquad I_0=I_L\big|_{t=0},\quad t\ge 0$$

Üstel terim $e^{-(R/L)t}$ olduğundan, bunu $e^{-t/\tau}$ biçimine getirmek için $\tau$, $R/L$'nin tersi olan $L/R$ seçilir. Slayttaki diğer bağıntılar (ekrandan, 00:25:00):

$$V_R(t)=-V_L(t)=RI_0e^{-t/\tau},\qquad p_R(t)=RI_0^2e^{-2t/\tau},\qquad w(t)=\frac{LI_0^2}{2}\left[1-e^{-2t/\tau}\right]$$

$5\tau$ kuralı ve bir $\tau$'da %36,8 kuralı burada da geçerlidir. DC kalıcı durumda bobin kısa devre gibi analiz edilir. Devrede birden fazla direnç varsa $\tau=L/R$'deki R yine bobinin uçlarından görülen eşdeğer dirençtir.

> **Hocanın vurgusu:** RL devresinde zaman sabiti $\tau=L/R$'dir. Bazı öğrenciler $R/L$ yazıyor; bunu karıştırmayın.

## 4. Tekillik Fonksiyonları: Basamak, Darbe ve Rampa

Bir kaynağın belli bir anda devreye girmesi ya da devreden çıkması, devrede anahtar çizmek yerine bir fonksiyonla gösterilebilir. Bunlara tekillik (singularity) fonksiyonları denir.

### 4.1 Birim basamak fonksiyonu

Birim basamak $u(t)$, $t<0$ için 0, $t>0$ için 1'dir. $V_0u(t)$ yazılan bir gerilim kaynağı, $t=0$ anında kapanan bir anahtarla devreye bağlanan $V_0$ kaynağına eşdeğerdir; $I_0u(t)$ akım kaynağı da aynı şekilde $t=0$'da devreye giren $I_0$ kaynağıdır (ekrandan, 00:30:00).

- **Gecikmeli giriş:** Kaynak $t_0$ anında devreye giriyorsa $V_0u(t-t_0)$ yazılır. Örneğin kaynak 2 ms sonra devreye giriyorsa $V_0u(t-2\,\text{ms})$ olur. Hoca slayttaki anahtarın yanına $t=2$ yazıp kaynağı $V_0u(t-2)$ diye gösterdi (ekrandan, 00:30:00).
- **Erken giriş:** $V_0u(t+t_0)$, kaynağın $t=0$'dan $t_0$ kadar önce devreye girdiğini gösterir.
- **Devreden çıkarma:** Kaynak hep devrede olup $t_2$ anında çıkarılıyorsa $V_0[1-u(t-t_2)]$ yazılır.
- Basamağın yüksekliği 1 olmak zorunda değildir; $V_0u(t)$ yüksekliği $V_0$ olan bir basamaktır.

### 4.2 Birim darbe fonksiyonu

Birim darbe $\delta(t)$, yalnız belirli bir anda tanımlı bir darbedir; diğer anlarda değeri yoktur. Basamağın değiştiği noktada türev alındığında darbe elde edilir:

$$\delta(t)=\frac{du(t)}{dt}$$

Bu fonksiyonların ayrıntısının ileride sinyaller ve sistemler konularında görüleceği söylendi.

### 4.3 Rampa fonksiyonu

Rampa $r(t)$, $t<0$ için 0, $t>0$ için $t$'dir; zamanla doğrusal artar. $3r(t)$ yazılırsa eğim 3 olur. $r(t-t_0)$ sağa ötelenmiş rampadır ($t<t_0$ için 0, sonra $t-t_0$); $r(t+t_0)$ ise sola ötelenmiştir. Rampanın türevi birim basamaktır:

$$u(t)=\frac{dr(t)}{dt}$$

## 5. Zorlanmış (Basamak) Cevap: RC ve RL Devrelerinin Şarjı

Zorlanmış cevap (forced response; derste "geçiş cevabı" ya da transition response diye de anıldı), bağımsız bir kaynağın devreye girip kondansatörü ya da bobini sürekli besleyerek enerji depolattığı durumdur. Bu, şarj eğrisidir.

### 5.1 RC devresinin şarjı

Devrede $I_1u(t-t_0)$ akım kaynağı, ona paralel bir direnç R ve kondansatör C vardır (ekrandan, 00:50:00). Kondansatör başlangıçta boştur.

- **$t<t_0$:** Kaynak devrede değildir ($I_1=0$, açık devre yerine konur). Akım yoktur, dolayısıyla $I_C=0$ A ve $V_C=0$ V.
- **Son değer:** Önce kondansatörün neye şarj olacağı bulunmalıdır; bu, şarj eğrisinin varacağı tepe değeridir. Kalıcı durumda kondansatör açık devre yapılır; bu durumda uçlarındaki gerilim R üzerindeki gerilimdir: $V_C(\infty)=I_1R$.
- **Denklemler:** $V_C=V_R$, $I_C=C\dfrac{dV_C}{dt}$, $I_R=V_R/R$, KCL: $I_R+I_C-I_1=0$. Yerine konursa:

$$\frac{V_C}{R}+C\frac{dV_C}{dt}-I_1=0\quad\Rightarrow\quad V_C(t)=RI_1\left[1-e^{-(t-t_0)/\tau}\right],\qquad \tau=RC$$

$t\to\infty$ iken üs $-\infty$'a, üstel terim sıfıra gider ve $V_C\to RI_1$ olur. Kaynak örneğin 2. saniyede devreye girdiyse, 3. saniyedeki değer için üste $-(3-2)/\tau$ yazılır.

> **Hocanın vurgusu:** Şarj ve deşarj formüllerini karıştırmayın. Şarjda $1-e^{-(t-t_0)/\tau}$ çarpanı vardır; zaman geçtikçe üstel terim sıfıra yaklaşır ve eleman son değerine ulaşır. Deşarjda "bir eksi" yoktur; $t=t_0$'da üstel terim 1 olduğundan değer doğrudan başlangıç değeridir.

Genel olarak, kondansatörün son şarj değerine $V_S$ denirse:

- Deşarj: $V_C(t)=V_0\,e^{-(t-t_0)/\tau}$
- Şarj: $V_C(t)=V_S\left[1-e^{-(t-t_0)/\tau}\right]$

### 5.2 RL devresinin şarjı

Devrede $V_1u(t-t_0)$ gerilim kaynağına seri bir R ve L vardır (ekrandan, 01:00:00). $t<t_0$ için kaynak yoktur ve şarj olmaz. $t>t_0$ için akım oluşur, bobinde manyetik alan ve enerji depolanır; sonsuzda bobin kısa devre gibi davranır.

- **KVL:** $-V_1+V_L+V_R=0$
- **Akımlar:** $I_L=I_R=V_R/R$ (aynı yönde)
- **Bobin gerilimi:** $V_L=L\dfrac{dI_L}{dt}$

Yerine konursa $L\dfrac{dI_L}{dt}+RI_L-V_1=0$; her taraf L'ye bölünürse $\dfrac{dI_L}{dt}+\dfrac{R}{L}I_L-\dfrac{V_1}{L}=0$ olur. Çözüm:

$$I_L(t)=\frac{V_1}{R}\left[1-e^{-(t-t_0)/\tau}\right],\qquad \tau=\frac{L}{R}$$

$t\to\infty$ iken üstel terim sıfıra gider; bobin kısa devre olduğundan son akım $V_1/R$'dir. Pratikte $5\tau$ sonra bu değere ulaşılır.

Bu kısımda hoca önce kondansatördeki gibi akımların ters olacağını söyledi, sonra bir öğrencinin uyarısıyla düzeltti: RL devresinde akımlar aynı yöndedir; kondansatörlü devrede ise kondansatör akımı devre akımının tersidir.

## 6. Tam Cevap: Şarj ve Deşarjın Birlikte Olduğu Devreler

Tam cevap (complete response), hem doğal hem zorlanmış cevabın bulunduğu durumdur. Örneğin bir kondansatör tam şarj olmadan ($5\tau$ dolmadan) deşarja başlatılırsa tam şarj olmuş bir kondansatör deşarj edilmiş olmaz; bu yüzden geçişler arasında $5\tau$ beklenmesi gerektiği hatırlatıldı.

Derste incelenen devrede iki akım kaynağı ve bir RC bölümü vardı <!-- BELİRSİZ: bu slaytın karesi yok; devre ve formüller altyazıdaki anlatımdan kurulmuştur. -->:

- $I_1u(t-t_1)$: $t_1$ anında devreye girer.
- $I_2[1-u(t-t_2)]$: Uzun süredir devrededir, $t_2$ anında çıkarılır. Kondansatöre göre ters yönde bağlıdır, yani kondansatörü $-I_2R$'ye yükler.

İki kaynak süperpozisyonla ayrı ayrı incelenir (biri incelenirken diğer akım kaynağı açık devre yapılır):

- **$I_1$'in katkısı:** $t<t_1$ için sıfırdır. $t>t_1$ için $RI_1\left[1-e^{-(t-t_1)/RC}\right]$.
- **$I_2$'nin katkısı:** $t<t_2$ için $-I_2R$ (çok önceden beri bu değere yüklü). $t>t_2$ için bu değerden deşarj olur: $-I_2R\,e^{-(t-t_2)/RC}$.

Hoca ayrıca üssün işaretine dikkat çekti: $t_1=2$ s iken $t=1$ s için formül kullanılırsa üs pozitif olur ve anlamsız bir sonuç çıkar; formül yalnız $t>t_1$ için geçerlidir.

$t_2>t_1$ ise iki kaynağın birlikte bulunduğu bir aralık vardır ve toplam cevap parçalı yazılır:

- $t<t_1$: $V_C=-I_2R$
- $t_1<t<t_2$: $V_C=RI_1\left[1-e^{-(t-t_1)/RC}\right]-I_2R$
- $t>t_2$: $V_C=RI_1\left[1-e^{-(t-t_1)/RC}\right]-I_2R\,e^{-(t-t_2)/RC}$

Yani $I_1$ kondansatörü şarj etmeye, devreden çıkan $I_2$'nin bıraktığı yük ise deşarj olmaya çalışır. Tam cevap analizleri bu şekilde belirli kurallar çerçevesinde parçalı yapılır.

## 7. Çözümlü Geçici Durum Örnekleri

### 7.1 Example 01: Gecikmeli akım kaynağı ile RC şarjı

Slaytta $I_1u(t-t_1)$ akım kaynağına paralel R ve C vardır; $V_C(t)=0$ V ($t<t_1$) ve $V_C(t)=RI_1\left[1-e^{-(t-t_1)/RC}\right]$ ($t>t_1$) verilmiştir (ekrandan, 01:05:00). Hoca üzerine not alarak şunu gösterdi: kaynak 2. saniyede devreye girdiyse ($t_1=2$ s) 5. saniyedeki gerilim için üste $-(5-2)/RC$ yazılır.

### 7.2 Example 02: Kaynaksız RL devresi

Devre (ekrandan, 01:10:00):

- 5 V DC kaynak, $t=0$'da açılan bir anahtar, 10 µH bobin ve 1 kΩ direnç seri bağlı; kaynağın eksi ucu toprakta.

Bu devre $5V[1-u(t)]$ kaynağıyla da gösterilebilirdi. Anahtar açılmadan önce kaynak çok uzun süredir (en az $5\tau$) devrededir ve devre kalıcı durumdadır.

- **Başlangıç akımı:** Kalıcı durumda bobin kısa devredir; 5 V direncin üzerine düşer: $I_0=5\,\text{V}/1\,\text{k}\Omega=5$ mA.
- **Zaman sabiti:** $\tau=L/R=10\,\mu\text{H}/1\,\text{k}\Omega=10$ ns.
- **Akım:** $I_L(t)=I_R(t)=5\,\text{mA}\cdot e^{-t/10\,\text{ns}}$.
- **Direnç gerilimi:** $V_R=1\,\text{k}\Omega\cdot I_R=5\,\text{V}\cdot e^{-t/10\,\text{ns}}$.
- **Bobin gerilimi:** $V_L=-V_R=-5\,\text{V}\cdot e^{-t/10\,\text{ns}}$.

İlk 10 ns'de akım başlangıç değerinin yaklaşık %36,8'ine iner; tamamen sönmesi $5\tau=50$ ns sürer. Anahtar $t=0$ yerine örneğin $t=2$ s'de açılsaydı üs $-(t-2)/\tau$ olurdu.

> **Ders sonrası not:** Hoca hesapta bobini "10 mH" diye okudu. Slayttaki değer 10 µH'dir ve 10 ns sonucu da bu değerle tutarlıdır (10 mH olsaydı $\tau=10\,\mu$s olurdu). Altyazıda $5\tau$ için söylenen değer anlaşılmıyor; doğrusu $5\times10=50$ ns'dir.

### 7.3 Example 03: Anahtarı 2 ms'de açılan RC devresi

Devre (ekrandan, 01:15:00):

- 5 V kaynak (eksi ucu toprakta), $t=2$ ms'de açılan bir anahtarla üst düğüme bağlı.
- R1 = 1 kΩ: anahtardan sonraki düğüm ile toprak arasında.
- R2 = 3 kΩ: bu düğüm ile ikinci üst düğüm arasında seri.
- R3 = 12 kΩ: ikinci üst düğüm ile toprak arasında.
- C1 = 2 µF: R3'e paralel.
- Kaynak fonksiyonu: $V(t)=5V\,[1-u(t-2\,\text{ms})]$.

**Soru (derste sözlü, 01:14:05):** Kaynak 2 ms'den çok önce beri devrede olduğuna göre kondansatör kaç volta şarj olmuştur?

Bir öğrenci önce eşdeğer direnci, sonra R3 üzerindeki gerilimi bulmayı önerdi; hoca yöntemi onayladı. Kondansatör açık devre yapılır; uçlarındaki gerilim R3 üzerindeki gerilimdir. 5 V kaynağa iki paralel kol bağlıdır: R1 (1 kΩ) ve seri R2 + R3 (15 kΩ). R3 üzerindeki gerilim gerilim bölücüden:

$$V_C(2\,\text{ms})=5\cdot\frac{12}{3+12}=4\ \text{V}$$

**$t>2$ ms:** Kaynak çıkar ve kondansatör deşarj olur. $\tau$ hesabında 12 kΩ alınmaz; kondansatör bütün eşdeğer dirence bakarak deşarj olur. Kondansatör uçlarından bakıldığında R3, seri R2 + R1 (4 kΩ) ile paraleldir:

$$R_{eq}=12\,\text{k}\Omega\parallel4\,\text{k}\Omega=3\ \text{k}\Omega,\qquad \tau=R_{eq}C=3\,\text{k}\Omega\cdot2\,\mu\text{F}=6\ \text{ms}$$

$$V_C(t)=V_C(2\,\text{ms})\,e^{-(t-2\,\text{ms})/\tau}=4\,\text{V}\,e^{-(t-2\,\text{ms})/6\,\text{ms}}$$

(ekrandan, 01:20:00)

**Sayısal değerler:** $t=4$ ms için $4e^{-(4-2)/6}=4e^{-1/3}$. Bir öğrenci $e^{-1/3}\approx0{,}716$ hesapladı; sonuç yaklaşık 2,87 V'tur (hoca 2,8 V diye çizdi). Hoca sonra grafiği bu değerlerle çizdi: 4 V'tan başlayıp giderek yavaşlayan bir düşüş. $5\tau=30$ ms sonra, yani $t=32$ ms civarında, gerilim sıfıra çok yakındır (yaklaşık 0,027 V) ve kondansatör deşarj olmuş sayılır.

> **Ders sonrası not:** Hoca $t=6$ ms için gerilimi yaklaşık 1,2 V olarak tahmin etti. Python ile kontrol: $t=6$ ms'de $4e^{-4/6}\approx2{,}05$ V'tur. Başlangıç değerinin %36,8'ine (yaklaşık 1,47 V) inme, geçişten bir $\tau$ sonra, yani $t=2+6=8$ ms'de olur.

**Akım:** $I_C=C\dfrac{dV_C}{dt}$'den türev alınır:

$$I_C=2\,\mu\text{F}\cdot\left(-\frac{4\,\text{V}}{6\,\text{ms}}\right)e^{-(t-2\,\text{ms})/6\,\text{ms}}\approx-1{,}33\,\text{mA}\cdot e^{-(t-2\,\text{ms})/6\,\text{ms}}$$

Hoca 1,33 değerini söyledi. Alternatif olarak $V_C$, dirence bölünerek de direnç akımı bulunabilir. Eşdeğer direnç (3 kΩ) kullanılırsa toplam deşarj akımı $4/3\approx1{,}33$ mA olur; yalnız R3'ün akımı ise $4\,\text{V}/12\,\text{k}\Omega\approx0{,}33$ mA ile başlar (ara adım eklendi).

### 7.4 Kaynağı kısa devre edilen RL örneği

Bir başka slaytta $t=0$ anında 6 V kaynak kısa devre edilerek devreden çıkarılıyordu; kaynak fonksiyonu $6V[1-u(t)]$'dir. Kalıcı durumda bobin kısa devre olduğundan 3 kΩ üzerinden $6\,\text{V}/3\,\text{k}\Omega=2$ mA akım depolanır. Kaynak çıkınca bobin bu değerden deşarj olur: $I_L(t)=2\,\text{mA}\cdot e^{-t/\tau}$. Ardından $V_R=R\,I_R$ ve $V_L=-V_R$ bulunur. <!-- BELİRSİZ: bu slaytın karesi yok; bobin değeri altyazıdan net değil. Söylenen 3,33 değeri, büyük olasılıkla 10 mH / 3 kΩ = 3,33 µs zaman sabitidir. -->

> **Ders sonrası not:** Hoca deşarj akımını yazarken bir an $1-e^{-t/\tau}$ çarpanını da söyledi. Deşarjda bu çarpan yoktur; doğru ifade $I_L(t)=2\,\text{mA}\cdot e^{-t/\tau}$'dur.

## 8. İşlemsel Kuvvetlendirici (Op-Amp): Yapı ve Parametreler

### 8.1 Tanım ve kullanım alanları

Op-amp (operational amplifier, işlemsel kuvvetlendirici) yüksek gerilim kazancı veren bir devre elemanıdır. Girişteki gerilimi katlayarak çıkışta daha yüksek gerilim elde edilmesini sağlar. Derste gerilim kazancı, akım kazancı ve geçiş kazançlarından, ideal ve ideal olmayan op-amplardan ve op-amp devrelerinin türlerinden söz edileceği belirtildi.

Kullanım alanlarına örnekler:

- Ses kuvvetlendiricileri.
- Biyomedikal sinyal işleme: EEG gibi beyin sinyalleri çok küçük ve gürültüden çok etkilenen sinyallerdir (EKG biraz daha güçlüdür). Bu sinyallerin bilgisayarda etkin kullanılabilmesi için kuvvetlendirme devreleri gerekir.
- Güç kuvvetlendirme devreleri.
- Analog işlem devreleri.

Bir öğrencinin op-ampların transistörlerde kullanılıp kullanılmadığı sorusuna hoca, op-ampın iç yapısının transistörlerden oluştuğunu, paket olarak ise genelde düşük sinyalleri yükseltmek ya da gürültülü sinyallerdeki gürültüyü azaltmak için kullanıldığını söyledi.

### 8.2 Uçlar ve semboller

Op-amp şemalarda üçgen biçiminde gösterilir. Şematik diyagramlarda üç uçlu gibi görünse de gerçekte en az beş bacağı vardır:

- İki giriş: **evirmeyen** (non-inverting, +) ve **eviren** (inverting, −).
- Bir çıkış.
- İki besleme ucu ($V^+$ ve $V^-$). Şemalarda çoğunlukla gösterilmezler ama soruda verilebilirler. Kazanç yoktan var edilmez; çıkıştaki büyütmeyi besleme gerilimleri sağlar.

Slaytta ideal op-amp sembolünün yanında gerçek paketlerin bacak numaraları gösterildi (ekrandan, 01:45:00):

| Paket | + giriş | − giriş | Çıkış | $V^+$ | $V^-$ |
|---|---|---|---|---|---|
| uA741 | 3 | 2 | 6 | 7 | 4 |
| LM324 | 3 | 2 | 1 | 4 | 11 |
| LM111 | 2 | 3 | 7 | 8 | 4 |

uA741'de ayrıca 1 ve 5 numaralı bacaklar (OS1, OS2) vardır. Bu bilgiler üreticinin veri kataloğundan (datasheet) öğrenilir; örneğin uA741'in eviren girişi 2. bacaktır.

### 8.3 İdeal olmayan op-amp modeli

Op-ampın içine bakıldığında evirmeyen ($V_2$) ve eviren ($V_1$) girişler arasında bir giriş direnci $R_i$, çıkışta bir çıkış direnci $R_o$ ve girişler arasındaki fark gerilimi $v_d$ ile kontrol edilen $Av_d$ bağımlı gerilim kaynağı bulunur (ekrandan, 01:55:00). Temel bağıntı, çıkışın giriş farkının A katı olmasıdır:

$$v_o=A\,v_d=A\,(v_2-v_1)$$

Kazanç, çıkışın girişe oranıdır.

### 8.4 Tipik parametreler

Slayttaki tablo (ekrandan, 01:50:00):

| Parametre | Değişken | Tipik aralık | İdeal değer |
|---|---|---|---|
| Açık çevrim gerilim kazancı | $A$ | $10^5$ – $10^8$ | $\infty$ |
| Giriş direnci | $R_i$ | $10^5$ – $10^{13}\,\Omega$ | $\infty\,\Omega$ |
| Çıkış direnci | $R_o$ | 10 – 100 Ω | 0 Ω |
| Besleme gerilimi | $V_{cc}/V^+$, $-V_{cc}/V^-$ | 5 – 30 V, −30 – 0 V | yok |

### 8.5 Besleme gerilimiyle sınırlama (doyum)

Gerçek op-ampta çıkış, besleme gerilimlerini aşamaz. Hocanın örneği: besleme +30 V ve −30 V, giriş farkı $v_d=5$ V ve kazanç 10 ise çıkışta 50 V beklenir; ama en fazla 30 V okunur. Başka bir örnekte besleme ±18 V iken $Av_d$ +18 V'u aşarsa çıkış +18 V, −18 V'un altına inerse −18 V olur. İdeal op-amp anlatılırken bu sınırlar göz ardı edilir.

## 9. İdeal Op-Amp Kabulleri

İdeal op-ampta, giriş ve çıkış dirençleriyle uğraşmamak için iki kural her zaman kabul edilir (ekrandan, 01:55:00):

- **1. Girişlerden içeri akım akmaz:** $i_1=i_2=0$. Sızıntı akımı da yok sayılır. Bu, $R_i=\infty$ kabulüdür; sonsuz direnç açık devre demektir ve açık devreden akım akmaz. Dolayısıyla giriş düğümüne gelen akımın op-ampa girmediği, tamamen diğer kola geçtiği kabul edilir.
- **2. Giriş gerilimleri eşittir:** $v_1=v_2$, yani $v_d=0$ V. Slayttaki gerekçe: $R_i$ sonsuz olduğundan üzerindeki gerilim 0 V'tur.

Bu durumda kazancın nasıl oluştuğu sorusuna hoca şöyle cevap verdi: $A$ sonsuz, $v_d$ ise sıfıra çok yakın olduğundan çarpımları sonlu bir çıkış verir; gerçekte girişler arasında çok küçük bir fark vardır. Çıkış direnci de sıfır kabul edilir, yani çıkışta kayıp olmadığı düşünülür.

> **Hocanın vurgusu:** Op-amplı devrelerin bütün denklemleri bu iki kabul ($i_+=i_-=0$, $v_+=v_-$) üzerine KCL ve KVL ile yazılır.

## 10. Op-Amp Devreleri

### 10.1 Karşılaştırıcı (comparator)

Geri besleme olmadan (açık çevrim) kullanılan op-amp bir karşılaştırıcı gibi çalışır. Hangi girişin gerilimi büyükse çıkış o yöndeki besleme gerilimine gider:

- Eviren girişteki gerilim evirmeyen girişten büyükse çıkış $V^-$ olur.
- Evirmeyen girişteki gerilim büyükse çıkış $V^+$ olur.

Hocanın örneği: besleme $V^-=-18$ V, $V^+=+20$ V. Eviren girişe 5 V, evirmeyen girişe 0 V bağlanırsa çıkış −18 V'tur. Eviren girişe −5 V bağlanırsa evirmeyen giriş daha yüksek kalır ve çıkış +20 V olur. Burada girişten çıkışa hesaplanabilir bir kazanç katsayısı yoktur; giriş yalnız karşılaştırma yapar, çıkış besleme değerini yansıtır.

### 10.2 Kapalı çevrim kazanç: eviren kuvvetlendirici

Çıkış bir geri besleme direnci $R_f$ ile girişe bağlandığında kapalı çevrim (closed loop) oluşur. Eviren kuvvetlendiricide $V_s$, $R_1$ üzerinden eviren girişe bağlıdır; evirmeyen giriş topraktadır; $R_f$ çıkış ile eviren giriş arasındadır (ekrandan, 02:00:00).

- Evirmeyen giriş 0 V olduğundan ikinci kabulle eviren giriş de 0 V'tur.
- Birinci kabulle op-ampa akım girmez, dolayısıyla $i_s=i_f$.
- Giriş tarafı: $V_s-i_sR_1=0\Rightarrow V_s=i_sR_1$.
- Çıkış tarafı: $0-V_o=i_fR_f\Rightarrow V_o=-i_fR_f$.

Oranlanırsa ve $i_s=i_f$ sadeleşirse:

$$A_v=\frac{V_o}{V_s}=\frac{-i_fR_f}{i_sR_1}=-\frac{R_f}{R_1}$$

Geri beslemesiz durumda bir katsayı belirlenemiyordu; geri besleme ve ön direnç birlikte kullanılınca, ideal op-amp kabulleri sayesinde kazanç dirençlerle belirlenir. Gerilim eviren girişe bağlandığında kazanç genelde negatif çıkar.

### 10.3 Kazanç türleri

- Gerilim kazancı: çıkış gerilimi / giriş gerilimi.
- Akım kazancı: çıkış akımı / giriş akımı.
- Çıkış gerilimi / giriş akımı (geçiş direnci kazancı).
- Çıkış akımı / giriş gerilimi (geçiş iletkenliği kazancı).

### 10.4 Gerçek op-amp ile kapalı çevrim kazancı

Gerçek op-ampta $R_i$ sonsuz olmadığından girişten az da olsa akım akar ($i_s=i_1+i_f$) ve $v_d$ sıfır kabul edilemez. Slayttaki denklemler (ekrandan, 02:05:00):

- $i_s=i_1+i_f$, $i=i_f$, $-i_1=i_2$
- $v_d=v_2-v_1=R_i(-i_1)=R_i\,i_2$
- $V_o=Av_d-R_o(-i)$
- $V_s=R_1i_s-v_d$
- $V_s=R_1i_s+R_fi_f+V_o$

Sonuç:

$$\frac{V_o}{V_s}=\left(-\frac{R_f}{R_1}\right)\frac{Ab}{1+Ab},\qquad b=\frac{R_1}{R_1+R_f}$$

Hoca bu modelin daha karmaşık olduğunu, üzerinde fazla durmayacağını söyledi.

> **Ek bilgi (derste anlatılmadı):** $A\to\infty$ iken $\frac{Ab}{1+Ab}\to1$ olur ve ifade ideal sonuç $-R_f/R_1$'e iner. Bu yüzden A çok büyük olduğu sürece gerçek op-amp ile ideal op-amp sonuçları birbirine çok yakındır.

### 10.5 Eviren kuvvetlendirici sayısal örneği

$R_f=10$ kΩ, $R_1=1$ kΩ için $A_v=-10$. Besleme $V^-=-10$ V, $V^+=+15$ V. Slayttaki tablo (ekrandan, 02:10:00):

| $V_s$ | $-10\cdot V_s$ | $V_o$ |
|---|---|---|
| 0 V | 0 V | 0 V |
| 0,5 V | −5 V | −5 V |
| 1 V | −10 V | −10 V |
| 1,1 V | −11 V < $V^-$ | −10 V (doyum) |
| −1,2 V | +12 V | +12 V |
| −1,51 V | +15,1 V > $V^+$ | +15 V (doyum) |

Giriş-çıkış grafiği çizilirse eğimi −10 olan bir doğru, uçlarda −10 V ve +15 V'ta düzleşir.

### 10.6 Evirmeyen kuvvetlendirici

$V_s$ evirmeyen girişe bağlıdır; $R_1$ eviren giriş ile toprak arasında, $R_f$ çıkış ile eviren giriş arasındadır. İkinci kabulle eviren giriş de $V_s$'dir. Akım denklemleri:

$$\frac{0-V_s}{R_1}=i_s,\qquad \frac{V_s-V_o}{R_f}=i_f,\qquad i_s=i_f$$

$$\frac{-V_s}{R_1}=\frac{V_s-V_o}{R_f}\ \Rightarrow\ \frac{R_f}{R_1}=\frac{V_o}{V_s}-1\ \Rightarrow\ \frac{V_o}{V_s}=1+\frac{R_f}{R_1}$$

Giriş evirmeyen uçtan verildiği için kazanç negatif değildir. Derste kazancı 11 olan örnekte: giriş 0 V ise çıkış 0 V, 0,5 V ise 5,5 V; 1,6 V ise 17,6 V çıkması gerekirken besleme sınırı nedeniyle 15 V'ta kalır.

### 10.7 Gerilim izleyici

Geri besleme yolunda direnç yoktur; çıkış doğrudan eviren girişe bağlıdır, giriş evirmeyen uçtadır. Evirmeyen giriş $V_s$, eviren giriş de buna eşit ve çıkışa doğrudan bağlı olduğundan $V_o=V_s$, kazanç 1'dir (birim kazançlı kuvvetlendirici). Hoca bunun bazen sinyali gürültüden korumak için kullanıldığını söyledi (ekrandan, 02:25:00).

### 10.8 Toplayıcı (summing amplifier)

Toplayıcı, birden fazla girişi olan bir eviren kuvvetlendiricidir. Slayttaki devre (ekrandan, 02:15:00):

- $V_A=1$ V, $R_A=5$ kΩ üzerinden eviren girişe
- $V_B=3$ V, $R_B=2$ kΩ üzerinden eviren girişe
- $V_C=-2$ V, $R_C=4$ kΩ üzerinden eviren girişe
- $R_f=10$ kΩ, çıkış ile eviren giriş arasında; evirmeyen giriş toprakta; besleme ±30 V

> **Hocanın vurgusu:** Toplayıcıda en sık yapılan hata giriş değerlerini doğrudan toplamaktır. Her girişin akımı ayrı yazılır ve geri besleme akımına eşitlenir.

Eviren giriş 0 V olduğundan:

$$i_f=i_A+i_B+i_C=\frac{1-0}{5\,\text{k}}+\frac{3-0}{2\,\text{k}}+\frac{-2-0}{4\,\text{k}}=0{,}2+1{,}5-0{,}5=1{,}2\ \text{mA}$$

$$i_f=\frac{0-V_o}{R_f}\ \Rightarrow\ V_o=-10\,\text{k}\Omega\cdot1{,}2\,\text{mA}=-12\ \text{V}$$

Hoca sonucu −12 V olarak verdi; değer besleme sınırları içinde kalır.

> **Ders sonrası not:** Hoca üçüncü akımı yazarken "2 eksi 0 bölü 4K" dedi; slaytta $V_C=-2$ V'tur ve −12 V sonucu da bu değerle elde edilir.

### 10.9 Fark alıcı (difference amplifier)

<!-- BELİRSİZ: fark alıcı slaytının karesi yok; devre değerleri altyazıdan kurulmuştur. -->

Derste anlatılan örnekte evirmeyen girişe 3 V'luk bir kaynak, 8 kΩ ve 4 kΩ'luk bir gerilim bölücü üzerinden bağlıdır; eviren girişe 2 V, 6 kΩ üzerinden gelir ve geri besleme direnci 30 kΩ'dur.

**Soru (derste sözlü, 02:17:04):** Evirmeyen girişteki gerilim kaçtır? Öğrencilerden önce 2 V, sonra 1 V cevabı geldi; doğrusu 1 V'tur:

$$V_+=3\cdot\frac{4}{8+4}=1\ \text{V}$$

Eviren giriş de 1 V olur. Eviren girişteki akım denklemi:

$$\frac{2-1}{6\,\text{k}}=\frac{1-V_o}{30\,\text{k}}\ \Rightarrow\ V_o=1-5=-4\ \text{V}$$

Hoca sonucu −4 V olarak verdi ve fark alıcıda da iki girişin doğrudan çıkarılmadığını, akımlardan gidilmesi gerektiğini vurguladı. Dirençler arasında $R_A/R_F=R_B/R_C$ eşitliği varsa çıkış $V_o=\frac{R_F}{R_A}(V_B-V_A)$ biçiminde yazılabilir; ama hoca bunu ezberlemeye gerek olmadığını, hesabın nasıl yapıldığının anlaşılmasının yeterli olduğunu söyledi.

### 10.10 Ardışık (kaskat) bağlı op-amplar

Op-amp devreleri art arda bağlanabilir. Slayttaki devre (ekrandan, 02:20:00):

- **1. kat (evirmeyen):** $V_s=2$ V evirmeyen girişte, $R_1=5$ kΩ eviren giriş ile toprak arasında, $R_{f1}=15$ kΩ.
- **2. kat (eviren):** 1. katın çıkışı $R_2=2$ kΩ üzerinden eviren girişe, $R_{f2}=8$ kΩ, evirmeyen giriş toprakta.

Çözüm:

- 1. kat kazancı: $1+15/5=4$; çıkışı $4\cdot2=8$ V (hoca slayta 8 yazdı).
- 2. kat kazancı: $-8/2=-4$; çıkış $-4\cdot8=-32$ V.
- Alternatif olarak kazançlar çarpılır: $4\cdot(-4)=-16$, $-16\cdot2\,\text{V}=-32$ V.

### 10.11 Özet

Slayttaki özet (ekrandan, 02:25:00):

| Devre | Çıkış |
|---|---|
| Eviren kuvvetlendirici | $v_{out}=-\dfrac{R_f}{R_1}v_{in}$ |
| Evirmeyen kuvvetlendirici | $v_{out}=\left(1+\dfrac{R_f}{R_1}\right)v_{in}$ |
| Gerilim izleyici (birim kazanç) | $v_{out}=v_{in}$ |

İdeal op-ampta gerilim sınırları önemsenmez; gerçek op-ampta çıkışın besleme sınırları içinde kalması beklenir. Türev ve integral alan op-amp devrelerinin bu derste ele alınmadığı belirtildi.

## Örnek Sorular

**Soru 1** (ekrandan, 01:15:00 ve 01:20:00): Şekildeki devrede 5 V kaynak, $t=2$ ms'de açılan anahtarla R1 = 1 kΩ (toprağa), R2 = 3 kΩ (seri), R3 = 12 kΩ (toprağa) ve R3'e paralel C1 = 2 µF'a bağlıdır; $V(t)=5V[1-u(t-2\,\text{ms})]$. $t>2$ ms için $V_C(t)$ ve $I_C(t)$'yi bulun.

> **Çözüm:** Kalıcı durumda C açık devredir; $V_C(2\,\text{ms})=5\cdot12/15=4$ V. Kaynak çıkınca $R_{eq}=12\,\text{k}\parallel(3\,\text{k}+1\,\text{k})=3$ kΩ, $\tau=3\,\text{k}\Omega\cdot2\,\mu\text{F}=6$ ms. $V_C(t)=4\,\text{V}\,e^{-(t-2\,\text{ms})/6\,\text{ms}}$; örneğin $V_C(4\,\text{ms})\approx2{,}87$ V. $I_C=C\,dV_C/dt\approx-1{,}33\,\text{mA}\,e^{-(t-2\,\text{ms})/6\,\text{ms}}$.

**Soru 2** (ekrandan, 01:10:00): 5 V kaynak, $t=0$'da açılan anahtar, 10 µH bobin ve 1 kΩ direnç seri bağlıdır. $t>0$ için $I_L$, $V_R$ ve $V_L$'yi bulun.

> **Çözüm:** $I_0=5\,\text{V}/1\,\text{k}\Omega=5$ mA, $\tau=10\,\mu\text{H}/1\,\text{k}\Omega=10$ ns. $I_L=5\,\text{mA}\,e^{-t/10\,\text{ns}}$, $V_R=5\,\text{V}\,e^{-t/10\,\text{ns}}$, $V_L=-5\,\text{V}\,e^{-t/10\,\text{ns}}$. Akım $5\tau=50$ ns'de söner.

**Soru 3** (ekrandan, 01:05:00): $I_1u(t-t_1)$ kaynağına paralel R ve C bağlıdır, $t_1=2$ s. 5. saniyedeki kondansatör gerilimi nasıl yazılır?

> **Çözüm:** $V_C(5\,\text{s})=RI_1\left[1-e^{-(5-2)/RC}\right]$; $t<t_1$ için $V_C=0$.

**Soru 4** (ekrandan, 02:10:00): $A_v=-10$ olan eviren kuvvetlendiricide besleme −10 V / +15 V'tur. $V_s=0;\ 0{,}5;\ 1;\ 1{,}1;\ -1{,}2;\ -1{,}51$ V için $V_o$'yu bulun.

> **Çözüm:** Sırasıyla 0 V, −5 V, −10 V, −10 V (−11 V, $V^-$ sınırında doyum), +12 V, +15 V (+15,1 V, $V^+$ sınırında doyum).

**Soru 5** (ekrandan, 02:15:00): Toplayıcıda $V_A=1$ V / 5 kΩ, $V_B=3$ V / 2 kΩ, $V_C=-2$ V / 4 kΩ, $R_f=10$ kΩ, besleme ±30 V'tur. $V_o$ kaçtır?

> **Çözüm:** $V_o=-10\,\text{k}\left(\frac{1}{5\,\text{k}}+\frac{3}{2\,\text{k}}+\frac{-2}{4\,\text{k}}\right)=-12$ V.

**Soru 6** (ekrandan, 02:20:00): İlk katı evirmeyen ($R_1=5$ kΩ, $R_{f1}=15$ kΩ, $V_s=2$ V), ikinci katı eviren ($R_2=2$ kΩ, $R_{f2}=8$ kΩ) olan kaskat devrenin çıkışı nedir?

> **Çözüm:** 1. kat çıkışı $2\cdot(1+15/5)=8$ V, 2. kat çıkışı $8\cdot(-8/2)=-32$ V. Toplam kazanç −16.

**Soru 7** (derste sözlü, 02:17:04): Fark alıcıda evirmeyen girişe 3 V, 8 kΩ–4 kΩ bölücü üzerinden; eviren girişe 2 V, 6 kΩ üzerinden bağlıdır; $R_f=30$ kΩ. Evirmeyen girişteki gerilim ve çıkış nedir? <!-- BELİRSİZ: devrenin karesi yok, değerler altyazıdan. -->

> **Çözüm:** $V_+=3\cdot4/12=1$ V. $(2-1)/6\,\text{k}=(1-V_o)/30\,\text{k}\Rightarrow V_o=-4$ V.

**Soru 8** (derste sözlü, 01:59:05): Bir karşılaştırıcıda girişlerden birinde 5 V vardır; diğer girişteki $V_s$ 0 V, 5 V ve 6 V olduğunda çıkış ne olur? (Beslemeler $V^+$ ve $V^-$.) <!-- BELİRSİZ: slaytın karesi yok; altyazıdaki cevaplara göre 5 V evirmeyen, $V_s$ eviren girişe bağlıdır. -->

> **Çözüm (derste verilen):** $V_s=0$ V iken evirmeyen giriş yüksek olduğundan çıkış $V^+$; $V_s=5$ V iken girişler eşit olduğundan hoca çıkışı 0 olarak verdi; $V_s=6$ V iken eviren giriş yüksek olduğundan çıkış $V^-$.

## Dersin Toparlaması

Bu derste birinci dereceden devreler, yani tek enerji depolayıcılı RC ve RL devreleri incelendi. Kaynaksız devrelerde depolanan enerjinin $e^{-t/\tau}$ biçiminde söndüğü (doğal cevap), kaynak devreye girdiğinde ise elemanın $1-e^{-(t-t_0)/\tau}$ biçiminde son değerine yaklaştığı (zorlanmış cevap) gösterildi. Zaman sabiti RC devresinde $RC$, RL devresinde $L/R$'dir ve R, elemanın uçlarından görülen eşdeğer dirençtir. Başlangıç ve son değerler, DC kalıcı durumda kondansatörü açık, bobini kısa devre yaparak bulunur. Basamak, darbe ve rampa fonksiyonları anahtarlı kaynakları matematiksel olarak göstermeye yarar; birden fazla kaynağın girip çıktığı devreler süperpozisyonla, zaman aralıklarına bölünerek çözülür.

Dersin ikinci bölümünde işlemsel kuvvetlendiriciye giriş yapıldı. Gerçek op-amp modeli ve tipik parametreleri verildikten sonra ideal op-ampın iki kabulü (girişlere akım girmez, giriş gerilimleri eşittir) tanıtıldı. Bu kabullerle karşılaştırıcı, eviren ve evirmeyen kuvvetlendirici, gerilim izleyici, toplayıcı, fark alıcı ve kaskat devreler KCL ile çözüldü; gerçek op-ampta çıkışın besleme gerilimleriyle sınırlandığı vurgulandı. Hoca, sonraki konularda RLC devrelerine, alternatif akım devrelerine ve rezonansa geçileceğini söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
