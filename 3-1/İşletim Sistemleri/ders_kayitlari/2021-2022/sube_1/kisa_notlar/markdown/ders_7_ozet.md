# Ders 7 Çalışma Özeti

## Genel Konular

- Dersin tarihi 7 Aralık 2021 Salı. Ders çevrim içi (Zoom) yapıldı; slaytlar Silberschatz, Galvin ve Gagne, *Operating System Concepts* 9. baskıdandır.
  - Asıl anlatım yaklaşık 00:08:04'te başlar; öncesi bekleme. 00:45 ile 00:52 arası ara verildi.
  - Slayt 5.35'ten (Readers-Writers) 6.19'a (öncelikli zamanlama örneği) kadar işlendi.
  - Duyurular: ikinci vize yapılacak, tarihi ve biçimi sonra ilan edilecek.
- Senkronizasyonun klasik problemleri (devam)
  - Okuyucu-yazıcı (readers-writers) problemi: kısa tekrar, `rw_mutex`, `mutex` ve `read_count` ile okuyucu öncelikli çözüm, açlık (starvation) riski.
  - Yemek yiyen filozoflar (dining philosophers) problemi: tek tek çubuk alan naif çözüm ve kilitlenme (deadlock), kilitlenmeyi önleme yolları.
- Semaforların yanlış kullanımı ve monitörler (monitors)
  - Monitör yapısı, koşul değişkenleri (condition variables), `x.wait()` ve `x.signal()`.
  - Signal-and-wait ve signal-and-continue seçenekleri.
  - Monitörle filozof problemi çözümü (`pickup`, `putdown`, `test`).
  - Monitörün semaforla gerçeklenmesi, monitörde bekleyen süreçlerin devam ettirilme sırası (FCFS, koşullu bekleme `x.wait(c)`).
- İşletim sistemlerinde senkronizasyon örnekleri: Solaris (adaptive mutex, turnstile), Linux (atomik tamsayı, spinlock, çekirdekte preemption'ı kapatma).
- CPU zamanlama (CPU scheduling) giriş
  - CPU-G/Ç burst döngüsü, CPU burst süresi dağılımı.
  - Kısa vadeli zamanlayıcı, zamanlama kararının verildiği dört durum, kesmeli (preemptive) ve kesmesiz (nonpreemptive) zamanlama.
  - Dağıtıcı (dispatcher) ve dağıtım gecikmesi (dispatch latency).
  - Zamanlama kriterleri: CPU kullanımı, verim (throughput), dönüş süresi (turnaround), bekleme süresi, yanıt süresi.
  - Algoritmalar: FCFS, SJF, sonraki CPU burst tahmini (üstel ortalama), SRTF (shortest remaining time first), öncelikli zamanlama (priority scheduling) ve yaşlandırma (aging).

## Hocanın Özellikle Vurguladığı Kısımlar

- Öncelik koyan her çözümde açlık riski vardır.
  - Okuyucu-yazıcı çözümünde okuyuculara ya da yazıcılara öncelik verildiğinde öteki taraf aç kalabilir. Öncelik mekanizması kuruluyorsa açlığı önleyen bir kontrol de konmalıdır.
- Filozofların önce sol sonra sağ çubuğu alması kilitlenmeye götürür.
  - Herkes sol çubuğu alıp kesilirse (preempt) sağda alınacak çubuk kalmaz. Hold-and-wait, preemption yokluğu ve döngüsel bekleme (circular wait) birlikte oluşur.
- Semaforlar ve monitörler doğru kullanılmazsa aynı sorunlar çıkar.
  - `wait`/`signal` sırasını ters yazmak, çıkışta yine `wait` demek ya da birini unutmak kilitlenme ya da açlık doğurur. Monitör kolaylık sağlar ama yanlış kullanımda aynı hatalar kalır.
- Monitörle filozof çözümünde kilitlenme yoktur ama açlık hâlâ mümkündür.
  - Hoca nedenini ve çözümünü öğrencilerin düşünmesine bıraktı.
- Kullanılan kütüphanenin signal-and-wait mi signal-and-continue mi uyguladığını bilmek gerekir.
- FCFS'de öndeki uzun bir iş bekleme süresini çok büyütür (konvoy etkisi).
- SJF ortalama bekleme süresini en aza indirir, ama sonraki burst süresi önceden bilinemez; tahmin edilir.
- CPU kullanımı en büyük istenir ama yüzde 100 olsun istenmez.
  - Ani yük için pay bırakılmalıdır (araba hep son hızda sürülmez benzetmesi).

## Kısa Tekrar Notları

- Okuyucu-yazıcı: `rw_mutex = 1`, `mutex = 1`, `read_count = 0`. Yazıcı yalnız `rw_mutex` bekler. İlk okuyucu `rw_mutex` alır, son okuyucu bırakır; `read_count` erişimi `mutex` ile korunur.
- Filozoflar: 5 filozof, 5 çubuk (`chopstick[5]`, hepsi 1). Çözüm yolları: en çok 4 filozof masada, iki çubuğu kritik bölgede birlikte alma, asimetrik alma sırası.
- Monitör: soyut veri tipi; içinde aynı anda yalnız bir süreç etkin olur. Koşul değişkeninde bekleyen yoksa `signal` etkisizdir (semafordan farkı).
- Solaris adaptive mutex: kilidi tutan iş parçacığı başka CPU'da çalışıyorsa döner (spin), çalışmıyorsa uyur.
- Zamanlama kararı: 1) running → waiting, 2) running → ready, 3) waiting → ready, 4) sonlanma. Yalnız 1 ve 4 ise kesmesiz.
- Dispatcher: bağlam değişimi, kullanıcı moduna geçiş, programın doğru yerine atlama.
- Bekleme süresi = hazır kuyruğunda geçen süre. Dönüş süresi = gönderimden bitişe.
- FCFS (24, 3, 3): sıra P1, P2, P3 ise ortalama bekleme 17; P2, P3, P1 ise 3.
- SJF (6, 8, 7, 3): ortalama bekleme 7.
- Tahmin: $\tau_{n+1} = \alpha\, t_n + (1-\alpha)\,\tau_n$.
- SRTF örneği: ortalama bekleme 6,5. Öncelik örneği: ortalama bekleme 8,2.
- Açlığın çözümü yaşlandırma: bekledikçe önceliği artırmak.

