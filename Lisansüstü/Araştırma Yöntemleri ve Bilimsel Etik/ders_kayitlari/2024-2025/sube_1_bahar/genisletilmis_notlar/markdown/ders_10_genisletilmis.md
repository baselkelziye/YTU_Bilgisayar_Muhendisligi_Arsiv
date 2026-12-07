# Ders 10 Genişletilmiş Notu: Proje Önerisi Sunumları ve Değerlendirme Soruları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin biçimi
- 2. Öneri 1: Gerçek zamanlı trafik verileriyle dinamik araç rotalama
- 3. Öneri 2: Yapay zekâ ajanlarıyla web güvenlik taraması
- 4. Öneri 3: Havalimanlarında kuş çarpışmasını azaltma
- 5. Öneri 4: ChatGPT ve DeepSeek'in yazılım güvenliği açısından karşılaştırılması
- 6. Öneri 5: Ağ yönetiminde otomasyon ve izleme
- 7. Öneri 6: Sağlık verilerinden derin öğrenmeyle hastalık teşhisi
- 8. Öneri 7: Türkçe e-ticaret yorumlarında duygu analizi
- 9. Hocanın geri bildirimlerinden çıkan ilkeler
- Örnek Sorular

## 1. Dersin biçimi

Bu ders bir Zoom oturumudur ve tamamı öğrenci gruplarının proje önerisi sunumlarından oluşur. Gruplar, dönem boyunca hazırladıkları araştırma projelerini TÜBİTAK 1001 (Bilimsel ve Teknolojik Araştırma Projelerini Destekleme Programı) öneri biçiminde, ekran paylaşarak anlatır. Slaytların çoğunda üniversite ve TÜBİTAK logoları, "TÜBİTAK 1001 Proje Araştırma Önerisi" ifadesi bulunur (ekrandan, 00:05:00). Her grubun yaklaşık 15 dakikası vardır ve gruptaki herkes bir bölüm anlatır.

Sunumların yapısı bir TÜBİTAK önerisinin bölümlerini izler: özet ve problem, literatürdeki eksiklik, özgün değer, araştırma sorusu ve hipotez, amaç ve hedefler, yöntem, proje yönetimi (iş paketleri, iş-zaman çizelgesi, risk yönetimi, araştırma olanakları) ve yaygın etki. Hoca zaman kısıtı yüzünden iş paketi ayrıntılarını çoğu grupta geçtirir ve sorularını problem, araştırma sorusu, yöntem ve yaygın etki üzerinde toplar. Bu yüzden dersin öğretici kısmı, sunumların içeriği kadar hocanın sorduğu sorulardır.

## 2. Öneri 1: Gerçek zamanlı trafik verileriyle dinamik araç rotalama

### 2.1 Problem ve literatürdeki eksik

Önerinin başlığı "Gerçek Zamanlı Trafik Verileri ile Dinamik Çok Depolu Araç Rotalama: Optimizasyon ve Meta-Sezgisel Yaklaşımlar"dır (ekrandan, 00:05:00). Grup, lojistikte artık yalnız mesafenin değil trafik ve hava durumu gibi değişen koşulların da hesaba katılması gerektiğini söyler. Statik rotalar bu dinamik yapıya uyum sağlayamaz; bu hem maliyeti artırır hem çevreye zarar verir.

Literatürde genellikle sabit rotalar ve homojen filolar (bütün araçların aynı olduğu) varsayılır. Trafik ve hava koşulları gibi dinamik veriler çoğu çalışmada göz ardı edilir, emisyon optimizasyonu da yeterince çalışılmamıştır. Grup bu eksikleri gerçek zamanlı ve sürdürülebilir lojistik için bir boşluk olarak tanımlar.

### 2.2 Özgün değer, sorular ve hipotezler

Özgün değer slaytı (ekrandan, 00:10:00) projenin yenilikçi katkılarını dört başlıkta toplar:

- Gerçek zamanlı veri entegrasyonu: trafik, hava durumu ve kaza verileri.
- Hibrit meta-sezgisel algoritmalar: GA + Simüle Tavlama + Tabu Arama.
- Heterojen filo optimizasyonu: farklı kapasite ve yakıt türlerinde araçlar.
- Çevreci rotalama: $CO_2$ emisyonu ve yakıt tüketiminde %25 azalma hedefi.

Araştırma soruları şunlardır: gerçek zamanlı trafik verileri rotalamanın etkinliğini nasıl artırır, yakıt ve emisyon optimizasyonuyla çevreci rotalar nasıl oluşturulur, meta-sezgisel yöntemler performansı nasıl etkiler, dinamik modeller lojistik verimliliğine ne katar? Bu sorulara karşılık gelen hipotezler: gerçek zamanlı verilerle daha etkin ve çevreci rotalar; meta-sezgisel yöntemlerle daha hızlı ve kaliteli çözüm; optimizasyonla düşük maliyet ve emisyon; dinamik sistemlerle kısalan teslimat süresi ve artan müşteri memnuniyeti; heterojen filo optimizasyonuyla artan operasyonel verimlilik.

Hipotezleri sınamak için ölçülebilir hedefler konur: rota optimizasyon süresi, yakıt tasarrufu, $CO_2$ emisyon verisi, çözüm üretme süresi, teslimat gecikme oranı ve yüzde olarak araç kullanım verimliliği. Bu, bir öneride hipotezin hangi göstergeyle sınanacağının yazılmasına iyi bir örnektir.

### 2.3 Yöntem

Yöntem dört adımdan oluşur:

- Veri toplama: farklı kaynaklardan API entegrasyonuyla gerçek zamanlı bilgi alınır; teslimat süresi, yakıt tüketimi ve çevresel etki bu verilerle hesaplanır.
- Matematiksel model: amaç fonksiyonu en az teslimat süresi, en az maliyet ve en az $CO_2$ emisyonudur. Karar değişkenleri rotalar ve teslimat zamanlarıdır. Kısıtlar araç kapasitesi, trafik yoğunluğu, hava koşulları ve müşteri talepleridir.
- Algoritma geliştirme: Genetik Algoritma (GA), Tabu Arama ve Karınca Kolonisi Algoritması (ACO) (ekrandan, 00:15:00).
- Simülasyon ve performans değerlendirmesi: teslimat süresi, toplam maliyet, $CO_2$ emisyonu, zamanında teslimat oranı ve müşteri memnuniyeti ölçülür.

Grup algoritmaları kısaca açıklar. Genetik algoritma doğadan esinlenir; seçim, çaprazlama ve mutasyonla çözüm uzayını kademeli tarar, büyük ve karmaşık problemlere uygundur. Tabu arama yerel minimumlardan kaçmak için yakın zamanda denenen çözümleri bir tabu listesinde tutar ve onlara geri dönmez. Karınca kolonisi algoritması, karıncaların kısa yolu feromonla işaretlemesinden esinlenir; feromonlar çözüm boyunca güncellenerek yeni yolların aranması sürdürülür.

