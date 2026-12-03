# Ders 1 Çalışma Özeti

## Genel Konular

- Öz direnç, direnç ve iletkenlik
  - Öz direnç ($\rho$) malzemeye özgüdür ve ortam sıcaklığıyla değişir. Sıcaklık arttıkça malzemedeki serbest elektron miktarı değişir, bu da öz direnci etkiler.
  - Bir iletkenin direnci uzunlukla doğru, kesit alanıyla ters orantılıdır: $R = \rho \dfrac{L}{A}$ (ekrandan, 00:15:00). Birimi ohm ($\Omega$).
  - İletkenlik direncin tersidir: $G = 1/R$, birimi siemens. Öz iletkenlik $\sigma = 1/\rho$, dolayısıyla $G = \sigma A / L$.
  - İki tanımın birlikte kullanılma sebebi: ileride görülecek düğüm analizinde iletkenlikle, çevre analizinde dirençle yazılan denklemler daha pratik olur.
- Ohm yasası ve güç
  - Ohm yasası: $v = iR$. Akım birim zamandaki net yük değişimidir (amper = coulomb/saniye), volt = amper $\times$ ohm.
  - Güç: $p = vi = i^2R = v^2/R = v^2 G = i^2/G$. $R$ ve $G$ pozitif olduğu için direncin gücü her zaman pozitiftir; direnç enerjiyi ısı olarak harcar.
- Kısa devre ve açık devre
  - Kısa devre: $R = 0$, uçlar arası gerilim sıfır, ideal tel. Açık devre: $R \to \infty$, akım sıfır, kopuk tel.
  - Her ikisinin de harcadığı güç sıfırdır.
- Ampermetre ve voltmetre bağlantısı (tahtadan, 00:25:00)
  - Ampermetre koldan geçen akımı ölçer; devreye seri bağlanır, artı ucu akımın girdiği uca gelir. İdeal ampermetre kısa devreye eşdeğerdir.
  - Voltmetre iki düğüm arasındaki gerilim farkını ölçer; elemana paralel bağlanır. İdeal voltmetre açık devreye eşdeğerdir.
  - Ampermetre yanlışlıkla paralel bağlanırsa elemanı kısa devre eder, kaynak yalnız iç direnciyle sınırlanmış çok büyük bir akım verir; ampermetrenin sigortası atar, kaynak zarar görebilir.
  - Voltmetre yanlışlıkla seri bağlanırsa devre açılır, akım akmaz, ölçüm yapılamaz; ama devreye zarar vermez.
- Devre terimleri: düğüm, yol, döngü, dal (ekrandan, 00:35:00)
  - Düğüm: iki ya da daha fazla elemanın topolojik olarak birleştiği noktadır. Bir telin başka bir elemana kadar olan bütün noktaları tek düğümdür.
  - Yol (path): düğümlerin tekrar edilmediği güzergâh. Döngü (loop): başladığı düğümde biten yol. Dal (branch): tek eleman ve iki uç düğümünden oluşan yol.
  - Düğümlerden biri referans seçilir (gerilimi 0); $n$ düğümlü devrede $n-1$ düğüm denklemi yazılır.
  - Bağımsız göz sayısı kadar bağımsız döngü denklemi vardır; diğer döngüler bunların doğrusal birleşimidir.
- Kirchhoff akım yasası (KAY / KCL)
  - Yük korunumuna dayanır: bir düğüme giren akımların cebirsel toplamı sıfırdır; giren akımlar toplamı çıkan akımlar toplamına eşittir.
- Kirchhoff gerilim yasası (KGY / KVL) (ekrandan, 00:45:00)
  - Enerji korunumuna dayanır: bir döngü boyunca gerilim düşümlerinin cebirsel toplamı sıfırdır.
  - Döngü yönü elemanın referans artı ucundan giriyorsa gerilim artı, eksi ucundan giriyorsa eksi yazılır. Ters yönde dönmek denklemin $-1$ ile çarpılmış hâlini verir.
- Tek gözlü (single loop) ve tek düğüm çiftli (single node pair) devreler
  - Tek gözlü devrede bütün elemanlardan aynı akım geçer; tek KGY denklemi yeterlidir.
  - Tek düğüm çiftli devrede bütün elemanlar paraleldir, hepsinin gerilimi aynıdır; tek KAY denklemi yeterlidir.
