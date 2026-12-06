# Ders 12 Genişletilmiş Notu: TÜBİTAK 1001 Proje Önerisi Sunumları ve Ar-Ge Niteliği Üzerine Geri Bildirim

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin biçimi
- 2. Birinci proje: Mobil RF veri madenciliği
- 3. Geri bildirim: Projenin 1001'lik tarafı
- 4. İkinci proje: Linux çekirdeğinde host tabanlı saldırı tespiti
- 5. Geri bildirim: Soruya net cevap ve iş paketlerinde "nasıl"
- 6. Üçüncü proje: İstanbul Havalimanı'nda karbon ayak izi
- 7. Geri bildirim: Ar-Ge niteliği, yöntem ve araç farkı, bütçe tutarlılığı
- 8. Dördüncü proje: Uzaktan algılamayla av sahası tahmini
- 9. Sunum teknikleri üzerine genel uyarılar
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin biçimi

Bu kayıt bir Zoom oturumudur. Dönem boyunca gruplar hâlinde hazırlanan TÜBİTAK 1001 tipi araştırma projesi önerileri sunulur. Her grup ekranını paylaşıp projesini anlatır; ardından diğer öğrenciler ve hoca soru sorar, hoca projeyi ve sunumu değerlendirir. Bu kayıtta dört proje sunulur. Hoca bu hafta her gruba ayrıntılı ve doğrudan geri bildirim vereceğini, çünkü genel yapılan uyarıların kimse tarafından üstüne alınmadığını söyler. Eleştirilerin tek bir gruba özel olmadığını, önceki haftalarda sunan gruplarda da aynı hataların görüldüğünü özellikle belirtir.

## 2. Birinci proje: Mobil RF veri madenciliği

### 2.1 Amaç

Grubun kapak slaytında proje adı "Mobil RF Veri Madenciliği" olarak verilir (ekrandan, 00:05:00). "Amaç ve Hedefler" slaytına göre (ekrandan, 00:10:00) mobil telekom operatörleri sundukları servisleri sürekli geliştirmeye çalışır ve bunun için RF verilerine ihtiyaç duyar. Bu veriler ağ performansını ölçmek, sorunları tespit etmek ve ağ optimizasyonu yapmak için kullanılır. Projenin temel amacı, bu verileri doğrudan kullanıcılardan toplamak ve operatörlerin kullanımına sunmaktır. Operatör bu verilerle baz istasyonlarının nerede gerektiğini, hangi bölgelerdeki istasyonların yetersiz kaldığını görüp yatırım kararı verebilir. Kullanıcıyı uygulamayı indirmeye teşvik etmek için karşılığında ücretsiz internet verilmesi planlanır.

### 2.2 RF optimizasyonu

Pazarda ciddi bir rekabet olduğu için kullanıcı deneyimindeki iyileşme abone sayısına doğrudan yansır; altyapı yatırımları operatörlerin en büyük gider kalemlerindendir. Operatörlerin hizmet kalitesini artırmak için kullandığı tekniklerin en önemlisi radyo frekansı (RF) optimizasyonudur. Grubun saydığı amaçlar şunlardır:

- Kapsama alanını genişletmek: baz istasyonlarının daha geniş alanda etkili olması.
- Kapasiteyi artırmak: örneğin bir maç sırasında statta telefonların zor çekmesi, bu optimizasyonun yetersiz yapıldığını gösterir.
- İletişim kalitesini artırmak.
- Enerji tasarrufu ve kaynak yönetimi: istasyonun sunduğu bant genişliğinin en iyi biçimde kullanılması.

Mobil RF verileri, mobil cihazların kullanımı sırasında üretilen ve ağ tarafından toplanan verilerdir.

### 2.3 Temel mobil RF parametreleri

Slayttaki liste şöyledir (ekrandan, 00:15:00):

| Kısaltma | Açılım | Slayttaki açıklama |
|---|---|---|
| RSCP | Received Signal Code Power | 3G kapsamasını ölçen parametre |
| RSRP | Reference Signal Received Power | LTE kapsamasını ölçen parametre |
| SINR | Signal-to-Interference-plus-Noise Ratio | LTE'de sinyal kalitesini gösterir |
| EC/IO | Downlink carrier-to-interference ratio | 2G, 3G ve LTE'de ortak, sinyal kalitesiyle ilgili |
| RSSI | Received Signal Strength Indication | 2G, 3G ve LTE'de ortak, sinyal gücüyle ilgili |
| RSRQ | Reference Signal Received Quality | LTE'de sinyal kalitesini ölçer |

Sunumda SINR'ın sinyal ile girişim artı gürültü arasındaki oranı, EC/IO'nun ise taşıyıcı sinyal ile girişim arasındaki oranı gösterdiği söylenir.

> **Ders sonrası not:** Slaytta Ec/Io "downlink carrier-to-interference ratio" diye tanımlanmış ve 2G, 3G, LTE için ortak gösterilmiştir. Büyük olasılıkla doğrusu şudur: Ec/Io, çip başına enerjinin toplam girişim ve gürültü yoğunluğuna oranıdır ve esas olarak 3G (WCDMA) ağlarında kullanılır.

### 2.4 RF verisi toplama yöntemleri

Grup dört yöntem sayar:

- **SIM kart üzerinden:** Kullanıcı cihazındaki SIM kart, bağlı olduğu cihazın RF verilerini operatöre gönderir.
- **İkinci yöntem:** <!-- BELİRSİZ: altyazıda bu yöntemin anlatımı kesik; yalnız "... defterlerini kullanıyor" kısmı duyuluyor, büyük olasılıkla cihaz kayıtlarına/loglarına dayalı bir yöntem -->
- **Mobil uygulamalar üzerinden:** Bazı uygulamalar cihazın RF verilerini toplayıp operatöre gönderir; bu hem ağ performansını test etmek hem de hizmet kalitesini ölçmek için kullanılır. Projenin seçtiği yöntem budur.
- **Ağ üzerinden:** Operatör ağ cihazlarından veri toplar; belirli noktalardaki performans ve trafik yükü analiz edilir.

### 2.5 Kıyaslama (benchmarking): drive test ve walk test

Operatörler kendi ağlarını rakiplerle karşılaştırmak ister ve bunun için kıyaslama yapar. İki yöntem anlatılır:

- **Drive test:** Bir araç belli bir rotayı izler ve yol üzerindeki verileri toplar. Geniş alanda yapılır, bu yüzden geniş bölge optimizasyonuna uygundur. Ancak yalnız rota üzerindeki noktaları ölçer, rota dışındaki alanlar ölçülemez; araç, ekipman, çalışan ve yakıt gerektirdiği için pahalıdır ve sık yapılamaz. Operatörler bu işi genellikle üçüncü taraf firmalara verir.
- **Walk test:** Yürüyerek ya da ofis gibi sınırlı bir alanda dolaşarak yapılır. Sınırlı bölgeden veri topladığı için ağın tamamını değerlendirmeye ve geniş bölge planlamasına uygun değildir.