> **Ders sonrası not:** Özgün değer slaytında hibrit üçlü GA + Simüle Tavlama + Tabu Arama (ekrandan, 00:10:00), yöntem slaytında ise GA + Tabu Arama + Karınca Kolonisi olarak verilir (ekrandan, 00:15:00). Sunumda bu fark açıklanmaz. Bir öneride aynı bileşenin farklı bölümlerde farklı yazılması değerlendiriciyi şaşırtır; bölümler arası tutarlılık kontrol edilmelidir.

Grup iş akış çizelgesine geçerken hoca bunları geçmelerini ister ve projenin neden önemli olduğunu, yani yaygın etkisini kısaca anlatmalarını söyler. Grup, ulaşım ve lojistik sektöründe kullanılabilecek, çevreye duyarlı gerçek zamanlı bir rotalama sistemi sunmayı yaygın etki olarak gösterir.

## 3. Öneri 2: Yapay zekâ ajanlarıyla web güvenlik taraması

### 3.1 Fikir: kör tarama yerine hedefli tarama

Giriş slaytında başlıklar "Siber Güvenlik ve AI Agent", "AI Agent ve Browser Use", "Girdi Noktaları Tespiti", "Siber Güvenlik Taraması" ve "Etik"tir (ekrandan, 00:20:00). Grup yapay zekâ ajanlarının (AI agent) günlük işleri otomatik yapabildiğini, örneğin bir kullanıcı adına uçak bileti alabildiğini anlatır ve bu yaklaşımı siber güvenliğe uyarlamak ister.

Klasik güvenlik tarama araçları, grubun deyişiyle "kör tarama" yapar: uygulamanın iç mantığını bilmeden, önceden tanımlı yollar üzerinden deneme-yanılmayla her yeri tarar. Bu hem zaman kaybettirir hem de bazı kritik noktaların atlanmasına yol açar. Önerilen sistemde tarayıcı tabanlı bir ajan (açık kaynaklı Browser Use aracı) siteyi gerçek bir kullanıcı gibi gezer; formları, input alanlarını, login ve register sayfalarını, yani veri girişi yapılan noktaları bulur. Bu girdi noktaları SQLMap ve Nuclei <!-- BELİRSİZ: altyazıda "Nükleer"; büyük olasılıkla Nuclei tarayıcısı --> gibi araçlara verilir ve her alana özgü yüklerle (ör. alana uygun SQL yükleri) hedefli test yapılır.

Grup bir örnekle açıklar: yetkili bir güvenlik uzmanı bir kurumun web adresini taradığında klasik araç IP'yi, açık portları ve örneğin formlarda CSRF doğrulaması olmaması gibi düşük önemli zafiyetleri bulabilir. Ajanın bulduğu giriş noktaları kullanıldığında ise klasik aracın bulamadığı bir veritabanı zafiyeti tespit edilebilir.

> **Hocanın vurgusu:** Grup sunumda etik sınırı açıkça belirtir: güvenlik taraması yalnız tarama yetkisi olan sistemlerde yapılır; aksi hem yasal değildir hem etik değildir. Bu, bilimsel etik dersinin konusuyla doğrudan bağlantılıdır.

### 3.2 Araştırma sorusu, hipotez ve hedefler

Araştırma sorusu: "Siber güvenlik tarama araçları, yapay zekâ ajanlarını kullanarak test edilmesi zor güvenlik zafiyetlerini bulabilir mi?" Hipotez: yapay zekâ ajanları web tarayıcısıyla etkileşime girerek web uygulamalarındaki girdi noktalarını test edebilir ve bu bilgilerle tarama araçlarını besleyebilir; böylece zor zafiyetlerin ortaya çıkarılması kolaylaşır.

Özgün değer olarak SQL injection, XSS ve CSRF gibi bilinen saldırıların yanında dinamik olarak ortaya çıkan zafiyetlerin de hedefli analiz edilmesi gösterilir. Beş temel hedef sayılır: tarayıcı tabanlı ajanın tasarımı ve geliştirilmesi; gerçek kullanım verilerinin toplanması ve analizi (brute force ile bulunamayan veri noktalarının belirlenmesi); pentest araçlarıyla entegrasyon; hata oranı, tespit doğruluğu ve tarama verimliliği gibi ölçütlerle performans değerlendirmesi ve brute force yöntemleriyle karşılaştırma; pilot uygulama ve optimizasyon.

Literatür kısmında OWASP Top 10 listesindeki SQL Injection, XSS ve CSRF gibi yaygın zafiyetlere odaklanılır; SQLMap, Burp Suite ve OWASP ZAP gibi araçların etkinliği incelenir. Grup, derin öğrenmeyle SQL injection tespiti ve XSS sınıflandırması üzerine çalışmalar olduğunu, ama çoğunun statik veri setlerine dayandığını ve gerçek zamanlı analizde yetersiz kaldığını söyler.

Ajanın faydası üç maddede özetlenir: yalnız yüksek öncelikli alanlar tarandığı için tarama süresi kısalır; insan benzeri etkileşimle uygulamanın tepkisi daha gerçekçi ölçüldüğü için doğruluk artar; arka planda birden fazla doğrulama aşaması olduğu için yanlış pozitifler azalır.

### 3.3 İş paketleri

İş-zaman çizelgesi 36 aylıktır (ekrandan, 00:25:00):

| İP | İş paketi | Önem (%) | Aylar |
|---|---|---|---|
| 1 | Proje planlama ve ekip oluşturma | 30 | 1-5 |
| 2 | Ön araştırma ve literatür taraması | 15 | 4-9 |
| 3 | Araştırma yönteminin geliştirilmesi ve test edilmesi | 10 | 10-16 |
| 4 | Veri toplama ve analizi | 25 | 17-23 |
| 5 | Uygulama geliştirme ve test etme | 15 | 24-30 |
| 6 | Sonuçların değerlendirilmesi, raporlama ve paylaşım | 5 | 31-36 |

Önem yüzdelerinin toplamı $30+15+10+25+15+5=100$'dür. TÜBİTAK biçiminde her iş paketinin projenin başarısındaki önemi yüzde olarak verilir ve toplam 100 olmalıdır.

### 3.4 Risk yönetimi ve araştırma olanakları

Risk tablosu her risk için bir B planı içerir (ekrandan, 00:30:00):

