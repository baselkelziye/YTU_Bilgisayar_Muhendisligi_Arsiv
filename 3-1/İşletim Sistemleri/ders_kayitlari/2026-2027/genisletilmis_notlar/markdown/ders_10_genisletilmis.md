# Ders 10 Genişletilmiş Notu: Öncelikli ve Gerçek Zamanlı CPU Zamanlama (RM, EDF, DM, LLF) ve Kilitlenmeye Giriş

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. CPU Zamanlama Algoritmalarının Tekrarı
- 2. Çok Seviyeli Kuyruklar
- 3. Thread Zamanlama
- 4. Çok İşlemcili Zamanlama
- 5. Gerçek Zamanlı Sistemler ve Gecikme
- 6. Periyodik Görev Modeli ve CPU Kullanımı
- 7. Gerçek Zamanlı Zamanlama Algoritmaları
- 8. Öncelik Terslenmesi ve Öncelik Kalıtımı
- 9. İşletim Sistemi Örnekleri
- 10. Algoritma Değerlendirme
- 11. Kilitlenmeye (Deadlock) Kısa Giriş
- Örnek Sorular
- Dersin Toparlaması

## 1. CPU Zamanlama Algoritmalarının Tekrarı

Ders, önceki haftada kalınan CPU zamanlama (CPU scheduling) konusundan devam etti. İlk yarım saat kitabın (Silberschatz, *Operating System Concepts*) 6. bölüm slaytları üzerinden önceki algoritmaların kısa tekrarıyla geçti.

### 1.1 Sonraki CPU patlamasının tahmini

Shortest Job First (SJF), patlama süreleri doğru bilinirse en küçük ortalama bekleme süresini veren optimal algoritmadır. Tek sorun, bir prosesin bir sonraki CPU patlamasının (burst) ne kadar süreceğinin bilinmemesidir. Bunu her seferinde kullanıcıya sormak da mümkün değildir; bu yüzden tahmin yapılır. Tahmin, son gerçekleşen patlama ile önceki tahminin ağırlıklı ortalamasıdır:

$$\tau_{n+1} = \alpha\, t_n + (1-\alpha)\,\tau_n, \qquad 0 \le \alpha \le 1$$

Burada $t_n$ $n$. gerçekleşen patlama, $\tau_n$ ise onun için yapılmış tahmindir. $\alpha = 1/2$ alınırsa yeni tahmin iki değerin düz ortalaması olur. Formül, $\tau_n$ yerine önceki terimler yazılarak açılırsa eski tahminlerin ağırlığının üstel olarak azaldığı görülür; bu yüzden yönteme **üstel ortalama (exponential averaging)** denir.

Ekrandaki örnekte $\alpha = 1/2$ ve $\tau_0 = 10$'dur (ekrandan, 00:04:00):

| | | | | | | | | |
|---|---|---|---|---|---|---|---|---|
| CPU patlaması ($t_i$) | | 6 | 4 | 6 | 4 | 13 | 13 | 13 |
| Tahmin ($\tau_i$) | 10 | 8 | 6 | 6 | 5 | 9 | 11 | 12 |

İlk tahmin 10, gerçekleşen 6 olduğunda sonraki tahmin $(10+6)/2 = 8$; gerçekleşen 4 olduğunda $(8+4)/2 = 6$ olur ve bu böyle devam eder (python ile doğrulandı).

### 1.2 Shortest-Remaining-Time-First (SRTF)

SJF'nin kesintili (preemptive) hâline **Shortest-Remaining-Time-First** denir. Burada bir sonraki iş süresine değil, her $t$ anında proseslerin **kalan** CPU süresine bakılır.

> **Hocanın vurgusu:** Algoritmaların adlarını ve baş harflerini (SRTF gibi kısaltmaları) bilmek gerekir; sınavlarda genellikle bu kısaltmalarla soruluyor.

Örnek (ekrandan, 00:05:00):

| Proses | Varış zamanı | Patlama süresi |
|---|---|---|
| P1 | 0 | 8 |
| P2 | 1 | 4 |
| P3 | 2 | 9 |
| P4 | 3 | 5 |

Çözüm adım adım:

- $t = 0$: Yalnız P1 vardır, çalışır.
- $t = 1$: P2 gelir. P1'in kalan süresi 7, P2'ninki 4'tür; P2 daha kısa olduğu için P1 kesilir, P2 çalışır.
- $t = 2$: P3 gelir (9). P2'nin kalan süresi 3'tür; P2 devam eder.
- $t = 3$: P4 gelir (5). P2'nin kalan süresi 2'dir; P2 devam eder ve 5'te biter.
- $t = 5$: Kalanlar P1 (7), P3 (9), P4 (5); en kısası P4'tür, 5–10 arasında çalışır. Başka gelen iş olmadığı için sonra P1 (10–17), en son P3 (17–26) çalışır.

```text
| P1 | P2 | P4 | P1 | P3 |
0    1    5    10   17   26
```

Ortalama bekleme süresi: $[(10-1) + (1-1) + (17-2) + (5-3)]/4 = 26/4 = 6{,}5$ ms.

### 1.3 Öncelikli zamanlama (priority scheduling)

Kalan çalışma süresi aslında proseslere bir öncelik vermektedir; bu anlamda SJF de bir öncelikli zamanlamadır. **Öncelikli zamanlamada** ise her prosese ayrıca bir öncelik numarası atanır ve CPU en yüksek öncelikli prosese verilir. Kesintili ya da kesintisiz uygulanabilir ve günümüz işletim sistemlerinde kullanılır.

Bu algoritmanın doğurduğu temel sorun **açlıktır (starvation)**: düşük öncelikli bir proses hiçbir zaman CPU alamayabilir. Hoca, tarihte bir bilgisayar kapatılmaya çalışılırken arka planda hâlâ CPU alamamış bir prosesin bulunduğunun görüldüğü bir olaydan söz etti. Çözüm **yaşlandırmadır (aging)**: CPU alamayan prosesin önceliği zamanla ya da geçici olarak artırılır.

Örnekte beş proses de $t = 0$'da hazır kuyruğuna gelmiş kabul edilir ve küçük sayı yüksek öncelik demektir (ekrandan, 00:09:00):

| Proses | Patlama süresi | Öncelik |
|---|---|---|
| P1 | 10 | 3 |
| P2 | 1 | 1 |
| P3 | 2 | 4 |
| P4 | 1 | 5 |
| P5 | 5 | 2 |

```text
| P2 | P5 | P1 | P3 | P4 |
0    1    6    16   18   19
```

Bekleme süreleri P2 = 0, P5 = 1, P1 = 6, P3 = 16, P4 = 18; ortalama $41/5 = 8{,}2$ ms (ara adım eklendi; python ile doğrulandı).

Varış zamanları da işin içine girerse, her an o ana kadar gelmiş olanlar arasından en yüksek öncelikli olan seçilir. Bu örnek kesintisiz olduğu için ortalama bekleme süresi biraz yüksek çıkabilir.

### 1.4 Round Robin (RR)

Round Robin'de her prosese eşit bir zaman dilimi (**time quantum**, $q$) verilir; her proses CPU'yu bu süre kadar kullanıp bırakmak zorundadır.

- $q$ çok büyük seçilirse algoritma FIFO (FCFS) mantığına döner.
- $q$ çok küçük seçilirse iş yapılamadan sürekli bağlam değişimi (context switch) yapılır.
- $q$, bağlam değişim süresinden belirgin biçimde büyük seçilmelidir. Hoca örnek olarak bağlam değişimi 100 ms sürüyorsa $q$'nun 1000 ms (1 s) gibi seçilebileceğini söyledi.

Örnek $q = 4$, üç proses de aynı anda gelmiş, kuyruk sırası P1, P2, P3 (ekrandan, 00:12:00):

| Proses | Patlama süresi |
|---|---|
| P1 | 24 |
| P2 | 3 |
| P3 | 3 |

```text
| P1 | P2 | P3 | P1 | P1 | P1 | P1 | P1 |
0    4    7    10   14   18   22   26   30
```

