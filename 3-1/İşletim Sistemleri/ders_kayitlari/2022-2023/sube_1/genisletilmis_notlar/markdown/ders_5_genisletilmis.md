# Ders 5 Genişletilmiş Notu: Kilitlenme (Deadlock): Sistem Modeli, Kaynak Atama Grafı, Önleme ve Kaçınma

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Kilitlenme ile başa çıkma yaklaşımları
- 2. Sistem modeli
- 3. Kilitlenmenin dört şartı
- 4. Kaynak atama grafı
- 5. Kilitlenmeyi ele alma yöntemleri
- 6. Kilitlenme önleme
- 7. Kilitlenmeden kaçınma ve güvenli durum
- 8. Banker algoritması
- Örnek Sorular
- Dersin Toparlaması

## 1. Kilitlenme ile başa çıkma yaklaşımları

Ders, Silberschatz, Galvin ve Gagne'nin *Operating System Concepts* (9. baskı) kitabının 7. bölümü "Deadlocks" slaytlarıyla işlendi (ekrandan, 00:05:00). Bölümün konu başlıkları sistem modeli, kilitlenmenin nitelendirilmesi (deadlock characterization), kilitlenmeyi ele alma yöntemleri, önleme (prevention), kaçınma (avoidance), tespit (detection) ve kilitlenmeden kurtarmadır (recovery) (ekrandan, 00:10:00).

Hoca, dönemin başından beri işletim sisteminin uğraştığı sorunlara örnek verirken kilitlenmeye sık değindiğini hatırlattı. Kilitlenme konusunda yapılabilecekler üç ana yaklaşımda toplanır:

- **Olmasını önlemek.** Bunun için sürekli kontrol yapmak, yani aktif olarak enerji harcamak gerekir.
- **Olmasına izin vermek.** Engellemek için bir şey yapılmaz. Ama oluştuğunda önce bunu fark etmek, sonra çözmek için bir şey yapmak gerekir.
- **Tamamen görmezden gelmek.** Hoca bunu şöyle anlattı: kilitlenme kitaplarda 50 sayfa anlatılır, şöyle olur, böyle çözülür, şu algoritmalar vardır; ama özellikle bugün kullandığımız etkileşimli işletim sistemlerinde iş "olursa olur, olunca kullanıcı çözsün" noktasına bağlanır. Çünkü çözümün maliyeti, kazancına değmez ("attığın taş ürküttüğün kurbağaya değmez").

Bu yüzden ders şu sırayla ilerledi: önce sistemin bileşenlerini tarif eden sistem modeli, sonra kilitlenmenin dört temel şartı, sonra önleme, kaçınma ve tespit. Tespit aslında kurtarma için gereklidir; kilitlenme olduğunu fark etmeden ondan kurtulamazsınız.

## 2. Sistem modeli

Kilitlenmeyi algılamak, fark etmek ya da çözmek için sistemin o anki durumunu ifade edebilmek gerekir. Sistem burada işletim sisteminin o anki yapısıdır: içinde **kaynaklar** (işlemci, bellek, dosya, çevre birimleri) ve bu kaynakları kullanmak isteyen **süreçler** vardır. Bu yapının yalnız yazıyla değil, görsel ve grafiksel olarak da ifade edilmesi istenir.

- Kaynaklar $R_1, R_2, R_3, \dots$ diye adlandırılır.
- Süreçler $P_1, P_2, P_3, \dots$ diye adlandırılır.
- Bir süreç bir kaynakla şu işlemleri yapar: kaynağı **ister** (request); istek karşılanırsa (grant) kaynağı **kullanır** (use); işi bitince kaynağı **bırakır** (release).
- Bir kaynağın birden çok kopyası olabilir: $R_i$ kaynağının $W_i$ kopyası (instance) bulunabilir.

## 3. Kilitlenmenin dört şartı

Kilitlenme, dört şartın aynı anda sağlanması hâlinde ortaya çıkabilir (ekrandan, 00:15:00). Hoca şartları slayttaki sıradan farklı bir sırayla anlattı.

### 3.1 Kesintisizlik (no preemption)

Kesinti (preemption) şimdiye kadar işlemci zamanlamasında konuşulmuştu: sürecin işlemciden, kendi isteği dışında işletim sistemi tarafından alınabilmesi. Burada aynı fikir kaynaklar için söylenir. Süreç bir kaynağı aldığında onu kullanır ve **yalnız kendi istediği zaman** bırakır. Kesinti olsaydı işletim sistemi verdiği kaynağı herhangi bir anda geri alabilirdi. Slayttaki tanım: kaynak, yalnız onu tutan süreç tarafından, görevini tamamladıktan sonra gönüllü olarak bırakılabilir.

### 3.2 Tut ve bekle (hold and wait)

