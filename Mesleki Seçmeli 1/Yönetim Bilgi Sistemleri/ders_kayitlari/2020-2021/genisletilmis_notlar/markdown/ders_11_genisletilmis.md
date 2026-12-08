# Ders 11 Genişletilmiş Notu: Bilgi Sistemlerinin İşletme Değeri, Yatırım Değerlendirme Modelleri ve Değişim Yönetimi

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Önceki Konunun Tekrarı: Kurumun Bilgi Sistemleriyle Yeniden Tasarımı
- 2. Uygulama Örneği: Elektronik Belge Yönetim Sistemine Geçiş
- 3. Yönetim, Kurum ve Teknoloji Döngüsü
- 4. Bölümün Hedefleri ve Bilgi Sistemi Yatırımları
- 5. Geleneksel Sermaye Bütçeleme Modelleri
- 6. Vaka: Yeni Bir Tedarik Zinciri Yönetim Sisteminin Bütçesi
- 7. Stratejik Değerlendirme: Portföy Analizi ve Puanlama Modelleri
- 8. Bilgi Sistemlerinde Başarı ve Başarısızlık
- 9. Uygulamanın Yönetimi ve Küresel Sistemler
- Örnek Sorular

## 1. Önceki Konunun Tekrarı: Kurumun Bilgi Sistemleriyle Yeniden Tasarımı

Hoca derse, bir önceki haftanın konusu olan "kurumun bilgi sistemleriyle yeniden tasarımı" bölümünü hızla tekrar ederek başladı. O bölümde sorulan sorular şunlardı: Kurumda değişim olduğunda işletme açısından hangi işlemler değişir, yeni bir bilgi sistemi hangi adımlarla kurulur, sistem geliştirmenin temel riskleri nelerdir ve yeni sistemlerle iş süreçlerinin stratejisi nasıl oluşturulur?

### 1.1 Kurumsal analiz ve kritik başarı faktörleri

Bilgi sistemleri için bir yol haritası çizmek gerektiğinde önce kurumsal analiz (enterprise analysis, business systems planning) yapılır (ekrandan, 00:05:00). Bu analizin iki adımı vardır:

- Kurum çapındaki bilgi gereksinimlerinin analizi.
- Anahtar varlıkların ve bunların özelliklerinin belirlenmesi.

Ardından bir süreç ve veri sınıflama matrisi oluşturulur; hoca bu matrisin ayrıntısına girilmediğini belirtti.

Stratejik analizde kurumun bilgi gereksinimlerini belirlemenin ikinci yolu kritik başarı faktörleridir. Her departmanın yöneticisi kendi departmanı için kritik başarı faktörlerini çıkarır. Bunlar toplanır ve analiz edilir; kurumun kritik başarı faktörleri bunların birleşimi olarak tanımlanır. Bu faktörler için karar destek sistemleri tanımlanır ve böylece bilgi sistemlerinin önceliği, yani hangi sistemin hangi sırayla ve hangi ilişkiler içinde kurulacağı ortaya çıkar.

### 1.2 Kurumsal değişim spektrumu

Bilgi sistemleriyle gerçekleşen kurumsal değişim farklı şiddetlerde olabilir:

- **Otomasyon:** belli işlemlerin bilgisayarla yapılması. Risk de getiri de düşüktür.
- **Rasyonalizasyon:** iş süreçlerinin akışının düzene sokulması. Risk biraz daha yüksektir.
- **İş süreçlerinin yeniden tasarımı (business process reengineering, BPR):** bütün iş süreçlerinin radikal biçimde yeniden oluşturulması.
- **Paradigma kayması:** şirket bazında yeni kavramlar getirilmesi, işin ve beklentilerin doğasının değişmesi. Riski de getirisi de en yüksek olandır.

İş akışı yönetimi (workflow management), işletmecilikte çok kullanılan ve bilgisayar sistemleriyle pek çok uygulaması olan bir yaklaşımdır. Yeniden tasarım sırasında kurum içindeki evrak akışı, iş akışı ve iş süreçlerinin sıralaması yeniden düzenlenir; amaç belgelerin daha kolay ve daha etkin biçimde bir yerden başka yere aktarılmasıdır.

### 1.3 Etkin yeniden tasarımın adımları

Slaytta etkin yeniden tasarım için şu adımlar yer alıyordu (ekrandan, 00:10:00):

- Üst yönetim geniş bir stratejik vizyon geliştirmelidir.
- Yönetim, mevcut süreçlerin performansını anlamalı ve bir başlangıç noktası (baseline) olarak ölçmelidir.
- Bilgi teknolojisinin süreç tasarımını baştan etkilemesine izin verilmelidir.
- BT altyapısı iş süreçlerindeki değişiklikleri destekleyebilecek durumda olmalıdır.

Hoca bu noktada örnek olarak ABD'de konut kredisi (mortgage) işlemlerinin yeniden yapılandırılmasını andı ve bir öğrenciden, üniversitenin iş akış sistemine dair hazırladığı şemayı paylaşmasını istedi (bkz. Bölüm 2).

### 1.4 Toplam kalite yönetimi ve süreç iyileştirme

İş süreci yönetimi (business process management), toplam kalite yönetimi ve altı sigma gibi kavramlar daha önce görülmüştü. Toplam kalite yönetiminde kalitenin sorumluluğu kurumdaki herkes tarafından paylaşılır; iş süreci yönetiminde ise süreçler bir metodolojiyle, şirket içinde ve dışında sürekli iyileştirilir.

