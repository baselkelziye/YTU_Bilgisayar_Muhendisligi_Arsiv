# Ders 10 Lab Genişletilmiş Notu: Süreç Senkronizasyonu: Kritik Bölge, Peterson Çözümü, Donanım Desteği ve Semaforlar

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Bölümün kapsamı ve süreç senkronizasyonunun önemi
- 2. Yarış durumu (race condition)
- 3. Kritik bölge problemi
- 4. Bir çözümün sağlaması gereken üç şart
- 5. İşletim sistemindeki kritik bölgeler ve çekirdek türü
- 6. Peterson çözümü
- 7. Donanım desteği: atomik komutlar
- 8. Meşgul bekleme, mutex kilidi ve spin lock
- 9. Semaforlar
- 10. Semaforların yanlış kullanımı: kilitlenme, açlık ve öncelik terslemesi
- Örnek Sorular

## 1. Bölümün kapsamı ve süreç senkronizasyonunun önemi

Ders, ders kitabının "Chapter 5: Process Synchronization" bölümüyle (Silberschatz, Galvin ve Gagne, Operating System Concepts, 9. baskı) başlar (ekrandan, 00:25:00). Süreç senkronizasyonu derken thread senkronizasyonu da işin içindedir. Önceki haftalardan bilindiği gibi modern işletim sistemleri bire bir eşlenen (1:1) thread'ler üzerine kuruludur; bu yüzden ikisi birlikte düşünülür. Önce temel kavramlar görülür, sonra thread'lere özgü durumlara bakılır.

Bölümün sırası şöyledir:

- Problemin ne olduğu, neden önemli olduğu ve nasıl ortaya çıktığı.
- Kritik bölge (critical section) tanımı.
- Probleme yalnız yazılımla çözüm getiren Peterson çözümü. Basittir ama ölçeklenmez; bu yüzden çözümün işlemci mimarisinde, donanımda olması gerekir.
- Donanım üzerine kurulan yapılar: karşılıklı dışlama kilitleri (mutex lock) ve semaforlar.
- Klasik senkronizasyon problemleri. Bunlar gerçek hayat problemlerinin işletim sistemindeki karşılıklarıdır ve önerilen bir senkronizasyon mekanizmasının doğruluğunu ve etkinliğini ölçmek için kullanılır.
- Daha üst seviye, uygulama geliştiriciye yakın soyut bir model: monitör yapısı. Ardından işletim sistemi örnekleri.

Yaklaşım alttan üste doğrudur: önce yalnız yazılım, sonra donanım destekli çözüm, sonra uygulama geliştiriciye yakın soyut yapılar.

### 1.1 Eş zamanlı çalışma ve tutarsızlık

Modern işletim sistemlerinin temel hedeflerinden biri, mümkün olduğu kadar çok süreci aynı zamanda (concurrent) çalıştırmaktır. Tek işlemcide eş zamanlılık, işlemci zamanının süreçler arasında bizim fark edemeyeceğimiz kadar hızlı paylaştırılmasıdır; bu çoklu programlamaya (multiprogramming) karşılık gelir. Paylaştırma için süreçlerin çalışması bir şekilde kesilmelidir, başka yolu yoktur.

Birden fazla işlemci varsa eş zamanlılık fiziksel olarak aynı anda çalışma anlamına gelir. Ama problem aynıdır: iki, üç ya da dört çekirdek olsa bile her birinde çoklu programlama yapılır. Bir sürecin herhangi bir anda kesilip belirsiz bir başka anda devam etmesinden daha doğal bir şey yoktur.

Sıkıntı şuradadır: ortak bir alana ya da kaynağa (global değişken, veri yapısı ya da dosya) birden fazla süreç eş zamanlı erişiyorsa ve bu erişim denetlenmiyorsa (senkronize edilmiyorsa) tutarsızlıklar oluşur. Aynı süreçler $n$ kez çalıştırıldığında her seferinde farklı sonuç çıkabilir. Oysa sonuç, süreçlerin yaptığı işleme göre net, kesin ve değişmez olmalıdır. Hoca bunu iki artı ikinin bir seferde 4, bir seferde 3, bir seferde 5 çıkmasına benzetir; böyle bir şey tanımlı değildir.

## 2. Yarış durumu (race condition)

Üretici-tüketici (producer-consumer) kodu daha önce konuşulduğu için ayrıntısına girilmez. Göstermek istenen yalnız şudur: iki taraf aynı `counter` değişkenine erişir; üretici artırır, tüketici azaltır.

### 2.1 Oku-değiştir-yaz döngüsü

Bellekteki bir değişken çoğu mimaride bellekte doğrudan artırılamaz ya da azaltılamaz (istisna mimariler vardır, ama kenara konur). Değer işlemcide bir yazmaca alınır, yazmaç artırılır ya da azaltılır, sonra değer belleğe yazılır. Buna oku-değiştir-yaz (read-modify-write, RMW) döngüsü denir.

Slayttaki karşılıklar (ekrandan, 00:35:00):

```text
counter++                         counter--
register1 = counter               register2 = counter
register1 = register1 + 1         register2 = register2 - 1
counter = register1               counter = register2
```

### 2.2 Adım adım örnek

Başlangıçta `count = 5` olsun. Slayttaki iç içe geçme sırası (ekrandan, 00:35:00):

| Adım | Çalışan | İşlem | Sonuç |
|---|---|---|---|
| S0 | üretici | `register1 = counter` | `register1 = 5` |
| S1 | üretici | `register1 = register1 + 1` | `register1 = 6` |
| S2 | tüketici | `register2 = counter` | `register2 = 5` |
| S3 | tüketici | `register2 = register2 - 1` | `register2 = 4` |
| S4 | üretici | `counter = register1` | `counter = 6` |
| S5 | tüketici | `counter = register2` | `counter = 4` |

Hoca anlatırken şöyle kurar: birinci süreç değeri `register1`'e alır ve kesilir; ikinci süreç değeri `register2`'ye alır. İki süreç de değeri 5 bilir. Biri 6, diğeri 4 hesaplar. Hangisi doğrudur? İkisi de kendi açısından doğru, ama ikisi de yanlıştır.

Hiç kesinti olmasaydı ve önce artıran süreç çalışsaydı: 5 alınır, 6 olur, `counter`'a 6 yazılır; sonra azaltan süreç 6'yı alır, 5 yapar ve yazar. Sonuç 5'tir. Önce azaltan çalışsaydı da sonuç 5 olurdu. Kesintiler olup iki süreç iç içe çalıştığında sonuç farklı çıkar.

