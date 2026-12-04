# Ders 10 Çalışma Özeti

## Genel Konular

- CPU zamanlama algoritmalarının tekrarı
  - **Sonraki CPU patlamasının tahmini (exponential averaging):** $\tau_{n+1} = \alpha\, t_n + (1-\alpha)\,\tau_n$. $\alpha = 1/2$ ve $\tau_0 = 10$ ile gerçekleşen patlamalar 6, 4, 6, 4, 13, 13, 13 iken tahminler 10, 8, 6, 6, 5, 9, 11, 12 olur (ekrandan, 00:04:00).
  - **Shortest-Remaining-Time-First (SRTF):** SJF'nin kesintili (preemptive) hâli. P1 (0, 8), P2 (1, 4), P3 (2, 9), P4 (3, 5) için Gantt şeması P1 0–1, P2 1–5, P4 5–10, P1 10–17, P3 17–26; ortalama bekleme süresi $26/4 = 6{,}5$ ms (ekrandan, 00:05:00).
  - **Öncelikli zamanlama (priority scheduling):** Her prosese bir öncelik numarası atanır; kesintili ya da kesintisiz olabilir. SJF de aslında bir öncelikli zamanlamadır (öncelik = kalan süre). Sorun **açlık (starvation)**, çözüm **yaşlandırma (aging)**: bekleyen prosesin önceliği zamanla artırılır. Örnekte (küçük sayı = yüksek öncelik) sıra P2, P5, P1, P3, P4 ve ortalama bekleme 8,2 ms (ekrandan, 00:09:00).
  - **Round Robin (RR):** Her prosese eşit zaman dilimi (time quantum, $q$) verilir. $q$ çok büyükse FCFS'e döner, çok küçükse sürekli bağlam değişimi (context switch) olur. $q$ bağlam değişim süresinden büyük, ama proseslerin tipik CPU patlamasına göre seçilmelidir. Örnek $q = 4$: P1 = 24, P2 = 3, P3 = 3 için bekleme süreleri 6, 4, 7; ortalama $17/3 \approx 5{,}67$ (ekrandan, 00:12:00).
  - **Çok seviyeli kuyruk (multilevel queue)** ve **çok seviyeli geri beslemeli kuyruk (multilevel feedback queue, MLFQ):** Hazır kuyruğu ön plan (RR) ve arka plan (FCFS) gibi kuyruklara bölünür. MLFQ'da proses kuyruklar arasında taşınabilir (yükseltme/indirme). Örnek: Q0 RR $q=8$, Q1 RR $q=16$, Q2 FCFS (ekrandan, 00:20:00).
- Thread zamanlama
  - Many-to-one ve many-to-many modellerinde kullanıcı thread'leri kendi prosesi içinde yarışır: **process contention scope (PCS)**. Çekirdek thread'lerinin CPU için sistem genelindeki yarışı: **system contention scope (SCS)**. Pthreads'te `PTHREAD_SCOPE_PROCESS` ve `PTHREAD_SCOPE_SYSTEM`.
- Çok işlemcili zamanlama
  - **Asimetrik çok işlemcilik:** sistem veri yapılarına yalnız bir işlemci erişir. **Simetrik çok işlemcilik (SMP):** her işlemci kendi zamanlamasını yapar; bugün en yaygını budur (ekrandan, 00:25:00).
  - SMP'de bir prosesin farklı işlemcilere taşınması önbellek tutarlılığı (cache coherence) sorununu doğurur. **İşlemci yakınlığı (processor affinity):** soft ve hard affinity; NUMA (non-uniform memory access) ile ilişkisi.
  - **Yük dengeleme (load balancing):** **push migration** (yüklü işlemciden boş olana iş itilir) ve **pull migration** (boş işlemci meşgul olandan iş çeker).
  - Çok çekirdekli işlemcilerde **bellek beklemesi (memory stall)** sırasında başka bir thread çalıştırılarak çekirdek boşta bırakılmaz.
