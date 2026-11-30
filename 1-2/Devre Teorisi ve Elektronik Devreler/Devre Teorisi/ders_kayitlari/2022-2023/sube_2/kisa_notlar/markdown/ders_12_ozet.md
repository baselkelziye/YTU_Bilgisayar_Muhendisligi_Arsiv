# Ders 12 Çalışma Özeti

## Genel Konular

- AC analize geçiş: neden karmaşık sayılar?
  - Önceki derslerde RL, RC ve RLC devrelerinin DC kaynakla (anahtarlamalı) geçici durum analizi yapıldı. DC durumda başlangıç ve son değerler bellidir; alternatif akımda giriş sürekli değiştiği için böyle sabit bir başlangıç ve bitiş değeri yoktur.
  - Devredeki tek bağımsız kaynaklar sinüzoidal ve geçici durumlar sönmüşse, devre diferansiyel denklem kurmadan, başlangıç ve son koşul aranmadan cebirsel olarak (düğüm, çevre yöntemleri) çözülebilir (ekrandan, 00:10:00).
  - Gerekçeler: analog sinyallerin çoğu sinüzoidlerden oluşur (60 Hz şebeke, 900 MHz hücresel telefon, 2,4 GHz kablosuz internet); her sinyal sinüzoidlerin toplamı olarak incelenebilir; pratik sistemlerin diferansiyel denklemlerini çıkarmak ve çözmek zordur, karmaşık cebir ise yazılımla çok hızlı yapılır (ekrandan, 00:15:00).
  - Alternatif akımın uzun mesafe iletimde avantajı anlatıldı: DC gerilim hat boyunca azalır; alternatif akımda genlik aynı kalır, yalnız akımın yönü değişir.
- Frekansın kondansatör gerilimine etkisi (osiloskop örneği)
  - Devre: $v_s$ kaynağı, seri $235\,\Omega$, çıkışta paralel $4{,}7$ nF kondansatör ve $1$ mH bobin; $v_s = \sin(2\pi f t)$ V (ekrandan, 00:20:00).
  - Aynı $\pm 1$ V genlikte iki farklı frekansta (5 kHz ve 50 kHz) çıkış hem genlik hem kayma (faz) bakımından farklı çıkar. Yani AC'de kondansatör ve bobinin davranışı yalnız genliğe değil frekansa da bağlıdır.
  - 10 kHz için: $V_s = 1{,}00e^{j0^\circ}$ V fazörü ile KCL/KVL/Ohm yasası çözülür, $V_o = 0{,}25e^{j40^\circ}$ V bulunur, zamana geri dönülünce $v_o = 250\sin(2\pi\cdot 10^4 t + 40^\circ)$ mV olur (ekrandan, 00:25:00).
- Karmaşık sayılar (tekrar)
  - Dikdörtgen (kartezyen) form: $z = a + jb$, $j = \sqrt{-1}$. Kutupsal (fazör) form: $|z|\angle\theta$. Üstel form: $|z|e^{j\theta}$. Kutupsal ve üstel form aynı bilgiyi taşır.
  - Toplama/çıkarma dikdörtgen formda yapılır: gerçek kısımlar ve sanal kısımlar ayrı ayrı toplanır (ekrandan, 00:30:00). Grafikte uç uca ekleme (tip-to-tail) yöntemidir.
  - Çarpma dikdörtgen formda dağılma ile yapılır; $j^2 = -1$ terimi gerçek kısma eksi işaretle geçer. Bölme eşleniğiyle (konjuge) genişletilerek yapılır.
  - Fazörlerde çarpma/bölme: genlikler çarpılır/bölünür, açılar çarpmada toplanır, bölmede çıkarılır: $P = VI = vi\angle(\phi+\theta)$, $Z = V/I = (v/i)\angle(\phi-\theta)$ (ekrandan, 00:35:00).
  - Fazör formunda toplama/çıkarma yapılmaz; önce dikdörtgen forma geçilir.
- Formlar arası dönüşüm
  - $e^{j\theta} = \cos\theta + j\sin\theta$; $a = |z|\cos\theta$, $b = |z|\sin\theta$; $|z| = \sqrt{a^2+b^2}$, $\tan\theta = b/a$ (ekrandan, 00:40:00).
  - Örnek: $M = 4 + j3 \Rightarrow |z| = \sqrt{16+9} = 5$, $\theta = \arctan(3/4) \approx 37^\circ$; $M = 5\angle 37^\circ = 5e^{j37^\circ} = 5\cos 37^\circ + j5\sin 37^\circ$.
