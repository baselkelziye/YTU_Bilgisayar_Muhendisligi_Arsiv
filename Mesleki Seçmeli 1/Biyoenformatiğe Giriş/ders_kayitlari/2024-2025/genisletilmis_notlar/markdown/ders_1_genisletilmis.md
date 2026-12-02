# Ders 1 Genişletilmiş Notu: Biyoenformatiğe Giriş: Tanımlar, Kapsam ve Uygulamalar

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Dili ve Kaynaklar
- 2. "Bio" ile Başlayan Alanlar
- 3. Biyomühendislik Şemsiyesi
- 4. Giriş: İnternet ve Protein Etkileşim Ağı
- 5. Biyoenformatik Nedir?
- 6. Merkezi Dogma ve Yaşam Ağacı
- 7. Pratik Tanım, In Silico ve Teknikler
- 8. DNA ve Turing Makinesi
- 9. İyi Bir Biyoenformatikçi Olmak
- 10. Uygulama Alanları ve Hesaplamalı Biyolojinin Kapsamı
- 11. Biyoenformatik Neden Önemli? Veri Büyümesi ve Hastalıklar
- 12. İlaç Geliştirme Yaşam Döngüsü
- 13. Killer Application: Kişiselleştirilmiş Tıp
- 14. Biyoenformatik Yazılımı: İki Kültür
- 15. Öğrenme Kuralları ve Tekrarlanabilir Araştırma
- 16. Biyoenformatik Araştırma Alanları
- Örnek Sorular

## 1. Dersin Dili ve Kaynaklar

Ders İngilizce açıldığı için konu anlatımı İngilizce yürütülür. Dersin tek bir ders kitabı yoktur; hoca yıllar içinde farklı kaynaklardan derlediği slaytları kullanır ve bu materyaller dersin web sayfasında bulunur. Yine de bir kitap izlemek isteyenler için birçok seçenek vardır.

Gösterilen kitaplardan biri David W. Mount'un "Bioinformatics: Sequence and Genome Analysis" kitabıdır (ekrandan, 00:20:00). Hoca kitapların iki gruba ayrıldığını söyledi: Bir kısmı biyologlar ve genetikçiler tarafından yazılmıştır ve biyoloji ağırlıklıdır, bir kısmı bilgisayarcılar tarafından yazılmıştır. Hangi tarafa daha çok ağırlık vermek istendiğine göre kitap seçilebilir. Anılan diğer kitaplar şunlardır:

- "Biological Sequence Analysis: Probabilistic Models of Proteins and Nucleic Acids": istatistiksel yaklaşan bir kitap.
- "Algorithms on Strings, Trees and Sequences": algoritmik yaklaşan bir kitap.
- Perl ile biyoenformatiğe başlangıç kitabı.
- "Bioinformatics Computer Skills" ve hesaplamalı biyolojiye giriş kitabı.
- Genetik bilimine göre yazılmış, kolay anlaşılır bir biyoenformatik kitabı.

<!-- BELİRSİZ: Kitap slaytlarından yalnız Mount kitabının kapağı karede görünüyor; diğer kitap adları altyazıdaki kırık ifadelerden çıkarıldı. -->

Programlama dili konusunda hoca, günümüzde Python'un öne çıktığını, ama biyoenformatikte Perl'ün eski bir dil olmasına rağmen hâlâ yaygın kullanıldığını belirtti.

## 2. "Bio" ile Başlayan Alanlar

Biyoenformatiği konumlandırmak için hoca önce "bio" ile başlayan ve birbirine karışan alanları tanıttı (ekrandan, 00:25:00). "Bio" ile başlayan her şey bir biyolojik varlıkla, bir canlı mekanizmasıyla ya da bir biçimde biyolojiyle ilgilidir. Bu terimler arasında klinik mühendislik, tıp mühendisliği, tıbbi teknoloji, sağlık teknolojisi, sağlık bilişimi ve bu dönem çalışılacak olan biyoenformatik vardır.

### 2.1 Tıp Mühendisliği

Tıp mühendisliği, mühendislik kavramlarını ve teknolojiyi enstrümantasyonun, tanı ve tedavi cihazlarının, yapay organların ve diğer tıbbi cihazların geliştirilmesinde kullanan alandır. Rolü, biyoloji ve tıbbın ileri teknolojinin avantaj sağlayabileceği kısımlarını belirlemektir.

### 2.2 Biyomedikal Mühendisliği

Biyomedikal mühendisliği büyüyen ve genişleyen, disiplinlerarası bir meslektir. Hoca "disiplinlerarası" kelimesinin önemini vurguladı: Birkaç geleneksel disiplin, yani biyoloji, mühendislik, matematik, hesaplama ve bilimsel yöntemler bu alanda birleşir. Alan, bu çok disiplinli araçları biyolojik ve fizyolojik problemlerin analizine uygular.

