# Ders 5 Genişletilmiş Notu: Atıf, Tablo ve Grafik Hazırlama

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Atıf Neden ve Neye Yapılır?
- 2. Atıf Biçimleri ve Dergi Şablonları
- 3. Slayttaki Atıf Kuralları
- 4. Yaltaklanma Amaçlı Atıf ve Hakem Önerileri
- 5. Atıf Numaralarının Sırası ve Tekrar
- 6. Okuma Önerileri
- 7. Tablo Hazırlama
- 8. Metin, Tablo ya da Şekil
- 9. Tablo ve Şekil Karşılaştırması
- 10. Grafikler ve Araçlar
- 11. Değişken Sayısına Göre Grafik
- 12. Grafik Formatları
- 13. Grafik Özellikleri
- 14. Kötü Grafik Örnekleri ve Grafik Kombinasyonları
- 15. Kaynakça Formatları ve Dergi Kurallarına Uyum
- Örnek Sorular
- Dersin Toparlaması

## 1. Atıf Neden ve Neye Yapılır?

Önceki derslerde akademik metnin dili, İngilizce gramer ve içeriğin uygunluğu konuşulmuştu. Bu derste metnin biçimsel tarafına geçiliyor: atıf (citation) nasıl yapılır, tablolar ve grafikler nasıl hazırlanır.

Atıf yapmanın ilk şartı, atfa değer bir kaynağın olmasıdır. Bu kaynak çoğunlukla bir dergi makalesi ya da konferans bildirisidir. Bu türlerde de seçici olmak gerekir: SCI ya da SCI-Expanded gibi kabul görmüş, hakemli dergilerdeki yayınlar tercih edilir. Öne çıkan yayınevlerinin kitaplarına da atıf yapılabilir.

Bunların dışında istatistiksel bir veri ya da bir görsel de kaynak gösterilebilir. Bunlar genellikle bir web sayfasında bulunur; o durumda sayfanın adresiyle, uygun biçimde kaynak verilir. Örneğin "TÜİK'e göre şu yılda Türkiye'deki hayvan üretimi şu düzeye ulaşmıştır" denecekse bu bilginin kaynağı TÜİK'tir. TÜİK'in basılı bir yayını olsa da çoğu zaman erişilmez; TÜİK'in sayfasını göstermek yeterlidir. İstatistikleri kendi sayfasında toplayan, bazen ücretli sunan siteler de vardır; Statista bunlardan biridir ve pek çok ürün ya da araştırmaya ait istatistik orada bulunur. Bunlara da atıf yapılabilir.

Bir olguyu ya da ifadeyi anlatırken ona dayanak göstermek yayının güvenilirliğini ve bilimselliğini artırır. Ama kaynak, kaynak göstermiş olmak için gösterilmez. "Bu çalışmada bin kaynak gösterdim" demek bir değer değildir; o bin kaynağın gerçekten gerekli olup olmadığı sorgulanmalıdır. Her cümleye bir kaynak koymak da gerekmez.

Kaynak, gerekli olan yerde gösterilir. Bir kullanım şekli şudur: derin öğrenmeyle ilgili bir çalışmada Levenberg-Marquardt algoritması birkaç cümleyle kısaca açıklanır, ayrıntısını öğrenmek isteyenler için bir kaynak verilir. "More detailed information can be obtained from [x]" gibi bir cümle bu iş için yeterlidir.

Bir başka kullanım geniş literatürle ilgilidir. Bir survey makalesinde yüzlerce kaynak taranmış olabilir. Bu yüzlerce kaynağın hepsini kendi çalışmanızın literatür bölümünde anlatırsanız çalışmanız neredeyse bir survey'e döner. Bunun yerine çalışmanıza en yakın 3-4 çalışma anlatılır, daha kapsamlı analizler için "şu survey'de bulunabilir" denip o survey'e atıf yapılır.

## 2. Atıf Biçimleri ve Dergi Şablonları

Fen bilimlerinde atıflar genellikle köşeli parantez içinde numarayla gösterilir: [1], [2], [3]. Sosyal bilimlerde ise A1, A2, A3 gibi gösterimler ya da yazar adı ve yılı birlikte yazan biçimler, örneğin (A, 2020), kullanılır (ekrandan, 00:20:00).

Bizim hangi biçimi tercih ettiğimizin aslında pek anlamı yoktur. Bir makale ya da bildiri yazılacaksa o dergi ya da konferansın biçimine uyulması gerekir; dergi hangi stili istiyorsa atıflar o stilde yapılır.

Günümüzde dergilerin LaTeX şablonları vardır; tez şablonuna benzer şekilde çalışırlar. Yazar metni yazar ve `\cite` komutunu kullanır; şablon atıfları derginin stiline göre kendisi biçimlendirir. Word kullanılıyorsa bu işlerin hepsi yazara kalır.

## 3. Slayttaki Atıf Kuralları

### 3.1 Yalnız önemli ve yayımlanmış kaynaklar

Slayttaki ilk kural, kaynakçada yalnız önemli ve yayımlanmış kaynakların listelenmesidir (ekrandan, 00:10:00):

- Yayımlanmamış veri, özet (abstract), tez ve benzeri ikincil malzemeler kaynakça (References ya da Literature Cited) bölümünü doldurmamalıdır.
- Böyle bir kaynak gerçekten zorunluysa metin içinde parantezle ya da dipnot olarak verilebilir.
- Yayına kabul edilmiş bir makale, dergi adı ve ardından "In press" yazılarak kaynakçada listelenebilir.
- Son kontrol olarak metinde atıf yapılan her kaynağın kaynakçada yer aldığından ve kaynakçadaki her kaynağa metinde bir yerde atıf yapıldığından emin olunmalıdır.

### 3.2 Özensiz atıf ve "handwaving reference"

Slayttaki ikinci kural özensiz (slipshod) atıf yöntemlerinden kaçınmaktır (ekrandan, 00:15:00). Yaygın bir biçimi "handwaving reference"tır: okur, Smith'in ne bulduğu ya da Smith'in sonuçlarının yazarın sonuçlarıyla nasıl ilişkili olduğu hiç söylenmeden "Smith's elegant contribution" gibi bir ifadeye yönlendirilir. Bir kaynak atfa değerse okura nedeni söylenmelidir.

