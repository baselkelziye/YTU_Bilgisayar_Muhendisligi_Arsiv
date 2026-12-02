# Ders 1 Çalışma Özeti

## Genel Konular

- Dersin yaklaşımı ve kaynaklar
  - Ders İngilizce anlatılır; dersin tek bir ders kitabı yoktur, hocanın farklı kaynaklardan yıllar içinde hazırladığı slaytlar kullanılır.
  - Önerilen kitaplar arasında David W. Mount'un "Bioinformatics: Sequence and Genome Analysis" kitabı (ekrandan, 00:20:00), "Biological Sequence Analysis: Probabilistic Models of Proteins and Nucleic Acids", "Algorithms on Strings, Trees and Sequences", Perl tabanlı bir biyoenformatik girişi, "Bioinformatics Computer Skills" ve hesaplamalı biyolojiye giriş kitapları anıldı.
  - Kitapların bir kısmı biyologlar ve genetikçiler, bir kısmı bilgisayarcılar tarafından yazılmıştır; bazıları istatistiksel, bazıları algoritmik yaklaşır.
  - Günümüzde Python yaygındır, ama biyoenformatikte Perl de hâlâ çok kullanılan eski bir dildir.
- "Bio" ile başlayan alanlar ve terim çeşitliliği (ekrandan, 00:25:00)
  - (Bio)medikal mühendisliği, biyomühendislik, klinik mühendislik, tıbbi teknoloji, sağlık teknolojisi, sağlık bilişimi ve biyoenformatik birbirine karışan terimlerdir.
  - Tıp mühendisliği: mühendislik kavramlarını ve teknolojiyi enstrümantasyon, tanı ve tedavi cihazları, yapay organlar ve diğer tıbbi cihazların geliştirilmesinde kullanır; biyoloji ve tıbbın ileri teknolojiden yarar sağlayabilecek alanlarını belirler.
  - Biyomedikal mühendisliği: biyoloji, mühendislik, matematik, hesaplama ve bilim yöntemlerini birleştiren, büyüyen disiplinlerarası bir meslektir; bunları biyolojik ve fizyolojik problemlerin analizine uygular.
  - Klinik mühendislik: mühendislik ve yönetim kavramlarıyla hastanelerde sağlık hizmetini iyileştirir; cihaz etkinliği, elektrik güvenliği, tıbbi enstrümantasyon ve güç kaynaklarından sorumludur, yasal ve hastane düzenlemeleriyle sınırlıdır.
  - Biyomühendislik: biyoteknoloji ve genetik mühendisliğiyle yakından ilişkili, temel araştırma odaklı bir alandır. Genetik mühendisliği, bitki ya da hayvan hücrelerini değiştirerek bitkileri ya da hayvanları iyileştirmek ve yeni mikroorganizmalar geliştirmektir (ekrandan, 00:30:00).
- Biyomühendislik şemsiyesi (ekrandan, 00:35:00)
  - Biyomalzemeler: ajanlar, nanoparçacıklar, biyouyumlu malzemeler, kimyasal kompozitler.
  - Görüntüleme: ultrason, BT/X ışını, MR, empedans görüntüleme.
  - İşaret işleme: ECG (elektrokardiyografi), EEG (elektroensefalografi), EMG (elektromiyografi, kas etkinliği), ultrason (hareket eden doku ve kan akışı).
  - Biyomekanik: implantlar, yapay organlar.
  - Mikro ve nano sistemler: MEMS (mikro-elektromekanik sistemler), sensörler, SoC (tek yonga üzerinde sistem), kablosuz sistemler.
  - Rehabilitasyon ve tanı (simülasyon, modelleme, enstrümantasyon); tespit ve kestirim (bugün veri bilimi ve yapay zekâya evrilmiştir); biyoenformatik (e-sağlık, teletıp, DNA dizi analizi, RNA analizi). Bu derste yalnız biyoenformatik ele alınır.
- Giriş: internet ve protein etkileşim haritası (ekrandan, 00:40:00)
  - İnternetin bağlantı haritası ile insan protein-protein etkileşim haritası birbirine çok benzer; ikisi de karmaşık ağlardır.