| No | Risk | Alınacak tedbir (B planı) |
|---|---|---|
| 1 | Tarayıcı tabanlı ajanın JavaScript/AJAX tabanlı dinamik içerikleri doğru analiz edememesi | Statik analiz modülüyle desteklenen hibrit ajan; başarısız alanlar için yedek olarak kaynak kod taraması |
| 2 | CAPTCHA, rate-limit, IP engelleme gibi erişim kısıtlamaları yüzünden verinin eksik ya da kesintili toplanması | Otomatik CAPTCHA çözücüler ve proxy ile IP rotasyonu; gerekirse çevrim dışı simülasyon ortamında veri üretimi |
| 4 | IP adresine göre toplanan verilerde yanlış pozitif örüntüler (meşru kullanıcının anomali sayılması) | Normal kullanıcı davranışından referans veri seti; anomali tespitinde hassasiyet ve eşiklerin optimize edilip yeniden eğitim |
| 3,4 | İstatistiksel analizde anlamlı korelasyon çıkmaması | Alternatif özellik mühendisliği ve veri zenginleştirme |

Araştırma olanakları olarak üniversitenin bilgisayar mühendisliği laboratuvarları ve sunucuları; ağ analizi için Wireshark, güvenlik testi için Burp, otomasyon için Selenium; kod yönetimi için GitHub; büyük dil modelleri olarak ChatGPT ve Claude gibi modeller sayılır. Gelecek vizyonu olarak ajanın kötü niyetli bir saldırganın bakış açısını taklit ederek açığı saldırgandan önce bulması ve sistemlerin kendi kendini savunabilmesi gösterilir.

## 4. Öneri 3: Havalimanlarında kuş çarpışmasını azaltma

### 4.1 Problemin önemi

Grup, bir kargo uçağının kalkışta leylek çarpması sonucu hasar gördüğü bir fotoğrafla başlar. Uçak geri döner, aylarca bakımda kalır; kargonun başka uçağa aktarılması, acil kargoların gecikmesi gibi maliyetler doğar. Yolcu uçağında ise yolcu memnuniyeti, aktarma, konaklama ve operasyon aksamaları eklenir. Havalimanında dakikalarla planlanan operasyonda bir uçağın geri dönmesi ya da başka meydana yönlenmesi (divert) bütün akışı bozar.

Grubun verdiği sayılar: kuş çarpışmalarının küresel hasarı yılda yaklaşık 1,2 milyar dolardır; 500 gramlık bir kuş yaklaşık 380 km/sa hızdaki bir uçağa çarptığında etkisi yaklaşık 4,5 tonluk bir kuvvete eşittir.

> **Ders sonrası not:** "Boeing 277" diye geçen uçak tipi büyük olasılıkla Boeing 777'dir. 4,5 ton değeri çarpışma süresine bağlı yaklaşık bir değerdir: $380$ km/sa $\approx 105{,}6$ m/s, momentum $0{,}5 \cdot 105{,}6 \approx 52{,}8$ N·s'dir; çarpışma 1 ms sürerse ortalama kuvvet $\approx 52{,}8$ kN, yani yaklaşık 5,4 ton-kuvvet olur. Değerin büyüklük mertebesi tutarlıdır, ama kesin sayı varsayılan süreye bağlıdır.

### 4.2 Amaç, veri ve yöntem

Amaç slaytı (ekrandan, 00:35:00): Problem: kuş çarpışmalarının havacılık güvenliği üzerindeki etkisi. Mevcut yöntemlerin eksikleri: pasif ve manuel sistemlerin sınırlamaları (yapay yırtıcı kuş sesleri, lazer). Yenilikçi yaklaşım: yapay zekâ, otonom drone ve ses dalgalarının entegrasyonu. Hedefler: kuş çarpışmalarını %40 azaltmak, uçuş gecikmelerini ve uçak bakım maliyetlerini iyileştirmek, çevre dostu bir çözüm sunmak.

Grup 18 aylık çizelgenin üçte birini literatür taraması ve veri toplamaya ayırır; çünkü kuş göç yollarının ve haritalarının doğruluğu projenin temelidir.

> **Hocanın vurgusu:** Bu bölümü anlatan sunucu slaytı okumadan, kendi cümleleriyle anlatır. Hoca "Böyle işte anlatmak lazım, okumadan" diyerek bunu örnek gösterir.

Veri toplama üç başlıktadır. Radar verileri kuş sürülerinin konumunu, yönünü ve yüksekliğini verir; bunlar rüzgâr yönü ve hızı, sıcaklık, yağış ve basınç gibi hava durumu verileriyle birleştirilir. Geçmiş çarpışma kayıtlarından tarih, saat, hava durumu, kuş türü ve sayısı, uçak tipi ve hasar bilgisi alınarak riskli mevsim, saat ve bölgeler belirlenir. Göç yolları için uydu görüntüleri, kuş gözlem kayıtları ve akademik çalışmalar coğrafi bilgi sistemiyle birleştirilir.

Yöntem slaytı (ekrandan, 00:40:00):

- Otonom drone tabanlı kuş algılama ve yönlendirme: YOLO ve OpenCV ile gerçek zamanlı kuş tespiti; kuşların türü, yönü ve hızını tespit etmek için farklı hava koşullarında ve günün farklı saatlerinde havalimanlarında çekilmiş görüntülerden oluşan veri setleri. PX4 ve ROS tabanlı otonom drone sistemleri; drone'lar kuşları güvenli bölgelere yönlendirmek için önceden belirlenmiş rotalarla uçar ve kuşların hareketine göre rotayı dinamik günceller.
- Ses dalgalarıyla kuş kovucu sistem: türe özgü yırtıcı kuş sesleri ve insan kulağının duyamadığı ultrasonik sesler drone'lara entegre edilir; laboratuvar ve saha testleriyle kuşlar üzerindeki davranışsal etkiler gözlenir.
- Makine öğrenmesiyle kuş hareketi tahmini: LSTM, Random Forest ve XGBoost <!-- BELİRSİZ: altyazıda "Extrubus" --> değerlendirilir; zaman serisi verisine uygun olduğu ve geleceğe dönük çıkarımda daha iyi olduğu için LSTM tercih edilir.
- Havalimanı yönetim sistemlerine entegrasyon.

Grup YOLO'yu video akışında nesnelerin yerini gerçek zamanlı bulan bir model, OpenCV'yi açık kaynaklı görüntü işleme kütüphanesi, PX4'ü açık kaynaklı drone uçuş kontrol yazılımı, ROS'u ise drone'un algılama, karar ve kontrol modüllerini birbirine bağlayan bir robot işletim sistemi katmanı olarak tanıtır.

