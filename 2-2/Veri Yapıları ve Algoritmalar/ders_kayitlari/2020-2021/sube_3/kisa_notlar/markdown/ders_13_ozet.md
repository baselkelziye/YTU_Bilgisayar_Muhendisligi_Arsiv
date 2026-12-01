# Ders 13 Çalışma Özeti

## Genel Konular

- Heap (yığın) ağacının tanımı
  - Heap ağacı önce bir complete binary tree (sola yaslı tam ikili ağaç) olmalıdır. Son seviye soldan sağa boşluksuz dolmayan bir ağaç heap olamaz (ekrandan, 00:15:00).
  - İkinci şart düzen kuralıdır. Max heap'te her ebeveyn çocuklarından büyük ya da eşittir: $A[\text{parent}(i)] \ge A[i]$. Min heap'te tersidir: $A[\text{parent}(i)] \le A[i]$ (ekrandan, 00:20:00).
  - Kural bütün ağaç ve bütün alt ağaçlar için geçerlidir. Bu yüzden max heap'te en büyük, min heap'te en küçük eleman köktedir.
  - Kural yalnız ebeveyn ile çocuk arasındadır. Bir alt seviyedeki her değerin üst seviyedeki her değerden küçük (ya da büyük) olması gerekmez. Min heap örneğinde 6, 5'in çocuğudur ve 7'den küçüktür.
- Heap'in dizide saklanması
  - Dizi 1. gözden başlatılırsa $i$. düğümün sol çocuğu $2i$, sağ çocuğu $2i+1$ gözündedir. Örnek dizi: `[_, 6, 4, 5, 3, 2, 0, 1]` (ekrandan, 00:25:00).
  - Complete binary tree olduğu için heap dizide hiç boşluk bırakmadan saklanır.
- Heapify (max heapify / min heapify)
  - Kuralı bozan bir düğümü, çocuklarından büyük olanla yer değiştirerek aşağı doğru iten özyinelemeli işlemdir (top-down heapify).
  - Örnek: kökü 4 olan ağaç `[4, 7, 8, 3, 2, 6, 5]`. 4 ile 8 yer değiştirir, sonra 4 ile 6 yer değiştirir. Sonuç `[8, 7, 6, 3, 2, 4, 5]` (ekrandan, 00:40:00).
  - İşlem yaprak düğüme ulaşınca durur. Yaprakta $2i$ ve $2i+1$ dizi boyutunu aştığı için hiçbir koşul sağlanmaz.
  - Min heapify'da yalnız değer karşılaştırmaları ters çevrilir (`<` yerine `>`), `largest` yerine `smallest` tutulur. `left <= N` ve `right <= N` sınır kontrolleri değişmez.
- Build max heap
  - Yaprakların kontrol edilmesine gerek yoktur. Yaprak olmayan son düğüm $\lfloor N/2 \rfloor$. düğümdür.
  - $i = N/2$'den 1'e kadar her düğüm için max heapify çağrılır. Sondan başlanır, çünkü alttaki büyük değer önce yukarı çıkarılmalıdır.
  - Örnek: `[5, 7, 6, 4, 8, 9, 1]` dizisi üç adımda `[9, 8, 6, 4, 7, 5, 1]` olur (ekrandan, 01:15:00).
- Heap ağacı işlemleri
  - Get max / get min: max heap'te maksimum kökte, $O(1)$. Max heap'te minimum yapraklardadır: $N/2+1$'den $N$'e kadar olan gözlere bakılır.
  - Insert: eleman dizinin sonuna (N+1. göz) konur, ebeveyninden büyük olduğu sürece yukarı taşınır (bottom-up heapify, up-heap). Yalnız ebeveynle karşılaştırılır, kardeşle karşılaştırmaya gerek yoktur.
  - Delete: silinecek düğüm son elemanla yer değiştirir, N bir azaltılır, yerine gelen eleman için top-down heapify yapılır.
  - Insert ve delete $O(\log n)$'dir. Uygulamaları: heapsort, priority queue (öncelikli kuyruk), k. en büyük/en küçük elemanı bulma.
