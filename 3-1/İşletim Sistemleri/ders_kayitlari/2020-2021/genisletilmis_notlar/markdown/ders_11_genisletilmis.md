# Ders 11 Genişletilmiş Notu: Klasik Senkronizasyon Problemleri, Monitörler ve Senkronizasyon Örnekleri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Senkronizasyon mekanizmalarını sınamak ve klasik problemler
- 2. Bounded-Buffer problemi
- 3. Readers-Writers problemi
- 4. Dining-Philosophers problemi
- 5. Semaforların yanlış kullanımı
- 6. Monitörler
- 7. Condition variable'lar
- 8. Monitörle filozof çözümü ve monitörün semaforla gerçeklenmesi
- 9. Koşullu bekleme ve kaynak ayırıcı monitör
- 10. İşletim sistemlerinde senkronizasyon örnekleri
- Örnek Sorular

## 1. Senkronizasyon mekanizmalarını sınamak ve klasik problemler

Önceki derste senkronizasyon problemine önce yalnız yazılımla yapılabilecek en basit çözümlerle bakılmış, bunun yetmediği ve donanım desteği gerektiği görülmüştü. Donanım çözümü daha soyut bir hale getirilerek önce mutex lock mekanizması, ardından semafor anlatılmıştı. Bu ders, ortaya atılan bir senkronizasyon mekanizmasının gerçekten işe yarayıp yaramadığının nasıl sınanacağıyla başlıyor.

Senkronizasyon için daha önce madde madde sayılan özellikler vardı: mutual exclusion (karşılıklı dışlama) sağlanmalı, bounded waiting (sınırlı bekleme) sağlanmalı ve gereksiz bekleme önlenmeli. Yeni bir mekanizmanın bu özellikleri taşıyıp taşımadığı, klasik senkronizasyon problemleri üzerinde denenir. Slayttaki ifadeyle bunlar, yeni önerilen senkronizasyon şemalarını test etmek için kullanılan klasik problemlerdir (ekrandan, 00:10:00):

- Bounded-Buffer Problem
- Readers and Writers Problem
- Dining-Philosophers Problem

Hoca bu problemlerin yalnız kâğıt üzerinde kalmadığını, uygulamalar birbirleriyle haberleşirken ya da bir uygulamanın alt parçaları o uygulamaya ayrılmış kaynakları kullanırken karşımıza çıktığını vurguladı. Adlarından gerçek hayattaki karşılıkları hemen anlaşılmasa da incelendiğinde birebir örtüştükleri görülür.

## 2. Bounded-Buffer problemi

### 2.1 Problem ve semaforlar

Adından anlaşılacağı gibi sınırları belli bir tampon (buffer) vardır. Tamponda n slot bulunur ve her slot bir öğe tutar. Bu öğe bir karakter, bir tam sayı, bir struct ya da bir nesne olabilir; ne olduğu probleme göre değişir. Önemli olan tamponda en fazla n öğe tutulabilmesidir.

Problemi çözmek için üç semafor kullanılır:

- `mutex`: 1 ile başlar. Karşılıklı dışlama sağlar. Hoca, karşılıklı dışlama için kullanılan semaforların her zaman 1 ile başlatılması gerektiğini hatırlattı.
- `full`: 0 ile başlar. Dolu slot sayısını sayar.
- `empty`: n ile başlar. Boş slot sayısını sayar.

`full` ve `empty` sayaç (counting) semaforlarıdır. Bunu ilk değerlerinden anlarız: 0 ve n ile başladıkları için kritik bölge koruması için değil, senkronizasyon için kullanılırlar.

### 2.2 Üretici prosesi

Bu tür problemler sınanırken üretici sonsuz bir döngü olarak yazılır. Üretici önce `wait(empty)` çağırır. `empty` n ile başladığı için değer sıfıra inene kadar döngü hiçbir kısıtlama olmadan döner. Semafor kuralını hatırlayalım: değer pozitifse azaltılır ve proses devam eder; değer negatife düşecekse `wait` çağıran proses bekleme kuyruğuna gider.

Adım adım ilk tur şöyledir:

- `wait(empty)`: `empty` n'den n-1'e iner.
- `wait(mutex)`: `mutex` 1'den 0'a iner, proses kritik bölgeye girer.
- Slayttaki açıklama "add next produced item to the buffer" der: yeni öğe tampona yerleştirilir. Yani tampona erişim bir kritik bölge olarak düşünülmüştür. Üretici tampona yazarken tüketici erişmemeli, üretilen veri tüketilmeden üzerine yenisi yazılmamalıdır.
- `signal(mutex)`: kritik bölgeden çıkılır.
- `signal(full)`: `full` 0'dan 1'e çıkar.

### 2.3 Tüketici prosesi

Tüketicinin yapısı slaytta şöyledir (ekrandan, 00:15:00):

```c
do {
    wait(full);
    wait(mutex);
    ...
    /* remove an item from buffer to next_consumed */
    ...
    signal(mutex);
    signal(empty);
    ...
    /* consume the item in next consumed */
    ...
} while (true);
```

Tüketici `wait(full)` ile başlar. Başlangıçta tampon tamamen boştur, `full` de 0 ile başlatılmıştır. 0'ı bir azaltmak negatif değer verir; semafor bunu izin vermediği için proses kendini bekleme kuyruğunda bulur. Üretici bir öğe üretip tampona koyduğunda ve `signal(full)` ile `full`'u artırdığında tüketici beklemeden çıkar ve çalışabilir hale gelir. Ortak tampondaki öğeyi almak için bu kez `mutex` üzerinden ortak alana girer. Çünkü ortak alana hem üretici hem tüketici erişir; biri yazarken diğeri okur ve bu işlemlerin sorunsuz ilerlemesi için alanın bir semaforla korunması gerekir. Öğe alınıp tampon bir öğe boşaldığında `signal(empty)` ile üreticiye "yeni bir yer açıldı" haberi verilir.

