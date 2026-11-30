# Ders 4 Çalışma Özeti

## Genel Konular

- Önceki dersin tekrarı: algoritmaların karşılaştırılması
  - Bir algoritmanın diğerinden "iyi" olması hız, bellek, anlaşılırlık, tutarlılık, kullanıcı dostluğu ve doğruluk ölçütleriyle değerlendirilir.
  - Doğruluk, örneğin hava tahmini yapan bir algoritmada tahminlerin gerçeğe yakınlığıdır; tutarlılık ise ayrı bir ölçüt olarak da tanımlanabilir.
  - Gauss örneği hatırlatıldı: $1+2+\dots+N = \frac{(1+N)N}{2}$ formülü $N$ işlemi sabit sayıda (3) işleme indirir. Yalnız sonuca değil, sürece de odaklanmak gerekir.
- Faktöriyel ve Stirling yaklaşımı
  - Toplama yerine çarpma konunca $1\cdot 2\cdot 3 \cdots N = N!$ elde edilir (ekrandan, 00:10:00).
  - Stirling formülü: $n! \approx \sqrt{2\pi n}\left(\frac{n}{e}\right)^n$. Bu bir eşitlik değil, yaklaşık değerdir; daha iyi yaklaşım için ek düzeltme terimleri eklenebilir.
  - $\sqrt{2\pi n}$ kısmı sabit sayıda işlemdir; $\left(\frac{n}{e}\right)^n$ kuvveti düz döngüyle $n$ işlem ister. Kuvvet ileride görülecek bir yöntemle $\log_2 n$ adımda alınırsa karmaşıklık $n$'den $\log_2 n$'ye iner.
  - $n=4$ için $\log_2 n = 2$, $n=1024$ için $10$, $n \approx 10^6$ için $20$ olur; $n$ büyüdükçe kazanç artar.
- $x^n$ algoritması ve izleme (trace)
  - Akış diyagramı: START, $x$ ve $N$ okunur, $T=1$, $i=1$'den $N$'ye döngüde $T = T \cdot x$, sonra $T$ yazdırılır (ekrandan, 00:20:00).
  - İlk yazılan hatalı sürüm $x = x \cdot x$ idi. $x=2$ için değerler $4, 16, 256$ olur; bu sürüm her adımda karesini alır ve $x^{2^n}$ hesaplar.
  - Karmaşıklık, en çok geçilen yoldan kaç kez geçildiğiyle ölçülür; burada döngü gövdesinden $N$ kez geçilir, yani $N$ mertebesindedir.
- Bilgisayarda yaklaşık değer zorunluluğu: $\pi$
  - $\pi$'nin basamakları sonsuza kadar tekrarsız gider; sınırlı bellekte gerçek değeri tutulamaz, bu yüzden yaklaşık değer kullanılmak zorundadır.
  - Seri: $\pi = 4 - \frac{4}{3} + \frac{4}{5} - \frac{4}{7} + \frac{4}{9} - \frac{4}{11} + \dots$ (ekrandan, 00:25:00). Ne kadar çok terim alınırsa gerçek değere o kadar yaklaşılır; kısmi toplamlar gerçek değerin bir altında bir üstünde salınır.
  - Çözüm 1: $\pi \approx 4\left(1 - \frac13 + \frac15 - \dots\right)$; $k = \frac{1}{2i-1}$, `i mod 2 == 1` ise $P = P + k$, değilse $P = P - k$; sonunda $4P$ yazdırılır (ekrandan, 00:30:00).
  - Çözüm 2: `if` ve mod işlemi kaldırılır; $M$ değişkeni her adımda $-1$ ile çarpılır ve $P = P + k\cdot M$ yapılır (ekrandan, 00:35:00).
- $e^x$ için Taylor serisi
  - $e^x = 1 + x + \frac{x^2}{2!} + \frac{x^3}{3!} + \dots + \frac{x^n}{n!} + \dots$ (ekrandan, 00:40:00).
  - Saf çözüm: $T=1$, her $i$ için bir iç döngü $x^i$'yi ($M$), ikinci iç döngü $i!$'i ($P$) hesaplar; $T = T + M/P$ (ekrandan, 01:00:00).
  - İyileştirme 1: iki iç döngünün sınırları aynı olduğundan tek iç döngüde birleştirilir.
  - İyileştirme 2: $x^n = x\cdot x^{n-1}$ ve $n! = n\cdot(n-1)!$ olduğundan iç döngüye gerek kalmaz; $M = M\cdot x$, $P = P\cdot i$ (ekrandan, 01:20:00).
  - Karmaşıklık: iki iç döngülü sürüm yaklaşık $n^2$, tek iç döngülü $n^2/2$, iç döngüsüz sürüm $n$.
