# Ders 23 Çalışma Özeti

## Genel Konular

- FET'lerin temel çalışma ilkesinin tekrarı
  - BJT akım kontrollü bir elemandır: taban akımı $I_B$ değiştirilerek kolektör-emetör akımı kontrol edilir.
  - FET (alan etkili transistör) gerilim kontrollü bir elemandır: kapı-kaynak gerilimi $V_{GS}$ ile savak-kaynak (drain-source) akımı $I_D$ kontrol edilir.
  - Türleri: JFET, D-tipi (azaltmalı, depletion) MOSFET ve E-tipi (artırmalı, enhancement) MOSFET.
  - N kanallı JFET'te kapı P tipidir; eleman çalışsın diye kapı-kaynak birleşimi ters kutuplanır, yani $V_{GS}$ negatif verilir.
- Bütün FET'ler için temel akım bağıntıları (ekrandan, 00:15:00)
  - $I_G \cong 0\ \text{A}$ ve buna bağlı olarak $I_D = I_S$.
  - JFET ve D-tipi MOSFET için Shockley denklemi: $I_D = I_{DSS}\left(1 - \dfrac{V_{GS}}{V_P}\right)^2$.
  - E-tipi MOSFET için: $I_D = k\,(V_{GS} - V_T)^2$ (yalnız $V_{GS} > V_T$ iken; altında $I_D = 0$).
- Transfer eğrisi
  - $I_{DSS}$ ve $V_P$ katalog (veri sayfası) değerleridir; birkaç $V_{GS}$ değeri denklemde yerine konularak elemanın transfer eğrisi ($I_D$-$V_{GS}$) çizilir.
  - D-tipi MOSFET'in eğrisi pozitif $V_{GS}$ bölgesine de uzanır (artırma modu); negatif kısım azaltma (depletion) modudur.
  - E-tipi MOSFET'te eğri eşik gerilimi $V_T$'den sonra başlar.
  - Bu eğri yalnız elemanın karakteristiğidir; devredeki çalışma noktası ayrıca devre denkleminden bulunur.
- FET kutuplama devreleri (ekrandan, 00:05:00)
  - JFET: sabit kutuplama (fixed-bias), öz kutuplama (self-bias), gerilim bölücülü kutuplama (voltage-divider bias).
  - D-tipi MOSFET: öz kutuplama, gerilim bölücülü kutuplama.
  - E-tipi MOSFET: geri beslemeli (drain-feedback) yapı, gerilim bölücülü kutuplama.
- Sabit kutuplama (ekrandan, 00:20:00)
  - Kapı devresine ters yönlü bir $V_{GG}$ kaynağı bağlanır; KVL ile $V_{GS} = -V_{GG}$.
  - $V_S = 0$, $V_{DS} = V_{DD} - I_D R_D$, $V_D = V_{DS}$.
- Öz kutuplama (ekrandan, 00:25:00)
  - Kaynak (source) ucunda $R_S$ vardır, kapı $R_G$ üzerinden toprağa bağlıdır; $R_G$'den akım geçmediği için $V_G = 0$.
  - KVL: $V_{GS} = -I_D R_S$. Bu doğru orijinden geçer; transfer eğrisini kestiği nokta Q noktasıdır ($I_{DQ}$, $V_{GSQ}$).
  - Q noktasından sonra: $V_{DS} = V_{DD} - I_D(R_S + R_D)$, $V_S = I_D R_S$, $V_D = V_{DS} + V_S = V_{DD} - V_{R_D}$.
- Gerilim bölücülü kutuplama (ekrandan, 00:30:00)
  - $I_G = 0$ olduğu için $R_1$-$R_2$ saf gerilim bölücüdür: $V_G = \dfrac{R_2 V_{DD}}{R_1 + R_2}$, $I_{R1} = I_{R2} = \dfrac{V_{DD}}{R_1 + R_2}$.
  - KVL: $V_{GS} = V_G - I_D R_S$.
  - Doğrunun iki noktası: $I_D = 0$ iken $V_{GS} = V_G$; $V_{GS} = 0$ iken $I_D = V_G / R_S$. Doğru orijinden değil, $V_G$ kadar kaymış bir noktadan başlar.