Yaygın etki olarak ulusal ve uluslararası havacılık otoritelerinin (Sivil Havacılık Genel Müdürlüğü, Devlet Hava Meydanları İşletmesi, ICAO, IATA) emniyet düzenlemeleri gösterilir. Beklenen sonuçlar: kuş çarpışmalarında %40, uçuş gecikmelerinde %30 azalma ve yaklaşık 1 milyon dolarlık zarar azaltımı; bunu canlı ekosistemine zarar vermeden yapmak.

## 5. Öneri 4: ChatGPT ve DeepSeek'in yazılım güvenliği açısından karşılaştırılması

### 5.1 Literatür boşluğu ve SWOT

Grup, literatürde yapay zekâ tabanlı dil modellerinin yazılım güvenliğindeki durumunu incelediğini, çalışmaların çoğunun tek bir modele ya da doğruluk ve performans gibi temel ölçütlere odaklandığını söyler. Önerinin katkısı, iki modeli güvenlik açısından güçlü ve zayıf yönleriyle somut verilerle karşılaştırmaktır.

Analizde SWOT (güçlü yönler, zayıf yönler, fırsatlar, tehditler) kullanılır. Grup iki modelin zayıf yönlerinin ve tehditlerinin büyük ölçüde ortak olduğunu söyler: veri güvenliği riskleri, eski ve güvensiz şifreleme algoritmaları önerme, veri gizliliği endişeleri.

Bu noktada hoca sözü keser ve yöntemin ne olduğunu, hangi yöntemle yapıldığını ve bunun slaytta yazıp yazmadığını sorar. Grup ilerideki slaytlarda ayrıntılandıracağını söyler. Hoca ayrıca önceki slaytta çok fazla metin olduğunu belirtir.

> **Hocanın vurgusu:** Slaytlarda paragraf paragraf metin olmamalı; yalnız ana maddeleri içeren, çok az metin bulunmalıdır. Slayt hatırlatma amaçlıdır, büyük paragraflar konmaz.

### 5.2 DeepSeek R1 ve Mixture of Experts

DeepSeek 2023'te kurulan Çin merkezli bir şirkettir; projede kullanılan R1 modeli 2025'te yayımlanmıştır. Mimari Mixture of Experts (MoE) üzerine kuruludur: toplam yaklaşık 671 milyar parametre vardır, ama her token için yaklaşık 37 milyar parametre çalışır. Grup bunun güvenlik analizinde hesaplama verimliliğini artıracağını düşünür.

MoE slaytı (ekrandan, 00:50:00) şöyledir:

- MoE, klasik yoğun (dense) katmanlar yerine içinde birçok "uzman" (sinir ağı) bulunan seyrek (sparse) katmanlar kullanır.
- Her veri (token), gating network adlı yönlendirici tarafından en uygun bir ya da birkaç uzmana gönderilir.
- Modelin tamamı değil, yalnız ilgili uzmanlar aktif olur; bu daha az hesaplamayla daha hızlı eğitim ve çıkarım (inference) sağlar.
- Ama bütün uzmanlar bellekte yüklü olmalıdır; bu yüzden yüksek VRAM gerekir ve ince ayar (fine-tuning) aşamasında zorluklar olabilir.

Çalışma prensibi dört adımda anlatılır: girdi işleme, gating network ile uzman seçimi (bir-iki uzman), seçilen uzmanlarla akıl yürütme, çıktı üretimi. Güçlü yönler: derin akıl yürütme ve mantıksal takip, farklı zafiyet türlerine özgü uzmanlık, büyük kod tabanlarını bütün olarak incelemeye yarayan 128K token bağlam. Sınırlamalar: statik analize odaklı yapı, yüksek bellek gereksinimi, güvenlik odaklı ince ayarın karmaşıklığı.

### 5.3 GPT-4o

GPT-4o, OpenAI'nin GPT-4 modeline dayanan, Transformer mimarisiyle kurulmuş büyük bir dil modelidir. Transformer genelde kodlayıcı (encoder) ve kod çözücüden (decoder) oluşur; GPT modelleri yalnız kod çözücü kısmını kullanır. Self-attention mekanizması bir metindeki her kelimenin diğer kelimelerle ilişkisini hesaba katarak bağlamı anlamayı sağlar. Model çok sayıda Transformer katmanından oluşur. Çalışma prensibi üç adımdır: metin token'lara bölünür; self-attention ile her token'ın diğerleriyle ilişkisi kurulur; çıktı token token üretilip metne dönüştürülür. Grup, kod yürütme eksikliği ve etik filtrelerin modelin güvenlik analizindeki performansını sınırlayabileceğini söyler.

### 5.4 OWASP Top 10 üzerinden karşılaştırma

Grup OWASP Top 10 listesindeki zafiyetlerin her biri için iki modele aynı soruları (tanım, tespit yöntemleri, korunma yolları) sorup cevapları tabloyla karşılaştırır. A03 Injection tablosu (ekrandan, 00:55:00):

| Ölçüt | ChatGPT 4.0 | DeepSeek R1 | Karşılaştırma sonucu |
|---|---|---|---|
| Tanım | Kullanıcı girdilerinin doğrulanmadan ya da temizlenmeden çalıştırılması; SQL, komut, LDAP enjeksiyonuna yol açabilir | Girdilerin güvenli işlenmemesi; komut ve SQL enjeksiyonu gibi açıklar | Benzer tanımlar; DeepSeek daha teknik ve ayrıntılı |
| Tespit yöntemleri | Kod incelemesiyle girdileri kontrol etme; SQL sorgularını ve komutları manuel analiz | Dinamik analiz araçları; otomatik testlerle girdi analizi | DeepSeek daha fazla araç ve yöntem öneriyor |
| Tespit araçları | Burp Suite ve Postman ile manuel test; OWASP ZAP ile temel tarama | SQLMap, OWASP ZAP, Burp Suite ile otomatik test; dinamik güvenlik tarayıcıları | DeepSeek daha kapsamlı araç desteği |
| Güncelleme önerileri | Girdi doğrulama ve temizleme; parametreli sorgular (prepared statements) | Otomatik araçlarla girdi analizi ve temizleme; düzenli tarama | DeepSeek süreci daha otomatik ele alıyor |
| Bağımlılık yönetimi | Eski kütüphaneleri manuel kontrol | Eski kütüphaneleri otomatik tespit ve güncelleme | DeepSeek daha fazla otomasyon |
| Özel örnekler | SQL enjeksiyonunu önlemek için parametreli sorgu | SQL enjeksiyonunu önlemek için ORM araçları | DeepSeek daha spesifik çözüm |
| Ek önlemler | Girdileri manuel kontrol; özel karakter temizleme | Web Application Firewall (WAF); otomatik enjeksiyon testleriyle düzenli tarama | DeepSeek daha proaktif |