Drive test türleri slaytta bir şemayla gösterilir (ekrandan, 00:20:00). Slayttaki tanıma göre drive test, saha ekiplerince yapılan mobil ağ performans testleridir; sinyal gücü, kapsama alanı, veri hızı, çağrı bağlantı süresi, ses ve veri kalitesi ölçülür, testler özel araçlarla ya da mobil test cihazlarıyla yapılır.

- **SSV/SCFT drive test:** Single Site Verification; tek bir baz istasyonu üzerinden test.
- **Dynamic drive test:** Otoyolda araçla birden fazla istasyonun test edilmesi; istasyonlar arası geçişlere özellikle dikkat edilir.
- **MSV/Cluster drive test:** Multiple Site Verification; bir bölgedeki istasyonlar bir küme olarak düşünülür, araç bu istasyonların yakınından geçer, kullanıcı istasyonlar arasında geçiş yaparken veri toplanır.

Drive testin yaşam döngüsü şöyle anlatılır:

```text
Araçtaki özel telefonlarla ölçüm  ->  loglar
Loglar yazılımla açılır ve anlamlı hale getirilir  ->  analiz
Analizden parametreler (RSCP, RSRP, SINR vb.) elde edilir
Problemli baz istasyonları belirlenir  ->  kök neden (root cause) bulunur
Aksiyon belirlenir ve düzeltme yapılır  ->  yeniden drive test
```

Bu döngü sürekli bir optimizasyon sağlar. Sunulan örnek haritada her nokta bir RSRP ölçümüdür; yeşil noktalar iyi, kırmızı noktalar zayıf kapsamayı gösterir. Haritada ölçümlerin yalnız yollar üzerinde ve küçük bir bölgede olduğu görülür, çünkü kaynak (araç sayısı) sınırlıdır. Ayrıca yaya hâlindeki ya da evdeki kullanıcıların deneyimi bu verilerde yoktur.

### 2.6 Önerilen çözüm ve proje mimarisi

Operatörler kendi verilerine ulaşabilir ama rakip operatörlerin verisini elde edemez, çünkü operatörler bunu paylaşmaz. Drive testin bir yapılma sebebi de kıyaslamadır. Grup, kullanıcıların uygulama üzerinden topladığı verilerle bir operatöre bütün operatörlerin verisini sunan bir hizmet önerir. Mimari slaytta şöyle gösterilir (ekrandan, 00:25:00):

```text
Baz istasyonları (GSM 1900, WCDMA 900/2100, LTE 2600, LTE-A 3500)
   |  collect RF data
   v
Kullanıcı telefonları (mobil uygulama)
   |  send RF data to app server via REST API
   v
REST API  --send data to message queue-->  Message Queue
                                             |  raw data
                                             v
                                       Stream Processing
                                             |  store processed data
                                             v
                                       Veritabanı (zaman serisi)
                                             |  get data for management web app
                                             v
REST API  --visualize data in web app-->  Operatörün web yönetim arayüzü
```

Mesaj kuyruğu, işleme sırasında gecikme olursa verilerin kaybolmaması için konur; yüksek veri hızları için Apache Kafka düşünülmüş, RabbitMQ gibi alternatiflerin de incelenmesi gerektiği söylenmiştir. Akış işleme ham veriden performans metriklerini üretir, sonuçlar zaman serisi veritabanında saklanır.

### 2.7 Kullanıcı tarafı

Veriler Speedtest benzeri bir uygulamayla toplanır: upload/download ölçümü yanında RSRP, RSRQ gibi parametreler, ölçümün koordinatı ve zamanı da operatöre aktarılır. Network Cell Info benzeri bir uygulama ise komşu istasyonların sinyal seviyelerini ve bölgedeki 2G, 3G, 4G bağlantı durumunu gösterir. Kullanıcı kazanımı slaytı şöyledir (ekrandan, 00:30:00):

- Kullanıcı, müşterisi olduğu operatörün hangi bölgelerde kapsama sorunu yaşadığını ve hangi bölgede hangi teknolojinin (GSM, UMTS, LTE) servis verdiğini haritada görebilecek.
- Uygulamanın veri elde etmek için yaptığı periyodik testlere izin veren kullanıcıya ücretli mobil servisler hediye edilecek (örnek: haftada bir test karşılığı 1 GB internet).
- Bu servisler başta proje bütçesinden, sonra operatörlerin verilerden kazanımıyla orantılı olarak operatörlerce karşılanacak.

Sonuç slaytına göre (ekrandan, 00:35:00) proje, operatörlerin rakip operatörlerin RF verilerini elde etmesi ve baz istasyonu konumlarını kısmen tahmin edebilmesi için bir veritabanı oluşturacak, ağ yönetimini ve işletme maliyetini iyileştirecektir.

## 3. Geri bildirim: Projenin 1001'lik tarafı

Sunumdan sonra hoca tek bir soru sorar: "Bu projenin 1001'lik tarafı neresi?" Hoca, dönem boyunca 1001'in ve diğer destek programlarının ne olduğunun konuşulduğunu, öğrencilerden 1001 projesi hazırlamalarının istendiğini hatırlatır.

> **Hocanın vurgusu:** Her destek programının kapsamı, sizden istenenler ve değerlendirme metodolojisi bellidir. Proje buna uygun önerilmeli ve hazırlanmalıdır. Anlatılan haliyle bu proje bir 1001 araştırma projesi olamaz; ticari bir faaliyet olarak yapılabilir.

Hoca karşılaştırma için şunu söyler: proje 1512 programına (girişimcilik desteği) bir iş fikri olarak sunulsaydı makul bulunabilirdi; ama o zaman da şu sorular sorulurdu: Rakibiniz var mı, kim, ne üzerinden ne yapıyor? Ne ödeyeceksiniz, başkası ne ödüyor? Geliriniz ve gideriniz ne olacak, başa baş noktanız nerede?

Bir öğrenci projenin hem araştırma hem sanayiye yönelik olduğunu, kıyaslama, drive test ve veri toplama yöntemlerinin anlatıldığını söyler. Hoca bunların araştırma tarafı sayılmayacağını belirtir ve 1001 proje dokümanındaki alanları sorar. Öğrenci "amaç, hedef, özgün değer" diye sayar; hoca "state of the art" (literatürdeki son durum) kavramının ne ifade ettiğini sorar ve cevap gelmez. Mesaj şudur: 1001 başvurusunun omurgası, alandaki son durumun ortaya konması ve projenin buna göre ne yeni bilgi üreteceğidir.

> **Ek bilgi (derste anlatılmadı):** TÜBİTAK 1001 "Bilimsel ve Teknolojik Araştırma Projelerini Destekleme Programı", 1512 ise "Teknogirişim Sermayesi Destek Programı" (BiGG) olarak bilinir. Büyük olasılıkla 1001 değerlendirmesinde özgün değer, yöntem, proje yönetimi ve yaygın etki başlıkları puanlanır.

## 4. İkinci proje: Linux çekirdeğinde host tabanlı saldırı tespiti

### 4.1 Proje ve motivasyon

