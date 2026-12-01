# Ders 14 Genişletilmiş Notu: M-ary Ağaç ile Dizin Yapısı (First Child / Sibling Gösterimi)

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Problem: Dizin Yapısını Ağaçla Modellemek
- 2. Dizin Komutları
- 3. M-ary Tree
- 4. First Child / Sibling Gösterimi
- 5. Tahtadaki Örnek: Komutlarla Ağaç Kurmak
- 6. Silme, Listeleme ve Sayma Ayrıntıları
- 7. Sorular ve Cevaplar
- Örnek Sorular
- Dersin Toparlaması

## 1. Problem: Dizin Yapısını Ağaçla Modellemek

Bu kısa oturum, ağaç veri yapısının somut bir uygulamasına ayrıldı: bir işletim sistemindeki dizin (directory) hiyerarşisini program içinde kurmak ve bu hiyerarşide gezinmek. Hoca tahtaya önce tanıdık yapıyı çizdi (ekrandan, 00:10:00): en üstte kök dizin `/` (root) vardır. Kökün altında `/home`, `/usr`, `/bin` gibi dizinler bulunur. Bunların altında da, örneğin `/home` altında, `/x`, `/y`, `/z` gibi kullanıcı dizinleri olabilir.

```text
/ (root)
├── /home
│   ├── /x
│   ├── /y
│   └── /z
├── /usr
└── /bin
```

Burada önemli nokta, komutların işletim sistemi seviyesinde çalıştırılmamasıdır. Dizin yaratma, silme ve listeleme işlemleri programın kendi veri yapısı üzerinde yapılır; yani ağaç bellekte kurulur ve komutlar bu ağacı değiştirir.

## 2. Dizin Komutları

Tahtanın sağında programda gerçeklenecek komutlar listelenmiştir (ekrandan, 00:10:00):

- `mkdir <ad>`: bulunulan dizinin altında yeni bir dizin yaratır.
- `chdir <ad>`: bulunulan dizinin altındaki bir dizine geçer.
- `rmdir <ad>`: bulunulan dizinin altındaki bir dizini siler.
- `dir`: bulunulan dizinin altındaki dizinlerin adlarını listeler.
- `count`: bulunulan dizinin altındaki dizinlerin sayısını yazar.

Bu komutlar, dizinler arasında geçiş yapmayı, yeni dizin yaratmayı, dizin silmeyi, bir dizinin altında kaç dizin olduğunu hesaplamayı ve alt dizinleri listelemeyi sağlar.

## 3. M-ary Tree

Dizin yapısında bir dizinin altında istenen sayıda dizin bulunabilir. Bu yüzden her düğümün en fazla iki çocuğu olan ikili ağaç yeterli değildir. Hoca bu yapıya M-ary tree (M dereceli ağaç) dendiğini, bunun ikiden fazla çocuk sahibi olabilen ağaçları temsil ettiğini söyledi. Ağacın en üstünde kök vardır, altında ikiden fazla düğüm, onların altında da daha fazla düğüm olabilir.

Tahtadaki örnek ağaç şöyledir (ekrandan, 00:15:00):

```text
            A
         /  |  \
        B   C   D
     / / | \ \
    E  F G  H  I
```

A'nın üç çocuğu (B, C, D), B'nin beş çocuğu (E, F, G, H, I) vardır. Çocuk sayısı düğümden düğüme değişir.

## 4. First Child / Sibling Gösterimi

### 4.1 Kritik soru

Hoca sınıfa şu soruyu yöneltti: en üstteki kök alttaki düğümlerin her birine tek tek mi bağlanmalı, yoksa başka bir yöntem mi kullanılmalı? Bir öğrenci, düğümlerin çocuk sayısı farklı olabileceği için her düğümde bir işaretçi dizisi (pointer array) tutmayı önerdi. Hoca ise farklı bir kurgu gösterdi.

### 4.2 Düğüm yapısı

Tahtada yazılan yapı şudur (ekrandan, 00:15:00):

```c
struct node {
    struct node *first_child;
    struct node *sibling;
};
```

Her düğüm iki işaretçi tutar. `first_child` düğümün ilk çocuğunu, `sibling` ise aynı ebeveyne bağlı bir sonraki kardeşi gösterir. Ebeveyn yalnız ilk çocuğuna bağlanır; geri kalan çocuklar ilk çocuktan başlayarak birbirine bağlanır. Böylece her seviyedeki kardeşler bir bağlı liste oluşturur.

