# Ders 9 Genişletilmiş Notu: Substring Arama: Brute Force, Horspool, Boyer-Moore ve Rabin-Karp

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin konusu: algoritma tasarımı ve substring arama
- 2. Problemin tanımı
- 3. Substring aramanın uygulamaları
- 4. Brute force (kaba kuvvet) arama
- 5. Akan veri ve backup sorunu
- 6. KMP algoritmasının fikri
- 7. Boyer-Moore ailesine giriş
- 8. Horspool algoritması
- 9. Boyer-Moore algoritması
- 10. Rabin-Karp algoritması
- 11. Algoritmaların maliyet karşılaştırması
- 12. Örnek Sorular

## 1. Dersin konusu: algoritma tasarımı ve substring arama

Bu derste veri yapıları bir kenara bırakıldı ve algoritma tasarımı, yani bir problemi verimli çözmek için nasıl düşünüleceği üzerinde duruldu. Örnek problem olarak arama yöntemleri, özellikle de bir karakter katarının (string) içinde daha küçük bir parçanın (substring) aranması seçildi. Hoca, zaman ve uzay eksenlerinden birinde ödün verip diğerini iyileştirerek neler yapılabileceğini, hangi yaklaşımın hangi avantaj ve dezavantajları olduğunu tartışacağını söyledi.

Bu konuda genellikle dört temel algoritma anlatılır. Hoca bunlardan birini, KMP algoritmasını, ayrıntılı anlatmayacağını belirtti. Sebebi, KMP'nin örüntüyü bir sonlu durum makinesiyle modellemesi ve otomata konusunun bu derste işlenmemiş olmasıydı. KMP'nin ne yaptığı ve diğerlerinden farkı yine de konuşuldu.

"Substring" Türkçeye "alt karakter katarı" diye çevrilebilir, ama hoca çevirinin kötü olduğunu düşündüğü için İngilizce terimleri (substring, text, pattern) kullandı. String, bir alfabeden oluşan bir dizi olarak düşünülmelidir. Substring araması ise aynı alfabeyle yazılmış başka bir örüntüyü bu dizinin içinde aramaktır.

## 2. Problemin tanımı

Elimizde bir metin (text) vardır. Bu bir roman, bir işletim sisteminin kaynak kodları ya da bir virüsün genom dizilimi olabilir. Metnin uzunluğu $N$'dir. Bu metnin içinde uzunluğu $M$ olan başka bir metin, yani bir örüntü (pattern) aranır. Substring arama probleminde genellikle $N$, $M$'den çok çok büyüktür. Metin bir milyon ya da daha fazla karakterden oluşabilir.

Genom örneğinde alfabe dört harftir: A, T, G, C. Bu diziler çok uzundur. Bir kromozomun içinde 15, 20 ya da 50 uzunlukta bir dizinin DNA'nın hangi bölgesinde geçtiği aranabilir. Milyonlarca satırlık bir kaynak kodda `public` kelimesinin kaç kez geçtiğini saymak da aynı türden bir problemdir.

> **Ders sonrası not:** Hoca dört harfin "dört proteinle" kodlandığını ve RNA'da başka bir harfin geldiğini söyledi. Doğrusu: A, T, G, C proteinler değil nükleotit bazlarıdır (adenin, timin, guanin, sitozin); RNA'da timin (T) yerine urasil (U) bulunur.

Metnin bir dosyada durması da gerekmez. Bir yönlendirici (router) ya da anahtarlayıcı (switch) üzerinden geçen paketlerin başlıklarına ve taşıdığı veriye bakılıyor olabilir. Bu durumda aranan yer, başı ve sonu bilinmeyen, sonsuz uzunlukta akan bir veridir. Örüntü bulundukça bir olay tetiklenir, bir sayaç artırılır ya da bir yere kayıt yazılır. Böyle bir durumda algoritma akış hızına yetişmeli ve akan veri üzerinde çalışabilmelidir.

Bu yüzden substring arama tam bir zaman-uzay ödünleşimi (space and time trade-off) alanıdır. Zaman karmaşıklığından ya da uzay karmaşıklığından ödün verilerek, ya da girdi üzerinde belli değişiklikler yapılarak doğrusal zamanda çalışan algoritmalar geliştirilmeye çalışılır.

## 3. Substring aramanın uygulamaları

Hoca çevrimiçi ve çevrimdışı birçok uygulama örneği verdi:

- **Web araması:** Arama motoru, kullanıcının anahtar kelimelerini metin indeksleriyle eşleştirir.
- **Veritabanı sorguları:** Belirli bir alanın belirli bir değere eşit olduğu kayıtları getirmek bir eşitlik araması gerektirir.
- **İntihal tespiti:** Değişken adlarını değiştirmek gibi durumlar değil, bir cümlenin ya da paragrafın başka bir kaynaktan birebir alınıp alınmadığı aranır.
- **Adli bilişim (forensic):** Bir şüphelinin terabaytlık disk imajında bayt bayt belirli URL'ler, e-posta adresleri ya da kelimeler aranır. Kötü bir algoritmayla bu aylar sürebilir.
- **Spam filtreleme:** Spam e-postalarda belirli örüntüler vardır. Bunlar bazen harf yerine benzer görünen rakamlarla (O yerine 0, I yerine 1) yazılır; bütün olasılıklarla arama yapılır.
- **Elektronik gözetim:** Bir istihbarat birimi bütün internet trafiğini dinlemek ister, ama hakim gizlilik gerekçesiyle izin vermez. Yalnız belirli bir saldırı mesajını arayan, başka hiçbir bilgiyi tutmayan ve yazmayan, mesajı bulunca paketin nereden geldiğini bildiren bir makineye izin verilir. Bu, akan veride ve sınırlı bellekle arama ihtiyacını gösterir.
- **Webden bilgi çıkarımı:** Bir finans sayfasının HTML kodunda "Last Trade:" ifadesi bulunur ve ondan sonra gelen ilk kalın etiketlerin (`<b>...</b>`) arasındaki değer alınır (ekrandan, 00:20:00).

## 4. Brute force (kaba kuvvet) arama

### 4.1 Yöntem

Akla ilk gelen çözüm iç içe iki döngüdür. Buna kaba kuvvet substring araması (brute force substring search) denir. Örüntünün başlangıcı metnin ilk karakterine hizalanır ve karşılaştırılır. Eşleşirse örüntünün ikinci, üçüncü, ..., $M$. karakterleri de sırayla kontrol edilir. Hepsi eşleşirse örüntü bulunmuştur. Bir yerde eşleşmezse örüntü bir karakter sağa kaydırılır ve aynı işlem tekrarlanır. Sona kadar gidildiği hâlde $M$ karakterlik bir eşleşme bulunamazsa örüntü metinde yoktur.

Bulunca ne yapılacağı uygulamaya bağlıdır: hemen çıkılabilir ya da geçiş sayısı sayılacaksa aramaya devam edilir. Hoca, Java'daki `String.indexOf` metodunun bu yöntemle, baştan başlayıp birer kaydırarak yazıldığını söyledi.

Hocanın elle çizdiği akış diyagramı şöyledir (ekrandan, 00:25:00):

```text
BAŞLA
Girdi: N, T[N], M, P[M]
i = 0'dan N-M'ye kadar (adım 1):
    j = 0
    j < M ve P[j] = T[i+j] olduğu sürece:
        j = j + 1
    j = M ise: i konumunda bulundu (i döndür / yazdır)
DUR
```

Hoca, bulunduğunda bir bayrağın doğru yapılabileceğini, döngüden çıkınca bayrağa bakılarak "$i$ konumunda bulundu" ya da "bu metinde bu örüntü yok" yanıtının döndürülebileceğini söyledi.