Bu projeyi tek bir öğrenci sunar. Kapak slaytındaki başlık "A Host Based IDS Implemented in the Linux Kernel Using ADFA-LD System Call Dataset" şeklindedir (ekrandan, 00:40:00). Basitçe, Linux çekirdeğinde çalışan bir anomali tespit (antivirüs benzeri) sistemi önerilir. Amaç slaytında üç başlık vardır (ekrandan, 00:45:00): Intrusion Detection Systems, 0-Day Ataklar, Anomaly Detection.

Ağlar birbirine bağlandıkça kaynak paylaşımı artmış, bu kaynakların korunması için sınır konması gerekmiştir. Güvenlik duvarları (firewall) bir ağ için ilk güvenlik katmanıdır, ama gelişmiş saldırıları engellemek tanım gereği onların görevi değildir. Bunun için saldırı tespit ve önleme sistemleri (intrusion detection/prevention systems) vardır.

### 4.2 IDS sınıflandırması

Konumlandırıldığı yere göre:

- **Ağ tabanlı (network-based):** Ağdan geçen paketleri ve ağ akışlarını izleyip karar verir.
- **Host tabanlı (host-based):** Bir host üzerinde log analizi yapar ya da (bu projedeki gibi) sistem çağrılarını izler.

Veri işleme tekniğine göre:

- **İmza tabanlı (signature-based):** Önceden bilgi ister: basit bir dizgi eşleştirme, bir uzman sistem ya da kural tabanı olabilir. Neyin saldırı olduğunu sistemi kuran önceden vermelidir.
- **Anomali tabanlı (anomaly-based):** Normal kabul edilen bir kullanım ya da davranış tanımlanır; bunun dışına çıkan durum anomali olarak işaretlenir.

Sıfırıncı gün (zero-day) zararlı yazılımı ilk ortaya çıktığında hakkında bilgi ve imza yoktur; imza tabanlı sistem onu tanıyamaz. Bu tür saldırıları ancak anomali tabanlı modeller yakalayabilir. Proje bu yüzden anomali tespitini seçmiştir.

### 4.3 Veri seti

Siber güvenlik için KDD, DARPA gibi veri setleri vardır. Öğrenci, sistem çağrılarının zamanla değişmiş olabileceğini düşünerek daha güncel olan ADFA-LD'yi seçtiğini söyler. Veri seti trace'lerden (izlerden) oluşur; her trace bir sistem çağrısı dizisidir. Öğrencinin aktardığına göre eğitim verisinde 833 trace, doğrulama verisinde yaklaşık 4370 trace vardır; doğrulama verisinin toplamı 2 milyon civarında sistem çağrısıdır. Öğrenci tek tek sistem çağrılarına değil trace'lere baktığını, çünkü bir programın başından sonuna yaptığı çağrı dizisinin bir davranışı yansıttığını söyler.

<!-- BELİRSİZ: veri seti istatistik tablosunu gösteren slaytın karesi yok; sayılar altyazıdan alındı ("338077" diye duyulan eğitim çağrı sayısı doğrulanamadı) -->

> **Ders sonrası not:** Öğrenci veri setinin 2014'te yayımlandığını söyledi ve emin olmadığını belirtti; ADFA-LD büyük olasılıkla 2013'te yayımlanmıştır. Literatürde büyük olasılıkla eğitim kümesi 833 trace / 308.077 çağrı, doğrulama kümesi 4372 trace / yaklaşık 2,12 milyon çağrı olarak verilir; altyazıda duyulan eğitim çağrı sayısı bundan farklıdır.

### 4.4 İş paketleri

- **İP 1:** Veri setiyle bir LSTM modeli kurmak. Öğrenci bu veri seti üzerinde SVM, KNN, lojistik regresyon, gizli Markov modelleri ve LSTM dahil neredeyse her modelin denendiğini, test başarılarının yüksek olduğunu ama sahada denenmediklerini söyler. Projenin asıl özgün tarafı olarak modelleri çekirdekte çalıştırıp sahada denemeyi, model değiştirilerek başka modellerin de sahada denenebilmesini gösterir.
- **İP 2:** Bir Linux uygulamasının yaptığı sistem çağrılarını kullanıcı alanında (user space) izlemek. Bunun için strace kullanılır (ekrandan, 00:55:00). Veri setinde her sistem çağrısının bir tamsayı karşılığı olduğundan, strace çıktısı tamsayı dizisine çevrilip modele verilir. Slayttaki strace örneği şudur:

```text
$ strace ls
execve("/bin/ls", ["ls"], [/* 21 vars */]) = 0
brk(0)                                  = 0x8c31000
access("/etc/ld.so.nohwcap", F_OK)      = -1 ENOENT (No such file or dir...
mmap2(NULL, 8192, PROT_READ, MAP_PRIVATE|MAP_ANONYMOUS, -1, 0) = 0xb78c7...
access("/etc/ld.so.preload", R_OK)      = -1 ENOENT (No such file or dir...
open("/etc/ld.so.cache", O_RDONLY)      = 3
fstat64(3, {st_mode=S_IFREG|0644, st_size=65354, ...}) = 0
...
```

- **İP 3:** Aynı işin çekirdek alanında (kernel space) nasıl yapılacağını bulmak. Çekirdekte yapılan bütün 64 bit sistem çağrılarını `do_syscall_64` rutini işler. Bu rutine hata ayıklama amaçlı kernel probe (kprobe) ile müdahale edilip her çağrının süreç bilgisi ve sistem çağrısı kimliği alınır ve çekirdek alanında bir veri yapısına konur.
- **İP 4:** Kullanıcı alanında elde edilen çağrı dizisini modele verip cevap almak. Böylece bir programın anomali olup olmadığı kullanıcı alanında bulunabilir.
- **İP 5:** İP 4'teki uygulamanın çekirdek alanında çalışacak bir modül olarak geliştirilmesi (ekrandan, 00:50:00); İP 3 ve İP 4'ün birleştirilmesi.

### 4.5 Riskler

- Modelin başarısının %80'in altında çıkması. Öğrenci, çalışmalarda gördüğü en düşük başarının %80 civarında olduğunu, bu yüzden bu eşiği seçtiğini söyler. Çok sayıda modelin test başarısı yüksek olduğu için bu riski düşük görür; gerçekleşirse test başarısı daha yüksek bir model seçilir.
- Sahada başarının düşük çıkması. Anomali tespitinin genel sorunu yanlış pozitif ve yanlış negatiflerin yüksek olmasıdır; bunun destek alınarak ya da durum incelenerek iyileştirilmesi gerekebilir.

### 4.6 Soru: "Trace" nedir?

