# Ders 9 Genişletilmiş Notu: CPU Çizelgeleme: Kriterler, Temel Algoritmalar, Thread ve Çok İşlemcili Çizelgeleme

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Planı
- 2. CPU–I/O Burst Döngüsü
- 3. Çizelgeleyiciler ve CPU Çizelgeleyicisi
- 4. Preemptive ve Nonpreemptive Çizelgeleme
- 5. Dispatcher ve Dispatch Latency
- 6. Çizelgeleme Kriterleri
- 7. First-Come, First-Served (FCFS)
- 8. Shortest-Job-First (SJF) ve Burst Tahmini
- 9. Shortest-Remaining-Time-First (SRTF)
- 10. Öncelikli Çizelgeleme, Starvation ve Aging
- 11. Round Robin ve Time Quantum
- 12. Çok Seviyeli Kuyruk
- 13. Çok Seviyeli Geri Beslemeli Kuyruk
- 14. Thread Çizelgeleme
- 15. Çok İşlemcili Çizelgeleme
- 16. Processor Affinity
- 17. NUMA
- Örnek Sorular

## 1. Dersin Planı

Bu haftanın konusu CPU çizelgelemedir (CPU scheduling). Ders iki öğretim üyesi tarafından birlikte yürütüldü: biri algoritmalara kadar olan kısmı, diğeri thread ve çok işlemcili çizelgeleme kısmını anlattı; ikisi de birbirinin anlatımına ek açıklamalar yaptı. Slaytlar Silberschatz, Galvin ve Gagne'nin *Operating System Concepts* kitabının (9. baskı) 6. bölümünden alınmıştır (ekrandan, 00:15:00).

Dersin akışı şöyle planlandı: önce temel kavramlar, sonra çizelgelemenin "neye göre, kime göre" yapılacağını belirleyen kriterler, ardından genel geçer algoritmalardan başlayıp daha özel algoritmalara (gerçek zamanlı sistemlerde kullanılabilecekler gibi) doğru ilerleyen çizelgeleme algoritmaları. Algoritmalar hep proses üzerinden anlatılıyor; ardından thread çizelgelemenin nasıl yapıldığına, birden fazla işlemci olduğunda çizelgelemenin nasıl yapılacağına (artıları, eksileri, dikkat edilecek noktalar) ve en son işletim sistemi örneklerine geçiliyor. Bu derste çok işlemcili çizelgelemenin NUMA kısmına kadar gelindi; işletim sistemi örnekleri sonraki derse kaldı.

## 2. CPU–I/O Burst Döngüsü

Çoklu programlamanın (multiprogramming) amacı CPU kullanımını en yüksek düzeye çıkarmaktır. Bir proses belli bir anda işlemciyi yoğun kullanabilir, başka bir anda I/O yoğun olabilir. Önceki derslerden hatırlanacağı gibi proses bir I/O işlemi başlattığında CPU'dan alınır ve o aygıtın bekleme kuyruğuna konur. I/O'nun ne kadar süreceği bilinmez, ama bu süre boyunca işlemcinin boş durmasının anlamı yoktur; yerine başka bir proses yerleştirilmelidir.

Proseslerden "CPU yoğun" ya da "I/O yoğun" diye söz edilir, ama aslında her proseste bir geçiş vardır: proses bir CPU burst'üyle ya da bir I/O işlemiyle başlayabilir; I/O'dan sonra büyük olasılıkla o veriyle ilgili CPU tarafında bir işlem yapacaktır. Dosya kopyalarken de, bir dosyadan bilgi okuyup üzerinde işlem yaparken de çalışma, farklı sürelerde birbirini izleyen CPU ve I/O burst'leri şeklindedir. Slayttaki şemada bu döngü şöyle gösterilir (ekrandan, 00:15:00):

```text
load store / add store / read from file   -> CPU burst
wait for I/O                              -> I/O burst
store increment / index / write to file   -> CPU burst
wait for I/O                              -> I/O burst
load store / add store / read from file   -> CPU burst
wait for I/O                              -> I/O burst
```

CPU yoğun bir prosesten söz edildiğinde CPU burst'lerinin daha sık ve uzun, I/O yoğun bir prosesten söz edildiğinde I/O burst'lerinin daha yoğun ve uzun olduğu kastedilir.

Önemli bir nokta: bir prosesin burst'ünün ne kadar süreceği önceden bilinmez. Bir proses "önce iki birim işlemci kullanacağım, sonra bir milisaniye I/O yapacağım, sonra yine işlemci kullanacağım" diyemez. İlerleyen slaytlarda bu varsayım bilerek yok sayılacak, burst süreleri verilmiş gibi davranılacaktır; ama gerçekte yapılabilecek şey istatistik çıkarmak ve tahmin etmektir.

Slayttaki burst süresi dağılımı grafiğinde yatay eksen burst süresini (milisaniye), dikey eksen o süredeki burst'lerin sıklığını gösterir. Kısa CPU burst'leri çok sıktır, uzun CPU burst'leri sayıca çok azdır; yani CPU kullanımı çoğunlukla kısa burst'ler halinde gerçekleşir. Bu grafik örneğin alındığı sisteme özgüdür; başka sistemde tepe noktası x ekseninde sağa ya da sola kayabilir, ama genel eğilim aynıdır.

> **Hocanın vurgusu:** Bu grafiği aklınızın bir köşesinde tutun; kısa burst'lerin baskın olduğu fikri algoritmalar konuşulurken tekrar kullanılacak.

## 3. Çizelgeleyiciler ve CPU Çizelgeleyicisi

Daha önce üç çizelgeleyiciden söz edilmişti:

- **Long-term scheduler:** bekleyen işlerden hangilerinin belleğe alınacağına karar verir.
- **Short-term scheduler:** bir sonraki adımda CPU'ya hangi prosesin alınacağına karar verir.
- **Mid-term scheduler:** bir süredir kullanılmayan ya da bellekte yer açmak için çıkarılması gereken prosesleri bellekten ikincil belleğe taşır.

Bu derste odak short-term scheduler'dır. Short-term scheduler, ready queue'daki prosesler arasından belirlenmiş kritere göre uygun olan birini seçer ve işlemcinin kullanımını ona tahsis eder, yani prosesi running durumuna geçirir. Kuyruk farklı şekillerde sıralanabilir (ekrandan, 00:20:00).

## 4. Preemptive ve Nonpreemptive Çizelgeleme

Çizelgeleme algoritması farklı anlarda devreye girebilir. Slayttaki dört durum şunlardır (ekrandan, 00:20:00):

1. Proses running durumundan waiting durumuna geçer (ör. I/O başlatır). Yeni bir prosesin seçilmesi gerekir.
2. Proses running durumundan ready durumuna geçer. Çalışan proses bir nedenle kesintiye uğramıştır; en basit örnek bir kesmedir (interrupt). Kesmeyle ilgili iş yapıldıktan sonra çizelgeleyicinin devreye girmesi gerekir.
3. Proses waiting durumundan ready durumuna geçer. Bekleyen proses işini bitirip ready queue'ya dönmüştür; hazır kuyruğu değiştiği için çizelgeleyici devreye girebilir.
4. Proses sonlanır. Çalışan proses CPU'daki işini bitirip sonlanmıştır; yeni bir prosesin seçilmesi gerekir.

Çizelgeleme yalnız 1 ve 4 numaralı durumlarda yapılıyorsa sistem **nonpreemptive**'dir: proses çalışmaya başladıktan sonra kendi isteği dışında işlemciden geri alınamaz, kenara konup başka prosese geçilemez. Diğer durumlarda da çizelgeleme yapılıyorsa sistem **preemptive**'dir: çalışan bir prosesin işlemcisi çizelgeleyici tarafından geri alınabilir.

Günümüzde sistemler preemptive kurulur. Bunun en basit nedeni etkileşimli sistemlerin kullanılmasıdır: masaüstü ya da dizüstü kişisel bilgisayarlarda birçok işin bir arada ilerleyebilmesi gerekir. Yine de derste algoritmalar tarihsel sırayla, nonpreemptive olanlardan başlanarak incelenecektir.

### 4.1 Preemption'ın getirdiği sorunlar

Preemption etkili bir yapıdır ama dikkat edilmesi gereken sorunlar getirir (ekrandan, 00:20:00):

