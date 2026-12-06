# Ders 3 Genişletilmiş Notu: Swap Yöntemleri, Algoritma İyileştirme ve Karmaşıklık, Diziler ve Palindrom Problemleri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Swap (Yer Değiştirme) İşlemi
- 2. Kayan Noktalı Sayılarda Eşitlik ve Taşma
- 3. Derin ve Sığ Kopyalama
- 4. Pisagor Üçlüleri: Algoritmayı Adım Adım İyileştirmek
- 5. Döngülerin İşlem Sayısını Toplam Sembolüyle Hesaplamak
- 6. Sayı Üçgeni Problemi
- 7. Dizilere Giriş
- 8. Dizinin Palindrom Olup Olmadığı: Kitaptaki Çözüm
- 9. C'de Kullanılmaması İstenen Yapılar ve define
- 10. Diziyi Yerinde Ters Çevirme
- 11. Palindrom Kontrolünün İyileştirilmesi
- 12. Kodun Anlaşılır Yazılması: Kernighan Yasası
- 13. 6 ve 7 Basamaklı Palindrom Sayılar
- 14. R Basamaklı Palindrom Sayıları Saymak
- Örnek Sorular
- Dersin Toparlaması

## 1. Swap (Yer Değiştirme) İşlemi

Ders, programlamada çok sık yapılan bir işlemle açıldı: bir şeyi bir şeyle, ya da birden fazla şeyi birden fazla şeyle yer değiştirmek, yani swap. Değişkenlerin içinde sayı olduğu kabul edildi.

### 1.1 Geçici değişkenle swap

x ve y'yi yer değiştirmenin bilinen yolu üçüncü bir değişken kullanmaktır. Bu değişkene genellikle `temp` denir. Değerlerden biri `temp`'e yedeklenir, diğeri onun yerine kopyalanır, sonra yedeklenen değer ikinci değişkene yazılır:

```c
temp = x;
x = y;
y = temp;
```

Hoca aynı fikri üç değişkene genişletti: x'e y'yi, y'ye z'yi, z'ye de x'i atamak istiyoruz ve hiçbir değer kaybolmamalı. Yine tek bir `temp` yeterlidir: `temp=x; x=y; y=z; z=temp;` (ekrandan, 00:10:00 civarında slayta x, y, t ve "XCHG" notları yazıldı).

### 1.2 Donanım açısından atama ve exchange

Bu işlemlerin hepsi atamayla yapılır. Atamanın donanımdaki karşılığı genellikle assembly düzeyinde bir `move` komutudur, yani bir bilgiyi bir yerden başka bir yere kopyalamak. İki değişkenin yer değiştirmesi için 3 atama yapılır. Oysa birçok işlemcinin komut kümesinde iki değeri tek seferde karşılıklı değiştiren bir exchange (xchg) komutu bulunur ve bu assembly düzeyinde daha hızlı bir yoldur. Bunu doğrudan programlama tarafına taşıyan bir operatör ya da fonksiyon C'de yoktur. C koduna assembly gömülerek yapılıp yapılamayacağı sorusuna hoca, bunun assembly dersinde görüleceğini söyledi.

### 1.3 Geçici değişken olmadan: toplama ve çıkarma

Hoca, `temp` kullanmadan swap yapmak için öneri istedi. Bir öğrenci farkı alıp eklemeyi önerdi, ama çıkarmayla başlayan denemeler toparlanamadı. Hoca toplamayla başlayan yolu adım adım kurdu (ekrandan, 00:20:00):

```c
x = x + y;
y = x - y;
x = x - y;
```

Sembolik düşünelim. İlk satırdan sonra x'in içinde $x+y$ vardır. İkinci satırda bundan y çıkarılınca eski x kalır ve bu değer y'ye yazılır. Üçüncü satırda x'in içinde hâlâ $x+y$ vardır, yeni y'de ise eski x vardır. Bunlar çıkarılınca eski y kalır ve x'e yazılır.

Derste kullanılan sayısal örnek: x = 5, y = 3.

- `x = x + y` → x = 8
- `y = x - y` → y = 8 − 3 = 5
- `x = x - y` → x = 8 − 5 = 3

Sonuçta x = 3, y = 5 olur (gcc ile doğrulandı).

**Soru:** Toplama yaptığımız için taşma (overflow) sorunu çıkmaz mı? **Cevap:** Çıkar. `int` için üst sınır $2^{31}-1$'dir. Toplam bu sınırı aşarsa sonuç bozulur. Bu yöntem ancak özel durumlarda kullanılabilir.

### 1.4 Çarpma ve bölme ile swap

Aynı mantık çarpma ve bölmeyle de kurulabilir (ekrandan, 00:20:00):

```c
x = x * y;
y = x / y;
x = x / y;
```

x önce $x\cdot y$'yi tutar. $x\cdot y / y$ ile y'ye eski x geçer. $x\cdot y / x$ ile x'e eski y geçer. Bu yöntemde hem taşma riski vardır hem de değişkenlerden biri sıfırsa bölme bozulur ve yanlış sonuç elde edilir.

Hoca burada bir muhasebe yaptı. Bir değişken azaltmak isterken 3 atamaya 3 matematiksel işlem eklendi; işlem sayısı 6'ya, yani iki katına çıktı. Slayttaki özet de bunu söylüyor (ekrandan, 00:30:00): "ne kazandık? Yer, ne kaybettik? zaman." Bir ek değişken, işlem sayısını epey aşağı çekebiliyor.

### 1.5 XOR ile swap

Üçüncü yol bit düzeyinde (bitwise) XOR işlemidir. XOR'da karşılıklı bitler aynıysa sonuç 0, farklıysa 1 olur.

```c
x = x ^ y;
y = x ^ y;
x = x ^ y;
```

Derste 4 bitle çözülen örnek: x = 2 (`0010`), y = 4 (`0100`).

- `x = x ^ y`: `0010` XOR `0100` = `0110` → x = 6. Bu örnekte sonuç toplama gibi göründü, ama XOR her zaman toplama vermez.
- `y = x ^ y`: `0110` XOR `0100` = `0010` → y = 2. Eski x, y'ye aktarıldı.
- `x = x ^ y`: `0110` XOR `0010` = `0100` → x = 4.

Sonuçta x = 4, y = 2 olur (gcc ile doğrulandı). Bu yöntemde taşma olmaz. Hoca, yöntemin başka sürümleri için GeeksforGeeks sayfasına bakılabileceğini söyledi ve kodunu öğrencilere bıraktı.

**Soru:** XOR daha performanslı değil mi, bit işlemleri tek saat çevriminde yapılabiliyor? **Cevap:** Algoritmik açıdan toplama-çıkarma devresi de XOR devresi de tek bir işlem, tek bir operatördür. Mikro işlem düzeyinde küçük zaman farkları olabilir. Bunu kesin söylemek için bir zamanlayıcıyla ölçmek gerekir.

### 1.6 Python'daki çoklu atama

Python gibi dillerde `x, y = y, x` yazılabilir; bu C'de yoktur. Burada virgül ve eşittir operatörleri birlikte kullanılır. Hoca, arka planda bunun büyük olasılıkla bir exchange işlemine dönüştüğünü tahmin ettiğini, ama nasıl uygulandığını bilmediğini belirtti. Benzer biçimde `x, y = y, x+5` yazılırsa x'e y'nin değeri, y'ye ise x'in eski değerinin 5 fazlası atanır. x = 3, y = 4 için sonuç x = 4, y = 8 olur.

**Soru:** Arka planda yine swap yapılmıyor mu, performansı artırıyor mu? **Cevap:** Exchange işlemini doğrudan yapan bir devre varsa, birkaç `move` yerine tek exchange yapmak mikro işlemci düzeyinde işi hızlandırır. Bellek açısından da gömülü sistemler ya da kablosuz algılayıcı ağları gibi kısıtlı ortamlarda bir değişken az kullanmak anlamlı olabilir.

## 2. Kayan Noktalı Sayılarda Eşitlik ve Taşma

Swap yöntemlerinin double değişkenlerle nasıl davranacağını görmek için hoca şu kodu çalıştırdı (ekrandan, 00:15:00):

