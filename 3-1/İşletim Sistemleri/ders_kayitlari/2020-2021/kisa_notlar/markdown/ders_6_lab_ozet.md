# Ders 6 Lab Çalışma Özeti: Süreçler Arası İletişim (IPC): Paylaşımlı Bellek, Mesaj Geçirme, Soketler, RPC ve Pipe'lar

## Genel Konular

- Bağımsız ve işbirliği yapan işlemler
  - Bir sistemdeki işlemler bağımsız (independent) ya da işbirliği yapan (cooperating) olabilir. İşbirliği yapan işlem, başka işlemlerin çalışmasını etkileyebilir ya da onlardan etkilenebilir; veri paylaşımı da buna dahildir (ekrandan, 00:15:00).
  - İşbirliğinin gerekçeleri: bilgi paylaşımı, hesaplamanın hızlanması (computation speedup), modülerlik ve kolaylık (convenience).
  - Tarayıcı örneği: sekmeli bir tarayıcı işi birden fazla işlemle yürütür. Bir ana işlem (main process) sekmeleri yönetir, her sekme için bir renderer işlemi HTML'i yorumlayıp gösterilecek içeriği hazırlar, ayrı bir işlem de eklentileri (plug-in) yönetir. Bir sekmenin render işleminde hata çıkarsa yalnız o sekme kaybedilir, diğerleri çalışmayı sürdürür. Bu yapı yalıtım (izolasyon), kararlılık ve modülerlik sağlar.
  - İşbirliği yapan işlemler süreçler arası iletişime (interprocess communication, IPC) ihtiyaç duyar.
- IPC'nin iki temel modeli
  - Paylaşımlı bellek (shared memory): normalde her işlemin bellek alanı korunur, bir işlem başka bir işlemin alanına yazamaz ve okuyamaz. Paylaşımlı bellekte her iki işlemin onayıyla, ikisinin de okuyup yazabildiği ortak bir fiziksel bellek alanı ayrılır.
  - Mesaj geçirme (message passing): ortak bir alan paylaşılmaz. İşlemler arasında bir iletişim bağlantısı (communication link) kurulur ve mesajlar bu bağlantı üzerinden aktarılır. Bağlantı doğrudan iki işlem arasında ya da işletim sistemi çekirdeği üzerinden (dolaylı) kurulabilir.
