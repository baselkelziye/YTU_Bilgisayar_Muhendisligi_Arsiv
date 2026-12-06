# Ders 5 Genişletilmiş Notu: İşletim Sistemi Yapıları ve Süreçler

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Kaldığımız Yer
- 2. Basit Yapı: MS-DOS
- 3. Basit Olmayan Yapı: UNIX ve Monolitik Çekirdek
- 4. Katmanlı Yaklaşım
- 5. Mikroçekirdek
- 6. Yüklenebilir Çekirdek Modülleri ve Hibrit Sistemler
- 7. Süreç Kavramı
- 8. Süreç Durumları
- 9. Süreç Denetim Bloğu ve Bağlam Değiştirme
- 10. İş Parçacıklarına Kısa Bir Bakış
- 11. Süreç Zamanlama: Kuyruklar
- 12. Zamanlayıcı Türleri
- 13. Mobil Sistemlerde Çoklu Görev
- 14. Bağlam Değiştirmenin Maliyeti
- 15. Süreç Oluşturma: fork, exec, wait
- 16. fork Örnekleri
- 17. Süreç Sonlandırma, Zombi ve Öksüz Süreçler
- Örnek Sorular
- Dersin Toparlaması

## 1. Kaldığımız Yer

Ders Zoom üzerinden yapıldı ve Silberschatz, Galvin ve Gagne'nin "Operating System Concepts" kitabının 9. baskı slaytları kullanıldı. Hoca önceki derste nerede kalındığını tam not etmediği için 2. bölümün 36. slaytından, yani işletim sistemi yapılarının ilk örneği olan MS-DOS'tan başladı. Bir kısmı daha önce anlatıldıysa tekrar yapılmış olacağını söyledi. Dersin ilk yarısında 2. bölümün sonu (işletim sistemi yapıları), ikinci yarısında 3. bölüm (süreçler) işlendi.

## 2. Basit Yapı: MS-DOS

