# Ders 11 Çalışma Özeti

## Genel Konular

- Birliktelik kuralları (association rules) ve market sepeti analizi
  - Birliktelik kuralları eğiticisiz (unsupervised) bir yöntemdir; etiketli veri yoktur. Amaç, alışveriş sepetlerinde bir arada sıkça görülen ikili, üçlü ürün gruplarını bulmak ve "X'i alanlar Y'yi de alır" biçiminde kurallar üretmektir.
  - Market sepeti (market basket): bir müşterinin tek bir alışverişte (transaction) satın aldığı ürünlerin kümesidir (ekrandan, 00:25:00).
  - Asıl zorluk ölçektir: derste dört beş transaction'lık örnekler kullanılsa da gerçekte milyonlarca transaction ve çok sayıda ürün vardır; bu yüzden hızlı ve optimize yöntem aranır.
  - Aynı ürünün farklı marka ve ambalajları (örneğin farklı paketlerde satılan çay) ayrı ürün gibi kayıtlıdır; analiz ürün adı düzeyinde yapılacaksa veri tabanında hiyerarşik bir ürün yapısı işi kolaylaştırır.
  - Bulunan kuralların ilginç (interesting) olması, yani deneyimli bir satış çalışanının zaten bildiği kuralların ötesinde ilişkiler ortaya koyması istenir.
- Kullanım alanları (ekrandan, 00:30:00)
  - Mağaza reyon yerleşimi: sık birlikte satılan ürünler yan yana konabilir ya da müşteriyi mağazada daha çok gezdirmek için birbirinden uzağa yerleştirilebilir.
  - Katalog ve web sayfası düzeni; e-ticaret sitelerinde "bu ürünü alanlar şunları da aldı" önerileri. Bu öneriler herkese aynıdır (kişiselleştirilmemiştir).
- Temel kavramlar
  - Ürün kümesi $I = \{i_1, \dots, i_m\}$ mağazadaki bütün ürünlerdir; her transaction $T \subseteq I$'dır.
  - Bir sepette ürünün yalnız olup olmadığına bakılır, adedi kullanılmaz; veri ikili (0/1) bir tabloya dönüştürülebilir (ekrandan, 00:40:00). Bu tablo çok seyrektir (sparse).
  - $k$-itemset: $k$ ürünlük ürün grubu. Itemset support: grubun geçtiği transaction'ların oranı.
  - Kullanıcının verdiği minimum support eşiğinin üstündeki gruplara frequent (large) itemset denir.
  - Kural $X \Rightarrow Y$: $X, Y \subset I$ ve $X \cap Y = \emptyset$.
  - $\text{support}(X \Rightarrow Y) = P(X \cup Y)$; $\text{confidence}(X \Rightarrow Y) = P(Y \mid X) = \dfrac{\text{sup}(X \cup Y)}{\text{sup}(X)}$.
  - Strong rule: hem support hem confidence için verilen minimum eşiklerin üstünde kalan kural.
- Birliktelik kuralı çıkarmanın iki aşaması (ekrandan, 00:45:00)
  - 1. aşama: minimum support'un üstündeki large itemset'leri bulmak (Apriori algoritması).
  - 2. aşama: large itemset'lerden olası kuralları yazıp confidence'ı eşiğin üstünde olanları strong rule olarak seçmek.
- Apriori algoritması
  - İteratif çalışır; her iterasyonda iki adım vardır: aday üretme (candidate generation) ve aday sayma ile seçme (candidate counting and selection).
  - Aday üretme kuralı (ekrandan, 01:05:00): $L_k * L_k = \{X \cup Y \mid X, Y \in L_k,\ |X \cap Y| = k-1\}$.
  - Budama (pruning): $k+1$'lik adayın bütün $k$'lık alt kümeleri $L_k$ içinde olmalıdır; biri bile yoksa aday sayılmadan elenir (ekrandan, 01:10:00).
  - Sayma işlemi her aday için bütün transaction'ları baştan sona taramak demektir; bu yüzden en maliyetli adımdır ve olabildiğince az aday saymak hedeflenir.
- Apriori örneği (ekrandan, 00:50:00): TID 10: A, C, D; 20: B, C, E; 30: A, B, C, E; 40: B, E; minimum support %50 (en az 2 transaction).
  - $C_1$: A 2, B 3, C 3, D 1, E 3 → $L_1 = \{A, B, C, E\}$ (D elenir).
  - $C_2$: AB 1, AC 2, AE 1, BC 2, BE 3, CE 2 → $L_2 = \{AC, BC, BE, CE\}$.
  - $L_2 * L_2$ adayları: ABC, BCE, ACE. Budamada ABC (AB yok) ve ACE (AE yok) elenir; $C_3 = \{BCE\}$, sayım 2 → $L_3 = \{BCE\}$ (%50).