Bütün olası iç içe geçme sıraları denendiğinde son değer 4, 5 ya da 6 çıkar (ajan tarafından python ile kontrol edildi).

> **Ders sonrası not:** Hoca "altı mı doğru, beş mi doğru" dedi; kastettiği büyük olasılıkla iki yazmaçtaki 6 ve 4 değerleridir.

### 2.3 Neden "yarış"?

Race "yarış" demektir. Hilesiz bir yarışta, yarışmacıların eşit şartlarda ve eşit yetenekte olduğu düşünülürse kimin kazanacağı bilinmez. Süreçler için de durum budur: işlemci bir sürecin komutlarını "onu sevmiyorum" diye yavaş, diğerininkini "tanıdığımdır" diye hızlı işletmez. Komutların döngü sayıları ve işlemcinin frekansı bellidir. Süreçlerin birbirine göre hızları hakkında "bu hızlı, bu yavaş" diyemeyiz; şartlar eşittir. Bu yüzden sonuç her seferinde hangi sürecin önde gittiğine, hangisinin kesildiğine, araya hangisinin girdiğine göre değişir. Buna yarış durumu denir ve istenmez.

Senkronizasyon, yarış durumunu engellemek ve çalışmayı belli bir sıraya sokmak için vardır. Böylece süreçler kaç kez çalıştırılırsa çalıştırılsın her seferinde tutarlı sonuç üretir.

## 3. Kritik bölge problemi

`counter`'ın artırılması ya da azaltılması ortak bir değişken üzerinde yapıldığı için kritiktir. Bununla ilgili komutlar çalışırken sürecin bölünmemesi gerekir.

### 3.1 Tanım

$n$ süreç vardır ($n \ge 2$; tek süreçte olayın anlamı yoktur). Bu süreçler ortak bir alana (`counter` gibi global bir değişken ya da bir dosya, yani paylaşılan bir kaynağa) erişir ve **onu değiştirir**. Bu çok önemlidir: yalnız okuma sorun değildir. Bir değeri güncelleyen hiçbir süreç yoksa kaç kez okunursa okunsun sonuç aynıdır; buna idempotent (eş güçlü, eş değerli) denir. Burada ise artırma, azaltma, çarpma, bölme, değiştirme gibi değişiklikler vardır.

Ortak kaynak üzerinde değişikliğin yapıldığı bölge kritik bölgedir. Bir süreç bu bölgeye girdiğinde rahatsız edilmemeli, kesilmemelidir.

### 3.2 Kesmeleri kapatmak neden çözüm değil?

Kesilmemeyi fiziksel olarak sağlamanın basit yolu, süreç çalışırken kesmeleri (interrupt) kapatmaktır. O zaman işlemcinin sürecin komutlarını çalıştırmasını hiçbir şey durduramaz. Ama bu kabul edilemez, çünkü işletim sistemi kesme güdümlüdür (interrupt-driven); işletim sistemindeki her şey kesmeyle gerçekleşir.

Öyleyse kesmeler açıkken süreçler kesmeler ya da kendi yaptıkları işler yüzünden kesilebilirken, mantıksal olarak hiç kesilmemiş gibi, bir bütün halinde çalışmalıdır. Kritik bölge problemi bunun için ortaya atılır.

### 3.3 Sürecin genel yapısı

Problemi daha iyi incelemek için süreç sonsuz bir döngü gibi düşünülür: ortak alanda işlem yapılır, dışarı çıkılır, tekrar ortak alanda işlem yapılır. Döngü şart değildir, sürekliliği göstermek için kullanılır. Slayttaki yapı (ekrandan, 00:40:00):

```text
do {
    entry section
        critical section
    exit section
        remainder section
} while (true);
```

Kritik bölgeye girmek için giriş bölümünden (entry section), işi bitirince de çıkış bölümünden (exit section) geçmek gerekir. Bu noktada ikinci öğretim üyesi anlatıma devam eder. Giriş bölümü şu özellikte olmalıdır: süreç kümesindeki herhangi bir süreç kritik bölgeye girdiği anda diğerlerinin girmesine izin verilmez. Böylece süreç kritik kısmı diğerlerinin müdahalesi olmadan bitirir.

Benzetme: evin ayrı bir odası gibi düşünün. Odaya girerken kapıyı kilitlersiniz, anahtar yalnız sizdedir, kimse içeri giremez. İşiniz bitince kapıyı açıp anahtarı kapıya bırakırsınız; bir sonraki süreç aynı şekilde giriş bölümünden geçer, mantıksal olarak bölünmeden, diğerleriyle karışmadan işini yapar ve çıkar. Bütün çözümler kritik bölgeyi koruma altına alma mekanizmalarıdır ve hepsinin bir giriş, bir de çıkış kısmı vardır.

### 3.4 İlk fikir: sırayı karşıya vermek

Peterson'ın fikri önce sezgisel olarak anlatılır. İki süreç vardır: P0 ve P1. P0, P1'in kritik bölgeye girme isteği olup olmadığını kontrol eder. İstek yoksa girer ve orada olduğunu göstermek için ortak bir değişkene kendi kimliğini yazar. P1 de aynısının aynalanmışını yapar. Süreçler çok kibar davranır: P0 önceliği P1'e, P1 de P0'a vermeye çalışır. Ekranda bu adımda yalnız `turn` değişkenini kullanan basit bir algoritma vardır (ekrandan, 00:45:00):

```text
do {
    while (turn == j);
        critical section
    turn = j;
        remainder section
} while (true);
```

Hoca burada ağ derslerinden bir benzetme yapar: ALOHA gibi protokollerde "ne kadar kibarsan o kadar çok bant genişliği alırsın" yaklaşımı vardır. Bu yaklaşımın sıkıntısı ölçeklenememesidir.

> **Ek bilgi (derste anlatılmadı):** Yalnız `turn` kullanan bu algoritma, süreçleri sırayla girmeye zorlar (katı sıralama). Sırası gelen süreç girmek istemezse diğeri boş kritik bölgeye giremez; bu, büyük olasılıkla aşağıdaki "ilerleme" şartını ihlal eder. Peterson çözümü buna `flag` dizisini ekler.

## 4. Bir çözümün sağlaması gereken üç şart

Yazılımsal ya da donanımsal olsun, her çözüm şu özellikleri sağlamalıdır.

### 4.1 Karşılıklı dışlama (mutual exclusion)

> **Hocanın vurgusu:** Bu çok çok önemli.