### 4.2 Basit örnekler

ACAABC metninde AAB aranır. İlk hizalamada A tutar, C ile A tutmaz; bir kaydırılır. C ile A tutmaz; bir kaydırılır. Üçüncü hizalamada A, A ve B tutar. $M = 3$ karakter eşleştiği için örüntü 2. indiste bulunmuştur. Sonrasında aramaya devam edilirse A tutar, sonraki tutmaz ve bir kaydırılarak devam edilir.

"THIS IS A SIMPLE EXAMPLE" cümlesinde SIMPLE aranır. T, H ve I ile S karşılaştırılır, tutmaz. Dördüncü karakter S tutar, ama ardından gelen boşluk I ile tutmaz; bir kaydırılır. Benzer şekilde ikinci "IS" kelimesindeki S de tutar, ardından tutmaz. Sonunda S, I, M, P, L, E'nin altısı da tutar ve SIMPLE kelimesinin başladığı 10. indis döndürülür.

**Soru:** S tuttuktan sonra I tutmadığında neden en baştan dönüp T ile karşılaştırmadık? **Cevap:** O konumları zaten geçtik. Örüntünün ilk karakteri S o konumlarda tutmadığı için o hizalamalar elendi. Bir hizalamada S tuttuktan sonra ikinci karakter tutmazsa örüntüyü bir sağa kaydırıp yeni hizalamada yine örüntünün başından karşılaştırırız.

### 4.3 En kötü durum

Metin ve örüntü tekrarlı olduğunda en kötü durum oluşur. Basitlik için iki harfli bir alfabe alınır: metin AAAAAAAAAB, örüntü AAAAB (ekrandan, 00:30:00).

| $i$ | $j$ | $i+j$ | Durum |
|---|---|---|---|
| 0 | 4 | 4 | dört A tuttu, B tutmadı |
| 1 | 4 | 5 | dört A tuttu, B tutmadı |
| 2 | 4 | 6 | dört A tuttu, B tutmadı |
| 3 | 4 | 7 | dört A tuttu, B tutmadı |
| 4 | 4 | 8 | dört A tuttu, B tutmadı |
| 5 | 5 | 10 | beş karakter tuttu, eşleşme |

Her hizalamada $M$ karşılaştırma yapılır ve her seferinde son karakter tutmaz. $N$ adımın her birinde $M$ karşılaştırma yapıldığı için karmaşıklık $O(MN)$ olur. $M$ 3-5 gibi küçük bir sayıysa sorun değildir. Ama 1000 karakterlik bir metinde 500 karakterlik bir örüntü aranıyorsa (örneğin intihal tespitinde) maliyet karesel düzeye yaklaşır. Bu durum özel olarak oluşturulmuş bir örnektir; gerçek hayatta pek görülmez.

## 5. Akan veri ve backup sorunu

Brute force ileri doğru arar, ama veri akıyorsa sorun çıkar. Diyelim ki dört karakter tuttu ve beşincisi tutmadı. Örüntüyü bir sağa kaydırmak için bu dört karaktere geri dönmek gerekir. Bu yüzden o karakterleri bir ön bellekte (buffer) tutmak zorunda kalırız (ekrandan, 00:35:00).

```text
A A A A A A A A A A A A A A A A A A A A A A
              A A A A A B        (son A ile B tutmadı)
                <  =  =  =       backup (bir sağa kaydır)
                A A A A A B ...
```

Slayttaki sonuç: $M$ karakteri ön bellekte tutmamız gerekir. Bu dört karakterin hemen ötesine atlanamaz, çünkü aradaki konumlardan birinde bir eşleşme başlıyor olabilir. Bu yüzden birer birer kaydırarak, hiçbir eşleşmeyi kaçırmadığımızı garanti ederek ilerleriz.

Gerçek hayattaki birçok uygulamada geriye dönüp kaldığımız yerden devam edemeyiz. Hoca bunu yine hakim benzetmesiyle anlattı: Hakim, örüntüden küçük olduğu için birkaç karakterin geçici olarak tutulmasına izin verebilir, ama iş bitince silinmesini ister. Bazı uygulamalarda ise hiç backup tutulmasına izin verilmez; yalnız ileri bakılabilir. Bu durumda brute force kullanılamaz.

Hoca backup'ı daha açık gösteren ikinci bir brute force döngüsü de gösterdi. Bu döngüde $i$ ve $j$ birlikte sıfırdan başlar. Döngü $i < N$ ve $j < M$ olduğu sürece döner ve $i$ her adımda bir artar. Karakterler eşleşirse $j$ artırılır. Eşleşmezse $i$, $j$ kadar geri alınır ve $j$ sıfırlanır; böylece örüntünün en başından tekrar aranır. Döngüden $j = M$ ile çıkılırsa eşleşme $i - M$ indisinden başlar, değilse örüntü yoktur. C'de `for` döngüsünde iki sayaç birlikte kullanılabileceği gösterildi. Karmaşıklık yine $O(MN)$'dir, ama "$i$'yi $j$ kadar geri al" adımı backup'ı daha açık gösterir. <!-- BELİRSİZ: Bu ikinci döngünün slaytı karelerde yok; yapı altyazıdaki anlatımdan aktarıldı, geri alma ifadesinin tam biçimi doğrulanamadı. -->

## 6. KMP algoritmasının fikri

Backup tutmaya hiç izin yoksa, karesel zamandan iyi, $M+N$ mertebesinde doğrusal zamanda çalışmayı garanti eden bir algoritma vardır: KMP (Knuth-Morris-Pratt). Hoca, Knuth ile Pratt'ın birlikte, Morris'in ise onlardan bağımsız olarak aynı algoritmayı aynı dönemde bulduğunu, bu yüzden iki çalışmanın birleştirildiğini anlattı.

KMP, brute force'un üzerine zaman-uzay ödünleşimini getirir. Biraz daha fazla yer harcanarak örüntü hakkında bir ön işleme yapılır. KMP örüntüyü bir sonlu durum makinesine çevirir. Örneğin AAAAB gibi bir örüntüde A'dan A'ya, A'dan B'ye geçilebileceği ama B'den A'ya geçilemeyeceği modellenir ve bu bir DFA, yani bir geçiş matrisi olarak tutulur. Sonra metin üzerinde soldan sağa tek bir geçiş yapılır ve yalnız bu geçişler kullanılır. Hep ileri gidildiği için backup gerekmez. Bu yüzden akan internet verisi üzerinde arama yapılıyorsa KMP kullanılmalıdır.

Genel ders şudur: Zamanı iyileştirmek gerekiyorsa girdiyi manipüle edebiliriz. Girdiyi farklı bir veri yapısında tutabilir ya da ondan yeni özellikler, farklı bir gösterim çıkarıp bunları algoritmada kullanabiliriz.

## 7. Boyer-Moore ailesine giriş

Örüntü boyunu aşmayacak kadar bir backup'a izin varsa brute force kullanılabilir. Ama brute force'u doğrusal zamana yaklaştıran, yine zaman-uzay ödünleşimini kullanarak örüntüyü ön işleyen daha akıllı algoritmalar da vardır. Bunların temeli Boyer-Moore algoritmasıdır. Hoca Boyer-Moore'un 1976'da çalışılıp 1977'de yayımlandığını, Horspool'un ise 1980'de çıktığını söyledi.

