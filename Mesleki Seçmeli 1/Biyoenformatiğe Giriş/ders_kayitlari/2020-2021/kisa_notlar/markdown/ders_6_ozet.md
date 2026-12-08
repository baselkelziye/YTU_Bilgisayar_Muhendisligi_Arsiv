# Ders 6 Çalışma Özeti: İkili Dizi Hizalama, Nokta Grafikleri (Dot Plot) ve Kaba Kuvvet Yöntemi

## Genel Konular

- İkili dizi hizalama (pairwise sequence alignment)
  - Biyoinformatiğin en temel işlemidir: iki dizi, en yüksek özdeşliği verecek biçimde alt alta dizilir; amaç benzerlik derecesini ve homoloji olasılığını değerlendirmektir (ekrandan, 00:10:00).
  - İki protein ya da genin yapısal veya işlevsel olarak ilişkili olup olmadığına karar vermek, proteinlerde ortak alan (domain) ve motifleri bulmak ve genom analizi için kullanılır. BLAST aramalarının temelidir.
  - Hesaplama açısından dizi, bir karakter dizisidir (string).
- Protein dizisi ile DNA dizisinin karşılaştırılması
  - Protein dizileri çoğu zaman daha bilgilendiricidir: 20 harflik alfabe vardır, birçok amino asit benzer biyofiziksel özellik taşır, kodonlar dejeneredir (üçüncü konumdaki değişiklik çoğu zaman amino asidi değiştirmez).
  - Amino asit benzerliği puanlanabilir (mutasyon sayısı, kimyasal benzerlik, PAM matrisi); protein veri bankaları DNA veri bankalarından küçüktür, bu yüzden rastgele eşleşme azdır (ekrandan, 00:20:00).
  - DNA dizileri ise bir DNA dizisinin kimliğini doğrulamada, polimorfizm aramada, klonlanmış cDNA parçasının kimliğini incelemede ve düzenleyici bölgeleri karşılaştırmada daha uygundur.
- Homoloji, benzerlik ve ilgili terimler
  - Benzerlik gözlenen bir durumdur; homoloji ortak atadan gelmeyi ifade eder. Sık yapılan hata benzerliği homoloji ile karıştırmaktır.
  - Ortologlar: farklı türlerde, türleşme olayıyla ortaya çıkmış benzer diziler (işlev genelde korunur). Paraloglar: aynı organizmada gen duplikasyonuyla ortaya çıkmış benzer diziler (gen ailesi). Ksenologlar: yatay gen aktarımıyla (simbiyoz, virüs vb.) ortaya çıkmış benzer diziler.
  - Korunmuş (conserved) bölge: atadan türeyen dizilerde aynı kalmış ya da fizikokimyasal özelliği korunmuş konumlar.
- Hizalama, puanlama ve uzaklık
  - İki dizi her zaman hizalanabilir; birçok olası hizalama vardır, bu yüzden hizalamalar bir ölçüyle puanlanmalıdır. Aynı puana sahip birden çok hizalama çıkabilir; puanlama şeması değişirse sıralama da değişebilir.
  - Hamming uzaklığı: iki sözcüğün farklı olduğu en az harf sayısı, yani uyumsuzlukların toplamı. pear ile tear arasında Hamming uzaklığı 1'dir (ekrandan, 00:25:00).
  - Boşluk (gap, `-`): farklı uzunluktaki ya da araya ekleme/silme olmuş dizileri hizalamak için kullanılır. Örnek: ALIGNMENT ile -LIGAMENT (ekrandan, 00:30:00).
  - Hizalamada dört durum vardır: eşleşme, uyumsuzluk (yer değiştirme/mutasyon), birinci dizide boşluk (silme), ikinci dizide boşluk (ekleme).
- Hizalama yöntemleri (ekrandan, 01:10:00)
  - Görsel (nokta grafiği / dot plot), kaba kuvvet (brute force), dinamik programlama, kelime tabanlı (k-tuple) yöntemler.
