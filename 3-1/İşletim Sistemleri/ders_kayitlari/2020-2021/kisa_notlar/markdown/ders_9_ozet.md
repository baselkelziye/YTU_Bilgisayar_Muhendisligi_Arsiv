# Ders 9 Çalışma Özeti: CPU Çizelgeleme: Kriterler, Temel Algoritmalar, Thread ve Çok İşlemcili Çizelgeleme

## Genel Konular

- CPU–I/O burst döngüsü
  - Bir prosesin çalışması, birbirini izleyen CPU burst'leri (işlemcide hesaplama) ve I/O burst'lerinden (I/O bekleme) oluşur (ekrandan, 00:15:00).
  - CPU yoğun proseste CPU burst'leri daha sık ve uzun, I/O yoğun proseste I/O burst'leri daha baskındır.
  - Bir prosesin bir sonraki burst'ünün ne kadar süreceği önceden bilinemez; istatistik çıkarılabilir ve tahmin yapılabilir.
  - Burst süresi dağılımı grafiğinde kısa CPU burst'leri çok sık, uzun burst'ler seyrektir. Grafiğin tepe noktası sistemden sisteme kayabilir, ama genel eğilim budur.
- Çizelgeleyici türleri ve CPU çizelgeleyicisi
  - Long-term scheduler: bekleyen işlerden hangilerinin belleğe alınacağına karar verir.
  - Short-term scheduler (CPU scheduler): ready queue'daki prosesler arasından belirlenen kritere göre birini seçer ve CPU'yu ona verir (running durumuna geçirir).
  - Mid-term scheduler: bellekte yer açmak için bazı prosesleri ikincil belleğe çıkarır (swap).
  - Bu derste konu short-term scheduler'dır.
- Çizelgeleme kararının verildiği anlar (ekrandan, 00:20:00)
  - 1. Proses running'den waiting'e geçer (ör. I/O başlatır).
  - 2. Proses running'den ready'ye geçer (ör. kesme gelir).
  - 3. Proses waiting'den ready'ye geçer (ready queue değişir).
  - 4. Proses sonlanır.
  - Karar yalnız 1 ve 4'te veriliyorsa çizelgeleme nonpreemptive'dir: çalışan proses kendi isteği dışında CPU'dan alınamaz. Diğer durumlarda da karar veriliyorsa preemptive'dir.
  - Preemption'ın sorunları: paylaşılan veriye erişim, kernel modundayken kesilme, kritik işletim sistemi işleri sırasında gelen kesmeler. Senkronizasyon yapılmazsa race condition hatta deadlock oluşabilir.
- Dispatcher (ekrandan, 00:25:00)
  - Scheduler'ın seçtiği prosese CPU'nun denetimini veren modüldür: context switch, user moda geçiş ve programın kaldığı yere atlama.
  - Dispatch latency: bir prosesi durdurup diğerini başlatmak için geçen süre; mümkün olduğunca kısa olmalıdır, çünkü bu süre işe yaramayan ek yüktür.