- Paylaşılan veriye erişim.
- Kernel modundayken preemption oluşması.
- İşletim sisteminin kritik işleri sırasında gelen kesmeler.

Örneğin bir proses bir veri üzerinde değişiklik yaparken sistem preemptive olduğu için durdurulur ve kenara alınır. Yerine gelen proses aynı veri üzerinde iş yapmaya başlar. İlk proses geri dönüp devam ettiğinde "ortalık birbirine girer". Senkronizasyon (denetim mekanizması) uygulanmazsa race condition oluşur, iş deadlock'a kadar gidebilir.

> **Hocanın vurgusu:** Burayı iyi aklınızda tutun; senkronizasyon konusunda incelenecek olan tam olarak bu sorundur.

## 5. Dispatcher ve Dispatch Latency

Scheduler ile dispatcher bir bütünün parçalarıdır ama birbirinden ayrı şeylerdir. Scheduling, ready queue'dan bir prosesin belirlenmiş kritere göre CPU'da çalıştırılmak üzere seçilmesidir. Seçilen prosesin alınıp işlemciye yerleştirilmesi, ardından kernel moddan user moda geçilmesi ve prosesin başlatılması ise **dispatcher** modülünün işidir. Slayta göre dispatcher şunları yapar (ekrandan, 00:25:00):

- Bağlam değiştirme (context switch).
- User moda geçiş.
- Kullanıcı programında uygun yere atlayarak programı yeniden başlatma.

**Dispatch latency**, dispatcher'ın bir prosesi durdurup diğerini çalıştırmaya başlaması için geçen süredir. Short-term scheduler'ın çok hızlı olması gerektiği daha önce söylenmişti: karar vermek için harcanan süre boyunca hiçbir prosesin gerçek işi yapılmaz, bu süre bir ek yüktür (overhead). Seçilen proses bir an önce çalıştırılmalıdır; context switch, user moda geçiş ve uygun yere atlama için harcanan süre küçük olmalıdır.

## 6. Çizelgeleme Kriterleri

Farklı tipteki sistemlerin farklı kriterleri olabilir; bu, sistemin çalışma mantığına ve neye hizmet ettiğine bağlıdır. Batch bir sistem çalıştırılıyorsa dert tamamen throughput olabilir. Etkileşimli bir sistemde ilk dert response time, sonraki dert waiting time olabilir. Hangi kriterin hedef seçileceği, geliştirilen sistemin kullanım amacına ve yapısına bağlıdır. Slayttaki kriterler şunlardır (ekrandan, 00:30:00):

- **CPU utilization:** CPU'yu olabildiğince meşgul tutmak. Hızlı bir işlemcinin zamanının %90'ı boşta geçiyorsa bu istenmez. Öte yandan kullanımın %100 olması da tercih edilmez; sisteme bir ekleme ya da güncelleme geldiğinde çalışmaya devam edebilmesi için pay kalmalıdır.
- **Throughput:** birim zamanda çalışmasını tamamlayan proses sayısı.
- **Turnaround time:** bir prosesin sisteme girmesinden tamamlanıp çıkmasına kadar geçen toplam süre.
- **Waiting time:** prosesin ready queue'da beklediği sürelerin toplamı. Proses sisteme girer, bir süre bekler, çalışır, ready queue'ya döner, orada yine bekler, sonra tekrar çalışıp biter; aradaki iki bekleme de waiting time'a eklenir.
- **Response time:** bir istek yapıldıktan sonra ilk yanıtın üretilmesine kadar geçen süre (çıktının tamamı değil); zaman paylaşımlı ortamlar için önemlidir. Derste bu, "proses işlemcide çalışmaya başlayana kadar geçen süre" diye de yorumlandı.

Bu kriterlerden CPU utilization ve throughput en yüksek düzeye çıkarılmak, turnaround time, waiting time ve response time en aza indirilmek istenir. Kendi kriterlerinizi de tanımlayabilirsiniz.

Hocanın mühendislik benzetmesi: 220 km/s yapabilen bir arabayla sürekli 220 ile giderseniz, acil bir durumda hızlanma şansınız kalmaz ve kazayı yaparsınız. Sistem tasarlarken kullanım oranında bir pay bırakmak gerekir; algoritmaları karşılaştırırken ise "kullanım ne kadar yüksekse o kadar iyi" diye bakılacaktır.

## 7. First-Come, First-Served (FCFS)

En temel ve en bilinen algoritma FCFS'dir: ilk gelen ilk hizmeti alır.

### 7.1 Örnek: geliş sırası P1, P2, P3

Slayttaki örnek (ekrandan, 00:35:00):

| Proses | Burst süresi |
|---|---|
| $P_1$ | 24 |
| $P_2$ | 3 |
| $P_3$ | 3 |

Prosesler $P_1, P_2, P_3$ sırasıyla gelirse Gantt şeması şöyledir:

```text
| P1                      | P2 | P3 |
0                        24   27   30
```

- $P_1$ ilk geldiği için hemen çalışır, bekleme süresi 0'dır; burst'ü bitene kadar 24 birim çalışır.
- $P_2$, $P_1$'in tamamen bitmesini bekler: 24.
- $P_3$ hem $P_1$'in hem $P_2$'nin bitmesini bekler: 27.
- Ortalama bekleme: $(0 + 24 + 27)/3 = 51/3 = 17$.

### 7.2 Aynı prosesler farklı sırayla gelseydi

Sıra $P_2, P_3, P_1$ olsaydı:

```text
| P2 | P3 | P1                      |
0    3    6                        30
```

- $P_2$ hiç beklemez: 0.
- $P_3$ yalnız $P_2$'yi bekler: 3 (önceki senaryoda 27 idi).
- $P_1$, $P_2$ ve $P_3$'ü bekler: 6 (önceki senaryoda 0 idi).
- Ortalama bekleme: $(6 + 0 + 3)/3 = 3$ (ara adım eklendi). Ortalama 17'den 3'e iner.

$P_1$'in beklemesi kötüleşmiş, $P_2$ ve $P_3$'ünki ciddi biçimde iyileşmiştir. FCFS'de sonuç elinizdeki veri setiyle çok ilişkilidir: geliş sırası her şeyi belirleyebilir.

### 7.3 Convoy effect

Algoritmalarda burst süreleri verilir ama bu, prosesin "24 birim çalıştı, bitti, gitti" demek değildir; yalnız o anki CPU burst'ü değerlendirilir. Olay basitleştirmek için böyle anlatılır. Gerçekte $P_1$ ilk CPU burst'ünde 24 birim çalışır, büyük olasılıkla I/O başlatır, sonra bir CPU burst'ü daha gelir. $P_2$ çalışır, I/O başlatır; $P_3$ çalışır, I/O başlatır; I/O'su biten prosesler yeniden ready queue'ya gelir. Prosesler böylece "devr-i alem" şeklinde turlar ve bir konvoy oluşturur. Uzun bir prosesin arkasına kısa prosesler denk gelirse bir **convoy effect** oluşur ve hep beklenir.

Hocanın benzetmesi: trafikte önünüzde bir düğün konvoyu var, 20 araba birbirinin arkasına girmiş; ne sağından ne solundan geçebiliyorsunuz, konvoyun hızında gitmek zorundasınız. Bir büyük CPU burst'lü prosesin arkasında küçük CPU burst'lü proseslerin olduğu yapılarda bekleme süreleri otomatik olarak çok yükselir.

## 8. Shortest-Job-First (SJF) ve Burst Tahmini

### 8.1 Tanım

SJF'de her prosese bir sonraki CPU burst'ünün uzunluğu ilişkilendirilir ve en kısa süreye sahip proses çalıştırılır (ekrandan, 00:40:00). Slayta göre SJF optimaldir: verilen bir proses kümesi için en düşük ortalama bekleme süresini verir. Zorluk, bir sonraki CPU isteğinin uzunluğunu bilmektir. Bir prosesin bir sonraki burst'ünün ne kadar süreceğini ne programı yazan bilir ne de proses çalışmaya başladığı sırada bu net olarak bilinir.

Ne yapılabilir? En basiti kullanıcıya sormaktır (slaytta "could ask the user"), ama bunun yanlış bilgi olacağı konusunda herkes hemfikirdir. Bir sonraki adım istatistikten yararlanmak, yani tahmin etmektir.

### 8.2 Örnek

