# Ders 21 Çalışma Özeti

## Genel Konular

- Konunun yeri ve FET ailesi
  - Diyot ve BJT (ortak beyz, ortak emetör, ortak kolektör bağlantıları) konularından sonra alan etkili transistörlere (FET, Field Effect Transistor) geçilir. Bu derste JFET ile D-tipi ve E-tipi MOSFET'in yapısı ve karakteristikleri anlatılır; FET'lerin ortak kapı (gate), ortak savak (drain) ve ortak kaynak (source) bağlantıları ve soru çözümleri sonraki derslere bırakılır.
  - Türler: JFET (Junction FET), MOSFET (Metal Oxide Semiconductor FET); MOSFET'in iki tipi D-MOSFET (Depletion, boşaltmalı) ve E-MOSFET (Enhancement, zenginleştirmeli).
- FET ile BJT karşılaştırması (ekrandan, 00:05:00)
  - Benzerlikler: ikisi de yükselteç (amplifier), anahtarlama elemanı ve empedans uydurma devresi olarak kullanılır.
  - Farklar:
    - FET gerilim kontrollüdür (kontrol büyüklüğü $V_{GS}$), BJT akım kontrollüdür (kontrol büyüklüğü $I_B$).
    - FET'in giriş empedansı daha yüksektir; BJT daha yüksek kazanç sunar.
    - FET sıcaklık değişimlerine daha az duyarlıdır ve entegre devrelere (IC) daha kolay yerleştirilir.
    - FET statik elektriğe BJT'den daha duyarlıdır.
- JFET yapısı (ekrandan, 00:15:00)
  - n-kanallı ve p-kanallı iki tipi vardır; n-kanallı daha yaygındır.
  - Üç uç: drain (D) ve source (S) n-kanala, gate (G) p-tipi malzemeye bağlıdır. BJT ile eşleme: gate beyze, drain ve source kolektör ile emetöre karşılık gelir.
  - p-gate ile n-kanal arasında boşluk (depletion) bölgesi oluşur; bütün kontrol bu bölgenin genişliğinin değişmesiyle olur. Omik kontaklar uçları yarı iletkene bağlar.
  - Su musluğu benzetmesi: source kaynak, drain suyun akıp gittiği yer (lavabo gideri), gate musluğun kolu; gate gerilimi source'tan drain'e akan akımın miktarını ayarlar.
- JFET çalışma durumları
  - $V_{GS} = 0$, $V_{DS}$ artırılıyor (ekrandan, 00:20:00): kanaldaki elektronlar gate'teki deliklerle birleşir, boşluk bölgesi büyür, kanal daralır ve kanal direnci artar; buna rağmen $V_{DS}$ arttığı için $I_D$ artar. $V_{DS} = V_P$ olduğunda kanal kısılır (pinch-off), akım $I_{DSS}$ değerinde sabitlenir; bundan sonra $V_{DS}$ artsa da $I_D$ artmaz.
  - $V_{GS} < 0$ (n-kanal için, ekrandan, 00:25:00 ve 00:30:00): boşluk bölgesi daha da büyür, kısılma daha düşük $V_{DS}$ ve daha düşük akımda olur, doyum akımı $I_{DSS}$'nin altına iner. $V_{GS}$ yeterince negatif olunca ($V_{GS} = V_P$, slayttaki örnekte $-4$ V) $I_D = 0$ olur; bu gerilime $V_P$ ya da $V_{GS(off)}$ denir.
  - Bölgeler: kısılmadan önceki kısım omik bölge, sonrası doyum (saturation) bölgesi.
  - Çok yüksek $V_{DS}$ değerlerinde kırılma (breakdown) olur: $V_{DS} > V_{DS\max}$ ise $I_D$ kontrolsüz artar ve eleman bozulur; $V_{DS\max}$ veri sayfasında verilir.
  - Gerilim kontrollü direnç: omik bölgede drain-source direnci $V_{GS}$ ile ayarlanır, $r_d = \dfrac{r_o}{(1 - V_{GS}/V_P)^2}$ ($r_o$: $V_{GS} = 0$ iken direnç). <!-- BELİRSİZ: bu slaytın karesi yok; formül hocanın anlatımından ve standart kaynaktaki biçiminden kuruldu. -->
  - p-kanallı JFET'te polariteler terstir: gate n-tipidir, kanalı kısmak için pozitif $V_{GS}$ verilir, $V_{DS}$ negatiftir.
  - Sembol: ok n-kanalda kanala doğru (içe), p-kanalda dışa bakar.
