# Ders 22 Genişletilmiş Notu: Sepet Analizi, Basit Şifreleme ve Kelime Birlikte Geçme Matrisleri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Sepet analizi: problem ve veri yapısı
- 2. S tablosundan A matrisine dönüşüm
- 3. Birlikte satılma matrisi T
- 4. if kullanmadan sayım
- 5. Ürün üçlülerine genelleme ve karmaşıklık
- 6. Şifreleme ve Sezar şifresi
- 7. Tablo ile sayıya dönüştürme ve frekans analizi
- 8. Metinde ardışık kelime ikilileri
- 9. Pencere içinde birlikte geçme
- 10. Uygulama: hesaplamalı anlambilim
- Örnek Sorular
- Dersin Toparlaması

## 1. Sepet analizi: problem ve veri yapısı

Ders, tahtaya (dijital beyaz tahta) yazılarak işlenen bir algoritma geliştirme dersidir; kod C sözdizimiyle değil, akış diyagramları ve sözde kodla kurulmuştur. İlk konu sepet analizidir (ekrandan, 00:15:00).

Normal marketlerde ya da e-marketlerde çok sayıda sepet ve her sepette çeşitli ürünler vardır. Soru şudur: **En çok hangi ürünler birlikte satılır?** Bu, birçok pazarlamacının sahip olmak istediği bir bilgidir; çünkü tahmine değil, sepetleri oluşturan müşterilerin gerçek davranışına dayanır.

Bu soruyu çözmek için önce verinin nasıl tutulduğuna karar vermek gerekir. Hoca, değiştirilebilecek bir yapı önerdi: iki sütunlu bir tablo. Birinci sütun sepet ID, ikinci sütun ürün ID'dir. Tahtadaki örnek satırlar (ekrandan, 00:15:00):

| sepet ID | ürün ID |
|---|---|
| 195 | 3 |
| 195 | 5 |
| 192 | 13 |
| 191 | 16 |
| ... | ... |

<!-- BELİRSİZ: son satırın ürün ID'si sözlü anlatımda 16; karede 10 ya da 16 diye okunabiliyor. -->

Burada bir kodlama yapıldığına dikkat edilmelidir: her sepete ve her ürüne birer ID verilmiştir. Örneğin 195 numaralı sepette 3 ve 5 ID'li iki ürün, 192 ve 191 numaralı sepetlerde birer ürün vardır. Bu yapıya `S` denir; `S`, $N$ satırlı ve 2 sütunlu bir matristir ($S_{N\times 2}$).

**Soru:** Buradaki $N$ neyi gösterir? Müşteri sayısını mı?
**Cevap:** Hayır. $N$, satılmış olan toplam ürün adedidir. Bir sepette iki ürün varsa oradan 2, başka bir sepette beş ürün varsa oradan 5 satır gelir; hepsi toplanır. Müşteri sayısı da çeşit sayısı da değildir.

## 2. S tablosundan A matrisine dönüşüm

### 2.1 A matrisinin tanımı

`S` matrisi birkaç dönüşümden geçirilerek soru çözülecektir. İlk hedef yapı `A` matrisidir (ekrandan, 00:30:00):

- Satırlar ürün ID'leri (1, 2, ..., ürün$N$), sütunlar sepet ID'leridir (1, 2, ..., sepet$N$).
- Hücre değerleri yalnız 0 ve 1'dir: **satırdaki ürün sütundaki sepette varsa 1, yoksa 0.**

`A`, her ürünün hangi sepetlerde bulunduğunu gösterir. Satır indisleri ile sütun indisleri farklı şeylerin ID'leridir: soldakiler ürünlerin, üsttekiler sepetlerin ID'si.

**Soru:** `A` matrisinin boyutu olan ürün$N$ ve sepet$N$ nedir?
**Cevap:** Kaç farklı ürün ve kaç farklı sepet olduğu, yani tekil ürün sayısı ve tekil sepet sayısı. `S`'nin ilk sütununun tekil (unique) değerleri sepet$N$'i, ikinci sütununun tekil değerleri ürün$N$'i verir.

### 2.2 Dönüşüm algoritması

Hoca öğrencilere iki dakika düşünme süresi verdi. Sohbete yazılan bir öneri iki iç içe `for` döngüsüyle ilerliyordu; hoca burada iki döngüye gerçekten ihtiyaç olup olmadığını sordu.

Anahtar gözlem: `S`'de (192, 13) satırı görüldüğünde anlamı "192. sepette 13 numaralı ürün var"dır; o hâlde `A(13, 192) = 1` yapılmalıdır. Benzer biçimde (195, 5) satırı `A(5, 195) = 1` demektir (ekrandan, 00:30:00). Her satır tek bir hücreyi etkilediği için **tek döngü yeterlidir**.

Tahtadaki akış diyagramının adımları (ekrandan, 00:30:00):

```text
START
oku N, urunN, sepetN
i = 1'den N'ye, 1'er:
  oku S(i,1)
  oku S(i,2)
i = 1'den urunN'ye, 1'er:          (A'yi temizle)
  j = 1'den sepetN'ye, 1'er:
    A(i,j) = 0
i = 1'den N'ye, 1'er:               (S'den A'ya)
  A(S(i,2), S(i,1)) = 1
```

ürün$N$ ve sepet$N$ ilk anda yalnız `S`'yi okumak için gerekmese de sonraki adımlarda kullanılacağı için baştan alınır. Bu noktada elde, her ürünün hangi sepette olduğunu gösteren `A` matrisi vardır.

## 3. Birlikte satılma matrisi T

### 3.1 Hangi yapıya ihtiyaç var?

