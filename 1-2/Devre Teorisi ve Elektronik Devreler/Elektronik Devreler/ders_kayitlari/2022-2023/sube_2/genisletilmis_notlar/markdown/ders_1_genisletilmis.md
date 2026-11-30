# Ders 1 Genişletilmiş Notu: Derse Giriş: Elektronik Sistemler, Sinyaller, Bozulma ve Gürültü

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Kapsamı ve Kaynakları
- 2. Devre Teorisi ile Elektronik Devreler Arasındaki Fark
- 3. Gerçek Dünyada Gürültü: Teori ve Uygulama
- 4. Elektronik Sistem Kavramı
- 5. Sensörler ve Sürekli/Ayrık Nicelikler
- 6. Sayısal ve İkili Sinyaller, Sayısallaştırma Kaybı
- 7. Eyleyiciler
- 8. Bozulma ve Gürültü
- 9. Sistem Tasarımı ve Eleman Seçimi
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin Kapsamı ve Kaynakları

Bu kayıt dönemin ilk dersidir. Kaydın büyük bölümü dersin işleyişine ayrılmıştır; akademik kısım dersin kapsamı, elektronik sistem kavramı, sinyal türleri ile bozulma ve gürültüye kısa bir girişten oluşur. Hoca diyotla başlayan asıl konulara bu hafta girilmeyeceğini söyledi.

Ders slaytları İngilizcedir, anlatım Türkçedir. Slaytlar Boylestad'ın *Electronic Devices and Circuit Theory* kitabından hazırlanmıştır. Hoca bu kitabın ders için yeterli olduğunu, içinde örnek sorular da bulunduğunu, diğer kitapların yardımcı kaynak olarak kullanılabileceğini söyledi. Birinci sınıftaki Devre Teorisi dersi de aynı kitaptan yararlanır; iki ders aynı kitabın farklı bölümlerine dayanır.

Bu haftanın slayt başlıkları şunlardır (ekrandan, 00:45:00):

- Introduction (giriş)
- Electronic systems (elektronik sistemler)
- Distortion and noise (bozulma ve gürültü)
- System design (sistem tasarımı)

## 2. Devre Teorisi ile Elektronik Devreler Arasındaki Fark

Bu konu bir öğrencinin sorusu üzerine açıldı (bkz. Örnek Sorular).

### 2.1 Devre Teorisinin konuları

Devre Teorisi bir devrenin nasıl çözümleneceğini anlatan derstir. Kirchhoff'un Akımlar Yasası (KCL), Kirchhoff'un Gerilimler Yasası (KVL), Ohm yasası ($V = I \cdot R$), çevre akımı (mesh current) analizi ve düğüm (node) analizi bu dersin konularıdır. Hoca Ohm yasasının sezgisini şöyle özetledi: direnç, akımın geçişine karşı gösterilen zorluktur; akım bir direnç üzerinden ne kadar zor geçerse direnç üzerinde o kadar çok gerilim birikir. Bu tür bağıntılar Devre Teorisinde incelenir.

Devre Teorisi aktif ve pasif devre elemanlarını işler: gerilim kaynağı, akım kaynağı, direnç, kondansatör ve bobin. Voltaj ve akımın nasıl ölçüleceği, DC devrede direncin nasıl hesaplanacağı, kondansatörün yapısı da Devre Teorisinin konularıdır. Bu elemanlar iletken ya da yalıtkan olarak nitelendirilen elemanlardır.

> **Ders sonrası not:** Hoca "direnç pasif, akım aktif bir devre elemanıdır" dedi. Doğrusu akım kaynağının aktif eleman olduğudur. Direnç, kondansatör ve bobin pasif; gerilim ve akım kaynakları aktif elemanlardır.

### 2.2 Elektronik Devrelerin konuları