- Kural üretme (ekrandan, 01:40:00)
  - $\{B, C\} \Rightarrow \{E\}$: confidence $= \text{sup}(BCE)/\text{sup}(BC) = 50/50 = \%100$ → strong rule.
  - $\{B\} \Rightarrow \{C, E\}$: confidence $= \text{sup}(BCE)/\text{sup}(B) = 2/3 \approx \%66$ → %80 eşiğinde zayıf (weak) kural.
  - Confidence hesaplanırken yeniden sayım yapılmaz, $L_2$ ve $L_3$ tablolarındaki sayımlar kullanılır.
- Itemset lattice diyagramı ve sayma sayısı (ekrandan, 01:50:00)
  - Apriori olmadan beş ürünün bütün alt kümeleri sayılır: $5 + 10 + 10 + 5 + 1 = 31$ sayma.
  - Apriori ile: $5 + 6 + 3 = 14$ (budamasız), budamayla $5 + 6 + 1 = 12$ sayma.
- Öneri sistemleri (recommendation systems)
  - Market sepeti analizi tüm müşteri kitlesine aynı öneriyi yapar; öneri sistemleri kişinin kendi beğenilerine göre kişiye özel öneri yapar. Slaytlar Stanford'un veri madenciliği dersinden alınmıştır.
  - Long tail (ekrandan, 02:00:00): fiziksel mağaza raf alanı sınırlı olduğu için yalnız popüler ürünleri satar; çevrimiçi ortamda neredeyse sıfır maliyetle bütün ürünler sergilenebilir. Az satılan çok sayıdaki ürünün toplam satışı popüler ürünlerinkini geçebilir. Çok seçenek daha iyi filtre gerektirir; örnek: "Into Thin Air" kitabının önerilerle eski "Touching the Void" kitabını çok satanlara taşıması.
  - Öneri türleri: elle hazırlanan listeler (editör favorileri), basit toplu listeler (en çok satan 10 ürün), kişiye özel (tailored) öneriler (Amazon, Netflix gibi).
  - Model: $C$ müşteri kümesi, $S$ (ya da $I$) ürün kümesi; utility (rating) matrisi $C \times S$ boyutludur, değerler örneğin 0-5 arası puan ya da 0-1 arasına normalize puandır (ekrandan, 02:05:00). Matris çok seyrektir.
  - Puan toplama (ekrandan, 02:10:00): açık (explicit) yolla kullanıcıya puan sordurmak (çoğu kullanıcı puan vermez, ölçeklenmez) ya da örtük (implicit) yolla davranıştan puan çıkarmak (ürünü inceleme, favoriye ekleme, sepete ekleme, satın alma).
  - Derste iki yaklaşım işlendi: content-based ve collaborative filtering.
- Content-based öneri
  - Kullanıcının yalnız kendi geçmiş tercihleri kullanılır; diğer kullanıcılara bakılmaz. Kullanıcının beğendiği ürünlerin ortak özellikleri (item profile) bulunur ve bu özelliklere sahip başka ürünler önerilir (ekrandan, 02:20:00).
  - Item profile özellik kümesidir: film için yazar, yönetmen, başlık, oyuncular; görüntü/video için metadata ve etiketler; metin için TF-IDF.
  - Boolean utility matrix örneği (ekrandan, 02:25:00): kullanıcı 5 film izlemiş, 2'sinde A, 3'ünde B oyuncusu var → A'nın ağırlığı $2/5 = 0{,}4$, B'nin ağırlığı $3/5 = 0{,}6$.
  - Yıldızlı puanlarla: A'nın filmlerine 3 ve 5, B'nin filmlerine 1, 2 ve 4 puan; kullanıcı ortalaması $15/5 = 3$. Normalize puanlar A için 0 ve +2, B için −2, −1 ve +1; profil ağırlığı normalize puanların ortalamasıdır.
  - Tahmin: $U(x, i) = \cos\theta = \dfrac{x \cdot i}{\lVert x \rVert \lVert i \rVert}$ (ekrandan, 02:30:00). Açı küçüldükçe benzerlik artar; değer +1 (en benzer) ile −1 (en benzemez) arasındadır.
  - Avantajlar: diğer kullanıcıların verisi gerekmez, kişinin kendi beğenisine göre öneri yapılır.
  - Dezavantajlar: uygun öz nitelik bulmak zordur (özellikle müzikte), kullanıcının profili dışına çıkan öneri yapılmaz, kişinin birden çok ilgi alanı olabilir, yeni kullanıcı için soğuk başlangıç (cold start) sorunu vardır.
