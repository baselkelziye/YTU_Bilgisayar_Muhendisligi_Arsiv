# Ders 3 Çalışma Özeti

## Genel Konular

- Önceki dersin kısa tekrarı: kümeleme yöntemleri
  - Bölümleme tabanlı (partition-based) yöntemler: k-means ve k-medoids. k-means'te $K$ küme sayısıdır ve kullanıcı tarafından verilir. Başlangıç merkezleri rastgele seçilir, merkezlerin veri noktalarından biri olması gerekmez. Her iterasyonda noktalar en yakın merkeze atanır, sonra merkezler (centroid) yeniden hesaplanır.
  - Hiyerarşik kümeleme: aşağıdan yukarı (bottom-up) ya da yukarıdan aşağı (top-down) yaklaşımlar, kümeler arası uzaklığın dört farklı tanımıyla.
  - Bu derste üçüncü grup olan yoğunluk tabanlı (density-based) kümeleme işlendi.
- Yoğunluk tabanlı kümeleme
  - Uzaklığa dayalı yöntemlerde iç içe geçmiş (konkav) kümelerin uç noktaları, yoğun oldukları kümeye değil uzaklık olarak daha yakın olan merkeze atanabilir.
  - Yoğunluk tabanlı yöntemler birbirine yakın, yoğun bölgelerdeki örneklerin küme oluşturmasını ister.
  - Slayttaki temel özellikler (ekrandan, 00:05:00): keyfi şekilli kümeleri bulur, gürültüyle başa çıkar, veri üzerinden tek geçişte (one scan) çalışabilir, sonlanma koşulu olarak yoğunluk parametrelerine ihtiyaç duyar.
- DBSCAN (Density-Based Spatial Clustering of Applications with Noise)
  - Yoğunluk: belirli bir yarıçap (Eps) içindeki nokta sayısı (ekrandan, 00:10:00).
  - Çekirdek nokta (core point): Eps yarıçapı içinde en az MinPts kadar nokta bulunan nokta; kümenin iç kısmındaki noktalardır.
  - Sınır noktası (border point): Eps içinde MinPts'ten az nokta vardır, ama bir çekirdek noktanın komşuluğundadır.
  - Gürültü noktası (noise point): ne çekirdek ne sınır olan nokta.
  - Algoritma: önce bütün noktalar çekirdek, sınır ya da gürültü olarak etiketlenir; gürültüler atılır; bir çekirdek noktadan başlanıp Eps içindeki çekirdek noktalar eklenerek küme büyütülür; büyüme durunca Eps içinde kalan sınır noktaları kümeye eklenir; sonra kümelenmemiş başka bir çekirdek noktadan yeni küme başlatılır.
  - Küme sayısı önceden verilmez, algoritma kendisi bulur.
- DBSCAN'in iyi ve kötü çalıştığı durumlar
  - Gürültüye dayanıklıdır, farklı şekil ve boyuttaki kümeleri bulabilir (ekrandan, 00:20:00).
  - Kümelerin yoğunlukları çok farklıysa tek bir Eps ve MinPts çifti bütün kümeleri doğru ayıramaz.
- Eps ve MinPts'in belirlenmesi
  - Her noktanın $k$. en yakın komşusuna uzaklığı hesaplanır, sıralanıp grafiği çizilir (ekrandan, 00:30:00).
  - Grafikte keskin kırılmanın olduğu uzaklık Eps olarak, $k$ değeri MinPts olarak seçilir. Slayttaki 4. en yakın komşu grafiğinde kırılma yaklaşık 10 civarındadır.
  - MinPts için farklı $k$ değerlerinin (örneğin 5, 10, 15, 20) grafikleri karşılaştırılıp kırılmanın belirgin olduğu değer seçilir.
- DBSCAN sayısal örneği (MinPts = 3, Eps = 1,5, Öklid uzaklığı)
  - (1,1), (1,2), (2,1), (2,2), (3,2) çekirdek; (4,1) sınır; (5,1) gürültü.
  - <!-- BELİRSİZ: örnek slaytının karesi yok; veri noktaları altyazıdan alındı. Altyazıda 8 nokta olduğu söyleniyor, sekizinci nokta anlaşılamadı. -->
