# Ders 11 Çalışma Özeti

## Genel Konular

- İndekslemeye giriş ve disk esaslı veri yapıları
  - Ders, "Database System Concepts" (Silberschatz, Korth, Sudarshan, 7. baskı) kitabının "Chapter 14: Indexing" sunusuyla işlendi (ekrandan, 00:05:00). İndeks, fiziksel tasarımın temel kavramlarından biri ve veritabanı sisteminin olmazsa olmaz veri yapısıdır.
  - Küçük tablolarda dosyanın sayfaları belleğe getirilip arama yapılabilir; dosya büyüdükçe arama, ekleme, silme ve güncelleme pahalılaşır. Bu yüzden disk G/Ç'sini verimli kullanan (disk IO efficient) veri yapılarına ihtiyaç vardır.
  - Bellekteki algoritmaların disk karşılıkları: sıralamada bellekte iyi olan yöntemler yerine harici birleştirmeli sıralama (external merge sort); aramada bellekteki ikili aramanın disk karşılığı olarak B-ağacı ve B+ ağacı. İkinci yol hash yapılarıdır.
  - B/B+ ağaçları verinin sıralanmasına dayanır; hash yapıları ise kayıtları bir hash fonksiyonuyla sepetlere (bucket) dağıtır.
- Temel kavramlar (ekrandan, 00:10:00)
  - Arama anahtarı (search key): Dosyada kayıt aramak için kullanılan nitelik ya da nitelik kümesi.
  - İndeks dosyası, `search-key | pointer` biçiminde indeks girdilerinden (index entries) oluşur. Pointer, kaydın ana dosyadaki adresidir: hangi sayfa ve o sayfanın hangi slotu. Buna RID (record ID) ya da tuple ID denir.
  - İndeks dosyası ana dosyadan çok daha küçüktür; şeması küçük ve kayıtları sabit uzunluklu olduğu için üzerinde ikili arama yapılabilir. Ana dosyada kayıtlar değişken uzunluklu olabildiğinden ortadaki elemanı bulmak, dolayısıyla ikili arama yapmak mümkün değildir.
  - İki temel tür: sıralı indeksler (ordered indices) ve hash indeksleri (hash indices).
- İndeks değerlendirme ölçütleri (ekrandan, 00:15:00)
  - Verimli desteklenen erişim türleri (belirli değere eşitlik, değer aralığı), erişim süresi, ekleme süresi, silme süresi, yer maliyeti (space overhead).
  - Ana dosyaya yapılan her ekleme, silme ve güncelleme dosya üzerindeki bütün indekslere de yansıtılmalıdır. İndeksin asıl maliyeti kapladığı yerden çok bu bakım yüküdür.
- Sıralı indeksler (ekrandan, 00:20:00)
  - Kümeleyen indeks (clustering index, primary index): Ana dosya da indeksin arama anahtarına göre sıralıdır. Bir dosya yalnız bir sıraya göre tutulabileceği için bir tablo için yalnız bir tane olabilir. Arama anahtarı genellikle, ama zorunlu olarak değil, birincil anahtardır.
  - İkincil indeks (secondary, nonclustering index): Ana dosyanın sırası arama anahtarının sırasından farklıdır.
  - İndeks-sıralı dosya (index-sequential file): Arama anahtarına göre sıralı ve o anahtar üzerinde kümeleyen indeksi olan dosya.
- Sıralı ve rastgele erişim, aralık sorguları
  - Sıralı erişim (sequential access): Dosyanın bitişik bir bölgesine erişim. Rastgele erişim (random access): Dosyanın bitişik olmayan farklı sayfalarına ayrı ayrı erişim.
  - Kümeleyen indekste aralık sorgusunun sonuçları ana dosyada bir arada (kümeli) durur; ikincil indekste her pointer farklı bir sayfaya götürebilir ve çok sayıda rastgele erişim çıkar.
- Birincil ve yabancı anahtarda otomatik indeks
  - Birincil anahtar tanımlanınca sistem varsayılan olarak üzerine indeks oluşturur. Amaç, her eklemede aynı anahtarın daha önce var olup olmadığını (primary key ihlali) bütün kayıtları taramadan hızla denetlemektir.
  - Yabancı anahtarda da indeks yararlıdır: hem yabancı anahtar kısıtının denetimi hem de birincil anahtar ile yabancı anahtar arasında sık yapılan birleştirmenin (join) hızlanması için.
