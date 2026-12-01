# Ders 13 Çalışma Özeti

## Genel Konular

- Dinamik programlama (dynamic programming) yaklaşımı
  - 1950'lerde Bellman tarafından ortaya atılan bir yaklaşımdır. Ana problemin çözümü, alt problemlerin çözümleri kullanılarak elde edilir.
  - Daha çok optimizasyon problemlerinde, zaman zaman da kombinatorik problemlerde kullanılır. Amaç zaman karmaşıklığını düşürmektir.
  - Bellek açısından "bonkör" bir yaklaşımdır: alt problemlerin sonuçları bellekte saklanır, yineleme bağıntısı özyinelemeli çağrılarla değil bu saklanan sonuçlar üzerinden çözülür.
  - En iyilik ilkesi (principle of optimality): bir problemin optimal çözümüne ulaşmak için alt problemlerin optimal çözümleri elde edilip kullanılır.
- Fibonacci sayıları
  - Dizi: $0, 1, 1, 2, 3, 5, 8, 13, 21, 34, \dots$ (ekrandan, 00:10:00).
  - Yineleme bağıntısı: $F(n) = F(n-1) + F(n-2)$, $n > 1$; $F(0)=0$, $F(1)=1$.
  - Özyinelemeli kodda `fib(5)` çağrısı `fib(3)` ve `fib(4)`'ü, bunlar da yine `fib(2)` ve `fib(3)` gibi aynı alt problemleri tekrar tekrar çağırır.
  - Dinamik programlamada değerler bir diziye soldan sağa yazılır; her yeni değer, dizide saklanan önceki iki değerin toplamıdır. $F(8) = F(7) + F(6) = 13 + 8 = 21$.
- Bozuk para dizisi problemi (coin-row problem)
  - Dizideki paralardan, yan yana iki para seçmeden en büyük toplamı veren seçim aranır.
  - Bağıntı: $F(n) = \max\{c_n + F(n-2),\ F(n-1)\}$, $n > 1$; $F(0)=0$, $F(1)=c_1$ (ekrandan, 00:15:00).
  - Örnek dizi $5, 1, 2, 10, 6, 2$ için $F = 0, 5, 5, 7, 15, 15, 17$; en büyük toplam 17, seçilen paralar $c_1, c_4, c_6$ (5, 10, 2).
  - Zaman karmaşıklığı $\Theta(n)$, yer karmaşıklığı $\Theta(n)$; kaba kuvvette yaklaşık $2^n$ (ekrandan, 00:20:00).
- 0/1 sırt çantası problemi (knapsack problem)
  - Bir hırsızın, çuvalın taşıyabileceği ağırlık sınırını aşmadan en değerli eşyaları seçme problemi: $\sum v_i$ en büyüklenir, ağırlık kısıtı $W$ (ekrandan, 00:25:00).
  - İki parametre (eşya ve ağırlık) olduğu için iki boyutlu tablo kullanılır: satırlar eşyalar, sütunlar ağırlık sınırları.
  - Bağıntı (ekrandan, 00:35:00): $P[i,w] = P[i-1,w]$ eğer $w_i > w$; aksi halde $P[i,w] = \max\{P[i-1, w-w_i] + v_i,\ P[i-1,w]\}$. Başlangıç: $P[0,w]=0$, $P[i,0]=0$.
  - Örnek: $W=5$, eşyalar (ağırlık, değer): (2, 12), (1, 10), (3, 20), (2, 15). Sonuç 37; seçilen eşyalar 1, 2 ve 4.
  - Seçilen eşyaların bulunması: tablonun sağ alt köşesinden geriye gidilir.
- Robot ile para toplama problemi (robot coin collection)
  - $n \times m$ ızgarada sol üstten giren robot yalnız sağa ve aşağı hareket ederek sağ alt köşeye gider; en çok parayı toplayan yol aranır (ekrandan, 00:40:00).
  - Bağıntı: $F[i,j] = \max(F[i-1,j],\ F[i,j-1]) + C[i,j]$; sonuç $F[n,m]$.
  - Derste çözülen $5 \times 6$ örnekte en çok 5 para toplanır.
