# Ders 10 Çalışma Özeti: POSIX Semaforları, Mesaj Kuyrukları, Paylaşılan Bellek ve İş Parçacıkları

## Genel Konular

- Semafor yapısı ve senkronizasyon
  - Semafor, işletim sisteminin oluşturduğu, bir tam sayı alanı ve bir işaretçi (bekleme kuyruğu) alanı olan bir kayıt yapısıdır. Slayttaki tanıma göre birden çok prosesin paylaştığı bir veri yapısıdır ve çoğunlukla birden çok proses ortak, paylaşılamayan bir kaynağa eriştiğinde işlemleri senkronize etmek için kullanılır (ekrandan, 00:10:00).
  - Ortak kaynaklar üzerinde değişiklik yapılırken çakışma olmaması için senkronizasyonda kullanılır.
  - Tam sayı değeri, kaynağa aynı anda kaç prosesin erişebileceğini gösterir; tek prosese izin verilecekse değer 1 olur.
  - Semaforlarla starvation (açlık) ve deadlock (kilitlenme) durumlarından kaçınılmaya çalışılır.
- Starvation ve deadlock
  - Starvation: kaynağa erişmek isteyen proseslerin bu erişimi bir türlü elde edememesi.
  - Deadlock örneği: P1 kaynak 1'i, P2 kaynak 2'yi tutar; P1 kaynak 2'yi, P2 kaynak 1'i bekler. İkisi de elindekini bırakmadığı için ikisi de sonsuza dek askıda kalır.
- İsimli (named) POSIX semaforları
  - `sem_open`: semaforu oluşturur ya da açar.
  - `sem_wait`: değer sıfırdan büyük olana kadar semaforun bekleme kuyruğunda bekler, sonra değeri 1 azaltıp devam eder.
  - `sem_post`: değeri 1 artırır; kaynakla işi biten proses bekleyen başka bir prosesin devam etmesini sağlar.
  - `sem_unlink` ve `sem_close`: semaforun düzenli biçimde kaldırılması için kullanılır.
- İsimsiz (unnamed) POSIX semaforları
  - Ortak bir bellek alanına erişimin mümkün olduğu her senaryoda kullanılabilir.
  - İsimlilere ek olarak `sem_init` ve `sem_destroy` fonksiyonları kullanılır.
- Semafor örneği (iki proses, `mutex` adlı semafor)
  - A prosesi semaforu `sem_open(SEM_NAME, O_CREAT, 0644, 1)` ile başlangıç değeri 1 olacak şekilde oluşturur; B prosesi var olan semaforu `sem_open(SEM_NAME, 0, 0644, 0)` ile açar (ekrandan, 00:15:00).
  - Her proses 10 tur boyunca `sem_wait(mutex)` ile bekler, kritik bölgeye girdiği ve çıktığı zamanı `time(&t)` ile alıp yazdırır, sonra `sem_post(mutex)` yapar ve uyur (A `sleep(3)`, B `sleep(2)`). Sonunda `sem_close(mutex)` çağrılır, A ayrıca `sem_unlink(SEM_NAME)` çağırır.
  - Çıktıda iki prosesin kritik bölgede aynı anda bulunmadığı, biri bitince diğerinin girdiği görülür.
- POSIX mesaj kuyrukları
  - `mq_open` ile oluşturulur; ad `/` ile başlamalı ve başka `/` içermemelidir.
  - Bayraklar: `O_CREAT` (yoksa oluştur), `O_EXCL` (zaten varsa -1 döndür, hata ver), `O_NONBLOCK` (bloklanmadan çalış).
  - `mq_attr` yapısı: `mq_maxmsg` (en çok mesaj sayısı), `mq_msgsize` (bir mesajın bayt cinsinden en büyük boyu), `mq_flags`, `mq_curmsgs` (kuyruktaki mesaj sayısı). `mq_flags`, `mq_open` tarafından dikkate alınmaz.
  - `mq_send(mqdes, msg_ptr, msg_len, msg_prio)`: kuyruk tanımlayıcısı, mesajı tutan karakter dizisi, mesaj uzunluğu ve öncelik. Önceliği yüksek mesaj önce okunur.
  - `mq_receive`: okunan mesajın bayt cinsinden boyunu döndürür, hatada -1 döner.
  - Kuyruklar ve içerikleri kalıcıdır; yazıcı ve okuyucu kuyruğu aynı anda açık tutmak zorunda değildir.
  - `mq_notify`: kuyruk boştan doluya geçince kayıtlı tek bir prosese haber verir; aynı anda yalnız bir proses kayıtlı olabilir. Değiştirmek için önce mevcut kayıt `mq_notify` ile `sigev` argümanı `NULL` verilerek kaldırılır, sonra bildirim başka bir prosesle ilişkilendirilir (ekrandan, 00:30:00).
  - `mq_getattr` / `mq_setattr`: öznitelikleri okur / `O_NONBLOCK` bayrağını değiştirir; diğer değişiklikler etkisizdir.
  - `mq_timedsend` / `mq_timedreceive`: `timespec` zaman aşımı parametresi alan sürümlerdir.
