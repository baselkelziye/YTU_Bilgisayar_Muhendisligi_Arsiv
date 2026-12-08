# Ders 13 Lab Çalışma Özeti: Counting Sort, Radix Sort (LSD ve MSD) ve Sıralama Algoritmalarının Karşılaştırılması

## Genel Konular

- Son quiz sorularının akademik açıdan gözden geçirilmesi
  - Brute force dizgi aramada toplam karakter karşılaştırma sayısına eşleşmeyen karşılaştırmaların da katılması gerekir.
  - Rabin-Karp'ta hash değerleri asal sayı modunda (mod 97 ya da mod 101) hesaplanır; bu yüzden hash değeri bu asal sayıdan büyük olamaz.
  - Horspool ve Boyer-Moore'da kayma miktarları algoritmanın tabloları uygulanarak bulunur.
  - 15 elemanlı merge sort'ta top-down ve bottom-up yaklaşımda birleştirmeye giren alt dizi boyutları farklı sırayla oluşur.
  - Son eleman pivot seçilen quick sort'ta ilk bölmeden sonra pivotun solunda küçükler, sağında büyükler bulunur.
- Space-time tradeoff (zaman-bellek ödünleşimi)
  - Bazı problemlerde zaman, bazılarında bellek daha önemlidir; birinden ödün vermek gerekebilir.
  - Çok büyük veride (örneğin terabaytlarca) dizi boyunda ek bellek isteyen yöntemler sorun olabilir.
- Comparison counting sort (karşılaştırarak sayma)
  - Her eleman için kendisinden küçük eleman sayısı sayılır; bu sayı elemanın sıralı dizideki indisidir.
  - İki iç içe döngü (dış döngü $0..n-2$, iç döngü $i+1..n-1$) ile her çift bir kez karşılaştırılır; yaklaşık $n^2/2$ karşılaştırma yapılır.
- Distribution counting sort (dağılım sayma)
  - Değerler sınırlı bir aralıkta ($l..u$) ve çok tekrarlıysa frekanslar sayılır, birikimli toplamlar (dağılım değerleri) ile her değerin son konumu bulunur.
  - Karmaşıklık $O(N+R)$, $R$ değer aralığıdır.
- Radix sort
  - Basamak basamak sıralama; IBM'in delikli kart sıralama makinelerinden doğmuştur.
  - LSD (en anlamsız basamaktan başlayan) ve MSD (en anlamlı basamaktan başlayan) olmak üzere iki türü vardır.
- LSD radix sort
  - Her basamak için sağdan sola stable bir counting sort yapılır; karmaşıklık slaytta $O(|R|+\sigma)$ (basamak başına).
  - Bütün anahtarlar aynı uzunlukta olmalıdır; kısa olanlar sayılarda soldan sıfırla, metinde null karakterle doldurulur.
  - Kimlik numarası, hesap numarası, GUID gibi sabit uzunluklu anahtarlar için çok uygundur.
- MSD radix sort
  - String quicksort'a benzer, ama diziyi 2 ya da 3 yerine $\sigma$ parçaya böler ve her parçayı rekürsif olarak tekrar MSD ile sıralar (derinlik öncelikli).
  - Değişken uzunluklu girdilerde iyi çalışır; parça tek elemana inince kalan karakterlere bakılmaz.
  - Küçük parçalarda ve çok benzer/aynı anahtarlarda yavaştır; küçük parçalar için quick sort ya da insertion sort'a geçilir.
- Sıralama algoritmalarının değerlendirilmesi ve karşılaştırılması
  - Ölçütler: çalışma zamanı (karşılaştırma ve yer değiştirme ya da dizi erişim sayısı), ekstra bellek (in-place / out-of-place), tekrar eden değerlerde kararlılık (stable / unstable).
  - Bütün ölçütlerde en iyi olan tek bir algoritma yoktur; seçim verinin ve problemin doğasına göre yapılır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Counting sort'un tek fikri: "Kaç eleman benden küçük?"
  - Bu sayı biliniyorsa elemanın duracağı konum garanti edilir.
