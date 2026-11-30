# Ders 20 Genişletilmiş Notu: Özyinelemeli Fonksiyonların Analizi: Özyineleme Ağacı ve Fibonacci

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Algoritmalar ve kod arasındaki köprü
- 2. Özyinelemeli fonksiyonun iki parçası
- 3. Özyineleme bağıntısı T(n) ve ağaç gösterimi
- 4. Faktöriyel: T(n) = 1 + T(n-1)
- 5. T(n) = n + 2T(n/4)
- 6. T(n) = 8T(n/2) + n
- 7. T(n) = n² + 8T(n/2)
- 8. T(n) = 4T(n/3) + 1 ve T(n) = 9T(n/3) + 1
- 9. Kısa yol: "master kuralı"
- 10. T(n) = 4T(n/3) + n
- 11. n-1 ile küçülen yapılar: 2T(n-1) + 1 ve T(n-1) + T(n-2) + 1
- 12. Fibonacci sayılarının karmaşıklığı
- 13. Fibonacci'yi matris kuvvetiyle O(log n)'de hesaplamak
- 14. İncelenmesi önerilen kod: bağlantılı bileşen etiketleme
- Örnek Sorular
- Dersin Toparlaması

Ders Zoom üzerinden, beyaz tahta paylaşılarak yürütüldü. Bütün bağıntılar ve ağaçlar tahtaya elle çizildi; derste C kodu yazılmadı. Hoca birçok bağıntıyı öğrencilere birkaç dakika süre vererek çözdürdü, sonra çözümü tahtada birlikte kurdu.

## 1. Algoritmalar ve kod arasındaki köprü

Dersin başında bir öğrenci, derste hep akış diyagramı ve algoritma üzerinden ilerlenirken kod yazmanın zorlayıcı olduğunu söyledi ve dersin bir kısmının koda ayrılıp ayrılamayacağını sordu.

**Soru:** Derste algoritmalarla çalışıyoruz, kod tarafında zorlanıyoruz; dersin bir kısmı koda ayrılabilir mi?
**Cevap:** Derste görülen algoritmalar, koda adım adım geçirilebilecek planlardır; üzerine çok fazla şey eklemek gerekmez. Dersteki algoritmaların büyük kısmının kodları dersin web sayfasında vardır, olmayanların kodunu öğrencinin kendisinin yazabiliyor olması gerekir. C dilinin kendisiyle ilgili sorunlar için yine ders sayfasında C kaynakları bulunur; C ayrıca ayrı bir derste ayrıntılı olarak görülecektir. Bu ders bir C öğretme dersi değil, algoritmik düşünmeyi öne alan bir derstir.

Hoca, algoritmaların "saf hâlleriyle" doğrudan çalıştırılamayacağını, onları koda dönüştürüp "ete kemiğe büründürmek" ve gerçekten çalışıp çalışmadığını, iddia edildiği kadar hızlı olup olmadığını bizzat kontrol etmek gerektiğini söyledi. Yalnız dersi dinlemek yeterli değildir; ders sayfasındaki materyallerle derste görülen içerik birleştirilerek bir çalışma düzeni kurulmalıdır.

## 2. Özyinelemeli fonksiyonun iki parçası

Hoca konuya geçen hafta başlanan özyinelemeli (recursive) fonksiyonları hatırlatarak girdi ve iki temel özelliği tahtaya yazdı (ekrandan, 00:25:00).

### 2.1 Kendini çağırma

Özyinelemeli fonksiyon kendini doğrudan ya da dolaylı olarak çağırır. Ama bu çağrı parametre değiştirilerek yapılmalıdır. Hoca bunu bir soruyla açtı.

**Soru:** `f` özyinelemeli bir fonksiyonsa ve `f(5)` kendi içinde yine `f(5)`'i çağırıyorsa ne olur?
**Cevap:** Bir öğrenci önce fonksiyonun "küçülerek gideceğini" düşündü. Hoca, `f(5)` yine `f(5)`'i çağırırsa fonksiyonun tekrar kendi başına döneceğini, hiçbir zaman bir alt satıra inemeyeceğini gösterdi. `f(5)` durmadan `f(5)`'i çağırır, çağrılar yığında birikir ve sonunda yığın taşar (stack overflow). Fonksiyon hiçbir şekilde sonuç üretmez.

Bu yüzden çağrı `f(x)` biçiminde, $x \neq 5$ olacak şekilde, yani büyüyen ya da küçülen başka bir değerle yapılmalıdır (ekrandan, 00:25:00).

### 2.2 Çıkış: kendini çağırmadığı yer

İkinci özellik, fonksiyonun kendini çağırmadığı bir kısmının, yani bir çıkışının olmasıdır. Hiçbir koşula bağlı olmadan sürekli kendini çağıran fonksiyon da yığını taşırır. Daha önceki örneklerde kendini çağırma hep bir koşula bağlanmıştı: faktöriyelde gönderilen değer sıfırdan farklıysa (birden büyükse) kendini çağırıyordu; $x^n$ örneğinde $n$ 1'e eşitse artık kendini çağırmıyordu.

> **Hocanın vurgusu:** Özyinelemeli bir fonksiyonun bir kısmı kendini çağırdığı yer, bir kısmı da kendini çağırmadığı yerdir. İkisi de olmak zorundadır.

## 3. Özyineleme bağıntısı T(n) ve ağaç gösterimi

Özyinelemeli fonksiyonların analizinde $T(n)$ diye bir bağıntı yazılır. Örneğin

$$T(n) = 1 + T(n-1)$$

bağıntısı ağaç olarak kökte 1, altında tek bir $T(n-1)$ dalı biçiminde çizilir; bu iki gösterim aynıdır (ekrandan, 00:30:00). Bağıntıdaki iki terim fonksiyonun iki parçasına karşılık gelir:

- İlk terim (burada 1), fonksiyonun kendini çağırmayan kısmında yapılan iştir. Hoca bunu tahtada "çıkış" kutusuna bağladı.
- İkinci terim (burada $T(n-1)$), fonksiyonun kendini çağıran kısmının maliyetidir: $n$ geldiyse fonksiyon kendini $n-1$ ile çağırır.

