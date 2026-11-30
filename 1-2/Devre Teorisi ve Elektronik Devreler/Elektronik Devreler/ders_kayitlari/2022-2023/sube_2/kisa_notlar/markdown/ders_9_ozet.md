# Ders 9 Çalışma Özeti

## Genel Konular

- İdeal ve ideal olmayan diyot ile seri diyot devresi
  - İdeal diyot doğru polarmada (anot +, katot −) çok küçük bir pozitif gerilimde bile iletime geçer ve üzerinde gerilim düşümü olmaz; akım $E/R_{eş}$ olur.
  - İdeal olmayan (gerçek) diyotta eşik gerilimi vardır: silisyum (Si) için 0,7 V, germanyum (Ge) için 0,3 V; hoca galyum arsenit için 1,2 V değerini de verdi.
  - Gerçek diyot, devreye ters yönlü bağlanmış bir gerilim kaynağı ($V_D$) gibi modellenir. Seri devrede (Si için): $V_D = 0{,}7$ V (ya da $E < 0{,}7$ V ise $V_D = E$), $V_R = E - V_D$, $I_D = I_R = I_T = V_R/R$ (ekrandan, 00:05:00).
  - Ters polarmada diyot açık devredir, akım akmaz; dirençte gerilim oluşmaz ve kaynak geriliminin tamamı ($E$) diyot uçları arasında görülür.
- Paralel diyot yapıları
  - Paralel kollarda gerilim düşümü eşit olmak zorundadır. Bu yüzden paralel bağlı diyotların aynı malzemeden (hep Si ya da hep Ge) olması gerekir; hoca farklı malzemede devrenin "tutarsız" olacağını söyledi.
  - Örnek: $E = 10$ V, $R = 0{,}33$ kΩ, iki paralel Si diyot. $V_{D1} = V_{D2} = V_o = 0{,}7$ V, $V_R = 9{,}3$ V, $I_R = (10 - 0{,}7)/0{,}33\text{ k}\Omega \approx 28$ mA, $I_{D1} = I_{D2} = 28/2 = 14$ mA (ekrandan, 00:10:00).
- Diyotun kullanım alanları: doğrultucular (rectifier), kırpıcılar (clipper), kenetleyiciler (clamper); ardından Zener diyot ve gerilim çoğaltıcılar
- Doğrultma (rectification) devreleri
  - Amaç alternatif gerilimi (pozitif ve negatif kısmı olan) tek yönlü, sıfırdan farklı ortalamaya sahip bir gerilime çevirmektir. Sinüsün ortalaması sıfırdır; DC ile çalışan devre elemanları AC'nin ortalamasını "hissettiği" için doğrultma gerekir.
  - Yarım dalga doğrultucu: tek diyot ve yük direnci. Diyot yalnız doğru polarmada iletir, bu yüzden çıkışta yalnız bir yarım periyot görülür; $V_{DC} = 0{,}318\,V_m$ (ekrandan, 00:15:00). Örnek: $V_m = 10$ V için $V_{DC} = 3{,}18$ V. Diyot ters çevrilirse negatif yarım periyotlar geçer, ortalama negatif olur.
  - Tepe ters gerilim (PIV, PRV): kesimdeki diyotun dayanabileceği en büyük ters gerilim. Girişin tepe değeri bunu aşarsa diyot bozulur.
  - Tam dalga doğrultucu: negatif yarım periyot ters çevrilerek geçirilir; $V_{DC} = 0{,}636\,V_m$, yarım dalganın iki katı.
  - Köprü (bridge) doğrultucu: dört diyot; her yarım periyotta iki diyot iletimde, akım yük direncinden hep aynı yönde geçer (ekrandan, 00:20:00).
  - Orta uçlu transformatörlü doğrultucu: iki diyot; her yarım periyotta bir diyot iletir. Tepe AC gerilimi, transformatör sekonderinin orta uca göre gerilimidir (ekrandan, 00:25:00).
  - Gerçek diyotta kayıplar: yarım dalgada bir, köprüde iki (Si için 1,4 V), orta uçlu transformatörlüde bir diyot düşümü vardır.
