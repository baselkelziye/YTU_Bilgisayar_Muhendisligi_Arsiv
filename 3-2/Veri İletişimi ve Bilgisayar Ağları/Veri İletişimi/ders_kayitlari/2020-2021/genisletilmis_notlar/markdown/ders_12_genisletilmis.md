# Ders 12 Genişletilmiş Notu: Devre ve Paket Anahtarlama, Datagram, Sanal Devreler ve Ağ Cihazları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Neden Anahtarlamaya İhtiyaç Var?
- 2. Anahtarlama Türleri
- 3. Örnek Ağ ve Rota Seçimi
- 4. Devre Anahtarlama (Circuit Switching)
- 5. Üç Aşamalı Kurulum
- 6. Space Division: Crossbar ve Multistage
- 7. Time Division ve TSI
- 8. Hibrit ve Yazılımsal Anahtarlama
- 9. Paket Anahtarlama (Packet Switching)
- 10. Datagram
- 11. Sanal Devre (Virtual Circuit): SVC ve PVC
- 12. Çerçeve Boyutunun İletim Süresine Etkisi
- 13. Datagram ile Sanal Devrenin Karşılaştırılması
- 14. Ağ Cihazları ve OSI Katmanları
- Örnek Sorular

## 1. Neden Anahtarlamaya İhtiyaç Var?

Hoca dersin bu bölümüne, şimdiye kadar daha çok OSI referans modelinin fiziksel katmanı ve özellikle veri bağı katmanı üzerinde durulduğunu hatırlatarak başladı. Günümüzde en çok kullanılan model TCP/IP'dir, ama bu derste OSI modeline odaklanılmıştır; üst katmanlar başka derslerde ayrıntılı görülecektir. Anahtarlama (switching) konusu veri bağı katmanından ağ katmanına doğru geçişte yer alır.

Birden fazla bilgisayarı birbirine bağlamak için farklı topolojiler ve ağ türleri görülmüştü: bus, star, ring, mesh. Yerel alan ağı (LAN) bir ev ya da ofis gibi 5-10 bilgisayarın bağlandığı küçük bir alandır. Böyle bir alanda bus topolojisi rahatça kurulabilir, hatta 5 ya da 10 bilgisayarı tam mesh ile birbirine bağlamak bile mümkündür.

Geniş alan ağında (WAN) durum farklıdır. Bütün Türkiye'yi düşünün: bu kadar makineyi bir bus topolojisiyle bağlamak mümkün değildir, çünkü bus'ta hat üzerinde aynı anda tek bir veri bulunabilir. Ring'de veri halka boyunca dolaşır, star'da imkânlar biraz farklıdır, ama bunların hiçbiri geniş alanlarda doğrudan kullanılamaz. Bu yüzden geniş alanlar için ek anahtarlama teknikleri geliştirilmiştir.

## 2. Anahtarlama Türleri

Anahtarlamalı servisler temelde **connection-oriented** (bağlantı yönelimli) ve **connectionless** (bağlantısız) olarak ikiye ayrılır. Türleri şunlardır:

- **Devre anahtarlamalı servisler (circuit switching).**
- **Paket anahtarlamalı servisler (packet switching).**
- **Mesaj anahtarlamalı servisler (message switching).**
- Günümüzde bunlara ek olarak **yazılımsal anahtarlamalı ağlar (software switching)** da vardır; bunlardan dersin sonlarına doğru bahsedildi.

Mesaj anahtarlamalı servisler artık neredeyse kullanılmaz; bazı kitaplarda bu sınıflandırma hiç geçmeyebilir. Nedeni şudur: bir mesaj A noktasından B noktasına giderken aradaki her düğümde bilginin ayrı ayrı tutulması ve verinin her düğümden geçmesi gerekir.

## 3. Örnek Ağ ve Rota Seçimi

Hoca slayttaki örnek ağı kullandı (ekrandan, 00:15:00). Bulutun içinde 1'den 6'ya kadar numaralı santraller (anahtarlama düğümleri) vardır. Ekrandaki bağlantılar şöyledir:

- A makinesi 1 numaralı santrale bağlıdır.
- B makinesi 5 numaralı santrale bağlıdır.
- C makinesi 6 numaralı santrale bağlıdır.
- Santraller arası bağlantılar: 1-2, 1-3, 2-5, 2-4, 3-4, 3-6, 4-6, 5-6.

A, B ve C ayrı ayrı birer LAN'ın içinde olabilir; ama birbirleriyle iletişim kurdukları ağ bir WAN'dır ve veri aktarımı santraller üzerinden yapılır. A, B'ye veri göndermek istediğinde göze ilk çarpan yol 1-2-5'tir, ama 1-3-6-5 gibi başka yollar da vardır.

Yolun "kısalığı" **hop sayısıyla** ilgili olabilir. Hop, kaç santral üzerinden atlandığı, yani arada kaç bağ olduğu demektir. Ama en iyi yol her zaman en az hoplu yol değildir. Hoplar arasındaki mesafe (gönderim süresi) ve hoplar arasındaki trafik yoğunluğu da ölçüttür. Bazı durumlarda A'dan B'ye en mantıklı yol 1-2-4-3-6-5 bile olabilir. Bu kararı ağ katmanında (üçüncü katman) çalışan yönlendirme (routing) yöntemleri verir: statik yönlendirme, adaptif yönlendirme algoritmaları gibi. Bunlar ağ dersinde ayrıntılı görülecektir.

## 4. Devre Anahtarlama (Circuit Switching)

### 4.1 Telefon santrali benzetmesi

Hoca devre anahtarlamayı eski telefon santralleriyle anlattı. Cihazları birer telefon olarak düşünün. Santralin içinde anahtarlama elemanları vardır. A telefonu B'yi aramak istediğinde, A'dan B'ye fiziksel bir bağlantı bir anahtarlama şemasıyla sağlanır. Eskiden şehirlerarası görüşme yapmak isteyenler PTT'ye gidip arayacakları numarayı bildirir, santral arka tarafta devreyi bağlardı. Örneğin bağlantı 1, 2 ve 5 numaralı santraller üzerinden kurulur ve A'dan B'ye gerçekten bir devre oluşur. Her düğümün içinde farklı anahtarlama teknikleri olabilir, ama sonuçta yol bu tekniklerle oluşturulmuş olur.

