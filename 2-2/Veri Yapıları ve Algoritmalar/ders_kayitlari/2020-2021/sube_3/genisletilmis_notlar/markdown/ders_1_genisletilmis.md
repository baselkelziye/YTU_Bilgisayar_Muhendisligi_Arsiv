# Ders 1 Genişletilmiş Notu: Algoritmik Problem Çözümünün Temelleri, Akış Diyagramları, Kabarcık ve Seçmeli Sıralama

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Amacı ve Kapsamı
- 2. Algoritma Tasarım Ölçütleri
- 3. Algoritmanın İfade Yolları ve Akış Diyagramı Notasyonu
- 4. Program Yazarken Dikkat Edilecek Kurallar
- 5. Programlar = Algoritmalar + Veri Yapıları
- 6. Temel Algoritma Aileleri: Sıralama ve Arama
- 7. Kabarcık Sıralaması (Bubble Sort)
- 8. Geliştirilmiş Kabarcık Sıralaması
- 9. Seçmeli Sıralama (Selection Sort)
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin Amacı ve Kapsamı

Dersin amacı, öğrencilere temel veri yapılarını ve algoritmaları anlatmak, bu yapıların ve algoritmaların gerçek hayatta hangi problemlerde kullanıldığını göstermek ve günümüzde neredeyse her teknolojik çözümde yer alan algoritmalarla öğrenciyi buluşturmaktır. Sıralama, arama, asal sayı bulma gibi daha önce bilinen algoritmaların gözden kaçan teknik ayrıntıları da daha derinlemesine ele alınacaktır. Hocaya göre bu dersin sonunda bir bilgisayar mühendisinin kullanacağı temel veri yapılarının yaklaşık yüzde 70-80'i öğrenilmiş olur. Hedef, yeni bir problemle karşılaşıldığında hangi veri yapısının işe yarayacağını, hangisinin işi zorlaştıracağını görebilmek ve doğru tekniği uygulayabilmektir. Algoritmanın teorik incelemesi ise sonraki yılın algoritma analizi dersinde daha ayrıntılı yapılır.

Dönem için gösterilen konu akışı şöyledir (ekrandan, 00:20:00):

- Algoritmik problem çözümünün temelleri
- Veri yapılarına giriş
- Algoritma analizinin temelleri ve Big-O gösterimi
- Listeler ve bağlı listeler
- Kuyruklar ve yığınlar
- Ağaçlar, ikili ağaçlar ve ikili arama ağaçları
- Heap ağaçları ve heap sort
- Öncelikli kuyruk (priority queue)
- Graflar ve minimum yayılımlı ağaç (minimum spanning tree)
- Böl ve yönet algoritmaları (iki hafta; merge sort, quicksort ve özyineleme bakış açısı)
- Metin (string) arama algoritmaları
- Sıralama algoritmaları

Hoca böl ve yönet kısmında özyinelemeye (recursion) ayrıca zaman ayrılacağını, çünkü böl ve yönet yaklaşımının özyinelemeli bakış açısını içerdiğini belirtti. Metin arama bölümünde önce akla gelen ilk çözüm olan kaba kuvvet (brute force) yaklaşımı, yani bir kelimenin içinde başka bir kelimeyi tek tek kontrol ederek aramak ele alınacak, sonra bunun daha verimli yapılıp yapılamayacağına bakılacaktır; bu konu özellikle doğal dil işleme ve metinle çalışılan projeler için önemlidir. Son haftada karşılaştırmalı sıralama algoritmalarının yanında sayarak sıralama (counting sort) algoritmaları da tartışılacaktır. Bu algoritmalar doğrusal karmaşıklığa sahiptir; bu önemli bir avantajdır, ama dezavantajları da vardır ve bu yüzden pratikte çoğunlukla karşılaştırmalı algoritmalar kullanılır.

Hash yapısı bu dönemki dersin kapsamında değildir, algoritma analizi dersinde anlatılacaktır. Ders boyunca, aksi belirtilmedikçe C programlama dili kullanılır; hocaya göre C, veri yapılarını öğrenmek için en uygun dillerden biridir.

Ders kitapları (ekrandan, 00:20:00):

- Ana kitap: Thomas H. Cormen, Charles E. Leiserson, Ronald L. Rivest, Clifford Stein, "Introduction to Algorithms" (3. baskı), The MIT Press, 2009.
- Yardımcı kitaplar: Anany Levitin, "Introduction to the Design & Analysis of Algorithms" (3. baskı), Pearson, 2011; Steven Skiena, "The Algorithm Design Manual", 2010; Robert Sedgewick ve Philippe Flajolet, "An Introduction to the Analysis of Algorithms" (2. baskı), 2013.

Hoca internetteki kaynakların (örneğin GeeksforGeeks) çoğunun konuyu güzel anlattığını, ama bazılarında yanlış bilgi ya da anlatım bulunabildiğini, bu yüzden internette okurken yanlış bilgiyi ayıklamak gerektiğini söyledi. Ayrıca derste yapılanları not almayı ve algoritmaları bakmadan yeniden çözmeyi önerdi; yazarak öğrenmenin etkili olduğunu vurguladı.

## 2. Algoritma Tasarım Ölçütleri

Hoca derse, bir algoritma tasarlarken uyulması gereken ölçütlerle başladı (ekrandan, 01:10:00):

- 1. Doğruluk (correctness)
- 2. Kolay gerçeklenebilirlik (easy to implement)
- 3. Kolay anlaşılabilirlik (easy to understand)
- 4. Kolay değiştirilebilirlik (easy to modify)
- 5. Zaman verimliliği (time efficiency)
- 6. Bellek verimliliği (space efficiency)

