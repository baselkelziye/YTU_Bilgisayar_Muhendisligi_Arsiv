# Ders 5 Çalışma Özeti

## Genel Konular

- Dersin tarihi 13 Aralık 2022 Salı. Ders çevrim içi yapıldı; ekranda yalnız slaytlar görünüyor.
  - Kaydın ilk 8,5 dakikası sessizdir; anlatım yaklaşık 00:08:36'da başlar.
  - Kaynak: Silberschatz, Galvin ve Gagne, *Operating System Concepts* (9. baskı), Bölüm 7 "Deadlocks" (slayt 7.1'den 7.31-7.33'e kadar).
- Kilitlenme (deadlock) ile başa çıkma yaklaşımları
  - Olmasını engellemek (prevention ya da avoidance), olmasına izin verip fark etmek ve çözmek (detection ve recovery), ya da tamamen görmezden gelmek.
- Sistem modeli
  - Kaynaklar $R_1, R_2, \dots, R_m$; her $R_i$ kaynağının $W_i$ kopyası (instance) olabilir.
  - Süreçler $P_1, \dots, P_n$; bir süreç kaynağı ister (request), kullanır (use), bırakır (release).
- Kilitlenmenin dört şartı (dördü aynı anda sağlanmalı)
  - Karşılıklı dışlama (mutual exclusion), tut ve bekle (hold and wait), kesintisizlik (no preemption), döngüsel bekleme (circular wait).
- Kaynak atama grafı (resource-allocation graph, RAG)
  - Süreç daire, kaynak kare; karenin içindeki noktalar kopya sayısıdır.
  - İstek kenarı (request edge) $P_i \to R_j$, atama kenarı (assignment edge) $R_j \to P_i$.
  - Üç örnek graf: döngüsüz graf, kilitlenmeli graf, döngüsü olup kilitlenmesi olmayan graf.
- Kilitlenme önleme (deadlock prevention): dört şarttan birini kırmak.
- Kilitlenmeden kaçınma (deadlock avoidance)
  - Güvenli durum (safe state) ve güvenli sıra.
  - Tek kopyalı kaynaklar için talep kenarlı (claim edge) kaynak atama grafı.
  - Çok kopyalı kaynaklar için Banker algoritması: veri yapıları, güvenlik algoritması ve sayısal örnek.
- Bölümün geri kalanı (detection, recovery) derste işlenmedi; okunması istendi. Sonraki konu Bölüm 8, bellek yönetimi (paging, segmentation).

## Hocanın Özellikle Vurguladığı Kısımlar

- Kilitlenme belli bir süreç grubu arasında oluşur.
  - "R2'de kilitlenme var" demek yanlıştır. Doğru ifade "P1, P2 ve P3 arasında kilitlenme var" gibidir.
- Kaynak bir şey istemez; isteyen ve eylem yapan her zaman süreçtir.
  - Graftaki $R \to P$ oku "kaynak süreci istiyor" değil, "kaynağın bir kopyası o sürece atanmış" demektir.
- Graf üzerinde temel çıkarımlar (ekrandan, 00:30:00):
  - Graf döngü içermiyorsa kilitlenme yoktur.
  - Döngü varsa ve her kaynaktan tek kopya varsa kilitlenme vardır.
  - Döngü varsa ve kaynaklardan birden çok kopya varsa yalnız kilitlenme olasılığı vardır; çıkış sağlayan bir yürütme sırası (execution path) olup olmadığı incelenmelidir.
- Modern masaüstü işletim sistemlerinin çoğu kilitlenmeyi görmezden gelir.
  - Cevap vermeyen süreci kullanıcı ya da sistem yöneticisi sonlandırır (Windows'ta görev yöneticisi, Linux'ta süreç listesi ve `kill`).
- Önleme teoride mümkündür, ama pratikte performansı ciddi biçimde düşürür.
  - En makul seçenekler tut ve bekle ya da kesintisizlik şartını kırmaktır; ikisinde de kaynak kullanımı düşer ve açlık (starvation) olasılığı doğar.
- Güvenli durumdaysa kilitlenme yoktur; güvenli değilse kesin kilitlenme değil, kilitlenme olasılığı vardır.
  - Kaçınmanın amacı sistemi her zaman güvenli durumda tutmaktır.
- Need matrisi: $Need = Max - Allocation$.

## Kısa Tekrar Notları

- Dört şart: mutual exclusion, hold and wait, no preemption, circular wait.
- RAG: $P_i \to R_j$ istek, $R_j \to P_i$ atama, kesikli $P_i \dashrightarrow R_j$ talep (claim) kenarı.
- Döngü yok ise kilitlenme yok. Döngü var ve tek kopya ise kilitlenme var. Döngü var ve çok kopya ise olasılık var.
- Önleme yolları:
  - Karşılıklı dışlama: paylaşılamayan kaynakta kaldırılamaz.
  - Tut ve bekle: bütün kaynakları baştan istemek ya da yeni istekten önce elindekileri bırakmak.
  - Kesintisizlik: verilemeyen istekte süreç elindeki kaynakları bırakır, hepsi birden alınabilir olunca devam eder.
  - Döngüsel bekleme: kaynakları numaralandırıp yalnız artan sırayla istemek.
