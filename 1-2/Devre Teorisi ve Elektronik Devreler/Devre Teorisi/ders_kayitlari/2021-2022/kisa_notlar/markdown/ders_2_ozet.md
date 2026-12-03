# Ders 2 Çalışma Özeti

## Genel Konular

- Birinci ve ikinci dereceden devrelerin sınıflandırılması
  - RL ve RC devreleri birinci dereceden, RLC devreleri ikinci dereceden devrelerdir. Devrede bir L ve bir C, ya da iki C veya iki L varsa ikinci dereceden denklem çıkar.
  - Her iki grup için iki senaryo incelenir: kaynaksız devre (yalnız başlangıç durumu var) ve kaynaklı devre (doğal çözüm ile zorlanmış çözüm) (ekrandan, 00:10:00).
  - Birinci dereceden devrede doğal çözüm $y' + Ay = 0$, zorlanmış çözüm $y' + By = C$ denklemlerinden gelir. Sağ taraftaki $C$ sabitse kaynak DC'dir; zamana bağlı kaynakta sağ taraf da zamanla değişir.
  - İkinci dereceden devrede doğal çözüm $y'' + Ay' + By = 0$, zorlanmış çözüm $y'' + Ay' + By = C$ denklemlerinden gelir (ekrandan, 01:10:00).
- Başlangıç durumu
  - Kaynaksız bir devrede başlangıç enerjisi yoksa çözüm sıfırdır (trivial çözüm). Anlamlı bir çözüm için devre $-\infty$'dan $t_0$'a kadar bir kaynakla DC şartlarda çalıştırılır, $t_0$ anında kaynak bir anahtarla çıkarılır.
  - Kondansatörde $q = Cv$, türevi $i = C\,dv_C/dt$. Bu yüzden kondansatör gerilimi süreklidir; akımı ise sıçrayabilir.
  - Bobinde $\phi = Li$, türevi $v_L = L\,di_L/dt$. Bu yüzden bobin akımı süreklidir; gerilimi sıçrayabilir.
  - DC şartlarda kondansatör açık devre, bobin kısa devre gibi davranır.
  - Birinci dereceden devrede tek koşul yeter: $v_C(t_0)$ ya da $i_L(t_0)$. İkinci dereceden devrede iki koşul gerekir: fonksiyonun ve türevinin değeri, örneğin $v(t_0) = V_0$, $v'(t_0) = V_1$ ya da $i(t_0) = I_0$, $i'(t_0) = I_1$ (ekrandan, 01:10:00).
- Kaynaksız RC devresi
  - $t_0^-$ anında kondansatör açık devre, dirençten akım geçmez: $v_C(t_0^-) = v_C(t_0^+) = V_s$ (ekrandan, 00:20:00).
  - $RC\,v_C' + v_C = 0 \Rightarrow v_C' + \frac{1}{RC}v_C = 0$. Önerilen çözüm $v_C = Ae^{\alpha(t-t_0)}$, buradan $\alpha = -\frac{1}{RC}$ ve $A = V_s$ (ekrandan, 00:25:00).
  - Sonuç: $v_C(t) = V_s\,e^{-(t-t_0)/RC}$. Akım: $i(t) = C\,dv_C/dt = -\frac{V_s}{R}e^{-(t-t_0)/RC}$.
- Kaynaklı (DC) RC devresi
  - Anahtar $t_0$'a kadar A konumunda (kaynaksız), sonra B konumunda (kaynak bağlı). $v_C(t_0^-) = v_C(t_0^+) = 0$ (ekrandan, 00:30:00).
  - $v_C' + \frac{1}{RC}v_C = \frac{V_s}{RC}$. Doğal çözüm $Ae^{-(t-t_0)/RC}$, zorlanmış çözüm sabit $S$: $0 + S/RC = V_s/RC \Rightarrow S = V_s$ (ekrandan, 00:40:00).
  - Başlangıç koşulundan $A = -V_s$. Sonuç: $v_C(t) = V_s\left(1 - e^{-(t-t_0)/RC}\right)$; $t_0$'da 0, sonsuzda $V_s$ (ekrandan, 01:00:00).
