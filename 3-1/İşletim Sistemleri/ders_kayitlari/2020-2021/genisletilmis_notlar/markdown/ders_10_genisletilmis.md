# Ders 10 Genişletilmiş Notu: POSIX Semaforları, Mesaj Kuyrukları, Paylaşılan Bellek ve İş Parçacıkları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Semafor yapısı, starvation ve deadlock
- 2. İsimli ve isimsiz POSIX semaforları
- 3. POSIX mesaj kuyrukları
- 4. POSIX paylaşılan bellek
- 5. Threadler ve prosesler
- 6. Paylaşılan değişkenler ve mutex

## 1. Semafor yapısı, starvation ve deadlock

### 1.1 Semafor nedir

Semafor, işletim sisteminin oluşturduğu ve iki alandan oluşan bir kayıt yapısıdır: bir tam sayı değeri ve bir işaretçi. İşaretçi, semaforu bekleyen proseslerin kuyruğunu gösterir. Slayttaki tanıma göre semafor, birden çok prosesin paylaştığı bir veri yapısıdır ve çoğunlukla birden çok proses ortak, paylaşılamayan bir kaynağa eriştiğinde işlemleri senkronize etmek için kullanılır (ekrandan, 00:10:00). Birden çok proses ortak bir kaynak (paylaşılan değişken, bellek bölgesi, dosya) üzerinde değişiklik yaparken çakışma olmaması gerekir; semafor bu erişimi düzenler.

Semaforun tam sayı değeri, kaynak üzerinde aynı anda değişiklik yapmasına izin verilen proses sayısını tutar. Bir kaynakta aynı anda yalnız bir prosesin değişiklik yapması isteniyorsa semaforun değeri 1 olur. Bir proses bu 1 değerini görünce kaynağa erişir ve semaforun değerini 0'a çeker. Kaynağa erişmek isteyen başka bir proses 0 değerini görür ve kaynakla şu an başka bir prosesin uğraştığını anlar.

Derste, semafora başlangıç değeri olarak 0 vermenin anlamsız olduğu, çünkü hiçbir prosesin bu durumda kaynağa erişemeyeceği söylendi.

> **Ders sonrası not:** Bu ifade karşılıklı dışlama amacıyla kullanılan semaforlar için doğrudur. Ancak 0 başlangıç değeri POSIX'te geçerlidir ve sık kullanılır: bir proses `sem_wait` ile beklerken başka bir proses işini bitirince `sem_post` yaparak onu uyandırır. Böylece iki proses arasında sıra (olay bildirimi) kurulur.

Semaforlarla starvation ve deadlock gibi çoklu programlama sorunlarından kaçınılmaya çalışılır (ekrandan, 00:10:00).

### 1.2 Starvation (açlık)

Derste starvation şöyle anlatıldı: bir kaynak ve ona erişmek isteyen birden çok proses vardır; buna rağmen proseslerin hiçbiri kaynağa erişemez.

> **Ders sonrası not:** Yaygın tanımda starvation, bir prosesin, diğer prosesler ilerlemeye devam ederken kaynağa süresiz olarak erişememesidir (örneğin hep başka proseslerin öncelikli seçilmesi yüzünden). Bütün proseslerin birbirini beklemesi ise deadlock'tur.

### 1.3 Deadlock (kilitlenme)

Derste deadlock için şu örnek kuruldu:

- İki proses (P1, P2) ve iki kaynak (kaynak 1, kaynak 2) vardır. Her proses işini bitirmek için iki kaynağa birden ihtiyaç duyar.
- P1 kaynak 1'i, P2 kaynak 2'yi alır.
- P1 işini bitirmek için kaynak 2'yi bekler ve kendini askıya alır.
- P2 de kaynak 1'i bekler ve kendini askıya alır.
- İki proses de elindeki kaynağı bırakmadan ötekini beklediği için ikisi de sonsuza dek askıda kalır. Bu durum deadlock'tur.

## 2. İsimli ve isimsiz POSIX semaforları

POSIX semaforları isimli ve isimsiz olmak üzere iki biçimde incelendi.

### 2.1 İsimli semaforlar

İsimli semaforlarda kullanılan temel fonksiyonlar şunlardır:

- `sem_open`: semafor yapısını oluşturur (ya da var olanı açar).
- `sem_post`: semaforun değerini 1 artırır. Semaforu kullanan proses işini bitirince bunu çağırır; böylece başka bir prosesin semaforu kullanabileceği bildirilir.
- `sem_wait`: semaforun değeri sıfırdan büyük oluncaya kadar semaforun bekleme kuyruğunda bekler. Örneğin değer 0 ise proses, değer 1 olana kadar sıraya girer.
- `sem_unlink` ve `sem_close`: semaforun kaldırılmasında kullanılır.

Semaforun silinmesi şu soruyla açıklandı: bir semaforu birçok proses kullanıyorsa, bir proses "siliyorum" dediğinde diğerlerine ne olacak? Bunu düzenli yapmak için derste şu yöntem anlatıldı: her proses işi bitince `sem_unlink` ile "benim bu semaforla işim bitti" diye işaret koyar; semaforu kullanan bütün prosesler bu işareti koyunca semafor `sem_close` ile silinir.

> **Ders sonrası not:** POSIX'te iki fonksiyonun rolü derste anlatılanın tersidir. `sem_close`, yalnız çağıran prosesin semaforla bağlantısını kapatır. `sem_unlink` ise semaforun adını sistemden kaldırır; semaforun kendisi, onu açık tutan bütün prosesler `sem_close` yapınca (ya da sonlanınca) yok edilir. Yani her proses kendi işi bitince `sem_close` çağırır, adı kaldırmak için bir kez `sem_unlink` çağrılır. Derste gösterilen örnek kodda da sıra böyledir: A prosesi sonda önce `sem_close`, sonra `sem_unlink` çağırır (ekrandan, 00:15:00).

### 2.2 İsimsiz semaforlar

İsimsiz semaforlar, ortak bir bellek alanına erişimin mümkün olduğu bütün senaryolarda kullanılabilir (örneğin aynı prosesin threadleri ya da paylaşılan bellekteki bir semafor). İsimli semaforlardaki fonksiyonlara ek olarak `sem_init` (başlatma) ve `sem_destroy` (yok etme) fonksiyonları kullanılır.

### 2.3 Semafor örneği: iki prosesin kritik bölgeye girişi

Slayttaki örnekte (`Ex_semA.c` ve `Ex_semB.c`) `mutex` adlı bir semafor kullanılır (ekrandan, 00:15:00). A prosesi semaforu oluşturur ve başlangıç değerini 1 yapar:

```c
//create & initialize semaphore
mutex = sem_open(SEM_NAME, O_CREAT, 0644, 1);
if (mutex == SEM_FAILED) {
    perror("unable to create semaphore");
    sem_unlink(SEM_NAME);
    exit(-1);
}

while (i < 10) {
    sem_wait(mutex);
    t = time(&t);
    printf("Process A enters the critical section at %d \n", t);
    t = time(&t);
    printf("Process A leaves the critical section at %d \n", t);
    sem_post(mutex);
    i++;
    sleep(3);
}
sem_close(mutex);
sem_unlink(SEM_NAME);
```

B prosesi var olan semaforu açar ve aynı döngüyü kendi adıyla çalıştırır:

```c
//create & initialize existing semaphore
mutex = sem_open(SEM_NAME, 0, 0644, 0);
if (mutex == SEM_FAILED) {
    perror("reader:unable to execute semaphore");
    sem_close(mutex);
    exit(-1);
}

while (i < 10) {
    sem_wait(mutex);
    t = time(&t);
    printf("Process B enters the critical section at %d \n", t);
    t = time(&t);
    printf("Process B leaves the critical section at %d \n", t);
    sem_post(mutex);
    i++;
    sleep(2);
}
sem_close(mutex);
```

Kodların akışı şöyledir:

- Semafor oluşturulur ve oluşturulup oluşturulamadığı `SEM_FAILED` ile kontrol edilir.
- Proses `sem_wait(mutex)` ile bekler. Semaforun değeri sıfırdan büyükse kritik bölgeye girer.
- Girdiği andaki zamanı alır ve "Process A enters the critical section at ..." diye yazdırır.
- Çıkış zamanını alıp "... leaves the critical section at ..." diye yazdırır.
- `sem_post(mutex)` ile semaforun değerini 1 artırır, sonra bir süre uyur (A 3 saniye, B 2 saniye).

