# Ders 9 Genişletilmiş Notu: Parantezli İfadelerde Yığıt, Kuyruk ve Dairesel Kuyruk, Ağaçlara Giriş

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Parantezli İfadelerin Yığıtla İşlenmesi
- 2. Gerçek Derleyicilerde Aritmetik İşlem
- 3. Bir Yığıttaki En Küçük Elemanı Bulma
- 4. Kuyruk (Queue) Veri Yapısı
- 5. Kuyruğu Dizi ile Gerçekleme
- 6. Dairesel Kuyruk (Circular Queue)
- 7. Kuyruğu Bağlı Liste ile Gerçekleme
- 8. Kuyruk İşlemleri ve Normal Dizi Kuyruğunun Fonksiyonları
- 9. Dairesel Kuyruğun Fonksiyonları
- 10. Yığıt ve Kuyruk Karşılaştırması
- 11. Statik ve Dinamik Gerçekleme
- 12. Doğrusal ve Doğrusal Olmayan Veri Yapıları
- 13. Ağaç Veri Yapısına Giriş
- Örnek Sorular
- Dersin Toparlaması

## 1. Parantezli İfadelerin Yığıtla İşlenmesi

Önceki derste operatör ve operandlarla infix ifadenin postfix'e çevrilmesi ve hesaplanması görülmüştü, ama o örnekte parantez yoktu. Bu ders aynı yöntemin parantezli bir ifadeye uygulanmasıyla başladı. Tahtadaki örnek şudur (ekrandan, 00:20:00):

- Infix: `3*(5+4/1)-2`
- Postfix: `3541/+*2-`

Postfix'e çevrilince parantezlerden kurtulunur; ifade yalnız işlem önceliklerine göre sıralanmış operand ve operatörlerden oluşur. İşlem için iki yığıt kullanılır: biri operatörler (operators), biri operandlar (operand) için.

### 1.1 Push ve pop öncelikleri

Hoca, parantezli ifadelerde önceliğin push sırasında ve yığıtta beklerken (pop sırasında) farklı olduğunu gösteren bir tablo çizdi (ekrandan, 00:20:00):

| Öncelik | Push | Pop |
|---|---|---|
| En yüksek | `(` | `*` `/` |
| Orta | `*` `/` | `+` `-` |
| En düşük | `+` `-` | `(` |

Aç parantez geldiği anda her zaman push edilir; bu yüzden push tarafında en yüksek önceliktedir. Yığıtın içinde beklerken ise en düşük önceliğe sahiptir; böylece üstüne gelen hiçbir operatör onu yığıttan çıkaramaz. Hoca tabloyu yazarken önce pop sütununa yanlışlıkla kapa parantez yazdı, sonra bunu aç parantez olarak düzeltti.

Kapa parantez hiçbir zaman push edilmez. Kapa parantez geldiğinde aç parantez görülene kadar yığıttaki işlemler sırayla yapılır; aç parantez görülünce o da yığıttan atılır ve kalan ifadeyle devam edilir.

### 1.2 Adım adım çözüm

İfade `3*(5+4/1)-2` soldan sağa okunur:

- 3 operand yığıtına konur.
- `*` operatör yığıtına konur.
- `(` operatör yığıtına konur.
- 5 operand yığıtına konur.
- `+` gelir. Tepede aç parantez vardır ve yığıttaki aç parantez en düşük önceliklidir; `+` push edilir. Derste bir öğrenci de parantez içi henüz bitmediği için push yapılacağını söyledi.
- 4 operand yığıtına konur.
- `/` gelir. Derste bir öğrenci önce `+`nın pop edileceğini söyledi. Hoca bunun yanlış sonuç vereceğini gösterdi: önce 4'ün 1'e bölünmesi gerekir. Tepedeki `+`, gelen `/`dan düşük öncelikli olduğu için `/` push edilir (tahtada `/` `+`nın üstündedir).
- 1 operand yığıtına konur. Bu anda operand yığıtı alttan üste `3, 5, 4, 1`, operatör yığıtı `*, (, +, /` olur.
- `)` gelir. Push edilmez; aç parantez görülene kadar işlem yapılır:
  - `/` pop edilir, operandlardan 1 ve 4 alınır: `4/1 = 4`. Operand yığıtı `3, 5, 4` olur.
  - `+` pop edilir: `5+4 = 9`. Operand yığıtı `3, 9` olur.
  - `(` görülür ve atılır. Operatör yığıtında yalnız `*` kalır.
- `-` gelir. Tepedeki `*`, `-`dan yüksek önceliklidir; `*` pop edilir: `3*9 = 27`. Sonra `-` push edilir.
- 2 operand yığıtına konur.
- İfade biter; `-` pop edilir: `27-2 = 25`.

Sonuç 25'tir (ekrandan, 00:20:00).

> **Hocanın vurgusu:** Parantezler işin içine girince aç parantez push edilir. Kapa parantez görülene kadar işlem önceliği gözetilerek her şey daha önce görüldüğü gibi yapılır. Kapa parantez görülünce aç parantez görülene kadar olan bütün işlemler yapılır, sonra kalınan yerden devam edilir.

## 2. Gerçek Derleyicilerde Aritmetik İşlem

Hoca, ilk örnekte postfix dönüşümünün ve hesaplamanın sanki birlikte yapılıyormuş gibi anlatıldığını, gerçek derleyicilerin de tam olarak böyle çalıştığını söyledi: derleyici önce bütün ifadeyi postfix'e çevirip sonra hesaplamaz, iki yığıtla dönüşümü ve hesaplamayı aynı anda yürütür. Bunu pekiştirmek için öğrencilerle birlikte ikinci bir örnek çözüldü (ekrandan, 00:25:00):

