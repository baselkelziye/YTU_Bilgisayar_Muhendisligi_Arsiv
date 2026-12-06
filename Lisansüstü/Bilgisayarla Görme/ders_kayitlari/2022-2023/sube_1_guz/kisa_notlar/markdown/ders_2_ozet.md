# Ders 2 Çalışma Özeti

## Genel Konular

- Standart sinir ağlarının imgelerdeki sorunu
  - 200x200'lük bir imgede her piksel bir giriş olur, yani 40.000 giriş vardır. Gizli katmanda da 40.000 birim olursa tam bağlantılı bir katman yaklaşık 2 milyar (tam olarak $40000^2 = 1{,}6 \times 10^9$) parametre gerektirir.
  - Parametre sayısı giriş boyutuyla kuadratik artar. Bu yüzden önce yerel bağlantılı katmanlar (locally connected layer), sonra evrişim katmanları (convolutional layer) önerilmiştir.
- Evrişim katmanı (convolutional layer)
  - Bir filtre (kernel) imgenin her yerinde dolaştırılır ve dersin ilk bölümlerinde görülen konvolüsyon aynen uygulanır. Fark şudur: filtre değerleri elle seçilmez, eğitimle öğrenilir. Ağın öğrendiği ağırlıklar filtrelerdir.
  - Ağırlık paylaşımı sayesinde parametre sayısı imge boyutundan bağımsızdır. Örnek: 10x10'luk 100 filtre $\Rightarrow 100 \cdot 100 = 10.000$ parametre.
  - Formül (ekrandan, 00:20:00): $h_j^n = \max\left(0, \sum_{k=1}^{K} h_k^{n-1} * w_{kj}^n\right)$. Burada $h_k^{n-1}$ giriş öznitelik haritası (input feature map), $w_{kj}^n$ çekirdek, $h_j^n$ çıkış öznitelik haritasıdır (output feature map). Konvolüsyonun ardından ReLU doğrusalsızlığı uygulanır.
  - Girişte kaç kanal varsa (RGB için 3) her filtre o kanalların hepsine bakar. Her filtre çıkışta yeni bir kanal (sayfa) üretir. Slayttaki örnekte 3 giriş kanalı ve 2 filtre, dolayısıyla 2 çıkış haritası vardır.
  - Fikir 1998'de LeCun ve arkadaşlarına aittir. Veri ve işlem gücü artınca çok başarılı olmuştur.
- Havuzlama katmanı (pooling layer)
  - Amaç, bulunan özniteliğin yerine karşı gürbüzlük (robustness) sağlamaktır. Örnek: göz bulan bir filtre birkaç komşu konumda yüksek cevap verebilir. Max pooling bu cevapların en büyüğünü alır.
  - Dört havuzlama türü slaytta verildi (ekrandan, 00:30:00): max, average, L2 ve L2 pooling over features (kanallar üzerinden).
- Filtre cevabının yorumu
  - Filtre, kendisine en çok benzeyen imge yamasında en büyük cevabı verir. Bu yüzden eğitilen filtreler, sınıflandırma için önemli olan desenlere (alt katmanlarda çizgiler, üstlerde daireler, tekerlek, göz gibi parçalar) benzemeye başlar.
- Alıcı alan (receptive field) ve adım (stride)
  - Stride, filtrenin bir adımda kaç piksel kaydırıldığıdır. Şimdiye kadar hep 1 kullanıldı.
  - Stride 1, $K \times K$ filtre ve $P \times P$ havuzlama ile havuzlama sonrası bir piksel girişte $(P+K-1)\times(P+K-1)$'lik bir alandan gelir. Örnek: $K=10$, $P=2$ ise $11 \times 11$.
- Yerel kontrast normalizasyonu (Local Contrast Normalization, LCN)
  - Filtre cevabının parlaklığa bağımlılığını azaltır. Formül (ekrandan, 00:50:00): $h^{i+1}(x,y) = \dfrac{h^i(x,y) - m^i(N(x,y))}{\sigma^i(N(x,y))}$; komşuluğun ortalaması çıkarılır, standart sapmasına bölünür.
  - Kanallar üzerinden ve üst katmanlarda da yapılır. Değişmezliği ve optimizasyonu iyileştirir, seyrekliği (sparsity) artırır. Hesap maliyeti evrişim katmanına göre ihmal edilebilir.
