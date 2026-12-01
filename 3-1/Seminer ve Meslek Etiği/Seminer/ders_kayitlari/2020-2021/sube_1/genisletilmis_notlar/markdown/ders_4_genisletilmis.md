# Ders 4 Genişletilmiş Notu: Öğrenci Sunumları: Satrançta Yapay Zeka, Parçacık Sistemleri ve Genel Kültür Konuları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Sunum Oturumunun İşleyişi
- 2. Satrançta Yapay Zeka
- 3. Bilgisayar Grafiklerinde Parçacık Sistemleri
- 4. Bir Şehir Tanıtımı: Adana
- 5. Blitzkrieg (Yıldırım Harbi)
- 6. Japonya'da Hayat ve Kültür
- 7. Elektro Gitar Nasıl Çalışır?
- 8. Öte Gezegenler
- 9. Picasso ve Dönemleri
- 10. Bill Gates ve Microsoft'un Yükselişi
- 11. Ural-Altay Dil Ailesi Tartışması

## 1. Sunum Oturumunun İşleyişi

Bu ders tamamen öğrenci sunumlarına ayrılmıştır. Her öğrenci sırası geldiğinde ekranını paylaşır ve yaklaşık 4 dakikalık bir sunum yapar; sorularla birlikte bir sunuma ayrılan süre 6 dakikadır. Hoca süreyi tutar, 3-4. dakika civarında uyarır ve sunanın toparlamasını ister. Her sunumdan sonra dinleyicilere soru sorma fırsatı verilir, bu sırada bir sonraki öğrenci ekranını paylaşmaya hazırlanır. Sunum konuları öğrencilerin kendi seçtiği genel konulardır: bilgisayar bilimiyle doğrudan ilgili konuların (satranç yapay zekası, parçacık sistemleri, Bill Gates) yanında tarih, coğrafya, sanat, fizik ve dil bilimi konuları da vardır.

> **Hocanın vurgusu:** Kısa sunumlarda süreye uymak esastır. Erken bitirmek sorun değildir; sorun olan, süreyi aşmaktır.

## 2. Satrançta Yapay Zeka

### 2.1 Satranç neden yapay zeka için bir deneme alanıdır?

Sunan öğrenci, yapay sinir ağı fikrinin 1950'lerde ortaya çıktığını ve "bu yöntemler nerelerde kullanılabilir" sorusunu doğurduğunu hatırlatarak başlar. Yapay zeka araştırmacılarının bir kısmı, insan zekasına ne kadar yakın davranılırsa yapay zekanın o kadar geliştirilmiş olacağını düşünür. Satranç; yaratıcılık, hesaplama kapasitesi ve öngörü gibi insan zekasının pek çok özelliğini sınadığı için bu amaca uygun bir deneme alanı sayılmıştır.

### 2.2 Klasik satranç programları: puanlama ve hamle ağacı

Elle yazılmış klasik satranç programı her hamleyi puanlar. İşlem kapasitesinin yettiği kadar ileriye doğru olası hamlelerden bir ağaç kurar ve bu ağaçta en yüksek puanlı hamleyi seçer. Sunumda bu ağaç "decision tree" olarak anıldı. Bu programlar 1960-70'lerde insanlarla karşılaşır ama büyük ustaları (Grandmaster, GM) yenemez ve uzun süre ses getirmez.

> **Ek bilgi (derste anlatılmadı):** Satranç programlarındaki bu yapı, makine öğrenmesindeki karar ağacından farklı olarak bir oyun ağacıdır: düğümler pozisyonları, kenarlar hamleleri gösterir. Klasik motorlar bu ağaçta minimax araması yapar ve alfa-beta budaması gibi tekniklerle sonucu değiştirmeyecek dalları atlar.

### 2.3 Kasparov, Deep Thought ve Deep Blue

Sunuma göre 1985'te dönemin dünya birincisi Garri Kasparov, dört farklı şirketin en iyi programları dahil 32 bilgisayara karşı aynı anda oynar ve 32-0 kazanır (ekrandan, 00:05:00; karede çok sayıda tahtanın önünde oynayan bir oyuncu görülür). IBM başta olmak üzere şirketler çalışmayı sürdürür; IBM'in Deep Thought adlı programı ünlü bir büyük ustaya karşı ilk galibiyeti alır.

1996'da programın yeni adı Deep Blue'dur. Deep Blue Kasparov'a karşı ilk oyunu kazanır; ancak Kasparov programın nasıl bir mantıkla oynadığını çözdükten sonra kalan oyunları alır ve maçı kazanır.

Bir yıl içinde IBM mühendisleri, ağaçta en az getirisi olan devam yollarını eleyen bir algoritma geliştirir. Öğrencinin örneği: satrançta ikinci hamlede şah sürmek gibi bir hamle neredeyse hiç yapılmaz; ama program ağacı kurarken bunu ayırt edemediği için bu hamleyi ve arkasından gelen binlerce devamı da inceler. Bu tür çok kötü dalların ağaçtan atılmasıyla programın etkin işlem kapasitesi artırılır. 1997'deki rövanş maçında Deep Blue Kasparov'u 3,5-2,5 yener.