Bu yapı başka biçimler de alabilir (ekrandan, 00:30:00):

- $T(n) = 1 + 2T(n-1)$: kökte 1, altında iki tane $T(n-1)$.
- $T(n) = 1 + 2T(n/2)$: kökte 1, altında iki tane $T(n/2)$.
- $T(n) = n + T(n/2)$: ilk terimin 1 olması şart değildir, $n$ de olabilir.

Birinci kısım fonksiyonun özyinelemeli çağrılmadığı durumdaki karmaşıklığı, ikinci kısım özyinelemeli çağrıldığı durumdaki karmaşıklığı gösterir.

### 3.1 Özyineleme ağacının amacı

**Soru:** Özyineleme ağacını (recursion tree) çıkarmamızın amacı ne?
**Cevap:** Özyinelemeli fonksiyonların karmaşıklığını bulmak. Özyinelemesiz bir algoritmada en içteki döngü elemanından kaç kez geçildiğine bakarak karmaşıklık çıkarılabiliyordu. Özyinelemeli yapılarda bu mümkün değildir; karmaşıklığı analiz etmek için özyineleme ağacı çıkarılır.

Yöntem şöyledir:

- Ağaç, içinde hiç $T$ kalmayana kadar adım adım açılır.
- Ağacın yüksekliği $h$ bulunur.
- Her seviyedeki işlerin toplamı bulunur ve bir örüntü (pattern) yakalanır.
- Seviye toplamları $h$ seviye boyunca toplanır; bu genellikle bir seri toplamıdır.

## 4. Faktöriyel: T(n) = 1 + T(n-1)

**Soru:** Geçen ders gördüğümüz faktöriyel için $T(n)$ nasıl yazılır?

Hoca soruyu ara öncesinde sordu, aradan sonra cevabı birlikte kurdu. Faktöriyel fonksiyonu ya doğrudan sabit bir değer döndürür (sıfırın faktöriyeli 1) ya da içinde bir kez `fak(n-1)` çağrısı yapar (ekrandan, 00:40:00). Bu yüzden

$$T(n) = 1 + T(n-1)$$

olur. Ağaç adım adım açılırsa: kökte 1 ve $T(n-1)$; sonra 1, 1 ve $T(n-2)$; sonra 1, 1, 1 ve $T(n-3)$; en sonunda içinde hiç $T$ kalmayan, alt alta dizilmiş 1'lerden oluşan bir zincir elde edilir (ekrandan, 00:40:00).

Bu ağacın yüksekliği: $n$'den başlanıp her adımda bir azalarak 1'e kadar gidildiği için $h = n$'dir. Her seviyede yalnız bir tane 1 vardır. Toplam $n$ tane 1, yani $T(n) = n = O(n)$ olur.

## 5. T(n) = n + 2T(n/4)

### 5.1 Ağacın kurulması

İkinci örnek (ekrandan, 00:40:00):

$$T(n) = n + 2T(n/4)$$

Özyinelemeli olmayan adımda $n$ iş yapılır, fonksiyon kendini iki kez $n/4$ ile çağırır. Faktöriyel kendini bir kez $n-1$ ile çağırıyordu; burada fonksiyon kendini iki kez, parametreyi dörtte birine indirerek çağırıyor.

Hoca bir sonraki adımı "kritik" diye işaretledi: $T(n/4)$ açılırken artık yeni "n" değeri $n/4$'tür. Bu yüzden o düğümde $n/4$ iş yapılır ve ondan iki tane $T(n/16)$ çıkar. Aynı şekilde $T(n/16)$ açılırken

$$T(n/16) = \frac{n}{16} + 2T(n/64)$$

olur (ekrandan, 00:40:00). Ağaç:

```text
seviye 0:                n                         -> n
seviye 1:        n/4             n/4               -> n/2
seviye 2:    n/16    n/16    n/16    n/16          -> n/4
seviye 3:    8 tane n/64                           -> n/8
...
```

> **Hocanın vurgusu:** Alt düğümü açarken onun parametresini doğru yazmak gerekir; $T(n/4)$'ün altındaki iş $n/4$'tür, çocukları $T(n/16)$'dır.

### 5.2 Seviye toplamları ve yükseklik

Seviye toplamları: birinci seviyede tek eleman $n$; ikinci seviyede $\frac{n}{4} + \frac{n}{4} = \frac{n}{2}$; üçüncü seviyede dört tane $\frac{n}{16}$, yani $\frac{n}{4}$; sonra $\frac{n}{8}$. Her seviye bir öncekinin yarısıdır (ekrandan, 00:50:00):

$$T(n) = n + \frac{n}{2} + \frac{n}{4} + \frac{n}{8} + \dots$$

Yükseklik için bir öğrenci "16'ya bölünüyor" dedi; hoca düzeltti: $n$ önce $n/4$'e, sonra $n/16$'ya, sonra $n/64$'e gider, yani her adımda dörtte birine iner. Geçen hafta her adımda yarıya bölünen yapıda yüksekliğin $\log_2 n$ olduğu görülmüştü. Her adımda 4'e bölünürse $n$'den 1'e $\log_4 n$ adımda inilir: $h = \log_4 n$.

Hoca burada öğrencilere hesabı tamamlamaları için beş dakika verdi.

### 5.3 Seri toplamı

Hesap tahtada şöyle kuruldu (ekrandan, 01:00:00). Önce $n$ parantezine alınır:

$$T(n) = n\left(1 + \frac{1}{2} + \frac{1}{4} + \frac{1}{8} + \dots\right) = n\sum_{i=0}^{\log_4 n}\left(\frac{1}{2}\right)^i$$

Geometrik seri formülüyle (önceki haftalarda görülen $\sum_{i=0}^{h} a^i = \frac{a^{h+1}-1}{a-1}$):

$$T(n) = n\cdot\frac{\left(\frac{1}{2}\right)^{\log_4 n+1} - 1}{\frac{1}{2} - 1} = n\cdot\frac{1 - \left(\frac{1}{2}\right)^{\log_4 n+1}}{1 - \frac{1}{2}} = 2n\left(1 - \left(\frac{1}{2}\right)^{\log_4 n+1}\right)$$

