# Ders 11 Çalışma Özeti

## Genel Konular

- Bellek hiyerarşisi ve önbelleğin amacı (ekrandan, 00:10:00)
  - CPU bütün işlemleri yazmaçlar üzerinden yapar. Veriyi doğrudan ana bellekten yazmaçlara taşımak uzun sürer. Bu yüzden zaman içinde bir bellek hiyerarşisi oluşmuştur: yazmaçlar, L1 önbellek (CPU içinde), L2 önbellek (CPU ile bellek arasında), ana bellek ve disk.
  - Slayttaki örnek değerler (DEC Alpha 21264, 700 MHz): L1 erişimi 4,2 ns, L2 16,8 ns, ana bellek 112 ns, disk 9 ms. Sağa doğru gidildikçe birimler büyür, yavaşlar ve ucuzlar.
  - Bugünkü bilgisayarlarda en az iki, çoğu zaman üç seviye önbellek bulunur. Hoca, CPU-Z gibi bir programla kendi bilgisayarınızdaki önbellek seviyelerini, boyutlarını ve türünü (ör. 8-way set associative) görebileceğinizi gösterir.
  - Önbellek veriyi tek tek değil blok halinde getirir ve bir satıra yazar. CPU önce kendisine en yakın önbelleğe bakar; orada yoksa bir alt seviyeye iner.
- Doğrudan eşlemeli (direct-mapped) önbelleğin tekrarı (ekrandan, 00:15:00 ve 00:30:00)
  - Adres; etiket (tag), indeks, word ofseti ve byte ofseti alanlarına bölünür. İndeks verinin önbellekte hangi satırda olacağını doğrudan gösterir.
  - 4 satırlı bir önbellekte 0, 4, 8, C adresleri aynı satıra (0. satır) düşer. Satırdaki verinin hangi adresten geldiğini etiket alanı ayırt eder; ayrıca her satırda bir geçerlilik (valid) biti vardır.
  - 32 bitlik mimaride 0x00000014 adresi için (16 baytlık blok, 1024 satır): etiket 0, indeks 1, ofset 0100, yani word ofseti 1, byte ofseti 0. Önbellek boş olduğu için ıskalama olur; a, b, c, d word'lerinden oluşan blok 1. satıra getirilir, valid biti 1, etikete 0 yazılır.
- Veri yolu ve adres yolu genişliğinin adres bölmeye etkisi (ekrandan, 00:25:00)
  - "32 bitlik mimari" denince hem veri yolu hem adres yolu 32 bit kabul edilir. Bu ikisi farklı olabilir.
  - Veri yolu genişliği bir word'ün boyunu belirler (byte ofseti). Adres yolu genişliği toplam adres bit sayısını belirler. Etiket her zaman en son, kalan bitlerden bulunur.
- Ortalama erişim süresi (ekrandan, 00:35:00)
  - $t_a = t_c + (1-h)\,t_m$. Burada $t_c$ önbellek erişim süresi, $t_m$ ana bellek erişim süresi, $h$ isabet (hit) oranıdır; $h + m = 1$.
  - Hoca formülü şöyle kurar: isabette yalnız $t_c$, ıskalamada $t_m + t_c$ harcanır. $h\,t_c + (1-h)(t_m + t_c)$ ifadesi sadeleşince slayttaki formül çıkar.
  - Örnek: $h = 0{,}85$, $t_m = 50$ ns, $t_c = 5$ ns ise $t_a = 5 + 0{,}15 \cdot 50 = 12{,}5$ ns. Önbellek olmasaydı her erişim 50 ns sürerdi; ortalama erişim 4 kat hızlanmış olur.
