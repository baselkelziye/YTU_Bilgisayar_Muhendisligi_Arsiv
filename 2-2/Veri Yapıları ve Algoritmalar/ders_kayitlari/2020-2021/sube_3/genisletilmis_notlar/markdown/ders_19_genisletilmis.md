# Ders 19 Genişletilmiş Notu: Graflarda Bağlantılılık, Spanning Tree ve Minimum Spanning Tree: Kruskal ve Prim Algoritmaları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Graf Gösterimlerinin Tekrarı
- 2. Bağlantılılık ve Çevrimsizlik
- 3. Spanning Tree
- 4. Minimum Spanning Tree ve Gezgin Satıcı Problemi
- 5. Küçük Bir MST Örneği
- 6. Kruskal Algoritması
- 7. Kruskal Algoritmasının C Kodu
- 8. Ayrık Kümeler ve Union-Find
- 9. Kruskal Algoritmasının Karmaşıklığı
- 10. Prim Algoritması
- 11. Açgözlü (Greedy) Yaklaşım
- 12. Prim Algoritmasının C Kodu
- Örnek Sorular

## 1. Graf Gösterimlerinin Tekrarı

Ders, bir önceki derste başlanan graflar konusunun kısa bir tekrarıyla açıldı. Graf, düğümlerden (vertex) ve kenarlardan (edge) oluşur ve $G = \langle V, E \rangle$ biçiminde gösterilir (ekrandan, 00:05:00). Hoca bu kavramların büyük olasılıkla ayrık matematik dersinden tanıdık olduğunu hatırlattı.

Graflar yönlü (directed graph, digraph) ya da yönsüz (undirected graph) olabilir. İki düğüm arasındaki ilişkiye bir ağırlık atanmışsa grafa ağırlıklandırılmış graf (weighted graph) denir; ekrandaki örnekte A'dan B'ye 3, B'den C'ye 5 ağırlıklı yönlü kenarlar vardır. Ağırlıklı grafta iki düğüm arasında hiçbir bağ yoksa bu kenarın ağırlığı sonsuz olarak düşünülebilir.

Grafları saklamak için iki yapı vardır:

- **Komşuluk matrisi (adjacency matrix):** $V \times V$ boyutlu bir matris; $i$ ile $j$ arasında kenar varsa ilgili göz dolu (ağırlıksız grafta 1, ağırlıklı grafta ağırlık), yoksa 0'dır.
- **Komşuluk listesi (adjacency list):** Her düğüm için, komşularını tutan bir bağlı liste.

Kenar sayısının fazla olduğu yoğun (dense) graflar matrisle, kenar sayısının az olduğu seyrek (sparse) graflar bağlı listeyle saklanmayı tercih eder; bağlı liste yerden kazanç sağlar. Matris üzerinde işlem yapmak daha kolaydır ve yer kısıtı yoksa seyrek graflar da matriste saklanabilir. Ancak düğüm sayısı arttıkça matris $V^2$ kadar alan ister.

## 2. Bağlantılılık ve Çevrimsizlik

Graflarda zaman zaman kontrol edilecek iki temel özellik vardır: **bağlantılılık (connectivity)** ve **çevrimsizlik (acyclic)**. Hoca bunların oldukça önemli olduğunu, çünkü grafın ağaç olup olmadığını ya da üzerinde bazı işlemlerin yapılıp yapılamayacağını gösterdiğini söyledi (ekrandan, 00:15:00).

İlk örnekte dört düğümlü bir dikdörtgen ve bir köşegen çizildi. Hoca bu grafın bağlantılı olup olmadığını sordu.

**Soru:** Bu graf connectivity özelliği taşıyor mu? **Cevap (bir öğrenci):** Taşıyor, çünkü dört köşe kenarlarla ve ortadaki çizgiyle birbirine bağlı.

Ardından bağlantısız bir yapı çizildi: A-B, A-C ve C-D kenarları olan bir parça ile hiçbir kenara bağlı olmayan bir E düğümü. Bu yapı "not connected" olarak işaretlendi. Hoca bu yapıdan bir ağaç çıkarılabileceğini gösterdi: A kök seçilir, altında B ve C, C'nin altında D bulunur; ama E ayrı durur.

**Soru:** Bu yapıya ne ad veriyoruz? Ağaçlar bir araya geldiğinde neyi oluşturur? **Cevap:** Birden fazla ağaç bir araya geldiğinde ormanı (forest) oluşturur.

Bu grafta bağlantılılık özelliği olmadığı için, birazdan konuşulacak spanning tree'yi oluşturma ihtimali de ortadan kalkar.

Sonra Z biçiminde üç kenarlı bir graf çizildi. Bu graf hiçbir kapalı çevrim oluşturmadığı için **çevrimsizdir (acyclic)**. İlk dikdörtgen örneği ise kapalı çevrimler içerdiği için **çevrimlidir (cyclic, not acyclic)**. Bir grafta kapalı çevrimler varsa o graf doğrudan bir ağaç değildir ve bazı işlemlerde çevrimler sorun çıkarır. Bu yüzden bir grafın bağlantılı ve çevrimsiz olup olmadığını bulmak da yapılması gereken algoritmik işlerden biridir.

## 3. Spanning Tree

Adı üstünde, spanning tree bir ağaçtır. Bu yüzden iki şeyi taşıması gerekir: çevrimsiz olmalı ve bağlantılı olmalıdır (ekrandan, 00:15:00).

Hoca spanning tree'yi, bir grafta bulunan bütün düğümlere tek tek uğranarak oluşturulan yapı olarak tanımladı ve dört düğümlü (A, B, C, D) köşegenli bir graf üzerinde örnekler çizdi. Önce kendisi bir spanning tree çizdi, sonra öğrencilerden başkalarını istedi. Bir öğrenci A-B-C-D sırasını önerdi, başka bir öğrenci farklı bir dolaşma önerdi, hoca da bir tane daha ekledi. Ekranda dört ayrı spanning tree görülür; her biri dört düğümü üç kenarla, çevrim oluşturmadan bağlar.

> **Ek bilgi (derste anlatılmadı):** Spanning tree bir "yol" olmak zorunda değildir; bir düğümden birden fazla dal çıkabilir. Tanımı, grafın bütün düğümlerini içeren ve grafın kenarlarından seçilmiş bir ağaçtır. $V$ düğümlü bir grafın her spanning tree'sinde tam olarak $V-1$ kenar bulunur.

## 4. Minimum Spanning Tree ve Gezgin Satıcı Problemi

