# Ders 2 Genişletilmiş Notu: Sensörler ve Eyleyiciler; Yarı İletkenler ve Diyota Giriş

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Transdüser, sensör ve eyleyici kavramları
- 2. Sensör başarımını tanımlayan parametreler
- 3. Sensörlerin fiziksel yapıları ve örnek sensörler
- 4. Sensörlerin devreye bağlanması
- 5. Eyleyiciler
- 6. Laboratuvar ölçü aletleri
- 7. Diyot ve ideal diyot
- 8. Yarı iletken malzemeler ve pn eklemi
- 9. Doğru ve ters polarma
- 10. Pratik diyot, zener diyot ve diyot parametreleri
- Örnek Sorular
- Dersin Toparlaması

## 1. Transdüser, sensör ve eyleyici kavramları

Dersin ilk bölümü, elektronik devreler projesinde (laboratuvarda değil, dönem projesinde) kullanılması beklenen sensör ve eyleyicilere ayrılır. Hoca projelerin amacını şöyle özetler: teorik olarak görülen devre elemanlarını dış dünyayla birlikte, bir amaca hizmet edecek biçimde kullanmak. Bu yüzden önce sensör ve eyleyicilerin yapısı, sonra sensör başarımını tanımlayan parametreler, ardından örnek sensörler, eyleyiciler ve laboratuvar ölçü aletleri işlenir. Slayttaki ders planı da bu beş başlıktan oluşur: giriş, sensör başarımının tanımlanması, sensörler, eyleyiciler, laboratuvar ölçü aletleri (ekrandan, 00:10:00).

Sensörler ve eyleyiciler birlikte **transdüser** (transducer) başlığı altında toplanır. Transdüser, bir fiziksel niceliği farklı bir niceliğe çeviren çeviricidir (converter). Örneğin tenimizle hissettiğimiz sıcaklığı bir bilgisayarda ya da elektronik devrede göstermek için sıcaklık bir sensörle elektrik gerilimine çevrilir; sıcaklığı bir gerilim genliğiyle göstermek bir transdüser, daha özelde bir sensör işidir. Hoca, dijital olmayan sıvılı termometrenin de aynı mantıkla çalıştığını söyler: sıcaklığı dijitalleştirmez ama sıcaklık niceliğini genleşmeye çevirip bir ölçüm verir. Mikrofon da ses dalgalarını elektriksel işarete çeviren bir transdüserdir.

> **Ders sonrası not:** Hoca mikrofon için "ses dalgalarını dijitalize ederek" dedi. Mikrofonun kendisi ses basıncını analog bir elektriksel işarete çevirir; dijitalleştirme ayrı bir analog-dijital dönüştürücüyle yapılır.

Transdüser ana başlığının iki alt başlığı vardır: girdi alan sensörler ve dış dünyaya çıktı veren eyleyiciler (actuator). Eyleyici, sensörün tam tersi yönde çalışan bir devre elemanıdır.

## 2. Sensör başarımını tanımlayan parametreler

Hangi sensörün kullanılacağına, sensörün veri kataloğuna (datasheet) bakılarak karar verilir. Başarım parametreleri tamamen çözülecek probleme göre önem kazanır. Slayttaki ana başlıklar şunlardır (ekrandan, 00:15:00):

- **Range (aralık):** ölçülebilecek en büyük ve en küçük değerler.
- **Resolution / discrimination (çözünürlük):** ölçülen değerde algılanabilen en küçük değişim.
- **Error (hata):** ölçülen ile gerçek değer arasındaki fark; rastgele (random) ve sistematik (systematic) hatalar.
- **Accuracy, inaccuracy, uncertainty:** doğruluk, beklenen en büyük hatanın ölçüsüdür.

### 2.1 Aralık ve çözünürlük

Aralık, sensörün ölçebileceği en büyük ve en küçük değerlerdir. Örneğin çok yüksek sıcaklıklarda çalışan ve buna göre karar veren bir devre tasarlanacaksa, aralığı bu sıcaklıklara yetmeyen bir sensör kullanmak mantıksızdır.

Çözünürlük, fiziksel olarak algılanabilecek en küçük değişimin sensör tarafından ne kadar hissedildiğini gösterir. Çok hassas ölçüm gereken bir problemde, çözünürlüğü düşük yani ölçüm adımları çok geniş bir sensör kullanmak doğru değildir.

### 2.2 Hata ve doğruluk

Her sensörün ölçtüğü bir değer, bir de gerçekte olması beklenen değer vardır. Hoca bunu analog ve dijital işaretler konusuna bağlar: gündelik dünya süreklidir (continuous waveform), şu anki sıcaklık virgülden sonra sonsuza giden bir sayı olabilir. Sensörler bu kadar hassas olmadığından gerçek değer ile ölçülen arasında her zaman bir hata payı kalır. Bu hata payı, uygulamaya göre sensör seçiminde ana etmenlerden biridir. Doğruluk (accuracy) parametresi de beklenen en büyük hatanın ne olacağını bildirir.

### 2.3 Doğruluk ve kesinlik

Accuracy ve precision terimleri yalnız elektronikte değil, ileride makine öğrenmesi gibi derslerde de karşımıza çıkar. Türkçede accuracy **doğruluk**, precision **kesinlik** diye çevrilir. Birbirine çok yakın gibi görünseler de aralarında büyük fark vardır. Hoca bunu, alttaki gerçek ölçüm değerinin işaretlendiği üç dağılım çizimiyle anlatır:

- **A (soldaki):** ölçümler gerçek değerden uzak ve dağınık. Düşük kesinlik, düşük doğruluk. Her seferinde farklı ve yanlış ölçülmüştür; en istenmeyen sensör budur.
- **B (ortadaki):** ölçümler tek bir noktada kümelenmiş ama bu nokta gerçek değerden uzak. Her seferinde aynı hatayla ölçüldüğü için kesinlik yüksektir; olması gereken değerden uzak olduğu için doğruluk düşüktür.
- **C (sağdaki):** ölçümler gerçek değerin etrafında kümelenmiş. Hem kesin hem doğru; en istenen sensör tipidir.