- Çizelgeleme kriterleri (ekrandan, 00:30:00)
  - CPU utilization (işlemcinin meşgul olma oranı), throughput (birim zamanda tamamlanan proses sayısı), turnaround time (prosesin sisteme girişinden çıkışına kadar geçen süre), waiting time (ready queue'da geçen sürelerin toplamı), response time (istekten ilk yanıtın üretilmesine kadar geçen süre).
  - Hangi kriterin öne çıkacağı sistemin amacına bağlıdır: batch sistemde throughput, etkileşimli sistemde response time ve waiting time.
- Çizelgeleme algoritmaları
  - FCFS (ilk gelen ilk hizmet alır), SJF (en kısa iş önce), SRTF (en kısa kalan süre önce, SJF'nin preemptive hali), öncelikli çizelgeleme, Round Robin, çok seviyeli kuyruk ve çok seviyeli geri beslemeli kuyruk.
- Thread çizelgeleme
  - Process contention scope (PCS) ve system contention scope (SCS); Pthreads'te `PTHREAD_SCOPE_PROCESS` ve `PTHREAD_SCOPE_SYSTEM`.
- Çok işlemcili çizelgeleme
  - Homojen/heterojen işlemciler, asimetrik ve simetrik çoklu işlem (SMP), processor affinity (soft/hard), NUMA.

## Hocanın Özellikle Vurguladığı Kısımlar

- Burst süreleri önceden bilinmez
  - Algoritmalarda burst süreleri "verilmiş" gibi kullanılır; bu, anlatımı basitleştirmek içindir. Gerçekte bir sonraki burst ancak tahmin edilebilir (exponential averaging).
- FCFS'de geliş sırası her şeyi belirler
  - Aynı üç proses farklı sırayla gelince ortalama bekleme 17'den 3'e iner. Uzun bir prosesin arkasına kısa prosesler dizildiğinde convoy effect oluşur (düğün konvoyu benzetmesi: önünüzdeki 20 arabayı geçemezsiniz).
- Waiting time yalnız ready queue'da beklenen süredir
  - Bir proses birden fazla kez kesilip ready queue'ya dönerse her bekleme aralığı toplanır.
- Round Robin'de proses quantum dolmadan biterse CPU boşta bekletilmez
  - Sonlanma da bir çizelgeleme anıdır (4. durum); scheduler hemen devreye girer. Gantt şemasını quantum sonuna kadar boş çizmek hatadır.
  - Sistemde tek proses kalsa bile quantum dolunca timer kesmesi gelir ve scheduler çalışır; scheduler da aynı CPU'da çalışan bir kod parçasıdır.
- Time quantum seçimi
  - Çok büyük quantum Round Robin'i FCFS'ye çevirir; çok küçük quantum context switch yükünü büyütür.
- Starvation ve aging
  - Öncelikli çizelgelemede düşük öncelikli proses sonsuza kadar bekleyebilir; bekledikçe önceliğini adım adım artırmak (aging) çözümdür.
- Basit tut
  - Çok sayıda kuyruk ve karmaşık kurallar çizelgeleyicinin kendisini yavaşlatır; çizelgeleme hızlı bitmelidir.
- Processor affinity
  - Prosesi mümkünse aynı işlemciye geri vermek önbellekteki verileri boşa harcamamak için önemlidir.

## Kısa Tekrar Notları

- Short-term scheduler seçer, dispatcher CPU'yu verir; aradaki süre dispatch latency.
- Nonpreemptive: karar yalnız running→waiting ve sonlanmada. Preemptive: running→ready ve waiting→ready'de de.
- Maksimize: CPU utilization, throughput. Minimize: turnaround, waiting, response time.
- FCFS örneği: burst 24, 3, 3 → ortalama bekleme $(0+24+27)/3 = 17$; sıra P2, P3, P1 olursa $(6+0+3)/3 = 3$.
- SJF ortalama beklemeyi en aza indirir (optimal), ama bir sonraki burst'ü bilmek gerekir.
- Tahmin: $\tau_{n+1} = \alpha\, t_n + (1-\alpha)\,\tau_n$; $\alpha = 1/2$ yaygın seçimdir.
- SJF örneği: burst 6, 8, 7, 3 → sıra P4, P1, P3, P2, ortalama bekleme 7.
- SRTF örneği: geliş 0, 1, 2, 3 ve burst 8, 4, 9, 5 → ortalama bekleme 6,5.
- Öncelik örneği (1 en yüksek): sıra P2, P5, P1, P3, P4 → ortalama bekleme 8,2.
- RR: her proses en çok $q$ kadar çalışır; $n$ proseste hiçbir proses $(n-1)q$'dan fazla beklemez.
- 10 birimlik proses: $q=12$ → 0, $q=6$ → 1, $q=1$ → 9 context switch.
- Multilevel queue: prosesler kalıcı olarak bir kuyruktadır (ör. foreground–RR, background–FCFS); kuyruklar arası sabit öncelik ya da zaman dilimi (%80/%20).
- Multilevel feedback queue: prosesler kuyruklar arasında taşınabilir; parametreleri kuyruk sayısı, her kuyruğun algoritması, yükseltme/düşürme kuralları.
- PCS: thread kütüphanesi kullanıcı thread'lerini proses içinde çizelgeler. SCS: çekirdek, sistemdeki bütün thread'ler arasında çizelgeler.
- SMP günümüzde en yaygın yapıdır; asimetrik yapıda karar veren tek işlemci darboğaz olur.
- Hard affinity: proses belirli işlemciye bağlanır. Soft affinity: önce aynı işlemci, sonra aynı soketteki çekirdek, sonra en yakın soket, en son boştaki herhangi bir işlemci.
- NUMA: her işlemci kendi bellek bölgesine hızlı, diğerlerine yavaş erişir.

## Detaylı Açıklamalar

- **Burst dağılımı ve tahmin.** Proseslerin CPU kullanımı çoğunlukla kısa burst'ler halindedir. Bir sonraki burst süresini kullanıcıya sormak güvenilir değildir; bu yüzden geçmiş burst'lere dayalı tahmin yapılır. Üstel ortalamada $\tau_{n+1} = \alpha t_n + (1-\alpha)\tau_n$ formülü kullanılır; $t_n$ son gerçekleşen burst, $\tau_n$ önceki tahmindir. Derste gösterilen örnekte başlangıç tahmini 10, $\alpha = 1/2$ alınmıştır. Gerçekleşen burst'ler 6, 4, 6, 4, 13, 13, 13 olduğunda tahminler 10, 8, 6, 6, 5, 9, 11, 12 olur. Burst'ler aynı düzeyde kaldıkça tahmin gerçeğe yakınsar.
  - Ders sonrası not: Hoca önce "$\alpha = 0$ seçilirse geçmişe hiç bakılmaz, bu cycle'da 9 kullanan sonrakinde de 9 kullanır" dedi, sonra kendini düzeltti. Doğrusu: $\alpha = 0$ ise $\tau_{n+1} = \tau_n$ olur, son gerçekleşen burst hiç hesaba katılmaz; $\alpha = 1$ ise $\tau_{n+1} = t_n$ olur, yalnız son gerçekleşen burst dikkate alınır.
  - Doğru $\alpha$ değeri sistemin karakterine bağlıdır: burst'ler birbirinden bağımsızsa geçmişe az bakmak, geçmişe bağlı bir burst yapısı varsa ona göre bir değer seçmek mantıklıdır.
- **FCFS ve convoy effect** (ekrandan, 00:35:00). Burst süreleri 24, 3, 3 olan P1, P2, P3 bu sırayla gelirse Gantt şeması P1 [0–24], P2 [24–27], P3 [27–30] olur. Bekleme süreleri 0, 24, 27; ortalama 17'dir. Sıra P2, P3, P1 olsaydı beklemeler P1 için 6, P2 için 0, P3 için 3 olur ve ortalama 3'e iner. P1 kötüleşir ama diğerleri çok iyileşir. Gerçekte burst'ler tekrar eder: her proses I/O'ya gidip ready queue'ya döner; uzun CPU burst'lü bir prosesin arkasında kısa burst'lü prosesler sürekli birikirse bekleme süreleri çok yükselir.
- **SJF** (ekrandan, 00:40:00 ve 00:45:00). Her prosese bir sonraki CPU burst'ünün uzunluğu ilişkilendirilir ve en kısa olan seçilir. Burst'ler P1=6, P2=8, P3=7, P4=3 ve hepsi 0 anında hazırsa sıra P4 [0–3], P1 [3–9], P3 [9–16], P2 [16–24] olur. Ortalama bekleme $(3+16+9+0)/4 = 7$.
- **SRTF** (ekrandan, 00:50:00). Geliş zamanı ve preemption eklenir. P1 (geliş 0, burst 8), P2 (1, 4), P3 (2, 9), P4 (3, 5). 0'da yalnız P1 vardır. 1'de P2 gelir; P1'in kalanı 7, P2'ninki 4 olduğundan P2 çalışır. 2'de P3 (9), 3'te P4 (5) gelir ama P2'nin kalanı daha kısadır; P2 5'te biter. Sonra P4 [5–10], P1 [10–17], P3 [17–26]. Ortalama bekleme $[(10-1)+(1-1)+(17-2)+(5-3)]/4 = 26/4 = 6{,}5$.
- **Öncelikli çizelgeleme** (ekrandan, 01:10:00). Öncelik bir tamsayıyla ifade edilir; bu örnekte küçük sayı yüksek önceliktir. SJF ve SRTF de birer önceliklendirme yöntemidir (öncelik = burst uzunluğu). Öncelik kullanıcı grubuna (yönetici, öğretim üyesi, öğrenci) ya da ödenen ücrete göre de verilebilir. Örnek: P1 (burst 10, öncelik 3), P2 (1, 1), P3 (2, 4), P4 (1, 5), P5 (5, 2). Sıra P2 [0–1], P5 [1–6], P1 [6–16], P3 [16–18], P4 [18–19]. Beklemeler 6, 0, 16, 18, 1; ortalama $41/5 = 8{,}2$. Starvation'a karşı aging kullanılır: belli süre çalışamayan prosesin önceliği adım adım artırılır, sonunda en yüksek önceliğe ulaşır.
- **Round Robin** (ekrandan, 01:15:00 ve 01:20:00). Her proses en çok bir time quantum ($q$, slayta göre genelde 10–100 ms) çalışır, sonra ready queue'nun sonuna eklenir; quantum'u bir timer kesmesi denetler. $q$ çok büyükse RR FCFS'ye döner; $q$ çok küçükse context switch yükü artar, bu yüzden $q$ context switch süresine göre büyük olmalıdır. Uygun quantum işlemcinin hızına da bağlıdır. 24, 3, 3 örneğinde $q=4$ ile P1 [0–4], P2 [4–7], P3 [7–10], sonra P1 tek başına 4'er birimlik dilimlerle 30'a kadar çalışır. P2 ve P3'ün beklemeleri FCFS'ye göre çok azalır ve convoy effect ortadan kalkar.
- **Quantum ve turnaround time.** Burst'leri 6, 3, 1, 7 olan dört proseste ortalama turnaround time quantum'la düzgün biçimde azalmaz: $q=1$'de 11, $q=2$'de 11,5, $q=3$'te 10,75, $q=5$'te 12,25, $q=6$ ve $q=7$'de 10,5'tir (python ile kontrol edildi). 6 ve 7'de quantum burst'lerin hepsini karşıladığı için RR FCFS'ye dönmüştür; sonuç geliş sırasına bağlıdır.
  - Ders sonrası not: Hoca bu kuralı "quantum, burst sürelerinin yaklaşık %80'i mertebesinde ve mümkün olduğunca kısa olmalı" diye aktardı. Ders kitabındaki kural büyük olasılıkla şudur: CPU burst'lerinin yaklaşık %80'i quantum'dan kısa olmalıdır.
- **Çok seviyeli kuyruk** (ekrandan, 01:25:00). Ready queue ayrı kuyruklara bölünür, ör. foreground (etkileşimli) ve background (batch). Proses ömrü boyunca aynı kuyrukta kalır. Her kuyruğun kendi algoritması vardır (foreground–RR, background–FCFS). Kuyruklar arasında da çizelgeleme gerekir: sabit öncelik (önce foreground; starvation riski) ya da zaman dilimi (%80 foreground, %20 background).
- **Çok seviyeli geri beslemeli kuyruk** (ekrandan, 01:35:00). Burst karakteri zamanla değişebildiği için proseslerin kuyruklar arasında taşınmasına izin verilir. Örnek: $Q_0$ RR, $q=8$; $Q_1$ RR, $q=16$; $Q_2$ FCFS. Yeni iş $Q_0$'a girer, 8 ms'de bitmezse $Q_1$'e geçer ve 16 ms daha alır, yine bitmezse $Q_2$'ye geçer.
  - Ders sonrası not: Hoca bitmeyen işin "bir üst kuyruğa" alındığını söyledi. Slayttaki şemaya göre iş daha düşük öncelikli alt kuyruğa ($Q_0 \to Q_1 \to Q_2$) iner; her alt kuyrukta daha uzun quantum alır ama daha düşük önceliklidir.
- **Thread çizelgeleme** (ekrandan, 01:40:00 ve 01:45:00). Çekirdek thread'leri destekliyorsa çizelgelenen şey proses değil thread'dir. Many-to-one ve many-to-many modellerde thread kütüphanesi kullanıcı thread'lerini LWP üzerinde çizelgeler; rekabet proses içinde olduğu için buna PCS denir. Çekirdek thread'lerinin CPU'lar üzerinde çizelgelenmesi SCS'dir; sistemdeki bütün thread'ler yarışır. Pthreads'te scope `pthread_attr_getscope` ile okunur ve `PTHREAD_SCOPE_PROCESS` ya da `PTHREAD_SCOPE_SYSTEM` olabilir; Linux ve macOS yalnız `PTHREAD_SCOPE_SYSTEM`'e izin verir.
- **Çok işlemcili çizelgeleme** (ekrandan, 01:50:00). Homojen işlemcilerde iki yaklaşım vardır. Asimetrik yapıda tek işlemci karar verir ve sistem veri yapılarına erişir, diğerleri işçi olarak çalışır; karar veren işlemci aşırı yüklenince ya da arızalanınca diğerleri boşta kalır. Simetrik yapıda (SMP) her işlemci kendi çizelgelemesini yapar; ortak bir ready queue ya da her işlemcinin kendi kuyruğu olabilir. Günümüzde en yaygın olan SMP'dir.
- **Processor affinity ve NUMA** (ekrandan, 02:05:00). Proses bir işlemcide çalışırken o işlemcinin önbelleği prosesin verileriyle dolar. Proses başka işlemciye taşınırsa önbellek yeniden dolana kadar zaman kaybedilir. Bu yüzden proses makul süre içinde aynı işlemciye geri verilmeye çalışılır. Hard affinity prosesi bir işlemciye bağlar (dedicated processor); soft affinity ise sırayla aynı işlemci, aynı soketteki başka çekirdek, en hızlı haberleşen soket ve en son boştaki herhangi bir işlemciyi dener. Çok büyük bellekli sistemlerde bellek fiziksel parçalara bölünür ve her parça bir işlemciye atanır; işlemci kendi parçasına hızlı, diğerlerine yavaş erişir. Bu mimariye NUMA (non-uniform memory access) denir. Bellek yerleştirme algoritmaları da affinity'yi dikkate alabilir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