İki algoritma da özel olarak oluşturulmuş en kötü durumlarda $M \cdot N$ mertebesinde, ama genellikle $M + N$ mertebesinde çalışır. Hoca terimleri de hatırlattı: çarpım mertebesindekilere karesel (kuadratik), üçlü çarpımlara kübik denir; $M + N$ gibi toplamsal bir mertebe ise doğrusal ya da doğrusala yakın zamandır.

Boyer-Moore daha temel ve daha eskidir, ama ön işleme adımları biraz kafa karıştırıcı olduğu için uygulaması daha karmaşıktır. Boyer-Moore iki farklı ölçüt hesaplar ve hangisi daha kârlıysa onu kullanır. Horspool ise bu ölçütlerden birinin pratikte nadiren işe yaradığını görüp yalnız sık karşılaşılanı uygular. Yani Horspool, Boyer-Moore'un bir adımı çıkarılmış, basitleştirilmiş hâlidir.

> **Hocanın vurgusu:** Boyer-Moore, Horspool ve "Boyer-Moore-Horspool" adları internette (hazır kod sitelerinde bile) sık karıştırılır. Boyer-Moore diye verilen kod aslında Horspool, Boyer-Moore-Horspool diye verilen kod aslında Boyer-Moore olabilir.

Hoca, bir söylentiye göre bir işletim sisteminin dosya sistemi aramalarını kodlayanların Boyer-Moore'u karmaşık bulup brute force yazdığını anlattı. Günümüzde ise birçok metin düzenleyici Horspool ya da Boyer-Moore kullanır.

## 8. Horspool algoritması

### 8.1 Temel fikir

Horspool, eşleşmeyen karakter sezgisi (bad character heuristic) olarak da bilinir (ekrandan, 00:40:00). Brute force'tan farkı, örüntünün karakterlerini soldan sağa değil sağdan sola taramasıdır; yani önce örüntünün son karakteri karşılaştırılır.

Bunun sebebi şudur: Metinde karşılaştırılan karakter örüntüde hiç yoksa, bu karakteri içeren hiçbir hizalama eşleşemez. Bu durumda örüntü bütün boyu kadar, tek seferde sağa kaydırılabilir ve ön bellek de boşaltılabilir. Brute force'ta yalnız birer birer ilerleyebiliyorduk. Karakter örüntüde varsa ya da tekrar ediyorsa 1, 3 ya da 5 gibi belli bir $X$ kadar kaydırılabilir. Ortalamada her adımda 1'den fazla, bazen $M$ kadar ilerlendiği için karmaşıklık $M \cdot N$'den $M + N$'ye doğru çekilir.

Sorun $X$'in ne olacağıdır. Altışar altışar ilerlemek bir eşleşmeyi kaçırmaya yol açabilir. Bir eşleşmeyi kaçırmamayı garanti ederek olası en büyük ilerlemeyi yapmak gerekir. Horspool bunun için örüntüden önceden bir arama tablosu (lookup table) oluşturur. Buna kötü eşleşme tablosu (bad match table) denir: "eşleşmiyorsa şu kadar kaydır." Slayttaki özet: genellikle doğrusal zaman, en kötü durumda karesel.

### 8.2 Kaydırma durumları

Metinde karşılaştırılan karaktere $c$ denir. Örnek örüntü BARBER'dır (İngilizcedeki berber).

- **Durum 1:** $c$ örüntüde yoktur. Örüntü boyu kadar, yani 6 karakter kaydırılır. Brute force'a göre 2., 3., 4., 5. ve 6. karşılaştırmalardan kurtulunur.
- **Durum 2:** $c$ örüntüde vardır ama son karakter değildir (örneğin $c$ = B, son karakter R ile tutmaz). Hemen 6 kaydırılırsa, ileride örüntünün B'si bu B ile hizalanıp bir BARBER oluşabilecekken kaçırılır. Bunu önlemek için $c$'nin örüntüdeki en sağdaki konumu (rightmost occurrence) bulunur. BARBER'da B 0. ve 3. indiste vardır; 3. indisteki B metindeki B ile hizalanacak şekilde 2 karakter kaydırılır. Kazanç azdır ama yine de birkaç karşılaştırma atlanır.
- **Durum 3:** Sağdan birkaç karakter eşleşmiştir, ardından örüntünün kalan karakterlerinde bulunmayan bir karakter gelmiştir. Örüntü LEADER, metin parçası MER olsun: R ve E tutar, M tutmaz. Durum 1'e benzer şekilde örüntü boyu kadar kaydırılır (ekrandan, 01:05:00). Üç karşılaştırma yapıldı ama 6 karakter ileri atlandı.
- **Durum 4:** Sağdan birkaç karakter eşleşmiştir ve uyuşmayan karakter örüntüde başka yerde geçer. Örüntü REORDER olsun: R tutar, ardından A tutmaz. R örüntünün başka yerlerinde de geçtiği için hemen sona atlanırsa o R yüzünden oluşabilecek bir eşleşme kaybedilebilir. Horspool basit olsun diye tek bir şeye bakar: son karakterin hizasındaki R'nin bir sonraki en sağdaki konumuna göre 3 kaydırır. Aslında A örüntüde olmadığı için daha fazla kaydırılabilirdi, ama Horspool bunu değerlendirmez.

Sağdan sola bakmak, bir anda $M$ kadar ileri atılabilmeyi sağlar. Bu yüzden Horspool sağdan sola ilerler.

### 8.3 Kaydırma tablosu (bad match table)

Kaydırma miktarını her seferinde örüntüye bakıp hesaplamak yerine baştan hesaplayıp bir tabloda tutabiliriz (ekrandan, 01:10:00). Bu tam olarak girdi manipülasyonudur. Tablonun bütün alfabe için oluşturulması gerekir, çünkü metinde alfabenin herhangi bir karakteri gelebilir. Pratikte yalnız örüntüdeki karakterler tutulup "diğer bütün karakterler için $m$" de denebilir.

```text
ALGORITHM ShiftTable(P[0..m-1])
// Horspool ve Boyer-Moore algoritmalarında kullanılan kaydırma tablosunu doldurur
// Girdi: örüntü P[0..m-1] ve olası karakterlerin alfabesi
// Çıktı: alfabenin karakterleriyle indislenen, kaydırma miktarlarıyla dolu Table[0..size-1]
for i <- 0 to size - 1 do Table[i] <- m      // kalan bütün karakterler
for j <- 0 to m - 2 do Table[P[j]] <- m - 1 - j
return Table
```

Önce bütün tabloya $m$ yazılır: örüntüde olmayan karakterler için olabilecek en büyük kaydırma örüntü boyudur. Sonra örüntü soldan sağa, $m-2$. indise kadar dolaşılır ve her karakterin yerine $m - 1 - j$ yazılır. Bu değer, karakterin örüntünün sonuna olan uzaklığıdır. Soldan sağa gidildiği için tekrar eden bir karakterde en sağdaki konumun değeri, öncekinin üzerine yazılarak tabloda kalır. Tablo $m$ adımda kolayca oluşturulur.

### 8.4 Arama adımları

Hoca arama algoritmasını şöyle anlattı: Önce kaydırma tablosu oluşturulur. $i$, $m-1$'e getirilir; yani örüntünün sağ ucu metinde $m-1$. konuma hizalanır. $i \le n-1$ olduğu sürece: eşleşen karakter sayısı $k$ sıfırlanır; $k \le m-1$ ve örüntünün sağdan $k$. karakteri metnin $i-k$. karakterine eşit olduğu sürece $k$ artırılır. $k = m$ ise örüntü bulunmuştur. Değilse $i$, metindeki $T[i]$ karakterinin tablo değeri kadar sağa kaydırılır. Metnin sonuna gelinip bulunamazsa $-1$ döndürülür.