Her sensörde bir hata olacaktır ama hata ne kadar küçükse doğruluk o kadar yüksektir. Bir ölçüm bir kez yapılıp bırakılmaz: örneğin havanın sıcaklığını on saniyede bir ölçen bir tasarımda her ölçümün absürt farklı noktalara gitmemesi kesinliği belirler. İstenen, her seferinde benzer sonuçlar vermesi ve bu sonuçların gerçeğe çok yakın olmasıdır.

Hocanın günlük hayattan benzetmesi ok atışıdır: oku her seferinde aynı yere atmak kesinliği gösterir, ama doğru atış yapıldığını göstermez. Oku her seferinde 12'den (tam hedeften) vuran biri hem doğru hem kesin atış yapmıştır.

### 2.4 Doğrusallık ve duyarlılık

Slaytta doğrusallık (linearity), "doğru çizgi" yanıtından en büyük sapma olarak tanımlanır; grafikte yatay eksen basınç, dikey eksen sensör çıkışıdır ve gerçek eğri (actual) en iyi uyan doğrudan (best fit line) giderek ayrılır (ekrandan, 00:20:00). Gündelik hayattaki büyüklükler (örneğin zamana göre sıcaklık) doğrusal değildir; ama sensör çıkışı ile gerçek değer arasındaki ilişkinin doğrusal olması beklenir. Hocanın örneğinde 5 atm basıncı 5, 10 atm basıncı 8 okuyan bir sensör doğrusal değildir; bu yüzden ileriye dönük kestirimi de yanlış olur ve bu sapma kestirilemez. Doğrusallığın faydası ileriye doğru kestirim yapabilmektir. Fiziksel bir eleman olduğu için hiçbir sensör yüzde yüz doğrusal değildir.

Duyarlılık (sensitivity), ölçülen nicelikteki belirli bir değişimin çıkışta oluşturduğu değişimin ölçüsüdür (ekrandan, 00:20:00). Hoca bunun çözünürlükle yakından ilişkili olduğunu söyleyip ayrıntıya girmez.

## 3. Sensörlerin fiziksel yapıları ve örnek sensörler

Sensörler yapı olarak devre teorisinde ve bu derste görülen elemanlardan oluşur:

- Dirençsel (resistive) yapılar.
- Endüktif (bobin) yapılar.
- Kapasitif (kondansatör) yapılar.
- Piezoelektrik yapılar: kuvvet ya da basınçla gerilim değeri değişen elemanlar.
- Fotorezistif yapılar: ışıkla direnci değişen elemanlar.
- Elastik yapılar: gerilme ve uzamadan doğan değişimle bazıları gerilim, bazıları direnç değiştirir.
- Termal yapılar: sıcaklık algılayan sensörler.

> **Ders sonrası not:** Hoca piezoelektrik elemanların "temelde diyot tabanlı" olacağını söyledi. Piezoelektrik etki, kuvars ya da piezoseramik gibi kristallerin mekanik gerilme altında yük üretmesidir; diyot (pn eklemi) yapısına dayanmaz.

Hoca bu sensörlere yüzeysel bakılacağını, amacın projede kullanılacak sensörün neyi nasıl ölçtüğünü (örneğin sıcaklığı dirençle mi, gerilimle mi ölçtüğünü) analiz edebilmek olduğunu söyler.

### 3.1 Sıcaklık sensörleri

**Dirençsel termometre:** Uzun bir kablonun içine tel sarılmıştır; tel ısınınca direnci değişir ve farklı bir gerilim elde edilir. Bir başka türde, termometrenin içinde zikzak iletken yollar vardır; sıcaklıkla bu yolların direnci değişir. Dirençsel termometreler doğrusaldır ama duyarlılıkları düşüktür, çünkü sıcaklığın direnci değiştirme etkisi küçük sıcaklık farklarında çok azdır. Bu yüzden daha çok fabrikalarda büyük sıcaklık değişimlerini algılamak için kullanılır.

**Termistör:** Daha küçük sıcaklık sensörleridir. Bunlar da dirençsel etkiye sahiptir ama daha duyarlı, daha küçük ve kullanışlıdır; küçük entegre devrelerde kullanılır.

**pn eklem sıcaklık sensörü:** Projelerde en çok kullanılacak sıcaklık sensörü yarı iletken tabanlıdır; en bilineni LM35'tir. Slayta göre bu sensör diyot özelliklerine sahip bir yarı iletken elemandır; ucuz, doğrusal ve kullanımı kolaydır; yarı iletken malzemenin doğası gereği sıcaklık aralığı sınırlıdır (yaklaşık $-50$ °C ile $150$ °C) (ekrandan, 00:25:00). Hoca, kâğıt üzerinde 150 dereceye kadar denmesine rağmen pratikte bu sıcaklığa dayanmadığını, kılıfı korunmazsa yandığını, küçük bir aşırı gerilim ya da akımın bile entegreyi yakabileceğini anlatır. Bu yüzden bir fabrikada sıcaklık ölçümü için kullanılamaz.

### 3.2 Işık sensörleri

**Fotovoltaik:** Güneş enerjisini alıp elektriğe çeviren sensörlerdir; güneş hücresi (solar cell) diye de anılır. Hoca, eskiden çantalara asılan ve yürürken telefonu şarj eden küçük güneş panellerini örnek verir. Üretilen gerilim ve akım çok düşüktür.

**Fotodiyot:** Fotovoltaiğin daha küçük kullanımıdır; yalnız üzerinde ışık olup olmadığını anlamaya yetecek kadar akım üretir. Slayttaki resimde "fotodiyot" yazsa da gösterilen eleman aslında daha büyük bir fotovoltaik elemandır.

