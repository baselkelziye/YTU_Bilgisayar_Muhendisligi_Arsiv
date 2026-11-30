# Ders 13 Çalışma Özeti

## Genel Konular

- Diyot modellerinin tekrarı
  - İdeal diyot: doğru polarmada kısa devre, üzerinde gerilim düşümü yoktur; ters polarmada açık devredir.
  - Pratik model: eşik (bariyer) gerilimi ve eşik aşıldıktan sonra akımı sınırlayan bir iç direnç içerir.
  - Basitleştirilmiş model (simplified model): iç direnç ihmal edilir, diyot iletimde sabit bir gerilim kaynağı gibi düşünülür. Si için $0{,}7$ V, Ge için $0{,}3$ V, GaAs için $1{,}2$ V. Sorularda genelde bu model kullanılır.
- Diyot devrelerinde DC analiz
  - Karakteristik eğri verilen seri devrede çalışma noktası ($V_{DQ}$, $I_{DQ}$) yük doğrusuyla bulunur: $E = 10$ V, $R = 1$ k$\Omega$ için uç noktalar $I_D = 10$ mA ($V_D = 0$) ve $V_D = 10$ V ($I_D = 0$); kesişim yaklaşık $V_{DQ} \approx 0{,}78$ V, $I_{DQ} \approx 9{,}25$ mA (ekrandan, 00:05:00).
  - Seri Si diyot ve direnç: $V_R = E - 0{,}7$, $I_D = V_R/R$; $E = 8$ V, $R = 2{,}2$ k$\Omega$ için $V_R = 7{,}3$ V, $I_D \approx 3{,}32$ mA (ekrandan, 00:10:00).
  - Seri bağlı Si ve Ge diyot: toplam düşüm $0{,}7 + 0{,}3 = 1$ V; $12$ V kaynak ve $5{,}6$ k$\Omega$ ile $V_o = 11$ V, $I_D \approx 1{,}96$ mA.
  - İki kaynaklı seri devre (Örnek 2.11): KVL ile $I \approx 2{,}07$ mA, $V_o = V_2 - 5$ V (ekrandan, 00:15:00).
  - Seri-paralel iki Si diyotlu devre (Örnek 2.15): paralel koldaki direnç diyotun $0{,}7$ V'unu görür; KCL ile $I_{D_2} = I_2 - I_1 = 3{,}108$ mA (ekrandan, 00:20:00).
  - Paralel bağlı farklı malzemeden (Si ve Ge) iki diyot doğru kullanım değildir: paralel kolların gerilimi eşit olmak zorundadır, düşük eşikli diyot akımın çoğunu çeker ve yanabilir.
- Doğrultucular
  - Yarım dalga doğrultucuda $V_{dc} = 0{,}318\,V_m$; Si diyotta $V_{dc} = 0{,}318\,(V_m - 0{,}7)$. $V_m = 20$ V için $6{,}36$ V'tan $6{,}14$ V'a iner (fark $0{,}22$ V, yaklaşık %3,5) (ekrandan, 00:25:00).
  - Tam dalga (köprü) doğrultucuda $V_{dc} = 0{,}636\,V_m$; köprüde akım her yarım periyotta iki diyottan geçer, Si diyotlarda tepe değer $1{,}4$ V azalır.
  - İki diyotu dirençlerle değiştirilmiş köprü: eşit dirençler gerilimi ikiye böler, tepe $5$ V olur ve $V_{dc} = 0{,}636 \cdot 5 = 3{,}18$ V (ekrandan, 00:30:00).
- Kutuplamalı kırpıcı (clipper)
  - Seri kutup kaynağı diyotu iletime yardım ediyorsa çıkış $0$ anında kaynak gerilimiyle başlar ve giriş kaynağın tersini aşana kadar iletim sürer; Si diyotta tepe $V_m + V - 0{,}7$ olur.
