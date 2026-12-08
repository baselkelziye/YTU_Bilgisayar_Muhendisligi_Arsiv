# Ders 1 Çalışma Özeti: Algoritma ve Veri Yapılarına Giriş, Algoritmayı İfade Etme, OBEB, Eratosthenes Kalburu ve Seçmeli Sıralama

## Genel Konular

- Algoritma kavramının kökeni
  - "Algoritma" sözcüğü, 780-850 yılları arasında yaşamış İranlı matematikçi ve gökbilimci el-Hârizmî'nin adından gelir (ekrandan, 00:10:00).
  - el-Hârizmî'nin en bilinen katkısı ikinci dereceden denklemlerin köklerinin hesabıdır; 825 yılında "Al-jabr" adlı eserini yazmıştır ("cebir" sözcüğü buradan gelir).
  - Eser 1300'lerde Latinceye "Algoritmi de numero Indorum" (Hint rakamları ile hesap) adıyla çevrilmiş, "algoritma" sözcüğü dünya dillerine buradan geçmiştir.
  - Ders sonrası not: Slaytta ve derste çeviri tarihi "1300'ler" ve kaynak eser "Al-jabr" diye geçti; "Algoritmi de numero Indorum" büyük olasılıkla el-Hârizmî'nin Hint rakamlarıyla hesap üzerine yazdığı ayrı bir eserin 12. yüzyıldaki Latince çevirisidir.
- Algoritma ve algoritma tasarımı
  - Algoritma, bir problemin işlemlerle çözümünde izlenecek yolun teorik olarak oluşturulmasıdır (ekrandan, 00:15:00).
  - Örnek problemler: bir sayı dizisini sıralamak, haritada iki nokta arasındaki en kısa yolu bulmak, bir iş için zaman planı yapmak, web arama sorgularını yanıtlamak.
  - Bir algoritma bir programlama dilinde ifade edildiğinde **program** adını alır.
  - Tanım: Algoritma, belirli bir problemi çözmek için art arda uygulanacak **kesin** direktiflerden oluşan **sonlu** bir kümedir; mantıklı ve doğru tüm girdiler için **doğrudur** ve doğru çıktıyı sonlu bir zamanda üretir (ekrandan, 00:20:00).
  - Günlük hayattan örnek: diş fırçalama adımları (fırçayı al, macunu koy, fırçala, ağzını çalkala, fırçayı temizle, yerine koy).
- Bir algoritmanın taşıması gereken özellikler
  - Anlaşılırlık (unambiguity): adımlar, girdiler ve çıktılar net ve tek anlamlı olmalı.
  - Girdi: sıfır ya da daha fazla, iyi tanımlanmış girdi.
  - Çıktı: en az bir, iyi tanımlanmış çıktı.
  - Sonlanma: belirli sayıda adımdan sonra durmalı.
  - Yapılabilirlik (feasibility): eldeki imkânlarla gerçekleştirilebilmeli.
  - Bağımsızlık (independence): herhangi bir programlama diline ya da kütüphaneye bağlı olmamalı.
- Genel algoritmik problemler (ekrandan, 00:25:00)
  - Sıralama, arama, metin (string) işleme, graf problemleri, kombinatoryal problemler, geometrik problemler, nümerik problemler.
  - Harita problemi graf veri yapısıyla modellenir: düğümler noktalar, kenarlar yollar, kenar ağırlıkları yol hızı ya da trafik yoğunluğu olur.
- Veri ve verinin bellekte tutulması
  - Veri, algoritmaların işlediği temel elemandır: sayı, metin, resim, ses olabilir; bilgisayarda hepsi sonuçta sayısal ifadedir.
  - Aynı 32 bitlik veri farklı biçimlerde gösterilebilir (ekrandan, 00:30:00): işaretsiz tamsayı `1111573057`, ham ikilik `01000010010000010100001001000001`, dörtlü gruplar `0100 0010 0100 0001 0100 0010 0100 0001`, onaltılık `42 41 42 41`, ASCII `B A B A`.
  - İşaretli tamsayıda bir bit işaret için kullanıldığından büyüklük için 31 bit kalır.
  - Bellekte hem veri hem program komutları durur; işlemcideki register'lar anlık değişkenleri, program sayacı (pc) sıradaki komutun adresini tutar (ekrandan, 00:35:00).