Pay ve payda $-1$ ile çarpıldı; payda $\frac{1}{2}$ olduğu için öndeki çarpan $2n$ oldu. Sonra

$$\left(\frac{1}{2}\right)^{\log_4 n+1} = 2^{-\log_4 n - 1} = \frac{2^{-\log_4 n}}{2}$$

yazılır. Taban ile üs yer değiştirebilir: $2^{-\log_4 n} = n^{-\log_4 2} = n^{-1/2}$. Böylece

$$T(n) = 2n\left(1 - \frac{n^{-1/2}}{2}\right) = 2n\left(1 - \frac{1}{2\sqrt{n}}\right) = 2n - \sqrt{n}$$

bulunur.

**Soru:** (Bir öğrenci hocanın bir ara adımda yazdığı ifade üzerine) Paydada kök değil $n^2$ olması gerekmez mi?
**Cevap:** Hoca bir ara adımı yanlış yazdığını fark etti ve düzeltti: üsteki ifade $n^{-\log_4 2}$ olmalı, $\log_4 2 = \frac{1}{2}$ olduğundan sonuç $n^{-1/2}$, yani paydada $\sqrt{n}$ kalır.

**Soru:** Bir üst satırda $2^{-\log_4 n - 1}$ var; taban değiştirince $-\frac{1}{2}$ gelir, yanındaki $-1$ ile birlikte $-\frac{3}{2}$ olmaz mı?
**Cevap:** Öğrenci kendisi fark etti: bir sonraki adımda $-1$ üssü ayrı olarak paydaya "bölü 2" diye indirilmişti. Yani $2^{-\log_4 n - 1} = \frac{n^{-1/2}}{2}$; ikisi ayrı ayrı işlenir.

Python ile $n = 4^6$ için ağaç toplamı ile $2n - \sqrt{n}$ karşılaştırıldı; ikisi de 8128 çıktı.

### 5.4 Big O gösterimi

Hoca burada, ayrıntısı ileride görülecek olan Big O gösterimini kısaca tanıttı. Bir karmaşıklık ifadesi Big O ile yazılırken $n$'in en yüksek dereceli terimi alınır, sabit katsayılar yazılmaz. Örneğin $n^2 - 3n$ ya da $7n^2 - 3n$ için karmaşıklık $O(n^2)$'dir; işi asıl karmaşıklaştıran kısım $n^2$'dir (ekrandan, 01:00:00). $2n - \sqrt{n}$'de bir terimin üssü 1, diğerininki $\frac{1}{2}$ olduğundan büyük olan kalır:

$$T(n) = n + 2T(n/4) = 2n - \sqrt{n} = O(n)$$

> **Hocanın vurgusu:** Asıl kritik nokta ağacı kurup adım adım açmak, her seviyedeki toplam işlem sayısını bulup örüntüyü yakalamak ve yüksekliği görmektir. Bunları yaptıktan sonra geri kalanı tamamen matematiktir.

## 6. T(n) = 8T(n/2) + n

Aradan sonra çözülen bağıntı (ekrandan, 01:20:00):

$$T(n) = 8T(n/2) + n$$

Kökte $n$, altında sekiz tane $T(n/2)$ vardır. Bir adım açılınca her $n/2$ düğümünden sekiz tane $T(n/4)$ çıkar.

**Soru:** Tahtada işaretlenen kısımda (bir $n/2$ düğümünün altında) kaç tane $T(n/4)$ var?
**Cevap:** Sekiz tane.

Seviyeler (ekrandan, 01:20:00):

| Seviye | Düğüm sayısı | Düğüm başına iş | Seviye toplamı |
|---|---|---|---|
| 0 | 1 | $n$ | $n$ |
| 1 | 8 | $n/2$ | $4n$ |
| 2 | 64 | $n/4$ | $16n$ |
| 3 | 512 | $n/8$ | $64n$ |

$$T(n) = n + 4n + 16n + 64n + \dots$$

Her adımda $n$ ikiye bölündüğü için $h = \log_2 n$'dir. Hoca devamını öğrencilere beş dakika süre vererek çözdürdü.

**Soru:** Çözüm nedir?
**Cevap:** Bir öğrenci katsayıları düşünmezse ifadede $n^2$ ve $\log_2 n$ yer aldığını söyledi; hoca sonucun $n^2$ çıkmadığını belirtti. Sohbetten doğru cevabı yazan öğrencinin sonucu $\frac{4n^3 - n}{3}$ idi, yani $n^3$.

Hesap (ekrandan, 01:25:00):

$$T(n) = n\sum_{i=0}^{\log_2 n}4^i = n\cdot\frac{4^{\log_2 n+1} - 1}{4 - 1} = \frac{n}{3}\left(4\cdot 4^{\log_2 n} - 1\right)$$

Taban ve üs yer değiştirince $4^{\log_2 n} = n^{\log_2 4} = n^2$ olur:

$$T(n) = \frac{n}{3}\left(4n^2 - 1\right) = \frac{4n^3 - n}{3} = O(n^3)$$

Python ile $n = 2^{10}$ için ağaç toplamı ile kapalı form aynı çıktı.

**Soru:** Toplam ifadesinde üssü bir artırıp $-1$ yazdığımız, sonra böldüğümüz bu açılımın adı ne, neyi elde etmiş oluyoruz?
**Cevap:** Bu bir seri toplamıdır, $\sum_{i=0}^{h} a^i$ biçimindeki serinin toplam formülüdür. Konu olarak serilerin içindedir ve önceki haftalarda çözülmüştü.

## 7. T(n) = n² + 8T(n/2)

Sonraki bağıntıda kök işi $n$ yerine $n^2$'dir (ekrandan, 01:30:00):

$$T(n) = n^2 + 8T(n/2)$$

Hoca önce yalnız ağacı açıp $T(n) = \dots \sum \dots$ biçimine getirmeyi, matematik kısmına girmemeyi istedi. Yükseklik önceki problemle aynıdır: yine $T(n/2)$ olduğundan her adımda yarıya inilir, $h = \log_2 n$. Değişen, her seviyedeki toplamdır.

