# Ders 7 Çalışma Özeti: Thread'ler: Çoklu İş Parçacığı Modelleri, Pthreads ve Thread Kullanım Sorunları

## Genel Konular

- Thread (iş parçacığı) kavramı ve motivasyon
  - Amaç CPU kullanımını (CPU utilization) artırmaktır. Bunu birden fazla proses ile de yapabiliriz, ama yeni proses yaratmanın maliyeti yüksektir.
  - Thread, aynı proses içinde birden fazla bağımsız akış oluşturmanın daha ucuz yoludur. Uygulamayı parçalara bölüp her parçayı ayrı bir thread'e vermek etkileşimi (interaktifliği) de geliştirir.
  - Tek thread'li proseste bir akış vardır. Çok thread'li proseste kod (code), veri (data) ve dosyalar (files) ortaktır; her thread'in yalnızca kendi register kümesi ve yığını (stack) vardır (ekrandan, 00:15:00).
- Thread başına neden ayrı register ve stack?
  - Register kümesi: thread kesildiğinde nerede kaldığını bilmek ve kaldığı yerden devam etmek için gerekir. Bu, işlemcinin fiziksel register'ları değil, onların bağlam değişiminde (context switch) saklanan kopyasıdır.
  - Stack: o akışın yerel değişkenlerini tutar. Bu iki parça akışa doğrudan bağlı olduğu için ayrı oluşturulur.
- "8 çekirdek 16 thread" ne demek? (donanım desteği)
  - Bağlam değişimini donanımda hızlandırmanın yolları vardır: bazı RISC işlemcilerde (MIPS, SPARC) birden fazla register kümesi bulunur ve bir işaretçi değiştirilerek kümeler arasında geçilir.
  - Register'ları tek tek `mov` ile kaydedip geri yüklemek (örnekte 4 register için 8 komut) yerine tek komutla toplu kaydetme/geri yükleme gecikmeyi azaltır.
  - Aritmetik-mantık birimi (ALU) tek ise eş zamanlı thread'ler sıraya girer. Çekirdek içinde bu birimlerden birden fazla kopya olması thread'lerin fiziksel olarak eş zamanlı yürümesini sağlar.
  - Intel çekirdek başına 2 donanım thread'i destekler; bazı RISC işlemcilerde çekirdek başına 4 ya da 8 olabilir.
- Thread kullanmanın faydaları (ekrandan, 00:25:00)
  - Responsiveness (yanıt verebilirlik): örneğin arayüz için ayrı thread açılınca uygulama donmaz.
  - Resource sharing (kaynak paylaşımı) ve Economy (ekonomi): bellek gibi kaynaklar ortak kullanılır, maliyet düşüktür.
  - Scalability (ölçeklenebilirlik): aynı kaynakla prosese göre çok daha fazla thread oluşturulabilir.
  - Örnek: Apache web sunucusu hem çok prosesli hem çok thread'li çalışır; prosesler hataları birbirinden yalıtır, thread'ler hızlı yanıt sağlar.
- Çok çekirdekli programlamanın zorlukları (ekrandan, 00:35:00)
  - Dividing activities (işleri bölme), Balance (dengeli bölme), Data splitting (veriyi bölme), Data dependency (veri bağımlılığı), Testing and debugging (test ve hata ayıklama).
  - Veri paralel işlemeye uygunsa (büyük matrisler, büyük veride arama) bölmek kolaydır. Veri bağımlılığı varsa pipeline gibi yapılar gerekir.
  - Çok thread'li programda `printf` gibi bir hata ayıklama satırı bile zamanlamayı değiştirip farklı sonuçlara yol açabilir.
- Çok thread'li sunucu mimarisi (ekrandan, 00:40:00)
  - (1) İstemci istek gönderir, (2) sunucu isteği karşılamak için yeni thread yaratır, (3) sunucu yeni istekleri dinlemeye döner.
  - Thread havuzu (thread pool): thread'ler önceden yaratılır; istek boş bir thread'e atanır. Yaratma maliyeti ortadan kalkar ve kaynak kullanımına üst sınır konur.
- Tek çekirdekte ve çok çekirdekte çalışma
  - Tek çekirdekte thread'ler eş zamanlı değil, sırayla (concurrent) çalışır. Yine de bir thread G/Ç beklerken diğeri işlemciyi kullanabildiği için anlamlı olabilir.
  - Çok çekirdekte thread'ler gerçekten paralel çalışabilir.
