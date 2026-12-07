# Ders 1 Genişletilmiş Notu: Süreçler Arası İletişim ve İş Parçacıkları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Süreçler Arası İletişimin İki Modeli
- 2. İşbirlikçi Süreçler ve Üretici-Tüketici Problemi
- 3. Sınırlı Tampon Kodu ve Atomiklik Sorunu
- 4. Mesaj Geçirme ve Bağlantı Tasarımı
- 5. Doğrudan ve Dolaylı İletişim
- 6. Senkronizasyon ve Tamponlama
- 7. IPC Sistem Örnekleri: POSIX Paylaşımlı Bellek, Mach, Windows
- 8. Soketler ve Borular
- 9. İş Parçacıklarına Giriş ve Faydaları
- 10. Çok Çekirdekli Programlama ve Amdahl Yasası
- 11. Çoklama Modelleri
- 12. İş Parçacığı Kütüphaneleri: Pthreads, Windows, Java
- 13. Örtük İş Parçacığı Kullanımı
- 14. İş Parçacığı Sorunları
- Örnek Sorular
- Dersin Toparlaması

## 1. Süreçler Arası İletişimin İki Modeli

Ders çevrim içi yapıldı; kayıtta yalnız paylaşılan slaytlar görünüyor. Asıl anlatım yaklaşık 00:08:07'de başladı. Hoca bir önceki dersin kaldığı yerden, süreçler arası iletişimle (IPC, interprocess communication) devam etti. IPC ilerleyen bölümlerde uygulama ayrıntılarıyla yeniden ele alınacak; bu derste süreç bölümünün parçası olarak ana fikirler konuşuldu.

Süreçler ve iş parçacıkları arasında iletişim için iki temel model vardır: paylaşımlı bellek (shared memory) ve mesaj geçirme (message passing). Slayttaki şekilde (ekrandan, 00:05:00):

- **(a) Mesaj geçirme:** A ve B süreçleri çekirdekteki bir ileti kuyruğuna ($m_0, m_1, m_2, m_3, \dots, m_n$) yazar ve oradan okur.
- **(b) Paylaşımlı bellek:** A ve B süreçlerinin adres alanları arasında ortak bir "shared memory" bölgesi vardır; iki süreç de bu bölgeye doğrudan erişir.

Normal şartlarda işletim sistemi belleği, her süreç belleği yalnız kendisine aitmiş gibi kullanabilecek ve süreçler birbirinden yalıtılmış olacak biçimde yönetir. Paylaşımlı bellek bu kuralın istisnasıdır: bir bellek bölgesi iki süreç tarafından kullanılabilir hâle getirilir.

Mesaj geçirmenin gerçeklenmesi sisteme göre değişir. Yöntemin kalıcılık düzeyine (persistency) ve nasıl gerçeklendiğine bağlı olarak ileti çekirdek ya da dosya sistemi üzerinden geçebilir. Hız ve koruma açısından bu işin çekirdek üzerinden yapılması daha mantıklıdır.

## 2. İşbirlikçi Süreçler ve Üretici-Tüketici Problemi

IPC'ye ihtiyaç duyulmasının nedeni, sistemdeki birden çok süreci haberleştirerek işin verimini artırmaktır. Bir iş çoğu zaman ya iş (görev) üzerinden ya da veri üzerinden bölünerek birden çok süreçle yapılır.

- **Veri üzerinden bölme:** Hocanın örneği, bir parçacık çarpıştırma deneyinden gelen çok büyük veridir. Gözlenen çok sayıda parçacık ve izleri vardır; hangi parçacığın hangisiyle çarpıştığını bulmak için veri bölünebilir.
- **İş üzerinden bölme (boru hattı):** Canlı bir videoya gerçekte olmayan bir karakter eklemek gibi sürekli çalışan bir görüntü işleme düşünülsün. Bir süreç kameradan görüntüyü alır ve bir tampona koyar. Başka bir süreç tampondan alır, ön işlemden geçirir, başka bir tampona koyar. Sonraki süreç oradan alır, işler, ekranda gösterir ya da başka bir yere verir.

Bu ikinci yapıda aşamalar arasında bir üretici-tüketici (producer-consumer) ilişkisi vardır: biri bir şey üretmelidir ki diğeri onu tüketebilsin. Slayttaki tanım: işbirlikçi süreçler için bir paradigma; üretici süreç, tüketici sürecin tükettiği bilgiyi üretir (ekrandan, 00:15:00).

Aradaki tamponların yönetimi bir problemdir ve iki yönü vardır: tamponun boyutu ve tampondaki verinin tutarlılığı (consistency, veri bütünlüğü). Tampon boyutu performansla doğrudan ilgilidir. Örneğin kameradan saniyede 25 kare yakalanırken onu işleyen süreç saniyede 15 kare işleyebiliyorsa tamponda bir yerde sorun çıkacağı açıktır.

Bir tamponun boyutu teknik olarak üç türlü olabilir:

- **Sıfır:** Üretilen öğe hemen gönderilir, karşı taraf hemen alıp işler.
- **Sınırlı (bounded-buffer):** Sabit bir tampon boyutu vardır.
- **Sınırsız (unbounded-buffer):** Tampon boyutuna pratik bir sınır yoktur. Bu kuramsal bir yapıdır, pratikte yapılamaz; çünkü tampon sonuçta bir bellek alanıdır ve bütün kaynakların bir sınırı vardır.

Bu yüzden çoğu zaman sınırlı tampon kullanılır ve bu tampon genellikle daireseldir (circular): 0, 1, 2, 3, 4, 5. gözlere yazılır; 6. göz olmadığı için yeniden 0. göze dönülür. Bu durumda verinin kaybolması ya da üzerine yazılması gibi riskler vardır. Bu yüzden üreten ve tüketen süreçler arasında bunu engelleyen ya da hesabını tutan bir düzen gerekir.

## 3. Sınırlı Tampon Kodu ve Atomiklik Sorunu

### 3.1 Veri yapısı

Tamponun her gözü `item` adlı bir yapıdır. İki indis vardır:

- `in`: üreticinin ürettiği öğeyi koyacağı göz.
- `out`: tüketicinin okuyacağı göz.

Tek indis yetmez. Çünkü üretici birinci, ikinci ve üçüncü gözü doldurmuş, tüketici ise bunların hiçbirini henüz almamış olabilir; iki tarafın konumu ayrı ayrı izlenmelidir.

### 3.2 Üretici

Hoca üretici kodunu şöyle anlattı: sonsuz bir iş olduğu için dışta `while (true)` vardır. İçeride `((in + 1) % BUFFER_SIZE) == out` olduğu sürece beklenir; bu, tamponun dolduğu ve tüketicinin henüz yer açmadığı anlamına gelir. Döngüden çıkılınca öğe tampona konur ve indis bir artırılır; dairesel tampon olduğu için artış `BUFFER_SIZE`'a göre mod alınarak yapılır.

```c
item next_produced;
while (true) {
    /* produce an item in next_produced */
    while (((in + 1) % BUFFER_SIZE) == out)
        ; /* do nothing */
    buffer[in] = next_produced;
    in = (in + 1) % BUFFER_SIZE;
}
```

<!-- BELİRSİZ: üretici slaytı karelerde yok; kod hocanın sözlü anlatımından (00:17:19 - 00:18:02, 00:21:10) kuruldu, slayttaki yorum satırları farklı olabilir. -->

> **Ek bilgi (derste anlatılmadı):** Bu düzende `in == out` "boş" anlamına geldiği için "dolu" durumu bir göz boş bırakılarak ayırt edilir. Bu yüzden tampon aynı anda en fazla `BUFFER_SIZE - 1` öğe tutar.

