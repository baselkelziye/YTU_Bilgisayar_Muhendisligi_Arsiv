# Ders 1 Çalışma Özeti: Veri Madenciliğine Giriş ve Veri Madenciliği Stratejileri

## Genel Konular

- Dersin konu akışı
  - Veri hazırlama (gürültü ve aykırı değer temizleme, eksik veri tamamlama, normalizasyon), veri indirgeme (öznitelik seçme ve öznitelik dönüştürme), karar ağaçları ve Naive Bayes ile sınıflama, sınıflayıcıların değerlendirilmesi, K-means ve hiyerarşik kümeleme, birliktelik kuralları ve öneri sistemleri dönem boyunca işlenecek konulardır.
  - Naive Bayes, Bayes teoremine dayanan ve her sınıfın olma olasılığını hesaplayan istatistiksel bir temel sınıflayıcı olarak tanıtıldı.
- Neden veri madenciliği?
  - İnternet, e-ticaret, bankacılık işlemleri, borsa, uzaktan algılama, biyoinformatik ve sosyal medya terabaytlardan petabaytlara uzanan veri üretir (ekrandan, 00:30:00).
  - Saklanıp kullanılmayan verinin anlamı yoktur; amaç veriden faydalı bilgi (knowledge) çıkarmaktır: "We are drowning in data, but starving for knowledge!"
  - Veri madenciliği, 1980'lerden itibaren yaygınlaşan veritabanı yönetim sistemlerinin veriyi yapısal biçimde saklamasıyla gelişti.
- Tanım ve diğer adlar
  - Veri madenciliği: büyük miktarda veriden ilginç (interesting) örüntü ya da bilginin çıkarılmasıdır. "İlginç", herkesin aklına gelen sıradan bilgi değil, verinin içinde gizli olan bilgi demektir.
  - Diğer adlar: Knowledge Discovery in Databases (KDD), Data Archaeology, Information Harvesting, Business Intelligence (iş zekası).
- Uygulama alanları (ekrandan, 00:40:00)
  - Pazar analizi ve yönetimi: hedef pazarlama, müşteri ilişkileri yönetimi (CRM), market sepeti analizi, çapraz satış, müşteri segmentasyonu.
  - Risk analizi ve yönetimi: tahmin (forecasting), müşteriyi elde tutma, sigortada risk hesabı, kalite kontrol, rekabet analizi.
  - Sahtecilik (fraud) tespiti ve olağan dışı örüntüler (aykırı değerler): kredi kartı, sağlık, oto sigortası, kara para aklama.
  - Diğer: metin madenciliği ve doğal dil işleme, Web madenciliği, akan veri madenciliği, biyoinformatik.
- Veri madenciliği stratejileri
  - Eğiticili öğrenme (supervised learning): sınıflama (classification), kestirim (estimation), öngörü (prediction).
  - Eğiticisiz kümeleme (unsupervised clustering).
  - Market sepeti analizi (market basket analysis).
- Üretim kuralları (production rules) ve kural ölçütleri
  - Kural doğruluğu (rule accuracy) ve kural kapsamı (rule coverage), kredi kartı promosyonu veri setiyle hesaplandı.
- Bilgi keşfi (KDD) süreci
  - Veri birleştirme, veri temizleme, veri ambarı, seçme, göreve uygun veri, veri madenciliği, değerlendirme ve gerektiğinde geri dönüş.

## Hocanın Özellikle Vurguladığı Kısımlar

- Veri madenciliği stratejileri dönem boyunca kavram ağacı gibi kullanılacak
  - Her yeni konunun bu ağaçta hangi başlık altında olduğu gösterilecek; bu yüzden not alınması istendi.
- Eğiticili ve eğiticisiz öğrenme farkı
  - Eğiticili öğrenmede alan uzmanının (domain expert) etiketlediği, "bilinen kökenli" (known origin) veri gerekir; eğiticisiz kümelemede önceden tanımlı sınıf yoktur.
  - Etiketli veri bulmak zor ve maliyetlidir: bir uzmanın örneğin her MR kesitinde bölgeleri tek tek elle işaretlemesi çok zaman alır.