### 2.3 Klinik Mühendislik

Klinik mühendislik, mühendislik ve yönetim kavramlarını ve teknolojiyi hastanelerde sağlık hizmetini iyileştirmek için kullanır. Klinik mühendisler cihaz etkinliğinden, elektrik güvenliğinden, tıbbi enstrümantasyondan, sistemlerden ve güç kaynaklarından sorumludur. Çalışmaları ulusal, yerel, çevresel ve hastane düzenlemeleriyle sınırlıdır.

### 2.4 Biyomühendislik

Biyomühendislik temel araştırma odaklı bir etkinliktir ve biyoteknoloji ile genetik mühendisliğiyle yakından ilişkilidir (ekrandan, 00:30:00). Genetik mühendisliği, bitkileri ya da hayvanları iyileştirmek veya yeni mikroorganizmalar geliştirmek için hayvan ya da bitki hücrelerinin değiştirilmesidir. Biyomühendislik temel kavramları ilerletir.

## 3. Biyomühendislik Şemsiyesi

Biyomühendislik birçok alt alanı kapsayan bir şemsiyedir. Slayttaki diyagramda alt alanlar ve örnekleri şöyle gösterildi (ekrandan, 00:35:00):

| Alt alan | Ekrandaki örnekler |
|---|---|
| Biomaterials (biyomalzemeler) | agents, nanoparticles, biocompatible, chemical composites |
| Imaging (görüntüleme) | Ultrasound, CT, X-Ray, MR, Empedans |
| Signal Processing (işaret işleme) | ECG, EEG, EMG, Ultrasound |
| Biomechanic (biyomekanik) | Implants, Artificial organs |
| Micro & nano systems | MEMS, sensors, SoC, Wireless |

Hoca bu alt alanları tek tek açıkladı:

- **Görüntüleme:** Ultrason, BT, X ışını, manyetik rezonans, empedans görüntüleme ve başka modaliteler. Bir doku, organ ya da malzemeden bilgi elde etmek için çeşitli fiziksel ilkelerden yararlanılır.
- **İşaret işleme:** ECG (elektrokardiyografi), EEG (elektroensefalografi) ve EMG (elektromiyografi) gibi fizyolojik işaretlerden işaret işleme yöntemleriyle bilgi çıkarılır. Kas etkinliği EMG ile incelenir. Bu işaretleri almak için sensörler ve ilgili elektronik kullanılır. Ultrason hareket eden dokuları ve kan akışını incelemek için de kullanılır.
- **Mikro ve nano sistemler:** MEMS (mikro-elektromekanik sistemler) mikron ölçeğindeki mekanik sistemlerdir. Sensörler bilgi toplayan ya da işaret kaydeden her türlü cihaz ve dönüştürücüdür. SoC (System on Chip) genellikle özel uygulamalar için tek bir yongada gerçeklenmiş bilgisayardır. Kablosuz (wireless) tıbbi sistemler kablo olmadan çalışan sistemlerdir.
- **Rehabilitasyon ve tanı:** simülasyon, modelleme ve enstrümantasyon.
- **Tespit ve kestirim (detection and estimation):** Hocaya göre bu alan bugün veri bilimine ve yapay zekâya evrilmiştir.
- **Biyoenformatik:** e-sağlık, teletıp, DNA dizi analizi, RNA analizi vb.

Bu derste biyomühendisliğin yalnız biyoenformatik alt alanı ele alınır.

## 4. Giriş: İnternet ve Protein Etkileşim Ağı

Hoca sınıfa iki resim gösterip ne olduklarını sordu (ekrandan, 00:40:00). Soldaki resim internetin bağlantı haritasıdır (Wikipedia "internet" maddesinden); bugün çok daha karmaşıktır. Sağdaki resim insan protein etkileşimlerinin haritasıdır (Wikipedia "Protein-protein interaction" maddesinden). İki resim birbirine çok benzer.

Bir canlı olarak insan, bir dokuyu ya da canlıyı oluşturan çok sayıda molekül ve proteinden oluşur ve bu proteinler birbiriyle etkileşir. Bu benzerlik, biyolojik sistemlerin de karmaşık bilgi ağları olduğunu gösterir. <!-- BELİRSİZ: 00:40:20-00:41:10 arası altyazı Whisper tekrarlarıyla bozuk; hocanın bu benzerlikten çıkardığı sonuç tam okunamıyor. -->

## 5. Biyoenformatik Nedir?

### 5.1 Eş Anlamlı Terimler

