# Ders 1 Çalışma Özeti

## Genel Konular

- Gözetimli öğrenme (supervised learning) ve örnek görevler
  - Eğitim kümesi $\{(x_i, y_i)\}_{i=1}^{P}$ biçimindedir: her $x_i$ girişinin bir $y_i$ etiketi vardır, $P$ örnek sayısıdır. Amaç, $x$ verildiğinde doğru $y$'yi üreten modelin parametrelerini öğrenmektir.
  - Slayttaki üç örnek (ekrandan, 00:10:00):
    - Sınıflandırma: resmin tamamına tek etiket verilir ("dog").
    - Gürültü giderme (denoising): her piksel için bir sayı üretilir, bu yüzden bir regresyon problemidir.
    - OCR: çıktı birden çok parçalı bir yapıdır ("2 3 4 5"), buna yapılandırılmış tahmin (structured prediction) denir.
  - "Derin" sözcüğü, çok sayıda katmandan oluşan sinir ağlarından gelir.
- Sinir ağı: basit fonksiyonların doğrusal olmayan bileşimi
  - Varsayımlar: giriş imgesi vektöre çevrilmiştir, hedef etiket ayrıktır (kedi, köpek gibi).
  - Slayttaki ağ (ekrandan, 00:15:00): $x \to \max(0, W^1x) \to h^1 \to \max(0, W^2h^1) \to h^2 \to W^3h^2 \to o$. Bu ağ "2 gizli katmanlı" ya da giriş ve çıkış da sayılınca "4 katmanlı" ağ diye anılır.
  - Boyut örneği: $400\times400$ giriş $\Rightarrow D = 160\,000$. $h^1$ 80 000, $h^2$ 40 000, çıkış 10 boyutlu seçilirse $W^1$: $80\,000\times160\,000$, $W^2$: $40\,000\times80\,000$, $W^3$: $10\times40\,000$ olur. Son katmanda ReLU yoktur.
- İleri yayılım (forward propagation) ve yanlılık (bias)
  - $h^1 = \max(0, W^1x + b^1)$, $x\in\mathbb{R}^D$, $W^1\in\mathbb{R}^{N_1\times D}$, $b^1, h^1\in\mathbb{R}^{N_1}$ (ekrandan, 00:20:00).
  - Yanlılık olmazsa uydurulan fonksiyon hep merkezden (orijinden) geçmek zorunda kalır. Yanlılık fonksiyonu aşağı ya da yukarı kaydırır.
  - $x$'in sonuna 1 eklenirse ($D+1$ boyut) $b$, $W$ matrisinin son sütunu olarak matrisin içine alınabilir.
  - $u = \max(0, v)$ ReLU'dur. Her çıkış birimi önceki katmanın bütün birimlerini kullandığı için bu katmana "tam bağlı" (fully connected) denir.
- Gösterim biçimleri
  - Blok gösterim, ağırlık bloğu + ayrı ReLU bloğu, nokta (nöron) gösterimi ve bağlantı çizgili gösterim aynı işlemi anlatır. Bağlantı çizgisi $w^{k+1}_{i,j}$, $W^{k+1}$ matrisinin bir elemanıdır (ekrandan, 00:25:00).
  - Nöron gösterimi biyolojik benzetmeden gelir. Bugün yaklaşım daha çok "fonksiyonların bileşimi" ve türevin geriye yayılmasıdır. 160 000 girişli bir imgede nöron gösterimi çizilemez, blok gösterim kullanılır.
- Neden doğrusal olmayan fonksiyon, neden çok katman
  - Doğrusal fonksiyonların bileşimi yine doğrusaldır: $W^3W^2W^1x = Wx$. Ağ tek katmanlı lojistik regresyona indirgenir (ekrandan, 00:30:00).
  - Doğrusal ayraç (2B'de doğru, 3B'de düzlem, daha yüksek boyutta hiperdüzlem) doğrusal ayrılamayan problemi çözemez.
  - ReLU parçalı doğrusal bir döşeme yapar: eşleme yerel olarak doğrusaldır, türevi basittir (0 ya da 1).
  - Katmanlar hiyerarşik temsil kurar: ilk katmanlar Sobel benzeri kenar filtrelerine, orta katmanlar daire, yay, dikdörtgen gibi parçalara, son katmanlar daha karmaşık özelliklere benzer.
  - Dağıtık temsil: aynı özellik (ör. tekerlek) birden çok sınıfta (kamyon, motosiklet) işe yarar (ekrandan, 00:35:00).
