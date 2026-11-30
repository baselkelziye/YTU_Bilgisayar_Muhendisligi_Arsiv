# Ders 8 Çalışma Özeti

## Genel Konular

- İki sıralı diziyi birleştirme (merge)
  - Problem: m elemanlı sıralı A dizisi ile n elemanlı sıralı B dizisinden, yine sıralı ve m + n elemanlı bir C dizisi elde etmek. Örnek: A = [2, 6, 9, 10, 13, 15], B = [1, 3, 5, 7] (ekrandan, 00:35:00).
  - Basit çözüm: iki diziyi tek diziye kopyalayıp sıralamak. Maliyet $(m+n) + (m+n)\log_2(m+n)$ olur; bu çözüm dizilerin zaten sıralı olduğu bilgisini kullanmaz.
  - Hedef: her iki dizinin üstünden yalnız bir kez geçerek $m + n$ karmaşıklıkta birleştirmek.
  - Elle çözüm: iki dizinin o anki ilk elemanları karşılaştırılır, küçük olan C'ye yazılır ve o dizide bir sonraki elemana geçilir. Bir dizi bitince diğerinin kalanı olduğu gibi kopyalanır. Sonuç: 1, 2, 3, 5, 6, 7, 9, 10, 13, 15.
  - Akış diyagramı (ekrandan, 00:35:00): m, n ve diziler okunur; i = 1, j = 1; k = 1'den m + n'e kadar bir döngüde `A[i] > B[j]` sorulur. Doğruysa `C[k] = B[j]; j = j + 1`, yanlışsa `C[k] = A[i]; i = i + 1`.
  - Sorun: bir dizi bittiğinde indis dizinin dışına (örneğin B'nin n+1. gözüne) çıkar ve bellekte ne varsa onunla karşılaştırma yapılır.
  - Çözüm: gözcü (sentinel) değer. $A[m+1]$ ve $B[n+1]$ gözlerine "sonsuz", pratikte eleman tipinin alabileceği en büyük değer yazılır. Böylece biten dizinin gözcüsü hiçbir zaman küçük çıkmaz ve diğer dizinin kalanı sırayla C'ye aktarılır.
  - Eşit elemanlar sorun çıkarmaz: koşul yanlış olur, önce A'daki eleman, sonraki adımda B'deki eşit eleman yazılır.
- Arama ve sıralılık kontrolünün karmaşıklığı
  - Sırasız dizide eleman arama dizinin eleman sayısına bağlıdır (N); sıralı dizide ikili arama (binary search) ile $\log_2 N$ olur.
  - Dizinin sıralı olup olmadığını bulmak: `A[i] < A[i+1]` koşulu sağlandıkça `while` ile ilerlenir; döngüden dizinin sonuna gelmeden çıkıldıysa dizi sıralı değildir. Karmaşıklık N'dir.
- Dizide değerleri sayma (frekans dizisi)
  - Yalnız 1 ve 2 içeren dizide birlerin ve ikilerin sayısı tek döngü ve tek `if` ile bulunur; 1 değilse zaten 2'dir (ekrandan, 00:45:00).
  - 1, 2, 3 olursa iç içe iki `if` gerekir; üçlerin sayısı aslında $N - \text{bir} - \text{iki}$ olarak da hesaplanabilir.
  - 1'den 9'a kadar değerlerde her değer için ayrı `if` yazmak ölçeklenebilir değildir (100 değer için 100 `if`).
  - Çözüm: sayaçları bir B dizisinde tutmak. B[k], k değerinin kaç kez geçtiğini gösterir ve `if` yerine tek satır yeterlidir: `B[A[i]] = B[A[i]] + 1` (ekrandan, 01:10:00).
  - Örnek: A = [3, 4, 2, 2] için i = 1'de B[3], i = 2'de B[4], i = 3'te B[2] artar (ekrandan, 01:10:00).
  - B dizisinin bütün elemanları başta sıfırlanmalıdır; yoksa bellekte kalan değerler artırılır.
- Frekans dizisiyle seçim problemleri
  - Sürüm 1: V seçmen, N parti; A[i], i. seçmenin oy verdiği partinin numarasıdır. Frekans dizisi B kurulur, B'nin en büyük elemanının indisi kazanan partidir.
  - Sürüm 2: her seçmen 3 partiye oy verir. Oylar 3 satır, V sütunluk bir matriste tutulur; $A[i][j]$, i. satırın j. gözüdür (ekrandan, 01:35:00).
    - B sıfırlanır; i = 1..3 ve j = 1..V iç içe döngülerinde `B[A[i][j]] = B[A[i][j]] + 1` yapılır (ekrandan, 01:35:00).
    - En büyük bulma: `max = B[1]; maxi = 1`; i = 2..N için `max < B[i]` ise `max = B[i]; maxi = i`. Çıktı `max` değil `maxi`'dir, çünkü kazananı en büyük oyun indisi gösterir (ekrandan, 01:35:00).
  - Sürüm 3: her seçmen her partiye 1 ile 10 arasında puan verir. Matriste satırlar partiler, sütunlar seçmenler olursa B'nin i. elemanı $A[i][j]$ kadar artırılır: `B[i] = B[i] + A[i][j]`. En büyük bulma kısmı değişmez. Üçüncü bir boyuta gerek yoktur.
- Saymaya dayalı doğrusal sıralama (Linear sort with counting)
  - Temel fikir: "Benden küçük k eleman varsa benim yerim k + 1'dir" (ekrandan, 01:50:00).
  - Örnek: A = [3, 2, 4, 5, 1] için her elemandan küçük eleman sayısı C = [2, 1, 3, 4, 0]; yerleştirme kuralı $B[C[i]+1] = A[i]$ ile B = [1, 2, 3, 4, 5] olur (ekrandan, 02:00:00).
  - Algoritma: C sıfırlanır; i = 1..N ve j = 1..N iç içe döngülerinde `A[i] > A[j]` ise `C[i] = C[i] + 1`. Yerleştirme ayrı bir döngüde ya da iç döngü bittiği anda yapılabilir. İkinci durumda C dizisi yerine tek bir sayaç değişkeni de yeterlidir.
  - Hızlandırma: iç döngü i'den sonra başlatılır; `A[i] > A[j]` ise C[i], değilse C[j] artırılır (ekrandan, 02:05:00). Karşılaştırma sayısı $N^2$'den $N^2/2$'ye iner; yalnız sabit bir çarpanlık kazançtır.
  - Tekrarlayan elemanlarda aynı değerler aynı göze yazılır; B'de eleman eksik kalır.
- Değer aralığına dayalı sıralama (derste "ne yapıyor" sorusu)
  - Algoritma (ekrandan, 02:15:00): T = 10; K[1..T] sıfırlanır; her eleman için `K[A[i]] = 1`; j = 1 ile i = 1..T taranır, `K[i] ≠ 0` ise `B[j] = i; j = j + 1`.
  - A = [3, 9, 2, 6, 5] için B = [2, 3, 5, 6, 9] olur; algoritma diziyi sıralar.
  - Doğru çalışması için T en az dizideki en büyük değer olmalıdır. Karmaşıklık iç içe döngü olmadığı için $N + \max(A)$ mertebesindedir.
  - T ≈ N ise sıralama N karmaşıklıktadır; bu, $N\log_2 N$ (quicksort) ve $N^2$ (bubble sort) karşısında çok iyidir (ekrandan, 02:20:00).
  - Eksikleri: T, N'den çok büyükse (örneğin bir eleman 5 milyon) hem süre hem K dizisinin belleği büyür; karmaşıklık dizinin içeriğine bağlıdır; tekrarlayan elemanlar kaybolur; negatif sayılar ayrıca ele alınmalıdır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Önce kendi başına çözmek
  - Soruların çözümü birçok yerde bulunabilir, ama ileride çözümü bilinen problemlerle karşılaşılmayacaktır. Kendi çözümünü geliştirmek, daha kötü olsa bile, en çok katkıyı sağlar.
- Sıralı olma bilgisini kullanmak
  - Birleştirmede diziler sırasız olsaydı da çalışacak bir çözüm, eldeki bilgiyi boşa harcar; sıralılık kullanılınca maliyet $m+n$'e iner.
- Dizinin sınırı dışına çıkmak
  - Kontrol konmazsa bir dizi bittiğinde bellekteki rastgele değerle karşılaştırma yapılır ve sonuç bozulur. Gözcü değer bu sorunu çözer.
- Sayaçları sıfırlamak
  - Artırarak doldurulan her dizi (frekans dizisi, C dizisi, K dizisi) başta sıfırlanmalıdır.
- Değer ile indisi karıştırmamak
  - En büyük elemanın kendisi (`max`) ile kaçıncı eleman olduğu (`maxi`) farklı şeylerdir; seçimi kazanan partiyi `maxi` verir.
- Sabit çarpanlık hızlanma ile karmaşıklık değişimi farklıdır
  - $N^2$'den $N^2/2$'ye inmek ya da `if` sayısını azaltmak karmaşıklığı değiştirmez; $N$'den $\log_2 N$'e inmek gerçek bir iyileşmedir.
- Algoritmaları C ile denemek
  - Tahtada tasarlanan algoritmaların C kodu yazılıp çalıştırılmalı, tasarımın gerçekten beklendiği gibi çalıştığı görülmelidir.
- İçeriğe bağlı algoritmalar
  - Değer aralığına dayalı sıralama, dizinin içeriği hakkında güvenilir bir varsayım yoksa kullanılmamalıdır; beklenmedik bir girdi belleği ve süreyi patlatabilir.

## Kısa Tekrar Notları

- İki sıralı dizi $m + n$ adımda birleştirilir; küçük olan C'ye yazılır, o dizinin indisi artar.
- Gözcü değer: $A[m+1] = B[n+1] = $ tipin en büyük değeri.
- Sırasız dizide arama N, sıralı dizide ikili arama $\log_2 N$; sıralılık kontrolü N.
- Frekans dizisi: `B[A[i]] = B[A[i]] + 1`; B başta sıfırlanır.
- Seçim: frekans dizisinin en büyük elemanının indisi kazananı verir; çıktı `maxi`.
- Puanlı seçimde `B[i] = B[i] + A[i][j]`.
- Doğrusal sıralama: k küçük eleman varsa yer k + 1; $B[C[i]+1] = A[i]$; karmaşıklık $N^2$, iyileştirmeyle $N^2/2$.
- K dizisi ile sıralama: karmaşıklık $N + \max(A)$; T ≈ N ise N.
- Tekrarlayan elemanlar her iki sayma tabanlı sıralamada da sorun çıkarır.

## Detaylı Açıklamalar

Ders Zoom üzerinden, beyaz tahta paylaşılarak yürütüldü ve bütün algoritmalar akış diyagramı olarak çizildi. İlk problem iki sıralı dizinin birleştirilmesiydi. Dizileri tek diziye kopyalayıp iyi bir sıralama algoritmasıyla sıralamak $(m+n) + (m+n)\log_2(m+n)$ maliyetlidir ve dizilerin sıralı olduğunu hiç kullanmaz. Elle yapılan işlem algoritmaya çevrildiğinde her dizi için bir indis (i ve j) gerekir; bu indisler tahtada "artık bununla işim bitti" diye üstü çizilen elemanları temsil eder. k = 1'den m + n'e kadar dönen döngüde `A[i] > B[j]` ise C[k] = B[j] yazılır ve j artırılır, değilse C[k] = A[i] yazılır ve i artırılır. Döngü tam m + n kez döndüğü için k ayrıca artırılmaz. Bu ilk sürümde bir dizi bitince indis dizinin dışına çıkar; çözüm olarak her dizinin sonuna "sonsuz" yerine geçen bir gözcü değer konur. Bir öğrencinin önerdiği, küçük dizi bitince kalanı doğrudan kopyalayan `while` sürümü `if` sayısını azaltır, ancak hangi dizinin önce biteceğini anlamak için son elemanların karşılaştırılması gerekir ve karmaşıklık yine $m+n$ kalır.

İkinci bölümde frekans dizisi fikri geliştirildi. Yalnız 1 ve 2 içeren bir dizide sayma tek `if` ile yapılır; değer kümesi büyüdükçe `if` zinciri uzar ve ölçeklenmez. Değerlerin sayılarını dokuz ayrı değişken yerine bir B dizisinde tutmak bellekten kazandırmaz, ama `if` zincirini `B[A[i]] = B[A[i]] + 1` satırına indirir: değer, doğrudan sayacın indisi olur. A = [3, 4, 2, 2] örneğinde sırasıyla B[3], B[4], B[2] ve yine B[2] artar. Bir öğrencinin önerdiği mod alma bu durumda değeri değiştirmediği için gereksiz bulundu.

Bu fikir seçim problemlerine uygulandı. Tek oylu seçimde frekans dizisinin en büyük elemanının indisi kazananı verir. Üç oylu seçimde oylar 3 × V'lik bir matristedir; iç içe iki döngüde `B[A[i][j]]` artırılır. En büyük bulma `max = B[1], maxi = 1` ile başlar ve 2'den N'e kadar sürer; derste en çok tartışılan nokta çıktının `max` değil `maxi` olmasıydı. Puanlı seçimde değer artık parti numarası değil puan olduğu için artırılacak göz, satırın gösterdiği partidir ve artış miktarı puanın kendisidir: `B[i] = B[i] + A[i][j]`. Matrisin satır ve sütun anlamı nasıl seçilirse $A[i][j]$'nin yorumu da ona göre değişir.

Son iki konu sayma tabanlı sıralamalardı. Linear sort with counting, her eleman için ondan küçük elemanları sayar (C dizisi) ve elemanı $C[i]+1$. göze koyar; karmaşıklık $N^2$'dir ve iç döngüyü i'den başlatıp karşılaştırmanın iki tarafını da güncellemek bunu yalnız yarıya indirir. Derste bir öğrencinin sorusuyla tekrarlayan elemanların aynı göze yazıldığı ve B'nin eksik kaldığı gösterildi. Son olarak hoca ne yaptığını söylemeden bir algoritma çizdi: değer aralığı kadar bir K dizisi sıfırlanır, her değerin gözü işaretlenir ve K baştan sona taranarak işaretli indisler sırayla B'ye yazılır. Bu bir sıralamadır ve karmaşıklığı $N + \max(A)$'dır; değerler N'e yakınsa doğrusal zamanda sıralar, ama değerler büyükse süre ve bellek içerikle birlikte büyür, tekrarlar kaybolur.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
