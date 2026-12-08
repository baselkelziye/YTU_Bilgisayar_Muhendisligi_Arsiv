# Ders 5 Çalışma Özeti: Yığın (Stack) ve Kuyruk (Queue), Dizi ve Linkli Liste Gerçeklemeleri, Parantez Kontrolü, Infix-Postfix Dönüşümü

## Genel Konular

- Yığın (stack) veri yapısı
  - Verinin yalnız tek bir uçtan eklenip çıkarılabildiği, erişimi düzenlenmiş bir veri yapısıdır. Kitap kutusu, üst üste tabaklar ve bozuk para kumbarası benzetmeleriyle anlatılır.
  - Erişim kuralı LIFO'dur (Last In First Out, son giren ilk çıkar). Aynı davranış FILO (ilk giren son çıkar) diye de okunabilir.
  - Temel işlemler `push` (ekleme) ve `pop` (çekme), yardımcı işlemler `peek/top`, `isEmpty` ve `isFull`'dür.
  - Literatürdeki karşılıklar kullanılır: Türkçede "yığın" ve "yığıt" sözcükleri hem stack hem heap için karışık kullanıldığı için derste "stack", "heap" ve "queue" denir.
- Stack taşma durumları
  - Stack overflow: dolu stack'e `isFull` kontrolü yapmadan `push` etmek. Özyinelemeli çağrıların derleyicinin ayırdığı stack alanını aşması da aynı hatayı verir.
  - Stack underflow: boş stack'ten `isEmpty` kontrolü yapmadan `pop` etmek. Bu durumda bellekteki ilgisiz bir değer okunur.
  - Linkli liste ile yapılan stack teoride dolmaz, ama adreslenebilen ya da programa ayrılan bellek pratikte bir üst sınır koyar.
- Stack'in kullanım alanları
  - Fonksiyon çağrıları ve geri dönüş değerlerinin tutulması, özellikle özyinelemeli fonksiyonlar.
  - Derleyicide ayrıştırma (parsing): kod satırının atomik parçalara bölünmesi.
  - Infix-postfix dönüşümü ve postfix ifadenin işlenmesi.
  - Parantez dengesi kontrolü, dizi ya da string ters çevirme, palindrom kontrolü.
- Dizi ile stack
  - `int MAXSIZE = 8; int stack[8]; int top = -1;` tanımıyla sabit boyutlu bir stack kurulur (ekrandan, 00:25:00). `top = -1` stack'in boş olduğunu gösterir.
  - `push`: stack dolu değilse önce `top` bir artırılır, sonra yeni değer `stack[top]` gözüne yazılır.
  - `pop`: stack boş değilse `stack[top]` geçici değişkene alınır, `top` bir azaltılır, değer döndürülür (ekrandan, 00:40:00). Eski değer silinmez, sadece erişilemez olur.
- Linkli liste ile stack
  - Düğüm `int data` ve `struct node *ptr` alanlarından oluşur. Global `*top`, `*top1`, `*temp` işaretçileri ve `count` sayacı kullanılır (ekrandan, 00:55:00).
  - `push` yeni düğümü listenin başına ekler ve `top`'u yeni düğüme çevirir. `pop` baştaki düğümün değerini alır, düğümü `free` eder ve `top`'u bir sonraki düğüme kaydırır.
  - İkisi de önceki derslerdeki linkli listenin başına ekleme ve baştan silme işlemlerinin aynısıdır.
- Stack ile uygulamalar
  - String ters çevirme: "merhaba" harf harf push edilir, sonra hepsi pop edilince "abahrem" elde edilir (ekrandan, 00:50:00).
  - Palindrom kontrolü: string stack'e atılır, pop edilen her karakter baştan gelen karakterle karşılaştırılır.
  - Parantez kontrolü: açma parantezi push edilir, kapama parantezinde pop edilip eşleşme kontrol edilir.
  - Infix-postfix dönüşümü ve postfix ifadenin değerlendirilmesi.
