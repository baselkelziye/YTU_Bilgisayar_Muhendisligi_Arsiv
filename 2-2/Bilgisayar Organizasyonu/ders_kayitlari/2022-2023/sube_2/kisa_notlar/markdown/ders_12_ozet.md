# Ders 12 Çalışma Özeti

## Genel Konular

- Önbellek konusunun kısa tekrarı ve bellek hiyerarşisinin devamı
  - Önbellek (cache) zorunlu bir yapı değildir; işlemci hızı ile bellek hızı arasındaki farkı kapatmak için konur. Uzamsal (spatial) ve zamansal (temporal) yerellikten yararlanır, bellekten bloklar halinde veri taşır.
  - Tasarım kriterleri: eşleme türü (direct mapped, set associative, fully associative), set associative için yol sayısı, değiştirme politikası (FIFO, LRU, rastgele) ve yazma politikası (write-through, write-back). Seçim maliyet ve üretim kabiliyetiyle birlikte yapılır.
  - Hiyerarşi: CPU yazmaçları, L1, L2, ana bellek (RAM), ikincil bellek (disk, SSD). L2'den L1'e küçük, RAM'den L2'ye daha büyük, diskten RAM'e çok daha büyük birimler taşınır.
  - Önbellek ile ana bellek arasında taşınan birime blok ya da satır (line), disk ile ana bellek arasında taşınan birime sayfa (page) denir.
  - Genel önbellekleme fikri: pahalı bir işi tekrar tekrar yapıyorsan bir kez yap, sonucu sakla (ekrandan, 00:20:00; dosya sistemi önbelleği, web sayfası önbelleği gibi örnekler).
- Sanal bellek (virtual memory) kavramı
  - Her program kendine ait, fiziksel bellekten çok daha büyük bir sanal adres uzayında çalışıyormuş gibi davranır; gerçekte veriler fiziksel belleğin belirli yerlerindedir.
  - Ortaya çıkış nedeni: kişisel bilgisayarlarda donanım çeşitlenmiştir; RAM'i küçük olan bir makinede toplam belleği RAM'den büyük birden çok programın çalışabilmesi gerekir. Sanal bellek, o anda gereken sayfaları diskten RAM'e taşıyarak bunu sağlar.
  - Sanal bellekle ilgili bütün işleri işletim sistemi yönetir (eşleme, erişim hakları, sayfaların yerleşimi). Derste konunun donanım tarafına odaklanılır; ayrıntısı işletim sistemleri dersindedir.
  - Farklı programların sanal adresleri aynı fiziksel adrese eşlenebilir (ekrandan, 00:30:00). Bu yüzden süreçler arası koruma ve erişim hakları (access rights) gerekir.
  - Bellekte programlar arasında kalan küçük boş bölgeler (parçalanma, fragmentation) yeni bir programa yetmeyebilir.
- Sanal adresten fiziksel adrese dönüşüm
  - Program sanal adres üretir (komut getirme, load, store); donanım eşlemesi bunu fiziksel adrese çevirir (ekrandan, 00:35:00).
  - Sanal adres = sanal sayfa numarası (VPN) + sayfa içi ofset (offset). Fiziksel adres = fiziksel sayfa numarası (PPN) + aynı ofset.
  - Sayfa bir blok olarak taşındığı için sayfa içindeki yerleşim değişmez; ofset bitleri dönüşümde aynen kalır, yalnız VPN yerine PPN yazılır.
  - Örnek (ekrandan, 00:40:00): 1 KB'lık 32 sanal sayfa (32 KB) ve 8 fiziksel sayfa (8 KB). Ofset $\log_2 1024 = 10$ bit, VPN $\log_2 32 = 5$ bit, sanal adres 15 bit; PPN $\log_2 8 = 3$ bit, fiziksel adres 13 bit.