Google'da "bioinformatics" araması çok sayıda sonuç verir; hoca slayttaki sayının eski olduğunu, bugün büyük olasılıkla çok daha yüksek olacağını söyledi. Biyoenformatik genellikle **hesaplamalı biyoloji** (computational biology) ile eş anlamlı kullanılır; hesaplamalı biyoloji başlığı altındaki konular hocanın ifadesiyle yaklaşık %90 oranında biyoenformatikle örtüşür. **Hesaplamalı moleküler biyoloji** ve **biyohesaplama** (biocomputing) da aynı kavramları anlatmak için birbirinin yerine kullanılır.

### 5.2 Bilgiye Dayalı Tanım

Biyoenformatik, bilginin biyolojik sistemlerde moleküler düzeyden başlayarak nasıl temsil edildiğini ve iletildiğini inceleyen alandır (ekrandan, 00:45:00). Slayta göre bu tanımıyla biyoenformatik **bilgisayar gerektirmeyen** bir disiplindir: Deney sonuçlarını kaydetmek için mürekkepli kalem ve klasik laboratuvar defterleri de kullanılabilir. Ancak bunu yapmak, bir roman yazarken bilgisayarı ve kelime işlemciyi bırakıp kalem kâğıt kullanmaya benzer.

### 5.3 Hesaplama Araçlarıyla Tanım

Bir başka tanım, biyolojik, tıbbi, davranışsal ya da sağlık verisinin edinilmesi, saklanması, düzenlenmesi, analizi ve görselleştirilmesi için hesaplama araçlarının ve yaklaşımlarının kullanılmasıdır. Hoca bu tanımdaki her adımı bilgisayar mühendisliğiyle ilişkilendirdi:

- **Edinim (acquisition):** verinin elde edilmesi.
- **Saklama (storing):** veri tabanları.
- **Düzenleme (organize):** bir tür işleme.
- **Analiz.**
- **Görselleştirme.**

<!-- BELİRSİZ: 00:43:30-00:45:40 ve 00:46:40-00:47:50 arası altyazı bozuk; tanımın tam kaynağı ve davranışsal/sosyal sistemlerle ilgili cümle okunamıyor. -->

### 5.4 Webopedia ve NHGRI Tanımları

Webopedia'ya göre biyoenformatik, **bilgisayar teknolojisinin biyolojik bilginin yönetimine uygulanmasıdır**; hocaya göre kısa ve uygun bir tanımdır. Daha özel olarak, biyolojik araştırmayı kolaylaştırmak ve hızlandırmak için bilgisayar veri tabanları ve algoritmaları geliştirme bilimidir.

National Human Genome Research Institute (NHGRI) tanımı şöyledir (ekrandan, 00:50:00): "Biyoenformatik, nükleik asit ve protein dizi verisinde bulunan bilginin edinimi (acquisition), saklanması (storage), gösterimi (display) ve analizi (analysis) ile ilgilenen biyoloji dalıdır." Edinim, saklama, gösterim ve analiz yine hesaplama teknolojilerine karşılık gelir.

### 5.5 Altman'ın İki Tanımı

Russ Altman (1998) ile Altman ve Dugan (2003) iki tanım önerir (ekrandan, 00:50:00):

- Birincisi, moleküler biyolojinin merkezi dogmasını izleyen bilgi akışına dayanır.
- İkincisi, bilimsel yöntemlere dayanarak aktarılan bilgi akışına dayanır.

## 6. Merkezi Dogma ve Yaşam Ağacı

### 6.1 Moleküler Biyolojinin ve Genomiğin Merkezi Dogması

Merkezi dogmada bilgi DNA'dan RNA'ya, RNA'dan proteine akar. Genomik açısından aynı akış genom → transkriptom → proteom → hücresel fenotip biçiminde yazılır. Hoca bunun bir bilgi akışı olduğunu vurguladı.

<!-- BELİRSİZ: Merkezi dogma slaytının karesi yok (00:50:00-00:55:00 arası); altyazının bu bölümü (00:49:15-00:51:20) büyük ölçüde bozuk. -->

Hücre düzeyinden organizma düzeyine genişlenince bireyin **genomu** ele alınır: RNA transkriptleri olarak ifade edilen genler ve protein ürünleri dahil genlerin bütünü. Tek bir organizma için biyoenformatik araçları; gelişim süreci boyunca, vücut bölgeleri arasında ve çeşitli fizyolojik ya da patolojik durumlarda ortaya çıkan değişiklikleri betimlemek için kullanılabilir. Hoca derste bu konuya ilerleyen haftalarda döneceklerini söyledi.

### 6.2 Üçüncü Bakış: Yaşam Ağacı

