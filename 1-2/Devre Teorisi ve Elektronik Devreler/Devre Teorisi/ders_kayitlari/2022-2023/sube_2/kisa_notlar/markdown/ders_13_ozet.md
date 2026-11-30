# Ders 13 Çalışma Özeti

## Genel Konular

- Faz açısı ve faz kayması
  - Faz karşılaştırması yalnız aynı frekanstaki (aynı periyottaki) sinyaller arasında yapılabilir. Frekansları farklı sinyaller arasında faz farkından söz edilmez.
  - Ekrandaki örnekte genliği 5 V, periyodu $T = 500$ s olan üç sinüs sinyali vardır; Sinyal 1 referanstır (ekrandan, 00:05:00).
  - Açısal frekans: $\omega = 2\pi f = 2\pi/T = 2\pi/500 \approx 12.6$ mrad/s.
  - Faz açısı: $\phi = -2\pi\,\dfrac{\Delta t}{T}$ radyan, derece için $\phi = -360^\circ\,\dfrac{\Delta t}{T}$.
  - Sinyal 2, Sinyal 1'den 40 s sonra başlar: $\phi = -0.502$ rad $= -28.8^\circ$. Sinyal 3 için $\Delta t = 480$ s'dir; sonuç $+0.251$ rad $= +14.4^\circ$ olarak verilir (ekrandan, 00:15:00).
  - Eksi faz açısı "geride" (lag), artı faz açısı "ileride" (lead) demektir: Sinyal 2, Sinyal 1'in gerisinde; Sinyal 3, Sinyal 1'in ilerisindedir.
- Faz kaymasının nedeni: türev
  - Bobinde $v_L = L\,\dfrac{di_L}{dt}$, kondansatörde $i_C = C\,\dfrac{dv_C}{dt}$. Sinüs girişin türevi kosinüs olur, bu da akım ile gerilim arasında kayma yaratır.
- Sinüs ve kosinüs arasında faz karşılaştırma
  - İki sinyal karşılaştırılmadan önce ikisi de aynı fonksiyonla (ikisi de cos ya da ikisi de sin) ve pozitif genlikle yazılmalıdır.
  - $\sin x = \cos(x - 90^\circ)$, $\cos x = \sin(x + 90^\circ)$, $-A\cos x = A\cos(x \pm 180^\circ)$.
  - Faz açısı ve iki sinyal arasındaki faz farkı $-180^\circ$ ile $+180^\circ$ arasında verilir; $\pm 180^\circ$'den hangisinin ekleneceği buna göre seçilir.
  - Örnek: $v_1 = 6\sin(20t + 40^\circ)$ V, $v_2 = -4\cos(20t + 20^\circ)$ V. Kosinüs biçiminde $v_1 = 6\cos(20t - 50^\circ)$, $v_2 = 4\cos(20t - 160^\circ)$; faz farkı $110^\circ$, $v_1$ önde (ekrandan, 00:20:00).
  - Aynı örnek sinüs biçiminde: $v_2 = 4\sin(20t - 70^\circ)$; fark yine $110^\circ$.
  - $v_2 = -1\sin(\omega t)$, $v_1 = 1\sin(\omega t)$ ile $180^\circ$ faz farklıdır; $v_2 = \sin(\omega t \pm 180^\circ)$ yazılabilir (ekrandan, 00:25:00).
- Fazörler
  - Karmaşık sayı: dik koordinat $A = x + jy$; kutupsal (fazör) $A = V_m\angle\phi$; üstel $A = V_m e^{j\phi}$ (ekrandan, 00:30:00 ve 00:35:00).
  - $V_m = \sqrt{x^2 + y^2}$, $\phi = \arctan(y/x)$, $x = V_m\cos\phi$, $y = V_m\sin\phi$.
  - Pozitif gerçel sayı $V_m\angle 0^\circ$, negatif gerçel sayı $V_m\angle 180^\circ$, $+jV_m$ ise $V_m\angle 90^\circ$, $-jV_m$ ise $V_m\angle -90^\circ$ olur.
  - Fazörün işaret ettiği zaman fonksiyonu $v(t) = V_m\cos(\omega t + \phi)$; $\omega$ devrenin her yerinde aynı olmalıdır.
  - Sinüs verilmişse önce $-90^\circ$ ile kosinüse çevrilir, sonra fazöre yazılır.
  - Örnek: $(5 + 3j)$ V $= 5.83$ V $\angle 31^\circ$ (ekrandan, 00:40:00).
- Sinyal fonksiyonları
  - Birim basamak $u(t - t_0)$, darbe (puls) $V_0[u(t - t_0) - u(t - t_1)]$, birim dürtü (basamağın türevi), rampa (basamağın integrali), testere dişi, harmonik toplamları.
  - Rampa: $r(t) = \displaystyle\int_{-\infty}^{t} u(t - t_0)\,dt = (t - t_0)\,u(t - t_0)$ (ekrandan, 00:45:00).