(Slayt başlığında "Curcuit" yazım hatası vardır; doğrusu "Circuit". Hoca da bunu derste belirtti.)

### 4.2 Ücretlendirme

A ile B arasında bir hat tesis edildiğinde, hat kullanılsa da kullanılmasa da tesis süresi için ücret ödenir. Çünkü konuşmak isteyen iki uç için bir devre tamamlanmıştır ve başkası kullanamaz. Hoca bunu internetle karşılaştırdı: internete sürekli bağlıyız ama bağlı kaldığımız her dakika için ödeme yapmayız; ne kadar indirme ve yükleme yaptığımıza, yani paket boyutuna göre ücretlendiriliriz. Devre anahtarlamada ise hat size ne kadar süre tesis edildiyse ona göre ödersiniz; hattı boş bıraksanız bile.

### 4.3 Hattaki kontrol sinyalleri

Devre üzerinden yalnız bilgi (örneğin ses) gönderilmez. Santraller hattı yönetmek için farklı sinyaller kullanır:

- Hata algılamak için ayrı bir frekans.
- Santrallerin hattın doluluğunu algılaması için sinyaller.
- Telefon örneğinde: B meşgulse arayanın kulağına gelen meşgul sinyali, B'nin telefonunu çaldıran çalma sinyali.

Bu sinyaller tek kablo üzerinden farklı genliklerde gönderilebilir ya da kontrol için ayrı kablo kullanılabilir.

Bir de kontrol bilgisinin ne zaman gönderileceği tasarım kararıdır. A'nın B'ye hâlâ bağlı olduğunu denetleyen bir kontrol tonu düşünelim. İki yol vardır:

- **Yalnız bilgiyle birlikte göndermek (piggyback gibi):** Konuşurken bağlantıyı denetleyen sinyal ses bilgisine yüklenerek gider. Konuşma yoksa kontrol verisi de gitmez.
- **Sürekli göndermek:** Konuşulsun ya da konuşulmasın, bağlantının sağlıklı sürdüğünü gösteren sinyal santraller ya da karşılıklı uçlar tarafından hatta sürekli bulunur.

### 4.4 Kapasite, kuyruk ve en zayıf halka

Devre anahtarlama donanımsal bir anahtarlamadır. Hocanın örneğinde 1 numaralı santralde 15 x 15 = 225 farklı anahtarlama noktası vardır. 225 cihaz bağlandığında santral 226. cihazı artık anahtarlayamaz. Her santralin donanımla belirlenmiş bir kapasitesi vardır.

Avantajı şudur: santral bir düğümü kendi donanımı üzerinden bağladıysa ona tam erişim (full access) verir. Düğüm hattı tam kapasite kullansa da kullanmasa da hat ona ayrılmıştır. Time division multiplexing'de ise (daha önceki derslerde görülmüştü) zaman örneğin 300 dilime bölünmüşse 301. düğümün isteği de alınır ama bir kuyruğa konur. Devre anahtarlamada böyle bir kuyruk mekanizması ve kuyruk gecikmesi yoktur; veri doğrudan karşı tarafa gider.

En büyük sıkıntı şudur: A'dan C'ye 1-2-4-6 yolundan bağlantı kurulduğunu düşünelim. Yoldaki bağlantılardan hangisi en yavaşsa, yani zincirin en zayıf halkası hangisiyse, bütün bağlantının hızı o olur. 1-2 arası çok hızlı olsa bile 2-4 arası yavaşsa A'dan C'ye bütün bağlantı 2-4 hızında çalışır. Burada yavaşlığın nedeni bir düğümün yükünün fazla olması, mesajları kuyrukta bekletmesi ya da tamponunun taşması değildir; bağlantı donanımsal olarak anahtarlandığı için her halka kendi donanım kapasitesinin izin verdiği en yüksek hızla gönderir.

> **Hocanın vurgusu:** Devre anahtarlamada bütün bağlantının hızı, yol üzerindeki en yavaş halkanın hızıdır.

## 5. Üç Aşamalı Kurulum

Slaytta devre anahtarlamanın üç aşaması verilir (ekrandan, 00:30:00):

- **Establishing connection:** bağlantının kurulması.
- **Transmiting:** iletim (slayttaki yazımıyla).
- **Terminating connection:** bağlantının sonlandırılması.

Hoca bunu eski ev telefonuyla anlattı:

1. **Bağlantı kurma.** Ahizeyi kaldırırsınız ve hat müsait tonu (available tone) çalar; bu ton "hat şu an müsait, kullanabilirsin" demektir. Her zaman bu ton çalmayabilir; meşgul tonunun da farklı frekans aralıkları vardır ve her biri bir anlam taşır. Ton duyulduktan sonra numara çevrilir. Talep karşı tarafa gider; karşı taraf meşgulse ya da müsaitse buna göre farklı bir ton duyarsınız. Bunların hepsi bağlantının kurulma (establish) aşamasıdır.
2. **İletim.** Karşı taraf müsaitse ve telefonu açarsa kurulum biter, iletim (transmitting) başlar. Karşılıklı konuşma, yani karşılıklı veri aktarımı yapılır. Hoca konuşma örneğini sezgi için kullandığını, iki ucun bilgisayar da olabileceğini belirtti.
3. **Sonlandırma.** Ahize yerine konunca ya da kapatma tuşuna basılınca bağlantıyı sonlandıran bir sinyal gönderilir. Sonlandırma taraflardan biri tarafından tek taraflı ya da eş zamanlı yapılabilir.

Hoca bir yan bilgi olarak eski ev telefonlarının elektriğe takılmadan çalıştığını hatırlattı: hattın içinde elektrik de vardır. Telefonun çalışması için yüksek gerilim gerekmez; yalnız çalma sırasında hocanın hatırladığı kadarıyla 70-80 V civarında bir gerilim gelir, bu da dokunulursa çarpabilir.

> **Ders sonrası not:** Hocanın kendi hatırladığına dayanarak verdiği 70-80 V değeri, büyük olasılıkla klasik analog hatlardaki çalma (ring) gerilimine karşılık gelir; bu değer ülkeye ve santrale göre değişebilir.

