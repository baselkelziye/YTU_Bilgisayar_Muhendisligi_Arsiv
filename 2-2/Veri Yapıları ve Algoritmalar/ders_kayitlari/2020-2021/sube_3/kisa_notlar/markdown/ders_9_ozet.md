# Ders 9 Çalışma Özeti

## Genel Konular

- Parantezli infix ifadenin yığıtla işlenmesi (ekrandan, 00:20:00)
  - Örnek ifade: `3*(5+4/1)-2`. Postfix karşılığı tahtada `3541/+*2-` olarak yazıldı.
  - İki yığıt kullanılır: biri operatörler, biri operandlar için.
  - Öncelik tablosu push ve pop için ayrı verildi:
    - Push önceliği (yüksekten düşüğe): `(`, sonra `*` `/`, sonra `+` `-`.
    - Pop önceliği (yüksekten düşüğe): `*` `/`, sonra `+` `-`, en düşük `(`.
  - Aç parantez her zaman push edilir; yığıtta beklerken en düşük önceliğe sahip olduğu için üstüne gelen operatörler onu pop ettiremez.
  - Kapa parantez push edilmez. Kapa parantez gelince aç parantez görülene kadar yığıttaki işlemler sırayla yapılır, sonra aç parantez de atılır.
  - Örneğin sonucu 25'tir: `4/1=4`, `5+4=9`, `3*9=27`, `27-2=25`.
- Gerçek derleyicilerde aritmetik işlem (ekrandan, 00:25:00)
  - Derleyici önce postfix'e çevirip sonra hesaplamaz; dönüşüm ve hesaplama iki yığıtla aynı anda yürür.
  - Örnek: `X = 5*(4/2+3*6)-7`. Ara sonuçlar: `4/2=2`, `3*6=18`, `2+18=20`, `5*20=100`, `100-7=93`.
- Bir yığıttaki en küçük elemanı bulma (ekrandan, 00:30:00)
  - Yığıtta yalnız tepedeki elemana erişilebildiği için elemanlara ulaşmak için pop yapmak gerekir.
  - Derste ikinci bir yığıt kullanma fikri tartışıldı; hoca problemi düşünülmek üzere açık bıraktı.
- Kuyruk (queue) veri yapısı (ekrandan, 00:45:00)
  - Soyut bir veri yapısıdır; dizi ya da bağlı listeyle gerçeklenir (yığıtla da gerçeklenebilir ama yaygın değildir).
  - FIFO (ilk giren ilk çıkar) mantığıyla çalışır. Kuyruğun başı `front`, sonu `rear` diye adlandırılır.
  - Günlük hayattan örnekler: banka sırası, yemekhane sırası, otobüs kuyruğu, çağrı merkezi.
  - Bilgisayardan örnekler: CPU'da bekleyen işler, kesmeler (interrupt), ağ yazıcısı kuyruğu, ağ paketlerinin alıcıdaki tamponu, sunucuda bekletilen mesajlar.
- Kuyruk türleri
  - Dairesel kuyruk (circular queue): dizinin sonundan başına dönülür, boşalan yerler yeniden kullanılır.
  - Öncelikli kuyruk (priority queue): bazı öğeler sıradan önce hizmet alır (QoS ile video konferans paketleri, bankanın önemli müşterisi).
  - Çift uçlu kuyruk (double ended queue): iki uçtan da eleman çıkarılabilir.
- Dizi ile kuyruk gerçekleme (ekrandan, 00:50:00)
  - Boş dizide `front` ve `rear` aynı noktayı gösterir.
  - Normal kuyrukta önden eleman çıktıkça baştaki yerler bir daha kullanılamaz; `rear` sona varınca kuyruk dolu sayılır.
  - Çözüm 1: elemanları başa kaydırmak (sliding process); maliyetlidir.
  - Çözüm 2: dairesel kuyruk; `rear` modüler aritmetikle başa döner, bellek verimli kullanılır.
- Bağlı liste ile kuyruk gerçekleme (ekrandan, 01:15:00)
  - `front` listenin başını (head), `rear` sonunu (tail) tutar.
  - Ekleme `rear` tarafına yapılır; çıkarmada `front` bir sonraki düğüme geçer ve çıkan düğüm `free` edilir.
- Kuyruk işlemleri
  - `isEmpty`, `isFull`, `enQueue` (ekleme), `deQueue` (çıkarma); isteğe bağlı `initQueue` ve kuyruğun büyütülmesi (resize).
  - Kuyruk boyutu önemlidir: tampon dolarsa gelen ağ paketleri atılır, bekletilen mesajlar kaybolur.
- Dizi tabanlı normal kuyruk fonksiyonları (ekrandan, 01:25:00)
  - `isEmpty`: `front == -1` ise 1, değilse 0.
  - `isFull`: `rear == MAX-1` ise 1, değilse 0. Bu, kuyruğun gerçekten dolu olduğunu değil, dizinin sonuna varıldığını gösterir.
  - `enQueue`: doluysa 0 döndür; değilse `rear++`, `q[rear] = val`, 1 döndür.
  - `deQueue`: boşsa 0 döndür; değilse önce `*x = q[front]`, sonra `front` bir artırılır, 1 döndür.
