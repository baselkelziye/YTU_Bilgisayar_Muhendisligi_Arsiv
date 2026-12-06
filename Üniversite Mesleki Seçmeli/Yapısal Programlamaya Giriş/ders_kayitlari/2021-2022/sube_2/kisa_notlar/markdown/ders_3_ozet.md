# Ders 3 Çalışma Özeti

## Genel Konular

- Swap (yer değiştirme) işlemi
  - Klasik yöntem: üçüncü bir geçici değişken (`temp`) kullanılır; iki değişkenin yer değiştirmesi 3 atama ister. Üç değişkenli döngüsel kaydırmada (x'e y, y'ye z, z'ye x) da tek bir `temp` yeterlidir: `temp=x; x=y; y=z; z=temp;`.
  - Atama, donanımda genellikle `move` benzeri bir kopyalama komutudur. Birçok işlemcide iki değeri tek komutta değiştiren bir exchange (xchg) komutu vardır, ama C'de bunu doğrudan veren bir operatör yoktur.
  - Geçici değişkensiz toplama/çıkarma yöntemi: `x=x+y; y=x-y; x=x-y;` (ekrandan, 00:20:00). Örnek: x=5, y=3 için önce x=8, sonra y=5, sonra x=3 olur.
  - Çarpma/bölme yöntemi: `x=x*y; y=x/y; x=x/y;`. Bir değişken sıfırsa bölme bozulur, büyük sayılarda taşma (overflow) olur.
  - XOR yöntemi: `x=x^y; y=x^y; x=x^y;`. Bit düzeyinde çalışır, taşma riski yoktur. Örnek: x=2 (0010), y=4 (0100) için x=0110 (6), y=0010 (2), x=0100 (4).
  - Değişkenden tasarruf edilirken işlem sayısı 3'ten 6'ya çıkar; yani bellekten kazanılır, zamandan kaybedilir (ekrandan, 00:30:00: "ne kazandık? Yer, ne kaybettik? zaman.").
  - Python'daki `x, y = y, x` çoklu atama biçimi C'de yoktur.
- Kayan noktalı sayılarda eşitlik karşılaştırması
  - `1.1 + 1.0 == 2.1` denemesinde ekrana 1 yazdı, ama `0.2 + 0.1 == 0.3` karşılaştırması yanlış çıktı (ekrandan, 00:15:00; gcc ile de doğrulandı).
  - Sebep: sayılar IEEE 754 biçiminde sınırlı bit ile tutulur; toplamın bit dizisi ile sabitin bit dizisi bir bit bile farklıysa eşitlik sağlanmaz. Bu yüzden toplama yöntemiyle double swap tam sonucu vermeyebilir.
- Derin ve sığ kopyalama
  - Derin kopyalamada (deep copy) değerin kendisi başka bir yere kopyalanır.
  - Sığ kopyalamada (shallow copy) değerler yerinde kalır; değişkenlerin gösterdiği adresler değiştirilir. Bu, değerleri taşımayan bir "sahte swap" gibi düşünülebilir.
- Pisagor üçlüleri problemi ve algoritma iyileştirme (ekrandan, 00:30:00)
  - Problem: $a+b+c=1000$, $a^2+b^2=c^2$, $a,b,c>0$ koşullarını sağlayan üçlüler nelerdir? Cevap: (200, 375, 425) ve (375, 200, 425).
  - 1. algoritma: a, b, c için 1'den 1000'e üç iç içe döngü; koşul $n^3$ kez (1 milyar) denetlenir, program gözle görülür şekilde yavaştır.
  - 2. algoritma: üçüncü döngü yerine `c=1000-a-b` hesaplanır; toplam koşulu kendiliğinden sağlanır, yalnız Pisagor koşulu denetlenir. Adım sayısı 1.000.000 olur.
  - 3. algoritma: iç döngü `b<=1000-a` ile sınırlanır; adım sayısı 499.500'e iner (ekrandan, 00:55:00).
  - Bir öğrencinin önerisiyle denenen `a<=500`, `b<=500-a` sınırları hiç üçlü bulamadı (ekrandan, 00:50:00), çünkü bu durumda $a+b \le 500$ ve $c \ge 500$ olur, oysa dik üçgende $c < a+b$ olmalıdır.
  - 4. algoritma (dizilere geçmeden önce denendi): `a<500`, `b` değeri `500-a`'dan `500`'e kadar gider. Bu kodun karesi incelenmedi. Altyazıdaki tarife göre kurulan sürüm gcc ile denendi: 124.750 adımda iki üçlüyü de buluyor.
- Döngülerin işlem sayısının toplam sembolüyle hesaplanması
  - Temel işlem (örneğin `if` denetimi ya da `t=t+1`) bir birim kabul edilir; iç içe döngüler iç içe toplam sembolüyle yazılır.
  - 3. algoritma için: $\sum_{a=1}^{n}\sum_{b=1}^{n-a}1=\sum_{a=1}^{n}(n-a)=n^2-\frac{n(n+1)}{2}=\frac{n^2-n}{2}$. $n=1000$ için 499.500 (ekrandan, 00:55:00).
- Sayı üçgeni problemi (ekrandan, 01:10:00)
  - Üçgen: 1 / 2 3 / 4 5 6 / 7 8 9 10 / 11 12 13 14 15 ... 1000. satırın son elemanı kaçtır? Cevap 500500.
  - İç içe döngüyle sayma $\sum_{i=1}^{n}\sum_{j=1}^{i}1=\frac{n(n+1)}{2}$ işlem ister (yaklaşık $n^2/2$).
  - Tek döngüyle `t=1; for(i=2;i<=N;i++) t=t+i;` yaklaşık $n$ işlem ister.
  - Kapalı formül $t=N(N+1)/2$ yalnız 3 işlemdir (ekrandan, 01:20:00).
- Diziler
  - Aynı türden çok sayıda veriyi tek adla saklayan indisli değişkenlerdir. C'de indis 0'dan başlar: `int d[100]` için indisler 0-99'dur.
  - Elemanlar bellekte bitişik durur; `int` 4 bayt ise ardışık elemanların adresleri 4'er artar (`%p` ile gösterildi; onaltılık sistemde 8'den sonra C, C'den sonra 10 gelir).
  - Yerel diziler yığın (stack) bölgesindedir; boyutu çalışma zamanında `scanf` ile alınan bir `n` ile verilmez (hocanın dersteki kuralı).
  - İlk değer verilmeyen dizide bellekteki çöp değerler görülür. `int dizi[MAX]={0};` tüm elemanları sıfırlar; `{1}` ilk elemanı 1, kalanları 0 yapar; `{1,2,3,4,5}` ilk beşini atar, kalanları 0 olur.
  - `static` ile sıfırlamaya gerek yoktur; `static` başka anlamları olan, yanlış kullanılırsa zarar verebilen bir anahtar sözcüktür.
- Diziyi tersine çevirme (ekrandan, 01:50:00 ve 02:10:00)
  - Yedek dizi kullanılırsa gereksiz bellek harcanır.
  - Yerinde ters çevirme: 0 ile N-1, 1 ile N-2, ..., i ile N-i-1 elemanları `tmp` ile yer değiştirilir. Döngü `MAX/2`'ye kadar gitmelidir; sonuna kadar giderse dizi iki kez ters çevrilip eski hâline döner.
  - Eleman sayısı tekse ortadaki eleman kendisiyle yer değiştirir; bu gereksiz bir işlemdir.
- Dizi palindrom mu? (ekrandan, 01:25:00)
  - A yöntemi: diziyi ters çevirip yedek diziye yazmak ve eleman eleman karşılaştırmak ($N$ kontrol, ek dizi).
  - B yöntemi: dizinin kendisi üzerinde baştan ve sondan karşılıklı kontrol ($\lfloor N/2 \rfloor$ kontrol, ek dizi yok). `while(dizi[i]==dizi[MAX-i-1] && i<MAX/2) i++;` döngüsünden sonra `i==MAX/2` ise dizi palindromdur.
  - Döngüye sınır koşulu konmazsa dizinin dışındaki çöp değerlere erişilir; bu başka bir sürecin alanına taşma riskidir.
- 6 ve 7 basamaklı palindrom sayılar (ekrandan, 01:25:00 ve 02:45:00)
  - 1. yol: 100000-999999 arası her sayının basamakları `%10` ve `/10` ile diziye alınıp palindrom kontrolü yapılır (900.000 sayı). 900 adet bulunur.
  - 2. yol: `i=100..999` için i yazılır, ardına i'nin basamakları ters sırayla yazılır (900 döngü).
  - 7 basamaklı için: i (100-999), ortaya `j=0..9`, ardına i'nin tersi; 9000 sayı.
- R basamaklı kaç palindrom sayı vardır? (ekrandan, 02:45:00)
  - Bu bir sayma (counting) problemidir, listeleme (listing) problemi değildir.
  - R=1 için 9, R=2 için 9, R=3 ve 4 için 90, R=5 ve 6 için 900, R=7 için 9000. Genel formül: $9\cdot 10^{\lfloor (R-1)/2 \rfloor}$.
  - Üs hesabı yarıya bölerek ($x^n = x^{n/2}\cdot x^{n/2}$) yaklaşık $\log_2 n$ adımda yapılabilir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Dersin mottosu iyi algoritmadır
  - Hem bellek kullanımı (gereksiz dizi açmamak) hem işlem karmaşıklığı (gereksiz döngüleri atmak) birlikte gözetilmelidir.
  - Sorunun kısıtlarına bakılmalıdır: yalnız son eleman ya da adet soruluyorsa döngüye bile gerek kalmayabilir.
- C'de kullanılmaması istenenler
  - Global değişken, `goto`, `continue` ve (`switch` dışında) `break` bu derste ve bölüm boyunca kullanılmamalıdır. Bunlar algoritmik düşünmeyi kısıtlar. Üçlü operatör (`?:`) kullanılabilir.
  - `#define` global değişken değildir; ön işlemcinin yaptığı metin yerine koymadır (substitution). `MAX=MAX+1` yazılırsa `5=5+1` olur ve "lvalue required as left operand of assignment" hatası alınır.
- Kodun anlaşılır yazılması
  - Kernighan Yasası (ekrandan, 02:20:00): "Hata ayıklamak, kodu ilk baştan yazmaktan iki kat zordur. Bu yüzden kodu olabildiğince zekice yazarsanız, tanım gereği onu ayıklayacak kadar zeki değilsinizdir."
  - Kod edebi bir metin değildir; en sade, yalın biçimde yazılmalıdır. Ekip çalışmasında başkasının kodunu anlayıp üzerine eklemek gerekir.
- Uç durumları denemek
  - Tek ve çift eleman sayılı diziler, palindrom olan ve olmayan girdiler denenmelidir. Yeniden kullanılan sayaçların (örneğin `i`) sıfırlanması unutulmamalıdır.
- Konular kartopu gibi birbirinin üzerine biner; düzenli pratik yapmak gerekir.

## Kısa Tekrar Notları

- Temp ile swap 3 atama; toplama, çarpma ve XOR ile temp'siz swap 6 işlem ister. Toplama ve çarpmada taşma riski, çarpmada sıfır riski vardır.
- Kayan noktalı sayılar `==` ile güvenilir biçimde karşılaştırılamaz (`0.2+0.1 != 0.3`).
- Pisagor üçlüsü: $n^3$ → `c=1000-a-b` ile $n^2$ → `b<=1000-a` ile $(n^2-n)/2$.
- Sayı üçgeninin n. satır son elemanı $n(n+1)/2$; 1000 için 500500.
- C dizileri 0'dan başlar, bitişiktir, `int` için adresler 4'er artar; `={0}` ile sıfırlanır.
- Yerinde ters çevirme: `i<MAX/2`, `dizi[i]` ile `dizi[MAX-i-1]` yer değiştirir.
- Palindrom kontrolü yarıya kadar karşılaştırma ile $\lfloor N/2 \rfloor$ adımda yapılır.
- 6 basamaklı palindrom sayısı 900'dür; R basamaklı palindrom sayısı $9\cdot 10^{\lfloor (R-1)/2 \rfloor}$.
- Sayma problemi ile listeleme problemi farklı çözümler gerektirir.

## Detaylı Açıklamalar

- Swap yöntemlerinin karşılaştırması
  - Toplama yönteminde x önce iki değerin toplamını tutar. `y=x-y` ile y'ye eski x geçer, `x=x-y` ile x'ten yeni y (eski x) çıkarılınca eski y kalır. Çarpma yönteminde aynı mantık çarpma ve bölmeyle kurulur. XOR'da aynı bitler 0, farklı bitler 1 verir; bir değere aynı değerle iki kez XOR uygulamak onu geri getirir.
  - Bir öğrenci XOR'un tek saat çevriminde yapılabildiği için daha hızlı olabileceğini söyledi. Hoca, algoritma düzeyinde toplama ve XOR'un tek işlem sayıldığını, mikro işlem düzeyindeki farkların ise ancak zamanlayıcıyla ölçülerek anlaşılabileceğini belirtti.
  - Değişken azaltmak gömülü sistemler ve kablosuz algılayıcı ağları gibi belleği kısıtlı ortamlarda anlamlı olabilir.
- Pisagor üçlüleri kodu (ekrandan, 00:45:00 ve 00:50:00)
  - 2. algoritmanın çekirdeği:

```c
sayac=t=0;
for(a=1;a<=1000;a++){
    for(b=1;b<=1000;b++){
        c=1000-a-b;
        sayac++;
        if(a*a+b*b==c*c){
            printf("%d %d %d\n",a,b,c);
            t=t+1;
        }
    }
}
printf("Alg-2 Adim Sayisi=%d, uclu Sayisi=%d\n",sayac,t);
```

  - 3. algoritmada iç döngü `for(b=1;b<=1000-a;b++)` olur. Dört sürüm de gcc ile çalıştırıldı: 1. ve 2. algoritma 2 üçlü bulur (2. algoritma 1.000.000 adım), 3. algoritma 499.500 adımda aynı 2 üçlüyü bulur; `a<=500, b<=500-a` sürümü 124.750 adımda hiç üçlü bulamaz.
  - Sayaç değişkeninin adı önce `c` konmuştu. Bir öğrenci bunun üçlüdeki `c` ile çakıştığını fark etti ve ad `sayac` yapıldı.
- Toplam sembolüyle analiz
  - Döngü birer birer artıyorsa terim sayısı "son terim − ilk terim + 1" ile bulunur. $\sum_{a=1}^{n}a=\frac{n(n+1)}{2}$ formülü bütün örneklerde kullanıldı.
  - Temel işlemin içindeki atama ve toplamayı ayrı ayrı saymak yerine bir birim kabul etmek hesabı sadeleştirir.
- Dizi örneği ve palindrom kontrolü (ekrandan, 01:35:00, 01:40:00, 02:15:00)
  - Kitaptaki kötü çözüm: `yedek_dizi[k]=dizi[i]` ile tersten kopyalanır (`i=MAX-1`'den 0'a, `k` 0'dan artar; `yedek_dizi[MAX-1-i]=dizi[i]` yazılarak `k`'ya gerek kalmaz). Sonra `while(dizi[i]==yedek_dizi[i]) i++;` ile karşılaştırılır; sınır olmadığı için dizinin dışına çıkılır. Doğrusu `i<MAX` koşulunu eklemektir.
  - Hocanın B yöntemi kodu:

```c
i=0;
while(dizi[i]==dizi[MAX-i-1] && i<MAX/2){
    i++;
}
if(i==(MAX/2)){
    printf("Palendrom");
}
else{
    printf("Palendrom degil");
}
```

  - Bu kod {1,2,3,2,1} ve {1,2,3,3,2,1} için "Palendrom", {1,2,3,4,5} için "Palendrom degil" verir (gcc ile denendi).
  - Bir öğrenci `i++`'yı koşulun içine taşımayı önerdi: `while(dizi[i]==dizi[MAX-i-1] && (i++)<MAX/2)`. Derste bunun da çalışacağı söylendi.
  - Ders sonrası not: Bu öneri gcc ile denendiğinde palindrom dizilerde de "Palendrom degil" verdi. Son karşılaştırmada `(i++)<MAX/2` yanlış çıksa bile `i` bir kez daha artar ve döngü `i==MAX/2+1` ile biter. Bu yüzden ardından gelen `i==MAX/2` kontrolü tutmaz. Hocanın bu konudaki uyarısı yerindedir: koşulun içine yan etkili ifade yazmak hata ayıklamayı zorlaştırır.
- 6 basamaklı palindrom kodu (ekrandan, 02:30:00 ve 02:35:00)
  - Basamaklar `basamaklar[j]=tmp%10; j--; tmp=tmp/10;` ile sondan başa doğru diziye yazılır. Ardından `while((j<N/2) && basamaklar[j]==basamaklar[N-j-1]) j++;` ile kontrol edilir. Burada sınır koşulu bilerek öne alındı.
  - Derste düzeltilen hatalar: `j=5` ataması her sayı için döngünün başında yapılmalıdır; üst sınır yanlışlıkla 7 basamaklı `9999999` yazılmıştı, `999999` olmalıdır.
  - Ders sonrası not: Üst sınır `i<999999` iken sayaç 899 çıktı. Bir öğrencinin fark ettiği gibi 999999 da palindrom olduğu için `i<=999999` ile doğru sonuç 900'dür (gcc ile doğrulandı; ekrandaki son kodda `i<=999999` yazıyor, ekrandan 02:35:00).
- R basamaklı palindrom sayma
  - İlk basamak 0 olamayacağı için 9 seçenek vardır. Ortaya kadar olan her serbest basamak için 10 seçenek vardır. Kalan basamaklar ilk yarının aynası olduğu için seçenek eklemez.
  - Tüm sayıları tek tek denemek yaklaşık $10^R$ işlem ister. Formülle yalnız üs hesabı gerekir ve bu üs hesabı yarıya bölme yöntemiyle logaritmik adımda yapılır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