## 6. Space Division: Crossbar ve Multistage

### 6.1 Space division fikri

A, B ve C'nin aynı LAN'da olduğunu, 1, 2, 3, 4 numaralı düğümlerin ise uzak bir yerde (ör. biri Yozgat'ta, öbürü Antalya'da) olduğunu düşünelim. A, B, C kendi aralarında LAN teknolojileriyle konuşabilir; ama 1-4 ile konuşmak için artık WAN gerekir. Space division (alan bölmeli) anahtarlamada donanım biriminin her elemanı ayrı ayrı anahtarlanabilir. A, 1-4'ten hangisine bağlanmak istiyorsa, devrenin o elemanının kapatılması gerekir. Devreyi kapatmak, karşı tarafa elektrik iletmek gibi düşünülebilir. Bu anahtarlama kutularına trunk da denir.

### 6.2 Crossbar

Slayttaki crossbar şeması şöyledir (ekrandan, 00:35:00):

- Satırlarda girişler vardır: A, B, C.
- Sütunlarda çıkışlar vardır: 1, 2, 3, 4.
- Her kesişimde bir anahtar bulunur. Boş daire açık (open), dolu daire kapalı (close) anahtarı gösterir.
- Ekrandaki durumda A-1, B-2 ve C-4 kesişimleri kapalıdır; diğer bütün kesişimler açıktır.

| | 1 | 2 | 3 | 4 |
|---|---|---|---|---|
| A | kapalı | açık | açık | açık |
| B | açık | kapalı | açık | açık |
| C | açık | açık | açık | kapalı |

A ile 1'in kesişimindeki anahtar kapatıldığında A ile 1 bağlanmış olur. Teoride her satırda ve her sütunda aynı anda tek bir kapalı anahtar beklenir. Ama örneğin B santrali A ile 1 arasındaki konuşmayı dinlemek isterse, B satırında 1. sütundaki anahtarı da kapatabilir; böylece üç taraflı bir görüşme oluşur. Benzer şekilde A da kendi satırında başka bir anahtarı kapatırsa, başka bir görüşmeyi kendi görüşmesine dahil eder. Durum oldukça karışık bir hal alabilir: A biriyle konuştuğunu sanırken başka bir taraftan da ses gelebilir.

Hoca, 90'lı yıllarda eski telefonlarda konuşurken başka konuşmaların duyulmasını buna bağladı. Bu bilinçli bir kapatma olabileceği gibi, devre elemanlarının eskimesi, birbirine baskı yapması, bozulması ya da arızalanması sonucu istemsiz bir devre kapanması da olabilir. Bu yönteme **crossbar** denir.

### 6.3 Multistage

Multistage yapıda birçok crossbar birbirine farklı şekillerde bağlanarak daha büyük bir anahtarlama alanı oluşturulur. Bir cihaz başka bir cihaza farklı alternatif yollardan ulaşabilir. Bu alternatif yollar arasında kesişimler olabilir: siz bir crossbar'dan diğerine veri gönderirken başka biri de aynı crossbar üzerinden başka bir crossbar'a veri gönderiyor olabilir.

Hoca örnek verdi: büyük kapasiteli bir ara santral Ankara'da olsun. Bursa'daki bir düğümden Ankara üzerinden Hatay'a veri gönderilirken, aynı anda başka biri de Hatay'la konuşuyor olsun. Ankara'daki bağlantının bir ucunda A ve B, diğer ucunda C ve D olsun; A, C ile, B de D ile konuşsun. Aynı yol üzerinde zaten bir bağlantı kurulduysa yeniden bağlantı kurmaya gerek yoktur. Böyle durumlarda zamanın yönetilmesi gerekir; devre elemanları doğru karar vermezse sesler birbirine karışabilir. Telefonu kaldırdığınızda, hiç konuşmasanız bile ses duymanız eski telefonlarda olağandı. Günümüzde cep telefonları ve VoIP kullanan ev telefonları yüzünden bu sorunlar çok azalmıştır.

## 7. Time Division ve TSI

### 7.1 Zaman bölmeli anahtarlama

Time division'da hat zamana bölünür; ağ elemanları kurulmuş hattı "şimdi sen kullan, şimdi sen kullan" diye sırayla paylaştırır. Bu, daha önceki derslerde görülen zaman bölmeli çoğullamanın devre anahtarlamada kullanılmasıdır.

Slayttaki şema şöyledir (ekrandan, 00:40:00):

```text
A, B, C, D -> MUX -> [ D | C | B | A ] -> MUX -> W, X, Y, Z
```

Soldaki MUX, A, B, C, D girişlerini sırayla zaman dilimlerine koyar; sağdaki birim bunları W, X, Y, Z çıkışlarına dağıtır.

### 7.2 TSI

Time division yaparken önemli bir eleman TSI'dır (ekrandan, 00:45:00). Çoğullayıcıdan çıkan verinin gönderim sırası ile karşı tarafa ulaşma sırası aynı olabilir; ama TSI bu sırayı değiştirebilir. Ekrandaki şemada MUX'tan çıkan D C B A sırası TSI'dan geçtikten sonra B A D C olur:

```text
A,B,C,D ─> MUX ─> [ D | C | B | A ] ─> TSI ─> [ B | A | D | C ] ─> MUX ─> W,X,Y,Z
```

Bu sayede örneğin çok yavaş gönderen bir yerden gelen veri ile hızlı gönderen bir yerden gelen veri yeniden düzenlenebilir. Bağlantı kurulmuş olsa bile, bu bağlantının içinden hangi paketin daha hızlı ya da daha çok iletileceğini denetleyen ek bir mekanizma oluşur. Bu dilimleri ve hangi dilimde hangi paketin (çerçevenin) gideceğini kontrol eden yazılımsal bir arayüz söz konusudur.

> **Ders sonrası not:** Hoca ve slayt TSI'yı "Time Slot Interface" diye adlandırdı (slaytta yazı kesik görünüyor). Kaynaklarda bu birimin standart adı büyük olasılıkla **Time-Slot Interchange**'dir; işlevi dilimlerin sırasını değiştirmektir.

Bu esnekliğin bir bedeli vardır. Araya giren her karar mekanizması zamansal bir külfettir: paketler ortada duran bir birimin "sen önce git, sen sonra git" kararını beklemek zorunda kalır ve sistem yavaşlar.