**Fotoiletken (photoconductive) sensör:** Işıkla elektrik üretmez, iki bacak arasındaki iletkenliği değiştirir. LDR bunlardan biridir. Gündüz ışıkları söndüren, gece yakan bir devre bu sensörle yapılabilir (ışık arttıkça lambayı söndüren ters mantıkla).

### 3.3 Gerinim ölçer ve anahtarlar

**Gerinim ölçer (strain gauge):** Elastik sensörlere örnektir. Araçlarda emniyet kemeri takılmadığında uyarı sesi veren sistemde koltuğun altında böyle bir sensör vardır. Bu sensör ağırlık ölçmez, genleşmeyi ölçer: genleşince ya da daralınca direnci değişir ve farklı bir gerilim okunur.

**Anahtarlar (switch):** Mekanik bir açma-kapamayı algılar. Hareket eden bir parça devreyi açık ya da kapalı duruma getirir; böylece sensör 1 ya da 0 biçiminde bir bilgi girişi verir.

**Opto-anahtarlar:** Bir ışık kaynağı ve bir ışık sensörü tek bir gövdede bulunur; iki yaygın türü yansıtmalı (reflective) ve yarıklı (slotted) türlerdir (ekrandan, 00:30:00). Yansıtmalı türde kaynaktan çıkan ışık karşıdaki yüzeyden yansıyıp sensöre döner; cisim yaklaştıkça farklı bir gerilim üretilir. Yarıklı türde kaynak ve sensör karşılıklıdır; araya bir kâğıt ya da cisim girince ışık kesilir ve çıkış değişir. Odaya giren insanları sayan devreler ve güvenlik alarmları bu sensörle yapılabilir.

> **Ders sonrası not:** Hoca yansıtmalı opto-anahtarı, geri giderken bip sesi veren kamerasız park sensörlerine örnek verdi. Araç park sensörleri büyük olasılıkla çoğunlukla ultrasonik sensördür; yansıtmalı opto-anahtar ise kısa mesafede yansıma algılayan bir elemandır.

Hoca yer değiştirme sensörlerinin (bir bakıma ters kullanılan motorlar) ayrıntısına girmez.

### 3.4 Ses sensörleri

Mikrofon ve hoparlör bu gruptandır; hoparlör bir eyleyici, mikrofon ise sesi algılayan sensördür. Mikrofon, kulaktaki kemikçiklerin titreşimiyle duymaya benzer biçimde, içindeki bir parçanın titreşimini algılar.

## 4. Sensörlerin devreye bağlanması

Dirençsel sensörler (dirençsel termometre, gerinim ölçer gibi, ölçülen nicelikle direnci değişen sensörler) devrede genellikle **gerilim bölücü** olarak kullanılır. Hoca LM35'in bu gruba girmeyebileceğini, çünkü onun akım ve gerilimle çalıştığını belirtir.

Slayttaki devre (ekrandan, 00:35:00):

```text
V ──┬── R1 (sabit direnç) ──┬── Vo (çıkış)
                            │
                        Rs (sensör, değişken direnç)
                            │
0 V ────────────────────────┘
```

Slayttaki açıklamaya göre direnci ölçülen nicelikle değişen bir eleman, gerilim bölücüyle bir gerilim işaretine çevrilebilir; ancak bu düzenin çıkışı direnç değişimiyle doğrusal ilişkili değildir.

Gerilim bölücüde ölçmek istenen direnç üzerindeki gerilim, ana koldaki gerilimin direnç oranıyla bölünmesiyle bulunur:

$$V_o = V \cdot \frac{R_s}{R_1 + R_s}$$

Hoca formülü tahtaya $V \cdot R_2 / (R_1 + R_2)$ olarak yazar (burada $R_2$ alttaki elemandır).

### 4.1 Koltuk sensörü örneği

Bu örnek Örnek Sorular bölümünde adım adım çözülmüştür. Özetle: sensör boştayken $R$, üstteki direnç $5R$ ve $V = 60$ V ise $V_o = 10$ V; biri oturup sensör direnci $5R$'ye çıkınca $V_o = 30$ V olur. "Biri oturdu" fiziksel bilgisi bir gerilim artışı olarak elektriksel bilgiye dönüşür. Örneğin 10 V'un altında uyarı vermeyen bir kontrol mekanizması kurulabilir.

### 4.2 Anahtarın gerilim bölücüde kullanılması

Anahtar da sensör konumuna konabilir. Açık anahtar sonsuz direnç demektir, bu yüzden $V_o = V$ okunur; kapalı anahtar kısa devredir ve üzerinde gerilim oluşmaz, $V_o = 0$ okunur (ayrıntılı çözüm Örnek Sorular bölümünde).

Mekanik anahtarların bir sorunu vardır: kapanma anında **sıçrama** (bouncing) oluşur. Butona duyarlı, durum değiştiren bir projede butona bir kez basmak birkaç durumu birden atlatabilir. Anahtar, manyetik değilse bir anda temiz kapanmaz.

### 4.3 Kapasitif ve endüktif sensörler

Kondansatör ve bobin kullanan sensörler de vardır, ama genellikle AC devrelerde çalışırlar. Devre teorisinden hatırlandığı gibi kondansatör ve bobinin davranışı frekansa bağlıdır; hoca bunu "frekans ne kadar yüksekse o kadar az depolama" diye ifade eder.

> **Ek bilgi (derste anlatılmadı):** Kondansatörün empedansı $Z_C = 1/(j\omega C)$, bobininki $Z_L = j\omega L$ biçimindedir. Bu yüzden kapasitif ve endüktif sensörlerin değişimi genellikle bir AC uyarma işaretiyle, empedans değişimi olarak ölçülür.

## 5. Eyleyiciler

