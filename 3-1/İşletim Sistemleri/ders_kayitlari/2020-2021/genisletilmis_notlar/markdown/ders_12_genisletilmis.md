# Ders 12 Genişletilmiş Notu: Deadlock (Kilitlenme): Koşullar, Önleme, Kaçınma, Tespit ve Kurtarma

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Bölümün Planı ve Sistem Modeli
- 2. Deadlock Nedir?
- 3. Deadlock'un Dört Koşulu
- 4. Deadlock Nerelerde Ortaya Çıkar?
- 5. Resource Allocation Graph
- 6. Deadlock ile Baş Etme Yöntemleri
- 7. Deadlock Prevention (Önleme)
- 8. Deadlock Avoidance (Kaçınma)
- 9. Banker's Algoritması
- 10. Deadlock Detection (Tespit)
- 11. Deadlock'tan Kurtarma
- Örnek Sorular
- Dersin Toparlaması

## 1. Bölümün Planı ve Sistem Modeli

Bu ders, ders kitabının (Silberschatz, Galvin ve Gagne, *Operating System Concepts*, 9. baskı) 7. bölümü olan deadlock konusunu işler. Bölümün planı slaytta şöyledir (ekrandan, 00:10:00): sistem modeli, deadlock karakterizasyonu, deadlock ile baş etme yöntemleri, deadlock prevention (önleme), deadlock avoidance (kaçınma), deadlock detection (tespit, farkına varma) ve deadlock'tan kurtarma (recovery).

### 1.1 Her şey bir kaynaktır

Hoca dersin başından beri tekrarlanan fikri hatırlatarak başlar: işletim sisteminin yönettiği her şey bir kaynaktır. İşlemci bir kaynaktır; hatta işlemcinin çevrimleri (cycle), yani komut çalıştırması da bir kaynak olarak görülmelidir. Çünkü bir proses için kesintisiz 100 komut, bir başkası için 5000 komut çalıştırılabilir; kaynak kullanımı bu ölçekte düşünülmelidir. Bellek alanı doğal olarak bir kaynaktır, giriş-çıkış cihazları da birer kaynaktır.

Sistemde $m$ tane kaynak tipi ($R_1, \ldots, R_m$) olduğu ve her tipten birden çok kopya (instance) bulunabileceği varsayılır. Hocanın örnekleri:

- İki soketli bir işlemci varsa işlemci kaynağından iki tane vardır.
- 1 GB bellek varsa bellek 1 GB'lık bir kaynaktır ve istenildiği gibi alt parçalara bölünebilir.
- Sistemde iki yazıcı ya da dört disk sürücüsü olabilir.

### 1.2 Request, use, release

Kaynakları işletim sistemi yönetir ve proses bir kaynağı üç adımda kullanır:

- **Request (istek):** proses, örneğin bir sistem çağrısıyla kaynağı ister.
- **Use (kullanma):** işletim sistemi kaynağı kullanıma hazırlar; örneğin belleği ayırıp adresini döndürür, proses kaynağı kullanır.
- **Release (serbest bırakma):** proses işi bitince yine bir sistem çağrısıyla kaynağı bırakır.

Hiçbir proses ya da thread, işletim sistemini atlayıp (bypass edip) onun farkındalığı ve izni olmadan sistemdeki bir kaynağı kullanamaz. İşlemci, bellek ve çevre birimleri bunun içindedir.

## 2. Deadlock Nedir?

Deadlock karşılıklı bir kilitlenmedir. Öyle bir kilitlenme oluşur ki ilerleme, yani gerçek işin yapılması durur. Hoca bunu prosesin tanımıyla ilişkilendirir: proses "programın canlı çalışan hali", yani komutları işletilen halidir. Deadlock oluştuğunda prosese bellek ve kaynaklar atanmış durumdadır, fakat komutları işletilemez. Canlı çalışır hal ortadan kalkar; proses bu açıdan "ölü" pozisyondadır. Bu yüzden durum "ölümcül kilitlenme" diye anılır.

## 3. Deadlock'un Dört Koşulu

Slayttaki ifade şudur: deadlock, dört koşul aynı anda geçerliyse ortaya çıkabilir (ekrandan, 00:15:00).

> **Hocanın vurgusu:** Bu dört koşulun dördü de aynı anda geçerli olmalıdır. Aralarında "veya" ilişkisi yoktur, "ve" ilişkisi vardır. Herhangi bir anda koşullardan biri bile geçerli değilse deadlock oluşamaz.

### 3.1 Mutual exclusion (karşılıklı dışlama)

Critical section konusundan bilinen koşuldur: bir kaynağı herhangi bir anda en fazla bir proses kullanabilir.

### 3.2 Hold and wait (tut ve bekle)

Bir proses bir kaynağı istemiş ve almıştır. Çalışmaya devam etmesi için başka bir kaynağa da ihtiyacı vardır, ama o kaynak başka bir prosese atanmış ve onun tarafından tutulmaktadır. Slayttaki tanım: en az bir kaynağı tutan bir proses, başka proseslerin tuttuğu ek kaynakları almak için bekler. Hocanın örneğinde P1 elinde bir kaynak tutup bekler, P2 de elinde bir kaynak tutup bekler; P1, P2'nin tuttuğunu, P2 de P1'in tuttuğunu beklemektedir.

### 3.3 No preemption (zorla geri almama)

Preemption, CPU scheduling konusunda görülmüştü. Buradaki anlamı kesme (interrupt) değil, bir şeyin zamanından önce sonlandırılmasıdır. Bir kaynak prosese atandıktan sonra, proses kendi isteğiyle release etmedikçe kaynak ondan zorla geri alınmaz. Slayttaki tanım: kaynak, onu tutan proses görevini bitirdikten sonra yalnız gönüllü olarak bırakılır.

Hoca istisnayı hatırlatır: işlemci. Preemptive scheduling'de bir time quantum değeri vardı; bu süre dolunca işlemci, prosesin ihtiyacı olsa bile ondan zorla alınıyordu. Yani işlemcide preemption yapılır; buradaki koşul ise kaynağın zorla geri alınmamasıdır.

### 3.4 Circular wait (döngüsel bekleme)

Bekleyen proseslerden oluşan bir $\{P_0, P_1, \ldots, P_n\}$ kümesi vardır: $P_0$, $P_1$'in tuttuğu kaynağı; $P_1$, $P_2$'nin tuttuğunu; ...; $P_{n-1}$, $P_n$'in tuttuğunu; $P_n$ de $P_0$'ın tuttuğunu bekler. Hoca döngünün büyütülebileceğini söyler: $P_0 \rightarrow P_1 \rightarrow P_2 \rightarrow P_3 \rightarrow P_0$ gibi dört proses arasında da kurulabilir.

## 4. Deadlock Nerelerde Ortaya Çıkar?

Slaytta deadlock'un sistem çağrıları, kilitleme vb. yoluyla oluşabileceği yazılıdır (ekrandan, 00:20:00).