- Dairesel kuyruk fonksiyonları (ekrandan, 01:50:00 ve 02:20:00)
  - `initQueue`: `front = -1`, `rear = -1`.
  - `isEmpty`: `front == -1` yeterlidir.
  - `isFull`: `(front == rear+1) || (front == 0 && rear == SIZE-1)`.
  - `enQueue`: doluysa 0; değilse `front == -1` ise `front = 0`; `rear = (rear+1) % SIZE`; `q[rear] = element`; 1 döndür.
  - `deQueue`: boşsa 0; değilse `*x = q[front]`; `front == rear` ise (tek eleman) ikisi de -1 yapılır; değilse `front = (front+1) % SIZE`; 1 döndür.
- Yığıt ve kuyruk karşılaştırması (ekrandan, 02:25:00)
  - Çalışma ilkesi: yığıt LIFO, kuyruk FIFO.
  - Yapı: yığıtta ekleme ve silme aynı uçtan, kuyrukta ekleme bir uçtan silme diğer uçtan yapılır.
  - İşaretçi sayısı: yığıtta bir (`top`), kuyrukta iki (`front`, `rear`).
  - İşlemler: push/pop ile enqueue/dequeue.
  - Türevler: yığıtın türevi yok; kuyruğun dairesel, öncelikli ve çift uçlu türevleri var.
  - Gerçekleme: yığıt daha basit, kuyruk görece daha karmaşık.
- Statik ve dinamik gerçekleme
  - Dizi statik, bağlı liste dinamik gerçeklemedir; ikisi de yığıt ve kuyruk için kullanılabilir.
  - Bağlı listede azami boyut zorunluluğu yoktur ama her eleman için ek adres bilgisi tutulur.
  - Dizi `realloc` ile büyütülebilir; genelde dolunca iki katına çıkarılır ve eski değerler yeni alana aktarılabilir.
- Doğrusal ve doğrusal olmayan veri yapıları (ekrandan, 02:30:00)
  - Doğrusal: dizi, bağlı liste, yığıt, kuyruk. Elemanlar arka arkaya, tek seviyede (düz yapı) durur.
  - Doğrusal olmayan: çizgeler ve ağaçlar (hiyerarşik veri yapıları). Elemanlar arasında ilişki ve birden fazla seviye vardır.
- Ağaç veri yapısına giriş (ekrandan, 02:40:00)
  - Ağaç, çizgenin özel bir hâlidir; mutlaka bir kökü vardır ve kapalı döngü (loop) içermez.
  - İkili ağaçta (binary tree) her düğümün 0, 1 ya da 2 çocuğu olur.
  - Terimler: yol (path), kök (root), ebeveyn (parent), çocuk (child), yaprak (leaf), kardeş (sibling), alt ağaç (subtree), seviye (level), ziyaret (visit), gezinme (traversing).
  - Gezinme türleri: inorder (sol, kök, sağ), preorder (kök, sol, sağ), postorder (sol, sağ, kök).
  - İkili arama ağacında küçük değer sola, büyük değer sağa yerleşir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Kapa parantezin rolü
  - Kapa parantez yığıta konmaz; aç parantez görülene kadar işlemleri tetikler. Aç parantez push sırasında en yüksek, yığıtta beklerken en düşük önceliklidir.
- Dairesel kuyruğun neden gerekli olduğu
  - Normal dizi kuyruğunda baştaki boşalan yerler kullanılamaz; kaydırma maliyetlidir. Dairesel kuyruk bu sorunu modüler aritmetikle çözer.
- Dairesel kuyrukta özel durumlar
  - `isFull` için tek koşul yetmez: `front == rear+1` koşulunun yanında dizinin ilk kez baştan sona doldurulduğu `front == 0 && rear == SIZE-1` durumu da kontrol edilmelidir.
  - `front + rear` toplamına bakmak doğru değildir; `front` ile `rear`ın dizinin neresinde yan yana geleceği bilinemez.
  - Boş kuyruğa ilk eleman eklenirken `front` -1'den 0'a çekilmezse bütün sistem yanlış çalışır.
  - Tek elemanlı kuyruktan çıkarma yapılınca kuyruk boşalır; `front` ve `rear` yeniden -1 yapılmalıdır.
- Kuyruk boyutunun önemi
  - Küçük tamponlu kuyruklarda gelen ağ paketleri ya da bekletilen mesajlar kaybolabilir.

## Kısa Tekrar Notları

