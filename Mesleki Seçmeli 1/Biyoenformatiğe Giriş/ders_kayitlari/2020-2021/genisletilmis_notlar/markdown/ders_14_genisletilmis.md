# Ders 14 Genişletilmiş Notu: Biyoenformatikte Görselleştirme: Algı, Görsel Bilgi İşleme, Görselleştirme Yöntemleri ve İlkeleri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Görselleştirmeye giriş ve tanımlar
- 2. Algı, duyular ve görsel bant genişliği
- 3. Görselleştirmenin avantajları
- 4. Veri görselleştirme ve bilgi görselleştirme
- 5. Görselleştirmenin amaçları ve anahtar soru
- 6. Görsel ve sözel bilginin işlenmesi
- 7. Bir resim bin kelimeye bedel mi?
- 8. Göstergebilim ve bilişim
- 9. Hesaplama bağlamında tanımlar
- 10. Görselleştirme süreci ve insan-bilgisayar etkileşimi
- 11. Ware'in algısal görsel işleme modeli
- 12. Görselleştirme yöntemlerinin sınıflandırılması
- 13. Görselleştirme ilkeleri: grafikler ve veri türleri
- 14. Dikkat öncesi işleme ve Gestalt ilkeleri
- 15. Algısal doğruluk, renk ve yanılsamalar
- 16. Tufte'nin ilkeleri
- 17. Animasyon
- 18. Perl ile görselleştirme
- 19. Biyoenformatikte görselleştirme örnekleri

## 1. Görselleştirmeye giriş ve tanımlar

Ders, görselleştirme tekniklerinin biyoenformatiğin önemli bir parçası olduğu tespitiyle başlar. Slayttaki ifadeyle, artan veri miktarı ve bu verinin karmaşıklığı daha iyi insan-veri arayüzlerini gerekli kılar (ekrandan, 00:15:00). Bugünkü hesaplama gücüyle çok büyük miktarda veri işlenir ve bu veriden bilgi çıkarılır. Bu bilginin tüketicisi ise insandır. Veri analiziyle üretilen bilginin tüketiciye olabildiğince kesin ya da olabildiğince anlaşılır biçimde aktarılması gerekir. Hocaya göre modern biyoenformatik dünyasında çok daha etkili sunum sistemlerine ihtiyaç vardır ve bu sistemlerin genellikle ek etkileşimli yetenekleri olmalıdır.

### 1.1 Sözlük tanımları

Hoca önce birkaç sözlüğün görselleştirmeyi nasıl tanımladığını karşılaştırdı:

- American Heritage Dictionary: bir şeyin ya da bir kavramın zihinsel imgesini oluşturmak.
- Merriam-Webster: zihinsel bir görsel imge oluşturmak.
- Concise Oxford Dictionary: bir şeyin zihinsel imgesini oluşturmak.
- Cambridge Dictionary: birini ya da bir şeyi hayal etmek ya da hatırlamak için zihinde resmini oluşturmak.

İlk üç tanım neredeyse aynıdır; yalnız ifadeler biraz değişir. Cambridge tanımı hayal etme ve hatırlama amacını da kattığı için daha kapsamlıdır.

### 1.2 Bilimsel tanımlar ve algı

Slaytta görselleştirme için şu tanımlar verildi (ekrandan, 00:20:00):

- Görselleştirme, insanların bir veri kümesinin belirli bir özelliğini anlamasına yardım eden resimlerin üretilmesi ve sunulmasıdır; veriyi insanlar için anlamlı kılar.
  - Bu tanım biraz fazla dardır, çünkü resimler (görüntüler ya da grafikler) bilgiyi temsil etmenin yollarından yalnızca biridir.
- Verinin ya da kavramların grafiksel temsili.
- Görselleştirme, algı (perception) teknolojileri adı verilen genel sınıfın en yaygın kullanılan üyesidir.

Hoca, bilimsel alanlarda yalnız resimlerin değil, verinin ya da kavramların grafiksel temsillerinin ve taslaklarının da kullanıldığını, bu yüzden "verinin ya da kavramların grafiksel temsili" ifadesinin görselleştirme anlayışımıza eklenmesi gerektiğini söyledi.

Görselleştirme bir algı teknolojisi olduğuna göre algının da tanımlanması gerekir. Slayta göre algı:

- bir şeyi duyular yoluyla görme, duyma ya da fark etme yeteneğidir;
- bir şeyin nasıl görüldüğü, anlaşıldığı ya da yorumlandığıdır.

Algı ile insan biyolojisi arasında duyular yoluyla doğrudan bir bağ vardır. Ders bu noktadan duyulara geçer.

## 2. Algı, duyular ve görsel bant genişliği

### 2.1 Duyular ve gelişim

Hoca öğrencilere biyolojik olarak kaç duyumuz olduğunu sordu; cevap beştir (bazen altı dendiği de olur). Duyular dış dünyadan veri alan algılayıcılardır.

Hoca ardından yeni doğan bir bebeğin çevresini en çok hangi duyuyla algıladığını sordu ve kendisi cevapladı: büyük olasılıkla koku. Yeni doğanlar hemen göremez, belki iyi duyamaz, ama koku duyuları çok iyidir; annelerini başkalarından kokuyla ayırt edebilirler. Sonra hızla tat duyusuna yönelirler: bebekler her şeyi tatmaya, çevreleriyle tat yoluyla iletişim kurmaya çalışır. Yaşları ilerledikçe algının en önemli kanalı görme olur. Görselleştirmenin önemi buradan gelir.

Hocanın verdiği orana göre gören, duyan ve tat alan normal bir yetişkinde algılanan bilginin yaklaşık %80'i görme yoluyla gelir; kalan %20'si işitme, dokunma ve tat gibi diğer duyularla gelir ve tek tek oranları oldukça küçüktür. Bu nedenle bilgisayar biliminde görsel algıya dayalı alan çok geniştir. Hoca, konuşma ya da ses işlemenin de önemli bir alan olduğunu ekledi, çünkü insanlar arası iletişimin en etkili yolu konuşmadır. Ama bilgisayarla algı söz konusu olduğunda görsel kanal öne çıkar. Hoca, birkaç saatlik bir derste her şeyin verilemeyeceğini, amacın görselleştirmenin önemi konusunda farkındalık kazandırmak olduğunu söyledi.

> **Ek bilgi (derste anlatılmadı):** "Algının %80'i görseldir" oranı popüler kaynaklarda sık geçen yuvarlak bir sayıdır; kesin bir bilimsel ölçüm olarak değil, görmenin baskınlığını anlatan bir yaklaşık değer olarak okunmalıdır. Büyük olasılıkla hoca da bu anlamda kullanmıştır.

### 2.2 Ek tanımlar

Tanımları tamamlamak için slaytta şu ek tanımlar geçti:

- Görselleştirme, sembolik olanı geometrik olana dönüştürerek zihinsel bir model oluşturmayı sağlayan ve beklenmedik içgörüleri besleyen bir bilgisayar bilimi yöntemidir. Hocaya göre buradaki önemli yön "beklenmedik içgörü"dür: bir kavramı ya da olguyu görselleştirerek, başka türlü belirgin olmayan özelliklerini görebiliriz.
- Doğal algı yollarımızı en iyi destekleyen yapay belleği bulmak. Hoca bunu bilgisayar ortamında görselleştirme yoluyla insan algısının bir tür taklidi olarak yorumladı.
- Görsel sistemi kullanarak karşılaştırma, örüntü tanıma, değişim fark etme ve diğer bilişsel becerileri kolaylaştırmak için bilginin uzamsal ya da grafiksel temsillerle betimlenmesi.

### 2.3 Diğer duyular biyolojik veriyi temsil edebilir mi?

Konu biyoenformatik olduğu için örnekler de çoğunlukla biyoenformatikten seçilir. Görme dışındaki duyuların (koku, tat, dokunma, işitme) biyolojik veriyi temsil etmek için kullanılmasının kavramsal bir engeli yoktur. Ama çok pratik sınırlamalar vardır: biyolojik veriyi işitme, tat ya da dokunma yoluyla nasıl temsil edeceğiz? Hoca, belki birinin DNA'daki belirli bölgeleri "duyabileceğini" ya da kümeleme sonuçlarını koklayabileceğini söyleyerek bunun mümkün olabileceğini ama zor olduğunu belirtti.

