# Ders 7 Çalışma Özeti

## Genel Konular

- Diyotun tanımı ve gösterimi
  - Diyot iki terminalli (iki bacaklı) bir devre elemanıdır; terminal sayısı elemanın bacak bağlantılarını ifade eder (direnç 2, transistör 3 terminallidir).
  - Devre sembolü bir üçgen ve önündeki çizgiden oluşur. Üçgen tarafı anot (A), çizgi tarafı katot (K) ucudur (ekrandan, 00:50:00).
  - Diyot ideal olarak akımı yalnız tek yönde iletir (ekrandan, 00:05:00).
- İdeal diyot karakteristiği
  - Doğru polarma (anot +, katot −): diyot kısa devre gibidir, üzerindeki gerilim 0 V, akımı devre sınırlar. $R_F = V_F / I_F \to 0$ (ekrandan, 00:10:00).
  - Ters polarma (anot −, katot +): diyot açık devre gibidir, akım 0 A, gerilimin tamamı diyotun üzerindedir. $R_R = V_R / I_R \to \infty$ (ekrandan, 00:10:00).
  - Aksi belirtilmedikçe sorularda diyot ideal kabul edilebilir.
  - Diyot tüketici (enerji soğuran) bir elemandır; doğru polarmada akım, dirençte olduğu gibi + uçtan − uca doğru akar.
- Yarı iletkenler ve katkılama (doping)
  - Diyotlarda kullanılan yarı iletken malzemeler silisyum (Si), germanyum (Ge) ve galyum arsenittir (GaAs).
  - Saf yarı iletkenin iletkenliği düşüktür; katkılama ile iletkenlik artırılır.
  - Elektron fazlalığı olan malzeme n tipi, hol (pozitif yük) fazlalığı olan malzeme p tipi yarı iletkendir.
- p-n eklemi ve tükenme bölgesi
  - p ve n tipi malzeme yan yana getirilince hareketli yükler (n'deki elektronlar ve p'deki holler) karşı tarafa geçer.
  - Eklem çevresinde p tarafında negatif, n tarafında pozitif yük birikir; bu bölgeye tükenme bölgesi (depletion region, space charge layer) denir (ekrandan, 00:15:00).
  - Yük dengesizliği eklem boyunca bir potansiyel engeli $V_b$ oluşturur (ekrandan, 00:20:00).
  - Çoğunluk taşıyıcıların difüzyon akımı ile azınlık taşıyıcıların sürüklenme (drift) akımı eşitlenince denge kurulur.
- Polarma durumları
  - Polarmasız (no bias): akım yok, tükenme bölgesi yalnız malzemenin iç yapısından oluşur.
  - Doğru polarma: dış gerilim tükenme bölgesini daraltır; eşik aşılınca engel kalkar ve diyot iletir.
  - Ters polarma: tükenme bölgesi genişler, ters gerilim arttıkça daha da genişler; yalnız çok küçük bir sızıntı akımı akar.
- Diyot akım denklemi
  - $I = I_s\left(\exp\dfrac{eV}{\eta kT} - 1\right)$; $\eta$ malzemeye bağlı 1-2 arası bir sabittir, çoğu zaman $\eta = 1$ alınır (ekrandan, 00:35:00).
  - Denklemde $T$ paydadadır; sıcaklıkla ters orantılı bir etki vardır.
- Gerçek diyot karakteristiği
  - Doğru polarmada iletim eşik geriliminden sonra başlar: Ge ≈ 0,3 V, Si ≈ 0,7 V, GaAs ≈ 1,2 V.
  - Ters polarmada akım sıfır değil, $\mu$A mertebesinde sızıntı akımıdır ($-I_s$); grafikte iki bölgenin ölçeklerinin farklı olduğuna dikkat edilmelidir (ekrandan, 00:40:00).
- Zener diyot
  - Doğru yönde normal (ideal olmayan) diyot gibi çalışır.
  - Ters yönde zener gerilimi $V_Z$'ye kadar yalnız sızıntı akımı akar; $V_Z$ aşılınca ters yönde akım geçer (zener bölgesi).
  - Zener gerilimleri genelde 1,8 V ile 200 V arasındadır.
- Sıcaklık etkisi
  - Sıcaklık artınca doğru polarmadaki eşik gerilimi düşer ve ters sızıntı akımı artar.
  - Eşiği en düşük olan germanyum sıcaklığa daha hassastır.
- Diyot direnci ve modeli
  - DC (statik) direnç: belirli bir çalışma noktasında $R_D = V_D / I_D$ (ekrandan, 00:45:00).
  - AC direnç: karakteristik üzerinde iki nokta arasındaki gerilim farkının akım farkına oranıyla bulunur.
  - Eşdeğer model: ideal diyot + eşik gerilimi kadar ters yönlü bir kaynak (0,3 / 0,7 / 1,2 V) + seri direnç.
