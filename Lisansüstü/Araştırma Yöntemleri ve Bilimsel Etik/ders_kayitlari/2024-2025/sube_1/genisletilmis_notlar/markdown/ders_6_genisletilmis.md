# Ders 6 Genişletilmiş Notu: Makale Örnekleri, Atıf Kuralları, Tablo ve Grafik Kullanımı

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Örnek Bir Araştırma Makalesinin İncelenmesi
- 2. Survey ve Review Makaleleri
- 3. Hakem Süreci, Ret Nedenleri ve Gönderim Etiği
- 4. Atıf Kuralları
- 5. Tabloların Kullanımı
- 6. Tablo mu, Grafik mi?
- 7. Grafik Hazırlama İlkeleri
- 8. Gerçek Bir Hakem Değerlendirmesi Örneği
- Örnek Sorular
- Dersin Toparlaması

## 1. Örnek Bir Araştırma Makalesinin İncelenmesi

Ders, önceki derste anlatılan makale yazımı konusunun bir örnek üzerinden tekrarıyla başladı. Hoca, bilgisayar mühendisliği alanında yakın zamanda yayımlanmış birkaç çalışma bulduğunu söyledi. İlk incelenen, IEEE Transactions on Pattern Analysis and Machine Intelligence dergisinde yayımlanmış "Artificial Intelligence and Machine Learning Tools for Improving Early Warning Systems of Volcanic Eruptions: The Case of Stromboli" başlıklı bir araştırma makalesiydi (ekrandan, 00:05:00). Çalışma, volkanik patlamalar için yapay zekâ ve makine öğrenmesi araçlarıyla bir erken uyarı sistemi öneriyordu. Hoca bu dergiyi alanın en iyi dergilerinden biri olarak tanıttı.

### 1.1 Derginin eklediği kısımlar ve başlık

Sayfanın en üstündeki dergi adı, cilt, sayı, yayın tarihi ve sayfa numarası gibi bilgiler yazar tarafından yazılmaz; bunları dergi ekler. Derginin kendi LaTeX şablonu vardır; yazar yalnız içeriği yazar, biçim şablon tarafından uygun hale getirilir. Sayfanın altındaki telif satırı da derginin eklediği bir bilgidir. PDF'i indirirken oluşan indirme tarihi satırı ise makaleyle değil, indirme işlemiyle ilgilidir.

### 1.2 Yazarlar ve yazar kimlik sistemleri

Başlığın altında yazarlar sıralanır. Birinci yazar, çalışmaya en çok katkıyı vermiş olan baş yazardır; ardından diğer yazarlar gelir. Her yazarın adının yanında bir kimlik simgesi vardı.

Hoca bu simgenin nedenini şöyle açıkladı: aynı ad ve soyadı taşıyan birden fazla araştırmacı olabilir. Yayınların doğru kişiye ait olduğunu ayırt etmek için zaman içinde farklı kimlik sistemleri geliştirildi; bir kısmı benimsendi, bir kısmı terk edildi. Son yıllarda yaygınlaşan ORCID gibi araştırmacı kimlikleri sayesinde, adınız ve soyadınız başkasıyla aynı olsa bile yayının size ait olduğu kanıtlanabilir.

Bir araştırmacı zaman içinde farklı üniversitelerde, farklı kurumlarda ve hatta farklı ülkelerde çalışabilir. Eskiden başlığın altına ülke, üniversite, adres ve e-posta bilgileri yazılırdı. Kimlik sistemleri bu bilgileri araştırmacı profilinde sakladığı için artık bu satırlara o kadar ihtiyaç kalmamıştır.

> **Ek bilgi (derste anlatılmadı):** ORCID (Open Researcher and Contributor ID), araştırmacılara verilen 16 haneli kalıcı bir tanımlayıcıdır. Altyazıda "Org ID" ve "Researcher ID" diye geçen sistemlerden ilki büyük olasılıkla ORCID'dir; Researcher ID ise Web of Science'ın ayrı bir araştırmacı kimlik sistemidir.

### 1.3 Özet (abstract) ne zaman ve nasıl yazılır?

Hoca öğrencilere, bir makale yazarken özeti önce mi sonra mı yazmanın mantıklı olduğunu sordu. Cevabı, özetin en son yazılması gerektiğiydi. Çalışmaya başlanır, girişte literatür analizi yazılır, ardından yöntem, sonuçlar ve tartışma gelir. Özet ise bu bölümlerin tamamının bir kez daha özetidir: çalışmanın ne hakkında olduğunu anlatır.

Deneysel çalışmalar problem ve yöntem belirlendikten sonra yapılır. Makale yazımı ile çalışma paralel yürür; deneyler biter, sonuçlar yazılır, son düzenlemeler yapılır. Özet önce yazılırsa içerik değiştikçe özetin de tekrar tekrar değiştirilmesi gerekebilir. Bu yüzden mümkün olduğunca en son yazılmalıdır.

> **Hocanın vurgusu:** Özet en son yazılır; önce yazılırsa içerik değiştikçe yeniden yazılması gerekir.

Özetin yapısı için hoca bir kum saati metaforu kullandı:

- Problem önce en genelden tanımlanır. Örnekte özet, patlayıcı volkanik püskürmelerin aniden ve açık bir öncü belirti olmadan gerçekleşebileceğini söyleyerek başlıyordu (ekrandan, 00:05:00). Bu, konunun (topic) ve konuya özgü "kontrol eden fikrin" (controlling idea) verildiği kısımdır.
- Yer varsa konunun önemi anlatılır; örnekte son yıllarda erken uyarı sistemleri geliştirmek için büyük çaba harcandığı söyleniyordu. Böylece konu genelden özele indirgenir.
- Ardından "in this study", "in this article", "in this paper" gibi bir ifadeyle çalışmanın kendisine geçilir. Örnekte "In this article we show how Artificial Intelligence and Machine Learning can be successfully applied ..." cümlesi vardı. Hoca burada "we propose" da denebileceğini, yazarların "show" fiilini tercih ettiğini belirtti.
- Son olarak kullanılan araçlar ve elde edilen bulgular kısaca verilir.

### 1.4 İndeks terimleri

Özetin ardından indeks terimleri (anahtar kelimeler) gelir. Makaleler belli konulara göre indekslenir; amaç arama ve bulmayı kolaylaştırmaktır. Bu terimleri yazar girer; derginin yayın ekibi ve editörler bunları bir veri tabanına aktarır ve ilgili terimlerle ilişkilendirir. Örneğin biri "pattern recognition" aradığında çalışmanızın da sonuçlarda görünmesini istiyorsanız bu terimi kullanırsınız; "early warning" ile "pattern recognition" birlikte arandığında da çalışma bulunabilir.

