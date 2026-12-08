# Ders 6 Lab Çalışma Özeti: Sıralama Karmaşıklığı, Yığın ve Kuyruk Quiz Soruları

## Genel Konular

- Sıralı ve ters sıralı dizilerde sıralama algoritmalarının çalışma zamanı
  - Küçükten büyüğe sıralı bir A dizisi ile büyükten küçüğe sıralı bir B dizisi, seçmeli (selection), kabarcık (bubble) ve eklemeli (insertion) sıralamayla küçükten büyüğe sıralandığında çalışma zamanı mertebesi Büyük-O cinsinden incelendi (ekrandan, 00:35:00).
  - Seçmeli sıralama girdiden bağımsız olarak bütün karşılaştırmaları "körlemesine" yaptığı için iki dizide de $O(n^2)$ sürer.
  - Kabarcık ve eklemeli sıralama zaten sıralı dizide $O(n)$, ters sıralı dizide $O(n^2)$ sürer.
- Yığın (stack) ile parantez dengesi kontrolü
  - Yalnız küme parantezi işleyen bir C kod parçasının hangi girdide dengesizliği yakalayamadığı ve neden yakalayamadığı tartışıldı (ekrandan, 00:40:00).
  - Hatanın kaynağı: döngü bittikten sonra yığının boş olup olmadığı kontrol edilmiyor. Açılış parantezi fazla olan girdi (ör. `{{{}}`) yığında eleman bırakır ama hata mesajı basılmaz.
- Yığında bulunabilecek en fazla eleman sayısı
  - 3 açılış ve 4 kapanış parantezi içeren bir girdide yığında aynı anda en fazla 3 eleman bulunabilir; çünkü yığına yalnız açılış parantezleri atılır.
  - Infix ifadeyi postfix'e çeviren yığın algoritmasında, verilen ifade için yığında aynı anda en fazla 4 operatör bulunduğu söylendi; parantez de operatör gibi yığına girer. <!-- BELİRSİZ: sorudaki infix ifade kayıtta okunmuyor, kare yok. -->
- Dizi ile kuyruğun dolma koşulu
  - `MAXSIZE` boyutlu (dairesel olmayan) dizi kuyrukta kuyruk `rear = MAXSIZE-1` olduğunda doludur (ekrandan, 00:50:00).
- İki yığınla kuyruk gerçekleştirme
  - `enqueue` elemanı `s1`'e push eder; `dequeue`, `s2` boşsa `s1`'deki bütün elemanları pop edip `s2`'ye push eder, sonra `s2`'den pop eder (ekrandan, 00:45:00).
  - Boş kuyrukla başlayıp $n$ enqueue ve $m \le n$ dequeue yapıldığında push sayısı $A$ ve pop sayısı $B$ için sınırlar incelendi.

## Hocanın Özellikle Vurguladığı Kısımlar

- Büyük-O ile mertebe istenir
  - Sıralı diziyi kabarcık ya da eklemeli sıralamayla işlemek $n$ mertebesinde karşılaştırma gerektirir; buraya her durumda $n^2$ yazmak yanlıştır.
  - Büyük-O ile küçük-o farklı notasyonlardır; küçük-o'da eşitlik durumu farklıdır, ikisi birbirinin yerine yazılamaz.
- Seçmeli sıralamanın en iyi ve en kötü durumu aynıdır
  - Dizi baştan doğru sıralı olsa bile bütün karşılaştırmaları tek tek yaptığı için her zaman $n^2$ mertebesindedir.
- Parantez kontrolünde döngü sonu kontrolü
  - Şıklara bakarak bile cevap bulunabilir: açılış parantezi kapanıştan fazla olan tek şık, programın hatayı bulamadığı şıktır.
- Kod analiziyle uç noktaları bulmak
  - İki yığınlı kuyruk sorusunun amacı, verilen kodu izleyerek push ve pop sayılarının en az ve en çok değerlerini (sıkı sınırları) bulmaktır.

## Kısa Tekrar Notları

- Seçmeli sıralama: sıralı ve ters sıralı dizide $O(n^2)$.
- Kabarcık sıralama: sıralı dizide $O(n)$, ters sıralı dizide $O(n^2)$.
- Eklemeli sıralama: sıralı dizide $O(n)$ (yer değiştirme yok), ters sıralı dizide $O(n^2)$.
- Parantez kontrolünde döngü bitince yığın boş değilse ifade dengesizdir; bu kontrol yoksa fazla açılış parantezi gözden kaçar.
- Parantez kontrolünde yığın boyu en fazla açılış parantezi sayısı kadar olur.
- Infix'ten postfix'e çeviride parantezler de yığına girer.
- Dairesel olmayan dizi kuyruk `rear = MAXSIZE-1` olduğunda doludur.
- İki yığınlı kuyrukta her eleman en çok bir kez `s1`'den `s2`'ye taşınır; dequeue edilen her eleman mutlaka taşınmıştır.
- İki yığınlı kuyrukta: $n+m \le A \le 2n$ ve $2m \le B \le n+m$.

