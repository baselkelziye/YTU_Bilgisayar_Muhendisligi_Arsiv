# Ders 6 Genişletilmiş Notu: Öğrenci Makale Sunumları (3): Ağaç Tabanlı Modeller, Öznitelik Seçimi ve Stacking

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Biçimi
- 2. Tablosal Veride Anomali ve Saldırı Tespiti: Ağaçlar mı Derin Öğrenme mi?
- 3. Sahte Haber Tespiti: Öznitelik Çıkarma ve Sıralı Öznitelik Seçimi
- 4. Hasta Fenotiplemesi İçin İz Tabanlı Kümeleme ve Federe Öğrenme
- 5. Teknoloji Kabulü Makalesinin Eleştirisi ve Müşteri Kaybı Tahmini
- 6. Çalışan Ayrılığı Tahmini
- 7. Makine Öğrenmesiyle Kredi Riski Tahmini
- 8. Meta Özellik Temelli Algoritma Seçimi
- 9. Su Kalitesi Sınıflandırması ve Stacking
- 10. Örnek Sorular

## 1. Dersin Biçimi

Bu ders, öğrenci makale sunumlarının son haftasıydı. Sekiz sunum dinlendi. Her sunumda önce makalenin problemi ve yöntemi, sonra sunanın makaleyi yeniden üretme ya da genişletme denemesi anlatıldı. Her sunumdan sonra hoca sorular sordu ve kısa bir değerlendirme yaptı. Sunumlardan biri İngilizce yapıldı. Bu sunumun altyazısı büyük ölçüde bozuk olduğu için içeriği slaytlardan kuruldu.

Sunumların ortak teması, önceki haftalardaki gibi yeniden üretilebilirlik ve doğru değerlendirmeydi. Bu soruların etrafında tablosal veride ağaç tabanlı modellerin gücü, dengesiz veride ölçüt seçimi, veri sızıntısı, öznitelik seçimi ve topluluk yöntemleri tekrar tekrar geçti. Sunanların adları ve kişisel bilgileri nota alınmamıştır.

## 2. Tablosal Veride Anomali ve Saldırı Tespiti: Ağaçlar mı Derin Öğrenme mi?

### 2.1 Makalenin Sorusu

Makalenin başlığı, ağaç tabanlı sınıflandırıcıların tablosal veride derin sinir ağlarından (DNN) daha iyi olduğunu ileri sürer. Son yıllarda probleme bakılmaksızın derin öğrenme (son zamanlarda büyük dil modeli) kullanma eğilimi vardır. Tablosal veri için özel tasarlanmış TabNet ve NODE gibi modellerin geleneksel modellerden iyi olduğu iddia edilir. Buna karşılık geleneksel modellerin hâlâ daha kararlı ve başarılı olduğunu söyleyen çalışmalar da vardır. Makale bu tartışmayı birkaç örnekle değil, çok sayıda veri seti ve senaryo üzerinden nesnel olarak test etmeyi amaçlar. Kritik soru şudur: siber-fiziksel sistemlerde anomali ve ağ saldırısı tespiti için en güvenilir makine öğrenmesi modeli hangisidir? <!-- BELİRSİZ: Altyazıda "[öğrenci] fiziksel sistemlerde" geçiyor; "siber-fiziksel" kelimesinin yanlış maskelendiği varsayıldı. -->

Çalışma *Future Generation Computer Systems* dergisinde yayımlanmış deneysel bir çalışmadır. Toplam 23 açık veri seti kullanılır ve bunlar üç gruba ayrılır:

- Ağ saldırısı tespiti: CIC-IDS2017, UNSW-NB15 gibi, ağ trafiğinden çıkarılan istatistiksel özniteliklerle saldırı tespiti.
- Donanım arızası tahmini: Backblaze gibi, sabit disk ölçümlerine dayanan fiziksel arıza tahmini.
- Endüstriyel ve IoT arıza tespiti: MetroPT, HAI gibi, sensör ölçümlerine dayanan veri setleri.

Bu çeşitlilik, sonuçların tek bir alana değil, genel probleme genellenebilmesini sağlar.

### 2.2 Test Edilen Model Aileleri

Karşılaştırma üç model ailesi üzerinden yapılmıştır (ekrandan, 00:10:00):

| Aile | Örnekler |
|---|---|
| Geleneksel yöntemler (ağaç tabanlı) | Random Forest, XGBoost |
| Tablo DNN'leri | FastAI, TabNet |
| Görüntü DNN'leri | DeepInsight + CNN |

DeepInsight şu varsayıma dayanır: derin ağlar görüntü verisinde çok başarılıdır, o halde tablo verisi görüntüye dönüştürülürse CNN'lerin başarısı tablo verisine de taşınabilir. Bunun için öznitelikler PCA ya da t-SNE gibi bir boyut indirgeme yöntemiyle iki boyutlu bir düzleme yerleştirilir. Her öznitelik bir piksel konumuna eşlenir ve her örnek için yapay bir görüntü matrisi üretilir. Bu görüntüler klasik bir CNN ile sınıflandırılır. Kritik nokta, DeepInsight'ın modeli değil yalnız verinin temsil biçimini değiştirmesidir.

### 2.3 Değerlendirme Ölçütü: MCC

Bu veri setleri çok dengesizdir. Örneğin verinin %98'i normal, %2'si anormal olabilir. Böyle bir durumda doğruluk (accuracy) kullanılamaz, çünkü her şeye "normal" diyen bir kukla sınıflandırıcı bile %98 doğruluk alır. Bu yüzden makale Matthews korelasyon katsayısını (MCC) kullanır. MCC karışıklık matrisinin dört hücresini birlikte hesaba katar (ekrandan, 00:15:00):

$$\mathrm{MCC}=\frac{TP\cdot TN-FP\cdot FN}{\sqrt{(TP+FP)(TP+FN)(TN+FP)(TN+FN)}}$$

MCC = 1 kusursuz sınıflandırma, 0 rastgele tahmin (kukla sınıflandırıcı), -1 tamamen ters tahmin demektir. Slayttaki ölçeğe göre 0-0.3 arası zayıf, 0.3-0.7 arası orta, 0.7-1 arası güçlü tahmindir. Slaytta MCC'nin avantajları şöyle sıralanmıştır: dengeli bir ölçüttür, bilgi vericidir, eşikten bağımsızdır, dengesiz veride ve çok sınıflı problemlerde kullanışlıdır. Kritik sistemlerde modelin güvenilirliğini ölçmek için literatürde yaygın kullanılır. Slayttaki sayısal örnek Örnek Sorular bölümünde çözülmüştür.

### 2.4 Makalenin Sonuçları

Ağaç tabanlı modeller ortalama yaklaşık 0.86 MCC ile hem DeepInsight görüntü DNN'lerini hem de tablo DNN'lerini geride bırakmıştır. Geleneksel modellerin eğitimi derin modellere göre yaklaşık 10 kat daha kısadır. Derin modellerde ince ayar (fine-tuning) daha zordur ve daha fazla uzmanlık ister.

### 2.5 Sunanın Doğrulama Denemesi

Sunan, makaleyi birebir tekrar etmek yerine makaledeki eğilimlerin kendi modellerinde de görülüp görülmediğini test etmiştir. Üç veri seti kullanılmıştır: kendi oluşturduğu sentetik bir veri seti, saldırı tespitinde standart kabul edilen NSL-KDD ve açık bir ağ saldırısı tespit veri seti. <!-- BELİRSİZ: Üçüncü veri setinin adı altyazıda bozuk ("Chetun Network Intrusion Detection"). --> Makaledeki gibi ağaç tabanlı modeller, tablo DNN'leri ve DeepInsight tabanlı görüntü DNN'leri karşılaştırılmıştır.

Bulgular makaleyle karşılaştırıldığında:

- Makale DNN'lerin ağaç tabanlı modelleri geçemediğini söyler. Gerçek veri setlerinde XGBoost diğer bütün modelleri geride bırakmıştır.
- Makale DNN'lerin yaklaşık 10 kat yavaş olduğunu söyler. Sunanın denemesinde DNN'ler 24 ile 33 kat arasında yavaş çalışmıştır.
- Makale DeepInsight'ın avantaj sağlamadığını söyler. Sunanın denemesinde de DeepInsight XGBoost'u geçememiştir.

Tek istisna sentetik veridir. Burada tablo DNN'i en yüksek skoru almıştır. Bunun nedeni verinin doğasıdır. Sentetik veri matematiksel olarak düzgündür, sürekli ilişkiler içerir ve gürültüsü kontrol altındadır. Derin modeller bu tür pürüzsüz fonksiyonları başarıyla modelleyebilir. Gerçek dünya verisi ise daha kaotiktir, keskin karar sınırları ve düzensiz bir yapı gösterir. Bu istisna makalenin tezini zayıflatmaz. Tersine, hangi koşulda DNN'lerin, hangi koşulda ağaçların avantajlı olduğunu gösterir.

### 2.6 Ağaç Tabanlı Modeller Neden Başarılı?