Gözünüzde canlandırmak için: kapı kapalıysa açık değildir, açıksa kapalı değildir. Aynı anda olamayacak iki durum tarif edilir. Kritik bölgede bir süreç varsa başka bir süreç kritik bölgeye giremez. Kritik bölgedeki süreç sayısı her zaman ya 0 ya 1'dir; 2, 3, 4 ya da $n$ olamaz.

### 4.2 İlerleme (progress)

Hiçbir süreç kritik bölgede değilse ve bir süreç girmek istiyorsa, bu isteği geciktirecek hiçbir şey olmamalıdır. Araya "bürokrasi" sokulmaz: "Sen önce dur, bekletelim, kontrol edelim, sonra alalım" gibi bir şey yoktur. Kritik bölge boşken gelen istek en hızlı şekilde karşılanmalıdır.

### 4.3 Sınırlı bekleme (bounded waiting)

Bounded "sınırları belli" demektir. Birden fazla süreç kritik bölgeye girmek istesin ve algoritmanın bir tersliğinden ya da algoritmayı etkileyen bir unsurdan (örneğin öncelikli zamanlamadaki öncelik) dolayı her turda hep P1 seçilsin. Birine ekstra iltimas yapılır ya da tam tersine biri hiç alınmaz. Bu açlığa (starvation) yol açar.

Süreçler sıfırdan büyük bir hızla çalışır: sürecin durması ya sonlanma (terminated) durumuna gitmesi ya da G/Ç gibi bir sebeple waiting durumunda beklemesidir; bunun dışında işlemcideki süreç komut çalıştırır. Süreçlerin birbirine göre hızları hakkında da bir varsayım yoktur. Bu şartlar altında kritik bölgeye girmek için bekleyen her sürecin bekleme süresinin bir üst sınırı olmalı ve bu sınır kabul edilebilir, açlığa yol açmayacak bir değer olmalıdır.

## 5. İşletim sistemindeki kritik bölgeler ve çekirdek türü

### 5.1 Kritik bölge sayısı sabit değildir

Kafa karıştıran noktalardan biri şudur: bir işletim sisteminde herhangi bir anda $n$ farklı kritik bölge olabilir; sayısı sabit ya da önceden belirlenmiş değildir. Ortak erişilen bir değişken ya da alan ve onunla ilgilenen iki veya daha fazla süreç varsa böyle bir küme oluşur. Kaç küme varsa o anda o kadar kritik bölge vardır. İşletim sisteminde bütün paylaşılan şeylerin içinde döndüğü tek, kocaman bir kritik bölge yoktur.

İkinci öğretim üyesinin örneği: bir web sunucusu (Apache) var, beş kopya süreç çalışıyor ve her sürecin birkaç thread'i var. Bunların hepsinin kendi içinde bir yerde mutlaka bir kritik bölgesi vardır. Aynı sistemde çok thread'li bir FTP sunucusu da çalışıyorsa, onun süreçleri ve thread'leri de kendi aralarında ortak şeylere erişir; onlar için ayrı bir kritik bölge söz konusudur. Sistemdeki herkesin aynı komutu çalıştırmaya ya da aynı değişkene yazmaya çalıştığı bir durum yoktur. Farklı amaçlara hizmet eden, kendi içinde iş birliği yapan süreç ya da thread grupları ve onların eriştiği ortak alanlar vardır.

### 5.2 Kesilebilen ve kesilemeyen çekirdek

Kritik bölge probleminin çözümünde çekirdeğin preemptive mi non-preemptive mi olduğu da çok önemlidir. Slayttaki tanımlar (ekrandan, 00:50:00):

- **Preemptive:** süreç çekirdek kipinde çalışırken kesilebilir.
- **Non-preemptive:** süreç çekirdek kipinden çıkana, bloke olana ya da CPU'yu kendi isteğiyle bırakana kadar çalışır. Çekirdek kipinde esasen yarış durumu yoktur.

Geçen hafta zamanlama açısından preemptive ve non-preemptive ayrımı konuşulmuştu: süreç komut çalıştırırken kesilebiliyorsa preemptive zamanlama denir. Burada ise ayrım çekirdek açısındandır. Çekirdek süreçlere hizmet vermek için vardır ve sistem çağrılarıyla devreye girer. Bir süreç sistem çağrısı yaptığında artık kullanıcı alanında değil, çekirdek alanında kod çalıştırır. Bu kod sürecin kendi kodu değil, ona hizmet eden sistem çağrısının kodudur. Çekirdek kipindeyken bu çalışma kesilebiliyorsa çekirdeğe preemptive kernel denir. Bunu yapmak daha zor ve sıkıntılıdır ama performans açısından faydalı olabilir.

Daha basit olan alternatifte süreç çekirdek kipine girdiyse çekirdekteki iş, sistem çağrısının yaptığı işe göre ya biter, ya G/Ç başlatıldığı için süreç bloke olur, ya da süreç CPU'yu kendisi bırakır. O noktaya kadar çalışma devam ediyorsa çekirdek non-preemptive'dir. Non-preemptive çekirdekte çekirdek içindeyken yarış durumu oluşma ihtimali yoktur, çünkü işler belirli bir tamamlanma noktasında kesilir. Çekirdek preemptive çalışmayı destekliyorsa çekirdek içinde de yarış durumu oluşabilir.

> **Hocanın vurgusu:** Bu ayrımı aklınızda iyi tutun.

## 6. Peterson çözümü

### 6.1 Neden yalnız iki süreç?

Peterson çözümü tamamen algoritmik bir yaklaşımdır ve iki süreç içindir. Ölçeklenemediğini söylememizin sebebi budur. Örneğin beş Apache kopyası ve her birinde onar thread varsa toplam elli süreç ve thread aynı kritik bölgeye girip çıkmaya çalışır; iki süreç için kurulan çözüm burada anlamsız kalır.

### 6.2 Varsayım: atomik load ve store

Mikrodenetleyiciler dahil, bugün kullanılan işlemcilerin neredeyse hepsinde load ve store işlemleri atomiktir. Bellekten yazmaca veri yüklenirken ya da yazmaçtan belleğe yazılırken donanım seviyesinde kesme servis edilmez; işlem yarıda kesilmez. Atomik işlemlere bölünemez (indivisible) de denir.

### 6.3 Paylaşılan değişkenler

İki süreç iki değişken paylaşır:

- `turn`: o anda kritik bölgeye girme sırasının kimde olduğunu gösterir. `turn` 0 ise sıra 0. süreçte, 1 ise 1. süreçtedir. Süreçler sırayı birbirine devreder: biri "ben `turn`'ü sana veriyorum, sen gir" der, diğeri de aynısını yapar.
- `flag`: iki elemanlı bir dizidir; her elemanı `true` ya da `false` değerini alır.