Hayvanlar için durum farklıdır. Köpeklerin bazılarının, eğitimli ya da eğitimsiz, kansere yol açan bir mutasyonun dokuda yarattığı değişikliği koklayarak kanserli dokuyu ayırt edebildiği bildirilmiş vakalar vardır, çünkü koku duyuları son derece gelişmiştir. Köpekler insanları da kokularıyla ayırt eder. Yani köpekler için koku biyolojik veriyi algılamanın çok iyi bir yolu olabilir; bizim içinse görsel algı çok üstündür. Bu yüzden çoğu durumda diğer duyular yerine görsel teknikler kullanılır.

### 2.4 Bant genişliği

Görsel algının insan için diğer duyulardan daha önemli olmasının nedeni bant genişliğidir. Bant genişliği farklı bağlamlarda birim zamanda iletilebilen bilgi miktarını (ör. saniyedeki bilgi miktarı) ifade eder. Bir iletişim kanalının bant genişliği, kanaldan iletilen veri miktarıdır. Algı için de duyularımız yoluyla birim zamanda algıladığımız veri miktarı söz konusudur. Yetişkin insanda görsel sistem o kadar gelişmiştir ki diğer duyulara göre son derece büyük bir işleme kapasitesine sahiptir.

Hoca örnek olarak fotoğrafik belleği olan kişileri verdi: bir romanın bir sayfasını okumak ya da dinlemek zaman alır, ama bazı kişiler sayfaya bakıp onun "fotoğrafını çeker" ve çok hızlı okur. Çoğu durumda görsel algı bant genişliği bakımından diğer duyulardan üstündür.

### 2.5 Örüntü tanıma ve evrim

Veriyi sunarken temel motivasyonumuz, iletmek istediğimiz bilgiyi izleyiciye olabildiğince hızlı ve olabildiğince çok aktarmaktır. Çoğu durumda amaç bilgiyi özetlemek ve örüntülerin fark edilmesini sağlamaktır. İnsanın görsel sistemi örüntü tanımada çok başarılıdır, çünkü milyonlarca yıl boyunca bu yetenek lehine sürekli bir seçilim baskısı olmuştur; bu bir tür evrimdir.

Özel durumlarda diğer duyular da gelişir. Görme engelli biri görsel algıyı kullanamadığı için diğer duyularını, özellikle işitmeyi geliştirir. Elbette işiterek göremez ama işitmeyi çevrede gezinmek ve olanları algılamak için çok etkili kullanabilir. Karanlıkta yaşayan hayvanlarda işitme ve koku son derece gelişmiştir. Görsel sistemin nasıl çalıştığı ve biyolojik yapısı ayrı bir dersin konusudur ve bu dersin kapsamı dışındadır. Aynı görsel sistem, biyolojik veri kümelerinden türetilen soyut diyagramları analiz etmekte de mükemmeldir; görsel temsillerin biyobilimlerde bu kadar yaygın olmasının nedeni budur.

## 3. Görselleştirmenin avantajları

Slayttaki ilk iki avantaj şunlardır (ekrandan, 00:40:00):

- Görselleştirme çok büyük miktarda veriyi kavrama yeteneği sağlar.
- Görselleştirme, önceden beklenmeyen, ortaya çıkan (emergent) özelliklerin algılanmasını sağlar.

Hoca burada istatistiksel veri analizi konusunu hatırlattı: ilk adım verinin dağılımı hakkında genel bir fikir edinmek, sonra veri türüne göre histogram ya da çubuk grafik gibi tekniklerle görselleştirmekti. Büyük bir veri dosyasının ham hâlinden göremeyeceğiniz şeyleri, örneğin dağılımın sağa ya da sola çarpık olduğunu, bir grafik ya da olasılık yoğunluğu çizimiyle hemen görebilirsiniz. Bu, ham biçimde normalde belirgin olmayan bilgiyi verir.

Devamında sayılan avantajlar:

- Görselleştirme verideki sorunların hemen görünür olmasını sağlar. Uygun bir görselleştirmede verideki hatalar ve artefaktlar çoğu zaman göze çarpar. Örneğin bir kutu-bıyık (box and whiskers) grafiğinde hataları, artefaktları ya da aykırı değerleri görebilirsiniz. Bu nedenle görselleştirme sanayide kalite kontrolde çok değerli olabilir.
- Verinin hem büyük ölçekli hem küçük ölçekli özelliklerinin anlaşılmasını kolaylaştırır.
- Hipotez oluşturmayı kolaylaştırır.

## 4. Veri görselleştirme ve bilgi görselleştirme

Genel görselleştirme kavramından sonra hoca, veri görselleştirme ve bilgi görselleştirme kavramlarını ayrı ayrı tanımladı.

### 4.1 Veri görselleştirme

Veri görselleştirme, verinin resimsel ya da grafiksel bir biçimde sunulmasıdır. Karar vericilerin analitik sonuçları görsel olarak görmesini, böylece zor kavramları kavramasını ya da yeni örüntüleri fark etmesini sağlar. Bu nedenle karar verme için çok önemlidir.

Aynı kavramın farklı bir ifadesi: veri görselleştirme, nicel (quantifiable) verinin genellikle çizelge, grafik, harita gibi araçlarla grafiksel temsilidir. Buradaki anahtar sözcük "nicel"dir. Bu temsiller elle, kalem ve kâğıtla da çizilebilir ama bu çok zaman alır; büyük miktarda veride kalem-kâğıt yöntemi neredeyse imkânsızdır. Bu yüzden otomatik yöntemler, yani bilgisayarlar ve hesaplama teknolojileri kullanılır.

### 4.2 Bilgi görselleştirme (infografik)

Bilgi görselleştirme, infografik olarak da bilinir. Bir ya da daha fazla veri görselleştirmesini grafik ya da metin gibi veri dışı öğelerle birleştiren grafiksel bir temsildir. Amacı ilişkileri göstermek, bir süreci göstermek ya da yalnız veriden kendiliğinden çıkarılamayacak bir hikâye anlatmaktır. Bu yüzden bir infografik, verinin ve bağlamının anlaşılmasıyla birlikte yaratıcı bir sürecin uygulanmasını gerektirir.

### 4.3 Büyük meydan okuma: algı ve biliş

Slayttaki ifadeyle büyük meydan okuma, yalnız büyük miktarda veriyi göstermenin hesaplama yöntemlerine değil, bu büyük verinin hem algılanmasına hem bilişine (cognition) odaklanmaktır (ekrandan, 00:45:00). Bilgisayarla görselleştirme, grafik ve görüntü üreten hesaplama yöntemlerini, insan biyolojisine ve bilişsel bilimlere daha yakın olan algı ve biliş kavramlarıyla birleştirir: biyolojinin örüntüleri nasıl tanıdığı ve duyulardan gelen veriyi nasıl yorumladığı.

Bir yön de bilgisayarla görselleştirme sürecinin doğal görselleştirme sürecini yansıtacak biçimde nasıl iyileştirilebileceğidir. Algı sistemlerimiz soyut nesneler ve imgeler için değil, hayatta kalmak ve dış çevreyi anlamak için tasarlanmıştır; yani hayatta kalma içgüdüsüyle ilişkilidir.

### 4.4 Tıbbi görselleştirme

Görsel analiz, tıbbi görselleştirmenin temel bir bileşeni hâline gelmektedir. Nedeni karmaşık, çok boyutlu, zamana bağlı, karma modaliteli, benzetim ve çok denekli veri kümelerinin hızla artan rolü ve erişilebilirliğidir. Tıbbi cihazlardan çok büyük miktarda veri gelir. Verinin büyüklüğü, karmaşıklığı ve heterojenliği, tanı ve tıbbi araştırma için görsel analiz tekniklerini gerekli kılar. Daha da önemlisi, tedavi planlama ve değerlendirmede de kullanılır: örneğin radyoterapi planlama ve kemoterapi sonrası değerlendirme.

## 5. Görselleştirmenin amaçları ve anahtar soru

### 5.1 Amaçlar

Bilgi görselleştirmenin amaçları:

- Keşfetmek, hesaplamak, analiz etmek ve bilgi üzerine akıl yürütmek.
- Veriyi ya da bilgiyi iletmek, açıklamak; karar vermek ve akıl yürütmek.
- Süslemek: hocaya göre bu, sonuçları güzel sunmak demektir.

Daha somut olarak görselleştirme:

- büyük veri kümelerini tutarlı kılmalı,
- çok büyük miktarda bilgiyi derli toplu sunmalı,
- bilgiyi farklı bakış açılarından sunmalı,
- bilgiyi genel, küresel görünümden çok ayrıntılı görünüme kadar farklı ayrıntı düzeylerinde sunmalı,
- görsel karşılaştırmaları desteklemeli,
- veri hakkında hikâye anlatmalıdır.

