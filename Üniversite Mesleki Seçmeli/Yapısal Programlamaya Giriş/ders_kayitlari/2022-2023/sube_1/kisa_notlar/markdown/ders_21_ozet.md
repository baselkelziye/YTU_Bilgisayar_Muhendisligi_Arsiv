# Ders 21 Çalışma Özeti

## Genel Konular

- Oturumun yapısı
  - Bu kayıt bir uygulama (problem çözümü) oturumudur. Önce vize sınavının dört sorusu çözülür, ardından iki uygulama problemi C ile Dev-C++ üzerinde yazılıp çalıştırılır: dizideki en uzun ardışık sayı dizilimi ve harf kümesinden özyinelemeli kombinasyon üretimi.
- Vize 1. soru: rastgele noktalarla alan (olasılık) hesabı
  - Sözde kod: `say=0; for i=1:N { s1=rand(); s2=rand(); if (s1*s1<=s2) say=say+1; } yaz(say/N)`; `rand()` 0-1 aralığında ondalıklı rastgele sayı üretir, not olarak $x^2$'nin integralinin $x^3/3$ olduğu verilmiştir (ekrandan, 00:05:00).
  - $(s_1, s_2)$ birim karede düzgün dağılmış bir noktadır. $s_2 = s_1^2$ eğrisi kareyi ikiye böler: eğrinin altındaki alan $B = \int_0^1 x^2\,dx = 1/3$, koşulu sağlayan üst bölge $A = 1 - 1/3 = 2/3$.
  - `say/N`, N büyüdükçe $2/3$'e yakınsar.
- Vize 2. soru: iki koşullu bölge
  - Koşul `(s1 > 1-s2) && (s2 < 0.5)` (ekrandan, 00:10:00).
  - $s_1 = 1 - s_2$ doğrusu karenin köşegenidir; ilk koşul köşegenin üst-sağ üçgenini, ikinci koşul alt yarıyı seçer. Kesişim, köşeleri $(0.5, 0.5)$, $(1, 0)$, $(1, 0.5)$ olan üçgendir; alanı $\frac{1}{2}\cdot 0.5 \cdot 0.5 = 1/8$.
  - `say/N` değeri $1/8$'e yakınsar.
- Vize 3. soru: bölme sayısını sayan özyinelemeli fonksiyon
  - `F3(i, j)`: `i == 0` ise 0 döndürür; değilse `i` ve `i/j` değerlerini yazar, `F3(i/j, j) + 1` döndürür (ekrandan, 00:25:00).
  - `F3(82, 3)` çağrısı ara sonuçları `82 27`, `27 9`, `9 3`, `3 1`, `1 0` sırasıyla yazar ve 5 döndürür (tam sayı bölmesi, beş bölme işlemi).
  - Geri dönüşte değerler toplanır: `F3(0,3)=0`, `F3(1,3)=1`, `F3(3,3)=2`, `F3(9,3)=3`, `F3(27,3)=4`, `F3(82,3)=5`.
- Vize 4. soru: önce çağrı, sonra yazdırma
  - `F4(n)`: `n == 0` ise döner; değilse önce `F4(n-1)` çağrılır, sonra `n` tane `*` ve satır sonu yazılır (ekrandan, 00:30:00).
  - `F4(3)` çıktısı: `*`, `**`, `***` (üç satır). Yazdırma, özyinelemeli çağrıdan sonra olduğu için en küçük n'den başlayarak geri dönüşte yapılır.