### 3.3 Tüketici

Tüketici kodu (ekrandan, 00:20:00):

```c
item next_consumed;
while (true) {
    while (in == out)
        ; /* do nothing */
    next_consumed = buffer[out];
    out = (out + 1) % BUFFER_SIZE;

    /* consume the item in next consumed */
}
```

`in` ve `out` eşitse tampon boştur ve tüketici bir fark oluşana kadar bekler. Fark oluştuğu anda tamponda öğe var demektir; öğe alınır, işlenir ve bittiğini göstermek için indis bir artırılır.

### 3.4 Asıl sorun: işlemler atomik değil

Hoca öğrencilere bu kodda gördükleri en büyük problemin ne olduğunu sordu (bkz. Örnek Sorular). Dümdüz bakınca sorun yokmuş gibi görünür, ama aslında çok sorun vardır: paylaşılan hassas veriler vardır ve işlemlerin hiçbiri atomik değildir.

- **Üretici, tampona yazıp indisi artırmadan kesilirse:** Üretici içteki döngüde beklemiş, tüketici bir öğe alınca yer açılmış, üretici `buffer[in] = next_produced;` satırını işlemiştir. Bu sırada zamanlayıcı süreci durdurur (süreçler sürekli durdurulup başlatılır). İndis artmadığı için tüketici açısından hiçbir şey olmamış gibidir; boşuna beklemeye devam eder ve boşuna bağlam değişimi yapılmış olur.
- **Sıra tersine çevrilirse (önce indis, sonra yazma):** Arada kesilme olursa tampona konmamış bir veri varmış gibi görünür. Tüketici tamponda kalmış eski bir çöpü alır ve onunla çalışır.
- **Tüketici, öğeyi alıp indisi artırmadan kesilirse:** Tampon boşalmış olduğu hâlde dolu görünür. Üretici bir şey üretebilecekken üretemez; performans kaybı olur.
- **Tüketici önce indisi artırıp sonra okursa:** Arada kesilirse öğe alınmış gibi görünür, üretici o göze yazar ve okunacak bilgi kaybolur.

Bunların hepsi senkronizasyon problemidir. Hoca bunların çözüm mekanizmalarının iki bölüm sonra konuşulacağını söyledi: önce iş parçacıkları, sonra senkronizasyon.

> **Hocanın vurgusu:** Paylaşımlı bir alan varsa denetim tamamen kullanıcıya ait süreçlerdedir; bu süreçler işten sorumludur. İşletim sistemi bu sorumluluğun düzgün yerine getirilebilmesi için gerekli araçları sağlamakla yükümlüdür: paylaşımlı bellek yapısı, boru, FIFO gibi IPC araçları ve senkronizasyon için mutex, semafor ve benzeri mekanizmalar.

## 4. Mesaj Geçirme ve Bağlantı Tasarımı

Mesaj geçirme, süreçlerin iletişim kurması ve eylemlerini senkronize etmesi için bir mekanizmadır; süreçler paylaşılan değişkenlere başvurmadan haberleşir. IPC olanağı iki işlem sunar: `send(message)` ve `receive(message)`. İleti boyutu sabit ya da değişken olabilir (ekrandan, 00:25:00).

Hoca bu soyut görünüme takılmamak gerektiğini söyledi: gerçekte işlemler bu kadar basit değildir, işin doğası gereği yanlarına başka parametreler gelir. Gönderirken en azından kime gönderildiği bilinmelidir. Alırken nereden geldiği bilgisi gerekebilir ya da nereden alınacağı belirtilebilir. İleti kutusu (mailbox, postbox) mantığıyla çalışılıyorsa hangi kutudan okunacağı söylenir. İki süreç kendi aralarında tek bir kutu kullanabilir ya da her sürecin herkesin yazabildiği ayrı bir kutusu olabilir; parametreler buna göre değişir. İleti boyutu sabit değilse boyut da parametre olarak verilmelidir.

P ve Q süreçleri haberleşmek isterse aralarında bir iletişim bağlantısı (communication link) kurmaları ve send/receive ile ileti alışverişi yapmaları gerekir. Bu mekanizmayı tasarlayan işletim sistemi geliştiricisinin karar vermesi gereken konular şunlardır (ekrandan, 00:30:00):

- Bağlantılar nasıl kurulur?
- Bir bağlantı ikiden çok süreçle ilişkilendirilebilir mi?
- Haberleşen her süreç çifti arasında kaç bağlantı olabilir?
- Bağlantının kapasitesi nedir?
- Bağlantının taşıyabileceği ileti boyutu sabit mi değişken mi?
- Bağlantı tek yönlü mü çift yönlü mü? Yani P'den Q'ya ve Q'dan P'ye ayrı bağlantı mı gerekir; tam çift yönlü (full duplex), yarı çift yönlü (half duplex) ya da tek yönlü (simplex) mi çalışır?

Hoca son sorudan başladı. Laboratuvarda uygulamaları yapılan POSIX IPC yöntemlerinden boru (pipe) tek yönlü bir yapıdır. Adı işlevini açıkça anlatır: borunun bir ucundan dökülen su öbür ucundan çıkar; iki uçtan birden dökülürse ortalık karışır. Borunun iki ucu ve iki tanımlayıcısı (descriptor) vardır: yazma ve okuma tanımlayıcısı. Bir süreç yazınca diğeri öbür uçtan okur. İki süreç arasında iki yönlü konuşma için birden fazla boru gerekir: iki boru iki süreçte de oluşturulur, her süreçte bir borunun yazma ucu, diğerinin okuma ucu kapatılır ve böylece düzgünce haberleşilir.

Bir boru üç süreçle ilişkilendirilebilir mi sorusu da konuşuldu (bkz. Örnek Sorular).

Hoca bir yanlış anlamayı da düzeltti. Mesaj geçirmede kastedilen, iki sürecin eriştiği tek bir ortak bellek yerine işin mesajlaşma mantığıyla yapılmasıdır. Fiziksel ortam olarak gerçekten paylaşımlı bir bellek üzerinden de mesaj geçirilebilir; donanım veri yolu (bus) ya da ağ üzerinden de yapılabilir. TCP/IP'de yapılan soket haberleşmesi tam bir mesaj geçirmedir. Fiziksel katmanın yanında işin mantıksal olarak nasıl çalışacağına da bakmak gerekir: örneğin çekirdekte bir ileti kutusu oluşturulur, P süreci Q'ya göndereceğini bu kutuya koyar, Q da gidip oradan alır.

Mantıksal tarafta karar verilecek konular:

- Doğrudan mı dolaylı mı?
- Senkron mu asenkron mu? Gönderen iletiyi gönderip hayatına devam eder, alıcı istediğinde alır; ya da gönderen, karşı taraf el sıkışıp iletiyi alana kadar bekler.
- Tamponlama nasıl olacak? Tamponlama ile senkron/asenkron olma birbirine bağlıdır: hiç tampon kullanılmayacaksa (sıfır tampon) senkron olmak zorunludur. Mekanizmayı tasarlayan, kullanıcıyı uğraştırmamak için tamponun otomatik çalıştığı bir yapı da kurabilir.

## 5. Doğrudan ve Dolaylı İletişim

### 5.1 Doğrudan iletişim

Doğrudan iletişimde gönderen karşı tarafı açıkça adresler. Adreslendiği anda kendiliğinden bir bağlantıdan söz edilir. Bağlantının özellikleri kullanılan mekanizmaya ve gerçeklemeye göre değişir; tek yönlü (unidirectional) ya da çift yönlü (bidirectional) olabilir.