İki proses `sem_wait`'i aynı anda çağırsa bile semaforu yalnız biri kapar. Semaforu kapamayan proses `sem_wait` içinde askıda kalır, çünkü semaforun değeri 0'dır. Değer 1 olduğu anda uyanır ve işine devam eder.

Ekrandaki terminal çıktılarında zamanlar Unix zaman damgası (saniye) olarak görülür. A prosesi 1376420554, 1376420557, 1376420560, 1376420563 ve 1376420566 saniyelerinde kritik bölgeye girip aynı saniyede çıkar; B prosesi ise 1376420556, 1376420558, 1376420560, ... saniyelerinde girip çıkar (ekrandan, 00:15:00). Her girişin hemen ardından aynı prosesin çıkışı gelir; kritik bölgede aynı anda iki proses bulunmaz. Prosesler bu şekilde senkronize çalışır.

## 3. POSIX mesaj kuyrukları

### 3.1 Kuyruğun oluşturulması: `mq_open`

Mesaj kuyruğu `mq_open` fonksiyonuyla oluşturulur; `mq_attr` yapısı `mq_open`'ın son argümanıyla gösterilir (ekrandan, 00:20:00). Kuyruk oluşturulurken en büyük mesaj boyu ve kuyruğun tutabileceği en çok mesaj sayısı belirtilmelidir.

- Ad parametresi bir `/` ile başlamalı ve başka `/` içermemelidir. Bunu bir dosya yolu gibi düşünebilirsiniz.
- Bayraklar:
  - `O_CREAT`: kuyruk daha önce yaratılmamışsa yaratır; yaratılmışsa var olan kuyrukla devam edilir.
  - `O_EXCL`: kuyruk zaten varsa çağrının başarısız olmasını (-1 dönmesini) sağlar. Kuyruğun önceden yaratılıp yaratılmadığını kontrol etmek için kullanılır.
  - `O_NONBLOCK`: kuyruğun bloklama olmadan çalışmasını sağlar. Normalde kuyrukta mesaj yokken okumaya çalışan proses bloklanır; bu kip açılırsa bloklanmaz.

### 3.2 `mq_attr` yapısı

`mq_attr` yapısında dört alan vardır:

- `mq_maxmsg`: kuyruğun tutabileceği en çok mesaj sayısı.
- `mq_msgsize`: bir mesajın bayt cinsinden en büyük uzunluğu.
- `mq_flags`: bayraklar. Slayta göre `mq_open` bu alanı kullanmaz (ekrandan, 00:20:00); ama kuyruk oluşturulduktan sonra `mq_getattr`/`mq_setattr` ile okunup değiştirilebilir.
- `mq_curmsgs`: o anda kuyrukta bulunan mesaj sayısı.

### 3.3 Kuyruğun kapatılması ve silinmesi

`mq_close` fonksiyonunun, işi biten mesaj kuyruğunun silinmesi için kullanıldığı söylendi. Semaforlardaki gibi, `mq_unlink` ile ilişkisi koparılmamış bir kuyruğun `mq_close` ile sonlandırılamayacağı anlatıldı: önce bütün kullanıcılar kuyruğu silinmek üzere işaretler, sonra kuyruk kapanır ve bellek boşalır.

> **Ders sonrası not:** POSIX'te `mq_close` yalnız çağıran prosesin kuyruk tanımlayıcısını kapatır, kuyruğu silmez. `mq_unlink` kuyruğun adını kaldırır; kuyruk, onu açık tutan bütün prosesler kapatınca yok edilir. İlişki semaforlardaki `sem_close`/`sem_unlink` ile aynıdır.

### 3.4 Kuyrukların kalıcılığı

Mesaj kuyrukları ve içerikleri kalıcıdır: bir kuyruk kapatıldığında içindeki mesajlar silinmez. Kuyruktan okuyacak ve kuyruğa yazacak proseslerin kuyruğu aynı anda açmasına gerek yoktur. Yazıcı mesajları ekleyip kuyruğu kapatabilir ve başka bir işle meşgulken okuyucu kuyruğu açıp mesajları okuyabilir.

### 3.5 Gönderme ve alma: `mq_send`, `mq_receive`

`mq_send` dört parametre alır:

- `mqdes`: mesaj kuyruğunun tanımlayıcısı.
- `msg_ptr`: mesajı tutan karakter dizisini gösteren işaretçi.
- `msg_len`: mesajın bayt cinsinden boyu.
- `msg_prio`: mesajın önceliği. Öncelik ne kadar yüksekse mesaj o kadar önce okunur.

`mq_receive` da benzer parametreler alır. Dönüş değeri okunan mesajın bayt cinsinden boyudur. Bu boy, kuyruk için belirlenen en büyük değeri aşamaz; bir sorun olursa fonksiyon -1 döner.

> **Ek bilgi (derste anlatılmadı):** `mq_receive` çağrısına verilen tampon boyu (`msg_len`) kuyruğun `mq_msgsize` değerinden küçükse çağrı `EMSGSIZE` hatasıyla başarısız olur. Bu yüzden alıcı tamponu genellikle `mq_getattr` ile öğrenilen `mq_msgsize` kadar ayrılır.

### 3.6 Örnek: gönderici ve alıcı

Gönderici tarafta şunlar yapılır:

- Kuyruk `mq_open` ile oluşturulur ve açılıp açılmadığı kontrol edilir.
- O anki zaman alınır.
- Mesaj içeriği, en büyük mesaj uzunluğu gözetilerek hazırlanır: "Hello from process" ifadesine prosesin ID'si ve zaman eklenir.
- Mesaj `mq_send` ile gönderilir: kuyruğun tanımlayıcısı, içerik, boy ve son parametre olarak öncelik.
- `mq_close` ile kuyruk kapatılır.

Çıktıda üç mesajın farklı önceliklerle gönderildiği görülür; bunlardan biri, 5015 numaralı prosesin mesajının önceliği olan 110'dur (alıcı çıktısından, ekrandan, 00:25:00).

<!-- BELİRSİZ: Öteki iki mesajın öncelikleri ve proses numaraları altyazıda "11", "17" ve "512/515/516" gibi duyuluyor; gönderici çıktısının karesi olmadığı için doğrulanamadı. -->

Alıcı tarafın kodu (`Ex_5_mq_takeone.c`) ekranda şöyledir (ekrandan, 00:25:00):

```c
/* opening the queue -- mq_open() */
msgq_id = mq_open(MSGQOBJ_NAME, O_RDWR);
if (msgq_id == (mqd_t)-1) {
    perror("In mq_open()");
    exit(1);
}

/* getting the attributes from the queue -- mq_getattr() */
mq_getattr(msgq_id, &msgq_attr);
printf("Queue \"%s\":\n\t- stores at most %ld messages\n\t\
- large at most %ld bytes each\n\t- currently holds %ld messages\n",
       MSGQOBJ_NAME, msgq_attr.mq_maxmsg, msgq_attr.mq_msgsize, msgq_attr.mq_curmsgs);

/* getting a message */
msgsz = mq_receive(msgq_id, msgcontent, MAX_MSG_LEN, &sender);
if (msgsz == -1) {
    perror("In mq_receive()");
    exit(1);
}
printf("Received message (%d bytes) from %d: %s\n", msgsz, sender, msgcontent);

/* closing the queue -- mq_close() */
mq_close(msgq_id);

mq_unlink(MSGQOBJ_NAME);
return 0;
```

Adım adım:

- Kuyruk `mq_open` ile okuma-yazma kipinde açılır; dönüş `(mqd_t)-1` ise hata verilir.
- `mq_getattr` ile öznitelikler alınır. Bu fonksiyona `mq_attr` değişkeninin adresi verilir; fonksiyon bir değer döndürmez, o andaki öznitelikleri bu değişkenin içine yazar. Böylece en çok mesaj sayısı (`mq_maxmsg`), en büyük mesaj boyu (`mq_msgsize`) ve kuyruktaki mesaj sayısı (`mq_curmsgs`) yazdırılır.
- `mq_receive` çağrılır; dönüş değeri `msgsz` değişkenine alınır. Değer -1 ise program çıkar. Son argüman `&sender`, okunan mesajın önceliğinin yazılacağı değişkendir.
- Kuyruk `mq_close` ile kapatılır ve `mq_unlink` ile adı kaldırılır.

Ekrandaki çıktı şöyledir (ekrandan, 00:25:00):