Hoca tahtada bir örnek çizdi: bir bilgi verilip arkasından [1, 2, 3, 4, 5, ...] diye sıralanan numaralar, belki de 8-9 cümlelik bir metnin sonuna eklenmiş kaynaklar. Bu durumda okur, sanki bütün kaynakların yazılanların hepsini yapmış olduğunu anlar. Kaynaklar ilgili cümlelerle birlikte gösterilir ve bir ifadenin arkasına genellikle bir, en fazla iki kaynak konur.

Sosyal bilimlerde durum biraz farklıdır. Hukuk, iktisat ve siyaset bilimi gibi alanlarda çok kaynak gösterilir; bir olguyu birden fazla kişi birbirine çok yakın biçimlerde ifade etmişse birden fazla kaynak verilebilir. Ama fen bilimlerinde bir paragraf yazıp sonuna bir sürü kaynak numarası eklemek doğru değildir.

### 3.3 Önceki yazarları aşağılamamak

Önceki çalışmaların yazarlarına hakaret edilmez, onları küçümseyen ifadeler kullanılmaz. Slayttaki örnek (ekrandan, 00:15:00):

- "Smith (1997) did not study..." demek muhtemelen kabul edilebilir.
- "Smith (1997) totally overlooked..." ya da "Smith (1997) ignored..." demek kabul edilmez.

Hoca bunu tahtada A kişisi üzerinden anlattı: "A kişisi yalnız X, Y ve Z'yi çalışmıştır; biz T'yi çalışacağız" demek, A'nın T'yi çalışmadığını zaten söyler ve en kibar yoldur. "Çalışmamıştır" demek de olabilir. Ama "görmezden gelmiş", "ihmal etmiş", "üstüne düşmemiş" gibi fiiller atıf yaparken kullanılmamalıdır. Örnekte yazar-yıl biçimi kullanılmış, ama aynı kural numaralı biçim için de geçerlidir.

### 3.4 Bütün atıfları cümle sonuna koymamak

Üçüncü kural, atıfların hepsini cümlenin sonuna yığarken dikkatli olmaktır. Slayttaki örnek (ekrandan, 00:15:00):

- Kötü: "We have examined a digital method of spread-spectrum modulation for multiple-access satellite communication and for digital mobile radiotelephony.[1][2]"
- İyi: "We have examined a digital method of spread-spectrum modulation for use with Smith's development of multiple-access communication[1] and with Brown's technique of digital mobile radiotelephony.[2]"

İlk cümlede bir bağlaçla iki ayrı iş anlatılmıştır ve iki kaynaktan hangisinin hangi işle ilgili olduğu belli değildir. İkinci cümlede her kaynak ilgili ifadenin hemen yanındadır. Kaynak göstermek için noktayı beklemek gerekmez; metin içinde de kaynak verilebilir.

## 4. Yaltaklanma Amaçlı Atıf ve Hakem Önerileri

Akademide hastalıklı bir durum olarak şu da görülür: makale gönderilecek derginin o konuda daha önce yayımladığı çalışmalar araştırılır ve onlara atıf yapılır. Derginin editörleri ya da hakemleri önceden biliniyorsa onlara atıf yapılır, üstelik "öyle bir çalışma yapmışlar ki..." gibi övgü dolu cümlelerle. Bu, editöre ve hakemlere "sizi biliyorum, beni kabul edin" diye el sallamak gibidir. Böyle atıf yapılmamalıdır.

Bu konunun hakem tarafındaki karşılığı şudur. Dergiye gönderilen bir çalışmaya majör ya da minör revizyon verilebilir ve hakemden şöyle bir yorum gelebilir: "Literatür çalışması yapmışsın, şu kaynakları göstermişsin, ama şu kaynak da var; onu da literatüre ekleyip çalışmanı buna göre değerlendirebilirsin." Bu yorumun iyi niyetli mi kötü niyetli mi olduğu derste soruldu (Örnek Sorular, soru 1).

**Soru:** Böyle bir hakem yorumu iyi niyetli midir? **Cevap (bir öğrenci):** Yorumuna göre değişir. Hakemlerden biri kendi makalesini öneriyorsa art niyet olabilir; o topluluktaki insanlardan birini öneriyorsa topluluğu ön plana çıkarma çabası olarak da algılanabilir.

Hoca cevabı onayladı ve iki durumu ayırdı. Hakem konuya hakimse ve literatürde, sizin çalışmanızdan daha değerli ya da daha yüksek başarı elde eden bir çalışma olduğunu düşünüyorsa, "bunu dikkate alarak çalışmayı yapman gerekir" demesi mantıklı ve makuldür. Ama önerilen kaynaklar derginin editörlerine, hakemlerine ya da onların yakın çevresine ait olabilir; hoca bunun insan gerçekliği olarak maalesef görüldüğünü söyledi.

Hakem gerekçe göstermeden "şu çalışmaları da cite edin" diyorsa bir art niyet olup olmadığına dikkat etmek gerekir. Ardından önerilen çalışmanın gerçekten sizin çalışmanızdan üstün nitelikte olup olmadığına bakılır. Değilse cevap yazısında "zaten bunlardan daha iyilerini taradım" denebilir. Bu bazen karşılıklı bir sürtüşmeye dönüşebilir. Hoca bu tür, birilerine gönderme yapan referansları da "handwaving reference" kavramıyla ilişkilendirdi.

## 5. Atıf Numaralarının Sırası ve Tekrar

Numaralı stilde atıflar metin boyunca genellikle artarak ilerler: 1, 2, 3, 4... Şablonlar bunu kendiliğinden sağlar.

Bir cümle yazılıp 1 numaralı kaynağa atıf yapıldığını düşünelim. Metin devam eder, arada başka kaynaklara atıf yapılır. Beş altı sayfa sonra, benzer bir cümle için 1 numaralı kaynağa yeniden atıf yapılmaz. Şu olabilir: 1 numaralı kaynak kapsamlıdır ve içinde başka bir noktayla ilgili bir kısım vardır; o kısım için yeniden atıf yapılabilir.