Birden fazla spanning tree seçeneği olduğunda aranan, **minimum spanning tree (MST)**'dir: ağırlıklı bir grafta bütün düğümleri en az maliyetle bağlayan spanning tree. Amaç, bütün düğümlere uğrayarak toplam kenar ağırlığını en küçük tutmaktır.

Hoca MST'nin bilgisayar mühendisliğinde çok temel bir problemle ilişkili olduğunu söyledi ve sordu.

**Soru:** Bu temel problem nedir? **Cevap:** Bir öğrenci önce Dijkstra algoritmasını önerdi. Hoca Dijkstra'nın ileride karşılarına çıkacağını ama iki nokta arasındaki en kısa yolu bulduğunu, burada ise bütün noktalara uğrayan bir yapının arandığını söyledi. Başka bir öğrenci gezgin satıcı problemini (traveling salesman problem) söyledi; hoca onayladı.

Gezgin satıcı probleminde bir satıcı, elindeki rota haritasıyla şehirleri en kısa yoldan gezmek ister. Hoca $n$ şehir ve her iki şehir arasında bağlantı olduğunu varsayarak kaba kuvvet (brute force) yaklaşımıyla en fazla kaç deneme gerektiğini sordu. Öğrencilerden $n^n$, $n-1$, $n^{n-2}$ ve $n!$ gibi farklı cevaplar geldi. Hoca bunun bir kombinatorik problem olduğunu, kaba kuvvetle çok sayıda deneme gerektirdiğini ve $n$ büyüdükçe bu tür problemlerin polinom zamanda çözülemez hâle geldiğini söyledi. Sonsuza giden $n$ için yıllar sürecek bir hesaplama bilgisayar mühendisliğinde istenmez ve bunun için çeşitli yöntemler geliştirilir.

> **Ders sonrası not:** Hoca MST'nin gezgin satıcı probleminin çözümü için kullanıldığını söyledi. MST, TSP'nin kendisini çözmez: TSP bütün şehirleri dolaşıp başlangıca dönen bir tur (çevrim) arar, MST ise çevrimsiz bir ağaçtır. MST, TSP için yaklaşık çözüm yöntemlerinde bir ara adım olarak kullanılır.

MST bulmak için iki temel algoritma vardır: **Prim** ve **Kruskal**. İkisi de literatürde açgözlü (greedy) algoritma olarak geçer. Olayı ele alış biçimleri biraz farklıdır, bu yüzden karmaşıklıkları da farklıdır.

**Soru:** Bir grafta yalnız bir MST mi vardır, yoksa birden fazla olabilir mi? **Cevap (bir öğrenci):** Toplamı aynı olan iki farklı yol bulunursa iki farklı MST olur. Hoca onayladı: şehirler arasında toplam uzunluğu aynı olan birden fazla rota mümkün olabilir; her zaman olmak zorunda değildir ama bir grafta birden fazla MST bulunabilir. Bunların hepsini bulmak ayrı ve daha karmaşık bir problemdir; teknik olarak bir tanesini bulmak hepsini bulmaktan kolaydır. Prim ve Kruskal bir tanesini bulur.

## 5. Küçük Bir MST Örneği

Hoca dört düğümlü basit bir graf çizdi (ekrandan, 00:35:00). Kenarlar ve ağırlıkları şöyledir:

| Kenar | Ağırlık |
|---|---|
| a-b | 1 |
| a-d | 2 |
| c-d | 3 |
| a-c | 5 |

MST'yi bulmadan önce bütün spanning tree'ler birlikte çıkarıldı. b düğümü yalnız a'ya bağlı olduğu için a-b kenarı her ağaçta bulunmak zorundadır; a, c, d ise bir üçgen oluşturur ve bu üçgenden bir kenar çıkarılarak ağaç elde edilir:

- $T_1$: a-b, a-d, c-d → $w(T_1) = 1 + 2 + 3 = 6$
- $T_2$: a-b, a-c, c-d → $w(T_2) = 1 + 5 + 3 = 9$
- $T_3$: a-b, a-c, a-d → $w(T_3) = 1 + 5 + 2 = 8$

Başka bir spanning tree yoktur. En küçük toplam $T_1$'de olduğu için minimum spanning tree $T_1$'dir. (Toplamlar python ile kontrol edildi.)

Hoca buradan iki koşul çıkardı. Spanning tree'den söz edebilmek için graf bağlantılı olmalıdır. Sonra çevrimsizliği sordu.

**Soru:** Grafın çevrimsiz olması gerekiyor mu? **Cevap:** Bir öğrenci önce "gerekiyor" dedi, sonra başka bir öğrenci ayrımı yaptı: oluşan spanning tree'nin çevrimsiz olması gerekir, ama üzerinde çalışılan grafın çevrimsiz olması gerekmez. Hoca onayladı.

> **Hocanın vurgusu:** Spanning tree aradığımız grafın çevrimsiz olması gerekmez, ama bağlantılı olması gerekir. Grafa bağlı olmayan tek bir E düğümü olsaydı bu grafta spanning tree ya da MST bulma şansı olmazdı.

**Soru (bir öğrenci):** En sağdaki ağaçta B'den başlayıp A'ya, sonra D'ye gidip geri dönersek o yolu yeniden kullanmış olmuyor muyuz? **Cevap:** Hoca bunun sık sorulan bir soru olduğunu söyledi. Burada tek bir kişinin gidip döndüğü varsayılmaz; başlangıç noktasından her noktaya hizmet, örneğin birden fazla kamyon gönderildiği düşünülmelidir. Amaç, bu kamyonların toplamda en az benzini harcayarak bütün noktalara ulaşmasıdır, yani graftaki en kısa bağlantılı yapıyı bulmaktır. Gidip gelmenin olduğu bir senaryo söz konusu değildir.

## 6. Kruskal Algoritması

Hoca normalde önce Prim'i anlattığını, ama Prim'in tasarımı biraz daha zor olduğu için bu sefer daha basit olan Kruskal ile başlayacağını söyledi.

Kruskal algoritması elindeki kenar bilgilerini küçükten büyüğe sıralayarak işe başlar. Örnek için altı düğümlü daha büyük bir graf çizildi (ekrandan, 00:35:00). Kenarlar sıralanmış hâliyle şöyledir:

| Sıra | Kenar | Ağırlık |
|---|---|---|
| 1 | bc | 1 |
| 2 | ef | 2 |
| 3 | ab | 3 |
| 4 | bf | 4 |
| 5 | cf | 4 |
| 6 | af | 5 |
| 7 | df | 5 |
| 8 | ae | 6 |
| 9 | cd | 6 |
| 10 | de | 8 |

Toplam $E = 10$ kenar ve $V = 6$ düğüm vardır. Eşit ağırlıklı kenarlar alfabetik sırayla yazıldı.

