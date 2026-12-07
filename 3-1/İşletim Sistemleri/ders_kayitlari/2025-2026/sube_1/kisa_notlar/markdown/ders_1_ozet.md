# Ders 1 Çalışma Özeti

## Genel Konular

- Dersin bilgisi
  - Ders 30 Aralık 2025 Salı günü yapıldı. Sınıfta işlendi ve çevrim içi katılımcılara da açıktı. Kayıt, slayt ekranı ve köşedeki hoca kamerasından oluşuyor (karelerden).
  - Asıl anlatım yaklaşık 00:05'te başlar. 00:53 ile 01:06 arası ara verildi.
  - Slaytlar Silberschatz, Galvin ve Gagne, *Operating System Concepts*, 9. baskı, Bölüm 9: Virtual Memory (karelerden). Ders, sınavdan önceki hafta başlanan sanal bellek konusunu tamamladı.
  - Duyurular: Bölüm 9 final sınavına dahil olan son konudur.
- Sanal belleğin amacı
  - Hedef, çoklu programlama derecesini (degree of multiprogramming) yükseltmek ve işlemciyi daha çok kullanmaktır.
  - Sanal bellek, mantıksal belleği fiziksel bellekten ayırır. Programcı belleğin nasıl yönetileceğini düşünmek zorunda kalmaz. Program fiziksel bellekten çok daha büyük olabilir.
  - Programın yalnız ihtiyaç duyulan sayfaları (page) bellekte bulunur. Geri kalanı diskteki takas alanında (swap space) durur.
  - Slaytta $V+1$ sayfalık sanal bellek, bir bellek haritası (memory map) üzerinden fiziksel belleğe ve diske eşleniyor (ekrandan, 00:10:00).
  - Paylaşılan kütüphaneler (shared library) birden çok sürecin sanal adres uzayına eşlenir, bellekte bir kez tutulur.
- Talep üzerine sayfalama (demand paging)
  - Sayfa yalnız ihtiyaç olduğunda belleğe getirilir. Bütün süreci takas etmek yerine tek tek sayfalar içeri ve dışarı alınır.
  - Sayfalarla ilgilenen takasçıya "pager", ihtiyaç olmadıkça sayfa getirmeyen yaklaşıma "lazy swapper" denir.
  - Geçerli/geçersiz biti (valid-invalid bit): sayfaya çerçeve atanmışsa `v`, sayfa bellekte değilse `i`.
  - Slayt örneği: A'dan H'ye 8 sayfalık mantıksal bellek. Sayfa 0 çerçeve 4'te, sayfa 2 çerçeve 6'da, sayfa 5 çerçeve 9'da, diğerleri `i` (ekrandan, 00:15:00).
- Sayfa hatası (page fault)
  - Bellekte olmayan bir sayfaya erişilince işletim sistemine tuzak (trap) oluşur.
  - Adım sırası: boş çerçeve bul, sayfayı diskten getir, tabloyu `v` yap, komutu yeniden başlat.
  - Süreçte hiç olmayan bir sayfaya erişim (örneğin 100 sayfalık programda 101. sayfa) sayfa hatası değil, iptaldir (abort).
  - Saf talep üzerine sayfalama (pure demand paging): süreç hiç sayfası olmadan başlar. Pratikte süreçlere başlangıçta bir miktar çerçeve verilir.
  - Komut yeniden başlatma sorunu: iki sayıyı bellekten okuyup toplayan ve sonucu belleğe yazan bir komut birkaç adımdır. Son adımda sayfa hatası olursa bütün komut baştan yapılır.
- Talep üzerine sayfalamanın başarımı
  - Bellek erişimi 200 ns, sayfa hatası servis süresi 8 ms örneği. Bin erişimde bir sayfa hatası, erişimi yaklaşık 40 kat yavaşlatır.