Asıl soru henüz çözülmedi. "Hangi ürün ikilileri birlikte en çok satılıyor?" sorusunu cevaplamak için her ürün ikilisinin kaç kez birlikte satıldığı bilinmelidir. "Birlikte satılmak", **aynı sepette yer almak** demektir. En çok satılanları bulmak için bütün olası ürün ikilileri incelenmelidir.

Bu bilgi ürün$N$ $\times$ ürün$N$ boyutlu bir matriste tutulur; buna `T` denir. Örneğin bir hücredeki 23 değeri, satırdaki ürün ile sütundaki ürünün 23 kez birlikte satıldığını; 0 ise hiç birlikte satılmadığını gösterir.

### 3.2 Bir hücrenin hesaplanması

Hoca yeni bir tahta sayfasında `A`'nın iki satırını örnek verdi: 49 ve 79 numaralı ürünler (ekrandan, 00:35:00). `T(49, 79)` bulunmak isteniyor. Bunun için iki satır sütun sütun (sepet sepet) taranır ve **ikisinin birden 1 olduğu** sütunlar sayılır. Tahtadaki örnekte iki satırın aynı anda 1 olduğu iki sepet vardı; o hâlde `T(49, 79) = 2` olur.

Yani her ürün ikilisi için bütün sepetleri taramak gerekir: sepetleri gezen bir döngü ve ikilileri oluşturan iki döngü.

### 3.3 Simetri

**Soru (hocanın sorusu):** Birinci ürünle üçüncü ürünün kaç kez birlikte satıldığı ile üçüncü ürünle birinci ürünün kaç kez birlikte satıldığı arasında nasıl bir ilişki var?
**Cevap:** Simetriktir. Bir öğrencinin ifadesiyle bütün hücreleri hesaplamaya gerek yoktur; yarısına kadar gitmek yeter.

Bu yüzden `T`'nin yalnız köşegenin üstündeki kısmı hesaplanır; alt kısım simetriden gelir. Köşegen (bir ürünün kendisiyle birlikteliği) anlamlı değildir ve dışarıda bırakılır.

### 3.4 Algoritma

Hoca beş dakika süre verdi, sonra çözümü önceki sayfadaki 2 numaralı bağlantı noktasından devam ederek yazdı (ekrandan, 00:50:00):

```text
(2)
i = 1'den urunN'ye, 1'er:                (T'yi sifirla)
  j = 1'den urunN'ye, 1'er:
    T(i,j) = 0
i = 1'den urunN-1'e, 1'er:
  j = i+1'den urunN'ye, 1'er:
    k = 1'den sepetN'ye, 1'er:
      eger A(i,k) == 1 and A(j,k) == 1 ise
        T(i,j) = T(i,j) + 1
    T(j,i) = T(i,j)
```

`i` ve `j` indisleri `A` matrisinin hangi iki satırı arasında işlem yapılacağını belirler. (Hoca bir an "S matrisi" dedi, sonra "S değil, A matrisi" diye düzeltti.) `k` bütün sepetleri gezer. İki satırın `k`. elemanının ikisi de 1 ise ürünler aynı sepettedir ve `T(i,j)` bir artırılır.

**Soru:** Doğru koldaki işlemde "= 1" yerine "+1" yapmamız gerekmiyor mu?
**Cevap:** Evet, doğru. Hoca "bir artıracağız" demiş ama tahtaya `= 1` yazmıştı; `T(i,j) = T(i,j) + 1` olarak düzeltildi.

**Soru:** Son işlem `T`'nin üstünü altına eşitlemek değil mi?
**Cevap:** Evet, bu kalmıştı. Ayrı bir döngü gerekmez: `k` döngüsü bittiği anda `(i, j)` ikilisinin bütün sepetleri taranmış olur; o noktada `T(j,i) = T(i,j)` yazılırsa alt üçgen de tek adımda dolar. Böylece işlem her `k` adımında tekrar edilmez.

`T` bulunduktan sonra matrisin en büyük K elemanı gibi değerler aranarak en çok birlikte satılan ikililer bulunabilir; bu kısım öğrencilere bırakıldı.

## 4. if kullanmadan sayım

Hoca, çözümdeki `if`'ten kurtulmanın mümkün olup olmadığını sordu. İstenen ifade, iki değerin ikisi de 1 iken 1, diğer bütün durumlarda 0 olmalıdır.

Bir öğrenci şunu önerdi: `T(i,j) = T(i,j) + (A(i,k) + A(j,k)) div 2`. İkisi de 1 ise toplam 2, tam sayı bölmesiyle 1 gelir; biri 1 biri 0 ise ya da ikisi de 0 ise sonuç 0 olur. Bu doğru çalışır.

Hocanın verdiği daha basit cevap çarpmadır:

```text
T(i,j) = T(i,j) + A(i,k) * A(j,k)
```

`A(i,k)` ve `A(j,k)` ikisi de 1 ise çarpım 1, diğer bütün durumlarda 0'dır. Yapılan iş, ikisinin de 1 olmasını çarpımla denetlemektir.

Hoca, `if`'i kaldırmanın hız açısından çok az şey kazandırdığını belirtti; önemli olan ifadeyi sadeleştirmek ve bir sonraki genelleme için zemin hazırlamaktır.

Aşağıdaki C programı, tahtadaki algoritmanın çarpımlı biçimini uygular. **Derste yazılmadı**; ajan tarafından yazılıp `gcc -Wall` ile derlendi ve küçük bir girdiyle çalıştırıldı.