- POSIX paylaşılan bellek
  - `shm_open` (bayraklar: `O_RDONLY`, `O_RDWR`, `O_CREAT`, `O_EXCL`, `O_TRUNC`), `ftruncate`, `mmap`, `munmap`, `shm_unlink`.
  - `ftruncate`: istenen uzunluk mevcut dosyadan büyükse dosya büyütülür, boş kısımlar sıfırla doldurulur; küçükse dosya küçültülür.
  - `mmap(addr, len, prot, flags, fd, offset)` (ekrandan, 00:35:00): paylaşılan bellek nesnesinin `offset`'ten başlayan, verilen uzunluktaki bölgesini prosesin adres alanına eşler; `addr` genelde 0 (NULL) verilir, adresi işletim sistemi seçer.
  - Koruma: `PROT_EXEC`, `PROT_NONE`, `PROT_READ`, `PROT_WRITE` (derste bir de "no cache" seçeneği geçti). Bayraklar: `MAP_FIXED`, `MAP_PRIVATE`, `MAP_SHARED`.
  - `munmap` eşlemeyi kaldırır, ama çoğunlukla kullanılmaz; yürütme sonunda `shm_unlink` çağrılır. Nesne, ona bağlı proses kaldıkça yaşar.
- Thread ve proses karşılaştırması
  - `fork` ile yaratılan proses, ana prosesin bütün adres alanının kopyasını alır; bu yüzden fork ile yeni proses oluşturmak zaman ve bellek açısından pahalıdır. Thread ("hafif proses") ise oluşturulduğu prosesin adres alanı içinde yaşar, çok bellek ve başlatma süresi gerektirmez (ekrandan, 00:40:00).
  - Her threadin kendi thread ID'si, yığını (stack), yazmaçları ve program sayacı vardır; aynı prosesin threadleri belleği paylaşır, bu yüzden senkronizasyon gerekir.
  - `pthread_create` thread oluşturur; başarılıysa 0 döner. `pthread_self` çağıran threadin ID'sini verir.
  - Örnek: program 4 thread oluşturur, hepsinin bitmesini bekler; her thread ID'siyle bittiğini yazar, en sonda bütün threadlerin bittiği yazılır.
- Paylaşılan değişken sorunu ve mutex
  - İki thread aynı değişkene aynı anda yazarsa en son yazanın değeri kalır, güncellemeler kaybolur; program çalışsa da yanlış sonuç üretebilir.
  - Çözüm karşılıklı dışlamadır. Slayttaki genel fikir: global değişkenlere erişmeden önce kilitle, iş biter bitmez kilidi aç; paylaşılan soket tanımlayıcıları da global değişken gibi ele alınmalıdır (ekrandan, 00:45:00).
  - Mutex ile işleyiş: mutex `lock` edilemiyorsa thread askıya alınır, kaynak boşalınca uyanır, kritik bölgeye girer; işi bitince `unlock` ile mutex'i serbest bırakır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Semaforun tam sayı değeri, kaynağa aynı anda izin verilen proses sayısıdır.
  - Tek bir prosesin değişiklik yapmasına izin verilecekse değer 1 olur.
- `sem_wait` / `sem_post` çifti kritik bölgeyi korur.
  - Semaforu kapamayan proses `sem_wait` içinde askıda kalır; değer 1 olunca uyanır ve devam eder.
- Mesaj kuyruğunda öncelik sırası.
  - En yüksek öncelikli mesaj, gönderilme sırasından bağımsız olarak ilk okunur.
- Dolu/boş kuyruğu döngüyle sürekli yoklamak işlemciyi yorar.
  - Bunun yerine `mq_notify` ile mesaj geldiğinde haber alınır.
- Kaynakları silmenin düzenli yolu `unlink` fonksiyonlarıdır (`sem_unlink`, `mq_unlink`, `shm_unlink`).

## Kısa Tekrar Notları