- Kırpıcı (clipper) devreler
  - Seri kırpıcı: diyot kaynağa seri, çıkış dirençten alınır. Çıkış diyot iletimdeyken oluşur. Basit seri kırpıcı yarım dalga doğrultucuyla aynı yapıdadır.
  - Beslemeli (biased) seri kırpıcı: diyota seri bir DC kaynak eklenir; bu, diyotun etkin doğru polarmasını değiştirir. Sinyalin bir kısmı kırpılırken kalan kısım DC kaynak kadar kaydırılır.
  - Örnek: $v_i$ tepe değeri 20 V sinüs, seri 5 V kaynak, ideal diyot. $v_o = v_i + 5$; tepe 25 V, $t = 0$ anında 5 V, geçiş gerilimi $v_i = -5$ V; bunun altında $v_o = 0$ (ekrandan, 00:30:00).
  - Paralel kırpıcı: diyot çıkışa paraleldir, çıkış diyot uçlarından alınır. Mantık terstir: diyot iletimdeyken çıkış diyotun (ve varsa seri kaynağın) gerilimine kilitlenir, yani kırpma diyot iletimdeyken olur; diyot kesimdeyken çıkış girişi izler.
  - İki diyotlu ve iki kaynaklı ($V_1$, $V_2$) paralel kırpıcıda çıkış $V_1$ ile $-V_2$ arasında sınırlanır (ekrandan, 00:40:00).
- Kenetleyici (clamper) devreler
  - Kondansatör, diyot ve direnç içerir. Kondansatör diyot iletimdeyken (direnç devre dışıyken) dolar; $\tau = RC$ periyoda göre büyük kabul edilir.
  - Basit kenetleyici (kare dalga, $\pm V$): diyot iletimdeyken $v_o = 0$ ve kondansatör $V$'ye dolar; diğer yarıda kaynak ve kondansatör seri toplanır, $v_o = -2V$ (ekrandan, 01:00:00).
  - Beslemeli kenetleyici: DC kaynak kenetleme seviyesini ayarlar; giriş sinüs, kare ya da üçgen olabilir. Örnek: $\pm 20$ V sinüs, 10 V kaynak; kondansatör 10 V'ye dolar, çıkış $+30$ V ile $-10$ V arasında salınır (ekrandan, 00:50:00).
- Zener diyot
  - Ters polarmada uçlarındaki gerilim Zener gerilimi $V_Z$'yi aşınca iletime geçer; üzerinde sabit $V_Z$ kalır ve ters yönde akım akar.
  - KCL: $I_R = I_Z + I_{R_L}$. Paralel yükün gerilimi $V_Z$ olduğundan $I_{R_L} = V_Z/R_L$, oradan $I_Z$ bulunur. Giriş $V_Z$'den küçükse Zener sıradan ters polarmalı diyot gibi açık devredir.
- Gerilim çoğaltıcılar: ikileyici (doubler), üçleyici (tripler), dörtleyici (quadrupler) (ekrandan, 01:05:00)
  - İkileyicide iki diyot ve iki kondansatör vardır; çıkışta $2V_m$ elde edilir. Üç diyot ve üç kondansatörle üç katı, dörderle dört katı elde edilir.
- Pratik kullanımlar: AC-DC dönüşüm (adaptörler, batarya şarj üniteleri), tek yönlü akım geçirdiği için koruma, Zener ile yükü yüksek gerilime karşı koruma.

## Hocanın Özellikle Vurguladığı Kısımlar

- Soruda diyotun ideal olduğu söylenmiyorsa 0,7 V (Si) eşik gerilimi hesaba katılmalıdır.
  - Ana kol akımını $E - 0{,}7$ belirler; KVL bu ters yönlü kaynak modeliyle yazılır.