### 5.2 Neden görselleştirme?

Slaytın ilk maddesi, gözü örüntü tanıma için kullanmaktır (ekrandan, 00:50:00). Normal görme yetenekleri olan biri olarak imgeleri taramada, tanımada ve hatırlamada iyiyiz. Çevremizde neler olduğunu anlamak, örneğin gelen bir araba gibi bir tehlike olup olmadığını görmek ya da ilginç bir şeyi fark etmek için etrafı tararız. İmgeleri ezberleriz; bir yere tekrar geldiğimizde kolay yol bulmak için önemli noktaları hatırlarız.

Diğer maddeler:

- Grafik öğeler uzunluk, şekil, yön ve doku yoluyla karşılaştırmayı kolaylaştırır.
- Görselleştirmenin özel bir alanı olarak animasyon zaman içindeki değişimi gösterir.
- Renk ayrımlar yapmaya yardım eder.
- Görselleştirme estetik olmalıdır; sunum güzel olmalıdır. Görselleştirmenin sanatla ilişkili bir yanı da vardır.

### 5.3 Anahtar soru

Slayttaki anahtar soru şudur (ekrandan, 01:00:00): soyut bilgiyi, altta yatan anlamı koruyarak ve aynı zamanda yeni bir içgörü sağlayarak görsel bir temsile nasıl dönüştürürüz? Hocaya göre görselleştirmenin asıl zorluğu budur. Ders bu noktada bir ara verir.

## 6. Görsel ve sözel bilginin işlenmesi

### 6.1 İkili kodlama kuramı

Aradan sonra slaytta "Sözel Bilgi ve Görsel Bilgi" konusu açıldı (ekrandan, 01:05:00): koku (olfactory), tat (gustatory) ve dokunma (haptic) bilgisi bir yana bırakılır ve ikili kodlama (dual-coding) kuramına (Paivio ve Csapo, 1973) göre görsel bilgi (imgeler) ile sözel bilgi (konuşulan ve yazılan doğal dil) ayrılır.

Görsel bilgi imgelerin algılanmasıdır. Sözel bilgi ise konuşulan ve yazılan doğal dildir ve iki farklı duyuyla algılanır: aynı metin, konuşma olarak işitme duyusuyla (kulakla), yazı olarak görme duyusuyla (gözle) algılanır. Sonuçta bilgi, söylenmiş ya da yazılmış olsun, aynıdır. İnsanın bu iki tür bilgiyi nasıl yorumladığı ikili kodlama kuramıyla açıklanır.

İkili kodlama kuramı, insanın sözel ve sözel olmayan bilgiyi ayrı ama birbiriyle ilişkili sistemlerde işlediği ve temsil ettiği bir biliş kuramıdır. Örneğin beyin "ağaç" sözcüğü için, bir ağacın imgesi için kullandığından farklı bir temsil kullanır. İkisi de aynı kavramdır ama biri imgeyle, öteki sözcükle temsil edilir.

<!-- BELİRSİZ: 01:07:14-01:10:00 arasında altyazı yok; ikili kodlama kuramının devamı ve anlamsal belirsizliğe geçiş nota alınamadı. -->

### 6.2 Anlamsal belirsizlik

Slayta göre en zor sorun doğal dilimizin anlamsal belirsizliğidir (ekrandan, 01:10:00). Bu, hesaplama yaklaşımları için büyük bir meydan okumadır, çünkü Von Neumann makineleri bağlamı bilmez. Bir bilgisayar burnun "akabileceğini" (İngilizcede "nose running") ve ayağın "kokabileceğini" (feet smell) bilmez. Slayttaki resimde burun akması gösterilir: burada "koşmak" değil, grip gibi bir hastalık sonucu burnun akması kastedilir. Slayta göre çözümlerden biri, makineleri bağlamı öğrenecek biçimde eğittiğimiz makine öğrenmesi yaklaşımlarıdır.

Anlamsal belirsizlik, bir sözcüğün çoğu zaman birden fazla anlamı olması demektir. Hoca örnek olarak "cell" sözcüğünü aldı. Biyolojik bağlamda hücre, bilinen bütün canlıların temel yapısal, işlevsel ve biyolojik birimidir; yaşamın en küçük birimi olduğu için yaşamın temel yapı taşı denebilir. Ama slayttaki resimde pek çok "cell" vardır:

- ünlü dergi Cell,
- yaşamın temel yapı taşı olan biyolojik hücre,
- pil hücresi,
- kablosuz mobil ağ hücresi (radyo ağı hücresi),
- matematiksel topolojide Voronoi hücresi,
- hapishane hücresi,
- kan hücresi,
- tablo (spreadsheet) hücresi,
- uçak ya da otomobil üretiminde üretim hücresi.

Bu, anlamsal belirsizliğin tipik bir örneğidir.

### 6.3 Görsel bilgi işleme (resimler)

Daha iyi anlamak için insanın bilgi işleme sürecine daha ayrıntılı bakılır. Mayer'in çoklu ortam öğrenme kuramına göre algılanan fiziksel görsel uyaranlar (yani imgeler) resimsel olarak işlenir ve bu yüzden bilişsel olarak orijinal fiziksel gerçek dünya verisine benzer.

Süreç şu adımlarla ilerler:

- Resimler fiziksel olarak gözle algılanır ve kısa süre görsel duyusal kayıt (visual sensory register) denen yerde tutulur. Hoca, gözde görme hücreleri olduğunu ve bunların sinir lifleriyle beyne bağlandığını, ama daha fazla biyolojiye girmeyeceklerini söyledi.
- Ancak belirli bir dikkat varsa resimler çalışan bellekte (working memory) temsil edilir.
- Çalışan bellek imge parçalarıyla dolduğunda (bilişsel aşırı yük, cognitive overload), sıradaki etkin bilişsel işlem bu parçaları tutarlı bir yapıya örgütlemektir (ekrandan, 01:15:00).
- Ortaya çıkan bilgi temsili resimsel bir modeldir: kişi resmin ana parçalarının örgütlü bir görsel temsilini kurar.
- Son olarak bu yeni temsili önceki bilgiyle bağlamak için etkin bilişsel işlem gerekir. Bu olursa resim uzun süreli belleğe kaydedilir.

### 6.4 Sözel bilgi işleme (yazılı metin)

Yazılı doğal dil, yani sözcükler, imge olarak algılanır ama metin olarak, sembolik biçimde işlenir. Doğal dilimiz gerçek dünya verisini temsil etmek için bir tür yapay kavramdır. Basılı metin, ikili kanal sistemi için bir bilgi işleme sorunu yaratır: sözcükler görsel olarak sunulduğu için önce gözle algılanır ve çalışan belleğe imge olarak girer, ama konuşulan sözcükler gibi çalışan belleğin işitsel kısmında işlenmesi gerekir. Yani ek bir dönüştürme adımı vardır. Sonuç olarak sözel malzeme görsel kanaldan girdiğinde sistemde karmaşık bir yol izlemek zorundadır ve görsel kanalda paralel algılanan imgelerle dikkat için yarışır.

Hoca bunu derse katılmanın nedeniyle ilişkilendirdi. Slaytlar, sunumlar ve kitaplar gibi yazılı malzeme varken kişi kendi kendine okuyarak öğrenebileceğini düşünebilir. Bu mümkündür ama ek çaba gerektirir. Algı açısından bilgiyi doğrudan duymak okumaktan çok daha etkilidir, çünkü okuma, resmi konuşulan söze çevirmek için beyinde bir işlem gerektirir; bu da daha çok enerji, zaman ve çaba demektir.

### 6.5 Konuşulan metnin işlenmesi

Konuşulan doğal dil ise doğrudan konuşulan sözcük olarak algılanır ve doğrudan işitsel olarak işlenir:

- Metin parçası kulaklar tarafından ses olarak alınır ve işitsel duyusal bellekte geçici olarak tutulur.
- Kişi kulağına gelen seslere dikkat ederse gelen seslerin bir kısmı sözcük-ses tabanı (word sound base) denen yere alınır.
- Bu tabandaki sözcükler dağınık parçalardır; sonraki adım onları tutarlı bir zihinsel yapıya dönüştürmektir. Bu süreçte sözcükler sese dayalı temsilden anlama dayalı temsile geçer.
- Kişi yeni sözcükleri sözcük tabanına katmak için ön bilgisini kullanabilir. Hocaya göre bu, bağlamı sağlar.

