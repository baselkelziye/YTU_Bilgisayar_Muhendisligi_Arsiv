# Ders 7 Çalışma Özeti

## Genel Konular

- Birinci dereceden devreler (RC ve RL devreleri)
  - Tek bir enerji depolayan eleman (kondansatör ya da bobin) ile direnç ya da direnç grubundan oluşan devrelerdir. Denklemleri tek türev içerdiği için birinci dereceden devre diye adlandırılır.
  - Hem bobin hem kondansatör içeren RLC devrelerinde iki kez türev alındığından ikinci dereceden devreler ortaya çıkar; bunlar sonraki konudur.
  - Birden fazla direnç varsa depolayıcı elemanın uçlarından görülen eşdeğer (Thevenin) direnç kullanılır.
- Doğal cevap (natural response, kaynaksız devre)
  - Kondansatör ya da bobin $t=0$ anından çok önce (en az $5\tau$ boyunca) bir DC kaynakla yüklenmiş, sonra kaynak devreden çıkarılmıştır. Depolanan enerji direnç üzerinden harcanarak sıfıra iner (deşarj).
  - RC devresi: $v_C(t) = V_0 e^{-t/\tau}$, $\tau = RC$ (ekrandan, 00:15:00).
  - RL devresi: $i_L(t) = I_0 e^{-t/\tau}$, $\tau = L/R$ (ekrandan, 00:25:00).
- Tekillik (singularity) fonksiyonları
  - Birim basamak $u(t)$, ötelenmiş basamak $u(t-t_0)$, birim darbe $\delta(t)$ ve rampa $r(t)$.
  - Anahtarla devreye giren ya da çıkan kaynaklar bu fonksiyonlarla yazılabilir: $V_0 u(t-t_0)$ kaynağın $t_0$ anında devreye girdiğini, $V_0[1-u(t-t_0)]$ ise $t_0$ anında devreden çıktığını gösterir.
- Zorlanmış cevap (forced / step response, şarj)
  - Bağımsız bir kaynak $t_0$ anında devreye girer ve başlangıçta boş olan elemanı yükler.
  - RC (akım kaynağı $I_1 u(t-t_0)$, paralel R ve C): $v_C(t) = RI_1\left[1-e^{-(t-t_0)/\tau}\right]$, $\tau=RC$ (ekrandan, 00:50:00).
  - RL (gerilim kaynağı $V_1 u(t-t_0)$, seri R ve L): $i_L(t) = \frac{V_1}{R}\left[1-e^{-(t-t_0)/\tau}\right]$, $\tau=L/R$ (ekrandan, 01:00:00).
- Tam cevap (complete response)
  - Biri devreye giren biri devreden çıkan iki kaynağın bulunduğu devre süperpozisyonla, zaman aralıklarına bölünerek çözülür.
- İşlemsel kuvvetlendirici (op-amp) girişi
  - Eviren (−) ve evirmeyen (+) girişler, çıkış ve iki besleme ucu; gerçek op-amp modeli ($R_i$, $R_o$, $A v_d$) ve ideal op-amp kabulleri.
  - Kullanımlar: karşılaştırıcı (comparator), eviren, evirmeyen kuvvetlendirici, gerilim izleyici, toplayıcı, fark alıcı ve ardışık (kaskat) bağlı kuvvetlendiriciler.

## Hocanın Özellikle Vurguladığı Kısımlar

- Şarj ve deşarj formüllerinin karıştırılmaması
  - Şarj formülünde $1-e^{-(t-t_0)/\tau}$ çarpanı vardır: $t\to\infty$ iken üstel terim sıfıra gider ve eleman son değerine ulaşır. Deşarj formülünde "bir eksi" yoktur; $t=t_0$ anında üstel terim 1 olduğundan başlangıç değeri doğrudan elde edilir.
  - Hoca şarj, deşarj, geçiş ve doğal cevap sorularının önemli olduğunu ve sınavlarda sevilerek sorulduğunu söyledi.
- Zaman sabitinin doğru yazılması
  - RC devresinde $\tau = RC$, RL devresinde $\tau = L/R$. Bazı öğrencilerin RL için $R/L$ yazdığını, bunun yanlış olduğunu vurguladı: üstel terim $e^{-(R/L)t}$ olduğundan $e^{-t/\tau}$ biçimine getirmek için $\tau=L/R$ alınır.
  - $\tau$'daki R, tek bir direnç değil, elemanın uçlarından bakıldığında görülen eşdeğer dirençtir.
- $5\tau$ kuralı ve tek $\tau$ değeri
  - $5\tau$ sonunda eleman pratikte tamamen boşalmış (ya da dolmuş) kabul edilir. Bir $\tau$ sonunda başlangıç değerinin yaklaşık %36,8'i kalır.
- Kalıcı durumda (steady state) elemanların davranışı
  - DC kalıcı durumda kondansatör açık devre, bobin kısa devre gibi davranır. Elemanın neye yükleneceği bu eşdeğer devreden bulunur.
