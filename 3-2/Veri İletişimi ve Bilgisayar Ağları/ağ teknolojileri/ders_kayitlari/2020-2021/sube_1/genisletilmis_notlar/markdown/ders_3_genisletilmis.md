# Ders 3 Genişletilmiş Notu: Ağ Katmanında Tıkanıklık Kontrolü (Congestion Control)

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Tıkanıklık Nedir?
- 2. Tıkanıklık Hangi Katmanların Sorunudur?
- 3. Proaktif ve Reaktif Yaklaşımlar
- 4. Goodput ve Tıkanıklık Eğrisi
- 5. Yaklaşımların Zaman Ölçeği ve Network Provisioning
- 6. Traffic-Aware Routing
- 7. Admission Control
- 8. Traffic Throttling ve Explicit Congestion Notification
- 9. Load Shedding
- 10. Hangi Paket Düşürülmeli? Milk ve Wine
- 11. Genel Değerlendirme ve Quality of Service'e Geçiş
- Örnek Sorular
- Dersin Toparlaması

## 1. Tıkanıklık Nedir?

Ders, önceki haftada işlenen yönlendirme (routing) algoritmalarının ardından tıkanıklık kontrolü (congestion control) konusuyla başladı. Hoca konuya günlük hayattan bir benzetmeyle girdi. Araç trafiğinde yollara planlanmış kapasitelerinden daha fazla araç çıkınca trafik sıkışır. Normal hızda gidilemez, varılacak yere çok gecikmeyle ulaşılır ve hareket hızı yollar için planlanan hızın çok altına düşer.

Aynı durum bilgisayar ağları için de geçerlidir. Ağ katmanının temel görevlerinden biri, bir topoloji içinde paketi çıkış noktasından hedef noktaya aktarmaktır. Özellikle ad hoc olmayan, yani kâğıt üzerinde tasarlanıp kurulan bir topolojinin tasarım sırasında belirlenmiş bir paket aktarım kapasitesi vardır. Bu kapasite aşıldığında gerçek hayattaki örneğe benzer şekilde tıkanıklık yaşanır: Ağ paketleri aktaramaz hâle gelir, hatta öyle bir noktaya gelinir ki hiçbir şey ilerlemez ve tam bir durma yaşanır. Ağ katmanı bu durumun oluşmasını engellemek ya da oluştuysa çözmek için mekanizmalara sahip olmalıdır.

## 2. Tıkanıklık Hangi Katmanların Sorunudur?

Tıkanıklık kontrolü yalnız ağ katmanında çözülebilecek bir konu değildir. Alttaki link katmanında da, ağ katmanında da, üstteki transport katmanında da önlemler alınmalıdır; konu üç katmanı birden ilgilendirir. Slayt da bunu vurgular (ekrandan, 00:15:00):

- Handling congestion is the responsibility of the Network and Transport layers working together.
  - We look at the Network portion here.
- Traffic-aware routing
- Admission control
- Traffic throttling
- Load shedding

Link katmanı bu dersin kapsamında değildir; veri iletişimi dersinde işlenir. Hoca, link katmanındaki tıkanıklık önlemlerini tazelemek isteyenlerin o dersin kaynaklarına bakmasını önerdi. Kavramlar üç katman için de çok benzerdir. Fark şudur: Link katmanı noktadan noktaya çalışır; ağ katmanı ve transport katmanı ise uçtan uca çalışır. Yönlendirmede gördüğümüz gibi paket birden fazla sıçrama (hop) ile kaynaktan hedefe ilerler.

## 3. Proaktif ve Reaktif Yaklaşımlar

Ağ katmanında tıkanıklığa karşı birkaç yaklaşım vardır. Bir kısmı tıkanıklık oluşmadan önce oluşmasını engellemeye çalışır; bunlara **proaktif** (önleyici, preventive) yaklaşımlar denir. Diğerleri tıkanıklık oluştuktan sonra durumu çözmeye çalışır; bunlara **reaktif** (tepkisel) yaklaşımlar denir.

İki türlü yaklaşımın bulunmasının sebebi, pek çok mühendislik probleminde karşılaşılan bir trade-off'tur: Bir şey olmasın diye önlem alındığında başka bir şeyden taviz vermek gerekir.

### 3.1 Proaktif yaklaşımın bedeli

Bir ağın hiç tıkanıklık yaşamadan çalışması isteniyorsa, çoğunlukla planlanan kapasitenin %100'ü kullanılmaz. Örneğin %70'inde ya da %80'inde kalınır. Böylece tıkanıklık hiç oluşmaz, ama üstte kalan %30'luk ya da %20'lik dilim faydaya dönüştürülemez.

Bunun bir sebebi beyan usulüyle çalışılmasıdır. Bir uygulama başka bir uygulamayla konuşacağı zaman "trafiğim budur, birim zamanda şu kadar bit göndereceğim" der (kilobit, megabit ya da gigabit cinsinden, ama her zaman birim zamanda). Oysa bir uygulamanın bu trafiği hiç durmadan, kesintisiz üretmesi mümkün değildir. Ses ya da görüntü akışı (streaming) gibi özel durumlarda bile bunun bir süresi vardır (5 dakika, yarım saat, 1 saat gibi); sonra trafik azalır ya da değişir. Uygulama beyanını üretebileceği en yüksek trafiğe göre yaptığı ve ağ kapasitesinden o kadar düşüldüğü için, diğer uygulamalar açısından normal şartlarda kullanılmayan, atıl duran bir kapasite oluşur.

