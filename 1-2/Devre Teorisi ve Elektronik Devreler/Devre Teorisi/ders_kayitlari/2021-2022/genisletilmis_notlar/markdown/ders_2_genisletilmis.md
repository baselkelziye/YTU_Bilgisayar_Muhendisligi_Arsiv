# Ders 2 Genişletilmiş Notu: RL, RC ve RLC Devrelerinin Zaman Domeninde Çözümü

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Genel Çerçeve: Birinci ve İkinci Dereceden Devreler
- 2. Başlangıç Durumu ve Süreklilik
- 3. Kaynaksız RC Devresi
- 4. Kaynaklı (DC) RC Devresi
- 5. Kondansatör Akımının Bulunması
- 6. Kaynaksız RL Devresi
- 7. Kaynaklı (DC) RL Devresi
- 8. Özel Durumlar: Süperpozisyon ve Tekil Fonksiyonlara Giriş
- 9. Kaynaksız Seri RLC Devresi
- 10. Üç Sönüm Durumu
- 11. Katsayıların Başlangıç Koşullarından Bulunması
- 12. Kaynaksız Paralel RLC Devresi
- 13. Kaynaklı Seri ve Paralel RLC Devreleri
- Örnek Sorular
- Dersin Toparlaması

## 1. Genel Çerçeve: Birinci ve İkinci Dereceden Devreler

Bu dersin konusu RL, RC ve RLC devreleridir. Bu devreleri yalnız dirençten oluşan devrelerden ayıran şey şudur: ilgilenilen devre değişkeni (bir akım ya da gerilim) ile onun türevi birbirine doğrusal olarak bağlıdır. Devre denklemleri yazıldığında, fonksiyon ile türevlerinin doğrusal bir toplamının sıfıra ya da bir kaynak değerine eşit olduğu bir diferansiyel denklem çıkar.

Hoca dersin başında tahtaya bütün senaryoları özetleyen bir şema çizdi (ekrandan, 00:10:00; tamamlanmış hali ekrandan, 01:10:00). Bu şema metin olarak şöyledir:

```text
1. dereceden devreler (RL, RC)
 ├─ Kaynak olmayan → Başlangıç durumu → Doğal çözüm
 │                    y = f(t),  y' + A·y = 0
 └─ Kaynaklı ──────┬─ Doğal çözüm
                   └─ Zorlanmış çözüm:  y' + B·y = C  (C sabit → DC kaynak)

2. dereceden devreler (RLC)
 ├─ Kaynaksız → Başlangıç durumu → Seri RLC / Paralel RLC  (Doğal çözüm)
 │               v(t0) = V0, v'(t0) = V1   veya   i(t0) = I0, i'(t0) = I1
 └─ Kaynaklı RLC ─┬─ Doğal çözüm
                  └─ Zorlanmış çözüm:  y'' + A·y' + B·y = C
```

Birinci dereceden devrelerde önce kaynaksız durum incelenir. Kaynaksız bir devrede akım ve gerilimlerin sıfırdan farklı olabilmesi için bir başlangıç durumu olmalıdır. Bu durumda değerler belirli bir başlangıç değerinden üstel olarak azalarak söner. Kaynaksız devrenin çözümü aslında doğal çözümdür: $y' + Ay = 0$ biçimindeki denklemin çözümü.

Kaynaklı devrelerde çözüm iki parçaya ayrılır: doğal çözüm ve zorlanmış çözüm. $t = 0$ anından itibaren devreye bir kaynak etki ediyorsa denklem $y' + By = C$ biçimini alır. $C$'nin sabit olması kaynağın DC olduğunu gösterir. Kaynak zamana bağlıysa sağ taraf da zamanla değişir.

İkinci dereceden RLC devrelerinde de önce kaynaksız devreler (seri ve paralel RLC), sonra kaynaklı devreler incelenir. Doğal çözüm $y'' + Ay' + By = 0$, zorlanmış çözüm $y'' + Ay' + By = C$ denkleminden gelir. Kaynaklı devrede önce sağ taraf sıfır alınıp bir çözüm bulunur, sonra kaynağın tipine göre bir çözüm önerilir ve ikisi toplanır. Zorlanmış çözüm, $t \to \infty$'da devrenin ulaştığı duruma benzemelidir.

Hoca ayrıca ikinci dereceden devreden neyin kastedildiğini açıkladı: devrede bir L ve bir C elemanı, ya da iki C veya iki L elemanı varsa ikinci dereceden bir denklem çıkar.

## 2. Başlangıç Durumu ve Süreklilik

### 2.1 Başlangıç durumunun oluşturulması

Kaynaksız bir RLC devresinde başlangıç değerleri yoksa çözüm sıfırdır; buna trivial çözüm denir. Anlamlı bir çözüm için başlangıç durumu şöyle oluşturulur: devrede $-\infty$'dan $t = t_0$'a kadar bir kaynak vardır ve devreye sonsuz süre etki eder. $t_0$ anında bu kaynak bir anahtarla (ya da başka bir yolla) devreden çıkarılır. Böylece bir başlangıç koşulu oluşur. Bu koşulu bulmak için devrenin DC şartlardaki davranışı incelenir.

Birinci dereceden devrede başlangıç durumu tek bir değerdir, örneğin $i(t_0) = I_0$. İkinci dereceden devrede ise iki değer gerekir (ekrandan, 01:10:00):

- Gerilim cinsinden: $v(t_0) = V_0$ ve $v'(t_0) = V_1$,
- ya da akım cinsinden: $i(t_0) = I_0$ ve $i'(t_0) = I_1$.

Türevin illa $t_0$ anında bilinmesi gerekmez; başka bir $t_1$ anındaki türev de iş görür. Hoca bunu doğrusal denklem sistemlerine benzetti: iki bilinmeyen varsa iki denklem gerekir. İkinci dereceden diferansiyel denklemde de iki bilinmeyen katsayı olduğundan, fonksiyonun ve türevinin belirli anlardaki değerleri bilinmelidir.

### 2.2 Kondansatör ve bobinde süreklilik

Hoca tahtaya iki tanım bağıntısını yazdı (ekrandan, 01:10:00).

Kondansatör için yük $q = C\,v$'dir. İki tarafın türevi alınınca:

$$i_C = C\,\frac{dv_C}{dt}$$

Denklemde gerilimin türevi bulunduğuna göre kondansatör gerilimi sürekli olmalıdır. Akımda ise anahtarlama anlarında sıçramalar olabilir. Bu yüzden kondansatörde başlangıç koşulu gerilim üzerinden kurulur.

Bobin için manyetik akı $\phi = L\,i$'dir. İki tarafın türevi alınınca:

$$v_L = L\,\frac{di_L}{dt}$$

Burada akımın türevi alındığı için bobin akımı sürekli olmalıdır, sıçrama gösteremez. Gerilimde ise anlık sıçramalar olabilir. Bu yüzden bobinde başlangıç koşulu akım üzerinden kurulur.

DC şartlarda kondansatör açık devre, bobin kısa devre gibi davranır. Başlangıç değerleri bu eşdeğerlerle hesaplanır.

## 3. Kaynaksız RC Devresi

### 3.1 Devre ve başlangıç koşulu

Devre şöyledir (ekrandan, 00:20:00):