Öğrencinin vurguladığı nokta, Deep Blue'nun mühendislerin umduğu gibi insan beyni gibi çalışmamasıdır: program yalnızca kaba kuvvetle, işlem gücüyle kazanmıştır. Bu iki tartışmayı başlatır: Kaba kuvvetle yenilebilen satranç ne kadar bir zeka oyunudur? Yapay zekanın insana benzemesi gerekir mi?

### 2.4 Öğrenen sistemler: AlphaGo, AlphaGo Zero ve AlphaZero

Son yıllarda yapay öğrenme yöntemleri yükselişe geçer. Google, satranç gibi basit algoritmalarla çözülemeyecek kadar çok olasılığı olan Go oyunu için AlphaGo'yu geliştirir. AlphaGo'ya insanların oynadığı yaklaşık 30 milyon hamle izletilir ve program 2016'da dünyanın en güçlü Go oyuncularından birini yener.

> **Ders sonrası not:** Sunumda yenilen oyuncu "dünya Go şampiyonu" diye anıldı. Go'da satrançtaki gibi tek bir resmi dünya şampiyonluğu yoktur; 2016'da yenilen oyuncu büyük olasılıkla dönemin en güçlü oyuncularından Lee Sedol'dür.

Ardından araştırmacılar, insan oyunları yerine programı kendisiyle oynatmayı dener. AlphaGo Zero adlı yeni sürüme yalnız oyunun kuralları öğretilir; program kendi kendine oynamaya başlar. Başlangıçta hiçbir şey bilmediği için çok kötü hamleler yapar, öyle ki az satranç bilen biri bile "bu ne oynuyor" diyecek oyunlar oynar. Çok sayıda oyundan sonra insan hamlelerini izleyerek eğitilen eski sürümün karşısına çıkarılır ve Go'da 100-0 kazanır. Slaytta aktarılan yoruma göre bu sonuç, insanların on yıllarda topladığı bilginin modeli kısıtlıyor olabileceğini düşündürmüştür.

> **Ders sonrası not:** Sunumda AlphaGo Zero'ya "satrancın kurallarının" öğretildiği söylendi; AlphaGo Zero Go oynar. Satranca uyarlanan genel sürüm AlphaZero'dur.

Aynı kendi kendine öğrenme yaklaşımı satranca uyarlanınca (AlphaZero) program, dönemin en güçlü satranç motorlarından Stockfish'i 100 oyunda 28 galibiyet ve hiç yenilgisiz geçer. Öğrencinin vurguladığı karşıtlık şudur: Stockfish saniyede milyonlarca pozisyon incelerken öğrenen program bunun çok küçük bir kısmını inceler ve yine de kazanır.

> **Ders sonrası not:** Sunumda Stockfish için saniyede yaklaşık 6 milyon, öğrenen program için 60 bin pozisyon dendi. Yayımlanan değerler büyük olasılıkla Stockfish için yaklaşık 70 milyon, AlphaZero için yaklaşık 80 bin pozisyondur; karşıtlığın yönü aynıdır.

### 2.5 Günümüzde satranç motorları

Satranç motorları artık büyük işlem kapasitesine ihtiyaç duymadan telefonlara kadar küçülmüştür. Oyuncular kendilerini geliştirirken hamlelerinin doğruluk puanını motorlardan alır. Dünya turnuvalarında da büyük ustaların hamleleri motorla değerlendirilir: hangi hamle ne kadar doğruydu, oyun neden kaybedildi. Öğrenci, dönemin dünya şampiyonunun bir turnuvada motora göre yaklaşık %97 doğrulukla oynadığının övgüyle karşılandığını örnek verir; yani motorun üstünlüğü artık kesin olarak kabul edilmektedir.

### 2.6 Hocanın düzeltmesi: karar ağacı ve yapay sinir ağı

Sunumdan sonra hoca, sunumda karar ağacı ile yapay sinir ağının sanki aynı şeymiş gibi anlatıldığını belirtti. Öğrenci, konu satranç olduğu için ayrıntıya girmediğini, yapay sinir ağlarından bugünkü noktaya varan süreci kısaca özetlemek istediğini söyledi.

> **Hocanın vurgusu:** Karar ağacı (decision tree) bir yapay sinir ağı değildir; farklı bir çalışma biçimi vardır.

## 3. Bilgisayar Grafiklerinde Parçacık Sistemleri

### 3.1 Tanım ve tarihçe

Parçacık sistemi, bilgisayarda bir parçacığı temel birim olarak alıp çok sayıda parçacıktan karmaşık bir sistem (ve görüntü) üretme tekniğidir. Öğrenciye göre bilgisayar üretimli görüntünün ilk kullanımlarından biri, 1970'lerde çekilen Westworld filmidir; filmde bir robotun bakış açısı bilgisayarla üretilmiş görüntüyle verilir. Bugünkü anlamda parçacık sistemiyle grafik üretimi ise bir Star Trek filminde öne çıkar.

> **Ek bilgi (derste anlatılmadı):** "Parçacık sistemi" adı büyük olasılıkla Star Trek II: The Wrath of Khan (1982) filmindeki "Genesis" sahnesini hazırlayan William Reeves'in 1983 tarihli makalesinden gelir.

Bu tekniğin zorluğu, çok sayıda parçacığın programda nasıl hesaplanacağıdır. Bunun için veri paralel hesaplama önerilmiştir; öğrenciye göre bu, GPU'nun da genel olarak temelidir. Sunumda parçacık sistemleriyle üretilmiş örnekler gösterilir: hortum, patlama, şelale. Grafiklerin yıllar içindeki gelişimini göstermek için de 1980'lerden bugüne süren bir oyun serisinin eski ve yeni görüntüleri karşılaştırılır.