P1 4 birim çalışır ve zaman aşımı (timeout) ile CPU'dan çıkarılıp kuyruğun sonuna gider (proses durum diyagramındaki timeout geçişi). P2'nin işi 3 birimdir, 7'de biter ve kuyruğa dönmez. P3 de 10'da biter. Sonra yalnız P1 kalır ve 4'er birimlik dilimlerle 30'a kadar çalışır.

- P1: 4'te çıkar, 10'da yeniden başlar; 6 birim bekler.
- P2: 4 birim bekler.
- P3: 7 birim bekler.
- Ortalama: $17/3 \approx 5{,}67$.

RR tipik olarak SJF'den daha yüksek ortalama dönüş süresi, ama daha iyi yanıt süresi verir. En önemli üstünlüğü, önceliği ne olursa olsun her prosesin er geç CPU'ya ulaşacağını garanti etmesidir.

Zaman diliminin bağlam değişimi sayısına etkisi: patlaması 10 birim olan bir proses için $q = 1$ seçilirse 9 bağlam değişimi gerekir; bu kötüdür. Bölümün başındaki histogramda proseslerin çoğunun CPU patlamasının kısa (yaklaşık 2 ms civarı) olduğu görülmüştü; $q$ buna uygun seçilmelidir. Ortalama dönüş süresinin $q = 1, 2, \dots, 6$ için değiştiğini gösteren grafikte de görüldüğü gibi $q$'yu çok artırmak ya da çok azaltmak çözüm değildir; en doğrusu proseslerin ortalama ne kadar patlama gerektirdiğine göre seçmektir.

## 2. Çok Seviyeli Kuyruklar

### 2.1 Çok seviyeli kuyruk (multilevel queue)

Şimdiye kadarki algoritmalar tek işlemci, tek kuyruk ve tek bakış açısıyla planlama yapar. Tek bir algoritmayla planlama yapıldığında bir şey kazanılırken başka bir şeyden feragat edilir. Bunun yerine hazır kuyruğu (ready queue) farklı seviyelerde kuyruklara bölünür:

- Ön plan (foreground), etkileşimli prosesler: RR ile; her proses belli bir süre CPU'ya mutlaka sahip olur.
- Arka plan (background), toplu (batch) prosesler: FCFS ile.

Kitaptaki örnekte iki kuyruk vardır, ama 5 ya da 20 kuyruk da olabilir. Kuyruklar arasında da zamanlama gerekir: **sabit öncelikli zamanlama (fixed priority scheduling)** ya da her kuyruğa CPU'nun belli bir payını veren **zaman dilimi (time slice)** yaklaşımı kullanılabilir. Kitabın öncelik sırasıyla verdiği örnekte en üstte en çok CPU'ya ihtiyaç duyan sistem prosesleri, en altta ise (işin şakasına vurularak) öğrenci prosesleri vardır.

Dezavantajı: bir proses başlangıçta bir kuyruğa atanırsa hep orada kalır. Bu, zamanla yavaşlamalara, açlığa, hatta iş birliği (collaboration) yapan proseslerde yanlış planlamadan kaynaklı kilitlenmeye kadar varan sorunlara yol açabilir.

### 2.2 Çok seviyeli geri beslemeli kuyruk (MLFQ)

Bu sorunu gidermek için çok seviyeli kuyruk, **çok seviyeli geri beslemeli kuyruğa (multilevel feedback queue)** dönüştürülür. Prosesler yine gereksinimlerine göre kuyruklara atanır, ama bir kuyrukta sonsuza kadar kalmazlar; gerekirse başka kuyruğa aktarılırlar. Daha fazla CPU'ya ihtiyacı olan proses yükseltilebilir (upgrade), gereğinden fazla CPU verilmiş proses alçaltılabilir (demotion).

> **Hocanın vurgusu:** MLFQ kendi kendine çalışan bir mekanizma değildir; işletim sisteminin içindeki bir mekanizmadır. Zamanlayıcı da bir prosestir, algoritmik bir karmaşıklığı vardır ve zaman zaman kendisinin de CPU'yu kullanması gerekir. Dışarıdan gözlemleyip bedava zamanlama yapan bir yapı değildir.

Örnek (ekrandan, 00:20:00):

- Q0: RR, zaman dilimi 8 ms
- Q1: RR, zaman dilimi 16 ms
- Q2: FCFS

```text
yeni iş --> [Q0: quantum = 8 ] --bitmezse--> [Q1: quantum = 16] --bitmezse--> [Q2: FCFS]
```

Yeni bir iş Q0'a girer. CPU'yu aldığında 8 ms çalışır; bitiremezse Q1'e taşınır. Q1'de 16 ms daha alır; yine bitiremezse kesilip Q2'ye (FCFS) aktarılır.

> **Ders sonrası not:** Hoca, slaytta Q0 için "served FCFS" yazmasını bir hata olarak yorumladı. Slayttaki ifade büyük olasılıkla kuyruktaki işlerin geliş sırasıyla (FCFS sırasıyla) ele alındığını, her işin de 8 ms'lik dilim aldığını anlatmaktadır; bu, Q0'ın RR olmasıyla çelişmez.

## 3. Thread Zamanlama

Modern uygulamalar çok thread'lidir; her prosesin kendi içinde birden çok yürütme akışı (execution flow) vardır, bu yüzden thread'lerin de zamanlanması gerekir. Thread zamanlama birçok durumda proses zamanlamasına çok benzer, hatta aynıdır.

- **Process contention scope (PCS):** Many-to-one ve many-to-many modellerinde thread kütüphanesi, kullanıcı seviyesi thread'leri hafif proseslere (lightweight process, LWP) yerleştirir. Burada yarış, aynı prosesin thread'leri arasındadır.
- **System contention scope (SCS):** Çekirdek thread'lerinin CPU için sistemdeki tüm thread'lerle yarışmasıdır. One-to-one modelde yalnız bu kullanılır. Çekirdekte 10 proses kendi aralarında nasıl zamanlanıyorsa, 10 çekirdek thread'i de öyle zamanlanır.

POSIX Pthreads'te bu kapsamlar `PTHREAD_SCOPE_PROCESS` ve `PTHREAD_SCOPE_SYSTEM` bayraklarıyla belirtilir. Kitaptaki örnek kod 5 thread oluşturur ve oluşturulan thread'lerin kapsam bilgisini gösterir.

## 4. Çok İşlemcili Zamanlama

### 4.1 Asimetrik ve simetrik çok işlemcilik

Birden fazla işlemci olduğunda zamanlama daha karmaşıktır. Burada bir çok işlemcinin içindeki **homojen işlemciler** ele alınır (ekrandan, 00:25:00).

- **Asimetrik çok işlemcilik (asymmetric multiprocessing):** Sistem veri yapılarına yalnız bir işlemci erişir; her işlemcinin belirli bir görevi vardır ve atanan işi yapar. Veri paylaşımı ihtiyacı azalır.
- **Simetrik çok işlemcilik (SMP):** Her işlemci kendi zamanlamasını yapar (self-scheduling); prosesler ortak bir hazır kuyruğunda ya da her işlemcinin kendi kuyruğunda olabilir. Her işlemci her işi (çekirdekteki ya da kullanıcıdaki) yapabilir. Günümüzde en yaygın olanıdır; Windows ve Unix sistemleri de bu mantıkla çalışır.

SMP'de bir P0 prosesi bir kez CPU 0'da, sonraki zamanlamada CPU 1'de çalışabilir. Bu, **önbellek tutarlılığı (cache coherence)** sorununu doğurur. Bu sorun asimetrik yapıda yoktur, simetrik yapıda vardır ve çözülmesi gerekir.

### 4.2 İşlemci yakınlığı (processor affinity)

Affinity yakınlık, ilgililik demektir. Hoca konuya afin fonksiyonla bir benzetme yaparak girdi: $ax$ doğrusal (linear) bir fonksiyondur, $ax + b$ ise hem eğim hem öteleme bilgisi taşıyan afin bir fonksiyondur.

İşlemci yakınlığı, prosesin üzerinde çalıştığı işlemciye bağlı kalmasıdır. İşlemci kullanılmadığı zamanlarda bellek ya da G/Ç işlemi yapılır ve bellek okuma/yazma beklemesi bir darboğazdır. Bir CPU'nun hep aynı bellek bölgelerine erişmesi bu süreci hızlandırır; bu fikir **NUMA (non-uniform memory access)** yapısıyla ilişkilidir.

