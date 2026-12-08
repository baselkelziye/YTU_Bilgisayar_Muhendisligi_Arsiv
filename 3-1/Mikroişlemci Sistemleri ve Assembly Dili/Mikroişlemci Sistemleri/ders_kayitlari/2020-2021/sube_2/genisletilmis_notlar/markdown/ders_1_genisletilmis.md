# Ders 1 Genişletilmiş Notu: Mikroişlemcilerin Tarihsel Gelişimi ve 8086 Mimarisine Giriş

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Kapsamı
- 2. Bilgisayar Mimarilerinin Üç Çağı
- 3. Bir Mikroişlemciyi Değerlendirme Ölçütleri
- 4. Intel 4004'ten 8086'ya Mikroişlemciler
- 5. RISC ve CISC Mimarileri
- 6. Adres Ucu, Veri Ucu ve "Kaç Bitlik" Kavramı
- 7. 80286, 80386 ve 4 GB Sınırı
- 8. Temel Tanımlar
- 9. 8086'nın İç Yapısı ve Yazmaçları
- 10. Segment Yazmaçları ve Fiziksel Adres
- 11. Bayrak Yazmacı
- 12. Gerçek Mod ve Adresleme Modları
- 13. 8086'nın Uçlarına Giriş

## 1. Dersin Kapsamı

Mikroişlemci Sistemleri dersinin merkezinde Intel 8086 mikroişlemcisi vardır. Dönemin başında mikroişlemcilerin geçmişten bugüne gelişimi ve 8086'nın temel tanımları işlenir. Sonra 8086'nın başka entegrelerle birlikte kullanılmasına geçilir: giriş-çıkış entegresi, 8254 zamanlayıcı entegresi, kesme (interrupt) entegresi, ADC ve DAC entegreleri. Böylece tek bir işlemciden bir mikroişlemci *sistemi* kurmaya geçilir. Bu entegrelerle haberleşme assembly dilinde kodlanır.

Hoca, dersin assembly diline dayandığını özellikle vurguladı. Mikroişlemcinin iç yapısı doğrudan assembly ile programlandığı için sistem programlama dersinde görülen assembly komutlarını (MOV, ADD, SUB, JMP, PUSH, POP vb.) bilmek gerekir.

> **Hocanın vurgusu:** Assembly bilmeden bu derste çok zorlanılır; çoğu şeyi assembly ile kodlayacağız.

Bu ilk derste önce 8086'dan önceki işlemcilere hızlıca bakıldı, sonra 8086'nın iç yapısı ve uçları gibi bütün dönem boyunca kullanılacak temel bilgiler verildi.

## 2. Bilgisayar Mimarilerinin Üç Çağı

Bilgisayar mimarileri üç çağa ayrılır: mekanik çağ, elektriksel çağ ve elektronik çağ. Hoca, gelişmenin başta yavaş olduğunu, sona doğru üstel bir hızlanma yaşandığını belirtti.

### 2.1 Mekanik Çağ

Hesaplama için yapılmış ilk araçlar mekaniktir. En bilinen örnek Babillilere dayanan abaküstür. Abaküsten sonra uzun bir durgun dönem gelir; bunu Pascal'ın hesap makinesi (Pascaline) izler.

Pascal makinesi çarklarla çalışır. Sağdaki çark (birler basamağı) her 10 adımda bir döndüğünde arkadaki çark düzeneği soldaki çarkı otomatik olarak bir adım ilerletir. Yani elde mekanik olarak taşınır. Toplama yapmak için önce bir sayı çevrilir, sonra ikinci sayının birler basamağı kadar sağdaki çark, onlar basamağı kadar soldaki çark çevrilir; taşmalar kendiliğinden sol çarka aktarılır. Hoca bu tür mekanik hesap makinelerinin 1800'lü yıllara kadar kullanıldığını söyledi.

### 2.2 Elektriksel Çağ

1800'lerde programlamanın temelini oluşturan delikli kartlar kullanılmaya başlandı. Elektriksel çağ, Pascal tipi makinelerin elle değil elektrik motoruyla çalıştırılmasıyla başlar; bu makinelerde de delikli kartlar kullanıldı.

Slaytta bu çağın önemli bir olayı verildi (ekrandan, 00:35:00):

- 1896'da Hollerith, nüfus sayımlarında kullanılacak makineleri üretmek amacıyla Tabulating Machine firmasını kurdu.
- Bir takım firma birleşmeleri sonucunda firma International Business Machines Corporation (IBM Inc.) adını aldı.

> **Ders sonrası not:** Hoca IBM'in açılımını "International Business Management" diye söyledi; slaytta da yazdığı gibi doğrusu International Business Machines'tir.

Elektriksel çağın sonunda yine delikli kart kullanan Z3 makinesi gelir. Hoca Z3'ü modern bilgisayarın en yakın atalarından biri olarak tanıttı. Z3 röle tabanlıdır ve 5 Hz frekansla çalışır.

Burada hoca frekans ile zaman arasındaki ilişkiyi hatırlattı, çünkü ders boyunca frekans, milisaniye, nanosaniye gibi birimler sık kullanılacak: Periyot frekansın tersidir, $T = 1/f$.

> **Ders sonrası not:** Hoca Z3 için "saniyenin 12'de biri, saniyede 12 işlem" dedi. 5 Hz için doğrusu $T = 1/5 = 0{,}2$ s, yani saniyede 5 işlemdir.

### 2.3 Elektronik Çağ: Vakum Tüpleri

Elektronik çağ üç evrede incelenir: vakum tüpleri, transistörler ve entegre devreler. Vakum tüpü lambaya benzeyen bir elemandır. İlk vakum tüplü bilgisayarlarda tüpler yuvalara takılarak devre kurulur; yani programlama tamamen donanımsaldır.

İlk örneklerden biri Colossus'tur ve Enigma şifresinin çözülmesinde kullanılmıştır. Donanımsal programlamanın en büyük dezavantajı probleme özel olmasıdır: vakum tüpleriyle programlanan bir bilgisayar yalnız tek bir amaca yönelik iş yapabilir.

> **Ders sonrası not:** Hoca Colossus'u Alan Turing'e bağladı. Colossus büyük olasılıkla Tommy Flowers tarafından tasarlandı; Turing'in Enigma çalışması Bombe makinesiyle ilgilidir. Hoca bir yerde rölelerle vakum tüplerini aynı şey gibi andı; bunlar farklı elemanlardır (röle elektromekanik bir anahtar, vakum tüpü elektronik bir elemandır).