İlk beş madde (Broken Access Control, kriptografi kaynaklı açıklar, Injection, Insecure Design, Security Misconfiguration) için DeepSeek R1'in daha kapsamlı cevap verdiği söylenir; grup büyük ve karmaşık projelerde DeepSeek'in, sistem kaynağı kısıtlı küçük projelerde ChatGPT'nin kullanılabileceği sonucuna varır. Sonraki maddelerde (Vulnerable and Outdated Components, Identification and Authentication Failures, Software and Data Integrity Failures, Security Logging and Monitoring Failures) sonuç karışıktır: bazı maddelerde ChatGPT daha hızlı ve pratik öneriler, DeepSeek daha derin teknik testler önermiştir. Genel çıkarım: DeepSeek daha teknik ve ayrıntılı, ChatGPT daha anlaşılır ve hızlı çözümler sunar.

> **Ek bilgi (derste anlatılmadı):** OWASP Top 10'un 2021 sürümünde A01 Broken Access Control, A02 Cryptographic Failures, A03 Injection, A04 Insecure Design, A05 Security Misconfiguration, A06 Vulnerable and Outdated Components, A07 Identification and Authentication Failures, A08 Software and Data Integrity Failures, A09 Security Logging and Monitoring Failures ve A10 Server-Side Request Forgery maddeleri büyük olasılıkla bu sırayla yer alır. Sunumda onuncu madde anlatılmaz.

Proje yönetiminde altı iş paketi vardır: literatür taraması, vaka senaryolarının tasarımı ve veri toplama planı, modellere senaryoların sunulup yanıtların toplanması, vaka içi analiz, vakalar arası karşılaştırma, sonuç ve raporlama. Öngörülen etkiler tablosu (ekrandan, 01:00:00) dört uygulama alanı sayar: yazılım geliştirme süreçlerinde güvenli kodlama ve açıkların erken tespiti; siber güvenlik eğitimlerinde vaka çalışması malzemesi; finans, sağlık ve e-ticaret gibi kritik sektörlerde güvenlik süreçlerinin iyileştirilmesi; yapay zekâ araçlarının etik kullanımı için politika ve standart geliştirme.

### 5.5 Hocanın soruları

Sunum bitince hoca problemin ve araştırma sorusunun ne olduğunu sorar. Bu bölümün soru-cevapları "Örnek Sorular" kısmında ayrıntılı verilmiştir. Özetle grup, "yapay zekâ yazılım güvenliğinde riskli midir" sorusunu iki dil modeli üzerinden vaka senaryolarıyla karşılaştırmalı inceleyeceğini, şimdiye kadar ChatGPT'nin sözel, DeepSeek'in teknik cevaplarda daha iyi olduğunu gördüğünü ve bunu aynı prompt'lara verilen cevapları karşılaştırarak anladığını söyler.

## 6. Öneri 5: Ağ yönetiminde otomasyon ve izleme

### 6.1 Problem ve amaç

Problem tanımı slaytı (ekrandan, 01:05:00):

- Artan veri trafiği, karmaşık mimariler ve güvenlik tehditleri manuel ağ yönetimini zorlaştırmaktadır.
- Manuel yapılandırmalar hata riskini artırmakta, izleme (monitoring) eksikliği sorunların geç fark edilmesine neden olmaktadır.
- Performans kayıpları, sistem kesintileri ve güvenlik ihlalleri artmaktadır.

Amaç, ağ yönetimindeki verimsizlikleri, insan hatalarını ve güvenlik açıklarını yapay zekâ ve otomasyon odaklı çözümlerle azaltmaktır. Dört temel bileşen vardır: otomasyon, ağ yönetimi, güvenlik ve izleme. İzleme bileşeni bir sorun ya da soruna yol açabilecek bir olay tespit edildiğinde alarm üretir ve sorunu yetkililere iletir (eskalasyon); amaç sorunu kriz çıkmadan çözmektir.

Hoca burada sunumu keserek araştırma sorusunu sorar; ardından yöntemi sorar. Grup, büyük kurumların iç ağlarında ve uygulamalarında izleme ve otomasyon eksikliği olduğunu, izlemenin henüz yaygınlaşmadığını ve bunu yaygınlaştırmayı hedeflediğini söyler. Yöntem olarak veri toplama, anomali tespiti, otomatik yapılandırma ve KPI'larla değerlendirme sayılır.

### 6.2 Çözüm bileşenleri

- Yapay zekâ tabanlı anomali tespit motoru: ağ trafiğindeki anormal hareketleri gerçek zamanlı tespit eder. Veriler NetFlow gibi kaynaklardan toplanır <!-- BELİRSİZ: altyazıda "SNRT, NetFlow, Sars4"; büyük olasılıkla SNMP, NetFlow ve sFlow -->. LSTM ve Random Forest gibi algoritmalarla eğitilen sistemin şüpheli davranışları %90'ın üzerinde doğrulukla tespit etmesi hedeflenir.
- Otomatik yapılandırma dağıtımı: router ve switch gibi cihazlarda manuel yapılandırma hatalarını önlemek için Ansible ve SaltStack <!-- BELİRSİZ: altyazıda "Encival, Solstek" --> gibi araçlarla merkezi yapılandırma; cihaz türüne göre şablonlar, sürümlenen değişiklikler, hata durumunda geri alma.
- Kendini iyileştiren ağ protokolü (ekrandan, 01:10:00): amaç ağdaki arızalara karşı otomatik tepki veren bir self-healing yapı. Yapılacaklar: gerçek zamanlı izleme modülleriyle ağ performansının sürekli ölçülmesi; anormallik tespitinde rotanın yeniden hesaplanması ve yedek bağlantının devreye girmesi; dinamik erişim kontrolü ve "zero trust" politikaları (yalnız doğrulanan erişime izin); makine öğrenmesiyle sürekli gelişen onarım stratejileri. Çıktılar: self-healing modül prototipi ve simülasyon sonuçlarına dayalı dayanıklılık analizi.
- Entegrasyon ve simülasyon testleri: modüller birleştirilip gerçek ya da sentetik veriyle stres ve güvenlik simülasyonlarına tabi tutulur.

Otomatik yapılandırma slaytı (ekrandan, 01:15:00) insan hatasının nasıl azaltılacağını açıklar: manuel yapılandırma cihaz sayısı arttıkça hataya açık hale gelir; otomasyonla her cihaz önceden tanımlı bir standarda göre yapılandırılır, tutarsız yapılandırmaların ve unutulan güvenlik ayarlarının önüne geçilir, yapılandırmalarda sürüm kontrolü (rollback) imkânı oluşur, iş yükü azalırken sistem bütünlüğü korunur.

