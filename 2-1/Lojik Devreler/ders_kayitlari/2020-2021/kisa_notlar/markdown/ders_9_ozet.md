# Ders 9 Çalışma Özeti: Ardışıl Devre Temelleri, Durum Diyagramları ve Sonlu Durum Makineleri

## Genel Konular

- Kombinezonsal devreden ardışıl devreye geçiş
  - Kombinezonsal devrede $t$ anındaki çıkış yalnız $t$ anındaki girişlerden üretilir; bellek yoktur.
  - Ardışıl (sequential) devrede bir hafıza yapısı bulunur. Çıkış, girişlerle birlikte önceki durum bilgisine de bağlıdır.
  - Genel yapı: girişleri işleyen kombinezonsal kısım + durum bilgisini tutan hafıza kısmı. Hafızadaki o anki durum geri beslenerek girişlerle birlikte işlenir.
  - Birkaç bitlik durum flip-flop ve saklayıcılarda, çok sayıda bit ise RAM/ROM/PROM gibi bellek birimlerinde tutulur.
- Mealy ve Moore makineleri (ekrandan, 00:10:00 ve 00:15:00)
  - Mealy makinesi: çıkış $z(t) = f(x(t), d(t))$, yani hem o anki girişe hem o anki duruma bağlıdır. Sonraki durum $d(t+1) = f(x(t), d(t))$.
  - Moore makinesi: çıkış $z(t) = f(d(t))$, yalnız duruma bağlıdır. Sonraki durum yine $d(t+1) = f(x(t), d(t))$. Yapıda iki kombinezonsal blok vardır: biri sonraki durumu, öteki çıkışı üretir.
  - Hangisinin seçileceği problemin tipine bağlıdır; ayırt edici soru "çıkış nereden besleniyor?" sorusudur.
- Asenkron ve senkron ardışıl devreler (ekrandan, 00:20:00 ve 00:25:00)
  - Asenkron devrede senkronlama işareti yoktur. Girişteki değişiklik, yalnız kapıların gecikmesi kadar sonra çıkışa yansır. Gecikmeler büyürse zamanlama hataları ve istenmeyen durumlar oluşabilir.
  - Senkron devrede bir saat (clock) işareti vardır. Giriş, saat darbesinin geldiği andaki değeriyle alınır; aradaki değişimler dikkate alınmaz. Bütün katmanların bir saat periyodu içinde işini bitirmesi beklenir.
  - Saat frekansı, girişin değişme hızından büyük seçilir; aksi halde girişteki bazı değişiklikler algılanmayabilir.
- Saat işareti ve tetikleme türleri (ekrandan, 00:30:00)
  - İdeal saat anlık darbelerdir; pratikte kare dalga kullanılır.
  - Kenar tetikleme: yükselen kenar (0'dan 1'e) ya da düşen kenar (1'den 0'a).
  - Düzey tetikleme: pozitif (yüksek) düzey ya da negatif (düşük) düzey.
- Durumlar, durum diyagramı ve durum tablosu (ekrandan, 00:35:00 ve 00:40:00)
  - Durum, ardışıl devrenin kendisine atanan işi yapabilmek için bulunabileceği konumlardan biridir.
  - Durum diyagramında düğümler durumları, oklar geçişleri gösterir. Ok üzerinde "giriş/çıkış" çifti yazılır (ör. $1/0$).
  - Durum tablosunda şimdiki durum, (giriş), sonraki durum ve çıkış sütunları bulunur.
  - Durumu saklamak için gereken bit sayısı $\lceil \log_2(\text{durum sayısı}) \rceil$'dir.
  - Aksi söylenmedikçe diyagramdaki geçişlerin saatin aktif kenarında olduğu (devrenin senkron olduğu) kabul edilir; saat diyagramda gösterilmez.
- Sonlu durum makineleri (Finite State Machine) ve şifre çözücü örnekleri (ekrandan, 00:45:00–01:10:00)
  - Tanım: çıkışı elde etmek için belli sayıda geçmiş bilgisine ihtiyaç duyan ardışıl devre uygulaması.
  - Örnek 1: arka arkaya $1,1,1,0$ geldiğinde çıkışı 1 yapan bir girişli bir çıkışlı devre.
  - Örnek 2: $0,1,1,0,1,0$ dizisini algılayan, bulduğunda çıkışı 1 yapıp kilitlenen devre; durum diyagramı ve durum tablosu.
