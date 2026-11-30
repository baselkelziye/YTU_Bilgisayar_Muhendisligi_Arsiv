# Ders 3 Genişletilmiş Notu: Sensörler, Eyleyiciler ve Laboratuvar Ölçü Aletleri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Elektronik devreler ve devre teorisi farkı
- 2. Dönüştürücü kavramı
- 3. Sensör performansını tanımlayan özellikler
- 4. Sensör türleri
- 5. Sensörün devreye bağlanması
- 6. Eyleyiciler
- 7. Laboratuvar ölçü aletleri
- Örnek Sorular
- Dersin Toparlaması

## 1. Elektronik devreler ve devre teorisi farkı

Ders, önceki haftada konuşulan analog ve dijital işaret, gürültü ve bozulma (distortion) kavramlarının kısa bir hatırlatmasıyla açılır. Hoca devre teorisi ile elektronik devreler arasındaki farkı yeniden vurgular. Devre teorisinde direnç, kondansatör ve bobin gibi pasif ve aktif devre elemanlarıyla kurulan devreler analiz edilir. Elektronik devreler dersinin ana konusu ise yarı iletken (semiconductor) yapıdaki elemanlardır; bunların en çok kullanılanları diyot ve transistördür, MOSFET de transistörün bir türü olarak ele alınır. Derste AC analize de giriş yapılır, ama ileri elektronik düzeyine girilmez.

Bu dersin konusu (ekrandan, 00:10:00) beş başlıktır: giriş, sensör performansının tanımlanması, sensörler, eyleyiciler (actuators) ve laboratuvar ölçü aletleri. Amaç, projelerde kullanılacak sensörlerin hangi parametrelerle tanımlandığını, nasıl çalıştığını, girişten aldıkları verinin elektronik tasarımda nasıl kullanılacağını ve çıkışta hangi eyleyicilerle bir iş yapılacağını görmektir. Hoca "eyleyici" kelimesi yerine ders boyunca İngilizce "actuator" kelimesini kullanacağını söyler.

## 2. Dönüştürücü kavramı

Sensörlerin de eyleyicilerin de ortak yapısı **dönüştürücüdür (transducer)**. Dönüştürücü, bir fiziksel niceliği başka bir fiziksel ya da elektriksel niceliğe çeviren devre elemanıdır. Hoca elektriğin de sonuçta fiziksel bir nicelik olduğunu hatırlatır.

Örneğin bir sıcaklık sensörü, ortamdaki sıcaklığı (fiziksel nicelik) sensörün türüne göre bir akıma ya da gerilime (elektriksel nicelik) çevirir. Gürültü (ses) sensörü de aynı mantıkla sesi elektriksel işarete çevirir. Eyleyici ise devrede işlenen elektriksel işareti dış dünyada bir etkiye dönüştürür: bir pervaneyi döndürmek, bir ışığı yakmak, bir motoru çalıştırmak ya da bir hoparlörden ses vermek gibi.

## 3. Sensör performansını tanımlayan özellikler

Aynı iş için çok sayıda sensör bulunur; hoca yalnız sıcaklık sensörlerinin bile onlarca, belki yüzlerce çeşidi olduğunu söyler. Bunların performansları ve kullanım yerleri farklıdır. Bu yüzden her sensör, kendisini tanımlayan karakteristik özelliklerle anlatılır. Bu özellikler sensörün **veri kataloğunda (datasheet)** yer alır. Hoca veri kataloğunu bir insanın kimlik kartına benzetir: sensörün kim olduğunu ve neler yapabildiğini gösteren belgedir. Örneğin bir arama motoruna "LM35 datasheet" yazıldığında üreticinin hazırladığı bir PDF bulunur ve range gibi özellikler oradan okunur.

Slayttaki ilk özellik listesi şöyledir (ekrandan, 00:15:00):

- **Range:** ölçülebilen en büyük ve en küçük değerler.
- **Resolution or discrimination:** ölçülen değerde ayırt edilebilen en küçük değişim.
- **Error:** ölçülen ve gerçek değerler arasındaki fark; rastgele hatalar (random errors) ve sistematik hatalar (systematic errors).
- **Accuracy, inaccuracy, uncertainty:** doğruluk, beklenen en büyük hatanın ölçüsüdür.

### 3.1 Range (çalışma aralığı)

Range, sensörün çalışma aralığıdır. Hoca bir fabrika örneği verir: ortam sıcaklığı zaten 100-150 °C'nin altına inmiyorsa ve 100 ile 200 °C arası ölçülmek isteniyorsa, bu aralıkta çalışan bir sensör seçilmelidir. Range uygulamadan uygulamaya değiştiği için sensör seçiminde bakılan ilk parametredir.

### 3.2 Resolution (çözünürlük)

Resolution ya da discrimination aynı anlamdadır: ölçümdeki en küçük adım, yani iki ölçüm arasında ayırt edilebilen en küçük değişim. Hoca bunun uygulamaya göre önemini iki örnekle anlatır. 100 °C ve üstünün ölçüldüğü bir fabrikada 100 °C ile 101 °C arasındaki farkın pek anlamı yoktur; orada kritik olan belki sıcaklığın 200 °C'yi geçmemesidir. Bu durumda çözünürlüğü çok yüksek bir sensör kullanmak yerine başka parametreler daha önemli olabilir. Oda sıcaklığı ölçülüyorsa ise (normalde 18-25 °C arası) aralığı daha dar ama çözünürlüğü daha yüksek bir sensör daha anlamlı olabilir.

### 3.3 Error (hata)

