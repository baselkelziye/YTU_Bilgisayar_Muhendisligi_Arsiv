# Ders 3 Çalışma Özeti

## Genel Konular

- Ayrık zincirleme (separate chaining)
  - Çakışma (collision) olduğunda yeni eleman, ilgili gözdeki bağlı listeye (zincire) bağlanır; elemanlar geldikçe zincir uzar.
  - Ekrandaki örnek: tablo boyutu 6 (gözler 0-5), $h(key) = key \bmod 6$. $13 \bmod 6 = 1$, $1 \bmod 6 = 1$, $19 \bmod 6 = 1$, $25 \bmod 6 = 1$; dört anahtarın hepsi 1 numaralı göze düşer (ekrandan, 00:15:00).
  - Yeni elemanı zincirin başına eklemek, sona eklemekten daha akıllıcadır; sona eklemek için bütün zinciri dolaşmak gerekir.
  - Temel işlemler: ekleme (insert), silme (delete), arama (search).
- Ayrık zincirlemenin C ile uygulanması (ekrandan, 00:15:00, 00:20:00, 00:30:00)
  - `struct node`: `int key`, `char name[100]`, `struct node *next`.
  - `struct hash`: `struct node *head`, `int count`. Tablo `calloc(M, sizeof(struct hash))` ile açılır ve `NULL` kontrolü yapılır.
  - `insertToHash(key, name, M)`: `hashIndex = key % M`; gözün `head`'i boşsa yeni düğüm doğrudan `head` olur ve `count = 1`; doluysa `newNode->next = head`, sonra `head = newNode`.
  - `createNode(key, name)`: `malloc` ile düğüm açılır, `key` ve `name` (`strcpy`) atanır, `next = NULL` yapılır.
  - Arama: zincirde `next` takip edilir; her düğümde önce "aranan anahtar bu mu?", sonra "`next` NULL mı?" diye sorulur. Döngüden çıkınca hangi nedenle çıkıldığı kontrol edilir.
  - Silme: önce `head` NULL mı diye bakılır; silinecek düğüm `head` ise `head` bir sonrakine kaydırılır; ortadaysa önceki düğümün işaretçisi tutulur ve onun `next`'ine silinen düğümün `next`'i atanır.
- Universal hashing (ekrandan, 00:40:00)
  - Bir hash fonksiyonları kümesinden ($h_1, h_2, \dots, h_k$) rastgele bir fonksiyon seçilir. Amaç çakışmayı en aza indirmektir; kümedeki fonksiyonlar birbirine benzememelidir.
  - $h_{a,b}(key) = \big((a \cdot k + b) \bmod p\big) \bmod m$; $a$, $b$, $p$ rastgele seçilir, tablo boyutu $m$ rastgele değildir.
  - Örnek: $p = 17$, $m = 6$, $a = 3$, $b = 4$ için $h(8) = ((3 \cdot 8 + 4) \bmod 17) \bmod 6 = 5$.
  - Koşul: $x \neq y$ için $P(h(x) = h(y)) \le 1/m$.
- Yük faktörü (load factor)
  - $N$ eleman sayısı, $M$ tablo boyutu olmak üzere $\alpha = N/M$ (ekrandan, 00:40:00).
  - $N > M$ ise ($\alpha > 1$) açık adresleme (open addressing) ile bütün elemanlar yerleşemez; ayrık zincirleme kullanılmalıdır.
  - $N < M$ ise açık adresleme tercih edilir. İdeal yük faktörü 0,5 civarıdır.
- Açık adreslemede ortalama deneme (probe) sayısı (ekrandan, 00:45:00)
  - $\alpha$ = 0,1: 1,11; 0,2: 1,28; 0,3: 1,52; 0,4: 1,89; 0,5: 2,5; 0,6: 3,62; 0,8: 13,00; 0,9: 50,5. 0,7 değeri ekrana yazılmadı.
  - Bu değerler doğrusal denemedeki başarısız arama formülüyle aynıdır (python ile kontrol edildi).
- Başarılı ve başarısız arama formülleri (ekrandan, 01:00:00 ve 01:05:00)
  - Açık adresleme (doğrusal deneme): $S \approx \frac{1}{2}\left(1 + \frac{1}{1-\alpha}\right)$, $U \approx \frac{1}{2}\left(1 + \frac{1}{(1-\alpha)^2}\right)$.
  - $\alpha$ = %50: $S = 1{,}5$, $U = 2{,}5$; %75: $S = 2{,}5$, $U = 8{,}5$; %90: $S = 5{,}5$, $U = 50{,}5$.
  - Ayrık zincirleme: $S \approx 1 + \frac{\alpha}{2}$, $U \approx \alpha$.
  - Başarısız aramada her denemede gözün dolu olma olasılığı $\alpha$, boş olma olasılığı $1-\alpha$ alınır; $k$. denemede durma olasılığı $\alpha^{k-1}(1-\alpha)$'dır. <!-- BELİRSİZ: türetmenin yazıldığı sayfa karelerde yok; toplam ifadesi altyazıdan kısmen anlaşılıyor. -->
  - Başarılı aramada $\alpha$ arttıkça doğrusal deneme, karesel denemeden (quadratic probing) daha hızlı yükselir (grafik, ekrandan, 01:05:00).