- Gizli birimlerin yorumu ve ağ tasarımı
  - Gizli birim bir sınıflayıcı ya da özellik bulucu olarak görülebilir. Klasik yaklaşımda Harris bölgelerinden 128 boyutlu SIFT özellikleri çıkarılıp sınıflayıcıya (SVM, KNN, YSA) verilir. Sinir ağında özellik çıkarmayı ilk katmanlar yapar, son katmanlar klasik bir YSA gibidir (ekrandan, 00:40:00).
  - Katman ve gizli birim sayısının kesin cevabı yoktur: çapraz doğrulama ya da hiperparametre arama kullanılır. Ağ genişleyip derinleştikçe eşleme karmaşıklaşır.
  - Ağırlıklar ve yanlılıklar sıfıra yakın, sıfır olmayan rastgele küçük değerlerle başlatılır, sonra öğrenilir.
- Ağın kalitesi: softmax ve negatif log-olabilirlik kaybı
  - Etiket tek-sıcak (one-hot) vektördür: $y = [0\,0 \dots 0\,1\,0 \dots 0]$, $C$ sınıf.
  - Softmax (ekrandan, 00:50:00): $p(c_k = 1 \mid x) = \dfrac{e^{o_k}}{\sum_{j=1}^{C} e^{o_j}}$. Üstel fonksiyon değerleri pozitif yapar ve sırayı korur (hatta farkı açar), toplama bölmek toplamı 1 yapar.
  - Örnek başına kayıp: $L(x, y; \theta) = -\sum_j y_j \log p(c_j \mid x)$. $y$ tek-sıcak olduğu için yalnız doğru sınıfın $-\log p$ terimi kalır. $p \to 1$ iken kayıp 0'a, $p \to 0$ iken sonsuza gider.
  - Dikey çizgi koşullu olasılık gösterimidir: $P(\text{yağmur} \mid \text{bulut})$.
- Eğitim: kaybın en küçüklenmesi
  - $\theta^* = \arg\min_\theta \sum_{n=1}^{P} L(x^n, y^n; \theta)$. $\theta$ bütün $W$ ve $b$'leri içerir, yıldız optimum değeri gösterir (ekrandan, 00:45:00).
  - Gradyan inişi: $x_1 = x_0 - \eta \dfrac{dy}{dx}$. Türev pozitifse sola, negatifse sağa gidilir. Çok boyutta türevler vektörü gradyandır $\nabla f = \left(\tfrac{\partial f}{\partial x_1}, \tfrac{\partial f}{\partial x_2}\right)$ (ekrandan, 01:20:00).
- Geri yayılım (backpropagation)
  - Karmaşık bileşik fonksiyonun gradyanı zincir kuralıyla adım adım alınır (Rumelhart vd., Nature 1986).
  - Softmax girişine göre türev (ekrandan, 01:50:00): $\dfrac{\partial L}{\partial o} = p(c \mid x) - y$.
  - Zincir kuralı: $\dfrac{\partial L}{\partial W^3} = \dfrac{\partial L}{\partial o}\dfrac{\partial o}{\partial W^3}$, $\dfrac{\partial L}{\partial h^2} = \dfrac{\partial L}{\partial o}\dfrac{\partial o}{\partial h^2}$. Bir önceki adımda bulunan türev yeniden kullanılır, her katmanda yalnız yerel türev gerekir.
  - BPROP yalnız ReLU ile çalışmaz, hemen her yerde türevlenebilir her dönüşümle çalışır. Maliyeti yaklaşık iki FPROP kadardır. FPROP ve BPROP birbirinin eşidir (dual): toplama düğümü geri yönde kopyalamaya, kopyalama düğümü toplamaya dönüşür (ekrandan, 02:00:00).
- Optimizasyon
  - SGD (mini-batch üzerinde): $\theta \leftarrow \theta - \eta \dfrac{\partial L}{\partial \theta}$, $\eta\in(0,1)$ (ekrandan, 02:05:00).
  - Momentumlu SGD: $\theta \leftarrow \theta - \eta\Delta$, $\Delta \leftarrow 0.9\Delta + \dfrac{\partial L}{\partial \theta}$.
  - Güncelleme ne bütün veri kümesinden sonra ne de her örnekten sonra yapılır; mini-batch'ler (ör. 1000 imge) tavsiye edilir.
