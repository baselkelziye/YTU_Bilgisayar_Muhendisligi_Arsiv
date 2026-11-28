# Ders 5 Çalışma Özeti

## Genel Konular

- Akademik metinde atıf (citation)
  - Atıf yapılacak kaynak atfa değer olmalıdır: SCI veya SCI-Expanded gibi hakemli dergilerdeki makaleler, konferans bildirileri, öne çıkan yayınevlerinin kitapları.
  - İstatistiksel veriler ve görseller de kaynak gösterilebilir. Veri bir web sayfasındaysa (örneğin TÜİK'in ya da Statista'nın sayfası) sayfa adresi uygun biçimde kaynak gösterilir.
  - Kaynak göstermek bir olguyu dayanağa bağlar, yayının güvenilirliğini ve bilimselliğini artırır. Ama kaynak, kaynak göstermiş olmak için gösterilmez; her cümleye kaynak eklemek gerekmez.
  - Bir yöntem kısaca anlatılıp ayrıntısı için kaynak verilebilir: "More detailed information can be obtained from [x]" gibi.
  - Çok geniş bir literatür varsa çalışmaya en yakın 3-4 çalışma metinde anlatılır, geri kalanı için bir survey makalesine atıf yapılır.
- Atıf biçimleri
  - Fen bilimlerinde çoğunlukla köşeli parantez içinde numara kullanılır: [1], [2].
  - Sosyal bilimlerde A1 gibi kısaltmalar ya da yazar-yıl biçimi, örneğin (A, 2020), görülür (ekrandan, 00:20:00).
  - Asıl belirleyici, yayının gönderileceği dergi ya da konferansın biçimidir. LaTeX şablonlarında `\cite` komutu derginin stiline göre biçimlendirmeyi otomatik yapar; Word'de bu iş elle yapılır.
- Slayttaki atıf kuralları (ekrandan, 00:10:00 ve 00:15:00)
  - Yalnız önemli ve yayımlanmış kaynaklar listelenir. Yayımlanmamış veri, özet (abstract), tez gibi ikincil malzemeler kaynakçayı doldurmamalıdır; gerçekten gerekiyorsa metin içinde parantezle ya da dipnotla verilir.
  - Yayına kabul edilmiş ama henüz çıkmamış bir makale, dergi adı ve ardından "In press" yazılarak listelenebilir.
  - Son kontrol: metinde atıf yapılan her kaynak kaynakçada olmalı, kaynakçadaki her kaynağa metinde atıf yapılmış olmalıdır.
  - Özensiz (slipshod) atıf yapılmaz. "Handwaving reference", okuru Smith'in ne bulduğunu ve bunun yazarın sonuçlarıyla ilişkisini söylemeden "Smith's elegant contribution" gibi bir ifadeye yönlendirmektir. Bir kaynak atfa değerse okura nedeni söylenmelidir.
  - Önceki çalışmaların yazarları aşağılanmaz: "Smith (1997) did not study..." denebilir, "Smith (1997) totally overlooked..." ya da "Smith (1997) ignored..." denmez.
  - Bütün atıfları cümlenin sonuna yığmak doğru değildir. İki iş anlatılan bir cümlede her kaynak ilgili ifadenin hemen yanına konur.
- Yaltaklanma amaçlı atıf
  - Derginin editörlerine ya da olası hakemlerine, kabul görmek için onları öven atıflar yapılmaz.
  - Hakem "şu kaynağı da ekle" dediğinde önerinin gerekçesine ve önerilen çalışmanın gerçekten daha üstün olup olmadığına bakılır; değilse bu gerekçeyle cevap yazılabilir.
- Atıf numaralarının sırası
  - Numaralı stilde atıflar metin boyunca artarak gider: 1, 2, 3, ... Metinde 10, 8, 2 gibi karışık sıralar Word'de elle numaralandırmanın tipik hatasıdır; LaTeX bunu otomatik düzenler.
  - Aynı kaynağa daha sonra yeniden atıf yapılabilir, ama aynı bilgi (örneğin literatür taramasında söylenen sonuç) sonuçlar bölümünde tekrar edilmez. Kaynağın başka bir yönüne değiniliyorsa sorun yoktur.
