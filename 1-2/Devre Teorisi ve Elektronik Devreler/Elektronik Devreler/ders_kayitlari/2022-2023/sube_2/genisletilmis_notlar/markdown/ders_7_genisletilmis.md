# Ders 7 Genişletilmiş Notu: Diyot: İdeal ve Gerçek Diyot Karakteristiği, p-n Eklemi ve Diyot Türleri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Diyotun tanımı ve devre gösterimi
- 2. İdeal diyot karakteristiği
- 3. Yarı iletkenler ve katkılama
- 4. p-n eklemi ve tükenme bölgesi
- 5. Doğru polarma
- 6. Ters polarma
- 7. Diyot akım denklemi ve üç çalışma durumu
- 8. Gerçek diyot karakteristiği
- 9. Zener diyot
- 10. Sıcaklık etkisi
- 11. Diyot direnci ve eşdeğer model
- 12. Kapasitans, toparlanma süresi ve veri sayfaları
- 13. Gösterimler, kılıflar ve diyot testi
- 14. LED'ler, diyot dizileri ve 7 segment göstergeler
- Dersin Toparlaması

## 1. Diyotun tanımı ve devre gösterimi

Ders, diyot konusunun p-n eklemi üzerinden yeniden ele alınmasıyla başlar. Hoca bu tekrarın gerekçesini şöyle açıklar: ileride görülecek transistör ve MOSFET yapılarının hepsi yarı iletkenlerin p-n eklemine (p-n junction) dayanır. p tipi ve n tipi yarı iletkenlerin bir araya gelirken oluşturduğu etki-tepki olaylarını anlamak bu yüzden önemlidir.

Diyot iki terminalli bir elemandır, yani iki bacağı vardır (ekrandan, 00:05:00). Elektronik elemanlarda "terminal" sözcüğü bacak bağlantısını ifade eder: direnç iki terminalli, transistör üç terminallidir; dört ya da altı terminalli yapılar da vardır. Diyotun devre sembolü bir üçgen ve üçgenin ucundaki dik çizgiden oluşur. Slaytta sembolün solunda $+$, sağında $-$, üstünde $V_D$, altında sağa doğru $I_D$ oku vardır:

```text
  +  o----|>|----o  -
          V_D
        --> I_D
```

Üçgenin bulunduğu taraf **anot**, çizginin bulunduğu taraf **katot** ucudur.

## 2. İdeal diyot karakteristiği

Diyot konusunda iki ayrı model vardır: ideal diyot ve gerçek (actual) diyot. Hoca önce ideal diyotun çalışma prensibini vurgular. Slayttaki ifade: "A diode ideally conducts in only one direction." (ekrandan, 00:05:00).

- Doğru polarmada ($+$ anotta, $-$ katotta) ideal diyot **kısa devre** gibidir. Akım $I_D$ yalnız dış devre tarafından sınırlanır (slaytta "limited by circuit").
- Ters polarmada ($-$ anotta, $+$ katotta) ideal diyot **açık devre** gibidir, $I_D = 0$.

Açık devre, sonsuz büyüklükte bir direnç demektir; kısa devre ise hiç direnç olmaması, akımın önünde engelleyici bir yapı bulunmamasıdır.

> **Hocanın vurgusu:** İdeal diyot doğru polarmada kısa devre, ters polarmada açık devredir. Aksi belirtilmedikçe sorularda diyot ideal kabul edilebilir; ideal olmayan diyot belirtilirse farklılıkları vardır.

### 2.1 Akım yönü

Hoca akım yönünü devre teorisindeki gösterimle bağlar. Bir direnç üzerinde $+$/$-$ polarite varsa akım $+$ uçtan $-$ uca doğru akar; bu, tüketiciler için geçerlidir. Üreteçlerde ise akım $+$ uçtan çıkar. Diyot da bir tüketicidir, yani enerjiyi soğuran bir elemandır. Bu yüzden doğru polarmada diyot üzerindeki akım, dirençte olduğu gibi $+$ uçtan $-$ uca doğru akar.

### 2.2 İletim ve kesim bölgeleri

"Diode Characteristics" slaytı iki bölgeyi yan yana verir (ekrandan, 00:10:00):

