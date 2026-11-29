# Ders 14 Çalışma Özeti

## Genel Konular

- Uygulama oturumu: dizi soruları için akış diyagramı ve C kodu
  - Ders bir uygulama (problem çözümü) oturumudur. Dört dizi sorusu çözüldü; önce akış diyagramı çizildi, iki sorunun C kodu da yazılıp çalıştırıldı.
  - Akış diyagramları diagrams.net (draw.io) ile, C kodu Dev-C++ ile gösterildi (ekrandan, 00:50:00 ve 01:05:00).
- Soru 1: Her elemanı önceki ve sonraki elemanın çarpımıyla değiştirme
  - Örnek: `{2, 3, 4, 5, 6}` dizisinin son hali `{6, 8, 15, 24, 30}` olur (ekrandan, 00:35:00).
  - İlk elemanın öncesi olmadığı için kendisi ile sonraki çarpılır; son elemanın sonrası olmadığı için kendisi ile önceki çarpılır.
  - Eleman yerinde değiştirildiği için eski değer bir yardımcı değişkende (`prev`) saklanır; döngü içinde `curr` ile şimdiki değer tutulup sonra `prev`'e aktarılır.
  - Dizi boyutu 1 ise `A[2]` olmadığından işlemler `N > 1` koşuluyla korunur.
- Soru 2: Dizideki mükemmel sayıların adedini bulma
  - Mükemmel sayı, kendisi hariç pozitif tam bölenlerinin toplamına eşit olan sayıdır: $6 = 1+2+3$, $28 = 1+2+4+7+14$ (ekrandan, 01:20:00).
  - İç içe iki döngü kurulur: dış döngü (`i`) diziyi gezer, iç döngü (`j`) $1$'den $A[i]/2$'ye kadar bölenleri arar.
  - Her eleman için `toplam` dış döngünün başında sıfırlanır; `A[i] % j == 0` ise `toplam = toplam + j`; sonunda `toplam == A[i]` ise sayaç (`n_count`) bir artırılır.
- Soru 3: Diziyi ekstra dizi kullanmadan ters çevirme
  - `1-2-3-4` dizisi `4-3-2-1` olur.
  - Biri baştan (`pre`), biri sondan (`last`) gelen iki indis tutulur; `pre < last` olduğu sürece iki eleman değiş tokuş (swap) edilir, `pre` bir artırılır, `last` bir azaltılır.
  - Alternatif: tek döngüde `i` baştan, `j` sondan ilerletilebilir ya da döngü dizi boyutunun yarısı kadar döndürülebilir.
- Soru 4: Negatif ve pozitif elemanların ortalaması
  - Dört değişken sıfırla başlatılır: `n_counter`, `p_counter`, `n_sum`, `p_sum` (ekrandan, 02:00:00).
  - Döngüde `A[i] < 0` ise negatif sayaç ve toplam, değilse pozitif sayaç ve toplam güncellenir; döngüden sonra `n_avg = n_sum / n_counter`, `p_avg = p_sum / p_counter` hesaplanıp yazdırılır.
- C diline giriş ayrıntıları
  - `#include <stdio.h>`, `int main()`, `return 0`, değişken tanımlama, `printf`/`scanf`, `%d`, `&` (adres), `\n`, `i++`, `if`/`else`, `for`, `while`, yorum satırları, derleme hatası ve debug (breakpoint).

## Hocanın Özellikle Vurguladığı Kısımlar

- Akış diyagramında dizi indisi 1'den N'e, C'de 0'dan N-1'e gider
  - Akış diyagramını koda geçirirken bütün indisler bir kaydırılmalıdır: `A[1]` → `A[0]`, `A[N]` → `A[n-1]`.
- `A[N]` okumak bütün diziyi okumak demek değildir
  - Akış diyagramında `A[N]` yalnız bir elemanı (son elemanı) temsil eder. Dizinin tamamını okumak ve yazdırmak için döngü kurulur.
- Dizinin içeriği gerçekten değiştirilmeli
  - "Ekstra dizi kullanmadan" denen sorularda dizi üzerinde işlem yapılmalıdır; sonucu yalnız ekrana doğru sırada yazdırmak çözüm sayılmaz.
- C'de diziye derleme zamanında yer ayrılır
  - `int A[n]` yerine geçici olarak büyük sabit bir boyut verilir (`A[50]`), kullanıcıdan alınan `n` kadarı kullanılır. Çalışma zamanında bellek ayırma ileride görülecektir.
- Döngü değişkeni döngü içinde tanımlanmamalı
  - Kullanılan Dev-C++ ve derleyici ayarında `for(int i=0; ...)` hata verir; değişkenler fonksiyonun başında tanımlanır. Dosya `.c` uzantısıyla kaydedilmelidir.
- İç içe döngülerde farklı indis adları kullanılır
  - Ayrı (art arda) döngülerde aynı `i` yeniden başlatılabilir; iç içe döngülerde iç döngü dıştakinin değerini bozacağı için `j` gibi farklı bir ad gerekir.
- Akış diyagramı oklarına dikkat
  - Döngü dönüş oku döngü bloğunun doğru köşesine gelmeli; döngü ile `if` karıştırılmamalıdır.
- Önemli olan algoritma
  - Akış diyagramı kurulduktan sonra kod yazmak yalnız dilin sözdizimine (syntax) bağlıdır.

## Kısa Tekrar Notları