**Soru:** Kenarlar sıralandıktan sonra MST'yi bulmak için ne yapmak gerekir? **Cevap (bir öğrenci):** En küçükten başlayarak kenarları seçmek, ama seçilen kenarın bir çevrim oluşturmamasına dikkat etmek.

Hoca bunu şöyle somutlaştırdı: elde boş bir küme vardır ve her turda o andaki en iyi seçenek, yani en kısa kenar kümeye eklenir.

1. bc (1) eklenir.
2. ef (2) eklenir. Kümede bc ve ef var.
3. ab (3) eklenir.
4. bf (4) eklenir. Artık a, b, c, e, f birbirine bağlıdır.
5. cf (4) sıradadır. Bu kenar eklenirse b-c-f arasında kapalı çevrim oluşur, bu yüzden eklenmez.
6. af (5) de a-b-f çevrimini oluşturur, eklenmez.
7. df (5) eklenir; d de bağlanmış olur.

**Soru:** cf'de ne yapacağız ve neden? **Cevap (bir öğrenci):** Eklenen düğümleri bir yerde tutmak gerekir; iki ucu da zaten eklenmiş bir kenar yapıyı döngüsel hâle getirebilir. Hoca kuralı genelleştirdi: kümedeki yapı hiçbir şekilde bir çevrim içermemelidir, bu yüzden her eklemede çevrim oluşup oluşmadığı kontrol edilir.

df eklendikten sonra hoca ae'ye bakılıp bakılmayacağını sordu. Bir öğrenci bütün düğümlerin ziyaret edildiğini söyledi. Bütün düğümlerin ağaca katılmış olması MST'nin oluştuğu anlamına gelir; kalan ae, cd, de kenarlarına bakmaya gerek yoktur. Algoritmanın bitme koşullarından biri budur.

MST'yi oluşturan kenarlar bc, ef, ab, bf ve df'dir. Toplam ağırlık:

$$1 + 2 + 3 + 4 + 5 = 15$$

Ara verdikten sonra hoca adımları özetledi: kenarlar küçükten büyüğe sıralanır; en küçük kenarla, boş bir kümeyle başlanır; her seferinde bir kenar eklenir; ekleme kapalı çevrim oluşturacaksa o kenar alınmaz ve sıradaki aday kenara geçilir; bütün düğümler ziyaret edildiğinde kalan kenarlara bakılmaz.

## 7. Kruskal Algoritmasının C Kodu

Tahtadaki kalemle ilgili bir sorun çıkınca kod bir online derleyicide yazıldı. Önce yapı tanımları ve `main` yazıldı (ekrandan, 01:00:00 ve 01:05:00):

```c
typedef struct edge{
    int u,v,w;
}edge;

typedef struct edgelist{
    edge data[MAX];
    int n;
}EDGELIST;

EDGELIST elist;

int G[MAX][MAX],n;
EDGELIST spanlist;

void kruskal();
void find(int *, int);
void union(int *,int,int);
void sort();
void print();

int main()
{
    int i,j,total_cost;

    printf("Enter the number of vertices");
    scanf("%d",&numberOfVertices);

    printf("Enter the adjacency matrix");

    for(i=0;i<numberOfVertices;i++)
     for(j=0;j<numberOfVertices;j++)
        scanf("%d",&G[i][j]);

    kruskal();
    print();

    return 0;
}
```

`edge` yapısı bir kenarın başlangıç düğümünü (`u`), bitiş düğümünü (`v`) ve ağırlığını (`w`) tutar. `EDGELIST` bir kenar dizisi ve içindeki kenar sayısıdır. `elist` grafın bütün kenarlarını, `spanlist` oluşturulacak spanning tree'nin kenarlarını tutar. `G` komşuluk matrisidir.

Hoca `typedef struct` kullanımının bir sorun çıkarabileceğini söyleyip sordu. Bir öğrencinin cevabı net değildi. Hoca, `typedef` tanımı tamamlanmadan önce o adı kullanma şansının olmadığını belirtti ve bu dil ayrıntısını sonraya bıraktı.

Ardından `kruskal` fonksiyonu yazıldı (ekrandan, 01:35:00 ve 02:00:00):

```c
void kruskal(){

int belongs[MAX],i,j,cno1,cno2;
elist.n=0;

for(i=1;i<numberOfVertices;i++)
    for(j=0;j<i;j++){
        if(G[i][j]!=0){
            elist.data[elist.n].u = i;
            elist.data[elist.n].v = j;
            elist.data[elist.n].w = G[i][j];
            elist.n++;
        }
    }

sort();

for(i=0;i<n;i++)
    belongs[i] = i;

spanlist.n = 0;

//for(i=0;i<elist.n;i++){
  i=0;
  while((i<elist.n)&&(spanlist.n<numberOfVertices)){
    cno1 = find(belongs,elist.data[i].u);
    cno2 = find(belongs,elist.data[i].v);

    if (cno1!=cno2){
        spanlist.data[spanlist.n]=elist.data[i];
        spanlist.n++;
        union(belongs,cno1,cno2);
    }
    i++;
}
}
```

Kodun parçaları derste şöyle açıklandı:

- **Kenar listesinin kurulması:** Matriste sıfırdan farklı bir göz, iki düğüm arasında bağlantı olduğunu gösterir. Bir öğrenci bunu doğru söyledi. Bağlantı varsa başlangıç düğümü, bitiş düğümü ve ağırlık `elist`'e eklenir ve `elist.n` bir artırılır. Ağırlık bilgisi sıralama için gereklidir. Hoca iki `for` döngüsünden birinin 1'den, diğerinin 0'dan başladığını gösterip yorum istedi; cevap gelmedi ve konu sonraya bırakıldı.
- **Sıralama:** `sort()` kenar listesini ağırlığa göre sıralar. Gövdesi derste yazılmadı; hoca bunu öğrencilerin ekleyebileceğini söyledi.
- **Başlangıç kümeleri:** Her düğüm başta kendi başına bir kümedir; `belongs[i] = i` ile her düğüme kendi numarası verilir (sıfırıncı düğüm 0, birinci düğüm 1, ...). Farklı numaralar, düğümlerin henüz birbirine bağlı olmadığını gösterir. `spanlist.n = 0` ile ağaç kümesi boşaltılır.
- **Ana döngü:** Sıradaki kenarın iki ucu `find`'a gönderilir. `find` iki düğümün küme numaralarını (`cno1`, `cno2`) döndürür. Numaralar farklıysa iki uç farklı kümelerdedir, kenar çevrim oluşturmaz: kenar `spanlist`'e eklenir, `spanlist.n` artırılır ve `union` ile iki küme birleştirilir. Numaralar aynıysa kenar çevrim oluşturur ve hiçbir şey yapılmaz.