- Merkezi dogma örnekleri
  - DNA'yı tamamlayıcısına çevirip T'leri U yaparak RNA elde etme, RNA'yı kodonlara bölme ve genetik kod tablosuyla amino asit dizisine çevirme.
  - Diziyi bir harf sola döndürmenin sonucu tamamen değiştirmesi: çerçeve kayması (frameshift).
  - Ters işlem: bir amino asit dizisini üretebilecek bütün kodon/DNA dizilerini bulma.
- Mutasyon türleri
  - Etkisine göre: sessiz, yararlı (ör. sebzelerde raf ömrü ve dayanıklılık için yapılan genetik değişiklikler), zararlı/öldürücü (ör. kanser).
  - Dizideki karşılığına göre: ekleme, silme, yer değiştirme, çerçeve kayması.
- Nokta grafiği (dot plot)
  - 1970'te Gibbs ve McIntyre tarafından önerilmiştir; iki dizinin hizalanmasının grafik gösterimidir.
  - Bir dizi satırlara, diğeri sütunlara yazılır; eşleşen hücreye nokta konur. Köşegen çizgiler benzer bölgeleri, ters köşegenler ters tekrarları gösterir.
  - Ekleme/silme (indel), ters tekrar, tandem tekrar, inversiyon, kromozom benzerliği, tekrarlanan protein alanları, düşük karmaşıklıklı bölgeler ve parça dizilerin birleştirilmesi (joining) nokta grafiğinden okunabilir.
  - Gürültü, kayan pencere ve eşik (stringency) ile süzülür.
- Bileşimsel karmaşıklık (compositional complexity)
  - Tekrarlı diziler basit, tekrarsız diziler karmaşık, rastgele diziler en karmaşık sayılır. Değer hem alfabeye hem harf sıklıklarına bağlıdır.
- Kaba kuvvet ve dinamik programlamaya giriş
  - Kaba kuvvet bütün olasılıkları dener; her zaman en iyi hizalamayı verir ama çok pahalıdır.
  - Dinamik programlama problemi alt problemlere bölüp sonuçları bir matriste saklar; verilen puanlama şeması için en iyi hizalamayı garanti eder.

## Hocanın Özellikle Vurguladığı Kısımlar

- Benzerlik homoloji değildir
  - Benzerlik ölçülür; homoloji ortak ata iddiasıdır. İki kavram karıştırılmamalıdır.
- Ölçü olmadan "hangi hizalama daha iyi" sorusu cevaplanamaz
  - Göze daha iyi görünen hizalama yanıltıcı olabilir; karar sayısal bir puanlama şemasıyla verilir. Puanlama şeması değişirse en iyi hizalama da değişebilir.
- Dizi verisi kategoriktir
  - DNA ve amino asit dizileri sayısal değil kategorik veridir. Bu dersteki yöntemler karakter dizileri üzerinde çalışır; dizilerin sayısal dizilere çevrilmesi ders kapsamı dışında tutuldu.
- Nokta grafiği öznel bir yöntemdir
  - Benzerliğin derecesini sayısal olarak vermez; en iyi hizalama yalnız kısa dizilerde nokta grafiğinden çıkarılabilir.
- Dinamik programlamanın nesnelliği puanlama şemasına bağlıdır
  - Dinamik programlama en iyi hizalamayı garanti eder, ama bu "en iyi" kullanılan puanlama şemasına göredir.

## Kısa Tekrar Notları

