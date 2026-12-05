# Ders 9 Genişletilmiş Notu: Öğrenci Sunumları: RTX ve DLSS, Gürültü Kirliliği, Akkuyu Nükleer Santrali, App Store Optimizasyonu, Şeker, Stockholm Sendromu ve Deniz Hıyarları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin İşleyişi
- 2. Sunum 1: RTX ve DLSS Teknolojilerinin Oyun Endüstrisindeki Önemi
- 3. Sunum 2: Gelişen Teknolojiyle Artan Gürültü Kirliliği
- 4. Sunum 3: Akkuyu Nükleer Güç Santrali
- 5. Sunum 4: App Store Optimization (Google Play)
- 6. Sunum 5: Şeker Tüketimi ve Sağlığa Etkileri
- 7. Sunum 6: Stockholm Sendromu
- 8. Sunum 7: Deniz Hıyarları
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin İşleyişi

Bu ders tamamen öğrenci sunumlarına ayrıldı ve Zoom üzerinden yapıldı. Hoca, katılımcı listesindeki sıraya bakarak sunum yapacak öğrencileri çağırdı. Bant genişliği sorun çıkarırsa kameraların kapatılabileceğini söyledi. Öğrenciler ekranlarını kendileri paylaştı; hoca sunumun sunum modunda (tam ekran) görünüp görünmediğini kontrol etti. Sunum modu açılamadığında, sol taraftaki küçük yansı listesinin küçültülüp sağdaki asıl yansının büyütülmesini önerdi; böylece dinleyicinin takip etmesi kolaylaşır.

İlk üç sunumdan sonra hoca önce dinleyicilere söz verdi, soru gelmeyince kendisi konuyu genişleten sorular sordu. Sonraki sunumlarda zaman darlığı nedeniyle soru sormadan yalnız dinleyip not aldığını ve kısa yorumlar yapacağını söyledi.

## 2. Sunum 1: RTX ve DLSS Teknolojilerinin Oyun Endüstrisindeki Önemi

### 2.1 RTX ve ışın izleme

Sunuma göre RTX teknolojisi 2018'de tanıtıldı ve üreticisi bunun yaklaşık on yıllık bir çalışmanın sonucu olduğunu söylüyor. RTX'in temeli ışın izlemedir (ray tracing). Klasik oyun grafiklerinde ışık ve gölgeler, oyun motorunun yaptığı yaklaşık hesaplarla üretilir. Işın izlemede ise ışık, kaynağından çıkıp çarptığı yüzeylerden sekerek ilerleyen bir yol olarak takip edilir. Bu sayede çok daha gerçekçi görüntüler ve ışıklandırmalar elde edilir.

Işın izleme daha önce de film endüstrisinde kullanılıyordu; oyun endüstrisine gelişi 2018'de çıkan RTX kartlarla oldu. Sunumda örnek olarak görsel iddiası olmayan, piksel görünümlü Minecraft gösterildi: RTX ile oyun görsel olarak çok değişiyor.

Sorun performanstır. Yansıdaki karşılaştırmada RTX kapalıyken 90 FPS, RTX açıkken 25 FPS görülüyor (ekrandan, 00:05:00). Yani gerçekçi ışık, kare hızında yaklaşık 3,6 katlık bir düşüşle ödeniyor (ara adım eklendi: $90/25 = 3{,}6$).

### 2.2 DLSS ve çalışma mantığı

Bu performans kaybını telafi etmek için DLSS (Deep Learning Super Sampling, derin öğrenmeyle süper örnekleme) geliştirildi. DLSS bir derin öğrenme algoritmasıdır. Sunan öğrenciye göre benzer yaklaşımlar daha önce de vardı, ama RTX kartlarla birlikte gelen DLSS sürümü teknolojiyi bir standart hâline getirdi; çünkü RTX'in yarattığı performans sorununu neredeyse ortadan kaldırıyor.

Genel çalışma mantığı şöyledir: Kullanıcı DLSS'i belirli bir modda açar. Ekran kartı görüntüyü normalde çizeceği çözünürlük yerine daha düşük bir çözünürlükte çizer; bu kart için büyük bir performans kazancıdır. Düşük çözünürlük normalde büyük bir görsel kayıp demektir, ama burada eksik kalan pikselleri yapay zekâ doldurur. Kaç pikselin doldurulacağı DLSS'in performans moduna göre değişir. <!-- BELİRSİZ: Sunumda iki çözünürlüğün piksel sayıları karşılaştırılıp "747600 adet boş piksel" kaldığı söylendi; hangi çözünürlüklerin kullanıldığı altyazıdan ve karelerden anlaşılamadı. -->

Sunumda bir başka örnekte, DLSS kalite modunda 4K çözünürlükte kare hızının 30 FPS'den 68 FPS'ye çıktığı ve görüntünün bazı yerlerde yerel çözünürlüktekinden bile daha iyi göründüğü söylendi. <!-- BELİRSİZ: Bu örnekteki ekran kartı modeli altyazıda bozuk ("ArtX 2.60"); karesi yok. -->

DLSS yalnız RTX kartlarda çalışır, çünkü kartın içindeki tensor çekirdeklerini kullanır. Sunumda RTX kartın iç yapısı üç tür çekirdekle anlatıldı:

- **Tensor çekirdekleri:** yapay zekâ hesapları (DLSS bunları kullanır).
- **Işın izleme çekirdekleri:** ışın izleme hesapları.
- **Klasik çekirdekler:** gölgelendirme (shader) ve çizim (render) gibi geleneksel ekran kartı işleri.

### 2.3 DLSS 3: kare üretme

Sunan öğrenci, sunumunu hazırlarken olmayan, sonradan yeni nesil kartlarla tanıtılan DLSS 3'ü de ekledi. Buraya kadar anlatılan (DLSS 2) eksik pikselleri doldurur. DLSS 3 ise doğrudan kare üretir: ekran kartı saniyede belirli sayıda kare çizerken, DLSS 3 bu karelerin bir kısmını kendisi üretip araya ekler. Performans kazancı bu yüzden çok daha büyüktür.

Yansıdaki örnek, çıkışında performans sorunlarıyla eleştirilen Cyberpunk 2077'dir (ekrandan, 00:10:00): iki görüntüde de ışın izleme açıktır; DLSS kapalıyken 22 FPS, DLSS 3 açıkken 98 FPS. Yansıya göre fark 4-5 kat aralığındadır (ara adım eklendi: $98/22 \approx 4{,}45$). Sunumda yeni çıkan başka bir oyunda da benzer büyük bir kazanç görüldüğü söylendi.