> **Ek bilgi (derste anlatılmadı):** Döngülerin `i` 1'den, `j` 0'dan `i`'ye kadar gitmesi matrisin yalnız alt üçgenini (köşegenin altını) tarar. Yönsüz grafta matris simetrik olduğu için her kenar matriste iki kez bulunur; alt üçgeni taramak her kenarı listeye bir kez ekler, köşegen de (düğümün kendisine kenar) atlanır.

`union` ve `find` şöyle yazıldı (ekrandan, 01:35:00):

```c
void union(int belongs[],int c1, int c2){
    int i;

    for(i=0;i<n;i++)
        if(belongs[i]==c2)
            belongs[i]=c1;

}

int find(int belongs[],int vertexno){
    return(belongs[vertexno]);
}
```

`union`, `belongs` dizisinde daha önce `c2` etiketini taşıyan bütün düğümleri `c1` yapar. Böylece iki küme tek bir küme olur ve bundan sonra bu kümeden iki düğümü bağlayan bir kenar çevrim oluşturacağı için reddedilir. `find` yalnız düğümün `belongs` dizisindeki değerini döndürür.

Hoca kodu, Kruskal örneğindeki graf üzerinde öğrencilerle birlikte izledi. Düğümler a = 0, b = 1, c = 2, d = 3, e = 4, f = 5 diye numaralandı. Aşağıdaki tablo derste anlatıldığı biçimiyledir (birleşen kümede küçük harfli ucun etiketi kalır):

| Kenar | `find` sonuçları | Karar | Sonra `belongs` (a b c d e f) |
|---|---|---|---|
| başlangıç | | | 0 1 2 3 4 5 |
| bc | 1, 2 | farklı, eklenir | 0 1 1 3 4 5 |
| ef | 4, 5 | farklı, eklenir | 0 1 1 3 4 4 |
| ab | 0, 1 | farklı, eklenir | 0 0 0 3 4 4 |
| bf | 0, 4 | farklı, eklenir | 0 0 0 3 0 0 |
| cf | 0, 0 | aynı, atlanır | 0 0 0 3 0 0 |
| af | 0, 0 | aynı, atlanır | 0 0 0 3 0 0 |
| df | 3, 0 | farklı, eklenir | 3 3 3 3 3 3 |

Bir öğrenci ab'den sonra a, b, c'nin 0 olacağını, başka bir öğrenci bf'den sonra a, b, c, e, f'nin hepsinin 0 olacağını doğru söyledi. df'den sonra bütün düğümler aynı değere (3) sahip olur.

> **Ders sonrası not:** Koddaki `union(belongs, cno1, cno2)` çağrısı `cno2` etiketlerini `cno1` yapar ve kenar listesi alt üçgenden kurulduğu için `u` her zaman büyük numaralı uçtur (`u = i > v = j`). Bu yüzden kod çalıştırıldığında etiketler tablodakinden farklı çıkar: bc'den sonra (a..f) 0 2 2 3 4 5, ef'den sonra 0 2 2 3 5 5, ab'den sonra 2 2 2 3 5 5, bf'den sonra 5 5 5 3 5 5, df'den sonra hepsi 5 olur (ajan tarafından derlenip izlendi). Hangi etiketin kalacağı sonucu değiştirmez; kenar kararları (bc, ef, ab, bf, df eklenir; cf, af atlanır) iki durumda da aynıdır. Önemli olan, bir kümenin bütün düğümlerinin aynı etiketi taşımasıdır.

**Kodun eksik yönü.** Hoca yazılan kodun konuşulan algoritmadan farkını sordu. Bir öğrenci kodun durması gereken yerde durmadığını söyledi. Asıl sorun, ilk sürümde (`for(i=0;i<elist.n;i++)`) bütün düğümler bağlandıktan sonra da ae, cd, de gibi kalan bütün kenarlara bakmaya devam etmesidir. Yapılması gereken, bütün düğümler spanning tree'ye eklendiğinde döngüyü bitirmektir.

Bir öğrenci `while` döngüsü önerdi. Koşulun ne olacağı tartışıldı. Hoca ağaca kaç kenar eklenmesi gerektiğini sordu; bir öğrenci düğüm sayısından küçük olduğu sürece devam edilmesini, başka bir öğrenci altı düğüm için beş kenar gerektiğini, bu yüzden "eksi bir" olması gerektiğini söyledi. Hoca `spanlist.n`'in 0'dan başladığını hesaba katarak `spanlist.n < numberOfVertices` koşulunun yeterli olduğu sonucuna vardı ve döngüyü yukarıdaki gibi `while((i<elist.n)&&(spanlist.n<numberOfVertices))` olarak yazdı; `i` döngüden önce 0 yapıldı ve döngü sonunda artırıldı.

> **Ders sonrası not:** Hoca `spanlist.n < numberOfVertices` koşulunun doğru olduğunu söyledi; doğrusu `spanlist.n < numberOfVertices-1`'dir. $V$ düğümlü spanning tree $V-1$ kenar içerir. Beşinci kenar eklendikten sonra `spanlist.n` 5 olur (derste söylendiği gibi 6 değil); $5 < 6$ olduğu için döngü altıncı bir kenar aramaya devam eder. Altıncı kenar her zaman çevrim oluşturduğu için hiçbir zaman eklenmez ve döngü yalnız `i<elist.n` koşuluyla, yani bütün kenarları gezerek biter. Sonuç yine doğru MST'dir ama erken durma sağlanmaz. Ders örneğinde `numberOfVertices` koşulu 10 kenarın hepsini, `numberOfVertices-1` koşulu ise yalnız 7 kenarı inceledi (ajan tarafından derlenip denendi). Öğrencinin "eksi bir" önerisi doğruydu.

Son olarak `print` fonksiyonu yazıldı (ekrandan, 02:20:00):

```c
void print(){
    int i,cost=0;

    for(i=0;i<spanlist.n;i++){
        printf("%d %d %d",spanlist.data[i].u,spanlist.data[i].v,spanlist.data[i].w);
        cost+=spanlist.data[i].w;
    }

    printf("Cost of MST:%d",cost);
}
```

`spanlist`'teki her kenarın iki ucu ve ağırlığı yazdırılır, ağırlıklar toplanarak MST'nin maliyeti bulunur.