### 7.3 Space division ile time division arasındaki fark

> **Hocanın vurgusu:** Space division'da kapasite dolana kadar bağlanan bütün cihazlara, devrenin en zayıf halkası hızında hız ve bağlantı garantisi verilir. Time division'da böyle bir garanti yoktur.

Time division'da saniyenin 4 dilime bölündüğünü, yani saniyede 4 paket gönderilebildiğini düşünelim. 17 kaynak bağlıysa hemen bir kuyruk oluşur. 4'ten az cihaz bağlıysa sistem space division gibi gerçek zamanlı gönderim yapabilir. Zaten time division'ın amacı, zaman dilimlerinden daha fazla göndermek isteyen kaynak ya da paket olduğunda (bir kaynak aynı anda binlerce sıralı paket göndermek isteyebilir) hattı paylaştırmaktır.

İki yaklaşımın davranışı şöyle karşılaştırıldı:

- **Space division:** Bağlanan cihazın işi en zayıf halka hızında hemen görülür. Ama bütün devreler doluysa yeni bağlanmak isteyen hiç bağlanamaz; telefonu açar, çalma tonu bile yoktur. Bir süre dener, sonra vazgeçebilir.
- **Time division:** Her istek kabul edilir. Ama "işini göreceğim, biraz bekle" denir; veri bir tamponda, kuyrukta bekler ve ilk fırsatta iletilir.

Hoca space division'daki belirsizliği bankanın telefon sırasına benzetti: "Şu an 17. sıradasınız" denir ama o 17 kişinin her biri yarımşar saat konuşursa ne kadar bekleyeceğiniz belli değildir; hepsi birkaç saniyede kapatırsa sıra hemen de gelebilir. Diğer benzetmesi PTT idi: içeriye 100 kişi alınmış ve "bundan sonra kimseyi alamayız" deniyor. Time division ise posta sistemine benzer: söyleyeceğinizi söylersiniz, mesaj geç de olsa yola çıkar.

## 8. Hibrit ve Yazılımsal Anahtarlama

### 8.1 Hibrit anahtarlama

Bir sistemin illa yalnız space ya da yalnız time division olması gerekmez; ikisinin birlikte kullanıldığı hibrit yapılar vardır. Slaytta şu örnekler sayılır (ekrandan, 00:50:00):

- TST (Time-Space-Time).
- TSST (Time-Space-Space-Time).
- STTS (Space-Time-Time-Space).

Hocanın örneği: bir anahtarlama donanım biriminde 100 anahtar olsun. Bunların 50'si time division yapacak şekilde ayarlanır ve örneğin 5000 ekonomik telefon hattı abonesine paylaştırılır; bu aboneler gerektiğinde kuyrukta bekler. Kalan 50 anahtar ise doğrudan (space division ile) iş hatlarına ayrılır; bu abone aramak istediğinde hizmet hemen sağlanır ve hat sürekli açıktır.

### 8.2 Yazılımsal anahtarlama

Günümüzde anahtarlama en üst katmanlarda yazılımla da yapılabilir: **software switching**, örneğin **VoIP** (sesin IP üzerinden iletilmesi). Hoca, cep telefonuyla ararken bazen ekranda bir Wi-Fi sembolü çıktığını ve sesin Wi-Fi üzerinden gidip gitmediğini merak ettiğini söyledi. Bir öğrenci, telefonun sesi gerçekten Wi-Fi üzerinden aktarabildiğini, normal mobil sinyalin zayıf olduğu yerlerde kablosuz ağ üzerinden görüşme yapılabildiğini anlattı. Hoca, Wi-Fi koptuğunda görüşmenin kopup kopmadığı ya da hemen hücresel şebekeye geçip geçmediği gibi soruların da ilginç olduğunu belirtti.

> **Ek bilgi (derste anlatılmadı):** Bu özellik genellikle "Wi-Fi Calling" ya da VoWiFi diye anılır; operatörün ses servisini IP üzerinden Wi-Fi ağına taşır. Destekleyen sistemlerde görüşme Wi-Fi ile hücresel ağ arasında devredilebilir.

### 8.3 Devre anahtarlamanın sınırı

Devre anahtarlama iyi bir yöntemdir, ama veri aktarım hızları çok yüksek değildir. Daha çok telefon şebekesi gibi işlerde ya da düşük ve belirli kapasitede veri gönderiminde kullanılır. Trafik **bursty** (patlamalı) ise, yani bir süre durgun kalıp sonra aniden ağ kartını dolduracak kadar yoğun veri alıp veriliyorsa (ör. büyük bir dosya indirme), devre anahtarlama bu yükü tam olarak kaldıramaz.

## 9. Paket Anahtarlama (Packet Switching)

Paket anahtarlamalı yöntemler, veri trafiğinin yoğun olduğu ve anlık veri patlamalarının yaşandığı ağlar için daha uygundur. Slaytta artıları şöyle verilir (ekrandan, 01:15:00):

- **Bursty:** patlamalı trafiğe uygundur.
- **Billing (ücretlendirme):** Devre anahtarlamada devre tahsis edildiği andan itibaren, veri iletilse de iletilmese de ücret ödenir. Paket anahtarlamada karşıya ne kadar paket gönderildiyse (çerçeve boyutu kadar) o kadar ödenir.
- **Additional capacity in bursty times:** çok yoğun trafik dönemlerinde ek kapasite sağlayabilen mekanizmalar vardır.
- **Adaptive:** Devre anahtarlamada tek bir bağlantı ve tek bir yol vardır; bütün paketler hep o yoldan gider. Paket anahtarlamada ise ağ içinde hangi rota daha müsaitse oradan gidilebilir. Örneğin karşıya gönderilen 5 paketin beşi de farklı yoldan gidebilir.

Slayttaki ağda gönderici A düğümüne, alıcı Z düğümüne bağlıdır; ara düğümler B, C, D, E, F'dir (ekrandan, 01:15:00).

## 10. Datagram

