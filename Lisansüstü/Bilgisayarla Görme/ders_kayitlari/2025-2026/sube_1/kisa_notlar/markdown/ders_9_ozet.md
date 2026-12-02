# Ders 9 Çalışma Özeti

## Genel Konular

- Dersin biçimi
  - Dönemin son oturumunda konular bitmiş olduğu için bir öğrenci, OCR (optik karakter tanıma) üzerine 2025 yılında Scientific Reports dergisinde yayımlanan "OCRNet" makalesini sundu; hoca sunum boyunca sorular sordu ve sonunda çalışmayı değerlendirdi (ekrandan, 00:30:00).
- Problem: dinamik ortamda karakter tanıma
  - OCR, ekranda, tabelada ya da kâğıtta görülen yazıyı otomatik olarak algılayıp metne çeviren sistemlerin genel adıdır.
  - Makalenin amacı, görme engelli kişilerin sokakta ya da günlük hayatta kameraya tuttukları yazıyı okuyup sese çeviren, gerçek zamanlı çalışan bir yardımcı sistemdir.
  - Bilgisayar metni ya da düzenli belge için iyi çalışan sistemler, dinamik ortamda (ışık değişimi, gölge, gürültü, ince ya da birbirine karışmış harfler) zorlanır.
  - Eski yaklaşımlar (Tesseract ve basit algoritmik yöntemler) yerini CNN, RNN, Vision Transformer ve metin transformer'larına bırakmıştır.
- Önceki çalışmalar (Tablo 1, ekrandan, 00:10:00)
  - Improved ResNet tabanlı ayrılabilir evrişim (2022): 99.82 (MNIST), 98.79 (YHDD).
  - CNN (2022, alfanümerik, ICDAR): 81.4; Hybrid CNN-SVM (2023): 98.45; Deep CNN (2024): 65 ve 85; Custom CNN (3 Conv + Dense + Softmax, 2025): 98.42; DenseNet121 (2025): 94.16.
- OCRNet yöntem akışı
  - Ön işleme: ikilileştirme (binarization), genişletme (dilation), aşındırma (erosion), normalizasyon.
  - CNN ile öznitelik çıkarma: 6 evrişim bloğu; her blokta evrişim, batch normalization, max pooling ve dropout.
  - Sıralı işleme: global ortalama havuzlama (GAP) ve ardından GRU katmanları.
  - Tam bağlı katman ve çıktı katmanı ile 62 sınıftan biri tahmin edilir; çıkan metin Raspberry Pi üzerinde sese çevrilip hoparlörden verilir.
- Ön işleme ayrıntısı
  - İkilileştirmede her piksel bir eşikle karşılaştırılır: eşiği geçen piksel 1 (harfin parçası), geçmeyen 0 (arka plan) olur. Eşik her görüntü için otomatik seçilir. <!-- BELİRSİZ: Eşik seçim formülü ekranda görülmedi; sunucu "her eşik denenip aradaki fark en yüksek olan seçiliyor, argmin/argmax" dedi. -->
  - Genişletme, inceldiği ya da kopduğu için kaybolan harf çizgilerini tamamlar; aşındırma arka plandaki küçük gürültüleri temizler.
