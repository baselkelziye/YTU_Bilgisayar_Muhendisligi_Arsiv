# Ders 5 Genişletilmiş Notu: Prosesler: Kavram, Durumlar, PCB, Zamanlayıcılar, fork/exec/wait ve Zombi-Yetim Prosesler

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Bölümün Yol Haritası
- 2. Proses Kavramı
- 3. Prosesin Parçaları ve Bellek Düzeni
- 4. Proses Durumları ve Yaşam Döngüsü
- 5. Process Control Block (PCB)
- 6. Bağlam Değiştirme (Context Switch)
- 7. Proses Zamanlama ve Kuyruklar
- 8. Zamanlayıcı Türleri
- 9. Proses Oluşturma: fork ve exec
- 10. fork Örnekleri
- 11. exec ile Yeni Program Yükleme
- 12. Proses Sonlandırma ve atexit
- 13. Zombi ve Yetim Prosesler
- 14. wait ile Child Bekleme
- Örnek Sorular
- Dersin Toparlaması

## 1. Bölümün Yol Haritası

Bu derste kitabın üçüncü bölümü olan "Processes" konusuna başlandı (ekrandan, 00:10:00). Konuyu ağırlıklı olarak bir hoca anlattı; ikinci bir hoca da yer yer araya girerek öğrenci sorularını cevapladı ve bazı noktaları açtı.

Bölümün başlıkları slaytta şöyle sıralanıyordu (ekrandan, 00:15:00):

- Process Concept (proses kavramı)
- Process Scheduling (proses zamanlama)
- Operations on Processes (prosesler üzerindeki işlemler)
- Interprocess Communication (prosesler arası haberleşme)
- Examples of IPC Systems (IPC sistemi örnekleri)
- Communication in Client-Server Systems (istemci-sunucu sistemlerinde haberleşme)

Hoca planı şöyle anlattı: önce prosesin ne olduğu tanımlanacak, sonra prosesin hayat döngüsü, yani nerede, ne zaman, hangi durumda olabileceği konuşulacak. Ardından prosesler üzerinde yapılan temel işlemler gelecek: bir proses nasıl yaratılır, nasıl sonlandırılır, bunun için hangi araçlar kullanılır ve bu araçlar yanlış kullanılırsa ne olur. Daha sonra prosesler arası haberleşmeye (inter-process communication), özellikle Unix'te kullanılan temel haberleşme yöntemlerine geçilecek. İstemci-sunucu yapılarının ayrıntısına büyük olasılıkla girilmeyecek, çünkü bu konu ağ derslerinde ve dağıtık sistemlerle ilgili seçmeli derste daha ayrıntılı işleniyor. Yine de bu kavram dersin kapsamındadır; slaytlardaki bilgiyi öğrencilerin kendilerinin özümsemesi beklenir.

Bu derste proses kavramından proseslerin sonlandırılmasına kadar gelindi; prosesler arası haberleşme bir sonraki derse kaldı.

Slaytlar Silberschatz, Galvin ve Gagne'nin "Operating System Concepts" kitabından alınmıştır. Hoca bu bölümde kitabın 8. baskısının slaytlarını kullandıklarını, çünkü proses ve thread kısımlarında bu slaytlara kendi örneklerini ve ekran görüntülerini eklediklerini söyledi. Baskılar arasında bu konularda ciddi bir fark yoktur; yalnız bazı slaytların yeri ve görsellerde küçük farklar vardır.

## 2. Proses Kavramı

### 2.1 Tanım

Prosese (işleme) tarihsel olarak bakmak gerekir; proses yapısı bugünkü hâline gelene kadar başka adımlardan geçmiştir. Standart bir tanım yapılacak olursa proses, **programın çalışan hâlidir**.

İkincil bellekte (diskte) duran bir programınız vardır. Bu programı çalıştırmaya başladığınızda bir proses oluşturursunuz, hatta en az bir proses oluşturursunuz. Çünkü program ile proses arasında bire-çok bir ilişki vardır: bir program birden fazla prosesle çalışıyor olabilir. Tersi pek mümkün değildir, ama düzü mümkündür.

Bir programı çalıştırmaya başlamak için işletim sistemi programın kodunu belleğe almalıdır. Bunun yanında prosesin çalışma anında eriştiği kaynaklar, bir sonraki adımda çalıştıracağı komutun nerede olduğu, ürettiği veri gibi bilgileri de tutmalıdır. Proses, bunların tamamını içeren yapıdır.

### 2.2 Job, task, process

Kitapta ve farklı kaynaklarda aynı kavram task ya da job diye de geçer. Gelişim tek bir operatörün olduğu, tek bir işin (job) çalıştığı sistemlerden başlamış, birden fazla kullanıcıya ait görevlerin (task) olduğu yapılarla devam etmiş, bugün de proses (process) dediğimiz yapıya varmıştır. Bu yüzden bu terimler kitapta da birçok yerde birbirinin yerine kullanılır.

Örneğin Linux'ta proses kontrol bloğunu tutan yapının adı `task_struct`'tır; yani "task" diye geçer. Hoca bunu özellikle, ileride kafa karışmasın diye vurguladı.

> **Hocanın vurgusu:** Job, task ve process kavramlarının birbiri yerine kullanıldığını göreceksiniz; bu tarihsel gelişimden kaynaklanır, kafanız karışmasın.

### 2.3 Program pasif, proses aktif

Slayttaki ifadeyle program pasif bir varlıktır, proses ise aktiftir; program, çalıştırılabilir dosya belleğe yüklendiğinde prosese dönüşür (ekrandan, 00:20:00).

Hoca bunu nesneye dayalı programlamadan bir benzetmeyle açıkladı: Sınıf, kod yazarken tanımladığınız bir yapıdır. Çalışma anında ise o sınıftan nesneler oluşturursunuz. Burada da benzer bir durum vardır: diskte duran bir programınız vardır; onu komut satırından da, üzerine çift tıklayarak da, dokunmatik ekrana dokunarak da çalıştırsanız fark etmez, çalışmaya başladığında oluşan aktif yapıya proses deriz.

Bir önceki haftaki MS-DOS örneği hatırlatıldı: kullanıcı girişi bile yoktu, tek görevli ve tek kullanıcılıydı. Böyle bir sistemde proses kavramına gerek bile yoktu, çünkü takip edilecek hiçbir şey yoktu. Birden fazla programı aynı anda çalıştırmak (multiprogramming) istendiği anda proses kavramını kullanmak zorunlu hâle gelir.

Aynı programdan birden fazla proses oluşabilir (slaytta: aynı programı çalıştıran birden çok kullanıcı). İkinci hoca bunu şöyle tamamladı: işletim sistemi programı tanımaz, programı temsil eden prosesi tanır; arka taraftaki çalıştırılabilir dosyanın aynı olup olmaması işletim sistemi için önemli değildir.

## 3. Prosesin Parçaları ve Bellek Düzeni

### 3.1 Prosesi oluşturan parçalar

Slayttaki listeye göre bir proses birkaç parçadan oluşur (ekrandan, 00:20:00):

- **Text section:** programın kodu. Programda yapılacak işleri anlatan kısım.
- **Program counter ve işlemci register'ları:** prosesin o anki etkinliği. Kod komut komut (instruction) çalıştırıldığı için programın neresinde olduğumuzu program counter tutar. Proses ilerledikçe işlemcideki register'larda işlem yapılır, bu yüzden register değerleri de önemlidir.
- **Stack:** geçici veriler; fonksiyon parametreleri, dönüş adresleri, yerel değişkenler. Önceki haftada konuşulan fonksiyondan ve kesmeden dönüş adresleri de burada tutulur. Stack prosese özel bir yapıdır.
- **Data section:** global değişkenler.
- **Heap:** çalışma anında dinamik olarak ayrılan bellek. C'de dinamik bellek ayırdığınızda size ayrı bir bellek bölgesi verilir; bu bölge de takip edilmelidir.

Program counter ve register değerlerinin saklanmasının nedeni şudur: zaman zaman çalışan bir proses kenara alınıp başka bir proses çalıştırılır. Kesintisiz çalışmayı sağlamak için kenara alınan prosesin register değerleri bir yerde saklanmalıdır.

### 3.2 Bellekteki düzen

Bu parçaların bellekte bir şekilde yerleştirilmesi gerekir. Slayttaki şekil alttan üste şöyledir (ekrandan, 00:25:00):

