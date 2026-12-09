# 🎓 Doktora Yeterlik Sınavı: 2021-2022 Bahar

> [!WARNING]
> **Bu sorular öğrenciler tarafından hazırlanmıştır, resmî sınav kâğıdı değildir.**
> - Sınava giren öğrencilerin sınavdan sonra **hatırladıklarıyla** yazılmıştır. Bazı sorular hiç hatırlanmamış, bazıları eksik ya da farklı ifade edilmiş olabilir.
> - Sözlü sınav soruları kişiye ve jüriye göre değişir. Buradaki sorular bir öğrencinin kendi sözlüsünde karşılaştıklarıdır.
> - O dönemki sınav kuralları bugünkünden farklı olabilir.

[⬅️ Tüm dönemler](../)

## 📝 Yazılı Sınavda Hatırlanan Sorular

Öğrencilerin yazdığı belge: [yazili_sorular_hatirlanan.pdf](./yazili_sorular_hatirlanan.pdf)

- **Bilgisayarla Görme:** Local contrast normalization, Harris corner, modified Hough transform. CNN doğru-yanlış: max pooling görüntü boyutunu ikiye katlar mı, CNN segmentation yapabilir mi, PyTorch kullanan biri loss fonksiyonunun türevini elle girmeli mi, [1 2 1; 0 0 0; −1 −2 −1] filtresi averaging ve kenar bulma olarak ikiye ayrılabilir mi?
- **Biyomedikal / Uzaktan Algılamada İşaret ve Görüntü İşleme:** Matris üzerinde Laplacian işlemi. Verilen matrisin histogramı, kümülatif histogramı ve automatic contrast işlemi. 20 elemanlı sinyalin ortalama, varyans, standart sapma, medyanı ve box plot'u. 360 Hz örneklemede aliasing olmadan yakalanabilecek en yüksek frekans.
- **Derin Öğrenme (öğrencilere göre her dönem benzer sorular):** Hebbian öğrenmeyle ağırlık hesabı. 32×32×3 görüntüyle başlayan CNN şemasını çizin, her katmandaki eleman sayısını yazın.
- **Hesaplamalı Anlambilim (öğrencilere göre her dönem benzer sorular):** Markov süreçleri. Üç word embedding yöntemini yazıp açıklayın.
- **Veri Madenciliği:** (100,100) → (30,70) ve (70,30) olarak ayrılan karar ağacı için information gain.
- **Makine Öğrenmesi:** Cosine ve Öklid mesafesine göre 1-NN tahmini. w1 = w2 = 1 ve eşik fonksiyonlu (y ≥ 2 ise 1) nöron hangi lojik operatördür (AND)? Hangi örnekler silinirse SVM karar sınırı değişir?
- **Doğal Dil İşlemeye Kavramsal Bakış:** TF ve IDF hesabı. Doküman-terim matrisi hazırlayın, her terimin IDF'sini ve "image" teriminin tf·idf değerini bulun.
- **Paralel ve Dağıtık Programlama:** "Synchronization" problemine diğer clock synchronization algoritmalarından farklı yaklaşan algoritma hangisidir (Cristian's, Berkeley, Logical clock, GPS)?
- **Sayısal Video İşleme:** Optical flow varsayımları, shot boundary detection, background subtraction, motion estimation.
- **Kollektif Öğrenme:** T tekil öğrenicinin oy çokluğuyla birleştirilmesinde sonuç kararı. Maksimum derinliğin öğrenmeye etkisi (öğrenci tam hatırlamıyor).
- **Nesneye Dayalı Tasarım ve Modelleme:** Verilen UML sınıf diyagramı hangi tasarım desenidir? Adapter ile Proxy farkı.
- **İleri İşletim Sistemleri:** Mikro kernel mimarisi. Kullanıcı seviyesi iş parçacıkları, avantaj ve dezavantajları.
- **Veri Sıkıştırma:** Entropi nedir, 4 harfli alfabede harf dağılımı değişince entropinin değişimi.
- **Yazılım Kalitesi ve Test Teknikleri:** Üniversite kayıt sistemi için tasarım testi senaryosu.
- **Yazılım Proje Yönetimi:** Online kurs kayıt sistemi için iş akışı, milestone'lar ve efor tabloları. Function-oriented metrics, size-oriented metrics, software cost estimation techniques.
- **İleri Bilgisayar Mimarisi (öğrenciye göre cevaplar ders sunumlarında):** Üç adresli makine kodunda veri bağımlılıklarını (RAW, WAW, WAR) bulun. 32 bit adres, 512 KB cache, 32 byte blok: toplam satır sayısı, direct-mapped eşleme ve Tag/Line/Word bit sayıları.

## 🗣️ Sözlü Sınavda Hatırlanan Sorular (16.05.2022)

Öğrencilerin yazdığı belge: [sozlu_sorular_hatirlanan_2022-05-16.pdf](./sozlu_sorular_hatirlanan_2022-05-16.pdf)

- **Makine öğrenmesi / görüntü / NLP:** Gradient descent avantaj ve dezavantajları. HOG. Overfitting ve çözümleri. Harris corner. NLP'de data augmentation. Doküman karşılaştırma ve terim/doküman temsili, cosine similarity. Ortalama, standart sapma, kovaryans, varyans, korelasyon ilişkisi. SVM ve kernel trick. Entropi (4 sınıflı eşit dağılımlı küme). Feature selection ve extraction yöntemleri. Nöral ağ nasıl öğrenir, softmax, CNN'de konvolüsyon ve korelasyon, CNN ile klasik feature çıkarma karşılaştırması. N-gram'da n'nin doğruluğa etkisi.
- **Veri Sıkıştırma:** Entropi tanımı ve formüldeki eksi işaretinin nedeni. RLE'yi tahtada uygulama. Huffman ağacı çizdirme. Prefix tabanlı sıkıştırma algoritmaları.
- **Yazılım Proje Yönetimi (dış jüri ve Oya Hoca):** CI/CD pipeline'ı ve araçları, development'tan canlıya branch ve pull request adımlarıyla pipeline çizimi. Docker ve container mimarisi, sanallaştırma ile farkı. Release management. Proje milestone'ları. Agile ve waterfall, Scrum ve Kanban.
- **Yazılım Kalitesi ve Test Teknikleri (dış jüri):** Birim test. Alfa, beta, smoke, kara kutu ve saydam kutu testleri. Bu testlerin CI/CD pipeline'ındaki yeri.
- **İleri Bilgisayar Mimarisi (Betül Hoca):** RISC ve CISC. Virtual memory. Load, immediate, add, store gibi makine komutları. Add sonucu nereye yazılır?
- **Doğal Dil İşleme (Betül Hoca, Banu Diri):** Metin sınıflandırma yöntemleri ve seçim kriteri. Az etiketli, çoğunluğu etiketsiz veriyle sınıflandırma (yarı denetimli öğrenme).
- **Diğer sorular:** 10 frame'den 11.'yi tahmin eden ağ (RNN), RNN ile dense ağ farkı, LSTM ile RNN farkı. Genetik algoritma. Reinforcement learning'de ağırlık güncelleme, reward'dan loss üretme. Vanishing ve exploding gradient. Binary search, recursive faktöriyel ve karmaşıklığı (f(x−1)+f(x−1) için 2ⁿ). Kategorik ve sayısal veri, mod. Üstel dağılımın 0'dan sonsuza integrali (1). Derin öğrenmenin neden şimdi yaygınlaştığı. A* algoritması. Bir unsupervised learning örneği.