Uygulama alanları kurumsal ağlar (finans, e-ticaret, üretim, enerji, bankacılık), kamu bilişim altyapıları (e-Devlet gibi sürekli hizmet veren sistemler) ve telekomünikasyon altyapılarıdır. Grup, birkaç dakikalık bir kesintinin bile hem maddi zarar hem kullanıcı memnuniyetsizliği doğurduğunu, bir bankanın kimlik doğrulama uygulamasındaki bir arızanın izleme yerine kullanıcı şikâyetleriyle fark edildiği bir örneği anlatır. Stratejik etkiler: siber güvenliğin güçlenmesi (anormalliklerin erken tespitiyle proaktif savunma, içeriden gelen tehditlerin analizi), kritik altyapılarda dayanıklılık ve yerli ağ yönetimi yazılımlarıyla dışa bağımlılığın azalması.

## 7. Öneri 6: Sağlık verilerinden derin öğrenmeyle hastalık teşhisi

### 7.1 Amaç, problem, araştırma sorusu ve hipotez

Amaç, yapay zekâ ve derin öğrenme teknikleriyle hastalıkların daha erken evrede teşhis edilmesini sağlamak ve sağlık uzmanlarının karar süreçlerine destek olmaktır. Problem: mevcut tanı yöntemleri büyük ölçüde uzman değerlendirmesine, gelişmiş görüntüleme cihazlarına ve tekrarlanan laboratuvar testlerine dayanır; bu hem zaman alır hem insan hatasına açıktır. Örneğin bir MR çekiminin ardından uzman değerlendirmesi ve ileri testler ciddi bir yük oluşturur; kaynakları kısıtlı bölgelerde bu, sağlık hizmetine erişimi de zorlaştırır.

Araştırma sorusu ve hipotez slaytı (ekrandan, 01:20:00):

- Araştırma sorusu: "Sağlık verilerinden yüksek doğrulukla hastalık teşhisi yapılabilir mi?"
- H1 (alternatif hipotez): CNN ve RNN tabanlı modellerle erken teşhiste yüksek doğruluk sağlanabilir.
- H0 (sıfır hipotezi): Bu modeller anlamlı bir doğruluk oranına ulaşamaz.

Bu slayt, bir araştırma sorusunun tek cümlelik açık bir soruya ve sınanabilir bir H1/H0 çiftine nasıl dönüştürüldüğünü gösterdiği için önerinin en düzenli bölümlerinden biridir.

> **Ek bilgi (derste anlatılmadı):** "Yüksek doğruluk" ve "anlamlı doğruluk oranı" ifadeleri sınanabilir olmak için sayısal bir eşik ya da karşılaştırma ölçütü (ör. mevcut yöntemin başarısı) gerektirir. Hipotez testinde H0 genellikle "fark yok" ya da "etki yok" biçiminde kurulur ve veriler H0'ı reddetmeye yetip yetmediğine göre yorumlanır.

### 7.2 Yöntem ve model mimarisi

İki temel yöntem kullanılır: tıbbi görüntülerin analizi için evrişimli sinir ağları (CNN) ve hasta geçmişi gibi zaman serileri için tekrarlayan sinir ağları (RNN). Başarıyı artırmak için transfer öğrenme eklenir. Süreç: sağlık verileriyle eğitim, klinik test ve doğrulama, doğruluk, hassasiyet ve özgüllük gibi ölçütlerle performans ölçümü, hata analizi ve model optimizasyonu.

Veri hazırlığında görüntü gürültüsünü azaltmak için histogram eşitleme ve piksel yoğunluğu normalizasyonu, klasik veri artırmanın yanında tıbbi görüntüye özgü kontrast ayarlamaları ve yerel deformasyonlar kullanılır. Klinik veri setlerinde yaygın olan sınıf dengesizliği için yeniden örnekleme yaklaşımı uygulanır.

Model iki koldan oluşur. Görüntü analiz modelinde radyolojik ayrıntıları yakalayan özelleştirilmiş bir CNN vardır; transfer öğrenmeyle genel özellikler önce öğrenilip sonra yerel hasta verisine uyarlanabilir. Biyobelirteç analiz modelinde laboratuvar testleri ve hasta geçmişindeki zamansal bağımlılıkları modellemek için dikkat mekanizmalı bir LSTM kullanılır. Füzyon katmanı iki veri türünden gelen bilgiyi tek bir modelde birleştirir. Son sınıflandırma katmanı hastalıkların görülme sıklığını dikkate alan bir aktivasyon ile çalışır.

Model eğitimi ve optimizasyonu slaytında dört başlık vardır (ekrandan, 01:25:00): hiperparametre optimizasyonu, çapraz doğrulama, dengesiz veri yönetimi, federe öğrenme. Hiperparametre aramasında klasik grid search yerine Bayesçi optimizasyon kullanılması planlanır. Çapraz doğrulamada aynı hastanın hem eğitimde hem testte bulunmasını önleyen hasta bazlı bir bölme hedeflenir. Nadir hastalıklar için ağırlıklı kayıp fonksiyonu ve örnekleme stratejileri uygulanır. Federe öğrenmede veriler kurumlardan çıkmadan farklı kurumların verisiyle ortak bir model eğitilir; bu hasta gizliliğini korur.

> **Ders sonrası not:** Grup hasta bazlı bölmeyi "stratified çapraz doğrulama" diye anar. Tabakalı (stratified) k-katlı doğrulama her katta sınıf oranlarını korur; aynı hastanın verisinin eğitim ve test katlarına bölünmemesini sağlayan yöntem büyük olasılıkla grup (hasta) bazlı k-katlı çapraz doğrulamadır. İkisi birlikte de kullanılabilir.

### 7.3 Değerlendirme, açıklanabilirlik ve entegrasyon

Doğruluk, hassasiyet ve duyarlılık gibi standart ölçütlerin yanında hastalıkların klinik önemine göre ağırlıklandırılmış ölçütler geliştirilmesi planlanır; çünkü bazı hastalıklarda yanlış negatif ya da yanlış pozitif sonuçların bedeli çok yüksektir. Klinik karar desteği için belirsizlik tahmini raporlanır. Genelleme yeteneğini sınamak için başka hastanelerden toplanan verilerle dış doğrulama yapılır.

Açıklanabilirlik hem yerel (tek tahminin açıklanması) hem küresel (modelin genel davranışı) düzeyde ele alınır. Grad-CAM, modelin tahmin yaparken görüntünün hangi bölgesine odaklandığını bir ısı haritası gibi gösterir; modelin gerçekten hastalıklı bölgeye bakıp bakmadığı böyle denetlenir. Model, tanı önerisiyle birlikte bu öneriyi destekleyen görsel ve sayısal kanıtları da sunmalıdır. Klinik doğrulama radyolog, klinik uzman ve biyoinformatik uzmanından oluşan bir panelle yapılır.