Biyoenformatik alanına üçüncü bir bakış yaşam ağacıyla verilir (ekrandan, 00:55:00):

- Biyoenformatiğin kapsamı yeryüzündeki bütün yaşamı içerir: bakteriler (Bacteria), arkeler (Archaea) ve ökaryotlar (Eukaryotes) olmak üzere üç büyük dal.
- Yaşamın tanımının sınırında duran virüsler bu ağaçta gösterilmez.
- Bütün türler için moleküler dizi verisinin toplanması ve analizi, her organizmayı oluşturan DNA'nın bütününü, yani genomu betimlemeyi sağlar.
- Ayrıca türler arasında ve bir türün bireyleri arasında görülen farklar öğrenilebilir ve yeryüzündeki yaşamın evrim tarihi çıkarılabilir.

Hoca, derste bu işleri yapmak için algoritmik ya da hesaplamalı teknikler öğrenileceğini söyledi.

## 7. Pratik Tanım, In Silico ve Teknikler

### 7.1 Pratik Tanım

Pratik açıdan biyoenformatik, çok büyük miktarda verinin toplanmasını, işlenmesini, analiz edilmesini ve iletilmesini içeren ve uygun olan her yerde bilgisayar kullanan bir bilimdir. Verinin toplanması, işlenmesi, analizi ve iletimi, hocaya göre bilgisayar mühendislerinin ya da bilgisayar bilimcilerinin sorumluluğundadır. Biyoenformatik hesaplamalı biyoloji anlamına geldiği için büyük ölçüde hesaplamaya dayanır.

### 7.2 Disiplinlerarası Tanım ve In Silico

Biyoenformatik, biyolojik veriyi anlamak için yöntemler ve yazılım araçları geliştiren disiplinlerarası bir alandır; biyolojik veriyi analiz etmek ve yorumlamak için bilgisayar bilimini, istatistiği, matematiği ve mühendisliği birleştirir. Biyolojik sorguların matematiksel ve istatistiksel tekniklerle **in silico** analizinde kullanılır.

Hoca sınıfa "in silico" teriminin ne anlama geldiğini sordu. "In silico", bilgisayar sistemlerinde, yani bilgisayarda ya da bilgisayar benzetimiyle yapılan çalışma anlamındadır. <!-- BELİRSİZ: 00:57:46-00:58:30 arası altyazı bozuk; hocanın açıklaması tam okunamıyor. -->

> **Ek bilgi (derste anlatılmadı):** "In silico" terimi, deney tüpünde yapılan "in vitro" ve canlı organizmada yapılan "in vivo" terimlerine benzetilerek türetilmiştir; "silico", bilgisayar yongalarının yapıldığı silisyuma gönderme yapar.

### 7.3 Kullanılan Teknikler

Biyoenformatikte kullanılan teknikler slaytta şöyle sıralandı (ekrandan, 01:00:00):

- Örüntü tanıma (pattern recognition), veri madenciliği, makine öğrenmesi algoritmaları ve görselleştirme.
- Biyolojik veriyi analiz edip anlamlı bilgi üretmek; çizge kuramı, yapay zekâ, esnek hesaplama (soft computing), veri madenciliği, işaret işleme, görüntü işleme ve bilgisayar benzetiminden gelen algoritmaları kullanan yazılımlar yazmayı ve çalıştırmayı gerektirir.

Hoca bu listeyi şöyle yorumladı: Bir biyoenformatik uygulaması geliştirirken ya bir örüntüyü tanımaya ya da veri madenciliği yapmaya çalışırsınız; ileri analiz için makine öğrenmesi algoritmaları uygularsınız ve sonuçları görselleştirmeye çalışırsınız. Kısacası biyoenformatik, her türlü hesaplama tekniğinin ve bilgisayar biliminin biyoloji ya da tıp alanına uygulanmasıdır.

### 7.4 Kuramsal Temeller

Bu algoritmalar da ayrık matematik, kontrol kuramı, sistem kuramı, bilgi kuramı ve istatistik gibi kuramsal temellere dayanır. Biyoenformatik araştırmaları; verinin saklanması (verimli veri tabanı teknikleri), geri getirilmesi (retrieval) ve analizi için yöntem geliştirmeyi içerir. Alanla ilişkili disiplinler arasında enformatik, istatistik, matematik ve kimya sayıldı. <!-- BELİRSİZ: 01:00:24-01:02:20 arası altyazı tekrar ve bozukluk içeriyor. -->

## 8. DNA ve Turing Makinesi

Hoca, moleküler biyolojinin temel sorununu hatırlatmak için Turing makinesini kullandı (ekrandan, 01:05:00). Turing makinesi:

- her hesaplama sistemini taklit edebilir;
- üç temel öğeden oluşur: kontrol birimi, şerit (tape) ve okuma-yazma kafası (read-write head).

Okuma-yazma kafası şerit boyunca hareket eder ve kontrol birimine bilgi gönderip ondan bilgi alır. Slayttaki şerit örneğinde başta üç boş hücre, ardından `A A B A A A A B A A A B B B B` simgeleri vardır.

DNA da bir kod gibidir: Bir şerit gibi okunur, RNA'ya aktarılır (transkripsiyon) ve proteine çevrilir (translasyon). Bu açıdan DNA'dan proteine bilgi akışı, şeritteki simgelerin okunup işlenmesine benzetilir. <!-- BELİRSİZ: 01:03:46-01:06:52 arası altyazı büyük ölçüde bozuk; benzetmenin ayrıntıları karelerden ve kırık cümlelerden kuruldu. -->

## 9. İyi Bir Biyoenformatikçi Olmak

Hoca biyoenformatiği öğrenmek için adımlar sıraladı:

- Biyolojiyi derinlemesine bilmek gerekmez; lisede öğrenilen temel biyoloji kavramlarını hatırlamak yeterlidir.
- İlgi çeken ve üzerinde deney yapılacak bir problem seçmek.
- Biyoenformatik araçlarını bulmak ve öğrenmek.
- Programlama dillerini öğrenmek: Perl, Python, R, Java ya da C gibi. Hoca öğrencilerin zaten birkaç dil bildiğini hatırlattı.
- Kendi probleminiz üzerinde deney yapmak ve farklı programlama tekniklerini denemek.

Başkalarının geliştirdiği hazır araçlar kullanılarak bu alan keşfedilebilir ya da yeni araçlar geliştirilebilir; yani kişi ya **araç kullanıcısı** (tool user) ya da **araç geliştirici** (tool developer) olur.

> **Hocanın vurgusu:** Bilgisayar mühendisleri olarak hedef araç kullanıcısı değil, araç geliştirici olmaktır. Biyologlar ve kimyacılar genellikle araç kullanıcısıdır.

## 10. Uygulama Alanları ve Hesaplamalı Biyolojinin Kapsamı

### 10.1 Uygulama Alanları

Biyoenformatiğin uygulama alanları slaytta şöyle listelendi (ekrandan, 01:10:00): tıp, farmasötik ilaç tasarımı, toksikoloji, moleküler evrim, biyosensörler, biyomalzemeler, biyolojik hesaplama modelleri ve DNA hesaplama. Hoca derste bu alanlardan bazılarının örnek olarak kullanılacağını söyledi.

### 10.2 Hesaplamalı Biyolojinin Kapsamı

Kapsam iç içe kümelerle gösterildi (ekrandan, 01:25:00):

```text
Computational Biology (hesaplamalı biyoloji)
└── Bioinformatics (biyoenformatik)
    ├── Genomics (genomik)
    ├── Proteomics (proteomik)
    │   └── Structural bioinformatics (yapısal biyoenformatik)
    └── Genomics ∩ Proteomics = Functional genomics (fonksiyonel genomik)
```

Hoca bu diyagramın alandaki araştırmanın zorluk düzeyini de gösterdiğini söyledi. Yapısal biyoenformatikte çok araştırma yapılmış ve büyük ilerleme sağlanmıştır; genomik de oldukça ilerlemiştir. Ancak fonksiyonel genomik hâlâ iyi bir araştırma alanıdır, çünkü dersin başında gösterilen protein etkileşimleri gibi pek çok bilinmeyen vardır.

### 10.3 Genomik

Genom, bir organizmada bulunan genetik malzemenin, yani DNA'nın bütünüdür. Hoca bu tanımların sonraki konuları anlamak için çok önemli olduğunu söyledi. Genomik, bir organizmadaki bütün genleri ve bunların birbiriyle ilişkilerini inceleyerek organizmanın büyüme ve gelişmesine ortak etkilerini belirlemeye çalışır. Alan 1990'ların sonunda insan genomunu haritalama yarışıyla dünya çapında ilgi gördü. Ünlü İnsan Genom Projesi Nisan 2003'te tamamlandı ve bir insanın tam genetik planını ilk kez erişilebilir kıldı.

### 10.4 Proteomik

Proteomik, **proteomların** büyük ölçekli incelenmesidir (ekrandan, 01:30:00). Proteom, bir organizmada, sistemde ya da biyolojik bağlamda üretilen proteinlerin bütünüdür. Örneğin bir türün (Homo sapiens) ya da bir organın (karaciğer) proteomundan söz edilebilir.

