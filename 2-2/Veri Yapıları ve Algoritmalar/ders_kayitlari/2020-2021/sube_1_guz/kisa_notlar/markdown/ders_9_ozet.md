# Ders 9 Çalışma Özeti: Substring Arama: Brute Force, Horspool, Boyer-Moore ve Rabin-Karp

## Genel Konular

- Substring (alt dize) arama problemi
  - Uzunluğu $N$ olan bir metnin (text) içinde uzunluğu $M$ olan bir örüntü (pattern) aranır. Genellikle $N \gg M$ olur.
  - Metin sabit bir dosya olabileceği gibi başı sonu belli olmayan akan bir veri (ağ paketleri gibi) de olabilir.
  - Problem tipik bir zaman-uzay ödünleşimi (space-time trade-off) örneğidir: ek bellek ve ön işleme harcanarak arama süresi kısaltılır.
- Uygulama alanları
  - Genom dizilerinde (A, C, G, T) belirli bir dizi arama, büyük kaynak kodlarında anahtar kelime arama.
  - Web arama motorları, veritabanı sorguları, intihal tespiti.
  - Adli bilişim: disk imajlarında belirli URL, e-posta ya da kelime arama.
  - Spam filtreleme, akan internet trafiğinde yalnız belirli bir mesajı yakalayan gözetim senaryosu.
  - Web sayfalarının HTML kodundan bilgi çıkarma (örneğin "Last Trade:" etiketinden sonraki değeri alma).
- Brute force (kaba kuvvet) arama
  - Örüntü metnin her konumuna hizalanır ve soldan sağa karakter karakter karşılaştırılır. Uyuşmazlıkta örüntü bir sağa kaydırılır.
  - En kötü durum $O(MN)$, ek alan $O(1)$. Akan veride geri dönebilmek için en fazla $M$ karakterlik bir ön bellek (backup) gerekir.
- KMP (Knuth-Morris-Pratt) algoritması
  - Örüntüyü bir sonlu durum makinesine (DFA) çevirir. Metni yalnız ileri doğru, tek geçişte tarar, backup gerektirmez.
  - Otomata konusu işlenmediği için bu derste yalnız fikri anlatıldı, algoritması verilmedi.
- Boyer-Moore-Horspool algoritması
  - Karşılaştırma örüntünün sağından soluna yapılır. Uyuşmazlıkta örüntü, önceden hazırlanmış kötü eşleşme tablosuna (bad match table) göre birden fazla karakter kaydırılır.
  - Tablo değeri: $t(c) = m - 1 - j$ ($j = 0..m-2$, karakterin en sağdaki konumu); örüntüde olmayan karakterler ve yalnız son konumda geçen karakter için $m$.
- Boyer-Moore algoritması
  - Bad match tablosuna ek olarak iyi son ek (good suffix) tablosu kullanır. İki kaydırma değerinden ($d_1$, $d_2$) büyük olan seçilir.
- Rabin-Karp algoritması
  - Örüntüyü doğrudan aramak yerine imzasını (hash değerini) arar. Metindeki her pencerenin hash'i bir öncekinden kaydırmalı olarak hesaplanır.
  - Hash eşleşince çakışma ihtimaline karşı karakter karakter doğrulama yapılır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Akan veride geri dönüş sorunu
  - Brute force ve Boyer-Moore ailesi, uyuşmazlıktan sonra geri dönebilmek için en fazla örüntü boyu kadar karakteri bellekte tutmak zorundadır. Bu hiç izin verilmiyorsa KMP kullanılmalıdır.
- Horspool'da kaydırma miktarının nereden okunduğu
  - Kaydırma, uyuşmayan karakterin değil, metinde örüntünün son karakterinin hizasındaki karakterin tablo değeri kadardır. Derste bir öğrenci sorusuyla bu nokta yeniden tartışıldı (THOTH örneği).
- Tablodaki son karakter
  - Bad match tablosu oluşturulurken döngü $m-2$'ye kadar gider; son karakter işlenmez. Son karakter örüntüde başka yerde geçmiyorsa değeri $m$ olur, sıfır kaydırma olmaz.
- Horspool, Boyer-Moore ve "Boyer-Moore-Horspool" adları internette sık karıştırılır.
  - Horspool, Boyer-Moore'un yalnız bad match tablosunu kullanan basitleştirilmiş hâlidir.
- Algoritma seçimi gereksinime bağlıdır
  - Backup hiç yoksa KMP, örüntü boyu kadar backup ve doğrusala yakın zaman isteniyorsa Boyer-Moore, ek alan yok ve zaman önemsizse brute force.
- Kodları kendiniz yazıp farklı girdilerle denemeniz önerildi.