Literatür taramasındaki genel kalıp cümle şudur: "X ve arkadaşları şu yöntemi kullanarak bu problemi ele almış ve şu başarıyı elde etmiştir." Bu söylendikten sonra, özellikle sonuçlar (results) bölümünde "1 numaralı kaynaktaki yazarlar şunu kullanarak şu başarıyı elde etmişti, ben de bunu elde ettim" diye aynı bilgiyi tekrar etmenin anlamı yoktur. Ama "1 numaralı çalışmada ayrıca şu yöntem de önerilmiştir ve biz de buna göre şunu önerdik" denebilir.

Metin içinde 1 numaralı kaynaktan sonra 10, sonra 8, sonra 2 numaralı kaynağın geldiği bir sıra ise hiç olmamalıdır. Bu hata özellikle Word kullananlarda görülür: kaynakça metnin sonuna eklenip elle numaralandırılır, sonra numaraları değiştirmek zor geldiği için metin içinde karışık bir sıra oluşur; Word'ün biçimi de kolayca kayar. LaTeX'te `\cite` kullanıldığında numaralandırma otomatik olarak yukarıdan aşağıya artan biçimde düzenlenir. Aynı kaynak yeniden anıldığında aynı numarayı alır, bunda sorun yoktur; yeter ki iki atıfın bağlamı mantıksal olarak aynı şeyi tekrar etmesin.

## 6. Okuma Önerileri

Hoca, bilimsel yazım üzerine bir kitabın Türkçe çevirisini öğrencilerle paylaştığını, bunun yıllar önce yapılmış kaliteli bir çeviri olduğunu söyledi. Kitabın İngilizce aslının da okunmasını önerdi: yayınlar İngilizce yazılacağı için Türkçesi konuyu ve ayrıntıları anlamak için, İngilizcesi ise yazım için faydalıdır.

Ana dili İngilizce olmayan yazarlar için de kitaplar gösterildi. Bunlar gramer açısından yapılan yanlışları ve doğru yazım stillerini örneklerle anlatır. Akademik metinlerde "sokak İngilizcesi" kullanılmamalıdır; İngilizceyi ikinci dil olarak kullanan (ESL) araştırmacılar çoğu zaman akademik dile yeterince hakim olmadığından bu kitaplardan faydalanabilir. Adı geçen kitaplardan bazıları "Science Research Writing" ve "How to Write and Publish a Scientific Paper"dır.

> **Ek bilgi (derste anlatılmadı):** Slaytlardaki "handwaving reference", "Smith's elegant contribution", "Table 4" ve "do not construct a table unless repetitive data must be presented" ifadeleri büyük olasılıkla Robert A. Day'in "How to Write and Publish a Scientific Paper" kitabından alınmıştır. Kitabın sonraki baskıları B. Gastel ile ortak yazılmıştır.

## 7. Tablo Hazırlama

Bir makale ya da bildiride tablo, grafik, resim ve metin bulunur. Tablo, verileri satır ve sütunlar hâlinde göstermenin aracıdır. Tablolarda genellikle istatistiksel sonuçlar ve başarım sonuçları görülür.

### 7.1 Temel kural

Slayttaki kural şudur (ekrandan, 00:30:00): tekrar eden verinin sunulması zorunlu değilse tablo kurulmaz. Bu genel kuralın iki gerekçesi vardır:

- Birincisi, elinizde laboratuvar defterinde duruyor diye yığınla veriyi kusmak iyi bilim değildir; yalnız örnekler ve kırılma noktaları verilmelidir.
- İkincisi, tablo basmanın maliyeti metne göre çok yüksektir ve bilimsel literatürün üretimine katılan herkes bu maliyeti düşünmelidir.

Tablo yer kaplar ve çok parametre varsa düzenlemesi zordur. Bu yüzden her sonucu tabloya aktarmamak gerekir.

### 7.2 Cümleyle söylenebilecek bilgi

Hoca örnek olarak yapay sinir ağlarını (YSA) verdi. YSA'nın türleri vardır: tek katmanlı algılayıcı (single layer perceptron), çok katmanlı algılayıcı (multilayer perceptron), ileri beslemeli ağ (feedforward network), yinelemeli sinir ağı (recurrent neural network) vb. Bu türler metinde yazılabilir; "YSA türleri" diye bir ya da iki sütunlu bir tablo kurmak makalede hoş durmaz. Kitaplarda "YSA türleri ve kullanıldıkları alanlar tabloda verilmiştir" gibi tablolar görülebilir. Ama bir makalenin ya da bildirinin amacı YSA türlerini tanıtmak değil, YSA hakkında özet bilgi verip onun nasıl kullanıldığını anlatmaktır; bunun için ayrı bir tablo gerekmez.

### 7.3 Kötü tablo örnekleri

Slaytta kötü tablo örnekleri gösterildi. İlkinde havacılıkla ilgili bir konuda bir organizmanın gelişimi üzerine etkiler araştırılmış, sıcaklık ve deney sayısı tabloya konmuştur. Bu tablo aslında tek bir cümleyle rahatça ifade edilebilir: sıcaklık sütunu değişmiyor, deney sütunu değişmiyor, yani tabloda kendini tekrar eden gereksiz alanlar var. Değerler değişseydi ya da iki değişken arasında bir ilişki gösterilecek olsaydı tablo anlamlı olabilirdi. Bunun yerine "24 derecede gelişime dair bir kanıt yoktur; ciddi gelişim şu koşullarda görülür" gibi bir cümle kurmak daha doğrudur. <!-- BELİRSİZ: bu örnek tablonun ve önerilen cümlenin tam metni karelerde yok; altyazıdan genel hatlarıyla aktarıldı. -->

İkinci örnekte öğrenci adı, bölüm kimliği ve bölüm adı aynı tabloda yer alır. Bölüm kimliği ile bölüm adı birbirine bağımlıdır: 1 her zaman bilgisayar, 2 her zaman elektroniktir. Birbirine bağımlı iki veriden biri kaldırılır. Veritabanındaki normalizasyon da aynı fikre dayanır; tabloda da birbirini tekrar eden veri olmamalıdır.

