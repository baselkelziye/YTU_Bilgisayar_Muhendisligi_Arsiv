# Ders 3 Çalışma Özeti: Moleküler Biyolojiye Genel Bakış, Biyolojik Veri Kaynakları ve Hesaplamaya Giriş

## Genel Konular

- Moleküler biyolojiye genel bakış
  - Moleküler biyoloji, biyolojiyi moleküler düzeyde inceler; biyoloji, kimya, genetik ve biyokimya ile örtüşür (ekrandan, 00:05:00).
  - Hücrenin sistemleri arasındaki etkileşimleri, özellikle DNA, RNA ve protein biyosentezi arasındaki etkileşimleri ve bunların nasıl düzenlendiğini anlamaya çalışır.
  - Amaç, biyoenformatikte işlenecek verinin doğasını tanımaktır. Temel terimler: hücre, kromozom, DNA, RNA, amino asit, protein, genom, transkriptom, proteom.
- Hücre
  - Canlıların yapısal ve işlevsel birimidir; canlı sayılan en küçük birimdir ("yaşamın yapı taşı").
  - Bakterilerin çoğu tek hücrelidir; diğer organizmalar çok hücrelidir. Tipik hücre boyu yaklaşık 10 mikrometre, kütlesi yaklaşık 1 nanogramdır; insanda yaklaşık 320 hücre tipi vardır.
  - Hücre tipleri (epitel, kas, kan hücreleri vb.) kategorik niteliklerdir; kan testindeki sayımlar gibi sayısal niteliklere de bağlanabilir.
- Prokaryotlar ve ökaryotlar
  - Prokaryotlar daha basittir; zarla çevrili gerçek bir çekirdekleri ve organelleri yoktur, çoğu tek hücrelidir.
  - Ökaryotlar (bitki, hayvan, mantar) zarla çevrili çekirdek ve organeller içerir; hacimce en az 10, bazen 1000 kat büyüktür.
  - Ökaryot "gerçek çekirdek" demektir. Kromozomal DNA çekirdekte saklanır; mitokondri gibi bazı organellerde de DNA bulunur.
- Kromozomlar
  - DNA ve proteinden oluşan düzenli yapılardır; ad Yunanca chroma (renk) ve soma (beden) sözcüklerinden gelir, çünkü boyalarla güçlü boyanırlar.
  - Bir kromozom, birçok gen, düzenleyici öğe ve başka nükleotit dizileri içeren tek parça DNA'dır. DNA dairesel ya da doğrusal olabilir, onlarca kilobaz çiftinden yüzlerce megabaz çiftine kadar uzanır.
  - Ökaryotlarda kromozomlar proteinlerle kromatin denen yoğun yapıya paketlenir. İnsanda 22 çift otozom ve bir çift eşey kromozomu vardır.
  - Kromozom sayısı türden türe çok değişir (bitkilerde mısırda 20, bir eğrelti türünde binden fazla); hiyerarşi: hücre, çekirdek, kromozom, DNA, gen, baz çiftleri.
- DNA
  - Deoksiribonükleik asit; canlıların gelişimi ve işleyişi için genetik talimatları taşır. Temel rolü bilginin uzun süreli saklanmasıdır.
  - Nükleotitlerden oluşan iki uzun polimerdir. Bir nükleotit: azotlu baz (A, C, G, T), beş karbonlu şeker (deoksiriboz), fosfat. Omurga şeker-fosfat zinciridir.
  - İki iplik birbirine sarılıp çift sarmal oluşturur; bazlar hidrojen bağlarıyla eşleşir: C-G, A-T. İplikler ters yönlüdür (3'→5' ve 5'→3') (ekrandan, 00:25:00).
- Gen ve gen yapısı
  - Gen, kalıtımın temel fiziksel ve işlevsel birimidir; belirli bir kromozomda belirli konumda, bir proteini (bazen bir RNA molekülünü) kodlayan nükleotit dizisidir (ekrandan, 00:30:00).
  - Üç tür dizi içerir: amino asit dizisini belirten kodlayan bölgeler (ekzonlar), kodlamayan bölgeler (intronlar), proteinin ne zaman, nerede, ne kadar yapılacağını belirleyen düzenleyici diziler (güçlendirici, promotör).