> **Ders sonrası not:** Ekrandaki kod bu hâliyle derlenmez. `union` C'de ayrılmış bir anahtar kelimedir (birlik/union tipi için), fonksiyon adı olarak kullanılamaz; adı örneğin `unionSet` yapılmalıdır. Ayrıca prototip `void find(int *, int);`, tanım ise `int find(...)` biçimindedir; ikisi aynı dönüş tipine sahip olmalıdır. `numberOfVertices` global tanımı ekranda görünmüyor, `belongs` ve `union` döngüleri ise `n` kullanıyor; iki değişkenin aynı değeri taşıması gerekir. Bu düzeltmelerle ve basit bir `sort` eklenerek kod ders örneğinde 15 maliyetli MST'yi verdi (ajan tarafından derlenip denendi; derste çalıştırılmadı).

## 8. Ayrık Kümeler ve Union-Find

İkinci aradan sonra hoca konunun anlaşılması için Kruskal'daki kritik kavramı yeniden, çizim üzerinden anlattı: **ayrık kümeler (disjoint subsets) ve union-find algoritması** (ekrandan, 01:55:00).

**a) örneği:** Birbirine bağlı düğümler aynı alt kümededir; `belongs` dizisindeki değerlerinin hepsi 1'dir. O anda u ve v uçlu bir kenar verilirse ve u ile v aynı alt kümedeyse, bu kenar bir çevrim oluşturur ve alınmaz. Çevrimin analitik olarak anlaşılma yolu, kenarın iki ucunun aynı alt küme değerine sahip olmasıdır; kodda kontrol edilen `cno1 != cno2` koşulu budur.

**b) örneği:** İki ayrı alt küme vardır: birinin bütün düğümleri 1, diğerininki 2 değerlidir ve birbirlerinden bağımsızdırlar. u birinci kümede, v ikinci kümedeyse u-v kenarı verildiğinde değerleri farklı olduğu için çevrim oluşma ihtimali yoktur; kenar spanning tree'ye eklenir. Ardından ya 1'ler 2 ya da 2'ler 1 olacak biçimde güncellenir ve hepsi tek bir alt kümede bulunur.

**belongs örneği:** A, B, C, D, E, U, V düğümleri başta 0, 1, 2, 3, 4, 5, 6 değerlerine sahiptir; her biri bağımsız bir noktadır. A ile B birleşince ikisi aynı değeri alır (1-1). U ile V birleşince bir başka küme oluşur (6-6). Sonra B-U kenarı gelirse bütün bu düğümler ya 6 ya da 1 olarak güncellenir ve artık aynı alt kümede oldukları `belongs` dizisinde saklanır.

Hoca, kaçırdığını söyleyen bir öğrenci için mantığı kısaca tekrarladı: aynı alt kümedeki iki düğümü bağlayan kenar görsel olarak da analitik olarak da çevrim oluşturur ve eklenemez; farklı alt kümelerdeki iki düğümü bağlayan kenar eklenir ve iki küme birleştirilir.

## 9. Kruskal Algoritmasının Karmaşıklığı

Hoca kod ekranını yeniden açarak hangi fonksiyonun karmaşıklığı belirlediğini sordu.

- **Soru:** `union`'ın karmaşıklığı nedir? **Cevap (bir öğrenci):** Tek bir `for` döngüsü olduğu için $O(n)$.
- **Soru:** `find`'ın karmaşıklığı nedir? **Cevap (bir öğrenci):** Doğrudan bir indisteki değeri döndürdüğü için $O(1)$.
- **Soru:** `while` döngüsü kaç kez döner, buradaki $n$ neye karşılık gelir? **Cevap (bir öğrenci):** Kenar sayısına. Hoca kenar sayısının $E$ ile gösterildiğini hatırlattı; döngü en fazla $E$ kez döner.
- **Soru:** Bunlardan daha yüksek karmaşıklıkta bir iş var mı? **Cevap:** Var, sıralama. Bir öğrenci quicksort gibi bir sıralama için $n \log n$ dedi; hoca en iyi ihtimalle $n \log n$ olduğunu onayladı ve burada $n$ yerine kenar sayısının geleceğini belirtti.

Hoca sonucu tahtaya yazdı: Kruskal algoritmasının karmaşıklığını belirleyen adım sıralamadır ve karmaşıklık $O(E \log V)$ olarak geçer.

> **Ek bilgi (derste anlatılmadı):** Kenarları sıralamak $O(E \log E)$ sürer. Basit bir grafta $E \le V^2$ olduğundan $\log E \le 2 \log V$ olur; bu yüzden $O(E \log E)$ ile $O(E \log V)$ aynı sınıftır. Bu sınır, verimli bir union-find yapısıyla elde edilir. Derste yazılan matris tabanlı kodda kenar listesini kurmak $O(V^2)$, her `union` $O(V)$ sürdüğü için birleştirmeler toplamda $O(V^2)$ tutar.

Kruskal genelde seyrek graflar için önerilir: daha basit bir yapısı vardır ve seyrek graflarda karmaşıklık kritik değildir. Yoğun graflarda Kruskal'ın karmaşıklığı Prim'e göre daha yüksek olduğu için Prim tercih edilir.

## 10. Prim Algoritması

Hoca aynı altı düğümlü grafı yeniden çizdi (ekrandan, 02:05:00). Kruskal bütün kenarları sıralayıp her seferinde en küçük kenardan başlıyordu. Prim'de ise başlamak için herhangi bir düğüm seçilir; tasarımda istenen düğümden başlanabilir.

A seçildi. **Soru:** A'yı seçtikten sonra hangi kenar üzerinden ilerlenir? **Cevap (bir öğrenci):** A'nın bağlı olduğu kenarlara bakılır, en küçüğü seçilir. A, B'ye 3, F'ye 5, E'ye 6 ile bağlıdır; en küçüğü AB'dir.

**Soru:** Sonraki adımda ne yapılır? **Cevap (bir öğrenci):** Gidilen düğümün ve A'nın bağlı olduğu kenarlara birlikte bakılır, en küçüğü seçilir. Hoca bunun kritik nokta olduğunu söyledi: her düğüm eklendikten sonra, seçilmiş kümedeki düğümlerden henüz seçilmemiş düğümlere giden bağlantılara bakılır ve en küçüğü seçilir.

Adımlar (ekrandan, 02:15:00):

