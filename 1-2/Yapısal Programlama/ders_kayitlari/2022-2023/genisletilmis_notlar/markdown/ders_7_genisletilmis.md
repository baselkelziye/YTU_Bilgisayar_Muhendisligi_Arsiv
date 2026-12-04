# Ders 7 Genişletilmiş Notu: Dönem Tekrarı: Kruskal Algoritmasının C ile Gerçeklenmesi ve Bağlı Listede Ekleme ve Silme

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Amacı
- 2. Kruskal Algoritması ve Örnek Graf
- 3. Kenar Listesi İçin Veri Yapısı Seçimi
- 4. Ayrık Küme (Disjoint Set) Veri Yapısı
- 5. Grafın Komşuluk Matrisiyle Tanımlanması
- 6. Kenar Listesinin Çıkarılması
- 7. Kenar Listesinin Sıralanması ve Yazdırılması
- 8. Ayrık Küme ile MST'nin Kurulması
- 9. Hata Ayıklama ve Algoritmanın Erken Bitirilmesi
- 10. Bağlantılı Bileşen Sayısı Sorusu
- 11. Bağlı Liste: Düğüm Oluşturma ve Başa Ekleme
- 12. Listeyi Gezme: Döngüyle ve Özyinelemeyle
- 13. Sona Ekleme
- 14. Sıralı Araya Ekleme
- 15. Sarmalayıcı Fonksiyon Fikri
- 16. Düğüm Silme
- 17. Dersin Genel Değerlendirmesi
- Örnek Sorular

## 1. Dersin Amacı

Bu ders, dönemin son dersi olarak bir genel tekrar biçiminde yapıldı. Hoca, dönem boyunca işlenen konuları bir arada kullanan iki örnek seçti: Kruskal algoritmasıyla en küçük kapsayan ağaç (Minimum Spanning Tree, MST) bulan bir C programı ve tek yönlü bağlı listede başa, sona, araya ekleme ile silme yapan bir program. İki örnekte de yapılar (struct), yapı dizileri, sıralama, fonksiyonlara yapı ve işaretçi geçirme, dinamik bellek ve çift işaretçi gibi konular birlikte kullanıldı.

Kod Dev-C++ ortamında canlı olarak yazıldı, derlendi ve hata ayıklayıcıyla (debugger) adım adım incelendi. Çizimler PowerPoint üzerinde kalemle yapıldı. Kayıt bir Zoom oturumudur.

## 2. Kruskal Algoritması ve Örnek Graf

### 2.1 Örnek graf

Öğrenciler Kruskal algoritmasını ayrık matematik dersinde görmüştü. Hoca, algoritmanın kağıt üzerinde nasıl uygulandığını bildiklerini varsayarak bunun C koduna nasıl döküleceğini, kodlama sırasında karşılaşılacak asıl sorunu (çevrim kontrolünü) ve bu sorunun nasıl çözüleceğini göstermeyi amaçladı.

Ekrandaki graf beş düğümlüdür (ekrandan, 00:15:00):

| Kenar | Ağırlık |
|---|---|
| A - B | 1 |
| D - E | 2 |
| B - C | 3 |
| C - D | 4 |
| A - E | 5 |
| A - C | 7 |
| A - D | 10 |

### 2.2 Elle çözüm

Hoca, grafın MST maliyetini sordu ve elle çözdü. En kısa kenardan başlanır: 1 (A-B) alınır, sonra 2 (D-E), sonra 3 (B-C), sonra 4 (C-D). Bu dört kenarla beş düğüm birbirine bağlanmış olur. Sıradaki 5 (A-E) alınırsa çevrim oluşur; aynı şekilde 7 ve 10 da alınmamalıdır. Sonuç:

$$1 + 2 + 3 + 4 = 10$$

Kodlamadaki asıl sorun, "çevrim oluşturuyorsa alma" kuralının programla nasıl denetleneceğidir.

### 2.3 Algoritmanın adımları

Hoca algoritmayı dört adımda topladı (ekrandan, 00:25:00):

- Graph definition (5 x 5): grafın programda gösterilmesi. Komşuluk listesi ya da komşuluk matrisi kullanılabilir; en basit olduğu için komşuluk matrisi seçildi.
- Edge List (s, d, w): grafın kenar listesinin çıkarılması.
- Sort Edge List by w: kenar listesinin ağırlığa göre sıralanması.
- Adding edges from EL without cycle: kenarların sıralı listenin başından itibaren, çevrim oluşturmadan eklenmesi.

## 3. Kenar Listesi İçin Veri Yapısı Seçimi

Hoca, kenar listesinin hangi veri türüyle tutulabileceğini sordu. Öğrencilerden gelen öneriler tartışıldı:

- **Matris:** Üç sütunlu bir matris tutulabilir: kaynak, hedef, uzunluk. Ancak matristeki bütün verilerin aynı türde olması gerekir; düğümleri karakter ya da metin olarak saklamak ek yük getirir.
- **Üç ayrı dizi:** Birinci dizi kaynağı, ikinci dizi hedefi, üçüncü dizi maliyeti tutar. $n$ kenar için her dizide $n$ eleman olur. Çalışır, ama kod yazarken üç ayrı dizi adıyla uğraşmak gerekir.
- **Yapı dizisi:** İki önerinin birleşimi. Her kenar bir yapıdır: kaynak düğüm (source), hedef düğüm (destination) ve ağırlık (weight). Kenar listesi bu yapılardan oluşan bir dizidir. Hocanın seçtiği çözüm budur.

## 4. Ayrık Küme (Disjoint Set) Veri Yapısı

### 4.1 Tanım

Çevrim kontrolü için birkaç veri yapısı vardır; en çok kullanılanı ayrık küme (disjoint set) yapısıdır. Matematikteki ayrık kümeler kesişimi boş olan kümelerdir: A kümesi ile B kümesinin ortak elemanı yoktur.

Bu yapıda $n$ eleman varsa başlangıçta her eleman ayrı bir kümedir; yani $n$ küme vardır. Elemanlar birleştirildikçe kümeler azalır ve sonunda $n$ kümeden tek bir kümeye ulaşılabilir. İki kümeyi birleştirme işlemine union denir.

Ayrık küme arka planda ya bağlı listeyle ya da diziyle saklanır. Derste dizi kullanıldı: $n$ elemanlı bir dizi açılır ve başlangıçta her hücreye kendi indisi yazılır:

```text
indis : 0 1 2 3 ... n-1
küme  : 0 1 2 3 ... n-1
```

### 4.2 Birleştirme kuralı

İki kümeyi birleştirmek için bir kural seçilir: örneğin 2 ile 3 birleştirilirken 2'nin küme numarası 3'e aktarılır (ya da tersi). Hangisi seçilirse seçilsin, bütün kod boyunca aynı kural uygulanmalıdır. 2'nin numarası 3'e aktarılırsa dizi şöyle olur:

```text
indis : 0 1 2 3 ... n-1
küme  : 0 1 2 2 ... n-1
```

Sonra 3 ile 8 birleştirilirse 3'ün küme numarası (artık 2) 8'e de aktarılır ve 8'in hücresi de 2 olur.

### 4.3 Kruskal'a uygulanması

Kruskal'da bir kenar eklenmeden önce kenarın iki ucundaki düğümün hangi kümede olduğuna bakılır. İki uç zaten aynı kümedeyse bu düğümler ağaçta zaten birbirine bağlıdır; kenar eklenirse çevrim oluşur, bu yüzden kenar atılır. Farklı kümelerdeyse kenar eklenir ve iki küme birleştirilir. Böyle devam edilir; bir noktadan sonra eklenecek her kenar çevrim oluşturur ve işlem tamamlanır.

Hoca, ayrık kümenin dizi dışında ağaçlarla da gerçeklenebileceğini söyledi.

> **Ek bilgi (derste anlatılmadı):** Ağaç tabanlı ayrık kümede her eleman bir ebeveyni gösterir, kümenin temsilcisi ağacın köküdür. Birleştirme iki kökü bağlamakla yapılır. Rütbeye göre birleştirme (union by rank) ve yol sıkıştırma (path compression) birlikte kullanıldığında işlem başına maliyet pratikte sabite çok yakındır.

## 5. Grafın Komşuluk Matrisiyle Tanımlanması

Hoca, kodu hızlı yazabilmek için bilerek "kural dışına çıktığını" söyledi: graf, kenar listesi ve MST listesi global değişken olarak tanımlandı. Bunun önerilen bir yol olmadığını, aynı programın parametre geçişiyle de yazılabileceğini vurguladı. Amaç işin mantığını anlamaktı.

Graf `int Graph[MAX][MAX]` matrisinde tutulur; `MAX` 15 olarak tanımlandı. Düğüm sayısı `main` içinde `int N=5;` ile verildi. Harfler sayı olarak kodlandı: A=0, B=1, C=2, D=3, E=4. Matris simetriktir: 0'dan 1'e maliyet 1 ise 1'den 0'a da 1'dir. Bağlantı olmayan yerlere ve köşegene 0 yazılır. Hoca bu değerleri kullanıcıdan almak yerine örneği hızlı göstermek için doğrudan koda yazdı (ekrandan, 00:35:00):

```c
#include <stdio.h>
#define MAX 15
typedef struct edge{
    int s, d, w;
}EDGE;
typedef struct edgeList{
    EDGE data[MAX];
    int n;
}EdgeList;
int Graph[MAX][MAX];
int main(){
    int N=5;
    Graph[0][0]=0; Graph[0][1]=1;Graph[0][2]=7;Graph[0][3]=10;Graph[0][4]=5;
    Graph[1][0]=1; Graph[1][1]=0;Graph[1][2]=3;Graph[1][3]=0; Graph[1][4]=0;
    Graph[2][0]=7; Graph[2][1]=3;Graph[2][2]=0;Graph[2][3]=4;Graph[2][4]=0;
    Graph[3][0]=10; Graph[3][1]=0;Graph[3][2]=4;Graph[3][3]=0;Graph[3][4]=2;
    Graph[4][0]=5; Graph[4][1]=0;Graph[4][2]=0;Graph[4][3]=2;Graph[4][4]=0;
    myKruskal(N);
}
```

Kenar yapısı `EDGE` üç tamsayı tutar: kaynak `s`, hedef `d`, ağırlık `w`. Kenar listesi yapısı `EdgeList`, `MAX` elemanlı bir `EDGE` dizisi ve kullanılan eleman sayısı `n`'den oluşur. Hoca, dizi yerine dinamik bellek de kullanılabileceğini; burada en fazla `MAX` yer ayrılıp yalnız `n` tanesinin kullanıldığını söyledi. Bu türden iki global değişken tanımlandı: bütün kenarları tutan `eList` ve seçilen kenarları tutacak `MSTList`.

<!-- BELİRSİZ: EdgeList yapısının typedef adı karede kapanış satırında kısmen görünüyor (00:35:00); notta EdgeList olarak yazıldı. -->

## 6. Kenar Listesinin Çıkarılması

### 6.1 Simetrik matrisin yarısını gezmek

`myKruskal(int N)` fonksiyonu önce matristen kenar listesini çıkarır. Hoca, matrisin her hücresini gezmenin gerekmediğini anlattı: matris simetrik olduğu için 0'dan 4'e kenara bakıldıysa 4'ten 0'a kenara yeniden bakmaya gerek yoktur. Bir düğümün kendisiyle olan hücresine (köşegen) de bakmaya gerek yoktur.

Hoca iç döngünün sınırını sordu. Bir öğrenci $N/2$ önerdi; hoca bunun matrisin bir bölümünü dışarıda bırakacağını gösterdi. Doğru sınır `i`'dir: dış döngü 1'den başlar, iç döngü `j < i` koşuluyla döner. Böylece her satırda bir eksik hücre gezilir ve yalnız köşegenin altı taranmış olur.

**Soru:** İç döngüyü `j = i`'den başlatıp `j < N` diye yazsak olur mu?
**Cevap:** Olur. Biri alt üçgeni, öbürü üst üçgeni gezer; ikisi de aynı kenarları bulur.

### 6.2 Kenarların listeye yazılması

Sıfırdan farklı her `Graph[i][j]` bir komşuluk, yani bir kenardır. Bu kenar `eList.data` dizisinin `eList.n` numaralı hücresine yazılır ve sayaç artırılır (ekrandan, 01:15:00):

```c
eList.n=0;
for(i=1;i<N;i++){
    for(j=0;j<i;j++){
        if(Graph[i][j]!=0){
            eList.data[eList.n].s = i;
            eList.data[eList.n].d = j;
            eList.data[eList.n].w = Graph[i][j];
            eList.n++;
        }
    }
}
```

Döngüler bitince grafın bütün kenarları kaynak, hedef ve ağırlık bilgileriyle listeye alınmış olur. Örnek grafta 7 kenar vardır.

## 7. Kenar Listesinin Sıralanması ve Yazdırılması

### 7.1 Yapı dizisini sıralamak

Kruskal'ın ikinci adımı kenarları ağırlığa göre sıralamaktır. Hoca, yapı dizisini sıralamanın daha önce derste yapılan yapı sıralamasından farkı olmadığını söyledi. Basit bir kabarcık sıralaması (bubble sort) yazıldı; istenirse hazır quick sort da kullanılabilir. Takas için bütün yapıyı tutan `EDGE temp` değişkeni açılır (ekrandan, 00:45:00):