- Kaçınma: her süreç en kötü durumdaki en büyük kaynak ihtiyacını baştan bildirir.
- Tek kopyalı kaynakta RAG (claim edge), çok kopyalı kaynakta Banker algoritması.
- Banker veri yapıları: Available ($m$), Max ($n \times m$), Allocation ($n \times m$), Need ($n \times m$); güvenlik algoritmasında Work ($m$) ve Finish ($n$).
- Örnek (ekrandan, 01:00:00): Available $(3,3,2)$ ile $\langle P_1, P_3, P_4, P_2, P_0 \rangle$ ya da $\langle P_1, P_3, P_4, P_0, P_2 \rangle$ güvenli sıradır.
- Sonraki durumda $P_4$'ün $(3,3,0)$ isteği reddedilir (A'dan yalnız 2 boş); $P_0$'ın $(0,2,0)$ isteği güvensiz duruma götürdüğü için verilmez.

## Detaylı Açıklamalar

- **Yaklaşımlar ve maliyetleri.** Kilitlenmeyi önlemek sürekli kontrol yükü getirir. İzin vermek tek başına yük getirmez, ama kilitlenmeyi fark etmek (izleme) ve çözmek ek yüktür. Görmezden gelmek en ucuz yoldur ve etkileşimli işletim sistemlerinde sorun kullanıcıya bırakılır. Hoca bunu "50 sayfa anlatılır, sonunda 'olursa kullanıcı çözsün' noktasına varılır" diye özetledi.
- **Dört şart.** Karşılıklı dışlamada kaynak aynı anda tek bir süreç tarafından kullanılabilir; birden çok sürecin aynı anda okuyabildiği bir dosyada bu şart yoktur. Tut ve beklemede süreç bir kaynağı elinde tutarken başka bir kaynağı bekler. Kesintisizlikte kaynak, işletim sistemi tarafından geri alınamaz, yalnız süreç isteyince bırakılır. Döngüsel beklemede $\{P_0, \dots, P_n\}$ kümesinde $P_0$, $P_1$'in tuttuğu kaynağı; ...; $P_n$ de $P_0$'ın tuttuğu kaynağı bekler (ekrandan, 00:15:00). Döngünün sıralı numaralarla olması gerekmez. Semaforun yanlış kullanımı da (kritik bölümden çıkarken `signal`/`post` yerine yine `wait` çağırmak gibi) kilitlenmeye yol açabilir.
- **Kaynak atama grafı örnekleri.**
  - Birinci graf (ekrandan, 00:25:00): R1 (1 kopya) P2'ye atanmış; R2 (2 kopya) birer kopyasıyla P1 ve P2'ye atanmış; R3 (1 kopya) P3'e atanmış; R4'ün 3 kopyası var ve boşta. P1, R1'i; P2, R3'ü istiyor. Okların yönü izlenince döngü yoktur, dolayısıyla kilitlenme yoktur.
  - İkinci graf: aynı grafta P3, R2'yi de istemektedir. İki döngü oluşur: $P_2 \to R_3 \to P_3 \to R_2 \to P_2$ ve $P_1 \to R_1 \to P_2 \to R_3 \to P_3 \to R_2 \to P_1$. Herkes birbirinin elindekini beklediği için kilitlenme vardır. <!-- BELİRSİZ: bu grafın karesi yok; yapı altyazıdaki anlatımdan kuruldu. -->
  - Üçüncü graf: P1, R2'nin bir kopyasını tutup R1'i istiyor; R1'in kopyaları P2 ve P3'te; P3, R2'yi istiyor; R2'nin diğer kopyası P4'te. $P_1 \to R_1 \to P_3 \to R_2 \to P_1$ döngüsü vardır, ama P4 bitip R2'yi bırakınca P3 devam edebilir (ya da P2 bitip R1'i bırakınca P1 devam edebilir). Bu yüzden kilitlenme yoktur. <!-- BELİRSİZ: bu grafın karesi yok; yapı altyazıdaki anlatımdan kuruldu. -->
- **Önleme ayrıntıları.**
  - Karşılıklı dışlama: kaynaklar paylaşılabilen ve paylaşılamayan diye ikiye ayrılır; paylaşılamayan kaynakta bu şartı kaldırmak pek mümkün değildir.
  - Tut ve bekle: süreç bütün kaynaklarını çalışmaya başlamadan ister ya da elinde kaynak yokken ister (ekrandan, 00:35:00). İhtiyaç çalışma akışına bağlı olduğu için (1 KB ya da 1 MB tampon, küçük ya da büyük ağ paketi) en kötü duruma göre istemek kaynağı boşa harcar. Her istekte bütün kaynakları bırakıp yeniden istemek sürekli aç-kapa yükü getirir. İki yolda da açlık olasılığı vardır.
  - Kesintisizlik: A, B, C'yi tutan süreç D'yi isteyip alamazsa A, B, C'yi de bırakır ve dördü birden alınabilir olana kadar askıya alınır (ekrandan, 00:40:00). Yapılan iş boşa gider, kaynak kullanımı düşer; çok kaynak isteyen süreç açlığa düşebilir.
  - Döngüsel bekleme: bütün kaynak türleri tam sıralanır ve her süreç kaynakları artan numara sırasıyla ister. Hangi kaynağın ne zaman isteneceği programın akışına bağlı olduğundan pratikte zordur. Hoca bunu katmanlı çekirdek tasarımındaki "kim kimin altında olacak" sorununa benzetti.
- **Kaçınma ve güvenli durum.** Her süreç her kaynaktan en çok ne kadar kullanacağını baştan bildirir (ağdaki hizmet kalitesi, QoS, rezervasyonuna benzetildi). Bir istek karşılandığında sistemin güvenli durumda kalıp kalmadığı denetlenir. Sistem, her $P_i$'nin kalan ihtiyacının mevcut kaynaklar ile kendinden önceki bütün $P_j$'lerin ($j < i$) tuttuğu kaynaklarla karşılanabildiği bir $\langle P_1, \dots, P_n \rangle$ sırası varsa güvenli durumdadır (ekrandan, 00:45:00).
- **Talep kenarlı graf.** Talep kenarı $P_i \dashrightarrow R_j$, sürecin kaynağı ileride isteyebileceğini gösterir ve kesikli çizilir. İstek gelince istek kenarına, kaynak atanınca atama kenarına dönüşür. Örnek (ekrandan, 00:50:00): R1 P1'e atanmış, P2 R1'i istiyor, P1 ve P2'nin R2 için talep kenarı var. R2 P2'ye atanırsa, P1 talebini isteğe çevirdiği anda döngü oluşacağı için durum güvensizdir. Bu yüzden atama güvensiz duruma götürüyorsa yapılmaz, süreç bekletilir.
- **Banker algoritması.** Çok kopyalı kaynaklar için kullanılır (ekrandan, 00:55:00). $n$ süreç, $m$ kaynak türü için: Available[$j$] = $k$ ise $R_j$'den $k$ kopya boştadır; Max[$i,j$] = $k$ ise $P_i$ $R_j$'den en çok $k$ kopya isteyebilir; Allocation[$i,j$] = $k$ ise $P_i$'ye şu an $k$ kopya atanmıştır; Need[$i,j$] = Max[$i,j$] $-$ Allocation[$i,j$]. Güvenlik algoritması Work = Available ile başlar, Finish[$i$] = false olan ve Need$_i \le$ Work sağlayan bir süreç bulur, Work = Work + Allocation$_i$ yapıp sürecin Finish değerini true yapar, bu adımı tekrarlar. Bütün süreçler bitirilebiliyorsa durum güvenlidir.
- **Sayısal örnek (ekrandan, 01:00:00).** 5 süreç, A (10), B (5), C (7) kopya. $T_0$ anı:

| Süreç | Allocation (A B C) | Max (A B C) | Need (A B C) |
|---|---|---|---|
| $P_0$ | 0 1 0 | 7 5 3 | 7 4 3 |
| $P_1$ | 2 0 0 | 3 2 2 | 1 2 2 |
| $P_2$ | 3 0 2 | 9 0 2 | 6 0 0 |
| $P_3$ | 2 1 1 | 2 2 2 | 0 1 1 |
| $P_4$ | 0 0 2 | 4 3 3 | 4 3 1 |

  - Available $(3,3,2)$. $P_1$ çalışır: Work $(5,3,2)$. $P_3$: $(7,4,3)$. $P_4$: $(7,4,5)$. Sonra $P_2$ ve $P_0$ hangi sırayla olursa olsun çalışır; sonuç $(10,5,7)$. Python ile denetlendi.
  - İstek sorusu: $P_4$'ün $(3,3,0)$ isteği verilemez, çünkü o durumda A'dan yalnız 2 kopya boştadır. $P_0$'ın $(0,2,0)$ isteği verilirse $P_0$'ın ataması $(0,3,0)$, Available $(2,1,0)$ olur ve hiçbir sürecin Need'i karşılanamaz; durum güvensizdir, istek bekletilir. <!-- BELİRSİZ: istek sorusunun durum tablosu karede yok. Altyazıdaki değerler (Available A=2, sonra 0 3 0 ve 2 1 0) kitaptaki standart örnekle, yani P1'in (1,0,2) isteği karşılandıktan sonraki durumla (Available 2 3 0) tutarlıdır. -->

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