Birinci ve en önemli ölçüt doğruluktur. Algoritma, verilen girdi için beklenen çıktıyı üretmeli ve bunu bütün girdiler için yapabilmelidir. Bunun bir parçası da sonlanabilirliktir: algoritma sonsuz döngüye girmemeli, mutlaka bir sonuç üretmelidir.

İkinci ölçüt kolay gerçeklenebilirliktir: tasarlanan çözümün hem akış diyagramına hem de koda dönüştürülmesi kolay olmalıdır. Üçüncüsü kolay anlaşılabilirliktir: çizilen akışı ve algoritmik çözümü okuyan kişi onu rahatça anlayabilmelidir. Dördüncüsü de bununla bağlantılıdır: algoritmayı anlayan kişi, gerektiğinde onu kolayca değiştirebilmelidir.

Son iki ölçüt verimlilikle ilgilidir. Zaman verimliliği, algoritmanın makul bir süre içinde sonuç üretebilmesidir. Bellek verimliliği ise eldeki kaynakla orantılı, makul bir bellek kullanımıdır. Hoca bunun için gömülü sistemleri, cep telefonlarını ve akıllı saatleri örnek verdi: bu ortamlarda yeterli bellek yoksa, hızlı ama bellek açısından verimsiz bir algoritma sorun çıkarır. Birinci öncelik her zaman zaman verimliliğidir, ama ikisi birlikte değerlendirilmelidir.

Zaman verimliliğini doğru ifade edebilmek için algoritmanın karmaşıklığını ortaya koymak gerekir; bu konu ilerleyen haftalarda işlenecektir. Hoca ipucu olarak, bir algoritmanın karmaşıklığını temelde döngülerin belirlediğini söyledi: ne kadar çok (iç içe) döngü varsa algoritma o kadar verimsizdir. Bazı problemlerde ise polinom zamanda, yani kabul edilebilir bir sürede çözüm üretmek mümkün olmayabilir; bu durumda amaç, problemi kabul edilebilir bir sürede çözecek yaklaşımlar geliştirmektir.

## 3. Algoritmanın İfade Yolları ve Akış Diyagramı Notasyonu

### 3.1 İfade yolları

Hoca, bir algoritmanın hangi yollarla ifade edilebileceğini sınıfa sordu. Öğrencilerin cevaplarıyla şu liste oluştu (ekrandan, 01:10:00):

- 1. Akış diyagramı (flowchart)
- 2. Sözde kod (pseudocode)
- 3. Programlama dili (programming language)
- 4. Sözlü anlatım (oral presentation)

Hoca sözde kodun farklı alanlarda çok sık karşılaşılan bir gösterim olduğunu, bölümde biraz arka planda kaldığını ve bu dönem ona daha fazla yer vermek istediğini söyledi. Akış diyagramı ise bu derste en sık başvurulacak yöntemlerden biridir.

### 3.2 Akış diyagramı sembolleri

Hoca, bölümde kullanılan akış diyagramı notasyonunu hatırlattı. Bu notasyon genel kullanımdan biraz farklıdır; hocaya göre genel notasyonda bir döngünün bile doğru ifade edilemediği, True ve False kollarının IF gibi çizildiği döngülerle karşılaşılmaktadır. Semboller şöyledir (ekrandan, 01:10:00 ve 01:15:00):

- START ve STOP: oval (yuvarlatılmış) kutular.
- İşlem (process): dikdörtgen kutu.
- IF: altıgen kutu; koşul kutunun içine yazılır. Kutunun bir yanından True (T), öbür yanından False (F) kolu çıkar.
- FOR: üç hücreli bir kutu. Üst sol hücrede döngü değişkeninin başlangıç ataması (örneğin `I ← 1`), üst sağ hücrede artış miktarı (`1`), alt hücrede bitiş değeri (`N`) yazılır. Akış kutuya üstten girer; döngü gövdesi kutunun sağ yanındaki bir noktadan çıkar, gövde bittikten sonra akış kutunun sağ yanına geri döner; döngüden çıkış ise kutunun altından ayrı bir noktadan olur.
- WHILE: altıgen koşul kutusudur. Döngü gövdesi kutunun bir noktasından başlar ve gövde bitince akış yine aynı kutuya döner. IF gibi iki ayrı, bağımsız kol olarak çizilmez.
- DO WHILE: önce gövde (dikdörtgen) çalışır, sonra altıgen koşul kutusu gelir; koşul doğru olduğu sürece akış gövdenin başına geri döner.

> **Hocanın vurgusu:** True kolu olmayan, yalnız False kolu olan bir IF hiçbir zaman kullanılmaz. Böyle bir IF görüldüğünde akış diyagramı sorusunun yarısı puan olarak gitmiş olur. Birbirine bağlanmayan, kendi kendine iki üç noktada biten kollar da kabul edilmez. FOR ve WHILE için derste gösterilenden başka bir çizim kabul edilmeyecektir.

## 4. Program Yazarken Dikkat Edilecek Kurallar

Hoca, ödevler değerlendirilirken önem kazanan programlama kurallarını sıraladı (ekrandan, 01:15:00):

- 1. ANSI-C standardına uymak.
- 2. Global değişken kullanmamak (Do not use).
- 3. Anlamlı değişken adları ve fonksiyon adları kullanmak.
- 4. Modüler programlama: program okunabilir olsun diye fonksiyonlara bölünmelidir.
- 5. Dinamik bellek ayırma (dynamic memory allocation): özellikle büyük veriler işlenirken mümkünse statik yer ayrılmamalıdır.
- 6. Açıklama satırları (comment lines): gerekli açıklamalar kodun içine yazılmalıdır.

