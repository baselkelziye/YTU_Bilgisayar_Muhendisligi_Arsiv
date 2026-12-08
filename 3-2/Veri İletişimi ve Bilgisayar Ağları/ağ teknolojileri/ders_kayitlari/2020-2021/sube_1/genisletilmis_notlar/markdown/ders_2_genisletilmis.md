# Ders 2 Genişletilmiş Notu: Yönlendirme Algoritmaları: Optimallik İlkesi, Distance Vector, Link State ve Hiyerarşik Yönlendirme

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Yeri: Katmanlar ve Ağ Katmanı
- 2. Routing ve Forwarding
- 3. Optimallik İlkesi ve Sink Tree
- 4. En Kısa Yol Algoritması
- 5. Flooding
- 6. Distance Vector Routing
- 7. Count-to-Infinity Sorunu
- 8. Link State Routing
- 9. Hiyerarşik Routing
- 10. Broadcast, Multicast ve Anycast Routing
- 11. Ad Hoc Ağlarda Routing
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin Yeri: Katmanlar ve Ağ Katmanı

Ders iki şubenin birlikte bağlandığı bir oturumda, iki öğretim üyesinin dönüşümlü anlatımıyla işlendi. Ağlar OSI referans modeli üzerinden anlatılır; modelde 7 katman vardır, TCP/IP uygulamasında 4 katman, ders kitabının modelinde ise 5 katman vardır. Alt katmanlar veri iletişimi dersinde, üst katmanlar bu derste işlenir. Bu yüzden alt katmanları bilmeyen biri önce ilk katmanlara hızlıca bakmalıdır.

Bu derste ağ katmanının temel işi olan routing algoritmaları ele alındı. Slayttaki konu listesi şöyledir (ekrandan, 00:05:00): optimality principle, shortest path algorithm, flooding, distance vector routing, link state routing, hierarchical routing; gri renkte (isteğe bağlı) broadcast routing, multicast routing, anycast routing, routing for mobile hosts, routing in ad hoc networks.

## 2. Routing ve Forwarding

### 2.1 Routing nedir?

Bir ağda birbiriyle haberleşmek isteyen cihazlar vardır. Ağ birbirine bağlı cihazlardan oluştuğu için her cihaz, kendisine gelen paketin bir sonraki adımda nereye gönderileceğine karar vermelidir. Bu işleme routing (yönlendirme) denir. Bu kararı oluşturan yapıya da routing algoritması denir. Paketin kararlaştırılan yöne iletilmesi işine ise forwarding (iletme) denir.

Hoca bu ilişkiyi işletim sistemlerindeki scheduler ve dispatcher ilişkisine benzetti. Scheduler bir sonra çalışacak prosesi seçer, dispatcher bu işi yerine getirir. Routing de kararın alınması için gereken bilginin toplanması ve bu bilgiye göre karar verilmesidir; forwarding ise kararın uygulanmasıdır: paketi bir hattın tamponundan al, öteki hattın tamponuna koy, devam et.

Slayttaki tanımlar şöyledir (ekrandan, 00:15:00):

- Routing ağ yollarını keşfetme sürecidir.
  - Ağ, düğümlerden ve bağlantılardan oluşan bir graf olarak modellenir.
  - Neyin optimize edileceğine karar verilir (ör. adalet ya da verimlilik).
  - Topolojideki değişikliklere (ör. arızalar) göre yollar güncellenir.
- Forwarding paketlerin bir yol boyunca gönderilmesidir.

### 2.2 Ölçütler

Bir karar verilecekse bir ölçüt de olmalıdır: verimlilik olabilir, adalet olabilir. Ağdaki her hattın bir kapasitesi vardır ve bu kapasitenin ne kadar verimli kullanıldığı (utilization) bir ölçüttür.

Hatlar her zaman evde birbirine bağlanan cihazlar gibi geçişin bedava olduğu hatlar değildir. İlk derste konuşulduğu gibi internette servis sağlayıcılar (ISP) vardır ve bunlar IXP'ler (Internet Exchange Point) üzerinden birbirine bağlanır. Bu noktalarda yönlendiriciler çoğu zaman neredeyse mesh yapısında bağlıdır. Bir servis sağlayıcının ağından diğerininkine geçmek, sağlayıcılar arasındaki anlaşmalara bağlı olarak bir maliyet doğurur. Yani bağlantılar değerlendirilirken kullanılan özelliklerden biri de doğal olarak maliyettir.

### 2.3 Routing algoritmasının görevleri

Routing algoritması ağ katmanı yazılımının, gelen paketin hangi çıkış hattından gönderileceğini belirleyen parçasıdır. Algoritmanın yapması gerekenler:

- Hatların özelliklerini toplamak, bunlarla ilgili bilgiyi oluşturmak ve güncel tutmak.
- Hangi metrik kullanılıyorsa ona göre optimizasyon yapmak.
- Ağda olan değişikliklere kendini uyarlamak.

Algoritma bu işi proaktif ya da reaktif yapabilir. Proaktif algoritma routing bilgisini ihtiyaç duymadan önce, periyodik olarak toplar. Reaktif algoritma bilgiyi ihtiyaç anında toplar ve buna göre karar verir.

## 3. Optimallik İlkesi ve Sink Tree

### 3.1 İlke

Optimallik ilkesi optimumun nasıl bulunacağını söylemez; bulunan optimum yolların bir özelliğini söyler. Başlangıç noktasından olası bütün varış noktalarına, hop hop ilerleyerek, seçilen ölçüte göre en iyi yollar bulunur. Slayttaki ifade şöyledir (ekrandan, 00:20:00): "Each portion of a best path is also a best path; the union of them to a router is a tree called the sink tree." Örnekte "en iyi" en az hop sayısı anlamındadır.

Slayttaki ağda A'dan O'ya kadar adlandırılmış düğümler vardır; sağda B'ye giden en iyi yolların sink tree'si çizilmiştir. Hoca ilkeyi şöyle açıkladı: B'den M'ye optimum yol B-C-J-N-M ise, bu yol üzerindeki parçalar da (ör. J-N, N-M) kendi aralarında optimumdur. Yol üzerindeki her düğümün, yol üzerindeki diğer düğümlerle olan bağlantısı o yönde optimumdur. O parça optimum olmasaydı daha iyi bir yol olurdu ve o yolun seçilmiş olması gerekirdi. Slayttaki konuşmacı notu da bunu çelişkiyle kanıtlar: en iyi yolun bir parçası en iyi değilse, o parçanın yerine daha iyisi konarak daha iyi bir toplam yol elde edilirdi; bu, toplam yolun en iyi olmasıyla çelişir (ekrandan, 00:20:00).

Bu ilke işimizi çok kolaylaştırır. İki nokta arasındaki optimum yol bulunduğunda, yalnız bu iki nokta için değil, arada kalan bütün düğümler için de yönlendirme bilgisi çıkarılmış olur.

### 3.2 Her düğümün kendi sink tree'si