- DNA'nın bilgisayardaki karşılığı
  - DNA dizisi G, C, A, T harflerinden oluşan bir karakter dizisi (string) olarak temsil edilir. Bazlar tek biçimde eşleştiği için yalnız bir ipliği saklamak yeterlidir (ekrandan, 00:35:00).
  - Slayttaki örnek parça, meme kanseriyle ilişkili BRCA geni çevresindendir.
- Genetik kod
  - 4 olası baz (A, C, G, U); üç nükleotitlik her birleşim bir kodondur; $4^3 = 64$ olası kodon vardır (ekrandan, 00:40:00).
  - Başlama kodonu AUG; durdurma kodonları UAA, UAG, UGA. AUG dahil 61 kodon amino asit kodlar; amino asit sayısı 20 olduğundan genetik kodda fazlalık (redundancy) vardır.
- Amino asitler ve proteinler
  - Amino asitler proteinlerin yapı birimidir; suda çözünen (hidrofilik) ve çözünmeyen (hidrofobik) diye sınıflanabilir (ekrandan, 00:45:00).
  - Kısa zincirlere peptit, uzun zincirlere polipeptit ya da protein denir. mRNA kalıbından bu oluşuma translasyon denir.
  - Amino asit dizisi 20 harfli bir alfabeyle yazılan ikinci tür karakter dizisidir.
  - Proteinler hücredeki hemen her süreçte görev alır: kas hareketi, sinyal (hormonlar, kinazlar), bağışıklık, hücre yapışması, hücre döngüsü, enerji ve oksijen taşınması.
- HIV proteazı örneği ve ilaç keşfi
  - HIV'in çoğalması: maruz kalma ve enfeksiyon, HIV'in hücreye girmesi, hücrenin HIV "kodunu" okuyup HIV proteinlerini üretmesi, yeni viral proteinlerin başka hücreleri enfekte etmeye hazırlanması (ekrandan, 00:55:00).
  - İlaçların çoğu proteinlerin aktif bölgelerine bağlanır; inhibitör aktif bölgeye bağlanınca HIV proteazı proteinleri enfeksiyona hazırlayamaz. Proteaz, protein ve peptitleri parçalayan enzimdir (ekrandan, 01:00:00).
  - İlaç keşfi: hedef belirleme (hastalığı durdurmak için hangi proteine saldırılabilir?), öncü molekül keşfi ve iyileştirme (hangi molekül bu proteine bağlanır?), toksikoloji (yan etki var mı, sorunlu bölgeye ulaşıyor mu?) (ekrandan, 01:05:00).
  - Geleneksel yol ıslak laboratuvarda binlerce kuyucukta bilinen bileşikleri denemektir; biyoenformatiğin yolu hesaplamalı taramadır.
- Biyoenformatik problem alanları
  - Genomik: gen bulma ve açıklama (annotation), dizi hizalama ve veritabanı araması.
  - İşlevsel genomik: mikrodizi (gen çipi) ifade verileri.
  - Proteomik: yapı tahmini, karşılaştırmalı modelleme, işlev tahmini, gen ve protein etkileşimleri.
  - Yapısal biyoenformatik: moleküler kenetlenme (docking), tarama; biyolojik makromoleküllerin üç boyutlu yapısının analizi ve tahmini.
  - Genom, bir organizmanın genlerinin tümüdür; genomik onu, proteomik ise proteinlerin yapı ve işlevlerini büyük ölçekte inceler.
