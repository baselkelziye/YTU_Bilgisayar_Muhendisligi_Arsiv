# Ders 9 Lab Genişletilmiş Notu: Vize Sorularının Değerlendirmesi: Aralık Sayma, Bağlı Listenin Ortası ve Heap Sorusu

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Oturumun Amacı
- 2. Bağlı Listenin Ortadaki Elemanını Bulma
- 3. Bir Sayının Kaç Aralıkta Yer Aldığını Logaritmik Zamanda Bulma
- 4. Max-Heap'te extract_max Sonrası Bilinmeyen Eleman
- 5. Veri Yapılarını Kendiniz Kodlayın
- Örnek Sorular
- Dersin Toparlaması

## 1. Oturumun Amacı

Bu uygulama saatinde yeni bir konu işlenmez. Oturumun büyük kısmı vize sınavı üzerine öğrencilerle yapılan konuşmaya ayrılır; akademik kısım, sınavdaki algoritma sorularının birlikte tartışılmasıdır. Öğrenciler kendi çözümlerini anlatır, hoca beklenen çözüm fikrini whiteboard üzerinde örnekle gösterir. Üç soru öne çıkar: bağlı listenin ortadaki elemanını bulma, bir sayının kaç aralıkta yer aldığını logaritmik zamanda bulma ve harf değerli bir max-heap'te `extract_max` sonrası bilinmeyen bir düğümün olası değerleri.

## 2. Bağlı Listenin Ortadaki Elemanını Bulma

Sınavda bir bağlı listenin ortadaki elemanını bulan bir algoritma istenmiştir. Bir öğrenci çözümünü şöyle anlatır: iki işaretçi tutmuş, biri liste üzerinde ikişer ikişer, diğeri birer birer ilerliyor; hızlı olan sona vardığında yavaş olan ortadaki elemanı gösteriyor. Öğrenci bu tekniği daha önce bağlı listede ikili arama örneğinde gördüğünü söyler. Hoca sorunun bir ikili arama sorusu olmadığını, yalnızca ortadaki elemanı bulmayı ölçtüğünü belirtir ve çözümün doğru olduğunu söyler.

### 2.1 Düz çözüm

Hoca önce çoğu kişinin aklına ilk gelecek çözümü anlatır. Liste `NULL` görülene kadar bir kez gezilir ve eleman sayısı bulunur; örneğin 16 eleman olduğu öğrenilir. Sonra `head`'den yeniden başlanıp 8. elemana kadar `next` ile ilerlenir. Böylece liste bir buçuk kez gezilmiş olur. Bu çözüm de doğrudur ama sorunun ölçmek istediği şey değildir.

### 2.2 Beklenen çözüm: iki işaretçi

Sorunun asıl ölçme noktası, "bir işaretçi daha tutsam" fikridir. Bir işaretçi her adımda iki düğüm, diğeri bir düğüm ilerler. Hızlı işaretçi `NULL`'a ulaştığında yavaş işaretçi ortada kalır. Liste yalnızca bir kez gezilir ve fazladan yalnızca bir işaretçi, yani $O(1)$ ek bellek kullanılır.

> **Hocanın vurgusu:** Bu aslında çok basit bir soru. Hemen "start, read n" diye körlemesine algoritma çizmeye başlamak yerine iki üç dakika durup "bunu nasıl daha iyi yaparım" diye düşünmek gerekir. Algoritmada bu fikir görülürse puan alınır.

## 3. Bir Sayının Kaç Aralıkta Yer Aldığını Logaritmik Zamanda Bulma

Sınavdaki 35 puanlık algoritma sorusu şudur: $n$ tane tam sayı aralığı (interval) veriliyor. Verilen bir sayının kaç aralıkta geçtiği, en kötü durumda logaritmik mertebede bir karmaşıklıkla bulunmalıdır. Soruda sağ ve sol uç değeri aynı olan bir aralık tanımı olmadığı ve sorgu değerinin bir aralığın başına ya da sonuna eşit olmadığı belirtilmiştir; hoca bunun ağaçta arama ve sayma sırasında "eşittir mi, büyüktür mü" karmaşası yaşanmasın diye konduğunu söyler.