> **Ders sonrası not:** Hoca `flag[0]` `true` ise 0. sürecin kritik bölgede olduğunu söyledi. Slayttaki kodda `flag[i] = true` giriş bölümünün ilk satırıdır; yani `flag[i]` büyük olasılıkla sürecin kritik bölgeye girmeye hazır olduğunu (girmek istediğini) gösterir.

### 6.4 Algoritma

İki sürecin çalıştırdığı kod birebir aynıdır. Slayttaki kod (ekrandan, 01:00:00):

```c
do {
    flag[i] = true;
    turn = j;
    while (flag[j] && turn == j);
        /* critical section */
    flag[i] = false;
        /* remainder section */
} while (true);
```

Üstteki çerçeve giriş bölümü, alttaki çerçeve çıkış bölümüdür. Süreç $i$ önce "kritik bölgede olmak istiyorum" der ve kendi bayrağını `true` yapar. Ama kibar davrandığı için sırayı karşı tarafa, $j$'ye verir (kendisi 0 ise 1'e). Sonra kontrol eder: `flag[j]` `true` ise ve sıra gerçekten $j$'de ise bekler.

İki süreç aynı anda girmeye çalışırsa biri `turn`'ü $j$'ye, diğeri $i$'ye yazar; `turn` en son yazılan değerde kalır, bu yüzden `while` koşulu süreçlerden biri için yanlış olur ve o süreç kritik bölgeye girer. Karşı taraf gerçekten kritik bölgedeyse koşulun iki parçası da doğru olduğu için `while` süreci bekletir. Karşı taraf çıkarken kendi bayrağını `false` yapar; `while` koşulundaki `flag[j]` bozulur ve bekleyen süreç devam eder.

### 6.5 Neden üç ve daha fazla süreçte çalışmaz?

"`flag[j]`'yi `flag[k]`, `flag[l]`, `flag[m]` diye uzatayım, $n$ sürece genişleteyim" denebilir. Sıkıntı orada başlar. İki süreç varken P0 kesildiğinde ya P1 çalışır ya P0 devam eder. Üç süreç varken P0 kesildiğinde P1 mi, P2 mi çalışacaktır? `flag[j] && flag[k] && ... flag[n]` koşulunu kontrol ederken kesintinin hangi noktada olacağı bilinmez. $j$'yi garanti altına aldım, $k$'yi aldım, $l$'yi alırken kesildim ve araya $k$ girdi; daha önce kontrol ettiğim değer arka planda değişmiş olabilir. `while`'da kaldığım yerden devam edersem yanlış karar veririm. `while`'ın başından başlamam gerekir; ama her kesintide en baştan başlıyorsam ve her seferinde kesilme ihtimalim varsa bu hiç bitmeyecek bir şeydir.

İki süreçte ise biri kesildiğinde ya diğeri çalışır ya kendisi. Araya bu kritik bölgeyle ilgisi olmayan başka süreçlerin girip çıkmasının önemi yoktur, çünkü onlar bu kritik bölgeye girmek istemez ve `flag` ya da `turn` değişkenlerine erişmez.

> **Hocanın vurgusu:** Bu çok kritik bir şey; iyice aklınızda canlandırın. Süreçler karşılıklı kibarlık yapar ve iki süreçte çalışır; üç, dört süreçte çalışmaz.

## 7. Donanım desteği: atomik komutlar

### 7.1 Neden donanım?

Yazılımla etkin bir çözüm olamayacağı açık olunca problem donanımla çözülmeye çalışılır. Slayttaki özet (ekrandan, 01:05:00):

- Pek çok sistem kritik bölge kodu için donanım desteği sağlar.
- Aşağıdaki bütün çözümler kilitleme (locking) fikrine dayanır: kritik bölgeler kilitlerle korunur.
- Tek işlemcide kesmeler kapatılabilir; o anda çalışan kod kesilmeden çalışır. Ama bu çok işlemcili sistemlerde genelde çok verimsizdir ve bunu kullanan işletim sistemleri ölçeklenmez.
- Modern makineler özel atomik (kesilemez) donanım komutları sağlar: ya bir bellek sözcüğünü test edip değer atar ya da iki bellek sözcüğünün içeriğini değiştirir.

İkinci öğretim üyesi kesmeleri kapatmanın bir yerde kullanıldığını ekler: mikrodenetleyici üzerinde yalnız kendi kodumuz çalışırken, birden çok fonksiyonun kullandığı bir veri yapısını korumak için kesmeler kapatılır, iş bitince açılır. Hoca da buna katılır: mikrodenetleyiciyi bir ekip tek bir amaçla programlamıştır ve orada çalışan her kod parçası aynı işi destekler. Bu çok kontrollü ve ilkel bir ortamdır. Birbirinden farklı kullanıcıların farklı amaçlarla program çalıştırdığı ya da programın parçalarının farklı programcılardan geldiği durumlarda bu mümkün değildir.

### 7.2 Atomik komutun iki kuralı

Modern işlemcilerin bu özelliği 1970'lere, 80'lere kadar gider; 2000'lerin yeniliği değildir.

1. **Kesilemezlik.** Atomik komut dış ya da iç kesmeyle kesilemez. Hilesi basittir: donanım komutun çalışması başlamadan kesmeleri kapatır, bitince açar. Programcı `CLI`/`STI` gibi komutları açıkça yazmaz; komutun kendisi bunu donanım seviyesinde yapar. Böylece kesmelerin komuttan önce kapandığı ve sonra açıldığı garantilidir.
2. **Oku-değiştir-yaz.** Komut, `counter` örneğindeki gibi oku-değiştir-yaz döngüsünü tek başına desteklemelidir.

### 7.3 test_and_set

`test_and_set` (TAS) bir tamsayı adresi alır. O adresteki değeri yazmaca alırken değerin sıfır mı sıfırdan farklı mı olduğunu test eder ve hemen ardından o adrese 1 yerleştirir. Tek bir komutla okuma (load), test ve yazma (store) yapılmış olur.

Aynı işi 8086 Assembly ile yapmak için dört komut gerekir: hedef adresteki değeri `AX`'e taşı, `AX`'in 0 olup olmadığını karşılaştırıp koşullu atla, `AX`'i artır, `AX`'i hedefe yaz. Dersin başında komut yaşam döngüsü anlatılırken görüldüğü gibi her komut getir-çöz-çalıştır (fetch-decode-execute) adımlarından sonra kesme kontrolü yapılır. Dört komutun başına, ortasına ya da sonuna kesme gelebilir. Test-and-set bu dört komutu paketleyip tek bir komut yapar.