Elektronik Devreler yarı iletken (semiconductor) elektroniğiyle ilgilenir. Hoca yarı iletkeni şöyle tanımladı: kendi haline bırakıldığında yalıtkan gibi davranan, ama küçük bir kutuplama (polarizasyon) farkı yaratıldığında iletken duruma geçen eleman. Diyot, transistör ve MOSFET bu tür elemanlardır.

Derste işlenecek ana konular şunlardır:

- Diyot
- Diyot uygulamaları
- BJT (bipolar transistör)
- FET'ler
- Op-amp (işlemsel yükselteç) devreleri

> **Ders sonrası not:** Hoca BJT'nin Türkçe adını hatırlayamadı. BJT (bipolar junction transistor) Türkçede "çift kutuplu jonksiyon transistörü" olarak geçer.

Bu derste kazanılacak beceri, yarı iletkenlerin iletim durumlarını, devre içindeki cevaplarını (response) ve nasıl kullanılması gerektiğini öğrenmektir. Hoca bunu "Devre Teorisi bir devrenin, Elektronik ise yarı iletkenin nasıl çözümlendiğini anlatır" diye özetledi. Elektronik Devreler daha çok analog elektroniğe yöneliktir.

> **Hocanın vurgusu:** Bu derste KCL, KVL ve Ohm yasası gibi temel kavramlar yeniden anlatılmaz. Elektronikte bir akım hesabı yapılırken akımın neden belli bir yoldan aktığı ayrıntılı açıklanmaz, çünkü bu Devre Teorisinde anlatılmıştır. İki dersi aynı anda ilk kez alanların Devre Teorisi konularına ayrıca çalışması gerekir.

Hoca yine de iki dersi birlikte almanın büyük bir eksiklik yaratmayacağını, Devre Teorisinin bir kısmının lise fizik konularına dayandığını ekledi.

## 3. Gerçek Dünyada Gürültü: Teori ve Uygulama

Teorik hesaplarda gürültü ve dış bozulma etkileri genelde hesaba katılmaz. Ancak hesaplanıp planlanan bir devre gerçekte kurulduğunda, havadaki farklı sinyallerin etkisiyle çalışmayabilir. Bu yüzden bir elektronik sistem tasarlanırken gürültü (noise) ve bozulma (distortion) etkilerinin de düşünülmesi gerekir.

### 3.1 FM verici örneği

Hoca bu sorunu FM verici (FM transmitter) örneğiyle anlattı. FM verici, çalınan müziği belli bir radyo frekansında (örnekte 86,2) yayınlar; yakındaki bir radyo bu frekansa ayarlandığında müzik duyulmalıdır. Frekans modülasyonu (frequency modulation) bandında sinyal iletmek gerekir.

86,2 kanalı aslında 86,2 MHz'tir. Birim önekleri şöyledir:

- $1\ \text{MHz} = 10^6\ \text{Hz}$
- $1\ \text{GHz} = 10^9\ \text{Hz}$

Buna göre 86,2 MHz'lik bir sinyal saniyede $86{,}2 \times 10^6$, yani yaklaşık 86 milyon periyot yapar. Bir periyodun süresi $T = 1/f = 1/(86{,}2 \times 10^6) \approx 11{,}6$ ns olur (ara adım eklendi).

> **Hocanın vurgusu:** Bir sinyal saniyede ne kadar çok periyot yaparsa, yani frekansı ne kadar yüksekse, gürültüden o kadar çok etkilenir.

Çevremiz zaten sinyallerle doludur: Wi-Fi sinyalleri, mikrodalga sinyaller, güneşin ultraviyole ışınları. Hoca 120 Hz yenileme hızındaki bir ekranın bile çevresinde bir manyetik alan oluşturduğunu ve bunun hassas bir devreyi etkileyebileceğini söyledi. Uzaktan kumandalar daha düşük frekanslarda çalıştığı için daha az etkilenir ama yine de etkilenebilir. Bu gürültü modellenmeden yüksek frekanslı, hassas tasarımların uygulamada çalıştırılması zordur.

