# Ders 24 Genişletilmiş Notu: Linkli Listeler: Dizi ile Bağlantılı Liste, Ekleme ve Sıralı Yazdırma

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Normal dizilerin bellekteki yerleşimi
- 2. Ardışık dizinin sorunları
- 3. Linkli liste fikri: veri dizisi ve adres dizisi
- 4. Araya eleman ekleme
- 5. Avantajlar ve dezavantajlar
- 6. Linkli listeyi sıralı yazdırma
- 7. Adres dizisini program içinde kurma
- 8. Kod üzerinden ekleme ve silme
- 9. Erişimi hızlandırma fikirleri
- Örnek Sorular
- Dersin Toparlaması

## 1. Normal dizilerin bellekteki yerleşimi

Ders, Zoom üzerinden beyaz tahta (el yazısı çizimler) kullanılarak işlenir; son bölümde Notepad++ içinde bir C dosyası gösterilir. Konu, şimdiye kadar görülen dizilerden bellekteki yerleşimi farklı olan yeni bir yapıdır: linkli liste. Ona geçmeden önce normal bir dizinin bellekte nasıl durduğu hatırlatılır.

### 1.1 Ardışık blok

Örnek tanım tahtada şöyledir (ekrandan, 00:20:00):

```c
int a[5] = {0, 1, 78, 9, 69};
```

Bellek (RAM), her birinin bir adresi olan küçük birimlere bölünmüş uzun bir şerit gibi düşünülebilir: 99, 100, 101, 102, ... Birimlerin büyüklüğü mimariye göre değişebilir; örnekte her birim 1 bayttır. Dizinin her elemanı `int` tipinde ve `int` 4 bayt kabul edilirse, 5 elemanlı dizi için $5 \times 4 = 20$ baytlık bir alan ayrılır. İlk dört baytlık blok `a[0]`'ı, sonraki `a[1]`'i tutar ve bu böyle `a[4]`'e kadar sürer. Bloklar ardışıktır: `a[0]`'ın bittiği yerde `a[1]` başlar.

Tip boyutları dilin kendisine değil derleyiciye bağlıdır; aynı dilin farklı derleyicilerinde boyutlar farklı olabilir.

> **Ders sonrası not:** Hoca, tip `int` yerine `float` olsaydı blokların 8 bayt olabileceğini söyledi. Yaygın derleyicilerde `float` 4 bayt, `double` 8 bayttır; büyük olasılıkla `double` kastedildi.

### 1.2 Dizi adı bir adrestir ve rastgele erişim

C'de dizinin adı, ilk elemanının (`a[0]`) başladığı adresi tutar. Kodda `a[2] = 5` yazıldığında program `a[2]`'nin adresini bulup oraya 5 yazmalıdır. Bunu şöyle yapar: başlangıç adresi bilinir, indis 2'dir, her adımın büyüklüğü elemanın tipiyle (`int`, 4 bayt) belirlenir. Başlangıç adresi 16 ise $16 + 2 \times 4 = 24$ adresine gidilir ve `a[2]` oradadır.

RAM'in açılımı Random Access Memory'dir. "Rastgele erişim", istenen herhangi bir adrese (örneğin "29. adresi oku") doğrudan, tek adımda gidebilmek demektir. Dizide `a[3]`'e ulaşmak için üç kez ilerlemek gerekmez: başlangıç, indis ve eleman boyu bilindiği için çarpıp ekleyerek tek işlemle oraya varılır.

## 2. Ardışık dizinin sorunları

### 2.1 Sıralı diziye ekleme ve silme

Elemanları sıralı olan `3, 6, 9, 12, 75` dizisine sıralılığı bozmadan 8 eklemek istensin. Dizi `3, 6, 8, 9, 12, 75` haline gelmelidir: 3 ve 6 yerinde kalır, 8 yeni gelir, 9, 12 ve 75'in her biri bir sağa kaydırılmalıdır (ekrandan, 00:25:00). Silmede de aynı durum vardır: bu diziden 6 silinirse 8, 9, 12, 75 birer sola kaydırılır. Sona ekleme dışında, ekleme ve silme çok sayıda işlem gerektirir.

### 2.2 Ayrılan alanın dışına taşmak

