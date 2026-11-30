# Ders 12 Çalışma Özeti

## Genel Konular

- İç sınıflar (inner classes)
  - İç sınıf, başka bir sınıfın gövdesi içinde tanımlanan sınıftır. Dış sınıfın bir üyesi gibi düşünülür; bu yüzden dış sınıfın `private` olanlar dahil bütün üyelerine doğrudan erişebilir.
  - `private` tanımlanan iç sınıf, aynı paketteki sınıflar dahil dış sınıf dışındaki herkesten gizlenir. `public` tanımlanırsa başka sınıflardan da tür olarak kullanılabilir.
  - İç sınıfın adı olmayabilir (adsız iç sınıf). Bu kullanım çok iş parçacıklı programlama ve grafik arayüz programlamada görülür; derste çoğunlukla adlı iç sınıflarla çalışıldı.
  - Hocanın aktarımına göre iç sınıfta `static` metot tanımlanamaz, çünkü iç sınıf her zaman dış sınıfın bir nesnesine bağlıdır.
  - Ders sonrası not: Bu kural Java 15 ve öncesi için geçerlidir (o sürümlerde iç sınıfta yalnız `static final` sabitlere izin vardı). Java 16'dan itibaren iç sınıflarda `static` metot ve alan tanımlanabilir; bu, JDK 25 ile denenerek doğrulandı.
- İç sınıf nesnesi oluşturma: `dışNesne.new İçSınıf(...)`
  - İç sınıf nesnesi yalnız bir dış sınıf nesnesi üzerinden yaratılabilir. Örnekte `Person` dış sınıf, `Employee` iç sınıftır; `kisi.new Employee(10000)` biçiminde yaratılır (ekrandan, 00:15:00).
  - İç sınıfın `toString` metodu dış sınıfın `private` alanı `name`'i doğrudan kullanır.
- `public` iç sınıfa başka sınıftan erişim
  - Aynı paketteki başka bir sınıfta bile `import nyp13b.Person.Employee;` satırı gerekir; yıldızlı paket içe aktarımı alt paketleri içe aktarmadığı gibi iç sınıfları da getirmez. Alternatif olarak her yerde `Person.Employee` yazılabilir (ekrandan, 00:30:00).
  - İç sınıf `private` yapılırsa bu sınıftaki her `Employee` referansı derleme hatası verir.
- `private` iç sınıfa dış sınıfın `public` metotları üzerinden dolaylı erişim
  - Dış sınıfa iç sınıf türünden bir üye alan (`private Employee employee;`) eklenir. `enlist(int salary)` metodu bu alanı yeni bir `Employee` nesnesiyle doldurur, `delist()` metodu `null` yapar (ekrandan, 00:45:00 ve 00:50:00).
  - `toString` önce adı yazar; `employee` alanı `null` değilse maaşı da ekler. Böylece aynı `Person` dizisinde işe alınmış ve alınmamış kişiler birlikte tutulur.
  - Kalıtımla tasarlanan `Employee extends Person` yapısından farkı: kalıtımda nesne hep çalışan kalır, işsiz ya da emekli yapmak için yeni bir nesne yaratıp durum bilgisini kopyalamak gerekir. İç sınıfla aynı kişi tek bir metot çağrısıyla çalışan olur ya da çalışan olmaktan çıkar.
- İç sınıftan dış nesneye referans: `Person.this`
  - Dış sınıfın metotlarındaki `this` o nesneyi gösterir. İç sınıfın içinden dış nesneye `DışSınıf.this` ile ulaşılır. Derste `hashCode()` yazdırılarak dış nesnenin kurucuda ve iç sınıfta aynı, iç sınıf nesnesinin ise farklı kod verdiği gösterildi.
- Çok görevlilik, çoklu süreç ve çok iş parçacıklılık
  - Çok görevlilik (multitasking), birden fazla programın aynı anda çalışabilmesidir. Tek işlemcili sistemlerde bu, görevler arasında çok hızlı geçişle sağlanır; gerçekte her an tek iş yapılır.
  - Birden çok çekirdekte iş gerçekten paralel yürür. Bir süreç (process), paralel çalışabilen iş parçacıklarına (thread) bölünebilir (ekrandan, 01:10:00).
  - Performans artışı çekirdek sayısıyla orantılı değildir: iş parçacıkları eninde sonunda birbiriyle eşgüdüm kurmalıdır ve iş parçacığı yaratmanın da bir maliyeti vardır.