- İki seviyeli önbellekte erişim süresi (ekrandan, 00:40:00)
  - Hesap en uzak seviyeden (L2) başlanarak CPU'ya doğru yapılır.
  - L1 isabet süresi 1 çevrim, L1 ıskalama oranı %5, L2 isabet süresi 5 çevrim, L2 ıskalama oranı %15, L2 ıskalama cezası 100 çevrim.
  - L1 ıskalama cezası (L2'nin ortalama erişim süresi) $= 5 + 0{,}15 \cdot 100 = 20$ çevrim. Ortalama bellek erişim süresi $= 1 + 0{,}05 \cdot 20 = 2$ çevrim.
  - Önbelleksiz 100, yalnız L2 ile 20, iki önbellekle 2 çevrim. Bu yüzden sistemlerde birden çok önbellek seviyesi vardır.
- Tam ilişkili (fully associative) önbellek (ekrandan, 00:50:00)
  - Doğrudan eşlemenin sorunu: önbellekte boş satır varken aynı indekse düşen yeni blok dolu satırın üzerine yazılır.
  - Tam ilişkili önbellekte blok herhangi bir satıra yazılabilir; yeri değiştirme politikası belirler. Donanım yapısı (kapasite, blok boyu, valid, etiket) aynıdır, yalnız eşleme kuralı değişir.
  - Adreste indeks alanı yoktur: yalnız etiket, word ofseti ve byte ofseti bulunur. Veri aranırken satırların etiketleri tek tek karşılaştırılır; bu da erişimi yavaşlatır.
  - 16 KB, blok boyu 16 bayt, 32 bitlik mimari: 1 word = 4 bayt, satırda 4 word. Word ofseti 2 bit, byte ofseti 2 bit, etiket $32 - 4 = 28$ bit.
- Yerine koyma (replacement) algoritmaları (ekrandan, 00:55:00 ve 01:00:00)
  - FIFO: ilk getirilen blok ilk çıkarılır. Her satırın yanına bir sayaç değeri yazılarak uygulanır; en küçük sayaç değerli satır kaldırılır.
  - LRU (least recently used): en uzun süredir kullanılmayan blok çıkarılır. Sık kullanılan bloklar korunur; en verimli politikadır ama donanımı zordur.
  - Rastgele (random): rastgele bir satır çıkarılır; bir rastgele sayı üreteci gerekir.
  - Slaytta ayrıca optimal algoritma (gelecekte en uzun süre kullanılmayacak bloğu çıkarmak, geleceği bilmeyi gerektirir) yer alır.
  - Önbellek dolana kadar bütün politikalarda boş satırlar kullanılır.
- Küme ilişkili (set associative) önbellek (ekrandan, 01:05:00 ve 01:15:00)
  - Yan yana konmuş birkaç doğrudan eşlemeli önbellek gibi düşünülür (2-way, 4-way, 8-way). Hangi satıra (kümeye) gidileceği doğrudan eşlemeyle, satırın hangi yoluna (way) yazılacağı tam ilişkili mantıkla (LRU, FIFO vb.) belirlenir.
  - Günümüzde en çok kullanılan önbellek yapısıdır.
  - 16 KB, 4-way, blok boyu 16 bayt, 32 bit: bir satır $4 \cdot 16 = 64 = 2^6$ bayt; satır sayısı $2^4 \cdot 2^{10} / 2^6 = 2^8 = 256$. İndeks 8 bit, word ofseti 2, byte ofseti 2, etiket 20 bit.
  - Doğrudan eşleme 18/10/2/2, tam ilişkili 28/–/2/2, küme ilişkili 20/8/2/2 olarak bölünür.
- Yazma politikaları: write-through ve write-back (ekrandan, 01:30:00, 01:35:00, 01:40:00)
  - Okuma sorun değildir; yazmada önbellek ile ana belleğin tutarlı kalması gerekir.
  - Write-through: her yazmada hem önbellek hem ana bellek güncellenir. Basittir ama her yazmada belleğe gidildiği için yavaştır.
  - Write-back: yalnız önbellek güncellenir ve satırın kirli (dirty) biti 1 yapılır. Kirli satır önbellekten çıkarılacağı zaman ana belleğe yazılır, sonra kirli bit sıfırlanır. Daha hızlıdır ama ek kontrol ve karmaşıklık getirir.
  - Örnekte yazma ıskalamasında da blok önce önbelleğe getirilir, sonra word değiştirilir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Etiket alanı doğrudan hesaplanmaz
  - Toplam adres uzunluğundan indeks ve ofset bitleri çıkarılarak bulunur. Önbellek ana bellekten her zaman küçük olduğundan etiket alanı hiçbir zaman sıfır bit olamaz.
- Valid, etiket ve kirli bit önbellek kapasitesine dahil değildir
  - "16 KB önbellek" yalnız veri kısmını anlatır. Valid ve etiket alanları satırda bulunur ama kapasiteye sayılmaz; bunlara veri yazılmaz, CPU tarafından yönetilir.
- Üç önbellek türünün donanımı birbirine çok benzer
  - Fark yalnız bir bloğun önbellekte nereye yazılacağını belirleyen eşleme kuralındadır.
- Küme ilişkili önbellek iki yaklaşımın iyi yanlarını birleştirir
  - Doğrudan eşlemeden "nereye bakacağımı biliyorum", tam ilişkiliden "boş yeri ve LRU gibi kuralları kullanabiliyorum" avantajı gelir.
- Çok seviyeli önbellekte hesap en uzak seviyeden başlar
  - Önce L2'nin ortalama erişim süresi bulunur, bu değer L1 formülünde ana bellek süresi yerine konur.

## Kısa Tekrar Notları

- Adres bölme sırası: satır sayısı → indeks bitleri, satırdaki word sayısı → word ofseti, word'deki bayt sayısı → byte ofseti, kalan bitler → etiket.
- Word boyu veri yolu genişliğinden gelir; toplam adres bitleri adres yolu genişliğinden gelir.
- Doğrudan eşleme: indeks satırı kesin gösterir; çakışan bloklar boş yer olsa bile birbirinin üzerine yazar.
- Tam ilişkili: indeks yok, bütün etiketler aranır, yer değiştirme politikası gerekir.
- Küme ilişkili: indeks kümeyi gösterir, küme içindeki yollar etiketle aranır.
- $t_a = t_c + (1-h)\,t_m$; iki seviyede önce L2, sonra L1 hesaplanır.
- LRU en verimli, FIFO sayaçla kolay, rastgele en kolay politikadır.
- Write-through her yazmada belleği günceller; write-back kirli biti kullanır ve belleği yalnız satır çıkarılırken günceller.
- İlk erişimler önbellek boş olduğu için her zaman ıskalamadır.

## Detaylı Açıklamalar

- **64 baytlık doğrudan eşlemeli önbellek, farklı veri ve adres yolları (ekrandan, 00:25:00).** Blok genişliği 4 word, veri yolu 16 bit, adres yolu 10 bittir. 16 bit = 2 bayt = 1 word olduğundan byte ofseti 1 bittir. Satırdaki 4 word için word ofseti 2 bittir. Bir satır $4 \cdot 2 = 8$ bayttır; $64 / 8 = 8$ satır vardır, indeks $\log_2 8 = 3$ bittir. Etiket $10 - 3 - 2 - 1 = 4$ bittir. Bir öğrenci 16 bitlik veri yolunda tek bayta erişilip erişilemeyeceğini sorar. Hoca, CPU'nun komutlara göre word'ün düşük ya da yüksek baytını ayrı ayrı alabildiğini, alt seviye programlamadaki 8 bitlik işlemleri örnek gösterir. Belleğe yazmada ise veri yolu genişliği kadar (16 bit) birden yazılır.
- **Ortalama erişim süresi örneği (ekrandan, 00:35:00).** 100 erişimin 85'i önbellekte bulunur. $t_a = 5 + (1 - 0{,}85) \cdot 50 = 5 + 7{,}5 = 12{,}5$ ns. Hoca hesabın ortasında yanlışlıkla 12,5 ile çarpar, sonra 50 ile çarpılması gerektiğini söyleyerek düzeltir.
- **İki seviyeli önbellek (ekrandan, 00:40:00).** L2 ıskalama oranı slayttaki tanımıyla "L1 ıskalamalarından L2'de de ıskalananların oranı"dır. $T_{L2} = 5 + 0{,}15 \cdot 100 = 20$ çevrim, $T_{L1} = 1 + 0{,}05 \cdot 20 = 2$ çevrim. Hoca tahtada önce yanlışlıkla 2 çevrim yazar, sonra $15 + 5 = 20$ diye düzeltir.
- **Tam ilişkili adres bölme (ekrandan, 00:50:00).** 16 KB, 16 baytlık blok, 32 bit. Satırda 4 word, word başına 4 bayt: word ofseti 2, byte ofseti 2, etiket 28 bit. 0x00000004 adresinde ilk 7 onaltılık hane (28 bit) etikettir ve değeri 0'dır. Son hane 0100'dır: word ofseti 1, byte ofseti 0. Bloğun önbellekte nereye yazılacağını adres söylemez; yerine koyma politikası belirler.
- **Küme ilişkili örnek (ekrandan, 01:15:00).** 16 KB, 4-way, 16 baytlık blok, 32 bit: 256 satır, bölme 20/8/2/2. Tahtadaki adres 0x00000222'dir. İlk 5 onaltılık hane (20 bit) etikettir: 0. Sonraki 8 bit (0x22) indekstir. Son hane 0010'dur: word ofseti 0, byte ofseti 2. CPU ilgili satırdaki dört yolu sırayla dener: valid biti 1 ama etiketi 22 olan yolu geçer, valid biti 0 olanı atlar, valid biti 1 ve etiketi 0 olan yolda veriyi bulur.
  - **Ders sonrası not:** Derste bir öğrenci indeksi 68 olarak söyler, hoca da 68. satırı kullanır. 0x22'nin ondalık karşılığı $2 \cdot 16 + 2 = 34$'tür; doğru indeks 34'tür (python ile kontrol edildi).
- **Write-through örneği (ekrandan, 01:40:00 ve 01:50:00).** Tam ilişkili, 2 satırlı önbellek; satırda 2 word, her word 1 bayt; bellek adresi 4 bit. Word ofseti 1 bit, byte ofseti yok, etiket 3 bit. Yer değiştirme LRU'dur. Komutlar: Ld R1←M[1], Ld R2←M[7], St R2→M[0], St R1→M[5], Ld R2←M[10].
  - M[1]: ıskalama, {78, 29} bloğu etiket 0 ile 1. satıra; R1 = 29.
  - M[7] (0111, etiket 3): ıskalama, {162, 173} 2. satıra; R2 = 173.
  - M[0] (etiket 0): isabet; önbellekte ve bellekte M[0] = 173.
  - M[5] (0101, etiket 2): ıskalama; LRU satırına (2. satır) {71, 150} getirilir, M[5] word'ü 29 yapılır ve bellekte de M[5] = 29 olur.
  - M[10] (1010, etiket 5): ıskalama; LRU satırına (1. satır) {33, 28} getirilir; R2 = 33. Sonuç: 4 ıskalama, 1 isabet.
- **Write-back örneği (ekrandan, 01:55:00).** Aynı komutlar, satırlarda ek olarak kirli (d) biti vardır. M[0]'a yazmada yalnız önbellek 173 olur, kirli bit 1 yapılır; bellek 78 olarak kalır. M[5]'e yazmada blok getirilir, 29 yazılır, kirli bit 1 olur; bellekte M[5] 150 olarak kalır. M[10] yüklenirken çıkarılacak 1. satırın kirli biti 1'dir: önce {173, 29} belleğe yazılır, sonra {33, 28} getirilir ve kirli bit sıfırlanır. Ortada gereksiz bellek yazmaları yapılmamış olur.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