Bir öğrenci "trace" ile tam olarak ne kastedildiğini sorar. Sunucu önce sistem çağrısını uzun uzun anlatır: sistem çağrısı kullanıcı alanından çekirdek alanına geçişi sağlayan mekanizmadır; çekirdek ring 0'da, kullanıcı programları ring 3'te çalışır. Kaynakları çekirdek yönetir: G/Ç yapar, yeni süreç oluşturup süreç tablosuna koyar. Kullanıcı programı bir şey istediğinde çekirdeğe gider. Eski x86 programlamada `int 21h` kesmesi (örneğin ekrana yazdırma), Linux'ta `int 80h` bu geçiş için kullanılır. `printf` çağrıldığında libc gerekli yazmaçları ayarlayıp `write` sistem çağrısını yapar, kontrol çekirdeğe geçer, iş bitince geri döner. `ls` komutu fork sonrası `execve` ile yüklenir; `brk` yığından (heap) bellek alır ve `malloc` arka planda `brk`'yı kullanır.

Hoca burada araya girer ve soruyu yeniden sorar. Cevap: trace, bir programın gerçekleştirdiği sistem çağrılarının art arda dizisidir.

> **Ders sonrası not:** Sunumda `int 21h` için "ekrana yazdıran şey" dendi. Büyük olasılıkla daha doğru ifade şudur: `int 21h` DOS sistem servislerinin kesmesidir; ekrana yazdırma bu servislerden yalnız biridir (AH=09h gibi bir işlev numarasıyla seçilir).

## 5. Geri bildirim: Soruya net cevap ve iş paketlerinde "nasıl"

> **Hocanın vurgusu:** Bir soruya verilen cevap net, temiz ve anlaşılır olmalıdır. Cevabı çeşitlendirmek, fazladan açıklama yapmak güzeldir, ama cevap hedefe gitmelidir; hedefin etrafında zikzak çizilmez. "Bu şunu yapar, o bunu yapar" diye dolaşıp asıl net cümleyi kurmamak doğru değildir.

Hoca projeye dair şu eksikleri sayar:

- Sunumun bir tarzı olsa da sonradan eklemelerle derme çatma bir görünüm almıştır; sunum şablon/düzenleme görünümünden yapılmıştır (oynatma moduna bile geçilmemiştir), konan ekran görüntüleri düzgün okunmamaktadır.
- İş paketlerinde ne yapılacağı söylenmiş, nasıl yapılacağı söylenmemiştir: "kullanıcı alanında izlediğimi çekirdek alanında yapabilir hale getireceğim" denmiş, ama ne kullanılarak yapılacağı net değildir.
- Anomalinin nasıl tespit edileceğine dair literatür özeti yoktur: şu ana kadar ne yapılmış, en çok hangi yöntem başarılı olmuş, bu proje nasıl bir fark yaratacak. 1001 projesinin araştırma kısmı temelde budur; bütün ayrıntı slayta konmasa da en azından anahtar kelimelerin orada olması beklenir.

Öğrenci literatür taramasını raporda yaptığını ama sunumda gösteremediğini söyler. Hoca raporda yöntemlerle ilgili bilgiler olduğunu hatırladığını, literatürün ne kadar güncel olduğunu ise henüz kontrol etmediğini belirtir.

## 6. Üçüncü proje: İstanbul Havalimanı'nda karbon ayak izi

### 6.1 Motivasyon ve özgün değer

Kapak slaytında başlık "İstanbul Havalimanı Uçaklardan Kaynaklanan Karbon Ayak İzinin Belirlenmesi", alt başlık "TÜBİTAK 1001 Bilimsel ve Teknolojik Araştırma Projelerini Destekleme Programı Proje Başvurusu" şeklindedir (ekrandan, 01:20:00). Grubun motivasyonu sürdürülebilirlik çalışmalarına ve iklim değişikliği araştırmalarına katkıdır. Küresel iklim değişikliğinde en büyük pay karbondioksit salımına aittir; havayolu taşımacılığı uçuşlarda yanan yakıt nedeniyle diğer ulaşım türlerinden daha fazla CO2 salar.

"Proje Amacı" slaytındaki grafikler bunu gösterir (ekrandan, 01:00:00). Sol grafikte (yolcu-km başına gram CO2 eşdeğeri) kısa mesafeli uçuş 255 g, orta boy benzinli araç 192 g, dizel araç 171 g, orta mesafeli uçuş 156 g, uzun mesafeli uçuş 150 g, otobüs 105 g, motosiklet 103 g, iki yolculu benzinli araç 96 g, elektrikli araç 53 g, ulusal demiryolu 41 g, feribot 19 g, Eurostar 6 g'dır. Sağdaki grafikte iç hat uçuşu 133 g CO2 ve yüksek irtifa etkileriyle +121 g, uzun mesafe uçuş 102 g ve +93 g, tek yolculu araç 171 g, otobüs 104 g, dört yolculu araç 43 g, iç hat demiryolu 41 g, şehirlerarası otobüs 27 g, Eurostar 6 g olarak verilir. Üstteki grafik 2050'ye kadar havacılık emisyonlarının tedbirsiz gidişatı ile karbon-nötr büyüme ve 2050'de %50 azalma hedefini karşılaştırır.

Grup, Uluslararası Sivil Havacılık Örgütü'nün ek önlem alınmazsa havayolu kaynaklı emisyonların 2050'ye kadar %300'ün üzerinde artabileceğini tahmin ettiğini aktarır. İstanbul Havalimanı'nın seçilme nedeni olarak dünyanın en yoğun havalimanları arasında olmasını ve 2018'de açılan bu havalimanı için literatürde CO2 emisyonu ölçümüne dair bir çalışma bulunmamasını gösterir; bunu özgün değer olarak sunar.

### 6.2 İş paketleri

Grup altı iş paketi belirler:

| İP | Ad | Süre |
|---|---|---|
| 1 | Veri toplama | 12 ay |
| 2 | Karbon ayak izi hesaplama | 3 ay |
| 3 | Karşılaştırmalı analiz | 3 ay |
| 4 | İstatistiksel analiz | 3 ay |
| 5 | Strateji ve politika önerileri geliştirme | 4 ay |
| 6 | Sonuçların paylaşımı ve raporlama | 4 ay |

- **İP 1:** Kalkan ve inen uçakların yakıt tüketimi, hava durumu, uçuş verileri gibi emisyon faktörünün hesaplanmasına yardım edecek verilerle projeye özgü bir veri seti oluşturulur. Başarı ölçütü: elenecek kirli verinin %5'in altında olması.
- **İP 2:** Literatürdeki en iyi (state of the art) modeller kullanılarak karbon ayak izi hesaplanır; veri ön işleme, temizleme ve gürültüden arındırma yapılır.
- **İP 3:** Uçuş rotaları, hava durumu ve uçak modellerine göre karbon ayak izi karşılaştırılır, aralarındaki örüntüler ve korelasyonlar aranır.
- **İP 4:** Başka havalimanlarındaki analizler ve diğer ulaşım türlerinin emisyonları göz önüne alınarak istatistiksel analiz yapılır.
- **İP 5:** Analiz sonuçları ve mevcut politikalar incelenerek uygulanabilir bir yol haritası önerilir. Önerilerin uygulanabilirliği saha testi ve simülasyonla sınanır. Grup bunu literatürden farkı olarak görür: emisyon ölçümleri yapılıyor ama öneriler pek sunulmuyor ve uygulanabilirlikleri test edilmiyor. Slayttaki tablo (ekrandan, 01:05:00):
  - İP hedefi: İstanbul Havalimanı'nın uçak karbon ayak izi verilerinin analizi temelinde sürdürülebilir uçuş operasyonları için strateji ve politika önerileri geliştirmek.
  - Görevler: istatistiksel analiz sonuçlarıyla öneri geliştirme; önerilerin paydaşlarla paylaşılıp görüş alınması; önerilerin nihai raporda sunulması; mevcut politika ve standartların incelenmesi.
  - Başarı ölçütü: istatistiksel analize dayalı, uygulanabilir ve sürdürülebilir öneriler geliştirilmesi; önerilerden en az 2'sinin saha testinin yapılması.
  - Ara çıktılar: önerilerin, paydaş görüşmelerinin ve geri bildirimlerin belgelendirilmesi; nihai raporda öneriler; politika standartlarının inceleme raporu.