Bilgi sistemleri toplam kalite yönetimine şu yollarla katkıda bulunur:

- Üretimin ve ürünün basitleştirilmesi.
- Kıyaslama (benchmarking) için temel sağlanması.
- Kullanıcı taleplerinin ürünü ve süreci değiştirmede rehber olarak kullanılması.
- Çevrim (süreç akışı) süresinin kısaltılması.
- Tasarım kalitesinin ve hassasiyetinin artırılması, üretim hatalarının azaltılması.

### 1.5 Sistem geliştirme, paket yazılım ve özelleştirme

Bilgi gereksinimlerinin belirlenmesi, sistem tasarımı, test, dönüşüm (paralel, doğrudan, pilot, aşamalı geçiş), bakım ve prototipleme gibi adımlar sistem analizi ve yazılım mühendisliği derslerinde görüldüğü için kısaca geçildi.

Uygulama yazılım paketleri, ticari olarak satılan ya da kiralanan, önceden yazılmış ve kodlanmış genel uygulamalardır. **Özelleştirme (customization)**, paketin kuruma özgü gereksinimleri karşılayacak biçimde değiştirilmesidir; önemli olan bunu yazılımın bütünlüğünü bozmadan yapmaktır. **Teklif isteği (Request for Proposal, RFP)** ise satıcının ürününün kurumun özel gereksinimlerini ne kadar karşılayabileceğini belirlemek için yazılım ya da hizmet satıcılarına gönderilen ayrıntılı soru listesidir (ekrandan, 00:20:00). Hoca, kurumların yazılım birimlerinde çalışacak mühendisler olarak alınacak yazılımların seçiminde bunun önemli bir iş olduğunu vurguladı.

Hoca, özelleştirmenin toplam uygulama maliyetine etkisini gösteren eğriye bakarak çok fazla özelleştirme istendiğinde maliyetin çok arttığını söyledi.

### 1.6 Son kullanıcı, dış kaynak ve nesneye yönelik geliştirme

Son kullanıcıların geliştirmeye etkisi önemlidir; alışkanlıkları değişeceği için dirençleri göz önünde bulundurulmalıdır. Bu, sistem analizindeki kullanılabilirlik fizibilitesiyle ilişkilidir. Geleneksel yaşam döngüsünde orta ve üst yönetim ihtiyacı bilgi sistemleri yönetimine aktarır, sistem analistleri ayrıntılandırır ve tasarım önerir, programcılar yazılımı geliştirir, yazılım sonra son kullanıcıya aktarılır. Belli alt işlerin alt yüklenicilere verilmesi dış kaynak kullanımıdır (outsourcing). Nesneye yönelik geliştirmede analiz (uygulama, "ne") sistem tasarımına (sistem mimarisi, alt sistemler) ve nesne tasarımına (veri yapıları, algoritmalar, kontroller) ayrılır, uygulama aşamasında programlama ve veri tabanı erişimi yapılır (ekrandan, 00:25:00).

## 2. Uygulama Örneği: Elektronik Belge Yönetim Sistemine Geçiş

Hoca, yakın zamanda yaşanmış bir yeniden tasarım örneği olarak üniversitenin resmî yazışma sürecinin elektronik belge yönetim sistemine (EBYS) taşınmasını ele aldı. Bir öğrenci, süreci önceki ve sonraki hâliyle bir şema üzerinden anlattı (ekrandan, 00:30:00).

### 2.1 EBYS öncesi süreç

Şemada iki birim ve bir saklama bölümü vardı.

Yazıyı yazan birim:

- İlgili üst yazının yazılması ve eklerinin eklenmesi (iki nüsha olarak).
- Üst yazıya sayı numarası verilmesi ve kayıt defterine işlenmesi (kime ve nereye gönderildiği dahil).
- Yazının, birimdeki yetkili sayısı kadar parafa ve imzaya açılması.

Yazının saklanması:

- Gönderilen yazının bir nüshasının dosyaya kaldırılması.
- Yıl sonunda evrakın arşive kaldırılması.

Yazıyı alan birim:

- Yazının fiziksel olarak götürülüp zimmet ile teslim alınması (götüren kişi teslim ettiğine dair imza alır).
- Gelen yazının kayıt defterine işlenmesi ve evrak takip sürecinin elle başlaması.
- Yazının değerlendirilmesi sonucunun duyurulması.
- Gerekiyorsa cevap yazısının yazılması (bu durumda bütün süreç tekrarlanır).

### 2.2 EBYS sonrası süreç ve kazanımlar

Yeni sistemde ekler fiziksel olarak dolaşmaz; yazının eki varsa taranıp elektronik hale getirilir. Yazı yalnızca parafa açılır. Kayıt defterine elle işleme ve sayı numarası verme adımı yoktur, bu işlem otomatik gerçekleşir.

Öğrencinin ve hocanın birlikte saydığı kazanımlar şunlardır:

- Aradaki adım sayısı azalır ve geçiş daha hızlı olur.
- Yazı EBYS üzerinden karşı tarafa doğrudan ulaştığı için kaybolma, yolda düşme ya da karşı tarafın "almadım" demesi ihtimali kalmaz.
- Alan birimde gelen yazının ayrıca kayda işlenmesi gerekmez.
- Elle dosyalama ve arşive kaldırma adımı kalkar; sistem belli bir süre sonra yazıyı kendisi arşive alır. Bu, hem gönderen hem alan taraf için geçerlidir.