- Grafik tabanlı kümeleme (dinamik modelleme)
  - Küme içi benzerlik yüksek, kümeler arası fark büyük olacak şekilde kümeler dinamik olarak birleştirilir.
  - Önce k-NN seyrek grafiği kurulur (1-NN, 2-NN, ... kenarları), grafik küçük alt grafiklere bölünür, sonra birbirine benzeyen alt grafikler birleştirilir. Bu yüzden hiyerarşik bir yöntemdir.
  - Slayttaki gözlem (ekrandan, 00:35:00): yalnız yakınlığa (closeness) bakan birleştirme şemaları (a) ve (b) kümelerini, yalnız ortalama bağlantıya (average connectivity) bakan şemalar (c) ve (d) kümelerini birleştirir.
- Kümeleme değerlendirmesi
  - Üç tür ölçü (ekrandan, 00:40:00): dış (external, gözetimli; uzman bilgisi ya da gerçek etiketlerle karşılaştırma), iç (internal, gözetimsiz; kümelerin ne kadar ayrık ve kompakt olduğu), göreli (relative, aynı algoritmanın farklı parametrelerle elde edilen sonuçlarını karşılaştırma).
  - Uyum (cohesion): küme içindeki elemanların birbirine yakınlığı; SSE (hata kareleri toplamı) ile ölçülür.
  - Ayrılık (separation): kümelerin birbirinden ne kadar ayrık olduğu; BSS (kümeler arası kareler toplamı) ile ölçülür.
  - Yakınlık grafiği (proximity graph) yaklaşımı: uyum küme içindeki nokta çiftleri arasındaki uzaklıkların, ayrılık farklı kümelerdeki nokta çiftleri arasındaki uzaklıkların toplamıdır; daha yavaştır.
  - Siluet katsayısı (silhouette coefficient): uyum ve ayrılığı tek bir ölçüde birleştirir.
  - Benzerlik/yakınlık matrisi ile korelasyon ve görsel doğrulama.
- Küme sayısının seçimi
  - $K$ değiştirilerek SSE çizilir; kırılmanın olduğu ve sonrasında SSE'nin fazla değişmediği nokta seçilir.
  - $K$ değiştirilerek siluet katsayısı çizilir; en yüksek değer veren $K$ tercih edilir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Kümelemede özellikler mutlaka normalize edilmeli
  - Bir özellik 0-100, diğeri 100.000-1.000.000 aralığındaysa uzaklık hesabını farklı etkiler. DBSCAN uzaklığa dayandığı için normalizasyon burada da önemlidir.
- Rastgele başlangıç noktası çekirdek noktalardan seçilir
  - Bir öğrencinin sorusu üzerine: gürültü noktasından başlanırsa küme büyütülemez, çünkü komşu sayısı MinPts'ten az kalır.
- DBSCAN'in zayıf yanı farklı yoğunluklardaki kümelerdir
  - Tek bir yarıçap ve MinPts değeri farklı yoğunluktaki kümeleri birlikte kapsayamaz.
- Dış değerlendirme pek kullanılmaz
  - Elimizde etiket olsaydı kümeleme değil, baştan sınıflandırma yapardık.
- Siluet katsayısının 1'e yakın olması iyidir
  - Küme içi ortalama uzaklık ($a$) küçük, en yakın başka kümeye ortalama uzaklık ($b$) büyük demektir.
- Sonuçları yorumlamak gerekir
  - Kümeleme sonrası her kümedeki örneklere bakılıp kümeler anlamlandırılmalıdır (hocanın örneğinde arazi verisinde tarım, sulak alan ve orman bölgeleri gibi). <!-- BELİRSİZ: altyazıda örneğin veri türü bozuk yazılmış ("eylül müşterilerle"); büyük olasılıkla uydu/arazi verisi. -->

## Kısa Tekrar Notları

- DBSCAN iki parametre ister: Eps (yarıçap) ve MinPts (en az nokta sayısı).
- Çekirdek: Eps içinde en az MinPts nokta. Sınır: çekirdek değil ama bir çekirdeğin Eps komşuluğunda. Gürültü: ikisi de değil.
- Gürültüler kümelere katılmaz; DBSCAN gürültüye dayanıklıdır.
- Küme sayısını DBSCAN kendisi belirler.
- Eps ve MinPts: $k$. en yakın komşu uzaklığı grafiğindeki kırılma noktası.
- Farklı yoğunluklu kümelerde DBSCAN zorlanır.
- SSE küçük olsun (uyum), BSS büyük olsun (ayrılık); $\text{BSS} + \text{SSE}$ sabittir.
- Siluet: $s = 1 - a/b$ ($a < b$ iken); 1'e yakın olması iyidir.
- Küme sayısı seçimi: SSE grafiğinde dirsek, siluet grafiğinde tepe noktası.