- JFET transfer karakteristiği (ekrandan, 00:35:00 ve 00:40:00)
  - Shockley denklemi: $I_D = I_{DSS}\left(1 - \dfrac{V_{GS}}{V_P}\right)^2$. $I_{DSS}$ ve $V_P$ veri sayfasından okunur.
  - BJT'de giriş-çıkış ilişkisi tek bir $\beta$ ile kurulurken JFET'te ilişki doğrusal değildir ve iki parametreye bağlıdır.
  - Transfer eğrisi, sağdaki çıkış karakteristiklerinden ($I_D$-$V_{DS}$) her $V_{GS}$ için doyum akımı okunup soldaki $I_D$-$V_{GS}$ eksenine taşınarak çizilir.
  - Hızlı çizim noktaları: $V_{GS} = 0 \Rightarrow I_D = I_{DSS}$; $V_{GS} = V_P \Rightarrow I_D = 0$; $V_{GS} = V_P/2 \Rightarrow I_D = I_{DSS}/4$; $V_{GS} \approx 0{,}3V_P \Rightarrow I_D \approx I_{DSS}/2$.
- JFET testi (ekrandan, 00:45:00)
  - Eğri izleyici (curve tracer) çeşitli $V_{GS}$ değerleri için $I_D$-$V_{DS}$ eğrilerini gösterir; özel FET test cihazları $I_{DSS}$ değerini gösterir. Katalog değerinden sapma arıza belirtisidir.
- D-tipi MOSFET (ekrandan, 00:50:00)
  - n-kanallı yapıda n-tipi drain ve source arasında kanal, p-tipi alt taban (substrate) ve gate ile kanal arasında silisyum dioksit yalıtkan katman vardır; substrate ayrı bir uç olarak çıkabilir ya da source'a bağlanır.
  - Boşaltma (depletion) modu: $V_{GS} < 0$, JFET ile aynı davranış.
  - Zenginleştirme (enhancement) modu: $V_{GS} > 0$, $I_D$ $I_{DSS}$'nin üstüne çıkar; JFET bu bölgede çalışamaz. Shockley denklemi bu bölgede de geçerlidir.
  - Sembol: n-kanalda ok içe, p-kanalda dışa; kanal düz çizgiyle gösterilir.
- E-tipi MOSFET (ekrandan, 00:55:00)
  - Drain ile source arasında önceden oluşturulmuş kanal yoktur.
  - Akım ancak $V_{GS}$ eşik gerilimini ($V_T$, threshold) geçince akmaya başlar; $V_{GS} < V_T$ iken $I_D = 0$.
  - $I_D = k(V_{GS} - V_T)^2$, $k = \dfrac{I_{D(on)}}{(V_{GS(on)} - V_T)^2}$, $V_{DS(sat)} = V_{GS} - V_T$.
  - Slayttaki örnekte $V_T = 2$ V'tur (bu değerde $I_D$ oluşmaz).
  - p-kanallı E-MOSFET'te $V_{GS}$ negatif bir eşiğin ötesine geçince iletim başlar.
  - Sembolde kanal kesikli çizgiyle gösterilir (D-tipinde düz).
- Diğer MOSFET yapıları
  - MOSFET'ler statik elektriğe karşı hassastır; statik olmayan ortamda çalışmak gerekir.
  - VMOS (Vertical MOSFET): dikey yapı ve geniş yüzey alanı sayesinde yüksek akımları kontrol edebilir.
  - CMOS: n-kanallı ve p-kanallı MOSFET'lerin ortak gate, drain ve source uçlarıyla birlikte kullanılmasıdır; tek bir giriş gerilimi çok sayıda MOSFET'i birlikte kontrol eder. Bellekler (RAM) CMOS mimarisiyle üretilir.
- Özet tablo (ekrandan, 01:00:00)
  - JFET: $I_G = 0$, $I_D = I_S$, $I_D = I_{DSS}(1 - V_{GS}/V_P)^2$, eğri $V_P$ ile $0$ arasında.
  - D-MOSFET: aynı denklem, eğri $V_{GS} > 0$ tarafında $I_{DSS}$'nin üstüne devam eder.
  - E-MOSFET: $I_D = k(V_{GS} - V_{GS(Th)})^2$, eğri yalnız eşikten sonra başlar.

## Hocanın Özellikle Vurguladığı Kısımlar

- FET gerilim kontrollü, BJT akım kontrollüdür
  - Hoca bunun "kesinlikle unutulmaması gereken" ilk fark olduğunu söyler: BJT'de kontrol $I_B$ ile, FET'te gate-source gerilimi $V_{GS}$ ile yapılır.