- Veri yapısı
  - Verinin, algoritmaların onu etkin biçimde erişip değiştirebilmesi için bellekte belirli bir düzende tutulma biçimidir.
  - Örnekler: dizi, dinamik dizi, bağlı liste, yığın (stack), kuyruk, hash tablosu, ağaç, heap, küme, sözlük.
  - Veri yapıları bizim kurduğumuz mantıksal kurgulardır; arka planda veri yine sıfırlar ve birlerdir.
- Neden veri yapıları gerekli: seyrek matris örneği (ekrandan, 00:40:00)
  - $n=1000$ için $n\times n$ matriste yalnız 1. sütun, n. sütun ve köşegen dolu, gerisi 0 ise tüm matris için 1.000.000 göz ayırmak yerine yalnız sıfırdan farklı değerler ve indisleri tutulabilir.
- Neden algoritma tasarlarız: arama örneği (ekrandan, 00:45:00)
  - 3000 mektup, her biri 20 satır, her satırda 10 kelime: toplam 600.000 kelime. Belirli bir kelimenin geçtiği yerler aranıyor, her karşılaştırma 1 saniye, kelimeler A-Z sıralı.
  - Sıralı karşılaştırma: $600.000$ saniye $\approx 166$ saat (yaklaşık 7 gün).
  - İkili arama: $\log_2 600.000 \approx 20$ saniye.
- Algoritmik program tasarımı (ekrandan, 00:50:00)
  - Problemin bilgisayarda çözülecek biçimde adım adım ortaya konması ve bir programlama aracıyla kodlanmasıdır.
  - İşlemler alternatif yoruma izin vermeden, öncelik sıraları gözetilerek ayrıntılı tanımlanır; komutlar uygulanabilir olmalı, komut sayısı sonsuz olmamalıdır.
  - Kullanılan alt programlar (ör. "sırala") da ayrıca tanımlanmalıdır.
- Algoritma tasarım teknikleri (ekrandan, 01:05:00)
  - Kaba kuvvet (brute force): selection sort.
  - Açgözlü (greedy): Prim en küçük kapsayan ağaç, Dijkstra en kısa yol.
  - Böl ve yönet (divide and conquer): merge sort, quick sort; azalt ve yönet (decrease and conquer): insertion sort; değiştir ve yönet (transform and conquer): heap sort.
  - Dinamik programlama: doğrusal karmaşıklıkla Fibonacci hesabı.
  - Artımlı iyileşme (iterative improvement): Newton yöntemiyle kök bulma.
  - Geri takip (backtracking): Sudoku çözme.
- Algoritma hazırlama süreci (ekrandan, 01:15:00)
  - Tasarım (design), doğruluğu ispat (validation), analiz (analysis), uygulama (implementation), test.
- Algoritmayı ifade etme: sözde kod
  - Yarı programlama dili, yarı konuşma dili ile yazılır; tek bir standardı yoktur.
  - Başlıkta algoritmanın adı, parametreleri, amacı, ön ve son koşulları, döndürdüğü değer yazılır; adımlar alt numaralarla (1, 1.2.1 gibi) ya da girintiyle düzenlenir (ekrandan, 01:30:00).
  - Dijkstra'ya göre her algoritma yalnız üç yapıyla yazılabilir: **dizilim**, **seçim**, **döngü** (ekrandan, 01:25:00).
  - Atama `:=` ya da `←` ile, eşitlik kontrolü tek `=` ile, dizi indisi köşeli parantezle (`dizi[i]`) gösterilir; dile özgü `==` gibi operatörler kullanılmaz.
  - Döngüler: `while ... do ... end while`, `repeat ... until`, `for i := 0 to n-1 do ... end for`; seçim: `if ... then ... else ... end if`.
