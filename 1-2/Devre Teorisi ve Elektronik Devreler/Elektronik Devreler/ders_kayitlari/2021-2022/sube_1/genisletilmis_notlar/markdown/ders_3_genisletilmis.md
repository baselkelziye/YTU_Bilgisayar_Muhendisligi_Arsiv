# Ders 3 Genişletilmiş Notu: Kenetleyici Devreler, Zener Diyotlar ve BJT Transistörlere Giriş

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Diyotlu Dalga Şekillendirme Devrelerine Bakış
- 2. Kenetleyici (Clamper) Devreleri
- 3. Zener Diyotlar
- 4. Zener ile Aşırı Gerilim Koruması
- 5. Gerilim Çoklayıcılar ve Diyot Uygulamaları
- 6. BJT Transistörün Yapısı
- 7. Transistör Sembolü ve Akım Yönleri
- 8. Transistörün İki Temel Görevi
- 9. Ortak Bazlı Bağlantı ve Karakteristik Eğriler
- 10. Çalışma Bölgeleri ve Yaklaşıklıklar
- Örnek Sorular
- Dersin Toparlaması

## 1. Diyotlu Dalga Şekillendirme Devrelerine Bakış

Ders, bir önceki haftada işlenen kırpıcı (clipper) devrelerine dönülerek başladı. Ekrandaki slaytta, kırpıcı devrelerin özet tablosunun son satırları görünüyor: girişte $v_i$, bir DC kaynak $V$, bir direnç $R$ ve bir diyot; çıkışta biri $-(V_m - V)$ düzeyine inen, diğeri $(V_m + V)$ tepesine çıkan dalga şekilleri (ekrandan, 00:05:00).

Hocanın bu tabloyu göstermekteki amacı şuydu: Yalnızca bir diyot, bir güç kaynağı ve bir dirençle, diyotun paralel ya da seri kola konmasına ve kaynağın artı-eksi bağlanma yönüne göre çok sayıda farklı çıkış dalga şekli elde edilir. Bu kombinasyonları ezberlemek yerine her birinin mantığını kavramak gerekir; çünkü girişe sinüzoidal işaret yerine üçgen ya da kare dalga da konabilir.

> **Hocanın vurgusu:** Sınavda böyle bir devre geldiğinde doğru dalga şeklini, doğru çıkışı verecek biçimde çizebilmek gerekir. Mantığı kavradığınızı gösterecek şekilde çözün.

Derste çoğunlukla ideal diyotla çalışıldı. İdeal olmayan durumda, yani silisyum diyot iletimdeyken üzerinde yaklaşık $0{,}7$ V düştüğünde, bu düşüm de gerilim hesaplarına katılmalıdır.

## 2. Kenetleyici (Clamper) Devreleri

### 2.1 Adın anlamı ve tanım

Hoca "clamper" kelimesini bir benzetmeyle açıkladı: İş tezgâhının kenarına takılan, bir kolla sıkıştırılıp eşyaları tutan mengeneye İngilizcede "clamp" denir. Kenetleyici devre de işareti bir yerden "sıkıştırıp" dalga şeklini değiştiriyormuş gibi düşünülebilir.

Slayttaki tanım: Bir diyot ve bir kondansatör birleştirilerek AC bir işaret belirli bir DC düzeyine kenetlenebilir ("A diode and capacitor can be combined to clamp an AC signal to a specific DC level") (ekrandan, 00:05:00).

### 2.2 Slayttaki devre

Slayttaki devre şöyledir (ekrandan, 00:05:00):

| Eleman | Bağlantı |
|---|---|
| Giriş $v_i$ | sol uçlar |
| Kondansatör $C$ | üst hatta, girişe seri |
| Diyot | $C$'den sonra üst hat ile alt hat arasında, çıkışa paralel (slaytta anodu alt hatta, katodu üst hatta) |
| Direnç $R$ | diyota paralel, üst hat ile alt hat arası |
| Çıkış $v_o$ | sağ uçlar, $+$ üstte, $-$ altta |