Sonra ENIAC geldi. Colossus'tan çok daha hızlıydı ama vakum tüpleri büyük olduğundan yaklaşık 17 bin tüp kullanılması 30 tonluk bir makineye ve çok büyük bir kablo karmaşasına yol açtı (hoca 800 km'lik kablodan söz etti). Saniyede 100 bin işlem yapıyordu. Hoca bunu frekansa çevirdi: saniyede 1000 işlem 1 kHz demektir, saniyede 100 bin işlem yaklaşık 100 kHz'lik bir bilgisayar demektir. Bu bugün için yavaştır ama o dönemde çok konuşulmuş bir başarıydı.

Slayttaki bilgiler (ekrandan, 00:40:00):

- ENIAC'ın programlanması kablo bağlantılarının değiştirilmesi ile yapılıyordu.
  - Programlanması pek çok işçinin birkaç günlük çabasını gerektiriyordu.
- Vakum tüplerinin kısa ömürleri dolayısıyla sık bakım gerektiriyordu.

Hoca, vakum tüplerinin sık sık patlamasıyla ilgili 1950-60'larda pek çok karikatür çıktığını, bakımın getirdiği yükün kazançtan fazla olduğunu anlattı.

### 2.4 Transistörler ve Entegre Devreler

İkinci evre transistör tabanlı evredir; ilk transistör 1947'de ortaya çıktı. Entegre (integrated) devre, içinde çok sayıda transistör bulunan yapıdır. Entegre devreler 1958'de başladı, 1960'larda sayısal entegre devrelere (digital integrated circuits) evrildi. Sayısal mimariye geçiş bilgisayarlar için önemlidir, çünkü sürekli (analog) bir yapıdan ayrık (discrete) bir yapıya geçmek gerekir.

1971'de Intel ilk mikroişlemciyi geliştirdi. Hoca, üçüncü evreyi (bugünkü CMOS tabanlı tasarımlar) ders kapsamında ele almayacaklarını söyledi.

## 3. Bir Mikroişlemciyi Değerlendirme Ölçütleri

Bir işlemcinin diğerinden daha iyi olduğunu söylemek için şu ölçütlere bakılır. Hoca bunları 4004 slaytının kenarına yazdı (ekrandan, 00:45:00):

1. Kaç bitlik olduğu
2. Adresleme kapasitesi
3. Register (yazmaç) sayısı
4. Komut adedi (komut seti, instruction set)
5. İşlem frekansı

Saniyede 50 bin ya da 100 bin işlem yapmak aslında ilk dördünden türeyen bir özelliktir, ama ayrı bir ölçüt olarak da yazıldı. Bütün mikroişlemciler bu beş ölçüte göre karşılaştırılabilir.

## 4. Intel 4004'ten 8086'ya Mikroişlemciler

### 4.1 Intel 4004

4004 ilk mikroişlemcidir. Slayttaki bilgiler (ekrandan, 00:45:00):

- İlk mikroişlemci Intel firmasının geliştirdiği 4004'tür.
  - 4 bitlik mikroişlemci
  - Adresleme kapasitesi: 4096 x 4 bit
  - Komut seti 45 komuttan oluşuyor
  - 30 gram ağırlığında
  - Saniyede 50000 işlem (30 ton ENIAC saniyede 100000 işlem)
  - Oyun ve küçük kontrol sistemlerinde kullanıldı
  - RTL (direnç-transistör lojiği ile tasarlanmış)
- Sonrasında daha yüksek frekanslı 4040 mikroişlemci geliştirildi.

Adresleme kapasitesinin 4096 olması, işlemcinin 4096 farklı bellek bloğunu seçebilmesi demektir; buradaki her blok 4 bitliktir.

Komut setinin 45 komut olması, işlemcinin 45 farklı işlem yapabilmesi demektir. MOV, ADD, SUB gibi her assembly komutu komut setinin bir elemanıdır. 45 çok az bir sayıdır. Örneğin komut setinde çarpma (MUL) komutu yoksa çarpma, çarpan kadar ardışık ADD ile yapılmak zorundadır. Bu nedenle komut seti ne kadar zenginse işlemci o kadar iyidir.

30 gram olması büyük bir yeniliktir: 30 tonluk ENIAC'tan 30 gramlık bir işlemciye geçilmiştir. 4004 saniyede 50 bin işlem yapıyordu; ENIAC 100 bin işlem yapsa da 30 ton ağırlığında olduğu için bu kıyas 4004'ün lehinedir. Hoca, eski el oyun aletlerinin ve bugün bile bazı basit saatlerin ve hesap makinelerinin 4004 kullandığını söyledi.

4004 transistör tabanlıdır ama tamamen transistörle değil, RTL (direnç-transistör lojiği) ile tasarlanmıştır.

### 4.2 Intel 8008

Intel 8008'i bundan sonra tanıttı. 4004 dört bitlikken 8008 sekiz bitliktir; bit sayısı iki katına çıkmıştır. 8 bit 1 byte'tır. 8008'in 16 KB'lık adresleme kapasitesi, her biri 1 byte olan yaklaşık 16 bin farklı bellek hücresini adresleyebildiği anlamına gelir. 4004'ün 4096 bloğuna göre dört kat artış vardır. Komut setine birkaç komut eklenmiştir. Böylece daha fazla bellek modülü ve 8 bitlik veri tutan modüllerle daha karmaşık bir mimari ortaya çıkmıştır.

> **Ders sonrası not:** Hoca 16 KB için "16 bin 112 gibi bir sayı" dedi; $16 \text{ KB} = 2^{14} = 16384$ byte'tır.

### 4.3 Intel 8080

Slayttaki bilgiler (ekrandan, 00:50:00):

- 1973 yılında Intel 8080 mikroişlemciyi tanıttı.
- İlk modern 8 bitlik mikroişlemci olarak kabul edilir.
- 8080
  - 64KB adresleme kapasitesi
  - 8008'e göre yaklaşık 10 kat daha hızlı
  - TTL (transistör-transistör lojiği ile tasarlanmış)

8008'den en büyük fark adresleme kapasitesinin 16 KB'tan 64 KB'a, yani dört katına çıkmasıdır. Hoca hız artışını RTL yerine TTL kullanılmasına bağladı ve tahtada RTL ile TTL'yi karşılaştırdı. 8080 için Intel lisans şartı koymadığından pek çok firma 8080 uyumlu işlemci üretti.

Hoca 8080'den sonra BASIC dilini destekleyen bir sistemden söz etti. BASIC (ve bugün internette hâlâ bulunabilen, mavi ekranda kod yazılan QBasic) assembly'ye yakın olsa da üst düzey bir dildir: kod assembly ile değil normal bir programlama diliyle yazılır, arka tarafta derlenerek makine diline çevrilir. <!-- BELİRSİZ: altyazıda "88 çift sıvır işlemcisi/entegresi" geçiyor; hangi ürün olduğu (büyük olasılıkla Altair 8800 gibi 8080 tabanlı bir sistem) anlaşılmıyor, slayt karesi yok. -->

### 4.4 Intel 8085