Hesaplama yaklaşımlarında bu bağlam şimdilik eksiktir. Hocaya göre makine öğrenmesindeki gelecekteki ilerlemeler önemli bir adım getirebilir, çünkü bu yaklaşımlar çevreden öğrenir.

## 7. Bir resim bin kelimeye bedel mi?

Hoca derse başlarken sorulan soruya döndü: bir resim gerçekten bin kelimeye bedel midir? Cevap duruma bağlıdır. Bazı araştırmacılar bir resmin bazen bir milyar kelimeye bedel olabileceğini savunurken, bazıları bazen metnin imgeden daha iyi olduğunu savunur. Atasözü, karmaşık bir fikrin tek bir imgeyle aktarılabileceğini anlatır ve görselleştirmenin amacını, yani büyük miktarda veriyi hızla algılayıp bilişsel olarak işleyebilmeyi ima eder. Hoca bir benzetme yaptı: imgede bilgi paralel sunulur ve beyinde bir tür paralel işlemeyle işlenir.

### 7.1 Şerit diyagramı

Bir resmin karmaşık bir fikri nasıl açıklayabildiğine iyi bir örnek şerit (ribbon) diyagramıdır. Richardson diyagramı olarak da bilinir ve proteinlerin şematik gösteriminin standart yöntemidir. Slayttaki proteinde farklı renkler proteinin farklı bileşenlerini gösterir.

- Şerit, protein omurgasının genel yolunu ve düzenini gösterir; polipeptit omurgasından geçen düzgün bir eğrinin enterpolasyonuyla üretilir.
- Alfa sarmallar kıvrık şeritler olarak gösterilir.
- Beta iplikler oklar olarak gösterilir.
- Tekrarlamayan kıvrımlar ya da ilmekler ince çizgilerle gösterilir.
- Polipeptit zincirinin yönü yerel olarak oklarla, genel olarak da şeridin boyunca bir renk geçişiyle belirtilebilir.

Bu tür diyagramlar molekül yapısını, bükülme, katlanma ve açılma bilgisini ifade etmek için yararlıdır.

## 8. Göstergebilim ve bilişim

### 8.1 Göstergebilim ve dalları

Slaytın başlığı "Göstergebilim mühendisliği olarak bilişim"dir (ekrandan, 01:25:00). Göstergebilim (semiotics), iletişimin önemli bir parçası olarak işaret ve sembollerin incelenmesidir. Dilbilimden farklı olarak dil dışı işaret sistemlerini de inceler; dilbilimden çok daha kapsamlı bir kavramdır.

Göstergebilim genelde üç dala ayrılır:

- Anlambilim (semantics): işaretler ile onların gönderme yaptığı şeyler arasındaki ilişki; anlamı belirtirler.
- Sözdizim (syntactics): biçimsel yapılarda işaretlerin kendi aralarındaki ilişkiler.
- Kullanımbilim (pragmatics): işaretler ile onları kullanan özneler ya da yorumlayıcılar arasındaki ilişki.

Hoca konunun geniş ve zor olduğunu, tam anlaşılması için birkaç ayrı ders gerektirdiğini, anatomi ve fizyolojiyle, bilişsel bilimlerle, dil ve görüntü işlemeyle ilişkili olduğunu söyledi.

### 8.2 Görsel olduğunu iddia eden üç dil

Slaytta görsel olduğunu iddia eden üç dil örneği gösterildi:

- Mağara resmi: Bir hikâye anlatır. Resme bakınca binlerce yıl önce olanı, birkaç kişinin geyik avladığını anlayabilirsiniz. Mesaj binlerce yıl sonra bile, gören biri tarafından anlaşılır. Hocaya göre imgenin gücü budur.
- Şematik diyagram: Sanal bir ortamı ve insan-bilgisayar etkileşimini oldukça soyut bir düzeyde gösterir; hoca bunun büyük olasılıkla bir sanal gerçeklik blok diyagramı olduğunu söyledi. Bu da size bir şey anlatır.
- Matematiksel ifade: Yüksek düzeyde soyuttur. Ne olduğunu anlamak için matematik eğitimi almış olmak gerekir. Hoca bunun birkaç hafta önce işlenen entropi için bir ifade olduğunu düşündüğünü söyledi.

### 8.3 Gösteren ve gösterilen

Slayta göre bilgisayar bilimi insan zihni için güvenilir bir kavramdan yoksundur; psikoloji ise algoritmalar ve veri yapıları için sağlam kavramlardan yoksundur (ekrandan, 01:30:00). Bu yüzden her iki alanın da yer bulduğu bir kurama ihtiyaç vardır. Göstergebilim iki bilimi birleştirir: fiziksel olan gösteren (signifier), psikolojik olan gösterilen (signified) diye adlandırılır. Göstergebilim işaretlerin bilimi olduğu için temsillerden, algoritmalardan ve veri yapılarından gösteren olarak, son kullanıcının yorumundan (alan kavramlarından) ise gösterilen olarak söz edebilir. Ancak yalnız hesaplama süreçlerinin yorumu etkileyen kısımları ve yorumların hesaplamadan etkilenen kısımları göstergebilim yöntemleriyle analiz edilebilir.

> **Ders sonrası not:** Altyazıda hocanın cümlesi "physical science makes solid concepts for algorithms and data structures" diye geçiyor. Slaytta ise "psychological science lacks solid concepts for algorithms and data structures" yazıyor; doğrusu slayttaki ifadedir (psikoloji bu kavramlardan yoksundur).

## 9. Hesaplama bağlamında tanımlar

Hoca bizi ilgilendiren hesaplama bağlamındaki tanımları tekrar verdi:

- Görselleştirme, sembolik olanı görsel, yani geometrik olana dönüştürerek zihinsel bir modelin oluşmasını destekleyen ve içgörüleri besleyen bir bilgisayar bilimi yöntemidir. Bu hâliyle bilgi keşfi sürecinin temel bir bileşenidir. Hocaya göre algoritma geliştirmemizin nedeni de budur: veriden bilgi çıkarmak istiyoruz. Bu tanım amacımıza tam uyar.
- Bilgi görselleştirme, dosyalar ve yazılım, veritabanları, ağlar gibi sayısal olmayan büyük ölçekli koleksiyonların görsel temsilinin disiplinlerarası incelenmesidir. Amacı kullanıcıların bilgiyi bir bakışta görmesini, keşfetmesini ve anlamasını sağlamaktır.
- Veri görselleştirme, bilgiyi açık ve etkili biçimde iletmek için karmaşık verinin görsel temsilidir; veriyi yararlı ve kullanılabilir kılar.
- Görsel analitik, etkileşimli görsel arayüzlerle desteklenen karmaşık verinin analitik akıl yürütmesine odaklanır.
- İçerik analitiği, yapılandırılmamış veri denen ve çoğunlukla metinden oluşan veriyi ele alan genel bir terimdir; doğal dil işlemeyle de ilişkilidir. Görsel analitik ve iş zekâsından karma yöntemler kullanır.

Hoca böylece sözlük tanımlarından, biraz anatomik, fizyolojik ve psikolojik tanımlardan hesaplama bağlamındaki tanımlara geçildiğini, son tanımların amacımızla en ilgili olanlar olduğunu belirtti.

## 10. Görselleştirme süreci ve insan-bilgisayar etkileşimi

### 10.1 Görselleştirme bir insan-bilgisayar etkileşimi konusudur

Hocaya göre görselleştirme tipik bir insan-bilgisayar etkileşimi (HCI) konusudur. Pek çok müfredat çalışmasında insan-bilgisayar etkileşimi hesaplama bilgi kütlesinin temel bir parçası olarak yer alır; bu konuda ilerlemek isteyenler için bu ders bir farkındalık fırsatıdır.

Büyük ölçekli, yüksek boyutlu veri görselleştirme, veri madenciliği ve bilgi erişimi gibi pek çok alanda bilimsel keşif için çok değerlidir. Slayttaki örnek, iki ya da üç boyutlu büyük hacimli veriyi bilgisayar ekranında sanal bir uzayda noktalar olarak gösteren ve kullanıcının bu uzayı etkileşimli olarak keşfetmesini sağlayan bir üç boyutlu veri noktası tarayıcısıdır. Üç boyutlu veri daha gelişmiş tekniklerle ya da basit iki boyutlu uzayda da görselleştirilebilir.