- Okuma önerileri
  - Bilimsel makale yazımı üzerine bir kitabın Türkçe çevirisi paylaşıldı; kitabın İngilizce aslının da okunması önerildi, çünkü yayınlar İngilizce yazılacak.
  - Ana dili İngilizce olmayan yazarlar için gramer ve akademik yazım stili kitapları önerildi (örneğin "Science Research Writing" ve "How to Write and Publish a Scientific Paper").
- Tablo hazırlama (ekrandan, 00:30:00)
  - Kural: tekrar eden veri sunmak zorunlu değilse tablo kurulmaz. İki gerekçe: laboratuvar defterindeki bütün veriyi kusmak iyi bilim değildir, yalnız örnekler ve kırılma noktaları verilir; tablo basmanın maliyeti (yer) metne göre çok yüksektir.
  - Bir cümleyle söylenebilecek bilgi (örneğin YSA türlerinin listesi) için tablo kurulmaz.
  - Değişmeyen sütunlar (her satırda aynı sıcaklık ya da deney numarası) ve birbirine bağımlı sütunlar (bölüm kimliği ile bölüm adı) gereksizdir. Bu, veritabanındaki normalizasyon fikrine benzer.
  - Yer önemlidir: bildiri ve makalelerin sayfa sınırı vardır, deneysel bulgulara yer kalması gerekir.
- Her sayısal veri tabloya konmalı mı? (ekrandan, 00:35:00)
  - Tek satırlık bir tabloda hem "başarısız/toplam" hem yüzde vermek gereksizdir; açıklama dipnotta kalınca okur tabloyu anlamaz.
  - Bu veri tek bir cümleyle verilir: "The difference between the failure rates — 14% (5 of 35) for nocillin and 26% (9 of 34) for potassium penicillin V — was not significant (P = 0.21)."
- Metin, tablo ya da şekil
  - Aynı veri hem metinde hem tabloda hem şekilde verilmez; üçünden biri seçilir. Metinle rahat söylenebiliyorsa tablo ve şekilden kaçınılır.
  - Tablolar çoğunlukla kendi deneysel bulgularımızı sunmak için kullanılır. Kısa literatür özetleri için de (yazar, yöntem, başarı, kaynak) tablo kullanılabilir; yer çok kısıtlıysa bu iş görür.
- Tablo ve şekil karşılaştırması (ekrandan, 00:40:00)
  - Aynı deney sonucunun tablo ve çizgi grafik hâli gösterildi. Tablo kesin değerleri verir; grafikte büyük değerli seri küçük değerli serileri sıkıştırır ve değerler zor okunur.
  - Seçim ölçütü: hangisi daha anlaşılır ve kesin bilgi veriyorsa o seçilir.
- Grafikler ve araçlar
  - Akademik metinde "resme bak, anla" denemez; grafikteki bilgi metinde de yorumlanmalıdır.
  - LaTeX'te tablo yazmak zordur; "LaTeX Table Generator" gibi araçlar tablo kodunu üretir ve var olan kodu içe aktarıp düzenletir.
  - Grafik için programlama kütüphaneleri önerildi: Python'da Matplotlib ve Seaborn, MATLAB'in çizim arayüzü. NumPy sayısal işlem kütüphanesidir, çizim kütüphanesi değildir.
- Değişken sayısına göre grafik
  - İki sayısal değişken: biri bağımsız, biri bağımlıysa fonksiyon grafiği (x-y) çizilir. x kategorik ise (aday ve aldığı oy gibi) sütun grafiği türü kullanılır.
  - Üç sayısal değişken: üç boyutlu grafik.
  - Dört ve daha fazla değişken: Chernoff yüzleri gibi özel teknikler; her yüz özelliği (göz yarıçapı, burun ve ağız uzunluğu, kaş vb.) bir değişkeni gösterir (ekrandan, 00:50:00). Yüksek boyutlu veri görselleştirme ayrı bir alandır.