Paket anahtarlama yöntemlerinin ilki **datagram**'dır. Hoca datagramı posta sistemine benzetti. Gönderici alıcıya bir mesaj gönderir. Sistem mesajın hangi yoldan gideceğini söylemez, ne kadar sürede gideceğini söylemez; ulaştıktan sonra duruma göre ulaştı bilgisi verebilir ya da vermeyebilir. Eski posta sistemindeki iadeli taahhütlü gönderi buna örnektir.

> **Ders sonrası not:** Hoca datagram servisinin mesajı "kesinlikle karşı tarafa ileteceği" garantisini verdiğini söyledi; dersin ilerleyen kısmında ise paketin korunacağının garantisi olmadığını belirtti. Datagram servisi (ör. IP) büyük olasılıkla "en iyi çaba" (best effort) ile çalışır: teslim, sıra ve süre garantisi vermez; güvenilirlik gerekiyorsa üst katmanlarda sağlanır.

Datagram tekniğinde göndericiden alıcıya giden bir sürü olası rota vardır ve her paket o an hangi rota en müsaitse oradan gönderilir. 300 paket gönderilecekse 300'ü de farklı yoldan gidebilir. Bu yüzden paketlerin **karşı tarafa ulaşma sırası** gönderim sırasından farklı olabilir: 1, 2, 3, 4, 5 numaralı paketler sırayla farklı yollardan gönderildiğinde, karşıya ilk ulaşan 3 numaralı paket olabilir.

Datagramda her pakette gönderici ve alıcının adresi bulunur. Yönlendiriciler bu adreslere ve kendi adres tablolarına bakarak her paket için ayrı karar verir.

## 11. Sanal Devre (Virtual Circuit): SVC ve PVC

### 11.1 Sanal devre fikri

Paket anahtarlamada gerçek bir devre yoktur. Ama sanal devre yönteminde, göndericiden alıcıya giden ilk paketler müsait bir hat belirledikten sonra bu hat üzerinde hangi düğümlerden geçileceği belli olur. Böylece bu hat üzerinde gerçek değil **sanal** bir devre kurulur ve bağlantı yalnız o hat üzerinden sağlanır.

Hoca bunu yol tarifine benzetti: Ankara'ya gidecek birine biri "otobandan gitme, Bolu'da kaza var, Eskişehir üzerinden git" der. Eskişehir yolundan gitmeye karar verirseniz, bağlantı sonlanana kadar hep o yoldan gidersiniz; Bolu'daki kaza kaldırılmış olsa bile. Aynı göndericiden aynı alıcıya daha sonra (birkaç ms sonra) yeni bir gönderim yapılacaksa, duruma göre yeni bir sanal devre kurulur. Devre anahtarlamada ise A'dan B'ye her zaman aynı yoldan gidiliyordu.

Slayttaki sınıflandırma şöyledir (ekrandan, 01:20:00):

- Virtual Circuit (VC)
  - Switched (SVC)
    - VCI: Virtual Channel Identifier (rotayı ilk paket belirler: "First Package!").
  - Permanent (PVC)
    - CI: Channel Identifier.

### 11.2 Switched Virtual Circuit (SVC)

SVC'de ilk paket gönderilir ve yolu o belirler; sonraki paketlere "artık bu yoldan gideceksin" denir. Yol üzerindeki santrallerin ya da ağ elemanlarının kimlikleri **virtual channel identifier (VCI)** olarak tutulur ve paketler yollarını bu kimlikler üzerinden bulur.

Datagramda ise her pakette gönderici ve alıcı adresi vardır. Bu adresler (örneğin IP adresleri) küçük değildir; iletim tekniğine göre bir paket yalnız birkaç baytlık veri taşıyor olabilir ve buna ayrıca gönderici ile alıcı adresi eklenir. Sanal devrede ise yalnız VCI değerleri tutularak, yani hangi düğümlerden geçileceği sayısal bir dizin olarak saklanarak ciddi tasarruf sağlanır.

### 11.3 Permanent Virtual Circuit (PVC)

PVC'de hangi rotadan gönderim yapılacağını servis sağlayıcı söyler. Gönderici ile alıcı arasında hizmeti sağlayan bir servis sağlayıcı vardır; veri ona iletildiğinde, verinin belirlenen yoldan gitmesini o sağlar. Kanal kimlikleri (CI) de servis sağlayıcı tarafından verilir.

Her ikisinde de bir sanal devre kurulur. Fark şudur: SVC'de ilk gönderilen paket izlenecek yola ve VCI'ya karar verir; PVC'de rotayı servis sağlayıcı belirler. Datagramda ise önceden belirlenmiş bir rota yoktur; hangi yol müsaitse ona göre hareket edilir. Bağlantı kopup yeniden kurulduğunda her iki teknikte de yeni bir sanal devre oluşturulur. Servis sağlayıcı aynı yolda ısrar edebilir; ama hangi yolun performansının daha iyi olduğunu ölçen işler yaptığı için bu da iyi bir yöntem olabilir.

## 12. Çerçeve Boyutunun İletim Süresine Etkisi

Hoca, veriyi karşıya gönderirken çerçeve (frame) boyutunun ne kadar önemli olduğunu bir zaman diyagramıyla gösterdi (ekrandan, 01:25:00). Diyagramda dikey eksen zamandır ve veri X > A > B > Y yolundan, yani iki ara düğüm üzerinden iletilir. Her çerçeve bir başlık (header, siyah kısım) ve bir veri (info, D) kısmından oluşur. Ekranda dört durum yan yana gösterilir:

- **1. durum:** Bütün veri tek büyük çerçevede (D1) gönderilir. Çerçeve X-A hattında tamamen iletildikten sonra A-B hattına, o bittikten sonra B-Y hattına geçer. Bir çerçevenin gönderimi bitmeden bir sonraki adıma geçilemez; toplam süre en uzun olandır.
- **2. durum:** Veri iki çerçeveye (D1, D2) bölünür. D1 A'dan B'ye iletilirken X, D2'yi A'ya göndermeye başlayabilir. İletimler örtüştüğü için toplam süre kısalır.
- **3. durum:** Veri dört çerçeveye (D1-D4) bölünür; toplam süre daha da kısalır.
- **4. durum:** Veri çok sayıda küçük çerçeveye bölünür; toplam süre bu kez yeniden uzar.