- Derinlemesine ayrılabilir evrişim (ekrandan, 00:15:00)
  - Blok 1-4 düşük ve orta seviye uzamsal öznitelikleri, blok 5-6 daha soyut, üst seviye örüntüleri yakalar. Blok 5 ve 6 derinlemesine ayrılabilir evrişimle (depthwise separable convolution) kuruldu.
  - Derinlemesine evrişim: her giriş kanalına tek bir $D_k \times D_k$ filtre uygulanır:
    $F_{dw}(x,y,c) = \sum_{j=0}^{D_k-1}\sum_{k=0}^{D_k-1} I(x+j,y+k,c)\cdot w_{dw}(j,k,c)$
  - Noktasal evrişim: $1\times 1$ filtre ile tüm kanallar birleştirilir:
    $F_{pw}(x,y,c_{out}) = \sum_{c=1}^{c_{in}} F_{dw}(x,y,c)\cdot w_{pw}(c,c_{out}) + b_{pw}(c_{out})$
  - Hesap maliyeti $D_k^2\cdot c_{in}\cdot c_{out}$ (standart evrişim) yerine $D_k^2\cdot c_{in} + c_{in}\cdot c_{out}$ olur.
  - GAP: $M\times N$ boyutlu ve $C$ kanallı öznitelik haritasından her kanal için ortalama alınır, $1\times 1\times C$ vektör çıkar: $G(c) = \frac{1}{M\times N}\sum_{x=1}^{M}\sum_{y=1}^{N}F(x,y,c)$
  - GRU: sıfırlama kapısı (reset gate), güncelleme kapısı (update gate), tanh ile hesaplanan aday gizli durum ve çıktı gizli durumu ile karakter dizisindeki sıralı bağımlılıkları modeller.
- Veri seti ve donanım
  - 62 sınıf: 10 rakam + 26 büyük harf + 26 küçük harf; çok sayıda yazı tipi (Calibri, Times New Roman, Garamond, Baskerville gibi), farklı ışık ve gölge koşulları. <!-- BELİRSİZ: Sunucu yazı tipi sayısını bir yerde 3475, bir yerde "1300'e yakın" dedi; sınıf başına örnek sayısı da (örneğin "sıfır rakamı için 1374") karede görülmedi. -->
  - Ağ 43 katmanlıdır; yaklaşık 15 milyon parametre ile karşılaştırılan modellerin çoğundan küçüktür (SqueezeNet, DenseNet, MobileNet daha küçük).
  - Donanım: Raspberry Pi 4 Model B (2, 4 ya da 8 GB RAM seçenekli, dört çekirdekli ARM Cortex işlemci), kamera ve hoparlör.
- Sonuçlar
  - Genel: doğruluk %95, kesinlik (precision) %94, duyarlılık (recall) %95, F1 %96 (sunucunun aktarımı).
  - Beş katlı çapraz doğrulama ortalama doğruluğu (Tablo 7, ekrandan, 00:25:00): büyük harf 0.95, küçük harf 0.96, rakam 0.94.
  - Ablasyon (ekrandan, 00:30:00): yalnız blok 1-4 ile doğrulama doğruluğu %92-93 civarında doyuma ulaştı; standart evrişimli blok 5-6 eklenince %94'e, bunlar derinlemesine ayrılabilir evrişimle değiştirilince %95'e çıktı ve parametre sayısı ile çıkarım gecikmesi azaldı.

## Hocanın Özellikle Vurguladığı Kısımlar

- Karşılaştırmanın adilliği
  - Tablodaki önceki yöntemler aynı veri seti üzerinde test edilmemiş; hoca bunu "tuhaf" buldu. Farklı veri setlerindeki doğruluk değerleri doğrudan karşılaştırılamaz.
- Ablasyon çalışmasının anlamı
  - Bloklar eklendikçe performansın nasıl değiştiğini göstermek, her yeni katmanın katkısını ortaya koyar.
- Çalışmanın değeri
  - Model çok büyük değil; değerli kılan şey ucuz ve küçük bir donanımda (Raspberry Pi + kamera) çalışabilmesidir. Böyle bir çalışma için büyük donanım yatırımı gerekmez, çünkü hedef zaten küçük donanımdır.
- Geliştirme yönü
  - Bir sonraki adım yalnız yazıyı okumak değil, çevreyi algılayıp anlatan bir asistandır: trafik ışığı, merdiven, asansör düğmeleri, metro çıkış numaraları gibi.

## Kısa Tekrar Notları