- En uzun ardışık sayı dizilimi (longest consecutive sequence)
  - Problem: sıralı olmayan bir dizide birbirini 1 farkla izleyen sayıların oluşturduğu en uzun dizilimi bulup yazdırmak. Örnekler: `{199,198,200,1,0,2,3}` → `0 1 2 3`; `{1,2,3,4,100,200}` → `1 2 3 4` (ekrandan, 00:35:00; 00:50:00).
  - Kaba kuvvet (brute force) çözümü `Brute(int *Arr, int len)`: her `Arr[i]` başlangıç kabul edilir; `while` ile dizi taranır, `Arr[j]-1 == currNumber` bulununca `currNumber` ve `currSeq` bir artırılır ve tarama `j=0`'dan yeniden başlar. `currSeq > Max` ise `Max` ve `Start` güncellenir; sonunda `Start`'tan başlayarak dizilim yazdırılır (ekrandan, 00:40:00; 00:45:00).
  - Sıralı dizi çözümü `sorted(int *Arr, int len)`: dizi sıralıysa tek döngüde komşular karşılaştırılır (`Arr[i]+1 == Arr[i+1]`), dizilim bitince uzunluk `Max` ile karşılaştırılır, bitiş indisi `End` tutulur; yazdırma `Arr[(End-Max)+i+1]` ile yapılır (ekrandan, 00:55:00).
  - Derste sıralama yazılmadı, sıralanmış dizi doğrudan verildi.
- Karmaşıklık karşılaştırması
  - Kaba kuvvet çözümü iç içe döngü içerir (derste $O(n^2)$ denildi). Sıralı çözümde sıralama $O(n \log n)$, tarama $O(n)$; toplam $O(n\log n + n)$, yine $n^2$'ye ulaşmaz.
  - En iyi karşılaştırmalı sıralama algoritmaları $O(n \log n)$ karmaşıklıktadır.
- Tekrarlı kombinasyon üretimi (özyinelemeli)
  - Küme `{'a','b','c','d','e','f','g'}`, `n=7`, `k=4`; başlangıç öneki boş dizgi (ekrandan, 01:05:00).
  - `String_concat(char *dest, char source)`: `First_len = strlen(dest)`; `dest[First_len] = source`; `dest[First_len+1] = '\0'` (ekrandan, 01:10:00).
  - `printAllKLengthrec(set, prefix, n, k)`: `k == 0` ise öneki yazar ve döner; değilse `i = 0..n-1` için öneki `NewPrefix`'e kopyalar (`strcpy`), sonuna `set[i]` ekler, `k-1` ile kendini çağırır (ekrandan, 01:10:00).
  - Çıktı `aaaa, aaab, aaac, …, aaag, aaba, aabb, …` biçiminde ilerler (ekrandan, 01:15:00); toplam $7^4 = 2401$ satır.
- Tekrarsız kombinasyon üretimi
  - `printAllKLengthnorep(set, prefix, n, k, LastAdded)`: döngü `i = LastAdded+1`'den başlar, çağrı `printAllKLengthnorep(set, NewPrefix, n, k-1, i)` biçimindedir; ilk çağrıda `LastAdded = -1` verilir (ekrandan, 01:20:00; 01:25:00).
  - Çıktı `abcd, abce, abcf, abcg, abde, …` biçimindedir; toplam $\binom{7}{4} = 35$ satır.
  - Geri izleme (backtracking) bir ağaç gibi düşünülür: en derindeki dal bitince bir üst dala çıkılır, oradaki diğer dallar denenir, sonunda köke dönülür.

## Hocanın Özellikle Vurguladığı Kısımlar

- Her özyinelemeli fonksiyonun çıkış koşulu olmalıdır
  - Çıkış koşulu olmayan özyinelemeli fonksiyon hiç sonlanmaz. Bir özyinelemeli fonksiyon yazarken ilk düşünülmesi gereken şey çıkış koşuludur.
- Özyinelemeli fonksiyonları kâğıt üzerinde açarak çalışmak
  - Çağrıların açılımını elle yazmak, gerekirse ara çıktılar eklemek mantığın oturmasını sağlar. Özellikle kombinasyon örneğinin çözümlere bakmadan yeniden yazılması önerildi.