| | İletim bölgesi (Conduction Region) | Kesim bölgesi (Non-Conduction Region) |
|---|---|---|
| Diyot gerilimi | 0 V | Gerilimin tamamı diyotun üzerinde |
| Akım | Sonsuz (devre sınırlar) | 0 A |
| Direnç | $R_F = V_F / I_F$ | $R_R = V_R / I_R$ |
| Davranış | Kısa devre | Açık devre |

İdeal karakteristikte iletim bölgesi $I_D$ ekseni üzerinde dikey bir çizgidir: $V_D > 0$ olduğu anda akım sınırsız artar. Hoca bunu şöyle açıklar: kısa devrede direnç olmadığından ideal durumda akımın "sonsuz" olduğu söylenir. Doğru polarmadaki gerilim çok büyük bir akıma bölündüğünde $R_F$ sıfıra gider; bu yüzden diyot kısa devre gibi davranır.

Kesim bölgesinde karakteristik negatif $V_D$ ekseni üzerinde yatay bir çizgidir. Ters polarmada yalnız çok küçük bir akım (ileride sızıntı akımı denecek) oluşur; diyot üzerindeki gerilim bu çok küçük akıma bölündüğünde $R_R$ sonsuza gider, diyot açık devre gibi görünür. İdeal gösterimde $V_D < 0$ için $I_D = 0$ kabul edilir.

Slayta hoca anot ve katot uçlarını işaretler. Doğru polarma için anoda $+$, katoda $-$ uygulanmalıdır; hoca bunu "anot" ile "artı" sözcüklerinin ortak "A" harfiyle akılda tutmayı önerir. Bu çalışma biçimine ileri besleme (forward bias) da denir.

## 3. Yarı iletkenler ve katkılama

Diyotlarda kullanılan yarı iletken malzemeler genelde silisyum (Si), germanyum (Ge) ve galyum arsenittir (GaAs). Bu malzemelerin saf halde iletkenliği düşüktür; bir iletken kadar iyi iletmezler. Hoca, devre teorisinde malzemelerin direnç (rezistif) etkisi anlatılırken de bu konuya değinildiğini hatırlatır. Yarı iletkenlerin iletken hale gelmesi için katkı maddesi eklemek gerekir; bu işleme **katkılama (doping)** denir.

- Malzemeye elektron kazandıracak şekilde katkılama yapılırsa içindeki elektron sayısı artar. Bu malzemeye **n tipi** yarı iletken denir.
- Pozitif yüklerin (hollerin, İngilizcesi holes) fazla olduğu malzemeye **p tipi** yarı iletken denir.

Her iki tipte de iletkenlik, katkısız yarı iletkene göre "bir tık" artmıştır.

> **Ders sonrası not:** Hoca katkılamayı "elektron veya proton yüklenmesi ya da çekilmesi" diye anlattı ve bu malzemeleri yer yer "metal" diye andı. Doğrusu büyük olasılıkla şöyledir: katkılama, yarı iletken kristale az miktarda farklı değerlikli yabancı atom eklenmesidir (silisyum için n tipinde 5 değerlikli, örneğin fosfor; p tipinde 3 değerlikli, örneğin bor). Proton eklenmez; hol, elektron eksikliğinin oluşturduğu pozitif yük boşluğudur. Si, Ge ve GaAs metal değil yarı iletkendir.

### 3.1 p ve n tipini birleştirmenin amacı

İki tip malzemeyi yan yana getirerek p-n eklemi oluşturmanın amacı, akımı daha kontrol edilebilir kılan bir devre elemanı elde etmektir. Hoca tarihsel bir benzetme yapar: ENIAC gibi ilk büyük bilgisayarlarda kullanılan vakum tüpleri, bugün minicik gördüğümüz diyotların çok büyük karşılıklarıdır ve amaçları aynıdır: tek taraflı, kontrollü akım.

Dirençte bu özellik yoktur. Ayarlı dirençlerle (reostalarla) akımın büyüklüğü kontrol edilebilir ama yönü kontrol edilemez; direnç her iki yönde akım geçirir. Diyot ise tek yönde akım geçirme eğilimiyle öne çıkar. Hoca ileride görülecek transistörlerin de akımı kontrollü geçirdiğini belirtir.

## 4. p-n eklemi ve tükenme bölgesi