- Gerçek zamanlı CPU zamanlama
  - **Soft real-time:** son teslim kaçarsa kalite düşer, garanti yoktur (video, oyun, ses). **Hard real-time:** görev son teslime kadar mutlaka bitmelidir, kaçırma felakettir (hava yastığı, ABS, uçuş kontrolü); matematiksel kanıt ve kabul denetimi gerekir (ekrandan, 00:47:00).
  - **Interrupt latency** (kesmenin gelmesinden ISR başlangıcına) ve **dispatch latency** (çatışma evresi + dispatch). Sayısal örnek: $40 + 60 + 120 + 30 = 250\ \mu s$ gecikme; son teslim 1 ms ise göreve $1000 - 250 = 750\ \mu s$ kalır (ekrandan, 00:48:00).
  - **Periyodik görev modeli:** $t$ işlem süresi, $d$ son teslim, $p$ periyot; $0 \le t \le d \le p$. CPU kullanımı $U = \sum t_i/p_i$; $U > 1$ ise hiçbir algoritma çizelgeleyemez. **Kabul denetimi (admission control)** (ekrandan, 00:52:00).
- Gerçek zamanlı zamanlama algoritmaları
  - **Öncelik tabanlı (priority-based):** gerçek zamanlı işe en yüksek öncelik, kesintili mod; soft real-time için yeterli, son teslim garantisi yok. Önceliğin yanlış verilmesi $U = 0{,}75$ iken bile son teslim kaçırtır (ekrandan, 01:15:00).
  - **Rate-Monotonic (RM):** statik öncelik, öncelik periyodun tersiyle orantılı (kısa periyot = yüksek öncelik), $d = p$ varsayımı. Garanti sınırı $U \le N(2^{1/N} - 1)$: N = 2 için 0,828, N = 3 için 0,780, $N \to \infty$ için $\ln 2 \approx 0{,}693$ (ekrandan, 01:21:00).
  - **Earliest Deadline First (EDF):** dinamik öncelik, mutlak son teslimi en yakın olan önce çalışır; $U \le 1$ olan her küme tek işlemcide çizelgelenebilir (ekrandan, 01:30:00).
  - **Deadline-Monotonic (DM):** $d < p$ olduğunda öncelik göreli son teslime göre verilir (küçük $d$ = yüksek öncelik) (ekrandan, 01:35:00).
  - **Least-Laxity-First (LLF):** laxity = (mutlak son teslim − şimdiki zaman) − kalan çalışma süresi; en az boşluğu olan önce (ekrandan, 01:37:00).
  - **Orantılı paylaşım (proportional share):** T pay dağıtılır, N pay alan uygulama CPU'nun $N/T$ oranını alır; kabul denetimiyle çalışır (ekrandan, 01:39:00).
  - POSIX gerçek zamanlı zamanlama sınıfları: `SCHED_FIFO`, `SCHED_RR`, `SCHED_OTHER`.
- Öncelik terslenmesi (priority inversion) ve öncelik kalıtımı (priority inheritance)
  - Yüksek öncelikli H, düşük öncelikli L'nin tuttuğu kilidi beklerken orta öncelikli M, L'yi keserek H'yi dolaylı olarak bloke eder (1997 Mars Pathfinder). Kalıtımla L, H'nin önceliğini geçici olarak devralır (ekrandan, 01:44:00).
- İşletim sistemi örnekleri
  - Linux: 2.5 sürümünden itibaren O(1) zamanlayıcı, 2.6 ve sonrasında Completely Fair Scheduler (CFS; performans için kırmızı-siyah ağaç kullanır). Windows: öncelik tabanlı, kesintili zamanlayıcı (adı *dispatcher*); Görev Yöneticisi'nde öncelik ve affinity ayarlanabilir.