- Kırpıcı ve kenetleyici çıktıları ezberlenmemeli, mantığı anlaşılmalıdır.
  - Diyot ya da kaynak ters çevrilince bütün çıkış dalga biçimi değişir.
- Seri ve paralel kırpıcıda mantık terstir.
  - Seri kırpıcıda çıkış diyot iletimdeyken, paralel kırpıcıda diyot kesimdeyken oluşur.
- Beslemeli kenetleyicide $t = 0$ anından başlayarak analiz yapmak kafa karıştırır.
  - Önce diyotu iletime geçiren yarım periyot bulunur, kondansatörün dolduğu gerilim o yarıda hesaplanır, sonra kararlı durumdaki çıkış çizilir.
- Kırpıcı, kenetleyici ve doğrultucu dalga biçimi soruları sınavda (finalde de) sorulan bir soru tipidir.
  - Devreleri ideal olmayan diyotla bir simülasyon programında kurup çıkışları gözlemlemek önerildi.
- Kullanım alanlarının İngilizce adları (rectifier, clipper, clamper) da bilinmelidir.

## Kısa Tekrar Notları

- Si: 0,7 V, Ge: 0,3 V. Gerçek diyot = ters yönlü $V_D$ kaynağı.
- Seri devre: $V_R = E - V_D$, $I = V_R/R$. Ters polarma: $I = 0$, diyot uçlarında $E$.
- Paralel özdeş diyotlar akımı eşit böler: 10 V, 0,33 kΩ, iki Si → 28 mA ve 14'er mA.
- Yarım dalga: $0{,}318\,V_m$; tam dalga (köprü ya da orta uçlu): $0{,}636\,V_m$.
- Gerçek değerler: yarım dalga $-0{,}7$, köprü $-2(0{,}7)$, orta uçlu $-0{,}7$ V (slayttaki tabloya göre).
- PIV: diyotun ters gerilim sınırı, girişin tepe değeri bunu aşmamalı.
- Seri kırpıcı: çıkış diyot iletimdeyken; paralel kırpıcı: çıkış diyot kesimdeyken.
- Beslemeli seri kırpıcı (20 V, 5 V): çıkış 25 V tepeli, geçiş $v_i = -5$ V.
- Kenetleyici dalga biçimini kaydırır, tepeden tepeye genliği korur: $\pm V$ kare → 0 ile $-2V$.
- Beslemeli kenetleyici ($\pm 20$ V, 10 V) → $+30$ V / $-10$ V.
- Zener: $V > V_Z$ ise $V_Z$'de sabit, $I_R = I_Z + I_{R_L}$.
- Gerilim çoğaltıcı: $n$ diyot ve $n$ kondansatörle $n \cdot V_m$.

## Detaylı Açıklamalar

- **Gerçek diyot modeli ve seri devre.** İdeal diyotta doğru polarmada gerilim düşümü yoktur ve akım yalnız devre direnciyle belirlenir. Gerçek diyotta p-n ekleminin potansiyel engeli yüzünden diyot ancak eşik gerilimini aşınca iletir. Hoca bunu, diyotun yerine akım yönüne ters bağlanmış 0,7 V'luk bir kaynak koyarak modelledi. KVL yazıldığında dirençteki gerilim $E - 0{,}7$ olur (ekrandan, 00:05:00). Ters polarmada diyot açık devre olduğundan akım sıfırdır. Kaynak gerilimi bir yerde tüketilmek zorunda olduğundan tamamı diyotun uçları arasında görülür.

- **Paralel diyotlar.** İki paralel Si diyotun her biri 0,7 V düşürür, çıkış 0,7 V'ta kalır. Direnç $10 - 0{,}7 = 9{,}3$ V'u taşır; $I_R = 9{,}3/0{,}33\text{ k}\Omega \approx 28{,}2$ mA (slaytta 28 mA). Özdeş diyotlar akımı eşit böldüğü için her biri 14 mA taşır (ekrandan, 00:10:00).