<!-- BELİRSİZ: EBYS sonrası şemanın karesi yok; sonraki süreç yalnız altyazıdaki sözlü anlatımdan aktarıldı. -->

## 3. Yönetim, Kurum ve Teknoloji Döngüsü

Yeni bölümün (bilgi sistemlerinin işletme değerini anlamak ve değişimi yönetmek) konusu, bir bilgi sistemi kurulduğunda ya da yönetimde değişiklik olduğunda işletme açısından neyin değiştiği, özellikle sistem analizindeki ekonomik fizibiliteye karşılık gelen ekonomik değerlendirmelerdir (ekrandan, 00:35:00).

Hoca bölümün başındaki şemayı ders boyunca akılda tutulması gereken bir çerçeve olarak tanıttı (ekrandan, 00:40:00). Şemanın yapısı şöyledir:

```text
İş sorunları --> Yönetim -----\
             --> Kurum --------> Bilgi sistemi --> İş çözümleri
             --> Teknoloji ---/                        |
      ^                                                |
      +------------------------------------------------+
```

Şemadaki örnek, çok sayıda projesi olan büyük bir şirkette proje yönetiminin iyileştirilmesidir:

- **İş sorunları:** zayıf proje maliyet muhasebesi, merkezi kaynak dağıtımının olmaması, yönetilecek çok sayıda proje.
- **Yönetim:** proje yönetim yazılımını seçer, aşama kapılı (project gate) proje metodolojisini uygular, BT'yi firmanın iş stratejisiyle bütünleştirir.
- **Kurum:** bir proje yönetim ofisi kurar, proje yöneticilerini eğitir.
- **Teknoloji:** kurumsal proje yönetimi (EPM) yazılımını kurar, SAP gibi temel ERP yazılımıyla ve diğer altyapı bileşenleriyle bütünleştirir, web tabanlı proje işbirliği yazılımı kullanır; yeni yaklaşımlar için yeni ürünleri araştırır.
- **Bilgi sistemi:** maliyet muhasebesini getirir, projelerin merkezi kontrolünü oluşturur, firmanın BT altyapısını iş stratejisiyle bütünleştirir.
- **İş çözümleri:** maliyetlerin azalması, kaynakların daha etkin kullanılması, projelerin daha kısa sürede tamamlanması.

Bu bir döngüdür: Bilgi sistemi iş süreçlerine çözüm getirir; iş süreçlerinde yeni bir değişiklik ya da sorun ortaya çıkınca bu yönetime bildirilir, kurumsal bir çözüm bulunur, teknolojik altyapı değiştirilir ve bilgi sistemi yeniden düzenlenir.

> **Hocanın vurgusu:** Bu döngü işletmedeki her alana (tedarik zincirinin alt başlıkları, insan kaynaklarının alt başlıkları vb.) ayrı ayrı uygulanabilir. Hoca öğrencilerden kendi yönetim bilgi sistemi projelerine bu şemayı uygulamalarını istedi.

## 4. Bölümün Hedefleri ve Bilgi Sistemi Yatırımları

### 4.1 Bölümün soruları

Bölümün hedefleri sorular biçiminde verildi (ekrandan, 00:35:00; ayrıntısı Örnek Sorular bölümünde):

- Kurulan bir bilgi sisteminin işletmeye faydası nasıl ölçülür ve bunun için hangi modeller kullanılır?
- Sistem projelerinin çoğu neden başarısız olur, temel nedenler nelerdir?
- Yeni bir sistemin çevresindeki kurumsal değişim, başarıyı sağlamak için nasıl yönetilmelidir?
- Uluslararası bilgi sistemleri geliştirilirken ne gibi farklılıklar ortaya çıkar?
- Kurum, sistemleri iş süreçlerine daha etkin aktarmak için hangi stratejileri izlemelidir?

Hoca, bir bilgi sisteminin faydasını sayıya dökmenin zor olduğunu belirtti: Sayılabilir faydalar, sayılamayan faydalar ve dolaylı etkiler vardır. Geniş ölçekli projelerin karmaşıklığı da değerlendirmeyi zorlaştırır.

### 4.2 İki tür bilgi sistemi yatırımı

- **Sistem (uygulama) projeleri:** birçok departmanda doğrudan kullanılacak ya da birkaç departmanı ilgilendiren bir iş sürecinin otomasyonu, yeniden tasarım varsa bilgi sistemlerinin yenilenmesi.
- **Altyapı projeleri:** bilgi sistemlerinin iyileştirilmesi için kurulan altyapı uygulamaları.

### 4.3 BT yatırımlarının değeri

Slaytta BT yatırımlarının değeri iki grupta veriliyordu (ekrandan, 00:50:00):

- BT yatırım değerleri: iş süreçlerinin iyileştirilmesi ve yönetimin karar vermesinin iyileştirilmesi.
- Uzun vadeli değerler: stratejik konumun güçlendirilmesi, yeni teknolojilerin ve ürünlerin uygulamaya alınması.