Proteom sabit değildir; hücreden hücreye farklıdır ve zamanla değişir. Bu yüzden proteomik çalışmaları önemlidir. Proteom bir ölçüde altta yatan transkriptomu yansıtır, ama protein etkinliği ilgili genin ifade düzeyinin yanında başka birçok etkenle de düzenlenir. Yani proteomu yalnız DNA yapısı değil, çevresel etkenler gibi başka etkenler de değiştirir. Proteomik; proteinlerin ne zaman ve nerede ifade edildiğini, protein üretim ve yıkım hızlarını, kararlı durumdaki bolluklarını ve proteinlerin nasıl değiştirildiğini incelemek için kullanılır.

### 10.5 Yapısal Biyoenformatik

Yapısal biyoenformatik, diyagramda gösterildiği gibi biyoenformatiğin bir dalıdır. Makromoleküllerin 3B yapıları hakkında genellemelerle ilgilenir: genel katlanmaların (fold) ve yerel motiflerin karşılaştırılması, moleküler katlanma ilkeleri, evrim, bağlanma etkileşimleri ve yapı-işlev ilişkileri. Hem deneysel olarak çözülmüş yapılardan hem de hesaplamalı modellerden yararlanır.

### 10.6 Fonksiyonel Genomik

Fonksiyonel genomik, proteomik ile genomiğin kesişimidir. Genomik ve transkriptomik projelerin sağladığı büyük veri birikimini kullanarak gen ve protein işlevlerini ve etkileşimlerini betimlemeye çalışan bir moleküler biyoloji alanıdır. DNA dizisi ya da yapılar gibi genomik bilginin statik yönleri yerine; gen transkripsiyonu, translasyon, gen ifadesinin düzenlenmesi ve protein-protein etkileşimleri gibi dinamik yönlere odaklanır. DNA'nın işlevine dair soruları genler, RNA transkriptleri ve protein ürünleri düzeyinde yanıtlamaya çalışır.

## 11. Biyoenformatik Neden Önemli? Veri Büyümesi ve Hastalıklar

Hoca biyoenformatiğin, gelişmiş ülkelerde hâlâ sıcak bir konu olduğunu söyledi. Hesaplamalı biyolojinin rolü, veri tabanlarının büyümesini gösteren bir grafikle anlatıldı (ekrandan, 01:35:00). Slayttaki "GenBank BASEPAIR GROWTH" grafiğinde baz çifti sayısı milyon cinsinden şöyledir:

| Yıl | 82 | 83 | 84 | 85 | 86 | 87 | 88 | 89 | 90 |
|---|---|---|---|---|---|---|---|---|---|
| Milyon baz çifti | 1 | 2 | 3 | 5 | 10 | 16 | 24 | 35 | 49 |

| Yıl | 91 | 92 | 93 | 94 | 95 | 96 | 97 | 98 | 99 |
|---|---|---|---|---|---|---|---|---|---|
| Milyon baz çifti | 72 | 101 | 157 | 217 | 385 | 652 | 1.160 | 2.009 | 3.841 |

Grafikte büyüme üstel niteliktedir. Python ile yapılan kontrole göre ardışık yıllar arasındaki oran 1,38 ile 2,0 arasındadır; 1998'den 1999'a oran yaklaşık 1,91'dir, yani veri son yılda neredeyse iki katına çıkmıştır (ara adım eklendi). Hoca protein yapı veri tabanının (PDB) da benzer biçimde büyüdüğünü belirtti. <!-- BELİRSİZ: PDB büyüme grafiği karede görünmüyor. -->

Genetik çalışmalar insan hastalıklarıyla mücadelede yaygın olarak kullanılır:

- Diyabet gibi genetik ya da kalıtsal hastalıklar,
- Grip, soğuk algınlığı ve hepimizin yaşadığı COVID gibi viral hastalıklar,
- Menenjit ya da streptokok boğaz enfeksiyonu gibi bakteriyel hastalıklar.

Biyoenformatik çalışmaları bu hastalıklarla mücadelede ilerleme sağlamak için çok önemlidir.

## 12. İlaç Geliştirme Yaşam Döngüsü

Biyoenformatiğin büyük rol oynayabileceği bir başka alan ilaç geliştirmedir. Yaşam döngüsü 0-16 yıllık bir zaman ekseni üzerinde gösterildi (ekrandan, 01:40:00):

| Aşama | Ekrandaki açıklama | Anlatılan |
|---|---|---|
| Discovery (keşif) | 2 to 10 Years | Potansiyel aday maddelerin belirlenmesi |
| Preclinical Testing | Lab and Animal Testing | Laboratuvar ve hayvan testleri |
| Phase I | 20-30 Healthy Volunteers used to check for safety and dosage | Güvenlik ve doz; bir-iki yıl sürer |
| Phase II | 100-300 Patient Volunteers used to check for efficacy and side effects | Etkinlik ve yan etkiler |
| Phase III | 1000-5000 Patient Volunteers used to monitor reactions to long-term drug use | Hastaların tepkileri birkaç yıl izlenir |