- RNA türleri ve merkezi dogma
  - RNA genelde tek iplikli, şekeri riboz, timin yerine urasil içerir; DNA'dan RNA polimeraz enzimleriyle kopyalanır. Protein sentezinde ara üründür.
  - mRNA, DNA'daki bilgiyi ribozomlara taşır; DNA'nın RNA'ya kopyalanmasına transkripsiyon denir.
  - mRNA işleme: intronlar çıkarılır, ekzonlar birleştirilir (splicing) (ekrandan, 01:20:00).
  - tRNA yaklaşık 74-95 nükleotitlik küçük bir RNA'dır; 3' ucuna amino asit bağlanır, antikodonu mRNA'daki kodonla eşleşir.
  - Merkezi dogma: replikasyon (DNA → DNA), transkripsiyon (DNA → RNA), translasyon (RNA → protein).
  - Transkriptom olası tüm mRNA'ların, proteom bir organizmanın üretebileceği tüm proteinlerin topluluğudur. Genom büyüklüğü ve gen sayısı organizmanın karmaşıklığını belirlemez.
- Biyomedikal verinin temsili
  - Dizi verisi ASCII karakterleriyle saklanır; her harf metin dosyasında 8 bit tutar (ekrandan, 01:35:00).
  - Laboratuvar sonuçları sayısal (tamsayı ya da çoğunlukla kayan noktalı) ya da kategorik olabilir; tıbbi görüntüler piksel ya da voksellerden oluşur ve piksel değeri bir nicelik değil bir renk kodudur.
  - Medline gibi kaynakça veritabanlarında arama metin işlemeyi, büyük olasılıkla NLP tekniklerini gerektirir.
  - UniProt/Swiss-Prot kayıtları çok sayıda üst veri içerir: DR çapraz referanslar, FT özellik tanımları (başlangıç-bitiş konumlarıyla), SQ asıl amino asit dizisi. İşlemeden önce kayıt ayrıştırılır (parse), gerekirse düzenli ifadelerle.
  - Enzyme veritabanı (ExPASy) kaydı: ID enzim komisyon numarası, DE resmi ad, AN alternatif adlar, CC yorum, PR PROSITE çapraz referansı, DR Swiss-Prot çapraz referansları.
- Biyolojik veritabanları
  - 1982'den beri nükleotit dizilerini saklayan üç ana merkez: NCBI'daki GenBank, EMBL-EBI'deki EMBL-Bank/ENA, Japonya'daki DDBJ. Üçünü INSDC (International Nucleotide Sequence Database Collaboration) eşgüdümler.
  - NCBI'da Entrez sistemi 40 moleküler ve literatür veritabanına erişim verir: GenBank (Nucleotide, GSS, EST), Trace Archive, Sequence Read Archive (ekrandan, 01:45:00).
  - Erişim numarası (accession number) dizilerin etiketidir; sorgu bir protein adı ya da ham nükleotit dizisi olabilir. FASTA yaygın bir dizi biçimidir. Ensembl, UCSC ve NCBI genom tarayıcıları kromozomal konumları açıklama izleriyle gösterir.
- Ölçek birimleri
  - DNA uzunluğu baz çiftiyle ölçülür: 1 kb (tipik bir genin kodlayan bölgesi), 1 Mb (tipik bakteri genomu), insan genomu yaklaşık 3 milyar baz çifti (ekrandan, 01:50:00).
  - Dosya boyutu tablosunda (ekrandan, 02:00:00) kilobayt $10^3$ bayt gösterilmişti; hoca bunu yanlış buldu: kapasite için ikili katlar ($2^{10}, 2^{20}, \dots, 2^{60}$), hız için ondalık katlar kullanılır.