Etkileşimli görselleştirmeler veriyi kavrama ve bilgi özelliklerini etkileşimli olarak analiz etme yeteneği sağlar. Slayttaki örnek, öğrencilerin karmaşık veriyi anlamasını artırmak için hazırlanmış etkileşimli bir görselleştirmedir: menüden bir parametreyi değiştirdiğinizde bunun sonucu nasıl etkilediğini hemen grafik olarak görürsünüz. Benzetimlerin, özellikle tıp öğrencilerinin kuramsal kavramları, süreçleri, ilişkileri ve girişimsel işlem becerilerini öğrenmesinde, klinik deneyimin azaldığı bir ortamda yararlı olduğu varsayılır; öğrenciler bilgiyi güvenli bir ortamda edinir. Örneğin belirli bir hastalığın yazılım modeli üzerinde, etkileşimli bir benzetim aracıyla bir parametreyi değiştirmenin etkileri incelenebilir.

### 10.2 Veri görselleştirme sürecinin dört aşaması

Veri görselleştirme süreci, birkaç geri besleme döngüsüyle birleşen dört temel aşamadan oluşur (slayt, ekrandan, 01:40:00; slayt bu karede henüz boş). Hoca ilk aşamanın "açık" olduğunu söyledi. Bu bölümün altyazısı büyük ölçüde bozuk olduğu için yalnız şu kısımlar anlaşılabiliyor:

- Üçüncü aşama, seçilen verinin görüntüye eşlenmesidir: ekranda imgeyi oluşturan grafik algoritmalarıyla başlayan bir işlemdir; kullanıcı bu eşlemeleri ya da görünümü değiştirebilir.
- Son aşama insanın algısal ve bilişsel sistemidir.

<!-- BELİRSİZ: 01:38:06-01:39:53 arası altyazı bozuk; birinci ve ikinci aşamanın adları tam okunamıyor (altyazıda veri toplama/saklama ve ön işleme ile ilgili parçalar var). -->

> **Ek bilgi (derste anlatılmadı):** Ware'in kitabında bu dört aşama büyük olasılıkla şöyledir: verinin toplanması ve saklanması; veriyi anlayabileceğimiz bir şeye dönüştüren ön işleme; görüntüyü üreten ekran donanımı ve grafik algoritmaları; insanın algısal ve bilişsel sistemi.

### 10.3 Etkileşim döngüsü

Hoca bütün bunları göz önüne alınca etkileşimli görselleştirmenin tipik bir insan-bilgisayar etkileşimi görevi olduğunu söyledi ve slayttaki şemayı şöyle anlattı:

- Fiziksel ortam ve veri vardır.
- Veri önce dönüştürülür ve keşfedilir.
- Bir grafik motoru görsel eşlemeleri yapar; hocaya göre bunlar büyük olasılıkla grafik işlem birimlerinde (GPU) yapılır.
- Bilgi analisti bilgiyi görsel ve bilişsel olarak işler.
- Gerekirse görünüm değiştirilir.
- Sosyal ortam ve veri toplama ile döngü tamamlanır.

Bir başka şemada insan zekâsı ve bilişsel uzay, algı, görselleştirme ve hesaplama uzayı yer alır. Veriyi son kullanıcı için etkileşimli olarak anlaşılır kılmak tipik bir insan-bilgisayar etkileşimi görevidir.

### 10.4 Görselleştirmenin özeti

Hocaya göre görselleştirme, hesaplama bilimlerinin ortak paydasıdır: sembolik olanın geometrik olana dönüştürülmesi, insan algısının desteklenmesi ve veride bilgi keşfinin kolaylaştırılması. Özet şemada şu öğeler vardır:

- Algılayıcılar ve kameralar görüntü ve sinyal olarak veri üretir.
- Dönüşümler: görüntü işleme ve ekranda gösterme.
- Görüntü soyutlama, yani bilgisayarla görü: görüntüden bilgi ve süreçlerin soyutlanması.
- Programlar ve veri: semboller ve yapılar; yine dönüşümler.
- Etkileşim. Bu öğeler birlikte görselleştirme sistemini tamamlar.

Görselleştirme bilgi çıkarma (knowledge eliciting) süreci içinde de gösterilebilir. Zihinsel modeller görselleştirmelerin soyutlamaları olarak görülebilir. Zihinsel modeller ile dış temsiller arasındaki ilk adım içselleştirmedir (internalization). Zihinsel modelin oluşumu, ontogenetik olarak, orijinal dış olgunun ortaya çıkmasından sonra gerçekleşir. Görselleştirme etkileşimli bir süreçtir.

<!-- BELİRSİZ: 01:44:14-01:44:48 arası altyazı bozuk; bilgi çıkarma şemasının devamı okunamıyor. -->

## 11. Ware'in algısal görsel işleme modeli

Slayta göre Ware (2004) insanın algısal görsel sürecini üç aşamalı bir modelle özetlemiştir (ekrandan, 01:45:00). Hoca bilgi algısının bir tür paralel işleme olduğunu daha önce söylediğini hatırlattı.

- Birinci aşama, görsel sahnenin düşük düzey özelliklerini çıkarmak için paralel işlemedir. Gözde ve görsel kortekste milyarlarca nöron paralel çalışır ve görme alanının her yerinden aynı anda özellik çıkarır. Bu aşamadaki bilgi geçicidir ve kısa süre ikonik bellekte (iconic store) tutulur.
- İkinci aşama örüntü algısıdır. Görme alanı bölgelere ve örüntülere ayrılır: basit konturlar, aynı renkteki bölgeler, hareket örüntüleri. Bu aşamadaki bilgi daha yavaş, seri biçimde işlenir ve sürekli değişim (flux) hâlindedir.
- Üçüncü aşama sıralı, amaca yönelik işlemedir. Nesneler etkin dikkatin gerektirdiği ölçüde görsel çalışan bellekte tutulur.

## 12. Görselleştirme yöntemlerinin sınıflandırılması

### 12.1 Görselleştirme yöntemlerinin periyodik tablosu

Birinin bütün görselleştirme yöntemlerini özetlemek için periyodik tabloya benzeyen bir gösterim hazırladığını söyleyen hoca, slayttaki kopyanın okunmasının zor olduğunu, ayrıntı için özgün web sitesine gidilmesi gerektiğini belirtti. Tablo görselleştirme tekniklerini sınıflandırır. Hocanın okuyabildikleri:

- Veri görselleştirme (sarı): pasta grafik, tablo, Kartezyen koordinatlar, çizgi grafik, alan grafiği, çubuk grafik, histogram, saçılım grafiği, spektrogram.
- Bilgi görselleştirme (açık yeşil): radar grafiği, paralel koordinatlar, hiperbolik ağaç, döngü diyagramı, zaman çizelgesi.
- Kavram görselleştirme: iletişim diyagramı, karar ağacı.
- Metafor görselleştirme ve strateji görselleştirme.
- Bileşik görselleştirme (mor): bilgi haritası, zengin resim (rich picture), karikatür.

Her biri belirli grafikler ya da çizimler üreten ayrı tekniklerdir, yani temelde algoritmalardır; derste hepsini tartışacak zaman yoktur.

### 12.2 Gruplar

- Veri görselleştirme, pasta grafikleri, alan grafikleri ya da çizgi grafikleri gibi standart nicel biçimleri içerir (ekrandan, 01:50:00). Hoca bunlardan istatistiksel veri analizi konusunda söz edildiğini hatırlattı. Bunlar nicel verinin, eksenli ya da eksensiz, şematik biçimdeki görsel temsilleridir. Genel amaçlıdırlar ve çoğunlukla veriye genel bir bakış için kullanılırlar. Hoca, karikatür ya da animasyonun ise sanata yaklaşan, bir etkiyi canlandırmak için kullanılabilen ve basit veri görselleştirmesi olmayan şeyler olduğunu ekledi.
- Bilgi görselleştirme, anlamsal ağlar ya da ağaç haritaları (tree map) gibi, bilişi güçlendirmek için verinin etkileşimli görsel temsillerinin kullanılmasıdır. Bu, verinin bir imgeye dönüştürülüp ekran uzayına eşlenmesi ve kullanıcı çalıştıkça imgenin değiştirilebilmesi demektir.
- Kavram görselleştirme, kavram haritası ya da Gantt çizelgesi gibi yöntemlerdir. Kural güdümlü eşleme yordamlarıyla nitel kavramları, fikirleri, planları ve analizleri ayrıntılandırmaya yarar. Kavram görselleştirmede bilgi genellikle iki boyutlu bir grafik gösterimle sunulur: kavramlar, aralarındaki kısa ilişkileri kodlayan yönlü yaylarla bağlanır. Bu ilişkiler genellikle her kavram çifti için önerme ya da öbek oluşturan fiillerden oluşur.
- Metafor görselleştirme, metro haritaları ya da hikâye şablonları gibi, karmaşık içgörüleri iletmek için etkili ve basit şablonlardır. Görsel metaforların ikili işlevi vardır: birincisi bilgiyi grafik olarak konumlandırarak örgütler ve yapılandırır; ikincisi kullanılan metaforun temel özellikleri yoluyla temsil edilen bilgi hakkında bir içgörü iletir.
- Bileşik görselleştirme, yukarıdaki biçimlerin birkaçından oluşur: diyagram ve metafor öğeleri içeren karmaşık bilgi haritaları, nicel grafikler içeren kavramsal karikatürler ya da duvar büyüklüğünde bilgi panoları gibi. Farklı grafik temsil biçimlerinin tek bir çerçevede tamamlayıcı kullanımını belirtir: her biri bağımsız çalışabilen ama bir temsildeki bilgiyi diğerindekiyle ilişkilendirmek için birlikte de kullanılabilen, uzamsal olarak ayrı iki ya da daha fazla veri temsili.