- Sayfa tablosu (page table)
  - VPN ile PPN eşlemesini tutan, işletim sisteminin kurduğu ve güncellediği yapıdır; her sürecin kendi sayfa tablosu vardır (ekrandan, 00:55:00).
  - VPN tablonun satır indisidir. Satırda geçerlilik (valid) biti, erişim hakları ve fiziksel sayfa adresi (PPA/PPN) bulunur. PPN ile ofset yan yana konarak fiziksel adres elde edilir (toplama değil, birleştirme).
  - Sayfa tablosu fiziksel bellekte (RAM) tutulur.
  - Erişim hakları için hocanın örneği: 2 bit; 00 yalnız okuma, 01 okuma-yazma, 10 çalıştırılabilir.
  - Sayfa tablosunda karşılık yoksa işletim sistemi sayfa hatası (page fault) üretir; bu bir istisna (exception) gibidir ve sayfa diskten RAM'e getirilir.
- Önbellek ile sanal belleğin karşılaştırılması
  - Blok/satır yerine sayfa; miss yerine page fault; ıskalayınca RAM yerine diskten getirme.
  - Sanal bellekte aksi söylenmedikçe fully associative yerleşim ve LRU benzeri değiştirme kullanılır.
  - Disk erişimi çok yavaş olduğu için sanal bellekte write-back kullanılır.
- TLB (Translation Lookaside Buffer)
  - Sayfa tablosu büyük ve erişimi yavaş olduğu için önüne konan, sayfa tablosu girdilerini tutan küçük bir önbellektir.
  - Akış: sanal adres VPN ve ofsete ayrılır; önce TLB'ye bakılır. TLB hit ise PPN hemen alınır. TLB miss ise sayfa tablosuna bakılır; orada da yoksa page fault oluşur ve sayfa diskten getirilir. Hit sonrası okuma/yazma için erişim hakkı kontrol edilir.
  - TLB girdisinde valid, dirty, ref bitleri, etiket (VPN) ve fiziksel sayfa numarası bulunur (ekrandan, 01:15:00). Önbellek olduğu için etiketi vardır; sayfa tablosunun etiketi yoktur.
  - TLB de fully associative, set associative ya da direct mapped olabilir; genelde küçüktür (128-256 girdiyi geçmez) (ekrandan, 01:20:00).
  - Dirty biti: sayfada değişiklik yapıldığını gösterir; değişen sayfa diske hemen değil, yerinden çıkarılırken yazılır (write-back mantığı). Valid biti ise girdideki bilginin bilinçli olarak yüklenmiş, geçerli bir bilgi olup olmadığını gösterir.
- Sayfa değiştirme politikaları (ekrandan, 01:35:00)
  - FIFO: ilk yüklenen sayfa çıkarılır. LRU: en uzun süredir kullanılmayan sayfa çıkarılır. Optimal: geleceğe bakıp en geç kullanılacak sayfayı çıkarır; uygulanması ağırdır.
  - 3 çerçeve, başvuru dizisi A B C A B D A D B C B için FIFO 7, LRU 5 page fault verir.
- Soru çözümleri
  - 2017 final sorusu: sanal bellek, TLB, sayfa tablosu ve 8 yollu küme ilişkili önbellek bir arada; adres alanlarının bit uzunlukları ve iki sanal adresin dönüşümü.
  - Direct mapped önbellekte adres bölme ve 16 başvuruluk hit/miss izleme.
  - 2021-2022 sorusu: aynı önbellek için fully associative, direct mapped, 2 yollu ve 4 yollu set associative adres bölümlendirmesi.

## Hocanın Özellikle Vurguladığı Kısımlar

- Ofset değişmez
  - Dönüşümde sanal ve fiziksel ofset aynı bilgiyi gösterir; yalnız VPN yerine PPN gelir. Fiziksel ofset yeniden hesaplanmaz.
- Veri yolu ile adres yolu farklı olabilir
  - "32 bitlik mimari" her zaman veri ve adres yolunun ikisinin de 32 bit olduğu anlamına gelmez. Sorularda veri yolu (word boyu) ve adres yolu (fiziksel adres) çoğu zaman ayrı verilir; word ve byte ofseti veri yolundan, toplam bit sayısı adres yolundan bulunur.