## Kısa Tekrar Notları

- Text: aranan büyük metin ($N$), pattern: aranan örüntü ($M$).
- Brute force: her konumda soldan sağa karşılaştır, uyuşmazlıkta 1 kaydır. En kötü $O(MN)$ (örnek: metin AAAAAAAAAB, örüntü AAAAB).
- KMP: DFA ile tek geçiş, backup yok, garanti $2N$ (tam DFA sürümü).
- Horspool: sağdan sola karşılaştır, kaydırma = metinde örüntünün son konumuna denk gelen karakterin tablo değeri.
- BARBER tablosu: A=4, B=2, E=1, R=3, diğerleri 6.
- TOOTH tablosu: T=1, O=2, H=5, diğerleri 5.
- BAOBAB tablosu: A=1, B=2, O=3, diğerleri 6.
- Horspool en kötü durumu $O(nm)$ (örnek: metin hep A, örüntü BAAAAA). Tipik olarak doğrusala yakın.
- Boyer-Moore: $d_1 = \max\{t_1(c) - k,\ 1\}$; $d = d_1$ ($k=0$), $d = \max\{d_1, d_2\}$ ($k>0$).
- ABCBAB için good suffix: $k=1 \to 2$, $k=2 \to 4$, $k = 3, 4, 5 \to 4$.
- BAOBAB için good suffix: $k=1 \to 2$, $k = 2..5 \to 5$.
- Rabin-Karp: hash $= x \bmod q$ (büyük asal $q$), kaydırmalı güncelleme, eşleşmede birebir doğrulama. Genelde $O(m+n)$, en kötü $O(mn)$.
- Pi rakamlarında 59265 araması (mod 97): örüntü hash'i 95; pencereler 84, 94, 76, 18, 95.

## Detaylı Açıklamalar

### Problem ve uygulamalar

Substring arama, bir alfabeden oluşan uzun bir dizinin içinde aynı alfabeyle yazılmış daha kısa bir örüntünün yerini bulmaktır. Metin bir roman, milyonlarca satırlık bir kaynak kod ya da bir virüsün genom dizisi olabilir. Örneğin genom içinde 15-50 uzunlukta bir dizinin hangi bölgede geçtiği aranabilir. Veri her zaman bir dosyada durmaz; bir yönlendiricinin üzerinden geçen paketler gibi sonsuz uzunlukta akan bir veri de olabilir. Bu durumda örüntü bulundukça bir olay tetiklenir ve algoritmanın akışa yetişmesi gerekir.

Hoca uygulamalar için web aramalarını, veritabanı sorgularını, birebir kopyalanmış paragrafları bulmaya yönelik intihal tespitini, terabaytlık disk imajlarında belirli kelime ya da adres arayan adli bilişimi ve spam e-postalardaki kalıpları (harf yerine benzer rakam yazılması gibi) örnek verdi. Gözetim senaryosunda bir hakim, bütün trafiğin kaydedilmesine izin vermez; yalnız belirli bir mesajı arayan, başka hiçbir şeyi saklamayan bir makineye izin verir. Bu, akan veri üzerinde ve sınırlı bellekle çalışan algoritma ihtiyacını gösterir. Son örnek olarak bir finans sayfasının HTML kodunda "Last Trade:" ifadesi bulunup ardından gelen kalın etiket içindeki değerin alınması gösterildi (ekrandan, 00:20:00).

### Brute force arama

Örüntünün ilk karakteri metnin $i$. konumuna hizalanır. $j = 0$'dan başlanarak $P[j] = T[i+j]$ olduğu sürece $j$ artırılır. $j = M$ olursa eşleşme $i$ konumunda bulunmuştur. Uyuşmazlıkta $i$ bir artırılır. $i$, $0$'dan $N-M$'ye kadar gider (ekrandan, 00:25:00). Bulunca çıkmak ya da saymaya devam etmek uygulamaya bağlıdır. Hoca Java'daki `indexOf` metodunun bu yöntemle yazıldığını söyledi.

ACAABC içinde AAB arandığında ilk iki konumda uyuşmazlık olur, üçüncü konumda (indis 2) üç karakter de eşleşir. "THIS IS A SIMPLE EXAMPLE" içinde SIMPLE arandığında ilk karakter S iki kez tutar ama ikinci karakterde bozulur, eşleşme 10. indiste bulunur.

En kötü durum, metin ve örüntü tekrarlı olduğunda oluşur. Metin AAAAAAAAAB, örüntü AAAAB iken her konumda dört A tutar, beşinci karakter tutmaz ve örüntü yalnız bir kaydırılır (ekrandan, 00:30:00). Böylece her adımda $M$ karşılaştırma yapılır ve maliyet $O(MN)$ olur. $M$ küçükse sorun yoktur, ama 500 karakterlik bir örüntü ararken maliyet karesel düzeye yaklaşır.

