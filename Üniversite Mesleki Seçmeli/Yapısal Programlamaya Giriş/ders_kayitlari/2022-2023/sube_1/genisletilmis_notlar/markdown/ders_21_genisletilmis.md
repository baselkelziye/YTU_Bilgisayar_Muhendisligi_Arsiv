# Ders 21 Genişletilmiş Notu: Uygulama: Vize Soruları, En Uzun Ardışık Dizilim ve Özyinelemeli Kombinasyon Üretimi

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Oturumun yapısı
- 2. Vize 1. soru: parabolün üstündeki alan
- 3. Vize 2. soru: iki koşulun kesişimi
- 4. Vize 3. soru: bölme sayısını sayan özyinelemeli fonksiyon
- 5. Vize 4. soru: çağrıdan sonra yazdırma
- 6. En uzun ardışık sayı dizilimi
- 7. Özyinelemeli kombinasyon üretimi
- Örnek Sorular
- Dersin Toparlaması

## 1. Oturumun yapısı

Bu kayıt Zoom üzerinden yapılan bir uygulama oturumudur. Oturum boyunca ekranda önce bir PDF sunumu (vize soruları ve çözüm şekilleri), sonra Dev-C++ (TDM-GCC 4.9.2) açıktır; kodlar canlı yazılıp çalıştırılır. İlk yarım saatte vize sınavının dört sorusu hızlıca çözülür: ilk ikisi şekil üzerinden, son ikisi kod yazılıp çalıştırılarak ve çağrıların elle açılımı gösterilerek. Ardından iki uygulama problemi ele alınır: sıralı olmayan bir dizide en uzun ardışık sayı dizilimini bulmak ve bir harf kümesinden tekrarlı ve tekrarsız kombinasyonları özyinelemeli olarak üretmek.

## 2. Vize 1. soru: parabolün üstündeki alan

Soru ekranda şöyledir (ekrandan, 00:05:00):

```text
Aşağıdaki sözde kod çalıştırıldığında say/N değeri N'in büyük değerleri için kaça yakınsar?
(NOT: rand(): 0-1 aralığında ondalıklı rasgele bir sayı üretir. x^2 nin integrali x^3/3 tür.)

oku(N);
say=0;
for i=1:N
   s1=rand();
   s2=rand();
   if (s1*s1<=s2)
      say=say+1;
   end
end
yaz(say/N)
```

Soru kodlanarak değil, şekil üzerinden çözüldü. $s_1$ ve $s_2$ 0 ile 1 arasında rastgele üretildiği için $(s_1, s_2)$ birim kare içinde rastgele bir noktadır. Bir doğruyu ya da eğriyi çizebilmek için koşul eşitlik olarak alınır: $s_2 = s_1^2$, yani bir parabol. Koşul `s2 >= s1*s1` biçiminde okunduğunda, parabolün üstünde kalan bölge (şekilde A ile gösterilen kırmızı alan) koşulu sağlayan noktaların bölgesidir.

Bu alanın bulunması için soruda verilen not kullanılır. Parabolün altında kalan B bölgesinin alanı:

$$B = \int_0^1 x^2\,dx = \left.\frac{x^3}{3}\right|_0^1 = \frac{1}{3}$$

Karenin tamamının alanı $A + B = 1$ olduğundan aranan alan $A = 1 - \frac{1}{3} = \frac{2}{3}$'tür. Nokta kareye düzgün dağıldığı için `say/N` oranı N büyüdükçe bu alana, yani $2/3$'e yakınsar.

> **Ek bilgi (derste anlatılmadı):** Bu yöntem Monte Carlo benzetimi olarak bilinir: rastgele noktaların bir bölgeye düşme oranı, bölgenin alanının toplam alana oranına yakınsar. Sonuç $10^6$ noktalık bir python benzetimiyle yaklaşık 0.667 bulunarak doğrulandı.

## 3. Vize 2. soru: iki koşulun kesişimi

İkinci soru birincisine benzer (ekrandan, 00:10:00):

