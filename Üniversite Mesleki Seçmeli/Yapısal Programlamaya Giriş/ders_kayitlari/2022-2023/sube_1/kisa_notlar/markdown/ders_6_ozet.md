# Ders 6 Çalışma Özeti

## Genel Konular

- Yer değiştirme (swap) işlemi
  - İki değişkenin (a ve b) değerlerini karşılıklı değiştirmek: başta a = 3, b = 5 ise işlemden sonra a = 5, b = 3 olmalıdır (ekrandan, 00:15:00).
  - Temel yöntem geçici bir değişken (T) kullanır: `T = a; a = b; b = T;` (ekrandan, 00:25:00).
  - Ek değişken kullanmadan toplama ve çıkarmayla da yapılabilir: `a = a + b; b = a - b; a = a - b;` (ekrandan, 00:25:00).
  - Aynı fikir çarpma ve bölmeyle de kurulabilir, ancak sıfır değerinde ve ondalıklı sayılarda sorun çıkar, ayrıca çarpma ve bölme daha yavaştır.
- Algoritma iyileştirmede yer-zaman dengesi
  - Ek değişkensiz swap bellekten kazandırır, fakat fazladan aritmetik işlem yaptığı için zamandan kaybettirir.
  - "İyi algoritma"nın tek bir ölçütü yoktur; bellek mi hız mı önemli, buna ihtiyaç ve birlikte çalışan diğer süreçler karar verir.