- Fibonacci sayıları ve bellek iyileştirmesi
  - $F(1)=1$, $F(2)=1$, $F(n)=F(n-1)+F(n-2)$; dizi $1, 1, 2, 3, 5, 8, 13, 21, \dots$ (ekrandan, 01:25:00).
  - Dizi kullanan çözüm: `F[1]=1`, `F[2]=1`, $i=3$'ten $N$'ye `F[i] = F[i-1] + F[i-2]`, sonunda `F[N]` yazdırılır (ekrandan, 01:30:00). Zaman $n$, bellek $n$ elemanlık dizi.
  - İyileştirme bellek yönündedir: sabit sayıda değişkenle (üç ya da iki) çözülür; $f_3 = f_2 + f_1$, $f_1 = f_2$, $f_2 = f_3$ (ekrandan, 01:45:00). Hız değişmez.
- Önermeler: doğrulama, yanlışlama ve ispat
  - "$\forall n \in \mathbb{N}^+$, $n^2+n+41$ asaldır" önermesi $n=1,2,3$ için $43, 47, 53$ verir, ama $n=40$ için $41\cdot 41$ olduğundan yanlıştır (ekrandan, 01:55:00).
  - "$a^4+b^4+c^4=d^4$ denklemini sağlayan pozitif tam sayı dörtlüsü yoktur" önermesi 1988'de karşı örnekle yanlışlandı: $a=95800$, $b=217519$, $c=414560$, $d=422481$ (ekrandan, 02:00:00).
  - Karşı örnek arayan kaba kuvvet algoritması iç içe dört döngüdür; karmaşıklığı $N^4$'tür.
  - Bir önermenin doğruluğu çalışan örneklerle değil, matematiksel ispatla gösterilir (tümevarım, olmayana ergi gibi yöntemler); yanlışlığı için tek bir karşı örnek yeter.
  - İspatı da karşı örneği de olmayan önermelerin doğruluğu bilinmez; örnek: 2'den büyük her çift sayı iki asal sayının toplamıdır (Goldbach).

## Hocanın Özellikle Vurguladığı Kısımlar

- Önce saf çözüm, sonra iyileştirme
  - Bir problem önce düz mantıkla doğru çözülmeli, sonra adım adım iyileştirilmelidir ($\pi$ ve $e^x$ örneklerinde olduğu gibi).
- Önceki değeri kullanarak tekrar hesaplamadan kaçınmak
  - $(-1)^i$, $x^i$ ve $i!$ her adımda baştan hesaplanmaz; bir önceki değer uygun çarpanla çarpılır. Bu, $e^x$ örneğinde karmaşıklığı $n^2$'den $n$'ye indirir.
- Bölmede tür seçimi
  - $M/P$ tam sayı olmayabilir; bu yüzden $M$, $P$ ve $T$ değişkenleri tam sayı tipinde tanımlanmamalıdır.
- İç içe ve ardışık döngüde indis kullanımı
  - Ardışık döngülerde aynı indis ($j$) tekrar kullanılabilir; iç içe döngülerde aynı indisi kullanmak sorun çıkarır.
- İyileştirme yalnız hız değildir
  - Fibonacci örneğinde kazanç bellek yönündedir: $n$ elemanlık dizi yerine sabit sayıda değişken.
- Matematiksel ispat önemlidir
  - Çalışan örnekler bir önermeyi kanıtlamaz; tek karşı örnek yanlışlar. Asal sayıların sonsuzluğunun Öklid'den beri bilindiği söylendi ve ispatının araştırılması önerildi.

## Kısa Tekrar Notları