Slayttaki örnekte dört prosesin hepsi $t=0$ anında ready queue'da hazırdır (ekrandan, 00:45:00):

| Proses | Burst süresi |
|---|---|
| $P_1$ | 6 |
| $P_2$ | 8 |
| $P_3$ | 7 |
| $P_4$ | 3 |

En kısa olan $P_4$ önce çalışır, sonra $P_1$, sonra $P_3$, en son $P_2$:

```text
| P4 | P1     | P3       | P2       |
0    3        9          16         24
```

- $P_4$: 0 bekler.
- $P_1$: $P_4$'ü bekler, 3.
- $P_3$: $P_4$ ve $P_1$'i bekler, 9.
- $P_2$: $P_4$, $P_1$ ve $P_3$'ü bekler, 16.
- Ortalama bekleme: $(3 + 16 + 9 + 0)/4 = 28/4 = 7$.

### 8.3 Bir sonraki burst'ün tahmini: üstel ortalama

Tahmin, geçmişe ve şimdiye dayalı bir yapıyla yapılır: bir sonraki burst, şu anki gerçekleşen burst'e ve bir önceki tahmine bağlı olarak hesaplanır. Bu yöntemin adı üstel ortalamadır (exponential averaging):

$$\tau_{n+1} = \alpha\, t_n + (1 - \alpha)\, \tau_n, \qquad 0 \le \alpha \le 1$$

Burada $t_n$ son gerçekleşen CPU burst'ü, $\tau_n$ önceki tahmin, $\tau_{n+1}$ bir sonraki burst için tahmindir. $\alpha$ ikisi arasındaki dengeyi kurar: %50–%50 seçilebilir, daha çok geçmişe ya da daha çok şimdiye ağırlık verilebilir.

Slayttaki grafikte (tahmin mavi, gerçekleşen siyah çizilmiştir) başlangıçta hiçbir bilgi olmadığı için keyfi bir değerle, 10 ile başlanmıştır; $\alpha = 1/2$ alınmıştır. Adım adım:

| Adım | Tahmin $\tau_n$ | Gerçekleşen $t_n$ | Bir sonraki tahmin $\tau_{n+1}$ |
|---|---|---|---|
| 0 | 10 | 6 | $10/2 + 6/2 = 8$ |
| 1 | 8 | 4 | $8/2 + 4/2 = 6$ |
| 2 | 6 | 6 | $6/2 + 6/2 = 6$ |
| 3 | 6 | 4 | $6/2 + 4/2 = 5$ |
| 4 | 5 | 13 | $2{,}5 + 6{,}5 = 9$ |
| 5 | 9 | 13 | $4{,}5 + 6{,}5 = 11$ |
| 6 | 11 | 13 | $5{,}5 + 6{,}5 = 12$ |

Derste ilk beş adım sözlü olarak hesaplandı; son iki satır aynı formülle python ile hesaplanıp eklendi (ara adım eklendi). Burst'ler aynı düzeyde kaldıkça tahminin gerçekleşen değere yakınsadığı görülür.

Formülün uç değerleri:

- $\alpha = 0$ ise $\tau_{n+1} = \tau_n$: son gerçekleşen burst hiç hesaba katılmaz, tahmin hiç değişmez.
- $\alpha = 1$ ise $\tau_{n+1} = t_n$: yalnız en son gerçekleşen burst dikkate alınır; bu cycle'da 9 birim kullanan prosesin bir sonrakinde de 9 birim kullanacağı varsayılır.

> **Ders sonrası not:** Hoca önce "$\alpha$'yı 0 seçerseniz geçmişe hiç aldırmazsınız; bu cycle'da 9 birim kullandıysa sonrakinde de 9 kullanacak dersiniz" dedi, sonra "yanlış mı söyledim" diyerek düzeltti ve "$\alpha$'yı 1 seçerseniz en son kullanılan neyse hep onunla devam eder" dedi. Doğrusu yukarıdaki listededir: "son burst'ü aynen tekrar eder" davranışı $\alpha = 1$'e aittir.

$\alpha$ için otomatik olarak doğru bir değer yoktur; bu, sistemdeki proseslerin karakterine bağlıdır. Sistem birbirinden bağımsız proses ve burst'lerden oluşuyorsa geçmişe çok bakmamak mantıklıdır; geçmişe dayalı bir burst yapısı varsa ona göre bir $\alpha$ belirlenmelidir.

## 9. Shortest-Remaining-Time-First (SRTF)

SRTF'de, kalan burst süresi en kısa olan proses çalıştırılır. Örneğin 8 birimlik bir proses 2 birim çalıştıktan sonra yeni bir proses gelirse karar yeniden verilir ve ilk prosesin kalan süresi 6 olarak değerlendirilir; "remaining time" ile kastedilen budur. SRTF'nin SJF'den farklı ve anlamlı olabilmesi için preemptive çalıştırılması gerekir; SJF preemptive çalıştırılırsa zaten SRTF elde edilir. Artık prosesler "hepsi $t=0$'da hazır" değildir; her prosesin ready queue'ya girdiği an (arrival time) verilir.

### 9.1 Örnek

Slayttaki örnek (ekrandan, 00:50:00):

| Proses | Geliş zamanı | Burst süresi |
|---|---|---|
| $P_1$ | 0 | 8 |
| $P_2$ | 1 | 4 |
| $P_3$ | 2 | 9 |
| $P_4$ | 3 | 5 |

Adım adım:

- $t=0$: Sistemde yalnız $P_1$ vardır, çalışmaya başlar.
- $t=1$: $P_2$ gelir. Ready queue'ya proses gelmesi bir çizelgeleme anıdır (preemptive). $P_1$ bir birim çalıştığı için kalanı 7, $P_2$'ninki 4'tür; $P_2$ çalışmaya başlar.
- $t=2$: $P_3$ (9) gelir. $P_2$'nin kalanı 3'e inmiştir, en kısa odur; $P_2$ devam eder.
- $t=3$: $P_4$ (5) gelir. Kalanlar: $P_1$ 7, $P_2$ 2, $P_3$ 9, $P_4$ 5. $P_2$ devam eder ve $t=5$'te biter.
- $t=5$: Kalanlar $P_1$ 7, $P_3$ 9, $P_4$ 5. $P_4$ çalışır; başka proses gelmediği için $t=10$'da biter.
- $t=10$: $P_1$ (7) çalışır, $t=17$'de biter. Ardından $P_3$ çalışır, $t=26$'da biter.

```text
| P1 | P2   | P4     | P1       | P3          |
0    1      5        10         17            26
```

Waiting time, ready queue'da beklenen süredir:

- $P_1$: 0'da başlar, 1'de kesilir, bir sonraki çalışması 10'dadır: $10 - 1 = 9$.
- $P_2$: 1'de gelir, hemen başlar: $1 - 1 = 0$.
- $P_3$: 2'de gelir, 17'de başlar: $17 - 2 = 15$.
- $P_4$: 3'te gelir, 5'te başlar: $5 - 3 = 2$.
- Ortalama: $[(10-1) + (1-1) + (17-2) + (5-3)]/4 = 26/4 = 6{,}5$ ms.

> **Ders sonrası not:** Altyazıda sonuç "6.30" diye geçiyor; bu büyük olasılıkla bir Whisper bozmasıdır. Slayttaki ve hesaplanan değer 6,5'tir.

## 10. Öncelikli Çizelgeleme, Starvation ve Aging

### 10.1 Tanım

Öncelikli çizelgelemede (priority scheduling) farklı ölçütlere göre öncelik verilebilir. SJF ve SRTF aslında birer önceliklendirme yöntemidir (öncelik burst uzunluğudur). Bunun dışında proseslere tamsayılar atanabilir; ölçek 1'in en yüksek olduğu ya da 100'ün en yüksek olduğu biçimde artan ya da azalan olabilir. Birden fazla kullanıcının olduğu sistemlerde ödenen ücrete ya da yetkiye göre önceliklendirme yapılabilir: yönetici (admin) grubundaki kullanıcıların işlerine yüksek, standart kullanıcılara düşük öncelik verilebilir. Hocanın örneği: öğrencilerin kullanması için açılan Linux makinelerinde öğrenci, öğretim üyesi ve yönetici kullanıcıların öncelikleri farklı seviyelerde tanımlanabilir.

### 10.2 Örnek