- D-tipi MOSFET gerilim bölücülü örnek (ekrandan, 00:35:00 ve 00:40:00)
  - $V_{DD} = 18$ V, $R_1 = 110$ M$\Omega$, $R_2 = 10$ M$\Omega$, $R_D = 1{,}8$ k$\Omega$, $R_S = 750\ \Omega$, $I_{DSS} = 6$ mA, $V_P = -3$ V.
  - $V_G = 1{,}5$ V; doğru: $V_{GS} = 1{,}5 - 750\,I_D$; Q noktası slayttaki grafikte yaklaşık $I_{DQ} = 3{,}1$ mA.
- E-tipi MOSFET geri beslemeli yapı (ekrandan, 00:50:00)
  - $R_F$ üzerinden akım geçmediği için $V_{GS} = V_{DS} = V_{DD} - I_D R_D$.
  - Doğrunun noktaları: $I_D = 0$ iken $V_{GS} = V_{DD}$; $V_{GS} = 0$ iken $I_D = V_{DD}/R_D$.
- E-tipi MOSFET gerilim bölücülü yapı
  - JFET'tekiyle aynı denklem: $V_G = \dfrac{R_2 V_{DD}}{R_1+R_2}$, $V_{GS} = V_G - I_D R_S$; yalnız transfer eğrisi $k(V_{GS}-V_T)^2$'dir.
- P kanallı FET'ler
  - Analiz aynıdır; yalnız gerilim yönleri ve transfer eğrisinin yönü terstir (P kanallıda $V_{GS}$ pozitif verilir).
- Özet tablo ve uygulamalar (ekrandan, 00:45:00)
  - Tabloda sabit kutuplama, köprülenmemiş ve köprülenmiş $R_S$'li öz kutuplama, gerilim bölücülü kutuplama, kaynak izleyici (source-follower), ortak kapı (common-gate) ve E-MOSFET yapıları yer alır.
  - JFET uygulamaları: voltmetreler, fiber optik devreler, gecikme röleleri.
- Dönem konularının toparlanması (ekrandan, 00:55:00)
  - Diyot: tam dalga doğrultucu, kırpıcı, kenetleyici; BJT: ortak emetör, ortak kolektör, ortak taban; JFET: üç kutuplama türü; D-tipi MOSFET: öz ve gerilim bölücülü kutuplama; E-tipi MOSFET: geri beslemeli ve gerilim bölücülü kutuplama.

## Hocanın Özellikle Vurguladığı Kısımlar

- Kapı akımı her zaman sıfır kabul edilir
  - Bu yüzden $I_D = I_S$ yazılır, kapı direncinde gerilim düşmez ve gerilim bölücü yüklenmeden hesaplanır. Hoca bunu "hiçbir zaman unutmayalım" diye birkaç kez tekrarladı.
- Q noktasındaki akım kullanılmalı
  - $V_D$, $V_S$, $V_{DS}$ hesapları transfer eğrisi üzerindeki rastgele bir noktayla değil, devre doğrusunun eğriyi kestiği $I_{DQ}$ ile yapılır.
- Formül ezberlenmemeli
  - KVL denklemi devreye göre değişir (kapıya direnç ya da kaynak eklenirse denklem değişir); önemli olan denklemin nasıl çıktığını anlamaktır.
- Transfer eğrisi birkaç noktayla dikkatli çizilmeli
  - Ne kadar çok nokta denenirse eğri o kadar düzgün olur ve Q noktası o kadar doğru okunur.
- Simülasyonla deneme önerisi
  - Bu kutuplama devrelerini bir simülasyon ortamında kurup farklı direnç ve gerilim değerleriyle $V_{GS}$ ve $I_{DQ}$'yu gözlemlemek önerildi.
- Hocanın sevdiği soru tipleri
  - FET ile BJT'yi birleştiren devreler (FET'in $I_D$ akımının bir BJT'nin taban akımını sürdüğü yapılar) ve diyot devreleri (doğrultucu, kırpıcı, kenetleyici, zener).

## Kısa Tekrar Notları