### 3.2 Reaktif yaklaşımın gerekçesi

Atıl kapasite olmasın, ağdan daha fazla yararlanılsın denirse bu kez başka bir sorun çıkar. Tek bir uygulamadan değil, n tane uygulamadan söz ediyoruz. Öyle anlar gelir ki birden fazla uygulamanın trafik tepe noktaları (peak) tam üst üste biner. Bu ihtiyaçlar toplandığında ağın toplam paket aktarım kapasitesinin çok üzerine çıkılır ve tıkanıklık oluşur.

Evlerimizdeki internet ya da telefon servisi bu tür bir ortalama yoğunluk hesabına göre, örneğin %70 ya da %80 doluluğa göre tasarlanır. Ama bir doğal afet gibi acil bir durumda herkes yakınlarına ulaşıp durumlarını öğrenmek, mesaj atıp cevap almak ister. O zaman telefonlar meşgul sesi bile veremez, mesajlar gidemez ve bir kilitlenme yaşanır. Planlanan kullanım yüzdesinin üzerine çıkıldığında durum reaktif olarak çözülmelidir; beklenirse durum daha da kötüleşir.

### 3.3 Yöntemlere ilk bakış

Hoca, ayrıntısı sonra gelecek yöntemleri önce kısaca tanıttı:

- **Traffic-aware routing:** Bir önceki konu olan yönlendirmeyle doğrudan ilişkilidir. Akıtılacak trafiğin ne kadar olduğu bilinirse ona göre akıllı bir yönlendirme algoritması çalıştırılıp tıkanıklığın oluşması engellenebilir.
- **Admission control:** "Admission" kabul demektir. Kabul edilen şey, gönderilmek üzere bir paketin ağ katmanınca teslim alınmasıdır. Ağ katmanı belirli paket teslim alma kuralları çalıştırabilir ya da uygulamalarla bir anlaşma (uygulanacak kurallar bütünü) yapabilir. Örneğin uygulamanın karakteristiğine göre saniyede en fazla 100 (ya da 50, 1000) paket kabul eder, fazlasını kabul etmez.
- **Traffic throttling:** "Throttle" burada yavaşlatma, frenleme anlamındadır. Gelen trafik bekletilerek çıkışa verilir; böylece çıkıştaki trafik akışı girişteki akıştan düşük olur. Bunun için yavaşlatmayı yapan routerda ciddi miktarda ara bellek (buffer, tampon bellek) gerekir, çünkü giriş hızı çıkış hızından yüksektir ve aradaki paketlerin bekletileceği bir yer olmalıdır. Belleğin de bir sınırı vardır.
- **Load shedding:** Gereksiz yükten kurtulmak, yükü atmak demektir. Paketleri biriktirecek buffer alanı da kalmamış ama paketler gelmeye devam ediyorsa paketler gelmemiş kabul edilir: Paket routera kadar gelir ama oradan devam etmez.

## 4. Goodput ve Tıkanıklık Eğrisi

Bir ağa planlı kapasitesinden fazla trafik verilirse tıkanıklık oluşur, çünkü ya kayıplar başlar ya da gecikmeler yüzünden yeniden gönderimler (retransmission) artar.

### 4.1 Gecikmenin yeniden gönderime dönüşmesi

Hoca bunu connection-oriented ve connectionless servis ayrımına bağladı. Connection-oriented iletişimde iki taraf el sıkışır ve paket alışverişi yapacakları bellidir. Bir taraf paket gönderir, diğer taraf onu bekler. Paket belli bir süre gelmezse alıcı açıkça yeniden ister; ya da alıcıdan onay gitmediği için gönderici "paketin başına bir şey geldi" diye düşünüp paketi tekrar yollar. Oysa paket o sırada hâlâ iletimdedir, yalnız tıkanıklık yüzünden daha yavaş ilerlemektedir. Ağ açısından bunun görünen sonucu çok basittir: Ağdaki paket sayısı artar.

### 4.2 Throughput ve goodput

Throughput (verim), bir sistemden akıp geçen iş miktarıdır: girdi gelir, işlenir, çıkışa verilir. Burada ise **goodput** terimi kullanılır: Olması gereken zaman sınırları içinde gitmesi gereken hedefe aktarılabilen paket miktarı. Slayttaki ifade "Goodput (=useful packets) trails offered load" şeklindedir (ekrandan, 00:30:00).

### 4.3 Eğrinin okunması

Slayttaki grafik (ekrandan, 00:30:00):

- Yatay eksen: Offered Load (packet/sec), yani ağa sunulan yük.
- Dikey eksen: Goodput (packets/sec).
- Kesikli yatay çizgi: Capacity of the network.
- **Ideal:** Kapasite çizgisine kadar doğrusal artış, sonra kapasitede düz devam.
- **Desirable response:** Bir yere kadar doğrusal, sonra kapasiteye asimptotik olarak yaklaşan eğri.
- **Congestion collapse:** Bir tepe noktasından sonra hızla düşen eğri.
- **Onset of Congestion:** Eğrilerin birbirinden ayrıldığı, pembe elipsle işaretli bölge.

