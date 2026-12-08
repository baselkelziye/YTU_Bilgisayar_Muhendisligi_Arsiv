# Ders 1 Lab Genişletilmiş Notu: Dersin Tanıtımı, Kaynak Kitaplar ve Dönem Konu Planı

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin amacı ve çalışma yaklaşımı
- 2. Programlama dili ve çözüm beklentisi
- 3. Kaynak kitaplar
- 4. Dönemin konu planı
- 5. Terimler: stack, queue ve heap

## 1. Dersin amacı ve çalışma yaklaşımı

Bu oturum, Veri Yapıları ve Algoritmalar dersinin uygulama saatinde yapılan tanıtım oturumudur. Yeni bir teknik konu ayrıntılı işlenmez; dersin nasıl çalışılacağı, hangi kaynaklardan yararlanılacağı ve dönem boyunca hangi konuların hangi sırayla ele alınacağı anlatılır. Teorik anlatım ayrı ders saatinde "algoritmik problem nedir ve nasıl çözülür" sorusuyla başlayacaktır.

Hocanın dersle ilgili temel tezi şudur: bu ders dinleyerek değil, yaparak öğrenilir. Konuların bire bir, kendi ellerinizle kod yazarak ve üzerinde çalışarak, hocanın deyişiyle "ellerinizi kirleterek" öğrenilmesi esastır. Bu nedenle uygulama çalışmaları uzun süreli projeler yerine, kısa sürede tek başına yapılabilecek küçük ve kompakt problemler biçiminde düşünülmüştür. Amaç, bir konu işlendikten hemen sonra öğrencinin o konuyu kendi başına koda dökebilmesidir.

> **Hocanın vurgusu:** Bu dersin konuları mutlaka yapılarak, bire bir üzerinde çalışılarak öğrenilmelidir; esas ve temel olan budur.

## 2. Programlama dili ve çözüm beklentisi

### 2.1 Yalnız C (ANSI C)

Derste verilen bütün ödev, uygulama, proje, quiz ve sınav gibi çalışmalarda C programlama dili, daha açık söylemek gerekirse ANSI C kullanılır (ekrandan, 00:20:00). Diğer dillerde yazılmış çözümler değerlendirilmez. Hoca özellikle C++ ve C# için de aynı şeyi söyler: "C olur da C++ ile yazsak, C# ile yazsak" sorusunun cevabı hayırdır. Beklenen, düz C ile derlenebilen, `.c` uzantılı programlardır. Hoca bir C++ kodunun C++'a özgü bir şey kullanmadığı ve C olarak derlenebildiği durumu da istemediğini belirtir; kodlar baştan C olarak yazılmalıdır.

### 2.2 Hazır kütüphane yerine kendi algoritman

Slaytta "İstenen işlevselliği yerine getiren hazır kütüphane kullanılmamalıdır" maddesi yer alır (ekrandan, 00:20:00). Hoca bunu bir örnekle açıklar: bağlı listede belirli bir düzenleme, örneğin içindeki verilerin harflerine göre sıralanması istendiğinde, bunu yapan hazır bağlı liste kütüphaneleri vardır ve bir `sort` fonksiyonu çağrılarak tek satırda yapılabilir. Bu derste böyle bir çözüm beklenmez; beklenen, sıralamanın öğrencinin kendi algoritmik çözümü ve kendi kodlamasıyla gerçekleştirilmesidir.

Aynı mantıkla internetten doğrudan kopyalanmış kod da istenmez. Sorulan bir problemin bir varyasyonunun bir yerde daha önce sorulmuş olması olasıdır; hoca bunun yerine çalışmaların tamamen öğrenme odaklı ve kişisel gelişime yönelik olarak tek başına yapılmasını rica eder.

> **Hocanın vurgusu:** Kodlamaların hepsi C (ANSI C) ile yapılmalı, istenen işlev hazır bir kütüphaneyle değil kendi algoritmik çözümünüzle yazılmalıdır.

## 3. Kaynak kitaplar

Dersin temel kaynağı sınıfta sunulan materyaller, yani slaytlardır. Ders kitapları ve diğer ek materyaller bilgilendirme ve yol gösterme amaçlıdır (ekrandan, 00:25:00). Bunlar İngilizce kaynaklardır ve dersin içeriği çoğunlukla bu üç kitabın birleştirilmesiyle kurgulanmıştır:

- Anany Levitin, *Introduction to the Design and Analysis of Algorithms*. Derste ikinci baskısı temel alınır; üçüncü baskısından da yararlanılabilir.
- Robert Sedgewick ve Kevin Wayne, *Algorithms*, dördüncü baskı. Hoca bunu, dünyada üniversitelerde veri yapıları ve algoritmalar konusunda belki de standart olarak kullanılan birinci kitap diye tanıtır. Kitaptaki uygulamalar Java ile yazıldığı için bu uygulamalar dersi bağlamaz; yalnız teorik kısmı dikkate alınabilir.
- Thomas H. Cormen, Charles E. Leiserson, Ronald L. Rivest ve Clifford Stein, *Introduction to Algorithms*, üçüncü baskı. Kısaca "Cormen" diye bilinir.

Bunların dışında farklı internet kaynaklarına da başvurulur, ama temel bir teorik bilgi tabanı oluşturmak için bu üç kitap kullanılır.

**Soru:** Hangi kitaptan destek alınmalı? **Cevap:** Üçünden de destek alınabilir. Hoca üç kitaptan karışık olarak yararlanır; birini çok, diğerlerini az kullanmak gibi bir durum yoktur. İlerleyen haftalarda slaytlar kitaplarla karşılaştırıldığında bazı bölümlerin bu kitaplardan alındığı rahatça görülecektir.

## 4. Dönemin konu planı

Slayttaki ders planı "değişebilir" başlığını taşır (ekrandan, 00:30:00): konular ders kapsamında anlatılacaktır, ama bazen sıraları değişebilir ya da bir konu bir buçuk hafta sürebilir. Konular işleniş sırasıyla şöyledir.

### 4.1 Giriş, algoritmik problem çözüm temelleri ve sıralama algoritmaları

Derse giriş yapılır ve algoritmik problem çözümünün temellerine bakılır. Birkaç algoritma, özellikle bir iki temel sıralama algoritması üzerinden, aslında bilinen şeyler tekrar geçilerek algoritmanın ne olduğu, ayrıntılarının neler olduğu ve algoritmik problem çözümü denince nelere dikkat edilmesi, nasıl bir kurgu oluşturulması gerektiği ele alınır. Hoca ilk iki konuyu birlikte düşünülebilecek bir bütün olarak görür.

### 4.2 Algoritma analizi temelleri, Büyük-O notasyonu ve ikili arama

Karşımıza çıkan ya da kendi tasarladığımız bir algoritmanın nasıl analiz edileceği, yani çalışma performansının (başarımının) nasıl değerlendirileceği ve karmaşıklığının nasıl ölçüleceği işlenir. Bunun için dikkat edilmesi gerekenler, kullanılan yaklaşımlar ve notasyonlar, özellikle de ders boyunca kullanılacak Büyük-O notasyonu ele alınır. İkili arama hem karmaşıklık analizi örneği olarak hem de temel algoritmik çözümlerden olan arama yöntemlerine giriş olarak incelenir.

### 4.3 Listeler ve bağlı (linkli) listeler

Temel veri yapılarından biri olan liste veri yapısı ve bağlı liste kavramı tanıtılır: bağlı listenin ne olduğu, ne gibi varyasyonları olduğu, bağlı liste kullanılarak ne gibi algoritmik çözümler geliştirilebileceği ve nerede fayda sağladığı örneklerle incelenir.

### 4.4 Queue ve stack

Temel veri yapılarından, birbiriyle de ilişkili iki yapı olan queue (kuyruk) ve stack (yığın) ele alınır: ne oldukları, nasıl kullanıldıkları, nasıl gerçekleştirildikleri ve çözümlerde ne kolaylık sağladıkları.

### 4.5 Ağaç, ikili ağaç ve ikili arama ağacı

Ağaç (tree) veri yapısının ne olduğu, hangi amaçla kullanıldığı ve faydaları incelenir. Ağaçların özel bir hali olan ve derste sıkça kullanılacak ikili ağaçlar (binary tree) ve özellikleri öğrenilir. İkili ağaçların bir uygulaması olan ikili arama ağacı (binary search tree) ele alınır.

### 4.6 Heap ve HeapSort