8085 1977'de çıktı. 8 bitliktir. Hoca, geliştirilmiş TTL yapısı sayesinde saniyede yaklaşık 769 bin işlem yapabildiğini söyledi. Saat üreteci konusuna dönemin sonlarında değinilecek.

<!-- BELİRSİZ: altyazıda "769 kHz'de çalışması yani saniyede 769-1230 işlem" geçiyor; slayt karesi yok. Büyük olasılıkla saniyede 769.230 işlem kastedildi (1,3 µs komut süresi). -->

Hoca transistör sayısının artışını tahtada bir grafikle anlattı: yatay eksende mimariler (ör. i3, i5), dikey eksende transistör sayısı vardır ve sayı sürekli artar. Hız artışı için transistör sayısı artırılır; ama işlemci kılıfına sığabilecek transistör sayısı sınırına gelinmiştir. Bu yüzden çekirdek sayısı artırılır ya da kılıf katmanlı hale getirilir; bu da ısınma sorununu getirir. Bu konular bilgisayar organizasyonu dersinde ayrıntılı görülecek. Bu aşamada bilinmesi gereken, transistör sayısının işlemci hızıyla doğrudan ilişkili olduğudur.

### 4.5 Intel 8086 ve 8088

Slayttaki bilgiler (ekrandan, 00:55:00):

- 1978 yılında 8086 ve bir yıl sonra 8088 mikroişlemciler tanıtıldı.
- 16 bitlik mikroişlemciler
- Komut yürütme süresi 400 ns (saniyede 2,5 milyon işlem)
- Adresleme kapasitesi 1MB
- 4 veya 6 byte'lık komut kuyruğu mevcut (sıradaki birkaç komutun birlikte okunması)
- Çarpma bölme gibi komutların sunulması
- Varyasyonları ile 20000'i bulan komut sayısı

400 ns'lik komut süresi saniyede $1 / (400 \times 10^{-9}) = 2{,}5$ milyon işlem eder.

Hoca slaytta 8086'nın "86"sını işaretleyip "x86" yazdı: bugün x86 diye anılan işlemci ailesinin adı buradan gelir. 80286, 80386 gibi sonraki işlemciler x86'nın ikinci, üçüncü sürümleri gibi adlandırılmıştır.

8086'nın en büyük yeniliği ilk 16 bitlik işlemci olmasıdır. Adresleme kapasitesi o güne kadar en çok 64 KB iken 8086 ile 1 MB'a çıkmıştır. Bir başka yenilik komut kuyruğudur: ardışık gönderilen komutlar sıraya girer ve önceden okunur. Hoca, 2,5 milyon işlem hızına kuyruğun da katkı yaptığını söyledi. Çarpma ve bölme komutları ve varyasyonlarıyla 20.000'i bulan komut sayısı da 8086'yı çok kullanılan bir işlemci yapmıştır.

## 5. RISC ve CISC Mimarileri

Hoca bu iki mimariye kısaca değindi; ayrıntıları sistem programlama ya da bilgisayar donanımı derslerinde görülecek. Tahtaya "RISC → 40-45 komut, MUL yok" diye not aldı (ekrandan, 01:00:00).

**RISC (Reduced Instruction Set Computer, azaltılmış komut seti):** Önceki işlemcilerin 45 civarındaki komut setleri bu türdendir.

- Avantajı: Komut sayısı az olduğu için komutları tutmak ve indekslemek için gereken bellek azdır. 40 komutu saklayacağınız yer ile 20.000 komutu saklayacağınız yer farklıdır. Bu yüzden bellek açısından verimlidir.
- Dezavantajı: Bir komut yoksa (ör. MUL) o işlem başka komutlarla (ardışık toplama) tasarlanmak zorundadır. Hedefe ulaşmak için yazılan program uzar, tasarım süresi artar.

**CISC (Complex Instruction Set Computer, karmaşık komut seti):** Binlerce komut vardır; işler tek satırda yapılabilir.

- Dezavantajı: Bu kadar komutu tutmak ve adreslemek için işlemcinin kendi içinde bir bellek bölgesi ayırması gerekir. Bu bölgeye kod segmenti (CS) denir ve komutlara kod segmenti ile komut göstergesi (IP) çiftiyle erişilir. Hoca tahtada "16 bit → CS : IP" yazdı (ekrandan, 01:00:00).

Slayttaki bilgiler (ekrandan, 01:00:00):

- 8086/8088 CISC (complex instruction set computers) mimarisindedir.
- Yazmaç sayısında artış söz konusu.
- 8086 ve 8088: 20 adet adres ucuna sahip
- 8086: 16 veri ucuna sahip
- 8088: 8 veri ucuna sahip

> **Ek bilgi (derste anlatılmadı):** Günümüzde RISC denince genellikle her komutun basit ve sabit uzunlukta olduğu, yükle/sakla (load/store) mimarisine dayanan tasarımlar kastedilir (ör. ARM, RISC-V). Buradaki "az komut" anlatımı bu farkın yalnız bir yönüdür.

## 6. Adres Ucu, Veri Ucu ve "Kaç Bitlik" Kavramı

Hoca bu dersin asıl amacının bu bölümdeki kavramların anlaşılması olduğunu söyledi.

> **Hocanın vurgusu:** Bu derste temel olarak şunu anlamanızı istiyorum: Bir mikroişlemcinin kaç bitlik olması ne demek, kaç adres ucu varsa ne kadar belleği adresleyebilirim.

### 6.1 Adres Ucu ve Kod Çözücü

Hoca adres ucunu mantık devreleri dersindeki kod çözücü (decoder) ile anlattı. Bir X entegresinin 3 adres ucu olsun ve bu uçlar bir kod çözücüye bağlansın. Kod çözücü $n$ girişte $2^n$ çıkıştan birini seçer; 3 giriş için $2^3 = 8$ çıkış vardır. Girişe en anlamlı bit (MSB) solda olacak şekilde 110₂ verilirse bu 6'ya karşılık gelir ve 6 numaralı çıkış 1 olur. Çıkışlara bellek blokları bağlanırsa, 6 numaralı çıkış o bellek bloğunu etkinleştirir ve ona yazma ya da ondan okuma yapılabilir.

> **Ders sonrası not:** Hoca anlatırken aynı bloğu bir yerde "001" girişiyle andı; 6 numaralı çıkışa karşılık gelen giriş 110₂'dir.

Aynı mantıkla 20 adres ucu $2^{20} = 1.048.576$, yani yaklaşık 1 milyon farklı çıkışı (bellek bloğunu) seçebilir. Hoca tahtada "$2^{20} = 1M$" yazdı (ekrandan, 01:00:00). 8086'nın adresleme kapasitesinin 1 MB olması buradan gelir: 20 adres ucu 1 milyon bloğu seçer ve her blok 1 byte (8 bit) olduğu için toplam 1 MB eder.