- Kaynaksız RL devresi
  - Akım kaynağı uzun süre bağlı, bobin kısa devre: $i_L(t_0^-) = i_L(t_0^+) = I_s$ (ekrandan, 00:45:00).
  - $i_L R + L\,di_L/dt = 0 \Rightarrow i_L' + \frac{R}{L}i_L = 0$, $\alpha = -\frac{R}{L}$ (ekrandan, 00:50:00).
  - Sonuç: $i_L(t) = I_s\,e^{-(t-t_0)/(L/R)}$, sonsuzda sıfır.
- Kaynaklı (DC) RL devresi
  - Hoca seri devrede akım kaynağı yerine gerilim kaynağı $V_s$ kullanmayı seçti. $i_L(t_0^-) = 0$.
  - $i_L' + \frac{R}{L}i_L = \frac{V_s}{L}$. Zorlanmış çözüm $S = V_s/R$, başlangıç koşulundan $A = -V_s/R$ (ekrandan, 01:00:00).
  - Sonuç: $i_L(t) = \frac{V_s}{R}\left(1 - e^{-(t-t_0)/(L/R)}\right)$; sonsuzda $V_s/R$.
- Özel durumlar ve tekil fonksiyonlara giriş
  - Farklı anlarda devreye giren iki kaynak süperpozisyonla çözülür: her kaynak için ayrı zorlanmış çözüm bulunup toplanır.
  - $t_0$ anında devreye giren ya da çıkan DC kaynak birim basamak fonksiyonudur. Türevi $t_0$'da bir dürtü (impuls), integrali $t_0$'dan başlayan bir rampadır (ekrandan, 01:05:00).
- Kaynaksız seri RLC devresi
  - $i_L(t_0^-) = 0$, $v_C(t_0^-) = V_s$ (ekrandan, 01:35:00).
  - $v_R + v_L + v_C = 0$, $i = C\,dv_C/dt$ ile $LC\,v_C'' + RC\,v_C' + v_C = 0 \Rightarrow v_C'' + \frac{R}{L}v_C' + \frac{1}{LC}v_C = 0$ (ekrandan, 01:40:00).
  - Karakteristik denklem $\alpha^2 + \frac{R}{L}\alpha + \frac{1}{LC} = 0$. $s = \frac{R}{2L}$, $\omega = \frac{1}{\sqrt{LC}}$ ile $\alpha_{1,2} = -s \pm \sqrt{s^2 - \omega^2}$ (ekrandan, 01:45:00).
- Üç sönüm durumu
  - $s^2 - \omega^2 > 0$: ayrık gerçek kökler, aşırı sönümlü (overdamped). $v_C = Ae^{\alpha_1(t-t_0)} + Be^{\alpha_2(t-t_0)}$.
  - $s^2 - \omega^2 = 0$: çakışık kök $\alpha = -s = -\frac{R}{2L}$, kritik sönümlü. $v_C = Ae^{\alpha(t-t_0)} + B(t-t_0)e^{\alpha(t-t_0)}$ (ekrandan, 02:00:00).
  - $s^2 - \omega^2 < 0$: eşlenik karmaşık kökler, az sönümlü (underdamped), osilasyonlu. $v_C = e^{at}(A_1\sin\omega t + A_2\cos\omega t)$ ya da $A\sin(\omega t + B)\,e^{at}$; $a$ köklerin gerçek kısmıdır (ekrandan, 02:10:00).
  - $a = 0$ ise sönümsüz sürekli osilasyon, $a < 0$ ise bir zarf içinde sönen osilasyon olur.
- Katsayıların başlangıç koşullarından bulunması
  - Aşırı sönümlü durumda $v_C(t_0) = V_s \Rightarrow A + B = V_s$; $i_L(t_0) = C\,v_C'(t_0) = 0 \Rightarrow A\alpha_1 + B\alpha_2 = 0$ (ekrandan, 02:15:00).
  - Diğer iki durumda da aynı iki koşul (değer ve türev) iki bilinmeyenli iki denklem verir.
- Kaynaksız paralel RLC devresi
  - Akım kaynağı uzun süre bağlı: bobin kısa devre, $i_L(t_0^-) = I_s$; dirençten akım geçmez, $v_C(t_0^-) = 0$ (ekrandan, 02:20:00).
  - $i_R + i_L + i_C = 0$, $v = L\,di_L/dt$ ile $i_L'' + \frac{1}{RC}i_L' + \frac{1}{LC}i_L = 0$.
  - $s = \frac{1}{2RC}$, $\omega = \frac{1}{\sqrt{LC}}$ ile kökler yine $-s \pm \sqrt{s^2 - \omega^2}$; aynı üç durum geçerlidir (ekrandan, 02:30:00 ve 02:35:00).