- Alternatif akımın karakteristik büyüklükleri
  - $v(t) = V_m\sin(\omega t + \phi_0)$: $V_m$ genlik (V), $\phi_0$ faz (radyan), $\omega$ açısal frekans (rad/s), $T$ periyot (s), $f = 1/T = \omega/2\pi$ (çevrim/s, Hz) (ekrandan, 00:50:00).
  - $V_m\sin(\omega t+\phi_0) = V_m\cos(\omega t+\phi_0-\pi/2)$.
  - Frekans yüksekse periyot kısadır; iki kavram ters orantılıdır.
  - Tepe değer ve tepeden tepeye değer: $5\sin(\cdot)$ için tepe 5 V, tepeden tepeye 10 V.
  - Ani değer: sinyalin belirli bir andaki değeri; $\omega t$ radyan cinsindendir.
  - Ortalama değer: saf sinüs için sıfırdır; sıfırdan farklıysa sinyalde DC ofset vardır.
  - RMS değer: tepe değerin $0{,}707$ katı ($1/\sqrt{2}$); ölçü aletleri genelde RMS okur.
- Faz açısı, önde (leading) ve geride (lagging) olma
  - İki sinyalin fazı ancak frekansları aynıysa karşılaştırılabilir.
  - Zaman kaymasından faz: $\phi = -2\pi\,\Delta t/T$ (radyan) ya da $-360^\circ\,\Delta t/T$.
  - Faz açısı referansa göre pozitifse sinyal önde (lead), negatifse geride (lag).
- Sinüs ve kosinüs dönüşümleri, karşılaştırma adımları
  - Kosinüs sinüsten $90^\circ$ öndedir. $A\sin(\omega t+\phi) = A\cos(\omega t+\phi-90^\circ)$; $-A\sin(\omega t+\phi) = A\sin(\omega t+\phi\pm180^\circ)$; $-A\cos(\omega t+\phi) = A\cos(\omega t+\phi\pm180^\circ)$; $\pm 360^\circ$ eklemek sinyali değiştirmez (ekrandan, 01:40:00).
  - Karşılaştırma sırası: (1) açısal frekanslar eşit mi, (2) ikisi de aynı fonksiyona (sinüs ya da kosinüs) çevrilir, (3) genliklerin işareti aynı yapılır, (4) $\pm180^\circ$ seçimi faz farkı $180^\circ$'yi aşmayacak biçimde yapılır, (5) açılar çıkarılır.
- Fazör gösterimi
  - Fazör açısı kosinüs fonksiyonuna göre yazılır: $V_m\cos(\omega t+\phi) \rightarrow V_m\angle\phi$; sinüs ise önce $\phi - 90^\circ$ ile kosinüse çevrilir.
  - Örnekler: $3\sin(100t+20^\circ) = 3\cos(100t-70^\circ) \rightarrow 3\,\mathrm{V}\angle -70^\circ$; $7\sin(350t-100^\circ) = 7\cos(350t+170^\circ) \rightarrow 7\,\mathrm{A}\angle 170^\circ$ (ekrandan, 01:45:00).
  - Özel durumlar: sanal kısım yoksa açı $0^\circ$ (negatif gerçek sayı için $180^\circ$); yalnız pozitif sanal kısım varsa $90^\circ$, negatifse $-90^\circ$.
- Sinyallerin fonksiyonla ifadesi
  - Basamak fonksiyonlarıyla parçalı sinyaller (ör. $3u(t-t_0)$ ile başlayıp $t_1$, $t_2$ anlarında başka basamaklarla düşürülen sinyal) ve rampa fonksiyonuyla üçgen dalga yazılabilir: $r(t-t_0) - 2r(t-t_1) + r(t-t_2)$ (ekrandan, 01:50:00).
  - Birden çok sinüzoid birleştirilerek (harmonikler) başka dalga şekilleri elde edilebilir.
- Problem çözümü: kaynaksız kalan aşırı sönümlü paralel RLC devresi
  - Verilenler: 150 V kaynak, 300 Ω ve 200 Ω dirençler, 5 mH bobin, 20 nF kondansatör; anahtar konum değiştirince kaynak devreden ayrılır, kondansatör 200 Ω ve 5 mH ile paralel kalır (ekrandan, 02:15:00).
  - $\alpha = 1/(2RC) = 125\,000\ \mathrm{s^{-1}}$, $\omega_0 = 1/\sqrt{LC} = 100\,000$ rad/s; $\alpha > \omega_0$ olduğundan aşırı sönümlü. $s_1 = -50\,000$, $s_2 = -200\,000\ \mathrm{s^{-1}}$; $v_C(t) = A_1e^{s_1t} + A_2e^{s_2t}$.
  - $t = 0^-$: bobin kısa devre, kondansatör açık devre. $i_L(0^-) = -150/(200+300) = -300$ mA, $v_C(0^-) = 150\cdot 200/500 = 60$ V (ekrandan, 02:20:00).
  - Süreklilik: $i_L(0^+) = i_L(0^-)$, $v_C(0^+) = v_C(0^-) = 60$ V.
  - KCL: $i_C(0^+) = -i_L(0^+) - i_R(0^+) = 0{,}3 - 60/200 = 0$ (ekrandan, 02:30:00).
  - Denklemler: $A_1 + A_2 = 60$ ve $-50\,000A_1 - 200\,000A_2 = 0$; buradan $A_1 = 80$, $A_2 = -20$ (python ile doğrulandı).