```text
Queue "/test":
        - stores at most 10 messages
                - large at most 8192 bytes each
        - currently holds 3 messages
Received message (56 bytes) from 110: Hello from process 5015 (at Fri Aug  9 07:34:05 2013
).
```

Kuyrukta en çok 10 mesaj saklanabilir, bir mesaj en çok 8192 bayt olabilir ve kuyrukta o anda 3 mesaj vardır. Gönderici üç mesaj göndermiş olduğu için bu beklenen sonuçtur. Okunan ilk mesaj 56 baytlıktır ve "from 110" ifadesindeki 110 bu mesajın önceliğidir. Bu mesaj, 5015 numaralı prosesin gönderdiği ve gönderilenler içinde en yüksek öncelikli olan mesajdır; bu yüzden gönderilme sırasına bakılmadan kuyruğun önüne geçmiş ve ilk okunmuştur.

> **Ek bilgi (derste anlatılmadı):** Linux'ta yeni bir mesaj kuyruğu öznitelik verilmeden oluşturulursa varsayılan değerler genellikle `mq_maxmsg = 10` ve `mq_msgsize = 8192` olur. Örnek çıktıdaki değerler büyük olasılıkla bu varsayılanlardır.

### 3.7 Fork ve mesaj kuyruğu

Normalde `fork` ile bir proses yaratıldığında ana prosesin adres alanı (global değişkenler, fonksiyonlar vb.) olduğu gibi kopyalanır. Bu yüzden ana proseste açılmış mesaj kuyruğunun alt proseste de bulunması beklenebilir. Derste bunun böyle olmadığı, mesaj kuyruğunun fork ile yaratılan alt proseslere devredilemediği ve alt proseste `mq_open` ile yeniden açılması gerektiği söylendi.

> **Ders sonrası not:** Linux `fork(2)` ve `mq_overview(7)` belgelerine göre alt proses, ana prosesin açık mesaj kuyruğu tanımlayıcılarının kopyalarını devralır ve bunlar aynı kuyruğu gösterir. Tanımlayıcıların devralınmadığı durum `exec` sonrasıdır (exec ile açık kuyruk tanımlayıcıları kapanır). Derste söylenen kısıt büyük olasılıkla bu durumla karışmıştır.

### 3.8 Boş kuyruk sorunu ve `mq_notify`

O_NONBLOCK kipi açık değilse, boş bir kuyruktan mesaj okumaya çalışan proses bloklanır. Derste bloklanan prosesin -1 döndürdüğü de söylendi.

> **Ders sonrası not:** Bloklu kipte proses, mesaj gelene kadar bekler ve -1 dönmez. -1 (`errno = EAGAIN`) yalnız `O_NONBLOCK` kipinde, kuyruk boşken çağrı hemen döndüğünde görülür.

Mesaj gelip gelmediğini kontrol etmek için proses bir döngü içinde sürekli deneme yapabilir. Ancak bu, mesaj gelene kadar sürekli deneme yapıldığı için işlemciyi yorar. Bunun yerine `mq_notify` fonksiyonu kullanılabilir: prosese "sürekli deneyip durma, mesaj gelince ben sana haber veririm" denir. Kuyruk boş durumdan dolu duruma geçtiğinde ilgili proses bilgilendirilir.

Aynı anda yalnız bir proses bu bildirim için kaydedilebilir. Birden çok prosese haber verilseydi mesajı hangisinin okuyacağı konusunda karışıklık çıkardı; bundan kaçınmak için bildirim tek prosese gider.

### 3.9 Bildirim yapılacak prosesin değiştirilmesi

Slayta göre, daha önce boş olan bir kuyruğa mesaj eklendiğinde bildirim almak için aynı anda yalnız bir proses kaydedilebilir. Bildirilecek prosesi değiştirmek için önce mevcut prosesteki kayıt kaldırılır: `mq_notify`, `sigev` argümanı `NULL` verilerek çağrılır. Ardından bildirim başka bir prosesle ilişkilendirilir (ekrandan, 00:30:00).

### 3.10 Öznitelikler: `mq_getattr` ve `mq_setattr`