### 2.4 İki gözlem

Birinci gözlem: n elemanlı bir tamponda herhangi bir anda `full` ile `empty`'nin toplamı n'e eşit olmak zorundadır. Ne kadar doldurulduysa o kadar boşaltılır; biri dolu tarafı, diğeri boş tarafı gösterdiğine göre toplamları toplam slot sayısıdır.

İkinci gözlem: bu yapıda istenildiği kadar tüketici prosesi çalıştırılabilir. `full`, `mutex` ve `empty` birer semafordur ve semaforların `wait`/`signal` çağrıları üzerinden aynı kritik bölgeye girmek isteyen birden çok proses tarafından kullanılabildiği daha önce görülmüştü. Bir üretici ve n tüketici olabilir; tüketicilerin hepsinin yukarıdaki kodu çalıştırması yeterlidir.

## 3. Readers-Writers problemi

### 3.1 Veritabanı modeli

Bu problem aslında veritabanlarında karşımıza çıkan durumu modeller. Klasik bir veritabanına ya okumak ya da yazmak için gelinir: `select` sorgusu okuma, `insert`, `update` ve `delete` sorguları yazma yönündedir. Veritabanı ortak, paylaşılan bir yapıdır ve sorgu yapan prosesler ona eş zamanlı erişir; bir kısmı `select` yaparken bir kısmı `insert`, `update` ya da `delete` yapar. Readers-writers problemi bu durumu ve onu çözmek için önerilen senkronizasyon mekanizmalarının doğruluğunu test etmek için vardır.

Slayttaki tanım şöyledir (ekrandan, 00:20:00):

- Bir veri kümesi birden çok eş zamanlı proses arasında paylaşılır.
  - Readers (okuyucular) yalnız veri kümesini okur, hiçbir güncelleme yapmaz.
  - Writers (yazarlar) hem okuyabilir hem yazabilir.
- Problem: birden çok okuyucunun aynı anda okumasına izin vermek; paylaşılan veriye aynı anda yalnız tek bir yazar erişebilir.
- Okuyucu ve yazarların nasıl ele alındığına dair birkaç varyasyon vardır; hepsi bir tür öncelik içerir.
- Paylaşılan veri: veri kümesi, 1 ile başlayan `rw_mutex` semaforu, 1 ile başlayan `mutex` semaforu ve 0 ile başlayan `read_count` tam sayısı.

Hoca `select`'i okuyucuya, `update`'i ise okuyup düzenleyerek yazan yazara örnek verdi. Kritik nokta şudur: yazma yapılıyorsa okumak isteyen bekler; okuma yapılıyorken yeni bir okuma isteği gelirse bekletilmeden devam ettirilir. Okuma verinin durumunu değiştirmediği için aynı anda pek çok istemci okuyabilir. Okuma isteğinden önce başlamış bir yazma varsa okuyucuların bu yazmanın bitmesini beklemesi gerekir.

Bu tarif problemin bir senaryosudur. Başka senaryolarda okuyucular daha öncelikli olabilir ya da arka arkaya birikmiş okuyucuların arasına uzun süredir bekleyen bir yazar sokulabilir.

### 3.2 Yazar prosesi

İki semafor da adlarından anlaşılacağı gibi mutex türündedir, yani kritik bölge korumaya yöneliktir; binary semafor olarak yalnız 0 ve 1 değerlerini alırlar. `read_count` ise yeri geldikçe artırılıp azaltılan bir tam sayıdır.

Yazarı anlamak kolaydır. Yazarın denetlemesi gereken tek şey "yazabilir miyim?" sorusudur. `wait(rw_mutex)` ona yazma hakkı verirse aşağı iner, yazmayı yapar ve `signal(rw_mutex)` ile çıkar. <!-- BELİRSİZ: yazar kodunun slaytı karede yok; yapı altyazıdaki anlatımdan kuruldu. -->

### 3.3 Okuyucu prosesi

Okuyucuların durumu daha karışıktır. Okuma istekleri durdurulmadan eş zamanlı yürümelidir, ama o anda kaç okuma olduğunun sayısı da tutulmalıdır. Çünkü son okuyucu çıkmadan yazarlara izin verilmemelidir.

Hocanın örneği: bir okuyucu geldi, okuyor. Onun okuması bitmeden ikinci, üçüncü, dördüncü ve beşinci okuyucu geldi; sistemde veriyi okuyacak beş okuyucu var. Kurulan tutarlılık (consistency) modeline bağlı olarak bu beş okuyucu işini bitirmeden yazara izin verilmeyebilir, çünkü her biri aynı veriyi görmelidir. Aksi halde birinci okur, araya yazar girer, ikinci okur ve birinciden farklı veri görür; üçüncü ikinciyle aynı ama birinciden farklı veriyi görür. Bu senaryoda bunun olmaması istenir. O yüzden sistemde o an kaç okuyucu olduğu `read_count` ile tutulur.

Okuyucunun yapısı (ekrandan, 00:25:00):

```c
do {
    wait(mutex);
    read_count++;
    if (read_count == 1)
        wait(rw_mutex);
    signal(mutex);
    ...
    /* reading is performed */
    ...
    wait(mutex);
    read_count--;
    if (read_count == 0)
        signal(rw_mutex);
    signal(mutex);
} while (true);
```

Akış şöyledir:

- `read_count` bütün okuyucular tarafından artırılıp azaltıldığı için `mutex` ile korunarak güncellenir.
- `read_count` 1 olduysa bu proses ilk okuyucudur ve o sırada bir yazma sürüyor olabileceği için yazarları beklemelidir: `wait(rw_mutex)`.
- `wait(rw_mutex)` başarıyla sonuçlanıp ilk okuyucu içeri girdiğinde, sonra gelecek yazarlar bu ilk okuyucu tarafından durdurulmuş olur. Sonraki okuyucular yazarı beklemeden girer.
- Her okuyucu işini bitirince `read_count` bir azaltılır.
- `read_count` sıfıra indiğinde `rw_mutex` serbest bırakılır, çünkü o sırada yazarlar birikmiş olabilir.

> **Ders sonrası not:** Hoca son okuyucunun "read count mutex'ini" serbest bıraktığını söyledi; slayttaki kodda serbest bırakılan `rw_mutex`'tir (ekrandan, 00:25:00). Ayrıca hoca `read_count`'u "okuma yazma yapmak isteyen bütün proseslerin" artırdığını söyledi; kodda `read_count`'u yalnız okuyucular günceller.

### 3.4 Varyasyonlar ve starvation

Birinci varyasyon, yukarıda konuşulan çözümdür: sistemde o an aktif bir yazar yoksa hiçbir okuyucu bekletilmez; okuyucular geldikleri gibi neredeyse kesintisiz okur. İkinci varyasyonda sistemde kaç okuyucu aktif olursa olsun bir yazar gelirse okuyuculara ara verilir, ilk fırsatta yazar girer, işini yapıp çıkar, okuyucular kaldıkları yerden devam eder.

İki varyasyonun da starvation (açlık) ile sonuçlanabileceği görülür. Birincide okuyucuların arka arkaya kesintisiz gelmesiyle yazarlara hiç sıra gelmeyebilir. İkincide ise arka arkaya gelen yazarlar okuyuculara okuma zamanı bırakmayabilir.

> **Ek bilgi (derste anlatılmadı):** Ders kitabındaki ikinci varyasyon büyük olasılıkla şöyle tanımlanır: bir yazar hazır olduğunda yazmasını olabildiğince erken yapar, yani yazar bekliyorsa yeni gelen okuyucular okumaya başlayamaz. O sırada okumakta olan okuyucular kesilmez; yazar onların bitmesini bekler.

Readers-writers çok sık ihtiyaç duyulan bir programlama modelidir. Bu yüzden bazı işletim sistemlerinin çekirdeklerinde mutex lock gibi sistem çağrısı olarak sunulan reader-writer lock'lar vardır.

## 4. Dining-Philosophers problemi

### 4.1 Problemin kurgusu

Hocaya göre üç problem arasında en gelişmiş, en karmaşık ve en genel amaçlı olanı yemek yiyen filozoflar problemidir. Slayttaki kurgu şöyledir (ekrandan, 00:30:00):

- Filozoflar hayatlarını düşünmek ve yemek arasında gidip gelerek geçirir.
- Komşularıyla etkileşmezler; ara sıra kâseden yemek için iki çubuğu (birer birer) almaya çalışırlar.
  - Yemek için ikisine birden ihtiyaç vardır; bitince ikisini birden bırakırlar.
- 5 filozof durumunda paylaşılan veri:
  - Pirinç kâsesi (veri kümesi)
  - 1 ile başlayan `chopstick[5]` semaforu

Slayttaki çizimde yuvarlak masanın etrafında 5 sandalye, her filozofun önünde bir tabak, tabakların arasında birer çubuk ve ortada "RICE" yazan kâse vardır (ekrandan, 00:30:00). Her filozofun sağında ve solunda birer çubuk vardır; yemek isteyen filozofun iki çubuğa birden sahip olması gerekir.

Hoca pirincin taneli olmasının önemli olduğunu vurguladı. Pirinç kaşıkla yenmediği için her seferinde tanelerden birkaçı alınır; bu, bir kaynağın n kopyası olması durumunu sembolize eder. Kaynak kullanımında anlatılan istek, kullanım ve bırakma (request, use, release) aşamaları, bir kaynağın n kopyası varsa her kopya için ayrı ayrı yaşanır. Filozoflar masadan hiç kalkmaz, bütün yaşamlarını masada geçirir; pirinç eksildikçe belirli aralıklarla tazelenir.

Filozofların hayatı uyumak (beklemek), yemek ve boş kaldıklarında düşünmekle geçer. Hoca bunların proses durumlarına denk düştüğünü söyledi: ready, running ve waiting. Bu yüzden gerçek hayatı çok iyi modelleyen, kaliteli bir problem olduğunu belirtti.

Problem ilk olarak tek işlemci üzerinde çözülmüştür. Günümüzde ise her filozofun bağımsız bir işlemcide çalıştığı düşünülmeli, yani eş zamanlılık (concurrency) gerçekten aynı anda çalışma olarak anlaşılmalıdır.

### 4.2 Basit algoritma ve deadlock

Her filozof aynı anda sağındaki çubuğa uzansın. Bu durumda hiçbir filozofun solunda çubuk kalmaz. Hepsi bir kaynak tutmuş, ikincisi için diğerinin bırakmasını bekliyordur. Circular wait, hold and wait, no preemption ve mutual exclusion koşullarının dördü birden oluştuğu için deadlock meydana gelir. Hepsi solundakine uzansa da bir şey değişmez; bu kez sağ taraflarında alabilecekleri çubuk kalmaz. Daha akıllı bir çözüm gerekir.