- Kullanıcı thread'leri ve çekirdek thread'leri
  - User threads: kullanıcı seviyesindeki kütüphanelerle yönetilir. Üç ana kütüphane: POSIX Pthreads, Win32 threads, Java threads (ekrandan, 00:45:00).
  - Kernel threads: doğrudan çekirdek tarafından oluşturulur. Linux, Windows, Solaris, Mac OS X çekirdek thread'lerini destekler.
- Çoklu iş parçacığı modelleri (user thread ile kernel thread eşleşmesi)
  - Many-to-one: çok sayıda user thread tek kernel thread'e eşlenir. Ekonomiktir, ama bir user thread bloklayan çağrı yaparsa hepsi durur.
  - One-to-one: her user thread'e bir kernel thread. Bloklama sorunu yoktur, ama kaynak kullanımı yüksektir.
  - Many-to-many: çok sayıda user thread daha az ya da eşit sayıda kernel thread'e eşlenir (ekrandan, 00:50:00). Bir thread bloklanınca diğerleri sürer, ama kernel thread sayısı sınırlıdır.
  - Two-level (iki seviyeli): many-to-many ile one-to-one birlikte; önemli bir user thread tek bir kernel thread'e bağlanır.
- Thread kütüphaneleri (ekrandan, 00:55:00 ve 01:05:00)
  - Kütüphane tamamen kullanıcı alanında ya da işletim sisteminin desteklediği çekirdek seviyesinde olabilir.
  - Pthreads, POSIX standardıdır (IEEE 1003.1c): thread yaratma ve senkronizasyon için API'nin davranışını tanımlar, gerçekleştirme kütüphaneyi yazana kalır. Solaris, Linux, Mac OS X gibi UNIX sistemlerinde yaygındır; Windows üzerinde de Pthreads uyumlu açık kaynak katmanlar vardır.
- Pthreads örnekleri
  - Toplam örneği: `pthread_attr_init`, `pthread_create(&tid, &attr, runner, argv[1])`, `pthread_join`, `pthread_exit(0)` (ekrandan, 01:10:00).
  - Çok dilli "Hello World" örneği (pthread2.c): 5 thread'e `struct thread_data` ile kimlik, toplam ve mesaj aktarılır; çıktı sırası yaratılma sırasından bağımsızdır (ekrandan, 01:20:00).
  - Win32 `CreateThread` ve Java `Runnable` arayüzü aynı mantıktadır.
