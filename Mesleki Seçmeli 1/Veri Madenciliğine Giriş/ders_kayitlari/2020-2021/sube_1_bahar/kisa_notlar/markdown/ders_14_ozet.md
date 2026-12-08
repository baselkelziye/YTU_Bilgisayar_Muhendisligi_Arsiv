# Ders 14 Çalışma Özeti: Öneri Sistemleri, İçerik Tabanlı Öneri ve İşbirlikçi Filtreleme

## Genel Konular

- Öneri sistemlerine giriş (recommender systems)
  - Market sepeti analizi bütün müşterilerin alışverişlerinden ortak örüntü çıkarır; öneri sistemleri ise kullanıcının geçmişinden yararlanan **kişiselleştirilmiş** önerilerdir.
  - Kullanım alanları: Amazon, Pandora, Netflix, MovieLens, Google News gibi ürün, müzik, film ve haber platformları.
  - Ders üç bölümde ilerler: genel bakış, içerik tabanlı (content-based) sistemler, işbirlikçi filtreleme (collaborative filtering).
- Kıtlıktan bolluğa ve uzun kuyruk (long tail)
  - Fiziksel mağazada raf alanı (shelf space) kıt bir kaynaktır; web ise ürün bilgisini neredeyse sıfır maliyetle yayar (ekrandan, 00:15:00).
  - Uzun kuyruk grafiğinde x ekseni popülerliğe göre sıralanmış ürünler, y ekseni haftalık satın alma sayısıdır (ekrandan, 00:20:00). Mağaza yalnız soldaki popüler ürünleri satabilir; çevrim içi satış kuyruktaki az satan ürünleri de kapsar.
  - Kuyruğun altında kalan toplam alan, popüler bölgenin alanı kadar ya da ondan büyük olabilir.
  - Seçenek çok olunca müşteri kaybolur; bu yüzden daha iyi filtrelere, yani öneri motorlarına ihtiyaç vardır.
  - "Touching the Void" örneği: yıllarca satmayan bir dağcılık kitabı, yeni çıkan "Into Thin Air" ile ilişkilendirilip önerilince çok satanlara girmiştir.
- Öneri türleri
  - Editoryal ve elle seçilmiş öneriler: favori listeleri, temel ürün listeleri.
  - Basit toplamalar: en popüler 10 ürün, son yüklenenler.
  - Kişiye özgü öneriler: Amazon, Netflix gibi üyelik geçmişine dayanan sistemler.
- Biçimsel model (ekrandan, 00:25:00)
  - $C$ müşteri kümesi, $S$ ürün kümesi, $R$ puan kümesidir. Fayda fonksiyonu $u: C \times S \rightarrow R$.
  - $R$ tam sıralı bir kümedir; örneğin 0-5 yıldız ya da $[0,1]$ aralığında gerçel sayı.
  - Satırları müşteriler, sütunları ürünler olan **fayda (utility) matrisi** çok seyrektir (sparse): her kullanıcı ürünlerin çok azına puan verir.
  - Pratikte matris olarak değil, (kullanıcı, ürün, puan, isteğe bağlı zaman damgası) satırları olarak saklanır.
- Üç temel problem (ekrandan, 00:30:00)
  - Bilinen puanları toplamak, bilinmeyen puanları bilinenlerden tahmin etmek (ekstrapolasyon), tahmin yöntemlerinin başarısını ölçmek.
- Puan toplama (ekrandan, 00:35:00)
  - Açık (explicit): kullanıcıdan puan istenir; az kullanıcı puan verdiği için ölçeklenmez.
  - Örtük (implicit): puan kullanıcı davranışından öğrenilir (inceleme, sepete ekleme, satın alma, ürünü sanal olarak deneme).
- Soğuk başlangıç (cold start) ve üç yaklaşım (ekrandan, 00:40:00)
  - Yeni ürünün puanı, yeni kullanıcının geçmişi yoktur.
  - Yaklaşımlar: içerik tabanlı, işbirlikçi, gizli faktör tabanlı (latent factor based).
- İçerik tabanlı öneri
  - Ana fikir: $x$ kullanıcısına, daha önce yüksek puan verdiği ürünlere benzeyen ürünleri önermek. Başka kullanıcılarla karşılaştırma yoktur.
  - Ürün profilleri (item profile) kurulur: film için aktör, yönetmen, tür; görüntü ve video için meta veri ve etiketler; metin için TF-IDF ya da word2vec özellikleri.
  - Kullanıcı profili, puanlanan ürün profillerinin (gerekirse ağırlıklı) ortalamasıdır; tahmin, kullanıcı profili ile ürün profili arasındaki kosinüs benzerliğiyle yapılır.
