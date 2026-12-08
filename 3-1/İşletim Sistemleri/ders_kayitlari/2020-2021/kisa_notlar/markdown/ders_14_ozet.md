# Ders 14 Çalışma Özeti: Ana Bellek Yönetimi: Adres Bağlama, Swapping, Bitişik Tahsis, Segmentasyon ve Sayfalama

## Genel Konular

- Ana belleğin rolü ve donanım temeli
  - Program çalışabilmek için bellekte olmalıdır. Sanal bellekten önceki sistemlerde programın tamamının bellekte olması gerekiyordu.
  - İşlemcinin doğrudan eriştiği iki depolama birimi vardır: register seti ve ana bellek. Cache bu ikisinin arasına saydam biçimde girer; işlemci cache'e ayrıca load/store yapmaz.
  - Bellek denetleyicisi yalnızca bir istek akışı görür: okumada adres gönderilir, veri döner; yazmada adres ve veri birlikte gönderilir.
  - Register erişimi en fazla bir saat çevriminde olur. Bellek erişimi çok daha yavaştır, işlemciyi bekletir (stall). Bu yüzden cache zorunludur.
  - Bellek yönetiminin bir görevi de korumadır (protection): bir süreç izni olmadan başka bir sürecin belleğine erişemez. Bu güvenlik (security) ile aynı kavram değildir.
- Base ve limit register ile donanımsal adres koruması
  - Her süreç için bir başlangıç adresi (base) ve uzunluk (limit) tanımlanır. Slayttaki örnekte base 300040, limit 120900'dür (ekrandan, 00:25:00).
  - İşlemciden çıkan her adres için iki karşılaştırma yapılır: adres ≥ base ve adres < base + limit. İkisi de doğruysa belleğe gidilir, değilse işletim sistemine trap (adresleme hatası) oluşur.
- Adres bağlama (address binding)
  - Süreç belleğin hangi adresine yükleneceği önceden bilinmez. Bu yüzden derleyici adresleri 0'a göre bağıl (relocatable) üretir.
  - Bağlama üç anda yapılabilir: derleme zamanı (mutlak adres; işletim sistemi, kesme vektörleri, mikrodenetleyici G/Ç portları), yükleme zamanı (loader adresleri relocation miktarı kadar kaydırır) ve çalışma zamanı.
  - Çalışma zamanı bağlamanın günümüzdeki karşılığı paylaşılan kütüphanelerdir: Unix'te `.so` (shared object), Windows'ta `.dll`.
- Mantıksal ve fiziksel adres
  - CPU'nun ürettiği adres mantıksal (logical) adrestir; sanal (virtual) adres ile aynı şeydir. Bellek biriminin gördüğü adres fiziksel adrestir.
  - Derleme ve yükleme zamanı bağlamada ikisi aynıdır. Çalışma zamanı bağlamada farklıdır.
- Bellek Yönetim Birimi (MMU) ve relocation register
  - MMU mantıksal adresi fiziksel adrese çevirir. En basit hâlinde relocation register'daki değer her adrese eklenir (doğrusal eşleme).
  - Slayttaki örnek: relocation register 14000, mantıksal adres 346, fiziksel adres 14346 (ekrandan, 00:45:00).
  - Intel 8086/8088'deki CS, DS, SS, ES segment register'ları aslında relocation register'dır.
  - Relocation register değeri süreç kontrol bloğunda (PCB) tutulur; bağlam değişiminde bu değer değiştirilir.
- Statik ve dinamik bağlama (linking)
  - Statik bağlamada kütüphanenin tamamı programa gömülür; tek bir fonksiyon kullanılsa bile program büyür ve her kopya bellekte yer kaplar.
  - Dinamik bağlamada derleyici çözümlenmemiş fonksiyon için özel bir adres üretir. Çalışma sırasında bu adrese gelinince kütüphanenin rehberinden (directory) gerçek adres bulunur ve programa aktarılır.
- Swapping
  - Uzun G/Ç bekleyen sürecin bellek görüntüsünün tamamı diske (backing store) yazılır (swap out), olay gerçekleşince geri okunur (swap in). PCB bellekte kalır.
  - Öncelik nedeniyle düşük öncelikli sürecin dışarı alınmasına roll out, roll in denir.
  - Relocation register yoksa geri yüklenen sürecin tüm adresleri loader ile yeniden düzeltilmelidir; varsa yalnız register değeri güncellenir.
  - Swapping yavaştır, çünkü sürecin tamamı yazılıp okunur. Modern sistemlerde normalde kapalıdır; boş bellek bir eşiğin altına düşünce devreye girer.