- Zener diyot devreleri
  - Zener ters yönde $V_Z$ aşılınca iletir; altında açık devre kabul edilir.
  - Önce zener sökülüp yük üzerindeki gerilim $V = R_L V_i/(R + R_L)$ ile bulunur; $V \ge V_Z$ ise zener iletimdedir.
  - Örnek 2.26: $R_L = 1{,}2$ k$\Omega$ için $V = 8{,}73$ V < $10$ V, zener kesimde; $R_L = 3$ k$\Omega$ için $V = 12$ V, zener iletimde, $V_L = 10$ V, $I_Z = 2{,}67$ mA, $P_Z = 26{,}7$ mW < $P_{ZM} = 30$ mW (ekrandan, 00:35:00 ve 00:40:00).
  - Örnek 2.27: $V_L$'yi $10$ V'ta tutan $R_L$ aralığı $250\ \Omega$–$1{,}25$ k$\Omega$, $I_L$ aralığı $8$–$40$ mA, $P_{max} = 320$ mW (ekrandan, 00:45:00).
- BJT DC kutuplama
  - npn transistörde base-emitter doğru, base-collector ters polarmalıdır; bu yüzden $V_{BC}$ negatif çıkmalıdır.
  - Temel bağıntılar: $I_E = I_C + I_B$, $I_C = \beta I_B$, $I_E = (\beta + 1) I_B$, $V_{BE} = 0{,}7$ V (Si).
  - Sabit kutuplama, emiter kutuplama, gerilim bölücülü kutuplama, emiter dirençli ve emitersiz kolektör geri beslemeli kutuplama örnekleri çözüldü; ayrıca istenen $I_C$ ve $V_{CE}$ için dirençlerin bulunduğu ters (tasarım) sorusu çözüldü.
- Paralel ve seri kırpıcı farkı
  - Seri kırpıcıda diyot kaynakla seridir, çıkış dirençten alınır; diyot iletimdeyken çıkış görülür.
  - Paralel kırpıcıda çıkış diyot (ve varsa kutup kaynağı) uçlarından alınır; ideal diyot iletimdeyken çıkış kutup kaynağının gerilimine (kaynak yoksa sıfıra) sabitlenir, kesimdeyken giriş çıkışa geçer.

## Hocanın Özellikle Vurguladığı Kısımlar

- Sorulardaki en kritik nokta diyotun ideal mi, basitleştirilmiş model mi olduğudur
  - Eşik geriliminin hesaba katılıp katılmayacağı bütün sonuçları değiştirir.
- Base akımı çok küçük olmalıdır
  - $I_B$ mikroamper mertebesinde, $I_C$ ve $I_E$ miliamper mertebesindedir. $I_B$ büyük çıkıyorsa hesapta hata vardır.
- $I_E \approx I_C$ yaklaşımı
  - $I_B$ ihmal edilecek kadar küçük olduğundan, aksi belirtilmedikçe emiter direncinden geçen akım $I_C$ alınabilir.
- Gerilim bölücülü devrede baz akımını oluşturan gerilim besleme gerilimi değil, Thevenin gerilimidir
  - $22$ V'luk beslemede bölücü $2$ V verir; denklem $2 - 0{,}7$ ile yazılır ve baz akımı $R_{Th}$ ile çarpılır.
- DC analizde kondansatörler açık devredir
  - Kolektör geri beslemeli devrede kondansatörlü kollar DC hesaba girmez.
- Zener devresinde yük direnci, zenerin iletime girip girmeyeceğini belirler
  - Paralel kollarda gerilim eşit olduğundan zener uçlarındaki gerilim yük gerilimidir.
- Kırpıcı ve kenetleyici devreleri ezberlenmemeli
  - Devreyi önce kâğıt üzerinde çözüp sonra simülasyonda değerleri değiştirerek denemek gerekir; kural ezberlemek yerine diyodun ne zaman iletimde olduğu düşünülmelidir.

## Kısa Tekrar Notları