Hoca anlatımda büyük çerçeve boyutunu "10x" gibi, yarıya bölünmüşünü "5x" gibi düşünmeyi önerdi. Çerçeve küçüldükçe, karşı taraf bir çerçeveyi alıp işlerken (alma, işleme, hata kontrolü) gönderici yeni bir çerçeveyi yola çıkarabilir. Diyagramdaki dikey mesafeler görselleştirme amaçlıdır; varış süresi gönderim süresine eşit olmak zorunda değildir.

Peki çerçeveyi küçültmek her zaman iyi midir? Hayır. Çerçeve iki şeyden oluşur: başlık ve veri. Veri her bölmede küçülür ama başlık sabit kalır. Parça sayısı arttıkça toplam başlık yükü artar ve bir noktadan sonra toplam süre yeniden uzar.

> **Hocanın vurgusu:** Çerçeveleri küçük parçalara bölmek avantaj gibi görünse de başlık sabit kaldığı için bir en küçük uygun değer hesaplanmalı ve işlem ona göre yapılmalıdır.

> **Ek bilgi (derste anlatılmadı):** Bu davranış "store-and-forward" iletimden kaynaklanır: bir düğüm çerçeveyi tamamen almadan iletmeye başlamaz. Veri $k$ parçaya bölündüğünde ilk parça yol boyunca ilerlerken diğerleri arkadan boru hattı (pipelining) gibi gelir; ama her parçaya eklenen sabit başlık $k$ arttıkça toplam taşınan bit sayısını büyütür. Bu iki etkinin dengesi en uygun parça sayısını belirler.

## 13. Datagram ile Sanal Devrenin Karşılaştırılması

### 13.1 Artılar ve eksiler

Hoca bağlantısız ve bağlantı yönelimli servisleri slayttaki tabloyla karşılaştırdı (ekrandan, 01:30:00).

**Datagram (connectionless):**

- (+) Bağlantı kurma safhası yoktur. Devre anahtarlamada bir devrenin kurulmasını gerektiren bir bağlantı kurma safhası vardı; datagramda gerek yoktur, çünkü bir sonraki paket büyük olasılıkla aynı yoldan gitmeyecektir.
- (+) Az sayıda paket için hızlı iletim imkânı sağlar. Birkaç mektup gönderir gibi az sayıda paketin her biri farklı rotadan gönderilebilir.
- (+) Son derece basittir; özellikle sanal devrenin farklı tekniklerinin kurulmasına göre uygulaması kolaydır.
- (+) Hat üzerindeki değişikliklere ve tıkanıklıklara (congestion) daha çabuk tepki verir, esnektir. Bir hatta sıkışma, çakışma (collision) ya da tıkanıklık olursa sonraki paketler hemen yeni bir rotadan gönderilebilir.
- (-) Her paket üzerinde alıcı ve gönderici adresleri yer almalıdır; bu ek yer kaplar.
- (-) Her paket için ara düğümlerde ayrı ayrı yol belirlenmesi gecikmeye neden olur. Her düğümde "buraya kadar geldim, şimdi nereye gideyim?" diye düşünmek zaman alır.
- (-) Paket sırasının korunacağının garantisi yoktur.

Paket sayısı çoğaldığında datagram sorun çıkarabilir. Örneğin sliding window kullanılırken hangi paketin hangi sırada gideceği bilinmez; beklenen bir paketin onayı gelmediği için diğerleri gönderilemeyebilir ya da aynı rotada sürekli sorun çıkabilir.

Hoca burada yönlendiricilerle ilgili bir ayrıntı da ekledi: paketlerin üzerinde bir **geri sayım değeri** bulunur ve paket her yönlendiriciden geçtiğinde bu değer bir azaltılır. Gönderici bu değeri örneğin 30 yaparsa paket en fazla 30 yönlendiriciden geçebilir; değer 0 olduğunda paketi alan yönlendirici onu iletmeye uğraşmaz, çöpe atar.

> **Ek bilgi (derste anlatılmadı):** Bu alan IPv4'te TTL (Time To Live), IPv6'da Hop Limit olarak adlandırılır. Amacı, yönlendirme döngüsüne giren paketlerin ağda sonsuza kadar dolaşmasını önlemektir.

**Virtual Circuit (connection oriented):**

