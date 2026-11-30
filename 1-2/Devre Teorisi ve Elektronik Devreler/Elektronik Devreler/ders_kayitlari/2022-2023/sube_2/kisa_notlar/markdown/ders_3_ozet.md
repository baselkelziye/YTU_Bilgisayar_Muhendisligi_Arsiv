# Ders 3 Çalışma Özeti

## Genel Konular

- Dönüştürücü (transducer) kavramı
  - Sensörler ve eyleyiciler (actuator) aynı temel yapıya, dönüştürücüye dayanır: bir fiziksel niceliği başka bir fiziksel ya da elektriksel niceliğe çeviren devre elemanı.
  - Sıcaklık sensörü ortamdaki sıcaklığı akım ya da gerilime çevirir; eyleyici ise devredeki elektriksel işareti ışık, hareket, ses gibi bir çıkışa dönüştürür.
- Sensör performansını tanımlayan özellikler (ekrandan, 00:15:00; 00:20:00; 00:25:00)
  - Range (çalışma aralığı): ölçülebilen en büyük ve en küçük değerler.
  - Resolution / discrimination (çözünürlük): ölçülen değerde ayırt edilebilen en küçük değişim.
  - Error (hata): ölçülen değer ile gerçek değer arasındaki fark; rastgele (random) ve sistematik (systematic) hatalar.
  - Accuracy, inaccuracy, uncertainty (doğruluk): beklenen en büyük hatanın ölçüsü.
  - Precision (kesinlik, keskinlik): rastgele hataların, yani saçılmanın azlığının ölçüsü.
  - Linearity (doğrusallık): çıkışın düz çizgi (best fit line) cevabından en büyük sapması.
  - Sensitivity (duyarlılık): ölçülen nicelikteki belirli bir değişim için çıkışta oluşan değişimin ölçüsü.
  - Bu özellikler sensörün veri kataloğunda (datasheet) verilir; her katalogda hepsi bulunmak zorunda değildir.
- Sensör türleri (ekrandan, 00:30:00)
  - Dirençsel, endüktif, kapasitif, piezoelektrik, fotodirençsel, elastik ve termal sensörler.
  - Sıcaklık: dirençsel termometre, termistör, pn eklemli sensör (LM35 örneği).
  - Işık: fotovoltaik hücre/fotodiyot, fotoiletken eleman (LDR).
  - Kuvvet/basınç: gerinim ölçer (strain gauge).
  - Anahtarlar ve optik anahtarlar (yansımalı ve yarıklı opto-switch), konum kodlayıcılar (encoder), sayma teknikleri (endüktif ve opto-switch sensör).
  - Hareket (hız, ivme) sensörleri ve ses sensörleri (mikrofon).
- Sensörün devreye bağlanması (sensor interfacing)
  - Dirençsel sensör gerilim bölücü içinde kullanılır; anahtar da aynı gerilim bölücü mantığıyla çalışır.
- Eyleyiciler
  - Dirençsel ısıtıcılar, ışık kaynakları (akkor lamba, floresan, LED, sıvı kristal ekran), fiber optik iletişim.
  - Solenoidler, ölçü aletlerindeki hareketli demir ve hareketli bobin mekanizmaları.
  - AC, DC ve step motorlar; hoparlör ve ultrasonik vericiler.
- Laboratuvar ölçü aletleri
  - Dijital osiloskop: volts/div ve sec/div ayarları ekran çözünürlüğünü değiştirir, kaynak değildir.
  - Dijital multimetre: voltmetre, ampermetre, avometre ve multimetre ayrımı; gerilim paralel, akım seri ölçülür; RMS değer gösterimi.

## Hocanın Özellikle Vurguladığı Kısımlar

- Sensör uygulamaya göre seçilir
  - Çok yüksek performanslı bir sensör uygulamaya uygun olmayabilir. Örneğin 100-200 °C arasındaki bir fabrika ortamında 1 derecelik çözünürlük önemsizdir, ama oda sıcaklığı ölçümünde dar aralıklı ve çözünürlüğü yüksek sensör daha anlamlıdır.
  - Kabul edilebilir hata payı da uygulamaya bağlıdır: oda sıcaklığında ±0,5 °C sorun değildir, kritik bir ortamda ±0,1 °C gerekebilir.
- Doğruluk ile kesinlik farklıdır
  - Okumalar gerçek değere yakınsa doğruluk yüksektir; okumalar birbirine yakınsa kesinlik yüksektir.
  - Hatanın olmaması kesinliğin olması anlamına gelmez, kesinliğin olmaması da hatanın olmadığı anlamına gelmez.
- Osiloskop bir kaynak değil, ölçü aletidir
  - Volts/div düğmesini çevirmek devredeki gerilimi değiştirmez, yalnız dikey eksenin ölçeğini değiştirir. Sec/div de yatay (zaman) ekseninin ölçeğini değiştirir.
- Multimetrede akım ve gerilim aynı uçtan ölçülmez
  - Gerilim ölçümü bağlantısıyla akım ölçmeye çalışılırsa ampermetrenin iç direnci çok küçük olduğundan akımın tamamı aletten geçer, devre kısa devre gibi davranır ve aletin sigortası yanar.