### 7.4 XCHG ve compare_and_swap

8086'dan bilinen benzer bir komut `XCHG`'dir (exchange). Yazmaçtaki değerle bellekteki değeri yer değiştirir. Tek komuttur ama çok güçlüdür, çünkü aynı komut içinde hem bellekten okur hem belleğe yazar. Senaryo: `AX`'e 1 verilir (`MOV AX, 1`), `XCHG AX, target` yapılır, sonra `AX` karşılaştırılıp sıfırsa atlanır. İşlemin sonunda `AX` 0 ise hedef adres 0'mış; ama değiş tokuştan sonra oradaki değer artık 1'dir. "Kapı açıktı, girdim, arkamdan kilitledim."

Sonraki komut compare-and-swap'tir. Pek çok mimaride bu adla geçer.

> **Ders sonrası not:** Hoca compare-and-swap'in Intel'deki karşılığının "exchange" olduğunu söyledi. x86'da karşılaştırmalı değiş tokuşun karşılığı büyük olasılıkla `CMPXCHG` komutudur; `XCHG` karşılaştırma yapmadan değiş tokuş eder.

### 7.5 test_and_set ile çözüm

Slayttaki çözüm (ekrandan, 01:10:00). Paylaşılan Boolean `lock` değişkeni `FALSE` ile başlatılır:

```c
do {
    while (test_and_set(&lock))
        ; /* do nothing */
        /* critical section */
    lock = false;
        /* remainder section */
} while (true);
```

`test_and_set`'ten 0 dönerse `while` sona erer ve süreç kritik bölgeye girer; bu arada `lock` 1 olmuştur. Çıkmak için `lock`'u `false` yapmak yeterlidir. Bunu $n$ işlemci aynı anda çalıştırabilir, çünkü test-and-set kesilemez bir atomik komuttur.

Birden çok işlemci aynı bellek adresine aynı anda erişmek isterse, işlemcinin donanımdaki numarasına göre erişim önceliği vardır: 0 ve 1 numaralı işlemciler aynı adrese erişmek isterse donanım seviyesinde 0 önce erişir. Bunun için yapılacak bir şey yoktur; bir yerde belirlenmesi gerekir.

### 7.6 compare_and_swap ile çözüm

Slayttaki çözüm (ekrandan, 01:15:00). Paylaşılan tamsayı `lock` 0 ile başlatılır:

```c
do {
    while (compare_and_swap(&lock, 0, 1) != 0)
        ; /* do nothing */
    /* critical section */
    lock = 0;
    /* remainder section */
} while (true);
```

`lock` 0 ile karşılaştırılır ve 1 ile yer değiştirilir. Dönen sonuç 0 değilse kilit başkasındadır, süreç devam edemez. Sonuç 0 ise `while` biter ve süreç kritik bölgeye girer. Çıkarken yine `lock = 0` yapılır.

> **Hocanın vurgusu:** Kilit değişkeninin girişe izin vermesi için ilk başta 0 ile başlatılması gerekir. Test-and-set ya da compare-and-swap kullanıp kilidi 1 ile başlatırsanız o kilidin koruduğu kritik bölgeye girme şansınız olmaz.

Slaytlarda bu çözümlerin karşılıklı dışlama ve sınırlı bekleme şartlarını nasıl sağladığı da gösterilir; hoca bunun daha önce anlatılanlarla aynı olduğunu söyleyerek geçer.

## 8. Meşgul bekleme, mutex kilidi ve spin lock

### 8.1 Meşgul bekleme

Donanımda mimari değişiklik yaparak $n$ sürecin paylaştığı bir kritik bölgeye sorunsuz girip çıkmasını sağlayan kabul edilebilir bir çözüm elde edildi. Ama bu çözümün sıkıntılı bir noktası vardır. Kritik bölgeye girmek için `while` döngüsünden geçmek gerekir. Kilit kapalıysa compare-and-swap ya da test-and-set 1 döndürür ve süreç `while`'da döner durur. İşlemci zamanı kullanılır ama boşa kullanılır: bir meşguliyet vardır, ama aynı zamanda bir bekleme vardır. Buna meşgul bekleme (busy waiting) denir.

Beş durumlu süreç diyagramındaki waiting durumunun amacı, bekleme gerektiren durumlarda süreçleri ya da thread'leri o duruma almaktır; bu da bekleme gerektiren bir durumdur. Beklemeyi işlemciyi meşgul ederek yapmak, değerli işlemci kaynağını boşa harcamaktır.

Örnek: 7 süreç var, biri kilidi almış, 6'sı zamanlayıcı tarafından CPU'ya gönderiliyor. Zamanlama round-robin ve zaman dilimi 4 birim olsun. 6 süreç 4'er birim boyunca yalnız kilidin boşalıp boşalmadığına bakar; $6 \times 4 = 24$ birim geçtikten sonra ancak kilidi tutan süreç çalışıp işini yapabilir. Tek işlemcide durum daha da felakettir: işlemci bekleyen süreçteyken kilidi tutan sürecin ilerleme imkanı yoktur.

Kilit yüzünden devam edemeyecek süreçler waiting durumuna aktarılmalıdır. Ama her şeyin bir etkisi vardır: süreci waiting'e almanın, waiting'den ready'ye, ready'den running'e döndürmenin bir gecikmesi vardır; bu geçişler art arda olsa bile araya kod çalışacağı için gecikme oluşur.

### 8.2 Mutex kilidi: acquire ve release

Ara vermeden hemen önce ekranda mutex kilidinin `acquire()` ve `release()` tanımları vardır (ekrandan, 01:20:00):

```c
acquire() {
    while (!available)
        ; /* busy wait */
    available = false;
}

release() {
    available = true;
}

do {
    acquire lock
        critical section
    release lock
        remainder section
} while (true);
```

Bu tanımda da `acquire()` içindeki bekleme meşgul beklemedir.

> **Ek bilgi (derste anlatılmadı):** Ders kitabında `acquire()` ve `release()` çağrılarının atomik olması gerektiği ve bunun büyük olasılıkla test-and-set ya da compare-and-swap gibi donanım komutlarıyla sağlandığı belirtilir. Bu tür meşgul beklemeli mutex kilitlerine spin lock denir.

### 8.3 Spin lock