- Semafor = tam sayı + bekleme kuyruğu işaretçisi.
- `sem_wait`: değer > 0 olana kadar bekle, sonra azalt. `sem_post`: değeri 1 artır.
- İsimli semafor: `sem_open`, `sem_close`, `sem_unlink`. İsimsiz semafor: `sem_init`, `sem_destroy`.
- Deadlock: iki proses birbirinin tuttuğu kaynağı bekler.
- Mesaj kuyruğu adı `/ad` biçimindedir.
- `O_CREAT` yoksa oluşturur, `O_EXCL` varsa hata verdirir, `O_NONBLOCK` bloklanmayı kapatır.
- `mq_attr`: `mq_maxmsg`, `mq_msgsize`, `mq_flags`, `mq_curmsgs`.
- `mq_receive` okunan bayt sayısını ya da -1 döndürür; en yüksek öncelikli mesaj önce gelir.
- Mesaj kuyrukları kalıcıdır.
- `mq_notify` yalnız bir prosese haber verir.
- `mq_setattr` yalnız `O_NONBLOCK`'u değiştirir.
- Paylaşılan bellek: `shm_open` → `ftruncate` → `mmap` → kullan → `munmap` / `shm_unlink`.
- `MAP_SHARED` değişiklikleri nesneyle paylaşır, `MAP_PRIVATE` paylaşmaz.
- Thread, prosesin adres alanını paylaşır; kendi ID, stack, yazmaç ve PC'si vardır.
- Paylaşılan değişkene eşzamanlı yazma güncelleme kaybına yol açar; mutex `lock`/`unlock` ile korunur.

## Detaylı Açıklamalar

- Semaforların mantığı
  - Bir kaynağı korumak için değeri 1 olan bir semafor kullanıldığında, `sem_wait` çağıran ilk proses değeri 0'a çeker ve kritik bölgeye girer. Bu sırada `sem_wait` çağıran diğer proses değerin 0 olduğunu görür ve semaforun bekleme kuyruğuna girer. İlk proses işini bitirip `sem_post` yaptığında değer 1 olur, bekleyen proses uyanır ve kendi işini yapar. Derste gösterilen iki prosesli örnekte her proses kritik bölgeye giriş ve çıkış zamanlarını yazdırmış; çıktıda zaman aralıklarının hiç çakışmadığı görülmüştür.
  - Derste semafor değerinin sıfır verilmesinin anlamsız olduğu söylendi. Ders sonrası not: büyük olasılıkla bu, karşılıklı dışlama (mutex) amaçlı kullanım için söylenmiştir. 0 başlangıç değeri POSIX'te geçerlidir ve bir prosesin başka bir prosesin sinyalini beklemesi (sıralama) için sık kullanılır.
  - Derste starvation, "kaynak müsait olduğu hâlde hiçbir prosesin erişememesi" diye tanımlandı. Ders sonrası not: yaygın tanım, bir prosesin, diğerleri ilerlerken kaynağa süresiz olarak erişememesidir.
- Semaforun kaldırılması
  - Derste her prosesin işi bitince semaforu `sem_unlink` ile işaretlediği, hepsi işaretleyince `sem_close` ile silindiği anlatıldı. Ders sonrası not: POSIX'te sıra terstir. `sem_close` yalnız çağıran prosesin semaforla bağlantısını kapatır; `sem_unlink` semaforun adını kaldırır, semafor ise onu açık tutan bütün prosesler kapatınca yok edilir. Derste gösterilen örnek kodda da A prosesi sonda önce `sem_close`, sonra `sem_unlink` çağırır (ekrandan, 00:15:00). Aynı ilişki `mq_close`/`mq_unlink` için de geçerlidir.
- Mesaj kuyruğu örneği
  - Gönderici kuyruğu açar, açılıp açılmadığını kontrol eder, o anki zamanı alır ve "Hello from process <PID>" biçiminde bir mesaj hazırlar. Mesaj `mq_send` ile kuyruk tanımlayıcısı, içerik, boy ve öncelikle gönderilir, sonra `mq_close` çağrılır. Örnekte üç mesaj farklı önceliklerle gönderildi; bunlardan birinin önceliği 110'du.
  - Alıcı kuyruğu `mq_open(MSGQOBJ_NAME, O_RDWR)` ile açar ve `mq_getattr(msgq_id, &msgq_attr)` ile öznitelikleri okur (ekrandan, 00:25:00). Bu fonksiyon değer döndürmez, verilen `mq_attr` değişkeninin içini doldurur. Ekrandaki çıktıya göre `/test` kuyruğu en çok 10 mesaj tutabiliyor, bir mesaj en çok 8192 bayt olabiliyor ve kuyrukta 3 mesaj var. `mq_receive(msgq_id, msgcontent, MAX_MSG_LEN, &sender)` çağrısı "Received message (56 bytes) from 110: Hello from process 5015 (...)" çıktısını verdi; buradaki 110, `mq_receive`'in son argümanına yazılan önceliktir. Bu, en yüksek öncelikli mesajdı (ekrandan, 00:25:00). Bu nedenle mesaj, gönderilme sırasına bakılmadan kuyruğun önüne geçmişti.
  <!-- BELİRSİZ: Gönderilen öteki iki mesajın öncelikleri (altyazıda "11" ve "17" gibi duyuluyor) gönderici çıktısının karesi olmadığı için doğrulanamadı. -->
