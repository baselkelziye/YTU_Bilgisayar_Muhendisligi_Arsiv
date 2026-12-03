# Ders 10 Genişletilmiş Notu: Özyineleme Ağacıyla Yineleme Bağıntılarının Çözümü ve Fibonacci'nin Matris Üssüyle Hesaplanması

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Özyineleme ağacı yöntemine dönüş
- 2. Bölerek küçülen bağıntılar: iki tabanlı ve dört tabanlı örnekler
- 3. Üç tabanlı bölme örnekleri
- 4. Bir azaltarak küçülen bağıntı: 2T(n-1)+1
- 5. Fibonacci'nin karmaşıklığı
- 6. Fibonacci'yi matris üssüyle O(log n)'de bulmak
- 7. Karmaşıklığı bilgisayarda gözlemlemek
- Örnek Sorular
- Dersin Toparlaması

## 1. Özyineleme ağacı yöntemine dönüş

Ders, bir önceki haftada başlanan yineleme bağıntıları (recurrence relations) konusunun devamıdır. Özyinelemeli bir algoritmada fonksiyon kendisini çağırır; bu yüzden çalışma süresi $T(n)$ de kendisini içeren bir bağıntıyla yazılır. Örneğin $T(n)=1+T(n/2)$ gibi bir ifade. Amaç, bu ifadeyi $T$'yi içermeyen bir hâle getirmek ve böylece algoritmanın karmaşıklığını bulmaktır.

Bu derste yöntem olarak **özyineleme ağacı** kullanıldı. Bağıntı adım adım açılır:

- Kök, o çağrıda yapılan işi (bağıntıdaki $T$ dışı terimi) gösterir.
- Kökün altına, bağıntıdaki alt çağrılar kadar çocuk çizilir.
- Her çocuk yeniden açılır; bu, yapraklar 1'e inene kadar sürer.
- Ağaçtaki her düğüm bir işlem sayısını gösterir. Ağacın toplamı $T(n)$'ye eşittir.

Hoca toplamı bulmanın yolunu şöyle özetledi: her seviyenin toplamını bul, ağacın yüksekliğini (kaç seviye olduğunu) bul, seviye toplamlarını topla. Seviye toplamları çoğunlukla bir geometrik seri oluşturur. Ders boyunca kullanılan kapanış formülü:

$$\sum_{i=0}^{h} r^i=\frac{r^{h+1}-1}{r-1}$$

Ders, hocanın bir bağıntı yazması, öğrencilere birkaç dakika vermesi, cevapları sorması ve ardından çözümü tahtada birlikte yapması biçiminde ilerledi.

## 2. Bölerek küçülen bağıntılar: iki tabanlı ve dört tabanlı örnekler

### 2.1 $T(n)=2T(n/4)+n$

İlk bağıntı $T(n)=2T(n/4)+n$ idi (ekrandan, 00:05:00). İlk açılımda kökte $n$, altında iki tane $T(n/4)$ vardır. İkinci açılımda her $T(n/4)$ kendi içinde $n/4$ değerinde bir düğüm olur ve altından ikişer tane $T(n/16)$ çıkar.

Seviye toplamları (ekrandan, 00:10:00):

| Seviye | Düğüm sayısı | Düğüm değeri | Seviye toplamı |
|---|---|---|---|
| 0 | 1 | $n$ | $n$ |
| 1 | 2 | $n/4$ | $n/2$ |
| 2 | 4 | $n/16$ | $n/4$ |
| 3 | 8 | $n/64$ | $n/8$ |

Her seviyenin toplamı bir öncekinin yarısıdır. Böylece

$$T(n)=n+\frac n2+\frac n4+\frac n8+\cdots$$

**Ağacın yüksekliği.** Hoca yüksekliği öğrencilere sordu. Bir öğrenci önce "iki tabanında mı, dört tabanında mı" diye kararsız kaldı, sonra $\log_4 n$ dedi. Hoca bunu onayladı: düğüm değeri her seviyede dörtte birine iner ($n \to n/4 \to n/16 \to n/64$). Dörde bölüne bölüne 1'e ulaşmak $\log_4 n$ adım sürer.