Hoca iki temel değeri şöyle açıkladı. Birincisi, sistemin yürüyen iş sürecini iyileştirmesidir: Örneğin muhasebeye kurulan bir bilgi sistemi muhasebedeki işlerin daha iyi ve daha sağlıklı yürümesini sağlar. İkincisi, yönetimin karar vermesini geliştiren analitik uygulamalardır: Günlük işler zaten yürür, ama bir yıllık işlem sonucunda arşivde biriken veriyi özetleyerek önümüzdeki yıl için karar almada kullanılacak kıymetli bilgiye ulaşılabilir mi? Bunun için mevcut uygulamalarda değişiklik ya da yeni BT yatırımı gerekip gerekmediği bu soruyla anlaşılır.

## 5. Geleneksel Sermaye Bütçeleme Modelleri

Hoca bu modellerin çoğunun sistem analizi dersindeki ekonomik fizibiliteden bilindiğini, bazılarının ayrıntılı, bazılarının yalnız kavram olarak işleneceğini söyledi. Sermaye bütçeleme, nakit giriş ve çıkışlarının ölçülmesine dayanır ve altı model içerir (ekrandan, 01:15:00):

- Geri ödeme yöntemi (payback method).
- Muhasebe getiri oranı (accounting rate of return on investment, ROI).
- Net bugünkü değer (net present value, NPV).
- Maliyet-fayda oranı (cost-benefit ratio).
- Kârlılık endeksi (profitability index).
- İç getiri oranı (internal rate of return, IRR).

Bir yatırımın kârlı olup olmadığına, ne kadar maliyet ve ne kadar fayda getireceğine karar verirken yeni bir projede bunların hepsine bakılır.

### 5.1 Maliyetler ve faydalar

- **Maliyetler:** donanım, ağ (telekomünikasyon), yazılım, hizmetler ve personel. Bir sistem kurulurken ya da değiştirilirken iş gücü, altyapı yazılımı, alınan hizmetler, donanım ve ağ çözümlerinin hepsi maliyettir.
- **Somut (tangible) faydalar:** doğrudan paraya çevrilebilen faydalar; artan verimlilik, düşen işletme maliyeti, azalan iş gücü.
- **Soyut (intangible) faydalar:** daha iyi hizmet, kaynak kontrolünün iyileşmesi, kurumsal planlamanın gelişmesi, daha iyi kalite kontrol.

Hoca somut faydaya iki örnek verdi. Ayda 3000 ürün üretilirken otomasyon sistemiyle aynı üründen ayda 4500 üretilebiliyorsa, artan verim paraya çevrilebilir. Üretim biriminde 5 kişi çalışırken artık 2 kişi çalışıyorsa, bu da azalan iş gücü olarak doğrudan bir maliyet düşüşüdür. Soyut faydalar ise "5 işçiden 2 işçiye indik, aylık ödemeleri şu kadar" diye hemen sayıya dökülemez; dolaylı yoldan araştırılmaları gerekir.

### 5.2 Finansal modellerin sınırları

Finansal model kurarken şu kısıtlarla karşılaşılır:

- Maliyet ve fayda aynı zaman diliminde oluşmaz.
- Soyut faydaları ölçmek zordur.
- Modeller belirli iş fonksiyonlarına yönelik uygulamaları kayırma eğilimindedir.
- Sosyal ve kurumsal maliyet ve faydalar gözden kaçabilir.

## 6. Vaka: Yeni Bir Tedarik Zinciri Yönetim Sisteminin Bütçesi

Slayttaki vaka, tedarik zinciri yönetim sistemini yenileyen genel ürün satan bir perakende zinciridir (ekrandan, 01:20:00). Sistemden beklenenler:

- Envanter maliyetlerini düşürmek (stokta tutulan ürünler).
- İş gücü maliyetlerini düşürmek (envanter ve takip personeli).
- Telekomünikasyon maliyetlerini düşürmek (envanter ve sevkiyat takibi için telefonda daha az zaman).
- Taşıma maliyetlerini düşürmek (sevkiyatları birleştirme, daha verimli sevk planları).

### 6.1 Maliyet ve fayda tablosu

Tablo 0. yıl (geliştirme yılı) ve 1-5. yıllar için düzenlenmiştir (ekrandan, 01:25:00). 0. yıldaki ilk yatırım kalemleri şunlardır:

| Grup | Kalemler | 0. yıl tutarı (\$) |
|---|---|---|
| Donanım | Sunucular (7 × 80.000), yedek sunucular (4 × 80.000), yükleme rampası PC'leri (100 × 1250), RFID cihazları (1000 × 1175), depolama | 2.980.000 |
| Ağ altyapısı | Yönlendirici ve hub'lar (300 × 4100), güvenlik duvarları (2 × 6300), kablosuz RF ağ, yedek ağ sistemi, telekom hatları | 4.216.850 |
| Yazılım | Veri tabanı, web sunucusu (Apache, 0), tedarik zinciri planlama ve yürütme modülleri | 1.662.500 |
| İş gücü | İş personeli, BS personeli, dış danışmanlar, son kullanıcı eğitimi | 2.608.000 |
| Toplam | | 11.467.350 |

Sonraki yıllarda yeni donanım alımı yoktur, ama her yıl süren harcamalar vardır: telekom hatları, personel, danışmanlık ve eğitim için yılda 995.000 \$; donanım ve yazılım bakımı ile güncellemeleri için yılda 515.000 \$ (240.000 + 275.000). Böylece 1-5. yılların her birinde toplam harcama 1.510.000 \$'dır.

