# Ders 1 Genişletilmiş Notu: Süreçler Arası İletişim (Mesaj Geçirme, Soketler, Borular) ve İş Parçacıkları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Süreçler Arası İletişimin İki Modeli
- 2. Üretici-Tüketici Problemi ve Sınırlı Tampon
- 3. Mesaj Geçirme
- 4. IPC Sistem Örnekleri ve Soketler
- 5. Borular ve Adlı Borular
- 6. İş Parçacıklarına Giriş ve Faydaları
- 7. Çok Çekirdekli Programlama ve Amdahl Yasası
- 8. Çoklu İş Parçacığı Modelleri
- 9. İş Parçacığı Kütüphaneleri: Pthreads, Windows ve Java
- 10. Örtük İş Parçacığı
- 11. İş Parçacığı Sorunları
- Örnek Sorular
- Dersin Toparlaması

## 1. Süreçler Arası İletişimin İki Modeli

Ders 4 Kasım 2025 Salı günü yapıldı. Kayıtta yalnız hocanın ekran paylaşımı (slaytlar) görünür. Ders iki gruba ortak, uzaktan bağlantıyla anlatıldı. Hoca bu grubun diğer gruba göre biraz geride kaldığını, bu yüzden konuları biraz hızlı geçeceğini söyledi. Kullanılan slaytlar Silberschatz, Galvin ve Gagne'nin "Operating System Concepts" kitabının 9. baskısına aittir.

Hoca derse süreçler arası iletişimin (IPC, interprocess communication) iki temel modelini hatırlatarak başladı (ekrandan, 00:05:00).

- **Mesaj geçirme (message passing):** Süreç A ile süreç B, çekirdekteki bir mesaj kuyruğu ($m_0, m_1, \dots, m_n$) üzerinden haberleşir. Slayttaki çizimde mesajlar çekirdekten geçer.
- **Paylaşımlı bellek (shared memory):** Süreç A ile süreç B'nin adres uzaylarında ortak bir bellek bölgesi vardır. İki süreç de bu bölgeye doğrudan okur ve yazar.

Normal şartlarda işletim sistemi her sürecin belleğini yalnız o sürece aitmiş gibi yönetir ve süreçleri birbirinden yalıtır. Paylaşımlı bellek bu kuralın bilinçli bir istisnasıdır: bir bellek bölgesi iki süreç tarafından da kullanılabilir hale getirilir. Mesaj geçirmenin gerçeklemesi ise sisteme göre değişir; slayttaki gibi çekirdek üzerinden yapılması seçeneklerden biridir. Hoca, mekanizmanın kalıcılık (persistency) düzeyine bağlı olarak verinin çekirdekte ya da dosya sisteminde tutulabileceğini, çekirdekte tutulmasının daha korumalı olduğunu söyledi.

### 1.1 IPC Neden Gerekli?

IPC'nin amacı sistemdeki birden çok süreci haberleştirerek işi daha etkin yapmaktır. Bir iş genellikle iki yoldan bölünür:

- **Veri üzerinden bölme:** Hocanın örneği, çarpışma deneylerinde gözlenen çok sayıda parçacığa ait veridir. Hangi parçacığın hangisiyle çarpıştığını bulmak için veri parçalara ayrılıp ayrı süreçlerde işlenebilir.
- **İş (görev) üzerinden bölme:** Canlı akan bir video üzerinde sürekli çalışan bir görüntü işleme yapısı düşünülebilir (örneğin videoya gerçekte olmayan bir karakter eklemek). Bir süreç kameradan görüntüyü alır, bir başkası ön işler, bir başkası asıl işlemi yapar. Bu bir boru hattıdır (pipeline).

İşi iş üzerinden böldüğümüzde aşamalar arasında tamponlar oluşur: biri üretir, tampona koyar; diğeri tampondan alır, işler, başka bir tampona koyar ya da ekranda gösterir. Böylece aşamalar arasında bir **üretici-tüketici (producer-consumer)** ilişkisi doğar.

## 2. Üretici-Tüketici Problemi ve Sınırlı Tampon

Slayta göre (ekrandan, 00:10:00) üretici-tüketici, işbirlikçi süreçler için bir paradigmadır: üretici süreç bilgi üretir, tüketici süreç bu bilgiyi tüketir.

- **Sınırsız tampon (unbounded buffer):** Tampon boyutuna pratik bir sınır koymaz.
- **Sınırlı tampon (bounded buffer):** Tamponun sabit bir boyutu olduğunu varsayar.

Aradaki tamponların yönetimi kendi başına bir problemdir ve iki boyutu vardır: tamponun boyutu ne olmalı ve tampondaki verinin tutarlılığı (consistency, veri bütünlüğü) nasıl korunur.

### 2.1 Tampon Boyutu ve Performans

Tampon boyutu doğrudan performansla ilgilidir. Hocanın örneği: Görüntü yakalayan süreç saniyede 25 kare üretirken onu işleyen süreç saniyede yalnız 15 kare işleyebiliyorsa, tampon boyutu ne olursa olsun bir yerde sorun çıkacaktır.

Teknik olarak bir tamponun boyutu için üç seçenek vardır:

- **Sıfır (zero buffer):** Üretilen şey hemen gönderilir, karşı taraf hemen alır ve işler.
- **Sınırlı (bounded):** Belli bir üst sınır vardır.
- **Sınırsız (unbounded):** Teoriktir. Tampon bellekte tutulur ve bellek sınırlıdır; bu yüzden pratikte çoğunlukla sınırlı tampon kullanılır.

Sınırlı tampon çoğunlukla **dairesel (circular)** gerçeklenir: 0, 1, 2, 3, 4, 5. gözlere yazılır; 6. göz yoksa başa dönülüp 0. göze yazılır. Bu durumda üretim ve tüketim hızları farklıysa okunmamış bir verinin üzerine yazılması gibi sorunlar oluşabilir. Bunu engellemek ya da buna göre hesap yapmak gerekir.

### 2.2 Paylaşılan Veri ve Kod

Paylaşılan veri: her gözünde `item` tipinde (bir `struct`) bir eleman bulunan bir `buffer` dizisi ve iki indis. `in`, üreticinin ürettiğini koyacağı gözü; `out`, tüketicinin okuyacağı gözü gösterir. İki ayrı indis gerekir, çünkü üretici birinci, ikinci, üçüncü gözü doldurmuş olabilir ama tüketici henüz hiçbirini okumamış olabilir.

**Üretici:** Sonsuz bir döngü içinde, `(in + 1) % BUFFER_SIZE == out` olduğu sürece bekler. Bu koşul, tamponun dolduğunu ve tüketicinin henüz yer açmadığını gösterir. Döngüden çıkınca `buffer[in]`'e üretilen elemanı yazar ve `in`'i dairesel olarak bir artırır.

<!-- BELİRSİZ: Üretici slaytı karelerde görünmüyor; aşağıdaki kod altyazıdaki anlatımdan kuruldu. -->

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

**Tüketici (ekrandan, 00:15:00):** `in == out` ise tampon boştur ve beklenir. Fark oluştuğu anda tamponda bir şey var demektir; alınır, `out` artırılır ve eleman işlenir.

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

> **Ek bilgi (derste anlatılmadı):** Bu çözümde `in == out` boş, `(in + 1) % BUFFER_SIZE == out` dolu anlamına geldiği için tamponda aynı anda en çok `BUFFER_SIZE - 1` eleman bulunabilir. Bir göz, boş ile dolu durumunu ayırt etmek için hep boş kalır.