- Bir $V_s$ gerilim kaynağı, bir anahtar, bir $R$ direnci ve bir $C$ kondansatörü seri bir çevre oluşturur.
- $t = -\infty \ldots t_0$ arasında anahtar kaynağı devreye bağlar.
- $t = t_0$ anında anahtar konum değiştirir; kaynak çıkar ve geriye yalnız $R$ ile $C$'den oluşan kapalı bir çevre kalır.

Hoca öğrencilere $t_0^-$ anındaki kondansatör gerilimini sordu; doğru cevap sohbetten geldi: $V_s$. Gerekçesi şudur: devre $-\infty$'dan beri DC şartlarda çalıştığından kondansatör açık devre gibidir. Bu yüzden $R$'den akım geçmez ve direncin gerilimi sıfırdır. Kirchhoff gerilim yasası $-V_s + 0 + v_C = 0$ verir:

$$v_C(t_0^-) = V_s$$

Kondansatör gerilimi sürekli olduğundan anahtar konum değiştirdikten hemen sonra da $v_C(t_0^+) = V_s$ olur.

### 3.2 Diferansiyel denklem

$t \geq t_0$ için Kirchhoff gerilim yasası $v_R + v_C = 0$'dır. İki elemandan aynı akım geçer: $v_R = i_R R$. Kondansatör akımı $i_C = C\,dv_C/dt$'dir ve tek bir kol olduğu için $i_R = i_C$. Yerine yazılınca (ekrandan, 00:25:00):

$$RC\,\frac{dv_C}{dt} + v_C = 0$$

Hoca en yüksek türevli terimi yalnız bırakmayı kural olarak koydu:

$$v_C' + \frac{1}{RC}\,v_C = 0$$

### 3.3 Çözüm önerisi

Aranan fonksiyonun türevi, kendisiyle doğrusal olarak bağlıdır. Başka bir deyişle türevi alındığında kendisine benzeyen bir fonksiyon aranır; bu üstel fonksiyondur. Anahtar $t_0$ anında konum değiştirdiği için öneri:

$$v_C(t) = A\,e^{\alpha(t-t_0)}$$

Önerinin doğru olup olmadığı yerine konarak anlaşılır; $\alpha$ ve $A$ bulunabiliyorsa öneri denklemi sağlıyor demektir:

$$A\alpha\,e^{\alpha(t-t_0)} + \frac{1}{RC}\,A\,e^{\alpha(t-t_0)} = 0 \;\Rightarrow\; A\,e^{\alpha(t-t_0)}\left(\alpha + \frac{1}{RC}\right) = 0$$

$A = 0$ olursa $v_C = 0$ olur; bu her zaman bir çözümdür ama aranan çözüm değildir (trivial çözüm). Üstel terim sıfır olamaz. Geriye tek seçenek kalır:

$$\alpha = -\frac{1}{RC}$$

### 3.4 Katsayının bulunması ve kontrol

$\alpha$, devredeki $R$ ve $C$'den bulundu. Büyük $A$ ise başlangıç koşulundan bulunur. $t = t_0$ konunca üstel terim $e^0 = 1$ olur ve $v_C(t_0) = A = V_s$ (ekrandan, 00:25:00). Sonuç:

$$v_C(t) = V_s\,e^{-(t-t_0)/RC}$$

Hoca çözümü iki uçta kontrol etti. $t = t_0$'da $v_C = V_s$; başlangıç koşulu sağlanır. $t \to \infty$'da $e^{-\infty} = 1/e^{\infty} \to 0$, yani $v_C \to 0$. Bu beklenen davranıştır: kondansatör $V_s$ değerinden başlar ve direnç üzerinden boşala boşala sıfıra gider.

## 4. Kaynaklı (DC) RC Devresi

### 4.1 Devre ve başlangıç koşulu

Bu kez durum tersinedir (ekrandan, 00:30:00):

- $V_s$ kaynağı, A ve B konumlu bir anahtar, $R$ ve $C$ vardır.
- $t = -\infty \ldots t_0$: anahtar A konumundadır; $R$ ve $C$ kaynaksız bir çevre oluşturur.
- $t \geq t_0$: anahtar B konumuna geçer; $V_s$, $R$ ve $C$ seri bağlanır.

Hoca $t_0^-$ anındaki kondansatör gerilimini sordu. Kaynaksız çevre sonsuz süre çalıştığı için, başlangıçta bir yük olsa bile kondansatör boşalmıştır:

$$v_C(t_0^-) = v_C(t_0^+) = 0$$

Bir uç değer daha bilinir: $t \to \infty$'da kondansatör yeniden açık devre olur ve $v_C(\infty) = V_s$.

### 4.2 Diferansiyel denklem

Kaynağın eksi ucundan girilerek Kirchhoff gerilim yasası yazılır: $-V_s + v_R + v_C = 0$, yani $-V_s + iR + v_C = 0$. Seri bağlı oldukları için $i = i_C = C\,dv_C/dt$. $V_s$ karşı tarafa atılınca:

$$RC\,v_C' + v_C = V_s \;\Rightarrow\; v_C' + \frac{1}{RC}\,v_C = \frac{V_s}{RC}$$

Bu bir zorlanmış çözüm durumudur: $v_C$'nin türevi ve kendisi bir sabite eşittir. $V_s$ DC kaynak olduğu ve $R$, $C$ sabit olduğu için sağ taraf sabittir.

### 4.3 Doğal ve zorlanmış çözüm

Sağ taraf sıfır olmadığında denklem ikiye ayrılarak çözülür (ekrandan, 00:40:00).

**Doğal çözüm:** Sağ taraf sıfır alınır: $v_C' + \frac{1}{RC}v_C = 0$. Bu, kaynaksız durumun aynısıdır; öneri $Ae^{\alpha(t-t_0)}$ yine $\alpha = -1/RC$ verir:

$$v_{C,n}(t) = A\,e^{-(t-t_0)/RC}$$

Bu adım büyük $A$ hakkında bilgi vermez; $A$ en sonda başlangıç koşulundan bulunur.

**Zorlanmış çözüm:** $t \to \infty$'da $v_C$, $V_s$'ye gitmelidir; yani kaynağa benzeyen bir çözüm önerilir. Hoca bunun için sabit bir $S$ önerdi: $v_C(t) = S$. Asıl denklemde yerine konunca türev sıfırdır:

$$0 + \frac{S}{RC} = \frac{V_s}{RC} \;\Rightarrow\; S = V_s$$

### 4.4 Tam çözüm

Tam çözüm iki parçanın toplamıdır:

$$v_C(t) = A\,e^{-(t-t_0)/RC} + V_s$$

Başlangıç koşulu $v_C(t_0) = 0$ uygulanınca $A + V_s = 0$, yani $A = -V_s$. Yerine konup $V_s$ parantezine alınınca (ekrandan, 01:00:00):

$$v_C(t) = V_s - V_s\,e^{-(t-t_0)/RC} = V_s\left(1 - e^{-(t-t_0)/RC}\right)$$

Kontrol: $t = t_0$'da $1 - 1 = 0$, yani $v_C = 0$; başlangıç koşulu sağlanır. $t \to \infty$'da $1 - 0 = 1$, yani $v_C = V_s$; DC analizden beklenen değer çıkar. Mantık olarak da devreye kaynak verildiği anda gerilim sıfırdan başlayıp üstel olarak $V_s$'ye asimptotik yaklaşmalıdır.