- Yerinde değiştirmede eski değeri kaybetmemek için yardımcı değişken (`prev`, `curr`, `temp`) kullan.
- Kenar durumlar: ilk ve son eleman ayrı işlenir; boyut 1 ise komşu yoktur.
- Bölen ararken $A[i]/2$'ye kadar gitmek yeter.
- Sayaç ve toplam değişkenleri doğru yerde sıfırlanır (her eleman için ayrı hesap gerekiyorsa döngünün başında).
- Ters çevirme: `while (pre < last)` içinde swap, `pre++`, `last--`.
- Ortalama hesabında sayaç sıfırsa sıfıra bölme olur; `if` ile kontrol edilebilir.
- `scanf` değişkenin adresine yazar (`&n`); `printf` değeri kullanır (`n`).
- `i++` → `i = i + 1`; `i--` → `i = i - 1`.
- Tek komutlu döngü/`if` için süslü parantez şart değildir, ama hep koymak hataları önler.
- Yorum: `//` satır sonuna kadar, `/* ... */` birden çok satır.

## Detaylı Açıklamalar

- Soru 1'in algoritması ve kodu
  - Akış diyagramında önce N okunur, `i <- 1 .. N` döngüsüyle `A[i]` okunur. `N > 1` kararı doğruysa `prev = A[1]`, `A[1] = A[1] * A[2]` yapılır; sonra `i <- 2 .. N-1` döngüsünde `curr = A[i]`, `A[i] = prev * A[i+1]`, `prev = curr` işlenir; döngüden sonra `A[N] = A[N] * prev` (ekrandan, 00:45:00 ve 00:50:00). Yanlışsa doğrudan yazdırmaya geçilir.
  - Örnekte `i = 2` iken `curr = 3`, `A[2] = 2 * 4 = 8`, `prev = 3` olur; böylece bir sonraki adımda eski değer kullanılabilir.
  - Derste yazılan C kodu (ekrandan, 01:05:00, 01:15:00, 01:35:00):

```c
#include<stdio.h>

int main(){
    int n, A[50]; //the size of the array, array
    int i;
    int prev, curr;

    printf("Lutfen dizi boyutunu giriniz:");
    scanf("%d", &n);

    printf("%d adet eleman giriniz", n);
    for(i=0;i<n;i++){
        printf("\n%d. elemani giriniz:", i+1);
        scanf("%d",&A[i]);
    }

    if(n>1){
        prev = A[0];
        A[0] = A[0] * A[1];

        for(i=1;i<n-1;i++){
            curr=A[i];
            A[i] = prev*A[i+1];
            prev = curr;
        }

        A[n-1] = A[n-1]*prev;
    }

    printf("\nSonuc:");

    for(i=0;i<n;i++){
        printf("%d\n", A[i]);
    }

    return 0;
}
```

  - Kod `gcc -Wall` ile uyarısız derlendi; `5` ve `2 3 4 5 6` girdisiyle `6 8 15 24 30` çıktısı alındı (ajan tarafından test edildi). Derste de aynı çıktı gösterildi.
  - Döngüden çıkınca değişkenlerin (`prev`, `i`) değerleri korunur; aynı fonksiyon içinde değerler silinmez.
- Soru 2'nin akış diyagramı
  - N ve dizi okunduktan sonra `n_count = 0`; `i <- 1 .. N` döngüsünde `toplam = 0`; `j <- 1 .. A[i]/2` döngüsünde `(A[i] % j) = 0` ise `toplam = toplam + j`; iç döngüden sonra `toplam = A[i]` ise `n_count = n_count + 1`; en sonda `n_count` yazdırılır (ekrandan, 01:25:00 ve 01:30:00).
  - 6 için iz: $j=1$ → toplam 1, $j=2$ → toplam 3, $j=3$ → toplam 6; $6/2 = 3$'te döngü biter, toplam sayıya eşit olduğu için sayaç artar.
  - `toplam` dış döngünün başında sıfırlanmazsa önceki elemanın toplamı üzerine eklenir ve sonuç yanlış olur.
- Soru 3'ün akış diyagramı ve kodu
  - Akış diyagramında `pre = 1`, `last = N` başlatılır (ekrandan, 01:40:00); C'de `pre = 0`, `last = n-1` olur. `while (pre < last)` içinde `temp = A[pre]; A[pre] = A[last]; A[last] = temp;` ardından `pre++; last--;`.
  - Tek boyutlu dizide indisler ortada eşitlenir, çift boyutluda birbirini geçer; her iki durumda da `pre < last` koşulu yanlış olur ve dizi ters çevrilmiş olur.
  - Derste kod çalıştırıldı: `1 2 3 4 5` girdisi `5 4 3 2 1` verdi (ekrandan, 01:50:00).
- Soru 4'ün akış diyagramı
  - `A[i] < 0` kararına göre ilgili sayaç ve toplam artırılır; döngü bitince iki ortalama hesaplanıp yazdırılır (ekrandan, 02:00:00). Sıfır değeri bu çözümde pozitif tarafa düşer; ayrı bir `if` ile ele alınabilir. Hiç negatif ya da pozitif eleman yoksa sayaç 0 kalır ve bölme hata verir; bu kontrol de eklenebilir.
- Debug (hata ayıklama)
  - Şüphelenilen satıra breakpoint konur, program debug modunda çalıştırılır; program orada durur, değişkenlerin o anki değerleri incelenir ve adım adım ilerlenir.
  - Tanımlanmamış bir değişken kullanılınca derleyici "undeclared" hatası verir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