- Kaynaklı seri ve paralel RLC devresi
  - Seri: $v_C'' + \frac{R}{L}v_C' + \frac{1}{LC}v_C = \frac{V_s}{LC}$, $i_L(0) = 0$, $v_C(0) = 0$. Zorlanmış çözüm $S = V_s$ (ekrandan, 02:45:00).
  - Paralel: $i_L'' + A\,i_L' + B\,i_L = \frac{I_s}{LC}$ biçiminde; zorlanmış çözüm $i_L = I_s$ (ekrandan, 02:55:00).
  - Tam çözüm = (köklere göre seçilen doğal çözüm) + (zorlanmış çözüm). $A$ ve $B$ iki başlangıç koşulundan bulunur.

## Hocanın Özellikle Vurguladığı Kısımlar

- Çözüm yöntemi her devre için aynı
  - Önce başlangıç durumu DC analizle bulunur, sonra diferansiyel denklem yazılır ve en yüksek türevli terim yalnız bırakılır.
  - Türevi kendisine benzeyen fonksiyon üstel fonksiyondur. Bu yüzden doğal çözüm için $Ae^{\alpha(t-t_0)}$ önerilir.
  - Zorlanmış çözüm, $t \to \infty$ durumuna benzemelidir. DC kaynakta sabit bir değer önerilir.
- Sonucu iki uçta kontrol etmek
  - Bulunan çözüm $t = t_0$'da başlangıç koşulunu, $t \to \infty$'da DC analizden beklenen değeri vermelidir. Hoca her çözümde bu kontrolü yaptı.
- $t - t_0$ kaydırması
  - Anahtar $t_0$ anında konum değiştiriyorsa çözümlerde her $t$ yerine $t - t_0$ yazılmalıdır. Hoca bunu birkaç kez unutup düzeltti.
- Hangi büyüklük cinsinden yazılacağı
  - Seri devrede denklem kondansatör gerilimi $v_C$ cinsinden, paralel devrede bobin akımı $i_L$ cinsinden yazılır. Altta yatan yapı aynıdır: ikinci dereceden doğrusal bir diferansiyel denklem ve üç olası kök durumu.
- Bu konuların önemi
  - Hoca, bu konuların kısa sınavda ağırlıklı olacağını söyledi.

## Kısa Tekrar Notları

- Kondansatör: gerilim sürekli, DC'de açık devre. Bobin: akım sürekli, DC'de kısa devre.
- Kaynaksız RC: $v_C = V_0 e^{-(t-t_0)/RC}$. Kaynaksız RL: $i_L = I_0 e^{-(t-t_0)R/L}$.
- Kaynaklı RC (başlangıç sıfır): $v_C = V_s(1 - e^{-(t-t_0)/RC})$. Kaynaklı RL: $i_L = \frac{V_s}{R}(1 - e^{-(t-t_0)R/L})$.
- Kondansatör akımı $i_C = C\,dv_C/dt$ ile gerilimden bulunur.
- Seri RLC: $s = R/2L$. Paralel RLC: $s = 1/2RC$. İkisinde de $\omega = 1/\sqrt{LC}$.
- $s > \omega$: aşırı sönümlü; $s = \omega$: kritik sönümlü ($te^{\alpha t}$ terimi eklenir); $s < \omega$: az sönümlü (osilasyon).
- İkinci dereceden devrede iki başlangıç koşulu gerekir: fonksiyonun ve türevinin $t_0$'daki değeri.
- Kaynaklı devre: tam çözüm = doğal + zorlanmış; katsayılar tam çözüme başlangıç koşulları uygulanarak bulunur.
- Birim basamağın türevi dürtü, integrali rampadır.

## Detaylı Açıklamalar