## Detaylı Açıklamalar

- **DBSCAN'in mantığı.** Uzaklığa dayalı yöntemlerde her nokta en yakın merkeze atanır. İki küme iç içe geçmiş ve yoğun olsa bile bir kümenin uçlarındaki noktalar diğer kümenin merkezine daha yakın olabilir ve yanlış kümeye düşer. DBSCAN noktaları merkeze uzaklığa göre değil, çevrelerindeki yoğunluğa göre gruplar. Yoğun bölgeler birbirine Eps adımlarıyla bağlanarak büyür. Bu sayede keyfi şekilli kümeleri bulur ve yoğun bölgelere bağlanamayan noktaları gürültü olarak dışarıda bırakır. Hızlı varyantları (hoca "faster DBSCAN" gibi varyantlardan söz etti) günümüzde de çok kullanılır.
- **Nokta türlerinin slayt örneği (ekrandan, 00:15:00).** Eps = 1, MinPts = 4 verilmiştir. Bir noktanın 1 yarıçaplı dairesi içinde kendisiyle birlikte 5 nokta bulunduğu için o nokta çekirdektir. Başka bir noktanın dairesinde kendisiyle 3 nokta vardır, 4'ü sağlamaz; ama çekirdek noktanın dairesi içinde kaldığı için sınır noktasıdır. Üçüncü noktanın dairesinde yalnız 2 nokta vardır ve hiçbir çekirdeğin dairesinde değildir; bu gürültü noktasıdır.
- **Algoritmanın adımları.**
  - Bütün noktalar Eps dairesindeki nokta sayısına göre çekirdek, sınır ya da gürültü diye etiketlenir.
  - Gürültü noktaları elenir.
  - Herhangi bir çekirdek noktadan başlanır; Eps içindeki çekirdek noktalar kümeye eklenir; eklenen her noktanın Eps komşuluğundaki çekirdekler de eklenir. Slayttaki ifadeyle Eps mesafesindeki çekirdek noktalar arasına kenar konur ve bağlı bileşenler küme olur.
  - Eklenecek çekirdek kalmayınca, Eps mesafesinde bir çekirdeğe yakın olan sınır noktaları kümeye eklenir.
  - Kümede olmayan başka bir çekirdek noktadan başlanıp aynı işlem tekrarlanır.
- **Eps ve MinPts seçimi (ekrandan, 00:30:00).** Bir kümedeki noktaların $k$. en yakın komşuları yaklaşık aynı uzaklıktadır, gürültü noktalarınınki ise daha uzaktadır. Slayttaki grafikte yaklaşık 3000 nokta 4. en yakın komşu uzaklığına göre sıralanmıştır. Yaklaşık 2700-2800 noktaya kadar uzaklık yavaşça 10 civarına çıkar, sonra birden çok hızlı artar. Bu kırılma Eps için uygun değeri verir; $k = 4$ de MinPts olarak alınır. MinPts'i bulmak için farklı $k$ değerlerinin (3., 4., 5., 6., 7. en yakın komşu ya da 5, 10, 15, 20 gibi) grafiklerine bakılıp kırılmanın belirgin olduğu değer seçilir.
- **Sayısal örnek (MinPts = 3, Eps = 1,5).** Uzaklıklar Öklid uzaklığıdır; komşu sayısına noktanın kendisi dahil edilmez (derste sayım bu şekilde yapıldı).
  - (1,1): (1,2) ve (2,1) ile uzaklık 1, (2,2) ile $\sqrt{2} \approx 1{,}41$; (3,2) ile $\sqrt{5}$ ve diğerleri 1,5'ten büyük. 3 komşu, çekirdek.
  - (1,2): (1,1) ve (2,2) ile 1, (2,1) ile $\sqrt{2}$. 3 komşu, çekirdek.
  - (2,1), (2,2), (3,2) de en az 3 komşuya sahiptir, çekirdektir.
  - (4,1): yalnız (3,2) ($\sqrt{2}$) ve (5,1) (1) komşu; 2 komşu, çekirdek değil. (3,2) çekirdeğinin komşuluğunda olduğu için sınır noktası.
  - (5,1): yalnız (4,1) komşu; çekirdek değil ve hiçbir çekirdeğin komşuluğunda değil, gürültü.
  - Komşu sayıları python ile kontrol edildi. <!-- BELİRSİZ: örnek slaytı karelerde yok; noktalar altyazıdan alındı, altyazıya göre sekizinci bir nokta da var ama değeri anlaşılamadı. -->
  - Hoca, noktalar bir eksene göre sıralıysa bir noktadan sonrasının uzaklığına bakmaya gerek olmadığını, hızlı DBSCAN varyantlarının bu tür optimizasyonlar yaptığını söyledi.