- Diğer özellikler
  - Kapasitans etkisi, ters toparlanma süresi (recovery time), veri sayfası (datasheet) bilgileri.
  - Kılıf ve gösterimler: katot ucu gövdedeki çizgi (bant) ile işaretlenir (ekrandan, 00:50:00).
  - Diyot testi: diyot test cihazı, multimetre, eğri izleyici / osiloskop.
  - LED, fotodiyot gibi diyot türleri; diyot dizileri (ortak anot, ortak katot) ve 7 segment gösterge (ekrandan, 00:55:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- İdeal diyotun iki çalışma durumu
  - Doğru polarmada kısa devre, ters polarmada açık devre. Hoca bunu birkaç kez tekrar ederek vurgular; ideal diyotta sıfırın üstündeki her pozitif gerilim diyotu iletime sokar.
- Anot ve katot yönü
  - Anot ucuna +, katot ucuna − bağlanırsa doğru polarma olur. "A"dan (anot, artı) akılda tutulabilir.
- Tükenme bölgesinin davranışı
  - Doğru polarmada daralır ve kaybolur, ters polarmada genişler. Hoca bu kısmın çok önemli olduğunu söyler; transistör ve MOSFET'lerde de aynı p-n eklemi kullanılacaktır.
- İdeal ile gerçek diyot farkı
  - Gerçek diyotta malzemeye göre eşik gerilimi vardır ve ters yönde küçük bir sızıntı akımı akar.
- Diyot dizilerinde ters mantık
  - Ortak anotlu dizide anot + verilir, katotlar toprağa çekilerek kontrol edilir; ortak katotta katot toprağa bağlanır, anotlara gerilim verilerek kontrol edilir.

## Kısa Tekrar Notları

- Diyot: 2 terminal, anot (A) ve katot (K), akımı tek yönde iletir.
- İdeal diyot: doğru polarma = kısa devre ($V_D = 0$); ters polarma = açık devre ($I_D = 0$).
- n tipi: elektron fazlası; p tipi: hol fazlası; p-n eklemi tükenme bölgesi ve potansiyel engeli oluşturur.
- Doğru polarma tükenme bölgesini daraltır; ters polarma genişletir.
- Eşik gerilimleri: Ge 0,3 V, Si 0,7 V, GaAs 1,2 V.
- Diyot denklemi: $I = I_s(e^{eV/\eta kT} - 1)$, çoğu zaman $\eta = 1$.
- Ters polarmada sızıntı akımı $\mu$A mertebesindedir.
- Zener: ters yönde $V_Z$ aşılınca iletir.
- Sıcaklık artışı: eşik düşer, sızıntı akımı artar.
- DC direnç $R_D = V_D/I_D$; AC direnç iki nokta arasındaki $\Delta V / \Delta I$.
- Model: ideal diyot + eşik kaynağı + seri direnç.
- Multimetre testi: bir yönde düşük, ters yönde yüksek direnç; iki yönde de aynıysa diyot bozuktur.
- Ortak anot: katotlarla kontrol; ortak katot: anotlarla kontrol; 7 segment göstergelerde kullanılır.

## Detaylı Açıklamalar

- **İdeal diyot.** Diyot, tek yönde akım geçiren iki uçlu bir elemandır. İdeal diyotta anot ile katot arasındaki gerilim sıfırdan büyükse (doğru polarma) diyot hiçbir engel göstermez, kısa devre gibi davranır; üzerindeki gerilim 0 V olur ve akımı yalnız dış devre sınırlar. Bu yüzden ileri yön direnci $R_F = V_F / I_F$ sıfıra gider. Gerilim negatifse (ters polarma) diyot açık devre gibidir; akım 0 A olur ve uygulanan gerilimin tamamı diyotun üzerine düşer, ters yön direnci $R_R = V_R / I_R$ sonsuza gider (ekrandan, 00:10:00). Diyot bir tüketici olduğundan doğru polarmada akım, dirençteki gibi + uçtan − uca doğru akar.

- **Katkılı yarı iletkenler.** Si, Ge ve GaAs saf halde zayıf iletkendir. Katkılama (doping) ile malzemeye fazladan elektron kazandırılırsa n tipi, hol (pozitif yük) fazlası oluşturulursa p tipi yarı iletken elde edilir. İki tipin iletkenliği de saf malzemeye göre artar. Diyot, akımın yönünü kontrol edebilmek için p ve n tipi malzemenin birleştirilmesiyle üretilir; hoca, eski bilgisayarlardaki (ENIAC) vakum tüplerinin de aynı amaca, tek yönlü ve kontrollü akıma hizmet ettiğini hatırlatır. Ayarlı dirençle akımın büyüklüğü değiştirilebilir ama yönü kontrol edilemez; diyot bu farkı sağlar.

- **p-n eklemi.** p ve n tipi malzeme birleştirildiğinde n tarafındaki iletim bandı elektronları p tarafındaki hollere çekilir ve eklemi geçer. Bunun sonucunda eklemin p tarafında negatif, n tarafında pozitif bir yük katmanı oluşur: tükenme bölgesi (ekrandan, 00:15:00). Slayttaki grafikte yük dağılımı p tarafında negatif, n tarafında pozitif bir basamak; potansiyel ise p'den n'ye doğru yükselip $V_b$ kadar bir engel oluşturur (ekrandan, 00:20:00). Çoğunluk taşıyıcıların difüzyon akımı ile azınlık taşıyıcıların sürüklenme akımı eşitlenince bölge dengeye gelir; elde tutulan polarmasız bir diyotta durum budur.

- **Doğru ve ters polarma.** Anoda (p tarafı) +, katoda (n tarafı) − verildiğinde kaynağın + ucu p'deki holleri, − ucu n'deki elektronları eklem yönünde iter. Tükenme bölgesi iki taraftan zorlanarak daralır ve uygulanan gerilim engel gerilimini aşınca kaybolur; artık diyot iletir. Ters polarmada (katoda +, anoda −) hareketli yükler eklemden uzaklaşır, tükenme bölgesi uygulanan ters gerilimle orantılı olarak genişler ve yalnız çok küçük bir sızıntı akımı akar (ekrandan, 00:25:00 ve 00:30:00).

- **Gerçek diyot karakteristiği ve diyot denklemi.** Gerçek diyotta engeli kaldırmak için malzemeye bağlı bir eşik gerilimi gerekir: Ge için yaklaşık 0,3 V, Si için 0,7 V, GaAs için 1,2 V. Slayttaki grafikte ticari bir diyot yaklaşık 0,7 V civarında hızla iletime geçer; ters bölgede akım $\mu$A ölçeğinde, yaklaşık $-I_s$ değerinde sabit kalır (ekrandan, 00:40:00). Akım yaklaşık olarak $I = I_s\left(\exp\frac{eV}{\eta kT} - 1\right)$ ile verilir; burada $e$ elektron yükü, $V$ uygulanan gerilim, $k$ Boltzmann sabiti, $T$ mutlak sıcaklık, $\eta$ ise 1-2 arası malzeme sabitidir (ekrandan, 00:35:00).

- **Zener diyot ve sıcaklık.** Zener diyot doğru yönde normal diyot gibidir. Ters yönde $V_Z$ zener gerilimine kadar yalnız sızıntı akımı akar, $V_Z$ aşılınca ters yönde akım geçmeye başlar; bu bölgeye zener bölgesi denir. Hoca örnek olarak 50 V zener gerilimli bir diyotun 50 V üstünde ters akım geçirdiğini söyler. Sıcaklık arttığında eşik gerilimi düşer (hoca örneği: 25 °C'de 1,2 V olan eşik 50 °C'de 1,1 V civarına inebilir) ve ters sızıntı akımı artar.

- **Direnç, model ve diğer özellikler.** Belirli bir DC çalışma noktasında diyotun statik direnci $R_D = V_D / I_D$'dir (ekrandan, 00:45:00). AC'de karakteristik üzerindeki iki nokta arasındaki gerilim farkı akım farkına bölünür. Diyot; ideal diyot, eşik gerilimi kadar ters yönlü bir kaynak ve seri bir dirençle modellenebilir: örneğin 0,8 V doğru polarma uygulandığında 0,7 V'luk engel aşılır ve devre iletir. Diyotlar kapasitans etkisi gösterir ve tersten doğruya geçişte hemen iletime girmez (ters toparlanma süresi). Veri sayfalarında sıcaklığa göre ileri gerilim, ileri ve ters akım, toparlanma süresi ve çalışma sıcaklığı bilgileri bulunur.

- **Test, diyot türleri ve diyot dizileri.** Multimetrenin + probu anoda, − (COM) probu katoda konduğunda düşük, tersinde yüksek direnç okunmalıdır; iki yönde de düşük ya da iki yönde de yüksek direnç okunuyorsa diyot bozuktur. LED'ler doğru polarmada akım geçince ışık verir. Diyot dizilerinde ortak anotlu yapıda ortak uca (slaytta 14 numaralı uç) + verilir, hangi katot toprağa çekilirse o diyot iletir; ortak katotlu yapıda ortak uç toprağa bağlanır, gerilim verilen anotun diyotu iletir (ekrandan, 00:55:00). 7 segment göstergelerin her segmenti bir diyottur ve gösterge ortak anot ya da ortak katot yapıdadır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