- Fork ve mesaj kuyruğu
  - Derste, fork ile yaratılan alt prosese mesaj kuyruğunun aktarılamadığı, alt proseste `mq_open` ile yeniden açılması gerektiği söylendi. Ders sonrası not: Linux ve POSIX belgelerine göre alt proses, ana prosesin açık mesaj kuyruğu tanımlayıcılarının kopyalarını devralır. Derste söylenen bu kısıt büyük olasılıkla `exec` sonrası durum ya da yeniden açma önerisiyle karıştırılmıştır.
- Boş kuyruk, bloklama ve bildirim
  - Normal (bloklu) kipte boş kuyruktan okumaya çalışan proses, mesaj gelene kadar bloklanır. Ders sonrası not: derste bloklanan prosesin -1 döndürdüğü söylendi; -1 (`EAGAIN`) yalnız `O_NONBLOCK` kipinde, kuyruk boşken hemen döner.
  - Mesaj gelip gelmediğini döngüde yoklamak işlemciyi boşuna meşgul eder. `mq_notify` ile kuyruk boştan doluya geçtiğinde kayıtlı prosese bildirim gönderilir. Birden çok prosese bildirim gitseydi mesajı hangisinin okuyacağı karışacağı için aynı anda yalnız bir proses kaydedilebilir. Başka bir prosese geçmek için önce mevcut kayıt kaldırılır.
- Zamanlı gönderme ve alma
  - Derste `mq_timedsend`/`mq_timedreceive` fonksiyonlarındaki `timespec` süresinin, o süre içinde okunmayan mesajı kuyruktan silmek için kullanıldığı söylendi. Ders sonrası not: bu süre, kuyruk doluyken gönderme ya da boşken alma çağrısının en çok ne kadar bekleyeceğini belirler; süre dolunca çağrı `ETIMEDOUT` hatasıyla döner, mesaj silinmez.
- Paylaşılan bellek
  - Paylaşılan bellek, prosesleri birbirine bağlayan kalıcı bir nesne gerektirir. `shm_open` bu nesneyi oluşturur ya da açar; `ftruncate` boyunu ayarlar; `mmap` nesneyi prosesin adres alanına eşler ve eşlenen adresi döndürür.
  - Derste `ftruncate` önce doğru anlatıldı, özet cümlesinde ise tersi söylendi ("verilen uzunluktan büyükse küçültülür"). Ders sonrası not: doğrusu, verilen uzunluk mevcut boydan büyükse dosya büyür ve sıfırla doldurulur, küçükse kesilir.
  - Derste `PROT_EXEC` "belleği okuyabilir" diye açıklandı. Ders sonrası not: `PROT_EXEC`, sayfaların çalıştırılabilir olduğunu belirtir. Okuma izni `PROT_READ` ile verilir.
  - `MAP_FIXED` eşlemenin tam olarak verilen adrese yapılmasını ister. `MAP_SHARED` ile yapılan değişiklikler nesneyle ve öteki proseslerle paylaşılır, `MAP_PRIVATE` ile paylaşılmaz.
  - Örnekte gönderici paylaşılan bellek nesnesini oluşturup boyunu ayarlamış ve eşlemiştir. Eşleme başarısızsa hata verilir. Ardından 56 baytlık bölgeye bir mesaj türü ve rastgele bir içerik yazılmıştır. Alıcı aynı nesneyi açıp eşlemiş, bölgenin boyunu (56 bayt) almış, mesaj türünü ve içeriği okumuştur.
  <!-- BELİRSİZ: Paylaşılan bellek nesnesinin adı altyazıda "foo 1423" gibi duyuluyor; gönderici/alıcı kodunun karesi yok. -->
- Threadler ve mutex
  - Fork bütün adres alanını kopyalarken thread, prosesin adres alanını paylaşır. Bu yüzden threadler arası iletişim kolaydır, ama paylaşılan değişkenlere eşzamanlı erişim yarış durumuna yol açar. Örneğin iki thread aynı değişkene farklı değerler yazarsa en son yazan kazanır ve hesap tutarsızlaşır.
  - Mutex ile karşılıklı dışlama sağlanır. `lock` çağıran thread, mutex başka bir threaddeyse askıya alınır. Mutex boşalınca uyanır, kritik bölgeye girer ve işi bitince `unlock` ile mutex'i bırakır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