$$X = 5 * (4/2 + 3*6) - 7$$

Adımlar:

- 5 operandlara, `*` operatörlere, `(` operatörlere, 4 operandlara, `/` operatörlere, 2 operandlara konur.
- `+` gelir. Tepedeki `/` daha yüksek önceliklidir; `/` pop edilir, 2 ve 4 alınır: `4/2 = 2`. Sonuç push edilir. Sonra `+` push edilir.
- 3 operandlara konur. `*` gelir; tepedeki `+` daha düşük öncelikli olduğu için `*` push edilir. 6 operandlara konur. Bu anda operand yığıtı alttan üste `5, 2, 3, 6`, operatör yığıtı `*, (, +, *` olur.
- `)` gelir. Aç parantez görülene kadar:
  - `*` pop edilir: `3*6 = 18`. Operand yığıtı `5, 2, 18`.
  - `+` pop edilir: `2+18 = 20`. Operand yığıtı `5, 20`.
  - `(` atılır; operatör yığıtında `*` kalır.
- `-` gelir. Bir öğrenci `-`nın hemen yazılmayacağını, çünkü daha öncelikli çarpma işleminin beklediğini söyledi. `*` pop edilir: `5*20 = 100`. Sonra `-` push edilir.
- 7 operandlara konur. İfade bitince `-` pop edilir: `100-7 = 93`.

Sonuç $X = 93$'tür. Hoca çıkarma sırasında operand sırasına da dikkat çekti: yığıttan önce çıkan değer işlemin sağ operandıdır, yani `100-7` yapılır, `7-100` değil.

## 3. Bir Yığıttaki En Küçük Elemanı Bulma

Hoca ardından bir problem sordu: verilen bir yığıttaki en küçük eleman nasıl bulunur? Tahtadaki yığıt tepeden alta doğru `7, 1, 2, 6, 3, 5, 4` idi ve yanına boş ikinci bir yığıt çizildi (ekrandan, 00:30:00).

Tartışmada şu fikirler geçti:

- Bir öğrenci tepedeki değeri geçici bir değişkende tutup aşağı doğru ilerleyerek karşılaştırmayı önerdi. Hoca, yığıtta alttaki elemanlara doğrudan erişilemediğini, alttakine ulaşmak için üsttekini pop etmek gerektiğini hatırlattı.
- Bir başka öneri, iki değeri pop edip karşılaştırmak, küçük olanı saklamak, büyük olanı yığıta geri koymaktı. Hoca bu durumda aynı değerin tekrar tekrar karşılaştırılabileceğini sorguladı.
- İkinci bir yığıt kullanmanın daha avantajlı göründüğü konuşuldu: karşılaştırmada küçük olan değer bir tarafa, diğeri öbür yığıta aktarılabilir.

Hoca, sınıftan yeterince fikir çıkmadığı için problemi bilerek açık bıraktı ve üzerinde düşünülmesini istedi; derste kesin bir çözüm verilmedi.

## 4. Kuyruk (Queue) Veri Yapısı

### 4.1 Tanım

Kuyruk da yığıt gibi soyut (abstract) bir veri yapısıdır. Bu kavramsal yapıyı gerçeklemek için genellikle dizi ya da bağlı liste kullanılır. Kuyruk "ilk gelen ilk hizmet alır" mantığıyla çalışır: First In First Out, kısaca FIFO (ekrandan, 00:45:00).

Tahtadaki çizimde kuyruğa sırasıyla `A, B, C, D` gelmiştir. Kuyruğun başı `front`, sonu `rear` olarak adlandırılır. İlk gelen A birinci, B ikinci, C üçüncü, D dördüncü sırada hizmet alır.

### 4.2 Günlük hayattan örnekler

Hoca, kuyruk mantığının hayatın hemen her yerinde karşımıza çıktığını söyledi: banka açılmadan önce kapıda bekleyenler numaratör sırasına göre hizmet alır; yemekhanede ve otobüs durağında sıraya girilir. Araya kaynak yapmak kuyruğu bozmaya çalışmaktır; adil bir kuyrukta hangi sırayla gelindiyse o sırayla hizmet alınır.

Bilgisayar dünyasından örnekler de konuşuldu:

- Bir öğrenci, bilgisayarın işlemleri verilme sırasına göre yaptığını söyledi (önce A dosyası, sonra B dosyası açılır). Hoca bunu CPU'da bekleyen işlemlerle bağladı.
- Kesmeler (interrupt): klavyeye basıldığında ya da ağdan paket geldiğinde kesme oluşur ve bunlar da sırayla hizmet alır.
- Ağa bağlı ortak yazıcı: ilk talepte bulunanın evrakı önce basılır, diğerleri kuyrukta bekler.
- Çağrı merkezi: kuyrukta bekleyenlere birden fazla çalışan hizmet verir. Hoca buradan önemli bir noktaya dikkat çekti: kuyruğa tek bir noktadan hizmet verilmesi zorunlu değildir, birden fazla kaynak kuyruktaki işleri alabilir.

### 4.3 Kuyruk türleri

Hoca genel kuyruk dışında özel kuyruklar da olduğunu söyledi ve tahtaya şunları yazdı (ekrandan, 00:45:00):