- İş parçacığının yaşam döngüsü (durum diyagramı, ekrandan, 01:20:00)
  - `new` → (`start`) → `runnable` → (zamanlayıcı seçer) → `running`.
  - `running` → `runnable`: `yield` ya da zaman diliminin dolması.
  - `running` → `blocked`: G/Ç, `sleep`, `wait`, `join`.
  - `blocked` → `runnable`: `notify`, `notifyAll`, G/Ç tamamlanması, uyku süresinin dolması, `join` tamamlanması.
  - `running` → (`terminate`) → `dead`.
  - Hangi iş parçacığının ne zaman ve ne kadar çalışacağına işletim sisteminin zamanlayıcısı (scheduler) karar verir.
- Bir görevi ayrı iş parçacığında çalıştırma (4 adım, ekrandan, 01:30:00)
  - 1. Görevin kodunu `Runnable` arayüzünü gerçekleyen bir sınıfın `run` metoduna koy.
  - 2. Bu sınıftan nesne yarat.
  - 3. Bu `Runnable` nesneden bir `Thread` nesnesi yarat.
  - 4. İş parçacığını `Thread.start` ile başlat; `run` metodunu doğrudan çağırma.
  - `Thread` sınıfından kalıtım alarak iş parçacığı yazılmamalıdır; tek kalıtım hakkı boşa harcanır.
- Futbol taraftarı örneği (`SoccerFan`, `Match`)
  - Her taraftar 10 kez tezahürat eder; her tezahürattan sonra 0–1000 ms arasında rastgele bekler (`Thread.sleep(generator.nextInt(DELAY))`). `sleep` kontrollü bir istisna olan `InterruptedException` fırlatabildiği için yakalanır (ekrandan, 01:35:00).
  - `Match` sınıfında dört taraftar için `new Thread(new SoccerFan(...))` ve `start()` çağrılır; tek bir `Thread` referansı tekrar tekrar kullanılabilir (ekrandan, 01:40:00).
  - `start` yerine `run` çağrılırsa taraftarlar sırayla, tek iş parçacığında çalışır.
  - Ana metotta `start`'lardan sonra ölçülen süre yalnız iş parçacıklarını başlatma süresidir (birkaç ms); iş parçacıkları ana iş parçacığından ayrı yürür.
  - Aynı biçimde ikinci bir `Runnable` sınıf (`Refree`) eklenebilir. İş parçacıklarının başlama sırası kod sırasıyla aynı değildir ve her çalıştırmada değişir.
- İş parçacığı havuzları (thread pools)
  - Çok sayıda görev için her birine yeni iş parçacığı yaratmak pahalıdır; havuz kullanılır. `java.util.concurrent` paketinde `Executor` arayüzü (`execute(Runnable)`), ondan türeyen `ExecutorService` arayüzü (`shutdown`, `shutdownNow`, `isShutdown`, `isTerminated`) ve statik fabrika metotları olan `Executors` sınıfı (`newFixedThreadPool(int)`, `newCachedThreadPool()`) vardır (ekrandan, 02:15:00).
  - `shutdown` havuza kapanma isteği gönderir; yeni görev kabul edilmez, mevcut görevler bitince havuz kapanır. `shutdownNow` hemen durdurur ve bitmemiş görevleri `List<Runnable>` olarak döndürür.
  - `shutdown` çağrılmazsa görevler bitse de program sonlanmaz, havuz yeni görev bekler.
  - Toplam süreyi ölçmek için `while (!pool.isTerminated());` ile havuz bitene kadar beklenir (ekrandan, 02:25:00).
  - Sabit boyutlu havuz görev sayısından küçükse fazla görevler kuyrukta bekler ve toplam süre uzar.

## Hocanın Özellikle Vurguladığı Kısımlar

- İç sınıfın en anlamlı kullanımı
  - İç sınıfı `private` tanımlayıp dış dünyaya yalnız dış sınıfın `public` metotlarıyla açmak; bu, `private` alanlara getter/setter ile erişime benzer.
- `run` değil `start`
  - `run` doğrudan çağrılırsa kod çok iş parçacıklı değil, tek iş parçacıklı çalışır. Doğru yol `Runnable` nesneyi bir `Thread`'e verip `start` çağırmaktır.
- Çalışma sırası hakkında varsayım yapılamaz
  - İş parçacıkları önce `runnable` olur; hangisinin çalışacağını zamanlayıcı seçer. Bekleme süreleri aynı olsa bile sıra garanti değildir. Bu yüzden iş parçacıklarını birleştirme (`join`) ve bekleme mekanizmaları gerekir.