- Algoritmayı ifade etme: akış diyagramı
  - Başla/bitir için yuvarlatılmış şekil, veri girişi için delikli kart şekli, çıktı için yazıcı çıktısı şekli, işlemler için dikdörtgen kullanılır.
  - Karar için bu derste altıgen tercih edilir (eşkenar dörtgen Fortran'ın üç çıkışlı IF'inden kalma bir alışkanlıktır); çıkış kolları mutlaka D/Y (T/F) ile etiketlenir.
  - `for` döngüsü başlangıç, bitiş koşulu ve artım ile gösterilir; döngü sonu küçük bir üçgenle işaretlenir.
  <!-- BELİRSİZ: Akış diyagramı şekillerinin slayttaki çizimleri kareye girmedi; şekiller altyazıdaki tarife göre yazıldı. -->
- OBEB (en büyük ortak bölen) problemi
  - Ortaokul yöntemi (iki sayıyı asal çarpanlarına ayır, ortak çarpanları çarp) asal çarpanlara ayırma alt programı tanımlanmadıkça tam bir algoritma sayılmaz; tanımlansa da etkin değildir.
  - Öklid algoritması: $\text{obeb}(m,n)=\text{obeb}(n, m \bmod n)$, $n=0$ olunca sonuç $m$.
  - Örnekler: $\text{obeb}(60,24)=12$, $\text{obeb}(1785,546)=21$.
- Eratosthenes kalburu
  - $n$'ye kadar asal sayıları bulmak için: ilk işaretlenmemiş sayı asaldır, onun katları elenir; katlar sayının karesinden başlanarak elenir; $\sqrt{n}$'e kadar gitmek yeterlidir.
  - $n=100$ için 25 asal sayı kalır.
- Sıralama problemi ve seçmeli sıralama (selection sort)
  - Girdi $\langle a_1,\dots,a_n\rangle$; çıktı, girdinin $a'_1 \le a'_2 \le \dots \le a'_n$ koşulunu sağlayan bir permütasyonudur.
  - Eşit elemanların girdideki sırası çıktıda korunmak zorunda değildir; bu ayrıca istenirse ek bir koşul tanımlanır.
  - Selection sort her adımda kalan elemanların en küçüğünü bulup sıradaki göze yerleştirir (swap).
  - Yaklaşık $n^2/2$ karşılaştırma, en çok $n-1$ yer değiştirme yapar.

## Hocanın Özellikle Vurguladığı Kısımlar

- Algoritma programlama dilinden bağımsızdır.
  - Belirli bir dilin özel fonksiyonuna ya da kütüphanesine dayanan çözüm algoritma sayılmaz; çözüm genel geçer olmalıdır.
- Algoritma sonlu zamanda ve doğru sonuç üretmelidir.
  - Sonsuz direktif dizisi ya da "bir gün biter" denen işlem algoritma değildir. Girdi kümesi (ör. negatif sayılar) ön koşul olarak belirtilmezse algoritmanın o girdilerde de doğru çalışması beklenir.
- Ders kapsamında aksi söylenmedikçe bütün logaritmalar 2 tabanındadır.
- Tasarladım bitti denmez.
  - Tasarımdan sonra algoritma örnek girdiler üzerinde adım adım (debug eder gibi) analiz edilmeli; kod yazıldıysa o da test edilmelidir. Analiz, tasarımdaki hataları (ör. tek sayı ya da negatif sayı gelince çalışmama) ortaya çıkarır.
- Akış diyagramında karar kolları mutlaka doğru/yanlış diye etiketlenmelidir.
  - Etiket yoksa hangi kolun hangi duruma ait olduğu anlaşılamaz.
- Sözde kodda değişken adları anlamlı seçilmelidir.
  - Tek harfli ya da genel adlar algoritmayı okumayı zorlaştırır.