- FET: gerilim kontrollü; $I_G \cong 0$, $I_D = I_S$.
- JFET/D-MOSFET: $I_D = I_{DSS}(1 - V_{GS}/V_P)^2$; $V_{GS} = V_P/2$ için $I_D = I_{DSS}/4$.
- E-MOSFET: $I_D = k(V_{GS} - V_T)^2$, $V_{GS} < V_T$ iken $I_D = 0$.
- Sabit kutuplama: $V_{GS} = -V_{GG}$ (dikey doğru).
- Öz kutuplama: $V_{GS} = -I_D R_S$ (orijinden geçen doğru).
- Gerilim bölücü: $V_G = R_2 V_{DD}/(R_1+R_2)$, $V_{GS} = V_G - I_D R_S$ (noktalar $(V_G, 0)$ ve $(0, V_G/R_S)$).
- E-MOSFET geri besleme: $V_{GS} = V_{DS} = V_{DD} - I_D R_D$.
- Q noktasından sonra: $V_{DS} = V_{DD} - I_{DQ}(R_D + R_S)$, $V_S = I_{DQ} R_S$, $V_D = V_{DD} - I_{DQ} R_D$.
- D-MOSFET örneği: $V_G = 1{,}5$ V, $I_{DQ} \approx 3{,}1$ mA, $V_{GSQ} \approx -0{,}8$ V, $V_{DS} \approx 10{,}1$ V.
- P kanallıda işaretler ve eğri yönü terstir; yöntem aynıdır.

## Detaylı Açıklamalar

- FET kutuplamanın grafik yöntemi
  - Bir FET devresinin DC çalışma noktasını bulmak için iki eğri gerekir. Birincisi elemanın kendisine aittir: veri sayfasındaki $I_{DSS}$ ile $V_P$ (E-MOSFET için $k$ ve $V_T$) değerlerinden Shockley denklemiyle çizilen transfer eğrisi. İkincisi devreye aittir: kapı-kaynak çevresinde yazılan KVL'den çıkan doğru. Bu doğrunun iki ucu, $I_D = 0$ ve $V_{GS} = 0$ yazılarak bulunur. İki eğrinin kesiştiği nokta Q (sükunet) noktasıdır. Hoca bu ayrımı şöyle vurguladı: transfer eğrisi "boş" elemanın karakteristiğidir; denklemi deneyerek bulunan noktalar ise o devre bağlantısının karakteristiğidir.
- Transfer eğrisinin çizimi
  - Dersin başında $I_{DSS} = 8$ mA, $V_P = -3$ V olan N kanallı bir JFET örneği verildi. $V_{GS} = V_P/2 = -1{,}5$ V için parantez $1/2$, karesi $1/4$ olur ve $I_D = 8/4 = 2$ mA bulunur. $V_{GS} = 0$ için $I_D = I_{DSS}$, $V_{GS} = V_P$ için $I_D = 0$'dır. Birkaç ara nokta daha hesaplanıp eğri tamamlanır.
  - Ders sonrası not: Hoca $V_{GS} = V_P/4$ için oranın "herhalde yüzde 33" olduğunu tahmin etti; doğrusu $(1 - 1/4)^2 = 9/16 \approx 0{,}56$, yani bu örnekte $I_D = 4{,}5$ mA'dir (python ile doğrulandı).
  - Ders sonrası not: Hoca kısıklama (pinch-off) noktasını "$I_D$'nin $I_{DSS}$'ye eşit olduğu $V_{GS}$" diye tekrarladı; doğrusu $V_{GS} = V_P$ iken $I_D = 0$ olur, $I_D = I_{DSS}$ ise $V_{GS} = 0$ noktasıdır.
- Sabit kutuplama
  - Slayttaki devrede (ekrandan, 00:20:00) $V_{DD}$, $R_D$ üzerinden savağa bağlıdır; kaynak doğrudan topraktadır; kapı ile toprak arasında artı ucu toprağa bakan bir $V_{GG}$ pili vardır. Kapı-kaynak çevresinde KVL yazılınca $V_{GS} = -V_{GG}$ çıkar. Kaynak toprakta olduğu için $V_S = 0$, savak gerilimi $V_D = V_{DS} = V_{DD} - I_D R_D$'dir. Slaytta "$V_C = V_{DS}$" yazıyordu; hoca bunun kolektör değil savak (drain) olması gerektiğini, yani $V_D = V_{DS}$ olduğunu belirtti.
  - Ders sonrası not: Özet tablo anlatılırken hoca "$V_{GG}$ eşittir $V_{GS}$" dedi; işaretle birlikte doğrusu $V_{GS} = -V_{GG}$'dir (büyüklükleri eşittir).
