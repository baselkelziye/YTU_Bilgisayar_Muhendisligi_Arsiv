# Ders 6 Lab Genişletilmiş Notu: Sıralama Karmaşıklığı, Yığın ve Kuyruk Quiz Soruları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Oturumun yapısı ve quizin kapsamı
- 2. Sıralı ve ters sıralı dizilerde sıralama algoritmaları
- 3. Yığınla parantez dengesi kontrolü
- 4. Yığında bulunabilecek en fazla eleman
- 5. Dizi kuyruğun dolma koşulu
- 6. İki yığınla kuyruk gerçekleştirme
- Örnek Sorular
- Dersin Toparlaması

## 1. Oturumun yapısı ve quizin kapsamı

Bu uygulama oturumunda yeni bir konu anlatılmadı. Önceki haftalarda işlenen karmaşıklık analizi, sıralama algoritmaları, yığın (stack) ve kuyruk (queue) konularını ölçen altı soruluk kısa bir quiz yapıldı, ardından sorular ekranda tek tek açılarak çözüldü. Hocanın belirttiğine göre soruların hepsi derste anlatılanlardan seçilmişti; amaç bilgiyi hızlı düşünerek kullanmaktı. Soruların bir kısmı çoktan seçmeli, bir kısmı kısa cevaplıydı.

Hoca soruların zorluk dağılımını da yorumladı: ilk soru (sıralama karmaşıklığı) ve son soru (iki yığınlı kuyruk) en çok düşünme gerektirenlerdi. Son soru, verilen kodu analiz ederek push ve pop işlemlerinin en az ve en çok kaç kez yapılabileceğini, yani uç durumları saymayı ölçmek için hazırlanmıştı. Kod da soruda verildiği için kod yazmak beklenmiyordu; algoritma yazdıran soruların ödevlerde geleceği söylendi.

Hoca ayrıca iki yığınla kuyruk gerçekleştirmenin derste işlenmediğini, yapılabileceğinin söylendiğini ve quizde sözde kodunun (pseudo-code) verildiğini; tersinin de mümkün olduğunu, yani bir yığının kuyruklarla da gerçeklenebileceğini hatırlattı.

## 2. Sıralı ve ters sıralı dizilerde sıralama algoritmaları

### 2.1 Sorunun kurgusu

İlk soruda (ekrandan, 00:35:00) küçükten büyüğe sıralı olduğu bilinen bir "A" dizisi ile büyükten küçüğe sıralı olduğu bilinen bir "B" tamsayı dizisi verilir. Hoca örnek olarak A'yı 1, 2, 3, 5, 8; B'yi 8, 5, 3, 2, 1 diye düşündü. Seçmeli (selection), kabarcık (bubble) ve eklemeli (insertion) sıralama algoritmalarının her iki diziyi de küçükten büyüğe sıraladığında çalışma zamanı mertebesinin, eleman sayısı $n$'e bağlı olarak Büyük-O cinsinden yazılması istenir. Bu algoritmalar dersin ilk haftalarında tartışılmıştı.

Hoca, öğrencilerin büyük kısmının her yere doğrudan $n^2$ yazıp geçtiğini, oysa girdinin düzenine bakmak gerektiğini söyledi.

### 2.2 Seçmeli sıralama

Seçmeli sıralama, dizinin kalan bölümündeki en küçük elemanı bulmak için iç içe iki döngüyle her zaman bütün karşılaştırmaları yapar. Hoca bunu "körlemesine gitmek" diye nitelendirdi: dizi zaten sıralı olsa bile algoritma bunu fark etmez ve karşılaştırmaların hepsini tek tek yapar. Bu yüzden A dizisinde de B dizisinde de çalışma zamanı $O(n^2)$'dir.

> **Hocanın vurgusu:** Seçmeli sıralama hem en iyi hem en kötü durumda her zaman $n^2$ mertebesindedir; çünkü dizi doğru sıralı olsa bile bütün karşılaştırmaları teker teker yapar.

### 2.3 Kabarcık sıralama