Her sensörün fiziksel olarak bir hata payı vardır. Aynı üretim bandından çıkan iki sensör bile aynı ortamda aynı çıkışı vermez. Hoca LM35 örneğiyle devam eder: banttan çıkan 100 sensörün hepsi aynı sıcaklıkta aynı gerilimi üretmez, aralarında bir sapma olur. Bu hata payının kabul edilebilir olması gerekir ve bu da uygulamaya bağlıdır. Oda sıcaklığında ±0,5 °C büyük bir sorun değildir; ama kritik bir fabrika ortamında ±0,1 °C gibi çok küçük bir hata payı istenebilir. Üretici çok sayıda sensör üzerinde yaptığı testlerden (örneğin ölçümlerin standart sapmasından) bulduğu hata payını veri kataloğunda belirtir.

### 3.4 Accuracy ve precision (doğruluk ve kesinlik)

Accuracy, inaccuracy ve uncertainty birbirini tanımlayan özelliklerdir. Accuracy'nin Türkçesi doğruluktur: sensör ortamdaki gerçek değeri ne ölçüde doğru veriyor? Slayttaki tanıma göre doğruluk, beklenen en büyük hatanın bir ölçüsüdür (ekrandan, 00:15:00).

Precision ise rastgele hataların, yani saçılmanın (scatter) azlığının ölçüsüdür (ekrandan, 00:20:00). Hoca bunun Türkçesi için "keskinlik" kelimesini kullanır (yaygın karşılığı kesinliktir). Precision, aynı sensörden farklı zamanlarda bağımsız olarak alınan okumaların birbirine ne kadar yakın olduğunu gösterir. Örneğin ortam sıcaklığı sabitken sensör bir anda 22, sonra 23, 21, 20, 24 okuyorsa kendi çıkışları arasında tutarsızlık vardır ve sensör kesin değildir (non-precision).

Slayttaki üç grafikte mavi artı gerçek değeri (actual value), X işaretleri aynı sensörden alınan okumaları (readings) gösterir:

| Grafik | Okumaların durumu | Kesinlik | Doğruluk |
|---|---|---|---|
| (a) | Dağınık, hiçbiri gerçek değerin üzerinde değil | Düşük | Düşük |
| (b) | Bir noktada toplanmış ama gerçek değerden uzak | Yüksek | Düşük |
| (c) | Gerçek değerin üzerinde toplanmış | Yüksek | Yüksek |

Hoca (b) durumunu şöyle yorumlar: tekrarlanan testlerde sensör hep kararlı biçimde aynı değeri veriyor, bu yüzden kesin bir sensördür; ama okumalar gerçek sıcaklıktan uzak olduğu için doğru bir sensör değildir. En çok istenen (c) durumudur; hoca bunun teoride mümkün olduğunu ama pratikte bu kadar iyi olmadığını ekler. Burada kastedilen aynı sensörün tekrarlanan ölçümleridir; farklı sensörler arasındaki fark ise hata (error) başlığına girer.

Hoca doğruluk ile hata arasındaki ilişkiyi ok atma benzetmesiyle anlatır: atılan okun hedefin merkezine (on ikiden vuruş noktasına) uzaklığı hatayı verir. Okların hep aynı yere gitmesi kesinliktir, ama bu durumda da hata olabilir.

> **Hocanın vurgusu:** Hatanın olmaması kesinliğin olması anlamına gelmez; kesinliğin olmaması da hatanın olmadığı anlamına gelmez. Bu ince fark iyi anlaşılmalıdır.

### 3.5 Linearity (doğrusallık)

Slayttaki tanıma göre doğrusallık, çıkışın düz çizgi (straight-line) cevabından en büyük sapmasıdır (ekrandan, 00:25:00). Doğrusallık elektronik tasarımda şu yüzden önemlidir: örneğin bir motorun hızı sıcaklıkla doğrusal artırılmak isteniyor, her iki derecede bir kademe artsın deniyor. Bu, $y = x + 2$ gibi doğrusal bir bağıntıdır ve kurulabilmesi için sensörden okunan değerlerin de doğrusal olması gerekir.

Pratikte hiçbir sensör tam doğrusal çıkış üretmez. Hoca bunun nedenlerine örnek olarak yüksek akımlarda dış etkilerin ve gürültünün daha etkili olmasını, düşük akımların ise gürültü içinde kaybolabilmesini gösterir. Sensörleri dış ortamın etkisinden korumak için kılıf kullanılır: LM35'in dışında plastik bir kılıf vardır; optik sensörlerin içi karanlık kalsın diye metal kılıfı bulunur. Yine de dış etkiler okumaları bir ölçüde etkiler.

Slayttaki grafik ("Linearity") şöyledir:

- Dikey eksen: sensör çıkışı (akım ya da gerilim olabilir).
- Yatay eksen: basınç.
- Kesikli kırmızı çizgi: en iyi uyan doğru (Best Fit Line).
- Düz siyah eğri: gerçek cevap (Actual). Düşük basınçta doğrunun biraz altında başlar, orta basınçlarda doğrunun üzerine çıkar, yüksek basınçta düzleşerek doğrunun altına iner ve ondan giderek uzaklaşır.

Bu tür karakteristik çalışmalar üretici tarafından yapılır ve veri kataloğunda "bu aralıkta şöyle kullanabilirsiniz" bilgisi olarak sunulur.

> **Ders sonrası not:** Hoca basıncın dağa çıkıldığında yükseldiğini söyledi; doğrusu, yükseklik arttıkça atmosfer basıncı azalır.

### 3.6 Sensitivity (duyarlılık)

Slayttaki tanıma göre duyarlılık, ölçülen nicelikteki belirli bir değişim için çıkışta oluşan değişimin ölçüsüdür (ekrandan, 00:25:00). Hoca bunu çözünürlükle ilişkilendirir ve yangın örneği verir: yangın algılandıktan sonra sensör çıkışının hemen değişmesi ve söndürme sisteminin çalıştırılması gerekir; bu yüzden duyarlı bir sensör kullanılmalıdır.