- Tipik bir evrişim aşaması (stage)
  - Konvolüsyon, LCN, havuzlama (ekrandan, 00:55:00). Filtre bankası bir imgeden birden çok (slayttaki örnekte 8) öznitelik haritası çıkarır.
  - Kenar dolgusu (padding) yoksa 3x3 filtre imgeyi her eksende 2 piksel küçültür. 2x2 havuzlama her kenarı yarıya indirir.
- Klasik bilgisayarla görmeyle benzerlik
  - Tüm sistem: giriş imgesi, 3 aşama, tam bağlantılı katmanlar, sınıf etiketleri (ekrandan, 01:00:00). Slaytta kavramsal olarak SIFT → K-Means → Pyramid Pooling → SVM ve SIFT → Fisher Vector → Pooling → SVM zincirlerine benzetilir.
  - SIFT'te filtreleri (Gauss, kenar bulucu) ve ölçek katmanlarını insanlar tasarlar. CNN ise hangi filtrenin gerektiğini kendisi öğrenir.
- Eğitim
  - Katmanlar türevlenebilir olduğu sürece standart geri yayılım (backpropagation) kullanılır. Adımlar: mini-batch al, ileri yayılım yap, geri yayılımla türevleri hesapla, parametreleri güncelle.
- Sınıflandırma mimarisi örneği (Krizhevsky ve ark., NIPS 2012)
  - Katmanlar (ekrandan, 01:05:00): CONV, LCN, MAX POOL; CONV, LCN, MAX POOL; CONV; CONV; CONV, MAX POOL; FULLY CONNECTED; FULLY CONNECTED; LINEAR.
  - Toplam 60M parametre ve 832M flops (ekrandan, 01:10:00). Parametrelerin büyük kısmı tam bağlantılı katmanlarda, işlem yükünün büyük kısmı ise evrişim katmanlarındadır.
  - Tam bağlantılı katmanda doğrusalsızlık (ReLU) vardır, doğrusal (linear) katmanda yoktur.
- Transfer öğrenme (transfer learning)
  - Büyük kurumların eğitip yayınladığı modeller (mimari ve eğitilmiş ağırlıklar) Hugging Face ve PyTorch model zoo gibi yerlerden alınır.
  - Model işe doğrudan uyuyorsa olduğu gibi kullanılır. Uymuyorsa son doğrusal katman, kendi sınıf sayısına göre (örneğin 1000 → 10 çıkış) değiştirilir ve model kendi verisiyle eğitilir. Alt katmanlar dondurulup yalnız son birkaç katman eğitilebilir.
  - Alt katmanlar genel, alt düzey öznitelikler öğrenir ve birçok problemde işe yarar. Üst katmanlar probleme ve alana özgüdür.
  - Şirketler eğitilmiş modelleri API olarak da sunar.
- Eğitim püf noktaları
  - Optimizasyonda momentumlu SGD (öğrenme oranı 0,01, momentum 0,9) önerilir.
  - Bağlantıların bir kısmının her çalıştırmada rastgele kapatılması anlatıldı.
  - Veri artırma (data augmentation, input distortions): girişler rastgele döndürme gibi dönüşümlerden geçirilerek çoğaltılır. Böylece genelleme iyileşir.
  - Weight decay (L2 düzenlileştirme): $L_{new}(w) = L_{original}(w) + \lambda w^T w$ (ekrandan, 02:05:00). $\lambda$ çok büyükse eksik öğrenme (underfitting), sıfıra yakınsa aşırı öğrenme (overfitting) olur.
- PyTorch ve otomatik türev (autograd)
  - Hesap grafiği (computation graph) örneği (ekrandan, 02:15:00): $a = x \odot y$, $b = a + z$, $c = \sum b$. NumPy'da gradyanlar elle yazılır, PyTorch'ta `requires_grad=True` ve `c.backward()` yeterlidir.
  - Autograd, ileri geçişte yapılan işlemleri bir "teyp"e kaydeder ve geri geçişte bunları tekrar oynatır. Her ara tensörün kendisini yaratan işlemi gösteren bir `grad_fn` alanı vardır (`MulBackward0`, `AddBackward0` gibi). Kullanıcının oluşturduğu tensörlerde bu alan `None`'dır.
  - Colab'de canlı deneme yapıldı: `c.backward()` sonrası yalnız yaprak tensörlerin (x, y, z) `.grad` alanı doldu. Ardından `x = x - 0.0001 * x.grad` ile bir gradyan adımı atıldı ve $c$ biraz küçüldü. Sinir ağı eğitimi bu adımın bir döngüde tekrarlanmasıdır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Evrişim katmanında öğrenilen ağırlıklar filtrelerin kendisidir.
  - Hoca öğrencilerin bu noktayı ilk başta zor anladığını söyledi. Klasik konvolüsyondan farkı, filtre değerlerinin eğitimle bulunması ve sonrasında ReLU uygulanmasıdır.
