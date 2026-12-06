# Ders 7 Çalışma Özeti

## Genel Konular

- Ders kaynağı ve kapsam
  - Konu, Stanford CS231n (Deep Learning for Computer Vision) dersinin 7. hafta slaytlarından "Recurrent Neural Networks" (yinelemeli sinir ağları, RNN) başlığıdır (ekrandan, 00:15:00). Slayt akışında bazı bölümler atlandı.
  - RNN'ler görme ile doğal dil işlemenin birleştiği uygulamalar (görüntü altyazılama, video altyazılama) için anlatıldı.
- Dizi işleme mimarileri (ekrandan, 00:20:00)
  - One to one: bir girdi, bir çıktı. "Vanilla" sinir ağı; örnek: CIFAR-10 görüntüsünü 10 sınıftan birine atamak.
  - One to many: bir girdi, çok çıktı. Örnek: görüntü altyazılama (image captioning); girdi bir görüntü, çıktı bir kelime dizisi.
  - Many to one: çok girdi, bir çıktı. Örnek: videodan eylem tahmini (koşma, yürüme, oturma, zıplama); video kareleri art arda verilir, tek bir eylem etiketi üretilir.
  - Many to many: çok girdi, çok çıktı. Örnekler: video altyazılama (kare dizisi → altyazı) ve kare düzeyinde video sınıflandırma.
  - Ortak nokta: bir sonraki çıktı üretilirken önceki girdilerden de yararlanılır. "Recurrent" (tekrarlayan) adı buradan gelir.
- RNN'in temel fikri
  - Gizli katmanın ürettiği durum (state), bir sonraki zaman adımında yeniden girdi olarak kullanılır. Ana fikir: RNN'in bir iç durumu vardır ve dizi işlendikçe güncellenir.
  - Açılmış (unrolled) RNN: tek bir döngülü yapı zaman adımlarına açılarak $x_1, x_2, \dots, x_t$ girdileri ve $y_1, y_2, \dots, y_t$ çıktılarıyla gösterilir (ekrandan, 00:25:00). Girdiler art arda gelen video kareleri ya da kelimeler olabilir.
- Gizli durum güncellemesi ve çıktı
  - $h_t = f_W(h_{t-1}, x_t)$: $x_t$ o anki girdi vektörü, $h_{t-1}$ eski durum, $h_t$ yeni durum.
  - $y_t = f_y(W_{hy} h_t)$: çıktı, yeni durumun bir ağırlık matrisiyle çarpılmasıyla elde edilir.
  - Her zaman adımında aynı fonksiyon ve aynı parametre kümesi ($W$) kullanılır.
  - Vanilla (Elman) RNN: $h_t = \tanh(W_{hh} h_{t-1} + W_{xh} x_t)$, $y_t = W_{hy} h_t$ (ekrandan, 00:30:00). Hoca bu slaytı atladı.
- Somut örnek: art arda gelen 1'leri bulan RNN (ekrandan, 00:35:00 ve 00:40:00)
  - Girdi dizisi `0 1 0 1 1 1 0 1 1`, istenen çıktı `0 0 0 0 1 1 0 0 1`. Bir 1, önceki adımda da 1 geldiyse çıktı 1 olur. Many to many dizi modelleme görevidir.
  - Gizli durumun tutması gereken bilgi: önceki girdi ve şu anki $x$ değeri.
  - Gizli durum üç satırlı sütun vektörüdür: $h_t = [\text{current}, \text{previous}, 1]^T$. Başlangıç durumu $h_0 = [0, 0, 1]^T$.
  - Ağırlıklar: $W_{xh} = [1, 0, 0]^T$, $W_{hh}$ satırları $[0,0,0]$, $[1,0,0]$, $[0,0,1]$, $W_{yh} = [1, 1, -1]$. Güncelleme $h_t = \mathrm{ReLU}(W_{hh} h_{t-1} + W_{xh} x_t)$, çıktı $y_t = \mathrm{ReLU}(W_{yh} h_t)$.
  - $W_{hh}$'nin ikinci satırı $[1,0,0]$, önceki durumdaki "current" değerini yeni durumun "previous" satırına kopyalar.
- Hesaplama grafiği (ekrandan, 00:45:00 ve 00:50:00)
  - Açılmış hesaplama grafiğinde her adımda aynı ağırlık matrisi yeniden kullanılır; girdi ve eski durum değişir, $W$ değişmez.
  - Many to many: her adımın çıktısının bir kaybı vardır ($L_1, L_2, L_3, \dots$); bunlar birleştirilerek toplam kayıp elde edilir.
  - Many to one: tek çıktı vardır ama bütün önceki durumlar dolaylı olarak bu çıktıya katkı verir.
  - One to many: sonraki adımların girdisi olarak bir önceki adımın çıktısı ($y_1, y_2, \dots$) verilir; sıfır da verilebilir.
- Zamanda geri yayılım
  - Bütün dizi verilip toplam kayıp hesaplanır, hata geri yayılarak ağırlıklar güncellenir.
  - Kesilmiş (truncated) zamanda geri yayılım: dizi parçalara bölünür (örneğin 20 karelik dizi üç parçaya) ve parça parça işlenir.