- İkili hizalama: iki diziyi en yüksek özdeşlikle hizalayıp benzerliği ve homoloji olasılığını değerlendirme.
- Protein dizisi: 20 harf, dejenere kodonlar, daha az rastgele eşleşme; DNA dizisi: polimorfizm, düzenleyici bölge, kimlik doğrulama.
- Ortolog = türleşme; paralog = gen duplikasyonu; ksenolog = yatay gen aktarımı.
- Hamming uzaklığı = uyumsuzluk sayısı (pear/tear: 1).
- Boşluk `-` ile gösterilir; birinci dizideki boşluk silme, ikinci dizideki boşluk ekleme olarak yorumlanır.
- Basit puanlama örneği (eşleşme +2, uyumsuzluk -1, boşluk -2): ACGGACT/ATCGGATCT için birinci hizalama 1, ikinci hizalama 7 puan; ikincisi daha iyidir.
- Merkezi dogma örneği: TCATAATACGTTTTGTATTCGCCAGCGCTTCGGTGT → SIMQNISGREAT; bir harf sola döndürülünce VLCKT STOP AVAKPQ (çerçeve kayması).
- DIK amino asit dizisini 2 × 3 × 2 = 12 farklı kodon dizisi üretebilir.
- Nokta grafiği: tam köşegen çizgi = özdeş diziler (kendisiyle karşılaştırma); kırık çizgi = indel; ters köşegen = ters dizi/ters tekrar; paralel kısa çizgiler = tekrarlar.
- Gürültü süzme: pencere boyu ve eşik; tipik DNA değeri pencere 15, eşik 10.
- Bileşimsel karmaşıklık: $K = \frac{1}{L}\log_N\frac{L!}{\prod_i n_i!}$; DNA için $N=4$, protein için $N=20$, Türkçe ad için $N=29$.
- Kaba kuvvet: $2^{m+n} \cdot 2^{m+n} = 4^{m+n}$ karşılaştırma; pratikte uygulanamaz.
- Dinamik programlama: alt problemler (önek hizalamaları) bir kez çözülüp matriste saklanır.

## Detaylı Açıklamalar