> **Hocanın vurgusu:** Buradaki en "tricky" kısım, $T(n/2)$ açılırken düğümdeki işin $\left(\frac{n}{2}\right)^2$ olduğunu görmektir.

Seviyeler (ekrandan, 01:35:00):

| Seviye | Düğüm sayısı | Düğüm başına iş | Seviye toplamı |
|---|---|---|---|
| 0 | 1 | $n^2$ | $n^2$ |
| 1 | 8 | $(n/2)^2$ | $2n^2$ |
| 2 | 64 | $(n/4)^2$ | $4n^2$ |
| 3 | 512 | $(n/8)^2$ | $8n^2$ |

> **Ders sonrası not:** Hoca seviye toplamlarını sözlü olarak ve tahtada $n^2 + 2n^2 + 8n^2 + 16n^2 + \dots$ diye yazdı (ekrandan, 01:35:00). Doğrusu $64\cdot\frac{n^2}{16} = 4n^2$, $512\cdot\frac{n^2}{64} = 8n^2$ olduğundan $n^2 + 2n^2 + 4n^2 + 8n^2 + \dots$'dir. Hoca sonraki satırda seriyi $\sum 2^i$ olarak doğru kurduğu için sonuç değişmez.

$$T(n) = n^2\sum_{i=0}^{\log_2 n}2^i = n^2\cdot\frac{2^{\log_2 n+1} - 1}{2 - 1} = n^2\left(2\cdot 2^{\log_2 n} - 1\right) = n^2(2n - 1) = 2n^3 - n^2 = O(n^3)$$

**Soru:** Ağaçta $n^2$, $(n/2)^2$, $(n/4)^2$ diye ilerlememizin sebebi bağıntının $n^2$ ile başlaması mı? Her parçanın sekize ayrılmasının sebebi de $8T(n/2)$ olması mı?
**Cevap:** Evet. Ağaçta çizilen şey ile bağıntıda yazılan şey aynıdır, aralarında fark yoktur.

## 8. T(n) = 4T(n/3) + 1 ve T(n) = 9T(n/3) + 1

### 8.1 T(n) = 4T(n/3) + 1

Hoca "biraz daha uyumsuz" bir örnek verdi (ekrandan, 01:40:00):

$$T(n) = 4T(n/3) + 1$$

Kökte 1, altında dört tane $T(n/3)$ vardır. İkinci seviyede her düğümden dört tane $T(n/9)$ çıkar. Her düğümdeki iş 1 olduğu için seviye toplamları düğüm sayılarına eşittir: $1, 4, 16, 64, \dots$

**Soru:** $h$ nedir?
**Cevap:** Her seferinde üçe bölündüğü için $\log_3 n$.

$$T(n) = \sum_{i=0}^{\log_3 n}4^i = \frac{4^{\log_3 n+1} - 1}{4 - 1} = \frac{4\cdot 4^{\log_3 n} - 1}{3} = \frac{4\cdot n^{\log_3 4} - 1}{3}$$

Bu ifade daha fazla sadeleşmez. Big O ile $n$'in en yüksek dereceli terimi alınır (ekrandan, 01:40:00):

$$T(n) = O\left(n^{\log_3 4}\right)$$

### 8.2 T(n) = 9T(n/3) + 1

Hoca aynı yapıda 4 yerine 9 konunca sonucun ne olacağını sordu ve beş dakika süre verdi (ekrandan, 01:40:00). Öğrencilerin hepsi $n^2$ cevabını verdi ve cevap doğruydu. Bu kez seviye toplamları $9^i$ olur, yükseklik yine $\log_3 n$'dir:

$$T(n) = \sum_{i=0}^{\log_3 n}9^i = \frac{9^{\log_3 n+1} - 1}{9 - 1} = \frac{9\cdot n^{\log_3 9} - 1}{8} = \frac{9n^2 - 1}{8} = O(n^2)$$

(Ara adımlar eklendi; hoca sonucu "$9n^2 - 1$ bölü 8 gibi bir şey" diye verdi.) Python ile $n = 3^7$ için her iki bağıntının ağaç toplamı kapalı formlarla aynı çıktı.

## 9. Kısa yol: "master kuralı"

**Soru:** İfade hep "1 + katsayı · T" biçiminde gidiyorsa, adımları atlayıp doğrudan sonuca gidebilir miyiz? Örneğin son örnekte katsayı 9'du ve sonuçta $n$ üzerine $\log_3 9$ geldi; taban ve üs yer değiştirdiği için katsayıyı doğrudan kullanmış olduk.
**Cevap:** Bununla ilgili bir formülasyon vardır; literatürde hocanın hatırladığı kadarıyla "master kuralı" diye geçer ve ileride algoritma analizi dersinde görülecektir. Belli yapılar için özyineleme ağacını kurmadan sonucu kısa yoldan üretmek mümkündür. Ama bu kural her yapıya uygulanamaz; özyineleme ağacıyla çözüm ise her yapıya uygulanabilir. Asıl mantığı yakalamak bu yüzden önemlidir.

> **Ek bilgi (derste anlatılmadı):** Bu kural literatürde "Master Teoremi" (master theorem) olarak bilinir. $T(n) = aT(n/b) + f(n)$ biçimindeki bağıntılarda $f(n)$, $n^{\log_b a}$ ile karşılaştırılır. $f(n)$ bundan polinom olarak küçükse sonuç $\Theta(n^{\log_b a})$'dır; derste çözülen $8T(n/2)+n$, $4T(n/3)+1$ ve $9T(n/3)+1$ örnekleri bu duruma girer. $n-1$ ile küçülen $2T(n-1)+1$ gibi bağıntılar bu kalıba uymaz.

## 10. T(n) = 4T(n/3) + n

Sonraki bağıntı (ekrandan, 01:50:00):

$$T(n) = 4T(n/3) + n$$

Kökte $n$, altında dört tane $T(n/3)$ vardır. İkinci adımda her $n/3$ düğümünden dört tane $T(n/9)$, onlardan da $T(n/27)$'ler çıkar. Bir öğrenci önce ikinci seviyeyi "$16n$ bölü 3" dedi; hoca alt düğümlerin $n/3$ değil $n/9$ olduğunu hatırlattı, doğru değer $\frac{16n}{9}$ oldu.

