# Ders 14 Genişletilmiş Notu: Fonksiyonlar: Tanım, Parametreler, Overloading ve Yeniden Kullanım

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Fonksiyon nedir?
- 2. Fonksiyon kullanmanın faydaları
- 3. Akış diyagramında fonksiyon: dizinin en büyük elemanı
- 4. Fonksiyon çağrısı nasıl çalışır, maliyeti nedir?
- 5. Parametrenin iki amacı
- 6. Parametreye göre en büyük ya da en küçük eleman
- 7. Function overloading: matrisin en büyük ya da en küçük elemanı
- 8. Birbirine en yakın nokta çifti
- 9. İki ayrı küme arasında en uyumlu çift
- 10. Fonksiyonları yeniden kullanma: doktor-hasta teşhis örneği
- Örnek Sorular
- Dersin Toparlaması

Ders Zoom üzerinden, beyaz tahta paylaşılarak yürütüldü. Bütün algoritmalar akış diyagramıyla çizildi; derste C kodu yazılmadı. Hoca, bir öğrencinin sorusu üzerine konuların C karşılıkları için dersin sayfasındaki C kaynaklarına bakılmasını, derste ise algoritma kısmına odaklanılacağını söyledi. Akış diyagramlarında `for` döngüsü, üst satırında "değişken ← başlangıç | adım", alt satırında bitiş değeri yazan bir kutuyla gösterildi (örneğin "i ← 1 | 1 | N"). Karar kutuları T (true) ve F (false) dallarına ayrıldı, bağlantılar numaralı dairelerle gösterildi. Her problemden önce öğrencilere birkaç dakika düşünme süresi verildi, sonra çözüm tahtada birlikte kuruldu.

## 1. Fonksiyon nedir?

Hoca fonksiyona üç özellik atfetti ve bunları tahtaya yazdı (ekrandan, 00:10:00; 00:30:00):

- İsimlendirilmiştir: bir adı vardır.
- Parametre alabilir: dışarıdan girdi alır.
- Diğer fonksiyonlar tarafından kullanılır.

Bu üç özellik bir araya gelince tanım şöyle olur: fonksiyonlar, isimlendirilmiş, parametre alabilen ve diğer fonksiyonlar tarafından kullanılan algoritmalardır.

Parametre, fonksiyonun her zaman aynı şeyi yapmasını ya da hep aynı veri üzerinde çalışmasını engeller; fonksiyonu farklı girdilerle, istediğimiz biçimde çalıştırabilmemizi sağlar. İsimlendirilmiş olması da onu başka fonksiyonların ve algoritmaların çağırabilmesini sağlar.

### 1.1 Çağrı biçimi

Bir fonksiyonun başka bir algoritma içinden çağrılması şu genel biçimle gösterildi (ekrandan, 00:30:00):

```text
[çıkış parametreleri] = fonksiyon_ismi(giriş parametreleri)
```

Örnek: `A = sirala(B, N)`. Burada B bir dizi, N de dizinin uzunluğudur. `sirala` fonksiyonu kendi içinde işini yapar ve dönüş olarak A'yı verir; A bir dizi ya da başka bir şey olabilir. Bazı programlama dillerinde birden fazla çıkış parametresi olabilir: `[A, K] = sirala(B, N)`. Hoca bunun her dilde geçerli olmadığını vurguladı.

### 1.2 Modülerlik ve kütüphaneler

Fonksiyonlar programları modüler yazmak için vardır. Çok iş yapan büyük bir programın alt parçaları ayrı fonksiyonlar halinde yazılır; bu parçaları başka programlar da kullanabilir. Fonksiyonlar birleşerek kütüphaneleri oluşturur. C gibi bir dil kullanıcıya önce bir standart kütüphane sunar; amaç, kullanıcının her şeyi sıfırdan yazması yerine ona temel araçları (fonksiyonları) vermek ve kendi fonksiyonlarını, kütüphanelerini bunların üzerine kurmasını sağlamaktır.

Hoca öğrencilerin farkında olmadan şimdiye kadar birçok fonksiyon yazdığını ve kullandığını hatırlattı. C'de yazılan her program aslında bir fonksiyondur: derleyici programı `main` fonksiyonundan başlatır. `main` içinde kullanılan `printf` ve `scanf` de birer fonksiyondur; biri ekrana yazdırır, diğeri kullanıcıdan bilgi alır ve her birinin "şu formatta oku/yaz" gibi parametreleri vardır.

## 2. Fonksiyon kullanmanın faydaları

### 2.1 Bir kez yaz, defalarca kullan

Sık ihtiyaç duyulan bir işi her seferinde yeniden yazmak yerine bir kez yazıp defalarca kullanmak zaman kazandırır. Hoca kritik bir noktanın altını çizdi: fonksiyonlar yalnız yazanın kendisi için değil, başkaları da kullansın diye yazılır.

### 2.2 Birlikte çalışma

Çok kişili projelerde herkes işin bir parçasını yapar ve başkalarının yaptıklarından faydalanır. Bunun için süreci modüler yönetmek gerekir; fonksiyonlar işi parçalara ayırmanın ve her parçayı başka birinin üstlenmesinin iyi bir yoludur.

### 2.3 Kolay düzeltme ve güncelleme

Hoca örnek olarak bir rastgele sayı üreteci verdi: programın birçok yerinde kullanılıyor ve bir gün içinde bir hata bulunuyor ya da ihtiyaç değişiyor. Fonksiyon olarak yazıldıysa değişiklik yalnız fonksiyonun kendisinde yapılır. Fonksiyon olarak yazılmadıysa aynı kod programın farklı yerlerinde tekrar tekrar bulunur ve her birinde ayrı ayrı değiştirilmesi gerekir.