Örnekte B başlangıç noktası kabul edilmiştir. A, C, J ya da E başlangıç kabul edilseydi sink tree farklı olurdu. Topolojideki her yönlendirici ve her host kendini başlangıç noktası kabul edip diğerlerine nasıl erişeceğine dair kendi sink tree'sini oluşturmalıdır.

> **Hocanın vurgusu:** Topolojide birden fazla sink tree vardır; her düğümün ağacı kendine özeldir. Bunu hiçbir zaman unutmayın.

### 3.3 Yön meselesi

Ağdaki haberleşme çift yönlüdür, ama şu an tek bir yöne giden trafik konuşuluyor. Ters yöndeki trafiğin optimumu, bağlantıların karakteristiğine bağlı olarak farklı olabilir. İşi basitleştirmek için başlangıçta graftaki bütün bağlantılar çift yönlü kabul edilir: A'dan B'ye yol bulunduğunda B'den A'ya da aynı yolun ters yönde kullanılacağı varsayılır, böylece bir tarafı çözmek yeterli olur.

Gerçekte ise güvenilirlik, para, aradaki servis sağlayıcıların ücretlendirmesi, politik nedenler, kurumsal rekabet ya da fiziksel topoloji yüzünden gidiş ve dönüş yolları farklı olabilir. Hocanın örneği: uydu haberleşmesinde uyduya bir şey gönderme şansınız olmayabilir, ama uydu size gönderir; dönüş yolu karasal hat üzerinden gerçekleşebilir.

## 4. En Kısa Yol Algoritması

### 4.1 Dijkstra ve ağırlıklar

Routing için önerilen yöntemler aslında veri yapıları ve algoritmalar derslerinde görülen graf algoritmalarıdır, çünkü topoloji bir graftır. İlk ve en temel yöntem en kısa yol (shortest path) algoritmasıdır; uygulanan algoritma Dijkstra'nın algoritmasıdır.

Slayttaki içerik (ekrandan, 00:25:00):

- Dijkstra algoritması graf üzerinde bir sink tree hesaplar.
  - Her bağlantıya negatif olmayan bir ağırlık/mesafe atanır.
  - En kısa yol, toplam ağırlığı en düşük olan yoldur.
  - Ağırlıkların 1 alınması en az hop'lu yolları verir.
- Algoritma:
  - Sink'ten (kökten) başla, diğer düğümlerin mesafesini sonsuz yap.
  - Diğer düğümlere olan mesafeleri gevşet (relax).
  - En düşük mesafeli düğümü seç ve sink tree'ye ekle.
  - Bütün düğümler sink tree'ye girene kadar tekrarla.

İşin doğası gereği ağırlık bir mesafe gibi düşünülür.

> **Hocanın vurgusu:** Bu ağırlığı kesinlikle ve kesinlikle kilometre ya da metre cinsinden bir mesafe olarak düşünmeyin; onu bir maliyet olarak düşünün.

Aynı yöne giden birden fazla yol varsa, ağırlıklar uç uca eklenerek her yolun toplamı bulunur; en düşük toplama sahip yol en kısa yoldur.

### 4.2 Hop sayısı ile basitleştirme

Bazen olay yalnız hop seviyesine indirilir: her bağlantının ağırlığı 1 kabul edilir. Bir yönlendiriciden ya da hosttan diğerine her geçiş bir sıçramadır (hop). Optimallik ilkesi slaytındaki ağda ağırlıklar eşitken B'den M'ye yol C (1 hop), J (2 hop), N (3 hop), M (4 hop) üzerinden 4 hop'tur. Aynı mantıkla B'den E'ye yol B-C-J-E, 3 hop'tur.

Çoğu zaman bir şeyin kavramsal olarak çalışıp çalışmadığını anlamak için önce hop ile başlanır, sonra farklı maliyetler ve ağırlıklar işin içine katılır: hattın güvenilirliği, güvenliği vb. Uydu örneğinde uydudan aşağıya (downlink) göndermenin maliyeti düşük, aşağıdan uyduya göndermenin maliyeti çok yüksektir. Demek ki iki yöndeki ağırlık da farklı olabilir.

Slaytlarda A'dan D'ye en kısa yolun hesaplandığı adım adım bir örnek ve algoritmanın bir gerçeklemesi de vardı. Hoca bunların algoritmalar dersinde defalarca görüldüğünü söyleyerek ayrıntısına girmedi.

<!-- BELİRSİZ: Dijkstra'nın adım adım örnek slaytı ve gerçekleme slaytı eldeki karelerde yok; örneğin ağırlıkları bu yüzden nota alınmadı. -->

## 5. Flooding

### 5.1 Tanım ve önemi

Flooding kelime anlamıyla sel, su taşkınıdır. Ağ açısından şu nedenle önemlidir: bir düğümden çıkan bilginin topolojideki diğer düğümlere, topolojide yaşanabilecek bütün sıkıntılara, çökmelere rağmen ulaşması isteniyorsa uygulanacak en güvenilir, en garantili routing algoritması flooding'dir. Sel taşkınında su önüne ne çıkarsa katıp her tarafa dağılır; flooding de paketi her yere ulaştırır.

Slayttaki içerik (ekrandan, 00:30:00):

- Bütün ağ düğümlerine paket göndermenin basit bir yöntemidir.
- Her düğüm, gelen hattan aldığı yeni bir paketi diğer bütün hatlarından göndererek yayar.
- Selin durması için düğümlerin yaydıkları paketleri takip etmesi gerekir; hop sınırı kullanılsa bile sayı üstel olarak patlayabilir.

Diğer öğretim üyesi şunu ekledi: flooding en güvenilir yöntemdir ama en verimli değildir. Sel ne kadar zarar veriyorsa flooding de ağa o kadar zarar verir, çünkü ağı aşırı yükler. Tek bir düğümden başka bir düğüme veri göndermek (unicast) için flooding kullanmak, bir kişiye bir şey iletmek için herkesin birbirinin kulağına fısıldaması gibidir. Buna rağmen flooding iki nedenle önemlidir:

- En güvenilir yöntemdir.
- Yeni bir routing algoritması geliştirildiğinde, teslim oranı (delivery rate) gibi ölçütlerle kıyaslama yapılabilecek en temel algoritmadır.

Flooding'in optimize edilmiş halleri de vardır (ör. yönlü flooding).

Pek çok akıllı routing algoritmasının başlangıç aşaması da kontrollü bir flooding'dir. Flooding daha fazla zarar vermeden kontrollü biçimde söndürülür ve algoritma daha seyrek mesajlaşmayla işi idare eder. Bunun ağ terminolojisindeki karşılığı, özellikle yerel ağlarda, broadcast storm'dur (yayın fırtınası): bir bilgi kulaktan kulağa herkesin herkese söylemesiyle bütün hostlara gider. Bu sürekli yapılmamalıdır.

### 5.2 Flooding'in optimizasyonu

