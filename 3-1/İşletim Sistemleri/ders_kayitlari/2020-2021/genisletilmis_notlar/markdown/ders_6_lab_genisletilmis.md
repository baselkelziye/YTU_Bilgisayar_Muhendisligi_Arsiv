# Ders 6 Lab Genişletilmiş Notu: Süreçler Arası İletişim (IPC): Paylaşımlı Bellek, Mesaj Geçirme, Soketler, RPC ve Pipe'lar

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Bağımsız ve İşbirliği Yapan İşlemler
- 2. IPC'nin İki Modeli: Paylaşımlı Bellek ve Mesaj Geçirme
- 3. Üretici-Tüketici Problemi ve Sınırlı Tampon
- 4. Paylaşımlı Bellek mi, Mesaj Geçirme mi?
- 5. Mesaj Geçirme Sistemi ve Gerçekleme Soruları
- 6. Doğrudan ve Dolaylı İletişim
- 7. Eşzamanlama ve Tamponlama
- 8. IPC Sistem Örnekleri: POSIX, Mach, Windows
- 9. İstemci-Sunucu İletişimi: Soketler ve RPC
- 10. Pipe'lar ve Adlandırılmış Pipe'lar
- Örnek Sorular

## 1. Bağımsız ve İşbirliği Yapan İşlemler

Bir işletim sistemi içinde bir işlem tek başına, dış ortamdan ve diğer işlemlerden yalıtılmış biçimde çalışabilir. Buna bağımsız (independent) işlem denir. İşlemler bir arada da çalışabilir. Bir arada çalışmaktan kasıt, bir işlemin başka bir işlemin çalışmasını etkileyebilmesi ya da başka bir işlem tarafından etkilenebilmesidir; veri paylaşımı da buna dahildir. Bu tür işlemlere işbirliği yapan (cooperating) işlemler denir (ekrandan, 00:15:00).

Bağımsız işlemler ilk bakışta daha verimli görünebilir: kimseyi beklemezler, başka işlemlerle eş güdüm kurmak zorunda kalmazlar. Ama işbirliği içinde çalışmanın da önemli avantajları vardır. Slaytta bunlar dört başlıkta toplanır:

- Bilgi paylaşımı (information sharing).
- Hesaplamanın hızlanması (computation speedup): iş parçalara ayrılabiliyorsa parçalar işbirliği yapan işlemlere atanır ve iş hızlanır.
- Modülerlik (modularity): iş parçalara bölünür, parçalardan birinde çıkan sorun diğerlerini etkilemez.
- Kolaylık (convenience).

### 1.1 Tarayıcı örneği

Bugünkü tarayıcıların çoğu sekmeli çalışır: bir sekmede bir sayfa açıkken yeni bir sekme açıp başka bir sayfaya geçilir, sekmeler arasında gidip gelinir. Derste anlatıldığına göre Chrome bunu birden fazla işlemle yapar:

- Ana işlem (main process): sekmelerin oluşturulmasını ve yönetilmesini, kullanıcıya gösterme işini üstlenir.
- Renderer işlemi: her sekme için ayrı oluşturulur; sayfadaki HTML'i yorumlar, düzenler ve gösterilecek içeriği hazırlar.
- Eklenti (plug-in) işlemi: sayfada örneğin bir Flash içeriği varsa onunla ilgili işi yapar.

Bu işin tek bir işlemle yapıldığını düşünelim. Sekmelerden birinde render sırasında bir hata (exception) olursa bütün sekmeler bir anda kapanır. Üç grup işlemle yapıldığında ise render hatası en fazla bir sekmenin kaybına yol açar, diğerleri kesintisiz çalışmaya devam eder. Böylece hem yalıtım hem de daha kararlı ve modüler bir yapı elde edilir.

İşbirliği yapan işlemlerin haberleşebilmesi için süreçler arası iletişim (interprocess communication, IPC) mekanizmalarına ihtiyaç vardır.

## 2. IPC'nin İki Modeli: Paylaşımlı Bellek ve Mesaj Geçirme

IPC'nin iki temel modeli vardır: paylaşımlı bellek (shared memory) ve mesaj geçirme (message passing). Her birinin alt çeşitleri ilerleyen slaytlarda ele alınır.

**Paylaşımlı bellek.** Normal koşullarda işlemlere ait bellek alanlarının korunması beklenir: bir işlem başka bir işlemin bellek alanına yazamaz, oradan okuyamaz. Paylaşımlı bellekte ise her iki işlemin onayıyla, ikisinin de okuyup yazabildiği ortak bir fiziksel bellek alanı ayrılır. Slayttaki çizimde A işleminin ve B işleminin kendi korunan alanları vardır; bunların yanında ikisinin de erişebildiği ortak bir alan bulunur.

**Mesaj geçirme.** Burada ortak bir alan paylaşılmaz; işlemler arasında mesajlar aktarılır. Haberleşecek işlemler arasında bir iletişim bağlantısı (communication link) kurulur. Bu bağlantı iki işlem arasında doğrudan kurulabileceği gibi işletim sisteminin çekirdeği üzerinden de kurulabilir. Bu ayrım, ilerideki doğrudan ve dolaylı iletişim konusunun temelidir.

## 3. Üretici-Tüketici Problemi ve Sınırlı Tampon

İşbirliği yapan işlemlerle ilgili en temel örnek üretici-tüketici (producer-consumer) problemidir: üretici işlem bilgi üretir, tüketici işlem bu bilgiyi tüketir (ekrandan, 00:20:00).

Hoca bunu istemci-sunucu (client-server) uygulamasıyla açıkladı. Bir web sayfasına bağlanıldığında sunucuda hazır bir içerik vardır. "Üretmek" burada tam karşılamayabilir, ama sunucu bu hazır bilgiyi alıp istemciye parça parça aktaran, yani üretici konumundaki taraftır. İstemci ise sunucudan gelen bilgiyi işleyip ekranda gösterir; ortak alandaki bilgiyi tüketen taraftır.