| Seviye | Düğüm sayısı | Düğüm başına iş | Seviye toplamı |
|---|---|---|---|
| 0 | 1 | $n$ | $n$ |
| 1 | 4 | $n/3$ | $4n/3$ |
| 2 | 16 | $n/9$ | $16n/9$ |
| 3 | 64 | $n/27$ | $64n/27$ |

Hoca bunun "çok da güzel görünmediğini" söyledi ve seri olarak yazdırdı. Oranlar $\frac{4}{3}, \frac{16}{9}, \frac{64}{27}$ olduğundan bunlar $\frac{4}{3}$'ün kuvvetleridir; yükseklik $\log_3 n$'dir (ekrandan, 01:50:00):

$$T(n) = n\sum_{i=0}^{\log_3 n}\left(\frac{4}{3}\right)^i = n\cdot\frac{\left(\frac{4}{3}\right)^{\log_3 n+1} - 1}{\frac{4}{3} - 1}$$

Hoca hesabın adım adım götürülünce "kabaca $n^{\log_3 4}$" mertebesinde bir sonuç vereceğini söyledi ve gerisini öğrencilere bıraktı. Tamamlanmış hâli Örnek Sorular bölümündedir.

## 11. n-1 ile küçülen yapılar: 2T(n-1) + 1 ve T(n-1) + T(n-2) + 1

### 11.1 T(n) = 2T(n-1) + 1

Bu bağıntı basit görünür (ekrandan, 01:55:00):

$$T(n) = 2T(n-1) + 1$$

Önceki örneklerde parametre $n/2$, $n/3$ gibi bölünüyordu ve yükseklik $\log_k n$ oluyordu. Burada her adımda yalnız bir azaldığı için ağacın yüksekliği $n$'dir. Hoca bunun karmaşıklığı ciddi biçimde artıran bir durum olduğunu söyledi.

Ağaç: kökte 1, altında iki $T(n-1)$; onların her birinden iki $T(n-2)$; ve böyle devam eder. Seviye toplamları $1, 2, 4, 8, \dots$ olur (ekrandan, 01:55:00):

$$T(n) = 1 + 2 + 4 + 8 + \dots = \sum_{i=0}^{n}2^i = \frac{2^{n+1} - 1}{2 - 1} = O(2^n)$$

> **Hocanın vurgusu:** $2^n$ çok büyük bir karmaşıklıktır; $n^2$ ya da $n^4$ gibi ifadeler $2^n$'in yanında çok küçük kalır.

### 11.2 T(n) = T(n-1) + T(n-2) + 1

Sonra hoca şu bağıntıyı yazdı (ekrandan, 01:55:00):

$$T(n) = T(n-1) + T(n-2) + 1$$

Burada da fonksiyon kendini iki kez çağırır, ama biri $n-1$, diğeri $n-2$ iledir. Önceki bağıntı $T(n-1) + T(n-1) + 1$ diye düşünülebilir.

**Soru:** Bu iki bağıntıdan hangisinin karmaşıklığı daha fazladır?
**Cevap:** Bir öğrenci ikisinin aynı olacağını düşündü; hoca "hayır" dedi. İkincide çağrılardan biri $n-2$ ile yapıldığı için parametreyi daha hızlı düşürür. Bu yüzden üstteki ($2T(n-1)+1$) daha fazla işlem yaptırır.

İkinci bağıntının ağacı dengeli değildir. Hep $n-2$ ile inen dallar yaklaşık $n/2$ çağrıda biterken hep $n-1$ ile inen dallar $n$ çağrıda biter. Bazı dallar daha yukarıda, bazıları daha aşağıda sonlanır. Hocanın deyişiyle şimdiye kadar görülen bütün ağaçlar dengeliydi, bu ise dengesiz bir ağaçtır. Tam (dolu) hâlinin karmaşıklığı $2^n$ iken bu azaltılmış hâlin karmaşıklığı

$$O\left(\left(\frac{1+\sqrt{5}}{2}\right)^n\right)$$

olur. $\frac{1+\sqrt{5}}{2} \approx 1.618$ altın oran olarak bilinen irrasyonel sayıdır. Yani ilki $2^n$ iken bu yaklaşık $1.618^n$'dir. Hoca bu sonucun nasıl çıktığına girmedi, ama öğrencilerin üzerinde uğraşmasını şiddetle tavsiye etti.

> **Ek bilgi (derste anlatılmadı):** Bu sonuç $T(n) = T(n-1) + T(n-2)$ biçimindeki doğrusal yineleme bağıntısının karakteristik denkleminden gelir. $T(n) = r^n$ denenirse $r^2 = r + 1$ elde edilir; bunun pozitif kökü $r = \frac{1+\sqrt{5}}{2}$'dir. Bu yüzden çözüm bu kökün $n$. kuvvetiyle büyür; sondaki $+1$ terimi büyüme hızını değiştirmez.

## 12. Fibonacci sayılarının karmaşıklığı

Hoca son bağıntının daha önce görülen bir özyinelemeli algoritmanın karmaşıklığı olduğunu söyledi ve hatırlatmak için şunu yazdı:

$$f(n) = f(n-1) + f(n-2)$$

**Soru:** Bir fonksiyonun değeri bir önceki ve iki önceki değerinin toplamı; bunu daha önce nerede gördük?
**Cevap:** Fibonacci sayıları.

$n$. Fibonacci sayısını bu yapıda bir özyinelemeli fonksiyonla hesaplamanın karmaşıklığı yaklaşık $1.618^n$'dir.

**Soru:** $n$. Fibonacci sayısını özyinelemeli fonksiyon kullanmadan doğrudan bulmak kaç işlem sürer?
**Cevap:** Sayılar $1, 1, 2, 3, 5, 8, 13, \dots$ diye her seferinde önceki ikisi toplanarak bulunur (ekrandan, 02:00:00). Bir öğrenci $n-1$ işlem dedi; hoca bunun $O(n)$ olduğunu söyledi.