### 5.2 Dolaylı iletişim

Slayttaki özellikler (ekrandan, 00:35:00):

- İletiler ileti kutularına (port da denir) yönlendirilir ve oradan alınır.
  - Her ileti kutusunun tekil bir kimliği vardır.
  - Süreçler ancak bir ileti kutusunu paylaşıyorlarsa haberleşebilir.
- Bağlantının özellikleri:
  - Bağlantı yalnız süreçler ortak bir ileti kutusunu paylaşıyorsa kurulur.
  - Bir bağlantı birçok süreçle ilişkilendirilebilir.
  - Her süreç çifti birden çok iletişim bağlantısını paylaşabilir.
  - Bağlantı tek yönlü ya da çift yönlü olabilir.

İleti kutusu haberleşme için açıkça yaratılmalıdır. Bu yaklaşımın güzelliği şudur: doğrudan iletişim A'dan B'ye, B'den A'ya gibi iki taraflıdır; dolaylı iletişim ise doğası gereği ikiden çok süreç arasında haberleşmeyi sağlayabilir. Bir posta kutusu A, B, C, D, E arasında paylaşılırsa A'nın gönderdiği iletiyi diğerlerinin her biri ya da içlerinden biri alabilir.

### 5.3 Paylaşılan ileti kutusunda alıcı kim?

Hoca, çok örneklendiği için önemli bir noktaya değindi. Üç süreç bir ileti kutusunu paylaşıyor ve biri ileti gönderiyor: iletiyi kimin alacağı soru işaretidir. Kullanıcı için cevap, mekanizma nasıl gerçeklendiyse odur; ama işletim sistemi tarafından bakılınca tasarımcının seçenekleri ve bunların uygulama geliştiricisine ve işletim sistemi geliştiricisine getirdiği kolaylık ya da zorluk tartışılmalıdır.

- **Bir ileti kutusunu en fazla iki süreç paylaşsın.** "Baş ağrıyorsa başı kes" misali. P1 hem P2'ye hem P3'e göndermek isterse iki ileti kutusu oluşturur: P1-P2 ve P1-P3 arasında. İşletim sistemi tarafında hayatı en kolaylaştıran seçenek budur.
- **İleti bırakılır, P2 ya da P3'ten biri alır.** İleti o kutudan alındığı anda iş biter.
- **Alıcıyı sistem seçer ve gönderene bildirir.** O anki duruma göre alıcıyı işletim sistemi belirler ve iletinin kime gittiğini gönderene söyler. Bu herkesin işini zorlaştırır: gönderen, kimin aldığı önemliyse ayrıca bir bildirim beklemek zorundadır; sistem her seferinde bir ölçüte göre alıcı seçmeli ve iletiyi verdikten sonra geri bilgi vermelidir.

Farklı sistemlerde bu yaklaşımların çeşitli sürümleri görülür.

## 6. Senkronizasyon ve Tamponlama

### 6.1 Bloklayan ve bloklamayan işlemler

Slayttaki tanımlar (ekrandan, 00:40:00):

- Mesaj geçirme bloklayan (blocking) ya da bloklamayan (non-blocking) olabilir.
- **Bloklayan = senkron.**
  - Bloklayan gönderme: gönderen, ileti alınana kadar bloklanır.
  - Bloklayan alma: alıcı, ileti gelene kadar bloklanır.
- **Bloklamayan = asenkron.**
  - Bloklamayan gönderme: gönderen iletiyi gönderir ve devam eder.
  - Bloklamayan alma: alıcı ya geçerli bir ileti ya da boş (null) ileti alır.
- Farklı birleşimler mümkündür. Gönderme ve alma ikisi de bloklayansa buna randevu (rendezvous) denir.

Hoca bunu TCP/IP soket programlamasıyla örnekledi. TCP ya da UDP fark etmez: ileti gönderilirken `send` ya da `sendto` sistem çağrısı yapılır; tamponun yeri, ne gönderileceği ve soket üzerinden nereye gönderileceği söylenir. Çağrı bitince süreç ne yapıyorsa onu yapmaya devam eder. Bu doğası gereği bloklamayan bir göndermedir: ileti aslında TCP/IP yığınına devredilir, bölme ve gönderme gibi işleri o yapar, karşı taraftaki yığın alır ve üst katmana verir.

Öbür tarafta birinin `receive` yapıyor olması gerekir ve alma işleminin doğası bloklayandır: gönderilen bir şey yoksa alıcı bekler. Hoca önce bunun işi senkron hâle getirdiğini söyledi, sonra düzeltti: tam senkron olması için karşı taraftaki göndermenin de bloklayan olması gerekir; iki taraf da bloklarsa iş senkron olur.

Almanın bloklayan yapısı değiştirilebilir:

- İleti kuyruğunda (message queue) zaman aşımlı alma (timed receive) yapılabilir. Hoca önce "FIFO" dedi, sonra ileti kuyruğu diye düzeltti.
- Soket programlamada da zaman aşımlı alma yapılabilir ya da `ioctl` ile bloklama devre dışı bırakılabilir.
- Bloklamayan almada ileti yoksa süreç hayatına devam eder; çağrı bir boş işaretçi ya da negatif bir değer gibi bir bilgi döndürür. Varsa normal ileti okunur.

İş senkron (bloklayan) olursa üretici-tüketici problemi çok basit, ilkel bir hâle gelir; ama bu kez performans sorunları görülür.

### 6.2 Tamponlama

Bağlantıya bağlı bir ileti kuyruğu vardır ve üç yoldan biriyle gerçeklenir (ekrandan, 00:45:00):

1. **Sıfır kapasite:** Bağlantıda hiç ileti kuyruklanmaz. Gönderen alıcıyı beklemelidir (randevu).
2. **Sınırlı kapasite:** $n$ iletilik sonlu bir uzunluk. Bağlantı doluysa gönderen beklemelidir.
3. **Sınırsız kapasite:** Sonsuz uzunluk. Gönderen hiç beklemez.

Hoca ayrıntıları şöyle açıkladı:

- Sınırlı kapasite gönderenin bloklanıp bloklanmayacağını belirler, ama tek belirleyici değildir. Kuyruk doluyken `send` çağrılırsa mekanizma bloklamayan kipte gönderene "tampon dolu" hatası döndürebilir, bloklayan kipte ise gönderen tampon boşalıp iletisi konana kadar bekletilir.
- Sınırsız kapasitede göndereni bloklamak "biraz çılgınca" olsa da mümkündür, örneğin randevu usulü "karşı taraf alana kadar bekleyeceğim" denebilir. Ama mantıklı değildir, çünkü yer vardır ve beklemek için neden yoktur. Burada bekleyecekse alıcı bekler: birinin tampona ileti koymasını bekler. Bu da bloklamayan yapılabilir: okumaya bakılır, ileti yoksa süreç devam eder, sonra tekrar bakar.
- Her iki tarafın da beklemesi gereken asıl durum sıfır kapasitedir: ara bir tampon bellek olmadığı için gönderen alıcının gelmesini, alıcı da gönderenin gelmesini bekler.

## 7. IPC Sistem Örnekleri: POSIX Paylaşımlı Bellek, Mach, Windows

Hoca IPC örneklerinin uygulamada (laboratuvarda) ayrıntılı işleneceğini, burada hızlıca geçeceğini söyledi.

**POSIX paylaşımlı bellek.** İşletim sistemi bunun için ilkeller sunmalıdır:

- `shm_open` ile paylaşımlı bellek nesnesi oluşturulur.
- `ftruncate` ile nesnenin boyutu belirlenir.
- Nesne bir işaretçiye eşlenir (`mmap`) ve işaretçi üzerinden çalışılır.
- Alana `sprintf` gibi çağrılarla ya da tanımlayıcılar üzerinden `write`/`read` ile yazılır.

Tamponun yönetimi kodda tamamen programcıdadır: `sprintf`'ten sonra işaretçinin ilerletilmesi, bir daha yazıldıktan sonra tekrar ilerletilmesi gibi. Tüketici tarafında da paylaşımlı bellek açılır ve eşlenir. Oluşturulan nesne bir dosya ya da soket açmak gibi düşünülmelidir: açılan her şey bir şekilde kapatılmalıdır, bunun için `shm_unlink` vardır. Nesnenin ne zaman kapanacağı kalıcılık düzeyine ve yapısına bağlıdır. Paylaşımlı belleğe referans veren süreçler ayaktaysa ya da referanslarını kaldırmadan çıkmışlarsa nesne yaşamaya devam eder; bu ilişkiyi koparmak gerekir. İleti kuyruğunda da `mq_open`, `mq_close` gibi çağrılar vardır; her mekanizmanın ayrıntısı IPC bölümünde konuşulacak.

**Mach.** İletişim ileti tabanlıdır; sistem çağrıları bile ileti tabanlıdır. Toplam üç ilkel vardır (`msg_send`, `msg_receive`, `msg_rpc`), bir de port ayırmak için `port_allocate`.

**Windows.** Yerel yordam çağrısı (LPC, local procedure call) benzer bir yapı sunar.

## 8. Soketler ve Borular

### 8.1 Soketler

Soketlerin ayrıntısı daha çok ileri ağ programlamasının konusudur, ama burada da bir bağlantı, bir soket üzerinden kurulur. Slayttaki tanımlar (ekrandan, 00:50:00):

- Soket, iletişim için bir uç noktadır (endpoint).
- IP adresi ile portun birleşimidir. Port, bir makinedeki ağ hizmetlerini ayırt etmek için ileti paketinin başına eklenen bir sayıdır.
- `161.25.19.8:1625` soketi, `161.25.19.8` makinesindeki 1625 numaralı portu gösterir.
- İletişim bir soket çifti arasında gerçekleşir.
- 1024'ün altındaki bütün portlar iyi bilinen (well known) portlardır ve standart hizmetler için kullanılır.
- Özel IP adresi `127.0.0.1` (loopback), sürecin çalıştığı sistemi gösterir.

Hoca, IP adresinin ağ katmanında bir makineyi (host) adreslediğini, oysa haberleşmenin iki ayrı makinedeki iki ayrı süreç arasında olduğunu vurguladı. Bu yüzden uygulama düzeyinde bir adreslemeye ihtiyaç vardır ve bunun için taşıma katmanındaki adres bilgisi, yani port kullanılır. Slayttaki şekilde bir web sunucusu 80 numaralı portta içeriğini sunar; öbür tarafta `146.86.5.20` adresli bir makinedeki süreç vardır. Her iki taraf da kendi soketinde karşı tarafın adresini ve portunu tutar. <!-- BELİRSİZ: soket şekli (slayt 3.55) karelerde yok; şekildeki tam adres ve port eşleşmesi altyazıdan net çıkmıyor. -->

Java gerçeklemesine ve uzak yordam çağrısına (RPC) girilmedi.

### 8.2 Sıradan borular

Boru bilinen ilk IPC örneklerinden biridir; uygulamada boru, FIFO, ileti kuyruğu, sinyal ve paylaşımlı bellek işlenecek. Slayttaki bilgiler (ekrandan, 00:55:00):

- Sıradan borular standart üretici-tüketici biçiminde iletişim sağlar.
- Üretici bir uca (yazma ucu, write-end) yazar.
- Tüketici öbür uçtan (okuma ucu, read-end) okur.
- Bu yüzden sıradan borular tek yönlüdür.
- Haberleşen süreçler arasında ebeveyn-çocuk ilişkisi gerekir.
- Şekilde ebeveyn ve çocuğun her birinde `fd[0]` (okuma) ve `fd[1]` (yazma) tanımlayıcıları aynı boruya bağlıdır.
- Windows bunlara anonim borular (anonymous pipes) der.

İlkel yapısına rağmen boru bugün de çok kullanılır, özellikle komut satırında (kabuk, terminal). Hocanın örneği: `ls -la` ile gizli dosyalar dahil her şey listelenir, ardından bir boru işaretiyle `grep` komutuna verilir ve belirli bir kullanıcı adını içeren satırlar bulunur, ardından bir boru daha ile `wc` komutuna verilerek satır sayısı bulunur. Tek bir komut yazılsaydı kabuk komutu ayrıştırır, bir süreç `fork` eder ve ona `exec` ile komutu yüklerdi. Boru hattında da benzer şeyi yapar: üç süreci de oluşturur ve aralarındaki girdi ve çıktıları borularla bağlar. `ls` borunun yazma ucuna yazar, `grep` okuma ucundan okur. Bu, her sürecin zaten açık olan girdi/çıktı tanımlayıcıları değiştirilerek yapılır.

### 8.3 Adlandırılmış borular (FIFO)

Sıradan borular yalnız ebeveyn-çocuk ilişkisi olan süreçler arasında kullanılabilir. Bunu değiştirmek için bir referansa, bir ada ihtiyaç vardır. Adlandırılmış boru (named pipe) bilinen jargonda FIFO diye geçer. Birinci, ikinci, üçüncü ileti konduğunda önce birinci, sonra ikinci, sonra üçüncü okunur; yani ilk giren ilk çıkar.

Bu bölümün ardından 00:56:05 - 01:09:20 arasında ara verildi.

## 9. İş Parçacıklarına Giriş ve Faydaları

Aradan sonra hoca, sohbetten gelen bir soruyu cevapladı (bkz. Örnek Sorular), ardından Bölüm 4'e, iş parçacıklarına (threads) geçti (ekrandan, 01:10:00).

İş parçacığı kavramsal olarak hafif (lightweight) bir yapıdır. Her süreçte zaten akan bir mantık, yani bir iş parçacığı vardır (tek iş parçacıklı süreç). Süreçten birden çok kopya oluşturmak yerine yalnız içindeki iş parçacığı çoğaltılır. Böylece kod, veri, dosyalar yeniden oluşturulmaz; her iş parçacığına yalnız ayrı bir yığın (stack) ve yazmaçlar verilir.

> **Hocanın vurgusu:** Bu mantıksal bir yapıdır. İşletilebilmesi için çok iş parçacıklı yapının işletim sisteminde bir karşılığı olmalı ve gerçekleme ona göre yapılmalıdır. Çekirdek düzeyinde iş parçacıkları oluşturulur ve bunların uygulama içindeki kullanıcı iş parçacıklarıyla nasıl eşlendiğine bakılır.

**Motivasyon.** Amaç bir işi daha verimli, daha hızlı ve daha kolay yapmaktır. Bir grup sürecin yapacağı işi birden çok süreç yaratıp aralarında bağlam değişimi yaparak ağır bir yükle değil, daha hafif bir yapıyla halletmek istenir.

En basit örnek bir sunucudur: web, FTP, işlem (transaction) sunucusu ya da başka bir sunucu. İstek gelince ya önceden yaratılmış bir süreç havuzundan birine atanır ya da istek için yeni bir süreç yaratılır. Ama "ne kadar çok istemci, o kadar çok süreç, o kadar çok problem"; performans sorunu yaşanır. Çok iş parçacıklı sunucu mimarisinde (ekrandan, 01:15:00):