## Detaylı Açıklamalar

- **Sıralama algoritmaları ve girdi düzeni.** Soruda A dizisi küçükten büyüğe (ör. 1, 2, 3, 5, 8), B dizisi büyükten küçüğe (ör. 8, 5, 3, 2, 1) sıralıdır ve ikisi de küçükten büyüğe sıralanacaktır. Seçmeli sıralama her adımda kalan bölümün en küçüğünü bulmak için iç içe iki döngüyle bütün karşılaştırmaları yapar; dizinin önceden sıralı olması bunu değiştirmez, bu yüzden iki dizide de $O(n^2)$ olur. Kabarcık sıralama sıralı dizide yaklaşık $n$ mertebesinde karşılaştırma yapar (katsayı önemsenmez), ters sıralı dizide ise $n^2$ mertebesinde karşılaştırma ve yer değiştirme gerekir. Eklemeli sıralama sıralı diziye uygulandığında hiçbir yer değiştirme (swap) yapmaz, toplam iş $n$ mertebesindedir; ters sıralı dizi en kötü durumdur ve $O(n^2)$ sürer. Soru yalnız mertebeyi istediği için $3n+7$ gibi tam ifadeler gerekmez.
  - Ek bilgi (derste anlatılmadı): kabarcık sıralamanın sıralı dizide $O(n)$ sürmesi, bir geçişte hiç yer değiştirme olmazsa döngüyü bitiren bayraklı sürüm için geçerlidir; bayraksız sürüm her durumda $O(n^2)$ karşılaştırma yapar.
- **Parantez dengesi kodu.** Kod (ekrandan, 00:40:00) her karakter için şunu yapar: `{` ise `push(1)`, `}` ise ve yığın boş değilse `pop()`, değilse "Kod blokları dengesiz" yazar. Şıklar `{}}{{}`, `{{}}}{}`, `{{{}}{}}}`, `{{{}}`, `{{}{}}}` biçimindedir. Kapanış parantezi fazla olan girdilerde bir noktada yığın boşken `}` gelir ve hata yakalanır. `{{{}}` girdisinde ise üç kez push, iki kez pop yapılır, döngü biter ve yığında bir eleman kalır; döngü sonunda "yığın boş mu" kontrolü olmadığı için program hatayı bulamaz.
- **Yığında en fazla eleman.** Parantez kontrolünde yalnız açılış parantezleri yığına atılır, kapanışlar yığında tutulmaz. Bu yüzden 3 açılış ve 4 kapanış içeren bir girdide yığın en fazla 3 eleman tutar; bu, üç açılışın art arda geldiği durumdur. Infix'ten postfix'e çevirmede ise operatörler önceliklerine göre yığına atılır ya da yığından çıkarılır; parantez de yığına girip kapanış parantezi gelince çıkarıldığı için sayılır. Sorudaki ifade için en çok 4 operatörün aynı anda yığında olduğu söylendi.
- **Kuyruğun dolma koşulu.** `MAXSIZE` boyutlu düz dizi kuyrukta `rear` son indise, yani `MAXSIZE-1`'e ulaşınca kuyruk doludur. `rear = front` ya da `front = rear+1` gibi şıklar bu tanıma uymaz; mod alan şıklar dairesel kuyruğa ait ifadelerdir.
- **İki yığınla kuyruk.** Her enqueue tam bir push yapar, yani $n$ push kesindir. Dequeue edilen her eleman önce `s1`'den pop, `s2`'ye push edilir, sonra `s2`'den pop edilir. Taşınan eleman sayısı $k$ ise $m \le k \le n$ olur ve $A = n + k$, $B = k + m$ bulunur. Buradan $n+m \le A \le 2n$ ve $2m \le B \le n+m$ çıkar. Derste doğru kabul edilen şık "$n+m \le A < 2n$ ve $2m \le B \le n+m$" idi.
  - Ders sonrası not: $A$ için üst sınır kesin değil eşitliklidir. Örneğin $n$ eleman enqueue edildikten sonra tek bir dequeue yapılırsa bütün elemanlar `s2`'ye taşınır ve $A = 2n$ olur; bu yüzden doğrusu $A \le 2n$'dir (python benzetimiyle denetlendi). Derste de şıklardaki eşitlikler yüzünden birden çok şıkkın doğru sayılabileceği konuşuldu.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
