# Ders 15 Genişletilmiş Notu: Sıralama Algoritmaları: Bubble Sort, Selection Sort, Insertion Sort ve Merge İşlemi

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Sıralama problemine giriş
- 2. Bubble Sort
- 3. İyileştirilmiş Bubble Sort
- 4. Bubble Sort'un verimsizliği: swap ve bellek erişimi
- 5. Selection Sort
- 6. Selection Sort ile Bubble Sort'un karşılaştırılması
- 7. Insertion Sort
- 8. Diğer sıralama algoritmaları ve karmaşıklıklar
- 9. Merge operation: iki sıralı dizinin birleştirilmesi
- Örnek Sorular

## 1. Sıralama problemine giriş

Bir önceki derste dizilere eleman ekleme, silme, dizide eleman arama ve güncelleme işlenmişti. Bu derste sıra sıralama algoritmalarındadır. Bilgisayar bilimlerinde verinin sıralı olması birçok problemin çok daha verimli çözülmesini sağlar.

Sıralama (sorting), dağınık olarak verilen elemanların küçükten büyüğe ya da büyükten küçüğe dizilmesidir. Eleman sayısı az olduğunda bu iş zor ya da uzun görünmez. Ama eleman sayısı $n$ büyüdükçe, algoritmanın karmaşıklığına bağlı olarak "başımızı ağrıtacak kadar" uzun süren işlemlere dönüşebilir. Bu yüzden sıralama algoritmasının karmaşıklığının mümkün olduğunca düşük olması ve elimizdeki verinin dağılımına göre seçilmesi önemlidir.

On küsur sıralama yaklaşımı vardır ve kabaca iki gruba ayrılır:

- Karşılaştırma yapan algoritmalar. Algoritmaların çoğu bu gruptadır.
- Ek bellek alanı kullanarak karşılaştırma yapmadan sıralayan birkaç çözüm. Bunlar bellek açısından çok verimli değildir; elemanların dağılımına bağlı olarak zaman zaman kullanılabilir.

Her algoritmanın belirli bir karmaşıklığı, avantajı ve dezavantajı vardır. Bazıları ilk akla gelen, hemen uygulanabilen çözümlerdir; bazıları ise yıllar içinde çok akıllıca düşünülmüş çözümlerdir. Bu derste üç temel yaklaşım görülür: Bubble Sort, Selection Sort ve Insertion Sort (ekrandan, 00:10:00).

Hoca derse "Siz olsaydınız sıralı olmayan bir diziyi nasıl sıralardınız?" sorusuyla başladı. Bir öğrenci diziyi tek tek gezip en küçük elemanı bulduğunda onu en başa atacağını söyledi. Hoca bunun doğru bir yaklaşım olduğunu ve Selection Sort'un tam olarak bu fikre dayandığını belirtti: her turda kalan elemanlar içinde en küçüğü (ya da en büyüğü) bulup baştan itibaren yerleştirmek.

## 2. Bubble Sort

### 2.1 Çalışma mantığı

Bubble Sort ikili karşılaştırma yapar: yan yana gelen elemanlar birbiriyle karşılaştırılır ve gerekiyorsa yerleri değiştirilir. Hoca örnek olarak `9 8 3 2 7 6` dizisini aldı (ekrandan, 00:15:00).

Birinci tur:

- 9 ile 8 karşılaştırılır; 8 daha küçük olduğu için yer değiştirirler: `8 9 3 2 7 6`.
- 9 ile 3: `8 3 9 2 7 6`.
- 9 ile 2: `8 3 2 9 7 6`.
- 9 ile 7: `8 3 2 7 9 6`.
- 9 ile 6: `8 3 2 7 6 9`.

Hoca "Burada işimiz bitti mi?" diye sordu. Bitmedi; ama bu turda bir şey kesinleşti.

**Soru:** Bu turda neyi sağlamış olduk?
**Cevap:** En büyük elemanı en sona itmiş olduk. Birinci turun ("1st Round") sonunda dizinin en büyük elemanı son konumdadır.

İkinci tura yine baştan başlanır (ekrandan, 00:25:00):

- 8 ile 3: `3 8 2 7 6 9`.
- 8 ile 2: `3 2 8 7 6 9`.
- 8 ile 7: `3 2 7 8 6 9`.
- 8 ile 6: `3 2 7 6 8 9`.

**Soru:** 8 ile 9'u da karşılaştırmaya gerek var mı?
**Cevap:** Yok. Bir önceki turda en büyük eleman zaten sona itildi. Bu yüzden ikinci turda son elemanla karşılaştırma yapılmaz; her turda karşılaştırma sayısı bir azalır.

### 2.2 Swap işlemi

Karşılaştırmada soldaki eleman büyükse iki elemanın yeri değişmelidir. Bu işleme swap (yer değiştirme) denir. Bir öğrenci geçici bir değişken (`tmp`) kullanılması gerektiğini söyledi. Neden gerekli olduğu şöyledir: 8'i doğrudan 9'un üzerine ya da 9'u 8'in üzerine yazarsak üzerine yazılan değeri kaybederiz. Bu yüzden önce değerlerden biri geçici bir alana konur, sonra diğeri onun yerine yazılır, en sonunda geçici alandaki değer boşalan yere yazılır.

```text
tmp    = A[J+1]
A[J+1] = A[J]
A[J]   = tmp
```

(ekrandan, 00:25:00)

> **Hocanın vurgusu:** Swap işlemlerinde mutlaka bir tampon bellek (temporary alan) kullanılır. Kullanılmazsa birinin üzerine diğeri yazıldığı anda o değer kaybolur.

### 2.3 Akış diyagramının kurulması

Hoca akış diyagramını öğrencilerle birlikte kurdu. Önce dışarıdan `N` ve `A[N]` okunur. Sonra bir `for` döngüsü açılır.

**Soru:** Dış döngü kaç kez dönmeli?
**Cevap:** Öğrenciler önce her turda bitişin bir azalacağını ($N-1$, $N-2$, $N-3$, ...) söyledi. Hoca dizi üzerinde toplam kaç kez dönülmesi gerektiğini sordu; cevap $N-1$ oldu.