> **Ders sonrası not:** Hoca duyarlılığı çıkışın "ne kadar hızlı" değiştiği diye anlattı. Slayttaki tanım bir oran verir: giriş değişimi başına çıkış değişimi (örneğin °C başına mV). Sensörün bir değişime ne kadar çabuk tepki verdiği ise cevap süresi (response time) gibi ayrı bir özelliktir.

Hoca son olarak bu özelliklerin hepsinin her veri kataloğunda bulunmak zorunda olmadığını belirtir. Bazı sensörler için duyarlılık testi yapılmamış olabilir; bazısında doğrusallık vardır, bazısında yoktur. Bu bir standart değildir, ama bir sensörü tanımlayan karakteristikler genelde bunların bir bütünüdür.

## 4. Sensör türleri

Slayta göre bir malzemenin bir uyarıya cevap olarak değişen hemen her fiziksel özelliği bir sensör yapmak için kullanılabilir (ekrandan, 00:30:00). Yaygın sensörler şunlardır: dirençsel (resistive), endüktif (inductive), kapasitif (capacitive), piezoelektrik, fotodirençsel (photoresistive), elastik ve termal.

Hoca dirençsel sensörlerde ortamın fiziksel durumuna göre direncin değiştiğini, gerilim sabitse bunun akımın değişmesi anlamına geldiğini söyler. Endüktif ve kapasitif sensörler için devre teorisinden enerji depolayan elemanları hatırlatır: bobin enerjiyi akım üzerinden manyetik alanda, kondansatör gerilim üzerinden dielektrik malzemede saklar. Piezoelektrik sensörler basınçla, fotodirençsel sensörler ışıkla, elastik sensörler basınç ya da şekil değişimiyle, termal sensörler sıcaklıkla değişen çıkış üretir.

### 4.1 Sıcaklık sensörleri

**Dirençsel termometre.** İç yapısında bir tel vardır ve sıcaklıkla bu telin genleşmesi direncini değiştirir. Hoca devre teorisinden telin direncinin boyu ve kalınlığıyla ilişkisini hatırlatır: telin boyu uzarsa direnç artar, kalınlığı (kesiti) artarsa direnç azalır. Sıcaklıkla direnç değişince, sabit bir gerilim altında akım ya da ölçülen gerilim değişir ve fiziksel bir sıcaklık elektriksel bir işarete çevrilmiş olur. Bu sensörler genelde oldukça doğrusaldır. Ama hızlı geri besleme vermezler: ortam sıcaklığı değiştiğinde değişimin tele yansıması zaman alır, bu yüzden anlık değişimleri iyi ölçemezler.

> **Ek bilgi (derste anlatılmadı):** Bir telin direnci $R = \rho L / A$ ile verilir; $\rho$ özdirenç, $L$ uzunluk, $A$ kesit alanıdır. Metallerde özdirenç sıcaklıkla arttığı için dirençsel termometrelerde (örneğin platin RTD) direnç sıcaklıkla yaklaşık doğrusal artar.

**Termistör.** Hoca termistörün çok hızlı çıkış üretebildiğini ama doğrusal olmadığını, belirli bir seviyeden sonra çıkışın bozulduğunu söyler. İç yapısını diyot konusundan sonra anlatmanın daha uygun olacağını belirtir.

**pn eklemli sensör (LM35).** Slayttaki bilgiler şöyledir (ekrandan, 00:35:00):

- Diyot özelliklerine sahip yarı iletken bir elemandır (yarı iletkenler ve diyotlar ileride ele alınacaktır).
- Ucuz, doğrusal ve kullanımı kolaydır.
- Yarı iletken malzemenin doğası gereği sıcaklık aralığı sınırlıdır (belki -50 °C ile 150 °C).

Hoca LM35'in günlük hayatta pek çok uygulamada kullanıldığını, transistöre benzeyen üç bacaklı bir yapısı olduğunu ve çok ucuz olduğunu anlatır. Gövdedeki kodların baş ve son kısımlarının önemli olmadığını söyler.

> **Ek bilgi (derste anlatılmadı):** LM35 tek bir transistör değil, transistör tabanlı bir tümleşik devre sıcaklık sensörüdür. Datasheet'e göre çıkış gerilimi büyük olasılıkla santigrat derece başına yaklaşık 10 mV doğrusal olarak artar; bu, onun duyarlılık değeridir.

### 4.2 Işık sensörleri

**Fotovoltaik hücre ve fotodiyot.** Metal bir gövde içindeki yapı, gelen ışıktan en iyi biçimde yararlanacak şekilde tasarlanmıştır; güneş hücresi (solar cell) bunun bir örneğidir. Işıkla birlikte bir gerilim oluşur ve bu gerilim elektrik akımı kontrolü için kullanılır. Bu elemanlara fotodiyot da denir; projelerde çok kullanılırlar ve çok hızlı cevap verirler. Sakıncaları doğrusal olmamalarıdır: ışık şiddeti arttıkça çıkış aynı oranda artmaz, bir noktadan sonra daha çok ışık daha yüksek akım anlamına gelmez.

**Fotoiletken eleman (LDR).** Hoca fotoiletken elemanı fotovoltaiğin "kondansatör tabanlı" türü olarak anlatır: ışık geldiğinde bir enerjilenme olur, bu da bir kondansatörü şarj eder ve farklı seviyelerde akım üretir. LDR'nin çok kullanılan ama sorunlu bir sensör olduğunu da ekler.

> **Ders sonrası not:** Fotoiletken eleman (LDR, ışığa bağımlı direnç) kondansatör tabanlı değildir; ışık şiddeti arttıkça yarı iletken malzemenin iletkenliği artar, yani direnci azalır. Slayttaki "photoresistive" sınıfı da budur.

