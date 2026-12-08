# Ders 14 Lab Çalışma Özeti: Sosyal Ağ Analizi Proje Ödevi (Yönlü Graf, En Kısa Yollar, Arada Bulunma Merkeziyeti)

## Genel Konular

- Sosyal ağ verisinin yönlü graf olarak modellenmesi
  - Veri, CSV biçiminde `follower,followed` satırlarından oluşur (ekrandan, 00:05:00). Her satır "şu kullanıcı şu kullanıcıyı takip ediyor" anlamına gelir.
  - Örnekte `1570,9236` ve `9236,1570` satırları birlikte bulunduğu için bu iki kullanıcı birbirini takip eder; grafta aralarında iki yönde de kenar vardır.
  - Takip etmek ile takip edilmek ayrı ilişkilerdir. Bu yüzden graf yönlüdür: bir kişi kimseyi takip etmeden çok takipçiye sahip olabilir, tersi de olabilir.
- Grafın okunması ve komşuluk listesine yüklenmesi
  - Dosya adını girdi olarak alan, CSV verisini okuyup bir komşuluk listesi (adjacency list) veri yapısına yükleyen bir fonksiyon istenir (ekrandan, 00:15:00).
  - Matris değil liste kullanılması beklenir.
- Temel graf metrikleri
  - En çok bağlantısı olan 10 kullanıcı: bir düğüme giren ve düğümden çıkan kenarların toplamı en büyük olan düğümler.
  - Ayrıca ayrı ayrı da verilebilir: en çok kenar çıkan (en çok takip eden) 10 kullanıcı ve en çok kenar giren (en çok takip edilen) 10 kullanıcı.
  - Bütün düğümlerin bağlantı sayılarının ortalaması ve medyanı hesaplanır; bunlar da giren/çıkan ayrımıyla verilebilir.
- En kısa yollar
  - Tüm düğüm çiftleri arasındaki en kısa yolları hesaplayan bir fonksiyon istenir; Dijkstra algoritması kullanılabilir (ekrandan, 00:15:00).
  - Dijkstra, bütün düğümler arasındaki en kısa yolları bulacak biçimde çalıştırılır.
- Önemli kullanıcıları derecelendirme: arada bulunma merkeziyeti (betweenness centrality)
  - Sosyal ağ analizinde amaç önemli/etkili düğümleri (ör. kanaat önderlerini) bulmaktır. Bunun için kullanılan tipik ölçü merkeziyettir (centrality).
  - Merkeziyet için birçok yöntem vardır; ödevde arada bulunma ölçütü yeterlidir: bir düğüm kaç en kısa yolun üzerinde yer alıyor?
  - Ekrandaki sözde kod (ekrandan, 00:20:00):
    - Bir D düğümünün arada bulunma ölçütünü hesaplamak için:
    - 1. Tüm (d1, d2) düğüm çiftleri için aralarındaki en kısa yolları hesapla.
    - 2. Tüm (d1, d2) düğüm çiftleri için D düğümünü içeren en kısa yolların oranını hesapla.
    - 3. (d1, d2) düğüm çiftlerinin tümünde bu oranı topla.
  - Her düğüm için bu değer hesaplanır, sıralanır ve en önemli 10 kullanıcı önem değerleriyle birlikte listelenir.
- Teslim içeriğinin akademik kısmı
  - C kodu; fonksiyonların başında algoritmik yaklaşım yorum satırlarıyla anlatılır.
  - Dört adımın sonuçlarını ve çıktılarını anlaşılır bir dille açıklayan bir rapor.

## Hocanın Özellikle Vurguladığı Kısımlar

- Graf yönlüdür.
  - Takip etmek ve takip edilmek ayrı yönlü kenarlar olarak saklanmalıdır; karşılıklı takipte iki ayrı kenar vardır.
- Bağlantı sayısı giren ve çıkan kenarların toplamıdır.
  - İstenirse en çok takip eden ve en çok takip edilen 10 kullanıcı ayrıca verilebilir.
- Arada bulunma oranının anlamı
  - Örnek: d1 ile d2 arasında toplam 8 en kısa yol varsa ve bunların 5'inde D düğümü geçiyorsa, bu çift için D'nin oranı $5/8$ olur.
  - Bütün çiftlerdeki oranlar toplanınca D'nin toplam merkeziyet değeri bulunur. Kısacası: grafta kaç en kısa yol var ve bir düğüm bunların kaçında yer alıyor?
  - Grafta kaç düğüm varsa o kadar arada bulunma değeri hesaplanır.