### 2.4 Oyun geliştirme açısından RTX

Sunan öğrenciye göre RTX'in oyun geliştiriciler için önemli bir yararı, entegrasyonunun kolay olmasıdır. Işığın nereye çarpıp nasıl yansıyacağını geliştiricinin elle hesaplaması gerekmez; RTX açılır ve hesap donanım tarafından yapılır. Sunumda tek bir kişinin geliştirdiği bir oyunun RTX sayesinde çok iyi göründüğü örnek verildi. Öğrenci bu kolaylık nedeniyle ışın izlemenin gelecekte bir standart olacağını düşünüyor.

### 2.5 Soru-cevap

**Soru (hoca):** Cyberpunk 2077'nin çıkışındaki büyük sorunlar neydi; acaba DLSS'i mi beklediler?

**Cevap:** Sunan öğrenciye göre oyun ancak çok yüksek donanımlı bilgisayarlarda akıcı oynanabiliyordu; orta seviye kartlarda düşük ayarlarda bile kare hızı düşüktü, konsollarda da ciddi sorunlar vardı. Tek sorun performans değildi: kaplamaların yüklenmemesi, birinci ve üçüncü şahıs kamera geçişlerinde hatalar, ilerlemeyi engelleyen bölüm hataları gibi çok sayıda yazılım hatası vardı ve bunlar yıllarca güncellemelerle düzeltildi. Hoca, yazılım projelerinde gecikme ve süre baskısının sık söylenen bir sorun olduğunu hatırlattı.

**Soru (hoca):** Ekran kartlarındaki çok sayıda küçük, hafif ve paralel çalışan işlemci belirli problemleri çözmekte çok iyidir; üretici de bu konuda mühendislere ve akademisyenlere programlama arayüzleri sunuyordu. Artık tensor çekirdekleriyle makine öğrenmesi (örneğin TensorFlow) de doğrudan destekleniyor. Bu kartların oyun dışında makine öğrenmesi ve yapay zekâ uygulamalarına denk geldiniz mi?

**Cevap:** Sunan öğrenci, DLSS'in doğrudan oyun dışı bir kullanımını görmediğini, ama görüntü işleme gibi işlerde güçlü bir kartın işlemleri çok hızlandırdığını söyledi.

> **Hocanın vurgusu:** Bitirme projesinde makine öğrenmesi kullanılıyorsa, TensorFlow tabanlı bir sistemde bu kartların sunduğu hızlandırmanın araştırılması ve farklı ekran kartlarıyla elde edilen başarımın raporun performans sonuçları kısmına mutlaka eklenmesi iyi olur.

## 3. Sunum 2: Gelişen Teknolojiyle Artan Gürültü Kirliliği

### 3.1 Tanım

Sunuma göre teknolojinin gelişmesiyle gürültü kirliliğinde ciddi bir artış görülmüştür. Yansıdaki tanım (ekrandan, 00:20:00): gürültü kirliliği ya da ses kirliliği, insan veya hayvan yaşamını olumsuz etkileyen, dengesini bozan her türlü insan, hayvan ya da makine kaynaklı ses oluşumudur. Bir diğer tanıma göre gürültü, insan ve diğer tüm canlıların günlük yaşamına ve sağlığına zararlı olan ses tonlarıdır. İnsanlar genel olarak ses tonlarından rahatsız olmaz; gürültü tanımındaki tonlar, katlanılması zor, fiziksel ve ruhsal sağlığa zararlı yüksek seslerdir.

### 3.2 Teknoloji ve gürültü

İngiltere'de 1760'larda başlayıp Avrupa, Amerika ve bütün dünyaya yayılan sanayi devrimi makineleşmeyi çok artırdı; bu artış bugün de sürüyor. Günlük hayatta sürekli ses çıkaran teknolojiler üç grupta toplandı: haberleşme (telefon, televizyon), ulaşım (motorlu araba, gemi, uçak, tren) ve üretim. Ev aletleri de eskiye göre daha fazla ses çıkarıyor.

Sesin ne kadar yüksek olduğunu somutlaştırmak için sunumda şu yaklaşık değerler verildi:

| Kaynak | Yaklaşık ses düzeyi |
|---|---|
| Alçak sesli radyo/televizyon | 40 dB |
| Ağır sanayi bölgesi | 100 dB'e kadar |
| Gök gürültüsü | 110 dB |
| Jet motoru | 120 dB |
| 32 km/sa hızla giden araç | 50 dB |
| 64 km/sa hızla giden araç | 58 dB |

Sunan öğrenci, tek bir jet motorunun bir gök gürültüsünden yüksek ses çıkarmasının teknolojinin yarattığı gürültünün boyutunu gösterdiğini; büyük şehirlerdeki yoğun trafikte yüzlerce, binlerce aracın birlikte yarattığı sesin insanı psikolojik olarak yorduğunu söyledi.

### 3.3 Çözüm önerileri

Sunuma göre gürültü kirliliği artık bir sorun olarak görülmeye başlandı; daha sessiz çalışan süpürgeler gibi ürünlerde ses yalıtımına daha çok önem veriliyor. Ancak bu yalnız üreticiden beklenemez, çünkü yalıtım maliyet getirir; tüketici bilinçlenmezse üretici de bu konunun üzerine gitmez. Yansıdaki özet (ekrandan, 00:25:00): teknoloji gürültü kirliliğinin büyük bir sebebidir ve önemli sağlık sorunları yaratabilir; azaltılması için insanların daha bilinçli tüketici olması, ses yalıtımının ürünlerde daha çok aranan bir özellik hâline gelmesi gerekir. Bu yalnız kişisel sağlık için değil, çevreye verilen rahatsızlığı azaltmak için de önemlidir; örneğin kulaklıktan taşan müzik sesi yanınızdakini rahatsız edebilir. Gürültü, suların kirlenmesi kadar göze batmasa da diğer çevre sorunları kadar önemlidir; baş ağrısı, halsizlik, yorgunluk ve mutsuzluk gibi etkileri vardır.

### 3.4 Soru-cevap: desibel ölçeği

**Soru (hoca):** Ağır sanayi 100 dB, gök gürültüsü 110 dB. Bu ikisi arasında %10 mu fark var?

**Cevap:** Sunan öğrenci, değerlerin ortalama ölçümler olduğunu, ağır sanayi bölgesinin ortasında daha yüksek sese maruz kalınabileceğini ve aradaki farkın %10 olduğunu söyledi.