```text
Aşağıdaki sözde kod çalıştırıldığında say/N değeri N'in büyük değerleri için kaça yakınsar?
(rand(): 0-1 aralığında ondalıklı rasgele bir sayı üretir.)

oku(N);
say=0;
for i=1:N
   s1=rand();
   s2=rand();
   if (s1>1-s2) && (s2<0.5)
       say=say+1;
   end
end
yaz(say/N)
```

Yine eşitlik alınarak $s_1 = 1 - s_2$ doğrusu çizilir; bu doğru karenin köşegenidir. İlk koşul `s1 > 1-s2` doğrunun üst tarafını seçer: şekilde siyahla işaretlenen üst üçgen. İkinci koşul `s2 < 0.5` karenin alt yarısını seçer. İki koşul birlikte sağlanmalıdır; çözüm kümesi kırmızıyla işaretlenen küçük üçgendir. Üçgenin köşesini bulmak için doğrunun denkleminde $s_2 = 0.5$ yerine konur: $s_1 = 1 - 0.5 = 0.5$. Böylece üçgenin köşeleri $(s_1, s_2) = (0.5,\ 0.5)$, $(1,\ 0)$ ve $(1,\ 0.5)$ olur. Dik kenarları 0.5 olan bu üçgenin alanı:

$$\frac{1}{2} \cdot 0.5 \cdot 0.5 = \frac{1}{8}$$

`say/N` değeri $1/8$'e yakınsar (python benzetimiyle yaklaşık 0.125).

**Soru:** Birinci koşulun grafiği nasıl oluşuyor, tekrar anlatılabilir mi? **Cevap:** `if` içinde iki koşul vardır. Birincisi `s1 > 1-s2`'dir; noktalar 0 ile 1 arasında olduğu için doğrunun bir tarafı taranır. Koşul "büyüktür" olduğu için koşulu sağlayan noktalar karenin doğru üstünde kalan kısmıdır. İkinci koşulda $s_2 < 0.5$ alınır, doğrunun denkleminde $s_2$ yerine 0.5 konunca kesişim noktası $s_1 = 0.5$ bulunur. Noktaların değerleri teker teker yerine konarak da kontrol edilebilir.

## 4. Vize 3. soru: bölme sayısını sayan özyinelemeli fonksiyon

Üçüncü soruda sözde kodla bir özyinelemeli fonksiyon verilmiştir: 82 sayısı 3'e bölünür, elde edilen değer yine 3'e bölünür ve bu böyle devam eder; ara sonuçlar yazdırılır. Soru C ile yazılıp çalıştırıldı (ekrandan, 00:25:00):

```c
int F3(int i, int j){
    if(i == 0){
        return 0;
    }
    else{
        printf("Ara Sonuc: %d %d  ", i, i/j);
        return F3(i/j, j) +1;
    }
}

int main(){
    int i = 82, j=3;
    int res = F3(i,j);
    printf("3. soru cevap: %d ", res);
}
```

> **Hocanın vurgusu:** Özyinelemeli bir fonksiyon tasarlamanız istendiğinde fonksiyonun mutlaka bir çıkış koşulu olmalıdır. Çıkış koşulu yoksa fonksiyon hiçbir zaman sonlanmaz. Lablarda ve sınavlarda özyinelemeli bir fonksiyon yazarken ilk düşünülmesi gereken şey çıkış koşulunun ne olacağıdır.

Program çalıştırıldığında ara sonuçları yazar ve kaç bölme yapıldığını 5 olarak döndürür. Çağrıların açılımı sunumda elle yazılmış bir şekille gösterildi (ekrandan, 00:15:00; 00:20:00). Tam sayı bölmesiyle adımlar şöyledir:

| Çağrı | Yazılan ara sonuç | Dönüş değeri |
| --- | --- | --- |
| `F3(82,3)+1` | 82, 27 | 4 + 1 = 5 |
| `F3(27,3)+1` | 27, 9 | 3 + 1 = 4 |
| `F3(9,3)+1` | 9, 3 | 2 + 1 = 3 |
| `F3(3,3)+1` | 3, 1 | 1 + 1 = 2 |
| `F3(1,3)+1` | 1, 0 | 0 + 1 = 1 |
| `F3(0,3)` | (yazmaz) | `i == 0` → 0 |