```text
max  +-----------+
     |   stack   |   (aşağı doğru büyür)
     |     |     |
     |     v     |
     |           |
     |     ^     |
     |     |     |
     |   heap    |   (yukarı doğru büyür)
     +-----------+
     |   data    |
     +-----------+
     |   text    |
0    +-----------+
```

Kod alanı (text) normal şartlarda değişmez. Ardından global değişkenleri içeren data alanı gelir. Fonksiyon çağırdıkça ya da geçici değişkenler oluşturdukça stack'te ilerlersiniz; dinamik bellek ayırdıkça heap alanını genişletirsiniz. Bu yüzden stack'in yukarıda, heap'in aşağıda olduğu ve birbirlerine doğru yaklaşarak genişledikleri bir yapı vardır.

İşletim sistemi burada güzel bir kolaylık sunar: her prosese bütün bellek kendisine aitmiş gibi gösterilir. Örneğin 8 GB belleğiniz varsa, bu 8 GB sanki tamamen tek bir prosesin kullanımına verilmiş gibi gösterilir. Şekilde altta 0, üstte max yazmasının nedeni budur. Aslında arka tarafta yalnız kullanılan kadar alan ayrılır ve bellek yönetimi sayesinde bu alanlar bellekte ya da ikincil depolamada yönetilir. Bunun nasıl yapıldığı bellek yönetimi konusunda ayrıntılı görülecek.

## 4. Proses Durumları ve Yaşam Döngüsü

### 4.1 Beş durum

Prosesin yaşam döngüsü farklı işletim sistemlerinde farklı biçimlerde gerçeklenebilir; burada konuşulan yapı her yere büyük ölçüde uyarlanabilecek temel modeldir.

- **new:** proses oluşturuluyor.
- **running:** proses hazır durumdaydı, zamanlayıcı onu aldı, işlemciye yerleştirdi ve çalışmaya başladı. Yani proses işlemci tarafından çalıştırılıyor.
- **ready:** prosesin çalışması için gereken bütün şartlar olgunlaşmış, her şey tamam, çalıştırılmayı bekliyor. Her şey hazırsa neden bekliyor? Çünkü sistemde birden fazla proses vardır ve büyük olasılıkla şu anda running durumunda başka bir proses vardır. O proses işini bitirmeden ya da zamanlayıcı tarafından veya bir I/O ihtiyacı yüzünden işlemciden alınmadan hazır bekleyen proseslerin çalışması mümkün değildir.
- **waiting:** proses bir şeyin tamamlanmasını bekliyor; örneğin bir olayı (event) ya da bir I/O işleminin bitmesini.
- **terminated:** running durumundan çıkma yollarından biri. Proses doğal akışında yapması gereken her şeyi yaptıysa bu duruma geçer.

Hoca anlatırken ready ile waiting'i bir an karıştırdı ve hemen düzeltti: her şey hazır olup işlemciyi bekleyen proses **ready**, bir olayı bekleyen proses **waiting** durumundadır.

### 4.2 terminated durumu neden var?

Bir proses yapması gereken her şeyi yapıp sonlandıysa neden kaydı saklanır? Önceki haftada anlatıldığı gibi prosesler dallı budaklı bir ağaç yapısı oluşturur; her proses başka bir prosese bağlıdır. Bir proses çıktığında onun ürettiği sonuç ya da çıkış durumu, onu oluşturan proses için önemli bir bilgi olabilir. Bu yüzden bu durumdaki proseslerin durumu ilgili proses ya da işletim sistemi tarafından denetlenir, ancak ondan sonra proses sistemden tamamen çıkar.

İkinci hoca bunu parent-child ilişkisiyle bağladı: child sonlandı, parent child'ın sonucunu okumak istiyor. terminated durumu olmasaydı child, sonucu okunamadan çıkıp gitmiş olacaktı; ürettiği şey "uzay boşluğunda" kaybolacaktı.

### 4.3 Durum diyagramı

Slayttaki diyagramın geçişleri şunlardır (ekrandan, 00:30:00):

| Nereden | Nereye | Geçiş etiketi |
|---|---|---|
| new | ready | admitted |
| ready | running | scheduler dispatch |
| running | ready | interrupt |
| running | waiting | I/O or event wait |
| waiting | ready | I/O or event completion |
| running | terminated | exit |

Programı çift tıklayarak ya da komut satırından çalıştırdığınız an proses oluşur; bu new durumudur. Oluşturulduğu anda doğrudan ready queue'ya eklenir, çünkü işlemcide başka bir proses çalışıyorsa hemen çalışması mümkün değildir. İşlemci boşsa zamanlayıcı (scheduler, çizelgeleyici) onu hemen hazır kuyruğundan alıp running durumuna geçirir.

Prosesler zaman zaman işlemciyi yoğun kullanır, zaman zaman I/O yapar; bu yaşam döngüsü boyunca dönüp duran bir şeydir (CPU-bound ve I/O-bound kavramları zamanlama kısmında açıldı). Running durumundan çıkmanın yolları:

- Proses bir I/O başlatır; I/O'nun tamamlanmasını beklemesi gerektiği için waiting durumuna geçer.
- Proses çalışmasını bitirmek ister; sistemden çıkar, terminated durumuna geçer.
- Önceki haftada konuşulan kesme mekanizması devreye girer: oluşan kesmenin işlenmesi için o anda işlemcide çalışan proses kenara alınır, yani ready kuyruğuna konur, ve kesmenin servis rutini çalıştırılır.

## 5. Process Control Block (PCB)

### 5.1 PCB'de tutulanlar

Prosesi oluşturan parçalar konuşuldu. Bunun yanında her prosesle ilgili, işletim sisteminin tutması gereken bir grup bilgi vardır. Bu bilgilerin hepsi **process control block** (PCB, proses kontrol bloğu) içinde yer alır:

- **Proses durumu:** proses o anda hangi durumda.
- **Program counter ve CPU register'ları:** prosesin kaldığı yerden devam edebilmesi ve ürettiği sonuçların tutarlı olması için.
- **Zamanlama (scheduling) bilgisi:** işletim sistemi, işlemcide bir sonraki adımda çalışacak prosesi ready queue içinden belli kriterlere göre seçer; bu kriterle ilgili bilgi her proses için tutulmalıdır.
- **Accounting bilgisi:** prosesin kullandığı işlemci zamanı gibi bilgiler. Hoca bunun için "hep söylediğimiz, pek kullanmadığımız ama hep söylediğimiz" dedi.
- **Bellek yönetimi bilgisi:** her prosese bütün bellek kendisininmiş gibi gösterildiği için (hocanın deyişiyle prosesler "bir nevi matrix'in içinde yaşıyor"), bunu arkada yönetmek için gereken bilgi.
- **I/O bilgisi:** prosesin hangi dosyaya ve hangi donanıma eriştiği, bunlardan hangilerinin açık olduğu.

### 5.2 Soru-cevap: PCB önbellekte mi tutulur?

**Soru:** Kesilen (interrupt edilen) proseslerin bilgisi önbellekte (cache) mi tutuluyor?

**Cevap:** İkinci hoca önce öğrencilere bu bilginin hangi veri yapısında tutulduğunu sordu; cevap PCB'ydi. Öğrenci aslında donanım olarak nerede tutulduğunu, geçişin hızlı olması için önbelleğe mi konduğunu sormak istediğini söyledi. Hocanın cevabı: veri yapısı bellekte tutulur. Geçişin hızlı olması önbelleğin araya girmesiyle olmaz. Bir tarafta kaydetme (store), öbür tarafta yükleme (load) yaparsınız; kaydettiğiniz veri de, yükleyeceğiniz yeni veri de önceden bilinmediği için önbelleğin bir anlamı yoktur. Hız ancak işlemcide birden fazla register seti varsa kazanılır: P0'ın register seti kenarda durur, işlemcideki aktif register seti işaretçisi değiştirilir; tek bir değişiklikle örneğin 16 register'ın hepsi birden değişmiş olur. PCB çok sık erişilen bir yapı olsa da çoğu zaman önbelleğe girmez, çünkü daha öncelikli alanlar vardır. Denk gelip o anda önbellekte olabilir mi? Olabilir, ama bu bir kural değildir.