- OCRNet = 43 katmanlı CNN + GRU hibrit modeli; 62 alfanümerik sınıf.
- Akış: ön işleme -> CNN öznitelik çıkarma -> GAP -> GRU -> tam bağlı katman -> metin -> metinden sese (Raspberry Pi).
- Ön işleme: ikilileştirme (eşikle 0/1), genişletme (kopuk çizgiyi tamamla), aşındırma (gürültüyü sil), normalizasyon.
- Derinlemesine ayrılabilir evrişim = derinlemesine ($D_k\times D_k$, kanal başına) + noktasal ($1\times 1$).
- Maliyet: $D_k^2 c_{in} c_{out}$ yerine $D_k^2 c_{in} + c_{in} c_{out}$.
- GAP her kanalı tek sayıya indirir: $M\times N\times C \rightarrow 1\times 1\times C$.
- Ablasyon: blok 1-4 ile %92-93, standart blok 5-6 ile %94, ayrılabilir blok 5-6 ile %95.
- Farklı veri setlerinde ölçülmüş doğruluklar doğrudan karşılaştırılamaz.

## Detaylı Açıklamalar

- Neden derinlemesine ayrılabilir evrişim?
  - Standart evrişimde her çıkış kanalı için tüm giriş kanallarını kapsayan $D_k\times D_k\times c_{in}$ boyutlu bir çekirdek vardır; bu yüzden piksel başına maliyet $D_k^2 c_{in} c_{out}$ olur. Ayrılabilir evrişim bu işi ikiye böler: önce her kanal kendi $D_k\times D_k$ filtresiyle ayrı ayrı süzülür, sonra $1\times 1$ evrişim kanalları karıştırır. Böylece maliyet $D_k^2 c_{in} + c_{in} c_{out}$ olur. Makalede bu yapı yalnız son iki blokta kullanılmış; ablasyon sonuçlarına göre hem doğruluk arttı hem parametre sayısı ve gecikme azaldı. Bu, modelin Raspberry Pi gibi bir uç cihazda (edge device) çalışabilmesi için önemlidir.
- Ön işlemenin rolü
  - Dinamik ortamda çekilen görüntüde arka plan, ışık farkları ve gürültü vardır. Arka plan ile yazı arasındaki piksel farkından yararlanılarak arka plan atılır ve yalnız metin bırakılır. İkilileştirmeden sonra genişletme ve aşındırma gibi morfolojik işlemler harf şekillerini düzeltir; normalizasyon değerleri ağa uygun aralığa getirir. Sunumda bir örnek görüntünün özgün, ikilileştirilmiş, genişletilmiş, aşındırılmış ve normalize edilmiş halleri sırayla gösterildi.
- Model ve donanım tartışması
  - Hoca, modelin cep telefonunda da çalışıp çalışamayacağını sordu. Raspberry Pi 4 Model B'nin RAM seçenekleri ve dört çekirdekli işlemcisi incelendi; modern bir cep telefonunun bu iş için yeterli olduğu düşünüldü. Model OCR ile metni çıkarıp metinden sese dönüştürmeyi de aynı küçük cihazda yapacak düzeye getirilmiştir.
- Sonuçların yorumu
  - Sunucu genel kesinliği %94, duyarlılığı %95 ve F1 değerini %96 olarak aktardı. F1, kesinlik ile duyarlılığın harmonik ortalamasıdır: $F1 = \frac{2PR}{P+R}$.
  - Ders sonrası not: $P=0.94$ ve $R=0.95$ ile $F1 \approx 0.945$ çıkar; harmonik ortalama iki değerin büyüğünü geçemez. Aktarılan %96 değeri büyük olasılıkla farklı bir ortalama alma biçiminden (örneğin sınıf ya da kat başına hesaplanıp ortalanmış değerler) gelmektedir.
- Uygulama fikirleri
  - Hoca ve öğrenciler, sistemin kitap okuma, tabela ve trafik levhası okuma, trafik ışığına göre "dur" uyarısı verme, merdiven ve asansör tarif etme, metro çıkışlarındaki numara ve durak adlarına göre doğru çıkışı söyleme gibi yönlere genişletilebileceğini konuştu. Bu tür bir sistem görme engelli kişilerin hareket kabiliyetini artırır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