- Biyoenformatiğin tanımları
  - Biyoenformatik çoğunlukla hesaplamalı biyoloji (computational biology), hesaplamalı moleküler biyoloji ve biyohesaplama (biocomputing) ile eş anlamlı kullanılır; konuların büyük kısmı örtüşür.
  - Bilginin biyolojik sistemlerde moleküler düzeyden başlayarak nasıl temsil edildiğini ve iletildiğini inceler; bu anlamıyla bilgisayar gerektirmeyen bir disiplindir. Kalem ve defterle de yapılabilir, ama bu bir romanı kelime işlemci yerine kalemle yazmaya benzer (ekrandan, 00:45:00).
  - Hesaplama araçlarıyla biyolojik, tıbbi, davranışsal ya da sağlık verisinin edinilmesi, saklanması, düzenlenmesi, analizi ve görselleştirilmesi; bu adımların her biri bilgisayar mühendisliğinin konusudur.
  - Webopedia: bilgisayar teknolojisinin biyolojik bilginin yönetimine uygulanması.
  - NHGRI: nükleik asit ve protein dizi verisindeki bilginin edinimi, saklanması, gösterimi ve analiziyle ilgilenen biyoloji dalı (ekrandan, 00:50:00).
  - Altman (1998) ve Altman ile Dugan (2003): birinci tanım moleküler biyolojinin merkezi dogmasındaki bilgi akışına, ikincisi bilimsel yöntemlerle aktarılan bilgi akışına dayanır.
- Merkezi dogma
  - DNA → RNA → protein; genomik açısından genom → transkriptom → proteom → hücresel fenotip.
  - Hücreden organizmaya genişleyince bireyin genomu (genler, RNA transkriptleri ve protein ürünleri) incelenir; biyoenformatik araçları gelişim süreci, vücut bölgeleri ve fizyolojik ya da patolojik durumlar boyunca değişimleri betimlemek için kullanılabilir.
- Yaşam ağacı (ekrandan, 00:55:00)
  - Biyoenformatiğin kapsamı yeryüzündeki bütün canlıları, yani bakteriler, arkeler ve ökaryotlar olmak üzere üç büyük dalı içerir; yaşamın sınırında olan virüsler bu ağaçta gösterilmez.
  - Moleküler dizi verisi her organizmanın genomunu betimlemeyi, türler arası ve tür içi farkları öğrenmeyi ve yaşamın evrim tarihini çıkarmayı sağlar.
- Pratik ve disiplinlerarası tanım, teknikler
  - Biyoenformatik çok büyük miktarda verinin toplanması, işlenmesi, analizi ve iletilmesidir; bilgisayar bilimi, istatistik, matematik ve mühendisliği birleştirir.
  - "In silico" analiz: biyolojik sorguların bilgisayarda, matematiksel ve istatistiksel tekniklerle incelenmesi.
  - Kullanılan teknikler: örüntü tanıma, veri madenciliği, makine öğrenmesi algoritmaları ve görselleştirme; algoritmalar çizge kuramı, yapay zekâ, esnek hesaplama, işaret ve görüntü işleme ve bilgisayar benzetiminden gelir (ekrandan, 01:00:00).
  - Kuramsal temeller: ayrık matematik, kontrol kuramı, sistem kuramı, bilgi kuramı, istatistik.
- DNA ve Turing makinesi (ekrandan, 01:05:00)
  - Turing makinesi her hesaplama sistemini taklit edebilir; üç öğesi vardır: kontrol birimi, şerit ve okuma-yazma kafası. Kafa şerit boyunca ilerler ve kontrol birimiyle bilgi alışverişi yapar.
  - DNA'nın kod gibi okunup RNA'ya aktarılması (transkripsiyon) ve proteine çevrilmesi (translasyon) bu yapıya benzetilir.
- İyi bir biyoenformatikçi olmak
  - Lise düzeyinde biyoloji kavramlarını hatırlamak, ilgi çekici bir problem seçmek, biyoenformatik araçlarını tanımak, programlama dillerini (Perl, Python, R, Java, C) öğrenmek ve farklı programlama teknikleriyle deney yapmak.
- Uygulama alanları (ekrandan, 01:10:00)
  - Tıp, farmasötik ilaç tasarımı, toksikoloji, moleküler evrim, biyosensörler, biyomalzemeler, biyolojik hesaplama modelleri, DNA hesaplama.
- Hesaplamalı biyolojinin kapsamı (ekrandan, 01:25:00)
  - Hesaplamalı biyoloji ⊃ biyoenformatik ⊃ genomik ve proteomik; ikisinin kesişimi fonksiyonel genomik, proteomiğin içindeki küçük alan yapısal biyoenformatiktir.
  - Genomik: bir organizmanın tüm genlerini ve aralarındaki ilişkileri, büyüme ve gelişmeye ortak etkilerini inceler. İnsan Genom Projesi Nisan 2003'te tamamlandı.
  - Proteomik: bir organizma, sistem ya da biyolojik bağlamda üretilen proteinlerin bütünü olan proteomun büyük ölçekli incelenmesi; örneğin Homo sapiens'in ya da karaciğerin proteomu (ekrandan, 01:30:00). Proteom sabit değildir, hücreden hücreye ve zamanla değişir; gen ifadesi dışındaki etkenlerle de düzenlenir.
  - Yapısal biyoenformatik: makromoleküllerin 3B yapıları hakkında genellemeler, katlanma ilkeleri, evrim, bağlanma etkileşimleri ve yapı-işlev ilişkileri.
  - Fonksiyonel genomik: genomik ve transkriptomik verilerle gen ve protein işlevlerini ve etkileşimlerini betimler; DNA dizisi gibi statik yönler yerine transkripsiyon, translasyon, gen ifadesinin düzenlenmesi ve protein-protein etkileşimi gibi dinamik yönlere odaklanır.