Gerçek dünyadaki tablosal veri çoğu zaman doğrusal değildir, keskin geçişler ve düzensiz, parçalı karar sınırları içerir. Ağaç tabanlı modeller karar uzayını parça parça bölerek çalıştığı için bu yapıları doğrudan temsil edebilir. Derin sinir ağları ise pürüzsüz, sürekli fonksiyonları öğrenmeye eğilimlidir. Bu yüzden tablo verisindeki ani davranış değişimlerini yakalamakta zorlanırlar. Makale bu sonucu "old but gold" ifadesiyle özetler: Random Forest ve XGBoost gibi yöntemler hem sağlamlıkları, hem açıklanabilirlikleri, hem de performanslarıyla tablosal anomali ve saldırı tespitinde hâlâ en güvenilir yaklaşımlardır.

### 2.7 Soru-Cevap

**Soru:** Makalede kullanılan DNN yöntemleri daha da iyileştirilemez mi?
**Cevap:** Makale doğrudan tablosal veri için geliştirilmiş TabNet ve NODE gibi modelleri ince ayarla birlikte kullanmıştır. Buna rağmen ağaç tabanlı modeller daha başarılı çıkmıştır. Başka modeller denenebilir, ama yavaşlık kabul edilen bir dezavantajdır.

**Soru:** 24-33 kat yavaşlık eğitim için mi, test için mi?
**Cevap:** Eğitim için. Hoca eğitimin bir kez yapıldığını, bu yüzden bu farkın çok önemsenmeyebileceğini söyledi. Asıl önemli olan test süresidir, çünkü gerçek kullanımda cevap verme süresini o belirler.

## 3. Sahte Haber Tespiti: Öznitelik Çıkarma ve Sıralı Öznitelik Seçimi

Bu sunum İngilizce yapıldı ve altyazının büyük kısmı bozuk. Aşağıdaki içerik slaytlardan ve altyazının okunabilen İngilizce kısımlarından kurulmuştur.

### 3.1 Genel Akış ve Veri

Makalenin akışı şöyledir: ön işleme, öznitelik çıkarma, bilgi kazancı (entropiye dayalı) ile öznitelik sıralama, sınıflandırıcıların çapraz doğrulamayla karşılaştırılması ve son aşamada sıralı öznitelik seçimi. Makalenin veri seti bulunamadığı için sunan, biri sahte haberlerden, diğeri gerçek haberlerden oluşan iki veri setini birleştirerek kullanmıştır.

Ön işleme adımları (ekrandan, 00:25:00):

- Veri setlerini yükleme, etiketleme ve birleştirme
- Tekrar eden kayıtları silme
- Metin temizleme (sosyal medya kaynaklı metinlerdeki URL, hashtag ve özel karakterler)

### 3.2 Öznitelik Çıkarma Teknikleri

**Kelime torbası (bag of words):** Metni vektörle temsil eder. Algoritma önce bütün örnekleri okuyup bir sözlük kurar, sonra her örneği bu sözlük üzerinde bir vektör olarak gösterir.

**URL öznitelikleri:** Haberlerdeki URL'ler incelenir (örneğin protokolün `https` olup olmadığı). Sunan, URL'leri parçalarına ayırmak için bir URL ayrıştırma kütüphanesi kullanmıştır.

**Okunabilirlik indeksleri:** Okunabilirlik, bir metnin ne kadar kolay anlaşıldığının ölçüsüdür. Makalenin gerekçesi şudur: şirketler, kurumlar ve gerçek gazeteler metinleri yayımlamadan önce gözden geçiren uzmanlar çalıştırır, bu yüzden gerçek haberlerin okunabilirlik profili farklı olabilir. Slaytta 6 indeks kullanıldığı yazıyor ve şunlar sayılıyor (ekrandan, 00:30:00): Automated Readability Index, Flesch-Kincaid Readability test, Gunning Fog Index, SMOG Index, Coleman-Liau Index. <!-- BELİRSİZ: Slaytta "6 indexes" yazıyor ama karede yalnız beş ad okunuyor; altıncısı büyük olasılıkla Flesch Reading Ease'tir, çünkü sunumda ayrıca ondan söz ediliyor. --> İndeksler `textstat` kütüphanesiyle hesaplanmıştır. Grafiklere göre Flesch okunabilirlik puanı gerçek haberlerde sahte haberlere göre biraz yüksektir. Flesch puanı metin kolaylaştıkça artar. Diğer indeksler ise metin zorlaştıkça artar.

**Yanlış yazılmış kelime oranı:** Makaleye göre sahte haberlerde yazım hatası daha sıktır, çünkü gerçek haberler bir gözden geçirme sürecinden geçer.

**Sözcük türü etiketleme (POS tagging):** Doğal dil işlemeden gelen bu teknik, cümledeki her kelimeye dilbilgisel bir kategori atar. Bir etiketin metinde ne sıklıkla geçtiği sayılarak belgedeki örüntüler yakalanır. Sunumdaki kod (ekrandan, 00:35:00):

```python
def pos_features(text):
    tokens = nltk.word_tokenize(text)
    tags = nltk.pos_tag(tokens)
    counts = Counter(tag for _, tag in tags)
    return counts
```

Metin önce kelimelere ayrılır, her kelimeye etiket atanır, sonra her etiket kategorisinde kaç kelime olduğu sayılır.

### 3.3 Bilgi Kazancı ve Çapraz Doğrulama

Öznitelik çıkarma sonunda 70 öznitelik elde edilmiştir. Çok fazla öznitelik birçok sınıflandırıcının iyi çalışmasını engeller. Bu yüzden derste de görülen bilgi kazancı her öznitelik için hesaplanmış ve öznitelikler önemlerine göre sıralanmıştır.

Sınıflandırıcıların doğruluğu çapraz doğrulamayla ölçülmüştür. Standart yaklaşımda veri bir kez eğitim ve test kümesine ayrılır. Çapraz doğrulamada ise veri k parçaya (fold) bölünür ve her parça sırayla test kümesi olur. Karşılaştırılan sınıflandırıcılar arasında AdaBoost ve Random Forest geçmektedir. <!-- BELİRSİZ: Karşılaştırılan sınıflandırıcıların tam listesi ve doğrulukları altyazıda okunamıyor, karelerde de yok. -->

### 3.4 Sıralı Öznitelik Seçimi

En iyi doğruluğu veren sınıflandırıcıyla birlikte en iyi çalışan öznitelikleri bulmak için sıralı (ileri) öznitelik seçimi kullanılmıştır. Boş bir öznitelik kümesiyle başlanır. Her adımda bilgi kazancı sırasına göre bir öznitelik eklenir ve modelin performansı yeni kümeyle ölçülür. Durma ölçütü şudur: doğruluk üç ardışık adımda iyileşmezse süreç biter. Slayttaki algoritma (ekrandan, 00:40:00):

```text
 1  Girdi: F = {f1, f2, ...}
 2  Çıktı: Y = {y1, y2, ...}
 3  T_acc <- 0
 4  T_max <- 3
 5  y_i <- max(f_i)            # bilgi kazancı en yüksek sıradaki öznitelik
 6  Y <- y_i
 7  C_acc <- Acc(Y)
 8  eğer C_acc > T_acc ise
 9      flag <- 0
10      T_acc <- C_acc
11      4. adıma git
12  değilse
13      eğer flag > T_max ise
14          Y_n <- C_acc
15          X_n döndür
16      değilse
17          flag <- flag + 1
18          4. adıma git
```

En iyi doğruluk yalnız iki öznitelikle elde edilmiştir: "bow_reuters" ve "pos_)". Doğruluk 0.995'tir (ekrandan, 00:40:00).

### 3.5 Genelleme Sorunu

Sunan, modelinin genelleme yeteneğinin düşük olduğunu fark etmiştir. Model başka bir veri setinde denendiğinde sunumdaki veri setindeki kadar iyi çalışmamıştır. Makaledeki teknikler izlenmiş, ama model büyük olasılıkla seçilen veri setine aşırı uymuştur.

> **Ek bilgi (derste anlatılmadı):** Yalnız iki öznitelikle 0.995 doğruluk, çoğu zaman veri setine özgü bir ipucunun (örneğin bir kaynaktaki tüm haberlerde geçen bir kelimenin) öğrenildiğini gösterir. Böyle bir "kısa yol" farklı kaynaktan toplanmış bir veride işe yaramaz. Bu yüzden metin sınıflandırmada farklı kaynaklardan bir test kümesiyle doğrulama yapmak önemlidir.

## 4. Hasta Fenotiplemesi İçin İz Tabanlı Kümeleme ve Federe Öğrenme

### 4.1 Problem

Makale iki kavramı öne çıkarır. Birincisi hassas tıptır: hastaları yalnız teşhise göre değil, laboratuvar verilerindeki derin benzerliklere göre ayırarak kişiselleştirilmiş tedaviye imkân tanımak. İkincisi istikrardır: standart yöntemlerin aksine, farklı parametrelerde değişmeyen istikrarlı izler bulunarak tıbbi kararlardaki rastlantısallık azaltılır.