**Soru:** Her seferinde ikiye bölünmüyor mu? $n/2$, $n/4$...
**Cevap:** Hayır, ikiye bölünen seviye toplamlarıdır. Ağacın yüksekliği için düğümün kendi değerine bakılır; o da $n$'den $n/4$'e, $n/16$'ya, $n/64$'e iner. Bizim görmek istediğimiz, bu değerin ne zaman 1 olduğudur.

**Toplamı kapatma.** Bir öğrenci geometrik seri formülünü önerdi. Hoca, formülü doğrudan kullanmak yerine önceki haftadaki gibi adım adım gitmeyi istedi, çünkü ezberin zor olabileceğini söyledi. Çözüm:

$$T(n)=n\left(1+\frac12+\frac14+\cdots\right)=n\sum_{i=0}^{\log_4 n}\left(\frac12\right)^i$$

Formülde $r=1/2$ ve $h=\log_4 n$ yazılır:

$$T(n)=n\cdot\frac{(1/2)^{\log_4 n+1}-1}{\frac12-1}=2n\left(1-\left(\tfrac12\right)^{\log_4 n+1}\right)$$

Hoca buradan kabaca $2n-\sqrt n$ sonucuna vardı. Ara adım: $(1/2)^{\log_4 n}=n^{\log_4(1/2)}=n^{-1/2}$ olduğundan $2n\cdot\frac12\cdot n^{-1/2}=\sqrt n$ çıkar ve $T(n)=2n-\sqrt n$ olur (ara adım eklendi). En yüksek mertebeli terim $n$'dir; karmaşıklık $O(n)$'dir, $n^2$ gibi bir şey değildir.

### 2.2 $T(n)=8T(n/2)+n$

İkinci bağıntı $T(n)=8T(n/2)+n$ idi (ekrandan, 00:20:00). Kökte $n$, altında sekiz tane $T(n/2)$ vardır. İkinci açılımda bunların her biri $n/2$ değerinde bir düğüm olur ve her birinden sekizer tane $T(n/4)$ çıkar. Seviyelerde 1, 8, 64, 512 düğüm vardır; hoca 512'yi öğrencilere sordu ve bir öğrenci doğru cevabı verdi.

Hoca ilk yazımda seviye toplamlarını yanlış hesapladığını kendisi fark etti: "8 tane $n/2$, $n/4$ mü eder? Etmez." Bir öğrenci 8 tane $n/2$'nin $4n$ ettiğini söyledi. Doğru seviye toplamları:

| Seviye | Düğüm sayısı | Düğüm değeri | Seviye toplamı |
|---|---|---|---|
| 0 | 1 | $n$ | $n$ |
| 1 | 8 | $n/2$ | $4n$ |
| 2 | 64 | $n/4$ | $16n$ |
| 3 | 512 | $n/8$ | $64n$ |

Yükseklik: $n$ her adımda ikiye bölündüğü için $\log_2 n$. Toplam (ekrandan, 00:25:00):

$$T(n)=n\sum_{i=0}^{\log_2 n}4^i=n\cdot\frac{4^{\log_2 n+1}-1}{4-1}=\frac n3\left(4\cdot4^{\log_2 n}-1\right)$$

Burada hoca üs ile tabanın yer değiştirebileceğini hatırlattı: $4^{\log_2 n}=n^{\log_2 4}=n^2$. Böylece

$$T(n)=\frac n3\left(4n^2-1\right)=\frac{4n^3}{3}-\frac n3$$

Büyük O gösteriminde en yüksek dereceli terim alınır: $O(n^3)$.

> **Ek bilgi (derste anlatılmadı):** Derste birkaç kez kullanılan $a^{\log_b n}=n^{\log_b a}$ eşitliği, iki tarafın da $b$ tabanında logaritması alınınca $\log_b n\cdot\log_b a$ verdiği için doğrudur. Bu eşitlik, bir ağaçtaki yaprak sayısını ($a^{h}$, $h=\log_b n$) $n$'nin kuvveti olarak yazmayı sağlar.

### 2.3 $T(n)=8T(n/2)+n^2$