- Kaba kuvvet ilk akla gelen çözümdür
  - Kaba kuvvet çözümler genellikle yüksek karmaşıklıklıdır; amaç her zaman daha düşük karmaşıklıklı, daha iyi algoritmayı bulmaktır.
- Diziyi fonksiyona işaretçiyle vermek
  - Fonksiyon parametresinde `int *Arr` kullanılması, dizinin adresinin verilmesi ve fonksiyonun bu dizi üzerinde işlem yapması içindir.

## Kısa Tekrar Notları

- Birim karede rastgele nokta deneyinde `say/N`, koşulu sağlayan bölgenin alanına yakınsar.
- $s_1^2 \le s_2$ → $2/3$; $(s_1 > 1-s_2) \wedge (s_2 < 0.5)$ → $1/8$.
- `F3(82,3)` = 5; ara sonuçlar 82 27, 27 9, 9 3, 3 1, 1 0.
- `F4(3)` → `*`, `**`, `***`; işlem çağrıdan sonra yapıldığı için yazdırma geri dönüşte olur.
- En uzun ardışık dizilim: kaba kuvvette her eleman başlangıç denenir; sıralı dizide tek geçiş yeterlidir.
- Tekrarlı kombinasyonda döngü her seviyede 0'dan başlar ($n^k$ sonuç); tekrarsızda son eklenen indisin bir fazlasından başlar ($\binom{n}{k}$ sonuç).
- `strcpy` ile önek kopyalanır, karakter eklendikten sonra `'\0'` ile dizgi sonlandırılır.

## Detaylı Açıklamalar

- **Rastgele noktalarla alan bulma.** İki `rand()` değeri birim karede bir nokta belirler. Nokta karede düzgün dağıldığı için bir koşulu sağlama olasılığı, koşulun belirlediği bölgenin alanına eşittir (karenin alanı 1). Birinci soruda eşitlik alınarak $s_2 = s_1^2$ parabolü çizilir; `if (s1*s1 <= s2)` parabolün üstündeki bölgeyi seçer. Parabolün altındaki alan verilen integral notundan $1/3$ bulunur, aranan alan $1 - 1/3 = 2/3$'tür. İkinci soruda $s_1 = 1 - s_2$ doğrusu çizilir, `s1 > 1-s2` doğrunun üstünü, `s2 < 0.5` alt yarıyı seçer. Kesişim üçgeninin köşesi $s_2 = 0.5$ doğrunun denkleminde yerine konarak $s_1 = 0.5$ bulunur; dik kenarları 0.5 olan üçgenin alanı $1/8$'dir. İki sonuç da python ile $10^6$ noktalık benzetimle doğrulandı (yaklaşık 0.667 ve 0.125).

- **F3 ve geri izleme.** `F3(82,3)` önce `82 27` yazıp `F3(27,3)+1`'i bekler; aynı şekilde `F3(9,3)`, `F3(3,3)`, `F3(1,3)` ve `F3(0,3)` çağrılır. `i == 0` olunca 0 döner ve bekleyen her çağrı aldığı değere 1 ekleyerek geri döner: 1, 2, 3, 4, 5. Fonksiyon, sayının 0 olana kadar kaç kez 3'e bölündüğünü sayar.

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

  Bu iki fonksiyon, derste gösterilen `main` ile (`F3(82,3)` ve `F4(3)` çağrıları) `gcc -Wall` ile derlenip çalıştırıldı; çıktı `Ara Sonuc: 82 27 … 1 0`, `5` ve üç satır yıldızdır.

- **En uzun ardışık dizilim, kaba kuvvet.** Her `i` için `currNumber = Arr[i]`, `currSeq = 1` alınır. `while (j < len)` döngüsünde `Arr[j]-1 == currNumber` ise bir sonraki sayı bulunmuştur: `currNumber` ve `currSeq` artırılır, `j = 0` yapılarak dizi baştan taranır; değilse `j++`. Döngü bitince `currSeq > Max` ise `Max = currSeq`, `Start = Arr[i]`. Örnekte `199` için `200` bulunur (uzunluk 2), sonunda en uzun dizilim `0`'dan başlayan 4 uzunluklu dizilimdir. Yazdırma aşamasında aynı tarama `Start`'tan başlayarak tekrarlanır ve her bulunan sayı yazılır. Derste yazılan kod iki örnek dizide `gcc -Wall` ile derlenip çalıştırıldı: `0 1 2 3` ve `1 2 3 4`.

