# Ders 11 Genişletilmiş Notu: Girişim Projesi Sunumları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Biçimi
- 2. İkinci El Ürün Alım-Satım Mobil Uygulaması
- 3. Avatar Üzerinde Kıyafet Deneme Uygulaması
- 4. Sensör Ağı ve İHA ile Orman Yangınına Otomatik Müdahale
- 5. Endüstri 4.0 ve Akıllı Tişörtle Hasta Takibi
- 6. Otobüs Firmaları İçin Ek Sefer Planlama Hizmeti
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin Biçimi

Bu derste konu anlatımı yapılmadı. Öğrenci grupları, dersin dönem projesi olarak TÜBİTAK 1512 girişimcilik destek başvurusu biçiminde hazırladıkları iş fikirlerini Zoom üzerinden ekran paylaşarak sundu. Hoca grupları sırayla çağırdı; sunumda hazır bulunmayan bir grubun sırası sona bırakıldı, hiç katılmayan bir grup ise atlandı. Derste beş sunum yapıldı.

Sunumların hemen hepsinde aynı iskelet izlendi: çözülmek istenen sorun ve iş fikri, mevcut çözümler ve rakipler, kullanılacak teknolojiler, iş paketleri ve zaman planı, ekip, hedef kitle ve pazarlama, maliyet ve finansman. Bu iskelet, bir destek başvurusunun değerlendiricisinin görmek istediği soruları (ne, neden, nasıl, kimle, ne kadara) karşılar.

> **Ek bilgi (derste anlatılmadı):** TÜBİTAK 1512, büyük olasılıkla "Bireysel Genç Girişim (BiGG)" adıyla bilinen, teknoloji tabanlı iş fikri olan girişimcilere geri ödemesiz destek veren aşamalı bir programdır. Başvurular iş planı ve sunum üzerinden değerlendirildiği için sunumlarda iş paketleri, pazar analizi ve finansal plan gibi başlıklar öne çıkar.

## 2. İkinci El Ürün Alım-Satım Mobil Uygulaması

### 2.1 İş fikri

İlk grup, ikinci el ürünlerin alım-satımı için bir mobil uygulama önerdi. Slayttaki tanıma göre uygulama, ikinci el ürünlerde alıcı ve satıcıları bir platformda buluşturan, satışın dijital bir süreçte gerçekleştiği ve güvenli ödeme sistemine olanak sağlayan bir uygulamadır (ekrandan, 00:10:00). Uygulama hem Android hem iOS üzerinde çalışacaktır.

Grubun öne sürdüğü gerekçeler şunlardır: kayıt dışı alım-satıma izin vermemesi ve hem alıcının hem satıcının haklarını güvenceye alması; bütün banka kartlarını ve ödeme altyapılarını destekleyen bir ödeme firmasıyla çalışacağı için müşteri tarafında engel oluşturmaması; güçlü bir ödeme altyapısı sayesinde dolandırıcılığın önlenmesi.

### 2.2 Kıyaslama (benchmarking) ve danışmanlık

Grup, projeye başlarken en çok zamanı kıyaslamaya ayırdığını anlattı. Var olan ikinci el platformlarını kullanıcı olarak tanısalar da bir ürün yöneticisinin bildiklerine sahip olmadıkları için bu platformların ürün yöneticileriyle görüşerek artılarını ve eksilerini, "daha iyi ne yapabiliriz" sorusunun cevabını aradılar. Ödeme altyapısı için bir ödeme firmasıyla entegrasyon süresi, sorun yaşayan müşterileri olup olmadığı ve güvenlik önlemleri (ör. güvenlik duvarları) üzerine görüştüler. Ayrıca UX/UI firmalarıyla kullanıcıların nasıl bir yapıyı tercih ettiğini, yazılım danışmanlarıyla güncel teknolojiyi, pazarlama tarafında da uygulamanın nasıl ses getirebileceğini değerlendirdiler.

### 2.3 Satıcı akışı

Slayttaki satıcı adımları şöyledir (ekrandan, 00:15:00):

1. Satıcı adayı uygulamayı yükleyerek sistem kaydını gerçekleştirir.
2. Satıcı satmak istediği ürünü özellikleriyle birlikte kaydeder ve alıcıların görebilmesi için yayınlanmasına onay verir.
3. Bir alıcı alış işlemi başlattığında bilgilendirme gelir (SMS/e-posta).
4. Gelen bilgilendirmede, ürünün hâlâ temin edilebilir olup olmadığına göre satıcıdan onay istenir.
5. Satıcı onaylarsa ürünü anlaşmalı kargo firmasına teslim eder; teslim edildiğinde alıcıya bilgilendirme gider.
6. Ürün alıcıya ulaştıktan sonra alıcıdan onay beklenir. Onay verirse satıcının hesabına para transferi yapılır; vermezse sebebiyle birlikte iade süreci başlar ve alıcı ürünü kargoya verir.
7. Satıcı ürünü teslim aldığında onay verir, alıcının blokesi kaldırılır.

