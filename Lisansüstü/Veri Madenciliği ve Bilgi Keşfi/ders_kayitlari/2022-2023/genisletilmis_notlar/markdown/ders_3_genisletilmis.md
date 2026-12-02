# Ders 3 Genişletilmiş Notu: Öğrenci Makale Sunumları: Veri Madenciliği Uygulamaları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Biçimi
- 2. Silinebilir Öğe Kümesi Madenciliğinde Bitmap Yaklaşımı
- 3. Kuantum Kümeleme ile Doküman Analizi
- 4. Loglardan Hikayeye: Siber Güvenlik İstihbaratında İnsan Merkezli Veri Madenciliği
- 5. Tavsiye Sistemlerinde Ürün Derecelendirmesi: RSVD
- 6. Hibrit Makine Öğrenmesiyle Kalp Hastalığı Tahmini
- 7. Akıllı Evlerde Yörünge Madenciliği ile Bilişsel Gerilemenin Erken Tanınması
- 8. Veri Madenciliği Araçları ve Tekniklerinin Kalp Hastalığı Verisinde Karşılaştırılması
- 9. Sağlık Hizmetlerinde Büyük Veri Analizi
- 10. Akıllı Şebekelerde Yük Tahmini ve Kararlılık Analizi
- 11. IoT'de Derin Öğrenmeyle Korsan Yazılım ve Kötü Amaçlı Yazılım Tespiti
- 12. GRU ve Thompson Örneklemesi ile Dinamik Slate Tavsiyesi
- 13. NLI Verisinden Evrensel Cümle Temsillerinin Denetimli Öğrenimi
- 14. Örnek Sorular

## 1. Dersin Biçimi

Bu ders, dönemin son dersiydi ve tamamen öğrencilerin makale sunumlarına ayrıldı. Hoca her sunucudan önce konuyu neden seçtiğini kısaca söylemesini, sonra makalenin amacını, veri setini, yöntemini ve sonuçlarını anlatmasını istedi. Her sunumdan sonra hoca bir iki soru sordu; bu soruların çoğu verinin kamuya açık olup olmadığı, veri dengesizliği ve karşılaştırmaların adil yapılıp yapılmadığı üzerineydi. Toplam on iki sunum dinlendi.

Sunumlar farklı uygulama alanlarından gelse de dönem boyunca görülen konulara bağlanıyordu: Apriori ve sık öğe kümeleri, kümeleme, sınıflandırma algoritmaları (karar ağacı, Naive Bayes, KNN, SVM, lojistik regresyon, Random Forest, yapay sinir ağları), değerlendirme ölçütleri (doğruluk, duyarlılık, özgüllük, F1, RMSE, ROC eğrisi), dengesiz veri ve çapraz doğrulama. Bu not her sunumu ayrı bir bölüm olarak, derste anlatıldığı sırayla aktarır.

## 2. Silinebilir Öğe Kümesi Madenciliğinde Bitmap Yaklaşımı

### 2.1 Problem

Silinebilir öğe kümesi madenciliği (erasable itemset mining), fabrika gibi üretim yapan kurumlar için ekonomik kriz zamanlarında üretim planlamasıyla ilgilidir (ekrandan, 00:05:00). Kurum, bazı malzemeleri artık tedarik edemeyeceğini ya da etmek istemediğini düşünür ve hangi malzemelerden vazgeçerse kazancının çok azalmayacağını bilmek ister.

Kullanılan veri tabanında her satır bir ürünü temsil eder. Satırda ürünün kazancı ve üretiminde kullanılan malzemeler vardır. Sunumdaki örnekte P1 ürünü 2100 kazanç sağlar ve A, B, C malzemelerini kullanır. C malzemesi silinirse P1 artık üretilemez ve onun kazancı kaybedilir. "Öğe kümesi" burada malzemelerin bir alt kümesidir. Bir öğe kümesi silindiğinde, o kümedeki malzemelerden en az birini kullanan bütün ürünler üretilemez; bu ürünlerin toplam kazancı belirlenen eşiğin altında kalıyorsa küme silinebilirdir. Eşik, toplam kazancın bir yüzdesi olarak verilir; örneğin toplam kazancın %20'sinin altında kalan kayıplar kabul edilebilir denir.

### 2.2 Apriori Benzeri Yaklaşım ve Maliyeti

Bu alanda genellikle Apriori'ye benzeyen yöntemler kullanılır. Önce koşulu sağlayan en küçük (1 elemanlı) kümeler bulunur, sonra bunların birleşimleriyle daha büyük adaylar üretilir ve koşulu sağlayıp sağlamadıkları kontrol edilir. Arkadaki fikir, Apriori'deki gibi, koşulu sağlayan bir kümenin her alt kümesinin de koşulu sağlamasıdır. Bu yüzden yalnız silinebilir kümelerin birleşimlerinden aday üretmek yeterlidir.

Sorun, her adımda her aday için veri tabanının yeniden taranması gerekmesidir. Bir aday kümenin kaybettireceği kazancı bulmak için hangi ürünlerin o kümedeki bir malzemeyi kullandığına bakmak gerekir.

### 2.3 Bitmap Temsili

Makalenin katkısı her öğe kümesi için bir bitmap tutmaktır. Bitmap'in uzunluğu ürün sayısı kadardır. Bir bit, karşılık gelen ürün kümedeki malzemelerden en az birini kullanıyorsa 1, aksi halde 0'dır. Böylece bitmap doğrudan "bu küme silinirse hangi ürünler üretilemez" sorusunun cevabıdır ve kayıp kazanç bitmap'ten sabit sürede hesaplanabilir.

Sunum sırasında hoca, D ve G'nin ürün mü malzeme mi olduğunu sordu. Sunucu D, G ve H'nin malzeme olduğunu, bitmap'teki her konumun ise bir ürüne karşılık geldiğini açıkladı.

Algoritma adımları ve 1 elemanlı kümeler tablosu (ekrandan, 00:10:00):

- Yüzdelik bir eşik belirlenir ve toplam kazanç üzerinden sayısal eşik değeri hesaplanır.
- 1-itemset tablosu boş oluşturulur. Tablo öğe kümesini, kümenin kaybettirdiği kazancı ve kümenin bitmap temsilini tutar.
- Her silinebilir 1-itemset bulunur ve kazancı ile bitmap'iyle tabloya eklenir.
- $r$ bir artırılır, önceki tablodaki kümelerin birleşimleriyle $r+1$ elemanlı adaylar üretilir.
- Yeni adayın bitmap'i, birleştirilen kümelerin bitmap'lerinin bit düzeyinde VEYA (OR) işlemiyle bulunur; veri tabanı yeniden taranmaz. Durma koşulu sağlanana kadar devam edilir.
- Sonunda bütün tablolardaki kümeler birlikte silinebilir kümeler olarak verilir.

| 1-itemset | Kümenin kazancı | Bitmap |
|---|---|---|
| D | 350 | (0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 0) |
| G | 200 | (0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0) |
| H | 250 | (0, 0, 0, 0, 0, 0, 0, 1, 0, 1, 0) |

VEYA işleminin mantığı şudur: G'nin etkilediği ürünler ile D'nin etkilediği ürünlerin birleşimi, DG kümesi silindiğinde üretilemeyecek ürünlerdir. Tablodaki değerlerle (ara adım eklendi): G yalnız 7. ürünü etkiler ve bu ürün D'nin etkilediği ürünler (7, 8, 9) arasında zaten vardır. Bu yüzden

$$\mathrm{bitmap}(DG) = \mathrm{bitmap}(D) \lor \mathrm{bitmap}(G) = (0,0,0,0,0,0,1,1,1,0,0)$$

ve DG'nin kaybettireceği kazanç da 350'dir. DGH için üç bitmap VEYA'lanınca $(0,0,0,0,0,0,1,1,1,1,0)$ elde edilir (python ile kontrol edildi); bu kümenin kazancı 10. ürünün kazancına bağlıdır ve slaytta okunmadı.

### 2.4 Deneyler