<!-- BELİRSİZ: Soru metni ekranda gösterildi ama o ana ait kare yok; metin altyazıdan kurulmuştur. Hoca soruda bir yeri yanlış yazdığını ve oranın "üç olacak" olduğunu söylüyor; hangi yer olduğu anlaşılmıyor. -->

### 3.1 Öğrenci çözümleri üzerine tartışma

Öğrenciler yığın (stack), dizi ve aralık ağacı (interval tree) gibi çözümlerden söz eder. Hoca yığının bir push/pop yapısı olduğunu, bu soru için doğal bir seçim olmadığını belirtir. Bir öğrenci iki boyutlu bir dizi kurup aralıkların başını ve sonunu tuttuğunu, ikili arama ile sonuca ulaştığını anlatır; ancak verileri kullanıcıdan sıralı alındığını varsaymıştır.

**Soru:** Veriler sıralı girilirse dizide ikili arama yapılabilir; sıralı gelmezse sıralama algoritması devreye girer, bu doğru mu?

**Cevap:** Girdinin sıralı gelmesi gerekmez; örneklerde kolaylık olsun diye sıralı verilmiştir. Sıralama yapılırsa $O(n \log n)$ gelir. Hocanın beklediği, ağaç kullanımıdır.

### 3.2 Neden ağaç?

"Logaritmik" anahtar kelimedir. En kötü durumda $\log n$ mertebesinde işlem istenmesi, yüksekliği $\log n$'i geçmeyen bir veri yapısına, yani bir ağaç ya da heap'e işaret eder. Heap ise yalnızca en büyük (ya da en küçük) elemanın kökte olmasını, ebeveynin çocuklardan büyük (ya da küçük) olmasını garanti eder; bir değerden küçük kaç eleman olduğunu saymak için uygun değildir. Bu yüzden ikili arama ağacı kullanılır.

### 3.3 Çözüm fikri

Hilenin yattığı yer, her aralığın bir başlangıcı ve bir bitişi olmasıdır. Başlangıçlar bir ağaçta, bitişler ayrı bir ağaçta tutulur. Verilen $x$ için:

- Başlangıç ağacında $x$'ten küçük kaç değer olduğu sayılır. Bunlar $x$'i içerebilecek aralıklardır.
- Bitiş ağacında $x$'ten küçük kaç değer olduğu sayılır. Bunlar $x$ gelmeden bitmiş, $x$'i içeremeyecek aralıklardır.
- İkisinin farkı, $x$'in yer aldığı aralık sayısıdır.

$$\text{sonuç}(x) = |\{\,i : s_i < x\,\}| - |\{\,i : e_i < x\,\}|$$

Hoca, ağaçta verilen değerden küçük düğüm sayısını bulan basit bir sayaç fonksiyonu yazılabileceğini söyler.

> **Ek bilgi (derste anlatılmadı):** Fark formülünün doğruluğu şuradan gelir: bitişi $x$'ten küçük olan her aralığın başlangıcı da $x$'ten küçüktür. Bu yüzden ikinci küme birinci kümenin içindedir ve fark, başlangıcı $x$'ten küçük ama bitişi $x$'ten büyük olan, yani $x$'i içeren aralıkların sayısıdır.

### 3.4 Örnek: ağaçların kurulması (ekrandan, 00:40:00)

Whiteboard'a yazılan aralıklar:

| Aralık | Başlangıç | Bitiş |
|---|---|---|
| 2-11 | 2 | 11 |
| 4-5 | 4 | 5 |
| 7-13 | 7 | 13 |
| 8-20 | 8 | 20 |
| 25-30 | 25 | 30 |