- İşbirlikçi filtreleme
  - $x$ kullanıcısına puanları benzeyen $N$ kullanıcı kümesi bulunur; $x$'in puanları bu kullanıcıların puanlarından tahmin edilir.
  - Benzerlik ölçüleri: Jaccard, kosinüs, merkezlenmiş kosinüs (Pearson korelasyonu).
  - Kullanıcı-kullanıcı ve ürün-ürün (item-item) işbirlikçi filtreleme.

## Hocanın Özellikle Vurguladığı Kısımlar

- İçerik tabanlı yaklaşımın en önemli eksiği aşırı uzmanlaşmadır (overspecialization)
  - Sistem, kullanıcının kendi içerik profili dışında hiçbir şey önermez; kullanıcıya yeni bir alan açılmaz (ekrandan, 01:00:00).
  - Diğer eksikler slaytta: uygun özellikleri bulmak zordur (görüntü, film, müzik), insanların birden çok ilgisi olabilir, başka kullanıcıların kalite yargılarından yararlanılamaz, yeni kullanıcı için soğuk başlangıç.
- Puanları kullanıcı ortalamasından çıkarmak (normalizasyon)
  - 0 nötr olur, negatif değer beğenmeme, pozitif değer beğenme anlamına gelir. Hem içerik tabanlı profil ağırlıklarında hem merkezlenmiş kosinüste kullanılır.
- Jaccard benzerliği puanları yok sayar
  - Veri yalnız izledi/izlemedi (0/1) olsaydı uygun olurdu; puanlı veride zengin bilgiyi boşa harcar ve yanlış sonuç verir.
- Düz kosinüs boş gözleri 0, yani olumsuz puan gibi işler
  - Merkezlenmiş kosinüs bu sorunu çözer ve farkı belirginleştirir; bu yüzden daha çok tercih edilir.

## Kısa Tekrar Notları

- Öneri sistemi = kullanıcının geçmişine dayalı kişiselleştirilmiş öneri.
- Uzun kuyruk: çevrim içi satışta az satan ürünlerin toplamı da büyük bir pazardır.
- Fayda matrisi $C \times S$, çok seyrek.
- Puan toplama: açık (sor) ya da örtük (davranıştan öğren).
- Soğuk başlangıç: yeni ürün puansız, yeni kullanıcı geçmişsiz.
- İçerik tabanlı: kullanıcının beğendiğine benzeyen ürün; başka kullanıcı verisi gerekmez; aşırı uzmanlaşma sorunu.
- Kosinüs benzerliği: $\cos\theta = \dfrac{x \cdot i}{\lVert x \rVert \, \lVert i \rVert}$; 1 aynı yön, 0 dik, $-1$ zıt yön.
- Jaccard: ortak puanlanan ürün sayısı / iki kullanıcının toplam puanladığı ürün sayısı.
- Merkezlenmiş kosinüs = Pearson korelasyonu: her satırdan satır ortalaması çıkarılır, sonra kosinüs alınır.
- Tahmin: benzer $k$ kullanıcının puanlarının ortalaması ya da benzerlik ağırlıklı ortalaması.
- Ürün-ürün işbirlikçi filtreleme: aynı mantık, benzerlik ürünler arasında hesaplanır.

## Detaylı Açıklamalar