Hoca bunun tam %10 olmayabileceğini, bildiği kadarıyla desibelin logaritmik, yani üstel artan bir ölçü olduğunu söyledi. Bu yüzden 100 ile 110 dB arasında yalnız %10 fark değil, verdiği rahatsızlık açısından çok daha fazla fark olabilir. Hoca bunu depremlerde kullanılan Richter ölçeğine benzetti: Richter de logaritmik bir ölçektir; 6,0 ile 6,1 şiddetindeki depremler arasında yalnız "0,1"lik bir fark yoktur, fark çok daha yıkıcı ya da hissedilir olabilir. Öğrenciden bu konuyu araştırmasını istedi.

> **Ders sonrası not:** Desibel, ses şiddetinin bir referans değere oranının logaritmasıdır: $L = 10 \log_{10}(I/I_0)$ dB. Buna göre her 10 dB artış ses şiddetinin 10 katına çıkması demektir ($10^{10/10} = 10$). Yani 100 dB ile 110 dB arasındaki fark şiddet olarak %10 değil, 10 kattır; algılanan ses yüksekliği ise büyük olasılıkla yaklaşık 2 katına çıkar. Hocanın "logaritmik" uyarısı doğrudur.

## 4. Sunum 3: Akkuyu Nükleer Güç Santrali

### 4.1 Nükleer santraller ve tartışma

Nükleer santraller, nükleer yakıtın enerjisinin elektrik enerjisine çevrildiği tesislerdir. Sunuma göre az miktarda nükleer yakıt, yüzlerce ton petrolle üretilebilecek enerjiye eşit enerji verir; bu yüzden verimli kabul edilir. Radyoaktif madde kullanıldığı için birçok güvenlik protokolü içerir.

- **Savunanlar:** karbon salımını azalttığını, çevre için faydalı olduğunu ve fosil yakıtlara bağımlılığı azalttığını söyler.
- **Karşı çıkanlar:** Çernobil gibi kazaları ve çevreye zararları gösterir. Daha ciddi bir boyut, nükleer santrale sahip bir ülkenin nükleer silah geliştirme olanağı edinmesidir.

Güvenlik tartışmalıdır. Sunuma göre dünya ölçeğinde büyük kazalar yaklaşık on yılda bir yaşanıyor; olduğunda çok ağır sonuçlar doğuruyor, ama sıkı denetimler nedeniyle seyrek oluyor.

### 4.2 Akkuyu projesi

Sunuma göre Türkiye bu teknolojiye sahip olmadığı için Rusya ile iş birliği yaptı. Siyasi nedenlerle duraklamalardan sonra 2010'da anlaşma imzalandı, birinci ünitenin temeli 2018'de atıldı. Proje Rus tasarımı 4 reaktörden oluşuyor:

- Toplam kurulu güç: $4 \times 1200 = 4800$ MW.
- Reaktörlerden birinin üretimi santralin kendi ihtiyacına gittiği için şebekeye verilecek güç yaklaşık $3 \times 1200 = 3600$ MW.
- Planlanan pay Türkiye'nin elektrik ihtiyacının %10'u; açıldığında beklenen pay yaklaşık %7,7. Türkiye'nin elektrik ihtiyacı arttıkça bu oran düşecek.

> **Ders sonrası not:** Sunumda bir reaktörün "kendi ihtiyacı için" kullanıldığı söylendi. Büyük olasılıkla santralin iç tüketimi her reaktörün üretiminin küçük bir kısmıdır; reaktörlerden birinin bütünüyle iç tüketime ayrılması olağan bir düzenleme değildir. 3600 MW rakamının kaynağı doğrulanmalıdır.

Santralin kontrolü şu an Rus tarafındadır; sunuma göre belirli bir süre sonra payın bir kısmı Türkiye'ye geçecek. Yer seçiminde denize yakınlık belirleyicidir, çünkü reaktörler deniz suyuyla soğutulur; bu nedenle Mersin seçildi. İlk reaktörün Cumhuriyet'in 100. yılında açılması, diğerlerinin birer yıl arayla devreye girmesi, tam kapasiteye 2026'da ulaşılması planlanıyor (sunumdaki bilgi).

### 4.3 Elektrik fiyatı ve atıklar

Yansıdaki bilgiye göre (ekrandan, 00:35:00) Türkiye, satın alma garantisi verilen miktardaki elektriğin her kilovatsaatini 12,35 sent fiyatla alacak; ayrıca elektrik fiyatlarındaki artış ve projenin geri ödemesi için 15,33 sent/kWh tavan fiyatına kadar güncellemeler olabilir. Bu durumda santral elektriğinin kWh başına fiyatı 12,35-15,33 sent aralığında olacak. Anlaşma dolar üzerinden yapıldığı için son kullanıcıya ucuz elektrik ulaşması zor görünüyor.

Nükleer atıklar konusunda (ekrandan, 00:35:00): elektrik üretimi sonrasında ortaya çıkan ciddi düzeyde zararlı atıkları ortadan kaldıracak bir teknoloji henüz yoktur; ülkeler atıkları ya kendi ülkelerinde ya da üçüncü bir ülkede depolar. Akkuyu'nun atığını Rusya almayacak, atık Türkiye'de kalacak. Net bir açıklama yapılmamış olsa da atıkların santraldeki su depolarında ya da Toroslar'da kalacağı tahmin ediliyor.

### 4.4 Eleştiriler

- **İstihdam:** istihdamın büyük kısmı inşaata bağlı olduğu için geçicidir; inşaat bitince işçilerin çoğu işsiz kalacaktır.
- **Deniz yaşamı:** yansıya göre (ekrandan, 00:40:00) Mersin'deki nükleer karşıtı bir platformun sözcüsü, reaktörün deniz suyunu alıp soğuyacağını ve aynı suyu birkaç derece ısıtarak denize vereceğini, bunun deniz canlılarının ölümüne yol açacağını ve çevre mevzuatına aykırı olduğunu söylüyor; tarım ve turizmin de etkileneceğini düşünüyor.
- **Deprem riski:** aynı kaynağa göre santral inşaatı aktif bir fay hattına yaklaşık 25 km mesafededir.

### 4.5 Soru-cevap

**Soru (hoca):** Araştırmanızda deniz yaşamına verilecek zarar ve deprem riski konusunda neler gördünüz? Son yıllarda artan orman yangınları düşünüldüğünde ayrıca bir yangın riski olabilir mi?