- Hesaplamalı biyolojinin rolü (ekrandan, 01:35:00)
  - GenBank baz çifti sayısı 1982'de yaklaşık 1 milyondan 1999'da 3.841 milyona çıkmıştır; veri üstel olarak büyür.
  - Genetik çalışmalar diyabet gibi genetik ya da kalıtsal hastalıklar, grip, soğuk algınlığı ve COVID gibi viral hastalıklar, menenjit gibi bakteriyel hastalıklarla mücadelede kullanılır.
- İlaç geliştirme yaşam döngüsü (ekrandan, 01:40:00)
  - Keşif (2-10 yıl), klinik öncesi test (laboratuvar ve hayvan testleri), Faz I (güvenlik ve doz için 20-30 sağlıklı gönüllü), Faz II (etkinlik ve yan etki için 100-300 hasta gönüllü), Faz III (uzun süreli kullanımda tepkileri izlemek için 1000-5000 hasta gönüllü), sonra otorite onayı.
  - Toplam süre 7-15 yıldır; başta 5.000-10.000 bileşik taranır, yaklaşık 250'ye iner ve sonunda tek ilaç onaylanır. Biyoenformatiğin amacı bu süreyi kısaltmaktır.
- "Killer application": kişiselleştirilmiş tıp
  - Hazır ilaçlar herkese aynı verilir, oysa her bireyin hastalığı farklıdır. Eskiden hekim aynı zamanda ilacı da hazırlardı; bu bir tür kişiselleştirilmiş tıptı.
  - Hedef: hastanın doku örneği ve DNA bilgisi mevcut verilerle birleştirilerek kısa sürede (birkaç gün içinde) kişiye özel ilaç sağlamak. Bu bugün mümkün değildir, ama araştırmanın hedefidir.
- Biyoenformatik yazılımı: iki kültür (ekrandan, 01:50:00)
  - Araç kullanıcıları (web tabanlı araçlar ve büyük portallar: NCBI, Ensembl, UCSC) ve araç geliştiriciler (komut satırı, işletim sistemi bilgisi gerektirir; BioPython gibi hazır kütüphaneler).
- Çevrimiçi öğrenme ve tekrarlanabilir araştırma (ekrandan, 01:55:00)
  - Plan yap, seçici ol, öğrenme ortamını düzenle, okumaları ve alıştırmaları yap, başkalarına danış, öğrendiklerini belgele; okumak iyidir, not alarak okumak daha iyidir.
  - Bilim birikimli ve ilerleyicidir; web tabanlı ya da komut satırı araçları kullanılsın, araştırma hem araştırmacının kendisi hem de başkaları tarafından tekrarlanabilir olmalıdır.
  - İş akışı, kullanılan veri tabanları ve yazılım belgelenmeli; veri başkalarına açık olmalı; üst veri (metadata) önemlidir.
- Biyoenformatik araştırma alanları
  - Genomik, transkriptomik, proteomik, epigenetik, interaktomik, protein analizi ve yapı tahmini, yeni nesil dizileme, karşılaştırmalı dizi analizi, sistem biyolojisi, metin madenciliği ve bilgi çıkarımı.

## Hocanın Özellikle Vurguladığı Kısımlar

- Araç kullanıcısı değil araç geliştirici olmak
  - Biyologlar ve kimyacılar çoğunlukla hazır araçları kullanır; bilgisayar mühendislerinin hedefi araç geliştirici (tool maker) olmaktır.
- Biyoenformatik disiplinlerarasıdır
  - Biyoloji, mühendislik, matematik, istatistik ve bilgisayar bilimi bir aradadır; verinin edinimi, saklanması (veri tabanları), işlenmesi, analizi ve görselleştirilmesi doğrudan bilgisayar mühendisliğinin konusudur.
- Tanımları bilmek
  - Genom, proteom, genomik, proteomik, fonksiyonel genomik gibi terimlerin tanımları sonraki konuları anlamak için önemlidir.