Ardından hangi işin iç döngüde, hangisinin dış döngüde yapılacağı tartışıldı. Bir öğrenci doğru cevabı verdi: turlar ("1st Round", "2nd Round") dış döngüde, yan yana elemanların karşılaştırılması iç döngüde yapılır.

**Soru:** İç döngü nereye kadar gitmeli?
**Cevap:** Birinci turda sonuna kadar, ikinci turda bir eksiğine, üçüncü turda iki eksiğine gidilir. Bu yüzden iç döngünün bitişi $N-I$'dır.

Karşılaştırma koşulu için bir öğrenci önce "eşit mi" dedi, sonra "büyük mü" diye düzeltti. Hoca ifadenin düzgün söylenmesinin önemli olduğunu belirtti: "`A[J+1]`, `A[J]`'den küçük mü?" Küçükse yer değiştirilir. False kolunda hiçbir şey yapılmaz; örneğin 9'un yerinde 5 olsaydı 8 ile 5'e dokunulmazdı.

Tahtadaki son diyagram şöyledir (ekrandan, 00:25:00). İndisler 1'den başlar:

```text
START
Oku: N, A[N]
I <- 1'den N-1'e, adım 1:
    J <- 1'den N-I'ya, adım 1:
        A[J] > A[J+1] ise (T):
            tmp    = A[J+1]
            A[J+1] = A[J]
            A[J]   = tmp
        (F: hiçbir şey yapma)
STOP
```

Hoca ekrana yazdırma adımını öğrencilere bıraktı.

### 2.4 Değişken tablosuyla izleme

Hoca $N = 6$ için değişken tablosu tuttu (sütunlar: `N`, `I`, `J`, `A[J]`, `A[J+1]`, `tmp`) (ekrandan, 00:35:00).

- $I = 1$: $J = 1$ iken `A[1] = 9`, `A[2] = 8`; 8, 9'dan küçük olduğu için `tmp` üzerinden yer değiştirirler. $J = 2$'de 3 ile 9, $J = 3$'te 2 ile 9, $J = 4$'te 7 ile 9, $J = 5$'te 6 ile 9 karşılaştırılır ve her seferinde yer değişir. $J$ 6 olunca iç döngüden çıkılır. En büyük eleman en sondadır.
- $I = 2$: $J$ 1'den $N - I = 4$'e gider. 8 ile 3, 8 ile 2, 8 ile 7, 8 ile 6 karşılaştırılır. Tur sonunda 8, 9'un soluna yerleşir.
- Üçüncü turda 7, dördüncü turda 6, beşinci turda 3 yerine yerleşir.

Toplam $N - 1 = 5$ tur atılır. Son turu atmaya gerek yoktur, çünkü o noktada en küçük eleman zaten en baştadır.

## 3. İyileştirilmiş Bubble Sort

### 3.1 Problem: gereksiz turlar

Hoca yaklaşımın bir dezavantajı olup olmadığını sordu. Bir öğrenci önemli bir noktaya değindi: dizinin belli bir anda sıralanıp sıralanmadığı test edilmiyor; örneğin üçüncü turda dizi sıralanmışsa erken çıkmak için bir mekanizma yok.

Hoca bunu bir örnekle açtı. Bize `1 2 3 4 5` dizisi verilip küçükten büyüğe sıralanması istensin. Başta ne verildiğini bilmeyiz. Birinci turda "2, 1'den küçük mü? 3, 2'den küçük mü? 4, 3'ten küçük mü? 5, 4'ten küçük mü?" diye sorulur; hiçbirinin cevabı evet değildir. İkinci turda aynı sorular bir eksiğine kadar, üçüncü turda iki eksiğine kadar yeniden sorulur.

Oysa herhangi bir turda (ilk turda, ikinci turda ya da $(N-1)$. turda) hiçbir eleman yer değiştirmediyse dizi zaten sıralanmıştır. Dizinin sıralanmadığını gösteren yegâne bilgi bir elemanın yerinin değişmesidir. Bir kez bile yer değişirse dizide hâlâ sıralanmamış bir eleman olabilir. Bu bilgiyle bakılırsa, `1 2 3 4 5` verildiğinde ilk turdan sonraki bütün işler boşa yapılmış olur.

### 3.2 Çözümün kurulması

Bir öğrenci dış döngünün bir `while` döngüsüyle değiştirilmesini ve bir bayrak eklenmesini önerdi. Döngüden çıkıldığı için $I$'ya başlangıç değeri verilmesi ($I = 1$) ve her turun sonunda $I$'nın artırılması gerekir.

**Soru:** `while` koşuluna ayrıca $I < N$ gibi bir kontrol koymaya gerek var mı?
**Cevap:** Bir öğrenci "daha garanti olur" dedi; hoca "daha garanti" diye bir şey olmadığını, gerekli olup olmadığının sorulması gerektiğini söyledi. Sonuçta gerekmediği görüldü: dizi sıralandığında bayrak döngüyü zaten bitirir ve $I$, $N$'yi aşmaz.

Bayrağın nerede değiştirileceği tartışıldı. Bir öğrenci önce swap anında bayrağı "çık" anlamına gelecek değere çekmeyi önerdi. Başka bir öğrenci bunun hatalı olacağını söyledi: bir eleman yer değiştirdiğinde döngüde kalmak isteriz, çıkmak değil.

**Soru:** Bir turda yer değiştirme olduktan sonra dizi o turun sonunda sıralanmış olabilir; bunu o turda anlayamaz mıyız?
**Cevap:** Anlayamayız. Örneğin `1 2 3 5 4` verilirse tur sonunda dizi `1 2 3 4 5` olur. Ama bunun anlaşılması ancak bir sonraki turda, hiçbir eleman yer değiştirmediğinde olur; bunu değiştirmek mümkün değildir.

Sonunda bir öğrencinin önerisiyle şu yapı kuruldu (ekrandan, 00:40:00): girişte `swap = 0` atanır, `while` koşulu `swap = 0` olur. Her turun başında, iç döngüye girmeden önce `swap = 1` yapılır, yani "bu turda değişiklik olmayacak" varsayılır. True kolunda (yer değiştirme olduğunda) `swap = 0` yapılır. Hiç değişiklik olmazsa `swap` 1 kalır ve `while` koşuluna dönüldüğünde döngüden çıkılır.