- **Hard affinity:** Örneğin CPU 0 daima belirli bellek bölgelerinden okuma/yazma yapar; proses o işlemciden ayrılmaz.
- **Soft affinity:** İşletim sistemi prosesi aynı işlemcide tutmaya çalışır, ama gerekirse proses başka işlemciye (ve başka bellek bölgesine) geçebilir.

Hoca, slayttaki görselde bellek bölgelerinin ayrı ayrı çizilmesinin yalnız erişim bölgelerini göstermek için olduğunu, bilgisayarda fiziksel olarak tek bir RAM bulunduğunu belirtti.

### 4.3 Yük dengeleme (load balancing)

SMP'de her prosesin her işlemciye atanabilmesi başka bir sorun da doğurur: zamanla bir CPU boşta kalırken diğerine fazla yük binebilir. Bunun için iki yaklaşım vardır (bunlar algoritma değil, yaklaşımdır):

- **Push migration:** Bir işlemci çok yüklenmiş, diğeri boştaysa, yüklü işlemcinin kuyruğundaki iş boş işlemciye itilir. Bu da bir planlama ve maliyet gerektirir.
- **Pull migration:** Boş kalan işlemci "ben boştayım" diyerek meşgul işlemcilerden kendine iş çeker (kitaplardaki ifadeyle çalışkan, "hamarat" işlemci).

### 4.4 Çok çekirdekli işlemciler

Çok çekirdekli işlemciler bir yongada daha fazla işlem birimi sunar; donanım olarak daha ucuz ve daha az güç tüketen bir çözümdür. Çok işlemcili, çok çekirdekli ve çok thread'li bir dünyada zamanlama algoritmalarının buna uygun çalışması gerekir.

Tek thread çalışan bir çekirdek ya hesaplama yapar ya da bellekte okuma/yazma bekler (**memory stall**). Birden fazla thread çalıştırıldığında, bir thread'in bellek beklemesi sırasında çekirdek başka bir thread'e tahsis edilir; ideal durumda çekirdek boşta kalmaz.

## 5. Gerçek Zamanlı Sistemler ve Gecikme

Dersin bu bölümünde hoca, kitabın slaytlarındaki görsellerin bu konuda soyut kaldığını belirterek yapay zekâ desteğiyle hazırladığı bir HTML sunumuna geçti; anlatımın geri kalanı bu sunum üzerinden yapıldı.

### 5.1 Gerçek zamanlı sistem nedir?

Şimdiye kadar anlatılanlar kişisel bilgisayar ya da mobil cihaz gibi sistemlerdeki zamanlamaydı. Buralarda kullanıcı prosesleri periyodik değildir; örneğin bir video konferans uygulaması CPU'yu düzensiz aralıklarla kullanır ve bırakır.

Gerçek zamanlı bir sistemde doğruluk yalnız sonucun **değerine** değil, sonucun **ne zaman** üretildiğine de bağlıdır (ekrandan, 00:47:00). Gerçek zamanlı bir kod bloğu (basit bir C fonksiyonu olabilir) çalışması geciktirilemeyen ve belli periyotlarla kendini tekrarlayan bir koddur. Örneğin bir sıcaklık denetleyicisi her 50 ms'de bir sıcaklığı kontrol eder ve sıcaklık düştüyse dengeleme yapar. Gerçek dünyanın içindesiniz; olayın periyodik olarak gerçekleştiğinin farkında olmalı ve ona çok gecikmeden yanıt vermelisiniz.

| Özellik | Soft RT | Hard RT |
|---|---|---|
| Son teslim kaçarsa | Kalite düşer | Sistem hatası / felaket |
| Garanti | Yok (en iyi çaba) | Matematiksel kanıt gerekir |
| Ön koşul | Öncelikli, kesilebilir çekirdek | Kabul denetimi (admission control) + zamanlama analizi |

(ekrandan, 00:47:00)

- **Soft real-time:** Kritik gerçek zamanlı prosese öncelik verilir, ama son teslimi kaçırmayacağının garantisi yoktur. Video oynatma, çok oyunculu oyun, ses akışı gibi; bir kare geç kalırsa kalite düşer, sistem çökmez. Windows, Linux, macOS gibi genel amaçlı sistemlerde karşımıza çıkar. Bunlar oyun ya da etkileşimli proseslerden daha kritiktir, ama "işin sonunda ölüm yoktur".
- **Hard real-time:** Görev son teslimine kadar mutlaka tamamlanmalıdır; geç hizmet, hizmetin hiç verilmemesi demektir. Hava yastığı, ABS fren, uçuş kontrolü, kalp pili, endüstriyel robot gibi. Bir önceki haftanın konuk anlatıcısının da vurguladığı gibi, gecikme **deterministik** yönetilmelidir: bir istek geldiğinde bugün hızlıca yanıt verildiyse, istek periyodik olarak tekrar geldiğinde de aynı tutarlılıkla yanıt verilebilmelidir. Son teslim (deadline) kaçırılırsa uçak düşebilir, ölümcül sonuçlar olabilir.

Genel amaçlı işletim sistemleri hard real-time garantisi veremez; bu bölümdeki algoritmalar garanti verebilen yaklaşımlardır.

### 5.2 Interrupt latency ve dispatch latency

Bir görev çalışırken gerçek zamanlı bir gereklilik nedeniyle bir kesme (interrupt) gelir. Kesme servis rutini (ISR) de sonuçta bir fonksiyondur; C'de yazılan bir fonksiyondan farkı yoktur, yalnız adıyla doğrudan çağrılmaz, bir olay olduğunda oluşan sinyalle çalışır.

Olaydan sonra iki gecikme geçer (ekrandan, 00:48:00):

```text
Olay E oluşur -> Interrupt latency -> Kesme işleme (ISR) -> Dispatch latency: çatışma evresi -> Dispatch evresi -> Gerçek zamanlı görev çalışır (yanıt)
```

- **Interrupt latency:** Kesmenin CPU'ya ulaşmasından ISR'nin başlamasına kadar geçen süre. Binlerce kesme türü vardır; önce kesmenin türü belirlenir, çalışan komut tamamlanır, mevcut işlemin bağlamı kaydedilir. Kötü etken: çekirdeğin kesmeleri uzun süre kapalı tutması.
- **Dispatch latency:** Zamanlayıcının bir işlemi durdurup diğerini başlatması için gereken süre. İki evresi vardır:
  - **Çatışma (conflict) evresi:** Çekirdek modunda çalışan işlemin kesilmesi (preemption) ve düşük öncelikli işlemlerin tuttuğu, yüksek öncelikli işlemin ihtiyaç duyduğu kaynakların bırakılması.
  - **Dispatch evresi:** Yüksek öncelikli işlemin CPU'ya verilmesi.

Olaydan görevin yanıtına kadar geçen bu süreye **yanıt aralığı (response interval)** denir. Hard real-time için çekirdek **kesilebilir (preemptive)** olmalıdır; böylece dispatch latency küçük ve sınırlı kalır.

Önceki ölçütlerde (ortalama bekleme süresi vb.) olduğu gibi CPU yine boşta bırakılmayacak; bekleme, dönüş ve yanıt süreleri olabildiğince küçük olacak; buna ek olarak hard real-time sistemde hızlı yanıt verilip son teslim kaçırılmayacaktır.

**Sayısal örnek** (ekrandan, 00:48:00): interrupt latency 40 µs, ISR 60 µs, çatışma evresi 120 µs, dispatch 30 µs ise olaydan göreve kadar toplam gecikme:

$$40 + 60 + 120 + 30 = 250\ \mu s$$

Görevin son teslimi olaydan 1 ms sonraysa göreve kalan çalışma bütçesi $1000 - 250 = 750\ \mu s$'dir. Görev bu 750 µs içinde bitmezse son teslim kaçar; hard bir sistemde bu ciddi sorundur.

> **Ders sonrası not:** Hoca örneği anlatırken birimleri "ms" olarak, dispatch süresini de 100 olarak söyledi; ekrandaki değerler mikrosaniyedir ve dispatch 30 µs'dir. Toplam 250 µs ve kalan bütçe 750 µs bu değerlerle tutarlıdır.

