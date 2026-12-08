# Ders 12 Lab Genişletilmiş Notu: Quiz Oturumu: Merge Sort, Quick Sort ve Dizgi Arama Sorularına Açıklamalar

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Oturumun Kapsamı
- 2. Dizgi Arama Sorularında Sayma Kuralı
- 3. Quick Sort: İlk Partition
- 4. Merge Sort: Merge İşlemine Giren Dizi Boyutları
- 5. Rabin-Karp: Son Hash Değeri
- 6. Boyer-Moore: Good Suffix Tablosu
- Örnek Sorular
- Dersin Toparlaması

## 1. Oturumun Kapsamı

Bu lab oturumu çevrim içi bir quiz olarak yapıldı. Quiz, böl ve fethet (divide and conquer) bölümünde işlenen sıralama algoritmalarını (merge sort, quick sort) ve son derslerde işlenen dizgi (substring) arama algoritmalarını (brute force, Rabin-Karp, Boyer-Moore) kapsıyordu. Amaç, bu algoritmaların derste konuşulan ayrıntılarının özümsenip özümsenmediğini, öğrencilerin algoritmaları kodlayıp üzerinde deneme yapıp yapmadığını ölçmekti.

Sorular çoktan seçmeli ve kısa yanıtlıydı. Kısa yanıtlı sorularda bir sayı dizisi istendiğinde sayılar arasına yalnız birer boşluk konur; virgül ya da başka ayraç kullanılmaz. Hocaya göre derste yazılan kodlar elde hazırsa, uygun yerlere `printf` eklenip çalıştırılarak sorular kısa sürede çözülebilir.

Quiz soruları kayıtta ekranda görünmedi. Bu yüzden notun akademik içeriği, quiz sırasında öğrencilerin sorduğu sorulara hocanın verdiği açıklamalardan oluşur. Açıklamaların bir kısmı hocanın açtığı beyaz tahtada çizildi; bu çizim kayıttan alınan karelerde yer almıyor, aşağıdaki örnek altyazıdaki sözlü anlatımdan kurulmuştur.

## 2. Dizgi Arama Sorularında Sayma Kuralı

**Soru:** Dizgi arama sorularında aramayı metnin sonuna kadar mı sürdürüyoruz, yoksa örüntünün (pattern) geçtiği yere kadar mı? **Cevap:** Örüntüyü bulana kadar. Örneğin `0100` örüntüsü soruluyorsa, `0100`'ın bulunduğu yere kadar sayılır; bulununca arama biter.

**Soru:** Brute force kodu bulduktan sonra durmuyor, devam ediyor. Sayıma devam etmeyecek miyiz? **Cevap:** Soru, örüntünün kaç kez kaydırıldığını ve toplam kaç karakter karşılaştırması yapıldığını soruyor. "Buluncaya kadar" yazmasa da, örüntü bulunduğu anda fonksiyonun `return true` ile döndüğü düşünülmelidir. Kod buna göre değiştirilip çalıştırılabilir; önemli olan `printf`'lerin doğru yerlere konmasıdır.

Bu kuralın sonucu şudur: kaydırma sayısı, örüntünün metin üzerinde ilk eşleşmeye kadar kaç konum ilerletildiğidir; karakter karşılaştırma sayısı da bu konumların her birinde yapılan karşılaştırmaların toplamıdır, son konumdaki başarılı $M$ karşılaştırma dahil.

## 3. Quick Sort: İlk Partition

**Soru:** Quick sort sorusunda "ilk partition" denince yaptığımız ilk partition işlemi mi kastediliyor? **Cevap:** Evet. Partition işlemi pivotu yer değiştirerek doğru yerine yerleştirir. İstenen, bu ilk partition işleminin sonundaki durumdur: ilk rekürsif çağrıya girmeden önce, ilk partition'ın sonunda pivotun nereye taşındığı ve dizinin o anki hâli. Sonrasında algoritma rekürsif olarak devam eder, ama soru o kısmı sormuyor.

## 4. Merge Sort: Merge İşlemine Giren Dizi Boyutları

### 4.1 Sorunun ne istediği

Merge sort sorularında her `merge` işlemine giren dizinin boyutu, merge'lerin gerçekleştiği sırayla yazılır. Dizinin içeriği ya da indis aralığı yazılmaz, yalnız boyutlar yazılır.

