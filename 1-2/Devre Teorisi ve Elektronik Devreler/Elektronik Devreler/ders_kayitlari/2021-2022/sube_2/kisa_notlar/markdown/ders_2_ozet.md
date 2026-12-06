# Ders 2 Çalışma Özeti

## Genel Konular

- Sensör, eyleyici ve transdüser kavramı
  - Transdüser (transducer), bir fiziksel niceliği başka bir fiziksel niceliğe çeviren çeviricidir. Sensörler ve eyleyiciler (actuator) transdüser ana başlığının iki alt başlığıdır.
  - Sensör dış dünyadan bir niceliği (sıcaklık, basınç, ışık, ses) okuyup çoğunlukla elektriksel bir büyüklüğe (gerilim, direnç, akım) çevirir. Örnek: sıcaklığı bir gerilim genliğiyle göstermek; sıvılı (analog) termometrenin sıcaklığı genleşmeye çevirmesi; mikrofonun ses dalgasını elektriksel işarete çevirmesi.
  - Eyleyici sensörün tersidir: sistemden aldığı elektriksel işaretle dış dünyadaki bir fiziksel niceliği değiştirir (ısıtıcı, fan, motor, ışık).
  - Dersin akışı slaytta beş başlıktır: giriş, sensör başarımının tanımlanması, sensörler, eyleyiciler, laboratuvar ölçü aletleri (ekrandan, 00:10:00).
- Sensör başarımını tanımlayan parametreler (ekrandan, 00:15:00 ve 00:20:00)
  - Range (ölçüm aralığı): ölçülebilecek en büyük ve en küçük değerler. Yüksek sıcaklıkta çalışacak bir tasarımda aralığı yetmeyen sensör kullanılmaz.
  - Resolution / discrimination (çözünürlük): ölçülen değerde algılanabilen en küçük değişim. Hassas ölçüm gereken problemde adımları geniş (çözünürlüğü düşük) sensör seçilmez.
  - Error (hata): ölçülen değer ile gerçek değer arasındaki fark; slaytta rastgele (random) ve sistematik (systematic) hatalar diye ikiye ayrılır.
  - Accuracy, inaccuracy, uncertainty: doğruluk, beklenen en büyük hatanın ölçüsüdür.
  - Linearity (doğrusallık): "doğru çizgi" yanıtından en büyük sapma. Slayttaki grafikte basınca karşı sensör çıkışının gerçek eğrisi, en iyi uyan doğrudan (best fit line) giderek ayrılır.
  - Sensitivity (duyarlılık): ölçülen nicelikteki belirli bir değişimin çıkışta oluşturduğu değişimin ölçüsü; çözünürlükle yakından ilişkilidir.
- Doğruluk (accuracy) ve kesinlik (precision) farkı
  - Doğruluk ölçümlerin gerçek değere yakınlığı, kesinlik ise tekrarlanan ölçümlerin birbirine yakınlığıdır.
  - Dağınık ve gerçek değerden uzak ölçüm: düşük kesinlik, düşük doğruluk (en istenmeyen durum). Gerçek değerden uzak ama tek bir noktada kümelenmiş ölçüm: yüksek kesinlik, düşük doğruluk. Gerçek değer etrafında kümelenmiş ölçüm: hem kesin hem doğru (istenen durum).
  - Ok atışı benzetmesi: oku hep aynı yere atmak kesinliktir; hep 12'den vurmak hem doğru hem kesin atıştır.
- Sensörlerin fiziksel yapıları
  - Dirençsel (resistive), endüktif (bobin), kapasitif (kondansatör), piezoelektrik (kuvvet ya da basınçla gerilimi değişen), fotorezistif (ışıkla direnci değişen), elastik (gerilme ve uzamayla direnci ya da gerilimi değişen) ve termal yapılar.