1. Seçilmiş küme {A}. Adaylar AB 3, AF 5, AE 6. AB eklenir.
2. Seçilmiş küme {A, B}, seçilmemiş küme {C, D, E, F}. Adaylar BC 1, BF 4, AF 5, AE 6. BC eklenir.
3. Seçilmiş küme {A, B, C}, seçilmemiş küme {D, E, F}. Adaylar BF 4, CF 4, AF 5, AE 6, CD 6. Bir öğrenci BF'yi önerdi; hoca CF'nin de aynı değerde bir aday olduğunu gösterdi. Kruskal'dan farklı olarak eşit seçenekler arasında istenen sırayla seçim yapılabilir. BF seçildi.
4. Seçilmiş küme {A, B, C, F}, seçilmemiş küme {D, E}. Adaylar FE 2, FD 5, CD 6, AE 6. Hoca bu sırada E-F kenarının ağırlığının 2 olduğunu yazmayı unuttuğunu fark edip ekledi. FE eklenir.
5. Yalnız D kalır. D, C'ye 6, F'ye 5, E'ye 8 uzaklıktadır. FD eklenir.

Seçilen kenarlar AB 3, BC 1, BF 4, FE 2, FD 5'tir:

$$3 + 1 + 4 + 2 + 5 = 15$$

Kruskal ile aynı toplam, yani yine 15 maliyetli bir MST bulunur.

**Soru (bir öğrenci):** F'ye bağlanırken B ve C eşit uzaklıktaydı ve B seçildi. B, A'ya daha yakın olduğu için daha mantıklı bir seçim gibi duruyor; C seçilseydi sonuç değişir miydi? **Cevap:** Hoca F'yi C'ye bağlayarak ikinci bir ağaç çizdi: AB 3, BC 1, CF 4, FD 5, FE 2. Toplam $3 + 1 + 4 + 5 + 2 = 15$; sonuç değişmedi. Hoca bunun, bir grafta birden fazla MST olabileceğine güzel bir örnek olduğunu söyledi. Bir noktaya gidip diğer noktaya gitmek için geri dönmenin hesaba katıldığı bir senaryo değil, her yere ayrı bir araç gönderildiği ve toplam harcanan benzinin önemli olduğu bir senaryo konuşulmaktadır; git-gel konusu ayrıca tartışılabilir.

Hoca ayrıca başka bir düğümden başlanabileceğini gösterdi. E'den başlansaydı E'nin kenarları 2 (F), 6 (A), 8 (D) olduğu için önce EF seçilirdi. Sonra seçilmemiş düğümlere uzaklıklar E için A'ya 6, D'ye 8; F için A'ya 5, B'ye 4, C'ye 4, D'ye 5 olur; en küçük aday BF ya da CF olurdu. Başka bir düğümden başlansa da benzer bir mantıkla en kısa yapı hesaplanır.

> **Ders sonrası not:** Hoca Prim algoritmasının Dijkstra algoritmasından türediğini söyledi. Büyük olasılıkla tarih sırası terstir: Prim algoritması 1957'de yayımlandı (daha önce 1930'da Jarník tarafından bulunmuştu), Dijkstra'nın en kısa yol algoritması 1959'dadır. İki algoritma benzer bir mantığı paylaşır: seçilmiş kümeden dışarıdaki düğümlere uzaklıklar tutulur ve her adımda en küçüğü seçilir.

## 11. Açgözlü (Greedy) Yaklaşım

Hoca hem Kruskal'da hem Prim'de açgözlü (greedy) tekniğin kullanıldığını söyledi. Açgözlü yaklaşım bilgisayar bilimlerinde önemli yaklaşımlardan biridir ve genelde optimizasyon problemlerinde kullanılır.

**Soru:** En kısa yapıyı bulmak için iki algoritmada da her adımda ne yapıyoruz? **Cevap (bir öğrenci):** Her adımda eldeki seçeneklerden en küçüğünü seçiyoruz. Hoca bunu "eldeki seçeneklerden en iyisini seçiyoruz" diye genelledi.

Açgözlü algoritmada her adımda yereldeki en iyi, en uygun seçenek alınır. O andaki seçenekler arasından en iyisi alınarak adım adım ilerlenir ve sonunda en iyi sonuca ulaşılması hedeflenir. Açgözlü yaklaşım birçok optimizasyon probleminde global optimumun bulunmasını sağlar, ama her problemde değil. MST probleminde bu yaklaşım avantaj sağlar. Bir seçim yapıldıktan sonra hiçbir zaman geriye dönüp "yeni eklenen kenardan sonra başka bir seçenek mi almalıydık" diye bakılmaz; seçilen seçenek bırakılır ve bir sonraki adımda eldeki seçeneklerin en iyisi seçilir.

Hoca açgözlü tekniğin özelliklerini İngilizce terimlerle not ettirdi (derste sözlü ve tahtada, 02:16:34):

1. **Feasible (uygulanabilir):** Seçilen seçenek problemin kısıtlarını (constraints) sağlamalıdır. Kısıtları sağladığı sürece seçilebilir.
2. **Locally optimal (yerel olarak en iyi):** O adımdaki bütün uygulanabilir seçenekler arasından en iyi yerel seçimdir ("the best local choice among all feasible choices available on that step").
3. **Irrevocable (geri alınamaz):** Bir kez karar verildikten sonra ilerleyen adımlarda bu karar üzerinde değişiklik yapılmaz. (Hoca önce "irrecoverable" dedi, sonra "irrevocable" diye düzeltti.)

<!-- BELİRSİZ: Tahtadaki greedy notlarının tam yazımı karelerde görünmüyor; ifade altyazıdan kuruldu. -->

## 12. Prim Algoritmasının C Kodu

Hoca girdi okuma kısımlarını yeniden yazmadı; `main`'de `total_cost=prims();` ile Prim fonksiyonunun döndürdüğü değerin toplam maliyete atanacağını ve ilgili değerlerin yazdırılacağını belirtti. Asıl önemli olan `prims` fonksiyonudur (ekrandan, 02:30:00, 02:35:00 ve 02:40:00):

```c
#define infinity 9999
int prims(){

    int cost[MAX][MAX];
    int u,v,min_distance,distance[MAX], from[MAX];
    int visited[MAX],numberOfEdges,i,min_cost,j;

      for(i=0;i<n;i++)
          for(j=0;j<n;j++){
              if(G[i][j]==0)
                  cost[i][j]=infinity;
              else {
                  cost[i][j]=G[i][j];
              }
                  spanning[i][j]=0;
          }
    distance[0] = 0;
    visited[0] = 1;

    for(i=1;i<n;i++){
        distance[i]=cost[0][i];
        from[i]=0;
        visited[i]=0;
    }

    min_cost=0;
    numberOfEdges=n-1;

    while(numberOfEdges>0){

        min_distance = infinity;
        for(i=1;i<n;i++){
          if((visited[i]==0)&&(distance[i]<min_distance)){
              v=i;
              min_distance = distance[i];
          }
        }

        u = from[v];

        spanning[u][v] = distance[v];
        spanning[v][u] = distance[v];

        numberOfEdges--;

        visited[v] = 1;

        for(i=1;i<n;i++)
            if((visited[i]==0)&&(cost[i][v]<distance[i])){
                distance[i]=cost[i][v];
                from[i]=v;
            }

        min_cost = min_cost + cost[u][v];
    }

    return min_cost;

}
```