Örnek makalenin indeks terimleri şunlardı (ekrandan, 00:10:00): early warning, gate recurrent units, logistic regression, pattern recognition, random forest classifier, Stromboli volcano, time series classification.

### 1.5 Giriş bölümü ve ilk sayfa dipnotu

IMRaD yapısının ilk bölümü giriştir (Introduction). Örnekte girişin ilk harfi büyük ve süslü yazılmıştı; hoca bunun tamamen derginin biçimiyle ilgili olduğunu söyledi.

Giriş metninin arasına yerleşmiş uzun bir dipnot vardı. Hoca bu dipnotu kimin koyabileceğini sordu ve derginin yönetimi ya da editörler tarafından konduğunu açıkladı. Dipnotta şu bilgiler yer alıyordu (ekrandan, 00:15:00):

- Makalenin alınma tarihi: 7 Haziran 2023.
- Revizyon tarihi: 16 Mart 2024.
- Kabul tarihi: 6 Mayıs 2024.
- Yayın tarihi: 10 Mayıs 2024; güncel sürüm tarihi: 5 Kasım 2024.
- Çalışmaya verilen destek ve proje bilgisi, önerilen editör ve sorumlu yazar (corresponding author) bilgisi.
- Yazarların kurum bilgileri.

Hoca bu tarihlerin önemli bir bilgi sunduğunu vurguladı. Bir dergiye makale gönderdiğinizde yanıt süresi sizin için önemlidir, çünkü örneğin bir doktora öğrencisinin okulunda belirli süre sınırları vardır. Gönderdiğiniz yayına iki yıl sonra yanıt gelmesi ciddi bir sorundur. Bu yüzden dergilerin yanıt sürelerine ilişkin istatistiklere bakmak gerekir; makalelerdeki bu tarihler bunun bir örneğidir.

### 1.6 Literatür özeti ve kaynak numaralandırma

Girişte önce literatür özeti verilir. Örnekte kaynaklar metindeki ilk geçiş sırasına göre numaralanıyordu: önce [1], sonra [2], ardından [3], [4], [5], [6], [7]. Daha sonra metin [3] ve [4]'e geri dönüyordu. Hoca daha önce verilmiş bir kaynağa geri dönmenin sorun olmadığını, ama numaraların ilk geçişte artan sırada gitmesi gerektiğini söyledi; birinci kaynaktan sonra doğrudan üçüncüye, sonra ikinciye dönmek doğru değildir. Ayrıca aynı bilgiye hem bir cümlede hem de hemen yakınındaki bir cümlede tekrar atıf yapmak gereksizdir ve hakemlerin dikkatini çekebilir.

Girişin altında konunun önemini anlatmak için istatistik de verilebilir. Örnekte, olağan patlamaların saatte yaklaşık 13 olay sıklığında olduğu, büyük patlamaların ve paroksizmlerin yıllık sıklıkları gibi sayısal bilgiler veriliyordu (ekrandan, 00:10:00).

Örnek makalede girişten sonra problemin özel ayrıntılarını anlatan ikinci bir bölüm açılmıştı (yer deformasyonu ölçümleri gibi). Hoca bunun normalde girişin altında da olabileceğini, ancak konunun önemini ya da ele alınan problemi ayrıntılandırmak için ayrı bir bölüm açılmasının bir engel olmadığını söyledi.

### 1.7 Ön baskı arşivleri

Hoca, hakem süreci uzun sürebildiği için çalışmaların arXiv gibi arşiv sitelerine yüklenebildiğini anlattı. Böylece "bunu ben yaptım, benden başkası çalmasın, intihal yapmasın" amacıyla çalışma belirli bir tarihte size ait olarak kayda geçer. Yüklenen çalışma daha sonra bir dergide yayımlanabilir de, yayımlanmayabilir de. Örnekteki çalışma Haziran 2023'te yüklenmiş, Mart 2024'te revizyon istenmiş, kabul ve yayın neredeyse bir yıl sürmüştü. Bu sürede çalışmanın başkası tarafından görülüp kopyalanması ya da başkasının öne geçmesi ihtimaline karşı arşiv siteleri bir güvence sağlar; bu, fikrî mülkiyet hakları açısından da bir kayıttır. Ancak bir yıl içinde yayının güncelliğini yitirme ihtimali her zaman vardır.

### 1.8 Hakem kararları

Ön baskı konusu açılınca hoca hakem kararlarını hatırlattı. Hakemler temelde dört karar verebilir:

- Kabul (accept).
- Küçük revizyon (minor revision): kabule yakın bir karardır.
- Büyük revizyon (major revision): redde yakın bir karardır.
- Ret (reject).

Bazı dergiler bunun yerine "strong accept", "weak accept", "weak reject", "strong reject" gibi puanlamalar ister; bu, hakemlerin ortalama puanına dayalı bir yöntemdir. Revizyon alan çalışma düzeltilip yeniden yüklenir ve tekrar hakemlere gider; bazı dergilerde ikinci bir revizyon turu da olabilir.

<!-- BELİRSİZ: altyazıda ölçek "Big Accept / Big Reject" diye geçiyor; büyük olasılıkla "weak accept / weak reject" kastediliyor. -->

### 1.9 Yöntem bölümü ve blok şema

IMRaD'ın "M" harfi yöntem (method, algoritma, metodoloji) bölümüdür. Örnek makalede önerilen sistem bir blok şemayla özetlenmişti. Hoca bunu özellikle tavsiye etti:

> **Hocanın vurgusu:** Tez yazarken de makale yazarken de çalışmanın blok şemasını koyun. Ayrıntılı bir şema değil, çalışmayı yukarıdan anlatan, girdisini, çıktısını ve ele alınan verileri gösteren bir şema olmalıdır; bu herhangi bir alan için geçerlidir.

Örnekteki şemada zaman serileri vardı; bunlar ön işlemeden geçiriliyor, girdi olarak bir sinir ağına veriliyor ve örüntü tanıma yapılıyordu. Ardından lojistik regresyon ve rastgele orman (random forest) sınıflandırıcılarıyla uyarı seviyesi tahmin ediliyordu. Yöntem bölümünde şemadaki her blok ayrıca ayrıntılandırılmış, akış şemaları ve sözde kodla son algoritma verilmişti.

### 1.10 Sonuçlar, tartışma, sonuç ve kaynaklar

Sonuçlar (Results) bölümünde deneysel bulgular tablolar ve görsellerle anlatılır. Tartışma (Discussion) bölümünde bu sonuçlar tartışılır. Sonuç (Conclusion) bölümünde makale derli toplu biçimde baştan özetlenir: ne yapıldığı, ne elde edildiği ve gelecekte ne yapılacağı söylenir. En sonda kaynaklar ve bazı dergilerde yazarların fotoğrafları ve kısa biyografileri yer alır.

### 1.11 Kör hakemlik