- **Dairesel kuyruk (circular queue):** Kuyruğun sonu ile başı birleşir; bitiş noktasından sonra başlangıç noktasına dönülür. Böylece dizinin tamamı verimli kullanılır. Normal kuyrukta başlangıçtaki eleman çıktığında o yer bir daha kullanılmaz.
- **Öncelikli kuyruk (priority queue):** Bazı öğeler sıradan önce hizmet alır. Ağda hizmet kalitesi (quality of service) için video konferans paketleri daha düşük öncelikli paketlerden önce gönderilir. Bankada uzun süredir çalışan büyük bir müşteri, bankanın müşterisi olmayan birinden önce hizmet alabilir. Bu konu birkaç hafta sonra ayrıntılı işlenecek.
- **Çift uçlu kuyruk (double ended queue):** Bir öğrencinin önerisiyle eklendi; iki uçtan da eleman çıkarılabilen özel bir kuyruktur. Derste ayrıntısına girilmedi.

## 5. Kuyruğu Dizi ile Gerçekleme

Kuyruk dizi, bağlı liste ya da yığıt kullanılarak gerçeklenebilir. Yığıtla gerçekleme yaygın değildir; en sık dizi kullanılır.

### 5.1 Boş kuyruk ve ekleme

Kuyruktaki düzeni izlemek için iki gösterge kullanılır: `front` ve `rear`. Boş bir dizide ikisi aynı noktayı gösterir (ekrandan, 00:50:00). Derste bir öğrenci boş kuyrukta göstergelerin -1 ya da 0 olabileceğini söyledi; ilk çizimde ikisi aynı yeri gösterecek biçimde ele alındı.

Beş gözlü (0-4) dizide A geldiğinde 0 numaralı göze yerleşir ve `rear` ilerler. B, C, D arka arkaya geldiğinde, hiçbir eleman çıkmadıysa `front` hâlâ baştaki A'yı, `rear` ise sondaki elemanın yanını gösterir.

### 5.2 Çıkarma ve boşalan yer sorunu

Dizinin biraz daha uzun olduğunu varsayalım. A kuyruktan çıkarıldığında `front` B'yi gösterir, `rear` yerinde kalır. A'nın yeri teknik olarak boşalmıştır, ama normal bir kuyrukta bu yer bir sonraki tur için kullanılamaz: `front` da `rear` da yalnız ileri gider ve `rear` dizinin sonuna (MAX) vardığında kuyruk dolmuş sayılır, yeni eleman alınamaz.

Hoca bu boş alanın nasıl değerlendirilebileceğini sordu. Bir öğrenci alanın `free` edilebileceğini söyledi; hoca bunun yeri yeniden kullanmayı sağlamadığını belirtti. Bir başka öğrenci bütün elemanları bir adım başa almayı önerdi. Bu doğrudur: kuyruğun başındaki boş alanı kullanmak için elemanlar başa kaydırılır (sliding process). Tahtada `_ B C D` dizisinin `B C D _` hâline getirilmesi çizildi (ekrandan, 00:50:00). Ancak her çıkarmada ya da belli bir dolulukta elemanları kaydırmak maliyetlidir.

Bu nedenle tercih edilen yol dairesel kuyruktur: `rear` dizinin sonuna gelince başa döner ve boşalan yerler yeniden kullanılır. Bu, belleği çok daha verimli kullanmak demektir.

## 6. Dairesel Kuyruk (Circular Queue)

Altı gözlü (0-5) bir dizide `A, B, C, D` olsun; `front` A'yı, `rear` D'yi göstersin (ekrandan, 01:10:00). Hoca, `rear`ın son elemanı mı yoksa son elemandan sonraki boşluğu mu göstereceğinin, yığıttaki `top` gibi gerçeklemeye bağlı olduğunu belirtti.

- A'nın işi bittiğinde `front` B'yi, `rear` hâlâ D'yi gösterir. Dizide A'yı özellikle silmediğiniz sürece değeri orada durmaya devam eder, ama artık kuyruğun parçası değildir.
- Ardından E ve F gelir; `rear` dizinin son gözüne (5) ulaşır.
- G geldiğinde normal kuyrukta yer kalmamıştır. Dairesel kuyrukta ise A çıkarılmış olduğu için G, 0 numaralı göze A'nın üzerine yazılır. Dizinin yeni hâli `G B C D E F` olur; `front` B'yi, `rear` G'yi gösterir.

Yani dairesel kuyrukta eleman çıktıkça `front` ilerler; `rear` da `front`u yakalayana kadar onun peşinden, dizide modüler aritmetikle dönerek baştan itibaren boşalan yerleri kullanabilir.

## 7. Kuyruğu Bağlı Liste ile Gerçekleme

Bağlı listede kuyruk, birbirine bağlı düğümlerden oluşur (ekrandan, 01:15:00). Tahtada `A → B → C → D → E → F` listesi çizildi; `front` A'yı gösterir.

- **Ekleme:** Yeni eleman `rear` tarafına eklenir ve `rear` yeni düğümü gösterir. `rear`ın son elemanı mı yoksa son elemanın işaret ettiği boş yeri mi göstereceği yine gerçeklemeye bağlıdır.
- **Çıkarma:** A kuyruktan çıktığında `front` artık B'yi gösterir; kuyruğun yeni başlangıcı B olur. Ardından A'nın alanı `free` edilir. Böylece dizideki kaydırmaya göre daha az maliyetli bir çözüm elde edilir.

Hoca, tek yönlü bağlı listede normalde yalnız `head` tutulduğunu hatırlatıp burada ek olarak hangi bilginin tutulduğunu sordu. Bir öğrenci kuyruğun sonunun tutulduğunu söyledi. Hoca bunun `tail` olduğunu, `front`-`rear` ile `head`-`tail` arasında hiçbir fark olmadığını belirtti: bağlı listeyle kuyruk gerçeklerken başlangıç ve bitiş saklanmalı, eleman geldikçe ve çıktıkça güncellenmelidir.