Sunucu, kayıt sırasında satıcının gerçekten o kişi olup olmadığının doğrulanması gibi arka planda yürüyen alt süreçler olacağını da belirtti. Satıcı onayı adımı, yayındaki ilanın güncel olup olmadığını denetleyen bir alt süreç olarak eklenmiştir.

### 2.4 Alıcı akışı ve emanet ödeme

Alıcı tarafı satıcı tarafına benzer (ekrandan, 00:20:00):

1. Alıcı adayı uygulamayı yükleyerek sistem kaydını gerçekleştirir.
2. İhtiyacı olan ürünleri aratıp listeler.
3. Beğendiği ürünü ödeme sistemi üzerinden kartıyla satın alır.
4. Ürün teslim edilene kadar kartından ürün bedeli kadar bloke konur; para kesilmez, satıcıya da geçmez.
5. Alış talebi ve alıcı bilgileri satıcıya mail/SMS ile iletilir, satıcının onayı istenir. Satıcı onaylarsa kargo süreci başlar; onaylamazsa iptal sebebiyle birlikte alıcıya bildirim gider ve bloke kaldırılır.
6. Ürün teslim alındıktan sonra alıcının 7 gün içinde onay vermesi gerekir; 7 gün içinde onay vermezse otomatik onay verilir. Ardından satıcının hesabına para transferi gerçekleşir.
7. Alıcı reddederse sebebiyle birlikte satıcıya bilgi gider, ürün alıcı tarafından satıcıya kargolanır ve kargo teslim edildiğinde bloke kaldırılır.

Bu yapının özü, paranın üçüncü taraf olarak platformda tutulmasıdır. Alıcı ürünü görmeden para satıcıya geçmez; satıcı da ürünü gönderdiğinde ödemenin güvence altında olduğunu bilir. 7 günlük süre, alıcının üründe hata olup olmadığını ve memnun kalıp kalmadığını kontrol etmesi içindir.

### 2.5 Teknolojiler, plan ve maliyet

Kullanılacak teknolojiler şöyle sıralandı: açık kaynaklı bir servis arayüzü olduğu için Web API; tek kod tabanıyla bütün platformlara uygulama çıkarabildiği için Xamarin; geliştirme ortamı olarak Visual Studio 2019; ücretsiz olduğu için SQL Server 2014; veri işlemleriyle çok uğraşmadan uygulamaya odaklanmak için Entity Framework.

<!-- BELİRSİZ: Altyazıda "Zamarim Mobile" geçiyor; bağlamdan (tek kodla iOS ve Android) Xamarin olarak yorumlandı. -->

Proje planı beş ana bölümden oluşur: işletmenin kurulması, gereksinim analizi, yazılım geliştirme, mobil uygulamaların geliştirilmesi ve testi, test sonrası canlıya alınan ürünün pazarlanması. Her adımın ortalama 1-2 ay sürmesi öngörülür.

Toplam maliyet 334.405 TL olarak verildi. Dağılım: personel giderleri %45,6; alet, teçhizat, yazılım ve yayın giderleri %23,4; malzeme %16,1; genel giderler %14,4.

> **Ders sonrası not:** Sunumda söylenen yüzdelerin toplamı %99,5'tir; aradaki %0,5'lik fark büyük olasılıkla yuvarlamadan kaynaklanır. Sunucu sonda toplamı "%334.405 TL" diye söyledi; doğrusu 334.405 TL'dir.

Sunumun ardından hoca uygulamanın adıyla ilgili bir soru sordu (bkz. Örnek Sorular).

## 3. Avatar Üzerinde Kıyafet Deneme Uygulaması

### 3.1 Sorun ve fikir

İkinci grup, kullanıcıların kendi beden ölçülerini girerek birebir oranlarda avatar oluşturabildiği, ürünleri satın almadan önce bu avatar üzerinde deneyebildiği bir alışveriş uygulaması önerdi. Avatar istenirse farklı ölçülerle değiştirilebilir ve metaverse ortamıyla bağlantılı kullanılabilir.

Grup çevrim içi alışverişin üç sorununu öne çıkardı:

- Beden yanlışlığı: Üreticiler sürekli bedenle ilgili sorulara cevap verir ve beden iadesi alır; bu hem zaman hem maliyet kaybıdır.
- Ürünün mankende durduğu gibi durmaması: Alıcı mankenle aynı omuz, bel ya da boy ölçülerine sahip olmadığı için istediği görüntüyü elde edemez.
- Parçaların uyumu: Seçilen parçaların birbiriyle uyumu ancak ürünler ele geçince görülebilir; alternatif ya mağazada denemek ya da iadeye devam etmektir.

Önerilen çözümde yanlış beden seçildiğinde bu, avatar üzerinde hemen görülür; ürünün kullanıcının üzerinde nasıl duracağı önizlenir. Uygulamanın en önemli özelliği kombin satın alma olarak sunuldu: kullanıcı seçtiği parçaların uyumunu avatar üzerinde görüp tek tuşla kombini satın alabilir.

### 3.2 Teknoloji, ekip ve iş planı

Arayüz Figma ile tasarlanacak; uygulama Apple platformunda çalışacağı için Swift ile yazılacak; avatarlar için Apple'ın artırılmış gerçeklik teknolojisi kullanılacaktır. Proje iki girişimci ile bir yazılım firmasının iş birliğiyle yürütülecek; firmadan iki tasarımcı, üç yazılım geliştirici ve iki test uzmanı sağlanacaktır.

İş zaman grafiğinde 10 iş paketi vardır (ekrandan, 00:30:00):

| No | İş paketi | Başlangıç | Bitiş |
|---|---|---|---|
| 1 | Proje dokümantasyonu oluşturma | 01.06.2022 | 31.08.2022 |
| 2 | Görsel tasarım ve arayüz tasarımı | 01.08.2022 | 31.10.2022 |
| 3 | Kodlama ve artırılmış gerçeklik entegrasyonu | 01.10.2022 | 31.12.2023 |
| 4 | Demo uygulamanın oluşturulması | 01.10.2022 | 31.12.2023 |
| 5 | Test işlemlerinin başlatılması | 01.10.2022 | 31.12.2023 |
| 6 | Test sonuçlarına göre demo sürümün revizyonu | 01.10.2022 | 31.12.2023 |
| 7 | Potansiyel tedarikçi/üretici/marka görüşmeleri | 01.01.2023 | 31.12.2023 |
| 8 | Son kullanıcı testleri | 01.07.2023 | 31.12.2023 |
| 9 | Reklam kampanyalarının kararlaştırılması ve başlatılması | 01.10.2023 | 31.01.2024 |
| 10 | Ürünün App Store'da yayınlanması ve ticari hayatın başlaması | 01.01.2024 | - |

Sunucu toplam sürenin 20 ay olduğunu söyledi; Haziran 2022 ile Ocak 2024 arası gerçekten 20 aydır. Dikkat edilirse 3-6 numaralı paketler aynı aralıkta paralel yürür: kodlama, demo, test ve revizyon tek bir yinelemeli geliştirme döngüsü olarak planlanmıştır.

<!-- BELİRSİZ: Slaytta 9. paketin başlangıcı "1.102.023" diye yazılmış; çubuk grafikte Ekim 2023'ten başladığı için 01.10.2023 olarak aktarıldı. -->

### 3.3 Pazar ve pazarlama

Hedef kitle çevrim içi alışveriş yapan herkes ile moda ve giyim sektöründeki markalar, üreticiler ve tedarikçilerdir. Grup, incelediği üç yerli rakipte 3B karakter ya da artırılmış gerçeklik özelliği bulunmadığını ve bunu güçlü yönü olarak gördüğünü anlattı. Pazarlamada öncelik sosyal medyadır (gönderiler, kısa videolar); müşteri, indirme ve ciro sayılarının yıldan yıla artması öngörüldü.

## 4. Sensör Ağı ve İHA ile Orman Yangınına Otomatik Müdahale

### 4.1 Mevcut yangın tespit yöntemleri

Üçüncü grup, erken tespit sistemiyle orman yangınlarına otonom müdahale fikrini sundu. Önce mevcut yöntemleri üç başlıkta inceledi (ekrandan, 00:35:00):