<!-- BELİRSİZ: 01:53:01-01:53:22 arası altyazı bozuk; bileşik görselleştirmeyle ilgili bir terimin adı okunamıyor. -->

## 13. Görselleştirme ilkeleri: grafikler ve veri türleri

### 13.1 İlkeler listesi

Hoca bunun "özetin özeti" olacağını söyleyerek görselleştirme ilkelerini sıraladı: grafik türleri, dikkat öncesi özellikler, görsel ipuçlarının göreli ifade gücü, görsel yanılsamalar ve Tufte'nin kavramları (grafiksel mükemmellik, veri-mürekkep oranının en büyüklenmesi ve görselleştirmeyle nasıl yalan söylenir).

### 13.2 Grafik ve anatomisi

Slayta göre bir grafik, varlıklar arasındaki bir ya da daha fazla ilişkiyi gösteren görsel bir sunumdur (ekrandan, 01:55:00). Bilgiyi sunmanın kestirme bir yoludur ve bir eğilimin, örüntünün ya da karşılaştırmanın kolayca kavranmasını sağlar.

Grafiğin anatomisi:

- Çerçeve: sahneyi kurar; ölçüm türleri, kullanılacak ölçekler vb.
- İçerik: işaretler; nokta sembolleri, çizgiler, alanlar, çubuklar vb.
- Etiketler: başlık, eksenler, ölçek işaretleri (tick marks) vb.

### 13.3 Sembolik gösterim türleri

- Grafikler (graphs): En az iki ölçek gerektirir; değerler saçılım grafiği, çubuk grafik ya da katman grafiği gibi bir yöntemle gösterilir.
- Çizelgeler (charts): Ayrık varlıklar arasındaki ilişkileri gösterir. Yapı varlıkları birbirine bağlar; çizgiler ve göreli konumlar bağlantı işlevi görür. Örnekler: soy ağacı, akış şeması, ağ diyagramı.
- Haritalar (maps): İç ilişkileri, yani resmedilen şeyin uzamsal ilişkileriyle belirlenen ilişkileri gösterir. Etiketler konumlarla eşleştirilir. Örnekler: nüfus sayımı verisi haritası, topoğrafik haritalar.
- Diyagramlar (diagrams): Nesnelerin ya da varlıkların şematik resimleridir; parçaları semboliktir.

### 13.4 Veri türleri ve grafik türleri

Hoca veri görselleştirmesinden söz ettikleri için bir hatırlatma yaptı: nominal veri (nitel), sıralı veri (nitel) ve aralık verisi (sayısal, nicel). Bu veri türlerini görselleştirmek için çubuk grafik, çizgi grafik, nokta grafiği (dot plot) ve saçılım grafiği gibi farklı teknikler vardır.

Çok değişkenli veri için slaytta şu yöntemler gösterildi:

- Saçılım grafiği (örnekte üç farklı değişken),
- paralel koordinat grafiği,
- radyal koordinat görselleştirmesi (mavi, yeşil ve kırmızı ile üç farklı değişken),
- radar grafikleri,
- ısı haritası,
- Chernoff yüzleri (altyazıda "channel faces" diye bozulmuş).

<!-- BELİRSİZ: 01:59:34 civarında altyazıda "leaf" diye geçen bir yöntem adı daha var; hangi grafik türü olduğu anlaşılamadı. -->

<!-- BELİRSİZ: 02:05:00-02:15:00 arasında altyazı yok. Aradan sonra gösterilen "When to use which type?" slaytı (ekrandan, 02:10:00) ve dikkat öncesi işlemenin girişi nota alınamadı. -->

## 14. Dikkat öncesi işleme ve Gestalt ilkeleri

### 14.1 Şekil seçimi örneği

Slayttaki "Şekil seçimi" örneğinde iki panel vardır (ekrandan, 02:15:00): solda yalnız kırmızı kareler, sağda kırmızı karelerin arasında tek bir kırmızı daire. İzleyici hedefin (kırmızı dairenin) var olup olmadığını hızlı ve doğru biçimde belirleyebilir.

Dikkat öncesi (preattentive) işleme şöyle tanımlanır: bir resim 200 ile 250 milisaniyenin altında işleniyorsa buna dikkat öncesi işleme denir. Göz hareketleri en az 200 milisaniye sürer. Bu kadar hızlı yapılabilen bir algı, paralel çalışan düşük düzeyli bir işlemeye işaret eder. Bir karar, çeldiricilerin (distractor) sayısından bağımsız olarak sabit bir sürede veriliyorsa dikkat öncesi kabul edilir. Örnekteki iki resme bakınca kırmızı dairenin olup olmadığı hemen, 200 milisaniyeden kısa sürede görülür; bu pratikte dikkat öncesi bir algıdır.

### 14.2 Özellik birleşimi

Sonraki örnekte mavi daireler ile kırmızı kareler karışıktır. Önce hepsi aynı türdendir: bütün daireler mavi, bütün kareler kırmızıdır. Sonraki panelde karışımlar vardır: bir kırmızı daire bulunur ve bir mavi kare olup olmadığını ararız. Bu, öncekilerden biraz daha uzun sürer. İki ya da daha fazla özellik birleştikçe arama uzar ve algı giderek dikkat öncesi olmaktan çıkar. Çeldirici ve özellik sayısı arttıkça resim karmaşıklaşır ve özellikleri sırayla aramamız gerekir.

### 14.3 Ortaya çıkan özellikler

Bir başka örnekte sol çapraz bir ok (hedef) çeldiriciler arasında aranır:

- Hedef çeldiricilere göre benzersiz bir özelliğe sahipse grup dikkat öncesi fark edilir; oradaki grubu hemen görürüz.
- Hedef ile çeldiriciler tam olarak aynı şekle sahip olup yalnız yönleri farklıysa hedefin benzersiz bir özelliği yoktur ve grup dikkat öncesi fark edilemez; dikkatle aramak gerekir.

### 14.4 Asimetrik ve dereceli özellikler

Slayta göre bazı özellikler asimetriktir (ekrandan, 02:20:00): dikey çizgiler arasındaki eğik bir çizgi dikkat öncesi fark edilir, ama eğik çizgiler arasındaki dikey bir çizgi fark edilmez. Bazı özelliklerin ise derecelenmesi vardır: bazı değerler diğerlerinden daha kolay ayırt edilir. Metin açıkça dikkat öncesi değildir.

### 14.5 Gestalt özellikleri

Gestalt, biçim ya da yapılanma demektir. Buradaki fikir, biçimlerin ya da örüntülerin onları oluşturan uyaranları aştığıdır. Şekil ve zemin örneğinde (slayttaki ok resmi) ne gördüğünüz neyi görmek istediğinize bağlıdır. Gestalt yasalarından bazıları:

- Yakınlık yasası: birbirine yakın uyaran öğeleri grup olarak algılanır.
- Benzerlik yasası: dikkat öncesi işleme örneğine benzer; benzer öğeler grup olarak algılanır.
- Ortak kader yasası: hareket özelliğine benzer; benzer öğeler arasında birlikte hareket eden nesneler grup olarak algılanır.

## 15. Algısal doğruluk, renk ve yanılsamalar

### 15.1 Nicel algı görevlerinin doğruluk sıralaması