- Sinüzoidal kaynaklı RL ve RLC devreleri
  - RL devresi: $\dfrac{di}{dt} + \dfrac{R}{L}i = \dfrac{V_0}{L}\cos(\omega t)$; akım hiç DC değere oturmaz, salınmaya devam eder (ekrandan, 00:50:00).
  - Çözüm: $i(t) = \dfrac{V_0}{\sqrt{R^2 + \omega^2L^2}}\cos\!\left(\omega t - \tan^{-1}\dfrac{\omega L}{R}\right)$; genlik ölçeklenir, faz kayar.
  - RLC örneğinde $\alpha = 1/(2RC) = 3125$ rad/s, $t_s \approx 5/\alpha \approx 1.6$ ms; bu süreden sonra geriye yalnız sinüzoidal yanıt kalır (ekrandan, 00:55:00).
- R, L, C için fazör gerilim-akım ilişkisi ve empedans
  - Direnç: $V = RI$, $\theta_1 = \theta_2$; gerilim ile akım aynı fazdadır.
  - Bobin: $V = j\omega L\,I$, $\theta_1 = \theta_2 + 90^\circ$; gerilim akımdan $90^\circ$ öndedir.
  - Kondansatör: $I = j\omega C\,V$, $\theta_2 = \theta_1 + 90^\circ$; akım gerilimden $90^\circ$ öndedir (ekrandan, 01:00:00 ve 01:30:00).
  - Empedans: $Z_R = R$, $Z_L = j\omega L$, $Z_C = \dfrac{1}{j\omega C}$.
- Örnek: paralel RLC devresinde $v(t)$
  - $i_s(t) = 8\cos(2\pi\cdot 10^6 t + 30^\circ)$ mA; $70\ \Omega$, $10\ \mu$H ve $2$ nF paralel (ekrandan, 01:35:00).
  - KCL: $8\angle 30^\circ - \dfrac{V}{70} - \dfrac{V}{j\omega L} - j\omega C\,V = 0$.
  - Sonuç: $V \approx 0.544$ V $\angle 43^\circ$; gerilim akımdan yaklaşık $13^\circ$ öndedir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Aynı frekans şartı
  - Faz karşılaştırması da fazörle devre çözümü de ancak bütün sinyallerin aynı $\omega$'ya sahip olduğu durumda yapılabilir. Devrede farklı frekanslı bir kaynak olsaydı örnek soru bu yolla çözülemezdi.
- Önce aynı tabana getir
  - Karşılaştırmadan önce sinüsler ve kosinüsler aynı fonksiyona, genliğin işareti de pozitife getirilmelidir; gerçel sayı ile karmaşık sayının büyüklüğünün kıyaslanamaması gibi.
- $\pm 180^\circ$ aralığı
  - Asıl önemli olan, iki sinyal arasındaki faz farkının $-180^\circ$ ile $+180^\circ$ arasında raporlanmasıdır. Eksi işaret atılırken $+180^\circ$ mı $-180^\circ$ mı ekleneceği buna göre seçilir.
- Fazörlerin avantajı
  - Kutupsal biçimde çarpma ve bölme kolaydır (bölmede açılar çıkarılır). Toplama için dik koordinatlara dönmek gerekir.
  - Ohm ve henry gibi farklı birimli elemanlar doğrudan toplanamaz; empedans biçiminde karmaşık sayı olarak birleştirilebilir.
- Direnç faz kaydırmaz
  - Dirençte türev olmadığı için $V = IR$ hem doğru akımda hem alternatif akımda aynı biçimde kullanılır. Bobinde gerilim, kondansatörde akım $90^\circ$ öndedir.

## Kısa Tekrar Notları

- $\omega = 2\pi f = 2\pi/T$; $\phi = -360^\circ\,\Delta t/T$.
- Eksi faz = geride (lag), artı faz = ileride (lead).
- $\sin x = \cos(x - 90^\circ)$; $\cos x = \sin(x + 90^\circ)$; $-\cos x = \cos(x \pm 180^\circ)$.
- Faz farkı $[-180^\circ, +180^\circ]$ aralığında verilir.
- $V_m = \sqrt{x^2 + y^2}$, $\phi = \arctan(y/x)$; $x + jy = V_m\angle\phi = V_m e^{j\phi}$.
- Fazör kosinüs tabanlıdır: $V_m\cos(\omega t + \phi) \leftrightarrow V_m\angle\phi$.
- $u(t)$ türevi dürtü, integrali rampa: $r(t - t_0) = (t - t_0)u(t - t_0)$.
- Sinüzoidal kaynaklı RL/RLC devresi DC değere oturmaz; geçici kısım yaklaşık $5\tau$ (ya da $5/\alpha$) sonra söner, sinüzoidal kısım kalır.
- $Z_R = R$, $Z_L = j\omega L$, $Z_C = 1/(j\omega C)$.
- Bobinde $v$, $i$'den $90^\circ$ önde; kondansatörde $i$, $v$'den $90^\circ$ önde.

## Detaylı Açıklamalar