Hesap geriye de yapılabilir. 4004'ün adresleme kapasitesi 4096'dır. $2^{12} = 4096$ olduğuna göre 4004'ün 12 adres ucu vardır ve her bloğu 4 bittir. Hoca bu değerlerin ezberlenmesine gerek olmadığını, mantığın anlaşılması gerektiğini söyledi.

### 6.2 Bit Sayısı: Yazmaç Boyutu

Bir işlemcinin 4 bit, 8 bit ya da 16 bit olması, içindeki yazmaçların (register) boyutunu söyler. Hoca tahtada üç yazmaç çizdi: 8086 (16 bit, 15'ten 0'a), 8008 (8 bit, 7'den 0'a) ve 4004 (4 bit) (ekrandan, 01:05:00). 16 bitlik işlemci 16 biti tek seferde bir yazmaçta saklayabilir; 8 bitlik işlemci 8 biti saklayabilir.

Hoca bunu ondalık toplamayla anlattı. Tek basamaklı bir sistem $1 + 5 = 6$ işlemini tek seferde yapar. Ama 99 gibi iki basamaklı sayıları toplamak için önce birler basamağını toplayıp, sonra eldeyi onlar basamağına ekleyerek ilerlemesi gerekir. İki basamak tutabilen bir sistem ise iki basamağı aynı anda toplar. Yazmaç büyüdükçe tek seferde işlenebilen sayının büyüklüğü artar.

- 16 bitlik yazmacın bütün bitleri 1 ise değer $2^{16} - 1 = 65535$'tir; 0–65535 aralığı tek seferde işlenir.
- 8 bitlik yazmaç 0–255 aralığını ($2^8 = 256$ farklı değer) tutar.
- 4 bitlik yazmaç 0–15 aralığını ($2^4 = 16$ farklı değer) tutar.

> **Ders sonrası not:** Hoca aralıkları "0 ile 256", "0 ile 16" diye söyledi; $2^n$ farklı değer vardır ama en büyük değer $2^n - 1$'dir (255, 15).

### 6.3 Veri Ucu

8086'nın 16 veri ucu vardır. Bu, 16 bitlik bir yazmacın tek çevrimde (cycle) tamamen doldurulabilmesi demektir: yazılacak sayının her biti bir veri ucundan aynı anda gelir. Yalnız 8 veri ucu olsaydı önce 8 bit, sonra kalan 8 bit gönderilir, yani iki çevrim gerekirdi; hangi yarının önce yazılacağı sorusu little-endian/big-endian kavramıyla ilgilidir. 16 bitlik yazmaç ve 16 veri ucu birlikte yüksek verim sağlar: tek çevrimde bütün veri yazılır ya da okunur.

8088'de ise 8 veri ucu ve 16 bitlik yazmaç vardır. Bu çok verimli değildir, çünkü bir yazmaç iki çevrimde dolar. Bu nedenle 8086 daha çok kullanılmıştır.

Hoca şematik gösterimi netleştirdi: Bir 8086 kutusundan hem adres hem veri uçları çıkar. Adres ucu derken dışarıdaki bellekte kaç bloğun adreslenebileceğinden, veri ucu derken bellekten gelen verinin uçlarından bahsedilir.

- Adres ucu sayısı → kaç bellek bloğu adreslenebilir (bellek boyutu).
- Veri ucu sayısı → tek çevrimde kaç bit alınabilir.

### 6.4 Örnek: Kendi Tasarladığımız X İşlemcisi

Hoca kavramları kendi tasarladığı bir X işlemcisiyle örnekledi.

**Verilen:** X işlemcisi 8 bitliktir (içindeki yazmaçlar 8 bit). Kılıfından 4 veri ucu ve 10 adres ucu çıkar. Yanında her hücresi 8 bit (1 byte) olan bir bellek bloğu vardır.

**Veri yolu:** Yazmaç 8 bit ama 4 veri ucu var. Bellekteki 1 byte'lık bir hücreyi 8 bitlik yazmaca okumak için önce 4 bit alınıp yazılır, sonra kalan 4 bit alınıp yazılır. Yani okuma 2 çevrim sürer. 8 veri ucu olsaydı her bit bir uçtan gelir, okuma tek çevrimde biterdi.

**Adres yolu:** 10 adres ucu $2^{10} = 1024$ farklı bellek hücresi adresler.

### 6.5 8086 ve 8088'in Karşılaştırması

Slayttaki karşılaştırma (ekrandan, 01:20:00):

| İşlemci | Veri yolu | Register | Adres yolu |
|---|---|---|---|
| 8086 (1978) | 16 bit | 16 bit | 20 bit |
| 8088 (1979) | 8 bit | 16 bit | 20 bit |
| 80286 (1982) | 16 bit | 16 bit | 24 bit |
| 80386 (1985) | 32 bit | 32 bit | 32 bit |

Hoca 8086 satırının üstüne "16 bit register → 2 byte" ve "20 bit adres → $2^{20}$ → 1M" yazdı. 16 bitlik yazmaç 2 byte'lık veriyi tutar; 16 bitlik veri yolu bu 2 byte'ın tek çevrimde alınmasını sağlar; 20 bitlik adres yolu yaklaşık 1 milyon bellek gözünün adreslenmesini sağlar. 80286'nın 24 bitlik adres yolu $2^{24}$ = 16 MB, 80386'nın 32 bitlik adres yolu $2^{32}$ = 4 GB adresler.

**Soru:** Slaytta 8086 ile 8088'in veri yolları karıştırılmamış mı?
**Cevap:** Hayır. 8086'da 16 bit, 8088'de 8 bit veri yolu vardır. Bu yüzden 8088 bugün pek tercih edilmez; sonraki işlemciler de 8086'dan türetilmiştir. 8088'in özel amaçları olabilir: 16 bitlik veri aktarımı gerekmiyorsa 8 bitlik veri yolu yeterlidir. Ayrıca veri yolu fiziksel bir yoldur; artırıldıkça işlemcinin bacak sayısı ve kılıfı büyür. 8088'de büyük olasılıkla daha küçük bir tasarım istenmiştir.

> **Ders sonrası not:** Hoca 1 MB, 16 MB ve 4 GB kapasiteleri bir yerde "megabit, gigabit" diye söyledi; her bellek gözü 1 byte olduğundan doğrusu megabyte ve gigabyte'tır.

## 7. 80286, 80386 ve 4 GB Sınırı

Slayttaki bilgiler (ekrandan, 01:05:00 ve 01:15:00):

- 1983 yılında 80286 tanıtıldı.
- 16MB adresleme kapasitesine sahip.
- Komutlar 8086'ya benzer şekilde olmakla birlikte 16MB hafıza için komutlarda güncelleme var.
- Saat frekansı 8MHz → saniyede 4 milyon işlem.
- 1986 yılında 80386 sunuldu.
- 32 bit adres yolu, 32 bit veri yolu.
- 4GB adresleme kapasitesi.