Slayttaki filozof i'nin yapısı (ekrandan, 00:35:00):

```c
do {
    wait (chopstick[i] );
    wait (chopStick[ (i + 1) % 5] );
    //  eat
    signal (chopstick[i] );
    signal (chopstick[ (i + 1) % 5] );
    //  think
} while (TRUE);
```

`chopstick` bir semafor dizisidir. Filozof önce `chopstick[i]`'yi, sonra modüler hesapla `chopstick[(i + 1) % 5]`'i alır; bakış açısına göre önce sağdakini sonra soldakini ya da tersini. Slayt "What is the problem with this algorithm?" diye sorar; cevap deadlock'tur (Örnek Sorular bölümüne bakın). Hoca bu kodun doğru bir çözüm olmadığını, yalnız anlatılan sorunu göstermek için konduğunu belirtti.

### 4.3 Asimetrik çözüm

Önerilen çözümlerden biri, filozofları 0'dan 4'e numaralandırıp örneğin çift numaralıların sağdakini, tek numaralıların soldakini alması. Slayttaki deadlock önleme maddelerinden üçüncüsü bu "use an asymmetric solution" yaklaşımıdır.

Hoca burada bir dengesizliğe dikkat çekti. 0'dan 4'e kadar üç çift numara (0, 2, 4) ve iki tek numara (1, 3) vardır. Düzen hep aynı kalırsa bir grupta üç, ötekinde iki filozof olur; uzun vadede kaynaklar eşit paylaşılmaz. Starvation yoktur ama gizli bir gecikme ve gereksiz bekleme vardır. Hocanın önerdiği çözüm, bir turda çiftlerin sağı, teklerin solu aldığı düzenin bir sonraki turda tersine çevrilmesidir. Böylece iki tam turun sonunda herkese eşit miktarda pirinç, yani eşit kaynak gitmiş olur. Bu düzenle 5 çubuk varken aynı anda iki filozofun yemesi sağlanır.

> **Ders sonrası not:** Hoca "bir turda 3 tanesi yemek yiyebiliyor" dedi. 5 çubukla aynı anda en fazla $\lfloor 5/2 \rfloor = 2$ filozof yiyebilir; ayrıca 0 ve 4 numaralı filozoflar komşudur ve bir çubuğu paylaşır. Hoca da biraz sonra aynı anda iki filozofun yiyebildiğini söyledi. Ders kitabındaki asimetrik çözüm büyük olasılıkla tek numaralı filozofun önce sol sonra sağ çubuğu, çift numaralının önce sağ sonra sol çubuğu almasıdır; yani fark yalnız hangi çubuğun önce alındığındadır.

## 5. Semaforların yanlış kullanımı

Semaforlar çok kullanışlıdır, ama kullanım kurallarına dikkat edilmezse kendileri sorun çıkarır. Hoca, daha önce de vurgulandığı gibi işletim sistemlerinin deadlock için çok özel bir çözüm üretmediğini hatırlattı: deadlock çözen algoritmaların karmaşıklığı yüksektir ve onlara harcanan işlem gücü boşa gider. İki temel yaklaşım vardır: deadlock'u önlemek (prevention) ya da oluştuktan sonra çözmeye çalışmak. Üçüncü bir yol da "bırak olsun, kullanıcı uğraşsın" yaklaşımıdır.

Yanlış kullanım örnekleri:

- `signal(mutex)` ... `wait(mutex)` sırasıyla kullanılırsa kritik bölge herkesin girebildiği bir alana dönüşür, kritik bölge olmaktan çıkar.
- `wait(mutex)` ... `wait(mutex)` kullanılırsa proses kritik bölgeye girer ama çıkamaz; çıkamadığı gibi başka kimse de giremez.
- `wait` ya da `signal`'lardan birini ya da ikisini unutmak, hemen akla gelmese de sorunlara yol açar: önce race condition başlar, ardından deadlock ve starvation'a kadar gider.

Buradaki vurgu, programcının semaforları çok dikkatli kullanması gerektiğidir. Bu işin mühendisi olarak eğitim alan biri bounded-buffer, readers-writers ve filozoflar problemlerini gördükten sonra `wait` ve `signal`'ı her koşulda doğru kullanmalıdır. Ama bunu her program yazarından beklemek mümkün değildir. Bu yüzden semaforlardan daha üst seviye, daha soyut ve bu tür hataları önleyen yapılar kurulup kurulamayacağı soruldu. Programatik bir yaklaşım olduğu için kurulabilirler; bu yapılara monitör denir.

## 6. Monitörler

### 6.1 Tanım

Monitör burada izleyici, denetleyici anlamındadır; bilgisayar ekranıyla karıştırılmamalıdır. Slayttaki maddeler şöyledir (ekrandan, 00:40:00):

- Proses senkronizasyonu için kullanımı kolay (convenient) ve etkili (effective) bir mekanizma sağlayan üst seviye bir soyutlama.
- Soyut veri tipi (abstract data type): iç değişkenlere yalnız prosedür içindeki kod erişebilir.
- Monitörde aynı anda yalnız bir proses aktif olabilir.
- Ama bazı senkronizasyon şemalarını modelleyecek kadar güçlü değildir.

```text
monitor monitor-name
{
  // shared variable declarations
  procedure P1 (…) { …. }

  procedure Pn (…) {……}

    Initialization code (…) { … }
  }
}
```

(ekrandan, 00:40:00)

### 6.2 Sınıf benzetmesi ve kütüphane olarak monitör