Eğrinin başındaki doğrusal kısımda yük arttıkça hedefe teslim edilen paket de aynı oranda artar; ne gecikme, ne kayıp, ne de yeniden gönderim vardır. İdeal durumda bu doğrunun kapasite çizgisine kadar hiç eğilmeden gidip sonra orada ilerlemesi gerekirdi. Bu mümkün değildir: Hatalar, onlara bağlı kayıplar ve yeniden gönderimler mutlaka olur. Anlık sıçramalar bile ağın taşıyabileceği yükü oynatıp onu denge noktasından çıkarır, salınımlar oluşur ve sonunda tıkanıklık yaşanır.

Hoşumuza giden eğri "desirable response"tur: Belli bir yere kadar doğrusal gider, sonra maksimum kapasiteye hiç ulaşmadan, ona sonsuza dek yaklaşan bir kuyruk gibi ilerler. Tıkanıklık kontrolü bunu sağlamaya çalışır. Düzgün önlem ve kontrol yapılmazsa "congestion collapse" yaşanır: Ağ tıkanıklık yüzünden çöker.

> **Hocanın vurgusu:** Pembe elipsle gösterilen bölge çok önemlidir; kontrol için ne yapılacaksa orada yapılmalıdır. Bu bölgeye tıkanıklığın başlangıcı (onset of congestion) denir; bir adım ötesinde artık tıkanıklık ve kontrolsüzlük vardır.

## 5. Yaklaşımların Zaman Ölçeği ve Network Provisioning

Proaktif yaklaşımlara preventive (önleyici) yaklaşımlar da denir, çünkü bazı şeyler kâğıt üzerinde tasarım yapılırken belirlenir. Slayt yaklaşımları bir eksen üzerinde sıralar (ekrandan, 00:35:00):

```text
Network must do its best with the offered load
  - Different approaches at different timescales
  - Nodes should also reduce offered load (Transport)

Slower (Preventative) <------------------------------------> Faster (Reactive)
   Network        Traffic-aware   Admission   Traffic      Load
   provisioning   routing         control     throttling   shedding
```

### 5.1 Network provisioning

Ad hoc olmayan, yani düğümlerin o an telsiz olarak birbirleriyle haberleşip dinamik bir topoloji oluşturmadığı, topolojinin önceden planlandığı her ağ düzgün planlanmalıdır. Her ağda giriş hatları ve çıkış hatları vardır. Giriş hatlarının toplam kapasitesinin çıkış hatlarınca karşılanabileceğinden mutlaka emin olunmalıdır. Hocanın "network provisioning" dediği budur: ağın planlanması ve konumlandırılması. Bu baştan düzgün yapılmazsa, ağın ömrü boyunca farklı senaryolarda ciddi tıkanıklıklar yaşaması işin doğasındadır. Ama düzgün yapmanın da bir bedeli vardır: maliyeti çok artırır.

### 5.2 Layer 3 switch örneği

Hoca bunu ağ katmanında anahtarlama yapan, router gibi çalışan layer 3 switchlerle anlattı. Böyle bir switchin giriş hatları ve bir üst seviyeye bağlanan çıkış hatları (uplink) vardır.

- Verilen: 48 adet 1 Gbit/s giriş portu; 4 adet 10 Gbit/s uplink.
- Giriş tarafının toplamı: $48 \times 1 = 48$ Gbit/s.
- Dört uplinkin hepsi etkin olsa bile çıkış toplamı: $4 \times 10 = 40$ Gbit/s.
- Aradaki fark: $48 - 40 = 8$ Gbit/s.

Bu durumda switchin kalitesi devreye girer. Switch aradaki 8 Gbit/s'lik farkı bufferlamak zorundadır, ama sonsuz buffer olamayacağı için bunu ancak belli süreler için yapabilir. Buffer yetmezse ve alttaki 48 uygulama aynı anda 1 Gbit/s gönderirse tıkanıklık yaşanır. Dört uplinkten yalnız biri, ikisi ya da üçü kullanılırsa (10, 20 ya da 30 Gbit/s) durum daha da kötüleşir. Kaç uplink kullanılacağı tamamen bütçeye bağlıdır. 25, 50 ya da 100 Gbit/s uplinkli daha üst modeller de vardır, ama onların da maliyeti vardır.

> **Ek bilgi (derste anlatılmadı):** Giriş kapasitesinin çıkış kapasitesine oranına "oversubscription oranı" denir. Bu örnekte oran $48/40 = 1{,}2:1$'dir. Erişim katmanı switchlerinde bu oranın 1'den büyük tutulması, bütün portların aynı anda tam hızda göndermediği varsayımına dayanır.

> **Hocanın vurgusu:** Alttaki uygulamaların kaç tanesinin aynı anda, en fazla ne süreyle bu yoğunlukta trafik üreteceği düzgün hesaplanmalıdır. Switchi seçip bağlamak, fiberi ya da Ethernet kablosunu takmak herkesin yapabileceği bir iştir. Network provisioning'i hem maliyeti optimize ederek hem de tıkanıklığı en aza indirerek yapabilmek mühendisliğin parçasıdır.