- Kuyruk (queue) veri yapısı
  - İki ucu olan bir hortum ya da boru gibidir. Eleman bir uçtan eklenir, diğer uçtan çıkar. Erişim kuralı FIFO'dur (First In First Out, ilk giren ilk çıkar). Uçağa biniş kuyruğu örneğiyle anlatılır.
  - Temel işlemler `enqueue` (kuyruğa ekleme) ve `dequeue` (kuyruktan çekme) işlemleridir.
  - Kullanım alanları: işletim sisteminde süreç zamanlama (round robin, dairesel kuyruk), giriş-çıkış işlemleri, switch ya da router'da paketlerin geliş sırasıyla iletilmesi.
- Dizi ile kuyruk
  - Basit çözümde her `dequeue` sonrası elemanlar bir öne kaydırılır. Bu yüzden `enqueue` $O(1)$, `dequeue` $O(n)$ olur.
  - Dairesel kuyruk (circular queue) `front`, `rear` ve `size` değişkenlerini tutar. Sona gelen indis başa döner, kaydırma gerekmez, iki işlem de $O(1)$ olur.
- Linkli liste ile kuyruk
  - `Queue` yapısında `count`, `front` ve `rear` tutulur. `enqueue` yeni düğümü `rear`'ın arkasına bağlar, `dequeue` `front` düğümünü alıp `free` eder.

## Hocanın Özellikle Vurguladığı Kısımlar

- Sınır kontrolleri mutlaka yapılmalıdır.
  - `push` öncesi `isFull`, `pop` ve `peek` öncesi `isEmpty` kontrolü yapılmazsa overflow ya da underflow oluşur. Slayttaki `peek()` kodu bu kontrolü içermez. Hoca bunu "bu kodda ne hata var" diye sordu (ekrandan, 00:35:00).
  - Dizi indisleri 0 ile `MAXSIZE-1` arasındadır. Bu yüzden `isFull` için `top == MAXSIZE` yerine `top == MAXSIZE - 1` kontrolü gerekir. Uç noktalarda `==`, `>=` ya da `-1` seçimi dikkatle yapılmalıdır.
- Veri yapısını yerinde kullanmak problemi basitleştirir.
  - Palindrom kontrolü ikinci bir dizi, çok sayıda `if` ya da iç içe döngü olmadan tek bir stack ve sayaçla yapılabilir.
- Stack ve queue soyut veri tipleridir (ADT).
  - Gerçeklemede dizinin ortasındaki elemana ulaşmak mümkün olsa da yapının mantığı bunu yasaklar. Kullanıcı sadece uçlardaki işlemleri $O(1)$ sürede yapar.
- Stack'in bütün işlemleri $O(1)$'dir.
  - Döngü içinde kullanıldığında ek bir $n$ çarpanı getirmediği için verimlidir.
- Infix-postfix dönüşümünde eşit öncelik
  - Stack'teki operatörün önceliği gelen operatörünkinden büyük ya da eşitse önce o pop edilir. Böylece eşit öncelikli operatörlerde soldaki önce işlenir.
- Linkli listede düğümü kaybetmemek
  - `pop` ve `dequeue` işlemlerinde baştaki düğüm önce geçici bir işaretçiyle tutulur, sonra baş işaretçisi kaydırılır ve düğüm `free` edilir. Bu yapılmazsa düğüme erişim kaybolur.

## Kısa Tekrar Notları