Hoca monitörün yapısının aslında bir sınıfa benzediğini, monitörle senkronizasyon sağlanırken o sınıftan bir örnek (instance, nesne) oluşturulduğunu anlattı. Monitör birilerinin yazıp üst seviye bir dilin paketine koyduğu bir kütüphanedir. Belirli bir dile bağlı değildir; kurallar uygulandıktan ve semafor yapısı olduktan sonra her dil için yazılabilir. Asıl güzelliği hazır kullanılabilecek bir kütüphane olmasıdır: örneğin readers-writers ya da bounded-buffer için monitör yapısı hazırda durur, ondan bir örnek oluşturulur ve o monitörün sağladığı senkronizasyona göre haberleşecek proseslere bu örnek verilir.

> **Ders sonrası not:** Hoca C, C++, Java ve Python'da monitör bulunduğunu söyledi. C dilinde yerleşik bir monitör yapısı yoktur; büyük olasılıkla Pthreads mutex ve condition variable ile monitör benzeri yapıların kurulabilmesi kastedildi.

Bu kadar kullanışlı görünmesine karşın monitörün sıkıntılı bir yanı vardır: her senkronizasyon problemi için yazılan monitör kodu yeterince etkili olmayabilir.

Yapının parçaları şöyledir:

- **Initialization code:** nesne yönelimli bakışla monitörün kurucusudur (constructor). Monitörden bir örnek oluşturulunca önce burası çalışır. Önceki yapılar üzerinden söylenirse `empty`'nin n'e, `full`'un 0'a, `mutex`'in 1'e ayarlanması gibi semafor ve değişken ilk değer atamaları burada net ve olması gerektiği gibi yapılır.
- **Shared variables:** paylaşılan değişkenler. Prosesler zaten paylaşılan bir şey olduğu için bir araya gelir; monitör paylaşılan değişkenleri korumak için kurulan üst seviye bir yapı olduğuna göre onların burada olması çok doğaldır.
- **Prosedürler:** sınıflardaki metotlara benzer, P1 ... Pn diye düşünülebilir.

### 6.3 Monitörün şematik görünümü

Bir sonraki slaytta aynı yapı şematik olarak gösterilir. Monitörde herhangi bir anda yalnız bir proses aktif olabildiği için monitörün girişinde bir kuyruk vardır; bu kuyruk sıralı bir kuyruk olarak modellenebilir ve prosesler arka arkaya bekler. İçeride operations (az önceki metotlar), shared data ve en altta initialization code bulunur. <!-- BELİRSİZ: şematik görünüm slaytının karesi yok; anlatım altyazıdan. -->

## 7. Condition variable'lar

### 7.1 İki işlem

Monitörü gerçekleştirmek için yine `wait` ve `signal` mekanizmaları kullanılır, ama semafordakinden biraz farklı bir mantıkla. İlk görülenler semaforlar ve onların `wait`/`signal`'ıydı; şimdi condition variable'lar (koşul değişkenleri, şartlı değişkenler) ve onlar üzerinde çalışan `wait`/`signal` var. Hoca, iki taraftaki işlemlerin adlarının aynı olmasının kafa karıştırdığının farkında olduğunu, temelde aynı şeyi anlattıklarını ama bir mantık farkı olduğunu söyledi.

Slayttaki tanım (ekrandan, 00:45:00):

- `condition x, y;`
- Bir koşul değişkeni üzerinde iki işleme izin verilir:
  - `x.wait()`: bu işlemi çağıran proses `x.signal()` gelene kadar askıya alınır.
  - `x.signal()`: `x.wait()` çağırmış proseslerden birini (varsa) sürdürür.
    - Değişken üzerinde hiç `x.wait()` yoksa değişkene hiçbir etkisi olmaz.

Semaforda `wait`'in yanında semaforun değerine bakılırdı: değer azaltılabiliyorsa sorun yoktu, negatife düşüyorsa proses bloke olurdu. Koşul değişkeninde ise `x.wait()` çağıran prosesin (ya da threadin) devam etmesi için aynı koşul değişkeni üzerinden bir `signal` yapılması gerekir; yapılana kadar bekler. Hoca bunu bir açılış ve kapanış parantezine benzetti.

`x.signal()` ise şöyle çalışır: `x` üzerinde `wait` yapıp bloke olmuş bir proses varsa onu serbest bırakır, yani waiting durumundan ready durumuna aktarır. `x` üzerinde bekleyen yoksa signal hiç yapılmamış sayılır, hiçbir etkisi olmaz.

> **Ders sonrası not:** Hoca "x üzerinde daha önceden x.signal çalıştırılmadıysa x.wait bekleyecek" dedi; bu, önceden yapılmış bir signal'ın saklandığı izlenimini verir. Slayttaki tanıma göre `x.wait()` her zaman bir sonraki `x.signal()`'a kadar askıya alır; bekleyeni olmayan bir `signal` etkisizdir ve saklanmaz (ekrandan, 00:45:00). Semafordan farkı tam olarak budur.

Monitöre girişi, yani monitörde aynı anda yalnız bir proses bulunmasını düzenlemek için koşul değişkenleriyle korunan kuyruklardan yararlanılır.

### 7.2 Signal sonrası ne olur?

Slayttaki senaryo (ekrandan, 01:05:00):

- P prosesi `x.signal()` çağırır, Q prosesi ise `x.wait()` içinde askıdadır; sonra ne olmalıdır?
  - Q ve P paralel çalışamaz. Q sürdürülürse P beklemelidir.