Hoca, modüler yazılan kodların sonraki ödevlerde ya da sınavda yeniden kullanılabileceğini, bu yüzden kendine bir kütüphane (örneğin sıralama fonksiyonları) oluşturmanın faydalı olduğunu söyledi. Ancak kütüphaneden alınan bir kod da her kullanımda test edilmelidir; "hazır kodu kullandım, doğru çalışması gerekiyordu" demek yeterli değildir.

**Soru:** İlk maddedeki ANSI-C standardı nedir?
**Cevap:** Hoca açılımı "American National Standard Institute" diye hatırladığını, yanlış hatırlıyor olabileceğini söyledi. Standarda uygun yazılan C kodu, hangi platformda ve hangi derleyicide olursa olsun sorunsuz derlenip çalıştırılabilir kod üretir. Windows'a özgü bir şey kullanılırsa kod Linux'ta çalışmayabilir; "evde çalışıyordu, gönderince çalışmadı" durumunun önüne geçmenin yolu standarda sadık kalmaktır.

> **Ek bilgi (derste anlatılmadı):** ANSI'nin açılımı "American National Standards Institute"tır. ANSI C, C dilinin bu kurum tarafından 1989'da yayımlanan standardını (C89) ifade eder; büyük olasılıkla derste kastedilen de budur.

**Soru:** Global değişken kullanmanın sakıncası nedir?
**Cevap:** Özellikle bir ekipte geliştirici olarak çalışırken global değişken her noktayı etkilediği ve başkaları da aynı adları kullanabileceği için takip edilebilirliği, okunabilirliği ve hata ayıklamayı zorlaştırır. Yerel değişken tanımlayıp bilgiyi parametrelerle fonksiyonlara aktarmak en verimli kodlama biçimidir. Global değişkenin işe yaradığı yer gömülü sistemlerdir: orada erişimi hızlandırdığı için tercih edilebilir, çünkü her fonksiyon çağrısı ve parametre aktarımı verimliliği bir miktar düşürür.

## 5. Programlar = Algoritmalar + Veri Yapıları

Hoca, Niklaus Wirth'e ait "Programlar = Algoritmalar + Veri Yapıları" tanımını yazdı (ekrandan, 01:25:00). Bir program gerçekten bir algoritma ve onun kullandığı veri yapılarından oluşur; uygun veri yapıları kullanılmadan program üretmek mümkün değildir.

### 5.1 Temel veri yapıları

Hoca sınıfa veri yapısı denince akla neyin geldiğini sordu ve şu liste oluştu (ekrandan, 01:25:00):

- Dizi (array)
- Bağlı liste (linked list, linkli liste)
- Yığın (stack) (abstract data type)
- Kuyruk (queue)
- Ağaç (tree)
- Graf (graph)
- Hash

Dizi, tartışmasız akla gelen ilk veri yapısıdır. Kesintisiz bellek (contiguous memory) kullanır: birinci elemanla son eleman arasına başka hiçbir bilgi giremez, dizi bellekte bir bütün hâlinde yer alır. C'de bir, iki, üç ya da $n$ boyutlu dizi tanımlanabilir; ama bellek fiziksel olarak düz (flat) olduğu için bir matris saklansa bile bilgiler arka arkaya tek bir boyutta durur.

Bağlı liste, elemanların birbirine adresler üzerinden bağlandığı yapıdır. Bellekte çok büyük bir ardışık boş alan yoksa, büyük bir veriyi belleği parça parça kullanarak saklamayı sağlar. Tek yönlü (single), çift yönlü (double) ve dairesel (circular) bağlı liste gibi türleri vardır.

**Soru:** Stack de bir veri yapısı sayılır mı, yoksa dizi olarak mı geçer?
**Cevap:** Sayılır; stack ve queue soyut veri tipleridir (abstract data type). Fiziksel olarak değil, kavramsal olarak kullanılan veri tipleridir ve derste birçok yapı bu şekilde tasarlanacaktır. Stack'in Türkçesi yığın, queue'nun Türkçesi kuyruktur.

Bir öğrenci heap ve ikili ağacı (binary tree) önerdi. Hoca ağaçları (ve onların özel hâli olan ikili ağaçları) listeye ekledi ve sordu: ağaç hangi veri yapısının özel hâlidir? Cevap graflardır. Heap de bir ağaç yapısında saklanır.

Hash yapısı veriyi anahtar-değer (key-value) biçiminde saklamak için çok sık kullanılan temel bir yapıdır, ama bu dönemin kapsamında değildir.

**Soru:** Küme (set) bir veri yapısı sayılır mı?
**Cevap:** Sayılır, ama daha çok liste yapısı altında ifade edilir ve biraz daha programlama diline özgüdür. Dictionary, hash set gibi yapılar özellikle Java'da (başka dillerde de) gerçeklenmiştir; temel veri tiplerinin ayrıntısına girildiğinde karşılaşılacaktır.

### 5.2 Veri yapılarının günlük hayattaki kullanımları

Hoca öğrencilerden bu veri yapılarıyla çözülen gerçek hayat problemlerine örnek istedi. Derste konuşulan örnekler şunlardır:

- Hash: bir öğrenci şifrelemeyi önerdi; hoca bunu, veriyi tek yönlü (one way) saklamak için kullanılabileceği şeklinde düzeltti.
- Kuyruk: yazıcı kuyruğu. Farklı kullanıcılardan ya da bilgisayarlardan gelen yazdırma istekleri kuyrukta saklanır ve sıra geldikçe işlenir.
- Ağaç: Huffman sıkıştırması gibi sıkıştırma yöntemlerinde ağaçtan yararlanılır. İkili arama ağacı aramayı hızlandırır; ortalamada logaritmik karmaşıklıkla arama yapmayı sağlar. Ebeveyn-çocuk ilişkisi kurularak soy ağacı çıkarma gibi problemler çözülür. Heap konusunda ağaç kullanmanın sıralamaya getirdiği avantaj görülecektir.
- Graf: düğüm ve kenarlardan oluşur. Haritalarda şehirler düğüm, şehirler arası yollar kenar olarak düşünülür; sokak düzeyinde her kesişim noktası bir düğüm, her sokak parçası bir kenardır. Böylece harita problemleri graflarla çözülür. Sosyal ağlarda kişilerin bağlantıları (örneğin "arkadaşımın arkadaşı") ve bilgisayar ağlarında hangi bilgisayarın hangi ağa bağlı olduğu, yönlendiricilerin veriyi hangi yol üzerinden aktaracağı (routing) da graflarla ifade edilir.
- Yığın: aritmetik ifadelerin (örneğin art arda yazılmış işlenen ve işleçlerin) değerlendirilmesinde, parantez açma-kapama denetiminde (her açılan paranteze karşılık kapanan parantez var mı, sıra doğru mu), fonksiyon çağrılarında parametre aktarımı ve sonucun dönmesinde, programlama dillerinde değişkenlerin saklandığı bellek bölgesinde kullanılır. Kuyrukta ilk giren ilk çıkar (FIFO), yığında son giren ilk çıkar (LIFO).
- Bağlı liste: belleğin dağınık kullanıldığı, toplamda çok alan olsa da ardışık büyük alanın az olduğu durumlarda tercih edilir. Aramada yeterince hızlı değildir, ama ekleme ve silme işlemlerinde diziye göre performanslı çalışır.

## 6. Temel Algoritma Aileleri: Sıralama ve Arama

Algoritmaları gerçeklemek için veri yapıları gerekir, ama yapılan işler açısından hiç değişmeyen temel algoritmalar da vardır. Bunların ilki sıralama algoritmalarıdır.

### 6.1 Sıralama algoritmaları

Öğrencilerin saydığı ve hocanın eklediği sıralama algoritmaları şunlardır (ekrandan, 01:50:00): bubble sort, selection sort, quick sort, merge sort, counting sort (LSD, MSD), heap sort, insertion sort, shell sort, radix sort. Hoca literatürde yaklaşık 20-30 sıralama algoritması olduğunu, bölüm bittiğinde bunlardan en az 10 tanesinin bilineceğini söyledi.

Sıralama algoritmaları iki gruba ayrılır:

- Karşılaştırmalı sıralama algoritmaları (comparison sorting algorithms): elemanları birbirleriyle karşılaştırarak sıralar.
- Sayarak sıralama algoritmaları (counting sort algorithms): sayarak sıralar; radix sort da bu gruba yazılabilir.

Sayarak sıralamanın avantajı karmaşıklığı $n$ mertebesine indirmesidir. Karşılaştırmalı sıralama algoritmalarının en kötü durumda ulaşabileceği en iyi karmaşıklık ise $n \log n$'dir; bu konu bir iki hafta içinde ayrıntılı işlenecektir.

**Soru:** Sıralama neden önemlidir, bize ne kazandırır?
**Cevap:** Bir öğrenci bazı bilgilere ulaşmak için sıralı diziye ihtiyaç duyulduğunu söyledi. Hoca bunu genişletti: birçok iş sıralı veri grubunda daha hızlı yapılır. Örneğin ikili arama (binary search) yapabilmenin tek yolu verinin sıralı olmasıdır. İkili arama en kötü durumda logaritmik karmaşıklığa sahiptir ve normal aramaya göre oldukça avantajlıdır. Bu yüzden bir problemde ilk sorulan sorulardan biri, çalışılacak verinin sıralı olup olmadığıdır; sıralı değilse önce sıralamanın maliyet açısından avantaj sağlayıp sağlamayacağı düşünülür.

### 6.2 Arama algoritmaları

Bilgi teknolojileriyle ilgili problemlerin önemli bir kısmı bir veriyi arayıp bulmak, bulup güncellemek ya da bulup silmektir. Bu yüzden arama olmazsa olmaz işlerden biridir. Yaklaşımlar şunlardır (ekrandan, 01:50:00):

- Doğrusal (sıralı, sequential) arama
- İkili arama (binary search): olmazsa olmaz şartı verinin sıralı olmasıdır.
- Hashing

Aramanın yapıldığı veri yapısı da kritiktir: veri dizide mi, bağlı listede mi, yığında mı, kuyrukta mı, ağaçta mı, grafta mı saklanıyor? Bu, oluşturulacak arama algoritmasını doğrudan etkiler.

Bir veri grubu üzerinde yapılan temel işlemler (basic operations) ekleme (insert), arama (search), silme (delete) ve güncellemedir (update). Sıralama (sort) da bunlardan biraz bağımsız olarak bu listeye eklenebilir.

## 7. Kabarcık Sıralaması (Bubble Sort)