### 3.2 Tek bir parçacık

Bir parçacığa eklenen temel özellikler konum, hız ve ivmedir. Örnek kodda parçacık bir nesne olarak oluşturulur ve bu özelliklerle aşağı doğru hareket eder. Parçacığa ek özellikler de verilebilir:

- Ömür (lifespan): örnekte 255'ten başlar ve her adımda azalır; parçacık giderek solar.
- Rastgele yatay hız: hızın sağa ya da sola doğru rastgele bir bileşeni olur, böylece parçacıklar farklı yönlere dağılır.

<!-- BELİRSİZ: Tek parçacığın kodu altyazıda anlatılıyor ama bu ana ait kare yok; ayrıntılar (alan adları, ömrün azalma miktarı) doğrulanamadı. -->

### 3.3 Parçacık sistemi: parçacık listesi

Aynı şey birden çok kez yapılırsa parçacık sistemi elde edilir. Bunun için önce parçacıklardan oluşan bir liste kurulur, sonra bu listeye sürekli yeni parçacıklar eklenir. Yüz parçacık eklendiğinde ekranda bir parçacık bulutu oluşur. Önemli olan nokta, bilgisayarı zorlamamak için ömrü biten parçacıkların listeden silinmesidir. Silme, `run` fonksiyonunda listenin sonundan başına doğru dolaşılarak yapılır. Ekranda gösterilen kod şöyledir (ekrandan, 00:15:00):

```javascript
function ParticleSystem(position) {
  this.particles = [];
  this.origin = position;

  this.addParticle = function() {
    this.particles.push(new Particle(this.origin));
  }

  this.addParticle = function(x,y) {
    this.particles.push(new Particle(createVector(x, y)));
  }

  this.run = function() {
    for (var i = this.particles.length-1; i >= 0; i--) {//baştan sona değil
      var p = this.particles[i];
      p.run();
      if (p.isDead()) {
        this.particles.splice(i,1);
      }
    }
  }
}
```

> **Ek bilgi (derste anlatılmadı):** Döngünün sondan başa yürümesinin nedeni şudur: `splice(i,1)` ile bir eleman silindiğinde ondan sonraki elemanların indisi bir azalır; baştan sona dolaşılsaydı silinen elemanın yerine kayan eleman atlanırdı. Kodda `addParticle` iki kez tanımlanmıştır; JavaScript'te aşırı yükleme olmadığı için ikinci tanım birincinin yerine geçer. `createVector` kullanımı, örneğin büyük olasılıkla p5.js kütüphanesiyle yazıldığını gösterir.

### 3.4 Veri paralel hesaplama ve Connection Machine

Öğrenci, tekniğin temelini 1980'lerdeki bir yaklaşıma bağlar: veriyi paylaşan çok sayıda işlemciden oluşan Connection Machine'ler. Bunlar GPU'nun öncülü olarak anılabilir. Fikir şudur: her parçacık çok küçük bir hesaplamaya tabidir; o halde çok sayıda küçük işlemci olursa, her biri bir parçacığı hesaplayarak bütün sistem aynı anda hesaplanabilir.

> **Ders sonrası not:** Sunumda Connection Machine'ler Harvard ile ilişkilendirildi. Connection Machine büyük olasılıkla MIT'de geliştirilen tasarıma dayanır ve Thinking Machines şirketi tarafından üretilmiştir.

Sunum, rastgele hareket eden ve birbirine yaklaşınca birlikte hareket etmeye başlayan parçacıklardan oluşan bir sürü (flocking) sistemi örneğiyle biter.

<!-- BELİRSİZ: Flocking örneğinin ayrıntısı altyazıda bozuk ("cruising cover"); örneğin hangi kurallarla çalıştığı anlaşılamadı. -->

## 4. Bir Şehir Tanıtımı: Adana

Bu sunum genel bilgi, tarih, coğrafya ve tarihi-turistik yerler olarak üç bölümdür.

**Genel bilgi ve tarih.** Adana, Türkiye'nin güneyinde, Akdeniz Bölgesi'nde yer alır ve nüfusça Türkiye'nin altıncı büyük ilidir. Çukurova'nın verimli toprakları nedeniyle tarih boyunca pek çok medeniyete ev sahipliği yapmıştır. Tarihi kaynaklara göre bölgede kurulan ilk devlet Kizzuwatna Krallığı'dır. Romalılar başta Taşköprü olmak üzere pek çok eser bırakmış, Ramazanoğulları da bugün hâlâ ayakta olan mimari eserler yaptırmıştır. Kurtuluş Savaşı sırasında Pozantı Kongresi'nde ulusal mücadele için önemli kararlar alınmıştır.

**Coğrafya.** Şehrin kuzeyi Toros Dağları ile çevrilidir, güneyinde Çukurova bulunur. Kuzeyde karasal, güneyde Akdeniz iklimi görülür; bu çeşitlilik tarım ürünü çeşitliliğini artırır ve Adana'yı bir tarım şehri yapar. Mersin ve İskenderun körfezleri arasında bir geçiş noktası olduğundan ticaret ve ulaşım için de önemlidir. Yaklaşık 160 km kıyısı vardır; Karataş ile Yumurtalık arasındaki koruma alanı, nesli tükenme tehlikesindeki endemik türlerin yaşadığı bir doğal alandır.