Değişkenlerin görevleri:

- `cost`: Geçici maliyet matrisi. `G[i][j]` sıfırsa (bağlantı yoksa) çok büyük bir değer, `infinity = 9999` atanır; böylece o seçeneğin eklenmesi engellenir. Bağlantı varsa kenar ağırlığı yazılır.
- `spanning`: Oluşturulan ağacın komşuluk matrisi. Ağaç doğrudan matris olarak kurulur.
- `distance[i]`: Seçilmemiş `i` düğümünün o andaki seçilmiş kümeye en kısa uzaklığı.
- `from[i]`: Bu en kısa uzaklığın hangi seçilmiş düğümden geldiği.
- `visited[i]`: Düğüm seçilmiş kümeye girdiyse 1, girmediyse 0.
- `numberOfEdges`: Eklenecek kenar sayısı; kenar sayısından değil, düğüm sayısından bir eksik olmalıdır, yani $n-1$.

Hoca ilk yazımda `spanning[i][j]=0` satırını `else` kolunun içine koymuştu (ekrandan, 02:35:00). Anlatım sırasında bunun doğru olmadığını söyledi ve satırı `if-else`'in dışına aldı: spanning tree matrisinin bütün gözleri, döngü gezilirken tek tek sıfırlanmalıdır (ekrandan, 02:40:00). Yukarıdaki kod düzeltilmiş hâlidir.

Algoritmanın akışı derste şöyle izlendi:

1. **Başlangıç:** İlk düğüm (0, örnekte A) seçilmiş sayılır: `visited[0] = 1`, `distance[0] = 0`. Diğer bütün düğümler için `distance[i] = cost[0][i]`, `from[i] = 0`, `visited[i] = 0` yapılır. Örnekte A'nın B'ye 3, F'ye 5, E'ye 6 uzaklıkta olduğu `distance`'a kaydedilir; bağlantısı olmayanlar 9999 kalır.
2. **En yakın düğümü bulma:** Her turda `min_distance` 9999'dan başlar. Ziyaret edilmemiş ve `distance`'ı `min_distance`'tan küçük olan her düğümde `v` ve `min_distance` güncellenir. Örnekte ilk turda B'nin uzaklığı 3 < 9999 olduğu için `v` = B, `min_distance` = 3 olur; diğer düğümler bundan küçük olmadığı için değişmez.
3. **Kenarı ekleme:** `u = from[v]` ile kenarın diğer ucu bulunur (örnekte A). `spanning[u][v]` ve matris simetrik olduğu için `spanning[v][u]` uzaklıkla doldurulur. `numberOfEdges` bir azaltılır, `visited[v] = 1` yapılır. Hoca A'yı 0, B'yi 1 kabul edince B'nin 1. göz olarak ziyaret edildiğini söyledi.
4. **Uzaklıkları güncelleme:** Hocanın "esas kritik olan" dediği adım. Ziyaret edilmemiş her `i` için yeni eklenen `v`'ye olan uzaklık (`cost[i][v]`) mevcut `distance[i]`'den küçükse `distance[i]` güncellenir ve `from[i] = v` yapılır; yani "bu düğüme en kısa yoldan şu düğümden gelebiliyorum" bilgisi kaydedilir. Örnekte A'nın kalan bağlantıları 5 ve 6, B'nin bağlantıları 1 (C) ve 4 (F) olduğu için C'nin uzaklığı 1'e iner ve bir sonraki turda C, B üzerinden seçilir.
5. **Maliyet:** Her turda eklenen kenarın ağırlığı `min_cost`'a eklenir ve döngü bitince döndürülür.

Hoca son olarak Prim'de iki küme olduğunu hatırlattı: seçilenler ve henüz seçilmemiş olanlar. Seçilenler kümesi bir düğümle başlar; her yeni düğümden sonra seçilmişlerin diğerlerine olan uzaklıkları kontrol edilir, daha küçük bir uzaklık varsa `from[i]` ve `distance[i]`'ye kaydedilir. Örnekte önce A-B, sonra B-C, sonra B-F, sonra F-E ve en son F-D eklenerek ağaç tamamlanır. (Bu kod, ders örneğinde ajan tarafından derlenip çalıştırıldı; kenarlar aynı sırayla eklendi ve toplam 15 bulundu.)

> **Hocanın vurgusu:** Prim algoritması Kruskal'a göre hem anlaşılması hem uygulanması daha zor bir algoritmadır; takılınan noktalar bir sonraki dersin başında sorulabilir.

> **Ek bilgi (derste anlatılmadı):** Bu matris tabanlı Prim uygulamasında dış `while` döngüsü $V-1$ kez, içindeki iki `for` döngüsü $V$ kez döner; toplam karmaşıklık $O(V^2)$'dir ve kenar sayısına bağlı değildir. Bu yüzden kenar sayısının $V^2$'ye yaklaştığı yoğun graflarda $O(E \log V)$'den daha iyidir; derste yoğun graflar için Prim'in önerilmesinin nedeni budur.

## Örnek Sorular

**Soru 1** (ekrandan, 00:15:00): Köşegenli dört düğümlü dikdörtgen graf connectivity özelliği taşıyor mu? Çevrimsiz mi?

> **Çözüm:** Bütün düğümler kenarlarla birbirine bağlı olduğu için graf bağlantılıdır. Kapalı çevrimler içerdiği için çevrimsiz değildir (cyclic).

**Soru 2** (derste sözlü, 00:09:08): Birden fazla ağacın bir araya gelmesiyle oluşan yapıya ne ad verilir?

> **Çözüm:** Orman (forest). Bağlantısız olduğu için böyle bir grafın spanning tree'si yoktur.

**Soru 3** (derste sözlü, 00:17:43): $n$ şehrin her ikisi arasında bağlantı olduğunda gezgin satıcı problemi kaba kuvvetle en fazla kaç deneme gerektirir?

> **Çözüm:** Derste kesin bir sayı verilmedi; öğrencilerden $n^n$, $n!$, $2^n$ gibi cevaplar geldi ve hoca bunun polinom zamanda çözülemeyen bir kombinatorik problem olduğunu söyledi.
>
> **Çözüm (derste verilmedi):** Başlangıç şehri sabitlenirse kalan $n-1$ şehrin sıralaması $(n-1)!$ farklı tur verir; yönsüz grafta bir tur iki yönde aynı olduğu için farklı tur sayısı $(n-1)!/2$'dir. Bu, $O(n!)$ mertebesindedir.