```c
#include<stdio.h>

int main(){
    if(1.1 + 1.0 == 2.1){
        printf("1");
    }
    else{
        printf("2");
    }
}
```

Öğrenciler 2 görüleceğini tahmin etti, çünkü bu sayılar bit dizisi olarak sınırlı biçimde tutulur. Program 1 yazdı. Bir öğrencinin önerisiyle `0.2 + 0.1 == 0.3` denendiğinde sonuç 2 oldu, yani eşitlik sağlanmadı (iki sonuç da gcc ile doğrulandı).

Hoca bunu şöyle açıkladı. Ondalıklı sayılar IEEE 754 biçiminde birer 0-1 dizisi olarak tutulur. 0.2'nin ve 0.1'in kendi bit dizileri vardır ve toplandıklarında bir bit dizisi bulunur. 0.3 sabitinin kendi bit dizisi ise bundan farklı olabilir. Bir bit bile farklıysa eşitlik sağlanmaz. 1.1 + 1.0 örneğinde toplamın bitleri 2.1'in bitleriyle tesadüfen tam aynı çıkmıştır. Bu yüzden double değerler toplama yöntemiyle swap edilirse tam değere ulaşılamayabilir.

**Soru:** Double'da toplama bit düzeyinde (bitwise) mi yapılıyor? **Cevap:** Hayır. Bitwise işlem AND, OR, XOR gibi bit bit uygulanan işlemlerdir; double toplama normal bir aritmetik toplamadır. Her sayı sonuçta registerlarda 0 ve 1 olarak tutulur. Ama `int`'in standardı bellidir: tam kısım ve ondalık kısım ayrımı yoktur, bu yüzden bit düzeyinde toplarken bir sapma oluşmaz.

> **Ek bilgi (derste anlatılmadı):** 0.1 ve 0.2 gibi sayılar ikilik tabanda sonlu basamakla yazılamaz, devirli kesirlerdir; bu yüzden en yakın gösterilebilir değere yuvarlanarak saklanırlar. Kayan noktalı sayılar karşılaştırılırken genellikle `fabs(a-b) < epsilon` biçiminde bir tolerans kullanılır.

## 3. Derin ve Sığ Kopyalama

**Soru:** Swap işlemi değişkenlerin adres değerlerini mi değiştiriyor? **Cevap:** Hoca bunu iki kopyalama türüyle açıkladı. Derin kopyalamada (deep copy) değerler birebir kopyalanır: x'in sayısal değeri başka bir yere aynen yazılır. Biz de bu şekilde swap yapabiliriz. Diğer yolda kopyalama, değişkenin bellekte bulunduğu adres üzerinden yapılır. Örneğin x bir hücredeki 3'ü, y başka bir hücredeki 8'i gösteriyor olsun. Artık x'in y'nin hücresini, y'nin de x'in hücresini göstermesini sağlayabiliriz. Bu da bir swap'tır, ama değerler olduğu yerde kalır. Hoca buna sığ ya da "sahte swap" dedi ve bunun da `temp` ile ya da `temp`'siz yapılabileceğini belirtti.

> **Ders sonrası not:** Hoca terimleri "shadow galiba gölgeydi, öbürü de shallow" diye karıştırdı. Yerleşik terimler derin kopyalama (deep copy) ve sığ kopyalama (shallow copy) şeklindedir; "shadow copy" bu anlamda kullanılan bir terim değildir. Değerleri yerinde bırakıp yalnız işaretçilerin gösterdiği yerleri değiştirmek, büyük olasılıkla işaretçi swap'ı olarak anılan bir işlemdir.

## 4. Pisagor Üçlüleri: Algoritmayı Adım Adım İyileştirmek

### 4.1 Problem ve ilk algoritma

Ders PDF'indeki soru (ekrandan, 00:30:00): $a+b+c=1000$, $a^2+b^2=c^2$ ve $a,b,c>0$ ise a, b, c neler olabilir? Cevap olarak (200, 375, 425) ve (375, 200, 425) verilmiş.

İlk akla gelen çözüm, sözde kod (pseudocode) olarak üç iç içe döngüdür:

```text
t=0;
for i=1:1000
    for j=1:1000
        for k=1:1000
            if (i*i+j*j==k*k && i+j+k==1000)
                t=t+1;
            end
        end
    end
end
```

Değişkenler 1'den başlar çünkü sıfırdan büyük olmaları gerekir. 1000'e kadar gider çünkü toplam 1000'dir. Koşulu sağlayan her üçlüde sayaç artırılır. İstenirse üçlüler ekrana da yazdırılabilir.

Bir öğrenci problemin ne istediğini sordu. Hoca açıkladı: üç koşulu birlikte sağlayan a, b, c üçlüleri aranıyor. Toplamları 1000 olacak, ilk ikisinin kareleri toplamı üçüncünün karesine eşit olacak ve hepsi sıfırdan büyük olacak.

Hoca sordu: içteki toplama her zaman yapılır mı? Hayır, `if`'e göre yapılır. Peki `if` her zaman yapılır mı? Evet. Kaç kez? Üç iç içe döngü n'er kez döndüğü için $n^3$ kez. 1000 yerine kullanıcıdan alınan büyük bir n yazılırsa bu sayı çok büyür.

### 4.2 C kodu ve çalışma süresi

Kod C'de yazıldı (ekrandan, 00:35:00). Değişkenler sorudaki gibi `a, b, c` adlandırıldı, üçlü sayısı için bir sayaç `t` eklendi. Koşul `if(a*a+b*b==c*c && a+b+c==1000)` biçimindedir. Kare alma için ayrı bir fonksiyon bilinmediğinden çarpma kullanıldı. İşlem önceliği burada işi kolaylaştırır.

Program çalıştırıldığında sonucun hemen gelmediği görüldü, çünkü 1000 × 1000 × 1000 = 1 milyar deneme yapılıyordu. Ayrıca `return 0` yazılmadığı için programın dönüş değeri olarak anlamsız bir değer görüldü ve `return 0` eklendi.

**Soru:** Soru sayıları değil yalnız adetini istiyor, değil mi? **Cevap:** Sayıları da istediğini varsayarsak `printf` gerekir. Listesini tutacaksak bir dizide ya da başka bir veri yapısında saklamak gerekir. Yalnız adet soruluyorsa sayaç yeterlidir.

### 4.3 Üçüncü döngüyü kaldırmak

Öğrenciler üçüncü döngünün gereksiz olduğunu söyledi. a ve b bilindiğinde c, $c = 1000 - a - b$ ile doğrudan bulunabilir. Bu küçük matematiksel dönüşümle toplam koşulu kendiliğinden sağlanır ve yalnız Pisagor koşulu denetlenir. Hoca adım sayısını görmek için bir sayaç ekledi (ekrandan, 00:45:00):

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

Kodu yazarken iki hata öğrencilerin uyarısıyla düzeltildi. Sayaç önce `c` adıyla tanımlanmıştı ve üçlüdeki `c` ile çakışıyordu; adı `sayac` yapıldı. Ayrıca sayaçlar sıfırlanmadan önce yazdırılıyordu; satırların yeri değiştirildi.

Çalıştırınca bu sürüm gözle görülür biçimde çok daha hızlı sonuç verdi. Önceki sürüm 1 milyar kez dönerken bu sürüm 1 milyon kez döner ve aynı doğru sonucu verir. 1000 yerine n yazılırsa döngü $n^2$ kez döner.

### 4.4 İç döngüyü sınırlamak

Bir sonraki iyileştirme şudur: a büyüdükçe b'nin 1000'e kadar gitmesine gerek yoktur. Örneğin a = 1000 olduğunda b döngüsü hiç başlamamalıdır. Bu yüzden iç döngü `b<=1000-a` ile sınırlandı (ekrandan, 00:55:00):

```c
for(a=1;a<=1000;a++){
    for(b=1;b<=1000-a;b++){
        c=1000-a-b;
        sayac++;
        if(a*a+b*b==c*c){
            printf("%d %d %d\n",a,b,c);
            t=t+1;
        }
    }
}
```