### 4.3 Gerinim ölçer (strain gauge)

Gerinim ölçer, kuvvet ya da basınç algılayan bir sensördür. Çekilme, gerilme ya da büzülme sonucunda direnci değişir; direnç değişince akım ya da gerilim değişir ve ölçüm yapılır. Hoca araçlardaki emniyet kemeri uyarısını örnek verir: ön koltuğun altında bir basınç sensörü bulunur, böylece birinin oturduğu anlaşılır ve kemer takılmamışsa uyarı sesi çalar. Koltuğa 10 kg kadar bir yük konsa bile uyarı çalabilir, çünkü yük de sensörü etkinleştirir.

> **Ders sonrası not:** Hoca gerinim ölçerde çekilme ya da büzülmenin manyetik alanı değiştirdiğini söyledi. Gerinim ölçerin direnci, iletken izin boyunun ve kesitinin şekil değişimiyle değişmesinden dolayı değişir; manyetik alan rol oynamaz.

### 4.4 Anahtarlar ve opto-switch'ler

İlk örnek mekanik anahtarlardır. Sınır anahtarında (limit switch) bir hareket parçası belirli bir noktaya kadar gelince arka taraftaki açma-kapama kısmını çalıştırır. Bas-bırak (push-release) türü anahtarlar basılı tutulduğu sürece iletir, el çekilince kendiliğinden eski konumuna döner.

Opto-switch'lerde iki nokta arasında sürekli bir ışık vardır ve bu ışığın kesilmesi anahtarlama sayılır. Slayta göre opto-switch, tek bir birim içinde bir ışık kaynağı ve bir ışık sensöründen oluşur; yaygın iki biçimi yansımalı (reflective) ve yarıklı (slotted) tiplerdir (ekrandan, 00:40:00).

- **Yansımalı opto-switch:** kaynak ile sensör yan yanadır. Kaynak karşıdaki yüzeye (örneğin bir duvara) kızılötesi ışık gönderir, yansıyan ışık sensöre döner. Arada biri geçip ışığı kestiğinde sensörün çıkışı kesilir ve bir sayım yapılır.
- **Yarıklı opto-switch:** kaynak ile sensör karşılıklıdır ve aralarında bir boşluk vardır. Boşluğa bir cisim (örneğin bir kâğıt) girince ışık sensöre ulaşmaz ve çıkış bir sayım üretir.

Bu sensörler izinsiz girişe karşı alarm sistemlerinde, bir kapıdan geçen insan ya da müşteri sayısının sayıldığı uygulamalarda kullanılır.

### 4.5 Konum kodlayıcılar (encoder) ve sayma teknikleri

**Mutlak konum kodlayıcı.** Hoca altta siyah çizgilerden oluşan bir şerit, üstte dört sensör bulunan bir yapı anlatır. Sensörler çizgilerin uzunluğundan bir anlam çıkarır; hoca bunu Mors alfabesindeki kısa ve uzun işaretlerin okunmasına benzetir. Her bir sensör bir fotodiyottur.

**Yön algılama.** İki fotodiyot (sensör 1 ve sensör 2) ve altta çizgili bir şerit düşünülür. Amaç bir motorun ya da tekerin hangi yöne döndüğünü bulmaktır. Önce sensör 1, sonra sensör 2 algılıyorsa hareket soldan sağadır; önce sensör 2, sonra sensör 1 algılıyorsa hareket sağdan soladır. Böylece tekerin öne mi arkaya mı döndüğü anlaşılır.

**Delikli çark.** Kaynak ile sensör arasına üzerinde boşluklar bulunan bir çark konursa, ışık boşluklardan geçer, çarkın dolu kısımları ise ışığı keser. Sayılan geçişlerden çarkın konumu bilinir. Hoca bunun robot kollarındaki önemini anlatır: robot kol masadaki bir nesneyi alacaksa masanın konumu tanımlıdır ve kol oraya kadar inmelidir. Yer değiştirme (displacement) doğru sayılmazsa kol fazladan hareket eder, masaya çarpar ve ucundaki tutucu kırılabilir. Bu yüzden yer değiştirme sensörleri robot kollarında kullanılır.

Slayttaki "diğer sayma teknikleri" iki örnek gösterir (ekrandan, 00:45:00):

- **Endüktif sensör:** ferromanyetik bir dişli çark döner; yanında N ve S kutuplu bir mıknatıs üzerine sarılmış bobinden oluşan bir yakınlık algılayıcısı (proximity detector) vardır. Her diş algılayıcının önünden geçtikçe bir sayım oluşur.
- **Opto-switch sensör:** kenarında eşit aralıklı delikler bulunan bir disk döner; diskin kenarı yarıklı bir opto-switch'in içinden geçer. Her delik bir sayım üretir.

Hoca endüktif sensörü anlatırken PID (oransal-integral-türev) kontrolden de söz eder. İnsan masadan bir şey alırken eli önce hızlı hareket eder, masaya yaklaşınca yavaşlar ve daha hassas bir harekete geçer. Benzer biçimde kontrol sisteminde çark başta hızlı döner, sonra enerji kademeli olarak azaltılarak yavaşlatılır ve konum daha hassas biçimde ayarlanır.

> **Ders sonrası not:** Slayttaki endüktif sensörün çalışma ilkesi sayma üzerinedir: dişler bobinin önünden geçerken manyetik akı değişir ve bobinde darbeler oluşur. Hocanın anlattığı yavaşlayarak hassas konumlama ise sensörün değil, bu sayımları kullanan kontrol sisteminin (örneğin PID kontrolün) işidir.

### 4.6 Hareket sensörleri