- Seçenekler:
  - **Signal and wait:** P, Q monitörden çıkana ya da başka bir koşulu beklemeye geçene kadar bekler.
  - **Signal and continue:** Q, P monitörden çıkana ya da başka bir koşulu beklemeye geçene kadar bekler.
  - İkisinin de artıları ve eksileri vardır; dili gerçekleyen karar verebilir.
  - Concurrent Pascal'da gerçeklenen monitörler uzlaşmadır: `signal` yapan P monitörü hemen terk eder, Q sürdürülür.
  - Mesa, C# ve Java dahil başka dillerde de gerçeklenmiştir.

Hoca mantığı şöyle açıkladı: söz konusu olan tek işlemcili çözümlerdir, çünkü konu orada başlamış, sonra çok işlemcili çözümlere gidilmiştir. Q ve P aynı anda çalışamayacağına ve monitörde ikisi birden aktif olamayacağına göre, P'nin signal'ı nedeniyle Q devam ediyorsa P durdurulmalıdır. Bir anahtarlama (toggle) olur: biri aktifken kesintiye uğrar, durdurulmuş olan aktif olur.

> **Hocanın vurgusu:** Hiçbir koşulda iki proses monitörde aynı anda aktif olmaz. Ya P, Q'ya öncelik verip onun monitörden çıkmasını ya da başka bir `wait` ile bloke olmasını bekler; ya da P'ye öncelik verilir ve Q, P monitörden çıkana ya da başka bir koşulda bloke olana kadar bekletilir.

Monitörün ilk gerçeklemesi, Pascal'ın paralel programlamaya uygun sürümü olan Concurrent Pascal'dadır ve orada P signal yaptığı anda monitörü kendiliğinden terk eder, Q bekleme durumundan çıkarılıp ready üzerinden running'e geçirilir. Hoca C#, Java ve eski dönemden gelen Mesa dilinde de monitör bulunduğunu, istenirse monitörün kendimiz tarafından da yazılabileceğini söyledi.

## 8. Monitörle filozof çözümü ve monitörün semaforla gerçeklenmesi

### 8.1 Monitörle filozof çözümü

Hoca bu slaytların ayrıntısını öğrencilerin incelemesine bıraktı, temelini anlattı. <!-- BELİRSİZ: monitörle filozof çözümü slaytlarının karesi yok; aşağıdaki ayrıntılar altyazıdan. -->

- Bir enumeration ile durumlar tanımlanır: `THINKING`, `HUNGRY`, `EATING` (düşünüyor, aç, yiyor).
- 5 filozof için `self` adlı 5 koşul değişkeni vardır.
- İki ana metot vardır: `pickup` (çubukları alma) ve `putdown` (çubukları bırakma).
- Bir de `test` metodu vardır. Hocaya göre bu metot, "sağdakini alırsam soldakini alabilecek miyim?" sorusunu denetleyerek deadlock oluşmasını engeller.
- Başlangıç kodunda bütün filozofların durumu `THINKING` olarak atanır.

> **Ders sonrası not:** Hoca "enumeration'a göre 5 tane state var" dedi; durumlar üçtür (`THINKING`, `HUNGRY`, `EATING`), 5 olan filozof sayısı ve `self` koşul değişkeni sayısıdır.

Böyle modellenince her filozof `pickup` ve `putdown` metotlarını çok basit biçimde çağırabilir. Bu çözümde deadlock yoktur, fakat starvation olabilir. Sıra filozoflara hep aynı düzende gelirse bir kısmı hep öncelikli olur. 5 çubuk olduğu için iki filozof yer, diğer üçü bekler; çubuklar bırakılır, bir sonraki turda yine aynı iki filozof dört çubuğu alır. Böyle giderse hep aynı iki filozof yemek yer, diğer üçü hiç yiyemez. Bu yüzden sıranın rastgele biçimde devredilebilmesi, döndürülebilmesi gerekir.

### 8.2 Monitörün semaforla gerçeklenmesi

Monitör istenirse semafor kullanılarak da gerçeklenebilir. Slayt şöyledir (ekrandan, 01:10:00):

- Değişkenler:

  ```c
  semaphore mutex;  // (initially  = 1)
  semaphore next;   // (initially  = 0)
  int next_count = 0;
  ```

- Her `F` prosedürü şununla değiştirilir:

  ```c
  wait(mutex);
     ...
     body of F;
     ...
  if (next_count > 0)
     signal(next)
  else
     signal(mutex);
  ```

- Monitör içinde karşılıklı dışlama sağlanır.

Hoca semaforları ve koşul değişkenlerini anlattıklarını, bu slaytların ve koşul değişkeninin gerçeklenmesinin ayrıntısının incelenebileceğini söyleyip geçti.

> **Ek bilgi (derste anlatılmadı):** Bu şemada `next` semaforu, signal yapıp kendini askıya alan proseslerin beklediği yerdir, `next_count` ise orada bekleyen proses sayısıdır. Prosedürden çıkan proses önce bu bekleyenlerden birine (`signal(next)`), yoksa monitöre girmek isteyenlere (`signal(mutex)`) yol verir; bu, büyük olasılıkla signal and wait davranışının semaforla kurulmuş halidir.

## 9. Koşullu bekleme ve kaynak ayırıcı monitör

### 9.1 Starvation'ın nedeni ve öncelik

Monitörle bazı problemler daha soyut biçimde çözülebilir hale gelir, ama bu kez başka sorunlar gündeme gelir. Filozof örneğindeki starvation'ın nedeni şudur: bir `x` koşul değişkeni üzerinde `wait` ile bekleyen P1, P2, P3, P4 prosesleri olsun. Serbest kalmaları için bir prosesin `x` üzerinden `signal` çağırması gerekir. Bekleyenler her seferinde first come first served (FCFS) sırasıyla, yani bekleme sırasıyla waiting'den ready'ye, ready'den running'e gönderilirse sıraya girme sırası ile sıradan çıkma sırası hep aynı olur ve anlatılan starvation'a adeta zemin hazırlanır.