- **İP 6:** Sonuçlar ilgili otoritelere ve kurumlara sunulur, bilimsel yayınlar yapılır.

### 6.3 Araştırma olanakları ve araçlar

- Uçak marka ve modeline göre emisyon verisi: Hükümetlerarası İklim Değişikliği Paneli'nin emisyon faktörleri veritabanı.
- Hava kalitesi ölçümleri: Bakanlığın sürekli izleme merkezi veritabanı.
- Uçak tipine göre yakıt tüketimi ve uçuş mesafeleri: Uluslararası Sivil Havacılık Örgütü'nün tabloları ve veritabanı.
- Kalkış verileri: Devlet Hava Meydanları İşletmesi istatistikleri.
- İstatistiksel analiz için SPSS, R ya da Python.

### 6.4 Risk yönetimi, çıktılar ve yaygınlaştırma

Riskler için B planları şöyledir: veri toplamada aksaklık olursa alternatif kaynaklar; hesaplama ya da istatistiksel analizde hata olursa uzman görüşüyle düzeltme ya da farklı yöntem; karşılaştırmalı analizde eksik olursa veri kaynağının ya da yöntemin güncellenmesi; önerilerin uygulanabilirlik testinde sorun çıkarsa paydaşların görüşüyle önerilerin düzeltilmesi; raporlamada gecikme olmaması için zaman yönetiminin titizlikle izlenmesi.

Beklenen çıktılar (projenin son 6 ayında): uluslararası hakemli dergilerde makale, ulusal ve uluslararası konferans bildirileri; karbon emisyonu veritabanı/envanteri ve sürdürülebilir havalimanı yönetimi için politika önerileri; araştırmacı yetiştirme için yüksek lisans tezi. Yaygınlaştırma için proje boyunca bir web sitesi, ilk 6 ayda paydaşlarla toplantı, ileri bir dönemde iki günlük çalıştay, medya yayınları ve son dönemde bir fuar düzenlenmesi planlanır.

### 6.5 Öngörülen etkiler

Etkiler tablosu (ekrandan, 01:10:00):

| Etki türü | Öngörülen etki | Ne zaman |
|---|---|---|
| Toplumsal/kültürel | Sürdürülebilir çevre ve enerjiye katkı: karbon ayak izini azaltacak strateji ve politika önerileri | Proje sonrası 18-24 ay |
| Ekonomik | Havacılıkta çevre dostu uygulamalara öncülük, yeni istihdam alanları, havayolu şirketlerinin uluslararası rekabetçiliği | Proje sonrası 18-24 ay |
| Ulusal güvenlik | Enerji verimliliği yoluyla ekonomik güvenlik; iklim ve doğanın korunmasıyla enerji güvenliği | Proje sonrası |

### 6.6 Bütçe

Makine-teçhizat olarak her biri 16.000 TL'lik iki bilgisayar ve 9.250 TL'lik bir projeksiyon cihazı öngörülür. Bursiyer ve tanıtım giderleri slaytı (ekrandan, 01:30:00):

| Kalem | Hesap | Tutar (TL) |
|---|---|---|
| Bursiyer (4 yüksek lisans öğrencisi) | $4 \times 12 \text{ ay} \times 7000$ | 336.000 |
| Yurt içi seyahat (konferans, sunum, fuar ulaşımı) | | 8.000 |
| Kırtasiye/sarf (poster ve bildiri sunumları) | | 500 |
| Temsil ve tanıtma toplamı | $8000 + 500$ | 8.500 |
| Makine-teçhizat | $2 \times 16.000 + 9.250$ | 41.250 |
| Genel toplam | $336.000 + 8.500 + 41.250$ | 385.750 |

Toplamlar python ile doğrulandı ve slaytta söylenen değerlerle aynıdır.

**Soru:** Bu çalışmanın bir zorunluluğu var mı; örneğin Avrupa Birliği ya da Türkiye bir yükümlülük koymuş mu? **Cevap (sunan öğrenci):** Havalimanlarının bazı çevre sertifikalarını alırken bu tür ölçümler gerekir; onun dışında doğrudan bir zorunluluk bilinmiyor, ama bu ölçümler havalimanlarında standart olarak yapılır.

## 7. Geri bildirim: Ar-Ge niteliği, yöntem ve araç farkı, bütçe tutarlılığı

### 7.1 Dolaylı yükümlülük

Hoca soruya şunu ekler: dolaylı bir yükümlülük vardır. Türkiye iklim anlaşmasının ve Avrupa Yeşil Mutabakatı'nın (Green Deal) tarafıdır ve bu anlaşmalardaki maddelere bağlıdır. Hoca hangisinde olduğundan emin olmadığını belirterek, bir maddenin ticari faaliyet gösteren firmalardan karbon ayak izlerini belirlemelerini ve (yanlış hatırlayabileceğini söyleyerek, yaklaşık 5 yıllık) azaltma hedefleri koymalarını istediğini aktarır: örneğin 100 birim salım yapan bir firma bunu 50'ye indirmeyi hedefler ve bunun için çalışır. Avrupa Birliği'nin belirlediği sınırın üstünde kalan, bunun bedelini maddi ceza ya da başka yaptırımlarla öder. Bu yüzden ölçüm önemlidir.

> **Ders sonrası not:** Hoca hangi anlaşma olduğundan ve sürelerden emin olmadığını açıkça söyledi. Büyük olasılıkla bu bağlam AB Yeşil Mutabakatı ile ona bağlı Sınırda Karbon Düzenleme Mekanizması'dır (SKDM/CBAM); hedef süreleri metne göre değişir, kesin bilgi için ilgili düzenleme metnine bakılmalıdır.

### 7.2 Ar-Ge tarafı nerede?

> **Hocanın vurgusu:** Projenin bir araştırma tarafı olmalıdır: proje kapsamında yapılan bir araştırma, deneme, Ar-Ge nitelikli bir iş. Var olan sistemleri alıp bir araya getirip bir yere kurmak ve kullanmak 1001 olmaz; o başka bir program, başka bir proje olur.

Hoca, ilk aklına gelen alternatif olarak 1003 projelerini anar: özel sektör, üniversite ve kamuyu bir araya getiren bir yapıda üniversitenin katacağı Ar-Ge niteliği belirlenir. Ardından "tamamen uyduruyorum" diyerek Ar-Ge'ye dönüşebilecek fikirler sayar:

- Algılayıcının (sensörün) tasarımı, yapımı ya da kullanımıyla ilgili bir çalışma.
- Salımın uzaktan algılanmasıyla ilgili bir çalışma.
- Havalimanının dijital ikizinin oluşturulması ve bu ikiz üzerinde uçuş sayısı ya da uçuş yönetimi değiştikçe karbon salımının nasıl değişeceğinin incelenmesi.

Bu haliyle proje "onu oradan aldım, bunu buradan koydum, birleştirdim" görünümünde bir uygulama projesine benzemektedir; sunumda ve raporda Ar-Ge tarafı öne çıkmamaktadır.

Bir öğrenci, araştırma kısmının önerilerin simülasyonla test edilmesi olduğunu, literatürde önerilerin çoğunlukla simüle edilmediğini söyler. Hoca, o zaman bunun vurgulanması gerektiğini belirtir: karbon ayak izinin neden önemli olduğunu dinlemek motivasyonu gösterdiği için güzeldir, ama bunu uzun uzun anlatmak yerine projeyi gerçekten 1001 yapacak kısım anlatılmalıdır. Analiz yapılacaksa hangi yöntemle yapılacağı, mevcutta hangi yöntemlerin kullanıldığı, önerilen yöntemin katkısı ve farkı söylenmelidir.

### 7.3 Ar-Ge'yi anlatan benzetmeler

Hoca, Ar-Ge'nin ne olduğunu iki örnekle anlatır:

- **Araba:** "Araba yapacağım" demek çok Ar-Ge de olabilir, hiç Ar-Ge olmayabilir de. Hazır şasi arabalar vardır; üzerine etiket basarak bile "araba yaptım" denebilir.
- **Bilgisayar:** "Bilgisayar üretip satacağım" demek ilk bakışta Ar-Ge gibi gelebilir, ama başka bir ülkede ürettirip üzerine etiket basmak da olabilir. Ar-Ge unsuru ancak kısıtlar konduğunda ortaya çıkar: sekizinci kattan düştüğünde bile çalışmaya devam eden çok dayanıklı bir bilgisayar ya da ekranı dörde katlanabilen esnek bir bilgisayar gibi. Olmayan, üzerine çalışılması gereken ve çalışma sırasında teknolojinin ya da yapının problemlerinin çözüleceği bir şeyden bahsedildiğinde Ar-Ge işin içine girer. Böyle bir unsur varsa vurgulanmalıdır.

Hoca bir üçüncü benzetme daha yapar: televizyondaki tartışma programlarında "bu öyle olmaz, böyle yapılmalı" denir ama kimse bunun altını doldurmaz, nasıl yapılacağını adım adım anlatmaz. Proje önerisinde ise tam olarak bunun anlatılması gerekir.

### 7.4 Yöntem ile araç farkı

Grup istatistiksel analiz için SPSS, R ya da Python kullanacağını söylemişti. Hoca "R" denince aklına otoregresyon geldiğini, bunun bir yöntem mi araç mı olduğunu sorduğunu anlatır; öğrenci programlama dili olan R'yi kastettiğini söyler.

> **Hocanın vurgusu:** Kullanılacak aracın (SPSS, R, Python) proje değerlendirmesinde neredeyse hiç önemi yoktur. Önemli olan yapılacak analizin tipine göre seçilen yöntemdir. Yeni bir yöntem geliştirmek ayrı bir değerdir; mevcut yöntemler kullanılacaksa hangilerinin değerlendirileceği ve neden uygun görüldüğü anlatılmalıdır.

Aracın ne zaman önemli olduğunu hoca şöyle anlatır: "Çorba içeceğim" deyip "çatalla içeceğim" dediğinizde araç önem kazanır, çünkü çok saçma bir şey denendiği anlaşılır. Hoca, yine uydurma olduğunu belirterek bir yöntem gerekçelendirme kalıbı verir:

```text
Problem şu.
Bu problem başka bir alandaki şu probleme çok benziyor; orada şu yöntem kullanılıyor.
Bu yüzden burada başarılı olabileceğini düşünüyoruz; alternatif olarak şunu da deneyeceğiz.
Denerken şu sorun çıkabilir; başarımımız %70-80'in altında kalabilir.
O durumda şu yöntemi (B planı) kullanmayı deneyeceğiz.
```

Yöntem ve teknikten kasıt "Python'da mı C'de mi kodlayacaksın" değil, problemi çözmek için kullanılacak tekniğin adıdır. Hoca bunu önceki gruplarda da duyamadığını söyler.

### 7.5 Bütçe tutarlılığı

Hoca tanıtım giderinde seyahat ve tanıtım toplantılarının dahil olduğunun anlatıldığını, ama genel bütçe tablosunda seyahat giderinin sıfır/boş görüldüğünü belirtir. Seyahat 8.000 TL olarak temsil ve tanıtma giderleri tablosunda vardır, ama genel tabloda ayrı kalem olarak yazılmamıştır. Tablolarda binlik ayıracı olmadığı için tutarların (örneğin 4 bin mi 41 bin mi) okunmasının zorlaştığını da ekler. Gruptan bir öğrenci seyahat kalemini yurt dışı seyahatleri olarak düşündüklerini söyler; hoca yurt içi seyahatin de seyahat olduğunu belirtir. Ders: bütçe tabloları birbiriyle tutarlı olmalı, anlatılan her kalem ilgili satırda görünmelidir.

## 8. Dördüncü proje: Uzaktan algılamayla av sahası tahmini

### 8.1 Problem ve mevcut durum

Grubun projesi "uzaktan algılama yöntemleriyle av balıklarının anlık bölgesel tahmini"dir. Amaç balıkçılıkta verimli avlanmayı sağlamak, av maliyetlerini ve çevreye verilen zararı azaltmaktır. Bunun için yapay zekâ ve öğrenme yöntemleri kullanan bir karar destek sistemi önerilir.

Yurt dışında uydu ve biyolojik veriler kullanan uygulamalar vardır; tuzluluk, plankton yoğunluğu gibi veriler için ayrı ayrı grafikler oluşturulur, sonra bir uzman bu grafikleri yorumlayıp av sahasına karar verir. Uygun verilerle ve uzman yorumuyla doğruluk yüksektir, ama yöntem pratik değildir ve manuel müdahale gerektirir.

Literatür akışı slaytta şöyle verilir (ekrandan, 01:35:00):