### 4.5 İzlenen yolun özeti

Hoca adımları şöyle özetledi:

- Başlangıç durumu bulunur; sonsuz durum için kaynağın baskın (zorlayıcı) çözüm olduğu görülür.
- Diferansiyel denklem yazılır: bir fonksiyonun türevi artı kendisi eşittir bir sabit.
- Homojen denklem (sağ taraf sıfır) için, hiç kaynak olmasaydı $R$ ve $C$'nin doğal davranışını veren üstel çözüm önerilir ve $\alpha = -1/RC$ bulunur.
- Zorlanmış çözüme benzeyen (burada sabit) bir öneri asıl denklemde yerine konur ve $S = V_s$ bulunur.
- İki çözüm toplanır. Bilinmeyen tek katsayı $A$, başlangıç koşulundan bulunur.
- Çözüm iki uç durumda ($t_0$ ve sonsuz) kontrol edilir.

## 5. Kondansatör Akımının Bulunması

Hoca öğrencilere, kaynaksız RC devresinde kondansatör gerilimi bulunduktan sonra ana kol akımının nasıl bulunacağını sordu. Kondansatörün tanım bağıntısından $i_C(t) = C\,dv_C/dt$'dir; gerilimin türevi alınıp $C$ ile çarpılırsa akım bulunur:

$$i(t) = C\cdot V_s\left(-\frac{1}{RC}\right)e^{-(t-t_0)/RC} = -\frac{V_s}{R}\,e^{-(t-t_0)/RC}$$

$C$'ler sadeleşir. Eksi işaret, akımın kondansatörü dolduran yönün tersine aktığını (kondansatörün boşaldığını) gösterir.

Aynı yol kaynaklı devre için de izlenir: $i_C(t) = C\,dv_C/dt$. Hoca bu türevi derste yazmadı; işlem şöyle sonuçlanır (ara adım eklendi):

$$i(t) = C\,\frac{d}{dt}\left[V_s\left(1 - e^{-(t-t_0)/RC}\right)\right] = \frac{V_s}{R}\,e^{-(t-t_0)/RC}$$

Böylece RC devreleri için şemadaki iki kol (kaynaksız ve kaynaklı) tamamlanmış oldu.

## 6. Kaynaksız RL Devresi

### 6.1 Devre ve başlangıç koşulu

RL devresinde başlangıç durumu, bobinin bir akım üzerinden depoladığı enerjidir; bu enerji daha sonra direnç üzerinden harcanır. Devre şöyledir (ekrandan, 00:45:00):

- Bir $I_s$ akım kaynağı, bir anahtar, bir $R$ direnci ve bir $L$ bobini.
- $t = -\infty \ldots t_0$: anahtar A konumunda, kaynak devrede.
- $t \geq t_0$: anahtar B konumunda; kaynak çıkar, $R$ ve $L$ kaynaksız bir çevre oluşturur.

Hoca DC şartlarda bobinin nasıl davrandığını sordu; cevap sohbetten geldi: kısa devre. Bu kolda akan akım kaynak akımına eşittir. Bobin akımı sürekli olduğu için:

$$i_L(t_0^-) = i_L(t_0^+) = I_s$$

### 6.2 Denklem ve çözüm

$t \geq t_0$ için tek bir ana kol akımı vardır: $i_R = i_L$. Kirchhoff gerilim yasası $v_R + v_L = 0$, $v_R = i_L R$, $v_L = L\,di_L/dt$ (ekrandan, 00:50:00):

$$i_L R + L\,\frac{di_L}{dt} = 0 \;\Rightarrow\; i_L' + \frac{R}{L}\,i_L = 0$$

RC devresinde denklem kondansatör gerilimi cinsinden çıkmıştı; burada bobin akımı cinsinden çıkar. Öneri $i_L(t) = A\,e^{\alpha(t-t_0)}$ yerine konunca:

$$A\,e^{\alpha(t-t_0)}\left(\alpha + \frac{R}{L}\right) = 0 \;\Rightarrow\; \alpha = -\frac{R}{L}$$

Başlangıç koşulundan $A = I_s$. Sonuç:

$$i_L(t) = I_s\,e^{-(t-t_0)/(L/R)}$$

Hoca üstelin paydasını önce $R/L$ yazdı; sohbetten gelen uyarı üzerine düzeltti: $\alpha = -R/L$ olduğuna göre paydada $1/|\alpha| = L/R$ bulunur. Kontrol: $t_0$'da $e^0 = 1$, $i_L = I_s$. $t \to \infty$'da $e^{-\infty} \to 0$; bobin enerjisini harcar ve akım sıfıra gider.

## 7. Kaynaklı (DC) RL Devresi

### 7.1 Devre ve kaynak seçimi

Hoca önce seri bir devreye akım kaynağı çizdi, sonra seri devrede gerilim kaynağıyla ilerlemenin daha uygun olduğunu söyleyip kaynağı $V_s$ gerilim kaynağıyla değiştirdi. $R$ ve $L$ paralel çizilseydi akım kaynağıyla ilerlemek daha pratik olurdu.

- $t = -\infty \ldots t_0$: anahtar A konumunda; $R$ ve $L$ kaynaksız bir çevrededir. Bobinde enerji olsa bile sonsuz süre boyunca dirençte harcanır: $i_L(t_0^-) = 0$.
- $t \geq t_0$: anahtar B konumunda; $V_s$, $R$ ve $L$ seri bağlıdır.

### 7.2 Denklem

Kaynağın eksi ucundan girilerek: $-V_s + v_R + v_L = 0$, $v_R = iR$, $v_L = L\,di_L/dt$, $i_L = i_R$. Her taraf $L$'ye bölünür (ekrandan, 01:00:00):

$$i_L' + \frac{R}{L}\,i_L = \frac{V_s}{L}$$

### 7.3 Doğal ve zorlanmış çözüm

**Doğal çözüm:** $i_L' + \frac{R}{L}i_L = 0$; öneri $Ae^{\alpha(t-t_0)}$, sonuç $\alpha = -R/L$:

$$i_{L,n}(t) = A\,e^{-(t-t_0)/(L/R)}$$

**Zorlanmış çözüm:** Sabit öneri $i_L = S$ yerine konunca türev sıfırdır: $\frac{R}{L}S = \frac{V_s}{L}$, yani:

$$S = \frac{V_s}{R}$$

Hoca bu adımda bir an "$S = V_s/L$" dedi, sonra $L$'lerin sadeleştiğini ve sonucun $V_s/R$ olduğunu belirtti.

### 7.4 Tam çözüm ve kontrol

$$i_L(t) = A\,e^{-(t-t_0)/(L/R)} + \frac{V_s}{R}$$

$i_L(t_0) = 0$ koşulundan $A + V_s/R = 0$, yani $A = -V_s/R$:

$$i_L(t) = \frac{V_s}{R}\left(1 - e^{-(t-t_0)/(L/R)}\right)$$

Kontrol: $t_0$'da $1 - 1 = 0$. $t \to \infty$'da bobin kısa devre gibi çalışır ve devrede yalnız kaynak ile direnç kalır; beklenen akım $V_s/R$'dir. Çözümde $t \to \infty$ konunca $1 - 0 = 1$ ve $i_L = V_s/R$ çıkar.