Hoca, bilinen sıralama algoritmalarında bile uygulamada hatalar yapıldığını hatırlatarak temel sıralama algoritmalarının üzerinden geçti. Örneğin karşılaştırmalı bir sıralama algoritmasını tek bir FOR ile yazmaya çalışmak teknik olarak mümkün değildir.

### 7.1 Çalışma mantığı ve ilk tur

Bir öğrencinin özetlediği gibi bubble sort, elemanlara ikişer ikişer bakar ve küçükten büyüğe sıralamada büyük olanı sürekli sağa kaydırır. Örnek dizi (ekrandan, 02:00:00):

| İndis | 0 | 1 | 2 | 3 | 4 | 5 |
|---|---|---|---|---|---|---|
| Değer | 3 | 5 | 1 | 2 | 7 | 4 |

İlk turun (1st round) adımları:

- 3 ile 5 karşılaştırılır: değişiklik yok, dizi `3 5 1 2 7 4`.
- 5 ile 1 karşılaştırılır: yer değiştirir, dizi `3 1 5 2 7 4`.
- 5 ile 2 karşılaştırılır: yer değiştirir, dizi `3 1 2 5 7 4`.
- 5 ile 7 karşılaştırılır: değişiklik yok, dizi `3 1 2 5 7 4`.
- 7 ile 4 karşılaştırılır: yer değiştirir, dizi `3 1 2 5 4 7`.

İlk turun sonunda en büyük eleman olan 7 sona yerleşmiş olur. Algoritma her turda sona sırasıyla ikinci en büyük, üçüncü en büyük, ... elemanı taşıyarak ilerler. İkinci tur bittiğinde son iki konumda 5 ve 7 kesinleşir.

### 7.2 Akış diyagramı ve döngü sınırları

Hoca akış diyagramını öğrencilere sorarak çizdi. Dış döngü 0'dan başlar ve birer artar. Dizi 0'dan başladığı için, 1'den başlasaydı $N-1$'e kadar gidecek olan dış döngü $N-2$'ye kadar gider. İç döngüde $A[J]$, kendisinden sonra gelen $A[J+1]$ ile karşılaştırılır; büyükse üçüncü bir geçici değişken (`tmp`) kullanılarak takas yapılır. False kolunda hiçbir iş yapılmaz.

Ardından hoca algoritmada yanlış ya da eksik bir şey olup olmadığını sordu. Bir öğrenci iç döngünün her turda sonuna kadar gitmesine gerek olmadığını söyledi: ilk turda 7'nin en büyük eleman olduğu belli olmuştur, bir sonraki turda bir öncekine kadar gitmek yeterlidir. Bu yüzden iç döngünün bitiş değeri $N-2-I$ olarak yazıldı. Son hâli (ekrandan, 02:00:00):

```text
START
Girdi: N, A[N]
FOR I <- 0 ; artış 1 ; bitiş N-2
    FOR J <- 0 ; artış 1 ; bitiş N-2-I
        IF A[J] > A[J+1]
            T: tmp    = A[J]
               A[J]   = A[J+1]
               A[J+1] = tmp
            F: (işlem yok)
Çıktı: A[N]
STOP
```

Hoca derste hızlı anlatabilmek için çıktı kutusuna yalnız `A[N]` yazdığını, bu gösterimin sanki yalnız son elemanı yazdırıyormuş gibi algılanabileceğini, ama bütün dizinin yazdırılmasını kastettiğini belirtti.

> **Hocanın vurgusu:** Takas için üçüncü bir alana ihtiyaç vardır ve atamaların sırası doğru yazılmalıdır. Döngü sınırlarındaki $N-1$ / $N-2$ gibi hatalar özellikle sınavlarda puan kaybettirir.

### 7.3 Dezavantajı

**Soru:** Bubble sort'un dezavantajı nedir; çok sık yapılan iş hangisidir?
**Cevap:** Takas (swap) sayısı çok fazladır. İç içe iki döngü içinde bütün değişimler yapılır; dizi tersten sıralıysa takas sayısı çok yüksek olur. Bu algoritmanın doğasından gelir; adı da buradan gelir: sürekli bir şeyler hafif hafif kaynıyormuş gibi, biri yukarı çıkarken öbürü aşağı iner.

## 8. Geliştirilmiş Kabarcık Sıralaması

### 8.1 Sorun: sıralıya yakın girdiler

Hoca algoritmanın belirli girdiler için daha iyi hâle getirilip getirilemeyeceğini sordu. Örnek olarak zaten sıralı `1 2 3 4 5 7` dizisini verdi (ekrandan, 02:05:00). Bu dizide mevcut algoritma bütün turları yine döner, ama hiç takas yapmaz. Sıralıya yakın girdiler için daha az işlem yapılmasını sağlamak gerekir.

Bir öğrenci bir sayaç değişkeni tutup bir WHILE döngüsü kullanmayı, değişim yapılmadığında çıkmayı önerdi. Hoca amacı netleştirdi: tespit edilmek istenen durum dizinin sıralı olmasıdır. Hiç değişiklik yapılmayan bir tur varsa dizi sıralıdır. Örneğin `1 2 3 4 5 7` için "1, 2'den büyük mü? Hayır. 2, 3'ten büyük mü? Hayır. ..." diye bir tur boyunca hiç takas olmazsa, aynı karşılaştırmaları tekrar yapmaya gerek yoktur.

**Soru:** WHILE iç döngüde mi, dış döngüde mi olmalı?
**Cevap:** Bir öğrenci iç döngü dedi, başka bir öğrenci dış döngü dedi. Doğrusu dış döngüdür: bir sonraki tura geçilip geçilmeyeceğine bir tur bittiğinde karar verilir, bu yüzden iç döngünün her hâlükârda kendini tamamlaması gerekir. Dolayısıyla iç döngü FOR, dış döngü WHILE olur.