- Bir katmandan diğerine geçerken filtreye en çok cevap veren, yani filtreye en çok benzeyen bölgeler seçilir.
  - Max pooling ile birleşince ağ, sınıflandırma için önemli desenleri katman katman öğrenir.
- CNN'in klasik yöntemlerden (SIFT, Harris, Canny) farkı, filtreleri ve ara temsilleri kendisinin öğrenmesidir.
- Eğitim algoritması değişmez.
  - Mimari karmaşık olsa da türevlenebilir katmanlarla standart geri yayılım ve mini-batch güncellemesi kullanılır.
- Transfer öğrenme pratikte çok yaygındır.
  - Çoğu kişi ve kurumun son modelleri sıfırdan eğitecek donanımı yoktur. Hoca, öğrenciler için önerilen yolun mevcut modellerin üst katmanlarını yeniden eğitmek olduğunu söyledi.
- PyTorch'ta otomatik türev
  - Analitik türev elle bulunmaz, framework işlemleri takip edip gradyanları verir. Optimizasyonu kullanıcı bu gradyanlarla yapar.

## Kısa Tekrar Notları

- Tam bağlantılı ağda parametre sayısı imge boyutuyla kuadratik artar. Evrişim katmanında yalnız filtre sayısına ve boyutuna bağlıdır.
- Evrişim katmanı: $h_j^n = \max(0, \sum_k h_k^{n-1} * w_{kj}^n)$. Her filtre bir çıkış kanalı üretir.
- Havuzlama türleri: max, average ($1/K \sum$), L2 ($\sqrt{\sum h^2}$), kanallar üzerinden L2.
- Filtre $[-1,-1,-1; 0,0,0; 1,1,1]$ kendisiyle aynı yamada 6, ters yamada −6, düz yamada 0 verir.
- Alıcı alan: $(P+K-1)^2$. $K=10$, $P=2$ ise $11\times 11$.
- LCN: komşuluğun ortalamasını çıkar, standart sapmasına böl.
- Aşama: Konvolüsyon → LCN → Havuzlama.
- Krizhevsky 2012: 60M parametre (çoğu FC katmanlarında), 832M flops (çoğu evrişim katmanlarında).
- Transfer öğrenme: son katmanı değiştir, son birkaç katmanı yeniden eğit, alt katmanları dondur.
- Weight decay: $L_{new} = L_{original} + \lambda w^T w$.
- PyTorch: `requires_grad=True`, `backward()`, `.grad`, `grad_fn`.

## Detaylı Açıklamalar