Başlangıç ağacına sırasıyla 2, 4, 7, 8, 25 eklenir. Değerler sıralı geldiği için her yeni düğüm bir öncekinin sağ çocuğu olur ve ağaç bağlı listeye benzer bir zincir hâline gelir:

```text
Başlangıç ağacı:      Bitiş ağacı:
2                         11
 \                       /  \
  4                     5    13
   \                           \
    7                           20
     \                            \
      8                            30
       \
        25
```

Bitiş ağacına sırasıyla 11, 5, 13, 20, 30 eklenir: 11 kök olur, 5 solda, 13 sağda, 20 ve 30 yine sağa doğru zincirlenir.

Hoca, veriler sıralı geldiği için bunun en kötü durum olduğunu, rastgele sırada gelselerdi ağacın daha dengeli olacağını belirtir. AVL ağacı gibi dengeleme yöntemleri anlatılmış olsaydı bunun da çözüleceğini, ama bu derste o kadar derine girmeye gerek olmadığını söyler.

### 3.5 Örnek sorgular (ekrandan, 00:40:00)

**Sorgu $x = 9$:**

- Başlangıç ağacında 9'dan küçük değerler: 2, 4, 7, 8. Sayı: 4.
- Bitiş ağacında 9'dan küçük değerler: yalnızca 5 (11 büyüktür). Sayı: 1.
- Sonuç: $4 - 1 = 3$. 9 sayısı 2-11, 7-13 ve 8-20 aralıklarında yer alır.

**Sorgu $x = 22$:**

- Başlangıç ağacında 22'den küçük değerler: 2, 4, 7, 8 (25 büyüktür). Sayı: 4.
- Bitiş ağacında 22'den küçük değerler: 11, 5, 13, 20. Sayı: 4.
- Sonuç: $4 - 4 = 0$. 22 hiçbir aralıkta değildir.

Hoca, sorgu sırasında ağaçta yalnızca $\log n$'e kadar inildiğini söyler.

### 3.6 İç içe aralıklar

Bir öğrenci, bir aralığın başka bir aralığı tamamen içerdiği durumda yöntemin çalışıp çalışmadığını sorar. Hoca önce 2-4, 3-5, 10-11, 11-12 örneğini yazar; ama 11 iki aralığın ucunda ortak olduğu için son aralığı 12-13 yapar. Öğrencinin asıl kastettiği iç içe durumu denemek için ikinci aralık 1-7 yapılır; 2-4 aralığı 1-7'nin içindedir. Aralıklar: 2-4, 1-7, 10-11, 12-13. Başlangıç ağacına 2, 1, 10, 12; bitiş ağacına 4, 7, 11, 13 konur.

**Sorgu $x = 9$:** 9'dan küçük başlangıç 2 tane (1, 2), 9'dan küçük bitiş 2 tane (4, 7). $2 - 2 = 0$. 9 hiçbir aralıkta değildir; sonuç doğrudur.

**Sorgu $x = 3$:** 3'ten küçük başlangıç 2 tane (1, 2), 3'ten küçük bitiş yoktur. $2 - 0 = 2$. 3 sayısı 2-4 ve 1-7 aralıklarındadır; sonuç doğrudur.

Böylece yöntemin iç içe aralıklarda da çalıştığı görülür. Hoca, soruda yalnızca uç değerlerin birbirine eşit olmaması şartı konduğunu hatırlatır.

> **Ders sonrası not:** Ağaçta "$x$'ten küçük kaç düğüm var" sorusu, düğümleri tek tek gezerek sayılırsa $O(n)$ sürebilir; ayrıca derste kurulan sıralı girdili ağaçların yüksekliği $n$'dir. Sorgunun en kötü durumda gerçekten $O(\log n)$ olması için ağacın dengeli olması ve her düğümde alt ağaç boyutunun tutulması gerekir. Başlangıç ve bitişleri iki sıralı dizide tutup ikili aramayla saymak da $O(n \log n)$ ön hazırlıktan sonra sorgu başına $O(\log n)$ verir; ağaç kurmak da en iyi durumda $O(n \log n)$ sürdüğü için ön hazırlık maliyeti büyük olasılıkla iki yaklaşımda aynıdır.