**Cevap:** Sunan öğrenci, konuya bakışın biraz politik olduğunu, herkesin kendi tarafına göre savlar ürettiğini söyledi. Deniz suyunun ısınmasının deniz yaşamına bir etkisi olacağının kesin olduğunu, deprem açısından ise Türkiye'nin genel olarak riskli olduğunu ama Mersin'in o kadar riskli olmadığını düşündüğünü belirtti.

**Soru (hoca):** Fukushima santrali de deniz kıyısında. Deprem kısmını bir kenara bırakırsak, orası denize zarar vermiyor muydu? Yoksa Japonlar dikkatli bir çevre değerlendirme raporu hazırlayıp biyoçeşitliliğin az olduğu bir yer mi seçtiler?

**Cevap:** Sunan öğrenci, Akkuyu'nun çevre değerlendirme raporunun eksik olduğu gerekçesiyle hukuki davalar sürdüğünü, Japonya'nın büyük olasılıkla daha ciddi önlemler aldığını söyledi. Ayrıca Akdeniz'in okyanusa göre küçük ve kapalı olduğunu, Japonya'daki santralin ısıttığı suyun okyanusta daha kolay dağıldığını, Akdeniz'de etkinin daha ciddi olacağını belirtti.

Hoca buna Akdeniz'de endemik türlerin de olabileceğini ekledi. Endemik tür, yalnız belirli bir bölgenin koşullarına özgü olarak yaşayan türdür; yağmur ormanlarındaki çeşitli canlılar ya da Avustralya'daki koalalar gibi.

**Soru (hoca):** Nükleer atıkların yönetimi konusunda bir şey okudunuz mu?

**Cevap:** Sunan öğrenci, gelişmiş ülkelerin atıkları depolamak yerine yeniden işleyip kullanma yoluna gittiğini, bunun daha maliyetli ama çevre açısından daha güvenli olduğunu söyledi. Kullanılamayan atıklar insanlardan uzak yeraltı depolarında saklanıyor. Bu depolar etik tartışmalara da yol açıyor: yüz binlerce yıl sonraki insanlara tehlikeli bir miras bırakılıyor ve girişlerine, gelecekte onları açmamaları için nasıl uyarı işaretleri konacağı tartışılıyor. Genel kanı, en güvenli yöntemin insanlardan uzak, yeraltında depolama olduğu yönünde.

Hoca, bu tür konularda popüler bilim kanallarında bir teorik fizikçinin nükleer atıklar, yenilenebilir enerji ve santral güvenliği üzerine aydınlatıcı anlatımlarının olduğunu belirterek bu kaynakları önerdi.

### 4.6 Hocanın eklemesi: fisyon ve füzyon

**Soru (hoca):** Bugünkü santraller fisyon (parçalanma) kullanıyor. Bunun tersi olan füzyon (birleşme) teknolojisine baktınız mı?

**Cevap:** Sunan öğrenci, bu konuda bazı videolar izlediğini, Çin'in bu teknoloji üzerinde çok çalıştığını, bütün dünya ülkelerinin ortak çalıştığı bir füzyon merkezi olduğunu, ama ayrıntılı teknik bilgisinin olmadığını söyledi; füzyonun geleceğin teknolojileri arasında olduğunu belirtti.

> **Ders sonrası not:** Öğrencinin sözünü ettiği uluslararası ortak füzyon projesi büyük olasılıkla Fransa'nın güneyinde (Cadarache) kurulan ITER'dir; altyazıda yer adı bozuk geçiyor.

Hoca iki tepkimeyi şöyle karşılaştırdı:

- **Fisyon:** büyük bir atom çekirdeğinin daha küçük parçalara ayrılmasıyla enerji açığa çıkar. Tepkime bir kez kontrolsüz başlarsa parçalanmalar sürekli devam eder; nükleer enerjinin güvenlik sorunu büyük ölçüde buradan kaynaklanır.
- **Füzyon:** güneşin çekirdeğindeki gibi çok sıcak ortamlarda hafif çekirdeklerin birleşmesidir. Tepkimeyi sürdürmek için gereken sıcaklık, basınç ya da manyetik ortam bozulursa tepkime kendiliğinden söner. Bu yüzden ne kontrolsüz tepkime ne de (uzun ömürlü) atık sorunu vardır.

Hocaya göre füzyonun bugünkü sorunu enerji dengesidir. Birleşme tepkimesi için gereken sıcaklık, basınç ve manyetik ortamı oluşturmak çok fazla enerji ister. Sisteme bütün olarak bakıldığında, örneğin 10 birim enerji verilip 8 birim enerji alınır; yani enerji üretilmez, kaybedilir. Deneylerde açıklanan kazançlar çoğu zaman yalnız güç üreten çekirdek bölüme aittir; soğutma ve manyetik sistemler hesaba katıldığında füzyon henüz bir enerji üretme yöntemi değildir. Hoca, teknoloji 50-100 yıl içinde uygulanabilir hâle gelirse nükleer enerjinin güvenlik sorununun büyük ölçüde kalkacağını, fosil yakıt bağımlılığının azalacağını söyledi.

> **Ek bilgi (derste anlatılmadı):** Füzyon deneylerinde başarı genelde $Q$ kazanç katsayısıyla ifade edilir: tepkimeden çıkan füzyon gücünün plazmaya verilen ısıtma gücüne oranı. $Q>1$ yalnız plazma için bir kazanç gösterir; tesisin bütün elektrik tüketimi hesaba katıldığında net enerji üretmek için çok daha yüksek bir $Q$ gerekir. Hocanın "çekirdek bölümüne bakıyorlar" uyarısı bu ayrımla ilgilidir.

### 4.7 Hocanın eklemesi: yenilenebilir enerjinin sınırı

Hoca, derste daha önce sürdürülebilir kalkınma ve yenilenemeyen kaynakların dikkatli kullanımından söz edildiği için nükleer enerjiye alternatif olarak güneş ve rüzgâr enerjisine de değindi. Türkiye'nin bu konuda doğal bir avantajı vardır. Ancak yenilenebilir enerjinin en büyük sorunu, enerjinin oluştuğu anda kullanılması gerekliliğidir: rüzgâr estiğinde ya da güneş parladığında üretilen enerji hemen şebekeye verilmelidir, oysa şebeke her zaman o kadar yüksek güç talep etmeyebilir. Bu yüzden hocaya göre yenilenebilir enerji tek başına ciddi bir alternatif gibi görünmüyor; yine de payı mümkün olduğunca artırılmalıdır. Kaynakların en verimli olduğu ülkelerde bile ihtiyacın tamamen bu kaynaklardan karşılanması zor görünüyor.