- **Kilitlerin yanlış kullanımı:** Mutex kilitleri incelenirken iki semaforun yanlış sırayla kullanıldığı, yani wait ve signal sıralarının hatalı yapıldığı bir örnek görülmüştü. Proseslerin çalışma sırasına ve hızına bağlı olarak race condition ve ardından deadlock oluşuyordu. Demek ki mutual exclusion için kurulan kilit mekanizmaları yanlış kullanılırsa doğrudan deadlock ile karşılaşılır.
- **Kernel içinde:** Sistem çağrılarında, yani kernel'ın içinde de deadlock olabilir.
- **Öncelik senaryosu:** Daha önce verilen örnekte düşük öncelikli bir proses critical section'a girip bir kaynağı tutar. Ardından sürekli yüksek öncelikli prosesler gelir; bunlar critical section'a girmek için bekler, düşük öncelikli proses de onlar yüzünden çalışıp critical section'dan çıkamaz. Bu tipik bir starvation senaryosudur, ama karşılıklı bekleme, preemption olmaması, mutual exclusion ve döngüsel bekleme bir arada olduğu için hoca bunu aynı zamanda deadlock olarak niteler. Çözüm olarak priority inheritance konuşulmuştu: düşük öncelikli prosesin önceliği geçici olarak aynı critical section'a girmek isteyen proseslerin önceliğine çıkarılır.

Sonuç olarak deadlock yalnız kilitlerin yanlış kullanımından değil, işletim sisteminin kendi tasarımındaki sorunlardan ya da bu tür senaryoların atlanmasından da doğabilir.

## 5. Resource Allocation Graph

Deadlock analizi yapmak için durumu sözel değil görsel olarak ifade etmek gerekir. Bunun için resource allocation graph (kaynak atama grafı) kullanılır.

### 5.1 Grafın yapısı

Grafta düğümler (vertex, $V$) ve kenarlar (edge, $E$) vardır. Düğümler iki tiptir:

- Prosesler: $P = \{P_1, \ldots, P_n\}$, daire ile gösterilir.
- Kaynaklar: $R = \{R_1, \ldots, R_m\}$, kare ile gösterilir. Karenin içindeki küçük işaretlerin sayısı o kaynağın kopya sayısıdır; içinde 4 işaret olan bir kare, o kaynaktan 4 kopya olduğunu gösterir.

Prosesler bağımsız olduğu için dairelerin içinde böyle işaretler yoktur; sistemde 2-3 proses varsa 2-3 ayrı daire çizilir.

Graf yönlüdür (directed) ve yön önemlidir:

- **Request edge** $P_i \rightarrow R_j$: $P_i$ prosesi $R_j$ kaynağının kendisine tahsis edilmesini istiyor.
- **Assignment edge** $R_j \rightarrow P_i$: $R_j$ kaynağı $P_i$ prosesine tahsis edilmiş.

### 5.2 Çevrimsiz örnek

Slayttaki graf şöyledir (ekrandan, 00:25:00):

| Kaynak | Kopya | Kimde | Kim istiyor |
|---|---|---|---|
| R1 | 1 | P2 | P1 |
| R2 | 2 | biri P1'de, biri P2'de | yok |
| R3 | 1 | P3 | P2 |
| R4 | 3 | kimse | kimse |

R4'e gelen ya da ondan giden ok yoktur, yani şu anda onunla ilgilenen proses yoktur. Kenarlar: $P_1 \rightarrow R_1$, $R_1 \rightarrow P_2$, $P_2 \rightarrow R_3$, $R_3 \rightarrow P_3$, $R_2 \rightarrow P_1$, $R_2 \rightarrow P_2$.

Okların yönüne dikkat ederek çevrim aranır. R2'den başlanırsa: $R_2 \rightarrow P_1 \rightarrow R_1 \rightarrow P_2$; P2'den R2'ye dönülemez, çünkü okun yönü terstir. P2'den R3'e, oradan P3'e gidilebilir, ama P3'ten çıkan ok yoktur. Bütün olasılıklar denendiğinde kapalı çevrim kurulamaz. Çevrim olmaması deadlock olmaması demektir.

### 5.3 Bir ok eklenince: deadlock

Sonraki slaytta tek fark, P3'ten R2'ye bir request edge eklenmesidir. Hoca bunun "çok masum göründüğünü" söyler ve önce çevrim saymadan durumu yorumlar:

- P1, R2'nin bir kopyasını tutuyor ama çalışmak için R1'e ihtiyacı var. R1 boşta değil, P2'de. Yani P1, P2'yi bekler.
- P2, R1'i ve R2'nin diğer kopyasını tutuyor (hold and wait), ama çalışmak için R3'e ihtiyacı var. R3'ün tek kopyası P3'te. Yani P2, P3'ü bekler.
- P3, R3'ü tutuyor ama R2'ye ihtiyacı var. R2'nin iki kopyası P1 ve P2'de; boşalması için ikisinden birinin bitmesi gerekir.

P1, P2'yi; P2, P3'ü; P3 de P1 ya da P2'yi bekler. Hold and wait'in yanında circular wait de oluşmuştur; üç prosesten hiçbiri ilerleyemez. Bu tipik bir deadlock'tur.

Okların yönü izlenince iki kapalı çevrim görülür:

- Dıştaki büyük çevrim: $P_1 \rightarrow R_1 \rightarrow P_2 \rightarrow R_3 \rightarrow P_3 \rightarrow R_2 \rightarrow P_1$.
- İçteki çevrim: $P_2 \rightarrow R_3 \rightarrow P_3 \rightarrow R_2 \rightarrow P_2$.

### 5.4 Çevrim var ama deadlock yok

Kapalı çevrim deadlock olasılığının çok yüksek olduğunu gösterir, ama her çevrim deadlock demek değildir. Slayttaki örnek (ekrandan, 00:30:00):

- R1 ve R2'nin ikişer kopyası vardır.
- Kenarlar: $P_1 \rightarrow R_1$, $R_1 \rightarrow P_2$, $R_1 \rightarrow P_3$, $P_3 \rightarrow R_2$, $R_2 \rightarrow P_1$, $R_2 \rightarrow P_4$.

Bariz bir çevrim vardır: $P_1 \rightarrow R_1 \rightarrow P_3 \rightarrow R_2 \rightarrow P_1$. Ancak R1'in diğer kopyası P2'dedir ve P2 başka bir kaynak beklemez; bitince R1'in kopyası boşalır ve P1 onu alıp çalışabilir. Benzer şekilde R2'nin diğer kopyası P4'tedir; P4 de başka kaynak beklemez, bitince R2'nin kopyası boşalır ve P3 işini tamamlayabilir. Dolayısıyla deadlock yoktur.

### 5.5 Kural

- Grafta çevrim yoksa deadlock yoktur.
- Çevrim varsa ve her kaynak tek kopyaysa deadlock vardır.
- Çevrim varsa ve kaynakların birden çok kopyası varsa deadlock olabilir.

> **Hocanın vurgusu:** İşin en zor tarafı üçüncü durumdur. Grafın içindeki olası bütün çevrimleri bulup hepsini analiz etmek gerekir ve bunun hesapsal karmaşıklığı çok yorucudur.

## 6. Deadlock ile Baş Etme Yöntemleri

Slayttaki üç yaklaşım şudur (ekrandan, 00:35:00):

1. Sistemin deadlock durumuna **hiçbir zaman** girmemesini sağlamak: deadlock prevention ya da deadlock avoidance.
2. Sistemin deadlock'a girmesine izin verip sonra kurtarmak (recovery).
3. Problemi yok saymak ve sistemde deadlock hiç olmuyormuş gibi davranmak; UNIX dahil çoğu işletim sistemi bunu kullanır.