- Yoğun ve seyrek indeks (ekrandan, 00:25:00)
  - Yoğun indeks (dense index): Arama anahtarının her değeri indekste yer alır. Bir değerin var olup olmadığı ana dosyaya gitmeden anlaşılabilir.
  - Seyrek indeks (sparse index): Yalnız bazı değerler, pratikte her bloğun ilk değeri, indekste yer alır. Yalnız kayıtlar arama anahtarına göre sıralıysa uygulanabilir. $K$ değerini bulmak için $K$'den küçük en büyük indeks değeri bulunur, oradan dosyada sıralı olarak ilerlenir.
  - Her blok bir disk sayfasına (disk page/block) karşılık gelir; disk sayfası (4 KB, 8 KB gibi) aktarım birimidir (unit of transfer).
- Çok seviyeli indeks (ekrandan, 00:30:00)
  - Basit indeks de belleğe sığmayacak kadar büyüyünce onun üzerine bir indeks daha kurulur: dış indeks (outer index) ve iç indeks (inner index). Ortaya kökü ve yaprakları olan bir ağaç çıkar; bütün işlemler kökten başlar ve yaprakta biter.
  - Bu yapı statiktir: Dolu bir sayfaya ekleme kayıtların kaymasını, blok başı değerlerinin değişmesini ve potansiyel olarak bütün yapının değişmesini gerektirir. Taşma blokları (overflow blocks) geçici çözümdür; çoğaldıklarında yapı sıradan bir yığın dosyasına benzer.
- B+ ağacı (ekrandan, 00:35:00 ve 00:40:00)
  - B+ ağacı, çok seviyeli indeksin uyarlanabilir (adaptive) hâlidir: Ekleme ve silmelerde küçük, yerel değişikliklerle kendini düzenler; bütün dosyanın dönemsel olarak yeniden düzenlenmesi gerekmez.
  - Küçük dezavantaj: ekleme/silme ek yükü ve yer maliyeti. Sayfaların doluluk oranı ortalama %70 civarındadır; iyileştirmelerle %80'e, toplu yüklemede (bulk loading) %100'e çıkabilir.
  - Her düğüm bir disk sayfasıdır; bir düğüme yüzlerce anahtar sığar (fanout 300-500 gibi). Düğüm içindeki anahtarlar sıralıdır, düğüm içinde ikili arama yapılabilir.
  - Bir anahtarın solundaki pointer kendisinden küçük, sağındaki pointer büyük-eşit değerleri içeren alt ağaca götürür. Kök ve iç düğümler yapraklara giden rotayı verir; yaprak düğümlerdeki pointer'lar ana dosyadaki kayda gider.
  - Ağaç yüksekliği logaritmiktir: Her seviyede düğüm sayısı fanout oranında azalır. Gerçek sistemlerde yükseklik çoğunlukla 2-3'tür.
- B+ ağacında arama ve disk G/Ç tahmini
  - Örnek ağaçta (kök `Mozart`) `SELECT salary FROM instructor WHERE name BETWEEN 'Einstein' AND 'Kim'` için kök, iç düğüm ve iki yaprak (4 indeks G/Ç) ile beş kayıt için beş veri G/Ç'si, en kötü durumda toplam 9 disk G/Ç'si hesaplandı.
  - Kök ve köke yakın düğümler büyük olasılıkla tamponda (buffer) bulunduğundan pratikte maliyet çoğunlukla yaprak ve ana dosya erişimlerinden gelir.
- Seçicilik (selectivity) ve indeksin dezavantajları
  - Aranan değer dosyada çok sık geçiyorsa (farklı değer sayısı azsa) ikincil indeks çok sayıda rastgele erişime yol açar; bu durumda dosyayı sıralı taramak daha iyi olabilir.
  - İndeks veri tekrarı demektir: Ana dosyadaki değer indeks dosyasında da tutulur; güncellemede ikisi de güncellenmelidir, aksi hâlde tutarsızlık oluşur.