Hoca bir önceki bağıntıda yalnız $n$ terimini $n^2$ yaptı ve öğrencilere yaklaşık beş dakika verdi (ekrandan, 00:30:00). Bir öğrenci "yine aynı cevabı vermez mi?" diye sordu; hoca "bakalım" dedi. Öğrenci cevaplarında $O(n^6)$ ve $O(n^3)$ bulanlar oldu (ekrandan, 00:35:00).

Çözüm: kökte $n^2$; ikinci seviyede 8 tane $(n/2)^2$; üçüncü seviyede 64 tane $(n/4)^2$; dördüncüde 512 tane $(n/8)^2$. Hoca seviye toplamını önce $4n^2$ diye söyleyip hemen düzeltti: $8\cdot\frac{n^2}{4}=2n^2$. Sonraki seviye $64\cdot\frac{n^2}{16}=4n^2$. Böylece

$$T(n)=n^2(1+2+4+\cdots)=n^2\sum_{i=0}^{\log_2 n}2^i=n^2\cdot\frac{2^{\log_2 n+1}-1}{2-1}=n^2(2n-1)$$

Sonuç yine $O(n^3)$'tür.

**Soru:** (Hata yapan öğrenci) Seriyi farklı bir üst sınıra kadar götürmüştüm; hatam orada mıydı?
**Cevap:** Evet. Bir seviyede değer $n$ ise bir alt seviyede $n/2$ olur. Yükseklik $n$'nin kaça bölündüğüne göre belirlenir, yani $\log_2 n$'dir; $n^2$'nin logaritmasına göre değil.
<!-- BELİRSİZ: Öğrencinin seriyi hangi sınıra götürdüğü altyazıda net değil (00:37:52); hocanın cevabından üst sınırın n kareye göre alınmaması gerektiği anlaşılıyor. -->

### 2.4 $T(n)=8T(n/2)+1$

Aranın öncesindeki son soru $T(n)=8T(n/2)+1$ idi (ekrandan, 00:40:00). Öğrencilerin hepsi $O(n^3)$ buldu. Çözüm (ekrandan, 00:45:00): kökte 1, altında sekiz tane $T(n/2)$. Açıldıkça seviye toplamları 1, 8, 64, ... olur; burada $n$ hiç görünmez.

$$T(n)=\sum_{i=0}^{\log_2 n}8^i=\frac{8^{\log_2 n+1}-1}{7}=\frac{8\cdot8^{\log_2 n}-1}{7}$$

Hoca "$8^{\log_2 n}$ neye eşittir?" diye sordu: $n^{\log_2 8}=n^3$. Böylece $T(n)=\frac{8n^3-1}{7}$, yani $O(n^3)$.

Bu üç örnek birlikte okunduğunda, $8T(n/2)$ kısmı aynı kaldıkça ek terim $n$, $n^2$ ya da $1$ olsa da sonuç $O(n^3)$ çıkmıştır.

> **Ek bilgi (derste anlatılmadı):** Bu örneklerde ağaçtaki yaprak sayısı $8^{\log_2 n}=n^3$'tür. Ek terim $f(n)$ bundan yavaş büyüdükçe (burada $1$, $n$, $n^2$) yapraklar baskın olur ve sonuç $n^3$ çıkar. Bu gözlemin genel hâli "Master teoremi" adıyla bilinir.

## 3. Üç tabanlı bölme örnekleri

### 3.1 $T(n)=4T(n/3)+1$

Aradan sonra ilk soru $T(n)=4T(n/3)+1$ idi (ekrandan, 01:00:00). Öğrencilerden gelen cevap $n^{\log_3 4}$ idi. Çözüm (ekrandan, 01:05:00): kökte 1, altında dört tane $T(n/3)$; onların her birinden dört tane $T(n/9)$. Seviye toplamları 1, 4, 16, 64, ... Değer her adımda üçe bölündüğü için $h=\log_3 n$.

$$T(n)=\sum_{i=0}^{\log_3 n}4^i=\frac{4^{\log_3 n+1}-1}{4-1}=\frac{4\cdot4^{\log_3 n}-1}{3}=\frac{4\cdot n^{\log_3 4}-1}{3}$$

Karmaşıklık $O(n^{\log_3 4})$'tür (ekrandan, 01:10:00). Hoca öğrencilerin bulduğu sonucun doğru olduğunu belirtti.