```c
void sort(){
    int i,j;
    EDGE temp;
    for(i=1;i<eList.n;i++){
        for(j=0;j<eList.n;j++){
            if(eList.data[j].w > eList.data[j+1].w){
                temp = eList.data[j];
                eList.data[j] = eList.data[j+1];
                eList.data[j+1] = temp;
            }
        }
    }
}
```

Hoca ilk denemede listede fazladan sıfır ağırlıklı kenarlar gördü ve sıralama döngüsünde "bir tane fazladan işlem" yapıldığını, iç döngünün bir eksik dönmesi gerektiğini söyledi. İç döngü `j < eList.n` olursa son adımda `j+1` kullanılan bölgenin dışına çıkar ve listeye boş (sıfır) bir eleman karışır. Doğrusu `j < eList.n - 1`'dir.

<!-- BELİRSİZ: Düzeltilmiş iç döngü sınırı karede görünmüyor; altyazıdaki "şunu azaltmamız lazım" ifadesine göre j < eList.n - 1 yazıldı. -->

### 7.2 Yazdırma fonksiyonu

Sonuçları görmek için bir yazdırma fonksiyonu yazıldı. Her kenarın kaynak, hedef ve ağırlık değeri yazdırılır; gezilirken toplam maliyet de `cost` değişkeninde toplanır. Hoca, birinci ara sınavdaki bir sorudaki gibi çıktıya bir başlık eklemek için fonksiyona `char *str` parametresi ekledi ve sıralamadan önce "Before Sorting", sonra "After Sorting" yazdırdı.

Daha sonra aynı fonksiyonun MST listesini de yazdırabilmesi için fonksiyon, global `eList` yerine parametre olarak bir `EdgeList` işaretçisi alacak biçimde genelleştirildi. Fonksiyon prototipleri `main`'in üstüne alındı; derleyicinin örtük bildirim (implicit declaration) uyarıları bu yüzden ortaya çıkmıştı.

### 7.3 Hata ayıklayıcıyla kontrol

İlk çalıştırmada listede beklenmeyen değerler görülünce hoca matrisi ekrandaki grafla tek tek karşılaştırdı, matrisin doğru girildiğini doğruladı, sonra `eList.data[eList.n].s` gibi ifadeleri "Add Watch" ile izleyerek adım adım ilerledi. Kenar listesinin doğru oluştuğu ve sorunun sıralama döngüsünün sınırında olduğu anlaşıldı. Sıralamadan önce ağırlıklar 1, 7, 3, 10, 4, 5, 2 sırasındadır; sıralamadan sonra 1, 2, 3, 4, 5, 7, 10 olur.

## 8. Ayrık Küme ile MST'nin Kurulması

### 8.1 Kümelerin başlatılması

Kenarlar eklenmeden önce her düğüm kendi kümesindedir. Bunun için `int set[MAX]` dizisi tanımlanır ve `set[i] = i` ile doldurulur. Hoca, bu ilklemeyi önce yanlışlıkla sıralama fonksiyonuna koymaya başladı, sonra doğru yerin `myKruskal` olduğunu söyledi. MST listesinin sayacı da sıfırlanır: `MSTList.n = 0`.

### 8.2 Küme numarasını bulma: getSet

Bir kenarın iki ucunun hangi kümede olduğunu bulmak için küçük bir yardımcı fonksiyon yazıldı (ekrandan, 01:20:00):

```c
int getSet(int set[], int node){
    return set[node];
}
```

Hoca, bu işlemin genel terminolojideki adının find olduğunu söyledi. Ayrık kümenin iki temel işlemi find ve union'dır; derste bunlara `getSet` ve `unifyNodes` adları verildi. (Kodda önce `find` adıyla çağrılıp `getSet` adıyla tanımlandığı için derleyici fonksiyonu bulamadı; çağrılar düzeltildi.)

### 8.3 Ana döngü

Sıralı kenar listesi baştan sona gezilir. Her kenarın kaynak ve hedef düğümünün küme numarası `set1` ve `set2` değişkenlerine alınır. Bu numaralar farklıysa kenar MST'ye eklenebilir; aynıysa eklenmez (ekrandan, 01:00:00):

```c
for(i=0;i<eList.n;i++){
    set1 = getSet(set,eList.data[i].s);
    set2 = getSet(set,eList.data[i].d);
    if (set1!=set2){
        MSTList.data[MSTList.n] = eList.data[i];
        MSTList.n++;
        unifyNodes(set, set1, set2);
    }
}
```

Kenar eklendikten sonra iki düğüm artık aynı kümededir. Örneğin ilk kenar A-B (0-1) eklenince 0 ile 1 birleştirilir ve küme dizisinin ilk iki hücresi aynı numarayı alır.

> **Ders sonrası not:** Hoca bu satırda "değer kopyalaması yapmıyorum, adresini kopyalıyorum" dedi. `MSTList.data[MSTList.n] = eList.data[i];` ataması yapının alanlarını tek tek kopyalar; yani bir değer kopyasıdır, adres kopyalanmaz.

### 8.4 Birleştirme: unifyNodes

Hoca önce şunu sordu: 0 ile 1'i birleştirmek için 1 numaralı hücredeki değeri alıp 0 numaralı hücreye yazmak yeterli mi? Bunun tek satırda yapılamayacağını bir örnekle gösterdi (ekrandan, 01:05:00 ve 01:10:00).

Beş elemanlı dizi `[0, 1, 2, 3, 4]` olsun:

- union(0, 3): 0'ın kodu 3'e aktarılır, dizi `[0, 1, 2, 0, 4]` olur. 0 ile 3 aynı kümededir.
- union(2, 3): Yalnız 2'nin kodu 3'ün hücresine yazılırsa dizi `[0, 1, 2, 2, 4]` olur. Artık 2 ile 3 aynı kümede, ama 0 ayrı kalmıştır. Oysa 0 daha önce 3 ile birleşmişti.

Doğru yol, birleşen kümenin bütün elemanlarını güncellemektir. 2 ile 3 birleştirilirken 3'ün küme numarası 0'dır; dizide küme numarası 0 olan her eleman 2 yapılır ve dizi `[2, 1, 2, 2, 4]` olur (ekrandan, 01:25:00). İşlem kimlikler (indisler) üzerinden değil, küme numaraları üzerinden yapılır. Ters kural seçilseydi yalnız sonuçtaki numaralar değişirdi.

```c
void unifyNodes(int set[], int set1, int set2){
    int i;
    for(i=0;i<eList.n;i++){
        if(set[i] == set2)
            set[i] = set1;
    }
}
```

(ekrandan, 01:20:00)