1. İstemci sunucuya istek gönderir (request).
2. Sunucu isteğe hizmet edecek yeni bir iş parçacığı yaratır (create new thread to service the request).
3. Sunucu ek istemci isteklerini dinlemeye geri döner (resume listening for additional client requests).

Normalde çoklu süreç ile çoklu iş parçacığı birlikte kullanılır. Nedeni, iş parçacığının nasıl davranacağının bilinmemesidir: örneğin 100 kullanıcı iş parçacığı varken işletim sistemindeki gerçekleme çoktan-bire ise ve iş parçacıklarından biri bloklanırsa alttaki tek iş parçacığı da bloklanır. Birden çok süreç ve her süreçte birden çok iş parçacığı hem yalıtım sağlar hem daha ölçeklenebilir bir yapı olur.

**Faydalar.**

- **Yanıt verebilirlik (responsiveness)** artar.
- **Kaynak paylaşımı** kolaydır. Bu kolaylığın sınırı iyi çizilmelidir: aynı süreçteki iş parçacıkları birçok veriyi zaten ortak kullanır, bu yüzden çoğu zaman açık bir IPC yöntemi kurmaya gerek yoktur; ama yine de uğraşılması gereken senkronizasyon vardır.
- **Ekonomi:** Daha az kaynak kullanılır; iş parçacıkları daha hızlı yaratılır ve aralarında geçişte tam bir bağlam değişimi yapılmaz.
- **Ölçeklenebilirlik:** Daha az kaynak kullanan bir yapı aynı kaynakla daha çok ölçeklenir. Ama ölçeklenebilirlik yalnız bellekle ilgili değildir: daha çok işlemcinin olduğu yerde çoklu süreç daha avantajlıdır; bu yüzden çoklu süreç ve çoklu iş parçacığı birlikte tercih edilir.

## 10. Çok Çekirdekli Programlama ve Amdahl Yasası

### 10.1 Zorluklar, paralellik ve eşzamanlılık

Çok çekirdekli ya da çok işlemcili sistemler bir yandan çok güzel, bir yandan çok problemlidir. Slayttaki zorluklar (ekrandan, 01:20:00):

- İşleri bölme (dividing activities)
- Denge (balance)
- Veri bölme (data splitting)
- Veri bağımlılığı (data dependency)
- Test ve hata ayıklama (testing and debugging)

Olası bütün problemleri öngörmek ve çözmek zordur; aynı durumu yeniden üretmek her zaman kolay değildir.

- **Paralellik (parallelism):** Bir sistemin aynı anda birden çok işi yapabilmesidir.
- **Eşzamanlılık (concurrency):** Birden çok işin ilerlemesini destekler. Hoca bunu paralelliğin "-mış gibisi" diye anlattı: özellikle tek işlemcili ya da tek çekirdekli yapılarda zamanlayıcı zaman paylaşımı yaparak işlerin hepsinin azar azar ilerlemesini sağlar. Sistem açısından biri çalışıp diğerleri yatıyor değildir; ara ara hepsi çalışır ve ilerler.

Paralellik iki yoldan yaratılır: iş (görev) tabanlı ve veri tabanlı. Sıkıntılı olan kısım veri bölme ve işleri bölmedir; bazı işler doğası gereği bölünemeyebilir. Veriyi ya da işi nereden ve nasıl böldüğünüz performans kazancı ya da kaybı olarak geri döner. Bölmek de yetmez, parçalar dengeli olmalıdır: ikiye bölünen işin bir parçası ayda yılda bir çalışıp diğeri sürekli çalışıyorsa bu paralelleştirme olmaz.

Tek çekirdekte birden çok iş parçacığı ya da süreç arasında en fazla eşzamanlılık olur: zaman içinde dönüşümlü çalışırlar. Çok çekirdekli sistemde paralellikten söz edilir: çekirdek 1'de T1 ve T3 dönüşümlü çalışırken çekirdek 2'de aynı anda T2 ve T4 çalışır. T1 ile T2 aynı anda çalıştığı için paraleldir; her çekirdek kendi içinde ise eşzamanlıdır.

### 10.2 Neden iş parçacıkları hep aynı çekirdekte?

Hoca, şekilde çekirdek 1'de yalnız T1 ve T3, çekirdek 2'de yalnız T2 ve T4 bulunmasının dikkat çekmesi gerektiğini söyledi. Çekirdek ve işlemci sayısı arttıkça iş parçacığı ile çekirdek arasında bir ilişki kurmak gerekir. Nedeni önbellektir: işlemci, çalışan iş parçacığını hızlandırmak için önbelleğini onun verileriyle doldurur. İş parçacığı başka bir çekirdeğe ya da işlemciye taşınırsa en temel sorun performans düşüşüdür; çünkü bilgileri öbür işlemcinin önbelleğindedir. İşlemcideki L1, L2, L3 önbelleklerinin bir kısmına çekirdekler ortak erişir, bir kısmı tek bir çekirdeğe aittir. Bu yüzden iş parçacığının önbellekteki bilgilerine yeni çekirdekten erişim olabilir de olmayabilir de; olsa bile daha yavaş olabilir. Bu, işletim sistemi için yönetimi zorlaştırır.

### 10.3 Amdahl yasası

Amdahl yasası, hem seri hem paralel bileşenleri olan bir uygulamaya çekirdek eklemenin getireceği en büyük kazancı verir. $S$ seri (paralelleştirilemeyen) kısım, $N$ işlem çekirdeği sayısı olmak üzere (ekrandan, 01:25:00):

$$\text{speedup} \le \frac{1}{S + \frac{(1-S)}{N}}$$

Örnek: uygulama %75 paralel, %25 seri olsun ($S = 0.25$).

- 1 çekirdekten 2 çekirdeğe geçiş: $\dfrac{1}{0.25 + \frac{0.75}{2}} = \dfrac{1}{0.625} = 1.6$ kat. Hoca dikkat çekti: çekirdek sayısı iki katına çıktığında hızlanma 2 kat değil, 1.6 kattır.
- 3 çekirdek (ara adım eklendi): $\dfrac{1}{0.25 + 0.25} = 2.0$ kat.
- $N \to \infty$ iken hızlanma $1/S = 4$'e yaklaşır.

Slayttaki vurgu: uygulamanın seri kısmı, çekirdek eklemekle elde edilen performans üzerinde orantısız bir etkiye sahiptir. Slayt ayrıca yasanın günümüz çok çekirdekli sistemlerini hesaba katıp katmadığını sorar.

## 11. Çoklama Modelleri

Farklı sistemlerde farklı iş parçacığı kütüphaneleri vardır; derste POSIX iş parçacıkları kullanılacak. Günümüz sistemlerinin neredeyse hepsi (macOS, Windows, Linux) hem çekirdek hem kullanıcı tarafında iş parçacığını destekler. Kullanıcı tarafında yönetim kütüphane üzerinden yapılır; POSIX iş parçacıkları, Windows iş parçacıkları ve Java iş parçacıkları örnektir. Hem kullanıcı hem çekirdek düzeyinde iş parçacığı olduğu için bunların birbirine nasıl eşleneceği, kimin kimi çalıştıracağı sorusu doğar. Üç yaklaşım vardır; bu seçim kaynağın ne kadar verimli kullanılacağını ve başka sorunları belirler.

### 11.1 Çoktan-bire (many-to-one)