Hoca derste bu algoritmaların $\Theta$ ve $\Omega$ anlamında da tartışıldığını, ama bu soruda özellikle Büyük-O ile mertebe istediğini belirtti. Sıralı bir dizi kabarcık sıralamayla işlendiğinde $n$ mertebesinde karşılaştırma yapılır; tam olarak $n$ tane değil, katsayısı ne olursa olsun $n$ ile orantılı sayıda. Bu yüzden A dizisi için cevap $O(n)$'dir. Ters sıralı B dizisinde ise her eleman en uca kadar taşınmak zorunda kaldığından $n^2$ mertebesinde karşılaştırma ve yer değiştirme gerekir; cevap $O(n^2)$'dir.

> **Ek bilgi (derste anlatılmadı):** Kabarcık sıralamanın sıralı dizide $O(n)$ sürmesi, bir geçişte hiç yer değiştirme yapılmazsa algoritmayı durduran "değişiklik oldu mu" bayraklı sürüm için geçerlidir. Bayraksız sürüm sıralı dizide de bütün geçişleri yapar ve $O(n^2)$ karşılaştırma harcar.

### 2.4 Eklemeli sıralama

Eklemeli sıralamada da durum benzerdir. Sıralı dizi bu algoritmaya verildiğinde her yeni eleman yalnız bir kez solundakiyle karşılaştırılır; hiçbir kaydırma ya da yer değiştirme (swap) yapılmaz. Toplam iş $n$ mertebesindedir, yani A için $O(n)$. Ters sıralı dizi ise eklemeli sıralamanın en kötü durumudur: her yeni eleman dizinin en başına kadar kaydırılır ve iş $O(n^2)$ olur.

Hoca soruyu sade tutmak için $3n$, $5n$ ya da $3n+7$ gibi tam ifadeler değil yalnız mertebe istediğini, bu yüzden cevabın $O(\cdot)$ biçiminde yazılması gerektiğini söyledi.

### 2.5 Büyük-O ile küçük-o farkı

Bazı cevaplarda büyük O yerine küçük o yazıldığı görüldü. Hoca bunun önemli olduğunu, çünkü küçük-o notasyonunun başka bir şey olduğunu hatırlattı: küçük-o'da eşitlik durumları farklıdır, bu yüzden büyük-O ile küçük-o birbirinin yerine kullanılamaz.

> **Ek bilgi (derste anlatılmadı):** $f(n) = O(g(n))$, $f$'nin $g$'den asimptotik olarak hızlı büyümediğini (eşit hızla büyüyebileceğini) söyler. $f(n) = o(g(n))$ ise $f$'nin $g$'den kesinlikle yavaş büyüdüğünü, yani $f(n)/g(n) \to 0$ olduğunu söyler. Örneğin $n = O(n)$ doğrudur ama $n = o(n)$ yanlıştır.

### 2.6 Özet tablo

| Algoritma | A (sıralı) | B (ters sıralı) |
|---|---|---|
| Seçmeli sıralama | $O(n^2)$ | $O(n^2)$ |
| Kabarcık sıralama | $O(n)$ | $O(n^2)$ |
| Eklemeli sıralama | $O(n)$ | $O(n^2)$ |

## 3. Yığınla parantez dengesi kontrolü

### 3.1 Kod

İkinci soruda kod bloğu parantezlerinin dengeli olup olmadığını kontrol eden bir C kod parçası verilir (ekrandan, 00:40:00). Derste parantez eşleştirme (validasyon) fonksiyonuna ihtiyaç duyulacağı konuşulmuştu; quiz hızlı olsun diye burada yalnız küme parantezi işlenir.

```c
/* i, n, input, stack değişkenleriyle push, pop, isEmpty fonksiyonlarının düzgün tanımlandığını varsayın */
...
for (i=0; i<n; i++){
  if (input[i] == '{' )
    push(1);
  else if ( input[i] == '}' && !isEmpty() )
    pop();
  else
    printf("Kod bloklari dengesiz.\n");
}
...
```

Soru, aşağıdaki girdilerden hangisinde programın hatayı bulamayacağını sorar: `{}}{{}`, `{{}}}{}`, `{{{}}{}}}`, `{{{}}`, `{{}{}}}`.

### 3.2 Şıklara bakarak hızlı çözüm