Burada `1000-a` mı önce hesaplanır, karşılaştırma mı diye sorulabilir. Matematiksel işlemler karşılaştırma işlemlerinden önce yapılır. Bu sürümde adım sayısı yaklaşık yarıya, 499.500'e indi.

**Soru:** Hâlâ fazla işlem yapmıyor muyuz? c, a'dan da b'den de büyük olmalı. Örneğin a 500'ü geçince c ondan küçük kalıyor. **Cevap:** Doğru. Pisagor teoremine göre c hem a'dan hem b'den büyüktür ve buna göre ek kısıtlar yazılabilir. Hoca bunu denemek için iki sınırı da 500 yaptı: `a<=500`, `b<=500-a` (ekrandan, 00:50:00). Ancak bu sürüm hiç üçlü bulamadı. Hoca bunun için matematiksel bir çözüm üretmek gerektiğini söyledi. Hem doğruluk hem de daha az işlem önemliydi.

> **Ders sonrası not:** `b<=500-a` sınırı $a+b\le 500$ demektir; o zaman $c=1000-a-b\ge 500\ge a+b$ olur. Oysa dik üçgende hipotenüs her zaman diğer iki kenarın toplamından küçüktür ($c<a+b$). Bu yüzden bu aralıkta çözüm bulunamaz. gcc ile denendiğinde bu sürüm 124.750 adımda 0 üçlü buldu.

### 4.5 Dördüncü algoritma

Hoca daha sonra, dizilere geçmeden önce ara sırasında düşündüğü bir iyileştirmeyi gösterdi. a 500'den küçük tutulur (500 dahil değil). b ise `500-a`'dan başlayıp birer birer artarak 500'e kadar gider (500 dahil değil). c yine `1000-a-b` ile bulunur ve Pisagor koşulu denetlenir. Hoca bu sürümü kabaca şöyle değerlendirdi: dış döngü n/2, iç döngü n/2'nin belki yarısı kadar döner. Karmaşıklık yine $n^2$ mertebesindedir, ama $n^2$'den epey terim çıkarılmış olur.

<!-- BELİRSİZ: Dördüncü algoritmanın kodu incelenen karelerde görülmedi. Aşağıdaki çekirdek altyazıdaki tarife göre kuruldu. -->

```c
for(a=1;a<500;a++){
    for(b=500-a;b<500;b++){
        c=1000-a-b;
        sayac++;
        if(a*a+b*b==c*c){
            printf("%d %d %d\n",a,b,c);
            t=t+1;
        }
    }
}
```

Bu kurulum gcc ile denendi: 124.750 adımda iki üçlüyü de (200 375 425 ve 375 200 425) buluyor. Hoca daha iyi çözümlerin de bulunabileceğini, bunun için matematiği biraz daha zorlamak gerektiğini söyledi.

## 5. Döngülerin İşlem Sayısını Toplam Sembolüyle Hesaplamak

Hoca, verilen herhangi bir kodun nasıl analiz edileceğini 3. algoritma üzerinden gösterdi (ekrandan, 00:55:00). Analizde temel işlem sayısı hesaplanır. Temel işlem, her durumda kesinlikle yapılan işlemdir; burada `sayac++` ve `if` denetimidir. `if`'in içindeki `printf` ve `t=t+1` her zaman yapılmadığı için değerlendirmeye alınmaz. İçeride kaç toplama ya da çarpma olduğuyla ilgilenilmez; temel işlem bir birim kabul edilir.

Bir birimlik işlemin kaç kez tekrarlandığı toplam sembolüyle yazılır. Sınırlar döngünün sınırlarıdır. 1000 yerine genel n kullanılarak:

$$\sum_{a=1}^{n}\sum_{b=1}^{n-a}1$$

İç toplamın terim sayısı $(n-a)-1+1=n-a$'dır. Terim sayısı "son terim − ilk terim, bölü artış miktarı, artı bir" ile bulunur. Böylece:

$$\sum_{a=1}^{n}(n-a)=\sum_{a=1}^{n}n-\sum_{a=1}^{n}a=n^2-\frac{n(n+1)}{2}$$

Payda eşitlenince:

$$\frac{2n^2-n^2-n}{2}=\frac{n^2-n}{2}$$

$n=1000$ için $\frac{1.000.000-1000}{2}=\frac{999.000}{2}=499.500$ bulunur. Bu, programın ekrana yazdığı adım sayısıyla aynıdır (python ve gcc ile doğrulandı). Hoca hesap sırasında önce "991" dedi, sonra 999 bin olarak düzeltti.

Hoca, büyük O gösterimine (Big-O) ileride geleceklerini belirtti. Bu gösterimde bu algoritma da $n^2$ mertebesindedir: dış döngü n, iç döngü ortalamada n/2 kez döner. Toplam sembolünün kullanılma sebebi, döngü değişkeninin birer birer arttığı varsayımıdır; işlem sayısı birer birer artan terimlerin toplamı kadardır.

## 6. Sayı Üçgeni Problemi

### 6.1 Problem

Ders PDF'indeki ikinci soru (ekrandan, 01:10:00): aşağıdaki üçgenin 1000. satırının son elemanı kaçtır? Cevap 500500.

```text
        1
       2 3
      4 5 6
     7 8 9 10
   11 12 13 14 15
       ...
```

Slaytta yardımcı sorular da var: "Her satırda kaç eleman var? Kaç satır var? N=1000".

Bir öğrenci Gauss toplamını kullanmayı önerdi. Satırların son elemanları 1, 3, 6, 10, ... şeklindedir. Birinci satırın son elemanı 1, ikincininki 1+2, üçüncününki 1+2+3'tür. Yani n. satırın son elemanı doğrudan $\frac{n(n+1)}{2}$'dir. 1000. satır için $\frac{1000\cdot 1001}{2}=500500$.

### 6.2 İç içe döngüyle çözüm

Önce soruyu doğrudan takip eden çözüm yazıldı. Her satırda, bulunulan satır numarası kadar eleman vardır. Birinci satırda 1, ikincide 2, üçüncüde 3 eleman. Bunlar sayılırsa son eleman bulunur (ekrandan, 01:15:00):

```c
int i , j, t=0;
for(i=1;i<=1000;i++){
    for(j=1;j<=i;j++){
        t = t+1;
    }
}
```

Derste önce `i<5` ile denendi ve sonuç 10 çıktı. Hoca, 5. satırı da dahil etmek için `<=` gerektiğini belirtti; o zaman sonuç 15 olur. 1000 için sonuç 500500'dür (gcc ile doğrulandı).

Analiz: $\sum_{i=1}^{1000}\sum_{j=1}^{i}1=\sum_{i=1}^{1000}i=\frac{1000\cdot 1001}{2}=500500$. Genel olarak $\frac{n(n+1)}{2}$ işlem, yani yaklaşık $n^2$ mertebesi. Hoca, `t=t+1`'in içindeki atama ve toplamanın neden iki değil bir birim sayıldığını açıkladı: iki yazılırsa sonuç ikiye bölme gibi işlerle karışır; bir birim varsaymak hesabı sadeleştirir. Hoca ayrıca karmaşıklık hesabıyla bulunan sonucun burada tesadüfen aynı formüle çıktığını, bu ikisinin farklı şeyler olduğunu vurguladı.

### 6.3 Tek döngüyle ve kapalı formülle çözüm

İkinci yol, her satırda son elemana o satırın numarasını eklemektir. İlk satırın son elemanı 1'dir, ikinci satırdan başlanır (ekrandan, 01:20:00):

```c
t = 1;
for(i=2; i<=N; i++){
    t = t + i;
}
```

Üçüncü satır için: t = 1, i = 2 eklenince 3, i = 3 eklenince 6 olur. Dördüncü satırda 10 olur. Yani $1+2+3+\dots+N$ hesaplanır. Bu döngü $N-2+1=N-1$ kez döner, yaklaşık n işlem. Üçüncü yol kapalı formüldür: `t=N*(N+1)/2`. Bir çarpma, bir toplama ve bir bölme; yani 3 işlem (slaytta "3 işlem" diye işaretli, ekrandan 01:20:00).