### 5.3 Eksen üzerindeki sıra

Provisioning'den sonra traffic-aware routing, admission control, traffic throttling ve load shedding gelir. Soldaki yöntemler daha yavaş, sağdakiler daha hızlı tepki verir. Sağa doğru gidildikçe sorunun bir an önce çözülmesi gerekir, çünkü çözülmezse grafikteki congestion collapse yaşanabilir. Hoca bunu yine trafikle bağladı: "Trafik tıkalı ama en azından akıyor" demek, tamamen durup aynı noktada beklemekten iyidir. Sağa doğru ilerledikçe yöntemlerin müdahalesi ve tıkanıklığın çözülme süresi hızlanır.

## 6. Traffic-Aware Routing

### 6.1 Batı-doğu topolojisi

Slayttaki örnek (ekrandan, 00:45:00):

- Choose routes depending on traffic, not just topology.
  - E.g., use EI for West-to-East traffic if CF is loaded.
  - But take care to avoid oscillations.

Hoca, kitaptaki pek çok büyük topolojinin Amerika kıtasının orta bandını yukarıdan gösterdiğini söyledi. Topoloji batı ve doğu olarak ikiye ayrılmıştır. Şekildeki bağlantılar şöyledir:

- Batı (West): A, B, C, D, E düğümleri; bağlantılar A-B, A-D, A-E, B-C, B-D, C-E, D-E.
- Doğu (East): F, G, H, I, J düğümleri; bağlantılar F-G, F-H, F-I, G-H, H-J, I-J.
- Batı ile doğu arasında iki geçiş hattı vardır: C-F ve E-I.
- Şekilde C'den F'ye kalın bir ok (yoğun trafik), E'den I'ya ince bir ok (az trafik) çizilidir. Okun kalınlığı hattaki trafiğin yoğunluğunu gösterir.

### 6.2 Salınım (oscillation)

Başlangıçta CF arasında çok yoğun bir trafik, EI arasında ise neredeyse hiç trafik yoktur. Yönlendirme algoritması trafiğe göre rota düzenleyecek şekilde tasarlandığı için CF'deki trafik bir eşik değerine yaklaşınca bir rota güncellemesi yayınlar: Eşik aşılırsa tıkanıklık başlayacaktır, o yüzden trafik EI'ye alınmalıdır. Bu, güncelleme bilgisinin batıda A, B, D routerlarına, doğuda G, H, J routerlarına gitmesi demektir. Bir süre sonra CF daha az, EI daha yoğun kullanılır; kalın ok artık aşağıdaki hatta, ince ok yukarıdakindedir.

Algoritma bu durumu da gözlemleyeceği için bu kez tam tersini yapar ve trafiği yeniden CF'ye almak için iki tarafta da güncelleme yayınlar. Bu çok sık olmuyorsa büyük sorun yoktur. Ama trafik o kadar yüksek olabilir ki EI'ye geçildikten birkaç dakika sonra EI dolar ve CF'ye dönülmesi gerekir, birkaç dakika sonra CF dolar ve EI'ye dönülür. CF ile EI arasında masa tenisi topu gibi gidiş gelişler olur.

Bunun bir bedeli vardır. Ağ dağıtık yönlendirme uygular; önceki haftada görülen shortest path first ya da IS-IS gibi (hoca bu örneğin tam bir IS-IS örneği olduğunu söyledi). Her değişiklikte güncellemeler yayınlanır, routerlar topolojiyi ve çıkış hatlarını sürekli yeniden hesaplar, Dijkstra algoritmasını tekrar tekrar çalıştırır ve güncelleme bilgilerini çok daha sık değiş tokuş eder. Routerların işlem gücünün ve aktarım kapasitesinin büyük kısmı yönlendirme hesabına gider ve performans düşer.

Bunun teknik adı salınımdır (oscillation). Hoca bunu çıkışında sürekli değişen bir dalga üreten osilatöre benzetti: CF, EI, CF, EI... Bir eşik aşılınca EI'ye, öteki eşik aşılınca CF'ye geçilir; zamana karşı çizilirse kare dalgaya benzer. Önemli olan salınımın periyodudur. Periyot çok uzunsa büyük sorun değildir. Periyot dakikalar mertebesindeyse, yani bir tarafa geçildikten hemen sonra öbür tarafa geçmek gerekiyorsa ciddi bir sorundur.

### 6.3 Yönlere göre ayırma alternatifi

Bazen başvurulan bir alternatif, bir hattı bir yönde, diğerini öbür yönde kullanmaktır: Batıdan doğuya CF, doğudan batıya EI. Ancak bu her zaman akıllıca değildir. CF ve EI'nin gecikmeleri, hat kapasiteleri ve topolojinin diğer bağlantılarının hızları aynı olmayabilir. O zaman paketin gidiş süresiyle dönüş süresi farklı olur. Bu, bazı uygulamalarda beklenmedik ek gecikmelere, yolun gecikmesinin yanlış hesaplanmasına ve gereksiz yeniden gönderimlerin tetiklenmesine yol açabilir. Bunu uygulamanın kendisi değil, ağ katmanının bir üstündeki transport katmanı yapar.