## 4. Elektronik Sistem Kavramı

Elektronik sistem, bir girdisi olan ve bu girdiye göre bir işlem yapıp çıkışa bir sonuç ileten yapıdır. Hoca iki örnek verdi:

- **Yağmur sensörlü silecek:** Yağmur yağar, sensör yağmuru okur (girdi), silecekler otomatik çalışır (çıktı). Sistem burada bir kontrol sinyali üretmiştir.
- **Yangın alarmı:** Sensör dumanı algılar, sistem bir kontrol sinyali üretir ve söndürme düzeneğini (örneğin fıskiyeyi) çalıştırır.

Elektronik sistemin dayandığı üç aşama vardır:

- **Algılama (sense):** Fiziksel ortamı algılayıp dış dünyayı veri olarak alınabilecek hale getirmek. "Sensör" kelimesi de algı anlamındaki "sense"den gelir.
- **İşleme (process):** Alınan veriyi işlemek. Bu aşamada transistör ya da diyot gibi elemanlarla bir şeyin tetiklenmesi söz konusudur; bu elemanların nasıl çalıştığı ileriki derslerde anlatılacaktır.
- **Kontrol (control):** Bir kontrol sinyali üretmek.

Slayttaki özet cümle de bunu söyler: kullanışlı elektronik sistemler girdi sinyallerini alır, bu bilgiyi işler ve uygun çıkışlar üretir (ekrandan, 01:05:00).

## 5. Sensörler ve Sürekli/Ayrık Nicelikler

Algılama aşamasında kullanılan elemanlar sensörlerdir (algılayıcılar). Sensörler fiziksel özellikleri ya da nitelikleri sayısal (nümerik) bir boyuta, yani niceliğe getirir.

### 5.1 Fiziksel nicelikler

Slayttaki tanımlar şunlardır (ekrandan, 00:50:00):

- Çevremizdeki dünya bir dizi fiziksel özellik ya da nicelikle tanımlanır: sıcaklık, basınç, nem vb.
- Fiziksel nicelikler sürekli (continuous) ya da ayrık (discrete) olabilir.
- Sürekli nicelikler yumuşak biçimde değişir ve sonsuz sayıda değer alabilir.
- Ayrık nicelikler bir değerden diğerine birden (ani olarak) değişir.
- Gerçek dünyadaki niceliklerin çoğu süreklidir; insan yapımı niceliklerin çoğu ayrıktır.

### 5.2 Ayrıklaştırma örneği: sıcaklık

İnsan havanın sıcak ya da soğuk olduğunu hisseder ama bunu sayıya dökmeye ihtiyaç duymaz; karlı bir havada "üşüdüm" der, "8,2 derece üşüdüm" demez. İnsan vücudu sürekli bilgiyi sayısallaştırmadan işleyebilir.

Bir ortam için "burası 25 derece" demek aslında değeri ayrıklaştırmaktır. O anki gerçek değer 25,28... gibi virgülden sonra çok basamaklı bir sayıdır ve bir sonraki an yine değişir. "25 derece" denirken çözünürlük düşürülerek sürekli değişen değer değişmeyen bir değere indirgenir. Sensörler de sıcaklık, nem, basınç, karanlık/aydınlık gibi sürekli değişen değerleri bu şekilde ayrık forma getirir.

### 5.3 Neden ayrıklaştırma gerekir?

Elektronik sistemin kontrol birimi (örneğin "klimayı aç" ya da "silecekleri çalıştır" kararını veren birim) bu kararı belli bir ayrık seviyeye göre verebilir. Hoca bunu yağmur sensörüyle açıkladı: ayrıklaştırma yapılmadan "belli bir yağmur şiddetinde silecek çalışsın" denirse, sensörün okuduğu şiddet her an değiştiği için silecek bir çalışır bir durur. Sistem sürekli gidip gelir ve kararlı (stable) bir sistem elde edilemez.