MS-DOS (aslında bütün DOS'lar için düşünülebilir, MS yalnız Microsoft sürümüdür) en az yerde en çok işlevi sunmak için yazılmıştır. Modüllere ayrılmamıştır. Belli bir yapısı vardır ama arayüzleri ve işlev seviyeleri iyi ayrılmamıştır (ekrandan, 00:05:00).

Slayttaki çizim aşağıdan yukarı şu katmanları gösterir:

```text
application program          (uygulama programı)
resident system program      (yerleşik sistem programı)
MS-DOS device drivers        (MS-DOS aygıt sürücüleri)
ROM BIOS device drivers      (ROM BIOS aygıt sürücüleri)
```

Dıştan bakınca katmanlı (layered) bir yapı gibi görünür. Fakat katmanlı bir yapıdan beklenen, bilgisayar ağlarındaki katmanlarda olduğu gibi her katmanın yalnız bir alt katmanından servis almasıdır; birkaç katman birden aşağı inilmemelidir. Çizimin sağ tarafındaki oklar ise uygulama programından ve yerleşik sistem programından doğrudan BIOS aygıt sürücülerine iner.

Hoca bunun neden var olduğunu CD-ROM örneğiyle anlattı. BIOS (Basic Input Output System) bilgisayarın temel giriş-çıkış desteğini verir; örneğin sabit disk için her türlü desteği sağlıyordu. CD-ROM sonradan çıkmış bir teknolojiydi. Onu kullanabilmek için BIOS sürücüsünün temelini kullanan, onun üstüne yazılmış bir MS-DOS sürücüsü gerekiyordu. Bu kısım sorunsuzdur: BIOS servisini kullanarak yazılmış düzgün bir sürücüdür. Ancak sistem öyle tasarlanmıştı ki, bir cihazın MS-DOS sürücüsü yoksa uygulama programı ya da yerleşik sistem programı doğrudan BIOS sürücülerine erişip kendi sürücüsünü yazabiliyor ya da cihazı doğrudan kullanabiliyordu. Yani ne yalıtım ne de görev tanımı vardı.

## 3. Basit Olmayan Yapı: UNIX ve Monolitik Çekirdek

Özgün UNIX, donanımın sunduğu imkânlarla sınırlı olduğu için sınırlı bir yapılandırmaya sahipti. İki ayrılabilir parçadan oluşur (ekrandan, 00:25:00):

- Sistem programları (systems programs).
- Çekirdek (kernel): sistem çağrısı arayüzünün altında, fiziksel donanımın üstünde kalan her şey. Dosya sistemini, CPU zamanlamasını, bellek yönetimini ve diğer işletim sistemi işlevlerini sağlar; tek bir seviyede çok sayıda işlev bulunur.

Hoca bu yapıyı "şişman bir katmanı ortaya yerleştirip üstüne sembolik katmanlar koymak" diye tarif etti. Belli açılardan yine katmanlı bir yaklaşımdır ama katı ve net bir katman yapısı yoktur. Pek çok şey çekirdeğin içine gömülmüştür, yani monolitik (tek parça) bir yapı vardır; yalnız bazı servisler sistem programı olarak üste aktarılmıştır.

### 3.1 Monolitik yapının artısı ve eksisi

Dezavantajı, gerçeklemenin ve hata ayıklamanın zor olmasıdır. Koskocaman bir blok içinde hata aramak, küçük parçalardan oluşan bir sistemde hata aramaktan çok daha zordur.

Hoca öğrencilere bu yapının bir avantajı olup olmadığını sordu; cevap gelmeyince kendisi cevapladı. Monolitik yapı parçalara bölünürse parçalar arasında haberleşme için yeni arayüzler ve yapılar gerekir. Bileşenlerin nerede gerçeklendiğine bağlı olarak bilgi aktarılırken kullanıcı alanı (user space) ile çekirdek alanı (kernel space) arasında geçiş gerekebilir ya da araya mesajlaşma arayüzleri koymak gerekebilir. Bu da sistemi yavaşlatır. Monolitik yapıda her şey bir arada olduğu için işler hızlı yürür. Kalan sorun, ihtiyaç duyulan ve duyulmayan pek çok şeyi bir arada barındıran büyük bir çekirdektir. İnsanlar bu yapıyı nasıl daha esnek hale getirebileceklerini düşünmüş ve aşağıdaki yaklaşımlar ortaya çıkmıştır.

## 4. Katmanlı Yaklaşım

İşletim sistemi katmanlara (seviyelere) bölünür ve her katman alt katmanların üzerine kurulur. En alttaki katman (katman 0) donanım, en üstteki (katman N) kullanıcı arayüzüdür. Katmanlar, her biri yalnız alt seviyedeki katmanların işlev ve servislerini kullanacak şekilde seçilir (ekrandan, 00:30:00). Slayttaki çizim iç içe halkalardır: merkezde katman 0 (donanım), dışa doğru katman 1, ..., en dışta katman N (kullanıcı arayüzü).

Hoca yine ağdaki OSI katmanlarını hatırlattı. Böyle bir yapı kurmak mümkündür ama her zaman kolay değildir, özellikle işlevler birbirinin içine girdiğinde. Verdiği örnek:

- İkincil belleğe (secondary storage) G/Ç yapan işlevler bir katmana konur. Sanal bellek (virtual memory) servisinin bu katmanın üstünde olması gerekir. Buraya kadar sorun yok.
- Depolamaya bir şey yazarken CPU zamanlamasıyla ilgili bilgi gerekir. O zaman CPU zamanlaması depolama katmanının da altına konur.
- Fakat CPU zamanlaması yaparken de sanal bellekle ilgili bilgiye ihtiyaç olabilir. Sanal bellek iki kat yukarıda, zamanlama iki kat aşağıdadır ve zamanlamanın yukarıdan servis alması gerekir. Yapı bozulur.

Bu yüzden hangi işlevin hangi katmana konacağı çok iyi düşünülmelidir ve bu işi karmaşıklaştırır. Uygulamada 8-10 katmanlı bir mimari görülmez; genelde 2-3 katmanlı, her katmanında birden fazla işlev bulunan yapılar kurulur.

> **Hocanın vurgusu:** Ne katmanlı yaklaşımda, ne mikroçekirdekte, ne de yüklenebilir modül yapısında "saf" bir işletim sistemi vardır. Çoğu zaman bunların birden fazlası bir arada kullanılır, yani hibrit yapılar gerçeklenir.

## 5. Mikroçekirdek

Mikroçekirdek yaklaşımı, UNIX'in monolitik yapısının iyice büyümesi üzerine, onu nasıl parçalayıp küçültebileceğimiz ve esnekleştirebileceğimiz sorusuna cevap olarak ortaya atılmıştır. İlk örneği Mach mikroçekirdeğidir; bugünkü Mac OS X'in temelleri de bu tarafa dayanır.

Çekirdekte işletim sisteminin yalnız en temel işlevleri gerçeklenir: CPU zamanlaması, bellek yönetimi ve süreçler arası haberleşme (inter-process communication). Bunun dışındaki her şey kullanıcı modunda ayrı uygulamalar olarak gerçeklenir. Dikkat edilmesi gereken nokta şudur: kullanıcı uygulaması da bu servisler de kullanıcı modunda olmasına rağmen birbirleriyle doğrudan konuşmazlar. Haberleşme çekirdek üzerinden mesaj aktarımıyla (message passing) yapılır.

Yapının temel sorunu da budur. Çekirdek küçüldüğü için belli açılardan verimli görünür. Ama hem çekirdekten dışarı çıkarılan modüllerin kendi aralarındaki, hem de kullanıcı uygulamasının bu servislerle olan her haberleşmesi çekirdek üzerinden mesajla döner. Yapılan çağrı ve mesaj sayısı çok fazladır; bu da zaman kaybı demektir.

## 6. Yüklenebilir Çekirdek Modülleri ve Hibrit Sistemler

### 6.1 Yüklenebilir çekirdek modülleri

Günümüzdeki modern işletim sistemlerinin çoğunda benimsenen yaklaşım yüklenebilir çekirdek modülleridir (loadable kernel modules):

- Her modül nesne yönelimli (object-oriented) bir yapıya sahiptir.
- Modüllerin birbiriyle konuşması için arayüzler tanımlıdır.
- Modüller ihtiyaç anında çekirdeğin bir parçası haline getirilir; yalnız gereken modül yüklenir.
- Modüller arasındaki bağımlılıklar tanımlı olduğu için, yüklenmek istenen modülün bağımlı olduğu başka modüller varsa onlar da otomatik olarak yüklenir.

En güzel örneklerinden biri Linux'tur.

### 6.2 Hibrit sistemler

Modern işletim sistemlerinin çoğu tek bir saf modele uymaz; performans, güvenlik ve kullanılabilirlik ihtiyaçları için birden fazla yaklaşımı birleştirir (ekrandan, 00:35:00):

- Linux ve Solaris çekirdekleri çekirdek adres alanında çalıştığı için monolitiktir, ayrıca işlevlerin dinamik yüklenmesi için modülerdir.
- Windows büyük ölçüde monolitiktir; farklı alt sistem kişilikleri (subsystem personalities) için mikroçekirdek tarzı bir kısmı vardır. Hoca, Windows çekirdeğinin mimarisi için kimisinin "yüklenebilir", kimisinin "mikro", kimisinin "monolitik" dediğini, aslında büyük ölçüde monolitik olduğunu ve belli bir kısmının yüklenebilir olduğunu söyledi.
- Apple Mac OS X hibrit ve katmanlıdır; Aqua kullanıcı arayüzü ve Cocoa programlama ortamı üstte, altta Mach mikroçekirdeği ile BSD UNIX parçalarından oluşan çekirdek, G/Ç kiti ve dinamik yüklenebilir modüller (kernel extensions) bulunur.

Hoca, bir işletim sisteminin iyi olabilmesi için yaşaması gerektiğini, yaşadığı sürece de sürekli evrildiğini hatırlattı ve Windows'u örnek verdi: Windows 95'ten sonra NT çıkarılırken mikroçekirdeğe geçildi. Mikroçekirdekte çağrı sayısı yönetilemeyince kullanıcı modundaki servisler çekirdek tarafına alındı; mesajlaşma azaldı ve performans düzeldi. XP'ye geçilirken çekirdek yine baştan değiştirildi.

> **Ders sonrası not:** Hoca NT'nin "Windows 95'ten sonra" çıkarıldığını söyledi. Windows NT'nin ilk sürümü (NT 3.1) büyük olasılıkla 1993'te, yani Windows 95'ten önce çıktı; NT ve 95 bir süre paralel iki ürün ailesi olarak sürdü. Servislerin çekirdeğe alınması da büyük olasılıkla NT 4.0 ile oldu.

## 7. Süreç Kavramı

3. bölümde süreç kavramı, süreç zamanlamanın ne anlama geldiği ve neye ihtiyaç duyduğu (zamanlama algoritmalarının kendisi değil), süreçler üzerindeki işlemler (oluşturma, sonlandırma) ve süreçler arası haberleşme konuşulacaktır. Süreçler arası haberleşme ve örnekleri bir sonraki derse kalacaktır.

### 7.1 Terimler

Farklı sistemlerde bugün süreç dediğimiz yapıya farklı adlar verilmiştir (ekrandan, 00:40:00):

- Batch (toplu iş) sistemlerinde iş (job).
- Zaman paylaşımlı sistemlerde kullanıcı programı (user program) ya da görev (task).

Kitap da hoca da job, task ve process terimlerini aynı anlamda kullanır. Hoca çoğu zaman "process" (süreç) diyeceğini söyledi.

### 7.2 Sürecin bölümleri

Süreç, çalışan bir programdır ve yürütülmesi sıralı (sequential) ilerler. Program normalde ikincil bellekte, diskte durur. Çalışabilmesi için programın kod bloğunun belleğe alınması ve işlemcinin programın başlangıç adresinden itibaren çalıştırmaya başlaması gerekir.

Ama süreç yalnız koddan ibaret değildir. Slayttaki bölümler (ekrandan, 00:40:00):

- **Text bölümü (text section):** Programın kodu.
- **Data bölümü (data section):** Global değişkenler.
- **Stack:** Geçici veriler; fonksiyon parametreleri, dönüş adresleri, yerel değişkenler. Hoca, bir fonksiyon çağrıldığında belli bir adrese atlandığını ve yanına parametreler verildiğini, bu geçici değerlerin tamamının stack üzerinden yönetildiğini anlattı.
- **Heap:** Çalışma anında dinamik olarak ayrılan bellek.
- **Anlık durum:** Program sayacı (program counter) ve işlemci yazmaçları. Bir süreç G/Ç yapınca ya da CPU kullanımına ara verince başka sürece geçileceği için sürecin o anki durumu takip edilebilmelidir.

Sürecin bellekteki yerleşiminde 0'dan max'a giden bir adres alanı vardır: en altta text, onun üstünde data, onun üstünde heap ve en üstte stack. Heap ile stack arasında birbirine doğru uzanan oklar vardır. Bunun nedeni, ikisinin de çalışma sırasında boyutu değişen alanlar olmasıdır; bu yüzden üst üste bitişik konmaz, aralarında büyüyebilecekleri boşluk bırakılır.

### 7.3 Program ve süreç

Program pasif bir varlıktır, süreç aktiftir. Hoca bunu nesne yönelimli programlamadaki sınıf ile nesne ilişkisine benzetti: bir sınıftan `new` ile nesne oluşturulmadığı sürece sınıf yalnız kod üzerinde yazılı bir tanımdır. Program da diskte durur; grafik arayüzden tıklayarak, dokunarak ya da komut satırından komut girerek çalıştırılması gerekir.

Program ile süreç arasında şöyle bir ilişki vardır: bir program çalışmaya başladığında birden fazla süreç oluşturabilir; ama bir süreç herhangi bir anda yalnız bir programa aittir.

## 8. Süreç Durumları

Süreç çalışırken durumu (state) değişir. Durumlar işletim sistemine göre değişebilir; örneğin gerçek zamanlı bir işletim sistemi olmayı hedefleyen QNX'te farklı bir durum daha görülebilir. Ama temelde beş durum vardır (ekrandan, 00:45:00):

- **new:** Süreç oluşturuluyor.
- **running:** Komutları çalıştırılıyor.
- **waiting:** Süreç bir olayın gerçekleşmesini bekliyor.
- **ready:** Süreç bir işlemciye atanmayı bekliyor.
- **terminated:** Sürecin yürütülmesi bitti.

> **Ders sonrası not:** Hoca anlatırken önce new durumundan "waiting"e geçildiğini söyledi, birkaç dakika sonra (00:46:10 civarı) bunun yanlış olduğunu kendisi düzeltti. Doğrusu, yeni oluşturulan sürecin ready durumuna geçmesidir.

### 8.1 Durum geçişleri

Programı tıklayarak ya da komut satırından çalıştırmaya karar verdiğiniz an süreç oluşur ve new durumundadır; sisteme kabul edilmiştir (admitted). Hemen ardından ready durumuna geçer. Ready kuyruğunda kendisi gibi çalıştırılmayı bekleyen süreçler vardır. Zamanlayıcı bunlardan birini seçip CPU'yu ona verirse o süreç running olur.

Running durumundaki süreç:

- İşini başarıyla bitirip "ben çıkıyorum" derse (exit) terminated durumuna geçer.
- Bir G/Ç başlatırsa ya da sistem çağrısı yaparsa bir kesme oluşur, kontrol çekirdek moduna geçer ve süreç kenara alınır. G/Ç başlatıyorsa ilgili aygıtın bekleme kuyruğuna alınır ve waiting durumuna geçer. G/Ç bitince tekrar ready olur.
- Çalışırken bir kesme (interrupt) oluşursa işletim sistemi devreye girer. Süreç aslında çalışabilir durumdadır, bu yüzden ready kuyruğuna geri döner.

Slayttaki diyagram (ekrandan, 00:50:00):

| Kaynak durum | Hedef durum | Geçiş etiketi |
|---|---|---|
| new | ready | admitted |
| ready | running | scheduler dispatch |
| running | ready | interrupt |
| running | waiting | I/O or event wait |
| waiting | ready | I/O or event completion |
| running | terminated | exit |

### 8.2 Terminated durumu neden var?

Terminated, new gibi hızla geçilip gidilen bir durum değildir. Her süreç başka bir süreç tarafından oluşturulur. Oluşturan süreç, işi bir sürece devredip "bitirsin, bana rapor etsin" diye düşünebilir ya da "o kendi yoluna, ben kendi yoluma" diyebilir. Çoğu zaman ana süreç (parent), oluşturduğu sürecin sonucunu kontrol etmek ister. Bu yüzden süreç sonlandığında bellekteki alanı kalksa bile işletim sisteminin o süreçle ilgili tuttuğu yapılar ve veriler, ana süreç onu "biçene" (reap) kadar tutulmaya devam eder. Ana süreç bunu yapmazsa iş `init` sürecine kalır. Terminated durumu, sürecin bilgisinin birileri onu alana kadar saklandığı durumdur.

## 9. Süreç Denetim Bloğu ve Bağlam Değiştirme

### 9.1 PCB

İşletim sistemi süreçleri ready kuyruğundan running'e, oradan waiting'e taşırken her sürecin o anki durumunu takip edebilmelidir. Bunun için süreç denetim bloğu (process control block, PCB) kullanılır. İçinde şunlar bulunur:

- Her sürecin benzersiz kimliği (process ID).
- Ana süreç kimliği (parent process ID). Her süreci başka bir süreç oluşturur; oluşturan ana (parent), oluşturulan çocuk (child) süreçtir.
- Sürecin kullandığı kaynaklar: bellekte hangi alanları kullandığı, dosya sisteminde hangi dosyalara eriştiği, hangi aygıtlara ulaştığı.
- Çok kullanıcılı ortamda süreci hangi kullanıcının çalıştırdığı ve hangi limitlere ulaştığı.
- Yazmaçların ve program sayacının değerleri. Hoca bunu sürecin "fotoğrafını çekip kenara koymak" diye anlattı: süreç CPU'da çalışırken yazmaçları değiştirir; durdurulup sonra geri konabilmesi için bütün yazmaç değerleri ve nerede kaldığını gösteren program sayacı saklanmalıdır.
- Hesap (accounting) bilgisi: mali muhasebe değil, hangi kaynağın ne zaman, kime, nasıl verildiğinin kaydı.
- Zamanlama bilgisi: örneğin zamanlama kararı daha önce kullanılan işlemci zamanına göre veriliyorsa bu bilginin tutulması.

### 9.2 Süreçten sürece CPU geçişi

Slayttaki çizimde (ekrandan, 00:55:00) P0 ve P1 olmak üzere iki süreç vardır:

```text
P0 çalışıyor (executing)
  -> kesme ya da sistem çağrısı
  -> işletim sistemi: durumu PCB0'a kaydet ... durumu PCB1'den yükle
P1 çalışıyor (P0 bu sırada boşta, idle)
  -> kesme ya da sistem çağrısı
  -> işletim sistemi: durumu PCB1'e kaydet ... durumu PCB0'dan yükle
P0 yeniden çalışıyor (P1 boşta)
```

P0 çalışırken bir kesme ya da sistem çağrısı olur. P0'ın kenara konması, yani yazmaç kümesinin ve program sayacının PCB0'a yazılması gerekir. Zamanlayıcı hazırda çalıştırabileceği başka bir süreç seçer; burada sistemde iki süreç olduğu için P1'i seçer, PCB1'deki bilgileri yazmaçlara ve program sayacına yükler ve çalıştırır. Sonraki kesmede aynı iş tersine yapılır. Bu işleme bağlam değiştirme (context switch) denir.

Linux'ta PCB'nin karşılığı `task_struct` yapısıdır; adındaki "task", job-task-process terimlerinin tarihsel olarak birbirinin devamı olduğunu gösterir. Bu yapılar çift bağlı liste şeklinde tutulur.

## 10. İş Parçacıklarına Kısa Bir Bakış

Buraya kadar her sürecin içinde tek bir yürütme akışı olduğu varsayıldı. Günümüzde ise bir sürecin içinde birden fazla akışa, yani iş parçacığına (thread) izin verilir. Amaç aynı ya da benzer işi yapacak ya da bir işin parçalarını paylaşacak yapılar kurmaktır. Bunu süreçlerle yapmak maliyetlidir, çünkü her süreç için text, data, heap ve stack yeniden oluşturulmalıdır. İş parçacıkları bunları ortak kullanır; yalnız stack'leri kendilerine özeldir. Böylece aynı bellek miktarında süreçlere göre çok daha fazla iş parçacığı oluşturulabilir. İş parçacıkları devreye girince PCB içinde en azından her iş parçacığına ait ayrı bir program sayacı tutulmalıdır. Ayrıntılar 4. bölümde işlenecek.

## 11. Süreç Zamanlama: Kuyruklar

Hoca zamanlamanın amacını hatırlattı: CPU kullanımını en yükseğe çıkarmak için çoklu programlama yapılır; belleğe birden fazla program alınır ve CPU'nun boş kalmaması için bunlardan biri çalıştırılır. Ayrıca sistemler çoğu zaman etkileşimlidir (doğrudan insanla olmasa da sistemler arası etkileşim vardır). Bu yüzden süreçler arasında hızlı geçişler yapılır ve her süreç aynı anda çalışıyormuş gibi ilerler. Bu ölçütlere göre CPU'da çalıştırılacak süreci seçen yapıya süreç zamanlayıcı (process scheduler) denir.

Zamanlayıcı sistemdeki süreçleri farklı özelliklerine göre kuyruklar halinde tutar:

- **İş kuyruğu (job queue):** Sistemdeki bütün süreçler.
- **Hazır kuyruğu (ready queue):** Bir sonraki adımda çalıştırılmak üzere seçilebilecek, hazır durumdaki süreçler.
- **Aygıt kuyrukları (device queues):** Her G/Ç aynı aygıttan yapılmaz. Örneğin teyp 1'de devam eden bir G/Ç varken aynı aygıta G/Ç isteyen süreç o aygıtın kuyruğuna girer.

Slayttaki çizimde (ekrandan, 01:00:00) her kuyruğun bir başı (head) ve sonu (tail) vardır ve kuyruklar PCB'lerden oluşan bağlı listelerdir:

| Kuyruk | İçindeki PCB'ler |
|---|---|
| ready queue | PCB7, PCB2 |
| mag tape unit 0 | boş |
| mag tape unit 1 | boş |
| disk unit 0 | PCB3, PCB14, PCB6 |
| terminal unit 0 | PCB5 |

### 11.1 Kuyruk diyagramı ve `fork` hakkındaki uyarı

Kuyruk diyagramında süreçler ready kuyruğundan CPU'ya geçer. CPU'dan sonra:

- Süreç biterse sistemi terk eder.
- G/Ç isteği yaparsa ilgili G/Ç kuyruğuna gider.
- Round robin gibi herkese eşit süre veren bir zamanlamada süresi dolarsa bir kesme oluşur. Süreç aslında çalışabilir durumda olduğu için ready kuyruğuna döner.
- `fork` ile bir çocuk süreç oluşturabilir.

Hoca slayttaki gösterimde bir yanıltıcılık olduğunu söyledi. Diyagramda `fork` sonrası sanki çocuğun çalışıp bitmesi gerekiyor, sonra ana süreç ready kuyruğuna dönüyormuş gibi gösterilir. Bu zorunlu değildir. `fork` özel bir durum değil, sıradan bir sistem çağrısıdır. `fork` sonunda aynı adres alanına sahip yeni bir süreç oluşur; bundan sonra hangisinin çalışacağına zamanlayıcı karar verir. Ana süreç `wait` ile çocuğu bekleyeceğini belirtirse bekleme durumuna geçer; aksi halde ikisi bağımsız çalışmaya devam eder, ikisi de ready kuyruğuna döner ve sıraları gelince çalışır.

## 12. Zamanlayıcı Türleri

Üç tür zamanlayıcıdan söz edilebilir (ekrandan, 01:05:00).

### 12.1 Kısa vadeli zamanlayıcı

Kısa vadeli zamanlayıcı (short-term scheduler, CPU scheduler), CPU'da bir sonraki adımda çalıştırılacak süreci seçer: ready kuyruğundan bir süreci alıp running durumuna koyar. Bazen sistemdeki tek zamanlayıcıdır. Diğer türlere göre çok daha sık (milisaniyeler mertebesinde) çalışır, bu yüzden çok hızlı olmalıdır. Zamanlayıcının çalıştığı süre CPU zamanından yenen süredir: o sırada bir kullanıcı süreci yerine karar mekanizması çalışmaktadır. Hoca, kimi çalıştıracağına karar vermek bir saniye sürerse bunun can sıkıcı olacağını, milisaniyenin bile altında çalışmanın daha iyi olduğunu söyledi.

### 12.2 Uzun vadeli zamanlayıcı ve süreç karışımı

Uzun vadeli zamanlayıcı (long-term scheduler, job scheduler) daha çok batch sistemlerde bulunur. İkincil bellekte bekleyen çok sayıda işten hangilerinin belleğe (ready kuyruğuna) alınacağını seçer. Bellektekileri zamanlayan ise kısa vadeli zamanlayıcıdır. Uzun vadeli zamanlayıcı seyrek (saniyeler, dakikalar) çalışır, yavaş olabilir. Görevi sistemin çoklu programlama derecesini (degree of multiprogramming) ayarlamaktır.

Süreçler CPU ani yükü (CPU burst) ve G/Ç ani yükü (I/O burst) dönemlerinden oluşur: bir program önce biraz CPU'da çalışır, sonra G/Ç yapar, sonra yine CPU, yine G/Ç. Bütün süreçler böyle çalışır, yalnız bu dönemlerin miktarı değişir:

- **G/Ç yoğun süreç (I/O-bound process):** Hesaplamadan çok G/Ç'ye zaman harcar, çok sayıda kısa CPU ani yükü vardır.
- **CPU yoğun süreç (CPU-bound process):** Zamanının çoğunu hesaplamaya harcar, az sayıda çok uzun CPU ani yükü vardır.

Uzun vadeli zamanlayıcı iyi bir süreç karışımı (process mix) kurmaya çalışmalıdır. Seçtiği bütün süreçler G/Ç yoğun olursa her biri CPU'da biraz çalışır, sonra G/Ç için ilgili aygıtın bekleme kuyruğuna girer; süreçler bir konvoy gibi ready kuyruğu ile G/Ç kuyrukları arasında gidip gelir ve "biri G/Ç yaparken CPU'yu başkası kullansın" mantığı işe yaramaz. Hepsi CPU yoğun olursa bu kez hepsi ready kuyruğunda birikir. Bu yüzden seçim dengeli olmalıdır.

### 12.3 Orta vadeli zamanlayıcı ve takas

Orta vadeli zamanlayıcı (medium-term scheduler) şunu yapar: uzun vadeli zamanlayıcının seçip belleğe aldığı süreçler arasında bellekte olduğu halde uzun süredir çalışmayan, bir yere varamayan süreçler olabilir. Belli bir süre çalıştırılmış böyle bir süreç bellekten alınıp kenara konabilir. Bunun nedeni bellekte yer açmak ya da uzun vadeli zamanlayıcının seçimlerindeki dengesizliği gidermek olabilir. Süreci bellekten diske çıkarıp sonra diskten belleğe geri koyup çalıştırmaya takas (swapping) denir. Bellekten diske çıkarmaya swap out, diskten belleğe almaya swap in denir.

## 13. Mobil Sistemlerde Çoklu Görev

Mobil sistemlerde de çoklu görev vardır ama kısıtlar farklıdır. Her şey enerjiye, pile döner: geceden sabaha şarj edilen cihazı akşam tekrar şarja takmak istemezsiniz. Bu yüzden çok sayıda sürecin aynı anda ve sürekli çalışması yerine farklı bir mekanizma kullanılır ve ön plan (foreground) ile arka plan (background) süreci kavramları devreye girer (ekrandan, 01:10:00).

- Erken iOS sürümleri yalnız bir sürecin çalışmasına izin verir, diğerleri askıya alınır.
- Ekran alanı ve kullanıcı arayüzü sınırları nedeniyle iOS'ta tek bir ön plan süreci vardır; ekranı kullanarak kullanıcıyla etkileşimde olan süreçtir.
- Birden fazla arka plan süreci bellekte olabilir, çalışabilir, ama ekranda değildir ve sınırlıdır. Ön plandan çıkan süreç çoğu zaman askıya alınır.
- Arka planda izin verilen işler: tek, kısa görevler; olay bildirimleri alma (örneğin e-posta bildirimi için periyodik olarak kısa bir kontrol yapmak); müzik çalma gibi belirli uzun süreli görevler (müzik uygulaması arkada her seferinde bir veri paketini alıp işleyip hoparlöre aktarır).
- Android ön plan ve arka plan süreçlerini daha az kısıtla çalıştırır. Arka plan süreci işlerini bir servis (service) üzerinden yapar. Servis, arka plan süreci askıya alınsa bile çalışmaya devam eder; kullanıcı arayüzü yoktur ve az bellek kullanır. Süreç tekrar etkin olunca kaldığı yerden devam eder.

## 14. Bağlam Değiştirmenin Maliyeti

Bir süreçten diğerine geçmek için çalışan sürecin son komutu ve elde ettiği sonuçlar, yani durumu, PCB'sine kaydedilir; çalıştırılacak sürecin bütün bilgisi de PCB'sinden alınıp yazmaçlara ve ilgili yerlere aktarılır. PCB'deki bilginin tamamı "bağlam" (context), yapılan değişiklik "değiştirme" (switch) olduğu için bu işleme bağlam değiştirme denir.

Zamanlamanın hızlı olması istendiği gibi bağlam değiştirmenin de hızlı olması istenir, çünkü bu süre boyunca CPU kullanıcı uygulaması için değil işletim sistemi için kullanılır. Süreyi azaltmanın yollarından biri donanım desteğidir. Hoca, Sun SPARC işlemcilerinde bir dönem birden fazla yazmaç kümesi bulunduğunu, böylece bağlam değiştirmenin bir anda yapılabildiğini anlattı. Sorun şudur: küme sayısından bir fazla süreç geldiğinde bağlam değiştirme için donanım desteği kalmaz; üstelik "boşta yazmaç kümesi var mı, yoksa ne yapılacak" kontrolü işi daha da karmaşıklaştırır. Yani hızlandırmak için yapılan bir şey bazen sorun yaratabilir.

<!-- BELİRSİZ: hoca küme sayısını "32" olarak söyledi ama kendisi de emin olmadığını, sürümü hatırlamadığını belirtti. -->

> **Ek bilgi (derste anlatılmadı):** SPARC mimarisindeki bu yapı "yazmaç pencereleri" (register windows) olarak bilinir. Asıl amacı fonksiyon çağrılarında yazmaçları belleğe kaydetme maliyetini azaltmaktır; pencere sayısı işlemci modeline göre değişir.

## 15. Süreç Oluşturma: fork, exec, wait

Sistem en azından süreç oluşturma ve süreç sonlandırma mekanizmalarını sağlamalıdır (ekrandan, 01:15:00).

### 15.1 Ana ve çocuk süreçler

Her süreç başka bir süreç tarafından oluşturulur; aralarında ana-çocuk (parent-child) ilişkisi vardır. Ana süreç `fork` sistem çağrısı yapar ve yeni bir süreç oluşur. Bu süreç aynı adres alanına sahiptir, birebir kopyadır. İki temel fark vardır: süreç kimliği ve ana süreç kimliği. Sonra çocuk farklılaştırılır: bazen kaynak kodun içindeki dallanmayla, bazen de `exec` sistem çağrısıyla çocuğa çalıştırılmak istenen programın kodu yüklenir.

Ana ve çocuk süreç arasında yaşam döngüsü açısından iki seçenek vardır:

- Ana süreç çocuğun bitmesini bekler, bitince durumu değerlendirir ve devam eder. Kabukta komut çalıştırma böyledir: kabuk kendinden bir kopya oluşturur, `exec` ile içine komutu yükler, bitmesini bekler ve yeni komut almak için kullanıcıyı beklemeye döner.
- Ana süreç çocuğu oluşturur ve ikisi aynı anda çalışmaya devam eder.

Adres alanı kopyalandığı için `fork` sonrası ana ve çocuk birçok kaynağı ortak paylaşır. Örneğin ana süreçte açılmış bir dosya varsa `fork` sonrası çocukta da açık durumdadır. Kaynaklar kopyalanır; çocuk bunların hiçbirini, hepsini ya da bir kısmını kullanabilir.

Linux'ta başlangıç süreci `init`, giriş (login), çekirdek iş parçacıkları, ssh gibi süreçleri çalıştırır; onlar da ihtiyaç duydukları süreçleri adım adım önce `fork`, sonra `exec` ile başlatır.

### 15.2 fork, exec, wait akışı

Slayttaki grafikte `fork` döndükten sonra artık iki süreç vardır: biri çocuk, biri ana. Bu örnekte ana süreç `wait` der ve çocuğun bitmesini bekler. Çocuk `exec` ile yeni programı kendi içine yükler; program çalışır ve biter (`exit`). Hoca, UNIX'teki geleneği hatırlattı: çıkış kodu başarılıysa 0, bir sorun varsa 0'dan farklı bir değerdir. Bu değere bakılarak programın sorunsuz çalışıp çalışmadığı anlaşılır.

### 15.3 C ile süreç oluşturma örneği

Slayttaki kod (ekrandan, 01:20:00):

```c
#include <sys/types.h>
#include <stdio.h>
#include <unistd.h>

int main()
{
pid_t pid;

    /* fork a child process */
    pid = fork();

    if (pid < 0) { /* error occurred */
      fprintf(stderr, "Fork Failed");
      return 1;
    }
    else if (pid == 0) { /* child process */
      execlp("/bin/ls","ls",NULL);
    }
    else { /* parent process */
      /* parent will wait for the child to complete */
      wait(NULL);
      printf("Child Complete");
    }

    return 0;
}
```

`pid_t` bir veri tipidir; `pid` bu tipte bir değişkendir. `fork`'un dönüş değeri üç türlü olabilir:

- **Negatif:** Çağıran (ana) süreç için `fork` başarısız olmuştur.
- **Pozitif:** Çocuk süreç oluşturulmuştur ve değer çocuğun süreç kimliğidir. Hoca örnek olarak 1063 döndüyse sürecin oluştuğunu ve kimliğinin 1063 olduğunu söyledi.
- **Sıfır:** `fork`'tan dönüldüğü andan itibaren aynı kodu çalıştıran iki süreç vardır. Yeni oluşturulan çocuk için `pid` kendi kimliğini değil 0'ı gösterir; böylece ikisi birbirinden ayırt edilir.

Kod buna göre hata durumunda mesaj verip çıkar, çocukta `exec` ile `ls`'yi yükler, ana süreçte çocuğun bitmesini bekler. Windows'ta aynı iş `CreateProcess` gibi daha uzun adlı çağrılarla yapılır.

> **Ders sonrası not:** Slayttaki kodda `wait` kullanıldığı halde `<sys/wait.h>` eklenmemiştir. Kod bu haliyle güncel derleyicilerde örtük bildirim uyarısı ya da hatası verir. `#include <sys/wait.h>` eklenince `gcc -Wall` ile uyarısız derlendi ve çalıştırıldığında `ls` çıktısının ardından "Child Complete" yazdı (ajan tarafından test edildi).

## 16. fork Örnekleri

Hoca `fork`'u anlamak için slaytlarda bir dizi küçük örnek gösterdi. Bu örneklerin kodu kaydın kare aralıklarına denk gelmediği için yalnız anlatım ve sesli okunan değerler aktarılmıştır.

### 16.1 fork'tan sonraki satır iki kez çalışır

Kodda "message before fork" ve "message after fork" yazan iki `printf` ve aralarında bir `fork` çağrısı vardır. `fork` olmasaydı ekrana iki mesaj çıkardı. `fork` ile ilk mesaj bir kez, ikinci mesaj iki kez çıkar: `fork`'tan döndükten sonra iki ayrı süreç vardır ve ikisi de aynı yerden itibaren çalışıp aynı mesajı üretir.

Ama ekrana iki kez bir şey yazdırmanın bir faydası yoktur. İstenen, süreçlerin farklı işler yapması ya da bir işi paylaşmasıdır. Bunun için süreci tanımlamak gerekir.

### 16.2 getpid ile süreç kimliği

`getpid` çağrısı onu çağıran sürecin kimliğini verir. Örnekte önce bir `printf`, sonra `fork`, sonra süreç kimliğini ve `fork` sonucunu yazan bir `printf` daha vardır. Altyazıdaki anlatıma göre çıktı şöyledir:

- İlk `printf` bir kez çalışır ve ana sürecin kimliğini (2682) yazar.
- `fork` sonrası satır iki kez çalışır. Ana süreç kimlik 2682 ve sonuç 2683 yazar; yani oluşturulan çocuğun kimliği 2683'tür.
- Çocuk kimlik 2683 ve sonuç 0 yazar; çocuk için `fork`'un dönüş değeri 0'dır.

<!-- BELİRSİZ: bu örneğin kodu ve sayıları ekranda doğrulanamadı; değerler altyazıdan alındı. -->

### 16.3 Ana ve çocuğun farklı işler yapması

Bir sonraki örnekte üç `printf` vardır. En üstteki her durumda çalışır ve ana sürecin kimliğini yazar ("... parent does something"; kimlik 2767). `fork`'tan sonra pozitif dönüş değeri için ana süreç dalı çalışır ve yine kimlik 2767 görünür. Sıfır dönüş değeri için çocuk dalı çalışır ve çocuğun kimliği 2768 görünür. Hoca bu farklılığın slayta sığması için ekrana farklı mesaj yazdırmakla sınırlı tutulduğunu, ileride daha farklı işler yaptırılacağını söyledi.

<!-- BELİRSİZ: bu örneğin kodu ve sayıları ekranda doğrulanamadı; değerler altyazıdan alındı. -->

### 16.4 Basit bir exec örneği

Aynı yapıya çocuk tarafında bir `exec` satırı eklenmiştir (ekrandan, 01:25:00):

```c
#include <stdio.h>
#include <stdlib.h>
#include <unistd.h>

int main ( void )  {

        printf("Parent does stuff and then calls fork...\n");

        if(fork())  { // Parent
                printf("... parent do something completely different\n");
        } else  {     // Child
                printf("Child runs an executable...\n");
                execl("/bin/ls","/bin/ls","-l","/etc/apache2/conf.d/",NULL);
        }

        exit(0);
}
```

Çocuk, `ls` komutunu `-l` (ayrıntılı liste) seçeneğiyle `/etc/apache2/conf.d/` dizini için çalıştırır. Ekrandaki terminal çıktısı:

```text
$ ./Exec
Parent does stuff and then calls fork...
... parent do something completely different
$ Child runs an executable...
/bin/ls: cannot access /etc/apache2/conf.d/: No such file or directory
```

Ana süreç mesajını yazıp çıkmış, kabuk istemi geri gelmiştir; çocuğun mesajları istemden sonra gelir. Hoca, `ls`'nin çalışıp çalışmadığını sordu (bkz. Örnek Sorular).

> **Hocanın vurgusu:** Buradaki hata mesajı kafanızı karıştırmasın. Mesajı `ls` üretmiştir; yani `exec` başarılı olmuş, `ls` çalışmış, ama listelenmek istenen dizin yoktur ya da `ls`'nin oraya erişimi yoktur.

Kod `gcc -Wall` ile uyarısız derlendi; dizin bulunmayan bir sistemde aynı çıktıyı verdi (ajan tarafından test edildi).

## 17. Süreç Sonlandırma, Zombi ve Öksüz Süreçler

### 17.1 exit ve return

Sonlandırma için normalde `exit` sistem çağrısı kullanılır. `main`'in sonunda yazılan `return` da süreci bitirir, ama `return` aslında sonlandırmaz, fonksiyondan döner; `main`'den dönüldükten sonra yapılacak iş sonlandırmak olduğu için süreç biter.

`exit` dikkatli kullanılması gereken bir çağrıdır. Çok iş parçacıklı bir yapıda iş parçacıklarından birinin içinden çağrılırsa yalnız o iş parçacığı değil bütün süreç sonlanır. Yalnız iş parçacığını bitirmek için `pthread_exit` çağrılmalıdır.

### 17.2 Çıkışta temizlik

Her süreç temiz biçimde `exit` ile çıkmak zorunda değildir; çıkarken bile kullandığı kaynakları temizlemesi, açtığı dosyaları ve kullandığı belleği bırakıp ortalığı derli toplu bırakması istenebilir. Bunun için süreç çıkarken çağrılacak bir fonksiyon kaydedilir (register); `exit` çağrıldığı anda bu fonksiyon da çağrılır. Slayttaki örnekte bu kayıt ana süreç için yapılmıştır. Ayrıca süreç her zaman `exit` ile çıkmaz; başka bir süreç sinyal göndererek onu sonlandırabilir (abort). O durumda da sürecin kaynaklarını bırakarak düzgün çıkması için farklı bir kayıt işlemi yapılır; bu, süreçler arası haberleşme konusunda kullanılacak.

<!-- BELİRSİZ: bu slaydın kodu ekranda doğrulanamadı; kayıt fonksiyonunun adı altyazıda geçmiyor. -->

> **Ek bilgi (derste anlatılmadı):** C standart kütüphanesinde çıkışta çağrılacak fonksiyon `atexit` ile kaydedilir. Sinyalle sonlandırmada temizlik yapmak için ise `signal` ya da `sigaction` ile bir sinyal işleyici kaydedilir.

### 17.3 Zombi örneği: sonlanmayan ana süreç

Süreç durumlarında anlatıldığı gibi, süreç bittikten sonra dönüş değeri ana süreç tarafından kontrol edilmelidir; edilmedikçe kayıt durur ve işletim sistemi o sürece ait yapıları tutmaya devam eder. Slayttaki örnek bunu gösterir (ekrandan, 01:30:00):

```c
#include <stdio.h>
#include <stdlib.h>
#include <unistd.h>

int main ( void ) {

        if(fork())  {  // Parent
                printf("Running parent, pid : %i\n",getpid());
                while(1);
        } else  {     // Child
                printf("Terminating child, pid : %i\n", getpid());
                exit(0);
        }

        exit (0);
}
```

Ana süreç sonsuz döngüde döner, başka bir şey yapmaz. Çocuk ekrana mesaj yazıp çıkar. `ps -ef | grep Zombie` çıktısında (ekrandan, 01:30:00):

| PID | PPID | Komut |
|---|---|---|
| 3380 | 2182 | `./Zombie1` |
| 3381 | 3380 | `[Zombie1] <defunct>` |

3381'in ana süreç kimliği 3380'dir; yani 3380 ana süreç, 3381 çocuktur. Çocuk `exit` ile sonlanmıştır ama listede hâlâ görünür ve yanında `<defunct>` yazar: artık çalışmıyor, ama ürettiği sonucu kontrol eden kimse olmadığı için zombi gibi dolanıyor.

### 17.4 Öksüz örneği: sonlanmayan çocuk

Tersi durumda ana süreç çocuğu oluşturduktan sonra kendiliğinden ya da başka bir nedenle sistemden çıkmış olabilir. Bu durumda çocuğu işletim sistemi üstlenir (ekrandan, 01:35:00):

```c
#include <stdio.h>
#include <stdlib.h>
#include <unistd.h>

int main ( void ) {

        if(fork())  {  // Parent
                printf("Running parent, pid : %i\n",getpid());
                exit(0);
        } else  {     // Child
                printf("Terminating child, pid : %i\n", getpid());
                while(1);
        }

        exit (0);
}
```

Ana süreç mesaj yazıp çıkar, çocuk sonsuz döngüye girer. `ps -ef` çıktısında çocuğun kimliği 3467, ana süreç kimliği ise 1'dir, yani `init`'e bağlanmıştır. Çünkü onu biçecek bir ana süreç kalmamıştır.

> **Ders sonrası not:** İki zombi örneği `gcc -Wall` ile uyarısız derlendi ve kısa süre çalıştırılıp sonlandırıldı (ajan tarafından test edildi). İlkinde çocuk `Z` (zombi) durumunda `<defunct>` olarak göründü. İkincisinde öksüz çocuğun yeni ana süreci 1 değil, oturumdaki bir "subreaper" süreciydi; güncel Linux masaüstlerinde (systemd) öksüz süreçler büyük olasılıkla doğrudan PID 1'e değil, böyle bir ara sürece bağlanır. Slayttaki çıktıda ise PPID 1'dir.

**Soru:** Ana süreç `exit` ile kapandığında çocuk nasıl çalışmaya devam edebiliyor, ona bağlı değil mi? **Cevap:** Kaynak kod derlenip makine koduna dönüşür, belleğe alınır ve çalışır. `fork` çağrıldığı anda sürecin adres alanı birebir aynı olan ikinci bir kopyası oluşur. Ana süreç için `fork`'un dönüş değeri çocuğun kimliğidir (örneğin 3467); ana süreç `if` dalına girer, mesajı yazar, `exit`'i görür ve biter. Kopya için dönüş değeri 0'dır; `else` dalına girer, mesajı yazar ve sonsuz döngüde dönmeye devam eder. Ctrl+C ya da `kill` ile sonlandırılmadıkça orada kalır. Ana süreci gittiği için ana süreç kimliği 1 olur. Hoca bunu "aynı sınıftan iki nesne oluşturmak" gibi düşünmeyi önerdi: aynı program, ama iki ayrı süreç.

### 17.5 wait ile çocukları bekleme

Kabuk senaryosunda kopya oluşturulur, `exec` ile içine program yüklenir, bitmesi beklenir. Bir önceki örnekte ise ana süreç `fork`'tan sonra hiçbir şey beklemeden çıkıyordu. Çocukların bitmesini beklemek için `wait` kullanılır.

Slayttaki örnekte bir döngü içinde `fork` çağrılır. Dönüş değeri 0 ise, yani çocuk süreçse, doğrudan `exit` edilir; çocuklar 100, 101, 102, 103, 104 gibi değerlerle çıkar. Böylece ana süreç 5 çocuk oluşturur ve çocukların hepsi oluşur oluşmaz çıkar. Ana süreç sonra 5 kez `wait` çağırır ve her seferinde `status` parametresinden okunan çıkış değerini ekrana yazar.

<!-- BELİRSİZ: bu örneğin kodu ekranda doğrulanamadı; döngü yapısı ve çıkış değerleri altyazıdan alındı. -->

`wait` belirli bir çocuk için çağrılmaz: çocuklardan herhangi birinin sonlanmış olması yeterlidir. Bloklayan bir çağrıdır; bir çocuk bitince döner. Bekleyen başka çocuk varsa tekrar çağrılır.

Slaytta (ekrandan, 01:40:00) ana sürecin `wait()` sistem çağrısıyla bir çocuğun sonlanmasını bekleyebileceği, çağrının durum bilgisini ve sonlanan sürecin kimliğini döndürdüğü yazar:

```c
pid = wait(&status);
```

- Bekleyen bir ana süreç yoksa (`wait()` çağrılmadıysa) çocuk zombidir.
- Ana süreç `wait` çağırmadan sonlandıysa çocuk öksüzdür (orphan).

### 17.6 Kademeli sonlandırma

Bazı işletim sistemleri, ana süreci sonlanmış bir çocuğun var olmasına izin vermez. Hoca bunu "herkes kendi çocuğundan sorumlu" diye özetledi: bir süreç sonlanırsa bütün çocukları, torunları vb. de sonlandırılır. Buna kademeli sonlandırma (cascading termination) denir ve sonlandırmayı işletim sistemi başlatır (ekrandan, 01:40:00).

Hoca çok süreçli mimari (multi-process architecture) kısmına girmeden dersi burada bitirdi.

## Örnek Sorular

**1. (derste sözlü, 00:26:08)** Monolitik çekirdek yapısının gerçekleme ve hata ayıklama zorluğuna rağmen bir avantajı var mıdır? Nedir?

> **Çözüm (derste hoca cevapladı):** Vardır: hız. Yapı parçalara bölünürse parçalar arasında yeni arayüzler gerekir, bilgi aktarılırken kullanıcı alanı ile çekirdek alanı arasında geçişler ya da mesajlaşma arayüzleri devreye girer ve sistem yavaşlar. Monolitik yapıda her şey bir arada olduğu için bu ek yük yoktur.

**2. (derste sözlü, 01:21:27)** "message before fork" ve "message after fork" yazan iki `printf` arasında bir `fork` çağrısı varsa ekrana kaç mesaj çıkar? `fork` olmasaydı kaç mesaj çıkardı?

> **Çözüm (derste verildi):** `fork` olmasaydı iki mesaj çıkardı. `fork` ile "message before fork" bir kez, "message after fork" iki kez çıkar (toplam üç satır), çünkü `fork`'tan sonra iki süreç aynı noktadan devam eder.

**3. (ekrandan, 01:25:00)** Basit `exec` örneğinin çıktısında son satır `/bin/ls: cannot access /etc/apache2/conf.d/: No such file or directory` şeklindedir. Çocuk süreç `ls`'yi çalıştırabilmiş midir, yoksa `exec` hata mı almıştır?

> **Çözüm (derste verildi):** `ls` çalışmıştır. Mesaj `ls`'nin kendi ürettiği bir hata mesajıdır; listelenmek istenen dizin yoktur ya da ona erişilemez. `exec` başarısız olsaydı bu mesajı `ls` üretemezdi.

**4. (derste sözlü, 01:38:16)** Beş çocuk oluşturup her birini 100-104 değerleriyle çıkartan ve sonra beş kez `wait` çağıran örnekte, çocuk dalındaki `exit` kaldırılırsa ne olur?

> **Çözüm (derste verildi):** Çocuk da `exit` etmeden çalışmaya devam eder ve ana süreç için yazılmış sonraki kodu da (döngünün kalanını ve `wait` kısmını) çalıştırır. Hoca yalnız "bu tarafları da çalıştıracak, onu unutmayın" dedi.
>
> **Ek bilgi (derste anlatılmadı):** Çocuklar da döngüde `fork` çağırmaya devam edeceği için süreç sayısı katlanarak artar; döngü $n$ tur dönerse en fazla $2^n$ süreç oluşabilir.

## Dersin Toparlaması

Dersin ilk yarısında işletim sistemi yapıları tamamlandı. MS-DOS'un katmanlı görünüp aslında yalıtımsız olduğu, UNIX'in büyük ve monolitik bir çekirdeğe dayandığı, katmanlı yaklaşımda işlevleri katmanlara yerleştirmenin zorluğu, mikroçekirdeğin küçük çekirdek karşılığında mesaj aktarımı yükü getirdiği ve günümüz sistemlerinin çoğunun yüklenebilir modüllerle desteklenen hibrit yapılar olduğu görüldü.

İkinci yarıda 3. bölüme geçildi: sürecin bellekteki bölümleri, beş süreç durumu ve aralarındaki geçişler, PCB'nin içeriği, bağlam değiştirme, zamanlama kuyrukları, kısa, uzun ve orta vadeli zamanlayıcılar, mobil sistemlerde ön plan ve arka plan süreçleri işlendi. Son olarak `fork`, `exec`, `wait` ve `exit` C örnekleriyle anlatıldı; zombi ve öksüz süreçler ile kademeli sonlandırma gösterildi. Süreçler arası haberleşme ve çok süreçli mimari sonraki derse kaldı; iş parçacıkları 4. bölümde ele alınacak.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