Faydalar (azalan iş gücü, envanter, taşıma ve telekomünikasyon maliyetleri) 0. yılda yoktur, çünkü sistem o yıl hazırlanmaktadır. 1. yılda toplam fayda 6.700.000 \$ (1.650.000 + 3.500.000 + 1.300.000 + 250.000), 2-5. yıllarda her yıl 6.450.000 \$'dır.

Toplamlar şöyle bulunur (ara adım eklendi):

- Toplam maliyet: $11{.}467{.}350 + 5 \times 1{.}510{.}000 = 19{.}017{.}350$ \$.
- Toplam fayda: $6{.}700{.}000 + 4 \times 6{.}450{.}000 = 32{.}500{.}000$ \$.
- Net nakit akışı: 0. yılda $-11{.}467{.}350$ \$; 1. yılda $6{.}700{.}000 - 1{.}510{.}000 = 5{.}190{.}000$ \$; 2-5. yıllarda $6{.}450{.}000 - 1{.}510{.}000 = 4{.}940{.}000$ \$.

> **Ders sonrası not:** Hoca tutarları sözlü olarak "11.467 dolar", "19.017" ve "her ay 6700" diye okudu. Tablodaki değerler milyon düzeyindedir (11.467.350 \$ vb.) ve yıllıktır; aylık değildir.

### 6.2 Finansal modellerle hesap

Finansal modeller tablosu aynı nakit akışları üzerinden kuruludur (ekrandan, 01:30:00).

**Geri ödeme süresi.** Başlangıç yatırımının geri kazanılması için gereken süredir. Formülü: ilk yatırım / yıllık net nakit girişi. Kümülatif nakit akışından da bulunur:

| Yıl | Net nakit akışı (\$) | Kümülatif nakit akışı (\$) |
|---|---|---|
| 0 | −11.467.350 | −11.467.350 |
| 1 | 5.190.000 | −6.277.350 |
| 2 | 4.940.000 | −1.337.350 |
| 3 | 4.940.000 | 3.602.650 |
| 4 | 4.940.000 | 8.542.650 |
| 5 | 4.940.000 | 13.482.650 |

Kümülatif akış 2. ve 3. yıl arasında sıfırı geçer; slaytta geri ödeme süresi 2,5 yıl olarak verilmiştir. Hoca bu noktanın şekil çizilerek de bulunabileceğini söyledi.

> **Ders sonrası not:** 3. yıl içinde doğrusal ara değerleme yapılırsa geri ödeme süresi $2 + 1{.}337{.}350 / 4{.}940{.}000 \approx 2{,}27$ yıl çıkar. Slayttaki 2,5 yıl büyük olasılıkla yarım yıla yuvarlanmış değerdir.

**Muhasebe getiri oranı (ROI).** Önce yıllık net kâr bulunur, sonra toplam başlangıç yatırımına bölünür. Slayttaki formül:

$$\text{Net kâr} = \frac{\text{Toplam fayda} - \text{Toplam maliyet} - \text{Amortisman}}{\text{Kullanım ömrü}}$$

Burada amortisman ilk yatırıma eşittir (11.467.350 \$) ve ömür 6 yıldır (geliştirme yılı dahil):

$$\frac{32{.}500{.}000 - 19{.}017{.}350 - 11{.}467{.}350}{6} = \frac{2{.}015{.}300}{6} \approx 335{.}883$$

$$\text{ROI} = \frac{335{.}883}{11{.}467{.}350} \approx \%2{,}93$$

**Net bugünkü değer (NPV).** Beklenen nakit akışlarının bugünkü değerinden başlangıç yatırımı çıkarılır. Slayttaki hesap %5 iskonto oranıyla `=NPV(0.05,H2:M2)-11,467,350` biçimindedir ve sonuç 10.158.359,99 \$'dır:

$$\text{NPV} = \sum_{t=1}^{5} \frac{\text{NNA}_t}{(1{,}05)^t} - 11{.}467{.}350 \approx 21{.}625{.}710 - 11{.}467{.}350 = 10{.}158{.}360$$

**Maliyet-fayda oranı.** Toplam fayda bölü toplam maliyettir:

$$\frac{32{.}500{.}000}{19{.}017{.}350} \approx 1{,}71$$

Hoca toplam maliyetin nereden geldiğini yeniden gösterdi: 11 milyonluk ilk yatırıma sonraki yılların harcamaları eklenince yaklaşık 19 milyon olur.

**Kârlılık endeksi.** Gelecek nakit akışlarının bugünkü değerinin ilk yatırıma oranıdır; yatırımın kârlılığı hakkında fikir verir:

$$\frac{21{.}625{.}710}{11{.}467{.}350} \approx 1{,}89$$

**İç getiri oranı (IRR).** Bir yatırımın kazanması beklenen getiri oranıdır; projenin gelecekteki nakit akışlarının bugünkü değerini başlangıç yatırımına eşitleyen iskonto (faiz) oranıdır (ekrandan, 01:40:00). Örnekte `=IRR(H3:M3)` ile %33 bulunmuştur.

Bütün değerler python ile yeniden hesaplanıp slayttaki sonuçlarla tutarlı bulundu (ROI ≈ %2,93; oran ≈ 1,709; NPV ≈ 10.158.360; endeks ≈ 1,886; IRR ≈ %33,4).