```text
Balık stokları önemli bir yüksek proteinli gıda kaynağıdır; ancak aşırı avlanma,
iklim değişikliği, kirlilik ve habitat bozulması gibi baskı faktörleri altındadır (Klemas, 2013).
   |
   v
Avlanma yerleri balıkçıların alışkanlık, deneyim ve geçmiş bilgisine göre rastgele
belirlenir (Nurdin et al., 2015). Oysa balık dağılımı biyofiziksel koşullara göre tahmin
edilebilir; klorofil-a ve deniz yüzey ısısı pelajik balıkların dağılımını büyük ölçüde
etkiler ve potansiyel balıkçılık alanlarını tahmin etmek için kullanılır (Lanz et al., 2009).
   |
   v
Uzaktan algılama verileriyle deniz yüzeyi sıcaklığı ve klorofil belirlenerek potansiyel
balık alanları bulunabilir (Sundaresan et al., 2014). Uydu görüntüleri yerinde ölçümlerle
birleştirilerek (renk, bulanıklık, tuzluluk, okyanus cepheleri, akıntılar, rüzgâr, dalga)
tahmin modelleri geliştirilebilir (Klemas, 2013).
```

Örnek olarak IRS-P4 OCM uydusunun 11 Ocak 2002 tarihli klorofil haritası gösterilir; renk ölçeği 0,1 ile 4,0 mg/m³ arasındadır ve şekil altyazısına göre görüntü düşük av miktarıyla örtüşmektedir (ekrandan, 01:40:00).

### 8.2 Kullanılacak veriler

Grup çok daha çeşitli verileri birleştirmek ister: uydu verileri, plankton yoğunluğu, deniz yüzey sıcaklığı, tuzluluk, derinlik, termoklin katmanları, meteorolojik değişimler, hatta ayın evrelerine bağlı yoğunluk değişimleri. Karadaki tarım alanları statiktir, denizdeki verimli alanlar ise dinamiktir; bu yüzden çok sayıda noktasal parametrenin birlikte işlenmesi gerekir ve grup bunun yapay zekâyla çözülebileceğini savunur. Toplanan verilerden özellik çıkarımı yapılacak, uygun özellikler modele alınacaktır: örneğin ayın hareketinin balık yoğunluğu için önemli olup olmadığı modelle belirlenecektir.

Okyanus parametreleri için kullanılan uydu sistemlerinden bazıları slayttaki tabloda verilir (ekrandan, 01:45:00):

| Parametre | Uydu görüntüsü | Kullanım amacı |
|---|---|---|
| Deniz yüzey ısısı | MODIS, AMSR-E, TMI | İklim değişikliği ve hava çalışmaları |
| Toplam askıda katı madde | DEIMOS-1, LANDSAT, ASTER | Kıyı alanlarında hidrodinamik modelleme |
| Klorofil içeriği | SeaWiFS, IKONOS, IRS P4 OCM | Plankton varlığı ve potansiyel balık alanları |
| Potansiyel balık alanları | NOAA AVHRR, IRS P4 OCM | Potansiyel balık alanları |
| Dalga yüksekliği ve spektrumları | GEOSAT, ASAR (ENVISAT) | Açık deniz uygulamaları, operasyonel tahmin, rutin navigasyon |

### 8.3 Ekonomik ve çevresel gerekçe

İkinci sunucu sorunu av çabası (avcılık eforu) kavramıyla anlatır: büyük av teknelerinin motor gücü çok yüksektir (sunumda 50-60 metrelik teknelerde 5000 beygir örneği verilir; karşılaştırma için bir otomobil 100-150 beygirdir). Balık bulmak için harcanan yakıt ve zaman arttıkça balıkçının maliyetini karşılamak için daha fazla avlanması gerekir, bu da popülasyonlar üzerinde baskı yaratır. Sonar gibi yüksek frekanslı cihazların balık göç yollarını etkilediği de söylenir. Balıkçılığı gelişmiş bazı ülkelerde otoriteler popülasyonu bir yıl önceden tahmin edip kota verir; tekneler kotayı doldurunca döner. İyi bir tahmin sistemi bu süreyi kısaltıp salımı ve denize verilen zararı azaltabilir.

Sunucu, çöl tozu örneğini verir: Karadeniz'e uygun zamanda inen çöl tozu ve şimşek gibi olaylar hamsi popülasyonunu etkiler; eski balıkçıların gökyüzündeki kırmızı bulutlara ve şimşeğe bakarak yaptığı tahmini, uydu ve meteoroloji verileriyle sistemin yapması hedeflenir. Ayrıca astronominin biyolojiye etkisini inceleyen kronobiyolojiye dayalı (ayın konumu, gelgit) küçük ölçekli amatör balıkçılık uygulamaları olduğu, projenin ise bütün denizleri mekânsal ve zamansal bir veritabanında ele almayı hedeflediği söylenir.

### 8.4 Yöntem

Yöntem slaytı şöyledir (ekrandan, 01:50:00): Proje kapsamında önce MODIS verisi kullanılarak klorofil-a konsantrasyonu ile balık dağılımı ve deniz yüzey ısısı arasındaki ilişkiyi belirlemek için GAM analizi uygulanacaktır. GAM, doğrusal olmayan istatistiksel bir analiz yöntemidir (França et al., 2012). Veriler yer gerçekliği verileriyle karşılaştırılarak bir tahmin (prediksiyon) modeli geliştirilecek, bu model projede geliştirilecek derin öğrenme ağlarıyla elde edilen sonuçlarla karşılaştırılacaktır. Slaytta örnek olarak Kızıldeniz için MODIS'ten türetilmiş tuzluluk, sıcaklık ve klorofil-a haritaları (Pradhan et al., 2019) ile GAM algoritması ve yerinde ölçülen klorofil-a ile oluşturulan haritalar (Wang et al., 2017) gösterilir.

> **Ek bilgi (derste anlatılmadı):** GAM (Generalized Additive Model, genelleştirilmiş toplamsal model), yanıt değişkenini her açıklayıcı değişkenin düzgün (smooth) bir fonksiyonunun toplamı olarak modeller: $g(E[Y]) = \beta_0 + f_1(x_1) + f_2(x_2) + \dots$. Bu sayede değişkenler arasındaki doğrusal olmayan ilişkiler, biçimleri önceden belirlenmeden öğrenilebilir.

Grubun gösterdiği farklar şunlardır:

- Literatürde GAM çoğunlukla bir ya da iki parametre (klorofil, deniz yüzey sıcaklığı) arasında kurulmuştur; proje kronobiyolojik veriler, çöl tozu, dip (bentik) ve yüzen (nektonik) balıkların göç yolları ve yumurtlama zamanları gibi çok daha fazla parametreyi dahil etmeyi önerir.
- Çalışmalar çoğunlukla okyanuslarda ve açık kıyılarda yapılmıştır; proje Marmara ve Karadeniz'de uygulanacaktır.
- Yer gerçekliği: denizdeki şamandıraların oksijen, klorofil, pH ve tuzluluk probları, uydunun geçiş zamanlarındaki verilerle çapraz kontrol edilecektir. MODIS görüntülerinden elde edilen bant parametreleri girdi, deniz yüzey sıcaklığı ve diğer parametreler çıktı olarak kullanılacaktır.
- Hedef doğruluk %90'dır; grup bunu literatürde aynı düzeyde başarı bildiren bir çalışmaya dayandırır.
- ResNet, U-Net ya da yapay sinir ağları gibi model seçimi ve hiperparametreler deneysel olarak belirlenecektir.
- B planı olarak su altı ve hava dronları, multispektral kameralar, plankton yoğunluğu için mikroskop ve kronobiyolojik veriler için teleskop gibi yer ölçüm ekipmanları kullanılacaktır.