- Gözetleyici: Ormanın hâkim noktalarındaki yangın kulelerinde 7/24 gözlemcilerin dürbünle izlemesi. İnsan kaynaklı hatalar olabilir; sıradağlarda kulelerin görmediği kör noktalar yüzünden yangın geç fark edilebilir.
- Kameralar: Aynı işin optik ya da termal kameralarla yapılması. Kör nokta sorunu burada da vardır; yangın, dumanı iyice yükselince fark edilebilir. Yapay zekâ destekli kameralar da kullanılır, ama her dumana yangın dememeleri, alevdeki hareketi tespit etmeleri ve uç durumları doğru ele almaları gerekir.
- Uydudan görüntüleme: Uydu görüntülerinde yükselen dumanın tespiti. Tepki süresi uzundur ve uydular bu amaçla kurulmuş cihazlar değildir. Grup, geçmiş yılın büyük bir yangınından bir uydu görüntüsü göstererek yangının ancak duman yüksek irtifaya ulaşınca görülebildiğini anlattı.

### 4.2 Önerilen sistem

Önerilen çözüm, kablosuz ağla haberleşen sensörlerle tespit süresini kısaltmak ve otonom çalışan, yangın söndürme bombası taşıyan bir İHA filosuyla erken müdahale etmektir. Sistem yalnız düz ormanlık alanlar için değil engebeli araziler için de tasarlanmıştır. Grup, bakanlık verilerine göre geçen yıl 12 dakika olan yangına müdahale süresini 6 dakikaya indirmeyi hedeflediğini söyledi.

Erken uyarı sisteminin üç özelliği slaytta şöyle verildi (ekrandan, 00:40:00): ısı, nem ve CO ölçen sensörler; sensörlerin veri gönderme sıklığını ayarlama; verinin analiz edilip yangının merkeze haber edilmesi.

### 4.3 Kümeli sensör ağı

Dört sensör düğümü ve bir analiz makinesi bir küme (cluster) oluşturur. Analiz makinesi kümedeki sensör verilerini toplar, bir eşik (threshold) değerinin aşılıp aşılmadığına bakarak yangın olup olmadığına karar verir ve haberleşmeyi sağlar: yangın varsa merkeze (sink) sinyal gönderir. Merkeze ulaşan sinyal, İHA'ların yangın bölgesine çıkmasını tetikler.

Slayttaki şemada mavi noktalar sensör düğümleri, kırmızı noktalar analiz makineleridir. Sağ üstte çıkan yangını algılayan mavi düğüm kendi kırmızı noktasına haber verir; küme başları arasında bir en kısa yol algoritmasıyla ağ topolojisindeki en kısa yol bulunarak bilgi merkeze iletilir (ekrandan, 00:40:00).

Grup bu yapının iki avantajını öne çıkardı:

- Ağ trafiğinin azalması: Sensör düğümleri doğrudan merkeze de gönderebilirdi; ancak yalnız küme başlarının (cluster head) kendi aralarında haberleşmesi trafiği azaltır.
- Soyutlama: Sensör düğümleri yalnız ortamı ölçer; küme başları hem haberleşmeden hem de eşik kararından sorumludur.

> **Ek bilgi (derste anlatılmadı):** Kablosuz sensör ağlarında küme başı kullanmak yaygın bir enerji tasarrufu yöntemidir (LEACH gibi protokoller bu fikre dayanır). Düğümlerin uzak bir merkeze değil yakındaki küme başına göndermesi, radyo iletiminin enerji maliyetini düşürür.

### 4.4 Prototip ve çevreye duyarlı veri gönderme

Prototipte sensörler açık kablolarla bir geliştirme kartına bağlıdır ve sıcaklık ile nem değerleri bir LCD ekranda gösterilir (ekranda "Temp = 26.00, Humidity = 35.00"; ekrandan, 00:40:00). Nihai üründe düzenek plastik bir kaba monte edilecek, CO sensörü de eklenecektir.

İkinci özellik, sensörlerin çevre koşullarına duyarlı çalışmasıdır. Kışın yangın az olduğu için veri gönderme sıklığı düşürülerek enerji tasarrufu sağlanır. Slayttaki grafikte (yatay eksen yılın ayları, dikey eksen tüketilen enerji) çevreyi dikkate almayan model yıl boyunca yaklaşık 115 birimde sabit kalırken, çevreye duyarlı model kış aylarında yaklaşık 20-30 birime iner ve 8. ayda (Ağustos) yaklaşık 225 birimle tepe yapar (ekrandan, 00:40:00). Yani yangın riskinin yüksek olduğu yaz aylarında daha sık ölçüm yapılırken yıllık toplamda tasarruf edilir.

<!-- BELİRSİZ: Grafikteki değerler kareden yaklaşık olarak okundu; sunumda sayısal değer söylenmedi. -->

### 4.5 Müdahale bileşeni