- Yazınca kopyala (Copy-on-Write, COW)
  - Ebeveyn ve çocuk süreç başta aynı sayfaları paylaşır. Süreçlerden biri bir sayfayı değiştirmek isteyince yalnız o sayfa kopyalanır (ekrandan, 00:25:00).
- Sayfa değiştirme (page replacement)
  - Boş çerçeve yoksa bir "kurban" (victim) çerçeve seçilir. Değiştirilmişse (modify/dirty bit) önce diske yazılır.
  - Başarı ölçütü: aynı referans dizisinde daha az sayfa hatası.
  - Referans dizisi: 7,0,1,2,0,3,0,4,2,3,0,3,0,3,2,1,2,0,1,7,0,1 (ekrandan, 00:30:00).
  - FIFO (3 çerçeve): 15 sayfa hatası (ekrandan, 00:40:00). Belady anomalisi görülebilir.
  - Optimal (OPT): gelecekte en geç kullanılacak sayfayı çıkarır. 9 sayfa hatası. Uygulanamaz, karşılaştırma ölçütüdür.
  - LRU: en uzun süredir kullanılmayan sayfayı çıkarır. 12 sayfa hatası.
  - LRU gerçekleme: sayaç (counter) ve yığın (stack) yöntemleri. İkisi de donanım desteği ister.
  - LRU yaklaşık yöntemleri: referans biti, ikinci şans (saat, clock) algoritması, geliştirilmiş ikinci şans algoritması.
  - Sayma algoritmaları (LFU, MFU) ve sayfa tamponlama (page buffering).
- Çerçeve tahsisi (frame allocation)
  - Her sürece gereken en az çerçeve sayısı komut yapısına bağlıdır (IBM 370 örneği).
  - Eşit tahsis ve orantılı tahsis ($a_i = \frac{s_i}{S}\times m$), önceliğe göre tahsis.
  - Global ve yerel değiştirme.
  - NUMA sistemlerinde bellek yerleşimi.
- Thrashing
  - Süreçlerin yeterli çerçevesi olmayınca sürekli sayfa içeri ve dışarı alınır, CPU kullanımı çöker.
  - Yerellik modeli (locality model), çalışma kümesi (working set) ve sayfa hatası frekansı (PFF).
- Bellek eşlemeli dosyalar (memory-mapped files)
- Çekirdek bellek tahsisi: eş sistemi (buddy system) ve slab tahsisçisi.
- Diğer konular
  - Ön sayfalama (prepaging), sayfa boyutu seçimi, TLB erişimi (TLB reach), program yapısı, G/Ç kilitleme (I/O interlock).
  - Windows'ta çalışma kümesi yaklaşımı.

## Hocanın Özellikle Vurguladığı Kısımlar

- Sayfa hatası ile iptal (abort) farklıdır.
  - Sayfa hatası, süreçte var olan ama o an bellekte olmayan bir sayfaya erişimdir. İptal ise süreçte hiç olmayan bir adrese erişimdir.
- Sayfa hatası servis süresi bellek erişiminden kat kat uzundur.
  - Nanosaniye ile milisaniye karşılaştırılıyor. Küçük bir hata oranı bile erişimi onlarca kat yavaşlatır. Bu yüzden takas olabildiğince az olmalıdır.
- Değiştirilmemiş bir sayfa diske geri yazılmaz.
  - Modify biti 0 ise kurban sayfa için "page out" süresi ortadan kalkar. Bu ciddi bir kazançtır.
- Çerçeve sayısı arttıkça sayfa hatası azalır, ama bir noktadan sonra sabitlenir.
  - İlk erişimlerdeki hatalar her durumda olur. Kaç farklı sayfa varsa en az o kadar hata vardır.
- FIFO'da Belady anomalisi olabilir.
  - Çerçeve sayısı artınca sayfa hatası da artabilir. LRU ve OPT yığın algoritmalarıdır, bu anomali onlarda görülmez.
- Slayttaki orantılı tahsis örneğinde tutarsızlık var.
  - $m=64$ verilmiş, hesapta 62 kullanılmış. Hoca, kitaptaki doğru hâline bakılması gerektiğini söyledi.