## Kısa Tekrar Notları

- Dönüştürücü: bir fiziksel niceliği başka bir niceliğe çeviren eleman. Sensör girişte, eyleyici çıkışta kullanılır.
- Range, resolution, error, accuracy, precision, linearity ve sensitivity sensör seçiminde bakılan özelliklerdir; datasheet'ten öğrenilir.
- Doğruluk: gerçek değere yakınlık. Kesinlik: tekrarlanan okumaların birbirine yakınlığı.
- Dirençsel termometre: oldukça doğrusal, yavaş cevaplı. Termistör: hızlı cevaplı, doğrusal değil.
- pn eklemli sıcaklık sensörü (LM35): ucuz, doğrusal, kullanımı kolay; yaklaşık -50 °C ile 150 °C arası.
- Fotodiyot hızlı cevap verir ama ışık şiddetine göre doğrusal değildir.
- Opto-switch: aynı gövdede ışık kaynağı ve ışık sensörü; yansımalı ve yarıklı tipler. Işık yolunun kesilmesi bir sayım üretir.
- İki sensörlü kodlayıcıda hangi sensörün önce algıladığı hareket yönünü verir.
- Hız, delikler arası uzaklık ile saniyedeki sayım sayısından bulunur: 2 mm × 100/s = 200 mm/s.
- Dirençsel sensör gerilim bölücüyle gerilim işaretine çevrilir; çıkış dirençteki değişimle doğrusal değildir.
- Step motorda sargılar A-B-C sırasıyla sürülürse saat yönünde, C-B-A sırasıyla sürülürse ters yönde döner. Sargı sayısı arttıkça adım hassasiyeti artar.
- Osiloskopta kare başına 200 mV iken iki kare yüksekliğindeki işaret 400 mV'tur.
- Voltmetre elemana paralel, ampermetre seri bağlanır.
- Multimetre AC gerilimde RMS değeri gösterir.

## Detaylı Açıklamalar

- **Dönüştürücü ve sensör performansı.** Ders, sensör ve eyleyicinin ortak çatısı olan dönüştürücü tanımıyla başlar: bir fiziksel niceliği başka bir fiziksel ya da elektriksel niceliğe çeviren eleman. Aynı iş için onlarca farklı sensör bulunduğundan, sensörleri karşılaştırmak için standart özellikler kullanılır. Range ölçülebilen en küçük ve en büyük değeri, resolution ayırt edilebilen en küçük değişimi verir. Hata, ölçülen değer ile gerçek değer farkıdır. Aynı banttan çıkan sensörler bile aynı sıcaklıkta aynı çıkışı vermez; üreticinin çok sayıda sensör üzerindeki testlerinden bulunan hata payı datasheet'te belirtilir.

- **Doğruluk ve kesinlik.** Slayttaki üç grafikte mavi artı gerçek değeri, X işaretleri aynı sensörden alınan okumaları gösterir (ekrandan, 00:20:00): (a) okumalar dağınık ve gerçek değerden uzak, yani kesinlik de doğruluk da düşük; (b) okumalar bir noktada toplanmış ama gerçek değerden uzak, yani kesinlik yüksek, doğruluk düşük; (c) okumalar gerçek değerin üzerinde toplanmış, yani ikisi de yüksek. Hoca bunu hedefe atılan oklara benzetir: okların hep aynı yere gitmesi kesinlik, hedefin merkezine uzaklık hatadır.

- **Doğrusallık ve duyarlılık.** Doğrusallık, çıkışın en iyi uyan düz çizgiden en büyük sapmasıdır (ekrandan, 00:25:00). Slayttaki grafikte dikey eksen sensör çıkışı, yatay eksen basınçtır. Gerçek eğri düşük basınçta doğrunun altında başlar, ortada onun üzerine çıkar, yüksek basınçta düzleşerek yeniden doğrudan uzaklaşır. Kontrol devresinde, örneğin bir motoru sıcaklıkla doğrusal hızlandırmak için, sensörün doğrusal çalışması istenir. Duyarlılık ise ölçülen nicelikteki belirli bir değişim için çıkışta oluşan değişimdir.
  > **Ders sonrası not:** Hoca duyarlılığı çıkışın "ne kadar hızlı" değiştiği diye anlattı; slayttaki tanıma göre duyarlılık bir oran, yani giriş değişimi başına çıkış değişimidir. Cevap hızı ayrı bir özelliktir.