- Düzenleme uzaklığı (edit distance, Levenshtein algoritması), giriş
  - İki dizgi (string) arasındaki farkı ölçen bir metriktir (ekrandan, 00:45:00).
  - Üç işlem: değiştirme (substitution / replacement), silme (deletion), ekleme (insertion).
  - Yazım düzeltmede (autocorrect) kullanılır: yanlış yazılan kelimeye sözlükte en yakın kelimeler önerilir.
  - Örnek: $dist(\text{MATHS}, \text{ARTS}) = 3$.

## Hocanın Özellikle Vurguladığı Kısımlar

- Özyineleme her zaman verimli değildir
  - Fibonacci'nin özyinelemeli çözümü aynı işlemleri tekrar tekrar yapar. Önceki sonuçları saklamak bu tekrarı ortadan kaldırır.
- Dinamik programlamanın bedeli bellektir
  - Bozuk para dizisi probleminde zaman kaba kuvvetteki yaklaşık $2^n$'den $\Theta(n)$'e iner, ama mutlaka bir yer karmaşıklığı artışı olur.
- Optimizasyon probleminde mutlaka bir kısıt vardır
  - Bozuk para dizisinde kısıt komşu paraları almamak, sırt çantasında çuvalın ağırlık kapasitesidir.
- Değeri bulmak yetmez, hangi elemanların seçildiğini de bulmak gerekir
  - Bozuk para dizisinde: bir değer kendinden öncekiyle aynı değilse o para alınmıştır; sonra iki adım geriye gidilir.
  - Sırt çantasında: değer üstündekiyle aynıysa eşya alınmamıştır; farklıysa alınmıştır ve eşyanın ağırlığı kadar sola, bir satır yukarı gidilir.
- Sırt çantası tablosunda en iyi sonuç sağ alt köşededir
  - Bütün eşyalar ve bütün ağırlık sınırları hesaba katıldıktan sonra elde edilen değerdir.

## Kısa Tekrar Notları

- Dinamik programlama = alt problem sonuçlarını sakla, ana problemi onlarla çöz.
- En iyilik ilkesi: optimal çözüm, alt problemlerin optimal çözümlerinden kurulur.
- Fibonacci: $F(n)=F(n-1)+F(n-2)$; DP ile dizi doldurma, tekrar eden çağrı yok.
- Bozuk para dizisi: $F(n)=\max\{c_n+F(n-2), F(n-1)\}$; $\Theta(n)$ zaman, $\Theta(n)$ yer.
- Sırt çantası: $P[i,w]=\max\{P[i-1,w-w_i]+v_i,\ P[i-1,w]\}$ ($w_i \le w$ ise), değilse $P[i-1,w]$.
- Seçilenleri bulmak için tablo sondan başa izlenir.
- Robot para toplama: $F[i,j]=\max(F[i-1,j],F[i,j-1])+C[i,j]$.
- Düzenleme uzaklığı: değiştirme, silme, ekleme; iki kelime tablonun satır ve sütunlarına yerleştirilir.

## Detaylı Açıklamalar

- **Dinamik programlamanın mantığı.** Yineleme bağıntısı kurulabilen bir problemde, bağıntıyı doğrudan özyinelemeli fonksiyonla çözmek aynı alt problemleri defalarca hesaplatabilir. Dinamik programlama küçük alt problemlerden başlar, sonuçlarını bir dizi ya da tabloya yazar ve büyük problemi bu kayıtlı sonuçlardan hesaplar. Böylece zaman kazanılır, karşılığında bellek harcanır.