## 8. Kuyruk İşlemleri ve Normal Dizi Kuyruğunun Fonksiyonları

### 8.1 İşlemler

Kuyrukta yığıttakine benzer işlemler vardır, ama push ve pop yerine farklı adlar kullanılır (ekrandan, 01:15:00):

- `isEmpty()`: kuyruk boş mu?
- `isFull()`: kuyruk dolu mu?
- `enQueue()`: kuyruğa eleman ekleme.
- `deQueue()`: kuyruktan eleman çıkarma.
- Her zaman olmasa da `front` ve `rear`ı ilk değerine getiren bir `initQueue()` yazılabilir.
- Gerektiğinde kuyruk büyütülebilir (resize); böylece alabileceği azami eleman sayısı artar.

Hoca kuyruk boyutunun önemini örneklerle anlattı. Ağ üzerinden gönderilen paketler karşı tarafta bir tampon (buffer) alanında kuyrukta saklanır ve geliş sırasıyla işlenir; kuyruk doluysa gelen paketler atılmak (discard) zorunda kalır. Benzer biçimde bir telefon birkaç gün kapalı kalırsa ona gönderilen SMS'ler sunucuda tamponlanır ve telefon açılınca aktarılır; tampon küçükse belli sayıdan sonraki mesajlar bekletilmez ve kaybolur.

### 8.2 isEmpty ve isFull

Tahtada iki sürüm yazıldı (ekrandan, 01:25:00). İlki eleman sayısını tutan bir `size` değişkeniyle çalışır:

```c
int isEmpty() {
    if (size == 0)
        return 1;
    else
        return 0;
}

int isFull() {
    if (size == MAX - 1)
        return 1;
    else
        return 0;
}
```

> **Ders sonrası not:** Tahtada sayaçlı sürümde dolu koşulu `size == MAX-1` yazıldı. `size` eleman sayısını tutuyorsa kuyruk `size == MAX` olduğunda doludur; `MAX-1` karşılaştırması `rear` indisiyle yapılan sürüme aittir.

İkinci sürüm `front` ve `rear` ile çalışır. Bir öğrenci önce `front == NULL` koşulunu önerdi; dizi indisleri için bunun yerine -1 kullanıldı. `front` ve `rear` boş kuyrukta -1'i gösterir; ilk eleman geldiğinde ikisi de 0'a gelir. Hoca iki gösterimin de (başlangıcın -1 ya da 0 alınması) doğru olabileceğini söyledi.

```c
int isEmpty() {
    if (front == -1)
        return 1;
    else
        return 0;
}

int isFull() {
    if (rear == MAX - 1)
        return 1;
    else
        return 0;
}
```

Dolu kontrolünde bir öğrenci `rear`ın MAX'a eşitliğine bakılmasını önerdi; indisler 0'dan başladığı için hoca bunu `MAX-1` olarak düzeltti. Hoca önemli bir ayrıntı ekledi: normal dizide bu koşul kuyruğun tamamen dolu olduğunu değil, bütün alanların kullanılmış olduğunu gösterir. Örneğin `A, B, C, D` gelmiş, baştan iki eleman çıkmışsa dizide iki boş yer vardır, ama `rear` sonu gösterdiği için kuyruk dolu sayılır. Seçeneklerden biri elemanları başa kaydırıp `rear`ı da geri çekmektir; o zaman `rear == MAX-1` olmadığı için o iki yer yeniden kullanılabilir.

### 8.3 enQueue

Ekleme önce dolu kontrolü yapar. Bir öğrenci doğrudan `rear`ı artırıp değeri yazmayı önerdi; hoca bundan önce kuyruğun dolu olup olmadığına bakılması gerektiğini sordu ve öğrenci `isFull` kontrolünü ekledi. Fonksiyon başarıyı 1, başarısızlığı 0 ile bildirir:

```c
int enQueue(int val) {
    if (isFull())
        return 0;
    else {
        rear++;
        q[rear] = val;
        return 1;
    }
}
```

Bu, dairesel olmayan basit bir dizide eleman ekleme biçimidir.

### 8.4 deQueue

Çıkarılan eleman bir işaretçi parametresiyle (`int *x`) geri verilir. Önce boşluk kontrolü yapılır. Bir öğrenci önce `front`u artırıp sonra değeri almayı önerdi; hoca işlem sırasının böyle olmayacağını, önce `*x = q[front]` ile değerin alınması gerektiğini belirtti. Ardından `front` bir ilerletilir (ara adım eklendi) ve 1 döndürülür.

```c
int deQueue(int *x) {
    if (isEmpty())
        return 0;
    else {
        *x = q[front];
        front++;
        return 1;
    }
}
```

<!-- BELİRSİZ: Normal dizi kuyruğunun enQueue/deQueue kodu ekrana yazılırken kare alınmadı; kod altyazıdan kuruldu. front++ satırının tahtada açıkça yazılıp yazılmadığı altyazıdan net değil. -->

> **Ders sonrası not:** Boş kuyrukta `front = -1` alınırsa, bu basit `enQueue` ilk eklemede `front`u 0'a çekmediği için `isEmpty` doğru çalışmaz. Dairesel kuyruk sürümünde (Bölüm 9) yapıldığı gibi ilk eklemede `front == -1` ise `front = 0` yapılmalıdır.

`initQueue` fonksiyonunun yazılması öğrencilere bırakıldı.