**Tarihi ve turistik yerler.**

- Taşköprü: Seyhan Nehri üzerinde, Roma döneminden kalan ve hâlâ kullanılan en eski köprülerden biri; kitabesi Adana Arkeoloji Müzesi'ndedir.
- Büyük Saat Kulesi: Klasik Osmanlı saat kulelerine örnek; 1881'de yaptırılmıştır, 32 m ile Türkiye'deki en uzun saat kulesidir (ekrandan, 00:20:00).
- Ramazanoğlu Konağı ve medresesi: hem devlet işlerinin yürütülmesi hem bey ailesinin yaşaması için yaptırılmış; 1495'ten beri ayaktadır.
- Bebekli Kilise: 1880'de yapılmış İtalyan Katolik kilisesi; tepesindeki Meryem Ana heykeli bebeğe benzetildiği için bu adla anılır.
- Tepebağ Höyük: alt katmanlarında Tunç Çağı'na ait araç gereçler bulunmuştur; şehir merkezindeki yerleşimin çok eskiye dayandığını gösterir.
- Ulu Camii: Ramazanoğulları döneminde yapılmış, Memlük ve Selçuklu mimarisinin izlerini taşır.

<!-- BELİRSİZ: Taşköprü'nün yapım tarihi altyazıda bozuk ("dördüncü yılda"); kesin tarih doğrulanamadı. -->

## 5. Blitzkrieg (Yıldırım Harbi)

Blitzkrieg (Yıldırım Harbi) uzun bir geçmişi olan ama en etkili biçimde İkinci Dünya Savaşı'nda Almanların uyguladığı bir stratejidir. Sunuma göre adımları şöyledir:

- Önce hava kuvvetlerinin uçakları bütün ulaşım ve haberleşme ağlarını ve tanklara zarar verebilecek topçu mevzilerini bombalar.
- Uçaklar cepheyi bombalarken piyadeler sis perdesi kurarak saldırının nereden geleceğini gizler.
- Sürekli saldırı altındaki düşman komutanları ve askerleri panik içinde doğru karar veremez.
- Bu kararsızlık anında tek bir noktada toplanmış hızlı ve güçlü tanklar düşmanın ana cephesine yüklenir ve cepheyi ortasından yarar.
- Yarmadan sonra tanklar hilal taktiği gibi iki yana yayılır ve düşmanı kuşatır; hareketleri kısıtlanan düşman teslim olmak zorunda kalır, kalanları piyadeler ele geçirir.

Sunuma göre bu taktikle Fransa'ya savaş açıldıktan kısa süre sonra Fransız topraklarının büyük kısmı alınmış, Paris savaşmadan bırakılmıştır. Polonya'nın başkentinin alınması iki hafta sürmüş, ilerleme o kadar hızlı olmuştur ki yürüyen piyadeler tanklara yetişememiştir.

Rusya'da taktik başlangıçta yine işe yarar ve Stalingrad'a kadar hızla ilerlenir. Ancak iklim hesaba katılmamıştır. Slayta göre panzerlere yakıt yetersizliği, ikmal yetersizliği ve hava desteği yetersizliği ciddi sıkıntı yaratmış, dondurucu soğuk tüm hareketleri kısıtlamıştır. Bir diğer neden, hava desteği kesilmiş Alman tanklarına karşı Rus komutanların savunmasıdır: yıldırım stratejisinin uygulanacağı cepheleri hava keşifleriyle çözüp geri çekilerek hem askerlerini korumuş, hem de Alman tanklarını açığa çıkarıp tanksavarların hedefi yapmışlardır; bu sürede zaman kazanıp yeniden düzen kurmuşlardır (ekrandan, 00:25:00).

> **Ders sonrası not:** Slaytta "Almanların kuşattığı Stalingrad'da 600 bin kişinin açlık ve soğuktan hayatını kaybettiği" yazıyor (ekrandan, 00:25:00). Açlık ve soğuktan bu ölçekte sivil kaybı büyük olasılıkla Leningrad kuşatmasına aittir; Stalingrad'da ise kuşatılan taraf sonunda Alman 6. Ordusu olmuştur.

## 6. Japonya'da Hayat ve Kültür

### 6.1 Coğrafya ve genel bilgiler

Japonya, Doğu Asya'da bir ada ülkesidir; başkenti Tokyo'dur, çevresinde Rusya, Kuzey ve Güney Kore, Çin ve Tayvan bulunur. Japonlar ülkelerine "Nihon" der; adın iki karakterinden biri güneş, diğeri köken anlamına gelir, bu yüzden ülke "Güneşin doğduğu ülke" olarak bilinir. Ülke dört ana bölgeye ayrılır: Hokkaido, Honshu, Shikoku ve Kyushu. Japonya yaklaşık 6852 adadan oluşur, para birimi yendir, yüz ölçümü yaklaşık 378 bin km², nüfusu yaklaşık 128 milyondur; Endonezya'dan sonra en kalabalık ikinci ada ülkesidir. Arazi çoğunlukla dağlıktır ve dağların çoğu yanardağdır; en yüksek dağ olan Fuji de bir yanardağdır. Dört mevsim belirgin yaşanır; kıyılarından sıcak ve soğuk akıntılar geçtiği için balık türü çoktur ve balıkçılık yaygındır. Pembe çiçekli sakura (Japon kiraz ağacı) genelde mart ayı civarında açar ve Japonların çok sevdiği bir görüntü oluşturur.