Hoca PCB'yi bir benzetmeyle açıkladı: Üniversite öğrencilerin adını, numarasını, aldıkları dersleri, sınıfını ve sınav sonuçlarını bir veri yapısında tutar ve öğrencinin üniversitedeki yaşam döngüsüne göre günceller. Öğrenci ikinci sınıftan üçüncüye geçerken "ikinci sınıfta hangi derslerden başarılı olduğunu unuttuk, o dersleri yeniden al" denemez. İşlemciden bir proses alındığında da, proses işlemciye yeniden verildiğinde en son nerede kaldıysa oradan devam edebilmesi için onun gelişimini tutan bir veri yapısı gerekir. Bu yapı PCB'dir.

## 6. Bağlam Değiştirme (Context Switch)

### 6.1 Neden prosesler arasında geçiş yapılır?

Sistemde tek bir proses yoktur, birden fazla proses vardır. Sistem kaynaklarını verimli kullanmak için prosesler arasında geçiş yapmak gerekir:

- **Kullanımı (utilization) artırmak için:** I/O başlatan bir prosesin işlemciyi boşu boşuna meşgul etmesinin anlamı yoktur; I/O bitene kadar başka bir proses çalıştırılabilir.
- **Etkileşimi artırmak için:** etkileşimli bir sistemde bir işe başlamak için diğer işin bitmesini beklemenin anlamı yoktur. İşler arasında küçük küçük gezinip her işe biraz ilerleme payı verilirse daha etkileşimli bir yapı oluşur.

### 6.2 P0'dan P1'e geçiş

Slayttaki şekilde iki proses vardır: solda P0, sağda P1, ortada işletim sistemi (ekrandan, 00:35:00). Akış şöyledir:

```text
P0 executing
   -> interrupt or system call
      OS: save state into PCB0
          ...
          reload state from PCB1
   -> P1 executing                     (bu sırada P0 idle)
   -> interrupt or system call
      OS: save state into PCB1
          ...
          reload state from PCB0
   -> P0 executing                     (bu sırada P1 idle)
```