- Akım yönleri
  - Kaynaksız RC devresinde kondansatör akımı direnç akımının tersidir ($I_R=-I_C$), gerilimler eşittir. Kaynaksız RL devresinde akımlar aynıdır, gerilimler zıt işaretlidir ($V_R=-V_L$).
- İdeal op-amp kabulleri
  - Girişlerden içeri akım akmaz ($i_1=i_2=0$, $R_i=\infty$) ve iki giriş gerilimi eşittir ($v_1=v_2$, $v_d=0$). Op-amp devrelerinin bütün denklemleri bu iki kabul ve KCL/KVL ile yazılır.
- Toplayıcı ve fark alıcıda sık yapılan hata
  - Giriş gerilimlerini doğrudan toplamak ya da çıkarmak yanlıştır; her girişin akımı ayrı yazılıp geri besleme akımına eşitlenmelidir.
- Slaytlardaki soruların kendi başına çözülmesi
  - Çözümlere bakıp geçmek yerine soruları kendiniz çözüp sonuçlarla karşılaştırmanızı önerdi.

## Kısa Tekrar Notları

- Doğal cevap: $v_C(t)=V_0e^{-t/RC}$, $i_L(t)=I_0e^{-tR/L}$.
- RC kaynaksız devre güç ve enerji: $p_R=\frac{V_0^2}{R}e^{-2t/\tau}$, $w(t)=\frac{CV_0^2}{2}\left[1-e^{-2t/\tau}\right]$.
- RL kaynaksız devre: $V_R=-V_L=RI_0e^{-t/\tau}$, $p_R=RI_0^2e^{-2t/\tau}$, $w(t)=\frac{LI_0^2}{2}\left[1-e^{-2t/\tau}\right]$.
- Basamak cevabı: $x(t)=x(\infty)\left[1-e^{-(t-t_0)/\tau}\right]$; RC için $x(\infty)=RI_1$, RL için $x(\infty)=V_1/R$.
- Ötelenmiş başlangıçta üs $-(t-t_0)/\tau$ olur; $t<t_0$ için formül kullanılmaz.
- $\delta(t)=\frac{du(t)}{dt}$, $u(t)=\frac{dr(t)}{dt}$.
- İdeal op-amp: $i_+=i_-=0$, $v_+=v_-$; $A=\infty$, $R_i=\infty$, $R_o=0$.
- Eviren kuvvetlendirici: $v_o=-\frac{R_f}{R_1}v_s$. Evirmeyen: $v_o=\left(1+\frac{R_f}{R_1}\right)v_s$. Gerilim izleyici: $v_o=v_s$.
- Gerçek op-amp çıkışı besleme gerilimleriyle sınırlıdır (doyum).
- Ardışık katların kazançları çarpılır.

## Detaylı Açıklamalar