- **Fayda matrisi.** Satırlar müşteriler ($C_1, C_2, \dots$), sütunlar ürünlerdir ($S_1, \dots, S_n$); $r_{11}$ birinci müşterinin birinci ürüne verdiği puandır. Derste verilen örnekte dört kullanıcı ve dört film vardır; 0-5 yıldız 0-1 aralığına ölçeklenmiştir: 5 yıldız 1, 1 yıldız 0.2 olur. Gerçek sistemlerde milyonlarca ürün ve kullanıcı olduğundan matris neredeyse tamamen boştur ve (kullanıcı, ürün, puan) üçlüleri olarak tutulur.
- **Örtük puan.** Ürün sayfasını açmak ilgi, sepete eklemek daha güçlü ilgi, satın almak beğeni işaretidir; sepetten silmek olumsuz bir işarettir. Bu davranışlardan 0-5 arası bir puan üretilebilir. Hoca, alışveriş merkezinde müşterilerin Wi-Fi sinyalleriyle izlenip mağazalarda ne kadar kaldığının bir ilgi puanına çevrildiği bir uygulamadan ve bir gözlük sitesinde gözlüğü sanal olarak yüze giydirme seçeneğinden örnek verir.
- **İçerik tabanlı örnek 1, Boolean fayda matrisi** (ekrandan, 00:50:00). Ürünler film, tek özellik aktördür; ürün profili her aktör için 0/1 değerli bir vektördür. $x$ kullanıcısı 5 film izlemiştir: 2'sinde A aktörü, 3'ünde B aktörü oynar. Kullanıcı profili ürün profillerinin ortalamasıdır: A için $2/5 = 0.4$, B için $3/5 = 0.6$, izlenmeyen aktörler için 0.
- **İçerik tabanlı örnek 2, yıldız puanları** (ekrandan, 00:55:00). A'nın filmlerine 3 ve 5, B'nin filmlerine 1, 2 ve 4 puan verilmiştir. Kullanıcı ortalaması $15/5 = 3$'tür. Normalize puanlar: A için $0, +2$, profil ağırlığı $(0+2)/2 = 1$; B için $-2, -1, +1$, profil ağırlığı $-2/3$. Bu ağırlıklar, kullanıcının A'yı sevdiğini ve B'yi pek sevmediğini Boolean örnekten daha iyi gösterir.
- **Tahmin.** Kullanıcı profili $x$ ile ürün profili $i$ arasındaki açının kosinüsü benzerlik olarak kullanılır. Açı 0° ise vektörler aynı yöndedir ve kosinüs 1'dir; 90° ise 0'dır; 180° ise $-1$'dir.
- **İçerik tabanlı yaklaşımın artıları.** Başka kullanıcıların verisi gerekmez (bu, izin sorunlarını da önler) ve kullanıcının kendine özgü zevkine göre öneri yapılır. Eksileri yukarıdaki vurgu bölümündedir.
- **İşbirlikçi filtreleme örneği** (ekrandan, 01:20:00). Dört kullanıcının yedi filme verdiği puanlar:

| | HP1 | HP2 | HP3 | TW | SW1 | SW2 | SW3 |
|---|---|---|---|---|---|---|---|
| A | 4 | | | 5 | 1 | | |
| B | 5 | 5 | 4 | | | | |
| C | | | | 2 | 4 | 5 | |
| D | | 3 | | | | | 3 |

  - Sezgi: A ile B'nin tek ortak filmi var ve ikisi de yüksek puan vermiş; A ile C'nin iki ortak filmi var ama puanları zıt. Bu yüzden $sim(A,B) > sim(A,C)$ çıkması beklenir.
  - Jaccard: $sim(A,B) = 1/5$, $sim(A,C) = 2/4$. Sezgiye ters sonuç verir.
  - Kosinüs (boşlar 0): $sim(A,B) = \dfrac{20}{\sqrt{16+25+1}\,\sqrt{25+25+16}} \approx 0.38$, $sim(A,C) \approx 0.32$ (ekrandan, 01:25:00). Sıra doğru, fark küçük.
  - Merkezlenmiş kosinüs: A'nın ortalaması $10/3$; normalize satır $2/3,\ 5/3,\ -7/3$. Sonuç $sim(A,B) = 0.09$, $sim(A,C) = -0.56$ (ekrandan, 01:35:00). Fark belirginleşir; boş gözler "ortalama" sayılır.
- **Puan tahmini** (ekrandan, 01:30:00). $N$, $x$'e en benzer ve $i$ ürününe puan vermiş $k$ kullanıcıdır.
  - Seçenek 1: $\hat r_{xi} = \dfrac{1}{k}\sum_{y \in N} r_{yi}$.
  - Seçenek 2: $\hat r_{xi} = \dfrac{\sum_{y \in N} s_{xy}\, r_{yi}}{\sum_{y \in N} s_{xy}}$, burada $s_{xy} = sim(x,y)$.
  - Tahmini puanı yüksek ürünler kullanıcıya öneri olarak sunulur.
- **Ürün-ürün işbirlikçi filtreleme.** Kullanıcılar yerine ürünler arasındaki benzerlik, kullanıcı puanları üzerinden hesaplanır; tahmin, aynı kullanıcının benzer ürünlere verdiği puanlardan yapılır. Hoca, slayttaki film-kullanıcı matrisiyle iki kullanıcı ya da iki ürün arasında merkezlenmiş kosinüs hesaplamayı alıştırma olarak önerir. <!-- BELİRSİZ: Alıştırma matrisinin değerleri incelenen karelerde görünmüyor. -->

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
