# Ders 3 Çalışma Özeti

## Genel Konular

- Dersin tarihi 20 Aralık 2022 Salı. Ders Zoom üzerinden, ekran paylaşımıyla yapıldı.
  - Asıl ders yaklaşık 00:18'de başlar. 01:09-01:19 arası teneffüstür.
  - Slaytlar Silberschatz, *Operating System Concepts* (9. baskı) 8. bölüm: ana bellek (main memory). Dersin sonunda 9. bölüme (sanal bellek) kısa bir giriş yapıldı.
- Duyurular: bir sonraki hafta ikinci ara sınav yapılacağı ve kapsamının 8. bölüm dahil önceki konular olduğu söylendi.
- Ana bellek yönetiminin temeli
  - İşlemci yalnız yazmaçlara ve ana belleğe doğrudan erişir. Bellek erişimi çok saat çevrimi sürer (stall); önbellek bu farkı kapatır.
  - Taban ve sınır yazmaçlarıyla (base and limit registers) donanım düzeyinde bellek koruması.
- Adres bağlama (address binding)
  - Derleme, yükleme ve çalışma zamanında bağlama; sembolik, yeniden yerleştirilebilir (relocatable) ve mutlak (absolute) adresler.
- Mantıksal (logical) ve fiziksel (physical) adres; bellek yönetim birimi (MMU) ve yeniden yerleştirme yazmacı (relocation register).
- Statik ve dinamik bağlama (static/dynamic linking), stub ve paylaşılan kütüphaneler (shared libraries, DLL).
- Takas (swapping)
  - Takasın bağlam değiştirme süresine etkisi; veri tabanı uygulamalarında çift tamponlama sorunu; mobil sistemlerde takasın yerine kullanılan yöntemler.
- Bitişik bellek ayırma (contiguous allocation)
  - Değişken bölümler, delikler (hole); first fit, best fit, worst fit, next fit.
  - Dış ve iç parçalanma (external/internal fragmentation), %50 kuralı, sıkıştırma (compaction) ve sorunları.
- Bölümleme (segmentation)
  - Kullanıcının program görünümü; `<segment numarası, ofset>` biçimli mantıksal adres, segment tablosu, STBR ve STLR.
- Sayfalama (paging)
  - Çerçeve (frame) ve sayfa (page); sayfa tablosu; adres çevirme örnekleri; sayfa boyutu seçimi; boş çerçeve listesi.
  - TLB ve etkin erişim süresi (effective access time, EAT).
  - Valid-invalid bitiyle koruma; paylaşılan sayfalar (shared pages) ve yeniden girilebilir (reentrant) kod.
- Sayfa tablosu yapıları
  - Hiyerarşik (çok seviyeli) sayfalama, karma (hashed) sayfa tablosu, ters (inverted) sayfa tablosu.
- Örnek mimariler: Intel IA-32 (bölümleme + sayfalama), x86-64 ve ARM.
- Sanal belleğe giriş: talep üzerine sayfalama (demand paging) fikri ve sayfa değiştirme algoritmalarına (FIFO, optimal, LRU) ilk bakış.

## Hocanın Özellikle Vurguladığı Kısımlar

- **Bellek koruması işletim sisteminin garantisidir.**
  - Bir süreç başka bir sürecin, bir kullanıcı da başka bir kullanıcının adres uzayına izinsiz erişememelidir. Base ve limit kontrolü bunun en basit donanım desteğidir.
- **Kullanıcı programı hiçbir zaman fiziksel adresi görmez.**
  - Program mantıksal adreslerle çalışır; mantıksal adresi fiziksel adrese MMU çevirir.
- **Takas pahalıdır, günümüzde ancak bellek çok daraldığında kullanılır.**
  - Disk, bellekten ve işlemciden çok yavaştır. Takas, bağlam değiştirme süresine saniyeler ekleyebilir.
  - Flash belleğin yazma ömrü sınırlı olduğu için mobil sistemler genelde takas yapmaz.
- **Sıkıştırma pratik değildir.**
  - Bütün süreçleri durdurmayı, yeniden yerleştirme yazmaçlarını güncellemeyi gerektirir ve süren G/Ç işlemlerini bozabilir.