- **Kaynaksız RC devresinin denklemi:** Devrede yalnız C ve R vardır. KVL'den $v_C=v_R$, KCL'den $i_C+i_R=0$ yazılır. $i_C=C\frac{dv_C}{dt}$ ve $i_R=v_C/R$ yerine konunca $C\frac{dv_C}{dt}+\frac{v_C}{R}=0$, yani $\frac{dv_C}{v_C}=-\frac{dt}{RC}$ bulunur. İki taraf integre edilip üstel alınınca $v_C(t)=V_0e^{-t/RC}$ elde edilir. $t=0$'da üstel terim 1 olduğundan $v_C(0)=V_0$'dır. Eğri başta hızlı, sonra yavaş azalır. Akım $I_R=-I_C=\frac{V_0}{R}e^{-t/\tau}$ olur; direnç gücü gerilim ve akımın çarpımı olduğundan üs $-2t/\tau$ olur, enerji ise gücün integralidir (ekrandan, 00:15:00).
- **Başlangıç değeri ve zaman sabiti:** Başlangıç gerilimi, devreye uzun süre (en az $5\tau$) bağlı kalan DC kaynağın kondansatörde bıraktığı açık devre gerilimidir. $\tau=RC$'deki R, kondansatör çıkarılıp uçlarından bakıldığında görülen Thevenin direncidir (ekrandan, 00:20:00).
- **Kaynaksız RL devresi:** Bobin ile direncin akımları aynıdır ($I_L=I_R$), gerilimleri zıttır. $L\frac{di_L}{dt}+Ri_L=0$ denkleminden $i_L(t)=I_0e^{-(R/L)t}$, yani $\tau=L/R$ bulunur. Bobin DC kalıcı durumda kısa devre gibidir (ekrandan, 00:25:00).
- **Tekillik fonksiyonları:** $u(t)$, $t<0$ için 0, $t>0$ için 1'dir. $V_0u(t)$ kaynağı, $t=0$'da kapanan bir anahtarla bağlanmış $V_0$ kaynağına eşdeğerdir (ekrandan, 00:30:00). Kaynak 2 ms sonra devreye girerse $V_0u(t-2\,\text{ms})$, 2 ms'de devreden çıkarsa $V_0[1-u(t-2\,\text{ms})]$ yazılır. Basamağın türevi darbe, rampanın türevi basamaktır. Rampa $r(t)$ $t<0$ için 0, $t>0$ için $t$'dir; $r(t-t_0)$ sağa ötelenmiş rampadır.
- **RC basamak cevabı:** $t_0$'da devreye giren $I_1$ akım kaynağına paralel R ve C bağlıdır. $t<t_0$ için $i_C=0$, $v_C=0$'dır. Kondansatör açık devre yapılınca son değer $RI_1$ bulunur. KCL: $\frac{v_C}{R}+C\frac{dv_C}{dt}-I_1=0$, çözüm $v_C(t)=RI_1\left[1-e^{-(t-t_0)/\tau}\right]$ (ekrandan, 00:50:00). Örneğin kaynak 2. saniyede devreye girdiyse 5. saniyedeki değer için üste $-(5-2)/RC$ yazılır (ekrandan, 01:05:00).
- **RL basamak cevabı:** $V_1u(t-t_0)$ kaynağına seri R ve L bağlıdır. KVL: $-V_1+V_L+V_R=0$, $L\frac{di_L}{dt}+Ri_L-V_1=0$; çözüm $i_L(t)=\frac{V_1}{R}\left[1-e^{-(t-t_0)/\tau}\right]$, $\tau=L/R$ (ekrandan, 01:00:00).
- **Tam cevap:** $I_1u(t-t_1)$ kaynağı $t_1$'de devreye girer, ters yönlü bağlı $I_2[1-u(t-t_2)]$ kaynağı ise uzun süredir devrededir ve $t_2$'de ($t_2>t_1$) çıkarılır. Süperpozisyonla: $t<t_1$ için kondansatör $-RI_2$'ye yüklüdür; $t_1<t<t_2$ aralığında $I_1$'in şarj terimi $RI_1[1-e^{-(t-t_1)/RC}]$ eklenir; $t>t_2$ için $I_2$'nin katkısı $-RI_2e^{-(t-t_2)/RC}$ biçiminde söner. <!-- BELİRSİZ: bu devrenin slaytı karelerde yok; formüller altyazıdaki anlatımdan kurulmuştur. -->
- **Op-amp yapısı:** Op-amp yüksek gerilim kazancı veren bir elemandır. Ses kuvvetlendirme, EEG/EKG gibi zayıf ve gürültülü biyomedikal sinyallerin işlenmesi ve güç kuvvetlendirmede kullanılır. Gerçek modelde girişler arasında $R_i$, çıkışta $R_o$ ve $A v_d$ bağımlı kaynağı vardır. Tipik değerler: $A=10^5$–$10^8$, $R_i=10^5$–$10^{13}\,\Omega$, $R_o=10$–$100\,\Omega$, besleme 5–30 V; idealde $A=\infty$, $R_i=\infty$, $R_o=0$ (ekrandan, 01:50:00). Gerçek op-amp çıkışı besleme gerilimlerini aşamaz.
- **Karşılaştırıcı:** Geri beslemesiz (açık çevrim) kullanımda op-amp, hangi girişin gerilimi büyükse ona göre çıkışı pozitif ya da negatif besleme gerilimine götürür.
- **Eviren kuvvetlendirici:** + giriş topraktadır, dolayısıyla − girişi de 0 V'tur. $i_s=v_s/R_1$, $i_f=-v_o/R_f$ ve $i_s=i_f$ olduğundan $\frac{v_o}{v_s}=-\frac{R_f}{R_1}$ bulunur (ekrandan, 02:00:00). $R_f=10\,k\Omega$, $R_1=1\,k\Omega$ için kazanç $-10$'dur; besleme $-10$ V ve $+15$ V olduğundan çıkış bu sınırlarda doyuma girer (ekrandan, 02:10:00).
- **Evirmeyen kuvvetlendirici ve izleyici:** $v_s$ + girişe bağlanır; − giriş de $v_s$ olur. $\frac{v_o}{v_s}=1+\frac{R_f}{R_1}$. Gerilim izleyicide $v_o=v_s$ olur (ekrandan, 02:25:00).
- **Toplayıcı:** Her girişin akımı $(V_k-0)/R_k$ olarak yazılıp toplanır ve $i_f=(0-v_o)/R_f$'e eşitlenir. Slayttaki örnekte $V_A=1$ V/5 kΩ, $V_B=3$ V/2 kΩ, $V_C=-2$ V/4 kΩ, $R_f=10$ kΩ için $v_o=-12$ V çıkar (ekrandan, 02:15:00).
- **Ardışık bağlantı:** 2 V girişli evirmeyen kat ($R_1=5$ kΩ, $R_{f1}=15$ kΩ) kazancı 4, ardından eviren kat ($R_2=2$ kΩ, $R_{f2}=8$ kΩ) kazancı $-4$'tür. Toplam kazanç $-16$, çıkış $-32$ V'tur (ekrandan, 02:20:00).

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
