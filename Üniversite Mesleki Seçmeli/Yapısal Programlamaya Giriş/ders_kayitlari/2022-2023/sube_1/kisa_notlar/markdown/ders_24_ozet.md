# Ders 24 Çalışma Özeti

## Genel Konular

- Dizilerin bellekteki yerleşimi ve rastgele erişim
  - `int a[5] = {0, 1, 78, 9, 69};` tanımında her `int` 4 bayt kabul edilirse diziye bellekte 5 × 4 = 20 baytlık ardışık bir alan ayrılır; `a[0]`, `a[1]`, ... birbirinin bittiği yerden başlar (ekrandan, 00:20:00).
  - C'de dizinin adı, ilk elemanın (`a[0]`) başladığı adresi tutar. `a[2]` için başlangıç adresine `2 × 4 = 8` bayt eklenir; örnekte başlangıç 16 ise `a[2]` 24. adrestedir.
  - RAM (Random Access Memory): istenen adrese, indis ve eleman boyu çarpılıp başlangıca eklenerek tek adımda erişilebilmesi "rastgele erişim" demektir. Dizide `a[i]`'ye erişim $O(1)$'dir.
- Ardışık dizinin sorunları
  - Sıralı `3, 6, 9, 12, 75` dizisine sıralılık bozulmadan 8 eklemek için 9, 12 ve 75'in birer kaydırılması gerekir; 6'yı silmek için de sonrakiler sola kaydırılır (ekrandan, 00:25:00).
  - Dizinin ayrılmış alanının hemen arkasında başka programların verisi olabilir; taşan eleman onların alanını ezer. Büyütmek için başka bir boş alan bulup bütün diziyi oraya kopyalamak gerekir, bu da yavaştır.
  - Bellekte toplam boş alan yeterli olsa bile istenen büyüklükte ardışık boş alan bulunmayabilir.