`mq_getattr`, aldığı `mq_attr` değişkeninin içine kuyruğun o anki bütün özniteliklerini kopyalar. Kuyruk oluşturulurken `mq_flags` dikkate alınmaz, ama kuyruk oluşturulduktan sonra bu iki fonksiyonla bayraklara erişilebilir. `mq_setattr` ile `O_NONBLOCK` bayrağının değeri değiştirilebilir; yani kuyruk bloklu ya da bloksuz çalışmaya çevrilebilir. Öteki alanlardaki değişiklikler etkisizdir.

### 3.11 Zamanlı gönderme ve alma

`mq_timedsend` ve `mq_timedreceive` fonksiyonları, `mq_send` ve `mq_receive`'den farklı olarak bir `timespec` yapısı da alır. Derste bu sürenin şu amaçla kullanıldığı söylendi: belirlenen süre sonunda mesaj hâlâ kuyrukta bekliyorsa ortadan kaldırılır; örneğin 10 saniye verilen bir mesajı 10 saniye boyunca kimse okumazsa mesaj silinir.

> **Ders sonrası not:** `timespec` parametresi mesajın ömrü değildir. Kuyruk doluyken `mq_timedsend`, boşken `mq_timedreceive` çağrısının en geç hangi mutlak zamana kadar bloklanacağını belirler. Süre dolarsa çağrı `ETIMEDOUT` hatasıyla döner; kuyruktaki mesajlar silinmez.

## 4. POSIX paylaşılan bellek

### 4.1 Genel yapı ve `shm_open`

Paylaşılan bellek için, paylaşılan bellek ile ilişkilendirilmiş kalıcı bir nesne gerekir. Prosesler bu nesneye bağlanarak aynı bellek bölgesini kullanır. Fonksiyonların adlarında "shared memory" kısaltması `shm` kullanılır: `shm_open`, `ftruncate`, `mmap` ve diğerleri.

`shm_open` sistem çağrısı nesnenin oluşturulmasını ve ilişkilendirilmesini sağlar; işlevi öteki `open` fonksiyonlarına benzer. Bayraklar:

- `O_RDONLY`: yalnız okumaya izin verir.
- `O_RDWR`: okuma ve yazmaya izin verir.
- `O_CREAT`: nesne yoksa oluşturur.
- `O_EXCL`: nesne zaten varsa yeniden yaratılmasına izin vermez.
- `O_TRUNC`: nesne okunabilir ve yazılabilir açıldıysa uzunluğunu sıfıra çeker.

### 4.2 `ftruncate`

`ftruncate` dosyanın (burada paylaşılan bellek nesnesinin) uzunluğunu değiştirir. Parametre olarak verilen uzunluk mevcut uzunluktan büyükse dosya büyütülür ve veri olmayan kısımlar sıfırla doldurulur. Verilen uzunluk küçükse dosya küçültülür.

> **Ders sonrası not:** Derste özet cümlesinde "verilen uzunluktan büyükse küçültülür, küçükse büyütülür" denerek ilişki ters söylendi. Doğrusu yukarıdaki gibidir: istenen uzunluk mevcut boydan büyükse büyütme (sıfırla doldurma), küçükse kesme yapılır.

### 4.3 `mmap`

`mmap`, paylaşılan bellek nesnesinin bir bölgesini prosesin adres alanına eşler. Slayttaki imza ve şekil şöyledir (ekrandan, 00:35:00):

```text
mmap(addr, len, prot, flags, fd, offset);

Paylaşılan bellek nesnesi            Proses adres alanı
+-------------------+                +-------------------+
|                   |                |                   |
|-------------------| <- offset       |-------------------| <- addr
|   len bayt        |  ----------->  |   len bayt        |
|-------------------|                |-------------------|
|                   |                |                   |
+-------------------+                +-------------------+
```

Şekilde, nesnedeki `offset`'ten başlayan `len` uzunluğundaki bölge, proses adres alanında `addr` adresinden başlayan aynı uzunluktaki bölgeye eşlenir. Eşlenen bölge `offset`'ten başlar ve verilen uzunluk kadardır. `addr` parametresi normalde 0 (NULL) verilir ve eşlenecek adrese işletim sistemi karar verir; gerekirse belirli bir adres verilebilir. Fonksiyon başarılıysa eşlenen adresi, başarısızsa -1 döndürür.

> **Ek bilgi (derste anlatılmadı):** Hata dönüşü kodda `MAP_FAILED` sabitiyle denetlenir; bu sabit `(void *) -1` değeridir. Dönüş değerini `NULL` ile karşılaştırmak hatayı yakalamaz.