> **Ders sonrası not:** Slaytlarda 80286 için hem 1983 hem 1982, 80386 için hem 1986 hem 1985 yılı geçiyor. Büyük olasılıkla doğru tanıtım yılları 80286 için 1982, 80386 için 1985'tir.

Hoca 80386 slaytına "$2^{32} \to 4$ GB" yazdı. 32 adres ucu $2^{32}$ bellek bloğu adresler; her blok 1 byte olduğundan 4 GB'lık bellek adreslenir. 80386'nın 32 veri ucu da olduğu için her yazmaç 32 bitlik veriyle tek çevrimde doldurulabilir.

Hoca bunu günlük hayattan bir örnekle bağladı: 32 bitlik Windows kurulursa 4 GB'ın üstündeki RAM adreslenemez. 8 GB RAM'in tamamını kullanmak için 64 bitlik bir işlemci (ve 64 bitlik sistem) gerekir. Pentium 4'ten beri 64 bitlik işlemciler vardır, ama 32 bitlik Windows kurulursa sistem işlemciyi 32 bitlik gibi görür ve en çok 4 GB adresler.

## 8. Temel Tanımlar

Hoca mantık devreleri, assembly ve bilgisayar donanımından bilinen terimleri hızlıca hatırlattı.

- **CPU:** İçinde aritmetik-lojik birim (ALU) ve kontrol birimi bulunur; yazmaçlar da CPU içindeki bellek birimleridir. 4, 8, 16 bitlik işlemci derken yazmaçların boyutu kastedilir.
- **Mikroişlemci ve mikrodenetleyici:** Sık karıştırılır. Hocanın tanımına göre mikrodenetleyici belirli bir iş için programlanan bir yapıdır; mikroişlemci programlanabilen ve farklı işlerde kullanılabilen bir yapıdır.
- **SoC (System on Chip):** Bir yonganın içindeki sistemi, yani mikroişlemcinin çevre birimleriyle birlikte oluşturduğu yapıyı ifade eder.
- **Von Neumann ve Harvard mimarileri:** Von Neumann mimarisinde bellek bloğu ve işlemci birimi aradaki ortak yollarla bağlanır. Harvard mimarisinde bunlar ayrı ayrı yollarla bağlanır.
- **CISC, RISC, EPIC:** CISC ve RISC'ten bahsedildi; EPIC bunların üstünde bir modeldir ve derste ele alınmayacak.
- **Little-endian ve big-endian:** 1234H gibi bir sayı bellekte saklanırken önce 34'ün mü yoksa 12'nin mi yazılacağını belirleyen düzendir. İleride ayrıntılı görülecek.
- **Veri yolu (data bus):** Yazmaçlara dışarıdan (bellek ya da giriş-çıkış biriminden) tek çevrimde kaç bitin paralel olarak alınabileceğini belirleyen yollar.
- **Adres yolu (address bus):** Kaç bellek biriminin adreslenebileceğini belirleyen yol.
- **Kontrol yolu (control bus):** Veri ve adres yollarının kontrolünü sağlayan yol.
- **Akümülatör:** İşlemlerin üzerinden yapıldığı özel yazmaç; assembly'de sıkça karşılaşılır.

> **Ek bilgi (derste anlatılmadı):** Yaygın tanımda mikrodenetleyiciyi ayıran şey, işlemci çekirdeğiyle birlikte bellek (RAM/ROM) ve giriş-çıkış birimlerinin aynı yonga üzerinde bulunmasıdır; bu yüzden gömülü kontrol uygulamalarında tek başına kullanılabilir. Mikroişlemci ise belleği ve çevre birimlerini dışarıdan bağlamayı gerektirir.

## 9. 8086'nın İç Yapısı ve Yazmaçları

### 9.1 Blok Şema

Slaytta 8086'nın iç yapısı blok şema olarak verildi (ekrandan, 01:25:00). Şema iki birime ayrılır:

- **EU (Execution Unit, yürütme birimi)**
  - Genel amaçlı yazmaçlar: AH/AL, BH/BL, CH/CL, DH/DL
  - SP, BP, DI, SI
  - Geçici yazmaçlar (Temporary Registers)
  - ALU
  - Bayraklar (Flags)
  - EU kontrol birimi
- **BIU (Bus Interface Unit, yol arabirim birimi)**
  - Toplama birimi (SUMMATION), 20 bitlik adres yolu (Address Bus 20 bits)
  - Veri yolu (Data Bus)
  - Segment yazmaçları: CS, DS, SS, ES ve IP
  - İç iletişim yazmaçları (Internal Communications Registers)
  - 6 elemanlı komut kuyruğu (Instruction Queue: 1–6)
  - Yol kontrolü (Bus Control) ve dışarıya giden 8086 yolu

EU ile BIU birbirine iç bir yolla bağlıdır; komut kuyruğu EU kontrol birimini besler.

### 9.2 Genel Amaçlı Yazmaçlar

8086 16 bitlik bir işlemcidir; yazmaçları 16 bittir. Dört genel amaçlı yazmaç vardır: A, B, C, D. 16 bitlik halleri AX, BX, CX, DX diye yazılır.

8086'nın güzel bir özelliği, 8 bitlik işlem yapılacaksa yazmaçların yarılarının ayrı kullanılabilmesidir. Örneğin 2 (0010) ile 3'ü (0011) ya da 128 ile 5'i toplamak için 16 bitin tamamına gerek yoktur. Hoca tahtada 128'in ikilik karşılığını 10000000 diye yazdı ve 8 bitlik yazmaca doğrudan atama yapılabileceğini gösterdi (ekrandan, 01:25:00):

```asm
MOV AL, 128d
```

Böylece AX'in üst yarısıyla uğraşmadan yalnız AL kullanılır.

Dört yazmacın her birinin özel kullanım alanları vardır:

- **AX (akümülatör):** 16 bitlik akümülatör; AH ve AL 8 bitlik akümülatörlerdir. Aritmetik ve lojik işlemlerde, genel olarak akümülatör anlamı taşıyan bütün işlemlerde AX, AH, AL kullanılır.
- **BX (taban yazmacı, base register):** Genel amaçlı olarak da kullanılır ama asıl olarak dizi şeklindeki verilere erişimde kullanılır. Örneğin 12, 3, 4, 5, 6 gibi bir sayı dizisi tek bir yazmaca sığmaz; elemanlara bir indisle erişmek gerekir ve taban yazmacı bunun için kullanılır.
- **CX (sayaç, counter):** Tekrarlı işlemlerde (for döngüsü gibi) sayaç olarak kullanılır ve döngüde azaltılır. Slayttaki bilgiler (ekrandan, 01:30:00):
  - CX: 16 bitlik genel amaçlı yazmaç
  - CL, CH: 8 bitlik genel amaçlı yazmaçlar
  - Tekrarlı işlemlerde tekrar sayısını saklar (CX)
  - Öteleme ve kaydırma işlemlerinde tekrar sayısını saklar (CL)