**Soru:** $O(n)$ ile $O(1.618^n)$'den hangisi daha büyük?
**Cevap:** Üstlü olan, çok çok daha büyük. Fibonacci'yi özyinelemeli çözmeye kalkmak mevcut $O(n)$'lik çözümden çok daha kötüdür (ekrandan, 02:10:00).

## 13. Fibonacci'yi matris kuvvetiyle O(log n)'de hesaplamak

### 13.1 Soru

Hoca tahtaya şu soruyu yazdı (ekrandan, 02:10:00): "Acaba $n$. Fibonacci sayısını $O(n)$'den düşük karmaşıklıkla hesaplayabilir miyiz?"

İlk bakışta bu pek mümkün görünmez: her Fibonacci sayısı kendisinden önceki iki sayıya doğrudan bağlıdır, her adımda bir sayı elde edilir ve $n$. sayıya ulaşmak için $n$ adım atmak gerekir. Hoca cevabın "evet" olduğunu ve bunun yine özyinelemeli, ama az önceki yapıdan farklı bir yapıyla yapılacağını söyledi.

### 13.2 F matrisinin kuvvetleri

$2 \times 2$'lik bir $F$ matrisi tanımlandı (ekrandan, 02:20:00):

$$F = \begin{bmatrix} 1 & 1 \\ 1 & 0 \end{bmatrix}$$

Kuvvetleri tahtada tek tek hesaplandı:

$$F^2 = \begin{bmatrix} 1 & 1 \\ 1 & 0 \end{bmatrix}\begin{bmatrix} 1 & 1 \\ 1 & 0 \end{bmatrix} = \begin{bmatrix} 2 & 1 \\ 1 & 1 \end{bmatrix}, \quad F^3 = \begin{bmatrix} 2 & 1 \\ 1 & 1 \end{bmatrix}\begin{bmatrix} 1 & 1 \\ 1 & 0 \end{bmatrix} = \begin{bmatrix} 3 & 2 \\ 2 & 1 \end{bmatrix}$$

$$F^4 = \begin{bmatrix} 3 & 2 \\ 2 & 1 \end{bmatrix}\begin{bmatrix} 1 & 1 \\ 1 & 0 \end{bmatrix} = \begin{bmatrix} 5 & 3 \\ 3 & 2 \end{bmatrix}, \quad F^5 = \begin{bmatrix} 5 & 3 \\ 3 & 2 \end{bmatrix}\begin{bmatrix} 1 & 1 \\ 1 & 0 \end{bmatrix} = \begin{bmatrix} 8 & 5 \\ 5 & 3 \end{bmatrix}$$

Fibonacci dizisi $1, 1, 2, 3, 5, 8, \dots$ ile karşılaştırılınca 5. Fibonacci sayısının 5 olduğu ve $F^5$'in içinde yer aldığı görülür. Genel olarak (ekrandan, 02:20:00):

$$F^n = \begin{bmatrix} fib(n+1) & fib(n) \\ fib(n) & fib(n-1) \end{bmatrix}$$

Yani $F$'in $n$. kuvveti hesaplanırsa $n$. Fibonacci sayısı köşegen dışındaki elemanda bulunur.

### 13.3 Neden O(log n)?

Bir $2\times2$ matrisin $n$. kuvveti art arda çarpmayla hesaplanırsa karmaşıklık $O(n)$ olur. Ama daha önce bir sayının $n$. kuvvetini ($x^n$) $O(n)$ yerine $O(\log_2 n)$ karmaşıklıkla hesaplayan bir fonksiyon yazılmıştı (ekrandan, 02:25:00). Burada üssü alınan şey bir sayı değil bir matristir; ancak bu matrisin çok temel bir özelliği vardır: boyutu hep $2\times2$'dir, $n$'e bağlı değildir. 9. Fibonacci sayısını bulurken kullanılan $F$ ile 25. sayıyı bulurken kullanılan $F$ aynıdır; biri $2\times2$, öteki $9\times9$ değildir.

**Soru:** $2\times2$'lik bir matrisi başka bir $2\times2$'lik matrisle çarparken kaç işlem yapmamız gerekir?
**Cevap:** Bir öğrenci 4 çarpma dedi. Hocanın asıl vurguladığı nokta, bu sayının $n$'e bağlı olmadığıydı: $n$ ne olursa olsun bir $2\times2$ matris çarpımındaki işlem sayısı sabittir. Matrisin kenarı $n$ değil, sabit olarak 2'dir.

> **Ders sonrası not:** Derste $2\times2$ matris çarpımı için 4 çarpma işlemi kabul edildi. Standart yöntemle iki $2\times2$ matrisin çarpımı 8 çarpma ve 4 toplama gerektirir (sonuç matrisinin 4 elemanının her biri 2 çarpım ve 1 toplamdır). Hocanın vurguladığı sonuç değişmez: işlem sayısı $n$'den bağımsız bir sabittir.

Bu yüzden sayılar için tanımlanan hızlı üs alma algoritması küçük değişikliklerle matrise uyarlanırsa $F^n$, dolayısıyla $n$. Fibonacci sayısı $O(\log_2 n)$ karmaşıklıkla bulunur. Hocanın örnekleriyle 1000. Fibonacci sayısı yaklaşık 10, 4000. sayı yaklaşık 12, 1 milyonuncu sayı yaklaşık 20 adımda elde edilir (çarpmalardan gelen bir miktar sabit iş eklenir). Kontrol: $\log_2 1000 \approx 9.97$, $\log_2 4000 \approx 11.97$, $\log_2 10^6 \approx 19.93$.

> **Hocanın vurgusu:** Bunu mutlaka kodunu yazarak yapın. Önce bir sayının kuvvetini hızlı bulan fonksiyonu yazın, sonra onu matrisin kuvvetini bulan forma getirin. 1 milyonuncu Fibonacci sayısını hem iki-üç değişkenle ilerleyen standart $O(n)$ yöntemle hem de bu yöntemle bulmaya çalışın ve farkı kendiniz görün. Birinin anlattığını kendiniz kontrol edip kendinizi ikna etmeniz "birinci elden gözlem"dir.