İlk anda P0 çalışmaktadır. Bir kesme ya da prosesin çağırdığı bir sistem çağrısı gibi bir sebeple işletim sistemi bu prosesi kenara çeker. Kenara çekmek, PCB'nin güncellenmesi demektir: işlemcide çalışan prosesin program counter ve register değerleri, yani bütün register seti alınıp PCB0'a yazılır. Sonra ready queue'da bekleyen proseslerden biri seçilir, seçilen prosesin PCB'sindeki bilgiler (register'lar, program counter vb.) yüklenir ve yeni proses çalışmaya başlar.

P0'ın çalışmasının bittiği an ile P1'in çalışmaya başladığı an arasında ciddi bir boşluk vardır; bu sürede işlemci boştadır (idle). Bu süre **context switch time**, yani bağlam değiştirmeye harcanan zamandır. İlk bağlam P0'dır, sonra P1'e geçilir; bağlam değiştirilmiş olur.

### 6.3 Ek yük olarak context switch

Bu iş normalde oldukça hızlı yapılmalıdır. Tasarım uygun değilse ve sürekli P0 ile P1 arasında geçiş yapılırsa, işlemci zamanı uygulamaların asıl amacına yönelik iş yapmak yerine geçişe harcanır. Bu yüzden context switch süresinin mümkün olduğunca kısa olması ve geçişin bu kayıp gözetilerek verimli yapılması beklenir.

> **Hocanın vurgusu:** Context switch bizim için bir ek yüktür (overhead). CPU kullanımı açısından boşa harcanmış zamandır; mümkün olduğunca azaltılmalıdır.

Bu süreyi kısaltmak için kullanılan yapılardan biri birden fazla register setidir. Hoca, yanlış hatırlamıyorsa Sun işlemcilerinde 32 register seti olduğunu söyledi. Bu işe yarar, ama sistemde 32 proses olacak diye bir sınır yoktur; bu sayı aşılınca yine context switch için ek zaman harcanır. Yani böyle çözümler her koşulda kusursuz çalışmaz.

> **Ders sonrası not:** Sun'ın SPARC işlemcilerindeki bu mekanizma büyük olasılıkla "register windows" (register pencereleri) olarak bilinen yapıdır; pencere sayısı işlemci modeline göre değişir. Hocanın verdiği 32 sayısı kendi ifadesiyle kesin değildir.

Aradan sonra hoca konuyu yeniden toparladı. Burada "context" ile kastedilen, prosesin kendisini tanımlayan bütün parçaların bir araya geldiği yer, yani PCB'dir; o prosesle ilgili bütün içerik PCB'dedir. Context switch süresi iki şeye bağlıdır:

- **Donanım:** donanımın sağladığı mekanizmalar ve yapı (örneğin çoklu register seti).
- **Yazılım:** işletim sisteminin tanımladığı sürecin karmaşıklığı. PCB ne kadar büyükse geçiş o kadar uzun sürer. Ayrıca geçişte bir karar da verilir; karar mekanizmasının ne kadar karmaşık kriterlere dayandığı da süreyi etkiler.

## 7. Proses Zamanlama ve Kuyruklar

### 7.1 Amaç ve kuyruk türleri

Slayttaki maddeler (ekrandan, 00:40:00):

- İşlemci kullanımını en çoğa çıkarmak, zaman paylaşımı (time sharing) için prosesleri işlemciye hızla almak.
- **Process scheduler**, mevcut prosesler arasından işlemcide bir sonraki çalışacak olanı seçer.
- Prosesler için zamanlama kuyrukları tutulur:
  - **Job queue:** sistemdeki bütün prosesler.
  - **Ready queue:** ana bellekte bulunan, hazır ve çalışmayı bekleyen bütün prosesler.
  - **Device queues:** bir I/O cihazını bekleyen prosesler.
  - Prosesler bu kuyruklar arasında yer değiştirir.

Zamanlayıcı ready queue'da bekleyen proseslerden birini, hedefe uygun bir kritere göre seçer. Kriterler (etkileşimli bir sistem mi, toplu iş (batch) sistemi mi, gerçek zamanlılık mı isteniyor) ilerideki haftalarda ayrıntılı konuşulacak. Seçimi yaparken context switch'i ve ona harcanan zamanı da en aza indirmek gerekir.

Kuyruklara neden ihtiyaç vardır? İşletim sistemi başlarken tek bir proses olarak başlar, sonra diğer prosesler ayağa kalkar; oturum açınca terminal prosesi ayağa kalkar ve bu böyle dallanarak bir ağaç oluşturur. Her birinin arasında bir parent-child (ebeveyn-çocuk) ilişkisi vardır; bu ilişkiyi sürdürmek için bir liste gerekir. Ayrıca ready durumundaki prosesler için bir kuyruk, I/O bekleyen prosesler için de kuyruk gerekir. I/O tarafında tek bir kuyruk değil, her I/O cihazı için ayrı bir kuyruk olması çok daha mantıklıdır. Bu kuyrukların tamamını içeren bir yapı oluşturulur.

### 7.2 Kuyrukların gerçeklenmesi

Bu kuyruklar çoğu işletim sisteminde bağlı liste (linked list) olarak tutulur; liste tek yönlü ya da çift yönlü olabilir. Ready queue'nun bir başlangıç noktası (head) ve bir sonu (tail) vardır. Kuyruğa gelen her proses listeye eklenir. Yeni bir proses ekleneceğinde bağlı liste işlemleri uygulanır: listenin sonundaki PCB'nin gösterdiği yer şimdiye kadar boştur (null, "topraklanmış gibi"); bu bağlantı yeni eklenen PCB'yi gösterecek biçimde güncellenir, tail de yeni eklenen PCB'yi gösterir. Disk, teyp, USB ya da terminal gibi cihazlar için de aynı biçimde birer kuyruk oluşturulur; o cihazdan okuma ya da yazma bekleyen proses o cihazın kuyruğuna alınır.

<!-- BELİRSİZ: Ready queue ve cihaz kuyruklarını gösteren slaytın (head/tail ve PCB zincirleri) karesi yok; anlatım altyazıdan kuruldu. -->

### 7.3 Linux'ta task_struct

Linux tarafında proses bilgisi `task_struct` adlı yapıda tutulur. Hocanın saydığı alanlar şunlardır:

- Prosesin kimliği (pid).
- Prosesin durumu (state).
- Zamanlamayla ilgili zaman dilimi (time slice) bilgisi.
- Parent prosese bir bağlantı.
- Child prosesler varsa onlara bir bağlantı (bağlı liste yapısına dikkat).
- Prosesin açtığı bütün dosyaların listesi.

<!-- BELİRSİZ: task_struct alanlarının slayttaki tam C adları karede görünmüyor; liste altyazıdan alındı. -->

### 7.4 Varsayılan dosya tanımlayıcıları

Bir proses oluşturulduğunda varsayılan olarak üç dosya tanımlayıcısı (file descriptor) vardır. C'de genelde dosya işaretçisi (file pointer) üzerinden konuşulur, ama alt seviyede tanımlayıcılar vardır; `open` çağrısı prosese bir dosya tanımlayıcısı döndürür.

| Tanımlayıcı | Anlamı | Varsayılan bağlantı |
|---|---|---|
| 0 | standart giriş (standard input) | terminal |
| 1 | standart çıkış (standard output) | terminal |
| 2 | standart hata (standard error) | terminal |

`read` yapınca 0 numaralı tanımlayıcı üzerinden terminalden okunur. `printf` ya da `write` ile doğrudan standart çıkışa yazılır, o da terminale yönlendirilmiştir. Hata da oraya yönlendirilmiştir. Üç ayrı tanımlayıcı olmasının nedeni, bunların istenirse farklı yerlere yönlendirilebilmesidir; log yönetimi de arka planda bir bakıma bunu kullanır.

### 7.5 Zamanlamanın gösterimi

Slayttaki kuyruk diyagramı (ekrandan, 00:55:00) şöyle okunur:

```text
ready queue --> CPU --> (çıkış)
CPU'dan ayrılma yolları:
  I/O request          -> I/O queue -> I/O          -> ready queue
  time slice expired                                -> ready queue
  fork a child         -> child executes            -> ready queue
  wait for an interrupt-> interrupt occurs          -> ready queue
```

Zamanlayıcı ready queue'daki bir prosesi kriterine göre seçip işlemciye yerleştirir. Proses şu durumlarda kesilebilir:

- **I/O isteği:** I/O bitmeden işine devam edemeyeceği için işlemciyi boşuna tutmanın anlamı yoktur; proses ilgili I/O cihazının kuyruğuna eklenir. Sonra ready queue'dan başka bir proses CPU'ya yerleştirilir.
- **Zaman diliminin dolması:** zamanlayıcı herkese eşit ya da önceliklendirilmiş bir çalışma süresi verecek biçimde tanımlandıysa, süre dolunca zamanlayıcı devreye girer, prosesi işlemciden alıp ready queue'ya koyar ve yeni bir proses seçer. Teknik olarak bu da bir kesme oluşması durumudur; herhangi bir kesme oluştuğunda çalışan proses benzer şekilde kenara konur.
- **Child oluşturma (fork):** her proses başka bir prosesin child'ı ya da parent'ıdır; bir proses yeni bir proses oluşturmak isteyebilir. Buna fork denir, çünkü düz ilerleyen yol o noktada çatallanır. Fork, çalışan prosesin bir kopyasının oluşturulmasıdır; proses kimliği ve parent proses kimliği gibi birkaç alan kopyaya özeldir. Fork'la birlikte ready queue'ya yeni bir proses konmuş olur. CPU'da çalışan proses de kopyalama sırasında kesintiye uğrar ve ready queue'ya konur. Sonra zamanlayıcı bu kuyruktan herhangi birini seçer; seçilenin parent ya da child olması gerekmez.

## 8. Zamanlayıcı Türleri

### 8.1 Short-term ve long-term

Slayttaki tanımlar (ekrandan, 01:00:00):

- **Long-term scheduler (job scheduler):** hangi proseslerin ready queue'ya getirileceğini seçer.
- **Short-term scheduler (CPU scheduler):** sıradaki çalışacak prosesi seçer ve CPU'yu ona ayırır. Bazen sistemdeki tek zamanlayıcıdır.

Şimdiye kadar konuşulanların hepsi short-term scheduler'ın işidir: bir sonraki zaman diliminde işlemcide çalışacak prosesi ready queue'dan seçip işlemciye vermek.

Long-term scheduler'ın yanında "job scheduler" yazması bir ipucudur. Toplu iş (batch) yapısında bir sistemde ikincil bellekte çalıştırılmayı bekleyen bir grup iş vardır. Hepsini birden belleğe alıp kullanamazsınız; bir kritere göre bir kısmını seçip belleğe getirirsiniz ve çalıştırılmalarını beklersiniz. Bu seçimi yapan yapı long-term scheduler'dır.

Çoğu sistemde yalnız short-term scheduler görülür. Bugün kullanılan sistemler etkileşimlidir; çalıştırabileceğinden fazlasını çalıştırmaya zaten imkân yoktur, sistem kendi kendini frenler.

### 8.2 Hız gereksinimleri

- **Short-term scheduler** çok sık, art arda çalıştırılır; bu yüzden seçimini çok hızlı yapmalıdır. Baştaki P0-P1 şeklindeki boşluğun bir kısmı PCB0'ı yazıp PCB1'i okumaktan, bir kısmı da short-term scheduler'ın P0 durunca hazır prosesler arasından P1'i seçmesinden oluşur. Slaytta milisaniyeler yazar, ama daha hızlı olması daha iyidir.
- **Long-term scheduler** için hoca şu benzetmeyi yaptı: önünüzde harıl harıl çalışan bir makine, kenarda da bir yığın iş var. Yığından hangilerini makineye atarsanız makinenin daha verimli çalışacağına karar veriyorsunuz. Bu kararı verirken biraz daha zaman harcamak makinenin daha verimli sonuç üretmesini sağlayabilir. Saatler mertebesinde bir şey beklenmez, ama short-term'e göre daha rahat çalışabilir: birinde milisaniyeler, diğerinde saniyeler konuşulur.

### 8.3 I/O-bound ve CPU-bound prosesler

Bir proses zamanının bir kısmını CPU'da, program kapsamında tanımlı hesaplamaları yaparak geçirir. Bir kısmını da hesaplama değil, I/O, yani bir kaynaktan okuma ya da ürettiği sonucu bir hedefe yazma için kullanır. I/O işlemleri fazlaysa **I/O-bound**, CPU kullanımı fazlaysa **CPU-bound** proses denir.

Long-term scheduler seçimde buna dikkat etmelidir:

- Hep I/O-bound prosesler seçilirse: birinci proses ready queue'dan alınıp işlemciye konur, hemen bir I/O başlatır ve I/O kuyruğuna gider. İkincisi biraz çalışır, o da I/O kuyruğuna gider; üçüncüsü de. Hepsi tren gibi birbirini izler, hepsi I/O kuyruğunda bekler ve işlemci boş yatar.
- Hep CPU-bound seçilirse: hepsi ready queue'da birbiri ardına bekler; çıkan geri gelir.
- Her iki durumda da çok programlılık zayıflar. Bir kısmı I/O-bound, bir kısmı CPU-bound seçilebilirse sistemin kullanımı artar.

### 8.4 Medium-term scheduler

Aradan sonra hoca, "şimdiye kadar söylemediği" üçüncü bir zamanlayıcıdan bahsetti (ekrandan, 01:20:00). Medium-term scheduler bellekte duran prosesler ile kenarda (ikincil bellekte) duran prosesler arasındaki geçişi sağlar. Bellekte çalışmakta olan prosesler varken yeni bir prosesin sisteme alınması gerekiyorsa ve bellekte yeterli yer yoksa, bellektekilerden biri ya da birkaçı dışarı alınır, yerine yenisi konur.

- Dışarı alma işlemine **swap out** denir.
- Kenardaki depolama alanından seçip belleğe, ready queue'ya geri getirme işlemine **swap in** denir.

Slayttaki şekil:

```text
                 +--------------------------------------+
   swap in  <----| partially executed swapped-out procs |<---- swap out
     |           +--------------------------------------+         ^
     v                                                            |
 --> ready queue -------------------------> CPU ------------------+---> end
     ^                                       |
     |                                       v
     +------- I/O <------- I/O waiting queues
```

Bu kararı veren ve geçişi sağlayan yapıya medium-term scheduler denir.

## 9. Proses Oluşturma: fork ve exec

### 9.1 Proses ağacı, pid ve kaynak paylaşımı

Slayttaki maddeler (ekrandan, 01:25:00):

- Parent prosesler child prosesler oluşturur; onlar da başka prosesler oluşturur ve bir proses ağacı oluşur.
- Prosesler genelde bir proses kimliği (process identifier, **pid**) ile tanınır ve yönetilir.
- Kaynak paylaşımı: parent ve child'lar bütün kaynakları paylaşır; ya da child'lar parent'ın kaynaklarının bir alt kümesini paylaşır; ya da hiç kaynak paylaşmazlar.
- Çalışma: parent ve child'lar eşzamanlı (concurrently) çalışır; ya da parent, child'lar sonlanana kadar bekler.

Her prosesin benzersiz (unique) bir kimliği vardır. Bu kimlik işletim sistemine göre 32 ya da 64 bitlik bir sayı olarak sıralı biçimde ilerliyor diye düşünülebilir. Sayının sonuna gelince başa dönülür; o zamana kadar kullanılmayan kimliklerin oluşmuş olması beklenir. Örneğin sistem açılınca 5 numaralı proses oluşur ve bir servis olarak ömür boyu çalışır; ama 100 numaralı proses bir kullanıcı prosesiydi, sonlandı ve kimliği boşa çıktı. Sınırları tüketmek de kolay değildir, çünkü sistemlerde çılgınca proses oluşturulmaz.

Her proses bir prosesin child'ı, başka bir prosesin de parent'ı olabilir. Parent-child ilişkisindeki prosesler teknik olarak aynı kaynakları paylaşır, aynı kaynaklara erişimleri vardır; aralarındaki fark sonradan yapılan farklılaştırmayla sağlanır. Parent ve child normalde bir arada, eşzamanlı ya da paralel çalışabilir. Tek işlemcide paralel çalışma mümkün değildir, eşzamanlı (concurrent) olur.

Sorumlu bir proses olarak parent'ın, yarattığı child'ların bitmesini beklemesi ve bitme durumlarını kontrol etmesi beklenir. terminated durumunun yeri burada tekrar gelir. Bunun istisnaları ya da bilinçli olarak böyle yapılmayan durumlar da olabilir.

### 9.2 fork ve exec

Proses yaratmak için **fork** sistem çağrısı vardır. Bu çağrı yeni prosesi sıfırdan yaratmaz; fork'u çağıran prosesin bir kopyasını oluşturur. Child ve parent birbirinin birebir kopyasıdır; PCB tarafından bakıldığında aradaki tek fark proses kimliği ve parent proses kimliğidir.

Bir prosesin birebir kopyasını yaratmanın faydası, kopya oluşturulduktan sonra child'a farklı işler yaptırabilmektir. Bunun iki yolu vardır:

- **Kaynak kodla farklılaştırma (differentiation by source code):** fork'un dönüş değerine göre parent ve child koddaki farklı dalları çalıştırır.
- **exec sistem çağrısı:** prosesin bellek düzenindeki text alanı değiştirilir, yani prosese başka bir programın kodu yüklenir.

### 9.3 fork-exec-exit-wait akışı

Slayttaki şekil (ekrandan, 01:30:00):

```text
            parent
  fork() ----------------------------------> wait ----> resumes
     \                                        ^
      \ child                                 |
       +-----> exec() ---------------------> exit()
```

Fork çağrısından önce tek bir proses, yani parent vardır. Fork çağrıldığı an iki proses olur: üstten devam eden parent ve alttan devam eden yeni child. Child, parent ile aynı programın parçasıdır ve aynı şeyi çalıştırır. Farklı bir şey yüklemek isterseniz fork'tan sonra child'da exec ile yeni bir program yüklersiniz. Child çalışır ve normal akışta bitmek için exit'i çağırır; sonra terminated durumuna geçer. Parent'ın tek bir child'ı olmak zorunda değildir. Parent wait noktasına geldiğinde, yani child'ın sonucunu bekleyip ondan sonra devam edecekse, bekler ve terminated durumuna geçen child'ın çıkışıyla ilgili bilgiyi alır.

### 9.4 Çıkış kodları

Unix sistemlerde her programın, komut satırından da çalıştırılsa başka bir proses tarafından da çalıştırılsa, bir çıkış kodu vardır. C'de `main` fonksiyonu yazılırken dönüş tipi olarak `void` değil `int` yazılmasının nedeni budur: program `return` ya da `exit` ile bir değer döndürür ve onu çalıştıran proses bu dönüş değerini kontrol edebilir.

Genel geçer kabul şudur: her şey yolundaysa 0, değilse farklı bir değer. Örneğin açılması gereken bir dosya açılamadıysa program bir hata koduyla sonlanır. Hoca örnek olarak tercihen negatif bir değer ya da cihaz erişim hatası için 1001, 2000; bellek ayıramama için 3000 serisinden bir kod verilebileceğini söyledi. Bu kodlar tamamen programa özgüdür; değiştirilemez bir kural değil, genel kabul görmüş bir alışkanlıktır.

> **Ders sonrası not:** Hoca negatif ya da 1001, 2000, 3000 gibi çıkış kodlarından söz etti. Unix'te parent `wait` ile çıkış kodunun yalnız en düşük 8 bitini alır (0-255). Linux'ta denendiğinde `exit(-1)` 255, `exit(1001)` 233, `exit(2000)` 208, `exit(3000)` 184 olarak okundu. Anlamlı hata kodları bu yüzden 0-255 aralığında seçilmelidir.

### 9.5 fork'un dönüş değeri

Slaytta, `pid_t` tipinde `pid` adlı bir değişkene fork'un dönüş değerinin atandığı bir C programı gösterildi. Fork çağrısından sonra sistemde iki proses vardır: çağrıyı gerçekten yapan ve onun birebir kopyası olan yeni proses. İkisi de çağrıdan geri döner, bu yüzden ikisine de bir değer döndürülmesi gerekir:

| Dönüş değeri | Anlamı | Hangi proseste |
|---|---|---|
| $< 0$ | fork başarısız, yeni proses oluşmadı | yalnız parent var |
| $= 0$ | fork başarılı | child |
| $> 0$ (child'ın pid'i) | fork başarılı | parent |

Fork neden başarısız olabilir? O anda bellek yetersiz olabilir; önceki haftada konuşulan accounting ve `ulimit` ayarları, prosesi çalıştıran kullanıcının daha fazla proses oluşturmasına ya da prosesin daha fazla kaynak kullanmasına izin vermiyor olabilir.

Slayttaki programın akışı altyazıdan şöyle kurulabilir: pid sıfırdan küçükse hata çıktısına "fork failed" yazılır ve `return 1` ile çıkılır. Pid sıfırsa child'dayız ve child'da `ls` komutu çalıştırılır. Pid pozitifse parent'tayız; parent `wait` ile child'ın bitmesini bekler (nasıl bittiğini değerlendirmez) ve sonunda `return 0` ile temiz biçimde döner.

<!-- BELİRSİZ: Bu C programının (pid < 0 / pid == 0 / else wait) tam kodu karede yok; akış altyazıdan kuruldu, exec çağrısının tam biçimi okunamadı. -->

İkinci hoca ayrıca şunu ekledi: POSIX standardında, Unix'ten gelen alışkanlıkla iki farklı dönüş değeri üreten tek sistem çağrısı fork'tur; diğer bütün sistem çağrıları tek dönüş değeri verir. Birini parent'a, birini child'a döndürür. Hatasızlık 0 ile ifade edildiği için 0 child'a döner ki child hatasız devam edebilsin. Parent'a da başlattığı prosesin kimliği döner, çünkü parent'ın başlattığı child'ı sonlanana kadar beklemesi gerekir; hoca bunu "bir alışkanlık, bir kibarlık" diye nitelendirdi.

## 10. fork Örnekleri

### 10.1 Basit fork örneği (fork1.c)

Kontrolsüz, ideal olmayan ama fikri gösteren bir örnek (ekrandan, 01:35:00):

```c
#include <stdio.h>
#include <unistd.h>

int main ( void )  {

        printf("Message before fork\n");

        fork();

        printf("Message after fork\n");

        return 0;
}
```

Ekrandaki terminal çıktısı:

```text
$ ./Fork1
Message before fork
Message after fork
$ Message after fork
```

"Message before fork" bir kez, "Message after fork" iki kez yazılır. Fork başarılı olmuştur; fork'tan dönüldüğü an hem parent hem child vardır ve ikisi de sondaki `printf`'i çalıştırır. İkinci mesajın komut isteminden sonra kaymış görünmesi, iki ayrı prosesin farklı zamanlarda yazmasındandır.

> **Ek bilgi (derste anlatılmadı):** Bu örnekte çıktı terminal yerine bir dosyaya ya da boruya (pipe) yönlendirilirse "Message before fork" da iki kez görünebilir. Terminalde standart çıkış satır satır tamponlanır, dosya ya da boruda ise tam tamponlanır; fork anında boşaltılmamış tampon child'a da kopyalanır. Aynı nedenle `exec` ile değiştirilen bir prosesin boşaltılmamış `printf` çıktısı kaybolabilir. Bu not için örnekler Linux'ta yönlendirilmiş çıktıyla denendi.

### 10.2 Soru-cevap: fork hatası iki prosesi de etkiler mi?

**Soru:** Fork işlemi sonucunda oluşan hatadan iki proses de etkilenir mi?

**Cevap:** Fork'a girmeden önce ortada yalnız parent vardır. Fork sistem çağrısı başlatılınca iş işletim sistemine geçer ve işletim sistemi çağrıyı yapan prosesin bir kopyasını oluşturmaya çalışır. Kopyalama sırasında hata olursa yeni proses oluşmaz. Dolayısıyla dönülen yer otomatik olarak parent'tır. İkinci hoca da şunu ekledi: sistem çağrısında hata olur ve sonuç negatif dönerse child oluşturulamamıştır; ikisini birden etkilemesi söz konusu değildir, etkilenen parent'tır. Fork gerçekleşmemiştir, hâlâ tek bir akış vardır; pid sıfırdan küçükse child varmış gibi davranmanın anlamı yoktur.

### 10.3 Kendini tanıma (fork2.c)

Önceki örnekte kimin parent kimin child olduğuna bakılmadı. Bu, fork'un dönüş değerinden anlaşılabilir; ayrıca iki prosesin kimliklerinin benzersiz olması gerekir. Slayttaki örnek (ekrandan, 01:40:00):

```c
#include <stdio.h>
#include <unistd.h>

int main ( void )  {

        int forkResult;

        printf("process id : %i\n",getpid());
        forkResult = fork();
        printf("process id : %i - result : %d\n",
                getpid(), forkResult);

        return 0;
}
```

Slayttaki notlar: parent proseste fork child'ın pid'ini döndürür; child proseste fork 0 döndürür.

Ekrandaki çıktı:

```text
$ ./Fork2
process id : 2682
process id : 2682 - result : 2683
$ process id : 2683 - result : 0
```

Adım adım okuma:

- Önce `getpid()` çağrısıyla prosesin kimliği alınıp yazdırılır: 2682. Bu satırın yanında sonuç yoktur, çünkü henüz fork yapılmamıştır.
- Sonraki satır "process id : 2682 - result : 2683". Dönüş değeri sıfırdan büyük olduğu için bu satırı parent yazmıştır. Fork başarılıdır ve yeni prosesin kimliği 2683'tür.
- Son satır "process id : 2683 - result : 0". Fork'un dönüş değeri yeni proses için 0'dır.

Bu sonuç farkı kullanılarak kaynak kod üzerinden proseslerin farklı davranması sağlanır.

### 10.4 Kaynak kodla farklılaştırma

Sonraki slaytta aynı fikir bir kez daha gösterildi: kendi programınızda farklı görevleri farklı proseslere yaptırmak istiyorsanız fork'u çağırır, dönüş değerine göre parent'a ve child'a farklı görevler atarsınız. Örnekte önce prosesin kimliği yazdırılmış (2767), sonra fork çağrılmıştır; parent tarafında 2767 kimliğiyle başlayan farklı bir çıktı, child tarafında 2768 kimliği görülmüştür.

<!-- BELİRSİZ: 2767/2768 kimlikli "differentiation by source code" slaytının kodu ve çıktısı karede yok; değerler altyazıdan alındı. -->

Hoca burada bir uyarı yaptı: kimlikler birbirini izleyen sayılar gibi görünse de her zaman böyle olacağının garantisi yoktur. Örnekleri kendi sanal makinesinde çalıştırdığı ve araya başka proses girmediği için kimlikler şans eseri art arda gelmiştir.

## 11. exec ile Yeni Program Yükleme

### 11.1 Kabuk örneği

Kaynak kod üzerinden farklı iş yaptırmak her zaman makul değildir. En basit örnek komut satırıdır: sürekli farklı komutlar çalıştırırsınız, ama her birini kendiniz yazmazsınız; komutların bir kısmı kabuğun (shell) içindedir, bir kısmı ise dışarıdaki programlardır. Kabuğun yapması gereken şudur: terminalden bir komut gelince bunun kabuğun kendi içinde yapacağı bir şey mi, yoksa dış bir program mı olduğunu anlar. Dış programsa bir proses oluşturur, o prosese çalıştırılmak istenen programı yükler, programı çalıştırıp sonucunu bekler ve sonuca göre bir sonraki adımda ne yapacağını değerlendirir.

Bu iş için **exec** kullanılır. Exec aslında bir sistem çağrısı ailesinin genel adıdır (`execl`, `execlp`, `execv` gibi). Bunlar ortam değişkenlerinin (environment variable) verilip verilmemesi ve yolun nasıl verileceği gibi farklarla ayrılır; ayrıntıları okunabilir. Kabuk kullanımı ve proseslerle ilgili laboratuvar uygulamalarında bunlar daha ayrıntılı anlatılacak.

### 11.2 Basit exec örneği (exec.c)

Önceki örnek geliştirilmiş; child tarafına `printf`'in yanında bir de exec çağrısı konmuştur (ekrandan, 01:45:00):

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

`execl` çağrısında çalıştırılacak komut (`/bin/ls`), ona verilecek parametre (`-l`, sonuçları liste hâlinde göster) ve listelenecek dizin (`/etc/apache2/conf.d/`) belirtilmiştir.

Ekrandaki çıktı:

```text
$ ./Exec
Parent does stuff and then calls fork...
... parent do something completely different
$ Child runs an executable...
/bin/ls: cannot access /etc/apache2/conf.d/: No such file or directory
```

İlk satırı fork'tan önce parent yazmıştır. Fork'tan sonra hangi prosesin önce çalışacağı bilinemez; burada önce parent, sonra child çalışmıştır. Son satırdaki hata mesajı exec'in çalışmadığı anlamına gelmez. Mesajı `/bin/ls` üretmiştir: ya sistemde bu dizin yoktur ya da programı çalıştıran kullanıcının oraya erişme yetkisi yoktur; hangisi olduğu buradan anlaşılamaz. Exec ile çalıştırılan `ls` programı çalışmış, istenen şeyi yapmaya çalışmış ve kendisi bir hata üretmiştir.

> **Hocanın vurgusu:** Bu çıktıya bakıp exec çalışmamış demeyin. Exec'in de dönüş kodları vardır; bunları değerlendirmeli, ayrıca child'ın dönüş değerini wait ile kontrol etmelisiniz.

### 11.3 Bir Solaris sisteminde proses ağacı

Bütün prosesler arasında bir parent-child ilişkisi vardır. Slaytta bir Solaris örneği verilmiştir; aynısı Linux, diğer Unix türevleri ya da Windows için de oluşturulabilir, çünkü temel yapı hepsinde aynıdır. Sistem çağrılarının adları farklı olabilir, ama yaptıkları şey aynıdır: bir kopya oluştur, kopyaya exec ile yeni program yükle.

Hocanın anlattığı ağaç kabaca şöyledir: önce açılıştaki ilk proses (zamanlayıcı prosesi) oluşur; o, bir kopya oluşturup ona init'i yükler. Init'ten ağ servisi (inetd) ve oturum açma prosesleri oluşur. Oturum açmadan grafik arayüzle giriş yapmayı sağlayan yapı oluşur; o da hangi kabuk kullanılacaksa (örnekte C shell) onu açar ve bu böyle sürer.

<!-- BELİRSİZ: Solaris proses ağacı slaytının karesi yok; düğüm adları altyazıdan (Whisper bozması) kuruldu, pid değerleri okunamadı. -->

## 12. Proses Sonlandırma ve atexit

### 12.1 return ve exit

Programlarda adım adım ilerlenir; hata durumunda ya da her şey normalse `return` ile çıkılır. Her zaman `return` kullanmak gerekmez, `exit` ile de çıkılabilir, ama hangisinin ne zaman kullanıldığı önemlidir. Thread'ler konusunda ayrıntılı görülecek: bir thread içinde `exit` çağrılırsa yalnız thread'den değil bütün prosesten çıkılır, her şey yok edilir. `return` ise fonksiyondan dönmektir; `main` içinde yapılınca `main`'in dönüş noktası da sonunda exit'e gidilecek yere gitmek anlamına gelir.

### 12.2 Sonlanma sırasında olanlar

Slayttaki maddeler (ekrandan, 01:50:00):

- Proses son komutunu çalıştırır ve işletim sisteminden kendisini silmesini ister (**exit**).
  - Child'ın çıkış verisi parent'a geçer (**wait** ile).
  - Prosesin kaynakları işletim sistemi tarafından geri alınır.
- Parent, child proseslerin çalışmasını sonlandırabilir (**abort**):
  - Child kendisine ayrılan kaynakları aşmıştır.
  - Child'a verilen görev artık gerekli değildir.
  - Parent çıkıyordur.
    - Bazı işletim sistemleri parent sonlanırsa child'ın devam etmesine izin vermez.
    - Bütün child'lar sonlandırılır: **cascading termination**.

`return` ya da `exit` çağrıldığı andan itibaren işletim sistemi devreye girer ve prosese ayrılan kaynakları geri alır (deallocate). Ama her şeyi ortadan kaldırmaz: parent hâlâ sistemde çalışıyorsa, prosesin çıkış durumu kenarda saklanmaya devam eder. Parent sizi beklemeden çıkıp gittiyse ya da başka bir sorun yüzünden ortadan kaybolduysa, proses bir tür "evlatlık" sürecine girer ve doğrudan en baştaki prosese bağlanır; temizliği o yapar.

Bir proses kendi child'ını her zaman sonlandırabilir. Bağımsız başka bir prosesi ise yalnız onu çalıştıran kullanıcının tanımlı yetkileri dahilindeyse sonlandırabilir.

İkinci hoca cascading termination için şunu ekledi: bunlar Unix ve türevlerinde doğrudan karşılaşılacak durumlar değildir. Parent sonlanınca child'ın çalışmasına izin vermemek çoğu zaman tercih edilmez, çünkü öyle olsaydı servis veren sunucu tarzı prosesler oluşturulamazdı. Yine de parent'ın düzgün biçimde sonlanması sorun çıkmaması için gereklidir.

### 12.3 Bunlar sistem çağrısıdır

İkinci hoca şunu "basa basa" vurguladı:

> **Hocanın vurgusu:** Örneklerdeki `fork`, `exec`, `getpid`, `exit` fonksiyon çağrısı gibi görünse de her biri bir sistem çağrısıdır. Bunları bir API gibi kütüphaneden fonksiyon tarzında çağırırız, ama arkada ilgili sistem çağrısı tetiklenir. Bunu hiçbir zaman unutmayın.

Ayrıca slaytlardaki kod örnekleri, yapısal programlamada defalarca söylenen kuralları ihlal ederek yazılmıştır: bir sistem çağrısı vardır ama dönüş değerini kontrol eden yoktur. Bunun nedeni koda ekrana ve slayta sığdırabilmektir. Gerçek kodda bir sistem çağrısını öylece yazıp geçmek olmaz; dönüş değeri ve hata durumu kontrol edilmeli, yalnız "parent mıyım, child mı" diye değil, önce "fork'ta hata var mı" diye bakılmalıdır.

> **Hocanın vurgusu:** Sistem çağrılarının dönüş değerini her zaman kontrol edin.

### 12.4 atexit

Proses yalnız kendi isteğiyle değil, başka sebeplerle de sonlandırılabilir: parent'ı ya da yetkice daha yukarıdaki bir proses onu sonlandırabilir. Neredeyse her proses çalışırken kaynaklara erişir: dosya açar, bellek alanı ayırır, cihazlara erişir; işletim sistemi de bunların kaydını tutar. Yani proses her yerde iz bırakır ve sonlanacağı zaman etrafını toplaması gerekir. Bunun yollarından biri `atexit` kullanmaktır. `atexit` ile, sonlanma sırasında çalıştırılacak bir fonksiyon kaydedilir.

Örnek kullanım: bir dosya kopyalıyorsunuz ya da bir dosyaya yazıyorsunuz ve birden sonlanmanız gerekiyor. Yazma tamponlu (buffered) bir işlemdir; özellikle tamponsuz (unbuffered) olacağını söylemediyseniz, tampon boşaltılmadıkça (flush) ya da tamponun sonuna ulaşılmadıkça yazdığınızı sandığınız bilgi dosyaya yazılmaz. `atexit` ile kaydedilen fonksiyonda tamponun boşaltılması istenebilir, kullanılan bellek alanı serbest bırakılabilir; yani bütün kaynaklar temiz biçimde toparlanabilir.

Slayttaki örnek (ekrandan, 01:55:00):

```c
#include <stdio.h>
#include <stdlib.h>
#include <unistd.h>

void parentCleaner ( void );

int main ( void )  {

        if(fork())  { // parent process
                atexit(parentCleaner);
                printf("this is parent %i\n",getpid());
        } else  {     // child process
                printf("this is child %i\n",getpid());
        }
        exit(0);
}

void parentCleaner ( void )  {

        printf("cleaning up parent...\n");

}
```

Slayttaki not: proses sonlanırken kaynakları temizleyecek bir fonksiyon kaydeder.

Ekrandaki çıktı:

```text
$ ./Exit1
this is parent 3262
cleaning up parent...
$ this is child 3263
```

İkinci hoca bir ayrıntıya dikkat çekti: `atexit` parent dalında çağrıldığı için (adı da zaten `parentCleaner`), yalnız parent'ın sonlanmasında çalışır; child'ın sonlanmasında geçerli değildir. Fork'tan sonra farklılaştırmanın yapıldığı yerde çağrılmıştır. Fork'tan önce çağrılmış olsaydı hem parent hem child için geçerli olurdu.

## 13. Zombi ve Yetim Prosesler

Parent-child ilişkisinde iki sorun olabilir: biri sonlanır, öbürü sonlanmaz ya da tersi. Yani parent'ın sonlanıp child'ın sonlanmaması ya da child'ın sonlanıp parent'ın bir türlü sonlanmaması. Slaytlarda bu iki durum simüle edildi.

### 13.1 Sonlanmayan parent: zombi (zombie1.c)

Fork'tan sonra parent kısmında sonsuz döngüye girilir; child ise bir satır yazdırıp çıkar (ekrandan, 02:00:00):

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

Program çalıştırıldıktan sonra `ps -ef | grep Zombie` ile proses listesi alınmış ve çalıştırılan programın adını içeren satırlar ayıklanmıştır:

```text
$ ps -ef | grep Zombie
<kullanıcı>  3380  2182 71 03:42 pts/0  00:00:21 ./Zombie1
<kullanıcı>  3381  3380  0 03:42 pts/0  00:00:00 [Zombie1] <defunct>
<kullanıcı>  3402  3382  0 03:43 pts/1  00:00:00 grep --color=auto Zombie
```

Soldan ikinci sütun proses kimliği (3380, 3381, 3402), hemen sağındaki sütun parent proses kimliğidir (2182, 3380, 3382). Üç satırdan biri `grep`'e, diğer ikisi parent ve child'a aittir.

- Kimliği 3380 olan parent hâlâ çalışmaya devam ediyor.
- 3381 child prosestir; parent kimliği 3380'dir. Yanında `<defunct>` yazar, çünkü child bitmiştir. Parent ise hâlâ sistemdedir ama child'la ilgili hiçbir şey yapmamış, durumuna bakmamıştır. Child kayıt olarak terminated durumunda durur ve parent ona hiç bakmayacağı için öyle kalmaya devam eder.

İkinci hoca sorunu şöyle özetledi: her `exit` ile ilişkilendirilmiş bir `wait` olmalıdır. Parent `wait` yapmadığı, yani child'ın bitmesini beklemediği için, child sonlandığında oluşan dönüş değerini aktarabileceği, onu bekleyen bir proses yoktur. Sonuç "defunct" (işlevsiz) bir prosestir: bir sonuç üretmiş, geri döndürmüş ama kimse onunla ilgilenmiyor. Bunun asıl adı **zombi prosestir**. Filmlerdeki ve romanlardaki yaşayan ölüler gibi sistemde vardır ama yaptığı hiçbir şey yoktur.

### 13.2 Önce sonlanan parent: yetim

Sonraki örnekte tersi durum gösterildi: parent çalışıp child'ı beklemeden çıkıp gider, child ise çalışmaya devam eder. Program çalıştırılıp `ps -ef` ile çalışan proseslerin listesi alındığında kimliği 3467 olan, adında "zombie2" geçen proses görülür. Parent kimliği sütununda 1 yazar, çünkü parent zaten çıkıp gitmiştir. 1, init prosesinin kimliğidir; işletim sistemi child'ı otomatik olarak init'e bağlamıştır. Buna **yetim (orphan) proses** denir.

<!-- BELİRSİZ: zombie2 (yetim) örneğinin kodu ve ps çıktısı karede yok; 3467 ve 1 değerleri altyazıdan alındı. -->

Ne yaşayan ölü ne de yetim oluşturulmalıdır; yapılan örneklerde, ödev ve projelerde bunlara dikkat edilmelidir.

## 14. wait ile Child Bekleme

### 14.1 wait örneği (wait1.c)

Parent'ın oluşturduğu child'ın durumunu beklemesi gerektiği söylendi; nasıl beklendiği bu örnekle gösterildi (ekrandan, 02:05:00):

```c
#include <stdio.h>
#include <stdlib.h>
#include <unistd.h>
#include <sys/types.h>
#include <sys/wait.h>

#define numOfChilds 5
int main ( void )  {

        int i;
        int child_status;
        pid_t pid[numOfChilds];
        pid_t wpid;

        for (i = 0; i < numOfChilds; i++)  {
                if ((pid[i] = fork()) == 0)  {
                        exit(100+i);            // create & exit child
                }
        }

        for (i = 0; i < numOfChilds; i++) {
                wpid = wait(&child_status);     // wait for child
                if (WIFEXITED(child_status))  { // check exit status
                        printf("Child %d terminated with exit status %d\n",
                                wpid, WEXITSTATUS(child_status));
                } else {
                        printf("Child %d terminate abnormally\n", wpid);
                }
        }
        exit(0);
}
```

Ekrandaki çıktı:

```text
$ ./Wait1
Child 3630 terminated with exit status 100
Child 3631 terminated with exit status 101
Child 3633 terminated with exit status 103
Child 3634 terminated with exit status 104
Child 3632 terminated with exit status 102
```

Adım adım:

- Üstteki döngü `numOfChilds` kadar, yani makroda tanımlandığı gibi 5 kez döner ve her turda fork ile bir proses yaratılır.
- Fork'un 0 döndüğü yeni proses (child) hemen `exit(100+i)` ile çıkar. Çıkış kodları sırasıyla 100, 101, 102, 103 ve 104'tür.
- Sonraki döngüde child sayısı kadar `wait` çağrılır. `wait`'e `child_status` değişkeninin adresi verilir; işletim sistemi bu değişkeni doldurur. Child normal çıktıysa (`WIFEXITED`) kimliği ve çıkış değeri (`WEXITSTATUS`) yazdırılır.

> **Ders sonrası not:** Hoca örneği anlatırken "proses kimliği sıfırdan farklı ise yeni proses exit ile çıkar" dedi; slayttaki koda göre `exit(100+i)` çağrısını, fork'un **0 döndürdüğü** proses, yani child yapar.

Çıkış sırasına dikkat: ilk proses 100 ile, sonra 101, 102, 103, 104 ile bitmeliymiş gibi görünür, ama child'ların sonlanma sırası 3630, 3631, 3633, 3634, 3632'dir. Child'lar çağrıldıkları sırayla çalışmak ya da sonlanmak zorunda değildir. Program tekrar tekrar çalıştırıldığında büyük olasılıkla her seferinde farklı bir sıra oluşur. (Bu not için Linux'ta denendiğinde de çıkış kodları 100-104 olarak doğru okundu ve sıra yine karışık çıktı.)