- **Fibonacci.** Ekrandaki özyinelemeli kod `n==0` için 0, `n==1` için 1 döndürür, aksi halde `fibonacci(n-1) + fibonacci(n-2)` döndürür (ekrandan, 00:10:00). `fib(5)` ağacında `fib(2)` ve `fib(3)` birden çok kez hesaplanır. Dizi tabanlı çözümde indis 0'dan 8'e kadar $0, 1, 1, 2, 3, 5, 8, 13, 21$ değerleri sırayla yazılır; her hücre yalnız soldaki iki hücreye bakar.

- **Bozuk para dizisi örneği** (ekrandan, 00:15:00). Paralar $c_1..c_6 = 5, 1, 2, 10, 6, 2$:

  | $n$ | 0 | 1 | 2 | 3 | 4 | 5 | 6 |
  |---|---|---|---|---|---|---|---|
  | $c_n$ | – | 5 | 1 | 2 | 10 | 6 | 2 |
  | $F(n)$ | 0 | 5 | 5 | 7 | 15 | 15 | 17 |

  - $F(2)=\max\{1+0, 5\}=5$, $F(3)=\max\{2+5, 5\}=7$, $F(4)=\max\{10+5, 7\}=15$, $F(5)=\max\{6+7, 15\}=15$, $F(6)=\max\{2+15, 15\}=17$.
  - Geri izleme: $F(6)=17 \ne F(5)=15$ olduğundan $c_6$ alınmıştır; $F(4)=15 \ne F(3)=7$ olduğundan $c_4$ alınmıştır; $F(2)=F(1)=5$ olduğundan $c_2$ alınmamış, $c_1$ alınmıştır. Seçim $\{c_1, c_4, c_6\} = \{5, 10, 2\}$, toplam 17.

- **Sırt çantası örneği** (ekrandan, 00:25:00 ve 00:35:00). $W=5$; eşyalar: 1 (2 kg, 12), 2 (1 kg, 10), 3 (3 kg, 20), 4 (2 kg, 15).

  | eşya \ $w$ | 0 | 1 | 2 | 3 | 4 | 5 |
  |---|---|---|---|---|---|---|
  | 0 | 0 | 0 | 0 | 0 | 0 | 0 |
  | 1 | 0 | 0 | 12 | 12 | 12 | 12 |
  | 2 | 0 | 10 | 12 | 22 | 22 | 22 |
  | 3 | 0 | 10 | 12 | 22 | 30 | 32 |
  | 4 | 0 | 10 | 15 | 25 | 30 | 37 |

  - Örnek hücre: $P[4,5]=\max\{P[3,3]+15,\ P[3,5]\}=\max\{22+15, 32\}=37$.
  - Geri izleme: $37 \ne 32$ → eşya 4 alındı, $5-2=3$; $P[3,3]=22=P[2,3]$ → eşya 3 alınmadı; $P[2,3]=22 \ne P[1,3]=12$ → eşya 2 alındı, $3-1=2$; $P[1,2]=12 \ne P[0,2]=0$ → eşya 1 alındı. Seçilenler 4, 2, 1; toplam ağırlık 5, değer 37.

- **Robot ile para toplama** (ekrandan, 00:40:00). İlk satır ve ilk sütun tek yönden beslenir: $F[1,j]=F[1,j-1]+C[1,j]$, $F[i,1]=F[i-1,1]+C[i,1]$. Diğer hücrelerde yukarıdan ve soldan gelen değerlerin büyüğüne o hücredeki para eklenir. Derste doldurulan $F$ tablosunun son hücresi 5'tir; yani robot en iyi yolda 5 para toplar.

- **Düzenleme uzaklığı** (ekrandan, 00:45:00). "sunny" ile "sumny" arasında bir değiştirme, "sunny" ile "suny" arasında bir silme, "sunny" ile "sunnyy" arasında bir ekleme vardır; üçünde de uzaklık 1'dir. MATHS ile ARTS arasındaki uzaklık 3'tür. Dinamik programlamayla çözümde iki kelimeden biri satırlara, biri sütunlara yazılır; harfler aynıysa bir işlem, farklıysa bir ceza puanı uygulanır. Ayrıntılı çözüm bir sonraki derse bırakıldı.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