> **Hocanın vurgusu:** Sorunun kısıtlarına bakın. Soru "son satırdaki bütün elemanları yazdırın" olsaydı belki $n^2$'lik çözüme gitmek gerekirdi. Ama soru yalnız n. satırın son elemanını soruyor; bu durumda döngüye bile gerek kalmadan 3 işlemle çözülür. Matematik, $n^2$'den sabit işleme inmeyi sağlar.

Hoca, sayısal analiz gibi derslerde görülen birçok yöntemin de birbiri üzerinde yapılan bu tür küçük matematiksel dönüşümlerle iyileştirme sağladığını söyledi.

## 7. Dizilere Giriş

### 7.1 Dizi neden gerekir, bellekte nasıl durur?

Bazen üzerinde çalışılan verilerin saklanması gerekir. Örneğin sayı üçgeninde "son satırın elemanlarını yazdır" denseydi bu gerekirdi. 100 elemanı saklamak için 100 ayrı değişken tanımlamak mantıksız ve zordur. Bunun yerine dillerin sunduğu soyut bir veri yapısı olan indisli değişkenler, yani diziler kullanılır.

`int d[100]` tanımında köşeli paranteze boyut yazılır. C'de ve birçok dilde diziler 0'dan başlar ve 99'a kadar gider; böylece 100 eleman saklanır (ekrandan, 01:25:00).

**Soru:** Diziler bellekte nasıl yerleşir? **Cevap (öğrenci):** Art arda. Hoca bunu bir bellek şemasıyla anlattı: elemanlar bitişiktir. İki ardışık eleman arasındaki fark, veri türünün boyutu kadardır; `int` genelde 4 bayttır. 0. eleman yukarıdan ya da aşağıdan başlayabilir, bu önemli değildir, ama elemanlar bitişiktir.

Hoca ayrıca şunları söyledi:

- Bu şekilde tanımlanan diziler belleğin yığın (stack) bölgesindedir.
- C'de boyut yerine, önce `scanf` ile kullanıcıdan alınan bir `n` yazılmaz. Bu iş başka bir yolla yapılacak ve ayrıca konuşulacak.
- Çok boyutlu diziler (matrisler) için ikinci, üçüncü indisler eklenir; ileride görülecek.
- C'de bir dizinin elemanları aynı türden olmak zorundadır.

> **Ders sonrası not:** C99 standardı değişken uzunluklu dizilere (VLA, `int d[n];`) izin verir. Hocanın kuralı büyük olasılıkla dersin kullandığı standarda ve dinamik bellek konusuna hazırlık amaçlıdır. Derste boyutu çalışma zamanında belirlenen diziler için dinamik bellek yönetimi ayrıca işlenecek.

### 7.2 Çöp değerler ve ilk değer atama

Hoca bir dizi tanımlayıp elemanlarını yazdırdı (ekrandan, 01:30:00):

```c
#include <stdio.h>
#define MAX 10
int main(){
    int dizi[MAX]={};
    int i=0;
    for(i=0;i<MAX;i++){
        printf("%d \n",dizi[i]);
    }
}
```

Hoca, diziyi 1'den başlatıp boyutu 11 yapmak isteyen yeni başlayan öğrencilere sıfırdan başlamaya alışmaları gerektiğini söyledi. Dizi elemanlarını gezmek için bir sayaç değişkeni gerekir. Diziye rastgele (doğrudan) erişim de vardır: 5. elemana `dizi[4]` ile ulaşılır. Ama bütün elemanlar geziliyorsa n elemanlı dizi için n kez girilir.

İlk değer verilmeden yazdırıldığında ekranda bellekteki çöp değerler görüldü. Bu C'ye özgü bir durumdur. C bellekte yer ayırır, ama orayı temizlemez. Orayı temizlemek ve istediğin gibi kullanmak senin sorumluluğundur.

Sıfırlamak için ilk değer atama (initialization) kullanılır:

- `int dizi[MAX]={1,2,3,4,5};` ilk beş elemanı atar, kalanlar 0 olur.
- `int dizi[MAX]={0};` bütün elemanları sıfırlar; tek tek `0,0,0,...` yazmaya gerek yoktur.
- `int dizi[MAX]={1};` ilk elemanı 1, kalanları 0 yapar.

Bunun için bir döngü kurmaya da gerek yoktur; derleyici bu işi arka planda yapar. İnternette görülen, diziyi `static` yazarak sıfırlama yolu hakkında hoca şunu söyledi: `static` diziyi sıfırlar, ama başka kullanımları da vardır. "Bıçak gibi bir şeydir, yanlış kullanırsan sana zarar verir." Bu derste diziyi sıfırlamak için `={0}` yeterlidir.

### 7.3 Adresler

Elemanların adresleri `%p` ile yazdırıldı: `printf("%p -- %d \n",&dizi[i], dizi[i]);` (ekrandan, 01:40:00). Adreslerin 4'er arttığı görüldü; bu da o bilgisayarda `int`'in 4 bayt olduğunu gösterir.

**Soru:** Adres neden 8'den C'ye geçiyor, 12'ye geçmesi gerekmez mi? **Cevap:** Adresler onaltılık (hexadecimal) sistemde yazılır. 8'in 4 fazlası 12'dir ve onaltılık sistemde 12'nin sembolü C'dir. C'ye 4 eklenince onluk sistemde 16 olur; bu da onaltılık sistemde `10`'dur. Yani birler basamağı 0 olur, bir üst basamak 1 artar.

## 8. Dizinin Palindrom Olup Olmadığı: Kitaptaki Çözüm

Hoca, öğrencilerin önceki dönemde önerilen Türkçe bir kitapta gördüğü bir algoritmayı "bir kitapta olabilecek en kötü çözümlerden biri" diye tanıttı. Soru şudur: dizinin tersi kendisine eşit mi, yani dizi başından ve sonundan okunduğunda aynı mı (palindrom)?

Kitaptaki çözüm önce bir yedek dizi açar. Dizinin elemanlarını sondan başlayarak yedek diziye kopyalar (ekrandan, 01:35:00):

```c
int dizi[MAX]={1,2,3,4,5};
int yedek_dizi[MAX];
int i=0;
int k=0;

for(i=MAX-1;i>=0;i--){
    yedek_dizi[k]=dizi[i];
    k++;
}
```

Son eleman `MAX-1` indisindedir; döngü 0'a kadar birer azalarak gelir. Yedek dizide 0'dan başlayan ayrı bir indis (`k`) gerekir. Bir öğrenci `k` yerine `MAX-i-1` kullanmayı önerdi: `yedek_dizi[MAX-1-i]=dizi[i]` yazılırsa `k`'ya gerek kalmaz.

İki dizi adresleriyle yazdırıldığında, `MAX` 10 olduğu için yedek dizinin 0, 0, 0, 0, 0, 5, 4, 3, 2, 1 olduğu ve iki dizinin bellekte farklı bölgelerde, aralarında belli bir boşlukla durduğu görüldü.

Karşılaştırma için `for` yerine `while` daha uygundur, çünkü döngünün ne zaman biteceği belli değildir. Kitaptaki çözüm `for` ile sonuna kadar gidiyordu. İlk deneme (ekrandan, 01:40:00):

```c
i=0;
while(dizi[i]==yedek_dizi[i]){
    i++;
    printf("\n%d",i);
}
```

Önce dizi palindrom olmadığı için döngüye hiç girilmedi. Dizi palindrom yapıldığında bu kez başka bir sorun görüldü.

**Soru:** Dizinin elemanları bittikten sonra bellekteki çöp değerlere bakmıyor mu? **Cevap:** Evet, dizinin sonundan sonraki elemanlara da baktı. İşletim sistemi bu erişime bu kez izin verdi, çünkü o bölge büyük olasılıkla programın kendi serbest alanındaydı. Her zaman bu şekilde hatasız çalışmaz. Dizinin dışına çıkmak başka bir sürecin alanına erişme ihtimali doğurur. Bu yüzden döngüye `i<MAX` sınırı eklenmelidir. Döngüden çıkılmışsa ya `MAX`'a ulaşılmıştır ya da arada bir fark bulunmuştur. `i==MAX` ise bütün elemanlar eşittir ve dizi palindromdur, değilse palindrom değildir.