```text
START
Oku: N, A[N]
I = 1
swap = 0
swap = 0 olduğu sürece:
    swap = 1
    J <- 1'den N-I'ya, adım 1:
        A[J] > A[J+1] ise:
            tmp    = A[J+1]
            A[J+1] = A[J]
            A[J]   = tmp
            swap   = 0
    I = I + 1
STOP
```

Bu yapıda `swap = 0` "bu turda en az bir yer değiştirme oldu, bir tur daha at" anlamına gelir. Bir turda arada false koluna girilmesi sorun değildir; önemli olan en az bir değişiklik olmasıdır.

> **Ek bilgi (derste anlatılmadı):** Bayrağın anlamı tersine de kurulabilir: `swapped = 1` "değişiklik oldu" demektir, her turun başında 0 yapılır, döngü `swapped = 1` iken sürer. İki kurgu da aynı işi yapar; önemli olan bayrağın her turun başında "değişiklik yok" diye kurulup swap anında "değişiklik var" yapılmasıdır.

### 3.3 Ne zaman avantajlı?

Bu iyileştirme elemanlar sıralı ya da sıralıya yakın verildiğinde çok daha kârlıdır; yani best case'e yakın senaryolarda avantaj sağlar. En kötü ve ortalama senaryolarda iki `for` döngüsüyle yazılan sürüme göre belirgin bir kayıp yaratmaz. Verilen elemanların nasıl dağıldığını önceden bilemediğimiz için Bubble Sort'u bir `while` ve bir `for` döngüsüyle (bu iyileştirilmiş hâliyle) yazmak her hâlükârda daha iyidir.

> **Ek bilgi (derste anlatılmadı):** Python ile denendiğinde iyileştirilmiş sürüm `1 2 3 4 5` dizisinde 1 turda, `1 2 3 5 4` dizisinde 2 turda, `9 8 3 2 7 6` dizisinde ise 4 turda durur; düz sürüm her durumda $N-1$ tur atar.

## 4. Bubble Sort'un verimsizliği: swap ve bellek erişimi

Hoca yöntemin en verimsiz yanını sordu. Bir öğrenci büyük bir eleman baştaysa onu sona kadar teker teker taşımak gerektiğini söyledi; örneğin 9 en baştaysa $N-1$ kadar yer değiştirme yapılır.

Hoca buna şunu ekledi: büyük elemanları sona taşırken her turda birebir karşılaştırma yapılır ve elemanların yerleri değiştirilir. Yani yer değiştirme işlemi çok fazla sayıda yapılabilir. Her yer değiştirme belleğe erişim demektir ve belleğe erişmek maliyetli bir iştir. Bu yüzden mümkün olduğunca bellek erişiminden kaçınmak gerekir. Selection Sort aynı sonucu elemanların yerini çok daha az değiştirerek elde eder.

<!-- BELİRSİZ: 00:43:00-00:44:00 arasında altyazı kesik; hocanın bellek erişimiyle ilgili ara açıklamasının bir kısmı okunamıyor. -->

## 5. Selection Sort

### 5.1 Çalışma mantığı

Dersin başında bir öğrencinin önerdiği fikir budur: her turda en küçük eleman bulunur ve tur sonunda başa alınır. Hoca yine `9 8 3 2 7 6` dizisini kullandı (ekrandan, 00:50:00).

Birinci tur: elde 9 vardır ve şimdilik en küçük odur. 8, 9'dan küçük olduğu için 9 bırakılır, ele 8 alınır. 3, 8'den küçük; ele 3 alınır. 2, 3'ten küçük; ele 2 alınır. 7 ve 6, 2'den küçük değildir. Tur sonunda elde 2 vardır.

**Soru:** 2'yi hangi elemanla yer değiştireceğiz?
**Cevap:** En baştaki 9 ile. Birinci tur sonunda dizi `2 8 3 9 7 6` olur.

İkinci tura en baştan değil, ikinci elemandan başlanır. Çünkü birinci turda dizinin en küçük elemanı bulunup yerleştirildi; şimdi en küçük ikinci eleman aranır. Ele 8 alınır; 3 daha küçük olduğu için ele 3 alınır; 9, 7 ve 6, 3'ten küçük değildir. 3 ile 8 yer değiştirir: `2 3 8 9 7 6`.

Turların tamamı (ekrandan, 00:50:00):

| Tur | Turun başladığı konum | Bulunan en küçük | Tur sonundaki dizi |
|---|---|---|---|
| Başlangıç | | | `9 8 3 2 7 6` |
| 1 | 1 (9) | 2 | `2 8 3 9 7 6` |
| 2 | 2 (8) | 3 | `2 3 8 9 7 6` |
| 3 | 3 (8) | 6 | `2 3 6 9 7 8` |
| 4 | 4 (9) | 7 | `2 3 6 7 9 8` |
| 5 | 5 (9) | 8 | `2 3 6 7 8 9` |

Bu tablo Python ile doğrulandı.

### 5.2 Akış diyagramının kurulması

Hoca diyagramı yine öğrencilerle kurdu. İlk taslakta dışarıdan `N` ve `A[N]` okunduktan sonra `kucuk = 1` yazıldı. `kucuk` değişkeni en küçük elemanın değerini değil, indisini tutar. Dış döngü $I$ 1'den $N-1$'e gider; çünkü son elemanla kontrol yapıldığında (bu örnekte beşinci turun sonunda) iş biter.

**Soru:** İç döngüdeki $J$ kaçtan başlar?
**Cevap:** Öğrenciler önce 1, sonra 2 dedi; hoca "Emin misiniz?" diye sordu ve doğru cevap $I + 1$ oldu. $J$, $N$'e kadar gider.

İç döngüdeki kontrol `A[J] < A[kucuk]`'tür. Doğruysa `kucuk = J` yapılır; false kolunda bir şey yapılmaz.