> **Ders sonrası not:** Altyazıda bulunan konumun "$i - m - 1$" olarak döndürüldüğü geçiyor. Örüntünün son karakteri $i$. konumda olduğuna göre başlangıç indisi $i - m + 1$'dir; söylenen büyük olasılıkla budur.

Sözel özet: $m$ uzunluğunda örüntü verilir. Alfabe için bad match tablosu oluşturulur. Örüntü metnin başına hizalanır. Bir eşleşme bulunana ya da metnin sonuna gelinene kadar şu tekrarlanır: örüntünün son karakterinden başlayarak $m$ eşleşme bulunana ya da bir uyuşmazlık olana kadar karşılaştır; uyuşmazlıkta tablodan okunan değer kadar sağa kaydır.

### 8.5 BARBER örneği

Alfabe İngiliz alfabesinin büyük harfleri ve boşluk karakteridir (ekrandan, 01:15:00):

| $c$ | A | B | C | D | E | F | ... | R | ... | Z | boşluk |
|---|---|---|---|---|---|---|---|---|---|---|---|
| $t(c)$ | 4 | 2 | 6 | 6 | 1 | 6 | 6 | 3 | 6 | 6 | 6 |

A 1. indiste, son karaktere 4 uzaklıktadır. B'nin en sağdaki konumu 3. indis olduğu için 2'dir. R iki kez geçer, ama son R işlenmediği için 2. indisteki R'ye göre 3'tür. E 1'dir. Örüntüde olmayan bütün karakterler 6'dır.

Metin: `JIM_SAW_ME_IN_A_BARBERSHOP` (alt çizgiler boşluktur). Adımlar (ekrandan, 01:20:00):

1. Örüntü metnin başına hizalanır. Son karakter R ile metindeki A karşılaştırılır, tutmaz. $t(A) = 4$, 4 kaydırılır.
2. Metindeki E ile R tutmaz. $t(E) = 1$, 1 kaydırılır.
3. Metindeki boşluk ile R tutmaz. $t(\text{boşluk}) = 6$, 6 kaydırılır.
4. Metindeki B ile R tutmaz. $t(B) = 2$, 2 kaydırılır.
5. R ile R tutar, ardından A ile E tutmaz. Hoca önce "A'yı 4 kaydır" der gibi oldu, sonra düzeltti: tabloya bakılacak karakter son konumdaki R'dir, $t(R) = 3$, 3 kaydırılır.
6. R, E, B, R, A, B sırayla tutar. $m = 6$ eşleşme bulundu; BARBER 16. indiste başlar.

Bulunduktan sonra uygulamaya göre çıkılabilir ya da geçiş sayısını saymak için aramaya devam edilebilir.

**Soru:** Örüntü BARBAR olsaydı tablo nasıl olurdu? **Cevap:** A için en sağdaki konum (son karakter hariç) 4. indis olduğundan değer 1 olurdu. Hoca, örüntünün içinde BAR gibi tekrar eden alt örüntüler olduğunda daha fazla kaydırmanın mümkün olduğunu, Horspool'un atladığı ama Boyer-Moore'un kullandığı fikrin tam olarak bu olduğunu söyledi.

### 8.6 TOOTH için tablonun adım adım oluşturulması

Değer = uzunluk − 1 − indis. Uzunluk aranan örüntünün uzunluğu, indis karakterin örüntüdeki 0'dan başlayan indisidir. Örüntüde olmayan bütün karakterlerin değeri uzunluktur (ekrandan, 01:25:00). Örüntü TOOTH, uzunluk 5, indisler 0-4:

- $j = 0$, T: $5 - 1 - 0 = 4$.
- $j = 1$, O: $5 - 1 - 1 = 3$.
- $j = 2$, O: $5 - 1 - 2 = 2$. Daha sağda bir O daha olduğu için 3'ün üzerine yazılır.
- $j = 3$, T: $5 - 1 - 3 = 1$. 4'ün üzerine yazılır.
- H son karakterdir ve döngü $m-2$'ye kadar gittiği için işlenmez. Formül uygulansaydı $5 - 1 - 4 = 0$ çıkardı; sıfır kaydırma yapılamaz. H örüntüde başka yerde geçmediği için değeri 5'tir.

| Harf | T | O | H | * (diğerleri) |
|---|---|---|---|---|
| Değer | 1 | 2 | 5 | 5 |

Hoca slayttaki yıldızın "T, O, H dışındaki bütün karakterler" demek olduğunu açıkladı.

### 8.7 TOOTH araması

Metin `TRUSTHARDTOOTHBRUSHES` (boşluklar kolaylık için kaldırıldı). Adımlar (ekrandan, 01:30:00):

1. TOOTH metnin başına konur. Son karakter H ile metindeki T tutmaz. $t(T) = 1$, 1 kaydırılır.
2. Sağdan H tutar, T tutar, S ile O tutmaz. Son konumdaki karakter H'dir; $t(H) = 5$, 5 kaydırılır.
3. Metindeki O ile H tutmaz. $t(O) = 2$, 2 kaydırılır.
4. Metindeki T ile H tutmaz. $t(T) = 1$, 1 kaydırılır.
5. H, T, O, O, T sırayla tutar; $m = 5$ eşleşme. TOOTH 9. indiste bulunur.

Sağdan sola arandığı için Horspool da en fazla $m-k$ karakterlik bir backup'a ihtiyaç duyar. Bu, akan veride kullanımını engelleyen zayıf noktasıdır. Örüntü boyu kadar backup'a izin varsa Horspool kullanılabilir.

### 8.8 Bir öğrenci sorusu: hangi karakterin değeriyle kaydırılır?

Bir öğrenci, örüntü THOTH olsaydı ve metinde "...STH" gelseydi ne olacağını sordu: S'de uyuşmazlık olunca S örüntüde olmadığı için 5 kaydırılırsa, eşleşmiş olan TH ile başlayabilecek bir eşleşme kaçmaz mı? Hoca önce tabloyu yeniden oluştururken karıştı, sonra şunu netleştirdi: Kaydırma, uyuşmayan karakterin değil, metinde örüntünün son karakterinin hizasındaki karakterin tablo değeri kadardır. BARBER örneğinde de A tutmadığında R'nin değeriyle kaydırılmıştı.

THOTH için tablo: T ($j=0$) önce 4, H ($j=1$) $5 - 1 - 1 = 3$, O ($j=2$) 2, T ($j=3$) 1 olur; son H işlenmez. Sonuç: T=1, O=2, H=3, diğerleri 5. Bu örnekte S tutmadığında son konumdaki H'nin değeri 3 olduğu için 3 kaydırılır ve TH'nin, en azından H'nin kaybolmaması garanti edilir.

**Soru:** Yani eşleşmediği durumda son karakterin kaydırma değerini mi alıyoruz? **Cevap:** Evet, verilen sözde kod da doğrudan böyle çalışır. Uyuşmayan karakterin değeri kadar kaydırılırsa, THOTH örneğinde görüldüğü gibi eşleşmiş karakterlerden doğabilecek bir eşleşme kaybedilir.

Hoca bu örnekte aslında daha fazla kaydırılabileceğini de belirtti: TH zaten kontrol edildiğine ve örüntüde tekrar ettiğine göre onun da ötesine geçilebilirdi. Buna iyi son ek (good suffix) denir ve Boyer-Moore'un Horspool'a eklediği şey tam olarak budur.

### 8.9 Horspool'un karmaşıklığı