## Detaylı Açıklamalar

- **Okuyucu-yazıcı problemi.** Bir veri kümesine eşzamanlı süreçler erişir. Okuyucular yalnız okur, yazıcılar hem okuyup hem yazabilir (ekrandan, 00:10:00). Aynı anda birden çok okuyucu okuyabilmeli, yazıcı ise tek başına erişmelidir. Kitaptaki okuyucu öncelikli çözümde yazıcı `wait(rw_mutex)` ile girer, yazar ve `signal(rw_mutex)` ile çıkar (ekrandan, 00:05:00). Okuyucu önce `mutex` altında `read_count`'u artırır; ilk okuyucuysa `rw_mutex`'i alır, sonra `mutex`'i bırakıp okur. Çıkışta yine `mutex` altında `read_count`'u azaltır, son okuyucuysa `rw_mutex`'i bırakır. Hoca, günümüz işletim sistemlerinin bu iş için hazır okuyucu-yazıcı kilitleri (reader-writer lock) sağladığını, Pthreads'te de bulunduğunu belirtti.

- **Yemek yiyen filozoflar.** Yuvarlak masada beş filozof ve aralarında beş çubuk vardır; ortada pirinç kâsesi paylaşılan veridir (ekrandan, 00:15:00). Filozof düşünür, acıkır, yemek için iki yanındaki çubuğu birer birer alır, yedikten sonra ikisini bırakır. Problem bilgisayar sistemlerinde birden çok paylaşılan kaynağa birlikte ihtiyaç duyulan durumların modelidir. Filozof $i$ önce `chopstick[i]`, sonra `chopstick[(i+1) % 5]` için `wait` yaparsa ve herkes ilk çubuğu alıp kesilirse kimse ikinciyi alamaz: kilitlenme. Slayttaki önlemler (ekrandan, 00:20:00): masada en çok 4 filozof bulundurmak (hoca bunu "başı ağrıyanın başını kesmek" diye niteledi), iki çubuğu ancak ikisi de boşsa ve alma işlemini kritik bölgede (atomik) yaparak almak, asimetrik çözüm (tek numaralı önce sol, çift numaralı önce sağ çubuğu alır). Hoca asimetrik yapının bazı süreçlere örtük öncelik verebileceğine dikkat çekti.