- Bitişik (contiguous) bellek tahsisi
  - Bitişiklik, sürecin fiziksel adreslerinin arka arkaya, bölünmeden gelmesi demektir.
  - Değişken boyutlu bölümlemede (multiple-partition, dynamic) süreç bitince yerinde bir boşluk (hole) kalır. İşletim sistemi dolu ve boş alanları izlemelidir.
  - Boşluk seçme stratejileri: first-fit, best-fit, worst-fit.
- Parçalanma (fragmentation) ve sıkıştırma (compaction)
  - Dış parçalanma: süreçlere ayrılan alanların dışında kalan, toplamı yeterli ama bitişik olmadığı için kullanılamayan boşluklar.
  - İç parçalanma: ayrılan alanın içinde kalan kullanılmayan kısım (ör. 1000 bayt için 1024 bayt ayrılırsa 24 bayt).
  - Compaction süreçleri kaydırarak boşlukları birleştirir. Bellekten belleğe kopyalama gerektirir, bütün süreçlerin durdurulmasını ister ve bekleyen G/Ç'yi bozabilir.
- Segmentasyon
  - Sürecin adres uzayı mantıksal parçalara (kod, veri, yığın, kütüphane, alt yordam) bölünür. Her segment kendi içinde bitişiktir ama segmentler bellekte farklı yerlere konabilir.
  - Mantıksal adres (segment numarası `s`, ofset `d`) çiftidir. `s` segment tablosunda indis olur; `d < limit` ise `base + d` fiziksel adrestir, değilse trap oluşur (ekrandan, 01:45:00).
  - Segment tablosu bellekte durur (STBR, STLR). Her girdide geçerlilik biti ve erişim izinleri (okuma/yazma/çalıştırma) tutulabilir.
- Sayfalama (paging)
  - Fiziksel bellek eşit boyutlu çerçevelere (frame), mantıksal bellek aynı boyutta sayfalara (page) bölünür. Boyut 2'nin kuvvetidir (ekrandan, 01:50:00).
  - N sayfalık program için N boş çerçeve yeterlidir; dış parçalanma ortadan kalkar, iç parçalanma kalır.
  - Mantıksal adres sayfa numarası `p` (üst m−n bit) ve sayfa ofseti `d` (alt n bit) olarak bölünür. `p` sayfa tablosunda indis olur, çıkan çerçeve numarasına `d` eklenir (ekrandan, 01:55:00).
  - Boş çerçeveler bit haritası (her çerçeveye bir bit) ile izlenir.
- TLB (Translation Look-aside Buffer)
  - Sayfa tablosu bellekte olduğu için her erişim iki bellek erişimi olur. TLB, sayfa → çerçeve dönüşümlerini tutan, MMU içindeki küçük ve paralel aramalı (associative) özel bir önbellektir.
  - Bulunursa TLB hit, bulunamazsa sayfa tablosuna gidilir (TLB miss).
- Bellek koruması ve paylaşılan sayfalar
  - Sayfa tablosundaki her girdide geçerli/geçersiz (valid-invalid) biti vardır. Geçersiz sayfaya erişim trap üretir; bu yöntem limit register'ın yerini alır.
  - Reentrant (yeniden girilebilir) kod tek kopya olarak birden fazla sürecin sayfa tablosuna eşlenebilir.
- Sayfa tablosunun yapısı
  - 32 bit adres ve 4 KB sayfa ile sayfa tablosunda 2^20 (yaklaşık 1 milyon) girdi vardır; 4 baytlık girdilerle süreç başına 4 MB bitişik alan gerekir (ekrandan, 02:20:00).
  - Çözümler: hiyerarşik (çok seviyeli) sayfalama, hash'li sayfa tablosu, ters (inverted) sayfa tablosu.

## Hocanın Özellikle Vurguladığı Kısımlar

- Mantıksal ve fiziksel adres ayrımı
  - Hoca bu noktanın sonraki bellek yönetimi ve sanal bellek konularını anlamak için "cidden iyi anlaşılması" gerektiğini söyledi.
  - Mantıksal adres = sanal adres; fiziksel adres belleğin adres bacaklarında görünen adrestir.
- Sıfırdan derleme ve relocation
  - Bütün programlar 0 adresine göre derlenir; böylece yüklemede tek bir toplama ile bütün adresler düzelir. Relocation ofseti bu yüzden hep pozitiftir.