### 2.4 Belgelendirme

İnsan kendi yazdığı koda bile bir süre sonra yabancılaşır; neyi neden yaptığını hatırlamaz. Bu yüzden fonksiyonlar mutlaka belgelendirilmelidir: değişkenlerin ne işe yaradığı ve neyi tuttuğu, fonksiyonun neyi yapıp neyi yapamadığı, bilinen sorunları olup olmadığı fonksiyonu kullanacak kişi için açıklama olarak bırakılır. Değişken adlarında yaygın kullanımdan çok uzaklaşmamak iyidir; adların uzun olması sorun değildir, yeter ki neyi tuttukları belli olsun.

## 3. Akış diyagramında fonksiyon: dizinin en büyük elemanı

İlk örnek, bir dizinin en büyük elemanını ve indisini bulan fonksiyondu (ekrandan, 00:30:00). Başlangıç kutusu iki katlı çizildi:

- Üst kat: `max_bul(A, N)`; A ve N giriş parametreleridir.
- Alt kat: `maxD, max_ind`; bunlar çıkış parametreleridir.

Fonksiyona girildiği anda A ve N zaten elimizdedir, çünkü çağrıyla birlikte gönderilmişlerdir. Hoca bunların fonksiyon içinde yeniden okunmaması gerektiğini vurguladı: dışarıdan bir dizi gönderilmişken fonksiyonun gidip başka bir dizi okuması büyük olasılıkla yanlış bir harekettir.

Algoritma şöyledir (ekrandan, 00:30:00):

```text
max_bul(A, N)  ->  maxD, max_ind
  maxD = A[1]
  max_ind = 1
  i <- 2 | 1 | N:
      A[i] > maxD ?
          T: maxD = A[i]
             max_ind = i
  return
```

Burada dizinin en az bir elemanı olduğu varsayılıyor. Hoca, başta N'in sıfırdan büyük olup olmadığını kontrol etmenin ve boş dizi geldiğinde bir uyarı üretmenin iyi olacağını ekledi.

Birden fazla çıkış değişkeni olduğu için `return` yanına bir değer yazılmadı: akış diyagramında `return` dendiği anda maxD ve max_ind'in o anki değerleri fonksiyonun dışına aktarılır.

**Soru:** C'de bunu yazarken iki değer için tek bir `return` mü yazacağız, yoksa alt alta iki `return` mu?
**Cevap:** C'de bu haliyle yazılamaz; C'de bir fonksiyon iki ayrı değeri aynı anda döndüremez, `return` tek bir şey döndürür (örneğin yalnız `return maxD`). Genel yol, bir dizi oluşturup değerleri onun içine koymak ve dizinin adresini dışarı göndermektir. Pascal gibi dillerde ya da daha üst seviye dillerde birden fazla çıkış parametresi mümkündür.

> **Ders sonrası not:** C'de fonksiyon içinde yerel olarak tanımlanmış bir dizinin adresini döndürmek hatalıdır; fonksiyon bitince o bellek geçersiz olur. Birden fazla sonuç için yaygın yollar, sonuçların yazılacağı değişkenlerin adreslerini işaretçi parametre olarak almak, çağıranın ayırdığı bir diziyi parametre olarak vermek ya da bir `struct` döndürmektir.

### 3.1 Ana programdan çağırma ve parametre eşleme

Ana programda diziler bir şekilde okunduktan sonra fonksiyon şöyle çağrılır: `[K, L] = max_bul(X, M)` (ekrandan, 00:30:00). Hoca adları bilerek farklı seçti. Eşleme sıraya göredir: X fonksiyondaki A'ya, M de N'e karşılık gelir; iş bitince maxD K'ye, max_ind L'ye aktarılır. Ana programda giriş için A ve N yazmak gerekmez, çıkış için de maxD ve max_ind adlarını kullanmak gerekmez. Fonksiyonlar birçok farklı yerde, farklı işler için çağrıldığı için içindeki değişken adlarıyla çağıranın değişken adlarının aynı olması beklenmez, beklenmemelidir.

## 4. Fonksiyon çağrısı nasıl çalışır, maliyeti nedir?

Ana program yukarıdan aşağı satır satır ilerler. Bir fonksiyon çağrısına gelince akış, o fonksiyonun kodunun bulunduğu yere atlar; orada işini yapar ve bitirince ana programda kaldığı yerden devam eder.

Bu atlama süreyi bir miktar uzatır. Fonksiyonun kodu doğrudan ana programın içine konsaydı her şey sırayla, kesintisiz çalışırdı. Çağrıda ise mevcut durum bir yere saklanır, fonksiyon çalışır, dönüşte saklanan bilgiler geri yüklenip devam edilir. Hoca bunun Assembly öğrenilirken ayrıntılı görüleceğini söyledi.

> **Ders sonrası not:** Hoca saklama işlemini "Program Counter'da bütün değişkenlerin değerleri depolanır" diye anlattı. Doğrusu: program sayacı (PC) yalnız sıradaki komutun adresini tutar. Çağrıda dönüş adresi ile gerekli yazmaçlar ve yerel değişkenler genellikle yığında (stack) saklanır; dönüşte PC bu adrese geri yüklenir.