Bu senaryoda arrival time yoktur; beş prosesin hepsi $t=0$'da ready queue'da hazırdır. 1 en yüksek, 5 en düşük önceliktir (ekrandan, 01:10:00):

| Proses | Burst süresi | Öncelik |
|---|---|---|
| $P_1$ | 10 | 3 |
| $P_2$ | 1 | 1 |
| $P_3$ | 2 | 4 |
| $P_4$ | 1 | 5 |
| $P_5$ | 5 | 2 |

- $P_2$ en yüksek önceliğe (1) sahiptir, çalışır; burst'ü 1 olduğu için hemen biter.
- Kalan $P_1, P_3, P_4, P_5$ arasında en yüksek öncelik $P_5$'tedir (2); 5 birim çalışır.
- $t=6$'da $P_1, P_3, P_4$ kalır; en yüksek öncelik $P_1$'dedir (3); 10 birim çalışır.
- $t=16$'da $P_3$ (4) çalışır, 2 birim sonra biter.
- En son $P_4$ çalışır.

```text
| P2 | P5    | P1          | P3 | P4 |
0    1       6             16   18   19
```

Beklemeler: $P_2 = 0$, $P_5 = 1$, $P_1 = 6$, $P_3 = 16$, $P_4 = 18$. Toplam 41, ortalama $41/5 = 8{,}2$ ms.

### 10.3 Starvation ve aging

Önceliklendirmede dikkat edilmesi gereken nokta **starvation**'dır (açlık). Starvation senkronizasyonda da karşımıza çıkacak; buradaki, CPU zamanı açısından starvation'dır. Öncelikler 1'den 100'e kadar olsun (1 en yüksek). En düşük önceliğe yakın bir proses çalışmak için beklerken sistem sürekli yüksek öncelikli prosesler üretiyorsa (kullanıcılar sürekli yeni ve yüksek öncelikli işler oluşturuyorsa), hep yüksek öncelikli prosesler çalışır. Düşük öncelikli proses ne kadar bekleyeceği bilinmeyen uzun bir süre bekler; işlemciyi kullanamadığı için starvation oluşma olasılığı çok yüksektir.

Çözüm olarak **aging** (yaşlandırma) kullanılabilir: düşük öncelikli proses belli bir süre geçtiği halde hâlâ çalışmadıysa önceliği bir kademe yükseltilir. Yine çalışamadıysa, bir süre daha geçince bir kademe daha yükseltilir. Sonunda yükseldikçe yükselerek en yüksek öncelik seviyesine gelir ("nirvanaya erer").

## 11. Round Robin ve Time Quantum

### 11.1 Tanım

Round Robin'de (RR) bir zaman dilimi (time quantum, $q$) belirlenir ve sistemdeki her prosese bu süre kadar işlemci kullandırılır. Burada bir adalet (fairness) durumu vardır. Sistemde beş proses varsa önce birincisi $q$ kadar çalışır, sonra ikincisi, ..., beşincisi; bitmeyenler için tekrar birinciye, ikinciye dönülür. Slayta göre (ekrandan, 01:15:00):

- Her proses küçük bir CPU zamanı birimi ($q$, genelde 10–100 ms) alır. Bu süre dolunca proses kesilir (preempt) ve ready queue'nun sonuna eklenir.
- Ready queue'da $n$ proses varsa ve quantum $q$ ise her proses CPU zamanının $1/n$'ini, bir seferde en çok $q$ birimlik parçalarla alır. Hiçbir proses $(n-1)q$ birimden fazla beklemez.
- Her quantum sonunda bir timer kesmesi gelir ve sıradaki proses çizelgelenir.
- Performans: $q$ büyükse RR FIFO'ya döner. $q$ küçükse context switch'e göre yine de büyük olmalıdır, yoksa ek yük çok yüksek olur.

Slaytta süre milisaniye cinsinden yazılıdır, ama uygun değer işlemcinin ve sistemin yeteneklerine bağlıdır. İşlemci milisaniyede bir komut çalıştırıyorsa 10 ms'lik dilimler mantıklı değildir; daha hızlı bir işlemcide süre daha kısa bile seçilebilir.

### 11.2 Quantum çok büyük ya da çok küçük olursa

Quantum sistemdeki proseslerin en uzun burst süresine yakın seçilirse bu artık Round Robin değil, daha çok first-in first-out olur: proseslerin çoğu quantum dolmadan bitirip çıkar; CPU'yu $n$ proses arasında $1/n$ mantığıyla paylaştırmak yerine "ilk geleni çalıştırayım, zaten bitsin gitsin" olur.

Quantum çok küçük seçilirse her quantum'da çalışan proses durdurulur, ready queue'dan bir sonraki alınır: yani çizelgeleme, dispatching ve context switch yapılır. Context switch, proseslerin işini yapmak için değil, onları çalıştırabilmek için harcanan ek zamandır. Context switch süresi tek başına kısa olsa da quantum çok düşük seçilip çok sayıda context switch yapılırsa toplam ek yük "mertebe atlar". Quantum seçerken buna dikkat edilir.

### 11.3 Örnek: 24, 3, 3 ve q = 4

FCFS'deki örnek yeniden ele alınır: $P_1 = 24$, $P_2 = 3$, $P_3 = 3$, geliş sırası aynı, $q = 4$.

- $P_1$ 4 birim çalışır, kalanı 20 olur; quantum dolduğu için kenara alınır.
- $P_2$ çalışır. Quantum 4 ama burst'ü 3; 3 birimde biter. Quantum dolsun diye beklenmez: proses sonlandığı için çizelgeleyici hemen devreye girer.
- Sıradaki $P_3$'tür; o da 3 birimde erken biter.
- Sistemde yalnız $P_1$ kalır ve tekrar tekrar çalıştırılır.

```text
| P1 | P2 | P3 | P1 | P1 | P1 | P1 | P1 |
0    4    7    10   14   18   22   26   30
```

> **Hocanın vurgusu:** Sistemde başka proses olmamasına rağmen, yalnız $P_1$ kalmışken bile Round Robin ve quantum kısıtı uygulandığı için $P_1$ parçalara bölünerek çalıştırılır; her quantum sonunda dispatching işlemi gerçekleşir.

> **Hocanın vurgusu:** Quantum 4 ama burst 3 ise proses 3'te biter. Bazen bir sistem verip çizin denildiğinde, proses 7'de bitmesine rağmen quantum 8'de dolacağı için CPU arada boş kalıyormuş gibi çizilebiliyor. Bu yanlıştır: proses sonlandığında (4. durum) çizelgeleyici devreye girer; kimse CPU'nun boşa akmasını istemez.

FCFS'ye göre $P_2$ ve $P_3$'ün bekleme süreleri azalır ve convoy effect ortadan kalkar. Bekleme süreleri derste sayısal olarak hesaplanmadı; Gantt şemasından $P_1 = 10 - 4 = 6$, $P_2 = 4$, $P_3 = 7$ ve ortalama $17/3 \approx 5{,}67$ çıkar (ara adım eklendi, python ile kontrol edildi).

### 11.4 Quantum ve context switch sayısı

Slayttaki örnekte süresi 10 birim olan tek bir proses vardır (ekrandan, 01:20:00):

| Quantum | Context switch sayısı |
|---|---|
| 12 | 0 |
| 6 | 1 |
| 1 | 9 |

Quantum 12 seçilirse context switch olmaz, ama bu durumda Round Robin'lik bir şey kalmaz; işlemci zamanını paylaştırma mantığı ortadan kalkar. 6 bu örnekte daha ideal bir değerdir: bir context switch yapılır ama diğer proseslerin bekleme süresi azalır. 1 seçilirse 9 context switch yapılır. Doğru değerin 6 mı, 5 mi, 4 mü olduğu bilinemez, çünkü sistemdeki diğer prosesler bilinmiyor; örneğin amacı quantum seçimine göre context switch sayısının nasıl arttığını ya da azaldığını göstermektir.

### 11.5 Quantum ve turnaround time

Slayttaki grafik, burst süreleri 6, 3, 1 ve 7 olan $P_1, \dots, P_4$ için x ekseninde quantum (1–7), y ekseninde ortalama turnaround time'ı gösterir. Hocanın grafikten okuduğu ve python ile doğrulanan değerler:

| Quantum | 1 | 2 | 3 | 4 | 5 | 6 | 7 |
|---|---|---|---|---|---|---|---|
| Ortalama turnaround | 11 | 11,5 | 10,75 | 11,5 | 12,25 | 10,5 | 10,5 |

