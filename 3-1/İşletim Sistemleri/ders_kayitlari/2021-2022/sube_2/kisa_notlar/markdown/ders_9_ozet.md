# Ders 9 Çalışma Özeti

## Genel Konular

- Dersin tarihi 7 Aralık 2021 Salı. Ders çevrim içi yapıldı (ekran paylaşımı ve köşede hocanın kamerası).
  - Asıl anlatım yaklaşık 00:10'da başlar. İlk dakikalar katılımcı beklemedir. 00:49 ile 01:01 arasında ara verildi. Ders yaklaşık 01:23'te bitiyor.
  - Slaytlar Silberschatz, Galvin ve Gagne, *Operating System Concepts*, 9. baskı (karelerden). Ders slayt 5.36 civarından başlayıp Bölüm 6'nın öncelikli zamanlama örneğinde bitti.
- Readers-Writers (okuyucu-yazıcı) problemi (tekrar ve devam)
  - Ortak bir veri kümesine (ör. veri tabanı) bazı süreçler okumak, bazıları yazmak için erişir. Erişim, veriyi tutarsız (inconsistent) bırakmayacak biçimde sıraya sokulmalıdır.
  - Kitaptaki çözüm iki semafor kullanır: ortak veriye erişim için `rw_mutex`, `read_count` değişkenini korumak için `mutex`.
  - Yazıcı yapısı (ekrandan, 00:05:00): `wait(rw_mutex); ... yazma ... signal(rw_mutex);`
  - Varyasyonlar (ekrandan, 00:15:00): birinci varyasyon okuyucuları, ikinci varyasyon yazıcıları önceliklendirir. İkisinde de açlık (starvation) olabilir. Bazı sistemlerde çekirdek reader-writer kilitleri sunar.
- Dining Philosophers (yemek yiyen filozoflar) problemi
  - Beş filozof, ortada bir pilav kâsesi, beş tabak, beş çubuk (chopstick). Durumlar: düşünme, acıkma, yeme.
  - Basit semafor çözümü (ekrandan, 00:20:00): önce `chopstick[i]`, sonra `chopstick[(i+1)%5]` alınır, yenir, ikisi de bırakılır.
  - Herkes aynı anda acıkıp solundaki çubuğu alırsa kilitlenme (deadlock) olur. Dört koşulun hepsi sağlanır: karşılıklı dışlama, tut ve bekle (hold and wait), kaynakta kesinti yok (no preemption), döngüsel bekleme (circular wait).
  - Önerilen çareler: masaya dört kişi oturtmak, iki çubuğu tek bir kritik bölgede birlikte almak, asimetrik çözüm.
- Semaforların kullanım sorunları ve monitörler
  - Semafor mekanizmasını işletim sistemi sağlar ama doğru kullanımı programcının sorumluluğudur. `wait`/`signal` sırasını değiştirmek, birini unutmak deadlock ya da açlığa yol açar.
  - Monitör (ekrandan, 00:25:00): üst seviye soyut veri tipi. İç değişkenlere yalnız monitör prosedürleri erişir. Monitör içinde aynı anda yalnız bir süreç etkindir.
  - Koşul değişkenleri (condition variables): `x.wait()` çağıranı askıya alır, `x.signal()` bekleyen bir süreci sürdürür. Bekleyen yoksa `signal` hiçbir etki yapmaz.
  - Signal and wait ve signal and continue yaklaşımları.
  - Dining Philosophers monitör çözümü (ekrandan, 00:30:00): `state[5]` (THINKING, HUNGRY, EATING) ve `condition self[5]`; `pickup`, `putdown`, `test` prosedürleri. Deadlock yok, açlık hâlâ mümkün.
  - Monitörün semaforla gerçeklenmesi; birden fazla bekleyen varken sürdürülecek sürecin seçimi (FCFS ya da öncelik).
- Senkronizasyon örnekleri (ekrandan, 00:35:00): Solaris, Windows, Linux, Pthreads
  - Solaris adaptive mutex: kilit sahibi başka bir CPU'da çalışıyorsa spinlock ile beklenir, çalışmıyorsa bekleyen uyutulur.
  - Linux: tam kesintili (fully preemptive) çekirdek, semafor, spinlock, iki tür reader-writer kilidi, atomik tamsayılar; tek CPU'da spinlock yerine çekirdek kesintisini kapatıp açma.
- Bölüm 6: CPU Zamanlama (ekrandan, 00:40:00)
  - CPU zamanlama, kısa vadeli zamanlayıcının (short-term scheduler) işidir.
  - CPU-G/Ç burst döngüsü; CPU-bound ve I/O-bound süreçler; burst süresi histogramı.
  - Zamanlama kararının verildiği dört an; kesintisiz (nonpreemptive) ve kesintili (preemptive) zamanlama (ekrandan, 00:45:00).
  - Dispatcher ve dispatch latency.
  - Zamanlama ölçütleri (ekrandan, 00:50:00): CPU kullanımı, throughput, turnaround time, waiting time, response time.
  - Algoritmalar: FCFS, SJF, üstel ortalama ile burst tahmini, SRTF, öncelikli zamanlama, aging.