Faz III başarılı olursa madde aday ilaç olur ve ABD'de FDA, Türkiye'de Sağlık Bakanlığı gibi otoritelerce kullanımı onaylanır. Onaydan sonra da fark edilmemiş yan etkiler ortaya çıkabilir; böyle bir durumda ilaç geri çağrılabilir. Yan etki yoksa ilaç belirli bir hastalığın tedavisinde kullanılmaya devam eder.

> **Ders sonrası not:** Hoca onaylayan kurum için "Federal Drug Agency" dedi; ABD'deki kurumun adı Food and Drug Administration (FDA)'dir.

Hocaya göre bir ilacın piyasaya çıkması kabaca 15 yıl, genel olarak 7-15 yıl sürer. Başlangıçta 5.000-10.000 bileşik taranır, bu sayı 250'ye iner ve Faz I, II ve III'ten sonra yalnız bir ilaç onaylanır. Hedef bu geliştirme süresini olabildiğince kısaltmaktır ve biyoenformatik, geliştirmenin farklı aşamalarında bu süreyi kısaltmak için kullanılır. <!-- BELİRSİZ: 01:44:10-01:44:17 arası altyazıda maliyetle ilgili "600-800 milyon dolar" gibi bir ifade geçiyor ama cümle bozuk; slayt karesi yok. -->

## 13. Killer Application: Kişiselleştirilmiş Tıp

Biyoteknoloji endüstrisinin "killer application" adayı **kişiselleştirilmiş tıptır** (personalized medicine). Hoca şu karşılaştırmayı yaptı: Günümüzde ilaçlar hazır üretilir; örneğin baş ağrısı için herkes raftan aynı ilacı alır. Oysa her bireyin baş ağrısı farklı olabilir ve büyük olasılıkla her biri için uygun ilaç da farklıdır.

Geçmişte ilaç sanayisi yoktu. Hasta hekime gider, hekim hastalığı teşhis eder ve aynı zamanda kimyager gibi davranarak o kişiye özel ilacı hazırlardı. Bu aslında kişiselleştirilmiş tıp kavramıdır ve modern tıp yeniden bu noktaya ulaşmaya çalışmaktadır.

Hedeflenen süreçte hastadan doku örneği ve DNA bilgisi alınır, mevcut bütün verilerle birleştirilir ve çok kısa sürede, en fazla birkaç gün içinde, o hastaya özel bir ilaç sağlanır. Bu bugün mümkün değildir, ama modern tıbbi araştırma bu aşamaya ulaşmayı amaçlar. <!-- BELİRSİZ: "Killer application" slaytının içeriği karede boş görünüyor (01:45:00); 01:46:13-01:46:42 ve 01:47:32 arası altyazı bozuk. -->

## 14. Biyoenformatik Yazılımı: İki Kültür

Biyoenformatik yazılımında iki kültür vardır (ekrandan, 01:50:00): araç kullanıcıları ve araç geliştiriciler.

- Birçok biyoenformatik aracı ve kaynağı internette erişilebilir durumdadır; büyük genom tarayıcıları ve büyük portallar bunlara örnektir: NCBI, Ensembl, UCSC.
- Komut satırı araçlarını kullanabilmek için işletim sistemleri konusunda bir miktar uzmanlık gerekir.
- BioPython gibi hazır kullanılabilir araçlar vardır; Python ya da R doğrudan komut satırında veri analizi için kullanılabilir.

Hoca listelenenlerden çok daha fazla araç olduğunu söyledi ve yeniden vurguladı: Tercih edilen, araç yapıcı (tool maker) olmaktır.

## 15. Öğrenme Kuralları ve Tekrarlanabilir Araştırma

### 15.1 Çevrimiçi Öğrenme Kuralları

Biyoenformatik ve ilgili programlama bu derste öğrenilecek, ama çevrimiçi öğrenmenin de kuralları vardır:

- Plan yapın, seçici olun, öğrenme ortamınızı düzenleyin.
- Okumaları yapın, alıştırmaları yapın, değerlendirmeleri yapın.
- Avantajlardan yararlanın, başkalarına ulaşın, daha iyi bilen arkadaşlarınıza sorun.
- Başarılarınızı belgeleyin, raporlar yazın, deneylerinizi kaydedin; aksi halde öğrendikleriniz zamanla kaybolur.
- Öğrenebilecekleriniz konusunda gerçekçi beklentiler kurun.