Bu işlem diziyi baştan sona gezdiği için $O(1)$ değil $O(n)$ zaman alır. Hoca, bu yüzden daha iyi karmaşıklık için ayrık kümenin ağaçlarla temsil edildiğini söyledi.

> **Ders sonrası not:** Ekrandaki döngü `eList.n` (kenar sayısı, örnekte 7) kadar döner; oysa `set` dizisinde anlamlı olan düğüm sayısı kadar (örnekte 5) elemandır. Hoca hata ayıklama sırasında küme ilkleme döngüsünün sınırını kenar sayısından düğüm sayısına çevirdi. Bu durumda `unifyNodes` döngüsü ilklenmemiş `set[5]` ve `set[6]` hücrelerini de okur. Döngü sınırının düğüm sayısı olması (fonksiyona `N` geçirilerek) ya da `set` dizisinin tamamının ilklenmesi daha güvenlidir. Aşağıdaki tam programda dizinin tamamı ilklendi.

## 9. Hata Ayıklama ve Algoritmanın Erken Bitirilmesi

### 9.1 `=` ile `==` karışıklığı

İlk çalıştırmada MST listesinde yalnız bir kenar çıktı. Hoca kesme noktası (breakpoint) koyup `set1`, `set2`, `node` ve `set[node]` değerlerini izledi. İkinci kenardan itibaren `getSet` hep aynı değeri döndürüyordu: ilk birleştirmeden sonra küme dizisi tümüyle 0 olmuştu. Sorun `unifyNodes` içindeki karşılaştırmada `==` yerine `=` yazılmasıydı (slayttaki ilk taslakta da `if(set[i] = set2)` yazıyordu; ekrandan, 01:10:00). Atama her zaman doğru sayılan bir değer ürettiği için bütün elemanlar aynı kümeye geçiyordu. Düzeltilince program 4 kenar ve maliyet 10 buldu: 1-0, 4-3, 2-1, 3-2.

> **Hocanın vurgusu:** Eşitlik operatörünü yanlış kullanmak programın derlenip yanlış sonuç vermesine yol açar; ayrık matematikte elle yapılan "eklerken çevrim oluşuyor mu bak" kontrolünün kodla yapılışı budur ve doğru çalışması bu tek karaktere bağlıdır.

### 9.2 Bütün kenarları gezmek gerekir mi?

Hoca, bütün kenarları gezmenin gerekip gerekmediğini sordu ve önceki soruyu hatırlattı: $n$ düğümlü bir grafın kapsayan ağacında $n-1$ kenar bulunur. Bu kadar kenar eklenince döngü bitebilir. Bu yüzden `for` döngüsü yoruma alınıp yerine iki koşullu bir `while` döngüsü yazıldı: hem kenar listesinin sonuna gelinmemiş olmalı (`i < eList.n`) hem de MST listesindeki kenar sayısı yeterli olmamalı. Döngünün gövdesi bir blok içine alınır ve `i` her turda artırılır.

<!-- BELİRSİZ: while döngüsünün yazıldığı anın karesi yok. Hoca koşulu "MST list'in n değeri N'den küçük olmalı; n-1 olduğunda da küçüktür, N'e eşit olduğunda duracak" diye anlattı. -->

> **Ders sonrası not:** Hocanın söylediği koşul `MSTList.n < N` biçimindedir. Bu koşulla MST $N-1$ kenara ulaştıktan sonra da döngü sürer (yeni kenar eklenmez, ama kalan kenarlar gezilir). Erken bitirmenin tam etkisi için koşul `MSTList.n < N-1` olmalıdır; aşağıdaki tam programda böyle yazıldı.

### 9.3 Neden bu kadar önemli?

Graflarda kenar sayısı genelde düğüm sayısından çok daha fazladır. Tam bir grafta (her düğümden her düğüme kenar olan graf) $n$ düğüm için kenar sayısı şöyledir. Hoca bunu "kendileri hariç $\frac{n(n-3)}{2}$, artı $n$" diye kurdu:

$$\frac{n(n-3)}{2} + n = \frac{n^2 - 3n + 2n}{2} = \frac{n(n-1)}{2}$$

(ara adım eklendi). Yani kenar sayısı karesel büyür. MST ise yalnız $n-1$ kenar ister. Örneğin 10 düğümde en fazla $\frac{10 \cdot 9}{2} = 45$ kenar olabilir, ama MST için 9 kenar yeterlidir. Döngüyü 45 yerine yaklaşık 9 kez çevirmek, işi karesel bir durumdan doğrusala yakın bir duruma indirir.

### 9.4 Tam program (derlendi)

Aşağıdaki program derste yazılan parçaların birleştirilmiş hâlidir. Yazdırma fonksiyonunun tam `printf` biçimi karede tam görünmediği için sade bir biçim kullanıldı; `while` koşulu ve küme ilklemesi yukarıdaki ders sonrası notlara göre düzeltildi. Program `gcc -Wall` ile uyarısız derlendi ve çalıştırıldı.

```c
#include <stdio.h>
#define MAX 15
typedef struct edge{
    int s, d, w;
}EDGE;
typedef struct edgeList{
    EDGE data[MAX];
    int n;
}EdgeList;
int Graph[MAX][MAX];
EdgeList eList, MSTList;

void myKruskal(int N);
void sort();
void printList(EdgeList *list, char *str);
int getSet(int set[], int node);
void unifyNodes(int set[], int set1, int set2);

int main(){
    int N=5;
    Graph[0][0]=0; Graph[0][1]=1;Graph[0][2]=7;Graph[0][3]=10;Graph[0][4]=5;
    Graph[1][0]=1; Graph[1][1]=0;Graph[1][2]=3;Graph[1][3]=0; Graph[1][4]=0;
    Graph[2][0]=7; Graph[2][1]=3;Graph[2][2]=0;Graph[2][3]=4;Graph[2][4]=0;
    Graph[3][0]=10; Graph[3][1]=0;Graph[3][2]=4;Graph[3][3]=0;Graph[3][4]=2;
    Graph[4][0]=5; Graph[4][1]=0;Graph[4][2]=0;Graph[4][3]=2;Graph[4][4]=0;
    myKruskal(N);
    return 0;
}

void myKruskal(int N){
    int i, j;
    int set1, set2;
    int set[MAX];
    eList.n=0;
    for(i=1;i<N;i++){
        for(j=0;j<i;j++){
            if(Graph[i][j]!=0){
                eList.data[eList.n].s = i;
                eList.data[eList.n].d = j;
                eList.data[eList.n].w = Graph[i][j];
                eList.n++;
            }
        }
    }
    printList(&eList, "Before Sorting");
    sort();
    printList(&eList, "After Sorting");

    for(i=0;i<MAX;i++)
        set[i] = i;
    MSTList.n = 0;
    i=0;
    while(i<eList.n && MSTList.n<N-1){
        set1 = getSet(set, eList.data[i].s);
        set2 = getSet(set, eList.data[i].d);
        if(set1!=set2){
            MSTList.data[MSTList.n] = eList.data[i];
            MSTList.n++;
            unifyNodes(set, set1, set2);
        }
        i++;
    }
    printList(&MSTList, "MST");
}

void sort(){
    int i,j;
    EDGE temp;
    for(i=1;i<eList.n;i++){
        for(j=0;j<eList.n-1;j++){
            if(eList.data[j].w > eList.data[j+1].w){
                temp = eList.data[j];
                eList.data[j] = eList.data[j+1];
                eList.data[j+1] = temp;
            }
        }
    }
}

void printList(EdgeList *list, char *str){
    int i, cost=0;
    printf("%s\n", str);
    for(i=0;i<list->n;i++){
        printf("%d %d %d\n", list->data[i].s, list->data[i].d, list->data[i].w);
        cost += list->data[i].w;
    }
    printf("Cost = %d\n", cost);
}

void unifyNodes(int set[], int set1, int set2){
    int i;
    for(i=0;i<eList.n;i++){
        if(set[i] == set2)
            set[i] = set1;
    }
}

int getSet(int set[], int node){
    return set[node];
}
```