- Linkli liste (linked list) fikri
  - Her eleman kendisinden sonra gelen elemanın adresini de tutar. Derste veriler A dizisinde (indis 1'den başlar), "adresler" (sonraki elemanın indisi) B dizisinde tutulur.
  - `B[0]`: en küçük elemanın adresi (başlangıç). `B[i]`: `A[i]`'den sonra gelecek elemanın adresi. Son elemanın sonrası `-1` ile gösterilir.
  - Örnek: `A = 3 7 8 4 2` için `B = 5 4 3 -1 2 1` (ekrandan, 00:30:00).
  - Elemanlar bellekte dağınık adreslerde olabilir: 3, 8, 6, 2, 1 sırasıyla 19, 12, 15, 40, 59 adreslerindeyse adres dizisi `C = 59 15 -1 12 19 40` olur (ekrandan, 00:50:00).
- Araya eleman ekleme
  - `A = 3 7 8 4 2` listesine 5, 19. adrese eklenir. A'da hiçbir şey kaymaz; yalnızca iki adres değişir: 4'ün sonrası 19'u, 5'in (19. adres) sonrası 7'nin adresi olan 2'yi gösterir: `B' = 5 4 3 -1 19 1`, 19. adreste 2 (ekrandan, 01:15:00).
- Avantajlar ve dezavantajlar (ekrandan, 01:20:00)
  - Ardışık yere ihtiyaç yok.
  - Eleman ekleme/çıkarmada kaydırma yok: ardışık dizide ortalama $n/2$ kaydırma ($O(n)$), linkli listede sabit sayıda adres değişikliği ($O(1)$).
  - Ekstra bellek gerekir, ama yalnız adres tutulduğu için az.
  - `A[i]`'ye erişim $O(1)$'den $O(n)$'e çıkar: i. elemana ulaşmak için baştan adım adım gidilir.
- Linkli listeyi sıralı yazdırma algoritması
  - Akış: N okunur, A (1..N) ve B (0..N) okunur; `J = B[0]`; `J != -1` olduğu sürece `A[J]` yazılır ve `J = B[J]` yapılır (ekrandan, 01:45:00).
  - `A = 2 9 1 5 6`, `B = 3 4 -1 1 5 2` için çıktı `1 2 5 6 9`.
- Adres dizisini program içinde adım adım kurma
  - B'yi kullanıcıdan almak anlamsızdır; program kurmalıdır. Önce tek elemanlı liste kurulur (`PO[0]=1`, `PO[1]=-1`), sonra her yeni eleman sırayla eklenir (ekrandan, 01:55:00).
  - `2 6 1 9 5` girdisinde: 2 → `1 -1`; 2, 6 → `1 2 -1`; 1 gelince → `3 2 -1 1`.
- `linkedListv3.c` kodu (ekrandan, 02:00:00; 02:10:00)
  - `elemanEkle(A, i, ek, PO)`: `A[i]=ek` yazılır; `j=PO[0]`'dan başlanır, `A[j] < ek` ve `j != -1` olduğu sürece `k=j; j=PO[j];` ile ilerlenir. Sonunda `PO[k]=i` (önceki artık yeni elemanı göstersin) ve `PO[i]=j` (yeni eleman sonrakini göstersin).
  - `k=0` ile başladığı için yeni eleman en küçükse `PO[0]` (başlangıç) güncellenir; `j=-1` ile çıkılırsa eleman sona eklenir.
  - Silme: aranan bulunamazsa (`j == -1`) "bulunamadı" denebilir; bulunursa öncekinin adresi silinenin sonrasına yönlendirilir (tek bir değişiklik).
- Erişimi hızlandırma fikirleri
  - Öncekini gösteren ikinci bir adres dizisi (çift yönlü liste) ya da 5 sonrasını gösteren ek dizi erişimi hızlandırabilir (25. elemana 5'er atlayarak 5 adımda), ama hiçbir zaman dizi gibi tek adımlık erişime ulaşılmaz.

## Hocanın Özellikle Vurguladığı Kısımlar

- Linkli listenin asıl değeri
  - Hoca, asıl kazancın parçalı bellek bloklarını yönetebilmek ve araya eleman eklemenin çok hızlı olması olduğunu, erişim hızının ise kaybedildiğini vurguladı.
- Ekstra belleğin gerçekte küçük olması
  - Örnekte bellek iki katına çıkmış gibi görünür; gerçek uygulamalarda A'nın her elemanı büyük bir kayıttır (müşteri, ürün, satış bilgisi gibi yapılar, belki kilobaytlarca), adres dizisi ise yalnızca adres (örneğin 32 bit) tutar.
- Liste tek seferde kurulmaz
  - Bir diziyi linkli listeye çevirmek, tek elemanlı listeden başlayıp elemanları teker teker eklemek demektir.
- C'de hazır linkli liste yoktur
  - C orta seviye bir dildir; linkli liste kütüphanesi yerleşik değildir, kodu programcı yazar. Yüksek seviye dillerin çoğunda hazır kütüphaneler bulunur, ama daha hızlı bir yapı gerekiyorsa kendi kodunuzu yazmanız gerekir.
- Dağınık yerleşimin gerçek uygulaması
  - Derste A bellekte ardışık duruyor; gerçekten dağınık yerleşim için işaretçiler (pointer) ve dinamik bellek ayırma (memory allocation) öğrenilmelidir.

## Kısa Tekrar Notları

- Dizi adı = ilk elemanın adresi; `a[i]` adresi = başlangıç + i × eleman boyu.
- Ardışık dizi: erişim $O(1)$, sıralı ekleme/silme $O(n)$ (ortalama $n/2$ kaydırma).
- Linkli liste: her eleman bir sonrakinin adresini tutar; başlangıç `B[0]`'da, son `-1`.
- Ekleme/silme: yalnızca adresler değişir, veri kaymaz ($O(1)$ değişiklik).
- i. elemana erişim linkli listede $O(n)$.
- Sıralı yazdırma: `J=B[0]; while (J != -1) { yaz(A[J]); J=B[J]; }`.
- Ekleme kodu: aramayla `k` (önceki) ve `j` (sonraki) bulunur, sonra `PO[k]=i; PO[i]=j;`.

## Detaylı Açıklamalar

- Normal bir dizi tanımlandığında derleyici, eleman sayısı ile eleman tipinin boyutunu çarparak bellekte ardışık bir blok ayırır. Tip boyutu derleyiciye göre değişebilir; örnekte `int` 4 bayttır. Dizinin adı bu bloğun başlangıç adresi olduğu için `a[2] = 5` yazıldığında program, başlangıca `2 × 4` ekleyip doğrudan o adrese yazar. Bu tek adımlık erişim RAM'in "rastgele erişim" özelliğinin karşılığıdır.

> **Ders sonrası not:** Hoca, `int` yerine `float` olursa boyutun 8 bayt olabileceğini söyledi. Yaygın derleyicilerde `float` 4, `double` 8 bayttır; büyük olasılıkla `double` kastedildi.

- Aynı ardışıklık, araya ekleme ve silmede pahalıdır. Sıralı bir diziye eleman eklemek için önce yeri bulunur, sonra ondan sonraki bütün elemanlar bir kaydırılır; ortalamada $n/2$ eleman taşınır ve gerçek uygulamalarda her eleman büyük bir kayıt olduğundan bu ciddi bir maliyettir. Ayrıca dizinin büyüyebilmesi için arkasındaki alanın boş olması gerekir; değilse dizinin tamamı başka bir yere kopyalanır. Çok büyük bir dizi için ise bellekte o büyüklükte ardışık boş alan hiç olmayabilir.
- Linkli liste bu sorunları, veriyi olduğu yerde bırakıp sıralamayı ayrı bir adres dizisiyle tutarak çözer. `A = 3 7 8 4 2` için en küçük eleman 2, 5. adreste olduğundan `B[0] = 5`. 2'den sonra 3 gelir (1. adres): `B[5] = 1`. 3'ten sonra 4 (4. adres): `B[1] = 4`. 4'ten sonra 7 (2. adres): `B[4] = 2`. 7'den sonra 8 (3. adres): `B[2] = 3`. 8 son eleman: `B[3] = -1`. Sonuç `B = 5 4 3 -1 2 1` (ekrandan, 00:30:00).
- Derste çözülen diğer alıştırmalar (ekrandan, 00:40:00; 00:50:00):
  - `A = 8 2 6 5 3` → `B = 2 -1 5 1 3 4`.
  - `A = 3 8 6 2 1` → `B = 5 3 -1 2 1 4`.
  - Aynı elemanlar 19, 12, 15, 40, 59 adreslerinde dururken → `C = 59 15 -1 12 19 40`. Burada C'nin indisleri A'daki sırayı, içerikleri ise bellek adreslerini gösterir; A'nın ardışık durmasına gerek kalmaz.
- Ekleme örneğinde 5 değeri 19. adrese yazılır. Sıralı gezintide 4'ten sonra 7'ye gidiliyordu; artık 4'ün adresi (`B[4]`) 19'u, 19. adresteki 5 ise 7'nin adresi olan 2'yi gösterir. Gezinti `2 → 3 → 4 → 5 → 7 → 8` olur. Yalnızca iki adres değiştiği için bu işlem eleman sayısından bağımsızdır ($O(1)$). Buna karşılık i. elemana erişmek için baştan başlayıp adresleri izlemek gerekir ve bu $O(n)$'dir.

> **Ders sonrası not:** Sıralı bir listeye ekleme yaparken eklenecek yeri bulmak için yapılan arama (kodda `while` döngüsü) yine $O(n)$ adım sürer; $O(1)$ olan, yer bulunduktan sonraki bağlantı değişikliğidir. Hoca da kodu anlatırken bu kısmın bir arama işi olduğunu söyledi.

- Sıralı yazdırma algoritmasında `J` indisi `B[0]` ile başlar. Her adımda `A[J]` yazılır ve `J = B[J]` ile sonraki elemana geçilir; `J` `-1` olunca liste bitmiştir. `A = 2 9 1 5 6`, `B = 3 4 -1 1 5 2` için `J` sırasıyla 3, 1, 4, 5, 2, -1 değerlerini alır ve ekrana `1 2 5 6 9` yazılır (ekrandan, 01:45:00).
- Derste ekranda gösterilen `linkedListv3.c` dosyasının ekleme fonksiyonu (ekrandan, 02:00:00):

```c
void elemanEkle (int A[],int i,int ek,int PO[])
{
    int k=0,j;
    A[i]=ek;
    j=PO[0];
    while ((j!=-1) && (A[j]<ek)) // ek den büyük dizi ...
    {
        k=j;
        j=PO[j];
    }
    // k ek den öncekinin indisi
    // j ek den sonrakinin indisi
    PO[k]=i; // ek den onceki artık ek e gitsin
    PO[i]=j; // ek ise sonrakine gitsin
}
```

- `main` içinde ilk eleman tek başına liste olarak kurulur (`PO[0]=1; A[1]=B[1]; PO[1]=-1;`), sonra `for (i=2; i<=N; i++)` döngüsünde her `B[i]` `elemanEkle` ile eklenir ve her adımdan sonra `listeleriYazdir(A,PO,i)` ile A ve PO'nun o anki hali yazdırılır. Hoca bu yazdırmada sınırın N değil i olması gerektiğini belirtti, çünkü o anda yalnız ilk i eleman eklenmiştir. Ardından kullanıcıdan bir eleman daha eklenir (`N=N+1`) ve bir eleman silinir (ekrandan, 02:10:00).
- Derste kullanılan kod, ekranda görünmeyen kısımları (`elemanSil`, `listeleriYazdir`, `siraliYazdir` gövdeleri ve dosyanın başı) ajan tarafından anlatıma göre tamamlanarak `gcc -Wall` ile derlendi ve `2 6 1 9 5` girdisiyle çalıştırıldı; ara PO halleri tahtadaki `1 -1`, `1 2 -1`, `3 2 -1 1` ile aynı çıktı.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