- Matlab oyuncak kodu (ekrandan, 02:10:00)
  - F-PROP döngüsü, son katmanda doğrusal olmayan fonksiyonsuz hesap ve softmax; çapraz entropi kaybı; B-PROP'ta `dh = prediction - target`, `Wgrad`, `bgrad`, `dh{i-1}`; `lr/batch_size` ile güncelleme.

## Hocanın Özellikle Vurguladığı Kısımlar

- Doğrusal olmayan fonksiyon şarttır
  - Doğrusal katmanlar ne kadar çoğaltılırsa çoğaltılsın tek bir matris çarpımına indirgenir; doğrusal ayrılamayan problemi çözemez.
- Softmax'in üç isteği
  - Değerler pozitif olmalı, toplamları 1 olmalı ve en büyük değer yine en büyük kalmalı. Üstel fonksiyon ilk ikisini (sıralamayı koruyarak), toplama bölme üçüncüsünü sağlar.
- Geri yayılımın güzelliği
  - Önceki katmanda hesaplanan türev bir sonraki adımda yeniden kullanılır; bu yüzden hesap hızlıdır (yaklaşık iki ileri yayılım).
- Öğrenme oranı küçük olmalı
  - Gradyan doğrudan çıkarılırsa minimumun öbür tarafına atlanır, salınım olur. Küçük adımlarla gidilir.
- Gizli katmanlar özellik çıkarıcıdır
  - Klasik yöntemde elle çıkarılan (Harris + SIFT) özellikleri sinir ağında ilk katmanlar kendisi öğrenir.

## Kısa Tekrar Notları

- Sınıflandırma: tüm resme tek etiket; denoising: regresyon; OCR: yapılandırılmış tahmin.
- $h^k = \max(0, W^k h^{k-1} + b^k)$; son katman $o = W^3h^2$ (ReLU yok).
- $W$'nin satır sayısı çıkış boyutu, sütun sayısı giriş boyutudur.
- Yanlılık, $x$'e 1 eklenerek $W$'nin içine alınabilir.
- Doğrusal bileşim doğrusaldır, bu yüzden ReLU gibi doğrusal olmayan fonksiyon kullanılır.
- ReLU: türevi 0 ya da 1; 0 noktasında türev tanımsızdır.
- Katman sayısı: çapraz doğrulama ve hiperparametre araması.
- Başlangıç ağırlıkları: sıfıra yakın küçük rastgele değerler.
- Softmax: $p_k = e^{o_k}/\sum_j e^{o_j}$; kayıp: $-\sum_j y_j \log p_j$.
- $\partial L/\partial o = p - y$.
- $\theta^* = \arg\min_\theta \sum_n L(x^n, y^n; \theta)$.
- SGD: $\theta \leftarrow \theta - \eta\,\partial L/\partial\theta$; momentum: $\Delta \leftarrow 0.9\Delta + \partial L/\partial\theta$.
- BPROP maliyeti ≈ 2 × FPROP.

## Detaylı Açıklamalar