İkinci bileşen, termal kameralı İHA'lardır. Bu İHA'lar yerli bir firmanın ürettiği, yangın söndürme bombası taşıyabilen araçlardır; bombalar kimyasal maddeyle yangını söndürür. İHA'lar termal kameralarıyla yangın noktasını yüksek doğrulukla belirleyip bombaları bırakır. Amaç, yangını büyüyüp onarılması güç hasar bırakmadan söndürmektir.

<!-- BELİRSİZ: İHA üreticisinin ve modelin adı altyazıda bozuk geçiyor; nota alınmadı. -->

### 4.6 Plan, pazar ve maliyet

Proje 9 aylık olarak planlandı ve üç ana bölüme ayrıldı: düzeneğin kurulması, İHA'larla haberleşmenin sağlanması, satış-pazarlama. Altı iş paketi vardır:

1. Sensör düğümlerinin kurulması (ilk 2 ay): sensörlerin araştırılması, tedarikçilerle görüşme ve sözleşme, ileride tekrar çalışılabilecek güvenilir bir tedarik ilişkisi kurma.
2. Analiz makinesiyle sensörlerin haberleştirilmesi.
3. Analiz makinesiyle merkezin haberleştirilmesi.
4. Yangının konum bilgisinin merkeze iletilmesi.
5. İHA'lara konum bilgisiyle "oraya git ve kamerayla tespit ettiğin noktada söndürmeye başla" emrinin verilmesi.
6. Son 3 ay: pazarlama.

Gelir-gider slaytında (ekrandan, 00:45:00) potansiyel müşteriler ulusal ve uluslararası orman genel müdürlükleri, gelir modeli ürün satışı, pazar ise küresel ısınmayla artan yangınlar olarak verildi. Giderler erken uyarı sistemi (sensörler ve analiz makineleri) ile şirket bünyesinde üretilmeyen, dışarıdan alınacak İHA'lardır. İlk hedef, yangının çok görüldüğü güney illerindeki orman müdürlükleridir. Grup, Türkiye'de benzer bir çalışma bulamadığını, yurt dışında benzer bir örnek olduğunu belirtti.

Ekipte iki gömülü yazılım mühendisi ve bir pazarlamacı olacaktır; ilk 6 ay ürün geliştirme, son 3 ay geliştirme ve tanıtım ile geçecektir. Düzeneğin 993 TL'ye kurulması, işçilik ve pazarlama maliyetleri eklenerek 5000 TL'ye satılması planlanır. Satış iki kalem halinde yapılacaktır: grubun düzeneği ve müşterinin isteğine göre geliştirilecek söndürme İHA'ları. Giderler arasında personel, seyahat (İHA firmasıyla görüşmeler, rakip analizi için yurt dışı seyahati), hizmet alımı, bileşenler ve genel giderler sayıldı.

## 5. Endüstri 4.0 ve Akıllı Tişörtle Hasta Takibi

### 5.1 Endüstri devrimlerinin kısa tarihi

Dördüncü grup, Endüstri 4.0 teknolojilerinin sağlık sektörüne etkileri konusunda akıllı tişörtle hasta takip sistemi sundu. Sunum, sanayi devrimlerinin bir özetiyle başladı (ekrandan, 00:50:00):

| Aşama | Slayttaki yıl | Slayttaki tanım |
|---|---|---|
| Endüstri 1.0 | 1784 | Mekanizasyon, buhar gücü, dokuma tezgâhı |
| Endüstri 2.0 | 1870 | Seri üretim, montaj hattı, elektrik enerjisi |
| Endüstri 3.0 | 1969 | Otomasyon, bilgisayarlar ve elektronik |
| Endüstri 4.0 | Bugün | Siber-fiziksel sistemler, nesnelerin interneti (IoT), ağlar |

Sunucu 2.0'ı Henry Ford'un seri üretim hatlarıyla, 3.0'ı otomasyon ve bilgisayarlarla ilişkilendirdi. Endüstri 4.0'ı otomasyon sistemlerini, veri alışverişini ve üretim teknolojilerini kapsayan kolektif bir terim olarak tanımladı. Terimin 2011'de Almanya'da Hannover Fuarı'nda ortaya çıktığını, Almanya'nın ucuz iş gücüne sahip ülkelerle rekabet için otomasyona ve veri alışverişine yatırım yaptığını anlattı. Endüstri 4.0'ın ilk amacı insan gücüne ihtiyaç duymadan kendi başına çalışabilen makine ve üretim sistemleridir; "karanlık fabrika" kavramı, işçi barındırmayan, insan faktörünün en az, verimliliğin en yüksek olduğu tesisleri anlatır.