`wait` belli bir child'ı beklemez. Örneğin beş proses yaratıp beş kez `wait` çağırdınız; birinci proses çalışmaya devam ederken üçüncüsü sonlandıysa önce üçüncünün cevabını alırsınız. "Şunu bekliyorum" demezsiniz; hangi child sonlanırsa onun cevabını alırsınız. Belirli bir ilişkisel mantık kurmak isterseniz kodda buna göre bir algoritma kurmanız gerekir.

İkinci hoca son olarak şunu vurguladı: `wait`'e aktarılan `child_status` bir adres olarak aktarılır. Child'ın `exit`'e verdiği sonlanma değeri, işaretçi olarak aktarılan bu değişkenin içine yazılır. Bu yüzden `child_status` `int` tipindedir.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:40:51)

Kesilen (interrupt edilen) proseslerin bilgisi hangi veri yapısında ve donanımda nerede tutulur? Geçişi hızlandırmak için önbellekte mi tutulur?

> **Cevap (derste verildi):** Bilgi PCB'de tutulur ve PCB bellektedir. Kaydedilecek ve yüklenecek veri önceden bilinmediği için önbellek geçişi hızlandırmaz; PCB'nin önbellekte olması bir kural değildir. Geçiş ancak işlemcide birden fazla register seti varsa, aktif register seti işaretçisi değiştirilerek hızlanır.