## 6. Sayısal ve İkili Sinyaller, Sayısallaştırma Kaybı

### 6.1 Analog sinyal

Sürekli (continuous) sinyal, zamanın her aralığında değişkenlik gösteren sinyaldir; buna analog sinyal de denir. Dünyadaki fiziksel niceliklerin hemen hepsi sürekli formdadır.

### 6.2 Sayısallaştırma ve kuantalama

Elektronik sistemlerde analog sinyal sayısallaştırılır: örneklenir ve kuantalanır (quantization). Amaç, analog sinyalin özetini yansıtabilecek bir sayısal form elde etmektir. Hoca bu konunun ayrıntısının Lojik Devreler dersinde verildiğini hatırlattı.

Slaytta iki grafik vardı (ekrandan, 00:55:00):

| Grafik | Eksenler | İçerik | Slayttaki açıklama |
|---|---|---|---|
| (b) Çok değerli sayısal sinyal | Düşey: Voltage, yatay: Time | Sürekli bir eğri (hocanın kırmızıyla çizdiği) ve onu izleyen basamaklı, çok seviyeli bir sinyal | Ayrık sinyallere genelde sayısal (digital) sinyal denir |
| (c) İkili sinyal | Düşey: Voltage, yatay: Time | Yalnız iki seviye arasında gidip gelen kare biçimli sinyal | Yalnız iki değer alan sayısal sinyallere ikili (binary) sinyal denir |

Basamaklı sinyalde her zaman aralığında bütün değerler sabittir. Sistem bu sabit değere göre sensör verisini işleyebilir; sürekli değişen bir sinyali işlemek ise zordur. Bu yüzden sinyal sayısallaştırılır.

### 6.3 İkili sinyal

İkili sistemler ya açık ya kapalı çalışır; 1 ve 0 değerlerinden söz edilir. Hoca klimayı örnek verdi: klimayı yalnız açıp kapamak ikili bir sistemdir. Klimayı kademelendirip "burada 3, burada 2 derece, burada daha yavaş çalış" denirse çok değerli sayısal bir sinyal olur, çünkü ara katmanlar vardır.

İkili sinyal elde etmek için bir eşik (threshold) belirlenir: eşiğin üstü 1, altı 0 yapılır. Hoca slayt üzerinde bir eşik çizgisi çizerek, sinyalin büyük kısmının bu işlemle kaybolduğunu ve sistemin yalnız eşiğin üstündeki aralıklarda çalıştığını gösterdi.

### 6.4 Kayıp kaçınılmazdır

Sürekli bir sinyal sayısallaştırıldığında her zaman bir kayıp vardır. Grafikteki küçük dalgalanmalar basamaklı sinyalde görülemez. İkili sinyalde bu kayıp en büyük düzeydedir.

Hoca bu kaybın önemini hassas hedefleme sistemleriyle anlattı: bir roketin çıkış açısındaki milimetrenin onda biri kadar bir sapma, hedefte onlarca ya da yüzlerce metrelik bir sapmaya yol açabilir. Roketin yönünü belirleyen motor sayısal bir sinyalle döndürüldüğü için sayısallaştırma hassasiyeti çok önemlidir.

> **Ders sonrası not:** Hoca kuantum bilgisayarların bu sayısallaştırma kaybının önüne geçmek için geliştirildiğini söyledi. Kuantum bilgisayarların temel amacı büyük olasılıkla bu değildir; kuantum mekaniği ilkelerini (süperpozisyon, dolanıklık) kullanarak bazı problemleri klasik bilgisayarlardan daha hızlı çözmeyi hedeflerler.

## 7. Eyleyiciler