## 5. Sunum 4: App Store Optimization (Google Play)

### 5.1 ASO nedir?

App Store Optimization (ASO), uygulamanın mağazadaki görünürlüğünü artırarak daha fazla indirme almasını sağlama çalışmasıdır. Sunumda Google Play'e odaklanıldı ve giriş seviyesinde bilgi verildi.

Bir mobil uygulama kullanıcısının yaşam döngüsü beş aşamada sınıflandırılabilir: kullanıcıyı edinme (acquisition), aktifleştirme, elde tutma (tekrar tekrar kullanma), tavsiye ve gelir. ASO bunlardan edinme aşamasıyla ilgilenir.

Edinme yalnız ASO ile olmaz; reklam vererek de indirme alınabilir, ama bunun maliyeti vardır. ASO ile elde edilen indirmeler organiktir: kullanıcı mağazada kendisi arama yapıp uygulamayı bulur ve indirir. Organik indirme ücretsiz olduğu için özellikle bireysel geliştiriciler için önemlidir. Reklamlı uygulamalar arama sonuçlarının en üstünde listelenir; organik indirmede hedef, reklamsız olarak üst sıralara çıkmaktır.

### 5.2 Anahtar kelime araştırması

Kullanıcının arama çubuğuna yazdığı kelimeye anahtar kelime (keyword) denir. Hedeflenen anahtar kelimelerde ilk üç sırada çıkmak çok önemlidir, çünkü indirmelerin büyük kısmını ilk üç uygulama alır. Bütün kelimeler hedeflenemez; önce araştırma yapılır. Yansıdaki dört soru (ekrandan, 00:50:00):

- Uygulamamızın hangi anahtar kelimelerde listelenmesini istiyoruz?
- Bu anahtar kelime uygulamamızla ne kadar alakalı?
- Bu anahtar kelime yeterli hacme sahip mi (yeterince aranıyor mu)?
- Bu anahtar kelimede üst sıralara çıkmanın zorluk derecesi ne?

Alakasız kelimelerde listelenmek olumsuz sonuç doğurabilir; hiç aranmayan bir kelimede listelenmenin de anlamı yoktur. Hacim ve zorluk bilgisini geliştiricinin kendisi elde etmesi zordur; bunun için ücretli ve ücretsiz ASO araçları kullanılır (bazıları öğrenci geliştirici paketleriyle bir yıl ücretsiz kullanılabilir). Bu araçlarda bir kelime arandığında görünürlük (hacim) puanı ve zorluk derecesi görülür; alaka düzeyini geliştirici kendisi belirler.

### 5.3 Kısa ve uzun kuyruklu anahtar kelimeler

Anahtar kelimeler uzunluklarına ve içerdikleri ayrıntıya göre kısa kuyruklu (short tail) ve uzun kuyruklu (long tail) olarak ayrılır. Uzun kuyruklu kelimelerin arama hacmi daha düşüktür, çünkü daha fazla kelime içerirler; ama daha ayrıntılı oldukları için zorlukları da düşüktür ve üst sıralara daha kolay çıkılır. Dönüşüm oranları da daha yüksektir.

Sunumdaki örnek: "günlük" ve "şifreli günlük". "Şifreli günlük" daha uzun ve ayrıntılıdır (uzun kuyruklu), arama hacmi daha düşüktür, çünkü "günlük" araması hem şifreli hem şifresiz uygulamaları kapsar. Ama "şifreli günlük" yazarak arayan kişi tam olarak bunu istediği için uygulamayı indirme olasılığı daha yüksektir.

### 5.4 Önceliklendirme

Her anahtar kelimenin hacim ve zorluk puanları not edildikten sonra hangi kelimelerin önce hedefleneceğine karar verilir. Hedef, alakası yüksek, hacmi yüksek, zorluğu düşük kelimelerdir. Bunun için arama terimi değeri (Search Term Value) adıyla basit bir formül kullanılabilir:

$$\text{Arama terimi değeri} = \frac{\text{hacim puanı} \times \text{alaka düzeyi}}{\text{zorluk derecesi}}$$

Kelimeler bu değere göre büyükten küçüğe sıralanır; en üsttekiler öncelikle hedeflenir.

### 5.5 Anahtar kelimelerin yerleştirilmesi

Google Play'de uygulama adı (başlık), kısa açıklama ve uzun açıklama indekslenir; geliştirici hesabı adı, paket adı ve kullanıcı yorumları da indekslenir, ama giriş seviyesinde başlık ve açıklamalara odaklanmak gerekir. App Store ve Google Play farklı alanları indeksler. Karakter sınırları:

- Uygulama adı: 30 karakter.
- Kısa açıklama: 80 karakter.
- Uzun açıklama: 4000 karakter.

Başlık ve kısa açıklama daha kısıtlı olduğu için daha verimli kullanılmalı; en önemli anahtar kelimeler buralara konmalıdır. Uzun açıklamada her anahtar kelime birkaç kez (sunuma göre 3-5 kez) kullanılabilir; ilk paragraflar daha çok indekslendiği için önemli kelimeler başa yazılmalıdır. Cümleler ve paragraflar anlamlı olmalıdır: kelimeleri arka arkaya dizmek algoritma tarafından fark edilebilir ve sıralama yükselmek yerine düşebilir.

Yansıya göre (ekrandan, 00:55:00) Google Cloud Natural Language API ile yazılan metinde hangi kelimelerin indekslenme olasılığının daha yüksek olduğu görülebilir. Bu alanlar insanların okuması için hazırlanmış olsa da uygulamayı öne çıkaracak olan algoritmadır; bu yüzden öncelik makinenin metni nasıl değerlendireceği olmalıdır.

### 5.6 Görünürlükten indirmeye

Anahtar kelimelerde üst sıraya çıkmak ilk aşamadır; ardından kullanıcının uygulamayı indirmesi gerekir:

- **Arama sonuç listesi:** uygulamayı diğerlerinden ayıran en önemli öğe ikondur. Altındaki yıldız puanı da önemlidir; sunuma göre 4'ün altındaki uygulamaların indirilme oranı çok düşer, 4,5'in üstü daha da iyidir. Uygulama boyutu da etkendir. Puan için kullanıcıdan doğru zamanlarda yıldız ve yorum istenmelidir.
- **Uygulama sayfası:** en önemli etken ekran görüntüleridir. Kullanıcının sayfayı kaydırmadığı varsayılırsa ilk üç ekran görüntüsü görünür; verilmek istenen mesaj bu üç görüntüde verilmelidir.
- **Yorumlar:** kararsız kullanıcı yorumlara bakar; çok sayıda olumlu yorum ve yüksek puan dönüşümü artırır. Uygulamanın ilk yayın döneminde çevreden yorum ve yıldız istemek olumlu katkı yapar.