Slayta göre bir elektrik ya da elektronik sistemin işe yaraması için dış ortamını etkileyebilmesi gerekir; bu bir ya da daha fazla eyleyiciyle yapılır. Eyleyiciler de sensörler gibi bir fiziksel niceliği başka bir niceliğe çeviren transdüserlerdir; burada ilgilenilen eyleyiciler sistemden elektriksel işaret alıp bir dış fiziksel niceliği değiştirenlerdir (ekrandan, 00:40:00). Basitçe motor, fan, ısıtıcı gibi, sensörden okunan veri işlendikten sonra dış dünyaya çıktı üreten elemanlardır.

### 5.1 Isı ve ışık eyleyicileri

Isıtıcı olarak direnç ısıtıcılar kullanılır. Işık da bir eyleyicidir; en bilineni LED'dir. LED'ler diyot yapısındadır ve farklı renklerde ışık üretir; dışarıdan girdi almaz, dışarıya ışık verir. Sıvı kristal ekranlar da bu gruptandır. Fiber optik iletişimde ışık cam ya da optik polimer borular içinde iletilir; normal kablolara göre daha az kayıplıdır ve ışık kaynağı olarak lazer diyot kullanılır.

### 5.2 Solenoid ve analog göstergeler

Solenoidin içinde bir manyetik yapı vardır. Gerilim verildiğinde oluşan manyetik alan solenoid başını içeri çeker ve orada tutar. Sensörden okunan veriye göre gerilim kesildiğinde baş dışarı fırlar. Analog ölçü aletlerinin ibreli göstergeleri de manyetik alana göre hareket eden birer eyleyicidir.

### 5.3 Motorlar

AC motorlar yüksek güç için, DC motorlar ise oyuncak gibi düşük güç tüketen uygulamalar için kullanılır.

**Adım (step) motoru:** Konum kontrolü sağlar. Kutuplara artı ve eksi verildiğinde motor bir yönde durur; kutuplama sağa doğru kaydırıldıkça motor adım adım döner, bu döngü sürdükçe "tık tık" adım atar. Hoca farkı döner kamera örneğiyle anlatır: DC motorda 5 V verildikçe motor döner, kesilince durur; ama tam istenen açıda kesilse bile hemen durmaz, görüntü geç gelirse daha ileride durur. Yani DC motorda konum bilgisi kaybolur. Adım motorunda "üç adım" denirse motor üç adım atıp durur. Bu yüzden robotikte çok kullanılır. Hoca slayta bakarak 200 adıma kadar çıkan adım motorları olduğunu söyler. <!-- BELİRSİZ: "200 adım" ifadesinin tur başına adım sayısı mı olduğu altyazıdan net değil; ilgili slaytın karesi yok -->

### 5.4 Ses eyleyicileri

Slayta göre hoparlörler genellikle kalıcı bir mıknatıs ve bir diyaframa bağlı hareketli bir bobin kullanır; giriş işareti bobinde akım oluşturur ve bobin mıknatısa göre hareket eder. Yüksek frekanslarda hoparlörlerin yerini çoğunlukla piezoelektrik eyleyiciler alır; bunlar dar bir frekans aralığında çalışır (ekrandan, 00:45:00). Hoca ultrasonik sensörlerin hem ses çıkaran hem de ses algılayan türleri olduğunu, ucuz oldukları için robotikte çok kullanıldıklarını söyler: ses işareti gönderilir, karşıdan yansıyan sese göre mesafe anlaşılır.

## 6. Laboratuvar ölçü aletleri

### 6.1 Osiloskop

Laboratuvarda kullanılacak osiloskoplar analog ya da dijital olabilir.

> **Hocanın vurgusu:** Osiloskop yalnız bir ölçü aletidir. Devreye gerilim, akım ya da frekans vermez. Bunu hiçbir zaman unutmayın.

Hoca bunu tahtaya çizdiği bir dalga biçimiyle anlatır: osiloskopun ayarlarıyla oynanınca ekrandaki dalga farklı görünür, ama girişteki gerilim, akım ya da frekans değişmemiştir; değişen yalnız ölçü aletinin ekran çözünürlüğüdür. Bu yüzden "girişteki gerilimi 2 V'tan 5 V'a çıkarın" denince osiloskopun ayarlarıyla oynanmaz. Osiloskopun üzerindeki test ucu tepeden tepeye 5 V'luk bir kare dalga üretir, ama bu yalnız prob testi içindir; devrenin gücü buradan alınmaz.

### 6.2 Dijital multimetre

Dijital multimetreler (avometre) gerilim, akım ve direnç ölçer. Slayta göre ölçüm, ölçülecek nicelikle orantılı bir gerilim üreten uygun devrelerle yapılır. Basit cihazlarda AC işaretler analog multimetrelerdeki gibi doğrultulup ortalaması alınır ve bu ortalama 1,11 ile çarpılarak sinüs dalganın etkin (r.m.s.) değeri doğrudan gösterilir. Daha gelişmiş cihazlar, giriş dalga biçiminin r.m.s. değeriyle orantılı gerilimi doğru üreten bir gerçek r.m.s. (true r.m.s.) dönüştürücü kullanır (ekrandan, 00:50:00).

> **Ek bilgi (derste anlatılmadı):** Sinüs dalgada etkin değerin tam dalga doğrultulmuş ortalamaya oranı $\dfrac{V_m/\sqrt{2}}{2V_m/\pi} = \dfrac{\pi}{2\sqrt{2}} \approx 1{,}11$'dir (biçim çarpanı). Bu yüzden 1,11 çarpanı yalnız sinüs dalgada doğru sonuç verir; kare ya da üçgen dalgada gerçek r.m.s. ölçen cihaz gerekir.

### 6.3 Ölçü aletinin bağlanışı

> **Hocanın vurgusu:** Gerilim, ölçülecek noktaya paralel bağlanarak ölçülür. Akım ölçülecekse multimetre akım konumuna getirilir, ölçülecek kol devreden ayrılır ve alet araya seri bağlanır. Bunu hiçbir zaman unutmayın.