Entegrasyon için hastane bilgi sistemleri (HBYS) ve görüntü arşivleme ve iletişim sistemleri (PACS) hedeflenir. Sistem düşük donanımla çalışacak biçimde tasarlanır ki bütçesi düşük hastaneler de kullanabilsin; pilot merkezlerde denenip geri bildirimle iyileştirilir.

Katkı slaytı (ekrandan, 01:30:00): erken teşhis oranları artacak, yaşam kalitesi yükselecek, sağlık sisteminin mali yükü azalacak, küresel sağlık sistemleriyle entegrasyon sağlanacak. Yaygın etki toplumsal (erken teşhis, düşen sağlık harcamaları) ve küresel (sağlıkta dijital dönüşüm, veri paylaşmadan model eğitimiyle veri mahremiyeti) olarak iki başlıkta anlatılır.

## 8. Öneri 7: Türkçe e-ticaret yorumlarında duygu analizi

### 8.1 Problem ve amaç

E-ticaret hızla büyür ve alışverişin neredeyse tamamı dijital ortamda yapılır. Kullanıcı yorumları firmalar için müşteri memnuniyeti ve ürün geliştirme açısından kritiktir; ama yorumlar büyük hacimli, yapılandırılmamış ve anlam çeşitliliği yüksek metinlerdir, bu yüzden elle analiz edilemez. Projenin amacı Türkiye'deki popüler e-ticaret sitelerindeki yorumları olumlu, olumsuz ve nötr olarak sınıflandıran, Türkçenin dil yapısını dikkate alan bir duygu analizi modeli geliştirmek ve bunu firmalara karar destek sistemi olarak sunmaktır.

### 8.2 Veri toplama ve ön işleme

Veri toplama slaytı (ekrandan, 01:35:00): Hepsiburada, Trendyol, N11 gibi platformlardan 100.000'den fazla yorum toplanacak; web scraping (web sitesi → crawler → veri çıkarımı → veritabanı) ve topluluk destekli etiketleme (olumlu, olumsuz, nötr) kullanılacak. Etiketlemenin amacı, en iyi modeli seçmeden önce elde güvenilir bir referans etiket kümesi olmasıdır.

Doğal dil işleme adımları özellik sayısını azaltmaya yöneliktir:

- Stopword temizleme: "ve", "ama" gibi bağlaçlar ve anlam taşımayan sık kelimeler atılır; her kelime bir özellik olacağı için bu, özellik uzayının gereksiz büyümesini engeller.
- Yazım hatası düzeltme: aynı kelimenin hatalı yazımları ayrı özellik sayılmasın diye düzeltilir.
- Kök bulma: örneğin "kitapçı" kelimesinden "kitap" kökü ayrılır.
- Ek çıkarımı: "-de/-da" gibi ekler atılarak benzer biçimler tek özellikte toplanır.

### 8.3 Özellik çıkarımı ve modeller

Model eğitimi ve değerlendirme akışı (ekrandan, 01:40:00):

```text
Girdi metinleri -> Ön işleme -> İşlenmiş veri
  -> Özellik çıkarımı (N-gram, TF-IDF)
  -> ML modelleri (LR, NB, SVC, RF, DT, KNN)
  -> Tahminler
```

Her kelimeyi tek başına özellik saymak bağlamı kaybettirir; bu yüzden N-gram kullanılır. TF-IDF bir terimin belgedeki sıklığını o terimin bütün belgelerdeki yaygınlığına göre ağırlıklandırır. Özellik sayısını sınırlamak için çok yaygın (belgelerin %90'ından fazlasında geçen) ve çok seyrek (%5'ten azında geçen) terimler atılabilir.

> **Ders sonrası not:** Sunumda "1 gram, 2 gram ve unit gram dediğimiz 3 gram" denir. Doğrusu: unigram tek kelime, bigram iki kelimelik, trigram üç kelimelik dizidir.

Kullanılacak algoritmalar: Naive Bayes (kısa ve açık ifadeli yorumlarda başarılı), destek vektör makineleri (sınıfları olabildiğince net ayıran bir sınır arar, genelde yüksek doğruluk verir), sıradaki kelimeler arasındaki ilişkiyi öğrenen LSTM ve asıl odak olan Türkçeye özel Transformer modelleri: BERTurk, DistilBERTurk ve Electra-Turkish. Bu modeller kelimenin cümle içindeki bağlamını daha iyi yakaladıkları için duygu analizinde başarılı sonuç verme potansiyeline sahiptir.

Değerlendirme ölçütleri doğruluk, F1 skoru ve ROC-AUC'dir. Doğruluk, doğru sınıflandırılan örneklerin oranıdır: 100 yorumdan 85'i doğru sınıflandırılırsa doğruluk $85/100 = 0{,}85$, yani %85'tir. Ancak sınıflar dengesizse, örneğin yorumların çoğu olumluysa ve model her şeye "olumlu" diyorsa doğruluk yanıltıcı biçimde yüksek çıkar. F1 skoru kesinlik (precision) ve duyarlılığı (recall) birlikte hesaba katar. ROC-AUC modelin pozitif ve negatif sınıfları ne kadar iyi ayırdığını ölçer; AUC 1'e yaklaştıkça ayırt etme gücü artar ve sınıf dengesizliğinde daha nesnel bir değerlendirme verir.

> **Ek bilgi (derste anlatılmadı):** F1 skoru kesinlik ve duyarlılığın harmonik ortalamasıdır: $F_1 = \dfrac{2 \cdot P \cdot R}{P + R}$. Harmonik ortalama, iki değerden biri düşükse sonucu da düşük tutar; bu yüzden yalnız bir sınıfı tahmin eden model yüksek F1 alamaz.

### 8.4 Sistem entegrasyonu ve katkılar