Fonksiyon önce aşağı doğru iner: her çağrı ara sonucu yazar, sonundaki `+1` işlemini henüz yapmadan bir sonraki çağrıyı bekler. `F3(0,3)` çağrısında `i == 0` olduğu için 0 döner ve artık geri izleme başlar: 0 + 1 = 1, 1 + 1 = 2, 2 + 1 = 3, 3 + 1 = 4, 4 + 1 = 5. Sonuç, sayının 0 olana kadar kaç kez 3'e bölündüğüdür.

**Soru:** Açılımda 27'den sonra 9 olması gerekmiyor mu? Şekilde 82, 27'den sonra doğrudan `F(3,3)` geliyor. **Cevap:** Evet, şekil hazırlanırken o satır yanlış yazılmış; `F(3,3)` yerine `F(9,3)` olmalı, arada 9 eksik. O haliyle cevap 4 çıkardı; doğru açılımla beş bölme olur ve cevap 5'tir. Yukarıdaki tablo düzeltilmiş açılımdır; program çıktısı da `82 27`, `27 9`, `9 3`, `3 1`, `1 0` ve 5'tir (`gcc -Wall` ile derlenip çalıştırıldı).

Hoca, özyinelemeli fonksiyonların mantığının ilk öğrenildiğinde karışık gelebileceğini ve yazarak, çağrıları kâğıtta açarak çalışmanın bunu oturtmaya yardım edeceğini söyledi.

## 5. Vize 4. soru: çağrıdan sonra yazdırma

Dördüncü soruda verilen sözde kodun çıktısı sorulur; bu da özyinelemeli bir fonksiyondur. C karşılığı şöyle yazıldı (ekrandan, 00:30:00):

```c
void F4(int n){
    int i;
    if(n==0){
        return;
    }
    F4(n-1);
    for(i=n; i>0; i--){
        printf("*");
    }
    printf("\n");
}
```

`main` içinde `F4(3)` çağrılır. Çıkış koşulu `n == 0`'dır; bu durumda fonksiyon bir değer döndürmeden `return` ile çıkar. Yazım sırasında programda küçük bir hata çıktı ve düzeltildi.

**Soru:** `return`'de bir şey döndürmemek mi hataya yol açıyor? **Cevap:** Hayır, fonksiyon `void` olduğu için `return` ile bir şey döndürmeye gerek yok; doğrudan çıkılır.

Çıktı:

```text
*
**
***
```

Açılım şöyledir: `F4(3)` hiçbir işlem yapmadan `F4(2)`'yi, o `F4(1)`'i, o da `F4(0)`'ı çağırır. `F4(0)` hemen döner. Geri dönüşte önce `F4(1)`'in kalan kısmı çalışır ve 1 yıldız yazılır, sonra `F4(2)` 2 yıldız, en son `F4(3)` 3 yıldız yazar. Yazdırma özyinelemeli çağrıdan sonra olduğu için en küçük n'den başlayarak yapılır. Kod `gcc -Wall` ile derlenip çalıştırıldı ve bu çıktıyı verdi.

> **Ek bilgi (derste anlatılmadı):** `printf` çağrısı `F4(n-1)` çağrısından önce yazılsaydı satırlar ters sırada (`***`, `**`, `*`) çıkardı. Özyinelemeli çağrıdan önce yapılan işler iniş sırasında, sonra yapılanlar geri dönüş sırasında çalışır.

## 6. En uzun ardışık sayı dizilimi

### 6.1 Problem

Bir dizi verilir; sayılar sıralı olmasa da birbirini 1 farkla izleyen sayılardan oluşan en uzun dizilim bulunup yazdırılmalıdır. Örnek dizi `{199, 198, 200, 1, 0, 2, 3}`'tür. Bu dizide 198-199-200 ardışık bir dizilimdir, ama 0-1-2-3 daha uzundur (4 eleman); bu yüzden çıktı `0 1 2 3` olmalıdır. İkinci örnek `{1, 2, 3, 4, 100, 200}`'dür; çıktı `1 2 3 4`'tür. Daha kısa ve daha uzun dizilimleri karşılaştırabilmek için o anki dizilimin uzunluğu ve şimdiye kadarki en büyük uzunluk ayrı ayrı tutulmalıdır.

