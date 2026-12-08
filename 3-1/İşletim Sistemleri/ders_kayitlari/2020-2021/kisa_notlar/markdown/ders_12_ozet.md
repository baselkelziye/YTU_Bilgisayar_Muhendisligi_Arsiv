# Ders 12 Çalışma Özeti: Deadlock (Kilitlenme): Koşullar, Önleme, Kaçınma, Tespit ve Kurtarma

## Genel Konular

- Sistem modeli ve kaynak kavramı
  - İşletim sisteminin yönettiği her şey bir kaynaktır: işlemci (hatta işlemcinin çevrimleri), bellek alanı, giriş-çıkış cihazları.
  - Her kaynak tipinden birden çok kopya olabilir: iki soketli işlemcide işlemci kaynağı iki tanedir; iki yazıcı, dört disk sürücüsü olabilir.
  - Kaynaklar üç adımla kullanılır: request (istek, genelde bir sistem çağrısı), use (kullanma), release (serbest bırakma, yine sistem çağrısı).
  - Hiçbir proses ya da thread işletim sistemini atlayıp onun izni olmadan bir kaynağı kullanamaz.
- Deadlock tanımı
  - Prosesler karşılıklı olarak birbirini beklediği için ilerleyemez. Prosese bellek ve kaynak atanmıştır ama komutları işletilemez; "canlı çalışan program" hali ortadan kalkar.
- Deadlock'un dört koşulu (ekrandan, 00:15:00)
  - Mutual exclusion: bir kaynağı aynı anda en fazla bir proses kullanabilir.
  - Hold and wait: en az bir kaynağı tutan proses, başka proseslerin tuttuğu ek kaynakları bekler.
  - No preemption: kaynak, onu tutan proses tarafından yalnız gönüllü olarak bırakılır; zorla geri alınmaz.
  - Circular wait: $P_0$, $P_1$'in tuttuğunu; $P_1$, $P_2$'nin tuttuğunu; ...; $P_n$ de $P_0$'ın tuttuğunu bekler.
  - Dört koşul arasında "ve" ilişkisi vardır: dördü aynı anda geçerli olmadıkça deadlock oluşmaz.
- Deadlock'un kaynakları
  - Mutex kilitlerinin ya da semaforların yanlış sırayla kullanılması (wait/signal sırasının hatalı olması) deadlock'a yol açar (ekrandan, 00:20:00).
  - Sistem çağrılarında, yani kernel içinde de deadlock olabilir.
  - Öncelik tersinmesi örneği: kritik bölgedeki düşük öncelikli proses, sürekli gelen yüksek öncelikli prosesler yüzünden çıkamaz. Çözüm priority inheritance'dır (düşük öncelikli prosesin önceliğini geçici olarak bekleyenlerin önceliğine çıkarmak).
- Resource allocation graph (kaynak atama grafı)
  - Yönlü bir graftır. Düğümler iki tiptir: prosesler (daire) ve kaynaklar (kare; karenin içindeki noktalar kopya sayısı).
  - Request edge: $P_i \rightarrow R_j$ (proses kaynağı istiyor). Assignment edge: $R_j \rightarrow P_i$ (kaynak prosese atanmış).
  - Kural: çevrim yoksa deadlock yoktur; çevrim varsa ve her kaynak tek kopyaysa deadlock vardır; çevrim varsa ve kaynakların birden çok kopyası varsa deadlock olabilir.
- Deadlock ile baş etme yöntemleri (ekrandan, 00:35:00)
  - Sistemin hiç deadlock'a girmemesini sağlamak: prevention (önleme) ya da avoidance (kaçınma).
  - Deadlock'a girmesine izin verip sonra kurtarmak: detection ve recovery.
  - Problemi yok saymak: UNIX dahil çoğu işletim sistemi bunu yapar.
- Deadlock prevention (ekrandan, 00:40:00 ve 00:45:00)
  - Dört koşuldan en az birinin oluşmasını engellemek.
  - Mutual exclusion paylaşılabilen kaynaklar (salt okunur dosyalar) için gerekmez, paylaşılamayanlar için kaldırılamaz.
  - Hold and wait: proses bütün kaynaklarını tek seferde "ya hep ya hiç" ister. Sonuç: düşük kaynak kullanımı ve starvation olasılığı.
  - No preemption: kaynağı zorla geri almak işlemci dışında pratikte çok zordur.
  - Circular wait: bütün kaynak tiplerine bir sıra numarası verilir, her proses kaynakları artan sırada ister.