Direnç ölçülürken eleman ya da devre kesinlikle kaynağa bağlı olmamalıdır. Hocanın örneğinde bir gerilim kaynağına bağlı, birbirine seri ve paralel bağlanmış üç direnç vardır. Kaynak bağlıyken probları iki uca tutmak eşdeğer direnci ölçmez. Eşdeğer direnci ölçmek için kaynak çıkarılır; ölçülen değer, iki paralel direncin eşdeğerinin üçüncüye seri eklenmesiyle bulunan değerdir. Hoca bunların laboratuvarda işe yarayacak küçük ama önemli ayrıntılar olduğunu söyler.

Sensör bölümünün sonunda hoca, bir sensörün (örneğin LM35) datasheet'inde range, resolution, error, accuracy gibi değerlerin nasıl okunacağını örnekler: çözünürlük 0,01 °C, hata payı ±%5, doğruluk ±%10 gibi. Bu sayılar gerçek bir datasheet'ten alınmamış, yalnız biçimi göstermek için söylenmiş örneklerdir. Her parametre her datasheet'te bulunmak zorunda değildir.

## 7. Diyot ve ideal diyot

Aradan sonra ilk yarı iletken devre elemanı olan diyota geçilir.

> **Hocanın vurgusu:** Diyot yalnız ve yalnız tek yönde akım geçiren bir devre elemanıdır. Diyotla ilgili bilinmesi gereken en önemli kural budur.

Diyotun iki ucu (terminali, bacağı) vardır ve bu iki uç arasında iletim olup olmaması söz konusudur. Diyot doğru bağlanırsa iletime geçer; ters bağlanırsa açık devre (open circuit) gibi davranır ve akım sıfır olur. İdeal diyot doğru bağlandığında kendisi akımı sınırlamaz; akım, devredeki diğer elemanların (dirençlerin) belirlediği değerde akar. Hoca bunu "ideal olarak sonsuz akım geçirir, üst limiti yoktur" diye ifade eder.

İdeal diyotun akım-gerilim grafiğinde 0 V'un üstündeki her gerilimde akım geçer; negatif gerilimlerde (kesim bölgesi) akım sıfırdır. Buna bağlı iki terim vardır:

- **İleri yön direnci (forward resistance):** diyot doğru bağlandığında idealde sıfırdır.
- **Ters yön direnci (reverse resistance):** diyot ters bağlandığında idealde sonsuzdur, bu yüzden akım sıfırdır.

Pratikte bu değerler tam olarak sıfır ve sonsuz değildir.

## 8. Yarı iletken malzemeler ve pn eklemi

### 8.1 Katkılama

Elektronikte üç yarı iletken malzeme kullanılır: silisyum, germanyum ve galyum arsenit. Slayta göre silisyum ve germanyumun elektriksel özellikleri, katkılama (doping) denen bir işlemle malzeme eklenerek iyileştirilir. Yalnız iki tür katkılı yarı iletken vardır: n tipi ve p tipi. n tipi malzemede iletim bandında fazla elektron, p tipi malzemede valans bandında fazla boşluk (hole) bulunur (ekrandan, 01:10:00). Bu iki tür malzeme, birleştirilerek tek yönde akım geçiren yapıyı oluşturmak için üretilir.

> **Ders sonrası not:** Hoca p tipi malzemede "protonların (holes) fazla olduğunu" söyledi. Boşluk (hole) proton değildir; kristal örgüde bir elektronun eksik olduğu, artı yük gibi davranan yerdir. Protonlar çekirdekte sabittir ve iletime katılmaz.

### 8.2 pn ekleminin oluşması

p tipi ve n tipi iki malzeme yan yana getirildiğinde aralarında yük taşıyıcı geçişine izin verilir ve bir **pn eklemi** (junction) oluşur. n tarafındaki elektronlar p tarafına, p tarafındaki boşluklar n tarafına geçer. Bir süre sonra ortada bir **tükenme bölgesi** (depletion region ya da depletion layer; başka bir adı space charge layer, uzay yükü bölgesi) oluşur.

Slayta göre artı yükün bir yönde, eksi yükün öbür yönde yayılması bir yük dengesizliği yaratır ve bu, eklem boyunca bir **potansiyel engeli** (potential barrier) oluşturur. Slayttaki çizimde tükenme bölgesinin p tarafında eksi, n tarafında artı yük bulunur; potansiyel, uzaklık boyunca sıfırdan $V_b$ değerine yükselir (ekrandan, 01:25:00). Hoca bu bölgeyi, iki tarafın birbirini dengelediği bir denge bölgesi olarak anlatır ve tükenme bölgesi genişledikçe potansiyel farkın da arttığını söyler.

### 8.3 Eklemdeki iki akım

Potansiyel engelinde iki küçük akım oluşur (ekrandan, 01:15:00):

- **Difüzyon akımı:** Engel, çoğunluk taşıyıcılarının akışına karşı koyar; yalnız yeterli enerjiye sahip az sayıda taşıyıcı engeli aşar. Bu, küçük bir difüzyon akımı oluşturur.
- **Sürüklenme (drift) akımı:** Engel, azınlık taşıyıcılarının akışını kolaylaştırır; engele yaklaşan azınlık taşıyıcıları karşı tarafa süpürülür. Bu, küçük bir sürüklenme akımı oluşturur.
- Yalıtılmış bir eklemde bu iki akım birbirini dengeler ve net akım sıfırdır.

Hoca bu akımların çok küçük olduğunu, ideal diyot hesaplarında dikkate alınmayacağını, yalnız kavram olarak bilinmesi gerektiğini vurgular.

## 9. Doğru ve ters polarma

Buraya kadar diyot "havada", yani uçlarına hiçbir gerilim bağlanmadan incelendi: p tipi ve n tipi malzeme birleştirilmiş, ortada bir tükenme bölgesi ve ona bağlı $V_b$ potansiyel farkı oluşmuş, yapı dengededir. Diyot devrede iki biçimde kullanılır: doğru polarma ve ters polarma. Böylece üç çalışma durumu vardır: polarmasız (havada), doğru polarma ve ters polarma. Slaytta bu üç durum, eklem içindeki akım okları ve uzaklığa göre potansiyel grafikleriyle gösterilir (ekrandan, 01:20:00):