- İdeal diyot: iletimde $0$ V. Basitleştirilmiş model: Si $0{,}7$ V, Ge $0{,}3$ V, GaAs $1{,}2$ V.
- Yük doğrusu uç noktaları: $I_D = E/R$ ($V_D = 0$) ve $V_D = E$ ($I_D = 0$).
- Seri diyotlarda eşik gerilimleri toplanır; farklı malzemeden diyotlar paralel bağlanmaz.
- Yarım dalga $V_{dc} = 0{,}318\,V_m$, tam dalga $V_{dc} = 0{,}636\,V_m$; Si diyot başına $0{,}7$ V düşülür.
- Zener: önce zeneri sök, $V = R_L V_i/(R+R_L)$ bul, $V_Z$ ile karşılaştır. İletimde $I_Z = I_R - I_L$, $P_Z = V_Z I_Z \le P_{ZM}$.
- $R_{L,min} = R V_Z/(V_i - V_Z)$, $I_{L,min} = I_R - I_{ZM}$, $R_{L,max} = V_Z/I_{L,min}$.
- Sabit kutuplama: $I_B = (V_{CC} - V_{BE})/R_B$, $V_{CE} = V_{CC} - I_C R_C$.
- Emiter kutuplama: $I_B = (V_{CC} - V_{BE})/(R_B + (\beta+1)R_E)$, $V_{CE} \approx V_{CC} - I_C(R_C + R_E)$.
- Gerilim bölücü: $R_{Th} = R_1 \parallel R_2$, $E_{Th} = V_{CC} R_2/(R_1+R_2)$, $I_B = (E_{Th} - V_{BE})/(R_{Th} + (\beta+1)R_E)$.
- Kolektör geri besleme: $I_B = (V_{CC} - V_{BE})/(R_B + \beta(R_C + R_E))$.
- npn'de $V_{BC} < 0$ çıkmalıdır (base-collector ters polarma).

## Detaylı Açıklamalar

- **Diyot karakteristiği ve çalışma noktası.** Karakteristik eğrisi verilmiş bir Si diyot, $10$ V kaynak ve $1$ k$\Omega$ dirençle seri bağlıdır (ekrandan, 00:05:00). Diyot kısa devre sayılırsa ($V_D = 0$) akım $10/1\text{ k}\Omega = 10$ mA; diyot açık devre sayılırsa ($I_D = 0$) KVL'den $V_D = 10$ V olur. Bu iki noktayı birleştiren doğru eğriyi yaklaşık $V_{DQ} = 0{,}78$ V, $I_{DQ} = 9{,}25$ mA noktasında keser. Direnç gerilimi iki yoldan bulunabilir: $I_{DQ} R = 9{,}25$ V ya da $E - V_{DQ} = 9{,}22$ V; aradaki fark eğriden okuma yuvarlamasından gelir.
- **İki kaynaklı devre ve KVL.** $E_1 = 10$ V, $R_1 = 4{,}7$ k$\Omega$, Si diyot, $R_2 = 2{,}2$ k$\Omega$ ve $E_2 = -5$ V seri bir halkadır (ekrandan, 00:15:00). Halka denklemi $10 - 4{,}7\text{k}\,I - 0{,}7 - 2{,}2\text{k}\,I + 5 = 0$ verir; $I = 14{,}3/6{,}9\text{ k}\Omega \approx 2{,}07$ mA. Çıkış $V_o = V_2 - 5$ V'tur. $V_2 = 2{,}2\text{ k}\Omega \cdot 2{,}07\text{ mA} \approx 4{,}56$ V olduğundan $V_o \approx -0{,}44$ V çıkar.
  - Ders sonrası not: Hoca $V_2$'yi yaklaşık $4{,}4$ V, $V_o$'yu yaklaşık $-0{,}6$ V diye kabaca yuvarladı; python ile hesap $V_2 \approx 4{,}56$ V, $V_o \approx -0{,}44$ V verir.