Turnaround time quantum arttıkça düzgün azalmaz; bu çelişkili ya da tuhaf gelebilir. 6 ve 7'de düşük çıkmasının nedeni, quantum'un proses sürelerini karşılayacak kadar büyük olması ve RR'nin FCFS'ye dönmesidir. Bu durumda sonucu geliş sırası belirler; prosesler yer değiştirilip aynı quantum verilirse farklı bir sonuç görülür.

Hocanın aktardığı kural, quantum'un sistemdeki burst sürelerinin yaklaşık %80'i mertebesinde ve mümkün olduğu kadar kısa olmasıdır; bu örnekte en etkili noktaya yakın değer olarak quantum'un 3 olduğu durum gösterildi.

> **Ders sonrası not:** Kuralın ders kitabındaki hali büyük olasılıkla "CPU burst'lerinin yaklaşık %80'i quantum'dan kısa olmalıdır" biçimindedir; yani quantum, burst'lerin büyük çoğunluğunu tek seferde bitirecek kadar uzun seçilir.

### 11.6 Soru-cevap: scheduler'ın kendisi de CPU'da çalışır

**Soru:** Quantum dolduğunda context switch yapmadan önce başka proses olup olmadığı kontrol edilse ve duruma göre context switch yapılıp yapılmamasına karar verilse olmaz mı?

**Cevap:** Scheduler zaten bunu yapar: ready queue'da çizelgelenebilecek başka proses var mı diye bakar, birden fazla varsa hangisinin seçileceğine karar verir, seçileni dispatcher CPU'ya gönderir. Buradaki yanılgı, scheduler'ın CPU dışında bir yerde çalıştığını sanmaktır. Scheduler'ın bir şeye bakıp karar verebilmesi için çalışan prosesin durması ve scheduler'ın CPU'da çalışması gerekir. Quantum'un dolduğunu anlamak için bir timer kurulur; timer dolunca kesme oluşur, proses kesilir, scheduler devreye girer ve CPU'da çalışmaya başlar. Kuyruğa bakıp "başka kimse yok, sen devam et" dediğinde bile prosesin durumu kaydedilmiş ve context switch yapılmıştır. Scheduler ayrı bir kaynak ya da ayrı bir işlemci değildir; sistemdeki aynı işlemciyi kullanan bir kod parçasıdır.

## 12. Çok Seviyeli Kuyruk

Sistemdeki bütün proseslerin aynı yapıda olması gerekmez; masaüstü, sunucu ya da mainframe fark etmeksizin birbirinden farklı özellikte prosesler bir arada bulunabilir. Verimi sağlamak için farklı tipteki prosesleri farklı kuyruklara atamak bir yaklaşımdır; buna **multilevel queue** denir. Slayta göre (ekrandan, 01:25:00):

- Ready queue ayrı kuyruklara bölünür, örneğin foreground (etkileşimli) ve background (batch). İki kuyrukla sınırlı değildir; üç ya da beş kuyruk da olabilir.
- Proses ömrü boyunca aynı kuyrukta kalır. Bir burst'ü bitip yeni burst'ü başladığında A kuyruğundaysa yine A'da, B'deyse yine B'dedir.
- Her kuyruğun, o proses grubunun yapısına uygun kendi algoritması vardır: foreground için RR (etkileşimli, hızlı yanıt beklenir; her prosese zaman verilir, hepsi yan yana ilerler), background için FCFS (arkada yavaş yavaş yapılacak işler; FCFS sorun olmaz).
- Kuyruklar arasında da çizelgeleme yapılmalıdır, çünkü kuyruk sayısı ne olursa olsun işlemci bir tanedir:
  - **Sabit öncelik:** önce foreground'daki bütün işler, sonra background. Bu, öncelikli çizelgelemede görüldüğü gibi starvation'a yol açabilir: foreground'a sürekli iş gelirse background'daki işler hiç sıra bulamaz. Sabit öncelikte bile starvation'ı önleyecek bir mekanizma kurmak gerekir.
  - **Zaman dilimi:** her kuyruk CPU zamanının belli bir payını alır ve bunu kendi prosesleri arasında paylaştırır; ör. %80 foreground'a (RR), %20 background'a (FCFS).

Slayttaki şekilde beş kuyruklu bir örnek de gösterildi; sınır yoktur, 15 kuyruk da yapılabilir. Ancak yapı ne kadar karmaşıklaştırılırsa bunu yerine getirmek için yapılacak iş o kadar artar; çok hızlı bitmesi gereken çizelgeleme bir türlü bitmez hale gelebilir.

> **Hocanın vurgusu:** Özetle "keep it simple".

## 13. Çok Seviyeli Geri Beslemeli Kuyruk

Multilevel queue'da kuyruklar sabittir. Oysa en başta söylendiği gibi proses içinde CPU ve I/O burst'leri vardır ve bunlar her zaman aynı uzunlukta değildir: proses uzun bir I/O ile büyük bir veriyi belleğe aldıktan sonra üzerinde yoğun işlem yapmaya başlayabilir, sonra elde ettiği küçük bir sonucu yazmaya kalkabilir. Prosesin karakteri sürekli değişebilir. Bu yüzden **multilevel feedback queue** önerilmiştir: yine farklı kuyruklar vardır, ama prosesin değişen karakterine göre kuyruklar arasında hareket etmesine izin verilir.

Multilevel feedback queue genel bir isimdir; farklı yerlerde farklı uygulanır. Farkı yaratan parametreler:

- Kuyruk sayısı (2, 3, 5, hatta 15).
- Her kuyrukta uygulanan çizelgeleme algoritması.
- Prosesi daha yüksek öncelikli kuyruğa çıkarma (upgrade) yöntemi.
- Prosesi daha düşük öncelikli kuyruğa indirme (downgrade) yöntemi.

Kuyruklar arasında büyük olasılıkla bir önceliklendirme vardır; proses CPU kullanımına ya da başka bir özelliğine göre kuyruklar arasında taşınır. Bu parametrelerden herhangi biri değiştirildiğinde yeni bir yöntem elde edilir, ama genel çatının adı multilevel feedback queue'dur.

### 13.1 Örnek

Slayttaki örnek (ekrandan, 01:35:00):

- $Q_0$: RR, quantum 8 ms.
- $Q_1$: RR, quantum 16 ms.
- $Q_2$: FCFS.

```text
yeni iş --> [Q0: quantum = 8 ] --> (biterse) çıkış
                 | bitmezse
                 v
            [Q1: quantum = 16] --> (biterse) çıkış
                 | bitmezse
                 v
            [Q2: FCFS        ] --> çıkış
```

Yeni bir iş $Q_0$'a girer ve FCFS sırasıyla hizmet alır; CPU'yu aldığında 8 ms çalışır. 8 ms'de bitmezse $Q_1$'e taşınır. $Q_1$'de yine FCFS sırasıyla hizmet alır ve 16 ms daha çalışır; ilk kuyrukta 8 birim verilirken burada daha çok çalışma imkânı verilir. Yine bitmezse kesilir ve $Q_2$'ye taşınır; burada artık "sen bu kuyruğa girdin, çalışıp bitene kadar buradasın" denir.

> **Ders sonrası not:** Hoca bitmeyen işin "bir üst kuyruğa" alındığını ve "CPU zamanı kullandıkça ona aktarılan kaynağın arttırıldığını" söyledi. Slayttaki şemaya göre iş $Q_0 \to Q_1 \to Q_2$ yönünde daha düşük öncelikli kuyruklara iner. Alt kuyruklarda quantum uzar, ama o kuyruklar büyük olasılıkla yalnız üstteki kuyruklar boşken çalıştığı için önceliği düşer; böylece CPU'yu çok kullanan proses aşağıya iner, kısa burst'lü (etkileşimli) proses yukarıda kalır.

## 14. Thread Çizelgeleme

Buraya kadar her şey proses üzerinden konuşuldu, ama olay her zaman prosesle dönmez. Thread'ler konusunda iki tür thread'den söz edilmişti: kullanıcı seviyesi (user-level) ve çekirdek seviyesi (kernel-level) thread'ler. Slayta göre (ekrandan, 01:40:00):