- Stirling: $n! \approx \sqrt{2\pi n}\,(n/e)^n$, yaklaşık değerdir.
- $n$'den $\log_2 n$'ye inmek büyük $n$ için çok büyük hızlanma sağlar.
- $x^n$: $T=1$; döngüde $T = T\cdot x$. $x = x\cdot x$ yazmak $x^{2^n}$ verir.
- Karmaşıklık: en çok geçilen yoldan kaç kez geçildiği.
- $\pi$'nin gerçek değeri bilgisayarda tutulamaz; seriyle istenen duyarlılıkta yaklaşılır.
- $\pi$ serisinde payda $2i-1$, işaret $M = M\cdot(-1)$ ile değişir.
- $e^x$: $M = M\cdot x$, $P = P\cdot i$, $T = T + M/P$; karmaşıklık $n$.
- Fibonacci: dizisiz çözüm üç ya da iki değişkenle yapılır; bellek sabit, zaman yine $n$.
- Önerme: doğruluk için ispat, yanlışlık için tek karşı örnek.
- $n^2+n+41$, $n=40$ için $41^2$ olur, asal değildir.

## Detaylı Açıklamalar

- **Stirling ve karmaşıklık:** Gauss formülü toplama işleminde $N$ işlemi sabit sayıya indirmişti. Faktöriyel için Stirling formülü aynı etkiyi doğrudan vermez: $\sqrt{2\pi n}$ sabit sayıda işlemdir, ama $(n/e)^n$ kuvveti düz bir döngüyle $n$ çarpma ister. Üstelik sonuç yaklaşıktır. Kuvvet alma ileride $\log_2 n$ adımda yapılacağı için Stirling ile $n!$'in yaklaşık değeri $\log_2 n$ mertebesinde hesaplanabilir. $n=10^6$ civarında $n$ işlem yerine yaklaşık 20 işlem yapılması, yaklaşıklığın kabul edilebildiği uygulamalarda çok değerlidir.
  - Ders sonrası not: Hoca $n=1024$ için "on kat", $n\approx 10^6$ için "beş bin kat" hızlanma dedi; doğrusu $1024/10 \approx 102$ kat ve $1048576/20 \approx 52429$ kattır (bir öğrenci ilkini derste düzeltti).
- **$x^n$ algoritmasının izlenmesi:** Hatalı sürümde döngü gövdesi $x = x \cdot x$ idi. $x=2$ ile $i=1$ sonunda $x=4$, $i=2$ sonunda $16$, $i=3$ sonunda $256$ olur; yani $2^{2^3}$. Doğru çözüm için yeni bir $T$ değişkeni açılır. $T$ başlangıçta 0 olursa çarpım hep 0 kalır, bu yüzden $T=1$ verilir. Doğru sürümde $T$ sırasıyla $2, 4, 8, 16$ olur ve sonunda $T$ yazdırılır.
- **$\pi$ algoritması:** Seri $\pi = 4\left(1 - \frac13 + \frac15 - \frac17 + \dots\right)$ biçiminde yazılırsa döngüde yalnız parantez içi toplanır, sonda 4 ile çarpılır. $i$. terimin paydası $2i-1$'dir ($i=1 \to 1$, $i=2 \to 3$, $i=3 \to 5$). İlk çözüm `i mod 2 == 1` koşuluyla tek $i$'de toplar, çift $i$'de çıkarır. İkinci çözümde $(-1)^n = (-1)\cdot(-1)^{n-1}$ gözleminden yararlanılır: her adımda $(-1)^i$'yi baştan hesaplamak yerine $M$ değişkeni $-1$ ile çarpılır. $M=1$ ile başlanırsa önce $P = P + k\cdot M$, sonra $M = M\cdot(-1)$ yapılmalıdır; sıra tersse ya da $M=-1$ ile başlanırsa işaretler kayar. Bu sürüm hem `if`'ten hem mod işleminden kurtulur.
  - Ders sonrası not: Tahtada $\pi \approx 3.1459\ldots$ yazıldı; doğrusu $\pi \approx 3.14159\ldots$ dur.
  - Ders sonrası not: 5 terimle $4P \approx 3.3397$, 1000 terimle $\approx 3.1406$ bulunur (python ve gcc ile kontrol edildi); seri yavaş yakınsar.
