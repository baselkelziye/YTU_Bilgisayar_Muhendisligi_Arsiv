# Ders 11 Çalışma Özeti

## Genel Konular

- Arama algoritmalarının karmaşıklık karşılaştırması
  - Ekrandaki en kötü durum tablosu (ekrandan, 00:15:00):

    | Yöntem | Arama | Ekleme | Silme |
    |---|---|---|---|
    | Sıralı (sequential) arama, sırasız dizi | $N$ | $1$ | $N$ |
    | İkili (binary) arama, sıralı dizi | $\lg_2 N$ | $N$ | $N$ |
    | İkili arama ağacı (BST) | $N$ | $N$ | $N$ |
    | Hashing | $O(1)$ | $O(1)$ | $O(1)$ |

  - Sırasız dizide yeni eleman son göze yazıldığı için ekleme sabit zamanlıdır; silmede arkadaki elemanlar bir öne kaydırılır, en kötü durumda $N$ kaydırma gerekir.
  - Sıralı dizide yeni elemanın yeri ikili aramayla $\log N$ adımda bulunur, ama arkasındaki elemanlar bir ileri kaydırılmak zorunda olduğu için ekleme ve silme $N$ olur.
  - BST dengeliyse arama $\log N$, denge bozulursa (ağaç tek kola dönerse) $N$ olur.
  - Ortalama durumda ikili aramada ekleme ve silme yaklaşık $N/2$ kaydırma gerektirir. <!-- BELİRSİZ: Ekrandaki ortalama durum sütunu kısmen görünüyor; sıralı arama satırı için altyazıda "insert 1" ile "n" arasında gidip gelindi. -->
- Hashing'in temel fikri
  - Anahtar (key) bir hash fonksiyonundan geçirilir, çıkan sayı $m$ uzunluklu hash tablosunda indis olarak kullanılır; arama sırasında aynı fonksiyon aynı indisi verir, doğrudan o göze gidilir.
  - Hash fonksiyonundan beklenenler: tutarlı (consistent) olması, yani aynı anahtar için her zaman aynı sonucu vermesi, ve hesaplamasının kolay (easy to compute) olması (ekrandan, 00:20:00).
  - Çözülmesi gereken üç soru: tablo uzunluğu $m$ nasıl seçilir, çakışma (collision) nasıl ele alınır, hash fonksiyonu nasıl seçilir.
  - Amaç karmaşık bir fonksiyonla tekil değer üretmek değil, istatistiksel olarak çakışmayı azaltmaktır; bu da tablo uzunluğuna sıkı bağlıdır.