- Sensör örnekleri
  - Dirençsel termometre: içinde sarılmış tel ya da zikzak iletken yollar vardır; sıcaklıkla direnç değişir. Doğrusaldır ama duyarlılığı düşüktür; daha çok fabrikalarda büyük sıcaklık değişimleri için kullanılır.
  - Termistör: daha küçük, daha duyarlı dirençsel sıcaklık sensörü; küçük devrelerde kullanılır.
  - pn eklem (yarı iletken) sıcaklık sensörü, örnek LM35: ucuz, doğrusal ve kullanımı kolaydır; sıcaklık aralığı sınırlıdır (slaytta yaklaşık $-50$ °C ile $150$ °C) (ekrandan, 00:25:00). Hoca, küçük bir aşırı gerilim ya da akımın bu entegreyi yakabileceğini vurguladı.
  - Fotovoltaik (güneş hücresi): ışık enerjisini elektriğe çevirir, çok düşük akım üretir. Fotodiyot bunun küçük, yalnız ışığın var ya da yok olduğunu anlamaya yetecek akım üreten sürümüdür.
  - Fotoiletken (photoconductive) sensör, örnek LDR: ışıkla iki bacak arasındaki iletkenlik değişir; gündüz ışıkları söndüren, gece yakan devrelerde kullanılır.
  - Gerinim ölçer (strain gauge): uzama ve daralmayla direnci değişir. Araç koltuğundaki emniyet kemeri uyarısı örneği: sensör ağırlığı değil genleşmeyi ölçer.
  - Anahtarlar (switch): mekanik açma-kapamayı algılar, devreye 1 ya da 0 bilgisi verir.
  - Opto-anahtarlar: bir ışık kaynağı ve bir ışık sensörü tek gövdededir; yansıtmalı (reflective) ve yarıklı (slotted) iki yaygın türü vardır (ekrandan, 00:30:00). Yarıklı türde araya giren cisim ışığı keser; oda giriş sayacı ve güvenlik alarmı gibi projelerde kullanılır.
  - Ses sensörleri: mikrofon, kulaktaki kemikçiklere benzer biçimde bir zarın titreşimini algılar.
- Sensörün devreye bağlanması (sensor interfacing) (ekrandan, 00:35:00)
  - Dirençsel sensörler genellikle gerilim bölücü olarak kullanılır: $V$ ile $0$ V arasında üstte sabit $R_1$, altta sensör $R_s$ vardır; çıkış $V_o$ ikisinin birleşim noktasından alınır.
  - $V_o = V \dfrac{R_s}{R_1 + R_s}$. Sensör direnci ölçülen nicelikle değiştikçe $V_o$ değişir. Slayta göre bu çıkış direnç değişimiyle doğrusal ilişkili değildir.
  - Anahtar da aynı yerde kullanılabilir: anahtar açıkken $V_o = V$, kapalıyken $V_o = 0$ olur.
  - Mekanik anahtarlarda kapanma anında sıçrama (bouncing) olur; butona bir kez basmak birkaç durum geçişi olarak algılanabilir.
  - Kapasitif ve endüktif sensörler genellikle AC devrelerde çalışır, çünkü kondansatör ve bobinin davranışı frekansa bağlıdır.
- Eyleyiciler (ekrandan, 00:40:00 ve 00:45:00)
  - Isıtıcılar (direnç ısıtıcı), ışık eyleyicileri (LED, sıvı kristal ekran, fiber optik iletişimde lazer diyot), solenoid, analog ölçü aleti göstergeleri.
  - Solenoid: gerilim verilince oluşan manyetik alan solenoid başını içeri çeker; gerilim kesilince baş dışarı çıkar.
  - Motorlar: AC motor yüksek güç için, DC motor düşük güç için kullanılır. Adım (step) motor kutuplamanın sırayla kaydırılmasıyla adım adım döner, konum bilgisi korunur; robotikte ve döner kamera gibi açı kontrolü gereken yerlerde tercih edilir. DC motorda gerilim kesildiğinde motor tam istenen açıda durmaz.
  - Ses eyleyicileri: hoparlör (kalıcı mıknatıs ve diyaframa bağlı hareketli bobin), yüksek frekansta piezoelektrik ultrasonik dönüştürücüler (dar frekans aralığında çalışır).