Bu çözümde gereksiz bir dizi ve n karşılaştırma vardır. Gerek yoktur, çünkü dizinin kendisine baştan ve sondan iki işaretçiyle bakılabilir. İlk ve son eşitse bir içeridekilere geçilir; eşit değilse dizi zaten palindrom değildir.

## 9. C'de Kullanılmaması İstenen Yapılar ve define

**Soru:** C'deki üçlü (ternary) operatörü kullanabilir miyiz, örneğin `printf`'in içinde "palindrom / palindrom değil" diye? **Cevap:** Evet, kullanılabilir; tek satırda yazılır. Hoca bunu tavsiye de etti.

> **Hocanın vurgusu:** Bu derste ve bölüm boyunca global değişken, `goto`, `continue` ve (`switch` dışında) `break` kullanılmaz.

Global değişkenler için hoca JavaScript'ten bir örnek verdi. JavaScript'in ilk sürümlerinde değişkenler global tanımlanabiliyordu. Bu büyük sorunlar çıkardığı için sonradan `let` anahtar sözcüğü getirildi. Bir global değişken tanımlamak küçük görünür, ama ileride çok büyük sıkıntılar çıkarır. `continue`, `goto` ve `break` ise algoritma geliştirmeyi ve düşünmeyi kısıtlar.

**Soru:** `#define` ile tanımlanan `MAX` global değişken değil mi? **Cevap:** Değildir. `#define` bir metin yerine koymadır (substitution). Derlemeden önce ön işlemci `MAX`'ı nerede görürse yerine karşılığını yazar. Bu yüzden `MAX=MAX+1` yazılırsa `5=5+1` gibi bir ifade oluşur. Sayısal bir değere atama yapılamayacağı için "lvalue required as left operand of assignment" hatası alınır (ekrandan, 01:50:00 karesinde bu hata mesajı görülüyor). Global bir değişken olsaydı böyle bir atama yapılabilirdi. Buna karşılık `MAX/2` yazmak sorun değildir, çünkü atama yoktur.

## 10. Diziyi Yerinde Ters Çevirme

### 10.1 Yaklaşım

Diziyi ters çevirmek için ek dizi kullanılırsa n işlem yapılır, ama gereksiz bellek harcanır. Dizinin eski hâline ihtiyaç yoksa yeni bir dizi açmadan bu iş yapılabilir. Hoca indislerdeki düzeni gösterdi: 0 ile $n-1$, 1 ile $n-2$, 2 ile $n-3$, genel olarak i ile $n-i-1$ yer değiştirir. Bunun için yalnız bir `temp` değişkeni yeterlidir; ikinci bir indis değişkenine (j) gerek yoktur.

Slayttaki (1 tabanlı) gösterim de aynı düzeni verir (ekrandan, 01:25:00):

```text
for i=1: floor(N/2)
    t=A(i);
    A(i)=A(N-i+1);
    A(N-i+1)=t;
end
```

### 10.2 Kod ve ilk hata

Kod yazılırken önce döngü sonuna kadar götürüldü (ekrandan, 01:50:00, kodun yazım anı):

```c
for(i=0;i<N;i++){
    tmp = dizi[i];
    dizi[i] = dizi[N-i-1];
    ...
}
```

`-1`'in neden olduğu sorusuna bir öğrenci cevap verdi: dizi sıfırdan başladığı için son indis boyuttan bir küçüktür. Burada N yerine `MAX` kullanıldı. Dizi {1,2,3,4,5} iken çalıştırıldığında, ekrana "önce" ve "sonra" aynı dizi, yani 1 2 3 4 5 yazdı.

**Soru (hocadan):** Neden böyle oldu? **Cevap:** Döngü sonuna kadar gidince dizinin yarısında ters çevrilmiş olan elemanlar ikinci yarıda yeniden yer değiştirir; dizi iki kez ters çevrilip eski hâline döner. Çözüm, döngüyü `MAX/2`'ye kadar çalıştırmaktır.

Düzeltilmiş kod gcc ile denendi:

```c
#include <stdio.h>
#define MAX 6
int main(){
    int dizi[MAX]={1,2,3,4,5,6};
    int i, tmp;
    printf("\nBefore\n");
    for(i=0;i<MAX;i++) printf("%d ",dizi[i]);
    for(i=0;i<MAX/2;i++){
        tmp = dizi[i];
        dizi[i] = dizi[MAX-i-1];
        dizi[MAX-i-1] = tmp;
    }
    printf("\nAfter\n");
    for(i=0;i<MAX;i++) printf("%d ",dizi[i]);
    printf("\n");
    return 0;
}
```

Çıktı: önce `1 2 3 4 5 6`, sonra `6 5 4 3 2 1`. Hoca kodu hem tek (5) hem çift (6) eleman sayısıyla denedi; ikisinde de çalıştı. `MAX` 6 yapılıp ilk değer listesine 6 yazılmasaydı, ilk değer atandığı için kalan eleman 0 olurdu.

### 10.3 İşlem sayısı

Hoca döngü gövdesindeki işlemleri tek tek saydı: karşılaştırma, atamalar, dizi erişimleri ve indis hesapları; yaklaşık 11 işlem. Ama bunların hepsi bir birim işlem kabul edilir. Böylece n elemanlı dizide yaklaşık $n/2$ işlemle ters çevirme tamamlanır.

### 10.4 Tek eleman sayısında ortadaki eleman

Aradan sonra hoca bir noktaya dikkat çekti. 6 elemanlı dizide üç çift değişir ve algoritma biter. 5 elemanlı dizide `MAX/2` tam sayı bölmesiyle 2'dir. Döngü 1. ile 5. ve 2. ile 4. elemanları değiştirir (1 tabanlı sayımla). Bu kodda `i<MAX/2` olduğu için ortadaki eleman döngüye girmez. Ancak döngü sınırı ortadaki elemanı da kapsasaydı, o eleman `dizi[i]` ile `dizi[MAX-i-1]` aynı indis olduğu için kendisiyle yer değiştirirdi. Hoca bunu, bir elemanın gereksiz yere olduğu yerde kendisiyle yer değiştirmesi olarak tanımladı. Bunu sıralama algoritmalarındaki kararlılık (stable) özelliğine bağladı: Wikipedia'daki sıralama algoritmaları tablosunda seçmeli sıralamanın (selection sort) kararlı olmadığı yazar, ve bu swap yapan bir algoritmadır. Ek bellek kullanılırsa kararlı hâle getirilebilir.

<!-- BELİRSİZ: Hoca 5 elemanlı örnekte kendi kendine yer değiştirmenin hangi i değerinde olduğunu anlatırken "dizinin ikinci elemanı" dedi; ekranda gösterilen kodda döngü sınırı i<MAX/2 olduğu için ortadaki elemana ulaşılmaz. Hocanın anlattığı durum büyük olasılıkla döngü sınırının ortayı kapsadığı bir sürüm içindir. -->

> **Ders sonrası not:** Hoca kararsızlığı bir elemanın kendisiyle yer değiştirmesine bağladı. Doğrusu şudur: bir elemanın kendisiyle yer değiştirmesi gereksiz bir işlemdir ama sırayı bozmaz. Seçmeli sıralamayı kararsız yapan, uzak mesafeli swap'ların eşit anahtarlı elemanların göreli sırasını değiştirebilmesidir. Örneğin (2a, 2b, 1) dizisinde ilk adımda 2a ile 1 yer değiştirir ve 2a, 2b'nin arkasına düşer.

## 11. Palindrom Kontrolünün İyileştirilmesi

### 11.1 Dizi ve string

Hoca slayttaki iki yöntemi karşılaştırdı (ekrandan, 01:25:00):

- A yöntemi: dizinin tersini çevirip yeni bir diziye ata, aynı mı diye kontrol et (N kontrol).
- B yöntemi: kendi üzerinde kontrol ($\lfloor N/2 \rfloor$ kontrol).