- En kısa yolları zaten 3. adımda hesaplamış olmak 4. adımın temelidir.
  - 4. adım, 3. adımın üstüne "her düğüm kaç en kısa yolda var" sayımını ekler.

## Kısa Tekrar Notları

- Veri: `follower,followed` satırları; satır = yönlü kenar (takip eden → takip edilen).
- Yapı: komşuluk listesi; matris değil.
- Derece: giriş derecesi (takipçi sayısı), çıkış derecesi (takip edilen sayısı), toplam derece.
- Metrikler: en yüksek toplam dereceli 10 düğüm; derece ortalaması ve medyanı.
- Tüm çiftler arası en kısa yollar: her düğümden Dijkstra.
- Arada bulunma: her (d1, d2) çifti için "D'yi içeren en kısa yol sayısı / toplam en kısa yol sayısı" oranlarının toplamı.
- Hiçbir en kısa yolda bulunmayan düğümün değeri 0'dır; bağlantısı olmayan düğüm de 0 alır.
- Hesap yapılırken d1 ve d2'nin D'nin kendisi olmaması tercih edilir; ölçüt D'nin "arada" olmasıyla ilgilidir.

## Detaylı Açıklamalar

- Bu oturum yeni konu anlatılmayan bir uygulama saatidir; akademik içerik, sosyal ağ analizi proje ödevinin adım adım açıklanmasıdır. Ödev, dönem boyunca görülen graf konularını (graf gösterimi, derece, en kısa yol) bir arada kullanır.
- Graf modeli: Kullanıcılar düğüm, takip ilişkileri yönlü kenardır. `1570,9236` satırı 1570'ten 9236'ya bir kenar ekler; `9236,1570` satırı ters yönde ikinci bir kenar ekler. Bu nedenle iki kullanıcı arasında çift yönlü bağlantı varsa grafta iki ayrı kenar bulunur. Hoca, verinin yönlü graf olduğunu açıkça söylemediğini ama "takip etme" ilişkisinden bunun anlaşıldığını belirtti.
- Komşuluk listesi: Her düğüm için o düğümden çıkan kenarların listesi tutulur. Büyük ve seyrek sosyal ağlarda matris yerine liste kullanmak bellek açısından uygundur. Kullanıcı kimlikleri ardışık olmadığı için kimlikten düğüm indeksine eşleme yapmak ve aynı düğümün iki kez eklenmemesini sağlamak gerekir. <!-- BELİRSİZ: kimlik eşleme ve tekrar kontrolü derste ayrıca anlatılmadı; ödevin doğal gereği olarak yazıldı. -->
- Temel metrikler: Her düğümün giriş ve çıkış derecesi hesaplanır. Hoca normalde toplamı (giren + çıkan) beklediğini, ama "en çok takip eden 10" ve "en çok takip edilen 10" listelerinin de ayrıca verilebileceğini söyledi. Bütün düğümlerin bağlantı sayıları bilinince ortalama ve medyan bulunur.
- En kısa yollar: Dijkstra tek kaynaklı en kısa yol algoritmasıdır; her düğümü kaynak alarak çalıştırınca tüm çiftler arası en kısa yollar elde edilir.
- Arada bulunma merkeziyeti: Bir D düğümü için bütün (d1, d2) çiftlerine bakılır. Her çiftte d1'den d2'ye giden en kısa yolların sayısı ve bunlardan D'yi içerenlerin sayısı bulunur; oran toplanır. Hocanın sayısal örneği: 8 en kısa yolun 5'inde D varsa katkı $5/8$'dir. Bütün düğümler için bu değer hesaplanıp sıralanır; en yüksek 10 düğüm "önemli kullanıcılar" olarak değerleriyle listelenir.
- Soru-cevap: Bir öğrenci, D'nin d1 ya da d2 olabileceği durumu sordu. Hoca, ölçütün D'nin iki düğüm arasında bulunmasıyla ilgili olduğunu, bu yüzden d1 ve d2'nin D'nin kendisi olmamasını tercih edeceğini söyledi. Hiçbir en kısa yolda bulunmayan bir düğüm olabilir; değeri 0 çıkar.
- Sonraki teorik derse bağlantı: Kruskal hızlıca hatırlanacak, Prim'in minimum kapsayan ağaç algoritması ve farkları incelenecek; ardından en kısa yol problemi ve tek kaynaklı en kısa yollar için Dijkstra yöntemi analiziyle birlikte işlenecek. Ödevin 3. adımı bu dersten sonra yapılabilir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