- Global değiştirme throughput'u artırabilir, ama sürecin çalışma süresini öngörülemez yapar.
  - Başka süreçten çerçeve "çalmak" o süreci yavaşlatır. Sonunda bellek ve CPU kullanımı birlikte kötüleşir.
- Thrashing'de işletim sistemi yanlış tepki verebilir.
  - CPU kullanımı düşünce çoklu programlama derecesini artırır. Bu, thrashing'i daha da kötüleştirir.
- Program yapısı sayfa hatası sayısını değiştirir.
  - Satır satır yerleşen bir matrisi sütun sütun dolaşmak çok daha fazla sayfa hatası üretir.

## Kısa Tekrar Notları

- Sanal bellek: mantıksal adres uzayı fiziksel bellekten büyük olabilir. Yalnız gereken sayfalar bellekte durur.
- Demand paging: sayfa ihtiyaç olunca getirilir. Valid-invalid biti sayfanın bellekte olup olmadığını gösterir.
- Sayfa hatası adımları: trap, boş çerçeve bul, diskten oku, tabloyu güncelle, komutu yeniden başlat.
- Etkin erişim süresi: $EAT = (1-p)\times \text{bellek erişimi} + p \times \text{sayfa hatası süresi}$.
- 200 ns ve 8 ms ile $p = 1/1000$ için $EAT \approx 8{,}2\ \mu s$, yani yaklaşık 40 kat yavaşlama.
- COW: paylaşılan sayfa yalnız yazılınca kopyalanır.
- Referans dizisi 7,0,1,2,0,3,0,4,2,3,0,3,0,3,2,1,2,0,1,7,0,1 ve 3 çerçeve: FIFO 15, OPT 9, LRU 12 sayfa hatası.
- Belady anomalisi: FIFO'da çerçeve artınca hata artabilir (1,2,3,4,1,2,5,1,2,3,4,5 dizisi).
- Geliştirilmiş ikinci şans: (referans, değişiklik) çiftinde en iyi kurban (0,0), en kötüsü (1,1).
- Orantılı tahsis: $a_i = \frac{s_i}{S}\times m$.
- Global değiştirme: tüm çerçevelerden seçer. Yerel değiştirme: yalnız kendi çerçevelerinden seçer.
- Thrashing: yerelliklerin toplam boyutu toplam bellekten büyük olunca ortaya çıkar.
- Çalışma kümesi penceresi $\Delta$ çok küçükse yerelliği kaçırır, çok büyükse birkaç yerelliği birden kapsar.
- PFF: hata oranı üst sınırı aşarsa sürece çerçeve ver, alt sınırın altına düşerse çerçeve al.
- Eş sistemi: 2'nin kuvvetleri, iç parçalanma, birleştirme (coalescing). Slab: sabit boyutlu çekirdek nesneleri, parçalanma yok.
- TLB erişimi = TLB girdi sayısı × sayfa boyutu.
- 128×128 matris, her satır bir sayfada: sütun sütun dolaşma 16.384, satır satır dolaşma 128 sayfa hatası.

## Detaylı Açıklamalar

- **Sanal bellek neden gerekli?** Bellek yönetiminde sayfalama, belleği eşit boyutlu çerçevelere, programı eşit boyutlu sayfalara bölerek dış parçalanmayı ortadan kaldırıyordu. Ama bir sürecin bütün sayfalarının bellekte olması gerekiyorsa yer sorunu sürer. Örneğin bellekte 1000 sayfalık yer var, 100 sürecin toplam ihtiyacı 10.000 sayfa olsun. Saf sayfalamada bazı süreçler tümüyle dışarı alınmak zorundadır ve çoklu programlama derecesi düşer. Sanal bellekte her sürece yalnız belli sayıda çerçeve verilir. Bellekte olmayan sayfa gerektiğinde diskten getirilir. Böylece sanal adres uzayı fiziksel bellekten çok daha büyük olabilir ve bellekte daha çok süreç tutulabilir. İşlemci tarafında fazla bir şey değişmez. MMU yine adres çevirisi ve kontrolü yapar, değişen bellek yönetimidir.