- **DX (veri yazmacı, data register):** Dışarıdan, bellekten ya da giriş-çıkış biriminden alınan veriler genelde DX'te saklanır. Port işlemlerinde port numarası da DX'te tutulabilir.

**Soru:** Sistem programlama dersinde satır içi (inline) assembly yazarken AH ve AL'yi ayrı kullanmamıştık. Neden?
**Cevap:** Kullanmak zorunda değilsiniz; doğrudan AX'e de atama yapabilirsiniz. Gerekmeyen yerde ayrı kullanmanın bir anlamı yoktur.

Hoca, bazı kaynaklarda görülen EAX gibi yazmaçların 32 bitlik işlemcilere ait olduğunu, 16 bitlik AX'in yanına bir genişletme eklenerek 32 bit kullanıldığını ve 8086'da bulunmadığını belirtti.

> **Ders sonrası not:** Hoca EAX'in 80386'larda ve 80286'larda bulunduğunu söyledi; 32 bitlik EAX büyük olasılıkla yalnız 80386 ve sonrasında vardır, 80286'nın yazmaçları 16 bittir.

### 9.3 Diğer Yazmaçlar

Genel amaçlı yazmaçların dışında CISC mimarisinden doğan başka yazmaçlar da vardır:

- **SP (Stack Pointer, yığın göstergesi):** Yığın son giren ilk çıkar (LIFO) mantığıyla çalışır. Hoca bunu bir çuvala benzetti: çuvala bir şeyler atılır ve en son atılan ilk alınır. Yığın segmentinde yapılan işlemlerde adresleme SP ile yapılır; yığına yazıldıkça ve okundukça SP azalır ya da artar.
- **BP (Base Pointer, taban göstergesi):** Bu da yığınla ilgilidir. BP'ye bir taban değeri konur ve bu taban değiştirilerek yığın üzerinde işlem yapılır; BP ile SP birlikte kullanılabilir.
- **SI ve DI (Source Index, Destination Index):** Dizi komutlarında kaynak ve hedef indisi olarak kullanılır. Dizinin bellekte nereden başlayıp nereye kadar gittiğini SI, hedef noktasını DI belirtir.
- **Segment yazmaçları:** CS (kod), DS (veri), SS (yığın), ES (ek segment).
- **IP (Instruction Pointer, komut göstergesi):** Bir sonra çalışacak komutu belirler.
- **Bayrak yazmacı (flags).**

Hoca, bunların hepsinin yazmaç olduğunu ama işlemlerin asıl olarak genel amaçlı yazmaçlar üzerinden yapılacağını söyledi. Komut kuyruğu ise programlama sırasında doğrudan programlanan bir kısım değildir.

## 10. Segment Yazmaçları ve Fiziksel Adres

### 10.1 Segment ve Ofset Mantığı

Segmentli mimaride bellek bloklara ayrılır. Segment yazmacı hangi bloğun kullanılacağını (bloğun başını), ofset yazmacı ise o bloğun içinde hangi adrese gidileceğini belirler. Hoca tahtada iki blok çizdi: DS'ye 1 ya da 2 yazılarak hangi bloğun seçileceği belirlenir, SI ise seçilen bloğun içinde aşağı doğru ne kadar inileceğini söyler (ekrandan, 01:35:00).

Bu yüzden bir adres segment:ofset çifti olarak yazılır, örneğin DS:SI ya da daha sık kullanılacak olan CS:IP. CS:IP, kod segmentindeki bir sonraki komutu gösterir; bir JMP komutuyla başka bir kod segmentine geçilip oradaki IP'deki komut çalıştırılabilir.

Slayttaki bilgiler (ekrandan, 01:35:00):

- CS: Kod segment, IP ile kullanılır
- DS: Data segment, BX, SI, DI ile kullanılır
- ES: Extra segment, DS gibi
- SS: Stack segment, BP ve SP ile kullanılır
- DS=1230H, SI=0045H ikilisi ile erişilen fiziki adres: 12300H + 0045H = 12345H

### 10.2 Fiziksel Adres Hesabı

Fiziksel adres şu formülle bulunur:

$$\text{Fiziksel adres} = \text{Segment} \times 10\text{H} + \text{Ofset}$$

**Örnek 1 (ekrandan, 01:35:00):** DS = 1230H, SI = 0045H.

- Segment 10H ile çarpılır (onaltılık tabanda bir basamak sola kaydırılır): 1230H × 10H = 12300H.
- Ofset eklenir: 12300H + 0045H = 12345H.
- Sonuç: 12345H adresine erişilir.

Hoca bunu bellekte alt alta dizilmiş segmentlerle görselleştirdi: 1220H, 1230H, 1240H gibi segment başlangıçları düşünülürse, DS = 1230H ile ilgili segment seçilir, SI ile segmentin içinde ne kadar aşağı inileceği belirlenir.

**Örnek 2 (derste sözlü, 01:41:58):** Segment değeri 1000H, ofset değeri 2000H.

- 1000H × 10H = 10000H
- 10000H + 2000H = 12000H
- Yani 10000H'den başlayan segmentin içinde 2000H aşağı inilmiş olur.

Aynı kural diğer segmentler için de geçerlidir: program belleğine CS × 10H + IP ile, yığına SS × 10H + SP (ya da BP) ile, veriye DS ile birlikte BX, SI, DI kullanılarak erişilir. ES de DS gibi kullanılabilir.

### 10.3 Bir Segment Neden 64 KB'tır?

Hoca derste bu soruyu sordu (bkz. Örnek Sorular). Cevap: Segment yazmaçları 16 bittir. 16 bit ile $2^{16} = 65536$ farklı adres gösterilebilir; her adres 1 byte olduğundan bir segment 64 KB'lık alan gösterir.

12300H gibi 20 bitlik bir değer 16 bitlik segment yazmacına sığmaz. Bu yüzden segment yazmacında 1230H tutulur ve fiziksel adres hesaplanırken 10H ile çarpılır. Bir segmentin içinde ofset 0'dan 65535'e (FFFFH) kadar gider; nereye gidileceğini ofset yazmacı (ör. BX) belirler.

> **Ders sonrası not:** Hoca segment aralığını "0 ile 64536" diye söyledi; 16 bitlik ofsetin aralığı 0–65535'tir.

## 11. Bayrak Yazmacı