- Grafik formatları (ekrandan, 00:55:00)
  - EPS: PostScript dosyasıdır; 2B vektör grafik, bitmap ve metin içerebilir. Vektörel olduğu için yakınlaştırınca bozulmaz; LaTeX'te desteklenir.
  - TIFF, JPG, PNG: raster (bitmap) formatlardır; yakınlaştırınca pikseller belirginleşir.
  - Ayrıntılı ve yakınlaştırılması gereken görseller için vektörel format tercih edilir; raster görseli vektöre çeviren araçlar vardır.
- Grafik özellikleri (ekrandan, 01:00:00)
  - Şekil yazısı (caption), eksen adları ve lejant olmalıdır. Histogramda aralıklar düzgün ve eşit genişlikte seçilir.
  - Konum ve boyut: grafik sütun ya da sayfa genişliğiyle sınırlıdır ve ilgili metne olabildiğince yakın konur. İki sütunlu düzende gerekirse grafik bölünür ya da alt grafiklere ayrılır.
  - Metinden şekle, tabloya ve denkleme numarayla atıf yapılır: "As shown in Figure 1", "Table 3", "Equation 5". "Aşağıdaki şekilde" denmez.
  - Çizgi türleri: birden çok eğri düz, noktalı, kesikli çizgi ya da farklı işaretçilerle ayrılır. Slayttaki kural: birinci eğri için açık daire, ikinci için açık üçgen, üçüncü için açık kare, dördüncü için dolu daire; daha fazla simge gerekiyorsa grafik ikiye bölünmelidir.
  - Çizgi kalınlığı: çizgiler basıldığında görünür olmalıdır.
  - Alt grafik (subplot): aynı görselde bağımsız eksenli birden çok grafik; Şekil 1(a), 1(b), 1(c) diye adlandırılır.
  - Eksen aralığı: veri 0-70 arasındaysa üst sınır 80 civarında tutulur; gereksiz yere 100 ya da 120 yapmak grafiği küçültür.
- Kötü grafik örnekleri (ekrandan, 01:05:00)
  - Dokuz serinin tek grafikte üst üste çizildiği iki örnek karşılaştırıldı. Birinin y ekseni 120'ye, diğerininki 100'e kadar gider. İkisi de kötüdür; gereksiz geniş eksen aralığı olan daha kötüdür.
- Kaynakça formatları
  - Google Scholar'daki "alıntı yap" seçeneği MLA, APA, ISO 690 metin biçimlerini ve BibTeX, EndNote, RefMan dışa aktarımlarını verir. BibTeX LaTeX ile kullanılır.
  - Biçimler arasında dönüştürme araçları vardır; kaynakları elle yazmak gerekmez.
  - Derginin bütün biçim kurallarına (kaynakça stili, sütun düzeni) uyulmalıdır; uyulmazsa yayın içeriğe bakılmadan reddedilebilir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Her cümleye kaynak gösterilmez
  - Kaynak gerekli olduğu yerde gösterilir. Bir şeyin arkasına genellikle bir, en fazla iki kaynak konur; paragraf sonuna bir sürü numara eklemek fen bilimlerinde doğru değildir.
- Önceki yazarları aşağılamamak
  - "Çalışmamış" denebilir, "görmezden gelmiş", "ihmal etmiş" gibi fiiller kullanılmaz; daha nazik yol, onların neyi çalıştığını söylemektir.
- Aynı veri üç yerde verilmez
  - Metin, tablo ve şekilden yalnız biri seçilir; gereksiz tablo hem yer kaplar hem okuru yorar.
- Şekil ve tabloya numarayla atıf
  - "Aşağıdaki resimde görüldüğü gibi" yerine "Şekil 1'de görüldüğü gibi" yazılır; aynı kural denklemler için de geçerlidir.
- Derginin biçim kurallarına mutlak uyum
  - Şablon, kaynakça stili ve sütun düzeni kurallarına uyulmazsa yayın şekilden reddedilir.