- `3*(5+4/1)-2` için postfix `3541/+*2-`, sonuç 25.
- `5*(4/2+3*6)-7` için sonuç 93; derleyici iki yığıtla dönüşüm ve hesaplamayı birlikte yapar.
- Kuyruk FIFO'dur; `front` baştan çıkarır, `rear` sona ekler.
- Kuyruk dizi, bağlı liste ya da (yaygın olmasa da) yığıtla gerçeklenir.
- Normal dizi kuyruğunda `rear == MAX-1` sona varıldığını gösterir, kuyruk gerçekten dolu olmayabilir.
- Dairesel kuyrukta ilerleme: `rear = (rear+1) % SIZE`, `front = (front+1) % SIZE`.
- Dairesel kuyruk dolu: `front == rear+1` ya da `front == 0 && rear == SIZE-1`.
- Dairesel kuyruk boş: `front == -1`.
- Yığıtta bir işaretçi, kuyrukta iki işaretçi vardır.
- Dizi statik, bağlı liste dinamik gerçeklemedir.
- Ağaç: kökü olan, döngü içermeyen çizge. İkili ağaçta en fazla iki çocuk.
- Inorder: sol-kök-sağ; preorder: kök-sol-sağ; postorder: sol-sağ-kök.

## Detaylı Açıklamalar

- **Parantezli ifadelerde iki yığıt.** Ders, önceki haftaki postfix örneğinin parantezli bir sürümüyle başladı. `3*(5+4/1)-2` ifadesinde 3 operand yığıtına, `*` operatör yığıtına, `(` operatör yığıtına, 5 operand yığıtına gider. `+` geldiğinde tepede `(` olduğu için `+` push edilir. 4 operandlara gider. `/` geldiğinde tepede daha düşük öncelikli `+` vardır, bu yüzden `/` push edilir (tahtada `/` `+`nın üstündedir). 1 de operandlara gider. Kapa parantez gelince aç parantez görülene kadar işlemler yapılır: önce `4/1=4`, sonra `5+4=9`; ardından `(` atılır. `-` geldiğinde tepedeki `*` daha yüksek öncelikli olduğu için pop edilir: `3*9=27`. `-` push edilir, 2 gelir ve ifade bitince `27-2=25` bulunur (ekrandan, 00:20:00).
- **Derleyicinin gerçek çalışması.** `X = 5*(4/2+3*6)-7` örneğinde iki yığıtla adım adım ilerlendi. `+` geldiğinde tepedeki `/` önceliği yüksek olduğu için `4/2=2` hesaplanır, sonra `+` push edilir. `*` gelince tepede `+` olduğu için push edilir. Kapa parantezde `3*6=18`, `2+18=20` yapılır. `-` gelince tepedeki `*` için `5*20=100`, ifade sonunda `100-7=93` bulunur (ekrandan, 00:25:00).
- **Dizi kuyruğunun sorunu.** Örneğin `A, B, C, D` eklenip `A` çıkarıldığında `front` B'yi gösterir. A'nın yeri teknik olarak boştur ama normal kuyrukta yeniden kullanılmaz; `rear` sona ulaşınca yeni eleman alınamaz. Yerleri kazanmak için elemanlar başa kaydırılabilir ama bu maliyetlidir. Dairesel kuyrukta `rear` dizinin sonundan başa döner ve boşalan yer yeniden kullanılır (ekrandan, 00:50:00).
- **Dairesel kuyruk izleme örneği.** Altı gözlü dizide (0-5) `A, B, C, D` varken sırasıyla DeQueue (A), DeQueue (B), EnQueue E, EnQueue F yapılınca `front = 2`, `rear = 5` olur. DeQueue (C) sonrası `front = 3`, `rear = 5`. EnQueue G yapılınca `rear` başa döner: `front = 3`, `rear = 0` ve G, 0 numaralı göze yazılır (ekrandan, 01:45:00).
- **Dairesel kuyruk fonksiyonları.** Tahtada yazılan kod (ekrandan, 02:20:00):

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

int isFull() {
    if ((front == rear + 1) || (front == 0 && rear == SIZE - 1))
        return 1;
    return 0;
}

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

  - Ders sonrası not: Tahtada `initQueue` içinde `int front = -1, rear = -1;` yazıldı. Bu satır yerel değişken tanımlar ve global `front`/`rear` değişmez; doğrusu yukarıdaki gibi `int` olmadan atamaktır.
  - Kod parçadır, derlenmedi; ders sonrasında aynı mantık bir Python benzetimiyle izlendi ve yukarıdaki izleme örneğiyle aynı `front`/`rear` değerleri elde edildi.
- **Statik ve dinamik gerçekleme.** Dizide başta belli bir alan ayrılır; eleman eklendikçe tek tek değil, genelde dolunca iki katına çıkarılarak büyütülür. Bağlı listede her eleman ayrı bir düğümdür, bellekte arka arkaya olmak zorunda değildir ve azami boyut sınırı yoktur; bedeli her düğümde tutulan ek adres bilgisidir.
- **Ağaçlara giriş.** Tahtadaki ikili ağaçta A kök (seviye 0), B ve C seviye 1, D, E, F, G seviye 2, H, I, J seviye 3'tedir. D, H ve I'nın ebeveynidir; H, D'nin çocuğudur; D-H-I bölümü bir alt ağaçtır; çocuğu olmayan düğümler yapraktır; aynı ebeveyne sahip düğümler kardeştir (ekrandan, 02:40:00). Seviye sayısı karmaşıklığı belirler ve düğüm sayısıyla ilişkilidir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