- Collaborative filtering (işbirlikçi filtreleme)
  - X kullanıcısının tercihleri bilinir; rating matrisi içinde X'e en benzeyen $N$ kullanıcı bulunur; bu kullanıcıların yüksek puan verdiği ama X'in henüz görmediği ürünler önerilir.
  - Benzerlik örneği (ekrandan, 02:40:00): HP1-3, TW, SW1-3 filmleri; A: HP1 4, TW 5, SW1 1; B: HP1 5, HP2 5, HP3 4; C: TW 2, SW1 4, SW2 5; D: HP2 3, SW3 3. Sezgi: A, B'ye C'den daha çok benzemelidir.
  - Jaccard: $|r_A \cap r_B| / |r_A \cup r_B|$; $\text{sim}(A,B) = 1/5$, $\text{sim}(A,C) = 2/4$. Puan değerlerini yok saydığı için sezgiyle çelişir.
  - Kosinüs: $\text{sim}(A,B) = 0{,}38$, $\text{sim}(A,C) = 0{,}32$ (ekrandan, 02:45:00). Doğru sırada ama fark küçük; boş puanlar 0 alındığı için negatif puan gibi davranır.
  - Centered cosine (Pearson korelasyonu): her kullanıcının puanlarından kendi ortalaması çıkarılır, sonra kosinüs hesaplanır. $\text{sim}(A,B) = 0{,}09$, $\text{sim}(A,C) = -0{,}56$ (ekrandan, 02:50:00). Boş puanlar "ortalama" sayılır; sert ve cömert puan verenler dengelenir.
  - Puan tahmini (ekrandan, 02:55:00): $N$, X'e en benzer ve $i$'yi puanlamış $k$ kullanıcı. Seçenek 1: $r_{xi} = \frac{1}{k}\sum_{y \in N} r_{yi}$. Seçenek 2: $r_{xi} = \dfrac{\sum_{y \in N} s_{xy}\, r_{yi}}{\sum_{y \in N} s_{xy}}$, $s_{xy} = \text{sim}(x,y)$.
  - User-based CF kullanıcılar arası benzerlik hesaplar; item-item CF aynı matriste ürünler arası benzerlik hesaplar (matrisin transpozu üzerinden).

## Hocanın Özellikle Vurguladığı Kısımlar

- Sayma maliyeti
  - Apriori'de her aday için bütün transaction'lar taranır. Gereksiz saymadan kaçınmak ve budama gibi optimizasyonları kullanmak algoritmanın temel amacıdır; örneklerdeki dört satırı dört bin ya da milyon satır olarak düşünmek gerekir.
- Bir sepette yalnız ürünün varlığına bakılır
  - Kaç adet alındığı önemli değildir; veri ikili tabloya dönüştürülür.
- Aday üretme kuralı ve budama
  - $L_k * L_k$'da birleşen iki kümenin tam $k-1$ ortak elemanı olmalıdır; $L_3$'ten $C_4$ üretilirken bu sayı 2'dir. Budamada adayın bir alt kümesi bile $L_k$'da yoksa aday sayılmaz.
- Itemset'te sıra önemsizdir
  - AB ile BA aynı ürün grubudur.
- Content-based yöntem kullanıcıyı kendi profiline hapseder
  - Yeni keşiflere kapalıdır; bu, hocanın en önemli bulduğu dezavantajdır.
- Collaborative filtering'de esas kullanılan ağırlıklı ortalamadır (Seçenek 2)
  - Her benzer kullanıcının puanı X ile benzerliği oranında ağırlıklandırılır.
- Centered cosine en mantıklı benzerlik ölçüsüdür
  - Jaccard puanı yok sayar, düz kosinüs boşları negatif puan gibi algılar.

## Kısa Tekrar Notları

- Birliktelik kuralları eğiticisizdir; ürünün adedi değil varlığı kullanılır.
- support$(X \Rightarrow Y) = P(X \cup Y)$, confidence$(X \Rightarrow Y) = \text{sup}(X \cup Y)/\text{sup}(X)$.
- Strong rule: support ve confidence ikisi de eşiğin üstünde.
- İki aşama: Apriori ile large itemset bulma, sonra kural üretme ve confidence ile eleme.
- Apriori adımları: aday üret → (budama) → say → seç.
- Aday üretme: $X \cup Y$, $|X \cap Y| = k-1$.
- Budama: adayın her $k$'lık alt kümesi $L_k$'da olmalı.
- Örnek sonuç: $L_1 = \{A,B,C,E\}$, $L_2 = \{AC, BC, BE, CE\}$, $L_3 = \{BCE\}$.
- $BC \Rightarrow E$: %100 (strong); $B \Rightarrow CE$: 2/3 (%80 eşiğinde weak).
- Lattice: Apriori'siz 31, Apriori ile 14 (budamasız) / 12 (budamalı) sayma.
- Content-based: yalnız kullanıcının kendi profili; item profile + user profile + kosinüs.
- Collaborative filtering: benzer kullanıcıların puanları; Jaccard < kosinüs < centered cosine (Pearson).
- Tahmin: düz ortalama ya da benzerlik ağırlıklı ortalama.
- User-based ve item-item CF.

