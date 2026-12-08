# Ders 14 Lab Genişletilmiş Notu: Sosyal Ağ Analizi Proje Ödevi (Yönlü Graf, En Kısa Yollar, Arada Bulunma Merkeziyeti)

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Oturumun niteliği
- 2. Sosyal ağ verisi ve yönlü graf modeli
- 3. Grafı okumak ve komşuluk listesine yüklemek
- 4. Temel graf metrikleri
- 5. Tüm düğüm çiftleri arasında en kısa yollar
- 6. Önemli kullanıcıları derecelendirme: arada bulunma merkeziyeti
- 7. Ödev çıktısının akademik içeriği
- 8. Örnek Sorular
- 9. Dersin Toparlaması

## 1. Oturumun niteliği

Bu kayıt dönemin son uygulama saatidir. Yeni bir konu anlatılmaz; oturumun akademik kısmı, dönemin son ödevi olan "Sosyal Ağ Analizi" proje ödevinin ekranda gösterilerek adım adım açıklanmasıdır. Ödev, dönem boyunca işlenen graf konularını (graf gösterimi, düğüm dereceleri, en kısa yol) tek bir uygulamada birleştirir ve C dilinde gerçekleştirilmesi beklenir (ekrandan, 00:05:00).

Ödev metnine göre sosyal ağ analizi, sosyolojide graflar gibi analitik araçlar kullanarak sosyal oluşumları inceleyen bir çalışma alanıdır. Ödevde basit bir sosyal ağ analizi algoritmasının gerçekleştirilmesi istenir.

## 2. Sosyal ağ verisi ve yönlü graf modeli