### 3.1 Sınırsız ve sınırlı tampon

Üretici ile tüketici arasındaki tampon iki biçimde düşünülebilir:

- Sınırsız tampon (unbounded buffer): tampon boyutuna pratik bir sınır yoktur. Bu gerçekçi değil, ütopik bir durumdur, çünkü fiziksel olarak her zaman bir bellek ya da depolama kapasitesiyle sınırlıyız.
- Sınırlı tampon (bounded buffer): sabit boyutlu bir tampon varsayılır. Problem bunun üzerinden incelenir.

### 3.2 Paylaşılan veri

Slaytta aktarılan bilginin özelliklerini tutan bir yapı `item` adıyla `typedef struct` olarak tanımlanmıştır; yapının içeriği önemli değildir. Bu öğelerden oluşan ve boyutu `BUFFER_SIZE` olan (derste 10) bir `buffer` dizisi ile iki tamsayı vardır:

- `in`: üreticinin bir sonraki bilgiyi tamponun hangi gözüne koyacağını gösterir.
- `out`: tüketicinin bir sonra alacağı gözü gösterir.

<!-- BELİRSİZ: paylaşılan veri ve üretici slaytlarının karesi yok; tanımlar anlatımdan kuruldu. -->

### 3.3 Üretici

Hoca üreticinin mantığını sözlü anlattı. Tampon `BUFFER_SIZE` ile sınırlı olduğundan sürekli tamponun sonuna gelinip gelinmediği kontrol edilmelidir. `in` bir adım ilerlediğinde `out`'a yetişecekse tampon doludur ve birinin tampondan bilgi çekmesi beklenir. Yer açılınca bilgi `buffer[in]` gözüne yerleştirilir ve `in`, `BUFFER_SIZE`'a göre modülü alınarak bir artırılır.

> **Hocanın vurgusu:** Üretici slaytında "count" yanlış yazılmıştır; satır okunduğunda anlamsız gelir. Bu sizinle ilgili değil, slayttaki yazım hatasıdır.

> **Ek bilgi (derste anlatılmadı):** Bu yaklaşımda dolu olma koşulu `((in + 1) % BUFFER_SIZE) == out` biçiminde yazılır. Boş durum `in == out` ile ayırt edildiği için tamponun bir gözü hep boş kalır; `BUFFER_SIZE` 10 iken aynı anda en fazla 9 öğe tutulabilir (python ile doğrulandı).

### 3.4 Tüketici

Tüketici tarafında tamponda tüketilecek bir şey olup olmadığına bakılır (ekrandan, 00:25:00):

```c
while (true) {
    while (in == out)
        ; // do nothing -- nothing to consume

    // remove an item from the buffer
    item = buffer[out];
    out = (out + 1) % BUFFER_SIZE;
    return item;
}
```

Başlangıç durumunu düşünelim: `in` ve `out` ikisi de 0'dır, çünkü tamponda bir şey yoktur. Üretici için sorun yoktur, 0. göze koyacaktır; tüketicinin okuyabileceği yer de 0'dır. `in` ile `out` eşitken tüketecek bir şey olmadığı için tüketici bekler. Bu eşitlik ancak `in` arttığında, yani üretici bir öğe koyduğunda bozulur. O zaman tüketici tampondan okur ve bir sonraki okunabilir göze geçer. Yapı bu şekilde dairesel olarak ilerler. Slaytta `BUFFER SIZE` olarak görünen ad, doğrusu `BUFFER_SIZE` olan değişkendir.

## 4. Paylaşımlı Bellek mi, Mesaj Geçirme mi?

Bu noktada bir öğrenci hangisinin daha hızlı olduğunu sordu.

**Soru:** Paylaşımlı bellek mi daha hızlıdır, mesaj geçirme mi? **Cevap:** Öğrencinin kendi tahmini, paylaşımlı belleğin daha az iş yaptığı ve çekirdekten geçmediği için daha hızlı olduğuydu. Hocaların cevabı şöyle özetlenebilir:

- Paylaşımlı bellekte haberleşen işlemlerin fiziksel olarak aynı cihazda olması beklenir; haberleşme bellek erişimiyle yapılır ve bellek erişimi zaten hızlıdır. Normalde paylaşımlı bellek tek bir makinede, tek bir işletim sistemi üzerinde kurulur. Bunun istisnası, özel donanımlarla birden fazla cihazın belleklerini birbirine bağlayıp onları sıkı bağlı (tightly coupled) hale getirmektir.
- Mesaj geçirme ise hem aynı makinedeki ve aynı işletim sistemindeki işlemler arasında hem de birbirinden bağımsız sistemler arasında kullanılabilir.
- Paylaşımlı bellekte çekirdek, paylaşılan alanı verdikten sonra haberleşmenin yönetimine karışmaz; yönetimi haberleşen uygulamalar kendisi yapmalıdır. Mesaj geçirmede ise sistem yerel de olsa uzak da olsa çekirdek işin içindedir ve haberleşmeyi işletim sistemi yönetir.
- Her ikisi de aynı fiziksel sistemde, aynı işletim sistemindeyse paylaşımlı bellek büyük olasılıkla çok daha hızlıdır. Uzaktaki sistemler bellekleri üzerinden dağıtık bellek (distributed memory) biçiminde bağlanabiliyorsa yine paylaşımlı bellek daha hızlıdır. Uzaktaki sisteme başka türlü erişim yoksa mesaj göndermek gerekir.
- İki ayrı sistemi bellek üzerinden bağlamanın çok ciddi bir maliyeti vardır.

> **Hocanın vurgusu:** Hangisinin daha iyi ve daha hızlı olduğu tamamen senaryoya bağlıdır.

## 5. Mesaj Geçirme Sistemi ve Gerçekleme Soruları

### 5.1 Temel yapı