- Tekrarlanabilirlik ve belgeleme
  - Bir algoritmayı başka biri aynı veriyle çalıştırdığında aynı sonucu almalıdır. Kodun yanına açıklama yazmak zaman alır, ama sonradan kişinin kendi kodunu anlamasını kolaylaştırır.
  - İyi sonuçlar anlaşılır ve açık bir raporla sunulmazsa emeğin değeri anlaşılmaz.
- Fonksiyonel genomik hâlâ açık bir araştırma alanıdır
  - Genomik ve proteomikte çok ilerleme sağlanmıştır, ama protein etkileşimleri gibi bilinmeyenler nedeniyle fonksiyonel genomik iyi bir araştırma alanıdır.

## Kısa Tekrar Notları

- Biyoenformatik ≈ hesaplamalı biyoloji ≈ hesaplamalı moleküler biyoloji ≈ biyohesaplama.
- Merkezi dogma: DNA → RNA → protein; genom → transkriptom → proteom → hücresel fenotip.
- Yaşam ağacının üç dalı: bakteriler, arkeler, ökaryotlar; virüsler ağaçta yoktur.
- Teknikler: örüntü tanıma, veri madenciliği, makine öğrenmesi, görselleştirme.
- "In silico": bilgisayarda, benzetimle yapılan analiz.
- Turing makinesi: kontrol birimi, şerit, okuma-yazma kafası.
- Kapsam: hesaplamalı biyoloji ⊃ biyoenformatik ⊃ genomik, proteomik; kesişim fonksiyonel genomik; proteomik içinde yapısal biyoenformatik.
- İnsan Genom Projesi: Nisan 2003.
- İlaç geliştirme: keşif (2-10 yıl) → klinik öncesi → Faz I (20-30 sağlıklı) → Faz II (100-300 hasta) → Faz III (1000-5000 hasta) → onay; 7-15 yıl, binlerce bileşikten tek ilaç.
- Kişiselleştirilmiş tıp biyoteknolojinin "killer application" adayıdır.
- Büyük portallar: NCBI, Ensembl, UCSC.

## Detaylı Açıklamalar

- Biyoenformatiği konumlandırmak
  - "Bio" ile başlayan pek çok alan vardır ve hepsi bir biyolojik varlık ya da canlı mekanizmasıyla ilgilidir. Biyomühendislik şemsiyesinin altında biyomalzemeler, görüntüleme, işaret işleme, biyomekanik, mikro-nano sistemler, rehabilitasyon ve tanı, tespit ve kestirim ile biyoenformatik yer alır. Ders bu alanlardan yalnız biyoenformatiğe odaklanır. İnternet ile protein etkileşim haritalarının benzerliği, biyolojik sistemlerin de karmaşık bilgi ağları olduğunu ve bilgisayar bilimindeki ağ ve çizge yöntemlerinin burada da kullanılabileceğini gösterir.
- Bilgi bakış açısı
  - Biyoenformatiğin en temel tanımı bilgisayardan bağımsızdır: bilginin canlıda nasıl temsil edildiği ve aktarıldığı. Ancak veri miktarı o kadar büyüktür ki (GenBank grafiğinde 1990'ların sonundaki hızlı artış) bilgisayarsız çalışmak pratik değildir. Bu yüzden verinin toplanması, saklanması, işlenmesi, iletilmesi ve görselleştirilmesi bilgisayar mühendislerinin sorumluluk alanına girer.
- DNA'nın bir program gibi düşünülmesi
  - Turing makinesi benzetmesinde şerit üzerindeki simgeler okunur ve kontrol birimine iletilir. DNA da bir kod gibi okunur, RNA'ya kopyalanır ve proteine çevrilir. Bu benzetme, biyolojik bilgi akışını hesaplama kavramlarıyla düşünmeyi kolaylaştırır.
- Uygulamalar ve kişiselleştirilmiş tıp
  - Bir ilacın keşiften onaya ulaşması 7-15 yıl sürer ve binlerce aday bileşikten yalnız biri onaylanır. Biyoenformatik, aday tarama gibi aşamalarda bu süreyi kısaltmak için kullanılır. Nihai hedef, hastanın doku ve DNA verisini mevcut verilerle birleştirip birkaç gün içinde kişiye özel ilaç üretebilmektir.
- Araştırma alışkanlıkları
  - Biyoenformatik çalışmalarında sonuçların tekrarlanabilir olması, veri tabanlarının, yazılımın ve iş akışının belgelenmesi ve verinin üst verisiyle birlikte paylaşılması gerekir. Hoca özellikle ödev raporlarının açık ve anlaşılır yazılmasının, kodun açıklamalarla birlikte tutulmasının önemini vurguladı.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