- **Uyum ve ayrılık örneği (ekrandan, 00:45:00).** Tek boyutta 1, 2, 4, 5 noktaları, genel merkez $m = 3$.
  - $K = 1$: $\text{SSE} = (1-3)^2 + (2-3)^2 + (4-3)^2 + (5-3)^2 = 10$, $\text{BSS} = 4 \times (3-3)^2 = 0$, toplam 10.
  - $K = 2$ ($m_1 = 1{,}5$, $m_2 = 4{,}5$): $\text{SSE} = (1-1{,}5)^2 + (2-1{,}5)^2 + (4-4{,}5)^2 + (5-4{,}5)^2 = 1$, $\text{BSS} = 2 \times (3-1{,}5)^2 + 2 \times (4{,}5-3)^2 = 9$, toplam 10.
  - Ders sonrası not: hoca iki durumda da toplam 10 çıktığı için sayısal bir fark yok gibi göründüğünü söyledi. Slaytta da yazdığı gibi $\text{BSS} + \text{SSE}$ her zaman sabittir (toplam kareler toplamı); karşılaştırma SSE ve BSS'nin kendisiyle yapılır. $K = 2$'de SSE 10'dan 1'e düşmüş, BSS 0'dan 9'a çıkmıştır, yani iki küme daha iyidir.
- **Siluet katsayısı (ekrandan, 00:50:00).** Tek bir nokta $i$ için $a$ = $i$'nin kendi kümesindeki noktalara ortalama uzaklığı, $b$ = $i$'nin başka bir kümedeki noktalara ortalama uzaklıklarının en küçüğüdür. $a < b$ ise $s = 1 - a/b$, $a \ge b$ ise (olağan durum değil) $s = b/a - 1$. Genellikle 0 ile 1 arasındadır ve 1'e yaklaştıkça kümeleme daha iyidir. Ders sonrası not: hoca bir yerde formülü "1 bölü a-b" diye söyledi; doğrusu $s = 1 - a/b$'dir. Ayrıca $a \ge b$ durumunda katsayı negatif olabilir, yani aralık her zaman 0-1 değildir.
- **Benzerlik matrisiyle doğrulama.** Yakınlık matrisi (nokta çiftleri arası uzaklık) ile insidans matrisi (iki nokta aynı kümedeyse 1, değilse 0) arasındaki korelasyon hesaplanır. Ayrıca noktalar kümelere göre sıralanıp benzerlik matrisi çizilir: iyi kümelemede köşegende belirgin bloklar görülür; rastgele veride bloklar o kadar keskin değildir (ekrandan, 00:55:00). Veri çok boyutlu olduğunda iki boyutlu saçılım grafiği çizilemez, bu matrisler kümelemenin ne kadar iyi olduğunu yorumlama imkânı verir. Ders sonrası not: hoca bir yerde farklı kümelerdeki çiftler için "iki" dedi; insidans matrisinde bu değer 0'dır (hoca sonradan 0 diye düzeltti).
- **Küme sayısının belirlenmesi.** k-means ve k-medoids küme sayısını parametre olarak ister. Kullanıcı (örneğin müşteri segmentasyonu yapan bir pazarlamacı) sayı verse bile hangi $K$'nin daha iyi ayırdığına bakılabilir. SSE, $K = 1$'de en büyüktür, $K$ arttıkça düşer; slayttaki örnekte 10 civarından sonra pek değişmez. Siluet katsayısı aynı veride 10 kümede en yüksek çıkar, sonra düşer.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