## 9. Dairesel Kuyruğun Fonksiyonları

### 9.1 İzleme örneği

Fonksiyonlar değişir mi sorusuna geçmeden önce hoca altı gözlü (0-5) bir dairesel kuyrukta işlem dizisini izledi (ekrandan, 01:45:00). Başta `A, B, C, D` vardır; `front` A'yı, `rear` D'yi gösterir.

| İşlem | Sonuç | front | rear |
|---|---|---|---|
| DeQueue | A çıkar | 1 | 3 |
| DeQueue | B çıkar | 2 | 3 |
| EnQueue E | 4. göze | 2 | 4 |
| EnQueue F | 5. göze | 2 | 5 |
| DeQueue | C çıkar | 3 | 5 |
| EnQueue G | 0. göze | 3 | 0 |

Son durumda dizi `G, (B), (C), D, E, F` biçimindedir; B ve C değerleri dizide durur ama kuyruğun parçası değildir. `rear` 0'ı, `front` 3'ü gösterir. Ara satırlardaki değerler tahtada yalnız EnQueue F sonrası (2, 5), DeQueue C sonrası (3, 5) ve EnQueue G sonrası (3, 0) için yazıldı; diğerleri anlatımdan kuruldu (ara adım eklendi). Bu tablo ders sonrasında bir Python benzetimiyle de izlendi ve aynı değerler elde edildi.

Hoca ardından öğrencilerden dairesel kuyruk için `isEmpty`, `isFull`, `enQueue` ve `deQueue` fonksiyonlarını birkaç dakikada yazmalarını istedi.

### 9.2 initQueue ve isEmpty

Önce `front` ve `rear` -1 yapılarak kuyruk ilk değerine getirilir. Boşluk için yalnız `front == -1` bakmak yeterlidir; hoca `front` ile `rear`ın eşitliğine ayrıca bakmaya gerek olmadığını, `else` yazmaya da gerek olmadığını söyledi (ekrandan, 01:45:00).

```c
void initQueue() {
    front = -1;
    rear = -1;
}

int isEmpty() {
    if (front == -1)
        return 1;
    return 0;
}
```

> **Ders sonrası not:** Tahtada `initQueue` gövdesi `int front = -1, rear = -1;` olarak yazıldı. Bu satır fonksiyon içinde yeni yerel değişkenler tanımlar; global `front` ve `rear` değişmez. Doğrusu, yukarıdaki gibi `int` yazmadan atama yapmaktır.

### 9.3 isFull

Dolu koşulu bu dersin en çok tartışılan kısmı oldu.

- Bir öğrenci `front + rear` toplamının `SIZE-1`e ulaşmasına bakılmasını önerdi. Hoca birkaç örnekle bunu sınadı. `A..F` ile baştan sona dolu dizide `front = 0`, `rear = 5`, toplam 5 eder. Ama dolu bir dizide `front` ile `rear` yan yana herhangi bir yerde olabilir (0 ile 1, 1 ile 2, 2 ile 3 ...); o zaman toplam 5 etmez. Hoca bu yüzden toplamın her koşulda doğru sonuç vermeyeceğini söyledi.
- Bir başka öğrenci, A ve B çıkarılıp G ve H eklenince `rear`ın 1'e, `front`un 2'ye geldiğini ve kuyruğun dolu olduğunu gösterdi: `rear`, `front`un bir eksiğine eşitse kuyruk doludur (ekrandan, 01:50:00).
- Bu, `front == rear + 1` koşulu olarak yazıldı. `front` ile `rear`ın eşit olduğu durumlar dolu durum değildir: ikisi -1 iken kuyruk boştur, başka yerde eşitlerse kuyrukta tek eleman vardır.
- Bu koşulun yakalayamadığı bir uç durum vardır: dizinin ilk kez baştan sona doldurulması. `A..F` için `front = 0`, `rear = 5`'tir ve `front == rear + 1` sağlanmaz. Bu yüzden ikinci koşul `||` ile eklenir.

```c
int isFull() {
    if ((front == rear + 1) || (front == 0 && rear == SIZE - 1))
        return 1;
    return 0;
}
```

> **Hocanın vurgusu:** Dolu kontrolü iki biçimde gerçekleşir. Biri `rear`ın `front`un hemen arkasında kaldığı durumdur; diğeri dizinin ilk kullanımda sıfırdan sona kadar doldurulduğu durumdur. Ondan sonra hep `rear` ile `front` arasındaki ilişki geçerlidir.

### 9.4 enQueue

Bir öğrenci önce dolu kontrolü yapılmasını, sonra elemanın `q[rear]`a yazılıp `rear` MAX'a ulaşırsa sıfıra döndürülmesini önerdi. Hoca bunun yerine mod alma işleminin kullanılmasını önerdi. Bir başka öğrenci `rear`ın yazmadan önce bir artırılıp `SIZE`a göre modunun alınacağını ve sonucun yeniden `rear`a atanacağını söyledi (ekrandan, 02:10:00).

Hoca bunu üç durumla sınadı (dizi 4 gözlü alındı):

- `rear` 3 iken: `(3+1) % 4 = 0`; eleman başa yazılır. Doğru.
- `rear` 1 iken: `(1+1) % 4 = 2`; eleman 2. göze yazılır. Doğru.
- Kuyruk boşken `rear` -1: `(-1+1) % 4 = 0`; eleman 0. göze yazılır. Doğru.