Hareketten kastedilen esas olarak hız ve ivmedir. Bazı sensörler hızı doğrudan verebilir. Delikli çark örneğinde delikler arası uzaklık bilindiği için saniyedeki sayım sayısından hız bulunur.

Hocanın örneği: delikler arası uzaklık 2 mm, saniyede 100 sayım.

$$v = 2\ \text{mm} \times 100\ \text{s}^{-1} = 200\ \text{mm/s}$$

Yani hız, sayım frekansına bağlı olarak hesaplanabilir. İvme de bir kütleye uygulanan kuvvetle ilişkilidir ve ivme ölçen sensörlerle hesaplanabilir.

### 4.7 Ses sensörleri

Mikrofonlar ses işaretlerini elektriksel işarete çevirir. Hoca önceki haftada anlatılan gürültü (noise) ve bozulmanın (distortion) bütün sensörlerde görüldüğünü, ama mikrofon verilerinde en çok görülen iki etki olduğunu söyler. Gürültü simetrik değildir, rastgele oluşur ve bu yüzden ele alınması daha zordur. Bozulma ise mikrofonun donanımındaki bir sorundan kaynaklanabilir.

## 5. Sensörün devreye bağlanması

### 5.1 Dirençsel sensör ve gerilim bölücü

Slayta göre dirençsel elemanlar çok basit biçimde kullanılabilir (ekrandan, 00:50:00). Örneğin bir potansiyometrenin dış uçlarına sabit bir gerilim uygulanırsa üçüncü uçtaki gerilim doğrudan konumla ilişkilidir. Direnci ölçülen nicelikle değişen bir eleman, bir gerilim bölücüyle gerilim işaretine çevrilebilir. Slayttaki devre şöyledir:

- Üst uç: $V$ beslemesi.
- $V$ ile çıkış düğümü arasında sabit direnç $R_1$.
- Çıkış düğümünden $V_o$ alınır.
- Çıkış düğümü ile $0\ \text{V}$ arasında sensör, değişken direnç $R_s$ olarak gösterilmiştir.

Slayt bu düzenlemenin çıkışının direnç değişimiyle doğrusal ilişkili **olmadığını** da belirtir.

Hoca gerilim bölücüyü tahtada sayısal bir örnekle hatırlatır (ekrandan, 00:50:00):

- Verilen: 10 V kaynak, 5 Ω direnç.
- Yalnız 5 Ω bağlıyken: $I = 10 / 5 = 2$ A.
- Seriye 5 Ω'luk ikinci bir direnç (sensör) eklenince: $I = 10 / (5 + 5) = 1$ A.

Buradaki ikinci direncin yerinde sensör vardır; sensör bir ayarlı direnç (reosta) gibi davranır. Sensörün direnci sıfırsa o kısım kısa devre gibidir; dirençsel bir sensör direnç oluşturdukça akım azalır. Hoca, benzetim yazılımında dirençsel bir sensör kullanılacaksa devre şemasında sensörün yerine ayarlı direnç konabileceğini, çünkü mantığın aynı olduğunu söyler.

> **Ek bilgi (derste anlatılmadı):** Slayttaki devrede çıkış $V_o = V \cdot \dfrac{R_s}{R_1 + R_s}$ olur. $R_s$ paydada da bulunduğu için $V_o$, $R_s$ ile doğrusal değişmez; slayttaki "doğrusal değildir" uyarısı bu yüzdendir.

### 5.2 Anahtarın gerilim bölücü olarak çalışması

Anahtarlar da aynı mantıkla kullanılır. Anahtar bir dirençle besleme arasına ve çıkış ile toprak arasına yerleştirildiğinde, anahtar açıkken $V_o = V$ olur. Anahtar kapatılınca çıkış kısa devre üzerinden toprağa bağlanır ve $V_o = 0$ olur. Yani anahtarın açık ya da kapalı olmasının denetimi de bir gerilim bölücü gibi çalışır.

Gerçek bir anahtar teorideki gibi kesin biçimde açılıp kapanmaz; temas anında birkaç kez açılıp kapanarak sıçrama (bouncing) yapar. Bunu gidermek için yazılımsal ve donanımsal yöntemler vardır; hoca bunlara ileride değinileceğini söyler.

## 6. Eyleyiciler

Eyleyiciler de birer dönüştürücüdür ve bir fiziksel niceliği başka bir fiziksel niceliğe çevirir: elektriği ısıya, ışığa, harekete ya da sese çevirmek gibi.

### 6.1 Isıtıcılar ve ışık kaynakları

**Dirençsel ısıtıcılar.** Eski elektrikli ısıtıcılarda prize takınca ısınmayı sağlayan, içlerindeki direncin (resistive heater) etkisidir. Bunlar yüksek güç kullanan eyleyicilerdir.

**Işık kaynakları.** Hoca sarı ışık veren akkor lambayı örnek verir: içinden geçen bir tel ısınarak ışık verir; bu lambalar uzun süre yanınca çok ısınır. Floresan lambalar da hocaya göre benzer mantıkla çalışır ama içlerindeki gaz nedeniyle o kadar ısınmaz. LED (Light Emitting Diode) ve sıvı kristal ekranlar (LCD) da ışıkla ilgili eyleyici örnekleridir.

> **Ders sonrası not:** Hoca floresan lambanın ve LED'in de içlerindeki bir direncin ısınmasıyla ışık verdiğini söyledi. Isınmayla ışık veren yalnız akkor (flamanlı) lambadır. Floresan lambada gaz içindeki elektrik deşarjının ürettiği morötesi ışık, tüpün iç yüzeyindeki fosfor kaplamada görünür ışığa dönüşür; LED ise ışığı yarı iletken eklemde elektron-boşluk birleşmesiyle üretir.