## Hocanın Özellikle Vurguladığı Kısımlar

- Faz açısı konusu çok önemli
  - Kondansatör ve bobin AC devrede sinyali kaydırır; AC analizin özü bu faz kaymalarını incelemektir.
- Grafikteki eğrilerin yerine aldanmamak
  - Hangi sinyalin önde olduğunu söylemek için önce frekanslar, fonksiyon türü (sinüs/kosinüs) ve genlik işareti eşitlenmelidir; doğrudan açılara bakıp karar verilmez.
- Toplama dikdörtgen formda, çarpma ve bölme kutupsal formda
  - Fazör formunda toplama yapılamaz; çarpma ve bölmede ise kutupsal form işlemi çok kolaylaştırır.
- Açısal frekans radyan cinsindendir
  - Hesap makinesi derece moddaysa radyan önce dereceye çevrilmelidir (1 rad ≈ $57{,}3^\circ$).
- RLC problemlerinde adımlar (problem oturumu)
  - Önce $\alpha$ ve $\omega_0$ ile sönüm türü belirlenir, uygun $v_C(t)$ biçimi yazılır, anahtarlamadan hemen önce ve hemen sonra değerlerin eşit olduğu kabul edilir, KCL ile türev koşulu bulunur, iki denklemden $A_1$, $A_2$ çözülür.

## Kısa Tekrar Notları

- Sinüzoidal kalıcı durumda devre fazörlerle cebirsel olarak çözülür; sonuç tekrar zaman domenine çevrilir.
- $z = a+jb = |z|\angle\theta = |z|e^{j\theta}$; $|z| = \sqrt{a^2+b^2}$, $\theta = \arctan(b/a)$ (çeyrek düzleme dikkat).
- Toplama/çıkarma: dikdörtgen form. Çarpma: genlikler çarpılır, açılar toplanır. Bölme: genlikler bölünür, açılar çıkarılır.
- $\omega = 2\pi f$, $f = 1/T$. $5\sin(377t)$: $f \approx 60$ Hz, $T \approx 16{,}7$ ms.
- Tepeden tepeye $= 2V_m$; RMS $= V_m/\sqrt{2} \approx 0{,}707V_m$; saf sinüsün ortalaması 0.
- $\phi = -360^\circ\cdot\Delta t/T$; pozitif faz önde, negatif faz geride.
- $\sin \rightarrow \cos$: $-90^\circ$; $\cos \rightarrow \sin$: $+90^\circ$; eksi işaret: $\pm180^\circ$.
- Fazör açısı kosinüse göre yazılır: $V_m\cos(\omega t+\phi) \rightarrow V_m\angle\phi$.
- Aşırı sönüm $\alpha > \omega_0$; paralel RLC'de $\alpha = 1/(2RC)$, $\omega_0 = 1/\sqrt{LC}$.
- $v_C$ ve $i_L$ anahtarlama anında süreklidir; $i_C = C\,dv_C/dt$ ikinci koşulu verir.

## Detaylı Açıklamalar