- Hiçbir algoritma her koşulda en iyi değildir.
  - Selection sort genelde yavaştır ama en çok $n-1$ yer değiştirme yaptığı için yer değiştirmenin pahalı olduğu durumlarda (disk, teyp) tercih edilebilir.

## Kısa Tekrar Notları

- Algoritma: kesin direktiflerden oluşan, sonlu, doğru girdiler için doğru çıktıyı sonlu zamanda üreten küme.
- Özellikler: anlaşılırlık, girdi (0 ya da daha fazla), çıktı (en az 1), sonlanma, yapılabilirlik, dil bağımsızlığı.
- Algoritma bir dilde yazılınca programdır.
- Veri yapısı: verinin bellekte etkin erişim için düzenlenme biçimi.
- Seyrek matriste yalnız sıfırdan farklı değerler ve indisleri tutulur.
- 600.000 kelimede sıralı arama ≈ 166 saat, ikili arama ≈ 20 saniye (karşılaştırma başına 1 saniye).
- Tasarım teknikleri: kaba kuvvet, açgözlü, böl ve yönet (azalt ve yönet, değiştir ve yönet), dinamik programlama, artımlı iyileşme, geri takip.
- Süreç: tasarım, doğrulama, analiz, uygulama, test.
- Dijkstra: dizilim, seçim, döngü yeterlidir.
- Öklid: $\text{obeb}(m,n)=\text{obeb}(n, m \bmod n)$, $\text{obeb}(m,0)=m$.
- Eratosthenes: katları karesinden başlayarak ele, $\sqrt{n}$'de dur.
- Selection sort: ≈ $n^2/2$ karşılaştırma, en çok $n-1$ yer değiştirme.

## Detaylı Açıklamalar

