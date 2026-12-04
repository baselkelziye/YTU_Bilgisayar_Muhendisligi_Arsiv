# Ders 3 Çalışma Özeti

## Genel Konular

- Diyotlu dalga şekillendirme devrelerine genel bakış
  - Bir diyot, bir DC kaynak ve bir dirençle, elemanların seri ya da paralel kola konmasına ve kaynağın yönüne göre çok farklı çıkış dalga şekilleri elde edilir (ekrandan, 00:05:00).
  - Girişte sinüzoidal işaret yerine üçgen ya da kare dalga da kullanılabilir; önemli olan devrenin mantığını kavrayıp doğru çıkış dalga şeklini çizebilmektir.
  - İdeal diyotun yanında ideal olmayan durum da bilinmelidir: silisyum diyot iletimdeyken üzerinde yaklaşık $0{,}7$ V düşer ve bu gerilim hesaba katılır.
- Kenetleyici (clamper) devreleri
  - Slayttaki tanım: bir diyot ve bir kondansatör birleştirilerek AC bir işaret belirli bir DC düzeyine "kenetlenir" (ekrandan, 00:05:00).
  - "Clamp" mengene (işi sıkıştıran tezgâh aleti) demektir; devre de işareti bir yerden sıkıştırıp dalga şeklini kaydırıyormuş gibi düşünülebilir.
  - Slayttaki devre: giriş $v_i$, seri kondansatör $C$, çıkışa paralel diyot ve direnç $R$; çıkış $v_o$ diyot ve direnç uçlarından alınır (ekrandan, 00:05:00).
  - Giriş: $0$–$T/2$ arasında $+V$, $T/2$–$T$ arasında $-V$ olan kare dalga. Çıkış: ilk yarıda $0$, ikinci yarıda $-2V$ (ekrandan, 00:05:00).
  - Pozitif yarıda diyot iletir, kondansatör yaklaşık $V$'ye dolar; diyot çıkışı kısa devre ettiği için $v_o \approx 0$ olur.
  - Negatif yarıda diyot kesimdedir; dolu kondansatör girişe seri bir kaynak gibi davranır ve $-V$ ile kondansatörün $-V$'si toplanarak $v_o = -2V$ olur.
  - Gerçekte kondansatör bu yarıda $R$ üzerinden boşalmaya başlar; slayttaki dalga şekli, $RC$ zaman sabiti yarım periyoda göre çok büyük seçilmiş varsayımıyla çizilmiştir.
  - Önyargılı (biased) kenetleyicilerde devreye ayrıca bir DC kaynak (derste $-10$ V'luk bir örnek) eklenir; mantık aynıdır. <!-- BELİRSİZ: önyargılı kenetleyici slaytının devreleri ve değerleri karelerde görünmüyor -->
- Zener diyotlar
  - Normal diyot ileri yönde yaklaşık $0{,}7$ V'tan sonra iletir, ters yönde belli bir gerilime kadar iletmez; ters yönde belli bir gerilimden sonra akım akıttığı görülmüş ve bu bölge ayarlanabilir bir sabit gerilimle kullanılmak üzere Zener diyot geliştirilmiştir.
  - Zener ters kutuplamada, Zener geriliminde ($V_Z$) çalıştırılan diyottur (ekrandan, 00:20:00). $V_Z$ pozitif bir değer olarak tanımlanır.
  - $V_i \ge V_Z$ ise Zener "on": üzerindeki gerilim $V_Z$'dir ve sabit bir gerilim kaynağı gibi davranır; Zener akımı $I_Z = I_R - I_{RL}$, gücü $P_Z = V_Z I_Z$ (ekrandan, 00:20:00).
  - $V_i < V_Z$ ise Zener "off": açık devre gibi davranır (ekrandan, 00:20:00).
  - Slayttaki temel devre: $V_i$ kaynağı, seri $R$, paralelinde Zener ($V_Z$, en büyük güç $P_{ZM}$) ve yük direnci $R_L$ (ekrandan, 00:20:00).
- Zener ile aşırı gerilim koruması
  - Yük en çok 20 V'a dayanıyorsa ona paralel $V_Z = 20$ V'luk Zener konur; giriş 100 V iken yük 20 V'ta kalır, seri direnç 80 V'u üstlenir (ekrandan, 00:25:00).
  - Girişte 150 V'luk bir tepe oluşursa yük yine 20 V'ta kalır, dirence 130 V düşer. Direnç dayanamazsa yanar ve açık devre olur; pahalı yük korunur, yalnız ucuz direnç değiştirilir.
- Gerilim çoklayıcılar ve diyot uygulamaları
  - Kondansatör ve diyotlarla gerilim katlayıcılar kurulur: $V_m$ girişten $2V_m$ (çiftleyici), ayrıca 3 ve 4 katı çıkış veren yapılar vardır. Genel bilgi olarak verildi.
  - Diyot uygulamaları: AC'den DC'ye doğrultma (adaptörler, şarj devreleri, televizyon içindeki çeviriciler), koruma devreleri (aşırı akım, ters polarite koruması), röle devrelerinde endüktif geri tepme ("inductive kick") koruması.
  - Zener uygulamaları: aşırı gerilim koruması ve referans gerilim.
- BJT transistörün yapısı
  - Diyot tek bir PN ekleminden oluşur; transistörde iki eklem vardır: iki P arasına bir N (PNP) ya da iki N arasına bir P (NPN) yerleştirilir (ekrandan, 00:30:00).
  - Üç uç vardır: emetör (E, "yayan"), baz (B), kolektör (C, "toplayan"). Baz daima ortadaki katmana bağlanır (ekrandan, 00:30:00).
  - Her iki eklemde de bir fakirleşmiş bölge (depletion region) ve bir potansiyel engeli oluşur.
- Akım ilişkisi ve sembol
  - Her iki tipte de $I_E = I_C + I_B$; transistör bir düğüm gibi düşünülür.
  - Sembolde ok daima emetöre çizilir ve N tipi malzemeyi gösterir: ok dışarı (emetörün N tarafına) bakıyorsa NPN, içeri (bazın N olduğu tarafa) bakıyorsa PNP'dir (ekrandan, 00:35:00).
  - NPN'de akım kolektörden girer, emetörden çıkar, baz akımı içeri girer; PNP'de emetörden girer, kolektör ve bazdan çıkar (ekrandan, 00:35:00).
- Ortak bazlı (common-base) bağlantı
  - Ortak uç toprağa ya da en düşük gerilime bağlanır; baz ortak ise ortak bazlı yapıdır. Baz hem girişte (emetör-baz) hem çıkışta (kolektör-baz) ortaktır (ekrandan, 00:40:00).
  - Slayttaki devrelerde $V_{EE}$ emetör-baz, $V_{CC}$ kolektör-baz kaynağıdır; baz toprağa bağlıdır (ekrandan, 00:35:00).
- Transistörün iki temel kullanımı
  - Yükselteç (amplifier): giriş işaretini yükseltir; örneğin uydularda çok zayıf işaretlerin yükseltilmesi.
  - Anahtar (switch): 0-5 V mantık düzeylerini üretir; mikroişlemciler, bellekler ve VE/VEYA kapıları anahtar modunda çalışan transistörlerden oluşur.
- Ortak bazlı yükselteç karakteristikleri
  - Giriş karakteristiği: $I_E$–$V_{BE}$ eğrisi, $V_{CB} = 1, 10, 20$ V için çizilir (ekrandan, 00:40:00). Baz-emetör eklemi bir diyottur; $V_{BE} \approx 0{,}7$ V'ta akım hızla artar.
  - Çıkış karakteristiği: $I_E = 0$–$7$ mA için $I_C$–$V_{CB}$ eğrileri (ekrandan, 00:45:00).
  - Doyum (saturation) bölgesi: akım var, gerilim yok gibi; transistör tamamen iletimde.
  - Kesim (cutoff) bölgesi: $I_E = 0$, akım yok, gerilim var; transistör kapalı.
  - Aktif bölge: yükselteç olarak çalışılan bölge.
- Yaklaşıklıklar
  - $I_B$ çok küçük olduğundan $I_C \approx I_E$.
  - Baz-emetör gerilimi $V_{BE} \approx 0{,}7$ V kabul edilir.
  - $\alpha = I_C / I_E$; 1'e yakın, derste 0,9 ile 1 arası verildi.

## Hocanın Özellikle Vurguladığı Kısımlar

- Diyotlu dalga şekillendirme devrelerinde amaç ezber değil mantık
  - Sınavda farklı giriş dalga şekilleri (sinüs, üçgen, kare) ve farklı diyot/kaynak yerleşimleri gelebilir; doğru çıkışı mantığını kavrayarak çizebilmek gerekir.
  - İdeal olmayan diyotta $0{,}7$ V'luk düşüm hesaba katılmalıdır.
- Kenetleyicide kondansatörü bir kaynak gibi düşünmek
  - Kondansatör pozitif yarıda dolan, negatif yarıda girişe seri bir gerilim kaynağına dönüşen eleman gibi düşünülmelidir; kenetleyici, kırpıcılardan (clipper) biraz daha fazla düşünmeyi gerektirir.
- Zener'in iki durumu
  - Gerilim $V_Z$'nin altındaysa açık devre, üstündeyse sabit $V_Z$ kaynağı; fazlası seri dirence düşer.
- Transistör sembolünde ok
  - Ok daima emetördedir ve N tipi malzemeyi gösterir; tip, okun yönünden okunur.
- Transistörün iki görevi
  - Yükseltme ve anahtarlama; bunlar akılda tutulmalıdır.

## Kısa Tekrar Notları

- Kenetleyici: $C$ seri, diyot ve $R$ paralel; $\pm V$ kare dalga girişte çıkış $0$ ve $-2V$ olur (diyot yönü slayttaki gibi).
- Kenetleyici çözümünde $RC \gg T/2$ varsayılır; kondansatör yarım periyotta belirgin boşalmaz.
- Zener ters kutuplamada çalışır; $V_i \ge V_Z$: on, gerilim $V_Z$; $V_i < V_Z$: off, açık devre.
- $I_Z = I_R - I_{RL}$, $P_Z = V_Z I_Z$.
- Zener korumasında fazla gerilim seri dirence düşer: $V_R = V_i - V_Z$.
- Gerilim katlayıcılar: $V_m \rightarrow 2V_m, 3V_m, 4V_m$.
- BJT: NPN ve PNP; uçlar E, B, C; baz ortadaki katman.
- $I_E = I_C + I_B$, $I_C \approx I_E$, $V_{BE} \approx 0{,}7$ V, $\alpha = I_C/I_E \approx 1$.
- Sembolde ok emetördedir ve N tarafını gösterir.
- Bölgeler: doyum (akım var, gerilim ~0), kesim (akım ~0), aktif (yükselteç).

## Detaylı Açıklamalar

- Kenetleyicinin çalışması
  - Slayttaki devrede giriş kare dalgası ilk yarı periyotta $+V$'dir. Diyot iletir ve çıkış uçlarını kısa devre eder; bu sırada kondansatör hızla girişteki $V$ değerine dolar ve çıkış $0$ olur. İkinci yarı periyotta giriş $-V$'ye iner; diyot ters kutuplanır, iletmez. Kondansatör üzerindeki $V$ gerilimi girişle aynı yönde seri bağlı bir kaynak gibi davranır ve çıkışta $-V - V = -2V$ görülür (ekrandan, 00:05:00; ekrandan, 00:10:00).
  - Hoca, gerçek devrede bu yarıda kondansatörün $R$ üzerinden boşalmaya başlayacağını ve çıkışın yavaşça azalacağını, slayttaki ideal dalga şeklinin çok büyük bir kondansatör varsayımıyla çizildiğini belirtti. Böylece işaretin şekli korunur, yalnız DC düzeyi kayar.
  - Hoca tahtaya kondansatörün DC'ye karşı davranışını (dolup belli bir düzeye ulaşması) ve sinüzoidal işarete karşı davranışını ayrıca çizdi (ekrandan, 00:10:00).
- Zener diyotun mantığı
  - Normal diyot ters yönde çok yüksek gerilime kadar iletmez; ama belli bir ters gerilimden sonra akım akıtır. Bu davranış, diyot ters bağlanıp belirli bir gerilimde akım akıtan bir elemana dönüştürülerek Zener diyotta kullanılır. Sembolde gerilim ters yönde tanımlandığı için $V_Z$ pozitif yazılır (ekrandan, 00:20:00).
  - Hocanın sözlü örneği: giriş, iki eşit direnç ($R$, ör. 1 kΩ) ve alttaki dirence paralel $V_Z = 5$ V'luk Zener. Giriş 5 V iken bölücü Zener uçlarına 2,5 V verir; bu $V_Z$'den küçük olduğu için Zener açık devredir. Giriş 15 V olunca bölücü 7,5 V vermek ister; Zener ise 5 V'u aşmaya izin vermez, üzerinde 5 V tutar ve geri kalan 10 V seri dirence düşer.
  - Koruma örneği (ekrandan, 00:25:00): $V_i = 100$ V, yük $R_L$ en çok 20 V'a dayanıyor, $V_Z = 20$ V. Yük 20 V'ta kalır, $R$'ye $100 - 20 = 80$ V düşer. Kaynakta 150 V'luk bir tepe olursa $R$'ye $150 - 20 = 130$ V düşer. Direnç en çok 100 V'a dayanacak biçimde seçilmişse yanar ve açık devre olur; değerli yük (televizyon, buzdolabı gibi) korunur, yalnız ucuz direnç değiştirilir. Korumalı prizler bu mantıkla çalışır.
- Transistör yapısı ve akımlar
  - Slayttaki yapıda PNP için p-n-p, NPN için n-p-n katmanları, ortada ince baz katmanı ve $V_{EE}$, $V_{CC}$ kaynakları gösterilir (ekrandan, 00:30:00). Hoca bunu tahtada diyotun P-N yapısıyla karşılaştırdı.
  - NPN'de kolektöre pozitif gerilim, emetöre negatif uç ya da toprak bağlanır; akım kolektörden girip emetörden çıkar. PNP'de durum terstir: emetörden akım girer, baz ve kolektörden çıkar. Her iki durumda da $I_E = I_C + I_B$ geçerlidir (ekrandan, 00:35:00).
  - Baz akımı kolektör akımına göre çok küçüktür; bu yüzden baz, kolektör ile emetör arasındaki akımı düzenleyen bir kontrol ucu gibi çalışır ve $I_C \approx I_E$ alınır.
- Ortak bazlı yükselteç
  - Giriş karakteristiğinde $I_E$, $V_{BE}$'nin fonksiyonu olarak $V_{CB}$'nin farklı değerleri için çizilir. Baz-emetör eklemi bir diyot olduğundan $V_{BE}$ yaklaşık 0,7 V'a ulaşınca $I_E$ hızla artar; $V_{CB}$ büyüdükçe eğri dikleşir (ekrandan, 00:40:00).
  - Çıkış karakteristiğinde $I_C$, $V_{CB}$'nin fonksiyonudur; her eğri bir $I_E$ değeri içindir. Aktif bölgede $I_C$ yaklaşık $I_E$'ye eşit ve $V_{CB}$'den neredeyse bağımsızdır. $V_{CB}$'nin 0'ın biraz altındaki dar bölgesi doyum, $I_E = 0$ eğrisinin altı kesim bölgesidir (ekrandan, 00:45:00).
  - Transistördeki bu çok parametreli yapı (gerilimler $V_{BE}$, $V_{CB}$ ve akımlar $I_E$, $I_C$, $I_B$), diyotun tek $V$–$I$ eğrisine göre daha fazla karakteristik eğri çizmeyi gerektirir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