## 4. Max-Heap'te extract_max Sonrası Bilinmeyen Eleman

Bir öğrencinin sorusu üzerine sınavdaki heap sorusuna geçilir (ekrandan, 00:50:00). İngiliz alfabesindeki harfleri değer olarak tutan bir binary max-heap verilmiştir. Harflerin alfabe sırası değer sırasıdır.

`extract_max` öncesi heap:

```text
                Z
          /           \
        Y               R
      /   \           /   \
     L     U         N     K
    / \   / \       /
   A   K H   G     ?
```

`extract_max` sonrası heap:

```text
                Y
          /           \
        U               R
      /   \           /   \
     L     ?         N     K
    / \   / \
   A   K H   G
```

Soru: işaretli düğüm hangi değerlerden olabilir? (Heap'te aynı değerler tekrar etmemektedir.)

### 4.1 Hocanın çözümü

`extract_max` işleminde kök (Z) çıkarılır, son yapraktaki eleman (?) köke taşınır ve her adımda büyük çocukla yer değiştirerek aşağı iner. Y yukarı çıkar, sonra U yukarı çıkar; bilinmeyen eleman U'nun eski yerinde, H ve G'nin ebeveyni olarak durur.

- İlk heap'te bilinmeyen eleman N'nin çocuğudur. Bir çocuk ebeveyninden küçük olmak zorunda olduğu için N'den küçüktür; teoride A'dan M'ye kadar olabilir.
- İkinci heap'te H ve G onun çocuklarıdır. Ebeveyn çocuklarından büyük olmak zorunda olduğu için H'den ve G'den büyüktür.
- İki koşul birlikte: H ile N arasında, yani I, J, K, L, M.

Öğrenciler sorudaki K değerine takılmıştır. Hoca "tekrar etmemektedir" ifadesiyle bilinmeyen elemanın N'ye, H'ye ya da G'ye eşit olmamasını kastettiğini söyler. Heap'te K ve L de bulunduğu için tekrar şartı katı uygulanırsa I, J, M kalır. Hoca K ile L'nin gözünden kaçtığını belirtir ve iki cevabı da (I J K L M ya da I J M) kabul eder.

> **Hocanın vurgusu:** Sorunun mantığı tam olarak heap özelliğidir: ebeveyn alttakilerden büyük olacak, bir çocuk mutlaka ebeveyninden küçük olacak.

<!-- BELİRSİZ: Hoca tekrar şartı kaldırılsaydı cevabın ne olacağını da söylüyor ama altyazıda harf listesi bozuk ("g,h,u,j,k,l,m ... u,j,k,l,m,n"); bu kısım nota alınmadı. -->

Cevap python ile kontrol edildi: `extract_max` simülasyonunda verilen ikinci heap'i üreten değerler, eşitlik de serbest bırakılırsa H'den N'ye kadardır; değerler birbirinden farklı olmak zorundaysa I, J, K, L, M; heap'teki mevcut harfler de dışlanırsa I, J, M.

## 5. Veri Yapılarını Kendiniz Kodlayın

Hoca derste anlatılan yapıları kendi kodunuzla gerçekleştirmenizi önerir. İkili arama ağacı ödevde kullanılmıştı; heap için en azından max-heap ve min-heap oluşturma, en büyük elemanı çıkarma, yeni eleman ekleme ve heap sort fonksiyonları yazılmalıdır. Slaytlarda bu işlemler parça parça, bazen sözde kodla ama çoğunlukla C koduyla verilmiştir. Hazır bir kütüphane hâlinde saklanan fonksiyonlar, ileride heap gibi bir yapıya ihtiyaç duyulan bir ödevde sıfırdan yazma zahmetini ortadan kaldırır.

## Örnek Sorular

**Soru 1** (ekrandan, 00:15:00): Verilen C kodunun (en kötü durumda) çalışma zamanı karmaşıklığını Büyük-O notasyonunda ifade ediniz.

```c
void fonksiyon(int n) {
 int i,j,k,m;

 for(i=0; i < n; i++){
   for(j=0; j < n; j++){
     for(k=0; k < n; k++){
       for(int m=0; m < n; m++){
         printf("ayy ay\n");
       }
     }
   }
 }
}
```

> **Çözüm (derste verilmedi):** Dört döngü iç içedir ve her biri birbirinden bağımsız olarak $n$ kez döner. `printf` toplam $n \cdot n \cdot n \cdot n = n^4$ kez çalışır. Cevap: $O(n^4)$.

**Soru 2** (derste sözlü, 00:27:40): Bir bağlı listenin ortadaki elemanını bulan algoritmayı yazınız.

> **Çözüm (derste verildi):** İki işaretçi kullanılır; biri ikişer, diğeri birer düğüm ilerler. Hızlı işaretçi listenin sonuna ulaştığında yavaş işaretçi ortadaki elemanı gösterir. Tek gezinti, $O(1)$ ek bellek (bkz. Bölüm 2).

**Soru 3** (derste sözlü, 00:31:52): $n$ tane tam sayı aralığı veriliyor. Verilen bir sayının kaç aralıkta geçtiğini en kötü durumda logaritmik mertebede bulunuz. Örnek aralıklar (ekrandan, 00:40:00): 2-11, 4-5, 7-13, 8-20, 25-30; sorgular 9 ve 22.

<!-- BELİRSİZ: Soru metninin tamamı ekranda gösterildi ama o ana ait kare yok. -->

> **Çözüm (derste verildi):** Başlangıçlar ve bitişler iki ayrı ağaçta tutulur; sonuç, $x$'ten küçük başlangıç sayısı eksi $x$'ten küçük bitiş sayısıdır. Sorgu 9: $4 - 1 = 3$. Sorgu 22: $4 - 4 = 0$ (bkz. Bölüm 3).

**Soru 4** (ekrandan, 00:50:00): Harf değerli bir binary max-heap'te `extract_max` işlemi yapılıyor (iki heap Bölüm 4'te). Soru işaretli düğüm hangi değerlerden olabilir? (Heap'te aynı değerler tekrar etmemektedir.)

> **Çözüm (derste verildi):** Bilinmeyen eleman ilk heap'te N'nin çocuğu olduğu için N'den küçük, ikinci heap'te H ve G'nin ebeveyni olduğu için H'den büyüktür: I J K L M. Heap'te bulunan K ve L dışlanırsa I J M. Hoca iki cevabı da kabul eder.

## Dersin Toparlaması

Bu uygulama saatinde vize sınavının algoritma soruları üzerinden üç temel fikir pekiştirildi. Bağlı listede iki işaretçi (hızlı ve yavaş) tekniği, birden çok gezinti gerektiren işleri tek gezintiye indirir. Logaritmik süre istenen sorgu problemlerinde ağaç tabanlı bir yapı düşünülmeli; bir sayının kaç aralıkta yer aldığı, başlangıçlar ve bitişler için ayrı tutulan iki ağaçta yapılan iki sayımın farkıyla bulunur. Heap sorularında ise her şey heap özelliğinden çıkar: bir düğüm ebeveyninden küçük, çocuklarından büyüktür; bilinmeyen bir düğümün olası değerleri bu iki sınırdan bulunur.

Sonraki teorik derste dizgi (string) arama, özellikle alt dizgi (substring) arama konusuna geçilecektir. Önce kaba kuvvet (brute force) yöntemi, ardından daha basit olan Horspool ve onun üzerine kurulan Boyer-Moore algoritmaları, aralarındaki farklarla birlikte incelenecek; konu Rabin-Karp algoritmasıyla bitirilecektir. Knuth-Morris-Pratt algoritması bu derste anlatılmayacaktır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