- **Valid-invalid biti ve sayfa hatası.** Slayttaki örnekte A–H sayfalarından yalnız A, C ve F bellektedir (çerçeve 4, 6 ve 9). Hoca, sayfa boyutu 500 olsaydı 0–499 aralığının sayfa 0'a, sonraki aralıkların sonraki sayfalara düşeceğini, `i` işaretli E sayfasındaki bir adrese erişimin sayfa hatası üreteceğini anlattı. Hata olunca işletim sisteminden çerçeve istenir. Boş çerçeve yoksa sürecin kendi çerçevelerinden (A, C ya da F) veya başka süreçlerin çerçevelerinden biri kurban seçilir.

- **Komut yeniden başlatma.** Basit bir komutta (örneğin 500. adresteki bir `mov`) sayfa hatası olursa sayfa getirilir ve program sayacı aynı adresi yeniden gösterir. Ama A ile B'yi okuyup toplayıp C'ye yazan bir komut birkaç adımlıdır: komutu getir, A'yı getir, B'yi getir, topla, C'ye yaz. Son adımda sayfa hatası olursa bütün adımlar baştan yapılır. Bu maliyetlidir. Yerellik (locality of reference) bu acıyı azaltır (ekrandan, 00:20:00).

- **Başarım hesabı.** Bellek erişimi 200 ns, sayfa hatası servis süresi 8 ms olsun. $p = 0{,}001$ için:
  - $EAT = 0{,}999 \times 200 + 0{,}001 \times 8.000.000 \approx 8.200\ \text{ns} = 8{,}2\ \mu s$.
  - Bu, 200 ns'ye göre yaklaşık 41 kattır. Hoca "40 kata kadar yavaşlama" dedi.
  - Yavaşlamayı %10'un altında tutmak için $EAT < 220$ ns olmalıdır. Bu, $p < 2{,}5\times10^{-6}$ demektir (yaklaşık 400.000 erişimde bir hata). Hoca bu sınırı sözlü verdi, sayı kayıtta açık okunmuyor. <!-- BELİRSİZ: hocanın %10 sınırı için söylediği sayısal oran altyazıda yok; değer python ile hesaplandı. -->

- **FIFO örneği (3 çerçeve).** Kareden alınan çerçeve durumları (yalnız hata olan adımlar):

  | Gelen sayfa | Çerçeveler |
  |---|---|
  | 7 | 7 |
  | 0 | 7, 0 |
  | 1 | 7, 0, 1 |
  | 2 | 2, 0, 1 |
  | 3 | 2, 3, 1 |
  | 0 | 2, 3, 0 |
  | 4 | 4, 3, 0 |
  | 2 | 4, 2, 0 |
  | 3 | 4, 2, 3 |
  | 0 | 0, 2, 3 |
  | 1 | 0, 1, 3 |
  | 2 | 0, 1, 2 |
  | 7 | 7, 1, 2 |
  | 0 | 7, 0, 2 |
  | 1 | 7, 0, 1 |

  Toplam 15 sayfa hatası (ekrandan, 00:40:00; python ile doğrulandı).

- **OPT ve LRU.** OPT, 2 geldiğinde 7, 0, 1 içinden gelecekte en geç kullanılacak olan 7'yi çıkarır ve toplam 9 hata yapar. LRU geçmişe bakar. 3 geldiğinde 2, 0, 1 içinden en uzun süredir kullanılmayan 1'i çıkarır ve toplam 12 hata yapar. Hoca sıralamayı "FIFO 15, LRU 12, optimal 9" diye özetledi.