- Counting sort'ta sayılan bir çift tekrar sayılmamalıdır.
  - Bu yüzden iç döngü $i+1$'den başlar.
- LSD radix sort'ta her adımdaki sıralama stable olmalıdır ("oklar birbirini kesmez").
  - Daha anlamlı basamak öncekileri "ezer", ama eşit olanlarda önceki basamakların sırası korunur.
- LSD radix sort'ta bütün girdilerin aynı uzunlukta olması zorunludur; MSD'de buna gerek yoktur.
- MSD radix sort'un kötü yanları
  - Küçük parçalarda bütün sayaçların sıfırlanması yüzünden yavaştır; algoritmada küçük boyutlarda quick sort (ya da insertion sort) çağrılır.
  - Aynı ya da çok benzer anahtarlarda farkı bulana kadar bütün karakterler karşılaştırılmak zorundadır.
- Stabilite gerekiyorsa quick sort kullanılamaz.
  - Partitioning tekrar eden değerlerin göreli sırasını korumaz.
- Quick sort 20. yüzyılın en iyi 10 algoritmasından biri olarak seçilmiştir.
- Insertion sort hem stable hem in-place'tir ve ek alan istemez; bu yüzden küçük alt dizilerde (örneğin 7'nin altında) quick sort yerine tercih edilir.

## Kısa Tekrar Notları

- Comparison counting sort: $Count[i]$ = $A[i]$'den küçük eleman sayısı; $S[Count[i]] \leftarrow A[i]$; yaklaşık $n^2/2$ karşılaştırma.
- Örnek: $A=[62,31,84,96,19,47]$ için son sayaçlar $[3,1,4,5,0,2]$, sonuç $[19,31,47,62,84,96]$.
- Distribution counting: frekans → birikimli dağılım → sondan başa yerleştirme; $O(N+R)$.
- Örnek: $[13,11,12,13,12,12]$ için frekanslar $1,3,2$; dağılım değerleri $1,4,6$; sonuç $[11,12,12,12,13,13]$.
- LSD: sağdan sola, her basamakta stable counting sort; eşit uzunluk gerekli (padding).
- MSD: soldan sağa, $\sigma$ parçaya böl, her parçayı rekürsif sırala; değişken uzunlukta avantajlı, tekrarlı anahtarlarda dezavantajlı.
- Sabit uzunluk ve küçük alfabe → LSD; değişken uzunluk (sözlük gibi) → MSD; diğer durumlar → quick sort gibi genel yöntemler.
- In-place: raftaki kitapları rafta sıralamak; out-of-place: kitapları yere döküp sıralamak.
- Stable: girdide tekrar eden değerler çıktıda aynı sırada yer alır.
- Merge sort: $O(n\lg n)$, stable, in-place değil, $N$ ek alan. Quick sort: $O(n\lg n)$, stable değil, in-place, $c\lg N$ ek alan (çağrı yığını).

## Detaylı Açıklamalar

### Comparison counting sort

Sıralanacak dizideki her eleman için, kendisinden küçük kaç eleman olduğu sayılır ve bir sayaç dizisine yazılır. Sayaçlar başta sıfırlanır. Dış döngü $i=0..n-2$, iç döngü $j=i+1..n-1$ olacak şekilde her çift bir kez karşılaştırılır: $A[i] < A[j]$ ise $Count[j]$, değilse $Count[i]$ bir artırılır. Sonunda $Count[i]$, $A[i]$'nin sıralı dizideki indisidir. Sonuç dizisi oluşturmak isteğe bağlıdır; sayaç dizisi tek başına bir "bağlı liste" gibi sıralı erişimi sağlar.