Sebebi, gecikmeyi hep simetrik düşünmemizdir: Ölçülen değer ikiye bölünür ve yarısının gidişte, yarısının dönüşte geçtiği varsayılır. Oysa sürenin %60'ı ya da %70'i gidişte, %40'ı ya da %30'u dönüşte geçmiş olabilir. Bu yüzden süre ölçümü çok hassas yapılmalıdır, ama bu her zaman mümkün olmayabilir.

## 7. Admission Control

Slayttaki tanım (ekrandan, 00:50:00):

- Admission control allows a new traffic load only if the network has sufficient capacity, e.g., with virtual circuits.
  - Can combine with looking for an uncongested route.

Yeterli kapasitenin olup olmadığını bilmek için bir noktadan diğerine gidilecek yolun önceden bilinmesi gerekir. Bu da connection-oriented çalışmak demektir. Connection-oriented yapıda bu, önceki derslerde anlatılan sanal devre (virtual circuit) mantığıyla gerçekleştirilir. Tabii ağın bu kapasite bilgisini sağlaması da gerekir; bu ayrı bir konudur ve ileride görülecektir.

Slayttaki iki şekil şunlardır:

- Sol: "Network with some congested nodes". Biri yukarıda, biri aşağıda olmak üzere iki düğüm yıldız işaretiyle tıkanık (congestion) olarak gösterilmiştir. A solda, B sağdadır.
- Sağ: "Uncongested portion and route AB around congestion". Tıkanık düğümler ve onlara bağlı hatlar çıkarılmış; A ile B arasında kesikli çizgiyle gösterilen sanal devre, tıkanık bölgelerden geçmeyen bir yol izler.

A ile B arasında kurulacak sanal devre, zaten dolmuş ve fazla yük yüzünden sıkıntı yaşayan routerlardan ve onlara bağlı yollardan kesinlikle geçmemelidir. Örnekte ne yukarıdaki ne de aşağıdaki tıkanık düğümün işin içine girdiği, aradan geçen düzgün bir yol vardır. Bu yol boyunca topolojinin yeterli kapasitesi olacağından tıkanıklık yaşanmayacaktır.

Hoca bunun için connection-oriented bir yapının şart olduğunu yineledi. Datagram yapısında önceden bağlantı kurulmaz, yollar belirlenmez ve her paket farklı bir yoldan gidebilir. Öyle bir yapıda admission control yapmak neredeyse imkânsızdır.
<!-- BELİRSİZ: Altyazıda 00:52:13'te "connection control yapabilmek neredeyse mümkündür" yazıyor; bağlam ("çok zor", "kesinlikle uygun olmayan") "admission control ... neredeyse imkânsız" anlamını gösteriyor. -->

## 8. Traffic Throttling ve Explicit Congestion Notification

### 8.1 Temel mantık

"Throttle" fren yapmak, yavaşlatmak demektir. Bir router çıkışında tıkanıklık yaşıyorsa, bunu durdurmak için girişinin gerisinde kalan sistemlere haber vermek zorundadır, çünkü çıkışındaki trafiği girişine gelen trafik oluşturur. Yani trafik, paketlerin gittiği yönün tersinde durdurulmalıdır.

Slayt (ekrandan, 00:55:00):

- Congested routers signal hosts to slow down traffic.
  - ECN (Explicit Congestion Notification) marks packets and receiver returns signal to sender.

Şekilde soldaki host bir paket gönderir. Paket ilk routerdan geçer; ikinci router tıkanıktır (congested router) ve önünde birikmiş paketler vardır. Tıkanık routerdan çıkan paket işaretlenmiştir (marked packet). Üçüncü router üzerinden sağdaki hosta ulaşır. Alttaki kesikli ok, sağdaki hosttan soldaki hosta dönen tıkanıklık sinyalini (congestion signal) gösterir. Hoca tıkanık routera giden linkin bir tık daha koyu çizildiğine, yani orada trafiğin daha yoğun olduğuna dikkat çekti.

### 8.2 İleri yönde bildirim (forward)

Tıkanık routerda paket sayısı artmıştır ve paketler yeterince hızlı aktarılamaz. Bu router paketi işaretler. İşaretli paket hedef hosta (destination) gider. Hedef kendisine özel işaretli bir paket geldiği için yolda tıkanıklık olduğunu anlar ve bu paketleri gönderen hosta, yani oradaki uygulamaya, daha az ya da daha seyrek paket göndermesini bildirir. Böylece topolojideki paket sayısı kontrollü biçimde azaltılır.

Paketleri durdurmanın en iyi yolu kaynağa söylemektir: Paketin çıktığı yere "daha yavaş gönder" denir. Bunun için uygulamanın paketleri kendi tarafında tamponlaması gerekir. Hocaya göre en doğrusu budur. Aksi hâlde aradaki her routerın paketleri bufferlaması ya da yavaşlatması ve öndeki tıkanıklık geçene kadar arka tarafı durdurması gerekir; bu daha zor bir yoldur.

Burada bildirim ileri doğru, işaretlerle uca kadar gider ve uçtan kaynağa geri döner. Bu yüzden uçtan uca (end-to-end) bir yöntemdir ve hoca buna forward congestion notification dedi.

### 8.3 Geri yönde bildirim (backward)