Önerilen algoritma sabit özellikli bir bilgisayarda dört veri seti üzerinde iki yöntemle karşılaştırıldı: Bitmap kullanmayan özgün yöntem ve Bitmap kullanmayıp başka bir ek bellek yapısı kullanan bir yöntem. Bütün algoritmalar aynı sonucu (aynı silinebilir kümeleri) verir; fark yalnız çalışma süresi ve bellek kullanımındadır. Çalışma süresinde önerilen yöntem en iyisidir; fark, daha büyük ve daha çok öznitelikli iki veri setinde daha belirgindir. Bellek kullanımında önerilen yöntem bitmap'ler yüzünden özgün yöntemden biraz fazla bellek harcar, ama karşılaştırılan diğer yöntem kadar değil. Sunucuya göre süre kazancı düşünüldüğünde bu iyi bir değiş tokuştur. En önemli nokta, $k-1$ elemanlı kümelerden $k$ elemanlı kümeler üretilirken veri tabanının taranmamasıdır.

**Soru:** Bu problem için kamuya açık hazır bir veri seti var mı? **Cevap:** Sunucu bakmadığını söyledi. Hoca yöntemin endüstriyel üretim ortamı için faydalı göründüğünü belirtti.

## 3. Kuantum Kümeleme ile Doküman Analizi

### 3.1 Fikir

Bu sunumdaki çalışma, kuantum kümeleme yöntemini metin madenciliğine uygular; hem Latin alfabesiyle yazılmış hem de Çince metinlerde denenmiştir. Yöntemin temelinde hidrojen atomundaki elektronun olasılık yoğunluğu (yük dağılımı) ile metindeki kelimelerin dağılımı arasındaki benzetme vardır. Elektronun çekirdek etrafında bir olasılık bulutu oluşturması gibi, her kelimeye bir olasılık yoğunluğu atanır ve kümeleme bu yoğunluklara göre yapılır.

### 3.2 Kuantum Mekaniği Arka Planı

Sunucu önce kuantum mekaniğinin gerekli kısmını özetledi (ekrandan, 00:20:00). Heisenberg belirsizlik ilkesi bir parçacığın konumu ile momentumunu (ya da enerjisi ile zamanını) aynı anda kesin olarak bilemeyeceğimizi söyler:

$$\Delta x\,\Delta p \ge \frac{\hbar}{2}, \qquad \Delta E\,\Delta t \ge \frac{\hbar}{2}$$

Bu yüzden kuantum mekaniğinde hesaplar olasılıkla yapılır. Parçacığa bir dalga fonksiyonu atanır ve Schrödinger denklemi yazılır:

$$H\psi(x) = \left[-\frac{\hbar^2}{2m}\nabla^2 + V(x)\right]\psi(x) = E\psi(x)$$

Zamandan bağımsız durumda dalga fonksiyonu öz durumların toplamıdır ve katsayıların karelerinin toplamı 1'dir; toplam enerjinin beklenen değeri de bu katsayılarla yazılır:

$$\psi(x,0) = \sum_{n=1}^{\infty} c_n \psi_n(x), \qquad \sum_{n=1}^{\infty} |c_n|^2 = 1, \qquad \langle H \rangle = \int \psi^* H \psi\, dx = \sum |c_n|^2 E_n$$

### 3.3 Kuantum Kümeleme için Uyarlanmış Denklem

Bir metnin kütlesi ya da potansiyel enerjisi olmadığı için denklem uyarlanır (ekrandan, 00:20:00):

$$H\psi(x) = \left[-\frac{\sigma^2}{2}\nabla^2 + V(x)\right]\psi(x) = E\psi(x)$$

Planck sabiti ve kütlenin yerini, Gauss dağılımındaki genişliğe karşılık gelen $\sigma$ alır. Potansiyel $V$ ise bir kelimenin yoğunluğunun "derinliği" olarak yorumlanır. Problem aslında potansiyeli bulma problemidir; kümeler potansiyelin biçimine göre belirlenir. Sunucu, temel durumdaki hidrojen atomunun yük dağılımını ve kesitini gösterip olasılık yoğunluğunun en yüksek olduğu bölgeleri anlattı; kuantum kümelemede bu bölgelerin her biri bir kelime gibi düşünülür.

> **Ek bilgi (derste anlatılmadı):** Kuantum kümelemede büyük olasılıkla her veri noktasının çevresine bir Gauss fonksiyonu konur ve bunların toplamı $\psi$ olarak alınır. Denklem $V$ için çözüldüğünde verinin yoğun olduğu yerlerde potansiyel çukurları oluşur. Küme merkezleri bu çukurların (yerel minimumların) yerleridir; Gauss çekirdekli yoğunluk tahmininde ise küme merkezleri yoğunluğun tepeleridir.

### 3.4 Gauss Çekirdeği ile Karşılaştırma

İlk deney yapay bir metinle yapıldı. Her nokta için $\sigma = 2$ alındığında hem Gauss çekirdeği hem kuantum kümeleme dağılımı incelendi; kuantum kümeleme daha başarılı kümeler verdi. Sonra $\sigma$ %25 artırılıp 2,5 yapıldı. Gauss çekirdeğinde kümeler dağıldı, yani kümeleme başarısı düştü. Kuantum kümelemede ise maksimum ve minimum değerler korundu ve kümelerde daha az bozulma görüldü.

İkinci deney Reuters-21578 doküman koleksiyonuyla yapıldı ve sonuç PCA ile üç boyutta görselleştirildi. $\sigma = 2{,}5$ için Gauss çekirdeğinde tek bir tepe neredeyse bütün metni aynı kümeye koydu; kuantum kümelemede üç ayrı küme ortaya çıktı. $\sigma$ yeniden artırıldığında Gauss çekirdeği daha da dağıldı, kuantum kümelemede ise belirgin bir değişiklik olmadı.

Üçüncü olarak üç metin kümesi (daha küçük Reuters-50-50, Reuters-21578 ve Çince günlük konuşma metinleri) üzerinde Parzen pencere tahmincisiyle karşılaştırma yapıldı; kuantum kümeleme yine daha yüksek sonuçlar verdi.

### 3.5 Yazar Tanıma Uygulaması

Yöntemin ilginç bir uygulaması yazar tanımadır: kullanılan kelimeler, kelimeler arası bağlamlar ve cümle yapıları bir yazarın imzası gibi düşünülür. Çin edebiyatında 120 bölümlük klasik bir roman vardır; ilk 80 bölümün asıl yazar tarafından yazıldığı, son 40 bölümün ise sonradan başka biri tarafından yazılmış olabileceği tartışılır. Kuantum kümeleme bu kitaba uygulandığında ilk 80 bölüm ile son 40 bölüm farklı kümelere düştü. Yazarlar bunun kesin kanıt olmadığını, ama yöntemin yazar tanımada başarılı olduğunu söylemiştir.

Hoca, bu yaklaşımda fizikteki matematiğin modelleme için kullanıldığını, yapı olarak başka bir şey olmadığını belirtti.

## 4. Loglardan Hikayeye: Siber Güvenlik İstihbaratında İnsan Merkezli Veri Madenciliği

### 4.1 Problem

Log, bir sistemde, uygulamada ya da sunucuda kayıt altına alınan her türlü etkinliktir: kim nereye bağlandı, kim nereye mesaj göndermek istedi gibi. Makaledeki örneğe göre 40 bin öğrencisi ve 3 bin personeli olan bir üniversitede bir yılda yaklaşık 200 milyon log üretilir. Ortalama bir üniversitenin güvenlik ekibinde 10 kişiden az personel bulunur. Saldırı tespit sistemleri uyarı üretir, ama her uyarının sonunda bir insanın müdahalesi gerekir. Yazarlar, uyarıyı bir "hikaye" olarak, yani sade bir rapor olarak anlatan insan dostu bir sistem önermiştir. Fikir, yapay zekanın haber metni yazdığı "otomatik gazetecilik" çalışmalarından gelir.

