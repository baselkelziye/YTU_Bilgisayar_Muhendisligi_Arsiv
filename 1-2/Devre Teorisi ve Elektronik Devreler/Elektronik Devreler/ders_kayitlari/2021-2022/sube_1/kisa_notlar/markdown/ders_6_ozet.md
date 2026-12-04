# Ders 6 Çalışma Özeti

## Genel Konular

- FET ile BJT karşılaştırması
  - FET (Field Effect Transistor, alan etkili transistör) de BJT gibi üç uçlu bir transistördür. Benzer kullanım alanları: yükselteç (amplifier), anahtarlama elemanı (switching device, 1-0 lojik işlemleri) ve empedans uydurma devreleri (ekrandan, 00:05:00).
  - Temel fark: BJT akım kontrollü bir elemandır ($I_C = \beta I_B$; $I_B$ yoksa $I_C$ de akmaz). FET ise gerilim kontrollü bir elemandır; akımı gate-source gerilimi $V_{GS}$ belirler.
  - FET'lerin giriş empedansı daha yüksektir, bu yüzden kendini önceki devreden daha iyi soyutlar. BJT'lerin kazancı (gain) daha yüksektir.
  - FET'ler sıcaklık değişimlerine daha az duyarlıdır ve statik elektriğe daha duyarlıdır.
- FET türleri (ekrandan, 00:15:00)
  - JFET: Junction FET (eklemli FET).
  - MOSFET: Metal-Oxide-Semiconductor FET (metal oksit yarı iletken FET). İki alt türü vardır:
    - D-MOSFET (Depletion MOSFET): kanal ayarlamalı MOSFET.
    - E-MOSFET (Enhancement MOSFET): kanal oluşturmalı MOSFET.
  - Her türün n kanallı ve p kanallı olmak üzere iki yapısı vardır.