Mesaj geçirme, işlemlerin hem haberleşmesini hem de eylemlerini eşzamanlamasını sağlayan bir mekanizmadır. Mesaj sisteminde işlemler paylaşılan değişkenlere başvurmadan birbiriyle haberleşir (ekrandan, 00:30:00). IPC olanağı iki ilkel (primitive) işlem sağlar:

- `send(message)`: mesaj boyutu sabit ya da değişken olabilir.
- `receive(message)`.

P ve Q diye adlandırılan iki işlem haberleşmek isterse önce aralarında bir iletişim bağlantısı kurmalı, sonra mesajları send/receive ile değiş tokuş etmelidir. Bağlantı iki düzeyde gerçeklenebilir:

- Fiziksel: paylaşımlı bellek, donanım veri yolu (hardware bus) vb.
- Mantıksal: bağlantının mantıksal özellikleri.

Hoca burada mesaj geçirmenin bir güzelliğini vurguladı: iş alttaki taşıyıcıdan bağımsız hale gelir. Örneğin paylaşımlı bellek doğrudan haberleşme için kullanılmayıp onun üzerinde bir iletişim bağlantısı kurularak mesaj geçirme yapılabilir; yani paylaşımlı bellek bir taşıyıcı olarak kullanılabilir. Yapı mesaj geçirme üzerine kurulursa uygulama aynı sistemde de farklı sistemlerde de çalışır. İşlemler yerelde çalışıyorsa alt katman paylaşımlı bellekle gerçeklenip hızlandırılabilir; başka sisteme geçildiğinde uygulama çalışmaya devam eder, yalnız alttaki taşıyıcı değişir. Bu bir modülerlik sağlar.

**Soru:** Bu konu socket programlamaya benziyor; aralarındaki bağlantı nedir? **Cevap:** Socket programlama da konuşulacak; pipe'lar, paylaşımlı bellek, POSIX'in sunduğu IPC yöntemleri ve Unix'ten gelen temel mekanizmalar da. Bunların hepsi IPC'nin parçasıdır. Socket programlama, IPC'nin üzerine giydirilmiş farklı bir erişim katmanıdır: altta haberleşme protokolü, üstte erişim biçimi belirlenmiştir. Şu an konuşulan, böyle bir sistemi tasarlamaya kalkıldığında karşılaşılacak durumlar ve verilmesi gereken tasarım kararlarıdır.

### 5.2 Gerçekleme soruları

Slayttaki "Implementation Questions" listesi tasarımcının cevaplaması gereken soruları sıralar (ekrandan, 00:35:00). Hoca her birini şöyle tartıştı:

- **Bağlantılar nasıl kurulur?** Çekirdek düzeyinde mi, kullanıcı alanında (user space) mı oluşturulacak, hangisinde ne olur? Hoca burada öğrencilere düşünmeleri için zaman verdi.
- **Bir bağlantı ikiden fazla işlemle ilişkilendirilebilir mi?** Normalde haberleşme en az iki işlem arasında olur. Üç işlem tek bir bağlantıya bağlıysa ve biri bağlantıya bilgi yazdıysa bilginin hangi işleme gideceğine karar vermek gerekir. Olası yaklaşımlar: ilk okuyan alır; adanmış bir okuyucu (dedicated reader) tanımlanır; mesajın geldiğine dair uyarının gideceği bir işlem tanımlanır. Bu tamamen işletim sisteminin seçimidir.
- **İki işlem arasında kaç bağlantı olabilir?** Bazen birden fazla bağlantı tercih edilir. Örneğin bağlantılar tek yönlü (unidirectional) seçildiyse iki yönde haberleşme için iki bağlantı gerekir: A, B'ye bir bağlantı üzerinden gönderir, B de A'ya diğer bağlantı üzerinden gönderir.
- **Bağlantının kapasitesi nedir?** Gönderilen mesajlar bir yerde birikecektir; bu birikmenin boyutu ve tampon alanının nasıl tanımlanacağı belirlenmelidir.
- **Mesaj boyutu sabit mi, değişken mi?** Sabit boyut, işletim sistemi tarafında gerçeklemeyi ve mesajların yönetilmesini kolaylaştırır. Değişken boyut ise programcının işini kolaylaştırır ama işletim sistemi tarafını zorlaştırır.
- **Bağlantı tek yönlü mü, çift yönlü mü?**

## 6. Doğrudan ve Dolaylı İletişim

### 6.1 Doğrudan iletişim

P ve Q işlemleri arasında doğrudan bir bağlantı olacaksa send ve receive işlemleri karşı işlemin kimliğini açıkça vermelidir:

- `send(P, mesaj)`: P işlemine mesaj gönderir. P, işlemi tanımlayacak bir bilgidir; işlem kimliği (process ID) ya da başka bir şey olabilir.
- `receive(Q, mesaj)`: Q işleminin gönderdiği mesajı alır.

İki işlem doğrudan bağlandığından iki işlem arasında yalnız bir bağlantı olması, bir bağlantının da yalnız iki işlemle ilişkilendirilmesi beklenir. Bağlantı tek yönlü olabilir, ama "bir bağlantı iki işlem, iki işlem bir bağlantı" ilkesi izleniyorsa çoğu zaman çift yönlü olması beklenir ya da istenir.

### 6.2 Dolaylı iletişim

Dolaylı iletişimde mesajlar ayrı bir mekanizma üzerinden alınıp verilir. Hoca bunu posta servisine benzetti: her işlemin bir posta kutusu (mailbox) vardır ve ona gönderilen mesajlar posta kutusuna atılan mektuplar gibi biriktirilir. Slayta göre (ekrandan, 00:40:00):

- Mesajlar posta kutularına gönderilir ve oradan alınır; posta kutularına port da denir.
- Her posta kutusunun benzersiz bir kimliği vardır.
- İşlemler ancak bir posta kutusunu paylaşıyorlarsa haberleşebilir.

Bu durumda iletişim bağlantısının özellikleri:

- Bağlantı yalnız işlemler ortak bir posta kutusu paylaşıyorsa kurulur.
- Bir bağlantı birçok işlemle ilişkili olabilir.
- Bir işlem çifti birden fazla iletişim bağlantısını paylaşabilir.
- Bağlantı tek yönlü ya da çift yönlü olabilir.

