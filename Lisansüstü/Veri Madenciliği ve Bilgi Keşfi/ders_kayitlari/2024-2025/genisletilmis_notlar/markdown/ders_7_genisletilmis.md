# Ders 7 Genişletilmiş Notu: Öğrenci Proje Sunumları: Veri Ön İşleme ve Makine Öğrenmesi Uygulamaları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Biçimi
- 2. IoT Ağlarında Derin Öğrenme ile Anomali Tespiti
- 3. NBA Final Maçlarının Sonucunu Tahmin Etme
- 4. Ön İşlemesiz Web Kullanım Madenciliği
- 5. Medikal Görüntülerde (BT ve MR) Ön İşleme
- 6. Yumurtalık Tümörü Verisinde Ön İşleme ve SMOTE
- 7. Sosyal Medya Verisiyle Travmatik Beyin Hasarı Analizi
- 8. Akıllı Telefon Sensörleriyle İnsan Aktivitesi Tanıma
- 9. Diyabet Hastalarında Yeniden Yatış Tahmini
- 10. Kredi Kartı Dolandırıcılığı: Dengesiz Veri ve Veri Sızıntısı
- 11. Düşük Dozlu BT ile Akciğer Kanseri Riski ve Cinsiyetin Etkisi
- 12. Tümör Verisinde Tekli ve Çoklu İmputasyon
- Örnek Sorular

## 1. Dersin Biçimi