- **(a) Yalıtılmış eklem:** iki küçük akım dengededir, engel yüksekliği $V_b$'dir.
- **(b) Doğru polarma:** p tarafına artı, n tarafına eksi gerilim $V$ uygulanır; engel yüksekliği $V$ kadar azalır.
- **(c) Ters polarma:** p tarafına eksi, n tarafına artı gerilim uygulanır; engel yüksekliği $V$ kadar artar.

### 9.1 Doğru polarma

Doğru polarmada (forward bias) kaynağın artı ucu p tarafına, eksi ucu n tarafına bağlanır. Kaynak, p tarafındaki artıları ve n tarafındaki eksileri eklem yönünde iter; tükenme bölgesi küçülür, potansiyel fark ve engelin boyutu azalır. Bir noktadan sonra tükenme bölgesi ortadan kalkar ve arada engel kalmaz. Bu durumda elektronlar artı uca doğru serbestçe hareket eder. Devre teorisinden hatırlandığı gibi akım, elektron hareketinin ters yönündedir. Oluşan akım, difüzyon akımının çok daha büyük bir sürümüdür ve devrenin normal akımıdır. Difüzyon akımı artar, ama drift akımı değişmez; ters yönde küçük bir akım hâlâ vardır.

### 9.2 Ters polarma

Ters polarmada (reverse bias) kaynağın eksi ucu p tarafına (anot), artı ucu n tarafına (katot) bağlanır. n tarafındaki elektronlar kaynağın artı ucuna doğru çekilir ve tükenme bölgesi genişler. Potansiyel fark ve engel büyür, akım geçmez. Geçen tek akım küçük drift akımıdır.

Diyot sembolünde okun ucunun olduğu taraf **katot**, öbür taraf **anot**tur. Anot p tipi, katot n tipi yarı iletkenin bulunduğu taraftır.

Ters polarmada akan bu küçük akım **ters doyma akımı** (reverse saturation current) $I_s$'dir. Akım kaynağın yönüne ters aktığı için karakteristikte $-I_s$ olarak gösterilir. Seri bağlanmış bir ampermetre bu akımı eksi işaretli görür, ama değeri miliamperden de küçüktür. Pratikte bu akım vardır, ama soru çözümlerinde sıfır alınır. Hoca bu akım için bir hesap formülü olduğunu, ama üzerinde durmayacağını söyler.

> **Ek bilgi (derste anlatılmadı):** Derste adı geçen ama yazılmayan bu formül büyük olasılıkla Shockley diyot denklemidir: $I_D = I_s\left(e^{V_D/(n V_T)} - 1\right)$. Burada $V_T \approx 26$ mV ısıl gerilimdir; $V_D$ büyük negatif olduğunda $I_D \approx -I_s$ olur.

Doğru polarmada ise akımın neredeyse tamamı çoğunluk taşıyıcı akımıdır; azınlık taşıyıcılarının akımı bunun yanında çok küçük kalır. Ampermetrede görülen $I_D$, kaynağın ürettiği akıma neredeyse eşittir.

Kısacası doğru polarmada aradaki engel küçültülür, ters polarmada tükenme bölgesi genişletilir.

## 10. Pratik diyot, zener diyot ve diyot parametreleri

### 10.1 Eşik gerilimi

İdeal diyotta pozitif gerilimin her değerinde akım geçmesi beklenir. Pratik diyotta ise akım hemen yükselmez. Bunun nedeni (bkz. Örnek Sorular) malzemeden kaynaklanan tükenme bölgesinin kapanması için belirli bir gerilim gerekmesidir. Silisyum diyotta bu gerilim yaklaşık 0,7 V'tur; diyot 0,1 V gibi küçük gerilimlerde iletime geçmez. Değer malzemeye göre değişir:

- Silisyum: 0,7 V
- Germanyum: 0,3 V
- Galyum arsenit: 1,2 V

Diyotun karakteristik grafiği, diyot üzerindeki gerilime karşı diyottan geçen akımı gösterir. Gerilim negatifse diyot ters polarmadadır ve yalnız sızıntı akımı akar; gerilim pozitifse ve malzemenin eşik değerini aşmışsa akım hızla yükselir.

### 10.2 Kırılma ve zener bölgesi

Ters polarmada çok yüksek gerilimlere çıkılırsa diyot bir süre sonra bozulur; buna kırılma (breakdown) gerilimi denir ve diyot bu bölgede akımı çok büyük ölçüde geçirir. Slayta göre zener bölgesi diyotun ters polarma bölgesindedir: ters gerilim bir noktada o kadar büyür ki diyot kırılır ve ters akım çok hızlı artar (ekrandan, 01:30:00).

- Diyotu zener bölgesine sokmayan en büyük ters gerilime **tepe ters gerilim** (peak inverse voltage, PIV ya da peak reverse voltage, PRV) denir.
- Diyotu zener bölgesine sokan gerilime **zener gerilimi** ($V_Z$) denir.

Bu davranıştan yararlanılarak **zener diyot** üretilmiştir: doğru polarmada malzemesine göre normal diyot gibi iletir; ters polarmada üzerinde yazılı gerilim aşılınca ters yönde de iletime geçer. Zener diyot, diyotun bir alt türüdür.

### 10.3 Sıcaklığın etkisi

Hocaya göre sıcaklık, doğru polarmada 0,7 V ya da 0,3 V gibi eşik gerilimini azaltır, ters polarmada ise ters yöndeki etkiyi artırır. <!-- BELİRSİZ: hoca ters polarma için "biyazı arttırıyor" dedi; neyin arttığı altyazıdan net değil, ilgili slaytın karesi yok -->

> **Ders sonrası not:** Ters polarmada sıcaklıkla artan büyüklük büyük olasılıkla ters doyma akımı $I_s$'dir; silisyum diyotlarda bu akım sıcaklık her yaklaşık 10 °C arttığında kabaca iki katına çıkar.