- Sıcaklık ve statik elektrik
  - BJT'ler sıcaklıktan çok etkilenir; işlemcilerin üzerindeki büyük fanlar ve sıvı soğutma bu yüzden vardır. FET'ler sıcaklığa daha dayanıklıdır, bu yüzden IC'lerde tercih edilir; ama gerilim kontrollü oldukları için statik elektriğe çok duyarlıdırlar.
- Kanal tipine göre $V_{GS}$ işareti
  - n-kanallı JFET'te gate p-tipidir ve kanalı kısmak için $V_{GS}$ negatif verilir; p-kanallıda tersidir. Grafikleri okurken önce kanal tipine bakılmalıdır.
- Transfer eğrisi ve Shockley denklemi
  - Sorular genellikle bu grafiği oluşturmak ya da grafikten yorum yapmak üzerine kurulur. $I_{DSS}$ ve $V_P$ katalogdan alınır, ara noktalar formülle bulunur. Kestirme oranları ezberlemeye gerek olmadığını, formülün bilinmesinin yeterli olduğunu söyler.
- E-MOSFET'te Shockley denklemi kullanılmaz
  - E-tipinde $I_{DSS}$-$V_P$ formülü değil, eşik gerilimli $k(V_{GS} - V_T)^2$ formülü kullanılır; önce $V_{GS}$'nin eşiği geçip geçmediği kontrol edilir.
- Bacak sırası
  - Kılıf bacak numaraları verildiyse ona göre hareket edilmelidir; hoca kendi slaytındaki bacak sırasında hata olabileceğini belirtir.

## Kısa Tekrar Notları

- FET türleri: JFET, D-MOSFET, E-MOSFET.
- FET: gerilim kontrollü, yüksek giriş empedansı, sıcaklığa az duyarlı, statiğe çok duyarlı. BJT: akım kontrollü, yüksek kazanç.
- JFET uçları: gate (beyz karşılığı), drain ve source (kolektör ve emetör karşılığı).
- $V_{GS} = 0$ iken $V_{DS} = V_P$ noktasında kısılma, akım $I_{DSS}$.
- $V_{GS}$ negatifleştikçe (n-kanal) doyum akımı düşer; $V_{GS} = V_P$ iken $I_D = 0$.
- Omik bölge: kısılmadan önce; doyum bölgesi: kısılmadan sonra; $V_{DS} > V_{DS\max}$: kırılma.
- $I_D = I_{DSS}(1 - V_{GS}/V_P)^2$ (JFET ve D-MOSFET).
- $V_{GS} = V_P/2 \Rightarrow I_{DSS}/4$; $V_{GS} = 0{,}3V_P \Rightarrow \approx I_{DSS}/2$.
- D-MOSFET: $V_{GS} > 0$ ile zenginleştirme, $I_D > I_{DSS}$.
- E-MOSFET: $I_D = k(V_{GS} - V_T)^2$, $V_{GS} < V_T$ iken $I_D = 0$, $V_{DS(sat)} = V_{GS} - V_T$.
- Sembol: ok n-kanalda içe, p-kanalda dışa; E-tipinde kanal kesikli çizgi.

## Detaylı Açıklamalar

- **FET'in BJT'den farkı.** BJT'de mikroamper düzeyindeki beyz akımı $\beta$ (50-100 gibi) katıyla kolektör akımını kontrol eder. FET'te ise kontrol bir akımla değil, gate ile source arasındaki gerilimle yapılır. Gate girişinden pratikte akım çekilmez ($I_G = 0$), bu da FET'in çok yüksek giriş empedansını açıklar. Bu özellik FET'i yüksek dirençli kaynakların sürüldüğü devrelerde avantajlı kılar; BJT ise daha yüksek kazanç sağlar.

- **JFET'in iç yapısı ve kısılma.** n-kanallı JFET'te n-tipi bir kanalın iki yanında p-tipi gate bölgeleri vardır. p-n eklemlerinde oluşan boşluk bölgeleri kanalın iletken genişliğini belirler. $V_{GS} = 0$ iken $V_{DS}$ artırıldığında drain tarafında ters kutuplama büyür, boşluk bölgeleri genişler ve kanal daralır. Kanal direnci artsa da uygulanan gerilim arttığı için akım bir süre artar. $V_{DS}$ kısılma gerilimine ulaştığında boşluk bölgeleri neredeyse birleşir; akım bu noktada $I_{DSS}$ değerinde sabitlenir. Grafikte bu sınır "kısılma noktalarının yeri" kesikli çizgisiyle gösterilir; solu omik bölge, sağı doyum bölgesidir (ekrandan, 00:30:00).

  > **Ders sonrası not:** Hoca anlatımda $I_D$'nin "kanal direnci arttığı için" arttığını söyler. Slaytta yazdığı gibi doğrusu şudur: kanal direnci artmasına rağmen $V_{DS}$ arttığı için $I_D$ artar (ekrandan, 00:20:00).