Problem ve hipotez şöyledir (ekrandan, 00:50:00): bakterilerin antibiyotiklere karşı geliştirdiği direnç, günümüzün en ciddi küresel sağlık tehditlerinden biridir. Bu tehditle mücadele, doğru hastaya doğru tedaviyi uygulayan hassas tıp yaklaşımını zorunlu kılar. Bunun ilk adımı hastaları anlamlı alt gruplara (fenotiplere) ayırmaktır. Temel sorun, geleneksel yöntemlerin bu alt grupları belirlerken istikrarsız sonuçlar verebilmesidir. Makalenin önerisi, hastaları bir kez kümelemek yerine farklı senaryolarda "birlikte hareket eden" hasta gruplarını bulan iz tabanlı kümeleme (trace-based clustering) yöntemidir.

### 4.2 Metodoloji

Makalede şu adımlar vardır:

- Veri hazırlama: veri çıkarma, temizleme ve normalizasyon gibi klasik veri madenciliği adımları.
- Kümeleme ve K seçimi: K-means uygulanır ve uygun K aralığı belirlenir. Bu adımda Hopkins istatistiği kullanılır.
- İz matrisi: bütün aday kümeler otomatik olarak üretilir ve iz matrisi oluşturulur. Çalışmanın özgün kısmı burasıdır.
- İstikrarlı kümelerin seçimi: Dice katsayısıyla en istikrarlı kümeler süzülür.
- Klinik doğrulama: klinisyenler görsel analizle en istikrarlı kümeleri seçer ve doğrular.

İz fonksiyonu şöyle kurulur. K-means artan K değerleriyle tekrar tekrar çalıştırılır: önce K = 2, sonra 3, 4, 5. Ardından üst üste gelen kümeler belirlenerek geriye doğru iz takibi yapılır. Makaledeki örnekte K = 5'te ortada kalan C5-3 kümesi izlenmiştir. Bu kümenin elemanları K = 4'te sol altta, K = 3'te ortada, K = 2'de alttaki kümede bir arada kalmıştır. Yüksek ve tutarlı örtüşme oranına sahip bir küme istikrarlıdır ve bu yüzden klinik olarak anlamlı bir fenotip adayıdır. Klasik kümeleme her çalıştırmada farklı sonuç verebilir. İz yaklaşımına göre ise iki hasta K değiştiği halde hep aynı grupta kalıyorsa, bu gerçek ve istikrarlı bir fenotiptir. Gerçek klinik örüntüler farklı kümeleme senaryolarında bir arada kalma eğilimindedir.

### 4.3 Hopkins İstatistiği ve Dice Katsayısı

**Hopkins istatistiği** kümeleme başlamadan önce verinin kümelenmeye uygun olup olmadığını, yani verinin rastgele mi yoksa kümeli bir yapıda mı olduğunu ölçer. Değer 0.5 civarındaysa veri rastgeledir ve kümeleme anlamsızdır. 1'e yakınsa veride kümeleme eğilimi vardır. Makalede bu değer yaklaşık 0.682 bulunmuş ve verinin K-means'e girmeye değer olduğu söylenmiştir. <!-- BELİRSİZ: Değer altyazıda "0.6. 82" diye bölünmüş; 0.682 olduğu varsayıldı. -->

**Dice katsayısı** iz mantığının temelidir. Farklı K değerleriyle yapılan kümelemelerin sonuçlarının ne kadar benzer olduğunu ölçer. Bir grup hasta K değiştiği halde aynı kümede kalıyorsa Dice skoru yüksektir ve bu grup rastlantısal değil, gerçek bir klinik fenotip kabul edilir. Amaç, parametre değişikliklerinden etkilenmeyen en istikrarlı grupları süzmektir.

> **Ek bilgi (derste anlatılmadı):** İki küme A ve B için Dice katsayısı $D=\dfrac{2|A\cap B|}{|A|+|B|}$ olarak tanımlanır. İki küme aynıysa 1, hiç ortak elemanları yoksa 0 olur. Hopkins istatistiği ise veriden seçilen noktaların en yakın komşu uzaklıklarını, düzgün dağılımdan üretilen rastgele noktaların uzaklıklarıyla karşılaştırır. Bu yüzden düzgün dağılmış veride 0.5'e yakın çıkar.

### 4.4 Makalenin Sonuçları

Makale açık erişimli MIMIC-III veri setini kullanır (ekrandan, 00:55:00). Önerilen yaklaşım geleneksel kümeleme yöntemleriyle karşılaştırılmış ve benzer doğruluk vermiştir. Bunun yanında iki avantajı olduğu vurgulanır:

- Yüksek K değerlerinde bile filtreleme yaparak az sayıda ve öz küme sunabilmesi
- Elemanların farklı bölümlemeler boyunca bir arada kalmasını garanti eden istikrar özelliği

Son adımda klinik uzman değerlendirmesi beklenirken makalede bu yapılmamıştır. Uzman değerlendirmesini benzetmek için Random Forest ile sınıflandırma testi yapılmış ve %95-96 doğruluk raporlanmıştır. Slayttaki permütasyon önem grafiklerinde en önemli öznitelikler taburcu yeri, kültür alındığında yoğun bakımda olup olmama, kabul yeri ve hasta cinsiyetidir (ekrandan, 00:55:00).

### 4.5 Sunanın Genişletmesi: Federe Öğrenme

Sunan, başarımı artırmak yerine tıbbi güvenilirliği ve veri gizliliğini artırmayı hedeflemiş ve çalışmaya federe öğrenme mimarisi eklemiştir. Federe öğrenmenin sorusu şudur: veriler tek bir merkezde toplanmadan bu dağınık verilerden ortak olarak nasıl öğrenilir? Her hastane modeli kendi verisinde eğitir ve yalnız modelin parametreleri paylaşılır. Böylece veri gizliliği korunur. Hastaneler çoğu zaman verilerini dışarı vermek ya da ortak bir yerde paylaşmak istemez.

Makaledeki veri setine erişim birkaç haftalık başvuru süreci gerektirdiği için doğrudan erişilebilen bir demo veri seti kullanılmıştır. <!-- BELİRSİZ: Demo veri setinin adı altyazıda bozuk ("Eğücü demo"); büyük olasılıkla eICU demo veri setidir. --> Kurulum şöyledir:

- 46 hastanenin her biri bir federe düğüm olarak tanımlanmıştır.
- Her yerel düğüm, makalenin üçüncü adımına kadar olan kısmını kendi verisinde çalıştırır.
- Her hastane kendi K değerleri arasında Dice katsayısını hesaplar. İstikrar puanı yüksek olan küme merkezleri merkezi sunucuya gönderilir. Hasta kaydı, laboratuvar sonucu gibi hiçbir ham veri hastaneden çıkmaz.
- Sunucu gelen merkezleri 6 küresel fenotip altında birleştirir.

Sonuçlar (ekrandan, 01:00:00): federe doğrulamada ortalama F1 0.74 bulunmuştur. Aynı yöntem merkezi olarak demo veride uygulandığında yaklaşık %98 başarım elde edilmiştir. Bu, makaledeki %95'ten de yüksektir ve büyük olasılıkla demo verinin daha temiz olmasından kaynaklanır. Merkezi yöntem verinin tamamını gördüğü için daha başarılıdır, ama gizlilik sağlamaz. Federe öğrenmede bir miktar başarım kaybı kabul edilir. Buradaki yaklaşık 24 puanlık farkın nedenleri şunlardır: her hastanenin hasta popülasyonu farklıdır, bazı hastanelerde bazı fenotipler çok az temsil edilir ve gizlilik arttıkça verinin ince ayrıntılarından bir miktar feragat edilir.

F1 histogramında en büyük yığılma 0.7-1.0 arasındadır. Bu, hastanelerin büyük çoğunluğunda küresel fenotiplerin yerel verilerle iyi örtüştüğünü gösterir. Histogramın solundaki küçük çubuklar (düşük skorlar), o hastanede o fenotipe ait çok az hasta olmasından kaynaklanır. Federe öğrenmede bu "veri seyrekliği" beklenen bir durumdur.

### 4.6 Soru-Cevap

**Soru:** Federe öğrenmeyi K-means kümeleme için mi çalıştırdın? Merkezler arasında yalnız küme merkezleri mi paylaşılıyor, yoksa bir ana sunucu bütün küme merkezlerini toplayıp güncellemeyi orada mı yapıyor?
**Cevap:** Merkez sunucuyla yalnız küme merkezleri paylaşılıyor. Sunucu bütün hastanelerden gelen merkezlerin ortalamasını alarak güncelleme yapıyor ve güncellenmiş küme merkezlerini yerel düğümlere geri gönderiyor. Hoca %24'lük başarım farkını epey fazla buldu, ama böyle bir sisteme ihtiyaç olduğunu belirtti.

## 5. Teknoloji Kabulü Makalesinin Eleştirisi ve Müşteri Kaybı Tahmini

### 5.1 Makale ve Veri Sorunu