- Sınıflama, kestirim ve öngörü farkı
  - Sınıflamada çıktı kategoriktir ve mevcut durum tahmin edilir; kestirimde çıktı sayısaldır (regresyon); öngörüde amaç geleceği tahmin etmektir ve çıktı kategorik ya da sayısal olabilir.
- İlginç ilişki (interesting relationship)
  - Market sepeti analizinde herkesin bildiği temel ürün ikilileri (ekmek-peynir gibi) çıkarılmadan ilginç ilişki bulunamaz.
- Veri hazırlama süreci en zor kısımdır
  - Veri temizleme ve ön işleme tüm emeğin yaklaşık %60'ını alabilir; ham veri önce anlamlı hale getirilmelidir.
- Algoritmanın matematiğini bilmek
  - Hazır araç kullanmak yerine algoritmanın arkasındaki matematiği bilen, hangi yöntemin nerede işe yarayacağını önceden kestirebilir; bu bilgisayar mühendisi için önemlidir.

## Kısa Tekrar Notları

- Veri madenciliği = büyük veriden gizli, ilginç ve faydalı bilgi çıkarmak (KDD).
- Eğiticili öğrenme iki adımdır: etiketli veriden model kur, modeli etiketi bilinmeyen yeni örneklere uygula.
- Veri setindeki her satır bir örnek (sample), her sütun bir öznitelik (feature) ve sınıf sütunu sınıf etiketidir (class label).
- Hastalık teşhisi karar ağacı: önce "boğaz bezleri şiş mi?" Evet ise boğaz enfeksiyonu; hayır ise "ateş var mı?" Evet ise soğuk algınlığı, hayır ise alerji (ekrandan, 00:50:00).
- Sınıflama: eğiticili, bağımlı değişken kategorik, sınıflar iyi tanımlı, mevcut durum.
- Kestirim: bağımlı değişken sayısal, mevcut durum, regresyon.
- Öngörü: gelecek tahmini, çıktı kategorik ya da sayısal (hava durumu, borsa endeksi, seçim, maç sonucu, vaka sayısı).
- Kümeleme: sınıf etiketi yok, benzer örnekler gruplanır (müşteri segmentasyonu).
- Aynı veri seti hem eğiticili hem eğiticisiz kullanılabilir; eğiticili kullanım için bir öznitelik çıktı, diğerleri girdi seçilir.
- Kural doğruluğu = kuralı sağlayanlar içinde hedef sınıftakilerin oranı (sınıflar arası ölçü).
- Kural kapsamı = hedef sınıftakilerin ne kadarının kuralla tarif edildiği (sınıf içi ölçü).
- Kadın ve 19-43 yaş kuralı: doğruluk %100, kapsam %66,67; erkek ve 40-50K gelir kuralı (hayır sınıfı): doğruluk %100, kapsam %50.
- Veri madenciliği; veritabanı, istatistik, örüntü tanıma, makine öğrenmesi, algoritma ve görselleştirme ile ilişkilidir.

## Detaylı Açıklamalar

- Eğiticili öğrenme örneği: hastalık teşhisi
  - Eğitim verisinde 10 hastanın beş soruya (boğazda yanma, ateş, boğaz bezlerinde şişme, burun tıkanıklığı, baş ağrısı) verdiği cevaplar ve bir kulak burun boğaz uzmanının koyduğu teşhis (boğaz enfeksiyonu, alerji, soğuk algınlığı) vardır. Teşhis sütunu sınıf etiketidir.
  - Karar ağacı algoritması beş sorudan yalnız ikisinin teşhis için yeterli olduğunu bulur: en ayırt edici öznitelik boğaz bezlerinde şişmedir, sonra ateş sorulur. Karar ağacında ara düğümler bir ya da birden fazla öznitelik üzerindeki testleri, yaprak düğümler kararları gösterir (ekrandan, 00:50:00).
  - Model, teşhisi bilinmeyen 11, 12 ve 13 numaralı hastalara uygulanır: 11 numarada bezler şiş olduğu için boğaz enfeksiyonu; 12 numarada bezler şiş değil, ateş var, bu yüzden soğuk algınlığı; 13 numarada bezler şiş değil, ateş yok, bu yüzden alerji.
  <!-- BELİRSİZ: Eğitim tablosunun hücre değerleri ve test hastalarının diğer cevapları karelerde görünmüyor. -->
  - 10 örnek yalnız gösterim içindir; gerçek uygulamada çok daha fazla örnek gerekir.