Bir kaynağa ihtiyacınız varsa onu alırsınız; o elinizdeyken başka bir kaynağı almaya çalışırsınız ve ilkini bırakmazsınız. Yani bir taraftan tutar (hold), bir taraftan beklersiniz (wait). Slayttaki tanım: en az bir kaynağı tutan bir süreç, başka süreçlerin tuttuğu ek kaynakları almak için beklemektedir. Hoca, korunma yolunu şimdiden işaret etti: dört şarttan birinin oluşmasını engellemek. Örneğin tut ve bekleyi engellemek için kaynakların tek tek alınıp tutulması yerine toplu hâlde istenmesi sağlanabilir.

### 3.3 Karşılıklı dışlama (mutual exclusion)

Kaynak herhangi bir anda yalnız tek bir süreç tarafından kullanılabilir olmalıdır. Örneğin kaynak bir dosyaysa ve o dosyayı aynı anda birden çok süreç okuyabiliyorsa, orada karşılıklı dışlama yoktur. Kilitlenme için kaynağın kullanımının karşılıklı dışlamalı olması gerekir.

### 3.4 Döngüsel bekleme (circular wait)

Ortamda herkesin birbirini beklediği dairesel bir bekleme olmalıdır. Slayttaki tanım (ekrandan, 00:15:00): bekleyen süreçlerden oluşan bir $\{P_0, P_1, \dots, P_n\}$ kümesi vardır; $P_0$, $P_1$'in tuttuğu bir kaynağı; $P_1$, $P_2$'nin tuttuğu bir kaynağı; ...; $P_{n-1}$, $P_n$'nin tuttuğu bir kaynağı; $P_n$ de $P_0$'ın tuttuğu bir kaynağı bekler. Hoca, döngünün böyle sıralı ve numaralı olması gerekmediğini, ama o kilitlenmeye dahil bütün süreçlerin kendi aralarında dairesel bir bekleme içinde olması gerektiğini vurguladı.

### 3.5 Kilitlenme neden oluşur: senkronizasyon araçlarının yanlış kullanımı

İşletim sistemi kullanıcıya senkronizasyon için mutex ve semafor gibi mekanizmalar ve bunlar üzerinde `wait` ve `post` gibi işlemler sunar. Bunların yanlış kullanımı da kilitlenmeye yol açabilir. Kritik bölüme (critical section) girerken `wait`, çıkarken `post` (signal) yapılması gerekir. Çıkışta `signal` yerine yine `wait` çağırmak ya da farklı hatalı bir yapı kurmak bir ya da iki sürecin birbirini kilitlemesine neden olabilir.

## 4. Kaynak atama grafı

Sistem modelini daha okunur hâle getirmek için **kaynak atama grafı** (resource-allocation graph, RAG) kullanılır (ekrandan, 00:20:00). Sistemdeki bütün kaynaklar ve onları kullanan ya da kullanmak isteyen bütün süreçler bir graf içinde sembollerle gösterilir.

- Düğüm kümesi $V$ iki türe ayrılır: süreçler $P = \{P_1, \dots, P_n\}$ ve kaynak türleri $R = \{R_1, \dots, R_m\}$.
- Bütün kenarlar yönlüdür. Süreç-kaynak ilişkilerinden ikisi graf için önemlidir:
  - **İstek kenarı** (request edge): $P_i \to R_j$. Süreç kaynağı istiyorsa süreçten kaynağa ok çizilir.
  - **Atama kenarı** (assignment edge): $R_j \to P_i$. Kaynak sürece atanmışsa, yani süreç onu kullanıyorsa kaynaktan sürece ok çizilir.
- Süreç bir daireyle, içine adı yazılarak gösterilir. Kaynak bir kareyle gösterilir. Kaynağın birden çok kopyası varsa karenin içine kopya sayısı kadar nokta (bazen küçük kareler) konur.

### 4.1 Birinci örnek: döngüsüz graf

Slayttaki graf (ekrandan, 00:25:00) metin olarak şöyledir:

| Kaynak | Kopya sayısı | Atandığı süreç(ler) |
|---|---|---|
| $R_1$ | 1 | $P_2$ |
| $R_2$ | 2 | $P_1$ (1 kopya), $P_2$ (1 kopya) |
| $R_3$ | 1 | $P_3$ |
| $R_4$ | 3 | boşta |

İstekler: $P_1 \to R_1$, $P_2 \to R_3$.

Hoca "Bu sistemde kilitlenme var mı?" diye sordu. Bir öğrencinin "R2'de var sanki" cevabı üzerine iki düzeltme yaptı. Birincisi, kilitlenme bir kaynakta olmaz; sistem içinde belli bir süreç grubu arasında olur. "P1, P2 ve P3 arasında var" ya da "P1 ile P2 arasında var" gibi söylenmelidir.

**Soru:** R2 hem P1'i hem P2'yi istiyor gibi görünüyor; sorun orada mı? **Cevap:** Kaynak süreci isteyemez. Aktif olan, istekte bulunan ve eylem yapan her zaman süreçtir. Buradaki oklar R2'nin bir kopyasının P1'e, bir kopyasının P2'ye **atandığını** gösterir. Örneğin P1 bir istekte bulunmuş, o sırada R2'de boş kopya varmış ve ona atanmıştır.