> **Ek bilgi (derste anlatılmadı):** Hızlı üs almada $x^n$, $n$ çiftse $\left(x^{n/2}\right)^2$, tekse $x\cdot x^{n-1}$ olarak hesaplanır; böylece her iki adımda en az bir kez $n$ yarıya iner ve çarpma sayısı en fazla yaklaşık $2\log_2 n$ olur. Matris sürümünde $x$ yerine $F$, 1 yerine birim matris kullanılır. 1 milyonuncu Fibonacci sayısı yaklaşık 209 bin basamaklıdır; bu yüzden bunu gerçekten hesaplamak için C'deki standart tamsayı türleri yetmez, büyük sayı aritmetiği gerekir.

## 14. İncelenmesi önerilen kod: bağlantılı bileşen etiketleme

Hoca dersin kod örnekleri arasında bulunan Connected Component Labeling (bağlantılı bileşen etiketleme) kodunun incelenmesini önerdi. Bu kod bir matrisin içindeki birbirine bağlı bileşenleri bulur: hangi elemanların birbirine bağlı olduğunu ve kaç tane bileşen bulunduğunu belirler. Kod özyinelemelidir; nasıl çalıştığı ve problemi özyinelemeyle nasıl zarif biçimde çözdüğü incelenmelidir. Kodun kendisi derste gösterilmedi.

## Örnek Sorular

### Soru 1

(derste sözlü, 00:22:12) Özyinelemeli bir `f` fonksiyonunda `f(5)` kendi içinde yine `f(5)`'i çağırırsa ne olur?

**Çözüm:** Fonksiyon her çağrıda kendi başına döner ve hiçbir zaman bir alt satıra inemez. Çağrılar sonsuza kadar yığında birikir ve yığın taşar (stack overflow). Çağrının farklı bir parametreyle ($x \neq 5$) yapılması ve kendini çağırmayan bir çıkışın bulunması gerekir.

### Soru 2

(derste sözlü, 00:27:47) Faktöriyel fonksiyonu için $T(n)$ nasıl yazılır, karmaşıklığı nedir?

**Çözüm:** $T(n) = 1 + T(n-1)$. Ağaç tek dallı bir zincirdir, yükseklik $n$, her seviyede 1 iş vardır; $T(n) = n = O(n)$ (ekrandan, 00:40:00).

### Soru 3

(ekrandan, 00:40:00) $T(n) = n + 2T(n/4)$ bağıntısını özyineleme ağacıyla çözün.

**Çözüm:** Seviye toplamları $n, \frac{n}{2}, \frac{n}{4}, \dots$, $h = \log_4 n$.
$T(n) = n\sum_{i=0}^{\log_4 n}\left(\frac{1}{2}\right)^i = 2n\left(1 - \frac{1}{2\sqrt{n}}\right) = 2n - \sqrt{n} = O(n)$ (ekrandan, 01:00:00).

### Soru 4

(ekrandan, 01:20:00) $T(n) = 8T(n/2) + n$ bağıntısını çözün.

**Çözüm:** Seviye toplamları $n, 4n, 16n, 64n, \dots$, $h = \log_2 n$.
$T(n) = n\sum_{i=0}^{\log_2 n}4^i = \frac{n}{3}(4n^2 - 1) = \frac{4n^3 - n}{3} = O(n^3)$ (ekrandan, 01:25:00).

### Soru 5

(ekrandan, 01:30:00) $T(n) = n^2 + 8T(n/2)$ bağıntısını önce açık toplam biçimine getirin, sonra çözün.

**Çözüm:** Seviye toplamları $n^2, 2n^2, 4n^2, 8n^2, \dots$, $h = \log_2 n$.
$T(n) = n^2\sum_{i=0}^{\log_2 n}2^i = n^2(2n - 1) = 2n^3 - n^2 = O(n^3)$ (ekrandan, 01:35:00).

### Soru 6

(ekrandan, 01:40:00) $T(n) = 4T(n/3) + 1$ bağıntısını çözün.

**Çözüm:** Seviye toplamları $1, 4, 16, 64, \dots$, $h = \log_3 n$.
$T(n) = \sum_{i=0}^{\log_3 n}4^i = \frac{4n^{\log_3 4} - 1}{3} = O(n^{\log_3 4})$.

### Soru 7

(ekrandan, 01:40:00) $T(n) = 9T(n/3) + 1$ ise Big O gösteriminde karmaşıklık nedir? (Beş dakika süre verildi.)

**Çözüm:** $T(n) = \sum_{i=0}^{\log_3 n}9^i = \frac{9n^2 - 1}{8} = O(n^2)$. Derste öğrencilerin hepsi $n^2$ cevabını verdi.

### Soru 8

(ekrandan, 01:50:00) $T(n) = 4T(n/3) + n$ bağıntısını çözün.

**Çözüm:** Seviye toplamları $n, \frac{4n}{3}, \frac{16n}{9}, \frac{64n}{27}, \dots$, $h = \log_3 n$; $T(n) = n\sum_{i=0}^{\log_3 n}\left(\frac{4}{3}\right)^i$. Hoca sonucun kabaca $n^{\log_3 4}$ mertebesinde olacağını söyledi.

> **Çözüm (derste verilmedi):** Geometrik seri ile
> $T(n) = n\cdot\frac{\left(\frac{4}{3}\right)^{\log_3 n+1} - 1}{\frac{4}{3} - 1} = 3n\left(\frac{4}{3}\cdot\frac{4^{\log_3 n}}{3^{\log_3 n}} - 1\right) = 3n\left(\frac{4}{3}\cdot\frac{n^{\log_3 4}}{n} - 1\right) = 4n^{\log_3 4} - 3n$.
> $\log_3 4 \approx 1.26 > 1$ olduğundan $T(n) = O(n^{\log_3 4})$. Python ile $n = 3^7$ için ağaç toplamı ile $4n^{\log_3 4} - 3n$ aynı çıktı (58975).

### Soru 9

(derste sözlü, 01:54:13) $T(n) = 2T(n-1) + 1$ ile $T(n) = T(n-1) + T(n-2) + 1$'den hangisinin karmaşıklığı daha fazladır?