- Stack: LIFO, tek uç. `push`, `pop`, `peek`, `isEmpty`, `isFull`.
- Queue: FIFO, iki uç. `enqueue` sona ekler, `dequeue` baştan çeker.
- Dizi ile stack: `top = -1` ile başlar. `push`: `stack[++top] = data`. `pop`: `data = stack[top--]`.
- Linkli liste ile stack: başa ekle, baştan sil. İkisi de $O(1)$.
- Overflow: dolu yapıya ekleme. Underflow: boş yapıdan çekme.
- Parantez kontrolü: açma görünce push, kapama görünce pop edip eşleştir. Sonda stack boşsa ifade dengelidir.
- Infix → postfix: terimler çıktıya, operatörler stack'e. Stack'teki operatörün önceliği gelenden büyük ya da eşitse pop edilip çıktıya yazılır. `)` gelince `(` görülene kadar pop edilir. Giriş bitince kalanlar pop edilir.
- Örnek dönüşümler: `a*(b+c)/d` → `abc+*d/`, `4^2*3-3+8/4/(1+1)` → `42^3*3-84/11+/+`.
- Postfix değerlendirme: sayı push edilir. Operatör gelince iki değer pop edilir, işlem yapılır, sonuç push edilir. `6 2 / 3 - 4 2 * +` = 8.
- Dizi ile basit kuyrukta `dequeue` $O(n)$, dairesel kuyrukta $O(1)$.
- Kuyrukta `enqueue`, `dequeue`, `peek`, `isEmpty`, `isFull`: hepsi $O(1)$.

## Detaylı Açıklamalar