Üçüncü örnekte birkaç bakteri türünün oksijenli ya da oksijensiz koşullarda üreyip üremediği bir tabloyla verilmiştir. Bu bilgi de bir cümleyle anlatılabilir ve cümlenin sayfada kapladığı yer tablonunkinden çok azdır. <!-- BELİRSİZ: tür adları ve cümlenin tam metni karede görünmüyor. -->

**Soru:** Yer bu kadar önemli mi? **Cevap:** Evet. Bildiriler çoğunlukla belli bir sayfa sınırı koyar (hocanın örneğinde 4 sayfa), makaleler de (örnekte 10 sayfa). Deneysel bulgulara emek harcanmıştır ve onlara yer kalmalıdır. Bu yüzden tablolar küçültülmeli, bir cümleyle söylenebilecek şeyler için tablo kurulmamalıdır.

### 7.4 Her sayısal veri tabloya konmalı mı?

Slaytta "All numerical data must be put in a table!?" sorusu ve örnek olarak "Table 4. Bacteriological failure rates" verilir (ekrandan, 00:35:00):

| | Nocillin | K Penicillin |
|---|---|---|
| Başarısızlık / toplam (yüzde) | 5/35 (14)$^a$ | 9/34 (26) |

Dipnot: "a: Results expressed as number of failures/total, which is then converted to a percentage (within parentheses). P = 0.21."

Hoca bu tablonun sorunlarını şöyle sıraladı:

- Aynı bilgi iki kez verilmiştir: 5/35 ile (14) aynı şeydir. Yalnız %14 ya da 0.14 yazmak daha mantıklıdır.
- Açıklama dipnota bırakılmıştır. İnsanlar tabloya baktığında dipnotları genelde okumaz, bulgulara bakar (en başarılı sonuç çoğunlukla kalın yazılır). Bu tabloda ise ne olduğunu anlamak için dipnota gitmek zorunludur.
- Tablo tek satırdan oluşuyorsa tablo olarak konmasına hiç gerek yoktur.
- Dipnotun sonunda sonuçların istatistiksel olarak anlamlı olmadığı (P = 0.21) öğrenilir.

Slayta göre bu veri yayımlanmaya değerse Sonuçlar bölümünde tek bir cümle yeterlidir: "The difference between the failure rates — 14% (5 of 35) for nocillin and 26% (9 of 34) for potassium penicillin V — was not significant (P = 0.21)."

Oranlar python ile kontrol edildi: $5/35 \approx 0.143$ yani yaklaşık %14, $9/34 \approx 0.265$ yani yaklaşık %26.

> **Ders sonrası not:** Hoca anlatırken bir yerde oranı "5 bölü 34" diye okudu; slayttaki değer 5/35'tir (Nocillin), 9/34 ise K Penicillin içindir.

## 8. Metin, Tablo ya da Şekil

Bir bilgiyi veren şeyi tabloya dökmek çok anlamlı değildir. Slayttaki bir örnekte hasta sayıları ve durumları tabloya konmuştur; bu basit, tipik bir hatadır ve bilgi doğrudan metin içinde söylenebilir. Yer kaplayacak şeyler koymak yerine deneysel bulgulara yer verilmelidir. Bilinen literatür bilgileri gerekiyorsa kaynak gösterilerek metin içinde verilir. <!-- BELİRSİZ: bu slaydın tablosu karelerde yok. -->

> **Hocanın vurgusu:** Metinde verilen bir veri tabloda ya da şekilde verilmez. Bunların üçlü ya da ikili kombinasyonları olmaz; yalnız birini seçmek yeterlidir.

Seçim yapılırken metindeki yer dikkate alınır. Bilgi metinle rahatça ifade edilebiliyorsa çok yer kaplayan tablo ve şekilden kaçınılır. Hocanın kendi deneyimine göre tablo, büyük ölçüde kendi bulduğumuz deneysel bulguları sunmak ve bunlar üzerinden küçük yorumlar yapmak içindir.

Literatür özeti için de bazen tablo verilir. "X ve arkadaşları A yöntemini kullandı, %B başarı elde etti; Y ve arkadaşları C yöntemini kullandı, %D başarı elde etti" gibi bilgiler bir tabloda, her satırın yanına kaynağı konarak sunulabilir. Bazı dergiler editöre mektup (letter) gibi yalnız iki sayfa kabul eden türler yayımlar; uzun paragraf yazacak yer yoksa ama 20-30 çalışmalık bir literatür taraması verilecekse bu yol işe yarar. Sonuç olarak metin, tablo ya da şekilden hangisinin seçileceği, sunulacak bilginin türüne ve boyutuna göre değerlendirilir.

## 9. Tablo ve Şekil Karşılaştırması

Slaytta aynı deneysel sonucun tablo ve çizgi grafik hâli yan yana gösterildi (ekrandan, 00:40:00). Tablo, tedavilere göre belirli haftalardaki negatif kültür yüzdelerini verir:

| Tedavi | 2 hafta | 4 hafta | 6 hafta | 8 hafta |
|---|---|---|---|---|
| Streptomycin | 5 | 10 | 15 | 20 |
| Isoniazid | 8 | 12 | 15 | 15 |
| Streptomycin + Isoniazid | 30 | 60 | 80 | 100 |

Grafikte y ekseni 0-100 arasındadır; Streptomycin mavi, Isoniazid turuncu, birleşik tedavi gri çizgiyle gösterilir.

Hoca hangisinin seçileceğini sordu (Örnek Sorular, soru 2). Bir öğrenci grafiği seçeceğini, etkinin grafikte daha iyi anlaşıldığını söyledi. Hoca bunun üzerine grafiğe bakarak 6. haftadaki mavi ve turuncu serilerin değerini sordu; öğrenci "15-16 falan" dedi. Tabloda ise iki değer de kesin olarak 15'tir.

**Soru:** Burada kendi çalışmamızın sonuçlarını mı veriyoruz? **Cevap:** Evet, bunlar deneysel bulgulardır: bir algoritma geliştirilmiş ve bir başarı sonucu elde edilmiştir; bu sonuçlar onları gösterir.