Çıktının MST bölümü:

```text
MST
1 0 1
4 3 2
2 1 3
3 2 4
Cost = 10
```

### 9.5 Programın genel tasarımı üzerine

Hoca, örnekte global değişkenlerin ve koda gömülü verinin yalnız anlatımı kısaltmak için kullanıldığını tekrarladı. Gerçek bir programda graf verisi kullanıcıdan ya da dosyadan (örneğin her satırında bir kenarın kaynak, hedef ve ağırlığı bulunan bir dosyadan) okunur, listeler parametre olarak geçirilir. Bu tek örnekte yapılar, sıralama, yapıların parametre olarak geçirilmesi ve diziler birlikte kullanıldı. Kruskal algoritmasının gerçeklenmesi sonraki dönemde veri yapıları ve algoritmalar dersinde de ele alınacaktır.

## 10. Bağlantılı Bileşen Sayısı Sorusu

Hoca, ayrık matematik dersindeki bir test sorusunu hatırlattı: "Aşağıdaki yöntemlerden hangisi bir grafın bağlantılı bileşen (connected component) sayısını bulmak için kullanılabilir?" DFS ile bulunabilir. Kruskal ya da Prim algoritmasının sonunda elde edilen küme dizisi de kullanılabilir: graf bağlıysa dizinin bütün elemanları aynı küme numarasında olur (örneğin hepsi 0), yani tek bileşen vardır. Graf iki ayrı parçadan oluşuyorsa dizide iki farklı numara kalır (bir kısmı 0, bir kısmı 1 gibi); bu da iki bileşen olduğunu gösterir. Yani yalnız ayrık küme veri yapısıyla da bu soru çözülebilir.

<!-- BELİRSİZ: Hoca soruda "4 tane seçenekli doğruydu" dedi; şıkların tam metni altyazıdan çıkmıyor. -->

## 11. Bağlı Liste: Düğüm Oluşturma ve Başa Ekleme

Aradan sonra ikinci örneğe geçildi: bağlı listede başa, sona ve araya ekleme ile silme. Hoca bunun da sonraki dönemdeki veri yapıları dersinde işe yarayacağını söyledi.

### 11.1 Düğüm yapısı ve boş liste

Düğüm bir tamsayı veri ve sonraki düğümün adresini tutar (ekrandan, 01:30:00). Liste `main` içinde `NULL` değerli bir baş işaretçisiyle (head) boş olarak başlar (ekrandan, 01:40:00):

```c
#include <stdio.h>
#include <stdlib.h>
typedef struct node{
    int data;
    struct node *next;
}NODE;

int main(){
    NODE *head = NULL;
}
```

### 11.2 createNode

Ekleme yapmak için önce bir düğüm oluşturmak gerekir. Düğüm, program kapanana kadar yaşaması gerektiği için `malloc` ile açılır. Hoca, ayrılacak boyutun `sizeof(NODE)` olduğunu, `sizeof(NODE*)` yazılmaması gerektiğini vurguladı. Fonksiyon yeni düğümün verisini yazar ve düğümü döndürür. Bu fonksiyon başa, sona ve araya eklemenin hepsinde kullanılır (ekrandan, 01:40:00):

```c
NODE *createNode(int data){
    NODE *newNode=(NODE*) malloc(sizeof(NODE));
    newNode->data = data;
    newNode->next = NULL;
    return newNode;
}
```

> **Ders sonrası not:** Hoca `next` alanının "otomatik olarak NULL kaldığını" söyledi. `malloc` ayırdığı belleği sıfırlamaz; `next` alanında rastgele bir değer olabilir. Bu yüzden `newNode->next = NULL;` satırı açıkça yazılmalıdır (yukarıdaki kodda yazıldı). Belleği sıfırlayarak ayırmak için `calloc` da kullanılabilir.

### 11.3 Ekleme fonksiyonlarını ayrı yazmak

Hoca, başa, sona ve araya eklemenin ayrı fonksiyonlar olarak yazılması gerektiğini söyledi. Hepsini tek fonksiyonda yapan uygulamalar görülür, ama bu doğru bir tasarım değildir: yığın (stack) ya da kuyruk (queue) gibi veriye erişim biçiminin önemli olduğu yapılarda araya ekleme diye bir işlem yoktur. Tek fonksiyonda toplanan kod çalışır, ama her durumda doğru çalışmaz.

### 11.4 addFront

Başa eklemede baş işaretçisi her seferinde değişir. Fonksiyon `void` döndürdüğü için başı değiştirebilmesi için başın adresini, yani çift işaretçi (`NODE **head`) alır. Yeni düğümün `next`'i eski başı gösterir, sonra baş yeni düğümü gösterir (ekrandan, 01:50:00):

```c
void addFront(NODE **head, int data){
    NODE *newNode = createNode(data);
    newNode->next = *head;
    *head = newNode;
}
```

Hoca bunu bir çizimle gösterdi: $n$ düğümlü bir liste ve onun ilk düğümünü gösteren baş işaretçisi vardır; yeni düğüm eski ilk düğümü gösterir, baş da yeni düğümü gösterir (ekrandan, 01:55:00).

**Soru:** Başı çift işaretçi olarak göndermezsek nasıl yaparız?
**Cevap:** O zaman fonksiyon yeni başı `return` eder ve çağıran taraf bu değeri `head`'e atar. Derste çift işaretçili biçim kullanıldı.