Hoca bu bölümü, şirketlerin bütün yatırım planlamalarında kullanılan ekonomik hesapların bilgi sistemi yatırımlarına da aynen uygulandığını söyleyerek bağladı. Sistemden elde edilen fayda, geliştirme maliyeti ve işletim maliyeti kullanılarak bu değerler hesaplanır ve bilgi sisteminin işletme değeri anlaşılır.

## 7. Stratejik Değerlendirme: Portföy Analizi ve Puanlama Modelleri

Bir sistemi kurmanın birden fazla alternatifi vardır. **Portföy analizi**, her alternatifin faydasını ve riskini saptayarak potansiyel uygulamaların bir görünümünü çıkarır. Bir projenin riski ve firmaya faydası iki eksen olarak düşünülür:

| | Düşük risk | Yüksek risk |
|---|---|---|
| Yüksek fayda | Hemen tanımla ve geliştir | <!-- BELİRSİZ: bu hücre derste anlatılmadı --> |
| Düşük fayda | Rutin projeler | Kaçın |

Rutin projelerin riski düşüktür ama firmaya faydası da sınırlıdır; bunlar işlerin yürümesi için zaten yapılır. Riski yüksek, faydası düşük projelerden kaçınılmalıdır. Riski düşük, faydası yüksek projeler hemen tanımlanıp geliştirilmelidir.

<!-- BELİRSİZ: Portföy şemasının karesi yok; tablo yalnız altyazıdaki üç durumdan kuruldu. -->

**Puanlama (skorlama) modelleri**, alternatif sistemler arasında karar vermek için her alternatife puan veren sistemlerdir.

Slaytta ayrıca iki stratejik yaklaşım yer alıyordu (ekrandan, 01:45:00):

- **Gerçek opsiyon fiyatlama modelleri:** getirisi belirsiz BT yatırımlarını finansal opsiyon değerleme teknikleriyle değerlendiren modeller.
- **Bilgi katma değer yaklaşımı:** bir iş sürecine giren bilgiye odaklanır; yeni bilgi sistemlerinin iş süreçlerinde yarattığı değişikliklerin maliyet ve faydasını belirler.

Hoca BT yatırımlarının verimliliği konusunda şunu ekledi: Üretimle ilişkili BT uygulamaları verimliliği açıkça artırır. Hizmet sektöründe ve bilgi endüstrisinde ise faydalar yüksek olsa da ölçmek daha zordur.

## 8. Bilgi Sistemlerinde Başarı ve Başarısızlık

### 8.1 Problem alanları

Başarıyı sağlamak için bir sistemi kurarken hangi verinin kullanılacağı, hangi işlemlerin yapılacağı, sistemin nasıl tasarlanacağı ve maliyetinin ne olacağı birlikte düşünülmelidir. Bunların her birinde sorun çıkabilir.

**Tasarım** (ekrandan, 01:50:00):

- Temel iş gereksinimlerinin yakalanamaması.
- Bilginin kullanımı zor bir biçimde sunulması; zayıf kullanıcı arayüzü.
- Kurumun yapısı, kültürü ve hedefleriyle uyumsuzluk.

Hoca kullanıcı arayüzünün önemini vurguladı: Ne kadar iyi ve yüksek performanslı bir yazılım hazırlanırsa hazırlansın, kullanıcıyı hatalı bilgi girişine yönlendiriyorsa sistem hatalı verilerle dolar. Web tasarımı gibi alanlarla birlikte çalışmanın gerekçesi budur. Kullanıcıların alışkanlıklarına ve kurumun işleyişine uymayan bir uygulama da başarısızlık riski taşır; bu, sistem analizindeki kullanılabilirlik fizibilitesiyle ilgilidir.

**Veri:** Verinin doğru olmaması, tutarsız olması ya da iş amaçlarına uygun biçimde düzenlenmemiş olması veri girişinde ve kullanımında sorun yaratır.

**Maliyet:** Çok iyi tasarlanmış ve kullanımı kolay bir sistem bile maliyeti çok yüksekse kullanıcı tarafından tereddütle karşılanır.

**İşlemler:** Bilgisayar işlemlerinde kesinti olmaması, güvenliğin sağlanması ve yanıt süresinde gecikme olmaması gerekir; sistem bütün kalite özelliklerine uygun çalışmalıdır.

### 8.2 Uygulamaya koyma ve değişim ajanı

Slayttaki tanımlar şunlardır (ekrandan, 01:55:00):

- **Uygulamaya koyma (implementation):** bir yeniliğin benimsenmesi, yönetilmesi ve rutinleşmesi için yürütülen bütün kurumsal faaliyetler. Hoca, yenilik bir bilgi sistemi ya da yeni bir yaklaşım olabilir; önemli olan kuruma uyumu, yönetime katkısı ve rutin işlerle birleşebilmesidir dedi.
- **Değişim ajanı (change agent):** değişim sürecinde katalizör rolü üstlenen kişi. Örneğin yeni bir bilgi sisteminin kullanıma alınması sırasında kurum çalışanlarıyla bilgi sistemi çalışanları arasında iletişimi kuran ve düzenlemeyi yapan görevli.

Kullanıcı katılımı ve etkisi açısından kullanıcıların öncelikleri ile işletme gereksinimleri sistemde kaynaştırılmalıdır; böylece kullanıcılar sistemi olumlu karşılar. Kullanıcı ile tasarımcı arasında iletişim boşluğu olmamalıdır.