p tipi ve n tipi malzeme birleştirildiğinde iki taraf arasındaki dengesizlik nedeniyle hareketli yükler (mobile charges) yer değiştirir. "p-n Junctions" slaytındaki açıklama şöyledir (ekrandan, 00:15:00):

- Eklemde, n tipi taraftaki fazla iletim bandı elektronları p tipi taraftaki valans bandı hollerine çekilir.
- n tipi malzemedeki elektronlar eklemi geçerek p tipi malzemeye göç eder (elektron akışı).
- Bu göç, eklemin p tipi tarafında **negatif**, n tipi tarafında **pozitif** bir yük oluşturur.
- Sonuç, eklem çevresinde bir **tükenme bölgesi (depletion region)** oluşmasıdır.

Slayttaki çizimde soldaki gri bölge p, sağdaki mavi bölge n tipidir; ortada p tarafında $\ominus$, n tarafında $\oplus$ yüklerden oluşan dar bant "Depletion region" diye işaretlenmiştir.

Yük alışverişi denge sağlanana kadar sürer. Denge kurulunca eklemdeki bu bölge bir bariyer oluşturur; uzak köşelerdeki fazla yükler artık bariyeri geçemez. Hoca bu bölge için literatürde kullanılan diğer adları da sayar: space charge layer (uzay yükü katmanı), yük boşluğu bölgesi.

> **Ders sonrası not:** Hoca depletion region için Türkçe "doyum bölgesi / doyum katmanı" karşılığını kullandı. Yerleşik Türkçe karşılığı büyük olasılıkla "tükenme bölgesi" (ya da "fakirleşmiş bölge") terimidir; "doyum (saturation)" transistörlerde başka bir çalışma bölgesinin adıdır.

### 4.1 Potansiyel engeli

"pn Junctions (contd.)" slaytı: pozitif yükün bir yönde, negatif yükün diğer yönde yayılması (difüzyonu) bir yük dengesizliği üretir; bu da eklem boyunca bir **potansiyel engeli (potential barrier)** oluşturur (ekrandan, 00:20:00). Slayttaki grafikler:

- Üstte ayrık p tipi ve n tipi bloklar, altında birleşik yapı ve ortada kesikli çizgilerle gösterilen "Depletion layer".
- Yük–mesafe grafiği: tükenme katmanının p tarafında negatif, n tarafında pozitif bir basamak.
- Potansiyel–mesafe grafiği: p tarafında düşük, tükenme katmanında yükselen, n tarafında sabitlenen bir eğri; iki seviye arasındaki fark $V_b$ ile gösterilir.

Hoca bunu iki mıknatısa benzetir. Denge durumu iki malzemeyi fiziksel olarak ayırmaz; elektrik alanı anlamında bir dengeye kavuşturur, ama bunlar hâlâ fiziksel olarak ayrı iki malzemedir. Sol ve sağ taraf ayrı ayrı incelenirse eklemin bir yanında negatif, öbür yanında pozitif yük fazlası görülür. Bu potansiyel farkı ortadan kaldıracak seviyede bir dış gerilim verilirse bariyer kalkar. Bu gerilime diyot gerilimi, diyot iç gerilimi, eşik gerilimi ya da bariyer gerilimi gibi farklı adlar verilir.

### 4.2 Difüzyon ve sürüklenme akımları

Tükenme bölgesi oluşurken iki akım ortaya çıkar:

- **Difüzyon akımı:** Çoğunluk taşıyıcılarının (p tipinde holler, n tipinde elektronlar) karşı tarafa geçmesiyle oluşur.
- **Sürüklenme (drift) akımı:** Azınlık taşıyıcılarının (n tipinde holler, p tipinde elektronlar) oluşturduğu akımdır. Hoca "drift" için "kayan akım" demeyi dener ama Türkçesinin tam oturmadığını söyler.

Denge durumunda difüzyon ve sürüklenme akımları birbirine eşitlenir ve tükenme bölgesi kararlı hale gelir. Elde, devreye bağlı olmadan tutulan bir diyotta durum budur: tükenme bölgesi ilk başta oluşur ve öyle kalır.

## 5. Doğru polarma

Doğru polarmada (ileri besleme, forward bias) p tipi tarafa (anot) $+$, n tipi tarafa (katot) $-$ uygulanır. Hoca bunu slayttaki ters polarma çizimi üzerinde kutupları değiştirerek anlatır; slayta diyot sembolünü çizip p tipini A, n tipini K diye işaretler (ekrandan, 00:25:00).