- JFET yapısı
  - n kanallı JFET'te ana gövde (kanal) n tipi malzemedir; etrafı belli bir derinliğe kadar bir kuşak gibi p tipi malzemeyle sarılmıştır.
  - Uç adları BJT'ye göre değişir: baz yerine gate (G, kapı), kolektör yerine drain (D), emetör yerine source (S, kaynak).
  - Drain ve source n kanala, gate p tipi malzemeye bağlıdır (ekrandan, 00:20:00).
  - $I_D = I_S$ tam eşitliği geçerlidir (BJT'de $I_C \approx I_E$ idi), çünkü gate'ten akım akmaz.
- JFET'in çalışması ve "alan etkili" adının nedeni
  - p ve n malzemenin birleştiği yerde bir fakirleşmiş bölge (depletion region) oluşur.
  - Gate ile source arasına uygulanan gerilim bu bölgeyi genişletir ya da daraltır; böylece kanaldan geçen $I_D$ ayarlanır. Gate'ten akım gönderilmez, yalnız gerilimin oluşturduğu elektrik alanıyla kanal ayarlanır; adı buradan gelir.
  - n kanallı JFET'te $V_{GS} = 0$ iken kanal açıktır ve en büyük akım $I_{DSS}$ akar. $V_{GS}$ negatife gittikçe kanal daralır; $V_{GS} = V_P$ (pinch-off, kısılma gerilimi) olduğunda iki depletion bölgesi birleşir ve $I_D = 0$ olur. Pozitif $V_{GS}$ bölgesinde çalıştırılmaz.
  - p kanallı JFET'te her şey terstir: ana malzeme p, kuşak n tipidir; pozitif $V_{GS}$ uygulandıkça kanal kapanır, negatif bölgede çalıştırılmaz (ekrandan, 00:35:00).
- JFET transfer (aktarım) karakteristiği
  - Shockley denklemi: $I_D = I_{DSS}\left(1 - \dfrac{V_{GS}}{V_P}\right)^2$.
  - $V_{GS} = 0$ iken $I_D = I_{DSS}$; $V_{GS} = V_P$ iken $I_D = 0$.
  - $I_{DSS}$ ve $V_P$ transistöre özgü sabitlerdir.
- JFET sembolü
  - Oku kanala doğru (içeri) olan sembol n kanallı JFET'tir; ok dışarı doğruysa p kanallıdır.
- D-MOSFET (kanal ayarlamalı)
  - n kanallı D-MOSFET'te p tipi bir taban (substrate) üzerinde iki n katkılı bölge vardır; bu bölgeler bir n kanalıyla birbirine bağlıdır. Drain ve source metal kontaklarla n bölgelerine bağlanır. Gate ise kanala ince bir yalıtkan SiO$_2$ tabakası üzerinden bağlıdır, malzemeye doğrudan değmez (ekrandan, 00:45:00).
  - Kanal üretimde hazır bulunur; gerilimle yalnız genişliği ayarlanır. "Kanal ayarlamalı" adı buradan gelir.
  - $V_{GS} < 0$ (depletion mode): kanal daralır, JFET gibi davranır, $V_P$'de akım sıfırlanır.
  - $V_{GS} > 0$ (enhancement mode): kanal genişler, akım $I_{DSS}$'nin üzerine çıkabilir. JFET'ten farkı budur.
  - Her iki modda da aynı Shockley denklemi kullanılır.
  - Substrate (SS) ucu genellikle source'a ya da toprağa bağlanır.
- E-MOSFET (kanal oluşturmalı)
  - Yapıda hazır kanal yoktur; sembolde kanal çizgisi kesikli çizilir.
  - n kanallı E-MOSFET'te $V_{GS}$ pozitif yönde artırıldıkça gate altında n tipi taşıyıcılar birikir; $V_{GS}$ eşik gerilimi $V_T$'yi aşınca ilk kez kanal oluşur ve akım akmaya başlar.
  - Transfer eğrisi: $I_D = k\,(V_{GS} - V_T)^2$, burada $k = \dfrac{I_{D(on)}}{(V_{GS(on)} - V_T)^2}$; doyma sınırı $V_{DS(sat)} = V_{GS} - V_T$ (ekrandan, 01:00:00).
  - p kanallı E-MOSFET'te kanal negatif $V_{GS}$ ile oluşur; eğri ters yöndedir.
- Diğer MOS yapıları
  - VMOS (dikey MOSFET) ve CMOS gibi yapılar vardır. CMOS lojik devrelerde yüksek giriş empedansı, hızlı 0-1 geçişleri ve düşük güç harcaması nedeniyle tercih edilir.

## Hocanın Özellikle Vurguladığı Kısımlar

- En çok bilinmesi gereken fark: BJT akım kontrollü, FET gerilim kontrollüdür.
  - BJT'de $I_C = \beta I_B$; FET'te $I_D$'yi $V_{GS}$ belirler. FET'lere bu yüzden gerilim kontrollü eleman denir.
- "Alan etkili" adının mantığı
  - Gate'ten akım gönderilmez; yalnız gate-source gerilimiyle depletion bölgesi genişletilip daraltılır, akım böyle ayarlanır.
- Pinch-off kavramı
  - Hoca "pinch off" ifadesini başparmakla işaret parmağının uçlarını birleştirmeye, bir tutam almaya benzetti: iki depletion bölgesi birbirine değdiğinde kanal kapanır.
- D-MOSFET'teki "depletion mode" ve "enhancement mode" adları karıştırılmamalı.
  - D-type ve E-type MOSFET türleri ayrı elemanlardır. D-MOSFET'in eğrisindeki $V_{GS} < 0$ kısmı depletion mode, $V_{GS} > 0$ kısmı enhancement mode diye adlandırılır; bu bir çalışma modudur, transistör türü değildir.
- Kısaltmaların Türkçe karşılıkları
  - D-MOSFET denince "kanal ayarlamalı", E-MOSFET denince "kanal oluşturmalı" düşünülmeli.
- Sembollerde ok yönü
  - Ok kanala doğruysa n kanal, kanaldan dışarı doğruysa p kanal.

## Kısa Tekrar Notları

- FET uçları: gate (G), drain (D), source (S). BJT karşılıkları: baz, kolektör, emetör.
- FET: gerilim kontrollü, yüksek giriş empedansı, sıcaklığa az duyarlı, statik elektriğe duyarlı. BJT: akım kontrollü, yüksek kazanç.
- JFET ve D-MOSFET: $I_D = I_{DSS}(1 - V_{GS}/V_P)^2$.
- n-JFET: $V_P \le V_{GS} \le 0$ aralığında çalışır; $V_{GS}=0 \Rightarrow I_D = I_{DSS}$, $V_{GS}=V_P \Rightarrow I_D = 0$.
- n-D-MOSFET: negatif $V_{GS}$ (depletion mode) ve pozitif $V_{GS}$ (enhancement mode) bölgelerinin ikisinde de çalışır.
- n-E-MOSFET: $V_{GS} < V_T$ iken $I_D = 0$; sonra $I_D = k(V_{GS} - V_T)^2$.
- p kanallı türlerde gerilim polariteleri ve akım yönleri terstir.
- Gate akımı sıfırdır: $I_G = 0$, $I_D = I_S$.
- Kanal ayarlamalı (D) = hazır kanal; kanal oluşturmalı (E) = kanal gerilimle oluşur, sembolde kesikli çizgi.

## Detaylı Açıklamalar

- **FET ile BJT.** Ders, önceki haftalarda görülen BJT'lerden yeni bir transistör ailesine geçişle başladı. Slayttaki karşılaştırmaya göre (ekrandan, 00:05:00) iki eleman da yükselteç, anahtar ve empedans uydurma devrelerinde kullanılır. Farklar: FET gerilim, BJT akım kontrollüdür; FET'in giriş empedansı, BJT'nin kazancı daha yüksektir; FET sıcaklık değişimlerine daha az duyarlıdır ve entegre devrelere daha kolay yerleştirilir; FET statik elektriğe daha duyarlıdır. Yüksek giriş empedansı, elemanın kendisini besleyen önceki devreyi yüklemeden onu "soyutlayabilmesi" demektir.

- **JFET'in yapısı.** n kanallı JFET'i bir silindir gibi düşünmek yararlıdır: silindirin kendisi n tipi malzemedir, etrafına belli bir derinliğe kadar p tipi bir kuşak sarılmıştır. Drain ve source n kanalın iki ucuna, gate ise p tipi kuşağa bağlıdır (ekrandan, 00:20:00). Source "kaynak" demektir; elektronlar buradan çıkar, akım ise elektronların tersi yönünde drain'den source'a akar. Gate "kapı"dır; bu kaynağın debisini ayarlar.

- **Depletion bölgesi ve kanalın daralması.** p ve n malzeme birleştiğinde aralarında bir fakirleşmiş bölge oluşur (ekrandan, 00:25:00). n kanallı JFET'te $V_{GS} = 0$ iken bu bölgeler arasında açık bir kanal kalır ve en büyük akım $I_{DSS}$ akar. Gate'e source'a göre negatif gerilim verildikçe p-n eklemi ters kutuplanır, depletion bölgeleri genişler ve kanal daralır. Belli bir gerilimde iki bölge birbirine değer, kanal tamamen kapanır ve $I_D$ sıfıra iner; bu gerilime pinch-off gerilimi $V_P$ (ya da $V_{GS(off)}$) denir. Pozitif $V_{GS}$ bölgesinde n-JFET çalıştırılmaz.

- **Çıkış karakteristiği.** Slayttaki $I_D$-$V_{DS}$ eğrilerinde (ekrandan, 00:30:00) $I_{DSS} = 8$ mA olan bir JFET için $V_{GS} = 0, -1, -2, -3$ V eğrileri ve $V_{GS} = -4\text{ V} = V_P$ çizgisi görünür. $V_{GS}$ negatifleştikçe pinch-off daha düşük $V_{DS}$'de olur ve $V_{DS}$ artsa bile $I_D < I_{DSS}$ kalır. Eğrilerin solunda ohmik bölge, pinch-off değerlerinin geometrik yerinin sağında doyma (saturation) bölgesi vardır. Çok yüksek $V_{DS}$'de ($V_{DS} > V_{DS\max}$) JFET kırılmaya girer ve $I_D$ kontrolsüz artar. Bu eğrilerdeki doyma akımları Shockley denklemiyle tutarlıdır ($I_{DSS} = 8$ mA, $V_P = -4$ V için $V_{GS} = -1, -2, -3$ V'ta sırasıyla $4{,}5$; $2$; $0{,}5$ mA; python ile kontrol edildi).

- **Transfer eğrisi.** $I_D$-$V_{GS}$ eğrisi $V_P$'den başlar, $V_{GS} = 0$'da $I_{DSS}$'ye ulaşır: $I_D = I_{DSS}(1 - V_{GS}/V_P)^2$. Özet slaytında eğrinin çiziminde kullanılan yardımcı noktalar da görünür: $V_{GS} = 0{,}3V_P$ iken $I_D \approx I_{DSS}/2$, $V_{GS} = V_P/2$ iken $I_D = I_{DSS}/4$ (ekrandan, 01:05:00).

  > **Ders sonrası not:** Hoca transfer eğrisindeki değişimi birkaç kez "eksponansiyel" diye nitelendirdi. Shockley denklemi karesel (parabolik) bir ilişkidir, üstel değildir. Aynısı E-MOSFET'in $k(V_{GS}-V_T)^2$ eğrisi için de geçerlidir.

  > **Ders sonrası not:** Hoca bir yerde n-JFET'te pozitif $V_{GS}$'nin depletion bölgesini genişletip kanalı kapatacağını, negatif $V_{GS}$'nin ise kanalı açacağını söyledi; hemen ardından doğru biçimde negatif gerilimin kanalı kapattığını ve pinch-off'a götürdüğünü anlattı. Doğrusu: n-JFET'te negatif $V_{GS}$ gate-kanal eklemini ters kutuplar, depletion bölgesini genişletir ve kanalı daraltır; pozitif $V_{GS}$ eklemi doğru kutuplayacağı için kullanılmaz.

  > **Ders sonrası not:** Hoca karşılaştırmada BJT'lerin entegre devrelere daha rahat yerleştirildiğini söyledi; slayttaki madde FET'lerin entegre devrelere daha kolay yerleştirildiğini söyler. Doğrusu slayttaki ifadedir.

- **D-MOSFET.** Slayttaki n kanallı D-MOSFET kesitinde (ekrandan, 00:45:00) p tipi taban üzerinde iki n katkılı bölge ve bunları birleştiren bir n kanalı vardır. Drain ve source metal kontaklarla n bölgelerine bağlıdır; gate ile kanal arasında ince bir SiO$_2$ yalıtkan tabakası vardır, bu yüzden gate malzemeye değmeden yalnız alan etkisiyle kanalı etkiler. Taban ayrıca substrate (SS) adlı bir uca bağlanabilir; bu uç genellikle source'a ya da toprağa bağlanır ve ayrı bir çalışma ucu gibi düşünülmez. $V_{GS}$ negatif yapıldıkça elektronlar kanaldan itilir, kanal daralır ve $V_P$'de kopar. $V_{GS}$ pozitif yapıldıkça kanala daha çok elektron çekilir, kanal kalınlaşır ve akım $I_{DSS}$'yi aşar. Slayttaki transfer eğrisinde (ekrandan, 00:50:00) $V_P = -6$ V ve $V_{GS} = +1$ V iken $I_D = 10{,}9$ mA görülür; eksendeki $I_{DSS}/2 = 4$ mA işaretine göre $I_{DSS} = 8$ mA'dır ve $8(1 + 1/6)^2 \approx 10{,}9$ mA (python ile kontrol edildi).

- **E-MOSFET.** n kanallı E-MOSFET'te p tabanda hazır kanal yoktur. Gate'e pozitif gerilim verildikçe gate altında n tipi taşıyıcılar birikir; $V_{GS}$ eşik gerilimi $V_T$'yi aşınca ilk kez kanal oluşur ve sonra hızla genişler. Slayttaki örnek eğride (ekrandan, 01:00:00) $V_T = 2$ V ve $V_{GS} = 8$ V'ta $I_D = 10$ mA'dır; buradan $k = 10/(8-2)^2 \approx 0{,}278$ mA/V$^2$ bulunur ve diğer noktalar ($V_{GS} = 4, 5, 6, 7$ V için yaklaşık $1{,}1$; $2{,}5$; $4{,}4$; $6{,}9$ mA) eğriyle uyumludur (python ile kontrol edildi). Hoca bunu matematikte $y = k(x - b)^2$ biçiminde bir parabol gibi düşünmeyi önerdi.

- **Semboller ve özet tablo.** Sembollerde ok kanala doğruysa n kanal, dışarı doğruysa p kanaldır. D-MOSFET sembolünde kanal düz (sürekli), E-MOSFET sembolünde kesikli çizilir; bazı sembollerde substrate source'a bağlı gösterilir (ekrandan, 00:55:00). Dersin sonundaki özet tabloda n kanallı JFET, D-MOSFET ve E-MOSFET'in sembolleri, denklemleri ve transfer eğrileri yan yana verildi; üçünde de $I_G = 0$ A ve $I_D = I_S$'dir (ekrandan, 01:05:00). p kanallı karşılıklarında eğriler $I_D$ eksenine göre ayna simetriğidir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
