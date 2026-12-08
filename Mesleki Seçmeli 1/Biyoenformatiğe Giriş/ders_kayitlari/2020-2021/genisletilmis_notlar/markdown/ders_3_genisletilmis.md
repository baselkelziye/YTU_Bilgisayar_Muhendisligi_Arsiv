# Ders 3 Genişletilmiş Notu: Moleküler Biyolojiye Genel Bakış, Biyolojik Veri Kaynakları ve Hesaplamaya Giriş

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Moleküler biyolojiye neden bakıyoruz?
- 2. Hücre, prokaryotlar ve ökaryotlar
- 3. Kromozomlar
- 4. DNA'nın yapısı
- 5. Genler ve gen yapısı
- 6. DNA bir karakter dizisidir
- 7. Genetik kod ve amino asitler
- 8. Proteinler
- 9. Örnek: HIV proteazı ve ilaç keşfi
- 10. Biyoenformatiğin problem alanları
- 11. RNA türleri, mRNA işleme ve merkezi dogma
- 12. Gen, genom, transkriptom, proteom
- 13. Biyomedikal verinin bilgisayarda temsili
- 14. Biyolojik veritabanları
- 15. Ölçek birimleri ve bir slayttaki birim hatası
- 16. Veritabanlarına erişim ve genom tarayıcıları
- 17. Hesaplamaya giriş: teknolojik zemin
- 18. Programlama dillerinin sınıflandırılması
- Örnek Sorular

## 1. Moleküler biyolojiye neden bakıyoruz?

Ders, bir önceki haftada kalınan slayttan devam etti. Hoca bu bölümün amacını açıkça koydu: biyoenformatikte üzerinde çalışılacak verinin doğasını bilmek gerekir, bu yüzden moleküler biyolojinin temel kavramlarına en azından giriş düzeyinde değinmek şarttır. Hoca kendisinin bir moleküler biyoloji uzmanı olmadığını, ama asgari bir anlayışın gerektiğini belirtti.

Moleküler biyoloji, biyolojinin moleküler düzeyde incelenmesidir. Bu alan biyolojinin başka kollarıyla, kimya, genetik ve biyokimya ile örtüşür (ekrandan, 00:05:00). Hücrenin çeşitli sistemleri arasındaki etkileşimleri, özellikle DNA, RNA ve protein biyosentezi arasındaki etkileşimleri ve bu etkileşimlerin nasıl düzenlendiğini anlamaya çalışır.

> **Hocanın vurgusu:** Biyoenformatikten ne zaman söz edilse ilk özelliği disiplinler arası olmasıdır. Moleküler biyolojinin kendisi de birçok alanın kesişimindedir.

Bu bölümde geçecek anahtar kavramlar: hücre, kromozom, DNA, RNA, amino asit, protein, genom, transkriptom ve proteom. Hoca bunların büyük kısmının liseden bilindiğini, ama hatırlatmanın gerektiğini söyledi.

## 2. Hücre, prokaryotlar ve ökaryotlar

### 2.1 Hücre

Hoca tipik bir hayvan hücresi resmiyle başladı. Hücre, bir zarla çevrili karmaşık bir sistemdir; zarın içinde birçok bileşen bulunur. Tanım olarak hücre, canlı organizmaların yapısal ve işlevsel birimidir. Canlı olarak sınıflandırılan en küçük birimdir ve bu yüzden sık sık "yaşamın yapı taşı" diye anılır. Hücrenin kendisi de canlı bir varlık sayılır.

<!-- BELİRSİZ: Altyazıda tanım iki kez "all non-living organisms" diye geçiyor; bağlam ve "smallest unit classified as living" cümlesi nedeniyle büyük olasılıkla "living organisms" söylendi ve Whisper bozdu. -->

Bakterilerin çoğu gibi bazı organizmalar tek hücrelidir. Daha karmaşık organizmalar ise çok hücrelidir. Hoca insan için şu sayıları verdi: tahmini hücre sayısı (hoca "10 trilyon" ve "yaklaşık $10^{14}$" dedi), yaklaşık 320 hücre tipi, tipik hücre boyu 10 mikrometre ve kütlesi 1 nanogram. İlginç olan, hücrenin standart bir biçimi olmasına karşın göz hücreleri gibi farklı dokularda farklı hücrelerin bulunmasıdır.

> **Ders sonrası not:** Hoca hücre sayısı için hem "10 trilyon" hem "$10^{14}$" dedi; $10^{14}$ 100 trilyondur, iki sayı birbiriyle uyuşmaz. Yaygın güncel tahmin büyük olasılıkla yaklaşık 37 trilyon ($3{,}7 \times 10^{13}$) civarındadır.

### 2.2 Hücre tipleri ve veri türleri

Hücre tipleri (yassı/epitel hücreleri, kas hücreleri, kırmızı ve beyaz kan hücreleri gibi) kategorik niteliklerdir. Hoca burada önceki derste anlatılan veri türlerine bağlantı kurdu: veriler genel olarak kategorik (sayısal olmayan) ve sayısal diye ayrılmıştı. Hücre tipi kategoriktir, ama sayısal değerlere de bağlanabilir. Örneğin bir kan testinde kırmızı ve beyaz kan hücrelerinin miktarı gibi birçok sayısal değer gelir.

### 2.3 Prokaryotlar ve ökaryotlar

Organizmalar iki tipe ayrılır:

- **Prokaryotlar:** daha basittir; zarla çevrili gerçek bir çekirdekleri ve organelleri yoktur. Çoğu tek hücrelidir.
- **Ökaryotlar:** daha karmaşıktır; zarla çevrili bir çekirdek ve organeller içerir. Bitkiler, hayvanlar, mantarlar gibi daha gelişmiş organizmalarda bulunur.

Ökaryot hücreleri daha çok bileşen içerdiği için daha büyüktür: hacimce en az 10 kat, bazen 1000 kat. Temel fark, ökaryot hücrelerinin belirli metabolik etkinliklerin gerçekleştiği zarla çevrili bölmeler içermesidir. Bunların en önemlisi çekirdektir: hücrenin DNA'sını barındıran, zarla sınırlanmış bir bölme. "Ökaryot" adı da buradan gelir ve "gerçek çekirdek" anlamına gelir. Kromozomal DNA'nın tamamı sitoplazmadan bir zarla ayrılmış çekirdekte saklanır. Mitokondri gibi bazı ökaryot organellerinde de bir miktar DNA bulunur.

## 3. Kromozomlar

Kromozomlar, hücrelerde bulunan, DNA ve proteinden oluşan düzenli yapılardır. Ad Yunanca *chroma* (renk) ve *soma* (beden) sözcüklerinden gelir, çünkü kromozomlar bazı boyalarla çok güçlü boyanır. Hoca, bir bilim insanı yeni bir kavram bulduğunda genellikle eski Latince ya da Yunanca sözcüklerle adlandırdığını hatırlattı.

<!-- BELİRSİZ: 00:14:01-00:14:16 arasındaki altyazı bozuk (Whisper anlamsız cümleler üretmiş); bu kısım nota alınmadı. -->

Bir kromozom, birçok gen, düzenleyici öğe ve başka nükleotit dizileri içeren tek parça bir DNA'dır. Kromozomlar ayrıca DNA'yı paketleyen ve işlevlerini denetleyen DNA'ya bağlı proteinler içerir. Kromozomlar organizmalar arasında çok farklılık gösterir:

- DNA molekülü dairesel ya da doğrusal olabilir; onlarca kilobaz çiftinden yüzlerce megabaz çiftine kadar uzanabilir.
- Ökaryot hücrelerinin büyük, prokaryot hücrelerinin daha küçük ve dairesel kromozomları vardır.
- Ökaryotlarda çekirdek kromozomları proteinlerle kromatin denen yoğun bir yapıya paketlenir. Bu, çok uzun DNA moleküllerinin hücre çekirdeğine sığmasını sağlar.
- Kromozomlar kopyalanmış ya da kopyalanmamış halde bulunabilir.
- Ökaryot çekirdeği bir ya da birkaç çift iplikli DNA molekülünü kromozom olarak düzenler. İnsanda 22 çift (otozom) ve bir çift eşey kromozomu vardır.