- **İkili hizalamanın amacı.** İkili hizalama iki DNA ya da protein dizisini karakter karakter karşı karşıya getirir. Benzer biyolojik diziler genelde ilişkilidir; hizalamadan yapısal, işlevsel ve evrimsel bilgi çıkarılabilir. Benzer diziler büyük olasılıkla benzer işleve sahiptir. Diziler arasındaki farklar çoğu zaman benzer kimyasal özellikli amino asit ya da nükleotit yer değiştirmelerinden kaynaklanır. Dizi homolojisi evrimsel akrabalığı gösteren genel terimdir; korunma (conservation) ise bir konumdaki değişikliğin özgün kalıntının fizikokimyasal özelliklerini korumasıdır.
- **Neden protein dizisi?** Hoca, protein dizilerinin DNA dizilerinden daha bilgilendirici olabileceğini (ama her zaman değil) anlattı. Proteinlerde 20 harf vardır, DNA'da 4. Kodonlar dejenere olduğu için DNA'daki bazı değişiklikler proteine yansımaz. Örnek olarak insan beta-globin DNA'sıyla yapılan aramanın eşleşme bulamayabileceği, protein diziyle yapılan aramanın ise birçok eşleşme verebileceği söylendi. Protein veri bankaları daha küçük olduğundan rastgele eşleşme de daha azdır.
- **Ortolog, paralog, ksenolog.** Miyoglobin proteinlerinin farklı türlerdeki karşılıkları ortologlara örnektir. İnsan globinlerinde beta-globin ve alfa-globin grupları gibi bir gen ailesinin üyeleri paraloglara örnektir. Ortolog ve paraloglar tek bir soy ağacında birlikte gösterilebilir. Bu ağaçların nasıl çıkarılacağı sonraki derslere bırakıldı.
- **Boşluk ve evrim.** Ata dizi ABCD olsun. Bir dalda B → C mutasyonuyla ACCD, diğer dalda C silinerek ABD oluşur. ACCD ile ABD hizalanırken uzunlukları eşitlemek için boşluk kullanılır; ACCD/AB-D ve ACCD/A-BD iki geçerli hizalamadır (ekrandan, 00:35:00). Basit sayımla ikisi aynı puanı alabilir. Amino asitlerin birbirine dönüşme olasılıklarından istatistikle türetilmiş puan matrisleri kullanılırsa farklı puan alabilirler.
- **Hangi hizalama daha iyi?** ACGGACT ve ATCGGATCT dizileri için iki geçerli hizalama verildi (ekrandan, 00:40:00). Eşleşme +2, uyumsuzluk -1, boşluk -2 ile birinci hizalama 5 eşleşme, 1 uyumsuzluk, 4 boşlukla $10 - 1 - 8 = 1$; ikinci hizalama 6 eşleşme, 1 uyumsuzluk, 2 boşlukla $12 - 1 - 4 = 7$ puan alır. Bu ölçüye göre ikinci hizalama daha iyidir. Hoca puanları sesli toplarken bir kez yanıldığını söyleyip düzeltti; sonuç 1 ve 7'dir.
- **Merkezi dogma örneği.** DNA dizisi TCATAATACGTTTTGTATTCGCCAGCGCTTCGGTGT (ekrandan, 01:15:00) önce tamamlayıcısına çevrilir (A↔T, G↔C), sonra T'ler U yapılır: AGUAUUAUGCAAAACAUAAGCGGUCGCGAAGCCACA. Kodonlara bölünüp genetik kod tablosuna bakılınca AGU → Ser (S), AUU → Ile (I) diye devam eder ve SIMQNISGREAT dizisi çıkar. Bu dizi, örneğin alındığı kitabın yazarının adını içeren bir cümledir; gerçek bir protein değildir. Dizi bir harf sola döndürülünce kodonlar GUA UUA UGC AAA ACA UAA GCG GUC GCG AAG CCA CAA olur ve VLCKT STOP, ardından AVAKPQ çıkar (ekrandan, 01:25:00). Tek harflik kayma bütün okuma çerçevesini değiştirir; buna çerçeve kayması denir. Bu modeli (DNA'dan amino asit dizisine çeviri) Perl ya da Python ile programlamak ödev olarak verildi.
- **Dejenere genetik kod.** Dört bazla 64 üçlü kodon vardır ama yalnız 20 amino asit kodlanır. Bu yüzden iki, üç ya da dört farklı kodon aynı amino asidi verebilir (ekrandan, 01:20:00). Ters örnekte D (GAU, GAC), I (AUU, AUC, AUA) ve K (AAA, AAG) için $2 \cdot 3 \cdot 2 = 12$ olası dizi çıkar.
- **Nokta grafiği.** Bir dizi matrisin satırına, diğeri sütununa yazılır, her hücrede iki karakter karşılaştırılır ve eşleşen hücreye nokta (ya da renk) konur. Kendisiyle karşılaştırılan bir dizide sol üst köşeden sağ alt köşeye kesintisiz bir çizgi görülür; çevresindeki dağınık noktalar rastgele eşleşmelerdir ve gürültü sayılır. Yöntem biyoinformatik dışında da kullanılır: iki kitabı karşılaştırıp kopya aramak ya da yaklaşık iki milyon satırlık bir C yazılım modülünün kendisiyle karşılaştırılmasıyla tekrarlanan kod bloklarını görmek gibi.
- **Nokta grafiğinden okunan bilgiler.** Kırık köşegenler ekleme/silmeyi, ters yöndeki köşegenler ters dizileri ve ters tekrarları, ana köşegene paralel kısa çizgiler tekrarları gösterir. Tandem tekrar, bir örüntünün iki ya da daha fazla bitişik yaklaşık kopyasıdır. İnversiyonda dizinin bir bölümü ters dönmüştür. Ayrı ayrı okunmuş DNA parçalarının aynı diziye ait olduğu ve birleştirilmesi gerektiği de nokta grafiğinden anlaşılabilir. Örnek olarak insan 5. kromozomunun iki ayrı birleştirmesinin karşılaştırılması, 5. kromozomun kendisiyle karşılaştırılması (tekrarlı bölgeler) ve Y kromozomunun kendisiyle karşılaştırılması (ters tekrarlar) gösterildi.
- **Gürültü süzme.** DNA'da rastgele eşleşme olasılığı 1/4, proteinde 1/20'dir. Gürültüyü azaltmak için hareketli ortalama süzgecine benzeyen kayan pencere kullanılır: pencere içindeki eşleşen karakter sayısı eşiği (stringency) geçerse pencerenin ortasındaki hücreye nokta konur. DNA için daha büyük pencere kullanılır; tipik değer pencere 15, eşik 10'dur (15 karakterin en az 10'u eşleşmeli). 15'te 15 en katı durumdur. Hoca küçük bir el çizimiyle pencere 3, eşik 2 örneğini gösterdi.
- **Bileşimsel karmaşıklık.** Formülde $L$ dizi uzunluğu, $N$ alfabe büyüklüğü, $n_i$ her harfin sayısıdır. 15 uzunluklu bir amino asit dizisinde sıklıklar 4, 2, 2, 1, 1, 1, 4 ise $\frac{15!}{4!\,2!\,2!\,1!\,1!\,1!\,4!} = 567\,567\,000$ ve $K = \frac{1}{15}\log_{20}(567\,567\,000) \approx 0{,}449$ olur. İkinci dizi için 0,34 bulundu; ikinci dizi daha az karmaşıktır. Shannon entropisi de karmaşıklık ölçüsü olarak kullanılabilir. <!-- BELİRSİZ: örnek dizilerin harfleri ve formülün slayttaki biçimi karede görülmedi; formül derste verilen tanım ve 0,449 sonucuyla doğrulandı. -->
- **Nokta grafiğiyle global hizalama.** Satırda DILVDEQ, sütunda IVQDEQ dizileri için nokta grafiği çizildi; önce belirgin DEQ köşegeni hizalanır, sonra köşegen dışına çıkılan yerlere boşluk konur. Elde edilen hizalamanın en iyi olup olmadığı nokta grafiğinden bilinemez, çünkü sayısal puan yoktur. <!-- BELİRSİZ: bu bölümün slaytları karelerde yok; diziler altyazıdaki hücre hücre okumadan çıkarıldı. -->
- **Kaba kuvvet.** Uzunlukları $m$ ve $n$ olan iki dizi, boşluklarla $m+n$ uzunluğuna genişletilir. Hoca her dizi için $2^{m+n}$ alt dizi, toplam $2^{m+n}\cdot 2^{m+n} = 4^{m+n}$ karşılaştırma olduğunu söyledi; uzunluk 1000 olunca bu $4^{2000}$ eder. Örnekte iki kısa protein dizisi birbirinin üzerinde kaydırılıp eşleşme ve uyumsuzluklar BLOSUM62 matrisiyle, sarkan uçlardaki boşluklar -1 ile puanlandı; en yüksek puanlı kaydırma en iyi hizalama kabul edildi. BLOSUM62'den okunan örnek değerler: C-C 9, C-S -1, S-S 4, T-S 1, K-D -1. <!-- BELİRSİZ: örnek diziler ve kaydırma puanları karede görülmedi; altyazıda bozuk. -->
- **Dinamik programlama.** Böl ve yönet yaklaşımıyla problem bağımsız alt problemlere bölünür. Dizi hizalamada alt problem, iki dizinin öneklerinin hizalanmasıdır. Her alt problem bir kez çözülüp matriste saklanır; en iyi puan, o noktaya kadar bulunan en iyi hizalamalar üzerine kurulur. Hoca anlattığı biçimde hizalama dizilerin sonundan (matrisin sağ alt köşesinden) başlar. Puanlama için basit şemalar (eşleşme +2, uyumsuzluk -1, boşluk cezası -2 gibi) ya da yer değiştirme matrisleri kullanılabilir. Ayrıntılı anlatım sonraki derse bırakıldı.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