- Önce TLB, sonra sayfa tablosu, en son disk
  - TLB miss, page fault demek değildir. TLB'de etiket bulunsa bile valid biti 0 ise miss sayılır ve sayfa tablosuna bakılır.
- TLB etiketi = VPN
  - Fully associative TLB'de indeks yoktur; etiket VPN'in tamamıdır.
- Sanal bellek işlerini işletim sistemi yapar
  - Sayfa tablosu, erişim hakları ve page fault durumunda diskten getirme işletim sisteminin sorumluluğundadır.
- Byte ve word ofseti bütün eşleme türlerinde aynıdır
  - Fully associative, direct mapped ve set associative arasında yalnız indeks ve etiket değişir; yol sayısı iki katına çıktıkça indeks 1 bit azalır, etiket 1 bit artar.
- Sınav vurgusu
  - Son iki haftanın konuları (önbellek, sanal bellek) finalde kesinlikle sorulacak konular olarak belirtildi.

## Kısa Tekrar Notları

- Ofset bit sayısı $= \log_2(\text{sayfa boyutu})$; VPN $=$ sanal adres $-$ ofset; PPN $=$ fiziksel adres $-$ ofset.
- Sayfa tablosu satır sayısı $= 2^{\text{VPN bit sayısı}}$.
- Fiziksel adres $=$ PPN ‖ ofset (bitlerin yan yana yazılması).
- Onaltılık adreste her hane 4 bittir; 12 bit ofset 3 haneye, 10 bit ofset ise hane sınırına denk gelmez, bitlere açarak bölmek gerekir.
- TLB hit: PPN TLB'den. TLB miss: sayfa tablosu. Sayfa tablosunda valid değilse: page fault, diskten getir.
- Sanal bellek: fully associative, LRU, write-back.
- Önbellek adresi: etiket | indeks | word ofseti | byte ofseti. Satır (küme) sayısı $= \dfrac{\text{kapasite}}{\text{blok boyutu} \times \text{yol sayısı}}$.
- Byte ofseti $= \log_2(\text{word'deki byte})$, word ofseti $= \log_2(\text{bloktaki word})$.
- FIFO en eski yükleneni, LRU en uzun süre kullanılmayanı çıkarır; örnekte LRU (5) FIFO'dan (7) daha az page fault verdi.

## Detaylı Açıklamalar

- Sanal belleğin mantığı önbelleğin bir alt kata uygulanmasıdır. Önbellekte aranan veri yoksa RAM'e gidilir; RAM'de yoksa diske gidilir. Diskten RAM'e taşınan birim sayfadır ve bloklardan çok daha büyüktür. Bilgisayara sonradan RAM eklendiğinde programların bozulmadan çalışmaya devam etmesi de işletim sisteminin sanal belleği yönetmesi sayesindedir. Çok sayıda program aynı anda çalışıp toplam bellek RAM'e sığmadığında disk ile RAM arasında sürekli sayfa taşınır; disk en yavaş birim olduğu için bilgisayar yavaşlar (SSD'lerde bu sorun daha azdır).
- Dönüşüm örneği (ekrandan, 00:40:00 – 00:50:00): 32 sanal sayfanın her biri 1 KB'dır. Sayfa 0 adres 0-1023, sayfa 1 adres 1024-2047 aralığındadır; son sayfa (sayfa 31) 31744 adresinden başlar. Ofset 10 bit, VPN 5 bit, sanal adres 15 bittir. Fiziksel tarafta 8 sayfa (8 KB) olduğu için PPN 3 bit, fiziksel adres 13 bittir. Örneğin VPN = 00001 olan sayfa fiziksel sayfa 000'a yüklendiyse sayfa tablosuna "00001 → 000" yazılır. Fiziksel bellek dolunca değiştirme politikası devreye girer.
- Sayfa tablosunun donanım görünümü: sanal adresin VPN kısmı tablo indisi olarak kullanılır. Satırdaki valid biti 1 ve erişim hakkı uygunsa tablodan gelen PPN, sanal adresten gelen 10 bitlik ofsetle yan yana konur ve 13 bitlik fiziksel adres oluşur. Şekildeki "+" işareti toplama değil birleştirmedir.
- TLB örneği (ekrandan, 01:20:00 – 01:27:00): VPN 20 bit, PPN 12 bit, ofset 12 bit; sanal adres 32 bit, fiziksel adres 24 bit. Sanal adresin son 3 onaltılık hanesi ofset, ilk 5 hanesi VPN'dir.

  | Valid | Dirty | Etiket (VPN) | Veri (PPN) |
  |---|---|---|---|
  | 1 | 1 | 01AF4 | FFF |
  | 0 | 0 | 0E45F | E03 |
  | 0 | 0 | 012FF | 2F0 |
  | 1 | 0 | 01A37 | 788 |
  | 1 | 0 | 02BB4 | 45C |
  | 0 | 1 | 03CA0 | 657 |

  - (a) 02BB4A65: VPN 02BB4 TLB'de var ve valid; hit. Fiziksel adres 45C ‖ A65 = 45CA65.
  - (b) 0E45FB32: VPN 0E45F var ama valid 0; TLB miss.
  - (c) 0D34E9DC: VPN 0D34E TLB'de yok; TLB miss.
  - (d) 03CA0777: VPN 03CA0 var ama valid 0; TLB miss.
  - Miss durumunda sayfa tablosuna bakılır; orada da yoksa page fault oluşur.
- 2017 final sorusu (ekrandan, 01:50:00 – 02:10:00): sayfa boyutu 1 KB, veri yolu 32 bit, sanal adres 20 bit, fiziksel adres 18 bit; TLB fully associative ve 16 girdili; L1 önbellek 8 yollu küme ilişkili, blok başına 8 word, toplam 512 word.
  - Ofset 10, VPN 10, TLB etiketi 10, PPN 8 bit; sayfa tablosu $2^{10}$ satır.
  - Önbellek: bir kümede $8 \times 8 = 64$ word, küme sayısı $512/64 = 8$, indeks 3 bit; word ofseti $\log_2 8 = 3$; word 4 byte olduğundan byte ofseti 2 bit; etiket $18 - 3 - 3 - 2 = 10$ bit.
  - 0x04AA4: VPN 0x012, ofset 0x2A4, TLB hit, page fault yok, PPN 0xA1, fiziksel adres 0x286A4.
  - 0x078E6: VPN 0x01E, ofset 0x0E6, TLB'de var ama valid 0 (miss), sayfa tablosunda valid ve PPN 0x57, page fault yok, fiziksel adres 0x15CE6.
- Direct mapped soru (ekrandan, 02:30:00 – 02:40:00): 64 KB önbellek, 4 word'lük (32 byte) bloklar, 32 bitlik adres. Word 8 byte olduğundan byte ofseti 3, word ofseti 2, satır sayısı $64\text{ KB}/32\text{ B} = 2^{11}$, indeks 11, etiket 16 bit. 4, 16, 32, 20, 80, 68, 76, 224, 36, 44, 16, 172, 20, 24, 36, 68 başvurularında 5 miss, 11 hit oluşur; son durumda 0, 1, 2, 5 ve 7 numaralı satırlar doludur.
- 2021-2022 sorusu (ekrandan, 02:45:00 – 02:50:00): adres yolu 32 bit, veri yolu 64 bit, satır 32 byte, kapasite 2 MB. Byte ofseti 3, word ofseti 2 bit. Fully associative: etiket 27. Direct mapped: indeks 16, etiket 11. 2 yollu: indeks 15, etiket 12. 4 yollu: indeks 14, etiket 13.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