- Swapping neden pahalı
  - Sürecin belleğinin tamamı yazılıp okunmalıdır. 100 MB süreç, 50 MB/s disk: swap out 2 s, swap in 2 s, toplam 4 s. Zaman dilimleri mikrosaniye düzeyinde olduğundan aradaki fark yaklaşık 1 milyon kattır.
  - Bellek doluluğu eşiği aşınca yoğun disk G/Ç başlar ve sistem neredeyse kullanılamaz hâle gelir.
- Dış parçalanma asıl sorundur
  - İç parçalanma küçük tutulabilir. Dış parçalanmada boşlukların toplamı yeterli olsa da birleşemedikleri için süreç çalıştırılamaz.
  - Compaction'ı "ayağımıza kurşun sıkmak" diye nitelendirdi: bellekten belleğe kopya, bütün süreçlerin durması. Java'nın çöp toplayıcısında (garbage collection) da aynı sorun vardır.
- Sayfalamanın "mühendislik hilesi"
  - Mantıksal adres uzayı bitişik kalır, fiziksel bitişiklik şartı sayfa düzeyine iner. Her boş çerçeve kullanılabilir olduğu için dış parçalanma kalmaz.
- TLB'nin önemi
  - TLB olmadan her erişim iki (iki seviyeli tabloda üç) bellek erişimi olur. Hit oranı %99 civarında tutulabildiğinde erişim neredeyse doğrudan bellek erişimi kadar hızlıdır. Hoca bunu cache'in bellek dışında çok etkili kullanıldığı bir örnek olarak gösterdi.
- Reentrant kod şartı
  - Paylaşılan kodun yalnız yerel değişken kullanması, global ya da statik değişkeni değiştirmemesi gerekir; her sürecin yığını kendine aittir.

## Kısa Tekrar Notları

- CPU'nun doğrudan eriştiği depolama: register'lar ve ana bellek. Cache saydamdır.
- Donanımsal koruma: `base ≤ adres < base + limit`; aksi hâlde trap.
- Bağlama zamanları: derleme (mutlak adres), yükleme (loader relocation), çalışma (dinamik bağlama, `.so` / `.dll`).
- Mantıksal = sanal adres; derleme ve yükleme zamanı bağlamada mantıksal = fiziksel.
- MMU: fiziksel = mantıksal + relocation register (346 + 14000 = 14346).
- Statik bağlama kütüphanenin tamamını gömer; dinamik bağlama yalnız kullanılan fonksiyonu çalışma anında bağlar.
- Swap out/in: G/Ç bekleme nedeniyle; roll out/in: öncelik nedeniyle. Backing store disktir.
- First-fit: ilk yeterli boşluk. Best-fit: en küçük yeterli boşluk. Worst-fit: en büyük boşluk. Simülasyonlarda first-fit ve best-fit, worst-fit'ten hız ve bellek kullanımında daha iyidir.
- Dış parçalanma: boşluklar dağınık. İç parçalanma: ayrılan bloğun kullanılmayan kısmı.
- Segmentasyon: (s, d); `d < limit` ise `base + d`.
- Sayfalama: sayfa = çerçeve boyutu; (p, d); p → f, fiziksel adres = (f, d).
- Sayfalamada iç parçalanma en kötü 1 çerçeve − 1 bayt, ortalama yarım çerçeve.
- EAT = (1 + ε)α + (2 + ε)(1 − α) = 2 + ε − α (bellek erişim süresi birimiyle).
- Valid-invalid bit geçersiz sayfaya erişimi yakalar.
- 32 bit, 4 KB sayfa: 2^20 girdi × 4 B = 4 MB sayfa tablosu.
- Büyük sayfa tablosu çözümleri: hiyerarşik, hash'li, ters (inverted, girdide süreç kimliği + sayfa numarası).

## Detaylı Açıklamalar