### 8.3 Başarı ya da başarısızlık faktörleri

Slayttaki şemaya göre dört faktör uygulamanın sonucunu belirler; sonuç da tasarım, maliyet, işlemler ve veri alanlarında ortaya çıkar (ekrandan, 02:00:00):

```text
Kullanıcı katılımı ve etkisi        --\
Yönetim desteği                     ---\   UYGULAMA SONUCU
Karmaşıklık / risk düzeyi           ---/   (tasarım, maliyet,
Uygulama sürecinin yönetimi         --/     işlemler, veri)
```

Hoca, daha önce derse davet ettiği hizmet ve üretim sektörlerinden iki proje yöneticisinin de bu faktörlerden en önemlisinin yönetim desteği olduğunu söylediğini aktardı.

- **Yönetim desteği:** Sistemin kurulduğu departman çalışanlarının olumlu bakması ve katılıma özendirilmesi, yeterli fon ve kaynak ayrılması ve iş süreçlerindeki değişikliğe karşı çalışan direncinin önlenmesi için gereklidir.
- **Karmaşıklık ve risk düzeyi:** Büyük projeler daha büyük risk taşır. Proje yapısı, yani süreçlerin ve çıktıların iyi tanımlanması önemlidir. Proje ekibinde teknolojiyle ilgili deneyim eksikliği (uzmanlık boşluğu) riski artırır.
- **Uygulama sürecinin yönetimi:** Zayıf proje yönetimi beklenmeyen zaman kaymalarına, teknik tıkanmalara, beklenen faydaların yanlış belirlenmesine ve yanlış bütçe tanımlarına yol açar.

> **Hocanın vurgusu:** Proje yöneticisi de proje yönetimi de önemlidir; yönetim desteklediğinde proje daha başarılı olur.

### 8.4 Kötü yönetimin etkenleri

Slayttaki etkenler (ekrandan, 02:10:00):

- **Bilgisizlik ve iyimserlik:** önemsiz görünen hataları ya da başarısızlık tehlikesini göz ardı etmek, sürekli iyi sonuç alınacağını varsaymak.
- **Efsanevi adam-ay (the mythical man-month):** iş gücü eklemenin verimliliği düşürebildiği durum; adam-ay hesabının iyi yapılamaması hatalı projelere yol açar.
- **Geride kalma:** kötü haber yukarıya yavaş ulaşır.

Hoca ayrıca yeniden tasarım projelerinde ve kurumun tamamını yenileyen kurumsal uygulamalarda başarısızlık oranının yüksek olabildiğini, yetersiz değişim yönetiminin de buna katkıda bulunduğunu söyledi. Slaytlardaki bu oranların eski olduğunu, günümüzde sürüm yönetimine (release management), yani yeni sürüme geçiş stratejilerine daha fazla önem verildiği için oranların azaldığını belirtti.

## 9. Uygulamanın Yönetimi ve Küresel Sistemler

### 9.1 Küresel projeler

Pek çok proje uluslararası yürütülür. Bu projelerde iş süreçlerinde yerel farklılıklar, ülkeler arası veri akışı ve muhasebe mevzuatı farklılıkları daha fazla sorun yaratabilir. Uluslararası projeler standartlara ihtiyaç duyar; bu alanda çok ilerleme olsa da tamamlanacak noktalar vardır. Uluslararası ekip çalışması için proje yönetim yazılımları geliştirilerek kullanılmaya başlanmıştır.

### 9.2 Projeleri daha iyi yönetmek

Bilgi sistemi projelerini daha iyi yönetmek için geçiş de iyi yönetilmelidir. Yazılım geliştirme için nasıl planlama yapılıyorsa, geçiş için de veri düzenlemeleri ve veri aktarımı, tasarlanan uygulamanın tamamlanıp tamamlanmadığı ve testlerin bitirilmesi bir takvime oturtulmalıdır. Biçimsel planlama ve kontrol araçları (ör. Gantt şeması) projelerin başarıyla yönetilmesine yardım eder (ekrandan, 02:15:00). Hoca, bilinen Microsoft Project'in yanında çok sayıda proje yönetim aracı olduğunu ve bunların sürüm geçişlerine özel hale getirilebileceğini söyledi.

### 9.3 Kurumsal faktörler

Bir bilgi sisteminin planlanması ve hayata geçirilmesinde şu kurumsal faktörler önemlidir:

- Performansın izlenmesi ve standartların ortaya konması.
- İş tasarımının ve iş görevlendirmelerinin iyi yapılması.
- Çalışanların katılımının sağlanması.
- Ergonomi.
- Hem web üzerinde hem çalışma ortamında güvenlik (sağlık ve güvenlik).

Projelerdeki risklerin de iyi kontrol edilmesi gerekir.

### 9.4 Yerel, bölgesel ve küresel sistemler

Slayttaki iç içe halkalar şemasında iki yarı vardır (ekrandan, 02:20:00):

| Halka | Coğrafi iş kapsamı (sol yarı) | İş sistemleri kapsamı (sağ yarı) |
|---|---|---|
| İç | Küresel temel iş süreçleri | Küresel temel sistemler |
| Orta | Bölgesel iş süreçleri | Bölgesel koordineli sistemler |
| Dış | Yerel iş süreçleri | Yerel seçenekli sistemler |