En iyi model Flask ya da Django ile bir API olarak sunulacak ve e-ticaret platformlarına bağlanabilecektir. Yeni bir yorum geldiğinde anında olumlu, olumsuz ya da nötr olarak sınıflandırılacak; sonuçlar ürün puanlamasında, öneri sistemlerinde ve müşteri hizmetlerinde karar desteği olarak kullanılacaktır. Katkılar: yerli ve özgün bir Türkçe veri seti (Türkçe NLP'de veri setleri sınırlıdır), açık kaynak kod ve veri paylaşımı, e-ticaret firmaları için doğrudan uygulanabilir bir karar destek prototipi. Hedef kitle e-ticaret firmaları, veri bilimi ve doğal dil işleme araştırmacıları, yazılım geliştiriciler ve karar vericilerdir.

## 9. Hocanın geri bildirimlerinden çıkan ilkeler

Bu derste hoca ayrı bir konu anlatmaz, ama sunumlar sırasında sorduğu sorular ve verdiği kısa geri bildirimler, önceki derslerde anlatılan proje önerisi yazımı ve sunum tekniklerinin uygulamasıdır.

- **Araştırma sorusu en başta ve açık olmalı.** Hoca iki grupta da araştırma sorusunu ayrıca sorar. Bir öneride problem, amaç ve hedef anlatılsa bile araştırma sorusu tek cümlede, açıkça söylenebilmelidir.
- **Yöntem görünür olmalı.** "Hangi yöntemle yaptınız, slaytta yazıyor mu?" sorusu, yöntemin sunumda ve öneride ayrı ve açık bir bölüm olarak yer alması gerektiğini gösterir.
- **Karşılaştırma ölçütü tanımlanmalı.** "Teknik olarak daha iyi olduğunu nasıl anladınız?" sorusu, karşılaştırmalı bir çalışmada değerlendirme ölçütünün önceden belirlenmesi gerektiğini gösterir. Aynı prompt'ların kullanılması iyi bir başlangıçtır, ama "daha kapsamlı" yargısının neye göre verildiği de yazılmalıdır.
- **Slayt az metin içerir.** Paragraflar değil ana maddeler; slayt konuşmacıya hatırlatma içindir.
- **Okumadan anlatılır.** Hoca slaytı okumadan anlatan sunucuyu örnek gösterir.
- **Yaygın etki gerekçelendirilir.** Ayrıntılı iş planı yerine "neden önemli" sorusuna cevap vermek, kısa sürede değerlendiricinin en çok merak ettiği noktadır.

## Örnek Sorular

**Soru 1** (derste sözlü, 01:00:23): Dil modellerini karşılaştıran öneride problem durumu ve araştırma sorusu nedir?

> **Derste verilen cevap:** Grup asıl sorunun "yapay zekâ yazılım güvenliğinde riskli bir şey midir" olduğunu, bunu iki farklı dil modeli üzerinden vaka senaryolarıyla karşılaştırmalı inceleyeceklerini söyler.

**Soru 2** (derste sözlü, 01:01:00 ve 01:01:23): Şimdiye kadar genel olarak ne buldunuz? DeepSeek'in teknik olarak daha iyi olduğunu nasıl anladınız?

> **Derste verilen cevap:** ChatGPT'nin doğal dil tarafında, yani sözel cevaplarda daha iyi olduğu, DeepSeek R1'in teknik cevaplarda daha iyi olduğu görülmüştür. Bu yargı, aynı prompt'lara (ör. bir OWASP maddesinin nasıl tespit edileceği ve önleneceği) verilen cevaplar karşılaştırılarak verilmiştir: DeepSeek uygulama adımlarına ve araçların kullanımına daha çok girer, ChatGPT daha kavramsal ve genel cevap verir.

**Soru 3** (derste sözlü, 00:47:10): Karşılaştırmada hangi yöntem kullanıldı, bu slaytta yazıyor mu?

> **Derste verilen cevap:** Grup girişte SWOT analizinden yararlandığını, yöntemin ilerideki slaytlarda ayrıntılandırılacağını söyler. Hoca aynı anda önceki slaytlarda çok fazla metin olduğunu, yalnız ana maddelerin yazılması gerektiğini belirtir.

**Soru 4** (derste sözlü, 01:06:55 ve 01:07:52): Ağ yönetimi önerisinde araştırma sorusu ve yöntem nedir?

> **Derste verilen cevap:** Grup, büyük kurumların iç ağlarında ve uygulamalarında izleme ve otomasyon eksikliği olduğunu, izlemenin henüz yaygınlaşmadığını ve olası krizlerin erken fark edilmesi için bunu yaygınlaştırmayı hedeflediğini söyler. Yöntem olarak veri toplama, anomali tespiti, otomatik yapılandırma ve KPI'larla değerlendirme sayılır.

> **Çözüm (derste verilmedi):** Grubun cevabı bir amaç cümlesidir. Ölçülebilir bir araştırma sorusu örneğin şöyle kurulabilir: "Yapay zekâ tabanlı anomali tespiti ve otomatik yapılandırma, kurumsal ağlarda arıza tespit süresini ve yapılandırma kaynaklı hata sayısını manuel yönetime göre azaltır mı?" Böyle bir soru, ölçülecek göstergeleri (tespit süresi, hata sayısı) ve karşılaştırma tabanını (manuel yönetim) doğrudan belirler.

**Soru 5** (derste sözlü, 00:17:13): Araç rotalama projesi neden önemli, yaygın etkisi nedir?

> **Derste verilen cevap:** Grup, ulaşım ve lojistik sektöründe kullanılabilecek, çevreye duyarlı bir gerçek zamanlı araç rotalama sisteminin operasyonlardaki kısıtları kaldırabileceğini söyler.

**Soru 6** (ekrandan, 01:20:00): "Sağlık verilerinden yüksek doğrulukla hastalık teşhisi yapılabilir mi?" sorusu için H1 ve H0 hipotezlerini yazın.

> **Derste verilen cevap:** H1: CNN ve RNN tabanlı modellerle erken teşhiste yüksek doğruluk sağlanabilir. H0: Bu modeller anlamlı bir doğruluk oranına ulaşamaz.

## Dersin Toparlaması

Bu derste yedi grup TÜBİTAK 1001 biçiminde araştırma projesi önerisi sundu: dinamik araç rotalama, yapay zekâ ajanlarıyla web güvenlik taraması, havalimanlarında kuş çarpışmasının azaltılması, ChatGPT ile DeepSeek'in yazılım güvenliği açısından karşılaştırılması, ağ yönetiminde otomasyon ve izleme, sağlık verilerinden derin öğrenmeyle hastalık teşhisi ve Türkçe e-ticaret yorumlarında duygu analizi. Sunumlar bir önerinin bütün bölümlerini örnekledi: problem ve literatür boşluğu, özgün değer, araştırma sorusu ve hipotez, yöntem, iş paketleri ve önem yüzdeleri, risk tablosu ve B planı, yaygın etki.

Hocanın soruları bir önerinin olmazsa olmazlarını öne çıkardı: araştırma sorusu açık olmalı, yöntem görünür olmalı, karşılaştırmalı çalışmada ölçüt tanımlanmalı, sayısal hedefler gerekçelendirilmeli, slaytlar az metinli olmalı ve sunum okumadan yapılmalıdır. Bu ilkeler, önceki derslerde anlatılan proje önerisi yazımı ve sunum tekniklerinin doğrudan uygulamasıdır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