## 8. Özel Durumlar: Süperpozisyon ve Tekil Fonksiyonlara Giriş

### 8.1 Birden fazla kaynak

Devrede farklı anlarda devreye giren iki kaynak olabilir; biri $t_0$, diğeri $t_1$ anında. Bu durumda süperpozisyon kullanılır: önce yalnız birinci kaynak devredeyken zorlanmış çözüm bulunur, sonra yalnız ikinci kaynak devredeyken. İki zorlanmış çözümün toplamı nihai çözümü verir.

### 8.2 Birim basamak, dürtü ve rampa

Bu derste devreye verilen kaynaklar aslında belirli bir anda değer alan ya da değerini kaybeden fonksiyonlardır (ekrandan, 01:05:00):

- $t_0$ anına kadar sıfır olup $t_0$'da $V_s$'ye çıkan gerilim,
- uzun süre $V_s$ değerinde olup $t_0$'da sıfıra inen gerilim.

Bu tür fonksiyonlara birim basamak fonksiyonu (unit step function) denir. Süreksizlikleri vardır ve türevleri alındığında sonsuz değerler oluşabilir; yine de diferansiyel denklem yaklaşımında kullanılabilirler.

- Yükselen basamağın türevi $t_0$ anında yukarı yönlü bir dürtüdür (impuls); ok işaretiyle gösterilir. İnen basamağın türevi $t_0$'da aşağı yönlü bir dürtüdür.
- Yükselen basamağın integrali $t_0$'dan itibaren doğrusal artan bir rampa fonksiyonudur. İnen basamağın integrali $-\infty$'dan beri artar ve $t_0$'dan sonra sabit kalır.

Hoca bu konuya "tekil fonksiyonlar" (singularity functions) başlığıyla daha sonra ayrıca döneceğini söyleyerek parantezi açık bıraktı. Bu derste kapatılmadı.

> **Hocanın vurgusu:** Buraya kadarki konular (kaynaksız ve kaynaklı RL ve RC devreleri) önemlidir; hoca kısa sınavın büyük olasılıkla bu konular ağırlıklı olacağını söyledi.

## 9. Kaynaksız Seri RLC Devresi

### 9.1 Genelleme

Aradan sonra hoca, incelenen devrelerin RL, RC ve RLC devrelerinin özel ve basit halleri olduğunu hatırlattı. Aynı yöntem her karmaşıklıktaki devreye genişletilebilir: karmaşık devre DC şartlarda çözülür, C elemanları için gerilim, L elemanları için akım değerleri hesaplanır. İkinci dereceden devrelerde ilgilenilen büyüklüğün hem belirli bir andaki değeri hem de türevinin değeri gerekir.

### 9.2 Devre ve başlangıç koşulları

Devre şöyledir (ekrandan, 01:35:00):

- $V_s$ kaynağı, A ve B konumlu bir anahtar, seri bağlı $R$, $L$ ve $C$.
- $-\infty < t < t_0$: anahtar A'da, kaynak devrede.
- $t \geq t_0$: anahtar B'de; kaynak çıkar ve $R$, $L$, $C$ kaynaksız bir seri çevre oluşturur.

Kaynak çıktıktan sonra akım ve gerilim değişimleri, bobinin ve kondansatörün depoladığı enerjiden gelir. Bu enerji direnç üzerinden harcanır.

A konumunda bobin kısa devre, kondansatör açık devredir. Hoca iki başlangıç koşulunu sordu; birincisinin cevabı sohbetten hemen geldi:

- Açık devre nedeniyle akım akmaz: $i_L(t_0^-) = 0$.
- Akım olmadığından $v_R = 0$; bobin gerilimi akımın türevinden geldiği için o da sıfırdır. Bütün gerilim kondansatördedir: $v_C(t_0^-) = V_s$.

### 9.3 Diferansiyel denklem

$t \geq t_0$ için ana kol akımı $i = i_R = i_L = i_C$ ve $v_R + v_L + v_C = 0$'dır. Hoca önce denklemi akım cinsinden yazdı (ekrandan, 01:35:00):

$$i_R R + L\,\frac{di_L}{dt} + \frac{1}{C}\int i_C\,dt = 0$$

Buradaki son terim $\int i_C\,dt = q_C = C\,v_C$ bağıntısından gelir. Ardından gerilim cinsinden yazmanın daha iyi olacağına karar verdi:

- $v_R = i_R R = RC\,v_C'$, çünkü $i_R = i_C = C\,dv_C/dt$.
- $v_L = L\,di_L/dt$; $i_L = i_C = C\,dv_C/dt$ olduğundan $v_L = LC\,v_C''$.

Sonuç (ekrandan, 01:40:00):

$$LC\,v_C'' + RC\,v_C' + v_C = 0$$

En yüksek türevli terimi yalnız bırakmak için her taraf $LC$'ye bölünür. Hoca burada önce yanlışlıkla $RC$'ye böldü, slayttaki denklemle karşılaştırınca düzeltti:

$$v_C'' + \frac{R}{L}\,v_C' + \frac{1}{LC}\,v_C = 0$$

Slaytta aynı denklem, örnek bir seri devre ($R = 2\,\mathrm{k}\Omega$, $L = 10\,\mu\mathrm{H}$, $C = 3\,\mu\mathrm{F}$) üzerinde "ikinci dereceden diferansiyel denklem" başlığıyla verilmişti (ekrandan, 02:05:00). Bu devre derste sayısal olarak çözülmedi.

### 9.4 Karakteristik denklem

Fonksiyonun ikinci türevi, birinci türevi ve kendisi sabitler üzerinden doğrusal olarak bağlıdır. Yine türevi kendisine benzeyen bir fonksiyon aranır: $v_C = A\,e^{\alpha(t-t_0)}$. İki kez türev alınınca $\alpha^2$ gelir:

$$A\alpha^2 e^{\alpha(t-t_0)} + \frac{R}{L}A\alpha\,e^{\alpha(t-t_0)} + \frac{1}{LC}A\,e^{\alpha(t-t_0)} = 0$$

$A\,e^{\alpha(t-t_0)}$ parantezine alınınca, $A = 0$ trivial çözüm ve üstel terim sıfır olamayacağı için:

$$\alpha^2 + \frac{R}{L}\,\alpha + \frac{1}{LC} = 0$$

Bu ikinci dereceden bir denklemdir ve iki kökü vardır. Kuadratik formülle (ekrandan, 01:45:00):

$$\alpha_{1,2} = \frac{-\frac{R}{L} \mp \sqrt{\frac{R^2}{L^2} - \frac{4}{LC}}}{2} = -\frac{R}{2L} \mp \sqrt{\frac{R^2}{4L^2} - \frac{1}{LC}}$$

Hoca kısaltma için iki parametre tanımladı:

$$s = \frac{R}{2L}, \qquad \omega = \frac{1}{\sqrt{LC}} \qquad\Rightarrow\qquad \alpha_{1,2} = -s \pm \sqrt{s^2 - \omega^2}$$

$R$, $L$ ve $C$ bilindiği için $s$ ve $\omega$ da bilinir.

### 9.5 Genel çözüm