Çözüm bir tür rastgeleleştirmedir. `wait`'e bir parametre verilir; bu parametre önceliktir ve öncelik sayısı en küçük olan proses ready üzerinden running'e önce gider, zamanlama buna göre ayarlanır. Önceliklerle oynanarak kendiliğinden bir rastgeleleştirme oluşur. Hepsi eşit öncelikli olursa sıra hep aynı kalacağı için starvation ihtimali çok yüksektir.

> **Ek bilgi (derste anlatılmadı):** Ders kitabında bu yapı büyük olasılıkla `x.wait(c)` biçiminde yazılır; `c` bir tam sayıdır ve "priority number" olarak adlandırılır. `x.signal()` yapıldığında en küçük öncelik sayısına sahip bekleyen proses sürdürülür.

### 9.2 Kaynak ayırıcı monitör

Slaytlarda bir resource allocator (kaynak ayırıcı) monitörü tanımlanmıştır. Kullanımında karşılıklar şöyledir: kaynak alma (`acquire`) işlemindeki bekleme `wait`'e, bırakma (`release`) `signal`'a denk gelir. `acquire`'a verilen öncelik, prosesin kaynağı ne kadar süre kullanacağı bilgisiyle ilişkilendirilmiştir. Öncelik sayısı en küçük olan önce sıra aldığına göre, kaynağı en kısa süre kullanacak proses diğerlerinden önce kaynağa erişir. <!-- BELİRSİZ: kaynak ayırıcı monitör slaytlarının karesi yok; işlem adları altyazıdan ve slayt başlığından çıkarıldı. -->

Hocanın benzetmesi: "Bir arkadaşa bakıp çıkacağım" diyen kişi önce girer, çünkü uzun uzun sohbet etmeyecek, bakıp çıkacaktır. Gerçekleme ayrıntıları C sözdizimiyle yazılmış, rahatça anlaşılabilecek bir yapıdır ve slaytlardan incelenebilir.

## 10. İşletim sistemlerinde senkronizasyon örnekleri

Slaytta örnekler Solaris, Windows, Linux ve Pthreads olarak sıralanır (ekrandan, 01:15:00). Solaris burada klasik Unix temsilcisi olarak yer alır; Pthreads ile POSIX kütüphanesinden örneklere bakılır.

### 10.1 Solaris

- **Adaptive mutex:** hoca bunun önemli olduğunu vurguladı. Spinlock olarak, yani busy waiting ile başlar. Birden çok işlemci varsa ve kilidi tutan diğer işlemcide çalışıyorsa bekleyen taraf kısa süre meşgul bekler; böylece bekleme kuyruğuna gidip oradan ready'ye, ready'den running'e dönme yükü (overhead) olmadan işi halleder. Ama kilidi tutan thread bloke ya da uyku durumundaysa (aktif değilse) spinlock'tan vazgeçilir, çünkü onun ne kadar süre sonra bırakacağının garantisi yoktur. Hoca burada proses değil doğrudan thread'den söz edildiğine, bu mekanizmaların hem proses hem thread için kullanılabildiğine dikkat çekti.
- **Condition variable:** az önce anlatılan koşul değişkenleri tanımlanabilir; `wait` ve `signal` vardır.
- **Reader-writer lock:** kritik bölüm normalden uzun sürecekse, daha fazla deyim (statement) içeriyorsa kullanılır; okuyucu ya da yazar önceliklendirmesi burada devreye girer.
- **Turnstile (turnike):** en basit haliyle bekleyenleri giriş sırasıyla sıraya sokar.
- **Priority inheritance (öncelik kalıtımı):** önceliği düşük bir thread kilidi aldıysa ve hiç çalışamıyorsa diğerleri de giremez. Öncelik kalıtımıyla turnstile'da girmek için bekleyen threadler, en yüksek öncelikli threadin önceliğine getirilir.

Yani Solaris çekirdeği ve buna bağlı çalışma ortamı adaptive mutex, condition variable, reader-writer lock ve turnstile imkânları sunar.

> **Ek bilgi (derste anlatılmadı):** Ders kitabındaki öncelik kalıtımı büyük olasılıkla şöyle tanımlanır: düşük öncelikli bir thread, daha yüksek öncelikli bir threadin beklediği kilidi tutuyorsa, kilidi bırakana kadar geçici olarak o yüksek önceliği devralır. Böylece kilit çabuk bırakılır ve yüksek öncelikli thread gereksiz yere beklemez.

### 10.2 Windows

- Tek işlemcili sistemlerde Windows çekirdek düzeyinde kesmeleri (interrupt) maskeleyerek, yani belirli kesmeleri kapatıp açarak senkronizasyon sağlar. Hoca, günümüzde en basit makinede bile iki çekirdek bulunduğu için bu maddenin önemini yitirdiğini söyledi.
- Çok işlemcili yapıda spinlock kullanılır. Spinlock tutan thread hiçbir zaman kesintiye uğratılmaz (never preempted); bu tasarımı kolaylaştırır.
- Olay (event) mantığı vardır; özel olaylar arasında zamanlayıcılar (timer) bulunur. Belirli bir süre sonra uyandırılıp devam edilebilir.

### 10.3 Linux

Slayt şöyledir (ekrandan, 01:20:00):

- Linux:
  - 2.6 çekirdek sürümünden önce kısa kritik bölümleri gerçeklemek için kesmeleri kapatır.
  - 2.6 ve sonrası tamamen kesintili (fully preemptive).