- **Sensör türleri.** Dirençsel termometrede sıcaklıkla genleşen bir telin direnci değişir; teli uzatmak direnci artırır, kesitini büyütmek azaltır. Bu sensörler oldukça doğrusaldır ama cevapları yavaştır. Termistör hızlı cevap verir ama doğrusal değildir. pn eklemli sensör (ekrandan, 00:35:00) diyot özelliği gösteren yarı iletken bir elemandır; ucuz, doğrusal ve kullanımı kolaydır, ancak yarı iletken malzemenin doğası gereği sıcaklık aralığı sınırlıdır (yaklaşık -50 °C ile 150 °C). Fotodiyot hızlı cevap verir ama doğrusal değildir. Gerinim ölçer çekilme ya da sıkışmayla direnci değişen bir basınç/kuvvet sensörüdür; araç koltuğundaki emniyet kemeri uyarısı buna örnektir.
  > **Ders sonrası not:** Hoca fotoiletken elemanı "kondansatör tabanlı" diye anlattı; fotoiletken eleman (LDR) ışıkla direnci değişen bir elemandır. Gerinim ölçerde direnç değişimi manyetik alandan değil, telin boyu ve kesitinin değişmesinden kaynaklanır.

- **Opto-switch, kodlayıcı ve sayma.** Opto-switch aynı gövdede bir ışık kaynağı ve bir ışık sensörü içerir (ekrandan, 00:40:00). Yansımalı tipte ışık karşıdaki yüzeyden yansıyıp sensöre döner; yarıklı tipte kaynak ile sensör karşılıklıdır ve aradaki boşluğa giren cisim ışığı keser. Işık kesildiğinde bir sayım oluşur; insan sayma ve alarm sistemlerinde kullanılır. İki fotodiyotlu kodlayıcıda önce sensör 1, sonra sensör 2 algılıyorsa hareket bir yönde, tersi ise öbür yöndedir. Sayma teknikleri slaytında ferromanyetik dişli çark ile yakınlık algılayıcısından oluşan endüktif sensör ve delikli disk ile yarıklı opto-switch'ten oluşan sensör gösterilir (ekrandan, 00:45:00). Delikler arası uzaklık 2 mm ve saniyede 100 sayım varsa hız 200 mm/s olur.

- **Sensörün devreye bağlanması.** Dirençsel bir sensör, sabit bir $R_1$ direnciyle seri bağlanarak gerilim bölücü oluşturur ve orta noktadan $V_o$ alınır (ekrandan, 00:50:00). Hocanın tahtadaki örneğinde 10 V kaynağa yalnız 5 Ω bağlıyken akım $10/5 = 2$ A'dir; sensörü temsil eden 5 Ω'luk ikinci direnç eklenince akım $10/10 = 1$ A'e düşer. Benzetim yazılımında dirençsel bir sensör ayarlı dirençle temsil edilebilir. Anahtar da gerilim bölücü mantığıyla çalışır: anahtar açıkken $V_o = V$, kapalıyken $V_o = 0$ olur.

- **Eyleyiciler.** Dirençsel ısıtıcılar, ışık kaynakları, fiber optik iletişim, solenoidler, ölçü aletleri ve motorlar eyleyici örnekleridir. Solenoid, gerilim varken manyetik alanla çekirdeği içeride tutar, gerilim kesilince bırakır. Hareketli demirli ölçü aleti aslında yay eklenmiş döner bir solenoiddir ve DC ya da AC ölçebilir; hareketli bobinli alet en yaygın tiptir, sapması akımın ortalama değeriyle orantılıdır ve tam skala sapması tipik olarak 50 µA ile 1 mA arasındadır (ekrandan, 00:55:00). Step motorda A, B, C sargıları sırayla sürülünce rotor adım adım döner; sıra C-B-A olunca yön tersine döner (ekrandan, 01:00:00). Adım sayısı bilindiğinden rotorun açısı bilinir; bu yüzden step motorlar robotik konum kontrolünde çok kullanılır.
  > **Ders sonrası not:** Hoca LED'in ve floresan lambanın ısınmayla ışık verdiğini söyledi; ısınmayla ışık veren akkor (flamanlı) lambadır. LED ışığı yarı iletkende elektron-boşluk birleşmesiyle, floresan lamba ise gaz deşarjı ve fosfor kaplamayla üretir.

- **Ölçü aletleri.** Osiloskopta volts/div dikey eksenin, sec/div yatay eksenin kare başına değerini belirler. Örnek ekranda kanal ayarı 200 mV/div, zaman ayarı 100 µs/div, ölçülen periyot 167,0 µs ve frekans 5,988 kHz'dir (ekrandan, 01:05:00); $1/167\ \mu s \approx 5{,}988$ kHz. Multimetrede gerilim ölçmek için uçlar elemana paralel, akım ölçmek için alet devreye seri bağlanır. Basit dijital multimetreler doğrultulmuş işaretin ortalamasını 1,11 ile çarparak sinüsün RMS değerini gösterir; daha gelişmiş aletler gerçek RMS (true r.m.s.) dönüştürücüsü kullanır (ekrandan, 01:10:00).
  > **Ders sonrası not:** Hoca osiloskopla akım, gerilim ve frekans ölçülebildiğini söyledi; osiloskop doğrudan gerilim ölçer, akım bir şönt direnç ya da akım probu ile gerilime çevrilerek görülür. Şebekeyle ilgili cümle altyazıda karışık geçiyor: 220 V şebeke geriliminin kendisi RMS değerdir, tepe değeri $220\sqrt{2} \approx 311$ V'tur.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