- Kullanıcı ve çekirdek seviyesi thread'leri arasında ayrım vardır.
- İşletim sisteminde doğrudan thread desteği varsa çizelgelenen şey proses değil thread'dir.
- Many-to-one ve many-to-many modellerde (aradaki aracı (broker) gibi çalışan lightweight process (LWP) yapısı) kullanıcı thread'lerini LWP üzerinde çalışacak şekilde çizelgeleyen thread kütüphanesidir. Rekabet proses içinde olduğu için buna **process-contention scope (PCS)** denir; genellikle programcının belirlediği önceliğe göre yapılır.
- Çekirdek thread'inin uygun bir CPU'ya çizelgelenmesi **system-contention scope (SCS)**'dir; rekabet sistemdeki bütün thread'ler arasındadır.

İkinci hoca bunu şöyle açtı: thread'ler yalnız proses seviyesinde biliniyorsa (user modda, kernel modla hiçbir ilişkisi yoksa) işletim sisteminin onları thread olarak çizelgelemesi mümkün değildir. İşletim sistemi yalnız prosesi tanır; çizelgeleme algoritmalarından birine göre CPU zamanını prosese verir. Prosesin içinde yer alan ama işletim sisteminin bilmediği thread'ler bu zamanı aralarında paylaşır; bu PCS'dir. Bu paylaşım yabancı bir kavram değildir: nonpreemptive çizelgelemede prosesin kendi isteğiyle waiting'e geçmesine benzer şekilde, işletim sisteminin prosese verdiği CPU kullanım hakkı proses içindeki thread'ler arasında, thread'lerin birbiriyle anlaşarak (kooperatif) çalışmasıyla paylaşılır.

İşletim sisteminin doğrudan tanıdığı native (kernel-level) thread'ler varsa thread, işletim sistemi tarafından bilinen ve çalıştırılabilen bir varlıktır. İşletim sistemi işlemci zamanını doğrudan thread'e verebilir, thread'i işlemciye yollayabilir. Bu durumda işletim sistemi bütün thread'leri tanıdığı için thread'ler işlemci zamanı için birbirleriyle yarışır; bu SCS'dir. Thread'lere işlemci zamanı verilirken kullanılan yöntemler, prosesler için anlatılan algoritmalardan farklı değildir. Kernel-level thread'ler varsa ve her şey bir thread'miş gibi çizelgeleniyorsa, thread çizelgeleme proses çizelgelemeye eşittir.

> **Hocanın vurgusu:** PCS'de işletim sistemi thread'i tanımaz, prosesi tanır; prosese süre verdiğini sanır, ama proses bu süreyi aldığında içindeki thread'ler süreyi kooperatif biçimde aralarında paylaşır.

### 14.1 Pthreads'te scope

Thread konusunda POSIX thread (Pthreads) API'si, Windows thread API'si ve Java Virtual Machine'in thread uygulaması görülmüştü. Bu özelliğin Pthreads'teki karşılığı `PTHREAD_SCOPE_PROCESS` ve `PTHREAD_SCOPE_SYSTEM`'dir. Pthreads ile thread yaratılırken scope'un process mi system mi olacağı belirtilebilir; ancak sistem "olmaz öyle şey" diyebilir. Slayta göre Linux ve macOS yalnız `PTHREAD_SCOPE_SYSTEM`'e izin verir.

Hoca şu tarihsel notu ekledi: Linux'ta 2.4.19 öncesindeki sürümlerde thread'ler yalnız user-level seviyesindeydi; Pthreads kütüphanesi vardı ama native (kernel-level) değildi. Bu yüzden Pthreads'te `PTHREAD_SCOPE_SYSTEM` seçilse bile bu `PTHREAD_SCOPE_PROCESS`'e çevriliyordu. Günümüzdeki Linux çekirdeği ve macOS ise thread'leri doğrudan tanır.

Slayttaki örnek program, varsayılan özniteliklerle bir öznitelik nesnesi oluşturup scope'u sorgular (ekrandan, 01:45:00). Karede görünen kısım:

```c
#include <pthread.h>
#include <stdio.h>
#define NUM_THREADS 5
int main(int argc, char *argv[]) {
   int i, scope;
   pthread_t tid[NUM_THREADS];
   pthread_attr_t attr;
   /* get the default attributes */
   pthread_attr_init(&attr);
   /* first inquire on the current scope */
   if (pthread_attr_getscope(&attr, &scope) != 0)
      fprintf(stderr, "Unable to get scheduling scope\n");
   else {
      if (scope == PTHREAD_SCOPE_PROCESS)
         printf("PTHREAD_SCOPE_PROCESS");
      else if (scope == PTHREAD_SCOPE_SYSTEM)
         printf("PTHREAD_SCOPE_SYSTEM");
      else
         fprintf(stderr, "Illegal scope value.\n");
   }
```

<!-- BELİRSİZ: Programın devamı (scope'u ayarlama ve thread'leri yaratma kısmı) karede yok; burada yalnız görünen parça aktarıldı, kod tam olmadığı için derlenmedi. -->

`pthread_attr_init` thread'in standart özelliklerini başlatır. Sistem standart olarak process scope'u destekliyorsa öznitelik process scope, kernel seviyesini destekliyorsa system scope olarak ayarlanır. Ardından `pthread_attr_getscope` ile bu bilgi okunup ekrana yazılır.

## 15. Çok İşlemcili Çizelgeleme

### 15.1 Neden birden fazla işlemci?

Şu ana kadar yöntemleri anlayabilmek için hep tek işlemci varsayıldı. Esas mesele şudur: proses I/O başlattığında işlemci açısından sorun yoktur, işlemci boşa çıkar; önemli olan proseslerin CPU burst anlarıdır. Çoklu programlamanın mantığı sistemde mümkün olduğunca çok proses bulundurmaktır; bir noktada üst üste binen, her biri CPU burst'ünde olan ve işlemci isteyen çok sayıda proses olur. Algoritmalarla bir noktaya kadar ortalama bekleme ideal düzeye çekilebilir. Ama tek işlemcide çoklu programlama seviyesi artırıldıkça ne yapılırsa yapılsın ortalama waiting time, turnaround time ve response time kötüleşmeye başlar; CPU kullanımı %100'e dayanır, "%110, %120'ye çıkması gerekir" ama böyle bir şey yoktur. Bu noktada ikinci bir işlemcinin devreye girmesi gerekir.

İkinci işlemci ya fiziksel ayrı bir soket ya da aynı işlemci üzerindeki ikinci, üçüncü, ..., $n$'inci çekirdek (core) olarak düşünülür. Tarihsel olarak çekirdek yapısı sonradan gelmiştir; başlangıçta soket yapısı vardı: sisteme ikinci bir işlemci eklemek, ikinci bir işlemci soketi koyup işlemciyi oraya yerleştirmek demekti.

### 15.2 Homojen ve heterojen işlemciler

- **Homojen:** bütün işlemciler aynı yapıya, aynı komut kümesine ve aynı özelliklere sahiptir; örneğin aynı frekansta, firmware seviyesinde birebir aynı iki Intel Pentium.
- **Heterojen:** işlemciler farklı özelliktedir. Günümüzde heterojen çoklu işlem de yapılır: yanda GPU'lar (grafik işlem birimleri) özel işler için, CPU sıradan standart işler için kullanılır.

Burada ele alınan çok işlemcili çizelgeleme, bütün işlemcilerin eşdeğer olduğu homojen durumdur (ekrandan, 01:50:00).

### 15.3 Asimetrik çoklu işlem

Homojen işlemcilerde iki seçenek vardır: asimetrik ve simetrik. Asimetrik yapıda işlemcilere farklı görevler verilir: bir işlemci kararları verir (slayta göre sistem veri yapılarına yalnız o erişir, böylece veri paylaşımı ihtiyacı azalır), diğerleri alınan kararlara göre işleri yerine getirir. Bu yapıya özgün literatürde "master–slave" denir; bu kavram tarihsel ve sosyolojik olarak çağrışımı kötü olduğu için artık kullanılmıyor, ama eski literatürde bu adla geçer. Daha sonra karar veren işlemci dışındakiler "worker processor" (işçi işlemci) diye adlandırıldı.

Bu yapının en önemli sorunları:

- Karar veren işlemci aşırı yüklendiğinde (kullanımının %100'ün üzerine çıkması gerektiğinde) karar verme süreleri uzar, kuyruk oluşur ve worker işlemciler boşta beklemeye başlar.
- Bir arıza karar veren işlemciyi etkilerse, kenarda yedek olarak devreye girebilecek bir sürü işlemci olmasına rağmen onlar boşta kalır.

Bu yüzden bir süre denenmiş ve ticari sistemlerde kullanılmış olmasına rağmen asimetrik çoklu işlem bugün genel olarak kullanılmaz. Diğer hoca, bunun bütün dünyayı bağlayan bir kural olmadığını ekledi: özel tasarımlarda böyle yapılar yine kullanılabilir; "genel olarak kullanmıyoruz" diye anlaşılmalıdır.

### 15.4 Simetrik çoklu işlem (SMP)

Genel olarak kullanılan yapı simetrik çoklu işlemdir (SMP). Bütün işlemciler eşdeğer (homojen) ve çizelgeleme, dispatching, proses çalıştırma, trap çalıştırma ve I/O gerçekleştirme açısından aynı değerdedir; birinin diğerine göre özellik ya da öncelik farkı yoktur. Slayta göre her işlemci kendi çizelgelemesini yapar; bütün prosesler ortak bir ready queue'da olabilir ya da her işlemcinin kendi özel ready queue'su olabilir. Günümüzde en yaygın yapı budur.

İşlemciler doğal olarak numaralandırılır: 6 çekirdek varsa 0'dan 5'e, 12 çekirdek varsa 0'dan 11'e. Hocanın anlatımına göre bazı senkronizasyon sorunlarını basitleştirmek ve çözülebilir hale getirmek için bu numaralar donanım seviyesinde öncelik de gösterir; genel yaklaşımda numarası düşük olan işlemcinin donanım önceliği yüksektir.

> **Hocanın vurgusu:** Senkronizasyon anlatılırken işlemci numaralarının donanım önceliği anlamına geldiğini hatırlayın.

## 16. Processor Affinity

Homojen işlemcilerle SMP yapılıyor olsa bile çözülmesi gereken önemli bir sorun vardır: **processor affinity** (işlemci yakınlığı/aşinalığı).

Hocanın günlük hayattan benzetmesi: bölümde iki sekreter olsun; ikisi de birer işlemcidir ve öğrencilerden gelen dilekçe, istek ve soruları karşılar. Bir sorununuz için birinci sekretere gidip durumu anlatıyorsunuz; size şu belgeleri hazırlamanızı, şu eksikleri gidermenizi söylüyor. Siz eksikleri tamamlarken o başkalarıyla ilgileniyor. Geri döndüğünüzde birinci sekreter başka birine yardım ediyor, ikinci sekreter boşta; ona "belgelerimi getirdim" diyorsunuz. Doğal olarak "hangi belgeler, ne belgesi, niçin?" diye soruyor ve bütün olayı en baştan anlatmanız gerekiyor; arada bir gecikme oluşuyor.

Aynı durum işlemci değiştirildiğinde de geçerlidir. Donanım ve mimari haftalarında anlatıldığı gibi her işlemcinin kendi yerel önbelleği (cache) vardır; bellek hiyerarşisinde erişimleri hızlandırmak için bellekten yapılan erişimler işlemcinin önbelleğinde ara bellek olarak tutulur. Proses bir işlemcide çalışırken aralarında bir aşinalık oluşur: o işlemcinin önbelleği o prosesin verileriyle dolar. Proses başka bir işlemciye götürüldüğünde o işlemcinin önbelleğinde prosesle ilgili veri yoktur; birbirlerini tanımazlar ve zaman geçmesi gerekir.

Bunu hızlandırmak için donanımsal yöntemler vardır: daha önce konuşulduğu gibi işlemci üzerinde seviye 1 ve seviye 2 önbellekler, birden fazla çekirdeğin paylaştığı seviye 3 önbellek, hatta soketler arasında seviye 4 önbellek. Ama bunların sağlayacağı avantajdan çok daha büyüğü, prosesi hangi işlemciden aldıysanız tekrar aynı işlemciye yerleştirmektir; tabii kabul edilebilir bir zaman dilimi içinde. Aradan çok zaman geçerse işlemcinin önbelleği sınırlı olduğu ve araya başka prosesler girdiği için önbellekte o prosese ait bilgi kalmaz; bu da ikinci kriterdir.

Çok işlemcili çizelgelemede hedef, bir prosesi mümkünse kabul edilebilir zaman sınırları içinde hangi işlemciden aldıysak tekrar o işlemcide çalıştırmaktır. Buna processor affinity denir. İki yöntemi vardır:

- **Hard affinity:** işletim sisteminde buna ilişkin bir mekanizma vardır; örneğin "şu numaralı proses 3 numaralı işlemcide çalışacak, istisnası yok" denir. İşlemci ile proses birbirine bağlanmış (atanmış) olur. Bu, çok yüksek performans ve çok hızlı yanıt gerektiren, gecikmeye tolerans gösterilemeyen durumlar için geçerli olabilir. Bir işlemci hard affinity ile bir prosese bağlandıysa buna dedication (atanmışlık) denir; "dedicated processor" kavramı buradan gelir. Ancak proses sayısı her zaman çekirdek sayısından çok çok fazla olduğu için bütün prosesleri bu şekilde bir işlemciye bağlamak mümkün değildir.
- **Soft affinity:** daha çok uygulanan yöntemdir ve kendi içinde seviyeleri vardır:
  1. Prosesi hangi işlemciden aldıysan o işlemciye geri ver.
  2. Olmuyorsa o işlemciyle aynı soketteki başka bir çekirdeğe ver.
  3. Olmuyorsa o işlemciyle en hızlı haberleşebilen soketteki bir işlemciye ver.
  4. Bunlar da olmuyorsa ya da donanımda böyle bir yapı yoksa boştaki herhangi bir işlemciye ver.

Son adımın nedeni, aksi halde işlemcinin boşta, prosesin beklemede kalmasıdır; "en kötü karar kararsızlıktan iyidir" mantığı geçerlidir.

Slaytta ayrıca affinity'nin bir çeşidi olarak "processor sets" (işlemci kümeleri) adı geçer; derste ayrıca anlatılmadı (ekrandan, 02:00:00).

## 17. NUMA

Processor affinity yalnız önbellek erişimi açısından geçerli değildir. Son dönemde işlemci sayısı ve buna bağlı olarak sistemlerdeki bellek boyutu çok arttı; terabayt sıradanlaştı, petabayta doğru giden yapılar var. Bu durumda bir işlemcinin belleğin tamamını baştan sona adreslemesini beklemek ve tasarımı buna göre yapmak çok etkili değildir. Bunun yerine bellek fiziksel olarak parçalara ayrılır. Örneğin 1 TB bellek 256 GB'lık dört parça olarak düşünülür ve her 256 GB'lık parça dört çekirdekli bir işlemciye verilir.

Bu durumda işlemci kendisine atanmış parçaya en yüksek hızla, başka işlemciye atanmış parçaya daha yavaş erişir: 0 numaralı işlemci 0 numaralı bellek bloğuna en yüksek hızla erişirken 1 numaralı bloğa daha yavaş erişir, çünkü 1 numaralı bloğa en yüksek hızla 1 numaralı işlemci erişir. Böyle bir yapı yönetimi kolaylaştırır ama eşit olmayan erişim hızlarına yol açar: bir tarafta hızlı erişim (fast access), diğer tarafta yavaş erişim (slow access). Bu mimarinin adı **NUMA**'dır (non-uniform memory access): zamansal olarak eşit dağılıma sahip olmayan bellek erişimi. Slayttaki şemada iki CPU–bellek çifti vardır; her CPU kendi belleğine hızlı, diğer CPU'nun belleğine çapraz ve yavaş erişir. Slayta göre bellek yerleştirme algoritmaları da affinity'yi dikkate alabilir (ekrandan, 02:05:00).

**Soru:** İşlemci hızları aynıyken neden RAM bloklarına erişim hızları farklı?

**Cevap:** Hocanın anlatımına göre 0 numaralı bellek bloğuna en hızlı 0 numaralı, 1 numaralı bloğa en hızlı 1 numaralı işlemci erişir. 0 ve 1 numaralı işlemciler aynı anda 1 numaralı bloğa erişmek isterse 1'e öncelik verilir, 0 bekler; 0 numaralı bloğa ikisi aynı anda erişmek isterse 0'a öncelik verilir, 1 bekler. Sonuçta kendine ait olmayan bloğa çapraz erişen CPU her zaman ikinci ya da üçüncü sırada kalır. Diğer hoca ekledi: yapı çok büyük olduğu için tek bir işlemcinin her şeyi adreslemesine gerek yoktur; bellek parçalara bölünüp her parça bir CPU'ya ayrılır. Bunun dışında daha fazla bellek gerektiği için ya da proses başka bir işlemciye taşındığı (migrate) için uzak belleğe erişim olursa bu dolaylı bir yol olur ve yavaştır.

Ayrı sistemler de özel bellekten belleğe (memory-to-memory) bağlantılarla birbirine bağlanabilir. InfiniBand bunlardan biridir: iki bağımsız sunucu fiziksel olarak ayrı kasalardadır, ama arkalarında çok yüksek hızlı özel portlar vardır. Bu hızlar genelde saniyede giga-işlem (giga transactions per second) cinsinden verilir, çünkü belleğe yapılan işlemler okuma ve güncelleme gibi transaction'lardır. Çok yüksek ölçekli sistemlerde birden fazla yol üzerinden bağlantı kurulur; ama ne olursa olsun yerel erişim hızı her zaman çok daha yüksektir, çünkü araya başka bir denetim ve başka bir veri yolu girer.

> **Ek bilgi (derste anlatılmadı):** NUMA'da uzak belleğe erişimin yavaş olmasının temel nedeni büyük olasılıkla fiziksel yapıdır: uzak bellek, işlemcinin kendi bellek denetleyicisi yerine işlemciler arası bağlantı (interconnect) üzerinden, diğer işlemcinin bellek denetleyicisi aracılığıyla erişilir. Bu ek yol gecikmeyi artırır. Derste anlatılan aynı anda erişimde öncelik verilmesi, bu gecikmenin üzerine eklenen bir etkidir.

## Örnek Sorular

**Soru 1** (ekrandan, 00:35:00): Burst süreleri $P_1 = 24$, $P_2 = 3$, $P_3 = 3$ olan prosesler $P_1, P_2, P_3$ sırasıyla geliyor. FCFS ile Gantt şemasını çizin ve ortalama bekleme süresini bulun. Prosesler $P_2, P_3, P_1$ sırasıyla gelseydi sonuç ne olurdu?

**Çözüm:** $P_1$ [0–24], $P_2$ [24–27], $P_3$ [27–30]. Beklemeler 0, 24, 27; ortalama $(0+24+27)/3 = 17$. Sıra $P_2, P_3, P_1$ olursa $P_2$ [0–3], $P_3$ [3–6], $P_1$ [6–30]; beklemeler $P_1 = 6$, $P_2 = 0$, $P_3 = 3$, ortalama 3.

**Soru 2** (ekrandan, 00:45:00): Hepsi $t=0$'da hazır olan $P_1 = 6$, $P_2 = 8$, $P_3 = 7$, $P_4 = 3$ prosesleri için SJF Gantt şemasını çizin ve ortalama bekleme süresini bulun.

**Çözüm:** $P_4$ [0–3], $P_1$ [3–9], $P_3$ [9–16], $P_2$ [16–24]. Ortalama bekleme $(3 + 16 + 9 + 0)/4 = 7$.

**Soru 3** (ekrandan, 00:50:00): Geliş zamanları ve burst süreleri $P_1$ (0, 8), $P_2$ (1, 4), $P_3$ (2, 9), $P_4$ (3, 5) olan prosesler için preemptive SJF (SRTF) Gantt şemasını çizin ve ortalama bekleme süresini bulun.

**Çözüm:** $P_1$ [0–1], $P_2$ [1–5], $P_4$ [5–10], $P_1$ [10–17], $P_3$ [17–26]. Ortalama bekleme $[(10-1)+(1-1)+(17-2)+(5-3)]/4 = 26/4 = 6{,}5$ ms.

**Soru 4** (ekrandan, 01:10:00): Burst/öncelik değerleri $P_1$ (10, 3), $P_2$ (1, 1), $P_3$ (2, 4), $P_4$ (1, 5), $P_5$ (5, 2) olan, hepsi $t=0$'da hazır prosesler için (1 en yüksek öncelik) öncelikli çizelgeleme Gantt şemasını çizin ve ortalama bekleme süresini bulun.

**Çözüm:** $P_2$ [0–1], $P_5$ [1–6], $P_1$ [6–16], $P_3$ [16–18], $P_4$ [18–19]. Beklemeler 6, 0, 16, 18, 1; ortalama $41/5 = 8{,}2$ ms.

**Soru 5** (derste sözlü, 01:17:12): Soru 1'deki prosesler aynı sırayla gelirse Round Robin ile $q = 4$ için çizelge nasıl olur?

**Çözüm:** $P_1$ [0–4], $P_2$ [4–7] (quantum dolmadan biter, CPU boş bekletilmez), $P_3$ [7–10], ardından yalnız kalan $P_1$ 4'er birimlik dilimlerle [10–30] çalışır.

> **Çözüm (derste verilmedi):** Bekleme süreleri $P_1 = 10 - 4 = 6$, $P_2 = 4$, $P_3 = 7$; ortalama $17/3 \approx 5{,}67$ (python ile kontrol edildi). FCFS'deki 17'ye göre çok daha düşüktür.

**Soru 6** (ekrandan, 01:20:00): Süresi 10 birim olan bir proses için quantum 12, 6 ve 1 seçilirse kaç context switch yapılır?

**Çözüm:** $q = 12$ → 0, $q = 6$ → 1, $q = 1$ → 9 context switch.

**Soru 7** (derste sözlü, 01:24:23): Quantum dolduğunda context switch yapmadan önce başka proses olup olmadığı kontrol edilip ona göre karar verilse olmaz mı?

**Çözüm:** Kontrolü zaten scheduler yapar, ama scheduler'ın çalışabilmesi için timer kesmesiyle çalışan prosesin durdurulması ve scheduler'ın aynı CPU'da çalışması gerekir. "Başka kimse yok, devam et" kararı verildiğinde bile prosesin durumu kaydedilmiş ve geçiş yapılmıştır; scheduler ayrı bir işlemcide çalışmaz (bkz. 11.6).

**Soru 8** (derste sözlü, 02:03:51): NUMA'da işlemci hızları aynıyken neden bellek bloklarına erişim hızları farklıdır?

**Çözüm:** Her bellek bloğuna en yüksek hızla ona atanmış işlemci erişir; çapraz erişimde diğer işlemci ikinci sırada kalır ve erişim dolaylı bir yoldan geçer. Ayrıntı 17. bölümdedir.

## Dersin Toparlaması

Bu derste CPU çizelgelemenin temeli kuruldu. Proseslerin CPU ve I/O burst'leri arasında gidip geldiği, short-term scheduler'ın ready queue'dan seçim yaptığı ve dispatcher'ın seçilen prosese CPU'yu verdiği görüldü. Çizelgelemenin hangi anlarda yapıldığı preemptive ve nonpreemptive ayrımını belirler. Algoritmalar CPU utilization, throughput, turnaround, waiting ve response time kriterleriyle değerlendirildi. FCFS'nin geliş sırasına duyarlılığı ve convoy effect'i, SJF'nin optimal ama burst tahminine muhtaç olması (üstel ortalama), SRTF'nin preemptive yapısı, öncelikli çizelgelemede starvation ve aging, Round Robin'de quantum seçiminin context switch ve turnaround time üzerindeki etkisi örneklerle incelendi. Çok seviyeli kuyruk ve geri beslemeli kuyruk farklı karakterdeki proseslerin birlikte yönetimini sağlar; çizelgeleyicinin karmaşıklığı ise sınırlı tutulmalıdır.

Ardından çizelgelemenin thread'lere uzanışı (PCS ve SCS, Pthreads'te scope) ve çok işlemcili sistemler (asimetrik ve simetrik çoklu işlem, processor affinity, NUMA) ele alındı. Kalan slaytlar (işletim sistemi örnekleri ve algoritma değerlendirme) sonraki derste tamamlanacak, ardından senkronizasyon konusuna geçilecektir. Bu derste birkaç kez işaret edilen paylaşılan veri sorunları, starvation ve işlemci numaralarına göre donanım önceliği, senkronizasyon konusunda yeniden karşımıza çıkacaktır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