- Kaynağın $+$ ucu p tipi taraftaki pozitif hareketli yükleri iter ve n tipine doğru zorlar; hoca bunu aynı kutupları birbirine yaklaştırılan iki mıknatısa benzetir.
- Kaynağın $-$ ucu n tipi taraftaki elektronları p tipine doğru zorlar.
- Tükenme bölgesindeki bariyer iki taraftan zorlanır; dengesi bozulur ve bölge daralır.
- Daralma bir noktadan sonra bariyerin tamamen ortadan kalkmasıyla sonuçlanır.

İdeal diyotta bu nokta, sıfırın üzerindeki herhangi bir pozitif gerilimdir; anoda 0,1 V ya da çok daha küçük bir gerilim verilse bile tükenme bölgesinin kalktığı kabul edilir. Gerçek diyotta ise durum böyle değildir: engelin kalkması için gereken gerilim malzemeye göre değişir. Silisyumda 0,7 V, galyum arsenitte 1,2 V, germanyumda 0,3 V civarındadır. Hoca bu değerlerin ortam sıcaklığından da etkilendiğini, sıcaklık yüksekse engelin daha düşük gerilimle aşılabildiğini ekler.

Hoca bu kısmı gerilim düşümü üzerinden de anlatır. Havada tutulan polarmasız bir diyotta tükenme bölgesi bir engel, yani rezistif bir etkidir; bu engelin gerilimi malzemeye göre (silisyumda 0,7 V, galyum arsenitte 1,2 V) değişir. Doğru polarma tükenme bölgesini azalttıkça diyot üzerindeki gerilim düşer. Uçlara eşik kadar gerilim verildiğinde tükenme bölgesi kalmaz, rezistif etki ortadan kalkar ve diyot tamamen iletime geçer; ideal modelde diyot artık kısa devredir.

## 6. Ters polarma

Ters polarmada katoda $+$, anoda $-$ uygulanır. "pn Junctions (contd.)" slaytındaki "Reverse Bias" çizimi bu durumu gösterir: soldaki P TYPE bölgesinde $\oplus$, sağdaki N TYPE bölgesinde $\ominus$ yükler, ortada çizgilerle ayrılmış tükenme bölgesi ve altta bir pil (ekrandan, 00:25:00, 00:30:00). Hoca slaytta p tarafındaki holleri ve tükenme bölgesini işaretler, pilin kutuplarını göstererek akış yönünü çizer.

- p tipi taraftaki pozitif hareketli yükler kaynağın $-$ ucuna, n tipi taraftaki elektronlar $+$ ucuna çekilir.
- Tükenme bölgesinin dengesi yine bozulur, ama bu kez dengeyi destekleyecek yükler de eklemden uzaklaştığı için bölge **genişler**.
- Tükenme bölgesi uygulanan ters gerilimle doğru orantılı olarak büyür; ters gerilim arttıkça bölge daha da genişler.
- Bu bölgeden akım geçmez. Yalnız bölgedeki yüklerin kendi içinde oluşturduğu çok küçük bir iç akım vardır: **sızıntı akımı (leakage current)**. Çoğu uygulamada göz ardı edilir.

Ters polarmada diyot üzerinde yüksek bir direnç etkisi olduğundan, akım çok az da olsa uygulanan gerilim diyotun üzerinde birikir; çünkü iletim olmaz.

> **Ders sonrası not:** Hoca örnek olarak "5 V ters polarma verirsek diyotun üzerindeki gerilim 5,7 V'a kadar çıkar" dedi. Doğrusu büyük olasılıkla şöyledir: ters polarmada diyot açık devre gibi davrandığı için (slayttaki "All of the voltage is across the diode" ifadesi), uygulanan 5 V'luk ters gerilimin tamamı, yani 5 V diyotun üzerine düşer; eşik gerilimi bu değere eklenmez.

> **Hocanın vurgusu:** Tükenme bölgesinin doğru polarmada daralıp kaybolması, ters polarmada genişlemesi bu dersin en önemli kısmıdır. Difüzyon ve sürüklenme akımlarının ayrıntısına girmeye çok gerek yoktur.

## 7. Diyot akım denklemi ve üç çalışma durumu