- Thread kullanım sorunları (threading issues)
  - `fork()` ve `exec()` çağrılarının çok thread'li proseste anlamı.
  - Thread iptali (cancellation): asenkron ve ertelenmiş (deferred).
  - Sinyal işleme: sinyal hangi thread'e iletilecek?
  - Thread havuzları, thread'e özel veri (thread-specific data), zamanlayıcı etkinleştirmeleri (scheduler activations) (ekrandan, 01:25:00).
  - Hafif prosesler (LWP) (ekrandan, 01:35:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Çok thread'li yapıda register değerleri işlemcinin fiziksel register'ları değil, saklanan kopyalardır
  - Thread durdurulup başka bir thread'e geçildiğinde fiziksel register değerleri kenarda saklanmalıdır. Diyagramdaki "registers" kutusu bu saklanan veri yapısıdır.
- `exit` ile `pthread_exit` farklıdır
  - `pthread_exit` yalnızca çağıran thread'i sonlandırır. `exit` ise bütün prosesi ve onun bütün thread'lerini sonlandırır.
  - `main` de bir thread sayılır. `main` sonunda `pthread_exit(NULL)` çağrılırsa işletim sistemi diğer thread'lerin bitmesini bekler; bu bir sonlanma bekleme noktası oluşturur.
- Sistem çağrıları proses düşünülerek tasarlanmıştır
  - Çok thread'li ortamda thread güvenli (thread-safe) sürümler kullanılmalıdır.
  - `errno` örneği: tek bir global `errno` olursa bir thread'in hata kodu diğerininkinin üzerine yazılır. Bu yüzden thread destekli sistemlerde `errno` her thread için ayrı tutulur.
- Thread "kodu basitleştirir mi?"
  - Thread kendi başına kodu basitleştirmez; tasarımı kolaylaştırabilir. Fonksiyonları "aktif" hale getirip her birine tek iş verirsek yapı basitleşir. Ama thread sayısı abartılırsa senkronizasyon karmaşıklaşır; denge gerekir.
  - Asıl kolaylık, aynı işi birden fazla isteğe aynı anda yanıt verecek hale getirme kodundadır. Thread'ler yokken bu iş durum makineleriyle (kooperatif çoklu görev) yapılırdı ve çok zahmetliydi.
- Tek kriter yoktur
  - "Thread iyidir, proses kötüdür" diye bir kural yoktur. Thread'in sağladığı yararlar uygulamaya ve donanıma bağlıdır.
- Many-to-many modelinde sayılara takılmamak gerekir
  - Akılda tutulacak olan, user thread sayısının kernel thread sayısından fazla olmasıdır.

## Kısa Tekrar Notları

- Thread = proses içindeki bağımsız akış. Ortak: kod, veri, dosyalar. Ayrı: register kümesi, stack.
- Faydalar: responsiveness, resource sharing, economy, scalability.
- Çok çekirdek zorlukları: işleri bölme, denge, veri bölme, veri bağımlılığı, test/hata ayıklama.
- Tek çekirdek: concurrency (sırayla). Çok çekirdek: gerçek paralellik.
- Modeller: many-to-one (bloklamada hepsi durur), one-to-one (pahalı), many-to-many (esnek), two-level (karma).
- Kütüphaneler: POSIX Pthreads, Win32 threads, Java threads. Pthreads bir standarttır, gerçekleştirme değildir.
- `pthread_create(&tid, &attr, fonksiyon, argüman)`, `pthread_join(tid, NULL)`, `pthread_exit(...)`.
- Thread varsayılan olarak "joinable" yaratılır; "detached" isteniyorsa attribute güncellenir.
- `exit` bütün prosesi bitirir; `pthread_exit` yalnız thread'i.
- Thread çıktılarının sırası zamanlayıcıya bağlıdır, yaratılma sırasıyla ilgisi yoktur.
- İptal: asenkron (hemen) ve ertelenmiş (thread periyodik olarak kontrol eder).
- Sinyal seçenekleri: bütün thread'lere, ilgili tek thread'e, belirli thread'lere ya da sinyal için ayrılmış bir thread'e.
- Thread havuzu: önceden yaratılmış thread'ler, hızlı atama, kaynak sınırı.
- Thread'e özel veri: her thread'in kendi veri kopyası (ör. `errno`).
- LWP: user thread ile kernel thread arasında aracı yapı (Solaris).

## Detaylı Açıklamalar

### Neden thread?

Bir sistemde CPU'yu boş bırakmamak için birden fazla proses çalıştırır, birinin beklediği sırada diğerini çalıştırırız. Ancak yeni proses yaratmak, prosesin bütün bileşenlerinin (kod, veri, register, stack vb.) bir kopyasını gerektirir. Thread yaklaşımında kod, veri ve dosya kısmı ortak kalır; yeni akış için yalnızca register kümesi ve stack oluşturulur. Böylece aynı kaynakla çok daha fazla bağımsız akış daha düşük maliyetle oluşturulur.

Register kümesi, thread kesildiğinde kaldığı yeri bilmek içindir. Burada sözü edilen, işlemcinin içindeki fiziksel register'lar değil, bağlam değişimi sırasında bunların saklandığı "gölge" veri yapısıdır. Proseste bu bilgi PCB'de tutulur; birden fazla thread olduğunda her thread için ayrıca saklanmalıdır.

### Donanım thread'leri

Bağlam değişiminde örneğin 4 register (AX, BX, CX, DX) varsa, bunları 4 `mov` komutuyla belleğe yazıp yeni prosesinkileri 4 komutla geri yüklemek 8 komut demektir: 8 getirme, 8 çözme, 8 yürütme. Tek komutla bütün register'ları bir adrese yazan ve oradan yükleyen komutlar bu gecikmeyi azaltır. Bazı RISC işlemcilerde (MIPS, SPARC) birden fazla register kümesi vardır; bir işaretçi değiştirilerek bir prosesin kümesinden ötekine geçilir. Ayrıca ALU gibi birimlerin çekirdek içinde birden fazla kopyası olursa farklı thread'lerin toplama, kaydırma, mantıksal işlemleri sıraya girmeden aynı anda yürür. "8 çekirdek 16 thread" ifadesi, her çekirdeğin bu şekilde 2 thread'i donanım düzeyinde desteklemesi demektir.

> **Ders sonrası not:** Altyazıda "RISC işlemci dediğimiz zaman aklımıza Intel ve AMD gelir" geçiyor (00:19:22). Intel ve AMD'nin x86 işlemcileri CISC mimarisindedir; hoca birkaç dakika sonra Intel için "complex instruction set" der. Bu cümle büyük olasılıkla bir dil sürçmesi ya da Whisper hatasıdır.

### Çok thread'li sunucu ve thread havuzu

Tek prosesli (monolitik) bir sunucu bir isteğe yanıt verirken diğer istekler bekler. Her istek için yeni proses yaratmak çözümdür ama pahalıdır. Her istek için thread yaratmak daha hızlıdır; thread'i sonlandırmak da prosese göre çok daha yerel ve hafif bir iştir. Thread havuzunda belli sayıda thread (ör. 100, 200) önceden yaratılır ve gelen istek boş bir thread'e atanır. Böylece hem yaratma süresi kazanılır hem de sistem kaynaklarının tükenmesi önlenir.

### Modeller

Many-to-one modelinde çok sayıda user thread tek kernel thread'e eşlenir. Çekirdek tarafında ekonomiktir. Ancak bir user thread bloklayan bir çağrı yaparsa kernel thread de bloklanır ve ona bağlı bütün user thread'ler durur. One-to-one modelinde her user thread'e bir kernel thread verilir; bloklama sorunu yoktur ama kaynak tüketimi yüksektir. Many-to-many modeli, user thread'leri daha az sayıda kernel thread'e esnek biçimde eşler; bir thread bloklanınca diğerleri devam edebilir, ama kernel thread sayısı sınırlı olduğundan sorun tamamen ortadan kalkmaz. Two-level modelde kritik bir user thread tek bir kernel thread'e sabitlenir, diğerleri many-to-many ile çalışır.

### Pthreads toplam örneği (ekrandan, 01:10:00)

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

- `pthread_t tid` thread kimliğini, `pthread_attr_t attr` thread'in çalışma özelliklerini (kodunu değil) tutar.
- `pthread_create`'e kimlik ve attribute adresle verilir, çünkü yaratma sırasında doldurulur ya da değiştirilir. Üçüncü parametre thread'in çalıştıracağı fonksiyon, dördüncüsü ona aktarılan argümandır.
- `pthread_join` thread'in bitmesini bekler.
- Kodun üst kısmındaki argüman denetimleri thread ile ilgili değildir, programın parametrelerini kontrol eder.

### Çok dilli Hello World örneği (pthread2.c, ekrandan, 01:20:00)

`main` beş mesajı (İngilizce, Fransızca, İspanyolca, Klingonca, Almanca) diziye koyar. Döngüde `sum = sum + i` hesaplanır; her thread'in `thread_data` yapısına kimlik `i`, o anki `sum` ve mesaj yazılır, sonra `pthread_create(&threads[i], NULL, PrintHello, &thread_data_array[i])` çağrılır. `PrintHello` önce `sleep(1)` yapar, `void *` argümanı `struct thread_data *` türüne dönüştürür ve `Thread %d: %s  Sum=%d` biçiminde yazar. `main` sonunda `pthread_exit(NULL)` çağırır. Ekrandaki çıktıda sıra 3, 4, 2, 1, 0'dır; toplamlar thread 0..4 için 0, 1, 3, 6, 10'dur. Sıra zamanlayıcıya bağlıdır ve her çalıştırmada değişebilir. `pthread_create`'e attribute olarak `NULL` verilirse varsayılan değerler kullanılır.

### Thread kullanım sorunları

- **İptal:** Asenkron iptalde hedef thread hemen sonlandırılır. Ertelenmiş (deferred) iptalde iptal isteği bildirilir, thread periyodik olarak sonlanması gerekip gerekmediğini kontrol eder.
- **Sinyaller:** Tek akışlı proseste sinyali kimin işleyeceği bellidir. Çok thread'li proseste seçenekler: sinyali bütün thread'lere iletmek, ilgili tek bir thread'e (ör. main thread) iletmek, belirli bir thread grubuna iletmek ya da sinyalleri karşılamak için bir thread ayırmak.
- **Thread'e özel veri:** Her thread'in kendi stack'i zaten vardır; thread'e özel veri bunun dışındadır. Örneğin `errno` thread başına tutulmalıdır. Diğer bir kullanım: global bir değişkenin her thread için yerel bir kopyası oluşturulur, thread'ler kendi kopyalarını günceller, sonunda sonuçlar birleştirilir. Yalnızca uygulama gerektiriyorsa kullanılır.
- **Zamanlayıcı etkinleştirmeleri:** Proses sistem çağrısı yapınca zamanlayıcı devreye girer. Thread kütüphanesi yalnız kullanıcı seviyesindeyse thread'ler arası geçiş zamanlayıcıya başvurmadan yapılabilmelidir.
- **Hafif prosesler (LWP):** Özellikle Solaris'te ortaya çıkmış, prosesten daha hızlı yaratılan ve daha az kaynak harcayan yapı. User thread ile kernel thread arasında durur; hangi user thread'e bağlı olduğu anlık değişebilir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