Önerilen tek bir üstel vardı ama iki $\alpha$ çıktı. Yani hem $Ae^{\alpha_1 t}$ hem de $Be^{\alpha_2 t}$ denklemi sağlar; katsayıların aynı olması gerekmez. Doğrusallıktan, iki çözüm denklemi sağlıyorsa toplamları da sağlar. Bu yüzden en genel çözüm (ekrandan, 01:45:00):

$$v_C(t) = A\,e^{\left(-s + \sqrt{s^2-\omega^2}\right)t} + B\,e^{\left(-s - \sqrt{s^2-\omega^2}\right)t}$$

Hoca üstteki üsteli önce yanlış işaretle yazdı, sonra düzeltti. Burada her $t$ yerine $t - t_0$ okunmalıdır. Büyük $A$ ve $B$ başlangıç koşullarından ($i_L(t_0) = 0$, $v_C(t_0) = V_s$) bulunur. Asıl önemli olan $\alpha$'nın hangi durumda olduğudur.

## 10. Üç Sönüm Durumu

### 10.1 Ayrık gerçek kökler: aşırı sönümlü

$s^2 - \omega^2 > 0$ ise $\alpha_1$ ve $\alpha_2$ birbirinden farklı gerçek sayılardır (ekrandan, 02:15:00). Çözüm:

$$v_C(t) = A\,e^{\alpha_1(t-t_0)} + B\,e^{\alpha_2(t-t_0)}, \qquad \alpha_1, \alpha_2 \in \mathbb{R},\; \alpha_1 \neq \alpha_2$$

Bu duruma aşırı sönümlü (overdamped) denir.

### 10.2 Çakışık kök: kritik sönümlü

$s^2 - \omega^2 = 0$, yani $s = \omega$ ise iki kök eşittir:

$$\alpha_1 = \alpha_2 = \alpha = -s = -\frac{R}{2L}, \qquad \alpha \in \mathbb{R}$$

İkinci dereceden bir denklemin genel çözümünde iki farklı zaman fonksiyonu bulunmalıdır; aksi halde iki başlangıç koşulu karşılanamaz. Bu yüzden ikinci terim $t$ ile çarpılarak öneri genişletilir (ekrandan, 02:00:00):

$$v_C(t) = A\,e^{\alpha(t-t_0)} + B\,(t-t_0)\,e^{\alpha(t-t_0)}$$

Buna kritik sönümlü (critically damped) durum denir.

**Önerinin denklemi sağladığının gösterilmesi.** Hoca $Bte^{\alpha t}$ teriminin türevlerini adım adım aldı (ekrandan, 02:00:00 ve 01:55:00):

- Birinci türev: $B\left(e^{\alpha t} + t\alpha\,e^{\alpha t}\right)$
- İkinci türev: $B\left(\alpha e^{\alpha t} + \alpha e^{\alpha t} + t\alpha^2 e^{\alpha t}\right) = 2B\alpha\,e^{\alpha t} + Bt\alpha^2 e^{\alpha t}$

Bunlar $v_C'' + \frac{R}{L}v_C' + \frac{1}{LC}v_C = 0$ denkleminde yerine konup $e^{\alpha t}$ ve $te^{\alpha t}$ parantezlerine ayrılınca:

$$e^{\alpha t}\left(A\alpha^2 + 2B\alpha + \frac{R}{L}A\alpha + \frac{R}{L}B + \frac{1}{LC}A\right) + t\,e^{\alpha t}\left(B\alpha^2 + \frac{R}{L}B\alpha + \frac{1}{LC}B\right) = 0$$

Hoca hesap sırasında $\frac{1}{LC}Bte^{\alpha t}$ terimini atladığını fark edip ekledi. $te^{\alpha t}$ parantezi için $\alpha = -R/2L$ ve $\omega^2 = s^2$, yani $\frac{1}{LC} = \frac{R^2}{4L^2}$ konunca:

$$B\left(\frac{R^2}{4L^2} - \frac{R^2}{2L^2} + \frac{R^2}{4L^2}\right) = 0$$

$e^{\alpha t}$ parantezi de aynı bağıntılarla sıfır olur; hoca bu kısmı ayrıntıya girmeden geçti (ara adım eklendi): $A\left(\alpha^2 + \frac{R}{L}\alpha + \frac{1}{LC}\right) = 0$ çünkü $\alpha$ karakteristik denklemin köküdür, $B\left(2\alpha + \frac{R}{L}\right) = 0$ çünkü $\alpha = -\frac{R}{2L}$. Demek ki önerilen yapı denklemi sağlar; $e^{\alpha t}$ ile $te^{\alpha t}$ doğrusal bağımsız iki çözümdür.

### 10.3 Karmaşık eşlenik kökler: az sönümlü

$s^2 - \omega^2 < 0$ ise $\alpha_1$ ve $\alpha_2$ karmaşık sayıdır; ikinci dereceden denklemde bu kökler zaten eşlenik çıkar. Öneri şu biçimi alır (ekrandan, 02:00:00 ve 02:10:00):

$$v_C(t) = A\,e^{at}\,e^{-i\omega t} = e^{at}\left(A_1\sin\omega t + A_2\cos\omega t\right)$$

Burada $a$, köklerin gerçek kısmıdır (eşlenik oldukları için ikisinde de aynıdır). Çözümde bir sinüzoidal işaret ve bir sönüm katsayısı vardır. Hoca iki eşdeğer biçimi verdi:

$$v_C(t) = e^{at}\left(A\sin\omega t + B\cos\omega t\right) = A\sin(\omega t + B)\,e^{at}$$

İkinci biçimde sinüs ve kosinüsün katsayıları, genlik ve faz farkı olarak içeri alınmıştır. İki biçimde de iki serbest parametre vardır; çünkü iki başlangıç koşulu vardır.

**Karmaşık sayıdan sinüzoidal fonksiyona geçiş.** Hoca bir parantez açarak karmaşık düzlemi hatırlattı (ekrandan, 02:10:00). Gerçek ve sanal eksenli düzlemde birim çember üzerindeki noktalar kutupsal biçimde şöyle yazılır:

- $1 = 1\cdot e^{0\cdot i}$
- $i = 1\cdot e^{i\pi/2}$
- $-1 = 1\cdot e^{i\pi}$
- $-i = 1\cdot e^{i\,3\pi/2}$

Genel olarak bir $(x, y)$ noktası:

$$(x, y) = \sqrt{x^2 + y^2}\;e^{\,i\tan^{-1}(y/x)}$$

Genlik $r$ ve açı $\theta$ biliniyorsa $x = r\cos\theta$, $y = r\sin\theta$ olur ve:

$$z = r\cos\theta + i\,r\sin\theta$$

Yani bir genlik ile $e^{i\theta}$ çarpımı sinüs ve kosinüs cinsinden yazılabilir. Az sönümlü çözümdeki karmaşık üstel de bu yolla sinüs ve kosinüs terimlerine dönüşür.

> **Ek bilgi (derste anlatılmadı):** Bu dönüşüm Euler bağıntısına dayanır: $e^{i\theta} = \cos\theta + i\sin\theta$. Hocanın tahtada açı için kullandığı $\alpha$ simgesi, sönüm köklerindeki $\alpha$ ile karıştırılmasın diye burada $\theta$ ile yazılmıştır.