### 6.2 Kaba kuvvet çözümü

İlk çözüm, soruyu görünce akla gelen kaba kuvvet (brute force) yaklaşımıdır. Fonksiyon dizinin adresini ve uzunluğunu alır (ekrandan, 00:35:00; 00:40:00; 00:45:00; 00:50:00):

```c
void Brute(int *Arr, int len){
    int i, j;
    int currNumber;
    int currSeq = 1;
    int Max = 0;
    int Start;

    for(i=0; i<len; i++){
        j=0;
        currSeq = 1;
        currNumber = Arr[i];
        while(j<len){
            if(Arr[j]-1 == currNumber){
                currNumber += 1;
                currSeq +=1;
                j=0;
            }
            else{
                j++;
            }
        }
        if(Max < currSeq ){
            Max = currSeq;
            Start = Arr[i];
        }
    }

    printf("Longest Sequence :");
    j=0;
    currNumber = Start;
    while(j<len){
        if(Arr[j] -1 == currNumber){
            printf("%d ", currNumber);
            currNumber +=1;
            currSeq +=1;
            j=0;
        }
        else{
            j++;
        }
    }
    printf("%d ", currNumber);
}

int main(){
    int Arr[7] = {199,198,200,1,0,2,3};
    int len = 7;
    Brute(Arr,len);
}
```

Değişkenlerin görevleri: `currNumber` o an karşılaştırılan (dizilimin son) sayısı, `currSeq` o anki dizilimin uzunluğu, `Max` en uzun dizilimin uzunluğu, `Start` en uzun dizilimin başlangıç sayısıdır.

Çalışma adım adım şöyledir. `i = 0` için `currNumber = 199`, `currSeq = 1`. `while` döngüsü diziyi baştan tarar:

- `j = 0`: `Arr[0] - 1 = 198`, 199'a eşit değil, `j` artar.
- `j = 1`: `Arr[1] - 1 = 197`, eşit değil, `j` artar.
- `j = 2`: `Arr[2] - 1 = 199`, eşit. `currNumber = 200`, `currSeq = 2`, `j = 0` yapılır ve dizi 201'i aramak için baştan taranır.
- Diğer elemanlarda eşitlik bulunmaz, `j` dizinin sonuna kadar gider ve `while` biter.

Bu başlangıç için uzunluk 2'dir; `Max < currSeq` olduğu için `Max = 2`, `Start = 199` olur. Diğer başlangıçlar için aynı işlem tekrarlanır, `Start` her daha uzun dizilim bulunduğunda değişir. En uzun dizilim 4 uzunluklu olduğu için sonunda `Max = 4`, `Start = 0` kalır. Yazdırma aşamasında `currNumber = Start` alınır ve aynı tarama tekrarlanarak bulunan her sayı yazılır; döngüden sonra son sayı da yazılır. Çıktı `Longest Sequence :0 1 2 3`'tür. Kod `gcc -Wall` ile derlenip iki örnek dizide çalıştırıldı: `0 1 2 3` ve `1 2 3 4`.

Hoca öğrencilere bu problemi başka nasıl çözeceklerini sordu.

**Soru:** (hocanın sorusu) Bu problemi başka nasıl çözerdiniz? **Cevap:** Bir öğrenci diziyi önce sıralayıp sonra kontrol edeceğini söyledi; beklenen cevap da buydu: sıralayıp karşılaştırma yapmak.

> **Hocanın vurgusu:** Kaba kuvvet çözümler her zaman ilk akla gelen çözümlerdir ve genellikle karmaşıklıkları yüksektir. Amaç her zaman optimum çözümü, daha düşük karmaşıklıklı algoritmayı bulmaktır. Bunu algoritma analizinde de göreceksiniz.

> **Ders sonrası not:** Derste kaba kuvvet çözümüne $O(n^2)$ denildi. Her eşleşmede tarama `j = 0`'dan yeniden başladığı için bir başlangıç için dizilim uzunluğu kadar tam tarama yapılabilir; ardışık sayılar dizide ters sırada durursa toplam iş en kötü durumda $O(n^3)$'e çıkabilir.