- **Neden fazör?** DC analizinde bir anahtarlamadan sonra kondansatör geriliminin nereden başlayıp nereye gideceği bellidir; eğri çizilebilir. Girişte sinüs varken çıkış da aynı frekansta bir sinüs olur ama genliği ve fazı devre elemanlarına ve frekansa göre değişir. Osiloskop örneğinde $235\,\Omega$, $4{,}7$ nF, $1$ mH devresine $\pm1$ V sinüs uygulanmış; 5 kHz ve 50 kHz'de çıkışın hem genliği hem kayması farklı çıkmıştır. Bu etkiyi hesaplamak için sinyal "sinyal boyutundan" karmaşık sayı boyutuna taşınır: $v_s = \sin(2\pi\cdot10^4t)$ V, $V_s = 1\angle 0^\circ$ V olur; KCL ile $V_o = 0{,}25\angle 40^\circ$ V bulunur. Buradaki $40^\circ$ giriş ile çıkış arasındaki faz kaymasıdır; zaman domeninde $v_o = 250\sin(2\pi\cdot10^4t+40^\circ)$ mV yazılır (ekrandan, 00:25:00).
- **Ohm yasası örneği (fazörle bölme):** Bir bobin üzerindeki gerilim $-3\sqrt{3}+3j$ mV, akım $1+j\sqrt{3}$ mA verilmiş, $v_L/i_L$ oranı soruluyor. Pay: $\sqrt{27+9} = 6$, açı ikinci çeyrekte $150^\circ$. Payda: $\sqrt{1+3} = 2$, açı $\arctan\sqrt{3} = 60^\circ$. Oran $6\angle150^\circ / 2\angle 60^\circ = 3\angle 90^\circ$ (mV/mA = Ω) (ekrandan, 00:45:00). Gerilimin akımdan $90^\circ$ önde olmasının anlamı sonraki derste bobin analiziyle açıklanacaktır.
- **Ani değer örneği:** $v(t) = 5\sin(377t)$ V. $t = 0$'da $v = 0$. $t = 10$ ms'de $377\cdot0{,}01 = 3{,}77$ rad $\approx 216^\circ$, $\sin 216^\circ \approx -0{,}588$, $v \approx -2{,}94$ V (ekrandan, 01:05:00). Bu değer periyodun ($16{,}7$ ms) ikinci yarısındaki negatif bölgeye düşer, grafikle uyumludur.
- **Zaman kaymasından faz açısı:** Üç sinyalli örnekte referans sinyalin periyodu 500 birimdir, $\omega = 2\pi/500 \approx 12{,}6$ mrad/s. Sinyal 2, 40 birim geç sıfırdan geçer: $\phi = -2\pi\cdot40/500 \approx -0{,}502$ rad $= -28{,}8^\circ$, sinyal 1'in gerisindedir. Sinyal 3 sıfırdan 480'de, yani bir sonraki sıfır geçişinden (500) 20 birim önce geçer: $\phi \approx 0{,}251$ rad $= 14{,}4^\circ$, sinyal 1'in önündedir (ekrandan, 01:25:00). 480 doğrudan kullanılırsa sonuç $360^\circ$ ile sınırlandırılınca aynı değere iner.
- **Sinüs-kosinüs karşılaştırma örneği:** $v_1 = 6\sin(20t+40^\circ)$, $v_2 = -4\cos(20t+20^\circ)$. Kosinüs formunda: $v_1 = 6\cos(20t-50^\circ)$, $v_2 = 4\cos(20t+20^\circ-180^\circ) = 4\cos(20t-160^\circ)$. Sinüs formunda: $v_2 = 4\sin(20t-70^\circ)$. Her iki yoldan faz farkı $110^\circ$, $v_1$ öndedir (ekrandan, 01:30:00).
- **Aşırı sönümlü RLC problemi:** Anahtarlamadan önce devre uzun süre DC'de kaldığı için bobin kısa devre, kondansatör açık devre alınır; 150 V kaynak 300 Ω ve 200 Ω üzerinden akım sürer. Kondansatör gerilimi 200 Ω direncin gerilimidir (60 V), bobin akımı $-0{,}3$ A'dir. Anahtarlamadan sonra kaynaksız devrede $v_C(t) = A_1e^{-50\,000t} + A_2e^{-200\,000t}$; $t=0$'da üstel çarpanlar 1 olur ve $A_1 + A_2 = 60$ bulunur. Türev alınıp $i_C = C\,dv_C/dt$ ile birleştirilir ve KCL'den $i_C(0^+) = 0$ olduğundan $-50\,000A_1 - 200\,000A_2 = 0$ yazılır. Çözüm $A_1 = 80$, $A_2 = -20$, yani $v_C(t) = 80e^{-50\,000t} - 20e^{-200\,000t}$ V'tur (son adım python ile doğrulandı).
- **Ders sonrası notlar:**
  - Derste şebekenin "220 voltun RMS'i aslında 1,4×220" diye anlatıldığı yer düzeltilmeli: 220 V zaten RMS değeridir; tepe değer $\sqrt{2}\cdot220 \approx 311$ V'tur.
  - Derste bir bölme örneğinde açı $-8^\circ$ çıkarsa "fazörde eksi gösterilmez, 180 ile tamamlayıp $172^\circ$ yazılır" dendi. Bu doğru değildir: $-8^\circ$ geçerli bir fazör açısıdır ($352^\circ$ ile eşdeğerdir); $172^\circ$ farklı bir fazördür.
  - Derste yer yer "1 radyan 53 derece" dendi; doğrusu 1 rad $\approx 57{,}3^\circ$ (aynı hesapta 57,3 de kullanıldı).
<!-- BELİRSİZ: Problem devresinin tam şeması karelerde görülmedi; eleman bağlantıları ekrandaki çözüm metninden ve anlatımdan çıkarıldı. -->

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