Çağrı `addFront(&head, 10);` biçimindedir: baş değişeceği için adresi gönderilir. `main` içinde 10, 20, 30 başa eklendi (ekrandan, 01:45:00); çıktı `30 20 10` oldu.

## 12. Listeyi Gezme: Döngüyle ve Özyinelemeyle

### 12.1 Döngüyle gezme

Yazdırma fonksiyonu başı değiştirmeyeceği için tek işaretçi alır. Hoca, bazı kaynaklarda gezmek için ayrıca bir `tmp` değişkeni açıldığını, ama bunun gerekmediğini anlattı: fonksiyondaki `head` parametresi ile `main`'deki `head` iki ayrı değişkendir; ikisi de listenin ilk düğümünü gösterir. Fonksiyon içinde `head` ilerletilince `main`'deki `head` değişmez. Çift işaretçi alınsaydı değişirdi.

```c
void traverseList(NODE *head){
    while(head!=NULL){
        printf("%d ", head->data);
        head = head->next;
    }
    printf("\n");
}
```

Program kapanırken listedeki bütün düğümlerin `free` edilmesi gerekir. Program kapandığında işletim sistemi belleği temizler, ama program uzun süre çalışacaksa oluşturulan bütün düğümler serbest bırakılmalıdır. Bunun için baştan silme işlemi her düğüm için tekrarlanabilir.

### 12.2 Özyinelemeyle gezme

Hoca, aynı işin özyinelemeyle de yazılabileceğini gösterdi. Döngü yerine bir `if` kullanılır: baş `NULL` değilse verisi yazdırılır ve fonksiyon bir sonraki düğümle yeniden çağrılır.

```c
void traverseList2(NODE *head){
    if(head!=NULL){
        printf("%d ", head->data);
        traverseList2(head->next);
    }
}
```

İlk denemede prototip eklenmediği için örtük bildirim uyarısı alındı. Düzeltilince özyinelemeli sürüm de `30 20 10` yazdırdı; iki sürüm aynı işi yapar.

## 13. Sona Ekleme

Sona eklemede fonksiyonun prototipi başa eklemeyle aynıdır. Önce düğüm oluşturulur, sonra listenin sonuna gidilir. Dikkat edilmesi gereken durum boş listedir: liste boşsa "son" diye bir düğüm yoktur. Program `head = NULL` ile başladığı için ilk çağrı `addLast` olursa bu durum oluşur. Liste boşsa ekleme başa eklemeyle aynıdır ve yalnız bu durumda baş değişir.

Liste boş değilse son düğüme kadar gidilir. Burada `tmp` kullanılabilir; hoca, her yerde `*head` yazmanın işaretçileri karıştırmaya yol açabildiğini söyledi. `tmp`'nin `next`'i `NULL` olmadığı sürece ilerlenir; sona gelince son düğümün `next`'i yeni düğüme bağlanır:

```c
void addLast(NODE **head, int data){
    NODE *newNode = createNode(data);
    NODE *tmp;
    if(*head == NULL){
        newNode->next = *head;
        *head = newNode;
    }
    else{
        tmp = *head;
        while(tmp->next!=NULL)
            tmp = tmp->next;
        tmp->next = newNode;
    }
}
```

(Fonksiyonun ilk satırları ve `if` karede, ekrandan 01:50:00; `else` kısmı altyazıdan.)

İlk denemede yanlış çıktı alındı. Hata ayıklayıcıyla bakılınca yine `if(*head = NULL)` yazıldığı görüldü: `=` ile karşılaştırma yapılmıştı. `==` yapılınca doğru çıktı elde edildi.

> **Hocanın vurgusu:** "Eşit dersek hep şurada hata yapıyoruz." Karşılaştırmada `==` kullanılmalıdır.

Bu sırada hoca, bunun tipik bir ayrık matematik test sorusu olduğunu söyledi: `addLast(10)`, `addFront(20)`, `addLast(30)`, `addFront(40)` çağrılarından sonra listenin baştan sona görünümü nedir? 10 eklenir; 20 başa gelir: 20 10; 30 sona: 20 10 30; 40 başa: `40 20 10 30`. Program da bu çıktıyı verdi.

## 14. Sıralı Araya Ekleme

### 14.1 Fikir

Araya eklemenin terim olarak adı insert'tür. Prototip yine aynıdır. Liste boşsa düğüm başa eklenir. Boş değilse yeni düğüm iki düğümün arasına girer: önceki düğümün `next`'i yeni düğümü, yeni düğümün `next`'i sonraki düğümü gösterir; sonraki düğümün `next`'ine dokunulmaz.

Nereye ekleneceği bir koşula bağlıdır: verilerin küçükten büyüğe ya da büyükten küçüğe sıralanması veya verideki başka bir özelliğe göre yerleştirme. Hoca bu kurala "business logic" dendiğini söyledi. Derste tek veri olduğu için küçükten büyüğe sıralı ekleme yapıldı.

### 14.2 Kod

`tmp` ile ilerlenir: `tmp`'nin `next`'i `NULL` değilse (listenin sonuna gelinmediyse) ve sonraki düğümün verisi eklenecek veriden küçükse ilerlemeye devam edilir. Durulan yerde bağlantılar güncellenir (ekrandan, 02:05:00):

```c
void insertNode(NODE **head, int data){
    NODE *newNode = createNode(data);
    NODE *tmp;
    if(*head == NULL){
        newNode->next = *head;
        *head = newNode;
    }
    else{
        tmp = *head;
        while(tmp->next!=NULL && tmp->next->data < data){
            tmp = tmp->next;
        }
        newNode->next = tmp->next;
        tmp->next = newNode;
    }
}
```

<!-- BELİRSİZ: Fonksiyonun while koşulu karede görünmüyor (yalnız döngünün son satırı ve bağlantı satırları görünüyor); koşul altyazıdan kuruldu. -->

### 14.3 Bağlantı sırası

Hoca güncelleme sırasının önemli olduğunu vurguladı. `tmp`'nin `next`'i sonraki düğümü göstermektedir. Önce `tmp->next = newNode` yazılırsa sonraki düğümün adresi kaybolur. Bu yüzden önce `newNode->next = tmp->next` ile yeni düğüm sonrakine bağlanır, sonra `tmp->next = newNode` ile önceki düğüm yeni düğüme bağlanır. Hoca bunu takasa (swap) benzetti, ama tam bir takas olmadığını, yalnız iki bağlantının sırayla değiştiğini söyledi.

Ekleme yeri listenin sonuysa (eklenecek veri en büyükse) aynı kod sona ekleme yapar; yani `insertNode` sona eklemeyi de kapsar.

### 14.4 Deneme