**Fiber optik iletişim.** Telefon hattı gibi uygulamalarda bir elektrik işareti ışığa çevrilerek cam fiber optik kablolarla çok uzak mesafelere gönderilir; bu da güncel bir eyleyici örneğidir.

### 6.2 Solenoidler ve ölçü aletleri

Solenoid, gerilim uygulandığı sürece manyetik alanın etkisiyle bir çekirdeği (mıknatısı) içeride tutar. Gerilim kesilince çekirdek bırakılır. Yani gerilimle manyetik olarak bir şeyin kontrol edildiği bir yapıdır.

Hoca eski, ibreli ölçü aletlerinin içinde de bu tür bir mekanizma bulunduğunu, bugün aletlerin büyük ölçüde dijitalleştiğini söyler. Slayttaki bilgiler (ekrandan, 00:55:00):

- **Hareketli demirli (moving-iron) alet:** aslında yay eklenmiş döner bir solenoiddir; DC ya da AC ölçebilir.
- **Hareketli bobinli (moving-coil) alet:** en yaygın türdür; ibrenin sapması akımın ortalama değeriyle orantılıdır; tam skala sapması tipik olarak 50 µA ile 1 mA arasındadır.

### 6.3 Motorlar

Motorlar en bilinen eyleyicilerdir. AC motorlar yüksek güç uygulamalarında, DC motorlar daha düşük güçlerde kullanılır; konum kontrolü gereken uygulamalarda step motorlar ve DC motorlar öne çıkar. Hoca önceki haftadaki AC-DC karşılaştırmasını hatırlatır: AC uzak mesafelere daha az kayıpla iletilebilir; DC'nin uzak mesafeye taşınması daha maliyetlidir, ama denetimi kolaydır ve düşük güçlü cihazlarda uygundur.

### 6.4 Step motorlar

Step motor DC motora benzer ama adım adım (step by step) çalışır. İçinde manyetik alanla dönen bir rotor vardır; motorun dönmesi rotorun dönmesidir. Stator üzerinde sargı katmanları (A, B, C) bulunur. A sargısının bir ucuna artı, öbür ucuna eksi verildiğinde mıknatıs özellikli rotor A'nın yönünde durur. Sonra B sürülünce rotor B'ye döner. A, B, C, A, B, C diye sırayla sürüldüğünde motor adım adım döner.

Slayttaki akım dalga biçimleri şöyledir (ekrandan, 01:00:00):

- Üst grup (Clockwise rotation, saat yönünde): A, B, C sargılarına sırayla birer darbe verilir, darbeler zaman ekseninde A → B → C → A ... sırasıyla birbirini izler.
- Alt grup (Counter-clockwise rotation, saat yönünün tersine): darbe sırası C → B → A → C ... olur.

Hocanın sayısal örneği: saniyede 100 tetikleme yapabilen bir step motor 10 saniyede $100 \times 10 = 1000$ tetikleme yapar, yani 1000 farklı adıma geçer. Üç sargılı yapıda bu $1000 / 3 \approx 333$ tam A-B-C döngüsüne karşılık gelir. Hoca buradan asıl çıkarılacak sonucun şu olduğunu söyler: A, B, C arasındaki geçiş hızı motorun ne kadar hızlı döneceğini belirler. Sargı (adım) sayısı arttırılırsa (örneğin A'dan G'ye kadar) her adım daha küçük bir açı olur ve motor daha hassas döner; az adımlı motor ise daha az hassas ama hızlıdır.

> **Ders sonrası not:** Hoca 1000 adımı "333 tur" olarak da ifade etti; bu ancak her A-B-C döngüsünün bir tam tura karşılık geldiği basit modelde doğrudur. Gerçek bir motorun tur sayısı adım açısına bağlıdır: tur sayısı = adım sayısı × adım açısı / 360°. Hocanın sonradan söylediği gibi her adım 30° ise 1000 adım $1000 \times 30 / 360 \approx 83$ tur eder.

Step motorlar robotik uygulamalarda çok kullanılır, çünkü konum kontrolü sağlar. Örneğin sargılar A, B, C, A, B sırasıyla sürülüp durdurulursa rotorun hangi açıda olduğu bilinir. Robotun ucunda bir kaşık olduğu düşünülürse, adım büyüklüğü biliniyorsa kaşığın 45°, 70° ya da 90° gibi hangi konumda olduğu hesaplanabilir.

### 6.5 Ses eyleyicileri

Hoparlörler ve ultrasonik vericiler de eyleyicidir; hoca bunları yalnız adlarıyla geçer.

## 7. Laboratuvar ölçü aletleri

Laboratuvarda kullanılan ölçü aletleri analog ya da dijital olabilir, ama osiloskopta analog türler artık pek kullanılmaz. Ders kapsamındaki aletler dijital osiloskop ve dijital multimetredir.

Multimetrelerin adları ölçtükleri büyüklüğe göre değişir:

- Yalnız gerilim ölçen: voltmetre.
- Akım ölçen: ampermetre.
- İkisini birden ölçen: avometre.
- Direnç dahil hepsini ölçen: multimetre.

### 7.1 Dijital osiloskop

> **Hocanın vurgusu:** Osiloskop bir kaynak değil, ölçü aletidir. Devrenin gerilimini artırmak istendiğinde osiloskopun düğmesine uzanılmaz. Ekranda görünen işaret devreye başka bir kaynaktan verilmiştir; osiloskop yalnız o kaynağın devrede oluşturduğu işareti ölçer.

Slayttaki örnek dijital osiloskop ekranında şunlar okunur (ekrandan, 01:05:00): dikey ayar CH1 200 mV (kare başına), yatay ayar M 100 µs (kare başına); ölçümler: tepeden tepeye 1,09 V, periyot 167,0 µs, döngü RMS değeri 377 mV, frekans 5,988 kHz. Hoca ön paneldeki VOLTS/DIV ve SEC/DIV düğmelerini işaretler.