### 10.4 DC ve AC direnç

Doğru akımda diyotun direnç etkisi, diyot üzerindeki gerilimin diyottan geçen akıma bölünmesiyle Ohm yasası çerçevesinde bulunur:

$$R_D = \frac{V_D}{I_D}$$

Alternatif akımda ise değişim aralığına bakılır: bir çalışma noktasının gerilim ve akımı ile başka bir noktanınki arasındaki farklardan AC (dinamik) direnç bulunur:

$$r_d = \frac{\Delta V_D}{\Delta I_D}$$

Hoca bu kısmın çok önemli olmadığını, AC direncin DC dirençten çok farklı çıkmadığını söyler.

### 10.5 Sembol ve eşdeğer devre

Diyot fiziksel olarak, gövdesinde siyah (bazen gri) bir çizgi bulunan bir eleman olarak da gösterilir; çizginin olduğu uç katot, öbür uç anottur. Malzeme listesinden alınan diyotlarda eksi uç bu çizginin olduğu taraftır.

Devre tasarımında pratik diyot bir eşdeğer devreyle modellenir. Bu modelde ideal diyota seri olarak, iletime karşı koyacak yönde bağlı bir gerilim kaynağı (silisyum için 0,7 V, germanyum için 0,3 V, galyum arsenit için 1,2 V) ve küçük bir iç direnç bulunur. Gerilim kaynağı tükenme bölgesinin etkisini modeller. İç direnç çoğunlukla ihmal edilir. <!-- BELİRSİZ: hoca iç direncin değerini söyledi ama altyazıda "10-10'luk" diye bozuk geçiyor; değer net değil -->

```text
Anot ──[ ideal diyot ]──[ - 0,7 V + ]──[ r (küçük iç direnç) ]── Katot
       (kaynak, iletime karşı koyacak yönde)
```

Soruda "ideal diyot" denmişse bu etkilerin hepsi ihmal edilir; ideal diyotun grafiği negatif gerilimlerde sıfır, pozitif gerilimlerde dikey bir doğrudur. "İdeal" denmiyorsa sızıntı akımı ve eşik gerilimi olan, belli bir gerilimden sonra yükselen gerçek eğri dikkate alınır.

### 10.6 Ters toparlanma süresi

Diyot uzun süre doğru polarmada akım geçirirken akımın yönü birden değiştirilirse (ters polarmaya geçilirse) akım istenen biçimde hemen sıfıra düşmez; diyot doğal yapısı nedeniyle bir süre ters yönde akım geçirir, sonra yavaşça sıfırlanır. Slayta göre **ters toparlanma süresi** (reverse recovery time, $t_{rr}$), diyotun doğru polarmadan ters polarmaya geçirildikten sonra iletimi kesmesi için gereken süredir (ekrandan, 01:35:00). Slayttaki grafikte:

- $t_1$ anında durum değişikliği (açık → kapalı) istenir; istenen yanıt (desired response) akımın hemen sıfıra inmesidir.
- Gerçekte akım $I_{forward}$'dan $I_{reverse}$'e atlar ve bir süre ($t_s$) bu değerde kalır, sonra bir geçiş süresi ($t_t$) içinde sıfıra yaklaşır.
- $t_{rr} = t_s + t_t$.

Diyotlar ters akımı önlemek için kullanıldığından $t_{rr}$ datasheet'lerde önemli bir parametredir.

### 10.7 Datasheet bilgileri

Diyotların da datasheet'leri vardır. Bunlarda belirli gerilim ve sıcaklıklarda ters akımın ve doğru akımın ne kadar olacağı, kapasitans değeri, ters toparlanma süresi ve çalışma sıcaklıkları gibi özellikler verilir.

### 10.8 Diyot testi

Diyotun yanıp yanmadığı üç yolla kontrol edilir:

- **Diyot kontrol cihazı (diode checker):** Laboratuvardaki multimetrelerde de diyot ve transistör kontrol konumu vardır. Doğru iletimde diyot üzerinde biriken gerilimi ölçer; silisyumda 0,7 V, galyum arsenitte 1,2 V civarı okunmalıdır. Bu değerler okunmuyorsa diyot bozulmuştur.
- **Ohmmetre:** Diyot kontrol konumu yoksa direnç ölçülür. Ters polarmada diyotun çok yüksek direnç göstermesi beklenir; düşük direnç gösteriyorsa diyot çalışıyordur. <!-- BELİRSİZ: altyazıda bu iki cümle arasında kısa bir boşluk var; "düşük direnç" ifadesi büyük olasılıkla doğru yön ölçümü içindir -->
- **Eğri izleyici (curve tracer):** Osiloskopla diyotun akım-gerilim eğrisi görüntülenir. Doğru polarmada 0,7 V'un üstünde akım hızla yükselir; ters polarmada çok küçük bir akım görülmesi beklenir.

### 10.9 Zener diyot örneği ve LED

Hocanın zener örneği Örnek Sorular bölümündedir. LED (ışık yayan diyot) de doğru polarmada çalışan bir diyottur; farkı, farklı gerilim seviyelerinde farklı dalga boylarında ışık yaymasıdır. LED ters takılırsa yanmaz. Birden fazla LED ortak anotlu ya da ortak katotlu bağlanabilir: ortak anotta anot uçları tek bir uca bağlanır ve diğer uçlar kontrol için kullanılır; ortak katotta katot uçları tek bir uca bağlanır ve diğer uçlar kontrol için kullanılır.

Hoca son olarak tükenme bölgesi mantığının transistörde ve FET'te de aynı olacağını, diyotun yalnız iki ucu olduğu için bu mantığın onda daha kolay anlaşıldığını söyler.

## Örnek Sorular

### Soru 1 (derste sözlü, 00:20:53)

Piezoelektrik nedir?