```c
#include <stdio.h>

#define MAXU 20
#define MAXS 20
#define MAXN 100

int main(void) {
    int N, urunN, sepetN;
    int S[MAXN][2];
    int A[MAXU + 1][MAXS + 1];
    int T[MAXU + 1][MAXU + 1];
    int i, j, k;

    scanf("%d %d %d", &N, &urunN, &sepetN);
    for (i = 0; i < N; i++)
        scanf("%d %d", &S[i][0], &S[i][1]);   /* sepet ID, urun ID */

    for (i = 1; i <= urunN; i++)
        for (j = 1; j <= sepetN; j++)
            A[i][j] = 0;
    for (i = 0; i < N; i++)
        A[S[i][1]][S[i][0]] = 1;              /* A(urun, sepet) = 1 */

    for (i = 1; i <= urunN; i++)
        for (j = 1; j <= urunN; j++)
            T[i][j] = 0;
    for (i = 1; i <= urunN - 1; i++)
        for (j = i + 1; j <= urunN; j++) {
            for (k = 1; k <= sepetN; k++)
                T[i][j] += A[i][k] * A[j][k];  /* if yerine carpim */
            T[j][i] = T[i][j];                 /* simetri */
        }

    for (i = 1; i <= urunN; i++) {
        for (j = 1; j <= urunN; j++)
            printf("%d ", T[i][j]);
        printf("\n");
    }
    return 0;
}
```

Denemede girdi `7 5 4` ve (sepet, ürün) çiftleri (1,1), (1,2), (1,3), (2,1), (2,2), (3,2), (4,1) verildiğinde `T(1,2) = 2`, `T(1,3) = 1`, `T(2,3) = 1` çıkar; 1 ve 2 numaralı ürünler 1. ve 2. sepetlerde birlikte bulunduğu için en çok birlikte satılan ikilidir.

## 5. Ürün üçlülerine genelleme ve karmaşıklık

### 5.1 Üçlüler için T

Aradan sonra hoca soruyu bir adım ileri götürdü: en çok birlikte satılan ürün **üçlülerini** bulmak için çok farklı bir şey yapmak gerekir mi? (ekrandan, 01:10:00)

Cevap: Mevcut yapı küçük değişikliklerle yeterlidir. İkililerde `i` ve `j`'den oluşan iki boyutlu bir `T` vardı; üçlülerde `i`, `j` ve `k` indisli **üç boyutlu** bir `T` gerekir (ürün$N$ $\times$ ürün$N$ $\times$ ürün$N$). Her elemanın üç indisi vardır ve o üç ürünün kaç kez birlikte satıldığını gösterir.

Sepetleri gezen indis artık `k` olamayacağı için `m` adını alır:

```text
T(i,j,k) = T(i,j,k) + A(i,m) * A(j,m) * A(k,m)
```

Bu işlemin üstünde ürün üçlülerini oluşturan üç döngü (`j`, `i+1`'den; `k`, `j+1`'den başlar) ve en içte sepetleri gezen `m` döngüsü bulunur. Üç değerin çarpımı yalnız üçü de 1 iken 1'dir; böylece `if`'siz biçim doğrudan genellenir. Burada da çok sayıda simetrik hücre vardır.

> **Hocanın vurgusu:** Üçe çıkmak istediğimizde mimari olarak korkunç farklı bir şey yapmamıza gerek kalmadı; kod anlamında ölçeklenebilir bir mimari kurmuş olduk.

### 5.2 Karmaşıklık ve Apriori

Bu kaba kuvvet çözüm, üçlüler için ürün sayısının küpüyle orantılı sayıda ürün üçlüsünü işler (ikililer için karesiyle). Bir markette ya da e-markette ürün çeşidi çok fazladır (örneğin 100.000 ürün); bu durumda yöntem kötüdür. <!-- BELİRSİZ: hocanın verdiği sayısal örnek ("10 üzeri 5 ... 10 üzeri 3") altyazıda bozuk. -->

Hoca, pazarlama açısından çok önemli olan bu problem için çok daha verimli algoritmalar olduğunu söyledi. **Apriori** gibi algoritmalar bütün olası ikilileri denemez: en çok birlikte satılan ikililerin zaten kendisi de çok satılan ürünlerden oluşacağı gözleminden hareketle kısıtlar koyar ve karmaşıklığı büyük ölçüde azaltır. Bu algoritmalar ders kapsamı dışındadır; bütün ikilileri kontrol etmek isteniyorsa derste kurulan yapı gerekir.

> **Ek bilgi (derste anlatılmadı):** Apriori algoritmasının temel ilkesi şudur: bir ürün kümesi sık değilse onu içeren hiçbir büyük küme sık olamaz. Bu yüzden önce sık tekli ürünler bulunur, yalnız bunlardan aday ikililer, sonra sık ikililerden aday üçlüler üretilir.

## 6. Şifreleme ve Sezar şifresi

### 6.1 Şifreleme problemi

İkinci konu, uzun bir geçmişi olan şifrelemedir. Hoca, anlatılacak algoritmaların pratikte kullanılan algoritmalar olmadığını, amacın şifrelemeyi zorlaştırma ve şifre çözme mantığına dair ipuçları vermek olduğunu belirtti; günümüz algoritmaları ders kapsamı dışındadır.

Senaryo (ekrandan, 01:20:00): A noktasındaki kişi B noktasındaki kişiye (eskiden kâğıda yazılmış fiziksel) bir mesaj gönderir. Mesaj yolda ele geçirilse bile okunamamalı, ama B'deki kişi okuyabilmelidir. Bunun için iki işlem gerekir:

- **Şifreleme** (A tarafı): mesaj, şifreli bir metne ("kript") dönüştürülür ve ortama gönderilir. Araya giren biri okuyamaz.
- **Deşifreleme** (B tarafı): şifreli metin tekrar mesaja dönüştürülür.