- Heapsort
  - Kök (en büyük) son elemanla yer değiştirir, N bir azaltılır, kökte heapify yapılır. Bu işlem tekrarlanır.
  - Örnek: `[9, 6, 8, 2, 5, 7]` → `[2, 5, 6, 7, 8, 9]` (ekrandan, 02:15:00).
  - Karmaşıklık: $n$ kez yer değiştirme, her birinde en kötü $O(\log n)$ heapify, toplam $O(n \log n)$.
- Quiz sorularının çözümü
  - Pre-order gezinti, çemberde eleme ile başkan seçimi (dairesel bağlı liste), yığıtla kuyruk gerçekleme, yığıtla "casus kodu" çözme, doğru/yanlış soruları, döngüde işlem sayısı, labirent problemi, özyinelemeli bağlı liste fonksiyonu, dairesel kuyrukta ekleme ve arama karmaşıklıkları çözüldü.

## Hocanın Özellikle Vurguladığı Kısımlar

- Complete binary tree olmak heap için gereklidir ama yeterli değildir
  - Her complete binary tree heap değildir; ebeveyn-çocuk düzen kuralı da sağlanmalıdır.
- Heapify'da yer değiştirmek yerine indis saklamak
  - Önce sol çocuk, sonra sağ çocuk karşılaştırılır ve büyük olanın indisi `largest` değişkeninde tutulur. Sağ çocuk `dizi[i]` ile değil `dizi[largest]` ile karşılaştırılır. Yer değiştirme en sonda bir kez yapılır.
  - Özyinelemeli çağrı `largest` ile yapılır; yani hangi çocukla yer değiştirildiyse o taraftan aşağı inilir.
- Tek bir max heapify bütün ağacı düzeltmez
  - Max heapify yalnız bozan tek bir düğümün yerini bulur. Bütün ağacı heap yapmak için build max heap ile $N/2$'den 1'e kadar her düğüm kontrol edilmelidir.
- Max heapify karmaşıklığı $O(\log n)$'dir, $O(n/2)$ değildir
  - Kökten yaprağa en uzun yol ağacın yüksekliği kadardır, yani $\log_2 n$.
- Build max heap $O(n)$'dir
  - Hoca $n \log n$ cevabını düzeltti. Düğümlerin çoğu yaprağa yakındır ve yalnız birkaç adım iner. Heapsort içinde bu $O(n)$ maliyet $O(n \log n)$ yanında ihmal edilir.
- Delete'te kök değil, silinecek düğüm son elemanla yer değiştirir
  - Örnekte kök silindiği için kök ile son eleman yer değiştirdi. Başka bir düğüm silinecekse o düğüm son elemanla yer değiştirir.
- Silmeden sonra yapılan insert, eski elemanın durduğu N+1. gözün üzerine yazar.
- Quizde sık yapılan hatalar
  - Dairesel kuyrukta yeni elemanın adresi $(rear + 1) \bmod n$'dir.
  - "En iyi algoritmayla en kötü durum karmaşıklığı" sorusunda tek bir karmaşıklık istenir.
  - Özyinelemeli fonksiyonda `printf`'in özyinelemeli çağrıdan önce mi sonra mı olduğu çıktıyı değiştirir.

## Kısa Tekrar Notları