**Soru:** Takas olduğunu kaydetmek için bayrak False kolunda mı değiştirilmeli?
**Cevap:** Hayır, True kolunda; çünkü takas True kolunda yapılır. Bayrak arttırılmaz, yalnız 1 atanır, çünkü arttırmak da bir maliyettir.

**Soru:** WHILE koşulunda bayrak dışında başka bir koşul gerekir mi; sınır $N-2$ mi, $N-1$ mi?
**Cevap:** `I < N-1` yazılır. İlk sürümde dış döngü "$N-2$'ye kadar" gidiyordu; küçük-eşit kullanılsaydı `I <= N-2` yazılacaktı, küçük kullanıldığında `I < N-1` olur. Ayrıca WHILE içinde `I` her tur sonunda bir arttırılmalıdır.

### 8.2 Akış diyagramı

Son hâli (ekrandan, 02:15:00):

```text
START
Girdi: N, A[N]
xchg = 1
I = 0
WHILE I < N-1 AND xchg = 1
    xchg = 0
    FOR J <- 0 ; artış 1 ; bitiş N-2-I
        IF A[J] > A[J+1]
            T: tmp    = A[J]
               A[J]   = A[J+1]
               A[J+1] = tmp
               xchg   = 1
            F: (işlem yok)
    I = I + 1
Çıktı: A[N]
STOP
```

### 8.3 Kazanç ve en kötü durum

Bir öğrenci kazancı şöyle özetledi: dizi tersten sıralıysa hiçbir şey değişmez; ama dizi belli bir yerden sonra sıralanmışsa algoritma gereksiz turları yapmadan çıkar.

Hocanın örneği `1 2 3 7 5 4` dizisidir (ekrandan, 02:15:00):

- 1. tur (1st round) sonunda: `1 2 3 5 4 7`
- 2. tur (2nd round) sonunda: `1 2 3 4 5 7`

Geliştirilmiş sürüm bu noktadan sonra gereksiz turları dönmekten kurtulur; ilk sürüm ise dizi sıralanmış olsa bile kalan turların hepsini dönerdi. Bu bir verimlilik artışıdır, ama bütün girdiler için değil. En kötü durumda, yani `7 5 4 3 2 1` gibi tersten sıralı bir dizide, iki çözümde de bütün turları dönmek gerekir. Buna en kötü durum senaryosu (worst-case scenario) denir; bu kavram sonraki haftalarda ayrıntılı işlenecektir.

> **Ders sonrası not:** Hoca `1 2 3 7 5 4` örneğinde algoritmanın ikinci tur itibariyle sonlandığını söyledi. Dizi ikinci turun sonunda sıralanır, ama o turda takas yapıldığı için `xchg = 1` kalır; algoritma hiç takas yapılmayan üçüncü turu da yapar ve ancak ondan sonra durur. Zaten sıralı `1 2 3 4 5 7` dizisinde ise tek turda durur (python ile izlendi). Yine de altı elemanlı dizide ilk sürümün yapacağı beş tura göre kazanç vardır.

### 8.4 FOR + break neden kullanılmaz?

Hoca bazı öğrencilerin WHILE yerine iç içe iki FOR kullanıp istenen koşulda break ile döngüden çıktığını, bu kullanımın kesinlikle onaylanmadığını söyledi. FOR ve WHILE birbirinin yedeği değildir: WHILE adım sayısı bilinmeyen işler için, FOR adım sayısı bilinen işler için vardır.

**Soru:** Break kullanımı neden önerilmiyor?
**Cevap:** Öğrencilerden biri break'in derleyicinin kodu incelerken yaptığı hesaplamaları bozduğunu söyledi. Başka bir öğrenci, WHILE'ın her koşulda çalışabildiğini, FOR'da ise adım sayısını bilmek gerektiğini söyledi; hoca bunu tam onaylamadı ama ne demek istediğini anladığını belirtti. Hocanın cevabı iki gerekçeye dayanır:

- FOR ve break kullanımı, C kodu makine diline çevrilirken derleyici açısından bir verimlilik sorunu yaratır.
- Okunabilirlik ve takip edilebilirlik açısından çok sakıncalıdır. İki FOR gören kişi break'i gözden kaçırırsa döngünün belirli sayıda döneceğini düşünür ve algoritmanın çalışma mantığını yakalayamaz.

Break kullanımında sorun olmayan yer switch-case yapısıdır; orada case'leri sonlandırmak için break kullanılır ve yapısı gereği başka bir alternatif yoktur. Hocanın ifadesiyle, FOR ve break gerçekten anlamlı bir kullanım olsaydı WHILE diye bir yapı olmazdı.

> **Hocanın vurgusu:** WHILE kullanılması gereken yerde FOR kullanmak büyük bir hatadır; FOR + break kullanmak da hatadır ve değiştirilmesi gerekir.

## 9. Seçmeli Sıralama (Selection Sort)

### 9.1 Çalışma mantığı

Aynı sayı grubu `3 5 1 2 7 4` üzerinde selection sort anlatıldı. Bir öğrencinin hatırladığı gibi önce en küçük eleman bulunup birinci sıraya yazılır, sonra ikinci en küçük eleman bulunur. Küçükten büyüğe sıralamada en küçük, büyükten küçüğe sıralamada en büyük eleman aranır.