Seçilen makale, FinTech alanında teknoloji kabulünü dijital cüzdan verisiyle inceleyen davranışsal bir çalışmadır (ekrandan, 01:05:00). Makale Kaggle'dan alınan 7000 kullanıcılık bir veri setini "gerçek dünya verisi" olarak tanıtır. Lojistik regresyon, SVM, Random Forest ve XGBoost ile kullanıcıları yüksek ve düşük kabul sınıflarına ayırır. Recall değerleri çok düşük çıkmıştır (yaklaşık 0.03). Makale buradan, teknoloji kabulünü tahmin etmek için daha zengin verilere ihtiyaç olduğu sonucunu çıkarır.

Sunana göre sorun veri setindedir. Makalenin verdiği bağlantıya gidildiğinde veri sayfasında verinin sentetik olarak üretildiği yazmaktadır. Değişkenlerin hepsi düzgün (uniform) dağılmıştır. Örneğin "son işlemden bu yana geçen gün sayısı" sütunu düzgün dağılmıştır. Gerçek dünyada bu mümkün değildir: son 1-4 gün içinde işlem yapmış kullanıcı sayısı, 365 gün önce işlem yapmış olanlardan çok daha fazla olmalıdır. Yani üstel benzeri bir dağılım beklenir. Bütün değişkenler düzgün dağıldığı için hiçbir ayırt edici öznitelik çıkmaz ve iki sınıfın dağılımları üst üste oturur. Sunan bu veri setini kullanmamış, benzer bir problem olan telekom müşteri kaybı (churn) verisiyle çalışmıştır.

### 5.2 Telekom Churn Verisi

Öznitelikler şunlardır: eyalet (veri ABD'den alınmıştır), abonelik süresi (gün), telefon alan kodu, uluslararası arama paketi ve sesli mesaj paketi olup olmadığı, gündüz, akşam ve gece için ayrı ayrı konuşma dakikası, çağrı sayısı ve ücret, uluslararası dakika, çağrı ve ücret, müşteri hizmetlerini arama sayısı. Hedef değişken churn'dür, yani müşterinin aboneliğini iptal edip etmediği. Churn = true sınıfı tahmin edilmeye çalışılır.

### 5.3 Histogramla Öznitelik Seçimi

Bu adım makalede yoktur ve sunanın kendi eklemesidir. Churn = true ve churn = false örnekleri ayrılır ve her öznitelik için iki sınıfın histogramı çizilir. Churn = true örnekleri çok daha az olduğu için histogramları daha alçak çıkar. Toplam veride false örneklerinin true örneklerine oranı yaklaşık 5.90'dır. Kırmızı (churn = true) histogram 5.90 ile çarpılır ve diğerinin üzerine tam oturup oturmadığına bakılır (ekrandan, 01:10:00):

- Hesap süresi (account length): iki histogram artısı eksisiyle tam oturuyor. Müşterinin servisi ne kadar süredir kullandığı churn'ü görünüşte etkilemiyor, bu öznitelik çıkarılabilir.
- Uluslararası çağrılarla ilgili öznitelik: mavi ve kırmızı çubuklar hemen hemen eşit, bu öznitelik de çıkarılabilir. <!-- BELİRSİZ: Altyazıda "International Coast" geçiyor, karede "Total intl calls" grafiği var; hangi uluslararası özniteliğin kastedildiği kesin değil. -->
- Günlük toplam konuşma dakikası (total day minutes): yaklaşık 230 dakikadan sonra churn = true örnekleri belirgin biçimde artıyor. Bu öznitelik hedef değişkeni ayırma kabiliyetine sahip, alınmalı.

Diğer öznitelikler için de aynı grafiklere bakılarak seçim yapılmıştır.

### 5.4 Kodlama, Bölme ve Ölçekleme

Uluslararası paket, sesli mesaj paketi ve churn zaten 0/1 olarak kodlanabilir. Eyalet değişkeninde ise 50 değer vardır ve bunlara 0-50 arasında hangi sırayla sayı verileceği sorundur. Makaledeki yöntem şudur: kayıtlar eyalete göre gruplanır, her eyaletin churn oranı (true/false oranı) hesaplanır ve eyaletler bu orana göre sıralanarak kodlanır. Böylece kodun büyüklüğü churn eğilimini yansıtır ve model bunu daha iyi yorumlayabilir.

Veri bölmede tabakalı (stratified) bölme kullanılmıştır. Örneğin orijinal veride %15 churn varsa eğitim ve test kümelerinde de %15 churn olacak şekilde bölünür. Bu yapılmazsa dengesiz sınıf yüzünden eğitim kümesine çok az churn örneği düşebilir, model aradaki farkı öğrenemez ve testte başarı düşer.

Normalizasyonda makale şuna dikkat etmiştir: önce eğitim ve test ayrılır. Ölçekleme parametreleri (ortalama ve standart sapma) yalnız eğitim verisinden hesaplanır ve aynı değerler test verisine uygulanır. Bölmeden önce bütün veriyle normalizasyon yapılırsa test verisi de işin içine girer ve yanlı bir değerlendirme olur.

### 5.5 Modeller ve Ölçüt Seçimi

Dört temel algoritma kullanılmıştır (ekrandan, 01:15:00):

| Model | Temel formül | Açıklama |
|---|---|---|
| Lojistik regresyon | $P(Y=1\mid X)=\dfrac{1}{1+e^{-z}}$, $z=w_1x_1+\dots+w_nx_n+b$ | Doğrusal birleşimi 0-1 arasına sıkıştırır |
| SVM | $f(x)=\mathrm{sign}(w\cdot x+b)$, $\min\lVert w\rVert^2$, $y_i(w\cdot x_i+b)\ge 1$ | Sınıfları ayıran en iyi hiperdüzlemi bulur |
| Random Forest | Son tahmin $=\mathrm{Mode}(\mathrm{Tree}_1(x),\dots,\mathrm{Tree}_N(x))$ | Karar ağaçlarının çoğunluk oylaması |
| XGBoost | $F_m(x)=F_{m-1}(x)+\eta\cdot h_m(x)$ | Her yeni ağaç $h_m$ önceki hataları öğrenir, $\eta$ öğrenme oranı |

Doğruluklar %90-95 civarında yüksek çıkmıştır ve en iyisi XGBoost'tur. Ama hangi ölçüte bakılacağı, hangi hatanın daha maliyetli olduğuna bağlıdır. Churn edecek bir müşteriyi churn etmeyecek gibi tahmin etmek (yanlış negatif) kötü sonuç doğurur, çünkü müşteri kaybedilir. Tersi, yani churn etmeyecek bir müşteriyi churn edecek gibi tahmin etmek (yanlış pozitif) o kadar kötü değildir. Bu müşteriye fazladan kampanya sunulur ve müşteri zaten elde kalır. Bu yüzden kesinlik değil recall daha önemlidir. Recall'da da en iyisi XGBoost'tur.

### 5.6 Hocanın Değerlendirmesi

Hoca, çalışmalarda her zaman önce verinin iyi analiz edilmesi gerektiğini söylediğini hatırlattı. Sentetik veri üretilirken dağılımın parametreleri verilmelidir ve model veriyi ona göre üretir. Bu parametrelerin düzgün seçilmesi gerekir. Değişkenlerin düzgün dağılım göstermesi gerçek hayatta pek mümkün değildir. Hocaya göre makalenin yazarları bazı şeyleri gözden kaçırmış görünüyor.

## 6. Çalışan Ayrılığı Tahmini

### 6.1 Problem ve Veri

Çalışan ayrılığı (employee attrition), çalışanların gönüllü ya da zorunlu olarak kurumdan ayrılmasıdır. İş sürekliliğini ve kurumun mali yapısını doğrudan etkiler. Yüksek çalışan sirkülasyonu ciddi maliyet doğurur, bu da veri odaklı karar destek sistemlerine ihtiyaç yaratır. Çalışmanın amacı farklı makine öğrenmesi modellerini karşılaştırıp bu problem için en başarılısını bulmaktır. Problem, sınıf dengesizliği içeren gerçek bir sınıflandırma problemidir.

Veri, IBM'in oluşturduğu ve literatürde yaygın kullanılan İK (employee attrition) veri setidir. 1470 kayıt ve yaş, aylık gelir gibi 35 öznitelik vardır. Öznitelikler kategorik, sayısal ve sıralı (sınırlı aralıklı) olmak üzere üç gruptadır. Belirgin bir sınıf dengesizliği vardır: ayrılanlar yaklaşık %16, kalanlar %84'tür.

### 6.2 Makalenin Yöntemi

- Keşifsel veri analizi (EDA): yaş, aylık gelir ve iş seviyesi gibi değişkenlerin ayrılma eğilimiyle ilişkisi incelenmiştir.
- Öznitelik mühendisliği: öznitelikler arasındaki korelasyonlar incelenmiş, modele katkısı düşük olanlar çıkarılmıştır. Kategorik değişkenlere One-Hot kodlama uygulanmıştır.
- Dengeleme: SMOTE ile azınlık sınıfa yapay örnekler eklenmiştir.
- Bölme ve eğitim: veri eğitim ve test kümesine ayrılmış, modeller eğitilmiştir.
- Değerlendirme: Accuracy, Precision, Recall, F1 ve ROC-AUC.

Kullanılan modeller Extra Trees, SVM, lojistik regresyon ve karar ağacıdır. Değerlendirme 10 katlı çapraz doğrulamayla yapılmıştır (ekrandan, 01:40:00).

### 6.3 Sunanın Ön İşleme Hattı

Sunan önce veriyi eğitim ve test kümesine ayırmış, eğitimde 5 katlı çapraz doğrulama kullanmıştır. Bütün ön işleme adımları yalnız eğitim verisine uygulanmıştır. Sunan bu noktanın önemini özellikle vurguladı. Adımlar sırasıyla şunlardır:

**Winsorization:** Aykırı değerler veri setinden silinmez, %5 ve %95 yüzdelik sınırlarına çekilir. Yalnız sayısal özniteliklere uygulanmıştır. Sıralı öznitelikler zaten belli sınırlar içinde olduğu için uygulanmamıştır.

**Türe göre öznitelik seçimi:** Farklı veri türlerine aynı istatistiksel yaklaşımı uygulamak yanıltıcı olabileceği için öznitelikler türlerine göre ayrı değerlendirilmiştir.

- Sayısal öznitelikler (14 adet): her biri için derste görüldüğü gibi varyans kullanılarak T-skoru hesaplanmış, en ayırt edici %75'i seçilmiştir (14'ten 11).
- Kategorik öznitelikler (7 adet): ki-kare testi uygulanmış, p-değeri 0.05'in altında kalanlar seçilmiştir. 7'den 3'ü seçilmiştir: iş rolü, medeni durum ve fazla mesai.
- Sıralı öznitelikler (9 adet): sıralı kategorik yapıyı temsil ettikleri için sayısal gibi ele alınmamış ve hepsi modele dahil edilmiştir.