> **Ek bilgi (derste anlatılmadı):** $\log_3 4\approx1.26$ olduğundan bu karmaşıklık yaklaşık $n^{1.26}$'dır; doğrusal ile karesel arasında kalır.

### 3.2 $T(n)=9T(n/3)+1$

Hoca bir öncekinde çocuk sayısını 4'ten 9'a çıkardı. Öğrencilerin cevabı $O(n^2)$ oldu. Çözüm (ekrandan, 01:10:00): seviye toplamları 1, 9, 81, ... (81'i bir öğrenci söyledi), $h=\log_3 n$.

$$T(n)=\sum_{i=0}^{\log_3 n}9^i=\frac{9\cdot9^{\log_3 n}-1}{8}=\frac{9n^2-1}{8}$$

Çünkü $9^{\log_3 n}=n^{\log_3 9}=n^2$. Sonuç $O(n^2)$.

### 3.3 $T(n)=4T(n/3)+n$

Bu soruda ek terim $1$ yerine $n$ oldu (ekrandan, 01:15:00). Öğrencilerden $O(n^{\log_3 12})$ ve $O(n^{\log_3 4})$ cevapları geldi; tahtada doğru olan $O(n^{\log_3 4})$ işaretlendi (ekrandan, 01:20:00).

Ağaç: kökte $n$; ikinci seviyede dört tane $n/3$, toplam $\frac43 n$; üçüncü seviyede 16 tane $n/9$, toplam $\frac{16}{9}n$; dördüncüde $\frac{64}{27}n$. Yükseklik yine $\log_3 n$.

$$T(n)=n\left(1+\frac43+\frac{16}{9}+\frac{64}{27}+\cdots\right)=n\sum_{i=0}^{\log_3 n}\left(\frac43\right)^i$$

Formülde payda $\frac43-1=\frac13$ olduğundan $n$'nin önüne 3 çarpanı gelir:

$$T(n)=n\cdot\frac{(4/3)^{\log_3 n+1}-1}{\frac43-1}=3n\left(\left(\tfrac43\right)^{\log_3 n+1}-1\right)=4n\left(\tfrac43\right)^{\log_3 n}-3n$$

Hoca bu noktada sadeleştirmede bir süre takıldı, adımı birkaç kez yeniden yaptı. Bir öğrencinin önerisi de $\log_3\frac43$'ü iki logaritmanın toplamı olarak yazmaktı; hoca tam bunu yapmaya çalıştığını söyledi. Son çözüm (ekrandan, 01:25:00):

$$\left(\tfrac43\right)^{\log_3 n}=n^{\log_3 \frac43}=n^{\log_3 4+\log_3\frac13}=n^{\log_3 4-1}$$

Dışarıdaki $n$ ile $n^{-1}$ birbirini götürür:

$$T(n)=n\left(4\cdot n^{\log_3 4-1}-3\right)=4n^{\log_3 4}-3n$$

En yüksek mertebeli terim $n^{\log_3 4}$ olduğundan karmaşıklık $O(n^{\log_3 4})$'tür. Burada ek terim $n$ olsa da sonuç, $4T(n/3)+1$ ile aynı çıkmıştır.

## 4. Bir azaltarak küçülen bağıntı: $T(n)=2T(n-1)+1$

Bu soru öncekilerden farklıdır: problem bölünmez, bir azalır (ekrandan, 01:30:00). Öğrencilerin cevabı $O(2^n)$ idi. Hoca bunun öncekilerden "baya büyük" olduğunu vurguladı: öncekilerde $n^{\dots}$ çıkarken burada $2^{\dots}$ çıkmıştır.

Çözüm (ekrandan, 01:35:00): kökte 1, altında iki tane $T(n-1)$; her birinin altında iki tane $T(n-2)$. Seviye toplamları 1, 2, 4, 8, ...

**Yükseklik:** Önceki örneklerde $n$ ikiye ya da üçe bölündüğü için yükseklik logaritmikti. Burada $n$ birer birer azalır; $n$'den 1'e $n$ adımda inilir, yani $h=n$.

$$T(n)=\sum_{i=0}^{n}2^i=\frac{2^{n+1}-1}{2-1}=2^{n+1}-1$$

Sonuç $O(2^n)$.

## 5. Fibonacci'nin karmaşıklığı

### 5.1 Bağıntı

Sonraki bağıntı $T(n)=T(n-1)+T(n-2)+1$ idi (ekrandan, 01:35:00). Hoca bunun daha önce görülen Fibonacci olduğunu hatırlattı: bir eleman kendisinden önceki iki elemanın toplamıdır. Örneğin $fib(6)=fib(5)+fib(4)$. Özyinelemeli yazılırsa $fib(n)=fib(n-1)+fib(n-2)$ olur; bağıntıdaki $+1$, bu iki sonucun toplanması gibi sabit sayıdaki işlemi gösterir.

### 5.2 Budanmış ağaç

Ağaç: kökte 1, bir tarafta $T(n-1)$, diğer tarafta $T(n-2)$. Bir adım daha açılınca $T(n-1)$'in altında $T(n-2)$ ve $T(n-3)$, $T(n-2)$'nin altında $T(n-3)$ ve $T(n-4)$ çıkar.

Hoca burada dikkat edilmesi gereken noktayı öğrencilere sordu: **ağacın bütün dalları aynı seviyede 1'e ulaşmaz.** $2T(n-1)+1$ ağacında aynı seviyedeki bütün düğümler aynıydı (hepsi $T(n-2)$); burada ise aynı seviyede $T(n-2)$, $T(n-3)$, $T(n-4)$ birlikte bulunur. $n-4$ olan dal daha erken biter. Yani Fibonacci ağacı, $2T(n-1)+1$'in tam (full) ağacının bazı yerleri kırpılmış bir sürümüdür.

### 5.3 Sonuç: altın oran

Hoca bu ağacın analizine girmedi, yalnız sonucunu verdi ve isteyenlerin araştırabileceğini söyledi:

$$T(n)=O\left(\left(\frac{1+\sqrt5}{2}\right)^n\right)\approx O(1.618^n)$$

Buradaki $\frac{1+\sqrt5}{2}$ sayısı **altın oran** (golden ratio) olarak bilinir ve yaklaşık 1.618'dir. Değer 2'den küçük ama 1.5'ten büyüktür; yani karmaşıklık $2^n$'den küçük olsa da hâlâ üsteldir.

### 5.4 Döngülü çözümle karşılaştırma

Hoca daha önce Fibonacci'nin dizi kullanarak ve dizi kullanmadan döngüyle yazıldığını hatırlattı ve karmaşıklığı sordu. Bir öğrenci "$n$ faktöriyel mi?" dedi; hoca bunun doğru olmadığını, karmaşıklığın $O(n)$ olduğunu söyledi. Birinci ile ikinci eleman toplanıp üçüncü bulunur, ikinci ile üçüncü toplanıp dördüncü bulunur; $n$. elemana ulaşmak için yaklaşık $n$ toplama gerekir.

Böylece aynı problem için iki karmaşıklık ortaya çıkar: döngülü sürüm $O(n)$, özyinelemeli sürüm yaklaşık $O(1.6^n)$. Hangisinin kötü olduğu sorusuna cevap: özyinelemeli sürüm çok çok daha kötüdür.

> **Hocanın vurgusu:** Döngülü sürüm $n$. Fibonacci sayısını $n$ adımda bulur; aynı hesabı özyinelemeli yazmak ise karmaşıklığı yaklaşık $1.6^n$'e çıkarır ve çok daha kötü sonuç verir.

## 6. Fibonacci'yi matris üssüyle $O(\log n)$'de bulmak

### 6.1 Soru

Hoca yeni soruyu tahtaya şöyle yazdı: "$n$. Fibonacci $O(n)$'den az adımda bulunabilir mi?" (ekrandan, 01:40:00).

### 6.2 F matrisi ve kuvvetleri

Bunun için 2×2'lik bir matris tanımlandı:

$$F=\begin{pmatrix}1&1\\1&0\end{pmatrix}$$

Sonra kuvvetleri hesaplandı. $F^2=F\cdot F$ öğrencilere çarptırıldı. Bir öğrencinin ilk cevabındaki hata başka bir öğrencinin uyarısıyla düzeltildi ve sonuç $\begin{pmatrix}2&1\\1&1\end{pmatrix}$ oldu. Ardından $F^3=F^2\cdot F$, $F^4=F^3\cdot F$ hesaplandı; $F^5$ ve $F^6$'yı hoca doğrudan yazdı (ekrandan, 01:45:00):

$$F^2=\begin{pmatrix}2&1\\1&1\end{pmatrix},\quad F^3=\begin{pmatrix}3&2\\2&1\end{pmatrix},\quad F^4=\begin{pmatrix}5&3\\3&2\end{pmatrix},\quad F^5=\begin{pmatrix}8&5\\5&3\end{pmatrix},\quad F^6=\begin{pmatrix}13&8\\8&5\end{pmatrix}$$

Hoca bu sayıların neyi hatırlattığını sordu ve Fibonacci dizisini yazdı: 1, 1, 2, 3, 5, 8, 13. Matrisin elemanları dizinin ardışık terimleridir. Genel kural (ekrandan, 01:45:00):

$$F^n=\begin{pmatrix}fib(n+1)&fib(n)\\fib(n)&fib(n-1)\end{pmatrix}$$

Örneğin $F^6$'nın sol üst elemanı 13, yani dizinin 7. elemanıdır. Dolayısıyla $F^n$ hesaplanırsa $n$. Fibonacci sayısı da bulunmuş olur.

### 6.3 Neden $O(\log n)$?

$F^n$ doğrusal biçimde ($F$'yi $n$ kez çarparak) hesaplanırsa yine $O(n)$ elde edilir. Ama hoca, daha önce bir sayının $n$. kuvvetinin $O(\log_2 n)$ karmaşıklıkla bulunduğunu hatırlattı. Aynı yöntem matrise de uygulanabilir mi?

Hoca bunun her matris için geçerli olmadığını, ama burada boyutun 2×2'de sabit olduğunu vurguladı. 2×2 iki matrisin çarpımında yapılan işlem sayısı $n$'ye bağlı değildir; her eleman için birkaç çarpma ve bir toplama yapılır ve toplam sabit sayıda işlem çıkar. Bir çarpım sabit sürede yapılıyorsa, sayının kuvvetini $O(\log_2 n)$'de bulan yöntem $F$ matrisine de uygulanır ve $F^n$, dolayısıyla $n$. Fibonacci sayısı, $O(\log_2 n)$'de bulunur.

> **Ders sonrası not:** Hoca 2×2 çarpımdaki işlem sayısını "yedi sekiz tane" diye söyledi. Her eleman iki çarpma ve bir toplama gerektirdiğinden dört eleman için toplam 8 çarpma ve 4 toplama vardır. Sonuç değişmez: işlem sayısı $n$'den bağımsız bir sabittir.

Tahtadaki son özet (ekrandan, 01:50:00): özyinelemeli yöntem $O(1.618^n)$, matris üssü $O(\log_2 n)$.

> **Ek bilgi (derste anlatılmadı):** Hızlı üs almada $n$ çift ise $F^n=(F^{n/2})^2$, tek ise $F^n=F\cdot F^{n-1}$ kullanılır. Her adımda üs en az yarıya indiği için çarpım sayısı $\log_2 n$ ile orantılıdır.

## 7. Karmaşıklığı bilgisayarda gözlemlemek

Hoca anlatılanların kodunun mutlaka yazılmasını istedi:

- Özyinelemeli Fibonacci ($fib(n)=fib(n-1)+fib(n-2)$), karmaşıklığı yaklaşık $1.618^n$.
- Daha önce yazılan dizili ve dizisiz döngülü sürümler, karmaşıklığı $O(n)$.
- Sayının kuvvetini $O(\log_2 n)$'de bulan fonksiyon değiştirilerek yazılacak bir **matris kuvveti** fonksiyonu ve bununla $n$. Fibonacci sayısına $O(\log_2 n)$'de ulaşmak.

Farkı görebilmek için küçük girdiler yetmez: 5. Fibonacci sayısında süreler arasında fark görülmez, 100. ya da 1000. sayıda fark belirginleşir. Bilgisayarlar çok hızlı olduğu için çok kısa süren iki algoritmayı karşılaştırırken (örneğin iki sıralama algoritması) işlemi bin ya da on bin kez tekrarlatmak gerekir; bin tekrarın birinde 4, diğerinde 2 saniye sürmesi ölçülebilir bir farktır.

Özyinelemeli sürümle örneğin 1000. Fibonacci sayısı istenirse yığın (stack) taşabilir: program hatasız derlenir ama çalışırken çöker. Hoca bunun bizzat denenmesini istedi.

> **Hocanın vurgusu:** Öğrenmenin en iyi yolu birinci elden deneyimdir. Başkalarının anlattığı bir yere kadar içselleştirilir; kodu kendiniz yazıp çalıştırdığınızda, hataları kendi gözünüzle gördüğünüzde çok daha iyi öğrenirsiniz.

## Örnek Sorular

**Soru 1** (ekrandan, 00:05:00): $T(n)=2T(n/4)+n$ bağıntısını özyineleme ağacıyla çözün.

> **Çözüm:** Seviye toplamları $n, n/2, n/4, \dots$; $h=\log_4 n$. $T(n)=n\sum_{i=0}^{\log_4 n}(1/2)^i=2n-\sqrt n$, yani $O(n)$.

**Soru 2** (ekrandan, 00:20:00): $T(n)=8T(n/2)+n$ bağıntısını çözün.

> **Çözüm:** Seviye toplamları $n, 4n, 16n, \dots$; $h=\log_2 n$. $T(n)=\frac n3(4n^2-1)=\frac{4n^3-n}{3}$, yani $O(n^3)$.

**Soru 3** (ekrandan, 00:30:00): $T(n)=8T(n/2)+n^2$ bağıntısını çözün. Sonuç bir öncekiyle aynı mı?

> **Çözüm:** Seviye toplamları $n^2, 2n^2, 4n^2, \dots$; $T(n)=n^2(2n-1)$, yani yine $O(n^3)$. $O(n^6)$ sonucu, serinin üst sınırını yanlış almaktan kaynaklanır.

**Soru 4** (ekrandan, 00:40:00): $T(n)=8T(n/2)+1$ bağıntısını çözün.

> **Çözüm:** $T(n)=\sum_{i=0}^{\log_2 n}8^i=\frac{8n^3-1}{7}$, yani $O(n^3)$.

**Soru 5** (ekrandan, 01:00:00): $T(n)=4T(n/3)+1$ bağıntısını çözün.

> **Çözüm:** $T(n)=\sum_{i=0}^{\log_3 n}4^i=\frac{4n^{\log_3 4}-1}{3}$, yani $O(n^{\log_3 4})$.

**Soru 6** (ekrandan, 01:10:00): $T(n)=9T(n/3)+1$ bağıntısını çözün.

> **Çözüm:** $T(n)=\sum_{i=0}^{\log_3 n}9^i=\frac{9n^2-1}{8}$, yani $O(n^2)$.

**Soru 7** (ekrandan, 01:15:00): $T(n)=4T(n/3)+n$ bağıntısını çözün.

> **Çözüm:** $T(n)=n\sum_{i=0}^{\log_3 n}(4/3)^i=4n^{\log_3 4}-3n$, yani $O(n^{\log_3 4})$.

**Soru 8** (ekrandan, 01:30:00): $T(n)=2T(n-1)+1$ bağıntısını çözün.

> **Çözüm:** Seviye toplamları $1, 2, 4, \dots$; $h=n$. $T(n)=2^{n+1}-1$, yani $O(2^n)$.

**Soru 9** (ekrandan, 01:40:00): $F=\begin{pmatrix}1&1\\1&0\end{pmatrix}$ için $F^2$, $F^3$, $F^4$'ü hesaplayın. Elemanlar neyi gösteriyor?

> **Çözüm:** $F^2=\begin{pmatrix}2&1\\1&1\end{pmatrix}$, $F^3=\begin{pmatrix}3&2\\2&1\end{pmatrix}$, $F^4=\begin{pmatrix}5&3\\3&2\end{pmatrix}$. Genel olarak $F^n=\begin{pmatrix}fib(n+1)&fib(n)\\fib(n)&fib(n-1)\end{pmatrix}$.

**Soru 10** (derste sözlü, 01:47:01): Fibonacci'nin özyinelemeli sürümünü ve $F$ matrisinin $n$. kuvvetini $O(\log_2 n)$'de bulan bir matris kuvveti fonksiyonunu yazın; döngülü sürümle birlikte büyük $n$ için karşılaştırın.

> **Çözüm (derste verilmedi):** Aşağıdaki kod derste yazılmadı; ajan tarafından `gcc -Wall` ile derlenip çalıştırıldı. Çıktı: ilk 10 Fibonacci sayısı `1 1 2 3 5 8 13 21 34 55`; $fib(30)$ üç yöntemde de `832040`; $fib(90)$ döngülü ve matris yönteminde `2880067194370816120`. `unsigned long long` en çok $fib(93)$'e kadar taşmadan sonuç verir.

```c
#include <stdio.h>

/* 2x2 matris carpimi: c = a * b */
void carp(unsigned long long a[2][2], unsigned long long b[2][2],
          unsigned long long c[2][2]) {
    unsigned long long t[2][2];
    int i, j;
    for (i = 0; i < 2; i++)
        for (j = 0; j < 2; j++)
            t[i][j] = a[i][0] * b[0][j] + a[i][1] * b[1][j];
    for (i = 0; i < 2; i++)
        for (j = 0; j < 2; j++)
            c[i][j] = t[i][j];
}

/* n. Fibonacci sayisi: F^n'in [0][1] elemani, O(log n) carpim */
unsigned long long fibMatris(int n) {
    unsigned long long sonuc[2][2] = {{1, 0}, {0, 1}}; /* birim matris */
    unsigned long long f[2][2] = {{1, 1}, {1, 0}};
    while (n > 0) {
        if (n % 2 == 1)
            carp(sonuc, f, sonuc);
        carp(f, f, f);
        n /= 2;
    }
    return sonuc[0][1];
}

/* Ozyinelemeli surum: O(1.618^n) */
unsigned long long fibOzyineli(int n) {
    if (n <= 2)
        return 1;
    return fibOzyineli(n - 1) + fibOzyineli(n - 2);
}

/* Dongulu surum: O(n) */
unsigned long long fibDongu(int n) {
    unsigned long long a = 1, b = 1, t;
    int i;
    for (i = 3; i <= n; i++) {
        t = a + b;
        a = b;
        b = t;
    }
    return b;
}

int main(void) {
    int n;
    for (n = 1; n <= 10; n++)
        printf("%llu ", fibMatris(n));
    printf("\n");
    printf("fib(30): ozyineli=%llu dongu=%llu matris=%llu\n",
           fibOzyineli(30), fibDongu(30), fibMatris(30));
    printf("fib(90): dongu=%llu matris=%llu\n", fibDongu(90), fibMatris(90));
    return 0;
}
```

## Dersin Toparlaması

Bu derste yineleme bağıntıları özyineleme ağacıyla çözüldü. Her örnekte aynı adımlar izlendi: ağacı iki seviye açmak, seviye toplamlarının örüntüsünü bulmak, yüksekliği bölme oranından (ya da azaltma miktarından) belirlemek, geometrik seriyi kapatmak ve $a^{\log_b n}=n^{\log_b a}$ ile sonucu $n$'nin kuvveti olarak yazmak. Bölerek küçülen bağıntılar polinom ($O(n)$, $O(n^{\log_3 4})$, $O(n^2)$, $O(n^3)$), bir azaltarak küçülen $2T(n-1)+1$ ise üstel ($O(2^n)$) karmaşıklık verdi.

Dersin ikinci kısmında aynı problem için çok farklı karmaşıklıklar görüldü: özyinelemeli Fibonacci yaklaşık $O(1.618^n)$, döngülü Fibonacci $O(n)$, $F=\begin{pmatrix}1&1\\1&0\end{pmatrix}$ matrisinin hızlı üs alma ile kuvveti ise $O(\log_2 n)$. Hoca bu sürümlerin kodlanıp büyük $n$ değerleriyle çalıştırılarak karşılaştırılmasını istedi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