- **Sayfalama dış parçalanmayı yok eder, iç parçalanma kalır.**
  - Sayfa boyutu küçülürse iç parçalanma azalır ama sayfa tablosu büyür. Bu bir optimizasyon problemidir.
- **Paylaşılan kod yeniden girilebilir olmalıdır.**
  - Global ve statik değişken kullanmamak, modüler yazmak gerekir; aksi halde bir sürecin verisi başka sürece geçer.
- **"Demand paging" kavramını unutmayın.**
  - Sayfalamada bile bir sürecin bütün sayfaları bellektedir. Sanal bellek, kullanılmayan sayfaları diskte tutarak bu sınırı kaldırır.

## Kısa Tekrar Notları

- İşlemcinin doğrudan erişebildiği bellekler: yazmaçlar ve ana bellek. Yazmaç erişimi bir saat çevrimi, bellek erişimi çok çevrim.
- `ADD AX, 8` işlemci içinde hızlı biter; bellekteki işlenenleri getirip sonucu belleğe yazan bir komut birden çok bellek erişimi ister (ekrandan, 00:25:00).
- Koruma: üretilen adres $a$ için $base \le a < base + limit$ olmalı; değilse işletim sistemine tuzak (trap) oluşur (ekrandan, 00:35:00).
- Bağlama zamanları:
  - Derleme zamanı: yer önceden biliniyorsa mutlak kod (örn. kesme vektörü).
  - Yükleme zamanı: yeniden yerleştirilebilir kod.
  - Çalışma zamanı: süreç çalışırken yer değiştirebiliyorsa; donanım desteği (base/limit, MMU) gerekir.
- Dinamik yeniden yerleştirme: fiziksel adres = relocation register + mantıksal adres. Örnek: $14000 + 346 = 14346$.
- 8086'daki dört "relocation register", segment yazmaçları CS, SS, DS ve ES'dir.
- Dinamik bağlamada kütüphanenin tamamı değil, gerekli rutin çalışma anında getirilir; yerini bir stub tutar. Unix'te paylaşılan kütüphane (.so), Windows'ta DLL.
- Takas süresi örneği: 100 MB süreç, 50 MB/s disk: 2 s swap out + 2 s swap in = 4 s (ekrandan, 00:50:00).
- Yerleştirme algoritmaları:
  - First fit: sığan ilk delik.
  - Best fit: sığan en küçük delik (bütün listeyi tarar).
  - Worst fit: en büyük delik.
  - Next fit: son ayırmanın yapıldığı yerden itibaren first fit.
  - Simülasyonlarda first fit ve best fit, hız ve bellek kullanımı açısından worst fit'ten iyi çıkmıştır.