Kontrol sinyali üretildikten sonra devreye eyleyiciler (actuators) girer. Eyleyici, kontrol sinyalinin çalıştıracağı kısımdır: motor, elektronik kilit, manyetik kilit, ısıtıcı gibi. Slayttaki özet de sistemlerin dünyayla sensörler ve eyleyiciler aracılığıyla etkileştiğini söyler (ekrandan, 01:05:00).

### 7.1 Pikap ve CD çalar örneği

Hoca eski pikapları (bugün satılan USB'li modelleri değil) örnek verdi. Bu pikaplar plaktaki analog sinyali doğrudan analog yükselteçlerle (amplifier) büyütür; hocaya göre ses kalitesinin daha temiz olmasının nedeni budur.

CD çalarda ise diskteki sayısal veri okunur, sayısaldan analoga çevrilir ve analog sinyal yükseltilerek verilir. Burada da bir kayıp söz konusudur. Müzik dosyalarında saniye başına bit sayısı (bit hızı) ne kadar yüksekse ses o kadar pürüzsüz ve kaliteli olur.

> **Ders sonrası not:** Hoca bit hızı için "512 kilobyte" dedi. Bit hızı kilobit/saniye (kbps) ile ölçülür. Bit hızı örnekleme frekansına ve kuantalama çözünürlüğüne bağlıdır ama onlarla aynı kavram değildir.

Bu örnekte okuma kısmı sensöre, hoparlör ise eyleyiciye karşılık gelir; hoparlör elektrik sinyalini fiziksel bir sinyale (sese) çevirir.

## 8. Bozulma ve Gürültü

### 8.1 Bozulma (distortion)

Slayttaki ifadeler şunlardır (ekrandan, 01:00:00): bütün sistemler elektrik sinyalini bir ölçüde bozar; örnekleri kırpılma (clipping), geçiş bozulması (crossover distortion) ve harmonik bozulmadır (harmonic distortion). Bozulma sistematiktir ve tekrarlanabilir.

Slayttaki dört grafik (düşey eksen $V$, yatay eksen $t$) şöyledir:

| Grafik | Görünüm |
|---|---|
| (a) Sine wave | Bozulmamış sinüs dalgası; hoca tepe ve çukur noktalarını işaretledi |
| (b) Clipping | Tepe ve çukurları düzleşmiş (kırpılmış) sinüs |
| (c) Crossover distortion | Sıfır geçişlerinde kayma olan sinüs; hoca geçiş noktalarını kırmızıyla işaretledi |
| (d) Harmonic distortion | Tepelerin üzerinde ek çıkıntılar olan, harmoniklerle bozulmuş dalga |

Hoca kırpılmayı tepe noktalarının içeri doğru büzüşmesi diye anlattı; bu etki sinyal boyunca her tepede aynı biçimde görülür. Geçiş bozulmasında sıfır geçişlerinde kaymalar olur ve bu da her periyotta tekrar eder. Harmonik bozulmada farklı bileşenler farklı ağırlıklarla toplanarak farklı bir dalga biçimi oluşturur.

Bozulmaların ortak özelliği tekrarlanabilir olmalarıdır. Desen öğrenilebilir ve sinyal bu desene göre geriye dönük düzeltilebilir. Hoca eski kasetlerden CD'ye aktarılan kayıtları örnek verdi: kayıt cihazı belli aralıklarla düzenli tıkırtı sesleri ekliyordu. Tıkırtının aralığı ve süresi hep aynı olduğu için bu bozulma sinyal işlemeyle kolayca giderilebilir.

### 8.2 Gürültü (noise)

Asıl sorun, çevreden gelen ve sistematik olmayan, tekrarlanmayan biçimde sinyalin üzerine binen gürültüdür. Bozulmuş bir sinyalin üzerine bir de gürültü bindiğinde, her andaki binme oranı farklıdır. Bu yüzden sinyali eski haline döndürmek çok daha zordur. İmkansız değildir; örneğin ortalama alınabilir, ama yine veri kaybı olur. Gürültü sayısal sinyallere de binebilir. Hocaya göre gürültü, fiziksel dünyada sinyal üzerindeki en problemli etkidir. Slaytta da bozulma ve gürültünün her zaman var olduğu vurgulanır (ekrandan, 01:05:00).

> **Ek bilgi (derste anlatılmadı):** Kırpılma genelde bir yükseltecin çıkışının besleme gerilimi sınırına dayanmasıyla oluşur. Geçiş bozulması özellikle B sınıfı (push-pull) çıkış katlarında, transistörlerin iletime geçmesi için gereken eşik gerilimi yüzünden sıfır geçişi civarında görülür. Bu iki etki, ileriki derslerde işlenecek diyot ve transistör davranışıyla doğrudan ilişkilidir.

## 9. Sistem Tasarımı ve Eleman Seçimi

Sistem modellenirken sensör ve eyleyici (motor, ısıtıcı vb.) seçimi yapılır. Bu seçimde öncelikle elemanın dış dünyadan ne kadar etkilendiğine bakılır. Bunun için elemanın veri sayfası (datasheet) incelenir.

Hoca bir sıcaklık sensörü örneği verdi: veri sayfasında sensörün 270 dereceye kadar ölçebildiği yazıyor olsun. Ortamdaki hassas sıcaklık değişimlerini gözlemlemek isteyen biri için bu çok geniş bir ölçektir. Onun yerine 0-35 derece arasında ölçüm yapan bir sensör kullanmak daha mantıklıdır. Hoca bunun bedelini de belirtti: dar aralıklı sensörün gürültüden etkilenme oranı daha yüksektir. Karar veri sayfasına bakılarak verilmelidir.

Bu haftanın slaytlarının son özetine göre sistem tasarımı genelde yukarıdan aşağıya (top-down) yaklaşımla yapılır ve simülatörler gibi elektronik tasarım araçları çok değerlidir (ekrandan, 01:05:00). Hoca baskı devre (PCB) konusuna ayrıca girmedi.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:29:11): Elektronik Devreler dersini Devre Teorisi dersinden ayıran konular nelerdir, bu dersin sonunda ne kazanılır?