Hocanın okuduğu sıralamaya göre nicel algı görevlerinde en az doğrudan en doğruya: renk ve yoğunluk, hacim, alan, açı, eğim, uzunluk, konum. Yani konum en doğru, renk ve yoğunluk en az doğru algılanır.

Bazı özellikler daha doğru ayırt edilir ama doğal (intrinsic) bir anlamı yoktur:

- Yoğunluk: daha koyu olan daha fazladır.
- Boyut, uzunluk, alan: daha büyük olan daha fazladır.
- Konum: en soldaki ilk, en üstteki ilk sayılır; doğal anlamı yoktur.
- Eğim: doğal anlamı yoktur.

Slaytta ayrıca özelliklerin nicel, sıralı ve nominal veri için uygunluk sıralaması gösterildi.

<!-- BELİRSİZ: 02:22:53-02:23:20 arası altyazı bozuk; uygunluk sıralamasının ayrıntıları okunamıyor. -->

> **Ek bilgi (derste anlatılmadı):** Bu tür sıralamalar büyük olasılıkla Cleveland ve McGill (1984) ile Mackinlay'in (1986) çalışmalarına dayanır. Mackinlay'e göre nicel veri için konum ve uzunluk, sıralı ve nominal veri için ise renk tonu ve doku gibi özellikler görece daha uygundur.

### 15.2 Renk

Renkleri düşükten yükseğe nasıl sıralayacağımızı gerçekte bilmeyiz. Slayttaki sıralama örnekleri:

- gri ölçek,
- tam spektral ölçek,
- kısmi spektral tek dizi ölçeği (sarıdan koyu kahveye),
- tek ton ölçeği (mavinin farklı düzeyleri),
- çift uçlu çok tonlu ölçek (yeşillerin düzeyleri, sonra kırmızılar).

Özellikle haritacılıkta pek çok farklı renk şeması vardır. Renkler belirli öğelere dikkat çekmek, öğe sınıflarını ayırt etmek ve görselleştirmenin çekiciliğini artırmak için kullanılır. Ama dikkatle kullanılmalıdır: "az, çoktur". Büyüklüğü renkle temsil etmek zordur. Örnekler:

- Kırmızı, turuncu, sarı, beyaz sırası bir sıralama olarak işe yarar.
- Yeşil, açık yeşil, açık kahve, koyu kahve, gri, beyaz sırası atlaslarda işe yarar.
- Gri ölçek belirsizlik taşımaz ama beyazdan siyaha sınırlı bir aralığı vardır.

### 15.3 Görsel yanılsamalar

Slayta göre insanlar uzunluk, alan, açı ve parlaklığı "olması gerektiği gibi" algılamaz (ekrandan, 02:25:00). Bazı yanılsamalar sistematik algı hataları olarak yeniden sınıflanmıştır; örneğin parlaklık karşıtlığı (beyaz zemin üzerindeki gri kare ile siyah zemin üzerindeki gri kare). Bu kısmen görsel sistemin ilgili kısımlarına dair anlayışımızın artmasından kaynaklanır. Yine de görsel sistem gerçekten beklenmedik şeyler yapar.

Derste gösterilen örnekler:

- İki nokta arasındaki uzaklık bir çizimde diğerinden fazla görünür ama aslında ikisi aynıdır.
- Yatay-dikey yanılsaması: dikey çizginin uzunluğu yatay çizgininkiyle aynıdır ama dikey çizgi daha uzun görünür.

Bunlar yanılsamalar nedeniyle insan görme sisteminin yaptığı hatalardır.

<!-- BELİRSİZ: 02:26:24-02:26:46 arası altyazı bozuk; adı geçen bir yanılsama (altyazıda "delve of illusion") ve "yaklaşık %25 fazla tahmin" edilen büyüklüğün ne olduğu anlaşılamadı. -->

### 15.4 Bilgi görselleştirme için öneriler

- Görseli ilginç kılmak için yanılsamalar kullanılmamalıdır.
- Grafikler yerinde kullanılmalı, imgeler gereksiz yere kullanılmamalıdır.
- Grafiklerle yalan söylenmemelidir; grafiklerle yalan söylemek çok kolaydır.
- Alan, başka bir bilgiyle karıştırılmamalıdır.

## 16. Tufte'nin ilkeleri

### 16.1 Grafiksel mükemmellik ve veri-mürekkep oranı

Grafiksel mükemmellik geçerlilik, kesinlik ve verimlilikle ilgilidir: izleyiciye en kısa sürede, en az mürekkeple, en küçük alanda en çok fikri veren grafiktir. Veri hakkında doğruyu söylemeyi gerektirir. Ana fikir, izleyicinin dikkatini grafiğin özüne çekmek, gereksiz tekrarın rolünü ve düzenleme ile yeniden tasarım ilkelerini ele almaktır.

Tufte veri-mürekkep oranını tanımladı:

$$\text{Veri-mürekkep oranı} = \frac{\text{veri mürekkebi}}{\text{grafikte kullanılan toplam mürekkep}}$$

İyi bir grafik görselleştirme için bu oran en büyüklenmelidir.

Bu ilkelere göre:

- çok işlevli grafik öğeler kullanılmalı,
- küçük çoklular (small multiples) kullanılmalı,
- mekanizmalar, süreç dinamikleri ve nedensellik gösterilmeli,
- veri yoğunluğu yüksek tutulmalıdır.

<!-- BELİRSİZ: 02:29:11 altyazıda "hide data density" geçiyor; Tufte'nin ilkesi büyük olasılıkla "high data density" (yüksek veri yoğunluğu) olduğu için öyle yazıldı. -->

### 16.2 Grafiksel bütünlük ve yalan faktörü

Slayta göre bazı ihlaller kasıtlıdır, bazıları değildir (ekrandan, 02:30:00). Yalan faktörü şöyle tanımlanır:

$$\text{Lie Factor} = \frac{\text{grafikteki etkinin büyüklüğü}}{\text{verideki etkinin büyüklüğü}}$$

Yalan faktörüne yol açan durumlar:

- alanın yanıltıcı kullanımı,
- perspektifin yanıltıcı kullanımı,
- önemli bağlamın dışarıda bırakılması,
- zevk ve estetik eksikliği.

> **Ek bilgi (derste anlatılmadı):** Yalan faktörü 1'e eşitse grafik veriyi dürüst yansıtır; 1'den büyükse etkiyi abartır, 1'den küçükse küçültür. Tufte, büyük olasılıkla 0,95 ile 1,05 dışındaki değerleri ciddi çarpıtma sayar.

Hoca ardından bazı görselleştirme örneklerini atlayarak animasyona geçti.

## 17. Animasyon

Hocaya göre animasyon özellikle oyun dünyasında çok yoğun kullanılır; oyun programlamanın çoğu animasyona dayanır. Tanımlar:

- Canlı, etkin, hareketli ya da güçlü olma niteliği ya da durumu.
- Ekrandaki bir hareket ya da değişim yoluyla gelişen dinamik bir görsel ifade.
- Tek tek karelerin bir dizisini hızla göstererek değişim yanılsaması yaratma.

Animasyon şu amaçlarla kullanılır: hikâye ve senaryo anlatmak (çizgi filmler), dinamik süreçleri göstermek (benzetimler), sanal uzaylarda gezinecek bir karakter ya da ajan yaratmak, dikkat çekmek ve eğlendirmek (oyunlar).

Çizgi film animasyon ilkeleri 1993'te Chang ve Ungar tarafından ortaya konmuştur (altyazıda "chang and ringer"): sağlamlık (solidity), abartma (exaggeration) ve pekiştirme (reinforcement). Çizgi filmlerin teatralliği kullanıcıyla iletişimde güçlüdür; çizgi filmler kullanıcı arayüzünü ilgi çekici kılabilir ve kullanıcıyı o dünyanın içine çekebilir. Çizgi film animasyonunun ortamı, bilgisayar grafiklerininkine benzer.

## 18. Perl ile görselleştirme

Hoca görselleştirme ve insan-bilgisayar etkileşiminin temellerini böylece tamamladığını söyledi ve dersin geri kalanının, daha önce bağlamı kullanılmış olan Perl ile grafik üretme ve tablo verisini gösterme konusu olduğunu belirtti. Diğer dillerin de güzel resimler, grafikler ve görselleştirmeler üretmek için kütüphaneleri ve yerleşik işlevleri vardır.