Hoca önce basit bir örnek verdi: 4 elemanlı bir dizi önce $2$ ve $2$ olarak bölünür, sonra bunlar da $1, 1, 1, 1$ olarak bölünür. Ancak tek elemanlı parçaların yazılmasına gerek yoktur. Önemli olan boyutu 2 ve üzeri olan, yani 2 dahil yukarıdaki merge'lerdir. Bottom-up sürümde sıranın farklı olacağı da belirtildi.

**Soru:** Merge işlemine giren dizilerin boyutlarını mı yazacağız, yoksa en baştaki diziden başlayarak bölmeleri mi? **Cevap:** Boyutlar yazılacak, ama rekürsif çağrı sırası unutulmamalı. Top-down merge sort'ta önce en sola inilir, sonra solun sağı işlenir, ikisi birleştirilir ve böyle yukarı doğru çıkılır. Bottom-up sürümde ise başka bir sıra izlenir.

**Soru:** Sol taraf bölünürken sağ taraf değişmeden kalıyor; o değişmeyen kısmı da yazmak gerekiyor mu? **Cevap:** Hayır. Sorulan, sırayla her merge'e kaç boyutlu bir dizinin girdiğidir. Hoca bunu bir beyaz tahta örneğiyle gösterdi (bkz. 4.2).

### 4.2 Sekiz elemanlı örnek

Dizi: `2 8 1 7 3 6 4 5`.

Top-down merge sort'ta bölme ve birleştirme şu sırayla olur:

```text
[2 8 1 7 3 6 4 5]
  sol: [2 8 1 7]
    [2 8]  -> merge, boyut 2
    [1 7]  -> merge, boyut 2
    [2 8] + [1 7] -> merge, boyut 4
  sağ: [3 6 4 5]
    [3 6]  -> merge, boyut 2
    [4 5]  -> merge, boyut 2
    [3 6] + [4 5] -> merge, boyut 4
  sol + sağ -> merge, boyut 8
```

Cevap: `2 2 4 2 2 4 8`.

Bir öğrenci cevabın "8, 4, 2" gibi bölme sırasıyla yazılıp yazılmayacağını sordu; hoca hayır dedi. Bölmeler değil, merge'ler sayılır ve merge'ler küçük parçalardan büyüğe doğru, rekürsif çağrı sırasıyla gerçekleşir: önce bir ikilik, sonra bir ikilik, sonra dörtlük; sonra sağ tarafa geçilir.

Aynı dizi bottom-up merge sort ile sıralansaydı önce bütün komşu ikililer birleşirdi: `2 2 2 2`. Hoca "gerisini yazmayayım" diyerek cevabın bu kısmını verdi; devamında iki dörtlük ve bir sekizlik birleştirme gelir, yani tam dizi `2 2 2 2 4 4 8` olur (ara adım eklendi; python ile doğrulandı).

> **Hocanın vurgusu:** Tek elemanlı parçalar yazılmaz. Rekürsif çağrı sırası unutulmamalıdır; top-down için en sola inip birleştirerek yukarı çıkılır.

### 4.3 Tek sayıda eleman

Quizdeki merge sort sorularından birinde dizi boyutu 15'ti. Eleman sayısı tek olduğunda bölme eşit olmaz: bir taraf bir eleman fazla alır, bölme "aksak" olur. Bu, derste de konuşulmuştu ve sorudaki boyut dizisinin simetrik olmamasının nedeni budur. <!-- BELİRSİZ: Quizdeki 15 elemanlı sorunun tam metni ve hangi tarafın fazla eleman aldığı (orta noktanın nasıl hesaplandığı) kayıtta geçmiyor. -->

## 5. Rabin-Karp: Son Hash Değeri

Rabin-Karp sorusuyla ilgili bir soruya hoca şu açıklamayı yaptı: hash değerleri eşit olduğunda karakter karşılaştırması yapmadan örüntünün bulunduğundan emin olunamaz. Soruda "son değer" olarak, eşleşmenin bulunduğu penceredeki hash, başka bir deyişle örüntünün hash'i yazılmalıdır.

> **Ek bilgi (derste anlatılmadı):** Rabin-Karp'ta farklı dizgiler aynı mod değerine düşebilir; buna sahte eşleşme (spurious hit) denir. Bu yüzden hash eşitliğinden sonra $M$ karakter tek tek karşılaştırılarak gerçek eşleşme doğrulanır. Eşleşme gerçekse pencerenin hash'i ile örüntünün hash'i zaten aynıdır.

## 6. Boyer-Moore: Good Suffix Tablosu