Hoca önce kodu bile incelemeden şıklardan cevaba gidilebileceğini gösterdi. Açılış ve kapanış parantezleri sayıldığında yalnız bir şıkta açılış parantezi kapanıştan fazladır; diğer bütün şıklarda kapanış parantezi fazladır. Kapanış fazla olan girdilerde bir noktada yığın boşken `}` gelir; `!isEmpty()` koşulu sağlanmaz, `else` dalına girilir ve hata mesajı basılır. Demek ki program bu girdilerde hatayı yakalar, açılışı fazla olan girdide ise yakalayamaz. Cevap `{{{}}`'dir.

### 3.3 Hatanın sebebi

Aynı sorunun ikinci kısmı, kodun bu hatayı neden bulamadığını sorar (ekrandan, 00:40:00; doğru şık "Döngünün sonunda Stack boş mu kontrolü yapılmaması"). Hoca `{{{}}` girdisini adım adım izledi: birinci, ikinci ve üçüncü açılış parantezi yığına atılır; sonra iki kapanış gelir, üçüncü ve ikinci eleman yığından çekilir; `for` döngüsü biter ve program her şey düzgünmüş gibi devam eder. Oysa yığında hâlâ bir eleman vardır, yani açılış ve kapanış sayıları arasında dengesizlik vardır.

Kapanış fazla olduğunda hata döngü içinde yakalanır; açılış fazla olduğunda ise fazlalık yığında kalır ve ancak döngü bittiğinde yığının boş olup olmadığına bakılarak anlaşılabilir. Bu kodda o kontrol olmadığı için hata gözden kaçar. Düzeltme, döngüden sonra yığın boş değilse de "dengesiz" mesajı vermektir.

## 4. Yığında bulunabilecek en fazla eleman

### 4.1 Parantez kontrolünde

Üçüncü soru, parantezlerin dengeli olup olmadığı yığınla kontrol edilirken, herhangi bir sırada 3 açılış ve 4 kapanış parantezi içeren (yani yanlış olduğu bilinen) bir girdide, herhangi bir anda yığında bulunabilecek en fazla parantez sayısını sorar (derste sözlü, 00:41:37). Cevap 3'tür. Sebebi, yığına yalnız açılış parantezlerinin atılmasıdır; ikinci sorudaki kodda da görüldüğü gibi yalnız açılış parantezinde push yapılır, kapanış parantezleri yığında tutulmaz. Bu yüzden yığın en fazla açılış parantezi sayısı kadar büyüyebilir; bu da üç açılışın art arda geldiği durumdur.

### 4.2 Infix'ten postfix'e çeviride

Dördüncü soruda bir infix ifade verilir ve yığın kullanılarak postfix'e çevrilmek istenir; herhangi bir anda yığında bulunabilecek en fazla operatör sayısı sorulur (derste sözlü, 00:42:37). Doğru cevap 4 olarak verildi. Bunu bulmak için çevirme algoritmasını ifade üzerinde işletmek gerekir: işlenen (operand) doğrudan çıktıya yazılır; gelen operatör yığının tepesindekinden yüksek öncelikliyse yığına atılır, değilse yığındaki yüksek öncelikli operatör çıkarılıp çıktıya yazılır ve yenisi konur. Açılış parantezi de yığına atılır ve kapanış parantezi geldiğinde yığından çıkarılır; bu yüzden soruda parantez de operatör sayılır. Hoca bu ayrıntının derste adım adım gösterildiğini hatırlattı.

<!-- BELİRSİZ: sorudaki infix ifade ve adım adım çözümü kayıtta yok; hoca soruyu sözlü çözmedi, derste aynı türden bir örnek işlendiğini söyledi. Bu soruya ait kare de yok. -->

## 5. Dizi kuyruğun dolma koşulu

Beşinci soru, `MAXSIZE` boyutunda dizi ile gerçeklenmiş bir kuyruğun ne zaman dolu olduğunu sorar (ekrandan, 00:50:00). Şıklar şunlardır: `rear = MAXSIZE-1`, `front = rear+1`, `rear = front`, `front = (rear + 1) % MAXSIZE`, `rear = (front + 1) % MAXSIZE`.

Hoca bunu en kolay soru olarak niteledi. Cevap `rear = MAXSIZE-1`'dir: `rear` dizinin son indisine ulaştığında kuyruk dolmuştur. `rear = front` dolma değil, tanıma uymayan bir durumdur; `front = rear+1` anlamsız bir tanımdır. Mod alan şıklar ise soruda dairesel kuyruk söz konusu olmadığı için uygun değildir.