> **Cevap (derste verildi):** Devre Teorisi bir devrenin nasıl çözümleneceğini anlatır: KCL, KVL, Ohm yasası, çevre ve düğüm analizi ile gerilim/akım kaynağı, direnç, kondansatör ve bobin gibi aktif ve pasif elemanlar. Elektronik Devreler ise yarı iletken elemanların (diyot, BJT, FET, op-amp devreleri) nasıl çözümlendiğini, devre içindeki cevaplarını ve nasıl kullanılacaklarını öğretir. Dersin sonunda yarı iletkenlerin iletim durumları ve devre içindeki davranışları öğrenilmiş olur.

## Dersin Toparlaması

Bu ilk derste Elektronik Devrelerin Devre Teorisinden farkı belirlendi: Devre Teorisi devre çözümleme yöntemlerini ve temel elemanları, Elektronik Devreler ise yarı iletken elemanları (diyot, BJT, FET, op-amp) işler. Ardından elektronik sistem kavramı algılama, işleme ve kontrol aşamalarıyla tanımlandı. Sensörlerin sürekli fiziksel nicelikleri ayrık değerlere çevirdiği, sayısal ve ikili sinyallerin nasıl elde edildiği ve sayısallaştırmada kaybın kaçınılmaz olduğu anlatıldı. Eyleyicilerin kontrol sinyalini fiziksel etkiye çevirdiği gösterildi.

Son olarak sistematik ve giderilebilir olan bozulma ile rastgele ve giderilmesi zor olan gürültü karşılaştırıldı; eleman seçiminde veri sayfasının ve ölçüm aralığının önemi vurgulandı. Hoca, sensör ve eyleyicilerin iç yapısında bulunan diyotlu ve transistörlü devrelerin sonraki derslerde inceleneceğini belirtti.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