- **Algoritma ile program farkı.** Algoritma bir çözümün teorik adımlarıdır; aynı algoritma herhangi bir dilde kodlandığında (Java, C++, C# gibi) program olur (ekrandan, 00:15:00). Bu yüzden önce düşünülür, adımlar sözde kod ya da akış diyagramıyla ifade edilir, sonra kodlanır.

- **Verinin farklı gösterimleri** (ekrandan, 00:30:00). `1111573057` sayısı bellekte 32 bitlik `01000010010000010100001001000001` dizisi olarak durur. Bitler dörtlü gruplanınca `0100 0010 0100 0001 ...` elde edilir; her dört bit bir onaltılık basamaktır ve sayı `42 41 42 41` olur. Bu baytlar ASCII tablosunda `B`, `A`, `B`, `A` karakterlerine karşılık gelir. Yani aynı fiziksel bit dizisi tamsayı, onaltılık ya da metin olarak yorumlanabilir.

- **Seyrek matris örneği** (ekrandan, 00:40:00). $1000\times1000$ matris 1.000.000 göz demektir. Yalnız 1. sütun, n. sütun ve köşegen doluysa sıfırdan farklı değerlerin satır ve sütun indisleriyle birlikte saklanması belleği çok küçültür. Derste köşegen için yaklaşık 1450 değer, toplam 3450 değer ve indislerle 6900 sayı hesaplandı; indisler 1000'den küçük olduğu için 16 bitle de tutulabilir.
  - Ders sonrası not: Hoca köşegendeki eleman sayısını yaklaşık $\sqrt{2}\cdot 1000 \approx 1414$ (yuvarlak 1450) aldı; doğrusu $n\times n$ matrisin köşegeninde $n=1000$ eleman vardır. Üç kümenin kesişen iki köşe gözüyle birlikte sıfırdan farklı göz sayısı $3\cdot1000-2=2998$'dir. Her biri için $(i, j, \text{değer})$ üçlüsü tutulursa yaklaşık 9000 sayı eder; bu da 1.000.000'un %1'inden azdır, yani sonuç değişmez.

- **Arama örneği** (ekrandan, 00:45:00). 3000 mektup × 20 satır × 10 kelime = 600.000 kelime. Kaba kuvvet çözümde 1'den 600.000'e kadar her kelime aranan kelimeyle karşılaştırılır: 600.000 saniye ≈ 166,7 saat ≈ 7 gün. Kelimeler sıralı olduğundan ikili arama uygulanırsa karşılaştırma sayısı $\log_2 600.000 \approx 19,2$, yani yaklaşık 20 saniye olur. "Aranan harften sonra dur" iyileştirmesi en kötü durumda (aranan kelime en sondaysa) yine bütün listeyi gezer.

- **Sözde kod örnekleri.**

  ```text
  Algoritma ToplamHesapla (dizi)
      Verilen dizinin elemanlarının toplamını hesaplar
      Girdi: n elemanlı tamsayı dizisi
      Çıktı: dizinin elemanlarının toplam değeri
  1 toplam := 0
  2 for i := 1 to n do
      1 toplam := toplam + dizi[i]
  3 endfor
  4 return toplam
  end ToplamHesapla
  ```

  (ekrandan, 01:35:00). Derste bir öğrencinin sorusu üzerine, parametre olarak $n$'nin de verilmesinin (`ToplamHesapla(dizi, n)`) daha doğru olacağı söylendi.

- **Öklid algoritması.** Adımlar: (1) $n=0$ ise $m$'yi döndür ve dur; (2) $m$'yi $n$'ye böl, kalanı $r$'ye ata; (3) $m \leftarrow n$, $n \leftarrow r$, 1. adıma git. Akış diyagramı karşılığı: $n \ne 0$ olduğu sürece $r \leftarrow m \bmod n$, $m \leftarrow n$, $n \leftarrow r$; döngü bitince $m$ döndürülür.
  - $60, 24$: $60 \bmod 24 = 12$, $24 \bmod 12 = 0$; sonuç 12.
  - $1785, 546$: kalanlar 147, 105, 42, 21, 0; sonuç 21.
  - Ders sonrası not: Hoca ikinci örnek için "6 adımda, 6 mod işlemiyle" dedi; zincirde 6 OBEB ifadesi vardır ama mod işlemi 5 tanedir (python ile doğrulandı).
  <!-- BELİRSİZ: OBEB slaytı kareye girmedi; sözde kod ve akış diyagramı altyazıdan kuruldu. -->

- **Eratosthenes kalburu.** 2'den $n$'ye kadar sayılar bir diziye konur. $p=2$'den $\lfloor\sqrt{n}\rfloor$'e kadar, $A[p] \ne 0$ ise $j = p\cdot p$'den başlayarak $j \le n$ olduğu sürece $A[j] \leftarrow 0$, $j \leftarrow j+p$. Sonunda sıfırdan farklı kalan elemanlar asaldır. $n=100$ için 2, 3, 5, 7 ile eleme yapılır; 11'in karesi 121 > 100 olduğu için durulur ve 25 asal kalır (python ile doğrulandı).
  <!-- BELİRSİZ: Kalbur sözde kodu kareye girmedi; altyazıdan kuruldu. -->

- **Seçmeli sıralama.** `for i := 0 to n-2`: `min := i`; `for j := i+1 to n-1`: `A[j] < A[min]` ise `min := j`; sonra `tmp := A[i]`, `A[i] := A[min]`, `A[min] := tmp`. Derste `8, 5, 2, 6, 9, 3, 1, 4, 0, 7` dizisi adım adım sıralandı ve `0, 1, ..., 9` elde edildi. Yer değiştirme iç döngüden bağımsız olduğu için en çok dış döngü sayısı kadardır.
  - Ders sonrası not: Hoca "n tane yer değiştirme" dedi; dış döngü $n-1$ kez döndüğü için en çok $n-1$ yer değiştirme olur. Karşılaştırma sayısı tam olarak $n(n-1)/2 \approx n^2/2$'dir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