İlk turda ilk eleman elde tutulur ve geri kalanlarla tek tek karşılaştırılır: 5, 3'ten küçük mü? 1, 3'ten küçük mü? 2, 3'ten küçük mü? ... Daha küçük bir eleman bulunursa (burada 1) onun konumu hatırlanır ve tur sonunda takas yapılır (ekrandan, 02:25:00):

- Başlangıç: `3 5 1 2 7 4`
- 1. tur (First Round) sonunda: `1 5 3 2 7 4` (1 yerine yerleşti)
- 2. tur (Second Round) sonunda: `1 2 3 5 7 4` (1 ve 2 yerine yerleşti)

Birinci turda en küçük eleman, ikinci turda en küçük iki eleman yerine yerleşmiş olur. Her turda o turdaki en küçük eleman bulunur ve olması gereken yere konur.

> **Ek bilgi (derste anlatılmadı):** Derste gösterilen iki turdan sonra algoritma aynı biçimde devam eder: 3. turda 3 zaten yerindedir (kendisiyle takas edilir) ve dizi `1 2 3 5 7 4` kalır, 4. turda `1 2 3 4 7 5`, 5. turda `1 2 3 4 5 7` elde edilir (python ile izlendi).

### 9.2 Akış diyagramı

Hoca akış diyagramını yine öğrencilere sorarak kurdu:

- Dış döngü 0'dan başlar, birer artar. En son elde tutulması gereken eleman $N-2$ indisli elemandır (bir öğrenci önce $N-1$ dedi, sonra $N-2$ olarak düzeltti).
- Dış döngüye girince minimumun hangi indiste olduğu saklanır: başta `min = I`, yani turun ilk elemanı minimum kabul edilir.
- İç döngü `I+1`'den başlar ve son elemana, yani $N-1$'e kadar gider.
- İç döngüde `A[J] < A[min]` diye bakılır. Hoca burada indis kullandığı için `min` değişkeninin değer değil indis tuttuğunu vurguladı. True kolunda `min = J` atanır; takas burada yapılmaz.
- Takas, bütün karşılaştırmalar bittikten, yani turdaki en küçük eleman bulunduktan sonra iç döngüden çıkılan yerde yapılır.

Hoca takas kutusunu önce yanlış yazdı, ardından düzeltti. Son hâli (ekrandan, 02:25:00):

```text
START
Girdi: N, A[N]
FOR I <- 0 ; artış 1 ; bitiş N-2
    min = I
    FOR J <- I+1 ; artış 1 ; bitiş N-1
        IF A[J] < A[min]
            T: min = J
            F: (işlem yok)
    tmp    = A[min]
    A[min] = A[I]
    A[I]   = tmp
Çıktı: A[N]
STOP
```

**Soru:** İlk döngüde neden $N-2$ deniyor? İlk eleman 0. eleman olunca bütün diziyi dolaşmak için $N-1$'e kadar gitmek gerekmez mi?
**Cevap:** Son tura gelindiğinde (dizi `1 2 3 4 5 7` olacak şekilde) yapılması gereken son iş, sondan bir önceki elemanı son elemanla karşılaştırmaktır. Bu yüzden en son elde tutulan eleman sondan bir önceki elemandır. Son elemanı ayrıca elde tutmaya gerek yoktur, çünkü onu karşılaştıracak başka eleman kalmamıştır.

### 9.3 Avantajı: daha az takas, daha az bellek erişimi

**Soru:** Selection sort'un avantajı nedir?
**Cevap:** Bir öğrenci, her seferinde takas yapılmadığını, takasın yalnız bir dış döngü turunun sonunda yapıldığını söyledi; buna göre selection sort toplamda $n$ kez takas yaparken bubble sort en kötü durumda $n^2$ kez takas yapar. Hoca bunu onayladı: belleğe erişim çok daha azdır.

Hoca bellek erişiminin neden kritik olduğunu da açıkladı. Yalnız toplama, çıkarma ya da IF, WHILE gibi kontrol işlemleri maliyet getirmez. Veri önbellekte (cache) değilse belleğe doğrudan gidip yazmak, veri yolu hızı daha düşük olduğu için daha uzun sürer. Bu yüzden her atama bir maliyettir; değişim ve atama ne kadar azsa iş o kadar kısa sürede gerçekleşir.

> **Hocanın vurgusu:** Yalnız IF sayısını azaltmak değil, aynı zamanda atama sayısını da en aza indirmek gerekir.

> **Ders sonrası not:** Derste gösterilen akışta dış döngü $N-1$ kez döndüğü ve her turda bir takas yapıldığı için selection sort'un takas sayısı $N-1$'dir (öğrencinin söylediği "$n$" yaklaşık değerdir). Bubble sort'un en kötü durumdaki (tersten sıralı dizi) takas sayısı ise $n(n-1)/2$'dir, yani $n^2$ mertebesindedir.

## Örnek Sorular

**Soru 1** (derste sözlü, 01:05:19): Bir algoritmayı ifade etmenin yolları nelerdir?

> **Cevap (derste verildi):** Akış diyagramı (flowchart), sözde kod (pseudocode), programlama dili ve sözlü anlatım (ekrandan, 01:10:00).

**Soru 2** (derste sözlü, 01:19:51): Veri yapısı denince akla neler gelir?

> **Cevap (derste verildi):** Dizi, bağlı liste, yığın (stack), kuyruk (queue), ağaç, graf ve hash (ekrandan, 01:25:00). Stack ve queue soyut veri tipleridir.

**Soru 3** (derste sözlü, 01:22:53): Ağaç hangi veri yapısının özel hâlidir?

