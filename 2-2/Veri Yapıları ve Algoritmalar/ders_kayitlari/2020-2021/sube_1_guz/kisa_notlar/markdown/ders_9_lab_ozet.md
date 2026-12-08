# Ders 9 Lab Çalışma Özeti: Vize Sorularının Değerlendirmesi: Aralık Sayma, Bağlı Listenin Ortası ve Heap Sorusu

## Genel Konular

- Uygulama saatinin yapısı
  - Bu oturumda yeni konu işlenmez. Vize sınavındaki algoritma soruları öğrencilerle birlikte tartışılır ve çözüm fikirleri gösterilir.
- Bağlı listenin ortadaki elemanını bulma
  - Düz çözüm: listeyi bir kez baştan sona gezip eleman sayısını bulmak, sonra baştan tekrar yarısına kadar ilerlemek. Bu yaklaşık bir buçuk gezinti eder.
  - Beklenen çözüm: iki işaretçi tutmak. Biri ikişer ikişer, diğeri birer birer ilerler. Hızlı işaretçi `NULL`'a ulaştığında yavaş olan ortadaki elemandadır.
  - Böylece tek gezinti ve $O(1)$ ek bellekle iş biter.
- Bir sayının kaç aralıkta yer aldığını logaritmik zamanda bulma
  - Soru: $n$ tane tam sayı aralığı veriliyor. Verilen bir sayının kaç aralıkta geçtiği en kötü durumda logaritmik mertebede bulunmalıdır.
  - Çözüm fikri: aralıkların başlangıçlarını bir ağaçta, bitişlerini ayrı bir ağaçta tutmak.
  - Sorgu: (sayıdan küçük başlangıç sayısı) $-$ (sayıdan küçük bitiş sayısı).
  - Örnek veri (ekrandan, 00:40:00): 2-11, 4-5, 7-13, 8-20, 25-30. Sorgu 9 için $4-1=3$, sorgu 22 için $4-4=0$.
  - İç içe aralıklarla da çalıştığı bir öğrencinin örneğiyle denenir.
- Binary heap'te `extract_max` sonrası eleman tahmini
  - Harf değerli bir max-heap'te `extract_max` yapılır. Son yapraktaki bilinmeyen elemanın kökten aşağı kaydırılıp nereye yerleştiğine bakılarak değeri için olası harfler bulunur.
- Sonraki konu: alt dizgi (substring) arama
  - Kaba kuvvet (brute force), Horspool, Boyer-Moore ve Rabin-Karp algoritmaları işlenecektir. Knuth-Morris-Pratt anlatılmayacaktır.

## Hocanın Özellikle Vurguladığı Kısımlar

- "Logaritmik" anahtar kelimedir
  - Bir sorguda en kötü durumda $\log n$ mertebesi isteniyorsa yüksekliği $\log n$ olan bir ağaç ya da heap gibi bir yapı düşünülmelidir.
  - Heap yalnızca kökte en büyüğü (ya da en küçüğü) garanti eder; aralık sayma için uygun değildir, ikili arama ağacı uygundur.
- Hemen kod yazmaya başlamamak
  - Bağlı liste sorusunda beklenen, iki üç dakika durup daha verimli bir yol düşünmektir (iki işaretçi). Körlemesine algoritma çizmeye başlamak doğru değildir.
- Heap özelliğinin mantığı
  - Bir düğüm ebeveyninden küçük, çocuklarından büyük olmak zorundadır. Bilinmeyen elemanın olası değerleri bu iki sınırdan çıkar.
- Veri yapılarını kendiniz kodlayın
  - Max/min heap oluşturma, eleman çıkarma, ekleme, heap sort gibi fonksiyonları yazıp saklamak, ileride bu yapılara ihtiyaç duyulan ödevlerde büyük kolaylık sağlar.

## Kısa Tekrar Notları

- Bağlı listenin ortası: hızlı (2 adım) ve yavaş (1 adım) işaretçi, tek gezinti, $O(1)$ ek bellek.
- $x$ sayısını içeren aralık sayısı $= |\{\text{başlangıç} < x\}| - |\{\text{bitiş} < x\}|$.
  - Sonu $x$'ten önce olan her aralığın başı da $x$'ten öncedir; fark tam olarak $x$'i içeren aralıkları verir.
  - Sorgu değeri aralık uçlarına eşit değildir; eşitlik karmaşası olmasın diye soru böyle kurulmuştur.
- Sıralı veriyle kurulan ikili arama ağacı bağlı listeye döner (en kötü durum); rastgele sırada gelen veride ağaç daha dengeli olur.
- `extract_max`: son eleman köke taşınır, her adımda büyük çocukla yer değiştirerek aşağı iner.
- Heap sorusunun cevabı: H'den büyük, N'den küçük harfler: I J K L M; tekrar eden harfler çıkarılırsa I J M.
- Sonraki konu: brute force, Horspool, Boyer-Moore, Rabin-Karp.