> **Ders sonrası not:** Hoca farklı malzemeden paralel diyotlarda devrenin "tutarsız" olacağını söyledi. Büyük olasılıkla daha doğru açıklama şudur: düşük eşikli diyot (ör. Ge, 0,3 V) önce iletir ve paralel gerilimi 0,3 V'ta tutar; bu durumda Si diyot hiç iletime geçmez ve akımın tamamı Ge diyottan akar.

- **Doğrultucular.** Yarım dalga doğrultucuda diyot yalnız pozitif yarım periyotta iletir. Negatif yarıda açık devredir, $v_o = 0$ (ekrandan, 00:15:00). Ortalama $0{,}318\,V_m$'dir; tam dalgada boşluk kalmadığı için $0{,}636\,V_m$ olur. Köprü doğrultucuda pozitif yarıda bir çift diyot, negatif yarıda öteki çift iletir. Akım yük direncinden iki yarıda da aynı yönde geçer, bu yüzden çıkış hep pozitiftir (ekrandan, 00:20:00). Hoca bunu trafik ışıklarının akımı doğru şeride yönlendirmesine benzetti. Orta uçlu transformatörlü devrede sekonderin iki yarısı ayrı ayrı kullanılır; her yarım periyotta bir diyot iletir. Slayttaki özet tablo (ekrandan, 00:25:00):

| Doğrultucu | İdeal $V_{DC}$ | Gerçek $V_{DC}$ |
|---|---|---|
| Yarım dalga | $0{,}318\,V_m$ | $0{,}318\,V_m - 0{,}7$ |
| Köprü | $0{,}636\,V_m$ | $0{,}636\,V_m - 2(0{,}7\text{ V})$ |
| Orta uçlu transformatörlü | $0{,}636\,V_m$ | $0{,}636\,V_m - 0{,}7\text{ V}$ |

> **Ders sonrası not:** Hoca 0,7 V için "iç direnç" ifadesini kullandı; bu bir direnç değil, eşik (iletim) gerilimidir. Ayrıca tablodaki "gerçek" ifadeler yaklaşık kalıplardır. Büyük olasılıkla daha doğru yazım, düşümün tepe değerden çıkarılmasıdır: yarım dalgada $0{,}318(V_m - 0{,}7)$, köprüde $0{,}636(V_m - 1{,}4)$.

> **Ders sonrası not:** Hoca köprüde diyotlardan biri Ge olursa devrenin çalışmayacağını söyledi. Büyük olasılıkla devre yine doğrultur; yalnız iki yarım periyottaki düşümler farklı olur (ör. 1,4 V ve 1,0 V) ve çıkış simetrik olmaz.

- **Beslemeli seri kırpıcı.** Devrede $v_i$, 5 V kaynak (+ ucu diyotun anoduna dönük), ideal diyot ve yük direnci $R$ seri bağlıdır. $t = 0$ anında $v_i = 0$ iken bile 5 V diyotu iletime sokar ve $v_o = 5$ V olur. Gerçek diyotta bu değer $5 - 0{,}7 = 4{,}3$ V'tur. Diyot iletimdeyken $v_o = v_i + 5$ olur, bu yüzden tepe 25 V'tur. $v_i$, $-5$ V'un (geçiş gerilimi) altına indiğinde diyot kesime girer ve $v_o = 0$ olur (ekrandan, 00:30:00).

> **Ders sonrası not:** Hoca gerçek diyotta kesimin $v_i$ yaklaşık $-5{,}7$ ile $-5{,}8$ V'u geçince olacağını söyledi. KVL'ye göre ($v_i + 5 - 0{,}7 > 0$) gerçek Si diyot büyük olasılıkla $v_i < -4{,}3$ V'ta kesime girer.

- **Seri kırpıcı özeti (ideal diyot, slayt) (ekrandan, 00:35:00):**