**Robust scaling:** Klasik normalizasyon veriyi sabit bir aralığa sıkıştırır. Robust scaling ise medyan ve çeyrekler arası aralığa göre ölçekler. Böylece uç değerlerin etkisi azalır.

**SMOTENC:** Makalede SMOTE kullanılmıştır, ama SMOTE kategorik öznitelikleri doğrudan ele alamaz. SMOTENC hem sayısal hem kategorik özniteliklerle çalışır. Sayısal öznitelikler interpolasyonla üretilir, kategorik öznitelikler ise en yakın komşuların değerlerine bakılarak belirlenir.

### 6.4 Sonuçlar

Sunanın 5 katlı çapraz doğrulama sonuçları (ortalama ± standart sapma) (ekrandan, 01:45:00):

| Model | Accuracy | Precision | Recall | F1 | ROC-AUC |
|---|---|---|---|---|---|
| Extra Trees | 0.8510 ± 0.0059 | 0.8341 ± 0.0082 | 0.8510 ± 0.0059 | 0.8389 ± 0.0077 | 0.7922 ± 0.0279 |
| Random Forest | 0.8463 ± 0.0082 | 0.8295 ± 0.0104 | 0.8463 ± 0.0082 | 0.8348 ± 0.0095 | 0.7805 ± 0.0250 |
| SVM | 0.8122 ± 0.0206 | 0.8218 ± 0.0166 | 0.8122 ± 0.0206 | 0.8163 ± 0.0180 | 0.7581 ± 0.0286 |
| Lojistik regresyon | 0.7599 ± 0.0079 | 0.8280 ± 0.0096 | 0.7599 ± 0.0079 | 0.7831 ± 0.0051 | 0.7794 ± 0.0162 |
| Naive Bayes | 0.6463 ± 0.0212 | 0.7931 ± 0.0196 | 0.6463 ± 0.0212 | 0.6912 ± 0.0182 | 0.6936 ± 0.0509 |
| KNN | 0.7109 ± 0.0110 | 0.7995 ± 0.0093 | 0.7109 ± 0.0110 | 0.7421 ± 0.0082 | 0.6893 ± 0.0207 |
| Karar ağacı | 0.7605 ± 0.0144 | 0.7995 ± 0.0085 | 0.7605 ± 0.0144 | 0.7764 ± 0.0112 | 0.6442 ± 0.0165 |

Extra Trees ve Random Forest bütün ölçütlerde hem en iyi hem en dengeli sonucu vermiştir. Naive Bayes ve KNN düşük kalmıştır. Sunana göre bunun nedeni, ağaç tabanlı topluluk yöntemlerinin verideki karmaşık ilişkileri daha iyi yakalamasıdır. Her modelin en iyi katının karışıklık matrisinde Naive Bayes'in recall'u diğerlerinden düşüktür. ROC eğrisi doğru pozitif oranı ile yanlış pozitif oranı arasındaki ilişkiyi, AUC ise eğrinin altında kalan alanı gösterir. AUC 1'e ne kadar yakınsa sonuç o kadar iyidir.

> **Ders sonrası not:** Tabloda her modelin Recall değeri Accuracy değerine eşittir. Bu durum, büyük olasılıkla recall'un ağırlıklı ortalama (weighted average) ile hesaplanmasından kaynaklanır. İkili sınıflandırmada ağırlıklı recall cebirsel olarak doğruluğa eşittir. Bu yüzden tablodaki recall, azınlık sınıfının (ayrılanlar) yakalanma oranını göstermez.

### 6.5 Makaleyle Karşılaştırma ve Hocanın Değerlendirmesi

Model başarı sıralaması makaledekiyle birebir aynı çıkmıştır. Ama makaledeki doğruluklar genel olarak sunanın sonuçlarından yüksektir. Sunana göre bunun nedeni, makalede SMOTE'un eğitim/test ayrımı yapılmadan uygulanmasıdır. Bu durumda test kümesine de yapay örnekler girer ve model gerçekte olduğundan daha başarılı görünür. Sunan ayrımı önce yapıp ön işlemeyi yalnız eğitim verisine uyguladığı için daha tutarlı sonuç aldığını düşünmektedir.

Hoca bu noktanın gerçekten bir eksiklik olduğunu kabul etti. Ancak lojistik regresyonda sunanın sonucunun makaleyi geçtiğini fark etti. Sunan bunu kendi öznitelik seçimine bağladı ve makalede lojistik regresyonun diğerlerine göre düşük çıktığını söyledi. Ayrıca makalede yalnız doğruluk verildiği, F1 ve diğer ölçütlerin verilmediği için karşılaştırmanın sınırlı kaldığını belirtti. Dengesiz veride yalnız doğruluğa bakmak yanlıştır. Makaledeki karışıklık matrisinin değerleri de dengelemeden sonraki veriye ait olduğu için sunanın verileriyle örtüşmemiştir. Hoca, makalelerdeki bu tür hataların yakalanmasını olumlu buldu.

## 7. Makine Öğrenmesiyle Kredi Riski Tahmini

### 7.1 Veri ve Ön İşleme

Sunan önce makaledeki yöntemi doğrudan uygulayıp sonuçlara bakmış, sonra hem veri hem model tarafında iyileştirmeler denemiştir. Sunumun adımları şunlardır (ekrandan, 01:50:00): referans modelin yeniden üretilmesi, dengesiz veri çözümleri (SMOTE, sınıf ağırlıklandırma, eşik kaydırma) ve model optimizasyonu.

Üç kredi veri seti vardır: Avustralya, Alman ve Tayvan. Avustralya verisinde 0/1 dağılımı dengelidir. Alman verisi biraz dengesiz, Tayvan verisi ise çok daha dengesizdir. Makaledeki ön işleme uygulanmıştır: min-max normalizasyonu ve bilgi kazancına dayalı öznitelik seçimi. Avustralya verisinde 14 öznitelikten 9'u kullanılmıştır. <!-- BELİRSİZ: Alman (13) ve Tayvan (17) için verilen sayıların seçilen öznitelik sayısı mı yoksa toplam öznitelik sayısı mı olduğu altyazıdan net değil. --> Bilgi kazancı bir özniteliğin hedef değişkeni 0 ve 1 olarak ne kadar ayrıştırdığına bakar. Öznitelikle bölündükten sonra entropi (dağınıklık) düşüyorsa öznitelik hedefi etkiliyor demektir ve kullanılabilir.

### 7.2 İki Katmanlı Model Mimarisi

Makalede iki katmanlı bir stacking yapısı vardır. Birinci katmanda Random Forest, gradyan artırma ve XGBoost seçilen özniteliklerle eğitilir ve her biri sınıf 1 için bir olasılık üretir. Bu olasılıklar ikinci katmandaki meta öğreniciye, yani lojistik regresyona girdi olarak verilir. Meta öğrenici, her temel modelin tahminlerinin ne kadar güvenilir olduğunu öğrenir. Sunan bunu, üç modelin üzerinde bir üst merci gibi düşünülebileceğini söyleyerek anlattı. Tek bir modelin değil, üç modelin ortak kararı kullanılır.

### 7.3 İyileştirme Stratejileri