- Ardışıl devrelerin standart tasarım birimleri (ekrandan, 01:30:00 ve 01:35:00)
  - Kombinezonsal kısım: lojik kapılar, PLA, PAL.
  - Hafıza kısmı: flip-floplar (1 bit), tutucular (latches, 1 bit), saklayıcılar (registers), sayıcılar (counters), RAM, ROM, PROM, EPROM, EEPROM, CAM ve programlanabilir ardışıl diziler (PSA).
- Saat işaretinin parametreleri ve zamanlama (ekrandan, 01:40:00 ve 01:45:00)
  - Periyot $T$, darbe süresi $t_d$, boşluk süresi $t_b$ ve darbe/boşluk oranı $t_d/t_b$; genlik (5 V, 12 V vb.).
  - Yerleşme zamanı (setup time, $t_y$), tutma zamanı (hold time, $t_t$ ya da $t_h$) ve geçiş gecikmesi (transition delay; $t_{dLH}$, $t_{dHL}$).
- Flip-floplara giriş (ekrandan, 01:45:00)
  - Flip-flop 1 bitlik saklama birimidir; saat girişi, veri girişi (D ya da T; JK ve SR'de iki giriş) ve birbirinin tümleyeni olan $Q$, $\overline{Q}$ çıkışları vardır.
  - Set (birle) ve reset (sıfırla) uçları çıkışı girişten bağımsız olarak 1 ya da 0 yapar.

## Hocanın Özellikle Vurguladığı Kısımlar

- Mealy ile Moore arasındaki tek temel fark çıkışın nereden beslendiğidir.
  - Çıkış yalnız durumlardan geliyorsa Moore, durumlar ve o anki girişten geliyorsa Mealy makinesidir.
- Problem iyi tanımlanmalıdır.
  - Sayıcı son duruma gelince başa mı dönecek, durup kalacak mı? Şifre çözülünce devre kilitlenecek mi, yeniden şifre mi bekleyecek? Bu kararlar durum sayısını, dolayısıyla gereken bit sayısını değiştirir.
- Durum diyagramında her düğümden girişin bütün kombinasyonları için bir çıkış oku bulunmalıdır.
  - Bir girişli devrede her durumdan hem 0 hem 1 için geçiş tanımlanır; iki bitlik girişte 00, 01, 10, 11 için dört geçiş tanımlanır. Böylece devre hiçbir durumda takılı kalmaz.
- Sonlu durum makinesinde desen bozulduğunda her zaman başa dönülmez.
  - Gelen son bitler desenin bir başlangıcıyla örtüşüyorsa o duruma geri dönülür (ör. $0,1,1,0,1$ sonrası 1 gelirse "$0,1,1$ gelmiş" durumuna dönülür).
- Senkron devrelerde giriş, saat kenarından belli bir süre önce yerleşmiş ve belli bir süre sonrasına kadar sabit kalmış olmalıdır (setup ve hold).
- Ders kitabındaki $0,1,1,0,1,0$ diyagramında son geçişin çıkışı yanlış (0) çizilmiştir; dizi tamamlandığında çıkış 1 olmalıdır.

## Kısa Tekrar Notları

- Kombinezonsal: çıkış = f(giriş). Ardışıl: çıkış = f(giriş, durum).
- Mealy: $z(t) = f(x(t), d(t))$. Moore: $z(t) = f(d(t))$. İkisinde de $d(t+1) = f(x(t), d(t))$.
- Asenkron: saat yok, gecikmeye bağlı, zamanlama hatasına açık. Senkron: saat var, giriş saat kenarında alınır.
- Saat frekansı > girişin değişme hızı.
- Tetikleme: yükselen kenar, düşen kenar, pozitif düzey, negatif düzey.
- Sembol: kenar tetiklemede saat girişinde üçgen; düşen kenarda üçgenin önünde yuvarlak; düzey tetiklemede üçgen yok; negatif düzeyde yuvarlak var.
- Bit sayısı $= \lceil \log_2 N \rceil$: 4 durum → 2 bit, 5–8 durum → 3 bit, 9–16 durum → 4 bit.
- Ok etiketi: giriş/çıkış.
- Sonlu durum makinesi: çıkış için belli sayıda geçmiş bilgisi gerekir; şifre çözücüler tipik örnektir.
- Saklayıcı türleri: paralel/paralel, paralel/seri, seri/seri, seri/paralel.
- Sayıcı türleri: yukarı/aşağı, halka, modülo, ripple.
- PROM programlanabilir ROM, EPROM silinebilir (erasable), EEPROM elektrikle silinebilir, CAM içerik adreslenebilir bellek.
- $t_y$ (setup), $t_t$ (hold), geçiş gecikmesi $t_{dLH}$ ve $t_{dHL}$; en büyük gecikme devrenin karakteristiğini belirler.
- Flip-flop: D ve T tek girişli, JK ve SR iki girişli; $Q$ ve $\overline{Q}$ çıkışları; set/reset uçları.

## Detaylı Açıklamalar

- **Ardışıl devrenin genel yapısı.** Girişler bir kombinezonsal devrede işlenir. Bu devrenin ürettiği "bir sonraki durum" bilgisi hafıza bloğunda saklanır. Hafızadaki o anki durum da yeniden kombinezonsal devreye giriş olarak verilir. Girişlerin ve durumların sayısı arttıkça hem kombinezonsal kısım hem hafıza karmaşıklaşır. Ardışıl devrelerde olaylar dizisi işlenir: sonuca ulaşmak için işler belli bir sırayla yapılır.

- **Mealy ve Moore yapıları (ekrandan, 00:15:00).** Mealy yapısında tek bir kombinezonsal blok hem $x(t)$'yi hem $d(t)$'yi alır; çıkışı $z(t)$'yi ve hafızaya giden $d(t+1)$'i üretir. Moore yapısında birinci kombinezonsal blok $x(t)$ ile hafızadan gelen $d(t)$'yi işleyip $d(t+1)$'i üretir; ikinci kombinezonsal blok yalnız hafızadaki $d(t)$'den çıkışı $z(t)$'yi üretir. Moore makinesinde çıkışın o anki girişten haberi yoktur.

- **Asenkron devrede gecikme (ekrandan, 00:20:00).** $x(t)$ değiştiğinde değişim devredeki katmanlardan (ör. toplayıcılar) sırayla geçer ve $z(t)$'de ancak bir gecikme süresi sonra görülür. Bu yöntem hızlıdır ama gecikmeler beklenenden uzarsa çıkış yanlış zamanda oluşur. Hoca çözümü bir orkestraya benzetti: bütün elemanların bir ritimle çalışması, yani ortak bir saat işareti gerekir.

- **Senkron devrede örnekleme (ekrandan, 00:25:00).** Saatin yükselen kenarlarında $x(t)$'nin o anki değeri alınır ve çıkış bir gecikme ile oluşur. Kenarlar arasındaki ara değişimler alınmaz. Bu nedenle saatin değişme sıklığı girişin değişme sıklığından büyük seçilir; yoksa iki kenar arasında olup biten bir giriş değişimi hiç görülmez.

- **Durum kavramı ve sayıcı örneği (ekrandan, 00:35:00).** 0'dan 7'ye sayan bir devrede 8 durum vardır. 5 durumuna gelebilmek için önce 4 durumunda olmak gerekir. Devre 7'den sonra 0'a dönebilir ya da 7'de kendi üzerinde kalabilir; bu problem tanımına bağlıdır. 8 durum 3 bitle ($A$, $B$, $C$) saklanır. Hoca, tek sayılarda çıkışı lojik 1 yapan bir sayıcının durum tablosunu kurdu: şimdiki durum 000 iken sonraki durum 001, 001 iken 010 ve bu şekilde 111'e kadar. <!-- BELİRSİZ: Çıkışın şimdiki duruma mı sonraki duruma mı göre yazıldığı tahtada görülemedi; bir öğrencinin uyarısıyla düzeltme yapıldı, son hali altyazıdan net değil. -->

- **Bit sayısı.** $\log_2 8 = 3$, yani 8 durum 3 bitle tutulur. $\log_2 9$ ve $\log_2 10$ 3'ten biraz büyüktür; tavan fonksiyonu 4 bit verir. 16 duruma kadar 4 bit yeterlidir.

- **Durum diyagramı gösterimi (ekrandan, 00:40:00).** $d_n$ düğümünden $d_{n+1}$ düğümüne giden okun üzerinde $1/0$ yazıyorsa, "giriş 1 geldiğinde çıkış 0 olur ve $d_{n+1}$'e geçilir" demektir. Bir düğüm kendi üzerine dönen bir okla aynı durumda kalabilir.

- **Örnek 1: $1,1,1,0$ şifresi (ekrandan, 00:45:00).** Zaman soldan sağa akar: önce 1, sonra 1, sonra 1, en son 0 gelir.
  - $d_0$ (bir 1 bekleniyor): 0 gelirse $d_0$'da kal ($0/0$); 1 gelirse $d_1$ ($1/0$).
  - $d_1$ (bir 1 gelmiş): 1 gelirse $d_2$ ($1/0$); 0 gelirse desen bozulur, $d_0$ ($0/0$).
  - $d_2$ (iki 1 gelmiş): 1 gelirse $d_3$ ($1/0$). 0 gelirse $d_0$'a dönülür ($0/0$; bu geçiş derste ayrıca söylenmedi, ajan tarafından eklendi ve doğrulandı).
  - $d_3$ (üç 1 gelmiş, 0 bekleniyor): 0 gelirse çıkış 1 ($0/1$) ve $d_0$'a dönülür; 1 gelirse $d_3$'te kalınır ($1/0$), çünkü son üç bit yine 1'dir.
  - 4 durum 2 bitle (00, 01, 10, 11) saklanır. Şifre bir kez görüldükten sonra çıkışın 1'de kilitlenmesi isteniyorsa beşinci bir durum ($d_4$) eklenir; bu durumda $\lceil \log_2 5 \rceil = 3$ bit gerekir.

- **Örnek 2: $0,1,1,0,1,0$ şifresi (ekrandan, 01:00:00 ve 01:10:00).** Durum adları gelmiş olan desen parçasını gösterir. Durum diyagramı:

  | Durum | Anlamı | Giriş 0 | Giriş 1 |
  |---|---|---|---|
  | 0 | ilk 0 bekleniyor | 1, çıkış 0 | 0, çıkış 0 |
  | 1 | "0" gelmiş | 1, çıkış 0 | 2, çıkış 0 |
  | 2 | "01" gelmiş | 1, çıkış 0 | 3, çıkış 0 |
  | 3 | "011" gelmiş | 4, çıkış 0 | 0, çıkış 0 |
  | 4 | "0110" gelmiş | 1, çıkış 0 | 5, çıkış 0 |
  | 5 | "01101" gelmiş | 6, çıkış 1 | 3, çıkış 0 |
  | 6 | şifre çözüldü (kilit) | 6, çıkış 1 | 6, çıkış 1 |

  - 7 durum $\lceil \log_2 7 \rceil = 3$ bitle ($d_2 d_1 d_0$) saklanır. Durum tablosunun sütunları: durum etiketi, durum $d_2 d_1 d_0$, giriş, sonraki durum $d_2^+ d_1^+ d_0^+$, çıkış.
  - Derste tablonun ilk satırları (000 ve 001) ile son satırları (110) tahtaya yazıldı; aradaki satırlar yukarıdaki diyagramdan aynı yolla doldurulur.

- **Standart tasarım birimleri (ekrandan, 01:30:00).** Flip-floplar yan yana konularak $n$ bitlik saklama birimleri kurulur; örneğin şifre devresindeki 7 durum 3 flip-flopla tutulur. Tutucular da 1 bitliktir; flip-flopların tasarımı tutuculara dayanır ve yalın bir tutucu iki NAND ya da iki NOR kapısıyla kurulabilir. Saklayıcılar (8, 16, 32, 64 bit) yan yana dizilmiş flip-flop kümeleridir ve veri giriş-çıkış biçimine göre dört tiptir. Sayıcılar her saat çevriminde çıkışı belli bir sırayla değiştirir (ör. 4 bitlik sayıcı 0'dan 15'e). Çok sayıda durum bilgisi gerektiğinde RAM, ROM, PROM, EPROM, EEPROM ve CAM kullanılır. PSA, PLA'ya benzer; farkı bilgiyi tutan flip-flop ve saklayıcıların da yapıda bulunmasıdır.

- **Kenar ve düzey tetiklemenin sembolleri (ekrandan, 01:35:00).** Saat girişinde üçgen varsa eleman kenar tetiklemelidir (yükselen kenar). Üçgenin önünde bir yuvarlak (değil işareti) varsa düşen kenarda tetiklenir. Üçgen yoksa eleman düzey tetiklemelidir; yuvarlak varsa negatif düzeyde tetiklenir.

- **Zamanlama parametreleri (ekrandan, 01:40:00 ve 01:45:00).** Saat işaretinin 1 olduğu kısım darbe ($t_d$), 0 olduğu kısım boşluktur ($t_b$). İdealde darbe sıfıra yakın, boşluk geniştir; darbe/boşluk oranı uygulamaya göre değişir. Girişin saat kenarından $t_y$ (yerleşme, setup) kadar önce yerleşmiş, $t_t$ (tutma, hold) kadar sonrasına kadar korunmuş olması gerekir. Saat kenarından sonra çıkışın değişmesine kadar geçen süre geçiş gecikmesidir; 0→1 ve 1→0 geçişleri için farklı olabilir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