**Osilasyonun biçimi.** $e^{at}$ terimindeki $a$ sönüm katsayısıdır:

- $a = 0$ ise yalnız bir sinüzoidal işaret kalır; sönüm olmadan sürekli bir osilasyon görülür.
- $a < 0$ ise bir zarf içinde sönen bir osilasyon görülür.

Bu duruma az sönümlü (underdamped) denir.

> **Ders sonrası not:** Az sönümlü durumda sinüs ve kosinüsün açısal frekansı $\omega = 1/\sqrt{LC}$ değil, sönümlü frekans $\omega_d = \sqrt{\omega^2 - s^2}$'dir; kökler $-s \pm i\,\omega_d$ biçimindedir. Hoca tahtada aynı $\omega$ simgesini kullandı; ders sonunda slayttaki $\omega_d = \sqrt{\omega_0^2 - \alpha^2}$ bağıntısını gösterdi (02:58:04). Tahtadaki az sönümlü çözümlerde $\omega$ bu anlamda okunmalıdır.

### 10.4 Grafiklerle özet

Hoca slayttaki grafiklerle üç durumu özetledi:

- Aşırı sönümlü: ayrık gerçek kökler; cevap referans değere osilasyon yapmadan asimptotik olarak yaklaşır.
- Kritik sönümlü: çakışık kök; çözümde $te^{\alpha t}$ terimi bulunur.
- Az sönümlü: karmaşık kökler; sinüzoidal bir osilasyon vardır. Köklerin gerçek kısmı sıfırdan farklıysa osilasyon bir zarf içinde söner, sıfırsa sönümsüz sürer.

<!-- BELİRSİZ: Hoca kritik sönümlü cevabın grafiğini anlatırken (02:06:08) "referans gerilim değerinin üzerinden seyreden bir sonuç" dedi; slayttaki grafik karelerde görünmediği için bu ifade doğrulanamadı. -->

## 11. Katsayıların Başlangıç Koşullarından Bulunması

Kaynaksız seri RLC devresinin başlangıç koşulları $v_C(t_0) = V_s$ ve $i_L(t_0) = 0$ idi. Denklem $v_C$ cinsinden yazıldığı için ikinci koşul türeve çevrilir: seri devrede $i_L = i_C = C\,v_C'$, yani $v_C'(t_0) = 0$. Türev koşulunda $C$ çarpanı vardır ama sağ taraf sıfır olduğu için sadeleşir.

**Aşırı sönümlü durum** (ekrandan, 02:15:00):

- $v_C(t_0) = V_s$: üsteller $e^0 = 1$ olur, $A + B = V_s$.
- $v_C'(t_0) = 0$: türev $A\alpha_1 e^{\alpha_1(t-t_0)} + B\alpha_2 e^{\alpha_2(t-t_0)}$; $t_0$'da $A\alpha_1 + B\alpha_2 = 0$.

$\alpha_1$ ve $\alpha_2$, $R$, $L$, $C$ cinsinden bilinir. İki bilinmeyenli iki denklem çözülünce $A$ ve $B$ bulunur.

**Kritik sönümlü durum.** Hoca tahtaya kaydırmasız çözüm ($Ae^{\alpha t} + Bte^{\alpha t}$) üzerinden şu iki denklemi yazdı (ekrandan, 02:15:00):

- $A + Bt_0 = V_s$
- $A\alpha + (B + Bt_0\alpha) = 0$

$\alpha$ ve $t_0$ bilindiği için bunlar da iki bilinmeyenli iki denklemdir.

> **Ders sonrası not:** Çözüm $(t - t_0)$ kaydırmasıyla yazılırsa ($v_C = Ae^{\alpha(t-t_0)} + B(t-t_0)e^{\alpha(t-t_0)}$) $t = t_0$'da $t - t_0 = 0$ olur ve denklemler sadeleşir: $A = V_s$ ve $A\alpha + B = 0$. Hocanın denklemleri kaydırmasız yazılmış çözüme aittir; iki yol da aynı fonksiyonu verir.

**Az sönümlü durum.** Öneri $A\sin(\omega(t-t_0) + B)\,e^{a(t-t_0)}$ ise $t = t_0$'da $A\sin B = V_s$ olur. Türev alınıp $t_0$'da sıfıra eşitlenince ikinci denklem çıkar; iki denklemden $A$ ve $B$ bulunur.

## 12. Kaynaksız Paralel RLC Devresi

### 12.1 Devre ve başlangıç koşulları

Devre şöyledir (ekrandan, 02:20:00):

- Bir $I_s$ akım kaynağı, A ve B konumlu bir anahtar ve paralel bağlı $R$, $L$, $C$.
- $-\infty < t < t_0$: anahtar A'da, kaynak paralel elemanlara bağlı.
- $t \geq t_0$: anahtar B'de. Hoca anahtarın B'de boşta kalmasını istedi; B konumu kaynağı kısa devre eden bir yol oluşturmasın.

Hoca $v_C(t_0^-)$ ve $i_L(t_0^-)$ değerlerini sordu. Sohbetten "sıfır" cevabı gelince hangisinin sıfır olduğunu birlikte incelediler:

- Bobin DC'de kısa devre olduğu için $I_s$ akımının tamamı bobinden geçer: $i_L(t_0^-) = I_s$.
- Dirençten akım geçmez; gerilimi sıfırdır. Kondansatör dirence paralel olduğu için: $v_C(t_0^-) = 0$.

### 12.2 Diferansiyel denklem

$t \geq t_0$ için $R$, $L$ ve $C$ paraleldir: $v_R = v_L = v_C$. Düğümdeki akımların toplamı sıfırdır:

$$i_R + i_L + i_C = 0$$

Hoca önce denklemi $v_C$ cinsinden yazmayı düşündü, sonra $i_L$ cinsinden yazmanın daha iyi olacağına karar verdi. Bütün gerilimler $v_L = L\,di_L/dt$'ye eşittir:

- $i_R = \frac{v_R}{R} = \frac{L}{R}\,i_L'$
- $i_C = C\,\frac{dv_L}{dt} = LC\,i_L''$

Yerine yazılıp her taraf $LC$'ye bölünür:

$$i_L'' + \frac{1}{RC}\,i_L' + \frac{1}{LC}\,i_L = 0$$

Hoca bu denklemi de slaytla karşılaştırarak doğruladı.

### 12.3 Kökler

Öneri $i_L = A\,e^{\alpha(t-t_0)}$ yerine konunca (ekrandan, 02:30:00):

$$A\,e^{\alpha(t-t_0)}\left(\alpha^2 + \frac{1}{RC}\,\alpha + \frac{1}{LC}\right) = 0$$

Hoca kuadratik formülü tahtanın köşesine yazdı: $ax^2 + bx + c = 0$ için $x_{1,2} = \frac{-b \mp \sqrt{b^2 - 4ac}}{2a}$. Burada $a = 1$, $b = \frac{1}{RC}$, $c = \frac{1}{LC}$. Hoca formülü ilk yazışında hata yaptı; sohbetten gelen uyarıyla düzeltti. Doğru hali:

$$\alpha_{1,2} = \frac{-\frac{1}{RC} \mp \sqrt{\left(\frac{1}{RC}\right)^2 - \frac{4}{LC}}}{2} = -\frac{1}{2RC} \mp \sqrt{\left(\frac{1}{2RC}\right)^2 - \frac{1}{LC}}$$