- Linux şunları sunar:
  - Semaforlar
  - Atomic integer'lar
  - Spinlock'lar
  - İkisinin reader-writer sürümleri
- Tek işlemcili sistemde spinlock'ların yerini çekirdek kesintisinin (kernel preemption) açılıp kapatılması alır.

Hoca 2.6 öncesindeki yaklaşımın Windows'takine benzediğini, 2.6 ve sonrasında kritik bölümdeki bir prosesin CPU'dan alınabildiğini, kritik bölümün bütünlüğünün bozulmadığını ve proses running'e döndüğünde kaldığı yerden devam ettiğini anlattı. Atomic integer'ları, erişildiğinde kendiliğinden bir artan ya da azalan, korumalı değişkenler olarak tanımladı. Reader-writer sürümlerinde okuyuculara ve yazarlara öncelik veren iki yaklaşımın da bulunduğunu hatırlattı.

> **Ders sonrası not:** Hoca son maddeyi tek işlemcide kesmelerin açılıp kapatılması olarak okudu; slaytta söylenen, spinlock yerine çekirdek kesintisinin (kernel preemption) açılıp kapatılmasıdır (ekrandan, 01:20:00).

### 10.4 Pthreads

Pthreads kütüphanesi mutex lock ve condition variable sağlar. İşletim sisteminden bağımsız bir arayüz olarak sunulur, ama altta işletim sisteminin bunları gerçekleştirecek karşılıkları olmalıdır. Taşınabilir olmayan (non-portable) eklentiler olarak spinlock ve read-write lock'lar vardır. Spinlock'ların çeşitleri (kesmelerin açılıp kapatılmasıyla çalışan ya da adaptive olan) işletim sistemine göre değiştiği için bu kısım ilgili işletim sistemine bağlıdır. <!-- BELİRSİZ: altyazıda "50 çeşidi vardı" geçiyor; büyük olasılıkla "iki çeşidi" kastedildi. -->

Slaytların kalanında özel programlama yöntemleri ve donanım yapılarıyla senkronizasyon örnekleri (transactional memory, OpenMP, fonksiyonel programlama dilleri) vardır; bu kısım derste işlenmedi.

## Örnek Sorular

**Soru 1** (ekrandan, 00:35:00): Filozof i'nin yapısı aşağıdaki gibidir. Bu algoritmanın sorunu nedir?

```c
do {
    wait (chopstick[i] );
    wait (chopStick[ (i + 1) % 5] );
    //  eat
    signal (chopstick[i] );
    signal (chopstick[ (i + 1) % 5] );
    //  think
} while (TRUE);
```

**Çözüm (derste verildi):** Deadlock. Beş filozof da aynı anda ilk satırı çalıştırıp `chopstick[i]`'yi alırsa, ikinci satırda alınabilecek çubuk kalmaz; her biri komşusunun tuttuğu çubuğu bekler. Mutual exclusion, hold and wait, no preemption ve circular wait birlikte oluşur.

**Soru 2** (derste sözlü, 00:16:49): n elemanlı bir sınırlı tamponda herhangi bir anda `full` ile `empty` semaforlarının toplamı neye eşittir?

**Çözüm (derste verildi):** n'e. Ne kadar doldurulduysa o kadar boşaltılır; `full` dolu slotları, `empty` boş slotları sayar.

**Soru 3** (derste sözlü, 00:32:47): Filozoflar 0'dan 4'e numaralandırılıp çift numaralılar sağdaki, tek numaralılar soldaki çubuğu alırsa kaç çift ve kaç tek numaralı filozof vardır; bu neden sorun olur?

**Çözüm (derste verildi):** Çift numaralılar 0, 2, 4 (üç tane), tek numaralılar 1, 3 (iki tane). Düzen sabit kalırsa gruplar dengesizdir; uzun vadede kaynak eşit paylaşılmaz ve gereksiz bekleme oluşur. Hocanın önerisi, düzeni her turda tersine çevirmektir.

**Soru 4** (derste sözlü, 01:08:51): Monitörle yazılan filozof çözümünde deadlock yoksa hangi sorun kalır, neden?

**Çözüm (derste verildi):** Starvation. Bekleyenler hep aynı sırayla uyandırılırsa her turda aynı iki filozof dört çubuğu alır, diğer üçü hiç yiyemez. Sıranın rastgeleleştirilmesi ya da önceliklendirilmesi gerekir.

## Dersin Toparlaması

Bu derste bir senkronizasyon mekanizmasının sınanmasında kullanılan üç klasik problem işlendi. Bounded-buffer'da `mutex`, `full` ve `empty` semaforlarıyla üretici ve tüketicinin hem karşılıklı dışlaması hem de sıralaması sağlandı. Readers-writers'ta `rw_mutex`, `mutex` ve `read_count` ile okumaların paralel, yazmaların tekil yürümesi kuruldu ve iki varyasyonun her birinin farklı bir tarafı aç bırakabileceği görüldü. Filozoflar probleminde basit çözümün deadlock'a gittiği, asimetrik çözümün bunu önlediği ama sıranın dengeli dağıtılması gerektiği anlatıldı.

Semaforların yanlış kullanımının yarattığı riskler monitör kavramına geçişi gerekçelendirdi. Monitörün yapısı, koşul değişkenlerinin semafordan farkı, signal and wait ile signal and continue seçenekleri, monitörle filozof çözümü, monitörün semaforla gerçeklenmesi ve öncelikli bekleme işlendi. Son olarak Solaris, Windows, Linux ve Pthreads'in sunduğu senkronizasyon araçlarına bakıldı. Hoca deadlock konusunun bir sonraki derste ele alınacağını belirtti.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