Hocanın değerlendirmesi şudur: bu örnekte tablo her şeyi daha kesin anlatır. Grafikte gri seri 30, 60, 80 ve 100 gibi yüksek değerlerden oluşur ve grafik alanını kaplar; diğer iki seri aşağıya bastırılır, alan daralır ve değerleri net okunmaz ("bu 10 mu, 9 mu, 11 mi?"). Bu etki Excel'de kolayca denenebilir: yüksek değerli seriler düşük değerli serileri bastırır. Elbette tablodan daha çok bilgi veren bir figür varsa figür tercih edilir; burada kesin bir kural söylemek mümkün değildir.

Daha önce metin ile tablo/şekil arasında seçimde yer kazancı ölçüt olarak verilmişti. Tablo ile şekil çoğu zaman aynı yeri kaplar; bu ikisi arasında seçim yaparken dikkat edilecek ölçüt anlaşılabilirliktir: okur sonucu ne kadar kolay ve kesin anlayabilir?

## 10. Grafikler ve Araçlar

Grafik aslında bir görüntüdür. "Bir resim bin kelimeye bedeldir" sözü gerçek hayatta doğrudur, ama akademik metinde okura "resme bak, anla" denemez; grafikteki bilgi metinde de yorumlanmalıdır. Grafikler görsel argümanlardır ve okurun görsel algısına hitap eder.

LaTeX ortamında tablo oluşturmak biraz zordur. Daha önce paylaşılan bir videoda `tabular` ortamıyla satır ve sütunların, birleştirilmiş hücrelerin adım adım nasıl yazıldığı gösterilmişti. Bunun yerine "LaTeX Table Generator" gibi çevrim içi araçlar kullanılabilir: tablo arayüzde düzenlenir, kenarlıklar ayarlanır, "generate" ile kod üretilip kopyalanır. Var olan LaTeX tablo kodu bu araca içe aktarılıp düzenlenebilir ve yeni kod tekrar metne konabilir. Bu araçların HTML üretme seçenekleri de vardır. Hoca LaTeX'in bir programlama dili olmadığını, bu yüzden kodunun doğrudan üretilebildiğini söyledi.

> **Ek bilgi (derste anlatılmadı):** LaTeX büyük olasılıkla teknik olarak Turing-tam bir makro dili sayılır; ama tablo kodu gibi biçimlendirme komutları bildirimsel yapıda olduğu için araçlarla kolayca üretilebilir.

Grafikler için genellikle programlama kütüphaneleri kullanılır:

- Python'da Matplotlib ve Seaborn,
- MATLAB'in kendi çizim arayüzü.

NumPy ise sayısal işlemler için kullanılan bir kütüphanedir, doğrudan çizim için değildir. Bu konunun genel adı veri görselleştirmedir (data visualization).

## 11. Değişken Sayısına Göre Grafik

Hoca bilerek eksik bir soru sordu (Örnek Sorular, soru 3): bir x değişkeni ve bir y değişkeni var, ikisi de sayısal (örneğin 3'e karşı 8, 4'e karşı 15); bunların arasındaki değişimi göstermek için nasıl bir grafik çizilir?

Sorulması gereken soru, "x ile y arasında nasıl bir ilişki var?" sorusudur. Örneğin x bir partinin ya da adayın numarası, y de ona verilen oylarsa x aslında bir kategoridir ve hocanın deyişiyle histogram türünden bir grafik kullanılabilir. x bağımsız, y ona bağlı bir değişkense, yani bir fonksiyon söz konusuysa, bir eksende x, diğerinde y olan bir fonksiyon grafiği ($y = f(x)$) çizilir. Bu iki boyutlu bir grafiktir.

> **Ders sonrası not:** Hoca kategorik x (aday) ile y (oy) için "histogram" dedi. Kategorilere karşı sayıları gösteren grafik büyük olasılıkla sütun (bar) grafiğidir; histogram ise sürekli bir değişkenin aralıklara düşen frekanslarını gösterir.

Üç sayısal değişken (x, y, z) olursa grafiğin boyutu üçe çıkar ve üç boyutlu bir grafik çizilir. Değişkenlerden biri kategorik olursa durum değişir.

Dört sayısal değişken olduğunda iş zorlaşır. Sürekli veride iki ayrı üç boyutlu şekil çizmek de çözüm değildir. Dört ve daha fazla boyutlu veriler için farklı teknikler vardır. Bunlardan biri Chernoff yüzleridir (ekrandan, 00:50:00). Ekranda ABD eyaletlerine göre çizilmiş Chernoff yüzleri gösterildi. Bu teknikte yüzün her özelliği bir değişkeni temsil eder: gözün yarıçapı bir parametre, burnun uzunluğu bir parametre, ağzın uzunluğu bir parametre, kafanın biçimi bir parametre; kaşlar beşinci ve altıncı parametre olabilir. Böylece beş altı değişkenli bir durum tek bir görselde gösterilebilir. Yüksek boyutlu verinin görselleştirilmesi artık veri biliminin alt dallarından biri sayılabilecek ayrı bir alandır; gerektiğinde oradaki yöntemlere başvurulur.

## 12. Grafik Formatları

### 12.1 Yakınlaştırma ve bozulma

Hoca bir makale PDF'i açtı. Makale biyoinformatik alanındaydı ve kaynakları numarayla gösteriyordu. Makalede veri kümelerinin özetini veren bir tablo vardı; bu bilgiyi cümleyle yazmak çok zor olduğu için tablo yerindeydi ve bir tür literatür özeti işlevi de görüyordu.

PDF'teki şekle yaklaştırıldığında ayrıntılar çok bozulmuyordu; makale büyük olasılıkla LaTeX ile yazılmıştı. Karşılaştırma için bir ekran görüntüsü alınıp yaklaştırıldığında ise bozulmalar açıkça görüldü. Görselleştirmenin biçimi kadar kullanılan dosyanın formatı da önemlidir, çünkü sunulan şey okura bu formatta ulaşır.

### 12.2 Formatlar

Makalelerde çoğunlukla PNG, JPEG, TIFF ya da EPS kullanılır. Slayttaki tanımlar şöyledir (ekrandan, 00:55:00):