Fonksiyon çağırmak zaman tüketir mi? Evet, ama bu kabul edilebilir bir bedeldir. Hoca `printf` örneğini verdi: `printf`'in kodunu alıp programın içine koymak mümkündür ve biraz daha hızlı çalışır. Ama bu kod örneğin 100 satırsa, `printf`'in kullanıldığı her yerde 100 satırlık bir blok olması gerekir; okunabilirlik ve düzeltilebilirlik berbat hale gelir. Bu yüzden hızdan bir miktar feragat edilir.

## 5. Parametrenin iki amacı

Hoca parametre almanın iki amacı olduğunu söyledi.

1. **Farklı veriler üzerinde çalışmak.** Bir dizi sıralama fonksiyonunun hep aynı diziyi sıralamasının anlamı yoktur; dışarıdan gelen diziyi alıp onun üzerinde çalışır.
2. **Farklı biçimlerde çalışmak.** Küçükten büyüğe ve büyükten küçüğe sıralama için iki ayrı fonksiyon yazmaya gerek yoktur. Tek bir sıralama fonksiyonuna fazladan bir parametre gönderilir ve fonksiyon içeride bu parametreye bakarak hangi yönde sıralayacağına karar verir.

Tahtada örnek şöyle gösterildi (ekrandan, 00:40:00): `A = sirala(B, N, X)`; X = 1 için büyükten küçüğe, X = 0 için küçükten büyüğe sıralanır. Bunun için çağıran X'i göndermelidir, fonksiyon da X'e bakıp ilgili sıralamayı yapmalıdır. İki sıralama kodu birbirinden çok az farklı olduğu için basit bir dönüşümle tek fonksiyonda birleştirilebilir. Kullanıcıların ihtiyaç duyacağı bu tür varyasyonlar fonksiyona parametre olarak verilir; bu da modülerliği artırır.

## 6. Parametreye göre en büyük ya da en küçük eleman

Hoca bir önceki `max_bul` fonksiyonunu az değişiklikle, istenirse en büyük, istenirse en küçük elemanı bulacak hale getirmeyi sordu ve üç dakika süre verdi. Fonksiyon bir parametre daha alacak: x = 1 ise en büyük, değilse en küçük eleman bulunacak.

Bir öğrenci fonksiyona bir girdi daha alıp, içeride bu girdiye göre `if` ile en büyüğü ya da en küçüğü bulmayı önerdi. Başka bir öğrenci sohbete daha "hileli" bir yol yazdı: x 1'den farklıysa x'i −1 yapıp karşılaştırmada değerleri x ile çarpmak; böylece tek bir "büyük mü?" karşılaştırması iki iş birden görür. Hoca bunun da mümkün olduğunu söyledi.

Hocanın tahtada kurduğu çözüm iki dallıdır (ekrandan, 00:45:00). Çakışma olmasın diye çıkışlar bu kez `D` ve `ind` diye adlandırıldı:

```text
minmax(A, N, x)  ->  D, ind
  D = A[1]
  ind = 1
  x == 1 ?
      T: i <- 2 | 1 | N:  A[i] > D ? T: D = A[i], ind = i
      F: i <- 2 | 1 | N:  A[i] < D ? T: D = A[i], ind = i
  return
```

Hoca, tek döngülü bir sürüme göre bunun programı yavaşlatıp yavaşlatmadığını sordu. Cevap: bir etkisi olmaz, çünkü her çağrıda ya T dalındaki ya da F dalındaki döngü çalışır, ikisi birden çalışmaz. Karmaşıklık açısından fark yoktur.

## 7. Function overloading: matrisin en büyük ya da en küçük elemanı

Aradan sonra bir önceki fonksiyon `[D, ind] = minmax(Dizi, Boyut, bk)` olarak yeniden adlandırıldı; bk, en büyüğün mü en küçüğün mü istendiğini gösterir (ekrandan, 01:05:00).

### 7.1 Overloading fikri

Hoca aynı adla ikinci bir fonksiyon tanımladı: `[D, ind] = minmax(Matris, M, N, bk)`. Bu fonksiyon bir matrisin en büyük ya da en küçük elemanını bulacak. Buna function overloading denir. Fonksiyonlar yalnız adlarıyla değil, aldıkları parametrelerin sayısı ve tipiyle de ayırt edilir: birinin ilk parametresi dizi, diğerininki matristir; birinde üç parametre, diğerinde dört parametre vardır.

Aynı adı kullanmak zorunlu değildir; fonksiyona örneğin `MMminmax` gibi başka bir ad da verilebilirdi (ekrandan, 01:05:00). Aynı adı vermenin anlamı, iki fonksiyonun aslında aynı işi yapmasıdır: ikisi de en büyük ya da en küçük elemanı bulur, yalnız üzerinde çalıştıkları yapı farklıdır. Büyükten küçüğe ve küçükten büyüğe sıralamayı tek fonksiyonda parametreyle birleştirdiğimiz gibi, burada da dizi ve matris için ayrı adlı fonksiyonlar kurmak yerine tek ad kullanılır.

> **Ders sonrası not:** Hoca fonksiyonların "C tarafından ya da programlama dili açısından" parametre sayısı ve tipiyle ayırt edildiğini söyledi. C dili function overloading'i desteklemez; aynı adla iki fonksiyon tanımlamak C'de derleme hatasıdır. Overloading C++, Java gibi dillerde vardır. C'de iki fonksiyona farklı adlar verilmesi gerekir.

### 7.2 Matris sürümünü dizi sürümüyle yazmak