Slayttaki örnekte (ekrandan, 00:15:00) $A[0..5]=[62,31,84,96,19,47]$ için geçişlerden sonraki sayaçlar şöyledir:

| Durum | 62 | 31 | 84 | 96 | 19 | 47 |
|---|---|---|---|---|---|---|
| Başlangıç | 0 | 0 | 0 | 0 | 0 | 0 |
| $i=0$ sonrası | 3 | 0 | 1 | 1 | 0 | 0 |
| $i=1$ sonrası | | 1 | 2 | 2 | 0 | 1 |
| $i=2$ sonrası | | | 4 | 3 | 0 | 1 |
| $i=3$ sonrası | | | | 5 | 0 | 1 |
| $i=4$ sonrası | | | | | 0 | 2 |
| Son durum | 3 | 1 | 4 | 5 | 0 | 2 |

Buna göre 62 üçüncü, 31 birinci, 84 dördüncü, 96 beşinci, 19 sıfırıncı, 47 ikinci göze yazılır ve $S=[19,31,47,62,84,96]$ elde edilir. Bu yöntem kuadratiktir; ama çok tekrar eden değerler varsa sayma fikri doğrusal zamana yaklaştırılabilir.

### Distribution counting sort

Değerlerin $l \le A[i] \le u$ aralığında olduğu biliniyorsa (ekrandan, 00:20:00):

```text
for j <- 0 to u - l do D[j] <- 0                    // frekansları sıfırla
for i <- 0 to n - 1 do D[A[i] - l] <- D[A[i] - l] + 1  // frekansları hesapla
for j <- 1 to u - l do D[j] <- D[j - 1] + D[j]      // dağılım için yeniden kullan
for i <- n - 1 downto 0 do
    j <- A[i] - l
    S[D[j] - 1] <- A[i]
    D[j] <- D[j] - 1
return S                                            // O(N+R), R: aralık
```

Örnek (ekrandan, 00:25:00): $[13,11,12,13,12,12]$. Frekanslar 11, 12, 13 için $1,3,2$; birikimli dağılım değerleri $1,4,6$. Bu, 11'in birinci konuda, 12'nin ikinci-dördüncü konumlarda, 13'ün beşinci-altıncı konumlarda olacağını söyler. Dizi sondan başa işlenir: $A[5]=12$ dağılım değeri 4 olduğu için $S[3]$'e yazılır ve değer 3'e iner; ardından $A[4]=12 \to S[2]$, $A[3]=13 \to S[5]$, $A[2]=12 \to S[1]$, $A[1]=11 \to S[0]$, $A[0]=13 \to S[4]$. Sonuç $[11,12,12,12,13,13]$. Ek diziler kullanılır (bellekten ödün), ama doğrusal zamana yakın sıralama elde edilir.

### Radix sort ve LSD

Radix sort basamak basamak sıralamadır ve counting sort ile aynı temele dayanır. IBM'in delikli kartları sütun sütun sıralayan makinelerinden doğmuştur. LSD radix sort'ta $m$ uzunluklu anahtarlar için `for i <- m-1 to 0: CountingSort(R, i)` uygulanır (ekrandan, 00:30:00). Her basamaktaki sıralama stable olmak zorundadır.

Örnek: cat, him, hem, bet. Son karaktere göre: him, hem, cat, bet. Ortadaki karaktere göre: cat, hem, bet, him. İlk karaktere göre: bet, cat, hem, him. hem ile him'in sırası ikinci adımda belirlenmiş ve son adımda korunmuştur.

Slayttaki 12 kelimelik örnekte (ekrandan, 00:35:00) girdi dab, add, cab, fad, fee, bad, dad, bee, fed, bed, ebb, ace; üçüncü, ikinci ve birinci karakterlere göre art arda sıralanınca ace, add, bad, bed, bee, cab, dab, dad, ebb, fad, fed, fee elde edilir. Slaytın notu: "sort must be stable, arrows do not cross".