### 4.3 Örnek ağaçta bağlantılar

Tahtanın sağ alt köşesinde A ağacının bu gösterimle çizimi vardır (ekrandan, 00:15:00):

```text
[A]
 |
[B] -> [C] -> [D]
 |
[E] -> [F] -> [G] -> [H] -> [I]
```

- A'nın ilk çocuğu B'dir. B'nin kardeşi C, C'nin kardeşi D'dir. B'nin kaç kardeşi varsa yan yana eklenerek saklanır.
- B'nin ilk çocuğu E'dir. E'den başlayarak F, G, H, I kardeş olarak bağlanır.
- C ve D'nin çocuğu olmadığı için `first_child` işaretçileri boştur; D ve I zincirin sonu olduğu için `sibling` işaretçileri boştur.

Hoca kuralı şöyle özetledi: bir ebeveynin ilk çocuğu saklanır; birden fazla çocuk varsa bu çocuklar birbirine bağlanır ve yalnız ilk çocuk ebeveyne bağlı olur. Ders sonuna doğru da kökü bir bağlı listenin başı (head) gibi düşünmenin mümkün olduğunu, kökün altında birden fazla bağlantı bulunduğunu, düğümün ilk çocuğu temsil ettiğini ve bunun yanında kardeş (side) bağlantıları olduğunu tekrar vurguladı.

> **Hocanın vurgusu:** Ekranda yalnız fikir vermek için iki işaretçi gösterildi. Düğüme dizin adı ve ebeveyn gibi ihtiyaç duyulan bilgiler de eklenmeli; ama veri yapısı kurulurken gereksiz veri tutmamaya özen gösterilmeli.

> **Ek bilgi (derste anlatılmadı):** Bu gösterim literatürde "left-child, right-sibling" olarak da geçer ve her genel ağacı ikili ağaç olarak saklamanın standart yoludur: `first_child` sol çocuk, `sibling` sağ çocuk gibi davranır. Avantajı her düğümün sabit boyutlu olmasıdır. Dezavantajı, bir düğümün $k$. çocuğuna erişmek için kardeş listesinde $k$ adım ilerlemek gerekmesidir, yani $O(k)$.

## 5. Tahtadaki Örnek: Komutlarla Ağaç Kurmak

Hoca ağacın komutlarla nasıl büyüdüğünü adım adım gösterdi (ekrandan, 00:20:00). Başlangıçta yalnız kök dizin vardır ve bulunulan konum köktür.

1. `mkdir datastructures`: kökün altında `datastructures` dizini yaratılır. Kökün henüz çocuğu olmadığı için bu düğüm kökün ilk çocuğu (`first_child`) olur.
2. `mkdir algorithmanalysis`: aynı konumda ikinci bir dizin yaratılır. Bu düğüm `datastructures` düğümünün kardeşi (`sibling`) olarak bağlanır. Yeni yaratılan dizinler bu şekilde arka arkaya birbirine eklenerek bir ebeveynin altında saklanır.
3. `chdir datastructures`: bulunulan konum artık `datastructures` dizinidir.
4. `mkdir Queue`, `mkdir Stack`, `mkdir Tree`: üç dizin `datastructures` dizininin altına eklenir. `Queue` ilk çocuk olur, `Stack` ve `Tree` kardeş zincirine eklenir.

Bu adımlar sonunda yapı şöyle olur:

```text
[/]
 |
[datastructures] -> [algorithmanalysis]
 |
[Queue] -> [Stack] -> [Tree]
```

## 6. Silme, Listeleme ve Sayma Ayrıntıları

### 6.1 mkdir ve rmdir için hata durumları

- `mkdir` yapılırken bulunulan dizinde aynı adda bir dizin varsa hata mesajı verilir.
- `rmdir` yapılırken önce gerçekten o adda bir dizin olup olmadığına bakılır; yoksa hata mesajı verilir.

### 6.2 Alt dizini olan bir dizin silinirse