- Hash indeksleri (ekrandan, 00:55:00 ve 01:00:00)
  - Sepet (bucket), bir ya da daha çok girdi tutan saklama birimidir (genellikle bir disk bloğu). Hash fonksiyonu $h$, arama anahtarı değerleri kümesi $K$'den sepet adresleri kümesi $B$'ye bir fonksiyondur.
  - Hash indeksinde sepetler kayıtlara pointer tutar; hash dosya organizasyonunda sepetler kayıtların kendisini tutar.
  - Eşitlik aramasında teorik maliyet $O(1)$'dir; ama sıralılık kaybolduğu için aralık sorgularında hash hiç kullanılamaz.
  - Mükemmel düzgün dağıtan hash fonksiyonu bulunamadığı için sepetlerde taşma olur. Taşma zincirleme (overflow chaining) bu taşma sepetlerini bağlı liste ile bağlar (closed addressing). Taşma sepeti kullanmayan açık adresleme (open addressing) veritabanı uygulamalarına uygun değildir.
  - Statik hash'te veri miktarı baştan bilinemediği için taşmalar büyür. İlkel çözüm sistemi kapatıp daha büyük bir modla (örneğin `mod 4` yerine `mod 8`) yeniden düzenlemektir. Uyarlanabilir çözümler: doğrusal hash (linear hashing) ve genişletilebilir hash (extendable hashing); sayfa sayısı kayıtları yerinden etmeden birer birer artar.
- Çok anahtarlı erişim (ekrandan, 01:05:00)
  - Örnek: `select ID from instructor where dept_name = 'Finance' and salary = 80000`. Arama anahtarları `dept_name` ve `salary`'dir, `ID` değil.
  - Stratejiler: hiç indeks kullanmadan sıralı tarama; yalnız `dept_name` indeksi ve `salary` denetimi; yalnız `salary` indeksi ve `dept_name` denetimi; iki indeksten gelen RID kümelerinin kesişimi; `(dept_name, salary)` bileşik indeksi (composite index).

## Hocanın Özellikle Vurguladığı Kısımlar

- Her tabloya ve niteliğe indeks oluşturmak büyük bir hatadır
  - Ekleme, silme ve güncellemeler bütün indekslere yansıyacağı için sistem yavaşlar. İndeks kararı iş yüküne (sorgu profili) göre verilir: Çok aranan niteliklerde indeks lehine, çok güncellenen niteliklerde aleyhine karar verilir. Sorgu ve güncelleme frekanslarının oranına göre ince ayar yapılır; iş yükü gün içinde değişebildiği için bu ayarın otomatikleştirilmesi güncel bir araştırma konusudur.
- Kümeleyen indeks bir tanedir ve aralık sorgularında çok değerlidir
  - İkincil indeks aralık sorgularında çok sayıda rastgele erişim üretir.
- B+ ağacını değerli yapan uyarlanabilirliğidir
  - Hem logaritmik erişim hem otomatik yeniden düzenleme hem de kabul edilebilir yer verimliliği sağlar.
- Hash yalnız eşitlik sorgularına hizmet eder
  - Sorguda eşitlik varsa B+ ağacı da hash de kullanılabilir; büyük/küçük karşılaştırması (aralık) varsa hash kullanılamaz.
- Bu konudan beklenen
  - Bir sorguya bakınca arama anahtarının ne olduğunu, tekil mi bileşik mi, birincil mi ikincil mi indeks gerektiğini, sorgunun eşitlik mi aralık mı olduğunu ve buna göre B+ ağacı ya da hash seçimini yapabilmek.
- `EXPLAIN` aracı
  - Sorgunun başına `EXPLAIN` yazılınca sistemin optimize edicisinin ürettiği fiziksel plan görülür. Çıktı iç içedir ve en içten dışa doğru okunur (dosya sıralı mı tarandı, hangi indeks kullanıldı). Yöneticiler darboğaz sorguları bu araçla tespit eder; denemeleri önerildi.

## Kısa Tekrar Notları