**Soru 2** (derste sözlü, 01:36:16)

Fork işlemi sonucu bir hata oluşursa iki proses de bundan etkilenir mi?

> **Cevap (derste verildi):** Hayır. Hata olursa child oluşturulamamıştır; fork negatif döner ve ortada yalnız parent vardır. Etkilenen yalnız parent'tır.

**Soru 3** (ekrandan, 01:35:00)

`fork1.c` programında (yukarıda, bölüm 10.1) "Message before fork" ve "Message after fork" kaçar kez yazılır? Neden?

> **Cevap (derste verildi):** "Message before fork" bir kez, "Message after fork" iki kez yazılır. Fork'tan sonra parent ve child'ın ikisi de sondaki `printf`'i çalıştırır.

**Soru 4** (ekrandan, 01:40:00)

`fork2.c` programının çıktısında "process id : 2682 - result : 2683" ve "process id : 2683 - result : 0" satırları var. Hangi satırı hangi proses yazmıştır?

> **Cevap (derste verildi):** İlk satırı parent (pid 2682) yazmıştır; fork parent'a child'ın pid'i olan 2683'ü döndürmüştür. İkinci satırı child (pid 2683) yazmıştır; fork child'a 0 döndürür.

**Soru 5** (ekrandan, 02:05:00)