Hoca daha önce sözünü ettiği kör değerlendirmeyi (blind review) hatırlattı. İlk gönderimde dergi, yazar adlarının ve fotoğraflarının kaldırılmasını isteyebilir; amaç hakemlerin yazarları görmemesidir. Yazarların hakemlerin kim olduğunu bilmemesi zaten gereklidir, bilmeleri çok daha kötü bir durumdur. Hakemlerin de yazarları bilmemesi daha sağlıklıdır. IEEE'de kullanılan çift kör değerlendirmede (double blind review) ne yazar hakemi ne de hakem yazarı görür.

## 2. Survey ve Review Makaleleri

İncelenen ilk makale klasik bir araştırma makalesiydi. Hoca ardından daha önce sözünü ettiği survey ve review türlerine örnek gösterdi.

### 2.1 Survey

Survey, belirli bir konu üzerine yapılmış çalışmaları analiz eden bir çalışmadır. Buradaki analiz, kimin hangi çalışmayı yaptığını, hangi konuları ele aldığını derleyip toplamaktır. Survey çalışmaları fazla eleştirmez; eksikleri belirtebilir, ama "şunu yapsalardı daha iyi olurdu, bunu yaptıkları için kötü sonuç aldılar" gibi derin bir eleştirel bakış taşımaz.

Gösterilen örnek, aynı dergide yayımlanmış verimli görü dönüştürücüleri (Efficient Vision Transformers) üzerine bir survey'di; algoritmalar, teknikler ve performans karşılaştırmalarını ele alıyordu (ekrandan, 00:20:00). Survey'de yapılan çalışmalar kendi içinde kategorilere ayrılır. Hoca bunu bir örnekle anlattı: "şeker hastalığının tespitiyle ilgili 150 çalışmayı inceledik ve bunları dört gruba ayırdık" denir, sonra her grup kendi içinde tablolaştırılır. Örnek survey'de her yöntem için kısa bir özet ve kodunun paylaşılıp paylaşılmadığı tabloda gösteriliyordu. Survey'in belirli bir şablonu yoktur; yazarlar kendi derleme yöntemlerini önerebilir.

Survey'ler hacim olarak kalabalıktır; araştırma makalesindeki yaklaşık 41 kaynağa karşılık burada çok daha fazla kaynak beklenir. Ama "en az 100 ya da 200 kaynak" gibi bir ölçü yoktur, alana göre değişir. Çok geniş bir konu (örneğin genel olarak yapay sinir ağları) binlerce yayının taranmasını gerektirir; konu daraltılırsa (örneğin konuşma işlemede yapay sinir ağları) belki 300-400 çalışma çıkar ve bunların en az 200 kadarının derlenmesi gerekir.

> **Hocanın vurgusu:** Survey çalışmaları tez yapacak kişiler için çok değerlidir; her makaleyi ayrı ayrı okumaktansa 100 makaleyi inceleyen bir survey okumak büyük pratiklik kazandırır.

### 2.2 Review

Review makaleleri survey'e çok benzer, ama önemli bir farkla: elde edilen bulgular eleştirilir. "Şunu yaparken şu yapılmamış, bu yanlış yapılmış" gibi değerlendirmeler eklenir ve konu derinlemesine araştırılır. Bu yüzden review, survey'e göre daha kalabalık bir çalışmadır.

Gösterilen örnek, görüntülerdeki çizgi segmentlerinin tespiti (detection) ve betimlenmesi (description) üzerine sınıflandırma, karşılaştırma ve zorlukları ele alan kapsamlı bir review'du. Yazarlar kendi blok şemalarını koymuştu: temel yöntemler, ileri seviye yöntemler ve sonraki çalışmalar; bunların altında da performans analizi için kullanılan veri setleri, metrikler ve sonuçlar. Tespit sonuçları ile betimleme sonuçları ayrı ayrı değerlendirilmişti. Bu review yaklaşık 200 çalışmayı karşılaştırıyordu.

> **Hocanın vurgusu:** Yeni tez konusu alacak öğrenciler, konularıyla ilgili review ve survey makalelerini araştırmalıdır. Arama için "A Comprehensive Review of/on ...", "Survey on ..." gibi kalıplar kullanılabilir.

## 3. Hakem Süreci, Ret Nedenleri ve Gönderim Etiği

Bir öğrencinin sorusu üzerine hakem süreçlerinin uzunluğu ve ret konusu ele alındı.

### 3.1 Uzun süreçler ve geri çekme

**Soru:** Doktora öğrencilerinin SCI kapsamındaki (Q1, Q2, Q3 gibi) bir dergide makale yayımlaması gerekiyor ve doktoranın belli bir süresi var. Gönderilen çalışmaya bir yıl sonra ret gelirse bir yıl boşa gitmiş olur; bu durumda ne yapılabilir?

**Cevap:** Ret alınan bir çalışma aynı dergiye yeniden gönderilemez. Büyük revizyon alındıysa ciddi düzeltmeler yapılıp gönderilebilir; ancak bu karara bir yıl gibi bir sürede ulaşıldıysa çalışmayı geri çekip (withdraw) o dergiden vazgeçmek de bir seçenektir. Küçük revizyonda düzeltmeler hemen yapılıp gönderilir ve yanıt genellikle kısa sürede gelir.

### 3.2 Ret nedenleri

- **Kapsam dışı (out of scope):** Editör, gönderilen çalışmanın dergiyle ilgisi olmadığını değerlendirirse çalışmayı hakemlere bile göndermeden doğrudan reddeder. Bazen aynı yayın grubunun başka bir dergisine gönderilmesi önerilir.
- **Hakem değerlendirmesi:** Hakemler içerik nedeniyle ya da çalışmanın derginin biçimine uymaması nedeniyle ret verebilir. Bu süreç daha uzundur.

Dergiler hakemlere değerlendirmeyi belirli bir tarihe kadar tamamlamalarını söyler; süre aşılırsa uzatma verilir. Hakemlik ücretsiz yapıldığından hakeme bir yaptırım yoktur; hakemin tek kazancı akademik dünyada yaptığı değerlendirmelerin görünürlüğüdür (örneğin araştırmacı profil sayfalarında). Hakem geciktikçe karar da gecikir ve dolaylı olarak mağdur olan yazardır. Bu durumda çalışmayı geri çekip başka bir dergiye göndermek ya da gelen eleştirileri dikkate alarak güncelleyip başka bir dergiye göndermek doğru olur.

### 3.3 Aynı anda birden fazla yere gönderim

**Soru:** Bir çalışma aynı anda birden fazla dergiye gönderilebilir mi?