Tek işlemci yoksa, yani bir çekirdekte bir süreç `while` ile beklerken başka bir çekirdekte kilidi almış süreç kritik bölgede çalışıyorsa ve onun işi süreci waiting, ready, running arasında dolaştırmaktan daha kısa sürecekse, beklemek daha avantajlı olabilir. Bu yüzden modern işletim sistemlerinde bazı yerlerde kontrollü olarak meşgul beklemeye izin verilir. Buna spin lock denir. Spin lock duyduğunuzda bilin ki o kilitte test-and-set, compare-and-swap ya da exchange komutuyla `while` mantığıyla beklenir. Ama bu bekleme çok kısa olmalıdır: mikrosaniye düzeyinde; milisaniye bile çok uzundur. Ayrıca çok çekirdek olmalıdır ki diğer süreçler ilerleyebilsin. Tek işlemcide spin lock ile bekletmek, yukarıda anlatılan sebeple mantıklı değildir.

Windows, Linux ve macOS gibi bugünkü işletim sistemleri dahil, artılar ve eksiler tartılarak spin lock kullanılır. Süreci waiting'e alıp sonra çıkarmaya göre daha kısa sürecek bir iş varsa ve birden fazla işlemci varsa spin lock kullanılır. Örneğin Linux çekirdeğinin pek çok yerinde spin lock görülür, çünkü bugün Linux'un çalıştığı platformların neredeyse hepsi çok işlemcilidir; tek çekirdekli işlemci neredeyse kalmamıştır.

> **Hocanın vurgusu:** Spin lock'un hangi koşulda kullanıldığını unutmayın: çok işlemci ve çok kısa kritik bölge.

**Soru:** Süreçler `while` ile sürekli kontrol etmesin diye bekleme kuyruğuna alınıyor. Kuyruktayken kilidin boşaldığını nasıl anlıyoruz, bunu kim kontrol ediyor?
**Cevap:** Hoca bunun iyi bir soru olduğunu söyler: süreç waiting'e alındığı gibi oradan çıkarılmalıdır da, yoksa anlamı yoktur. Cevap bir sonraki konu olan semaforlarda verilir: `signal` işlemi bekleyen süreçleri ready durumuna taşır (bkz. 9.2).

## 9. Semaforlar

Bu kısım ara verildikten sonra anlatılır.

### 9.1 Tarihçe ve fikir

Semafor "bayrak" demektir. Demiryollarında köprülerde gidiş ve dönüş için iki ayrı hat yapmanın masrafı çok yüksektir; bu yüzden köprülerde, özellikle uzun köprülerde genelde tek hat olur. İki bağımsız hat köprüye kadar gelir, köprüde tek hatta birleşir, köprüden sonra yine ayrılır (ikinci öğretim üyesi bunu tek hatlı bir tramvay hattındaki makasa benzetir). Düzenleme yapılmazsa iki yönden gelen trenler köprüde kafa kafaya çarpışır. Bu yüzden köprüye girmeden önce tren, karşı taraftan tren gelip gelmediğini anlamak için karşıda sallanan bayrağın rengine bakar. Kırmızıysa karşıdan tren gelmektedir; tren makasa girip beklemelidir. Yeşilse köprüden doğrudan geçebilir. Bu sinyalizasyon bayraklarına semafor denir.

Hollandalı bilim insanı Dijkstra bu prensibi alır ve donanım seviyesinde mimariye eklenen atomik komutların üzerine yerleştirir; yani o komutları daha üst seviyeden kullanılabilir hale getirir. Bunun için iki ilkel işlem önerir: kritik bölgeye girmek için giriş protokolü ve çıkmak için çıkış protokolü. Bunlara P ve V der; harfler Felemenkçede "test etmek" ve "artırmak" kelimelerinin baş harfleridir. POSIX standardında P yerine `wait`, V yerine `signal` kullanılır.

Slayttaki tanım (ekrandan, 01:40:00):

- Semafor, süreçlerin etkinliklerini senkronize etmeleri için mutex kilitlerinden daha gelişmiş yollar sağlayan bir senkronizasyon aracıdır.
- Semafor `S` bir tamsayı değişkenidir.
- Yalnız iki bölünemez (atomik) işlemle erişilebilir: `wait()` ve `signal()` (aslen `P()` ve `V()`).

```c
wait(S) {
    while (S <= 0)
        ; // busy wait
    S--;
}

signal(S) {
    S++;
}
```

### 9.2 wait ve signal nasıl çalışır?

Hocanın anlattığı (bloklayan) çalışma şöyledir. P (`wait`), ilgili kilit değişkenini alt tarafta test-and-set ya da compare-and-swap komutlarıyla test eder. Gelen değer 0 ise süreci durdurmadan devam ettirir; 1 ise süreci waiting durumuna aktarır. Yani `wait` ilkeli aslında bir sistem çağrısıdır.

`signal` bir süreç tarafından çağrıldığında, hangi kilit değişkeni için çağrıldığı bilgisi de vardır. İşletim sistemi o kilit değişkeni yüzünden waiting durumuna alınmış süreçleri ready durumuna taşır. Böylece bu süreçler zamanlanabilir hale gelir; zamanlama algoritması da normal işleyişiyle birini seçip running durumuna gönderir. Önceki öğrenci sorusunun cevabı budur.

Kavramsal olarak kullanılan değişkene artık kilit değişkeni değil, semafor (bayrak) değişkeni denir. Sembolik olarak ve gerçekte de yapılana denk düşecek şekilde: `wait` semaforu azaltır, `signal` artırır. Semafor azaltıldığında değeri sıfırdan negatife düşecekse süreç waiting durumuna alınır. `signal` semaforu artırır ve bekleme kuyruğundakileri ready kuyruğuna gönderir.

> **Ders sonrası not:** Hoca `signal`'ın bekleyen süreçlerin tamamını ready durumuna aldığını söyledi. Ders kitabının bloklayan semafor tanımında büyük olasılıkla `signal` bekleme listesinden yalnız bir süreci çıkarıp uyandırır.

### 9.3 Sayan ve ikili semafor

İki tür semafor vardır; aslında aynı şeydir, biri özel durumdur:

- **İkili (binary) semafor:** yalnız 0 ve 1 değerlerini alır. Değerleri 0 ve 1 ile sınırlanmış bir sayan semafordur. Bu yüzden ona mutex kilidi de denir; test-and-set ya da compare-and-swap ile yapılan karşılıklı dışlama kilidinin karşılığıdır.
- **Sayan (counting) semafor:** değeri 1'den büyük olabilir.