Anahtarlar farklı uzunluktaysa kısa olanlar doldurulur (sayılarda baştaki sıfırlar). En uzun anahtar kadar adım yapılacağından gereksiz padding karşılaştırmaları oluşabilir. Sabit uzunluklu anahtarlardan oluşan büyük bir veritabanı tablosunda (hesap no, kimlik no, GUID; ekrandan, 00:40:00) LSD string sort, insertion, merge, quick ve heap sort'a göre iyi bir seçimdir.

### MSD radix sort

MSD radix sort en anlamlı karakterden başlar, diziyi o karakterdeki her farklı değer için bir parçaya ($\sigma$ parçaya) böler ve her parçayı rekürsif olarak bir sonraki karaktere göre sıralar (ekrandan, 00:45:00). "al" ile başlayan kelimeler üçüncü karaktere göre g, i, i, l, l, p, t, t parçalarına ayrılır; rekürsiyonla alias alignment'tan, all allocate'den, alternate alternative'den önce gelir. Kelime sonu (null) en küçük karakter sayılır.

"she sells seashells by the sea shore..." örneğinde (ekrandan, 00:50:00) ilk karakterle are, by, s..., t... parçaları oluşur; s parçası e, h, u parçalarına ayrılır ve derine doğru rekürsif olarak işlenir.

Kötü yanları (ekrandan, 00:55:00): küçük parçalarda yavaştır, çünkü her çağrıda bütün sayaçlar sıfırlanır; bu yüzden algoritmada küçük boyutlar için quick sort çağrılır (insertion sort da olabilir). Rekürsiyon yüzünden çok sayıda küçük parça oluşur; bütün harfler farklıysa 2 boyutlu $N/2$ ayrı parça oluşur. İyi yanı: çoğu zaman bütün karakterlere bakılmaz. Hocanın örneklerinde 24 karakterden yalnız 19'u, değişken uzunluklu sözlük örneğinde 64 karakterden yalnız 19'u (yaklaşık yüzde 30) karşılaştırılmıştır.
<!-- BELİRSİZ: 19/24 ve 19/64 sayıları altyazıdan alındı; ilgili slaytın karesi yok. -->

### Sıralama algoritmalarının değerlendirilmesi

Değerlendirme ölçütleri (ekrandan, 01:05:00): performans (çalışma zamanı; karşılaştırma ve değiştirme sayısı, değiştirme yoksa dizi erişim sayısı), ekstra bellek (in-place: raftaki kitapları rafta sıralama; out-of-place: kitapları yere döküp sıralama) ve tekrar eden değerler (stable: tekrarlar çıktıda girdideki sırayla yer alır; unstable: yer garantisi yoktur).

Karşılaştırma tablosu (ekrandan, 01:15:00):

| Algoritma | Ort. karmaşıklık | İstikrarlı? | Yerinde? | Ekstra alan |
|---|---|---|---|---|
| Selection | $O(n^2)$ | Hayır | Evet | 1 |
| Insertion | $O(n^2)$ ($n^2/2$) | Evet | Evet | 1 |
| Shell | $O(n^2)$ ($n^{3/2}$) | Hayır | Evet | 1 |
| Merge | $O(n\lg n)$ | Evet | Hayır | $N$ |
| Quick | $O(n\lg n)$ ($1.39\,n\lg n$) | Hayır | Evet | $c\lg N$ |
| Radix LSD | $O(n)$ ($2nw$) | Evet | Hayır | $N+R$ |
| Radix MSD | $O(n)$ ($2nw$) | Evet | Hayır | $N+DR$ ($D$: fonksiyon yığını derinliği) |
| Heap | $O(n\lg n)$ ($2n\lg n$) | Hayır | Evet | 1 |

- **Ders sonrası not:** Hoca heap sort için "heap yapısından dolayı stable" dedi (01:13:49 civarı); slayttaki tabloda doğrusu "Hayır" yazar, heap sort stable değildir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