- (+) Yol, paketler yollanmadan önce tesis edilmiştir (SVC'de ilk paket hariç).
- (+) Her paket üzerinde alıcı ve gönderici adresleri yerine, daha önceden (ya da ilk paket geçişi sırasında) tesis edilen sanal devre adresi yer alır; paket yalnız yolun bilgisini taşır.
- (+) Sanal devre bir kere kurulduktan sonra ara düğümlerde rotalama yapılmaz; her düğümde "hangi düğüme atlayacağım?" diye düşünmeye gerek yoktur.
- (+) Fiziksel hatlar birden fazla sanal devre tarafından paylaşılır. Bir fiziksel hatta aynı anda birden çok kişi konuştuğunda devre anahtarlamada birbirlerini duyma gibi sorunlar çıkabiliyordu; aynı fiziksel devreyi kullanan sanal devreler ise zaman bölmeli çoğullama benzeri bir yapı sayesinde çakışmadan iletişim kurabilir.
- (+) İki istasyon uzun süreli veri alışverişi yaparken paket sırası korunur (sıra numarası ile), her düğümde rotalama kararı alınmaz, hata kontrolü ve tekrar iletim kolaydır; daha üstün başarım sağlar. Servis kalitesi (QoS) yüksektir.
- (-) Ağ üzerinde sonradan oluşacak değişikliklere ve tıkanıklıklara uyum gösteremez.
- (-) Ağdaki düğümlerden biri devre dışı kalırsa o düğümden geçen bütün sanal devreler etkilenir.

Sıranın önemi için hocanın örneği: torrent ile 3 GB'lık bir film indirirken hangi paketin önce geldiği önemli değildir. Aynı filmi bir yayın platformunda izlerken ise paketlerin sırası önemlidir, çünkü film aynı anda oynatılır.

Hata kontrolü sanal devrede daha elverişlidir: devre bellidir, sorun çıkarsa nerede çıktığı bilinir ve müdahale edilebilir. Datagramda ise paketin hangi yoldan gittiği ve sorunun nerede çıktığı belli değildir. Bunun sonucunda servis kalitesi artar.

Sanal devrenin dezavantajı şudur: kurulan sanal devre üzerinde bir çakışma ya da tıkanıklık olduğunda, biri bunu anlayıp bağlantıyı koparana kadar taraflar veri göndermeye devam eder; zaman aşımı süreleri beklenir, ancak ondan sonra bağlantı koparılıp yeni bir sanal devre kurulur. Rotadaki 5 düğümden biri çevrim dışı olursa "çevrim dışı olamazsın" denemez; sanal devrede yeni bir devre kurmak gerekir. Datagramda ise "çevrim dışıysan senden geçmem" denip başka yoldan gidilir.

### 13.2 Datagram, SVC ve PVC tablosu

Slayttaki karşılaştırma tablosu şöyledir (ekrandan, 01:35:00):

| Özellik | Datagram | SVC | PVC |
|---|---|---|---|
| Bağlantı kurulumu | Bağlantı kurulması gerekmez. | İlk paket iletimi sırasında bağlantı kurulmaktadır. | Bağlantı servis sağlayıcı tarafından kurulmuştur. |
| Rota belirleme | Her paket için düğümlerde rota belirlenir. | İlk paket geçişi sırasında düğümlerde bir kere rota belirlenir. | Servis sağlayıcı tarafından başlangıçta belirlenmiş rota izlenir; düğümlerin hiçbirinden rota belirlenmez. |
| Adres bilgisinin taşınması | Her pakette adres bilgisi taşınır. | Sadece ilk pakette adres bilgisi taşınır. İlk paketin geçişi sırasında iletim süresince geçerli olacak rota tespit edilir ve rota her düğümde VCI değeri ile belirlenir. Takip eden paketler VCI bilgisini kullanarak hedefe ulaşır. | Rota servis sağlayıcı tarafından iletim başlamadan tespit edilmiş ve VCI değeri ile belirlenmiştir. Kullanıcı servis sağlayıcıdan hizmet aldığı sürece VCI değeri değişmez; tüm paketler bu rota üzerinden alıcısına ulaştırılır. |
| Paket sırasının korunumu | Her paket farklı bir rota üzerinden, farklı zamanlarda alıcısına ulaştığı için paket sırası korunmaz. | Her paket, bağlantı kurulduğu sırada ilk paket geçerken belirlenen VCI kullanılarak alıcına sıralı olarak ulaşır. | Her paket servis sağlayıcının belirlediği VCI üzerinden aktarıldığı için sıraları korunarak alıcısına ulaşır. |
| Değişen durumlara uyum | Her paket o anda ilgili düğümlerin durumlarına bakılarak belirlenen rotaya göre yollandığı için ağdaki değişken durumlara hemen uyum sağlar. | Rota ilk paketin geçişiyle belirlendiği için, rota üzerindeki düğümlerde tıkanıklık ya da problem olsa bile bağlantı sonlandırılıp yeniden kurulana kadar yeni rota belirlenemez; uyum kabiliyeti kısıtlıdır. | Rota iletim başlamadan servis sağlayıcı tarafından belirlendiği için, servis sağlayıcı yeni rota belirlemedikçe uyum mümkün değildir. |

Hoca tabloyu anlatırken bazı noktaları açtı:

- Datagramda "her paket farklı rotadan gidebilir" demek, her paketin mutlaka farklı rotadan gideceği anlamına gelmez; hepsi aynı rotadan da gidebilir. Avantaj, gerektiğinde farklı rotalardan gidebilmeleridir.
- Datagramda sıkışıklık yoksa ve bütün paketler aynı rotadan gidiyorsa paketler sıralı da ulaşabilir; ama bunun garantisi yoktur.
- SVC'de paketlerde tam adres yerine, rota üzerindeki düğümlerin kısa adreslerini tutan VCI vardır. Bu, normal gönderici ve alıcı adreslerinden daha kısa bir başlık demektir; yer kaplama açısından performans daha iyidir.
- PVC'de düğümler "orası kalabalık, kaza var, oradan gitmeyeceğim" gibi kendi kararlarını veremez.
- PVC'de servis sağlayıcı hangi rotanın hangi başlangıç ve bitiş adresleri için daha etkili olduğunu bilir ve arama tablolarını (look-up table) zaman zaman güncellediği için büyük olasılıkla iyi bir rota önerir. Önermiyorsa, yeni rotanın servis sağlayıcı tarafından belirlenip iletilmesi için ek zaman gerekebilir.

## 14. Ağ Cihazları ve OSI Katmanları

Dersin son bölümünde hoca ağ cihazlarını OSI katmanlarıyla eşleştiren şemayı anlattı (ekrandan, 01:40:00). Şemada cihazlar iç içe kutular olarak, katmanlar sağda listelenir:

| Cihaz | Kapsadığı katmanlar |
|---|---|
| Repeater | 1 Physical |
| Bridge / Switch | 1 Physical, 2 Data Link |
| Router | 1-3 (Physical, Data Link, Network) |
| Gateway | 1-7 (Application, Presentation, Session ve Transport dahil bütün katmanlar) |

### 14.1 Repeater

Repeater (tekrarlayıcı), hocanın deyişiyle hub dediğimiz şeydir ve fiziksel katmanda çalışır. Gönderilen sinyal yol boyunca gücünü kaybeder (zayıflama, attenuation). Repeater aynı sinyali yeniden aynı güçte hatta verir. Örneğin tek seferde en fazla 100 metre gönderilebiliyor ama hedef 600 metre ilerideyse, aradaki repeater'lar ile veri daha uzağa taşınır. Repeater'ın bunun dışında bir amacı yoktur: gelen veri hatalı da olsa hatasız da olsa aynı şekilde tekrarlanır.

### 14.2 Bridge / Switch

Switch'e bridge de denir. Repeater gibi kullanılabilmekle birlikte veri bağı katmanında MAC ve LLC gibi protokollerin gerçekleştirilmesinde de görev alır. Üzerinden geçen paketleri seçmeli olarak ilgili yerlere yönlendirebilir ya da filtreleyebilir. Switch'in içinde kontrol yazılımları çalışır; bu yazılımlar sayesinde paketlerin nereye gideceği seçilir ve yönlendiricilere yardımcı olabilecek bilgiler gönderilebilir. Bu yüzden switch, repeater'a göre daha aktif bir elemandır.

### 14.3 Router

Router ile ağ katmanına geçilir. Router'ın temel işi, kendisine bağlı diğer router'ların adres ve mesafe tablolarını edinmek ve kendi yönlendirme arama tablosunu (lookup table) bunlarla oluşturmaktır. Bu tablo sayesinde hangi rotalardan etkili biçimde gidileceğini bilir ve bu bilgiyi bağlı olduğu diğer router'lar ve cihazlarla paylaşır. Rota hesaplar, gönderilen verilerin çakışmaması için ek işlemler yapar. Örneğin bir rotadan 5 paket sorunsuz giderken 6. paket ulaşmadıysa diğer router'ları "bu rotayı kullanmayalım" diye uyarır. Paketlerin ağ içindeki rotalarıyla ilgili her şey router'lar üzerinden yürür. Katman yükseldikçe cihazın içine daha çok yazılım girer.

> **Ders sonrası not:** Hoca router'ların en etkili rotayı belirlemek için "minimum spanning tree" kullandığını söyledi. Router'lar en kısa yolu büyük olasılıkla Dijkstra (bağlantı durumu, link-state) ya da Bellman-Ford (uzaklık vektörü, distance-vector) tabanlı algoritmalarla bulur; spanning tree yaklaşımı daha çok köprü/anahtarlarda döngüleri önlemek için (Spanning Tree Protocol) kullanılır.

### 14.4 Gateway

Gateway, çok farklı ağ mimarileri ve protokolleri arasında veri gönderilmesini sağlayan yapıdır. Hocanın örneğiyle: biri bir Macbook, biri Windows, biri Ubuntu kullanıyor ve herkes farklı tekniklerle veri alıp veriyor olabilir. Gateway gerektiğinde gelen mesajı alır, dönüştürür, başlığını değiştirir ve karşı tarafa uygun biçimde iletir. Bu yüzden router'dan da fazla yazılımsal işlem barındırır.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:34:39): Eski ev telefonlarında bazen konuşurken, hatta hiç aramadan ahizeyi kaldırınca başka konuşmaların sesleri duyulurdu. Bağlı olmadığımız hâlde bu neden olur?

**Cevap (derste verildi):** Muhtemel neden devre elemanlarının eskimesidir. Crossbar'daki anahtarlar fiziksel elemanlardır; zamanla yayları arızalanabilir, birbirine baskı yapabilir ve kapalı olmaması gereken bir noktada akım kaçırabilir. Ayrıca multistage yapılarda farklı bağlantıların yolları aynı crossbar'lardan geçebilir; time division ile paylaşılan bir yolda zaman dilimleri doğru yönetilmezse sesler birbirine karışabilir. Bilinçli olarak bir anahtarın kapatılması (dinleme) da aynı sonucu verir.

**Soru 2** (derste sözlü, 00:48:58): Cep telefonuyla ararken bazen ekranda bir Wi-Fi sembolü çıkıyor. Ses Wi-Fi üzerinden mi gönderiliyor?

**Cevap (derste bir öğrenci verdi):** Evet. Telefon sesi kablosuz ağ üzerinden aktarabilir; normal mobil sinyalin olmadığı yerlerde Wi-Fi üzerinden görüşme yapılabilir. Bu, yazılımsal anahtarlamanın (VoIP benzeri) bir örneğidir. Hoca, Wi-Fi koptuğunda görüşmenin hücresel ağa geçip geçmediği sorusunu açık bıraktı.

**Soru 3** (derste sözlü, 01:24:55): Çerçeveyi küçültünce iletim süresi kısalıyor. Öyleyse çerçeveyi sürekli küçültmek hep daha mı iyidir? Dört parçadan sonra daha da bölünce süre neden uzadı?

**Cevap (derste verildi):** Hayır. Her çerçeve başlık ve veriden oluşur. Veri bölündükçe küçülür ama her parçanın başlığı sabit kalır; parça sayısı arttıkça başlık yükü toplam süreyi yeniden uzatır. Bu yüzden en küçük uygun çerçeve boyutu hesaplanmalıdır.

**Soru 4** (derste sözlü, 01:26:49): Datagramda gönderilecek paket sayısı fazla olduğunda neden sorun çıkar?

**Cevap (derste verildi):** Paketler farklı yollardan gidebildiği için hangi paketin hangi sırada ulaşacağının garantisi yoktur. Örneğin sliding window kullanılırken beklenen bir paketin onayı gelmediği için diğer paketler gönderilemeyebilir; aynı rotada sürekli sorun da çıkabilir. Az sayıda paket için ise datagram hızlı ve basittir.

## Dersin Toparlaması

Bu derste geniş alan ağlarında uçların birbirine nasıl bağlandığı, yani anahtarlama ele alındı. Devre anahtarlamada iki uç arasında ayrılmış bir fiziksel devre kurulur; kurulum, iletim ve sonlandırma aşamaları vardır, ücret süreye göredir, kuyruk yoktur ama hız en zayıf halka kadardır. Space division (crossbar, multistage) bağlanan her cihaza hız garantisi verir ama kapasite dolunca yeni istek almaz; time division (MUX ve TSI) her isteği kabul eder ama kuyruk ve gecikme getirir. İkisi hibrit yapılarda birleştirilebilir; VoIP gibi yazılımsal anahtarlama da günümüzde yaygındır.

Patlamalı trafik için paket anahtarlama daha uygundur. Datagram bağlantı kurmadan, her paketi o an en müsait yoldan gönderir; esnektir ama her pakette adres taşır, her düğümde rota kararı verir ve sıra garantisi yoktur. Sanal devrelerde (SVC ve PVC) rota önceden belirlenir, paketler kısa kanal kimlikleriyle sıralı ilerler ve servis kalitesi yüksektir; ama ağdaki değişikliklere uyum zayıftır. Çerçeve boyutunun seçimi iletim süresini etkiler ve sabit başlık yüzünden bir en uygun boyut vardır. Son olarak repeater, bridge/switch, router ve gateway cihazlarının OSI katmanlarındaki yeri ve işlevleri görüldü. Router'ların yönlendirme algoritmaları ve üst katmanlar ağ dersinde ayrıntılı işlenecektir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