Dizi tanımlanırken büyüklüğü söylenir ve bellekte o kadar yer ayrılır. Ancak bellek yalnızca bizim programımız için değildir; bütün programlar RAM'de çalışır ve dizinin hemen arkasında başka bir programın verisi olabilir. Kaydırma sırasında 75'i dizinin dışına yazmak, o veriyi ezer ve diğer programı bozar. Bu yüzden eleman eklemeden önce dizinin büyütülmesi gerekir. Arkadaki alan doluysa yapılabilecek tek şey başka bir boş alan bulup diziyi orada yeniden oluşturmak ve içeriği oraya kopyalamaktır; her ekleme ve çıkarmada bunu yapmak çok uzun sürer.

### 2.3 Ardışık boş yer bulunamaması

Bellekte bazı bölgeler dolu, bazıları boş olabilir. Çok büyük (örneğin bir milyon elemanlı) bir dizi istendiğinde, toplam boş alan yeterli olsa bile boş parçaların hiçbirine sığmayabilir. Diğer verileri taşımak ise daha da zor bir sorundur. Bu iki sorun (ekleme/çıkarmanın pahalı olması ve ardışık yer bulunamaması) yeni bir yapıyı gerektirir: linkli liste (linked list), yani bağlantılı liste.

## 3. Linkli liste fikri: veri dizisi ve adres dizisi

### 3.1 Tanım

Linkli listenin özelliği, her elemanın kendisinden sonra gelen elemanın adresini de tutmasıdır. Derste bu fikir iki diziyle gösterilir: verileri tutan A dizisi (indisleri 1'den başlar) ve "adresler" dizisi B (indisleri 0'dan başlar). Amaç, A karışık sırada dursa bile elemanlarına küçükten büyüğe sırayla erişebilmektir.

- `B[0]`: başlangıç, yani en küçük elemanın adresi.
- `B[i]`: `A[i]`'den sonra gelecek elemanın adresi.
- Sonraki eleman yoksa (liste bittiyse) `-1` yazılır.

### 3.2 İlk örnek

Tahtadaki örnek (ekrandan, 00:30:00):

| İndis | 0 | 1 | 2 | 3 | 4 | 5 |
|---|---|---|---|---|---|---|
| A (veri) | | 3 | 7 | 8 | 4 | 2 |
| B (adres) | 5 | 4 | 3 | -1 | 2 | 1 |

Adım adım kurulum:

- En küçük eleman 2'dir, 5. adreste durur: `B[0] = 5`.
- 2'den sonra 3 gelir, adresi 1: 2'nin bulunduğu yere (`B[5]`) 1 yazılır.
- 3'ten sonra 4 gelir, adresi 4: `B[1] = 4`.
- 4'ten sonra 7 gelir, adresi 2: `B[4] = 2`.
- 7'den sonra 8 gelir, adresi 3: `B[2] = 3`.
- 8'den sonra eleman yoktur: `B[3] = -1`.

Böylece bir diziyi sıralı tutmak için başka bir dizi, yani bir adres dizisi kullanılmış olur; bu dizinin her gözü, o elemandan sonraki elemanın nerede olduğunu gösterir.

### 3.3 Alıştırmalar

Hoca iki alıştırma verir ve cevapları sohbet penceresinden ister (ekrandan, 00:40:00). Çözümleri aşağıdadır; ayrıntılı adımlar Örnek Sorular bölümündedir.

- `A = 8 2 6 5 3` için `B = 2 -1 5 1 3 4`.
- `A = 3 8 6 2 1` için `B = 5 3 -1 2 1 4`.

### 3.4 Elemanlar dağınık adreslerde

Hoca linkli listenin ardışık yer sorununu çözüp çözmediğini sorar. Bir öğrenci "hayır, daha fazla yer kaplıyor" der; hoca daha fazla yer kaplandığını doğrular ama asıl sorunun A'nın ardışık durması gerekliliği olduğunu hatırlatır. Burada A'nın bellekte ardışık durmasına gerek yoktur.

Bunu göstermek için son alıştırmadaki elemanlar bellekte dağınık adreslere konur: 3 → 19, 8 → 12, 6 → 15, 2 → 40, 1 → 59 (hoca önce 6 için 103 dedi, sonra 15 olarak değiştirdi). Yeni adres dizisine C denir (ekrandan, 00:50:00):