İşlemler ve ilkeller (ekrandan, 00:45:00):

- Yeni bir posta kutusu oluşturma.
- Posta kutusu üzerinden mesaj gönderme ve alma.
- Posta kutusunu yok etme. Hoca bunu "arkanızı toplayın" diye vurguladı: oluşturulan posta kutusunun ortadan kaldırılması da bir işlemdir.
- `send(A, message)`: A posta kutusuna mesaj gönderir.
- `receive(A, message)`: A posta kutusundan mesaj alır.

Gönderirken hangi posta kutusuna gönderileceği ve gönderilecek mesaj, alırken de hangi posta kutusundan alınacağı ve gelen mesajın yazılacağı parametre belirtilmelidir.

### 6.3 Üretici-tüketici çeşitleri üzerine soru-cevap

**Soru:** Bu duruma "çoklu üretici, çoklu tüketici" (multi producer, multi consumer) diyebilir miyiz? **Cevap:** Ayrı bir problem adı olarak böyle bir terim yok. Üretici-tüketici problemi vardır ve onun içinde bir üretici-bir tüketici, bir üretici-çok tüketici, çok üretici-bir tüketici ve çok üretici-çok tüketici kombinasyonları bulunur (bire bir, bire n, n'e bir, n'e n). Bunlar ayrı problemler olarak değil, üretici-tüketici probleminin alt başlıkları olarak adlandırılır. İdeal durumda bire bir eşleşme vardır; problem bu basit durumdan başlayıp diğerlerine genişletilir.

Hoca sorunun asıl kaynağının gerçekleme sorularındaki "bir işlemle diğeri arasında birden fazla bağlantı olabilir mi" sorusu olduğunu belirtti. Bağlantılar tek yönlüyse ve iki yönlü haberleşme isteniyorsa iki işlem arasında iki bağlantı açmak zorunludur.

Herkesin herkese yazıp herkesten okuyabildiği "örgü" (mesh) gibi bir yapı gerçeklenmeye kalkılırsa bu bir karmaşaya dönüşür ve altından kalkmak çok zor olur. Hoca bir karşı örnek verdi: biri üretici, biri tüketici olan iki işlem düşünelim; aralarında tek yönde çalışan beş bağlantı olsun. Üretici beş bağlantıya da değer gönderir, tüketici de beş bağlantıdan gelenleri tüketir. Bu senaryo çoka çok değildir. Çoka çok için n üretici ve n tüketici olmalı, tüketicilerden biri bir anda bir üreticiye, başka bir anda başka bir üreticiye bağlanabilmeli ve bu bağlantılar zamanla rastgele değişebilmelidir. İki işlem arasında n bağlantı olması çoka çok bir model olduğunu göstermez.

**Soru:** Eşzamanlama sorunlarını saymazsak tek bir posta kutusu, birden fazla üreticinin mesaj ekleyebildiği bir yapı olarak düşünülebilir mi? **Cevap:** Hoca apartman posta kutusu benzetmesiyle cevap verdi. Apartmana girip posta kutusuna bakarsınız: bir gün boştur, ertesi gün bir banka ekstresi gelmiştir, sonra aidat makbuzu, internet faturası, cep telefonu faturası, size ait olmayan bir mektup, bir köftecinin el ilanı gelir. Bunların hepsi posta kutusunda birikir. Yani hem üretici hem tüketici birden fazla olabilir ve problemi adım adım düşünmek gerekir.

- Kapasite: evdeki posta kutusu sınırsız değildir, birkaç mektupta dolar. Bağlantının kapasitesi sıfır, sınırlı ya da sınırsız yapılabilir; sınırsız ütopiktir, dolayısıyla diğer iki seçenek kalır. Sonuç bu tasarım kararlarına göre ortaya çıkar.
- Alma sırası: mesajlar geliş sırasıyla, en eskiden başlanarak alınabilir. Ya da öncelik belirtilmiş olabilir: o an karnı acıkan biri için köftecinin ilanı ilginç gelebilir, ya da mahkemeden gelen resmi bir tebligatın önceliği vardır. Posta kutusuna mesaj konulurken öncelik belirtilebilir. Bu senaryoların hepsi mümkündür.
- Çoklu tüketici: posta kutusundan bir mektup alındıysa artık orada değildir; arkadan gelen biri aynı mektubu alamaz. Yani birden fazla işlem aynı posta kutusuna erişiyorsa, özel bir şey yapılmadıkça bir mesaj alındıysa sonsuza kadar alınmış demektir. Bazı uygulamalarda posta kutusuna bağlı n işlemin her birine mesajın bir kopyası verilmeden mesajın posta kutusundan kaldırılmadığı özel tasarımlar yapılabilir; bu bir yayın (broadcast) senaryosudur. Ancak bu karar gerçeklemeyi çok karmaşıklaştırır.

> **Hocanın vurgusu:** Mühendislikteki temel ilke "keep it simple"dır; mümkün olduğunca basit çözümlere yönelmek gerekir.

Ara öncesi toparlama: doğrudan iletişimde alıcı ve verici birbirini bilmek zorundadır; bağlantı otomatik oluşturulur ve bu bağlantıyı oluşturan mekanizma işletim sisteminin içindedir. Dolaylı iletişimde işletim sistemi posta kutuları ve bunlara erişim imkânı sağlar; iki işlem aynı posta kutusuna erişmeye izin verildiği anda aralarında bağlantı oluşmuş olur.

### 6.4 Posta kutusu paylaşımı

Aradan sonra ders bu konuyla sürdü (ekrandan, 01:10:00). Slayttaki durum:

- P1, P2 ve P3 A posta kutusunu paylaşır.
- P1 gönderir; P2 ve P3 alır.
- Mesajı kim alır?