İkinci alternatifte router, uygulamanın kaynağa haber vermesini beklemez. Tıkanık router, geri yönde bir önceki routera gönderdiği paketlerin içinde yine bir explicit congestion notification bitini set eder. Bunu gören önceki router ileride tıkanıklık olduğunu anlar ve oraya giden paketlerin hızını düşürür, birim zamanda gidecek paket miktarını azaltır. O router da kendinden önceki routera aynı şeyi söyler ve bu, kaynak noktasına kadar böyle devam eder. Hoca buna backward congestion notification dedi.

Özetle:

| | Forward | Backward |
|---|---|---|
| İşaretin yönü | Paketlerle ileri, hedefe doğru | Geri giden paketlerle önceki routera |
| Yavaşlamayı kim yapar? | Kaynak (hedefin mesajıyla) | Yol üzerindeki her router, sonunda kaynak |
| Niteliği | Uçtan uca (end-to-end) | Adım adım (hop-by-hop) |

> **Ek bilgi (derste anlatılmadı):** İnternette ECN büyük olasılıkla IP başlığındaki iki bitle işaretlenir; alıcı tıkanıklığı göndericiye TCP başlığındaki bir bayrakla geri bildirir. Hocanın anlattığı ileri ve geri yönlü işaretleme, Frame Relay'deki FECN ve BECN bitlerine de büyük olasılıkla benzer.

### 8.4 Ayrı paket değil, ayrılmış bit: piggybacking

Hoca "bir bit set ediyoruz" ifadesini özellikle vurguladı. Paketin içinde bu iş için ayrılmış özel bir alan kullanılır. Durumu bildirmek için ayrı paket gönderilseydi, zaten paket fazlalığından tıkanmış olan ağ daha da tıkanırdı. Bu yüzden paket başlığında (header) bu iş için ayrılmış alanlar vardır; protokoller incelenirken bunlara ayrıca bakılacaktır. Bu alanlardaki özel bitler, anlatılan senaryolarda 1'e set edilerek tıkanıklık durumunu ifade eder.

Buna piggybacking denir. Kavram veri iletişimi dersinden, fiziksel katman ve link katmanından bilinmelidir. Örneğin onay bilgisi karşı tarafa giden bir frame'in içindeki bir alanla birlikte gönderilir. <!-- BELİRSİZ: Altyazıda 01:01:13'te "Teknoloj bilgisi" geçiyor; büyük olasılıkla "acknowledgement (onay) bilgisi". --> "Piggyback" birinin sırtına binip onun sırtında ilerlemek demektir: Zaten o yöne giden bir paket vardır, bit onun içinde set edilir ve ekstra trafik üretilmez.

> **Hocanın vurgusu:** Tıkanıklığı bildirmek için ayrı paket gönderilmez; mevcut paketin başlığındaki ayrılmış bit kullanılır. Aksi hâlde tıkanık ağa yeni yük binerdi.

## 9. Load Shedding

### 9.1 Ne zaman başvurulur?

Şimdiye kadar konuşulan bütün yöntemler yetersiz kalmış olabilir: Provisioning düzgün ya da eksiksiz yapılmamıştır, traffic-aware routing her topolojide uygulanmaz, admission control'ün uygulanamayacağı yerler vardır, explicit congestion notification ve traffic throttling de bir şekilde etkisiz kalmıştır. O zaman yapılan şey load shedding'dir: fazla yükten kurtulmak, yani paketleri düşürmek (drop) ve gelen paketleri gelmemiş saymak. Bu da uçtan uca (end-to-end) ya da link link (link-by-link) yapılabilir.

Hoca traffic throttling ile load shedding'in çok benzediğini söyledi. Throttling azaltma ve bufferlama üzerine kuruludur. Trafik azaltılamıyorsa ya da bufferlar yetmiyorsa load shedding uygulanır: Paketler devre dışı bırakılır, işlenmez, gelmemiş gibi kabul edilir.

Bu iş için kullanılan özel paketin adı **choke paketidir**. "Choke" boğulmak demektir; routerın bir öncekine "boğuluyorum" diye gönderdiği acil durum bilgisidir.

### 9.2 Link-by-link örneği

Slayt (ekrandan, 01:05:00):

- When all else fails, network will drop packets (shed load).
- Can be done end-to-end or link-by-link.
- Link-by-link (right) produces rapid relief.

Şekildeki topolojide A, B, C, D, E, F düğümleri vardır. A ile D arasındaki yoğun akış (heavy flow) A-E, E-F, F-D yolundan geçer; E-F hattı kalın çizilmiştir. Adımlar:

1. A'dan E'ye, E'den F'ye ve F'den D'ye yoğun akış vardır.
2. Yoğun trafikten en çok D etkilenir. D bu trafiğin altında ezilir ve F'ye choke paketi gönderir.
3. F gönderdiği trafiği azaltır, yani paket düşürür; D'ye giden akış azalır (reduced flow). Aynı zamanda E'ye giden paketlerde boğulma bilgisini tekrarlar ve choke E'ye ulaşır.
4. E de paket düşürmeye başlar ve choke bilgisini A'ya gönderir.
5. A da düşürür. Yol boyunca A, E ve F paket düşürdüğü için akış her hatta azalmış olur.