- Pisagor üçlüsü arama ve döngü sayısını azaltma
  - Problem: $a + b + c = 1000$, $a^2 + b^2 = c^2$ ve $a, b, c > 0$ şartlarını sağlayan üçlüleri bulmak (ekrandan, 00:35:00).
  - İlk çözüm: a, b ve c için 1'den 1000'e giden iç içe üç `for` döngüsü ve en içte `(a*a + b*b == c*c) && (a + b + c == 1000)` kontrolü (ekrandan, 00:40:00). En içteki noktadan $1000^3 = 10^9$ kez geçilir.
  - İyileştirme: c'nin değeri zaten $c = 1000 - a - b$ olmak zorundadır; üçüncü döngü kaldırılır ve toplam şartı kontrolden çıkar (ekrandan, 00:55:00). Geçiş sayısı $10^6$'ya iner.
  - Döngü sınırlarıyla oynamak (b'yi a+1'den başlatmak, b'nin üst sınırını 1000 − a yapmak, sınırları 500 civarına çekmek) yalnız sabit bir çarpan kadar kazanç sağlar.
  - Derste bir öğrencinin çalıştırdığı çözüm 200, 375, 425 üçlüsünü (ve sırası değişmiş hâlini) buldu.
- Sayı üçgeninde N. satırın son elemanı
  - 1'den başlayarak sayılar satırlara yazılır; k. satırda k sayı bulunur (1 / 2 3 / 4 5 6 / 7 8 9 10 / ...). Soru: 1000. (genel olarak N.) satırın son elemanı nedir (ekrandan, 01:15:00)?
  - İlk çözüm: dış döngü i = 1..N, iç döngü j = 1..i ve her adımda `t = t + 1`. En içteki noktadan yaklaşık $N^2/2$ kez geçilir.
  - İkinci çözüm: iç döngü i kez 1 eklediği için yerine `t = t + i` yazılır; karmaşıklık $N$'e iner.
  - Üçüncü çözüm: son eleman 1'den N'e kadar sayıların toplamıdır, $t = \frac{N(N+1)}{2}$ (ekrandan, 01:30:00). İşlem sayısı N'den bağımsız, yani sabittir.
- Dizi ters çevirme
  - Örnek: A = [3, 5, 9, 6, 7] ters çevrilince [7, 6, 9, 5, 3] olur (ekrandan, 01:35:00).
  - Genel kural: i. eleman ile $(N - i + 1)$. eleman yer değiştirir.
  - Döngü 1'den N'e kadar giderse her çift iki kez değişir ve dizi eski hâline döner. Döngü $\lfloor N/2 \rfloor$'ye kadar gitmelidir.
- Palindrom
  - Tersi kendisine eşit olan diziye palindrom denir: "ala" palindromdur, "kalas" değildir (tersi "salak"); 1 2 4 6 4 2 1 dizisi palindromdur (ekrandan, 01:45:00).
  - Dizinin palindrom kontrolü ters çevirme algoritmasına benzer; yer değiştirme yerine `A[i] == A[N-i+1]` karşılaştırması yapılır. İlk eşitsizlikte çıkmak için `while` daha uygundur.
- 6 basamaklı palindrom sayılar
  - İlk çözüm: 100000'den 999999'a kadar her sayının altı basamağı ayrılır, 1.–6., 2.–5. ve 3.–4. basamaklar karşılaştırılır (ekrandan, 01:55:00). Yaklaşık 900.000 tekrar.
  - Bütün sayılara bakılacağı için `while` yerine `for` yeterlidir.
  - Hızlı çözüm: ilk üç basamak (100–999) seçilir, son üç basamak onun tersidir (örneğin 321 → 321123). 900 tekrar yeterlidir.
- N basamaklı palindrom sayıların sayısı
  - 6 basamaklı 900, 7 basamaklı 9000 palindrom vardır; 7 basamaklılar 6 basamaklı her palindromun ortasına 0–9 rakamları konarak elde edilir (ekrandan, 02:15:00).
  - Basamak sayısı t için: $PS = 9 \cdot 10^{\lfloor (t-1)/2 \rfloor}$ (ekrandan, 02:15:00).
  - Bu formül sabit sayıda işlem değildir; 10'un kuvvetini almak t'ye bağlı sayıda çarpma ister.

## Hocanın Özellikle Vurguladığı Kısımlar

- Önce çalışan bir çözüm, sonra iyileştirme
  - Algoritma geliştirirken önce kaba ama doğru çalışan bir prototip kurulur, ardından hız veya bellek açısından nasıl iyileştirilebileceği düşünülür.
- İyileştirmenin ölçütü duruma bağlıdır
  - Bellek kısıtlıysa biraz hızdan vazgeçilebilir, bellek boldsa daha fazla alan kullanıp hız kazanılabilir.
- Karmaşıklıkta en içteki yapıya bakılır
  - "En içteki noktadan kaç kez geçiyoruz?" sorusu karmaşıklığı belirler.
- Döngüyü kaldırmak ile sınırlarla oynamak farklıdır
  - Bir döngüden tamamen kurtulmak mertebe değiştirir ($10^9 \to 10^6$), başlangıç/bitiş değerleriyle oynamak yalnızca sabit çarpan kazandırır.
- Problemi analiz etmek en büyük kazancı verir
  - Üçgen probleminde $N(N+1)/2$ formülü sabit sayıda işleme indirir; Gauss'un toplam formülüne benzer. Kâğıt kalemle örüntü aramak bazen döngü iyileştirmesinden çok daha etkilidir.
- Sabit işlemin anlamı
  - Sabit işlem, işlem sayısının girdiye (N veya t) bağlı olmaması demektir; sayının belli olması yetmez. $10^{k}$ hesabı t'ye bağlı sayıda çarpma gerektirdiği için sabit değildir.
- Döngü türü seçimi
  - Erken çıkış gerekiyorsa (palindrom kontrolü) `while`, bütün aralığa bakılacaksa `for` uygundur. Her `while` `for` ile de yazılabilir.
- Gösterim
  - $\lfloor x \rfloor$ aşağı yuvarlama, $\lceil x \rceil$ yukarı yuvarlama anlamına gelir.

## Kısa Tekrar Notları

- Swap: `T = a; a = b; b = T;` (3 atama, 1 ek değişken).
- Ek değişkensiz swap: `a = a + b; b = a - b; a = a - b;` (yer kazancı, zaman kaybı).
- Pisagor üçlüsü, toplam 1000: üç döngü $10^9$, c = 1000 − a − b ile iki döngü $10^6$; sonuç 200, 375, 425.
- Sayı üçgeni: N. satırın son elemanı $N(N+1)/2$; N = 1000 için 500500. Karmaşıklık $N^2/2 \to N \to$ sabit.
- Dizi ters çevirme: i ↔ N − i + 1, i = 1 … $\lfloor N/2 \rfloor$.
- Palindrom kontrolü: `A[i] == A[N-i+1]`, ilk eşitsizlikte dur.
- 6 basamaklı palindromlar: 100–999 arası her sayıya tersini ekle; 900 adet.
- t basamaklı palindrom sayısı: $9 \cdot 10^{\lfloor (t-1)/2 \rfloor}$ (1→9, 2→9, 3→90, 4→90, 5→900, 6→900, 7→9000, 8→9000).

## Detaylı Açıklamalar

Ders, akış diyagramları üzerinden algoritma tasarımı ve iyileştirme pratiğine ayrıldı. Bütün çözümler beyaz tahtada akış diyagramı olarak çizildi; `for` döngüsü kutusu "değişken ← başlangıç | adım | bitiş" biçiminde gösterildi.

İlk konu swap işlemidir. Geçici değişkenli yöntemde önce a'nın değeri T'ye yedeklenir; böylece a'nın yeri boşalır ve b'nin değeri a'ya yazılabilir; son olarak T'deki eski a değeri b'ye yazılır. Ek değişken kullanmadan yapmak için toplama ve çıkarma kullanılır. Tahtadaki örnekte a = 2, b = 4 ile başlandı (ekrandan, 00:25:00): `a = a + b` sonrası a = 6, b = 4 olur. Bu durumda eski a değeri hâlâ $a - b = 2$ olarak elde edilebilir; bu değer b'ye yazılır (`b = a - b`, a = 6, b = 2). Eski b değeri de $a - b = 4$ ile elde edilir ve a'ya yazılır (`a = a - b`, a = 4, b = 2). Bu yöntemde ek değişken yoktur, ancak üç atamaya ek olarak üç aritmetik işlem yapılır; yani yerden kazanılır, hızdan kaybedilir. Bir öğrencinin önerdiği çarpma-bölme sürümü mantıken doğrudur, fakat değerlerden biri sıfırsa bölme yapılamaz, tam sayı/ondalıklı veri türlerinde sonuç bozulabilir ve çarpma-bölme toplama-çıkarmadan daha yavaştır.

İkinci problem, toplamı 1000 olan Pisagor üçlüsünü bulmaktır. Kaba çözümde a, b ve c'nin 1'den 1000'e kadar bütün kombinasyonları iç içe üç döngüyle üretilir ve en içte iki şart kontrol edilir; pozitiflik şartı döngü başlangıcıyla zaten sağlanmıştır. Bu noktadan $10^9$ kez geçilir. Öğrenci gruplarının önerdiği en etkili iyileştirme, c'yi döngüyle aramak yerine $c = 1000 - a - b$ ile doğrudan hesaplamaktır; böylece bir döngü ve toplam kontrolü ortadan kalkar ve geçiş sayısı $10^6$ olur. Döngü sınırlarını daraltan diğer öneriler (b'yi a + 1'den başlatıp sonuç sayısını ikiyle çarpmak, b'yi 1000 − a'ya kadar götürmek) yalnızca sabit bir oranda (yarıya, dörtte bire) kazanç sağlar.

Üçüncü problemde sayılar bir üçgene satır satır yazılır ve N. satırın son elemanı aranır. İki döngülü sayma çözümü N = 3 için elle izlendi: i = 1'de t = 1, i = 2'de t = 3, i = 3'te t = 6 olur (ekrandan, 01:20:00). İç döngü yalnızca i'ye kadar gittiği için kare alanın yarısını, yani bir üçgeni tarar; geçiş sayısı yaklaşık $N^2/2$'dir. İç döngü t'yi i kez birer artırdığına göre yerine `t = t + i` yazmak aynı sonucu verir ve karmaşıklığı N'e indirir. Satır sonlarındaki 1, 3, 6, 10, 15, 21, 28 değerleri incelendiğinde bunların 1'den N'e kadar sayıların toplamı olduğu görülür; böylece $t = N(N+1)/2$ ile sabit sayıda işlem yapılır.

Dizi ters çevirmede i. eleman $(N - i + 1)$. elemanla yer değiştirir. Akış diyagramında önce N, sonra dizinin elemanları okunur; ardından döngüde T ile swap yapılır ve dizi yazdırılır (ekrandan, 01:35:00). Döngü N'e kadar giderse N = 5 için 1↔5, 2↔4, 3↔3, 4↔2, 5↔1 değişimleri yapılır ve dizi değişmeden kalır; doğru üst sınır $\lfloor N/2 \rfloor$'dir. Palindrom kontrolünde aynı eşleşme kullanılır, ama yer değiştirme yerine eşitlik sorulur; bir eşitsizlik bulunduğunda dizi palindrom değildir ve döngüden çıkılabilir.

Son bölümde 6 basamaklı palindrom sayılar ele alındı. Bir sayı dizi olmadığı için basamaklarına bölme ve kalan işlemleriyle erişilir (her basamak için bir işlem, toplam altı işlem), sonra üç eşitlik kontrol edilir. Bu çözüm yaklaşık 900.000 sayıya bakar. Daha hızlı yol, palindromun ilk üç basamağı belirlenince son üç basamağın da belirlenmiş olmasıdır: 100'den 999'a kadar her sayı için tam bir palindrom üretilir (900 adet). Ortaya bir rakam eklemek 7 basamaklı palindromları verir (900 × 10 = 9000). Genel formül $9 \cdot 10^{\lfloor (t-1)/2 \rfloor}$'dir; ilk basamak 0 olamayacağı için 9 çarpanı gelir. Hoca bu formülün de sabit işlem olmadığını, kuvvet almanın t'ye bağlı olduğunu, iyi bir üs alma yöntemiyle $\log_2 t$ mertebesine inebileceğini belirtti.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