- Laboratuvar ölçü aletleri
  - Osiloskop (analog ya da dijital) yalnız ölçü aletidir: devreye gerilim, akım ya da frekans vermez. Ekrandaki ölçek ayarı yalnız gösterimin çözünürlüğünü değiştirir, girişteki işareti değiştirmez.
  - Dijital multimetre (avometre) gerilim, akım ve direnç ölçer. Slayta göre basit cihazlar AC işaretin ortalamasını 1,11 ile çarparak sinüsün etkin (rms) değerini gösterir; gelişmiş cihazlar gerçek rms (true r.m.s.) dönüştürücü kullanır (ekrandan, 00:50:00).
  - Gerilim ölçülecek noktaya paralel, akım ölçülecek kola seri bağlanarak ölçülür. Direnç ve eşdeğer direnç ölçülürken eleman ya da devre kaynaktan ayrılmış olmalıdır.
- Yarı iletkenler ve diyot
  - Diyot, akımı yalnız tek yönde geçiren iki uçlu (anot ve katot) devre elemanıdır. İdeal diyot doğru bağlanınca kısa devre (ileri yön direnci 0), ters bağlanınca açık devre (ters yön direnci sonsuz) gibi davranır.
  - Elektronikte kullanılan üç yarı iletken malzeme: silisyum, germanyum, galyum arsenit. Katkılama (doping) ile n tipi (iletim bandında fazla elektron) ve p tipi (valans bandında fazla boşluk) malzeme elde edilir (ekrandan, 01:10:00).
  - p ve n tipi yan yana gelince yük taşıyıcılar karşı tarafa geçer, ortada yük dengesizliği ve buna bağlı potansiyel engeli oluşur. Bu bölgeye tükenme (depletion) bölgesi ya da uzay yükü (space charge) bölgesi denir (ekrandan, 01:25:00).
  - Eklemde iki küçük akım vardır: çoğunluk taşıyıcılarının engeli aşmasıyla oluşan difüzyon akımı ve azınlık taşıyıcılarının sürüklenmesiyle oluşan sürüklenme (drift) akımı. Yalıtılmış eklemde bu iki akım birbirini dengeler, net akım sıfırdır (ekrandan, 01:15:00).
  - Doğru polarma (forward bias): p tarafına artı, n tarafına eksi verilir. Engel küçülür, difüzyon akımı büyür, drift akımı değişmez. Ters polarma (reverse bias): engel büyür, yalnız küçük drift akımı kalır (ekrandan, 01:20:00).
  - Ters polarmada akan küçük akım ters doyma akımıdır ($-I_s$); hesaplarda sıfır alınır.
  - Pratik diyotta tükenme bölgesini kapatmak için eşik gerilimi gerekir: silisyum için 0,7 V, germanyum için 0,3 V, galyum arsenit için 1,2 V.
- Zener bölgesi, sıcaklık ve diğer diyot özellikleri
  - Ters gerilim çok büyürse diyot kırılır (breakdown) ve ters akım çok artar. Zener bölgesine girmeden uygulanabilecek en büyük ters gerilime tepe ters gerilim (peak inverse voltage, PIV ya da PRV), zener bölgesine sokan gerilime zener gerilimi ($V_Z$) denir (ekrandan, 01:30:00).
  - Zener diyot, ters yönde üzerinde yazan $V_Z$ geçilince iletime geçecek biçimde üretilmiş diyottur; doğru yönde normal diyot gibi davranır.
  - Sıcaklık doğru polarmadaki eşik gerilimini düşürür, ters polarmadaki akımı artırır.
  - DC direnç $R_D = V_D / I_D$; AC (dinamik) direnç iki çalışma noktası arasındaki farklardan $\Delta V_D / \Delta I_D$ ile bulunur.
  - Pratik diyot eşdeğer devresi: ideal diyot, iletime karşı koyan eşik gerilimi kaynağı (Si için 0,7 V) ve küçük bir iç direnç seri bağlıdır.
  - Ters toparlanma süresi ($t_{rr}$): diyot doğru polarmadan ters polarmaya geçirildiğinde iletimi kesmesi için geçen süre; $t_{rr} = t_s + t_t$ (ekrandan, 01:35:00).
  - Diyot testi: multimetrenin diyot kontrol konumu (doğru yönde üzerindeki gerilimi ölçer), ohmmetre (doğru yönde düşük, ters yönde çok yüksek direnç) ve osiloskopla eğri izleyici (curve tracer).
  - LED, doğru polarmada ışık yayan diyottur; ters takılırsa yanmaz. Ortak anotlu ve ortak katotlu çoklu LED düzenleri vardır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Sensör seçimi veri kataloğuyla (datasheet) yapılır
  - Bir sensörün projeye uygun olup olmadığı datasheet'teki range, resolution, error, accuracy, linearity ve sensitivity değerlerine bakılarak anlaşılır. Her parametre her datasheet'te bulunmak zorunda değildir.