- **Semaforların yanlış kullanımı ve monitörler.** Semafor işletim sisteminin sağladığı bir mekanizmadır ama doğru kullanımı programcının sorumluluğundadır. `signal` ile girip `wait` ile çıkmak, iki kez `wait` demek ya da birini unutmak kilitlenmeye ya da açlığa yol açar; bu hatalar her zaman hemen fark edilmez. Monitör, yüksek seviyeli dillerde sınıfa benzeyen bir soyutlamadır: paylaşılan değişkenler, onlara erişen prosedürler ve ilklendirme kodu (ekrandan, 00:25:00). Monitör içinde aynı anda yalnız bir süreç etkin olur. Koşul değişkenlerinde `x.wait()` çağıranı askıya alır, `x.signal()` bekleyen bir süreci uyandırır; bekleyen yoksa `signal`'ın hiçbir etkisi olmaz. P, `x.signal()` çağırdığında Q `x.wait()` içinde bekliyorsa iki seçenek vardır (ekrandan, 00:30:00): signal-and-wait (P, Q monitörden çıkana ya da başka bir koşulda beklemeye geçene kadar bekler) ve signal-and-continue (Q, P çıkana ya da başka bir koşulda beklemeye geçene kadar bekler). Concurrent Pascal'da P `signal` sonrası hemen monitörden çıkar; Mesa, C# ve Java da monitör sunar.

- **Monitörle filozof çözümü.** `enum {THINKING, HUNGRY, EATING} state[5]` ve `condition self[5]` tutulur. `pickup(i)` durumu HUNGRY yapar ve `test(i)` çağırır; filozof yiyemiyorsa `self[i].wait()` ile bekler. `putdown(i)` durumu THINKING yapar ve iki komşu için `test` çağırır. `test(i)`, solundaki ve sağındaki komşu yemiyorsa ve kendisi açsa durumu EATING yapar. Başlangıçta herkes THINKING'dir. Bu çözümde kilitlenme yoktur ama açlık mümkündür.

- **Monitörde devam sırası.** Bir koşulda birden çok süreç beklerken `signal` gelirse en basit seçim FCFS'dir; ama çoğu zaman yeterli değildir. `x.wait(c)` biçimindeki koşullu bekleme ile `c` öncelik numarası verilir, en küçük numaralı süreç önce devam eder (ekrandan, 00:35:00). Hoca örnek olarak kaynağı en kısa süre kullanacak sürece öncelik verilebileceğini söyledi.

- **Solaris ve Linux.** Solaris kısa kod parçalarını korumak için adaptive mutex kullanır (ekrandan, 00:40:00): standart bir spinlock olarak başlar; kilidi tutan iş parçacığı başka bir CPU'da çalışıyorsa döner, çalışmayan bir iş parçacığı tutuyorsa bloklanıp uyur. Uzun kod bölümleri için okuyucu-yazıcı kilitleri, bekleyenleri sıralamak için turnstile kullanılır. Linux semafor, atomik tamsayı, spinlock ve okuyucu-yazıcı kilitlerinin iki sürümünü sağlar; tek işlemcili sistemde spinlock yerine çekirdek preemption'ı kapatılıp açılır. <!-- BELİRSİZ: altyazıda "tek işlemci değilseniz" geçiyor; kitapta bu yöntem tek işlemcili sistem içindir. -->