Hoca optimallik ilkesi slaytındaki ağa geri dönerek anlattı (ekrandan, 00:35:00). B'nin iki komşusu (A ve C), A'nın üç komşusu, D'nin dört komşusu vardır. Hiçbir kontrol yapılmazsa B, A'dan gelen paketi hem C'ye hem de geldiği yere, A'ya gönderebilir. B'nin iki komşusu olduğu için bu belki kabul edilebilir, ama D her geleni dört yere birden göndermek zorunda kalır. Gelen paketi geldiği yöne bakmadan bütün bağlantılardan tekrar göndermek flooding'in en basit, kontrolsüz halidir.

Birinci optimizasyon: düğüm paketin hangi hattan geldiğine bakar. B'ye paket A'dan geldiyse A bunu zaten biliyordur; paket A dışındaki hatlara gönderilir. Benzer şekilde D'ye paket bir komşusundan geldiyse, D onu yalnız diğer üç komşusuna gönderir.

İkinci optimizasyon: aynı paket topolojide dönüp dolaşarak daha sonra başka bir yoldan tekrar D'ye gelebilir. Bu durumda düğüm bir tampon tutar, paketi daha önce alıp almadığını kontrol eder; aldıysa paketi söndürür ("ben bunu zaten yaydım"). Bunun için paketin içinde benzersiz bir kimlik (unique identifier) olmalıdır ki düğüm bu numarayı saklayabilsin.

Böylece ortalığı yakıp yıkan bir algoritma, basit dokunuşlarla kontrollü ve çok faydalı bir algoritmaya dönüşür.

> **Hocanın vurgusu:** Flooding'i aklınızın bir kenarında tutun; önemli bir algoritma.

## 6. Distance Vector Routing

### 6.1 Tarihçe

İnternetin başlangıcında flooding dışında akıllı bir routing algoritmasına ihtiyaç vardı. İnternet bir üniversite projesiydi: Amerika'da birkaç üniversite bu iş için görevlendirildi, bağımsız çalışıp emeklerini birleştirdiler ve bugünkü TCP/IP protokol takımı ortaya çıktı. Bu çalışmalar sonucunda distance vector routing algoritması ortaya atıldı. İki araştırmacı, Bellman ve Ford, benzer dönemlerde birbirine çok benzeyen sonuçlara ulaştığı için algoritma literatürde Bellman-Ford algoritması olarak geçer.

### 6.2 Merkezi ve dağıtık routing

Algoritmanın en önemli özelliklerinden biri dağıtık (distributed) olmasıdır. Routing algoritmaları merkezi (centralized) ya da dağıtık olabilir.

Merkezi algoritmada bir merkez (koordinatör) vardır. Topolojideki A'dan O'ya kadar bütün düğümlerin bilgisi bu merkeze gelir; merkez bir routing algoritması çalıştırıp her düğüm için sink tree'yi çevrim dışı oluşturur ve sonra her düğüme kendi bilgisini dağıtır. Bunun güzel olduğu durumlar şunlardır: topoloji küçükse ve sık değişmiyorsa, kopma, ekleme, arıza fazla yaşanmıyorsa. Bazı topolojiler yıllarca değişmez; bunlarda yollar tasarım sırasında (by design) kağıt üzerinde elle bile hesaplanabilir. Merkezi yaklaşımın bir avantajı da topoloji hakkında ayrıntılı bilgiye sahip olunmasıdır. Dağıtık algoritmalarda düğüm yalnız kendi çevresinden haberdardır, bir adım ötesini göremez, başkalarından aldığı bilgiyle tahmin yürütür; bu da sorun durumlarında toparlanmayı zorlaştırabilir.

Merkezi yaklaşımın sorunu ise ölçek ve tepki süresidir. İnternete bağlı on milyarlarca düğüm olduğunu düşünün: bütün topoloji bilgisini bir yere taşımak için bile routing gerekir. Hesap yapılıp dağıtılırken bir yerde elektrik kesilir, başka bir yerde bir yönlendirici çöker; dağıtım bitmeden topoloji değişir. Yetişmek mümkün değildir.

Çözüm, bilgisayar biliminde pek çok algoritmada kullanılan böl ve yönet (divide and conquer) yaklaşımıdır: iş merkezi değil dağıtık yapılır. Bedeli şudur: düğümler yalnız çevrelerindeki belirli bir bölgeyi görür. Hoca bunu şöyle bir benzetmeyle anlattı: İstanbul'da yaşıyorsunuz ve Ankara'da bir adrese gideceksiniz. Yola çıktığınızda ilk benzinciye Ankara'daki sokağı sormazsınız; Ankara'ya nereden çıkılacağını, çevre yoluna nasıl bağlanılacağını sorarsınız. Düğümler de çevrelerindeki düğümleri bilirse ve aralarında dış dünyaya bağlantı sağlayanlar varsa, onlar üzerinden dışarı çıkabilir.

### 6.3 Algoritma

Slayttaki içerik (ekrandan, 00:45:00):

- Distance vector dağıtık bir routing algoritmasıdır.
  - En kısa yol hesabı düğümler arasında bölünür.
- Algoritma:
  - Her düğüm komşularına olan bağlantıların mesafesini bilir.
  - Her düğüm, bildiği en düşük mesafelerden oluşan vektörü bütün komşularına duyurur (advertise).
  - Her düğüm aldığı vektörleri kullanarak kendi vektörünü günceller.
  - Bu periyodik olarak tekrarlanır.

Mesafe hop olarak 1 olabilir ya da bir maliyet olabilir: servis sağlayıcıya ödenen para, bant genişliği, gecikme, hata oranı. En temel mesafe hop'tur. Vektör, hedef-mesafe çiftlerinin listesi gibi düşünülebilir. Herkes herkese periyodik olarak bilgi gönderdiği için belirli anlarda bir tür flooding olur, ama kontrollüdür: her an değil, belirli bir periyotla yapılır; bu periyot routing'in güncelleme zamanına denk düşer.

> **Hocanın vurgusu:** Bu algoritma çok uzun zaman önce tasarlandı ve defteri kapandı. "Şöyle mi yapsaydık, niye böyle yapmamışlar" kısmını bir kenara bırakın; tasarımcılar sorunları yaşayıp düzeltmeleri kendileri yaptı. Algoritma, tasarlandığı haliyle hataları ve sıkıntılarıyla anlatılıyor; çözümleri sonra görülecek.

Yine de distance vector bugün bazı koşullarda, örneğin ad hoc ağlarda uygulanabilir. Ad hoc ağ önceden kağıt üzerinde tasarlanmayan, daha çok kablosuz ortamda karşımıza çıkan ağdır: düğümler çalışır hale geldikçe kablosuz bağlantılarla haberleşir ve yollar anlık olarak belirlenir.

> **Ders sonrası not:** Hoca algoritmanın "75 yılında falan" tasarlandığını söyledi. Bellman-Ford algoritması büyük olasılıkla 1950'lerin sonunda yayımlandı ve distance vector routing ARPANET'te büyük olasılıkla 1969'dan itibaren kullanıldı; yani tarih yaklaşık olarak anlaşılmalıdır.