> **Ek bilgi (derste anlatılmadı):** Dairesel kuyrukta bir hücre boş bırakılarak "dolu" koşulu genellikle `(rear + 1) % MAXSIZE == front` diye yazılır; bu şık düz kuyruk için değil, dairesel kuyruk için anlamlıdır.

## 6. İki yığınla kuyruk gerçekleştirme

### 6.1 Sözde kod

Altıncı soruda bir q kuyruğu iki yığın (`s1`, `s2`) kullanılarak gerçeklenir (ekrandan, 00:45:00):

```text
enqueue(x)
  push(s1, x)
end enqueue

int dequeue()
  if ( isEmpty(s2) )
    if ( isEmpty(s1) )
      print "queue is empty";
      return -1;
    else while (! isEmpty(s1))
      x = pop(s1)
      push(s2, x)
    end while
    end if
  end if
  x = pop(s2);
  return x;
end dequeue
```

Hoca işleyişi şöyle anlattı: kuyruğa eklenen elemanlar `s1`'de tutulur. Dequeue sırasında `s2` boşsa ve `s1` de boşsa kuyrukta hiçbir şey yoktur. `s2` boşken `s1`'de eleman varsa, `s1`'deki bütün elemanlar pop edilip `s2`'ye push edilir; böylece sıraları ters döner ve en önce eklenen eleman `s2`'nin tepesine gelir. Sonra `s2`'den pop edilerek eleman döndürülür. `s2`'ye taşınan diğer elemanlar sonraki dequeue işlemleri için orada bekler.

### 6.2 Push ve pop sayılarının sınırları

Soru şudur: boş bir q kuyruğu ile başlayarak $n$ adet enqueue ve $m$ adet ($m \le n$) dequeue işlemi rastgele sırada yapılıyor. Push işlemi sayısı $A$, pop işlemi sayısı $B$ ise hangisi tüm $m$ ve $n$ değerleri için doğrudur? Şıklar (ekrandan, 00:45:00):

- $2m \le A < 2n$ ve $2m \le B \le 2n$
- $n+m \le A < 2n$ ve $2m \le B \le 2n$
- $2m \le A \le m+n$ ve $2m \le B < m+n$
- $2m \le A < 2n$ ve $2m \le B \le n+m$
- $n+m \le A < 2n$ ve $2m \le B \le n+m$

Hocanın çözüm yolu şöyleydi. Önce push sayısına bakılır: $n$ tane enqueue vardır ve her enqueue bir push yapar, yani $n$ push kesindir. Dequeue edilen her eleman `s1`'den `s2`'ye taşınmak zorundadır, bu da her biri için bir push daha demektir; en az $m$ ek push gerekir. Bazı durumlarda dequeue edilmeyen elemanlar da `s2`'ye taşınır. Bu yüzden $A$ en az $n+m$'dir ve hiçbir eleman iki kez taşınmadığı için $2n$'yi aşamaz. Pop sayısında da benzer düşünülür: dequeue edilen her eleman bir kez `s1`'den, bir kez `s2`'den pop edilir; bu en az $2m$ eder, taşınan bütün elemanlar sayıldığında en çok $n+m$ olur.

Bu analizi toplu yazmak için taşınan eleman sayısına $k$ denirse $m \le k \le n$ olur ve

$$A = n + k, \qquad B = k + m$$

bulunur. Buradan $n+m \le A \le 2n$ ve $2m \le B \le n+m$ çıkar (ara adım eklendi). Formda doğru olarak işaretlenen şık sonuncusu, yani "$n+m \le A < 2n$ ve $2m \le B \le n+m$" idi.

> **Ders sonrası not:** $A$ için üst sınır kesin eşitsizlik değil, eşitliklidir. Örneğin $n$ eleman enqueue edildikten sonra tek bir dequeue yapılırsa ilk dequeue bütün $n$ elemanı `s2`'ye taşır ve $A = 2n$ olur. Bu yüzden doğrusu $n+m \le A \le 2n$'dir; bu durum bütün $n \le 6$ değerleri için python benzetimiyle denetlendi. Hoca da çözüm sırasında $A$'nın en fazla $m+n$ olabileceğini söyledi; doğrusu $n+m$'in alt sınır, $2n$'in üst sınır olmasıdır.