> **Cevap (derste verildi):** Grafın.

**Soru 4** (derste sözlü, 01:24:44): Bu veri yapılarıyla günlük hayatta hangi problemler çözülür?

> **Cevap (derste verildi):** Yazıcı kuyruğu (kuyruk), sıkıştırma ve ikili arama ağacıyla hızlı arama (ağaç), harita, sosyal ağ ve ağ yönlendirme problemleri (graf), ifade değerlendirme, parantez denetimi ve fonksiyon çağrıları (yığın), veriyi tek yönlü saklama (hash).

**Soru 5** (derste sözlü, 01:46:38): Sıralama neden önemlidir?

> **Cevap (derste verildi):** Birçok iş sıralı veride daha hızlı yapılır. Örneğin ikili arama yalnız sıralı veride yapılabilir ve en kötü durumda logaritmik karmaşıklığa sahiptir.

**Soru 6** (ekrandan, 02:00:00): `3 5 1 2 7 4` dizisine bubble sort uygulandığında ilk turun adımlarını yazınız.

> **Cevap (derste verildi):** `3 5 1 2 7 4` → `3 1 5 2 7 4` → `3 1 2 5 7 4` → `3 1 2 5 7 4` → `3 1 2 5 4 7`. İlk turun sonunda 7 sona yerleşir.

**Soru 7** (derste sözlü, 01:54:58): Bubble sort akış diyagramında dış ve iç döngü kaçtan başlayıp kaça kadar gider?

> **Cevap (derste verildi):** Dış döngü `I` 0'dan $N-2$'ye, iç döngü `J` 0'dan $N-2-I$'ye kadar birer artarak gider (ekrandan, 02:00:00).

**Soru 8** (derste sözlü, 02:02:02): Sıralıya yakın girdilerde bubble sort'un daha az işlem yapması için nasıl bir değişiklik gerekir?

> **Cevap (derste verildi):** Bir bayrak (`xchg`) tutulur; bir turda hiç takas olmazsa dizi sıralıdır ve algoritma durur. Dış döngü `WHILE I < N-1 AND xchg = 1` olur, her tur başında `xchg = 0` yapılır, takas yapılınca `xchg = 1` atanır (ekrandan, 02:15:00).

**Soru 9** (ekrandan, 02:15:00): Geliştirilmiş bubble sort `1 2 3 7 5 4` dizisinde her tur sonunda hangi diziyi üretir? En kötü durum hangi girdidir?

> **Cevap (derste verildi):** 1. tur sonunda `1 2 3 5 4 7`, 2. tur sonunda `1 2 3 4 5 7`. En kötü durum tersten sıralı dizidir (`7 5 4 3 2 1`); bu durumda bütün turlar dönülür. Takassız üçüncü tur yapıldıktan sonra algoritma durur (bkz. 8.3'teki ders sonrası not).

**Soru 10** (derste sözlü, 02:13:46): FOR döngüsü içinde break kullanımı neden önerilmez?

> **Cevap (derste verildi):** Derleyicinin kodu verimli makine koduna çevirmesini zorlaştırır ve okunabilirliği bozar. FOR adım sayısı bilinen, WHILE adım sayısı bilinmeyen işler içindir; break'in yeri switch-case'tir.

**Soru 11** (ekrandan, 02:25:00): `3 5 1 2 7 4` dizisine selection sort uygulandığında ilk iki turun sonucunu yazınız ve akış diyagramını çiziniz.

> **Cevap (derste verildi):** 1. tur sonunda `1 5 3 2 7 4`, 2. tur sonunda `1 2 3 5 7 4`. Akış diyagramı 9.2'dedir.

**Soru 12** (derste sözlü, 02:25:44): Selection sort'un bubble sort'a göre avantajı nedir?

> **Cevap (derste verildi):** Takas her karşılaştırmada değil, tur sonunda bir kez yapılır; bellek erişimi ve atama sayısı çok daha azdır.

## Dersin Toparlaması

Bu derste önce dersin amacı ve dönem boyunca işlenecek konular tanıtıldı, ardından algoritma tasarımının temelleri ele alındı. Bir algoritmanın doğru, kolay gerçeklenebilir, kolay anlaşılabilir ve kolay değiştirilebilir olması, ayrıca zaman ve bellek açısından verimli olması gerektiği vurgulandı. Algoritmanın ifade yolları ve bölümde kullanılan akış diyagramı notasyonu (IF'in iki kolu, FOR ve WHILE'ın çizim biçimi) ile iyi C programlama kuralları hatırlatıldı. Wirth'ün "Programlar = Algoritmalar + Veri Yapıları" tanımından yola çıkılarak temel veri yapıları ve günlük hayattaki kullanımları, sıralama ve arama algoritmalarının sınıflandırması konuşuldu.

Dersin ikinci yarısında bubble sort ile selection sort akış diyagramlarıyla birlikte ayrıntılı işlendi. Bubble sort'ta iç döngü sınırının $N-2-I$'ye indirilmesi ve bir bayrakla sıralı girdide erken durulması gibi iyileştirmeler gösterildi; en kötü durumun bu iyileştirmeyle değişmediği belirtildi. Selection sort'un tur başına tek takas yaparak bellek erişimini azalttığı görüldü. Sonraki derslerde insertion sort, ikili arama dahil arama algoritmaları, algoritma analizinin temelleri, büyüme derecesi ve Big-O gösterimi ile bir algoritmanın adım adım nasıl daha verimli hâle getirilebileceği konuşulacaktır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