- Öz kutuplama
  - Kapıda kaynak yoktur; $I_D$ akımı $R_S$ üzerinden geçerek kaynak ucunu pozitif yapar. Kapı $R_G$ ile toprağa bağlı ve $I_G = 0$ olduğundan $V_G = 0$'dır, dolayısıyla $V_{GS} = -I_D R_S$. Çözüm adımları slayttan (ekrandan, 00:25:00): $I_{DSS}$'den küçük bir $I_D$ seçip $R_S$ ile $V_{GS}$'yi hesaplamak, bu noktayı işaretleyip orijinden doğru çizmek; transfer eğrisini $I_{DSS}$, $V_P$ ve $I_D = I_{DSS}/4$, $I_D = I_{DSS}/2$ gibi noktalarla çizmek; kesişimden $I_{DQ}$'yu okuyup $V_{DS} = V_{DD} - I_D(R_S+R_D)$, $V_S = I_D R_S$, $V_D = V_{DS} + V_S = V_{DD} - V_{R_D}$ hesaplamak.
- Gerilim bölücülü kutuplama
  - $R_1$ ve $R_2$ kapıyı besler. Kapı akımı sıfır olduğu için bölücü yüklenmez, $V_G = R_2 V_{DD}/(R_1+R_2)$ olur. Kapı-kaynak çevresinden $V_{GS} = V_G - I_D R_S$ çıkar. Doğru artık orijinden geçmez: $I_D = 0$ iken $V_{GS} = V_G$ (pozitif eksende), $V_{GS} = 0$ iken $I_D = V_G/R_S$'dir.
  - Ders sonrası not: Hoca N kanallı devrede $V_G$'nin "zaten negatif" olduğunu söyledi; oysa $V_G$, $V_{DD}$'den bölücüyle elde edildiği için pozitiftir. Negatif olan $V_{GS}$'dir; $I_D R_S$ terimi $V_G$'den büyük olunca $V_{GS}$ negatife geçer.
- D-tipi MOSFET örneği
  - Devre ve çözüm Örnek Sorular bölümündedir. $V_G = 18 \cdot 10/120 = 1{,}5$ V, doğru $V_{GS} = 1{,}5 - 750\,I_D$; doğrunun eksenlerle kesişimleri $(1{,}5\ \text{V};\ 0)$ ve $(0;\ 2\ \text{mA})$. Hoca kaba çizimde kesişimi yaklaşık 2,7 mA okudu, ardından slayttaki grafikte değerin 3,1 mA olduğunu gösterdi. Python ile çözüm $I_{DQ} \approx 3{,}12$ mA, $V_{GSQ} \approx -0{,}84$ V verir.
  - Ders sonrası not: Hoca eğriyi çizerken $V_{GS} = -1{,}5$ V için akımı 2 mA işaretledi; doğrusu $I_{DSS}/4 = 1{,}5$ mA'dir. $V_{GS} = -1$ V için $6 \cdot 4/9 = 8/3 \approx 2{,}67$ mA doğrudur. Kaba çizimdeki 2,7 mA okuması bu hatadan kaynaklanır.
- E-tipi MOSFET
  - Bu tipte azaltma bölgesi yoktur; $V_{GS} < V_T$ iken $I_D = 0$'dır. N kanallıda $V_T$ pozitiftir. Geri beslemeli yapıda $R_F$, savak ile kapı arasına bağlıdır ve üzerinden akım geçmez; bu yüzden $V_{GS} = V_{DS} = V_{DD} - I_D R_D$. Doğru $(V_{DD}; 0)$ ve $(0; V_{DD}/R_D)$ noktalarından geçer; kesişimden $I_{DQ}$ bulunur, $V_D = V_{DS} = V_{DD} - I_{DQ} R_D$, $V_S = 0$. Gerilim bölücülü E-MOSFET'te denklem JFET ile aynıdır, yalnız eğri $k(V_{GS}-V_T)^2$ ile çizilir.
- Köprüleme kondansatörü
  - Özet tabloda $R_S$'si köprülenmiş ve köprülenmemiş öz kutuplama ayrı gösterilir. Hoca DC analizde bunun fark etmediğini, kondansatörlerin AC analizde önem kazanacağını söyledi.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