### 6.2 Yazı sistemi

Japoncada üç yazı sistemi kullanılır:

- Kanji: Çin'den geçmiş, kelime ve kavramları sembollerle ifade eden yazı. Semboller başlangıçta anlattıkları şeye benzer biçimde çizilmiş, zamanla bugünkü halini almıştır. Günlük kullanımda yaklaşık 2000 kanji vardır; bunların yarısı ilkokulda, yarısı ortaokulda öğretilir.
- Hiragana ve katakana: kanjiden türemiş iki fonetik hece alfabesi. Slayta göre her birinde 46 hece karakteri vardır; her karakter genellikle bir sessiz ve bir sesliden oluşur (ör. "ka"). Ek işaretlerle birlikte modern Japoncadaki tüm sesleri ifade etmeye yeter (ekrandan, 00:30:00).
- Sıradan Japonca kelimeler kanji ile birlikte hiragana kullanılarak yazılır. Katakana yabancı dillerden gelen kelimeler, yabancı yer ve kişi adları, sesler ve hayvan sesleri için kullanılır (ekrandan, 00:30:00).

### 6.3 Eğitim, oyunlar, spor ve kıyafet

Zorunlu eğitim 9 yıldır (6 yıl ilkokul, 3 yıl ortaokul), ardından lise ve sınavla üniversite gelir. Çocuklar video oyunlarını, anime ve mangayı sever; geleneksel oyunlar arasında kağıt katlayarak şekil yapma sanatı origami, renkli misketlere benzeyen ohajiki ve topaç oyunu beigoma vardır. Beyzbol ve dövüş sporları (judo, kendo, karate, sumo, aikido) popülerdir: judo rakibin ağırlığını onu yere sermek için kullanır, kendo zırh ve bambu kılıçla yapılır, sumo güreşe benzer. Geleneksel kıyafet kimonodur; kadınlarınki renkli ve desenli, erkeklerinki düz renklidir, bele "obi" denen kuşak bağlanır. Günlük hayatta rahat olmadığı için törenlerde giyilir; günlük kıyafet batı tarzıdır.

### 6.4 Özel günler

Japonya'da çok sayıda resmi tatil ve geleneksel festival vardır: yılbaşı, anayasa günü, yeşillik (çevre) günü, çocuk günü, yaşlılara saygı günü, kültür günü gibi resmi tatiller ve Bon Festivali gibi festivaller. Kız ve erkek çocuklara özel festivaller de vardır: erkek çocuklar için renkli flamalar asılır, kız çocuklar için bebeklerin sergilendiği bir tören yapılır.

## 7. Elektro Gitar Nasıl Çalışır?

### 7.1 Temel çalışma ilkesi

Elektro gitar, gövdesindeki manyetikler (pickup) sayesinde tellerdeki titreşimi yakalar, bunu elektrik sinyaline çevirir ve amfiye verir; amfi sinyali güçlendirip hoparlöre vererek ses çıkmasını sağlar. Elektro gitarın gövdesi sesin yansıyıp yükseldiği akustik bir gövde olmadığı için gitar amfiye bağlanmadan çalındığında tellerden yüksek bir ses alınamaz.

### 7.2 Manyetikler ve amfi

Manyetik, bir mıknatısın çevresine çok sayıda ince iletken tel sarılarak yapılır. Tellerin hemen altında bulunan manyetiğin manyetik alanı tellere etki eder; tel titreştiğinde bu alanda sapmalar oluşur ve bu sapma mıknatısın çevresindeki sargıda bir elektrik akımı oluşturur. Bu akım hoparlörü sürmek için çok küçük olduğundan amfi devreye girer: akımı büyütür ve istenen biçimde değiştirerek hoparlöre verir. Fişe takılan alet amfidir; elektro gitarın kendisi fişe takılmaz, ama bazı gitarlarda dahili batarya bulunabilir.

### 7.3 Manyetik tipleri

Ekrandaki slayta göre (ekrandan, 00:35:00):

- **Single coil:** Tek bobinden oluşan manyetiklerdir. Çıkış voltajı humbucker'a göre daha düşüktür. Humbucker'a göre daha canlı ve temiz sesler üretir, fakat farklı enerji kaynaklarından istenmeyen gürültü çekebilir.
- **Humbucker:** İki bobinin kutuplarının ters bağlanmasıyla oluşur. Tellerden gelen sinyalin iki katını yakalar ve daha zengin bir ses oluşturur. İki bobinden birinin çektiği istenmeyen gürültüyü, ters bağlandıkları için diğer bobin sıfırlar. Single coil'e göre daha zayıf (yumuşak) ve kapalı sesler üretir.

Single coil'in gürültü toplaması, rock ve metal müzikte çok kullanılan distortion efekti için onu pek uygun yapmaz; bu nedenle humbucker geliştirilmiştir ve bu türlerde daha çok tercih edilir. Gövdede manyetikler genellikle iki single + bir humbucker, iki humbucker ya da üç single düzeninde bulunur; humbucker genellikle köprüye (tellerin tutturulduğu yere) daha yakındır. Gövdedeki düğmelerle hangi manyetiğin kullanılacağı seçilir ve ses ayarlanır; amfinin karmaşıklığına göre üzerinde sesi değiştiren pek çok efekt seçeneği de olabilir.