### 5.2 IoT ve Sağlık 4.0

Endüstri 4.0'ın IoT, 3B yazıcı gibi birçok bileşeni vardır; grup projesinde IoT'yi kullandı. IoT, makine ve ekipmanların kazandıkları yeteneklerle birbirleriyle iletişim kurabilmesidir; bir ürünü akıllı hale getirmek için IoT'den yararlanılır.

Sağlık alanındaki gelişmelerin amacı doğru zamanda, doğru yerde doğru bilgiye ulaşmak ve böylece komplikasyonları azaltmaktır (akıllı bileklikler, akıllı hastaneler gibi). Temel hedef, hastaların biyomedikal parametrelerinin gerçek zamanlı ve uzaktan izlenmesi ve gerektiğinde anında müdahaledir. Yararları olarak hızlı karar ve yanıt, esneklik, geçmiş veri yerine anlık veriye erişim ve hastaya özel cihaz üretimi sayıldı.

### 5.3 Giyilebilir teknoloji

Slayttaki tanıma göre giyilebilir teknolojiler genellikle giyilebilir bilgisayarlar, akıllı giyim ve cihazlar, giyilebilir malzemeler gibi terimlerle ifade edilir; bir başka tanımla insanlar tarafından giyilebilecek mekanik ve teknolojik cihazlardır (ekrandan, 00:55:00). Sunucuya göre bir giysinin giyilebilir teknoloji sayılması için akıllı sensörlerden gelen bilginin akıllı telefonlara ya da cihazlara kablosuz aktarılması gerekir. Ayakkabı, çorap, kolye, bileklik gibi baştan ayağa her ürün bu kapsama girebilir.

### 5.4 Sistemin işleyişi

Proje adımları: sensörlerin sisteme uyarlanması, sensörlerin IoT cihazına bağlanması, arayüz tasarımı, algoritmanın yazılması, yazılım testleri ve sistemin devreye alınması.

Hastaya giydirilen tişört ya da atletteki sensörlerden (sıcaklık, nem, kalp ritmi vb.) gelen analog ya da dijital bilgiler mikroişlemci tarafından, hafızasındaki yazılıma göre değerlendirilir. Kontrol cihazı herkes için aynı olsa da her kişiye farklı tanı ve eşikler uygulanabildiği için yazılımın önemi artar. Sensör türünden bağımsız olarak sensörler sisteme doğrudan entegre edilebilir.

İşlenen veriler IoT cihazı üzerinden buluta aktarılır ve anlık ya da istenen aralıklarla veritabanına kaydedilir. Örnekler:

- Tansiyonu takip edilmesi gereken yaşlı bir hasta için günde üç kez belirli saatlerde ölçüm kaydı.
- Hastanede ateşi sık takip edilmesi gereken bir çocuğun sıcaklık bilgisinin hemşire bankosundaki izleme cihazına anlık aktarılması.

Ölçüm referans aralığının dışına çıkınca alarm üretilir ve ilgili hemşire ya da doktora bildirim gider. Sunumda örnek olarak sıcaklığın 36 derecenin üstüne çıkmasının kritik seviye sayılacağı söylendi.

> **Ders sonrası not:** Sunumda 36 °C üstü kritik seviye olarak örneklendi. Normal vücut sıcaklığı yaklaşık 36,5-37,5 °C olduğundan ateş alarmı için eşik büyük olasılıkla daha yüksek (ör. 38 °C civarı) seçilmelidir; aksi halde sağlıklı her hasta için alarm üretilir.

### 5.5 Öne çıkan özellikler

Slayttaki "Neden?" başlığı altında dört özellik sayıldı (ekrandan, 01:00:00):

- Üstün erişilebilirlik: farklı lokasyonlardan izlenebilme (ör. şehir dışına çıkan bir tansiyon hastasının verilerinin gün içinde doktoruna aktarılması).
- Kritik aralığa yaklaşıldığında sağlık çalışanlarına (hemşire, doktor) uygulama bildirimi.
- Sağlık sorunlarının öngörülebilir ve takip edilebilir olması: veritabanında biriken düzenli ölçümler, ör. tansiyon hastalığının erken fark edilmesine yardım eder.
- Platform esnekliği: iOS, Android, Windows, Linux gibi işletim sistemlerinde uyumsuzluk sorunu olmadan çalışma.

Grup, sensör ve kablo temini konusunda sektörden firmalardan destek aldığını belirtti.

## 6. Otobüs Firmaları İçin Ek Sefer Planlama Hizmeti

### 6.1 Sorun ve fikir