### 5.7 Ek öneriler

- Ne kadar çok dile çeviri eklenirse o kadar çok anahtar kelimede indekslenme olasılığı artar; her dil farklı bir anahtar kelime listesine hitap eder ve her dil için ayrı ASO çalışması gerekir. Öncelik gelirin ve dönüşümün yüksek olduğu ülkelere (örneğin ABD, Japonya, Almanya ve diğer Avrupa ülkeleri) verilebilir.
- ASO bir süreçtir: değişikliklerin sonucunu görmek için bir-iki ay beklemek, sonra duruma göre yinelemek gerekir; sunuma göre indekslenme için sekiz hafta idealdir.
- Mağazaya düzenli güncelleme göndermek, algoritmanın uygulamayı aktif (ölü olmayan) bir uygulama olarak görmesini sağlar ve indekslenme olasılığını artırır.

Sunan öğrenci konuyu, bilgisayar mühendisliği öğrencilerinin mobil uygulama geliştirip yayınlayabileceğini düşünerek seçtiğini; yalnız Google Play tarafında deneyim edindiği için bu mağazayla sınırladığını belirtti (ekrandan, 01:00:00).

## 6. Sunum 5: Şeker Tüketimi ve Sağlığa Etkileri

### 6.1 Şekerin tarihi

Sunuma göre şeker ilk kez Hindistan'da şeker kamışından elde edildi. İnsanlar yemeklerini tatlandırmak için bal kullanıyordu, ama her şeye yetecek kadar bal bulamayınca yeni bir şeker kaynağı aradılar; şeker kamışı insanlık ve ekonomi tarihinde önemli gelişmelerin başlangıcı oldu. Hindistan'dan İran'a, oradan Batı'ya taşındı. Araplar İran'ı aldıklarında buradaki şeker sanayiyle tanıştı ve onu geliştirdi; böylece şeker Avrupa'ya ulaştı ve Avrupa şeker ticaretiyle büyük yol aldı. İspanyollar ve Portekizliler 15. yüzyılda Güney Amerika'da, özellikle Brezilya'da şeker kamışı üretmeye başladı.

### 6.2 Doğal şeker ve ilave şeker

Tüketilen besinlerin neredeyse hepsi şeker içerir. Meyve ve sebzelerdeki şeker sağlık için tehdit oluşturmaz; hücrelerin enerji kaynağıdır. Asıl sorun ilave şekerdir. İlave şeker gıdaları daha lezzetli yapar ve raf ömrünü uzatır; renkli içecekler, tatlandırıcılar, fırın ürünleri, pastalar, fast food ve alkollü içeceklerde bulunur. Sunuma göre ilave şeker yüksek tansiyon, kalp krizi ve sağlıksız kilo alımına yol açar.

Uzmanlara göre günlük alınan kalorinin en fazla %10'u ilave şekerden gelmelidir. Sunumdaki örnek (python ile doğrulandı):

- Günlük alım 2000 kcal ise bunun %10'u $2000 \times 0{,}10 = 200$ kcal'dir.
- Şekerin gramı yaklaşık 4 kcal olduğundan (ara adım eklendi) $200 / 4 = 50$ g ilave şeker demektir.

Sunuma göre günlük kalorisinin büyük bir kısmını ilave şekerden alan kişilerde kalp hastalığı riski %38 daha yüksektir. <!-- BELİRSİZ: Bu araştırmadaki oran altyazıda bozuk ("%17-20.000"); büyük olasılıkla %17-21 gibi bir aralıktır, karesi yok. -->

### 6.3 Şeker ve beyin

Şekerli bir yiyecek yendiğinde dildeki tat reseptörleri beynin farklı bölgelerine sinyal gönderir. Beyin kabuğunun farklı bölgeleri acı, tuzlu, umami ve tatlı gibi farklı tatları işler. Tatlı sinyali beynin ödül mekanizmasını etkinleştirir; ödül mekanizması beynin birkaç farklı bölgesi arasındaki karmaşık bir ağdır ve teşvik edicidir, yani davranışı yeniden yapma isteği uyandırır. Böylece yeniden şeker tüketme isteği doğar ve döngü sürer. Ödül mekanizmasının çok sık etkinleşmesi kontrol kaybına, tekrar tekrar isteme ve şeker toleransının artmasına yol açar.

Yansıdaki özet (ekrandan, 01:05:00): şeker beyne dopamin sinyali gönderir ve bağımlılık yaratır. Kişi yorgun ya da kötü hissettiğinde şekerli bir şey yiyip mutlu olduğu için şekerin mutluluk getirdiğine inanır; ama dopaminin verdiği mutluluk geçicidir. Tolerans arttıkça daha fazla şeker tüketilir ve bu bağımlılığa dönüşür.

### 6.4 Şekeri bırakmak

Yansıya göre şekeri kesmek ilk zamanlarda düşük ruh hali, uyku bozukluğu ve baş ağrılarına sebep olur. Öneriler: şekeri yavaş yavaş azaltmak, öğün aralarında şeker yerine meyve tüketmek, işlenmiş ve paketlenmiş gıdalardan uzak durmak (örneğin hazır sos almak yerine evde yapmak).

Hoca, şekerin gerçekten bir bağımlılık olduğunu, bağımlılıkla baş etmenin yolunun tüketimi kontrollü ve yavaş yavaş azaltmak ve alternatifler kullanmak olduğunu, ama bunun kolay olmadığını ekledi.

## 7. Sunum 6: Stockholm Sendromu

### 7.1 Olay ve tanım

Sunum, sendroma adını veren olayla başladı: İsveç'te bir bankada soygun sırasında soyguncular dört kişiyi rehin alır. Rehin alma bir hafta sürer, polis müdahale edemez. Sonunda polis müdahale edecekken rehineler soyguncuların önüne atlayıp kendilerini siper eder ve vurulmalarını istemez. Olay Stockholm'de yaşandığı için sendrom bu adı aldı. Rehinelerden biri sonradan, soyguncunun kendisini öldürmeyeceğini, yalnız bacağından vuracağını söylediğini ve bunu ne kadar nazik bulduğunu anlatmıştır.