Bu bir tasarım kararıdır. Bir seçenek, mesaj posta kutusunu paylaşan n işlemin hepsine dağıtılmadan oradan kaldırılmamasıdır. Slayttaki çözümler:

- Bir bağlantının en fazla iki işlemle ilişkilendirilmesine izin vermek. Böylece iş basitleşir; ama bu tür bir yapıyı programcı tarafında kurmak için başka bir yöntem gerekir.
- Aynı anda yalnız bir işlemin receive işlemini yürütmesine izin vermek.
- Alıcıyı sistemin keyfi olarak seçmesine izin vermek ve göndericiye alıcının kim olduğunu bildirmek. İşletim sistemi alıcılardan birini adanmış gibi seçebilir ya da o an rastgele birini seçip mesajı ona iletebilir.

## 7. Eşzamanlama ve Tamponlama

### 7.1 Bloklayan ve bloklamayan işlemler

Posta kutusu yapısı varsayılan olarak bir eşzamanlama yapısı sunar. Mesaj aktarımı bloklayan (blocking) ya da bloklamayan (non-blocking) olabilir:

- Derste anlatıldığına göre send çoğu zaman doğası gereği bloklamayandır: bilgi gönderilir ve devam edilir.
- Receive bloklayan ya da bloklamayan olabilir. Bloklayan receive, bilgi var mı diye bakar ve bilgi gelene kadar bekler. Bloklamayan receive mesaj var mı diye bakar, yoksa yoluna devam eder.

> **Ek bilgi (derste anlatılmadı):** Ders kitabında hem send hem receive için iki seçenek de tanımlanır: bloklayan send, mesaj alınana kadar göndericiyi bekletir; bloklamayan send ise mesajı bırakıp devam eder. Send ile receive'in ikisi de bloklayan olduğunda bu duruma rendezvous denir.

### 7.2 Tamponlama

Bir iletişim bağlantısından söz ediliyorsa mesajların bir kuyruk yapısına oturtulması, bu kuyruğun içinde de bir tampon alanı olması gerekir. Üç seçenek vardır:

- **Sıfır kapasite:** tampon kullanılmaz. Gönderilen bilginin doğrudan alıcıya gitmesi planlanır; gönderici ile alıcının bir yerde buluşması, "randevulaşması" gerekir. Bu yüzden send işlemi de bloklayan hale gelir.
- **Sınırlı kapasite (bounded):** tamponun $n$ mesajlık sabit bir boyutu vardır. Tamponda yer olduğu sürece send bloklamaz, mesajlar tampona arka arkaya yerleştirilir. Tampon dolunca send yapılamaz, send bloklayan hale gelir.
- **Sınırsız kapasite (unbounded):** göndericinin bir tampon sınırı olmadığından beklemesi gerekmez. Çok güzel bir seçenek olsa da gerçekçi ya da gerçeklenebilir değildir.

> **Hocanın vurgusu:** Sıfır kapasiteli mesajlaşmanın teknik terimi rendezvous'dur. Bu, gündelik dildeki randevu anlamında değildir ("iki işlem birlikte sinemaya gidiyor" değil); arada sıfır kapasiteli tamponla mesajlaşma anlamına gelir.

## 8. IPC Sistem Örnekleri: POSIX, Mach, Windows

Buraya kadar konuşulan işin teorisi ve tasarım kararlarıydı. Bundan sonra çeşitli sistemlerde karşılaşılan IPC mekanizmaları ele alındı. Hoca normalde Unix'ten gelen standart yöntemlerle, pipe'larla başlandığını, bu slaytlarda sıralamanın farklı olduğunu belirtti.

### 8.1 POSIX paylaşımlı bellek

Slayttaki adımlar (ekrandan, 01:15:00):

- İşlem önce bir paylaşımlı bellek segmenti oluşturur:

```c
segment_id = shmget(IPC_PRIVATE, size, S_IRUSR | S_IWUSR);
```

- Bu paylaşımlı belleğe erişmek isteyen işlem ona bağlanmalıdır (attach):

```c
shared_memory = (char *) shmat(id, NULL, 0);
```

- Artık işlem paylaşımlı belleğe yazabilir:

```c
sprintf(shared_memory, "Writing to shared memory");
```

- İş bitince işlem paylaşımlı belleği kendi adres alanından ayırabilir (detach):

```c
shmdt(shared_memory);
```

Kısacası `shmget` ile bir alan yaratılır, `shmat` ile o alanı kullanacak işlemler alanı kendi bellek alanlarına bağlar; sonrasında oraya yazılan her şey diğer işlem ya da işlemler tarafından görülebilir hale gelir. İş bitince önce ayırma (detach), sonunda da yok etme (destroy) yapılmalıdır. Ayrıntılar ilerideki IPC uygulamalarında görülecektir.

> **Hocanın vurgusu:** Slaytta alt çizgiler düşmüştür; "alakasız" diye düşünmeyin. `segment id` aslında `segment_id`, `shared memory` aslında `shared_memory` değişkenidir; `sprintf` içinde ve yok etme satırında da aynı eksiklik vardır. Haklarla ilgili kısımda da `S_IRUSR` ve `S_IWUSR` olmalıdır.

Karede aynı şekilde `IPC PRIVATE` görünür; doğrusu `IPC_PRIVATE`'dır. Yukarıdaki kod bloklarında alt çizgiler düzeltilmiş olarak verilmiştir.

> **Ek bilgi (derste anlatılmadı):** `shmget`, `shmat` ve `shmdt` aslında System V paylaşımlı bellek çağrılarıdır; bu kitap sürümünde "POSIX" başlığı altında verilmiştir. Segmentin yok edilmesi genellikle `shmctl(segment_id, IPC_RMID, NULL)` çağrısıyla yapılır.

### 8.2 Mach (macOS)

Mesaj geçirmeye örnek olarak macOS'ta kullanılan Mach haberleşme yöntemi verildi. Burada da baştaki standart çağrılar vardır; send ve receive'in adları `msg_send` ve `msg_receive`'dir. Dolaylı iletişimdeki posta kutuları `port_allocate` ile oluşturulur, iş bitince serbest bırakılır (deallocate). Posta kutusu ile port eş anlamlıdır, iki terim birbirinin yerine kullanılabilir.