- Enerji korunumu
  - Bir devredeki bütün elemanların soğurduğu güçlerin toplamı sıfırdır; soğurulan güç toplamı sağlanan güç toplamına eşittir (ekrandan, 01:45:00).
  - Pasif işaret kuralı: akım elemanın referans artı ucundan giriyorsa $p = vi$ soğurulan güçtür. Negatif soğurulan güç, elemanın devreye güç verdiği anlamına gelir.
- Seri ve paralel bağlantı
  - Seri: iki eleman tek bir ortak düğümü paylaşır ve bu düğümü başka hiçbir eleman paylaşmaz. Seri elemanlardan aynı akım geçer.
  - Paralel: iki eleman iki ortak düğümü paylaşır. Paralel elemanların gerilimi aynıdır.
  - Seri ve paralellik geçişkendir ve eleman grupları için de tanımlanabilir. Gösterim: seri için yatay çizgi ($-$), paralel için $\parallel$.
- Kaynakların birleştirilmesi
  - Seri gerilim kaynakları, döngü yönüne göre cebirsel toplanarak tek kaynakla değiştirilir; birleşik kaynak seri kol üzerinde istenen yere taşınabilir.
  - Paralel akım kaynakları, seçilen referans yönüne göre cebirsel toplanarak tek kaynakla değiştirilir (ekrandan, 02:50:00).
  - İdeal durumda yalnız eşit değerli gerilim kaynakları paralel bağlanabilir.