- **$e^x$ algoritması:** Kullanıcıdan $x$ ve terim sayısı $N$ alınır; $N$ arttıkça sonuç $e^x$'e alttan yaklaşır ($x>0$ için) ama ona hiç ulaşmaz. $T=1$ ile başlanır (serinin ilk terimi), $i=1..N$ için $x^i/i!$ eklenir. Saf çözümde her $i$ için $x^i$ ve $i!$ ayrı iç döngülerle sıfırdan hesaplanır; iç döngülerden toplam yaklaşık $n^2/2$'şer kez geçilir, toplam $n^2$ mertebesidir. Bir öğrencinin önerisiyle iki iç döngü birleştirilince $n^2/2$'ye iner. Sonra $M$ ve $P$ ilk değerleri dış döngünün önüne alınır, iç döngü kaldırılır ve $M = M\cdot x$, $P = P\cdot i$ yapılır; karmaşıklık $n$ olur, ek bellek gerekmez.
  - Aşağıdaki C kodu derste yazılmadı; tahtadaki akış diyagramlarından ajan tarafından yazıldı, `gcc -Wall` ile derlenip $x=1, N=10$ girdisiyle çalıştırıldı (üç sürüm de $2.718282$ verdi).

```c
#include <stdio.h>

int main(void) {
    double x, t1 = 1, t2 = 1, t3 = 1, m, p;
    int n, i, j;
    scanf("%lf %d", &x, &n);
    /* 1) iki ayrı iç döngü */
    for (i = 1; i <= n; i++) {
        m = 1;
        for (j = 1; j <= i; j++) m = m * x;
        p = 1;
        for (j = 1; j <= i; j++) p = p * j;
        t1 = t1 + m / p;
    }
    /* 2) tek iç döngü */
    for (i = 1; i <= n; i++) {
        m = 1; p = 1;
        for (j = 1; j <= i; j++) { m = m * x; p = p * j; }
        t2 = t2 + m / p;
    }
    /* 3) iç döngüsüz: önceki değerler kullanılır */
    m = 1; p = 1;
    for (i = 1; i <= n; i++) {
        m = m * x;
        p = p * i;
        t3 = t3 + m / p;
    }
    printf("%.6f %.6f %.6f\n", t1, t2, t3);
    return 0;
}
```

- **Fibonacci ve bellek:** Dizili çözümde $n$. terim için $n$ elemanlık dizi gerekir; $10^6$. terim için bir milyon elemanlık dizi demektir. Sabit sayıda değişkenle aynı işi yapmak bellek karmaşıklığını $n$'den sabite indirir ($n/2$'lik bellek bile $n$'e bağlı olduğu için aynı derecede iyi değildir). Üç değişkenli çözümde $(f_1, f_2, f_3)$ üçlüsü her adımda bir kaydırılır: $(1,1,2) \to (1,2,3) \to (2,3,5)$. Önce $f_3 = f_1 + f_2$ hesaplanır, sonra $f_1 = f_2$, $f_2 = f_3$ ile geri sardırılır; sonunda $f_3$ yazdırılır. İki değişkenle de çözülebilir, tek değişkenle çözülemez. Hızda kazanç yoktur; Fibonacci'nin $n$'den daha düşük karmaşıklıkla hesaplanabileceği ileriki bir derste görülecektir.
- **Önermeler:** $n^2+n+41$ önermesinde $n=40$ seçilirse $40\cdot 40 + 40 + 41 = 41\cdot 40 + 41 = 41\cdot 41 = 1681$ olur, asal değildir. Dördüncü kuvvetler önermesinin karşı örneği 1988'de bilgisayarla bulundu ($95800^4 + 217519^4 + 414560^4 = 422481^4$, python ile doğrulandı). Böyle bir aramayı iç içe dört döngü yapar ($N^4$); $d$'nin diğerlerinden büyük olması gerektiği gibi gözlemlerle arama daraltılabilir. Bilgisayarla bir önerme yanlışlanabilir ama doğrulanamaz; $1+\dots+n = n(n+1)/2$ gibi bir önerme ise ispatlandığı için her $n$ için doğrudur. Tümevarım domino taşlarına benzetildi: ilk taş devrilir ve her taş bir sonrakini devirirse dizi ne kadar uzun olursa olsun hepsi devrilir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