- **Seri-paralel diyot devresi.** $20$ V kaynağa seri $D_1$ (Si), ardından paralel $D_2$ (Si) ve $R_1 = 3{,}3$ k$\Omega$, dönüşte $R_2 = 5{,}6$ k$\Omega$ vardır (ekrandan, 00:20:00). $R_1$, $D_2$'ye paralel olduğundan $0{,}7$ V görür: $I_1 = 0{,}212$ mA. Halkada $V_2 = 20 - 0{,}7 - 0{,}7 = 18{,}6$ V ve $I_2 = 3{,}32$ mA. Alt düğümde KCL: $I_{D_2} = 3{,}32 - 0{,}212 = 3{,}108$ mA.
- **Doğrultucuda eşik geriliminin etkisi.** Yarım dalga doğrultucuda tepe $20$ V iken ideal diyotla $V_{dc} = -0{,}318 \cdot 20 = -6{,}36$ V, Si diyotla $-0{,}318 \cdot 19{,}3 \approx -6{,}14$ V olur (ekrandan, 00:25:00). Tepe değer $200$ V'a çıkarılınca fark ($-63{,}6$ V'a karşı $-63{,}38$ V) çoğu uygulamada ihmal edilebilir. Köprünün iki diyotu yerine eşit dirençler konan devrede her yarım periyotta akım tek diyottan geçer ve gerilim dirençler arasında yarı yarıya bölünür; çıkış tepesi $5$ V, $V_{dc} = 3{,}18$ V olur (ekrandan, 00:30:00).
- **Zener ile gerilim regülasyonu.** $V_i = 16$ V, $R = 1$ k$\Omega$, $V_Z = 10$ V, $P_{ZM} = 30$ mW (ekrandan, 00:35:00). $R_L = 3$ k$\Omega$ için zener sökülünce $V = 12$ V çıkar; $10$ V'u aştığı için zener iletimdedir ve yük gerilimini $10$ V'a sabitler. $V_R = 6$ V, $I_R = 6$ mA, $I_L = 10/3 = 3{,}33$ mA, $I_Z = 2{,}67$ mA, $P_Z = 26{,}7$ mW'tır; $30$ mW sınırının altında olduğundan zener bozulmaz.
- **BJT kutuplama örnekleri.** Sabit kutuplamada ($V_{CC} = 12$ V, $R_B = 240$ k$\Omega$, $R_C = 2{,}2$ k$\Omega$, $\beta = 50$) $I_B = 47{,}08\ \mu$A, $I_C = 2{,}35$ mA, $V_{CE} = 6{,}83$ V, $V_{BC} = -6{,}13$ V'tur (ekrandan, 00:50:00). Emiter kutuplamada ($V_{CC} = 20$ V, $R_B = 430$ k$\Omega$, $R_C = 2$ k$\Omega$, $R_E = 1$ k$\Omega$, $\beta = 50$) $I_B = 40{,}1\ \mu$A, $I_C \approx 2{,}01$ mA, $V_{CE} = 13{,}97$ V'tur (ekrandan, 01:05:00). Gerilim bölücülü devrede ($22$ V, $39$ k$\Omega$/$3{,}9$ k$\Omega$, $R_C = 10$ k$\Omega$, $R_E = 1{,}5$ k$\Omega$, $\beta = 140$) $E_{Th} = 2$ V, $R_{Th} \approx 3{,}55$ k$\Omega$, $I_B \approx 6{,}05\ \mu$A, $I_C \approx 0{,}85$ mA, $V_{CE} \approx 12{,}22$ V'tur (ekrandan, 01:10:00). Emitersiz kolektör geri beslemede ($20$ V, $R_B = 680$ k$\Omega$, $R_C = 4{,}7$ k$\Omega$, $\beta = 120$) $I_B = 15{,}51\ \mu$A, $I_C = 1{,}86$ mA, $V_{CE} = 11{,}26$ V, $V_{BC} = -10{,}56$ V'tur (ekrandan, 01:15:00).
- **Paralel kırpıcının mantığı.** Paralel kırpıcıda çıkış diyot kolundan ölçülür. İdeal diyot iletime geçtiğinde kol kısa devre gibi olur ve çıkış o koldaki kutup kaynağının gerilimini gösterir; diyot kesimdeyken kol çok büyük bir direnç gibi davranır ve giriş çıkışa yansır. İki diyot ve iki kutup kaynağı ($V_1$, $V_2$) ters yönlü bağlanırsa pozitif yarım periyotta çıkış $V_1$'de, negatif yarım periyotta $-V_2$'de kırpılır (ekrandan, 01:30:00). Aynı çıkış dalgasını farklı devrelerle de elde etmek mümkündür; bu, analizden çok devre sentezi (tasarım) sorusudur.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