### 6.3 Sorudaki eşitlik tartışması

**Soru:** $A$ için $n+m$ yerine $2m$ yazan şık da doğru sayılmaz mı? $m \le n$ olduğuna göre $2m \le n+m$, yani $n+m \le A$ doğruysa $2m \le A$ de doğrudur.

**Cevap:** Hoca bunun doğru olduğunu kabul etti; o şık da her durumda sağlanır. Ancak beklenen, uç noktaları veren sıkı sınırdı (tight bound): $n$ enqueue her durumda $n$ push gerektirdiğinden asıl tanım $n+m$'dir. Hoca, alt sınır için 0, üst sınır için en büyük tamsayı yazılsaydı her şeyi kapsayan bir şıkkın da "doğru" olacağını, ama sorunun amacının bu olmadığını örnek verdi.

**Soru:** $B$ için $\le 2n$ yazan şık da doğru olmaz mı? $n+m \le 2n$ olduğuna göre.

**Cevap:** Hoca bunu da kabul etti; $n$ en büyük değer olduğu için $B \le n+m$ doğruysa $B \le 2n$ de doğrudur. Şıklarda "küçük eşit" kullanıldığı için birden çok şık her durumda doğru hale geliyordu; yalnız "küçük" kullanılsaydı bu olmayacaktı. Hoca şıkları yazarken eşitliği koymasının buna yol açtığını söyledi.

> **Ek bilgi (derste anlatılmadı):** İki yığınlı kuyrukta her eleman en çok bir kez `s1`'e push, bir kez `s1`'den pop, bir kez `s2`'ye push ve bir kez `s2`'den pop edilir. Bu yüzden tek bir dequeue $O(n)$ sürebilse de $n$ işlemlik bir dizinin toplam maliyeti $O(n)$'dir; işlem başına amortize maliyet $O(1)$ olur.

## Örnek Sorular

### Soru 1 (ekrandan, 00:35:00)

Küçükten büyüğe sıralı olduğu bilinen "A" ile büyükten küçüğe sıralı olduğu bilinen "B" tamsayı dizileri veriliyor. Aşağıda verilen sıralama algoritmalarının, her iki diziyi de (A ve B) küçükten büyüğe sıraladıklarında elde edilecek çalışma zamanı mertebesini, eleman sayısı $n$'e bağlı olarak Büyük-O cinsinden ifade ediniz: seçmeli sıralama, kabarcık sıralama, eklemeli sıralama.

> **Çözüm (derste verildi):** Seçmeli sıralama A için $O(n^2)$, B için $O(n^2)$. Kabarcık sıralama A için $O(n)$, B için $O(n^2)$. Eklemeli sıralama A için $O(n)$, B için $O(n^2)$. Seçmeli sıralama girdiden bağımsız olarak bütün karşılaştırmaları yapar; diğer ikisi sıralı dizide doğrusal, ters sıralı dizide karesel iş yapar.

### Soru 2 (ekrandan, 00:40:00)

Bölüm 3.1'deki parantez kontrol kodu verildiğinde: (a) Aşağıdakilerden hangisinde program hatayı bulamaz? `{}}{{}`, `{{}}}{}`, `{{{}}{}}}`, `{{{}}`, `{{}{}}}`. (b) Kodun hatayı bulamamasının sebebi nedir? (Şıklardan ikisi: "Döngünün sonunda Stack boş mu kontrolü yapılmaması", "Pop edilen parantezin test edilmemesi".)

<!-- BELİRSİZ: (b) şıkkının diğer seçenekleri karede kesik, okunmuyor. -->

> **Çözüm (derste verildi):** (a) `{{{}}`. Diğer bütün şıklarda kapanış parantezi fazladır ve yığın boşken `}` geldiği an hata basılır; bu girdide ise döngü sonunda yığında bir eleman kalır ve fark edilmez (python ile beş şık tek tek izlenerek denetlendi). (b) Döngünün sonunda yığının boş olup olmadığı kontrol edilmiyor.