## 6. Periyodik Görev Modeli ve CPU Kullanımı

Gerçek zamanlı sistemlerdeki işlemler genellikle periyodiktir; CPU'ya sabit aralıklarla tekrar tekrar ihtiyaç duyarlar. Önceki algoritmalardaki varış ve patlama süresine ek olarak iki bilgi daha gerekir (ekrandan, 00:52:00):

- $t$ (işlem süresi): Her çalışmada CPU'da gereken süre; daha önceki patlama süresidir (burst).
- $d$ (son teslim): İşin geldiği andan itibaren bitmesi gereken süre (deadline).
- $p$ (periyot): İki geliş arasındaki süre; hız (rate) $= 1/p$.

Mantıksal varsayım:

$$0 \le t \le d \le p$$

Periyot en büyüğüdür; son teslim ondan, işlem süresi de son teslimden kısadır. Kitaptaki varsayım $d = p$'dir: iş bir sonraki periyot başlamadan bitmelidir.

**CPU kullanımı (utilization):** $n$ gerçek zamanlı görev için

$$U = \sum_{i=1}^{n} \frac{t_i}{p_i}$$

$U > 1$ ise hiçbir algoritma bu kümeyi çizelgeleyemez.

Örnek: P1 için $p = 50, t = 20$ ise $20/50 = 0{,}40$; P2 için $p = 100, t = 35$ ise $35/100 = 0{,}35$. $U = 0{,}40 + 0{,}35 = 0{,}75$; CPU'nun %75'i kullanılır, %25'i boş kalır. P1 her 50 birimde bir gelip 20 birim çalışır, 30 birim boşluk bırakır.

**Kabul denetimi (admission control):** Bir işlem, işlem süresini ve son teslimini bildirir. Zamanlayıcı ya garanti verip işi kabul eder ya da garanti edemiyorsa reddeder. İyi bir gerçek zamanlı algoritma bu işlem süresi ve son teslim koşullarını sağlarken CPU'yu da verimli kullanır; ortalama bekleme ya da dönüş süresi tek başına ölçüt değildir.

Hoca tahtaya basit bir senaryo çizdi: $t = 0$'da yüksek öncelikli P1 gelir ve 20 birim çalışır (sonraki gelişi 50'de). 20'de P2 gelir ve hemen ardından çalışıp 55'te biter; P2'nin son teslimi 58 kabul edilirse ikisinin son teslimi de sağlanır, CPU boş bırakılmaz ve yanıt süresi iyidir. Ama gerçek hayat her zaman bu kadar kolay değildir.

## 7. Gerçek Zamanlı Zamanlama Algoritmaları

Hedefler yeniden: CPU kullanımı yüksek, ortalama bekleme ve dönüş süresi düşük, yanıt süresi düşük, birim zamanda iş çıkışı (throughput) yüksek olacak; hard real-time söz konusuysa son teslim kaçırılmayacak ve bu matematiksel olarak, deterministik biçimde garanti edilecek.

Öncelikler iki türlü atanabilir:

- **Statik öncelik:** Öncelik görev süresince sabittir. Rate-monotonic ve deadline-monotonic bu türdendir.
- **Dinamik öncelik:** İşin gelişimine göre öncelik değişir. Earliest deadline first ve least laxity first bu türdendir.

Hocanın aktardığına göre statik öncelikli yöntemlerle (özellikle rate-monotonic) CPU kullanımı deneysel olarak yaklaşık %69 ile %80 arasında tutulabilirken, dinamik öncelikli yöntemlerle %100'e kadar çıkılabilir.

### 7.1 Öncelik tabanlı (priority-based) zamanlama

Gerçek zamanlı işlemlere en yüksek öncelik verilir ve kesintili modda çalıştırılır. Bu, gerçek zamanlı ve gerçek zamanlı olmayan proseslerin bir arada bulunduğu (bugün Linux ve Windows'ta olduğu gibi) soft real-time durumu içindir: gerçek zamanlı bir işlem geldiğinde en yüksek önceliğe sahip olduğu için mevcut prosesi CPU'dan alabilir. Soft real-time ihtiyaçlarını karşılar, müzik dinleme ya da oyun gibi etkileşimi iyileştirir. Ancak son teslim için garanti yoktur, hard real-time sistemlerde iyi çalışmaz ve önceliklerin nasıl atanacağını söylemez.

**Önceliği yanlış vermenin bedeli** (ekrandan, 01:15:00): P1 ($p = 50, t = 20$), P2 ($p = 100, t = 35$); $U = 0{,}75$, CPU yeterlidir. Durum A'da P2'ye yüksek öncelik verilir (bunun bir kriteri yoktur, gelişigüzel verilmiştir). İkisi de $t = 0$'da gelir.

```text
Zaman:  0 ........ 35 ........ 50 ... 55 ........ 75 ...... 100 ........ 135 ...... 150
P2:     [   35   ]                                         [    35    ]
P1:                [   15    ][ 5 ] [    20    ]                         [   15    ]
                              ^ P1 (1. iş) son teslimi 50: kaçtı, 55'te biter
                                                                                    ^ P1 (3. iş) son teslimi 150: bitmedi
```

P2 0–35 arasında çalışır. P1 ancak 35'te başlayabilir, 50'ye kadar 15 birim yapar ve son teslimini kaçırır; kalan 5 birim 55'te biter, ikinci iş de 55–75 arasında çalışır. Hem son teslim kaçar hem de iş bir sonraki periyodun ucuna eklenir; $0 \le t \le d \le p$ koşulu sağlanmamış olur. Senaryo periyodik olarak tekrar eder (100'de P2 yine 35 birim çalışır, P1'in 3. işi 150'ye kadar bitmez). CPU kullanımının düşük olması tek başına yeterli değildir; **öncelik ataması belirleyicidir**. Bu yüzden RM ve EDF gibi sistemli yöntemler gerekir.

### 7.2 Rate-Monotonic Scheduling (RM)

Statik öncelikli, kesintili bir algoritmadır. Her göreve **periyodunun tersiyle orantılı** öncelik verilir. P1'in periyodu 50, P2'ninki 100 ise P1 her 50 birimde bir gelir; kısa sürede daha çok iş çıkaracağı için CPU'ya daha çok ihtiyaç duyar. Ona öncelik vermek son teslimleri yakalama olasılığını artırır. Tüm görevler için $d = p$ kabul edilir. Statik öncelikli algoritmalar içinde optimaldir.

Algoritma: Her zaman biriminde gelmiş ve bitmemiş işleri bul; periyodu en küçük olanı seç ve bir birim çalıştır; yeni bir iş gelirse yeniden karşılaştır (kesmeli).

**RM sayısal örnek 1 (başarılı)** (ekrandan, 01:19:00): P1 ($p = 50, t = 20$), P2 ($p = 100, t = 35$), $U = 20/50 + 35/100 = 0{,}75$. Periyodu küçük olduğu için P1 daha önceliklidir.

| Zaman | Olay |
|---|---|
| 0–20 | P1 çalışır, 20'de biter (son teslim 50 (sağlandı)) |
| 20–50 | P2 çalışır; 30 birim yapar, 5 birimi kalır |
| 50–70 | P1'in 2. işi gelir; öncelikli olduğu için P2'yi keser |
| 70–75 | P2 kalan 5 birimi bitirir → $75 \le 100$ (sağlandı) |
| 75–100 | CPU boş (%25 boşluk); 100'de yeni periyot başlar ve örüntü tekrarlanır |

P2 kesintiye uğrar ama son teslimi 100 olduğu için kaçırmaz. 100'e kadar P1 iki kez, P2 bir kez gelir ve hiçbiri son teslimi kaçırmaz; 100'den sonra senaryo $t = 0$'daymış gibi tekrar eder. CPU kullanımı: $20 + 30 + 20 + 5 = 75$ birim dolu, %25 boş.

**RM'nin CPU kullanım sınırı** (ekrandan, 01:21:00): $N$ periyodik görev için RM'nin garanti verdiği en kötü durum kullanım sınırı:

$$U \le N\left(2^{1/N} - 1\right)$$