**Cevap:** Hayır. Dergilerde de konferanslarda da bir çalışma aynı anda yalnız tek bir yere gönderilir. İkisinden de kabul gelirse sorun çıkar. Ayrıca bir alanda uzman hakem sayısı azsa aynı çalışma iki farklı kanaldan aynı hakeme gidebilir; bu durum etik ihlal sayılır ve yasaklanmaya kadar gidebilir. Hakemler belirli bir yayıncıya bağlı değildir; editör, çalışmayı uygun gördüğü herhangi bir hakeme atayabilir.

**Soru:** Aynı makale iki farklı dergide yayımlanabilir mi?

**Cevap:** Aynı makale Google Scholar ya da ResearchGate gibi farklı web sitelerinde görünebilir; bu, aynı yayının farklı yerlerde listelenmesidir. Asıl olan çalışmanın tek bir dergiye gönderilip tek bir dergide yayımlanmasıdır. Aynı yayın iki ya da daha fazla dergide yayımlanırsa bu etik ihlaldir. Dergileri birbirinden haberdar eden bir mekanizma olmadığı için sorumluluk tamamen yazarlara aittir.

## 4. Atıf Kuralları

Dersin ikinci yarısı, slaytlar üzerinden atıf, tablo ve grafik kullanımına ayrıldı.

### 4.1 Neye atıf yapılır?

Slayttaki kurallar şunlardı (ekrandan, 00:30:00):

- Yalnız önemli ve yayımlanmış kaynaklar listelenmelidir.
  - Yayımlanmamış veri, özet (abstract), tez ve diğer ikincil materyaller kaynakça ya da "Literature Cited" bölümünü doldurmamalıdır.
  - Böyle bir kaynak gerçekten zorunlu görünüyorsa metin içinde parantezle ya da dipnot olarak verilebilir.
  - Yayına kabul edilmiş bir makale, derginin adı ve ardından "In press" yazılarak kaynakçaya konabilir.
- Son kontrol olarak, metinde atıf yapılan tüm kaynakların kaynakçada, kaynakçadaki tüm kaynakların da metinde bir yerde atıf almış olduğundan emin olunmalıdır.

Hoca bunu şöyle açıkladı: yayımlanmış ya da kabul alıp yayın sürecine girmiş çalışmalara atıf yapılabilir. Ancak değerlendirme aşamasında olan (under review), henüz karar verilmemiş bir çalışma reddedilebileceği için atıf yapılması doğru değildir.

> **Ders sonrası not:** Hoca bir yerde akademik kabul görmüş kitapların, tezlerin, makalelerin, kongre bildirilerinin ve özetlerin atıf yapılabilecek kaynaklar olduğunu söyledi; slayt ise tezleri ve özetleri kaynakçaya konmaması gerekenler arasında sayıyor. Büyük olasılıkla dergiye ve alana göre uygulama değişir; yayımlanmış ve erişilebilir kaynakları tercih etmek güvenli yoldur.

### 4.2 İkinci elden atıf

Bir kaynak çalışmadaki bir ayrıntıyı vermek isteyip o çalışmayı okumadan, onu alıntılayan başka bir çalışmadan alıntı yapmak yanlıştır. Bu, yanlış anlamaya çok açıktır; vermek istediğiniz mesajın tam tersi ortaya çıkabilir. Her zaman birinci el kaynağa başvurmak gerekir. (Bu kural survey ve review çalışmalarının kaynak olarak kullanılmasından farklı bir durumdur.)

### 4.3 Güvenilir olmayan kaynaklar

Hoca bir örnek verdi: birinin Medium sayfasında SVM algoritmasıyla ilgili bir açıklama yazdığını ve sizin bu sayfayı kaynak gösterdiğinizi düşünün. SVM'i anlatan onlarca makale ve tez varken bir Medium sayfası akademik kaynak olarak kabul edilmez ve ret sebebi olabilir. Bunun iki nedeni vardır: herkes bu tür sayfalara bir şeyler yazabilir ve yazılan sonradan değiştirilebilir. Yayımlanmış bir makale sonradan güncellenmez; ama bir blog, Wikipedia sayfası ya da sosyal medya paylaşımı değiştirilebilir ve aranan bilgiye ileride orijinal haliyle ulaşılamayabilir.

Web adresi olarak kaynak gösterilebilecek şeylere örnek olarak, yıllar içinde verileri arşivleyerek saklayan istatistik sayfaları verildi.

### 4.4 Yaranmak için atıf

Kaynak göstermek birilerine "el sallamak" için yapılmamalıdır. Gönderilecek dergide yayımlanmış makalelere yalnız derginin etki faktörünü artırıp kabul almak amacıyla atıf yapmak uygun değildir. Benzer şekilde derginin hakem listesindeki, alanınızla ilgili birkaç kişinin yayınlarına atıf yapmak "ben sana atıf yaptım, sen de beni kabul et" anlamına gelebilir. Esas olan, gerçekten çalışmanızla ilgili ve benzer çalışmaları kaynak göstermektir.

### 4.5 Önceki çalışmalara saygı

Slayttaki kurallar şunlardı (ekrandan, 00:35:00):

- Literatüre atıf yaparken özensiz yöntemler kullanılmamalıdır. Yaygın bir hata "el sallayan atıftır" (handwaving reference): okuyucuya Smith'in ne bulduğu ya da bunun yazarın sonuçlarıyla ilişkisi söylenmeden "Smith'in zarif katkısına" gönderme yapılır. Bir kaynak atıf yapılmaya değerse okuyucuya nedeni söylenmelidir.
- Önceki çalışmaların yazarları aşağılanmamalıdır. "Smith (1997) did not study ..." demek uygundur; ama "Smith (1997) totally overlooked ..." ya da "Smith (1997) ignored ..." denmemelidir.

Hoca, bilimin zaten böyle ilerlediğini söyledi: biri bir şey yapar, siz onun eksik, hatalı ya da hiç yapmadığı kısmı gösterip bunu kapatacak yeni bir çalışma önerirsiniz. Ama "hiçbir şey yapamamış, becerememiş, gözden kaçırmış" gibi ifadeler kullanılmaz.

### 4.6 Atıfın cümledeki yeri

Aynı slayttaki üçüncü kural, bütün atıfları cümle sonuna koyarken dikkatli olunmasıdır. Slayttaki örnek (ekrandan, 00:35:00):

- Uygun olmayan: "We have examined a digital method of spread-spectrum modulation for multiple-access satellite communication and for digital mobile radiotelephony.[1][2]"
- Uygun olan: "We have examined a digital method of spread-spectrum modulation for use with Smith's development of multiple-access communication[1] and with Brown's technique of digital mobile radiotelephony.[2]"

Burada iki farklı çalışma iki farklı konuyla ilgilidir; bu yüzden her atıf ilgili ifadenin yanına konmalıdır. Öte yandan iki çalışma aynı yöntemi kullanıyorsa, örneğin "farklı yazarlar yapay sinir ağlarıyla haberleşmede şu problemi çözmeye çalışmıştır [1, 2]" denebilir. Kural şudur: çalışmanın bütününe (makalenin kendisindeki yönteme) atıf yapılıyorsa kaynaklar birlikte verilebilir; çalışmadaki bir alt yönteme atıf yapılıyorsa atıf o ifadenin yanına konur.