### Soru 3 (derste sözlü, 00:41:37)

Parantezlerin dengeli olup olmadığı yığınla kontrol ediliyor. Herhangi bir sırada 3 açılış ve 4 kapanış parantezi içeren bir girdide, herhangi bir anda yığında bulunabilecek en fazla parantez sayısı kaçtır?

> **Çözüm (derste verildi):** 3. Yığına yalnız açılış parantezleri atılır; en kötü durum üç açılışın art arda geldiği sıradır. (Bütün sıralamalar python ile denenerek denetlendi.)

### Soru 4 (derste sözlü, 00:42:37)

Bir infix ifade veriliyor ve yığın kullanılarak postfix'e dönüştürülmek isteniyor. Herhangi bir anda yığında bulunabilecek en fazla operatör sayısı kaçtır? (Parantez de operatör sayılır.)

<!-- BELİRSİZ: sorudaki infix ifade kayıtta okunmuyor; yalnız cevap söylendi. -->

> **Çözüm (derste verildi):** 4. İfade üzerinde çevirme algoritması adım adım işletilerek bulunur; açılış parantezi de yığına girdiği için sayılır.

### Soru 5 (ekrandan, 00:50:00)

`MAXSIZE` boyutunda bir kuyruk ne zaman dolar? Şıklar: `rear = MAXSIZE-1`, `front = rear+1`, `rear = front`, `front = (rear + 1) % MAXSIZE`, `rear = (front + 1) % MAXSIZE`.

<!-- BELİRSİZ: soru metninin tam hali karede görünmüyor; şıklar ve cevap karede, soru altyazıdan kuruldu. -->

> **Çözüm (derste verildi):** `rear = MAXSIZE-1`. Düz dizi kuyrukta `rear` son indise ulaşınca kuyruk doludur; mod alan şıklar dairesel kuyruğa aittir.

### Soru 6 (ekrandan, 00:45:00)

Bölüm 6.1'deki iki yığınlı kuyruk verildiğinde: boş bir q kuyruğu ile başlayarak $n$ adet enqueue ve $m$ adet ($m \le n$) dequeue işlemi rastgele sırada yapılıyor. Push işlemi sayısı $A$, pop işlemi sayısı $B$ ise aşağıdakilerden hangisi tüm $m$ ve $n$ değerleri için doğrudur? (Şıklar Bölüm 6.2'de.)

> **Çözüm (derste verildi):** İşaretlenen cevap "$n+m \le A < 2n$ ve $2m \le B \le n+m$" idi. Taşınan eleman sayısı $k$ ($m \le k \le n$) ile $A = n+k$, $B = k+m$ olur. Derste eşitlikler yüzünden "$2m \le A$" ve "$B \le 2n$" içeren şıkların da her durumda doğru olduğu kabul edildi.

> **Ders sonrası not:** $A = 2n$ olabildiği için (ör. $n$ enqueue ardından tek dequeue) doğru üst sınır $A \le 2n$'dir; kesin "$<$" içeren şıkların hiçbiri her durumda doğru değildir. Bunu büyük olasılıkla şıklardaki eşitsizlik işaretlerinin karışması açıklar; derste de soru bu yüzden tartışıldı.

## Dersin Toparlaması

Bu oturumda karmaşıklık analizi, yığın ve kuyruk konuları altı soruluk bir quiz üzerinden tekrar edildi. Sıralama sorusu, Büyük-O ile mertebe verirken girdinin düzenine bakmak gerektiğini gösterdi: seçmeli sıralama her durumda karesel, kabarcık ve eklemeli sıralama sıralı dizide doğrusaldır. Parantez kontrolü soruları yığının yalnız açılış parantezlerini tuttuğunu ve döngü sonunda yığının boş olup olmadığının mutlaka denetlenmesi gerektiğini öne çıkardı. Kuyruk soruları dizi kuyruğun dolma koşulunu ve iki yığınla kuyruk gerçekleştirmede her elemanın en çok bir kez taşındığını, buradan push ve pop sayıları için sıkı sınırlar çıkarılabileceğini gösterdi.

Bir sonraki teorik derste ağaç veri yapısına, ardından heap (öbek) veri yapısına ve heapsort gibi uygulamalarına geçileceği belirtildi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