Birçok kullanıcı iş parçacığı tek bir çekirdek iş parçacığına eşlenir. Kullanıcı iş parçacıklarından biri bloklayan bir iş yaparsa alttaki çekirdek iş parçacığı tıkanır; diğer iş parçacıkları bir şey yapmak istese de yapamaz. Bu yüzden verimli değildir; hâlâ kullanan vardır ama yaygın değildir.

### 11.2 Birebir (one-to-one)

Her kullanıcı iş parçacığına bir çekirdek iş parçacığı karşılık gelir. Eşzamanlılık açısından çok rahatlatır. Sorunu, her kullanıcı iş parçacığı için bir çekirdek iş parçacığı oluşturulmasıdır: bol bol iş parçacığı yaratılır ve kaynak geniş kullanıldığı için bir noktadan sonra ek yük oluşur. Bu yüzden süreç başına oluşturulabilecek iş parçacığı sayısı, özellikle Linux'ta, genellikle sınırlanır. Bu modeli Windows ve Linux kullanır.

### 11.3 Çoktan-çoğa (many-to-many)

Birden çok kullanıcı iş parçacığı birden çok çekirdek iş parçacığıyla eşlenir. Hocanın örneği: 4 kullanıcı iş parçacığı 3 çekirdek iş parçacığına eşlenmiş olsun. Kullanıcı iş parçacıklarından biri bloklanırsa alttaki iş parçacıklarından biri de bloklanır, ama kalanlar çalışmaya devam edebilir. Kaynak kullanımı ve bloklanmanın engellenmesi açısından güzel bir çözümdür. Ancak alttaki çekirdek iş parçacığı sayısı yukarıdaki kullanıcı iş parçacığı sayısından az olacağı için CPU zamanlaması açısından sıkıntılar olur.

### 11.4 İki seviyeli model (two-level)

Özel, acil ya da önemli işler için daha etkili bir yol isteniyorsa bunlar birebir eşlenebilir; böylece hibrit bir model oluşur. Slayttaki tanım: M:M'ye benzer, ama bir kullanıcı iş parçacığının bir çekirdek iş parçacığına bağlanmasına (bound) izin verir. Örnekler: IRIX, HP-UX, Tru64 UNIX, Solaris 8 ve öncesi (ekrandan, 01:30:00).

## 12. İş Parçacığı Kütüphaneleri: Pthreads, Windows, Java

### 12.1 POSIX bir standarttır

Kullanıcı düzeyindeki iş parçacıkları kütüphaneyle oluşturulur; derste POSIX kullanılacak. Hoca önce "gerçekleme" deyip düzeltti: POSIX bir gerçekleme değil, bir belirtim (specification), yani bir standarttır. C'deki ANSI C99 standardı gibi, şunun böyle olması gerektiğini söyler, ama bazı yerleri açık uçludur, tanımlanmamıştır. Bu açık uçlu yerlerin davranışı, standarda göre yazılmış kütüphaneye aittir: kütüphaneyi yazan diğer işlevleri yerine getirmek için onu bir biçimde ya da başka biçimde yapmayı uygun görmüştür.

> **Hocanın vurgusu:** Bu standardın farklı gerçeklemelerinde farklı davranışlar görebilirsiniz; bunu unutmayın.

### 12.2 Pthreads örneği

Pthreads kütüphanesi kullanımı belli açılardan çok basittir. C'de `pthread.h` eklenir, derlemede de `-lpthread` verilerek kütüphanenin işe dahil olacağı belirtilir. Örnekteki ilk kısım parametre denetimidir. Önemli olan `runner` adlı fonksiyondur: bir iş parçacığı oluşturulurken çalıştıracağı kod bir fonksiyon işaretçisi olarak verilir.

Slayttaki kodun görünen kısmı (ekrandan, 01:35:00):

```c
   /* get the default attributes */
   pthread_attr_init(&attr);
   /* create the thread */
   pthread_create(&tid,&attr,runner,argv[1]);
   /* wait for the thread to exit */
   pthread_join(tid,NULL);

   printf("sum = %d\n",sum);
}

/* The thread will begin control in this function */
void *runner(void *param)
{
   int i, upper = atoi(param);
   sum = 0;

   for (i = 1; i <= upper; i++)
      sum += i;

   pthread_exit(0);
}
```

`pthread_create` dört parametre alır:

1. Yaratılan iş parçacığının kimliğinin yazılacağı yer; bu yüzden `&tid` ile adres olarak verilir.
2. Öznitelikler (attributes). Varsayılan dışında bir şey isteniyorsa, örneğin iş parçacığının detached değil joinable olması isteniyorsa burada verilir.
3. Çalıştırılacak iş; burada `runner` fonksiyonu.
4. `runner`'a aktarılan tek bir parametre.

Tek parametre kısıtlı görünse de farklı birleşimlerle parametre geçirmek mümkündür. Kütüphaneyi yazanlar, farklı tiplerde ve boyutu çok değişken veriler aktarılabileceği için bir `void *` almayı seçmiştir; her şey bunun üzerinden aktarılıp tür dönüşümüyle (cast) kullanılır. Burada aktarılan, uygulamaya verilen ilk argümandır (`argv[1]`). `runner` içinde bu `atoi` ile tamsayıya çevrilir ve 1'den bu üst sınıra kadar sayılar global `sum` değişkenine toplanır. İş parçacığı işi bitince sonlanmalıdır; bu yüzden fonksiyonun sonunda `pthread_exit` çağrılır.

> **Hocanın vurgusu:** `pthread_exit` yalnız içinde bulunulan iş parçacığını sonlandırır. Çok iş parçacıklı bir yapıda tek başına `exit` sistem çağrısıyla oynanmamalıdır: bir iş parçacığı `exit` çağırırsa bütün süreç sonlanır.

> **Ek bilgi (derste anlatılmadı):** Örneğin program `10` argümanıyla çalıştırılırsa iş parçacığı $1 + 2 + \dots + 10 = 55$ toplamını hesaplar ve ana iş parçacığı `pthread_join` ile bekledikten sonra `sum = 55` yazar.

**Joinable ve detached.** Yaratılan iş parçacığının ürettiği sonuç merak ediliyor olabilir ya da başka bir işe başlamak için onun bitmesi gerekebilir. Bu durumlarda iş parçacığı joinable yapılır ve `pthread_join` çağrılır; bu bloklayan bir çağrıdır ve o iş parçacığının sonucunun beklenmesini sağlar. Öznitelik detached olarak belirlenmişse iş parçacığı "salma çayıra, Mevla'm kayıra" biçiminde kendi hâlinde çalışır. Varsayılanın detached mı joinable mı olduğu ortama göre değişebilir; kontrol edilmelidir.

### 12.3 Windows ve Java

Aynı uygulama Windows iş parçacığı kütüphanesiyle de yazılabilir. Adlar, parametrelerin sayısı ve yeri değişir, mantık değişmez: `pthread_create` yerine `CreateThread` çağrılır ve tanıtıcı (handle) parametre olarak değil dönüş değeri olarak alınır. Java'da iş parçacığı ya `Thread` sınıfı genişletilerek ya da `Runnable` arayüzü uygulanarak oluşturulur.

## 13. Örtük İş Parçacığı Kullanımı