En kötü durum, girdi tamamen A ve örüntü BAAAAA gibi tersten tekrarlı ve tek uyuşmayan karakter içeren bir dizi olduğunda oluşur (ekrandan, 01:40:00). Sağdan her seferinde beş A tutar, B tutmaz ve son konumdaki A yüzünden yalnız 1 kaydırılır. Algoritma brute force'a döner ve $O(nm)$ olur. Bu daha çok test için oluşturulabilecek bir durumdur.

En iyi durumda her seferinde $m$ kadar ileri atlanır. Ortalama ise alfabe boyutuyla ilişkilidir. 1, 3, 5, $m$ gibi atlamalar sayesinde Horspool pratikte doğrusala yakın çalışır. Slayttaki son madde: Esasen Horspool, öncüsü olan Boyer-Moore'un basitleştirilmiş hâlidir.

> **Ders sonrası not:** Hoca ve slayt en iyi durumu "$m/n$" olarak verdi. Her adımda $m$ karakter atlanırsa yaklaşık $n/m$ hizalama yapılır, yani en iyi durum $O(n/m)$'dir. Dersin sonundaki karşılaştırma tablosunda da tipik değer $N/M$ olarak geçer.

## 9. Boyer-Moore algoritması

### 9.1 İki kaydırma ölçütü

Boyer-Moore da bad match tablosunu kullanır, ama üzerine ikinci bir sezgi ekler: iyi son ek sezgisi (good suffix heuristic). Yani girdiden iki ayrı ilerleme tablosu oluşturulur: bad match ve good suffix. Kaydırma kararında hangisi daha kârlıysa, yani hangisi daha büyükse o kullanılır.

Örüntünün son karakteri metindeki $c$ ile hiç eşleşmezse ($k = 0$) Horspool gibi davranılır. Sağdan $0 < k < m$ karakter eşleşip ardından $c$'de uyuşmazlık olursa iki değere bakılır:

- **$d_1$ (bad symbol shift):** $c$ tabloda yoksa örüntü $c$'nin ötesine geçirilir. Genel olarak $t_1(c) - k$ kadar kaydırılır: tablodaki değerden eşleşen karakter sayısı çıkarılır.
- **$d_2$ (good suffix shift):** Eşleşen son ekin örüntüdeki tekrarına göre hesaplanır.

### 9.2 $d_1$ örnekleri

Örüntü BARBER (ekrandan, 01:45:00):

- Metinde SER gelsin. R ve E tutar ($k = 2$), S tutmaz. S örüntüde yok: $d_1 = t_1(S) - 2 = 6 - 2 = 4$. Horspool burada son konumdaki R yüzünden 3 kaydırmıştı. Yani bu örnekte bir adım fazla kaydırma sağlanır.
- Metinde AER gelsin. R ve E tutar, A tutmaz. A örüntüde var: $d_1 = t_1(A) - 2 = 4 - 2 = 2$. Böylece A yüzünden fazla ilerleyip bir eşleşmeyi kaçırmamak garanti edilir.

$t_1(c) - k$ bazen sıfır, hatta negatif olabilir. O zaman örüntü sola kaydırılmaya çalışılır, hep aynı yerde aranır ve ilerlenemez. Bu yüzden Boyer-Moore'da bir düzeltme yapılır: değer pozitifse o kadar, değilse brute force gibi 1 adım ilerlenir:

$$d_1 = \max\{t_1(c) - k,\ 1\}$$

### 9.3 Good suffix tablosu

Sondan $k > 0$ karakter eşleşirse bu $k$ uzunluktaki parçaya son ek denir ve suff(k) diye gösterilir (ekrandan, 01:50:00). Bad match tablosunda olduğu gibi, örüntünün $1, \dots, m-1$ uzunluktaki bütün son ekleri için ne kadar kaydırılabileceği hesaplanıp good suffix tablosu doldurulur. Önündeki karakteri farklı olan bir suff(k)'nın örüntü içinde başka bir yerde geçtiğini varsayalım. Bu durumda örüntü, $k$ uzunluktaki son ekin tekrarını geçecek kadar ($d_2$ kadar) kaydırılabilir.

Örüntü ABCBAB:

- $k = 1$: son ek B'dir. B örüntüde 3. indiste de geçer; bu bad match'teki en sağdaki konumla aynıdır ve 2 kaydırılabilir.
- $k = 2$: son ek AB'dir. AB örüntünün başında da geçer. AB sayesinde 2 yerine 4 karakter ilerlenip baştaki AB metindeki AB'ye hizalanabilir; bir eşleşme kaybı da önlenir.

Son ekin tekrarı yoksa ne olur? $k = 3$ için BAB örüntüde tekrar etmez. İlk akla gelen, örüntü boyu kadar kaydırmaktır, ama bu her zaman doğru değildir. Metin "...ABCBAB" gibi devam ediyorsa ve sonda BAB eşleşmişse, 6 kaydırmak eşleşen AB ile başlayabilecek bir ABCBAB'yi kaçırır. Bu yüzden son ekin sonunu oluşturan en uzun ön ek ($l < k$) kadar hizalanacak şekilde kaydırılır. ABCBAB'de AB hem ön ek hem son ek olduğu için $k = 3, 4, 5$ (BAB, CBAB, BCBAB) için de en fazla 4 kaydırılabilir.

| $k$ | son ek | $d_2$ |
|---|---|---|
| 1 | B | 2 |
| 2 | AB | 4 |
| 3 | BAB | 4 |
| 4 | CBAB | 4 |
| 5 | BCBAB | 4 |

Hoca, tekrar etmeyen son eke ulaşıldıktan sonra tablonun aynı değerle devam ettiğini söyledi.

### 9.4 Kaydırma kararı

Bad-Match-Table ve Good-Suffix Table vardır; ne kadar kaydırılacağına "hangisi daha kârlıysa o kadar" diye karar verilir (ekrandan, 01:55:00):

$$d = \begin{cases} d_1 & k = 0 \\ \max\{d_1,\ d_2\} & k > 0 \end{cases} \qquad d_1 = \max\{t_1(c) - k,\ 1\}$$

Yani $d_2$ büyükse $d_2$ kadar, değilse $d_1$ kadar kaydırılır. $d_1$ ise ya tablo değerinden gelen miktardır ya da en kötü durumda 1'dir. Sonuç olarak iki değere bakılarak üç seçenekli bir ilerleme kararı verilir.

### 9.5 BAOBAB örneği

Örüntü BAOBAB, metin `BESS_KNEW_ABOUT_BAOBABS` (ekrandan, 02:05:00). Hoca BAOBAB'ın bir hayvan mı ağaç mı olduğunu karıştırdığını söyleyip güldü.

Bad match tablosu:

| $c$ | A | B | C | D | ... | O | ... | Z | boşluk |
|---|---|---|---|---|---|---|---|---|---|
| $t_1(c)$ | 1 | 2 | 6 | 6 | 6 | 3 | 6 | 6 | 6 |

> **Ders sonrası not:** Hoca tabloyu anlatırken A için "2 kaydıracak" dedi. Slaytta ve hesapta doğrusu 1'dir: A, 4. indiste son karaktere 1 uzaklıktadır ($6 - 1 - 4 = 1$).

Good suffix tablosu:

| $k$ | son ek | $d_2$ |
|---|---|---|
| 1 | B | 2 |
| 2 | AB | 5 |
| 3 | BAB | 5 |
| 4 | OBAB | 5 |
| 5 | AOBAB | 5 |