### 6.3 Sıralı dizide tek geçiş

Derste sıralama işlemi zaman kazanmak için yazılmadı; fonksiyona sıralanmış bir dizi (`{1,2,3,4,100,200}`) doğrudan verildi (ekrandan, 00:50:00; 00:55:00):

```c
void sorted(int *Arr, int len){
    int i;
    int Max = 0;
    int Start=0;
    int End;
    int currSeq=1;
    for (i=0;i<len-1;i++){
        if(Arr[i]+1 == Arr[i+1]){
            currSeq++;
        }
        else{
            if(currSeq>Max){
                End=i;
                Max = currSeq;
                currSeq = 1;
            }
        }
    }

    printf("Maximum Sequence is: ");
    for(i=0;i<Max;i++){
        printf("%d ",Arr[(End-Max)+i+1]);
    }
}
```

Dizi sıralı olduğunda ardışık sayılar yan yana durur; her eleman yalnız bir sonrakiyle karşılaştırılır. `Arr[i]+1 == Arr[i+1]` ise dizilim sürüyordur ve `currSeq` artar. Değilse dizilim bitmiştir; uzunluk `Max`'tan büyükse dizilimin bitiş indisi `End = i` ve `Max = currSeq` kaydedilir. En uzun dizilim `Arr[End-Max+1]`'den `Arr[End]`'e kadardır; yazdırma döngüsü bu aralığı `Arr[(End-Max)+i+1]` ile dolaşır. Örnekte `4` ile `100` arasında dizilim kırılır, o anda `End = 3`, `Max = 4` olur ve çıktı `1 2 3 4`'tür. İlk denemede `main` hâlâ kaba kuvvet fonksiyonunu çağırıyordu; çağrı `sorted` olarak değiştirilince aynı çıktı alındı. İki algoritma aynı sonucu verir; sıralı sürüm `while` döngüsünden kurtulduğu için daha az işlem yapar.

> **Ders sonrası not:** Bu `sorted` fonksiyonunda iki eksik var. (1) `currSeq = 1` yalnız `currSeq > Max` olduğunda yapılıyor; daha kısa bir dizilim bittiğinde sayaç sıfırlanmadığı için sonraki dizilimin uzunluğu fazla sayılıyor. `{1,2,3,5,6,8,9,10,20}` için çıktı `6 8 9 10` oluyor. (2) Döngüden sonra son dizilim `Max` ile karşılaştırılmıyor; en uzun dizilim dizinin sonundaysa bulunamıyor. `{1,2,5,6,7,8}` için çıktı `1 2` oluyor. Düzeltme: `else` dalında `currSeq = 1` her durumda yapılmalı ve döngüden sonra aynı `if (currSeq > Max)` karşılaştırması `End = len-1` ile bir kez daha yapılmalıdır. Bu durumlar ajan tarafından derlenip denendi. Ayrıca `Start` değişkeni kullanılmıyor.

**Soru:** Burada sıralama işlemi de var; diziyi sıralı kabul ediyoruz ama etmesek sıralamanın karmaşıklığı da eklenmez mi? **Cevap:** Evet, sıralama karmaşıklığı da vardır. Ama iyi bir sıralama algoritması kullanılırsa en iyi sıralama karmaşıklığı $n \log n$'dir. Sıralanmış dizi verildikten sonra fonksiyon tek bir `for` döngüsü içinde yalnız bir karşılaştırma yapar, yani dizinin boyutu kadar işlem. Toplam $n \log n + n$ gibi düşünülebilir; bu yine $n^2$'ye ulaşmaz. Sıralama $n^2$ karmaşıklıklı bir algoritmayla yapılırsa toplam da $n^2$ olur, ama daha iyi bir sıralama algoritması seçilebilir.

**Soru:** Fonksiyon tanımlarken işaretçi (pointer) ne zaman ve neden kullanılıyor? **Cevap:** Dizi fonksiyona verilirken işaretçi kullanılır; dizinin adresi verilir. Fonksiyon o dizi üzerinde işlem yapar.