Şimdiye kadar görülen yaklaşımda programcı "kodun burasında bir iş parçacığı yaratacağım, şu kodu çalıştıracak" der. Ne zaman, ne kadar ve neyi çalıştıracağına dair bütün hakimiyet geliştiricidedir. Bu açık (explicit) yaklaşım belli açılardan etkilidir, ama getirdiği zorluklar vardır. İş parçacığı yönetimiyle değil de uygulamanın ne yaptığıyla ilgilenen geliştiricilerin daha hızlı çalışabilmesi için bu iş örtük (implicit) de yapılabilir: yaratma ve yönetim çalışma zamanı kütüphanelerine devredilir.

Slayttaki bilgiler (ekrandan, 01:40:00):

- İş parçacığı sayısı arttıkça popülerliği artıyor; açık iş parçacıklarıyla program doğruluğu zorlaşıyor.
- İş parçacıklarının yaratılması ve yönetimi programcı yerine derleyiciler ve çalışma zamanı kütüphanelerince yapılıyor.
- İncelenen üç yöntem: iş parçacığı havuzları (thread pools), OpenMP, Grand Central Dispatch.
- Diğer yöntemler: Microsoft Threading Building Blocks (TBB), `java.util.concurrent` paketi.

Bu temelde etiketler koyarak yapılır. Grand Central Dispatch örneğinde süslü parantezlerle bir blok tanımlanır ve bu bloğun çok iş parçacıklı olduğu söylenir; kütüphane orayı çok iş parçacıklı olarak çalıştırır. Hoca diğer örneklere tam girmedi; uygulamada üzerinden geçileceğini söyledi.

## 14. İş Parçacığı Sorunları

İşletim sistemi tarafından bakıldığında karar verilmesi ve gerçeklemede dikkat edilmesi gereken konular (ekrandan, 01:45:00):

- `fork()` ve `exec()` sistem çağrılarının anlamı
- Sinyal işleme (senkron ve asenkron)
- Hedef iş parçacığının iptali (asenkron ya da ertelenmiş)
- İş parçacığına yerel depolama (thread-local storage)
- Zamanlayıcı aktivasyonları (scheduler activations)

### 14.1 fork() ve exec()

İçinde 5 iş parçacığı olan bir süreçteki iş parçacıklarından biri `fork` çağırırsa yeni süreçte 5 iş parçacığı mı olacak, 1 mi? Bir tane olacaksa hangisi, çağıran mı? Linux'ta (UNIX sistemlerinde) bunun için `fork`'un iki farklı sürümü vardır; hangi davranış isteniyorsa o seçilir. `exec` ise programı ikincil bellekten alıp bellekteki sürecin kod bölümünün üzerine yazar ve süreç onunla devam eder. Çoğu zaman cevap şudur: `exec` her zamanki gibi çalışır, yani bütün sürecin yerine geçer.

### 14.2 Sinyal işleme

Sinyaller IPC bölümünde ve uygulamada ayrıntılı görülecek. Kabaca bir süreci bir olay hakkında haberdar etmek için kullanılır. Hocanın benzetmesi eskiden sosyal ağlardaki "dürtme"dir: büyük bir veri aktarımı değildir, yalnız beklenen bir olayın ya da durumun oluştuğunu haber verir. Konsolda çalışan bir programda Ctrl+C'ye basmak ya da pencere ortamında çarpıya tıklamak, bir sinyal oluşturup sürece iletmektir; süreçte bunlara karşılık gelen sinyal işleyicileri (signal handler) vardır.

- Ctrl+C kesme (interrupt) için, durdurma sinyali de benzer amaçla kullanılır.
- `SIGUSR1`, `SIGUSR2` gibi kullanıcı sinyalleri, süreçlerin büyük haberleşme mekanizmaları kurmadan birbirini yoklaması, ayakta olduğunu bildirmesi gibi işler için kullanılır.
- Varsayılan sinyal işleyicilerinin hepsinin üzerine yazmak (override) mümkündür; bu yapılar böyle kurulur.

Bir süreç çok iş parçacıklı bir sürece sinyal gönderirse ne olacak? İş parçacığı kütüphanesi gerçeklenirken göz önüne alınabilecek seçenekler:

- Bütün sinyallerin gittiği adanmış (dedicated) bir iş parçacığı olabilir.
- Sinyal süreçteki bütün iş parçacıklarına gönderilebilir. Ama bir denetim mekanizması gerekir: 10 iş parçacığının aynı anda aynı şeyi yapması çoğu zaman bir sıkıntının habercisidir; iş yapıldı mı diye bakıp ona göre yapmak ya da yapmamak gerekir. 10 kez sinyal işleyicisi çalıştırmak bazı şeyleri rahatlatsa da çok kötü bir çözümdür.
- Sinyaller özelleştirilip süreçteki hangi iş parçacığıyla ilgiliyse ona gönderilebilir. Bu da ayrı mekanizmalar gerektirir.
- Sinyalin ne için kullanıldığı da önemlidir.

### 14.3 İş parçacığı iptali

Slayttaki bilgiler (ekrandan, 01:50:00):

- İş parçacığını işi bitmeden sonlandırmak.
- İptal edilecek iş parçacığına hedef iş parçacığı (target thread) denir.
- İki genel yaklaşım:
  - **Asenkron iptal:** hedef iş parçacığını hemen sonlandırır.
  - **Ertelenmiş (deferred) iptal:** hedef iş parçacığının iptal edilip edilmeyeceğini düzenli olarak kontrol etmesine izin verir.

`pthread_create` ile yaratılan iş parçacığının kimliği `pthread_cancel`'a verilerek iptal istenir. POSIX/Linux tarafında iptalin sonucu iş parçacığının o anki durumuna bağlıdır. Kip ertelenmiş ya da asenkron olabilir ve durum (state) iptale izin verir; ama iptal tamamen kapatılmış da olabilir (durum disabled), bu durumda iş parçacığı hiçbir şekilde sonlandırılamaz.

Ertelenmiş kipte iş parçacığında belli bir iptal noktası (cancellation point) olmalıdır; iptal ancak iş parçacığı bu noktaya ulaştığında gerçekleşir. Buna ihtiyaç duyulmasının nedeni, iş parçacığının başka iş parçacıklarıyla ortak veri ve kaynak kullanmasıdır: bu kaynakları güvenceye aldığı, bozulmadığından emin olunan anlara ulaşması gerekir. Asenkron kipte ise iş parçacığı hemen sonlandırılır.

### 14.4 İş parçacığına yerel depolama

Bir iş parçacığı sürecin içindeki her şeye erişebilir; globallere zaten erişir. Kendi yerel değişkenleri de vardır, ama onlar fonksiyonun çalışması bitince kaybolur. İş parçacığına yerel depolama bunlarla karıştırılmamalıdır: C'de bir fonksiyon içindeki değerin çağrılar arasında korunması için `static` kullanılması gibi bir yapıdır. İş parçacığı tekrar başladığında ya da devam ettiğinde bağlamından haberdar (context aware) olabilmesi için önemlidir. Genellikle iş parçacıklarının oluşturulması ve yönetimi üzerinde söz sahibi olunmayan durumlarda, yani örtük iş parçacıklarında kullanılır.

### 14.5 Zamanlayıcı aktivasyonları

Çoktan-bire ve birebir modellerde çok sıkıntı yoktur. Ama çoktan-çoğa ve iki seviyeli modellerde alttaki çekirdek iş parçacığının üstteki hangi kullanıcı iş parçacığını çalıştıracağı belirlenmeli ve bu, yukarıdaki iş parçacığı kütüphanesine bildirilmelidir; bunun için upcall yapılır. Slayttaki bilgiler (ekrandan, 01:55:00):