Hoca eksik kalan bir şey olup olmadığını sordu. Bir öğrenci kuyruk boşken `front`un da artırılması gerektiğini buldu: boş kuyrukta `front` -1'dir; ilk eleman eklendiğinde 0'a çekilmezse -1'de kalır ve bütün sistem yanlış çalışır. Bu kontrolün nerede yapıldığının çok önemi olmadığı söylendi; tahtada `else` bloğunun başına konuldu.

```c
int enQueue(int element) {
    if (isFull())
        return 0;
    else {
        if (front == -1) front = 0;
        rear = (rear + 1) % SIZE;
        q[rear] = element;
        return 1;
    }
}
```

> **Hocanın vurgusu:** Dairesel kuyrukta farklı durumlar ortaya çıkar. Boş kuyruğa eleman eklerken `front` -1'den 0'a getirilmezse sistem yanlış çalışır; bu noktaya dikkat edilmelidir.

### 9.5 deQueue

Bir öğrenci önce boşluk kontrolünü yaptı. Ardından fronttaki elemanın alınacağı belirlendi: `*x = q[front]`. Sonra `front`un ilerletilmesi tartışıldı (ekrandan, 02:20:00):

- Normal sırada `A, B, C` varken A alınırsa `front` B'ye geçer.
- `A, B, C` çıkarılmış, `D` sonda (`front`), `E` başta (`rear`) ise D alındıktan sonra `front` başa dönmelidir. Bu yüzden ilerleme `front = (front + 1) % SIZE` ile yapılır.
- Bir öğrenci kuyrukta tek eleman kaldığı durumu sordu. Örneğin yalnız A varsa `front` ve `rear` ikisi de 0'dır. A alınıp `front = (0+1) % 4 = 1` yapılırsa `front` 1'de kalır; oysa kuyruk boşalmıştır ve boş kuyrukta `front` -1 olmalıdır. Bu yüzden eleman alındıktan sonra `front == rear` ise ikisi de -1 yapılır, değilse `front` modüler olarak ilerletilir.

```c
int deQueue(int *x) {
    if (isEmpty())
        return 0;
    else {
        *x = q[front];
        if (front == rear) {
            front = -1;
            rear = -1;
        }
        else
            front = (front + 1) % SIZE;
        return 1;
    }
}
```

Hoca deQueue için üç durumu özetledi: `front`un geride `rear`ın önde olduğu normal durum; `front`un dizinin sonunda `rear`ın başta kaldığı ve modüler aritmetikle çözülen durum; kuyruktaki tek elemanın çıkarıldığı ve kuyruğun boşalıp `front` ile `rear`ın -1'e çekildiği durum.

Tahtada `return 1;` satırı `else` dalının altına yazılmış görünüyor (ekrandan, 02:20:00); yukarıdaki kodda bu satır iki dalın da sonunda çalışacak biçimde konuldu (ara adım eklendi). Kod parçadır, derlenmedi; mantığı ders sonrasında bir Python benzetimiyle izlendi.

**Soru:** Boş kuyrukta `front` ve `rear` -1 yerine 0 alınsa ve `rear` bir sonraki elemanın yazılacağı yeri gösterse, `front == rear` boşluk koşulu olsa daha az kontrol yapılmaz mı? **Cevap:** Hoca bunun olabileceğini ama denemek gerektiğini, o anda emin olmadığını söyledi ve soruyu ileride ele almak üzere not etti.

> **Ek bilgi (derste anlatılmadı):** Bu tür gerçeklemede genellikle bir göz bilerek boş bırakılır: `front == rear` boş, `(rear + 1) % SIZE == front` dolu kabul edilir. Böylece -1 özel değerine gerek kalmaz, ama dizinin bir gözü hiç kullanılmaz. Diğer yaygın seçenek ayrı bir eleman sayacı tutmaktır.

## 10. Yığıt ve Kuyruk Karşılaştırması

Hoca yığıt ile kuyruğu bir tabloda karşılaştırdı (ekrandan, 02:25:00):

| Ölçüt | Yığıt (stack) | Kuyruk (queue) |
|---|---|---|
| Çalışma ilkesi | LIFO | FIFO |
| Yapı | Ekleme ve silme aynı uçtan | Bir uç ekleme, diğer uç silme için |
| İşaretçi sayısı | Bir | İki (`front`, `rear`) |
| İşlemler | Push ve pop | Enqueue ve dequeue |
| Türevler | Türevi yok | Dairesel, öncelikli, çift uçlu kuyruk |
| Gerçekleme | Daha basit | Görece daha karmaşık |

Tahtada yığıt altı kapalı, üstü açık bir kap olarak; kuyruk ise iki ucu açık bir boru olarak çizildi.

## 11. Statik ve Dinamik Gerçekleme

Hoca yığıt ve kuyrukta statik ve dinamik gerçeklemenin ne demek olduğunu sordu. Bir öğrenci diziyi statik, bağlı listeyi dinamik gerçekleme olarak söyledi. Hem yığıtın hem kuyruğun iki türlü gerçeklemesi vardır: statik gerçeklemede dizi, dinamik gerçeklemede bağlı liste kullanılır.

Bağlı listede eleman eklendikçe kuyruk büyütülebilir; temelde bir azami boyut zorunluluğu yoktur ve elemanlar bellekte arka arkaya olmak zorunda değildir. En büyük dezavantajı daha fazla yer kaplamasıdır: her eleman için bir de adres bilgisi saklanır.