Giriş dalga şekli kare dalgadır: $0 < t < T/2$ aralığında $v_i = +V$, $T/2 < t < T$ aralığında $v_i = -V$. Çıkış dalga şekli: ilk yarıda $v_o = 0$, ikinci yarıda $v_o = -2V$ (ekrandan, 00:05:00).

### 2.3 Kondansatörün davranışı

Hoca kondansatörün davranışını kısaca hatırlattı ve tahtaya çizdi (ekrandan, 00:10:00). Sinüzoidal bir işarete karşı kondansatör kısa devre gibi davranır. DC bir işaret verildiğinde ise kondansatör dolarak belli bir doygunluk düzeyine ulaşır; giriş çekildiğinde yavaş yavaş boşalır. Bu yüzden kondansatör, enerji depolayan bir kaynak gibi düşünülebilir.

> **Ek bilgi (derste anlatılmadı):** Kondansatörün empedansı $Z_C = 1/(j\omega C)$'dir. Kısa devre davranışı yeterince yüksek frekansta ve büyük kapasitede geçerlidir; frekans düştükçe kondansatörün empedansı büyür.

### 2.4 Pozitif yarı periyot

Girişin $+V$ olduğu yarıda diyot iletime geçer. Hoca, diyot iletimdeyken çıkış uçları (A ve B) arasında kısa devre oluştuğunu, bu yüzden paralel $R$'nin bir anlamı kalmadığını ve çıkışta $0$ görüldüğünü anlattı. Bu sırada kondansatör girişteki gerilime, yaklaşık $V$'ye dolar. Hoca tahtada kondansatörün giriş tarafını $+$, diyot tarafını $-$ olarak işaretledi (ekrandan, 00:10:00).

### 2.5 Negatif yarı periyot

Giriş $-V$'ye indiğinde diyot ters kutuplanır ve iletmez. Ancak kondansatör artık dolu bir gerilim kaynağı gibidir. Girişin $-V$'si ile kondansatördeki $V$ seri ve aynı yönde toplanır; çıkışta

$$v_o = -V - V = -2V$$

görülür. Hoca bunu "iki tane kaynak varmış gibi" diye özetledi: Hem giriş hem kondansatör üzerinde biriken gerilim çıkışa eklenir.

Gerçek devrede bu aralıkta kondansatör, $R$ direnci üzerinden boşalmaya başlar ve çıkış gerilimi yavaşça azalır. Slayttaki dalga şekli ise kondansatörün çok büyük seçildiği, yani bu zaman aralığında belirgin boşalmadığı varsayımıyla çizilmiştir.

> **Ek bilgi (derste anlatılmadı):** Bu varsayım genellikle $\tau = RC$ zaman sabitinin yarım periyottan çok büyük olması (ör. $RC \ge 5 \cdot T/2$) biçiminde ifade edilir. Bu koşulda çıkışın tepeden tepeye değeri girişinkine ($2V$) eşit kalır, yalnız DC düzeyi kayar.

### 2.6 Kenetleyiciyi düşünme biçimi

Hoca, kenetleyicinin kırpıcı devrelerden biraz daha fazla düşünme gerektirdiğini söyledi. Kondansatör, pozitif yarıda dolan, negatif yarıda ise seri bir eksi gerilim kaynağına dönüşen bir kaynak gibi düşünülmelidir. Hoca bu bölümü sınavda sormayı düşünmediğini, ama temel kavramların anlaşılması için önemli olduğunu belirtti.

Ardından slaytlardaki önyargılı kenetleyici (biased clamper) örneklerine geçildi. Hoca bir örnekte devreye $-10$ V'luk bir kaynak bağlandığını söyledi; mantık yine aynıdır: kondansatörün $+$ ve $-$ uçları belirlenir, pozitif yarıda dolma, negatif yarıda boşalma ve seri kaynak davranışı izlenir. Slaytlarda kenetleyicilerin bir özeti (altı farklı devre) de verilmiştir. <!-- BELİRSİZ: önyargılı kenetleyici ve özet slaytlarının devreleri ve eleman değerleri hazır karelerde görünmüyor -->