### 6.4 J düğümünün vektörünü güncellemesi

Slaytta A'dan L'ye 12 düğümlü bir topoloji vardır ve hesap J'nin bakış açısıyla yapılır. J'nin komşuları A, I, H ve K'dır. J bu komşulara olan gecikmeleri doğrudan ölçebilir: JA = 8, JI = 10, JH = 12, JK = 6.

<!-- BELİRSİZ: Bu örneğin slaytı eldeki karelerde yok; aşağıdaki değerler altyazıdan alındı. I, H ve K'dan gelen vektörlerin tamamı ve J'nin yeni tablosunun bütün satırları okunmadı. -->

A'dan gelen vektörü hoca bütün değerleriyle okudu: A 0, B 12, C 25, D 40, E 14, F 23, G 18, H 17, I 21, J 9, K 24, L 29.

Hoca burada kritik bir noktaya dikkat çekti: A'nın gönderdiği bu vektörde güvenilir olan değer yalnız dörttür: A'nın kendine olan mesafesi (0), doğrudan komşularına olan mesafeleri (B ve E) ve J'ye olan mesafesi. Geri kalanların hepsi A'nın komşularından gelen bilgilerle hesaplanmıştır.

J yeni vektörünü şöyle hesaplar:

- A'ya: A doğrudan komşudur, mesafe 8'dir; A'nın kendine mesafesi 0 olduğu için J'nin A'ya mesafesi 8 kalır.
- B'ye (her komşu için "komşunun B'ye mesafesi + J'nin o komşuya gecikmesi"):
  - A üzerinden: $12 + 8 = 20$
  - I üzerinden: $36 + 10 = 46$
  - H üzerinden: $31 + 12 = 43$
  - K üzerinden: $28 + 6 = 34$
  - En küçüğü 20'dir; B'ye A üzerinden gidilir.
- C'ye:
  - A üzerinden: $25 + 8 = 33$
  - I üzerinden: $18 + 10 = 28$
  - H üzerinden: $19 + 12 = 31$
  - K üzerinden: $36 + 6 = 42$
  - En küçüğü 28'dir; C'ye I üzerinden gidilir.

Bu değerler J'nin yeni vektörünü oluşturur ve bir sonraki turda J bunu komşularına gönderir.

> **Ders sonrası not:** Hoca B için I üzerinden maliyeti "36 artı 8, 44" diye okudu. J'nin I'ya gecikmesi 10 olduğu için doğrusu $36 + 10 = 46$'dır. Sonuç değişmez: en küçük değer 20'dir (A üzerinden).

## 7. Count-to-Infinity Sorunu

### 7.1 Sorunun kaynağı

Tasarım sırasında fark edilmeyen bir sorun vardır, çünkü her topolojide ortaya çıkmaz, belirli topolojilerde çıkar. Bir düğüme komşularından gelen vektörlerdeki bazı değerler, düğümün emin olamayacağı değerlerdir. Düğüm yalnız kendisine doğrudan bağlı olanlarla ilgili değerleri garanti edebilir. Diğerleri zaman içinde yapılan hesaplarla oluşmuştur; düğüm o mesafenin gerçekten hangi düğüm üzerinden gidilerek oluştuğunu bilmez. Bunun sonucunda düğüm çökmesi, bağlantı kopması, yönlendiricinin yeniden başlaması gibi durumlarda count-to-infinity sorunu oluşabilir.

Hoca bu sorunun kesin bir çözümü olmadığını söyledi: literatürde split horizon gibi pek çok çözüm önerisi yayımlandı ama sorun tam çözülemedi; distance vector kenara konuldu ve yerine yeni bir routing algoritması (link state) getirildi.

### 7.2 Slayttaki örnek

Slaytta A, B, C, D, E düğümleri doğrusal bir hat üzerinde sırayla bağlıdır; ölçü hop sayısıdır (ekrandan, 00:50:00). Slaydın başlığı: "Failures can cause DV to 'count to infinity' while seeking a path to an unreachable node."

İyi haber (A ağa katılıyor): başlangıçta A ağda yoktur. A ağa girer girmez B, A'ya 1 hop'la ulaştığını öğrenir ve bunu C'ye gönderir. C, "ben B'ye 1 hop'la ulaşıyorum, B de A'ya 1 hop'la ulaşıyor, o halde ben 2 hop'la ulaşırım" der ve D'ye gönderir. D 3, E 4 olur.

| Durum | B | C | D | E |
|---|---|---|---|---|
| Başlangıç | sonsuz | sonsuz | sonsuz | sonsuz |
| 1. değişim | 1 | sonsuz | sonsuz | sonsuz |
| 2. değişim | 1 | 2 | sonsuz | sonsuz |
| 3. değişim | 1 | 2 | 3 | sonsuz |
| 4. değişim | 1 | 2 | 3 | 4 |

Dört değişimden sonra ağdaki herkes A'nın çalıştığından haberdardır. Slayttaki ifade: "Good news of a path to A spreads quickly." Hoca bunu "kötü haber tez duyulur" sözünün tersine benzetti: burada iyi haber tez duyulur, kötü haber gecikmeli gelir.