- Meşgul bekleme yapma
  - Bir sayıya kadar boşuna saymak bilgisayardan bilgisayara farklı süre tutar. Belirli süre beklemek için `sleep` kullanılır; uyuyan iş parçacığı sistem kaynağı tüketmez.
- `Thread`'den kalıtım alma
  - Tek kalıtım hakkı iş mantığı için gerekebilir; `Runnable` gerçeklemek daha akıllıca bir seçimdir.
- Havuzu kapatmayı unutma
  - Görevler havuza verildikten sonra `shutdown` çağrılmalıdır.

## Kısa Tekrar Notları

- İç sınıf, dış sınıfın `private` üyelerine doğrudan erişir.
- İç sınıf nesnesi: `dış.new İç(...)`; dış nesneye erişim: `Dış.this`.
- Başka sınıftan `public` iç sınıf için `import paket.Dış.İç;` ya da `Dış.İç` yazımı.
- `private` iç sınıfa erişim dış sınıfın `public` metotlarıyla (`enlist`, `delist`).
- Durumlar: new, runnable, running, blocked, dead.
- 4 adım: `Runnable` gerçekle, nesne yarat, `Thread` yarat, `start` çağır.
- `Thread.sleep(ms)` statiktir ve `InterruptedException` yakalanmalıdır.
- `System.currentTimeMillis()`: 1 Ocak 1970'ten bu yana geçen milisaniye.
- `Executors.newCachedThreadPool()` dinamik, `Executors.newFixedThreadPool(n)` sabit boyutlu havuz verir.
- `pool.execute(runnable)`, `pool.shutdown()`, `pool.isTerminated()`.

## Detaylı Açıklamalar

- İç sınıf örneği (`nyp13a`): `Person` sınıfının içinde `private class Employee` tanımlanır. `Employee`'nin `salary` alanı, kurucusu, `getSalary`/`setSalary` metotları ve `return name + " " + salary;` biçiminde `toString` metodu vardır. `main` dış sınıfın içindedir, çünkü iç sınıf `private` olduğundan başka hiçbir sınıf ona erişemez. `Employee[] staff = new Employee[3];` dizisine her eleman için önce bir `Person` yaratılır, sonra `kisi.new Employee(maaş)` ile ona bağlı bir çalışan nesnesi elde edilir. Eclipse, iç sınıfın hiç kullanılmayan `getSalary`/`setSalary` metotları için "never used" uyarısı verir; hoca bunu iç sınıf üyesinin dolaylı olarak dış sınıfın üyesi sayılmasıyla açıkladı ve `@SuppressWarnings("unused")` ile bastırmanın sakıncası olmadığını söyledi.
- `public` iç sınıf (`nyp13b`): `TestInnerClassDirectly` sınıfı aynı paketteyken bile `import nyp13b.Person.Employee;` yazmak zorundadır. `main` içindeki kod ilk örnekle mantıksal olarak aynıdır.
- Dolaylı erişim (`nyp13c`): `Person` sınıfına `private Employee employee;` alanı, `enlist` ve sonradan derste eklenen `delist` metotları konur. `TestInnerClassViaOuterClass` sınıfı `Person[]` dizisi kullanır. Bir kişinin `enlist` satırı yoruma alındığında o kişi yalnız adıyla listelenir; `delist` çağrıldıktan sonra ikinci listede maaşı görünmez.
- Çok iş parçacıklılıkta yaşam döngüsü: `start` çağrılan iş parçacığı hemen çalışmaz, `runnable` olur. Zamanlayıcı onu seçince `running` olur; zaman dilimi dolunca ya da `yield` ile yeniden `runnable` olur. G/Ç beklerken, `sleep`, `wait` ya da `join` sırasında `blocked` olur; koşul sağlanınca kendiliğinden `runnable` durumuna döner. Bütün komutları bitince `dead` olur.
- Havuz deneyleri: Aynı `SoccerFan` sınıfı hiç değiştirilmeden yalnız `main` metodu değiştirilerek havuzla çalıştırıldı; iş mantığı ile iş parçacığı altyapısı ayrılmış oldu. Önbellekli havuzda ve 4 iş parçacıklı sabit havuzda toplam süre yaklaşık 5–6 saniye, 3 iş parçacıklı havuzda yaklaşık 8–9 saniye, 2 iş parçacıklı havuzda yaklaşık 9–10 saniye ölçüldü.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