Asıl incelik, matris sürümünün dizi sürümü kullanılarak yazılmasıdır. Fikir (ekrandan, 01:05:00): matrisin her satırının en büyüğü (ya da en küçüğü) bulunup K adlı bir diziye yazılır; sonra K dizisinin en büyüğü (ya da en küçüğü) bulunur.

```text
minmax(Matris, M, N, bk)  ->  D, ind
  i <- 1 | 1 | M:  K[i] = 0                  (K dizisi sıfırlanır)
  i <- 1 | 1 | M:
      j <- 1 | 1 | N:  A[j] = Matris(i, j)    (i. satır A dizisine kopyalanır)
      [K[i], ind] = minmax(A, N, bk)          (satırın en büyüğü/en küçüğü)
  [D, ind] = minmax(K, M, bk)                 (K'nin en büyüğü/en küçüğü)
  return
```

İlk döngü bittiğinde K dizisinin her elemanı bir satırın sonucunu tutar. K'nin M elemanı vardır, çünkü matrisin M satırı vardır. bk parametresine hiç dokunulmaz; olduğu gibi iç çağrılara iletilir.

Hoca iki noktaya dikkat çekti. Birincisi, buradaki `ind` yalnız sonucun hangi satırda olduğunu gösterir, sütun bilgisi içermez; bunun için kodda değişiklik yapmak gerekir. İkincisi, yalnız bu fonksiyonun kodu yazılırsa program çalışmaz: dizi üzerinde çalışan `minmax` da yazılmış olmalıdır.

Başka bir yol olarak matrisin bütün elemanları tek bir diziye aktarılıp dizi sürümü bir kez, boyut olarak M·N ile çağrılabilir. Hoca bunun da yapılabileceğini söyledi.

**Soru:** K için ayrı bir dizi açmak yerine, matrise bir sütun/satır ekleyip satırların sonuçlarını oraya yazsak daha kısa ve verimli olur mu?
**Cevap:** Mümkündür ama matrisin yapısını bozmak gerekir: M×N'lik bir değişken M×(N+1)'lik hale getirilmeli, yani bellekte yeniden ayrılmalı ve tipi değişmelidir. Bu pek tercih edilmez; kullanıcı gönderdiği veri yapısının tipinin değiştirilip geri gönderilmesini istemez. Ayrı bir şey kullanmak yerine A dizisinin ya da matrisin son elemanlarının üzerine yazmak da mümkündür ama bu da istenmez, çünkü matrisin değerleri değişir ve o matris sonra başka işlerde kullanılacak olabilir.

## 8. Birbirine en yakın nokta çifti

### 8.1 Tek boyut

Problem: bir boyutta (sayı doğrusu üzerinde) noktalar var; birbirine en yakın iki noktanın indislerini bulmak istiyoruz (ekrandan, 01:15:00). Fonksiyon: `[ind1, ind2] = enyakin(A, N)`; N nokta sayısı, A noktaları tutan dizi. Sonuç değerler değil indislerdir; örneğin 3. ve 6. elemanlar en yakınsa `3, 6` döner. Öğrencilere altı dakika süre verildi.

Bir öğrenci önce noktaları sıralayıp en yakın iki noktanın yan yana olacağını kullanmayı önerdi. Hoca şunu söyledi: dizi sıralı verildiyse dizi üzerinden bir kez geçip ardışık elemanları karşılaştırmak yeter; N eleman için yaklaşık N karşılaştırma, yani doğrusal karmaşıklık. Dizi sıralı değilse önce sıralanabilir ya da sıralı olmadığı kabul edilip her eleman diğerleriyle karşılaştırılır. Derste ikinci yol çözüldü.

Her elemanı kendisinden sonraki bütün elemanlarla karşılaştırmak yeterlidir; bu iki döngü gerektirir. Başlangıç değeri olarak ilk iki elemanın uzaklığı alınır (ekrandan, 01:25:00):

```text
enyakin(A, N)  ->  ind1, ind2
  min_dist = |A[1] - A[2]|
  ind1 = 1
  ind2 = 2
  i <- 1 | 1 | N-1:
      j <- i+1 | 1 | N:
          |A[i] - A[j]| < min_dist ?
              T: min_dist = |A[i] - A[j]|
                 ind1 = i
                 ind2 = j
  return
```

### 8.2 İki boyut: Manhattan ve Öklid uzaklığı

Noktalar iki boyutlu uzayda olursa A artık bir dizi değil, N×2'lik bir matristir: her satır bir noktanın x ve y koordinatlarını tutar. Hoca uzaklık için Manhattan uzaklığını kullanmayı önerdi: iki nokta arasındaki yatay farkla dikey farkın toplamı. Bu durumda değiştirilmesi gereken tek yer, `|A[i] − A[j]|` ifadesidir (ekrandan, 01:35:00):

$$d_{\text{Manhattan}}(i,j) = |A[i,1]-A[j,1]| + |A[i,2]-A[j,2]|$$

**Soru:** İki nokta arasındaki uzaklık kareler toplamıyla bulunmuyor muydu?
**Cevap:** O Öklid uzaklığıdır: iki nokta arasındaki düz çizginin uzunluğu. Başka uzaklık ölçüleri de vardır; Manhattan uzaklığı onlardan biridir. Öklid uzaklığıyla da yazılabilir (ekrandan, 01:35:00):

$$d_{\text{Öklid}}(i,j) = \sqrt{(A[i,1]-A[j,1])^2 + (A[i,2]-A[j,2])^2}$$

