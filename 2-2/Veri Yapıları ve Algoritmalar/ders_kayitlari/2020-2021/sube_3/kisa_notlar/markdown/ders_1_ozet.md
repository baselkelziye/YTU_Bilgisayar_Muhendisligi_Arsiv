# Ders 1 Çalışma Özeti

## Genel Konular

- Dersin amacı ve kapsamı
  - Amaç, temel veri yapılarını ve algoritmaları öğretmek ve bunların gerçek hayattaki hangi problemlerde kullanıldığını göstermektir. Yeni bir problemle karşılaşıldığında doğru veri yapısını ve tekniği seçebilmek hedeflenir.
  - Konu akışı (ekrandan, 00:20:00): algoritmik problem çözümünün temelleri, veri yapılarına giriş, algoritma analizinin temelleri ve Big-O gösterimi, listeler ve bağlı listeler, kuyruk ve yığın, ağaçlar, ikili ağaçlar ve ikili arama ağaçları, heap ağaçları ve heap sort, öncelikli kuyruk, graflar ve minimum yayılımlı ağaç, böl ve yönet algoritmaları (merge sort, quicksort, özyineleme), metin (string) arama algoritmaları ve sıralama algoritmalarının karşılaştırılması.
  - Hash yapısı bu dönemki dersin kapsamında değildir; algoritma analizi dersine bırakılmıştır.
  - Kaynaklar (ekrandan, 00:20:00): ana kitap Cormen, Leiserson, Rivest, Stein, "Introduction to Algorithms" (3. baskı). Yardımcı kitaplar: Levitin, "Introduction to the Design & Analysis of Algorithms"; Skiena, "The Algorithm Design Manual"; Sedgewick ve Flajolet, "An Introduction to the Analysis of Algorithms".
  - Programlama dili, aksi belirtilmedikçe C'dir.
- Algoritma tasarım ölçütleri (ekrandan, 01:10:00)
  - Doğruluk (correctness): her girdi için beklenen çıktıyı üretmeli ve mutlaka sonlanmalıdır.
  - Kolay gerçeklenebilirlik (easy to implement): akış diyagramına ve koda kolay dönüşmelidir.
  - Kolay anlaşılabilirlik (easy to understand): okunabilir olmalıdır.
  - Kolay değiştirilebilirlik (easy to modify).
  - Zaman verimliliği (time efficiency): makul sürede sonuç üretmelidir.
  - Bellek verimliliği (space efficiency): özellikle gömülü sistemler, cep telefonu, akıllı saat gibi kısıtlı ortamlarda önemlidir.
- Algoritmanın ifade yolları (ekrandan, 01:10:00)
  - Akış diyagramı (flowchart), sözde kod (pseudocode), programlama dili, sözlü anlatım (oral presentation).
- Akış diyagramı notasyonu (ekrandan, 01:15:00)
  - START ve STOP oval, işlem (process) dikdörtgen, koşul (IF) altıgen biçimindedir; IF'in mutlaka bir True (T) ve bir False (F) kolu vardır.
  - FOR kutusu: üst sol hücrede başlangıç ataması (`I ← 1`), üst sağ hücrede artış miktarı (`1`), alt hücrede bitiş değeri (`N`) yazılır. Döngü gövdesinden sonra akış kutuya geri döner, döngüden kutunun ayrı bir çıkışından çıkılır.
  - WHILE altıgen koşul kutusudur; döngü kutunun bir noktasından başlar ve yine kutuya döner, IF gibi iki ayrı kola dağılmaz.
  - DO WHILE'da gövde önce çalışır, koşul sonda kontrol edilir ve gövdenin başına dönülür.
- Programlama kuralları (ekrandan, 01:15:00)
  - ANSI-C standardına uyum, global değişken kullanmama, anlamlı değişken ve fonksiyon adları, modüler programlama, dinamik bellek ayırma, açıklama satırları.