- **Stack'in mantığı.** Stack aynı türden verileri bir arada tutar ama bunlara sadece tepeden erişim verir. Kutuya üst üste konan kitaplardan sadece en üsttekini almak mümkündür. İlk konan kitap en altta kalır ve en son çıkar. Görselleştirirken stack genelde aşağıdan yukarıya dolan bir kule gibi çizilir. Derste 1'den 6'ya kadar sayılar sırayla push edilir. Sonra 6, 5, 4, 3, 2, 1 sırasıyla pop edilir ve stack boşalır. Bu noktada `isEmpty` doğru döndürür. Altı gözlü bir stack'e altı eleman konduğunda `isFull` doğru döndürür.
- **Parsing nedir?** Derleyici `int MAXSIZE = 8;` gibi bir satırı parçalara ayırır. `int` bir anahtar kelime ve tip bilgisidir. `MAXSIZE` sembol tablosuna yazılan ve bir bellek adresine karşılık gelen bir addır. `=` ve `8` ise o adrese 8 değerinin yazılacağını gösterir. Bu bölme işlemine parsing denir.
- **Dizi ile stack işlemleri.** `isEmpty` için `top == -1`, `isFull` için `top == MAXSIZE` kontrolü kullanılır. Hoca burada `MAXSIZE - 1` kontrolünün daha doğru olduğunu belirtti. `peek` sadece `stack[top]` döndürür (ekrandan, 00:35:00). `push` genelde `void` döner. Hata kodu istenirse `int` ya da `bool` döndürülebilir. `pop` işleminde `if(!isempty())` kontrolünden sonra `data = stack[top]; top = top - 1; return data;` yapılır. Boşsa ekrana `empty` yazılır (ekrandan, 00:40:00). Hoca, bu dalda `return -1` gibi bir dönüş eklenmesi gerektiğini belirtti.
- **Linkli liste ile stack kodu.** `peek` `top->data` değerini döndürür. `top` NULL olabileceği için önce `isEmpty` kontrolü yapılmalıdır. `isEmpty` `top == NULL` ise 1 döndürür. `push` işleminde stack boşsa yeni düğüm `malloc` ile oluşturulur, işaretçisi NULL yapılır ve verisi yazılır. Boş değilse geçici düğüm oluşturulur, işaretçisi eski `top`'a bağlanır, sonra `top` bu düğüme çevrilir. `pop` işleminde `top1 = top` alınır. Boşsa "Trying to pop from empty stack" hatası verilip `-1` döndürülür. Değilse `top1 = top1->ptr`, `ret = top->data`, `free(top)`, `top = top1`, `count--` yapılıp `ret` döndürülür (ekrandan, 01:00:00). Bir öğrenci ayrı `top1` değişkenine gerek olup olmadığını sordu. Hoca `temp`'in de kullanılabileceğini, iki ayrı değişkene gerek olmadığını söyledi. `destroy` fonksiyonu düğümleri baştan sona tek tek `free` eder.
- **Palindrom kontrolü.** Slayttaki soru "Verilen string'in palindrom olup olmadığını nasıl kontrol edersiniz?" (ekrandan, 00:50:00). Öğrencilerden gelen fikirler şunlardı: ikinci yarıyı stack ile ters çevirip ilk yarıyla karşılaştırmak, ya da bütün kelimeyi stack'e atıp ters halini asıl stringle karşılaştırmak. Hoca sohbete şu çözümü yazdı: string önce stack'e push edilir, sonra `i = 0..n-1` için `str[i] == pop()` ise sayaç artırılır, sonunda sayaç uzunluğa eşitse string palindromdur. Döngü $n/2$'ye kadar da kurulabilir. Bu durumda tek uzunluklu stringlerde ortadaki karakter dikkate alınmalıdır.
- **Parantez kontrolü.** `[()]{}` ifadesinde `[` ve `(` push edilir. `)` gelince `(` pop edilir ve eşleşir. `]` gelince `[` pop edilir ve eşleşir. `{` push edilir, `}` ile eşleşir. Sonda stack boştur, ifade doğrudur (ekrandan, 01:20:00). `[(()]` ifadesinde üç açma push edilir. İlk `)` eşleşir, ama `]` gelince pop edilen `(` ile eşleşmez ve hata verilir. Hata olmasa da sonda stack boş değildir. Sözde kodda açma parantezi push edilir. Kapama parantezinde "stack boş VEYA tepe eleman eşleşmiyor" ise 0 döndürülür, değilse pop yapılır. Döngü bitince stack boşsa 1, değilse 0 döndürülür (ekrandan, 01:25:00). Stack'te kalan eleman sayısı kapanmamış parantez sayısını verir.
- **Infix ve postfix.** İnsanlar `3 + 2` gibi infix yazar. Derleyici ifadeyi tek yönden okuduğu için postfix (`3 2 +`) gösterimini kolay işler. `3 + 2 * 5 + 1` soldan sağa saf okunursa 26 bulunur. Doğru sonuç çarpma önceliği nedeniyle 14'tür. Postfix karşılığı `3 2 5 * + 1 +` olur (ekrandan, 01:30:00).
- **Birinci yol (elle dönüşüm).** İfade önceliklere göre tam parantezlenir. Her operatör ait olduğu parantezin kapanışına taşınır ve parantezler silinir. Derste `a / b - c + d * e - a * c` ifadesi bu yolla `a b / c - d e * + a c * -` biçimine çevrildi. Terimlerin sırası infix ve postfix'te aynıdır. <!-- BELİRSİZ: bu örneğin slaytı karelerde yok; ifade ve sonuç altyazıdan kuruldu ve python ile doğrulandı. -->
- **İkinci yol (stack ile).** Varsayımlar: operatörler `(`, `)`, `+`, `-`, `*`, `/`, `%`, terimler tek basamaklı tam sayı ya da tek karakterlik değişkendir (ekrandan, 01:35:00). Sözde kod (ekrandan, 01:40:00): önce `(` push edilir ve ifadenin sonuna `)` eklenir. Stack boş olmadığı sürece karakter okunur. Sayı çıktıya eklenir. `(` push edilir. Operatör geldiğinde `peek.precedence >= this.precedence` olduğu sürece pop edilip çıktıya eklenir, sonra yeni operatör push edilir. `)` geldiğinde pop edilip çıktıya eklenir.
- **Örnek 1: `a*(b+c)/d`.** `a` çıktıya yazılır, `*` push edilir, `(` push edilir, `b` çıktıya yazılır, `+` push edilir, `c` çıktıya yazılır. `)` gelince `(` görülene kadar pop edilir ve `+` çıktıya geçer. `/` gelince stack'teki `*` eşit öncelikli olduğu için pop edilir, `/` push edilir. `d` çıktıya yazılır, giriş bitince `/` pop edilir. Sonuç `abc+*d/` (ekrandan, 01:45:00).
- **Örnek 2: `4^2*3-3+8/4/(1+1)`.** `^` çarpmadan önceliklidir. Bu yüzden `*` geldiğinde `^` pop edilir. `-` geldiğinde `*` pop edilir. `+` geldiğinde `-` pop edilir. `/` geldiğinde `+` daha düşük öncelikli olduğu için bir şey pop edilmez. İkinci `/` geldiğinde ilk `/` pop edilir. `(` push edilir. İçerideki `+` push edilir, `)` ile pop edilir. Sonda `/` ve `+` sırayla pop edilir. Sonuç `42^3*3-84/11+/+` olur (ekrandan, 01:55:00).
- **Postfix ifadenin işlenmesi.** Postfix ifade soldan sağa tek geçişte işlenir. Bu kez stack'te operatörler değil terimler tutulur. Sayı push edilir. Operatör gelince iki eleman pop edilir, işlem uygulanır, sonuç push edilir. `6 2 / 3 - 4 2 * +` için ara sonuçlar 3, 0, 8 olur ve sonuç 8'dir (ekrandan, 01:50:00). Ara sonuçlar sayı yerine infix string olarak da birleştirilebilir. O zaman postfix ifade infix'e geri çevrilmiş olur. Örnek 2'nin postfix'i 16, 48, 45, 2, 2, 1 ara değerleriyle 46 sonucunu verir (ekrandan, 02:00:00).
- **Kuyruk ve dizi.** Basit dizi çözümünde `enqueue(3)`, `enqueue(5)`, `enqueue(8)`, `enqueue(1)` sonrası kuyruk `3 5 8 1` olur. `dequeue()` 3'ü çıkarır, kalanlar bir öne kaydırılır. İkinci `dequeue()` 5'i çıkarır, ardından `enqueue(7)` ile kuyruk `8 1 7` olur (ekrandan, 02:25:00). Kaydırma yüzünden `dequeue` $O(n)$'dir. Dairesel kuyrukta `front = rear = size = -1` ile boş kuyruk kurulur. `isEmpty` için `size < 0`, `isFull` için `size == MAXSIZE` kontrolü kullanılır. `front = 6`, `rear = 9`, `size = 4` iken `enqueue(10)` yapılırsa `rear` dizinin sonuna ulaştığı için 0'a döner, `size = 5` olur (ekrandan, 02:30:00). `dequeue` `front`'taki değeri alır, `front`'u artırır ve `size`'ı azaltır (ekrandan, 02:35:00). Alternatif gerçeklemede `front = 0`, `rear = -1`, `itemCount = 0` ile başlanır. `enqueue` içinde `rear == MAX-1` ise `rear = -1` yapılıp `intArray[++rear] = data` yazılır. `dequeue` içinde `front == MAX` ise `front = 0` yapılır (ekrandan, 02:40:00).
- **Linkli liste ile kuyruk.** `enqueue(Queue *q, int value)` önce `q->count < FULL` kontrolünü yapar. Yeni düğüm `malloc` ile oluşturulur, `data` atanır, `next = NULL` yapılır. Kuyruk boş değilse `q->rear->next = tmp; q->rear = tmp;` yazılır. Boşsa `q->front = q->rear = tmp;` yazılır. Sonra `count` artırılır, dolu kuyrukta "List is full" yazılır (ekrandan, 02:45:00). `dequeue` `front` düğümünün verisini alır, düğümü geçici işaretçide tutar, `front`'u `front->next` yapar, geçici düğümü `free` eder ve `count`'u azaltır. Bir öğrenci dequeue sonrası boşalan dizi gözüne NULL ya da 0 atanması gerekip gerekmediğini sordu. Hoca gerekmediğini, `front`, `rear` ve `size` doğru kullanıldığı sürece eski değerin sorun olmadığını söyledi. Eski veriyi bellekte bırakmak istemeyen bunu yine de silebilir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