Önce karışık çağrılar denendi (ekrandan, 02:00:00): `addLast(10)`, `addFront(20)`, `insertNode(15)`, `addLast(30)`, `addFront(40)`, `insertNode(25)`, `insertNode(38)`. Liste sıralı olmadığı için `insertNode` yalnız yerel olarak koşulu korur: 15, 10 ile 30 arasına; 25, 15 ile 30 arasına; 38 sona girer. Çıktı `40 20 10 15 25 30 38` olur (gcc ile doğrulandı).

<!-- BELİRSİZ: Karede bu çağrıların ilk satırı görünmüyor; ilk çağrının addLast(10) olduğu altyazıdan çıkarıldı. -->

Sonra bütün çağrılar `insertNode` yapıldı ve her çağrıdan sonra liste yazdırıldı. Hoca, yazdırmayı ekleme fonksiyonlarının içinden değil, her çağrıdan sonra ayrıca çağırmanın doğru olduğunu söyledi. 10, 20, 15, 30, 40, 25, 38 sırasıyla eklenince her adımda liste sıralı kalır:

```text
10
10 20
10 15 20
10 15 20 30
10 15 20 30 40
10 15 20 25 30 40
10 15 20 25 30 38 40
```

> **Ders sonrası not:** Bu `insertNode` yeni veriyi başın önüne hiç koymaz; arama `tmp = *head`'den başlayıp `tmp->next`'e baktığı için baştaki veriden küçük bir değer başın arkasına eklenir. Derste ilk eklenen 10 en küçük değer olduğu için sorun çıkmadı. Tam sıralı ekleme için `data < (*head)->data` durumunda başa ekleme yapılmalıdır.

## 15. Sarmalayıcı Fonksiyon Fikri

Hoca, `addFront`, `addLast` ve `insertNode`'un ayrı yazılmasının iyi olduğunu, ama bunları saran genel bir sarmalayıcı (wrapper) fonksiyon yazılabileceğini anlattı. Bu fonksiyon baş işaretçisini, veriyi ve bir fonksiyon işaretçisini alır; işaretçinin gösterdiği fonksiyona göre başa, sona ya da araya ekleme yapar. O zaman `createNode` yalnız sarmalayıcıda bir kez çağrılır, ekleme fonksiyonlarının içinde tekrar çağrılmaz ve kod kısalır. Hoca bunların kodun daha etkin yazılmasıyla ilgili tasarım konuları olduğunu, nesneye dayalı programlama dersinde daha ayrıntılı anlatılacağını söyledi. Bu fonksiyonun kodu derste yazılmadı.

## 16. Düğüm Silme

### 16.1 Baştan silme

Silmek için önce düğümün bulunması gerekir; yani bir arama yapılır. Derste arama silme fonksiyonunun içinde yapıldı; istenirse ayrı bir arama fonksiyonu yazılabilir. Silme baştan, ortadan ya da sondan olabileceği için baş değişebilir; fonksiyon yine çift işaretçi alır ve verilen veriye göre arar.

İlk olarak aranan verinin ilk düğümde olup olmadığına bakılır. Burada operatör önceliğine dikkat edilmelidir: `->` operatörünün önceliği `*` operatöründen yüksektir. Bu yüzden önce `(*head)` ile başın gösterdiği adres alınır, sonra `->data` ile veriye erişilir. Veri baştaysa:

- Silinecek ilk düğüm kaybolmasın diye `tmp`'ye alınır.
- Baş bir sonraki düğüme geçirilir: `*head = (*head)->next`.
- `tmp` serbest bırakılır; artık bellekte yer tutmamalıdır.

(ekrandan, 02:15:00)

### 16.2 Aradan ya da sondan silme

Veri baştaki düğümde değilse aradan ya da sondan silinecektir. Aradan bir düğüm silmek için silinecek düğümün öncesindeki düğümü, silinecek düğümden sonraki düğüme bağlamak gerekir. Bu yüzden `tmp`'nin yanında gezinti için bir `current` işaretçisi daha kullanılır. `current` başın gösterdiği düğümden başlar. `current`'ın `next`'i `NULL` olmadığı ve `current`'ın `next`'inin verisi aranan veriden farklı olduğu sürece ilerlenir. Bu doğrusal bir aramadır (ekrandan, 02:10:00).

Döngüden iki sebeple çıkılır: aranan eleman yoktur ya da bulunmuştur. `current->next` `NULL` değilse eleman bulunmuştur: `current->next` (silinecek düğüm) `tmp`'ye yedeklenir, `current->next` silinecek düğümün `next`'ine bağlanır, sonra `tmp` serbest bırakılır.

> **Hocanın vurgusu:** Önce `free` yapılsaydı `current->next->next` ifadesi geçersiz olurdu: serbest bırakılmış bir düğümün `next`'ine erişilmiş olurdu. Bu sıraya dikkat edilmelidir.

Eleman bulunamazsa "eleman yok" yazdırılır.

```c
void deleteNode(NODE **head, int data){
    NODE *tmp;
    NODE *current;
    if((*head)->data ==data){
        tmp = *head;
        *head = (*head)->next;
        free(tmp);
        printf("%d silindi\n",data);
    }
    else{
        current = *head;
        while(current->next!=NULL && current->next->data != data){
            current = current->next;
        }
        if(current->next!=NULL){
            tmp = current->next;
            current->next = current->next->next;
            free(tmp);
            printf("%d silindi\n",data);
        }
        else
            printf("eleman yok\n");
    }
}
```

(ekrandan, 02:10:00 ve 02:15:00; son `else` dalının metni altyazıdan.)

> **Ek bilgi (derste anlatılmadı):** Bu fonksiyon boş bir listeyle çağrılırsa `(*head)->data` ifadesi `NULL` bir işaretçiye erişir ve program çöker. Fonksiyonun başına `if(*head == NULL) return;` gibi bir kontrol eklemek güvenlidir.

### 16.3 Bağlı listede ikili arama

**Soru (hocanın sorusu):** Bağlı listede ikili arama (binary search) yapılabilir mi?
**Cevap:** Doğrudan yapılamaz. İkili arama için başın, sonun ve ortanın bilinmesi, ortadaki elemana doğrudan erişilebilmesi gerekir. Bağlı listede genelde yalnız baş bilinir; son bilinse bile ortadaki düğümün adresi hesaplanamaz. Ancak ekleme yapıldıkça listenin ortasındaki düğüm sürekli güncellenerek (baş ve sonun yanında bir de orta işaretçisi tutularak) aramaya ortadan başlanabilir. Bu tam bir ikili arama değildir ve uygulaması zordur.

### 16.4 Deneme

Sıralı listede (`10 15 20 25 30 38 40`) önce 10 silindi (baştan), sonra 30 (ortadan), sonra 40 (sondan), son olarak listede olmayan 50 denendi. Çıktı (gcc ile doğrulandı):