- Programlar = Algoritmalar + Veri Yapıları (Niklaus Wirth) (ekrandan, 01:25:00)
  - Temel veri yapıları: dizi, bağlı liste, yığın (stack), kuyruk (queue), ağaç, graf, hash.
  - Stack ve queue soyut veri tipleridir (abstract data type).
- Temel algoritma aileleri (ekrandan, 01:50:00)
  - Sıralama algoritmaları: bubble, selection, quick, merge, counting (LSD, MSD), heap, insertion, shell, radix sort. İki gruba ayrılır: karşılaştırmalı (comparison) sıralama ve sayarak (counting) sıralama.
  - Arama algoritmaları: doğrusal (sıralı, sequential) arama, ikili arama (binary search), hashing.
  - Bir veri grubu üzerindeki temel işlemler: ekleme (insert), arama (search), silme (delete), güncelleme (update) ve bunlardan biraz bağımsız olarak sıralama (sort).
- Kabarcık sıralaması (bubble sort) (ekrandan, 02:00:00)
  - Komşu elemanlar ikişer ikişer karşılaştırılır, büyük olan sağa kaydırılır. Her turun sonunda o turdaki en büyük eleman sona yerleşir.
- Geliştirilmiş kabarcık sıralaması (ekrandan, 02:15:00)
  - Bir turda hiç yer değiştirme olmazsa dizi sıralıdır ve algoritma durur. Dış döngü WHILE, iç döngü FOR olur.
- Seçmeli sıralama (selection sort) (ekrandan, 02:25:00)
  - Her turda kalan elemanlar arasındaki en küçüğün indisi bulunur ve turun başındaki elemanla tek bir takas yapılır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Akış diyagramında True kolu olmayan IF kullanılmaz
  - Yalnız False kolu dolu olan bir IF, akış diyagramı sorusunda puanın yarısının gitmesi demektir. Bitmeyen, birbirine bağlanmayan kollar da kabul edilmez.
- FOR ve WHILE yalnız derste gösterilen biçimde çizilir
  - FOR'un girişi, dönüşü ve çıkışı belirli noktalardadır; WHILE kutusu IF gibi çizilmez.
- FOR + break kullanılmaz
  - FOR adım sayısı bilinen, WHILE adım sayısı bilinmeyen işler içindir. FOR içinde break, derleyicinin kodu verimli makine koduna çevirmesini zorlaştırır ve okunabilirliği bozar; kodu okuyan kişi break'i gözden kaçırırsa algoritmanın mantığını yanlış anlar. Break'in yeri switch-case'tir.
- Takas (swap) için üçüncü bir geçici değişken gerekir
  - `tmp = A[J]; A[J] = A[J+1]; A[J+1] = tmp;` sırası doğru yazılmalıdır.
- Döngü sınırlarına dikkat
  - Dizi 0'dan başladığında dış döngü $N-2$'ye kadar gider; iç döngünün sınırı da $A[J+1]$ erişimi dizinin dışına taşmayacak şekilde seçilir. Bu hatalar sınavda puan kaybettirir.
- Atama (bellek erişimi) da maliyettir
  - Yalnız karşılaştırma sayısını değil, atama sayısını da azaltmak gerekir. Önbellekte olmayan veriye belleğe gidip yazmak yavaştır. Geliştirilmiş bubble sort'ta bayrak arttırılmaz, yalnız 1 atanır.
- Global değişkenden kaçınma
  - Takım çalışmasında aynı adların kullanılması takibi, okunabilirliği ve hata ayıklamayı zorlaştırır. Bilgi fonksiyonlara parametreyle aktarılmalıdır. Gömülü sistemlerde erişimi hızlandırdığı için global değişken görülebilir.
- Sıralamanın önemi
  - Birçok iş sıralı veride daha hızlı yapılır; ikili arama yalnız sıralı veride yapılabilir. Bu yüzden ilk sorulardan biri verinin sıralı olup olmadığıdır.

## Kısa Tekrar Notları