Modelde iki bilgi türü kullanılır: yerel alan bilgisi (kurum içindeki cihazların ve kullanıcıların kim olduğu) ve küresel alan bilgisi (dış IP'lerin ve zararlı yazılımların açık kaynaklardaki tanımları).

### 4.2 Dört Katman

- Ön işleme katmanı: uyarı logundan IP adresleri, mesaj, tarih ve saat belirli ayıraçlarla ayrıştırılır. En basit katmandır.
- Çıkarım (extraction) katmanı: üç aşamadan oluşur. Önce olayın olduğu günün bir gün öncesindeki ve bir gün sonrasındaki kayıtlar alınır, tarihe göre sıralanır ve iki IP arasındaki etkileşim sayısı bulunur. Sonra iç IP'nin kime ait olduğu yerel bilgiden, dış IP'nin ne olduğu küresel bilgiden sorgulanır. Son aşamada Snort kuralları uygulanır; Snort ağı izleyen ve beklenmedik durumda bir mesajla uyarı veren açık kaynaklı bir saldırı tespit sistemidir.
- Çıkarsama (inference) katmanı: makine öğrenmesi teknikleri ve önceden oluşturulmuş üst verilerle "kim, ne, nasıl" sorularına cevap aranır; önceki katmanda çıkarılan bilgiler uyarı mesajıyla karşılaştırılır. Zararlı yazılım tanımları AlienVault, Symantec ve Windows Defender Security Intelligence gibi kaynaklardan alınır. Katman diyagramında Cluster, Search, Extract, Analyse, Select, Monitor, Correlate adımları ve önem derecesine göre şablon seçen kurallar yer alır (ekrandan, 00:35:00).
- Hikaye (story) katmanı: önceki katmanlardaki değişkenler bir rapor şablonuna yerleştirilerek tamamen otomatik bir hikaye üretilir. Şablonda tarih, saat, IP'ler ve zararlı yazılım adı değişken, geri kalan metin sabittir; şablon değiştirilebilir, örneğin alınacak önlemler eklenip çıkarılabilir.

Sunucu, buradaki veri madenciliği bölümünün asıl olarak verinin farklı kaynaklardan toplanması olduğunu, veriler üzerinde ayrıca bir analiz yapılmadığını belirtti.

### 4.3 Vaka Çalışması ve Değerlendirme

Model, ticari bir saldırı tespit hizmetinin elle yazılmış raporuyla karşılaştırıldı (ekrandan, 00:40:00). Örnek uyarıda bir iç cihazın bir Mac OS keylogger varyantıyla ilişkili dış bir adrese bağlandığı bildiriliyordu. Keylogger, klavye hareketlerini kaydeden, ekran görüntüsü alabilen ve bu bilgileri saldırgana ya da önceden belirlenmiş bir e-posta adresine gönderen bir casus yazılımdır. Model önce zararlı yazılım adını, kaynak (kurban) IP'yi, hedef (saldırgan) IP'yi ve tarih-saati çıkardı; sonra iç IP'nin kurumdaki hangi kullanıcıya ait olduğunu ve dış adresin ne olduğunu buldu; son olarak bunları şablonla rapora dönüştürdü.

Değerlendirmede 11 kayıt bir güvenlik analistine verildi. Bir kaydı incelemek (IP'leri ve zararlı yazılımı tespit etmek, zararını öngörmek, engellemeye çalışmak) yaklaşık 25 dakika sürdü ve 11 kaydın toplam analizi 19.309 saniye tuttu. Model aynı kayıtları 3.300 saniyede işledi. Fark (python ile kontrol edildi):

$$19309 - 3300 = 16009 \text{ s}, \qquad \frac{16009}{19309} \approx 0{,}829$$

yani yaklaşık %83 süre tasarrufu sağlanmıştır. Sunucuya göre bu sistem ekibin saldırılarla uğraşmak yerine savunmaya odaklanmasını sağlar ve daha az deneyimli kişilerin de rapor üretebilmesine imkan verir.

**Soru (hoca):** Bu yapı robotik süreç otomasyonu denen yapıya benzemiyor mu? **Cevap:** Sunucu benzediğini kabul etti. Hoca makalede veri madenciliğiyle ilgili fazla bir şey görülmediğini belirtti.

## 5. Tavsiye Sistemlerinde Ürün Derecelendirmesi: RSVD

### 5.1 Tavsiye Sistemleri

İşbirlikçi filtreleme (collaborative filtering), müşteriye uygun ürünleri önermek için kullanıcının alışkanlıklarını, davranışlarını ve ürünlere verdiği puanları kullanır. Tavsiye sistemleri üçe ayrılır: işbirlikçi filtreleme, içerik tabanlı ve bu ikisini birleştiren hibrit sistemler. Hibrit sistemler diğer ikisinin eksiklerini gidermek için ortaya çıkmıştır. Örneğin bir ürünün hiç puanı yoksa soğuk başlangıç (cold start) problemi doğar; içerik tabanlı bilgiyle desteklemek bu durumda tavsiyeyi sağlıklı hale getirir. Sayısal puanlara ek olarak müşterinin memnuniyetini, duygusunu ve deneyimini anlatan öznitelikler de eklenebilir; bu özniteliklerin değerleri öznitelik vektörleriyle gösterilip derecelendirme matrisine eklenir.

İşbirlikçi filtreleme bellek (komşuluk) tabanlı ve model tabanlı olarak ikiye ayrılır. Komşuluk tabanlı yöntemler ürün benzerliğine ya da kullanıcı benzerliğine dayanır; model tabanlı yöntemler kümeleme ve sınıflandırma teknikleriyle birleştirilir. Güven tabanlı (trust-based) tavsiye sistemleri ise sosyal ağdaki kullanıcılar arası güven düzeyini kullanır; bu sistemler 2008'den beri gelişmektedir. Model tabanlı sosyal tavsiyede teknikler çoğunlukla kullanıcı faktörleri arasındaki ilişkiyi matris çarpanlarına ayırma ile bulur.

### 5.2 TrustSVD ve RSVD

TrustSVD modeli 2015'te, güvenilen kullanıcıların hem açık (explicit) hem örtülü (implicit) bilgilerini ve ürün incelemelerini kullanarak SVD++ (tekil değer ayrıştırma) modeline bir iyileştirme olarak ortaya konmuştur (ekrandan, 00:50:00). Yazarlar iki sorun gözlemiştir: güven bilgisi de derecelendirmeler gibi seyrektir, ve kullanıcılar güvendikleri komşularla güçlü biçimde ilişkilidir.

Derecelendirmeler genelde 1-5 arası sayılardır. Birçok kullanıcı aynı puanı verse de ürünle ilgili hisleri aynı değildir. Bu makale müşteri yorumlarını analiz etmek için doğrusal regresyon kullanır. Akış şöyledir: veriler toplanır, ön işleme (anlamsal ayrıştırma, öznitelik çıkarımı, öznitelik seçimi) yapılır, doğrusal regresyon modeliyle öznitelik vektörleri çıkarılır ve derecelendirme matrisine girdi olarak verilir. Sunucuya göre doğrusal regresyon burada sınıflandırmadan daha etkilidir, çünkü belirlenmemiş girdi değerleri çoktur ve sınıflandırmada değerlendirme eşiğini belirlemek zordur.

Önerilen RSVD (Rating Matrix Singular Value Decomposition), TrustSVD'den geliştirilmiş ve matris çarpanlarına ayırma ile birleştirilmiştir. Matris çarpanlarına ayırma, büyük bir matrisi iki küçük matrisin çarpımı olarak yazar; derste de görülmüştü. RSVD'nin hesaplama karmaşıklığı TrustSVD'den yüksektir, çünkü ürün derecelendirmesi için daha fazla girdi verisi vardır; bu da algoritmayı yavaşlatır.

### 5.3 Deney ve Sonuç

Veri seti GroupLens'in paylaştığı MovieLens 100K'dır: 943 kullanıcının 1682 film için verdiği 100.000 derecelendirme. Her kullanıcı en az 20 oy vermiştir; 1 en kötü, 5 en iyi puandır. Değerlendirme ölçütü RMSE'dir:

$$\mathrm{RMSE} = \sqrt{\frac{1}{n}\sum_{i=1}^{n}(y_i - \hat{y}_i)^2}$$

Gerçek değerden tahmin çıkarılır, karesi alınır, ortalaması alınır ve karekökü alınır. Sıfıra ne kadar yakınsa model o kadar başarılıdır. RMSE bağımlı değişkenin aralığına bağlıdır: dar aralıkta düşük, geniş aralıkta yüksek çıkar. Bu yüzden aynı modelin farklı sürümlerini karşılaştırmak için iyi bir ölçüdür.

Sonuçlar (ekrandan, 00:55:00):

| Yöntem | RMSE |
|---|---|
| Matrix Factorization (MF) | 0,92 |
| Multi-Relational Matrix Factorization (MRMF) | 0,916 |
| RSVD | 0,903 |

RSVD en düşük RMSE'yi vermiştir. Sınırlılığı yavaşlığıdır; yazarlar gelecekte eğitimi hızlandırmayı ve diğer güven tabanlı yöntemlerle karşılaştırmayı planlamaktadır.

## 6. Hibrit Makine Öğrenmesiyle Kalp Hastalığı Tahmini

### 6.1 Veri

Bu çalışma 2019'da yayınlanmış, kalp hastalığı tahmininde önemli öznitelikleri bulmayı ve doğruluğu artırmayı amaçlayan hibrit bir yöntem önermiştir. Veri, UCI makine öğrenmesi deposundaki Heart Disease veri setidir (ekrandan, 01:10:00). Bu veri dört yerden toplanmıştır: Cleveland, Macaristan, İsviçre ve VA Long Beach. Araştırmacıların çoğu Cleveland verisini kullandığı için bu çalışmada da o kullanılmıştır.

Veri setinde 303 kayıt vardır. Eksik değerli 6 kayıt çıkarılınca 297 kayıt kalır; bunların 137'sinde kalp hastalığı vardır, 160'ında yoktur (python ile kontrol edildi: $303-6=297$, $137+160=297$). Veri setinde normalde 76 öznitelik bulunur, ama çalışmada 13 öznitelik kullanılmıştır: yaş, cinsiyet, göğüs ağrısı tipi, kolesterol, dinlenme halindeki tansiyon gibi. Sunucu makalede normalizasyon ya da aykırı değer analizi yapıldığına dair bir bilgi bulamadığını belirtti.

### 6.2 Yöntem

Algoritma dört aşamadan oluşur:

- Karar ağacı tabanlı bölme: veri, özniteliklere dayalı kurallarla daha küçük gruplara bölünür.
- Makine öğrenmesiyle daha düşük hata oranlı kuralların bulunması: her veri grubuna kurallar uygulanır, hangi modelin hangi örneklerde yanlış tahmin yaptığı belirlenir.
- En düşük hata oranlı sınıflandırıcıyla öznitelik çıkarımı: tahmin için en önemli öznitelikler bulunur.
- Çıkarılan özniteliklerle bu sınıflandırıcının kullanılması.

Random Forest ile doğrusal bir yöntem birleştirilerek HRFLM adlı algoritma elde edilmiştir. Karşılaştırmada Naive Bayes, karar ağacı, doğrusal model, lojistik regresyon ve derin öğrenme modelleri kullanılmış; odak sınıflandırma hatasını en aza indirip başarıyı en yükseğe çıkarmaktır. Önerilen yöntem %88,4 doğruluk vermiştir. Sonuç olarak çalışma farklı algoritmaların birleştirilmesini ve yeni öznitelik seçim yöntemlerinin geliştirilmesini önermektedir (ekrandan, 01:15:00).

> **Hocanın vurgusu:** Tıbbi veride çalışırken açıklanabilirlik, yani neden o sonuca gidildiği ve neye göre karar verildiği önemlidir. Bu yüzden karar ağaçları üzerinden üretilen çözümler tercih edilir; derin öğrenmede de artık açıklanabilir modeller öne çıkmaktadır.

## 7. Akıllı Evlerde Yörünge Madenciliği ile Bilişsel Gerilemenin Erken Tanınması

### 7.1 Amaç ve Kavramlar

Bu çalışma, akıllı evlerden ve işbirlikçi yörünge madenciliğinden yararlanarak bilişsel gerilemenin erken tanınması için hekimlere yardımcı bir karar destek sistemi önerir. Veri, bir üniversitenin uyarlanabilir sistemler merkezinden alınmış etiketli verilerdir; ad, soyad, yaş ve adres gibi kimlik bilgileri gizlilik için çıkarılmıştır.

Demans, unutkanlığın ön planda olduğu birçok hastalığa verilen genel addır; Alzheimer bunun ilerlemiş bir halidir. Sunumda geçen kısaltmalar: PWD (demanslı kişiler), MCI (hafif bilişsel bozukluk) ve günlük rutin görevler. Dünyada yaşlı nüfusun önümüzdeki on yılda ikiye katlanacağı tahmin edilir; bu da yaşa bağlı hastalıkların ve klinik iş yükünün artması demektir. Demans teşhisi bir anda konulamaz, belirtilerin uzun süre izlenmesi gerekir. Çalışma, yaşlıların ev içindeki hareketlerinden ve bir işi tamamlama biçimlerinden bu belirtileri yakalamaya çalışır. Dış ortamda GPS kullanılabilir, ama ev içinde konum bilgisi başka yollarla elde edilmelidir.

### 7.2 Literatür ve Gezinme Türleri

Bir çalışma (2007), sık tekrarlanan, geçici olarak bozulan ya da yönsüz yapıdaki dolanan veya rastgele yürüyen kalıplarla kendini gösteren demansla ilişkili hareket davranışı sendromunu tanımlamıştır (ekrandan, 01:25:00). Çalışmanın dayandığı Martino-Saltzman klinik davranış modeli dört davranış tanımlar (ekrandan, 01:35:00):

- Normal (doğrudan) yürüyüş: kişi bir iş için kalkar, hedefe doğrudan gider ve işini tamamlar. Klinik değerlendirmenin dışındadır.
- Rastgele yürüyüş (random walking): bir noktadan başka bir noktaya verimsiz, dolambaçlı yollardan gitmek. Örneğin mutfağa gitmek isterken başka bir odaya ya da başka bir kata gitmek.
- Sürekli yürüyüş (pacing): kısa mesafedeki iki yer arasında sürekli gidip gelmek.
- Dolanarak yürüyüş (lapping): hedef nokta çevresinde küçük bir alanda sürekli halkalar (döngüler) çizerek yürümek; sunucu bunu olta atmaya benzetti.

Bu dört davranıştan üçü klinik inceleme konusudur. Sonraki çalışmalar bu modeli önce dış ortamda GPS ile, sonra ev içinde kablosuz teknolojiyle, bir huzurevinde ve akıllı ev sistemlerinde kızılötesi hareket sensörleriyle uygulamıştır.

### 7.3 Zorluklar

Kızılötesi sensör bir hareket olduğunda tetiklenir; bunu evdeki kişi, bir evcil hayvan ya da birden fazla kişi yapabilir. Bu yüzden çalışma evde tek kişinin yaşadığını varsayar; kişileri ayırt etmek için gelecekte akıllı kameralar ya da başka sensörler gerekir. Diğer bir zorluk yanlış pozitiflerin çok olmasıdır: anormal etkinliklerin sayısı normallerin yanında çok azdır, model iyi eğitilmelidir. Ayrıca sensörlerin evde homojen dağıtılması gerekir, aksi halde bazı etkinlikler gözden kaçar.

### 7.4 Mimari

- Konumlandırma: bir sensör tetiklendiğinde sensör kimliği ve zaman bilgisi sisteme gider. Sensör konum tablosundan bu kimliğe karşılık gelen $(x, y)$ konumu alınır ve kişinin pozisyonu bulunur. Örneğin bir dolap kapağındaki sensör açıldı-kapandı bilgisini de verir.
- Yörünge segmentasyonu: belirli bir zaman aralığında (örneğin birkaç saniye) art arda gelen sensör olayları bir yörünge parçası olarak dizide tutulur. Koridorda yürüyüp buzdolabını açan bir kişinin olayları bir dizi oluşturur.
- Gezinme bölümü tespiti: her yörünge bölümü klinik modele göre analiz edilir. Evdeki eşyalar ve evin şekli yüzünden kişi bir noktadan diğerine doğrudan gidemeyebileceği için rastgele yürüyüşün tanınması çok zordur; bu yüzden çalışmada yalnız sürekli yürüyüş ve dolanarak yürüyüş modellenmiştir (ekrandan, 01:35:00).
- Sınıflandırma: normal, muhtemelen anormal ve anormal olmak üzere üç sonuç üretilir ve hekimin değerlendirmesine sunulur.

Sağlıklı bir kişi ev içinde homojen hareket ederken bilişsel bozukluğu olan kişilerde belli noktalarda yoğunluk (dolanma) görülür. Kişiselleştirme için bulut tabanlı etiketli veri deposundan, kişiye benzeyen (yaş grubu, ev yapısı gibi) örnekler filtrelenerek kullanılır.

### 7.5 Sonuçlar

Random Forest, KNN, lojistik regresyon, SVM ve Naive Bayes denenmiş; en iyi sonuç Random Forest ile alınmıştır. Bütün veriyle eğitildiğinde normal davranış puanları yüksek, muhtemelen anormal ve anormal sınıfların puanları düşük çıkmıştır. Kişiselleştirilmiş (filtrelenmiş) veriyle anormal ve muhtemelen anormal sınıfların puanları artmıştır, çünkü bütün veride anormal örneklerin oranı çok düşüktür.

> **Hocanın vurgusu:** Burada normal ve anormal davranış sayıları arasında belirgin bir veri dengesizliği vardır. Veriyi dengeye getirip modeli öyle kurmak iyi bir çözüm olabilir.

**Soru (hoca):** Bu veri seti kamuya açık mı? **Cevap:** Makalede açık ve erişilebilir olduğu yazıyor, sunucu henüz denemedi; hoca kontrol etmesini önerdi.

## 8. Veri Madenciliği Araçları ve Tekniklerinin Kalp Hastalığı Verisinde Karşılaştırılması

### 8.1 Çalışmanın Kurgusu

Bu makale UCI Cleveland kalp hastalığı verisi (13 öznitelik, 1 hedef değişken, 303 örnek) üzerinde altı veri madenciliği tekniğini altı veri madenciliği aracında uygular. 6 araç × 6 teknik = 36 model ve her biri için 3 ölçüt hesaplandığı için 108 sonuç karşılaştırılır. Öznitelikler arasında yaş, cinsiyet, göğüs ağrısı tipi, kolesterol, açlık kan şekeri, EKG sonuçları ve maksimum kalp hızı vardır.

Araçlar:

- Orange: açık kaynaklı, görselleştirmenin ön planda olduğu, görsel programlama arayüzü olan bir araç.
- Weka: Java ile yazılmış; modelleme için görselleştirme araçları ve algoritmalar içerir.
- RapidMiner: aynı adlı firmanın ürünü; veri madenciliği sürecinin bütün adımlarını (iş analizi, tahmin, metin madenciliği) destekler.
- KNIME: açık kaynaklı, ücretsiz bir masaüstü uygulaması; veri hazırlama, modelleme ve görselleştirmeyi bir akış olarak tasarlamayı sağlar.
- MATLAB: mühendislerin veri analitiği uygulamaları geliştirdiği, bulut ve Hadoop/Spark gibi büyük veri platformlarına ölçeklenebilen ortam.
- Scikit-Learn: büyük ölçüde Python'da yazılmış, NumPy'ı etkin kullanan kütüphane. Sınıflandırma, regresyon, kümeleme, boyut azaltma, model seçimi ve ön işleme işlevleri vardır (ekrandan, 01:45:00).

Teknikler lojistik regresyon, destek vektör makineleri, KNN, yapay sinir ağı, Naive Bayes ve Random Forest'tır. Sunucu SVM'yi şekil üzerinden anlattı: iki sınıfı ayıran bir doğru çizilir, doğrunun iki yanındaki $\pm 1$ sınırları arasında kalan bölgeye marjin denir ve marjin ne kadar genişse sınıflar o kadar iyi ayrışır. Hoca, bu algoritmalar derste görüldüğü için adlarını okuyup geçebileceğini söyledi.

### 8.2 Ölçütler

- Doğruluk (accuracy): doğru tahminlerin toplam tahmin sayısına oranı.
- Duyarlılık (sensitivity): gerçek pozitiflerden kaçının pozitif tahmin edildiği.
- Özgüllük (specificity): gerçek negatiflerden kaçının negatif tahmin edildiği.

### 8.3 Sonuçlar

Sonuçlar iki yönden karşılaştırıldı: aynı araçtaki farklı teknikler ve aynı tekniğin farklı araçlardaki sonuçları. Aynı araçtaki teknikler için slayttaki özet (ekrandan, 01:50:00):

| Araç | En doğru | En hassas (duyarlı) | En spesifik |
|---|---|---|---|
| Orange | Lojistik regresyon %83,84 | Naive Bayes %80,29 | Lojistik regresyon %88,12 |
| Weka | Lojistik regresyon ve Naive Bayes %83,50 | Random Forest %81,75 | Naive Bayes %87,50 |
| RapidMiner | Lojistik regresyon %83,50 | Lojistik regresyon %81,75 | SVM %94,38 |
| KNIME | SVM ve Naive Bayes %83,84 | SVM ve lojistik regresyon %78,83 | Naive Bayes %88,75 |
| MATLAB | SVM %85,86 | Yapay sinir ağı %83,94 | Naive Bayes %88,12 |
| Scikit-Learn | Lojistik regresyon %83,50 | Naive Bayes %81,02 | Random Forest %90,62 |

KNN bütün araçlarda en düşük doğruluğu verdi. Sunucuya göre makalenin genel sonucu, MATLAB'de yapay sinir ağının 108 sonuç arasında en yüksek doğruluğu ve en yüksek duyarlılığı verdiğidir; RapidMiner'daki SVM ise en spesifik modeldir. MATLAB modellerinin ROC eğrileri çizilmiş ve yapay sinir ağının eğrisi en üstte, eğri altındaki alanı en büyük çıkmıştır. Derste görüldüğü gibi eğrinin köşegenin üstünde olması gerekir ve alan 1'e yaklaştıkça başarı artar.

<!-- BELİRSİZ: Slaytta MATLAB satırında en doğru teknik "Destek Vektör Makinesi %85,86" yazıyor; sunucu genel en yüksek doğruluğun MATLAB yapay sinir ağında olduğunu söyledi. Slayttaki etiket ile anlatım uyuşmuyor; hangisinin doğru olduğu kayıttan anlaşılamadı. -->

Yazarlar her parametre ayarıyla sonuçların değişebileceğini belirtmiştir. Önerileri: yeni başlayanlar için en az kontrolle kullanılabilen Orange; ileri düzey kullanıcılar için önceden bilgi gerektiren KNIME ve RapidMiner; programcılar için MATLAB ve Scikit-Learn. Weka da önerilmiş; Weka KNIME ve RapidMiner'a entegre edilebilmektedir.

### 8.4 Sunucunun Kendi Denemesi

Sunucu aynı veri setini indirip Colab'de dört tekniği denedi. Eksik veriler (yaklaşık %0,2) çıkarıldı, verinin %30'u test için ayrıldı. Doğruluklar lojistik regresyonda 0,77, KNN'de 0,58, SVM'de 0,82 çıktı; Random Forest sonucu da hesaplandı. Bu küçük denemede de KNN en düşük doğruluğu verdi.

**Soru (hoca):** Bütün araçlar karşılaştırılırken eğitim ve test verisi baştan bölünüp aynı bölünmüş veri mi bütün araçlara veriliyor? Yoksa karşılaştırma nasıl adil olabilir? **Cevap:** Sunucu, araçların bütün değişkenler sabit tutularak kendi aralarında değerlendirildiğini anladığını söyledi.

## 9. Sağlık Hizmetlerinde Büyük Veri Analizi

### 9.1 Kullanılan Yöntemler

Bu makale (2021) sağlık verisinde büyük veri analizi için birkaç yöntemi birleştiren bir akış önerir. Mobil cihazların yaygınlaşmasıyla üretilen veri miktarı artmış, bu artış sağlık sektöründe de görülmüştür. Kullanılan yöntemler:

- Hadoop ve MapReduce: Hadoop büyük veriyi depolamak, ona erişmek ve işlemek için bir sistemdir. MapReduce iki aşamalı paralel işlem çerçevesidir. Map aşamasında girdi (anahtar, değer) çiftleri listesine dönüştürülür; reduce aşamasında aynı anahtara ait değerler birleştirilip indirgenir. Slayttaki diyagramda diyabet verisi Map 1 ... Map n adımlarına girer, ara değerler (anahtar, değer) çiftleri olarak Reduce 1 ... Reduce m adımlarına dağıtılır ve MapReduce çıktısı oluşur (ekrandan, 02:00:00).
- Karar ağacı: derste görüldüğü için kısaca geçildi.
- Apriori: ilişki kuralı öğrenmeye dayalı algoritma; sık öğe kümelerini bulup sık kullanılan değerleri seyrek olanlardan ayırır.
- Hiyerarşik dikkat ağı: LSTM tabanlı, ilk olarak doküman sınıflandırma için ortaya çıkmış, iki LSTM'in birbirine bağlandığı bir model.
- Ayrık değer tabanlı çok sınıflı sınıflandırma: veriler ön işlemeden geçirilir, sınıf dönüşümüyle sınıflandırıcı oluşturulur.

### 9.2 Önerilen Akış ve Sonuçlar

Veri önce MapReduce ile işlenip hem öznitelik sayısı hem örnek sayısı azaltılır. Ardından karar ağacı öznitelikler arasında bir hiyerarşi kurar, hiyerarşik dikkat ağı ilişki kurallarını belirleyip Apriori'ye verir, sonuç çok sınıflı sınıflandırıcıya aktarılır. Örnek olarak insülin ve yaş değerlerinin diyabet ilacı özniteliğiyle ilişkilendirildiği bir kural verildi.

Simülasyon diyabet verisiyle yapılmıştır. 50 öznitelik ve yaklaşık 101 bin örnekle başlanmış, MapReduce sonrasında öznitelik sayısı 15'e, örnek sayısı 20.558'e düşmüştür. Veri eğitim ve test olarak bölünmüştür.

<!-- BELİRSİZ: Başlangıç örnek sayısı altyazıda bir yerde 101.767, bir yerde 101.267 geçiyor; kareden doğrulanamadı. -->

Başarı ölçütleri hassasiyet (precision), tespit olasılığı ve F1 skorudur (ekrandan, 02:05:00):

| Parametre | Önerilen algoritma | Karar ağacı + Apriori + aykırı değer çok sınıflı sınıflandırıcı | Karar ağacı | Radial basis fonksiyonu |
|---|---|---|---|---|
| Hassasiyet | 0,99 | 0,99 | 0,89 | 0,824 |
| Tespit olasılığı | 0,99 | 0,7 | 0,65 | 0,871 |
| F1 skoru | 0,99 | 0,82 | 0,74 | 0,847 |

F1, hassasiyet ($P$) ve tespit olasılığının ($R$) harmonik ortalamasıdır: $F_1 = \frac{2PR}{P+R}$. Python ile kontrol edildiğinde $P=0{,}99$, $R=0{,}7$ için $F_1 = 0{,}82$ ve $P=0{,}824$, $R=0{,}871$ için $F_1 = 0{,}847$ tablodakiyle aynıdır.

> **Ders sonrası not:** Karar ağacı sütununda $P=0{,}89$, $R=0{,}65$ için $F_1 = \frac{2 \cdot 0{,}89 \cdot 0{,}65}{1{,}54} \approx 0{,}751$ çıkar; tablodaki 0,74 büyük olasılıkla yuvarlama ya da makaledeki bir yazım farkıdır.

Sunucu, makalenin 50 öznitelikli veri dediği halde kaynak gösterdiği UCI diyabet veri setinde öznitelik sayısının 20 olarak göründüğünü, bunun kafasını karıştırdığını söyledi.

**Soru (hoca):** Bu veri setinin farklı tarihlerde yeni sürümleri çıkıyor olabilir mi? Başka diyabet veri setleri de var, onlar olabilir mi? **Cevap:** Sunucu makaledeki atfın aynı sayfaya yönlendirdiğini söyledi; hoca başka veri setlerine de bakmasını önerdi.

## 10. Akıllı Şebekelerde Yük Tahmini ve Kararlılık Analizi

### 10.1 Akıllı Şebekeler

Artan nüfus ve teknoloji yüzünden enerji ihtiyacı büyümektedir. Bu ihtiyacı karşılarken sera gazı salınımından ve doğaya zarardan kaçınmak için yenilenebilir enerji kaynaklarının şebekeye katılması önemlidir. Akıllı şebeke, dijital haberleşme sistemleriyle elektrik üretim ve dağıtım teknolojilerinin birleştirildiği yapıdır. Kontrol sistemi hem son kullanıcılardan hem üretim tesislerinden anlık bilgi toplar ve buna göre kararlılık analizi yapar.

Akıllı şebekenin avantajları: rüzgar ve güneş gibi gün içinde üretimi değişen kaynakları sisteme katabilmesi, fosil yakıt kullanımını azaltması, bir noktada arıza olduğunda o noktayı izole edip diğer noktalara elektrik vermeye devam edebilmesi (geleneksel şebekede bu yapılamaz) ve talebin düşük olduğu saatlerde son kullanıcıya düşük fiyat sunabilmesi.

Standart akıllı şebekeler merkezi bir noktadan kontrol edilir. Bu, güvenlik riski (merkez ele geçirilirse bütün bilgiler istenmeyen kişilere geçer) ve tek arıza noktası riski (merkez arızalanırsa bütün şebeke durur) doğurur. Merkezi olmayan kontrolde son kullanıcı talebini şebeke frekansı üzerinden iletir; yapı daha esnek ve güvenlidir, ama çok sayıda kullanıcı ve tesis olduğunda hesaplama karmaşıklığı artar.

Yük tahmini, son kullanıcılardan alınan saatlik ve günlük verilerle geleceğe dönük tahmin yapmaktır. Kararlılık analizi iki ayaklıdır: tüketim tarafındaki yük tahmini ile üretim tarafındaki üretimin dengelenmesi. Güneş panellerinde öğle ve akşam üretimi arasında büyük fark olduğu için yenilenebilir kaynakların şebekeye katılması risklidir; dijital haberleşme sayesinde şebeke kendini ayarlayıp voltaj düşüklüğü yaşatmadan bunu yönetebilir.

### 10.2 Makaledeki Sonuçlar

Literatür taramasında akıllı şebeke problemlerinde en sık SVM ve MLP'nin kullanıldığı, lojistik regresyon ve KNN'in de sık kullanıldığı görülmüştür. Temel problemler yük tahmini, kararlılık analizi ve kesinti olasılığıdır (outage probability). Makalede (veri seti özeldir) beş algoritma karşılaştırılmıştır; başlıkta yük tahmini dense de etiketler kararlı/kararsız olduğu için yapılan iş aslında kararlılık analizidir. Tablo (ekrandan, 02:25:00):

| Model | Etiket | Precision | Recall | F1 | Test doğruluğu |
|---|---|---|---|---|---|
| SVM | Stable / Unstable | 0,830 / 0,941 | 0,901 / 0,896 | 0,864 / 0,918 | 97,50 |
| NN | Stable / Unstable | 0,99 / 0,976 | 0,957 / 0,995 | 0,973 / 0,985 | 98,90 |
| KNN | Stable / Unstable | 0,718 / 0,811 | 0,647 / 0,856 | 0,681 / 0,833 | 94,50 |
| DTC | Stable / Unstable | 0,959 / 0,961 | 0,920 / 0,943 | 0,932 / 0,969 | 98,50 |
| Önerilen EDTC | Stable / Unstable | 0,999 / 1,000 | 1,000 / 0,999 | 1,000 / 1,000 | 99,70 |

En yüksek başarı önerilen geliştirilmiş karar ağacı sınıflandırıcısında (Enhanced Decision Tree Classifier), en düşük başarı KNN'dedir. Sunucuya göre doğrulukların bu kadar yüksek olmasının nedeni, şebekenin tamamı yerine küçük bir parçasının (örneğin bir üretici ve birkaç düğüm) analiz edilmesidir.

### 10.3 Sunucunun Kendi Denemesi

Makalenin verisine erişilemediği için sunucu UCI'daki Electrical Grid Stability veri setini kullandı. Bu veri, ortada bir üretici (ve kontrol merkezi) düğümü ile üç tüketici düğümünden oluşan dört düğümlü yıldız yapılı bir şebekeyi modeller. 10.000 örnek ve 12 sürekli öznitelik (her düğüm için tepki süresi, nominal güç ve fiyat esnekliği) vardır; sınıf etiketi kararlı/kararsızdır. MLP, KNN, RBF ağı, SVM ve lojistik regresyon denendi. En yüksek başarı lojistik regresyonla alındı (duyarlılık yaklaşık %100, doğruluk yaklaşık %99,85); en düşük başarı makaledeki gibi KNN ile alındı (yaklaşık %85,52). Yazarlar KNN'in düşük başarısını tembel öğrenen (lazy learning) bir algoritma olmasına bağlamıştır. KNN'de $k$ = 2, 3, 5, 8 değerleri denendi ve en iyi sonuç veren 3 seçildi; $k=1$ literatürde genelde kullanılmaz. MLP'de öğrenme oranı ve momentum gibi hiperparametreler denendi. Ayrıca 2, 3 ve 5 katlı çapraz doğrulama yapıldı; yine lojistik regresyon en iyi, KNN en düşük çıktı.

## 11. IoT'de Derin Öğrenmeyle Korsan Yazılım ve Kötü Amaçlı Yazılım Tespiti

### 11.1 Tehditler

Nesnelerin interneti (IoT), fiziksel nesnelerin Bluetooth ve Wi-Fi gibi teknolojilerle birbirine ya da daha büyük sistemlere bağlandığı ağdır. Bağlı cihaz sayısı arttıkça ağlar ve veri miktarı büyür, sürekli erişilebilir cihazlar saldırılara açık hale gelir. Makale iki tehdide odaklanır:

- Yazılım korsanlığı: başkasının kaynak kodunu yasa dışı biçimde, tersine mühendislikle alıp kendi koduymuş gibi kullanmak.
- Kötü amaçlı yazılım (malware): IoT cihazlarının işlevini bozmak, kritik bilgi toplamak, sistemlere erişmek ya da istenmeyen reklam göstermek için kullanılan yazılım.

Makalenin cevap aradığı sorular: büyük veri kümeleri yüksek başarıyla nasıl işlenir, kötü amaçlı yazılım öznitelikleri daha az hesaplamayla nasıl çıkarılır ve daha az ek yükle nasıl tespit yapılır.

### 11.2 Mimari

Mimari modelde (ekrandan, 02:40:00) bulut servisleriyle entegre dört veri tabanı vardır: bütün ağ trafiği, önceki veri kümelerinin listesi, tespit edilen yeni saldırı türleri (imzalar) ve IoT cihazları için korsan yazılımlar. Ham trafik önce veri ön işleme modülüne, oradan iki algılama modülüne gider; algılama modülleri ikinci ve dördüncü veri tabanlarından öğrenir. Kötü amaçlı bir etkinlik bulunursa sistem yöneticisine uyarı gönderilir.

Kötü amaçlı yazılım analizi:

- İkili dosya alınır ve onaltılık dizelere dönüştürülür.
- Dizeler 8 bitlik vektörlere bölünür; her vektör $2^8 = 256$ değerden birini, yani 0-255 arası bir tam sayıyı temsil eder.
- 8 bitlik vektörler iki boyutlu renkli görüntü matrisine dönüştürülür; değerler kırmızı, yeşil ve mavi tonlarla çizilir. Böylece kötü amaçlı yazılım tespiti bir görüntü sınıflandırma problemine dönüşür.
- Görüntü derin evrişimli sinir ağına verilir: evrişim katmanları (ReLU) öznitelik çıkarır ve gürültüyü azaltır, havuzlama katmanları yararlı bilgiyi koruyarak veri yükünü azaltır, tam bağlı katman iki boyutlu yapıyı tek boyuta indirir ve softmax sınıflandırma yapar. Diyagramda boyutlar 192×192×64'ten başlayıp 96×96×128, 48×48×256, 24×24×512, 12×12×512, 6×6×512 üzerinden 1×1×1024'e iner.

Korsan yazılım analizi:

- Kaynak kodlar ön işlemeden geçirilir, tokenlara ayrılır, her tokenın katkısını ayarlamak için ağırlıklandırılır ve gerekirse normalize edilir.
- Giriş katmanı (ReLU), gizli katmanlar (ReLU), aşırı uydurmayı azaltan dropout katmanı ve sigmoid çıkış katmanından oluşan derin sinir ağı, farklı programlama dillerindeki benzer kaynak kodlarını (intihali) bulur.

### 11.3 Sonuçlar

Korsan yazılım tespitinde C++, Java ve Python kaynak kodlarıyla %96 doğruluk raporlanmıştır. Kötü amaçlı yazılım tespitinde 14.733 kötü amaçlı ve 2.486 zararsız örnekle F-ölçüsü %97,44'tür. Görüntü boyutu önemlidir: 229×229 görüntüyle F-ölçüsü %97,44, 224×224 ile %95,13'tür. Eğitim ve test başarıları birlikte yüksek, kayıplar birlikte düşük olduğu için aşırı uydurma (eğitim yüksek, test düşük) ya da eksik uydurma görülmemiştir. Karmaşıklık matrisinde kötü amaçlı yazılımların yaklaşık %90'ı, zararsız yazılımların yaklaşık %99'u doğru sınıflandırılmıştır.

**Soru (hoca):** Bu çalışmada veri paylaşılmış mı? **Cevap:** Sunucu ayrıntılı bir veri seti göremediğini söyledi.

## 12. GRU ve Thompson Örneklemesi ile Dinamik Slate Tavsiyesi

### 12.1 Problem

Platformlar içeriklerini "feed" ya da "slate" denen öğe listeleriyle sunar. Arama listesi kullanıcının açık sorgusundan, öneri listesi ise kullanıcının sitedeki önceki etkileşimlerinden oluşur. Kullanıcı listeyi ne kadar kaydıracağına ve hangi öğeye tıklayacağına karar verir; bu davranış tercihlerle ilgili bir geri bildirim sinyalidir. Tavsiye sistemi ajan, kullanıcılar ortamdır; sistem kullanıcıyla tekrar tekrar etkileşerek onun ilgisini öğrenir. Kullanıcı bir slate'teki öğeye tıklarsa sistem buna göre yeni bir slate üretir, tıklamazsa farklı bir slate üretir. Problem bağlamsal çok kollu haydut (contextual multi-armed bandit) olarak kurulur. Makalede ayrıca kaydırma uzunluğu da modele katılmıştır.

### 12.2 Model ve Stratejiler

Kullanıcının tıklama geçmişine dayanarak bir slate'teki her öğenin tıklanma olasılığını tahmin eden Bayesçi bir GRU (gated recurrent unit) modeli geliştirilmiştir. Bunun üzerine üç tavsiye stratejisi kurulmuştur:

- Açgözlü MAP (greedy maximum a posteriori) (ekrandan, 02:55:00): önce maksimum sonsal olasılık tahmini alınır, $\theta_{MAP} = \arg\max_\theta q_{\phi^*}(\theta)$; sonra bütün $i$ öğeleri ilgililik puanları $r_{\theta_{MAP}}(t_u+1, u, i)$'ye göre sıralanarak bir sonraki slate oluşturulur. Burada $q$ varyasyonel yaklaşımdaki marjinal Gauss dağılımıdır.
- Tek Thompson örneklemesi: parametre seti sonsal dağılımdan bir kez örneklenir ve slate buna göre kurulur.
- In-slate Thompson örneklemesi: slate içindeki her pozisyon için sonsal dağılımdan ayrı örnekleme yapılır. Keşif derecesi tek örneklemeye göre daha yüksektir. Slate'ler arasında çeşitlilik yerine her slate'in içine çeşitlilik getirildiği için kullanıcının ilginç bir şey bulma olasılığı ve tıklanma oranı artar. Bir öğe listede zaten varsa çıkarılır.

<!-- BELİRSİZ: Problem formülasyonundaki denklemlerin (permütasyon kümesi, kullanıcı ve etkileşim indisleri) tam biçimi karelerde okunamadı. -->

### 12.3 Veri ve Deneyler

Veri, Norveç'te çevrim içi bir ikinci el pazar yerinden toplanmıştır. Kullanıcıların 30 günlük davranışı (önerilen slate'ler, kaydırma uzunluğu, tıklamalar) kaydedilmiş ve veri kamuya açılmıştır. Tıklamaların yaklaşık %80'i aramadan, %20'si tavsiyeden gelmiştir. Veri 37,4 milyon etkileşim, 2,3 milyon kullanıcı ve 290 gruba ait 1,3 milyon öğeden oluşur.

Araştırma soruları: (1) tavsiye sistemi bütün öğeler yerine slate'te gerçekten görülen öğelerin olasılığını kullanınca iyileşir mi; (2) belirsizlikten yararlanan stratejiler artan çeşitlilik ve daha iyi öğrenme sayesinde tavsiyeleri iyileştirir mi, yoksa keşif sırasındaki optimal olmayan eylemler yüzünden zarar mı görür; (3) öğeleri modellerken hiyerarşik önsel dağılımlar kullanmak faydalı mıdır. Ayrıca GRU'daki doğrusal olmayan dinamiklerin daha basit doğrusal bir varyanta göre fayda sağlayıp sağlamadığı test edilmiştir. Birinci ve üçüncü soru çevrim dışı (önceden toplanmış veriyle) ve çevrim içi, ikinci soru yalnız çevrim içi (gerçek kullanıcılarla) deneyle incelenmiştir. Çevrim içi deney kullanıcı katılımını doğrudan ölçtüğü için en iyi değerlendirmedir, ama pahalıdır ve yeniden üretilmesi zordur.

**Soru (hoca):** Bu veriye ulaşabiliyor musun? **Cevap:** Sunucu verinin makalede verilen GitHub adresinde mevcut olduğunu gösterdi.

## 13. NLI Verisinden Evrensel Cümle Temsillerinin Denetimli Öğrenimi

### 13.1 Fikir

Doğal dil işlemede o zamana kadar aktarım öğrenmesi çoğunlukla kelime gömmeleriyle, cümle düzeyinde ise denetimsiz öğrenmeyle elde edilen vektörlerle (örneğin SkipThought) yapılıyordu. Görüntü işlemede ImageNet gibi büyük veri setlerinde önceden eğitilmiş modeller başka görevlere aktarılır. Bu makale, benzer şekilde denetimli bir görevden (doğal dil çıkarımı, NLI) evrensel cümle temsilleri öğrenilebileceğini göstermeye çalışan deneysel bir çalışmadır. Kelime yerine cümle ve cümle öbeği düzeyinde çalışmak anlamsal bütünlük açısından daha mantıklıdır.

### 13.2 Veri ve Mimari

SNLI veri seti insanlar tarafından oluşturulmuş ve elle etiketlenmiş yaklaşık 570 bin İngilizce cümle çiftinden oluşur. Her örnekte bir öncül (premise) ve bir hipotez vardır; etiketler entailment (gerektirme), neutral (nötr) ve contradiction (çelişki)'dir. Ekrandaki tabloda (ekrandan, 03:15:00) SNLI (NLI, 560k), SICK-E (NLI, 10k), SICK-R (STS, 10k) ve STS14 (STS, 4,5k) görevleri örnekleriyle verilir; örneğin "Two women are embracing while holding to go packages." öncülü ile "Two woman are holding packages." hipotezi entailment etiketlidir. STS etiketleri 0 ile 5 arasında puanlardır.

Eğitimde iki cümle aynı kodlayıcıdan ayrı ayrı geçirilir, elde edilen vektörler birleştirilir ve 3 sınıflı bir softmax ile sınıflandırılır. Kodlayıcı olarak LSTM, GRU, BiLSTM (ortalama ve maksimum havuzlamalı), self-attention ağları ve hiyerarşik evrişimli ağlar gibi yedi mimari denenmiştir. Sunucu, havuzlama yönteminin (ortalama ya da maksimum) sonuçta büyük fark yaratabildiğini vurguladı.

### 13.3 Aktarım Görevleri ve Sonuçlar

Öğrenilen temsiller duygu analizi, soru tipi tespiti, ürün incelemeleri, öznellik/nesnellik, görüş kutupluluğu, gerektirme ve anlamsal ilişki (SICK-E, SICK-R; Pearson korelasyonuyla puanlanır), STS ve görüntü başlıklandırma gibi 12 aktarım görevinde denenmiştir. Maksimum havuzlamalı BiLSTM diğer kodlayıcılardan ve GloVe, fastText, word2vec gibi denetimsiz temsillerden çoğu görevde daha iyi sonuç vermiştir. Asıl hedef olan SkipThought'u da geçmiştir: SkipThought 64 milyon cümleyle bir aydan uzun eğitilirken bu model yaklaşık 570 bin cümleyle tek GPU'da bir günde eğitilmiştir.

COCO görüntü-başlık görevinde (ekrandan, 03:20:00), ResNet öznitelikleriyle önceki SkipThought tabanlı çalışmalar başlık skorunu %37,9'a, görüntü erişimini %30,6'ya çıkarmıştı; bu çalışma skorları 37,9'dan 42,4'e ve 30,6'dan 33,2'ye taşımıştır. Sunucu, bu görevde %30-40 düzeyindeki skorların yüksek sayıldığını belirtti. Veri seti Stanford NLP grubunun sitesinde kamuya açıktır.

## 14. Örnek Sorular

**Soru 1** (derste sözlü, 00:08:26): Silinebilir öğe kümesi madenciliğindeki bitmap tablosunda D ve G satırlarındaki 1'ler ne anlama gelir? D ile G ürün mü, malzeme mi?

> **Cevap (derste verildi):** D, G ve H malzemedir (öğedir). Bitmap'in her konumu bir ürüne karşılık gelir ve uzunluğu ürün sayısı kadardır. Bir konumdaki 1, o ürünün kümedeki malzemelerden en az birini kullandığını, yani küme silinirse o ürünün üretilemeyeceğini gösterir.

**Soru 2** (ekrandan, 00:10:00): Tabloda D'nin bitmap'i $(0,0,0,0,0,0,1,1,1,0,0)$ ve kazancı 350, G'nin bitmap'i $(0,0,0,0,0,0,1,0,0,0,0)$ ve kazancı 200'dür. DG kümesinin bitmap'i ve kaybettireceği kazanç nedir?

> **Çözüm (derste verilmedi):** Yeni kümenin bitmap'i bit düzeyinde VEYA ile bulunur: $(0,0,0,0,0,0,1,1,1,0,0) \lor (0,0,0,0,0,0,1,0,0,0,0) = (0,0,0,0,0,0,1,1,1,0,0)$. G'nin etkilediği tek ürün (7. ürün) D'nin etkilediği ürünler arasında zaten olduğu için DG silindiğinde üretilemeyen ürünler D'ninkilerle aynıdır ve kayıp kazanç 350'dir (python ile kontrol edildi). Kazançlar toplanmaz; etkilenen ürünlerin birleşiminin kazancı alınır.

**Soru 3** (derste sözlü, 01:38:16): Normal davranış örnekleri anormal örneklerden çok daha fazla olan bir veri setinde model nasıl kurgulanmalıdır?

> **Cevap (derste verildi, kısa):** Hoca, belirgin bir veri dengesizliği olduğunu ve veriyi dengeye getirip modeli öyle kurmanın iyi bir çözüm olabileceğini söyledi.

> **Çözüm (derste verilmedi):** Azınlık sınıfı aşırı örneklenebilir (örneğin SMOTE), çoğunluk sınıfı alt örneklenebilir ya da sınıf ağırlıkları kullanılabilir. Değerlendirmede yalnız doğruluğa bakılmamalı; azınlık sınıfı için duyarlılık, F1 ve ROC/PR eğrileri incelenmelidir. Bölme yapılırken sınıf oranları korunmalıdır (tabakalı bölme).

**Soru 4** (derste sözlü, 01:54:38): Altı veri madenciliği aracı karşılaştırılırken karşılaştırmanın adil olması için eğitim ve test verisi nasıl verilmelidir?

> **Çözüm (derste verilmedi):** Veri baştan bir kez eğitim ve test olarak bölünmeli (ya da aynı katlarla çapraz doğrulama yapılmalı) ve bütün araçlara aynı bölmeler verilmelidir. Ön işleme adımları ve mümkünse model parametreleri de eşitlenmelidir; aksi halde farkın araçtan mı, bölmeden mi, varsayılan parametrelerden mi geldiği ayırt edilemez.

**Soru 5** (ekrandan, 02:05:00): Bir yöntemin hassasiyeti 0,99, tespit olasılığı 0,7 olarak verilmiştir. F1 skoru nedir?

> **Çözüm (derste verilmedi):** $F_1 = \frac{2PR}{P+R} = \frac{2 \cdot 0{,}99 \cdot 0{,}7}{0{,}99 + 0{,}7} = \frac{1{,}386}{1{,}69} \approx 0{,}82$. Bu, tablodaki değerle aynıdır (python ile kontrol edildi).

## Dersin Toparlaması

Bu derste on iki makale sunumu üzerinden veri madenciliğinin farklı alanlardaki uygulamaları görüldü. Sık öğe kümesi mantığı silinebilir öğe kümesi madenciliğinde ve sağlık verisindeki Apriori kullanımında, kümeleme kuantum kümelemede, sınıflandırma algoritmaları kalp hastalığı, akıllı ev, akıllı şebeke ve kötü amaçlı yazılım çalışmalarında, tavsiye sistemleri ise matris çarpanlarına ayırma ve haydut (bandit) yaklaşımlarıyla ele alındı. Birçok çalışmada KNN'in en düşük başarıyı verdiği, karar ağacı ve Random Forest gibi açıklanabilir modellerin özellikle tıbbi uygulamalarda tercih edildiği görüldü.

Hocanın sunumlar boyunca altını çizdiği noktalar, iyi bir veri madenciliği çalışmasının ne gerektirdiğini özetler: verinin kamuya açık ve doğru sürümünün kullanılması, veri dengesizliğinin fark edilip ele alınması ve yöntem ya da araç karşılaştırmalarında aynı veri bölmesinin kullanılarak adil bir deney kurulması.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