**Soru 4** (derste sözlü, 00:21:07): Bir grafta tek bir MST mi vardır, birden fazla olabilir mi?

> **Çözüm:** Birden fazla olabilir. Derste Prim örneğinde BF ya da CF seçilerek iki farklı MST elde edildi, ikisinin de toplamı 15'tir.

**Soru 5** (ekrandan, 00:35:00): Kenarları a-b 1, a-c 5, a-d 2, c-d 3 olan grafın bütün spanning tree'lerini ve MST'sini bulun.

> **Çözüm:** a-b her ağaçta bulunur; a-c-d üçgeninden bir kenar çıkarılır. $T_1$ = {a-b, a-d, c-d}, $w = 6$; $T_2$ = {a-b, a-c, c-d}, $w = 9$; $T_3$ = {a-b, a-c, a-d}, $w = 8$. MST $T_1$'dir, ağırlığı 6.

**Soru 6** (derste sözlü, 00:26:17): Spanning tree aranan grafın çevrimsiz olması gerekir mi?

> **Çözüm:** Gerekmez. Oluşan spanning tree çevrimsizdir; üzerinde arama yapılan grafın ise bağlantılı olması yeterlidir.

**Soru 7** (ekrandan, 00:35:00): Kenarları ab 3, bc 1, cd 6, de 8, ae 6, bf 4, cf 4, af 5, df 5, ef 2 olan grafın MST'sini Kruskal algoritmasıyla bulun.

> **Çözüm:** Sıralı kenarlar: bc 1, ef 2, ab 3, bf 4, cf 4, af 5, df 5, ae 6, cd 6, de 8. bc, ef, ab, bf eklenir; cf ve af çevrim oluşturduğu için atlanır; df eklenir. 5 kenar eklendiği için ($V-1 = 5$) durulur. MST = {bc, ef, ab, bf, df}, toplam $1+2+3+4+5 = 15$.

**Soru 8** (derste sözlü, 01:12:41): Kruskal kodunda bir kenarın iki ucu için `find` aynı değeri döndürürse ne yapılır, farklı değer döndürürse ne yapılır?

> **Çözüm:** Aynı değer, iki ucun aynı kümede olduğunu gösterir; kenar çevrim oluşturur ve eklenmez. Farklı değerde kenar `spanlist`'e eklenir, `spanlist.n` artırılır ve `union` ile iki küme birleştirilir.

**Soru 9** (derste sözlü, 01:22:14): bc ve ef eklendikten sonra `belongs` = (a 0, b 1, c 1, d 3, e 4, f 4) iken ab ve ardından bf eklenince `belongs` ne olur?

> **Çözüm:** Derste ab'den sonra a, b, c'nin aynı değeri (0) alacağı, bf'den sonra a, b, c, e, f'nin hepsinin 0 olacağı söylendi. df eklenince bütün düğümler aynı değeri alır (derste 3).

**Soru 10** (derste sözlü, 01:25:10): Yazılan Kruskal kodunun konuşulan algoritmadan eksik yönü nedir, nasıl düzeltilir?

> **Çözüm:** Bütün düğümler bağlandıktan sonra da kalan kenarlara bakmaya devam eder. Döngü, ağaçta $V-1$ kenar olunca durmalıdır: `while((i<elist.n)&&(spanlist.n<numberOfVertices-1))`. (Derste koşul `spanlist.n<numberOfVertices` olarak yazıldı; bu koşulla erken durma sağlanmaz, bkz. Bölüm 7'deki Ders sonrası not.)

**Soru 11** (derste sözlü, 01:54:13): Kruskal algoritmasının zaman karmaşıklığını belirleyen adım hangisidir?

> **Çözüm:** `union` $O(n)$, `find` $O(1)$, kenar döngüsü $O(E)$'dir; baskın adım kenarların sıralanmasıdır. Karmaşıklık $O(E \log V)$.

**Soru 12** (ekrandan, 02:15:00): Aynı grafın MST'sini A'dan başlayarak Prim algoritmasıyla bulun. BF yerine CF seçilirse sonuç değişir mi?

> **Çözüm:** AB 3, BC 1, BF 4 (CF 4 de aday), FE 2, FD 5; toplam 15. CF seçilirse ağaç AB 3, BC 1, CF 4, FD 5, FE 2 olur; toplam yine 15. Ağaç değişir, toplam değişmez.

**Soru 13** (derste sözlü, 02:13:57): Kruskal ve Prim'de her adımda ne yapılır? Açgözlü yaklaşımın özellikleri nelerdir?

> **Çözüm:** Her adımda eldeki seçeneklerin en iyisi (en küçük kenar) seçilir. Özellikler: feasible (kısıtları sağlar), locally optimal (o adımdaki uygulanabilir seçeneklerin en iyisi), irrevocable (verilen karar geri alınmaz).

## Dersin Toparlaması

Bu derste graflarda bağlantılılık ve çevrimsizlik kavramlarından yola çıkılarak spanning tree ve minimum spanning tree tanımlandı. Spanning tree aranan grafın bağlantılı olması gerektiği, ama çevrimsiz olmasının gerekmediği vurgulandı; bir grafta birden fazla MST olabileceği hem küçük örnekte hem Prim örneğinde gösterildi. Kruskal algoritması kenarları sıralayıp çevrim oluşturmayan en küçük kenarları ekleyerek, Prim algoritması ise bir düğümden başlayıp seçilmiş kümeden dışarı giden en küçük kenarı ekleyerek aynı 15 maliyetli sonuca ulaştı. Kruskal'ın çevrim kontrolü `belongs` dizisi, `find` ve `union` ile kurulan ayrık küme yapısıyla yapıldı; karmaşıklığını sıralama belirlediği için $O(E \log V)$ olduğu ve seyrek graflara uygun olduğu, Prim'in ise yoğun graflar için tercih edildiği söylendi. İki algoritma da açgözlü yaklaşımın (feasible, locally optimal, irrevocable) örnekleridir.

Hoca bir sonraki derste önce Prim algoritmasında anlaşılmayan noktaların konuşulacağını, ardından büyük olasılıkla Dijkstra algoritmasına geçileceğini söyledi. Dersin geri kalanında böl ve yönet (divide and conquer) algoritmaları, string algoritmaları ve sıralama algoritmalarının karşılaştırılması konularından uygun bir seçim yapılacağı belirtildi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