### 6.2 Sezar şifresi

Sezar'a atfedilen (bunun doğruluğu tam bilinmiyor) bu yöntem modüler aritmetiğe dayanır: **her karakter, alfabede kendisinden k sonraki karakterle değiştirilir.** Alfabenin sonundan taşan kısım başa döner. k = 2 için A → C, ama Z → B olur (ekrandan, 01:20:00).

Bir öğrenci "N artı k mod n" önerdi, sonra düzeltti: toplanacak değer harfin kendi sırasıdır. Harflere 1'den 26'ya sıra verilirse (İngilizce alfabe) kural şudur:

$$\text{kripto sırası} = (S + k) \bmod 26,\quad S: \text{harfin sırası}$$

Daha düzgün yazılırsa $c_i$, metnin $i$. harfinin sırasına $k$ eklenip $\bmod\ N$ alınarak bulunur ($N$: alfabedeki harf sayısı).

### 6.3 C'de karakter aritmetiği

Burada bir sorun vardır: "araba" metnindeki `a` harfi ile 3 sayısı doğrudan toplanamaz gibi görünür. Bir öğrenci ASCII tablosundaki değerlerin kullanılabileceğini söyledi; hoca bunu doğruladı.

C, karakterleri arka planda sayı olarak tutar: büyük `'A'` 65, büyük `'B'` 66'dır (ekrandan, 01:25:00). 65 değeri karakter olarak yazdırılırsa ekranda `A`, sayı olarak yazdırılırsa `65` görünür. Hoca bunun C'ye özgü bir uygulama olduğunu vurguladı: algoritma "(sıra + k) mod 26"dır, aşağıdaki çözüm ise C'ye özel bir gerçekleştirmedir.

Tahtadaki ifade (ekrandan, 01:25:00):

```c
c[i] = 'A' + (metin[i] - 'A' + k) % 26;
```

Adım adım (hocanın "caz" örneği, ilk harf `C`):