- **EPS:** Bir PostScript (.PS) dosyasıdır. 2B vektör grafikler, bitmap görüntüler ve metin içerebilir; bitmap biçiminde gömülü bir önizleme görüntüsü barındırır. EPS dosyaları başka bir PostScript belgesinin içine de yerleştirilebilir. LaTeX'te desteklenir.
- **TIFF (Tag Image File Format):** Raster (bitmap) görüntülerin, tarayıcı görüntüleri de dahil, uygulamalar arasında değiş tokuşu için yaygın bir formattır.
- **JPG/PNG:** PNG (Portable Network Graphics) kayıpsız sıkıştırmayı destekleyen bir raster formattır. GIF'in yerine geliştirilmiş, patentsiz bir format olarak ortaya çıkmıştır ve internette en yaygın kayıpsız görüntü sıkıştırma formatıdır.

Vektörel grafikte ne kadar yaklaştırılırsa yaklaştırılsın görüntüde bozulma olmaz; yaklaşılan yer en net hâliyle görülür. Raster grafikte ise görüntünün içinde yalnız sayılar (piksel değerleri) vardır; yaklaştırıldıkça bu değerler bulanıklaşır ve kötü bir görüntü oluşur. Hoca görüntü üzerinde interpolasyonun kendi başına önemli bir araştırma konusu olduğunu da belirtti.

> **Ders sonrası not:** Hoca vektörel grafikte yaklaştırınca arkada "matematiksel bir dönüşümle sürekli interpolasyon" yapıldığını söyledi. Vektörel grafik büyük olasılıkla daha doğru biçimde şöyle açıklanır: görüntü piksel olarak değil, çizgi ve eğri gibi geometrik tanımlar olarak saklanır ve her yakınlaştırmada bu tanımlardan yeniden çizilir; interpolasyon raster görüntüyü büyütürken kullanılır.

Raster formatlar her durumda kötü değildir. Görsel sayfada küçük yer kaplıyorsa ve basılı hâli kötü görünmüyorsa sorun yoktur. Ama görselde çok sayıda nesne ve ayrıntı varsa ve bunların ayırt edilebilmesi önemliyse, özellikle internetteki elektronik kopyada yaklaştırınca bozulan bir görüntü iyi değildir; o durumda EPS gibi vektörel formatta görsel üretmek gerekir. JPG, PNG ya da TIFF gibi raster formatları vektör formatına çeviren, çevrim içi ve ücretsiz araçlar vardır.

## 13. Grafik Özellikleri

### 13.1 Grafik türü ve araç seçimi

Format belirlendikten sonra hangi grafik türünün kullanılacağı seçilir; kullanılan programlama dili ya da aracın sunduğu türlerden uygun olan alınır. Excel pek çok kişinin kullanmak isteyeceği bir araçtır ve çoğunlukla sorun çıkarmaz. Ama Excel'de biraz önce görülen sorun çok yaşanır: yüksek değerli bir seri eklendiğinde aşağıdaki serilerin netliği kendiliğinden kaybolur. Elle düzeltilmeye çalışılınca grafik sağdan soldan sıkışmış ya da yukarıdan uzamış görünür; bir insan yüzünü sıkıştırınca olduğu gibi. Hoca bu yüzden programlama araçlarının ve kütüphanelerinin kullanılmasını önerdi: zaten kod yazılıyor, elde edilen bulgular kodla görselleştirilebilir.

### 13.2 Şekil yazısı, eksenler ve lejant

Hangi grafik seçilirse seçilsin şunlara dikkat edilir:

- Şeklin bir şekil yazısı (caption) olur; şekilde neyin anlatıldığı orada görülür.
- x ekseninin ve y ekseninin neyi gösterdiği yazılır.
- Renklerin (sarı ne, yeşil ne) ne anlama geldiğini gösteren bir lejant bulunur.
- Histogram benzeri bir grafikte aralıkların nasıl seçildiği belirtilir.

Histogram, bir veri kümesinde hangi değerin ne kadar tekrar ettiğini gösterir ve aralıklarla çizilir. Örneğin öğrenci notları için "0 alan kaç kişi, 1 alan kaç kişi, 33 alan kaç kişi" denmez; 0-5, 5-10 gibi aralıklar kullanılır. Bu aralıklar düzgün seçilmelidir: 0-5 aralığından sonra 6-15 aralığına geçmek gibi düzensiz aralıklar akademik metinlerde tercih edilen bir görselleştirme değildir. Akademik metinlerde düzgün, sistemli ve tek biçimli (uniform) bir yapı istenir. Başka bir bakış açısı gerekiyorsa o başka bir grafikte gösterilir.

### 13.3 Konum ve boyut

Slayttaki kurallar şöyledir (ekrandan, 01:00:00):

- **Konum ve boyut:** Grafiğin bir sütunun ya da sayfanın genişliğiyle sınırlı olduğu unutulmamalıdır. Şekiller ilgili metne olabildiğince yakın yerleştirilmelidir.
- **Çizgi türleri:** Tek bir eğri varsa referans noktaları için açık daireler kullanılır; ikinci eğri için açık üçgenler, üçüncü için açık kareler, dördüncü için dolu daireler vb. Daha fazla simge gerekiyorsa bir grafikte büyük olasılıkla çok fazla eğri vardır ve grafiği ikiye bölmek düşünülmelidir.
- **Çizgi kalınlığı:** Çizgilerin basıldığında görünür olduğundan emin olunmalıdır.

Sayfa sayısı sabittir ve bilgisayar mühendisliğinde çalışılan makaleler genellikle iki sütunludur. Bir şekil sütun genişliğini aşamaz; ya o sütuna sığdırılır ya da sayfanın başında veya sonunda belli bir bölüm tek sütuna indirilerek şekle yer açılır. Gerekirse şekil bölünür ve birden fazla şekil çıkarılıp birbiriyle ilişkilendirilir.

### 13.4 Metinden şekle ve tabloya atıf