## 7. Özyinelemeli kombinasyon üretimi

### 7.1 Problem ve ana fonksiyon

Üçüncü uygulama bir kombinasyon örneğidir: verilen harflerle oluşturulabilecek tekrarlı ve tekrarsız kombinasyonlar özyinelemeli fonksiyonlarla üretilir. `main` içinde 7 harflik bir küme, `k = 4` ve `n = 7` tanımlanır (ekrandan, 01:05:00):

```c
int main(){
    char set1[]={'a','b','c','d','e','f','g'};
    int k=4;
    int n=7;
    char Prefix[100]={""};
    printAllKLengthrec(set1,Prefix,n,k);
}
```

`n` kümedeki harf sayısı, `k` oluşturulacak kombinasyonların uzunluğudur; yani dörtlü kombinasyonlar istenir. `Prefix` başlangıçta boş bir dizgidir; o ana kadar oluşturulan kombinasyonu tutar, her adımda sonuna bir harf eklenir.

### 7.2 Karakter ekleme fonksiyonu

Bir dizginin sonuna tek karakter eklemek için kısa bir yardımcı fonksiyon yazıldı (ekrandan, 01:10:00):

```c
void String_concat(char *dest, char source){
    int First_len = strlen(dest);
    dest[First_len]=source;
    dest[First_len +1 ]= '\0';
}
```

`source` eklenecek harftir (örneğin ilk olarak `a`). Dizginin mevcut uzunluğundaki konuma harf yazılır, bir sonraki konuma dizgiyi sonlandıran karakter konur.

> **Ders sonrası not:** Derste bu fonksiyon için "en sonda bir boşluk karakteri ekliyor" denildi; `dest[First_len+1] = '\0'` satırı boşluk değil, dizgi sonu (null) karakterini ekler.

### 7.3 Tekrarlı kombinasyonlar

```c
void printAllKLengthrec(char set[], char *prefix, int n, int k){
    int i;
    char NewPrefix[100];
    if(k==0){
        printf("%s \n",prefix);
        return;
    }
    for (i=0; i<n; i++){
        strcpy(NewPrefix, prefix);
        String_concat(NewPrefix,set[i]);
        printAllKLengthrec(set,NewPrefix,n,k-1);
    }
}
```

(ekrandan, 01:10:00; 01:20:00) Çıkış koşulu `k == 0`'dır: istenen uzunluğa ulaşılmıştır, önek yazdırılır ve fonksiyon biter. Değilse döngüde her harf için önek `NewPrefix`'e kopyalanır, sonuna `set[i]` eklenir ve fonksiyon `k-1` ile kendini çağırır. İlk denemede `strcpy` yanlış yazıldığı için derleme hatası alındı ve düzeltildi.

Çıktı şöyle başlar (ekrandan, 01:15:00):

```text
aaaa
aaab
aaac
aaad
aaae
aaaf
aaag
aaba
aabb
aabc
...
```

Çağrıların açılımı şöyledir. İlk çağrıda önek boş, `n = 7`, `k = 4`'tür. Döngüde `i = 0` olduğu için `a` eklenir ve `k = 3` ile çağrılır. Yeni çağrıda döngü yine baştan (`i = 0`) başladığı için yine `a` eklenir: `aa`, `k = 2`. Aynı şekilde `aaa` (`k = 1`) ve `aaaa` (`k = 0`) oluşur. `n` hiç değişmez, hep 7'dir. `k = 0` olduğunda önek yazdırılır ve bu en son çağrı biter. Bir üst seviyedeki fonksiyon `i = 0`'ı denemiştir; şimdi `i = 1`'e geçer ve önekin sonuna `b` ekleyerek `aaab`'yi yazdırır. Ardından `aaac`, `aaad`, … `aaag`. Bu seviye bitince bir üst seviyeye çıkılır, orada `i = 1` ile `aab` öneki kurulur ve sonuna yine bütün harfler denenir: `aaba`, `aabb`, … Fonksiyon sürekli bir geri izleme uygular. Toplam çıktı $7^4 = 2401$ satırdır (ajan tarafından derlenip sayıldı).

