# Ders 12 Çalışma Özeti: Hiyerarşik Kümeleme, Linkage Yöntemleri ve Kümeleme Kalitesi

## Genel Konular

- Veri madenciliği stratejileri içinde hiyerarşik kümelemenin yeri
  - Stratejiler üç kola ayrılır: eğiticili öğrenme (supervised learning), eğiticisiz kümeleme (unsupervised clustering) ve market sepeti analizi (market basket analysis) (ekrandan, 00:15:00).
  - Eğiticili tarafta karar ağacı, naive Bayes ve k-en yakın komşu sınıflandırıcıları görülmüştü. Kümeleme tarafında K-means ve EM öğrenildi; bu derste üçüncü yöntem olarak hiyerarşik kümeleme anlatılır.
  - Kümelemede sınıf etiketi yoktur. Etiketlemek bir alan uzmanı gerektirdiği için maliyetli ve zaman alıcıdır; bu yüzden örnekler birbirlerine benzerliklerine göre gruplanır.
- Hiyerarşik kümelemenin iki türü
  - Hiyerarşik kümeleme örnekleri benzerliklerine göre ağaç benzeri bir yapı içinde gruplar.
  - Agglomerative (birleştirmeye dayalı) yöntem bottom-up çalışır: her örnek başta kendi başına bir "atomik küme"dir, en benzeyen kümeler adım adım birleştirilir (ekrandan, 00:20:00).
  - Divisive (bölmeye dayalı) yöntem top-down çalışır: bütün örnekler tek kümede başlar, küme giderek daha az benzeyen alt gruplara bölünür.
  - Agglomerative yaklaşım için yaygın kısaltma AGNES (Agglomerative Nesting), divisive için DIANA (Divisive Analysis) olarak verilir (ekrandan, 00:25:00).
- Agglomerative yöntemin alt grupları
  - Linkage yöntemleri: single linkage, complete linkage, average linkage.
  - Varyans yöntemi (Ward yöntemi): küme içi varyansa göre birleştirme.
  - Centroid yöntemi: küme merkezleri arasındaki uzaklığa göre birleştirme.
- Beş nesneli AGNES/DIANA örneği (ekrandan, 00:25:00)
  - a, b, c, d, e nesneleri. Adım 0'da her biri atomik küme. Adım 1'de {a, b}, adım 2'de {d, e}, adım 3'te {c, d, e}, adım 4'te {a, b, c, d, e} oluşur.
  - DIANA aynı ağacı ters yönde okur: adım 0'da tek küme vardır, adım adım bölünür.
- Dendrogram
  - Birleştirme adımlarını ve hangi uzaklıkta birleşildiğini gösteren ağaç biçimli grafiktir.
  - Belirli bir uzaklık eşiğinden kesildiğinde kümeler elde edilir.