- Algoritma değerlendirme
  - **Deterministik modelleme:** aynı iş yükü için ortalama bekleme FCFS 28 ms, kesintisiz SJF 13 ms, RR ($q = 10$) 23 ms (ekrandan, 01:54:00).
  - **Little formülü:** $n = \lambda \times W$. Saniyede 7 proses geliyor ve kuyrukta ortalama 14 proses varsa $W = 2$ s (ekrandan, 01:55:00).
  - **Simülasyon:** rastgele sayı üreteciyle iş yükü üretilir. Monte Carlo benzetmesi: birim kareye rastgele atışlarda çemberin içine düşenlerin oranı $\pi$ ile ilişkilidir.
- Kilitlenmeye (deadlock) kısa giriş
  - Dört koşul aynı anda sağlanırsa kilitlenme olur: **mutual exclusion**, **hold and wait**, **no preemption**, **circular wait** (ekrandan, 02:01:00).
  - Önleme ve kaçınma algoritmik olarak pahalı olduğundan genel amaçlı işletim sistemleri kilitlenmeyi büyük ölçüde göz ardı eder; çekirdek kilitlenmeyecek biçimde yazılır, kullanıcı prosesinin kilitlenmesi programcının sorumluluğudur.

## Hocanın Özellikle Vurguladığı Kısımlar

- Algoritmaların adları ve kısaltmaları
  - SRTF, EDF, RM, DM, LLF gibi algoritmaların adlarının ve baş harflerinin bilinmesi gerekir; sınavda bu kısaltmalarla sorulabilir.
- Gerçek zamanlı sistemde yeni değerlendirme ölçütü
  - Ortalama bekleme ve dönüş süresi tek ölçüt değildir; hard real-time sistemde son teslim (deadline) kaçırılmamalı, bu deterministik olarak (her periyotta tutarlı biçimde) garanti edilmelidir.
- RM sınırı yeterli ama gerekli değildir
  - $U \le N(2^{1/N}-1)$ ise çizelgeleme kesin mümkündür. Sınır aşılırsa "çizelgelenemez" denmez; şema çizilerek ya da yanıt süresi analiziyle karar verilir. $U > 1$ ise kesinlikle imkânsızdır.
- Öncelik ataması belirleyicidir
  - Düşük CPU kullanımı tek başına yetmez; öncelik gelişigüzel verilirse $U = 0{,}75$ iken bile son teslim kaçar.
- Zamanlayıcı da bir prosestir
  - MLFQ gibi mekanizmalar işletim sisteminin içinde çalışır ve kendileri de CPU kullanır; dışarıdan bedava gözlem yapan bir yapı değildir.

## Kısa Tekrar Notları

- $\tau_{n+1} = \alpha t_n + (1-\alpha)\tau_n$; $\alpha = 1/2$ iki değerin ortalamasıdır.
- SRTF örneği: ortalama bekleme 6,5 ms. Öncelikli örnek: 8,2 ms. RR ($q=4$): $17/3$.
- Açlık → yaşlandırma (aging).
- RR: $q$ büyük → FCFS; $q$ küçük → aşırı bağlam değişimi.
- MLFQ: Q0 RR 8, Q1 RR 16, Q2 FCFS; bitmeyen iş alt kuyruğa iner.
- PCS (process contention scope) ve SCS (system contention scope).
- SMP'de cache coherence, affinity (soft/hard), push/pull migration.
- Gecikme = interrupt latency + dispatch latency (çatışma + dispatch).
- $0 \le t \le d \le p$; $U = \sum t_i/p_i$; $U > 1$ ise çizelgelenemez.
- RM: kısa periyot = yüksek öncelik, statik; sınır 0,828 (N=2), 0,780 (N=3), 0,693 (∞).
- EDF: en yakın mutlak son teslim önce, dinamik; $U \le 1$ yeterli.
- DM: $d < p$ ise küçük $d$ = yüksek öncelik.
- LLF: laxity = (son teslim − şimdi) − kalan süre; eşit laxity'de thrashing.
- Proportional share: N/T oranı; toplam pay T'yi aşarsa yeni iş reddedilir.
- Priority inversion → priority inheritance (Mars Pathfinder, 1997).
- Little: $n = \lambda W$.
- Kilitlenmenin 4 koşulu: mutual exclusion, hold and wait, no preemption, circular wait.
- Duyurular: bir sonraki hafta birinci vize konularını (kilitlenmenin kısa özeti dahil) kapsayan İngilizce, çoktan çok seçmeli test sınavı yapılacağı duyuruldu.