$k = 1$ için B'nin tekrarı iki uzaklıktadır; bad match ile aynı değeri verir, bir kazanç yoktur. AB ise tekrar etmez, ama AB eşleştiyse baştaki B metindeki son B'nin yerine getirilebilir; yani 5 kaydırılabilir. Böylece 2 yerine 5 adım ilerlenir, 3 karakterlik kazanç sağlanır. BAB, OBAB ve AOBAB eşleşmelerinde de baştaki B oraya taşınacağı için 5 kaydırılır.

Arama (ekrandan, 02:10:00 ve 02:15:00):

1. Son karakter B ile metindeki K karşılaştırılır, tutmaz ($k = 0$). K örüntüde yok: $d_1 = t_1(K) - 0 = 6$. $k = 0$ olduğu için $d_2$ kullanılmaz. 6 kaydırılır.
2. Sağdan B ve A tutar ($k = 2$), boşluk ile B tutmaz. Yalnız Horspool olsaydı son konumdaki B yüzünden 2 kaydırılacaktı. $d_1 = t_1(\text{boşluk}) - 2 = 6 - 2 = 4$, $d_2 = 5$ (AB eşleşmesi). $\max(4, 5) = 5$; 5 kaydırılır.
3. B tutar ($k = 1$), boşluk ile A tutmaz. $d_1 = 6 - 1 = 5$, $d_2 = 2$. $\max(5, 2) = 5$; 5 kaydırılır.
4. B, A, O, B, A, B sırayla tutar. BAOBAB 16. indiste bulunur.

Boyer-Moore'un ön işlemesi daha fazladır: bad match tablosuna ek olarak good suffix tablosu oluşturulur ve her uyuşmazlıkta iki değer hesaplanıp büyüğü alınır. Ama bu sayede bu örnekte 2. adımda 1, 3. adımda 3 karakter fazladan ilerlendi.

### 9.6 Soru: hepsi eşleşince ne kadar kaydırılır?

**Soru:** Örüntünün bütün karakterleri eşleşince ne kadar kaydırıyoruz? **Cevap:** Hoca bunun güzel bir soru olduğunu söyledi. Örüntü bulunduğu için kendisi kadar kaydırmak akla gelir, ama örüntü tekrarlıysa bir eşleşme kaçabilir. Hoca bunu bir A ve B dizisi (ekranda AAAAABAAABAAAA... metni ve BAAAA) üzerinde düşündü. Sonunda yine $d_1$ ve $d_2$'ye bakılacağını, hangisi büyükse o kadar kaydırılacağını, tekrarlı örüntülerde bunun son ek kadar olacağını söyledi.