- Hashing uygulamaları (ekrandan, 01:10:00 ve 01:15:00)
  - Veritabanı indeksleme, parola saklama, arama algoritmaları, kriptografi (dijital imza), blockchain (bütünlük), görüntü işleme (kopya görüntü tespiti), dosya karşılaştırma (bütünlük; MD5, SHA-1), dolandırıcılık tespiti, Rabin-Karp algoritması.
- Dengeli arama ağacıyla karşılaştırma (ekrandan, 01:15:00)
  - Asimptotik verim: hashing ortalamada $\Theta(1)$, en kötü durumda $\Theta(n)$; dengeli arama ağacı $\Theta(\log n)$.
  - Sıra koruma (ordering preservation): hashing anahtarların sırasını korumaz; dengeli arama ağacı korur.
- Genişletilebilir hashing (extendible hashing) (ekrandan, 01:20:00)
  - Veri diskte (ikincil bellek) tutulduğunda kullanılır. Disk erişimi pahalı olduğu için veri bloklar halinde bucket ile belleğe alınır, denemeler bellekte yapılır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Zincire ekleme başa yapılmalıdır.
  - Sona eklemek için her seferinde zincirin tamamı dolaşılır; başa eklemek sabit zamanda biter.
- Aramada önce "eleman bu mu?" sorulmalıdır.
  - Aranan eleman zincirin son düğümündeyse, önce "`next` NULL mı?" diye sorup çıkılırsa eleman bulunduğu halde bulunamadı sonucu verilebilir.
- Yük faktörü 1'in üzerindeyse açık adresleme kullanılamaz.
  - Tablonun boyutundan fazla eleman vardır; hash fonksiyonu ne kadar iyi olursa olsun bazı elemanlar yerleşemez.
- Yük faktörü 0,7-0,8'e yaklaşınca tablo büyütülmelidir.
  - Ortalama deneme sayısı bu noktadan sonra hızla artar. Çözüm, yeni bir $M$ seçip yeniden hashlemektir (rehash).
- $\alpha$ küçükken ayrık zincirleme tercih edilmez.
  - Örneğin $\alpha = 0{,}6$ iken tablonun %40'ı boş kalırken yeni düğümler için ek bellek açılır. Temel neden yer karmaşıklığıdır (space complexity).
- Hashing ile dengeli arama ağacı arasındaki asıl fark sıra korumadır.
  - Anahtarların sırasının önemli olduğu işlerde dengeli arama ağacı avantajlıdır.

## Kısa Tekrar Notları

- Ayrık zincirleme: çakışan elemanlar aynı gözdeki bağlı listeye eklenir; ekleme başa yapılır.
- `insertToHash`: `hashIndex = key % M`; `head` boşsa `head = newNode`, doluysa `newNode->next = head; head = newNode`.
- Arama: önce anahtar eşitliği, sonra `next == NULL` kontrolü; çıkışta nedenine bakılır.
- Silme: önceki düğüm işaretçisi tutulur; silinen `head` ise `head` kaydırılır.
- Universal hashing: $h_{a,b}(k) = ((ak + b) \bmod p) \bmod m$, çakışma olasılığı $\le 1/m$.
- $\alpha = N/M$; $\alpha > 1$ ise ayrık zincirleme zorunlu; ideal $\alpha \approx 0{,}5$.
- Doğrusal deneme: $S \approx \frac{1}{2}(1 + \frac{1}{1-\alpha})$, $U \approx \frac{1}{2}(1 + \frac{1}{(1-\alpha)^2})$.
- Ayrık zincirleme: $S \approx 1 + \alpha/2$, $U \approx \alpha$.
- Hashing: ortalama $\Theta(1)$, en kötü $\Theta(n)$, sıra korumaz; dengeli ağaç: $\Theta(\log n)$, sıra korur.
- Genişletilebilir hashing: diskteki veri bloklar halinde belleğe alınır.

## Detaylı Açıklamalar

- Ayrık zincirlemede tablonun her gözü bir bağlı listenin başını (`head`) ve o listedeki eleman sayısını (`count`) tutar. Ekrandaki örnekte 13, 1, 19 ve 25 anahtarlarının hepsi $\bmod 6$ ile 1 numaralı göze düşer. Çizimde 13 gözde durur, sonra gelen her eleman 13'ün hemen arkasına, yani zincirin başına alınır: önce 13 → 1, sonra 13 → 19 → 1, sonra 25 bu zincirin başına girer (ekrandan, 00:15:00). Ekrana yazılan C kodunda ise yeni düğüm doğrudan `head` olur; bu durumda 25, 13'ün de önüne geçer. İki gösterimde de yeni eleman sabit zamanda eklenir.

