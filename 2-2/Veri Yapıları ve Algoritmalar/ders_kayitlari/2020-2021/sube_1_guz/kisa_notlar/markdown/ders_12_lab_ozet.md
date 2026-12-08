# Ders 12 Lab Çalışma Özeti: Quiz Oturumu: Merge Sort, Quick Sort ve Dizgi Arama Sorularına Açıklamalar

## Genel Konular

- Oturumun niteliği
  - Bu lab oturumu, böl ve fethet (divide and conquer) ile dizgi (substring) arama konularını ölçen çevrim içi bir quiz oturumudur. Quiz soruları ekranda gösterilmedi; akademik içerik, öğrencilerin quiz sırasında sorduğu sorulara verilen açıklamalardan oluşur.
  - Kısa yanıtlı sorularda sayı dizileri, aralarında yalnız birer boşluk bırakılarak yazılır.
- Merge sort: merge işlemine giren dizi boyutlarının sırası
  - İstenen, her `merge` çağrısına giren dizinin boyutunun, çağrıların gerçekleştiği sırayla yazılmasıdır.
  - Tek elemanlı parçalar yazılmaz; boyutu 2 ve üzeri olan merge'ler yazılır.
  - Top-down sürümde rekürsif çağrı sırası unutulmamalıdır: önce en sola inilir, sonra sol parçanın sağı işlenir, birleştirerek yukarı çıkılır.
  - 8 elemanlı örnek (2 8 1 7 3 6 4 5) için top-down cevap: `2 2 4 2 2 4 8`.
  - Aynı dizi bottom-up yapılırsa önce bütün ikililer birleşir: `2 2 2 2`, ardından `4 4` ve `8` gelir.
  - Eleman sayısı tek olduğunda bölme dengesiz olur ve bir taraf bir eleman fazla kalır; cevap buna göre değişir.
- Dizgi arama sorularında sayma kuralı
  - Örüntü (pattern) metinde ilk bulunduğu yerde arama biter; kaydırma ve karakter karşılaştırma sayıları bu ana kadar sayılır.
  - Brute force kodu normalde aramaya devam etse de, soruda bulunduğu anda `return true` yapıldığı varsayılır.
- Quick sort: ilk partition
  - "İlk partition" ile, ilk partition işleminin sonunda pivotun yerine yerleştirildiği andaki dizi durumu kastedilir; rekürsif çağrılara girilmeden önceki hâl.
- Rabin-Karp: son hash değeri
  - Hash eşitliği tek başına eşleşmeyi kanıtlamaz; karakter karşılaştırması yapmadan bulunduğundan emin olunamaz.
  - Soruda son değer olarak, eşleşmenin bulunduğu penceredeki hash (yani örüntünün hash'i) yazılır.
- Boyer-Moore: good suffix tablosu
  - Boyer-Moore'da iki tablo vardır: bad character (delta 1) ve good suffix (delta 2). Tabloların nasıl oluşturulacağını gösteren hazır kodlar kaynaklarda bulunur.
  - Önemli olan, eşleşen sonekin (suffix) örüntüyü en fazla ne kadar ileri kaydırabildiğini hesaplamaktır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Merge sort sorusunda rekürsif çağrı sırası
  - Cevap boyutların büyükten küçüğe dökümü değildir (8, 4, 2 gibi). Merge'lerin gerçekleştiği sıra yazılır: önce küçük parçalar birleşir.
- Tek elemanlı parçaları yazmamak
  - Birleri yazmak gerekmez; boyutu 2'den başlayan merge'ler yazılır.
- Boyer-Moore ile Horspool'u karıştırmamak
  - Good suffix kuralı, örüntünün yapısı sayesinde (örnekte sıfırla başlayıp sıfırlarla bitmesi) örüntü boyundan fazla atlamaya izin verebilir. Bu, Horspool'un tek tablolu kaydırmasıyla sık karıştırılır.
- Kodlayarak pratik yapmak
  - Derste işlenen algoritmalar kodlanıp uygun yerlere `printf` konarak çalıştırılırsa bu tür sorular hızla çözülür.

## Kısa Tekrar Notları

- Top-down merge sort, 8 eleman: merge boyut sırası `2 2 4 2 2 4 8`.
- Bottom-up merge sort, 8 eleman: `2 2 2 2 4 4 8`.
- Tek eleman sayısında bölme dengesiz olur.
- Dizgi aramada sayım, örüntünün ilk bulunduğu yerde durur.
- Quick sort "ilk partition": pivot ilk kez yerine konduktan sonraki dizi.
- Rabin-Karp: hash eşitliğinden sonra karakter karşılaştırması gerekir; son hash, örüntünün hash'idir.
- Boyer-Moore: delta 1 = bad character, delta 2 = good suffix.

## Detaylı Açıklamalar

Bu oturum bir quiz oturumudur; böl ve fethet bölümündeki sıralama algoritmaları (merge sort, quick sort) ile dizgi arama algoritmalarının (brute force, Rabin-Karp, Boyer-Moore) gerçekten kodlanıp üzerinde çalışılıp çalışılmadığını ölçer. Soruların metni ekranda görünmediği için not, quiz sırasında sorulan sorulara verilen açıklamalara dayanır.

Merge sort sorusunda her `merge` çağrısına giren dizinin boyutu, çağrı sırasıyla yazılır. Örnek dizi 2 8 1 7 3 6 4 5'tir. Top-down sürümde önce sol yarı (2 8 1 7) bölünür: 2 8 birleşir (boyut 2), 1 7 birleşir (boyut 2), sonra ikisi birleşir (boyut 4). Ardından sağ yarı (3 6 4 5) için aynı adımlar yapılır: 3 6 (2), 4 5 (2), birlikte (4). En sonunda iki yarı birleşir (8). Cevap `2 2 4 2 2 4 8` olur. Bottom-up sürümde ise önce bütün ikili birleştirmeler yapılır (`2 2 2 2`), sonra dörtlükler, en son sekizlik birleşir. Tek elemanlı parçalar yazılmaz. Eleman sayısı tek olduğunda bölme eşit olmaz; bir taraf bir fazla eleman alır ve dizi boyutları buna göre değişir.

Dizgi arama sorularında (örneğin bir ikili metinde `0100` örüntüsünü aramak) kaydırma sayısı ve karakter karşılaştırma sayısı, örüntünün ilk bulunduğu yere kadar sayılır. Brute force kodu bütün geçişleri bulmak için devam etse de soruda, bulunduğu anda fonksiyonun `return true` ile döndüğü düşünülür. Rabin-Karp'ta hash eşleşmesi çakışma da olabileceğinden karakter karşılaştırmasıyla doğrulanır; istenen son değer, eşleşmenin bulunduğu andaki hash değeridir. Boyer-Moore'da bad character (delta 1) ve good suffix (delta 2) tabloları kullanılır; good suffix kuralı örüntünün kendi içindeki tekrarlara bakarak örüntünün ne kadar ileri atılabileceğini belirler ve Horspool ile karıştırılmamalıdır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