- Deadlock avoidance
  - Sistem önceden (a priori) bilgiye ihtiyaç duyar: her proses her kaynak tipinden en fazla kaç tane isteyeceğini başta bildirir (ekrandan, 01:05:00).
  - Her istek öncesi, isteğin karşılanması sistemi safe (emniyetli) durumda bırakıyor mu diye bakılır; bırakmıyorsa proses bekletilir.
  - Safe durumda deadlock yoktur; unsafe durumda deadlock olabilir. Deadlock durumları unsafe kümesinin bir alt kümesidir (ekrandan, 01:10:00).
  - Her kaynaktan tek kopya varsa: claim edge'li resource allocation graph kullanılır.
  - Birden çok kopya varsa: Banker's algoritması kullanılır.
- Deadlock detection
  - Wait-for graph: resource allocation graph'tan kaynak düğümleri çıkarılarak elde edilir; $P_i \rightarrow P_j$, $P_i$'nin $P_j$'yi beklediği anlamına gelir.
  - Periyodik olarak çevrim aranır; çevrim aramak $O(n^2)$ işlem gerektirir.
- Deadlock'tan kurtarma (ekrandan, 01:40:00)
  - Deadlock'taki bütün prosesleri sonlandırmak ya da çevrim kırılana kadar tek tek sonlandırmak.
  - Hangi prosesin seçileceği (öncelik, ne kadar hesap yaptığı, kullandığı ve ihtiyaç duyduğu kaynaklar, etkileşimli mi batch mi) zor bir sorudur; rollback ve starvation sorunları vardır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Dört koşulun hepsi aynı anda geçerli olmalı
  - Koşullar arasında "veya" değil "ve" ilişkisi vardır. Biri bile sağlanmıyorsa deadlock oluşamaz. Hoca bunun unutulmamasını özellikle istedi.
- Her çevrim deadlock değildir
  - Kaynakların birden çok kopyası varsa çevrim olduğu halde deadlock olmayabilir. Hoca bunu "işin en zor tarafı" diye niteledi, çünkü bütün çevrimleri bulup analiz etmek hesapsal olarak çok pahalıdır.
- Prevention ile avoidance arasındaki fark
  - Prevention daha konservatiftir: kaynakları kısıtlar, bazı kaynaklar boşta kalır, multiprogramming derecesi düşer.
  - Avoidance kaynakları daha serbest kullandırır ama her adımda "bir sonraki adımda deadlock olur mu" hesabını yapar; sınırda dolaşır.
- İşletim sistemi iyi bir katalizör olmalı
  - Kimyadaki katalizör gibi, işletim sistemi kendisi az kaynak harcayarak işi hızlandırmalıdır. Deadlock'u önlemek, kaçınmak ya da tespit etmek için kabul edilebilir sınırın dışında işlemci ve bellek harcanıyorsa bunun anlamı kalmaz.
  - Bu yüzden işletim sistemi yazarları kernel içinde deadlock olmadığını garanti eder; uygulamadaki deadlock'u uygulamayı yazan çözer.
- İşlemci, sorunsuzca preempt edilebilen yegane kaynaktır
  - Register'lar process control block'a kaydedilip geri yüklenebilir. Bir dosyayı ise yazılırken prosesten zorla almak prosesi çökertir ya da tutarsızlık yaratır.
- Wait-for graph'ta çevrim varsa deadlock kesindir
  - Resource allocation graph'taki "olabilir" belirsizliği wait-for graph'ta yoktur. Ancak tespit $O(n^2)$, çok kopyalı kaynaklarda $n \cdot n^2$ yani küpsel karmaşıklığa çıkar ve tespit sırasında sistem durdurulmalıdır.

## Kısa Tekrar Notları

