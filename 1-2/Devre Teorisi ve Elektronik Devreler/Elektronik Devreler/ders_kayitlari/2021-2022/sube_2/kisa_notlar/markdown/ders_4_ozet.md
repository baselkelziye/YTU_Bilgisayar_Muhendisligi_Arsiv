# Ders 4 Çalışma Özeti

## Genel Konular

- Diyot modellerinin tekrarı
  - Slayttaki "Diode Equivalent Circuits (Models)" tablosu üzerinden üç model hatırlatılır (ekrandan, 00:15:00): parçalı doğrusal model (eşik gerilimi $V_T$ + iç direnç $r_{av}$ + ideal diyot), basitleştirilmiş model ($V_T$ + ideal diyot, koşul $R_{network} \gg r_{av}$) ve ideal diyot (koşullar $R_{network} \gg r_{av}$, $E_{network} \gg V_T$).
  - Devre şemasında diyotun yanında "Si" ya da "Ge" yazıyorsa, soruda ayrıca söylenmese de diyot ideal olmayan diyot sayılır; malzeme eşik (bariyer) gerilimini belirler.
  - İç direnç, karakteristik eğrinin eşikten sonraki eğimini oluşturur. Karakteristik eğri verilmemişse sorularda basitleştirilmiş model kullanılır: Si için 0,7 V, Ge için 0,3 V.
- Karakteristik eğri ve yük hattı ile Q-noktası
  - Seri devre: $E = 10$ V, Si diyot, $R = 1$ kΩ; diyot karakteristiği grafikle verilmiş (ekrandan, 00:20:00).
  - Yük hattının iki ucu: $V_D = 0$ iken $I_D = E/R = 10$ mA; $I_D = 0$ iken $V_D = E = 10$ V.
  - Yük hattı ile karakteristiğin kesiştiği nokta Q-noktasıdır: $V_{D_Q} \cong 0{,}78$ V, $I_{D_Q} \cong 9{,}25$ mA (ekrandan, 00:25:00).
  - $V_R = I_{D_Q} R = 9{,}25$ V ya da $V_R = E - V_{D_Q} = 9{,}22$ V; fark grafiğin okunma hassasiyetinden gelir.
  - Hoca ayrıca 4,7 V civarında iletime geçen, malzemesi bilinmeyen bir diyot için aynı yöntemi tahtada çizer: eşik gerilimi her zaman 0,7 V değildir, karakteristikten okunur.
- Seri diyot devreleri (basitleştirilmiş model)
  - $E = 8$ V, Si diyot, $R = 2{,}2$ kΩ: $V_R = 7{,}3$ V, $I = 3{,}32$ mA.
  - 12 V kaynağa seri Si ve Ge diyot ve 5,6 kΩ: $V_o = 12 - 0{,}7 - 0{,}3 = 11$ V, $I = 1{,}96$ mA.
  - İki kaynaklı devre ($E_1 = 10$ V, 4,7 kΩ, Si diyot, 2,2 kΩ, $E_2 = -5$ V): KVL ile $I = 14{,}3/6{,}9\text{ k} \approx 2{,}07$ mA (ekrandan, 00:40:00).
- Seri-paralel diyot devresi
  - $E = 20$ V, iki Si diyot, $R_1 = 3{,}3$ kΩ, $R_2 = 5{,}6$ kΩ: $I_1 = 0{,}212$ mA, $I_2 = 3{,}32$ mA, $I_{D_2} = 3{,}108$ mA (ekrandan, 00:45:00).
- Doğrultucular ve DC seviye
  - Yarım dalga: 20 V tepe değerli sinüs, ters bağlı diyot, 2 kΩ; çıkış negatif yarım dalgalardır, $V_{dc} = -0{,}318 V_m = -6{,}36$ V (ekrandan, 00:50:00). Si diyotla $-0{,}318(19{,}3) = -6{,}14$ V.
  - İki diyot ve üç 2 kΩ dirençli köprü: her iki yarım periyotta çıkış aynı yönde ve tepe değeri 5 V'tur; DC seviye $0{,}636 \cdot 5 = 3{,}18$ V (ekrandan, 00:55:00).
  - DC ofsetli sinüsün diyottan geçirildiği bir soru tahtada yorumlanır.
- Zener diyot
  - Zener ters yönde $V_Z$ değerini aşan gerilim görünce iletime geçer; $P_{ZM}$ üzerinden geçebilecek en büyük akımı belirler.
  - Örnek: $V_i = 16$ V, $R = 1$ kΩ, $V_Z = 10$ V, $P_{ZM} = 30$ mW (ekrandan, 01:00:00). $R_L = 1{,}2$ kΩ için zener kesimde ($V = 8{,}73$ V). $R_L = 3$ kΩ için zener iletimde: $V_L = 10$ V, $I_Z = 2{,}67$ mA, $P_Z \approx 26{,}7$ mW.
  - Yük direnci aralığı: $V_i = 50$ V, $R = 1$ kΩ, $V_Z = 10$ V, $I_{ZM} = 32$ mA: $R_{L,min} = 250$ Ω, $I_{L,min} = 8$ mA, $R_{L,max} = 1{,}25$ kΩ, $P_{max} = 320$ mW (ekrandan, 01:10:00).