## Kısa Tekrar Notları

- Atfa değer kaynaklar: hakemli dergi makaleleri, bildiriler, güvenilir kitaplar, resmî istatistik sayfaları.
- Fen bilimlerinde [1] biçimi; ama son karar derginin stilinindir. LaTeX `\cite` ile numaraları ve stili otomatik yapar.
- Kaynakçada yalnız önemli, yayımlanmış kaynaklar; kabul edilmiş makale "In press".
- Metindeki her atıf kaynakçada, kaynakçadaki her kaynak metinde olmalı.
- Handwaving reference ve yaltaklanma atfı yapılmaz; yazarlar aşağılanmaz.
- Atıflar ilgili ifadenin yanına konur ve numaralar artarak gider.
- Tablo yalnız tekrar eden veri için; cümleyle söylenebilen bilgi tabloya konmaz.
- Metin, tablo, şekil: yalnız biri.
- Tablo kesinlik, şekil eğilim verir; seçim anlaşılabilirliğe göre yapılır.
- EPS vektörel, TIFF/JPG/PNG raster.
- Grafikte caption, eksen adı, lejant, ayırt edilebilir çizgi türleri, basılınca görünen çizgi kalınlığı, makul eksen aralığı.
- Çok seri varsa grafik bölünür ya da subplot kullanılır.

## Detaylı Açıklamalar

Bu derste akademik metnin biçimsel tarafı ele alındı: atıf, tablo ve grafik. Atıfın amacı bir ifadeyi dayanağa bağlamaktır. Bu yüzden atıf yapılan kaynak güvenilir olmalıdır: SCI ya da SCI-Expanded kapsamındaki hakemli dergiler, konferans bildirileri ve tanınmış yayınevlerinin kitapları. "TÜİK'e göre şu yıl hayvan üretimi şu düzeye ulaştı" gibi istatistiksel bir bilgi için TÜİK'in web sayfası göstermek yeterlidir; Statista gibi istatistik siteleri de kaynak olabilir. Öte yandan kaynak sayısı bir başarı ölçüsü değildir. Geniş bir literatürde çalışmaya en yakın birkaç çalışma anlatılır, gerisi için bir survey makalesine yönlendirilir. Aksi hâlde çalışmanın literatür bölümü kendi başına bir survey'e dönüşür.

Slaytlardaki kurallar büyük ölçüde bilimsel makale yazımı kitaplarından alınmıştır (ekrandan, 00:10:00 ve 00:15:00). Kaynakça yalnız önemli ve yayımlanmış kaynaklardan oluşmalıdır. Yayımlanmamış veri, özet ve tez gibi ikincil malzeme zorunluysa metin içinde parantezle ya da dipnotla anılır. Yayına kabul edilmiş bir makale "In press" notuyla listelenebilir. Son kontrol olarak metin ile kaynakça karşılıklı denetlenir. Okuru "Smith'in zarif katkısı" gibi içi boş bir ifadeyle bir kaynağa yollamak (handwaving reference) özensiz bir atıftır; kaynak atfa değerse okura nedeni anlatılmalıdır. "Smith (1997) bunu çalışmamıştır" demek kabul edilebilir, ama "tamamen gözden kaçırmıştır" ya da "görmezden gelmiştir" demek kabul edilmez. Cümle sonuna [1][2] yığmak yerine, "Smith'in çoklu erişim iletişimi geliştirmesi[1] ve Brown'ın sayısal mobil radyotelefon tekniği[2]" örneğindeki gibi her kaynak ilgili ifadenin yanına konur.