- SMOTE: dengesiz veride azınlık sınıfı sentetik olarak çoğaltmak.
- Sınıf ağırlıklandırma (weighted class): azınlık sınıfı yanlış tahmin edildiğinde cezayı artırmak.
- Eşik kaydırma (threshold moving): F1'i daha iyi yapan bir karar eşiği aramak.
- Hiperparametre ayarı: makaledeki modeller çok karmaşıktır (maksimum derinlik 150). Daha sade modellerle benzer sonuç alınıp alınamayacağı denenmiştir.

### 7.4 Sonuçlar

Sonuç tablosu (ekrandan, 01:55:00):

| Veri seti | Yöntem (değişen parametre) | Acc | Pre | Rec | F1 | AUC | Yorum |
|---|---|---|---|---|---|---|---|
| Australian | Makale (derinlik 150) | 86.2 | 85.1 | 84.0 | 84.6 | 0.93 | Referans |
| | Replikasyon | 87.0 | 83.5 | 78.4 | 80.9 | 0.92 | |
| | Eşik (T = 0.45) | 89.9 | 88.2 | 84.9 | 86.5 | 0.92 | En iyi eşik |
| | Param. opt. (derinlik 3) | 89.1 | 87.5 | 81.2 | 84.2 | 0.91 | Sade model |
| German | Makale (derinlik 150) | 82.8 | 85.0 | 87.8 | 86.4 | 0.94 | Referans |
| | Replikasyon | 79.5 | 88.1 | 85.2 | 86.6 | 0.84 | |
| | Ağırlık (W = 1:2.3) | 81.0 | 86.5 | 88.4 | 87.4 | 0.83 | Dengeli ceza |
| | Param. opt. (derinlik 4) | 75.5 | 89.2 | 80.8 | 84.8 | 0.84 | Aşırı öğrenme önlemi |
| Taiwan | Makale (derinlik 150) | 85.8 | 68.2 | 41.1 | 51.4 | 0.87 | Aşırı karmaşık |
| | Replikasyon | 82.1 | 65.4 | 36.5 | 46.4 | 0.78 | |
| | Eşik (T = 0.22) | 79.1 | 52.8 | 56.1 | 54.4 | 0.78 | Risk odaklı |
| | Param. opt. (derinlik 3) | 82.1 | 64.8 | 36.8 | 46.6 | 0.78 | 50 kat sade |

Yorumlar şöyledir. Replikasyon sonuçları makaledekinden biraz düşük gelmiştir. Sunan bunun nedenini ayrıntılı incelememiş, sonuçları artırmaya odaklanmıştır. Avustralya verisinde eşiği 0.50'den 0.45'e çekmek F1'i artırmıştır. Alman verisinde sınıf ağırlıklandırma makaleden daha iyi F1 vermiştir. Tayvan verisinde eşiği düşürmek recall'u 41.1'den 56.1'e çıkarmıştır. Sunanın sonuçları şunlardır:

- Her veri seti için farklı bir yöntem en iyi sonucu verir, tek bir doğru yöntem yoktur.
- Küçük veri setinde SMOTE işe yaramamış, sınıf ağırlıklandırma daha iyi sonuç vermiştir.
- Derinliği 3-4 olan sade modeller, derinliği 150 olan modellere yakın sonuç vermiştir.
- Kredi riskinde riskli müşteriyi kaçırmamak için recall'u artırmaya odaklanılmalıdır.

Hoca, sunanın sonuçları parametrelerle oynayarak iyileştirmeyi başardığını söyledi.

## 8. Meta Özellik Temelli Algoritma Seçimi

### 8.1 Problem

Makine öğrenmesi uygulamalarında sık karşılaşılan temel sorunlardan biri algoritma seçimidir. Çoğu çalışmada algoritma seçilirken veri setinin yapısı göz ardı edilir. Oysa veri setlerinin istatistiksel ve yapısal özellikleri farklıdır. 2024'te yayımlanan makale, algoritma performansının veri seti özelliklerine göre değiştiğini ve bunun sistematik olarak modellenebileceğini savunur. Yaklaşım şudur: önce veri seti nicel olarak tanımlanır, sonra bu tanıma göre algoritmanın uygunluğu belirlenir. Böylece deneme-yanılma süreci yerine daha sistematik bir yapı kurulur. Çalışma tıbbi sınıflandırma problemlerini ele alır.

### 8.2 Meta Özellikler ve Uygunluk Sınıfları

Meta özellikler, veri setinin yapısını sayısal olarak özetleyen göstergelerdir. Toplam 26 meta özellik üç grupta tanımlanmıştır: basit göstergeler, istatistiksel göstergeler ve bilgi kuramsal göstergeler. <!-- BELİRSİZ: Üçüncü grubun adı altyazıda "bilgisayar göstergeler" diye geçiyor; büyük olasılıkla bilgi kuramsal (information-theoretic) göstergelerdir. --> Bu meta özellikler, algoritma uygunluğunu belirleyen karar ağaçlarına girdi olarak verilmiştir.

Sekiz algoritma değerlendirilmiştir: C4.5, SVM, Naive Bayes, KNN, lojistik regresyon, AdaBoost, Random Forest ve BP (geri yayılımlı) sinir ağı. Her algoritma için uygunluk üç sınıfa ayrılmıştır: önerilir, orta ve önerilmez. Bu sınıflandırma yalnız doğruluğa dayanmaz. Çalışma süresi, bellek kullanımı ve modelleme sırasında yaşanan başarısızlık oranı da dikkate alınmıştır. Elde edilen sınıflar karar ağaçlarına etiket olarak verilmiştir. Örneğin C4.5, SVM ve Random Forest için kurulan ağaçlarda her düğüm örnek sayısı ya da sınıf sayısı gibi bir meta özelliği sınar. Kökten yaprağa izlenen yol, bir veri setinde algoritmanın önerilir, orta ya da önerilmez olduğunu söyler. Böylece tıbbi veriler için kural tabanlı bir seçim yolu elde edilir.

### 8.3 Sunanın Deneyi

Amaç, bu yaklaşımın gerçek ve yaygın kullanılan bir tıbbi veri setinde ne kadar geçerli olduğunu test etmektir. Wisconsin meme kanseri tanı veri seti (WDBC) seçilmiştir. Veri, tümörlerin iyi huylu (benign) ya da kötü huylu (malign) olarak sınıflandırılmasına dayanır. 569 örnek ve 30 sayısal öznitelik vardır ve sınıflar arasında hafif bir dengesizlik bulunur.

Deney düzeni:

- 5 katlı tabakalı çapraz doğrulama. Her katta sınıf dağılımı korunmuş, bütün ön işleme yalnız eğitim verisinde yapılmıştır.
- Winsorization: sayısal özniteliklerdeki uç değerlerin etkisini azaltmak için %5 ve %95 yüzdelikleri hesaplanmış, sınır dışındaki değerler bu yüzdelik değerlerine eşitlenmiştir. Uç değerler silinmediği için veri kaybı olmamıştır.
- T-skoru ile öznitelik seçimi: amaç ayırt ediciliği düşük öznitelikleri ayıklamaktır. Her öznitelik için ortalama farkı ve varyanslar kullanılarak T-skoru hesaplanmış, en yüksek skorlu %90 seçilmiştir. Daha az öznitelik seçildiğinde performans düşmüştür. 30 öznitelikten 27'si seçilmiştir.
- Robust scaling: medyan ve çeyrekler arası aralığa dayandığı için uç değerlere karşı dayanıklıdır.
- SMOTE: azınlık sınıf örneklerinin en yakın komşuları arasında interpolasyonla sentetik örnek üretir.
- Makaledeki 8 model her katta sıfırdan eğitilmiştir. Böylece katlar arasında bilgi sızıntısı olmamıştır.

T-skoru formülü (ekrandan, 02:05:00):

$$T=\frac{|\mu_1-\mu_0|}{\sqrt{\dfrac{\sigma_1^2}{n_1}+\dfrac{\sigma_0^2}{n_0}}}$$

Burada $\mu_1,\mu_0$ özniteliğin iki sınıftaki ortalamaları, $\sigma_1^2,\sigma_0^2$ varyansları, $n_1,n_0$ sınıflardaki örnek sayılarıdır. Pay sınıf ortalamaları arasındaki farkı, payda bu farkın belirsizliğini ölçer. T büyükse öznitelik iki sınıfı iyi ayırır.

> **Ek bilgi (derste anlatılmadı):** Bu ifade, eşit varyans varsaymayan iki örneklem t-testinin (Welch t-testi) istatistiğidir. Öznitelik seçiminde yalnız sıralama için kullanıldığından p-değeri hesaplanmaz. En büyük T'ye sahip öznitelikler seçilir.

### 8.4 Sonuçlar ve Karşılaştırma

Performans yalnız doğrulukla sınırlandırılmamış, precision, recall, F1 ve ROC-AUC da hesaplanmıştır. Uygunluk sınıflaması ise doğruluk üzerinden yapılmıştır. Makalede bellek ve zaman ölçütleri de kullanılmıştı, ama bu veri seti küçük olduğu için bu ölçütler modelden modele pek değişmemiş ve kullanılmamıştır.