- Karakter düzeyinde dil modeli (ekrandan, 00:55:00)
  - Sözlük $[h, e, l, o]$; her harf dört bitlik one-hot vektörle verilir. "hello" kelimesinin harfleri sırayla girilir, her adımda bir sonraki harf tahmin edilir.
  - Çıkış katmanına softmax eklenir. "h" girdisinde softmax çıktısının en büyüğü 0,84 ile ikinci satırdır, yani "e". "e" girdisinde en büyük değer 0,50 ile üçüncü satırdır, yani "l".
  - Test zamanında karakterler tek tek örneklenir ve modele geri verilir. Bu yapıya bir gömme (embedding) katmanı da eklenebilir.
- RNN'in avantajları ve dezavantajları (ekrandan, 01:00:00)
  - Avantajlar: her uzunlukta girdi işlenebilir; $t$ adımındaki hesap (teoride) çok geriden bilgi kullanabilir; daha uzun girdi için model boyutu artmaz; her adımda aynı ağırlıklar uygulanır.
  - Dezavantaj: yinelemeli hesaplama yavaştır; aynı modül döngüde art arda çağrıldığı için paralel işlem zorlaşır.
- Görüntü altyazılama (ekrandan, 01:05:00)
  - Test görüntüsü bir CNN'den (conv-64 … conv-512 ve maxpool blokları, FC-4096 katmanları) geçirilir. ImageNet'in 1000 sınıfına çıktı üreten son katmanlar atılır, öznitelik vektörü RNN'e bağlanır.
  - `<START>` belirteciyle başlanır; ilk çıktı "straw" (hasır), bu bir sonraki adımın girdisi olur ve "hat" (şapka) üretilir; ardından `<END>` belirteci gelir.
  - Başarılı örnekler: valizde oturan kedi, ağaç dalında oturan kedi, çimde frizbiyle koşan köpek.
  - Başarısız örnekler (ekrandan, 01:10:00): kürk giyen kadın için "elinde kedi tutan kadın", cep telefonu tutan el için "masada bilgisayar faresi tutan kişi" gibi.
- Diğer uygulamalar ve RNN türevleri
  - Görsel soru cevaplama (Visual Question Answering) ve görüntüler hakkında diyalog (Visual Dialog).
  - LSTM (Long Short-Term Memory) RNN'in bir türevidir; 1997'de Neural Computation dergisinde sunuldu. Ayrıntısına girilmedi.

## Hocanın Özellikle Vurguladığı Kısımlar

- Aynı ağırlıkların her adımda kullanılması
  - Girdi ve eski durum değişse de $W$ matrisi bütün zaman adımlarında aynıdır. Hoca bunu birkaç kez "önemli bir nokta" diye tekrarladı.
- Açılmış yapı gerçekte bir döngüdür
  - Açılmış çizimdeki art arda gizli katmanlar gerçekte yoktur; aynı modül döngü içinde tekrar tekrar çağrılır. Bu yüzden RNN'ler yavaş çalışır.
- Art arda 1'leri bulma örneği
  - Hoca örneği RNN'in mantığını en iyi anlatan örnek olarak niteledi: önceki durumu bilmeden art arda gelen iki 1 tanınamaz. Kodun tamamını çalıştırıp çıktının beklenen diziyle aynı olduğunu gösterdi.
- Görme ile doğal dil işlemenin birleşmesi
  - Görüntüden yalnız bölge işaretlemek yerine metin (örneğin tıbbi görüntüden rapor) üretebilen modeller bugün en çok istenen çalışmalar arasındadır; iki alanın birlikte çalışması gerekir.

## Kısa Tekrar Notları

- Dört mimari: one to one (sınıflandırma), one to many (görüntü altyazılama), many to one (eylem tahmini), many to many (video altyazılama).
- $h_t = f_W(h_{t-1}, x_t)$, $y_t = f_y(W_{hy} h_t)$; aynı $W$ her adımda.
- Vanilla RNN: $h_t = \tanh(W_{hh} h_{t-1} + W_{xh} x_t)$.
- Art arda 1 örneğinde gizli durum $[\text{current}, \text{previous}, 1]^T$, $h_0 = [0,0,1]^T$, çıktı $\mathrm{ReLU}(\text{current} + \text{previous} - 1)$.
- Many to many'de adım kayıpları birleştirilir; one to many'de önceki çıktı sonraki adımın girdisidir.
- Uzun diziler için kesilmiş zamanda geri yayılım kullanılır.
- Karakter düzeyinde dil modeli: one-hot girdi, softmax çıktı, örneklenen karakter geri beslenir.
- RNN: her uzunlukta girdi, sabit model boyutu; ama yavaş.
- Görüntü altyazılama: CNN öznitelik vektörü → RNN, `<START>` … `<END>`.
- Altyazı değerlendirmesi, insanların yazdığı birden çok referans cümleyle örtüşmeye bakılarak yapılır.

## Detaylı Açıklamalar