> **Ek bilgi (derste anlatılmadı):** "Manhattan" adı, sokakları dik açılı ızgara biçiminde olan bir şehirde bir noktadan diğerine binaların arasından gidilen yolun uzunluğundan gelir. Aynı nokta çifti için Manhattan uzaklığı Öklid uzaklığından hiçbir zaman küçük değildir.

### 8.3 K boyut

Sonra noktaların K boyutlu uzayda olduğu durum soruldu: A, N×K'lık bir matristir (ekrandan, 01:30:00). Bir öğrenci üç döngü değişkeni gerektiğini, birinin boyut üzerinde artması gerektiğini söyledi; hoca bunu doğruladı. Olası nokta çiftlerini dolaşmak için iki döngü (i ve j), iki nokta arasındaki uzaklığı K boyut üzerinden toplamak için üçüncü bir döngü (k) gerekir.

Bu kez başlangıçta `min_dist`'e çok büyük bir değer verildi ("sonsuza yakın"), indislere de 0 (ekrandan, 01:40:00). <!-- BELİRSİZ: tahtadaki büyük başlangıç değerinin basamak sayısı karede net okunmuyor -->

```text
enyakin(A, N, K)  ->  ind1, ind2
  min_dist = çok büyük bir değer (tahtada 100000.0 gibi bir sayı)
  ind1 = 0
  ind2 = 0
  i <- 1 | 1 | N-1:
      j <- i+1 | 1 | N:
          dist = 0
          k <- 1 | 1 | K:
              dist = dist + |A(i,k) - A(j,k)|
          dist < min_dist ?
              T: min_dist = dist
                 ind1 = i
                 ind2 = j
  return
```

İç döngü i. satırla j. satırın her sütunundaki farkların mutlak değerlerini toplar; sonuç iki nokta arasındaki Manhattan uzaklığıdır.

Karmaşıklık: en içteki satırdan kaç kez geçildiğine bakılır. Hoca bunu $N^2 \cdot K$ olarak verdi; boyut arttıkça işlem sayısı da artar.

> **Ek bilgi (derste anlatılmadı):** Tam sayım yapılırsa i ve j döngüleri $\frac{N(N-1)}{2}$ çift üretir, en içteki satır da $\frac{N(N-1)}{2} \cdot K$ kez çalışır. Bu, $N^2 K$ ile aynı mertebededir.

## 9. İki ayrı küme arasında en uyumlu çift

Problem (ekrandan, 01:45:00): bir eşleştirme sitesinde her kullanıcıya aynı D soru sorulmuş. Sitede M erkek ve N kadın var. Cevaplar iki matriste tutuluyor: `E` (M×D) erkeklerin, `K` (N×D) kadınların cevapları. Soru: birbirine en uyumlu erkek-kadın çifti hangisidir? Uyum, sorulara verilen cevapların yakınlığıyla ölçülür; birbirine en yakın cevapları verenler en uyumlu kabul edilir. Öğrencilere on dakika süre verildi.

Hocanın verdiği ipucu: burada bir matrisin kendi satırları karşılaştırılmıyor; her erkek her kadınla karşılaştırılacak. Önceki problemde döngüler `i = 1..N` ve `j = i+1..N` idi, yani matris kendi içinde dolaşılıyordu. Burada iki matris üzerinde hareket edilir: dış döngü 1'den M'e, iç döngü 1'den N'e gider, ikisi de 1'den başlar. Temel fark budur.

Çözüm (ekrandan, 02:00:00):

```text
en_uygun(E, M, K, N, D)  ->  ind1, ind2
  min_dist = sonsuz (çok büyük bir değer)
  ind1 = ind2 = 0
  i <- 1 | 1 | M:
      j <- 1 | 1 | N:
          dist = 0
          k <- 1 | 1 | D:
              dist = dist + |E[i,k] - K[j,k]|
          dist < min_dist ?
              T: min_dist = dist
                 ind1 = i
                 ind2 = j
  return
```

> **Ders sonrası not:** Tahtada iç satır `dist = dist + |E[i,k] − K[i,k]|` diye yazıldı ve sözlü olarak da öyle okundu (ekrandan, 02:00:00). Kadınların indisi j olduğu için doğrusu `|E[i,k] − K[j,k]|`'dir; yukarıdaki diyagramda düzeltilmiş hali verildi.

**Soru (öğrenci yorumu):** Bu soru bir önceki (K boyutlu) sorudan çok daha anlaşılır oldu.
**Cevap:** Hoca karşı soru sordu: birbirine en benzeyen iki erkek istenseydi ne yapılırdı? Öğrenci ilk erkeği diğer bütün erkeklerle karşılaştıracağını söyledi. Hoca, bunun bir önceki soruyu (aynı matrisin satırlarını karşılaştıran `enyakin`) çözmek demek olduğunu belirtti. En benzer iki erkek ya da en benzer iki kadın sorusu önceki çözümle, erkek-kadın sorusu ise iki matrisli çözümle yapılır.

## 10. Fonksiyonları yeniden kullanma: doktor-hasta teşhis örneği

### 10.1 Veri

Son problemde yeni bir veri tanımlandı (ekrandan, 02:15:00):