"Forward and reverse currents" slaytı p-n eklemi akımını yaklaşık olarak şöyle verir (ekrandan, 00:35:00):

$$I = I_s\left(\exp\frac{eV}{\eta kT} - 1\right)$$

Burada $I$ akım, $e$ elektron yükü, $V$ uygulanan gerilim, $k$ Boltzmann sabiti, $T$ mutlak sıcaklık ve $\eta$ (Yunan harfi eta) eklem malzemesine bağlı, 1 ile 2 arasında bir sabittir. Çoğu amaç için $\eta = 1$ alınabilir. Hoca, denklemde $T$'nin paydada olduğuna dikkat çeker: diyot yapısında sıcaklıkla ilgili ters orantılı bir etki vardır.

> **Ek bilgi (derste anlatılmadı):** $kT/e$ oranına ısıl gerilim ($V_T$) denir. Oda sıcaklığında ($T \approx 300$ K) $V_T \approx 25{,}9$ mV'tur (python ile hesaplandı: $1{,}380649\times10^{-23} \cdot 300 / 1{,}602176634\times10^{-19} \approx 0{,}02585$ V). Bu yüzden doğru polarmada gerilim birkaç $V_T$ değerini aşınca üstel terim çok büyür ve "$-1$" ihmal edilebilir; ters polarmada ise üstel terim sıfıra gider ve $I \approx -I_s$ olur.

Diyotun çalışması üç durumda incelenir:

- **Polarmasız (no bias, izole durum):** Akım geçmez, uçlarda gerilim yoktur. Tükenme bölgesi yalnız malzemenin kendi iç yapısından oluşur. Hoca bu durumun malzemenin eşik gerilimini öğrenmek için kullanılabileceğini söyler. Ölçü aletiyle bir yönde ölçüldüğünde çok yüksek, öbür yönde çok düşük direnç okunur; diyotun sağlam olup olmadığı bu şekilde anlaşılabilir.
- **Ters polarma:** Katoda $+$, anoda $-$ bağlanır; denge ters yönde bozulur, tükenme bölgesi genişler, uygulanan gerilim diyot üzerinde birikir.
- **Doğru polarma:** Tükenme bölgesi azalır ve bir noktadan sonra tamamen kaybolur. Diyot üzerinde çok küçük bir gerilim düşümü kalır, direnç etkisi olmadığından akım iletilir.

## 8. Gerçek diyot karakteristiği

"Actual Diode Characteristics" slaytı, ticari bir diyotun karakteristiğini denklemle (Eq. 1.4) hesaplanan eğriyle birlikte verir (ekrandan, 00:40:00). Slayttaki notlar: polarmasız, ters polarma ve doğru polarma bölgelerine dikkat edin; her bölgenin ölçeğinin farklı olduğuna dikkat edin.

- Yatay eksen $V_D$ (V): sağda 0,3, 0,5, 0,7, 1; solda $-10$, $-20$, $-30$, $-40$.
- Dikey eksen $I_D$: pozitif tarafta 1-20 mA, negatif tarafta $-0{,}1$ ile $-0{,}4$ $\mu$A.
- Doğru polarma bölgesi ($V_D > 0$ V, $I_D > 0$ mA): denklem eğrisi daha önce, ticari diyot eğrisi yaklaşık 0,7 V civarında dikleşir.
- Polarmasız nokta: $V_D = 0$ V, $I_D = 0$ mA.
- Ters polarma bölgesi ($V_D < 0$ V, $I_D = -I_s$): akım $\mu$A ölçeğinde sabit ve çok küçüktür.

Hoca ideal diyotla farkı şöyle özetler: ideal diyotta sıfırın üstündeki her gerilimde tükenme bölgesi kalkar ve akım maksimum olur. Gerçek diyotta ise sıfırın hemen üstündeki 0,1, 0,2, 0,5 V gibi değerlerde tükenme bölgesi malzemenin iç yapısı nedeniyle kaldırılamaz; germanyum için 0,3, silisyum için 0,7, galyum arsenit için 1,2 V'luk eşik aşılmalıdır. Eşik aşıldıktan sonra akım yine hızla artar. Ters yönde de ideal diyottaki gibi sıfır akım yoktur; tükenme bölgesi ne kadar açılırsa açılsın yaklaşık 0,1 $\mu$A mertebesinde bir sızıntı akımı görülür.