- Ekleme fonksiyonu önce indisi bölme yöntemiyle hesaplar, sonra `createNode` ile düğümü oluşturur. Gözün `head`'i boşsa düğüm doğrudan oraya yazılır ve fonksiyon döner. Boş değilse eski `head` yeni düğümün `next`'ine bağlanır ve yeni düğüm `head` yapılır (ekrandan, 00:20:00). Derste bir öğrenci, `head`'e erişmeden önce gözün kendisinin NULL olup olmadığının kontrol edilmesi gerektiğini sordu. Hoca, tablonun `calloc` ile açılan bir `struct hash` dizisi olduğunu, gözün kendisinin değil yalnız `head` işaretçisinin NULL olabileceğini açıkladı.

- Arama ve silme fonksiyonları derste sözlü konuşuldu, kodları yazılmadı. Aramada iki koşul birlikte izlenir: aranan anahtar bulundu mu ve zincirin sonuna gelindi mi. Silmede önceki düğümün adresi tutulur; örneğin 19 silinecekse 19'dan önceki düğümün `next`'ine 19'un `next`'i atanır ve 19 zincirden kopar. Bunlar bağlı listelerde görülen işlemlerin aynısıdır.

- Ders sonrası not: Arama ve silme için aşağıdaki kod derste yazılmadı; ajan tarafından eklendi ve hocanın yapılarıyla birlikte `gcc -Wall` ile derlenip 13, 1, 19, 25 örneğiyle çalıştırıldı.

```c
void searchInHash(int key, int M) {
    int hashIndex = key % M;
    struct node *p = hashTable[hashIndex].head;
    while (p != NULL && p->key != key)
        p = p->next;
    if (p != NULL)
        printf("%d bulundu: %s\n", key, p->name);
    else
        printf("%d yok\n", key);
}

void deleteFromHash(int key, int M) {
    int hashIndex = key % M;
    struct node *p = hashTable[hashIndex].head, *prev = NULL;
    while (p != NULL && p->key != key) {
        prev = p;
        p = p->next;
    }
    if (p == NULL)
        return;                      /* eleman yok */
    if (prev == NULL)
        hashTable[hashIndex].head = p->next;   /* silinen head */
    else
        prev->next = p->next;
    hashTable[hashIndex].count--;
    free(p);
}
```

- Universal hashing'de tek bir sabit fonksiyon yerine bir fonksiyon ailesi kullanılır. Fonksiyonlar $a$ ve $b$ katsayıları ile asal $p$ rastgele seçilerek üretilir; tablo boyutu $m$ sabittir. $p = 17$, $m = 6$, $a = 3$, $b = 4$ için $3 \cdot 8 + 4 = 28$, $28 \bmod 17 = 11$, $11 \bmod 6 = 5$ bulunur. Amaç, farklı iki anahtarın aynı göze düşme olasılığını $1/m$ ile sınırlamaktır.

- Ortalama deneme sayısı tablosu, yük faktörü büyüdükçe performansın nasıl düştüğünü gösterir. $\alpha = 0{,}5$'e kadar artış yavaştır (1,11'den 2,5'e). Sonra kırılma başlar: $\alpha = 0{,}8$'de 13, $\alpha = 0{,}9$'da 50,5 denemeye çıkılır. Bu yüzden tablo 0,7-0,8 doluluğa gelmeden yeniden hashlenmelidir.

- Ders sonrası not: Hoca aradan sonra "0,9'da 7 defa bakmamız gerektiğini söylemiştik" dedi; tabloda ve formülde bu değer 50,5'tir. Ekrandaki 0,6 değeri el yazısında 8,62'ye benziyor, ama formül 3,625 verir; doğrusu 3,62'dir. 0,7 için formül büyük olasılıkla 6,06 verir.

- Dengeli arama ağacıyla karşılaştırmada iki ölçüt ele alındı. Asimptotik açıdan hashing ortalamada daha hızlıdır, ama en kötü durumda $\Theta(n)$'e düşebilir; dengeli ağaç her durumda $\Theta(\log n)$ garanti eder. Asıl fark sıra korumadır: hash fonksiyonu anahtarların sırasını bozar, dengeli ağaç ise sıralı dolaşmaya izin verir.

- Genişletilebilir hashing, büyük sözlüklerin ikincil bellekte (diskte) tutulduğu durumlar içindir. Her denemede ayrı disk erişimi yapmak yerine ilgili blok bir bucket olarak belleğe alınır, sonraki karşılaştırmalar bellekte yapılır. Hoca bunu dosyadan bayt bayt okumak yerine blok blok okumanın daha hızlı olmasına benzetti: her bayt için diskin okuma kafasının yeniden konumlanması gerekir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