- Hem M:M hem iki seviyeli modeller, uygulamaya ayrılan çekirdek iş parçacığı sayısının uygun tutulması için iletişim gerektirir.
- Genellikle kullanıcı ve çekirdek iş parçacıkları arasında hafif süreç (LWP, lightweight process) adlı bir ara veri yapısı kullanılır.
  - Süreç, kullanıcı iş parçacığını üzerinde çalıştırmak üzere zamanlayabileceği sanal bir işlemci gibi görünür.
  - Her LWP bir çekirdek iş parçacığına bağlıdır.
  - Kaç LWP yaratılmalı?
- Zamanlayıcı aktivasyonları upcall sağlar: çekirdekten iş parçacığı kütüphanesindeki upcall işleyicisine (upcall handler) bir iletişim mekanizması.
- Bu iletişim, uygulamanın doğru sayıda çekirdek iş parçacığı tutmasını sağlar.

Şekilde yukarıdan aşağı kullanıcı iş parçacığı, LWP ve çekirdek iş parçacığı (k) üst üste bağlıdır. Hoca bunların zamanlayıcı bölümünde daha ayrıntılı konuşulacağını söyledi. İşletim sistemi örneklerine (Windows ve Linux iş parçacıkları) girmedi; Linux tarafının uygulamada görüleceğini, Windows tarafına öğrencilerin kendilerinin bakmasını söyledi.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:19:10). Sınırlı tamponda üretici ve tüketici kodlarına (Bölüm 3) bakınca gördüğünüz en büyük problem nedir?

> **Çözüm (derste verildi):** Bir öğrenci dıştaki `while (true)` döngüsünü önerdi; hoca bunun sorun olmadığını, yalnız işin sürekli çalıştığını gösterdiğini söyledi. Asıl sorun işlemlerin atomik olmamasıdır. Tampona yazma (ya da tampondan okuma) ile indisin artırılması ayrı adımlardır. Süreç bu iki adım arasında kesilirse ya karşı taraf veriyi göremez ve boşuna bekler, ya tampon boşalmış hâlde dolu görünür, ya da sıra ters olduğunda çöp veri okunur veya okunmamış veri ezilir. Çözüm senkronizasyon mekanizmalarıdır.

**Soru 2** (derste sözlü, 00:29:42). Bir boru üç süreçle ilişkilendirilebilir mi?

> **Çözüm (derste verildi):** Teknik olarak evet. Borunun iki ucu olduğu ve iki sürecin aynı anda yazması büyük sorun çıkaracağı için tek mantıklı düzen şudur: bir süreç boruyu oluşturur, iki süreç daha yaratır; o ikisi yalnız okuma ucundan okur, ilk süreç yazma ucuna yazar. Ama okunan veri borudan çıktığı için ("aynı nehirde iki kez yıkanılmaz") bir süreç okuyunca öbürü aynı veriyi alamaz. Bu yüzden doğru kullanılması pek mümkün değildir; paylaşımlı bellek gibi başka IPC yöntemleriyle bu daha düzgün yapılabilir.

**Soru 3** (derste sözlü, 00:36:55). Üç süreç bir ileti kutusunu paylaşıyor ve biri ileti gönderiyor. İletiyi kim alır, tasarımcının seçenekleri nelerdir?

> **Çözüm (derste verildi):** (1) Bir ileti kutusunu en fazla iki süreç paylaşabilsin; P1 hem P2 hem P3'e göndermek isterse iki ayrı kutu kurar. En kolayı budur. (2) İleti bırakılır, P2 ya da P3'ten biri alır ve iş biter. (3) Alıcıyı sistem bir ölçüte göre seçer ve iletinin kime gittiğini gönderene bildirir; bu hem gönderenin (bildirim beklemesi gerekir) hem sistemin işini zorlaştırır.

**Soru 4** (derste sözlü, 01:10:12; sohbetten gelen soru). C'deki dosya kütüphanelerini kullanırken G/Ç birimleriyle de aynı mantıkla, yani mesaj geçirerek mi iletişim kuruyoruz?

> **Çözüm (derste verildi):** Bu yalnız C ile değil, altta çalışan işletim sistemiyle ilgilidir. G/Ç yapılırken bir sistem çağrısı yapılır, kullanıcı kipinden çekirdek kipine geçilir ve yapılacak G/Ç'nin bilgileri yazmaçlar, yığın ya da bir bellek bloğu üzerinden aktarılır. Standart model budur. Mesaj geçirmede yapılan işlerin çoğu altta sistem çağrılarıyla yürür; bu ilişkiyi tersine çevirmenin önünde bir engel yoktur (Mach'ta sistem çağrılarının bir kısmı ileti tabanlıdır). Ama "C'de G/Ç yapınca her zaman böyle mi oluyor" sorusuna hoca evet diyemeyeceğini, cevabın sisteme bağlı olduğunu söyledi.

**Soru 5** (ekrandan, 01:25:00). %75 paralel, %25 seri bir uygulamada çekirdek sayısı 1'den 2'ye çıkarılırsa hızlanma ne olur? 3 çekirdekte ve $N \to \infty$ iken ne olur?

> **Çözüm:** $S = 0.25$. $N = 2$ için $\dfrac{1}{0.25 + 0.375} = 1.6$ (slaytta ve derste verildi). Hoca 3 çekirdeği de sordu, hızlanmanın her adımda azaldığını söyledi; hesap derste verilmedi: $N = 3$ için $\dfrac{1}{0.25 + 0.25} = 2.0$, $N = 4$ için yaklaşık $2.29$, $N \to \infty$ için $1/S = 4$. (Python ile doğrulandı.)

**Soru 6** (derste sözlü, 01:43:02). İçinde 5 iş parçacığı olan bir süreçteki bir iş parçacığı `fork` çağırırsa yeni süreçte kaç iş parçacığı olur? `exec` çağırırsa ne olur?

> **Çözüm (derste verildi):** Bu bir tasarım kararıdır; bazı UNIX sistemlerinde `fork`'un iki sürümü vardır: biri bütün iş parçacıklarını kopyalar, diğeri yalnız çağıran iş parçacığını. `exec` çağrıldığında yeni program bütün sürecin yerine geçer.

## Dersin Toparlaması

Dersin ilk yarısında süreçler arası iletişimin iki modeli, paylaşımlı bellek ve mesaj geçirme işlendi. Üretici-tüketici problemi üzerinden sınırlı dairesel tamponun `in`/`out` indisleriyle nasıl yönetildiği ve işlemler atomik olmadığı için kesilmelerin nasıl tutarsızlığa yol açtığı gösterildi; bunun çözümü senkronizasyon bölümüne bırakıldı. Mesaj geçirmede bağlantı tasarım soruları, doğrudan ve dolaylı iletişim, bloklayan ve bloklamayan işlemler, randevu ve üç tamponlama türü konuşuldu. POSIX paylaşımlı bellek, Mach, Windows LPC, soketler, sıradan borular ve FIFO kısaca tanıtıldı.

İkinci yarıda iş parçacıklarına geçildi: faydaları, çok çekirdekli programlamanın zorlukları, paralellik ile eşzamanlılık farkı, önbellek ilişkisi ve Amdahl yasası. Kullanıcı ve çekirdek iş parçacıkları arasındaki çoktan-bire, birebir, çoktan-çoğa ve iki seviyeli modeller, Pthreads örneği, örtük iş parçacığı kullanımı ve `fork`/`exec`, sinyal, iptal, yerel depolama ve zamanlayıcı aktivasyonu sorunları ele alındı. Zamanlayıcı aktivasyonlarının ayrıntısı CPU zamanlama bölümüne, IPC ve iş parçacığı uygulamaları da laboratuvara bırakıldı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