| N (görev sayısı) | 1 | 2 | 3 | 4 | 5 | 10 | 100 | ∞ |
|---|---|---|---|---|---|---|---|---|
| Sınır | 1,000 | 0,828 | 0,780 | 0,757 | 0,743 | 0,718 | 0,696 | 0,693 ($\ln 2$) |

Hesap: $N = 2$ için $2(2^{1/2} - 1) = 2(1{,}4142 - 1) = 0{,}8284 \approx \%83$; $N = 3$ için $3(2^{1/3} - 1) = 3(1{,}2599 - 1) = 0{,}7798$ (python ile doğrulandı). Görev sayısı sonsuza giderken sınır $\ln 2 \approx 0{,}693$'e, yani yaklaşık %69'a iner. Hoca ispatın kitapta uzun uzun anlatıldığını ve okunmasını tavsiye etti.

- $U \le$ sınır ise çizelgeleme **kesinlikle** mümkündür (yeterli koşul).
- $U >$ sınır ise belirsizdir: bazı kümeler yine çizelgelenebilir, bazıları çizelgelenemez; kesin analiz gerekir.
- $U > 1$ ise kesinlikle imkânsızdır.

> **Hocanın vurgusu:** Bu sınır **yeterli ama gerekli olmayan** bir testtir. Test başarısız olduysa "çizelgelenemez" denmez; şema çizilerek ya da yanıt süresi analizi yapılarak karar verilir.

**RM sayısal örnek 2 (başarısız)** (ekrandan, 01:24:00): P1 ($p = 50, t = 25$), P2 ($p = 80, t = 35$).

$$U = \frac{25}{50} + \frac{35}{80} = 0{,}5 + 0{,}4375 = 0{,}9375 > 0{,}8284$$

Garanti yoktur. Şema:

- 0–25: P1 (yüksek öncelik) çalışır, son teslimini kaçırmaz.
- 25–50: P2 başlar, 25 birim yapar (10 birimi kalır).
- 50: P1'in 2. işi gelir ve P2'yi keser (P1, P2'yi kesebilir; P2, P1'i kesemez); 50–75 P1 çalışır.
- 75–80: P2 yalnız 5 birim daha yapar → toplam 30/35. **80'deki son teslim kaçar**; P2 ancak 85'te biter.

```text
P1: [0-25]            [50-75]                     [100-125]            [150-160 ...]
P2:        [25-50]           [75-80][80-85 geç][85-100]       [125-145]
```