- Tasarım ölçütleri: doğruluk, kolay gerçekleme, kolay anlama, kolay değiştirme, zaman verimliliği, bellek verimliliği.
- İfade yolları: akış diyagramı, sözde kod, programlama dili, sözlü anlatım.
- IF'in her zaman True ve False kolu vardır; FOR + break yerine WHILE kullanılır.
- Programlar = Algoritmalar + Veri Yapıları (Niklaus Wirth).
- Dizi bellekte kesintisiz (contiguous) durur; çok boyutlu dizi de bellekte tek boyutlu (flat) saklanır.
- Bağlı liste parçalı belleği kullanır; aramada yavaş, ekleme ve silmede diziden avantajlıdır.
- Stack LIFO, queue FIFO çalışır; ikisi de soyut veri tipidir. Ağaç, grafın özel bir hâlidir.
- Karşılaştırmalı sıralamanın en kötü durumda ulaşabileceği en iyi karmaşıklık $n \log n$'dir; sayarak sıralama doğrusal ($n$) karmaşıklığa iner.
- İkili arama en kötü durumda logaritmik zamanlıdır ve sıralı veri ister.
- Bubble sort: `3 5 1 2 7 4` dizisinde ilk turun sonunda `3 1 2 5 4 7` elde edilir, 7 sona yerleşir.
- Bubble sort'un dezavantajı çok sayıda takastır; tersten sıralı dizi en kötü durumdur.
- Geliştirilmiş bubble sort sıralıya yakın girdilerde erken durur; en kötü durum (`7 5 4 3 2 1`) değişmez.
- Selection sort: `3 5 1 2 7 4` → `1 5 3 2 7 4` → `1 2 3 5 7 4` → ...; tur başına tek takas yapılır.

## Detaylı Açıklamalar

- Veri yapıları ve kullanım alanları
  - Dizi, birinci elemanla son eleman arasına başka bilgi girmeyen, bellekte bir bütün hâlinde duran yapıdır. C'de 1, 2, 3 ya da $n$ boyutlu dizi tanımlanabilir, ama bellek fiziksel olarak düz (flat) olduğu için matris de arka arkaya tek boyutta saklanır.
  - Bağlı liste, elemanların birbirine adreslerle bağlandığı yapıdır. Toplam boş alan çok ama ardışık büyük boşluk az olduğunda belleği parça parça kullanmayı sağlar. Tek yönlü, çift yönlü ve dairesel türleri vardır.
  - Kuyruk günlük hayatta yazıcı kuyruğu gibi örneklerde görülür: farklı bilgisayarlardan gelen yazdırma istekleri sırayla işlenir.
  - Yığın; aritmetik ifadelerin değerlendirilmesinde, parantez açma-kapama denetiminde, fonksiyon çağrılarında parametre aktarımı ve dönüşte kullanılır.
  - Ağaçlar sıkıştırmada (Huffman), ikili arama ağacıyla aramayı hızlandırmada (ortalama logaritmik karmaşıklık) ve soy ağacı gibi ebeveyn-çocuk ilişkilerinde kullanılır. Heap de ağaç yapısında saklanır ve sıralamada avantaj sağlar.
  - Graflar düğüm ve kenarlardan oluşur. Haritalarda şehirler ya da sokak kesişimleri düğüm, yollar kenardır. Sosyal ağlardaki "arkadaşımın arkadaşı" ilişkisi ve bilgisayar ağlarında yönlendirme (routing) de graflarla ifade edilir.
  - Hash, veriyi anahtar-değer biçiminde saklamak için sık kullanılır; bir öğrencinin verdiği örnekle tek yönlü saklamada da kullanılabilir.