<!-- BELİRSİZ: Hoca bu şemaya yalnız "yerel sistemler, global sistemler, bölgesel olarak farklılıklar gösteren sistemler" diye kısaca değindi; ayrıntılı anlatım altyazıda yok. -->

## Örnek Sorular

**Soru 1** (ekrandan, 00:35:00; hoca sözlü olarak 00:46:13'te okudu): Şirketimiz bilgi sistemlerinin işletme faydalarını nasıl ölçebilir? Bu işletme değerini ölçmek için hangi modeller kullanılmalıdır?

> **Çözüm (derste verildi):** Geleneksel sermaye bütçeleme modelleri (geri ödeme süresi, muhasebe getiri oranı, net bugünkü değer, maliyet-fayda oranı, kârlılık endeksi, iç getiri oranı) nakit giriş ve çıkışlarını ölçer. Bunların yanında portföy analizi, puanlama modelleri, gerçek opsiyon fiyatlama modelleri ve bilgi katma değer yaklaşımı kullanılır. Soyut faydalar dolaylı yoldan değerlendirilmelidir.

**Soru 2** (ekrandan, 00:35:00): Sistem projelerinin çoğu neden başarısız olur? Başarısızlığın temel nedenleri nelerdir?

> **Çözüm (derste verildi):** Sorunlar tasarım, veri, maliyet ve işlemler alanlarında ortaya çıkar. Sonucu dört faktör belirler: kullanıcı katılımı ve etkisi, yönetim desteği, karmaşıklık ve risk düzeyi, uygulama sürecinin yönetimi. Kötü yönetimin etkenleri bilgisizlik ve iyimserlik, efsanevi adam-ay ve geride kalmadır.

**Soru 3** (ekrandan, 00:35:00): Yeni bir sistemin çevresindeki kurumsal değişim, başarıyı sağlamak için nasıl yönetilmelidir?

> **Çözüm (derste verildi):** Yönetim desteği sağlanmalı, kullanıcıların öncelikleri ile iş gereksinimleri kaynaştırılmalı, kullanıcı-tasarımcı iletişim boşluğu kapatılmalı, bir değişim ajanı görevlendirilmeli, karmaşıklık ve risk dengede tutulmalı, geçiş ve sürüm yönetimi biçimsel planlama araçlarıyla bir takvime oturtulmalıdır.

**Soru 4** (derste sözlü, 00:32:23): Resmî yazışmanın EBYS'ye taşınmasının, adım sayısının azalması dışında başka faydaları nelerdir?

> **Çözüm (derste verildi):** Yazı karşı tarafa doğrudan ulaştığı için kaybolma ya da "almadım" denmesi ihtimali kalmaz; alan birimde ayrıca kayda işleme gerekmez; arşivleme sistem tarafından otomatik yapılır; süreç hızlanır.

**Soru 5** (ekrandan, 01:25:00 ve 01:30:00): Tedarik zinciri yönetim sistemi için ilk yatırım 11.467.350 \$, sonraki beş yılın her birinde harcama 1.510.000 \$, fayda 1. yılda 6.700.000 \$ ve 2-5. yıllarda 6.450.000 \$'dır. Geri ödeme süresini, ROI'yi (amortisman = ilk yatırım, ömür = 6 yıl), maliyet-fayda oranını, %5 ile NPV'yi, kârlılık endeksini ve IRR'yi bulun.

> **Çözüm (derste verildi):** Net nakit akışları 5.190.000 \$ ve 4 × 4.940.000 \$'dır. Geri ödeme süresi 2,5 yıl (ara değerlemeyle ≈ 2,27 yıl); ROI $= (32{.}500{.}000 - 19{.}017{.}350 - 11{.}467{.}350)/6/11{.}467{.}350 \approx \%2{,}93$; maliyet-fayda oranı $32{.}500{.}000/19{.}017{.}350 \approx 1{,}71$; NPV ≈ 10.158.360 \$; kârlılık endeksi ≈ 1,89; IRR ≈ %33. Ayrıntılı çözüm Bölüm 6.2'dedir.

## Dersin Toparlaması

Ders, kurumun bilgi sistemleriyle yeniden tasarımı konusunun tekrarıyla başladı: kurumsal analiz, kritik başarı faktörleri, otomasyondan paradigma kaymasına uzanan değişim spektrumu, etkin yeniden tasarım adımları ve paket yazılım seçiminde özelleştirme ile RFP. Üniversitenin resmî yazışma sürecinin elektronik belge yönetim sistemine taşınması, kâğıt üzerindeki kayıt, zimmet ve arşivleme adımlarının nasıl kalktığını gösteren somut bir yeniden tasarım örneği oldu.

İkinci yarıda bilgi sistemlerinin işletme değerinin nasıl ölçüleceği işlendi. Yönetim, kurum ve teknoloji döngüsü her uygulama alanına uygulanabilen bir çerçeve olarak verildi. Altı sermaye bütçeleme modeli bir tedarik zinciri vakasında birlikte hesaplandı; ardından portföy analizi ve puanlama modelleri gibi stratejik yöntemlere geçildi. Son bölümde başarısızlığın problem alanları (tasarım, veri, maliyet, işlemler), dört başarı faktörü (en önemlisi yönetim desteği), kötü yönetimin etkenleri, sürüm yönetimi ve küresel sistemlerin ek zorlukları ele alındı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