- Tablo verisini gösterme: Biyoenformatikte tablo verisi HTML ile ya da düz metinle, ayrıca grafik olarak gösterilebilir. Slaytta HTML biçiminde Perl çıktıları gösterildi.
- CGI modülü: Biyoenformatik süreçlerini görselleştirmek için Perl'de CGI (Common Gateway Interface) modülü kullanılır; görselleştirme üretmek için pek çok yerleşik işlevi vardır.
- GD modülü: GD grafik kütüphanesi; slaytta GD modülünün kullanımına örnekler gösterildi (ekrandan, 02:35:00; kare slaytın yüklenme anında boş).
- Isı haritası: Biyoenformatikte ısı haritaları da yoğun kullanılır. Gösterilen parametreler: renk ölçeği, başlık çubuğu, etiket genişliği ve eşleme alanı. Ardından bir veritabanındaki gen kayıtlarını göstermek için bir örnek geçti.
- Yeniden örnekleme ve yeniden boyutlandırma: Görüntü işleme ya da bilgisayar grafiklerinde, daha önce de tartışıldığı gibi, yeniden örnekleme (resampling) ile yeniden boyutlandırma (resizing) iki farklı kavramdır; ikisi de matematiksel dönüşümler içerir. Slaytta soldaki örnek yeniden örnekleme, sağdaki yeniden boyutlandırmadır.
- Grafik seçenekleri: Perl'in grafik kütüphanesi çubuk, yığılmış çubuk, çizgi, x-y grafikleri ve pasta grafikleri sunar; slaytta bir çizgi grafik ve bir pasta grafik örneği gösterildi.
- Etkileşimli çizim: Bazı değişkenler aracılığıyla grafikle etkileşim kurulabilir; bir değişkeni değiştirdiğinizde grafik hemen güncellenir. Slaytta sorgu tabanlı bir uygulama örneği gösterildi.

<!-- BELİRSİZ: Perl kod örnekleri slaytlarda vardı ama ilgili anların karesi yok; kod nota alınamadı. -->

## 19. Biyoenformatikte görselleştirme örnekleri

Hoca dersin başında kullandıkları bir görselleştirmeyi hatırlattı: biyoenformatik alanının nelerden oluştuğunu derli toplu anlatan bir şema. Ardından pek çok biyoenformatik görselleştirme örneği gösterildi:

- DNA modelleri ve görsel olarak haritalanmış bir genom: genom haritalaması hakkında görsel bilgi.
- Birkaç görselleştirme tekniğiyle oluşturulmuş canlandırılmış bir protein yapısı: renk, üç boyutlu yapı ve tel örgü gibi çizim teknikleri kullanılmış. Aynı proteinin başka görselleri de gösterildi; hocaya göre bunlar fotoğraf değil, görselleştirmedir.
- Kaslardaki proteinlerin işlevini anlatan görsel bir hikâye; enzimler, yapılar ve bağışıklık yanıtı görselleştirmeleri; sinyal iletiminin ya da taşımanın nasıl gerçekleştiğini anlatan hikâyeler. Farklı yapılar farklı şekillerle gösterilir; örneğin alfa sarmal ve beta iplik (ekrandan, 02:40:00; kare "The alpha helix" slaytının yüklenme anında boş).
- HIV enfeksiyonunun nasıl gerçekleştiğini anlatan, daha önce derste kullanılan görsel hikâye.
- İlaç tarama ve kenetlenme (docking) süreci.

Hoca bu modellerin nasıl geliştirildiğini de açıkladı: bazı moleküllerin görüntüleri X-ışını kristalografisi ve nükleer manyetik rezonans (NMR) gibi görüntüleme teknolojileriyle elde edilir. Böyle küçük ölçekli maddelerin görüntüsünü almak için bu yöntemler gerekir ve modeller bu görüntülerle karşılaştırılır.

Proteini temsil eden modeller ve diğer gösterimler:

- top ve çubuk (ball and stick) grafiği,
- tel kafes (wireframe) grafiği,
- boşluk dolduran (space-filling) model,
- çizgi film (cartoon) modeli,
- iki farklı ısı haritası,
- atom yoğunluğunu gösteren görselleştirme (bu görüntüler üzerinde keşifsel veri analizi yapılmış),
- renk ve çubuk grafikleriyle karşılaştırmalı modelleme,
- yüzey haritalama,
- görsel olarak anlatılan kenetlenme süreci,
- nokta yüzey grafikleri.

Son örnekte su molekülü (iki hidrojen, bir oksijen; kırmızı renk), alanin ve triptofan gibi amino asitler, DNA sarmalı ve protein sarmalı gibi bileşenler gösterildi. Hocaya göre bunların hepsi birer görselleştirmedir.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:20:16): Biyolojik olarak kaç duyumuz vardır?

> **Cevap (derste verildi):** Beş. Bazen altı dendiği olur, ama beş duyumuz vardır: görme, işitme, dokunma, tat ve koku.

**Soru 2** (derste sözlü, 00:21:22): Yeni doğan bir bebek çevresini en çok hangi duyuyla algılar?

> **Cevap (derste verildi):** Hocaya göre büyük olasılıkla koku. Yeni doğanlar hemen göremez, belki iyi duyamaz, ama annelerini kokudan ayırt edebilirler. Ardından tat duyusuna yönelirler. Yetişkinlikte algının en önemli kanalı görme olur.

**Soru 3** (ekrandan, 01:00:00): Soyut bilgiyi, altta yatan anlamı koruyarak ve aynı anda yeni bir içgörü sağlayarak görsel bir temsile nasıl dönüştürürüz?

> **Çözüm (derste verilmedi):** Hoca bunu görselleştirmenin asıl zorluğu olarak sundu ve tek bir cevap vermedi. Dersin devamındaki ilkeler (algıya uygun görsel ipuçlarının seçimi, dikkat öncesi özellikler, Gestalt yasaları, Tufte'nin veri-mürekkep oranı ve yalan faktörü) bu soruya verilen kısmi cevaplar olarak okunabilir.

**Soru 4** (derste sözlü, 01:21:53): Bir resim gerçekten bin kelimeye bedel midir?

> **Cevap (derste verildi):** Duruma bağlıdır. Bazı araştırmacılar bir resmin bazen bir milyar kelimeye bedel olabileceğini, bazıları ise bazen metnin imgeden daha iyi olduğunu savunur. Atasözü, karmaşık bir fikrin tek bir imgeyle aktarılabileceğini anlatır; imgede bilgi paralel sunulur ve beyinde paralel işlenir. Şerit diyagramı bunun iyi bir örneğidir.

**Soru 5** (ekrandan, 02:15:00): İki panel gösteriliyor: solda yalnız kırmızı kareler, sağda kırmızı kareler arasında tek bir kırmızı daire. Hangi panelde hedef (daire) vardır ve bu karar neden dikkat öncesi sayılır?

> **Cevap (derste verildi):** Hedef sağ paneldedir. Daire, çeldiricilere (karelere) göre benzersiz bir özelliğe (şekil) sahip olduğu için 200-250 milisaniyenin altında, çeldirici sayısından bağımsız bir sürede fark edilir; bu yüzden dikkat öncesidir. Hedef ile çeldiriciler renk ve şekil birleşimiyle ayrılsaydı sıralı arama gerekirdi.

## Dersin Toparlaması

Bu derste görselleştirme, biyoenformatiğin büyük ve karmaşık verisini insana aktarmanın yolu olarak ele alındı. Sözlük tanımlarından başlayıp algı, duyular ve görmenin yüksek bant genişliği üzerinden görselleştirmenin neden bu kadar etkili olduğu açıklandı. Görselleştirmenin avantajları ve amaçları, veri ile bilgi görselleştirme ayrımı, ikili kodlama kuramı, anlamsal belirsizlik, Mayer'in modeline göre resim ve metin işleme, göstergebilim ve Ware'in üç aşamalı algı modeli işlendi. Ardından görselleştirme yöntemlerinin sınıflandırılması, grafik türleri, veri türleri, dikkat öncesi işleme, Gestalt yasaları, algısal doğruluk sıralaması, renk ölçekleri, yanılsamalar ve Tufte'nin veri-mürekkep oranı ile yalan faktörü gibi tasarım ilkeleri anlatıldı.

Ders, animasyonun tanımı, Perl'in CGI ve GD modülleriyle grafik üretme ve protein yapısı, genom haritası, kenetlenme, ısı haritası gibi biyoenformatik görselleştirme örnekleriyle tamamlandı. Hoca, bilgisayar mühendislerinin bir kısmının bilimsel süreçlerde bu teknikleri mutlaka kullanacağını vurgulayarak dersi ve dönemin biyoenformatik konularını bitirdi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