Bir öğrenci, `rmdir` ile alt dizinleri olan bir dizin silinirse ne yapılacağını sordu. Başka bir öğrenci alt dizinlerin de kontrol edilip silinmesi gerektiğini önerdi. Hoca önce gerçek işletim sistemlerindeki davranışı anlattı: silme komutunun farklı parametreleri vardır. Normalde altında klasör bulunan bir dizin silinmek istendiğinde sistem uyarır; ya da belirli bir parametre verilirse hepsi birlikte silinir. Burada uygulamayı karmaşıklaştırmamak için bu parametreler alınmadı.

Hoca sonra kararı netleştirdi ve önceki söylediğini düzeltti: silinmek istenen dizinin altında başka dizinler varsa hata mesajı verilir ve onlar silinmez. Dizinin altında başka dizin yoksa dizin silinir. Böylece uygulama daha basit kalır.

### 6.3 dir ve count

- `dir`: örneğin `datastructures` seviyesindeyken çalıştırılırsa, onun bir alt seviyesindeki dizinlerin adlarını (`Queue`, `Stack`, `Tree`) yazar.
- `count`: aynı seviyede yalnız sayıyı (3) yazar. Bir öğrencinin sorusu üzerine hoca, `count` komutunun seçilen klasörün yalnız ilk seviyedeki alt klasörlerini saydığını, daha alttaki klasörlere inilmediğini belirtti.

### 6.4 Saklanan veri türü

Bir öğrenci düğümlerde karakter mi tamsayı mı tutulacağını sordu. Hoca, `mkdir` ile hep klasör adları kullanıldığını, gerçek bir işletim sistemindeki dizin yapısının modellendiğini, bu yüzden önceki ağaç örneklerindeki gibi sayılar değil adlar (karakter dizileri) saklanacağını söyledi.

## 7. Sorular ve Cevaplar

**Soru:** Bu yapıda ebeveyn bilgisini de tutmamız gerekecek mi?
**Cevap:** Ekranda yalnız fikir vermek için birkaç alan gösterildi; düğümün bütün yapısı yazılmadı. Ad, ebeveyn gibi ihtiyaç duyulan bilgiler tutulmalıdır. Kritik olan, gereksiz veri tutmamaktır.

**Soru:** İstenenden daha gelişmiş özellikler de eklenebilir mi?
**Cevap:** Eklenebilir; önemli olan, kodun kişinin kendisi tarafından yazılmasıdır.

Hoca son olarak, ağacın nasıl oluşturulacağını, bağlı listenin nasıl bağlanacağını, farklı bir yaklaşım ya da daha verimli (efficient) bir çözüm olup olmadığını bu anahtar kavramlar üzerinden araştırmayı önerdi.

## Örnek Sorular

### Soru 1

(derste sözlü, 00:10:22) Değişken sayıda çocuğu olan bir ağaçta (M-ary tree) kök, alttaki çocuklarının her birine tek tek mi bağlanmalı, yoksa başka bir yöntem mi kullanılmalı?

> **Çözüm (derste verilen):** Her düğüm `first_child` ve `sibling` olmak üzere iki işaretçi tutar. Ebeveyn yalnız ilk çocuğa bağlanır, kardeşler ilk çocuktan başlayan bir bağlı listeyle birbirine bağlanır. Örnek ağaçta A → B, B → C → D; B → E, E → F → G → H → I (ekrandan, 00:15:00).

### Soru 2

(derste sözlü, 00:16:47) `rmdir` ile silinmek istenen dizinin altında başka dizinler varsa ne yapılmalı?

> **Çözüm (derste verilen):** Bu uygulamada hata mesajı verilir ve dizin silinmez; yalnız altında dizin olmayan bir dizin silinebilir. Gerçek işletim sistemlerinde komuta verilen parametrelerle alt dizinlerle birlikte silme de yapılabilir.

### Soru 3

(ekrandan, 00:20:00) Kök dizinde `mkdir datastructures`, `mkdir algorithmanalysis`, `chdir datastructures`, `mkdir Queue`, `mkdir Stack`, `mkdir Tree` komutları çalıştırılıyor. Son konumda `dir` ve `count` ne yazar?

> **Çözüm (derste verilen):** Son konum `datastructures` dizinidir. `dir` ilk seviyedeki adları (`Queue`, `Stack`, `Tree`), `count` ise 3 yazar. Aşağıdaki kodla da doğrulandı.