Atıfın bir de etik yönü vardır. Bazı yazarlar kabul görmek için derginin editörlerine ya da olası hakemlerine onları öven atıflar yapar; bu yapılmamalıdır. Hakem tarafında da benzer bir durum vardır: hakem gerekçe göstermeden belli kaynakların eklenmesini isterse bunun iyi niyetli olup olmadığına, önerilen çalışmanın gerçekten daha güçlü sonuçlar verip vermediğine bakılır. Numaralı stilde atıflar metin boyunca artan sırada ilerler. Word'de kaynakçayı elle numaralandıran yazarlarda 10, 8, 2 gibi karışık sıralar görülür; LaTeX bunu otomatik düzenler. Aynı kaynağa ileride yeniden atıf yapılabilir, ama literatür taramasında söylenen bir sonucu sonuçlar bölümünde aynen tekrarlamanın anlamı yoktur.

Tablolar konusunda temel kural şudur: tekrar eden veri sunmak zorunlu değilse tablo kurulmaz (ekrandan, 00:30:00). Yapay sinir ağı türlerini listelemek gibi tek cümleyle söylenebilecek bilgiler tabloya konmaz. Her satırda aynı kalan sütunlar ya da bölüm kimliği ile bölüm adı gibi birbirine bağımlı sütunlar gereksizdir; bu, veritabanı normalizasyonundaki fikre benzer. Slayttaki "Table 4" örneğinde tek satırlık bir tabloda hem 5/35 hem (14) yazılmış, açıklama ve P = 0.21 değeri dipnota bırakılmıştır (ekrandan, 00:35:00). Bu bilgi tek bir cümleyle verilmelidir: iki ilacın başarısızlık oranları %14 (35'te 5) ve %26 (34'te 9) olup fark anlamlı değildir (P = 0.21). Aynı verinin metinde, tabloda ve şekilde birlikte verilmemesi, sayfa sınırlarının (hocanın örneğinde bildiri için 4, makale için 10 sayfa) deneysel bulgulara yer bırakması gerektiği için de önemlidir.

Tablo ile şekil arasında seçim yapılırken anlaşılabilirlik esas alınır (ekrandan, 00:40:00). Örnekte üç tedavinin 2, 4, 6 ve 8. haftalardaki negatif kültür yüzdeleri hem tablo hem çizgi grafik olarak verilmiştir. Grafikte 30-100 aralığındaki birleşik tedavi serisi, 5-20 aralığındaki diğer iki seriyi aşağı bastırır; bu yüzden örneğin 6. haftadaki değerler grafikte tam okunamaz, tabloda ise kesin olarak görülür. Grafik konusunda Python'da Matplotlib ve Seaborn, MATLAB'in çizim arayüzü önerildi; LaTeX tabloları için tablo üretici araçlar gösterildi. Değişken sayısı arttıkça görselleştirme zorlaşır: iki sayısal değişken için x-y grafiği, üç değişken için üç boyutlu grafik, dört ve daha fazlası için Chernoff yüzleri gibi teknikler kullanılır.

Görselin dosya formatı da önemlidir (ekrandan, 00:55:00). EPS vektörel grafik içerebildiği için yakınlaştırmada bozulmaz ve LaTeX'te doğrudan kullanılır; TIFF, JPG ve PNG ise raster formatlardır. Grafik hazırlanırken şekil yazısı, eksen adları ve lejant eksiksiz olmalı, histogram aralıkları eşit seçilmeli, grafik sütun genişliğine sığmalı ve ilgili metne yakın durmalıdır (ekrandan, 01:00:00). Birden çok eğri farklı çizgi türleri ya da işaretçilerle ayrılır; çok fazla simge gerekiyorsa grafik ikiye bölünür veya alt grafiklere (Şekil 1(a), 1(b)) ayrılır. Eksen üst sınırı veriye göre seçilir: 0-70 arasındaki veri için 80 yeterlidir. Kötü grafik örneklerinde dokuz seri tek grafiğe sıkıştırılmış, birinde y ekseni gereksiz yere 120'ye uzatılmıştı (ekrandan, 01:05:00). Son olarak kaynakça formatları (MLA, APA, ISO 690, BibTeX, EndNote, RefMan) ve dergi kurallarına sıkı uyumun önemi konuşuldu: kurala uymayan bir yayın içeriğine bakılmadan reddedilebilir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