Okumak iyidir, ama not alarak okumak daha iyidir; ileride başvurmak için belgelemek ise daha da iyidir.

### 15.2 Tekrarlanabilir Araştırma

Bilim doğası gereği birikimli ve ilerleyicidir (ekrandan, 01:55:00). İster web tabanlı ister komut satırı araçları kullanılsın, araştırma hem araştırmacının kendisi hem de başkaları tarafından tekrarlanabilir biçimde yürütülmelidir. Hoca bunu şöyle açıkladı: Belirli bir veri kümesi için bir algoritma geliştirdiyseniz, başka biri algoritmanızı alıp yeniden denediğinde sizinle tam olarak aynı sonuçları elde edebilmelidir. Dürüst olmak da bunun bir parçasıdır.

Tekrarlanabilirlik için:

- İş akışı iyi belgelenmelidir.
- Veri başkalarına açık olmalıdır; ilerleyen derslerde protein, DNA ve RNA verisi içeren çok sayıda veri tabanı görülecek ve bazıları kullanılacaktır.
- Üst veri (metadata) önemlidir: Bir veri tabanını açıklayan veridir; üst veri olmadan veri tabanı anlaşılamayabilir.
- Kullanılan veri tabanları ve yazılım belgelenmelidir.

> **Hocanın vurgusu:** Bir algoritma geliştirirken yanına açıklama eklemek her zaman iyidir. Kodla birlikte açıklama yazmak biraz zaman alır, ama bir süre sonra insan kendi yazdığı kodu bile anlamakta zorlanabilir. Ödevlerde de sonunda çok iyi raporlar yazmaya çalışın: Sonuçlarınız çok iyi olsa bile anlaşılır ve açık biçimde sunulmazsa emeğiniz takdir edilmez.

## 16. Biyoenformatik Araştırma Alanları

Hoca araştırma alanlarını yeniden sıraladı: genomik, transkriptomik, proteomik, epigenetik, interaktomik, protein analizi ve yapı tahmini, yeni nesil dizileme teknolojisi, karşılaştırmalı dizi analizi, sistem biyolojisi, metin madenciliği ve bilgi çıkarımı. Biyoenformatik araştırmasına girmek isteyen biri büyük olasılıkla bu alanlardan birinde çalışacaktır.

Daha fazlasını öğrenmek için çevrimiçi kaynaklar, kitaplar, bu alana özel dergiler ve konferanslar vardır; çoğu web üzerinden erişilebilir. Programlama ve ilgili konular için de çok sayıda çevrimiçi araç, materyal ve kurs bulunur (ekrandan, 02:00:00). <!-- BELİRSİZ: "Where Can I Learn More?" slaytının içeriği karede boş görünüyor; kaynak listesi okunamıyor. -->

## Örnek Sorular

**Soru 1** (derste sözlü, 00:37:22; ekrandan, 00:40:00): Slayttaki iki resim neyi gösterir?

> **Cevap (derste verildi):** Soldaki resim internetin bağlantı haritası, sağdaki resim insan protein etkileşimlerinin haritasıdır. İkisi de birbirine çok benzeyen karmaşık ağlardır.

**Soru 2** (derste sözlü, 00:57:36): "In silico" ne anlama gelir?

> **Cevap (derste verildi, kısmen okunuyor):** Bilgisayar sistemlerinde, yani bilgisayarda ya da bilgisayar benzetimiyle yapılan analiz anlamına gelir. <!-- BELİRSİZ: Cevabın altyazısı bozuk. -->

## Dersin Toparlaması

Bu ilk derste biyoenformatik, "bio" ile başlayan komşu alanlardan ayrılarak tanımlandı. Biyomühendislik şemsiyesi altındaki alt alanlar gösterildi, ardından biyoenformatiğin bilgi temelli, hesaplama temelli ve pratik tanımları verildi. Merkezi dogma ve yaşam ağacı, alanın bütün canlıların moleküler verisini kapsadığını gösterdi. Hesaplamalı biyolojinin kapsamı genomik, proteomik, fonksiyonel genomik ve yapısal biyoenformatik ile somutlaştırıldı. İlaç geliştirme yaşam döngüsü ve kişiselleştirilmiş tıp, biyoenformatiğin pratik önemine örnek olarak anlatıldı.

Hoca, bilgisayar mühendislerinin araç kullanıcısı değil araç geliştirici olmayı hedeflemesi gerektiğini, çalışmaların tekrarlanabilir ve iyi belgelenmiş olması gerektiğini vurguladı. Bir sonraki derste yine giriş niteliğinde, ama daha teknik temellere geçileceği ve sonraki haftalarda yavaş yavaş biyoenformatiğin kendisine geçileceği belirtildi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