## 3. Zener Diyotlar

### 3.1 Normal diyottan Zener'e

Hoca önce normal diyotun karakteristiğini hatırlattı. Diyotun uçlarında $+V_D-$ tanımlandığında, ileri yönde silisyum diyot yaklaşık $0{,}7$ V'tan sonra akım akıtmaya başlar. Ters yönde ise belli bir gerilime kadar akım akmaz. Fakat ters yönde belli bir gerilimden sonra diyotun akım akıttığı görülmüştür. Bu gerilim, ileri yöndeki sabit $0{,}7$ V gibi değildir; üretimle ayarlanabilir.

Buradan şu fikir doğmuştur: Diyot ters bağlanıp belli bir gerilimde akım akıtan bir eleman olarak kullanılırsa, istenen gerilimde akım akıtan bir eleman elde edilir. Bu elemana Zener diyot denir.

Ters çevrildiği için Zener'in gösteriminde artı ve eksi uçlar normal diyota göre yer değiştirmiş gibi düşünülür. Hoca bunu şöyle açıkladı: Normal diyota negatif gerilim uygulamak, aslında A noktasının B noktasından daha yüksek gerilimde olması demektir. Zener'de de aynı durum vardır, ama gerilim ters yönde tanımlandığı için $V_Z$ pozitif bir değer olarak yazılır. Örneğin "Zener'e 10 V verdik" demek, artı ucun eksi uçtan 10 V yüksek olması demektir.

### 3.2 İki çalışma durumu

Slayttaki tanım: Zener, Zener geriliminde ($V_Z$) ters kutuplamada çalıştırılan bir diyottur (ekrandan, 00:20:00). İki durumu vardır:

- $V_i \ge V_Z$ ise (ekrandan, 00:20:00):
  - Zener "on" durumdadır.
  - Zener üzerindeki gerilim $V_Z$'dir; Zener, $V_Z$ değerinde bir DC gerilim kaynağı gibi gösterilir.
  - Zener akımı: $I_Z = I_R - I_{RL}$.
  - Zener gücü: $P_Z = V_Z I_Z$.
- $V_i < V_Z$ ise (ekrandan, 00:20:00):
  - Zener "off" durumdadır.
  - Zener açık devre gibi davranır (slaytta koşul $V_Z > V > 0$ V olarak yazılmıştır).

Hoca bu iki durumu şöyle özetledi: Zener'e bir gerilim uygulanır. Bu gerilim Zener'in kendi değerinin (tipine göre 10 V, 5 V, 3,3 V gibi) altındaysa Zener açık devre gibi "off" durumda kalır. Üstüne çıkarsa Zener sabit bir gerilim kaynağı gibi davranır; akım akıtmaya başladığı andan itibaren üzerindeki gerilim artık yükselmez, sabit gerilimde üzerinden ciddi akım akıtır.

Slayttaki temel Zener devresi şu elemanlardan oluşur (ekrandan, 00:20:00): $V_i$ kaynağı; üst hatta seri direnç $R$; $R$'den sonra hat ile toprak arasında Zener ($+V_Z-$, akımı $I_Z$ aşağı yönde, en büyük gücü $P_{ZM}$); Zener'e paralel yük direnci $R_L$.

### 3.3 Hocanın sözlü örneği: 5 V'luk Zener

Hoca tahtada şu devreyi kurdu: giriş kaynağı, seri bir direnç $R$ ve alt kolda bir direnç $R$ ile ona paralel $V_Z = 5$ V'luk bir Zener. İki direnç eşit, örneğin $1\ \text{k}\Omega$.

**Durum 1: Giriş 5 V.** Zener açık devre varsayılırsa, eşit dirençli gerilim bölücü alt kola $5/2 = 2{,}5$ V verir. $2{,}5\ \text{V} < V_Z = 5\ \text{V}$ olduğundan Zener gerçekten "off"tur; A ve B uçları arasında 2,5 V görülür.