> **Hocanın vurgusu:** Bu soruyu özellikle yazarak çalışın: hem bilgisayarda kendiniz yazın hem de kâğıda fonksiyonun nasıl çağrıldığını açın. Bitiş koşuluna bakmadan ne olabileceğini düşünün. Finalde de büyük ihtimalle özyinelemeli fonksiyonlarla karşılaşırsınız.

### 7.4 Tekrarsız kombinasyonlar

Tekrarsız sürümde aynı harfin tekrar eklenmemesi için bir değişken daha tutulur: en son eklenen harfin indisi. Bir harf eklendiyse bir sonraki seviyede ondan sonraki harflerden başlanır; böylece `aaaa` gibi kombinasyonlar oluşmaz (ekrandan, 01:20:00; 01:25:00):

```c
void printAllKLengthnorep(char set[], char *prefix, int n, int k, int LastAdded){
    int i;
    char NewPrefix[100];
    if(k==0){
        printf("%s \n",prefix);
        return;
    }
    for (i= LastAdded +1; i<n; i++){
        strcpy(NewPrefix, prefix);
        String_concat(NewPrefix,set[i]);
        printAllKLengthnorep(set,NewPrefix,n,k-1,i);
    }
}
```

`main` içinde çağrı `printAllKLengthnorep(set1,Prefix,n,k,-1);` biçimindedir. İlk çağrıda `LastAdded = -1` olduğu için döngü 0'dan başlar. Tek fark, döngünün `LastAdded + 1`'den başlaması ve çağrıya eklenen harfin indisi `i`'nin verilmesidir; çağırma ve yazdırma mantığı aynıdır. İlk çalıştırmada fonksiyon adında bir yazım hatası vardı ve düzeltildi.

Çıktı `abcd`, `abce`, `abcf`, `abcg`, … biçiminde ilerler. Açılımı şöyledir: `LastAdded = -1` iken `a` (indis 0) eklenir, `k` bir azalır. Sonraki çağrıda `LastAdded = 0` olduğu için döngü indis 1'den başlar ve `ab` olur. Sonra indis 2 ile `abc`, indis 3 ile `abcd` oluşur; `k = 0` olduğu için `abcd` yazdırılır. Geri dönüşte `abc` önekli seviyede döngü indis 4'e geçer ve `abce` yazılır, sonra `abcf`, `abcg`. Bu seviye bitince bir üst seviyeye (`ab` öneki) çıkılır, orada indis 3 ile `abd` kurulur ve `abde`, `abdf`, `abdg` gelir. Toplam $\binom{7}{4} = 35$ satır üretilir (ajan tarafından derlenip sayıldı).

> **Ders sonrası not:** Derste sözlü olarak `abcg`'den sonra "A, B, D, D"ye geçildiği söylendi; tekrarsız sürümde bir sonraki çıktı `abde`'dir.

Hoca bu süreci bir ağaç yapısına benzetti: kökte boş önek vardır ve her eklenen harfle dallanılır. En sondaki daldaki işlem bitince bir üst dala çıkılır, o dala bağlı diğer dallara bakılır; böyle geri izleme adımlarıyla en üstteki köke dönülür.

> **Ek bilgi (derste anlatılmadı):** Her çağrının kendi yerel `NewPrefix` dizisi vardır; bu yüzden bir dalda yapılan ekleme, üst seviyedeki öneki bozmaz ve geri dönüldüğünde önek eski haliyle kullanılabilir. İki fonksiyon derste gösterilen `main` ile `gcc -Wall` ile derlenip çalıştırıldı.

> **Hocanın vurgusu:** Kodu yazmak yetmez; kalem kâğıt alıp fonksiyonun nasıl çağrıldığını, geri izleme adımlarının nasıl uygulandığını izleyin. Gerekirse ara çıktılar ekleyin.

## Örnek Sorular

**Soru 1** (ekrandan, 00:05:00): Aşağıdaki sözde kod çalıştırıldığında `say/N` değeri N'in büyük değerleri için kaça yakınsar? (`rand()`: 0-1 aralığında ondalıklı rastgele sayı üretir; $x^2$'nin integrali $x^3/3$'tür.)