- **Neden evrişim?** Tam bağlantılı bir ağda her gizli birim tüm piksellere bağlıdır. 200x200'lük bir imge için bu, 40.000 x 40.000 bağlantı demektir. Yerel bağlantılı katman her gizli birimi yalnız bir imge bölgesine bağlayarak sayıyı azaltır. Evrişim katmanı bir adım daha ileri gider ve aynı filtreyi imgenin her yerinde kullanır (ağırlık paylaşımı). Böylece öğrenilecek parametre yalnız filtre katsayılarıdır: 100 tane 10x10 filtre için 10.000 parametre.
- **Kanallar.** Giriş birden çok kanallıysa (RGB) filtre her kanal için ayrı bir çekirdek içerir. Kanalların konvolüsyon sonuçları toplanır, ardından ReLU uygulanır. İlk katmanın girişine imge, sonraki katmanların girişlerine öznitelik haritası (feature map) denir. Her filtre yeni bir kanal verir.
- **Havuzlama.** Max pooling'de bir konumun çıkışı, önceki katmandaki komşuluğunun en büyük değeridir: $h_j^n(x,y) = \max_{\bar{x} \in N(x), \bar{y} \in N(y)} h_j^{n-1}(\bar{x},\bar{y})$. Average pooling komşuluk ortalamasını, L2 pooling karelerin toplamının karekökünü alır. L2 pooling over features aynı konumda komşu kanallar üzerinden bu işlemi yapar: $h_j^n(x,y) = \sqrt{\sum_{k \in N(j)} h_k^{n-1}(x,y)^2}$. Hoca pratikte en çok max pooling'in kullanıldığını gördüğünü söyledi.
- **Filtre cevabı ve ölçek.** $[-1,-1,-1; 0,0,0; 1,1,1]$ filtresi aynı desendeki yamayla çarpılıp toplanınca 6 verir. Ters desen −6, düz bölge 0 verir. Değerler 100 kat büyük olursa cevap da ±600 olur. Yani cevap parlaklığa bağlıdır. LCN bu bağımlılığı azaltmak için kullanılır.
- **Alıcı alan.** İki katmanlı bir zincirde (stride 1, $K\times K$ evrişim, ardından $P\times P$ havuzlama) havuzlama çıkışındaki bir piksel, girişte $(P+K-1)\times(P+K-1)$'lik bir bölgeye bağlıdır. $K=10$, $P=2$ için $10+2-1=11$.
- **Boyut değişimi.** Kenar dolgusu yapılmazsa 3x3 filtre her eksende 2 piksel kaybettirir. LCN de kenarlarda komşuluk tanımlanamadığı için boyutu biraz azaltabilir. 2x2 max pooling her kenarı yarıya indirir. Hoca, çıktı genelde girişten küçük istendiği için bunun sorun olmadığını söyledi.
- **SIFT ile karşılaştırma.** SIFT'te imge Gauss ile filtrelenir, bilgi azalınca yarıya küçültülür ve ölçek katmanları arasındaki farklardan öznitelik elde edilir. Bu yapı CNN aşamalarına çok benzer. Fark, CNN'de filtrelerin ve katmanların ne yapacağının veriden öğrenilmesidir.
- **Mimari ve maliyet.** Krizhevsky ve ark. (NIPS 2012) mimarisinde (ekrandan, 01:10:00) katman başına parametreler girişten çıkışa doğru şöyledir: 35K, 307K, 884K, 1.3M, 442K (evrişimler), 37M, 16M (tam bağlantılı), 4M (doğrusal). Flops değerleri: 105M, 223M, 149M, 224M, 74M, 37M, 16M, 4M; toplam 832M. Parametreler tam bağlantılı katmanlarda, işlem yükü evrişim katmanlarında yoğunlaşır. LCN ve max pooling'in maliyeti ihmal edilebilir.
- **Transfer öğrenme ayrıntısı.** Örneğin 600 sınıf için eğitilmiş bir modelin son doğrusal katmanı 1000 değeri 600'e indiriyorsa, 10 sınıflık bir problemde bu katman 1000 değeri 10'a indiren yeni bir katmanla değiştirilir. Sonra ya tüm ağırlıklar eğitilmeye devam eder ya da alt katmanlar sabit tutulup yalnız son birkaç katman eğitilir. Böylece gereken işlem tüm ağın eğitiminden çok daha azdır.
- **Weight decay.** Kayba ağırlıkların kareleri toplamı eklenir. Kaybın küçülmesi için ağırlıkların küçük kalması gerekir. Weight decay çoğu zaman doğrudan ağırlık güncelleme kuralında uygulanır. L2 düzenlileştirme ise amaç fonksiyonunda tanımlanır. $\lambda$ çok büyük seçilirse ağırlıklar hızla sıfıra gidebilir (eksik öğrenme).
- **Autograd örneği.** PyTorch eğitiminde (ekrandan, 02:30:00) `x = torch.ones(2, 2, requires_grad=True)`, `y = x + 2` ile `y`'nin `grad_fn` alanı `AddBackward0` olur. Eğitimdeki devamda bir çarpım ve bir ortalama alınır, `out.backward()` sonrası `x.grad` her eleman için 4,5 çıkar. Colab denemesinde $c = \sum (x \odot y \odot z)$ hesaplandı, geri yayılımdan sonra `x.grad` dolu, ara değişkenlerinki boş geldi. Küçük bir adımla güncellenen x ile $c$ yeniden hesaplanınca biraz daha küçük çıktı.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
