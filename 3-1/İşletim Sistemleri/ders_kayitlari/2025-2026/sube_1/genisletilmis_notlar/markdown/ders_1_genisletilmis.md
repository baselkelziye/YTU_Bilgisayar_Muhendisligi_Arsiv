# Ders 1 Genişletilmiş Notu: Sanal Bellek: Talep Üzerine Sayfalama, Sayfa Değiştirme, Çerçeve Tahsisi ve Thrashing

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Sanal Belleğe Dönüş: Amaç ve Temel Fikir
- 2. Talep Üzerine Sayfalama ve Valid-Invalid Biti
- 3. Sayfa Hatası ve Komutun Yeniden Başlatılması
- 4. Talep Üzerine Sayfalamanın Başarımı
- 5. Yazınca Kopyala (Copy-on-Write)
- 6. Sayfa Değiştirme ve Kurban Seçimi
- 7. Referans Dizisi ve Çerçeve Sayısı
- 8. FIFO, Optimal ve LRU Algoritmaları
- 9. LRU Yaklaşık Algoritmaları
- 10. Sayma Algoritmaları ve Sayfa Tamponlama
- 11. Çerçeve Tahsisi
- 12. Global ve Yerel Değiştirme, NUMA
- 13. Thrashing
- 14. Yerellik, Çalışma Kümesi ve Sayfa Hatası Frekansı
- 15. Bellek Eşlemeli Dosyalar
- 16. Çekirdek Bellek Tahsisi: Eş Sistemi ve Slab
- 17. Diğer Konular: Sayfa Boyutu, TLB Erişimi, Program Yapısı, G/Ç Kilitleme
- 18. İşletim Sistemi Örnekleri

## 1. Sanal Belleğe Dönüş: Amaç ve Temel Fikir

Ders, sınavdan önceki hafta başlanan sanal bellek (virtual memory) konusunu tamamlamak için yapıldı. Slaytlar Silberschatz, Galvin ve Gagne'nin *Operating System Concepts* kitabının 9. baskısındaki Bölüm 9'dur (ekrandan, 00:05:00). Hoca, önceki bölümdeki bellek yönetiminin daha çok donanım tarafını anlattığını, bu bölümün ise işletim sistemi tarafındaki karşılığı olduğunu söyledi. İkisi birlikte düşünülmelidir.

Dersin başından beri süren hedef, işlemciyi ve donanımı olabildiğince çok kullanmak için çoklu programlama derecesini (degree of multiprogramming) yüksek tutmaktır. Ancak bir programın tamamı süreç (process) olarak belleğe alınınca yer sorunu çıkıyordu. Sayfalama (paging) bu sorunu kısmen çözdü: süreç eşit boyutlu sayfalara (page), bellek eşit boyutlu çerçevelere (frame) bölündü. Böylece dış parçalanma (external fragmentation) ortadan kalktı, iç parçalanma (internal fragmentation) da olabildiğince azaltıldı. Yine de sürecin bütün sayfalarının bellekte olması gerekiyorsa sorun tamamen çözülmüş değildir.

Sanal bellek, fiziksel bellek yönetiminden farklı olarak tamamen mantıksal bir bellek yönetimidir. Programcı belleğin nasıl yönetileceğini düşünmek zorunda kalmaz. İstenen uzunlukta ve karmaşıklıkta program yazılabilir. Program, fiziksel bellekte sığabileceğinden çok daha büyük olabilir, çünkü bellekte yalnız ihtiyaç duyulan sayfalar bulunur. Gereken sayfalar ihtiyaç olduğunda belleğe getirilir. Bu yaklaşıma talep üzerine sayfalama (demand paging) denir.

Hoca bunu bir sayısal örnekle anlattı. Bellekte en çok 1000 sayfalık yer ayrılabiliyor olsun. Mevcut 100 sürecin toplam ihtiyacı ise 10.000 sayfa olsun. Klasik (saf) sayfalamada 10.000 sayfalık yer ayrılamayacağı için bazı süreçler bellekte tutulamaz ve tümüyle dışarı alınır (swap out). Bu, çoklu programlama derecesini düşürür. Bunun yerine her sürece ihtiyacı kadar ya da belli sayıda çerçeve verilir ve sayfalar bu çerçevelere yerleştirilir. Bir sayfa o an bellekte değilse diskten getirilir. Bütün bunlara sanal bellek yönetimi denir. Sanal adres uzayı fiziksel adres uzayından çok daha büyük olabilir ve bu da çoklu programlama derecesini artırır.

Bu iş talep üzerine sayfalama (demand paging) ya da talep üzerine bölütleme (demand segmentation) ile yapılabilir. Derste talep üzerine sayfalama üzerinde duruldu. Bellek yönetim birimi (MMU) yine her sayfa için adres hesaplar, adres kontrolü yapar ve program sayacının ürettiği adreslere erişimi sağlar. İşlemci tarafında fazla bir şey değişmez. Değişen, bellek yönetiminin işletim sistemi sayesinde daha etkin hâle gelmesidir.

### 1.1 Fiziksel Bellekten Büyük Sanal Bellek

Slaytta sanal bellek page 0'dan page $v$'ye kadar uzanıyor. Hoca altına "$V+1$" yazdı, yani toplam $V+1$ sayfa vardır (ekrandan, 00:10:00). Sanal bellek bir bellek haritası (memory map) üzerinden fiziksel belleğe eşleniyor. Fiziksel bellekte bu sürece örneğin altı çerçeve ayrılmış olsun. Altı sayfa o an bellektedir. Geri kalan sayfalar sabit diskte, okunup yazılabilen özel bir bölgede (takas alanı, swap space) saklanır. Gerektiğinde sayfalar diskten fiziksel belleğe getirilir.

Sürecin bellek görünümü yine yığın (stack), öbek (heap), kod ve veri bölgelerinden oluşur. Fark, her bölgenin kendi içinde anlamlı sayfalara bölünmesidir.

### 1.2 Paylaşılan Kütüphaneler

Hoca bir de paylaşılan kütüphanelerden (shared library) söz etti. C ile yazılmış pek çok program aynı kütüphaneleri kullanır. Bu programlar çalışırken ortak kütüphaneler süreçlerin adres uzaylarına ortak biçimde yerleştirilir. Kütüphane bellekte tekrar tekrar saklanmaz. Hoca bunun fork gibi süreç oluşturma işlemlerinde ve süreçler arası iletişim (interprocess communication) mekanizmalarında da kullanıldığını belirtti.

## 2. Talep Üzerine Sayfalama ve Valid-Invalid Biti

Talep üzerine sayfalamada bir sayfaya ihtiyaç olduğunda o sayfa belleğe getirilir. Gerekirse başka sayfalar bellekten çıkarılır. Hoca bunun önceki bölümdeki takas (swapping) mekanizmasıyla aynı olmadığını vurguladı. Orada bir süreç bütünüyle dışarı alınıyor ya da içeri getiriliyordu. Burada ise yalnız bazı sayfalar dışarı, bazı sayfalar içeri alınır.

Sayfalarla ilgilenen takasçıya sayfalayıcı (pager) denir. Tembel takasçı (lazy swapper) ise bir sayfaya ihtiyaç duyulmadıkça onu belleğe getirmeyen yaklaşımdır. Takasın olabildiğince az çalışması hedeflenir. Ne kadar az takas yapılırsa etkin erişim süresi (effective access time) o kadar kısalır.

### 2.1 Valid-Invalid Biti

Her süreç için bir sayfa tablosu tutulur. Bir sayfanın o an bellekte olup olmadığını izlemek için geçerli/geçersiz biti (valid-invalid bit) kullanılır. Sayfaya bir çerçeve atanmışsa bit `v` (geçerli), sayfa fiziksel bellekte değil de sanal bellekte (diskte) duruyorsa `i` (geçersiz) olur. Bu bitler 1 ve 0 ile de gösterilebilir. Hoca bu bitin bölümün sonunda yeniden lazım olacağını ve buna birazdan bir bit daha (değişiklik biti) ekleneceğini söyledi.

Slayttaki örnek şöyledir (ekrandan, 00:15:00). Mantıksal bellekte A'dan H'ye 8 sayfa vardır. Fiziksel bellekte bu sürece 3 çerçeve atanmıştır:

| Sayfa | İçerik | Çerçeve | Bit |
|---|---|---|---|
| 0 | A | 4 | v |
| 1 | B | – | i |
| 2 | C | 6 | v |
| 3 | D | – | i |
| 4 | E | – | i |
| 5 | F | 9 | v |
| 6 | G | – | i |
| 7 | H | – | i |

Bütün sayfaların kopyası disktedir. Fiziksel bellekte 0–15 numaralı çerçevelerden 4, 6 ve 9'da sırasıyla A, C ve F bulunur.

Hoca burada sınavdaki benzer bir soruyu hatırlattı. Her sayfanın uzunluğu 500 olsun. O zaman yaklaşık 0–500 aralığı sayfa 0'a, 501–1000 aralığı sayfa 1'e düşer ve bu böyle devam eder. Erişilmek istenen adres dördüncü sayfaya (E) düşüyorsa, bu sayfa `i` olduğu için bir sayfa hatası (page fault) oluşur.

> **Ders sonrası not:** Hoca aralıkları "0–500, 501–1000" diye söyledi. Sayfa boyutu 500 ise doğrusu büyük olasılıkla sayfa 0 için 0–499, sayfa 1 için 500–999 adresleridir (adresler 0'dan sayılır).

Sayfa hatasından sonra E sayfasını belleğe getirmek için işletim sisteminden bir çerçeve istenir. Boş çerçeve verilebiliyorsa sorun yoktur. Verilemiyorsa mevcut çerçevelerden biri boşaltılmalıdır. Hoca burada akla gelen soruyu sordu: çerçeve kimden alınacak? Çekirdekten (kernel) almak büyük olasılıkla mümkün olmaz, çünkü çekirdek kendi alanını vermez. Ya başka süreçlerin fiziksel bellek alanından ya da sürecin kendi çerçevelerinden biri alınır. Kendi sürecimizden alınacaksa A, C ya da F'den biri çıkarılmak zorundadır. Çıkarılacak bu sayfaya kurban (victim) denir.

## 3. Sayfa Hatası ve Komutun Yeniden Başlatılması

### 3.1 Sayfa Hatasının İşlenmesi

Bir adrese erişilmek istendiğinde sayfa ana bellekteyse doğrudan erişilir. Ana bellekte değilse sayfa tablosunda `i` biti ile karşılaşılır. Bu, işletim sistemine bir tuzak (trap) oluşturur. Ardından şu adımlar gelir:

1. İşletim sistemi boş bir çerçeve bulur.
2. Sayfa diskten bu çerçeveye getirilir (gerekirse önce sayfa değiştirme yapılır).
3. Sayfa tablosundaki bit `v` yapılır.
4. Komut yeniden başlatılır.

Hoca burada sayfa hatası ile iptal (abort) arasındaki farkı vurguladı. İptal, sürecin hiç sahip olmadığı bir yere erişmektir. Örneğin program 100 sayfadan oluşuyorsa 101. sayfa istenemez. Bu, program sayacının yanlış bir adres göstermesi demektir ve programın kapatılmasıyla bile sonuçlanabilir. Sayfa hatasında ise adres programın içinde vardır ama o an ana bellekte değildir. Örneğin 100 sayfadan 85. sayfaya ihtiyaç var ve bu sayfa bellekte yok. O zaman sayfanın belleğe getirilmesi gerekir.

### 3.2 Saf Talep Üzerine Sayfalama

Hoca en kötü durumu düşündürdü (ekrandan, 00:20:00). Bütün süreçler bellekte hiç sayfası olmadan başlatılsın. İlk komut çalıştırılınca bir sayfa hatası olur, ikinci komutta yine olur. Sayfa hataları önce artar, sonra süreç gereken sayfaları elde ettikçe azalır. Başlangıçta hiçbir sürece çerçeve vermeyip her şeyi ihtiyaç oldukça getirme yaklaşımına saf talep üzerine sayfalama (pure demand paging) denir. Süreç açılmıştır ama sanal bellekte beklemektedir. İşlemci o süreç için bir adres ürettiği anda o adrese bellekte yer verilmesi gerekir ve sayfa hatası ile giderilmesi başlar.

Saf talep üzerine sayfalama pek tercih edilmez. Onun yerine süreçlere başlangıçta belli miktarda çerçeve atanır. Hangi sürece ne kadar çerçeve verileceği ileride çerçeve tahsisi başlığında ele alındı.

Slayt ayrıca talep üzerine sayfalama için gereken donanım desteğini sıralıyordu: valid-invalid bitli sayfa tablosu, takas alanı olan ikincil bellek ve komutun yeniden başlatılabilmesi (ekrandan, 00:20:00).

### 3.3 Komut Yeniden Başlatma Sorunu

Komutu yeniden başlatmak kimi zaman sorunsuz, kimi zaman sorunludur. Hoca iki örnek verdi.

Basit durumda `mov ax, 1234` gibi bir komut 500. adreste olsun. Komutun bulunduğu sayfa bir çerçevede olmalıdır. Çerçeve yoksa program sayacı 500'ü gösterdiğinde sayfa bulunamaz. Sayfa için yer açılıp getirilir, program sayacı yine 500'ü gösterir ve komut yeniden çalışır. Burada sorun yoktur.

Karmaşık durumda komut A ve B'deki değerleri alıp toplayıp sonucu C'ye yazsın. Bu komut kendi başına birkaç adımdır:

1. Komutu getir (fetch).
2. A'yı getir.
3. B'yi getir.
4. Topla.
5. Sonucu C'ye yaz.

İlk dört adım sayfa hatası olmadan yapılmış, beşinci adımda sayfa hatası olmuş olsun. Komutu yeniden başlatmak bütün adımları baştan yapmak demektir. Bu oldukça maliyetlidir. Slaytta bu durumun yerellik (locality of reference) sayesinde hafiflediği yazıyordu (ekrandan, 00:20:00).

### 3.4 Sayfa Hatasının Maliyetli Adımları

Hoca slayttaki uzun adım listesini özetledi. Tuzak oluşunca o komut çalıştırılamaz. İşletim sistemi bu arada işlemciyi başka bir sürece verebilir. Kullanıcının yazmaçları ve süreç durumu kaydedilir. Tuzağın bir sayfa hatası olup olmadığına ve sayfa referansının geçerli olup olmadığına karar verilir. Sayfa diskten okunup bir çerçeveye yazılır. Toplam 12-13 adım vardır. Hepsi erişim süresini uzatır.

En kötü durum şudur: istenen sayfa bellekte değildir ve onu getirecek boş yer de yoktur. O zaman bir sayfa çıkarılmalıdır. Çıkarılan sayfa üzerinde değişiklik yapılmışsa önce diske geri yazılmalıdır. Böylece süreye hem sayfa çıkarma (swap page out) hem sayfa getirme (swap page in) süresi eklenir.

## 4. Talep Üzerine Sayfalamanın Başarımı

Etkin erişim süresi şöyle yazılır ($p$ sayfa hatası oranıdır):

$$EAT = (1-p)\times \text{bellek erişim süresi} + p \times \text{sayfa hatası servis süresi}$$

Slayttaki örnekte bellek erişimi 200 ns, sayfa hatası servis süresi 8 ms'dir. Hoca birinin nanosaniye, öbürünün milisaniye olduğunu vurguladı. Aradaki fark çok büyüktür. Bin erişimde bir sayfa hatası ($p = 0{,}001$) olsun (ara adım eklendi):

$$EAT = 0{,}999 \times 200 + 0{,}001 \times 8.000.000 = 199{,}8 + 8.000 \approx 8.200\ \text{ns} = 8{,}2\ \mu s$$

Bu, 200 ns'ye göre yaklaşık 41 kattır. Hoca "kırk kata kadar yavaşlama" dedi. Binde birlik oran küçük görünür, ama erişimi kırk kat yavaşlatır.

Hoca, yavaşlamayı (performance degradation) %10'un altında tutmak için sayfa hatası oranının çok daha küçük olması gerektiğini söyledi. Bu sınırın sayısal değeri altyazıda açık değil.

> **Ek bilgi (derste anlatılmadı):** %10 sınırı $EAT < 220$ ns demektir. $200 + p \times (8.000.000 - 200) < 220$ eşitsizliğinden $p < 2{,}5 \times 10^{-6}$ çıkar. Yani yaklaşık 400.000 erişimde birden az sayfa hatası olmalıdır. Değer python ile hesaplandı.

Hoca, bu maliyetler yüzünden bazı iyileştirmeler yapıldığını ve mobil sistemlerde sürekli diske okuma-yazma yapmanın uygun olmadığını daha önce konuştuklarını hatırlattı.

## 5. Yazınca Kopyala (Copy-on-Write)

Hoca formülü yeniden düşündürdü. Bir sayfa isteniyor, bellekte yok, getirmek için de yer yok, o zaman bir çerçeve boşaltılacak. Boşaltılacak sayfa ortak kullanılan bir sayfaysa ya da üzerinde değişiklik yapılmamışsa onu diske yeniden yazmaya gerek yoktur. Sayfa yalnız okunmuşsa diskteki kopyası zaten günceldir. Üzerine doğrudan yazılabilir. Böylece sayfa çıkarma (page out) süresi devreden çıkar. Bu ciddi bir kazançtır.

Yazınca kopyala (Copy-on-Write, COW) bu fikre dayanır (ekrandan, 00:25:00). Ebeveyn ve çocuk süreç başta aynı sayfaları paylaşır. Slayttaki şekilde süreç 1 ve süreç 2, sayfa A, B ve C'yi ortak kullanıyor. Başta ikisinin de yalnız okuma hakkı vardır. Süreçlerden biri bir sayfayı, örneğin C'yi değiştirmek isteyince yalnız C'nin kopyası alınır. A ve B'yi kopyalamaya gerek kalmaz. Slayta göre COW, süreç oluşturmayı daha verimli yapar, çünkü yalnız değiştirilen sayfalar kopyalanır.

Slaytta ayrıca şunlar yazıyordu (ekrandan, 00:25:00): boş sayfalar genellikle sıfırla doldurulmuş sayfalardan oluşan bir havuzdan (zero-fill-on-demand) verilir. `vfork()`, `fork()`'un bir çeşididir. Ebeveyn askıya alınır, çocuk ebeveynin adres uzayını kullanır ve `exec()` çağırması beklenir.

## 6. Sayfa Değiştirme ve Kurban Seçimi

Boş çerçeve yoksa en az bir çerçeve boşaltılıp başka sayfaya verilmelidir. Bunu yapmadan önce o çerçevedeki sayfanın değiştirilip değiştirilmediğine (değişiklik biti, modify/dirty bit) bakılır. Değiştirilmemişse diske yazmaya gerek yoktur. Değiştirilmişse önce diske yazılır.

Hoca slayttaki iki kullanıcılı örneği anlattı. İşletim sistemi (çekirdek) 0 ve 1 numaralı çerçeveleri kullanıyor. İki kullanıcı sürecinin bazı sayfaları fiziksel bellekte, bazıları değil. Kullanıcı 1'in birinci sayfasındaki bir adrese erişilince sayfa bellekte olduğu için doğrudan erişilir. Kullanıcı 2'nin bir sayfasına erişilince sayfa `i` durumundadır ve bellekte boş yer de yoktur. Bir sayfa dışarı atılmalıdır. Buna sayfa değiştirme (page replacement) ihtiyacı denir.

Genel işleyişin özeti şudur:

1. Sayfa bellekteyse sorun yoktur.
2. Bellekte değilse ve boş çerçeve varsa sayfa o çerçeveye getirilir.
3. Boş çerçeve yoksa bir kurban seçilir, gerekirse diske yazılır, yeni sayfa yerine konur.

Hoca, sayfa değiştirmenin bir anlamda çerçeve değiştirme olduğunu söyledi. Süreç zamanlama algoritmalarının nasıl bir ölçütü varsa sayfa değiştirme algoritmalarının da bir ölçütü vardır: ne kadar az sayfa hatası üretirse o kadar başarılıdır.

### 6.1 Çerçeve Tahsisi ve Sayfa Değiştirme Algoritması

Slayt iki kavramı ayırıyordu (ekrandan, 00:30:00):

- **Çerçeve tahsisi algoritması (frame-allocation algorithm):** Her sürece kaç çerçeve verileceğine ve hangi çerçevelerin değiştirileceğine karar verir. $N$ süreç ve $M$ çerçeve varsa çerçeveler eşit ya da önceliğe göre dağıtılabilir.
- **Sayfa değiştirme algoritması (page-replacement algorithm):** Hem ilk erişimde hem yeniden erişimde en düşük sayfa hatası oranını hedefler.

Değiştirme sürecin kendi çerçeveleri arasında yapılıyorsa iş kolaydır. Örneğin sürece 5 çerçeve verilmiş, sürecin 10 çeşit sayfası olsun. Bu 10 sayfa, zamanın akışına göre ya ana bellekte ya sanal bellekte tutulur. Arada ihtiyaca göre sayfa hataları olur.

## 7. Referans Dizisi ve Çerçeve Sayısı

Algoritmalar belli bir bellek referansı dizisi (reference string) üzerinde çalıştırılıp sayfa hatası sayılarak değerlendirilir. Slayttaki notlar şunlardır (ekrandan, 00:30:00):

- Dizi tam adres değil, yalnız sayfa numaralarıdır.
- Aynı sayfaya art arda erişim sayfa hatası üretmez.
- Sonuç, kullanılabilir çerçeve sayısına bağlıdır.

Bütün örneklerde kullanılan referans dizisi şudur:

$$7,0,1,2,0,3,0,4,2,3,0,3,0,3,2,1,2,0,1,7,0,1$$

Hoca dizideki sayfalara bakarak 0, 1, 2, 3, 4 ve 7 numaralı sayfalara ihtiyaç duyulduğunu, 5 ve 6 numaralı sayfaların hiç kullanılmadığını belirtti.

### 7.1 Hiç Kullanılmayan Program Parçaları

Hoca sınıfa, bir programda hiç ihtiyaç duyulmayabilecek bölgelerin neler olabileceğini sordu. Cevabı kendisi verdi. Program yazarken her şey yolunda gidecekmiş gibi kod yazılmaz. İstisnaları yakalamak için try-catch blokları, if'ler ve koşullar yazılır. Örneğin program beklenmedik biçimde kapanırsa açık dosyaların kapanması ve belleğin iade edilmesi için kod parçaları eklenir. Bu kodlar normal kod kadar sık çalışmaz. Belki yüzde bir olasılıkla çalışır, belki hiç çalışmaz. Sürece sanal olarak programın uzunluğu kadar yer ayrılır, ama bunun hepsi her zaman kullanılmaz.

### 7.2 Çerçeve Sayısı Arttıkça Sayfa Hatası

Hoca, bir sürece ne kadar çok çerçeve verilirse sayfa hatasının o kadar azaldığını, ama bunun bir yere kadar sürdüğünü anlattı. Tek çerçeve olduğunu düşünelim. 7 gelir, bellekte yoktur, birinci sayfa hatası. 0 gelir, yoktur, 7 çıkar 0 girer, ikinci sayfa hatası. 1 gelir, üçüncü sayfa hatası. Tek çerçevede yalnız aynı sayfa art arda gelirse hata olmaz. Bu dizide art arda tekrar yoktur, dolayısıyla her erişim hata üretir. Hoca dizide 22 erişim olduğunu saydı. Tek çerçevede 22 sayfa hatası olur.

Hoca, çerçeve sayısı 2 olursa sayfa hatasının ciddi biçimde azalacağını, belki yarıya (11'e) kadar inebileceğini, ama bunun kesin olmadığını söyledi.

> **Ders sonrası not:** Hoca 2 çerçevede hata sayısının 11'e kadar inebileceğini söyledi. Bu dizide python ile hesaplanan değerler 2 çerçevede FIFO için 15, LRU için 17, optimal için 13'tür. Yani bu dizide 2 çerçeveyle 11'e inilemez. Ana fikir (çerçeve arttıkça hata azalır) doğrudur.

Hoca ayrıca slayttaki grafikte bir çerçeve için deneysel değerin yaklaşık 12-13 olduğunu söyledi. <!-- BELİRSİZ: hocanın "her prosese bir frame verdiğimizde yaklaşık 12-13" dediği grafik karelerde görünmüyor; değer doğrulanamadı. -->

Hata sayısı bir noktadan sonra sabitlenir. Hoca bunu sözlü bir örnekle anlattı: süreç yalnız birkaç farklı sayfaya ihtiyaç duyuyorsa, başlangıçta bütün sayfalar boş olduğu için her farklı sayfanın ilk erişimi bir hata üretir. Bundan sonra yeterli çerçeve varsa hata olmaz. Çerçeve sayısı ne kadar artırılırsa artırılsın hata sayısı sıfıra inmez, en az farklı sayfa sayısı kadar kalır. <!-- BELİRSİZ: hocanın bu örnekte söylediği referans dizisi altyazıda bozuk ve kendi içinde tutarsız (söylenen sayfa çeşitleri ile dizi uyuşmuyor); dizi nota alınmadı. -->

## 8. FIFO, Optimal ve LRU Algoritmaları

### 8.1 FIFO

İlk giren ilk çıkar (First-In-First-Out, FIFO) algoritması, belleğe en eski giren sayfanın çerçevesini kurban seçer. Sayfa hatası olunca o çerçeveyi boşaltır ve yeni sayfayı oraya koyar.

Sürece 3 çerçeve verilmiş olsun. Hoca burada yerel değiştirmeyi açıkladı. "Bellekte daha bir sürü boş yer var, neden bu üçü arasında değiştiriyoruz?" denebilir. Çünkü süreç ancak kendisine verilen çerçeveler kadar bellek kullanabilir, daha fazlasına hakkı yoktur.

İşleyiş şöyledir. 7, 0 ve 1 boş çerçevelere girer, üç sayfa hatası. 2 gelince bir sayfa çıkarılmalıdır. En eski giren 7'dir, 7 çıkar. 0 gelince hata yoktur. 3 gelince yine hata vardır. Hoca önce yakın zamanda kullanılmayana bakarak 1'i çıkarmaya kalktı. Sınıftan gelen düzeltmeyle FIFO'da en eski girenin çıkarılacağını belirterek düzeltti. Bu adımda en eski giren 0'dır, 3 onun yerine girer. Slayttaki çerçeve durumları (yalnız hata olan adımlar) şöyledir (ekrandan, 00:40:00):

| Adım | Gelen sayfa | Çerçeve 1 | Çerçeve 2 | Çerçeve 3 |
|---|---|---|---|---|
| 1 | 7 | 7 | | |
| 2 | 0 | 7 | 0 | |
| 3 | 1 | 7 | 0 | 1 |
| 4 | 2 | 2 | 0 | 1 |
| 5 | 3 | 2 | 3 | 1 |
| 6 | 0 | 2 | 3 | 0 |
| 7 | 4 | 4 | 3 | 0 |
| 8 | 2 | 4 | 2 | 0 |
| 9 | 3 | 4 | 2 | 3 |
| 10 | 0 | 0 | 2 | 3 |
| 11 | 1 | 0 | 1 | 3 |
| 12 | 2 | 0 | 1 | 2 |
| 13 | 7 | 7 | 1 | 2 |
| 14 | 0 | 7 | 0 | 2 |
| 15 | 1 | 7 | 0 | 1 |

Sonuç 15 sayfa hatasıdır. Python ile aynı sonuç bulundu.

### 8.2 Belady Anomalisi

Önceki grafikte çerçeve sayısı arttıkça sayfa hatası düzgün biçimde, dalgalanmadan azalıyordu. FIFO'da ise bu her zaman böyle değildir. Slayt bunu 1,2,3,4,1,2,5,1,2,3,4,5 dizisiyle gösteriyor (ekrandan, 00:40:00): çerçeve eklemek daha çok sayfa hatasına yol açabilir. Buna Belady anomalisi denir. Hoca bunun nedenini şöyle açıkladı: FIFO yalnız sayfaların ne zaman geldiğine bakar (7 ilk geldi, sonra 0 geldi). Geçmişteki geliş sırasına bakarak geleceğe dair karar vermek pek isabetli olmaz.

> **Ek bilgi (derste anlatılmadı):** Bu dizide FIFO, 3 çerçeveyle 9, 4 çerçeveyle 10 sayfa hatası yapar. Değerler python ile hesaplandı.

Hoca FIFO'nun üç zayıf yanını sıraladı: Belady anomalisine takılabilir, sayfa hatası fazladır ve sırayı tutmak için ek bir veri yapısı (kuyruk) ya da donanım desteği gerekir.

### 8.3 Optimal Algoritma

Optimal algoritma (OPT), gelecekte en geç ihtiyaç duyulacak sayfayı çıkarır. Böylece boşaltılan çerçeveye uzun süre ihtiyaç olmaz. Hoca bunun diğer algoritmaları başarım açısından kıyaslamak için kullanılan bir ölçüt olduğunu söyledi.

7, 0 ve 1 hata üretir. 2 gelince geleceğe bakılır. 0'a hemen ihtiyaç var, 1'e daha sonra ihtiyaç var, 7'ye ise uzun süre ihtiyaç yok. 7 çıkarılır. Diğer adımlar da aynı mantıkla gider. Bu dizide toplam 9 sayfa hatası olur (python ile doğrulandı). Geleceği bilmek mümkün olmadığı için OPT uygulanamaz.

### 8.4 LRU

En uzun süredir kullanılmayan (Least Recently Used, LRU) algoritma, "geçmiş geleceğin habercisidir" fikrine dayanır. En uzun süredir kullanılmayan sayfa çıkarılır. Bunun için de ek donanım gerekir.

7, 0 ve 1 hata üretir. 2 gelince 7, 0, 1 içinden en uzun süredir kullanılmayan 7'dir, 7 çıkar. 0'da hata yoktur. 3 gelince çerçevelerde 2, 0 ve 1 vardır. 0 hemen önce, 2 ondan önce, 1 daha da önce kullanılmıştır. 1 çıkarılır. Hoca farkı şöyle özetledi: FIFO'da dizinin başına (geliş sırasına) gidiliyordu, LRU'da ise o andan geriye doğru bakılıyor. Bu dizide LRU 12 sayfa hatası yapar (python ile doğrulandı). Hocanın özeti: FIFO 15, LRU 12, optimal 9.

### 8.5 LRU Gerçeklemesi: Sayaç ve Yığın

LRU'yu gerçeklemenin iki yolu anlatıldı. İkisi de donanım desteği ister.

- **Sayaç gerçeklemesi (counter implementation):** Her sayfa için bir sayaç değeri tutulur. Sayfaya her referansta sayaç güncellenir. Çıkarılacak sayfa, en küçük değerli sayfadır.
- **Yığın gerçeklemesi (stack implementation):** Kullanılan sayfa yığının tepesine konur. Tepede en yakın kullanılanlar, en altta en uzun süredir kullanılmayan bulunur. Kurban en alttaki elemandır.

Slayttaki yığın örneği şöyledir (ekrandan, 00:45:00). Referans dizisi 4 7 0 7 1 0 1 2 1 2 7 1 2'dir. a noktası 7'den hemen önce, b noktası 7'den hemen sonradır.

| Konum | a'dan önce yığın | b'den sonra yığın |
|---|---|---|
| Tepe | 2 | 7 |
| | 1 | 2 |
| | 0 | 1 |
| | 7 | 0 |
| Dip | 4 | 4 |

7'ye erişilince 7 yığının ortasından alınıp tepeye konur. 2 ve 1 bir aşağı kayar. Hoca bunun maliyetini vurguladı: yığında normalde tepeden ekleme (push) ve tepeden çıkarma (pop) yapılır. Burada 7'yi bulana kadar elemanlar çekilir, bir yerde saklanır, sonra ters sırayla geri konur ve 7 tepeye yerleştirilir. Bu karmaşıklığı çözecek bir donanım gerekir.

> **Hocanın vurgusu:** LRU ve optimal algoritma yığın algoritması (stack algorithm) olarak kullanıldığında Belady anomalisine takılmaz.

## 9. LRU Yaklaşık Algoritmaları

LRU donanım desteği gerektirdiği için yavaştır. Bu yavaşlığı gidermek için referans biti, ikinci şans algoritması ve geliştirilmiş ikinci şans algoritması gibi iyileştirmeler yapılmıştır.

### 9.1 Referans Biti

Her sayfaya başlangıçta 0 olan bir referans biti bağlanır. Sayfaya referans verilince bit 1 yapılır. Sayfa değiştirme sırasında biti 1 olanlar değil, 0 olanlardan biri seçilir. Ancak burada sıra bilgisi kaybolur: biti 1 olan sayfaların hangi sırayla kullanıldığı bilinmez.

### 9.2 İkinci Şans (Saat) Algoritması

İkinci şans algoritması (second-chance) genellikle FIFO ile birlikte kullanılır ve saat değiştirme (clock replacement) diye de anılır. Değiştirilecek sayfanın referans biti 0 ise doğrudan değiştirilir. Bit 1 ise sayfa yakın zamanda kullanılmış demektir. Ona bir şans daha verilir: dokunulmaz, ama biti 0 yapılır ve dairesel sırada bir sonraki sayfaya geçilir.

Bit 0 yapılmasının nedeni açlığı (starvation) önlemektir. Biti 1 olan sayfaya yalnız bir seferliğine dokunulmaz. İşaretçi bir sonraki turda yine geldiğinde biti 0 olacağı için o sayfa çıkarılabilir. Hoca slayttaki dairesel kuyrukta işaretçinin biti 1 olan sayfaları atlayıp bitlerini sıfırladığını, ilk biti 0 olan sayfayı değiştirdiğini gösterdi.

### 9.3 Geliştirilmiş İkinci Şans Algoritması

Geliştirilmiş ikinci şans algoritması (enhanced second-chance), referans bitiyle birlikte değişiklik bitini (modify bit) kullanır. Değişiklik biti, sayfanın bellekteki çerçevesinde değişiklik yapıldığını gösterir. Değişiklik varsa sayfa çıkarılırken diske geri yazılmalıdır. Bu iki bilgi zaten tutulmaktadır. Sıralı ikili (referans, değişiklik) şeklinde kullanılır (ekrandan, 00:50:00):

1. **(0, 0):** Ne yakın zamanda kullanıldı ne değiştirildi. Değiştirmek için en iyi sayfadır. Hoca "iyinin en iyisi" dedi.
2. **(0, 1):** Yakın zamanda kullanılmadı ama değiştirildi. Çıkarılırsa diske geri yazılmalıdır. Etkin erişim süresine sayfa çıkarma süresi eklenir. Hoca bunu "iyinin kötüsü" diye niteledi.
3. **(1, 0):** Yakın zamanda kullanıldı ama temiz. LRU mantığına göre büyük olasılıkla yakında yine kullanılacaktır. Dokunulmaması iyi olur.
4. **(1, 1):** Hem yakın zamanda kullanıldı hem değiştirildi. Dokunulursa hem yazma maliyeti hem yakında yeniden getirme ihtimali vardır. En az tercih edilen sınıftır.

Değiştirme gerektiğinde saat düzeni kullanılır, ama boş olmayan en düşük sınıftan bir sayfa seçilir. Slayta göre bunun için dairesel kuyruğu birkaç kez taramak gerekebilir.

## 10. Sayma Algoritmaları ve Sayfa Tamponlama

### 10.1 Sayma Algoritmaları

Sayma algoritmaları (counting algorithms), bir sayfanın ne kadar sık ya da seyrek kullanıldığına dair bilgi tutar. Bu bilgiyi tutmak donanım ya da veri yapısı gerektirdiği için maliyetlidir ve çok yaygın kullanılmaz. Bazı yaklaşımlar en az kullanılanı (LFU), bazıları en çok kullanılanı (MFU) kurban seçer. Hoca ayrıntılar için kitaba bakılmasını önerdi.

### 10.2 Sayfa Tamponlama

Buraya kadar sürecin boş çerçevesi olmadığı ve her hatada mutlaka sayfa değiştirme yapılacağı varsayıldı. Oysa bellekte hiçbir sürece atanmamış boş çerçeveler de vardır. Sayfa tamponlama (page buffering) algoritmalarında bu boş çerçeveler için ortak bir havuz tutulur. Havuz birden fazla sürecin kullanımına açıktır. Sürecin kendi çerçevelerinde yer yoksa ama havuzda varsa havuzdan çerçeve verilir. Bu, sayfa hatası maliyetini azaltır. Ancak havuzun izlenmesi ve yönetilmesi işletim sistemine ayrı bir yük getirir.

Hoca, uygulamanın hangi sayfalara ihtiyaç duyacağını önceden bildiği durumlarda bu yaklaşımların işe yaradığını, kitapta özellikle veritabanlarından söz edildiğini anlattı. Veritabanı işlemlerinde sürekli okuma-yazma yapılır ve tamponlama zaten vardır. Bu tür uygulamalar diske doğrudan erişebilir ve bunu sayfa değiştirme amacıyla da kullanabilir.

## 11. Çerçeve Tahsisi

Aradan sonra hoca konuyu bağladı. Şimdiye kadar bir sürece atanmış 3, 5 ya da 10 çerçeve üzerinde sayfaların nasıl değiştirileceği konuşuldu. Şimdi soru, çerçevelerin süreçlere nasıl atanacağıdır.

### 11.1 En Az Çerçeve Sayısı

Bir sürece en az, ihtiyacının alt sınırı kadar çerçeve verilmelidir. Bu sayının bir olamayacağı kesindir. Hoca kitaptaki örneği verdi: IBM 370'te SS MOVE komutunu çalıştırabilmek için 6 sayfa gerekir. Komutun kendisi 6 bayttır ve iki sayfaya yayılabilir. Hoca, gereken diğer sayfaların komutun nereden nereye işlem yapacağıyla ilgili olduğunu belirtti.

İşletim sistemi bu hesapta ayrı tutulur. İşletim sistemine ihtiyacı olan en yüksek miktar verilebilir. Diğer süreçler için iki temel yaklaşım ve bunların çeşitleri vardır: sabit tahsis ve önceliğe göre tahsis.

### 11.2 Eşit Tahsis

Eşit tahsiste (equal allocation) $n$ süreç ve $m$ boş çerçeve varsa her sürece eşit pay verilir. Slayttaki örnekte işletim sistemine ayrıldıktan sonra 100 çerçeve ve 5 süreç varsa her sürece 20 çerçeve verilir. Bir kısmı boş çerçeve havuzu olarak tutulabilir (ekrandan, 01:10:00). Hoca, eşitliğin her zaman adalet anlamına gelmediğini söyledi. Görünüşte mantıklı olan bu yaklaşım uygulamada açlığa ve kilitlenmeye yol açabilir.

### 11.3 Orantılı Tahsis

Orantılı tahsiste (proportional allocation) her sürece boyutuyla orantılı çerçeve verilir. Çoklu programlama derecesi ve süreç boyutları değiştikçe bu tahsis dinamik olarak güncellenir. Slayttaki tanımlar şunlardır (ekrandan, 01:10:00):

- $s_i$: $p_i$ sürecinin boyutu
- $S = \sum s_i$
- $m$: toplam çerçeve sayısı
- $a_i = \dfrac{s_i}{S} \times m$: $p_i$ sürecine verilen çerçeve sayısı

Slayttaki örnek: $m = 64$, $s_1 = 10$, $s_2 = 127$. Toplam ihtiyaç 137 çerçevedir, ama 64 çerçeve vardır. Slaytta hesap şöyle yapılmış:

$$a_1 = \frac{10}{137} \times 62 \approx 4, \qquad a_2 = \frac{127}{137} \times 62 \approx 57$$

Hoca burada 62 yazıldığını ama 64 olması gerektiğini, kitapta doğru hâlinin bulunduğunu söyledi. Belki işletim sistemine 2 çerçeve ayrılmış olabilir, ama işletim sistemine 2 çerçeve vermek pek mantıklı değildir. Ya $m$ 62 olmalı ya da hesaplar 64 ile yapılmalıdır. Olayın mantığı değişmez.

> **Ek bilgi (derste anlatılmadı):** 64 ile hesap $a_1 = \frac{10}{137}\times 64 \approx 4{,}67$ ve $a_2 = \frac{127}{137}\times 64 \approx 59{,}33$ verir. Yuvarlanınca 5 ve 59 çerçeve olur, toplamı 64'tür. 62 ile kesin değerler 4,53 ve 57,47'dir. Değerler python ile hesaplandı.

### 11.4 Önceliğe Göre Tahsis

Önceliğe göre tahsiste yüksek öncelikli süreçlere daha çok çerçeve verilir. Önce orantılı bir tahsis yapılır. Süreç sayfa hatası ürettiğinde önce kendi çerçeveleri arasında değiştirme yapılır. Bu çok yetersiz kalırsa kendisinden düşük öncelikli süreçlerin çerçevelerinden bazıları alınır. Hoca önce "page stealing" dedi, sonra düzeltti: kitapta bunun adı çerçeve çalma (frame stealing) olarak geçer.

## 12. Global ve Yerel Değiştirme, NUMA

Çerçeve çalma söz konusu olunca sayfa değiştirmenin global mi yerel mi yapılacağı sorusu ortaya çıkar (ekrandan, 01:15:00).

**Global değiştirme (global replacement):** Süreç değiştirilecek çerçeveyi yalnız kendi çerçevelerinden değil, bütün çerçeveler arasından, hatta önceliklere bakarak seçer. Bir süreç başka bir sürecin çerçevesini "ödünç" alabilir. Bu güzel görünebilir, ama alınan çerçevenin geri verilmesi, değiştirilmesi ve gerekirse diske yazılması ek maliyet getirir. Throughput açısından mantıklıdır: çoklu programlama derecesi artırılabilir, işlemci daha yoğun kullanılır, verim artar. Buna karşılık sürecin çalışma süresi (execution time) çok değişken olabilir. Slayta göre daha yüksek throughput sağladığı için daha yaygındır.

**Yerel değiştirme (local replacement):** Süreç yalnız kendisine atanmış çerçeveler arasından seçer. Başta 10 çerçeve atandıysa o 10 çerçeveyi kullanır. Sürecin 10 çeşit sayfası varsa bu yeter. 11. çeşit sayfa varsa sayfa hataları olur ve gecikme doğar. Bellek daha verimsiz kullanılabilir, ama süreç başına başarım daha tutarlıdır.

Hoca global değiştirmenin tehlikesini şöyle açıkladı. Önceliğiniz yüksek diye başka bir sürecin çerçevesini alırsınız. Onun çalışma süresi uzar, ona zarar verirsiniz. Bu ileride size de zarar verebilir. Çünkü bellek kullanımı kötüleşmeye başlayınca bir süre sonra CPU kullanımı da kötüleşir. Bunlar birbirini tetikler.

### 12.1 NUMA

Hoca, çok işlemcili (SMP) sistemlerde konuşulan tekdüze olmayan bellek erişimi (non-uniform memory access, NUMA) konusunu hatırlattı. Sistemde birden fazla işlemci ve bellek varsa her işlemcinin çalışacağı bellek bölgeleri gruplanır. Bu, bellek yönetimini kolaylaştırır. Solaris'te bunun için "lgroup" (yerellik grubu) adlı bir çözüm geliştirilmiştir. Çok sayıda bellek ve işlemciyi yönetmek kolay değildir.

## 13. Thrashing

Çoklu programlama istiyoruz, belleği talep üzerine sayfalama ile yönetiyoruz, çerçeveler alıyor ve gerekirse değiştiriyoruz. Ancak kullanılan stratejilerden, özellikle global değiştirmeden kaynaklanan bir yan etki ortaya çıkar.

Bir sürecin yeterli çerçevesi yoktur ve sayfa hataları artmaya başlar. Süreç kendisinden düşük öncelikli süreçlerin çerçevelerine "saldırmaya" başlar. Geçici olarak bir çerçeve elde eder ve kendi işini yapmaya çalışır. Diğer süreçler bundan etkilenir. Düşük öncelikli sürecin çerçevesini boşaltmak için sayfa dışarı alınır (page out). Kendine çerçeve almak için sayfa içeri alınır (page in). Bu sürekli tekrar eder. Sistem sürekli sayfa değiştirmeyle uğraşır, bellek kullanımı kötüleşir ve CPU kullanımı da düşer. Buna thrashing denir.

İşletim sistemi bu durumda yanlış bir sonuç çıkarır: "Bellek ve işlemci yeterince kullanılmıyor, o zaman süreç sayısını artırayım." Çoklu programlama derecesini artırmak için yeni süreçler ekler. Bellek yönetimi kısır döngüye girer.

### 13.1 CPU Kullanımı Grafiği

Slayttaki grafikte yatay eksende çoklu programlama derecesi, dikey eksende CPU kullanımı vardır. Derece arttıkça CPU kullanımı önce doğrusala yakın biçimde artar. Sonra artış yavaşlar ve bir noktadan sonra CPU kullanımı birden çöker. Hoca bunu artışı giderek yavaşlayan ve sonunda çöküşe giden başka sistemlere benzetti (nüfus artışı, borsa ve değerli maden fiyatları gibi). Çoklu programlama derecesi artırıldıkça CPU neredeyse hiç kullanılamaz hâle gelir ve sistem kilitlenmiş gibi olur. Bu, thrashing'in etkisidir.

> **Ders sonrası not:** Hoca bu durumu "tamamen bir deadlock" diye nitelendirdi. Thrashing'de süreçler kilitlenmede (deadlock) olduğu gibi birbirini sonsuza kadar beklemez. Sistem ilerler, ama zamanın çoğunu sayfa içeri ve dışarı almakla geçirir. Benzetme büyük olasılıkla "sistem kilitlenmiş gibi görünür" anlamında yapıldı.

### 13.2 Yarıda Kalan Blok Taşıma Örneği

Hoca, kitapta ayrıntılı anlatılan bir durumdan söz etti. Bir yerden başka bir yere blok veri taşıması yapılıyor olsun. Taşıma için bazı çerçeveler kullanılıyor. Ama bir sayfaya yer bulunamadığı için işlem yarıda kalıyor. Ayrıca kaynak ve hedef bölgeler örtüşüyor. Örneğin bir dizinin 1. ile 100. elemanları arasında taşıma yapılacak, ama yeni dizinin birinci elemanı eski dizinin 80. elemanının yerinden başlıyor. 1'i 80'e, 2'yi 81'e taşıdınız. İş yarıda kalırsa eski 80. ve sonraki elemanların bir kısmının üzerine yazılmış olur. Komut yeniden başlatıldığında bu veriler artık bozuktur. Bunu önlemek için değerleri yazmaçlarda geçici olarak saklayan donanım destekleri vardır.

## 14. Yerellik, Çalışma Kümesi ve Sayfa Hatası Frekansı

### 14.1 Yerellik Modeli

Slayt iki soru soruyordu (ekrandan, 01:20:00). Talep üzerine sayfalama neden çalışır? Yerellik modeli (locality model) sayesinde. Süreç bir yerellikten diğerine geçer ve yerellikler örtüşebilir. Thrashing neden olur? Yerelliklerin toplam boyutu toplam bellek boyutundan büyük olduğunda. Etkisi yerel ya da öncelikli sayfa değiştirmeyle sınırlanabilir.

Hoca, sayfa numaraları ile bellek adreslerinin zamana göre çizildiği bir grafikte bir sayfaya erişildikten sonra genellikle onun çevresindeki sayfalara erişildiğinin görüldüğünü anlattı. Sayfalar arasında bir ilişki vardır. Bunu bir cümlenin ögelerine benzetti: bir kelimenin önü ve arkası birlikte anlamlı bir bütün oluşturur.

### 14.2 Çalışma Kümesi

Bu gözlemden şu fikir çıkar: sayfalar çerçevelere tek tek değil, bir çalışma kümesi (working set) olarak aktarılsın ve çalışma kümesi belli aralıklarla güncellensin.

Çalışma kümesi penceresi $\Delta$ ile gösterilir. Sabit bir sayıdır. Örneğin 1000 komut içerecek kadar bir aralık seçilir ve bu 1000 komut örneğin 5 çerçeve kapsayacak büyüklükte olur.

- $\Delta$ çok küçük seçilirse yerellik yakalanamaz.
- $\Delta$ çok büyük seçilirse yerellik kaybolur, pencere birkaç yerelliği birden kapsar ve neredeyse globale döner.

Toplam çalışma kümesi boyutu $D$, kullanılabilir toplam çerçeve sayısı $m$'den büyükse thrashing olur. Uygun bir değer seçmek gerekir ve işletim sistemleri seçimi buna göre yapar.

Hoca slayttaki örneği anlattı. Süreç toplamda 1, 2, 3, 4, 5, 6 ve 7 numaralı sayfalara ihtiyaç duyar. Ama $t_1$ anına kadar 3 ve 4 ile işi yoktur, yalnız 1, 2, 5, 6 ve 7'yi kullanır. Bu yüzden $t_1$'e kadar bu beş sayfaya karşılık 5 çerçeve istenir. Daha sonra çalışma kümesi dinamik olarak değişir. Hoca bunu dersin başında FIFO'yu anlatırken söylediği şeyin yerel olan hâli diye bağladı.

### 14.3 Sayfa Hatası Frekansı

Çalışma kümesinin belli zaman aralıklarında sayfa hatası sayısı kimi zaman sabit kalır (vadiler), kimi zaman tepe yapar. Tepeler, bir yerellikten diğerine geçiş anlarıdır. Çalışma kümesi kararlı hâle gelince sayfa hataları ve dolayısıyla sayfa hatası frekansı azalır. Çalışma kümesi değişmeye başlayınca çerçeve sayısı değişir ve hata oranı artar.

Sayfa hatası frekansı (page-fault frequency, PFF) yaklaşımı, çalışma kümesi stratejisinden daha doğrudan bir yoldur. Kabul edilebilir bir hata oranı aralığı belirlenir ve yerel değiştirme kullanılır (ekrandan, 01:25:00):

- Gerçek oran üst sınırı aşarsa sürece çerçeve verilir.
- Gerçek oran alt sınırın altına düşerse süreçten çerçeve alınır.

Slayttaki grafikte yatay eksen çerçeve sayısı, dikey eksen sayfa hatası oranıdır. Eğri çerçeve sayısı arttıkça azalır. Üst sınırın üstünde "çerçeve sayısını artır", alt sınırın altında "çerçeve sayısını azalt" yazar. Hoca amacın hata frekansını ne aşırı artırmadan ne aşırı azaltmadan belli bir aralıkta tutmak olduğunu söyledi.

## 15. Bellek Eşlemeli Dosyalar

Hoca bellek eşlemeli dosyalar (memory-mapped files) konusunun sonraki bölümle ilgili olduğunu, üzerinde fazla durmaya gerek olmadığını söyledi. Bir dosyadan okuma yapmak, veriyi diskten ana belleğe getirmek demektir. Bir sayfanın çerçeveye aktarılması da bir okuma-yazma işidir. Bu işi iki kez yapmamak için bazı durumlarda dosyalar doğrudan belleğe eşlenir. Sanal bellek yönetimi saf biçimde kullanılmaz, sanal bellek doğrudan disk dosyası üzerinden yönetilir.

Süreçler arasında ortak paylaşılan dosyalar varsa, örneğin bir program diğeriyle süreçler arası iletişim ya da paylaşılan bellek (shared memory) yapacaksa, bellek eşlemeli dosyalar çok faydalı olur. Slaytta Windows API'deki paylaşılan bellek yaklaşımı da vardı. Hoca bunu geçti.

## 16. Çekirdek Bellek Tahsisi: Eş Sistemi ve Slab

Şimdiye kadar kullanıcı süreçlerine kaç çerçeve verileceği ve bu çerçevelerde nasıl değiştirme yapılacağı konuşuldu. Çekirdek belleğinin tahsisi biraz farklıdır. Çekirdeğe ayrılan bellek boş bellek havuzundan verilir. Çekirdek değişken boyutlarda bellek ister. Ayrıca bu belleğin fiziksel olarak sürekli (contiguous) olması gerekir. Örneğin bir aygıtla giriş-çıkış yapılırken okunan verinin bellekte kesintisiz durması gerekir.

### 16.1 Eş Sistemi

Eş sisteminde (buddy system) bellek 2'nin kuvvetleri boyutunda parçalara (chunk) ayrılır. İstek 4 birimle karşılanabiliyorsa sorun yoktur. Yetmiyorsa 8'e, 16'ya çıkılır. Uygun boyuta ulaşılana kadar parçalar bölünür ve çekirdeğin isteği karşılanır.

Slayttaki örnekte 256 KB'lık bir parça vardır ve çekirdek 21 KB istemektedir. Bu, parçanın boyutundan çok küçüktür. 256 KB önce 128 KB'lık sol ve sağ eşlere, sonra 64 KB'lık eşlere, sonra 32 KB'lık eşlere bölünür. Hoca bunu bir ağaçta aşağı inmeye benzetti. İstek 32 KB'lık parçaya yerleşir. Burada iç parçalanma vardır. İş bitince boş kalan eşler yeniden birleştirilir (coalescing). Eş sisteminin dezavantajı parçalanma, özellikle iç parçalanmadır.

### 16.2 Slab Tahsisçisi

İç parçalanmayı azaltmak için çekirdek tarafında alternatif bir strateji slab tahsisidir (ekrandan, 01:30:00). Slayttaki tanımlar:

- Slab, fiziksel olarak sürekli bir ya da daha fazla sayfadır.
- Önbellek (cache) bir ya da daha fazla slab'den oluşur.
- Her benzersiz çekirdek veri yapısı için bir önbellek vardır.
- Her önbellek nesnelerle (object) doldurulur. Nesneler o veri yapısının örnekleridir.
- Önbellek oluşturulunca nesneler `free` işaretlenir. Yapılar yerleştirilince nesneler `used` işaretlenir.
- Slab kullanılmış nesnelerle doluysa sonraki nesne boş bir slab'den verilir. Boş slab yoksa yeni slab ayrılır.
- Yararları: parçalanma olmaz, bellek istekleri hızlı karşılanır.

Hoca "slab" kelimesinin fayans gibi bir anlamı olduğunu, burada belli bir boyutta yer ayrıldığını söyledi. Slayttaki şekilde 3 KB'lık ve 7 KB'lık çekirdek nesneleri vardır. 2'nin kuvvetleri yerine, örneğin 3 KB'lık nesnelere yetecek kadar yer tutulur ve önbellekle ilişkilendirilir. Her nesne kendi boyutundaki slab içinde fiziksel olarak sürekli durur.

Hoca Linux'ta bunun yaklaşık 1,7 KB'lık bir yapı ile örneklendiğini söyledi. Yapıların boyutu sabittir. 1,7 KB içinde büyük olasılıkla ufak bir boş alan kalır, ama sabit uzunluk sağlanmış olur.

Slab'ler üç durumda olabilir: tamamen dolu (full), tamamen boş (empty) ya da kısmen dolu (partial). Bir istek geldiğinde slab tahsisçisi önce kısmen dolu slab'lerdeki boş nesneleri kullanır. Yoksa boş bir slab'den verir. O da yoksa yeni bir slab oluşturur.

Hoca, Linux 2.2'den sonra bu yaklaşımın SLOB ve SLUB gibi çeşitlerinin geliştirildiğini, bu adların artık bir anlam taşımadığını, bunların değişiklikler ve çeşitlemeler olduğunu söyledi.

## 17. Diğer Konular: Sayfa Boyutu, TLB Erişimi, Program Yapısı, G/Ç Kilitleme

### 17.1 Ön Sayfalama

Hoca ön sayfalamanın (prepaging) incelenebileceğini, çok önemli olmadığını söyledi.

### 17.2 Sayfa Boyutu

İşletim sistemi tasarımcısı, yaptığı tasarımın bütün işlemcilere ve modellere uyacağına karar vermek zorundadır. Bu kolay değildir. Sayfa boyutu seçiminde dikkate alınan konular:

- Parçalanma.
- Sayfa tablosunun boyutu. Sayfa sayısı artarsa tabloyu indekslemek için daha çok bit gerekir. Azalırsa daha az sayfa tutulur.
- Çözünürlük (resolution).
- G/Ç ek yükü. Takas yapıldıkça giriş-çıkış artar.
- Sayfa hatası sayısı.
- TLB boyutu ve etkinliği.
- 2'nin kuvvetleri biçiminde boyut değişimi.

### 17.3 TLB Erişimi

TLB, adres çevirisini hızlı yapan bir yapıydı. TLB erişimi (TLB reach), TLB'nin ne kadarlık bir bellek alanını kapsayabildiğini söyler:

$$\text{TLB erişimi} = \text{TLB girdi sayısı} \times \text{sayfa boyutu}$$

Hoca bunu TLB'nin hükmedebildiği alan diye tanımladı. TLB erişimini artırmak için sayfa boyutu büyütülebilir ya da farklı boyutlarda sayfalara izin verilebilir.

### 17.4 Program Yapısı

Slayttaki örnek şöyledir (ekrandan, 01:35:00). `int[128,128] data;` dizisinin her satırı bir sayfada saklanıyor. İki program da diziyi sıfırlar:

```text
Program 1
for (j = 0; j < 128; j++)
    for (i = 0; i < 128; i++)
        data[i,j] = 0;
128 x 128 = 16,384 page faults

Program 2
for (i = 0; i < 128; i++)
    for (j = 0; j < 128; j++)
        data[i,j] = 0;
128 page faults
```

Hoca C'de matrisin bellekte satır satır yerleştiğini hatırlattı. Program 1 önce birinci sütunu, sonra ikinci sütunu sıfırlar. Matriste örneğin 100 adresinden sonra 500 adresine, sonra 1000 adresine atlanır. Yatay ilerlemek (100'den 104'e, 108'e) yerine aşağı doğru inilir. Aşağı inmek farklı bir sayfaya geçmek, yani sayfa hatası ve çerçeve değişimi demektir. Program 2 ise bir satırı bitirmeden başka sayfaya geçmez. Hoca, böyle bir yanlış döngü sırasının bile deneylerde başarımı bu kadar kötüleştirdiğini vurguladı.

> **Ek bilgi (derste anlatılmadı):** Slayttaki 16.384 değeri, sürece bir satırı tutacak kadar az çerçeve verildiği varsayımına dayanır. Her atama başka bir satıra gittiği için her atama bir hata üretir: $128 \times 128 = 16.384$. Program 2'de her satır için yalnız ilk erişimde hata olur: 128.

### 17.5 G/Ç Kilitleme

Hoca, önceki bölümde konuşulan süreç takasının sorununu hatırlattı. Süreci dışarı almak (swap out) onu tümüyle durdurmak demektir. Süreç bir giriş-çıkış işlemi başlatmış ve tam o sırada dışarı alınmış olsun. G/Ç tamamlanıp veri belleğe yazılmak istendiğinde süreç yerinde yoktur. Aynı sorun sayfa dışarı alma (page out) için de geçerlidir. Dışarı alınan sayfa bir G/Ç işlemiyle ilgiliyse aynı durum ortaya çıkar. Bunu önlemek için G/Ç kilitleme (I/O interlock) kullanılır: G/Ç yapan sayfaya dokunulmaz.

## 18. İşletim Sistemi Örnekleri

Hoca son olarak işletim sistemi örneklerine değindi. Windows çalışma kümeleriyle çalışır. Hoca bunu Kaynak İzleyicisi'nde (Resource Monitor) gösterdi: her uygulamanın çalışma kümesinin kaç KB olduğu, ne kadar yer ayrıldığı ve önceliklere göre farklı çalışma kümeleri görülebilir. Diğer işletim sistemlerinde de benzer yapılar vardır. Sayfa değiştirme her durumda olur, ama çalışma kümesi uygulanarak yapılır. Solaris'te öncelikli sayfalama (priority paging) gibi yaklaşımlar kullanılmıştır.

## Örnek Sorular

**Soru 1** (ekrandan, 00:15:00): Slayttaki sayfa tablosunda sayfa 0 çerçeve 4'te, sayfa 2 çerçeve 6'da, sayfa 5 çerçeve 9'da, diğer sayfalar geçersizdir. Sayfa boyutu 500 ise dördüncü sayfadaki (E) bir adrese erişilince ne olur?

> **Çözüm (derste sözlü verildi):** Sayfa 4'ün biti `i` olduğu için sayfa hatası oluşur. İşletim sistemi bir çerçeve arar. Boş çerçeve yoksa sürecin kendi sayfalarından (A, C, F) ya da başka süreçlerin sayfalarından biri kurban seçilir. E diskten getirilir, tablo `v` yapılır ve komut yeniden başlatılır.

**Soru 2** (ekrandan, 00:30:00 ve 00:40:00): Referans dizisi 7,0,1,2,0,3,0,4,2,3,0,3,0,3,2,1,2,0,1,7,0,1 ve 3 çerçeve için FIFO, optimal ve LRU kaç sayfa hatası üretir?

> **Çözüm (derste verildi):** FIFO 15, optimal 9, LRU 12. FIFO'nun adım adım çerçeve durumları Bölüm 8.1'deki tablodadır. Üç değer python ile doğrulandı.

**Soru 3** (derste sözlü, 00:33:41): Aynı diziye tek çerçeve verilirse kaç sayfa hatası olur?

> **Çözüm (derste verildi):** Dizide 22 erişim vardır ve hiçbir sayfa art arda iki kez gelmez. Bu yüzden her erişim bir hata üretir: 22 sayfa hatası.

**Soru 4** (ekrandan, 00:45:00): 4 7 0 7 1 0 1 2 1 2 7 1 2 referans dizisinde LRU için yığın kullanılıyor. a noktasından (7'ye erişimden) önce yığın tepeden dibe 2, 1, 0, 7, 4'tür. 7'ye erişildikten sonra (b) yığın ne olur?

> **Çözüm (derste verildi):** 7 ortadan alınıp tepeye konur. Yığın tepeden dibe 7, 2, 1, 0, 4 olur.

**Soru 5** (ekrandan, 01:10:00): 64 boş çerçeve, $s_1 = 10$ ve $s_2 = 127$ boyutlu iki süreç için orantılı tahsis yapın.

> **Çözüm (derste kısmen verildi):** $a_i = \frac{s_i}{S}\times m$ ve $S = 137$. Slaytta 62 ile $a_1 \approx 4$, $a_2 \approx 57$ hesaplanmış. Hoca 64 kullanılması gerektiğini söyledi. 64 ile $a_1 \approx 4{,}67 \to 5$ ve $a_2 \approx 59{,}33 \to 59$ çıkar (python ile hesaplandı).

**Soru 6** (ekrandan, 01:35:00): `int[128,128] data;` dizisinin her satırı bir sayfadadır. Diziyi sütun sütun ve satır satır sıfırlayan iki program kaç sayfa hatası üretir?

> **Çözüm (derste verildi):** Sütun sütun dolaşan Program 1 için $128 \times 128 = 16.384$, satır satır dolaşan Program 2 için 128 sayfa hatası.

## Dersin Toparlaması

Bu derste Bölüm 9 tamamlandı. Sanal belleğin amacı, çoklu programlama derecesini artırmak için süreçlerin yalnız gereken sayfalarını bellekte tutmaktır. Talep üzerine sayfalamada bellekte olmayan sayfaya erişim sayfa hatası üretir. Sayfa hatasının servis süresi bellek erişiminden kat kat uzun olduğu için küçük bir hata oranı bile erişimi çok yavaşlatır. Bu yüzden yazınca kopyala, değişiklik biti ve sayfa tamponlama gibi iyileştirmeler önemlidir. Boş çerçeve yoksa bir kurban seçilir. FIFO, optimal ve LRU aynı referans dizisinde 15, 9 ve 12 hata üretti. LRU'nun maliyetini azaltmak için referans biti, ikinci şans ve geliştirilmiş ikinci şans algoritmaları kullanılır.

Dersin ikinci yarısında süreçlere kaç çerçeve verileceği (eşit, orantılı ve önceliğe göre tahsis) ve değiştirmenin global mi yerel mi yapılacağı tartışıldı. Global değiştirmenin yan etkisi olarak thrashing ortaya çıkar. Yerellik modeli, çalışma kümesi ve sayfa hatası frekansı bu sorunu sınırlamanın yollarıdır. Son olarak çekirdek bellek tahsisi için eş sistemi ve slab tahsisçisi, sayfa boyutu, TLB erişimi, program yapısının sayfa hatasına etkisi ve G/Ç kilitleme anlatıldı. Hoca, sonraki bölümlerin disk yönetimiyle ilgili olduğunu ve bu konuların ayrı bir derste işlendiğini söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