Dizi integer dizisi de olsa string de olsa yöntem aynıdır. String aslında bir karakter dizisidir; tek farkı, sonuna geldiğimizi göstermek için derleyicinin otomatik olarak sonlandırıcı karakter `\0` eklemesidir. Örneğin `char kelime[10] = "...";` biçiminde atama yapılabilir ve elemanlara yine `kelime[0]`, `kelime[1]`, ... diye erişilir; en son eleman `\0` olur. Stringler ayrıca konuşulacak.

### 11.2 Yarıya kadar karşılaştırma

B yönteminde yedek diziye gerek yoktur. Diziyi ters çevirmedeki düzen kullanılır, ama swap yerine karşılaştırma yapılır: 0 ile $n-1$, 1 ile $n-2$, ... Bir adımda eşitlik bozulursa devam edilmez. Ne zaman biteceği belli olmadığı için `while` döngüsü kullanılır: ya dizinin ortasına gelinir ya da arada bir yerde işlem biter (ekrandan, 02:15:00):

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

Döngü iki şekilde biter. Ya `MAX/2`'ye gelmeden bir yerde eşitlik bozulur, ya da sona kadar bakılır ve hiçbir fark bulunmaz. İkinci durumda `i==MAX/2` olur.

İlk çalıştırmada {1,2,3,2,1} için "Palendrom değil" çıktı. Bir öğrenci sebebini buldu: diziyi yazdırmak için kullanılan `for` döngüsü `i`'yi `MAX`'a kadar götürmüştü ve `while`'dan önce `i=0` yapılmamıştı. Düzeltildikten sonra {1,2,3,2,1} ve {1,2,3,3,2,1} için "Palendrom", eleman değiştirilmiş diziler için "Palendrom değil" sonucu alındı (gcc ile de doğrulandı).

> **Hocanın vurgusu:** Ödev teslim ederken bu tarz uç örnekleri denemeniz gerekir: tek ve çift eleman sayısı, palindrom olan ve olmayan diziler.

İşlem karmaşıklığı: diziyi yazdırmak algoritmanın parçası değildir. Kontrol eden kısım `while` ve `if`'tir. En fazla $n/2$ karşılaştırma ve bir birimlik `if` vardır: $n/2+1$, kabaca $n/2$, yani n mertebesi.

### 11.3 Artırmayı koşulun içine taşımak

**Soru:** `while`'ın içine yazmadan, ikinci şartta `i++` yapsak da aynısı olmaz mı? Hoca ekranda koşulu `while(dizi[i]==dizi[MAX-i-1] && (i++)<MAX/2)` biçimine getirdi (ekrandan, 02:15:00). Gövdedeki `i++`'nın da silinmesi gerektiğini söyledi. Ardından son artırma mı yoksa karşılaştırma mı önce yapılır sorusunu tartıştılar. Öğrenci, son artırmada (post increment) karşılaştırmaya artırılmadan önceki değerin girdiğini söyledi. Hoca üç elemanlı bir örnek üzerinde düşünüp "Sıkıntı yok" dedi.

> **Ders sonrası not:** Bu sürüm (gövde boş, `i++` koşulda) gcc ile denendiğinde {1,2,3,2,1} ve {1,2,3,3,2,1} için de "Palendrom degil" verdi. Sebep: bütün karşılaştırmalar eşit olduğunda son turda `(i++)<MAX/2` yanlış çıkar, ama `i` yine de bir artar ve döngü `i==MAX/2+1` ile biter. Bu yüzden sonraki `if(i==(MAX/2))` tutmaz. Kontrol `if(i>MAX/2)` olarak değiştirilmeli ya da artırma gövdede bırakılmalıdır. Hoca bu sürümü derste çalıştırmadı.

Hoca bu tartışmanın ardından hata ayıklamaya (debug) değindi. Bir satıra kesme noktası (breakpoint) konup kod oraya kadar çalıştırılabilir. İfade "add watch" ile izlenebilir. Ama `i++` ile `MAX/2` karşılaştırmasının birlikte yazıldığı bir koşulu izlemek zordur. Toptan bakıldığında yalnız doğru/yanlış sonucu görülür; hangi alt adımın önce yapıldığı görünmez. Operatör önceliği tablosu akılda değilse iş daha da karışır. Anlaşılır ve yanlış yoruma yer bırakmayacak biçimde yazmak daha doğrudur.

## 12. Kodun Anlaşılır Yazılması: Kernighan Yasası

Hoca bu noktayı bir işletim sistemleri slaytındaki meşhur bir sözle destekledi (ekrandan, 02:20:00):

> Kernighan's Law: "Debugging is twice as hard as writing the code in the first place. Therefore, if you write the code as cleverly as possible, you are, by definition, not smart enough to debug it."

Türkçesi: Hata ayıklamak, kodu ilk baştan yazmaktan iki kat zordur. Bu yüzden kodu olabildiğince zekice yazarsanız, tanım gereği onu ayıklayacak kadar zeki değilsinizdir.

Aynı slaytta hata ayıklamanın tanımı da var. Hata ayıklama, hataları ya da "bug"ları bulup düzeltmektir. İşletim sistemi hata bilgisi içeren günlük dosyaları (log) üretir. Uygulama çökerse sürecin belleğini yakalayan bir "core dump" dosyası, işletim sistemi çökerse çekirdek belleğini içeren bir "crash dump" dosyası oluşabilir.

Hoca şunu vurguladı: ister akademik metin ister yazılım olsun, ifadeler en öz ve yalın biçimde yazılmalıdır. Edebi bir eserde ya da şiirde edebiyat konuşturulur, ama kod yazmak böyle değildir. Bir öğrenci de kodu kısaltmanın bazen kolay göründüğünü, ama anlaşılmasını zorlaştırabildiğini ekledi. Ekip çalışmasında önemli olan, başkasının yazdığı kodu anlayıp üzerine bir şey koyabilmek ya da onu analiz edebilmektir. Anlaşılmayan bir kod işe yaramaz hâle gelir.

## 13. 6 ve 7 Basamaklı Palindrom Sayılar

### 13.1 Problem ve öneriler

Soru: 6 basamaklı palindrom sayıları ekrana yazdırın. Burada sayıları saymak değil, yazdırmak isteniyor. Hoca önce yaklaşım istedi:

- Bir öğrenci ilk 3 basamağı üretip terslerini sona koymayı önerdi.
- Bir başka öğrenci mod alarak birinci ve son basamağı karşılaştırmayı önerdi. Hoca bunun, verilen bir sayının palindrom olup olmadığını kontrol etmek olduğunu; burada ise sayıların üretilmesi istendiğini belirtti.

Slayttaki yollar (ekrandan, 01:25:00):

- 1. Yol: 100000-999999 arası `for` ile A yöntemiyle (900000·6) ya da B yöntemiyle (900000·3) kontrol.
- 2. Yol: i = 100-999 için `for` ile i'yi yaz, ardına i'nin tersini yaz (900·6).

### 13.2 Birinci yol: her sayıyı denemek

Hoca bu yolun kötü bir çözüm olduğunu göstermek için kodladı. Bazı kitaplarda, özellikle Türkçe kitaplarda, bu tür kötü çözümlerin sık görüldüğünü söyledi. Her sayı için basamaklar bir diziye alınır, sonra dizinin palindrom olup olmadığı kontrol edilir. Sayı bozulmasın diye `tmp`'ye kopyalanır. Basamaklar `%10` ile alınıp sondan başa doğru diziye yazılır, sayı `/10` ile küçültülür (ekrandan, 02:30:00 ve 02:35:00):

```c
#include <stdio.h>
int main(){
    int basamaklar[6];
    int N=6;
    int i;
    int tmp;
    int j;
    int sayac=0;
    for(i=100000;i<=999999;i++){
        j=5;
        tmp = i;
        while(tmp>0){
            basamaklar[j] = tmp%10;
            j--;
            tmp = tmp/10;
        }
        j=0;
        while((j<N/2) && basamaklar[j]==basamaklar[N-j-1]){
            j++ ;
        }
        if(j>=N/2){
            printf("%d palendrom sayidir\n",i);
            sayac++;
        }
    }
    printf("palendrom sayisi=%d\n",sayac);
    return 0;
}
```