Koruma (protection) ayarları:

- `PROT_EXEC`: derste "bellek daha sonra çalıştırılacak komutları saklayabilir, yani belleği okuyabilir" diye anlatıldı.
- "No cache" seçeneği: bölgenin ön belleğe (cache) alınmamasını ister.
- `PROT_NONE`: belleğe hiçbir erişim yoktur; ne okunabilir, ne yazılabilir, ne çalıştırılabilir.
- `PROT_READ`: bellek yalnız okunabilir.
- `PROT_WRITE`: belleğe yazılabilir.

> **Ders sonrası not:** `PROT_EXEC` sayfaların çalıştırılabilir olduğunu belirtir, okuma izni vermez; okuma için `PROT_READ` gerekir. "No cache" seçeneği standart POSIX koruma bayrakları arasında yoktur, büyük olasılıkla slayttaki belirli bir sisteme özgü bayraktır.

Eşleme bayrakları:

- `MAP_FIXED`: eşleme için verilen alan değiştirilemez; proses yalnız o adresle çalışır.
- `MAP_PRIVATE`: yapılan değişiklikler nesneyle paylaşılmaz.
- `MAP_SHARED`: yapılan değişiklikler nesneyle paylaşılır.

Derste `MAP_PRIVATE` ve `MAP_SHARED` farkı, programlamadaki private ve public değişken benzetmesiyle anlatıldı.

### 4.4 `munmap` ve `shm_unlink`

`munmap`, `mmap` ile yapılan eşlemeyi kaldırır. Çoğunlukla kullanılmaz, çünkü genellikle sabit boyutlu bir bölge eşlenir ve paylaşılan belleği yok etmek için yürütme sonunda `shm_unlink` çağrılır. `shm_unlink` paylaşılan belleğin referansını (adını) ortadan kaldırır. Belleğe bağlı prosesler varsa bellek varlığını sürdürür; kalmayınca silinir.

### 4.5 Örnek: paylaşılan bellek üzerinden mesaj

Gönderici tarafta:

- Paylaşılan bellek nesnesi oluşturulur.
- `ftruncate` ile boyu ayarlanır ve bölge `mmap` ile eşlenir. Eşleme başarısızsa hata verilir; başarılıysa "shared memory segment allocated correctly" yazılır.
- Bölgenin boyu 56 bayttır. Bölgeye rastgele seçilmiş bir mesaj türü ve bir içerik yazılarak paylaşılır.

Alıcı tarafta:

- Aynı nesne açılır ve başarılı olup olmadığı kontrol edilir.
- Eşleme yapılır ve paylaşılan bölgenin boyu (56 bayt) alınır.
- Paylaşılan yapıdaki mesaj türü alanı ve içerik okunur; gönderilen rastgele içerik alıcıda görülür.

<!-- BELİRSİZ: Nesnenin adı altyazıda "foo 1423" gibi duyuluyor; kodun ve çıktının karesi yok. -->

## 5. Threadler ve prosesler

### 5.1 Fork ile thread farkı

`fork` ile proses yaratıldığında, ana prosesin bütün adres alanı yeni prosese kopyalanır; ana proseste ne varsa alt proseste de vardır. Slaytta bu yüzden fork ile yeni proses oluşturmanın zaman ve bellek açısından pahalı olduğu, bazen "hafif proses" (lightweight process) diye anılan threadin ise çok bellek ve başlatma süresi gerektirmediği yazar (ekrandan, 00:40:00). Threadler ise oluşturuldukları prosesin adres alanı içinde var olur; yani thread oluşturulduğunda prosesin içinde, onun altında yeni bir yürütme birimi oluşur.

Her proses birden çok thread içerebilir. Bu threadler paralel ya da sırayla (dönüşümlü) çalıştırılabilir. Her threadin kendine ait:

- thread ID'si,
- yığını (stack),
- yazmaçları,
- program sayacı (program counter)

vardır. Aynı prosesin threadleri belleği paylaşarak kullanabilir; bu da senkronizasyon gerektirir.

### 5.2 Thread oluşturma ve kimlik