- Doğruluk ile kesinlik aynı şey değildir
  - Yüksek kesinlik her ölçümde aynı sonucu vermektir, doğru sonucu verdiğini göstermez. İstenen sensör hem kesin hem doğru olandır.
- Osiloskop yalnız ölçer
  - Osiloskopla devreye gerilim, akım ya da frekans verilmez; ekran ayarlarıyla oynamak girişteki işareti değiştirmez.
- Ölçü aletinin bağlanışı
  - Gerilim paralel, akım seri ölçülür; direnç ölçerken eleman devreden ve kaynaktan ayrılır.
- Diyot tek yönde akım geçirir
  - Diyotla ilgili bilinmesi gereken ilk ve en önemli kural budur; ideal diyot doğru yönde kısa devre, ters yönde açık devredir.
- İdeal diyot ile pratik diyot ayrımı
  - Soruda "ideal diyot" deniyorsa eşik gerilimi, sızıntı akımı ve iç direnç ihmal edilir. Denmiyorsa silisyum için 0,7 V eşik gerilimi hesaba katılır.

## Kısa Tekrar Notları

- Transdüser = fiziksel niceliği başka bir niceliğe çeviren eleman; sensör girdi alır, eyleyici dış dünyaya çıktı verir.
- Range: ölçüm aralığı. Resolution: algılanan en küçük değişim. Error: ölçülen ile gerçek değer farkı. Accuracy: beklenen en büyük hata. Linearity: doğrudan en büyük sapma. Sensitivity: çıkış değişimi / giriş değişimi.
- Doğruluk gerçek değere yakınlık, kesinlik tekrarlanabilirliktir.
- Dirençsel termometre doğrusal ama az duyarlı; termistör küçük ve duyarlı; LM35 ucuz, doğrusal, aralığı sınırlı.
- LDR fotoiletken, fotovoltaik ışıktan enerji üretir, fotodiyot ışığın varlığını algılar.
- Gerilim bölücü: $V_o = V R_s / (R_1 + R_s)$. Anahtar açık: $V_o = V$; kapalı: $V_o = 0$.
- Mekanik anahtarda sıçrama (bouncing) olur.
- Adım motoru konumu korur; DC motor kesildiğinde istenen açıda durmaz.
- Gerilim paralel, akım seri, direnç devre dışında ölçülür.
- n tipi: fazla elektron; p tipi: fazla boşluk. Eklemde tükenme bölgesi ve potansiyel engeli oluşur.
- Doğru polarma engeli daraltır, ters polarma genişletir. Ters akım $-I_s$ çok küçüktür.
- Eşik gerilimleri: Si 0,7 V, Ge 0,3 V, GaAs 1,2 V.
- Zener diyot ters yönde $V_Z$ aşılınca iletir. PIV: zener bölgesine sokmayan en büyük ters gerilim.
- $t_{rr} = t_s + t_t$: diyotun ters polarmaya geçince iletimi kesme süresi.

## Detaylı Açıklamalar