| Devre | Çıkış |
|---|---|
| Basit seri, diyot yalnız negatif yarıda iletir | Yalnız negatif yarım periyot ($-V_m$'e kadar) |
| Basit seri, diyot yalnız pozitif yarıda iletir | Yalnız pozitif yarım periyot ($V_m$'e kadar) |
| Beslemeli seri (4 varyant) | Sırasıyla: $-V$'tan $-(V_m + V)$'ye; tepe $V_m - V$ olan pozitif darbe; tepe $-(V_m - V)$ olan negatif darbe; $V$'tan $V_m + V$'ye çıkan pozitif darbe |

- **Paralel kırpıcı özeti (ideal diyot, slayt) (ekrandan, 00:40:00):**

| Paralel kırpıcı | Çıkış |
|---|---|
| Basit, pozitif yarıyı keser | 0 ile $-V_m$ arası |
| Basit, negatif yarıyı keser | 0 ile $V_m$ arası |
| Beslemeli (diyot + $V$) | Pozitif tepe $V$'ta kırpılır, negatif tam ($-V_m$) |
| Beslemeli | Pozitif tam ($V_m$), negatif $-V$'ta kırpılır |
| Beslemeli | Çıkış $-V$'ta durur, yalnız $-V_m$'e doğru iner |
| Beslemeli | Çıkış $V$'ta durur, yalnız $V_m$'e doğru çıkar |
| İki diyot, $V_1$ ve $V_2$ | $V_1$ ile $-V_2$ arasında sınırlanır ($|V_1| > |V_2|$) |

- **Kenetleyiciler.** Kare dalga ($\pm V$) basit kenetleyicide diyot pozitif yarıda iletir. Çıkış kısa devre olduğundan $v_o = 0$ olur ve kondansatör $V$'ye dolar. Negatif yarıda kaynak ve kondansatör "iki seri pil" gibi toplanır, diyot kesime girer ve $v_o = -2V$ olur (ekrandan, 01:00:00). Beslemeli kenetleyici örneğinde ($\pm 20$ V sinüs) seri kondansatör, çıkışa paralel diyot ve onunla seri 10 V kaynak vardır. Diyot negatif yarıda, çıkış $-10$ V'a inmeye çalışınca iletir; kondansatör 10 V'ye dolar. Kararlı durumda $v_o = v_i + 10$ olur: tepe $+30$ V, dip $-10$ V, $t = 0$ anında 10 V (ekrandan, 00:50:00).

| Kenetleyici (kare giriş $\pm V$) | Çıkış seviyeleri (slayt) |
|---|---|
| Basit, diyot pozitif yarıda iletir | 0 ve $-2V$ |
| Basit, diyot negatif yarıda iletir | $2V$ ve 0 |
| Beslemeli $V_1$, pozitif yarıda iletir | Üst seviye $V_1$, alt seviye $V_1 - 2V$ |
| Beslemeli $V_1$, negatif yarıda iletir | Alt seviye $V_1$, üst seviye $V_1 + 2V$ |
| Beslemeli $V_1$ (ters kutup), pozitif yarıda iletir | Üst seviye $-V_1$, alt seviye $-V_1 - 2V$ |
| Beslemeli $V_1$ (ters kutup), negatif yarıda iletir | Alt seviye $-V_1$, üst seviye $-V_1 + 2V$ |

- **Zener ve çoğaltıcılar.** Zener, ters gerilim $V_Z$'yi aşınca uçlarında $V_Z$'yi sabit tutar. Hocanın sözlü örneğinde $V_Z = 50$ V, giriş 100 V'tur. Paralel yük 50 V görür; yük akımı $V_Z/R_L$, ana kol akımı seri dirençten bulunur ve farkı Zener'den akar. Gerilim ikileyicide birinci yarıda bir kondansatör $V_m$'ye dolar. İkinci yarıda kaynak ve bu kondansatör seri toplanır, ikinci kondansatör $2V_m$'ye dolar (ekrandan, 01:05:00).

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