- Kaynak kullanımı: request, use, release.
- Dört koşul: mutual exclusion, hold and wait, no preemption, circular wait; dördü birlikte gerekir.
- Graf: $P \rightarrow R$ request, $R \rightarrow P$ assignment; daire proses, kare kaynak, nokta kopya.
- Çevrim yok: deadlock yok. Çevrim var ve tek kopya: deadlock var. Çevrim var ve çok kopya: deadlock olabilir.
- Yöntemler: prevention, avoidance, detection + recovery, yok sayma (UNIX dahil çoğu işletim sistemi).
- Hold and wait önleme: ya hep ya hiç; düşük kaynak kullanımı, starvation.
- Circular wait önleme: kaynakları numaralandır, artan sırada iste.
- Avoidance: a priori maksimum talep; safe durumda kal.
- Safe: deadlock yok. Unsafe: deadlock olabilir.
- Tek kopya: claim edge (kesikli çizgi) ile resource allocation graph. Çok kopya: Banker's algoritması.
- Banker veri yapıları: Available ($m$), Max ($n \times m$), Allocation ($n \times m$), Need $=$ Max $-$ Allocation.
- Detection: wait-for graph, çevrim $=$ deadlock, $O(n^2)$.
- Recovery: hepsini ya da tek tek sonlandır; kurban seçimi, rollback ve starvation sorunları.

## Detaylı Açıklamalar

- Resource allocation graph örnekleri
  - Çevrimsiz örnek (ekrandan, 00:25:00): R1 ve R3'ten birer, R2'den iki, R4'ten üç kopya vardır. P1, R1'i istiyor ve R2'nin bir kopyasını tutuyor. P2, R1'i ve R2'nin diğer kopyasını tutuyor, R3'ü istiyor. P3, R3'ü tutuyor. R4'e ok yok. Okların yönü izlendiğinde kapalı çevrim kurulamaz; deadlock yoktur.
  - Aynı grafa P3'ten R2'ye bir istek oku eklenince iki çevrim oluşur: $P_1 \rightarrow R_1 \rightarrow P_2 \rightarrow R_3 \rightarrow P_3 \rightarrow R_2 \rightarrow P_1$ ve $P_2 \rightarrow R_3 \rightarrow P_3 \rightarrow R_2 \rightarrow P_2$. P1, P2'yi; P2, P3'ü; P3 de P1 ya da P2'yi bekler. Hiçbiri ilerleyemez: deadlock.
  - Çevrimli ama deadlock'suz örnek (ekrandan, 00:30:00): R1 ve R2'nin ikişer kopyası var. Çevrim $P_1 \rightarrow R_1 \rightarrow P_3 \rightarrow R_2 \rightarrow P_1$'dir. Ama R1'in diğer kopyası P2'de, R2'nin diğer kopyası P4'te ve P2 ile P4 başka kaynak beklemiyor. Onlar bitince kopyalar boşalır, P1 ve P3 devam eder.
- Prevention ayrıntıları
  - Mutual exclusion'ı tamamen kaldırmak, prosesler arasında hiç paylaşılan kaynak olmaması demektir; gerçekçi değildir. Örnek: bir Apache web sunucusu açılınca on proses, her birinde beşer thread oluşturur; hepsi aynı log dosyalarına yazar, yani mutual exclusion kaçınılmazdır.
  - İşlemcide çekirdek sayısını artırmak aynı kaynağın başında bekleyen proses sayısını azaltır.
  - Hold and wait'i ya hep ya hiç yöntemiyle kaldırmanın bedeli: dosyadan okuyup saatlerce hesap yapan ve sonucu yazıcıya yazacak bir proses, yazıcıyı en başta almak zorunda kalır. Yazıcı saatlerce boşta bağlı kalır, diğer prosesler bekler.
  - No preemption slaytı (ekrandan, 00:45:00): kaynak tutan bir proses hemen verilemeyen bir kaynak isterse tuttuğu bütün kaynaklar bırakılır, bu kaynaklar beklediği listeye eklenir; proses eski ve yeni kaynaklarının hepsini alabildiğinde yeniden başlar.
  - Kaynak sıralaması: 1, 2, 3, 5 numaralı kaynakları isteyen proses onları hep bu sırayla ister; 5'i alıp 3'ü isteyemez. Bu yöntem her prosesin hangi kaynakları hangi sırayla isteyeceğini başta bildirmesini gerektirir. Bu, verisi ve işi belli olan batch uygulamalarda mümkündür, etkileşimli çok kullanıcılı sistemlerde neredeyse imkansızdır.