- Bu dersin ilk yarısı, elektronik devreler projesinde kullanılacak sensör ve eyleyicileri tanıtmaya ayrıldı. Elektronik devre projelerinin amacı, teorik olarak görülen devre elemanlarını dış dünyayla birlikte bir amaca hizmet edecek biçimde kullanmaktır. Bu yüzden projede kullanılacak sensörün neyi, nasıl ölçtüğünü (örneğin sıcaklığı dirençle mi, gerilimle mi algıladığını) bilmek gerekir. Sensörün başarımı veri kataloğunda (datasheet) verilir. Aralık (range) ölçülebilecek uç değerleri, çözünürlük algılanabilen en küçük değişimi, hata ölçülen ile gerçek değer arasındaki farkı, doğruluk da beklenen en büyük hatayı gösterir. Gerçek dünya sürekli (continuous) değiştiği için hiçbir sensör gerçek değeri birebir ölçemez; aradaki fark hatadır.
- Doğruluk ve kesinlik farkı üç dağılımla anlatıldı. Ölçümler hem gerçek değerden uzak hem dağınıksa sensör hem kesinliği hem doğruluğu düşük olandır. Ölçümler tek bir noktada kümelenmiş ama bu nokta gerçek değerden uzaksa kesinlik yüksek, doğruluk düşüktür. Ölçümler gerçek değerin etrafında sıkı kümelenmişse sensör hem kesin hem doğrudur. Örneğin havanın sıcaklığını on saniyede bir ölçen bir tasarımda her ölçümün saçma biçimde farklı çıkmaması kesinlikle, gerçek sıcaklığa yakın çıkması doğrulukla ilgilidir.
- Doğrusallık, sensör çıkışı ile gerçek değer arasındaki ilişkinin bir doğru olmasıdır. Hoca örnek olarak 5 atm basıncı 5, 10 atm basıncı 8 okuyan bir sensörü verdi: ilişki doğrusal olmadığı için sensörün ileriye dönük kestirimi de yanlış olur. Doğrusallığın faydası ileriye doğru kestirim yapabilmektir, ama fiziksel bir eleman olduğu için hiçbir sensör yüzde yüz doğrusal değildir.
- Dirençsel sensörler devreye çoğunlukla gerilim bölücüyle bağlanır. Derste $R_1 = 5R$ ve boşta $R_s = R$ olan bir koltuk sensörü örneği çözüldü: $V_o = V \cdot R / 6R = V/6$; $V = 60$ V için $10$ V. Biri oturunca sensör direnci $5R$'ye çıkarsa $V_o = V \cdot 5R / 10R = V/2 = 30$ V olur (ekrandan, 00:35:00). Böylece "biri oturdu" fiziksel bilgisi gerilim artışı olarak elektriksel bilgiye dönüşür. Anahtar aynı konuma konursa açıkken sonsuz direnç gibi davrandığından $V_o = V$, kapalıyken kısa devre olduğundan $V_o = 0$ okunur.
- Eyleyiciler, sensörden okunan veri işlendikten sonra dış dünyaya çıktı üreten elemanlardır. Adım motoru ile DC motor farkı döner kamera örneğiyle anlatıldı: DC motor gerilim verildiği sürece döner ve kesildiğinde hemen durmaz, konum bilgisi kaybolur; adım motorunda her kutup kaydırması bir adımdır, "üç adım" denince üç adım atıp durur.
- Dersin ikinci yarısında yarı iletkenlere ve diyota giriş yapıldı. Katkılama ile n ve p tipi malzeme elde edilir. İki malzeme birleşince n tarafındaki elektronlar p tarafına, p tarafındaki boşluklar n tarafına geçer; ortada yük dengesizliğinin oluşturduğu bir potansiyel engeli, yani tükenme bölgesi meydana gelir. Doğru polarmada dış kaynak taşıyıcıları eklem yönünde iterek bu bölgeyi daraltır; engel kalkınca akım devrenin diğer elemanlarıyla belirlenen değerde akar. Elektronlar eksiden artıya hareket ettiğinden akım yönü elektron hareketinin tersidir. Ters polarmada bölge genişler ve yalnız çok küçük ters doyma akımı ($-I_s$) akar; bu akım miliamperden de küçüktür ve hesaplarda sıfır alınır.
- Pratik diyot, malzemeden kaynaklanan tükenme bölgesi kapanana kadar iletime geçmez. Bu yüzden karakteristik eğride akım silisyumda yaklaşık 0,7 V'tan, germanyumda 0,3 V'tan sonra hızla yükselir. Eşdeğer devrede bu etki, iletime karşı koyacak yönde bağlı bir gerilim kaynağıyla ve küçük bir iç dirençle modellenir. Zener diyot ise ters yönde üzerinde yazılı gerilim aşılınca da iletime geçer. Hocanın örneğinde 1,8 V'luk zenere ters yönde 1,8 V uygulanınca ters akım geçer, 1,1 V uygulanınca geçmez; doğru yönde 1,1 V ise 0,7 V'u aştığı için diyot iletir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