**Volts/div.** Bu düğme yalnız gerilim ekseninin (dikey eksen) ölçeğini değiştirir. Örnek ekranda her kare 200 mV'tur. Bir işaret iki kare yüksekliğindeyse

$$2 \times 200\ \text{mV} = 400\ \text{mV}$$

olarak okunur. Ölçek değiştirildiğinde işaret ekranda farklı büyüklükte görünür (örneğin bir kareye sığar), ama okunan değer yine 400 mV'tur; devredeki gerilim değişmemiştir, yalnız ekranın çözünürlüğü değişmiştir.

**Sec/div.** Bu düğme zaman ekseninin (yatay eksen) ölçeğini değiştirir; bazı aletlerde bunun yerine frekans bölmesi yazar. Hocanın örneğinde bir periyodun bir kareye (100 birim) sığdığı bir işarette ayar değiştirilip işaret iki kareye yayılırsa, aynı periyodu vermesi için kare başına değer 50 birim olur. Hoca bu örnekte birimi milisaniye olarak söyler; slayttaki ekranda ayar 100 µs'dir.

**Soru:** Osiloskopla yalnız gerilim ve akım mı ölçülür? Osiloskopların ölçüm aralığı (range) var mıdır?
**Cevap:** Osiloskopların da bir aralığı vardır ve bu cihaza göre değişir. Daha gelişmiş osiloskoplarda X10, X100, X1000 gibi çarpan ayarları bulunur; örneğin 355 katına ayarlamak için önce 100'e, sonra ince ayarla gerekli değere gelinir. Laboratuvardaki osiloskopların aralığı geniştir. Osiloskopla gerilim, akım ve frekans ölçülebilir. Frekans, yatay eksenden okunan periyottan $f = 1/T$ ile bulunur; bazı dijital osiloskoplar bunu doğrudan gösterir. Bunlara ek olarak X-Y gösterimleri de vardır.

Örnek ekrandaki değerlerle: $f = 1 / 167{,}0\ \mu\text{s} \approx 5{,}988$ kHz, ekrandaki frekans değeriyle uyumludur.

> **Ders sonrası not:** Osiloskop doğrudan yalnız gerilim ölçer. Akım, devreye konan küçük bir şönt direnç üzerindeki gerilimden ya da bir akım probuyla gerilime çevrilerek görülür.

### 7.2 Dijital multimetre

Slayta göre gerilim, akım ve direnç ölçümü, ölçülecek büyüklükle orantılı bir gerilim üreten uygun devrelerle yapılır (ekrandan, 01:10:00). Basit dijital multimetrelerde alternatif işaretler analog multimetrelerdeki gibi doğrultulur ve ortalama değerleri 1,11 ile çarpılarak sinüs dalgalarının RMS değeri doğrudan gösterilir. Daha gelişmiş aletler, giriş dalga biçiminin RMS değeriyle orantılı bir gerilimi doğru biçimde üreten gerçek RMS dönüştürücüsü (true r.m.s. converter) kullanır.

Hoca slayttaki multimetrenin döner anahtarında direnç ölçme bölümünü, miliamper ve mikroamper düzeyinde akım ölçme ayarlarını, doğru ve alternatif gerilim ayarlarını ve milivolt düzeyinde doğru gerilim ayarını gösterir. Doğru gerilim, sembolün üzerindeki düz çizgiden; alternatif gerilim dalgalı çizgiden anlaşılır. Probların takıldığı girişlerde COM ucu ortak (toprak) uçtur. Gerilim ve direnç ölçmek için ikinci prob VΩ girişine takılır; bu girişte diyot testi de yapılabilir. Akım ölçmek için ikinci prob, amper düzeyi için A girişine, miliamper ya da mikroamper düzeyi için mA µA girişine takılır.

> **Ek bilgi (derste anlatılmadı):** Sinüs için RMS değerin doğrultulmuş ortalama değere oranı (biçim faktörü) $\dfrac{V_p/\sqrt{2}}{2V_p/\pi} = \dfrac{\pi}{2\sqrt{2}} \approx 1{,}11$'dir. Bu çarpan yalnız sinüs için doğru sonuç verir; sinüs olmayan dalga biçimlerinde bu yüzden gerçek RMS ölçen aletler gerekir.

### 7.3 Gerilim ve akım ölçümünün bağlantısı

> **Hocanın vurgusu:** Bütün multimetrelerde akım ve gerilim hiçbir zaman aynı girişten ölçülmez.

Bunun nedeni ölçüm bağlantılarının farklı olmasıdır. Bir direncin üzerindeki gerilimi ölçmek için voltmetrenin iki ucu direncin iki ucuna dokundurulur, yani voltmetre elemana **paralel** bağlanır. Akım ölçmek için ise akımın ampermetrenin içinden geçmesi gerekir, yani ampermetre devreye **seri** bağlanır (hoca tahtada kaynak, direnç ve seri bağlı bir ampermetreden oluşan basit bir devre çizer, ekrandan, 01:10:00).

Gerilim ölçme bağlantısı hiç değiştirilmeden alet akım ölçmeye ayarlanırsa, ampermetrenin iç direnci çok küçük olduğu için direnç yerine akımın tamamı aletin üzerinden geçer. Devre kısa devre gibi davranır ve aletin içindeki sigorta yanar.

### 7.4 RMS değer

Multimetre AC gerilim ölçerken RMS (root mean square, karesel ortalamanın karekökü) değerini gösterir. Hoca şebeke gerilimine değinir; bu cümle altyazıda karışık geçmektedir.