- Gözetimli öğrenmede model, $x$ girişini $y$ çıkışına eşleyen parametreli bir fonksiyondur. Sinir ağlarında bu fonksiyon basit fonksiyonların doğrusal olmayan bir bileşimi olarak kurulur. Her katman giriş vektörünü bir ağırlık matrisiyle çarpar, bir yanlılık ekler ve sonucu ReLU'dan geçirir. Hocanın sayısal örneğinde $400\times400$'lük bir imge vektöre çevrilince 160 000 boyutlu bir $x$ elde edilir. 160 000'den 10 sınıfa adım adım inmek için 80 000 ve 40 000 boyutlu ara katmanlar seçilir. Bir matris-vektör çarpımında çıkış boyutu satır sayısıyla belirlendiği için $W^1$'in 80 000 satırı ve 160 000 sütunu olmalıdır. Aynı mantıkla $W^2$ $40\,000\times80\,000$, $W^3$ ise $10\times40\,000$ boyutundadır (ara adım eklendi: $W^1$ bu durumda $1{,}28\times10^{10}$ eleman içerir, python ile doğrulandı).
- Yanlılık terimi olmadan $Wx$ her zaman orijinden geçen bir fonksiyon tanımlar. $b$ eklemek bu kısıtı kaldırır. Uygulamada $x$'in sonuna sabit 1 eklenip $b$, $W$'nin son sütunu yapılarak $[W \; b]\,[x;\,1] = Wx + b$ yazılabilir.
- Doğrusal olmayan fonksiyonun gerekçesi şudur: $o = W^3W^2W^1x$ ifadesinde matrislerin çarpımı tek bir matristir; bu durumda ağ, tek katmanlı bir doğrusal modele (slayta göre lojistik regresyona) indirgenir. Hocanın tahtaya çizdiği artı ve daire örneğinde sınıflar tek bir doğruyla ayrılamaz. ReLU gibi doğrusal olmayan fonksiyonlar birleştirildiğinde uzay parçalı doğrusal bölgelere ayrılır.
- Softmax ve negatif log-olabilirlik birlikte kullanılır. Ağın çıktısı $o$ herhangi bir gerçel sayı olabilir. Üstel fonksiyon her değeri pozitife çevirir ve monoton artan olduğu için en büyük değer en büyük kalır; farklar açılır. Bütün üstel değerlerin toplamına bölmek toplamı 1 yapar. Böylece $p$ vektörü sınıf olasılıkları olarak okunabilir. Kayıpta $y$ tek-sıcak olduğu için yalnız doğru sınıfın $-\log p$ değeri kalır: tahmin doğru ve eminse $p\approx1$, kayıp $\approx0$; tahmin yanlışsa $p$ küçük, kayıp büyüktür.
- Eğitim, bütün eğitim kümesi üzerindeki toplam kaybı $\theta$'ya göre en küçüklemektir. Bunun için gradyan inişi kullanılır: türevin ters yönünde küçük bir adım atılır ve bu yinelemeli olarak tekrarlanır. Gradyanın hesabı geri yayılımla yapılır. Önce $\partial L/\partial o = p - y$ bulunur. Sonra her katmanda zincir kuralıyla hem o katmanın ağırlıklarına göre türev hem de bir önceki katmanın çıktısına göre türev hesaplanır; ikincisi bir alt katmana aktarılır.
- Matlab oyuncak kodunda ileri yayılımda her katman için `nonlinearity` fonksiyonu hem çıktıyı (`h{i}`) hem yerel türevi (Jacobian, `jac{i}`) döndürür. Son katman doğrusal olmayan fonksiyon olmadan yeniden hesaplanıp softmax'e verilir. Kayıp, `-sum(sum(log(prediction) .* target)) / batch_size` ile mini-batch ortalaması olarak bulunur. Geri yayılım `dh = prediction - target` ile başlar ve katmanlardan geriye doğru `Wgrad`, `bgrad` ve `dh{i-1}` hesaplanır. Güncellemede gradyan `lr/batch_size` ile ölçeklenir.
- Ders sonrası not: Hoca −log grafiğini çizerken "tam sıfırda logaritma birdir" dedi; doğrusu $\log 1 = 0$'dır ve $x \to 0^+$ iken $\log x \to -\infty$, dolayısıyla $-\log x \to +\infty$ olur.
- Ders sonrası not: Hoca ReLU için sıfırda "discontinuity" olduğunu söyledi; ReLU'nun kendisi süreklidir, sıfırda süreksiz olan türevidir (bu yüzden 0'da türev tanımsızdır).
- Ders sonrası not: Hoca oyuncak koddaki `sum(dh{i}, 2)` içindeki 2'nin nereden geldiğini çözemedi. Matlab'da `sum(A, 2)` ikinci boyut (sütunlar) boyunca toplar; `dh{i}` matrisinde her sütun mini-batch'teki bir örnek olduğundan bu, yanlılık gradyanının batch içindeki örnekler üzerinden toplanması demektir (büyük olasılıkla slaytın kastettiği budur).
- Ders sonrası not: Hoca momentum formülündeki $\Delta$'yı bir katsayı gibi yorumladı. $\Delta$ aslında geçmiş gradyanların üstel ağırlıklı birikimidir (hız, velocity); her adımda eski değerin 0,9'u ile yeni gradyan toplanır ve parametre bu birikmiş yöne göre güncellenir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