| C indisi | 0 | 1 | 2 | 3 | 4 | 5 |
|---|---|---|---|---|---|---|
| Elemanın değeri (A'daki sıra) | | 3 | 8 | 6 | 2 | 1 |
| Elemanın adresi | | 19 | 12 | 15 | 40 | 59 |
| C (sonrakinin adresi) | 59 | 15 | -1 | 12 | 19 | 40 |

- En küçük eleman 1, adresi 59: `C[0] = 59`.
- 1'den sonra 2 (adres 40), 2'den sonra 3 (adres 19), 3'ten sonra 6 (adres 15), 6'dan sonra 8 (adres 12), 8 son eleman (`-1`).

Artık A'nın bellekte tek blok halinde durmasına gerek yoktur; aralarında boşluklar olabilir.

### 3.5 Ekstra bellek gerçekte ne kadar?

Bu örnekte bellek iki katına çıkmış gibi görünür, ama pratikte durum farklıdır. Gerçek bir veri tabanında ya da dosya sisteminde A'nın her elemanı tek bir sayı değil, büyük bir yapıdır (structure): müşteri, vatandaş, satış ya da ürün kayıtları gibi, belki her biri bir kilobayt ya da daha fazla. Adres dizisi ise yalnızca adres tutar; donanım ve işletim sistemi 32 bitlik adres kullanıyorsa her gözde 32 bitlik bir değer saklanır. Bu yüzden adres dizisinin kapladığı alan A'ya göre küçüktür. Bu küçük ek bellekle, A'nın bellekte tek blok halinde saklanma zorunluluğu kalkmış olur.

## 4. Araya eleman ekleme

Aradan sonra hoca linkli listenin ikinci güzelliğini sorar: araya eleman ekleme. Bir öğrencinin "sonraki elemanın kaybolmasını mı önler?" önerisine hoca "tam o değil" der ve örnek üzerinde gösterir.

İlk örnekteki `A = 3 7 8 4 2` listesine 5 eklenecektir. 5 bellekte 19. adreste bulunan boş bir yere yazılır; adresin 6 olması gerekmez, ardışık olmak zorunda olmadığını göstermek için 19 seçilmiştir. A'da hiçbir değişiklik yapılmaz. Sıralı erişimde şu anda 4'ten sonra 2. adrese (7'ye) gidiliyor; istenen ise 4 → 5 → 7'dir. Yeni adres dizisi B' (ekrandan, 01:15:00):

| İndis | 0 | 1 | 2 | 3 | 4 | 5 | 19 |
|---|---|---|---|---|---|---|---|
| A | | 3 | 7 | 8 | 4 | 2 | 5 |
| B' | 5 | 4 | 3 | -1 | 19 | 1 | 2 |

- 4'ten sonraki eleman artık 2. adresteki değil, 19. adresteki elemandır: `B'[4] = 19`.
- 5'ten sonra 7'ye gidilmelidir, 7'nin adresi 2: `B'[19] = 2`.

Kontrol: `B'[0] = 5` → 2; sonra 1. adres → 3; sonra 4. adres → 4; sonra 19. adres → 5; sonra 2. adres → 7; sonra 3. adres → 8; sonra `-1`. Liste hâlâ sıralı gezilebilir ve yalnızca iki adres değişmiştir.

Ardışık dizide (`2 3 4 7 8`) aynı işlem için 7 ve 8 kaydırılmalıydı; en başa (1) eklenseydi hepsi kaydırılacaktı. Ortalamada $n/2$ eleman taşınır ve elemanlar büyük bloklar olduğundan bu zaman alıcıdır. Linkli listede ise sabit sayıda (burada iki) işlem yeter.

Hoca $O(1)$ gösterimini açıklar: "sabit" demektir, $n$'den bağımsızdır; işlem sayısı 3, 333 ya da 45 olabilir, önemli olan $n$ ile büyümemesidir (ekrandan, 01:15:00). Eleman ekleme/çıkarmada linkli liste $O(n)$'i $O(1)$'e indirir.

> **Ders sonrası not:** Sıralı bir listede eklenecek yeri bulmak için yapılan arama, büyük olasılıkla yine $n$ ile orantılı adım sürer (bölüm 8'deki kodda bu arama `while` döngüsüdür). $O(1)$ olan, yer bulunduktan sonra yapılan bağlantı değişikliğidir; kaydırma maliyeti tamamen ortadan kalkar.

## 5. Avantajlar ve dezavantajlar

Tahtadaki liste (ekrandan, 01:20:00):

- 1. Ardışık yere ihtiyaç yok.
- 2. Eleman ekleme/çıkarma karmaşıklığı düşer: $O(n)$ (ortalama $n/2$) → $O(1)$ (sabit, $n$'den bağımsız).
- 3. Ekstra bellek gerekir (çok fazla değil): adres dizisi yalnızca adres tuttuğu için küçüktür.
- 4. `A[i]`'ye erişim $O(1)$'den $O(n)$'e çıkar.

Dördüncü madde için hoca şunu sorar: sıralı haldeki 19. elemana nasıl erişilir? Baştan başlanır, adres dizisi kullanılarak birinci, ikinci, üçüncü... eleman adım adım bulunur; i. elemana ulaşmak $i$ adım, yani $O(n)$ sürer. Normal dizide ise 19 ile eleman boyu çarpılıp başlangıca eklenerek tek adımda erişilir. Yani linkli liste iki şeyi iyileştirir, iki şeyi kötüleştirir.

**Soru:** Linkli liste oluştururken bütün elemanların adreslerini önce öğrenip B'ye ben mi yazacağım, yoksa dizi bunu kendisi mi yapıyor?
**Cevap:** C bunu kendisi yapmaz; "bu elemanları linkli listeye çevir" diye yerleşik (built-in) bir fonksiyon yoktur, kodunu programcı yazar. `int a[5]` normal dizi demektir; "link int a[5]" gibi bir şey yazıp linkli liste elde edilemez.

Hoca bunu dillerin seviyesiyle açıklar. C orta seviye bir dildir. Dilin seviyesi düştükçe makine koduna yaklaşır, esneklik ve yapılabilecek şeylerin çeşitliliği artar, ama hazır fonksiyonlar azalır. İşletim sistemi gibi yazılımlar C gibi dillerle yazılır. Yüksek seviye diller daha çok uygulamaya yöneliktir, çok sayıda yerleşik fonksiyon içerir ve birçoğunda linkli liste kütüphanesi vardır. Ancak bir kütüphanenin yaptığı işi daha hızlı yapmak gerekiyorsa, kodu kendiniz yazmanız gerekir.

## 6. Linkli listeyi sıralı yazdırma

### 6.1 Problem ve örnek veri

A ve B dizileri verildiğinde A'yı sıralı biçimde ekrana yazdıran algoritma istenir. Akışın başı: START, N okunur, `i = 1..N` için `A[i]` okunur, `i = 0..N` için `B[i]` okunur (ekrandan, 01:30:00). Örnek veri:

| İndis | 0 | 1 | 2 | 3 | 4 | 5 |
|---|---|---|---|---|---|---|
| A | | 2 | 9 | 1 | 5 | 6 |
| B | 3 | 4 | -1 | 1 | 5 | 2 |

Hoca B'yi kurarken önce 2'nin sonrası için 5 yazar, sonra hatasını fark eder: 2'den sonra 6 değil 5 gelir, dolayısıyla `B[1] = 4` olmalıdır. Doğru dizi tablodaki gibidir. Beklenen çıktı `1 2 5 6 9`'dur. Öğrencilere çözüm için beş dakika verilir.

### 6.2 Algoritmanın kurulması

İlk yazdırılacak eleman en küçük elemandır ve onun adresi her zaman `B[0]`'dadır; bu, problemin verisinden bağımsız, liste kurma kuralından gelen bir özelliktir. Yani ilk yazılacak `A[B[0]]`'dır. Genel olarak bir `J` indisi tutulur ve her adımda `A[J]` yazılır. Kaç kez dönüleceği baştan bilinmeyebilir; `J` `-1` olana kadar dönülür, bu yüzden `while` döngüsü uygundur. Sonraki elemana geçmek için yeni `J` bulunmalıdır: `A[J]`'den sonra gelecek elemanın adresi `B[J]`'de olduğundan `J = B[J]` yazılır.

**Soru:** Bu yalnızca B'nin 0. elemanı için mi geçerli? İleride `-1` gelince ne olacak?
**Cevap:** Önce yalnızca ilk yazılacak eleman soruluyordu; o `B[0]`'dır. `-1` gelince döngü biter.

Akış (ekrandan, 01:45:00):

```text
START
oku N
i = 1..N : oku A[i]
i = 0..N : oku B[i]
J = B[0]
J != -1 olduğu sürece:
    yaz A[J]
    J = B[J]
STOP
```

### 6.3 Elle izleme

- `J = B[0] = 3`: `A[3] = 1` yazılır; `J = B[3] = 1`.
- `J = 1`: `A[1] = 2` yazılır; `J = B[1] = 4`.
- `J = 4`: `A[4] = 5` yazılır; `J = B[4] = 5`.
- `J = 5`: `A[5] = 6` yazılır; `J = B[5] = 2`.
- `J = 2`: `A[2] = 9` yazılır; `J = B[2] = -1`.
- `J = -1`: döngü biter. Çıktı: `1 2 5 6 9`.

Bir öğrenci `J = 5` iken `B[5]`'i yanlış okuduğunu fark edip sorusunu geri alır.

## 7. Adres dizisini program içinde kurma

### 7.1 Neden kullanıcıdan alınmaz?

Gerçek bir uygulamada A kullanıcıdan alınabilir, ama adres dizisini kullanıcının hazırlamasını beklemek makul değildir; "yüz eleman için şu adres dizisini bir zahmet oluşturuver" demek anlamsızdır. Bu dizi program tarafından kurulmalıdır.

### 7.2 Tek elemanlı listeden başlamak

Elemanlar kullanıcının verdiği sırada (`2, 6, 1, 9, 5`) gelir. Liste tek seferde kurulmaz; önce yalnızca ilk elemandan oluşan bir liste kurulur, sonra elemanlar birer birer eklenir (ekrandan, 01:55:00).

- Yalnızca 2 varken: en küçük eleman kendisidir, adresi 1'dir: `B[0] = 1`; 2'den sonra eleman yoktur: `B[1] = -1`. Liste: `1 -1`.
- 6 eklenince: 2'den sonra artık `-1` değil 6 gelmeli. 6'nın adresi 2: `B[1] = 2`, `B[2] = -1`. Liste: `1 2 -1`; yazdırılırsa `2 6`.
- 1 eklenince: artık başlangıç 1'dir, adresi 3: `B[0] = 3`; 1'den sonra 2 gelir (adres 1): `B[3] = 1`; 2'den sonra yine 6, 6'dan sonra `-1`. Liste: `3 2 -1 1`; yazdırılırsa `1 2 6`.

**Soru:** A'nın üstüne yazılan 1, 2, 3, 4, 5 adres değil, değil mi?
**Cevap:** Bunlar kullanıcıdan alınan A dizisinin birinci, ikinci, ... elemanlarının indisleridir; önceki örneklerden farkı yoktur. A'nın indisi 1'den, adres dizisinin indisi 0'dan başlatılmıştır.

**Soru:** O zaman `B[0]`'a neden 1 yazıldı, 2'nin adresi bulunup yazılmalı değil miydi?
**Cevap:** 2'nin adresi 1'dir; ilk alınan eleman A'nın 1. gözüne yazılır.

Hoca burada A'nın bellekte ardışık durduğunu, örneklerde "adres" olarak indislerin kullanıldığını belirtir. A'nın gerçekten dağınık durduğu durumu C'de uygulamak için işaretçiler (pointer) ve dinamik bellek ayırma (memory allocation) öğrenilmelidir.

## 8. Kod üzerinden ekleme ve silme

### 8.1 Ana program

Hoca algoritmayı çizmek yerine `linkedListv3.c` dosyasını gösterir. Adres dizisinin adı burada `PO`'dur (pointer kelimesinden). Kullanıcının girdiği dizi `B`'dir; elemanları teker teker alınıp `A`'ya yazılır ve aynı anda `PO` güncellenir. Hoca `B`'nin ayrıca tutulmasının şart olmadığını, işin adım adım yapıldığını göstermek için böyle yazıldığını söyler. Ekrandaki `main` gövdesinin görünen kısmı (ekrandan, 02:10:00):

```c
        scanf("%d",&B[i]);
    PO[0]=1;
    A[1]=B[1];
    PO[1]=-1;
    for (i=2;i<=N;i++)
    {
        ek=B[i];
        elemanEkle (A,i,ek,PO);
        listeleriYazdir(A,PO,i);
    }

    listeleriYazdir(A,PO,N);

    printf("eklenecek eleman?\n");
    scanf("%d",&ek);
    elemanEkle (A,i,ek,PO);
    N=N+1;
    listeleriYazdir(A,PO,N);
    siraliYazdir(A,PO);
    printf("silineceklenecek eleman?\n");
    scanf("%d",&sil);
    elemanSil (A,sil,PO);
    listeleriYazdir(A,PO,N);
    siraliYazdir(A,PO);
    return 0;
```

`PO[0]=1; A[1]=B[1]; PO[1]=-1;` satırları tek elemanlı listeyi kurar; döngü `i = 2`'den başlayarak kalan her elemanı ekler. Döngü içindeki `listeleriYazdir(A,PO,i)` çağrısını hoca derste ekler ve sınırın ne olması gerektiğini sorar.

**Soru:** Her eklemeden sonra listeleri yazdırırken sınır ne olmalı, N yazılırsa ne olur?
**Cevap:** O anda yalnız ilk i eleman eklenmiştir; i'ye kadar yazdırmak yeterlidir. Böylece her eklemeden sonra A ve PO'nun hali görülebilir.

### 8.2 `elemanEkle` fonksiyonu

Ekrandaki kod (ekrandan, 02:00:00; yorum satırının sonu ekranın dışında kalıyor):

```c
void elemanEkle (int A[],int i,int ek,int PO[])
{
    int k=0,j;
    A[i]=ek;
    j=PO[0];
    while ((j!=-1) && (A[j]<ek)) // ek den büyük dizi ...
    {
        k=j;
        j=PO[j];
    }
    // k ek den öncekinin indisi
    // j ek den sonrakinin indisi
    PO[k]=i; // ek den onceki artık ek e gitsin
    PO[i]=j; // ek ise sonrakine gitsin
}
```

İşleyiş iki kısımdan oluşur:

- Arama: Yeni eleman önce `A[i]`'ye yazılır; A'da başka değişiklik yapılmaz, asıl iş `PO` üzerindedir. Gezinti `j = PO[0]`'dan başlar ve sıralı yazdırmadaki gibi ilerler, ancak ek bir koşulla: `A[j] < ek` olduğu sürece. Her adımda bir önceki konum `k`'de yedeklenir. Döngü bittiğinde `k`, `ek`'ten önce gelecek elemanın, `j` ise sonra gelecek elemanın indisidir.
- Bağlama: Yalnızca iki değişiklik yapılır: `PO[k] = i` (öncekinin sonrası artık yeni eleman) ve `PO[i] = j` (yeni elemanın sonrası, eskiden öncekinin gösterdiği eleman).

Tahtadaki sezgisel örnek: listede 2 ve 5 varken 3 gelirse, 3 2'den büyüktür, ilerlenir; 5'ten büyük değildir, durulur; 3, 5'ten önceye konur. Döngüden `j = -1` ile de çıkılabilir; bu, eleman en sona ekleniyor demektir ve `PO[i] = -1` olur.

> **Ek bilgi (derste anlatılmadı):** `k` başlangıçta 0 olduğu için yeni eleman listedeki her elemandan küçükse döngüye hiç girilmez ve `PO[0] = i` yapılır; yani başlangıç (en küçük elemanın adresi) da aynı iki satırla güncellenir. `PO[0]`'ın başlangıcı tutması, başa eklemeyi ayrı bir durum olarak ele alma ihtiyacını ortadan kaldırır.

Bu küçük kod parçası bir eleman ekler. Bir dizinin tamamını listeye çevirmek, her elemanı teker teker `elemanEkle`'ye göndermekle olur; `PO` bir kez değil, her eklemede güncellenerek oluşur.

### 8.3 Silme

Dosyada `elemanSil (int A[],int sil,int PO[])` fonksiyonu da vardır (ekrandan, 02:00:00; gövdesi karede görünmüyor). Hoca silmenin de basit olduğunu anlatır: silinecek eleman listede olmayabilir, o durumda `j` `-1` olur ve "silinecek eleman bulunamadı" denebilir. Bulunursa tek bir değişiklik yeterlidir: önceki elemanın sonrası, silinen elemanın sonrasının üzerine yazılır. Hoca kodun dersin sayfasında bulunduğunu, örnek listelerle çalıştırıp adım adım izlemenin yararlı olacağını söyler.

<!-- BELİRSİZ: elemanSil, listeleriYazdir ve siraliYazdir gövdeleri ile dosyanın ilk 12 satırı karelerde görünmüyor; aşağıdaki tam program bu kısımlar anlatıma göre tamamlanarak yazıldı. -->

> **Çözüm (derste verilmedi):** Ekranda görünen `main` ve `elemanEkle` kısımları ile anlatılan silme mantığı birleştirilerek ajan tarafından yazılan tam program aşağıdadır. `gcc -Wall` ile derlendi; `5`, `2 6 1 9 5`, eklenecek `7`, silinecek `2` girdisiyle çalıştırıldı.

```c
#include <stdio.h>
#define MAX 100

void elemanEkle(int A[], int i, int ek, int PO[]);
void elemanSil(int A[], int sil, int PO[]);
void listeleriYazdir(int A[], int PO[], int n);
void siraliYazdir(int A[], int PO[]);

int main(void)
{
    int A[MAX], B[MAX], PO[MAX];
    int N, i, ek, sil;
    scanf("%d", &N);
    for (i = 1; i <= N; i++)
        scanf("%d", &B[i]);
    PO[0] = 1;
    A[1] = B[1];
    PO[1] = -1;
    for (i = 2; i <= N; i++) {
        ek = B[i];
        elemanEkle(A, i, ek, PO);
        listeleriYazdir(A, PO, i);
    }
    listeleriYazdir(A, PO, N);
    printf("eklenecek eleman?\n");
    scanf("%d", &ek);
    elemanEkle(A, i, ek, PO);   /* döngüden sonra i = N+1 */
    N = N + 1;
    listeleriYazdir(A, PO, N);
    siraliYazdir(A, PO);
    printf("silinecek eleman?\n");
    scanf("%d", &sil);
    elemanSil(A, sil, PO);
    listeleriYazdir(A, PO, N);
    siraliYazdir(A, PO);
    return 0;
}

void elemanEkle(int A[], int i, int ek, int PO[])
{
    int k = 0, j;
    A[i] = ek;
    j = PO[0];
    while ((j != -1) && (A[j] < ek)) {
        k = j;
        j = PO[j];
    }
    PO[k] = i;
    PO[i] = j;
}

void elemanSil(int A[], int sil, int PO[])
{
    int k = 0, j;
    j = PO[0];
    while ((j != -1) && (A[j] != sil)) {
        k = j;
        j = PO[j];
    }
    if (j == -1)
        printf("silinecek eleman bulunamadi\n");
    else
        PO[k] = PO[j];   /* önceki, silinenin sonrasına gitsin */
}

void listeleriYazdir(int A[], int PO[], int n)
{
    int i;
    printf("A : ");
    for (i = 1; i <= n; i++) printf("%3d", A[i]);
    printf("\nPO: %3d", PO[0]);
    for (i = 1; i <= n; i++) printf("%3d", PO[i]);
    printf("\n");
}

void siraliYazdir(int A[], int PO[])
{
    int j = PO[0];
    while (j != -1) {
        printf("%d ", A[j]);
        j = PO[j];
    }
    printf("\n");
}
```

Çalıştırmada her eklemeden sonraki haller tahtadakiyle aynıdır: `PO` önce `1 2 -1`, sonra `3 2 -1 1`, sonra `3 2 4 1 -1`, son olarak `3 5 4 1 -1 2` olur ve sıralı yazdırma `1 2 5 6 9` verir. 7 eklenince `1 2 5 6 7 9`, ardından 2 silinince `1 5 6 7 9` yazılır. Silmede A'daki değer yerinde kalır, yalnızca bağlantıdan çıkarılır.

## 9. Erişimi hızlandırma fikirleri

Ekstra belleğin küçük olduğu hatırlatılarak bir fikir daha verilir: `PO` her zaman bir sonraki elemanı gösterir; buna ek olarak her elemandan öncekini gösteren ikinci bir adres dizisi tutulabilir. Böyle çift yönlü listeler erişimi bir miktar hızlandırır, ama i. elemana erişim yine adım adım yapılır; ortalamada $n$ ile orantılı işlem gerekir ve dizideki tek adımlık erişime hiçbir zaman ulaşılmaz.

Benzer şekilde "5 sonrasını" gösteren ek bir dizi tutulursa erişim yaklaşık 5 kat hızlanır: 25. elemanı isteyen biri 5'er atlayarak 5 adımda, 26. elemanı isteyen biri 5 atlamadan sonra bir adım daha giderek ulaşır. Ancak hoca asıl meselenin bu olmadığını vurgular.

> **Hocanın vurgusu:** Linkli listenin asıl değeri, parçalı bellek bloklarını yönetebilmesi ve araya eleman eklemenin aşırı derecede hızlı yapılabilmesidir; dezavantajları erişim hızı ve ek bellektir.

> **Ek bilgi (derste anlatılmadı):** Belirli aralıklarla ileriyi gösteren ek bağlantılar tutma fikri, veri yapıları literatüründe "atlamalı liste" (skip list) adıyla bilinen yapının temelidir. Orada birden çok seviyede atlama bağlantısı kullanılarak arama süresi ortalamada $O(\log n)$'e indirilir.

## Örnek Sorular

**Soru 1** (ekrandan, 00:40:00): `A = 8 2 6 5 3` dizisi (indisler 1-5) için, elemanlara küçükten büyüğe erişmeyi sağlayan B adres dizisini oluşturun. `B[0]`'ı hoca verdi: 2.

> **Çözüm:** En küçük eleman 2 (adres 2): `B[0] = 2`. 2'den sonra 3 (adres 5): `B[2] = 5`. 3'ten sonra 5 (adres 4): `B[5] = 4`. 5'ten sonra 6 (adres 3): `B[4] = 3`. 6'dan sonra 8 (adres 1): `B[3] = 1`. 8 son: `B[1] = -1`. Sonuç `B = 2 -1 5 1 3 4`.

**Soru 2** (ekrandan, 00:45:00): `A = 3 8 6 2 1` için B adres dizisini oluşturun.

> **Çözüm:** En küçük eleman 1 (adres 5): `B[0] = 5`. 1'den sonra 2 (adres 4): `B[5] = 4`. 2'den sonra 3 (adres 1): `B[4] = 1`. 3'ten sonra 6 (adres 3): `B[1] = 3`. 6'dan sonra 8 (adres 2): `B[3] = 2`. 8 son: `B[2] = -1`. Sonuç `B = 5 3 -1 2 1 4`.

**Soru 3** (ekrandan, 00:50:00): Aynı elemanlar (3, 8, 6, 2, 1) bellekte sırasıyla 19, 12, 15, 40, 59 adreslerinde dursun. Elemanlara küçükten büyüğe erişmeyi sağlayan C dizisini yazın.

> **Çözüm:** `C[0] = 59` (1'in adresi). 1'in gözüne 2'nin adresi 40, 2'nin gözüne 3'ün adresi 19, 3'ün gözüne 6'nın adresi 15, 6'nın gözüne 8'in adresi 12, 8'in gözüne `-1`. A'daki sıraya göre: `C = 59 15 -1 12 19 40`.

**Soru 4** (derste sözlü, 00:43:12): Büyük bir dizi gerekip bellekte o büyüklükte ardışık yer yoksa, linkli liste bu soruna çözüm olur mu?

> **Çözüm:** Evet. Veri dizisinin elemanları bellekte dağınık durabilir; sıralı erişim adres dizisiyle sağlanır. Bedeli az miktarda ek bellektir.

**Soru 5** (ekrandan, 01:15:00): `A = 3 7 8 4 2`, `B = 5 4 3 -1 2 1` listesine 5 değeri 19. adrese eklenirse B nasıl değişir?

> **Çözüm:** `B[4] = 19` (4'ten sonra 5), `B[19] = 2` (5'ten sonra 7). Diğer gözler aynı kalır: `B' = 5 4 3 -1 19 1` ve 19. gözde 2.

**Soru 6** (derste sözlü, 01:16:00): Linkli listede sıralı haldeki 19. elemana erişmek için ne kadar işlem gerekir?

> **Çözüm:** Baştan başlanıp adres dizisi izlenerek eleman eleman ilerlenir; i. eleman için $O(n)$ işlem gerekir. Normal dizide aynı erişim $O(1)$'dir.

**Soru 7** (ekrandan, 01:30:00): `A = 2 9 1 5 6` ve `B = 3 4 -1 1 5 2` verildiğinde A'yı B yardımıyla sıralı yazdıran algoritmayı yazın.

> **Çözüm:** `J = B[0]`; `J != -1` olduğu sürece `A[J]` yaz, `J = B[J]`. `J` sırasıyla 3, 1, 4, 5, 2, -1 olur; çıktı `1 2 5 6 9` (ekrandan, 01:45:00).

## Dersin Toparlaması

Ders, normal dizilerin bellekte ardışık bir blok olarak durduğunu ve bu sayede herhangi bir elemana tek adımda (rastgele erişimle) ulaşılabildiğini hatırlatarak başladı. Aynı ardışıklığın iki bedeli vardır: sıralı diziye ekleme ve silmede elemanları kaydırmak ve büyük diziler için ardışık boş yer bulmak. Linkli liste, her elemanın sonrakinin adresini tutmasıyla bu sorunları çözer: veri bellekte dağınık durabilir, ekleme ve silme yalnızca birkaç bağlantının değiştirilmesiyle yapılır. Bunun karşılığında az miktarda ek bellek harcanır ve i. elemana erişim $O(n)$'e çıkar.

Uygulama kısmında liste, A veri dizisi ve PO (adres) dizisiyle kuruldu: başlangıç `PO[0]`'da, son eleman `-1` ile işaretlendi. Sıralı yazdırma `J = PO[0]`'dan başlayıp `J = PO[J]` ile ilerleyen bir döngüyle yapıldı; liste ise tek elemandan başlayıp her yeni eleman için önce yer aranıp sonra iki bağlantı değiştirilerek kuruldu. Derste dizinin bellekte ardışık durduğu varsayıldı; gerçekten dağınık yerleşimin işaretçiler ve dinamik bellek ayırmayla nasıl yapılacağının ileride öğrenileceği belirtildi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