Sayan semafor kritik bölgeyi korumak için kullanılamaz. Değeri 2 ise biri azaltınca 1, diğeri azaltınca 0 olur; sıfırı azaltmak negatife düşüreceği için ancak üçüncü süreç bekletilir. İki süreç azaltabildiği için ikisi birden kritik bölgeye girer. İkili semafor ise kritik bölgeyi korumak için kullanılabilir.

Sayan semafor senkronizasyon için, bir kaynağın birden fazla kopyasını yönetmek için kullanılır. Elinizde 5 yazıcı olsun ve bunlar süreçlere bir kuyruk mantığıyla verilsin. Semafor 5 ile başlatılır. Beşinci süreç yazıcı istediğinde ona da verilir; altıncı geldiğinde semaforun değeri 0 olduğu için altıncı süreç bekler. Yazıcı kullananlardan biri `signal` ile semaforun değerini artırana kadar bekleme sürer.

> **Hocanın vurgusu:** İkili semaforu kritik bölgeyi korumak için kullanmak isterseniz mutlaka 1 ile başlatın. 0 ile başlatılmış ikili semafor devam etmeye izin vermez; `wait` sistem çağrısını kullanan bütün süreçler waiting durumuna gider ve biri `signal` yapmadıkça oradan çıkamaz.

### 9.4 Semaforun uygulanması

Semafor, anlatılan şekilde meşgul beklemeyle uygulanabilir; ama bunun neden anlamlı olmadığı uzun uzun anlatıldı. Bir kez daha vurgulanır: gerektiğinde, çok işlemcili durumlarda ve kritik bölge kısa olduğunda spin lock işi çözer. Bunun dışında semaforlar meşgul bekleme olmadan gerçekleştirilmelidir: `wait` arka tarafta bloklanmaya, `signal` ise uyandırmaya (wake up) sebep olur. Bekleme kuyruğundan ready kuyruğuna nasıl aktarıldığı az önce konuşulduğu için kodlu slayt geçilir.

Slayttaki uygulama notları (ekrandan, 01:45:00):

- Aynı semafor üzerinde iki sürecin aynı anda `wait()` ve `signal()` çalıştıramayacağı garanti edilmelidir.
- Böylece uygulamanın kendisi, `wait` ve `signal` kodunun kritik bölgeye konduğu bir kritik bölge problemine dönüşür.
- Bu kritik bölge uygulamasında meşgul bekleme olabilir; ama uygulama kodu kısadır ve kritik bölge seyrek doluysa meşgul bekleme azdır.
- Uygulamalar kritik bölgelerde çok zaman geçirebileceği için bu iyi bir çözüm değildir.

## 10. Semaforların yanlış kullanımı: kilitlenme, açlık ve öncelik terslemesi

Semaforlar düzgün kullanılmazsa iki şey olabilir: kilitlenme (deadlock) ya da açlık (starvation).

### 10.1 Açlık

Slaytta açlık "belirsiz süreli bloke olma" (indefinite blocking) diye tanımlanır: bir süreç askıya alındığı semafor kuyruğundan hiç çıkarılmayabilir (ekrandan, 01:50:00). Yani süreç belirsiz bir süre bloke kalır, işlemci kullanamaz, "açlıktan ölür".

### 10.2 Kilitlenme örneği

Kilitlenme ayrı bir başlık altında uzun uzun incelenecektir. Slayttaki tanım: iki ya da daha fazla süreç, yalnız bekleyen süreçlerden birinin tetikleyebileceği bir olayı süresiz bekler. Örnek (ekrandan, 01:50:00): `S` ve `Q` 1 ile başlatılmış iki semafordur (ikisi de ikili semafor, yani mutex).

```text
P0                  P1
wait(S);            wait(Q);
wait(Q);            wait(S);
...                 ...
signal(S);          signal(Q);
signal(Q);          signal(S);
```

Adım adım:

1. Yalnız P0 çalışsın: `wait(S)` ile S 0 olur, sorun yok; `wait(Q)` ile Q 0 olur, sorun yok. P0 çalışır; `signal(S)` ile S 1, `signal(Q)` ile Q 1 olur ve P0 çıkar.
2. Sonra yalnız P1 çalışsın: `wait(Q)` ile Q 0, `wait(S)` ile S 0 olur; çalışır; `signal(Q)` ile Q 1, `signal(S)` ile S 1 olur. Sorun yok.
3. Şimdi P0 ve P1 eş zamanlı çalışsın: P0 `wait(S)` yapar, S 0 olur ve kesilir. P1 `wait(Q)` yapar, Q 0 olur ve kesilir. P0'a dönülür: `wait(Q)`; Q 0 olduğu için devam edemez ve waiting durumuna alınır. P1'e geçilir: `wait(S)`; S 0 olduğu için devam edemez ve waiting durumuna alınır.
4. İkisi de waiting'dedir. P0'ı waiting'den çıkaracak olan P1'dir, P1'i çıkaracak olan P0'dır. Sonsuza kadar bekleyebilirler.

Kilitlenmenin sonucunda açlık oluşmuştur, ama asıl durum kilitlenmedir: süreçler ellerinde tuttukları kaynaklar yüzünden zincirleme bir kilit oluşturmuştur. Semaforlar yanlış kullanılmıştır. Hoca bunu parantezlere benzetir: açılan parantezin içinde başka bir parantez açılıyor, ama o kapatılmadan dıştaki kapatılıyor.

### 10.3 Öncelik terslemesi ve öncelik kalıtımı

Slaytta öncelik terslemesi (priority inversion), düşük öncelikli bir sürecin yüksek öncelikli bir sürecin ihtiyaç duyduğu kilidi tutmasından doğan zamanlama problemi olarak tanımlanır ve öncelik kalıtımı protokolüyle (priority-inheritance protocol) çözülür (ekrandan, 01:50:00).

Geçen hafta öncelikli zamanlamadaki açlıktan bahsedilmişti; en kısa iş önce (SJF) ve en kısa kalan süre önce (SRTF) de özel bir öncelik türüdür ve yanlış kullanımda açlık olabilir. Semafor kullanımında da öncelik devreye girdiğinde sorun başlayabilir. Düşük öncelikli bir süreç, o sırada başka süreç olmadığı için bir kilidi almış ve kritik bölgeye girmiş olsun. Ondan sonra gelen bütün süreçler daha yüksek öncelikli ve zamanlama preemptive öncelikli olsun. Düşük öncelikli sürece hiç CPU zamanı gelmez; kritik bölgede çalışamaz, kilidi (mutex ya da semafor) açamaz ve bir sürü yüksek öncelikli süreç kuyrukta birikmeye devam eder.