- Kümeler arası uzaklık ölçüleri (ekrandan, 00:35:00)
  - Notasyon: $|p-p'|$ iki nokta arasındaki uzaklık, $m_i$ küme $C_i$'nin ortalaması (merkezi), $n_i$ küme $C_i$'deki nesne sayısı.
  - Minimum uzaklık: $d_{min}(C_i,C_j)=\min_{p\in C_i,\,p'\in C_j}|p-p'|$
  - Maksimum uzaklık: $d_{max}(C_i,C_j)=\max_{p\in C_i,\,p'\in C_j}|p-p'|$
  - Ortalama merkez uzaklığı (mean distance): $d_{mean}(C_i,C_j)=|m_i-m_j|$
  - Ortalama uzaklık (average distance): $d_{avg}(C_i,C_j)=\frac{1}{n_i n_j}\sum_{p\in C_i}\sum_{p'\in C_j}|p-p'|$
- Linkage yöntemlerinin adlandırılması
  - Minimum uzaklık kullanılırsa single linkage (en yakın komşu), maksimum uzaklık kullanılırsa complete linkage (en uzak komşu, farthest-neighbor) algoritması adını alır (ekrandan, 00:40:00).
  - Average linkage kümeler arası bütün nokta çiftlerinin ortalama uzaklığını kullanır.
  - Weka'da hiyerarşik kümeleme seçildiğinde hangi bağlantı ölçüsünün kullanılacağı parametre olarak seçilebilir.
- Kümeleme kalitesinin ölçülmesi
  - İç ölçüt: küme içi benzerlik (intra-class similarity) yüksek, kümeler arası benzerlik (inter-class similarity) düşük olmalıdır (ekrandan, 00:50:00). Bunlar sınıf bilgisi gerektirmez.
  - Dış ölçüt: gerçek etiketleri (ground truth) bilinen bir veri seti kullanılır. Etiketler kümelemede hiç kullanılmaz, yalnız kümeleme bittikten sonra değerlendirme için açılır.
  - Saflık (purity): bir kümede en çok bulunan sınıfın örnek sayısının kümedeki örnek sayısına oranı.
- Sayısal örnek: beş noktanın single ve complete linkage ile kümelenmesi (whiteboard üzerinde)

## Hocanın Özellikle Vurguladığı Kısımlar

- Agglomerative yaklaşım daha akla yatkın ve kolay kurgulanır
  - Divisive yöntemde bir bütünü benzer alt gruplara nasıl böleceğinizi kurgulamak zordur; hoca bunu "teoride kalan, uygulamaya çok dökülemeyen" bir yöntem olarak anar ve üzerinde durmaz.
- Amaç bütün örnekleri tek kümeye koymak değildir
  - Ağaç sonuna kadar kurulabilir, ama bir durma koşulu tanımlanır: belirli bir küme sayısına (ör. iki küme kalana kadar) ya da belirli bir uzaklık/benzerlik eşiğine kadar birleştirilir.
- Örnek-örnek uzaklığı ile küme-küme uzaklığı farklıdır
  - Önceki derslerde iki örnek arasındaki uzaklık ($d_{ij}$) hesaplanıyordu. Hiyerarşik kümelemede birden çok elemanlı iki küme arasındaki uzaklık tanımlanmalıdır; linkage yöntemleri bu ihtiyaçtan doğar.
- Single ve complete linkage aykırı değerlere duyarlıdır
  - Minimum ve maksimum uzaklık iki uç durumu temsil eder. Kümenin genel dağılımına uymayan tek bir nokta kümeler arası uzaklığı belirleyebilir (ekrandan, 00:45:00).
  - Yine de yaygın kullanılırlar: uzaklıklar başta bir kez hesaplandıktan sonra ek işlem gerekmez, işlem karmaşıklığı düşüktür.
  - Mean ya da average uzaklık iki uç arasında bir uzlaşmadır ve aykırı değer duyarlılığını azaltır; ama daha çok hesaplama ister.
- Complete linkage'da iki aşamalı mantık
  - Kümeler arası uzaklık hesaplanırken maksimum uzaklık alınır; birleştirme (merge) adımında ise bu uzaklıklar içinde en küçük olan, yani birbirine en benzeyen iki küme birleştirilir. Hoca bunun "çok önemli bir nokta" olduğunu söyler.
- Kümelemenin başarısını ölçmek zordur
  - Etiket olmadığı için doğrudan bir doğruluk ölçüsü yoktur. Saflık gibi ölçüler ancak etiketli bir veri varsa hesaplanabilir.

## Kısa Tekrar Notları

- Hiyerarşik kümeleme ağaç (dendrogram) üretir; küme sayısı ağacın kesildiği seviyeyle belirlenir.
- Agglomerative = bottom-up = birleştirme = AGNES. Divisive = top-down = bölme = DIANA.
- Agglomerative alt yöntemleri: linkage (single, complete, average), Ward (varyans), centroid.
- Single linkage: en yakın iki eleman arasındaki uzaklık ($d_{min}$).
- Complete linkage: en uzak iki eleman arasındaki uzaklık ($d_{max}$); birleştirme yine en küçük küme uzaklığına göre yapılır.
- Average linkage: bütün çiftlerin ortalaması, $\frac{1}{n_i n_j}\sum\sum|p-p'|$.
- Mean distance (centroid yöntemi): küme merkezleri arasındaki uzaklık $|m_i-m_j|$.
- $d_{min}$ ve $d_{max}$ aykırı değerlere ve gürültüye duyarlıdır.
- İyi kümeleme: küme içi benzerlik yüksek, kümeler arası benzerlik düşük.
- Saflık: kümedeki çoğunluk sınıfının oranı; etiketli veri gerektirir.
- Beş noktalı örnekte single linkage birleştirmeleri 1.5, 2, 2, 3.5; complete linkage birleştirmeleri 1.5, 2, 2.5, 5.39 uzaklığında olur.

## Detaylı Açıklamalar

- Agglomerative hiyerarşik kümelemenin işleyişi
  - Başlangıçta her örnek, içinde yalnız kendisi bulunan bir atomik kümedir. Bütün kümeler arasında benzerlik ya da sayısal veride uzaklık hesaplanır; uzaklık ne kadar küçükse benzerlik o kadar büyüktür. En benzeyen iki küme birleştirilir ve her birleştirme ağacın bir seviyesini oluşturur. Bu işlem bütün örnekler tek kümede toplanana ya da bir durma koşulu sağlanana kadar sürer.
  - Slayttaki beş nesneli örnekte (ekrandan, 00:25:00) adım 0'da a, b, c, d, e ayrı kümelerdir. a ile b en benzer çıktığı için adım 1'de {a, b} oluşur ve elde dört küme kalır: {a, b}, {c}, {d}, {e}. Adım 2'de {d, e}, adım 3'te {c, d, e}, adım 4'te {a, b, c, d, e} oluşur. "İki küme kalana kadar" durma koşulu seçilirse adım 3'ün sonunda durulur ve {a, b} ile {c, d, e} kümeleri elde edilir.
- Divisive yöntem
  - Bütün örnekler tek kümede başlar ve küme alt gruplara ayrılır. Beş örneği {a, b} ve {c, d, e} diye ikiye bölmeyi baştan kurgulamak kolay değildir; bu yüzden derste yalnız kavram olarak geçilir.
- Kümeler arası uzaklık ve linkage yöntemleri
  - İki kümeden birinde 3, diğerinde 4 örnek olsun. Single linkage'da birinci kümedeki her noktanın ikinci kümedeki her noktaya uzaklığı hesaplanır ve bunların en küçüğü kümeler arası uzaklık sayılır. Complete linkage'da aynı uzaklıkların en büyüğü alınır. Average linkage'da bütün uzaklıklar toplanıp çift sayısına ($n_i n_j$) bölünür. Mean distance'ta ise iki kümenin merkezleri bulunur ve merkezler arası uzaklık alınır; bu centroid yöntemine karşılık gelir.
  - Ward yöntemi ve varyans: her kümenin merkezi hesaplanır, örneklerin bu merkeze uzaklıkları üzerinden küme içi yayılım (varyans) bulunur. Bu, kümenin merkez etrafında ne kadar toplandığını ya da yayıldığını gösterir ve gruplama buna göre düzenlenir. Hoca bu yöntemi kısaca geçer.
- Aykırı değer duyarlılığı
  - Bir kümenin örnekleri bir yönde toplanmışken tek bir örnek uzakta, diğer kümeye yakın duruyor olabilir. Single linkage bu tek noktayla iki kümeyi yakın sayar; complete linkage da benzer şekilde tek bir uç noktadan etkilenir. Bir öğrencinin aykırı değerleri önceden ayıklama önerisine hoca, bunun her küme için ayrı aykırı değer analizi gerektireceğini ya da bunun yerine average linkage kullanılabileceğini söyler.
- Kümeleme kalitesi ve saflık
  - Saflık örneğinde (derste sözlü, 00:52:01) veri üç kümeye ayrılmıştır ve gerçek sınıflar kırmızı, mavi ve yeşildir. Küme 1'de 6 örnek vardır: 5 kırmızı, 1 mavi; saflık $5/6$. Küme 2'de 6 örnek vardır: 1 kırmızı, 4 mavi, 1 yeşil; saflık $4/6$. Küme 3'te 5 örnek vardır: 2 kırmızı, 3 yeşil; saflık $3/5$. Bu değerlerden toplam ya da ortalama bir saflık hesaplanabilir. <!-- BELİRSİZ: Saflık slaytı karelerde yok; sayılar altyazıdan alındı. -->
- Sayısal örnek: beş nokta, single ve complete linkage
  - Noktalar (derste sözlü, 01:11:03): $x_1=(0,2)$, $x_2=(0,0)$, $x_3=(1.5,0)$, $x_4=(5,0)$, $x_5=(5,2)$. Öklid uzaklığıyla hesaplanan uzaklık matrisi (ekrandan, 01:20:00):

    ```text
          x1    x2    x3    x4    x5
    x1    0     2     2.5   5.39  5
    x2          0     1.5   5     5.39
    x3                0     3.5   4.03
    x4                      0     2
    x5                            0
    ```

  - Single linkage (ekrandan, 01:25:00): $x_2$ ile $x_3$ 1.5'te birleşir. 2 uzaklığında iki birleştirme olur: $x_1$, $\{x_2,x_3\}$'e katılır ($d(x_1,x_2)=2 < d(x_1,x_3)=2.5$) ve $x_4$ ile $x_5$ birleşir. $\{x_1,x_2,x_3\}$ ile $\{x_4,x_5\}$ arasındaki en küçük uzaklık $d(x_3,x_4)=3.5$ olduğu için son birleştirme 3.5'tedir. Eşik 2.2 seçilirse dendrogram iki noktadan kesilir: $C_1=\{x_1,x_2,x_3\}$, $C_2=\{x_4,x_5\}$.
  - Complete linkage (ekrandan, 01:35:00 ve 01:40:00): $x_2$ ile $x_3$ 1.5'te birleşir. Yeni küme uzaklıkları maksimumla bulunur: $x_1$ için $\max(2,2.5)=2.5$, $x_4$ için $\max(5,3.5)=5$, $x_5$ için $\max(5.39,4.03)=5.39$. Bu değerler içindeki en küçük uzaklık 2 olduğu için $x_4$ ile $x_5$ 2'de birleşir. Sonra $x_1$ ile $\{x_2,x_3\}$ arası 2.5, $x_1$ ile $\{x_4,x_5\}$ arası $\max(5.39,5)=5.39$, $\{x_2,x_3\}$ ile $\{x_4,x_5\}$ arası 5.39'dur; $x_1$ 2.5'te $\{x_2,x_3\}$'e katılır. İki küme en son 5.39'da birleşir.
  - Bütün birleştirme uzaklıkları python ile doğrulandı.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