## 9. Zener diyot

Normal diyotun yanında ikinci bir tür olarak zener diyot anlatılır.

- İleri yönde normal (ideal olmayan) diyottan farkı yoktur: malzemeye göre 0,3, 0,7 ya da 1,2 V'luk eşik aşıldığında tükenme bölgesi kalkar ve akım geçer.
- Ters yönde belirli bir gerilime kadar, yani **zener gerilimi** $V_Z$'ye kadar normal diyot gibi yalnız sızıntı akımı akar.
- Ters gerilim $V_Z$'yi aşınca diyot ters yönde birden akım geçirmeye başlar. Bu bölgeye **zener bölgesi** denir.

Hoca örnek olarak zener gerilimi 50 V olan bir diyotun 50 V'un üstündeki ters gerilimde akım geçirdiğini söyler. Bu özellik, örneğin fabrikalarda çok yüksek ters gerilimin kontrol edilmesi gereken durumlarda işe yarar.

Dersin sonuna doğru zener tekrar ele alınır. Sembolü normal diyot sembolüne benzer, üzerinde $V_Z$ yazar. Anottan katoda doğru polarmada diyot gibi çalışır. Katoda $+$, anoda $-$ verildiğinde $V_Z$ geçilene kadar kesimdedir ($I_Z = 0$), $V_Z$ geçilince ters yönde $I_Z$ akmaya başlar. Zener gerilimleri genellikle 1,8 V ile 200 V arasındadır.

## 10. Sıcaklık etkisi

Sıcaklık diyot karakteristiğini değiştirir:

- Sıcaklık artınca diyota daha fazla enerji yüklenir ve doğru polarmadaki eşik gerilimi düşer. Hoca örneği: 25 °C'de 1,2 V gereken bir diyotta 50 °C'de bu değer 1,1 V civarına inebilir. Çünkü sıcaklık tükenme bölgesindeki enerjiyi artırır ve dengede kalan bariyer küçülür.
- Sıcaklık artınca ters yöndeki akım (sızıntı akımı) da artar.
- Eşiği zaten 0,3 V olan germanyum sıcaklığa daha hassastır.

<!-- BELİRSİZ: Hocanın verdiği 25 °C → 50 °C için 1,2 V → 1,1 V değerleri "belki" diye söylenmiş temsili bir örnektir; slaytta karşılığı görülmedi. -->

## 11. Diyot direnci ve eşdeğer model

### 11.1 DC (statik) direnç

Diyotta bir direnç etkisi vardır: eklemdeki bariyer tam bir direnç olmasa da akımın önünü keser. "DC (Static) Resistance" slaytı (ekrandan, 00:45:00): belirli bir DC gerilim $V_D$ uygulandığında diyotun belirli bir akımı $I_D$ ve belirli bir direnci $R_D$ vardır:

$$R_D = \frac{V_D}{I_D}$$

Slayttaki grafikte karakteristik eğrisi üzerinde bir nokta seçilmiş, bu noktadan eksenlere $V_D$ ve $I_D$ değerleri indirilmiştir. Hoca bunu Ohm kanununa benzetir: o anki anot-katot gerilimi, ona karşılık gelen akıma bölünerek diyotun o noktadaki rezistif etkisi bulunur.

### 11.2 AC direnç

AC'de gerilim sürekli değiştiği için direnç genelde iki nokta üzerinden bulunur: karakteristik üzerindeki iki gerilim değeri arasındaki farkın, bu noktalardaki akım farkına oranı AC direnci verir.

> **Ek bilgi (derste anlatılmadı):** Bu orana dinamik ya da AC direnç denir ve $r_d = \Delta V_d / \Delta I_d$ biçiminde yazılır. Karakteristik doğru polarmada dikleştikçe aynı gerilim farkına daha büyük akım farkı karşılık geldiğinden $r_d$ küçülür.

### 11.3 Eşdeğer model

Devrelerde diyot doğrudan sembolüyle kullanılır, ama modellemek istendiğinde ideal diyotun yanına iki eleman eklenir:

```text
  Anot o----[ideal diyot]----( - V_esik + )----[ R ]----o Katot
```

- Eşik gerilimi kadar (0,3 / 0,7 / 1,2 V) bir gerilim kaynağı, doğru polarmaya karşı koyacak yönde (hocanın ifadesiyle "ters batarya").
- Değeri DC direnç hesabıyla bulunabilen seri bir direnç.