Stockholm sendromu, rehinenin kendisini rehin alan kişiyle duygusal bir bağ kurmasıdır; bu bağ sempati, empati ya da sevgi olabilir.

### 7.2 Hangi durumlarda yaşanır?

- Mağdurun hayatta kalmasına dair bir tehdit hissetmesi.
- Mağdurun saldırgandan küçük bir kibarlık ya da nezaket görmesi (bu tek başına yeterli olabilir).
- Mağdurun kurtarılma umudunun olmaması, kaçamayacağını kabullenmesi.
- Mağdurun dış dünyadan yalıtılmış bir durumda olması.

### 7.3 Örnekler

Sunumda iki örnek anlatıldı. İlkinde bir örgüt tarafından kaçırılıp bir dolaba hapsedilen bir kadın, kendisine gösterilen tek iyi davranış (nefes alması için dolabın kapağının biraz aralanması) sonrasında örgüte bağlanır, sonra bir banka soygununa silahlı olarak katılır ve grubun kendisini özgür hissettirdiğini söyler. İkincisinde yıllarca bir çift tarafından alıkonulan bir kız, kaçma fırsatları olmasına rağmen kaçmaz ve onlara bağlılığını ifade eder.

### 7.4 Açıklamalar

Sunumda sendromun net bir açıklaması olmadığı, ama üç açıklamanın öne çıktığı belirtildi:

- **Bilişsel uyumsuzluk kuramı:** kurtulamayacağını düşünen bir kişi uzun süre mutsuz kalacaktır. Saldırgana karşı iyi duygular beslerse içinde bulunduğu süreç onun için katlanılır hâle gelir; bir anlamda uzun süreli mutsuzluktan kaçmış olur. <!-- BELİRSİZ: Altyazıda "bilgisayar uyumsuzluk teorisi" geçiyor; bağlama göre bilişsel uyumsuzluk kuramı olarak düzeltildi. -->
- **Sosyal psikolojik açıklama** (ekrandan, 01:10:00): mağdur saldırganla özdeşim kurarsa sevgi ya da dostluk gibi bir durum oluşabilir. Bu dostluk, lideri takip etme ve ona uyum sağlama gibi grup dinamiklerindeki kavramlarla açıklanabilir; mağdur saldırganı ortamın lideri olarak görür.
- **Psikodinamik açıklama:** saldırgan mağdurla diyaloğa girip geçmişini ya da kendi mağdur olduğu bir anısını anlatırsa, mağdur onu da bir kurban olarak görebilir; dayanışmayı artırmak için ona acıyabilir, destek olmak isteyebilir.

### 7.5 Lima sendromu

Lima sendromu, Stockholm sendromunun tersi olarak tanımlandı: tutsağın kaçırana bağ kurması Stockholm sendromuysa, kaçıranın kaçırdığı kişiye bir şeyler hissetmesi ve bağ kurması Lima sendromudur. Sunumda iki yönlü bağı anlatan bir film örnek gösterildi; hoca filmi kendisinin de izlediğini, ama ona bu gözle bakmadığını söyledi.

## 8. Sunum 7: Deniz Hıyarları

### 8.1 Biyolojik özellikler

Deniz hıyarları görünüş olarak sosise, salatalığa ve patlıcana benzer; bu yüzden deniz hıyarı ya da deniz patlıcanı diye adlandırılır. Derisi dikenliler şubesindendir, vücutlarında yüksek oranda protein bulunur. İnce uzun yapılıdır; bir ucunda ağız, diğer ucunda anüs yer alır.

- Tüp ayaklara sahiptir ve bu yüzden yavaş hareket eder. Yaklaşık 1500 türü vardır; tüp ayağı olmayan türler deniz dibinde sabit yaşar.
- Kendini yenileme özelliği vardır.
- Yumurtayla ürer; erkek ve dişi birbirine çok benzer, bazı türler çift cinsiyetlidir.
- Plankton ve çamurdaki organik maddelerle beslenir; çeşitli renkleri, saydam türleri vardır.
- Birçok tür büyük miktarda tortu tüketerek yaşar ve böylece otçul canlılar için daha uygun besinler üretir.
- İçindeki suyu püskürterek çakıl taşı kadar küçülebilir.
- Vücudundaki özel bir kolajen yapısı sayesinde bazı türler kendini sıvılaştırabilir. Bunu genelde bir tehdit karşısında dar aralıklardan geçmek, yani hayatta kalmak için yapar; sonra eski hâline döner.

### 8.2 Ekosistemdeki rolü

Yansıdaki bilgiye göre (ekrandan, 01:15:00) deniz hıyarı "denizlerin çöpçüsü" olarak tanımlanır, kirliliği yiyerek beslenir. Bir deniz hıyarı günde 350 gram, yılda 120-150 ton kumu ağır metal maddelerden arındırır. Oksijen sağlayan deniz çayırlarını temizlerken deniz suyunu süzen pinaları da temizleyerek filtre görevi görür. Bu nedenle "denizin akciğerleri" olarak anılır; yok olmaları denizin kendini temizleyememesi anlamına gelir. Deniz tabanını santim santim tarayarak havalandırır ve ekosistemin güçlenmesi için önemlidir.

> **Ders sonrası not:** Yansıdaki iki rakam birbiriyle tutarlı değildir: günde 350 g, yılda $350 \times 365 \approx 128$ kg eder, 120-150 ton değil. Yıllık rakam büyük olasılıkla tek bir hayvan için değil, bir popülasyon ya da alan için verilmiştir veya birim yanlıştır.

### 8.3 Tüketim ve avcılık

Deniz hıyarı Uzak Doğu mutfağında çok tüketilir. Proteince zengin olduğu için Güneydoğu Asya ve Avustralya kıyılarında yaşayan insanlar onu çok tüketir; bu bölgelerde deniz suyunda pişirilir, başka yerlerde tatlı suda kaynatılıp çorbası yapılır. Pasifik bölgesindeki birçok ülkede yıllardır geleneksel ve ticari olarak kullanılır.

Sunuma göre Türkiye'de deniz hıyarı balıkçılığı 1996'da başladı. Ticari değeri yüksektir: bazı türlerin kilosu 25 dolarken bazı türlerin tanesi 150 dolara satılır. Avcılık artınca önce tam yasak getirildi; ama yasak döneminde kaçak avcılığın arttığı görüldü. Bunun üzerine belirli aylarda (sunuma göre Kasım'dan Nisan'a) belirli miktarda ve bakanlık izniyle avcılık serbest bırakıldı.