## Detaylı Açıklamalar

- Bağlı listenin ortası
  - Akla ilk gelen çözümde listenin sonuna kadar gidilip eleman sayısı bulunur (örneğin 16), ardından baştan başlayarak yarısına (8) kadar `next` ile ilerlenir. Bu iki ayrı gezinti, karmaşıklık olarak bir buçuk tur demektir.
  - Hocanın aradığı çözüm, bir öğrencinin de sınavda yazdığı iki işaretçi yöntemidir: biri ikişer, diğeri birer düğüm ilerler. Hızlı işaretçi listenin sonunu gördüğünde yavaş işaretçi tam ortadadır. Tek gezinti yeterlidir ve yalnızca bir ek işaretçi kullanılır.
  - Bir öğrenci bu tekniği bağlı listede ikili arama örneğinden bildiğini söyler; hoca sorunun ikili arama sorusu olmadığını, yalnızca ortadaki elemanı bulmayı ölçtüğünü belirtir.
- Aralık sayma sorusu
  - <!-- BELİRSİZ: Sorunun tam metni ekranda gösterildi ama bu ana ait kare yok; metin altyazıdan kurulmuştur. Hoca soruda bir yeri yanlış yazdığını ve "üç olacak" dediğini söylüyor, hangi yer olduğu anlaşılmıyor. -->
  - Soruda aralıkların uçları birbirinden farklıdır ve sorgu değeri bir uca eşit değildir.
  - Başlangıçlar 2, 4, 7, 8, 25 sırasıyla, bitişler 11, 5, 13, 20, 30 sırasıyla ayrı birer ikili arama ağacına eklenir (ekrandan, 00:40:00). Başlangıç ağacı sıralı geldiği için sağa doğru uzanan bir zincire döner; hoca bunun en kötü durum olduğunu, AVL ağacı gibi dengeleme yöntemleriyle düzeltilebileceğini ama bu derste gerek olmadığını söyler.
  - Sorgu 9: başlangıç ağacında 9'dan küçük 4 değer (2, 4, 7, 8), bitiş ağacında 9'dan küçük 1 değer (5) vardır. $4-1=3$; 9 sayısı 2-11, 7-13 ve 8-20 aralıklarındadır.
  - Sorgu 22: 22'den küçük 4 başlangıç (2, 4, 7, 8) ve 4 bitiş (5, 11, 13, 20) vardır. $4-4=0$; 22 hiçbir aralıkta değildir.
  - Bir öğrencinin iç içe aralık itirazı üzerine 2-4, 1-7, 10-11, 12-13 aralıklarıyla denenir: sorgu 9 için $2-2=0$, sorgu 3 için $2-0=2$ çıkar; ikisi de doğrudur. Yöntem iç içe aralıklarda da çalışır.
  - Bir öğrenci aralıkları sıralı bir diziye koyup ikili arama yaptığını söyler; hoca girdinin sıralı gelmek zorunda olmadığını, sıralamanın $O(n \log n)$ getireceğini belirtir.
  - Ders sonrası not: Ağaçta "$x$'ten küçük kaç düğüm var" sorusunun en kötü durumda $O(\log n)$ sürmesi için ağacın dengeli olması ve her düğümde alt ağaç boyutunun tutulması gerekir; dengesiz bir ağaçta ya da düğümleri tek tek sayarak bu süre $O(n)$'e çıkabilir. Başlangıç ve bitişleri iki sıralı dizide tutup ikili aramayla saymak da $O(n \log n)$ ön hazırlıktan sonra sorgu başına $O(\log n)$ verir; ağaç kurmak da en iyi durumda $O(n \log n)$ sürdüğünden iki yaklaşımın ön hazırlık maliyeti büyük olasılıkla aynıdır.
- Heap sorusu (ekrandan, 00:50:00)
  - `extract_max` öncesinde kök Z'dir. Bilinmeyen eleman N'nin altındaki son yapraktır; bu yüzden N'den küçüktür.
  - `extract_max` sonrasında bilinmeyen eleman köke taşınıp aşağı iner ve U'nun eski yerinde, H ile G'nin ebeveyni olarak durur; bu yüzden H'den ve G'den büyüktür.
  - Sonuç: H ile N arasında kalan I, J, K, L, M. Soruda "aynı değerler tekrar etmemektedir" dendiği için heap'te zaten bulunan K ve L çıkarılırsa I, J, M kalır. Hoca iki cevabı da kabul eder.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