**Çözüm:** Birincisi. İlki $\sum_{i=0}^{n}2^i = 2^{n+1} - 1 = O(2^n)$'dir (ekrandan, 01:55:00). İkincide bir dal $n-2$ ile daha hızlı küçüldüğü için ağaç dengesizdir ve karmaşıklık $O\left(\left(\frac{1+\sqrt{5}}{2}\right)^n\right) \approx O(1.618^n)$ olur.

### Soru 10

(ekrandan, 02:10:00) $n$. Fibonacci sayısını $O(n)$'den düşük karmaşıklıkla hesaplayabilir miyiz? (Hoca bunun kodunun yazılmasını ve 1 milyonuncu Fibonacci sayısında standart yöntemle karşılaştırılmasını ödev olarak önerdi.)

**Çözüm:** Evet. $F = \begin{bmatrix}1&1\\1&0\end{bmatrix}$ için $F^n = \begin{bmatrix}fib(n+1)&fib(n)\\fib(n)&fib(n-1)\end{bmatrix}$ olduğundan (ekrandan, 02:20:00) $F^n$ hızlı üs almayla $O(\log_2 n)$ matris çarpımıyla hesaplanır; $2\times2$ çarpımın maliyeti sabittir.

> **Çözüm (derste verilmedi):** Aşağıdaki C kodu ajan tarafından yazıldı, `gcc -Wall` ile uyarısız derlendi ve çalıştırıldı. Çıktı ilk on sayı için `1 1 2 3 5 8 13 21 34 55`, `fib(50) = 12586269025`, `fib(90) = 2880067194370816120` oldu (Python ile doğrulandı). `unsigned long long` en fazla 93. Fibonacci sayısına kadar yeter; 1 milyonuncu sayı için büyük sayı aritmetiği gerekir.

```c
#include <stdio.h>

typedef unsigned long long ull;

/* C = A * B (2x2) */
void matcarp(ull A[2][2], ull B[2][2], ull C[2][2]) {
    ull T[2][2];
    int i, j;
    for (i = 0; i < 2; i++)
        for (j = 0; j < 2; j++)
            T[i][j] = A[i][0] * B[0][j] + A[i][1] * B[1][j];
    for (i = 0; i < 2; i++)
        for (j = 0; j < 2; j++)
            C[i][j] = T[i][j];
}

/* R = M^n, hizli us alma: O(log n) matris carpimi */
void matus(ull M[2][2], int n, ull R[2][2]) {
    ull taban[2][2] = {{M[0][0], M[0][1]}, {M[1][0], M[1][1]}};
    R[0][0] = 1; R[0][1] = 0; R[1][0] = 0; R[1][1] = 1; /* birim matris */
    while (n > 0) {
        if (n % 2 == 1)
            matcarp(R, taban, R);
        matcarp(taban, taban, taban);
        n /= 2;
    }
}

ull fib(int n) {
    ull F[2][2] = {{1, 1}, {1, 0}};
    ull R[2][2];
    if (n == 0) return 0;
    matus(F, n, R);
    return R[0][1]; /* F^n = [[fib(n+1), fib(n)], [fib(n), fib(n-1)]] */
}

int main(void) {
    int n;
    for (n = 1; n <= 10; n++)
        printf("%llu ", fib(n));
    printf("\nfib(50) = %llu\nfib(90) = %llu\n", fib(50), fib(90));
    return 0;
}
```

### Soru 11

(derste sözlü, 02:20:51) İki $2\times2$ matrisi çarparken kaç işlem yapılır? Bu sayı $n$'e bağlı mı?

**Çözüm:** Derste 4 çarpma cevabı kabul edildi; standart yöntemle 8 çarpma ve 4 toplama yapılır. Asıl önemli olan, bu sayının $n$'e bağlı olmaması, sabit olmasıdır; bu yüzden $F^n$'in hızlı üs almayla hesabı $O(\log n)$ kalır.

## Dersin Toparlaması

Bu derste özyinelemeli fonksiyonların karmaşıklığı özyineleme ağacı yöntemiyle analiz edildi. Özyinelemeli bir fonksiyonun değişen parametreyle kendini çağıran kısmı ve kendini çağırmayan bir çıkışı olmalıdır; $T(n)$ bağıntısının ilk terimi çıkış kısmındaki işi, ikinci terimi özyinelemeli çağrıların maliyetini gösterir. Ağaç, içinde $T$ kalmayana kadar açılır; yükseklik ($n-1$ ile küçülmede $n$, $n/k$ ile küçülmede $\log_k n$) ve seviye toplamları bulunur, sonra geometrik seri toplanır ve sonuç Big O ile en yüksek dereceli terime indirgenir. Bu yolla $n + 2T(n/4) = O(n)$, $8T(n/2) + n = O(n^3)$, $n^2 + 8T(n/2) = O(n^3)$, $4T(n/3) + 1 = O(n^{\log_3 4})$, $9T(n/3) + 1 = O(n^2)$, $2T(n-1) + 1 = O(2^n)$ bulundu. Kısa yoldan sonuç veren "master kuralı" ileride görülecek, ama her yapıya uygulanamaz; ağaç yöntemi her yapıda çalışır.

Son bölümde $T(n-1) + T(n-2) + 1$ bağıntısının dengesiz bir ağaç verdiği ve karmaşıklığının altın oranın $n$. kuvveti ($\approx 1.618^n$) olduğu, bunun da Fibonacci sayısını özyinelemeli hesaplamanın maliyeti olduğu görüldü. Döngüyle $O(n)$ olan bu hesap, $F = \begin{bmatrix}1&1\\1&0\end{bmatrix}$ matrisinin kuvvetlerinin Fibonacci sayılarını içermesi ve $2\times2$ matris çarpımının sabit maliyetli olması sayesinde, daha önce yazılan hızlı üs alma fonksiyonu matrise uyarlanarak $O(\log n)$'e indirilebilir. Hoca bunun kodlanıp büyük $n$ değerlerinde standart yöntemle karşılaştırılmasını ve dersin kodları arasındaki özyinelemeli bağlantılı bileşen etiketleme kodunun incelenmesini önerdi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