Doğru polarmada aslında bu ters yönlü kaynağın gerilimi aşılmaya çalışılır. Örneğin silisyum diyota 0,8 V doğru polarma uygulandığında 0,7 V'luk engel aşılır ve devre bağlantılı bir devre gibi davranır. İdeal diyot kısmı için kural aynıdır: $V_D > 0$ ise akım akar (kısa devre), $V_D < 0$ ise $I_D = 0$.

## 12. Kapasitans, toparlanma süresi ve veri sayfaları

**Kapasitans.** Tükenme bölgesinde yük tutulduğu için diyot kapasitans etkisi de gösterir. Hocaya göre doğru polarmada bu etki artar; ters polarmada ise diyot yalıtkan duruma doğru geçtiğinden azalır.

> **Ek bilgi (derste anlatılmadı):** Bu davranış büyük olasılıkla iki ayrı kapasitansla açıklanır: ters polarmada baskın olan geçiş (tükenme) kapasitansı, tükenme bölgesi genişledikçe küçülür; doğru polarmada ise taşıyıcı birikmesinden kaynaklanan difüzyon kapasitansı baskındır ve akımla birlikte büyür.

**Ters toparlanma süresi (recovery time).** Doğru polarmadaki bir diyota birden ters gerilim verilirse (anoda negatif, katoda pozitif) diyotun hemen kesime geçmesi beklenir. Kesime geçtikten sonra yeniden doğru polarma uygulansa bile diyot hemen iletime girmez, bir süre daha kesimde kalır. Bu süre çok kısadır; önemli olan böyle bir toparlanma süresinin var olduğunu bilmektir.

**Veri sayfaları (datasheet).** Her diyot türünün bir veri kataloğu vardır. Bu kataloglarda şu tür bilgiler bulunur:

- Sıcaklığa göre ileri gerilimin (forward voltage) nasıl değiştiği; sıcaklık arttıkça eşik geriliminin nasıl düştüğü.
- Belirli sıcaklıklarda ileri yön akımı; eşik aşıldıktan sonra akımın hangi seviyede geçtiği.
- Ters akım bilgileri.
- Tersten doğru polarmaya geçişteki toparlanma süresi.
- Çalışma sıcaklığı aralığı.

Hoca bunu sensörlerin veri sayfalarına benzetir: diyotun karakteristiği de veri sayfasından öğrenilir.

## 13. Gösterimler, kılıflar ve diyot testi

"Diode Symbol and Packaging" slaytı (ekrandan, 00:50:00): p (anode) ve n (cathode) katmanlarından oluşan yapı, bunun diyot sembolüne karşılık gelişi ve çeşitli fiziksel kılıflar gösterilir. Kılıfların birinde katot ucu gövdedeki bir bantla, nokta ya da "K" harfiyle işaretlenir. Slayttaki notlar: anot A, katot K ile kısaltılır.

Hoca fiziksel diyotlarda gövdedeki siyah çizginin katot (eksi) ucunu, diğer tarafın anodu gösterdiğini; dolayısıyla $+$ beslemenin anot tarafına verilmesi gerektiğini söyler. LED, fotodiyot, fototransistör gibi farklı diyot çeşitlerinin farklı gösterimleri vardır; bunlar sensör amaçlı da kullanılabilir, örneğin üzerine ışık düştüğünde iletime geçen elemanlar da diyot mantığıyla çalışır.

### 13.1 Diyot testi

Diyotlar, örneğin çok yüksek ters gerilim verildiğinde yanabilir. Test için üç yol sayılır:

- Diyot test cihazları (diode checker): gerilim uygulayarak diyotun iletimini kontrol eder.
- Multimetre gibi basit ölçü aletleri.
- Eğri izleyiciler (curve tracer) ve osiloskop gibi eğri analizi yapan cihazlar; hoca bu kısmı geçer.

Multimetreyle test şöyle yapılır: multimetre içinde bir gerilim üretip akım gönderir ve direnci ölçer.