Deneysel sınıflama (doğruluğa göre):

| Sınıf | Algoritmalar |
|---|---|
| Önerilir | Lojistik regresyon, SVM, AdaBoost |
| Orta | KNN, Random Forest, BP sinir ağı |
| Önerilmez | C4.5, Naive Bayes |

Makaledeki karar ağaçlarına bu veri setinin 26 meta özelliği verildiğinde SVM önerilir, Random Forest orta ve C4.5 önerilir çıkmıştır. Yani SVM ve Random Forest için iki yaklaşım örtüşmüş, C4.5 için ayrışmıştır. Deneyde C4.5 daha düşük performans göstermiştir. Bunun nedeni, sonucun veri setine özgü istatistiksel yapıya bağlı olarak değişebilmesi olabilir. Makale de bunu belirtir. Makalenin karar ağaçları 130-140 farklı veri setiyle kurulmuştur ve bu veri seti o genellemeye uymamış olabilir.

Sunanın vardığı sonuçlar (ekrandan, 02:10:00):

- Makaledeki metodoloji yeniden uygulanmış ve meta özellik temelli karar mekanizması deneysel olarak test edilmiştir.
- Meta özellik tabanlı algoritma seçimi güçlü bir rehberdir.
- Nihai karar deneysel performansla birlikte verilmelidir.
- Teorik ve pratik sonuçlar birlikte değerlendirildiğinde tıbbi karar destek sistemleri için daha güvenilir model seçimi mümkündür.

Sunan makalenin iki eksiğini de belirtti. Birincisi, doğruluk, bellek ve çalışma süresinin uygunluğa ayrı ayrı katkısı analiz edilmemiştir. İkincisi, veri ön işleme adımlarından pek söz edilmemiştir.

### 8.5 Hocanın Değerlendirmesi

Hoca, modellerin başarımlarının veri setine bağlı olarak farklılık gösterdiğini ve sunanın da bunu gördüğünü söyledi. 140 veri seti için ortak başarı gösteren bir kural koymak kolay değildir. Bir veri setine uyan bir diğerine uymayabilir.

## 9. Su Kalitesi Sınıflandırması ve Stacking

### 9.1 Problem ve Veri

Dünyadaki tatlı su oranı azdır. Kullanılabilir ve kullanılamaz suyu ayırt etmek için eskiden ilkel yöntemler kullanılırken artık yapay zekâ ile daha modern yöntemlere geçilmektedir. Makalede 9 yıllık bir dönemde toplanan 1679 su numunesi kullanılmıştır. Sınıflandırma, su kalitesi indeksi (WQI) temel alınarak yapılır.

Kullanılan temel parametreler çözünmüş oksijen, pH, iletkenlik, nitrat, biyolojik oksijen ihtiyacı (BOD) ve koliform bakterileridir (ekrandan, 02:15:00). Slayttaki tablolar şunlardır:

| Parametre | İzin verilen sınır |
|---|---|
| Çözünmüş oksijen (mg/L) | 10 |
| pH | 8.5 |
| İletkenlik (µS/cm) | 1000 |
| Nitrat (mg/L) | 45 |
| Biyolojik oksijen ihtiyacı (mg/L) | 5 |
| Fekal koliform (/100 mL) | 100 |
| Toplam koliform (/100 mL) | 1000 |

| WQI aralığı | Sınıf |
|---|---|
| %0-25 | Temiz (clean) |
| %26-50 | Temiz olmayan (unclean) |
| %56-75 | Kirli (polluted) |
| %76-100 | Çok kirli (highly polluted) |

<!-- BELİRSİZ: Slayttaki tabloda üçüncü aralık "56-75 %" yazıyor; büyük olasılıkla 51-75 olmalıdır (yazım hatası). -->

Slaytta literatürden bir Türkiye örneği de verilmiştir: Gala Gölü (Edirne) üzerine yapılan çalışmalarda uydu görüntüleri ve PCA kullanılmıştır. Çalışmanın hedefi çok sayıda sınıflandırıcıyı kıyaslayıp stacking ile birleştirerek, donanım üzerine kurulabilecek en yüksek doğruluklu modeli bulmaktır.

### 9.2 Yöntem

Ön işlemede önce ham veri temizlenir, sonra numuneler WQI standartlarına göre etiketlenir. Tablodaki bazı sınıflarda veri çok seyrek olduğu için SMOTE ile sentetik örnekler eklenmiş ve dengesizlik giderilmiştir. Ardından yedi tekil modelle çok sınıflı (4 kalite sınıfı) sınıflandırma yapılır. En son bu modellerin üzerine bir meta öğrenici (stacking) kurulur. Başarı doğruluk, F1, kesinlik, recall ve ROC eğrileriyle ölçülmüştür. Doğrulamada üç kez tekrarlanan 10 katlı çapraz doğrulama kullanılmıştır. Veri on parçaya bölünür, dokuzuyla eğitilip biriyle test edilir ve bu işlem üç kez tekrarlanır. Böylece toplam 10 × 3 = 30 çalıştırma yapılır. Eğitim/test oranı %75/%25'tir.

Modeller ve sunumda verilen açıklamalar:

- XGBoost (Extreme Gradient Boosting): tek güçlü bir tahminci yerine birbirinin hatasını düzelten ardışık ağaçlar kurar. Sunumdaki benzetme şöyledir: hedef 100 iken birinci model 80 der, hata 20'dir. İkinci model bu hatayı analiz eder ve 15 tahmin eder. Toplam 80 + 15 = 95 olur ve hata 5'e iner. Yüksek hızı ve işlem gücü nedeniyle seçilmiştir.
- CatBoost: adı "categorical boosting"ten gelir. Kategorik verileri işlemede çok etkilidir ve sayısal olmayan veriyi rakiplerinden hızlı işler.
- Random Forest: tek bir karar mekanizması yerine birden fazla ağacın oluşturduğu bir topluluk öğrenmesi yöntemidir. Tek karar ağacının hata riskini azaltır. Veri ölçekleme gerektirmediği için esnektir, ama büyük veri setlerinde maliyeti yüksektir.
- Çok katmanlı algılayıcı (MLP) (ekrandan, 02:20:00): insan beynindeki nöronların çalışmasını taklit eder. Girdi katmanına su parametreleri girer. Gizli katmanda veriler işlenir ve öznitelikler çıkarılır. Çıktı katmanı suyun temiz ya da kirli olduğuna karar verir. Sistem tahmin ile gerçek sonuç arasındaki hataya bakar ve geriye dönerek ağırlıkları günceller. Ağırlıklar hangi su parametresinin kirlilik üzerinde daha etkili olduğunu belirler. Slayttaki model: $Y_k=f_k\left(\sum_{j=1}^{m}W_{jk}\, f_j\left(\sum_{i=1}^{n}X_iW_{ij}\right)\right)+W_0$.
- SVM: yüksek boyutlu veride başarılıdır, ama gürültülü veride performansı düşer.
- Karar ağacı: veriyi soru-cevap mantığıyla böler. Bir ağaç kurma, bir de budama aşaması vardır. <!-- BELİRSİZ: Altyazıda "bir inşa etme, bir de bir doğma süreci" geçiyor; ikinci aşamanın budama olduğu varsayıldı. -->
- Lojistik regresyon: sayısal verilerde doğrusal ilişki arar. Karmaşık su kalitesi verisinde iyi çalışmaz ve makalede karşılaştırma tabanı olarak kullanılmıştır.

### 9.3 Tekil Modellerin Sonuçları

En kötü model %72 doğrulukla lojistik regresyondur. Karar ağacı ve SVM %80-81 civarında kalmıştır. XGBoost ve Random Forest yüksek sonuç vermiş, en iyisi %94 doğrulukla CatBoost olmuştur. Karışıklık matrislerinde köşegen doğru tahminleri gösterir. Lojistik regresyonun matrisinde köşegen dışı hücreler çoktur, yani kirli suya sıkça temiz demiştir. CatBoost'un matrisinde tahminlerin neredeyse hepsi köşegendedir.

ROC eğrisi sol üst köşeye ne kadar yaklaşırsa model o kadar iyidir. Lojistik regresyonun eğrisi aşağıda, CatBoost'unki 1'e yakındır. Kesinlik-recall eğrilerinde ortalama kesinlik (average precision) lojistik regresyonda 0.55, Random Forest'ta 0.84, CatBoost'ta 0.88'dir.

Sunumda ölçütlerin gerekçesi bir örnekle anlatıldı. 50 kirli ve 50 temiz su numunesi varsa veri simetriktir ve doğruluk iyi çalışır. Ama 95 temiz ve 5 kirli numune varsa, her şeye "temiz" diyen bir model %95 doğruluk alır ve hiçbir kirli suyu bulamaz. Bu yüzden makalede yalnız doğruluğa güvenilmemiş, kesinlik, recall ve F1 de eklenmiştir.

### 9.4 Stacking Sonuçları