> **Ek bilgi (derste anlatılmadı):** Humbucker'da iki bobin hem ters sarılı hem de mıknatıs kutupları ters yerleştirilmiştir. Dış kaynaklı uğultu (örneğin şebeke kaynaklı vınlama) iki bobinde zıt işaretli oluşup birbirini götürür; telin titreşiminden gelen sinyal ise iki bobinde aynı işaretli oluşup toplanır. Adı da "uğultuyu bastıran" anlamından gelir.

## 8. Öte Gezegenler

### 8.1 Tanım ve ilk keşif

Güneş sistemimizin dışında kalan bütün gezegenler öte gezegen (exoplanet) kategorisindedir. İlk keşif 1995'te Michel Mayor ve Didier Queloz tarafından yapılmıştır: 51 Pegasi b, güneş benzeri bir yıldızın yörüngesinde keşfedilen ilk gezegendir.

### 8.2 Radyal hız (yalpalama) yöntemi

İlk keşifte halk arasında yalpalama yöntemi denen radyal hız yöntemi kullanılmıştır. Yöntem, yıldız ile gezegeni arasındaki kütle çekiminden kaynaklanan dönme hareketine dayanır: yıldız gezegeni hareket ettirdiği gibi gezegen de yıldızı az miktarda hareket ettirir. Yıldızı gözlemlerken ondan gelen ışığın özelliklerine bakılır. Yıldız bize yaklaşırken ışık dalgaları sıkışır gibi olur; frekans artar, dalga boyu kısalır ve ışık maviye kayar. Uzaklaşırken tersi olur ve ışık kırmızıya kayar. Yıldız böyle düzenli bir ileri-geri hareket yapıyorsa, onu etkileyen başka bir cisim olmalıdır; bu cisim gezegendir.

### 8.3 Transit yöntemi

Gezegen keşfinde toplam beş yöntem vardır, ama ağırlıklı olarak ilk ikisi kullanılır. İkincisi transit yöntemidir: yıldızdan gelen parlaklık ölçülür. Parlaklık bir anda düşüp sonra tekrar yükseliyorsa yıldızın önünden bir cisim geçmektedir. Gezegen doğrudan görülmez, yorum parlaklık değişimine göre yapılır. Tek seferlik bir düşüş, cisme gezegen demek için yeterli değildir; o anda yıldızın önünden geçen başka bir cisim de olabilir. Düşüşün düzenli aralıklarla tekrarlanması gerekir. Örnek olarak NASA'nın Kepler Uzay Teleskobu'nun 2011'de Kepler-11 sistemindeki gezegenleri keşfetmesi verilir.

### 8.4 Yaşanabilir bir gezegenin özellikleri

Ekrandaki listeye göre (ekrandan, 00:40:00) yaşanabilir bir gezegende:

- Sıvı halde H$_2$O bulunmalı.
- Gezegen yaşanabilir bölge içerisinde bulunmalı.
- Sera gazları bulunmalı.
- Tektonik-volkanik hareketler atmosfer bileşimini etkileyebilir.
- Gezegen kayalık olmalı.
- Gezegenin tüm yüzeyi ışık almalı.