- **CPU zamanlama temelleri.** Süreç çalışması CPU burst ve G/Ç burst'lerinin döngüsüdür (ekrandan, 00:55:00). G/Ç burst'leri baskınsa süreç I/O-bound, CPU kullanımı baskınsa CPU-bound'dur. CPU burst süresi histogramında kısa burst'ler (yaklaşık 8 ms altı) çok daha sıktır; daha hızlı işlemcide grafik sola kayar ama bu biçim değişmez. Kısa vadeli zamanlayıcı hazır kuyruğundan bir süreç seçer. Karar dört durumda verilir (ekrandan, 01:00:00); yalnız 1 (running → waiting) ve 4 (sonlanma) durumlarında karar veriliyorsa zamanlama kesmesizdir, öteki durumlarda kesmelidir. Kesmeli zamanlamada paylaşılan veriye erişim, çekirdek modunda preemption ve kritik işletim sistemi işleri sırasında gelen kesmeler düşünülmelidir. Seçimden sonra bağlam değişimi, kullanıcı moduna geçiş ve programın doğru yerden başlatılması dispatcher'ın işidir; bunun süresi dispatch latency'dir. Hoca zamanlayıcı-dağıtıcı ayrımını yönlendirme (routing) ile iletme (forwarding) ayrımına benzetti.

- **Zamanlama kriterleri.** CPU kullanımı ve verim en büyüklenir; dönüş, bekleme ve yanıt süreleri en küçüklenir (ekrandan, 01:05:00). Dönüş süresi çalışma süresini de içerdiği için zamanlayıcının etkileyemediği bir kısım taşır; bu yüzden zamanlayıcıyı değerlendirmede bekleme süresi kullanılır. Yanıt süresi etkileşimli sistemlerde önemlidir (fareyle tıklanınca pencerenin açılma hızı).

- **FCFS.** P1, P2, P3 burst'leri 24, 3, 3; sıra P1, P2, P3 ise beklemeler 0, 24, 27 ve ortalama $51/3 = 17$. Sıra P2, P3, P1 ise Gantt 0-3 P2, 3-6 P3, 6-30 P1; beklemeler P1 = 6, P2 = 0, P3 = 3, ortalama 3 (ekrandan, 01:10:00). Kısa süreçlerin uzun bir sürecin arkasında beklemesi konvoy etkisidir.

- **SJF ve burst tahmini.** P1-P4 burst'leri 6, 8, 7, 3 iken sıra P4, P1, P3, P2 olur; beklemeler P1 = 3, P2 = 16, P3 = 9, P4 = 0, ortalama $28/4 = 7$. Sonraki burst üstel ortalama ile tahmin edilir: $\tau_{n+1} = \alpha\, t_n + (1-\alpha)\,\tau_n$. $\alpha = 0$ gerçekleşeni yok sayar; $\alpha = 1/2$ ikisine eşit ağırlık verir. Slayttaki örnekte $\tau_0 = 10$, $\alpha = 1/2$; burst'ler 6, 4, 6, 4, 13, 13, 13 iken tahminler 10, 8, 6, 6, 5, 9, 11, 12 olur (ekrandan, 01:15:00).

- **SRTF.** Varışları 0, 1, 2, 3 ve burst'leri 8, 4, 9, 5 olan P1-P4 için Gantt: 0-1 P1, 1-5 P2, 5-10 P4, 10-17 P1, 17-26 P3. Beklemeler P1 = $10-1 = 9$, P2 = 0, P3 = $17-2 = 15$, P4 = $5-3 = 2$; ortalama $26/4 = 6{,}5$.

- **Öncelikli zamanlama.** Her sürece bir tamsayı öncelik verilir; kitapta küçük sayı yüksek önceliktir (ekrandan, 01:20:00). Kesmeli ya da kesmesiz olabilir. SJF, önceliği tahmini sonraki burst'ün tersi olan bir öncelikli zamanlamadır. Sorun açlıktır (hoca 1973'te kapatılan bir MIT IBM 7094 sisteminde 1967'den beri bekleyen iş bulunduğu anekdotunu anlattı). Çözüm yaşlandırmadır: bekleyen sürecin önceliği belli aralıklarla artırılır. Örnek (ekrandan, 01:25:00): burst/öncelik P1 10/3, P2 1/1, P3 2/4, P4 1/5, P5 5/2. Gantt 0-1 P2, 1-6 P5, 6-16 P1, 16-18 P3, 18-19 P4; beklemeler 6, 0, 16, 18, 1, ortalama $41/5 = 8{,}2$.

- **Ders sonrası not:** Hoca Linux çekirdeğinin "3 serisiyle beraber, yani 2.6'dan sonra" tam kesmeli olduğunu söyledi; kitapta tam kesmeli çekirdek 2.6 sürümüyle gelir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