- BJT DC analizi
  - npn transistörde baz-emetör eklemi doğru, baz-kolektör eklemi ters kutuplanmalıdır. Baz-emetör eklemi bir diyot gibi düşünülür ($V_{BE} = 0{,}7$ V).
  - Sabit kutuplama: $V_{CC} = 12$ V, $R_B = 240$ kΩ, $R_C = 2{,}2$ kΩ, $\beta = 50$: $I_B = 47{,}08$ µA, $I_C = 2{,}35$ mA, $V_{CE} = 6{,}83$ V, $V_{BC} = -6{,}13$ V (ekrandan, 01:15:00).
  - Emetör kararlı kutuplama: $V_{CC} = 20$ V, $R_B = 430$ kΩ, $R_C = 2$ kΩ, $R_E = 1$ kΩ, $\beta = 50$: $I_B = 40{,}1$ µA, $I_C = 2{,}01$ mA, $V_{CE} = 13{,}97$ V, $V_C = 15{,}98$ V, $V_B \approx 2{,}7$ V, $V_{BC} = -13{,}27$ V (ekrandan, 01:25:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Şemada "Si/Ge" yazması diyotu ideal olmayan yapar
  - Soruda "ideal olmayan" kelimesi geçmese de malzeme belirtilmişse eşik gerilimi hesaba katılır.
- Q-noktası karakteristikten bulunur
  - "Silisyum 0,7 V'tur" kabulü bir yaklaşıklıktır. Üretici karakteristiği verilmişse gerçek iletim gerilimi (bu örnekte 0,78 V) yük hattının kesiştiği noktadan okunur.
- Sinüsün tek yarısının DC değeri $0{,}318 V_m$, iki yarısının $0{,}636 V_m$
  - Tam sinüsün ortalaması sıfırdır; bir yarısı silinince ortalama sıfırdan farklı olur. Frekans değişse de oran değişmez.
- Zenerde iki koşul
  - Zener geriliminin aşılması gerekir ve zener akımı $I_{ZM}$ değerini geçmemelidir.
- Transistör sorularında denklemleri adım adım yazmak
  - Baz akımı mikroamper, kolektör akımı miliamper mertebesinde çıkmalıdır. $V_{BC}$ negatif çıkmalıdır, çünkü baz-kolektör eklemi ters kutuplanmıştır.
  - Emetörde direnç varsa baz çevresi denkleminde $I_E = (\beta + 1) I_B$ yazılır, böylece $R_E$ baz devresine $(\beta + 1) R_E$ olarak yansır.
  - DC analizde kondansatörler açık devre sayılır.

## Kısa Tekrar Notları

- Basitleştirilmiş diyot modeli: eşik gerilimi kaynağı + ideal diyot; Si 0,7 V, Ge 0,3 V.
- Yük hattı uçları: $I_D = E/R$ ($V_D = 0$), $V_D = E$ ($I_D = 0$). Kesişim Q-noktasıdır.
- Seri devrede akım: $I = (E - \sum V_T)/\sum R$. KVL'de kaynak yönlerine dikkat edilir.
- Paralel kollardaki gerilim eşittir; düğümde KCL ile diyot akımı bulunur.
- Yarım dalga: $V_{dc} = 0{,}318 V_m$; tam dalga: $V_{dc} = 0{,}636 V_m$. Si diyotta $V_m$ yerine $V_m - 0{,}7$ kullanılır.
- Zener kontrolü: zeneri çıkarıp yük gerilimini hesapla; $V \ge V_Z$ ise iletimde ve $V_L = V_Z$.
- Zener: $I_Z = I_R - I_L$, $P_Z = V_Z I_Z$.
- BJT: $I_C = \beta I_B$, $I_E = I_B + I_C = (\beta + 1) I_B \approx I_C$.
- Sabit kutuplama: $I_B = (V_{CC} - V_{BE})/R_B$, $V_{CE} = V_{CC} - I_C R_C$.
- Emetör kararlı: $I_B = (V_{CC} - V_{BE})/(R_B + (\beta + 1) R_E)$, $V_{CE} \approx V_{CC} - I_C (R_C + R_E)$.

## Detaylı Açıklamalar

- **Diyot modelleri.** Gerçek diyotun karakteristiği eşik geriliminden sonra sonsuz dikliğe değil, iç dirençten gelen bir eğime sahiptir. Parçalı doğrusal model bunu $V_T$ kaynağı, $r_{av}$ direnci ve ideal diyotun serisiyle gösterir. Devredeki dirençler $r_{av}$'den çok büyükse direnç atılır ve basitleştirilmiş model elde edilir. Kaynak gerilimi de $V_T$'den çok büyükse eşik de atılabilir; bu ideal diyottur, sıfırın üstünde kısa devre, altında açık devre gibi davranır. Hoca derste ağırlıklı olarak basitleştirilmiş modelin kullanılacağını, eğim bilgisinin ancak karakteristik verildiğinde önem kazanacağını söyler.
- **Yük hattı yöntemi.** $E = 10$ V, $R = 1$ kΩ'luk seri devrede devrenin kendisi bir doğru denklemi verir: $E = V_D + I_D R$. Bu doğrunun eksenleri kestiği noktalar $V_D = 0 \Rightarrow I_D = 10$ mA ve $I_D = 0 \Rightarrow V_D = 10$ V'tur. Diyotun kendi karakteristiği ise üretici tarafından verilir. İki eğrinin kesişimi diyotun gerçekte çalıştığı noktadır: $V_{D_Q} \cong 0{,}78$ V, $I_{D_Q} \cong 9{,}25$ mA (ekrandan, 00:25:00). Hoca bunu "silisyum 0,7 V" kabulünün bir düzeltmesi olarak yorumlar: 0,7 V kabulüyle akım $9{,}3$ mA çıkardı, karakteristikle $9{,}25$ mA çıkar.
- **İki kaynaklı seri devre.** $E_1 = 10$ V kaynağı, 4,7 kΩ, Si diyot, 2,2 kΩ ve $E_2 = -5$ V'luk kaynak aynı çevrededir. Çıkış ucu açık olduğu için $V_o$ ucundan akım geçmez. KVL: $10 - 4{,}7\text{k}\,I - 0{,}7 - 2{,}2\text{k}\,I + 5 = 0$, buradan $I = 14{,}3/6{,}9\text{k} \approx 2{,}07$ mA. $V_1 = 4{,}7\text{k}\,I \approx 9{,}74$ V, $V_2 = 2{,}2\text{k}\,I \approx 4{,}56$ V ve $V_o = V_2 - 5 \approx -0{,}44$ V olur (son değerler derste hesaplanmadı, python ile hesaplandı).
- **Doğrultucuların DC seviyesi.** Yarım dalga doğrultucuda çıkış yalnız bir yarım periyotta vardır; ortalaması $V_m/\pi = 0{,}318 V_m$'dir. Diyot ters bağlıysa çıkış negatif yarım dalgalardan oluşur ve DC seviye işaretiyle birlikte $-6{,}36$ V çıkar. Si diyotta tepe değeri 0,7 V azalır: $-6{,}14$ V. Giriş 200 V'a çıkarılırsa iki sonuç arasındaki fark yine yaklaşık 0,22 V kalır; bağıl olarak önemsizleşir. Köprü devresinde iki yarım periyot da çıkışa aynı yönde aktarıldığı için DC seviye iki katıdır: $0{,}636 V_m$.
- **Zener regülatör analizi.** Önce zener devreden çıkarılıp yük üzerindeki gerilim gerilim bölücüyle bulunur. $R_L = 1{,}2$ kΩ'da bu $8{,}73$ V'tur, 10 V'tan küçük olduğundan zener kesimdedir: $V_L = 8{,}73$ V, $V_R = 7{,}27$ V, $I_Z = 0$, $P_Z = 0$. $R_L = 3$ kΩ'da açık devre gerilimi 12 V'tur, zener iletimdedir ve yük gerilimini 10 V'a sabitler. $V_R = 6$ V, $I_R = 6$ mA, $I_L = 3{,}33$ mA, $I_Z = 2{,}67$ mA, $P_Z \approx 26{,}7$ mW; bu değer 30 mW sınırının altındadır.
- **Zener için yük aralığı.** Zenerin iletimde kalması için yük gerilimi en az 10 V olmalıdır: $R_{L,min} = R V_Z/(V_i - V_Z) = 250$ Ω. Bu durumda seri dirençten $I_R = 40$ mA geçer. Zener akımı en fazla 32 mA olabileceğinden yük en az $8$ mA çekmelidir; bu da $R_{L,max} = 10\text{ V}/8\text{ mA} = 1{,}25$ kΩ demektir. Zenerin en büyük gücü $10 \cdot 32 = 320$ mW'tır.
- **BJT kutuplama.** Transistör, baz-emetör ve baz-kolektör arasında birbirine ters bağlı iki diyot gibi düşünülür. Sabit kutuplamada baz çevresi $12 - 240\text{k}\,I_B - 0{,}7 = 0$ verir, kolektör çevresi $12 - I_C R_C - V_{CE} = 0$. Emetörde $R_E$ varsa baz çevresine $- R_E I_E$ terimi eklenir ve $I_E = (\beta+1) I_B$ yerine konarak tek bilinmeyenli denklem elde edilir. $V_B$, $V_C$, $V_E$ toprağa göre gerilimlerdir; çift indisli gerilimler bunların farkıdır ($V_{BC} = V_B - V_C$).

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