`wait1.c` programında beş child 100-104 çıkış kodlarıyla bitiyor. Çıktıdaki sonlanma sırası neden 100, 101, 103, 104, 102 olabilir?

> **Cevap (derste verildi):** Child'lar oluşturuldukları sırayla çalışmak ve sonlanmak zorunda değildir; `wait` belirli bir child'ı değil, sonlanan herhangi bir child'ı bekler. Program her çalıştırıldığında sıra büyük olasılıkla farklı olur.

## Dersin Toparlaması

Bu derste prosesin, programın çalışan hâli olarak tanımıyla başlanıp onu oluşturan parçalar (text, program counter ve register'lar, stack, data, heap) ve bellekteki yerleşimi görüldü. Prosesin new, ready, running, waiting ve terminated durumları ile aralarındaki geçişler, her prosesin kaydını tutan PCB ve iki proses arasındaki geçiş olan context switch'in bir ek yük olduğu anlatıldı. Zamanlama tarafında job, ready ve cihaz kuyrukları; short-term, long-term ve medium-term zamanlayıcılar; I/O-bound ve CPU-bound proseslerin dengeli seçilmesinin önemi işlendi.

İkinci yarıda prosesler üzerindeki işlemlere geçildi: `fork` ile kopya proses oluşturma ve dönüş değerinin anlamı, `exec` ailesiyle prosese yeni program yükleme, `exit` ve çıkış kodları, `atexit` ile sonlanmada temizlik, parent'ın `wait` ile child'ı beklemesi ve beklenmediğinde ortaya çıkan zombi ve yetim prosesler slayttaki C örnekleri üzerinden gösterildi. Bir sonraki derste prosesler arası haberleşme (inter-process communication) konusuna geçilecek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