> **Cevap (derste verildi):** Bir öğrencinin "kuvvetle ya da basınçla gerilim değeri değişen" cevabını hoca onaylar: piezoelektrik elemanlar basınçla (kuvvetle) gerilim değeri değişen devre elemanlarıdır.

### Soru 2 (derste sözlü, 00:25:38)

Fotovoltaik nedir?

> **Cevap (derste verildi):** Güneş enerjisini alıp elektriğe çeviren sensörlerdir (güneş hücresi). Ürettikleri gerilim ve akım çok düşüktür.

### Soru 3 (ekrandan, 00:35:00; derste sözlü, 00:32:06)

Şekildeki gerilim bölücüde üstte sabit $R_1$, altta sensör $R_s$ vardır ve çıkış $V_o$ ikisinin birleşim noktasından alınır. Gerilim bölücü formülü nedir? Sensör boştayken $R_s = R$, $R_1 = 5R$ ve $V = 60$ V ise $V_o$ kaçtır? Biri oturunca sensör direnci $5R$'ye çıkarsa $V_o$ kaç olur?

> **Çözüm (derste verildi):** Bir öğrenci önce "$V/2$" cevabını verir; hoca bunun yalnız iki direnç eşitse doğru olduğunu belirtir. Genel formül çıkışın bağlı olduğu direncin toplam dirence oranıdır:
>
> $V_o = V \cdot \dfrac{R_s}{R_1 + R_s}$
>
> Boştayken: $V_o = V \cdot \dfrac{R}{5R + R} = \dfrac{V}{6} = \dfrac{60}{6} = 10$ V.
>
> Biri oturunca: $V_o = V \cdot \dfrac{5R}{5R + 5R} = \dfrac{V}{2} = 30$ V.
>
> Çıkış 10 V'tan 30 V'a çıkar; bu değişim "biri oturdu" bilgisini taşır. Hoca slayt üzerine $V \cdot R / 6R = V/6$, 10 V ve 30 değerlerini yazar (ekrandan, 00:35:00). Sonuçlar python ile doğrulandı.

### Soru 4 (derste sözlü, 00:35:07)

Gerilim bölücüde sensörün yerine bir anahtar konursa, anahtar açıkken ve kapalıyken $V_o$ ne okunur?

> **Çözüm (derste verildi):** Bir öğrenci kapalıyken $V$ okunacağını söyler; hoca tersinin doğru olduğunu açıklar. Açık devre sonsuz direnç demektir:
>
> $V_o = V \cdot \dfrac{R_\infty}{R_\infty + R} \to V$ (limitte, $R_\infty \to \infty$).
>
> Kapalı anahtar kısa devredir, direnci sıfırdır ve üzerinde gerilim oluşmaz:
>
> $V_o = V \cdot \dfrac{0}{0 + R} = 0$.
>
> Yani anahtar açıkken $V_o = V$, kapalıyken $V_o = 0$ okunur.

### Soru 5 (derste sözlü, 01:23:36)

İdeal diyotta pozitif gerilimin her değerinde akım geçmesi beklenir. Gerçek diyotun karakteristiğinde akım neden sıfırdan hemen yükselmez?

> **Cevap (derste verildi):** Bir öğrenci diyotun öz direnci olabileceğini söyler; hoca bunu kısmen mantıklı bulur. Asıl neden, malzemeden kaynaklanan tükenme bölgesinin kapanması için bir eşik geriliminin gerekmesidir: silisyumda yaklaşık 0,7 V, germanyumda 0,3 V. Bu gerilim aşılmadan diyot iletime geçmez.

### Soru 6 (derste sözlü, 01:37:36)

1,8 V'luk bir zener diyota ters yönde 1,8 V ve 1,1 V, doğru yönde 1,1 V uygulanırsa diyot iletir mi?

> **Çözüm (derste verildi):** Ters yönde 1,8 V uygulanınca zener gerilimine ulaşıldığı için ters yönde akım geçer. Ters yönde 1,1 V uygulanınca $V_Z$'nin altında kalındığından akım geçmez. Doğru yönde 1,1 V ise 0,7 V'luk eşiği aştığı için diyot iletir.

## Dersin Toparlaması

Dersin ilk yarısında elektronik devre projelerinde kullanılacak sensör ve eyleyiciler tanıtıldı. Transdüser kavramından yola çıkılarak sensörlerin girdi, eyleyicilerin çıktı tarafında olduğu gösterildi. Sensör seçimi için datasheet'teki aralık, çözünürlük, hata, doğruluk, doğrusallık ve duyarlılık parametreleri açıklandı; doğruluk ile kesinlik farkı dağılım çizimleri ve ok atışı benzetmesiyle anlatıldı. Sıcaklık, ışık, gerinim, anahtar, opto-anahtar ve ses sensörleri; ısıtıcı, LED, solenoid, motor ve hoparlör gibi eyleyiciler örneklendi. Dirençsel sensörlerin gerilim bölücüyle devreye bağlanması sayısal bir örnekle çözüldü. Osiloskopun yalnız ölçü aleti olduğu, gerilimin paralel, akımın seri, direncin devre dışında ölçüldüğü vurgulandı.

İkinci yarıda ilk yarı iletken eleman olan diyota giriş yapıldı. Diyotun tek yönde akım geçirmesi, katkılama ile elde edilen n ve p tipi malzemelerin birleşmesiyle oluşan tükenme bölgesi ve potansiyel engeliyle açıklandı. Doğru polarmanın engeli daralttığı, ters polarmanın genişlettiği, ters polarmada yalnız küçük bir ters doyma akımının aktığı gösterildi. Pratik diyottaki eşik gerilimleri, zener bölgesi ve zener diyot, DC/AC direnç, eşdeğer devre, ters toparlanma süresi ve diyot test yöntemleri işlendi. Hoca, sonraki konunun diyotların devrelerde kullanımı olacağını ve tükenme bölgesi mantığının transistör ve FET'te de geçerli olduğunu belirtti.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