Hoca "sistem" derken bir grup kaynak ile bunları ortaklaşa kullanan bir grup prosesin oluşturduğu yapıyı kastettiğini belirtir; işletim sisteminin kendisini değil.

### 6.1 Prevention ile avoidance farkı

İkisi de deadlock'un hiç oluşmamasını hedefler ve birbirine çok benzer, ama aralarında basit ama önemli bir nüans vardır:

- **Prevention (engelleme)** daha konservatif, daha sıkıdır. Katı kuralları vardır; kaynaklar daha kısıtlanarak kullandırılır, bazı kaynaklar boşta kalabilir. Sistemin performansı olumsuz etkilenir; en azından multiprogramming derecesi düşer.
- **Avoidance (kaçınma)** kaynakları daha serbest kullandırır, ama her adımda "bir sonraki aşamada deadlock olur mu" sorusunun cevabını arar ve sınırları zorlar. Yanlış hesap yapılırsa deadlock'a düşme ihtimali vardır; hoca bunu "uçta, sınırda dolaşmak" diye anlatır.

### 6.2 Problemi yok saymak

Hoca üçüncü yaklaşımı esprili bir dille "en sevdiğimiz, en popüler yaklaşım" diye tanıtır: deadlock gibi bir problemin varlığını inkar etmek. Gerekçesi şudur: deadlock yanlış kullanımdan, yanlış senaryolardan ve yanlış gerçeklemelerden doğar; yani tasarımcıların ve programcıların bir şeyi atlamasından. İşletim sistemi yazarları "kernel'ın içinde deadlock olmadığını garanti ediyoruz; ona göre kodladık, test ettik, hatalarını ayıkladık" der. İşletim sisteminin sunduğu servisler yanlış kullanılırsa, programlama mantığı ya da gerçekleme hatalıysa, eşzamanlılık arttığında gerekli tedbirler alınmadıysa (readers-writers, bounded buffer, dining philosophers problemlerindeki ilkeler uygulanmadıysa) sorunu yaratan programcı onu kendisi çözer.

Bunun nedeni işletim sisteminin hedefleridir: kullanıcıya mümkün olduğunca şeffaf olmalı ve sistem kaynaklarını mümkün olduğunca az kullanmalıdır. Hoca kimyadan bir benzetme yapar: katalizörün amacı reaksiyonu başlatmak ve hızlandırmaktır; iyi bir katalizör reaksiyondan sonra minimum kayıpla kalır, kendisi harcanmaz. İşletim sistemi de iyi bir katalizör olmalıdır: bellek ve işlemciyi en az kullanmalıdır. Deadlock'u önlemek, ondan kaçınmak ya da onu çözmek için kabul edilebilir sınırların dışında işlem gücü ve bellek harcanıyorsa bunun bir anlamı kalmaz. Yine de mühendis olarak bu yöntemlerin ayrıntıları incelenmelidir.

## 7. Deadlock Prevention (Önleme)

Mantık basittir: deadlock dört koşulun dördü aynı anda geçerli olunca oluşuyorsa, bu dördünün aynı anda oluşmasına izin verilmez. Slayttaki başlık: isteklerin yapılma biçimini kısıtlamak (ekrandan, 00:40:00).

### 7.1 Mutual exclusion

Slayta göre mutual exclusion paylaşılabilen kaynaklar (örneğin salt okunur dosyalar) için gerekmez, paylaşılamayan kaynaklar için ise sağlanmak zorundadır.

Mutual exclusion'ı hiç kullanmamak, sistemde birbiriyle etkileşen (cooperating) proses olmaması demektir: her proses bağımsızdır, ortak kaynak kullanmaz, paylaşılan bir yere erişmez. Böyle bir yapı varsa mutual exclusion'a ihtiyaç yoktur, ama bu senaryo gerçekçi değildir. Hocanın örneği: Apache web sunucusu başladığında kendinden on proses oluşturur, her birinde diyelim beşer thread olur; bir anda elli kopya çalışır. Bunların ortak yerlere erişmemesi mümkün değildir; en basitinden hepsi aynı error ve access log dosyalarına yazar. Log dosyasına erişirken bile mutual exclusion işin içine girer.

İşlemci açısından hoca şunu ekler: tek çekirdek varken işlemci mutual exclusive kullanılmak zorundadır; bir prosesin komutu çalışırken diğerininki çalışamaz. Çekirdek sayısını artırmak, kaynağın iki, üç, dört kopyası olması demektir; böylece aynı kaynağın başında bekleyen proses sayısı azalır.

### 7.2 Hold and wait

Sorun, elinde kaynak olan prosesin bir başka kaynağa ihtiyaç duyması ve o kaynağın da başka bir proseste olmasıdır. Slayta göre, bir proses bir kaynak istediğinde başka hiçbir kaynak tutmadığı garanti edilmelidir. İki yol vardır: proses çalışmaya başlamadan bütün kaynaklarını isteyip alır ya da yalnız elinde hiç kaynak yokken istekte bulunabilir.

Hoca en kolay yolu "ya hep ya hiç" diye anlatır: proses ihtiyaç duyduğu bütün kaynakları tek seferde ister ya da hiç istemez. Slayttaki bedeli: düşük kaynak kullanımı ve starvation olasılığı.

- **Starvation:** proses hepsini aynı anda alabilirse alır, alamazsa alamaz. Ne zamana kadar bekleyeceği bilinmez. Arada döngüsel bir bekleme olmadığı için buna deadlock denemez, ama proses ilerleyemediği için starvation vardır.
- **Düşük kaynak kullanımı:** proses dört kaynağı deadlock olmasın diye aynı anda istemiştir ama dördünü aynı anda kullanmaz. Hocanın örneği: bir proses dosyadan okur, okuduğu değerler üzerinde matematiksel dönüşümler ve sayısal analiz yapar, sonucu yazıcıya yazdırır. Bu hesap verinin büyüklüğüne göre bir-iki saat sürebilir. Yazıcı da bir kaynak olduğu için program başlarken istenmiştir; yazıcı bir saat boyunca bu prosese bağlı kalır ama kullanılmaz. Yazıcıyı kullanmak isteyen diğer prosesler bekler ve multiprogramming derecesi düşer.

### 7.3 No preemption

Slayttaki yöntem (ekrandan, 00:45:00):

- Bazı kaynakları tutan bir proses, hemen verilemeyen başka bir kaynak isterse, tuttuğu bütün kaynaklar bırakılır.
- Zorla alınan kaynaklar, prosesin beklediği kaynaklar listesine eklenir.
- Proses, eski kaynaklarını ve istediği yenilerini birlikte alabildiğinde yeniden başlatılır.

Hoca bunun pratikte neden zor olduğunu anlatır. Sorunsuz preempt edilebilen yegane kaynak işlemcidir; orada bile işlemcideki register'lar process control block'a kaydedilip sonra geri yüklenir, durum bozulmamalı ve bu işlem çok hızlı olmalıdır, çünkü context switch bir yük getirir. Bir dosyayı düşünün: proses dosyaya yazarken, onu değiştirirken dosya prosesten alınırsa bu prosesi çökertmekten ya da tutarsızlık yaratmaktan başka bir şey değildir. Okumada paylaşım sorun değildir ama yazma ve değiştirme büyük sıkıntıdır. İşlemcide bu yapılabilir, çünkü işlemci komut komut ilerler ve kullanım biçimi buna uygundur.