Bayrakların kontrolü, mikroişlemcide program yazarken mutlaka yapılması gereken bir şeydir. Hoca iki örnek verdi: Bir düğmeye basılınca atlama (jump) yapılmak isteniyorsa, düğmeye basılması bir bayrağı tetikler ve atlama o bayrağa göre yapılır. Bir porttan sıcaklık okunup belli bir değerin altına inince klimanın çalıştırılması isteniyorsa, karşılaştırma sonucu işaret bayrağını tetikler ve işlemcinin ilgili çıkışı buna göre aktif ya da pasif yapılır.

Bayraklar:

- **CF (Carry Flag, elde bayrağı):** İşaretsiz toplama ya da çıkarmada taşma olursa 1 olur.
- **PF (Parity Flag, eşlik bayrağı):** İşlem sonucundaki 1'lerin sayısı çiftse 1, tekse 0 olur. Hoca 4 bitlik bir sonuçla örnek verdi: iki tane 1 varsa PF = 1. Bit kontrolünde ya da karşıya gönderilen verinin bozulup bozulmadığını anlamakta kullanılabilir.
- **AF (Auxiliary Carry Flag, yardımcı elde bayrağı):** 4 bitlik kısımların (nibble) toplama ya da çıkarma sonucundaki eldeyi tutar. CF gibi 8 ya da 16 bitlik işlemin değil, yalnız nibble'ın eldesidir.
- **ZF (Zero Flag, sıfır bayrağı):** İşlem sonucu sıfırsa 1 olur. Çok kullanılacak.
- **SF (Sign Flag, işaret bayrağı):** Sonuç negatifse 1 olur.
- **TF (Trap Flag):** Hoca kesmelerle birlikte kullanılacağını söyledi.
- **IF (Interrupt Enable Flag):** Sistem çalışırken kesmelere izin verilip verilmeyeceğini belirler.
- **DF (Direction Flag, yön bayrağı):** Dizi işlemlerinde verinin yukarıdan aşağıya mı aşağıdan yukarıya mı işleneceğini belirler; derste pek kullanılmayacak.
- **OF (Overflow Flag, taşma bayrağı):** İşaretli işlemlerde taşmayı gösterir.

> **Ders sonrası not:** Hoca TF için "bir kesme geldi mi gelmedi mi kontrolü" dedi; 8086'da TF büyük olasılıkla tek adım (single-step) çalışmayı açar, her komuttan sonra bir kesme üretilir. Hoca OF için "8 bitin değil 16 bitin üstündeki taşmaları" dedi; OF hem 8 hem 16 bitlik işaretli işlemlerde, sonucun işaretli aralığa sığmadığını gösterir.

## 12. Gerçek Mod ve Adresleme Modları

### 12.1 Gerçek Mod (Real Mode)

Derste 8086 gerçek modda kullanılacak. Gerçek modda adresleme birebirdir: 20 adres ucuyla 1 MB'lık bellek doğrudan adreslenir. Hoca, başka modlarda aynı uçlarla daha fazla belleğin farklı bir yapıyla adreslenebildiğini, ama derste fiziksel adreslemenin kullanılacağını söyledi.

> **Ders sonrası not:** Hoca 8086'da "virtual mode ve real mode" bulunduğunu söyledi. 8086'nın yalnız gerçek modu vardır; korumalı mod 80286 ile, sanal 8086 modu 80386 ile gelmiştir.

### 12.2 Adresleme Modları

Hoca adresleme modlarını, sistem programlamadan bilindiği için hızlıca geçti.

**Yazmaç adresleme (register addressing):** En basit modudur; iki yazmaç arasında MOV ile veri aktarılır. İlk işlenen hedef (destination), ikinci işlenen kaynaktır (source).

```asm
MOV BX, AX
```

Yazmaçların boyutları aynı olmalıdır: 8 bitlik bir yazmaç ile 16 bitlik bir yazmaç arasında doğrudan MOV yapılamaz. Bir yazmacın bazı bitleri temizlenmek (maskelenmek) istenirse AND komutu kullanılır.

**Anlık adresleme (immediate addressing):** Yazmaca doğrudan bir sayı atanır. Sayı onaltılık, ondalık ya da ikilik olabilir; karakter de yazılabilir ve onun ASCII kodu atanır. Hoca, laboratuvarda kullanılacak Proteus'ta slayttaki onaltılık sayının başına 0 konması gerektiğini, bu 0'ın değer açısından anlam taşımadığını söyledi. Örnekte 12 bitlik bir sayının CX'e, 8 bitlik bir sayının bir 8 bitlik yazmaca atandığı gösterildi.

**Doğrudan adresleme (direct addressing):** Köşeli parantez içindeki adresteki bilgi yazmaca alınır. Aşağıdaki komut DS segmentinde 1234H ofsetindeki bilgiyi BX'e alır:

```asm
MOV BX, [1234H]
```

**Yazmaç dolaylı adresleme (register indirect addressing):** Bir yazmacın içindeki sayı adres olarak kullanılır ve o adresteki veri alınır. Hocanın örneği (derste sözlü, 01:46:07):

- DS = 0100H; 10H ile çarpılınca 01000H olur.
- BX = 1000H.
- Fiziksel adres: 01000H + 1000H = 02000H.
- 2000H sayısı değil, 02000H adresindeki veri AX'e yazılır.

AX 16 bit olduğu için bellekten ardışık iki byte okunur: başlangıç adresindeki byte ve bir sonraki adresteki byte otomatik olarak sırayla alınır.

<!-- BELİRSİZ: hoca "ilk 12'yi yazdık, sonra 34'ü üst şeyine" dedi; slaytta hangi byte'ın hangi adreste durduğu gösteriliyordu, ama bu ana ait kare yok. -->

**Taban-indis adresleme (base-index addressing):** Yazmaç dolaylı adreslemenin aynısıdır, yalnız tabana bir indis yazmacı (SI ya da DI) eklenir. İndis artırılıp azaltılarak bir adres bloğu dinamik olarak taranabilir. İndis yerine doğrudan sayısal bir yer değiştirme (displacement) de verilebilir; bu, farklı indisli adresleme türleri doğurur.

**Program belleği adresleme:** Veri belleğinde yapılan adreslemenin benzeri program belleğinde de yapılır. JMP komutuyla CS:IP ile gösterilen koda atlanabilir ya da CALL ile o kod çağrılabilir.

**Yığın adresleme:** PUSH ve POP komutları kullanılır; SS ve SP birlikte kullanılır. PUSH yığına bir word (16 bit, 2 byte) yazar, POP bir word çeker. Bu yüzden her işlemde SP 2 azalır ya da 2 artar. Hoca, slayttaki grafiğin 32 bitlik bir işlemciden alındığını, yalnız 16 bitlik kısmın ilgili olduğunu, E ile başlayan yazmaçlara dikkat edilmemesini söyledi. 1234H gibi bir değer yığına yazılırken byte'ların sırası little-endian/big-endian konusu olarak ilgili haftalarda işlenecek.