Hoca ardından türlere göre kromozom sayılarını gösteren slaytlar gösterdi. Bitkilerde mısırın 20 kromozomu varken bir eğrelti türünün (adder's tongue fern) binden fazla kromozomu vardır; buğday, patates ve tütün de listedeydi. Hayvanlarda meyve sineğinin 8, Japon balığının 100-104 kromozomu vardır; altyazıda bir türün 132 kromozomu olduğu da geçiyor. Sayılar türden türe çok değişir.

<!-- BELİRSİZ: 00:18:35 civarında "kingfishers 132 chromosome" diye geçen tür adı altyazıda bozuk olabilir; slayt karesi okunmadı. -->

Hoca bu kavramları bir hiyerarşi resmiyle bağladı: hücrenin içinde çekirdek, çekirdeğin içinde kromozomlar vardır; kromozom açıldığında DNA ve baz çiftleri görülür; DNA'nın içinde de genler bulunur.

## 4. DNA'nın yapısı

### 4.1 Tanım ve rol

DNA, deoksiribonükleik asidin kısaltmasıdır. Canlı organizmaların ve bazı virüslerin gelişimi ve işleyişi için kullanılan genetik talimatları içeren bir nükleik asittir. Hoca bunu tüm canlıların bir tür parmak izi diye niteledi. DNA moleküllerinin ana rolü bilginin uzun süreli saklanmasıdır; DNA biyolojik bir bilgi saklama sistemidir.

Genetik bilgiyi taşıyan DNA parçalarına gen denir. Başka DNA dizilerinin yapısal amaçları vardır ya da bu genetik bilginin kullanımının düzenlenmesinde görev alır. Yani bir DNA'nın içinde farklı görevli bölümler vardır.

### 4.2 Nükleotitler

Kimyasal olarak DNA, nükleotit denen basit birimlerden oluşan iki uzun polimerdir. Bir nükleotidin üç bileşeni vardır:

- Azotlu bir baz: sitozin (C), guanin (G), adenin (A) ya da timin (T). Bunlar dört bazdır.
- Deoksiriboz denen beş karbonlu bir şeker molekülü.
- Bir fosfat molekülü.

Polinükleotidin omurgası şeker ve fosfat moleküllerinden oluşan bir zincirdir. Bu şeker-fosfat omurgasındaki her şeker grubu dört azotlu bazdan birine bağlıdır. Hoca, bunu tam olarak anlamak için kimya, özellikle biyolojik kimya eğitimi gerektiğini, ama temel yapının görülebileceğini söyledi.

### 4.3 Çift sarmal ve baz eşleşmesi

DNA'nın bilgi saklama ve aktarma yeteneği, birbirine sarılarak çift sarmal oluşturan iki polinükleotit ipliğinden oluşmasından gelir. Bazlar iki iplik arasında hidrojen bağlarıyla belirli bir biçimde bağlanır (ekrandan, 00:25:00):

- sitozin (C) guanin (G) ile eşleşir,
- adenin (A) timin (T) ile eşleşir.

Slayttaki şekilde iplikler ters yönlüdür: üst iplik 3'→5', alt iplik 5'→3' yönündedir. Şekilde üst iplikteki bazlar T C A T G C, karşılarındaki alt iplik bazları A G T A C G'dir; yani bir ipliğin tümleyeni (complement) ötekidir. Şekil üzerinde bir nükleotit (baz + şeker + fosfat), şeker, fosfat ve hidrojen bağları ayrıca işaretlenmişti.

### 4.4 Replikasyon ve genetik kod

<!-- BELİRSİZ: 00:25:00-00:29:46 arası altyazı Türkçeye çevrilmiş ve kısmen bozuk; aşağıdaki paragraf yalnız anlaşılabilen kısımlardan kuruldu. -->

DNA'nın iki önemli özelliği vardır: kopyalanabilir (replikasyon) ve bilgiyi taşıyıp sürdürebilir. Hoca kopyalama işlemine sonra bir virüs örneğiyle döneceğini söyledi (bkz. Bölüm 9). Çekirdekte DNA kromozom denen yapılarla düzenlenir ve hücre bölünmeden önce kromozomlar kopyalanır. Kromozomların içinde kromatin proteinleri DNA'yı sıkıştırıp düzenler; bu sıkı yapılar DNA'nın hangi kısımlarına erişileceğini denetler.

Genetik kod, genetik malzemede kodlanmış bilginin canlı hücrelerde proteinlere çevrilmesini sağlayan kurallar kümesidir. Amino asitler, mesajcı RNA (mRNA) tarafından belirlenen sırayla birleştirilir; transfer RNA (tRNA) molekülleri amino asitleri taşır ve mRNA'yı her seferinde üç nükleotit okuyarak çözer. Genetik kod bütün organizmalarda çok benzerdir ve 64 girişli bir tabloyla ifade edilebilir.

## 5. Genler ve gen yapısı

### 5.1 Gen

Hoca önce "kalıtım (heredity) nedir?" diye sordu ve kalıtımın ebeveynden özelliklerin aktarılması olduğunu söyledi. Gen, kalıtımın temel fiziksel ve işlevsel birimidir. Belirli bir kromozom üzerinde belirli bir konumda bulunan ve belirli bir proteini (bazı durumlarda bir RNA molekülünü) kodlayan belirli bir nükleotit dizisinden oluşur (ekrandan, 00:30:00).

### 5.2 Genin üç tür dizisi

Bir gen üç tür nükleotit dizisi içerir:

- **Ekzonlar:** kodlayan bölgelerdir; bir amino asit dizisini belirtirler.
- **İntronlar:** kodlamayan bölgelerdir; amino asit belirtmezler.
- **Düzenleyici diziler:** proteinin ne zaman ve nerede yapılacağını ve ne kadar yapılacağını belirlemede rol oynar.

Slayttaki şekilde dizi sırayla güçlendiriciler (enhancers), promotörler, ekzon 1, intron, ekzon 2, intron... diye ilerler. Yani DNA dizisi tek düze bir dizi değildir.

### 5.3 Sabit disk benzetmesi

Hoca bu yapıyı bir sabit diskte ya da CD'de veri saklamaya benzetti. Diskte farklı dosyalar vardır ve her dosyanın bir başlangıç noktası bulunur; bazen bir dosyanın bazı bölümleri farklı yerlerde durabilir. DNA'daki kavram da buna çok benzer.

> **Hocanın vurgusu:** Bir DNA dizisinde bu bölgeleri belirlemek bir hesaplama problemidir: ekzon 1 nerede başlıyor, nerede bitiyor; hangi kısım intron; ekzon 2 nerede başlıyor, nerede bitiyor.

## 6. DNA bir karakter dizisidir

Veri kaynaklarının çoğunda bir DNA molekülü ya da dizisi, olası dört nükleotidin (baz) her birini temsil eden G, C, A, T harflerinden oluşan bir harf dizisiyle gösterilir (ekrandan, 00:35:00). DNA molekülü çift iplikli olsa da bazlar tek biçimde eşleşir (A ile T, G ile C); bu yüzden yalnız bir iplikteki bazları temsil etmek yeterlidir. Hoca, bunun bir fazlalık gibi görünse de aslında bilgiyi saklamak için biyolojik bir yapı olduğunu söyledi.

Slaytta örnek bir dizi parçası vardı (ekrandan, 00:35:00):

```text
CACTGGCATGATCAGGACTCACTGCAGCCTTGACTCCCAGGCTCAGTAGATCCTCCTACCTCAGCCTCTC
GAGTAACTGGGACCACAGGCGAGCATCACCATGCTCAGCTAGTTTTTGTATTTGTAGAGATGAGGTTTCA
CCATATTGCCCAGGCTGGTCTTGAACTCCTGGGCTCAAGCAAGCCACCCACCTTGGCCACCCAAAGTGCT
```

Bu parça, meme kanseriyle ilişkili BRCA ("BReast CAncer") adlı iyi bilinen bir genin çevresindeki bölgeden küçük bir kesittir.

> **Hocanın vurgusu:** Bu dersten çıkarılacak ilk ders şudur: bir programcı için DNA dizisi bir karakter dizisi (array of characters) ya da uzun bir string'dir. Başlangıçta üzerinde çalışılacak veri metindir.

Hoca buradan iki hesaplama problemi daha çıkardı. Birincisi gen bulmadır. İkincisi genlerle hastalıklar arasındaki ilişkiyi bulmaktır: çok sayıda gen vardır ve hangi genin hangi hastalığa yol açtığını belirlemek, genlerin işlevlerini ve var olan genlerin sağlık durumlarıyla ilişkisini aramak süren bir hesaplama problemidir.

## 7. Genetik kod ve amino asitler

### 7.1 Kodonlar ve taban-4 sistemi

Slayttaki bilgiler (ekrandan, 00:40:00):

- 4 olası baz vardır (A, C, G, U).
- Üç nükleotidin her birleşimine kodon denir.
- $4^3 = 4 \times 4 \times 4 = 64$ olası kodon dizisi vardır.
- Her kodon bir amino aside karşılık gelmez: başlama kodonu AUG; durdurma kodonları UAA, UAG, UGA.
- Amino asit kodlayan 61 kodon vardır (AUG da dahil); amino asit sayısı 20 olduğundan genetik kodda fazlalık (redundancy) vardır.

Hoca $4^3$'ü ikilik sisteme benzeterek açıkladı. İkilik sistemde iki sembol vardır; üç bit ile $2^3 = 8$ olası birleşim elde edilir. Genetik kodda aynı yaklaşım iki yerine dört bazla uygulanır; matematiksel olarak bu bir taban-4 sistemidir. Kodonlar üç harf içerdiği için toplam $4^3 = 64$ olası kodon vardır. 64 kodondan 3'ü durdurma kodonu olduğu için $64 - 3 = 61$ kodon amino asit kodlar.

### 7.2 Başlama ve durdurma kodonlarını aramak

AUG kodonu bir genetik dizide (DNA dizisinde) görüldüğünde bir bilgi bölümünün başladığını gösterir. Durdurma kodonlarından biri görüldüğünde o bilgi orada biter; durdurma kodonu tek değil, üç tanedir (UAA, UAG, UGA).

Hoca bunu bir örüntü arama problemine çevirdi: bir DNA dizisinde kaç farklı bilgi bölümü olduğunu bulmak isteyen biri, dizide büyük olasılıkla AUG örüntüsünü arar. Elinizde bir string ya da karakter dizisi vardır; bu string içinde AUG örüntüsünü ararsınız ve bulduğunuz her yeri başlangıç konumu (başlama kodonu) olarak işaretlersiniz. O konumda bir bilgi başlar.

### 7.3 Fazlalık

Biyolojik olarak kullanılan toplam 20 amino asit vardır, 61 değil. Bu, genetik kodda fazlalık olduğu anlamına gelir: amino asitlerin çoğunu birkaç farklı kodon temsil eder. Hoca, aynı malzeme ve aynı protein sentez sürecinden farklı sonuçların (farklı proteinler, farklı hücreler) çıkabilmesinin bu fazlalıkla ilgili olabileceğini söyledi. Örnek olarak bir amino asidin iki kodonla (AAA ve AAG), lösinin ise altı farklı kodonla temsil edildiğini verdi.

<!-- BELİRSİZ: Altyazıda iki kodonlu amino asit de "leucine" diye geçiyor ("3A and AAG"); AAA ve AAG lizinin kodonlarıdır, büyük olasılıkla hoca lizin dedi ve Whisper karıştırdı. -->

### 7.4 20 amino asit ve ikinci tür veri

Hoca 20 amino asidin tablosunu gösterdi (glisin, alanin, valin, lösin...); tabloda her amino asidin kısa adı ve tek harfli kodu vardır. Amino asit dizileri kurulurken genetik bilgi, DNA dizisi yerine bu 20 harfin birleşimiyle ifade edilir. Ne arandığına bağlı olarak bu yolla daha çok bilgi elde edilebilir: bazı analizlerde DNA dizisini, bazılarında amino asit dizisini ele almak daha iyidir.

Böylece üzerinde çalışılacak ikinci tür veri ortaya çıkar: amino asit dizileri. Bunlar da karakter dizisi ya da string'dir. Tek fark, DNA dizisi yalnız dört harfin birleşimiyken amino asit dizisinin 20 harfin birleşimi olmasıdır.

### 7.5 Amino asitlerin özellikleri

Amino asitler proteinlerin temel yapı birimleridir (ekrandan, 00:45:00):

- **Hidrofilik** amino asitler suda çözünür.
- **Hidrofobik** amino asitler suda çözünmez.

Kısa polimer zincirlerine peptit, daha uzun zincirlere polipeptit ya da protein denir. mRNA kalıbından bu oluşuma translasyon denir ve protein biyosentezinin bir parçasıdır. Hoca, amino asitlerin başka özellikleri de olduğunu, şimdilik bunlara girilmeyeceğini, ama hidrofilik/hidrofobik gibi özelliklerin ileride analiz yöntemleri anlatılırken kullanılabileceğini söyledi.

Standart genetik kodla kodlanan 20 amino aside proteinojenik ya da standart amino asitler denir. Proteinlerde bulunan bazı başka amino asitler genellikle translasyon sonrası değişiklikle (post-translational modification) oluşur. Bu değişiklikler çoğu zaman proteinin işlevi ya da düzenlenmesi için gereklidir.

## 8. Proteinler

### 8.1 Protein yapımının akışı

Hoca kodun nasıl işlediğini bir şemayla gösterdi. Çift iplikli DNA bir kalıptır. DNA, transkripsiyon denen süreçle açılır ve mesajcı RNA oluşur. mRNA kodu taşır. Ardından translasyon denen süreçle yeni bir protein oluşur. Bu akışa biyolojinin merkezi dogması da denir.

### 8.2 Protein nedir?

Protein, amino asitlerden yapılmış büyük bir organik bileşiktir. Amino asitler doğrusal bir zincirde dizilir ve komşu amino asit kalıntılarının karboksil ve amino grupları arasındaki peptit bağlarıyla birleşir. Hoca bunun bir biyokimyasal süreç olduğunu ve ayrıntısının ders kapsamı dışında kaldığını söyledi.

Protein sözcüğü Yunanca "birincil" anlamına gelen bir sözcükten gelir. Hoca bunu "prototip" sözcüğüyle karşılaştırdı: buradaki "proto" aynı anlamı taşır.

Bir proteindeki amino asit dizisi bir genle tanımlanır ve genetik kodda kodlanır. Proteinler organizmaların temel parçalarıdır ve hücrelerdeki hemen her sürece katılır. Örneğin kaslardaki proteinler hareket etmeyi sağlar. Proteinler hücre ve doku yapısının da bileşenleridir. Hücre sinyalleşmesinde (hormonlar, kinazlar), bağışıklık yanıtlarında, hücre yapışmasında, hücre döngüsünde, enerji ve oksijenin taşınmasında önemli proteinler vardır.

Canlı organizmalarda bulunan yüz binlerce protein adlandırılmış, kataloglanmış ve özellikleri kaydedilmiştir. Bu özellikler proteinin işlevi, onu kodlayan gen, yokluğu ya da mutasyonuyla ilişkili olabilecek hastalıklardır. Hoca bunların hesaplamalı bağlamda çalışılacak başka bir bilgi türü olduğunu, proteinin özelliklerinin kategorik nitelikler olarak ele alınabileceğini söyledi.

### 8.3 Beslenmede protein

Hayvanlar ihtiyaç duydukları bütün amino asitleri sentezleyemez; temel (esansiyel) amino asitleri besinlerden almak zorundadır. Sindirim sürecinde hayvanlar (insanlar da) yutulan proteini serbest amino asitlere parçalar; bunlar sonra metabolizmada kullanılır. Hoca proteinin vücudun enerji kaynağı olduğunu da söyledi.

> **Ders sonrası not:** Hoca proteini "enerji kaynağı" diye niteledi. Proteinler enerji için de kullanılabilir, ama vücudun başlıca enerji kaynakları büyük olasılıkla karbonhidratlar ve yağlardır; proteinin asıl rolü yapı ve işlevdir.

## 9. Örnek: HIV proteazı ve ilaç keşfi

### 9.1 HIV nasıl çoğalır?

Hoca DNA bilgisinin virüsler tarafından nasıl kullanıldığını HIV örneğiyle anlattı. Slayttaki adımlar (ekrandan, 00:55:00):

1. Maruz kalma ve enfeksiyon.
2. HIV hücrenize girer.
3. Kendi hücreniz HIV "kodunu" okur ve HIV proteinlerini üretir.
4. Yeni viral proteinler HIV'i başka hücrelerin enfeksiyonuna hazırlar.

Önce virüs vücuda girer, sonra hücreye girer. Hoca bunun COVID enfeksiyonu için de geçerli olduğunu söyledi. Üçüncü adımda hücre, daha önce anlatılan protein oluşturma süreciyle (transkripsiyon ve translasyon) HIV proteinlerini üretir. Virüs kendini kopyalayamaz; kendi hücreniz onu kopyalar. Bir virüs bir hücreyi enfekte eder ve hücrenin içinde bu protein sentezi süreciyle birçok kopyası üretilir. Yeni virüsler hücreyi terk edip başka hücreleri enfekte eder; virüs böyle çoğalır.

Hoca bu süreç engellenmezse enfeksiyonun vücutta karmaşık süreçleri tetiklediğini ve sonunda ölüme yol açabildiğini söyledi. İlginç bir ayrıntı verdi: virüsün asıl amacı sizi öldürmek değildir; yaşamak ve çoğalmak ister, konağın ölmesini "istemez". Ölüme, bu sürecin vücutta tetiklediği istenmeyen karmaşık etkinlikler yol açar.

### 9.2 İlaç hedefi olarak HIV proteazı

Bu süreci engellemek mümkündür. İlaçların çoğu virüsün bu çoğalma sürecini engellemeyi hedefler: virüsün hücreye kenetlenmesi engellenir ya da kopyalama süreci devre dışı bırakılırsa çoğalma durur. Bu ilaçlara inhibitör denir. Slayttaki bilgiler (ekrandan, 01:00:00):

- Birçok ilaç proteinlerin aktif bölgelerine bağlanır.
- Bu HIV proteazı artık HIV proteinlerini enfeksiyona hazırlayamaz, çünkü aktif bölgesine bir inhibitör bağlanmıştır.
- Proteaz: protein ve peptitleri parçalayan bir enzim.

Slayttaki yapı görseli, peptidil bir inhibitörle bağlanmış HIV proteazıdır (PDB kimliği 1A8G).

<!-- BELİRSİZ: 00:56:24-00:56:59 arası altyazı bozuk (tek tek anlamsız sözcükler); bu kısım nota alınmadı. Ardından ilk ara verildi; 00:57:33-01:05:00 arasında altyazı yok, aradan dönüşteki ilk açıklamalar kayıp olabilir. -->

### 9.3 İlaç keşfi süreci

Aradan sonra ilaç keşfi anlatıldı (ekrandan, 01:05:00):

- **Hedef belirleme:** Hastalığın ilerlemesini durdurmak için hangi proteine saldırabiliriz?
- **Öncü molekül keşfi ve iyileştirme (lead discovery & optimization):** Bu proteine ne tür bir molekül bağlanır?
- **Toksikoloji:** Hoca bunu biyoenformatiğin alanları arasında daha önce andıklarını hatırlattı. Sorular şunlardır: ilaç hastayı öldürür mü, yan etkisi var mı, sorunlu bölgelere ulaşıyor mu?

Hoca geçmişteki yaklaşımı şöyle anlattı: bulaşıcı etkenden bir miktar binlerce küçük kuyucuğa konur, her kuyucuğa bilinen bir ilaç benzeri bileşik eklenir, neredeyse bilinen her ilaç denenir ve hangisinin etkeni öldürdüğüne bakılır. Bu çok sayıda deneme gerektirir. Etken gözle görülemeyecek kadar küçük olduğu için assay denen kimyasal testler kullanılır. Bunlar kimya uzmanlarının laboratuvarda yaptığı biyokimyasal testlerdir; bu tür laboratuvara ıslak laboratuvar (wet lab) denir. Hoca bunun önemli olduğunu ama dersin ilgi alanı dışında kaldığını söyledi.

Dersin yaklaşımı hesaplamalı taramadır. Hoca bunu bir bulmacaya benzetti: elimizde bulmacanın farklı parçaları vardır ve onları doğru yere oturtmaya çalışırız.

## 10. Biyoenformatiğin problem alanları

Hoca bazı problemlerden daha önce söz ettiğini, ama problemlerin genel olarak birkaç gruba ayrıldığını söyledi:

- **Genomik:** gen bulma ve açıklama (annotation, yani etiketleme) ile ilgilenir. Dizi hizalama ve veritabanı araması gerektirir. Hoca dizi hizalama ve veritabanı aramasının ileride anlatılacağını ve bunun bilgisayar mühendislerinin ilgi alanı olduğunu söyledi.
- **İşlevsel genomik:** mikrodizi ifade verileriyle ilgilenir; gen çiplerinin kullanımı çok büyük miktarda veri üretir.
- **Proteomik:** protein düzeyindeki yapıları inceler. Yapı tahmini, karşılaştırmalı modelleme, işlev tahmini ve gen ya da protein etkileşimlerinin analizi bu alandadır.
- **Yapısal biyoenformatik:** moleküler kenetlenme (docking; HIV örneğinde verildi) ve tarama ile ilgilenir.

### 10.1 Genomik

Genomik, bir organizmanın genomunun tamamının incelenmesidir (ekrandan, 01:10:00). Alan, organizmaların DNA dizisinin tamamını belirleme ve ince ölçekli genetik haritalama çabalarını kapsar. Hoca bu alanın çok gelişmiş olduğunu söyledi. ABD Çevre Koruma Ajansı'na (EPA) göre genomik terimi, ilk düşünüldüğü zamankinden daha geniş bir bilimsel araştırma ve teknoloji kapsamını içerir.

Genom, bir organizmanın genlerinin tamamıdır. Dolayısıyla genomik, bir hücrenin ya da dokunun bütün genlerinin DNA düzeyinde, mRNA düzeyinde (transkriptom) ya da protein düzeyinde (proteom) incelenmesidir. Transkripsiyondan sonra transkriptom, translasyondan sonra protein elde edilir.

### 10.2 Proteomik

Proteomik, proteinlerin, özellikle yapılarının ve işlevlerinin büyük ölçekte incelenmesidir. Proteinler hücrelerin fizyolojik metabolik yolaklarının ana bileşenleri olduğu için canlıların hayati parçalarıdır. Terim, genlerin incelenmesi olan genomik ile benzetme yapılarak türetilmiştir. Proteom, belirli bir protein kümesine yapılan değişiklikler dahil, bir organizma ya da sistem tarafından belirli bir zamanda ve hücrenin ya da organizmanın geçirdiği belirli koşullar ve stresler altında üretilen proteinlerin bütünüdür.

### 10.3 Yapısal biyoenformatik

Yapısal biyoenformatik, proteinler gibi biyolojik makromoleküllerin üç boyutlu yapısının analizi ve tahminiyle ilgilenen biyoenformatik dalıdır. "Yapı" terimi yapısal biyolojideki anlamıyla kullanılır; yapısal biyoenformatik hesaplamalı yapısal biyoloji olarak görülebilir.

## 11. RNA türleri, mRNA işleme ve merkezi dogma

### 11.1 RNA

Ribonükleik asit (RNA) bir nükleik asittir; uzun bir nükleotit zinciri içerir. Her nükleotit DNA'dakine benzer biçimde bir azotlu baz, bir riboz şekeri ve bir fosfattan oluşur. RNA, DNA'dan şu yönlerden ayrılır:

- Hücrede RNA genellikle tek ipliklidir, DNA çift ipliklidir.
- RNA nükleotitleri riboz içerir, DNA deoksiriboz içerir.
- RNA'da timin yerine urasil bazı vardır.

RNA, DNA'dan RNA polimeraz denen enzimlerle kopyalanır ve genellikle başka enzimlerle daha da işlenir. RNA protein sentezinin merkezindedir. Hoca önce "yan ürün" dedi, sonra düzeltti: RNA bu süreçte bir ara üründür. Ayrıca hangi genlerin ifade edileceğini düzenleyen RNA'lar vardır ve RNA virüslerin çoğunun genomudur.

Hoca bu bilginin hesaplamalı biyoenformatikte önemli olduğunu söyledi, çünkü RNA veritabanları, DNA veritabanları, amino asit veritabanları ve protein veritabanlarıyla çalışılacaktır.

<!-- BELİRSİZ: 01:15:00-01:15:24 arası altyazıda tek harfli "n" tekrarları var (Whisper bozması); nota alınmadı. -->

### 11.2 Mesajcı RNA (mRNA)

Adından da anlaşıldığı gibi mRNA, DNA'daki bilgiyi ribozom denen yapılara taşır; mesaj taşır. Ribozomlar proteinlerden ve ribozomal RNA'lardan oluşur; bunlar bir araya gelip mRNA'ları okuyabilen ve taşıdıkları bilgiyi proteinlere çeviren moleküler bir makine oluşturur. Hoca bunun HIV örneğinde anlatılan sürecin parçası olduğunu hatırlattı.

mRNA, DNA moleküllerinden kopyalanan genetik bilgiyi kodlayan doğrusal bir moleküldür. Bu kopyalama sürecine transkripsiyon denir: DNA'nın bir RNA molekülüne kopyalandığı süreçtir. DNA'daki mesaj, transkripsiyonla mRNA'ya aktarılır.

### 11.3 mRNA işleme ve splicing

Ökaryot genleri parça parça birleştirilebilir; bu parçalar daha önce anlatılan ekzonlar ve intronlardır. mRNA işleme intronları çıkarır ve ekzonları birbirine ekler (splicing).

Hoca bunu bir hesaplama problemi olarak anlattı. Protein sentezi biyokimyasal olarak yapılır, ama bunu hesaplamalı bir modelle temsil etmek istiyorsanız elinizde bir yapıdan elde ettiğiniz bir karakter dizisi (DNA dizisi) vardır ve ekzonlarla intronları belirlemek istersiniz. Gerçek bilgiyi bulmak için splice site belirleme (splice site identification) denen hesaplamalı bir süreç uygulamanız gerekir. Biyokimyasal olarak splicing, intronları diziden çıkarmak ve kodlayan, belirli amaçlar için bilgi içeren bölgeler olan ekzonları birleştirmektir. İşlenmiş mRNA daha sonra bir protein dizisine çevrilebilir. Bu süreci modellemek birçok algoritmik yaklaşım içerir.

Slayttaki mRNA işleme şeması (ekrandan, 01:20:00):

```text
DNA:           [ekzon][intron][ekzon][   intron   ][ekzon] Poly(A) bölgesi ... sonlanma bölgeleri
   | Transkripsiyon
Birincil RNA transkripti:  5' Cap ---------------------------------- 3'
   | Endonükleazla kesilme
                           5' -------------------------------- 3'
   | Poly(A) polimeraz + ATP
                           5' -------------------------------- A(100-250) 3'
   | RNA splicing (intronlar çıkarılır, ekzonlar birleştirilir)
mRNA:                      5' ----------- A(100-250) 3'
(kesilme, poli-A ekleme ve splicing adımları birlikte "pre-mRNA işleme"dir)
```

Hoca, kurulacak modelin böyle bir dosyayı alıp sınırları belirlemesi, intron bölümlerini atması ve yalnız ekzonları birleştirerek DNA dizisinin mRNA bilgi içeriğini oluşturması gerektiğini söyledi.

### 11.4 "Çöp DNA" değil

Hoca "bilgi içeriği" derken öteki bölgelerin işe yaramaz olduğunu kastetmediğini, onların farklı amaçları olduğunu vurguladı. Geçmişte insan DNA'sının yaklaşık yüzde 90'ı çöp (junk) olarak görülüyordu. Bunun nedeni, bu bölümlerin neyi temsil ettiğinin anlaşılmamasıydı. Bilinmediği için çöp deniyordu; ama giderek daha çok şey öğrenildikçe artık çöp denmiyor.

### 11.5 Transfer RNA (tRNA)

tRNA genellikle yaklaşık 74-95 nükleotitlik küçük bir RNA'dır. Translasyon sırasında ribozomdaki protein sentezi yerinde, büyüyen polipeptit zincirine belirli bir amino asidi taşır. Amino asidin bağlanması için 3' ucunda bir bölge vardır; bu kovalent bağı bir aminoasil-tRNA sentetaz katalizler. tRNA ayrıca mRNA'daki karşılık gelen üç bazlık kodon bölgesiyle eşleşebilen, antikodon denen üç bazlık bir bölge içerir.

Her tRNA molekülü yalnız bir tür amino aside bağlanabilir. Ama genetik kodda aynı amino asidi belirten birden çok kodon olduğu için farklı antikodonlar taşıyan tRNA molekülleri de aynı amino asidi taşıyabilir. tRNA'lar iyi tanımlanmış üç boyutlu yapılardır ve proteinlerin oluşumu için kritiktir.

### 11.6 Translasyon ve merkezi dogma

Translasyon, işlenmiş mRNA'nın nükleotit dizisinin, ribozomlar ve tRNA yardımıyla amino asitleri bir proteinde birleştirmek için kullanıldığı süreçtir.

Hoca tek tek anlatılan süreçleri merkezi dogmada topladı:

- **Replikasyon:** DNA kopyalanır.
- **Transkripsiyon:** bilgi DNA'dan RNA'ya geçer (RNA sentezi).
- **Translasyon:** RNA'dan yeni bir protein sentezlenir.

Proteinler böyle oluşur.

## 12. Gen, genom, transkriptom, proteom

Gen, bir kuşaktan ötekine bilgi taşıyan, kalıtımın fiziksel ve işlevsel birimidir (ekrandan, 01:25:00). Genom, bir organizmanın bütün genleri dahil eksiksiz DNA kümesidir; her genom o organizmayı kurmak ve sürdürmek için gereken bütün bilgiyi içerir. Genom büyüklüğü ve gen sayısı, organizmanın karmaşıklığını mutlaka belirlemez.

Hoca türler arasında genom karşılaştırması gösterdi: insan, fare, meyve sineği, maya, mısır. İnsanda gen sayısı yaklaşık 30 000 olarak verildi. Hoca insanın 23 kromozomu olduğunu söyledi.

> **Ders sonrası not:** Hoca 01:25:34 civarında "insanın 23 kromozomu var" dedi; doğrusu 23 çift (46) kromozomdur. Derste daha önce doğru olarak 22 çift otozom ve bir çift eşey kromozomu söylenmişti.

Fare insana biyolojik olarak çok benzer. Bu yüzden birçok ilaç deneyi önce farede yapılır, başarılı olursa insan deneylerine geçilir. Fare hızlandırılmış laboratuvar testleri için de kullanılır: insanda yıllar sürebilecek bir test farede aylar içinde yapılabilir.

Tanımlar:

- **Transkriptom:** olası bütün mesajcı RNA'ların eksiksiz topluluğu.
- **Proteom:** bir organizmanın üretebileceği bütün proteinlerin eksiksiz topluluğu.

## 13. Biyomedikal verinin bilgisayarda temsili

### 13.1 Kodlama ihtiyacı

Hoca bu temel biyoloji kavramlarından sonra bilginin bilgisayarda temsiline geçti. Veri temsili daha önce temel bir kavram olarak anlatılmıştı; burada hesaplamalı ve moleküler biyoloji bağlamında neyin nasıl temsil edileceği tartışıldı. Programların biyomedikal veriyle çalışabilmesi için verinin bir plana göre kodlanması gerekir; böylece bilgisayar belleğindeki ikili sayılar sayısal veriyi, metni ya da daha soyut veri türlerini temsil eder. Ya bir nicelik ya da bir nitelik temsil edilir. Biyomedikal veri için birçok kodlama şeması kullanılmıştır.

### 13.2 Veri türleri

- **Biyomoleküler dizi verisi ve proteinler:** Bunlar karakter ya da string'dir ve ASCII karakter kodlarıyla temsil edilir. Hoca, bu biyokimyasal yapıların anlaşılır biçimde kayda geçirilmesi için geçmişte kâğıda harflerle yazıldığını; şimdi bilgisayarda karakter olarak, yani ASCII kodlu veri olarak saklandığını söyledi.
- **Laboratuvar verisi:** Hastanede ya da klinikte hastadan alınan kan ve başka örneklerden yapılan test sonuçları. Kan hücresi sayısı ya da bir kan bileşeninin miktarı gibi sonuçlar sayısaldır; tamsayı ya da çoğu durumda kayan noktalı sayıyla temsil edilir. Bazen kategorik veri de üretilir: sayı yerine "kırmızı kan hücresi çok az, orta ya da çok yüksek" denebilir.
- **Tıbbi görüntü verisi:** Genellikle piksellerle temsil edilir. Bazı durumlarda hacimsel pikseller (voksel) vardır; hareketli görüntüler film ya da video olarak adlandırılır. Her piksel bir tamsayıdır ve bu tamsayı bir rengi temsil eder. Yani ikili bir tamsayıdır ama bir nicelik değil bir kod temsil eder.
- **Kaynakça verisi:** Medline gibi dergi makalesi veritabanlarındaki büyük kaynakça koleksiyonlarında arama ve sıralama yöntemleri gerekir. Bu veri metindir; içinde sayısal temsiller de olabilir. Buradaki hesaplama zorluğu literatürde arama yapıp aranan örüntülere göre bilgi çıkarmaktır; bu büyük olasılıkla doğal dil işleme (NLP) tekniklerini gerektirir. Bu veritabanlarındaki kayıtlar sayısal değildir; bazıları anahtar sözcüklerdir, ama sayısal veri de aranabilir.

### 13.3 DNA'nın programlarda temsili

Tipik bir bilgisayar kodlamasında her harf ASCII koduyla temsil edilir ve metin dosyasında 8 bit yer kaplar (ekrandan, 01:35:00). Baz dizileri harf dizileri ya da uzun string'ler olarak saklanır. Bu tür dizileri temsil etmenin bir başka yolu, her nükleotidi bir listede bir sembol olarak tutmaktır; tüm dizi sembollerden oluşan bir liste olur. Hoca bunun derste en çok çalışılacak veri türü olduğunu, tipik bir DNA veri dizisi olduğunu söyledi.

### 13.4 Protein veritabanı kaydı: UniProt/Swiss-Prot

Proteinler hakkında bilgi içeren büyük dijital veri depoları vardır: UniProt, Swiss-Prot, UniProt Knowledgebase. UniProt verisi çeşitli biçimlerde indirilebilir; İsviçre Biyoenformatik Enstitüsü tarafından yürütülür. Hoca, insan insülininin oluştuğu öncül proteine ait bir Swiss-Prot kaydından küçük bir kesit gösterdi. Kayıtta veriyi temsil etmek için birçok kod ve üst veri (metadata) vardır; asıl dizi kaydın sonunda başlar. Hoca bazı alanları açıkladı:

- **DR kayıtları:** çapraz referanslar; bu örnekte Gene Ontology'ye.
- **FT kayıtları:** özellik tanımları (feature table). Gösterilen özelliklerin bazıları amino asit dizisinde farklı yapı türlerinin bulunduğu yerlerdir. FT etiketinden sonraki adlar özellik türleridir; sayılar her özelliğin başlangıç ve bitiş noktalarıdır.
- **SQ bölümü:** amino asitlerin asıl dizisini içerir; her amino asit için bir harf.

Böyle bir veri okunduğunda üst veriden çok bilgi çıkarılabilir. Ama metni işlemeden önce büyük olasılıkla bütün bu üst veriyi ayıklayıp yalnız SQ bölümüne odaklanmak gerekir. Hoca bunu veriyi ayrıştırmak (parse), düzenli ifade (regular expression) terimleriyle düşünmek diye niteledi.

### 13.5 Enzyme veritabanı kaydı

Birçok protein enzim olarak işlev görür (ekrandan, 01:40:00): kimyasal tepkimeleri kolaylaştıran bileşiklerdir. Biyolojik olarak önemli birçok tepkime karşılık gelen enzim olmadan ilerlemez. Bu yüzden bir protein hakkında önemli bir bilgi onun işlevidir: bir enzim mi, ne tür bir enzim, enzimse hangi tepkimeleri kolaylaştırıyor?

Hoca ExPASy sitesindeki Enzyme veritabanından küçük bir kesit gösterdi (örnek malat dehidrojenaz kaydıydı):

- **ID satırı:** enzim komisyon (EC) numarası; her kayıt için benzersizdir.
- **DE satırı:** resmi ad.
- **AN satırları:** alternatif adlar, eş anlamlılar.
- **CC satırı:** yorum, açıklama.
- **PR satırı:** PROSITE veritabanına çapraz referans.
- **DR satırı:** Swiss-Prot veritabanındaki kayıtlara çapraz referans kümesi. Hoca DR'nin büyük olasılıkla "data reference" kısaltması olduğunu ama emin olmadığını söyledi.

> **Ek bilgi (derste anlatılmadı):** UniProt ve ExPASy biçimlerinde DR satırı büyük olasılıkla "Database cross-Reference" anlamındadır; yani başka veritabanlarındaki ilgili kayıtlara bağlantılardır.

### 13.6 Veritabanında ne aranır?

Bir veritabanında tek bir gen, protein ya da DNA molekülü incelenebilir. Örneğin insan beta globini için HBB (hemoglobin alt birimi beta) adlı bir gen vardır; bir protein dizisi, bir protein yapısı ve çeşitli varyasyon kayıtları bulunur. İnsan genomundaki bütün globin genleri ya da HBB dışı bütün varyantlar gibi büyük gruplar da düşünülebilir. Ya da daha önce bir hastalıkla ilişkilendirilmiş 100 genlik bir küme, hasta örneklerindeki varyasyonları değerlendirmek için incelenebilir. Hoca, veritabanında tek ve basit bir bilgi değil, aranana bağlı bir bilgi birleşimi bulunacağını, algoritmanın bu bilgiyi var olan veritabanlarından çıkaracak biçimde tasarlanacağını söyledi.

## 14. Biyolojik veritabanları

### 14.1 Üç ana merkez ve INSDC

Bu alandaki çalışmalar başladığından beri toplanan veriler saklanmaktadır (veri bankaları). 1982'den bugüne nükleotit dizisi verisini saklamaktan üç ana merkez sorumludur:

- Ulusal Biyoteknoloji Bilgi Merkezi'ndeki (NCBI) **GenBank**.
- Avrupa Biyoenformatik Enstitüsü'ndeki (EBI) Avrupa Nükleotit Arşivinin parçası olan **EMBL-Bank** nükleotit dizisi veritabanı (Avrupa Moleküler Biyoloji Laboratuvarı, EMBL).
- Japonya Ulusal Genetik Enstitüsü'ndeki **DDBJ** (DNA Data Bank of Japan).

<!-- BELİRSİZ: Altyazıda EBI'nin yeri "Kingston, England", DDBJ'nin yeri "National Institute of Genetics in Machine Learning" diye geçiyor; ikisi de Whisper bozması. Büyük olasılıkla Hinxton (İngiltere) ve Mishima (Japonya) söylendi. -->

Bu üç merkezin nükleotit koleksiyonları INSDC (International Nucleotide Sequence Database Collaboration, Uluslararası Nükleotit Dizisi Veritabanı İşbirliği) tarafından eşgüdümlenir.

### 14.2 NCBI'nın yapısı

Slayttaki NCBI düzeni (ekrandan, 01:45:00):

```text
Entrez sistemi (40 moleküler ve literatür veritabanı)
  erişim: web tarayıcısı, NCBI E-Utils, EDirect
  |
  +-- GenBank
  |     +-- Nucleotide
  |     +-- Genome Survey Sequences (GSS)
  |     +-- Expressed Sequence Tag (EST)
  +-- Trace Archive
  +-- Sequence Read Archive (SRA)
```

Hoca bunların her birinin büyük bir konu olduğunu, yalnız veri edinmek isteyenler için yol gösterdiğini söyledi. Ardından Avrupa Biyoenformatik Enstitüsü'nün veritabanı yapısı da gösterildi.

<!-- BELİRSİZ: 01:45:33-01:47:44 arası altyazı Türkçeye çevrilmiş ve bozuk; EBI yapısı ile 1982-2016 arasında veritabanlarındaki kayıt sayısının büyümesini gösteren slaytların ayrıntısı okunamadı. Aynı aralıkta "genetik gelişim teknolojisi" satırı Whisper tekrarı olarak çok kez geçiyor. -->

Hoca veritabanlarındaki kayıt sayısının 1982'den bu yana çok arttığını gösteren bir grafikten de söz etti.

## 15. Ölçek birimleri ve bir slayttaki birim hatası

### 15.1 DNA baz çifti ölçekleri

DNA uzunluğu baz çifti (bp) ile ölçülür. Slayttaki tablo (ekrandan, 01:50:00):

| Baz çifti | Birim | Kısaltma | Örnek |
|---|---|---|---|
| 1 | 1 baz çifti | 1 bp | |
| 1000 | 1 kilobaz çifti | 1 kb | Bir genin tipik kodlayan bölgesinin büyüklüğü |
| 1 000 000 | 1 megabaz çifti | 1 Mb | Tipik bir bakteri genomunun büyüklüğü |
| $10^9$ | 1 gigabaz çifti | 1 Gb | İnsan genomu 3 milyar baz çiftidir |
| $10^{12}$ | 1 terabaz çifti | 1 Tb | |
| $10^{15}$ | 1 petabaz çifti | 1 Pb | |

Hoca bunların doğru ölçüler olduğunu söyledi ve ikinci araya geçti.

<!-- BELİRSİZ: İkinci ara 01:48:08 civarında başladı; 01:49:08-01:59:30 arasında altyazı yok (Whisper "Altyazı M.K." satırları üretmiş). Aradan dönüşteki ilk anlatım kayıp olabilir. -->

### 15.2 Dosya boyutu ölçekleri tablosu

Aradan sonra hoca bir biyoenformatik kitabından aldığı "dosya boyutu ölçekleri" slaytını gösterdi (ekrandan, 02:00:00):

| Boyut | Kısaltma | Bayt sayısı | Örnek |
|---|---|---|---|
| Bayt | -- | 1 | Tek bir metin karakteri |
| Kilobayt | 1 kb | $10^3$ | Metin dosyası, 1000 karakter |
| Megabayt | 1 MB | $10^6$ | Metin dosyası, 1 milyon karakter |
| Gigabayt | 1 GB | $10^9$ | GenBank'ın büyüklüğü: 600 GB |
| Terabayt | 1 TB | $10^{12}$ | 1000 Genom Projesi'nin büyüklüğü: < 500 TB |
| Petabayt | 1 PB | $10^{15}$ | NCBI'daki SRA'nın büyüklüğü: 5 PB |
| Eksabayt | 1 EB | $10^{18}$ | Yıllık dünya çapında üretim: > 2 EB |

Hoca öğrencilere bu slaytta bir sorun olup olmadığını sordu (bkz. Örnek Sorular). Slaytı kendisinin hazırlamadığını, bir kitabın slaytlarından aldığını, aynı hatayı başka kitaplarda da gördüğünü söyledi. Bir öğrenci kilobaytın kısaltmasının küçük harfle "kb" yazıldığını fark etti; hoca bunun asıl sorun olmadığını söyledi. Hoca kitabın yazarına bu slayttaki sorunu yazdığını ve yazarın hak verdiğini anlattı.

### 15.3 Hocanın düzeltmesi: kapasite ikili, hız ondalık

Hoca slaytın üstüne çarpı işareti koydu (ekrandan, 02:05:00) ve açıkladı: bir bilgisayar sisteminin performansı anlatılırken, yani hızdan söz ederken ondalık katlar kullanılır (kilo $= 1000$). Kapasiteden söz ederken ise ikinin kuvvetleri kullanılır. Slayttaki tablo dosya boyutlarını, yani kapasiteyi anlattığı için yanlıştır. Doğru ölçek şöyledir:

| Boyut | Hocanın verdiği doğru değer | Bayt | Slayttaki değer |
|---|---|---|---|
| Bayt | $2^0$ | 1 | 1 |
| Kilobayt | $2^{10}$ | 1 024 | 1 000 |
| Megabayt | $2^{20}$ | 1 048 576 | 1 000 000 |
| Gigabayt | $2^{30}$ | 1 073 741 824 | $10^9$ |
| Terabayt | $2^{40}$ | 1 099 511 627 776 | $10^{12}$ |
| Petabayt | $2^{50}$ | yaklaşık $1{,}126 \times 10^{15}$ | $10^{15}$ |
| Eksabayt | $2^{60}$ | yaklaşık $1{,}153 \times 10^{18}$ | $10^{18}$ |

(Bayt sütunu ara adım eklendi; değerler python ile hesaplandı.) Fark her basamakta büyür: kilobaytta oran $1024/1000 = 1{,}024$ iken eksabaytta $2^{60}/10^{18} \approx 1{,}153$ olur.

> **Hocanın vurgusu:** $10^3$ ile $2^{10}$ aynı şey değildir; biri 1000, diğeri 1024'tür. Bu hatayı bilgisayar mimarisi ya da sayısal mantık kitaplarında görmezsiniz; bilgisayar sistemleri geçmişi olmayan yazarların, bilgisayarla ilgili bir kavramı anlatmaya çalışırken yazdığı kitaplarda görürsünüz.

> **Ek bilgi (derste anlatılmadı):** IEC standardı (büyük olasılıkla 1998'den beri) ikili katlar için ayrı adlar tanımlar: kibibayt (KiB, $2^{10}$ bayt), mebibayt (MiB, $2^{20}$ bayt), gibibayt (GiB) vb. Bu standarda göre "kilo, mega" önekleri ondalık anlamda kullanılır; disk üreticileri de çoğunlukla ondalık birim kullanır. Hocanın anlattığı ikili kullanım, bilgisayar mimarisi ve işletim sistemlerinde yerleşik olan geleneksel kullanımdır.

<!-- BELİRSİZ: 02:05:43-02:06:13 arası altyazı Türkçeye çevrilmiş ve bozuk; hocanın bu konudaki son cümleleri okunamadı. -->

## 16. Veritabanlarına erişim ve genom tarayıcıları

<!-- BELİRSİZ: 02:06:43-02:09:53 arası altyazı Türkçeye çevrilmiş ve kısmen bozuk; aşağıdaki paragraf yalnız anlaşılabilen kısımlardan kuruldu. -->

Hoca "takson" teriminin anlamını sordu ve açıkladı: takson, biyolojik sınıflandırmadaki bir grup ya da bir kutudur. Veritabanı aramalarında DNA ya da protein veritabanları kullanılabilir. Protein verisi genellikle DNA verisinden transkripsiyon ve splicing süreçleriyle ilişkilidir. Hoca daha önce de söylediği gibi bir protein modeli kurmak isteyenin bu süreçleri de modellemesi gerektiğini tekrarladı: DNA verisi okunur ve bu veriden proteinin okunma süreci modellenir. Örnek olarak UniGene veritabanından ve NCBI Taxonomy Browser aracından söz etti; veritabanlarındaki veriyi okumak için hazırlanmış birçok araç vardır.

Erişim numaraları (accession numbers) dizilerin etiketleridir. NCBI, GenBank gibi DNA, RNA ya da protein dizileri hakkında bilgi içeren veritabanlarını barındırır. Bilgi edinmeye ilgilenilen bir proteinin adı gibi bir sorguyla ya da ilgilenilen DNA dizisini oluşturan ham nükleotitlerle başlanabilir (ekrandan, 02:10:00). Hoca kayıt türlerini sıraladı: tam genom, tam kromozom, genomik contig, mRNA, protein (NP öneki) vb.

Dizilere erişim için NCBI'nın bir aracıyla beta globin için örnek bir sorgu gösterildi. Sonuç FASTA biçimindeydi: FASTA bir dizi biçimidir ve örnek, insandan (Homo sapiens) alınan beta globin verisiydi.

Genom tarayıcıları, kromozomal konumları açıklama izleri (annotation tracks) ile görselleştiren çok yönlü araçlardır. Gen gibi ilgilenilen bir kromozomal özellikle ilgili veriyi keşfetmek için kullanışlıdır. Ensembl, UCSC ve NCBI'nın sağladığı araçlar vardır; yüzlerce uzmanlaşmış genom tarayıcısı ve internette binlerce veritabanı bulunur. NCBI'nın web tabanlı genom tarayıcısı kullanımı kolay bir kaynaktır; orada veri sorgulanabilir ve görselleştirme örnekleri incelenebilir.

> **Hocanın vurgusu:** Belirli bir gen hakkında bilgi ararken resmi gen simgesini bildiğinizden ve uygun türü seçtiğinizden emin olmalısınız. Bunun için moleküler biyoloji arka planı gerekir.

Biyoenformatik alanı, modern dizileme teknikleriyle gelen büyük miktarda dizi verisi nedeniyle hâlâ hızla büyümektedir. Genomik veri saklayan birçok veritabanı ve bilgi çıkarmak için birçok yaklaşım vardır; bu araçları ve bu veri türlerini bilmek gerekir.

> **Hocanın vurgusu:** Bu dersin dersi şudur: üzerinde çalıştığınız verinin biçimi ve ölçü birimleri dahil bütün özelliklerini bilmelisiniz. Herhangi bir analize başlamanın ön koşulu iyi veriye sahip olmaktır. İyi, uygun veriniz yoksa analiz teknikleri uygulamanın anlamı yoktur, çünkü istenen sonucu asla alamazsınız.

## 17. Hesaplamaya giriş: teknolojik zemin

### 17.1 Neden ve hangi dil?

DNA analizine algoritmik yaklaşımlar anlatılmadan önce teknik ortamın tanımlanması gerekir. Hoca bu yüzden bazı hesaplama kavramlarını tanıtacağını söyledi. Bu derste geleneksel olarak Perl dili kullanılıyordu; zaman elverirse Python'a giriş de eklenecek ve yavaş yavaş Python'a geçilecek. Önce teknik giriş, sonra Perl dili gelecek; Perl tamamen öğretilmeyecek, ama Perl ile çalışabilecek düzeye gelinecek.

Bu bölümün öğrenme hedefleri: sıra, yineleme ve seçim süreçlerini (programlamanın temel yapı taşlarını) anlamak; sabitler, komutlar ve koşullar; değişken kapları; bazı Perl operatörleri ve örüntü eşleme teknolojisi. Öğrenciler büyük olasılıkla Java, C, belki C++ ya da C# görmüştür. Perl'in Python'a benzeyen özellikleri vardır: ikisi de betik dili olarak kullanılabilir. Perl eski bir dildir ama biyoenformatikte hâlâ yaygın kullanılır; bu yüzden onu tanımak iyidir.

Slayttaki amaç (ekrandan, 02:20:00): dersin hedeflerinden biri, öğrencilere biyoenformatik alanında bilgisayar programları geliştirmenin ana aracı olarak bir programlama dili (Perl, Python) hakkında anlayış ve yetenek kazandırmaktır. Hoca dersin bilgisayar dışı bölümlerden öğrencilere de açık olduğunu varsayarak bu temel kavramların anlatılması gerektiğini söyledi.

### 17.2 Donanım ve yazılım

Hoca "bilgisayarların en genel anlamda iki ana bileşeni nedir?" diye sordu; cevap donanım ve yazılımdır (bkz. Örnek Sorular). Bir sisteme bilgisayar denebilmesi için donanımı ve yazılımı olmalıdır. Bir bilgisayar normalde birkaç katmandan oluşur; bazı katmanlar yazılımdadır, donanım için yalnız bir katman vardır.

### 17.3 Hesaplamanın kuramı ve kısıtları

Slayttaki bilgiler (ekrandan, 02:25:00):

- Kuramda bilgisayar, hesaplanması mümkün olan her şeyi hesaplayabilir; yeterli bellek ve zaman verilirse.
- Pratikte problem çözmek, kısıtlar altında hesaplama yapmaktır: zaman (hava tahmini, animasyonun bir sonraki karesi), maliyet (cep telefonu, otomotiv motor denetleyicisi), güç.

Hoca bunu bir hesap makinesi ile süper bilgisayar karşılaştırmasıyla açıkladı. Bütün bilgisayarlar, yeterli zaman ve bellek verilirse aynı şeyi hesaplayabilir; bu, bütün hesaplama aygıtlarının temel ortak özelliğidir. Aynı problem için farklı sonuç veriyorlarsa biri yanlıştır ya da arızalıdır: $2 + 2$ hesap makinesinde de süper bilgisayarda da 4 etmelidir. Fark sürededir: bir avuç içi bilgisayar ya da akıllı telefon karmaşık bir problem için aylar harcayabilir, süper bilgisayar saniyenin kesirleri içinde sonuç verir.

Pratikte bu lüks yoktur; hemen hiçbir zaman yeterli bellek ve zaman olmaz. Kısıtlar:

- **Zaman:** Sonuç olabildiğince çabuk alınmalıdır. Hava tahmininde geçmiş bilgiler verilir ve yarının havası tahmin edilir; sonuç iki gün sonra gelirse anlamı yoktur, yarın gelmeden gelmelidir. Animasyonda bir sonraki hareket beklerse gerçek hareket hissi oluşmaz. "Zaman paradır."
- **Maliyet:** Sistem karşılanabilir olmalıdır.
- **Güç:** Hareketlilik kritik bir gereksinimse güç çok önemlidir, özellikle kendi güç kaynağı olan dizüstü bilgisayarlar gibi aygıtlarda.

<!-- BELİRSİZ: 02:25:00-02:26:27 ve 02:28:59-02:29:47 arası altyazı Türkçeye çevrilmiş ve bozuk; bu aralıktaki anlatımın bir kısmı (bilgisayarın dış dünyayla etkileşimi şeması) okunamadı. -->

### 17.4 Teknolojinin katmanları

Bilgisayar sistemi dış dünyayla etkileşir. Örneğin akıllı bir otomobilin parçası olan gömülü bir sistem, sürüş ya da yakıt mekanizması gibi otomobilin başka bileşenleriyle etkileşir. Normal bir bilgisayarda dış dünyanın bir kullanıcı ya da başka bir bilgisayar olduğu varsayılırsa, başka bir bilgisayarla arayüzü ağ, son kullanıcıyla etkileşimi yazıcı, klavye, ekran ve fare sağlar.

Yazılım katmanları (ekrandan, 02:30:00):

- **İşletim sistemi:** doğrudan donanımla etkileşir; donanım kaynaklarının verimli kullanılmasından sorumludur.
- **Araçlar:** işletim sisteminin sunduklarından yararlanan yazılımlar; programlama dilleri, veritabanları, düzenleyiciler, arayüz oluşturucular. Uygulamalar genellikle bu araçlarla geliştirilir, çünkü araçlar programcıya sistemin kaynaklarına erişim sağlar.
- **Uygulamalar:** en kullanışlı yazılım kategorisi; web tarayıcıları, e-posta istemcileri, web sunucuları, kelime işlemciler vb.

Hoca, araçlar düzeyinde çalışabilmek için iyi bir programcı olmak gerektiğini, uygulamaların ise çok geniş bir kullanıcı kitlesi için tasarlandığını söyledi: oyunları, hiç bilgisayar eğitimi almamış ya da yaşlı insanlar bile kullanabilir.

### 17.5 Soyutlama düzeyleri

Hoca bir bilgisayar sistemini yukarıdan aşağı şu düzeylerle anlattı:

```text
Problem
Algoritma
Dil
Komut kümesi mimarisi (ISA)
Mikromimari
Devreler
Aygıtlar (yarı iletken aygıtlar, katı hal fiziği)
```

Problemi formüle etmek için algoritmalar, algoritmaları gerçekleştirmek için diller vardır. İşlemcinin komut kümesi mimarisi, bir dilde kodlanmış algoritmanın belirli bir donanımda çalışmasını sağlar. Ardından mikromimari, elektrik devreleri ve en altta fiziksel aygıtlar gelir. En alt düzey katı hal fiziğiyle ilgilidir ve dersin kapsamı dışındadır; yalnız gerçek çip tasarlayan (örneğin ASIC tasarımcısı) ya da analog hesaplama sistemleriyle uğraşan biri bu düzeyi bilmelidir.

Katmanlar arasında sistematik bir dönüşüm dizisi uygulanır: problem verilir; yazılım tasarımında problemi bilgisayarda temsil edecek bir algoritma ve veri yapısı seçilir; programlamada bu tasarım belirli bir dille ifade edilir; derleme ya da yorumlama süreciyle program işlemcinin anlayacağı makine komutlarına çevrilir. Sonuç, bir komut kümesi mimarisinin komutlarından oluşan bitler, baytlar ya da sözcükler dizisidir.

Her düzeyin açıklaması (ekrandan, 02:35:00):

- **Problem tanımı:** doğal dille ifade edilir; belirsiz ve kesinlikten uzak olabilir. Biri gelir ve "şu girdileri alıp şunu yapan ve bana şu sonucu veren bir program istiyorum" der. Hoca bunu sistem analizi ve tasarımındaki ilk adıma, gereksinim analizi için bilgi toplamaya benzetti.
- **Algoritma:** bitmesi güvence altında olan adım adım bir yöntemdir; kesinlik (definiteness), etkin hesaplanabilirlik ve sonluluk gerektirir.
- **Program:** algoritmayı bir bilgisayar diliyle ifade etmektir; yüksek ve alt düzey diller vardır.
- **Komut kümesi mimarisi:** bilgisayarın yapabileceği komut kümesini belirler; bu düzeyde veri tipleri, adresleme kipleri vb. tanımlanır.
- **Mikromimari:** bir işlemci uygulamasının ayrıntılı organizasyonudur. Tek bir komut kümesi mimarisinin farklı uygulamaları olabilir: mimari aynı, organizasyon farklı.
- **Mantık devreleri:** mikromimariyi gerçekleştirmek için temel işlemlerin birleşimleridir; bu düzeyde de birçok seçenek vardır.

<!-- BELİRSİZ: 02:36:29-02:36:58 arası altyazı ders akışıyla ilgisiz cümleler içeriyor (büyük olasılıkla Whisper halüsinasyonu); nota alınmadı. -->

### 17.6 Her düzeyde birçok seçenek

Hoca kavramı örnekle somutlaştırdı (ekrandan, 02:40:00). Problem: bir denklem sistemi çözmek (hoca bunun büyük olasılıkla bir kısmi diferansiyel denklem olduğunu söyledi).

```text
Bir denklem sistemi çöz
  +-- Red-black SOR
  +-- Gauss eleme
  |     +-- FORTRAN
  |     +-- C
  |     |     +-- PowerPC
  |     |     +-- Intel x86
  |     |     +-- Atmel AVR
  |     +-- C++
  |     +-- Java
  +-- Jacobi yinelemesi
  +-- Multigrid
```

Adım adım seçimler:

1. **Algoritma:** Sayısal yöntemler konusu olan dört yaklaşım vardır (red-black SOR, Gauss eleme, Jacobi yinelemesi, multigrid). Gauss eleme seçildiğini varsayalım.
2. **Dil:** Yüzden fazla programlama dili vardır; örnekte dört seçenek var (Fortran, C, C++, Java). C seçildiğini varsayalım.
3. **Mimari:** PowerPC, Intel mimarisi ya da gömülü uygulamalar için RISC mimarili Atmel. Uygulama gömülü sistem içinse Atmel, genel amaçlıysa PowerPC ya da Intel seçilir. Bu, eldeki olanaklara da bağlıdır. Intel mimarisi seçildiğini varsayalım.
4. **Uygulama (organizasyon):** Performans gereksinimine göre farklı Intel işlemcileri seçilebilir (örneğin Pentium 4, Xeon). Üçünün mimarisi aynı, uygulamaları farklıdır; farklı organizasyonlar kullanırlar. Pentium 4 seçildiğini varsayalım.
5. **Toplama devresi:** Toplama ripple carry toplayıcıyla ya da carry look-ahead toplayıcıyla gerçekleştirilebilir (sayısal tasarım konusu). Ripple carry toplayıcı daha yavaştır, carry look-ahead toplayıcı daha hızlıdır ama daha çok güç harcar. Birincil amaç mobil ya da düşük güçlü bir aygıtsa büyük olasılıkla ripple carry, yüksek performanslı bir sistemse carry look-ahead kullanılır. Carry look-ahead toplayıcılı Pentium 4 seçildiğini varsayalım.
6. **Üretim teknolojisi:** CMOS, bipolar ya da galyum arsenit. CMOS diğerlerinden çok daha az güç harcar ama daha yavaştır. Bipolar daha hızlıdır ama CMOS'tan çok güç harcar. Galyum arsenit en hızlısıdır ama çalışmak için çok güç ister. Düşük güç gerekiyorsa CMOS, orta güç ve daha yüksek hız gerekiyorsa bipolar, çok özel bir uygulamaysa galyum arsenit seçilir.

<!-- BELİRSİZ: 02:40:16-02:40:28 arası altyazı karışık; hocanın saydığı üç Intel işlemcisinin ilki "Sentinel" diye geçiyor (büyük olasılıkla Celeron); slayt karesi bu anda okunmadı. -->

> **Ders sonrası not:** Hoca CMOS'u "complementary metal oxide silicon" diye açtı; doğrusu complementary metal-oxide-semiconductor (tümleyen metal-oksit-yarı iletken).

> **Hocanın vurgusu:** Her düzeyde birkaç seçenek vardır ve bu yüzden ödünleşimler vardır. Maliyet, performans ve güç arasında denge kurulur; hangisi öncelikliyse ona göre seçilir.

<!-- BELİRSİZ: 02:44:14-02:44:48 arası altyazıda Whisper tekrarı ("Bipolar and higher speed ... a problem") var; nota alınmadı. -->

## 18. Programlama dillerinin sınıflandırılması

Hoca programlama dillerinin nasıl sınıflandırıldığını sordu (bkz. Örnek Sorular). Bir sınıflandırma yüksek düzey ve alt düzey dillerdir; nesneye yönelik diller gibi başka sınıflandırmalar da vardır. Hoca ise çalışma ortamına göre sınıflandırmayı anlattı (ekrandan, 02:50:00):

```text
C, Fortran, Ada, vb.  -> Derleyici -> Assembly dili -> Assembler -> Çalıştırılabilir dosya --+
Basic ---------------------------------------------------------> Yorumlayıcı --------------+
Java -> Derleyici -> Bayt kodu --------------------------------> Yorumlayıcı --------------+
                                                                                           v
                                         Komut kümesi mimarisi (ISA)
                          HW uygulaması 1 | HW uygulaması 2 | ... | HW uygulaması N
```

- **Derlenen diller:** Kod yazılır ama doğrudan çalıştırılmaz. Belirli bir mimari için derlenir, bağlanır, assembler'dan geçer ve çalıştırılabilir bir dosya elde edilir. Program ancak bundan sonra çalışır. Çalıştırılabilir dosya komut kümesi mimarisine eşlenir ve hangi donanım uygulamasındaysa onun üzerinde çalışır.
- **Yorumlanan diller:** Basic ya da MATLAB gibi diller. Bir çalışma zamanı ortamı ya da yorumlayıcı vardır; derleme aşaması yoktur, kod doğrudan çalışır.
- **Platformdan bağımsız diller:** Ne derlenen ne yorumlanan; Java böyle bir dildir. Derlenen dillerde sonunda komut kümesi mimarisine göre çalıştırılabilir bir program elde edilir. Java'da da bir derleyici vardır, ama sonuç komut kümesi mimarisine göre çalıştırılabilir kod değil, genel bir bayt kodudur. Bu bayt kodu belirli makinede yorumlanarak o makinenin komut kümesi mimarisine çevrilir. Böylece bir platformda yazılan Java programı değiştirilmeden başka bir platformda çalışabilir (örneğin Macintosh'ta yazılıp IBM'de çalıştırılabilir). Java programlarını çalıştırmak için Java çalışma ortamı (JRE) gerekir; yani yine bir tür yorumlayıcı gerekir.
- **Betik dilleri:** Perl ne tam derlenen ne tam yorumlanan bir dildir; arada kalır, hem derlenebilir hem yorumlanabilir. Hoca Python'un da aynı olduğunu düşündüğünü söyledi. Bunlara betik dilleri denir.

<!-- BELİRSİZ: Hoca 02:47:56 civarında Python ve Perl'i önce yorumlanan dillerle birlikte saydı, sonra 02:50:35 civarında arada kalan betik dilleri olarak sınıfladı; not ikinci sınıflandırmayı esas aldı. 02:49:22-02:49:26 arası altyazı bozuk. -->

Hoca bir sonraki derste birkaç teknik tanımla devam edileceğini, yaklaşık iki hafta içinde de asıl algoritmaların tartışılmaya başlanacağını söyledi.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:29:15): Kalıtım (heredity) nedir?

> **Cevap (derste verildi):** Kalıtım, özelliklerin ebeveynlerden yavrulara aktarılmasıdır. Gen, kalıtımın temel fiziksel ve işlevsel birimidir; bir kuşaktan ötekine bilgi taşır.

**Soru 2** (ekrandan, 02:00:00; derste sözlü, 02:00:20): Aşağıdaki "dosya boyutu ölçekleri" tablosunda sorun nedir?

| Boyut | Kısaltma | Bayt sayısı |
|---|---|---|
| Bayt | -- | 1 |
| Kilobayt | 1 kb | $10^3$ |
| Megabayt | 1 MB | $10^6$ |
| Gigabayt | 1 GB | $10^9$ |
| Terabayt | 1 TB | $10^{12}$ |
| Petabayt | 1 PB | $10^{15}$ |
| Eksabayt | 1 EB | $10^{18}$ |

> **Cevap (derste verildi):** Bir öğrenci kilobayt kısaltmasının küçük harfle "kb" yazıldığını söyledi; hoca bunun asıl sorun olmadığını belirtti. Asıl sorun, dosya boyutu bir kapasite ölçüsü olduğu halde ondalık katların kullanılmasıdır. Kapasite ikinin kuvvetleriyle ölçülür: 1 KB $= 2^{10} = 1024$ bayt, 1 MB $= 2^{20}$, 1 GB $= 2^{30}$, 1 TB $= 2^{40}$, 1 PB $= 2^{50}$, 1 EB $= 2^{60}$ bayt. Ondalık katlar (kilo $= 1000$) hız gibi performans ölçüleri için kullanılır.

**Soru 3** (derste sözlü, 02:06:43): Takson ne demektir?

> **Cevap (derste verildi):** Takson, biyolojik sınıflandırmadaki bir grup ya da sınıflandırma şemasındaki bir kutudur. <!-- BELİRSİZ: Bu kısım altyazıda Türkçeye çevrilmiş ve bozuk; sorunun ve cevabın tam metni okunamadı. -->

**Soru 4** (derste sözlü, 02:20:18): En genel anlamda bilgisayarların iki ana bileşeni nedir?

> **Cevap (derste verildi):** Donanım ve yazılım. Bir sisteme bilgisayar denebilmesi için ikisine de sahip olması gerekir.

**Soru 5** (derste sözlü, 02:45:00): Programlama dilleri çalışma ortamına göre nasıl sınıflandırılır?

> **Cevap (derste verildi):** Öğrencilerden ilk gelen cevap yüksek düzey / alt düzey ayrımıydı; hoca bunun da bir sınıflandırma olduğunu ama çalışma ortamına göre sınıflandırmayı sorduğunu söyledi ve "bazı diller için derleyicimiz var" diye ipucu verdi. Çalışma ortamına göre diller derlenen (C, Fortran, Ada), yorumlanan (Basic, MATLAB), platformdan bağımsız (Java, bayt kodu + JRE) ve bunların arasında kalan betik dilleri (Perl, Python) diye sınıflanır.

## Dersin Toparlaması

Bu derste biyoenformatiğin hammaddesi olan biyolojik veri, kaynağından başlayarak tanındı. Hücreden çekirdeğe, kromozoma, DNA'ya ve gene inen hiyerarşi; DNA'nın nükleotit yapısı ve A-T, C-G eşleşmesi; ekzon, intron ve düzenleyici bölgelerden oluşan gen yapısı; $4^3 = 64$ kodonlu, başlama ve durdurma kodonları olan ve fazlalık içeren genetik kod; RNA türleri ve replikasyon-transkripsiyon-translasyon akışıyla merkezi dogma anlatıldı. HIV proteazı örneği, bu biyolojik bilginin ilaç tasarımında hedef belirleme ve moleküler kenetlenme problemlerine nasıl dönüştüğünü gösterdi. Bütün bunların programcı için özeti şudur: DNA dört harfli, protein 20 harfli bir karakter dizisidir; gen bulma, splice site belirleme ve örüntü (örneğin AUG) arama bu diziler üzerinde yapılan hesaplama problemleridir.

Dersin ikinci yarısında bu verinin bilgisayarda nasıl temsil edildiği (ASCII metin, sayısal ve kategorik laboratuvar verisi, piksel tabanlı görüntüler), UniProt/Swiss-Prot ve Enzyme kayıtlarının yapısı, GenBank, ENA ve DDBJ'den oluşan INSDC ile NCBI'nın veritabanı düzeni görüldü. Birim ölçeklerinde kapasitenin ikili, hızın ondalık katlarla ölçüldüğü vurgulandı ve "verinizi biçimi ve birimleriyle tanımadan analize başlamayın" ilkesi konuldu. Son bölümde hesaplamanın teknolojik zemini kuruldu: kuram ve pratik kısıtlar, yazılım katmanları, problemden aygıta soyutlama düzeyleri, her düzeydeki seçenek ve ödünleşimler ve dillerin derlenen, yorumlanan, platformdan bağımsız ve betik dilleri diye sınıflanması. Sonraki derslerde birkaç teknik tanımla devam edilip Perl (ve zamanla Python) üzerinden asıl algoritmalara geçilecek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