Ana hoca bir ekleme yaptı: özgün Mach çekirdeğinde mesaj geçirme üzerinden bir uzak yordam çağrısı (remote procedure call) arayüzü vardır. Bir mesaj gönderilirken o mesajla ne yapılacağı da tarif edilirse karşı tarafta onun üzerinde işlem yaptırılır ve sonuç geri alınır.

### 8.3 Windows

Windows'ta da benzer mekanizmalar vardır: yerel yordam çağrısı (Local Procedure Call, LPC) mesaj geçirme üzerinden çalışır. Windows bunu yalnız yerelde gerçekleşebilir diye düşünür ve kendi çekirdeğinde mesaj geçirme arayüzünü doğrudan LPC'ye eşler; çünkü Windows'taki dağıtık işleme yapısı ve uzak yordam çağrısı farklı biçimde gerçekleştirilir. Yani Windows geneli yerele özelleştirir. Slayttaki yapıda bir bağlantı portu (connection port) ayrılır; istemcinin portundan sunucunun portuna, sanki çift yönlü bir kanal varmış gibi karşılıklı haberleşebilmek için tanıtıcılara (handle) ihtiyaç vardır.

## 9. İstemci-Sunucu İletişimi: Soketler ve RPC

İstemci-sunucu mimarisinde haberleşme için temelde soketler ve uzak yordam çağrısı (RPC) kullanılır; Java'da RPC'nin adı uzak metot çağrısıdır (Remote Method Invocation, RMI). Pipe'lar da istemci-sunucu yapısında, ama daha yerel bir mimaride çalışabilen yapılardır.

### 9.1 Soketler

Slayttaki tanımlar (ekrandan, 01:20:00):

- Soket, iletişim için bir uç nokta (endpoint for communication) olarak tanımlanır.
- IP adresi ile portun birleşimidir.
- `161.25.19.8:1625` soketi, `161.25.19.8` makinesindeki 1625 numaralı portu gösterir.
- İletişim bir soket çifti arasında gerçekleşir.

Hoca bunu ağ katmanlarıyla bağladı (ayrıntısı ağ teknolojileri dersinde konuşulur). Taşıma (transport) düzeyinde port denen bir adres vardır. İstemci-sunucu mimarisinde iki farklı 3. katman adresinin (IP adresi) arkasında, 4. katman adresi olan portla ilişkilendirilmiş birer soket bulunur ve haberleşme bu soketler üzerinden çift yönlü sağlanır. Soket yerelde bağlantı noktasını ifade eder. Mesaj geçirmede altta paylaşımlı bellek ya da özel bir donanım veri yolu kullanılabileceği gibi, bu örnekte olduğu gibi bir ağ protokolü de kullanılabilir. Örnekteki protokol TCP/IP'dir; ama tek seçenek değildir, kendi dönemlerinde yaygın olan başka ağ protokolleri de kullanılmıştır. Her iki taraftaki soket kendi IP adresini, kendi port numarasını, karşı tarafın IP adresini ve karşı tarafın port numarasını içeren dörtlü bir bilgidir.

### 9.2 Uzak yordam çağrısı (RPC)

Ağ yapısı varsa işi soket programlama yerine RPC ile yapmak bir alternatiftir. Socket programlama bugünkü kadar yaygınlaşmadan önce en yaygın kullanılan yöntem RPC idi. Nesne yönelimli programlamayla birlikte RMI'ya dönüştü, Java ile çok yaygınlaştı ve bugün de kullanılmaktadır.

Temel fikir şudur: birbirinden uzak iki işlem arasında bir mesaj gönderiliyorsa bu mesaj boşuna gönderilmez; üzerinde bir işlem yapılsın ve buna bağlı bir sonuç döndürülsün diye gönderilir. İstemci isteklerinin arkasındaki istek-cevap (request-response) mantığı budur. O halde yalnız mesaj gönderilmekle kalınmaz, mesajı karşı tarafta işleyecek yordam (metot) da belirtilir. Bunun için yerelde, karşı tarafta neyin çağrılacağını söyleyebilmek üzere onun adının bilinmesi gerekir.

- **Stub:** RPC ve RMI kapsamında yerelde adı bilinen, karşı tarafa hem mesajın aktarılmasını hem de karşı taraftaki ilgili metodun/yordamın çağrılmasını sağlayan, ama gerçek gerçeklemesi karşı tarafta olan "gölge" yapıdır. Hoca bunu bir meyvenin dışarıdan görünen ama meyvenin kendisi olmayan sap kısmına benzetti. Ağ dünyasında buna proxy denir; yani proxy, kendi tarafımızda görünen stub'dır.
- **Marshalling:** parametrelerin yerelden uzakta kullanılabilecek biçimde paketlenmesidir. Gönderen tarafta marshalling, karşı tarafta unmarshalling yapılır. Java'da bunlara serialize ve deserialize denir; hepsi aynı şeyi ifade eder.

> **Hocanın vurgusu:** Farklı adlarla karşılaşıldığında şaşırılmaması için özellikle belirtildi: marshalling/unmarshalling ile serialize/deserialize aynı işi anlatır.

## 10. Pipe'lar ve Adlandırılmış Pipe'lar

### 10.1 Pipe'larla ilgili sorular

Slayt pipe'ı iki işlemin haberleşmesine izin veren bir kanal (conduit) olarak tanımlar ve şu soruları sıralar (ekrandan, 01:25:00):

- İletişim tek yönlü mü, çift yönlü mü?
- İki yönlü iletişimde yarı çift yönlü (half-duplex) mü, tam çift yönlü (full-duplex) mü?
- Haberleşen işlemler arasında bir ilişki (ör. ebeveyn-çocuk) bulunmak zorunda mı?
- Pipe'lar ağ üzerinden kullanılabilir mi?

