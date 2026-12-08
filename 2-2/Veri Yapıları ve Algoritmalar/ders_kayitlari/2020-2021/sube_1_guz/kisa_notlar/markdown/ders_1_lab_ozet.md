# Ders 1 Lab Çalışma Özeti: Dersin Tanıtımı, Kaynak Kitaplar ve Dönem Konu Planı

## Genel Konular

- Dersin çalışma yaklaşımı
  - Veri yapıları ve algoritmalar dersi dinleyerek değil, uygulayarak öğrenilir: konuların bire bir kod yazarak ve üzerinde çalışarak ("elleri kirleterek") kavranması esastır.
  - Kısa ve odaklı uygulama çalışmaları, öğrencinin bir konuyu kısa sürede kendi başına koda dökebilmesini hedefler.
- Kullanılacak programlama dili ve çözüm beklentisi
  - Bütün kodlamalar C diliyle, ANSI C uyumlu ve `.c` uzantılı programlar olarak yazılır; C++ ya da C# kullanılmaz (ekrandan, 00:20:00).
  - İstenen işlevselliği hazır olarak sağlayan kütüphaneler kullanılmaz. Örneğin bağlı listedeki verileri harflerine göre sıralamak istendiğinde hazır bir `sort` çağrısıyla tek satırda çözmek yerine algoritma öğrencinin kendisi tarafından tasarlanıp kodlanmalıdır.
- Kaynak kitaplar (ekrandan, 00:25:00)
  - Temel kaynak derste sunulan slaytlardır; kitaplar bilgilendirme ve yol gösterme amaçlıdır. İçerik üç kitabın birleştirilmesiyle kurgulanmıştır.
  - Anany Levitin, *Introduction to the Design and Analysis of Algorithms*, 2. baskı (3. baskısı da kullanılabilir).
  - Robert Sedgewick ve Kevin Wayne, *Algorithms*, 4. baskı. Dünyada bu alanda en yaygın kullanılan kitaplardan biridir; içindeki uygulamalar Java ile yazıldığı için yalnız teorik kısmı dikkate alınır.
  - Thomas H. Cormen, Charles E. Leiserson, Ronald L. Rivest ve Clifford Stein, *Introduction to Algorithms*, 3. baskı.
- Dönem boyunca işlenecek konular (ekrandan, 00:30:00)
  - Giriş, algoritmik problem çözüm temelleri ve temel sıralama algoritmaları: algoritma nedir, algoritmik problem çözümünde nelere dikkat edilir.
  - Algoritma analizi temelleri: bir algoritmanın performansının (başarımının) ve karmaşıklığının nasıl ölçüleceği, kullanılan yaklaşımlar ve notasyonlar, Büyük-O notasyonu; ikili arama üzerinde analiz ve arama yöntemlerine giriş.
  - Listeler ve bağlı (linkli) listeler: varyasyonları, hangi algoritmik çözümlerde fayda sağladıkları.
  - Queue (kuyruk) ve stack (yığın) veri yapıları: birbirleriyle ilişkili iki temel veri yapısı, kullanımları ve uygulamaları.
  - Ağaç (tree) veri yapısı, ikili ağaçlar (binary tree) ve ikili arama ağacı (binary search tree).
  - Heap veri yapısı: heap nedir, nasıl oluşturulur, heap düzeni nedir; heap kullanarak sıralama (HeapSort) ve karmaşıklığı.
  - String (metin) arama algoritmaları: verilen bir string içinde aranan alt stringin bulunması, farklı yaklaşımlar, etkinlikleri ve karmaşıklıkları.
  - Açgözlü (greedy) algoritmalar: bir çözüm yaklaşımı olarak greedy, örnek problem ve algoritmalarla.
  - Böl ve yönet (divide and conquer) algoritmaları; böl ve yönet ile sıralama (diziyi bölerek sıralama), yukarıdan aşağı ve aşağıdan yukarı yaklaşımlar.
  - Graflar: temel graf işlemleri, genişlemesine (BFS) ve derinlemesine (DFS) öncelikli arama.
  - Minimum yayılımlı ağaç ve en kısa yol problemleri.

## Hocanın Özellikle Vurguladığı Kısımlar

- Terim karmaşasından kaçınmak için İngilizce adlar kullanılacak
  - Türkçede "yığın" hem stack hem heap için, "yığıt" da bazen stack bazen heap için kullanılabiliyor. Bu karışıklığı önlemek için ders boyunca stack, queue ve heap adları kullanılır.