- `metin[i]`, örneğin `'C'`, arka planda 67'dir.
- `metin[i] - 'A'` = 67 - 65 = 2: `C`'nin `A`'dan ne kadar uzakta olduğu, yani alfabedeki sırası (0'dan başlayarak).
- `+ k`: k = 2 ise 4 olur.
- `% 26`: taşma varsa düzeltir; burada 4 kalır.
- `'A' + 4`: `A`'dan 4 ileri, yani `E`.

Hoca ayrıca, `int a = 'A' + 'C';` gibi bir atamanın 132 değerini vereceğini söyledi (65 + 67); karakterler toplamada sayı gibi davranır.

> **Hocanın vurgusu:** Bu aritmetik yalnız İngilizce harfler (büyük ya da küçük) için çalışır. Türkçe karakterler (ç, ğ, ı, ö, ş, ü) ASCII tablosunda alfabe sırasıyla ardışık yerlerde değildir; örneğin `D - C` 1 verir ama `Ç - C` 1 vermez. Türkçe için kendi çözümünüzü geliştirmeniz gerekir.

> **Ek bilgi (derste anlatılmadı):** Standart ASCII 0-127 aralığındadır ve Türkçe harfleri içermez. Türkçe harfler ISO-8859-9 gibi 8 bitlik kodlamalarda 128'in üstünde, UTF-8'de ise birden fazla bayt ile kodlanır; bu yüzden basit `- 'A'` aritmetiği onlarda alfabe sırasını vermez.

### 6.4 Deşifreleme ve anahtar

Deşifrelemede aynı formülde k eklenmez, çıkarılır. Alıcının mesajı okuyabilmesi için k değerini bilmesi gerekir; alıcının araya giren kişiden farkı bu bilgidir. Hoca, bu kadar basit bir şifrenin k bilinmeden de çözülebileceğini ekledi.

Aşağıdaki deneme **derste yazılmadı**; ajan tarafından derlenip çalıştırıldı. Deşifrede negatif kalanı önlemek için 26 eklenmiştir:

```c
#include <stdio.h>
#include <string.h>

int main(void) {
    char metin[] = "ARABAXYZ";
    char c[sizeof metin], d[sizeof metin];
    int k = 2, i, n = strlen(metin);

    for (i = 0; i < n; i++)
        c[i] = 'A' + (metin[i] - 'A' + k) % 26;
    c[n] = '\0';
    for (i = 0; i < n; i++)
        d[i] = 'A' + (c[i] - 'A' - k + 26) % 26;
    d[n] = '\0';
    printf("%s -> %s -> %s\n", metin, c, d);
    printf("%d\n", 'A' + 'C');
    return 0;
}
```

Çıktı: `ARABAXYZ -> CTCDCZAB -> ARABAXYZ` ve `132`. `X`, `Y`, `Z` harflerinin `Z`, `A`, `B`'ye dönmesi mod işleminin sarma etkisini gösterir.

## 7. Tablo ile sayıya dönüştürme ve frekans analizi

### 7.1 Tablolu şifre

Okuyanın anlamasını zorlaştırmak için harfler sayılarla değiştirilebilir. Yeterince büyük bir matrise harfler, boşluk, virgül, nokta ve rakamlar karışık yerleştirilir (ekrandan, 01:30:00). Her harf matriste bulunur ve satır indisi $i$, sütun indisi $j$ olmak üzere $i \cdot 10 + j$ kodu üretilir. Örneğin harf (2, 1) konumundaysa 21, (1, 2) konumundaysa 12, (4, 6) konumundaysa 46 olur.

Hocanın sözlü örneğinde A → 46, R → 73, B → 70 olduğundan (ekrandan, 01:35:00):

```text
ARABA  ->  46 73 46 70 46
```

**Soru:** Deşifre için karşı tarafa ne lazım?
**Cevap:** Hem tablo hem kural. İki taraf da bunları bilirse çözmek basittir. Hoca, bu şifreleme ve deşifrelemenin önce algoritmasının, sonra kodunun yazılabileceğini söyledi.

### 7.2 Uzun şifreli metin ve frekans analizi

**Soru:** Elimizde yalnız uzun bir şifreli metin olsun ve kuralı (tablo kullanılarak $i \cdot 10 + j$ üretildiğini) bilelim, ama tabloyu bilmeyelim. Şifreli metnin uzunluğu arttıkça şifresiz metni bulma olasılığı artar mı, nasıl?
**Cevap:** Artar. Metin uzadıkça tablodaki bütün ifadelerin kullanılma olasılığı artar. Asıl yöntem frekans analizidir: aynı harf hep aynı sayıyla temsil edildiği için (örnekte üç 46'nın hepsi A'dır), sayıların frekansları o dildeki harf frekanslarıyla eşlenebilir.

**Soru:** Türkçede en yüksek frekansa sahip harf hangisidir?
**Cevap:** A harfi.

Yöntem (ekrandan, 01:40:00):

- Dildeki harf frekansları bilinir (Türkçede A, E, İ, ... diye azalan bir dağılım); bu zaten elde olan bir bilgidir.
- Şifreli metindeki sayıların frekansları çıkarılır.
- İki dağılım sıralanıp eşlenir: en sık sayı en sık harfe karşılık gelir. Metin ne kadar uzunsa eşleme o kadar doğru olur; çok kısa metinde eşleşme çıkarılamaz.
- Önce sık harfler eşlenir, bazı kelimeler ortaya çıkmaya başlar; sonra frekansı az olan harflere geçilir.

### 7.3 Frekans analizini engellemek

**Soru:** Deşifrecilerin bu yöntemi kullandığını biliyorsak şifrelemeyi nasıl değiştirmeliyiz?

Bir öğrenci, araya belli bir düzende ya da rastgele, tablodan elde edilemeyecek sayılar (gürültü) eklemeyi önerdi. Hoca, alıcının bu gürültüyü nasıl ayıklayacağını sordu (gürültü tek bir sayı mı olacak, frekansı yüksek mi olacak?).

Hocanın anlattığı çözüm: şifreli metindeki sayı frekansları **düz** çıkarsa (43, 13, 25 gibi sayıların hepsi yaklaşık aynı sayıda görünürse) en sık sayıyı en sık harfle eşleme yöntemi çöker. Bunu sağlamak için:

- Bir harfin frekansı ne kadar yüksekse, onu ifade eden o kadar çok farklı sayı (tablo hücresi) olmalıdır. Örneğin A'nın frekansı B'nin 10 katıysa ve B tabloya 2 yere yazıldıysa, A 20 farklı yere yazılır.
- Şifrelerken her harf için onun hücrelerinden biri **rastgele** seçilir. "ARABA"da ilk A 22, ikinci A 42 olabilir.

Böylece şifreli metindeki sayı dağılımı düzleşir ve araya giren kişi frekans eşlemesiyle çözüme ulaşamaz. Alıcı ise her hücrenin hangi harfi gösterdiğini tablodan bildiği için çözmekte zorlanmaz. Bedeli daha büyük bir tablodur: örneğin 100 hücre yerine 500 hücre gerekebilir.

> **Ek bilgi (derste anlatılmadı):** Bir harfin birden fazla şifre simgesiyle temsil edildiği bu yaklaşım literatürde "homofonik yerine koyma şifresi" (homophonic substitution) olarak bilinir.

## 8. Metinde ardışık kelime ikilileri

Son konu yine sepet analizine bağlanır. Elde uzun bir metin vardır; tahtadaki örnek "Ali bugün okula giderken yolda ..." diye başlar (ekrandan, 01:45:00).

**Soru:** En çok arka arkaya geçen kelime ikilileri nelerdir?

Kelime ikilileri ardışık kelimelerdir: "Ali bugün", "bugün okula", "okula giderken", "giderken yolda" ... Basitlik için kelimeler bir sözlükle sayıya çevrilmiştir (ekrandan, 01:55:00):

| kelime | ID |
|---|---|
| Ali | 1 |
| bugün | 15 |
| okula | 46 |
| giderken | 12 |
| yolda | 33 |

Metin de bu ID'lerle bir dizi olarak verilmiştir (tahtada `1, 15, 46, 33, ...`). Soru böylece "en çok arka arkaya geçen sayı ikilileri nelerdir?" hâline gelir. Hoca beş dakika süre verdi.

Sohbete gelen bir öneri `dizi[i] = metin[i] + metin[i+1]` biçimindeydi. Hoca bunun olmayacağını açıkladı: iki ID'yi toplayıp tek bir diziye yazmak hangi kelimenin hangi kelimeyle geldiğini kaybettirir. Sepet analizinde nasıl ürün$N$ $\times$ ürün$N$ bir matris gerekiyorsa burada da **kelime$N$ $\times$ kelime$N$** bir matris gerekir; tek diziyle bu tutulamaz.

Sohbetteki başka bir öneri doğruydu: metin tek döngüyle gezilir ve her `m[i]`, `m[i+1]` çifti için `T` matrisinin o hücresi bir artırılır. Örnek dizide sırasıyla `T(1,15)`, `T(15,46)`, `T(46,33)` artırılır (ekrandan, 01:55:00).

```text
i = 1'den n-1'e, 1'er:          (n: metindeki kelime sayisi)
  T(m[i], m[i+1]) = T(m[i], m[i+1]) + 1
```

**Soru (hocanın sorusu):** `T`'nin boyutundaki kelime$N$ neyi ifade eder?
**Cevap:** Birbirinden farklı kelimelerin sayısı, yani sözlük büyüklüğü (vocabulary size). Metindeki toplam kelime sayısı ($n$) ile karıştırılmamalıdır.

## 9. Pencere içinde birlikte geçme

### 9.1 Problem

Bu kez yalnız ardışık kelimeler değil, **her kelimenin $-k$ ile $+k$ arasındaki komşuları** sayılır: her kelimenin etrafında en çok hangi kelimeler vardır? (ekrandan, 02:00:00)

Örnek dizi ve $k = 2$ (ekrandan, 02:00:00):

```text
46  33  15  16  26  23  33
```

- 15 merkezdeyken pencere 46, 33, 15, 16, 26'dır; artırılan çiftler: (15,46), (15,33), (15,16), (15,26).
- Pencere bir kaydırılır, merkez 16: (16,33), (16,15), (16,26), (16,23).
- Bir daha kaydırılır, merkez 26: (26,15), (26,16), (26,23), (26,33).

Sayım yine `T` matrisi üzerinde yapılır.

**Soru:** Başlangıçta, örneğin 46 için sol taraf eksik kalıyor; orada ne yapacağız?
**Cevap:** Merkez indis baştan değil, $k$ kadar içeriden başlatılır; pencere oradan adım adım kaydırılır.

### 9.2 Algoritma

Dış döngü merkez kelimeyi gezer: $k$'dan başlar, birer birer $n-k$'ya kadar gider ($n$: dizinin uzunluğu, yani tekil değil toplam kelime sayısı). İç döngü pencere içindeki her konumu gezer: `j`, $-k$'dan $+k$'ya gider. $k = 2$ için `j` sırasıyla $-2, -1, 0, 1, 2$ değerlerini alır (ekrandan, 02:05:00).

```text
i = k'dan n-k'ya, 1'er:
  j = -k'dan k'ya, 1'er:
    T(m[i], m[i+j]) = T(m[i], m[i+j]) + 1
```

`i + j`, `i-k`'dan başlayıp `i-k+1`, ..., `i` (j = 0), `i+1`, ..., `i+k` değerlerini alır. $k = 2$ için artırılan çiftler `(m[i], m[i-2])`, `(m[i], m[i-1])`, `(m[i], m[i])`, `(m[i], m[i+1])`, `(m[i], m[i+2])` olur.

Bir öğrenci bu kısmın ikinci döngüyle birlikte tekrar anlatılmasını istedi; hoca pencereyi yeniden çizerek merkezden önceki $k$ ve sonraki $k$ elemana erişim için ikinci bir döngü gerektiğini gösterdi.

**Soru:** Ortadaki `m[i]` kendisiyle karşılaştırılacak mı?
**Cevap:** Evet, `j = 0` iken `T(m[i], m[i])` de artar. Bunu bir düzeltme faktörüyle geri almak kolaydır: iç döngü bittikten sonra `T(m[i], m[i])` bir azaltılır.

> **Ders sonrası not:** Hoca dış döngüyü "k'dan n-k'ya kadar" diye verdi. Doğru sınırlar indislerin başlangıcına bağlıdır: indisler 1'den başlıyorsa merkez büyük olasılıkla $k+1$'den $n-k$'ya, C'deki gibi 0'dan başlıyorsa $k$'dan $n-k-1$'e kadar gitmelidir; aksi hâlde `m[i-k]` ya da `m[i+k]` dizinin dışına taşar.

Aşağıdaki kısa deneme **derste yazılmadı**; ajan tarafından derlenip çalıştırıldı ve tahtadaki çiftleri birebir üretti. Kendisiyle eşleşme burada doğrudan atlanmıştır:

```c
#include <stdio.h>

int main(void) {
    int m[] = {46, 33, 15, 16, 26, 23, 33};
    int n = 7, K = 2, i, j;
    for (i = K; i < n - K; i++) {
        printf("%d:", m[i]);
        for (j = -K; j <= K; j++)
            if (j != 0) printf(" (%d,%d)", m[i], m[i + j]);
        printf("\n");
    }
    return 0;
}
```

Çıktı:

```text
15: (15,46) (15,33) (15,16) (15,26)
16: (16,33) (16,15) (16,26) (16,23)
26: (26,15) (26,16) (26,23) (26,33)
```

## 10. Uygulama: hesaplamalı anlambilim

### 10.1 Bu sayımlar ne işe yarar?

Hoca, kelimelerin arka arkaya ya da bir pencere içinde birlikte geçmesini saymanın algoritma geliştirme alıştırmasının ötesinde bir uygulaması olup olmadığını sordu.

Bir öğrenci, arama motorlarının yazılan kelimeden sonra gelebilecek muhtemel kelimeleri önermesine benzediğini söyledi. Hoca bu tür bir işte kullanılabileceğini kabul etti ve başka bir ders notundan slaytlar gösterdi.

### 10.2 Örnek benzerlik matrisi

Slayttaki "Örnek benzerlik matrisi", altı kelimenin belli bir pencere içinde kaç kez birlikte geçtiğini gösterir; simetriktir, köşegen boştur (ekrandan, 02:10:00):

| | akbaba | ayı | baykuş | araba | limuzin |
|---|---|---|---|---|---|
| akbaba | | 0 | 20 | 1 | 0 |
| ayı | 0 | | 33 | 4 | 0 |
| baykuş | 20 | 33 | | 0 | 0 |
| araba | 1 | 4 | 0 | | 38 |
| limuzin | 0 | 0 | 0 | 38 | |

<!-- BELİRSİZ: hoca "altı kelime" dedi; karede beş sütun görünüyor, altıncı kelime kare dışında kalmış olabilir. -->

Örneğin akbaba ile ayı hiç birlikte geçmemiş, akbaba ile baykuş 20 kez birlikte geçmiştir. Bu, derste oluşturulan `T` matrisinin ta kendisidir.

### 10.3 Harris'in görüşü ve çok boyutlu ölçekleme

Dilbilimci Harris'e göre iki kelime ne kadar sık birlikte geçiyorsa (ya da ikinci dereceden birlikte geçiyorsa, yani birinin sık geçtiği kelimelerle diğeri de sık geçiyorsa) anlamları o kadar yakındır. Yani doğrudan ya da dolaylı birlikte geçme, anlama dair bilgi taşır.

Hedef şudur: akbaba ile baykuş yakın, akbaba ile araba ya da limuzin uzak; limuzin ile araba yakın olsun. Bu yakınlık-uzaklık bilgisinden her kelime için bir koordinat sisteminde öyle noktalar bulunur ki noktalar arasındaki uzaklıklar matristeki değerlerle uyumlu olsun. Bunun birçok yolu vardır; biri **çok boyutlu ölçeklemedir** (multidimensional scaling, MDS). Koordinat sisteminin boyutu ikiyle sınırlı değildir; slaytta yalnız fikri göstermek için iki boyuta indirgenmiş hâli vardı ve limuzin ile araba birbirine daha yakın düşmüştü.

> **Ek bilgi (derste anlatılmadı):** Klasik MDS, nesneler arasındaki uzaklık (benzersizlik) matrisinden, bu uzaklıkları olabildiğince koruyan düşük boyutlu koordinatlar üretir. Birlikte geçme sayıları benzerlik olduğu için önce bir uzaklığa (örneğin büyük sayı → küçük uzaklık) dönüştürülür.

### 10.4 30 kelimelik deney

Ardından hoca daha büyük bir deneyi gösterdi (ekrandan, 02:15:00). "Kelimeler" slaytında üç veri kümesi vardı. Birinci kümede 10 yer adı (berber, bakkal, kuaför, hastane, otel, okul, dershane, büfe, ahır, park), 10 hayvan adı (akbaba, arı, baykuş, balina, aslan, at, bizon, akrep, ayı, bit) ve 10 taşıt adı (otobüs, cip, taksi, ambulans, araba, sedan, tren, limuzin, otomobil, traktör) bulunur; ikinci kümede ev eşyası, hayvan ve giyecek adları vardır.

Bu 30 kelime için 30 $\times$ 30 birlikte geçme matrisi bulunur. Matrisin oluşturulma biçimi, derste algoritması yazılan pencere sayımıdır. Pencere bir web sayfası büyüklüğünde alınırsa sayı, iki kelimenin kaç web sayfasında birlikte geçtiğine denk gelir. Hoca, arama motorunun bir sorgu için gösterdiği sonuç sayısının temelde yazılan terimlerin kaç sayfada birlikte bulunduğunu gösterdiğini; tırnak gibi işaretlerle ardışık geçmenin de istenebileceğini söyledi.

Matrise çok boyutlu ölçekleme uygulanıp her kelimeye koordinat atandığında iki boyutlu haritada hayvanlar (akbaba, aslan, akrep, bit, arı, baykuş, at), taşıtlar ve yer adları kendi aralarında kümelenmiştir. Hiçbir yerde "bunlar yer adıdır" ya da "hayvanlar birliktedir" gibi bir bilgi verilmemiş, kelimeler karışık sırada kullanılmıştır; gruplar yalnız birlikte geçme istatistiğinden ortaya çıkmıştır. Bazı ilginç yakınlıklar da vardır: limuzin ile tren daha yakın düşmüş; ahır ile bizon ve at birbirine yaklaşmıştır (yer adlarıyla hayvanların en yakın olduğu bölge). İkinci kümede divan ile bit yakın çıkmıştır; hoca bunu eskiden divanların bitlenebilmesiyle, yani bu kelimelerin belli cümlelerde birlikte kullanılmasıyla açıkladı.

> **Hocanın vurgusu:** Bu, hesaplamalı anlambilimin temelidir: kelimelerin, cümlelerin ve diyalogların anlamlarını sayısal olarak bulmak; onları vektörlere, koordinatlara dönüştürüp bunlar üzerinde işlem yapmak. Günümüzdeki birçok ilginç gelişmenin temeli buna dayanır.

## Örnek Sorular

**1.** (derste sözlü, 00:15:14) `S` tablosu $N \times 2$ boyutlu ve her satırı (sepet ID, ürün ID) çiftidir. $N$ neyi gösterir?

> **Çözüm:** Satılmış ürünlerin toplam adedini. Her sepetteki ürün sayıları toplanır; müşteri sayısı ya da çeşit sayısı değildir.

**2.** (ekrandan, 00:30:00) `S` tablosu verildiğinde, ürün$N$ $\times$ sepet$N$ boyutlu ve "satırdaki ürün sütundaki sepette varsa 1, yoksa 0" kuralıyla tanımlı `A` matrisini oluşturan algoritmayı yazınız. ürün$N$ ve sepet$N$ nedir?

> **Çözüm:** ürün$N$ tekil ürün sayısı, sepet$N$ tekil sepet sayısıdır. `A` iki döngüyle sıfırlanır, sonra `i = 1..N` için `A(S(i,2), S(i,1)) = 1` yazılır; tek döngü yeterlidir.

**3.** (ekrandan, 00:50:00) `A` matrisinden, `T(i,j)` i ve j ürünlerinin kaç sepette birlikte bulunduğunu gösterecek şekilde ürün$N$ $\times$ ürün$N$ boyutlu `T` matrisini oluşturan algoritmayı yazınız (5 dakika süre verildi).

> **Çözüm:** `T` sıfırlanır; `i = 1..ürünN-1`, `j = i+1..ürünN`, `k = 1..sepetN` döngüleriyle `A(i,k) == 1 and A(j,k) == 1` ise `T(i,j) = T(i,j) + 1`; `k` döngüsünden sonra `T(j,i) = T(i,j)`.

**4.** (derste sözlü, 00:49:06) Önceki çözümdeki `if`'ten nasıl kurtulabiliriz?

> **Çözüm:** `T(i,j) = T(i,j) + A(i,k) * A(j,k)`. Çarpım yalnız ikisi de 1 iken 1'dir. (Öğrencinin önerdiği `(A(i,k) + A(j,k)) div 2` de doğru sonuç verir.)

**5.** (ekrandan, 01:10:00) En çok birlikte satılan ürün üçlülerini bulmak için çözüm nasıl değişir?

> **Çözüm:** `T` üç boyutlu olur (ürün$N$ $\times$ ürün$N$ $\times$ ürün$N$). Üç ürün döngüsü (`j = i+1..`, `k = j+1..`) ve sepetleri gezen `m` döngüsüyle `T(i,j,k) = T(i,j,k) + A(i,m)*A(j,m)*A(k,m)`.

**6.** (ekrandan, 01:20:00; 01:25:00) Sezar şifresini (her harfi k sonraki harfle değiştirme, sondan taşanı başa sarma) C'de nasıl gerçekleştirirsiniz?

> **Çözüm:** `c[i] = 'A' + (metin[i] - 'A' + k) % 26;` Deşifrede k çıkarılır. Yalnız İngilizce harfler için geçerlidir.

**7.** (derste sözlü, 01:31:06) Harfler bir tablodaki konumlarından `i*10 + j` kuralıyla sayıya çevriliyorsa, deşifre için alıcıya ne lazımdır?

> **Çözüm:** Hem tablo hem kural.

**8.** (derste sözlü, 01:32:57) Yalnız şifreli metin ve kural biliniyorsa, şifreli metnin uzunluğu arttıkça şifresiz metni bulma olasılığı artar mı? Nasıl?

> **Çözüm:** Artar. Sayıların frekansları dildeki harf frekanslarıyla (Türkçede en sık harf A) eşlenir; metin uzadıkça frekanslar daha güvenilir olur. Önce sık harfler, sonra kelimeler ortaya çıkar.

**9.** (derste sözlü, 01:36:53) Frekans analizine karşı şifrelemeyi nasıl değiştirirsiniz?

> **Çözüm:** Her harf, frekansıyla orantılı sayıda farklı hücreye yazılır ve şifrelemede bu hücrelerden biri rastgele seçilir. Şifreli metindeki sayı frekansları düzleşir; frekans eşlemesi işe yaramaz. Bedeli daha büyük bir tablodur.

**10.** (ekrandan, 01:45:00; 01:55:00) Kelimeleri sözlükle sayıya çevrilmiş bir metinde (`m` dizisi) en çok arka arkaya geçen kelime ikililerini bulan algoritmayı yazınız (5 dakika süre verildi).

> **Çözüm:** kelime$N$ $\times$ kelime$N$ boyutlu `T` matrisi (kelime$N$: sözlük büyüklüğü) ile `i = 1..n-1` için `T(m[i], m[i+1])++`. İki ID'yi toplayıp tek bir diziye yazmak işe yaramaz.

**11.** (ekrandan, 02:00:00; 02:05:00) Her kelimenin $-k$ ile $+k$ arasındaki komşularıyla birlikteliğini sayan algoritmayı yazınız. $k = 2$ ve metin `46 33 15 16 26 23 33` için 15 merkezli pencerede hangi çiftler artırılır?

> **Çözüm:** `i = k..n-k` (indis tabanına göre ayarlanır), `j = -k..k` için `T(m[i], m[i+j])++`; kendisiyle eşleşme (`j = 0`) geri alınır. 15 için (15,46), (15,33), (15,16), (15,26).

## Dersin Toparlaması

Ders, aynı fikrin üç farklı alanda kullanılmasını gösterdi: bir ilişkiyi önce uygun bir matrise dönüştürmek, sonra o matris üzerinde sayım yapmak. Sepet analizinde satış kayıtları (`S`) ürün-sepet 0/1 matrisine (`A`), oradan birlikte satılma matrisine (`T`) dönüştürüldü. Simetri kullanılarak işin yarısı atıldı, `if` yerine çarpım kullanıldı ve aynı yapı küçük değişikliklerle üçlülere genişletildi. Bu kaba kuvvet çözümün büyük ürün sayılarında pahalı olduğu ve Apriori gibi algoritmaların bunu nasıl azalttığı da belirtildi.

Şifreleme bölümünde Sezar şifresinin modüler aritmetiği ve C'de karakterlerin sayı olarak tutulmasına dayanan tek satırlık gerçekleştirmesi, ardından tablolu sayısal şifre, frekans analiziyle kırılması ve frekansla orantılı çok hücreli tabloyla korunması işlendi. Son bölümde metindeki ardışık kelime ikilileri ve $\pm k$ pencere içindeki birlikte geçmeler sayıldı. Bu sayımlardan oluşan birlikte geçme matrisinin, Harris'in görüşü ve çok boyutlu ölçekleme ile kelimeleri anlamca kümelenen bir haritaya dönüştürdüğü, bunun da hesaplamalı anlambilimin temeli olduğu gösterildi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