- **Neden yinelemeli yapı?** Sıradan bir sinir ağı her girdiyi bağımsız işler. Video kareleri, kelimeler ya da bir sayı dizisi gibi sıralı verilerde ise bir adımın doğru yorumu önceki adımlara bağlıdır. RNN, gizli katmanın o adımda ürettiği değeri bir sonraki adıma ek girdi olarak taşır. Böylece $t$ anındaki çıktı hem $x_t$'ye hem de geçmişin özeti olan $h_{t-1}$'e bağlı olur. Açılmış çizim bunu zaman adımlarına yayılmış bir zincir gibi gösterir, ama uygulamada aynı ağırlıklarla çalışan tek bir modül vardır.

- **Art arda 1'leri bulma örneği adım adım.** Gizli durumun ilk satırı o anki girdiyi, ikinci satırı bir önceki girdiyi tutar, üçüncü satır sabit 1'dir (sapma terimi gibi). $W_{xh} x_t$ yeni girdiyi ilk satıra yazar. $W_{hh}$'nin ikinci satırı $[1,0,0]$ olduğu için eski durumun "current" değeri yeni durumun "previous" satırına kaydırılır; üçüncü satır $[0,0,1]$ sabit 1'i korur. Çıktı ağırlığı $[1, 1, -1]$ ile $y_t = \mathrm{ReLU}(\text{current} + \text{previous} - 1)$ olur; bu yalnız iki değer de 1 iken 1 verir. Slayttaki kod (ekrandan, 00:40:00):

  ```python
  w_xh = np.array([[1], [0], [0]])
  w_hh = np.array([[0, 0, 0],
                   [1, 0, 0],
                   [0, 0, 1]])
  w_yh = np.array([1, 1, -1])
  x_seq = [0, 1, 0, 1, 1, 1, 0, 1, 1]
  h_t_prev = np.array([[0], [0], [1]])
  for t, x in enumerate(x_seq):
      h_t = relu(w_hh @ h_t_prev + (w_xh @ x))
      y_t = relu(w_yh @ h_t)
      h_t_prev = h_t
  ```

  Slaytta kodun eksik parçaları olduğu belirtilir (`relu` tanımı ve `numpy` içe aktarımı yok). Bu parçalar eklenip kod Python ile çalıştırıldığında çıktı `0 0 0 0 1 1 0 0 1` olur, yani slayttaki $Y$ sütunuyla aynıdır (ajan tarafından kontrol edildi).

- **Hesaplama grafiği ve kayıp.** Many to many yapıda her adımın çıktısı kendi kaybını üretir. Bu kayıplar birleştirilerek tek bir kayıp elde edilir ve geri yayılım bu kayıp üzerinden bütün adımlara uygulanır. Aynı $W$ her adımda kullanıldığı için gradyanlar da aynı matriste birikir. Dizi çok uzunsa bütün diziyi bir kerede geri yaymak yerine dizi parçalara bölünür (kesilmiş zamanda geri yayılım).

- **One to many yapıda sonraki girdiler.** Görüntü altyazılamada tek girdi görüntüdür. Sonraki adımlarda yeni bir girdi olmadığı için ya sıfır verilir ya da (daha iyisi) bir önceki adımda üretilen kelime girdi yapılır. Bu, "bir kelimeyi biliyorsam sonrakini tahmin ederim" mantığıdır ve dil modellerine bağlanır.

- **Karakter düzeyinde dil modeli.** "hello" örneğinde her harf one-hot vektördür ($h = [1,0,0,0]^T$, $e = [0,1,0,0]^T$, $l = [0,0,1,0]^T$). Her adımda çıkış katmanı softmax'ten geçirilir ve en olası harf seçilir. Slayttaki softmax değerleri (ekrandan, 00:55:00): "h" girdisinde $[0.03, 0.84, 0.00, 0.13]$ → "e"; "e" girdisinde $[0.25, 0.20, 0.50, 0.05]$ → "l". Model ikinci adımda yalnız "e"yi değil, gizli durum üzerinden önceki "h"yi de bildiği için "l" tahmin eder.

- **Görüntü altyazılamada değerlendirme.** Her test görüntüsü için birkaç kişinin yazdığı referans cümleler vardır. Modelin ürettiği cümle bunlarla karşılaştırılır; örtüşen kelimelerden puan alınır, referansta olmayan fazla kelimeler (örneğin yanlışlıkla bulunan "kedi") ceza getirir. METEOR gibi metriklerin ayrıntısı doğal dil işleme derslerinde görülür.

> **Ders sonrası not:** Hoca vanilla RNN slaytını "tanh yerine genelde ReLU kullanıyoruz" diyerek atladı. Bu CNN'ler için geçerlidir; klasik (vanilla/Elman) RNN'lerde gizli durum için büyük olasılıkla en yaygın seçim yine tanh'tır. Derste incelenen somut örnek ise ReLU kullanır.

> **Ders sonrası not:** Avantaj/dezavantaj slaytında (ekrandan, 01:00:00) ikinci bir dezavantaj da yazılıdır: "In practice, difficult to access information from many steps back" (pratikte çok geriden bilgiye erişmek zordur). Hoca bu maddeyi okumadı.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