Çözüm öncelik kalıtımı protokolüdür. Kalıtım (inheritance) "miras almak" demektir. Geçen haftaki örnekte yaşlandırma (aging) kullanılmış, sürecin önceliği yavaş yavaş yükseltilerek CPU zamanı alması sağlanmıştı. Burada düşük öncelikli sürecin önceliği geçici olarak en yüksek öncelik değerine çıkarılır. Böylece belirli bir süre için CPU zamanı alabilir, kilidi bırakır ve kritik bölgeden çıkar. Öncelikli diğer süreçler de çalışmaya devam eder. Olaydan sonra yükseltilen önceliğe tekrar orijinal değeri verilir.

> **Ders sonrası not:** Hoca aynı semafor kuyruğunda bekleyenlerin ya da semafor üzerinden kritik bölgeye girmiş süreçlerin önceliğinin yükseltildiğini söyledi. Protokolde büyük olasılıkla yalnız kilidi tutan düşük öncelikli sürecin önceliği, onu bekleyen süreçlerin en yüksek önceliğine geçici olarak çıkarılır.

## Örnek Sorular

**Soru 1** (ekrandan, 00:35:00; derste sözlü, 00:33:02): `count = 5` iken üretici `counter++`, tüketici `counter--` çalıştırıyor. Aşağıdaki sırada `counter`'ın son değeri nedir? Hangi değer doğrudur?

```text
S0: producer  register1 = counter
S1: producer  register1 = register1 + 1
S2: consumer  register2 = counter
S3: consumer  register2 = register2 - 1
S4: producer  counter = register1
S5: consumer  counter = register2
```

> **Çözüm:** S0'da `register1 = 5`, S1'de `register1 = 6`, S2'de `register2 = 5`, S3'te `register2 = 4`, S4'te `counter = 6`, S5'te `counter = 4`. Son değer 4'tür. Süreçler kesilmeden art arda çalışsaydı sonuç 5 olurdu; 4 ve 6 yarış durumunun ürünüdür. Bütün sıralar denendiğinde 4, 5 ya da 6 çıkar (python ile kontrol edildi).

**Soru 2** (derste sözlü, 01:07:44): 8086'da test-and-set işlemini ayrı komutlarla (taşı, karşılaştır/atla, artır, yaz) yazarsak kaç komut kullanırız ve bu neden sorunludur?

> **Çözüm:** Dört komut. Her komutun getir-çöz-çalıştır döngüsünden sonra kesme kontrol edildiği için komutların başına, arasına ya da sonuna kesme girebilir. Test-and-set dördünü tek kesilemez komutta toplar.

**Soru 3** (derste sözlü, 01:09:10): `MOV AX, 1` ve `XCHG AX, target` yaptıktan sonra `AX` 0 ise ne anlarız?

> **Çözüm:** `target` adresindeki değer değiş tokuştan önce 0'mış, yani kilit açıktı; süreç girdi ve değiş tokuşla `target` 1 oldu, kilit arkasından kapandı.

**Soru 4** (derste sözlü, 01:14:14): 7 süreçten biri kilidi almış, 6'sı round-robin ile 4 birimlik zaman dilimlerinde meşgul bekleme yapıyor. Kilidi tutan süreç ne kadar süre sonra tekrar çalışabilir?

> **Çözüm:** $6 \times 4 = 24$ birim sonra. Bu süre boyunca işlemci yalnız kilidin boşalıp boşalmadığını kontrol etmekle harcanır.

**Soru 5** (derste sözlü, 01:17:32): Süreç bekleme kuyruğuna alındıysa kilidin boşaldığını nasıl anlar, bunu kim kontrol eder?

> **Çözüm:** Kilidi bırakan süreç `signal` çağırır; işletim sistemi o semafor için bekleyen süreci (hocanın anlatımında süreçleri) waiting durumundan ready durumuna taşır, zamanlayıcı da normal işleyişle seçer (01:39:53).

**Soru 6** (derste sözlü, 01:42:26): Değeri 2 olan sayan semafor neden kritik bölgeyi korumak için kullanılamaz?

> **Çözüm:** İki süreç semaforu sırayla 1'e ve 0'a indirebilir ve ikisi de beklemeden geçer; kritik bölgede aynı anda iki süreç olur, karşılıklı dışlama bozulur. Ancak üçüncü süreç bekletilir.

**Soru 7** (ekrandan, 01:50:00; derste sözlü, 01:47:59): `S` ve `Q` 1 ile başlatılmış. P0 `wait(S); wait(Q);`, P1 `wait(Q); wait(S);` yapıyor. P0 ve P1 ikisi de waiting durumuna düşerse P0'ı kim, P1'i kim çıkarır?

> **Çözüm:** P0'ı ancak P1 (`signal(Q)` ile), P1'i ancak P0 (`signal(S)` ile) çıkarabilir; ikisi de beklediği için kimse çıkaramaz. Bu bir kilitlenmedir ve sonucunda açlık oluşur.

## Dersin Toparlaması

Bu derste eş zamanlı çalışan süreçlerin ortak bir kaynağı değiştirirken yarış durumuna düştüğü görüldü. Bunun önlenmesi için kritik bölge kavramı ve bir çözümün sağlaması gereken üç şart (karşılıklı dışlama, ilerleme, sınırlı bekleme) tanımlandı. Kritik bölge sayısının sabit olmadığı ve preemptive çekirdekte çekirdek içinde de yarış durumu oluşabileceği vurgulandı. Yalnız yazılımla çalışan Peterson çözümü iki süreç için işler ama ölçeklenmez. Bu yüzden donanım test-and-set, `XCHG` ve compare-and-swap gibi kesilemez oku-değiştir-yaz komutları sağlar. Bu komutlarla kurulan kilitler meşgul beklemeye yol açar; meşgul bekleme ancak çok işlemcili sistemlerde, çok kısa kritik bölgelerde spin lock olarak kabul edilir.

Dijkstra'nın semaforu bu komutları üst seviyeye taşır: `wait` süreci gerekirse bloke eder, `signal` bekleyeni uyandırır. İkili semafor (mutex) kritik bölgeyi korur ve 1 ile başlatılır; sayan semafor bir kaynağın birden fazla kopyasını yönetir. Semaforların yanlış sırada kullanılması kilitlenmeye, öncelikli zamanlamayla birleşmesi de öncelik terslemesine yol açar; ikincisi öncelik kalıtımıyla çözülür. Sonraki derste klasik senkronizasyon problemlerine geçilecektir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