Kötü haber (A'nın bağlantısı kopuyor): B'nin A ile bağlantısı kopar. Ama C, A'ya 2 uzaklıkta olduğunu bildirmektedir. B, "C'ye 1 uzaklıktayım, o halde A bana 3 uzaklıkta" diye düşünür. Bir sonraki turda bunu C'ye gönderir; C, "B A'ya 3 ile erişiyor, ben B'ye 1 ile erişiyorum, o halde A bana 4 uzaklıkta" der. Değerler böyle yavaş yavaş artar; D ve E'deki değerler de C'den gelen bilgiyle artmaya devam eder.

| Durum | B | C | D | E |
|---|---|---|---|---|
| Başlangıç | 1 | 2 | 3 | 4 |
| 1. değişim | 3 | 2 | 3 | 4 |
| 2. değişim | 3 | 4 | 3 | 4 |
| 3. değişim | 5 | 4 | 5 | 4 |
| 4. değişim | 5 | 6 | 5 | 6 |
| 5. değişim | 7 | 6 | 7 | 6 |
| 6. değişim | 7 | 8 | 7 | 8 |

Değerler sonsuza doğru artar. Slayttaki ifade: "Bad news of no path to A is learned slowly." (Tablolar ekrandan, 00:50:00; değişimler eşzamanlı yapılarak python ile yeniden üretildi.)

### 7.3 Pratikteki çözüm: maksimum hop sayısı

Değerlerin artması A'da bir sorun olduğuna dair bir ipucu verir. Ama ağın kaç hop genişliğinde olduğu bilinmez: belki 20, belki 30, belki 40 hop. Çözüm maksimum hop sayısında bulundu: vektör değişimleri sonrasında bir düğümün mesafesi hop cinsinden 16 olursa, bu mesafe sonsuza gitmiş, düğüm erişilemez kabul edilir. 16 değeri o dönemde kullanılan topolojilerin boyutuna göre seçildi: başlangıçta birkaç cihaz (bir araştırma kurumu dahil) vardı, sonra sayı 8, 10, 15 civarına çıktı; 16 o gün için iyi bir sayıydı. Bugün böyle bir sınırın ne olması gerektiği belli değildir. Sonsuz, 16 ile kısıtlanmış olur.

> **Ek bilgi (derste anlatılmadı):** Distance vector'ın internetteki bilinen gerçeklemesi büyük olasılıkla RIP'tir; RIP'te en fazla 15 hop geçerlidir ve 16 sonsuz (erişilemez) anlamına gelir. Split horizon, bir düğümün bir hedefe giden yolu öğrendiği komşuya o hedefin mesafesini geri bildirmemesi fikridir; bazı topolojilerde count-to-infinity'yi önleyemez.

## 8. Link State Routing

### 8.1 Ortaya çıkışı

Distance vector count-to-infinity sorunu yüzünden kullanılabilir olmaktan çıkınca link state routing ortaya atıldı. Bugün kullandığımız routing algoritmasıdır; 80'li yıllarda ortaya çıktı. Değiştirilmiş biçimleri vardır, ama açık standartlar (RFC, Request for Comments) kapsamında iki biçimde karşımıza çıkar: OSPF ve IS-IS.

Slayttaki içerik (ekrandan, 01:15:00):

- Link state, distance vector'a bir alternatiftir.
  - Daha çok hesaplama, ama daha basit dinamikler.
  - İnternette yaygın olarak kullanılır (OSPF, IS-IS).
- Algoritma:
  - Her düğüm komşuları hakkındaki bilgiyi LSP'lerle (Link State Packet) yayar (flood); bütün düğümler ağ grafının tamamını öğrenir.
  - Her düğüm, her hedef için izlenecek yolu hesaplamak üzere Dijkstra algoritmasını çalıştırır.

OSPF, Open Shortest Path First demektir. Buradaki "open", "en kısa yolu önce aç" anlamında değil, open source'taki "open" anlamındadır: gerçekleme herkese açıktır, bir referans gerçekleme vardır, para ödeyip satın almak ya da telif ücreti ödemek gerekmez; gerçekleme, koşullarına uygun biçimde serbestçe kullanılır.

"Daha çok hesaplama" maddesi şöyle anlaşılmalıdır: distance vector'ın tasarlandığı dönemde işlemci hızı, bellek kapasitesi ve ağ hızı çok düşüktü; 64 kbit/s, 128 kbit/s hatlardan söz ediliyordu. Sonra 1 Mbit/s, 1,5 Mbit/s, 2 Mbit/s standartlarıyla hızlar arttı; teknolojinin gelişmesiyle işlemci hızı ve adreslenebilir bellek de arttı. Böylece bir yönlendiricinin yerelde yapabileceği hesap arttı ve hesaplama karmaşıklığı daha yüksek bir algoritma kullanılabilir hale geldi.

> **Ders sonrası not:** Hoca IS-IS'i "Inter-System routing" olarak açıkladı ve OSPF'yi yerel sistemlerde, IS-IS'i sistemler arasında kullanılan biçim olarak anlattı. IS-IS'in açılımı büyük olasılıkla "Intermediate System to Intermediate System"dır; iki protokol de büyük olasılıkla bir kurumun kendi ağı içinde kullanılan iç yönlendirme protokolleridir.

### 8.2 Algoritmanın mantığı

Algoritma, daha önce söylendiği gibi, bir flooding ile başlar. Her düğüm komşularıyla ilgili bilgiyi ağda kontrollü flooding ile dağıtır ve bütün düğümler topolojiyi tamamen öğrenir. Yani bir düğüm, bir hedefin hop cinsinden mesafesini bildiği gibi, ona hangi düğümler üzerinden gidileceğini de bilir. Sonra her düğüm kendisi için bağımsız olarak Dijkstra'yı çalıştırır, yani kendi sink tree'sini oluşturur. Kavramsal fikir birebir uygulamaya getirilmiştir: topoloji bilgisi bütün düğümlere dağıtılır, her düğüm kendi sink tree'sini kurar. Merkezi olarak yapılması gereken iş dağıtık olarak yapılmış olur.

### 8.3 LSP yapısı: sequence ve age

Slayttaki ağda A, B, C, D, E, F düğümleri ve şu bağlantı ağırlıkları vardır (ekrandan, 01:20:00): A-B 4, A-E 5, B-C 2, B-F 6, C-D 3, C-E 1, D-F 7, E-F 8. Her düğümün LSP'si sequence, age ve komşu-ağırlık listesinden oluşur:

| Düğüm | LSP'deki komşular (ağırlık) |
|---|---|
| A | B 4, E 5 |
| B | A 4, C 2, F 6 |
| C | B 2, D 3, E 1 |
| D | C 3, F 7 |
| E | A 5, C 1, F 8 |
| F | B 6, D 7, E 8 |

LSP'deki önemli iki alan sequence ve age alanlarıdır. Age alanı başlangıçta "age" diye adlandırılsa da zamanla time to live (yaşam süresi) terimiyle ifade edildi. Bu iki alan bazı karışıklıkları ortadan kaldırmak için önemlidir.

Sequence: LSP'ler belirli aralıklarla (ör. birkaç saniyede bir) sürekli yayınlanır. Paketlerde sıra bilgisi olmazsa, topolojinin büyüklüğüne ve gecikmelere bağlı olarak düğüm eski ve yeni paketleri birlikte kullanarak sink tree hesaplayabilir. Eski ile yeni arasında topoloji değişmiş olabilir, ama paketin eski mi yeni mi olduğu bilinmediği için bu fark edilmez. Sonuçta elde edilen sink tree bazı düğümlere ulaşmayı sağlamaz, tam tersine engeller; tam bir kaos oluşur. Hesap yapılırken sequence'ların uyumlu olması gerekir ki bir senkronizasyon sağlansın. Flooding'deki "bu paketi daha önce ilettim mi?" kontrolü için gereken benzersiz kimlik de bu sequence numarasıdır.

Age: Flooding'in amacı herkesin bilgiyi almasıdır. Ama topolojideki durum yüzünden bir paket B'den C'ye, C'den E'ye, E'den F'ye, F'den D'ye, D'den C'ye diye tekrar tekrar dolaşabilir. Paketin tekrar iletilmemesini sağlamak başka, paketin ağda sonsuza kadar dolaşmasını engellemek başka bir şeydir; ikincisi için age alanı vardır. Başlangıçta bu alan saniye cinsinden verildi (ör. 5 ya da 10 saniye yaşasın, her saniye bir azalsın), ama bunun çok etkili olmadığı görüldü ve alan hop sayısına dönüştürüldü. Paket bir düğümden diğerine geçtikçe değer bir azaltılır; sıfıra gelince paketin ömrü bitmiş olur ve gelen düğüm paketi gelmemiş kabul eder.

Hoca "drop" kavramını da açıkladı: paket düşürmek elden bir şey düşürmek değildir. Ağ kartından paket gelir, başlığı incelenir, TTL alanı sıfır görülür ve paketle hiçbir şey yapılmamaya karar verilir. Bu yapıldığı anda paket teknik olarak drop edilmiş, yani işlenmemiş olur.

> **Ders sonrası not:** Hoca age alanının "günümüzde istisnasız hop cinsinden" verildiğini söyledi. Hop cinsinden azaltılan alan büyük olasılıkla IP başlığındaki TTL alanıdır; OSPF'deki LSA yaşı (LS age) ise büyük olasılıkla hâlâ saniye cinsinden tutulur. İki kavram derste birlikte anlatıldı.

### 8.4 Güvenilir flooding

Slayttaki maddeler, hocanın okuduğu haliyle: sequence numarası ve age güvenilir flooding için kullanılır; yeni LSP'ler geldikleri hatlarda onaylanır (acknowledge). Düğüm yeni gelen LSP'yi gönderen komşuya "bu paketi senden aldım" diye onaylar ve o komşu dışındaki hatlara iletir. Yine kontrollü ve güvenilir bir flooding yapılır. Sonraki slaytta B yönlendiricisindeki LSP veritabanı ve bayrakları gösterildi: paket onaylandı mı, iletildi mi, hesaba katıldı mı; bir tarafta gönderme, diğer tarafta onay bayrakları vardır.

<!-- BELİRSİZ: B yönlendiricisinin LSP veritabanı slaytı eldeki karelerde yok; bayrakların ve satırların ayrıntısı nota alınmadı. -->

### 8.5 Değerlendirme

Link state yaklaşımında bütün yönlendiriciler topolojinin tamamıyla ilgili bilgiye sahiptir ve bu bilgi üzerinde dağıtık olarak sink tree hesaplar. Bu yüzden distance vector'daki durumun oluşma şansı yoktur: her biri aynı hesabı kendi bakış açısıyla yapar, kimin kimin üzerinden bağlı olduğunu bilir. Count-to-infinity sorunu yaşanmaz.

Güzel tarafı yükün dağıtılmış olmasıdır. Bir merkezin bütün düğümler için ayrı ayrı sink tree hesaplayıp dağıtması gerekmez; merkezi yapıda ek işlemci gücü ve bellek gerekirdi. Gereken bilginin dağıtılması ve sink tree'nin hesaplanması, sequence numaralarıyla senkronize edilmiş, bu numaraların ulaşma hızına bağlı yarı senkron bir biçimde gerçekleşir.

Tek önemli ölçüt güncellemenin ne sıklıkla yapılacağıdır:

- Çok sık güncelleme yapılırsa flooding tarafı ağır basar; link state değil de flooding yapılıyormuş gibi olur.
- Çok seyrek güncelleme yapılırsa ağdaki değişikliklerden haberdar olunmaz.

Doğru sıklık ağın büyüklüğüne, altyapısına, kullanılan teknolojilerin güvenilirliğine, hata oranlarına, düğümlerin açılıp kapanma, yeniden başlama ve çökme sıklığına bağlıdır. Hoca yerel ağlar için bu değerin OSPF belgelerinde 3 saniye olarak tanımlandığını söyledi. Hiyerarşik routing'de, sistemler arasında kullanıldığında bu süre ağın boyutuna, hatların hızına ve güvenilirliğine bağlı olarak çok daha uzun olabilir.

<!-- BELİRSİZ: Hocanın OSPF için söylediği "3 saniye" değerinin hangi zamanlayıcıyı (hello aralığı, LSA yenileme vb.) kastettiği altyazıdan anlaşılmıyor. -->

## 9. Hiyerarşik Routing

### 9.1 Fikir

Hiyerarşik routing dersin başındaki İstanbul-Ankara benzetmesinin uygulamasıdır: Ankara'ya gitmek isteyen biri İstanbul'da yola çıkarken Ankara'daki yolu sormaz; önce Ankara'ya varır, sonra orada yolu sorar. Routing'de de bu mantık uygulanmalıdır.

Slayttaki ifade (ekrandan, 01:30:00): "Hierarchical routing reduces the work of route computation but may result in slightly longer paths than flat routing." Slayttaki konuşmacı notu da bunu telefon örneğiyle açıklar: bir telefona ulaşmak için önce doğru ülkeye, sonra doğru şehre, sonra telefona gidilir. Her düğüm kendi bölgesindeki her düğüm için bir kayıt, diğer her bölge için tek bir kayıt tutar.

### 9.2 Slayttaki örnek

Soldaki topolojide 5 bölge (region) vardır:

- Region 1: 3 yönlendirici (1A, 1B, 1C)
- Region 2: 4 yönlendirici (2A, 2B, 2C, 2D)
- Region 3: 2 yönlendirici (3A, 3B)
- Region 4: 3 yönlendirici (4A, 4B, 4C)
- Region 5: 5 yönlendirici (5A, 5B, 5C, 5D, 5E)

Toplam $3 + 4 + 2 + 3 + 5 = 17$ yönlendirici vardır. Düz (flat) routing yapılırsa Region 1'de yalnız 3 yönlendirici olmasına rağmen 1A'nın 17 yönlendirici için bilgi tutması gerekir; bunların 14'ü kendi bölgesinde değildir. Bu, iki açıdan sorundur: o yönlendiricilerin bilgisinin oraya gelmesi ve komşulara aktarılması gerekir, LSP'lerin boyu uzar ve bant genişliği normal trafik yerine routing algoritmasının ihtiyaçlarına harcanır; ayrıca Region 1 içindeki routing için bu bilgiye ihtiyaç yoktur. Region 1'in dışarı çıkmak için iki seçeneği vardır: 1B ya da 1C.

1A'nın tabloları (ekrandan, 01:30:00):

| Hedef | Düz tablo: hat | Düz tablo: hop |
|---|---|---|
| 1A | - | - |
| 1B | 1B | 1 |
| 1C | 1C | 1 |
| 2A | 1B | 2 |
| 2B | 1B | 3 |
| 2C | 1B | 3 |
| 2D | 1B | 4 |
| 3A | 1C | 3 |
| 3B | 1C | 2 |
| 4A | 1C | 3 |
| 4B | 1C | 4 |
| 4C | 1C | 4 |
| 5A | 1C | 4 |
| 5B | 1C | 5 |
| 5C | 1B | 5 |
| 5D | 1C | 6 |
| 5E | 1C | 5 |

| Hedef | Hiyerarşik tablo: hat | Hiyerarşik tablo: hop |
|---|---|---|
| 1A | - | - |
| 1B | 1B | 1 |
| 1C | 1C | 1 |
| 2 | 1B | 2 |
| 3 | 1C | 2 |
| 4 | 1C | 3 |
| 5 | 1C | 4 |

Düz tabloda 17, hiyerarşik tabloda 7 kayıt vardır; tablo yaklaşık $17/7 \approx 2{,}4$ kat küçülür (hoca "2,5'te birine" dedi). Topoloji büyüdükçe ve bölge sayısı arttıkça kazanç daha da artar. Slayttaki ok, Region 5'e en iyi çıkışın 1C olduğunu, ama 5C için bunun geçerli olmadığını gösterir: düz tabloda 5C'ye 1B üzerinden 5 hop'la gidilir, hiyerarşik tabloda ise bütün Region 5 için 1C kullanılır. Yolların "biraz uzayabilmesi" bu demektir.

### 9.3 Özet ve kampüs benzetmesi

Hiyerarşik routing şunu söyler: bulunduğun bölgeyle ilgili routing bilgisini en ince ayrıntısıyla tut; diğer bölgelerin içini bilmene bile gerek yok, yalnız o bölgelere nasıl gideceğini bil. İnternette TCP/IP ayrıntılarına girildiğinde tamamen hiyerarşik routing uygulandığı görülecek.

Hoca bunu kampüsle de örnekledi: kampüste başka bir fakültenin içindeki her ayrıntıyı bilmek zorunda değilsiniz; kendi fakültenizi, kendi bölümünüzü bilirsiniz. Oraya gidince sorarak öğrenirsiniz.

Özetle: bir tarafta link state (OSPF ve IS-IS), diğer tarafta hiyerarşik routing kullanılır.

## 10. Broadcast, Multicast ve Anycast Routing

### 10.1 Broadcast routing ve reverse path forwarding

Broadcast, bir bilginin bütün düğümlere gönderilmesidir. Bilgi ağda her yere yayılırken, üzerinden geçtiği düğümlerin bilgisi pakete eklenirse, son varılan yerden geriye doğru yol bulunmuş olur. Hoca bunu ekmek kırıntısı bırakıp dönüşte kırıntıları izlemeye benzetti. Bir başka benzetme: hiç gitmediğiniz bir yere bir arkadaşınız gidip dönmüşse, ona nasıl gittiğini sorarsınız, o da size tarif eder.

Yani önce bilgi ileri yönde yayılır, routing ise geri yönde oluşturulur. İleri yönde yayılmayı broadcast sağlar; buradaki broadcast, flooding'in kibarca, teknik olarak ifade edilmiş halidir. Yol geri dönüşte oluşturulduğu için bu yöntem reverse path forwarding diye geçer: geri dönüşte oluşturulan yol, paketleri ileri göndermek için kullanılır. Önce broadcast edilir, sonra geri dönüşler toplanır ve geri dönüşler toplanırken herkes kendi yolunu bulur.

> **Ek bilgi (derste anlatılmadı):** Ders kitabındaki tanımda reverse path forwarding büyük olasılıkla şöyle çalışır: bir yönlendirici, yayın paketini ancak kaynağa paket gönderirken kendi kullandığı hattan gelmişse ileterek diğer hatlara yayar; başka bir hattan gelen kopyayı muhtemel bir tekrar sayıp atar. Böylece yönlendiricinin kaynağa giden kendi yolu, yayını sınırlamak için ters yönde kullanılmış olur.

### 10.2 Multicast routing

Broadcast bilginin herkese gitmesi, multicast ise bir alt gruba gitmesidir. Slayttaki ifade (ekrandan, 01:35:00): "Multicast sends to a subset of the nodes called a group." Bu alt kümedeki düğümlere grup denir; bazı multicast routing protokollerinde "group" kelimesi görülünce multicast alt kümesinin kastedildiği anlaşılır.

Yoğun durum (dense case): her grup ve her kaynak için ayrı bir ağaç kullanılır. Slayttaki dört çizim şunlardır: grupları 1 ve 2 olan ağ; S kaynağından kurulan kapsayan ağaç (spanning tree); S'den grup 1'e multicast ağacı; S'den grup 2'ye multicast ağacı. Düğümlerin hangi gruba ait olduğu üzerlerindeki 1, 2 ya da "1, 2" etiketleriyle gösterilir. Konuşmacı notu, ağaç sayısının düğüm sayısı çarpı grup sayısı kadar olabileceğini ve bunun, grupların ağın çoğunu kapladığı durumda değdiğini belirtir.

Seyrek durum (sparse case): gruplarda az eleman olabilir. Hoca "sparse" kelimesini seyrek matrislere benzetti: çoğu eleman sıfırdır, çok azı sıfırdan farklıdır. Bu durumda her kaynak için ayrı ağaç kurmak yerine yapı içinde bir omurga kurulur; omurganın merkezine core denir. Bu ağaç, mümkün olduğunca bütün grup üyelerine dokunacak, yakınlarından geçecek biçimde kurulur (core-based tree).

Hoca bu arada sordu: ağaç ile graf arasındaki fark nedir? Cevap: ağaçta kapalı çevrim yoktur ve ağaç bir noktadan başlayıp diğer noktalara doğru ilerler.

Slayttaki core-based tree örneğinde göndericinin (sender) iki farklı konumu gösterildi:

- Gönderici core'un hemen yanında, bir hop uzaklıktadır. Paketi doğrudan core'a gönderir; core onu ağaç üzerinde multicast eder. Multicast hop hop ilerler; core her üyeye ayrı ayrı mesaj göndermez.
- Gönderici core'a iki hop uzaklıktadır, ama kendisine daha yakın ve ağaç üzerinde olan bir düğüm vardır. Gönderici paketi bu düğüme gönderir. Bu düğüm paketi bir yandan ağacın kendi tarafına iletir, bir yandan da core'a iletir. Core paketi ağacın diğer dallarına dağıtır; paketi kendisine gönderen tarafa geri göndermesine gerek yoktur, çünkü o düğüm paketi kendi tarafına zaten göndermiştir.

<!-- BELİRSİZ: Core-based tree slaytı eldeki karelerde yok; göndericilerin konumu altyazıdaki anlatımdan aktarıldı. -->

### 10.3 Anycast routing

"Any" herhangi biri demektir. Broadcast herkese, multicast bir gruba gider; anycast ise grubun herhangi bir üyesine gider. Slayttaki ifade (ekrandan, 01:40:00): "Anycast sends a packet to one (nearest) group member." Slaytta "grup 1'e anycast yolları" ve "'düğüm' 1'e sink tree'nin görünen topolojisi" çizimleri vardır: grubun bütün üyeleri tek bir düğüm gibi görünür ve normal routing bu tek düğüme giden en kısa yolu bulur.

Hocanın benzetmesi: ders geç başlayacaksa bu bilgiyi her öğrenciye tek tek söylemek yerine sınıftan herhangi birine söylerseniz, o kişi bilgiyi yayar; bu anycast'tir (yayma kısmı değil, herhangi birine söyleme kısmı).

Kullanım alanları:

- Coğrafi anycast (geo-anycast): araçlar arası haberleşmede bir araç kaza yaptığında ya da frene bastığında bu bilginin otobanda arkasındaki araçlardan herhangi birine gitmesi yeterlidir; o araç diğerlerine aktarır.
- Yük dengeleme ve hata toleransı: eşdeğer çalışan bir DNS sunucu grubu düşünün; herhangi birine gelen sorguya aynı cevap verilir. Sorgular bir sunucuya yüklenmek yerine anycast adresine gönderilir ve sunuculara dağılır; cevap olması gerektiği gibi döner. Konuşmacı notu da anycast'in pratikte en yakın kök DNS sunucusuna ulaşmak için kullanıldığını belirtir (ekrandan, 01:40:00).

## 11. Ad Hoc Ağlarda Routing

Mobil hostlar için routing konusuna bu derste girilmedi. Ad hoc ağlarda routing kısaca konuşuldu. Kablosuz sensör ağlarında AODV (Ad hoc On-demand Distance Vector) gibi yöntemler kullanılır. Kenara konduğu söylenen distance vector burada yeniden karşımıza çıkar.

Count-to-infinity sorunu, düğümlerin bir zincir gibi arka arkaya dizildiği topolojilerde ortaya çıkar. Arada kablo bulunmayan, tamamen kablosuz haberleşen sensör ağlarında düğümlerin bu biçimde bağlanma olasılığı çok düşüktür. Distance vector'ın yükü hafif ve yapısı basit olduğu için de sensör ağlarında kullanılabilir.

Ad hoc ağlara Türkçede "tasarsız ağ" da denir. Kağıt üzerinde kimin kiminle bağlanacağı önceden hesaplanmaz, bir topoloji çizilmez. Düğümler açıldıkları anda kablosuz bağlantılarla ağın parçası olur ve komşuluklarını sanal olarak belirler; böylece kablosuz bağlantılar üzerinden linkler oluşur.

> **Hocanın vurgusu:** Yeni bir teknoloji, yeni bir yapı ya da yeni koşullar altında, denenmiş ve kenara konmuş algoritmalar tekrar tekrar karşınıza çıkar.

Bir sonraki konu tıkanıklık denetimidir (congestion control). Son karede görünen slayt, tıkanıklığın ağ ve taşıma katmanlarının birlikte sorumluluğu olduğunu ve burada ağ katmanı tarafına bakılacağını söyler; başlıklar traffic-aware routing, admission control, traffic throttling ve load shedding'dir (ekrandan, 01:45:00).

## Örnek Sorular

**Soru 1** (derste sözlü, 00:15:39): Bir routing algoritması karar verirken hangi ölçütleri optimize etmeye çalışabilir?

> **Cevap (derste verildi):** Verimlilik (hat kapasitesinin ne kadar etkin kullanıldığı), adalet, maliyet (ör. servis sağlayıcılar arasında geçişin parasal bedeli), hız, gecikme, güvenilirlik. Slayttaki örnek adalet ile verimlilik arasındaki seçimdir.

**Soru 2** (derste sözlü, 00:45:22; konu slaytı ekranda): J düğümünün komşuları A, I, H ve K, gecikmeler JA = 8, JI = 10, JH = 12, JK = 6'dır. A'nın vektöründe B'ye mesafe 12, C'ye 25; I'nın vektöründe B 36, C 18; H'nin vektöründe B 31, C 19; K'nın vektöründe B 28, C 36'dır. J'nin B'ye ve C'ye yeni mesafesi ve çıkış hattı nedir?

> **Cevap (derste verildi):** B için $\min(12+8,\ 36+10,\ 31+12,\ 28+6) = \min(20, 46, 43, 34) = 20$, çıkış hattı A. C için $\min(25+8,\ 18+10,\ 19+12,\ 36+6) = \min(33, 28, 31, 42) = 28$, çıkış hattı I. (Hoca I üzerinden B maliyetini 44 okudu; doğrusu 46'dır, sonuç değişmez.)

**Soru 3** (derste sözlü, 00:46:38): A'nın J'ye gönderdiği vektördeki değerlerden kaç tanesi A açısından güvenilirdir?

> **Cevap (derste verildi):** Dört tanesi: A'nın kendine olan mesafesi (0), doğrudan komşuları B'ye ve E'ye olan mesafeleri ve J'ye olan mesafesi. Diğerleri komşulardan gelen bilgilerle hesaplanmış değerlerdir.

**Soru 4** (ekrandan, 00:50:00): A-B-C-D-E doğrusal ağında, B, C, D, E'nin A'ya uzaklıkları 1, 2, 3, 4 iken A-B bağlantısı kopuyor. İlk altı değişimden sonra uzaklıklar nasıl değişir?

> **Cevap (derste verildi, slayttaki tablo):** 1. değişim 3 2 3 4; 2. değişim 3 4 3 4; 3. değişim 5 4 5 4; 4. değişim 5 6 5 6; 5. değişim 7 6 7 6; 6. değişim 7 8 7 8. Değerler sonsuza doğru yavaşça artar; pratikte 16 hop'ta durdurulur.

**Soru 5** (ekrandan, 01:30:00): Slayttaki 5 bölgeli ağda 1A'nın düz ve hiyerarşik routing tablolarında kaçar kayıt vardır?

> **Cevap (derste verildi):** Bölgelerde 3 + 4 + 2 + 3 + 5 = 17 yönlendirici olduğu için düz tablo 17 kayıttır. Hiyerarşik tabloda 1A, 1B, 1C ile 2, 3, 4, 5 bölgeleri için 7 kayıt vardır.

**Soru 6** (derste sözlü, 01:36:35): Ağaç ile graf arasındaki fark nedir?

> **Cevap (derste verildi):** Ağaçta kapalı çevrim (döngü) yoktur ve ağaç bir noktadan başlayıp diğer noktalara doğru ilerler.

## Dersin Toparlaması

Bu derste ağ katmanında bir paketin hangi hattan gönderileceğine karar veren routing algoritmaları işlendi. Önce routing (karar) ile forwarding (uygulama) ayrıldı ve optimallik ilkesiyle her düğümün kendi sink tree'sine sahip olduğu gösterildi. Dijkstra'nın en kısa yol algoritmasında ağırlığın fiziksel mesafe değil bir maliyet olduğu vurgulandı. Flooding en güvenilir ama en verimsiz yöntem olarak, hem karşılaştırma ölçütü hem de akıllı algoritmaların başlangıç aşaması olarak anlatıldı. Dağıtık distance vector algoritması bir sayısal örnekle işlendi; iyi haberin hızlı, kötü haberin yavaş yayıldığı count-to-infinity sorunu ve 16 hop sınırı gösterildi.

Bu sorun nedeniyle bugün kullanılan link state routing'e geçildi: LSP'lerle kontrollü ve güvenilir flooding, sequence ve age alanları, her düğümde Dijkstra. Ölçeklenebilirlik için hiyerarşik routing, ardından broadcast (reverse path forwarding), multicast (yoğun durumda kaynak başına ağaçlar, seyrek durumda core-based tree) ve anycast yönlendirme kısaca anlatıldı. Eski algoritmaların ad hoc ve sensör ağlarında yeniden kullanıldığı belirtildi. Bir sonraki derste tıkanıklık denetimi (congestion control) işlenecek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