### 7.4 Circular wait

Slayttaki yöntem: bütün kaynak tiplerine tam bir sıralama (total ordering) getirilir ve her proses kaynakları artan numara sırasıyla ister.

Hoca örnekle açıklar: proses 1, 2, 3 ve 5 numaralı kaynaklara ihtiyaç duyuyorsa onları hep 1, 2, 3, 5 sırasıyla ister; 5'i isteyip sonra 3'ü ya da 2'yi isteyip sonra 1'i isteyemez. Bu sıralama aynı zamanda kaynakların zaman içindeki kullanım sırasını da gösterir: 1 önce, 2 sonra, 3 daha sonra, 5 en son kullanılır. Böylece proses 5'i tutup 3, 2, 1'i beklemez; herkes doğal sırasında istediği için kimse kimseyi döngüsel olarak beklemez. Proses sıradaki kaynağı alamıyorsa bir adım ileri gitmez.

Bu yöntemin sıkıntısı, her prosesin çalışmaya başlamadan hangi kaynağı hangi sırayla isteyeceğini beyan etmesi ve sistemin sıralamayı bu beyanlara göre kurması gerektiğidir. Böyle çalışan sistemler vardır, ama bunlar batch uygulamalarıdır: verisi belli, yapacağı iş belli, sonucunu teybe, diske, dosyaya ya da yazıcıya yazacağı belli, başı sonu belli uygulamalar. Binlerce kullanıcının farklı programlar çalıştırdığı etkileşimli, çevrimiçi bir sistemde bunu yapmak neredeyse imkansızdır. Hoca bu noktada senkronizasyon konusundaki lock ordering fikrini de hatırlatır.