<!-- BELİRSİZ: if bloğunun içi ve son printf satırı karelerde görünmüyor; altyazıdaki anlatıma göre yazıldı. -->

Hoca burada sınır koşulunu bilerek öne aldı (`j<N/2` önce). `while` önce koşulu denetler, koşul doğruysa gövdeye girer. Artırma koşulun içine yazılırsa 0. basamağa bakılmadan 1. basamağa geçilebilir.

Kod yazılırken şu hatalar düzeltildi:

- Eksik noktalı virgüller ve fazla parantezler derleyici hatalarıyla bulundu.
- `j=5` ataması döngünün dışındaydı; her sayı için yeniden yapılmalıdır. Atama döngünün başına alındı.
- Çıktıda 9'la başlayıp 11'le biten gibi yanlış sonuçlar görüldü. Bir öğrenci üst sınıra fazladan bir 9 yazıldığını fark etti: `9999999` (7 basamak) yazılmıştı (ekrandan, 02:30:00). Sınır `999999` yapıldı.

Sayıları saymak için palindrom bulunan yerde, yani `if`'in içinde `sayac++` yapıldı ve sonuç döngünün dışında yazdırıldı. Sonuç 899 çıktı. Hoca sonucun internetten doğrulanabileceğini söyledi.

**Soru:** Sayaç 899 çıktı, ama hesapladığımda 900 çıkması gerekiyor gibi. Acaba 999999 dahil mi olmalı? **Cevap:** Hoca, sınırın dahil olmadığını söyledi ve kontrol edeceklerini belirtti. Son ekranda döngü `i<=999999` olarak görülüyor (ekrandan, 02:35:00).

> **Ders sonrası not:** 999999 de palindrom olduğu için `i<999999` sınırıyla 899, `i<=999999` sınırıyla 900 bulunur. gcc ile denenen yukarıdaki kod 900 verdi. Doğru sayı 900'dür; ikinci yolun çıktısı da bunu doğruladı.

Bu yolda 900.000 sayının her biri için basamaklar ayrılır ve kontrol edilir. Çok fazla işlem yapılır. Hoca bunun daha azıyla yapılıp yapılamayacağını sordu.

### 13.3 İkinci yol: ilk yarıyı üretip aynalamak

**Öneri (öğrenci):** Son 3 rakam ilk 3'ün tersi olduğu için 100 ile 999 arasında dönmek yeter. **Cevap:** Doğru. 100 alınır, basamakları ayrılır, ters sırayla yan yana yazılır: 100 ve 001, yani 100001. Bu bir palindromdur.

Kod ilk koda dayanarak yazıldı (ekrandan, 02:40:00 civarında `b1, b2, b3` değişkenleri görülüyor):

```c
for(i=100;i<=999;i++){
    tmp = i;
    b1 = tmp%10;
    tmp = tmp/10;
    b2 = tmp%10;
    tmp = tmp/10;
    b3 = tmp;
    printf("%d%d%d%d\n", i, b1, b2, b3);
}
```

<!-- BELİRSİZ: Bu döngünün tam metni karelerde görülmedi; altyazıdaki adımlara göre yazıldı ve gcc ile denendi. -->

`b1` birler, `b2` onlar, `b3` yüzler basamağıdır. i'nin hemen ardına `b1 b2 b3` yazılınca sayının tersi eklenmiş olur. Çıktı 100001'den 999999'a kadar 900 sayıdır. Sayılar bir diziye kaydedilmek istenseydi, i 1000 ile çarpılıp basamaklar basamak değerleriyle eklenerek sayısal değer kurulabilirdi. Bu yolda yalnız 900 kez dönülür.

### 13.4 7 basamaklı palindromlar

Aynı benzetmeyle: i yine 100'den 999'a gider. Ortaya tek bir rakam gelir ve bu rakam 0'dan 9'a kadar 10 farklı değer alabilir. Sonra i'nin tersi yazılır (slayt: "for j=0:9 — i'yi yaz, j'yi yaz, i'nin tersini yaz", ekrandan 02:45:00). Her bir i için 10 farklı palindrom üretilir. 900 × 10 = 9000 kez dönülür ve 9000 sayı bulunur (gcc ile doğrulandı; örnek: 123, 4 ve 321'den 1234321).

```c
for(i=100;i<=999;i++){
    /* b1, b2, b3 yukaridaki gibi bulunur */
    for(j=0;j<=9;j++){
        printf("%d%d%d%d%d\n", i, j, b1, b2, b3);
    }
}
```

> **Hocanın vurgusu:** Sorular hep bir önceki gördüğümüz şeyin üzerine bir şey koyarak ilerliyor ve kartopu gibi büyüyor. Eksikleriniz varsa düzenli çalışın; sınavdan birkaç gün önce pratik yapmakla bu iş olmaz.

## 14. R Basamaklı Palindrom Sayıları Saymak

### 14.1 Sayma ve listeleme problemi

Son soru: R basamaklı (R kullanıcıdan alınıyor) kaç palindrom sayı vardır? Hoca iki problem türünü ayırdı: sayma (counting) problemi ve listeleme (listing) problemi. Burada bütün sayıları yazdırmak istenmiyor, yalnız adet isteniyor. Önceki yöntemlerde yazdırmak yerine `t=t+1` ile sayılabilirdi. Ama R değişken olduğu için iç içe R tane döngü yazmak mümkün değildir. Kod, yazdığımız kadar döngü döndürür; kendi içinden yeni iç içe döngüler üretemez.

### 14.2 Analiz

Slayttaki tablo (ekrandan, 02:45:00):

| R | Palindrom sayısı |
|---|---|
| 1 | 9 |
| 2 | 9 |
| 3 | 9·10 |
| 4 | 9·10 |
| 5 | 9·10·10 |
| 6 | 9·10·10 |
| 7 | 9·10·10·10 |
| N | $9\cdot 10^{\lfloor (N-1)/2 \rfloor}$ |

Hocanın akıl yürütmesi şöyledir:

- Bütün rakamlar tek başına palindromdur. Hoca slayttaki 9 değerini kullandı.
- İki basamaklılar 10'dan 99'a kadardır. Palindrom olanlar 11, 22, ..., 99; yani 9 tane.
- Üç basamaklıda ilk basamağa 9 rakam yazılabilir (0 olamaz). Son basamak ilkinin aynısı olmak zorunda olduğu için yeni seçenek eklemez. Ortadaki basamağa 10 rakam yazılabilir: 9·10 = 90.
- Dört basamaklıda ilk basamak 9 seçenek, ikinci basamak 10 seçenektir. Son iki basamak ilk ikinin aynasıdır: yine 90.
- Böylece $9\cdot 10^1$, $9\cdot 10^2$, ... düzeni görülür. Genel formül $9\cdot 10^{\lfloor (R-1)/2 \rfloor}$ olur. Burada bölmenin tabanı alınır (2,5 ise 2); C de tam sayı bölmesinde zaten bunu yapar.

Örnek: R = 6 için $\lfloor 5/2 \rfloor = 2$, yani $9\cdot 10^2 = 900$. Bu, 13. bölümdeki programların bulduğu sonuçla aynıdır (formül python/gcc ile R = 1..7 için doğrulandı).

> **Ek bilgi (derste anlatılmadı):** Ders slaytında R = 1 için 9 yazıyor. 0 rakamı da tek başına palindrom kabul edilirse tek basamaklı palindrom sayısı 10 olur. Formül, "R basamaklı sayı" tanımında başta sıfır olamayacağı ve tek basamakta 0'ın sayılmadığı varsayımına dayanır.

### 14.3 Karmaşıklık: üs hesabını hızlandırmak

Hoca bu formülün karmaşıklığının $\log_2 n$ olduğunu söyledi, çünkü işin asıl maliyeti üs hesabıdır.

**Soru:** O log kısmını hâlâ anlamadım. **Cevap:** $x^n$'i bir döngüyle hesaplamak n kez çarpmak demektir, karmaşıklığı n'dir. Ama $x^n = x^{n/2}\cdot x^{n/2}$'dir. $x^{n/2}$ bilinirse onu kendisiyle bir kez çarpmak yeter. $x^{n/2}$ için de $x^{n/4}$ gerekir, ve bu böyle devam eder. Bu derinleşme $n/2^k=1$ olana kadar sürer. $2^k=n$ olduğundan, iki tarafın 2 tabanında logaritması alınınca $k=\log_2 n$ bulunur.