- Üretici-tüketici (producer-consumer) problemi
  - İşbirliği yapan işlemlerin temel örneğidir: üretici işlem bilgi üretir, tüketici işlem bu bilgiyi tüketir. İstemci-sunucu (client-server) yapısında sunucu üretici, istemci tüketici rolündedir.
  - Sınırsız tampon (unbounded buffer) tampon boyutuna pratik bir sınır koymaz; fiziksel bellek her zaman sınırlı olduğundan bu gerçekçi değildir. Sınırlı tampon (bounded buffer) sabit boyutlu bir tampon varsayar ve problem bunun üzerinden incelenir (ekrandan, 00:20:00).
  - Paylaşılan veri: `item` adlı bir `typedef struct`, boyutu `BUFFER_SIZE` (derste 10) olan `buffer` dizisi ve iki tamsayı. `in`, üreticinin bir sonraki öğeyi koyacağı gözü; `out`, tüketicinin bir sonraki okuyacağı gözü gösterir. Başlangıçta ikisi de 0'dır.
  - Üretici, tampon doluysa (bir sonraki `in` değeri `out`'a eşitse) bekler; yer açılınca öğeyi `buffer[in]` gözüne koyar ve `in` değerini `BUFFER_SIZE`'a göre modüler artırır.
  - Tüketici, `in == out` iken (tüketilecek bir şey yok) bekler; sonra `buffer[out]` öğesini alır ve `out = (out + 1) % BUFFER_SIZE` yapar (ekrandan, 00:25:00).
- Mesaj geçirme sistemi
  - İşlemlerin hem iletişim kurmasını hem de eylemlerini eşzamanlamasını sağlayan mekanizmadır; paylaşılan değişkenlere başvurulmaz (ekrandan, 00:30:00).
  - İki ilkel işlem sağlanır: `send(message)` ve `receive(message)`. Mesaj boyutu sabit ya da değişken olabilir.
  - P ve Q haberleşmek için önce aralarında bir iletişim bağlantısı kurar, sonra mesajları send/receive ile değiş tokuş eder.
  - Bağlantı fiziksel (paylaşımlı bellek, donanım veri yolu) ya da mantıksal düzeyde gerçeklenebilir. Mesaj geçirme, altta paylaşımlı belleği taşıyıcı olarak da kullanabilir.
- Gerçekleme (implementation) soruları (ekrandan, 00:35:00)
  - Bağlantılar nasıl kurulur (çekirdek düzeyinde mi, kullanıcı alanında mı)?
  - Bir bağlantı ikiden fazla işlemle ilişkilendirilebilir mi? Öyleyse mesajı kim alır (ilk okuyan, adanmış bir okuyucu ya da sistemin seçtiği işlem)?
  - İki işlem arasında kaç bağlantı olabilir? Tek yönlü bağlantılarla çift yönlü iletişim için iki bağlantı gerekir.
  - Bağlantının kapasitesi nedir (tampon alanı nasıl tanımlanır)?
  - Mesaj boyutu sabit mi, değişken mi?
  - Bağlantı tek yönlü (unidirectional) mü, çift yönlü (bidirectional) mü?
- Doğrudan (direct) iletişim
  - İşlemler birbirini açıkça adlandırır: `send(P, mesaj)` P işlemine gönderir, `receive(Q, mesaj)` Q'dan alır. Kimlik bir işlem kimliği (process ID) ya da başka bir tanımlayıcı olabilir.
  - Bağlantı otomatik kurulur; iki işlem arasında tam bir bağlantı olur, bir bağlantı tam iki işlemle ilişkilidir. Tek yönlü olabilir ama genellikle çift yönlü olması beklenir.
- Dolaylı (indirect) iletişim
  - Mesajlar posta kutularına (mailbox, port da denir) gönderilir ve oradan alınır. Her posta kutusunun benzersiz bir kimliği vardır; işlemler ancak bir posta kutusunu paylaşıyorlarsa haberleşebilir (ekrandan, 00:40:00).
  - Bağlantı yalnız ortak posta kutusu paylaşan işlemler arasında kurulur; bir bağlantı birçok işlemle ilişkili olabilir; bir işlem çifti birden fazla bağlantı paylaşabilir; bağlantı tek ya da çift yönlü olabilir.
  - İşlemler: posta kutusu oluşturma, posta kutusu üzerinden gönderme/alma, posta kutusunu yok etme. İlkeller `send(A, mesaj)` ve `receive(A, mesaj)` biçimindedir (ekrandan, 00:45:00).
  - Posta kutusu paylaşımı sorunu: P1, P2 ve P3 A posta kutusunu paylaşır; P1 gönderir, P2 ve P3 alır. Mesajı kim alır? Çözümler: bir bağlantıyı en fazla iki işlemle sınırlamak; aynı anda yalnız bir işlemin receive yapmasına izin vermek; alıcıyı sistemin keyfi seçmesi ve göndericiye alıcının bildirilmesi (ekrandan, 01:10:00).
- Eşzamanlama (synchronization)
  - Mesaj aktarımı bloklayan (blocking, eşzamanlı) ya da bloklamayan (non-blocking, eşzamansız) olabilir.
  - Bloklayan receive, mesaj gelene kadar bekler; bloklamayan receive mesaj yoksa hemen devam eder. Derste send çoğu zaman bloklamayan diye anlatıldı.
- Tamponlama (buffering)
  - Bağlantıdaki mesajlar bir kuyrukta tutulur. Üç seçenek vardır:
  - Sıfır kapasite: tampon yoktur, gönderici alıcıyla buluşana kadar bekler (rendezvous, "randevu"); send bloklayan olur.
  - Sınırlı kapasite: $n$ mesajlık tampon; yer olduğu sürece send bloklamaz, tampon dolunca bloklar.
  - Sınırsız kapasite: gönderici hiç beklemez; ama bu gerçeklenebilir değildir.
- IPC sistem örnekleri
  - POSIX paylaşımlı bellek: `shmget` ile segment oluşturulur, `shmat` ile işlemin adres alanına bağlanır, `sprintf` ile yazılır, `shmdt` ile ayrılır, sonunda bellek yok edilir (ekrandan, 01:15:00).
  - Mach (macOS): mesajlaşma `msg_send` ve `msg_receive` ile, posta kutuları (portlar) `port_allocate` ile oluşturulur, sonra serbest bırakılır.
  - Windows: yerel yordam çağrısı (Local Procedure Call, LPC) mekanizması mesaj geçirme üzerinden çalışır; bağlantı portu ve istemci/sunucu portları ile iletişim kurulur.
- İstemci-sunucu iletişimi
  - Soket (socket): iletişimin uç noktasıdır; IP adresi ile port numarasının birleşimidir. Örneğin `161.25.19.8:1625`, `161.25.19.8` makinesindeki 1625 numaralı portu gösterir. İletişim bir soket çifti arasında olur (ekrandan, 01:20:00).
  - Uzak yordam çağrısı (Remote Procedure Call, RPC): mesajla birlikte karşı tarafta çağrılacak yordam da belirtilir; istek gönderilir, sonuç döner. Nesne yönelimli karşılığı Java'daki uzak metot çağrısıdır (Remote Method Invocation, RMI).
  - Stub: yerelde adı bilinen ama gerçek gerçeklemesi karşı tarafta olan "gölge" yapıdır (ağ dünyasında proxy). Parametrelerin uzağa gönderilebilecek biçimde paketlenmesine marshalling, açılmasına unmarshalling denir; Java'da bunlara serialize/deserialize denir.
- Pipe'lar
  - İki işlemin haberleşmesini sağlayan bir kanal (conduit). Sorular: tek yönlü mü çift yönlü mü, çift yönlüyse yarı mı tam çift yönlü (half/full-duplex) mü, işlemler arasında ebeveyn-çocuk ilişkisi gerekli mi, ağ üzerinden kullanılabilir mi (ekrandan, 01:25:00)?
  - Sıradan pipe: Unix'in ilk IPC yapılarındandır; yalnız ebeveyn-çocuk ilişkisindeki işlemler arasında kullanılır. Ebeveyn `fork` çağırmadan önce pipe oluşturur; `fork` sonrası çocuk da aynı dosya tanımlayıcılarını (`fd[0]` okuma ucu, `fd[1]` yazma ucu) devralır. Karışıklığı önlemek için her iki tarafta birer uç kapatılır, böylece tek yönlü kanal elde edilir. Çift yönlü iletişim için iki pipe gerekir.
  - Adlandırılmış pipe (named pipe, FIFO): bir adı vardır ve dosya sistemi üzerinden gösterilir; ebeveyn-çocuk ilişkisi gerekmez, birden çok işlem kullanabilir; Unix ve Windows'ta vardır (ekrandan, 01:30:00). Veri dosya sisteminde tutulmaz, çekirdek bellek üzerinden aktarır. Unix'te `ls` çıktısında FIFO dosyaları `p` ile gösterilir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Paylaşımlı bellek mi, mesaj geçirme mi daha hızlı?
  - Aynı makinede ve aynı işletim sisteminde ise paylaşımlı bellek büyük olasılıkla çok daha hızlıdır, çünkü bellek erişimi zaten hızlıdır ve çekirdek, paylaşılan alanı verdikten sonra haberleşmenin yönetimine karışmaz. Yönetimi haberleşen uygulamalar kendisi yapar.
  - Mesaj geçirmede çekirdek, yerel ya da uzak sistemde olsun, işin içindedir ve haberleşmeyi işletim sistemi yönetir.
  - Mesaj geçirme bağımsız sistemler arasında da kullanılabilir. Uzak sistemleri belleklerini birbirine bağlayarak (sıkı bağlı, dağıtık bellek) bağlamak mümkünse paylaşımlı bellek daha hızlı olabilir, ama bunun ciddi bir maliyeti vardır. Hangisinin daha iyi olduğu tamamen senaryoya bağlıdır.
- Mesaj geçirmenin modülerliği
  - Uygulama mesaj geçirme üzerine kurulursa aynı makinede de farklı makinelerde de çalışır. Yerelde altta paylaşımlı bellek kullanılarak hızlandırılabilir; başka sisteme geçildiğinde yalnız alt katman değişir.
- Mesaj boyutu tasarım kararı
  - Sabit boyut işletim sistemi tarafında gerçeklemeyi ve mesaj yönetimini kolaylaştırır. Değişken boyut programcının işini kolaylaştırır ama işletim sistemi tarafını zorlaştırır.
- Üretici-tüketici problemi bir problem ailesidir
  - Bire bir, bire çok, çoka bir ve çoka çok üretici/tüketici durumları ayrı problemler olarak değil, üretici-tüketici probleminin alt başlıkları olarak ele alınır. İki işlem arasında birden fazla bağlantı olması "çoka çok" anlamına gelmez; çoka çok için herhangi bir tüketicinin zamanla farklı üreticilere bağlanabilmesi gerekir.
- Posta kutusundaki mesaj alındıysa alınmıştır
  - Özel bir şey yapılmadıkça bir mesajı bir alıcı aldıktan sonra diğer alıcı aynı mesajı göremez. Mesajın bütün alıcılara kopyalanması (broadcast) mümkündür ama gerçeklemeyi karmaşıklaştırır. Mühendislikte ilke "keep it simple"dır.
  - Posta kutusundan mesajlar geliş sırasıyla ya da önceliğe göre alınabilir.
- Rendezvous teriminin anlamı
  - Sıfır kapasiteli tamponla mesajlaşma anlamına gelen teknik bir terimdir; gündelik anlamdaki randevu değildir.
- Slaytlardaki yazım hataları
  - Üretici slaytında yanlışlıkla `count` yazılmıştır; satır o yüzden anlamsız görünür.
  - POSIX paylaşımlı bellek slaytında alt çizgiler düşmüştür: `segment_id`, `shared_memory`, `IPC_PRIVATE`, `S_IRUSR`, `S_IWUSR` olmalıdır.
- Pipe uçları
  - Pipe'ın iki ucu her iki tarafta da açık bırakılamaz. Çocuktan ebeveyne yazılacaksa ebeveynde okuma ucu, çocukta yazma ucu açık bırakılır; tersi için tersi yapılır. Çift yönlü iletişim için iki pipe gerekir.

## Kısa Tekrar Notları

- İşbirliği nedenleri: bilgi paylaşımı, hızlanma, modülerlik, kolaylık.
- IPC modelleri: paylaşımlı bellek (ortak alan, yönetim uygulamada) ve mesaj geçirme (bağlantı, yönetim çekirdekte).
- Sınırlı tamponda `in == out` boş tampon demektir; indisler `% BUFFER_SIZE` ile dairesel ilerler.
- Mesaj geçirme ilkelleri: `send(message)`, `receive(message)`.
- Doğrudan iletişim: `send(P, m)` / `receive(Q, m)`, iki işlem arasında tek bağlantı.
- Dolaylı iletişim: posta kutusu (port); `send(A, m)` / `receive(A, m)`; bağlantı birçok işlemle ilişkili olabilir.
- Paylaşılan posta kutusunda alıcı belirleme: en fazla iki işlem, tek seferde bir receive ya da sistemin seçmesi.
- Bloklayan/bloklamayan send ve receive.
- Tamponlama: sıfır (rendezvous), sınırlı, sınırsız (gerçekçi değil).
- POSIX paylaşımlı bellek: `shmget`, `shmat`, `shmdt`, sonra yok etme.
- Mach: `msg_send`, `msg_receive`, `port_allocate`. Windows: LPC.
- Soket = IP adresi + port; iletişim bir soket çifti arasındadır.
- RPC: stub (proxy), marshalling/unmarshalling; Java'da RMI, serialize/deserialize.
- Sıradan pipe: ebeveyn-çocuk, tek yönlü, `fd[0]` okuma, `fd[1]` yazma.
- Adlandırılmış pipe (FIFO): adı var, ebeveyn-çocuk ilişkisi gerekmez, birden çok işlem kullanabilir.

## Detaylı Açıklamalar

- İşbirliğinin değeri
  - Bağımsız işlemler kimseyi beklemediği için ilk bakışta daha verimli görünür. Ama bir iş parçalara ayrılabiliyorsa parçalar işbirliği yapan işlemlere atanarak iş hızlanır. Ayrıca iş modüler hale gelir ve parçalardan birindeki hata bütün sistemi çökertmez; tarayıcıda sekme başına ayrı renderer işlemi kullanılması bunun örneğidir.
- Sınırlı tampon kodu
  - Tüketici kodu (ekrandan, 00:25:00):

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

  - Üreticinin mantığı derste sözlü anlatıldı: tampon doluysa bekle, değilse `buffer[in]` gözüne koy ve `in` değerini modüler artır. <!-- BELİRSİZ: üretici ve paylaşılan veri slaytlarının karesi yok; slayttaki "count" yazım hatalı satırın tam metni görülemedi. -->
- Mesaj geçirmede tasarım kararları
  - Bağlantının nerede kurulacağı, kaç işlemle ilişkilendirileceği, iki işlem arasında kaç tane olacağı, kapasitesi, mesaj boyutu ve yönü birer tasarım kararıdır. Örneğin bağlantılar tek yönlü seçilirse iki işlemin karşılıklı konuşması için iki bağlantı gerekir: A'dan B'ye biri, B'den A'ya diğeri.
- Posta kutusu benzetmesi
  - Dolaylı iletişim bir apartmandaki posta kutusuna benzer: her gün farklı mektuplar (banka ekstresi, fatura, el ilanı) gelir ve kutuda birikir. Ev kutusunun kapasitesi sınırlıdır, yani sınırlı tampondur. Mektuplar geliş sırasıyla ya da önceliğe göre (örneğin resmi bir tebligat önce) alınabilir. Bir kişi mektubu aldıktan sonra arkadan gelen aynı mektubu bulamaz.
- Socket programlama ile IPC ilişkisi
  - Socket programlama, IPC'nin üzerine giydirilmiş farklı bir erişim katmanıdır: altta haberleşme protokolü, üstte erişim biçimi belirlenmiştir. Örnekteki protokol TCP/IP'dir ama tek seçenek değildir. Her iki taraftaki soket kendi IP adresi ve portu ile karşı tarafın IP adresi ve portundan oluşan dörtlü bilgiyi içerir.
- RPC'nin tarihi ve mantığı
  - Socket programlama bugünkü kadar yaygınlaşmadan önce en yaygın yöntem RPC idi; nesne yönelimli programlamayla RMI'ya dönüştü ve Java ile çok yaygınlaştı. Temel fikir, uzak bir işleme gönderilen mesajın boşuna gönderilmemesi, üzerinde bir işlem yapılıp sonucun döndürülmesidir (istek-cevap).
- Adlandırılmış pipe'ın kalıcılığı
  - Sıradan pipe'a başvurulabilecek bir ad yoktur ve işlem içinde yaşar. Adlandırılmış pipe dosya sisteminde görünür ve sistem yeniden başlasa bile silinmez; erişim haklarına göre işlemler okuyup yazabilir. Mesajlar çekirdek düzeyinde, pipe'ın kendisi dosya sistemi düzeyinde tutulur.
  - Ders sonrası not: slayt adlandırılmış pipe'larda iletişimin çift yönlü olduğunu söyler. Büyük olasılıkla UNIX'te FIFO'lar yarı çift yönlüdür (half-duplex; genellikle tek yönde kullanılır), Windows'taki adlandırılmış pipe'lar ise tam çift yönlüdür (full-duplex).

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