> **Çözüm (derste verilmedi):** Komutların first child / sibling yapısıyla gerçeklenmesine bir örnek aşağıdadır. Bu kod derste yazılmadı; ajan tarafından yazıldı, `gcc -Wall` ile derlendi ve çalıştırıldı. Çıktısı: önce `datastructures zaten var` hatası, sonra `Queue`, `Stack`, `Tree`, `count = 3`, ardından `datastructures bos degil` hatası ve `algorithmanalysis` silindikten sonra `count = 1`.

```c
#include <stdio.h>
#include <stdlib.h>
#include <string.h>

struct node {
    char name[64];
    struct node *parent;
    struct node *first_child;
    struct node *sibling;
};

struct node *new_node(const char *name, struct node *parent) {
    struct node *n = calloc(1, sizeof *n);
    strncpy(n->name, name, sizeof n->name - 1);
    n->parent = parent;
    return n;
}

struct node *find_child(struct node *cur, const char *name) {
    for (struct node *c = cur->first_child; c; c = c->sibling)
        if (strcmp(c->name, name) == 0) return c;
    return NULL;
}

int make_dir(struct node *cur, const char *name) {
    if (find_child(cur, name)) { printf("hata: %s zaten var\n", name); return -1; }
    struct node *n = new_node(name, cur);
    if (!cur->first_child) cur->first_child = n;
    else {
        struct node *c = cur->first_child;
        while (c->sibling) c = c->sibling;
        c->sibling = n;
    }
    return 0;
}

int remove_dir(struct node *cur, const char *name) {
    struct node *prev = NULL, *c = cur->first_child;
    while (c && strcmp(c->name, name) != 0) { prev = c; c = c->sibling; }
    if (!c) { printf("hata: %s yok\n", name); return -1; }
    if (c->first_child) { printf("hata: %s bos degil\n", name); return -1; }
    if (prev) prev->sibling = c->sibling; else cur->first_child = c->sibling;
    free(c);
    return 0;
}

void list_dir(struct node *cur) {
    for (struct node *c = cur->first_child; c; c = c->sibling) printf("%s\n", c->name);
}

int count_dir(struct node *cur) {
    int k = 0;
    for (struct node *c = cur->first_child; c; c = c->sibling) k++;
    return k;
}

int main(void) {
    struct node *root = new_node("/", NULL), *cur = root;
    make_dir(cur, "datastructures");
    make_dir(cur, "algorithmanalysis");
    make_dir(cur, "datastructures");          /* hata */
    cur = find_child(cur, "datastructures");  /* chdir */
    make_dir(cur, "Queue"); make_dir(cur, "Stack"); make_dir(cur, "Tree");
    list_dir(cur);
    printf("count = %d\n", count_dir(cur));
    cur = cur->parent;                        /* chdir .. */
    remove_dir(cur, "datastructures");        /* hata: bos degil */
    remove_dir(cur, "algorithmanalysis");
    printf("count = %d\n", count_dir(cur));
    return 0;
}
```

### Soru 4

(derste sözlü, 00:22:36) `count` komutu seçilen klasörün bütün alt klasörlerini mi, yoksa yalnız ilk seviyedekileri mi sayar?

> **Çözüm (derste verilen):** Yalnız ilk seviyedeki alt klasörleri sayar; alttaki klasörlere inilmez. Bu, ilk çocuktan başlayıp kardeş zincirinin sonuna kadar ilerlemek demektir.

## Dersin Toparlaması

Bu oturumda ağaç veri yapısı bir dosya sistemi uygulamasına bağlandı. Dizin hiyerarşisi, her düğümün ikiden fazla çocuğu olabilen bir M-ary tree'dir. Değişken sayıda çocuğu sabit boyutlu düğümlerle saklamak için first child / sibling gösterimi kullanılır: ebeveyn yalnız ilk çocuğu gösterir, kardeşler bir bağlı listeyle birbirine bağlanır. `mkdir`, `chdir`, `rmdir`, `dir` ve `count` komutları bu yapı üzerinde, ilk çocuk ve kardeş zinciri gezilerek gerçeklenir; aynı ad, olmayan dizin ve boş olmayan dizinin silinmesi gibi durumlar hata olarak ele alınır.

Böylece önceki derslerde görülen bağlı liste ve ağaç kavramları tek bir yapıda birleşmiş oldu: her seviyedeki kardeş listesi bir bağlı liste, bu listelerin ebeveyn-ilk çocuk bağlantılarıyla oluşturduğu bütün ise bir ağaçtır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