**Durum 2: Giriş 15 V.** Bölücü alt kola $15/2 = 7{,}5$ V vermek ister. Ancak $7{,}5\ \text{V} > 5\ \text{V}$ olduğundan Zener "on" olur ve "ben 5 V'tan fazlasını kabul etmiyorum" der: Üzerinde sabit 5 V tutar. Geri kalan $15 - 5 = 10$ V seri direncin üzerine düşer.

Bu sonuçlar python ile kontrol edildi (Durum 1: 2,5 V, off; Durum 2: Zener'de 5 V, seri dirençte 10 V).

## 4. Zener ile Aşırı Gerilim Koruması

Hoca Zener'in koruma amacıyla nasıl kullanıldığını slayttaki temel devre üzerinden anlattı ve değerleri slayta yazdı (ekrandan, 00:25:00).

Devrede $R_L$ yük direncidir ("load", yük). Yükün en çok 20 V ile çalışan ya da en çok 20 V'a dayanabilen bir alet olduğu varsayılır. Girişe $V_i = 100$ V uygulanır. Yüke paralel konan Zener, yükün dayanabileceği en büyük değere, yani $V_Z = 20$ V'a göre seçilir.

- **Normal çalışma:** Zener "on" olur, yükün üzerinde en çok 20 V kalır. Geri kalan gerilim daima seri direnç $R$ üzerine düşer: $V_R = 100 - 20 = 80$ V (ekrandan, 00:25:00).
- **Ara durum:** Giriş, Zener'e 25 V düşürecek bir değere çıksa bile Zener yalnız 20 V'u alır, gerisi dirence gider.
- **Gerilim tepesi:** 100 V'luk kaynak bir anda 150 V verirse, yük yine 20 V'ta kalır; dirence $150 - 20 = 130$ V düşer (ekrandan, 00:25:00).

Hoca bu örneğe bir ek yaptı: Seri direncin en çok 100 V'a dayanacak bir direnç olduğunu düşünelim. 130 V'ta bu direnç yanar ve açık devre olur. Böylece devrenin asıl önemli ve pahalı kısmı olan yük (hocanın örneğinde televizyon ya da buzdolabı) korunur; yanan yalnızca kolayca değiştirilebilen ucuz dirençtir. Piyasadaki korumalı prizler de bu mantıkla çalışır.

Hoca Zener direnç değerlerinin hesabını (slayttaki "Zener Resistor Values" bölümü) soru üzerinde, transistörlerden sonra yapılacak soru çözümünde daha ayrıntılı anlatacağını söyledi.

## 5. Gerilim Çoklayıcılar ve Diyot Uygulamaları

### 5.1 Gerilim çoklayıcılar

Kondansatörler ve transformatörler kullanılarak gerilim katlayıcılar kurulabilir. Örneğin gerilimi iki katına çıkaran yapı (çiftleyici), $V_m$ tepe değerli girişten $2V_m$ çıkış gerilimi üretir. Üç katına ve dört katına çıkaran yapılar da vardır. Hoca bunları yalnızca genel bilgi olarak sundu, ama bilinmesi gerektiğini söyledi.

> **Ders sonrası not:** Hoca bu yerde "$V_M$ giriş direncini $2V_M$ çıkış gerilimine dönüştüren" dedi; kastedilen giriş gerilimidir, yani $V_m$ tepe değerli giriş gerilimi $2V_m$ çıkış gerilimine dönüştürülür.

### 5.2 Diyotların pratik uygulamaları

Hocanın saydığı uygulamalar:

- **Doğrultma:** Önceki derste görülen doğrultma devreleri, AC'den DC'ye dönüşümde kullanılır. Pil şarj devreleri, adaptörler ve DC ile çalışan elektronik cihazlar (örneğin LED televizyonların içindeki AC-DC çeviriciler) bu devreleri içerir.
- **Koruma devreleri:** Aşırı akım koruması ve ters polarite (kutup ters bağlama) koruması.
- **Röle devreleri:** Endüstride kullanılan rölelerde endüktif geri tepme ("inductive kick") denen anlık gerilim atımlarına karşı.
- **Zener devreleri:** Aşırı gerilim koruması ve referans bir gerilimle çalışma.

> **Ek bilgi (derste anlatılmadı):** Röle bobini gibi bir endüktansın akımı aniden kesildiğinde $v = L\,di/dt$ nedeniyle yüksek bir gerilim atımı oluşur. Bobine ters paralel bağlanan bir diyot (serbest geçiş diyotu) bu akıma yol vererek atımı sınırlar.

## 6. BJT Transistörün Yapısı

### 6.1 Tek eklemden çift ekleme

Diyotu oluşturmak için bir P tipi ve bir N tipi malzeme birleştirilmişti; diyotta tek bir eklem vardır. Hoca bunu tahtada P ve N bloklarıyla ve diyot sembolüyle hatırlattı (ekrandan, 00:30:00).

Transistörde çift eklemli bir yapı kurulur:

- İki P tipi malzemenin ortasına bir N tipi malzeme konursa **PNP** transistör elde edilir.
- İki N tipi malzemenin ortasına bir P tipi malzeme konursa **NPN** transistör elde edilir.

Slaytta iki tip transistör ("pnp" ve "npn") ve katman yapıları gösterilir: dış katmanlar arasında toplam genişlik 0,150 inç, ortadaki baz katmanı ise 0,001 inç kalınlığındadır (ekrandan, 00:30:00).

### 6.2 Uçlar

Transistörün üç ucu vardır (ekrandan, 00:30:00):

- **E (Emitter, emetör):** "yayan".
- **B (Base, baz):** daima ortadaki tek malzemeye bağlanır. NPN'de baz P katmanına bağlanır.
- **C (Collector, kolektör):** "toplayan".

> **Ders sonrası not:** Hoca bir yerde "transistörlerin iki tane ucu var" dedi, ardından emetör, baz ve kolektör olmak üzere üç uç saydı. Doğrusu: BJT'nin üç ucu vardır.

### 6.3 Fakirleşmiş bölgeler

Diyotun PN ekleminde olduğu gibi transistörün her iki ekleminde de bir fakirleşmiş bölge (depletion region) oluşur ve her birinin kendine özgü bir potansiyel engeli (bariyeri) vardır. Baz-emetör arasında uygulanan gerilim ve kolektör-baz arasında uygulanan gerilim, iki ayrı yapı gibi düşünülebilir. Çoğunluk ve azınlık taşıyıcıları ile eklemlerdeki ters akımlar gibi ayrıntılara hoca şimdilik girmedi; temel kavramlarla ilerlendi.

## 7. Transistör Sembolü ve Akım Yönleri

### 7.1 Akım ilişkisi

Tip ne olursa olsun bilinmesi gereken temel bağıntı şudur:

$$I_E = I_C + I_B$$

Transistör bir düğüm gibi düşünülür: Düğüme giren akımlar çıkan akımlara eşittir. NPN'de kolektör ve baz akımları girer, emetör akımı çıkar; PNP'de bunun tersi olur, ama eşitlik korunur (ekrandan, 00:35:00).

> **Ders sonrası not:** Hoca bir yerde "kolektör ve baz akımları birbirine yaklaşık kabul ediliyor", bir yerde de "$I_E$, $I_E$ ve $I_B$'nin toplamına eşit" dedi. Doğrusu: $I_E = I_C + I_B$'dir ve baz akımı çok küçük olduğundan yaklaşık eşit kabul edilen akımlar kolektör ve emetör akımlarıdır ($I_C \approx I_E$). Hoca bunu dersin sonunda doğru biçimde de söyledi.

Baz akımı kolektör akımına göre çok küçüktür. Bu yüzden baz, kolektör ile emetör arasındaki akım geçişini düzenleyen bir kontrol ucu gibi çalışır.

### 7.2 Sembolde ok

Hoca sembolü tahtada çizdi (ekrandan, 00:35:00):

- Ok daima emetör ucuna çizilir.
- Ok daima N tipi malzemenin bulunduğu tarafı gösterir.
- NPN'de emetör N olduğu için ok dışarıya, emetör bacağına doğrudur.
- PNP'de baz N olduğu için ok içeriye, ortadaki baza doğrudur.

Bu kuralın mantığı şudur: Ok emetöre çizildiğine göre baz emetörden farklı tiptedir. Emetör N ise baz P'dir; emetör P ise baz N'dir. Bu yüzden, tipi söylenmese bile sembole bakılarak anlaşılır: Ok dıştaki bacağı gösteriyorsa NPN, ortayı gösteriyorsa PNP'dir. Ortadaki bazın türü her zaman bu yolla görünür.

### 7.3 Besleme ve akım yönleri

Slaytta ortak bazlı bağlantıda iki tip için kaynaklar ve akım yönleri verilir (ekrandan, 00:35:00):

| | PNP | NPN |
|---|---|---|
| Katmanlar | p (E) – n (B) – p (C) | n (E) – p (B) – n (C) |
| $I_E$ | emetöre girer | emetörden çıkar |
| $I_C$ | kolektörden çıkar | kolektöre girer |
| $I_B$ | bazdan çıkar (aşağı) | baza girer (yukarı) |
| Kaynaklar | $V_{EE}$ ve $V_{CC}$, baz topraklı | $V_{EE}$ ve $V_{CC}$, ters yönde, baz topraklı |

NPN'de kolektörden içeriye akım girmesi için kolektör pozitif gerilimle beslenir; emetörden akımın çıkması için emetöre negatif uç ya da toprak bağlanır. Böylece kolektör tarafında artı, emetör tarafında eksi gerilim oluşturulur. Akım kolektörden girer, emetörden çıkar.

PNP bunun tersi mantıkla çalışır: Emetör akımı içeri girer, baz ve kolektörden akım çıkar. Kolektör ve baz akımları aynı yönde hareket eder (ikisi de dışarı çıkar), emetör akımı içeri girer.

**Soru:** Baz ucunun türüne, yani N ya da P olmasına göre akımın yönü değişiyor; bunu etkileyen faktör nedir? **Cevap:** Transistörün çalışma şekli ve kutuplanması (hangi uca hangi gerilimin verildiği) böyledir. NPN'de kolektör pozitifle beslenip emetör toprağa bağlandığı için akım kolektörden girip emetörden çıkar; PNP'de kutuplama ters olduğu için akım yönleri de terstir.

## 8. Transistörün İki Temel Görevi

Hoca transistörün iki şey için çok önemli olduğunu vurguladı:

1. **Yükseltme (amplifier):** Girişteki işaretin çıkıştan yükseltilmiş olarak alınması. Örneğin uydularda çok düşük seviyeli işaretlerin yükseltilmesi için transistörler kullanılır. Hoca tahtada küçük genlikli bir işaretin transistörün çıkışında büyük genlikli olarak alındığını çizdi (ekrandan, 00:40:00).
2. **Anahtarlama (switch):** Transistör 0 ve 5 V arasında çalışan mantık (lojik) düzeylerini üretmek için kullanılır. Bilgisayarın 1 ve 0'ları bu anahtar modu (switch mode) ile elde edilir. Silikon devreler, mikroişlemciler ve bellekler transistörlerden oluşur; VE (AND), VEYA (OR) gibi kapılar da transistörlerden kurulur. Hoca ilerleyen derslerde bir kapının (NAND/AND) transistörlerle nasıl yapıldığının gösterileceğini söyledi.

> **Hocanın vurgusu:** Transistörün bu iki görevi, yani yükseltme ve anahtarlama, akılda kalmalıdır.

## 9. Ortak Bazlı Bağlantı ve Karakteristik Eğriler

### 9.1 Bağlantı biçimleri

Transistörün üç ucundan biri (kolektör, emetör ya da baz) toprağa ya da devredeki en düşük gerilime bağlanarak farklı bağlantı yapıları kurulur. Baz ucu toprağa bağlandığında elde edilen yapıya **ortak bazlı** (common-base) yükselteç denir. Slayttaki ifadeyle, baz hem girişte (emetör-baz) hem çıkışta (kolektör-baz) ortaktır (ekrandan, 00:40:00).

### 9.2 Neden daha çok eğri gerekir?

Diyotta yalnızca $V_D$ ve $I_D$ vardı; tek bir $V$–$I$ eğrisi çizmek yeterliydi. Transistörde ise kolektör-baz gerilimi, baz-emetör gerilimi, $I_C$, $I_E$, $I_B$ gibi daha çok parametre vardır. Bu yüzden bir büyüklüğün diğerine göre değişimi, üçüncü bir büyüklüğün farklı değerleri için ayrı eğrilerle çizilir.

### 9.3 Giriş karakteristiği

Giriş karakteristiği, $I_E$'nin baz-emetör gerilimi $V_{BE}$ ile değişimini, $V_{CB} = 1$ V, $10$ V ve $20$ V için gösterir (ekrandan, 00:40:00).

Hoca bunu diyot üzerinden açıkladı: Baz ile emetör arasında aslında basit bir diyot vardır (NPN'de P tipi baz ile N tipi emetör). Bu diyottan akım akması için baz tarafı artı, emetör tarafı eksi olmalıdır. Diyotta olduğu gibi baz-emetör gerilimi yaklaşık $0{,}7$ V'a ulaşınca $I_E$ hızla artar. Kolektör-baz gerilimi $V_{CB}$ büyüdükçe eğrinin dikliği artar.

### 9.4 Çıkış karakteristiği

Çıkış karakteristiği, çıkış akımı $I_C$'nin çıkış gerilimi $V_{CB}$ ile değişimini, giriş akımı $I_E$'nin farklı değerleri için gösterir (ekrandan, 00:45:00). Slaytta $I_E = 0, 1, 2, \dots, 7$ mA için yatay eğriler, $V_{CB}$ ekseni $-1$ V'tan $20$ V'a, $I_C$ ekseni $0$–$7$ mA aralığındadır. Grafikte üç bölge işaretlidir:

- **Aktif bölge** (taralı olmayan alan): eğriler yataydır, $I_C$ yaklaşık $I_E$'ye eşittir.
- **Doyum bölgesi** (saturation region): $V_{CB}$'nin 0'ın biraz solundaki dar dikey şerit. Hoca buraya "doyum bölgesi, akım" notunu düştü.
- **Kesim bölgesi** (cutoff region): $I_E = 0$ eğrisinin altındaki şerit.

## 10. Çalışma Bölgeleri ve Yaklaşıklıklar

### 10.1 Üç bölge

Transistörün çalışma amacını anlamak için üç bölge bilinmelidir:

- **Doyum (satürasyon) bölgesi:** Kolektör-baz gerilimi çok düşük, akım yüksektir. Transistör tamamen iletimdedir; akım vardır ama üzerinde gerilim tutmuyor gibi düşünülebilir.
- **Kesim bölgesi:** Emetörden akım akmaz; transistör akımı keser. Gerilim vardır ama akım sıfıra çok yakındır; transistör kapalıdır.
- **Aktif bölge:** Transistörün sağlıklı çalıştığı ve yükselteç (amplifier) olarak kullanıldığı bölgedir.

> **Ek bilgi (derste anlatılmadı):** Anahtar olarak kullanılan transistör kesim ve doyum bölgeleri arasında geçiş yapar (0 ve 1); yükselteç olarak kullanılan transistör ise aktif bölgede çalıştırılır.

### 10.2 Yaklaşıklıklar

Dersin sonunda yaklaşık hesaplar için kullanılacak bağıntılara geçildi:

- $I_E = I_C + I_B$ ve $I_B$ ihmal edilebilir düzeyde olduğu için $I_C \approx I_E$.
- Baz-emetör eklemi bir diyot olduğundan, iletimde üzerinde sabit $V_{BE} \approx 0{,}7$ V düştüğü kabul edilir.
- **Alfa sabiti:** kolektör akımı ile emetör akımı arasındaki orandır,
  $$\alpha = \frac{I_C}{I_E}.$$
  $I_B$ çok küçük olduğundan $\alpha$'nın 1'e yakın olması beklenir; hoca pratikte 0,9 ile 1 arasında bir değer aldığını söyledi.

Ders bu noktada bitti; transistör anlatımı ve soru çözümüyle sonraki derste devam edileceği söylendi.

## Örnek Sorular

**Soru 1** (ekrandan, 00:05:00; derste sözlü, 00:08:45): Kondansatör $C$ girişe seri, diyot ve direnç $R$ çıkışa paralel olan kenetleyici devrenin girişine, $0 < t < T/2$ aralığında $+V$, $T/2 < t < T$ aralığında $-V$ olan kare dalga uygulanıyor. Çıkış $v_o$ nedir?

> **Çözüm (derste verildi):** Pozitif yarıda diyot iletir, çıkışı kısa devre eder ve kondansatör $V$'ye dolar: $v_o = 0$. Negatif yarıda diyot kesimdedir; kondansatör seri bir kaynak gibi davranır: $v_o = -V - V = -2V$. ($RC$ çok büyük kabul edilir; kondansatör yarım periyotta boşalmaz.)

**Soru 2** (derste sözlü, 00:21:16 ve 00:22:36): Seri bir direnç $R$ ve alt kolda $R$ ile ona paralel $V_Z = 5$ V'luk bir Zener var (iki direnç eşit). Giriş 5 V ve 15 V iken Zener'in durumu ve gerilimler nedir?

> **Çözüm (derste verildi):** 5 V'ta bölücü 2,5 V verir, $2{,}5 < 5$ olduğundan Zener off, çıkış 2,5 V. 15 V'ta bölücü 7,5 V vermek ister, $7{,}5 > 5$ olduğundan Zener on, çıkış 5 V, seri dirençte $15 - 5 = 10$ V.

**Soru 3** (ekrandan, 00:25:00): Yük en çok 20 V'a dayanıyor ve paraleline $V_Z = 20$ V'luk Zener konmuş. Giriş 100 V iken ve 150 V'luk bir tepe oluştuğunda seri direncin üzerine ne kadar gerilim düşer?

> **Çözüm (derste verildi):** $V_R = 100 - 20 = 80$ V; tepe anında $V_R = 150 - 20 = 130$ V. Yük her iki durumda da 20 V'ta kalır.

**Soru 4** (derste sözlü, 00:31:09): Slaytta gösterilen transistörün tipi nedir? <!-- BELİRSİZ: sorunun sorulduğu andaki slayt hazır karelerde yok -->

> **Çözüm (derste verildi):** NPN (bir öğrencinin cevabı, hoca onayladı). NPN sembolünde emetördeki ok dışarıya, N tipi emetöre doğrudur.

## Dersin Toparlaması

Bu derste diyot devrelerinin son kısmı tamamlandı ve transistörlere giriş yapıldı. Kenetleyici devrede kondansatör, pozitif yarıda dolan ve negatif yarıda girişe seri bir kaynak gibi davranan bir eleman olarak ele alındı; böylece kare dalga girişte çıkışın $0$ ile $-2V$ arasında kaydığı görüldü. Zener diyot ters kutuplamada çalışan, $V_Z$'nin altında açık devre, üstünde sabit gerilim kaynağı gibi davranan bir eleman olarak tanıtıldı ve aşırı gerilim korumasındaki kullanımı sayısal bir örnekle gösterildi. Gerilim çoklayıcılar ve diyotların pratik uygulamaları genel bilgi olarak verildi.

Transistör kısmında NPN ve PNP yapıları, uçlar, sembolde okun anlamı, $I_E = I_C + I_B$ bağıntısı, transistörün yükseltme ve anahtarlama görevleri, ortak bazlı bağlantının giriş ve çıkış karakteristikleri ile doyum, kesim ve aktif bölgeler işlendi. Ders, $I_C \approx I_E$, $V_{BE} \approx 0{,}7$ V ve $\alpha = I_C/I_E$ yaklaşıklıklarıyla bitti; sonraki derste transistör anlatımına ve soru çözümüne devam edileceği söylendi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