```text
say=0;
for i=1:N
   s1=rand(); s2=rand();
   if (s1*s1<=s2) say=say+1; end
end
yaz(say/N)
```

> **Çözüm:** Koşulu sağlayan bölge birim karede $s_2 = s_1^2$ parabolünün üstüdür. Parabolün altı $\int_0^1 x^2\,dx = 1/3$, üstü $1 - 1/3 = 2/3$. Cevap: $2/3$.

**Soru 2** (ekrandan, 00:10:00): Aynı yapıda, koşul `(s1>1-s2) && (s2<0.5)` iken `say/N` kaça yakınsar?

> **Çözüm:** $s_1 = 1 - s_2$ köşegeninin üstü ile alt yarının kesişimi, köşeleri $(0.5,0.5)$, $(1,0)$, $(1,0.5)$ olan üçgendir. Alan $\frac{1}{2}\cdot 0.5 \cdot 0.5 = 1/8$. Cevap: $1/8$.

**Soru 3** (ekrandan, 00:25:00; 00:20:00): `F3(i, j)` fonksiyonu `i == 0` ise 0 döndürüyor, değilse `i` ve `i/j`'yi yazıp `F3(i/j, j) + 1` döndürüyor. `F3(82, 3)` çağrısının çıktısı ve dönüş değeri nedir?

> **Çözüm:** Ara sonuçlar `82 27`, `27 9`, `9 3`, `3 1`, `1 0` yazılır; dönüş değeri 5'tir (beş bölme).

**Soru 4** (ekrandan, 00:30:00): `F4(n)`: `n == 0` ise döner; değilse `F4(n-1)` çağrılır, sonra `n` tane `*` ve satır sonu yazılır. `F4(3)` çıktısı nedir?

> **Çözüm:** Yazdırma çağrıdan sonra olduğu için çıktı üç satırdır: `*`, `**`, `***`.

**Soru 5** (derste sözlü, 00:47:40): Sıralı olmayan bir dizide en uzun ardışık sayı dizilimini bulmak için kaba kuvvetten başka nasıl bir çözüm yapılabilir?

> **Çözüm:** Dizi önce sıralanır, sonra tek geçişte komşu elemanlar karşılaştırılır (Bölüm 6.3). İyi bir sıralama algoritmasıyla toplam iş $O(n\log n + n)$ olur.

**Soru 6** (ekrandan, 01:05:00): `{'a','b','c','d','e','f','g'}` kümesinden 4 uzunluklu tekrarlı ve tekrarsız kombinasyonları özyinelemeli olarak üreten fonksiyonları yazın.

> **Çözüm:** Bölüm 7.3 ve 7.4'teki `printAllKLengthrec` ve `printAllKLengthnorep` fonksiyonları. Tekrarlı sürüm $7^4 = 2401$, tekrarsız sürüm $\binom{7}{4} = 35$ satır üretir.

## Dersin Toparlaması

Oturumda vize sorularıyla iki fikir pekiştirildi. Birincisi, birim karede rastgele noktalarla yapılan sayımın, koşulun belirlediği bölgenin alanına yakınsamasıdır; alan, doğru ya da eğri eşitlik olarak çizilip gerekirse integral alınarak bulunur. İkincisi özyinelemeli fonksiyonların çalışma biçimidir: çıkış koşuluna kadar iniş, sonra geri izleme ile dönüş. Özyinelemeli çağrıdan sonra yapılan işlemler (toplama ya da yazdırma) geri dönüş sırasında çalışır.

Uygulama problemlerinde aynı problem için önce kaba kuvvet, sonra sıralı dizi üzerinden daha düşük karmaşıklıklı bir çözüm yazıldı ve karmaşıklıklar karşılaştırıldı. Son olarak özyineleme ve geri izleme ile tekrarlı ve tekrarsız kombinasyonlar üretildi; tek fark, tekrarsız sürümde döngünün son eklenen indisin bir fazlasından başlamasıdır. Hoca, sonraki uygulamada da özyinelemeli fonksiyonlarla devam edileceğini belirtti.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