- Hesaplamaya giriş (teknolojik zemin)
  - Dersin amaçlarından biri biyoenformatik programları geliştirmek için bir programlama dili (Perl, Python) kazandırmaktır (ekrandan, 02:20:00).
  - Bilgisayarın iki ana bileşeni donanım ve yazılımdır. Yeterli bellek ve zaman verilirse bütün bilgisayarlar aynı şeyi hesaplayabilir; pratikte zaman, maliyet ve güç kısıtları vardır (ekrandan, 02:25:00).
  - Yazılım katmanları: işletim sistemi, araçlar (programlama dilleri, veritabanları, düzenleyiciler), uygulamalar (ekrandan, 02:30:00).
  - Soyutlama katmanları: problem, algoritma, dil, komut kümesi mimarisi (ISA), mikromimari, devreler, aygıtlar. Her düzeyde seçenekler ve ödünleşimler vardır (ekrandan, 02:40:00).
  - Dillerin çalışma ortamına göre sınıflanması: derlenen (C, Fortran, Ada), yorumlanan (Basic, MATLAB), platformdan bağımsız (Java, bayt kodu) ve ikisi arası betik dilleri (Perl, Python) (ekrandan, 02:50:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Biyoenformatiğin ilk özelliği disiplinler arası olmasıdır
  - Moleküler biyoloji de biyoloji, kimya, genetik ve biyokimyanın kesişimindedir.
- Programcı için DNA bir karakter dizisidir
  - Hoca bunu dersin "ilk dersi" olarak vurguladı: işlenecek ilk veri dört harfli metin, sonra 20 harfli amino asit metnidir.
- Hesaplamalı zorluklar
  - Bir DNA dizisinde ekzon ve intronların başlangıç ve bitiş noktalarını bulmak (splice site belirleme) bir hesaplama problemidir.
  - Genlerle hastalıklar arasındaki ilişkiyi bulmak da (örneğin BRCA) hesaplamalı bir problemdir.
  - Bilgi bölümlerini bulmak için dizide AUG başlama kodonu örüntüsü aranır.
- "Çöp DNA" diye bir şey yok
  - Eskiden DNA'nın büyük kısmına (%90 civarı) çöp denirdi, çünkü ne işe yaradığı anlaşılmıyordu. Bu bölgelerin başka görevleri olduğu öğrenildikçe artık çöp denmiyor.
- Kapasite ve hız birimleri farklıdır
  - Kapasite (dosya boyutu, bellek) ikili katlarla ($1\text{ KB} = 2^{10} = 1024$ bayt), hız ondalık katlarla (kilo $= 1000$) ölçülür. Hoca, bilgisayar kökenli olmayan yazarların bu hatayı sıkça yaptığını söyledi.
- İyi veri, analizin ön koşuludur
  - Biçimi, birimleri ve özellikleriyle verinizi tanımadan analiz teknikleri uygulamanın anlamı yoktur; istenen sonuç alınamaz.
- Gen aramasında resmi gen simgesi ve doğru tür seçilmelidir.

## Kısa Tekrar Notları

- Hücre: canlının yapısal ve işlevsel birimi; ~10 µm, ~1 ng; insanda ~320 hücre tipi.
- Prokaryot: çekirdek ve organel yok; ökaryot: zarlı çekirdek ve organeller, en az 10 kat büyük.
- Kromozom: DNA + protein; ökaryotlarda kromatin olarak paketlenir; insanda 22 çift otozom + 1 çift eşey kromozomu.
- Nükleotit = baz (A, C, G, T) + deoksiriboz + fosfat; eşleşme C-G ve A-T; iplikler ters yönlü.
- Gen = ekzonlar + intronlar + düzenleyici diziler (promotör, güçlendirici).
- Kodon = üç nükleotit; $4^3 = 64$ kodon; başlama AUG; durdurma UAA, UAG, UGA; 61 kodon, 20 amino asit, fazlalık var.
- RNA: tek iplik, riboz, urasil. mRNA bilgiyi taşır; tRNA amino asidi getirir (antikodon); ribozom translasyonu yapar.
- Merkezi dogma: replikasyon, transkripsiyon, translasyon. mRNA işleme: intron çıkarma, ekzon birleştirme.
- Genom: tüm DNA; transkriptom: tüm mRNA'lar; proteom: tüm proteinler.
- İlaç keşfi: hedef belirleme, öncü molekül keşfi ve iyileştirme, toksikoloji; inhibitör aktif bölgeye bağlanır.
- Veri: DNA ve protein dizileri ASCII metin (harf başına 8 bit); laboratuvar verisi sayısal ya da kategorik; görüntüde piksel değeri renk kodudur.
- Veritabanları: GenBank (NCBI), ENA/EMBL (EBI), DDBJ; INSDC eşgüdümler; UniProt/Swiss-Prot, Enzyme (ExPASy); FASTA biçimi; erişim numarası.
- Ölçek: kb, Mb, Gb baz çifti; insan genomu ~3 milyar bp. Kapasite birimleri $2^{10k}$, hız birimleri $10^{3k}$.
- Dil sınıfları: derlenen, yorumlanan, platformdan bağımsız (Java bayt kodu), betik dilleri (Perl, Python).

## Detaylı Açıklamalar

- **Verinin doğası neden önemli?** Biyoenformatikte ilk iş, işlenecek verinin ne olduğunu bilmektir. Moleküler biyolojinin temel kavramları bu yüzden anlatıldı. Hücrenin çekirdeğinde kromozomlar, kromozomlarda DNA, DNA'da genler ve genlerde baz çiftleri vardır. Programcı açısından bu zincirin sonunda elde kalan şey bir metindir: DNA için A, C, G, T harflerinden, protein için 20 amino asit harfinden oluşan uzun bir karakter dizisi. Çift iplikli DNA'da bazlar tek biçimde eşleştiği (A-T, G-C) için ikinci iplik birinciden türetilebilir. Bu bir fazlalık gibi görünse de hoca bunu biyolojik bilgi saklama mekanizmasının yapısı olarak anlattı.
- **Gen yapısı ve sabit disk benzetmesi.** Bir DNA dizisi tek düze değildir. Güçlendirici ve promotör gibi düzenleyici bölgeler, ardından ekzon 1, intron, ekzon 2, intron... diye devam eder. Hoca bunu sabit diskteki ya da CD'deki dosyalara benzetti: her dosyanın bir başlangıç noktası vardır ve bir dosyanın parçaları farklı yerlerde durabilir. Ekzonun nerede başlayıp bittiğini, hangi kısmın intron olduğunu bulmak bir hesaplama problemidir. mRNA işlemede intronlar çıkarılır ve ekzonlar birleştirilir (splicing). Bunu hesaplamalı olarak modellemek isteyen biri, dizide sınırları belirleyip yalnız ekzonları birleştiren bir program yazmalıdır (splice site belirleme).
- **Genetik kod ve taban-4 sistemi.** Hoca kodonları ikilik sisteme benzetti: iki sembol ve 3 bit ile $2^3 = 8$ birleşim elde edilir; genetik kodda 4 baz ve 3 harf olduğundan $4^3 = 64$ kodon vardır. Bu bir taban-4 sistemidir. Bunlardan AUG başlama kodonudur; UAA, UAG ve UGA durdurma kodonlarıdır. Bir DNA dizisinde kaç bilgi bölümü olduğunu bulmak için dizide AUG örüntüsü aranır, bulunan yer başlangıç olarak işaretlenir. AUG dahil 61 kodon amino asit kodlar ama yalnız 20 amino asit vardır; bu yüzden çoğu amino asidi birden fazla kodon temsil eder (biri iki kodonla, lösin ise altı farklı kodonla).
  <!-- BELİRSİZ: Altyazıda iki kodonlu örnek "leucine ... 3A and AAG" diye geçiyor; AAA ve AAG lizinin kodonlarıdır, büyük olasılıkla hoca lizin dedi. -->
- **DNA mı, amino asit dizisi mi?** Aynı bilgi DNA dizisi ya da amino asit dizisi olarak incelenebilir. Hangisinin daha çok bilgi vereceği ne aranacağına bağlıdır. Amino asitlerin hidrofilik/hidrofobik olması gibi özellikleri ileride analizde kullanılabilir.
- **HIV proteazı.** Virüs kendini çoğaltamaz; hücreye girer ve hücrenin kendi protein sentezi mekanizmasına (transkripsiyon ve translasyon) kendi kodunu okutarak çoğalır, sonra yeni virüsler hücreden çıkıp başka hücreleri enfekte eder. Hoca, virüsün asıl amacının konağı öldürmek değil yaşamak ve çoğalmak olduğunu, ölüme bu sürecin tetiklediği istenmeyen olayların yol açtığını söyledi. İlaçların çoğu bu çoğalmayı durdurmayı hedefler: inhibitör proteazın aktif bölgesine bağlanınca proteaz viral proteinleri hazırlayamaz ve çoğalma durur. Bu, yapısal biyoenformatikteki moleküler kenetlenme (docking) problemine örnektir: parçaları doğru yere oturtmaya çalışılan bir bulmaca.
- **Biyomedikal veri türleri.** Dizi verisi ASCII metindir. Kan testi gibi laboratuvar sonuçları sayısal (tamsayı ya da kayan noktalı) ya da "çok az, orta, çok yüksek" gibi kategorik olabilir. Tıbbi görüntüde her piksel bir tamsayıdır ama bu sayı bir nicelik değil bir renk kodudur. Literatür veritabanlarında (Medline) arama metinden örüntü çıkarmayı gerektirir. Swiss-Prot kaydında (örneğin insülinin öncül proteini) DR, FT ve SQ gibi etiketli satırlar vardır; analizden önce üst veriyi ayıklayıp yalnız SQ bölümündeki diziye odaklanmak gerekir.
- **Birim hatası.** Bir biyoenformatik kitabından alınan "dosya boyutu ölçekleri" tablosunda kilobayt $10^3$, megabayt $10^6$ ... eksabayt $10^{18}$ bayt diye verilmişti (ekrandan, 02:00:00). Hoca tabloyu yanlış buldu (ekrandan, 02:05:00): kapasite ölçülürken doğrusu $2^0, 2^{10}, 2^{20}, 2^{30}, 2^{40}, 2^{50}, 2^{60}$ bayttır. Biri 1000, diğeri 1024'tür; hız ölçülürken ondalık katlar kullanılır.
  > **Ek bilgi (derste anlatılmadı):** IEC standardı (büyük olasılıkla 1998'den beri) ikili katlar için ayrı adlar önerir: kibibayt (KiB = 1024 bayt), mebibayt (MiB) vb.; bu standarda göre "kilo" ondalık anlamda kullanılır. Hocanın anlattığı ikili kullanım bilgisayar mimarisi kaynaklarındaki geleneksel kullanımdır.
- **Her düzeyde seçenek.** "Bir denklem sistemi çöz" problemi için algoritma (red-black SOR, Gauss eleme, Jacobi yinelemesi, multigrid), dil (Fortran, C, C++, Java), mimari (PowerPC, Intel x86, Atmel AVR) seçilir (ekrandan, 02:40:00). Aynı mimarinin farklı uygulamaları (örneğin Pentium 4, Xeon) olabilir. Toplayıcı devresinde ripple carry toplayıcı daha yavaş ama az güç harcar, carry look-ahead toplayıcı daha hızlı ama çok güç harcar. Üretim teknolojisinde CMOS az güç harcar ama daha yavaştır, bipolar daha hızlı ama daha çok güç harcar, galyum arsenit en hızlıdır ama en çok gücü ister. Her düzeyde maliyet, performans ve güç arasında ödünleşim yapılır.
- **Derlenen, yorumlanan, platformdan bağımsız.** Derlenen dillerde kod derlenir, birleştirilir ve komut kümesi mimarisine göre çalıştırılabilir bir dosya üretilir. Yorumlanan dillerde (Basic, MATLAB) derleme aşaması yoktur, yorumlayıcı kodu doğrudan çalıştırır. Java derleyicisi genel bir bayt kodu üretir; bu bayt kodu her makinedeki Java çalışma ortamında yorumlanır, bu yüzden bir platformda yazılan program değiştirilmeden başka platformda çalışır. Perl ve Python ikisinin arasındadır, hem derlenebilir hem yorumlanabilir; bunlara betik dilleri denir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