- Dış parçalanma: toplam boş yer yeter ama bitişik değildir. İç parçalanma: ayrılan bölümün kullanılmayan kısmı.
- %50 kuralı: first fit ile $N$ blok ayrıldığında yaklaşık $0.5N$ blok parçalanmaya gider, yani belleğin yaklaşık 1/3'ü kullanılamaz (ekrandan, 01:05:00).
- Bölümleme: mantıksal adres $\langle s, d \rangle$; $d < limit_s$ ise fiziksel adres $= base_s + d$, değilse tuzak.
- Sayfalama: mantıksal adres uzayı $2^m$, sayfa boyutu $2^n$ ise üst $m-n$ bit sayfa numarası, alt $n$ bit ofsettir.
- Adres çevirme örneği: sayfa boyutu 256, mantıksal adres 600 → sayfa 2, ofset 88; sayfa 2 çerçeve 3'te → fiziksel adres $3 \cdot 256 + 88 = 856$ (ekrandan, 01:40:00).
- İç parçalanma örneği: sayfa 2048 bayt, süreç 72.766 bayt → 35 sayfa + 1.086 bayt → 36 çerçeve, iç parçalanma $2048 - 1086 = 962$ bayt.
- TLB: sık kullanılan sayfa-çerçeve eşleşmelerini tutan, paralel aranan küçük ilişkili bellek (associative memory).
  - Bellek erişimi 100 ns için: %80 isabetle EAT = 120 ns, %99 isabetle EAT = 101 ns (TLB'siz 200 ns).
- Valid-invalid biti: sayfa sürecin mantıksal adres uzayında mı? Geçersiz erişim çekirdeğe tuzak üretir.
- 32 bit adres, 4 KB sayfa → $2^{20}$ sayfa tablosu girdisi; girdi 4 bayt ise süreç başına 4 MB sayfa tablosu.
- 64 bit adres, 4 KB sayfa → $2^{52}$ girdi; iki seviyede dış tablo $2^{42}$ girdi, iç tablo $2^{10}$ girdi (ekrandan, 02:00:00).
- Ters sayfa tablosu: her fiziksel çerçeve için bir girdi `<pid, sayfa no>`; bellekten kazandırır, arama süresini artırır; karma tablo ve TLB ile hızlandırılır.

## Detaylı Açıklamalar

- **Neden bellek yönetimi?** İlk sistemlerde bellekte yalnız işletim sistemi ve bir program bulunuyordu. Çoklu programlama, çoklu süreç ve çoklu iş parçacığı ile birlikte sınırlı ana belleğin birçok süreç arasında paylaştırılması, korunması ve verimli kullanılması gerekti. Bu bölüm bunun yöntemlerini, bir sonraki bölüm (sanal bellek) ise bunun daha gelişmiş halini anlatır.
- **Base ve limit yazmaçları.** Bir program süreç olarak belleğe yüklendiğinde nereden başladığı (base) ve ne kadar yer kapladığı (limit) tutulur. İşlemcinin ürettiği her adres için donanım iki karşılaştırma yapar: adres base'den küçükse ya da base + limit'e eşit veya büyükse işletim sistemine tuzak oluşur ("addressing error"). İki koşul da sağlanırsa erişim belleğe gider (ekrandan, 00:35:00).
- **Adres bağlama.** Diskteki programlar belleğe alınmadan önce bir giriş kuyruğunda (input queue) bekler. Programcı programın fiziksel olarak hangi adreste duracağını önceden bilemez; bunu işletim sistemi uygun yeri bularak belirler. Kaynak koddaki adresler semboliktir; derleyici bunları "bu modülün başından 14 bayt sonra" gibi yeniden yerleştirilebilir adreslere, bağlayıcı ya da yükleyici de 74014 gibi mutlak adreslere bağlar. Her bağlama bir adres uzayını başka bir adres uzayına eşler (ekrandan, 00:30:00). Bağlama çalışma zamanına kadar ertelenirse süreç bellekte yer değiştirebilir; bunun için donanım desteği gerekir.
- **MMU ve relocation register.** MMU, çalışma anında mantıksal adresi fiziksel adrese çeviren donanımdır. En basit şemada base yazmacı "relocation register" adını alır ve süreçten gelen her adrese eklenir (ekrandan, 00:40:00). Örneğin relocation register 14000 iken süreç 346 numaralı adrese erişmek isterse fiziksel adres 14346 olur. Intel 80x86'da dört relocation register vardır: kod, yığın, veri ve ek segment yazmaçları. Segment yazmaçlarına doğrudan sabit değer yazılamaz; değer önce genel amaçlı bir yazmaca (örn. AX) konur, sonra segment yazmacına aktarılır.
- **Dinamik bağlama.** Statik bağlamada sistem kütüphaneleri ve program kodu yükleyici tarafından tek bir ikili görüntüde birleştirilir. Dinamik bağlamada bağlama çalışma zamanına ertelenir. Örneğin program `math.h` içindeki yalnız `sin()` fonksiyonunu kullanıyorsa, kütüphanenin tamamını programa katmak bellek ve zaman israfıdır. Programda bunun yerine küçük bir stub bulunur. Çağrı anına gelindiğinde işletim sistemi rutinin sürecin adres uzayında olup olmadığına bakar, yoksa ekler; stub kendini rutinin adresiyle değiştirir ve rutini çalıştırır (ekrandan, 00:45:00).
- **Takas.** Uzun süre G/Ç bekleyen bir süreç belleği boşuna işgal eder. Böyle bir süreç geçici olarak diske gönderilip (swap out) yerine başka bir süreç getirilebilir (swap in); öncelik tabanlı türüne roll out / roll in denir. Ancak disk çok yavaştır: 100 MB'lik süreç 50 MB/s hızla 2 saniyede çıkar, aynı boyuttaki süreç 2 saniyede girer, bağlam değiştirmeye toplam 4 saniye eklenir (ekrandan, 00:50:00). Bu yüzden modern sistemler takası yalnız boş bellek bir eşiğin altına düşünce açar. Sürekli diske okuma yazma yapan veri tabanı gibi uygulamalarda takas ek kopyalama ve bellek yükü getirir. Mobil cihazlarda bellek flash tabanlıdır ve yazma ömrü sınırlıdır; iOS ve Android bellek dolunca uygulamaları sonlandırır, Android uygulama durumunu flash'a yazarak hızlı yeniden başlatmayı sağlar.
- **Bitişik ayırma ve parçalanma.** Erken yöntemlerde her süreç bellekte tek ve bitişik bir bölgeye yerleşir. Değişken boyutlu bölümlerde süreçler çıktıkça çeşitli boyutlarda delikler oluşur (ekrandan, 01:00:00). İşletim sistemi dolu ve boş bölümlerin listesini tutar; bu listeler de bellekte yer kaplar. Gelen süreç first, best, worst ya da next fit ile bir deliğe yerleştirilir. Hoca best fit'i otopark benzetmesiyle anlattı: aracı rastgele bir boşluğa koymak, arkadan gelen bir araca yer bırakmayabilir. Dış parçalanmayı azaltmak için süreçleri bir uca toplayıp boşlukları birleştirmek (compaction) akla gelir; ancak bu, süreçleri durdurmayı, relocation register'ları güncellemeyi gerektirir ve G/Ç verisinin eski adrese yazılması gibi sorunlar doğurur.
- **Bölümleme.** Programcı programını ana program, fonksiyonlar, yığın, sembol tablosu, diziler gibi mantıksal parçalar olarak görür (ekrandan, 01:10:00 ve 01:25:00). Bölümleme belleği de bu görünüme göre böler: her segment ayrı bir yere yerleşebilir. Mantıksal adres segment numarası ve ofsetten oluşur. Segment tablosunun her girdisinde base ve limit bulunur; tablonun bellekteki yeri STBR, uzunluğu STLR ile tutulur. Ofset limitten küçükse base'e eklenir, değilse tuzak oluşur. Girdilere geçerlilik biti ve okuma/yazma/çalıştırma ayrıcalıkları gibi koruma bitleri eklenebilir. Segmentler değişken boyutlu olduğu için ayırma yine dinamik bellek ayırma problemine dönüşür.
- **Sayfalama.** Fiziksel bellek sabit boyutlu çerçevelere (frame), mantıksal bellek aynı boyutta sayfalara (page) bölünür; boyut 2'nin kuvvetidir, 512 bayt ile 16 MB arasındadır (ekrandan, 01:30:00). $N$ sayfalık süreç için $N$ boş çerçeve bulunur, çerçevelerin bitişik olması gerekmez. Bu, dış parçalanmayı ortadan kaldırır; yalnız son sayfada iç parçalanma kalabilir (en iyi 1 bayt, en kötü sayfa boyutundan 1 eksik). Ders örneğinde sayfa tablosu 0→1, 1→4, 2→3, 3→7 idi. Sayfa boyutu 256 iken mantıksal adres 600: $600 = 2 \cdot 256 + 88$; sayfa 2, çerçeve 3'tedir, fiziksel adres $3 \cdot 256 + 88 = 856$ olur (ekrandan, 01:40:00). Hoca sayfalamayı kitap okumaya benzetti: o gün okunan sayfayı yanınızda taşırsınız, bütün kitabı değil.
- **Sayfa boyutu seçimi.** Küçük sayfa iç parçalanmayı azaltır ama sayfa tablosunu uzatır; tablo da bellekte durduğu için bu da israftır. Örneğin 2048 baytlık sayfalarla 72.766 baytlık süreç 35 tam sayfa ve 1.086 baytlık bir artık bırakır; 36 çerçeve gerekir ve 962 bayt iç parçalanma oluşur. Sayfa boyutu 1 bayt olsaydı iç parçalanma kalmazdı ama tablo 72.766 girdiye çıkardı. Solaris bu yüzden 8 KB ve 4 MB olmak üzere iki sayfa boyutunu birlikte kullanır. İşletim sistemi ayrıca boş çerçeve listesini tutar: boş çerçeveler 14, 13, 18, 20, 15 iken gelen 4 sayfalık sürece 14, 13, 18, 20 verilir, listede 15 kalır.
- **TLB ve EAT.** Sayfa tablosu bellekte durduğu için her veri erişimi iki bellek erişimi ister (tablo + veri). TLB, sık kullanılan eşleşmeleri tutan ve bütün girdilerini aynı anda (paralel) arayan küçük bir ilişkili bellektir. Sayfa numarası TLB'de bulunursa (hit) çerçeve hemen elde edilir; bulunamazsa (miss) sayfa tablosuna gidilir ve eşleşme TLB'ye eklenir. Bazı TLB'ler her girdide süreç kimliği (ASID) tutar; yoksa her bağlam değiştirmede TLB boşaltılmalıdır. TLB'ler genelde 64-1024 girdiliktir (ekrandan, 01:45:00). Bellek erişimi 100 ns iken isabet oranı %80 ise EAT $= 0.80 \cdot 100 + 0.20 \cdot 200 = 120$ ns, %99 ise $0.99 \cdot 100 + 0.01 \cdot 200 = 101$ ns olur.
- **Koruma ve paylaşım.** Her çerçeveye salt okunur/okuma-yazma ya da yalnız çalıştırma bitleri eklenebilir. Sayfa tablosundaki valid-invalid biti sayfanın sürecin adres uzayında olup olmadığını gösterir; ihlal çekirdeğe tuzak üretir (ekrandan, 01:50:00). Paylaşılan sayfalarda yeniden girilebilir kod (örneğin bir metin düzenleyicinin rutinleri) bellekte bir kez bulunur, her süreç yalnız kendi verisi için ayrı çerçeve kullanır. Ekrandaki örnekte üç sürecin tablosunda düzenleyici sayfaları 3, 4, 6 ortak; veri sayfaları sırasıyla 1, 7 ve 2'dedir (ekrandan, 01:55:00).
- **Sayfa tablosu yapıları.** 32 bit adres ve 4 KB sayfa ile tablo $2^{20}$ girdiye çıkar ve bitişik tutulması zorlaşır. Hiyerarşik sayfalamada sayfa numarası bölünür: önce dış tabloya, sonra iç tabloya bakılır, sonra ofset eklenir. 64 bit adreste iki seviye bile yetmez (dış tablo $2^{42}$ girdi), üç ya da daha fazla seviye gerekir (ekrandan, 02:00:00). Karma sayfa tablosunda sayfa numarası bir karma fonksiyonundan geçirilir; çakışan girdiler bağlı listede (separate chaining) tutulur. Ters sayfa tablosunda her fiziksel çerçeve için bir girdi vardır ve girdi sürecin kimliği ile sayfa numarasını içerir; tablo belleği azalır ama arama uzar, paylaşılan bellek de zorlaşır (ekrandan, 02:05:00).
- **Örnek mimariler.** Intel IA-32 bölümleme ile sayfalamayı birlikte kullanır: segment en çok 4 GB, süreç başına en çok 16K segment; ilk 8K süreçe özel (LDT), ikinci 8K süreçler arasında paylaşılan (GDT) segmentlerdir. Sayfa boyutu 4 KB ya da 4 MB'dir. ARM (mobil cihazlarda yaygın, RISC) 4 KB ve 16 KB sayfaları, 1 MB ve 16 MB'lik "section"ları destekler; section'lar için tek seviyeli, küçük sayfalar için iki seviyeli sayfalama ve iki seviyeli TLB kullanır.
- **Sanal belleğe giriş.** Sayfalamada bile bir sürecin bütün sayfaları bellektedir. Sanal bellek, diskin bir kısmını ana bellek gibi kullanarak az kullanılan sayfaları orada tutar ve gerektiğinde getirir (demand paging). Hangi sayfanın dışarı atılacağına FIFO, optimal ve LRU gibi algoritmalar karar verir. Hocanın kısa LRU örneğinde 3 çerçeve ve 7, 0, 1, 2, 0, 3 başvuru dizisiyle: 2 gelince en uzun süredir kullanılmayan 7, 3 gelince 1 dışarı atılır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