Akan veride uyuşmazlık bulunduğunda örüntü bir sağa kaydırılacağı için, o ana kadar eşleşen karakterlere geri dönmek gerekir. Bu yüzden en fazla $M$ karakter bir ön bellekte tutulur (ekrandan, 00:35:00). Hoca bu geri dönüşü açıkça gösteren ikinci bir döngü de gösterdi: $i$ ve $j$ birlikte ilerler, uyuşmazlıkta $i$ değeri $j$ kadar geri alınır ve $j$ sıfırlanır. Döngü bittiğinde $j = M$ ise eşleşme $i - M$ konumundadır. <!-- BELİRSİZ: Bu ikinci döngünün slaytı karelerde yok; yapı altyazıdaki anlatımdan aktarıldı. -->

### KMP

Backup tutmaya hiç izin yoksa, örüntüden bir sonlu durum makinesi kuran KMP algoritması kullanılır. Örüntüdeki karakter geçişleri bir DFA (geçiş matrisi) olarak modellenir. Metin soldan sağa tek geçişte taranır, geri dönülmez ve $M+N$ mertebesinde çalışır. Otomata konusu işlenmediği için algoritma bu derste verilmedi.

### Boyer-Moore-Horspool

Horspool karakterleri sağdan sola karşılaştırır. Metindeki karakter $c$ örüntüde hiç yoksa örüntü bütün boyu kadar kaydırılabilir, çünkü $c$'yi içeren hiçbir hizalama eşleşemez. Dört durum anlatıldı:

- Durum 1: $c$ örüntüde yok, $m$ kadar kaydır.
- Durum 2: $c$ örüntüde var, son karakter değil; $c$'nin örüntüdeki en sağdaki konumu metindeki $c$ ile hizalanacak kadar kaydır.
- Durum 3: son birkaç karakter eşleşti ama $c$ kalan karakterlerde yok (örnek MER ve LEADER); yine $m$ kadar kaydır (ekrandan, 01:05:00).
- Durum 4: son birkaç karakter eşleşti ve $c$ örüntüde var; son karakterin tablo değeri kadar kaydır (örnek REORDER).

Kaydırma miktarı her seferinde yeniden hesaplanmaz; bir kaydırma tablosunda tutulur. Tablo önce bütün alfabe için $m$ ile doldurulur, sonra $j = 0..m-2$ için $Table[P[j]] \leftarrow m-1-j$ yazılır (ekrandan, 01:10:00). Soldan sağa gidildiği için tekrar eden bir harfin en sağdaki konumu önceki değerin üzerine yazılır. Aramada $i = m-1$'den başlanır, sağdan sola eşleşen karakter sayısı $k$ sayılır. $k = m$ ise eşleşme bulunmuştur; değilse $i \leftarrow i + Table[T[i]]$ yapılır.

BARBER tablosu (İngiliz alfabesi ve boşluk) A=4, B=2, E=1, R=3, diğer bütün karakterler 6'dır (ekrandan, 01:15:00). "JIM SAW ME IN A BARBERSHOP" metninde kaydırmalar sırasıyla 4, 1, 6, 2 ve 3 olur; son hizalamada altı karakter de tutar ve BARBER 16. indiste bulunur (ekrandan, 01:20:00).

TOOTH tablosu: T için önce $5-1-0 = 4$, sonra $5-1-3 = 1$; O için önce 3, sonra 2; H son karakter olduğu için 5; diğerleri 5 (ekrandan, 01:25:00). "TRUSTHARDTOOTHBRUSHES" metninde T ile H tutmaz, 1 kaydırılır. Sonra H ve T tutar, S ile O tutmaz. Son konumdaki H'nin değeri 5 olduğu için 5 kaydırılır (ekrandan, 01:30:00). Ardından 2 ve 1 kaydırılır, TOOTH 9. indiste bulunur.

En kötü durum yine $O(nm)$'dir: metin hep A, örüntü BAAAAA iken her hizalamada sağdan beş A tutar ve yalnız bir kaydırılır (ekrandan, 01:40:00). Ortalamada doğrusala yakın çalışır.

### Boyer-Moore

Boyer-Moore, bad match tablosuna ek olarak good suffix tablosu kullanır. Sağdan $k$ karakter eşleşip ardından $c$ karakterinde uyuşmazlık olduğunda iki uzaklık hesaplanır:

$$d_1 = \max\{t_1(c) - k,\ 1\}, \qquad d = \begin{cases} d_1 & k = 0 \\ \max\{d_1, d_2\} & k > 0 \end{cases}$$

(ekrandan, 01:55:00). Örneğin BARBER ararken ER eşleşip S'de uyuşmazlık olursa $d_1 = 6 - 2 = 4$ olur; Horspool burada R yüzünden 3 kaydırıyordu. A'da uyuşmazlık olursa $d_1 = 4 - 2 = 2$ olur (ekrandan, 01:45:00). $t_1(c) - k$ sıfır ya da negatif çıkarsa örüntü geri gitmesin diye 1 kaydırılır.

$d_2$, eşleşen $k$ uzunluktaki son ekin (suff(k)) örüntüde, önündeki karakteri farklı olan başka bir tekrarına göre bulunur. ABCBAB için $k=1$ (B) $d_2 = 2$, $k=2$ (AB) $d_2 = 4$ (ekrandan, 01:50:00). Son ekin tekrarı yoksa doğrudan $m$ kaydırmak bir eşleşmeyi kaçırabilir; bu yüzden son ekin sonunu oluşturan en uzun ön ek kadar hizalanır. ABCBAB'de $k = 3, 4, 5$ için de $d_2 = 4$'tür.

BAOBAB için bad match tablosu A=1, B=2, O=3, diğerleri 6; good suffix tablosu $k=1$ için 2, $k = 2..5$ için 5'tir (ekrandan, 02:05:00). "BESS KNEW ABOUT BAOBABS" metninde: K örüntüde yok, $d_1 = 6$. Sonra AB eşleşir, boşlukta uyuşmazlık olur: $d_1 = 6 - 2 = 4$, $d_2 = 5$, 5 kaydırılır (ekrandan, 02:10:00). Sonra B eşleşir, boşlukta uyuşmazlık olur: $d_1 = 6 - 1 = 5$, $d_2 = 2$, yine 5 kaydırılır. BAOBAB 16. indiste bulunur (ekrandan, 02:15:00).

### Rabin-Karp

Rabin-Karp metni doğrudan aramak yerine imzasını arar. İmza, örüntüye ait bir hash fonksiyonu çıktısıdır. Hash'ler çakışabileceği için hash'i eşleşen parça örüntüyle birebir karşılaştırılır. Çok sayıda örüntü aranırken iyi çalışır. Ön işleme $O(m)$, en kötü durum $O(mn)$, genellikle $O(m+n)$'dir (ekrandan, 02:20:00). Çakışmayı azaltmak için büyük asal sayılar seçilir.

Örnekte pi sayısının rakamlarında (31415926535...) 59265 arandı. Örüntü hash'i $59265 \bmod 97 = 95$'tir. Pencere hash'leri 84, 94, 76, 18 ve 95'tir; beşinci pencerede imza tutar ve beş rakam birebir doğrulanır (ekrandan, 02:30:00).

Her pencerenin hash'ini sıfırdan hesaplamak gerekmez:

$$14159 \bmod 97 = \big((31415 \bmod 97 - 3 \cdot 9) \cdot 10 + 9\big) \bmod 97 = (84 - 27) \cdot 10 + 9 = 579 \bmod 97 = 94$$

Buradaki $9 = 10000 \bmod 97$ önceden hesaplanır (ekrandan, 02:35:00). Böylece her adım yalnız bir çarpma, toplama ve mod işlemidir.

### Maliyet karşılaştırması

Sedgewick'in kitabından alınan tablo (ekrandan, 02:40:00):

| Algoritma | Sürüm | Garanti | Tipik | Backup | Doğru mu? | Ek alan |
|---|---|---|---|---|---|---|
| Brute force | — | $MN$ | $1.1N$ | evet | evet | 1 |
| KMP | tam DFA | $2N$ | $1.1N$ | hayır | evet | $MR$ |
| KMP | yalnız uyuşmazlık geçişleri | $3N$ | $1.1N$ | hayır | evet | $M$ |
| Boyer-Moore | tam algoritma | $3N$ | $N/M$ | evet | evet | $R$ |
| Boyer-Moore | yalnız kötü karakter (Horspool) | $MN$ | $N/M$ | evet | evet | $R$ |
| Rabin-Karp | Monte Carlo | $7N$ | $7N$ | hayır | evet (olasılıksal) | 1 |
| Rabin-Karp | Las Vegas | $7N$ (olasılıksal) | $7N$ | evet | evet | 1 |

Her durumda en iyi olan tek bir algoritma yoktur. Kimi zamanı, kimi alanı daha iyi kullanır; kimi backup ister, kimi hash'e güvendiği için doğruluğu olasılıksaldır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