- Eşdeğer direnç
  - Seri: $R_{\text{eş}} = R_1 + R_2 + \dots + R_N$. Paralel: $\dfrac{1}{R_{\text{eş}}} = \dfrac{1}{R_1} + \dots + \dfrac{1}{R_N}$, iletkenlikle $G_{\text{eş}} = G_1 + \dots + G_N$.
  - Seri devrede güç ve gerilim dirençle orantılı paylaşılır (gerilim bölücü fikri); paralel devrede güç dirençle ters orantılıdır (ekrandan, 03:05:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Referans yönlerine dikkat
  - KGY'de döngü yönü ile elemanın artı-eksi işaretleri karşılaştırılarak işaret konur. Ohm yasası yazılırken akım, gerilimin artı ucundan girmiyorsa $v = -iR$ yazılmalıdır.
  - Bulunan akım negatif çıkarsa gerçek akım tanımlanan yönün tersidir; güç hesabında bu işaret korunmalıdır.
- Dirençte güç her zaman pozitif çıkmalı
  - $vi$ ile bulunan güç $i^2R$ ile karşılaştırılarak işaret doğrulanmalıdır. Derste bağımlı kaynaklı bir örnekte işaret karışıklığı bu yolla düzeltildi.
- Ölçü aletlerinin doğru bağlanması
  - Ampermetre seri, voltmetre paralel. Yanlış bağlanan ampermetre kısa devre yapar ve sigortası atar.
- Multimetreyle eşdeğer direnç ölçerken
  - Ölçülen grubun bir ucu devreden ayrılmalıdır; yoksa devrenin geri kalanının seri/paralel katkısı da ölçülür. Direncin polaritesi yoktur, probları ters bağlamak sonucu değiştirmez.
- Bağımlı akım kaynağının ifadesi
  - Paralel kolda gerilim aynı olsa da bağımlı akım kaynağının değeri ($0.1v_x$ gibi) bir akımdır; kolun gerilimi değildir.
- Bir döngüyü kapatmak için devrenin bütün elemanlarından geçmek gerekmez; iki düğüm arasındaki gerilim (ör. $v_x$) döngüye doğrudan katılabilir.

## Kısa Tekrar Notları

- $R = \rho L / A$, $G = 1/R$, $\sigma = 1/\rho$.
- $p = vi = i^2R = v^2/R$; direnç gücü $\geq 0$.
- Kısa devre: $v = 0$; açık devre: $i = 0$; ikisinde de $p = 0$.
- İdeal ampermetre = kısa devre, seri bağlanır; ideal voltmetre = açık devre, paralel bağlanır.
- Düğüm: aynı tel üzerindeki bütün noktalar tek düğüm. Döngü: başladığı düğümde biten yol.
- KAY: $\sum i_{\text{giren}} = \sum i_{\text{çıkan}}$. KGY: $\sum v = 0$ (döngü boyunca, yönlü).
- Tek gözlü devre: ortak akım. Tek düğüm çiftli devre: ortak gerilim.
- $\sum p_{\text{soğurulan}} = 0$.
- Seri: ortak tek düğüm, başka eleman yok; aynı akım. Paralel: iki ortak düğüm; aynı gerilim.
- Seri gerilim kaynakları ve paralel akım kaynakları cebirsel toplanır.
- $R_{\text{seri}} = \sum R_k$; $G_{\text{paralel}} = \sum G_k$; iki eşit direnç paralelse $R/2$.

## Detaylı Açıklamalar

- Ampermetrenin yanlış bağlanması
  - Ampermetre bir dirence paralel bağlanırsa direnci bypass eder. Akım en düşük dirençli yolu, yani ampermetreyi seçer; direnç üzerinden akım geçmez. Devrede yalnız kaynağın ve tellerin küçük iç dirençleri kaldığı için çok büyük bir akım oluşur. İdeal durumda bu akım sonsuzdur. Ampermetredeki koruyucu sigorta atar ve kaynak da kısa devre olduğu için bozulabilir.
- KAY örneği (00:45:40)
  - Kaynağın devreye 3 A verdiği bir devrede $R_3$ akımı istendi. Şekilde ayrı çizilmiş iki nokta aslında tek düğümdür. Birinci noktada $3 = 2 + I$, yani $I = 1$ A. İkinci noktada $I + 5 = I_3$, yani $I_3 = 6$ A. İki noktayı tek düğüm alınca da $3 + 5 = 2 + I_3$, yani $I_3 = 6$ A bulunur. <!-- BELİRSİZ: bu örneğin devre şekli karelerde yok; değerler altyazıdan alındı. -->
- Gerilim kaynağının akımı ve gücü (ekrandan, 00:50:00)
  - Düğüme $1.9$ mA, $0.5$ mA ve $I$ giriyor, $3$ mA çıkıyor: $I = 3 - (1.9 + 0.5) = 0.6$ mA. 3 V'luk kaynağın soğurduğu güç $-3 \times 0.6 = -1.8$ mW, yani kaynak devreye 1.8 mW verir.
  - Derste bir akımın yönü değiştirilerek tekrarlandı: $I = -1.6$ mA çıktı. Akım kaynağın artı ucundan giriyor demektir; kaynak $3 \times 1.6 = 4.8$ mW soğurur, yani şarj ediliyor gibi düşünülebilir. <!-- BELİRSİZ: değiştirilmiş şekil karelerde yok. -->
- Ohm yasası ile KAY birlikte (00:52:33)
  - Dirençlerin gerilimleri verilmiş: $7\,\text{k}\Omega$ üzerinde 2 V ($I_1 = 0.286$ mA), $2\,\text{k}\Omega$ üzerinde 4 V ($I_2 = 2$ mA), $5\,\text{k}\Omega$ üzerinde 1.75 V ($I_3 = 0.35$ mA). KAY: $I + I_3 + I_2 = I_1$, buradan $I \approx -2.06$ mA. Kaynak devreden güç çeker.
- Tek gözlü devreler (ekrandan, 00:55:00)
  - Sol devre: $-5 - 7 + v_x = 0$, $v_x = 12$ V, $i_x = 12/100 = 120$ mA.
  - Sağ devre: $3 + 1 + v_x = 0$, $v_x = -4$ V, $i_x = -4/10 = -400$ mA.
- İki gözlü devre (ekrandan, 01:00:00)
  - Sol göz: $4 - 36 + v_{R2} = 0$, $v_{R2} = 32$ V. Sağda $a$-$b$ arasından kapatılan döngü: $-32 + 12 + 14 + v_x = 0$, $v_x = 6$ V.
- KAY ve KGY birlikte (ekrandan, 01:05:00)
  - $-60 + v_8 + v_{10} = 0$ ve $v_8 = 5 \times 8 = 40$ V olduğundan $v_{10} = 20$ V, $i_{10} = 2$ A.
  - KAY: $i_4 = 5 - 2 = 3$ A, $v_4 = 12$ V. KGY: $-v_{10} + v_4 + v_x = 0$, $v_x = 8$ V.
- Bağımlı kaynaklı tek gözlü devre (ekrandan, 01:50:00 ve 01:55:00)
  - KGY: $-120 + v_{30} + 2v_A - v_A = 0$, $v_{30} = 30i$, $v_A = -15i$. Buradan $15i = 120$, $i = 8$ A.
  - Soğurulan güçler: 120 V kaynak $-960$ W, $30\,\Omega$ $1920$ W, bağımlı kaynak $2(-15 \cdot 8)(8) = -1920$ W, $15\,\Omega$ $960$ W. Toplam sıfır.
- Bağımlı kaynaklı ikinci tek gözlü devre (ekrandan, 02:00:00)
  - $-v_x - 12 + (8 + 7)i + 4v_x = 0$ ve $i = -v_x/30$. Buradan $v_x = 24/5$ V, $i = -4/25$ A.
  - Soğurulan güçler: $30\,\Omega$ 768 mW, 12 V kaynak 1.92 W, $8\,\Omega$ 204.8 mW, $7\,\Omega$ 179.2 mW, bağımlı kaynak $-3.072$ W. Toplam sıfır; güç veren tek eleman bağımlı kaynaktır.
- Tek düğüm çiftli devreler
  - 120 A, $1/30\,\Omega$, 30 A, $1/15\,\Omega$ (ekrandan, 02:10:00): $-120 + 30v + 30 + 15v = 0$, $v = 2$ V; $i_1 = 60$ A, $i_2 = 30$ A. Güçler: $R_1$ 120 W, $R_2$ 60 W, 120 A kaynak $-240$ W (güç verir), 30 A kaynak 60 W (güç soğurur).
  - Akım kontrollü akım kaynaklı devre (ekrandan, 02:15:00): $i_6 = v/6000$, $i_x = -v/2000$; KAY'dan $v = 14.4$ V. 24 mA'lik kaynağın soğurduğu güç $-345.6$ mW, yani 345.6 mW verir.
  - Gerilim kontrollü akım kaynaklı devre (ekrandan, 02:20:00): $5.6 - v_x/18 + 0.1v_x - v_x/9 - 2 = 0$, $v_x = 54$ V; $i_A = 3$ A, $i_B = -5.4$ A, $i_C = 6$ A.
- Seri ve paralel eleman tanıma (ekrandan, 02:40:00 ve 02:45:00)
  - 120 mA kaynak, $125\,\Omega$ ve $50\,\Omega$ paraleldir. $40\,\Omega$ ile $20\,\Omega$ seridir; bu seri grup $240\,\Omega$'a paraleldir; bu paralel grup $2\,\Omega$'a seridir; bütün bu grup $50\,\Omega$, $125\,\Omega$ ve kaynağa paraleldir.
  - Bir başka örnekte iki ucu aynı düğüme bağlanmış bir direnç, uçları arasında gerilim farkı olmadığı için akım taşımaz ve devreden çıkarılmış gibi düşünülür.
  - Son örnek: $1\,\text{A} \parallel 3\,\Omega \parallel 5\,\Omega \parallel [(3\,\Omega \parallel 9\,\Omega) - 3\,\Omega - 5\,\Omega - (3\,\Omega \parallel 6\,\Omega)]$.
- Eşdeğer direncin ispatı
  - Seri: KGY'den $v_s = i(R_1 + \dots + R_N)$; eşdeğer devrede $v_s = iR_{\text{eş}}$. Aynı $v_s$ için aynı $i$ isteniyorsa $R_{\text{eş}} = \sum R_k$.
  - Paralel: KAY'dan $i_s = v(1/R_1 + \dots + 1/R_N)$; eşdeğer devrede $v = i_s R_{\text{eş}}$. Aynı $i_s$ için aynı $v$ isteniyorsa $1/R_{\text{eş}} = \sum 1/R_k$.
- Kaynak birleştirmeli örnekler
  - Seri devre: 80 V, 30 V ve 20 V'luk kaynaklar döngü yönüne göre birleşince 90 V; $10 + 7 + 5 + 8 = 30\,\Omega$; $i = 90/30 = 3$ A. 80 V kaynak $-240$ W soğurur, yani 240 W verir. <!-- BELİRSİZ: bu örneğin şekli karelerde yok; kaynak yönleri altyazıdan alındı. -->
  - Paralel devre (ekrandan, 03:10:00): $5 - 1 + 6 = 10$ A yukarı yönlü, $10\,\Omega \parallel 10\,\Omega = 5\,\Omega$, $v = 50$ V.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