- İndeks girdisi: `search-key | pointer`; pointer = RID (sayfa + slot).
- Ölçütler: erişim türleri, erişim/ekleme/silme süresi, yer maliyeti.
- Kümeleyen (primary) indeks: dosya da anahtara göre sıralı, tablo başına bir tane. İkincil (nonclustering) indeks: dosya sırası farklı.
- Yoğun indeks: her değer var. Seyrek indeks: blok başına bir değer, dosya sıralı olmalı.
- Birincil anahtarda indeks otomatik oluşur (PK ihlali denetimi için); yabancı anahtarda da yararlıdır (FK denetimi ve join).
- Çok seviyeli indeks statiktir, taşma blokları ile bozulur; B+ ağacı onun uyarlanabilir hâlidir.
- B+ ağacı: düğüm = disk sayfası, fanout yüksek, yükseklik logaritmik (pratikte 2-3), doluluk ortalama ~%70.
- Düşük seçicilikte (değer çok sık geçiyorsa) ikincil indeks yerine sıralı tarama daha iyi olabilir.
- Hash: eşitlikte $O(1)$, aralıkta kullanılamaz; statik hash taşmalarla bozulur; doğrusal ve genişletilebilir hash uyarlanabilirdir.
- Çok anahtarlı sorguda seçenekler: tarama, tek indeks + filtre, iki indeks + RID kesişimi, bileşik indeks (tek indeksin bakım yükü).
- `EXPLAIN` ile sorgu planı incelenir.

## Detaylı Açıklamalar

- İndeksin hız kazandırmasının nedeni, büyük ve değişken uzunluklu kayıtlardan oluşan ana dosya yerine küçük, sabit uzunluklu ve sıralı bir dosyada arama yapıp sonra RID ile doğrudan hedef sayfaya gidebilmektir. İndeks olmasaydı aranan değer için dosyanın bütün kayıtlarına tek tek bakmak gerekirdi.
- İkincil indeks örneği: `instructor` tablosunda `salary` üzerinde ikincil indeks varken maaşı 80000 olan iki öğretim üyesi için iki ayrı rastgele erişim yapılır. 60000 ile 90000 arasındaki maaşlar için ise pointer'lar dosyanın birçok farklı noktasına dağılır. Aynı aralık sorgusu `ID` üzerindeki kümeleyen indeksle yapılsaydı ilgili kayıtlar dosyada bitişik olarak bulunurdu.
- B+ ağacında arama örneği (ekrandan, 00:40:00): Kök düğümde `Mozart`, iç düğümlerde `Einstein, Gold` ve `Srinivasan`, yapraklarda `Brandt, Califieri, Crick | Einstein, El Said | Gold, Katz, Kim | Mozart, Singh | Srinivasan, Wu` bulunur. `Mozart` aranırken kökte büyük-eşit tarafına (sağ), `Srinivasan` düğümünde küçük tarafına (sol) gidilir ve `Mozart, Singh` yaprağına ulaşılır; yapraktaki pointer ile doğrudan ana dosyadaki kayda gidilir. Mozart ile Singh arasında sıralanan ve ağaçta olmayan bir isim de aynı yaprağa kadar inilerek bulunamadığı anlaşılır.
- Disk G/Ç tahmini: `name BETWEEN 'Einstein' AND 'Kim'` sorgusunda kök (1), iç düğüm (2), `Einstein, El Said` yaprağı (3), `Gold, Katz, Kim` yaprağı (4) okunur; sonra beş kayıt (Einstein, El Said, Gold, Katz, Kim) için beş ayrı veri sayfası erişimi yapılır. En kötü durumda toplam $4 + 5 = 9$ disk G/Ç'si. Sorgunun sonuç kümesi Python `sqlite3` ile slayttaki tablo üzerinde denetlendi (5 kayıt).
- Çok anahtarlı erişim örneği (derste sözlü, 01:06:08): Yalnız `salary` indeksi kullanılırsa maaşı 80000 olan örneğin 100 kayda gidilir; bunlardan yalnız 30'u Finance ise 70 erişim boşa gider. İki indeks varsa önce RID'ler ana dosyaya gitmeden kesiştirilir (örneğin 200 ve 130 RID'in kesişimi 100) ve yalnız gerçekten koşulu sağlayan kayıtlara gidilir. Bileşik `(dept_name, salary)` indeksi aynı 100 RID'i tek bir indeks taramasıyla verir; iki indeks yerine tek indeksin yer ve güncelleme maliyeti ödenir. Hoca bu sayıların temsilî olduğunu belirtti.
- B+ ağacında ekleme ve silmede yapıyı koruyan işlemler bölme (split) ve birleştirmedir (merge); ayrıntılarına bu derste girilmedi. Doğrusal ve genişletilebilir hash'in algoritmaları da işlenmedi.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