Slayttaki şekilde yıldıza yakın bölge "too hot" (çok sıcak), orta bölge "just right" (uygun, Dünya'nın 1-2 katı büyüklükte gezegenler), uzak bölge "too cold" (çok soğuk) olarak gösterilir (ekrandan, 00:40:00). Suyun sıvı halde bulunabilmesi için gezegenin yörüngesinin yaşanabilir bölge aralığında olması gerekir; ama bu da tek başına yetmez. Öğrencinin örneği Venüs'tür: atmosferindeki sera gazları yüzey sıcaklığını çok yüksek değerlere çıkarır. Tüm yüzeyin ışık alması, bir tarafın çok sıcak, diğer tarafın çok soğuk olmaması için gereklidir.

> **Ders sonrası not:** Sunumda Venüs'ün yüzey sıcaklığının "bin dereceye kadar" çıktığı söylendi. Venüs'ün ortalama yüzey sıcaklığı büyük olasılıkla yaklaşık 460-470 °C'dir. Ayrıca Venüs genellikle yaşanabilir bölgenin iç sınırına yakın ya da biraz içinde kabul edilir.

Sunumun sonunda üç yıldızlı bir sistemdeki gezegen, aynı sistemde yaşanabileceği düşünülen iki gezegen gibi örnekler gösterilir ve gözlenebilen gezegenlerin gökyüzünün küçük bir bölgesinde olduğu belirtilir.

## 9. Picasso ve Dönemleri

Sunum, Picasso'nun resme başlayışından itibaren geçirdiği dönemleri ve kübizm dahil en ünlü eserlerini ele alır.

**Başlangıç ve Paris.** Ressam bir babanın oğlu olan Picasso, babasının yönlendirmesiyle güzel sanatlar okuluna gider. 1901'de İspanya'dan Paris'e taşınır; Paris o dönem diğer Avrupa şehirlerinden daha özgürlükçü olduğu için kendi ülkesinde tutunamayan sanatçıların toplandığı bir yerdir. İlk yıllarda eserlerine alıcı bulamaz, maddi sıkıntı çeker ve birlikte göç ettiği arkadaşının intiharıyla ruhsal bir çöküntüye girer.

**Mavi dönem.** Bu dönemde kasvetli, hüzünlü ve dışlanmış insanları resmeder; bu, bir anlamda Picasso'nun kendini ifade etmesidir.

**Pembe dönem.** Picasso Fransızcayı öğrenmeye ve bir sosyal çevre edinmeye başlar. Resimdeki insanların yüzleri yine pek mutlu değildir, ama daha çok sirkte çalışan insanları resmeder; bu insanlar bir gelire sahip ve büyük bir gruba mensup oldukları için içlerinde biraz daha umut taşırlar.

**Kübizm.** 1906'dan sonra yenilik arayan Picasso, kübizm akımına öncülük edecek Avignonlu Kadınlar'ı yapar. Slayta göre kübizm, insanları ve diğer formları betimlerken geometrik şekiller kullanan, Pablo Picasso ve Georges Braque tarafından başlatılan bir sanat akımıdır; zamanla geometrik dokunuşlar yoğunlaşır ve soyut bir görselliğe ulaşılır (ekrandan, 00:45:00). Öğrenciye göre kübizmde üç boyutlu nesneler iki boyutlu hale getirilir ve nesne farklı açılardan bir arada görülür. Slaytta örnek olarak Rüya (1932), Avignonlu Kadınlar (1907) ve Mavi Şapkalı Kadın (1938) gösterilir (ekrandan, 00:45:00). Avignonlu Kadınlar'daki yüzler, Picasso'nun Paris'teki Etnografya Müzesi'nde gördüğü Afrika maskelerinden esinlenir. Eser ressam arkadaşlarına gösterildiğinde beğenilmez ve 1916'ya kadar sergilenmez; Picasso yine de kübist çalışmalarını sürdürür.

**Guernica ve Ağlayan Kadın.** Guernica, İspanya İç Savaşı'nda milliyetçi güçlerin yönlendirmesiyle Alman ve İtalyan uçaklarının Guernica şehrini bombalamasıyla oluşan trajediyi konu alır. İspanyol hükümeti, Paris'teki bir sergi için Picasso'dan böyle bir resim ister. Trajedinin bir boyutu da şehrin stratejik bir önemi olmamasına rağmen savunmasız insanların bombalanmasıdır. Ağlayan Kadın, Guernica'dan sonra yapılmış ve savaşın acılarını konu alan bir eserdir. Son olarak mavi dönemden ölmek üzere olan yaşlı bir insanı resmeden bir eser gösterilir.

<!-- BELİRSİZ: Mavi dönemden gösterilen son eserin adı altyazıda bozuk ("yaşlı getirdiği"); büyük olasılıkla "Yaşlı Gitarist"tir. -->

## 10. Bill Gates ve Microsoft'un Yükselişi

Sunum, Microsoft'un kurucularından Bill Gates'in kim olduğunu, şirketi bugünkü konumuna nasıl getirdiğini ve servetini anlatır.

**Erken yıllar.** Gates 1955'te Seattle'da doğmuştur. 13 yaşında bilgisayar programcılığına ilgi duymaya başlar ve okul arkadaşı Paul Allen ile boş zamanlarında yazılım geliştirir. İkisi, yakınlarındaki bir şirketin büyük bilgisayarını ücretsiz kullanabilmek için o sistemin yazılım hatalarını bulur. 1972'de ilk şirketleri Traf-O-Data'yı kurarlar; şirket trafik sayımı ve kontrol sistemi için yazılım üretip yaklaşık 20 bin dolarlık satış yapar.

**BASIC ve Microsoft.** 1970'lerin ortasında kişisel bilgisayarlar henüz ilk aşamadadır. MITS şirketinin Altair 8800 bilgisayarı (ekrandan, 00:50:00) kullanılabilir bir yazılıma sahip değildir. Gates ve Allen'ın bu makine için geliştirdiği BASIC dili sayesinde kullanıcılar kendi programlarını yazabilir. Slayta göre Microsoft, kendini mikro bilgisayarlar için yazılım geliştirmeye adayan ilk işletmelerden biridir; kısa sürede General Electric gibi şirketler devamlı müşterileri arasına girer ve Gates 1977'de, makinelerini BASIC ile donatabilmek amacıyla Apple, Tandy ve Commodore gibi kişisel bilgisayar üreticileriyle lisans sözleşmeleri imzalar (ekrandan, 00:50:00).

**İşletim sistemi ve uygulamalar.** IBM için geliştirilen işletim sisteminde Gates haklarını elinde tutar ve sistemi diğer donanım üreticilerine de satabilir. IBM uyumlu bilgisayarlar yaygınlaştıkça bu işletim sistemi standart hale gelir. Şirket 1980'lerin ortasından sonra Avrupa'da şubeler kurar. Gates işletim sistemine paralel olarak uygulama yazılımlarında da başarılı olur: Multiplan hesap tablosundan sonra 1983'te fareyi kullanan Word adlı kelime işlemci gelir. Apple'ın Macintosh'u için de Word, Excel, PowerPoint gibi uygulamalar geliştirilir. Şirket 1986'da halka açılır. İşletim sisteminin grafik arayüzlü geliştirmesi olan Windows üzerinde 1985'te çalışmaya başlanır; Gates, Windows'u daha basit ve kullanışlı hale getirmeye önem verir. Sunuma göre Gates'in serveti yaklaşık 96,5 milyar dolardır.

<!-- BELİRSİZ: MITS-BASIC anlaşması ve IBM işletim sistemi kısmının bir bölümü altyazıda bozuk; ayrıntılar doğrulanamadı. -->

## 11. Ural-Altay Dil Ailesi Tartışması

### 11.1 Teori ve terk edilmesi

Ural-Altay teorisi, Ural ve Altay dillerini (Moğolca, Tunguzca, Türkçe, Fin-Ugor dilleri vb.) tek bir dil ailesi olarak görür. 19. yüzyılda ve bazı ülkelerde 20. yüzyılın ortalarına kadar yaygın biçimde kabul edilmiştir. Zamanla teoriye destek azalmış, hatta alt grup olan Altay dillerinin kendi aralarında da genetik bir akrabalık bulunmadığı düşünülmeye başlanmıştır. Diller arasındaki tipolojik ve sözcük benzerliklerinin ortak kökenden değil, tarih boyunca diller arası alışveriş ve temastan kaynaklandığı kabul edilir. 1960'lardan bu yana en yaygın görüş şudur: Ural dilleri ayrı bir dil ailesi oluşturur; Altay dilleri ise aralarında genetik ilişki olmayan bir dil bölgesidir.

Günümüzde çoğu dil bilimci, bu diller arasındaki sondan eklemeli yapı, özne-nesne-yüklem dizilişi ve kelimelerde dil bilgisel cinsiyet olmaması gibi benzerlikleri, yakınsamayla sonuçlanan karşılıklı etkileşimle açıklar.

### 11.2 Dil birliği (Sprachbund)

Bu duruma Almanca bir terimle Sprachbund (dil birliği) denir. Tanım: coğrafi yakınlık ve dil temasından kaynaklanan ortak özelliklere sahip dil grubu. Örneğin Moğolca, Korece ve Türkçe için böyle bir birlik söylenebilir; ama bu, genetik bir akrabalık değil yalnızca ortak bir tarih gösterir. Öğrenci, sesler arasında düzenli eşleşmeler (bazı seslerin diğer Altay dillerinde de karşılığının olması) gibi örnekler gösterir; ancak bu benzerlikler bölgesel tipolojiyle ve dil birliğiyle açıklanabilir, akrabalığı kanıtlamaya yetmez. Bu tür benzerlikler, dünyanın başka yerlerinde akrabalığı olmayan diller arasında da görülebilir.

### 11.3 Teorinin Türkolojideki yeri ve bugünkü görüş

Teorinin Türkolojide önemli bir yeri vardır; yaklaşık 60-70 yıl önce Türkiye'de kabul gören Güneş Dil Teorisi'ni destekleyen dil bilimciler Ural-Altay ya da Altay teorisini de desteklemiştir. Slayta göre bu görüşü savunanlar, Altay kolunun Azerice, Türkçe, Moğolca, Mançuca ve Tunguzcadan, Ural kolunun Macarca, Fince ve Estoncadan oluştuğunu ve Korece ile Japoncanın da bu aileye ait olduğunu ileri sürmüştür (ekrandan, 00:55:00). Teorinin ortaya çıkışı, Poltava Savaşı'nda esir alınıp Sibirya'ya sürülen ve oradaki yerli halkların dilleri üzerine kitap yazan İsveçli bir subaya dayandırılır; teori 1700-1800'lerden sonra kabul görmeye başlar. Akademideki tartışma sürse de 20. yüzyılın son çeyreğinden beri genel eğilim Ural-Altay ve Altay fikrinden uzaklaşmak yönündedir.

Bugün kabul edilen aile Türk dilleri ailesidir: aynı genetik kökenden geldiği düşünülen, yaklaşık 180 milyon kişinin konuştuğu Türkçe, Azerice, Özbekçe, Uygurca, Kazakça gibi diller. Moğolca, Korece ve Macarca ile tarihi ortaklıklar bulunsa da bu diller aynı dil ailesine konmaz.

## Dersin Toparlaması

Bu derste öğrenciler kendi seçtikleri konularda kısa sunumlar yaptı. Bilgisayar bilimiyle doğrudan ilgili sunumlarda iki önemli fikir öne çıktı. Birincisi, satranç yapay zekasının kaba kuvvetli aramadan (Deep Blue) kendi kendine oynayarak öğrenen sistemlere (AlphaGo Zero, AlphaZero) evrimidir; hoca bu sunumdan sonra karar ağacının bir yapay sinir ağı olmadığını özellikle düzeltti. İkincisi, parçacık sistemlerinin çok sayıda basit birimden karmaşık görüntü üretmesi ve bunun veri paralel hesaplamaya, dolayısıyla GPU fikrine dayanmasıdır.

Diğer sunumlar fizik (elektro gitar manyetiklerinde elektromanyetik indüksiyon ve gürültü bastırma, öte gezegen keşfinde Doppler kayması ve transit yöntemi), tarih (Blitzkrieg), coğrafya ve kültür (Adana, Japonya), sanat (Picasso ve kübizm), teknoloji tarihi (Bill Gates ve Microsoft) ve dil bilimi (Ural-Altay teorisi ve dil birliği kavramı) alanlarında kısa ve süreye sığdırılmış sunum örnekleri oldu.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