- **Negatif $V_{GS}$'nin etkisi.** n-kanallı JFET'te gate'e source'a göre negatif gerilim verilince p-n eklemi ters kutuplanır ve boşluk bölgesi $V_{DS}$ uygulanmadan önce de genişler. Bu yüzden kısılma daha erken, daha düşük akımda olur. Slayttaki karakteristikte $I_{DSS} = 8$ mA'dır; $V_{GS} = -1$ V için doyum akımı yaklaşık $4{,}5$ mA, $-2$ V için $2$ mA, $-3$ V için yaklaşık $0{,}5$ mA'dır ve $V_{GS} = -4$ V'ta akım sıfıra iner, yani $V_P = -4$ V'tur (ekrandan, 00:30:00).

- **Shockley denklemi ile transfer eğrisi.** $I_D = I_{DSS}(1 - V_{GS}/V_P)^2$ denklemi giriş gerilimi ile çıkış akımı arasındaki karesel ilişkiyi verir. Eğri çizmek için iki uç nokta ($V_{GS} = 0$'da $I_{DSS}$, $V_{GS} = V_P$'de $0$) ve birkaç ara nokta yeterlidir. $V_{GS} = V_P/2$ konursa parantez $1/2$, karesi $1/4$ olur ve $I_D = I_{DSS}/4$ bulunur. Slayttaki örnekte $V_{GS} = -1$ V için $I_D = 8(1 - (-1)/(-4))^2 = 8 \cdot 0{,}75^2 = 4{,}5$ mA'dır (ekrandan, 00:40:00; python ile kontrol edildi). JFET'te akım $I_{DSS}$'nin üstüne çıkamaz, $V_{GS}$ de $V_P$'nin ötesine geçince akım sıfırda kalır.

  > **Ders sonrası not:** Hoca $V_{GS} = V_P/4$ için sonucun "%33 kadar" olacağını söyler; doğrusu $(1 - 1/4)^2 = 9/16 \approx 0{,}56$, yani $I_D \approx 0{,}56\,I_{DSS}$'dir. $V_{GS} = V_P/3$ için sonuç $(2/3)^2 = 4/9 \approx 0{,}44\,I_{DSS}$'dir; slaytlarda $I_{DSS}/2$'ye karşılık gelen nokta $V_{GS} \approx 0{,}3V_P$ olarak verilir ($0{,}7^2 = 0{,}49$) (ekrandan, 00:50:00). Değerler python ile kontrol edildi.

- **D-tipi MOSFET.** Yapısında önceden oluşturulmuş bir kanal bulunduğundan $V_{GS} = 0$ iken $I_{DSS}$ akar. Negatif $V_{GS}$'de JFET gibi davranır (boşaltma modu). Pozitif $V_{GS}$'de ise kanala daha fazla taşıyıcı çekilir ve akım $I_{DSS}$'yi aşar (zenginleştirme modu). Slaytta $I_{DSS} = 8$ mA, $V_P = -6$ V olan elemanda $V_{GS} = +1$ V için $I_D = 10{,}9$ mA görülür (ekrandan, 00:50:00); Shockley denklemi $8(1 + 1/6)^2 \approx 10{,}89$ mA verir (python ile kontrol edildi, derste hesaplanmadı).

- **E-tipi MOSFET.** Kanal yoktur; gate'e eşik geriliminden büyük pozitif gerilim verildiğinde (n-tipi için) kanal oluşur ve akım akar. Slayttaki karakteristikte $V_{GS} = V_T = 2$ V'ta akım yoktur, $V_{GS} = +8$ V'ta $I_D = 10$ mA'dır (ekrandan, 00:55:00). $k$ sabiti veri sayfasındaki bir çalışma noktasından ($I_{D(on)}$, $V_{GS(on)}$) hesaplanır; birkaç $V_{GS}$ değeri için $I_D$ bulunarak transfer eğrisi çizilir.

- **CMOS.** Ortak gate'e bağlı n-kanallı ve p-kanallı MOSFET çiftlerinden oluşur. Hocanın anlatımına göre tek bir giriş gerilimi çok sayıda MOSFET'i aynı anda kontrol eder ve bu mimari bellek (RAM) gibi yoğun entegre devrelerde kullanılır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