Okların yönü izlenince $P_1 \to R_1 \to P_2 \to R_3 \to P_3$ diye gidilir ve $P_3$'ten çıkan ok yoktur. R2'den gelen oklar bir daire gibi görünse de yönler izlenince döngü oluşmaz. Döngüsel bekleme şartı sağlanmadığı için kilitlenme yoktur.

### 4.2 İkinci örnek: kilitlenmeli graf

Hoca işi karmaşıklaştırdı: aynı grafta $P_3$ artık $R_2$'yi istemektedir ($P_3 \to R_2$). <!-- BELİRSİZ: bu slaydın karesi yok; graf, altyazıdaki anlatımdan ve birinci örneğe eklenen tek kenardan kuruldu. -->

Bu durumda iki döngü vardır:

- Küçük döngü: $P_2 \to R_3 \to P_3 \to R_2 \to P_2$.
- Büyük döngü: $P_1 \to R_1 \to P_2 \to R_3 \to P_3 \to R_2 \to P_1$.

R2'nin iki kopyası da P1 ve P2'dedir; herkes birbirinin elindekini bekler. Dairesellik de vardır; dolayısıyla sistem kilitlenmiştir.

### 4.3 Üçüncü örnek: döngü var, kilitlenme yok

Slaytın başlığı zaten kilitlenme olmadığını söylüyordu. Altyazıdaki anlatıma göre graf şöyledir: <!-- BELİRSİZ: bu slaydın karesi yok; yapı altyazıdaki anlatımdan kuruldu. -->

- $R_2$ (2 kopya): bir kopyası $P_1$'de, bir kopyası $P_4$'te.
- $R_1$ (2 kopya): kopyaları $P_2$ ve $P_3$'te.
- İstekler: $P_1 \to R_1$, $P_3 \to R_2$.

Burada $P_1 \to R_1 \to P_3 \to R_2 \to P_1$ döngüsü vardır. Ama bir öğrencinin belirttiği gibi R2'nin iki kopyası olduğundan P4 bırakınca P3 onu kullanabilir ve döngü bozulur. Farklı yürütme sıraları mümkündür:

- P4 çalışıp R2'yi bırakır; P3 R2'yi alır, zaten R1'i de tuttuğu için çalışıp biter; R1 boşalır ve P1 onu alıp devam eder.
- Ya da P2 (yalnız R1'e ihtiyacı var ve onu tutuyor) çalışıp biter, R1'i bırakır; P1 R1'i alıp biter, R2 boşalır ve P3 onu alır.

Yani döngü vardır, ama farklı sıralarla çalıştırıldığında sistem düzgün biçimde sonlanabilir; kilitlenme yoktur.

### 4.4 Temel çıkarımlar

Kaynak atama grafına dökünce iş çok kolaylaşır (ekrandan, 00:30:00):

- Graf döngü içermiyorsa kilitlenme yoktur.
- Graf döngü içeriyorsa iki durum incelenir:
  - Her kaynak türünden yalnız bir kopya varsa kilitlenme vardır. Örneğin üçüncü örnekte R1 ve R2'nin tek kopyalı olduğu, P2 ve P4'ün bulunmadığı düşünülürse: P1 R1'i ister, R1 P3'tedir; P3 R2'yi ister, R2 P1'dedir; kesin kilitlenme.
  - Kaynak türlerinden birden çok kopya varsa yalnız kilitlenme olasılığı vardır. Sonra buradan çıkılabilecek bir yürütme sırası olup olmadığı incelenmelidir.

> **Hocanın vurgusu:** Kilitlenme bir kaynakta değil, bir süreç grubu arasında olur; cevap verirken kilitlenmenin hangi süreçler arasında olduğu söylenmelidir.

## 5. Kilitlenmeyi ele alma yöntemleri

Bir işletim sisteminde uygulanabilecek üç temel yöntem vardır:

1. **Sistemin hiçbir zaman kilitlenmeye girmeyeceğini garanti etmek.** Bu, iki farklı yolla yapılır: kilitlenme önleme (prevention) ve kilitlenmeden kaçınma (avoidance).
2. **Kilitlenmeye izin verip sonra çözmek.** Kilitlenmeyi engellemek bir yüktür. İzin vermek yük getirmez, ama oluşan kilitlenmeyi çözmek bir yük getirir. Ayrıca çözebilmek için kilitlenme olduğunu anlamak, yani sistemi izlemek gerekir; bu da ek bir yüktür.
3. **Sorunu görmezden gelmek** ve sistemde hiç kilitlenme olmuyormuş gibi davranmak. Bugün kullanılan çoğu işletim sistemi böyle davranır; sorunun kullanıcı ya da sistem yöneticisi tarafından çözülmesi beklenir. Örneğin masaüstünde uzun süre cevap vermeyen bir süreç varsa Windows'ta görev yöneticisini açıp süreci sonlandırırsınız; Linux'ta süreç listesini döküp (`ps` ile) `kill` ile süreci yok edersiniz. <!-- BELİRSİZ: hocanın söylediği ps seçenekleri altyazıda bozuk ("PSX'e, F, L, F"). -->

## 6. Kilitlenme önleme

Önlemede yapılan şey, kilitlenmenin dört şartından birini seçip ona "saldırmaktır"; yani isteklerin yapılabileceği yolları kısıtlamaktır (ekrandan, 00:35:00).

### 6.1 Karşılıklı dışlama

Kaynaklar doğaları gereği iki sınıfa ayrılır: paylaşılabilen ve paylaşılamayan. Slayta göre paylaşılabilen kaynaklarda (örneğin salt okunur dosyalar) karşılıklı dışlama gerekmez, paylaşılamayan kaynaklarda ise sağlanmak zorundadır. Paylaşılamayan bir kaynağın karşılıklı dışlamalı olmasını engellemek pek mümkün değildir; bu yüzden bu şartı ortadan kaldırmak kolay değildir.

### 6.2 Tut ve bekle

Normalde süreç bir kaynağa ihtiyaç duyunca onu ister, çalışır, sonra başka bir kaynağa ihtiyaç duyunca onu ister; yani elinde kaynak tutarken başka kaynak ister. Bu şartı kırmak için bir süreç kaynak istediğinde elinde başka hiçbir kaynak tutmaması sağlanır. İki yol vardır:

- **Bütün ihtiyacı baştan bildirmek.** Süreç çalışmaya başladığı anda ihtiyaç duyduğu bütün kaynakları önceden ister ve alır. Bu verimli değildir, çünkü kaynak ihtiyacı uygulamanın akışında ulaşılan duruma bağlıdır. Örneğin bir dosyayı açarken dosyanın boyutuna ya da içeriğine göre bazen 1 KB'lık, bazen 1 MB'lık bir tampon gerekir. Ağdan paket alırken karşı taraf genelde 100 baytlık paketler gönderip bir anda 1 MB'lık bir paket gönderebilir. Herkes en kötü duruma göre bildirim yaparsa 10 KB'lık bellekle çözülecek bir iş için megabaytlarca bellek harcanır; kaynaklar kötü kullanılır.
- **Yeni istekten önce elindekileri bırakmak.** Süreç herhangi bir kaynak istemeden önce elindeki bütün kaynakları bırakıp hepsini toptan yeniden ister. Örneğin yeni bir dosya açmak için daha önce açılmış bütün dosyaları kapatıp hepsini birden yeniden istemek gerekir. Bu, çalışma sırasında sürekli aç-kapa demektir; ek iş yükü getirir ve oldukça kötü bir yaklaşımdır. Ayrıca kaynaklar bırakılıp yeniden istendiğinde hepsi uygun değilse beklemek gerekir; isteği bir türlü karşılanamayan süreç açlığa (starvation) düşebilir.

Slayttaki özet: düşük kaynak kullanımı, açlık mümkün. Yani karşılıklı dışlamanın aksine burada bir çözüm şekli vardır, ama uygulandığında performansa etkisi ciddi biçimde kötüdür.

### 6.3 Kesintisizlik

Burada kırılmak istenen şey, sürecin kaynaklarını "bir ömür boyu" tutmasıdır (ekrandan, 00:40:00). Kurulabilecek yapı şöyledir: elinde bir grup kaynak olan süreç yeni bir kaynak ister. Kaynak boştaysa hemen verilir ve süreç devam eder. Verilemiyorsa süreçten elindeki kaynakları bırakması istenir.

Hocanın örneği: A, B, C, D diye dört kaynak var. A, B ve C sizde; D'yi istiyorsunuz ama şu an verilemiyor. O zaman A, B ve C'yi de bırakırsınız ve dört kaynak birden alınabilir olana kadar askıya alınırsınız (suspend). Slayttaki ifadeyle: bırakılan kaynaklar sürecin beklediği kaynaklar listesine eklenir ve süreç ancak eski kaynaklarını ve istediği yeni kaynakları birlikte alabildiğinde yeniden başlatılır.

Sakıncaları:

- Yine açlık olasılığı vardır; özellikle çok kaynak isteyen bir süreç bir türlü çalıştırılamayabilir.
- Performans kaybı ciddidir. Birinci, ikinci, üçüncü kaynağı alıp dördüncüyü alamayınca üçünü de bırakırsınız; yapılan iş boşa gider ve kaynak kullanımı (utilization) düşer.

### 6.4 Döngüsel bekleme

Birbirini beklemeyen bir süreç grubu oluşturmak gerekir. Bunun bir yolu kaynakları numaralandırmak (enumerate) ve süreçlerin kaynaklara sıralı biçimde erişmesini sağlamaktır: önce düşük numaralı kaynaklar, sonra yüksek numaralı kaynaklar istenir. Slayttaki ifadeyle: bütün kaynak türleri üzerinde tam bir sıralama tanımlanır ve her süreç kaynakları artan numara sırasıyla ister.

Bu da oldukça zordur. Programın akışında bir taraftan dosya, bir taraftan ağ, bir taraftan aygıt, bir taraftan bellek erişimi gerekir; hangi kaynağın ne zaman isteneceği ciddi biçimde programın akışına bağlıdır. Hoca bunu çekirdek tasarımındaki katmanlı yaklaşımın (layered approach) sorununa benzetti: her katman bir alt katmandan hizmet alır; ama özellikle sanal bellek yönetiminde aygıt da, bellek de gerekir ve "kim kimin altında, kim kimin üstünde olacak" sorusu çıkmaza girer. Döngüsel bekleme için önerilecek her sıralama benzer bir sorunla karşılaşır.

### 6.5 Önlemenin genel değerlendirmesi

Önleme teoride vardır ve yapılabilir. Uygulamada özellikle kesintisizliği ya da tut ve bekleyi kırmak daha makuldür, ama sonuç genellikle sistem performansının ciddi biçimde düşmesidir. Slaytlardaki kod örneklerine girilmedi; kitaptan bakılması önerildi.

> **Hocanın vurgusu:** Önleme mümkündür, ama hangi şart kırılırsa kırılsın performans ciddi biçimde düşer.

## 7. Kilitlenmeden kaçınma ve güvenli durum

### 7.1 Temel fikir

Kaçınmada her süreç en baştan, en kötü durum senaryosunda hangi kaynaktan ne kadar kullanacağını bildirir. Böylece isteklerin toplam kaynak miktarını aşıp aşmadığı önceden bilinir. Hoca bunu ağlardaki hizmet kalitesine (QoS, quality of service) benzetti: önceden "bu kadar bellek, bu kadar şu, bu kadar bu kullanacağım" dersiniz; sistem elinde bunlara uyan yapı (A, B, C kaynaklarından yeterli kopya) olup olmadığına bakar. Yoksa sizi sisteme almaz. Sisteme almadığı için kilitlenme olmaz, ama siz de beklersiniz.

Bir süreç sisteme kabul edildiğinde (admit) ve kaynaklar atandığında sistemin hâlâ **güvenli durumda** (safe state) olup olmadığı denetlenmelidir.

### 7.2 Güvenli durum

Slayttaki tanım (ekrandan, 00:45:00): bir süreç boştaki bir kaynağı istediğinde sistem, hemen atamanın sistemi güvenli durumda bırakıp bırakmayacağına karar vermelidir. Sistemdeki bütün süreçlerden oluşan öyle bir $\langle P_1, P_2, \dots, P_n \rangle$ sırası varsa sistem güvenli durumdadır: her $P_i$ için, $P_i$'nin hâlâ isteyebileceği kaynaklar, boştaki kaynaklar ile $j < i$ olan bütün $P_j$'lerin tuttuğu kaynakların toplamıyla karşılanabilir.

Hocanın anlatımıyla: sistemdeki mevcut kaynaklar sisteme yeni girecek $P_i$'nin ihtiyacını tek başına karşılamayabilir, ama başka bir $P_j$'nin elindeki kaynaklar bırakıldığında karşılanabilir. Bu durumda $P_i$ bekletilir; $P_j$ bitince $P_i$ ihtiyacını karşılar, çalışır, biter ve kaynaklarını bırakır; ondan sonra gelecek süreç de ihtiyacını benzer biçimde karşılar. Yani sistemin sorunsuz çalışmasını sağlayan bir yürütme sırası varsa sistem güvenli durumdadır.

- Sistem güvenli durumdaysa kilitlenme yoktur.
- Güvenli durumda değilse kesin kilitlenme denemez, kilitlenme olasılığı vardır.
- Kaçınmanın amacı sistemin sürekli güvenli durumda kalmasını sağlamaktır.

Güvenli olup olmadığını anlamak için, önceki graflarda yapıldığı gibi bir yürütme sırası bulmak gerekir: "önce şu çalışırsa bu boşalır, bu ona geçer, kaynaklar şöyle olur" diye. Her kaynaktan tek kopya varsa bunun yolu kaynak atama grafından geçer; birden çok kopya varsa Banker algoritması kullanılır.

### 7.3 Talep kenarlı kaynak atama grafı

Kaynak atama grafına bir kenar türü daha eklenir: **talep kenarı** (claim edge). Düz çizgiyle değil, kesikli çizgiyle gösterilir: $P_i \dashrightarrow R_j$. Anlamı, sürecin o kaynağı ileride isteyebileceğidir. Kaçınmada hep en büyük kaynak ihtiyacından söz edildiği için, sürecin kesin alacakları değil, ileride alabilecekleri de gösterilir.

- Süreç kaynağı istediğinde talep kenarı istek kenarına dönüşür.
- Kaynak uygun olduğunda ve sürece atanabildiğinde istek kenarı atama kenarına ($R_j \to P_i$) dönüşür.

Slayttaki graf (ekrandan, 00:50:00):

- $R_1 \to P_1$: R1, P1'e atanmış.
- $P_2 \to R_1$: P2, R1'i istiyor.
- $P_1 \dashrightarrow R_2$ ve $P_2 \dashrightarrow R_2$: P1 ve P2, R2'yi isteyebilir.

Sonraki slaytta güvensiz durum (unsafe state) gösterildi: P2 R2'yi istemiş ve R2 ona atanmıştır ($R_2 \to P_2$). Şu an döngü yoktur, ama P1'in R2 için talep kenarı vardır. P1 isteğini yaptığı anda $P_1 \to R_2 \to P_2 \to R_1 \to P_1$ döngüsü oluşur. Bu yüzden atama yapıldığı anda durum güvensiz olmuştur; yapılması gereken R2'nin P2'ye atanmasını engellemekti.

Genel kural: bir istek atamaya çevrildiğinde sistemi güvensiz duruma sokuyorsa o atama yapılmaz, süreç bekletilir.

## 8. Banker algoritması

### 8.1 Ön koşullar ve veri yapıları

Talep kenarlı grafın çok kopyalı kaynaklardaki karşılığı Banker algoritmasıdır. Aynı şart geçerlidir: her süreç kullanacağı en büyük kaynak miktarını önceden belirtmek zorundadır. Ayrıca süreçlerin kaynaklarının tamamını aldıktan sonra belli bir süre içinde onları bırakacağı varsayılır; kaynakları hiç bırakmayan bir süreç sistemi zaten kilitler.

Her kaynağın farklı sayıda kopyası olabildiği için tutulan, istenen ve verilen miktarların ayrı ayrı izlenmesi gerekir. $n$ süreç sayısı, $m$ kaynak türü sayısı olmak üzere dört temel veri yapısı vardır (ekrandan, 00:55:00):

- **Available:** uzunluğu $m$ olan vektör. Available[$j$] $= k$ ise $R_j$ türünden $k$ kopya boştadır.
- **Max:** $n \times m$ matris. Max[$i,j$] $= k$ ise $P_i$, $R_j$ türünden en çok $k$ kopya isteyebilir. Her satır o sürecin bütün kaynaklardan en çok kaçar tane isteyeceğini gösterir.
- **Allocation:** $n \times m$ matris. Allocation[$i,j$] $= k$ ise $P_i$'ye şu an $R_j$ türünden $k$ kopya atanmıştır.
- **Need:** $n \times m$ matris. Need[$i,j$] $= k$ ise $P_i$'nin görevini bitirmek için $R_j$'den $k$ kopyaya daha ihtiyacı olabilir.

$$Need[i,j] = Max[i,j] - Allocation[i,j]$$

Hocanın örneği: bir süreç birinci kaynaktan 3, beşinci kaynaktan 5 tane istiyor; elinde birinci kaynaktan 2, beşinci kaynaktan 2 tane var. O zaman ihtiyacı birinci kaynaktan 1, beşinci kaynaktan 3 tanedir.

### 8.2 Güvenlik algoritması

Matrisler arasında gezinerek "hangi süreçleri hangi sırayla çalıştırırsam sistemi sonuca ulaştırırım" sorusu cevaplanır. Bunun için iki veri yapısı daha kullanılır: uzunluğu $m$ olan **Work** (kaynakların o anki durumu, başlangıçta Work = Available) ve uzunluğu $n$ olan **Finish** (hangi sürecin bittiğini gösterir, başlangıçta hepsi false).

1. Finish[$i$] = false olan ve Need$_i \le$ Work sağlayan, yani ihtiyacı şu an boştaki kaynaklarla karşılanabilen ve henüz bitmemiş bir süreç bulunur.
2. Bu süreç çalışıp bitmiş sayılır: elindeki kaynaklar Work'e eklenir (Work = Work + Allocation$_i$) ve Finish[$i$] = true yapılır.
3. 1. adıma dönülür ve başka bir süreç aranır.
4. Bütün süreçler bitirilebiliyorsa, yani bir yürütme sırası bulunabiliyorsa sistem güvenlidir; bulunamıyorsa güvensizdir.

Hocanın özetiyle: yapılan şey "önce bunu, sonra bunu, sonra bunu çalıştırsak ne olur" diye test etmektir.

### 8.3 Sayısal örnek

Slayttaki örnek (ekrandan, 01:00:00): 5 süreç ($P_0$-$P_4$) ve 3 kaynak türü vardır: A (10 kopya), B (5 kopya), C (7 kopya). $T_0$ anındaki durum ve buradan hesaplanan Need matrisi:

| Süreç | Allocation (A B C) | Max (A B C) | Need = Max $-$ Allocation (A B C) |
|---|---|---|---|
| $P_0$ | 0 1 0 | 7 5 3 | 7 4 3 |
| $P_1$ | 2 0 0 | 3 2 2 | 1 2 2 |
| $P_2$ | 3 0 2 | 9 0 2 | 6 0 0 |
| $P_3$ | 2 1 1 | 2 2 2 | 0 1 1 |
| $P_4$ | 0 0 2 | 4 3 3 | 4 3 1 |

Available $= (3, 3, 2)$.

Hoca önce Need matrisini çıkardı ve en az ihtiyacı kalanların görece $P_3$ ve $P_1$ olduğunu gösterdi. Çözüm adımları:

- **Başlangıç:** Work $= (3,3,2)$.
- **$P_1$:** Need $= (1,2,2) \le (3,3,2)$; bir A, iki B ve iki C verilebilir. $P_1$ bitince elindeki $(2,0,0)$ geri gelir: Work $= (3,3,2) + (2,0,0) = (5,3,2)$.
- **$P_3$:** Need $= (0,1,1) \le (5,3,2)$; yalnız birer B ve C gerekir. Bitince: Work $= (5,3,2) + (2,1,1) = (7,4,3)$.
- **$P_4$:** Need $= (4,3,1) \le (7,4,3)$. Bitince: Work $= (7,4,3) + (0,0,2) = (7,4,5)$. (ara adım eklendi)
- **$P_2$ ve $P_0$:** Bu noktada $P_0$ da çalıştırılabilir; hangisinin seçileceği algoritmanın uygulanışına kalmıştır. En çok A isteyen $P_2$ (A'dan 9) için de kaynak yeter. $P_2$ önce çalışırsa Work $= (10,4,7)$, ardından $P_0$ ile $(10,5,7)$; $P_0$ önce çalışırsa Work $= (7,5,5)$, ardından $P_2$ ile $(10,5,7)$. (ara adım eklendi)

Sonuç: $\langle P_1, P_3, P_4, P_2, P_0 \rangle$ ve $\langle P_1, P_3, P_4, P_0, P_2 \rangle$ güvenli sıralardır. Sistem bu durumdan çıkabilir; bir yürütme sırası vardır, durum güvenlidir. Son Work değeri toplam kopya sayısına, $(10,5,7)$'ye eşittir. Hesaplar ve iki sıranın da geçerli olduğu python ile denetlendi.

> **Ek bilgi (derste anlatılmadı):** Bu $T_0$ durumu için birden fazla güvenli sıra vardır; python ile yapılan denemede 120 olası sıranın 16'sı güvenli çıktı. Banker algoritması için tek bir güvenli sıranın bulunması yeterlidir.

### 8.4 İstek değerlendirme

Hoca sonraki slayttaki iki soruyu sordu: sistem herhangi bir $T$ anında belli bir hâldeyken $P_4$'ten $(3,3,0)$, $P_0$'dan $(0,2,0)$ isteği gelirse bunlar verilebilir mi? Soruların sorulduğu durum tablosu karelerde yoktur. <!-- BELİRSİZ: istek sorusunun durum tablosu karede yok. Altyazıdaki değerler (o anda A'dan 2 kopya boş; P0'ın isteğinden sonra Allocation 0 3 0 ve Available 2 1 0) kitaptaki standart örnekle, yani P1'in (1,0,2) isteği karşılandıktan sonraki durumla tutarlıdır: Allocation P1 = 3 0 2, Need P1 = 0 2 0, Available = 2 3 0. -->

- **$P_4$'ün $(3,3,0)$ isteği:** kabul edilemez, çünkü o anda A'dan yalnız 2 kopya boştadır; 3 kopyalık istek karşılanamaz.
- **$P_0$'ın $(0,2,0)$ isteği:** önce isteğin verildiği varsayılır. $P_0$'ın ataması $(0,3,0)$, Available $(2,1,0)$ olur. Sonra bu durumdan çıkan bir yürütme sırası (örneğin önce $P_1$, sonra $P_3$, sonra $P_4$, sonra $P_2$ gibi) olup olmadığına bakılır. Hoca cevabı uzatmadan çıkılamayacağını, bu yüzden isteğin atanmaması gerektiğini söyledi.

> **Ders sonrası not:** Kitaptaki durumla denetlendiğinde (Need: $P_0 = (7,2,3)$, $P_1 = (0,2,0)$, $P_2 = (6,0,0)$, $P_3 = (0,1,1)$, $P_4 = (4,3,1)$; Available $(2,1,0)$) hiçbir sürecin Need'i Available'dan küçük ya da eşit değildir. Örneğin $P_1$ B'den 2 ister ama 1 boştadır; $P_3$ C'den 1 ister ama 0 boştadır. Python denemesi de güvenli bir sıra bulamadı; hocanın "verilmemeli" cevabı doğrudur.

Bölümün geri kalanı (kilitlenme tespiti ve kurtarma) derste işlenmedi; öğrencilerin bölümü sonuna kadar okuması istendi (ekrandan, 01:05:00).

## Örnek Sorular

**Soru 1** (ekrandan, 00:25:00; derste sözlü, 00:22:05): Birinci örnek grafta (R1 ve R3 tek kopyalı, R2 iki kopyalı, R4 üç kopyalı; R1→P2, R2→P1, R2→P2, R3→P3 atamaları; P1→R1 ve P2→R3 istekleri) kilitlenme var mı?

> **Çözüm (derste verildi):** Yok. Okların yönü izlenince $P_1 \to R_1 \to P_2 \to R_3 \to P_3$ diye gidilir ve döngü kapanmaz. Döngüsel bekleme şartı sağlanmadığı için kilitlenme yoktur. Kilitlenme olsaydı bir kaynakta değil, belli süreçler arasında olurdu.

**Soru 2** (derste sözlü, 00:26:29): Aynı grafta P3 R2'yi isterse kilitlenme olur mu?

> **Çözüm (derste verildi):** Olur. $P_2 \to R_3 \to P_3 \to R_2 \to P_2$ ve $P_1 \to R_1 \to P_2 \to R_3 \to P_3 \to R_2 \to P_1$ olmak üzere iki döngü vardır ve R2'nin iki kopyası da döngüdeki süreçlerdedir; herkes birbirinin elindekini bekler.

**Soru 3** (derste sözlü, 00:27:23): Döngünün bulunduğu her grafta kilitlenme var mıdır?

> **Çözüm (derste verildi):** Hayır. Üçüncü örnekte $P_1 \to R_1 \to P_3 \to R_2 \to P_1$ döngüsü vardır, ama R1 ve R2 iki kopyalı olduğu için P4 (ya da P2) bitip kaynağını bıraktığında döngü bozulur. Döngü varsa ve kaynaklar tek kopyalıysa kilitlenme vardır; çok kopyalıysa yalnız kilitlenme olasılığı vardır.

**Soru 4** (ekrandan, 01:00:00; derste sözlü, 00:58:21): 8.3'teki $T_0$ durumunda sistem güvenli midir? Güvenli bir sıra verin.

> **Çözüm (derste verildi):** Güvenlidir. Need: $P_0 (7,4,3)$, $P_1 (1,2,2)$, $P_2 (6,0,0)$, $P_3 (0,1,1)$, $P_4 (4,3,1)$. Work: $(3,3,2) \xrightarrow{P_1} (5,3,2) \xrightarrow{P_3} (7,4,3) \xrightarrow{P_4} (7,4,5) \xrightarrow{P_2} (10,4,7) \xrightarrow{P_0} (10,5,7)$. $\langle P_1, P_3, P_4, P_0, P_2 \rangle$ da güvenlidir (python ile denetlendi).

**Soru 5** (derste sözlü, 01:01:37): Sonraki durumda $P_4$'ün $(3,3,0)$ ve $P_0$'ın $(0,2,0)$ isteği verilebilir mi? <!-- BELİRSİZ: sorunun durum tablosu karede yok; aşağıdaki değerler 8.4'teki notta açıklandığı gibi kitaptaki standart durumdur. -->

> **Çözüm (derste verildi):** $P_4$'ün isteği verilemez; A'dan yalnız 2 kopya boştadır. $P_0$'ın isteği verilirse Available $(2,1,0)$ olur ve Need'i bununla karşılanabilen bir süreç kalmaz; durum güvensizdir, istek bekletilir.

## Dersin Toparlaması

Bu derste kilitlenmenin ne olduğu, nasıl modelleneceği ve nasıl engelleneceği işlendi. Sistem, kaynaklar ve süreçlerle modellendi; kilitlenmenin karşılıklı dışlama, tut ve bekle, kesintisizlik ve döngüsel bekleme şartlarının aynı anda sağlanmasıyla oluştuğu görüldü. Kaynak atama grafıyla döngü yoksa kilitlenme olmadığı, döngü varsa tek kopyalı kaynaklarda kilitlenmenin kesin, çok kopyalı kaynaklarda ise yalnız olası olduğu gösterildi. Önlemede dört şarttan biri kırılır, ama bu performansı ciddi biçimde düşürür. Kaçınmada süreçler en büyük ihtiyaçlarını baştan bildirir ve sistem her atamadan önce güvenli durumda kalıp kalmayacağını denetler: tek kopyalı kaynaklarda talep kenarlı grafla, çok kopyalı kaynaklarda Banker algoritmasıyla.

Bölümün kalan kısmı olan kilitlenme tespiti ve kurtarma öğrencilerin okumasına bırakıldı ve bir sonraki derste bu konular üzerinden sorular sorulacağı söylendi. Ardından 8. bölüme, bellek yönetimine (paging, segmentation) geçilecek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