> **Ders sonrası not:** Hoca `POP BL` için hata çıkacağını, `PUSH BL`'nin ise başına sıfır eklenerek kabul edilebileceğini söyledi. 8086'da PUSH ve POP yalnız 16 bitlik işlenen alır; büyük olasılıkla `PUSH BL` de geçersizdir.

## 13. 8086'nın Uçlarına Giriş

8086 40 pinli, yani 40 bacaklı bir entegredir. 16 veri ucu ve 20 adres ucu vardır. Bunlar ayrı ayrı çıkarılsaydı yalnız bu ikisi 36 bacak tutardı ve kılıf büyürdü. Tasarımcılar bunun yerine adres ve veri yollarını ortak kullanmıştır.

Ortak kullanım bir sorun doğurur: Önce adres gönderilir; bu adresin tutulması gerekir ki ilgili belleğin etkinleştirme (enable) ucu aktif kalsın ve sonra aynı uçlardan veri gönderilebilsin. Bu nedenle bir **latch (tutucu devre)** mekanizması kurulur:

1. İşlemci adresi (hangi bellek gözünün seçileceğini) ortak uçlardan gönderir.
2. Latch entegresi bu adresi tutar; ilgili bellek etkin kalır.
3. Aynı uçlardan veri gönderilir ve okuma ya da yazma yapılır.

Veri 16 bit olduğu için ortak kullanım 0–15 numaralı uçlardadır; 16, 17, 18, 19 numaralı uçlar yalnız adrese aittir. Bunların dışında mikroişlemciyi kontrol eden başka uçlar da vardır. Adres ve veri yolunun nasıl birleştirildiği, latch'in nasıl seçildiği ve diğer kontrol uçları sonraki derslerde ayrıntılı işlenecek.

> **Ek bilgi (derste anlatılmadı):** 8086'da bu ortak uçlar AD0–AD15 diye adlandırılır. Adresin latch'e ne zaman alınacağını ALE (Address Latch Enable) ucu bildirir. A16–A19 uçları da adres dışındaki zamanlarda durum (status) bilgisi taşır.

**Soru:** Bir işlemcide $2^{64}$ çok büyük bir sayı olmuyor mu?
**Cevap:** Evet, çok büyük. 64 adresleme bacağı olan bir işlemci $2^{64}$ bellek gözü adresleyebilir, ama hocanın bildiği böyle bir işlemci yok. 32 adresleme bacağı $2^{32}$ ile 4 GB'lık bir alanı adresler. 33 bacak 8 GB, 34 bacak 16 GB adresler; her ek bacak kapasiteyi iki katına çıkarır.

## Örnek Sorular

**Soru 1 (derste sözlü, 01:39:49):** Data segment gibi herhangi bir segment neden 64 KB'lık bir alan gösterir?

> **Çözüm (derste verildi):** Segment yazmaçları 16 bittir. $2^{16} = 65536$ farklı adres gösterilebilir ve her adres 1 byte olduğundan bir segment 64 KB'lık alan gösterir. Ofset 0000H–FFFFH arasında değişir.

**Soru 2 (ekrandan, 01:35:00):** DS = 1230H, SI = 0045H ikilisi ile erişilen fiziksel adres nedir?

> **Çözüm (derste verildi):** $1230\text{H} \times 10\text{H} = 12300\text{H}$; $12300\text{H} + 0045\text{H} = 12345\text{H}$.

**Soru 3 (derste sözlü, 01:41:58):** Segment değeri 1000H, ofset değeri 2000H ise erişilen fiziksel adres nedir?

> **Çözüm (derste verildi):** $1000\text{H} \times 10\text{H} + 2000\text{H} = 10000\text{H} + 2000\text{H} = 12000\text{H}$.

**Soru 4 (derste sözlü, 01:01:18):** 4004'ün adresleme kapasitesi 4096 ise kaç adres ucu vardır?

> **Çözüm (derste verildi):** $2^{12} = 4096$ olduğundan 12 adres ucu vardır.

**Soru 5 (derste sözlü, 01:10:45):** Kendi tasarladığımız X işlemcisi 8 bitlik, 4 veri ucu ve 10 adres ucu olsun. Bellekteki her hücre 1 byte ise bir hücreyi yazmaca okumak kaç çevrim sürer ve kaç hücre adreslenebilir?

> **Çözüm (derste verildi):** 8 bitlik veri 4 veri ucundan iki parça halinde gelir, okuma 2 çevrim sürer (8 veri ucu olsaydı 1 çevrim). 10 adres ucu $2^{10} = 1024$ hücre adresler.

**Soru 6 (derste sözlü, 01:46:07):** DS = 0100H ve BX = 1000H iken yazmaç dolaylı adreslemeyle AX'e hangi adresteki veri yüklenir?

> **Çözüm (derste verildi):** $0100\text{H} \times 10\text{H} + 1000\text{H} = 01000\text{H} + 1000\text{H} = 02000\text{H}$. AX 16 bit olduğu için 02000H ve 02001H adreslerindeki iki byte okunur.

**Soru 7 (derste sözlü, 01:56:04):** Adres ucu sayısı 32'den 33'e, 34'e çıkarsa adreslenebilen bellek ne olur?

> **Çözüm (derste verildi):** $2^{32}$ = 4 GB, $2^{33}$ = 8 GB, $2^{34}$ = 16 GB. Her ek adres ucu kapasiteyi iki katına çıkarır.

## Dersin Toparlaması

Bu derste bilgisayarların mekanik, elektriksel ve elektronik çağlardan geçerek bugüne nasıl geldiği, Intel'in 4004'ünden 80386'ya kadar mikroişlemcilerin gelişimi incelendi. İşlemcileri karşılaştırmak için beş ölçüt kullanıldı: bit sayısı, adresleme kapasitesi, yazmaç sayısı, komut sayısı ve işlem frekansı. Dersin ana fikri şudur: "n bitlik işlemci" yazmaç boyutunu anlatır; $n$ adres ucu $2^n$ bellek gözü adresler; veri ucu sayısı ise bir çevrimde kaç bit aktarılacağını belirler. 8086 bu açıdan 16 bit yazmaç, 16 bit veri yolu ve 20 bit adres yolu ile 1 MB'lık belleği adresleyen bir CISC işlemcidir.

Ardından 8086'nın iç yapısı (EU ve BIU), genel amaçlı ve özel amaçlı yazmaçları, segment:ofset ile fiziksel adres hesabı, bayraklar ve adresleme modları gözden geçirildi. Ders, adres ve veri uçlarının ortak kullanıldığı ve adresin latch ile tutulduğu 40 bacaklı yapıya giriş yapılarak bitirildi. Hoca, uçların nasıl birleştirildiğinin ve latch'in kullanımının sonraki derslerde ayrıntılı işleneceğini söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