Son grup, TÜBİTAK 1512 kapsamında hazırladığı ulaştırma altyapısı projesini sundu. İş fikrinin özeti karar mekanizmasını desteklemek, veri toplamak ve analiz etmek, sorgulama ve raporlamadır. Hedef sektör, karayolu yolcu taşımacılığı yapan firmaların ek sefer planlamasıdır.

Bugün bu planlama yıllardır elle yapılır: sefer, gelir, yolcu ve kapasite raporları elle kontrol edilir ve ek seferler en fazla 2-3 gün, en yoğun dönemde bir hafta önceden planlanabilir. Önerilen sistem veriyi işleyerek bir ay sonrasının ek sefer planını bile yapabilecek; böylece aracın personel planlaması, maliyet hesabı ve vardığı noktadan başka bir noktaya ek planlama yapılması kolaylaşacak, ileriye dönük bütçe planlaması mümkün olacaktır.

### 6.2 Teknoloji

Sistem bir ürün değil, servis üzerinden sağlanan bir entegrasyon hizmetidir. Slayttaki teknolojik yenilik düzeyi başlıkları şunlardır (ekrandan, 01:05:00): .NET Core, RESTful servisler, container ve Docker, DevSecOps, OAuth, mesaj kuyruğu (messaging queue).

- Yazılım .NET Core üzerinde geliştirilecek; veri aktarımı container/Docker içindeki RESTful servislerle yapılacaktır.
- Kişisel verilerin korunması kanunu açısından müşteri bilgisine ihtiyaç yoktur; yalnız kapasite, mevcut durum ve geçmiş toplam yolcu bilgileri gibi kişisel olmayan veriler işlenir.
- Güvenlik için DevSecOps geliştirme modeli izlenecek; servisler arası haberleşmede OAuth yetkilendirme protokolü kullanılacak, haberleşme yalnız yetkilendirilmiş taraflar arasında olacaktır.
- Mesaj kuyruğu ile asenkron çalışılacak; aktarım sırasında servislerden biri kapalı olsa bile yapılmış işlem, çekilmiş veri ya da sorgu sonucu kaybolmaz, servis yeniden ayağa kalktığında ulaşılabilir olur.

> **Ek bilgi (derste anlatılmadı):** Mesaj kuyruğunda (ör. RabbitMQ, Kafka) üretici mesajı kuyruğa bırakır, tüketici hazır olduğunda alır. Üretici ve tüketicinin aynı anda çalışması gerekmediği için bir servisin geçici olarak kapanması veri kaybına yol açmaz; sunumda anlatılan dayanıklılık bu özellikten gelir.

### 6.3 Karar destek akışı

Müşteriden alınan veri servis katmanındaki karar destek algoritmasına çekilir. Hesaplama mantığı firmanın büyüklüğüne göre değişir (ör. günlük 20-30 bin kapasiteli bir firma farklı hesaplanır). Mevcut kapasite, geçmiş tarihlerde taşınan yolcu, toplam doluluk oranları, hafta sonu, özel gün ya da bayram olup olmadığı birlikte değerlendirilir. Sunumdaki örnekte doluluk %65 ve üzerindeyse ek sefer önerisi oluşturulur, grubun kendi veritabanına kaydedilir ve müşteriye bildirim olarak iletilir. Bildirim müşterinin ekranına entegre bir gösterim, SMS, e-posta ya da rapor biçiminde olabilir.

İş planı şirket kuruluşundan sonra kapsam ve gereksinim analiziyle başlar: entegre olunacak sistemin ve uygulamaların topolojisi çıkarılır, hangi veri yapılarının hangi parametrelerle çekileceği kararlaştırılır. Paralelde sanal sunucu hazırlığı ve yazılım geliştirme yürür.

### 6.4 Avantajlar, pazar ve ticarileşme

İş fikrinin avantajları slaytta sefer verimliliklerinin yüksek tutulması, maliyetlerin düşürülmesine destek ve gelirlerde artış olarak verildi (ekrandan, 01:10:00). Otobüslerin en yüksek doluluğa ulaşacak biçimde ek sefer planlanması gelirleri artırır; eski elle yürüyen sistemdeki hatalardan doğan gereksiz giderler de azalır.

Hedef pazar önce yurt içi, uzun vadede (yaklaşık dört yıl sonra) yurt dışı taşımacılık sektörüdür. Yurt içinde karayolu yolcu taşımacılığı yapan dört büyük firmayla görüşülmesi planlanır; ilk yıl bunlardan biriyle entegrasyon anlaşması yapmak, başlangıç yatırımı ve giderleri karşılamaya yetecektir. Grup, bu hizmeti sağlayan bir yazılım rakibi bulunmadığını, firmaların işi elle yaptığını belirtti.