- $+$ prob anoda, $-$ (COM) prob katoda konursa diyot doğru polarlanır; üzerine düşen gerilim çok düşük olduğundan çok düşük bir direnç okunur.
- Problar ters çevrilirse (COM anoda, $+$ katoda) tükenme bölgesi genişler, akım geçmez ve çok yüksek bir direnç okunur. Bu, diyotun ters yönde iletmediğini gösterir.
- İki yönde de çok yüksek ya da iki yönde de çok düşük direnç okunuyorsa diyot bozulmuştur.

## 14. LED'ler, diyot dizileri ve 7 segment göstergeler

**LED'ler.** Devrelerdeki gösterge ışıkları da diyottur. Doğru polarmada üzerinden akım geçtiğinde ışık verirler. Hoca bunu, içinden akım geçtiğinde direnç etkisiyle parlayan ampule benzetir: LED'de de geçen akım bir parlama etkisiyle görselleşir.

**Diyot dizileri.** "Diode Arrays" slaytı: birden çok diyot bir tümleşik devre (IC) içinde paketlenebilir ve farklı birleşimler vardır (ekrandan, 00:55:00). Slaytta iki yapı gösterilir; her ikisinde de sekiz diyot vardır, uç numaraları 14, 1, 2, 3, 4, 8, 9, 10, 11'dir:

| Yapı | Ortak uç | Kontrol |
|---|---|---|
| Ortak anot (Common Anode) | Tüm anotlar 14 numaralı uca bağlı | Ortak uca $+$ verilir; katodu toprağa (GND) çekilen diyot iletir |
| Ortak katot (Common Cathode) | Tüm katotlar ortak uca bağlı | Ortak uç toprağa bağlanır; anoduna gerilim (örneğin 5 V ya da 10 V) verilen diyot iletir |

Hoca ortak anot yapısında örnek olarak 1, 4 ve 10 numaralı uçları işaretler: bu uçların katotları toprağa bağlanırsa yalnız bu diyotlar iletime geçer. Hepsi toprağa bağlanıp araya buton konulursa, butonuna basılan diyot çalışır. Yani ortak anotta katotlar, ortak katotta anotlar üzerinden kontrol yapılır.

> **Hocanın vurgusu:** Bu iki yapının mantığı birbirinin tersidir, buna dikkat edilmelidir.

**7 segment gösterge.** Bu dizilerin tipik kullanım yeri 7 segment göstergelerdir. Göstergenin her bir segmenti bir diyottur ve gösterge ortak anot ya da ortak katot yapıda olabilir. Ortak anotlu göstergede tüm segmentlere $+$ verilir; hoca, istenen segmentin durumunun katoduna verilen negatif (toprak) gerilimle belirlendiğini anlatır.

<!-- BELİRSİZ: Hoca ortak anotlu 7 segmentte "hangisini söndürmek istiyorsak ona katottan negatif vermemiz gerekir" dedi; bu, aynı dersteki dizi anlatımıyla (katodu toprağa çekilen diyot iletir, yani yanar) çelişiyor. Büyük olasılıkla katodu toprağa çekilen segment yanar. -->

## Dersin Toparlaması

Bu derste diyot, yapısından başlayarak ele alındı. İdeal diyot doğru polarmada kısa devre, ters polarmada açık devre olarak tanımlandı. Ardından bu davranışın fiziksel kaynağı p-n eklemi üzerinden açıklandı: n ve p tipi katkılı yarı iletkenler birleşince eklemde bir tükenme bölgesi ve potansiyel engeli oluşur; doğru polarma bu bölgeyi daraltıp yok eder, ters polarma genişletir. Gerçek diyotta iletim için malzemeye bağlı bir eşik gerilimi (Ge 0,3 V, Si 0,7 V, GaAs 1,2 V) gerekir ve ters yönde $\mu$A mertebesinde bir sızıntı akımı akar. Akım, $I = I_s(e^{eV/\eta kT} - 1)$ denklemiyle yaklaşık olarak verilir.

Dersin ikinci yarısında zener diyot, sıcaklık etkisi, DC ve AC direnç, ideal diyot + eşik kaynağı + seri dirençten oluşan eşdeğer model, kapasitans ve toparlanma süresi, veri sayfaları, kılıflar, multimetreyle diyot testi, LED'ler ve ortak anot / ortak katot diyot dizileri ile 7 segment göstergeler işlendi. Bir sonraki derste diyotun kullanıldığı kırpıcı (clipper) ve kenetleyici (clamper) devrelere geçileceği belirtildi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