Thread oluşturma `pthread_create` fonksiyonuyla yapılır. Bu fonksiyona, threadin çalıştıracağı fonksiyon (`func`) verilir. Derste fonksiyonun hata yoksa 0 döndürdüğü belirtildi. Her threadin benzersiz bir ID'si vardır; bir thread kendi ID'sine `pthread_self` fonksiyonuyla erişir.

> **Ek bilgi (derste anlatılmadı):** `pthread_create` threadi başlatıp hemen döner, threadin bitmesini beklemez. Bir threadin bitmesini beklemek için `pthread_join` kullanılır. `pthread_create` hata durumunda -1 değil, hata kodunun kendisini döndürür.

### 5.3 Örnek: dört thread

Slayttaki örnek program 4 thread oluşturur ve hepsinin sonlanmasını bekler. Her thread sonlandığında ID'siyle birlikte sonlandığını yazdırır. En sonda bütün threadlerin sonlandığı yazılır.

<!-- BELİRSİZ: Thread örneğinin kodu ve çıktısının karesi yok; bu bölümün sonraki slaytları derste ayrıntılı anlatılmadan geçildi. -->

## 6. Paylaşılan değişkenler ve mutex

### 6.1 Sorun: eşzamanlı erişim

Aynı anda iki thread aynı değişkene erişmek isterse sorun çıkar. Örneğin bir thread değişkene 1 yazacakken diğeri gelip 2 yazar; değişkenin son değeri hangisi en son kaydettiyse o olur. Böylece bazı değişiklikler kaybolur ve hesaplamada tutarsızlık çıkar. Kod hatasız çalışsa bile anlamsız bir sonuç dönebilir. Bu sorunlardan kurtulmak için karşılıklı dışlama (mutual exclusion) ilkesi uygulanır.

### 6.2 Karşılıklı dışlama ve mutex

Slayta göre pthreads kütüphanesi bu soruna karşı karşılıklı dışlama araçları sunar. Genel fikir, global değişkenlere erişmeden önce bir şeyi kilitlemek ve iş biter bitmez kilidi açmaktır. Slaytta ayrıca paylaşılan soket tanımlayıcılarının da global değişken gibi ele alınması gerektiği vurgulanır (ekrandan, 00:45:00). Derste anlatıldığı biçimiyle: bir değişkene birden çok erişim varsa, bir thread o değişken üzerinde çalışırken diğerleri durdurulur; böylece aynı anda aynı değişken üzerinde iki iş yapılmaz.

Mutex ile bu şöyle sağlanır:

- Thread `lock` çağırır. Mutex o anda başka bir threaddeyse thread kilitlenir, yani askıya alınır.
- Kaynak boşaldığında (mutex serbest kaldığında) thread uyanır ve kritik bölgeye girer.
- Kritik bölgedeki işi bitince `unlock` ile mutex'i serbest bırakır, böylece başka bir thread kullanabilir.

## Dersin Toparlaması

Bu derste proseslerin ve threadlerin ortak kaynakları güvenli biçimde paylaşmasını sağlayan POSIX araçları incelendi. Önce semaforun tam sayı ve bekleme kuyruğundan oluşan yapısı, starvation ve deadlock kavramları anlatıldı; isimli semaforlarda `sem_open`, `sem_wait`, `sem_post`, `sem_close`, `sem_unlink`, isimsiz semaforlarda `sem_init` ve `sem_destroy` görüldü. İki prosesin `sem_wait`/`sem_post` ile kritik bölgeye sırayla girdiği örnek gösterildi.

Ardından prosesler arası iletişim için mesaj kuyrukları (`mq_open` bayrakları, `mq_attr` alanları, öncelikli gönderme ve alma, kalıcılık, `mq_notify`, zamanlı fonksiyonlar) ve paylaşılan bellek (`shm_open`, `ftruncate`, `mmap` koruma ve eşleme bayrakları, `shm_unlink`) incelendi. Son olarak thread ile proses farkı, `pthread_create` ve `pthread_self` ile paylaşılan değişkenlerde ortaya çıkan güncelleme kaybı ve bunun mutex `lock`/`unlock` ile önlenmesi anlatıldı. Derste söylenen bazı ayrıntılar (`close`/`unlink` sırası, fork sonrası kuyruk devri, zamanlı fonksiyonların anlamı, `ftruncate` özeti, `PROT_EXEC`) yukarıdaki ders sonrası notlarla düzeltildi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