- D doktor, H hasta.
- `T` (D×H) teşhisler matrisi: her doktor her hastaya bir teşhis koymuş. `T(i, j)`, i. doktorun j. hastaya koyduğu teşhisin kodudur.
- Teşhisler 1 ile 100 arasında kodlarla girilmiş (örneğin bir kod Covid'e, bir başkası faranjite karşılık gelir).
- `G` (H elemanlı) gerçek teşhisler dizisi: her hastanın gerçekte sahip olduğu hastalığın kodu.

Örneğin bir doktor bir hastaya 89 demiş ve G'de de o hasta için 89 yazıyorsa doktor doğru teşhis koymuştur.

Hoca bu verinin önceki problemlerden önemli bir farkını vurguladı: kodlarla hastalıkların benzerliği arasında bir ilişki yoktur. 88 ile 89'un, 89 ile 1'e göre "daha yakın" olduğu söylenemez; bunlar yalnız koddur. Sorulara verilen cevaplarda ya da koordinatlarda 6 ile 7 arasında, 6 ile 1 arasındakinden daha fazla benzerlik vardır. Teşhis kodlarında ise doğru cevap 6 iken 7 demekle 1 demek arasında fark yoktur; ikisi de yanlıştır, yalnız 6 doğrudur.

> **Ek bilgi (derste anlatılmadı):** Bu tür değişkenlere kategorik (nominal) değişken denir. Kategorik vektörler arasında farklı olan konumların sayısına Hamming uzaklığı denir; aşağıdaki `enyakin2` fonksiyonunun hesapladığı uzaklık budur.

### 10.2 En başarılı doktor

Bir doktorun başarısı, satırı G ile karşılaştırılıp kaç konumda aynı olduğu sayılarak bulunur; bu sayı o doktorun H hastadan kaçına doğru teşhis koyduğudur. Sonra bu sayıların en büyüğü bulunur. Fonksiyonlarla (ekrandan, 02:15:00):

```text
basarilar = kisisel_basari(T, D, H, G)       (D elemanlı dizi)
[deg, ind] = minmax(basarilar, D, max)       (ind: en başarılı doktor)
```

Hoca `kisisel_basari` fonksiyonunu yazmadı, öğrencilerin yazmasını istedi (bkz. Örnek Sorular). En büyük elemanı bulmak için daha önce yazılmış `minmax` kullanıldı.

### 10.3 En benzer iki doktor

Doktorlar, H boyutlu uzayda noktalar gibi düşünülebilir; birbirine en benzeyen iki doktor, hastalara koydukları teşhisler üzerinden bulunur. Bu, K boyutlu `enyakin` fonksiyonuna çok benzer; tek ama temel fark uzaklığın hesaplanmasıdır. Kodlar arasındaki farkları alıp toplamak anlamsızdır (birinin 8, diğerinin 9 demesi fark 1 demek değildir). Bunun yerine farklı teşhis sayısı sayılır (ekrandan, 02:15:00):

```text
[ind1, ind2] = enyakin2(T, D, H)
    ... üç iç içe döngü aynı ...
    T(i,k) != T(j,k) ise dist = dist + 1    (eşitse dist değişmez)
```

Önceki `enyakin` ile karışmasın diye bu fonksiyona `enyakin2` adı verildi. Fonksiyonun içinde yine üç döngü vardır.

### 10.4 En benzer iki hasta

Hasta benzerliği de gerçek hastalıklara göre değil, doktorların koyduğu teşhislere göre ölçülür. Hocanın ipucu: T'nin transpozu alınır. `TT`, H×D'lik bir matristir; artık satırlar hastalardır. Sonra aynı `enyakin2` fonksiyonu, H ile D'nin yeri değiştirilerek çağrılır (ekrandan, 02:25:00):

```text
TT = transpose(T, D, H)
[ind3, ind4] = enyakin2(TT, H, D)        (en benzer iki hasta)
```

### 10.5 En nadir konan teşhis

T matrisinde en nadir konan teşhisi bulmak için hoca önceki haftalarda seçimde partilere verilen oyların sayıldığı örneği hatırlattı: burada partilerin yerini teşhis kodları alır. Kodlar 1-100 arasında olduğu için 100 elemanlı bir frekans dizisi tutulur; 89. eleman, 89 kodlu teşhisin T içinde kaç kez geçtiğini gösterir.

Frekans fonksiyonu sonra başka yerlerde de kullanılacağı için matris üzerinde değil dizi üzerinde çalışacak biçimde tasarlandı. Bu yüzden önce matris diziye çevrilir (ekrandan, 02:25:00):

```text
A = diziye_cevir(T, D, H)                    (D*H elemanlı dizi)
frekanslar = frekans_bul(A, D*H)             (100 elemanlı dizi)
[deg, ind] = minmax(frekanslar, 100, min)    (ind: en nadir teşhis)
```

Hoca burada da önceden yazılmış fonksiyonların (en büyük/en küçük bulma, frekans bulma, en yakın çift bulma) farklı problemlerde tekrar tekrar kullanıldığını gösterdi: fonksiyonlar bir kez yazılıp defalarca kullanılan yapılardır.

### 10.6 "Demokrasi usulü" teşhiste yanlış teşhis konan hastalar

Son soru: her hastaya D doktor teşhis koymuştur. Hasta, kendisine konan teşhisler arasında en çok tekrarlananı seçerse ("demokrasi usulü"), hangi hastalara yanlış teşhis konmuş olur? Yani i. sütunda en çok tekrar eden kod `G[i]` ile aynıysa durum iyidir, değilse kötüdür.

Fonksiyon `yanlis_teshis(T, D, H, G)` adını aldı ve `KL` dizisini döndürür; `KL[i] = 1`, i. hastaya yanlış teşhis konduğu anlamına gelir. G de gönderilir, çünkü gerçek teşhislerle karşılaştırma yapılacaktır. Çözüm (ekrandan, 02:30:00):

```text
yanlis_teshis(T, D, H, G)  ->  KL
  i <- 1 | 1 | H:  KL[i] = 0
  i <- 1 | 1 | H:                                (her hasta için)
      j <- 1 | 1 | D:  Teshis[j] = T(j, i)       (i. sütun diziye alınır)
      frekanslar = frekans_bul(Teshis, D)        (100 elemanlı)
      [deg, secim] = minmax(frekanslar, 100, max)
      secim != G[i] ?
          T: KL[i] = 1
  return
```

> **Ders sonrası not:** Tahtada kopyalama satırı `Teshis[j] = T(i, j)` diye yazıldı (ekrandan, 02:30:00). Ancak T, D×H'lik (doktor × hasta) bir matristir ve i hasta, j doktor indisidir; i. hastanın sütununu almak için doğrusu `Teshis[j] = T(j, i)`'dir. Yukarıdaki diyagramda düzeltilmiş hali verildi.

Burada `minmax` fonksiyonundan dönen indis (`secim`), en çok tekrar eden teşhisin kodudur; çünkü frekans dizisinin k. elemanı k kodlu teşhisin sayısını tutar.

## Örnek Sorular

### Soru 1 (ekrandan, 00:40:00; derste sözlü, 00:36:11)

`max_bul(A, N)` fonksiyonunu, eklenen bir x parametresine göre x = 1 ise dizinin en büyük, değilse en küçük elemanını ve indisini bulacak biçimde değiştirin.

> **Çözüm (derste verildi):** Başta `D = A[1]`, `ind = 1`; `x == 1` karar kutusunun T dalında `A[i] > D` ile, F dalında `A[i] < D` ile güncelleyen ayrı birer döngü çalıştırılır (Bölüm 6). Her çağrıda yalnız bir dal çalıştığı için karmaşıklık değişmez. Değerleri işaretle çarpan tek döngülü bir sürüm de mümkündür.

### Soru 2 (ekrandan, 01:05:00)

Bir dizinin en büyük ya da en küçük elemanını bulan `minmax(A, N, bk)` fonksiyonunu kullanarak bir matrisin en büyük ya da en küçük elemanını bulan `minmax(Matris, M, N, bk)` fonksiyonunu yazın.

> **Çözüm (derste verildi):** Her satır bir A dizisine kopyalanır, `[K[i], ind] = minmax(A, N, bk)` ile satır sonucu K'ye yazılır; sonra `[D, ind] = minmax(K, M, bk)` çağrılır (Bölüm 7.2). Dönen indis yalnız satırı gösterir.

### Soru 3 (ekrandan, 01:15:00)

Bir boyutta N noktanın değerlerini tutan A dizisi veriliyor. Birbirine en yakın iki noktanın indislerini döndüren `[ind1, ind2] = enyakin(A, N)` fonksiyonunu yazın.

> **Çözüm (derste verildi):** `min_dist = |A[1] − A[2]|`, `ind1 = 1`, `ind2 = 2`; i = 1..N−1, j = i+1..N; `|A[i] − A[j]| < min_dist` ise üç değişken güncellenir (Bölüm 8.1). Dizi sıralıysa yalnız ardışık elemanları karşılaştırmak yeter.

### Soru 4 (derste sözlü, 01:24:13 ve 01:29:02)

Noktalar iki boyutlu uzayda (A, N×2) olsaydı, sonra K boyutlu uzayda (A, N×K) olsaydı çözümde ne değişirdi? Mesafe Manhattan uzaklığıyla ölçülsün.

> **Çözüm (derste verildi):** İki boyutta karşılaştırma `|A[i,1] − A[j,1]| + |A[i,2] − A[j,2]| < min_dist` olur. K boyutta üçüncü bir döngü (k = 1..K) ile `dist = dist + |A(i,k) − A(j,k)|` toplanır ve `dist < min_dist` sorulur (Bölüm 8.3). Karmaşıklık $N^2 K$ mertebesindedir.

### Soru 5 (ekrandan, 01:45:00)

M erkek ve N kadından oluşan bir sitede herkese aynı D soru sorulmuş; cevaplar `E` (M×D) ve `K` (N×D) matrislerinde. Birbirine en uyumlu (cevapları en yakın) erkek-kadın çiftini bulan fonksiyonu yazın.

> **Çözüm (derste verildi):** `en_uygun(E, M, K, N, D)`: i = 1..M, j = 1..N, k = 1..D ile `dist = dist + |E[i,k] − K[j,k]|`; `dist < min_dist` ise `min_dist`, `ind1 = i`, `ind2 = j` güncellenir (Bölüm 9).

### Soru 6 (derste sözlü, 02:01:22)

Aynı veride birbirine en benzeyen iki erkeği bulmak istenseydi ne yapılırdı?

> **Çözüm (derste verildi):** E matrisi üzerinde, aynı matrisin satırlarını karşılaştıran K boyutlu `enyakin(E, M, D)` çözümü uygulanır (i = 1..M−1, j = i+1..M).

### Soru 7 (derste sözlü, 02:07:08; ekrandan, 02:15:00)

D×H'lik teşhis matrisi T ve gerçek teşhisler dizisi G veriliyor. En başarılı doktoru bulun. `basarilar = kisisel_basari(T, D, H, G)` fonksiyonunu yazın.

Derste akış şu çağrılarla verildi: `basarilar = kisisel_basari(T, D, H, G)`, sonra `[deg, ind] = minmax(basarilar, D, max)`. `kisisel_basari` fonksiyonunun içi derste yazılmadı.

> **Çözüm (derste verilmedi):** Her doktor i için `basarilar[i]`, `T(i, j) == G[j]` olan j sayısıdır. Aşağıdaki C programı ajan tarafından yazıldı ve `gcc -Wall -Wextra -std=c99` ile derlenip küçük bir örnekle çalıştırıldı (C'de indisler 0'dan başlar; çıktıda doktorlar 1'den numaralandı).

```c
#include <stdio.h>

#define D 3
#define H 5

/* Her doktorun kac hastaya dogru teshis koydugunu sayar. */
void kisisel_basari(int T[D][H], int d, int h, const int G[], int basarilar[])
{
    for (int i = 0; i < d; i++) {
        basarilar[i] = 0;
        for (int j = 0; j < h; j++)
            if (T[i][j] == G[j])
                basarilar[i]++;
    }
}

/* bk == 1 ise en buyuk, degilse en kucuk elemani ve indisini bulur. */
int minmax(const int A[], int n, int bk, int *ind)
{
    int deger = A[0];
    *ind = 0;
    for (int i = 1; i < n; i++) {
        if ((bk == 1 && A[i] > deger) || (bk != 1 && A[i] < deger)) {
            deger = A[i];
            *ind = i;
        }
    }
    return deger;
}

int main(void)
{
    int T[D][H] = { {89, 3, 5, 12, 40},
                    {89, 4, 5, 12, 41},
                    {88, 3, 5, 11, 40} };
    int G[H] = {89, 3, 5, 12, 40};
    int basarilar[D], ind;

    kisisel_basari(T, D, H, G, basarilar);
    for (int i = 0; i < D; i++)
        printf("doktor %d: %d dogru teshis\n", i + 1, basarilar[i]);
    int deger = minmax(basarilar, D, 1, &ind);
    printf("en basarili doktor: %d (%d dogru)\n", ind + 1, deger);
    return 0;
}
```

Çıktı:

```text
doktor 1: 5 dogru teshis
doktor 2: 3 dogru teshis
doktor 3: 3 dogru teshis
en basarili doktor: 1 (5 dogru)
```

C'de iki değer döndürülemediği için `minmax`, değeri `return` ile, indisi ise işaretçi parametre (`int *ind`) üzerinden verir.

### Soru 8 (derste sözlü, 02:11:33 ve 02:15:03)

Hastalara koydukları teşhislere göre birbirine en çok benzeyen iki doktoru, sonra birbirine en çok benzeyen iki hastayı bulun. Bunu daha önce yazılmış fonksiyonlara dayanarak yapın.

> **Çözüm (derste verildi):** Kodlar kategorik olduğu için uzaklık "farklı teşhis sayısı"dır: `T(i,k) ≠ T(j,k)` ise `dist = dist + 1`. Bu değişiklikle elde edilen `enyakin2(T, D, H)` en benzer iki doktoru verir. Hastalar için `TT = transpose(T, D, H)` alınıp `enyakin2(TT, H, D)` çağrılır (Bölüm 10.3-10.4).

### Soru 9 (derste sözlü, 02:18:06)

T matrisinde en nadir konan teşhisi bulun.

> **Çözüm (derste verildi):** `A = diziye_cevir(T, D, H)`, `frekanslar = frekans_bul(A, D*H)` (100 elemanlı), `[deg, ind] = minmax(frekanslar, 100, min)`; ind en nadir teşhisin kodudur (Bölüm 10.5).

### Soru 10 (derste sözlü, 02:23:03; ekrandan, 02:30:00)

Her hasta, kendisine konan D teşhis arasında en çok tekrarlananı seçerse hangi hastalara yanlış teşhis konmuş olur? `KL` dizisinde yanlış teşhis konan hastaları 1 ile işaretleyen `yanlis_teshis(T, D, H, G)` fonksiyonunu yazın.

> **Çözüm (derste verildi):** KL sıfırlanır; her hasta i için i. sütun `Teshis` dizisine alınır, `frekans_bul(Teshis, D)` ve `minmax(frekanslar, 100, max)` ile en çok konan teşhis (`secim`) bulunur; `secim ≠ G[i]` ise `KL[i] = 1` (Bölüm 10.6).

## Dersin Toparlaması

Bu derste fonksiyonun ne olduğu (isimlendirilmiş, parametre alabilen, diğer fonksiyonlarca çağrılan algoritma), neden kullanıldığı (yeniden kullanım, birlikte çalışma, kolay düzeltme, belgelendirme) ve akış diyagramında nasıl gösterildiği ele alındı. Parametrelerin çağrı sırasında sıraya göre eşlendiği, fonksiyon içinde yeniden okunmaması gerektiği, fonksiyon çağrısının küçük bir zaman maliyeti olduğu ve parametrelerin hem farklı veri hem farklı davranış için kullanıldığı gösterildi. Aynı adla farklı parametreli fonksiyon tanımlama (overloading) fikri, matrisin en büyük/en küçük elemanını dizi sürümünü kullanarak bulan örnekle işlendi.

Dersin ikinci yarısında en yakın nokta çifti problemi bir boyuttan iki ve K boyuta, sonra iki ayrı küme arasındaki eşleşmeye genişletildi. Son olarak doktor-hasta teşhis örneğinde `minmax`, `enyakin2`, `frekans_bul` ve `transpose` gibi fonksiyonlar farklı sorular için tekrar tekrar birleştirildi. Hocanın ana mesajı, fonksiyonların bir kez yazılıp farklı problemlerde defalarca kullanılabildiği ve bu bakış açısıyla daha etkili kod yazılabildiğiydi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