**Soru:** Diziyi `realloc` ile büyüttüğümüzde onu dinamik gibi kullanmış olur muyuz? **Cevap:** Evet, olabiliriz. Ancak dizide belli periyotlarla büyütme tercih edilir: başta (statik ya da dinamik tanımlansa da) belli bir alan ayrılır, eleman eklendikçe tek tek genişletilmez; dolmaya yakın ya da dolduğunda genelde iki katına çıkarılır. Yeni alan açıldıktan sonra eski değerlerin yeni alana aktarılması gerekebilir. Yapı daha esnek olur ama bağlı listedeki gibi belleğin her bölgesini kullanabilen ve ardışık boş alan gerektirmeyen bir yaklaşım değildir.

## 12. Doğrusal ve Doğrusal Olmayan Veri Yapıları

Şimdiye kadar görülen veri yapıları doğrusal (linear) veri yapılarıdır: dizi, bağlı liste, yığıt, kuyruk. Doğrusal olmayan (non-linear) veri yapıları için öğrenciler çizgeleri ve ağaçları söyledi (ekrandan, 02:30:00). Bir öğrenci heap'in de bu gruba girip girmediğini sordu; hoca heap'in de bir ağaç (heap tree) olduğunu söyledi. Ağaç, çizgenin özel bir hâlidir. Bu yapılara hiyerarşik veri yapıları (hierarchical data structure) da denir.

Karşılaştırma şöyle özetlendi:

- Doğrusal yapılarda elemanlar arka arkaya konumlanır ve genellikle belli bir sırayla erişilir. Seviyelendirme yoktur; tek seviyeli, düz (flat) bir yapı vardır.
- Doğrusal olmayan yapılarda veriler arasında hem sıralama hem ilişki vardır ve birden fazla seviyeden söz edilir.
- Bellek kullanımı açısından düğümlerden ve kenarlardan oluşan yapılar daha etkin bir yapı olarak anıldı; ayrıntısı ileride konuşulacak.

İlişkiyi en iyi temsil eden örneklerden biri ikili arama ağacıdır (binary search tree). Bir öğrencinin hatırladığı gibi, gelen eleman kökten başlayarak küçükse sola, büyükse sağa ilerler ve ilk boş bulduğu yere yerleşir.

## 13. Ağaç Veri Yapısına Giriş

### 13.1 Tanım ve ikili ağaç

Ağaç, çizgenin özel bir hâlidir ve mutlaka bir kök noktası vardır. Tahtadaki ağaç bir ikili ağaçtır (binary tree): ikili ağaçta her düğümün sıfır, bir ya da en fazla iki çocuğu olur. Genel bir ağaçta ise bir ebeveynin teknik olarak istenen sayıda (3, 4, 5, ...) çocuğu olabilir.

Tahtadaki örnek ağaç (ekrandan, 02:40:00):

```text
Level 0:            A
                  /   \
Level 1:         B     C
               / |     | \
Level 2:      D  E     F  G
             / \  |
Level 3:    H   I J
```

### 13.2 Terimler

- **Kök (root):** Üstünde bağlı olduğu bir düğüm bulunmayan, ebeveyni olmayan en tepedeki düğüm. Örnekte A; seviye 0'dadır.
- **Ebeveyn (parent):** Bir düğümün üstünde bağlı olduğu düğüm. Örnekte D, H ve I'nın ebeveynidir.
- **Çocuk (child):** Bir düğümün altına bağlı düğüm. Örnekte H, D'nin çocuğudur.
- **Alt ağaç (subtree):** Ağacın herhangi bir noktasından alınan düğüm öbeği. Örnekte D, H, I bölümü bir alt ağaçtır.
- **Yaprak (leaf):** Hiç çocuğu olmayan düğüm.
- **Kardeş (sibling):** Aynı seviyede bulunan ve ebeveyni ortak olan düğümler.
- **Seviye (level):** Hiyerarşide her düğümün bulunduğu seviye. Seviye sayısı karmaşıklığı belirler ve düğüm sayısıyla ilişkilidir; ayrıntısı sonraki derste verilecek.
- **Yol (path):** Herhangi iki düğüm arasında izlenmesi gereken yol. Ağaçta herhangi bir düğümden başka bir düğüme yalnız bir yol vardır.
- **Ziyaret (visit):** Ağaçta gezerken düğümlerin üzerinden geçilir; ileride görülecek çözümlerde her düğümün ziyaret edilip edilmediği işaretlenir.
- **Gezinme (traversing):** Ağaç üzerinde belirli bir kurala göre ilerleme.

### 13.3 Gezinme türleri

Üç gezinme algoritması konuşulacak:

- **Inorder:** önce sol, sonra kök, sonra sağ.
- **Preorder:** önce kök, sonra sol, sonra sağ.
- **Postorder:** önce sol, sonra sağ, en son kök; yani önce çocuklara, sonra ebeveyne erişilir.

Bütün ağaç bu kurallar her alt ağaçta uygulanarak gezilir.

### 13.4 Ağacı çizgeden ayıran özellik

Ağaçta mutlaka bir kök vardır ve çizgeden farklı olarak döngü (loop) bulunmaz. Bir yapıda kapalı döngü varsa ona ağaç denemez.

**Soru:** Ağaçlar önceki dönemde ayrık matematik dersinde görülmüştü ama koda dökülmemişti; bu derste kod yazılacak mı? **Cevap:** Evet. Bazı bilgiler birkaç derste tekrar görülür, çünkü o dersin bu bilgiye ihtiyacı vardır. Ayrık matematikte terminoloji ağırlıklıdır; bu derste ağaçlarla ilgili daha çok kod ve algoritma konuşulacak.

## Örnek Sorular

**Soru 1** (ekrandan, 00:20:00)

`3*(5+4/1)-2` ifadesini postfix'e çevirin ve iki yığıt (operatör ve operand) kullanarak hesaplayın.