(Şemanın devamı: P2'nin 80'de gelen ikinci işi 85–100 arasında 15 birim çalışır, 100'de P1 tarafından kesilir ve kalan 20 birimi 125–145 arasında tamamlar; python ile doğrulandı.)

CPU %100'e ulaşmadığı hâlde ($U = 0{,}9375$) RM başarısızdır; bu RM'nin sınırıdır, çözüm EDF'dir. Hoca, gerçek zamanlı sistemlerde koşulların değişebileceğini de vurguladı: örneğin uçuş sırasında hava koşulları nedeniyle bir görevin periyodu değişmek zorunda kalırsa, önceki planlama garantinin dışına çıkabilir. Bu örnekte de ilk örnekten tek fark P1'in işlem süresi ve P2'nin periyodudur.

**RM — 3 görevli örnek ve kesin analiz** (ekrandan, 01:26:00): Hocanın kitaptakinden ayrı olarak eklediği örnek. P1 ($p = 4, t = 1$), P2 ($p = 5, t = 2$), P3 ($p = 10, t = 1$); öncelik P1 > P2 > P3.

$$U = \frac14 + \frac25 + \frac1{10} = 0{,}25 + 0{,}40 + 0{,}10 = 0{,}75 \le 3(2^{1/3} - 1) = 0{,}7798 \text{ (sağlanır)}$$

Şema (0–20):

```text
P1: 0-1, 4-5, 8-9, 12-13, 16-17
P2: 1-3, 5-7, 10-12, 15-16, 17-18
P3: 3-4, 13-14
Boş: 7-8, 9-10, 14-15, 18-20
```

Tüm son teslimler karşılanır (python ile doğrulandı). Ekranda ayrıca **yanıt süresi (response time) analizi** verildi:

$$R_i = t_i + \sum_{j:\ \text{daha yüksek öncelik}} \left\lceil \frac{R_i}{p_j} \right\rceil t_j \qquad (R_i \le d_i \text{ ise görev başarılı})$$

$R$ başlangıçta $t_i$ alınır ve değer sabitlenene kadar yinelenir:

| Görev | Hesap | $R_i$ | $d_i$ |
|---|---|---|---|
| P1 | $R = 1$ | 1 | 4 (sağlandı) |
| P2 | $R = 2 + \lceil 2/4\rceil \cdot 1 = 3 \rightarrow 2 + \lceil 3/4\rceil \cdot 1 = 3$ | 3 | 5 (sağlandı) |
| P3 | $R = 1 \rightarrow 1+1+2 = 4 \rightarrow 1 + \lceil 4/4\rceil \cdot 1 + \lceil 4/5\rceil \cdot 2 = 4$ | 4 | 10 (sağlandı) |

Şemada P3'ün ilk işi 4'te, P2'nin ilk işi 3'te biter; analiz şemayla uyumludur. RM, önceliği periyoda göre verdiği için ilk (gelişigüzel) yaklaşımdan daha akıllıcadır, ama iyileştirmeye açıktır.

### 7.3 Earliest Deadline First (EDF)

Dinamik öncelikli bir algoritmadır. Periyoda değil son teslime bakılır: **mutlak son teslimi** (geliş zamanı + göreli son teslim) en yakın olan işin işi acildir ve önce CPU'ya alınır.

- Bir iş çalıştırılabilir olduğunda son teslimini sisteme bildirir ("işim şu zamana kadar bitmeli").
- Öncelik son teslime göre atanır; en erken olan en yüksek önceliklidir.
- Yeni gelen işin son teslimi daha erkense çalışan iş kesilir (kesintili yapı).
- Öncelikler her yeni iş geldiğinde yeniden hesaplanmak zorundadır. RM'de şema kendini sürekli kopyalayan statik bir yapıdaydı; burada olay dinamiktir.
- Periyodik olma zorunluluğu yoktur, işlem süresinin sabit olması da gerekmez.
- Tek işlemcide, $d = p$ iken $U \le 1$ olan her küme çizelgelenebilir.
- Pratikte bağlam değişimi ve interrupt latency maliyetleri yüzünden %100'e ulaşmak zordur. <!-- BELİRSİZ: altyazıda "%7'e ulaşmak zor" geçiyor; bağlamdan büyük olasılıkla %100 kastediliyor. -->
- Aşırı yük altında hangi görevin son teslimini kaçıracağı öngörülemeyebilir.

**EDF — RM'nin başarısız olduğu aynı küme** (ekrandan, 01:30:00): P1 ($p = 50, t = 25$), P2 ($p = 80, t = 35$), $U = 0{,}9375$.

| Zaman | Karar | Gerekçe (mutlak son teslimler) |
|---|---|---|
| 0 | P1 çalışır | P1: 50 < P2: 80 |
| 25 | P2 başlar | P1 bitti; P2 (80) tek hazır iş |
| 50 | P2 sürer | P1'in 2. işi: 100; P2: 80 → P2 daha erken, kesilmez |
| 60 | P1 (2. iş) | P2 35 birimi bitirdi ($60 \le 80$ (sağlandı)) |
| 80 | P1 sürer | P2'nin 2. işi: son teslim 160; P1: 100 → P1 daha erken |
| 85 | P2 (2. iş) | P1 bitti ($85 \le 100$ (sağlandı)) |
| 100 | P1 (3. iş) P2'yi keser | P1: 150 < P2: 160. P2'nin 15 birimi yapılmıştı, 20'si kalır |
| 125 | P2 sürer | P1 bitti; P2 kalan 20 birim → $145 \le 160$ (sağlandı) |
| 145–150 | CPU boş | 150'de P1'in 4. işi gelir |

RM'de P2 50'de kesilmişti; EDF'de 25'ten 60'a kadar kesintisiz çalışır. Yani 50 anında P1 RM'de öncelikliyken, EDF'de son teslimi 80 olan P2 öncelikli hâle gelir: **öncelikler değişir**. Tüm son teslimler karşılanır; 0–100 arasında CPU neredeyse tamamen doludur ve yalnız 145–150 arasında boşluk vardır.

> **Hocanın vurgusu:** EDF'yi izlerken bile zorluk görülür: herhangi bir $t$ anında (örneğin çalışan P2 devam etsin mi diye karar verirken) kimin son tesliminin daha yakın olduğuna bakmak gerekir; bu kontrol her çakışma anında yeniden yapılır.

**EDF — %100 CPU kullanımı örneği** (ekrandan, 01:32:00): P1 ($p = 4, t = 2$), P2 ($p = 6, t = 3$); $U = 2/4 + 3/6 = 0{,}5 + 0{,}5 = 1{,}0$.

RM ile:

```text
P1: 0-2, 4-6, 8-10
P2: 2-4, 6-7 (geç), 7-8, 10-12
```

P2 6'da yalnız 2 birim yapabilmiş olur, 7'de biter → son teslim kaçar.

EDF ile:

```text
P1: 0-2, 5-7, 10-12
P2: 2-5, 7-10
```

Çakışma anlarında son teslimi yakın olan seçildiği için hiç boş zaman bırakılmadan tüm son teslimler karşılanır (CPU %100 dolu). Bu, EDF'nin teorik olarak optimal olduğunu gösterir: $U \le 1$ ise EDF başarılıdır. RM'de de kullanım aynıdır, ama bir son teslim kaçtığı için hard real-time sistemde kabul edilemez.

### 7.4 Deadline-Monotonic Scheduling (DM)

RM, $d = p$ varsayar: iş, geldiği andan bir sonraki gelişine kadar herhangi bir yerde bitebilir. Gerçek hayatta her zaman böyle değildir; son teslim periyottan kısa olabilir ($d < p$). Bu durumda öncelik **göreli son teslime** göre verilir: $d$'si küçük olanın önceliği yüksektir. $d \le p$ durumunda statik öncelikli algoritmalar içinde optimaldir (ekrandan, 01:35:00).

Örnek: P1 ($p = 10, t = 3, d = 10$), P2 ($p = 20, t = 6, d = 8$); ikisi de aynı anda gelir.

- **RM** (P1 > P2, çünkü $p$ küçük): P1 0–3, P2 3–9. P2 9'da biter; son teslimi 8 → **kaçar**. P1'in 2. işi 10–13.
- **DM** (P2 > P1, çünkü $d$ küçük): P2 0–6 ((sağlandı)), P1 6–9 ($9 \le 10$ (sağlandı)). P1'in 2. işi 10–13. Tüm son teslimler karşılanır.

**Soru:** Hiçbir yöntemle $d < p$ koşulu sağlanamıyorsa ne olur? **Cevap:** Mevcut donanım bunu fiziksel olarak sağlayamıyorsa çözüm donanımsaldır: işlemci sayısı artırılır ya da ek işlem birimi konur. Uçak ya da fabrikadaki hayati bir sistemde koşul %100 sağlanamıyorsa ciddi sonuçlar doğar.

### 7.5 Least-Laxity-First (LLF) / Minimum Slack

Dinamik öncelikli bir yöntemdir: **boşluğu (laxity, slack) en az olan iş** önce çalışır. Boşluk, işin ne kadar bekleyebileceğini söyler (ekrandan, 01:37:00):

$$\text{laxity} = (\text{mutlak son teslim} - \text{şimdiki zaman}) - \text{kalan çalışma süresi}$$

Örnek ($t = 0$):

| İş | Son teslim | Kalan süre | Laxity = d − 0 − kalan | EDF seçimi | LLF seçimi |
|---|---|---|---|---|---|
| A | 10 | 8 | 10 − 0 − 8 = 2 | | A |
| B | 9 | 2 | 9 − 0 − 2 = 7 | B | |

EDF, son teslimi 9 olan B'yi seçer. LLF ise A'yı seçer, çünkü A'nın tolerans payı çok azdır (2 birim).

- Çalışan işin laxity'si sabit kalır, bekleyenlerinki azalır.
- Laxity'ler eşitlenince iki iş sürekli birbirini keser (**thrashing**).
- Tek işlemcide optimaldir, ama çok sık bağlam değişimi ve her an laxity hesaplama maliyeti vardır (derslerdeki örneklerde bağlam değişimi maliyeti göz ardı edildi). Çok işlemcili sistemlerde teorik avantajı daha anlamlıdır.

### 7.6 Orantılı paylaşım (proportional share)

Tüm uygulamalara toplam $T$ pay dağıtılır; $N$ pay alan bir uygulamaya toplam CPU süresinin $N/T$ oranı garanti edilir. Bu da bir tür öncelik vermedir: herkese ihtiyacı kadar pay (ekrandan, 01:39:00).

Örnek: $T = 100$; A 50, B 15, C 20 pay alır.

- A → 50/100 = %50
- B → 15/100 = %15
- C → 20/100 = %20
- Dağıtılmamış: $100 - 85 = 15$ pay

Kabul denetimiyle birlikte çalışır:

- Yeni görev D 30 pay isterse toplam $85 + 30 = 115 > 100$ olur; zamanlayıcı yeterli payı garanti edemez → D reddedilir.
- D yalnız 15 pay isterse $85 + 15 = 100 \le 100$ → kabul edilir; D'ye %15 CPU garanti edilir.

Yeni iş geldiğinde ya boş pay miktarı yeterli olmalı ya da yeniden orantılama yapılmalıdır.

### 7.7 POSIX gerçek zamanlı zamanlama

Bu konu bir önceki haftanın konuk anlatıcısı tarafından ayrıntılı anlatıldığı için kısaca geçildi. POSIX, gerçek zamanlı thread'ler için zamanlama sınıfları tanımlar: `SCHED_FIFO` (FCFS kuyruğu), `SCHED_RR` (round robin) ve `SCHED_OTHER` (sisteme bağlı). İşletim sistemi düzeyinde zamanlayıcı bu sınıflarla kodla ayarlanabilir. Kitaptaki örnek kod, thread'lerin hangi zamanlama sınıfında çalıştığını `printf` ile ekrana basar; doğrudan kopyalanıp çalıştırılabilir.

## 8. Öncelik Terslenmesi ve Öncelik Kalıtımı

Gerçek zamanlı sistemlerde proseslere öncelik atandığında **öncelik terslenmesi (priority inversion)** sorunu ortaya çıkabilir. Hoca, 1997'deki Mars Pathfinder olayının okunmasını önerdi.

Senaryo: Yüksek öncelikli H, düşük öncelikli L'nin tuttuğu bir kilidi (semafor/mutex) bekler. Bu prosesler birlikte iş yapan, aralarında süreçler arası iletişim ve senkronizasyon bulunan proseslerdir. Bu sırada orta öncelikli M CPU'yu ele geçirir ve L'nin çalışmasını engeller. L semaforu elinde tutar ama CPU'ya sahip olmadığı için işini bitirip semaforu bırakamaz. Sonuçta M, H'yi **dolaylı olarak bloke eder**.

Çözüm **öncelik kalıtımıdır (priority inheritance)**: L, kilidi beklemekte olan H'nin önceliğini geçici olarak devralır; M onu kesemez. L kilidi bırakınca eski önceliğine döner. Mars Pathfinder'da sorun, öncelik kalıtımı etkinleştirilerek giderilmiştir.

Örnek: L kilidi tutarken $t = 1$'de H ve M gelir (ekrandan, 01:44:00).

Kalıtım yokken:

```text
L: 0-1, 5-6   (kilidi 6'da bırakır)
M: 1-5        (L'yi keser)
H: 1-6 bekliyor, 6'da çalışır
```

H, 1'den 6'ya kadar 5 birim bekler.

Kalıtım ile:

```text
L: 0-2        (H'nin önceliğini devralır, kilidi 2'de bırakır)
H: 1-2 bekliyor, 2-3 çalışır
M: 1-3 bekliyor, 3-7 çalışır
```

H yalnız 1 birim bekler (1→2). Öncelikler kalıcı olarak değişmez; iş bitince eski hâline döner.

> **Ders sonrası not:** Hoca çözümü bir yerde "önceliği tersleyerek (inverse ederek)" diye ifade etti; sorunun adı öncelik terslenmesi, çözümün adı öncelik kalıtımıdır.

Hoca bu bölümün sonunda, ders slaytlarındaki ölçütlere (CPU kullanımı, iş çıkışı, bekleme süresi) ek olarak gerçek zamanlı sistemlerde son teslim gibi ek ölçütler bulunduğunu özetledi. Hazırladığı HTML sunumunda ayrıca en fazla 4 prosese kadar periyot, süre ve son teslim girilip RM, EDF gibi algoritmaların karşılaştırılabildiği etkileşimli bir simülatör ve birkaç örnek soru bulunduğunu, ama arkadaki algoritmaların yapay zekâ ile hazırlandığı için her durumda doğru çalıştığını garanti etmediğini belirtti. Simülatördeki gösterimde P1 ($p = 5, t = 1, d = 1$), P2 ($p = 4, t = 3, d = 2$), P3 ($p = 10, t = 1$) girildiğinde $U = 1/5 + 3/4 + 1/10 = 1{,}05 > 1$ çıkar ve hiçbir algoritma bu kümeyi çizelgeleyemez; EDF şemasında çok sayıda son teslim kaçar (ekrandan, 01:46:00).

## 9. İşletim Sistemi Örnekleri

### 9.1 Linux

Linux 2.5 öncesi ve sonrası farklı zamanlayıcılar kullanır. 2.5 sürümünde sabit zamanlı, $O(1)$ zamanlama süresiyle çalışan, önceliğe dayalı bir algoritma getirildi: gerçek zamanlı görevler 0–99 arası öncelik alır, diğerleri 100'den başlayan bir aralıkta yer alır. Bu yapı bazı durumlarda iyi çalıştı, sonra güncellendi: 2.6 ve sonrasında **Completely Fair Scheduler (CFS)** kullanılır; yine önceliğe dayalıdır ama mekanizmaları farklıdır ve performansı iyileştirmek için kırmızı-siyah ağaçtan (red-black tree) yararlanır.

> **Ek bilgi (derste anlatılmadı):** Kitapta gerçek zamanlı görevler için 0–99, normal görevler için büyük olasılıkla 100–139 aralığı verilir; CFS'nin 2.6.23 sürümüyle geldiği bilinir.

Hoca burada önemli bir genel noktayı vurguladı: Bir önceki haftanın konuk anlatıcısının kullandığı "protokol" kelimesine atıfla, zamanlama bir kez yazılıp biten bir kod değildir. Önce bir yaklaşım benimsenir; yeni ihtiyaçlar doğdukça önceden doğru kabul edilen bir şeyin yanlış ya da eksik olduğu görülür ve sistem kendini günceller. Dersin başındaki FCFS, öncelik ve RR yöntemleri ile bunların karmaşık birleşimleri (MLFQ) gerçek sistemlerde bu şekilde evrilmiştir.

### 9.2 Windows

Windows önceliğe dayalı, kesintili (preemptive) bir zamanlama kullanır ve zamanlayıcısına **dispatcher** adını verir. Hoca, isimlendirmenin kaynağa göre çok değiştiğini (job, task, process, thread; konuk anlatıcının anlattığı bir havacılık standardında prosese "partition" denmesi gibi) ve isim vermede bir engel olmadığını belirtti. Öncelik sınıfları (real-time, high, above normal vb.) ile göreli önceliklerin bir matrisi vardır; bunlar ezberlenecek şeyler değildir.

Hoca Görev Yöneticisi'nde (Task Manager) **Details** sekmesinde bir proses için **Set priority** (önceliği realtime'a kadar ayarlama) ve **Set affinity** (örneğin prosesin yalnız CPU 0'da çalışmasını sağlama) seçeneklerini gösterdi. Ardından kitaptaki Solaris örneğine kısaca değinildi.

> **Ders sonrası not:** Hoca Windows'ta "31 tane variable öncelik sınıfı" olduğunu söyledi. Windows'ta büyük olasılıkla toplam 32 öncelik seviyesi (0–31) vardır; bunların 1–15'i değişken (variable), 16–31'i gerçek zamanlı sınıftır.

## 10. Algoritma Değerlendirme

Dersin başından beri konuşulan algoritmalar neye göre seçilir? Deneyim ve deneysel çalışmalarla gözlem yapılır; özellikle gerçek zamanlı bir sistemin gereksinimleri ne kadar karşıladığına bakılır. Bu gözlemleri desteklemek için deterministik modellere ve kriterlere ihtiyaç vardır. Bir işletim sistemi yayına alınmadan önce farklı proses ve patlama süreleriyle test durumları (test case) oluşturulur; yalnız bekleme ve dönüş süresi değil, son teslim ve açlık gibi sorunlar da etraflıca test edilir.

### 10.1 Deterministik modelleme

Belirli bir iş yükü için her algoritmanın ölçütü hesaplanır. Basit ve hızlıdır, ama girdi olarak kesin sayılar ister ve yalnız o girdiler için geçerlidir. Kitaptaki örnekte beş proses $t = 0$'da gelmiştir (ekrandan, 01:54:00):

```text
FCFS (ort. bekleme 28 ms):
| P1 | P2 | P3 | P4 | P5 |
0    10   39   42   49   61

Kesintisiz SJF (ort. bekleme 13 ms):
| P3 | P4 | P1 | P5 | P2 |
0    3    10   20   32   61

RR, q = 10 (ort. bekleme 23 ms):
| P1 | P2 | P3 | P4 | P5 | P2 | P5 | P2 |
0    10   20   23   30   40   50   52   61
```

Şemalardan patlama süreleri P1 = 10, P2 = 29, P3 = 3, P4 = 7, P5 = 12 olarak çıkar ve üç ortalama python ile doğrulandı. Yalnız ortalama bekleme süresi alınırsa SJF en iyisidir; dönüş süresi gibi başka ölçütler de eklenerek hepsini birlikte en iyi karşılayan algoritma seçilir. Çok seviyeli geri beslemeli kuyruk gibi yapılarda kuyruk modelleri de ayrıca seçilmelidir.

### 10.2 Kuyruk modelleri ve Little formülü

(ekrandan, 01:55:00)

- $n$: ortalama kuyruk uzunluğu
- $W$: kuyrukta ortalama bekleme süresi
- $\lambda$: kuyruğa ortalama varış hızı

Little yasası: kararlı durumda (steady state) kuyruktan ayrılan proses sayısı gelen proses sayısına eşit olmalıdır, bu yüzden

$$n = \lambda \times W$$

Bu eşitlik her zamanlama algoritması ve varış dağılımı için geçerlidir. Örnek: saniyede ortalama 7 proses geliyor ve kuyrukta normalde 14 proses varsa, proses başına ortalama bekleme $W = 14/7 = 2$ saniyedir. Algoritma bu koşulu sağlıyorsa bu testten geçti denebilir.

### 10.3 Simülasyon

Kuyruk modellerinin yanında simülasyonlar yapılır: rastgele sayı üreteciyle prosesler ve patlama süreleri üretilir, FCFS, SJF ve RR gibi algoritmalarla CPU ve G/Ç kullanımı ölçülür ve sürekli denenerek başarım ölçütleri elde edilir.

Hoca, çok sayıda deneme ile öğrenmeye örnek olarak satranç oynayan yapay zekâ sistemlerini ve **Monte Carlo** simülasyonlarını andı. Klasik örnek: birim kare içine çizilmiş bir dart tahtasına (birim çember) çok sayıda rastgele atış yapılır; 0 ile 1 arasında rastgele sayılar üretilir ve noktalar ya çemberin içine (D) ya da çemberin dışında, karenin içine düşer. Atış sayısı çok büyüdükçe bu oran $\pi$ sayısına (3,14) bağlanır.

> **Ders sonrası not:** Hoca oranın doğrudan $\pi$'ye yaklaştığını söyledi. Birim karenin içine çizilen çember için içeri düşen atışların toplam atışlara oranı $\pi/4$'e yaklaşır; $\pi \approx 4 \cdot D / N_{\text{toplam}}$ olur.

## 11. Kilitlenmeye (Deadlock) Kısa Giriş

Dönemin akışı şöyle özetlendi: prosesler `fork` gibi çağrılarla oluşturuldu; paylaşılan bellek ve mesaj geçirme (message passing) ile haberleştirildi; haberleşirken kritik kesim nedeniyle senkronizasyon gerekti; CPU'yu kullanacakları için zamanlanmaları gerekti. Zamanlamada, haberleşmede ya da senkronizasyonda bir şey yanlış yapılırsa ortaya çıkabilecek doğal sonuç **kilitlenmedir (deadlock)**. Konu sonraki derslerde ayrıntılı işlenecek; burada kısa bir özeti verildi.

Kilitlenme, proseslerin belli bir duruma gelip oradan ilerleyememesidir: herkes bir bekleme (wait) durumuna girer ve kimse çıkamaz. Dört koşul **aynı anda** sağlanırsa kilitlenme oluşur (ekrandan, 02:01:00):

- **Mutual exclusion (karşılıklı dışlama):** Paylaşılan bir kaynağı belirli bir anda yalnız bir proses kullanabilir.
- **Hold and wait (tut ve bekle):** En az bir kaynağı tutan bir proses, başka proseslerin tuttuğu ek kaynakları beklemektedir (biri işlemciyi kullanırken öbürü onu bekler; biri semaforu tutarken öbürü onu bekler).
- **No preemption (kesinti yok):** Bir kaynak yalnız onu tutan proses tarafından, işi bittikten sonra gönüllü olarak bırakılabilir.
- **Circular wait (döngüsel bekleme):** $\{P_0, P_1, \dots, P_n\}$ kümesinde $P_0$, $P_1$'in tuttuğu kaynağı; $P_1$, $P_2$'ninkini; ...; $P_n$ de $P_0$'ın tuttuğu kaynağı bekler.

Bu durum haberleşmeden, senkronizasyondan ya da zamanlamadan kaynaklanabilir; semafor konusunda da bir kilitlenme örneği verilmişti.

İşletim sistemleri için çözüm yolları: kilitlenmeyi **önlemek (prevention)**, ondan **kaçınmak (avoidance)**, ya da oluştuktan sonra **tespit edip (detection)** kurtulmak. Ancak önleme ve kaçınma için harcanan algoritmik maliyet çok pahalıya mal olmuştur ("attığın taş ürküttüğün kuşa değmez"). Bu yüzden onlarca yıllık işletim sistemi geliştirme tecrübesi şu sonuca varmıştır: kilitlenme büyük ölçüde **göz ardı edilir**. Çekirdek, kendi servislerini (süreçler arası iletişim, zamanlama, senkronizasyon) kilitlenme olmayacak biçimde doğru yazar; kullanıcı prosesi kilitlenirse bu programcının sorumluluğudur ve kodunu düzeltmesi gerekir. Kilitlenmeyi önlemenin maliyeti sistemi yorar ve kaynakların kötü kullanılmasına yol açar. Dört koşuldan biri kırılırsa kilitlenme olmaz; işletim sistemleri zaman içinde kilitlenme nedeniyle güncelleme de alabilir.

## Örnek Sorular

**Soru 1** (ekrandan, 00:05:00): Varış/patlama süreleri P1 (0, 8), P2 (1, 4), P3 (2, 9), P4 (3, 5) olan prosesler için kesintili SJF (SRTF) Gantt şemasını çizin ve ortalama bekleme süresini bulun.

> **Çözüm:** P1 0–1, P2 1–5, P4 5–10, P1 10–17, P3 17–26. Ortalama bekleme $[(10-1)+(1-1)+(17-2)+(5-3)]/4 = 6{,}5$ ms.

**Soru 2** (ekrandan, 00:12:00): Patlama süreleri P1 = 24, P2 = 3, P3 = 3 olan ve aynı anda gelen prosesler için $q = 4$ ile RR şemasını çizin ve ortalama bekleme süresini bulun.

> **Çözüm:** P1 0–4, P2 4–7, P3 7–10, sonra P1 10–30. Bekleme süreleri 6, 4, 7; ortalama $17/3 \approx 5{,}67$.

**Soru 3** (ekrandan, 00:48:00): Interrupt latency 40 µs, ISR 60 µs, çatışma evresi 120 µs, dispatch 30 µs ve görevin son teslimi olaydan 1 ms sonra ise göreve ne kadar çalışma süresi kalır?

> **Çözüm:** Toplam gecikme $40+60+120+30 = 250\ \mu s$; kalan bütçe $1000 - 250 = 750\ \mu s$.

**Soru 4** (ekrandan, 01:24:00): P1 ($p = 50, t = 25$) ve P2 ($p = 80, t = 35$) kümesi RM ile çizelgelenebilir mi? EDF ile?

> **Çözüm:** $U = 0{,}9375 > 0{,}8284$ olduğu için RM garanti vermez; şemada P2 80'deki son teslimini kaçırıp 85'te biter. $U \le 1$ olduğu için EDF tüm son teslimleri karşılar (P1 0–25, P2 25–60, P1 60–85, P2 85–100, P1 100–125, P2 125–145).

**Soru 5** (ekrandan, 01:26:00): P1 ($p=4, t=1$), P2 ($p=5, t=2$), P3 ($p=10, t=1$) için RM yanıt süresi analizini yapın.

> **Çözüm:** $U = 0{,}75 \le 0{,}7798$. $R_1 = 1 \le 4$, $R_2 = 3 \le 5$, $R_3 = 4 \le 10$; tüm görevler başarılıdır.

**Soru 6** (ekrandan, 01:35:00): P1 ($p=10, t=3, d=10$), P2 ($p=20, t=6, d=8$) için RM ve DM şemalarını karşılaştırın.

> **Çözüm:** RM'de P1 0–3, P2 3–9; P2 son teslimi 8'i kaçırır. DM'de P2 0–6, P1 6–9; tüm son teslimler karşılanır.

**Soru 7** (ekrandan, 01:37:00): $t = 0$'da A (son teslim 10, kalan 8) ve B (son teslim 9, kalan 2) varsa EDF ve LLF hangi işi seçer?

> **Çözüm:** EDF son teslimi erken olan B'yi seçer. Laxity A için $10-0-8 = 2$, B için $9-0-2 = 7$; LLF A'yı seçer.

**Soru 8** (ekrandan, 01:55:00): Saniyede ortalama 7 proses geliyor ve kuyrukta ortalama 14 proses bulunuyorsa proses başına ortalama bekleme süresi nedir?

> **Çözüm:** $n = \lambda W \Rightarrow W = 14/7 = 2$ s.

## Dersin Toparlaması

Ders, tek işlemcili CPU zamanlama algoritmalarının (SRTF, öncelikli zamanlama, RR, çok seviyeli ve geri beslemeli kuyruklar) tekrarıyla başladı, ardından zamanlama problemi iki yönde genişletildi: thread'lerin zamanlanması (PCS/SCS) ve çok işlemcili sistemler (SMP, cache coherence, affinity, push/pull migration, memory stall). Dersin ağırlık noktası gerçek zamanlı zamanlamaydı: soft ve hard real-time ayrımı, interrupt ve dispatch latency, periyodik görev modeli ($t, d, p$) ve CPU kullanımı $U$. Öncelik tabanlı yaklaşımın gelişigüzel öncelikle son teslim kaçırabildiği, RM'nin periyoda göre statik öncelikle $N(2^{1/N}-1)$ sınırı altında garanti verdiği, EDF'nin dinamik öncelikle $U \le 1$ olan her kümeyi çizelgeleyebildiği, DM'nin $d < p$ durumunu, LLF'nin boşluğu ve orantılı paylaşımın payları kullandığı örneklerle gösterildi. Öncelik terslenmesi ve öncelik kalıtımı Mars Pathfinder örneğiyle açıklandı.

Son bölümde Linux ve Windows zamanlayıcılarına, algoritmaların deterministik modelleme, Little formülü ve simülasyonla nasıl değerlendirildiğine değinildi. Ders, prosesler oluşturulup haberleştirilip senkronize edilip zamanlanırken yapılan hataların doğurabileceği kilitlenmenin dört koşulu ve genel amaçlı işletim sistemlerinin kilitlenmeyi neden büyük ölçüde göz ardı ettiğiyle kapandı; kilitlenme konusu sonraki derslerde ayrıntılı işlenecek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