### 2.3 Koddaki Asıl Sorun

Hoca kodun ilk bakışta sorunsuz göründüğünü, ama kritik sıkıntılar taşıdığını söyledi: paylaşılan hassas veriler vardır ve işlemler atomik değildir.

**Soru:** `while (true)` döngüsü bir sorun mu? **Cevap:** Hayır. O yalnız işin sonsuza kadar çalışacağını göstermek için yazılmıştır. Sorun atomik olmamaktır.

Hocanın anlattığı senaryolar:

- Üretici, tüketici bir yer açınca hemen `buffer[in] = next_produced` satırını çalıştırır. Tam bu anda kesilirse (preempt) ve `in` henüz artırılmamışsa, tüketici tampona yeni bir şey konduğunu görmez ve beklemeye devam eder. Veri tampona konmuş ama "görünür" olmamıştır.
- Sıra tersine çevrilip önce indis artırılsa ve sonra tampona yazılsa, arada kesilme olursa tüketici tampona henüz konmamış bir veriyi varmış gibi görür ve tamponda eskiden kalmış yanlış bir veriyi işler.
- Aynı sorun tüketici tarafında da vardır: tüketici tampondan bir şey alıp indisi artırmadan kesilirse, tampon aslında boşalmış olduğu halde üretici bunu göremez. İndis önce artırılırsa bu kez okunacak bilgi kaybolabilir.

Bunların hepsi senkronizasyon konusudur ve senkronizasyon bölümünde çözülecektir.

## 3. Mesaj Geçirme

Slayta göre (ekrandan, 00:20:00) mesaj geçirme, süreçlerin haberleşmesi ve eylemlerini senkronize etmesi için bir mekanizmadır. Süreçler paylaşılan değişkenlere başvurmadan haberleşir. IPC olanağı iki işlem sunar: `send(message)` ve `receive(message)`. Mesaj boyu sabit ya da değişken olabilir.

Hoca bu soyut gösterime fazla takılmamak gerektiğini vurguladı: gerçek sistemlerde işlem hiçbir zaman yalnız "mesajı gönderdim, mesajı aldım" kadar basit değildir. Mesajın nereye gideceği, nereden geldiği, boyutu gibi ek parametreler gerekir ve gönderilip alınan mesajların boyutu her zaman sabit olmaz.

### 3.1 Gerçekleme Soruları

P ve Q süreçleri haberleşmek istiyorsa aralarında bir **iletişim bağlantısı (communication link)** kurmaları ve mesajları `send`/`receive` ile değiş tokuş etmeleri gerekir (ekrandan, 00:25:00). Hoca bu kararların süreç ile işletim sistemi arasında değil, işletim sistemini geliştiren ekip tarafından verilmesi gereken kararlar olduğunu söyledi:

- Bağlantılar nasıl kurulur?
- Bir bağlantı ikiden çok süreçle ilişkilendirilebilir mi?
- Her süreç çifti arasında kaç bağlantı olabilir?
- Bağlantının kapasitesi nedir?
- Bağlantının taşıyabileceği mesaj boyu sabit mi, değişken mi?
- Bağlantı tek yönlü mü (unidirectional), çift yönlü mü (bi-directional)? Yani P'den Q'ya ve Q'dan P'ye ayrı bağlantılar mı gerekir, yoksa tek bağlantı iki yönde de kullanılabilir mi (simplex, half duplex, full duplex)?

Hoca son soruya borudan örnek verdi. Boru (pipe) tek yönlü (simplex) bir yapıdır. Bir boruya bir ucundan su dökülünce öbür ucundan çıkar; iki ucundan birden dökülürse ortalık karışır. Borunun iki tanımlayıcısı (descriptor) vardır: biri yazma, biri okuma ucu. İki süreç arasında iki yönlü konuşmak için iki boru oluşturulur, sonra `fork` yapılır; iki süreçte de iki boru bulunur. Bir süreç bir borunun okuma ucunu, öbürünün yazma ucunu kapatır; diğer süreç tam tersini yapar.

**Soru:** Bir boru üç süreçle ilişkilendirilebilir mi? **Cevap:** Teknik olarak evet. Bir boru oluşturulur, sonra iki süreç daha yaratılır; bu ikisi yalnız okuma ucundan okur, ilk süreç yazma ucuna yazar. Ama bir veri okunduğunda borudan çıkar; hocanın benzetmesiyle "aynı nehirde iki kez yıkanılamaz". Bir okuyucunun aldığı veriyi öbürü alamaz. Bu yüzden doğru kullanımı pek mümkün değildir. Paylaşımlı bellekte bu başka türlü gerçeklenebilir.

### 3.2 Mantıksal ve Fiziksel Gerçekleme

Hoca olası bir yanlış anlamaya değindi. Mesaj geçirmede, iki sürecin eriştiği tek bir ortak bellek yerine işin mesajlaşma mantığıyla yapılmasından söz edilir. Ancak fiziksel ortam olarak mesaj geçirme gerçek anlamda paylaşımlı bir bellek üzerinden, bir donanım yolu (hardware bus) üzerinden ya da ağ üzerinden yapılabilir. TCP/IP üzerindeki soket haberleşmesi tam bir mesaj geçirmedir.

Mantıksal gerçekleme açısından konuşulan şeyler şunlardır:

- Doğrudan ya da dolaylı iletişim (örneğin çekirdekte bir mesaj kutusu oluşturulur; P, Q'ya göndermek istediğini oraya koyar, Q gidip alır).
- Senkron ya da asenkron iletişim: mesajı gönderip yoluna devam etmek ya da karşı taraf el sıkışıp mesajı alana kadar beklemek.
- Tamponlama. Tamponlama ile senkronluk birbirine bağlıdır: hiç tampon kullanılmayacaksa (sıfır tampon) iletişim zorunlu olarak senkrondur.

### 3.3 Doğrudan İletişim

Doğrudan iletişimde süreçler birbirini açıkça adlandırır; `send` ve `receive` çağrılarında karşı tarafın adresi verilir. Adreslendiği anda otomatik olarak bir bağlantı oluşur. Bağlantının özellikleri kullanılan mekanizmaya ve gerçeklemeye göre değişir; tek yönlü ya da çift yönlü olabilir.

### 3.4 Dolaylı İletişim

Slayta göre (ekrandan, 00:30:00) mesajlar posta kutularına (mailbox, port olarak da anılır) gönderilir ve oradan alınır.

- Her posta kutusunun benzersiz bir kimliği vardır.
- Süreçler ancak bir posta kutusunu paylaşıyorlarsa haberleşebilir.
- Bağlantı yalnız süreçler ortak bir posta kutusu paylaşıyorsa kurulur.
- Bir bağlantı birçok süreçle ilişkilendirilebilir.
- Her süreç çifti birden çok iletişim bağlantısı paylaşabilir.
- Bağlantı tek ya da çift yönlü olabilir.

Hoca, posta kutusunun haberleşme için açıkça (explicit) yaratılması gerektiğini ve bu yaklaşımın doğası gereği ikiden çok süreç arasında haberleşmeye uygun olduğunu söyledi.

**Posta kutusu paylaşımı sorunu:** P1, P2 ve P3 aynı posta kutusu A'yı paylaşıyor; P1 bir mesaj gönderiyor; mesajı kim alacak? Hoca bunu bir tasarım sorusu olarak sordu ve seçenekleri tartıştı:

- Bir bağlantıyı en çok iki süreçle sınırlamak. O zaman P1, P2'ye ve P3'e göndermek istiyorsa iki posta kutusu gerekir: biri P1-P2, biri P1-P3 arasında.
- Aynı anda yalnız bir sürecin `receive` yapmasına izin vermek; mesaj alındığında iş biter.
- Alıcıyı sistemin o anki duruma göre seçmesi ve mesajın kime gittiğini göndericiye bildirmesi.

Birinci seçenek işletim sistemi geliştiricisi için hayatı en kolaylaştıran yoldur. Üçüncüsü herkesin işini zorlaştırır: sistem bir ölçüte göre alıcı seçmek zorundadır, gönderici mesajını kimin aldığını bilmez ve bunun için ayrıca bir bildirim beklemesi gerekir. Farklı sistemlerde bunların farklı versiyonları görülür.

### 3.5 Senkronizasyon: Bloklayan ve Bloklamayan

Slayttaki tanımlar (ekrandan, 00:35:00):

- Mesaj geçirme bloklayan (blocking) ya da bloklamayan (non-blocking) olabilir.
- **Bloklayan = senkron.** Bloklayan gönderme: gönderici mesaj alınana kadar bekler. Bloklayan alma: alıcı bir mesaj gelene kadar bekler.
- **Bloklamayan = asenkron.** Bloklamayan gönderme: gönderici mesajı gönderir ve devam eder. Bloklamayan alma: alıcı ya geçerli bir mesaj ya da boş (null) mesaj alır.
- Farklı birleşimler mümkündür. Gönderme ve alma ikisi de bloklayansa buna **buluşma (rendezvous)** denir.

Hoca bunu soket programlamasıyla somutlaştırdı. TCP ya da UDP fark etmez: mesaj gönderirken `send` ya da `sendto` sistem çağrısı çağrılır, neyin nereye gönderileceği söylenir ve çağrı bitince yola devam edilir. Bu doğası gereği bloklamayan bir göndermedir. Aslında mesaj TCP/IP yığınına devredilir; bölme ve diğer işleri yığın yapar, karşı taraftaki yığın alır ve uygulamaya verir. Karşı tarafta ise birinin `receive` yapıyor olması gerekir. Alma işleminin doğası bloklamadır: gelen bir şey yoksa alıcı bekler.

Hoca burada kendi ifadesini düzeltti: alıcının bloklaması tek başına işi senkron yapmaz; gönderme de bloklayansa, yani iki taraf da bloklayansa iş senkron olur. Alma işleminin bu doğal bloklama davranışı değiştirilebilir. Örneğin mesaj kuyruklarında (message queue) zamanlı alma (timed receive) yapılabilir, soket programlamada zaman aşımı kullanılabilir ya da `ioctl` üzerinden bloklamayan mod açılabilir. Bloklamayan almada mesaj yoksa çağrı bir boş işaretçi ya da negatif bir değer gibi bir bilgi döndürür; aksi halde normal mesaj okunur.

İşlem senkron (bloklayan) olursa üretici-tüketici problemi çok basit ve ilkel bir hale gelir, ama bu kez performans sorunları görülür.

### 3.6 Tamponlama

Slayta göre (ekrandan, 00:40:00) bağlantıya bağlı bir mesaj kuyruğu vardır ve üç biçimde gerçeklenir:

1. **Sıfır kapasite:** Bağlantıda hiç mesaj kuyruğa alınmaz. Gönderici alıcıyı beklemelidir (rendezvous).
2. **Sınırlı kapasite:** $n$ mesajlık sonlu uzunluk. Bağlantı doluysa gönderici beklemelidir.
3. **Sınırsız kapasite:** Sonsuz uzunluk. Gönderici hiç beklemez.

Hocanın açıklamaları:

- Sınırlı kapasite göndericinin bloklayıp bloklamayacağını belirler, ama tek belirleyici değildir. Kuyruk doluyken `send` çağrılırsa mekanizma bloklamayan biçimde tasarlanmışsa göndericiye "tampon dolu" hatası döndürülür; bloklayan biçimde tasarlanmışsa gönderici, tampon boşalıp mesajı konana kadar bekletilir.
- Sınırsız kapasitede gönderici de bloklayan yapılabilir (örneğin "randevu usulü, karşı taraf alana kadar bekleyeceğim" denebilir), ama kapasite hiç dolmayacağı için beklemenin anlamı yoktur. Bekleyecek biri varsa o alıcıdır: birinin tampona mesaj koymasını bekler. Bunu da bloklamayan yapmak mümkündür: bakılır, mesaj yoksa yola devam edilir, sonra tekrar gelinir.
- İki tarafın da bloklaması gereken yapı sıfır kapasitedir. Ara bir tampon bellek olmadığı için gönderici alıcının gelmesini, alıcı da göndericinin gelmesini bekler.

## 4. IPC Sistem Örnekleri ve Soketler

### 4.1 POSIX Paylaşımlı Bellek

Hoca bu bölümün ayrıntısına uygulama (laboratuvar) derslerinde girileceğini söyleyerek hızlı geçti. Üretici tarafında yapılması gerekenler:

- Paylaşımlı bellek nesnesini oluşturmak.
- `ftruncate` ile nesnenin boyutunu belirlemek.
- Bellek alanını eşleyip (map) oraya yazmak, örneğin `sprintf` ya da `write` ile.

Yazılan yerin, mesajın boyutunun ve tampon üzerindeki konumun takibi tamamen programcıdadır: yazdıktan sonra işaretçiyi ilerletmek gibi işler kodda yapılmalıdır. Tüketici tarafında da paylaşımlı bellek açılır, oluşan bellek alanı bir işaretçiye eşlenir ve o işaretçi üzerinden çalışılır.

Oluşturulan nesne bir dosya ya da soket açmak gibi düşünülmelidir: her açılan paylaşımlı bellek bir şekilde kapatılmalıdır. Nesnenin kalıcılığına bağlı olarak ne zaman kaldırılacağı da değişir. Ona başvuran süreçler ayaktaysa ya da süreçler başvurularını kaldırmadan çıkıp gittiyse nesne yaşamaya devam eder. Bu bağı koparmak için paylaşımlı bellekte `shm_unlink`, mesaj kuyruğunda `mq_open`/`mq_close` gibi çağrılar vardır. Bunların ayrıntısı IPC uygulamasında işlenecek.

### 4.2 Mach ve Windows

Mach çekirdeğinde iletişim mesaj tabanlıdır; sistem çağrıları bile mesaj tabanlıdır. Mesajlaşma için temel ilkel işlemler ve port ayırmak için ayrı bir işlem vardır. Windows'ta yerel yordam çağrısı (LPC, local procedure call) benzer bir mantıkla çalışır. Hoca bunların ayrıntısına girmedi.

### 4.3 Soketler

Slaytta (ekrandan, 00:45:00):

- Soket (socket), iletişim için bir uç nokta olarak tanımlanır.
- IP adresi ile portun birleşimidir. Port, bir makinedeki ağ servislerini ayırt etmek için mesaj paketinin başına eklenen bir sayıdır.
- `161.25.19.8:1625` soketi, `161.25.19.8` makinesindeki 1625 numaralı portu gösterir.
- İletişim bir soket çifti arasında gerçekleşir.
- 1024'ün altındaki bütün portlar iyi bilinen (well known) portlardır ve standart servisler için kullanılır.
- `127.0.0.1` (loopback) özel adresi, sürecin çalıştığı makinenin kendisini gösterir.

Hocanın açıklaması: Soket karşı tarafı tanımlamalıdır. TCP/IP'de bir IP adresine ihtiyaç vardır, ama IP adresi yalnız bir makineyi (host) adresler. Biz ise süreçler arası iletişim yapıyoruz; iki ayrı makinedeki iki ayrı sürecin konuşması gerekir. IP ağ katmanında adresleme sağlar; uygulama düzeyinde bir adreslemeye ihtiyaç olduğu için taşıma katmanındaki adres bilgisi, yani port kullanılır. Slayttaki çizim bir web sunucusu haberleşmesini gösterir: 80 numaralı portta çalışan bir web sunucusu içeriği sunar; `146.86.5.20` adresli bir makinedeki süreç kendi soketinde karşı tarafın adresini tutar, karşı taraf da aynısını yapar.

Java gerçeklemesine ve uzak yordam çağrısına (RPC) girilmedi.

## 5. Borular ve Adlı Borular

### 5.1 Sıradan Borular

Boru (pipe), bilinen ilk IPC örneklerinden biridir. IPC uygulamalarında borular, FIFO'lar, mesaj kuyrukları, sinyaller ve paylaşımlı bellek işlenecektir. Sıradan boru, aralarında ebeveyn-çocuk (parent-child) ilişkisi olan süreçler arasında kullanılmak üzere oluşturulmuş bir mekanizmadır. İlkel yapısına rağmen bugün hâlâ çokça kullanılır.

Hocanın örneği komut satırıdır. Örneğin `ls -la` ile her şey listelenir, ardından bir boru işaretiyle `grep` çalıştırılıp içinde belirli bir kullanıcı adı geçen satırlar bulunur, sonra bir boru işaretiyle daha `wc` çalıştırılıp bunlardan kaç tane olduğu sayılır.

```text
ls -la | grep <kullanici_adi> | wc
```

Kabuk girilen komutu ayrıştırır: önce `ls` çalıştırılmalı, çıktısı `grep`'e, onun çıktısı da `wc`'ye aktarılmalıdır. Tek bir komut girilse kabuk bir süreç `fork` eder ve ona `exec` ile komutu yükler. Burada da benzerini yapar: üç süreç oluşturur ve aralarındaki girdi ve çıktıları borularla bağlar. `ls` borunun yazma ucuna yazar, `grep` okuma ucundan okur. Bu, her sürecin zaten sahip olduğu standart girdi/çıktı tanımlayıcılarını değiştirerek ve aralarında borular kurarak yapılır.

### 5.2 Adlı Borular (FIFO)

Sıradan borular yalnız birbiriyle ilişkili, yani ebeveyn-çocuk ilişkisi olan süreçler arasında kullanılabilir. Bunu aşmak için bir referansa, bir ada ihtiyaç vardır; adlı boru (named pipe) bu ihtiyaçtan doğar. UNIX jargonundaki adı FIFO'dur. Bir mesaj, ikinci mesaj, üçüncü mesaj konursa okuyan önce birinciyi, sonra ikinciyi, sonra üçüncüyü alır: ilk giren ilk çıkar (first in, first out).

Slayta göre (ekrandan, 00:50:00) adlı borular sıradan borulardan daha güçlüdür, iletişim çift yönlüdür, haberleşen süreçler arasında ebeveyn-çocuk ilişkisi gerekmez, birden çok süreç aynı adlı boruyu kullanabilir ve hem UNIX hem Windows'ta bulunur.

> **Ek bilgi (derste anlatılmadı):** Kitapta UNIX FIFO'larının çift yönlü kullanılabilmekle birlikte yarı çift yönlü (half-duplex) çalıştığı, iki yönlü veri akışı için genellikle iki FIFO kullanıldığı belirtilir; Windows adlı boruları ise tam çift yönlü (full-duplex) iletişime izin verir. Slayttaki "çift yönlü" ifadesi bu genel durumu özetler.

Hoca bu noktada ilk bölümü kapatıp ara verdi.

## 6. İş Parçacıklarına Giriş ve Faydaları

### 6.1 Aradan Sonra Bir Soru

**Soru (bir öğrencinin yazılı sorusu):** C'deki dosya kütüphanelerini kullandığımızda G/Ç birimleriyle aynı mantıkla mı, yani mesaj geçirmeyle mi iletişim kuruyoruz? **Cevap:** Bu doğrudan C ile değil, alttaki işletim sistemiyle ilgilidir. G/Ç yapmak için bir sistem çağrısı yapılır; bu sırada kullanıcı modundan çekirdek moduna geçilir ve hangi G/Ç'nin nasıl yapılacağı bilgisi yazmaçlar, yığın ya da bir bellek bloğu üzerinden aktarılır. Standart anlatım budur. Mesaj geçirmede yapılan işlerin çoğu ise alt tarafta sistem çağrılarıyla yürür; yani katman olarak ilişki terstir. Bunu tersine çevirmenin önünde bir engel yoktur: Mach'ta sistem çağrılarının bir kısmı mesaj tabanlıdır. Ama "C'de G/Ç yaptığımızda bu her zaman böyle mi oluyor" sorusuna ne kesin evet ne kesin hayır denebilir.

### 6.2 İş Parçacığı Kavramı

Bölüm 4 "Threads" ile devam edildi (ekrandan, 00:55:00). İş parçacığı hafif (lightweight) bir yapıdır. Bir süreçte zaten akan bir mantık, yani bir iş parçacığı vardır; bu tek iş parçacıklı (single-threaded) süreçtir. Süreci çoğaltmak yerine yalnız içindeki iş parçacığını çoğaltırız. Böylece kod, veri ve dosyalar yeniden oluşturulmaz, paylaşılır; her iş parçacığı için yalnız ayrı yazmaç takımı ve ayrı yığın oluşturulur.

Ancak bu mantıksal bir yapıdır ve işletim sisteminde bir karşılığının, buna uygun bir gerçeklemenin olması gerekir. Bunun için çekirdek düzeyinde iş parçacıkları oluşturulur ve kullanıcı düzeyindeki iş parçacıklarıyla nasıl eşlendiklerine bakılır.

### 6.3 Motivasyon ve Çok İş Parçacıklı Sunucu

Amaç bir işi daha etkin, daha hızlı, daha kolay yapmaktır. Bir grup sürecin kendi arasında yapacağı iş, çok sayıda süreç ve aralarındaki bağlam değişimlerinin (context switch) yükü yerine daha hafif bir yapı üzerinde halledilmeye çalışılır.

Hocanın en basit örneği bir sunucudur (web, FTP, işlem sunucusu ya da herhangi biri). Bir istek gelir. Ya önceden bir grup süreç yaratılır ve gelen istek havuzdaki birine verilir, ya da istek geldiğinde bir süreç yaratılıp isteğe atanır. Bu yapıda "ne kadar çok istemci, o kadar çok süreç, o kadar çok problem" olur ve performans düşer. Slayttaki çok iş parçacıklı sunucu mimarisinde (ekrandan, 01:10:00):

1. İstemci sunucuya istek gönderir.
2. Sunucu isteği karşılamak için yeni bir iş parçacığı yaratır.
3. Sunucu yeni istemci isteklerini dinlemeye devam eder.

Uygulamada çoğunlukla çok süreç ile çok iş parçacığı birlikte kullanılır. Neden? İş parçacıklarının nasıl davranacağı alttaki gerçeklemeye bağlıdır. Örneğin kullanıcı düzeyinde 100 iş parçacığı olsun, ama işletim sistemindeki gerçekleme bunların hepsini aşağıda tek bir çekirdek iş parçacığına eşlemiş olsun. O iş parçacıklarından biri bloklanınca alttaki iş parçacığı da bloklanır. Bunun yerine birden çok süreç ve her sürecin içinde birden çok iş parçacığı kullanılırsa hem yalıtım (izolasyon) sağlanır hem de yapı daha ölçeklenebilir olur.

### 6.4 Faydalar

- **Yanıt verebilirlik (responsiveness):** Motivasyon her zaman yanıt verebilirliği artırmaktır.
- **Kaynak paylaşımı:** Bir sürecin iş parçacıkları birçok veriye ortak erişir. Açıkça bir IPC yöntemi kurmaya çoğu zaman gerek kalmaz, ama senkronizasyon yine uğraşılması gereken bir konudur.
- **Ekonomi:** Daha az kaynak kullanıldığı için iş parçacıkları daha hızlı yaratılır. İş parçacıkları arasında geçişte süreçteki gibi tam bir bağlam değişimi yapılmaz.
- **Ölçeklenebilirlik:** Aynı kaynak miktarıyla daha çok ölçeklenilebilir. Ama ölçeklenebilirlik yalnız bellekle ilgili değildir: çok işlemcili bir sistemde çok süreçli olmak avantaj sağlar. Bu yüzden sunucu örneğinde çok süreç ve çok iş parçacığı birlikte tercih edilir.

## 7. Çok Çekirdekli Programlama ve Amdahl Yasası

### 7.1 Zorluklar

Slayta göre (ekrandan, 01:15:00) çok çekirdekli ya da çok işlemcili sistemler programcıları zorlar. Zorluklar:

- Etkinlikleri bölme (dividing activities)
- Denge (balance)
- Veri bölme (data splitting)
- Veri bağımlılığı (data dependency)
- Test ve hata ayıklama (testing and debugging)

Hoca bu sistemlerin bir yandan çok güzel, öbür yandan çok problemli olduğunu söyledi: olası bütün problemleri öngörmek ve çözmek zordur; aynı durumu (case) yeniden üretmek her zaman kolay değildir, bu da test ve hata ayıklamayı zorlaştırır. Bazı işler doğası gereği bölünemeyebilir. Bölünen parçaların yükü de dengeli olmalıdır: işi ikiye bölüp bir parçası kısa sürede biterken diğeri sürekli çalışıyorsa kazanç beklenenden az olur.

### 7.2 Paralellik ve Eşzamanlılık

- **Paralellik (parallelism):** Bir sistemin aynı anda birden fazla görevi gerçekten yapabilmesidir.
- **Eşzamanlılık (concurrency):** Birden fazla görevin ilerlemesini destekler. Hocanın kaba tabiriyle "-mış gibi"dir. Tek işlemcili ya da tek çekirdekli sistemlerde zamanlayıcı, zaman paylaşımıyla (time sharing) görevlerin zamanını paylaştırır; aynı anda değil, ama hepsi biraz biraz ilerler.

Tek çekirdekte T1, T2, T3, T4 sırayla dönerek çalışır; bu yalnız eşzamanlılıktır. Çok çekirdekli bir sistemde ise örneğin çekirdek 1'de T1 ve T3 dönerek çalışırken çekirdek 2'de aynı anda T2 ve T4 çalışır. Çekirdek 1'deki T1 ile çekirdek 2'deki T2 aynı anda çalıştığı için burada paralellikten söz edilir.

Paralellik yaratmanın iki yolu vardır: görev paralelliği (task parallelism) ve veri paralelliği (data parallelism).

### 7.3 Önbellek ve Çekirdek Değişimi

Hoca çok çekirdekli yönetimin bir zorluğuna dikkat çekti. İşlemcide süreç ya da iş parçacığının çalışmasını hızlandıran mekanizma önbellektir (cache). Bir iş parçacığı çalışırken önbelleği kendi erişimleriyle doldurur. Bu iş parçacığı başka bir çekirdeğe ya da işlemciye taşınırsa önbellekteki bilgileri geride kalır ve performans düşer. Ayrıca işlemcide L1, L2, L3 önbellekleri vardır; bazılarına çekirdekler ortak erişir, bazıları çekirdeğe özeldir. Yeni çekirdeğin eski önbellekteki bilgilere erişimi olabilir de olmayabilir de; olsa bile daha yavaş olur. Bu, işletim sisteminin yönetimini zorlaştırır.

### 7.4 Amdahl Yasası

Amdahl yasası, hem seri hem paralel bileşeni olan bir uygulamaya çekirdek eklemenin sağlayacağı en yüksek kazancı verir (ekrandan, 01:20:00). $S$ seri (paralelleştirilemeyen) kısım, $N$ işlemci çekirdeği sayısıdır:

$$\text{speedup} \le \frac{1}{S + \dfrac{1-S}{N}}$$

**Örnek (slayttan):** Uygulama %75 paralel, %25 seri olsun ($S = 0{,}25$).

- Verilen: $S = 0{,}25$, $1 - S = 0{,}75$, $N = 2$.
- İşlem: $\dfrac{1}{0{,}25 + 0{,}75/2} = \dfrac{1}{0{,}25 + 0{,}375} = \dfrac{1}{0{,}625}$.
- Sonuç: $1{,}6$ kat hızlanma. Çekirdek sayısı iki katına çıktığı halde hızlanma 2 kat değil, 1,6 kattır.

> **Ders sonrası not:** Hoca bir yerde "işlemci sayısını 2'den 1'e çıkarttığınızda" dedi, hemen ardından "1'den 2'ye" diye düzeltti. Doğrusu 1 çekirdekten 2 çekirdeğe geçiştir.

Hoca çekirdek sayısı arttıkça kazancın her seferinde azalacağını ve bir değere kilitleneceğini söyledi. Slayta göre $N$ sonsuza giderken hızlanma $1/S$'ye yaklaşır; bu örnekte $1/0{,}25 = 4$'tür. Uygulamanın seri kısmı, çekirdek eklemekle elde edilen kazanç üzerinde orantısız bir etkiye sahiptir.

## 8. Çoklu İş Parçacığı Modelleri

Farklı sistemlerde farklı iş parçacığı kütüphaneleri vardır; bu derste POSIX iş parçacıkları (Pthreads) kullanılacaktır. Günümüzün modern işletim sistemlerinin (macOS, Windows, Linux) neredeyse hepsi iş parçacıklarını hem çekirdek tarafında hem kullanıcı tarafında destekler. Kullanıcı tarafındaki yönetim kütüphaneler üzerinden yapılır: POSIX, Windows ve Java iş parçacıkları. Hem kullanıcı düzeyinde hem çekirdek düzeyinde iş parçacığı olduğu için bunların birbirine eşlenmesi gerekir. Üç yaklaşım vardır.

### 8.1 Çoktan-Bire (Many-to-One)

Birçok kullanıcı iş parçacığı tek bir çekirdek iş parçacığına eşlenir. İş parçacıklarından biri bloklayan bir iş yaparsa (örneğin bir G/Ç), alttaki tek çekirdek iş parçacığı da bloklanır ve diğerleri bir şey yapabilecek durumda olsa bile çalışamaz. Bu yüzden etkin bir yapı değildir. Hâlâ kullanan vardır, ama yaygın değildir.

### 8.2 Birden-Bire (One-to-One)

Her kullanıcı iş parçacığı bir çekirdek iş parçacığına eşlenir. Eşzamanlılık açısından çok rahatlatır: aynı anda çalıştırılabilecek iş parçacığı sayısı artar. Sıkıntısı, her kullanıcı iş parçacığı için bir çekirdek iş parçacığı oluşturulmasıdır; bir yerden sonra ek yük (overhead) oluşur ve kaynak tüketimi artar. Bu yüzden süreç başına iş parçacığı sayısı genellikle sınırlandırılır. Hoca bu modeli Windows ve Linux'un kullandığını söyledi.

### 8.3 Çoktan-Çoğa (Many-to-Many)

Birden çok kullanıcı iş parçacığı birden çok çekirdek iş parçacığına eşlenir. Bunun güzelliği etkinliğidir. Çoktan-bire modelde bir kullanıcı iş parçacığı bloklanınca her şey takılıyordu. Çoktan-çoğa modelde örneğin 4 kullanıcı iş parçacığı 3 çekirdek iş parçacığına eşlenmiş olsun. Bir kullanıcı iş parçacığı bloklayan bir iş yapınca aşağıdaki çekirdek iş parçacıklarından biri bloklanır, ama kalanlar diğer iş parçacıklarına çalışmaya devam etme şansı verir.

### 8.4 İki Düzeyli Model (Two-Level)

Çoktan-çoğa model kaynak kullanımı ve bloklanmanın önlenmesi açısından iyi bir çözümdür. Ancak aşağıdaki çekirdek iş parçacığı sayısı yukarıdaki kullanıcı iş parçacığı sayısından doğası gereği az olacağı için kaynak paylaşımı, yani CPU zamanlaması açısından sıkıntılar çıkar. Özel, acil, önemli işlerin olduğu yerlerde daha etkin bir şey isteniyorsa o işler için birden-bire eşleme yapılabilir. Bu hibrit yapıya iki düzeyli model denir (ekrandan, 01:25:00): M:M'ye benzer, ama bir kullanıcı iş parçacığının bir çekirdek iş parçacığına bağlanmasına (bound) izin verir. Slayttaki çizimde dört kullanıcı iş parçacığı üç çekirdek iş parçacığına çoktan-çoğa eşlenmiş, beşinci kullanıcı iş parçacığı ise ayrı bir çekirdek iş parçacığına doğrudan bağlanmıştır. Slayttaki örnekler: IRIX, HP-UX, Tru64 UNIX, Solaris 8 ve öncesi.

## 9. İş Parçacığı Kütüphaneleri: Pthreads, Windows ve Java

### 9.1 POSIX Bir Standarttır

Hoca önemli bir ayrım yaptı: POSIX bir gerçekleme değil, bir belirtim (specification), yani bir standarttır. C'deki ANSI standardı gibi düşünülebilir. Standart "bu böyle olacak, şu şöyle olmalı" der, ama bazı yerleri açık uçlu bırakır. Bu açık yerlerin davranışı, standarda göre yazılmış kütüphaneye aittir. Kütüphaneyi yazan, diğer fonksiyonları yerine getirmek için o işi bir biçimde ya da başka bir biçimde yapmayı uygun görmüş olabilir. Bu yüzden aynı standardın farklı gerçeklemelerinde davranış farkları görülebilir.

### 9.2 Pthreads Örneği

Pthreads kütüphanesini kullanmak için `pthread.h` başlık dosyası eklenmeli, derlemede de Pthreads kütüphanesinin bağlanacağı belirtilmelidir (örneğin `-lpthread`). Bir iş parçacığı oluşturulurken çalıştıracağı kod bir fonksiyon işaretçisi olarak verilir; bu yüzden iş parçacığının yapacağı her şey bir fonksiyonda (örnekte `runner`) tanımlanır.

Slayttaki kodun ana kısmı (ekrandan, 01:30:00):

```c
/* get the default attributes */
pthread_attr_init(&attr);
/* create the thread */
pthread_create(&tid, &attr, runner, argv[1]);
/* wait for the thread to exit */
pthread_join(tid, NULL);

printf("sum = %d\n", sum);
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

- **`&tid`:** Yaratılan iş parçacığının kimliği bu adrese yazılır; bu yüzden adres olarak verilir.
- **`&attr`:** İş parçacığının öznitelikleri. Varsayılan değil de kendi belirlediğimiz özellikler isteniyorsa (örneğin detached değil joinable olması) bununla verilir.
- **`runner`:** Çalıştırılacak iş, yani başlangıç fonksiyonu.
- **`argv[1]`:** Fonksiyona aktarılan tek parametre.

Tek parametre kısıtlı görünebilir, ama kütüphane bunu bir `void *` olarak tanımlayarak her tür veriyi aktarmanın yolunu açmıştır: farklı tipte ve boyutta veri bir işaretçiyle aktarılır, fonksiyon içinde uygun tipe dönüştürülerek (cast) kullanılır. Örnekte aktarılan, programa verilen komut satırı argümanının birincisidir. `runner` bunu `atoi` ile tamsayıya çevirir ve 1'den bu üst sınıra kadar sayıları global `sum` değişkenine toplar.

İş parçacığı işini bitirince sonlandırılmalıdır. Fonksiyonun sonunda `pthread_exit(0)` yalnız içinde bulunulan iş parçacığını sonlandırır.

> **Hocanın vurgusu:** Çok iş parçacıklı bir yapıda tek başına `exit` sistem çağrısıyla oynanmaz. `exit` bütün süreci sonlandırır.

### 9.3 Joinable ve Detached

Yaratılan iş parçacığının ürettiği sonuç merak ediliyor olabilir ya da başka bir işe başlamak için onun bitmesi gerekebilir. Bu ve benzeri durumlar için iş parçacıkları joinable yapılır. `pthread_join` bloklayan bir çağrıdır; ilgili iş parçacığının bitmesini, yani sonucunu beklemeyi sağlar. Öznitelik detached olarak belirlenmişse iş parçacığı beklenmez; hocanın tabiriyle "saldım çayıra" usulü çalıştırılır. Çalışılan ortama göre varsayılan davranış detached ya da joinable olabilir; buna bakmak gerekir.

### 9.4 Windows ve Java İş Parçacıkları

Aynı uygulama Windows iş parçacığı kütüphanesiyle de yazılabilir ve yapı oldukça benzerdir. Adlar, parametrelerin sayısı ve yeri değişir, mantık değişmez. Örneğin `pthread_create` yerine `CreateThread` çağrılır; iş parçacığı tanıtıcısı (handle) parametre olarak değil, dönüş değeri olarak alınır. Java'da iş parçacığı ya `Thread` sınıfını genişleterek (extend) ya da `Runnable` arayüzünü gerçekleyerek oluşturulur.

## 10. Örtük İş Parçacığı

Slayta göre (ekrandan, 01:35:00) iş parçacığı sayısı arttıkça açık (explicit) iş parçacıklarıyla program doğruluğunu sağlamak zorlaştığı için örtük iş parçacığı (implicit threading) yaygınlaşmaktadır. İş parçacıklarının oluşturulması ve yönetimi programcı yerine derleyiciler ve çalışma zamanı kütüphaneleri tarafından yapılır. İncelenen üç yöntem: thread pool, OpenMP, Grand Central Dispatch. Diğerleri: Microsoft Threading Building Blocks (TBB) ve `java.util.concurrent` paketi.

Hocanın açıklaması: Açık yaklaşımda programcı "kodun burasında şu iş parçacığı çalışacak, şöyle olacak" diye her şeyi belirler. Bütün hakimiyetin geliştiricide olduğu bu yapı güçlüdür, ama zorlukları vardır. Daha az deneyimli geliştiriciler ya da uygulamanın asıl mantığına odaklanmak isteyenler için iş örtük yapılabilir. Örneğin Grand Central Dispatch'te bir blok süslü parantezlerle tanımlanır ve bu bloğun eşzamanlı çalışabileceği belirtilir; gerisini sistem çok iş parçacıklı olarak oluşturur.

## 11. İş Parçacığı Sorunları

Slayttaki başlıklar (ekrandan, 01:40:00): `fork()` ve `exec()` sistem çağrılarının anlamı, sinyal işleme (senkron ve asenkron), hedef iş parçacığının iptali (asenkron ya da ertelenmiş), iş parçacığına özel bellek (thread-local storage), zamanlayıcı etkinleştirmeleri (scheduler activations). Hoca bunların işletim sistemi tarafında karar verilmesi ve gerçeklemede dikkat edilmesi gereken konular olduğunu söyledi.

### 11.1 fork() ve exec()

Bir süreçte beş iş parçacığı olsun ve bunlardan biri `fork` çağırsın. Yeni oluşan süreçte beş iş parçacığı mı olacak, bir tane mi; bir tane olacaksa hangisi, çağrıyı yapan mı? UNIX'te bu yüzden `fork`'un iki farklı versiyonu vardır; hangi davranış isteniyorsa o kullanılır.

Benzer biçimde, birden çok iş parçacığı olan bir süreçteki bir iş parçacığı `exec` çağırırsa ne olur? `exec`, ilgili programı ikincil bellekten alıp süreçteki kod bölümünün üzerine yazar ve süreç yoluna devam eder. <!-- BELİRSİZ: Hocanın bu sorunun cevabı için söylediği cümle altyazıda bozuk. -->

> **Ek bilgi (derste anlatılmadı):** Kitaba göre bir iş parçacığı `exec` çağırırsa parametrede verilen program bütün süreci, yani bütün iş parçacıklarını değiştirir. Bu yüzden `fork` hemen ardından `exec` çağrılacaksa yalnız çağıran iş parçacığını kopyalayan versiyon yeterlidir.

### 11.2 Sinyal İşleme

Sinyaller, kaba tabirle, bir süreci bir olay hakkında haberdar etmek için kullanılır. Hoca bunları eskiden sosyal medyadaki "dürtme" özelliğine benzetti: büyük veri aktarımı yapılmaz, yalnız beklenen bir olayın, durumun oluştuğu haber verilir. Konsolda çalışan bir programda `Ctrl+C`'ye basmak ya da pencere ortamında kapatma düğmesine tıklamak, bir sinyalin oluşturulup sürece iletilmesidir. Süreçte bunlara karşılık gelen sinyal işleyicileri (signal handler) vardır.

Kullanım örnekleri: `Ctrl+C` kesme (interrupt) için, durdurma (stop) sinyali benzer amaçla kullanılır. `SIGUSR1` ve `SIGUSR2` gibi kullanıcı sinyalleri ise süreçlerin büyük haberleşme mekanizmaları kurmadan birbirini yoklaması, ayakta olup olmadığını bildirmesi için kullanılabilir. Varsayılan sinyal işleyicilerinin hepsi geçersiz kılınabilir (override).

Çok iş parçacıklı bir süreçte sorun, gelen sinyalin hangi iş parçacığına iletileceğidir. Seçenekler kütüphane gerçeklemesinde göz önüne alınır:

- Sinyal, sürecin bütün iş parçacıklarına iletilebilir. 10 iş parçacığının hepsinin aynı işi yapması çoğu zaman bir sıkıntının habercisidir; sinyal işleyicisi 10 kez çalışır. Bazı şeyleri kolaylaştırsa da çok kötü bir çözümdür.
- Sinyal yalnız belirli bir iş parçacığına iletilebilir ya da süreçteki bir iş parçacığı bütün sinyalleri almakla görevlendirilebilir. Bu da ayrı bir mekanizma gerektirir.

<!-- BELİRSİZ: Hocanın seçenekleri sıraladığı kısım (01:43:00-01:44:20) altyazıda kısmen bozuk; liste slayttaki genel bilgiye göre özetlendi. -->

Sinyalin ne için kullanıldığı da hangi iş parçacığına gideceğini etkiler.

### 11.3 İş Parçacığı İptali

Slayta göre (ekrandan, 01:45:00) iş parçacığı iptali, bir iş parçacığını işi bitmeden sonlandırmaktır; iptal edilecek iş parçacığına hedef iş parçacığı (target thread) denir. İki genel yaklaşım vardır:

- **Asenkron iptal (asynchronous cancellation):** Hedef iş parçacığını hemen sonlandırır.
- **Ertelenmiş iptal (deferred cancellation):** Hedef iş parçacığının iptal edilip edilmeyeceğini belli aralıklarla kendisinin denetlemesine izin verir.

Slayttaki Pthreads kodu:

```c
pthread_t tid;

/* create the thread */
pthread_create(&tid, 0, worker, NULL);

. . .

/* cancel the thread */
pthread_cancel(tid);
```

`pthread_create` ile yaratılan iş parçacığı, kimliği kullanılarak `pthread_cancel` ile iptal edilmeye çalışılabilir. POSIX/Linux tarafında iptalin sonucu iş parçacığının o anki durumuna bağlıdır. Mod ertelenmiş ya da asenkron olabilir ve bu durumda durum (state) iptale izin verir. Ama iptal tamamen kapatılmış (off) da olabilir; durum disabled'dır ve iş parçacığı hiçbir şekilde sonlandırılamayabilir.

Ertelenmiş modda iş parçacığının içinde belirli bir iptal noktası (cancellation point) bulunmalıdır; iptal ancak iş parçacığı bu noktaya ulaştığında gerçekleşir. Bunun nedeni şudur: iş parçacığı başka iş parçacıklarıyla ortak veri ve kaynak kullanır. Bu kaynakları güvenceye aldığı, bozulmadıklarından emin olduğu anlara ulaşması gerekir. Yapılan işin hassasiyetine göre böyle bir duruma ihtiyaç duyulabilir. Asenkron modda ise iptal doğrudan uygulanır.

### 11.4 İş Parçacığına Özel Bellek (Thread-Local Storage)

Hoca bunun yerel değişkenlerle karıştırılmaması gerektiğini söyledi. Bir iş parçacığı sürecin içindeki her şeye erişebilir; global değişkenlerde sorun yoktur. Kendi yerel değişkenleri de olur, ama bunlar o fonksiyon çalışıp bitince yok olur. Bir fonksiyon çağrısındaki bir değerin sabit kalması istendiğinde C'de `static` kullanılır; thread-local storage buna benzer bir yapıdır. İş parçacığı tekrar başladığında ya da devam ettiğinde bir bağlam bilgisinin elinde olmasını sağlar. Genellikle iş parçacıklarının oluşturulması ve yönetiminde söz sahibi olunmayan durumlarda, yani örtük iş parçacıklarında kullanılır.

### 11.5 Zamanlayıcı Etkinleştirmeleri

Slayta göre (ekrandan, 01:50:00):

- Hem M:M hem iki düzeyli modeller, uygulamaya ayrılan çekirdek iş parçacığı sayısını uygun düzeyde tutmak için iletişim gerektirir.
- Tipik olarak kullanıcı ve çekirdek iş parçacıkları arasında bir ara veri yapısı kullanılır: hafif süreç (LWP, lightweight process).
  - Sürecin kullanıcı iş parçacığını üzerinde çalıştırmak üzere zamanlayabileceği sanal bir işlemci gibi görünür.
  - Her LWP bir çekirdek iş parçacığına bağlıdır.
  - Kaç LWP oluşturulmalı?
- Zamanlayıcı etkinleştirmeleri upcall sağlar: çekirdekten iş parçacığı kütüphanesindeki upcall işleyicisine (upcall handler) bir iletişim mekanizması.
- Bu iletişim uygulamanın doğru sayıda çekirdek iş parçacığını korumasını sağlar.

Hocanın açıklaması: Çoktan-bire ve birden-bire modellerde eşleme konusunda büyük bir sıkıntı yoktur. Çoktan-çoğa ya da iki düzeyli modellerde ise alttaki çekirdek iş parçacığının yukarıdaki hangi kullanıcı iş parçacığını çalıştıracağının belirlenmesi gerekir. Bunun yukarıdaki iş parçacığı kütüphanesine bildirilmesi gerekir; bu bildirim upcall ile yapılır. Kütüphane bir yandan oluşan kullanıcı iş parçacıklarını hangi çekirdek iş parçacıklarına bağlayacağını, öbür yandan alttaki çekirdek iş parçacığının o an hangi iş parçacığını çalıştıracağını bilmelidir. Bunlar ilerleyen dönemde CPU zamanlama tarafında daha ayrıntılı konuşulacak.

Bölümün sonundaki işletim sistemi örneklerine (Windows ve Linux iş parçacıkları) girilmedi. Linux tarafı uygulamada görülecek; Windows tarafına öğrencilerin kendilerinin bakması istendi.

## Örnek Sorular

**Soru 1 (derste sözlü, 00:13:52):** Sınırlı tampon üretici-tüketici kodunda gördüğünüz en büyük problem nedir?

> **Çözüm (derste verildi):** Sorun `while (true)` değildir. Paylaşılan `buffer`, `in` ve `out` üzerindeki işlemler atomik değildir. Üretici `buffer[in]`'e yazıp `in`'i artırmadan kesilirse tüketici veriyi görmez; indis önce artırılırsa tüketici eski bir veriyi okuyabilir. Tüketici tarafında da aynı sorun vardır. Çözüm senkronizasyon gerektirir.

**Soru 2 (ekrandan, 00:25:00 ve derste sözlü, 00:24:17):** Bir bağlantı ikiden çok süreçle ilişkilendirilebilir mi? Örneğin bir boru üç süreçle kullanılabilir mi? Bağlantı tek yönlü mü, çift yönlü mü?

> **Çözüm (derste verildi):** Sıradan boru tek yönlüdür; iki yönlü haberleşme için iki boru gerekir. Bir boru teknik olarak üç süreçle ilişkilendirilebilir (bir yazan, iki okuyan), ama okunan veri borudan çıktığı için iki okuyucu aynı veriyi alamaz; doğru kullanımı pek mümkün değildir. Dolaylı iletişimde (posta kutusu) ise bir bağlantı birçok süreçle ilişkilendirilebilir.

**Soru 3 (derste sözlü, 00:31:43):** P1, P2 ve P3 aynı posta kutusu A'yı paylaşıyor. P1 bir mesaj gönderiyor. Mesajı kim alır? İşletim sistemini tasarlayan siz olsaydınız hangi seçenekler vardı, hangisi daha kolay?

> **Çözüm (derste verildi):** (a) Bir bağlantıyı en çok iki süreçle sınırlamak (P1-P2 ve P1-P3 için iki ayrı posta kutusu); (b) aynı anda yalnız bir sürecin `receive` yapmasına izin vermek; (c) alıcıyı sistemin seçmesi ve göndericiye kimin aldığını bildirmesi. (a) gerçeklemesi en kolay olanıdır; (c) hem sistemi hem göndericiyi en çok zorlayandır.

**Soru 4 (ekrandan, 01:20:00):** %75'i paralel, %25'i seri olan bir uygulamada 1 çekirdekten 2 çekirdeğe geçişte en fazla hızlanma nedir? Çekirdek sayısı 3'e çıkarsa ne olur? Çekirdek sayısı sonsuza giderse sınır nedir?

> **Çözüm:** 2 çekirdek için slayttaki sonuç $1/(0{,}25 + 0{,}75/2) = 1{,}6$'dır. Hoca 3 çekirdek için sayısal sonucu söylemedi, yalnız artışın gittikçe azalacağını belirtti.

> **Çözüm (derste verilmedi):** $N = 3$ için $1/(0{,}25 + 0{,}75/3) = 1/0{,}5 = 2{,}0$. $N \to \infty$ için $1/S = 4$. Sonuçlar python ile doğrulandı.

**Soru 5 (derste sözlü, 01:37:45):** Beş iş parçacığı olan bir süreçte iş parçacıklarından biri `fork` çağırırsa yeni süreçte kaç iş parçacığı olur?

> **Çözüm (derste verildi):** Bu bir tasarım kararıdır; yeni süreçte bütün iş parçacıkları da yalnız çağıran iş parçacığı da kopyalanabilir. UNIX'te bu yüzden `fork`'un iki versiyonu vardır ve hangi davranış isteniyorsa o kullanılır.

## Dersin Toparlaması

Dersin ilk yarısında süreçler arası iletişim tamamlandı. Paylaşımlı bellek ve mesaj geçirme modelleri karşılaştırıldı; üretici-tüketici problemi dairesel sınırlı tamponla incelendi ve paylaşılan indislerin atomik olmayan güncellenmesinin yol açtığı sorunlar senkronizasyon konusuna bağlandı. Mesaj geçirmenin tasarım kararları (bağlantı, doğrudan/dolaylı iletişim, bloklama, tamponlama) ele alındı, ardından POSIX paylaşımlı bellek, soketler, sıradan borular ve adlı borular örnek olarak görüldü.

İkinci yarıda iş parçacıklarına geçildi. İş parçacıklarının faydaları, çok çekirdekli programlamanın zorlukları, paralellik ile eşzamanlılık farkı ve Amdahl yasası işlendi. Kullanıcı ve çekirdek iş parçacıklarının eşlenme modelleri, Pthreads ile iş parçacığı oluşturma ve bekleme, örtük iş parçacığı ve iş parçacığı sorunları (`fork`/`exec`, sinyaller, iptal, thread-local storage, zamanlayıcı etkinleştirmeleri) anlatıldı. Hoca zamanlayıcı etkinleştirmelerinin ayrıntısının CPU zamanlama konusunda, IPC mekanizmalarının uygulamalarının ise laboratuvarda ele alınacağını söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