Bu ders, bir önceki hafta başlayan dönem projesi sunumlarının devamıydı. Her öğrenci veri madenciliğiyle ilgili bir makale seçmişti. Sunumlarda önce makalenin problemini, veri setini ve yöntemini özetlediler, sonra makaledeki adımları kendi kodlarıyla (çoğunlukla Python'da) tekrarlayıp kendi sonuçlarını makaleninkilerle karşılaştırdılar. Her sunumun ardından hoca, yöntem seçimini ve deney kurgusunu sorgulayan sorular sordu. Bu soruların cevapları dersin en öğretici kısmıydı. Bu notta sunumlar dersteki sırasıyla ve teknik içerikleriyle anlatılıyor. Hocanın soruları her bölümün içinde "Soru/Cevap" biçiminde yer alıyor.

Sunumların ortak teması **veri ön işlemenin model başarısına etkisiydi**: eksik değerler, aykırı değerler, ölçekleme, kategorik verinin kodlanması, sınıf dengesizliği ve özellik seçimi.

## 2. IoT Ağlarında Derin Öğrenme ile Anomali Tespiti

### 2.1 Problem: IoT ağları ve saldırı tespit sistemleri

IoT (nesnelerin interneti), çok sayıda sensörün ve cihazın veri toplayıp birbiriyle paylaştığı geniş bir ağdır. Akıllı ev sistemleri, otomotiv ve endüstriyel otomasyon buna örnektir. Bu cihazların işlemcileri zayıftır, işletim sistemleri ya hiç yoktur ya da çok basittir. Cihaz sayısı da çok fazla olduğu için bu ağlar saldırılara karşı hassastır.

Saldırı tespit sistemi (IDS, Intrusion Detection System), uygulama katmanında (HTTP, MQTT) ya da fiziksel katmanda (ör. CAN) iletilen verideki normal olmayan davranışları tespit etmek için kurulur. IDS yalnız tespit eder. Saldırıyı engellemek için ayrıca bir güvenlik duvarı (firewall) gerekir. İki tür IDS vardır:

- **İmza tabanlı IDS:** Bilinen saldırıların imzaları bir veritabanında tutulur, aynı imzayla gelen saldırı tespit edilir. Yeni bir algoritmayla yapılan yeni bir saldırıyı yakalayamayabilir.
- **Anomali tabanlı IDS:** Normal davranış (gönderilmesi beklenen mesajlar) önceden tanımlanır, bunun dışındaki her şey anomali sayılır.

IoT ağlarında binlerce cihazdan gelen çok çeşitli veri olduğu için klasik IDS zorlanır. Bu yüzden makine öğrenmesi ön plana çıkar. ML tabanlı IDS'ler yeni ya da bilinmeyen saldırıları da yakalayabilir (ekrandan, 00:10:00). Sunan öğrenci, karar ağaçları ve SVM gibi yöntemlerin de kullanılabileceğini, ancak SVM'in sınıfları iç içe geçmiş büyük verilerde zorlanabileceğini belirtti.

### 2.2 Veri seti ve ön işleme

Referans makale dört farklı veri seti üzerinde çalışmıştı. Öğrenci bunlardan MQTT-IoT-IDS2020 veri setini kullandı. Veri setinde 5 sınıf vardı:

- **Normal:** normal MQTT veri aktarımı.
- **MQTT kaba kuvvet (brute force):** farklı kullanıcı adı ve şifre kombinasyonlarını sürekli deneyen saldırı.
- **Agresif tarama (scan_A):** hedef sistemi analiz etmek için nmap betiğiyle yapılan tarama.
- **UDP tarama (scan_sU):** ağdaki açık UDP portlarını tarar. Bağlantısız olduğu için TCP'ye göre daha zor analiz edilir (ekrandan, 00:20:00).
- **Sparta:** SSH bağlantısına kaba kuvvetle yetkisiz erişmeye çalışan saldırı.

Veri setinde yaklaşık 3,5 milyon örnek vardı ve sınıflar eşit dağılmıyordu. Her sınıfın verisi ayrı bir CSV dosyasından yüklendi. Bilgisayarın belleği yetmediği için her sınıftan 100.000, toplam 500.000 örnek seçildi (ekrandan, 00:15:00). Ön işleme adımları:

- Zaman damgası, kaynak IP ve hedef IP sütunları sayısal olmadıkları için atıldı.
- Min-max normalizasyonu ile veriler $[-1, 1]$ aralığına ölçeklendi (makaledeki gibi).
- Sınıf etiketleri sayısal biçime çevrildi (label encoding).
- Veri %80 eğitim, %10 doğrulama ve %10 test olmak üzere üçe bölündü.

### 2.3 Model: tek boyutlu CNN

Öğrenci 2B ve 3B CNN'leri de denedi ama en iyi sonucu 1B CNN verdi. Mimari, referans makaledeki yapıya sadık kalınarak kuruldu:

- 4 evrişim katmanı. Filtre sayıları her katmanda ikiye katlanıyor: 32, 64, 128, 256.
- Her katmanda ReLU aktivasyonu (negatif değerleri sıfırlar), ortalama havuzlama (average pooling) ve aşırı öğrenmeyi önlemek için dropout.
- Öğrenmeyi hızlandırmak için normalizasyon katmanı.
- Düzleştirme (flatten) katmanı, ardından tam bağlı katman.
- Çıkışta softmax. Öğrenci, sınıf sayısı 2 olsaydı sigmoid kullanılabileceğini, 5 sınıf olduğu için softmax seçtiğini açıkladı.

En fazla 100 epok planlandı. Erken durdurma (early stopping) uygulandı: kayıp 5 ardışık epok boyunca azalmayınca eğitim 47. epokta durdu. Test doğruluğu yaklaşık %85 çıktı.

### 2.4 Sonuçlar

Sınıf bazındaki sonuçlar:

- MQTT kaba kuvvet: neredeyse kusursuz. Modelin brute force dediği örneklerin neredeyse tamamı gerçekten brute force'tu, gerçek brute force örneklerinin %99,70'i yakalandı.
- Sparta (SSH kaba kuvvet): yine çok başarılı.
- Tarama saldırıları (ekrandan, 00:20:00):

| Sınıf | Precision | Recall |
|---|---|---|
| scan_A | 0,8254 | 0,7384 |
| scan_sU | 0,7700 | 0,7957 |

- Normal trafik: precision yaklaşık %68 (normal dediklerimizin %68'i gerçekten normal), recall yaklaşık %76 (gerçek normal mesajların %76'sı bulundu).

Referans makalede doğruluk %99 civarındaydı. Öğrenci farkın iki olası sebebini söyledi: makale 3,5 milyon örneğin tamamını kullanmış olabilir ve IP, protokol gibi atılan sütunlardan anlamlı bilgi çıkarmış olabilir. Zaman damgasından (saldırıların günün hangi saatinde yapıldığı) bile bilgi çıkarılabileceğini ekledi.

**Soru:** Modelin girdi parametre sayısı kaçtır?
**Cevap:** Makaledeki gibi 64 sayısal girdi kullanıldı.

**Soru:** Makaledeki sınıf dağılımı tablosunda bazı tarama sınıflarında 30 bin civarı örnek görünüyor. Her sınıftan 100 bin örneği nasıl buldun?
**Cevap:** Veri setinin güncel sürümünde her kategori için ayrı CSV dosyası var ve en az örnekli sınıfta bile yaklaşık 120 bin satır bulunuyor. Makaledeki tablo büyük olasılıkla eski sürüme ait.

**Soru:** Dışarıda bıraktığın öznitelikleri neye göre seçtin? Sadece kategorik oldukları için atmak doğru bir hareket mi?
**Cevap:** Sayısal olmadıkları için model hata veriyordu, zaman damgasının da sağlıklı bilgi vermeyeceği düşünüldü. Hoca, kategorik verinin one-hot encoding ile sayıya çevrilebileceğini hatırlattı. Öğrenci, protokol bilgisinin saldırıları ayırt etmede faydalı olabileceğini kabul etti.

> **Hocanın vurgusu:** Kategorik bir özniteliği sırf kategorik olduğu için atmak yerine one-hot encoding ile sayısal hale getirmek düşünülmelidir.

> **Ek bilgi (derste anlatılmadı):** One-hot encoding, $k$ farklı değer alan kategorik bir değişkeni $k$ tane 0/1 sütununa açar. Label encoding ise her kategoriye bir tam sayı verir. Bu, kategoriler arasında olmayan bir sıralama varmış gibi bir izlenim yaratabilir. IP adresi gibi çok fazla farklı değer alan sütunlarda one-hot encoding çok sayıda sütun üretir. Bu yüzden bu sütunlar genelde alt ağ gibi gruplara indirgenerek kodlanır.

## 3. NBA Final Maçlarının Sonucunu Tahmin Etme

### 3.1 Problem ve veri seti

İkinci sunumun makalesi, NBA finallerindeki maçların sonucunu maç istatistiklerinden tahmin ediyordu. NBA maçları 12'şer dakikalık 4 periyottan (toplam 48 dakika) oluşur, sahada her takımdan 5 oyuncu bulunur, uzatmalar 5'er dakikadır. Finaller "best of 7" biçimindedir: 4 maç kazanan şampiyon olur (ekrandan, 00:25:00).

Veri seti Kaggle'dan alındı: 1980-2018 finalleri, şampiyon ve finalist takımların maç başına toplam istatistikleri, 440 örnek ve 24 değişken (ekrandan, 00:35:00). Öğrenci, makalede 2017'ye kadar dendiğini ama aynı veri setinin 2018'i de kapsadığını fark etti. Değişkenler:

| Değişken | Açıklama | Değişken | Açıklama |
|---|---|---|---|
| Year | Yıl | FTA | Serbest atış denemesi |
| Team | Takım adı | FTP | Serbest atış yüzdesi |
| Win | Sonuç (1 = kazandı, 0 = kaybetti) | ORB | Hücum ribaundu |
| Home | İç saha (1 = evet, 0 = hayır) | DRB | Savunma ribaundu |
| Game | Maç numarası | TRB | Toplam ribaund |
| MP | Toplam dakika | AST | Asist |
| FG | Atılan basket | STL | Top çalma |
| FGA | Şut denemesi | BLK | Blok |
| FGP | İsabet yüzdesi | TOV | Top kaybı |
| TP | Üçlük | PF | Faul |
| TPA | Üçlük denemesi | PTS | Sayı |
| TPP | Üçlük yüzdesi | | |

Hedef değişken `Win`'dir. Problem bir sınıflandırma problemidir: sayı değil, takımın maçı kazanıp kazanmadığı tahmin edilir.

### 3.2 Ön işleme

- **Eksik değer:** Yalnız üçlük yüzdesi (TPP) sütununda 9 eksik değer vardı. Bu değer, isabetli üçlüklerin denenen üçlüklere oranı olduğu için diğer sütunlardan hesaplanarak dolduruldu.
- **Gürültülü veri:** Toplam oyun dakikası (MP) 5 oyuncunun dakikalarının toplamıdır ve uzatmasız bir maçta $5 \times 48 = 240$ olmalıdır. Uzatmaya giden maçlarda her uzatma için 25 dakika eklenir. Bir kayıtta 40 yazıldığı görüldü ve 240 olarak düzeltildi.
- **Yeni değişkenler:** Takım adı yerine takımın daha önce kaç maç kazandığını gösteren yeni bir sütun oluşturuldu ve takım adı sütunu atıldı. Bu adım makalede yoktu. MP değişkeni de makaledeki gibi ölçeklenmek yerine "uzatma sayısı" değişkenine çevrildi: 240 dakika ise 0, değilse uzatma sayısı. Veride uzatmaya giden 4 maç vardı (biri bir kez, üçü iki kez).
- **Ölçekleme:** Çok fazla aykırı değer yoktu, yine de yıl dışındaki değişkenler Z-skor ile ölçeklendi. Yıl değişkeni min-max ile $[0, 1]$ aralığına getirildi.
- **Ayrıklaştırma:** Makaledeki gibi sayısal sütunlar eşit genişlikli 5 aralığa bölündü (equal width discretization).

### 3.3 Özellik seçimi ve modeller

Makale, veriyi doğrudan modele vermek yerine farklı özellik seçim yöntemleriyle farklı veri setleri üretip her birini modellerle test etmişti. Makalede RIPPER kural öğrenme algoritması kullanılmıştı. Öğrenci Python'da bunu destekleyen bir kütüphane bulamadığı için yerine karar ağacı kullandı. Diğer modeller lojistik regresyon, SVM ve MLP idi. Veri 2010 öncesi eğitim, sonrası test olacak şekilde bölündü (yaklaşık %80-%20). Makalenin en iyi sonucu MLP ile yaklaşık %83'tü. Öğrencinin sonuçları bazı veri setlerinde makaleninkine en fazla 0,03 fark kadar yaklaştı. F1 skoruna göre en iyi sonuç, korelasyonla seçilen özellik setinde MLP ile (%84 civarı) alındı.

**Soru:** Burada bir maçta iki takım var ve ikisini ayrı ayrı veriyorsun. Üçlük denemesi, üçlük yüzdesi gibi değerler o maçın içindeki istatistikler mi, yoksa önceki maçlara mı ait?
**Cevap:** Oynanan maçın içindeki istatistiklerdir.

## 4. Ön İşlemesiz Web Kullanım Madenciliği

### 4.1 Makalenin önerisi

Üçüncü sunumun makalesi, web kullanım madenciliğinde zaman alıcı ön işleme adımını tamamen atlayıp ham veriyi doğrudan analiz edilebilir biçimde toplayan bir yöntem öneriyordu. Makalenin verisi Sakarya Üniversitesi kampüs otomasyon sisteminden (CAWIS) alınmıştı: 22.104 oturum, 161.672 sayfa görüntüleme. Kullanıcı davranışı, ziyaretçi türleri, cihazlar, tarayıcılar, IP adresleri, ülkeler, arama motorları ve anahtar kelimeleri içeriyordu (ekrandan, 00:40:00). Makalede en çok sayfa görüntüleyen 20 kullanıcı, ziyaretçilerin 5 gruba ayrılması, kullanıcı türü ve cinsiyete göre analizler ile cihaz ve tarayıcı analizleri vardı.

### 4.2 Öğrencinin analizi

Öğrenci, bir web sitesine yapılan erişimleri içeren `access.log` dosyasını (HTTP istekleri, IP adresleri, istek zamanları, yanıt kodları, cihaz bilgileri) ve IP adresinden host adı çözümlemesi içeren ikinci bir dosyayı birleştirdi. Coğrafi konum ve kullanıcı ajanı bilgisi eksik olduğu için iki veri seti birleştirildi. Yapılan analizler:

- Erişim zamanlarının dağılımı: trafik belirli saatlerde yoğunlaşıyor, hafta içi erişim daha fazla.
- Ülke bazlı erişim analizi.
- HTTP yanıt kodlarının dağılımı, özellikle 404 ve 500 gibi hata kodları.
- Kullanıcı ajanı verisiyle bot trafiği tespiti. Bot davranışı gerçek kullanıcıdan farklıdır.
- Tekrarlanan IP adreslerinden gelen yoğun (şüpheli) trafiğin tespiti.

Sonuçta her iki çalışmada da trafik yoğunluğu, yanıt kodları, ülke bazlı erişim, zaman serisi, bot tespiti ve anormal trafik analizi yer aldı. Eksik coğrafi veri ve gizlenmiş kullanıcı ajanları bazı sonuçları sınırladı (ekrandan, 00:45:00).

**Soru:** Bu sadece bir analiz mi? Hiç makine öğrenmesi yöntemi kullanmadınız mı?
**Cevap:** Hayır, makale de model kullanmamıştı. Yalnız ön işlemeyi atlayarak analiz ve görselleştirme yapıldı.

> **Hocanın vurgusu:** Yalnız veri analiziyle kalan, hiçbir veri madenciliği ya da makine öğrenmesi yöntemi denemeyen bir çalışma dersin amacına tam uymaz.

## 5. Medikal Görüntülerde (BT ve MR) Ön İşleme

### 5.1 Motivasyon

Dördüncü sunumun makalesi, prostat segmentasyonu ve sınıflandırması için medikal görüntülerde ön işleme adımlarını inceliyordu. Ön işleme genel olarak veri kalitesini artırmak, gürültü ve aykırı değerleri gidermek ve böylece modelin başarısını artırmak, modeli basitleştirip daha yorumlanabilir hale getirmek için yapılır. Medikal görüntüde amaç aynıdır, fark gürültü kaynaklarındadır. Görüntü kalitesini iyileştirme (gürültü azaltma, kontrast artırma) ve segmentasyon (dokuları, organları ya da lezyonları ayırma) temel hedeflerdir (ekrandan, 00:50:00). Çalışmada PI-CAI ve ProstateX veri setleri kullanılmıştı.

Makalede BT için 5, MR için 4 olmak üzere toplam 9 ön işleme adımı anlatılıyordu. İkisi de medikal görüntü olduğu halde farklı işlenmelerinin sebebi gürültü kaynaklarının farklı olmasıdır. Gürültü fiziksel, elektronik ya da yöntem kaynaklı olabilir. Çekim uzun sürdüğü için hasta hareket edebilir, nefes alıp verme ve kalp ritmi de gürültüye yol açar. Bir gürültüyü temizlemek için kullanılan algoritma da başka türde bir bozulma yaratabilir.

### 5.2 BT ön işleme adımları

- **Gürültü giderme:** Normal görüntüdeki gürültüye benzer, kaynak kamera yerine tomografi cihazıdır. Makalede uzaysal ve frekans tabanlı yöntemlerden bahsediliyordu.
- **İnterpolasyon:** Çözünürlüğü artırmak ya da BT'yi MR ile birlikte kullanmak için çözünürlükleri eşlemek gerekir. Çözünürlük artırılırken aradaki piksellerin doldurulması gerekir. Kötü yapılmış bir interpolasyon, orada olmaması gereken piksel değerleri koyarak segmentasyon ve sınıflandırmayı bozabilir, bir nesnenin tespitini neredeyse imkansız hale getirebilir. Makalede kübik spline ve B-spline yöntemleri geçiyordu.
- **Kayıt/hizalama (registration):** İnsanların vücut oranları ve anatomileri farklıdır. Görüntüleri bir standarda hizalamak hem model hem radyolog için faydalıdır. Makaleye göre derin öğrenme modelleri bu adımı atlayabilir, ama adım yine de faydalı olabilir. Sonuçlarda bu adımın tek başına etkisi gösterilmemişti.
- **Pencereleme (windowing):** Görüntü işlemedeki kırpma (clipping) işlemine çok benzer. BT değerleri Hounsfield birimi (HU) ile ifade edilir ve her dokunun bilinen bir yoğunluk aralığı vardır. Çalışılan dokunun aralığına kırpma yapılırsa doku lokalize edilir. Ancak diğer dokularda istenmeyen ciddi gürültü oluşabilir. Bu yüzden riskli bir yöntemdir. Makaledeki aralıklar "merkez ± genişlik/2" biçimindeydi (ekrandan, 00:55:00):

| Bölge | Organ | Yoğunluk aralığı (HU) |
|---|---|---|
| Baş ve boyun | Beyin | $40 \pm 80/2$ |
| Baş ve boyun | Subdural | $75 \pm 430/2$ |
| Baş ve boyun | İnme | $36 \pm 24/2$ |
| Baş ve boyun | Temporal kemik | $600 \pm 280/2$ |
| Baş ve boyun | Yumuşak doku | $375 \pm 40/2$ |
| Göğüs | Akciğer | $-600 \pm 1500/2$ |
| Göğüs | Mediasten | $50 \pm 350/2$ |
| Karın | Yumuşak doku | $50 \pm 400/2$ |
| Karın | Karaciğer | $30 \pm 150/2$ |
| Omurga | Yumuşak doku | $50 \pm 250/2$ |
| Omurga | Kemik | $400 \pm 1800/2$ |

- **Normalizasyon:** Piksel değerleri belirli bir aralığa sıkıştırılır: 8 bit için $[0, 255]$, model için $[0, 1]$ ya da $[-1, 1]$. Görüntüler farklı hastanelerden ve farklı cihazlardan geldiği için bu standartlaştırma model başarısını doğrudan etkiler. Hastane düzeyinde min-max normalizasyonu önerilmişti.

### 5.3 MR ön işleme adımları

- **Gürültü giderme:** BT'den farkı yalnız kaynağındadır. Gauss ve Rician filtreleme kullanılır.
- **Bias field düzeltmesi:** MR'da aynı doku görüntünün farklı yerlerinde farklı parlaklıkta görünebilir. Piksel yoğunluğundaki bu tutarsızlık insan ve özellikle derin öğrenme modeli için büyük bir problemdir. Makaledeki şekilde düzeltilmemiş görüntü, düzeltilmiş görüntü ve ikisinin mutlak farkı (ısı haritası olarak) gösterilmişti.
- **Kayıt/hizalama:** MR çekimi BT'den yavaş olduğu için hasta daha çok hareket eder. Bu yüzden kesitlerin hizalanması MR'da daha kritiktir. BT ve MR görüntüleri füzyonla birlikte verilecekse de hizalama gerekir.
- **Standartlaştırma:** Görüntü yoğunluk histogramları belirli bir protokol ya da bölge için standart bir aralığa eşlenir. Makalede bunun için bir histogram eşleme yöntemi kullanılmıştı.

<!-- BELİRSİZ: Altyazıda MR standartlaştırma yönteminin adı "Newl yöntemi" diye geçiyor. Büyük olasılıkla Nyúl histogram standartlaştırması kastediliyor; karede doğrulanmadı. -->

### 5.4 Sonuçlar

Prostat segmentasyonu örneğinde ön işlemeli ve ön işlemesiz tahminler yan yana gösterilmişti. Ön işlemesiz tahmin daha yumuşak ve geniş bir bölge veriyordu. Sunan öğrenciye göre ortalama mutlak hata ön işlemeyle %4,3, ön işlemesiz %28,4 idi. Makalenin genel sonuç tablosu (ekrandan, 01:00:00):

| Görev | Görüntü | Ölçüt | Ön işlemeli (%) | Ön işlemesiz (%) |
|---|---|---|---|---|
| Sınıflandırma | MR | Doğruluk | 73,30 | 68,74 |
| Sınıflandırma | BT | Doğruluk | 82,28 | 77,72 |
| Segmentasyon | MR | Ortalama mutlak hata | 2,73 | 47,64 |
| Segmentasyon | MR | Dice | 98,64 | 81,74 |
| Segmentasyon | BT | Ortalama mutlak hata | 3,68 | 19,99 |
| Segmentasyon | BT | Dice | 98,25 | 95,25 |

Ortalama mutlak hatanın düşük, Dice skorunun yüksek olması iyidir. Ön işleme beklendiği gibi her görevde başarıyı artırdı, ama segmentasyondaki artış sınıflandırmadakinden çok daha büyüktü. Öğrencinin kendi yorumu (makalede yer almıyor): ön işleme adımlarının hepsi piksel manipülasyonudur. Segmentasyon her pikselin sınıfına karar verdiği için bundan, bütün görüntüye tek karar veren sınıflandırmaya göre çok daha fazla etkilenir.

Öğrenci kendi deneyini sonuçları iyi çıkmadığı için sunuma koymamıştı: bir modelin eğitimi yaklaşık iki gün sürüyordu ve model genelde görüntünün ortasını işaretleyen bir segmentasyon üretiyordu. Hoca, sonuçlar kötü olsa bile koymanın daha iyi olacağını söyledi ve segmentasyonu iyileştirmek için ön işleme yerine son işleme (post-processing) eklemenin denenebileceğini önerdi.

## 6. Yumurtalık Tümörü Verisinde Ön İşleme ve SMOTE

### 6.1 Makale

Beşinci sunumun makalesi (2024), veri madenciliği ön işleme teknikleriyle yumurtalık tümörü veri setinin analizini iyileştirmeyi amaçlıyordu. Veri seti gizliydi: 2017-2022 arasında adneksiyal kitle tedavisi gören yaklaşık 40 bin hasta ve 52 özellik. Veritabanında her hasta için benzersiz bir kayıt tutan bir ana tablo ile tıbbi komplikasyonlar, tarama sonuçları ve tarama anormalliklerini içeren yan tablolar vardı. Ön işleme adımları:

- **Eksik değerler:** Önce tek bir tahmin yöntemiyle (tekli imputasyon, ör. medyan) doldurma yapıldı ve %68 doğruluk alındı. Sonra çoklu imputasyonla %82 doğruluğa ulaşıldı.
- **Gürültü/aykırı değer:** DBSCAN ile veri 4 kümeye ayrıldı (biri iyi huylu, üçü kötü huylu). Kümelere girmeyen 27 nokta aykırı değer olarak işaretlendi.
- **Ölçekleme:** Değişkenlerin değer aralıkları çok farklı olduğu için hepsi min-max ile $[0, 1]$ aralığına getirildi.
- **Boyut indirgeme:** PCA ile 52 özellik 12 bileşene indirildi. 12 bileşenin açıkladığı varyans yüksek olduğu için bilgi kaybının az olduğu söylendi.

Ön işleme sonrası doğruluk ortalama %72'den %83'e, yani yaklaşık 11 puan arttı. Diğer modellerde ve test performansında da benzer artışlar vardı.

### 6.2 Öğrencinin çalışması

Makalenin verisi paylaşılmadığı için öğrenci başka bir veri seti kullandı: 349 hasta, 50 özellik. Tümör belirteçleri ve menopoz durumu gibi özellikler önemli çıktı. Veri zaten dengeliydi (yaklaşık %49'a %51), eksik değer yoktu. Değerler $[0, 1]$ aralığına normalize edildi ve önem derecesine göre özellik seçimi yapıldı. Ardından SMOTE uygulandı (ekrandan, 01:20:00):

| Durum | İyi huylu (0) | Kötü huylu (1) |
|---|---|---|
| SMOTE öncesi | 172 | 177 |
| SMOTE sonrası | 284 | 284 |

En başarılı modeller gradient boosting ve XGBoost oldu: test setinde iyi huylu sınıfta 34 örneğin 31'i, kötü huylu sınıfta 36 örneğin 34'ü doğru tahmin edildi. Random Forest %92 civarında kaldı. Öğrenci, sentetik veri eklendiği için doğruluğun tek başına güvenilir olmadığını, bu yüzden F1 skorlarına da baktığını, ama sonuçların gerçek dünya verisinde ne kadar geçerli olacağından emin olmadığını söyledi.

**Soru:** Veri zaten dengeliyken SMOTE'u neden yaptın? SMOTE'lu ve SMOTE'suz iki ayrı karşılaştırman var mı?
**Cevap:** Daha iyi sonuç alınabileceği düşünülmüştü, ama sonradan gerek olmadığı fark edildi. Ayrı bir karşılaştırma yapılmadı.

**Soru:** Karışıklık matrisinde örnek sayısı neden bu kadar az? SMOTE ile 284'e çıkardın, test oranın nedir?
**Cevap:** Test %20 civarındaydı. Hoca, sayının SMOTE'tan önceki örnekler üzerinden %20'ye karşılık geldiğini fark etti. Öğrenci de SMOTE'un yalnız eğitim setine uygulanıp test setine uygulanmamasının daha doğru olduğunu düşündüğünü söyledi.

Python ile kontrol: $172 + 177 = 349$ ve $0{,}2 \times 349 \approx 70 = 34 + 36$. Yani test seti, SMOTE'tan önceki orijinal veriden ayrılmış.

> **Hocanın vurgusu:** Bir ön işleme adımının (ör. SMOTE) etkisini iddia etmek için o adımın uygulandığı ve uygulanmadığı durumların sonuçları ayrı ayrı karşılaştırılmalıdır. Eğitim/test oranları sunumda açıkça belirtilmelidir.

> **Ek bilgi (derste anlatılmadı):** SMOTE, azınlık sınıfındaki bir örnekle onun $k$ en yakın komşusundan biri arasındaki doğru parçası üzerinde rastgele bir nokta seçerek sentetik örnek üretir. Sınıflar zaten dengeliyse SMOTE'un faydası beklenmez. Çok sayıda sentetik örnek, modelin gerçek veride olmayan desenleri öğrenmesine yol açabilir.

## 7. Sosyal Medya Verisiyle Travmatik Beyin Hasarı Analizi

### 7.1 Problem

Altıncı sunumun makalesi, travmatik beyin hasarı (TBH) yaşayan kişilerin ihtiyaçlarını, endişelerini ve deneyimlerini sosyal medya verisiyle inceliyordu (ekrandan, 01:25:00). TBH, kafaya ya da vücuda dışarıdan gelen bir kuvvetle beynin zarar görmesidir. Sebepleri arasında düşmeler (%47), trafik kazaları (%14) ve kavgalar (%15) vardır. Etkileri fiziksel (baş ağrısı, baş dönmesi), zihinsel (hafıza kaybı, karar verme güçlüğü) ve duygusal (depresyon, anksiyete) olarak üç grupta toplanır. Bu alanda özelleşmiş kaynaklar sınırlı olduğu için insanlar Reddit gibi anonim platformlarda bilgi arar. Bu verinin madenciliği karşılanmayan ihtiyaçları ortaya çıkarabilir.

### 7.2 Veri ve ön işleme

Veri, Reddit'teki TBH alt forumundan (13 binden fazla takipçi) Pushshift API ile toplandı: 22 Mayıs 2013 - 31 Aralık 2021. İnme, beyin tümörü, anevrizma, Parkinson ve demans gibi TBH dışı nörolojik durumlarla ilgili gönderiler çıkarıldı, böylece 4.829 gönderiden 3.648'i kaldı. Gönderilerin %52,9'u kronik (bir aydan uzun süren), %8,2'si akut olarak etiketlendi. Şiddete göre %15,4'ü hafif, %15,3'ü orta şiddetli TBH idi. Gönderilerin %80'ini hasarı yaşayan kişiler, %14'ünü yakınları yazmıştı. Gönderi kimliği, başlık, içerik ve tarih de modellemede kullanıldı.

Metin ön işleme adımları (ekrandan, 01:30:00):

- Eksik ve hatalı değerlerin giderilmesi.
- Stopword (duraklama kelimesi) çıkarma. Özellikle duygu analizi için önemlidir.
- Bigram ve trigram modelleri: kelime gruplarının anlamlı birimler olarak ele alınması.
- spaCy ile lemmatization: kelimelerin köklerine indirgenmesi.

### 7.3 Duygu analizi ve konu modelleme

Duygu analizi VADER ile yapıldı. Puan $[-1, 1]$ aralığındadır. 0,05'in üzeri pozitif, $-0{,}05$'in altı negatif kabul edildi. Sonuç: %48 negatif, %42 pozitif, %8 nötr. Duygu puanı veri setine yeni bir öznitelik olarak eklendi. Kelime frekanslarına bakıldığında negatif gönderilerde "bad", "symptom", "headache" gibi kelimeler, pozitiflerde "experience", "life" gibi kelimeler öne çıktı. Bazı kelimeler iki grupta da farklı bağlamlarda geçiyordu.

<!-- BELİRSİZ: Altyazıda eşik "0.05'in üzeri pozitif, 0.05'in altı negatif" diye geçiyor. VADER'in yaygın kullanımında negatif eşik -0,05'tir; makaledeki değer karede doğrulanmadı. -->

Konu modelleme Latent Dirichlet Allocation (LDA) ile yapıldı. 2 ile 9 arasındaki konu sayıları UMass tutarlılık değeriyle karşılaştırıldı ve 3 seçildi. UMass değeri 3 ve 4 konu için eşitti. Öğrenci 4 konuyu da denedi, ama bu durumda yalnız en küçük grubun ikiye bölündüğünü gördü, bu yüzden 3 konu daha anlamlıydı. Konuların başlığı algoritmadan gelmez. En sık kelimelere bakılarak isim verilir: iyileşme, semptomlar ve tıbbi bakım.

Sonuçlar: kronik dönemdeki kişiler iyileşme sürecine daha çok uyum sağlamış ve deneyim paylaşırken, akut dönemdekiler semptomların belirsizliği ve tıbbi süreçlerle ilgili kaygılarını daha çok yansıtıyordu. İyileşme yalnız fiziksel sağlığı değil, üretkenliğe ve sosyal hayata dönüşü de içeriyordu. Teknik zorluklar: etiketleme (kronik/akut, kendisi/yakını, hafif/orta) çok zaman alıyor, verinin bir kısmı kullanılamıyor (4.800'den 3.600), etik ve gizlilik sorunları var.

**Soru:** Bir örnek uygulama yaptınız mı?
**Cevap:** Makaledeki analizler R'de yapılmıştı. Öğrenci bütün kodu Python'a çevirip yeniden çalıştırdı. Farklı bir topluluktan toplanan veriyle de duygu analizi ve konu modelleme denedi, ama sunuma koymadı. Etiketleme kodları paylaşılmadığı için o kısım tekrarlanmadı.

**Soru:** Kronik/akut etiketleri nasıl yapılmış?
**Cevap:** Etiketli veri paylaşılmıştı, ama etiketlemenin nasıl yapıldığı paylaşılmamıştı. Büyük olasılıkla bir uzman tarafından yapılmıştı.

## 8. Akıllı Telefon Sensörleriyle İnsan Aktivitesi Tanıma

### 8.1 Problem ve literatür

Yedinci sunumun makalesi, akıllı telefona dayalı insan aktivitesi tanıma (HAR) verisinin keşifsel analizi üzerineydi. HAR, giyilebilir cihaz ve telefon sensörlerinden gelen veriyle fiziksel aktiviteleri tanır ve sınıflandırır. Sağlık, akıllı ev, ulaşım, lojistik, tüketici davranışı, eğitim ve güvenlik alanlarında kullanılır. Makalede geçen literatür örnekleri:

- Android telefonlardan ivmeölçer verisi toplanıp istatistiksel özelliklerle sinir ağıyla gerçek zamanlı sınıflandırma.
- İvmeölçer, jiroskop ve manyetometre verilerinin füzyonuyla daha güvenilir sonuçlar.
- Zaman desenleri üzerinde derin öğrenme ve evrişimli sinir ağları.

HAR'ın zorlukları: karmaşık aktivitelerde düşük doğruluk, doğruluğu artırmak için gereken karmaşık modellerin yüksek hesaplama maliyeti, farklı cihaz ve koşullarda sensör verisinin heterojen olması (veri füzyonunda uyumsuzluk), bireysel hareket farklılıkları ve gerçek zamanlı işlemenin enerji tüketimi.

### 8.2 Veri seti ve keşifsel analiz

Makaledeki veri seti paylaşılmıştı: University of California'nın HAR veri seti, 30 katılımcı, 6 aktivite (ayakta durma, oturma, uzanma, yürüme, merdiven inme, merdiven çıkma), ivmeölçer ve jiroskop. Yapılan analizler:

- Her katılımcının her aktiviteden verdiği veri miktarı: bazı katılımcıların dağılımı çok farklıydı, aktiviteler arasında da tam eşit bir dağılım yoktu.
- İvme büyüklüğü ortalamasının kutu grafiği: hareketsiz aktivitelerde değerler dar bir aralıkta ve negatife yakın, hareketli aktivitelerde daha geniş ve daha pozitif.
- X ekseni ile yerçekimi arasındaki açının kutu grafiği: uzanma aktivitesi diğerlerinden açıkça ayrılıyor (ortanca yaklaşık 0,5, diğerlerinde yaklaşık $-0{,}75$) (ekrandan, 01:45:00).
- t-SNE ile 2 boyuta indirgeme, perplexity 5, 10, 20 ve 50. Benzer örnekler yakına, farklı örnekler uzağa yerleşir. Perplexity arttıkça kümeler daha ayrık görünür. Hareketsiz aktiviteler kompakt kümeler oluştururken hareketli aktiviteler daha dağınıktır.

### 8.3 Sınıflandırma

Makaledeki eğitim/test ayrımı aynen kullanıldı. Karışıklık matrisinde makaleyle bazı farklar çıktı. Makalede en iyi model doğrusal SVC'ydi (%96,66), öğrenci de aynı doğruluğu buldu ve en iyi parametreleri raporladı.

**Soru:** Ne kadar eğitim, ne kadar test kullandın?
**Cevap:** Veri setinde eğitim ve test ayrımı hazır geliyordu, aynısı kullanıldı.

**Soru:** En iyi yöntem dediğin "linear SVC"nin açık hali nedir?
**Cevap:** Öğrenci tam açılımını hatırlayamadı. Hoca, bunun SVM ailesinden olduğunu ve SVM'in zaten sınıflandırma yaptığını, burada regresyon değil sınıflandırma yapıldığını belirtti.

## 9. Diyabet Hastalarında Yeniden Yatış Tahmini

### 9.1 Problem

Sekizinci sunumun makalesi (2024), diyabet hastalarının taburcu olduktan sonraki 30 gün içinde yeniden hastaneye yatma olasılığını tahmin ediyordu. Diyabetli hasta sayısının 2030'a kadar yaklaşık 643 milyona, 2045'e kadar 783 milyona ulaşması bekleniyor. Erken yeniden yatışlar maliyeti ve ölüm riskini artırır, hastane kaynaklarını tüketir. Bunların erken tahmini yüksek riskli hastalara daha çok dikkat edilmesini sağlar.

Metodoloji (ekrandan, 01:55:00): 10 katlı çapraz doğrulama ile eğitim ve test verisi ayrılır (%90 / %10). Eğitim verisine veri temizleme, dengeli örnekleme, eksik değer doldurma ve ki-kare analiziyle özellik seçimi/sıralaması uygulanır. Modeller: Random Forest, sinir ağı, SVM ve hiperparametreleri genetik algoritmayla ayarlanan GA-SVM. Değerlendirme ölçütleri: doğruluk, recall, precision ve F-ölçüsü.

### 9.2 Veri ve ön işleme

Veri seti UCI'dan alındı: 1999-2008 arasında 130 ABD hastanesinde diyabet tanısı konmuş hastaların 101.766 kaydı, 49 değişken ve bir sınıf değişkeni. Değişkenler arasında hasta numarası, ırk, cinsiyet, yaş, yatış tipi, hastanede kalış süresi, tanılar ve kullanılan ilaçlar vardı.

- **Sınıf düzenleme:** Sınıf değişkeninde 3 değer vardı: 30 günden sonra yeniden yatış, 30 gün içinde yeniden yatış ve yeniden yatış yok. Dağılım dengesizdi (30 gün içi yaklaşık 11 bin, yatış yok yaklaşık 54 bin). "30 günden sonra" sınıfı incelenmeyeceği için atıldı ve problem ikili hale geldi.
- **Örnekleme:** Her iki sınıftan rastgele 2.500 örnek, toplam 5.000 örnek alındı.
- **Eksik değer:** Eksik değerler "?" ile gösterilmişti. Öğrenci bunları eksik değer (NaN) olarak işaretledi. Irk değişkenindeki eksikler mod ile dolduruldu. Çok eksik olan ağırlık ve tıbbi uzmanlık sütunları silindi.
- **Özellik seçimi:** İlaç değişkenlerinden yalnız insülin tutuldu. Hasta numarası gibi her satırda farklı (ayırt ediciliği olmayan) sütunlar silindi. Üç tanı değişkeninden yalnız birincisi tutuldu. Kan şekeri ve A1C sonuç sütunlarında 5.000 örneğin 4.000'den fazlası boştu, ama makale bu sütunlara hiçbir işlem uygulamamıştı. Öğrenci de öyle bıraktı.
- **Normalizasyon ve kodlama:** 11 sayısal değişkene Z-skor normalizasyonu, nominal değişkenlere label encoding uygulandı.
- **Ek adım (makalede yok):** Birinci tanı değişkeni hem "V" ile başlayan kodlar hem sayısal değerler içerdiği için model hata verdi. Öğrenci V kodlarını bir grupta topladı, sayısal kodları 1-999 arasında aralıklara böldü ve 18 farklı değere kodladı.

**Soru:** Eksik değeri çok olan sütunlarda "silmek" derken örneği mi kastediyorsun? Hastayı silmek yerine özniteliği silebilirdin.
**Cevap:** Makale bu sütunları önemli bulduğu için silmemişti, öğrenci de silmedi. Mod ya da medyanla doldurmayı da denedi, başarı pek değişmedi. Hoca, özniteliği silmenin de bir alternatif olduğunu ve denenebileceğini söyledi.

> **Hocanın vurgusu:** Eksik değer çok olan bir sütunda iki seçenek vardır: örnekleri (satırları) silmek ya da özniteliği (sütunu) silmek. Bu ikisi karıştırılmamalı, özniteliği silmek de ayrıca denenmelidir.

### 9.3 Modeller ve sonuçlar

Her model normalizasyonlu ve normalizasyonsuz olarak denendi:

- **SVM:** $C = 1$, $\gamma = 0{,}1$. Normalizasyonsuz doğruluk öğrencide 0,592, makalede 0,58. Normalizasyonlu doğruluk öğrencide 0,648, makalede 0,70. F-ölçüsü makalede 0,70, öğrencide 0,64.
- **GA-SVM:** Genetik algoritmayla hiperparametre ayarı sonrası öğrencide 0,65, makalede 0,74. Makaleye göre GA, SVM'e göre %1,12'lik bir artış sağladı.
- **Sinir ağı:** Makalede 20 düğümlü giriş katmanı, 8 düğümlü gizli katman, 2 düğümlü çıkış katmanı, 200 eğitim döngüsü, momentum 0,01 ve öğrenme oranı 0,9 kullanılmıştı (ekrandan, 02:05:00). Normalizasyonsuz sonuçlar:

| | Doğruluk | Precision | Recall | F-ölçüsü |
|---|---|---|---|---|
| Öğrenci | 0,474 | 0,2247 | 0,474 | 0,3049 |
| Makale | 0,50 | 0,50 | 0,42 | 0,46 |

  Normalizasyonla öğrencinin doğruluğu 0,60'a (F-ölçüsü 0,54), makalenin doğruluğu 0,70'e (F-ölçüsü 0,68) çıktı.
- **Random Forest:** Gini indeksi, 150 ağaç, en fazla 12 derinlik. Öğrencide 0,65, makalede 0,74. Normalizasyon iki çalışmada da sonucu değiştirmedi.

Genel sonuç: normalizasyon SVM ve sinir ağında başarıyı artırdı, Random Forest'ı etkilemedi. En yüksek başarı iki çalışmada da Random Forest ile alındı. Öğrenci, makaleden düşük sonuç almasını farklı ön işleme adımlarına (tanı değişkeni, çok eksik sütunlar) ve makalenin RapidMiner, kendisinin Python kullanmasına bağladı.

> **Ders sonrası not:** Öğrencinin normalizasyonsuz sinir ağı sonucunda precision $0{,}2247 = 0{,}474^2$ ve F-ölçüsü $0{,}474 \cdot \dfrac{2 \cdot 0{,}474}{1 + 0{,}474} \approx 0{,}3049$'dur (python ile kontrol edildi). Ağırlıklı ortalamayla hesaplanan ölçütlerde bu ilişki, modelin bütün test örneklerine tek bir sınıf dediği durumda ortaya çıkar. Yani bu model büyük olasılıkla hiçbir şey öğrenmemiş ve her örneğe aynı sınıfı vermiştir. Normalizasyon sonrası iyileşme de bunu destekler.

> **Ek bilgi (derste anlatılmadı):** Momentum için genelde 0,9 gibi yüksek, öğrenme oranı için 0,01 gibi düşük değerler kullanılır. Slaytta momentum 0,01 ve öğrenme oranı 0,9 yazıyor. Bu değerler makaleden alınmış olabilir, ama büyük olasılıkla yer değiştirmiştir. Normalizasyonsuz verilerde yüksek öğrenme oranı eğitimi kolayca bozar.

## 10. Kredi Kartı Dolandırıcılığı: Dengesiz Veri ve Veri Sızıntısı

### 10.1 Problem ve veri

Dokuzuncu sunum, kredi kartı dolandırıcılığının tespitini dengesiz veri problemi açısından ele aldı. E-ticaret ve bankacılığın yaygınlaşmasıyla dolandırıcılık miktarı hızla artıyor. Veri seti, 2013'te Avrupalı kart sahiplerinin gerçek işlemlerinden oluşuyordu. Kişisel bilgiler görünmesin diye 28 değişkene PCA uygulanarak veri maskelenmişti. Yaklaşık 284 bin işlemin yalnızca birkaç yüzü dolandırıcılıktı.

### 10.2 Makaledeki hata: veri sızıntısı

Makalede iki teknik vardı: azınlık sınıfını çoğaltmak için ADASYN ile aşırı örnekleme, özellik azaltmak için çapraz doğrulamalı yinelemeli özellik eleme (RFECV). Makalenin akış diyagramında ADASYN önce bütün veriye uygulanmış, veri sonra eğitim ve test diye bölünmüştü. Bu bir **veri sızıntısıdır (data leakage)**: sentetik örnekler ve onların türetildiği gerçek örnekler hem eğitime hem teste düşer. Bu yüzden makaledeki 7 modelin çoğu %99,97, %99,94 gibi doğruluklar veriyordu. Böyle dengesiz bir problemde doğruluk değil, azınlık sınıfının F1 skoru izlenmelidir.

Öğrenci önce makalenin kurgusunu tekrarladı: bütün veriye aşırı örnekleme, sonra bölme. Neredeyse bütün ölçütler 1,00 çıktı. Karışıklık matrisi (ekrandan, 02:25:00):

| | Tahmin 0 | Tahmin 1 |
|---|---|---|
| Gerçek 0 | 56.836 | 28 |
| Gerçek 1 | 0 | 22.758 |

### 10.3 Doğru kurgu

Öğrenci daha sonra aşırı örneklemeyi yalnız eğitim setine uygulayıp test setini ayrı tuttu ve 6 model denedi. En iyi iki model LightGBM ve XGBoost oldu:

- **Hiçbir işlem yapmadan:** Azınlık sınıfı F1 skoru LightGBM'de 85, XGBoost'ta 86.
- **Yalnız eğitim setine ADASYN:** 2-3 puanlık artış (87-88).
- **Rastgele alt örnekleme:** Çok dengesiz veride azınlık sınıfını birkaç yüzden 280 bine çıkarmak sağlıklı değildir. Bu yüzden önce normal sınıftan rastgele 5.000 örnek alınıp azınlık sınıfı hafifçe çoğaltıldı. Ayrıca yalnız alt örnekleme 500'e 500, 500'e 1.000, 500'e 2.000 gibi oranlarla denendi. 1.000 normal örnekle azınlık sınıfı F1 skoru %93-94'e çıktı.

**Soru:** Bunları kendin denedin, değil mi?
**Cevap:** Evet, makalenin sonuçlarından sonraki bütün deneyler öğrencinin kendisine ait.

> **Hocanın vurgusu:** Hoca bu çalışmayı özellikle övdü: yayındaki bir eksikliği görmek, doğru kurguyla tekrarlamak ve makalenin yalnız aşırı örnekleme denediği yerde alt örneklemeyi de denemek çok değerlidir.

> **Ek bilgi (derste anlatılmadı):** Doğru sıra şudur: önce eğitim/test (ya da çapraz doğrulama katları) ayrılır, sonra örnekleme, ölçekleme ve özellik seçimi gibi veriden öğrenilen bütün adımlar yalnız eğitim verisine uygulanır. Test verisi gerçek dağılımıyla bırakılır. scikit-learn/imbalanced-learn'deki `Pipeline` yapısı bu sırayı çapraz doğrulama içinde de korur.

## 11. Düşük Dozlu BT ile Akciğer Kanseri Riski ve Cinsiyetin Etkisi

### 11.1 Sybil modeli

Onuncu sunumun makalesi, düşük dozlu bilgisayarlı tomografi (LDCT) görüntülerinden akciğer kanseri riski tahmin edilirken cinsiyetin rolünü inceliyordu. Kullanılan model, MIT ve Massachusetts General Hospital araştırmacılarının geliştirdiği açık kaynaklı derin öğrenme modeli Sybil'dir. Sybil tek bir LDCT görüntüsünden sonraki 6 yılın her biri için akciğer kanseri olasılığını hesaplar. Model kişiselleştirilmiş tarama stratejilerini destekleyerek eksik ya da gereksiz tarama riskini azaltabilir. Ancak Sybil'in ilk eğitim kohortunun yaklaşık %60'ı erkekti. Bu durum, modelin kadınlardaki performansını etkileyebilir.

Model yapısı (ekrandan, 02:35:00):

- 3B CNN, LDCT'nin üç boyutlu hacmini analiz eder. Her tarama için en ince aksiyel seri seçilir. Ek klinik veri ya da radyolog anotasyonu gerekmez (anotasyonlar yalnız eğitimde kullanılır).
- Önceden eğitilmiş 3B ResNet-18 kodlayıcı özellikleri çıkarır.
- Özellikler iki koldan işlenir: MaxPool3D ile küresel özellikler, dikkat yönlendirmeli havuzlama (guided attention) ile dikkat özellikleri.
- Birleştirilen vektör bir hazard katmanından geçer ve 6 yıl için kümülatif risk veren 6 sayı üretilir.
- Aynı mimari 5 kez eğitilir, tahminlerin ortalaması alınarak bir topluluk (ensemble) model oluşturulur.

Sybil'in ilk eğitiminde 28.162 LDCT (%68) eğitim, 6.839 (%17) geliştirme, 6.282 (%15) test setindeydi. Bunların sırasıyla 1.444'ü (%5,1), 337'si (%4,9) ve 299'u (%4,8) pozitifti, yani sonraki 6 yıl içinde akciğer kanseri teşhisi konmuştu (oranlar python ile kontrol edildi).

### 11.2 İncelenen makale ve sonuçlar

Makalede 6.127 kişiye ait 10.573 LDCT taraması kullanılmıştı (2015-2021). Kanser teşhisinden sonraki taramalar, takip verisi eksik bireyler ve kesit kalınlığı 2,5 mm'den fazla olan taramalar çıkarıldı. Bireyler 50-80 yaş arasındaydı, kadın ve erkek sayıları dengeliydi, farklı etnik kökenler ve sigara içme alışkanlıkları vardı. Veri DICOM formatındaydı.

DICOM (Digital Imaging and Communications in Medicine), MR ve BT gibi cihazlardan alınan 2B ve 3B görüntülerin depolanması, görüntülenmesi ve analizi için geliştirilmiş bir formattır. JPEG gibi formatların aksine yüksek kaliteyi ve ayrıntıyı korur. Görüntünün yanında cihaz özelliklerini, kalibrasyon ayarlarını ve hastaya ait cinsiyet, yaş gibi bilgileri de içerir.

Makaledeki başarılar: 1. yılda kadınlarda %89, erkeklerde %88,7. 6. yılda kadınlarda %87,8, erkeklerde %78,7. Yani yeniden eğitilen model kadın verisinde daha başarılıydı. MIT'nin ilk çalışmasında ise doğruluk 1. yılda %92, 2. yılda %86, 6. yılda %75 idi ve 1. yılda erkeklerde %94, kadınlarda %88'di. Öğrenci, ilk çalışmada kadın örneklerinin az olmasının kadınlardaki başarıyı düşürmüş olabileceğini söyledi.

Makalenin verisi paylaşılmadığı için öğrenci Kaggle'dan benzer bir veri seti buldu: 80 kadın ve 104 erkek, toplam 184 kişi. Bu veride sonraki yıllarda gerçekten kanser olup olmadığına dair bir etiket olmadığı için sonuçlar doğrulanamadı. Modelin hesapladığı ortalama risk yüzdeleri:

| Yıl | 1 | 2 | 3 | 4 | 5 | 6 |
|---|---|---|---|---|---|---|
| Erkek | 4 | 19 | 36 | 47 | 56 | 86 |
| Kadın | 4 | 18 | 35 | 46 | 54 | 83 |

(ekrandan, 02:40:00)

**Soru:** Veri setinde her hastanın 5-6 yılın sonunda kanser olup olmadığına, hangi yılda kanser olduğuna dair bir bilgi var mı?
**Cevap:** Makalenin veri setinde var, 6 yıllık periyot bu yüzden alınmış. Bir hasta örneğin 2. yılda kanser olduysa sonraki taramaları veriden çıkarılmış. Öğrencinin kullandığı veri setinde ise takip bilgisi yok.

> **Hocanın vurgusu:** Bir risk tahmin modelinin doğrulanabilmesi için veri setinde gerçek sonucun (hangi yılda hastalık geliştiği) bulunması gerekir. Hoca ayrıca makalenin yazarlarından veriyi istemeyi önerdi.

<!-- BELİRSİZ: Altyazıda öğrencinin kendi sonuçları "6 yıl sonra %3 oranında erkeklerin %86" diye bozuk geçiyor; tablo karedeki grafikten alındı. -->

## 12. Tümör Verisinde Tekli ve Çoklu İmputasyon

### 12.1 Makale

Son sunumun makalesi (2024), yine yumurtalık tümörü verisinde ön işleme tekniklerinin model performansına etkisini inceliyordu. Sınıflar iyi huylu ve kötü huylu idi. Veri seti 40 bin örnek ve 52 özellikten oluşuyordu, ulusal bir kanser enstitüsünden izinle alınmıştı ve paylaşılmamıştı. Makalenin ön işleme akışı (ekrandan, 02:45:00):

- Eksik veriler önce tekli, sonra çoklu imputasyonla giderilir.
- Gürültülü veriler kümeleme (DBSCAN) ile tespit edilip veri setinden çıkarılır.
- Veriler min-max normalizasyonu ile ölçeklenir.
- Veriler tabakalı örneklemeyle indirgenir.
- Özellik seçimi ve çıkarımı: tek değişkenli seçim, özellik önemi, PCA, ısı haritalı korelasyon matrisi ve yinelemeli özellik eleme.

**Tekli imputasyon**, eksik değeri klasik olarak mod, medyan ya da ortalama ile doldurur. Hızlıdır, hızlı analiz gerektiğinde kullanılabilir. **Çoklu imputasyon**, verideki diğer değişkenleri kullanarak bir regresyon modeli kurar ve eksik değeri bu modelden tahmin eder. Daha hassas sonuç gerektiğinde tercih edilir. Öğrencinin gösterdiği örnekte bir değişkenin eksik değeri medyanla 87, çoklu imputasyonla 132 olarak dolduruldu.

PCA ile 52 özellik 12 boyuta indirildi ve makaleye göre bu 12 bileşen varyansın neredeyse tamamını açıklıyordu. Sınıf dağılımı makalede verilmemişti. Öğrenci, tabakalı örnekleme kullanıldığına göre verinin büyük olasılıkla biraz dengesiz olduğunu tahmin etti.

### 12.2 Öğrencinin çalışması

Öğrenci, erişebildiği 569 örnek ve 32 özellikli bir meme tümörü veri setini kullandı. Sınıflar yaklaşık %60-%40 dağılımındaydı. Hiç ön işleme yapılmadan SVM, lojistik regresyon ve karar ağacı sırasıyla %93, %93 ve %88 doğruluk verdi. Özellik seçimi yöntemleri uygulandıktan sonra SVM ve lojistik regresyonda doğruluk %3, karar ağacında %2 arttı. Makalenin tersine, öğrencinin verisinde çoklu imputasyon başarıyı yaklaşık %2 düşürdü. Öğrenci bunu veri boyutuna bağladı: makalede 40 bin örnek varken kendi verisinde yaklaşık 570 örnek vardı, bu yüzden regresyon modeli iyi kurulamamış olabilir.

**Soru:** ABD'deki ulusal kanser enstitüsünün sayfasında bu konuyla ilgili veri setleri paylaşılıyor. Oralara bakmayı düşündünüz mü?
**Cevap:** Bakıldı. Veri açık ama başvuru ve izin gerekiyor, bunun için zaman yoktu. Hoca, konu üzerinde devam edilecekse veriyi talep etmeyi önerdi.

## Örnek Sorular

Bu derste ekranda çözülen bir alıştırma yoktu. Aşağıdaki sorular, hocanın sunumlardan sonra sözlü olarak sorduğu yöntem sorularıdır.

**Soru 1** (derste sözlü, 00:22:08): Bir IoT saldırı veri setinde zaman damgası, kaynak IP ve hedef IP sütunlarını yalnızca sayısal olmadıkları için veri setinden atmak doğru bir hareket midir?

> **Çözüm:** Hoca, kategorik verinin one-hot encoding ile sayıya çevrilebileceğini söyledi. Bilgi taşıyan bir sütunu sırf kategorik diye atmak bilgi kaybıdır. Sunan öğrenci de protokol bilgisinin saldırıları ayırt etmede faydalı olabileceğini, zaman damgasından saldırıların yapıldığı saate dair bilgi çıkarılabileceğini kabul etti.

**Soru 2** (derste sözlü, 01:19:51 ve 01:20:12): Sınıfları zaten dengeli (172 ve 177) olan bir veri setine SMOTE uygulamak gerekli midir? SMOTE'un katkısını göstermek için ne yapılmalıdır?

> **Çözüm (derste verilmedi):** Sınıflar dengeliyse SMOTE'a gerek yoktur ve sentetik örnekler sonuçların gerçek veride geçerliliğini zayıflatabilir. Katkıyı göstermek için aynı model, aynı test setiyle SMOTE'lu ve SMOTE'suz olarak eğitilip sonuçlar karşılaştırılmalıdır. SMOTE yalnız eğitim setine uygulanmalıdır.

**Soru 3** (derste sözlü, 01:22:21): SMOTE ile her sınıf 284 örneğe çıkarıldığı halde test karışıklık matrisinde yalnızca $34 + 36 = 70$ örnek varsa test oranı nedir? Hangi veriden ayrılmıştır?

> **Çözüm:** Derste hoca, oranın SMOTE öncesindeki veriye göre %20 civarı olduğunu söyledi. Python ile kontrol: $70 / 349 \approx 0{,}20$, ama $70 / 568 \approx 0{,}12$. Yani test seti SMOTE uygulanmadan önceki 349 örnekten ayrılmıştır. Bu doğru bir kurgudur, ama sunumda oranın açıkça belirtilmesi gerekirdi.

**Soru 4** (derste sözlü, 01:48:01): "Linear SVC" yönteminin açık hali nedir?

> **Çözüm (derste tam verilmedi):** Linear SVC, doğrusal çekirdekli destek vektör sınıflandırıcısıdır (Linear Support Vector Classification). scikit-learn'deki `LinearSVC` sınıfı buna karşılık gelir. Hocanın belirttiği gibi bu, SVM ailesinin sınıflandırma için kullanılan biçimidir. Regresyon karşılığı SVR'dir.

**Soru 5** (derste sözlü, 01:59:36): Diyabet verisinde iki sütunun 5.000 örneğinden 4.000'den fazlası boşsa, eksik değer problemi için hangi seçenekler vardır?

> **Çözüm:** Hoca, örnekleri (hastaları) silmek yerine özniteliği (sütunu) silmenin de bir alternatif olduğunu söyledi. Diğer seçenekler, mod/medyan gibi tekli imputasyon ya da çoklu imputasyondur. Öğrenci mod/medyanla doldurmayı denemiş ve başarıda büyük bir değişiklik görmemişti.

**Soru 6** (derste sözlü, 02:40:31): Altı yıllık akciğer kanseri riski tahmin eden bir modelin bir veri setinde doğrulanabilmesi için veri setinde hangi bilgi bulunmalıdır?

> **Çözüm:** Her hastanın takip süresince kanser olup olmadığı ve olduysa hangi yılda teşhis konduğu bilgisi bulunmalıdır. Öğrencinin kullandığı veri setinde bu takip bilgisi olmadığı için model çıktıları doğrulanamadı.

**Soru 7** (derste sözlü, 00:33:29): NBA final verisinde farklı özellik setleri ve modellerle elde edilen sonuçlardan hangisi F1 skoruna göre en başarılıdır?

> **Çözüm:** Derste, korelasyonla seçilen özellik setinde MLP'nin yaklaşık %84 F1 skoruyla en başarılı olduğu söylendi.

## Dersin Toparlaması

Bu derste öğrenci sunumları üzerinden veri madenciliği sürecinin pratikte nasıl uygulandığı görüldü: IoT trafiğinde CNN ile saldırı tespiti, spor istatistiklerinden maç sonucu tahmini, web log analizi, medikal görüntü ön işleme, tümör verisinde imputasyon, PCA ve SMOTE, sosyal medya metinlerinde duygu analizi ve LDA ile konu modelleme, sensör verisinde t-SNE ile keşifsel analiz, diyabette yeniden yatış tahmini, kredi kartı dolandırıcılığında dengesiz veri ve LDCT ile kanser riski tahmini. Farklı alanlardaki bu çalışmaların hepsinde ön işleme adımlarının (eksik değer, aykırı değer, ölçekleme, kodlama, örnekleme, özellik seçimi) sonuçları belirgin biçimde değiştirdiği görüldü.

Hocanın sorularından çıkan genel dersler şunlardır: kategorik veri atılmak yerine kodlanmalıdır. Aşırı örnekleme yalnız eğitim verisine uygulanmalı ve etkisi uygulanmayan durumla karşılaştırılmalıdır. Eğitim/test oranları açıkça raporlanmalıdır. Eksik değerde örnek silmek ile öznitelik silmek ayrı seçeneklerdir. Doğrulanacak bir hedef etiketi olmayan veriyle model başarısı iddia edilemez. Kötü çıkan sonuçlar da raporlanmalıdır, çünkü yayınlardaki hatalar (veri sızıntısı gibi) ancak deneyleri doğru kurguyla tekrarlayarak ortaya çıkar.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