Konulan şekle ve tabloya metin içinden atıf yapmak gerekir. Özellikle Türkçe yayınlarda çok görülen bir hata "aşağıdaki resimde görüldüğü gibi" demektir. Bulunulan noktadan yayının sonuna kadar her şey "aşağıdadır"; hangi şekil ya da tablonun kastedildiği açıkça söylenmelidir. Bu yüzden tablo ve şekillerin numaraları vardır: Tablo 1, 2, 3; Şekil 1, 2, 3. "As shown in Figure 1", "as shown in Table 3", yani "Tablo 3'te görüldüğü gibi" denir. Denklemler için de aynı kural geçerlidir: "aşağıdaki denklemde" değil, "as shown in Equation 5", yani "5 numaralı denklemde görüldüğü gibi" yazılır.

> **Hocanın vurgusu:** Şekil, tablo ve denklemlere her zaman numarasıyla atıf yapılmalıdır; "aşağıdaki" ya da "yukarıdaki" gibi ifadeler kullanılmamalıdır.

### 13.5 Çizgi türü, alt grafik ve eksen aralığı

Çizgiler soluk değil, net olmalıdır. Birden fazla çizgi varsa ve hepsi düz çizgiyse bir noktadan sonra anlaşılırlık düşer. Biri düz, biri noktalı, biri kesikli çizgiyle çizilerek seriler ayrılabilir.

Çizim kütüphanelerinde alt grafik (subplot) kavramı vardır. Tek bir grafik yerine, aynı pencere ya da görsel üzerinde birbirinden bağımsız birden fazla grafik çizilir; her birinin kendi x ve y ekseni vardır. İki sütunlu sayfalarda geniş bir şekil sığmıyorsa alt grafiklere bölünerek sığdırılabilir. Bu durumda örneğin Şekil 1'in (a), (b) ve (c) parçaları olur.

Eksenler arasındaki aralık da önemlidir. Örneğin y değerleri 0 ile 70 arasındaysa en üst değer 80 civarında tutulur. Bunu 100 yaparsanız grafik küçülür: aslında bir ölçekleme yapılmış olur, veri daha dar bir alana sıkışır ve görüntü kötüleşir. Kütüphaneler y eksenini varsayılan olarak 0-100 aralığında ayarlıyor olabilir, ama görüntüyü netleştirmek için bunu 80'e çekmek mümkündür. x ekseni için de benzer ayarlar yapılabilir. Bunların hepsi kodla ayarlanabilir.

## 14. Kötü Grafik Örnekleri ve Grafik Kombinasyonları

### 14.1 İki kötü grafik

Slaytta "Examples of Bad Graphics" başlığıyla iki grafik karşılaştırıldı (ekrandan, 01:05:00). İkisinde de 1-4 arasındaki x değerleri için dokuz seri (Series1-Series9) aynı grafikte, renkli çizgilerle çizilmiştir. Birinci grafiğin y ekseni 0'dan 120'ye, ikinci grafiğinki 0'dan 100'e kadar gider. Hoca hangisinin daha kötü olduğunu sordu (Örnek Sorular, soru 4).

Öğrencilerden gelen cevaplar şöyleydi:

- Görünüm açısından çok fark yok; ikincide birkaç değer üstte çok farklı bir noktaya gittiği için grafik büyümüş görünüyor.
- Birincisi daha kötü: 80'e kadar gelen çizimler daha küçükmüş gibi görünüyor, grafiğin üst tarafında boşluk var ve bu algı yanılgısına yol açıyor. Birincinin üst sınırı 120, ikincininki 100'dür.

Hocanın değerlendirmesi: ikisi de kötüdür, çünkü bu kadar çok seri tek bir grafikte gösterilmez. Gerekçeler:

- Dokuz seri birbirine girmiştir, anlaşılırlık düşüktür.
- Hepsi aynı çizgi biçimindedir, anlaşılırlık düşüktür.
- Kesişim noktalarında hangi çizginin hangisi olduğu belli değildir.

Birinci grafikte ayrıca eksen gereksiz yere 120'ye uzatıldığı için çizgiler aşağıya sıkışmış, bastırılmıştır; hoca bunu bir fotoğrafa ölçekleme yapıp kafayı komik hâle getirmeye benzetti. Sonuçta ikisi de kötüdür, ama ikinci grafik birinciye göre nispeten daha iyidir.

### 14.2 Grafik kombinasyonları

Grafiklerin kombinasyonu da alt grafik fikrine dayanır: farklı grafikler 2x2 ya da 4x1 gibi alt alta veya ızgara (grid) biçiminde birlikte çizdirilebilir. Hangi düzenin seçileceği tamamen makalede kullanılan sayfanın yapısına bağlıdır. Dergi ya da konferansın formatı bellidir; bu formatın dışına çıkılırsa yayın içeriğine bakılmadan şekil yönünden reddedilebilir.

## 15. Kaynakça Formatları ve Dergi Kurallarına Uyum

Hoca Google Scholar'da bir makale açıp "alıntı yap" seçeneğini gösterdi. Burada aynı makale için birkaç kaynak gösterme biçimi sunulur:

- MLA, APA ve ISO 690: düz metin biçimleri.
- BibTeX: LaTeX'te kullanılır; kayıt alınıp LaTeX projesine eklenir ve doğrudan `\cite` ile atıf yapılır.
- EndNote: alanları kısa etiketlerle tutan bir biçimdir; örneğin A yazarı (author), T başlığı (title) gösterir. Bir dönem çok kullanılıyordu; hocaya göre bugün çoğu kişi LaTeX'e geçmiştir.
- RefMan: EndNote'a benzer bir dışa aktarım biçimi.

> **Ek bilgi (derste anlatılmadı):** EndNote'un metin biçiminde alanlar büyük olasılıkla `%A` (yazar), `%T` (başlık), `%J` (dergi), `%D` (yıl) gibi etiketlerle yazılır. RefMan (RIS) biçimi de `AU`, `TI`, `PY` gibi iki harfli etiketler kullanır.

BibTeX kayıtlarını APA ya da MLA gibi biçimlere çeviren araçlar vardır; kaynakları elle yazmak zorunlu değildir ve bu araçlar işi pratikleştirir.