## Detaylı Açıklamalar

- Apriori'nin mantığı
  - Algoritma önce tekli ürünleri sayar, minimum support'un altındakileri atar. Kalan tekli ürünlerin ikili kombinasyonlarını aday yapar ve sayar. Üçüncü iterasyonda $L_2 * L_2$ ile üçlü adaylar üretilir. Örnekte AC ve BC'den (ortak eleman C) ABC, AC ve CE'den ACE, BC ve BE'den BCE çıkar; AC ile BE'nin ortak elemanı olmadığı için onlardan aday çıkmaz. Budamada ABC'nin alt kümesi AB ve ACE'nin alt kümesi AE $L_2$'de bulunmadığından bu adaylar hiç sayılmaz; yalnız BCE sayılır ve 2 transaction'da bulunduğu için seçilir. Bir iterasyonda hiç large itemset kalmazsa o boyutta sık ürün grubu yoktur; mutlaka bulunması isteniyorsa minimum support düşürülmelidir.
- $C_4$ üretimi (sözlü örnek)
  - $L_3$ = {ABC, BCE, ACE} olsaydı, her çiftin iki ortak elemanı olduğu için hepsi ABCE'yi üretirdi; sonra ABCE'nin üçlü alt kümelerinin $L_3$'te olup olmadığına bakılarak budama yapılırdı. Gerçek örnekte $L_3$ tek elemanlı olduğu için dördüncü iterasyon yoktur.
- Kural üretme
  - $L_3 = \{BCE\}$'den yazılan her kural için confidence, daha önceki sayım tablolarından hesaplanır. $BC \Rightarrow E$ için pay sup(BCE) = %50, payda sup(BC) = %50, sonuç %100. $B \Rightarrow CE$ için pay sup(BCE) = %50, payda sup(B) = %75, sonuç 2/3. Eşik %80 ise ilk kural güçlü, ikincisi zayıftır.
- Öneri sistemlerinde puan toplama ve normalizasyon
  - Kullanıcıların çoğu puan vermediği için puan, inceleme, favoriye ekleme, sepete ekleme gibi davranışlardan dolaylı olarak üretilebilir. Kullanıcıların puan verme alışkanlıkları farklıdır (kimi hep düşük, kimi hep yüksek puan verir); bu yüzden kullanıcı ortalamasını çıkararak normalize etmek önemlidir.
- Benzerlik ölçülerinin karşılaştırılması
  - A ve B'nin ortak izlediği tek film (HP1) ikisinin de yüksek puan verdiği filmdir; A ve C'nin ortak iki filmi vardır ama puanları ters yöndedir (5'e 2, 1'e 4). Jaccard yalnız varlığa baktığı için A'yı C'ye daha benzer bulur. Düz kosinüs boş hücreleri 0 aldığı için bunları en kötü puan gibi işler ve farkı az gösterir: $\lVert r_A \rVert^2 = 16 + 25 + 1 = 42$, $\lVert r_B \rVert^2 = 25 + 25 + 16 = 66$, $r_A \cdot r_B = 4 \cdot 5 = 20$, $20/\sqrt{42 \cdot 66} \approx 0{,}38$. Centered cosine'de ortalamalar A için $10/3$, B için $14/3$, C için $11/3$, D için 3'tür; normalize puanlarla $\text{sim}(A,B) \approx 0{,}09$, $\text{sim}(A,C) \approx -0{,}56$ çıkar ve sezgi doğru yakalanır.
  - Ders sonrası not: Hoca derste A ile C benzerliğini 0,56 olarak okudu; slaytta ve hesapta değer −0,56'dır. Hoca ayrıca kosinüs benzerliği için bir yerde "0'a ne kadar yakınsa o kadar benzer" dedi; doğrusu, kendi verdiği tanımla da uyumlu olarak 1'e ne kadar yakınsa o kadar benzerdir.
- Item-item CF
  - Slaytta filmler satırlarda, kullanıcılar sütunlardadır (matrisin transpozu); film 1'in kullanıcı 5 tarafından alacağı puan, film 1'e en benzer iki filmin ($|N| = 2$) kullanıcı 5'ten aldığı puanların benzerlik ağırlıklı ortalamasıyla tahmin edilir (ekrandan, 03:00:00). Hoca bu örneği öğrencilerin kodlayarak denemesini önerdi.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