- Duyurular: ikinci vize yapılacak; biçimi daha sonra duyurulacak.

## Hocanın Özellikle Vurguladığı Kısımlar

- Okuyucu öncelikli Readers-Writers çözümünde deadlock yoktur ama açlık vardır.
  - Yazıcı öncelikli çözümde de açlık vardır. Çare, uzun süre bekleyene bir noktadan sonra sıra vermektir.
- Dining Philosophers bir metafordur.
  - Ortak kaynakları ilkel (primitive) yollarla kullanan her sistemde benzer bir sorun çıkabilir.
- Monitör içinde herhangi bir anda yalnız bir süreç etkin olabilir.
  - Signal sonrasında P ve Q'dan hangisinin devam edeceği bu yüzden tanımlanmalıdır. Kullandığınız kütüphanenin hangi yaklaşımı (signal and wait / signal and continue) seçtiğine bakın.
- Öncelik olan her yerde açlık tehlikesi vardır.
  - Çözüm aging'dir: bekledikçe önceliği yükseltmek.
- CPU'nun sürekli %100 kullanılması istenmez.
  - 220 km/s yapan bir arabayı sürekli 220 ile sürmeyiz, çünkü acil durumda hızlanacak pay kalmaz. Sistem %100'e izin vermeli ama tasarım oraya çıkmayacağını öngörmelidir.
- FCFS'de geliş sırası ortalama bekleme süresini çok etkiler.
  - Uzun bir işin arkasında kalan kısa işler konvoy etkisi yaratır. CPU kullanımı da düşer, çünkü I/O-bound süreçler G/Ç isteğini başlatamaz.
- SJF ortalama bekleme süresi açısından en iyisidir ama bir sonraki burst süresi bilinmez; tahmin edilir.

## Kısa Tekrar Notları

- Readers-Writers: `rw_mutex` ortak veri için, `mutex` `read_count` için. Okuyucu önceliği deadlock'suz ama açlıklı.
- Dining Philosophers basit çözümü herkes aynı anda acıkınca deadlock'a girer.
- Monitör: soyut veri tipi, aynı anda tek etkin süreç, koşul değişkenleri `wait`/`signal`.
- Koşul değişkeninde bekleyen yoksa `signal` etkisizdir (semafordan farkı).
- Monitörlü filozof çözümü: deadlock yok, açlık var.
- Solaris adaptive mutex: sahip çalışıyorsa spin, değilse uyut.
- Zamanlama kararı anları: (1) running→waiting, (2) running→ready, (3) waiting→ready, (4) sonlanma. Yalnız 1 ve 4 ise nonpreemptive.
- Dispatcher: bağlam değişimi, kullanıcı moduna geçiş, programı doğru yerden sürdürme. Bunun süresi dispatch latency.
- Ölçütler: CPU kullanımı ve throughput büyütülür; turnaround, waiting ve response time küçültülür.
- FCFS (24, 3, 3): sıra P1,P2,P3 ise ortalama bekleme 17; P2,P3,P1 ise 3.
- SJF (6, 8, 7, 3): sıra P4,P1,P3,P2; ortalama bekleme 7.
- Üstel ortalama: $\tau_{n+1} = \alpha t_n + (1-\alpha)\tau_n$, genelde $\alpha = 1/2$.
- SRTF örneği: ortalama bekleme 6,5.
- Öncelik örneği (5 süreç): ortalama bekleme 8,2.

## Detaylı Açıklamalar