```text
10 silindi
30 silindi
40 silindi
eleman yok
15 20 25 38
```

## 17. Dersin Genel Değerlendirmesi

Hoca, Yapısal Programlama dersinin içeriğinin büyük ölçüde tamamlandığını, en son thread konusuna kadar gelindiğini ve thread'lerin de bu ders için yeterli ölçüde anlatıldığını söyledi. Bu dersin bir amaç değil, bir araç olduğunu; sonraki dönemlerde en az iki üç derste buradaki C bilgisinin sıkça kullanılacağını vurguladı.

## Örnek Sorular

**Soru 1** (ekrandan, 00:15:00): Aşağıdaki grafın en küçük kapsayan ağacının maliyeti nedir? Kenarlar: A-B 1, B-C 3, C-D 4, D-E 2, A-E 5, A-C 7, A-D 10.

> **Çözüm:** Kenarlar küçükten büyüğe denenir: 1 (A-B) alınır, 2 (D-E) alınır, 3 (B-C) alınır, 4 (C-D) alınır. Beş düğüm dört kenarla bağlandı. 5, 7 ve 10 çevrim oluşturur, alınmaz. Maliyet $1+2+3+4 = 10$. Derste yazılan program da aynı sonucu verdi.

**Soru 2** (derste sözlü, 00:15:34): Kruskal programında kenar listesi hangi veri türüyle tutulabilir?

> **Çözüm:** Üç sütunlu matris ya da kaynak, hedef ve maliyet için üç ayrı dizi kullanılabilir. En uygunu, her kenarı `s`, `d`, `w` alanlı bir yapı olarak tutan bir yapı dizisidir.

**Soru 3** (derste sözlü, 00:37:14): Simetrik bir komşuluk matrisinden kenar listesi çıkarılırken dış döngü `for(i=1;i<N;i++)` ise iç döngünün sınırı ne olmalıdır?

> **Çözüm:** `for(j=0;j<i;j++)`. Böylece köşegenin altındaki hücreler gezilir. $N/2$ sınırı matrisin bir kısmını dışarıda bırakır. `j = i`'den `N`'e gitmek de (üst üçgen) aynı sonucu verir.

**Soru 4** (derste sözlü, 00:56:37): $n$ düğümlü bir grafın en küçük kapsayan ağacında kaç kenar bulunur?

> **Çözüm:** $n-1$ kenar.

**Soru 5** (ekrandan, 01:05:00 ve 01:10:00): Küme dizisi `[0, 1, 2, 3, 4]` iken önce union(0, 3), sonra union(2, 3) yapılıyor. Union yalnız bir hücrenin değerini değiştirerek yapılırsa ne olur? Doğru yöntem nedir?

> **Çözüm:** İlk birleştirmeden sonra dizi `[0, 1, 2, 0, 4]` olur. İkinci birleştirmede yalnız 3'ün hücresi değiştirilirse `[0, 1, 2, 2, 4]` olur ve 0, 3'ten kopar. Doğrusu, 3'ün küme numarası (0) olan bütün elemanları 2 yapmaktır: `[2, 1, 2, 2, 4]`. Bu işlem diziyi gezdiği için $O(n)$'dir.

**Soru 6** (derste sözlü, 01:21:52): Kruskal döngüsünde bütün kenarları gezmek zorunlu mudur? Algoritma daha erken bitirilebilir mi?

> **Çözüm:** MST $n-1$ kenara ulaşınca döngü bitirilebilir. Döngü koşulu hem kenar listesinin sonunu hem MST'deki kenar sayısını denetleyen bir `while` döngüsüne çevrilir. Tam grafta $\frac{n(n-1)}{2}$ kenar olabilirken (10 düğümde 45) MST yalnız $n-1$ kenar (10 düğümde 9) ister.

**Soru 7** (derste sözlü, 01:27:07): Aşağıdaki yöntemlerden hangisi bir grafın bağlantılı bileşen sayısını bulmak için kullanılabilir?

> **Çözüm:** DFS kullanılabilir. Kruskal ya da Prim sonundaki ayrık küme dizisi de kullanılabilir: dizide kaç farklı küme numarası kaldıysa o kadar bileşen vardır.

<!-- BELİRSİZ: Sorunun şıkları altyazıda tam geçmiyor; hoca "4 tane seçenekli doğruydu" dedi, kaç şıkkın doğru olduğu net değil. -->

**Soru 8** (derste sözlü, 01:52:23): Boş bir bağlı listeye sırasıyla `addLast(10)`, `addFront(20)`, `addLast(30)`, `addFront(40)` uygulanıyor. Listenin baştan sona görünümü nedir?

> **Çözüm:** 10 → `10`; başa 20 → `20 10`; sona 30 → `20 10 30`; başa 40 → `40 20 10 30`. Derste program da bu çıktıyı verdi.

**Soru 9** (derste sözlü, 02:07:38): Bağlı listede ikili arama yapılabilir mi?

> **Çözüm:** Doğrudan yapılamaz; ortadaki düğüme doğrudan erişilemez ve adresi hesaplanamaz. Yalnız ekleme sırasında bir orta işaretçisi güncel tutulursa aramaya ortadan başlanabilir.

## Dersin Toparlaması

Bu derste dönem boyunca öğrenilen C araçları iki büyük örnekte bir araya getirildi. Kruskal örneğinde graf bir komşuluk matrisiyle tanımlandı, matrisin alt üçgeni gezilerek yapı dizisi biçiminde bir kenar listesi çıkarıldı, bu liste kabarcık sıralamasıyla ağırlığa göre sıralandı ve kenarlar ayrık küme veri yapısının find ve union işlemleriyle çevrim kontrolü yapılarak ağaca eklendi. Dizi tabanlı union'ın $O(n)$ olduğu, MST'nin $n-1$ kenara ulaşınca döngünün bitirilebileceği ve bunun karesel kenar sayısı karşısında büyük kazanç sağladığı gösterildi. Örnek grafın MST maliyeti 10 bulundu.

Bağlı liste örneğinde `malloc` ile düğüm oluşturma, başı değiştiren fonksiyonlarda çift işaretçi kullanma, başa, sona ve sıralı araya ekleme, döngüyle ve özyinelemeyle gezme ve baştan, ortadan, sondan silme işlendi. İki örnekte de en çok yapılan hata `==` yerine `=` yazmaktı; bağlı listede ise bağlantıların ve `free` çağrısının sırası vurgulandı. Hoca, Kruskal ve bağlı liste gerçeklemelerinin sonraki dönemdeki veri yapıları ve algoritmalar dersinde, sarmalayıcı fonksiyon gibi tasarım konularının da nesneye dayalı programlama dersinde ayrıntılı ele alınacağını belirtti.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