- Heap = complete binary tree + ebeveyn-çocuk düzen kuralı (max: ebeveyn ≥ çocuk, min: ebeveyn ≤ çocuk).
- Dizide 1'den başlayan indeksleme: sol $2i$, sağ $2i+1$, ebeveyn $\lfloor i/2 \rfloor$.
- Max heapify: büyük çocukla yer değiştir, o taraftan özyinelemeli devam et, yaprakta dur. $O(\log n)$.
- Build max heap: `for (i = N/2; i >= 1; i--) max_heapify(dizi, i, N);` → $O(n)$.
- Yaprak olmayan son düğüm: $\lfloor N/2 \rfloor$. Yapraklar: $N/2+1 \dots N$.
- Get max (max heap'te) $O(1)$. Max heap'te get min için yalnız yapraklar taranır.
- Insert: sona ekle, ebeveynden büyükse yukarı taşı (bottom-up). $O(\log n)$.
- Delete: son elemanla yer değiştir, N--, top-down heapify. $O(\log n)$.
- Heapsort: kök ↔ son, N--, heapify; tekrar. $O(n \log n)$. Max heap ile küçükten büyüğe sıralı dizi elde edilir.
- Heap uygulamaları: heapsort, priority queue, k. en büyük/küçük eleman.

## Detaylı Açıklamalar

Heap ağacı iki şartla tanımlanır. Birincisi ağacın complete binary tree, yani son seviyesi soldan sağa boşluksuz dolan dengeli bir ikili ağaç olmasıdır. İkincisi düzen kuralıdır: max heap'te her ebeveyn çocuklarından büyük, min heap'te küçüktür. Bu kural bütün alt ağaçlarda geçerli olduğu için en büyük (ya da en küçük) eleman köktedir. Ancak seviyeler arasında genel bir sıralama yoktur; bir değer kendi ebeveyniyle karşılaştırılır, başka daldaki bir üst seviye düğümüyle karşılaştırılmaz. Ağaç complete olduğu için dizide boşluk bırakmadan saklanabilir. Dizi 1. gözden başlatılırsa $i$. düğümün çocukları $2i$ ve $2i+1$ gözlerindedir.

Kuralı bozan bir düğümü düzeltmek için heapify kullanılır. Derste tahtaya yazılan max heapify kodu şöyledir (ekrandan, 00:40:00):

```c
void max_heapify(int dizi[], int i, int N) {
    int left = 2 * i;
    int right = 2 * i + 1;
    int largest;
    if (left <= N && dizi[left] > dizi[i])
        largest = left;
    else
        largest = i;
    if (right <= N && dizi[right] > dizi[largest])
        largest = right;
    if (largest != i) {
        swap(dizi[i], dizi[largest]);   /* swap fonksiyonunun yazıldığı varsayıldı */
        max_heapify(dizi, largest, N);
    }
}
```

`largest` değişkeni, o ana kadar görülen en büyük değerin indisini tutar. Böylece yer değiştirme yalnız bir kez, en sonda yapılır. Yaprak düğümde `left` ve `right` N'yi aştığı için `largest == i` kalır ve özyineleme durur. Örnekte `[4, 7, 8, 3, 2, 6, 5]` dizisinde kök 4, önce 8 ile, sonra 6 ile yer değiştirir ve dizi `[8, 7, 6, 3, 2, 4, 5]` olur.

Tek bir heapify yalnız bir düğümün yerini düzeltir. Rastgele bir diziyi heap yapmak için build max heap kullanılır (ekrandan, 01:15:00):

```c
void build_maxHeap(int dizi[], int N) {
    int i;
    for (i = N / 2; i >= 1; i--)
        max_heapify(dizi, i, N);
}
```

Yaprakların altında düğüm olmadığı için onlara bakılmaz. Yaprak olmayan son düğüm $\lfloor N/2 \rfloor$. düğümdür ($N=7$ için 3, $N=4$ için 2). Örnekte `[5, 7, 6, 4, 8, 9, 1]` için $i=3$'te 6 ile 9, $i=2$'de 7 ile 8, $i=1$'de önce 5 ile 9, sonra 5 ile 6 yer değiştirir. Sonuç `[9, 8, 6, 4, 7, 5, 1]` olur.

Heap üzerindeki temel işlemler insert, delete, get max ve get min'dir. Insert'te yeni eleman dizinin sonuna konur ve ebeveyninden büyük olduğu sürece yukarı taşınır. Bu bottom-up heapify yalnız ebeveynle karşılaştırma yapar. Örnekte `[9, 6, 8, 2, 5, 7]` heap'ine 10 eklenince sonuç `[10, 6, 9, 2, 5, 7, 8]` olur (ekrandan, 01:35:00). Delete'te silinecek eleman son elemanla yer değiştirir, N bir azaltılır ve yerine gelen eleman için top-down heapify yapılır. Eleman dizide durmaya devam eder ama artık N'nin dışında kaldığı için görülmez. İki işlem de $O(\log n)$'dir.

Heapsort, delete fikrinin tekrarıdır. Kökteki en büyük eleman son göze konur, N bir azaltılır ve kökte heapify yapılır. Böylece ikinci büyük eleman köke çıkar ve sondan bir önceki göze konur. $n$ tur, her turda $O(\log n)$ heapify yapıldığı için heapsort $O(n \log n)$'dir. Sırasız bir dizi önce $O(n)$ maliyetli build max heap ile heap yapılır. Bu adım sıralamadan önce bir kez yapıldığı için toplam karmaşıklık $O(n \log n)$ kalır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