- Avoidance ve safe durum
  - Sezgisel örnek: sistemde 5 sürücü var; prosesler 3, 2 ve 1 sürücü istiyor, toplam 6. Üçünün aynı anda karşılanması mümkün değildir; biri bekletilir. Bekletme request aşamasında yapılır, proses sonlandırılmaz.
  - Safe tanımı: öyle bir $\langle P_1, P_2, \ldots, P_n \rangle$ sırası vardır ki her $P_i$'nin hâlâ ihtiyaç duyduğu kaynaklar, o anda boşta olanlar ile kendinden önceki proseslerin tuttuklarının toplamıyla karşılanabilir.
  - Claim edge (ekrandan, 01:15:00): $P_i \rightarrow R_j$ kesikli çizgi, prosesin ileride bu kaynağı isteyebileceğini gösterir. Proses isteyince claim edge request edge'e, kaynak atanınca assignment edge'e dönüşür; bırakınca tekrar claim edge olur. İstek, assignment edge'e dönüştürülmesi çevrim oluşturmuyorsa karşılanır.
- Banker's algoritması
  - Bankaların kredi vermeden önce müşterinin ödeme gücünü araştırmasından esinlenmiştir. İşletim sistemi bankacı, kaynaklar değerli varlıklardır.
  - Kurallar (ekrandan, 01:20:00): her proses maksimum kullanımını önceden bildirir; istek yapan proses beklemek zorunda kalabilir; bütün kaynaklarını alan proses onları sonlu bir sürede geri verir. Hoca bu "sonlu süre"nin yoruma açık olduğunu söyledi: 50 ms'lik bir işlemle saatler süren bir sayısal hesap aynı sistemde olabilir.
  - Safety algoritması (ekrandan, 01:25:00): Work $=$ Available, bütün $i$ için Finish$[i] =$ false. Finish$[i] =$ false ve Need$_i \le$ Work olan bir $i$ bul; Work $=$ Work $+$ Allocation$_i$, Finish$[i] =$ true yap ve tekrarla. Böyle $i$ kalmayınca bütün Finish değerleri true ise sistem safe durumdadır.
  - Resource-request algoritması: Request$_i \le$ Need$_i$ olmalıdır (proses beyan ettiği maksimumu aşamaz). Request$_i \le$ Available değilse proses bekler. Uygunsa geçici olarak Available $-=$ Request$_i$, Allocation$_i$ $+=$ Request$_i$, Need$_i$ $-=$ Request$_i$ yapılır; sonuç safe ise kaynak verilir, değilse eski değerler geri yüklenir ve proses bekletilir.
  - Örnek (ekrandan, 01:30:00): 5 proses ($P_0$-$P_4$), A $=10$, B $=5$, C $=7$ kopya. Max sütun toplamları A için 25, B için 12, C için 12'dir; hepsi aynı anda tam taleple çalıştırılamaz. Ayrıntılı çözüm genişletilmiş nottadır.
- Detection
  - Wait-for graph'ta kaynaklar çıkarılır (ekrandan, 01:35:00). Örnekte iki çevrim vardır: $P_1 \rightarrow P_2 \rightarrow P_3 \rightarrow P_4 \rightarrow P_1$ ve $P_1 \rightarrow P_2 \rightarrow P_4 \rightarrow P_1$. $P_2$, $P_3$, $P_4$ üçlüsü çevrim oluşturmaz, çünkü $P_2$ ile $P_4$ arasındaki okun yönü uygun değildir.
  - Tespit, çöp toplamaya (garbage collection) benzer: algoritma çalışırken yeni tahsis yapılamaz, yeni proses başlatılamaz, her şey bekler. Ne sıklıkla çalıştırılacağı da bilinmez.
- Recovery
  - Bütün deadlock'taki prosesleri sonlandırmak çoğu zaman kullanıcının zaten yapacağı şeydir: program ilerlemiyorsa durdurup yeniden başlatır.
  - Tek tek sonlandırmada kurban seçimi için maliyet en aza indirilmeye çalışılır, ama bu da ayrı bir hesap yüküdür. Uygulamada iş hepsinin sonlandırılmasına döner.
  - Rollback sorunu: proses bir gün çalışıp kalıcı belleğe yazmadığı ara sonuçlar üretmiş olabilir; durdurulunca hepsi kaybolur. İşlemcide durum birkaç yüz baytlık register seti olduğu için saklanabilir, bir prosesin gigabaytlarca ara verisi için bu mümkün değildir.
  - Starvation sorunu: deadlock'un nedeni ortadan kalkmadığı için bir sonraki turda aynı proses yine kurban seçilebilir.
  - Sonuç: kernel'daki deadlock'tan işletim sistemi yazarları, uygulamadaki deadlock'tan uygulamayı yazan sorumludur; çözüm durdurmak, hata ayıklamak ve düzeltmektir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