- Hash fonksiyonu yaklaşımları
  - Bölme (division) yöntemi: $h(key) = key \bmod m$. Örnek $m=11$: $17 \to 6$, $11 \to 0$, $15 \to 4$, $4 \to 4$ (çakışma).
  - Çarpma (multiplication) yöntemi: $h(key) = \lfloor m \cdot ((key \cdot A) \bmod 1) \rfloor$, $A = (\sqrt{5}-1)/2 \approx 0.618034$ (Knuth'un önerdiği sabit) (ekrandan, 00:25:00).
  - Örnek: $m = 10000$, $key = 123456$: $123456 \cdot A \approx 76300.0041151$, $\bmod 1$ ile $0.0041151$, $10000$ ile çarpılınca $41.151$, sonuç 41. göz.
- Sayı olmayan anahtarlar ve Horner yöntemi
  - Adres olarak tekil (unique) bilgiler kullanılır: öğrenci numarası, kimlik numarası, pasaport numarası gibi. Ad-soyad aynı adda birden çok kişi olabileceği için iyi bir anahtar değildir.
  - Harf içeren anahtar (string) önce sayıya çevrilir, sonra hash fonksiyonundan geçirilir (ekrandan, 00:30:00).
  - Harf kodlarını yalnız toplamak yetmez: aynı harflerden oluşan iki farklı kelime (ör. "Ekim" ve "Kime") aynı toplamı verir.
  - Horner yöntemi: $L$ uzunluklu `str` için $R^{L-1}\cdot str[0] + R^{L-2}\cdot str[1] + \dots + R^{0}\cdot str[L-1]$, genelde $R = 31$. Harfin yeri değişince değer de değişir.
  - Harf değeri olarak ASCII kodu yerine harfin alfabedeki sırası da kullanılabilir (ör. büyük harfler için `str[0] - 'A' + 1`).
- Çakışma problemi ve açık adresleme (open addressing)
  - $m=7$ için 3, 10, 17, 24 hepsi 3. göze düşer (ekrandan, 00:35:00). Elemanlar art arda dizilirse arama $N$ karşılaştırmaya kadar bozulabilir.
  - Doğrusal yoklama (linear probing): her kontrol bir "probe"dur. $hash(key, i) = ((key \bmod m) + i) \bmod m$ (ekrandan, 00:40:00).
  - Dıştaki $\bmod m$ unutulmamalıdır; unutulursa tablonun sonuna gelindiğinde başa dönülemez.
  - Ekleme: ilk boş göze kadar ilerlenir. Arama: eleman bulunana ya da NULL görülene kadar sürer. Silme: elemanlar kaydırılmaz, göze "silindi" bayrağı (flag) konur (ekrandan, 00:50:00).
- Kümelenme (clustering) problemi ve çift hashing (double hashing)
  - Doğrusal yoklamada dolu bölgeler art arda öbekleşir; kendi yerine yerleşmek isteyen elemanlar da öbeğe takılır.
  - Çift hashing: $hash(key, i) = [hash_1(key) + i \cdot hash_2(key)] \bmod m$; $hash_2$ adım büyüklüğünü (step size) belirler (ekrandan, 01:15:00).
  - Örnek: $m=13$, $hash(key,i) = [key \bmod 13 + i\cdot(key \bmod 11)] \bmod 13$, $key=14$: başlangıç 1, adım 3; 1, 4, 7 dolu, 10. göze yerleşir. 10 da dolu olsaydı $i=4$ için $(1+12) \bmod 13 = 0$.
- Tablo uzunluğu ve doluluk oranı
  - Açık adreslemede $m \approx 2N$ alınır (ekrandan, 01:20:00). Doluluk oranı (load factor) $\alpha = N/m$; $m=2N$ için tablo yarı doludur.
  - $m$ çok küçükse çakışma artar, çok büyükse boş yer israf edilir.
- Ekleme algoritması (eleman varsa uyar, yoksa ekle)
  - Doğrusal yoklamayla akış şeması çizildi; döngü koşulu `(i < m) && (hash[adr] != NULL) && (hash[adr] != key)` (ekrandan, 01:30:00).
  - Döngüden sonra: `i == m` ise "tablo dolu"; `hash[adr] == NULL` ise anahtar yazılır; değilse "daha önce eklenmiş" uyarısı verilir.
- Ayrı zincirleme (separate chaining)
  - Çakışan elemanlar aynı gözden başlayan bağlı listeye eklenir. $m=7$ için 8, 1, 15 hepsi 1. göze düşer (ekrandan, 01:35:00).
  - Yeni eleman listenin başına eklenir; sona gitmek için boşuna zaman harcanmaz. Sonuç listesi: 15 → 1 → 8 → NULL (ekrandan, 01:40:00).
  - Düğüm yapısı: anahtar ve sonraki düğümün adresi; tablo gözü için baş işaretçisi ve eleman sayısı tutulabilir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Doğrusal yoklamada en dıştaki $\bmod m$
  - Hoca sınavlarda bu son mod işleminin sık unutulduğunu söyledi. Unutulursa ör. $3+4=7$ gibi tabloda olmayan bir indise gidilir, başa dönülemez.
- Arama ne zaman durur?
  - Eleman yoksa bütün tablo dolaşılmaz; bulunana ya da ilk NULL göze kadar aranır. NULL gözden sonra elemanın bulunması mümkün değildir.
- Silmede kaydırma yapılmaz
  - Hangi elemanın kaydırılacağını bulmak için herkesin asıl adresini tek tek kontrol etmek gerekir. Bunun yerine "silindi" bayrağı kullanılır: arama bayrağı görünce devam eder, ekleme o göze yeni eleman yazabilir.
- Hash fonksiyonu karmaşık olmak zorunda değildir
  - Basit ve hesaplaması kolay olmalı; çakışmayı azaltmak daha çok tablo uzunluğu seçimiyle sağlanır.
- Döngüden `break` ile çıkmak
  - Bir öğrenci sorusu üzerine: çıkış koşulu biliniyorsa döngü koşuluna yazılmalıdır. `break` tasarımı okumayı zorlaştırır ve alt seviyeye dönüşümü güçleştirir; eskiden `goto`'ya karşı çıkılmasının nedeni de buydu.
- Tablo dolu kontrolü
  - $m \approx 2N$ seçildiği için tablo normalde dolmaz; `i < m` kontrolü kontrol dışı durumlara karşı güvenlik içindir, kritik sistemlerde mutlaka konmalıdır.

## Kısa Tekrar Notları

- Sıralı arama $N$, ikili arama $\log_2 N$, dengesiz BST $N$, hashing $O(1)$.
- Sıralı dizide ekleme ve silme kaydırma yüzünden $N$'dir.
- Hash fonksiyonu: tutarlı ve hesaplaması kolay.
- Bölme: $key \bmod m$. Çarpma: $\lfloor m((key\cdot A) \bmod 1)\rfloor$, $A\approx 0.618$.
- String anahtar: Horner, $\sum R^{L-1-j}\, str[j]$, $R=31$.
- Doğrusal yoklama: $((key \bmod m)+i) \bmod m$; dış mod şart.
- Arama: bulana ya da NULL görene kadar. Silme: bayrak, kaydırma yok.
- Doğrusal yoklama kümelenme yaratır; çift hashing adımı $hash_2(key)$ kadar atlar.
- $m \approx 2N$, $\alpha = N/m$.
- Ayrı zincirleme: aynı göze düşenler bağlı listede, yeni eleman başa.

## Detaylı Açıklamalar

- Hashing neden en çok kullanılan arama yöntemidir? Sıralı aramada eleman sayısıyla doğru orantılı, ikili aramada logaritmik bir maliyet vardır; üstelik sıralı dizide ekleme ve silme kaydırma gerektirdiği için $N$ zaman alır. Hashing'de ise anahtarın yeri bir fonksiyonla doğrudan hesaplanır. Fonksiyon her seferinde aynı sonucu verdiği sürece arama, ekleme ve silme $N$'den bağımsız, sabit zamanda yapılır. Bu üstünlüğün korunması çakışmaların iyi yönetilmesine bağlıdır.
- Bölme yönteminde anahtarın tablo uzunluğuna göre modu alınır. $m=11$ iken 17 altıncı göze, 11 sıfırıncı göze, 15 dördüncü göze gider. Ardından 4 geldiğinde o da dördüncü göze düşer ve çakışma oluşur. Çarpma yönteminde anahtar $A$ sabitiyle çarpılır, sonucun yalnız kesir kısmı alınır ($\bmod 1$) ve tablo uzunluğuyla çarpılıp aşağı yuvarlanır. Derste $m = 10000$, $key = 123456$ için sonuç 41 bulundu.
- Sayı olmayan anahtarlarda harf kodlarını toplamak, aynı harflerden oluşan farklı kelimeleri aynı sayıya götürür. Horner yönteminde her harf bulunduğu basamağa göre $R$'nin bir kuvvetiyle çarpılır. Böylece ilk harfteki bir "E" ile sondaki bir "E" farklı katkı yapar ve harflerin yeri değişince sonuç da değişir.
- Doğrusal yoklamada $i$, kaçıncı deneme olduğunu gösterir. $key \bmod m$ bir kez hesaplanır, sonra $i$ artırılarak boş göz aranır. Derste $m=7$, 3., 4., 5. ve 6. gözler doluyken 17 için $i=0..3$ denemeleri dolu gözlere çıkar; $i=4$ için $(3+4) \bmod 7 = 0$ bulunur ve 17 başa yerleşir.
- Ekleme, arama ve silme örneği: tabloda 3, 4, 5, 10 varken 12 gelir; $12 \bmod 7 = 5$, 5 ve 6 dolu, 0. göz boş olduğu için 12 oraya yazılır. 13 arandığında 6. göz (10), 0. göz (12) kontrol edilir, 1. göz NULL olduğu için arama durur ve 13'ün tabloda olmadığı anlaşılır. 5 silinirse 12'yi ararken 5. gözde durulmaması gerekir; bu yüzden 5. göze "silindi" bayrağı konur.
- Çift hashing'de adım büyüklüğü ikinci bir hash fonksiyonundan gelir, böylece çakışan elemanlar art arda değil atlayarak yerleşir. $key=14$, $m=13$ örneğinde başlangıç $14 \bmod 13 = 1$, adım $14 \bmod 11 = 3$ olur; 1, 4, 7 dolu olduğu için eleman 10. göze yerleşir. Bu durumda sonradan 5 gelirse doğrudan 5. göze yerleşebilir, çünkü 4. gözden taşan eleman 5. gözü işgal etmemiştir.
- Ayrı zincirleme yaklaşımında yeni adres aranmaz, aynı adrese düşen elemanlar bir bağlı listede tutulur. Ekleme listenin başına yapılır, böylece listenin sonunu bulmak için zaman harcanmaz. Derste ders sonu çalışması olarak bu yöntemle, eleman yoksa ekleyen bir algoritma tasarlamak bırakıldı.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