- **Readers-Writers.** Yazıcı yalnız `rw_mutex` ile bekler, yazar ve `signal` ile çıkar. Okuyucu tarafı daha karmaşıktır, çünkü okuyucular önceliklidir. Okuyucu `read_count` üzerinde değişiklik yapacağı için önce `mutex` alır. Ortak alana erişmek için `rw_mutex` gerekir. Bu engel geçildikten sonra başka okuyucular da `read_count`u değiştirebilsin diye `mutex` bırakılır. Okuma bitince `read_count` yeniden değişeceği için yine `mutex` ile korunur. İş tamamen bitince başkaları da kritik bölgeye girebilsin diye `rw_mutex` bırakılır. Bu çözümde deadlock olmaz ama yazıcılar aç kalabilir.
- **Dining Philosophers.** Her filozofun yemek için hem solundaki hem sağındaki çubuğa ihtiyacı vardır. Bir filozof iki çubuğu alınca iki komşusu yiyemez. Komşular düşünürken basit çözüm çalışır. Ama hepsi aynı anda acıkıp solundaki çubuğu alırsa, bir adım sonra kimse sağındakini alamaz. Süreçler kesilebilir ama kaynaklar kesilemez: filozof aldığı çubuğu bırakmadan ikincisini bekler. Böylece kilitlenmenin dört koşulu birden sağlanır. Masaya dört kişi oturtmak "başı ağrıyanın başını kesmek" gibi bir çözümdür. İki çubuğu tek bir kritik bölge içinde birlikte almak bir seçenektir. Tek ve çift numaralı filozoflara sırayla izin vermek ise dengesizlik getirir: beş filozofta bir turda üç, bir turda iki kişi yarışır.
- **Monitörler.** Monitör, sınıfa benzer bir yapıdır: ortak değişkenler, bunlara erişen prosedürler ve kurucuya benzeyen bir başlatma kodu. Bazı senkronizasyon şemaları yalnız bu yapıyla kurulamaz; bu yüzden koşul değişkenleri eklenir. P süreci `x.signal()` yaptığında Q süreci `x` üzerinde bekliyorsa, ikisi aynı anda etkin olamaz. Signal and wait yaklaşımında P bekler, Q devam eder. Signal and continue yaklaşımında P monitörden çıkana kadar çalışır, sonra Q başlar. İki yaklaşımın da gerçeklemeleri vardır.
- **Monitörlü filozof çözümü.** `pickup(i)` durumu HUNGRY yapar, `test(i)` çağırır, EATING olamadıysa `self[i].wait` ile bekler. `putdown(i)` durumu THINKING yapar ve iki komşuyu `test` eder. `test(i)`, iki komşu da yemiyorsa ve filozof açsa durumu EATING yapar ve `self[i].signal` çağırır. Başlangıçta herkes THINKING durumundadır. Filozof yemeden önce `pickup`, yedikten sonra `putdown` çağırır. Sürekli yiyen komşular yüzünden bir filozof uzun süre bekleyebilir. Açlıksız bir çözüm düşünmek derste ödev gibi bırakıldı.
- **CPU-G/Ç burst döngüsü.** Süreç, CPU burst ve G/Ç burst'lerinin art arda gelmesinden oluşur. CPU burst'leri uzunsa süreç CPU-bound, G/Ç burst'leri fazlaysa I/O-bound sayılır. Histogramda kısa burst'ler çok daha sıktır; tepe yaklaşık 0-8 aralığındadır. Hızlı işlemcide eğri daralır, yavaş işlemcide sağa kayar ama genel karakter değişmez.
- **Dispatcher.** Zamanlayıcı yalnız seçim yapar. Hoca bunu ağlardaki routing (paketin nereye gideceğine karar) ile forwarding (paketi ilgili arayüzün tamponuna koyma) ayrımına benzetti. Bağlam değişimini, kullanıcı moduna geçişi ve programın sürdürülmesini dispatcher yapar.
- **FCFS.** P1=24, P2=3, P3=3 (ekrandan, 01:05:00). Sıra P1,P2,P3 ise Gantt: P1 [0-24], P2 [24-27], P3 [27-30]. Bekleme: 0, 24, 27; ortalama $(0+24+27)/3 = 17$. Sıra P2,P3,P1 ise bekleme P1=6, P2=0, P3=3; ortalama 3.
- **SJF ve tahmin.** P1=6, P2=8, P3=7, P4=3 için sıra P4 [0-3], P1 [3-9], P3 [9-16], P2 [16-24]. Bekleme 3, 16, 9, 0; ortalama 7. Burst bilinmediği için üstel ortalama kullanılır. $\alpha=1$ ise yalnız son gerçek burst, $\alpha=0$ ise yalnız eski tahmin hesaba katılır. $\tau_0=10$ ve gerçek burst'ler 6, 4, 6, 4, 13, 13, 13 iken tahminler 10, 8, 6, 6, 5, 9, 11, 12 olur.
- **SRTF.** SJF'nin kesintili hâlidir (ekrandan, 01:15:00). Gantt: P1 [0-1], P2 [1-5], P4 [5-10], P1 [10-17], P3 [17-26]. Bekleme: P1 $10-1=9$, P2 $1-1=0$, P3 $17-2=15$, P4 $5-3=2$; ortalama $26/4 = 6{,}5$.
- **Öncelikli zamanlama.** Her sürece bir tamsayı öncelik atanır; kitapta küçük sayı yüksek öncelik demektir. SJF ve SRTF birer öncelikli zamanlamadır. Öncelik, kullanıcıya göre ya da dinamik olarak da belirlenebilir. Açlığa karşı aging uygulanır: 1-127 aralığında 15 dakikada bir öncelik artırılırsa en düşük öncelikli süreç yaklaşık 32 saatte en yüksek önceliğe çıkar. Beş süreçli örnekte (burst 10, 1, 2, 1, 5) çalışma sırası P2, P5, P1, P3, P4'tür; bekleme 6, 0, 16, 18, 1; ortalama $41/5 = 8{,}2$.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