Hoca veriyi "kim kimi takip ediyor" verisi olarak tanıttı (anlatımda Twitter benzeri takip ilişkisi örneği verdi; ödev metninde verinin GitHub'dan alındığı yazıyor). Veri CSV biçimindedir ve ilk satırları ekranda şöyledir (ekrandan, 00:05:00):

```text
follower,followed
1570,9236
9236,1570
13256,9236
...
```

Ödev metnindeki açıklama:

- İlk satırda 1570 kimlikli kullanıcı, 9236 kimlikli kullanıcıyı takip etmektedir.
- İkinci satırda 9236 kimlikli kullanıcı, 1570 kimlikli kullanıcıyı takip etmektedir.
- Üçüncü satırda 13256 kimlikli kullanıcı, 9236 kimlikli kullanıcıyı takip etmektedir.

İlk iki satır birlikte düşünülünce 1570 ile 9236 birbirini takip eder; grafta bu iki düğüm arasında iki yönde de kenar vardır. Hoca bunu "hem öyle hem böyle, çift yönlü bağlantı" diye anlattı.

### 2.1 Neden yönlü graf?

Bir öğrenci sohbetten ilişkinin Facebook mantığında olup olmadığını sordu. Hoca, ödev metninde grafın yönlü olduğunu açıkça yazmadığını, ama verinin doğasından bunun anlaşıldığını söyledi. Takip etmek ile takip edilmek ayrı ilişkilerdir:

- Bir kişi başkalarını takip edip kendisi hiç takip edilmiyor olabilir.
- Bir kişi herkes tarafından takip edilip kendisi kimseyi takip etmiyor olabilir.

Bu yüzden her satır, takip edenden takip edilene giden ayrı bir yönlü kenar olarak saklanmalıdır.

## 3. Grafı okumak ve komşuluk listesine yüklemek

Ödevin ilk adımı (ekrandan, 00:15:00): "Dosya adını girdi olarak alan ve CSV formatında okuduğu verileri bir komşuluk listesi (adjacency list) veri yapısına yükleyen bir fonksiyon yazınız." Hoca matris değil liste kullanılmasını özellikle istediğini vurguladı.

Komşuluk listesinde her düğüm için o düğümden çıkan kenarların (takip ettiği kullanıcıların) listesi tutulur. Satır `a,b` ise `a` düğümünün listesine `b` eklenir.

> **Ek bilgi (derste anlatılmadı):** Sosyal ağlar genellikle seyrektir; düğüm sayısı $n$, kenar sayısı $m$ iken komşuluk matrisi $O(n^2)$, komşuluk listesi $O(n+m)$ bellek kullanır. Kullanıcı kimlikleri ardışık olmadığı için kimliği bir dizi indeksine eşleyen bir yapı (ör. arama tablosu) ve aynı düğümün iki kez oluşturulmamasına dikkat etmek büyük olasılıkla gerekir.

## 4. Temel graf metrikleri

Ödevin ikinci adımı iki sorudan oluşur (ekrandan, 00:15:00):

- En çok bağlantısı olan 10 kullanıcı hangileridir?
- Tüm bağlantı sayılarının ortalama değeri ve medyan değeri nedir?

### 4.1 "Bağlantı sayısı" ne demek?

Bu konuda hocaya e-postayla da soru gelmişti; hoca tekrar açıkladı. Normalde bir düğüme giren ve düğümden çıkan bağlantıların toplamının sayılmasını bekler; yani hem takip etme hem takip edilme kenarları birlikte sayılır ve bu toplamı en büyük olan ilk 10 düğüm bulunur.

İstenirse bunlar ayrı ayrı da verilebilir:

- Giren ve çıkan birlikte en büyük 10 düğüm.
- Kendisinden en çok kenar çıkan, yani en çok takip eden 10 kullanıcı.
- Kendisine en çok kenar giren, yani en çok takip edilen 10 kullanıcı.

> **Ek bilgi (derste anlatılmadı):** Yönlü grafta bir düğüme giren kenar sayısına giriş derecesi (in-degree), çıkan kenar sayısına çıkış derecesi (out-degree) denir. Burada giriş derecesi takipçi sayısı, çıkış derecesi takip edilen kişi sayısıdır; toplam derece bu ikisinin toplamıdır.

### 4.2 Ortalama ve medyan

Tüm düğümlerin bağlantı sayıları bilindikten sonra bu sayıların ortalaması ve medyanı hesaplanır. Hoca bunların da giren ve çıkan bağlantılar için ayrı ayrı verilebileceğini söyledi.

## 5. Tüm düğüm çiftleri arasında en kısa yollar

Ödevin üçüncü adımı (ekrandan, 00:15:00): "En kısa yollar, pek çok ağ ölçütü için temel oluşturur. Dijkstra'nın algoritmasını gerçekleyebilirsiniz. Tüm düğüm çiftleri arasındaki en kısa yolları hesaplayan bir fonksiyon yazınız."

Hoca, Dijkstra algoritmasının bir sonraki teorik derste işleneceğini ve bu adımın o dersten sonra yapılabileceğini belirtti. Beklenen, Dijkstra'yı bütün düğümler arasındaki en kısa yolları bulacak biçimde çalıştırmaktır; yani her düğüm sırayla kaynak alınır.

> **Ek bilgi (derste anlatılmadı):** Bu grafta kenarların ağırlığı yoktur; her kenar aynı uzunluktadır. Ağırlıksız grafta tek kaynaklı en kısa yollar genişlik öncelikli arama (BFS) ile $O(n+m)$ sürede de bulunur ve Dijkstra bu durumda BFS ile aynı sonucu verir. Tüm çiftler için her düğümden bir kez çalıştırmak gerekir.

## 6. Önemli kullanıcıları derecelendirme: arada bulunma merkeziyeti

Dördüncü adım ödevin en çok hesap gerektiren kısmıdır (ekrandan, 00:20:00).

### 6.1 Merkeziyet fikri

Sosyal ağ analizinin temel kullanımlarından biri önemli ya da etkili düğümleri belirlemektir. Hoca bunu "kanaat önderi" bulma örneğiyle anlattı: analizde önemli kişileri ortaya çıkarmaya çalışırız. Bir düğümün önemini ölçmek için kullanılan tipik ölçü merkeziyettir (centrality). Literatürde merkeziyet için pek çok yöntem vardır; ödevde arada bulunma ölçütünü (betweenness centrality measure) hesaplamak yeterlidir. Bu ölçüt kabaca "bir kişi kaç kişinin arasında bulunuyor" sorusuna cevap verir.

### 6.2 Sözde kod

Ödev metnindeki sözde kod (ekrandan, 00:20:00):

```text
Bir D düğümünün arada bulunma ölçütünü hesaplamak için:
1. Tüm (d1, d2) düğüm çiftleri için, aralarındaki en kısa yolları hesapla.
2. Tüm (d1, d2) düğüm çiftleri için, D düğümünü içeren en kısa yolların oranını hesapla.
3. (d1, d2) düğüm çiftlerinin tümünde bu oranı topla.
```

Birinci adım zaten ödevin 3. adımında yapılmış olur.

### 6.3 Oranın hesaplanması: hocanın örneği

Hoca oranı şu örnekle açıkladı: d1 ile d2 düğüm çifti arasında toplam 8 en kısa yol olsun ve aradığımız D düğümü bunların 5'inde geçsin. Bu çift için D'nin oranı

$$\frac{5}{8} = 0{,}625$$

olur. Bu oran bütün (d1, d2) çiftleri için bulunup toplanınca D düğümünün toplam merkeziyet değeri elde edilir. Hocanın özetiyle: grafta toplam kaç en kısa yol var ve bir düğüm olarak siz bunların kaçında varsınız? Bu, düğümün arada bulunma ölçüsünü verir.

Grafta kaç düğüm varsa o kadar arada bulunma değeri hesaplanır. Sonra değerler sıralanır ve merkeziyeti en yüksek 10 kullanıcı, oranlarıyla (önem değerleriyle) birlikte listelenir. Ödev metnindeki ifade: "Verilen sosyal ağ üzerinde tüm düğümlerin arada bulunma merkeziyet ölçütünü hesaplayan bir fonksiyon yazınız. Bu fonksiyon ile kullanıcıları derecelendiriniz ve en önemli 10 kullanıcıyı, önem değerleri ile birlikte listeleyiniz."

> **Ek bilgi (derste anlatılmadı):** Bu ölçütün yaygın biçimi $C_B(D) = \sum_{s \ne D \ne t} \sigma_{st}(D)/\sigma_{st}$'dir; $\sigma_{st}$, $s$'den $t$'ye en kısa yol sayısı, $\sigma_{st}(D)$ bunlardan D'den geçenlerin sayısıdır. Tek bir en kısa yolu saklayan Dijkstra yetmez; her çift için en kısa yol sayılarının da tutulması gerekir. Bunu verimli yapan bilinen yöntem büyük olasılıkla Brandes algoritmasıdır (2001).

### 6.4 Soru-cevaplar

**Soru:** 4. adımın ikinci maddesi (D'yi içeren en kısa yolların oranı) tam olarak ne istiyor?
**Cevap:** Bütün en kısa yollar zaten hesaplanmıştır. Her D düğümü için, bu düğümün kaç en kısa yolda yer aldığı bulunur ve toplam en kısa yol sayısına oranlanır. Sonra bu değerlere göre en yüksek 10 düğüm seçilir.

**Soru:** D düğümü, d1 ya da d2 düğümlerinden biri olabilir mi?
**Cevap:** Hiç kimseyi takip etmeyen ve hiç kimse tarafından takip edilmeyen bir düğümün değeri sıfır çıkar. Bir bağlantısı olan düğüm için d1 ya da d2'nin D olduğu söylenebilir; fakat ölçüt D'nin iki düğümün arasında bulunmasıyla ilgilidir. Bu yüzden hoca hesapta d1 ve d2'nin D'nin kendisi olmamasını tercih edeceğini söyledi.

**Soru:** Hiçbir en kısa yolda bulunmayan bir düğüm olabilir mi?
**Cevap:** Evet, olabilir; bu düğümün arada bulunma değeri sıfır çıkar.

## 7. Ödev çıktısının akademik içeriği

Teslim edilecekler ekranda şöyledir (ekrandan, 00:20:00):

- C kodu. Kod içinde fonksiyonların başında algoritmik çözüm yaklaşımı yorum satırlarıyla anlatılır.
- Yapılması beklenen 4 adımın sonuçlarını ve çıktılarını içeren bir rapor (Word/PDF vb.).

Hoca raporda dört adımda neler yapıldığının, hangi sonuçların ve çıktıların alındığının düzgün bir dille açıklanmasını istedi.

## 8. Örnek Sorular

Aşağıdaki sorular derste ekranda gösterilen ödev metnindendir. Derste çözüm verilmedi; çözüm yaklaşımları ajan tarafından yazıldı, kod yazılmadı ve derlenmedi.

### Soru 1 (ekrandan, 00:15:00)

Dosya adını girdi olarak alan ve CSV formatında (`follower,followed`) okuduğu verileri bir komşuluk listesi veri yapısına yükleyen bir fonksiyon yazınız.

> **Çözüm (derste verilmedi):** Başlık satırı atlanır. Her satır `a,b` olarak ayrıştırılır. `a` ve `b` için kimlikten düğüm indeksine eşleme yapılır; düğüm yoksa oluşturulur. `a` düğümünün çıkış listesine `b` eklenir (yönlü kenar $a \to b$). Aynı satır sırasında `a`'nın çıkış derecesi ve `b`'nin giriş derecesi birer artırılabilir; bu sayaçlar 2. adımda doğrudan kullanılır.

### Soru 2 (ekrandan, 00:15:00)

En çok bağlantısı olan 10 kullanıcı hangileridir? Tüm bağlantı sayılarının ortalama değeri ve medyan değeri nedir?

> **Çözüm (derste verilmedi):** Her düğüm için toplam derece = giriş derecesi + çıkış derecesi hesaplanır. Derecelere göre azalan sıralama yapılıp ilk 10 düğüm yazılır (istenirse aynı işlem giriş ve çıkış derecesi için ayrı yapılır). Ortalama, derecelerin toplamının düğüm sayısına bölümüdür. Medyan için dereceler sıralanır; düğüm sayısı tekse ortadaki değer, çiftse ortadaki iki değerin ortalaması alınır.

### Soru 3 (ekrandan, 00:15:00)

Tüm düğüm çiftleri arasındaki en kısa yolları hesaplayan bir fonksiyon yazınız (Dijkstra'nın algoritması gerçeklenebilir).

> **Çözüm (derste verilmedi):** Her düğüm sırayla kaynak alınarak tek kaynaklı en kısa yol algoritması çalıştırılır. Kenarlar ağırlıksız olduğu için her kenarın uzunluğu 1 alınır. Her kaynak için uzaklık dizisi ve 4. adımda kullanılmak üzere her düğüme giden en kısa yol sayısı ile öncül düğümler saklanır.

### Soru 4 (ekrandan, 00:20:00)

Verilen sosyal ağ üzerinde tüm düğümlerin arada bulunma merkeziyet ölçütünü hesaplayan bir fonksiyon yazınız. Bu fonksiyon ile kullanıcıları derecelendiriniz ve en önemli 10 kullanıcıyı önem değerleri ile birlikte listeleyiniz.

> **Çözüm (derste verilmedi):** Her (d1, d2) çifti için en kısa yol sayısı $\sigma_{d_1 d_2}$ ve D'den geçenlerin sayısı $\sigma_{d_1 d_2}(D)$ bulunur. D'den geçen en kısa yol sayısı, $d_1 \to D$ ve $D \to d_2$ en kısa yollarının toplam uzunluğu $d_1 \to d_2$ uzaklığına eşitse $\sigma_{d_1 D}\cdot\sigma_{D d_2}$'dir, değilse 0'dır. D'nin değeri, $d_1 \ne D \ne d_2$ olan bütün çiftlerde $\sigma_{d_1 d_2}(D)/\sigma_{d_1 d_2}$ oranlarının toplamıdır. Bütün düğümlerin değerleri azalan sırada sıralanıp ilk 10'u değerleriyle yazılır.

## Dersin Toparlaması

Bu uygulama saatinde, dönem boyunca görülen graf kavramlarını bir araya getiren sosyal ağ analizi ödevi açıklandı. Takip ilişkisi yönlü kenar olarak modellenir ve graf komşuluk listesinde saklanır. Ardından düğüm dereceleriyle en bağlantılı kullanıcılar, derecelerin ortalaması ve medyanı bulunur. Her düğümden çalıştırılan en kısa yol algoritmasıyla tüm çiftler arası en kısa yollar hesaplanır. Son olarak bir düğümün kaç en kısa yolun üzerinde bulunduğunu ölçen arada bulunma merkeziyetiyle en önemli 10 kullanıcı belirlenir. Hocanın örneğinde 8 en kısa yolun 5'inde bulunan düğüm o çift için $5/8$ katkı alır.

Bir sonraki teorik derste Kruskal algoritması hızlıca hatırlanacak, Prim'in minimum kapsayan ağaç algoritması ve iki algoritmanın farkları incelenecek. Ardından en kısa yol problemi ve tek kaynaklı en kısa yollar için Dijkstra yöntemi analiziyle birlikte işlenecek. Ödevin 3. adımı bu konuyu temel alır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