### 10.2 Sıradan pipe

Pipe, Unix tarihinde IPC için ortaya atılan ilk yapılardan biridir. Pipe'lar ilk ortaya atıldıklarında yalnız birbiriyle doğrudan ilişkisi olan, yani ebeveyn-çocuk (parent-child) ilişkisindeki işlemler arasında kullanılmak üzere tanımlanmıştır.

İşlemler konusundan hatırlanacağı gibi yeni bir işlem oluşturmak için ebeveyn işlem `fork` sistem çağrısını çağırır ve birinci işlemle bire bir aynı özelliklere sahip yeni bir işlem oluşur. `fork` çağrılmadan önce bir pipe oluşturulursa, çağrıdan sonra aynı pipe yeni oluşan işlemin bünyesinde de bulunur. Pipe adı üstünde iki ucu olan bir borudur: bir uçtan bilgi yazılır, öbür uçtan okunur.

Slayttaki çizime göre ebeveyn pipe'ı oluşturduğunda `fd[0]` ve `fd[1]` adlı iki dosya tanımlayıcısı vardır; biri pipe'ın bir ucunu, diğeri öbür ucunu gösterir. Bir adım sonra `fork` yapıldığında çocukta da aynı dosya tanımlayıcıları bulunur; yani ikisi de pipe'ın iki ucuna da yazıp okuyabilir. Bu mantıklı değildir, çünkü ikisi aynı yere yazarsa ortalık birbirine girer. Bu yüzden yapı tek yönlü hale getirilir: amaca göre ilgili uçlar kapatılır.

Ana hoca bunu şöyle açıkladı: `fork` ile işlemin kopyası alındığında işletim sisteminin tanımladığı bütün veri yapıları aynen çocuğa geçer; bu bir tür "hile" ile kurulmuş akıllı bir yapıdır. Uçlardan hangisinin açık kalacağı yöne bağlıdır:

- `fd[0]` okuma (giriş) ucu, `fd[1]` yazma (çıkış) ucudur.
- Çocuktan ebeveyne haberleşme isteniyorsa ebeveynde `fd[0]`, çocukta `fd[1]` açık bırakılır; çocuk yazdığında yazılan ebeveynin `fd[0]` ucundan çıkar.
- Ebeveynden çocuğa gönderilecekse ebeveynde `fd[1]`, çocukta `fd[0]` açık bırakılır.
- Çift yönlü haberleşme için iki pipe tanımlanır: biri ebeveynden çocuğa, diğeri çocuktan ebeveyne. Her birinde uygun dosya tanımlayıcıları kapatılır.

> **Hocanın vurgusu:** Hiçbir şekilde her iki tarafta da her iki ucun açık olması söz konusu olamaz; çift yönlü haberleşmek için iki pipe gerekir.

### 10.3 Adlandırılmış pipe (FIFO)

Sıradan pipe'ın bir sonraki adımı adlandırılmış pipe'tır (named pipe); daha yaygın bilinen adı FIFO'dur. Sıradan pipe mekanizması aralarında ebeveyn-çocuk ilişkisi olmayan herhangi iki işlem arasında kullanılamaz, çünkü pipe'a başvurulabilecek bir ad yoktur ve pipe kalıcı değildir, yalnız işlem içinde yaşar. Adlandırılmış pipe'ın bir adı vardır; bu ada başvurularak ebeveyn-çocuk ilişkisi olmayan işlemler de bu yapıyı kullanabilir. Slayttaki özellikler (ekrandan, 01:30:00):

- Adlandırılmış pipe'lar sıradan pipe'lardan daha güçlüdür.
- İletişim çift yönlüdür.
- Haberleşen işlemler arasında ebeveyn-çocuk ilişkisi gerekmez.
- Birden çok işlem adlandırılmış pipe'ı haberleşme için kullanabilir.
- Hem UNIX hem Windows sistemlerinde vardır.

İşletim sisteminde pipe'ın giriş-çıkış noktası bir dosya olarak dosya sistemi üzerinden gösterilir, ama veri dosya sisteminde tutulmaz. Çekirdek bunu bildiği için oraya yazılanı bellek üzerinden diğer işleme aktarır. İşlemler sanki dosyaya yazıyormuş gibi davranır, ama aslında bellek üzerinden haberleşirler. Unix'te dosya türü listelenirken pipe türündeki dosyaların başında `p` yazar; karakter aygıtlarında `c`, soketlerde `s` yazdığı gibi.

**Soru (ana hocadan):** Dosya sisteminde göründüğüne göre kalıcılık çekirdek düzeyinde mi olmalı? **Cevap:** Sistem yeniden başlasa bile adlandırılmış pipe yok edilmez, orada yaşamaya devam eder; işlemler erişim haklarına göre onu okuyup yazabilir. Mesajlar çekirdek düzeyinde, pipe'ın kendisi dosya sistemi düzeyindedir.

> **Ders sonrası not:** Slayt adlandırılmış pipe'larda iletişimin çift yönlü olduğunu söyler. Büyük olasılıkla bu genel bir ifadedir: UNIX'te FIFO'lar yarı çift yönlüdür (aynı anda tek yönde veri akar, iki yön için genellikle iki FIFO kullanılır), Windows'taki adlandırılmış pipe'lar ise tam çift yönlüdür.

> **Ek bilgi (derste anlatılmadı):** UNIX'te FIFO'lar `mkfifo` ile oluşturulur ve dosya sisteminden açıkça silinene kadar kalır. Sıradan pipe'lar ve UNIX FIFO'ları aynı makinedeki işlemler arasında çalışır; ağ üzerinden haberleşme için soketler kullanılır.

## Örnek Sorular

**1. (derste sözlü, 00:24:08)** Paylaşımlı bellek mi daha hızlıdır, mesaj geçirme mi?