Ticarileşmede iki ilke öne çıkar: düşük yatırım maliyeti ve kullanım oranına göre ödeme. Düşük maliyet için kuruluş aşamasında demirbaş, kira ve fatura giderlerinden kurtaran sanal ofis kullanılacak (aylık yaklaşık 300-500 TL); uzaktan çalışılacak; veritabanı ve sunucu dışında mümkün olduğunca açık kaynak yazılım tercih edilecektir. Gelir modeli olarak, firmaların teknoloji düzeyi düşünülerek hizmeti firmanın kendi bünyesine kurmak yerine hizmet tabanlı (service oriented) model seçildi; bakım ve geliştirme grubun kendisi tarafından sağlanacaktır.

### 6.5 Finansman yapısı

Slayttaki işletme finansman yapısı şöyledir (ekrandan, 01:15:00):

| Kalem | Tutar |
|---|---|
| Finansman ihtiyacı | 575.191,00 TL |
| Başlangıç yatırımı | 75.191,00 TL |
| Kuruluş sermayesi | 500.000,00 TL |
| 1512 hibe desteği | 340.000,00 TL |
| Özsermaye katkısı | 235.191,00 TL |

Tablo iki taraftan okunur:

- İhtiyaç tarafı: başlangıç yatırımı + kuruluş sermayesi = 75.191 + 500.000 = 575.191 TL.
- Karşılama tarafı: 1512 hibe desteği + özsermaye = 340.000 + 235.191 = 575.191 TL.

İki toplam eşittir; yani hibenin karşılamadığı kısım girişimcilerin nakit katkısıyla tamamlanır (ara adım eklendi). Başlangıç yatırımı bilgisayar, kuruluş işlemleri (ticaret odası, noter) ve yıllık ödenen yazılım lisanslarından oluşur. Grup, en az dört yıl krediye başvurmamayı ve her yıl başında nakit varlığını korumayı amaçladığını söyledi.

Finansal grafikte sütunlar gelir, gider ve yıl başındaki nakdi, çizgi ise yıllık kâr-zararı gösterir. İlk yıl tek firmayla çalışılacağı için giderler gelire göre yüksektir ve ikinci yıl başında nakit azalır; ikinci yıl iyi bir kâr elde edilir; üçüncü yılda dört firmayla anlaşılarak yaklaşık 2.731.000 TL kâr öngörülür. Böylece dördüncü yıl başında yurt dışına açılma ya da hizmeti genişletme için güçlü bir nakit varlığı oluşacağı planlanır.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:23:43): İkinci el uygulamasına neden "sözde ikinci el" adı verildi? Ad, projenin farazi olduğu gibi bir anlam mı taşıyor?

> **Cevap (derste verilen):** Grup, "sözde" kelimesinin mecazi kullanıldığını açıkladı: ürün ikinci el olsa da birinci el kalitesindedir. Hoca adın tuhaf durduğunu ve dinleyicide yanlış anlaşılabileceğini belirterek sorunun bu yüzden sorulduğunu söyledi. Buradan çıkan ders, bir girişim projesinin adının açıklama gerektirmeden doğru çağrışımı yapması gerektiğidir.

## Dersin Toparlaması

Bu derste beş grup, TÜBİTAK 1512 biçiminde hazırladıkları girişim projelerini sundu: emanet ödemeli ikinci el alım-satım uygulaması, avatar üzerinde kıyafet deneme uygulaması, kümeli sensör ağı ve İHA ile orman yangını müdahale sistemi, akıllı tişörtle uzaktan hasta takibi ve otobüs firmaları için ek sefer karar destek hizmeti. Sunumlar ortak bir iskeleti izledi: sorun, mevcut çözümler ve rakipler, teknoloji, iş paketleri ve zaman çizelgesi, ekip, pazar ve finansman.

Teknik açıdan derste emanet (bloke) ödeme akışı, kablosuz sensör ağlarında kümeleme ve çevreye duyarlı veri gönderme ile enerji tasarrufu, IoT tabanlı giyilebilir sağlık izleme, mesaj kuyruğu ve OAuth ile güvenli ve dayanıklı servis entegrasyonu gibi kavramlar örneklendi. Finansal tarafta ise bir finansman tablosunun ihtiyaç (yatırım + sermaye) ve karşılama (hibe + özsermaye) taraflarının dengelenmesi görüldü.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