- Faz açısının hesabı
  - Ekrandaki üç sinyal aynı genlikte (5 V) ve aynı periyottadır ($T = 500$ s). Referans Sinyal 1, $v_1(t) = 5\sin(\omega t)$ V olarak alınır; $\omega = 2\pi/500 \approx 12.6$ mrad/s. Diğer sinyaller $5\sin(\omega t + \phi)$ biçimindedir; genlik ve $\omega$ aynı, değişen yalnız $\phi$'dir.
  - Sinyal 2 için $\Delta t = 40$ s: $\phi = -\dfrac{40}{500}\cdot 2\pi = -0.502$ rad, $-\dfrac{40}{500}\cdot 360^\circ = -28.8^\circ$. Bir radyan yaklaşık $57.3^\circ$'dir. Sinyal 2 sıfırdan Sinyal 1'den daha geç geçtiği için geridedir.
  - Sinyal 3 için hoca $\Delta t = 480$ s aldı ve sonucu $+0.251$ rad $= +14.4^\circ$ olarak okudu (ekrandan, 00:15:00). Sinyal 3, Sinyal 1'den daha erken sıfırdan geçtiği için öndedir.
  - > **Ders sonrası not:** $-\dfrac{480}{500}\cdot 2\pi \approx -6.03$ rad'dır; buna $2\pi$ eklenince $+0.251$ rad ($+14.4^\circ$) bulunur. Yani $480$ s geç başlamak, $20$ s erken başlamakla aynıdır.
- Faz karşılaştırma örneği (ekrandan, 00:20:00)
  - $v_1 = 6\sin(20t + 40^\circ)$ V ile $v_2 = -4\cos(20t + 20^\circ)$ V karşılaştırılır. Kosinüs biçimi: $v_1 = 6\cos(20t + 40^\circ - 90^\circ) = 6\cos(20t - 50^\circ)$. $v_2$'deki eksi işaret $-180^\circ$ ile atılır (artı $180^\circ$ eklenirse $200^\circ$ olur ve aralık dışına çıkar): $v_2 = 4\cos(20t - 160^\circ)$.
  - Faz farkı $-50^\circ - (-160^\circ) = 110^\circ$; $v_1$, $v_2$'den $110^\circ$ öndedir.
  - Sinüs biçimi: $v_2 = 4\sin(20t + 20^\circ - 90^\circ) = 4\sin(20t - 70^\circ)$; $40^\circ - (-70^\circ) = 110^\circ$, aynı sonuç.
- Fazöre dönüşüm örnekleri (sözlü)
  - $3\sin(100t + 20^\circ)$ V $= 3\cos(100t - 70^\circ)$ V, fazörü $3\angle -70^\circ$ V. <!-- BELİRSİZ: altyazıda "sinüs üstte 20" ve "100T" geçiyor; açı ve ω değeri kareden doğrulanamadı -->
  - $7\sin(\omega t - 100^\circ)$ A: kosinüse çevirince açı $-190^\circ$ olur, aralık dışıdır. $180^\circ$ döndürülerek önce $-7\angle -10^\circ$, sonra $7\angle 170^\circ$ A elde edilir. <!-- BELİRSİZ: altyazıda ω "350T" diye geçiyor, kareden doğrulanamadı -->
- Sinüzoidal kaynaklı RL devresi (ekrandan, 00:50:00)
  - KVL'den $\dfrac{di}{dt} + \dfrac{R}{L}i = \dfrac{V_0}{L}\cos(\omega t)$ yazılır. Kaynak sürekli yön değiştirdiği için bobin hiçbir zaman doyuma ulaşmaz; akım salınmaya devam eder.
  - Çözüm $i(t) = I_0\cos(\omega t + \theta)$ biçiminde aranır. Yerine konunca $-\omega I_0\sin(\omega t + \theta) + \dfrac{R}{L}I_0\cos(\omega t + \theta) = \dfrac{V_0}{L}\cos(\omega t)$ olur ve çözüm $i(t) = \dfrac{V_0}{\sqrt{R^2 + \omega^2L^2}}\cos\!\left(\omega t - \tan^{-1}\dfrac{\omega L}{R}\right)$ bulunur. Faz kayması hem $L$'ye hem kaynak frekansına bağlıdır; direncin de etkisi vardır.
- Paralel RLC örneği (ekrandan, 01:35:00)
  - $\omega = 2\pi\cdot 10^6$ rad/s ($f = 1$ MHz). $I_s = 8\angle 30^\circ$ mA.
  - $\dfrac{1}{70} \approx 0.01429$ S, $\dfrac{1}{\omega L} = \dfrac{1}{62.83} \approx 0.01592$ S, $\omega C \approx 0.01257$ S. Toplam admitans $Y = 0.01429 - j0.00335$ S $= 0.0147\angle -13.2^\circ$ S.
  - $V = \dfrac{I_s}{Y} = \dfrac{8\angle 30^\circ\ \text{mA}}{0.0147\angle -13.2^\circ\ \text{S}} \approx 0.545\angle 43.2^\circ$ V (python ile doğrulandı; hoca $544$ mV ve $43^\circ$ okudu).
  - $v(t) \approx 0.545\cos(2\pi\cdot 10^6 t + 43^\circ)$ V. Gerilim akım kaynağından yaklaşık $13^\circ$ öndedir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