> **Ders sonrası not:** Şebekenin 220 V olarak bilinen değeri zaten RMS değerdir ve multimetre bu değeri gösterir. Sinüsün tepe değeri RMS değerin $\sqrt{2}$ katıdır: $220\sqrt{2} \approx 311$ V. RMS değer sıradan aritmetik ortalama değildir (tam periyotta sinüsün aritmetik ortalaması sıfırdır).

## Örnek Sorular

**Soru 1** (derste sözlü, 00:48:57; ekrandan, 00:50:00): 10 V'luk bir kaynağa 5 Ω'luk bir direnç bağlıdır. Devreden geçen akım nedir? Seriye 5 Ω'luk bir direnç (sensör) daha eklenirse akım ne olur?

> **Çözüm (derste verildi):** Tek direnç varken $I = 10/5 = 2$ A. İkinci direnç eklenince toplam direnç $5 + 5 = 10$ Ω olur ve $I = 10/10 = 1$ A'e düşer. Sensörün direnci arttıkça akım azalır.

**Soru 2** (derste sözlü, 00:46:37): Bir delikli çarkta delikler arası uzaklık 2 mm'dir ve sensör saniyede 100 sayım yapmaktadır. Hız nedir?

> **Çözüm (derste verildi):** $v = 2\ \text{mm} \times 100\ \text{s}^{-1} = 200$ mm/s.

**Soru 3** (derste sözlü, 00:57:15): Saniyede 100 tetikleme yapabilen üç sargılı (A, B, C) bir step motor 10 saniyede kaç adım atar, kaç A-B-C döngüsü tamamlar?

> **Çözüm (derste verildi):** $100 \times 10 = 1000$ adım; $1000/3 \approx 333$ döngü. Tur sayısı adım açısına bağlıdır (bkz. 6.4'teki ders sonrası not).

**Soru 4** (derste sözlü, 01:02:47; ekrandan, 01:05:00): Osiloskopta dikey ayar 200 mV/div iken işaret iki kare yüksekliğindedir. Gerilim kaçtır? Volts/div düğmesi çevrilip işaret bir kareye sığarsa devredeki gerilim değişir mi?

> **Çözüm (derste verildi):** $2 \times 200 = 400$ mV. Düğmeyi çevirmek yalnız ekran ölçeğini değiştirir; devredeki gerilim değişmez ve yeni ölçekte okunan değer yine 400 mV'tur.

**Soru 5** (derste sözlü, 01:05:21): Osiloskopla hangi büyüklükler ölçülebilir, osiloskopların ölçüm aralığı var mıdır?

> **Çözüm (derste verildi):** Aralık cihaza göre değişir (X10, X100, X1000 gibi çarpanlar). Gerilim, akım ve frekans ölçülebilir; frekans periyottan $f = 1/T$ ile bulunur. Akımın doğrudan değil, gerilime çevrilerek ölçüldüğü için 7.1'deki ders sonrası nota bakın.

**Soru 6** (derste sözlü, 01:09:18): Bir direncin üzerindeki gerilim voltmetreyle nasıl ölçülür?

> **Çözüm (derste verildi):** Voltmetrenin iki ucu direncin iki ucuna dokundurulur, yani voltmetre dirence paralel bağlanır. Akım ölçülürken ampermetre seri bağlanır.

**Soru 7** (ödev metni, 01:12:29; ekrandan, 01:15:00): LM35 dışında üç sensör seçin. Her biri için veri kataloğunu (datasheet) bulun ve derste görülen özelliklerden katalogda bulunanları (range, accuracy, error, sensitivity, linearity vb.) yazın. Katalogda grafik varsa (örneğin doğrusallık ya da duyarlılık grafiği) grafiği çizip yorumlayın; sensörün artılarını ve eksilerini değerlendirin.

> **Çözüm (derste verilmedi):** Yöntem: önce sensör türü aranıp (örneğin ışık sensörü) marka ve model belirlenir, sonra "model adı + datasheet" aramasıyla üreticinin PDF'i bulunur. Katalogdaki elektriksel karakteristik tablosundan ölçüm aralığı, doğruluk (± değer ve hangi sıcaklıkta geçerli olduğu), duyarlılık (örneğin birim giriş başına mV) ve doğrusallık değerleri okunur; karakteristik eğriler en iyi uyan doğrudan sapma açısından yorumlanır. Hoca sensörün orijinal üreticisinin ya da başka bir üreticinin kataloğunun kullanılabileceğini, asıl amacın katalog okuyabilmek olduğunu söyledi.

## Dersin Toparlaması

Bu derste elektronik devrelerin giriş ve çıkış tarafını oluşturan elemanlar ele alındı. Sensörler ve eyleyiciler, bir fiziksel niceliği başka bir niceliğe çeviren dönüştürücülerdir. Bir sensörü tanımlamak için range, çözünürlük, hata, doğruluk, kesinlik, doğrusallık ve duyarlılık kullanılır ve bu bilgiler veri kataloğundan okunur. Doğruluk ile kesinlik arasındaki fark ve sensör seçiminin uygulamaya göre yapılması dersin ana vurgularıydı. Sıcaklık, ışık, kuvvet, konum, hareket ve ses sensörlerinden örnekler, dirençsel bir sensörün gerilim bölücüyle devreye bağlanması, ısıtıcı, ışık kaynağı, solenoid ve step motor gibi eyleyiciler görüldü. Son olarak dijital osiloskop ve multimetrenin kullanımı, osiloskobun bir kaynak olmadığı ve gerilimin paralel, akımın seri ölçüldüğü hatırlatıldı.

Hoca bir sonraki derste diyot konusuyla devam edileceğini söyledi. pn eklemli sıcaklık sensörü, fotodiyot ve LED gibi bu derste adı geçen elemanların iç yapısı diyot ve transistör konularında daha iyi anlaşılacaktır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