Bu kez kısaltmalar:

$$s = \frac{1}{2RC}, \qquad \omega = \frac{1}{\sqrt{LC}} \qquad\Rightarrow\qquad \alpha_{1,2} = -s \pm \sqrt{s^2 - \omega^2}$$

Seri devredeki çözümün aynısıdır; yalnız $s$, $RC$'ye bağlıdır.

### 12.4 Üç durum

Aynı üç senaryo geçerlidir (ekrandan, 02:35:00):

- $s^2 - \omega^2 > 0$: $\alpha_1 \neq \alpha_2$, ikisi de gerçek. $i_L(t) = Ae^{\alpha_1(t-t_0)} + Be^{\alpha_2(t-t_0)}$.
- $s^2 - \omega^2 = 0$: $\alpha_1 = \alpha_2 = \alpha$. $i_L(t) = Ae^{\alpha(t-t_0)} + B\,t\,e^{\alpha(t-t_0)}$.
- $s^2 - \omega^2 < 0$: $\alpha_1, \alpha_2$ karmaşık, $\mathrm{Re}\{\alpha_1\} = \mathrm{Re}\{\alpha_2\}$. $i_L(t) = A\sin(\omega t + B)\,e^{at} = \left(A\sin\omega t + B\cos\omega t\right)e^{at}$.

> **Ders sonrası not:** Hoca bu özette (02:32:21) $s^2 - \omega^2 < 0$ durumuna bir an "over-damped" dedi; doğrusu az sönümlü (underdamped) durumdur. Aşırı sönümlü durum $s^2 - \omega^2 > 0$'dır. Hoca aynı sınıflandırmayı seri devre için 02:05:17'de doğru vermişti.

**Soru:** Seri ve paralel devrede mantık aynı mı? **Cevap:** Evet. İkisinde de ikinci dereceden doğrusal bir diferansiyel denklem yazılır; yalnız değişkenler farklıdır. Seri devrede formülasyon $v_C$'yi, paralel devrede bobin akımı $i_L$'yi verir. Arkadaki yapı aynıdır: iki kök vardır ve bunlar ayrık gerçek, tekrarlı ya da karmaşık eşlenik olabilir. Senaryolar iki devrede de değişmez.

## 13. Kaynaklı Seri ve Paralel RLC Devreleri

### 13.1 Genel yaklaşım

Kaynaklı RLC devrelerinde, kaynaksız devrelerde bulunan doğal çözüme bir de zorlanmış çözüm eklenir. Doğal çözüm elemanların başlangıç durumlarından ($i_L(t_0^-)$ ve $v_C(t_0^-)$) kaynaklanır ve köklerin durumuna göre üç biçimden biridir:

- Ayrık gerçek kökler: $Ae^{\alpha_1 t} + Be^{\alpha_2 t}$
- Tekrarlı kök: $Ae^{\alpha t} + Bte^{\alpha t}$
- Karmaşık eşlenik kökler: $e^{at}A\sin(\omega t + B)$

Seri devrede bu ifadeler $v_C(t)$ için, paralel devrede $i_L(t)$ için yazılır. Zorlanmış çözüm senaryosunda devre uzun süre kaynaksız çalışır ve $t_0$ anında devreye bir kaynak bağlanır. Hoca denklemler kolaylaşsın diye bu bölümde $t_0 = 0$ aldı; $t_0 \neq 0$ ise her $t$ yerine $t - t_0$ yazılmalıdır.

### 13.2 Kaynaklı seri RLC

Devre şöyledir (ekrandan, 02:45:00):

- $V_s$ kaynağı, anahtar ve seri bağlı $R$, $L$, $C$. Anahtar uzun süre boştadır, $t = 0$'da kaynağı devreye bağlar.
- Başlangıç koşulları: akım yoktur, $i_L(0) = 0$; kondansatör boşalmıştır, $v_C(0) = 0$.
- $t \to \infty$'da kondansatör açık devre olur: $i_L(\infty) = 0$, $v_C(\infty) = V_s$.

$t \geq 0$ için $v_R + v_L + v_C = V_s$ ve $i_R = i_L = i_C = i$. Bütün terimler $v_C$ cinsinden yazılır: $v_R = RC\,v_C'$, $v_L = LC\,v_C''$. Hoca hesabın ortasında bir an karıştırdı, sonra şu sonuca ulaştı:

$$RC\,v_C' + LC\,v_C'' + v_C = V_s \;\Rightarrow\; v_C'' + \frac{R}{L}\,v_C' + \frac{1}{LC}\,v_C = \frac{V_s}{LC}$$

- Doğal çözüm: sağ taraf sıfır alınır; öneri $Ae^{\alpha t}$, köklere göre üç durumdan biri.
- Zorlanmış çözüm: $t \to \infty$'da $v_C \to V_s$ olacağından sabit $S$ önerilir. İki türev de sıfır olduğundan $\frac{S}{LC} = \frac{V_s}{LC}$, yani $S = V_s$.

Tam çözüm:

$$v_C(t) = v_{C,k}(t) + V_s$$

Burada $v_{C,k}$, köklerin durumuna göre seçilen doğal çözümdür ($k = 1, 2, 3$). İçindeki $A$ ve $B$, $i_L(0) = 0$ ve $v_C(0) = 0$ koşullarından iki bilinmeyenli iki denklemle bulunur.

### 13.3 Kaynaklı paralel RLC

Devre şöyledir (ekrandan, 02:55:00):

- $I_s$ akım kaynağı, anahtar ve paralel bağlı $R$, $L$, $C$. Anahtar $-\infty$'dan $t = 0$'a kadar boşta, $t \geq 0$ için kapalıdır.
- Başlangıç koşulları: $v_C(0) = 0$ (direnç üzerinden boşalmıştır), $i_L(0) = 0$.
- $t \to \infty$'da bobin kısa devre olur: $i_L(\infty) = I_s$. Bütün akım bobinden aktığı için dirençte akım ve gerilim yoktur; paralel olduğu için $v_C(\infty) = 0$.

Düğüm denklemi $i_R + i_L + i_C = I_s$; her akım $i_L$ cinsinden yazılınca:

$$i_L'' + A_1\,i_L' + B\,i_L = \frac{I_s}{LC}$$

Hoca katsayıları ayrıca çözmedi, çünkü kaynaksız paralel devrede bulunmuşlardı ($A_1 = \frac{1}{RC}$, $B = \frac{1}{LC}$). Tahtada sağ tarafı önce $I_s$ yazdı, sonra "$/C$" ekleyerek eksik bir katsayı olabileceğini belirtti.

> **Ders sonrası not:** $i_R = \frac{L}{R}i_L'$ ve $i_C = LC\,i_L''$ yerine konup her taraf $LC$'ye bölününce sağ taraf $\frac{I_s}{LC}$ olur. Zorlanmış çözüm bundan etkilenmez: sabit öneri $S$ için $\frac{S}{LC} = \frac{I_s}{LC}$, yani $S = I_s$.