- Çözüm kendi algoritman olmalı
  - Hazır kütüphane ya da başka yerden alınmış kod yerine, beklenen veri yapısı ve algoritma öğrencinin kendi algoritmik çözümü ve kodlamasıyla kurulmalıdır.
- Yalnız C (ANSI C)
  - C++ ya da C# ile yazılmış çözümler bu derste geçerli değildir; kodlar düz C ile yazılmalıdır.
- Konuyu öğrenmenin yolu uygulamadır
  - Dersin konuları kod yazılarak, bire bir üzerinde çalışılarak öğrenilir; bu ders bu yüzden yoğun uygulama gerektirir.

## Kısa Tekrar Notları

- Kodlar ANSI C ile yazılır; C++ ve C# kullanılmaz.
- Hazır kütüphane fonksiyonlarıyla (ör. hazır `sort`) çözüm yapılmaz, algoritma elle kurulur.
- Kaynaklar: Levitin (Design and Analysis of Algorithms), Sedgewick ve Wayne (Algorithms, 4. baskı), Cormen ve diğerleri (Introduction to Algorithms, 3. baskı).
- Ders sırası: algoritmik problem çözümü ve sıralama, algoritma analizi ve Büyük-O, ikili arama, bağlı listeler, queue ve stack, ağaçlar ve BST, heap ve HeapSort, string arama, greedy, böl ve yönet ve sıralama, graflar (BFS, DFS), minimum yayılımlı ağaç ve en kısa yol.
- Stack, queue ve heap adları İngilizce kullanılır, çünkü "yığın" ve "yığıt" Türkçede iki yapı için de kullanılabiliyor.

## Detaylı Açıklamalar

Bu oturum dersin tanıtım oturumudur; yeni bir teknik konu ayrıntılı biçimde işlenmez, dersin nasıl çalışılacağı ve dönem boyunca hangi kavramların izleneceği anlatılır. Dersin merkezinde, karşılaşılan bir problemi uygun veri yapısını seçerek ve kendi algoritmik çözümünü kurarak çözme becerisi vardır. Bu yüzden kodlamalarda hazır kütüphanelerle sonucu almak yerine bağlantıların, ekleme ve silme adımlarının, sıralama ya da arama mantığının öğrenci tarafından tasarlanması beklenir. Hocanın verdiği örnekte, bağlı listedeki verilerin harflerine göre sıralanması istendiğinde hazır bir liste kütüphanesinin sıralama fonksiyonunu tek satırda çağırmak kabul edilmez; sıralama algoritması elle yazılmalıdır. Uygulama dili C'dir (ANSI C); amaç yalnız çalışan bir program değil, veri yapısının bellekte ve algoritma akışında nasıl yönetildiğini görebilmektir.

Kaynak olarak üç kitap gösterilir. Levitin'in kitabı algoritma tasarımı ve analizinin, Sedgewick ve Wayne'in kitabı veri yapıları ve algoritmaların, Cormen ve arkadaşlarının kitabı ise algoritmaların kapsamlı teorik temelini verir. Sedgewick'in kitabındaki uygulamalar Java ile yazıldığından bu derste yalnız teorik kısmı esas alınır. Hoca bu üç kitaptan karışık olarak yararlandığını, ilerleyen haftalardaki slaytlarda bazı bölümlerin bu kitaplardan alındığının görüleceğini belirtir.

Dönem akışı algoritmik problem çözüm temelleriyle ve birkaç temel sıralama algoritmasıyla başlar; burada algoritmanın ne olduğu ve algoritmik problem çözümünde nasıl bir kurgu oluşturulacağı ele alınır. Ardından bir algoritmanın, ister karşımıza çıkmış ister kendimiz tasarlamış olalım, performansının nasıl değerlendirileceği, karmaşıklığının nasıl ölçüleceği ve ders boyunca kullanılacak Büyük-O notasyonu işlenir; ikili arama hem analiz örneği hem de arama yöntemlerine giriş olarak kullanılır. Sonra doğrusal yapılar (liste ve bağlı liste), erişim kuralı belirli yapılar (queue ve stack), hiyerarşik yapılar (ağaç, ikili ağaç, ikili arama ağacı) ve heap ile HeapSort gelir. Algoritma tarafında metin içinde alt string arama, greedy yaklaşım, böl ve yönet yaklaşımı ve bununla sıralama işlenir. Son kısımda graf veri yapısı, temel graf işlemleri, BFS ve DFS gezintileri ile minimum yayılımlı ağaç ve en kısa yol problemlerine geçilir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