Hoca burada Selection Sort'un temel farkını vurguladı: iç döngüde yalnız o turdaki en küçük elemanın indisi güncellenir, elemanların yeri değiştirilmez. 8, 9'dan küçük olduğunda iç döngüde her seferinde swap da yapılabilirdi; ama bu çok daha fazla swap demektir. Bunun yerine elimizdeki gösterge değerin indisini tutarsak her karşılaştırmayı yer değiştirmeden yaparız ve tur sonunda yalnız bir kez swap yaparız.

İç döngüden çıkınca swap yapılır. Öğrencilerin ilk yazdığı swap şuydu:

```text
tmp       = A[kucuk]
A[kucuk]  = A[J]
A[J]      = tmp
```

### 5.3 Taslaktaki hataların düzeltilmesi

Hoca bu çözümde hatalar olduğunu söyledi ve öğrencilerden bulmalarını istedi.

**Soru:** Birinci hata nedir?
**Cevap:** `kucuk = 1` ataması döngülerin dışında olduğu için anlamsızdır. Her turda elimize bir eleman alıp onu en küçük varsayıyoruz. Birinci turda birinci eleman, ikinci turda ikinci eleman varsayılan en küçüktür. Bunu bilgisayara anlatmanın yolu `kucuk`'a $I$ indisini atamaktır. Bu yüzden `kucuk = I` ataması dış döngünün içine, iç döngüye girmeden önce yazılır.

**Soru:** İkinci hata nedir?
**Cevap:** Swap adımında `A[J]` kullanılmış. İç döngüden çıkıldığında $J$ son indiste kaldığı için bulunan en küçük eleman en sondaki elemanla değişirdi; bu yanlıştır. Bulunan en küçük eleman, o turun ilk elemanıyla, yani `A[I]` ile değişmelidir. Örneğin birinci turda 2 ile 9, ikinci turda 3 ile 8, üçüncü turda 6 ile 8 yer değiştirir.

Düzeltilmiş diyagram (ekrandan, 01:00:00):

```text
START
Oku: N, A[N]
I <- 1'den N-1'e, adım 1:
    kucuk = I
    J <- I+1'den N'e, adım 1:
        A[J] < A[kucuk] ise (T):
            kucuk = J
        (F: hiçbir şey yapma)
    tmp      = A[kucuk]
    A[kucuk] = A[I]
    A[I]     = tmp
STOP
```

Bu bölümde bir öğrenci sık sık "bu yanlış olabilir" diye şüphesini dile getirdi. Hoca şüphe duymanın iyi olduğunu, ama bir yere kadar iyi olduğunu söyledi.

## 6. Selection Sort ile Bubble Sort'un karşılaştırılması

**Soru:** Selection Sort neden Bubble Sort'tan daha iyi?
**Cevap:** Hoca "her durum için söyleyemem, birçok durum için" diyerek açıkladı. Bubble Sort'ta sürekli ikili karşılaştırma yapılır ve bu karşılaştırmalar sonucunda elemanların yerleri değiştirilir. Selection Sort'ta da ikili karşılaştırma yapılır, ama yeni bir en küçük eleman bulunduğunda yalnız onun indisi saklanır. Yer değiştirme tur sonunda, iç döngüden çıktıktan sonra bir kez yapılır.

**Soru:** Selection Sort hangi senaryolarda Bubble Sort'tan daha verimsizdir?
**Cevap:** En iyi senaryoda ve dizi sıralıya yakınken. Örneğin `1 2 3 5 4` verilsin. İyileştirilmiş Bubble Sort ikinci turda hiç yer değiştirme görmez ve kalan karşılaştırmaları yapmadan biter. Selection Sort ise birinci turda 1'i alır, bütün kontrolleri yapar ve 1 kendisiyle yer değiştirir. İkinci ve üçüncü turda da aynısı olur; yalnız son turda 5 ile 4 yer değiştirir ve `1 2 3 4 5` elde edilir. Yani bütün kontroller yapılmış olur.

Özetle: sıralıya yakın (en iyi duruma yakın) senaryolarda Bubble Sort işini daha çabuk bitirir. Çok sayıda elemanın yer değiştirdiği ortalama ve kötü durum senaryolarında ise Selection Sort daha az swap yaptığı için daha verimlidir.

## 7. Insertion Sort

### 7.1 Çalışma mantığı

Aradan sonra üçüncü yaklaşıma geçildi. Insertion Sort'un da artıları ve eksileri vardır, ama özellikle küçük boyutlu, az elemanlı veri setlerinde oldukça verimlidir.

Mantığı iskambil kâğıdı ya da okey gibi oyunlardan bilinir: kâğıtları sıralarken elinize aldığınız kâğıdı olması gereken yere yerleştirirsiniz. Elinizde `1 2 8 9` sıralı kâğıtları ve en sonda bir 6 olsun; 6'yı alıp 2 ile 8'in arasına koyarsınız (ekrandan, 01:20:00).

Bu mantık diziye şöyle uygulanır. Örnek dizi `1 5 3 4 2 8 6`'dır. İkinci elemandan başlanır (ekrandan, 01:20:00):

| Tur | Eldeki eleman | Yapılan iş | Tur sonundaki dizi |
|---|---|---|---|
| 1 | 5 | 1 ile karşılaştırılır, yeri değişmez | `1 5 3 4 2 8 6` |
| 2 | 3 | 1 ile 5'in arasına yerleşir | `1 3 5 4 2 8 6` |
| 3 | 4 | 3 ile 5'in arasına yerleşir | `1 3 4 5 2 8 6` |
| 4 | 2 | 1 ile 3'ün arasına yerleşir | `1 2 3 4 5 8 6` |
| 5 | 8 | yeri değişmez | `1 2 3 4 5 8 6` |
| 6 | 6 | 5 ile 8'in arasına yerleşir | `1 2 3 4 5 6 8` |

### 7.2 Kaydırma mantığı

Hoca 2'nin yerleştirilmesini adım adım gösterdi. Dizi o anda `1 3 4 5 2 8 6`'dır ve ele 2 alınır:

- 2, 5'ten küçük mü? Evet; 5, bir sağa (2'nin bulunduğu yere) yazılır.
- 2, 4'ten küçük mü? Evet; 4 bir sağa yazılır.
- 2, 3'ten küçük mü? Evet; 3 bir sağa yazılır.
- 2, 1'den küçük mü? Hayır; durulur.
- Son olarak 2, boşalan yere (3'ün eski yerine) yazılır.

Burada elemanlar yer değiştirmez, yalnız sağa kaydırılır.

### 7.3 Akış diyagramının kurulması

Dış döngü için öğrenciler toplam $N-1$ tur gerektiğini söyledi. Bir öğrenci iç kısımda $J = I$ atayıp bir `while` döngüsü açmayı ve koşul olarak `A[I] < A[J]` kullanmayı önerdi. Hoca bu sırada bir hatırlatma yaptı: öğrenciler bilgisayar başında oldukları için algoritmayı internette aratıp okuyabilirler; buna itirazı yoktur, ama önemli olan bunu kendileri düşünüp ortaya çıkarmalarıdır.

İlk taslak (ekrandan, 01:25:00):

```text
I <- 1'den N-1'e, adım 1:
    J = I
    A[I] < A[J] olduğu sürece:
        A[J] = A[J-1]
        J = J - 1
    A[J+1] = A[I]
```

Bu taslakta birkaç sorun bulundu:

- Bir öğrenci $J = I$ ile başlanırsa elemanın kendisiyle karşılaştırılacağını, $J = I - 1$ olması gerektiğini söyledi.
- Başka bir öğrenci eklenen eleman çok küçükse $J$'nin dizinin başını geçeceğini ve `while` koşuluna bir durdurma koşulu (`J >= ...` gibi) eklenmesi gerektiğini söyledi.
- Kaydırma sırasında `A[I]`'nın bulunduğu hücrenin üzerine yazılır; eldeki değer bir değişkene alınmazsa kaybolur. Örneğin 4 yerleştirilirken 5, 4'ün üzerine yazılınca 4 kaybolur.

Hoca öğrencilere birkaç dakika süre verdi. Bir öğrenci koşulun `A[I] > A[J]` olup olamayacağını sordu; tartışmanın sonunda hoca eldeki değeri tutan bir `key` değişkeni tanımladı ve koşulu "`key`, `A[J]`'den küçük olduğu sürece devam et" biçiminde yazdı.

**Soru:** Kaydırma yaparken Bubble Sort'taki gibi sürekli yer değiştirmiş olmuyor muyuz?
**Cevap:** Hayır. Burada swap yoktur, yalnız değer kaydırılır. Hoca bunun avantajını algoritma tasarlandıktan sonra açıkladı (bkz. 7.5).

Son diyagram (ekrandan, 01:45:00):

```text
START
Oku: N, A[N]
I <- 1'den N-1'e, adım 1:
    key = A[I]
    J = I - 1
    J >= 1 VE key < A[J] olduğu sürece:
        A[J+1] = A[J]
        J = J - 1
    A[J+1] = key
STOP
```

Bir ara durumda koşul `J >= 0` olarak yazılmıştı (ekrandan, 01:35:00); indisler 1'den başladığı için hoca sınırı 1 yaptı.

Hoca ilk taslaktan farkları şöyle özetledi:

- İlk çözümde elimize aldığımız elemanın değeri tutulmuyordu; üzerine yazıldığında kayboluyordu. Bu yüzden değer bir ara değişkende (`key`) saklandı.
- $J$'nin başlangıç değeri $I - 1$ yapıldı. İçeride `A[J]`, `A[J+1]`'e aktarıldığı için ilk kaydırma otomatik olarak işlenen elemanın üzerine yapılır.
- Her adımda $J$ bir azaltılır, çünkü sola doğru ilerlenir.
- Döngü $J \geq 1$ olduğu ve eldeki eleman `A[J]`'den küçük olduğu sürece devam eder.
- Döngüden çıkınca eleman `A[J+1]`'e, yani olması gereken yere yazılır.

### 7.4 Değişken tablosuyla izleme

Hoca $N = 7$ için `I`, `J`, `A[I]`, `A[J]`, `N`, `key` sütunlarıyla izleme yaptı (ekrandan, 01:45:00):

- $I = 1$: `key = 1`, $J = 0$. $0 \geq 1$ sağlanmaz; döngüye girilmez. `A[J+1] = A[1] = key`, yani eleman kendi üzerine yazılır. Hoca bunun daha verimli hâle getirilebileceğini söyledi.
- $I = 2$: `key = 5`, $J = 1$. $1 \geq 1$ doğru, ama 5, `A[1] = 1`'den küçük değil. Döngüye girilmez; `A[2] = 5` olarak kalır. Dizi: `1 5 3 4 2 8 6`.
- $I = 3$: `key = 3`, $J = 2$. 3, `A[2] = 5`'ten küçük; `A[3] = 5` olur (dizi geçici olarak `1 5 5 4 2 8 6`), $J = 1$. 3, `A[1] = 1`'den küçük değil; çıkılır. `A[2] = 3` yazılır: `1 3 5 4 2 8 6`.
- $I = 4$: `key = 4`, $J = 3$. 4, `A[3] = 5`'ten küçük; `A[4] = 5` olur, $J = 2$. 4, `A[2] = 3`'ten küçük değil; çıkılır. `A[3] = 4` yazılır: `1 3 4 5 2 8 6`.

> **Ders sonrası not:** Tahtadaki diyagramda dış döngü `I <- 1`'den `N-1`'e gidiyor. Bir öğrenci $I$'nın 2'den başlaması gerektiğini söyledi; hoca "I benim için yalnız tur sayısını tutuyor, 2'den başlatmama gerek yok" dedi. Oysa `key = A[I]` ifadesinde $I$ doğrudan indis olarak kullanılır. Bu sınırlarla $I = 1$ turu boşa geçer (yukarıdaki izlemede görüldüğü gibi) ve son eleman `A[N]` hiç işlenmez. Python ile denendiğinde `1 5 3 4 2 8 6` dizisi bu sınırlarla `1 2 3 4 5 8 6` olarak kalır; 6 yerine yerleşmez. 1 tabanlı indislerle doğrusu dış döngünün `I <- 2`'den `N`'e gitmesidir. Böylece tur sayısı yine $N-1$ olur ve sonuç `1 2 3 4 5 6 8` çıkar.

### 7.5 Insertion Sort ile Bubble Sort'un farkı

Bir öğrencinin "burada da yer değiştirmiyor muyuz?" sorusuna hoca şöyle cevap verdi:

- Bubble Sort'ta iki elemanın yeri değiştirilir; bu üç atama demektir. Insertion Sort'ta bir eleman alınıp diğerinin üzerine yazılır; yani üç atama yerine tek atama vardır.
- Eleman her seferinde ikili swap'lerle taşınmaz, doğrudan o turda olması gereken sıraya konur. Örneğin `1 3 4 5` sıralı kısmına 2 eklenirken yalnız gereken konumlar kontrol edilir ve doğru yerde durulur. Bubble Sort'taki gibi fazladan ikili karşılaştırmaya gerek kalmaz.
- Best case senaryosunda (dizi sıralıysa) hiçbir elemanın yeri değişmez. Her turda "2, 1'den küçük mü? Hayır" gibi tek bir kontrol yapılır ve iç döngüye hiç girilmez. Yalnız dış döngü taranarak $N$ adımda sona gelinir.

### 7.6 Öğrencinin ikili arama önerisi

**Soru:** Eklenecek elemanın yerini sağdan sola tek tek karşılaştırarak aramak yerine, ikili arama (binary search) mantığıyla aralığı ikiye bölerek bulsak olmaz mı?
**Cevap:** Hoca önce bu fikrin bir yönüyle Merge Sort'a benzediğini, ama ikili ağaçla sıralama yapan bir algoritma bilmediğini söyledi. Öğrenci kastettiğinin binary search olduğunu açıkladı. Hoca sırasız bir dizide ikili arama mantığının uygulanamayacağını belirtti. Fikrin çalışıp çalışmadığını görmek için öğrenciden akış diyagramını çizip göndermesini istedi; teknik olarak böyle bir çözümün olma ihtimalinin düşük olduğunu ama iyi bir çözüm bulunursa memnuniyet duyacaklarını söyledi.

> **Ek bilgi (derste anlatılmadı):** Insertion Sort'ta $I$. adımda solundaki `A[1..I-1]` kısmı zaten sıralıdır; bu yüzden eklenecek yer o sıralı kısımda ikili aramayla bulunabilir. Bu varyanta "binary insertion sort" denir. Karşılaştırma sayısı azalır, ama elemanları kaydırma işi aynı kaldığı için en kötü durum yine $O(n^2)$'dir.

## 8. Diğer sıralama algoritmaları ve karmaşıklıklar

### 8.1 Diğer algoritmalar

Derste görülen üç yaklaşımın dışında bilinen başka algoritmalar da vardır (ekrandan, 01:55:00):

- Merge Sort ve Quick Sort: divide-and-conquer (böl ve fethet) yaklaşımlarıdır.
- Heap Sort.
- Shell Sort.
- Radix Sort.

Merge Sort ve Quick Sort ileriki yıllarda veri yapıları dersinde görülecektir. Hoca Merge Sort'u hızlıca gösterdi (ekrandan, 01:55:00): `1 3 2 5 4 6` dizisi ikiye ayrılır (`1 3 2` ve `5 4 6`), parçalar küçültülür, sonra birleşerek yukarı doğru `1 2 3` ve `4 5 6`, en sonunda `1 2 3 4 5 6` elde edilir.

### 8.2 Karmaşıklıklar

Tahtada şu değerler yazıldı (ekrandan, 01:55:00), Insertion Sort sözlü olarak eklendi:

| Algoritma | Best case | Worst case |
|---|---|---|
| Bubble Sort (iyileştirilmiş) | $O(N)$ | $O(N^2)$ |
| Selection Sort | $O(N^2)$ | $O(N^2)$ |
| Insertion Sort | $O(N)$ | $O(N^2)$ |

Bubble Sort'un best case'i $O(N)$'dir, çünkü sıralı dizide yalnız $N$ kez karşılaştırma yapılır. Bu, iyileştirilmiş sürüm için geçerlidir.

**Soru:** $N^2$ ve $N$'e nasıl karar verildi?
**Cevap:** Yapılan işlem sayısına göre; bunu belirlemede de `for` döngüleri kullanılır. İç içe iki döngünün her biri yaklaşık $N$ kez dönüyorsa yaklaşık $N^2$ karşılaştırma yapılır. İç içe üç döngü $N^3$, dört döngü $N^4$ demektir.

> **Hocanın vurgusu:** Bilgisayar mühendisliğinde görebileceğiniz iç içe döngü sayısı genellikle üçten fazla değildir. İstisnalar vardır, ama dört ve daha fazla iç içe döngü varsa bir terslik var demektir ya da alternatif bir çözüme ihtiyaç vardır.

Bubble Sort'ta çok fazla swap işlemi olduğu için "sevilmez". Insertion Sort'ta ise yalnız kaydırma (sliding) yapılır, swap yoktur. Belleğe erişim her zaman maliyetlidir ve mümkünse azaltılmalıdır; aynı şekilde iç içe döngü sayısı da az tutulmalıdır.

İleriki derslerde (veri yapıları ve algoritmalar, algoritma analizi) şunlar ayrıntılı görülecektir: Merge Sort ve Heap Sort'un karmaşıklığı worst case için de $O(n \log n)$'dir. Quick Sort'un worst case karmaşıklığı $O(n^2)$'dir. Hepsinin average case karmaşıklığı $O(n \log n)$'dir.

Algoritmalar karşılaştırılırken iki parametreye her zaman bakılır:

- Time complexity (zaman karmaşıklığı): bu derste işlem sayısı olarak hesaplanan şey.
- Space complexity (yer karmaşıklığı): bir işi yaparken ne kadar bellek kullanıldığı. Hoca bunun ne kadar belleğe erişildiği değil, ne kadar bellek kullanıldığı olduğunu vurguladı: ekstradan bir dizi ya da matris kullanılıyor mu?

Bunlara ek olarak average case durumu da vardır. Bu gösterim Big-O notasyonudur. Derste işlem sayısı kabaca, işin en çok yapıldığı yer olan döngüler üzerinden, eleman sayısına bağlı olarak ifade edildi. Eleman sayısı $m$ ile gösterilseydi $O(m^2)$ denirdi; hangi harfin kullanıldığı yalnız eleman sayısını hangi değişkenin temsil ettiğine bağlıdır.

Insertion Sort küçük veri setlerinde kullanılan en etkili algoritmalardan biridir. Daha büyük veri setlerinde büyüme derecesi $n^2$'den küçük olan, yani $n \log n$ olan Merge Sort, Quick Sort ve Heap Sort genellikle tercih edilir; onların da kendi artıları ve eksileri vardır.

## 9. Merge operation: iki sıralı dizinin birleştirilmesi

### 9.1 Problem

Son olarak hoca merge operation'ı anlattı. Elimizde iki sıralı dizi olsun (ekrandan, 02:00:00):

```text
A (N eleman): 1 3 5 8 12
B (M eleman): 4 6 9 11 17 18 20
```

Bu iki diziyi sırayı bozmadan tek bir sıralı dizide birleştiren algoritmanın akış diyagramı istenseydi, sonuçta şu dizi beklenirdi (ekrandan, 02:05:00):

```text
1 3 4 5 6 8 9 11 12 17 18 20
```

### 9.2 Günlük hayattan örnek

Hoca bunun nerede kullanılabileceğine bir örnek verdi. Bir sınavda A ve B kitapçıkları olsun ve her kitapçığın puanları ayrı ayrı sıralanmış olsun: A kitapçığından girenler 5, 6, 9, 11; B kitapçığından girenler 3, 4, 7, 8, 12 almış olsun. Bunlar tek listede birleştirilince büyükten küçüğe `12 11 9 8 7 6 5 4 3` sıralaması oluşur. Öğrenciler bu sıralamaya göre tercihlerine yerleştirilir: 12 puan alan ilk tercihi olan X bölümüne yerleşir; 11 puan alan X'te yer varsa X'e yerleşir; 9 alan X'i istese de X'te yer kalmadıysa ikinci tercihi Y'ye yerleşir. İki kitapçığın puanlarını bir arada birleştirmek için merge operation yürütmek gerekir.

### 9.3 Akıllıca çözüm

Bir öğrenci çözümü şöyle anlattı: yeni bir dizi açılır, birinci dizi için $I$, ikinci dizi için $J$ indisi tanımlanır ve ikisi de başlangıca ayarlanır. İki dizinin o anki elemanları karşılaştırılır, küçük olan yeni dizinin sıradaki konumuna yazılır ve yalnız onun indisi bir artırılır. Aynı karşılaştırma tekrarlanır.

Hoca yerleştirmeyi devam ettirdi ve bir sorun sordu: 12 de yerleştirildikten sonra birinci dizide eleman kalmaz, ama ikinci dizide hâlâ elemanlar vardır.

**Soru:** Bir dizinin elemanları bitince ne yapılır?
**Cevap:** Diğer dizinin kalan elemanları sırayla, doğrudan arkaya yazılır; artık karşılaştırmaya gerek yoktur.

Hoca bunun makul çözüm olduğunu söyledi ve algoritmayı özetledi:

- A dizisi için $I$, B dizisi için $J$, sonuç dizisi C için $K$ indisi tutulur.
- `A[I] < B[J]` kontrol edilir. True kolunda `A[I]` C'ye yazılır ve $I$ bir artırılır; false kolunda `B[J]` yazılır ve $J$ bir artırılır. Her yazmada $K$ bir artırılır.
- Örneğin 1 ile 4 karşılaştırılır, 1 yazılır ve $I$ ilerler; 3 ile 4'te yine 3 yazılır; 5 ile 4'te bu kez 4 yazılır ve $J$ ilerler.
- Hangi dizi biterse diğerinin kalan elemanları arkaya eklenir.

Birinci dizinin son elemanının 12 olması zorunlu değildir. 12 yerine 22 olsaydı birinci dizi daha kısa olmasına rağmen 8'den sonra 9, 11, 17, 18, 20 yazılır, en son 22 yazılırdı. Yani "eleman sayısı fazla olan dizinin elemanları önce ya da sonra yerleşir" diye bir kural yoktur; sıralama elemanların değerlerine göre ilerler.

### 9.4 Akıllıca olmayan çözüm

Makul olmayan çözüm, iki diziyi arka arkaya yazıp sonra bütün diziyi sıralamaktır (ekrandan, 02:05:00):

```text
1 3 5 8 12 4 6 9 11 17 18 20   -> Sort (yapılmamalı)
```

Akıllıca çözümde $N + M$ karşılaştırma sonunda sıralı yeni dizi elde edilir, yani $O(N+M)$. Birleştirip sıralamak ise en iyi ihtimalle $O((N+M)\log(N+M))$ işlem gerektirir; hoca en kötü ihtimalde bunun $O((N+M)^2)$ olacağını söyledi. Bu yüzden indislerle birleştirme her zaman daha akıllıcadır; sıralamanın karmaşıklığına boşu boşuna katlanılmaz.

> **Ek bilgi (derste anlatılmadı):** "En kötü ihtimalde $O((N+M)^2)$" ifadesi, birleştirilen diziyi bu derste görülen $O(n^2)$ algoritmalardan biriyle sıralamak için geçerlidir. Merge Sort ya da Heap Sort kullanılırsa en kötü durum da $O((N+M)\log(N+M))$'dir; yine de doğrudan birleştirmenin $O(N+M)$'sinden pahalıdır.

Hoca bu algoritmanın akış diyagramını açıkça çizmedi; yalnız algoritmasını anlattı ve diyagramı ile kodunu öğrencilere alıştırma olarak bıraktı.

## Örnek Sorular

**Soru 1** (ekrandan, 00:15:00): `9 8 3 2 7 6` dizisini Bubble Sort ile küçükten büyüğe sıralayın; birinci ve ikinci turun her adımını yazın.

> **Çözüm:** Birinci tur: `8 9 3 2 7 6` → `8 3 9 2 7 6` → `8 3 2 9 7 6` → `8 3 2 7 9 6` → `8 3 2 7 6 9`. İkinci tur: `3 8 2 7 6 9` → `3 2 8 7 6 9` → `3 2 7 8 6 9` → `3 2 7 6 8 9`. Sonraki turlarda 7, 6 ve 3 yerine yerleşir; sonuç `2 3 6 7 8 9`'dur.

**Soru 2** (derste sözlü, 00:28:46): Bubble Sort'un bu hâlinin dezavantajı nedir? Sıralı ya da sıralıya yakın bir dizi verildiğinde gereksiz işi nasıl önlersiniz?

> **Çözüm:** Düz sürüm dizi sıralansa bile $N-1$ turun hepsini atar. Dış döngü `while` yapılır ve bir `swap` bayrağı tutulur. Her turun başında "değişiklik yok" varsayılır; yer değiştirme olursa bayrak değiştirilir. Bir tur hiç yer değiştirme olmadan biterse döngüden çıkılır (akış diyagramı 3.2'de).

**Soru 3** (ekrandan, 00:50:00): `9 8 3 2 7 6` dizisini Selection Sort ile sıralayın; her turun sonundaki diziyi yazın.

> **Çözüm:** `2 8 3 9 7 6` → `2 3 8 9 7 6` → `2 3 6 9 7 8` → `2 3 6 7 9 8` → `2 3 6 7 8 9`.

**Soru 4** (ekrandan, 00:55:00): Selection Sort için yazılan taslakta `kucuk = 1` ataması döngülerin dışında, swap ise `tmp = A[kucuk]; A[kucuk] = A[J]; A[J] = tmp` biçimindedir. Hataları bulun.

> **Çözüm:** `kucuk = I` ataması dış döngünün içinde, iç döngüden önce yapılmalıdır; her turun ilk elemanı varsayılan en küçüktür. Swap `A[J]` ile değil `A[I]` ile yapılmalıdır; iç döngüden çıkınca $J$ son indistedir.

**Soru 5** (derste sözlü, 01:01:52): Selection Sort, Bubble Sort'a göre hangi senaryolarda daha verimsizdir?

> **Çözüm:** En iyi durumda ve sıralıya yakın dizilerde (örneğin `1 2 3 5 4`). İyileştirilmiş Bubble Sort burada erken biter; Selection Sort ise yine bütün karşılaştırmaları yapar.

**Soru 6** (ekrandan, 01:20:00): `1 5 3 4 2 8 6` dizisini Insertion Sort ile sıralayın; her turun sonundaki diziyi yazın.

> **Çözüm:** `1 5 3 4 2 8 6` (5 yerinde kalır) → `1 3 5 4 2 8 6` → `1 3 4 5 2 8 6` → `1 2 3 4 5 8 6` → `1 2 3 4 5 8 6` (8 yerinde kalır) → `1 2 3 4 5 6 8`.

**Soru 7** (ekrandan, 01:25:00): Insertion Sort için kurulan ilk taslakta (`J = I`, koşul `A[I] < A[J]`, içeride `A[J] = A[J-1]`, `J = J - 1`) neler eksik ya da hatalıdır?

> **Çözüm:** (1) Eldeki değer bir değişkende (`key`) saklanmadığı için kaydırma sırasında kaybolur. (2) $J$, $I - 1$'den başlamalıdır. (3) `J >= 1` koşulu olmadan $J$ dizinin başını geçebilir. Düzeltilmiş hâli 7.3'teki diyagramdır; dış döngü 1 tabanlı indislerle `I <- 2`'den `N`'e gitmelidir (bkz. 7.4'teki ders sonrası not).

**Soru 8** (ekrandan, 02:00:00): Sıralı `1 3 5 8 12` ve `4 6 9 11 17 18 20` dizilerini sırayı bozmadan tek bir sıralı dizide birleştiren algoritmanın akış diyagramını çizin ve kodunu yazın.

> **Çözüm (derste verilmedi):** Derste algoritma sözlü anlatıldı, diyagram çizilmedi. Aşağıdaki kod ajan tarafından yazıldı ve Python ile test edildi; çıktı `[1, 3, 4, 5, 6, 8, 9, 11, 12, 17, 18, 20]`'dir.

```python
def merge(a, b):
    i = j = 0
    c = []
    while i < len(a) and j < len(b):
        if a[i] < b[j]:
            c.append(a[i]); i += 1
        else:
            c.append(b[j]); j += 1
    return c + a[i:] + b[j:]   # biten diziden sonra kalanları ekle

print(merge([1, 3, 5, 8, 12], [4, 6, 9, 11, 17, 18, 20]))
```

## Dersin Toparlaması

Bu derste üç temel sıralama algoritması akış diyagramlarıyla birlikte kuruldu. Bubble Sort komşu elemanları karşılaştırıp her turda en büyük elemanı sona iter. Bir `swap` bayrağıyla iyileştirildiğinde sıralı ya da sıralıya yakın dizilerde $O(N)$'de biter, ama çok sayıda swap ve bellek erişimi yüzünden verimsizdir. Selection Sort her turda yalnız en küçük elemanın indisini izler ve tur başına tek swap yapar; ortalama ve kötü durumda Bubble Sort'tan iyidir, ama her durumda $O(N^2)$ karşılaştırma yapar. Insertion Sort eldeki elemanı `key`'de tutup büyükleri sağa kaydırarak yerleştirir; swap yerine tek atama kullanır, best case'te $O(N)$'dir ve küçük veri setlerinde çok etkilidir.

Ardından daha büyük veri setleri için $O(n \log n)$ algoritmalar (Merge Sort, Quick Sort, Heap Sort) tanıtıldı; time complexity ve space complexity kavramlarına değinildi. Son olarak iki sıralı dizinin indislerle $O(N+M)$'de birleştirilmesi (merge operation) anlatıldı. Bu işlem Merge Sort'un temel adımıdır ve ileriki veri yapıları ve algoritma derslerinde ayrıntılı görülecektir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