Bu konuda vurgulanan ders şudur: dergiler kendi biçim kurallarına sıkı sıkıya bağlıdır. Derginin sayfasında duran şablon ile güncel istenen şablon farklı olabilir ve kaynakça stili uymayan bir yayın doğrudan geri çevrilebilir. Bu yüzden derginin bütün kurallarına uymak gerekir; en ufak bir ihlalde yayın reddedilebilir. Örneğin dergi iki sütunlu düzen istiyor ve hiçbir yerde tek sütuna düşülmemesini şart koşuyorsa grafikler mecburen iki sütuna sığdırılır; bunun için alt grafikler alt alta ya da yan yana yeniden düzenlenir. Bu konuların ayrıntıları paylaşılan kitapta bulunur.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:17:36)

Bir dergiye gönderdiğiniz çalışmaya revizyon verilmiş ve hakem "literatür taraması yapmışsın, şu kaynakları göstermişsin, ama şu kaynak da var; onu da ekleyip çalışmanı buna göre değerlendirebilirsin" diye yorum yazmış. Bu yorum iyi niyetli midir, kötü niyetli midir?

> **Çözüm (derste verildi):** Duruma göre değişir. Hakem önerilen çalışmanın gerçekten daha değerli ya da daha başarılı olduğunu düşünüyorsa yorum makuldür ve dikkate alınır. Hakem gerekçe göstermeden kendi ya da çevresinin çalışmalarını öneriyorsa art niyet olabilir. Önerilen çalışmanın sizin çalışmanızdan üstün olup olmadığı incelenir; üstün değilse cevap yazısında bu gerekçeyle açıklanabilir.

**Soru 2** (ekrandan, 00:40:00; derste sözlü, 00:39:49)

Aynı deney sonucunun tablo ve çizgi grafik hâli verilmiştir (negatif kültür yüzdeleri; Streptomycin: 5, 10, 15, 20; Isoniazid: 8, 12, 15, 15; Streptomycin + Isoniazid: 30, 60, 80, 100; sırasıyla 2, 4, 6, 8. haftalar). Hakem olsaydınız hangisini seçerdiniz? Tabloya bakmadan, grafikten 6. haftadaki Streptomycin ve Isoniazid değerlerini söyleyebilir misiniz?

> **Çözüm (derste verildi):** Grafikten değerler yalnız yaklaşık okunabilir (öğrenci "15-16 falan" dedi); tabloda ikisi de kesin olarak 15'tir. Gri seri yüksek değerleriyle grafik alanını kapladığı için diğer iki seriyi aşağı bastırır. Bu örnekte tablo daha kesin ve anlaşılır olduğu için tercih edilir; seçim ölçütü anlaşılabilirliktir.

**Soru 3** (derste sözlü, 00:46:43 ve 00:48:01)

İki sayısal değişkeniniz (x ve y) var. Aralarındaki değişimi göstermek için nasıl bir grafik çizersiniz? Üç değişken olursa grafiğin boyutu kaç olur? Dört sayısal değişken olursa ne yapılır?

> **Çözüm (derste verildi):** Önce x ile y arasındaki ilişki sorulmalıdır. x kategorikse (aday ve aldığı oy gibi) kategori-sayı grafiği, x bağımsız ve y ona bağlıysa iki boyutlu fonksiyon grafiği çizilir. Üç sayısal değişkende grafik üç boyutlu olur. Dört ve daha fazla değişken için Chernoff yüzleri gibi yüksek boyutlu görselleştirme teknikleri kullanılır.

**Soru 4** (ekrandan, 01:05:00)

Dokuz serinin aynı grafikte çizildiği iki grafik veriliyor; birinin y ekseni 0-120, diğerininki 0-100 aralığında. İkisi de kötü olduğuna göre hangisi daha kötüdür ve neden?

> **Çözüm (derste verildi):** Y ekseni 120'ye uzatılan birinci grafik daha kötüdür: gereksiz geniş aralık çizgileri aşağıya sıkıştırır ve algı yanılgısı yaratır. Ama ikisi de kötüdür: dokuz seri birbirine girmiştir, hepsi aynı çizgi biçimindedir ve kesişim noktalarında hangi serinin hangisi olduğu ayırt edilemez. Çözüm, seri sayısını azaltmak, grafiği bölmek ya da alt grafik kullanmak ve farklı çizgi türleri seçmektir.

**Soru 5** (ekrandan, 00:35:00)

"All numerical data must be put in a table!?" Tek satırlık "Table 4. Bacteriological failure rates" tablosu (Nocillin: 5/35 (14), K Penicillin: 9/34 (26), dipnotta P = 0.21) nasıl sunulmalıdır?

> **Çözüm (derste verildi):** Tablo gereksizdir; aynı bilgi hem kesir hem yüzde olarak tekrarlanmış ve açıklama dipnota bırakılmıştır. Tek cümle yeterlidir: "The difference between the failure rates — 14% (5 of 35) for nocillin and 26% (9 of 34) for potassium penicillin V — was not significant (P = 0.21)." ($5/35 \approx \%14.3$, $9/34 \approx \%26.5$.)

## Dersin Toparlaması

Bu derste akademik metnin biçimsel tarafı üç başlıkta ele alındı. Atıfta önemli olan, güvenilir ve yayımlanmış kaynakları yalnız gerekli yerlerde, ilgili ifadenin yanında göstermek; atıf numaralarını artan sırada tutmak; önceki yazarları küçümsememek ve editör ya da hakemlere yaltaklanmak için atıf yapmamaktır. Atıf biçimini derginin şablonu belirler; LaTeX ve BibTeX bu işi büyük ölçüde otomatikleştirir.

Tablo ve grafiklerde temel ilke, aynı veriyi birden fazla yerde vermemek ve sayfa sınırını deneysel bulgular için korumaktır. Tablo yalnız tekrar eden veri için kurulur; tablo ile şekil arasında anlaşılabilirlik ve kesinlik ölçüt alınır. Grafiklerde vektörel formatlar, eksiksiz şekil yazısı, eksen adları ve lejant, ayırt edilebilir çizgi türleri, makul eksen aralığı ve gerektiğinde alt grafikler kullanılır. Bütün bunlar derginin biçim kurallarına mutlak uyum içinde yapılmalıdır. Sonraki derslerde sunum teknikleri ve etikle ilgili mevzuatın ele alınacağı söylendi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