> **Çözüm (derste verildi):** Senaryoya bağlıdır. Aynı makinede ve aynı işletim sisteminde paylaşımlı bellek büyük olasılıkla çok daha hızlıdır, çünkü haberleşme doğrudan bellek erişimiyle yapılır ve çekirdek, alanı verdikten sonra araya girmez. Mesaj geçirmede çekirdek her mesajda işin içindedir. Mesaj geçirme ise bağımsız sistemler arasında da çalışır; uzaktaki sisteme bellek üzerinden erişim yoksa tek seçenek odur. Sistemleri bellek üzerinden bağlamanın ciddi bir maliyeti vardır.

**2. (ekrandan, 00:35:00)** Mesaj geçirme bağlantısının gerçeklenmesiyle ilgili şu soruları cevaplayın: Bağlantılar nasıl kurulur? Bir bağlantı ikiden fazla işlemle ilişkilendirilebilir mi? Her işlem çifti arasında kaç bağlantı olabilir? Bağlantının kapasitesi nedir? Bağlantının taşıyabileceği mesaj boyutu sabit mi, değişken mi? Bağlantı tek yönlü mü, çift yönlü mü?

> **Çözüm (derste verildi):** Bunlar tasarım kararlarıdır. Bağlantı çekirdekte ya da kullanıcı alanında kurulabilir. İkiden fazla işlem bağlanırsa mesajın kime gideceğine karar verilmelidir: ilk okuyan, adanmış bir okuyucu ya da bildirim alan bir işlem. Tek yönlü bağlantılarla çift yönlü iletişim için iki işlem arasında iki bağlantı gerekir. Kapasite, biriken mesajların tamponunu belirler. Sabit boyut işletim sistemi gerçeklemesini, değişken boyut programcının işini kolaylaştırır.

**3. (ekrandan, 01:10:00)** P1, P2 ve P3 A posta kutusunu paylaşıyor. P1 gönderiyor, P2 ve P3 alıyor. Mesajı kim alır?

> **Çözüm (derste verildi):** Tasarıma bağlıdır. Slayttaki çözümler: bir bağlantıyı en fazla iki işlemle sınırlamak; aynı anda yalnız bir işlemin receive yapmasına izin vermek; alıcıyı sistemin keyfi seçmesi ve göndericiye alıcının bildirilmesi. Ayrıca mesajın bütün alıcılara kopyası dağıtılmadan kutudan kaldırılmaması da bir seçenektir, ama gerçeklemeyi karmaşıklaştırır.

**4. (derste sözlü, 00:39:29)** Birden fazla üretici ve tüketici olan duruma "multi producer, multi consumer" problemi denir mi? İki işlem arasında birden fazla bağlantı olması bu duruma örnek midir?

> **Çözüm (derste verildi):** Ayrı bir problem adı değildir; bire bir, bire n, n'e bir ve n'e n durumları üretici-tüketici probleminin alt başlıklarıdır. Bir üretici ile bir tüketici arasında beş bağlantı olması çoka çok değildir. Çoka çokta n üretici ve n tüketici vardır ve bir tüketici zamanla farklı üreticilere bağlanabilir.

**5. (ekrandan, 01:25:00)** Pipe'larla ilgili şu soruları cevaplayın: İletişim tek yönlü mü, çift yönlü mü? İki yönlü iletişimde yarı mı, tam çift yönlü mü? Haberleşen işlemler arasında ebeveyn-çocuk ilişkisi gerekli mi? Pipe'lar ağ üzerinden kullanılabilir mi?

> **Çözüm (derste kısmen verildi):** Sıradan pipe tek yönlüdür; iki yön için iki pipe gerekir. Sıradan pipe yalnız ebeveyn-çocuk ilişkisindeki işlemler arasında kullanılır, çünkü pipe'a başvurulacak bir ad yoktur ve tanımlayıcılar `fork` ile çocuğa geçer. Adlandırılmış pipe'ta (FIFO) bu ilişki gerekmez.

> **Çözüm (derste verilmedi):** Yarı/tam çift yönlülük ve ağ kullanımı derste ayrıca cevaplanmadı. Büyük olasılıkla: UNIX'te sıradan pipe'lar ve FIFO'lar yarı çift yönlüdür, Windows adlandırılmış pipe'ları tam çift yönlüdür. Sıradan pipe'lar ve UNIX FIFO'ları ağ üzerinden kullanılamaz, yalnız aynı makinedeki işlemler arasında çalışır; Windows adlandırılmış pipe'ları ağ üzerinden de kullanılabilir.

## Dersin Toparlaması

Bu derste işbirliği yapan işlemlerin neden gerekli olduğu ve nasıl haberleştikleri ele alındı. IPC'nin iki modeli olan paylaşımlı bellek ile mesaj geçirme karşılaştırıldı: paylaşımlı bellekte ortak alanı uygulamalar yönetir ve aynı makinede genellikle daha hızlıdır; mesaj geçirmede haberleşmeyi çekirdek yönetir ve bağımsız sistemler arasında da çalışır. Üretici-tüketici problemi sınırlı tampon üzerinden incelendi. Mesaj geçirmenin tasarım soruları, doğrudan ve dolaylı (posta kutusu) iletişim, bloklayan/bloklamayan işlemler ve sıfır, sınırlı, sınırsız kapasiteli tamponlama tartışıldı.

Uygulama tarafında POSIX paylaşımlı bellek çağrıları (`shmget`, `shmat`, `shmdt`), Mach'ın port tabanlı mesajlaşması ve Windows'un LPC mekanizması görüldü. İstemci-sunucu iletişiminde soketler (IP adresi + port) ve RPC (stub, marshalling) anlatıldı. Son olarak sıradan pipe'ların `fork` ile ebeveyn-çocuk arasında nasıl tek yönlü kanal oluşturduğu ve adlandırılmış pipe'ların (FIFO) bu kısıtı nasıl kaldırdığı açıklandı. Bir sonraki konu iş parçacıklarıdır (thread); ayrıca paylaşımlı bellek ve pipe'ların ayrıntıları ilerideki IPC uygulamalarında görülecektir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