## Detaylı Açıklamalar

- **Tahmin ve SRTF.** SJF en küçük ortalama bekleme süresini verir, ama sonraki CPU patlamasının süresi önceden bilinemez; bu yüzden geçmiş patlamaların üstel ağırlıklı ortalamasıyla tahmin yapılır. $\alpha = 1/2$ alındığında yeni tahmin, son gerçekleşen değerle önceki tahminin ortalamasıdır: 10 ile 6'nın ortalaması 8, 8 ile 4'ün ortalaması 6 olur. Formül açıldığında eski tahminlerin ağırlığı üstel olarak azalır. SRTF her an kalan süresi en kısa olan prosesi seçer: örnekte $t = 1$'de P2 gelir, kalan 4 birimi P1'in kalan 7 biriminden kısa olduğu için P1 kesilir. P2 5'te bitince en kısa iş P4'tür (5–10), sonra P1 (10–17) ve P3 (17–26).
- **Öncelikli zamanlama.** Örnekteki beş proses aynı anda gelmiş kabul edilir; varış zamanları da eklenirse, her an gelmiş olanlar içinden en yüksek öncelikli olan seçilir. Kesintisiz çalıştığı için ortalama bekleme yüksek çıkabilir. Düşük öncelikli bir proses hiç CPU alamayabilir (açlık); çözüm, bekleme süresi uzadıkça önceliği geçici olarak artırmaktır (aging).
- **RR ve zaman dilimi.** $q = 4$ örneğinde kuyruk sırası P1, P2, P3'tür. P1 4 birim çalışıp kuyruğun sonuna gider; P2 3 birimde biter (7), P3 de 10'da biter; P1 kalan 20 birimi 4'er birimlik dilimlerle 30'a kadar tamamlar. P1, 4'ten 10'a kadar 6 birim bekler; P2 4, P3 7 birim bekler. RR, SJF'den daha yüksek ortalama dönüş süresi ama daha iyi yanıt süresi verir ve her prosesin er geç CPU alacağını garanti eder. $q = 1$ ve 10 birimlik patlama 9 bağlam değişimi gerektirir; bu yüzden $q$, proseslerin çoğunun patlama süresine göre seçilmelidir.
- **Çok seviyeli kuyruklar.** Tek kuyruk ve tek algoritma bir şeyi kazanırken başka bir şeyi kaybettirir. Çok seviyeli kuyrukta etkileşimli (ön plan) prosesler RR, toplu (arka plan) prosesler FCFS ile çalışabilir; kuyruklar arasında sabit öncelik ya da zaman dilimi paylaşımı kullanılır. Kitaptaki örnekte en üstte sistem prosesleri, en altta (şakayla) öğrenci prosesleri vardır. Proses bir kuyruğa kalıcı atanırsa açlık, hatta iş birliği yapan proseslerde kilitlenme gibi sorunlar doğabilir; MLFQ bu yüzden prosesin kuyruklar arasında taşınmasına izin verir. Örnekte yeni iş Q0'a girer ve 8 ms alır; bitmezse Q1'e iner ve 16 ms daha alır; yine bitmezse Q2'ye (FCFS) iner.
- **Çok işlemcili zamanlama.** Simetrik çok işlemcilikte (Windows ve Unix sistemlerinde de kullanılır) bir proses bir kez CPU 0'da, bir sonraki sefer CPU 1'de çalışabilir; bu önbellek tutarlılığı sorununa yol açar. Affinity, prosesin üzerinde çalıştığı işlemciye ve o işlemcinin yakın bellek bölgesine bağlı kalmasıdır: hard affinity'de proses hep aynı işlemcide kalır, soft affinity'de zaman zaman başka işlemciye geçebilir. Yük dengesizliğinde push migration yüklü işlemcideki işi boş işlemciye iter, pull migration'da boş işlemci kendisi iş çeker.
- **Gerçek zamanlı sistemler.** Gerçek zamanlı sistemde doğruluk yalnız sonuca değil, sonucun ne zaman üretildiğine de bağlıdır. Periyodik bir kod bloğu (ör. her 50 ms'de sıcaklık denetimi) her seferinde gecikmeden ve tutarlı biçimde çalışmalıdır. Bir olay olduğunda önce kesmenin türü anlaşılır ve çalışan iş durdurulur (interrupt latency), sonra çatışma evresinde çekirdekte çalışan işlem kesilir ve düşük öncelikli işlemin tuttuğu kaynaklar bırakılır, ardından yüksek öncelikli işlem CPU'ya verilir (dispatch). Bu gecikmelerin toplamı son teslimden düşülür; kalan süre görevin çalışma bütçesidir.
- **RM, EDF ve DM örnekleri.** P1 ($p=50, t=20$), P2 ($p=100, t=35$) kümesinde RM tüm son teslimleri karşılar ve CPU %75 doludur. P1 ($p=50, t=25$), P2 ($p=80, t=35$) kümesinde $U = 0{,}9375 > 0{,}828$ olduğu için garanti yoktur ve RM'de P2 80'deki son teslimini kaçırıp 85'te biter. Aynı kümede EDF, 50'de P2'nin son teslimi (80) P1'in ikinci işininkinden (100) erken olduğu için P2'yi kesmez ve tüm son teslimleri karşılar. P1 ($p=4, t=2$), P2 ($p=6, t=3$) kümesinde $U = 1$'dir; RM'de P2 6'daki son teslimini kaçırır, EDF'de tüm son teslimler karşılanır. P1 ($p=10, t=3, d=10$), P2 ($p=20, t=6, d=8$) kümesinde RM P1'e öncelik verir ve P2 9'da biterek son teslimi (8) kaçırır; DM P2'ye öncelik verir (0–6), P1 6–9'da biter.
- **LLF ve orantılı paylaşım.** $t = 0$'da A (son teslim 10, kalan 8) ve B (son teslim 9, kalan 2) için EDF B'yi, LLF ise laxity'si 2 olan A'yı seçer. Çalışan işin laxity'si sabit kalır, bekleyenlerinki azalır; laxity'ler eşitlenince iki iş sürekli birbirini keser (thrashing). Orantılı paylaşımda 100 paydan A 50, B 15, C 20 alırsa 15 pay boştur; 30 pay isteyen yeni D reddedilir, 15 pay isteyen D kabul edilir.
- **Öncelik terslenmesi.** L kilidi tutarken $t = 1$'de H ve M gelir. Kalıtım yokken M, L'yi keser (1–5), L 5–6'da kilidi bırakır, H ancak 6'da çalışır: H 5 birim bekler. Kalıtımla L, H'nin önceliğini devralır, M onu kesemez; L 2'de kilidi bırakır, H 2–3'te çalışır, sonra M çalışır: H yalnız 1 birim bekler. İş bitince öncelikler eski hâline döner.
- **Değerlendirme ve kilitlenme.** Algoritmalar deterministik modelleme, kuyruk modelleri (Little formülü) ve simülasyonla değerlendirilir; işletim sistemi yayına alınmadan önce farklı proses ve patlama süreleriyle test durumları çalıştırılır. Dönemin akışında prosesler oluşturuldu, haberleştirildi, senkronize edildi ve zamanlandı; bu adımlardan birinde yanlış yapılırsa kilitlenme ortaya çıkabilir. Dört koşuldan biri kırılırsa kilitlenme olmaz; genel amaçlı işletim sistemleri önleme ve kaçınmanın maliyetinden dolayı kilitlenmeyi göz ardı eder.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