- **Neden 0 adresinden derleme?** Programcı ve derleyici, sürecin belleğe hangi adresten yükleneceğini bilemez. Slayttaki örnekte süreçler 256000, 300040 ve 420940 adreslerinden başlıyor. Program 0'a göre derlenirse, yüklendiği adres kadar bir değer bütün adreslere eklenerek tek adımda düzeltilir. 1234 gibi rastgele bir başlangıca göre derlenseydi önce farkın hesaplanması gerekirdi. Derleyicinin ürettiği bu bağıl adreslere "relocatable" denir; yükleme ya da çalışma sırasında gerçek adreslere bağlanmalarına "binding" denir.
- **Mutlak adres gereken durumlar:** Kesme vektörleri (reset, NMI, yazılım kesmesi `int 21h`) ve mikrodenetleyicideki G/Ç portları sabit adreslerdedir. İşletim sistemi ya da gömülü yazılım yazarken derleyiciye bu adresin bağıl olmadığını söylemek gerekir. Bu yüzden bu tür sistem yazılımlarında bağlama derleme zamanında yapılabilir.
- **Çalışma zamanı bağlama:** Hata mesajı tabloları ya da hiç tetiklenmeyen özellikler gibi bazı adreslere hiç başvurulmayabilir. Bunların gerçek adresi ancak gerektiğinde belirlenir. Matematik ya da thread kütüphanesi kullanılmıyorsa süreçle ilişkilendirilmez. C çalışma zamanı kütüphanesi ise her süreç için gerekir.
- **MMU ve bağlam değişimi:** MMU'daki relocation register sayesinde sürecin belleğin neresine yüklendiği önemsizleşir; önemli olan register'daki değerdir. Bir süreçten diğerine geçerken bu değer PCB'den yüklenir. Swapping'den dönen süreç farklı bir adrese konursa yalnız bu değer değiştirilir.
- **Statik ve dinamik bağlama örneği:** Programda yalnız kosinüs kullanılsa bile statik bağlamada 100 fonksiyonluk matematik kütüphanesinin tamamı programa eklenir. Kütüphane 1 MB ise ve 100 program aynı anda çalışıyorsa gereksiz yere 100 MB harcanır. Dinamik bağlamada kütüphane bellekte bir kez durur; programdaki özel adrese gelinince adres hatası üretilmez, kütüphanenin rehberinden gerçek adres alınır.
- **Swapping ve özel uygulamalar:** Veritabanı sistemleri kendi tamponlamalarını yaptığı için işletim sistemi de aynı veriyi tamponlarsa bellekte iki kopya oluşur. Bu tür uygulamaların G/Ç'sinin işletim sistemince tamponlanmaması, hatta diskin doğrudan uygulamaya verilmesi daha uygun olabilir.
- **Bitişik tahsis ve limit register:** Mantıksal adresler 0 ile bir üst sınır arasında olduğundan limit register artık mantıksal adres üzerinden kontrol yapar; adres limitten küçükse relocation ile fiziksel adrese eşlenir. Değişken bölümlemede süreç bitince oluşan boşluğa yeni süreç yerleştirilir. Best-fit için boşluklar boyuta göre sıralı tutulursa ikili arama kullanılabilir. Best-fit çok küçük, kullanılamayan boşluklar bırakır; worst-fit büyük bir boşluk bırakmayı amaçlar.
- **Segmentasyon ve Intel 8086:** 8086/8088'de segment sayısı (CS, DS, SS, ES) ve uzunluğu (64 KB) sabittir. Bu yüzden segment tablosuna bellekten bakmaya gerek kalmaz. Genel segmentasyonda tablo bellektedir ve her erişim ek bir bellek erişimi gerektirir. Segment girdisindeki geçerlilik biti, program bir segmenti kullanmıyorsa onun belleğe eşlenmemesini sağlar. Segment türüne göre izin verilebilir: kod segmenti çalıştırma, veri segmenti okuma/yazma, yığın segmenti push/pop ve parametre aktarımı içindir.
- **Sayfalama benzetmesi:** Bin sayfalık bir kitap aynı anda değil sayfa sayfa okunur; ileri ya da geri gidilse bile odak bir sayfadır. Sayfalama da bu mantığı süreçlere uygular. 4 KB sayfa ile 100 KB'lık programa 25 sayfa, yani bellekte 25 boş çerçeve gerekir. Programın tamamının bellekte olması şartı ise henüz kalkmamıştır (bu, sanal belleğin konusudur).
- **Sayfalama örneği:** 16 baytlık mantıksal bellek ve 4 baytlık sayfalarla sayfa tablosu 0 → 5, 1 → 6, 2 → 1, 3 → 2 olsun. "abcd" fiziksel 20–23'e, "efgh" 24–27'ye, "ijkl" 4–7'ye, "mnop" 8–11'e düşer. Mantıksal adresler 0–15 arasında bitişikken fiziksel yerleşim dağınıktır.
- **İç parçalanma hesabı:** Sayfa 2048 bayt, süreç 72766 bayt olsun. 72766 = 35 × 2048 + 1086, yani 36 çerçeve gerekir ve son çerçevede 2048 − 1086 = 962 bayt boş kalır. En kötü durum 1 çerçeve − 1 bayttır, ortalama yarım çerçevedir (ekrandan, 02:00:00).
- **Sayfa boyutu seçimi:** Küçük sayfa iç parçalanmayı azaltır ama tablo girdisi sayısını artırır. Çok büyük sayfalarda (huge page, 16–64 MB) iç parçalanma israfı büyür. 32 bit sistemlerde en yaygın boyut 4 KB'dır; Solaris 8 KB ve 4 MB olmak üzere iki boyut kullanır.
- **Boş çerçeve takibi:** Çerçeve numaralarını liste olarak tutmak çok yer harcar. Her çerçeveye bir bit ayıran bit haritası kullanılır. Bu yöntem o kadar yaygındır ki Intel, ARM ve PowerPC işlemcilerine bit set, bit reset ve bit scan komutları eklenmiştir.
- **TLB ve etkin erişim süresi:** TLB'nin tüm girdileri aynı anda karşılaştırılır (ör. 64 girdi, tek saat çevriminde 64 karşılaştırma). ε TLB arama süresi (bellek erişiminin %10'undan az olmalı), α hit oranıdır. Slayttaki örnek: α = %80, bellek 100 ns için EAT = 0,80 × 100 + 0,20 × 200 = 120 ns; α = %99 için 0,99 × 100 + 0,01 × 200 = 101 ns (ekrandan, 02:10:00). Mühendislik, hit oranını yüksek tutmaktadır; bunu donanımdaki yer değiştirme algoritması ve TLB boyutu belirler.
  - Ders sonrası not: Slayttaki sayısal hesap TLB arama süresini (ε = 20 ns) toplama katmıyor. ε dahil edilirse EAT = 0,80 × 120 + 0,20 × 220 = 140 ns ve α = %99 için 0,99 × 120 + 0,01 × 220 = 121 ns olur. Hocanın "TLB 1–2 ns olursa erişim 100,0x ns'ye iner" sözü de tam doğru değildir: ε = 1 ns, α = %99 için EAT yaklaşık 102 ns'dir, çünkü kalan %1'lik miss payı tek başına yaklaşık 1 ns ekler.