Sonuçta routerları tıkayan yoğun trafiğin yerini daha az yoğun bir trafik alır. Bedeli, paketlerin kaybolması, işlenmemesi ve buna bağlı olarak yeniden gönderilmeleridir. Link-by-link yöntemde gönderene kadar gidilmesi beklenmez; linkin iki ucundaki iki router arasında iş çözülür. Bu yüzden rahatlama çok hızlıdır.

### 9.3 End-to-end örneği

Slayt (ekrandan, 01:10:00):

- End-to-end (right) takes longer to have an effect, but can better target the cause of congestion.

Adımlar:

1. Aynı yoğun akış: A, E, F, D.
2. D, F'ye choke paketi gönderir.
3. F henüz bir şey yapmaz, choke'u E'ye iletir.
4. E de bir şey yapmaz, choke'u A'ya iletir.
5. A gönderim hızını azaltır (reduced flow).
6. Azalmış akış henüz yolun sonuna ulaşmamıştır; D'ye giden akış hâlâ en yüksek hızdadır (flow is still at maximum rate).
7. Sonunda D'ye giden akış da azalır (flow is reduced).

Burada etki daha geç görülür. Hoca bu arada paketlerin yine düşürüldüğünü, A'ya kadar bilgi gittiği için hem ara routerlarda düşürme hem de kaynakta hız azaltma birlikte olduğundan uzun vadede daha etkili ve düzgün bir tıkanıklık kontrolü sağlandığını söyledi.

> **Ders sonrası not:** Slayttaki end-to-end şeklinde F ve E choke paketini yalnız iletir, kendileri yükü azaltmaz; akış 6. adımda hâlâ en yüksek hızdadır ve ancak A'nın azalttığı trafik ulaşınca düşer. Ara routerlarda kayıp, tıkanıklık sürdüğü için kendiliğinden yaşanabilir, ama bu yöntemin bilinçli bir adımı değildir. Link-by-link ile end-to-end'in birlikte kullanılması hocanın söylediği uzun vadeli etkiyi büyük olasılıkla verir.

> **Hocanın vurgusu:** Tıkanıklığın temel sebebi bir uygulamanın öngörülenden fazla trafik üretmesidir. Örnekte A'daki uygulama normalden fazla trafik üretir ve diğer uygulamaların trafiğiyle birleşince D'yi boğar. Paket düşürerek sağlanan rahatlamanın kalıcı olması isteniyorsa A'ya da "yavaşla, paketleri daha yavaş gönder" denebilmelidir.

## 10. Hangi Paket Düşürülmeli? Milk ve Wine

Paket düşürülecekse ve buffer'da bekleyen paketler düşürülecekse (load shedding'den önceki adım olan traffic throttling'de bufferlama vardı), şu soruya cevap verilmelidir: Hangi paketler düşürülecek, yeni gelenler mi, eski gelenler mi?

Teknik terim olarak süt (milk) ve şarap (wine) kullanılır. Sebebi şudur: Sütün tazesi, şarabın eskisi makbuldür.

- **Milk (süt) yaklaşımı:** En son gelen paketler kaybolmamalıdır; daha önceki paketler kaybolsa da sorun olmaz. Yani eski paketler düşürülür.
- **Wine (şarap) yaklaşımı:** İlk gelen eski paketler kaybolmamalıdır; yeni gelenler kaybolsa sorun olmaz. Yani yeni paketler düşürülür.

Video izlerken aradaki bozukluklara rağmen görüntü son sahneden devam edebilir, çünkü normal bir akışın içindedir. Hoca bunu analog yayınlarla örnekledi. Analog antenle alınan yerel televizyon yayınlarında ya da uydu yayınında bazen parazit olur ve o anki sahne bozulur; ne olduğu tam anlaşılmaz, ama sonra görüntü düzelir ve sahne devam eder. Aşırı yağmurda uydu bağlantılarında da benzer kopukluklar olur, çünkü kullanılan frekanslar havadaki su buharı ve nem artınca bozulur. Burada önemli olan, kalınan yerden devam etmektir: milk yaklaşımı.

Dosya aktarımında ise sunucudaki dosya istemciye aynen aktarılmalıdır; örneğin tarayıcıdan bir dosya indirirken. Burada son paketi kurtarıp eski paketleri atmak durumu daha da kötüleştirir, çünkü eksik oldukları için o paketler zaten tekrar istenecektir. Sıra bozulamaz: Dosya karşı tarafta hangi sırada ve yapıdaysa aktarıldığı tarafta da aynı sırada ve yapıda olmalıdır. Bu da wine yaklaşımıdır.

## 11. Genel Değerlendirme ve Quality of Service'e Geçiş

Hoca dersin sonunda konuyu toparladı:

- Tıkanıklık kontrolünde hem preventive/proaktif hem reaktif yaklaşımlar gözden geçirildi. Çoğu zaman bunlardan biri değil, birkaçı birlikte uygulanır. Proaktif olanlar daha yavaş, reaktif olanlar daha hızlı davranır.
- Ağ çok kontrollü ve disiplinli kullanıldığında önemli bir kısmı kullanılamaz. Bundan vazgeçildiğinde ise anlık tepe kullanımlar kapasiteyi aşınca tıkanıklık yaşanır. Arada ince bir denge vardır.
- Admission control sanal devre yapılarında rahatça çalışır ve işi kolaylaştırır, ama datagram yapısına kesinlikle uygun değildir.
- Traffic throttling hem sanal devrede hem datagramda yapılabilir. Ama sanal devrede zaten admission control'den geçilmiş ve trafik belirlenmiştir; uygulamanın söz verdiğinden fazla trafik aktarmaması gerekir. Bu yüzden sanal devrede throttling'e gerek olmamalıdır. Datagram ağlarında ise throttling hem forward hem backward yönde rahatça uygulanır. Önemli olan routerın paketleri işaretleyip ileri ya da geri yönde diğer routerları veya uçtaki uygulamayı haberdar etmesidir.
- Sorun kaynağında çözülmelidir. Ağ katmanında birden fazla hop söz konusudur; hoca tek hop varsa bunun ağ katmanı sayılmayacağını, en az 2-3 hop olması gerektiğini söyledi. Tıkanıklığın uzun vadede düzgün yönetilmesi için paketlerin çıkış noktasındaki hızı kontrol edilmelidir. Link-by-link (hop-by-hop) çözümler uygulanabilir, ama uçtan uca çözümler daha etkilidir.

Sonraki konu Quality of Service'tir. Slayttaki başlıklar (ekrandan, 01:15:00): Application requirements, Traffic shaping, Packet scheduling, Admission control, Integrated services, Differentiated services. Hoca, burada da traffic shaping, packet scheduling ve admission control gibi tıkanıklık kontrolündeki konulara benzer başlıklar olduğuna dikkat çekti. Tıkanıklık kontrol edilebildiğinde, bunun bir üst seviyesi olan daha rafine mekanizmalarla paket aktarım kalitesi belirlenebilir, gecikme süreleri ve bant genişlikleri kontrol edilebilir.

## Örnek Sorular

**Soru 1** (derste sözlü, 01:16:34): Traffic throttling ve load shedding reaktif yöntemler midir? Admission control nerede durur?

> **Çözüm (derste verildi):** Eksenin sağ tarafındaki traffic throttling ve load shedding reaktiftir; tıkanıklık olmadan uygulanamazlar. Admission control eksenin ortasındadır ve iki türlü kullanılabilir. Normalde uygulanmayıp tıkanıklığın başladığı ve ilerlediği fark edildiğinde devreye sokulursa reaktiftir. Tıkanıklık olsun olmasın bütün uygulamalara baştan, disiplinli biçimde uygulanırsa preventive/proaktiftir. Eksende sola gidildikçe yöntemler proaktif, sağa gidildikçe reaktif olur.

**Soru 2** (derste sözlü, 01:08:19): Load shedding'de buffer'daki paketlerden hangileri düşürülmelidir, yeni gelenler mi, eskiler mi?

> **Çözüm (derste verildi):** Uygulamaya bağlıdır. Video gibi akışlarda en yeni paketler önemlidir, eskiler düşürülür (milk: sütün tazesi makbul). Dosya aktarımında sıra ve bütünlük önemlidir, eski paketler korunur ve yeniler düşürülür (wine: şarabın eskisi makbul).

**Soru 3** (derste sözlü, 01:13:54): Sanal devre ağında traffic throttling'e neden gerek olmamalıdır?

> **Çözüm (derste verildi):** Sanal devre kurulurken admission control'den geçilmiş ve uygulamanın trafiği belirlenmiştir. Uygulama söz verdiğinden fazla trafik aktarmayacağı için planlama doğru yapılmışsa tıkanıklık oluşmamalı, dolayısıyla throttling gerekmemelidir. Throttling asıl datagram ağlarında işe yarar.

## Dersin Toparlaması

Bu derste ağ katmanında tıkanıklık kontrolü işlendi. Tıkanıklık, ağa sunulan yükün planlanan kapasiteyi aşmasıyla oluşur; kayıplar ve gecikme yüzünden artan yeniden gönderimler goodput'u düşürür ve önlem alınmazsa ağ congestion collapse ile çöker. Hedef, goodput'un kapasiteye asimptotik olarak yaklaştığı "desirable response" davranışıdır ve kontrol tıkanıklığın başladığı bölgede yapılmalıdır. Yöntemler yavaş ve önleyiciden hızlı ve tepkisele doğru sıralandı: network provisioning (kapasite planlaması ve maliyet dengesi), traffic-aware routing (trafiğe göre rota seçimi ve salınım riski), admission control (sanal devrede kapasite varsa kabul), traffic throttling (ECN ile ileri ya da geri yönde işaretleyerek yavaşlatma) ve load shedding (choke paketleriyle link-by-link ya da end-to-end paket düşürme, milk ve wine politikaları).

Ana fikir, tıkanıklığın kaynağının fazla trafik üreten uygulama olduğu ve kalıcı çözümün kaynağı yavaşlatmak olduğudur; bu yüzden uçtan uca çözümler uzun vadede daha etkilidir. Sonraki derste Quality of Service konusuna geçilecektir. Orada traffic shaping, packet scheduling ve admission control gibi tıkanıklık kontrolüne benzeyen mekanizmalarla gecikme ve bant genişliği gibi aktarım kalitesi ölçütlerinin nasıl kontrol edileceği görülecektir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