> **Ek bilgi (derste anlatılmadı):** No preemption slaytında anlatılan yöntem, ders kitabına göre büyük olasılıkla durumu kolayca kaydedilip geri yüklenebilen kaynaklarda (CPU register'ları, bellek alanı) uygulanır; yazıcı ve teyp sürücüsü gibi kaynaklarda uygulanamaz. Bu, hocanın işlemci ile dosya arasında yaptığı ayrımla uyumludur.

## 8. Deadlock Avoidance (Kaçınma)

### 8.1 A priori bilgi

Avoidance için sistemin önceden bilinen (a priori) ek bilgiye sahip olması gerekir. Hoca "prior" kelimesiyle aynı kökten geldiğini, "önceden bilinen" anlamına geldiğini söyler. Slayttaki maddeler (ekrandan, 01:05:00):

- En basit ve en kullanışlı model, her prosesin her kaynak tipinden ihtiyaç duyabileceği **maksimum sayıyı** önceden bildirmesini ister. Örneğin "şu kadar yazıcıya, bu kadar diske, bu kadar teybe ihtiyacım olacak."
- Deadlock-avoidance algoritması kaynak atama durumunu dinamik olarak inceleyerek hiçbir zaman circular wait koşulu oluşmamasını sağlar.
- Kaynak atama durumu (state); boşta olan ve atanmış kaynak sayıları ile proseslerin maksimum talepleriyle tanımlanır.

### 8.2 Sezgisel örnek

Sistemde 5 sürücü olsun. Proseslerden biri 3'üne, diğeri 2'sine, öbürü 1'ine ihtiyaç duyduğunu bildirmiş olsun. Toplam 6 eder, sistemde ise 5 vardır. O halde P1, P2 ve P3'ün aynı anda çalışabilmesi mümkün değildir; birinin bekletilmesi gerekir. Bekletme request aşamasında yapılır: proses istekte bulunur, ona "dur" denir. Proses sonlandırılmaz, yalnız kenarda beklemeye alınır.

3'e 2 eklenip 5'e çıkıldığında hâlâ safe (emniyetli) durumdasınız, çünkü 5 kaynak var ve 5'i ayrıldı. Ama 6'ya, 7'ye gitmek istediğinizde unsafe (emniyetsiz) bir duruma geçersiniz. Bu yüzden işletim sistemi her tahsis isteğinde bir algoritma çalıştırır: bu tahsis yapılırsa sistem hâlâ deadlock oluşmayacak emniyetli bir durumda mı kalır, yoksa deadlock ihtimali olan unsafe bir duruma mı geçer? Sistem hep safe tarafta tutulmaya çalışılır.

### 8.3 Safe state

Slayttaki tanımlar:

- Bir proses boşta olan bir kaynağı istediğinde, sistem bu tahsisi hemen yapmanın sistemi safe durumda bırakıp bırakmadığına karar vermelidir.
- Sistem, öyle bir $\langle P_1, P_2, \ldots, P_n \rangle$ sırası varsa safe durumdadır ki her $P_i$'nin hâlâ isteyebileceği kaynaklar, o anda boşta olan kaynaklar ile kendinden önceki bütün $P_j$ ($j < i$) proseslerinin tuttuğu kaynakların toplamıyla karşılanabilsin.

Hoca bunu "elde tutulanlarla var olanlar bir araya geldiğinde hâlâ o tip kaynaktan boşta kalması" diye özetler; kalmıyorsa kritik, yani unsafe durumdasınız demektir.

Sonuçlar:

- Sistem safe durumdaysa deadlock yoktur. Hoca bunu "kapalı çevrim yoksa deadlock yoktur" kuralına eşler.
- Sistem unsafe durumdaysa deadlock olabilir de olmayabilir de.
- Avoidance, sistemin hiçbir zaman unsafe duruma girmemesini sağlamaktır.

Hoca 5 sürücülü örneğe döner: biri 3, öbürü 2 sürücü aldığında durum safe görünebilir, ama karamsar (pesimistik) bir bakışla unsafe de denebilir, çünkü bunlar bitmeden yapılacak ilk ek tahsis sistemi doğrudan deadlock'a götürür. Boşta kaynak kalmadığı için durum unsafe sayılır.

### 8.4 Safe, unsafe ve deadlock kümeleri

Slayttaki şekilde bütün durumlar safe ve unsafe olarak ikiye ayrılır; deadlock kutusu unsafe bölgenin içindedir (ekrandan, 01:10:00). Yani durumların bir kısmı emniyetlidir, geri kalanların tamamı emniyetsizdir ve emniyetsizlerin bir alt kümesi deadlock'tur. Hoca bunun resource allocation graph ile birebir ilişkisini kurar: çevrim içermeyen her senaryo safe'tir; çevrim içerenler unsafe'tir ve onlardan bazıları deadlock'tur.

### 8.5 Tek kopyalı kaynaklar: resource allocation graph

Her kaynaktan yalnız bir kopya varsa resource allocation graph kullanmak kolaydır: çevrim var mı yok mu diye bakılır. Ama hoca bunun göründüğü kadar basit olmadığını vurgular:

- Grafta düğümler ve kenarlar üzerinden traversal yapmak gerekir ve gerçek graf derstekiler kadar küçük değildir.
- Graf dinamiktir: sisteme sürekli yeni prosesler girer, bazıları sonlanır, bazıları yeni kopya oluşturur; her aşamada graf güncellenmelidir.
- Graf etkin bir veri yapısıyla tutulmalıdır. Kaynaklar ve prosesler basitçe bir matriste tutulursa matris seyrek (sparse) ve çok büyük olur; liste gösterimine geçmek gerekir, o zaman da listelerde ekleme ve silmeler yönetilmelidir.

Kavramsal ve algoritmik olarak kolay görünen bu iş, işlemci gücü açısından bir karmaşıklık getirir; bu da yine işletim sisteminin iyi bir katalizör olması gerektiği fikrine döner.

### 8.6 Claim edge

Önceden bilgi gerekliliği graf üzerinde bir "hile" ile sağlanır: prosesler kaynakları istemiş gibi olur ama gerçekte henüz istemez. Buna claim (talep) denir. Slayttaki maddeler (ekrandan, 01:15:00):

- Claim edge $P_i \rightarrow R_j$, prosesin $R_j$ kaynağını ileride isteyebileceğini gösterir ve kesikli çizgiyle çizilir.
- Proses kaynağı gerçekten isteyince claim edge request edge'e dönüşür.
- Kaynak prosese atanınca request edge assignment edge'e dönüşür.
- Proses kaynağı bırakınca assignment edge tekrar claim edge'e döner.
- Kaynaklar sistemde a priori olarak claim edilmelidir.

Talepler toplanır, çevrim oluşup oluşmadığına bakılır; uygun olan talepler request'e, request'ler de işletim sistemi tarafından assignment'a dönüştürülür. Bu yüzden prosesler çalışmaya başlarken kaynak taleplerini bir liste olarak bildirmelidir.

Hocanın anlattığı slayt örneğinde R1, P1 tarafından kullanılmaktadır, R2 de P2 tarafından. P2, R1'i düz çizgiyle istemektedir (request). P1'in R2'ye kesikli bir claim edge'i vardır. P1'in R2 talebi request'e ve oradan assignment'a dönüştürülürse çevrim oluşur ve unsafe bir duruma geçilir. Bu yüzden bu talep claim olarak tutulur ve bir adım ilerletilmez.

Slayttaki kural: istek, ancak request edge'in assignment edge'e dönüştürülmesi resource allocation graph'ta bir çevrim oluşturmuyorsa karşılanabilir.

> **Hocanın vurgusu:** Bu yöntemin kritik noktası her kaynaktan tek kopya olmasıdır. Ayrıca slayttaki örnekte iki proses ve iki kaynak vardır, ama sıradan bir masaüstü sistemde bile onlarca, bazen yüzlerce proses çalışır; sunucularda sayılar çok daha uçtur.

> **Ders sonrası not:** Slayttaki claim edge tanımında "process $P_j$ may request resource $R_j$" yazıyor; doğrusu büyük olasılıkla "$P_i$ may request resource $R_j$"dir, çünkü kenar $P_i \rightarrow R_j$ biçimindedir.

## 9. Banker's Algoritması

### 9.1 Bankacı benzetmesi

Kaynakların birden çok kopyası varsa resource allocation graph işe yaramaz, çünkü çevrim olsa da her çevrim deadlock değildir. Bu durum için Banker's algoritması geliştirilmiştir.

Banker "bankacı" demektir. Algoritma, bankaların kredi taleplerini değerlendirme biçiminden esinlenmiştir. Bankalar bir kişiye kredi vermeden önce onun finansal olarak ne kadar güvenilir olduğunu araştırır; kredi bir borçtur ve banka, borcun ödenebileceğinden emin olduktan sonra krediyi verir, hatta ödeme gücüne ve vadeye göre farklı şartlar uygular. Burada işletim sistemi bankacı, elindeki kaynaklar değerli varlıklardır. Prosesler bu varlıkları belirli süreler için kullanmak üzere ister; işletim sistemi bankacının karar verdiğine benzer bir mantıkla isteği onaylar ya da reddeder.

### 9.2 Kurallar

Slayttaki kurallar (ekrandan, 01:20:00):

- Kaynakların birden çok kopyası vardır.
- Her proses maksimum kullanımını a priori olarak bildirmelidir.
- Bir proses kaynak istediğinde beklemek zorunda kalabilir.
- Bir proses bütün kaynaklarını aldığında onları sonlu bir sürede geri vermelidir.

Maksimum bildirimi, prosesin başından sonuna aynı sayıda kaynak kullanacağı anlamına gelmez. "En fazla 5 kullanacağım" diyen bir proses önce bir, sonra bir, sonra üç isteyerek 5'e ulaşabilir; anlamı, çalışmasının herhangi bir anında o kaynaktan en fazla 5 tanesine birden ihtiyaç duyacağıdır. İsteği hemen karşılanamayan proses sonlandırılmaz, bekletilir.

Hoca dördüncü maddenin yoruma açık olduğunu söyler: "sonlu süre" prosesin nasıl kodlandığına ve yaptığı işe bağlıdır; bir hafta da olabilir, bir yıl da. Arka arkaya transaction işleyen bir sistemde transaction süreleri bellidir, örneğin 50 ya da 100 milisaniye. Ama çok farklı profilde kullanıcıların işlerini yapan bir sistemde saatler, günler süren bir sayısal hesap (number crunching) da olabilir, yanında bir sıralama algoritması da; bunların hepsi hesaba katılmalıdır.

### 9.3 Veri yapıları

$n$ proses ve $m$ kaynak tipi için:

- **Available:** $m$ uzunluğunda bir vektör. Available$[j] = k$ ise $R_j$ tipinden $k$ kopya boştadır.
- **Max:** $n \times m$ matris. Max$[i][j] = k$ ise $P_i$, $R_j$'den en fazla $k$ kopya isteyebilir (a priori bildirilen bilgi).
- **Allocation:** $n \times m$ matris. Allocation$[i][j] = k$ ise $P_i$'ye şu anda $R_j$'den $k$ kopya tahsis edilmiştir.
- **Need:** $n \times m$ matris. $P_i$'nin işini bitirmek için $R_j$'den daha kaç kopyaya ihtiyacı olduğunu gösterir:

$$\text{Need}[i][j] = \text{Max}[i][j] - \text{Allocation}[i][j]$$

Hocanın örneği: beş kaynağa ihtiyacı olan proses önce bir, sonra iki almışsa hâlâ üçe ihtiyacı vardır. Kimin neye ne kadar ihtiyacı olduğu Available ile karşılaştırılır.

> **Ders sonrası not:** Hoca Available'ın her gözünün "ilgili kaynağın en fazla kaç kopyası olduğunu" gösterdiğini söyledi; doğrusu, o anda **boşta olan** kopya sayısıdır. Ayrıca Need formülünü "Max x Allocation" diye okudu; altyazıdaki "x" büyük olasılıkla eksi işaretidir, formül Max $-$ Allocation'dır.

### 9.4 Safety algoritması

Slayttaki algoritma (ekrandan, 01:25:00):

```text
1. Work ve Finish, sırasıyla m ve n uzunluğunda vektörler olsun.
   Başlangıç: Work = Available
              Finish[i] = false,  i = 0, 1, ..., n-1
2. Şu iki koşulu sağlayan bir i bul:
   (a) Finish[i] = false
   (b) Need_i <= Work
   Böyle bir i yoksa 4. adıma git.
3. Work = Work + Allocation_i
   Finish[i] = true
   2. adıma git.
4. Bütün i için Finish[i] == true ise sistem safe durumdadır.
```

Work, Available'ın geçici bir kopyasıdır. 2. adımda, ihtiyacı eldeki boş kaynaklarla karşılanabilecek ve henüz bitmemiş bir proses aranır. Bulunursa o prosesin işini bitirip tuttuğu kaynakları bırakacağı varsayılır ve bu kaynaklar Work'e eklenir. Bütün prosesler için Finish true olmuşsa, bütün isteklerin bir sırayla karşılanabildiği ve sistemin safe olduğu anlaşılır.

> **Ders sonrası not:** Hoca Finish$[i]$'nin false olmasını "proses işini bitirmiştir" diye yorumladı ve 2. adımda "Finish$[i]$'yi false'a set et" dedi; slayta göre doğrusu, false değerin prosesin **henüz bitmediğini** göstermesidir ve 2. adımda değer atanmaz, yalnız false olan bir $i$ aranır. Hoca ayrıca 2. adımdaki koşulu "request $\le$ work" diye okudu; slayttaki koşul Need$_i \le$ Work'tür.

### 9.5 Resource-request algoritması

Prosesler kaynakların hepsini birden almaz; zamanla ek isteklerde bulunur. $P_i$'nin isteği Request$_i$ vektörüyle gösterilir. Hocanın anlattığı adımlar:

1. Request$_i \le$ Need$_i$ olmalıdır, çünkü proses çalışması boyunca hiçbir anda baştaki maksimum beyanının üstüne çıkamaz. Değilse hata vardır.
2. Request$_i \le$ Available olmalıdır. Değilse istek şu anda karşılanamaz ve $P_i$ bekletilir.
3. Koşullar sağlanırsa istek yapılmış gibi geçici olarak şu işlemler uygulanır:

$$\text{Available} = \text{Available} - \text{Request}_i$$
$$\text{Allocation}_i = \text{Allocation}_i + \text{Request}_i$$
$$\text{Need}_i = \text{Need}_i - \text{Request}_i$$

4. Bu yeni durum safety algoritmasıyla denetlenir. Safe ise kaynaklar $P_i$'ye tahsis edilir. Unsafe ise $P_i$ bekletilir ve Available, Allocation, Need eski değerlerine geri döndürülür. Hoca bunu "geçici olarak hesap ettim, olmadığını gördüm, hop geri döndüm" diye özetler.

### 9.6 Örnek

Hoca slayttaki örneği tanıtır ve ayrıntılı adımları öğrencilere bırakır (ekrandan, 01:30:00): 5 proses ($P_0$-$P_4$) ve 3 kaynak tipi vardır: A (10 kopya), B (5 kopya), C (7 kopya). $T_0$ anındaki durum:

| Proses | Allocation (A B C) | Max (A B C) |
|---|---|---|
| $P_0$ | 0 1 0 | 7 5 3 |
| $P_1$ | 2 0 0 | 3 2 2 |
| $P_2$ | 3 0 2 | 9 0 2 |
| $P_3$ | 2 1 1 | 2 2 2 |
| $P_4$ | 0 0 2 | 4 3 3 |

Available (A B C) $=$ 3 3 2.

Hoca, bu proseslerin neden hepsinin aynı anda tam taleple çalıştırılamadığını Max sütunlarını toplayarak gösterir: A için $7 + 3 + 9 + 2 + 4 = 25$, ama sistemde 10 tane A vardır. B için toplam 12'dir ve 5'i aşar; C için toplam 12'dir ve 7'yi aşar. Yani her üç kaynak tipinde de proseslerin maksimum ihtiyaçları aynı anda örtüştüğünde toplam, sistemdeki kopya sayısından fazladır. Bu yüzden Need hesaplanır ve kimin hangi sırayla bekletileceği, kime tahsis yapılacağı algoritmayla bulunur. Çözümün tamamı Örnek Sorular bölümündedir.

> **Ders sonrası not:** Hoca C sütununu toplarken ara toplamları karışık okudu; doğru ara toplamlar $3, 5, 7, 9, 12$'dir ve sonuç 12'dir (python ile denetlendi).

## 10. Deadlock Detection (Tespit)

### 10.1 Üç yöntemin karşılaştırması

Hoca üç yaklaşımı bir kez daha karşılaştırır:

- **Prevention:** deadlock'u oluşturan dört koşuldan birini, ikisini, mümkünse üçünü hatta dördünü ortadan kaldırmaya çalışır.
- **Avoidance:** kaynakları, tahsisten sonra sistemi deadlock'a düşürmeyecek biçimde akıllıca tahsis etmeye çalışır.
- **Detection:** hiçbir şey yapılmaz, sistem deadlock'a girer. Sonra deadlock'un oluştuğu algılanmalı ve durum çözülmelidir.

Hoca yine "sistem" kelimesinin burada işletim sistemini değil, kaynaklar ile prosesler arasındaki ilişkiyi (resource allocation graph'ın tarif ettiği yapıyı) gösterdiğini ve karıştırılmaması gerektiğini vurgular.

### 10.2 Wait-for graph

Tespit için resource allocation graph'ın dönüştürülmüş hali olan wait-for graph kullanılır. Bu grafta düğümler yalnız proseslerdir; kaynak düğümleri çıkarılır. Graf yine yönlüdür: $P_i \rightarrow P_j$, $P_i$'nin $P_j$'yi beklediği anlamına gelir. Periyodik olarak bir algoritma çalıştırılır ve wait-for graph'ta çevrim olup olmadığına bakılır.

Hoca bunu "müthiş bir durum" diye niteler: wait-for graph resource allocation graph'tan üretilmesine rağmen, wait-for graph'ta kapalı çevrim varsa mutlaka deadlock vardır; resource allocation graph'taki "bazen olur, bazen olmaz" belirsizliği burada yoktur. Ancak slayttaki bilgiye göre bir grafta çevrim bulan algoritma $O(n^2)$ işlem gerektirir; $n$ graftaki düğüm sayısıdır.

> **Ders sonrası not:** Wait-for graph'taki çevrimin deadlock'u kesin göstermesi, ders kitabına göre büyük olasılıkla her kaynak tipinden yalnız bir kopya olduğu durum için geçerlidir. Çok kopyalı kaynaklarda kitap wait-for graph yerine Banker's algoritmasına benzeyen ayrı bir tespit algoritması kullanır.

### 10.3 Örnek

Slayttaki örnekte (ekrandan, 01:35:00) solda resource allocation graph, sağda ona karşılık gelen wait-for graph vardır. Hoca kaynak düğümlerini tek tek çıkararak dönüşümü yapar:

| Resource allocation graph'taki yol | Wait-for graph kenarı |
|---|---|
| $P_1 \rightarrow R_1 \rightarrow P_2$ | $P_1 \rightarrow P_2$ |
| $P_2 \rightarrow R_3 \rightarrow P_5$ | $P_2 \rightarrow P_5$ |
| $P_2 \rightarrow R_4 \rightarrow P_3$ | $P_2 \rightarrow P_3$ |
| $P_2 \rightarrow R_5 \rightarrow P_4$ | $P_2 \rightarrow P_4$ |
| $P_3 \rightarrow R_5 \rightarrow P_4$ | $P_3 \rightarrow P_4$ |
| $P_4 \rightarrow R_2 \rightarrow P_1$ | $P_4 \rightarrow P_1$ |

> **Ders sonrası not:** Hoca P2 ile P3 arasındaki kaynağı R3 olarak okudu; slayta göre bu kaynak R4'tür (R3, P5'e atanmıştır).

Okların yönüne dikkat edilerek çevrim aranır:

- $P_2$, $P_3$, $P_4$ üçlüsü çevrim oluşturmaz, çünkü $P_2$ ile $P_4$ arasındaki okun yönü $P_2 \rightarrow P_4$'tür; $P_4$'ten $P_2$'ye dönülemez.
- $P_1 \rightarrow P_2 \rightarrow P_3 \rightarrow P_4 \rightarrow P_1$ bir çevrimdir.
- $P_1 \rightarrow P_2 \rightarrow P_4 \rightarrow P_1$ de bir çevrimdir.

Bu wait-for graph'ta iki çevrim vardır ve her biri birbiriyle deadlock ilişkisinde olan prosesleri gösterir: bir grup $\{P_1, P_2, P_3, P_4\}$, diğer grup $\{P_1, P_2, P_4\}$. $P_5$ hiçbir çevrimde değildir.

### 10.4 Karmaşıklık ve maliyet

Her kaynak tipinden bir değil $n$ kopya varsa incelenecek wait-for graph sayısı artar. Hoca bunu ikinci boyuttan üçüncü boyuta geçmeye benzetir: $n^2$ işleme bir $n$ çarpanı eklenir ve karmaşıklık $n \cdot n^2$ olur. Algoritma analizi dersinden bilindiği gibi, kaynak sayısı ile proses sayısı aynı mertebedeyse bu $n^3$ olarak algılanmalıdır; karesel karmaşıklıktan küpsel karmaşıklığa geçilmiştir.

Hoca, hiçbir işletim sistemi yazarının bu yaklaşımla neden ilgilenmediğinin burada açıkça ortaya çıktığını söyler:

- Tespit için her şey durdurulmalıdır; algoritma çalışırken yeni tahsis yapılamaz, yeni proses başlatılamaz.
- Bu bir tür çöp toplamadır (garbage collection): dinamik bellek tahsisinde arkada biriken çöpü toplamak gibi, "bu kadar şeye izin verdik, arkada ne oldu?" sorusuna bakılır.
- Hesap küpsel karmaşıklıktadır, ne sıklıkla yapılması gerektiği bilinmez ve bedeli çok yüksektir; yapılırken hiçbir proses çalışmaz.

## 11. Deadlock'tan Kurtarma

Hoca "çok idealistiz, gözümüzü kararttık, tespit ettik" diye devam eder: hangi proseslerin deadlock'ta olduğu bulunmuştur (örneğin $P_1, P_2, P_4$ ve $P_1, P_2, P_3, P_4$). Şimdi daha büyük bir problemle karşı karşıyayız. Slayttaki seçenekler (ekrandan, 01:40:00):

### 11.1 Bütün deadlock'taki prosesleri sonlandırmak

Deadlock'taki prosesler zaten durdurulacaksa, bu proseslerin ilerlemediğini ve sonuç üretmediğini ilk fark edecek olan onların kullanıcılarıdır. Kullanıcının doğal tepkisi de "bir şey patladı, durdurup yeniden başlatayım" olur. Yani işletim sisteminin bunu algoritmik olarak yapmasına gerek yoktu.

### 11.2 Çevrim kırılana kadar tek tek sonlandırmak

Bu yöntemde hangi prosesten başlanacağı sorusu doğar. Hoca bunu, bir daireye dizilip sırayla elenen kişilerin anlatıldığı meşhur bir probleme benzetir. Slayttaki seçim ölçütleri:

1. Prosesin önceliği.
2. Prosesin ne kadar süredir hesap yaptığı ve tamamlanmasına ne kadar kaldığı.
3. Prosesin kullandığı kaynaklar.
4. Prosesin tamamlanmak için ihtiyaç duyduğu kaynaklar.
5. Kaç prosesin sonlandırılması gerekeceği.
6. Prosesin etkileşimli mi batch mi olduğu.

Soruların sonu gelmez ve uygulamada iş hepsinin sonlandırılmasına döner. Kurban maliyeti en aza indirilerek seçilecekse, bu en iyilemeyi yapmak için harcanan enerji de ayrı bir yüktür.

> **Ek bilgi (derste anlatılmadı):** Hocanın benzetmesi büyük olasılıkla Josephus problemidir: bir daireye dizilmiş kişilerden her $k$'ıncı kişi sırayla elenir ve en son kimin kalacağı sorulur.

### 11.3 Rollback ve starvation sorunları

Kurban seçildikten sonra da sorunlar biter:

- **Rollback:** proses deadlock noktasına gelene kadar belki bir gün çalışmış ve birçok ara sonuç üretmiştir; bunların hiçbiri kalıcı bellekte (stable storage) değildir. Proses durdurulunca hepsi kaybolur. Yeniden çalıştırıldığında kaldığı yerden devam etmesi için, program buna göre yazılmadıysa ayrı bir mekanizma kurmak gerekir. İşlemcide preemption bu yüzden yönetilebilir: işlemcinin kullandığı kaynaklar, yani register seti bellidir ve en fazla birkaç yüz baytlık bir kopyası saklanabilir. Bir proses ise gigabaytlarca veri üretmiş olabilir.
- **Starvation:** algoritma bir prosesi durdurup tekrar çalıştırır, ama deadlock'un nedeni ortadan kalkmadığı için bir sonraki turda deadlock yine oluşur ve algoritma yine aynı prosesi kurban seçebilir. Bunu önlemek için "bu prosesi geçen sefer seçmiştim" diye ayrı bir liste tutmak gerekir.

Hoca bunların yayınlarda tartışılmış konular olduğunu, sonuçta resource preemption'ın da işe yaramadığını söyler: kaynak zorla alındığında başka sıkıntılar doğar. Resource preemption'ın işe yaradığı yegane yer yine işlemcidir, çünkü yönetilebilir bir kaynaktır.

### 11.4 Sonuç: sorumluluk kimde?

Hoca bölümü şöyle bağlar: deadlock işletim sistemi seviyesindeyse, yani kernel'daysa, çözülmesinin sorumlusu işletim sisteminin yazarlarıdır. Bir uygulamada oluşuyorsa sorumlu uygulamanın geliştiricisidir. Sizin tasarladığınız ve yazdığınız bir programda deadlock oluşuyorsa bir şeyi yanlış kullanmışsınızdır: algoritmada, gerçeklemede bir sorun vardır, race condition oluşturuyorsunuzdur ya da fark etmediğiniz bir starvation vardır. Bunlar dört koşul biçiminde bir araya gelince deadlock oluşur. Yapılacak şey programı durdurmak, hata ayıklamak, düzeltmek ve hatasız çalıştırmaktır.

## Örnek Sorular

### Soru 1: Banker's algoritması örneği

(ekrandan, 01:30:00) 5 proses ($P_0$-$P_4$) ve 3 kaynak tipi vardır: A (10 kopya), B (5 kopya), C (7 kopya). $T_0$ anındaki durum aşağıdadır. Need matrisini bulun ve sistemin safe durumda olup olmadığını gösterin.

| Proses | Allocation (A B C) | Max (A B C) |
|---|---|---|
| $P_0$ | 0 1 0 | 7 5 3 |
| $P_1$ | 2 0 0 | 3 2 2 |
| $P_2$ | 3 0 2 | 9 0 2 |
| $P_3$ | 2 1 1 | 2 2 2 |
| $P_4$ | 0 0 2 | 4 3 3 |

Available $=$ (3, 3, 2).

Derste hoca yalnız Max sütun toplamlarının (A için 25, B için 12, C için 12) kaynak sayılarını aştığını gösterdi, adımları öğrencilere bıraktı.

> **Çözüm (derste verilmedi):** Need $=$ Max $-$ Allocation: $P_0$ (7, 4, 3), $P_1$ (1, 2, 2), $P_2$ (6, 0, 0), $P_3$ (0, 1, 1), $P_4$ (4, 3, 1). Work $=$ (3, 3, 2) ile başlanır ve sırayla Need$_i \le$ Work olan ilk bitmemiş proses seçilir:
> - $P_0$: (7, 4, 3) $\le$ (3, 3, 2) değil. $P_1$: (1, 2, 2) $\le$ (3, 3, 2) evet; Work $=$ (3, 3, 2) $+$ (2, 0, 0) $=$ (5, 3, 2).
> - $P_2$: (6, 0, 0) $\le$ (5, 3, 2) değil. $P_3$: (0, 1, 1) evet; Work $=$ (5, 3, 2) $+$ (2, 1, 1) $=$ (7, 4, 3).
> - $P_4$: (4, 3, 1) $\le$ (7, 4, 3) evet; Work $=$ (7, 4, 3) $+$ (0, 0, 2) $=$ (7, 4, 5).
> - $P_0$: (7, 4, 3) $\le$ (7, 4, 5) evet; Work $=$ (7, 4, 5) $+$ (0, 1, 0) $=$ (7, 5, 5).
> - $P_2$: (6, 0, 0) $\le$ (7, 5, 5) evet; Work $=$ (7, 5, 5) $+$ (3, 0, 2) $=$ (10, 5, 7).
>
> Bütün Finish değerleri true olur; $\langle P_1, P_3, P_4, P_0, P_2 \rangle$ güvenli bir sıradır ve sistem safe durumdadır. Son Work (10, 5, 7) toplam kopya sayısına eşittir. $\langle P_1, P_3, P_4, P_2, P_0 \rangle$ da geçerli bir güvenli sıradır. Sonuçlar python ile denetlendi.

### Soru 2: Çevrimsiz resource allocation graph

(ekrandan, 00:25:00) R1 ve R3'ten birer, R2'den iki, R4'ten üç kopya vardır. Kenarlar: $P_1 \rightarrow R_1$, $R_1 \rightarrow P_2$, $P_2 \rightarrow R_3$, $R_3 \rightarrow P_3$, $R_2 \rightarrow P_1$, $R_2 \rightarrow P_2$. Bu sistemde deadlock var mıdır? Grafa $P_3 \rightarrow R_2$ kenarı eklenirse ne olur?

**Cevap (derste verildi):** İlk grafta okların yönü izlenince kapalı çevrim kurulamaz; deadlock yoktur. $P_3 \rightarrow R_2$ eklenince $P_1 \rightarrow R_1 \rightarrow P_2 \rightarrow R_3 \rightarrow P_3 \rightarrow R_2 \rightarrow P_1$ ve $P_2 \rightarrow R_3 \rightarrow P_3 \rightarrow R_2 \rightarrow P_2$ çevrimleri oluşur. P1, P2'yi; P2, P3'ü; P3, P1 ya da P2'yi bekler ve deadlock vardır.

### Soru 3: Çevrim var ama deadlock var mı?

(ekrandan, 00:30:00) R1 ve R2'nin ikişer kopyası vardır. Kenarlar: $P_1 \rightarrow R_1$, $R_1 \rightarrow P_2$, $R_1 \rightarrow P_3$, $P_3 \rightarrow R_2$, $R_2 \rightarrow P_1$, $R_2 \rightarrow P_4$. Grafta çevrim var mıdır, deadlock var mıdır?

**Cevap (derste verildi):** $P_1 \rightarrow R_1 \rightarrow P_3 \rightarrow R_2 \rightarrow P_1$ çevrimi vardır, ama deadlock yoktur. P2 ve P4 başka kaynak beklemez; bitince R1 ve R2'nin birer kopyası boşalır, P1 ve P3 de işini tamamlayabilir.

### Soru 4: Wait-for graph'ta çevrimler

(ekrandan, 01:35:00) Bölüm 10.3'teki resource allocation graph'tan wait-for graph'ı elde edin ve deadlock'taki proses gruplarını bulun.

**Cevap (derste verildi):** Wait-for graph kenarları $P_1 \rightarrow P_2$, $P_2 \rightarrow P_3$, $P_2 \rightarrow P_4$, $P_2 \rightarrow P_5$, $P_3 \rightarrow P_4$, $P_4 \rightarrow P_1$'dir. Çevrimler $P_1 \rightarrow P_2 \rightarrow P_3 \rightarrow P_4 \rightarrow P_1$ ve $P_1 \rightarrow P_2 \rightarrow P_4 \rightarrow P_1$'dir. Deadlock grupları $\{P_1, P_2, P_3, P_4\}$ ve $\{P_1, P_2, P_4\}$'tür.

## Dersin Toparlaması

Bu derste deadlock'un ne olduğu, hangi dört koşulun (mutual exclusion, hold and wait, no preemption, circular wait) birlikte gerçekleşmesiyle oluştuğu ve resource allocation graph ile nasıl gösterildiği işlendi. Grafta çevrim yoksa deadlock olmadığı, tek kopyalı kaynaklarda çevrimin deadlock demek olduğu, çok kopyalı kaynaklarda ise çevrimin yalnız deadlock olasılığını gösterdiği örneklerle görüldü. Ardından deadlock ile baş etmenin yolları ele alındı: koşullardan birini kaldıran ama kaynak kullanımını düşüren prevention; a priori maksimum taleplere dayanıp sistemi safe durumda tutan avoidance (tek kopyada claim edge'li graf, çok kopyada Banker's algoritması); wait-for graph ile çevrim arayan detection ve prosesleri sonlandırarak yapılan recovery.

Dersin ana mesajı, bu yöntemlerin hepsinin işlemci ve bellek açısından pahalı olduğu ve işletim sisteminin "iyi bir katalizör" olması gerektiğidir. Bu yüzden UNIX dahil çoğu işletim sistemi problemi yok sayar: kernel içindeki deadlock'tan işletim sistemi yazarları, uygulamadaki deadlock'tan ise uygulamayı yazan programcı sorumludur. Bu da önceki derslerde görülen senkronizasyon araçlarının (semaforlar, mutex'ler, klasik senkronizasyon problemleri) doğru kullanılmasının önemini bir kez daha gösterir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