Review örneğinden de bir örnek gösterildi: bir cümlede yazarlara doğrudan gönderme yapıldığı için kaynak numarası cümle sonuna değil, yazarlardan söz edilen yere konmuştu. Hoca aynı cümlenin "Authors proposed an alternative parameterization ... [41]" biçiminde de yazılabileceğini, ama yazarlarla ilgili ek bilgi verilmek isteniyorsa numaranın hemen o yere getirilebileceğini söyledi.

### 4.7 Özet

Hoca atıf konusunu şöyle toparladı: akademik olarak kabul edilebilir kitaplar, tezler, makaleler, kongre bildirileri ve indeksli kaynaklara atıf yapılabilir; indeksli kaynakların da kaliteli olanları tercih edilmelidir. Bunların dışındakiler atıf yapılmaması gereken kaynaklardır.

## 5. Tabloların Kullanımı

Deneysel sonuçlarda en çok kullanılan iki araç tablolar ve grafiklerdir. Tablolar, ele alınan problemin performans ölçütlerine göre deneysel bulguları sistematik biçimde sunar; sonuçlar bu ölçütlere göre yorumlanır.

### 5.1 Tekrardan kaçınmak

Bir tablo tekrar amacıyla kullanılmamalıdır. Deneysel sonuçları bir açıklama ile yazıp aynı açıklamayı aşağıda bir tabloda tekrar vermek, okuyucuya ek bir bilgi sunmaz: cümleyi okuyan da tabloya bakan da aynı şeyi anlar. Hoca makale yazımındaki en büyük sıkıntılardan birinin yer, yani sayfa sayısı olduğunu hatırlattı; bazı dergiler 10 sayfadan fazlasını kabul etmez. Böyle bir tekrarda hakem çoğu zaman ret vermez ama biçimsel düzeltme isteyerek tablonun kaldırılmasını söyleyebilir.

### 5.2 Bir cümleyle anlatılabilecek tablo

Slayttaki örnekte "Streptomyces türlerinin oksijen gereksinimi" başlıklı bir tablo vardı (ekrandan, 00:40:00):

| Organizma | Aerobik koşulda büyüme | Anaerobik koşulda büyüme |
|---|---|---|
| Streptomyces griseus | + | − |
| S. coelicolor | + | − |
| S. nocolor | − | + |
| S. everycolor | + | − |
| S. greenicus | − | + |
| S. rainbowenski | + | − |

Slayttaki yoruma göre tablonun söylediği her şey tek bir cümleyle verilebilir: "S. griseus, S. coelicolor, S. everycolor ve S. rainbowenski aerobik koşullarda büyüdü; S. nocolor ve S. greenicus ise anaerobik koşul gerektirdi." Organizmalar hakkında zaten çalışmanın başında bilgi verilmişse yalnız artı/eksi koymak için uzun bir tabloyla yer kaplamaya gerek yoktur.

### 5.3 Sayısal veriler ve notasyon

Sayısal veriler genellikle tablolarla verilir (her zaman zorunlu olmasa da). Tabloların bir avantajı, veriyi birden fazla boyuta, birden fazla değişkene göre özetleyebilmesidir.

Hoca bakteriyolojik başarısızlık oranlarını gösteren bir tablo örneği verdi. Tabloda "5/35 (14)" gibi değerler ve bazı satırlarda bir "a" işareti vardı. Konuyu bilmeyen biri bu notasyonun ne anlama geldiğini anlayamaz; örneğin "9/34" gerçekten bir kesir mi, başka bir anlamı mı var? Tablonun altındaki açıklama bunun "toplam içinden başarısız olan sayı" olduğunu, parantez içindeki değerin de yüzde olduğunu söylüyordu:

- Verilen: 35 denekten 5'i başarısız.
- İşlem: $\dfrac{5}{35} = \dfrac{1}{7} \approx 0{,}1429$.
- Sonuç: yaklaşık %14 (hoca da $1/7$'yi 100 ile çarparak yaklaşık 14 bulunduğunu gösterdi).

Hoca burada iki ders çıkardı: ya tablodaki notasyon açıklanmalı ya da bilgi hiç tabloya girilmeden cümleyle verilmelidir. Ayrıca hem "5/35" hem "%14" yazmak kendini tekrar etmektir; vurgulanmak istenene göre biri seçilmelidir.

<!-- BELİRSİZ: başarısızlık oranı tablosu karelerde yok; tablonun tamamı ve "9/34" değerinin yeri doğrulanamadı. -->

### 5.4 Basit listeler

Çalışmalarda kullanılan veri seti açıklamaları da çoğu zaman tablo gerektirmez. Örneğin haber sınıflandırmasında kullanılan bir metin veri setinde haber türlerinin (siyaset, ekonomi, spor vb.) ve her türdeki örnek sayısının bir cümleyle anlatılması yeterlidir. Frekanslar gibi önemli ayrıntılar verilecekse tabloya başvurmak gerekir. Çok fazla tablo iyi olmayabilir; karar yapılan çalışmaya göre verilmelidir.

## 6. Tablo mu, Grafik mi?

Bir veri ya metin olarak, ya tablo içinde, ya da görsel olarak sunulur. Burada "ya" bağlacı önemlidir: üçünden biri seçilir. Önce metin verip altına bir tablo koymak, ardından "bu tablodaki veriler ayrıca şu şekilde görselleştirilmiştir" demek gereksizdir, çünkü hepsi aynı mesajı verir. Mesajlar arasında fark varsa elbette birden fazla biçim kullanılabilir.

Hoca bunu pasta grafik örneğiyle açıkladı. Pasta grafik (pie chart) bir şeyin dağılımını yüzdeler halinde gösterir; 360 derece yüzdeye çevrilir. Aynı yüzdeler histogram gibi başka bir görselle de gösterilebilir. Ama aynı şeyi anlatmak için hem pasta grafik hem histogram kullanmanın bir anlamı yoktur; yalnız göze hoş görünür.

> **Hocanın vurgusu:** Bu bir sanatsal çalışma değil, akademik bir çalışmadır. Verilmesi gereken mesaj en yalın ve en öz biçimde verilmelidir.

Tabloların yetersiz kaldığı durumlarda figürlerden yararlanılır. Slayttaki örnekte bir hasta popülasyonu üzerinde üç tedavinin zamana göre etkisi verilmişti (ekrandan, 00:45:00):

| Tedavi | 2 hafta | 4 hafta | 6 hafta | 8 hafta |
|---|---|---|---|---|
| Streptomisin | 5 | 10 | 15 | 20 |
| İzoniazid | 8 | 12 | 15 | 15 |
| Streptomisin + İzoniazid | 30 | 60 | 80 | 100 |

Değerler negatif kültür yüzdeleridir. Tablodan eğilimi okumak zordur: hoca sütunları okuyarak 5, 8, 30'dan 10, 12, 60'a artış olduğunu, izoniazidin bir noktada sabit kaldığını gösterdi; veri çok daha fazla olsaydı neyin arttığını neyin azaldığını anlamak daha da güçleşirdi. Aynı verinin çizgi grafiğinde ise birlikte kullanımın haftalara göre belirgin biçimde arttığı hemen görülüyordu.

## 7. Grafik Hazırlama İlkeleri

Grafikler, özellikle deneysel çalışmalarda verilmek istenen mesajı görsel öğelerle sunar. Bu konunun kendisi "veri görselleştirme" (data visualization) adlı ayrı bir alandır; her veri türünün kendine uygun görselleştirme teknikleri vardır.

### 7.1 Boyut sayısı

**Soru (hocanın sorusu):** Bir x-y grafiğinde en fazla kaç boyuta kadar veri görselleştirilebilir?

**Cevap:** İlk akla gelen iki boyuttur. Ama x-y düzlemindeki her noktaya bir değer atanırsa üç bilgi gösterilebilir. Bunu bir matris ya da görüntü gibi düşünmek gerekir: görüntüde x eksenindeki piksel konumu, y eksenindeki piksel konumu ve pikselin içindeki sayısal değer vardır. Sinyallerde kullanılan spektrogram bunun bir örneğidir: x ekseni zaman, y ekseni frekanstır, her noktadaki değer de genliğin zamana ve frekansa göre değişimini verir. Dördüncü bir boyut eklemek için bu matrislerden birden fazlası düşünülebilir (bir video gibi). Daha yüksek boyutları doğrudan çizmek kolay değildir; özel görselleştirme yöntemleri gerekir.

Bunlardan biri Chernoff yüzleridir (ekrandan, 00:50:00). Bu yöntemde her veri boyutu yüzdeki farklı bir özellikle ilişkilendirilir: örneğin bir Excel tablosunun her sütunu gibi düşünülen boyutlardan biri gözün büyüklüğüne, bir diğeri göz bebeğinin konumuna, bir diğeri burnun alt kısmına karşılık gelir. Ekrandaki kaynakta Chernoff'un 1973 tarihli makalesinde sayıları yüzün boyutu ve eğriliği, gözlerin konumu, burnun uzunluğu, ağzın konumu gibi özelliklere eşleyen basitleştirilmiş yüz şekilleri önerdiği ve yöntemin 18 boyuta kadar veriyi gösterebildiği yazıyordu. Ortaya biraz "yamuk yumuk" yüzler çıkabilir, ama dört, beş ya da daha fazla boyut kısmen gösterilebilir. Hoca veri görselleştirmenin tez konusu olarak da seçilebilecek bir alan olduğunu ekledi.

### 7.2 Görsel biçimleri

LaTeX ile yazarken TIFF, JPEG ya da PNG gibi görsel biçimleri kullanılabilir.

**Soru:** Hangisini kullanmalıyız?

**Cevap:** Çevrim içi gönderim yapılacaksa görsellerin kaliteli olması, ama aynı zamanda çok büyük dosya boyutu tutmaması gerekir; dergi örneğin en fazla 10 megabaytlık içerik yüklenebileceğini söyleyebilir. Bu durumda biçim değiştirilmelidir.

Bir de vektörel biçimler vardır. Hoca bunu bir ekran görüntüsü üzerinde gösterdi: raster bir fotoğrafa yaklaştıkça bozulmalar oluşur, cep telefonuyla çekilmiş bir fotoğrafa yakınlaşınca ayrıntılar kaybolur. Vektörel görsellerde ise yaklaştıkça ayrıntılar korunur, çünkü görüntü matematiksel olarak tanımlanır. Vektörel görseller daha kaliteli olabilir, ancak boyut açısından kendi dezavantajları vardır; bu kararı yazar vermelidir.

> **Ders sonrası not:** Hoca vektörel görsellerde yakınlaştırınca ayrıntıların "arada matematiksel bir interpolasyon" sayesinde açıldığını söyledi. Büyük olasılıkla kastedilen, vektörel grafiklerin pikseller yerine geometrik tanımlarla (çizgi, eğri, şekil) saklanması ve her ölçekte yeniden çizilmesidir; burada bir interpolasyon yapılmaz.

### 7.3 Grafik türleri

Hangi grafik türünün kullanılacağına karar verilmelidir:

- Çubuk grafik: yığılmış (stacked) ya da yan yana çubuklar.
- Çizgi grafik.
- Dağılım grafiği (scatter): örneğin $y = f(x)$ ilişkisinde x'in y üzerindeki etkisini göstermek için.
- Histogram ve alana göre daha ileri grafik türleri.

### 7.4 Figürün yeri

Bir açıklamada "ayrıntılar Şekil 5'te gösterilmiştir" diyorsanız Şekil 5'in bu metnin hemen yakınında olması beklenir. Metnin arasında Şekil 4, ardından Şekil 6 olup Şekil 5'in çok aşağılarda kalması doğru değildir. Hoca bunun nedenini LaTeX'e bağladı: LaTeX şekilleri yerleştirirken kendi içinde bir optimizasyon yapar (bir şekli bir yere koyarsa ne kadar boş yer kalacağını hesaplar) ve sıra 4, 6, 5 gibi bozulabilir. Bunun olmaması için LaTeX'e şeklin ya da tablonun tam belirtilen yere konması söylenebilir.

> **Ek bilgi (derste anlatılmadı):** LaTeX'te `figure` ve `table` ortamları "float" olarak yerleştirilir; `[h]`, `[t]`, `[b]`, `[p]` seçenekleri yer tercihini belirtir, `float` paketindeki `[H]` seçeneği ise nesneyi tam yazıldığı yere koyar.

### 7.5 Boyut ve konumlandırma

Bir görsel ya da tablo o kadar küçük konabilir ki ne elektronik ortamda yakınlaştırınca ne de basılı halde içeriği okunabilir. Sayfa iki sütunluysa görsel tek sütuna sığacak şekilde hazırlanabilir; tek sütunda okunmayacak kadar ayrıntılı bir görsel için sayfa o noktada tek sütuna düşürülüp görsel iki sütunu kaplayacak şekilde yerleştirilebilir. Hoca örnek makalede tek sütuna sığdırılınca hiçbir şey anlaşılmayacak geniş bir şeklin bu şekilde verildiğini gösterdi.

Genel bir kural olarak tablo başlıkları tablonun üstünde, figür başlıkları figürün altında yer alır (ekrandan, 00:55:00). Görseller genellikle sağdan ve soldan ortalanır. Hoca, hakemlerin metodolojik içeriğin yanında İngilizce dilbilgisi hatalarına ve makalenin biçim şablonuna uyulup uyulmadığına da baktığını söyledi.

### 7.6 Çizgi ve renk

Tablo ya da grafiklerdeki çizgiler belirgin olmalı, soluk olmamalıdır. Renk kullanımı önemlidir; örneğin makaleler genellikle beyaz zemin üzerinde olduğu için sarı renkle çizilen çizgiler rahat görünmez ve tercih edilmez. Çok fazla çizginin bulunduğu grafiklerde renklerin birbirine karışması da grafiği kötüleştirir.

### 7.7 Eksenler, başlık ve lejant

> **Hocanın vurgusu:** Bir grafikte x ve y eksenlerinin ne anlama geldiği mutlaka söylenmelidir (hız, zaman vb.). Eksenlerin nereden başlayıp nerede biteceği, yani sınırları da ayarlanmalıdır.

Hocanın verdiği örnekler:

- Veriniz 0 ile 78 arasındaysa eksen üst sınırı en azından 80'e ya da 100'e ayarlanmalıdır. Bazı programlama araçları üst sınırı otomatik olarak 78 yapar ve kötü bir görüntü oluşur.
- Bir zaman serisi grafiğinde eksen 0'dan 120'ye kadar çizilmişti, oysa veriler hiçbir yerde 120'ye ulaşmıyordu. Eksen 0'dan 100'e kadar çizilseydi aradaki ayrıntılar daha iyi görünürdü. Aynı grafikte başlık da girilmemişti.

Grafiğin hangi veriyi özetlediğini belirten bir başlığı, x ve y eksen adları ve birden fazla parametre varsa haritalardaki gibi bir lejantı (legend) olmalıdır.

### 7.8 Yanıltıcı grafik

Hoca yanıltıcı bir grafik örneği gösterdi: bir şirket zararının %70'ten %50'ye düştüğünü gösteriyordu. Ancak %50'lik çubuk %70'lik çubuğun yarısından da kısa çizilmişti; sanki zarar neredeyse %20'ye düşmüş gibi görünüyordu.

- Verilen: önce %70, sonra %50.
- Doğru oran: $50/70 \approx 0{,}71$; yani ikinci çubuk birincinin yaklaşık %71'i boyunda olmalıdır (ara adım eklendi).
- Grafikte ise ikinci çubuk birincinin yarısından kısaydı; üzerindeki sayılarla görüntü uyuşmuyordu.

Hoca, Excel gibi araçların kendiliğinden böyle bir hata ya da manipülasyon yapmadığını, bunun bilinçli bir çizim sonucu olduğunu vurguladı. Sayfa içindeki boşluklar ve görsel ayarları da dikkat edilmesi gereken diğer noktalardır.

### 7.9 Grafiklerin birleştirilmesi

İlişkili grafikler birleştirilebilir; örneğin kendi deneysel sonucunuzu başkalarının çalışmasıyla karşılaştırırken birleşik grafikler kullanılabilir. Slayttaki ilkeler şunlardı (ekrandan, 01:00:00):

- Figürler birbiriyle ilişkiliyse ve tek bir bileşik figürde toplanabiliyorsa birleştirilmelidir.
- Bileşik düzen yer kazandırır ve baskı maliyetini azaltır.
- Daha önemlisi, okuyucu ilişkili öğeleri yan yana görerek çok daha iyi bir resim elde eder.
- Baskı açısından genişlik önemli olduğu için figürleri "yan yana" yerine "alt alta" birleştirmek çoğu zaman daha uygundur.

Slayttaki örnekte dört alt figür (a), (b), (c), (d) olarak etiketlenmiş ve metinde "Fig. 1(a), Fig. 1(b)" biçiminde anılmıştı.

## 8. Gerçek Bir Hakem Değerlendirmesi Örneği

Dersin sonunda yakın zamanda bir dergiye gönderilmiş bir çalışmanın hakem değerlendirmeleri gösterildi (derginin ve yazarların adları önemli değildi).

### 8.1 Kararlar

Üç hakemin kararları şöyleydi: birinci hakem büyük revizyon, ikinci hakem büyük revizyon, üçüncü hakem ret. Hoca kararların tutarlı olduğuna dikkat çekti: biri kabul, öbürü ret gibi birbirine zıt kararlar yoktu.

### 8.2 Hakem yorumları

Gösterilen yorumlardan bazıları:

- Özetin ilk dört cümlesi aynı anlamı gereksiz yere tekrarlıyordu.
- Çalışmanın sosyal yönünden çok teknik yönü özette vurgulanmalıydı. Çalışma SVM kullandığını söylüyor ama SVM'in nasıl kullanıldığına dair hiçbir bilgi vermiyordu; bunun yerine problemin ekonomiye ve hayata etkisi uzun uzun anlatılıyor, sanki bir sosyal bilim çalışması gibi ele alınıyordu.
- Veride beş sınıf vardı ve sınıflar arasında dengesiz dağılım (imbalanced data) sorunu vardı. Bin örnekte her sınıfa yaklaşık iki yüz örnek düşmesi beklenirken bir sınıfta sekiz yüz, birinde yüz, birinde elli, diğerlerinde çok az örnek vardı. Böyle bir veride rastgele tahminle bile yüksek başarı elde edilebilir.
- Makalenin akademik dili sorunluydu.
- Girişin son paragrafına çalışmanın akışını özetleyen bir paragraf eklenmeliydi.
- Veri setinde her etikete özgü örnek cümleler içeren bir tablo eklenebilirdi. Hoca, yorumların bir kısmının tavsiye, bir kısmının eleştiri olduğunu belirtti.

### 8.3 En büyük metodolojik hata

En önemli eleştiri, karşılaştırma tablosuyla ilgiliydi: doğru bir karşılaştırma için aynı veri setinin kullanılmış olması gerekir.

Çalışma, doğal dil işleme ve makine öğrenmesi yöntemleriyle bir veri seti üzerinde bir yöntem öneriyordu. Kendi çalışmanızı başkalarınınkiyle karşılaştırırken yapılması gereken, aynı veri setini başkalarının nasıl incelediğine, ne kadar başarı elde ettiğine ve sizin ne kadar elde ettiğinize bakmaktır. Örneğin "bu veri setinde ben %80 elde ettim, başkaları %70 elde etmişti" denebilir. Oysa çalışma "X araştırmacıları şu veri setinde %80, Y araştırmacıları başka bir veri setinde %82 bulmuş; biz kendi veri setimizde %85 bulduk" diyordu. Veri setleri farklı, yöntemler de benzemediği için bu karşılaştırmanın bir anlamı yoktur.

> **Hocanın vurgusu:** Başka bir çalışmanın başka bir veri setinde elde ettiği başarı sizinle karşılaştırılamaz. Bu metodolojik hata en büyük ret sebeplerinden biridir.

Çalışma ilk turda büyük revizyon almıştı; ikinci gönderimde de bu sorunları gidermediği için reddedildi. Hoca bazı dergilerin, revizyon istekleri karşılanmazsa ikinci bir revizyon turu vermeden doğrudan ret verip süreci kapatabildiğini de ekledi.

## Örnek Sorular

1. (derste sözlü, 00:06:08) Bir makale yazarken özet (abstract) bölümünü önce mi yazmak mantıklıdır, en son mu?

   > **Cevap (derste verildi):** En son. Özet bütün bölümlerin kısa özetidir; önce yazılırsa içerik değiştikçe tekrar değiştirilmesi gerekir. Çalışma ve yazım paralel yürür, özet en sona bırakılır.

2. (derste sözlü, 00:10:24) Makalenin ilk sayfasındaki, alınma, revizyon ve kabul tarihlerini içeren dipnotu kim koyar? Bu tarihler yazara ne bilgi verir?

   > **Cevap (derste verildi):** Dergi yönetimi ya da editörler koyar. Tarihler derginin yanıt süresini gösterir; süre sınırı olan araştırmacılar dergi seçerken bu bilgiyi kullanabilir.

3. (derste sözlü, 00:15:10) Giriş bölümünün altında istatistik verilebilir mi?

   > **Cevap (derste verildi):** Evet; konunun önemini göstermek için verilebilir.

4. (derste sözlü, 00:24:32) Bir çalışma reddedildikten sonra aynı dergiye yeniden gönderilebilir mi? Hakem süreci çok uzarsa ne yapılabilir?

   > **Cevap (derste verildi):** Ret alan çalışma aynı dergiye gönderilemez. Büyük revizyonda düzeltilip gönderilebilir; süreç çok uzadıysa çalışma geri çekilip (withdraw) başka bir dergiye gönderilebilir.

5. (derste sözlü, 00:27:20) Bir çalışma aynı anda birden fazla dergiye ya da konferansa gönderilebilir mi? Aynı makale iki dergide yayımlanabilir mi?

   > **Cevap (derste verildi):** Hayır. Tek bir yere gönderilir ve tek bir dergide yayımlanır; aksi etik ihlaldir ve sorumluluk yazara aittir.

6. (ekrandan, 00:35:00) Aşağıdakilerden hangisi önceki bir çalışmaya atıf yaparken uygundur: "Smith (1997) did not study ...", "Smith (1997) totally overlooked ...", "Smith (1997) ignored ..."?

   > **Cevap (slaytta verildi):** Yalnız "Smith (1997) did not study ..." uygundur; diğer ikisi önceki çalışmanın yazarlarını aşağılayan ifadelerdir.

7. (ekrandan, 00:40:00) Altı Streptomyces türünün aerobik ve anaerobik koşullarda büyümesini artı/eksi ile gösteren tablo neden gereksizdir? Aynı bilgiyi tek cümleyle yazın.

   > **Cevap (slaytta verildi):** Tablonun söylediği her şey tek cümleyle verilebilir: "S. griseus, S. coelicolor, S. everycolor ve S. rainbowenski aerobik koşullarda büyüdü; S. nocolor ve S. greenicus anaerobik koşul gerektirdi."

8. (derste sözlü, 00:41:37) Bir tabloda "5/35 (14)" yazıyor ve alt notta bunun "toplam içinden başarısız sayısı" olduğu belirtiliyor. Parantezdeki 14 nedir ve bu gösterimde ne sorun vardır?

   > **Cevap (derste verildi):** $5/35 = 1/7 \approx 0{,}143$, yani yaklaşık %14'tür. Aynı bilginin hem oran hem yüzde olarak verilmesi tekrardır; vurgulanmak istenene göre biri seçilmelidir.

9. (derste sözlü, 00:43:59) Aynı yüzdelik dağılımı hem pasta grafik hem histogram ile göstermek anlamlı mıdır?

   > **Cevap (derste verildi):** Hayır; ikisi de aynı mesajı verir. Akademik çalışmada mesaj tek ve en yalın biçimde verilir.

10. (derste sözlü, 00:46:28) Bir x-y grafiğinde en fazla kaç boyuta kadar veri görselleştirilebilir?

    > **Cevap (derste verildi):** Doğrudan iki boyut çizilir, ama her noktaya bir değer (renk, yoğunluk) atanırsa üçüncü bilgi de gösterilebilir; örnek olarak görüntü ve spektrogram (x: zaman, y: frekans, değer: genlik). Daha yüksek boyutlar için Chernoff yüzleri gibi özel teknikler kullanılır.

11. (derste sözlü, 00:57:54) Bir grafikte %70'lik zarar bir çubukla, %50'lik zarar ise ilk çubuğun yarısından kısa bir çubukla gösterilmiş. Bu grafik doğru mudur?

    > **Cevap (derste verildi):** Hayır; görüntü ile üzerindeki sayılar uyuşmuyor. İkinci çubuk birincinin $50/70 \approx \%71$'i boyunda olmalıydı (oran hesabı ara adım olarak eklendi); yarısından kısa çizilmesi zararın neredeyse %20'ye düştüğü izlenimini verir.

## Dersin Toparlaması

Bu derste önce gerçek bir araştırma makalesi üzerinden makalenin bölümleri tekrar edildi: derginin eklediği bilgiler, yazar kimlikleri, kum saati yapısındaki özet, indeks terimleri, yayın tarihlerini veren dipnot, kaynakların sıralı numaralandırılması, yöntem bölümündeki blok şema ve kör hakemlik. Ardından survey ile review makaleleri arasındaki fark gösterildi, tez konusu seçecek öğrencilere bu tür derleme makalelerini okumaları önerildi. Hakem süreci, ret nedenleri ve aynı çalışmanın birden fazla yere gönderilmemesi gibi etik kurallar da konuşuldu.

Dersin ikinci yarısında atıf, tablo ve grafik kullanımı ele alındı: yalnız yayımlanmış ve güvenilir kaynaklara, birinci elden ve saygılı bir dille atıf yapılması; aynı bilginin metin, tablo ve grafikte tekrarlanmaması; tablo ile grafik arasında mesaja göre seçim yapılması; eksen, başlık, lejant, renk ve konum gibi grafik ayrıntılarına dikkat edilmesi. Ders, gerçek bir hakem değerlendirmesinde en büyük metodolojik hatanın farklı veri setlerindeki sonuçları karşılaştırmak olduğunu gösteren bir örnekle bitti. Hoca, bu konularla ilgili bir LaTeX uygulamasının ilerideki bir derste yapılacağını belirtti.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