Heap veri yapısının ne olduğu, nasıl oluşturulduğu ve "heap düzeni"nin ne demek olduğu işlenir. Heap'in kullanım alanlarından biri olan HeapSort, yani heap kullanarak sıralamanın nasıl yapıldığı ve karmaşıklığı analiz edilir.

### 4.7 String arama algoritmaları

İkili arama daha önce görülmüş olsa da burada özel olarak metin arama algoritmaları ele alınır: verilen bir string içinde aranan alt stringin (substring) nasıl bulunduğu, bunun için hangi çözüm yaklaşımlarının bulunduğu, bunların etkinlikleri, karmaşıklıkları ve birbirinden farkları.

### 4.8 Açgözlü (greedy) algoritmalar

Türkçeye "açgözlü" diye çevrilen greedy yaklaşımın nasıl bir algoritmik çözüm yöntemi olduğu, örnek problemler ve örnek algoritmalar üzerinden öğrenilir.

### 4.9 Böl ve yönet algoritmaları ve sıralama

Greedy gibi bir başka çözüm yöntemi olan böl ve yönet (divide and conquer) yaklaşımı, problemi nasıl ele aldığı, algoritmaları ve örnek uygulamaları ile işlenir. Ardından böl ve yönet ile sıralamanın nasıl yapılacağı, yani girdi olarak verilen bir dizinin bölünerek nasıl sıralanabileceği, karmaşıklıklarıyla ve yukarıdan aşağı, aşağıdan yukarı gibi farklı yaklaşımlarıyla incelenir.

### 4.10 Graflar, BFS ve DFS

Graflara giriş yapılır: graf nedir, graf veri yapısındaki temel işlemler nelerdir. Graflar üzerinde genişlemesine öncelikli arama (breadth-first search, BFS) ve derinlemesine öncelikli arama (depth-first search, DFS) algoritmaları ve nasıl çalıştıkları öğrenilir.

### 4.11 Minimum yayılımlı ağaç ve en kısa yol

Son konu olarak graflarla ilgili en kısa yol problemi ve minimum yayılımlı ağacın (minimum spanning tree) ne olduğu, nasıl bir çözüm önerdiği ve hangi problemlerde fayda sağladığı ele alınır. Hoca zaman yetmezse bu son konunun kapsam dışında kalabileceğini belirtir.

## 5. Terimler: stack, queue ve heap

Hoca ders boyunca bazı veri yapılarının Türkçe adlarını kullanmayacağını açıklar. Türkçede "yığın" iki anlamda kullanılabiliyor: bazen stack, bazen heap için. "Yığıt" da bazen stack için, bazen heap için söylenebiliyor. Bu iki yapı çok karıştığı için kavram karmaşası olmasın diye derste stack, heap ve queue adları İngilizce olarak kullanılır.

> **Ek bilgi (derste anlatılmadı):** Stack son giren ilk çıkar (LIFO), queue ilk giren ilk çıkar (FIFO) kuralıyla çalışan doğrusal yapılardır. Heap ise her düğümün çocuklarına göre belirli bir sıralama koşulunu sağladığı, genellikle tam ikili ağaç olarak tutulan bir yapıdır. Ayrıca "heap" sözcüğü programlamada dinamik bellek alanı için de kullanılır; bu, heap veri yapısıyla aynı şey değildir.

## Dersin Toparlaması

Bu tanıtım oturumunda dersin uygulayarak öğrenilecek bir ders olduğu, bütün kodlamaların ANSI C ile ve hazır kütüphanelere başvurmadan kişinin kendi algoritmik çözümüyle yazılacağı anlatıldı. Temel kaynak slaytlardır; Levitin, Sedgewick ve Wayne ile Cormen ve arkadaşlarının kitapları teorik destek için kullanılır.

Dönem, algoritmik problem çözümü ve algoritma analiziyle (Büyük-O, ikili arama) başlayıp temel veri yapılarına (bağlı liste, queue, stack, ağaç, ikili arama ağacı, heap) ve ardından algoritma tasarım yaklaşımlarına (string arama, greedy, böl ve yönet) ilerler; graflar, BFS, DFS, minimum yayılımlı ağaç ve en kısa yol ile biter. Bir sonraki teorik ders, algoritmik problemin ne olduğu ve nasıl çözüldüğü sorusuyla başlayacaktır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