Stacking'in amacı, yedi modelden en başarılıları seçmek, onların tahminlerini bir havuzda toplamak ve bir meta sınıflandırıcıyla birleştirerek daha başarılı bir sonuç elde etmektir. Böylece her modelin zayıf yanı başka bir modelle kapatılır. Makalenin ana katkısı bu kısımdır. Makaledeki yığınlama sonuçları (ekrandan, 02:25:00):

| Meta sınıflandırıcı | Accuracy | Precision | Recall | F1 |
|---|---|---|---|---|
| Meta lojistik regresyon | 0.6875 | 0.6834 | 0.6875 | 0.6846 |
| Meta SVM | 0.7178 | 0.71965 | 0.71780 | 0.71466 |
| Meta karar ağacı | 1.0 | 1.0 | 1.0 | 1.0 |
| Meta XGBoost | 0.9621 | 0.96215 | 0.96212 | 0.96208 |
| Meta MLP | 1.0 | 1.0 | 1.0 | 1.0 |
| Meta Random Forest | 0.8106 | 0.8108 | 0.8106 | 0.8102 |
| Meta CatBoost | 1.0 | 1.0 | 1.0 | 1.0 |

Meta karar ağacı, meta MLP ve meta CatBoost %100 doğruluk raporlamıştır. Makaleye göre literatürdeki benzer çalışmalar %93-97 civarındadır ve bu çalışma %100'e ulaşan tek model olmuştur. Makalenin gelecek vizyonu, nehir ve göl kenarlarına cihazlar yerleştirerek anlık kirlilik takibi yapmaktır.

### 9.5 Sunanın Bulguları

Sunan makaledeki bir tutarsızlığı fark etmiştir. Meta lojistik regresyonun karışıklık matrisinde doğru tahminlerin toplam tahminlere oranı yaklaşık %84 çıkmaktadır. Oysa makale %68 doğruluk raporlamıştır. Sunana göre bu model için verilen karışıklık matrisi büyük olasılıkla hatalıdır.

Sunanın kendi uygulamasında tekil sınıflandırıcıların sonuçları makaleyle 1-2 puan farkla örtüşmüştür. Örneğin lojistik regresyon için makale %72, sunan %70 bulmuştur. Stacking kısmında ise makale hangi temel modellerin seçildiğini açıklamamıştır. Örneğin en iyi 4 ya da 5 modelin seçileceği söylenir, ama hangileri olduğu söylenmez. Sunan en başarılı 5 modeli seçmiş ve meta lojistik regresyonda makaledeki 0.68 yerine yaklaşık %93 doğruluk elde etmiştir. Boosting algoritmalarında sonuçlar benzerdir.

> **Ek bilgi (derste anlatılmadı):** Bir meta sınıflandırıcının test kümesinde tam 1.0 doğruluk vermesi, çoğu zaman temel modellerin tahminlerinin meta öğreniciye sızıntılı biçimde verildiğini düşündürür. Örneğin temel modeller aynı veride eğitilip aynı verinin tahminleri meta öğreniciye verilmiş olabilir. Doğru stacking'de meta öğrenicinin girdisi, temel modellerin katlar dışı (out-of-fold) tahminlerinden üretilir.

**Soru:** Bu çalışma hangi ülkede yapılmış?
**Cevap:** Sunan büyük olasılıkla Hindistan olduğunu söyledi. Hoca su kalitesine bu kadar özen gösterilmesine şaşırdığını belirtti.

## 10. Örnek Sorular

**Soru 1** (ekrandan, 00:15:00): Gerçek sınıflar $[0,0,0,0,0,0,0,0,1,1,1,1]$, tahminler $[1,1,0,0,0,0,0,0,1,1,1,0]$ olsun (0 = meşru, 1 = dolandırıcılık). Meşru sınıf pozitif alındığında karışıklık matrisini kurun ve MCC'yi hesaplayın.

> **Çözüm (slaytta verildi):** Gerçek meşru 8 örneğin 6'sı meşru, 2'si dolandırıcılık tahmin edilmiştir: $TP=6$, $FN=2$. Gerçek dolandırıcılık 4 örneğin 1'i meşru, 3'ü dolandırıcılık tahmin edilmiştir: $FP=1$, $TN=3$. $\mathrm{MCC}=\dfrac{6\cdot 3-1\cdot 2}{\sqrt{(6+1)(6+2)(3+1)(3+2)}}=\dfrac{16}{\sqrt{1120}}\approx 0.478$. Değer python ile doğrulandı. Slayttaki ölçeğe göre bu orta düzey bir tahmindir.

**Soru 2** (derste sözlü, 00:20:18): Tablosal veride ağaç tabanlı modellerin DNN'lerden iyi çıktığı bir çalışmada kullanılan DNN yöntemleri daha da iyileştirilemez mi?

> **Cevap:** Makale tablosal veri için özel geliştirilmiş TabNet ve NODE gibi modelleri ince ayarla kullanmıştır. Buna rağmen ağaç tabanlı modeller daha başarılıdır. Başka modeller denenebilir, ama derin modellerin yavaşlığı kabul edilen bir dezavantajdır.

**Soru 3** (derste sözlü, 00:20:52): Bir modelin diğerinden 20-30 kat yavaş olduğu söyleniyorsa bu ölçüm eğitim için mi, test için mi yapılmıştır? Hangisi daha önemlidir?

> **Cevap:** Ölçüm eğitim süresi içindir. Hoca, eğitimin bir kez yapıldığını ve asıl önemli olanın test (çalışma zamanı) süresi olduğunu söyledi, çünkü sistemin cevap verme süresini o belirler.

**Soru 4** (derste sözlü, 01:00:54): Federe K-means'te düğümler arasında yalnız küme merkezleri mi paylaşılıyor? Güncelleme nerede yapılıyor?

> **Cevap:** Yalnız küme merkezleri merkez sunucuya gönderilir. Sunucu gelen merkezlerin ortalamasını alarak güncelleme yapar ve güncellenmiş merkezleri yerel düğümlere geri gönderir. Ham hasta verisi hastaneden çıkmaz.

**Soru 5** (derste sözlü, 01:18:35): Kullanılan veri sentetik mi, gerçek dünya verisi mi? Sentetik veri üretilirken nelere dikkat edilmelidir?

> **Cevap:** Makale veriyi gerçek dünya verisi olarak tanıtmıştır, ama verinin kaynağında sentetik olduğu yazmaktadır. Hoca, sentetik veri üretilirken dağılım parametrelerinin verilmesi ve düzgün seçilmesi gerektiğini söyledi. Değişkenlerin düzgün dağılması gerçek hayatta pek mümkün değildir.

**Soru 6** (derste sözlü, 01:47:26): SMOTE'un eğitim/test ayrımından önce uygulanmasının makalenin sonuçlarını şişirdiği söyleniyor. Ama lojistik regresyonda yeniden üretim sonucu makaleyi geçmiş görünüyor. Neden?

> **Cevap:** Sunan farkı kendi öznitelik seçimine bağladı ve makalede lojistik regresyonun diğer modellere göre düşük raporlandığını söyledi. Makale yalnız doğruluk verdiği için karşılaştırma sınırlıdır. Dengesiz veride yalnız doğruluğa bakmak yanıltıcıdır.

**Soru 7** (derste sözlü, 02:11:00): Makaledeki veri setini değil de farklı bir veri setini mi kullandın?

> **Cevap:** Makale tek bir veri setiyle değil, 130-140 veri setiyle kurulmuştur. Sunan bu yaklaşıma uyan en uygun veri seti olarak WDBC'yi seçmiştir. Hoca, bu kadar çok veri seti için ortak geçerli bir kural koymanın kolay olmadığını, birine uyanın diğerine uymayabileceğini söyledi.

## Dersin Toparlaması

Son sunum haftası, dönem boyunca görülen veri madenciliği adımlarının gerçek makalelerde nasıl uygulandığını ve nerede yanlış uygulandığını gösterdi. Tablosal veride ağaç tabanlı modeller (Random Forest, XGBoost, Extra Trees, CatBoost) çoğu sunumda en iyi sonucu verdi. Bunun nedeni, gerçek tablo verisinin keskin ve parçalı karar sınırlarına ağaçların doğal olarak uymasıdır. Dengesiz veride doğruluk yanıltıcıdır. MCC, recall ve F1 gibi ölçütler ve hata maliyetine göre seçilen bir karar eşiği gerekir. Öznitelik seçiminde bilgi kazancı, T-skoru, ki-kare testi, histogram karşılaştırması ve sıralı ileri seçim kullanıldı.

Sunumların çoğunda makalelerin eksikleri de ortaya çıktı: SMOTE'un eğitim/test ayrımından önce uygulanması, sentetik verinin gerçek veri diye sunulması, stacking'de hangi modellerin seçildiğinin raporlanmaması ve karışıklık matrisiyle raporlanan doğruluğun tutarsız olması. Hocanın dönem boyunca tekrarladığı ilke bu sunumlarda da öne çıktı: önce veri iyi analiz edilmeli, ön işleme yalnız eğitim verisine uygulanmalı ve sonuçlar veri setine bağlı olduğu için tek bir veri setinden genel bir hükme varılmamalıdır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