Örnek: $2^{1024}$'ü hesaplamak için $2^{512}$, onun için $2^{256}$, onun için $2^{128}$ gerekir. Tersinden bakılırsa $2^1$'den başlanıp $2^2$, $2^4$, $2^8$, $2^{16}$, $2^{32}$, $2^{64}$, ... diye kare alarak 10 adımda $2^{1024}$'e ulaşılır ($\log_2 1024 = 10$). Hoca bunun bir böl ve yönet (divide and conquer) algoritması olduğunu ve kodunun ileride yazılacağını söyledi.

> **Ek bilgi (derste anlatılmadı):** Bu yöntem "hızlı üs alma" (exponentiation by squaring) olarak bilinir. Üs tekse bir çarpma daha gerekir: $x^n = x\cdot x^{n-1}$. Yöntem çarpma sayısını yaklaşık $\log_2 n$ mertebesine indirir.

Hoca kapanışta, önceki dönemden kalan bir slaytta 6 basamaklı sayılar için akış diyagramıyla çizilmiş bir çözümü de gösterdi (ekrandan, 02:50:00). O çözümde her i için basamaklar a = i/100000, b, c, d, e ve f = i%10 olarak ayrılıyor. Ardından a==f, b==e, c==d koşullarının hepsi sağlanıyorsa sayaç bir artırılıyor (yaklaşık 900.000 deneme). Hoca son olarak şunu vurguladı: n basamaklı bütün sayıları tek tek denemek yaklaşık $10^n$ işlem ister ve çok verimsizdir. Matematiksel bir dönüşümle aynı sonuç logaritmik sürede bulunur.

## Örnek Sorular

**Soru 1** (ekrandan, 00:30:00): $a+b+c=1000$, $a^2+b^2=c^2$ ve $a,b,c>0$ ise a, b, c neler olabilir?

> **Çözüm:** Derste üç sürüm yazıldı. Üç iç içe döngüyle $n^3$ deneme yapılır. `c=1000-a-b` ile $n^2$ (1.000.000) adıma inilir. `b<=1000-a` sınırıyla $(n^2-n)/2=499.500$ adıma inilir. Üç sürüm de (200, 375, 425) ve (375, 200, 425) üçlülerini bulur (gcc ile doğrulandı). Kontrol: $200^2+375^2=40000+140625=180625=425^2$ ve $200+375+425=1000$.

**Soru 2** (ekrandan, 01:10:00): Aşağıdaki üçgenin 1000. satırının son elemanı kaçtır? (1 / 2 3 / 4 5 6 / 7 8 9 10 / 11 12 13 14 15 / ...)

> **Çözüm:** n. satırın son elemanı $1+2+\dots+n=\frac{n(n+1)}{2}$'dir. $n=1000$ için $\frac{1000\cdot 1001}{2}=500500$. İç içe döngüyle yaklaşık $n^2/2$, tek döngüyle yaklaşık n, formülle 3 işlemde bulunur.

**Soru 3** (ekrandan, 01:25:00): N elemanlı bir diziyi ek dizi kullanmadan ters çevirin. N tek olursa ne olur?

> **Çözüm:** `for(i=0;i<N/2;i++){ tmp=dizi[i]; dizi[i]=dizi[N-i-1]; dizi[N-i-1]=tmp; }`. Döngü N'e kadar giderse dizi iki kez ters çevrilip eski hâline döner. N tekse ortadaki eleman yerinde kalır; döngü onu da kapsarsa kendisiyle gereksiz yere yer değiştirir. Yaklaşık $N/2$ işlem yapılır.

**Soru 4** (ekrandan, 01:25:00): Bir dizi/string palindrom mu?

> **Çözüm:** A yöntemi: tersini yeni bir diziye yazıp karşılaştırmak (N kontrol, ek dizi). B yöntemi: `while(dizi[i]==dizi[N-i-1] && i<N/2) i++;` döngüsünden sonra `i==N/2` ise palindromdur ($\lfloor N/2 \rfloor$ kontrol, ek dizi yok).

**Soru 5** (ekrandan, 01:25:00): 6 basamaklı palindrom sayıları ekrana yazdırın.

> **Çözüm:** 1. yol: 100000-999999 arasındaki her sayının basamaklarını ayırıp kontrol etmek (900.000 deneme). 2. yol: i = 100..999 için i'yi ve ardından i'nin basamaklarını ters sırayla yazmak (900 döngü). Toplam 900 sayı vardır.

**Soru 6** (ekrandan, 01:25:00): 7 basamaklı palindrom sayıları ekrana yazdırın.

> **Çözüm:** i = 100..999 ve j = 0..9 için i, j ve i'nin tersi yan yana yazılır; 900·10 = 9000 sayı.

**Soru 7** (ekrandan, 02:45:00): R basamaklı kaç palindrom sayı vardır?

> **Çözüm:** $9\cdot 10^{\lfloor (R-1)/2 \rfloor}$. Üs hesabı yarıya bölme yöntemiyle yaklaşık $\log_2 R$ adımda yapılır.

**Soru 8** (derste sözlü, 00:13:56): `if(1.1 + 1.0 == 2.1)` doğruysa 1, değilse 2 yazan program ne yazar? `0.2 + 0.1 == 0.3` için ne olur?

> **Çözüm:** Derste ilki 1, ikincisi 2 yazdı (gcc ile de aynı). Sebep, ondalık sayıların IEEE 754 biçiminde yaklaşık saklanmasıdır; toplamın bit dizisi sabitinkinden bir bit bile farklıysa `==` yanlış döner.

**Soru 9** (derste sözlü, 00:09:14): İki değişkeni geçici değişken kullanmadan nasıl yer değiştirirsiniz?

> **Çözüm:** `x=x+y; y=x-y; x=x-y;` (taşma riski), `x=x*y; y=x/y; x=x/y;` (taşma ve sıfır riski) ya da `x=x^y; y=x^y; x=x^y;` (taşma yok). x = 5, y = 3 için toplama yöntemi x = 3, y = 5; x = 2, y = 4 için XOR yöntemi x = 4, y = 2 verir.

## Dersin Toparlaması

Bu derste swap işleminden başlanarak bellek ile zaman arasındaki denge tartışıldı. Geçici değişkenli swap 3 atama ister. Toplama, çarpma ve XOR ile yapılan geçici değişkensiz yöntemler bir değişken kazandırır, ama işlem sayısını iki katına çıkarır ve taşma, sıfıra bölme ya da kayan nokta yuvarlaması gibi riskler getirir. Ardından Pisagor üçlüleri ve sayı üçgeni problemleriyle bir algoritmanın küçük matematiksel dönüşümlerle nasıl iyileştirildiği gösterildi: $n^3$'ten $n^2$'ye, $(n^2-n)/2$'ye ve sayı üçgeninde sabit 3 işleme inildi. Döngülerin işlem sayısı toplam sembolüyle hesaplandı.

Dersin ikinci yarısında diziler tanıtıldı: 0 tabanlı indis, bitişik bellek, çöp değerler, `={0}` ile ilk değer atama ve `%p` ile adresler. Diziyi yerinde ters çevirme ve palindrom kontrolünde, kitaptaki ek dizili çözüm ile yarıya kadar karşılaştıran çözüm karşılaştırıldı. 6 ve 7 basamaklı palindrom sayılar önce kaba kuvvetle, sonra ilk yarıyı aynalayarak üretildi. R basamaklı palindrom sayısı ise $9\cdot 10^{\lfloor (R-1)/2 \rfloor}$ formülüyle sayıldı. Dersin ana fikri, problemin kısıtlarına bakıp hem bellek hem işlem açısından en iyi algoritmayı aramak ve kodu anlaşılır yazmaktır. Hızlı üs alma algoritmasının kodu ve stringler ileriki derslerde ele alınacak.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