Quizin sonunda hoca, good suffix tablosunun nasıl oluşturulacağını gösteren bir kod paylaştı ve bu kodu kendisinin yazmadığını, bir kitaptan aldığını söyledi. Boyer-Moore algoritmasının internette açıklamalı kodları bulunur. Bu kodlarda iki tablo yer alır:

- delta 1: bad character (bad match) tablosu,
- delta 2: good suffix tablosu.

Hocaya göre tekerleği yeniden icat etmeye gerek yoktur; mantık derste anlatılmıştı. Önemli olan, eşleşen sonekin (suffix) örüntüyü en fazla ne kadar ileri atabileceğini hesaplamaktır. Örnekteki örüntüde good suffix kuralı sayesinde 4 karakterden fazlası atlanabiliyordu; bunu sağlayan, örüntünün sıfırlarla bitmesi ve sıfırla başlamasıydı. <!-- BELİRSİZ: Bu açıklamanın hangi örüntü ve metin üzerinde yapıldığı ve atlama miktarının tam değeri kayıtta geçmiyor; paylaşılan kod da karelerde görünmüyor. -->

> **Hocanın vurgusu:** Good suffix kuralı Horspool ile çok karıştırılıyor; derste bu özellikle belirtilmişti.

> **Ek bilgi (derste anlatılmadı):** Horspool yalnız bad character benzeri tek bir kaydırma tablosu kullanır ve kaydırmayı pencerenin son karakterine göre belirler. Boyer-Moore ise uyuşmazlık anında bad character ve good suffix kurallarından büyük olanını uygular. Good suffix kuralı, eşleşmiş sonekin örüntüde başka bir yerde ya da örüntünün önekinde tekrar edip etmediğine bakar.

## Örnek Sorular

### Soru 1: Merge sort'ta merge boyutlarının sırası

(derste sözlü, 00:47:26)

`2 8 1 7 3 6 4 5` dizisi top-down merge sort ile sıralanırken her merge işlemine giren dizinin boyutu sırasıyla nedir? Tek elemanlı parçalar yazılmaz.

> **Çözüm (derste verildi):** `2 2 4 2 2 4 8`. Önce sol yarının ikilileri (2, 2), sonra sol yarı (4); ardından sağ yarının ikilileri (2, 2), sağ yarı (4); en son bütün dizi (8). Bottom-up sürümde önce `2 2 2 2` gelir; tam sıra `2 2 2 2 4 4 8` olur (devamı derste verilmedi, python ile doğrulandı).

### Soru 2: Brute force dizgi aramada kaydırma ve karşılaştırma sayısı

(derste sözlü, 00:28:41)

Brute force arama ile örüntü metinde aranırken örüntü kaç kez kaydırılır ve toplam kaç karakter karşılaştırması yapılır? Sayım örüntünün ilk bulunduğu yerde durur. <!-- BELİRSİZ: Quizdeki metin ve örüntünün tamamı kayıtta geçmiyor; yalnız örüntünün `0100` olduğu anlaşılıyor. Bu yüzden sayısal çözüm verilemiyor. -->

### Soru 3: Quick sort ilk partition sonrası dizi

(derste sözlü, 00:29:36)

Verilen dizide quick sort'un ilk partition işlemi bittiğinde (ilk rekürsif çağrıdan önce) pivot nereye taşınır ve dizi nasıl görünür? <!-- BELİRSİZ: Quizdeki dizi ve pivot seçimi kayıtta geçmiyor; sayısal çözüm verilemiyor. -->

## Dersin Toparlaması

Bu quiz oturumu, böl ve fethet sıralama algoritmaları ile dizgi arama algoritmalarının ayrıntılarını yokladı. Merge sort'ta merge çağrılarının sırası rekürsif yapıya bağlıdır: top-down sürümde en sola inip birleştirerek yukarı çıkılır ve 8 elemanlı dizi için sıra `2 2 4 2 2 4 8` olur; bottom-up sürümde önce bütün ikililer birleşir. Dizgi arama sorularında sayım örüntünün ilk bulunduğu yerde durur. Quick sort'ta "ilk partition", pivotun ilk kez yerine konduğu andır. Rabin-Karp'ta hash eşitliği karakter karşılaştırmasıyla doğrulanır; Boyer-Moore'da ise bad character ve good suffix tabloları kullanılır ve good suffix kuralı Horspool ile karıştırılmamalıdır.

Bir sonraki teorik derste graflara geçilecek: grafların özellikleri ve graflar üzerinde nasıl gezinti (dolaşma) yapılacağı işlenecek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