> **Çözüm:** Postfix: `3541/+*2-`. `(` ve `+` push edilir; `/` gelince tepede daha düşük öncelikli `+` olduğu için `/` push edilir. Kapa parantezde `4/1 = 4`, `5+4 = 9` hesaplanır ve `(` atılır. `-` gelince tepedeki `*` pop edilir: `3*9 = 27`. İfade sonunda `27-2 = 25`.

**Soru 2** (ekrandan, 00:25:00)

Bir derleyici `X = 5*(4/2+3*6)-7` ifadesini iki yığıt kullanarak hangi sırayla hesaplar?

> **Çözüm:** `+` gelince `4/2 = 2`; kapa parantezde `3*6 = 18`, ardından `2+18 = 20`; `-` gelince `5*20 = 100`; ifade sonunda `100-7 = 93`. Sonuç $X = 93$.

**Soru 3** (ekrandan, 00:30:00)

Tepeden alta `7, 1, 2, 6, 3, 5, 4` elemanlarını içeren bir yığıtta en küçük eleman nasıl bulunur?

> **Çözüm (derste verilmedi):** Yığıtta yalnız tepeye erişilebildiği için elemanlar sırayla pop edilir. Her pop edilen değer o ana kadarki en küçük değerle (`min`) karşılaştırılır ve ikinci bir yığıta push edilir. Yığıt boşalınca `min` en küçük elemandır (burada 1). Yığıtın eski hâline dönmesi için ikinci yığıttaki elemanlar sırayla pop edilip ilk yığıta geri push edilir. Her eleman iki kez taşındığı için süre $O(n)$, ek bellek $O(n)$'dir.

**Soru 4** (derste sözlü, 01:13:04)

Kuyruğu bağlı listeyle gerçeklerken tek yönlü bağlı listede normalde tutulan `head`e ek olarak hangi bilgi tutulur?

> **Çözüm:** Kuyruğun sonu (`tail`, yani `rear`). `front`-`rear` ile `head`-`tail` aynı şeydir; ikisi de eleman eklendikçe ve çıkarıldıkça güncellenir.

**Soru 5** (ekrandan, 01:45:00)

Altı gözlü (0-5) bir dairesel kuyrukta `A, B, C, D` varken sırasıyla DeQueue, DeQueue, EnQueue E, EnQueue F, DeQueue, EnQueue G yapılıyor. Her adımdan sonra `front` ve `rear` ne olur?

> **Çözüm:** (1, 3), (2, 3), (2, 4), (2, 5), (3, 5), (3, 0). G, `rear = (5+1) % 6 = 0` gözüne yazılır.

**Soru 6** (derste sözlü, 01:32:29)

Dairesel kuyruk için `isEmpty`, `isFull`, `enQueue` ve `deQueue` fonksiyonlarını yazın.

> **Çözüm:** Derste birlikte yazılan kod Bölüm 9'dadır. Kritik noktalar: boşluk `front == -1`; doluluk `(front == rear+1) || (front == 0 && rear == SIZE-1)`; ilk eklemede `front = 0` yapılır; ilerleme `% SIZE` ile; tek eleman çıkarılınca `front` ve `rear` -1'e çekilir.

**Soru 7** (derste sözlü, 02:08:20)

Dairesel kuyruğun `enQueue` fonksiyonu `if (isFull()) return 0; rear = (rear+1) % SIZE; q[rear] = element; return 1;` biçiminde yazılmıştır. Hangi durum eksiktir?

> **Çözüm:** Kuyruk boşken (`front == -1`) ilk eleman eklendiğinde `front` 0'a çekilmez. `front` -1'de kalır ve `isEmpty` kuyruğu hâlâ boş sanır. `if (front == -1) front = 0;` satırı eklenmelidir.

**Soru 8** (derste sözlü, 02:28:34)

Doğrusal ve doğrusal olmayan veri yapılarına örnek verin.

> **Çözüm:** Doğrusal: dizi, bağlı liste, yığıt, kuyruk. Doğrusal olmayan: çizgeler ve ağaçlar (heap de bir ağaçtır).

## Dersin Toparlaması

Ders, yığıtın derleyicideki kullanımını parantezli ifadelerle tamamladı: aç parantez her zaman push edilir ve yığıtta en düşük önceliklidir; kapa parantez ise aç paranteze kadar bütün işlemleri tetikler. Gerçek derleyicilerin postfix dönüşümünü ve hesaplamayı iki yığıtla aynı anda yaptığı gösterildi. Ardından FIFO mantığıyla çalışan kuyruk tanıtıldı; dizi ve bağlı liste ile gerçeklemesi, normal dizi kuyruğunda boşalan yerlerin kullanılamaması sorunu, kaydırmanın maliyeti ve bu sorunu modüler aritmetikle çözen dairesel kuyruk ayrıntılı işlendi. Dairesel kuyruğun dört temel fonksiyonu sınıfla birlikte yazıldı; özellikle iki koşullu `isFull`, ilk eklemede `front`un 0'a çekilmesi ve tek eleman çıkarılınca kuyruğun -1'e sıfırlanması vurgulandı.

Son bölümde yığıt ve kuyruk karşılaştırıldı, statik (dizi) ve dinamik (bağlı liste) gerçekleme ayrımı yapıldı, doğrusal ve doğrusal olmayan veri yapıları ayrıldı ve ağaç terminolojisine giriş yapıldı. Sonraki derslerde ağaçların ayrıntısı, ardından heap ağacı, heap sort, öncelikli kuyruklar ve çizgeler işlenecek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