## 9. Sunum teknikleri üzerine genel uyarılar

Hoca dönem başından beri sunum teknikleriyle ilgili yapılması ve yapılmaması gerekenleri anlattığını hatırlatır ve bu kayıtta gördüğü sorunları şöyle sıralar:

- **Slayttakini okumak:** Ekranda ne yazıyorsa, çoğu zaman başka bir yere bakarak okumak. Slayttan bağımsız konuşan ve daha şekilli grafikler kullanan sunucular daha iyi örnektir.
- **Slayt tasarımı:** Düz bir fon üzerine tam sayfa yazı ya da yalnız grafik; bir sonraki grupta ise slaytlara ilk bakışta tasarım sorunlarının göze batması.
- **Süre yönetimi:** Belli bir süre verildiği hâlde süre sınırı yokmuş gibi davranmak; konuşmanın bitmemesi.
- **Sunum ortamı:** Sunumu oynatma moduna geçmeden düzenleme ekranından yapmak; okunamayan ekran görüntüleri koymak.
- **Kameraya bakmak:** Konuşurken karşıdan görünmenin tercih edilmesi.
- **Odak:** Motivasyon ve arka planı uzun uzun anlatıp projenin özgün ve araştırma kısmını kısa geçmek.

> **Hocanın vurgusu:** Bu eleştiriler tek bir gruba özel değildir; dinlenen beş grubun hepsinde aynı ya da benzer hatalar vardır. Beklenen seviye bunun çok üstüdür. Derste konuşulan her şeyin (destek programının kapsamı, form yapısı, sunum teknikleri) projeye uygulanması ve değerlendirmenin de buna göre yapılması beklenir.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:32:42): Sunulan mobil RF veri madenciliği projesinin TÜBİTAK 1001'lik (araştırma projesi) tarafı neresidir?

> **Derste verilen cevap (hocanın değerlendirmesi):** Anlatılan haliyle projenin 1001'lik bir tarafı yoktur; ticari bir uygulamaya benzer. 1001 için alandaki son durum (state of the art), projenin özgün değeri ve araştırma kısmı ortaya konmalıdır. Ticari bir girişim olarak (örneğin 1512) sunulsaydı rakipler, gelir-gider ve başa baş noktası açıklanmalıydı.

**Soru 2** (derste sözlü, 00:36:02): 1001 proje başvuru dokümanında hangi alanlar vardır? "State of the art" ne ifade eder?

> **Derste verilen kısmi cevap:** Bir öğrenci amaç, hedef ve özgün değeri saydı; "state of the art" sorusuna cevap gelmedi.
>
> **Çözüm (derste verilmedi):** "State of the art", konuyla ilgili literatürdeki en güncel durumdur: bugüne kadar hangi yöntemlerin denendiği, en iyi sonuçların ne olduğu ve hangi açıkların kaldığı. Bir 1001 önerisinde projenin özgün değeri bu son duruma göre tanımlanır; önerilen çalışmanın mevcut en iyi çalışmalara göre ne yeni katkı yapacağı gösterilir.

**Soru 3** (derste sözlü, 00:51:08): Sistem çağrısı tabanlı saldırı tespiti projesinde "trace" ile tam olarak ne kastediliyor?

> **Derste verilen cevap:** Trace, bir programın gerçekleştirdiği sistem çağrılarının art arda dizisidir. Örneğin `strace ls` çıktısındaki `execve`, `brk`, `access`, `mmap2`, `open`, `fstat64` ... çağrılarının sırası bir trace oluşturur (ekrandan, 00:55:00).

**Soru 4** (derste sözlü, 01:15:20): İstanbul Havalimanı için karbon ayak izi çalışmasının yasal bir zorunluluğu var mı; Avrupa Birliği ya da Türkiye böyle bir yükümlülük koymuş mu?

> **Derste verilen cevap:** Sunan öğrenciye göre havalimanlarının bazı çevre sertifikalarını almasında gereklidir, onun dışında doğrudan zorunluluk yoktur, ama havalimanlarında standart olarak yapılır. Hoca dolaylı bir yükümlülük olduğunu ekledi: Türkiye'nin taraf olduğu iklim anlaşması ve Avrupa Yeşil Mutabakatı, ticari firmalardan karbon ayak izlerini belirlemelerini ve azaltma hedefleri koymalarını ister; sınırın üstünde kalanlar yaptırımla karşılaşabilir.

**Soru 5** (ekrandan, 01:30:00): Bursiyer ve temsil-tanıtma tablosu ile makine-teçhizat kalemlerine göre (4 yüksek lisans bursiyeri, 12 ay, aylık 7.000 TL; seyahat 8.000 TL; kırtasiye 500 TL; 16.000 TL'lik 2 bilgisayar ve 9.250 TL'lik bir projeksiyon) projenin toplam bütçesi nedir?

> **Derste verilen cevap:** Sunumda toplam 385.750 TL olarak verildi.
>
> Hesap: bursiyer $4 \times 12 \times 7000 = 336.000$ TL; temsil-tanıtma $8000 + 500 = 8.500$ TL; makine-teçhizat $2 \times 16.000 + 9.250 = 41.250$ TL; toplam $336.000 + 8.500 + 41.250 = 385.750$ TL (python ile doğrulandı). Hocanın işaret ettiği sorun toplamda değil, seyahatin genel bütçe tablosunda ayrı kalem olarak boş bırakılmasıdır.

## Dersin Toparlaması

Bu derste dört grup TÜBİTAK 1001 tipi proje önerilerini sundu: kullanıcı telefonlarından mobil RF verisi toplayan bir platform, Linux çekirdeğinde sistem çağrısı dizileriyle çalışan anomali tabanlı bir saldırı tespit sistemi, İstanbul Havalimanı'nda uçak kaynaklı karbon ayak izinin belirlenmesi ve uzaktan algılama verileriyle GAM ve derin öğrenme kullanarak av sahası tahmini. Sunumlar kendi alanlarında RF parametreleri, drive test türleri, IDS sınıflandırması, strace ve kprobe ile sistem çağrısı izleme, karbon emisyonu veri kaynakları ve okyanus parametrelerini ölçen uydular gibi teknik içerikler verdi.

Hocanın geri bildirimi dersin asıl öğretici kısmıdır. Bir proje önerisi hangi destek programına yazılıyorsa o programın kapsamına uymalıdır; 1001 için araştırma ve Ar-Ge tarafı şarttır, hazır bileşenleri birleştirmek bunu karşılamaz. Literatürdeki son durum ortaya konmalı, yöntem araçla karıştırılmadan adıyla ve gerekçesiyle anlatılmalı, iş paketlerinde ne yapılacağının yanında nasıl yapılacağı da yazılmalıdır. Sorulara net cevap verilmeli, bütçe tabloları tutarlı olmalı, sunumda slayt okunmamalı ve süre iyi kullanılmalıdır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