- **LRU yığın gerçeklemesi.** Kullanılan sayfa yığının tepesine taşınır, en altta en uzun süredir kullanılmayan kalır. Slaytta 4 7 0 7 1 0 1 2 1 2 7 1 2 dizisinde a anından önce yığın (tepeden) 2, 1, 0, 7, 4'tür. 7'ye erişilince (b) yığın 7, 2, 1, 0, 4 olur (ekrandan, 00:45:00). Ortadan eleman almak yığında doğal bir işlem değildir. Bu yüzden donanım desteği gerekir.

- **İkinci şans ve geliştirilmiş ikinci şans.** Saat algoritmasında işaretçi dairesel sırada ilerler. Referans biti 0 olan sayfa çıkarılır. Biti 1 olan sayfaya bir şans daha verilir ve biti 0 yapılır. Geliştirilmiş sürüm (referans, değişiklik) çiftine göre dört sınıf kullanır (ekrandan, 00:50:00):
  - (0,0): ne yakında kullanıldı ne değiştirildi, en iyi kurban.
  - (0,1): yakında kullanılmadı ama değiştirildi, diske yazmak gerekir.
  - (1,0): yakında kullanıldı ama temiz, büyük olasılıkla yine kullanılacak.
  - (1,1): hem kullanıldı hem değiştirildi, en kötü kurban.

- **Orantılı tahsis örneği.** Slaytta $m=64$, $s_1=10$, $s_2=127$, $S=137$ verilmiş, ama hesap 62 ile yapılmış: $a_1 = \frac{10}{137}\times 62 \approx 4$, $a_2 = \frac{127}{137}\times 62 \approx 57$ (ekrandan, 01:10:00). 64 ile hesap $a_1 \approx 4{,}7 \to 5$, $a_2 \approx 59{,}3 \to 59$ olur.

- **Thrashing ve çalışma kümesi.** Bir süreç yeterli çerçeve bulamayınca başka süreçlerin çerçevelerini alır. Onlar da hata üretir ve sistem sürekli sayfa içeri ve dışarı almakla uğraşır. CPU kullanımı düşünce işletim sistemi yeni süreç ekler ve durum kısır döngüye girer. Çözüm yerellik modelidir. Süreçler bir yerellikten diğerine geçer, bir zaman penceresinde ($\Delta$) kullanılan sayfalar çalışma kümesini oluşturur. Toplam çalışma kümesi boyutu $D$, kullanılabilir çerçeve sayısı $m$'den büyükse thrashing olur. PFF ise kabul edilebilir bir hata oranı aralığı belirler (ekrandan, 01:25:00).

- **Çekirdek bellek tahsisi.** Çekirdek değişken boyutlu ve fiziksel olarak sürekli bellek ister (örneğin aygıt G/Ç'si için). Eş sisteminde 256 KB'lık parça, 21 KB'lık istek için 128, 64 ve 32 KB'lık sol-sağ parçalara bölünür. İç parçalanma olur, serbest kalan eşler birleştirilir. Slab tahsisçisinde her çekirdek veri yapısı için bir önbellek (cache) vardır. Önbellek slab'lerden, slab'ler nesnelerden oluşur. Nesneler `free` ya da `used` işaretlenir. Bu yaklaşımda parçalanma olmaz ve istekler hızlı karşılanır (ekrandan, 01:30:00).

- **Program yapısı.** `int[128,128] data;` dizisinin her satırı bir sayfada duruyor (ekrandan, 01:35:00):

  ```c
  /* Program 1 */
  for (j = 0; j < 128; j++)
      for (i = 0; i < 128; i++)
          data[i,j] = 0;
  /* 128 x 128 = 16,384 page faults */

  /* Program 2 */
  for (i = 0; i < 128; i++)
      for (j = 0; j < 128; j++)
          data[i,j] = 0;
  /* 128 page faults */
  ```

  İlk programda her atama ayrı bir satıra, yani ayrı bir sayfaya gider. İkinci programda bir satır bitmeden başka sayfaya geçilmez.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