- **Sıralı dizide tek geçiş.** Dizi sıralıysa ardışık sayılar yan yana durur. `for (i=0; i<len-1; i++)` içinde `Arr[i]+1 == Arr[i+1]` ise `currSeq++`; değilse dizilim bitmiştir ve `currSeq > Max` ise `End = i`, `Max = currSeq`, `currSeq = 1` yapılır. En uzun dizilim `Arr[End-Max+1] … Arr[End]` aralığıdır. `{1,2,3,4,100,200}` için çıktı `1 2 3 4`'tür.

> **Ders sonrası not:** Derste yazılan `sorted` fonksiyonunda iki eksik var. (1) `currSeq = 1` yalnız `currSeq > Max` olduğunda sıfırlanıyor; daha kısa bir dizilim bittiğinde sayaç sıfırlanmadığı için sonraki dizilimin uzunluğu yanlış artıyor (`{1,2,3,5,6,8,9,10,20}` için çıktı `6 8 9 10` oluyor). (2) Döngü bittikten sonra son dizilim `Max` ile karşılaştırılmıyor; en uzun dizilim dizinin sonundaysa bulunamıyor (`{1,2,5,6,7,8}` için çıktı `1 2`). Düzeltme: `else` dalında `currSeq = 1` her durumda yapılmalı ve döngüden sonra aynı karşılaştırma bir kez daha yapılmalıdır. Bu iki durum ajan tarafından derlenip denendi.

> **Ders sonrası not:** Derste kaba kuvvet çözümüne $O(n^2)$ denildi. Her eşleşmede tarama `j = 0`'dan yeniden başladığı için tek bir başlangıç için en kötü durumda dizilim uzunluğu kadar tam tarama yapılır; ardışık sayılar ters sırada dizilmişse toplam iş $O(n^3)$'e çıkabilir.

- **Kombinasyon üretimi ve geri izleme.** Tekrarlı sürümde ilk çağrı boş önekle yapılır; `i = 0` olduğu için önek `a` olur ve `k = 3` ile çağrılır, yine `i = 0` ile `aa`, `aaa`, `aaaa` oluşur. `k == 0` olunca önek yazılır ve dönülür; bir üst seviyede döngü `i = 1`'e geçer ve `aaab` yazılır. Bu seviye `aaag`'ye kadar biter, sonra bir üst seviyede `aab` öneki kurulur. Tekrarsız sürümde `LastAdded` başta -1'dir; `a` (indis 0) eklenince bir sonraki seviye indis 1'den başlar ve `ab`, `abc`, `abcd` oluşur. Ardından `abce`, `abcf`, `abcg`, sonra bir üst seviyeye çıkılıp `abde` gelir. Her çağrı kendi yerel `NewPrefix` dizisini kullandığı için bir dalda yapılan ekleme diğer dalları bozmaz. Her iki fonksiyon derste gösterilen `main` ile `gcc -Wall` ile derlenip çalıştırıldı: tekrarlı sürüm 2401, tekrarsız sürüm 35 satır üretir.

> **Ders sonrası not:** Derste `String_concat` için "en sonda bir boşluk karakteri ekliyor" denildi; koddaki `dest[First_len+1] = '\0'` satırı boşluk değil, dizgiyi sonlandıran null karakterini (`'\0'`) ekler. Ayrıca tekrarsız çıktıda `abcg`'den sonra `abde` gelir (derste sözlü olarak "A, B, D, D" denildi).

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