- Doğal çözüm: $i_L'' + A_1 i_L' + B i_L = 0$; öneri $A\,e^{\alpha t}$ ve aynı üç durum.
- Zorlanmış çözüm: $t \to \infty$ durumuna benzemesi için sabit $S$ önerilir; $i_L = I_s$.

Tam çözüm:

$$i_L(t) = i_{L,k}(t) + I_s$$

$A$ ve $B$ katsayıları $v_C(0) = 0$ ve $i_L(0) = 0$ koşullarından bulunur.

### 13.4 Slayttaki katsayılar

Ders sonunda hoca slayttaki özet tabloyu kısaca gösterdi:

- Birinci durumda kökler $\alpha$ ve $\omega_0$ cinsinden verilir.
- İkinci durumda (kritik sönüm) $\alpha = \omega_0$'dır; çözüm $t$ ile çarpılmış bir terim içerir.
- $\alpha < \omega_0$ ise kökler karmaşıktır; sönümlü frekans $\omega_d = \sqrt{\omega_0^2 - \alpha^2}$, $\alpha$ ise karmaşık kökün gerçek kısmıdır.

Az sönümlü çözüm, faz farkı eklenerek tek bir sinüsle de yazılabilir; iki biçim eşdeğerdir.

> **Ek bilgi (derste anlatılmadı):** Slayttaki gösterimde sönüm katsayısı $\alpha$ (seri devrede $R/2L$, paralel devrede $1/2RC$) ve rezonans frekansı $\omega_0 = 1/\sqrt{LC}$ ile yazılır; bu notta hocanın tahtadaki $s$ ve $\omega$ simgeleri kullanılmıştır. Yani tahtadaki $s$, slayttaki $\alpha$'ya; tahtadaki $\alpha_{1,2}$ kökleri ise slayttaki $s_{1,2}$ köklerine karşılık gelir.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:18:44): Kaynaksız RC devresinde anahtar $t_0$ anında konum değiştirmeden hemen önce ($t_0^-$) kondansatör gerilimi nedir? Devre: $V_s$, $R$ ve $C$ seri; $t_0$'da kaynak çıkarılıp $R$ ile $C$ kısa devre edilir (ekrandan, 00:20:00).

> **Çözüm (derste verildi):** Devre $-\infty$'dan beri DC şartlarda çalıştığı için kondansatör açık devredir; $R$'den akım geçmez. KVL: $-V_s + 0 + v_C = 0$, yani $v_C(t_0^-) = V_s$. Gerilim sürekli olduğundan $v_C(t_0^+) = V_s$.

**Soru 2** (derste sözlü, 00:23:28): $v_C = Ae^{\alpha(t-t_0)}$ önerisinde $\alpha = -1/RC$ bulunduktan sonra büyük $A$ nasıl bulunur?

> **Çözüm (derste verildi):** Başlangıç koşulundan. $t = t_0$'da $e^0 = 1$ olduğundan $v_C(t_0) = A = V_s$.

**Soru 3** (derste sözlü, 00:28:39): Anahtar $t_0$'a kadar kaynaksız (A) konumda, sonra $V_s$'ye bağlı (B) konumdaysa $v_C(t_0^-)$ nedir? (ekrandan, 00:30:00)

> **Çözüm (derste verildi):** Kaynaksız çevre sonsuz süre çalıştığı için kondansatör boşalmıştır: $v_C(t_0^-) = v_C(t_0^+) = 0$.

**Soru 4** (derste sözlü, 00:41:01): Kaynaksız RC devresinde kondansatör gerilimi $v_C(t) = V_s e^{-(t-t_0)/RC}$ bulunduktan sonra ana kol akımı nasıl bulunur?

> **Çözüm (derste verildi):** $i_C = C\,dv_C/dt$ bağıntısıyla: $i(t) = C\cdot V_s\cdot\left(-\frac{1}{RC}\right)e^{-(t-t_0)/RC} = -\frac{V_s}{R}e^{-(t-t_0)/RC}$.

**Soru 5** (derste sözlü, 00:46:04): Kaynaksız RL devresinde akım kaynağı uzun süre bağlıyken bobin DC şartlarda nasıl davranır ve $i_L(t_0)$ nedir? (ekrandan, 00:45:00)

> **Çözüm (derste verildi):** Bobin kısa devre gibi davranır; kaynak akımının tamamı bobinden geçer: $i_L(t_0^-) = i_L(t_0^+) = I_s$.

**Soru 6** (derste sözlü, 01:32:07): Kaynaksız seri RLC devresinde anahtar A konumundayken ($V_s$ bağlı) $i_L(t_0^-)$ ve $v_C(t_0^-)$ nedir? (ekrandan, 01:35:00)

> **Çözüm (derste verildi):** Kondansatör açık devre olduğundan akım akmaz: $i_L(t_0^-) = 0$. $v_R = 0$ ve $v_L = 0$ olduğundan bütün gerilim kondansatördedir: $v_C(t_0^-) = V_s$.

**Soru 7** (derste sözlü, 02:19:14): Kaynaksız paralel RLC devresinde ($I_s$ akım kaynağı uzun süre bağlı) $v_C(t_0^-)$ ve $i_L(t_0^-)$ nedir? (ekrandan, 02:20:00)

> **Çözüm (derste verildi):** Bobin kısa devre olduğundan $I_s$'nin tamamı bobinden geçer: $i_L(t_0^-) = I_s$. Dirençten akım geçmez; gerilimi sıfırdır. Kondansatör dirence paralel olduğundan $v_C(t_0^-) = 0$.

## Dersin Toparlaması

Bu derste RL, RC ve RLC devrelerinin zaman domenindeki çözümleri teorik olarak tamamlandı. Birinci dereceden devrelerde başlangıç durumu DC analizle bulundu (kondansatör açık devre, bobin kısa devre), birinci dereceden diferansiyel denklem yazıldı ve üstel bir çözüm önerildi. Kaynaksız devrede çözüm başlangıç değerinden sıfıra sönen bir üsteldir. Kaynaklı devrede doğal çözüme, $t \to \infty$ durumuna benzeyen sabit bir zorlanmış çözüm eklenir ve katsayı başlangıç koşulundan bulunur. Her sonuç $t_0$ ve sonsuz uçlarında kontrol edildi.

İkinci dereceden devrelerde seri RLC için $v_C$, paralel RLC için $i_L$ cinsinden ikinci dereceden bir denklem elde edildi. Karakteristik denklemin kökleri $-s \pm \sqrt{s^2 - \omega^2}$ biçimindedir (seri devrede $s = R/2L$, paralel devrede $s = 1/2RC$, $\omega = 1/\sqrt{LC}$). Köklerin durumuna göre üç çözüm vardır: aşırı sönümlü, kritik sönümlü ve az sönümlü. Kaynaklı RLC devrelerinde bu doğal çözümlere bir zorlanmış çözüm eklenir; iki katsayı, fonksiyonun ve türevinin başlangıç değerlerinden bulunur. Hoca birim basamak, dürtü ve rampa fonksiyonlarına (tekil fonksiyonlar) kısaca giriş yaptı ve bu konuya ayrıca döneceğini söyledi. Sonraki derste bu konularda daha karmaşık devrelerde başlangıç koşullarının nasıl bulunacağı ve diferansiyel denklemden çıkan büyüklük dışındaki bir büyüklüğün nasıl hesaplanacağı örneklerle işlenecek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