- **Paylaşılan sayfa örneği:** Üç süreç (P1, P2, P3) aynı editörü kullanır. Editörün üç sayfası (ed1, ed2, ed3) her sürecin sayfa tablosunda 3, 4, 6 numaralı çerçevelere eşlenir; yalnız veri sayfaları farklıdır (P1 → 1, P2 → 7, P3 → 2) (ekrandan, 02:15:00). Böylece çok kullanıcılı bir sistemde editör ya da derleyici bellekte tek kopya tutulur.
- **Hiyerarşik sayfalama:** 1 KB sayfalı 32 bit örnekte ofset 10 bit, sayfa numarası 22 bittir; bu 12 bitlik dış ve 10 bitlik iç indise bölünür (forward-mapped page table). TLB olmadan bir bellek erişimi üç erişime çıkar. 64 bit ve 4 KB sayfada 52 bit kalır; 42 + 10 bölünmesinde bile dış tablo 2^42 girdiye ulaşır. Üç seviyede bölünme 32 + 10 + 10 + 12 olur. Hoca, Intel işlemcilerin pratikte 48 bit adres kullandığını, bunun da işi kolaylaştırdığını belirtti. <!-- BELİRSİZ: Hocanın 48 bit ile seviye bitlerini toplayıp "16 bit dışarıda yönetiliyor, 65536 girdi" dediği hesap altyazıdan net anlaşılmıyor. -->
- **Hash'li sayfa tablosu:** 32 bitten büyük adres uzaylarında yaygındır. Sanal sayfa numarası hash'lenir; aynı yere düşen girdiler zincir oluşturur ve her girdi sayfa numarası, çerçeve ve sonraki girdi işaretçisini tutar. Zincirde sıralı arama yapılır; işlemciler bunu donanımla hızlandırabilir.
- **Ters sayfa tablosu:** Çerçeve sayısı sabit olduğu için çerçeveden sayfaya eşleme tutulur. Aynı sayfa numarası birçok süreçte olabileceği için girdide süreç kimliği (PID) ve sayfa numarası birlikte tutulur ve arama bu ikisine göre yapılır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