- Eğiticisiz kümeleme örneği: yatırımcı veri seti (ekrandan, 01:15:00)
  - Sütunlar: müşteri numarası, hesap türü (joint, custodial, individual), marjin hesabı, işlem yöntemi (online ya da broker), aylık işlem sayısı, cinsiyet, yaş aralığı, sevdiği hobi, yıllık gelir aralığı.
  - Sınıf etiketi yokken müşteriler örneğin üç kümeye ayrılabilir; her kümede benzer müşteriler toplanır ve kümelere sonradan "gold", "platinum" gibi adlar verilebilir.
  - Aynı veri eğiticili kullanılabilir: işlem yöntemi çıktı, diğer sütunlar girdi seçilirse hangi müşterilerin online, hangilerinin broker ile işlem yaptığı tahmin edilir. Bunun için alan uzmanı gerekmez.
- Market sepeti analizi
  - Birlikte sık satın alınan ürünler birliktelik kuralı (association rule) algoritmalarıyla bulunur (ekrandan, 01:30:00). Bilinen örnek: cuma akşamı markete giden erkeklerin bebek bezi ve birayı birlikte alması.
  - Bir market zinciri verisiyle yapılan çalışmada ilk sırada peynir-ekmek, ikinci sırada zeytin-ekmek çıktı; temel ürünler çıkarılmadan ilginç ilişki bulunamadı. Ürün kodlarında hiyerarşi (ürün, çeşit, marka, paket) olmadığı için veri önce elle düzenlenmek zorunda kalındı.
- Üretim kuralları ve kural ölçütleri (ekrandan, 01:40:00 ve 01:45:00)
  - Kredi kartı promosyonu veri setinde 15 kayıt vardır; çıktı değişkeni hayat sigortası promosyonudur (9 evet, 6 hayır).
  - Kural 1: IF Sex = Female & 19 <= Age <= 43 THEN Life Insurance Promotion = Yes. 7 kadından 6'sı 19-43 aralığındadır (55 yaşındaki dışarıda kalır, sınırlar dahildir); 6'sının da cevabı evettir. Doğruluk $6/6 = \%100$, kapsam $6/9 \approx \%66{,}67$.
  - Kural 2: IF Sex = Male & Income Range = 40-50K THEN Life Insurance Promotion = No. 8 erkekten 3'ünün geliri 40-50K'dır ve üçü de hayır demiştir. Doğruluk $3/3 = \%100$, kapsam $3/6 = \%50$.
  - Kurallar elle değil, karar ağacının dallarından üretilir; yaş gibi sayısal özniteliklerin kırılma noktalarını da ağaç belirler. Ağaç sığ tutulursa kurallar eğitim verisinde bile %100 doğru olmayabilir.
- Bilgi keşfi süreci
  - Farklı veritabanlarındaki veriler birleştirilir (data integration), temizlenir (gürültü, aykırı değer, eksik değer; eksik değerler silinebilir ya da ortalama, medyan ile doldurulabilir), normalize edilir ve veri ambarında (veri küpü) toplanır.
  - Seçme (selection) ile gereksiz öznitelikler atılır, göreve uygun (task-relevant) daha küçük veri elde edilir. Etiketli veride eğiticili, etiketsiz veride eğiticisiz yöntemler uygulanır.
  - Sonuç yeterli değilse sürecin herhangi bir aşamasına geri dönülür; birden fazla model kurulup karşılaştırılır.
  - Rollerin piramidi: veritabanı yöneticisi veriyi sağlar, veri analisti veriyi keşfeder ve algoritmaları uygular, iş analisti sonucun kurum için anlamlı olup olmadığına karar verir, sonuç son kullanıcıya ulaşır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