- Kabarcık sıralaması akış diyagramı (ekrandan, 02:00:00)

  ```text
  START
  Girdi: N, A[N]
  FOR I <- 0 ; artış 1 ; bitiş N-2
      FOR J <- 0 ; artış 1 ; bitiş N-2-I
          IF A[J] > A[J+1]
              T: tmp = A[J]
                 A[J] = A[J+1]
                 A[J+1] = tmp
              F: (işlem yok)
  Çıktı: A[N]
  STOP
  ```

  - İç döngünün sınırı önce sabit yazıldı; bir öğrencinin önerisiyle $N-2-I$ yapıldı. Her tur sonunda en büyük, ikinci en büyük, ... eleman yerine oturduğu için sondaki elemanların tekrar kontrol edilmesine gerek yoktur.
- Geliştirilmiş kabarcık sıralaması akış diyagramı (ekrandan, 02:15:00)

  ```text
  START
  Girdi: N, A[N]
  xchg = 1 ; I = 0
  WHILE I < N-1 AND xchg = 1
      xchg = 0
      FOR J <- 0 ; artış 1 ; bitiş N-2-I
          IF A[J] > A[J+1]
              T: tmp = A[J]
                 A[J] = A[J+1]
                 A[J+1] = tmp
                 xchg = 1
              F: (işlem yok)
      I = I + 1
  Çıktı: A[N]
  STOP
  ```

  - `1 2 3 7 5 4` dizisinde birinci turdan sonra `1 2 3 5 4 7`, ikinci turdan sonra `1 2 3 4 5 7` elde edilir (ekrandan, 02:15:00). Eski sürüm dizi sıralandıktan sonra da kalan turları dönmeye devam ederdi.
  - Ders sonrası not: Hoca algoritmanın ikinci tur itibariyle sonlandığını söyledi. Dizi ikinci turda sıralanır ama o turda takas yapıldığı için `xchg = 1` kalır; algoritma, hiç takas olmayan üçüncü turu da yapıp öyle durur (python ile izlendi). Zaten sıralı `1 2 3 4 5 7` dizisinde ise tek turda durur.
  - WHILE koşulundaki `I < N-1`, ilk sürümdeki "$N-2$'ye kadar" (yani `I <= N-2`) ile aynı anlamdadır.
- Seçmeli sıralama akış diyagramı (ekrandan, 02:25:00)

  ```text
  START
  Girdi: N, A[N]
  FOR I <- 0 ; artış 1 ; bitiş N-2
      min = I
      FOR J <- I+1 ; artış 1 ; bitiş N-1
          IF A[J] < A[min]
              T: min = J
              F: (işlem yok)
      tmp = A[min]
      A[min] = A[I]
      A[I] = tmp
  Çıktı: A[N]
  STOP
  ```

  - Dış döngü $N-2$'de biter, çünkü son turda elde tutulan eleman sondan bir önceki elemandır; son elemanın karşılaştırılacağı başka bir eleman kalmaz.
  - Hoca takas kutusunu önce yanlış yazıp derste düzeltti; doğru sıra yukarıdaki gibidir.
  - Avantajı: bubble sort'ta her karşılaştırmada takas yapılabilirken, selection sort her turda yalnız bir takas yapar. Bellek erişimi ve atama sayısı çok daha azdır.
  - Ders sonrası not: Bir öğrenci selection sort'un toplam $n$ takas yaptığını söyledi; derste gösterilen akışta dış döngü $N-1$ kez döndüğü için takas sayısı $N-1$'dir. Bubble sort'un en kötü durumdaki takas sayısı da $n^2$ mertebesindedir, tam değeri $n(n-1)/2$'dir.
- Algoritma karmaşıklığına ilk bakış
  - Karmaşıklığı temelde döngüler belirler; iç içe döngü sayısı arttıkça algoritma verimsizleşir. Bazı problemler polinom zamanda çözülemez; amaç kabul edilebilir sürede çözüm üretmektir.
  - Bubble sort'ta tersten sıralı dizi (`7 5 4 3 2 1`) en kötü durum senaryosudur (worst-case scenario); geliştirilmiş sürüm de bu durumda bütün turları döner.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