Ardından bir öğrencinin sohbete yazdığı, içinde BARBAR'ın art arda geçtiği bir metinde BARBAR arandı. Hoca, bir BARBAR bulunduktan sonra good suffix yüzünden 3 kaydırılacağını, böylece metindeki dört BARBAR'ın da bulunacağını gösterdi. <!-- BELİRSİZ: Öğrencinin yazdığı metnin tamamı karelerde okunmuyor; yalnız sonuç (dört eşleşme, 3'lük kaydırmalar) aktarıldı. -->

Hoca, Horspool ve Boyer-Moore'un C ya da başka dillerdeki kodlarının internette bol miktarda bulunduğunu söyledi. Kodları kendiniz yazmanızı, yazmasanız bile hazır kodları alıp BARBAR gibi girdilerle saydırıp üzerinde çalışmanızı önerdi. Brute force'u da kodlayıp denemek faydalı olacaktır.

### 9.7 Ara özet: hangi algoritma ne zaman?

Brute force'tan sonra KMP'nin neden ayrıntılı işlenmediği tekrar hatırlatıldı. Backup kesinlikle tutulmayacaksa KMP'den başka (temel algoritmalar arasında) şans kalmaz. Horspool daha basit, Boyer-Moore biraz daha zordur. IDE'ler ve metin düzenleyicilerdeki bul-değiştir işlemlerinin büyük çoğunluğu standart olarak Boyer-Moore kullanır. Metin uzadıkça arama süresi $n$'ye bağlı olarak uzar, ama karesel değil doğrusal sürelerde sonuç alınır.

## 10. Rabin-Karp algoritması

### 10.1 Fikir

Rabin-Karp hash tabanlı bir algoritmadır. Bu ders kapsamında hash fonksiyonları, matematik temelleri ve analizleri işlenmediği için hoca algoritmayı çok ayrıntıya girmeden, çok basit bir hash fonksiyonuyla anlattı. Rabin-Karp'ın güzelliği ileri doğru çalışması ve çok fazla backup gerektirmemesidir.

> **Ders sonrası not:** Hoca Rabin-Karp'ın yılını emin olmadan 1977-78 olarak söyledi. Algoritma büyük olasılıkla 1987'de yayımlanmıştır.

Fikir, metni doğrudan aramak yerine imzasını aramaktır (ekrandan, 02:20:00). Örüntünün bir imzası, yani bir hash fonksiyonu çıktısı hesaplanır. Sonra metin üzerinde kaydıra kaydıra her pencerenin hash'i oluşturulur ve örüntünün hash'iyle karşılaştırılır. Bu yalnızca iki sayının eşit olup olmadığına bakmaktır. İmzalar tutuyorsa örüntü o konumda büyük olasılıkla vardır.

Hash çıktıları tekil olmak zorunda değildir; özellikle hash fonksiyonu iyi seçilmezse farklı girdiler aynı imzayı verebilir (çakışma). Bu yüzden hash'i eşleşen parça, örüntüyle $m$ karakter boyunca birebir karşılaştırılır. Birebir eşitse bulundu denir, değilse devam edilir. Metinde birden fazla örüntü aranacaksa Rabin-Karp, hash çıktılarını sayısal olarak karşılaştırdığı için çok daha verimli çalışır.

Karmaşıklık: Ön işleme $O(m)$'dir. En kötü durumda öyle kötü bir hash fonksiyonu seçilmiştir ki (örneğin mod 1) imzalar sürekli çakışır ve her seferinde $m$ karakter yeniden karşılaştırılır; maliyet $O(mn)$'ye çıkar. Hash fonksiyonu düzgün seçilirse bu olası değildir ve genellikle $O(m+n)$ mertebesinde, doğrusal kalınır.

### 10.2 Çalışma biçimi ve basit hash

Her metin pozisyonu için kaydırmalı olarak hash değeri hesaplanır ve örüntünün hash'iyle karşılaştırılır (ekrandan, 02:30:00). Eşleşen hash bulununca örüntü metinle karşılaştırılır. Örüntüyü bir daha karşılaştırmak istemiyorsak, alfabeye ve girdi boyutuna uygun, çakışma olmayacağını garanti eden bir hash fonksiyonu seçmemiz gerekir. Çakışma olasılığını azaltmak için fonksiyonlarda büyük asal sayılar tercih edilir; çok büyük verilerle çalışılıyorsa çok büyük asallar seçilir.

En basit hash fonksiyonu mod almaktır. Örnek metin pi sayısının rakamlarıdır: 3141592653589793238462643. Pi hiç tekrar etmediği için seçildi. Aranan örüntü 59265'tir. Hash için 97 asal sayısına göre mod alınır; bu yaklaşık 100 farklı değer üretir. Karakterler sayı olmak zorunda değildir, ama mod alınabilmesi için sayısallaştırılmaları gerekir.

- Örüntü hash'i: $59265 \bmod 97 = 95$. Bu tek bir $O(1)$ işlemdir; artık 5 karakteri karşılaştırmak yerine 95'e eşit bir imza aranır.
- $31415 \bmod 97 = 84$, 95 değil; bir kaydırılır.
- $14159 \bmod 97 = 94$, eşleşmez.
- $41592 \bmod 97 = 76$, eşleşmez.
- $15926 \bmod 97 = 18$, eşleşmez.
- $59265 \bmod 97 = 95$, imzalar tuttu.

Brute force gibi teker teker ilerlenir, ama her konumda yalnız tek bir sayı karşılaştırması yapılır. Hoca imza eşleşmesini evrak karıştırırken aranan belgeyi bulup sonra üzerine dikkatle bakmaya benzetti. İmza tutunca 5, 9, 2, 6, 5 rakamları sırayla (sağdan sola ya da soldan sağa, fark etmez) karşılaştırılır ve hepsi tutar. Toplam maliyet, mod değerleri artı eşleşmedeki $m$ karşılaştırmadır.

### 10.3 Kaydırmalı (iteratif) hash hesabı

Her adımda yeni bir sayının modunu baştan almak yerine önceki değer kullanılabilir (ekrandan, 02:35:00). Önceki pencere 31415'tir. Baştaki 3'ü atmak için 30000 çıkarılır ve 1415 kalır. Bu 10 ile çarpılınca 14150 olur, birler basamağına da yeni gelen 9 eklenir:

$$14159 = (31415 - 30000) \cdot 10 + 9$$

Mod işlemi bu ifadeye dağıtılabilir:

$$14159 \bmod 97 = \big((31415 \bmod 97) - (30000 \bmod 97)\big) \cdot 10 + 9 \pmod{97}$$

$31415 \bmod 97 = 84$ önceki adımdan bilinir; yeniden hesaplanmaz. $30000 \bmod 97$ ise $3 \cdot 9$'dur, çünkü $10000 \bmod 97 = 9$ önceden bir kez hesaplanabilir. Yeni gelen 9 zaten 97'den küçüktür. Sonuç:

$$(84 - 3 \cdot 9) \cdot 10 + 9 = 579, \qquad 579 \bmod 97 = 94$$

Slayttaki önemli nokta: bütün işlemler küçük sayılarla yapılır; $N$ ve $M$ üzerinde bir kısıt yoktur. Bütün pencereler için:

| Pencere | Hesap | Hash |
|---|---|---|
| 31415 | $31415 \bmod 97$ | 84 |
| 14159 | $(84 - 3 \cdot 9) \cdot 10 + 9 \pmod{97}$ | 94 |
| 41592 | $(94 - 1 \cdot 9) \cdot 10 + 2 \pmod{97}$ | 76 |
| 15926 | $(76 - 4 \cdot 9) \cdot 10 + 6 \pmod{97}$ | 18 |
| 59265 | $(18 - 1 \cdot 9) \cdot 10 + 5 \pmod{97}$ | 95 |

Yalnız ilk hash olan 84 bulunduktan sonra her yeni hash bir çarpma, bir toplama ve bir mod işlemiyle elde edilir. 95 örüntünün hash'iyle eşleşir (signature match). Burada iki seçenek vardır: Hash fonksiyonunun çakışmadığı garanti ediliyorsa doğrudan "buldum" denir. Çakışma kaygısı varsa $m$ karşılaştırma daha yapılıp örüntünün gerçekten o adreste olduğu doğrulanır. Hash fonksiyonu ne kadar iyi seçilirse çakışma olasılığı o kadar azalır.

## 11. Algoritmaların maliyet karşılaştırması

Hoca Sedgewick'in kitabından aldığı tabloyu gösterdi (ekrandan, 02:40:00). Sütunlar: garanti edilen ve tipik işlem sayısı, girdide backup gerekip gerekmediği, sonucun kesin doğru olup olmadığı ve ek alan.

| Algoritma | Sürüm | Garanti | Tipik | Backup | Doğru mu? | Ek alan |
|---|---|---|---|---|---|---|
| Brute force | — | $MN$ | $1.1N$ | evet | evet | 1 |
| KMP | tam DFA | $2N$ | $1.1N$ | hayır | evet | $MR$ |
| KMP | yalnız uyuşmazlık geçişleri | $3N$ | $1.1N$ | hayır | evet | $M$ |
| Boyer-Moore | tam algoritma | $3N$ | $N/M$ | evet | evet | $R$ |
| Boyer-Moore | yalnız uyuşmayan karakter sezgisi | $MN$ | $N/M$ | evet | evet | $R$ |
| Rabin-Karp | Monte Carlo | $7N$ | $7N$ | hayır | evet (olasılıksal) | 1 |
| Rabin-Karp | Las Vegas | $7N$ (olasılıksal) | $7N$ | evet | evet | 1 |

Olasılıksal ifadeler, düzgün dağılımlı ve bağımsız bir hash fonksiyonu varsayımıyla geçerlidir. Hoca tabloyu şöyle yorumladı:

- **Brute force:** $MN$'yi garanti eder; çok sayıda denemenin ortalaması tipik olarak $1.1N$ civarına yakınsar. Backup gerekir, sonuç kesin doğrudur, ek alan 1'dir. Ek alan kullanılamıyorsa ve zaman beklenebiliyorsa brute force seçilir.
- **KMP (tam DFA):** $2N$'yi garanti eder, bu $MN$'den çok daha iyidir. Backup gerekmez, sonuç kesin doğrudur. Durum geçiş tablosu için $M \cdot R$ ek alan ve ön işleme gerekir ($R$ alfabe boyutu).
- **Boyer-Moore ve Horspool:** Boyer-Moore $3N$'yi, yalnız uyuşmayan karakter sezgisini kullanan sürüm (Horspool) $MN$'yi garanti eder. İkisi de tipik olarak $N/M$ civarındadır. Backup gerekir, tablolar için $R$ kadar alan tutulur.
- **Rabin-Karp:** Hash fonksiyonu türetimine göre iki sürüm vardır. Las Vegas sonucun doğruluğunu garanti eder ama zamanı garanti edemez, daha uzun çalışabilir. Monte Carlo ise sonucun %100 doğru olduğunu garanti edemez. Hash fonksiyonu probleme göre iyi seçilirse bunlar sağlanır.

> **Ek bilgi (derste anlatılmadı):** Monte Carlo türü algoritmalar sabit sürede biter ama küçük bir olasılıkla yanlış sonuç verebilir; Rabin-Karp'ta bu, hash eşleşmesinin doğrulanmadan kabul edilmesidir. Las Vegas türü algoritmalar ise her zaman doğru sonuç verir ama çalışma süreleri rastlantısaldır; Rabin-Karp'ta bu, her hash eşleşmesinin karakter karakter doğrulanmasıdır.

Sonuç olarak:

- Backup kesinlikle kullanılmamalıysa KMP'ye yönelinmelidir.
- Örüntü kadar backup'a izin varsa ve doğrusala yakın (karesel altı) zaman isteniyorsa Boyer-Moore tarafına geçilmelidir.
- Zaman önemli değilse, karesele kadar çıkılabiliyorsa, ama ek alan kullanılamıyorsa brute force kullanılır.

Hiçbir algoritma her yönüyle mükemmel değildir. Kimi zamanı, kimi alanı daha iyi kullanır; kimi backup yüzünden avantajlı ya da dezavantajlıdır; kimi de imza karşılaştırması yaptığı için hash'e güvenir ve bazı şeyleri garanti edemez. Boyer-Moore, Rabin-Karp ve KMP için bu mertebeleri iyileştiren çeşitli geliştirmeler önerilmiştir, ama bu derste bunlara girilmedi.

## 12. Örnek Sorular

### Soru 1

(derste sözlü, 00:23:58) ACAABC metninde AAB örüntüsü brute force ile aranıyor. Hangi hizalamalar denenir ve örüntü hangi indiste bulunur?

**Çözüm:** İndis 0'da A tutar, C ile A tutmaz; indis 1'de C ile A tutmaz; indis 2'de A, A, B'nin üçü de tutar. Örüntü 2. indiste bulunur.

### Soru 2

(derste sözlü, 00:25:46) "THIS IS A SIMPLE EXAMPLE" cümlesinde SIMPLE brute force ile aranıyor. Nerede bulunur?

**Çözüm:** "THIS" ve "IS" kelimelerindeki S'ler tutar ama ardından gelen karakterler I ile tutmaz. Örüntü 10. indiste (SIMPLE kelimesinin başında) bulunur.

### Soru 3

(ekrandan, 00:30:00) Metin AAAAAAAAAB (indis 0-9), örüntü AAAAB. Brute force'ta her hizalamada $i$, $j$ ve $i+j$ değerleri nedir? Neden en kötü durumdur?

**Çözüm:** $i = 0, 1, 2, 3, 4$ için $j = 4$'te uyuşmazlık olur ($i + j = 4, 5, 6, 7, 8$). $i = 5$'te $j = 5 = M$ olur ve eşleşme bulunur. Her hizalamada $M$ karşılaştırma yapıldığı için maliyet $O(MN)$'dir.

> **Çözüm (derste verilmedi):** Toplam karşılaştırma sayısı: ilk beş hizalamada $5 \cdot 5 = 25$, son hizalamada 5; toplam 30 (python ile sayıldı).

### Soru 4

(ekrandan, 01:15:00) BARBER için İngiliz alfabesi ve boşluk üzerinde bad match tablosunu oluşturun ve `JIM_SAW_ME_IN_A_BARBERSHOP` metninde Horspool ile arayın.

**Çözüm:** A=4, B=2, E=1, R=3, diğer bütün karakterler 6. Kaydırmalar sırasıyla A yüzünden 4, E yüzünden 1, boşluk yüzünden 6, B yüzünden 2; R tutup A ile E tutmayınca son konumdaki R yüzünden 3. Son hizalamada altı karakter de tutar; BARBER 16. indiste bulunur.

### Soru 5

(derste sözlü, 01:19:06) Örüntü BARBAR olsaydı A'nın tablo değeri ne olurdu?

**Çözüm:** A'nın son karakter hariç en sağdaki konumu 4. indistir: $6 - 1 - 4 = 1$. (Tablonun tamamı: B=2, A=1, R=3, diğerleri 6.)

### Soru 6

(ekrandan, 01:25:00) TOOTH örüntüsü için bad match tablosunu adım adım oluşturun.

**Çözüm:** T: önce $5-1-0 = 4$, sonra $5-1-3 = 1$. O: önce $5-1-1 = 3$, sonra $5-1-2 = 2$. H son karakterdir ve döngü $m-2$'de durduğu için işlenmez, değeri 5'tir. Diğer bütün karakterler 5. Tablo: T=1, O=2, H=5, *=5.

### Soru 7

(ekrandan, 01:30:00) TOOTH örüntüsünü `TRUSTHARDTOOTHBRUSHES` metninde Horspool ile arayın.

**Çözüm:** T ile H tutmaz, 1 kaydır. H ve T tutar, S ile O tutmaz; son konumdaki H'nin değeri 5, 5 kaydır. O ile H tutmaz, 2 kaydır. T ile H tutmaz, 1 kaydır. Beş karakter tutar; TOOTH 9. indiste bulunur.

### Soru 8

(derste sözlü, 01:33:53) Bir öğrencinin önerdiği THOTH örüntüsü için bad match tablosu nedir? Metinde S, T, H gelip S'de uyuşmazlık olursa ne kadar kaydırılır?

**Çözüm:** T=1, H=3, O=2, diğerleri 5 (T önce 4 sonra 1, H $5-1-1 = 3$, O 2; son H işlenmez). Kaydırma son konumdaki H'ye göre yapılır: 3 kaydırılır. Böylece eşleşmiş TH'den doğabilecek bir eşleşme kaçırılmaz.

### Soru 9

(ekrandan, 01:50:00) ABCBAB örüntüsü için good suffix tablosunu oluşturun.

**Çözüm:** $k = 1$ (B): 2. $k = 2$ (AB): AB örüntünün başında da geçtiği için 4. $k = 3, 4, 5$ (BAB, CBAB, BCBAB) tekrar etmez; son ekin sonunu oluşturan en uzun ön ek AB olduğundan hepsi için 4.

### Soru 10

(ekrandan, 02:05:00 ve 02:10:00) Örüntü BAOBAB, metin `BESS_KNEW_ABOUT_BAOBABS`. Bad match ve good suffix tablolarını oluşturup Boyer-Moore ile arayın.

**Çözüm:** Bad match: A=1, B=2, O=3, diğerleri 6. Good suffix: $k=1 \to 2$, $k = 2..5 \to 5$.

1. K ile B tutmaz, $k = 0$: $d = d_1 = 6$.
2. AB tutar ($k = 2$), boşlukta uyuşmazlık: $d_1 = 6 - 2 = 4$, $d_2 = 5$, $d = 5$.
3. B tutar ($k = 1$), boşlukta uyuşmazlık: $d_1 = 6 - 1 = 5$, $d_2 = 2$, $d = 5$.
4. Altı karakter tutar; BAOBAB 16. indiste bulunur.

### Soru 11

(ekrandan, 02:30:00 ve 02:35:00) Pi sayısının rakamlarında (3141592653589793238462643) 59265 örüntüsünü, mod 97 hash'i ve kaydırmalı hash hesabıyla Rabin-Karp ile arayın.

**Çözüm:** Örüntü hash'i $59265 \bmod 97 = 95$. $10000 \bmod 97 = 9$ önceden hesaplanır. Pencere hash'leri:

- $31415 \bmod 97 = 84$
- $(84 - 3 \cdot 9) \cdot 10 + 9 = 579 \equiv 94$
- $(94 - 1 \cdot 9) \cdot 10 + 2 \equiv 76$
- $(76 - 4 \cdot 9) \cdot 10 + 6 \equiv 18$
- $(18 - 1 \cdot 9) \cdot 10 + 5 \equiv 95$

Beşinci pencerede imza tutar; 5, 9, 2, 6, 5 birebir doğrulanır. Örüntü 4. indiste (0'dan sayarak) başlar. Bütün değerler python ile doğrulandı.

## Dersin Toparlaması

Bu derste bir metnin içinde bir örüntüyü bulma problemi üzerinden algoritma tasarımında zaman-uzay ödünleşimi incelendi. Brute force basit ve ek alansızdır, ama en kötü durumda $O(MN)$'dir ve akan veride örüntü boyu kadar backup ister. KMP, örüntüyü bir sonlu durum makinesine çevirerek backup'sız, tek geçişli ve doğrusal bir arama sağlar; otomata işlenmediği için yalnız fikri verildi. Horspool, örüntüyü sağdan sola karşılaştırıp önceden hesaplanan bad match tablosuyla büyük atlamalar yapar. Boyer-Moore buna good suffix tablosunu ekler ve iki kaydırmadan büyüğünü seçer. Rabin-Karp ise karakterleri değil, kaydırmalı olarak hesaplanan hash imzalarını karşılaştırır ve imza eşleşmesini birebir karşılaştırmayla doğrular.

Hiçbir algoritma her açıdan en iyi değildir. Seçim; backup'a izin olup olmamasına, ek alana, zaman kısıtına ve sonucun kesin doğru olması gerekip gerekmediğine göre yapılır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