- Kaynaksız RC devresinin çözümü. $-\infty$'dan $t_0$'a kadar $V_s$ kaynağı, $R$ ve $C$ seri bağlıdır. Kondansatör DC'de açık devre olduğu için akım akmaz, Kirchhoff gerilim yasasından $v_C(t_0^-) = V_s$ çıkar. $t_0$ anında anahtar kaynağı çıkarır ve $R$ ile $C$ kendi aralarında kapalı bir çevre oluşturur. Çevre denklemi $v_R + v_C = 0$, akım $i = C\,dv_C/dt$ olduğundan $RC\,v_C' + v_C = 0$ olur. $Ae^{\alpha(t-t_0)}$ önerisi yerine konunca $Ae^{\alpha(t-t_0)}(\alpha + 1/RC) = 0$ elde edilir. $A = 0$ trivial çözümdür, üstel terim sıfır olamaz; o halde $\alpha = -1/RC$. $t = t_0$'da $v_C = A = V_s$. Sonuç $v_C(t) = V_s e^{-(t-t_0)/RC}$; $t \to \infty$'da sıfıra gider, yani kondansatör direnç üzerinden boşalır.
- Kaynaklı RC devresinin çözümü. Anahtar önce kaynaksız konumdadır, bu yüzden $v_C(t_0) = 0$. $t_0$'dan sonra çevre denklemi $-V_s + iR + v_C = 0$, yani $v_C' + \frac{1}{RC}v_C = \frac{V_s}{RC}$. Sağ taraf sıfır olmadığı için çözüm iki parçaya ayrılır. Doğal çözüm, sağ taraf sıfır alınarak bulunur: $Ae^{-(t-t_0)/RC}$. Zorlanmış çözüm için $t \to \infty$'da kondansatör gerilimi $V_s$'ye gideceğinden sabit $S$ önerilir; türevi sıfır olduğundan $S/RC = V_s/RC$, $S = V_s$. Tam çözüm $Ae^{-(t-t_0)/RC} + V_s$; $t_0$'da sıfır olması için $A = -V_s$. Sonuç $v_C = V_s(1 - e^{-(t-t_0)/RC})$: gerilim sıfırdan başlayıp üstel olarak $V_s$'ye asimptotik yaklaşır.
- RL devreleri aynı yolu izler. Kaynaksız RL'de bobin akımı başlangıçta $I_s$'dir ve direnç üzerinden $e^{-(t-t_0)R/L}$ ile söner. Kaynaklı RL'de bobin akımı sıfırdan başlayıp $V_s/R$'ye yaklaşır; sonsuzda bobin kısa devre olduğundan akım yalnız direnç tarafından sınırlanır.
- İkinci dereceden denklemin üç durumu. Seri RLC'de $Ae^{\alpha(t-t_0)}$ önerisi $\alpha^2 + \frac{R}{L}\alpha + \frac{1}{LC} = 0$ karakteristik denklemini verir. İki kök çıkar; her biri ayrı bir çözümdür ve doğrusallık nedeniyle toplamları da çözümdür. Kökler eşit çıkarsa iki bağımsız fonksiyon gerektiği için ikinci terim $t$ ile çarpılır; hoca $Bte^{\alpha t}$ teriminin denklemi sağladığını, $\alpha = -R/2L$ ve $\omega^2 = s^2$ bağıntılarını kullanarak gösterdi. Kökler karmaşıksa Euler bağıntısı ($e^{i\theta} = \cos\theta + i\sin\theta$, kutupsal gösterim $re^{i\theta}$) ile çözüm sinüs ve kosinüs terimlerine dönüşür; gerçek kısım sönüm zarfını belirler.
- Paralel RLC'de gerilimler eşit, akımların toplamı sıfırdır. Her akım $i_L$ cinsinden yazılır: $i_R = \frac{L}{R}i_L'$, $i_C = LC\,i_L''$. Böylece $i_L'' + \frac{1}{RC}i_L' + \frac{1}{LC}i_L = 0$ elde edilir. Seri devredeki $s = R/2L$ yerine burada $s = 1/2RC$ gelir; geri kalan her şey aynıdır.

> **Ders sonrası not:** Hoca paralel RLC özetinde (02:32:21) $s^2 - \omega^2 < 0$ durumuna bir an "over-damped" dedi; doğrusu az sönümlü (underdamped) durumdur. Hoca aynı sınıflandırmayı 02:05:17'de doğru vermişti.

> **Ders sonrası not:** Az sönümlü durumda sinüs ve kosinüsün açısal frekansı $\omega = 1/\sqrt{LC}$ değil, sönümlü frekans $\omega_d = \sqrt{\omega^2 - s^2}$'dir. Hoca ders sonunda slayttaki $\omega_d = \sqrt{\omega_0^2 - \alpha^2}$ bağıntısını gösterdi (02:58:04). Tahtadaki çözümlerde $\omega$ simgesi bu anlamda okunmalıdır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