Sunan öğrenci, denizlerdeki kirlilik ve Marmara Denizi'nde yaşanan deniz salyası (müsilaj) olayı nedeniyle bu konuyu seçtiğini söyledi. Sunuma göre deniz hıyarları Türkiye'de yalnız Ege Denizi'nde bulunur ve Ege'de müsilaj görülmemesinin bir nedeni olarak gösterilebilir; ama Ege'de de sayıları azalıyor. İhracat geliri sunuma göre 2014'te yaklaşık 600 bin dolardan 2016'nın ilk on bir ayında 7 milyon dolara çıktı; resmî ihracat verileri 2014'ten itibaren tutuluyor.

> **Ders sonrası not:** Deniz hıyarlarının müsilajı önlediği sunumdaki bir yorumdur; büyük olasılıkla kesin bir bilimsel sonuç olarak alınmamalıdır.

Hoca, olağanüstü koşullarda yaşayabilen canlılara ekstremofil denildiğini hatırlattı ve tardigradları (su ayıları) örnek verdi; meraklı öğrencilerin bu iki kavramı araştırmasını önerdi.

## Örnek Sorular

Bu derste ekranda soru gösterilmedi. Aşağıdaki sorular sunumlardan sonra hocanın sözlü olarak sorduğu sorulardır; cevaplar sunumu yapan öğrencinin ya da hocanın derste verdiği cevaplardır.

1. (derste sözlü, 00:15:30) Ekran kartlarındaki paralel işlemciler ve tensor çekirdekleri oyun dışında, makine öğrenmesi ve yapay zekâ uygulamalarında nasıl kullanılabilir?
   > **Derste verilen cevap:** Sunan öğrenci, güçlü bir kartın görüntü işleme gibi işlerde hesapları çok hızlandırdığını söyledi. Hoca, makine öğrenmesi içeren bir bitirme projesinde TensorFlow tabanlı hızlandırmanın araştırılmasını ve farklı kartlarla elde edilen başarımın raporlanmasını önerdi.

2. (derste sözlü, 00:27:33) Ağır sanayi 100 dB, gök gürültüsü 110 dB ise aralarında %10 mu fark vardır?
   > **Derste verilen cevap:** Hoca, desibelin logaritmik bir ölçü olduğunu, bu yüzden farkın %10'dan çok daha büyük olabileceğini söyledi ve Richter ölçeğini örnek verdi.
   >
   > **Çözüm (derste verilmedi):** $L = 10\log_{10}(I/I_0)$ olduğundan $110 - 100 = 10\log_{10}(I_2/I_1)$, yani $I_2/I_1 = 10^{1} = 10$. Gök gürültüsünün ses şiddeti ağır sanayinin 10 katıdır.

3. (derste sözlü, 00:37:08) Nükleer santralin deniz yaşamına zararı ve deprem riski konusunda araştırmalarda neler var? Ek olarak bir yangın riski olabilir mi?
   > **Derste verilen cevap:** Deniz suyunun ısınmasının deniz yaşamına etkisi kesindir; deprem riski konusunda Mersin'in çok riskli olmadığı düşünülüyor; konuya bakış büyük ölçüde politik.

4. (derste sözlü, 00:38:14) Fukushima da deniz kıyısında; orada deniz yaşamına zarar yok muydu, yoksa ayrıntılı bir çevre değerlendirmesiyle biyoçeşitliliği az bir yer mi seçildi?
   > **Derste verilen cevap:** Japonya'nın büyük olasılıkla daha ciddi önlemler aldığı, okyanusa verilen ısının daha kolay dağıldığı, kapalı ve küçük bir deniz olan Akdeniz'de etkinin daha ağır olacağı söylendi. Hoca Akdeniz'deki endemik türlere dikkat çekti.

5. (derste sözlü, 00:39:11) Nükleer atıkların yönetimi nasıl yapılıyor?
   > **Derste verilen cevap:** Gelişmiş ülkeler atığı yeniden işlemeye yöneliyor; kullanılamayan atık insanlardan uzak yeraltı depolarında saklanıyor; bu depoların gelecek kuşaklar için nasıl işaretleneceği etik bir tartışma konusu.

6. (derste sözlü, 00:41:22) Füzyon (birleşme) teknolojisi nedir, fisyondan farkı ne, bugün neden kullanılmıyor?
   > **Derste verilen cevap:** Hocaya göre fisyon kontrolden çıkabilen zincirleme bir tepkimedir; füzyon ise koşullar bozulunca kendiliğinden söner ve uzun ömürlü atık üretmez. Ancak tepkime koşullarını sağlamak çok enerji ister; bütün sistem hesaba katıldığında bugün verilen enerji alınandan fazladır (örneğin 10 birim girip 8 birim çıkması).

7. (derste sözlü, 01:18:39) Olağanüstü koşullarda yaşayabilen canlılara ne ad verilir? Tardigradları duydunuz mu?
   > **Derste verilen cevap:** Hoca bu canlılara ekstremofil denildiğini söyledi ve tardigradları örnek verdi; öğrencilere iki kavramı araştırmalarını önerdi.

## Dersin Toparlaması

Bu derste yedi öğrenci sunum yaptı: ışın izlemeyi gerçek zamanlı oyunlara taşıyan RTX ve bunun performans bedelini yapay zekâyla telafi eden DLSS; teknolojiyle artan gürültü kirliliği; Akkuyu Nükleer Güç Santrali'nin teknik ve ekonomik yönleri ile çevresel eleştirileri; mobil uygulamaların mağazada görünürlüğünü artıran App Store Optimization; ilave şekerin sağlığa etkileri ve bağımlılık mekanizması; Stockholm ve Lima sendromları; deniz hıyarlarının biyolojisi ve ekosistemdeki rolü.

Hocanın sorularında ortak bir çizgi vardı: sunulan bilginin arkasındaki ölçeği ve mekanizmayı sorgulamak. Desibel örneğinde logaritmik bir ölçeğin yüzdelik farkla okunamayacağı, nükleer enerji tartışmasında fisyon ve füzyonun güvenlik ve enerji dengesi açısından farkı, yenilenebilir enerjide üretimle tüketimin eşzamanlılığı sorunu bu yaklaşımın örnekleridir. Ekran kartları konusunda da teknik bir sunumun bitirme projesindeki başarım ölçümüne nasıl bağlanabileceği gösterildi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
