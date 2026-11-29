# Ders 8 Genişletilmiş Notu: Seminer Sunumları: Metin Veri Artırma Yöntemleri ve Ağ Güvenliği

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

Bu derste iki öğrenci seminer sunumu yaptı. İlk sunum metin veri artırma (text augmentation) yöntemlerini tanıtıp on veri seti üzerinde karşılaştıran deneysel bir çalışmaydı. İkinci sunum ağ protokolü ve bilgi güvenliğine giriş niteliğinde bir konu tanıtımıydı. Hoca her sunumdan sonra sorular sordu ve geri bildirim verdi. Aşağıda sunumların teknik içeriği ve hocanın akademik geri bildirimleri dersteki sırayla verilmiştir.

## İçindekiler

- 1. Veri artırma nedir, neden gerekir?
- 2. Metin artırmanın zorlukları
- 3. Literatürdeki metin artırma yöntemleri
- 4. Iterative Mask Fill
- 5. Vektör tabanlı artırma
- 6. Deney düzeni ve ilk sonuçlar
- 7. Eğitim sırası ve müfredat öğrenme
- 8. Sonuçlar, süreler ve sınırlılıklar
- 9. Birinci sunum üzerine soru-cevap
- 10. İkinci sunum: ağ ve bilgi güvenliği
- 11. İkinci sunum üzerine geri bildirim
- Örnek Sorular

## 1. Veri artırma nedir, neden gerekir?

Veri artırma (data augmentation), Türkçede veri çoğaltma ya da veri artırma olarak da geçer: elimizdeki eğitim örneklerinden yeni, yapay örnekler türetmektir. Sunucu ihtiyacı derin öğrenmenin doğasıyla açıkladı. Derin öğrenmede genel olarak daha çok veri daha iyi model demektir; derin öğrenmenin klasik makine öğrenmesi yöntemlerinden daha başarılı olmasının başlıca sebebi de bu olarak gösterilir. Yeni veri toplamak ilke olarak mümkündür, ancak bir noktadan sonra hem toplamak hem de etiketlemek maliyetli hale gelir. Veri artırma bu maliyeti azaltmanın bir yoludur.

Tek gerekçe veri azlığı değildir. Çok veri olsa bile artırma kullanılabilir, çünkü aşırı öğrenmeyi (overfitting) azaltır ve modelin veriyi tek bir açıdan değil farklı açılardan görmesini sağlar. Bu yüzden bir düzenlileştirme (regularization) tekniği olarak da kullanılır.

Veri artırma her veri türüne uygulanabilir: görüntü, metin, ses ya da tablo verisi. Literatürde en yaygın olduğu ve başarıyı en çok artırdığı alan görüntülerdir. Metin için ise çok daha az çalışılmıştır ve yapması da zordur; sunucuya göre bu azlık, alanı umut vadeden bir araştırma konusu yapmaktadır.

## 2. Metin artırmanın zorlukları

Sunucu farkı görüntü örneğiyle anlattı. Bir kedi resmini gri tonlamaya çevirmek, aynalamak ya da çeşitli geometrik dönüşümler uygulamak sonucu değiştirmez: görüntü hâlâ bir kedidir. Metinde ise bu işlemlerin karşılığı yoktur; metin döndürülemez, yakınlaştırılamaz. Bir cümlenin bir kısmını almak ya da kelimelerin yerini değiştirmek anlamı değiştirebilir. Anlam değişince üretilen örnek faydalı olmaktan çıkar, hatta modele zarar verir. Görüntülerde uygulanabilen türev alma gibi işlemleri metne uygulamak da zordur. Kısacası metnin kendine özgü zorlukları vardır; buna rağmen literatürde çeşitli yöntemler önerilmiştir.

## 3. Literatürdeki metin artırma yöntemleri

### 3.1 EDA: Easy Data Augmentation

En temel çalışma olarak EDA (Easy Data Augmentation Techniques) tanıtıldı (ekrandan, 00:05:00). EDA dört basit işlem kullanır:

- Random Insert (RI): veri tabanından rastgele bir kelime alınır ve cümlenin rastgele bir yerine eklenir.
- Random Delete (RD): cümleden rastgele bir kelime silinir.
- Random Swap (RS): cümledeki kelimelerin yerleri rastgele değiştirilir.
- Synonym Replacement (SR): rastgele seçilen bir kelime WordNet'teki eş anlamlısıyla değiştirilir.

Slayttaki tablo, aynı örnek cümlenin her işlemle nasıl değiştiğini gösteriyordu (ekrandan, 00:05:00):

| İşlem | Cümle |
|---|---|
| Yok | A sad, superior human comedy played out on the back roads of life. |
| SR | A *lamentable*, superior human comedy played out on the *backward* road of life. |
| RI | A sad, superior human comedy played out on *funniness* the back roads of life. |
| RS | A sad, superior human comedy played out on *roads* back *the* of life. |
| RD | A sad, superior human out on the roads of life. |

Sunumdaki çalışmada EDA'nın kodu doğrudan kullanıldı; ayrıca eş anlamlı değiştirme bir de word2vec ile yapıldı. word2vec bir kelimeye en yakın kelime vektörlerini döndürür; bunlardan biri seçilip kelimenin yerine konur.

### 3.2 AEDA: An Easier Data Augmentation

EDA'dan sonra çıkan AEDA daha da basittir: cümlenin rastgele yerlerine noktalama işaretleri eklenir ve yazarlar bunun başarılı olduğunu bildirir. Slayttaki örnekler (ekrandan, 00:05:00):

| | Cümle |
|---|---|
| Özgün | a sad , superior human comedy played out on the back roads of life . |
| Aug 1 | a sad , superior human comedy played out on the back roads ; of life ; . |
| Aug 2 | a , sad . , superior human ; comedy . played . out on the back roads of life . |
| Aug 3 | : a sad ; , superior ! human : comedy , played out ? on the back roads of life . |

### 3.3 Geri çeviri (back translation)

Yaygın kullanılan bir başka yöntem geri çeviridir. Metin önce başka bir dile çevrilir, sonra o dilden yeniden özgün dile çevrilir. Çeviri birebir olmadığı için cümle az da olsa değişir ve yeni bir örnek elde edilir; bu örnek veri setine eklenir. Sunucu burada da araştırılabilecek sorular olduğunu belirtti: ara dil olarak benzer dil ailesinden bir dil mi, yoksa ilgisiz bir dil mi seçilmeli?

### 3.4 GPT-2 ile metin üretimi

GPT, önündeki kelimelere bakarak sonraki kelimenin olasılığını tahmin eden bir dil modelidir ve özgün, yeni cümleler üretebilir. Sunumdaki çalışmada şöyle kullanıldı: veri setindeki her metin rastgele bir yerinden bölündü, ilk kısım modele verilip "kalanını devam ettir" denildi. Model metni özgünden farklı biçimde devam ettireceği için yeni bir cümle oluşur.

### 3.5 Etiketi koruma ile çeşitlilik arasındaki ikilem

Sunucu bütün bu yöntemler için ortak bir ikilemin altını çizdi. Metni çok değiştirmek iyi değildir; anlam gidebilir ve dolayısıyla etiket bozulabilir. Metni çok az değiştirmek de işe yaramaz: birbirine çok yakın iki cümle neredeyse yeni bir veri değildir ve modelin ağırlıklarını pek değiştirmez. Hedef, etiketi korurken metni modelin ağırlıklarını değiştirecek kadar farklılaştırmaktır.

## 4. Iterative Mask Fill

### 4.1 Maskeli dil modeli

Sunumda önerilen yöntem Iterative Mask Fill'dir. Bunun için bir maskeli dil modeli (masked language model, MLM) gerekir. Bir cümlede bir kelime `<mask>` ile değiştirildiğinde model, eğitildiği kelime dağarcığından o konuma gelebilecek kelimeleri tahmin eder ve her birine bir olasılık atar. Sunucunun örneğinde "The `<mask>` barked at me" cümlesi için wolf, dog, cat, fox gibi adaylar olasılık değerleriyle döner.

### 4.2 Algoritma

Slayttaki algoritma şöyleydi (ekrandan, 00:10:00):

```text
Algorithm 1 Iterative Mask Fill
Require:
  MLM  : Pretrained Mask Language Model
  k    : Number of top labels to be returned by MLM
  Sent : Sentence to be augmented

procedure GENERATE_AUGMENTATION
  tokenized_sent <- WORD_TOKENIZE(Sent)
  l <- LEN(tokenized_sent)
  for i in {1...l} do
      tokenized_sent[i] <- "<mask>"
      scores, preds <- MLM(tokenized_sent[i])
      word <- SELECT_WORD(scores, preds, k)
      tokenized_sent[i] <- word
  return JOIN(tokenized_sent)

procedure SELECT_WORD(scores, preds, k)
  sum = SUM(scores)
  p = scores / sum
  j <- Choose j from [1...k] with probability p
  return preds[j]
```

Yani her konumdaki kelime sırayla maskelenir, MLM bu maske için tahminler ve skorlar üretir. Skorlar toplamlarına bölünerek normalize edilir, böylece olasılığı yüksek tahminin seçilme şansı daha yüksek olur; ama seçim rastgeledir. Seçilen kelime o konuma yazılır ve bir sonraki kelimeye geçilir. Tahminler arasında özgün kelimenin kendisi de bulunabileceği için bazı kelimeler değişmeden kalabilir.

### 4.3 Örnek

Slayttaki şekil, BERT makalesinin özetinden alınmış bir cümlenin adım adım dönüşümünü gösteriyordu (ekrandan, 00:10:00). Her satırda bir kelime maskelenir ve yerine seçilen kelime sonraki satırda görünür:

| Adım | Cümle |
|---|---|
| Girdi | We introduce a new language representation model called BERT |
| 1 | `<Mask>` introduce a new language representation model called BERT |
| 2 | They `<Mask>` a new language representation model called BERT |
| 3 | They developed `<Mask>` new language representation model called BERT |
| 4 | They developed a `<Mask>` language representation model called BERT |
| 5 | They developed a natural `<Mask>` representation model called BERT |
| 6 | They developed a natural language `<Mask>` model called BERT |
| 7 | They developed a natural language processing `<Mask>` called BERT |
| 8 | They developed a natural language processing system `<Mask>` BERT |
| 9 | They developed a natural language processing system called `<Mask>` |
| Çıktı | They developed a natural language processing system called BERT |

Örnekte "We" yerine "They", "introduce" yerine "developed", "new" yerine "natural", "representation" yerine "processing", "model" yerine "system" gelmiş; "a", "language", "called" ve "BERT" aynı kalmıştır.

### 4.4 Avantaj ve dezavantajlar

Yöntemin avantajı cümleyi çok değiştirmesidir: tek bir kelimeyi eş anlamlısıyla değiştirmeye göre cümle çok daha fazla farklılaşır ve bu model başarısını artırabilir. Aynı özellik dezavantajdır da, çünkü anlam ve etiket bozulabilir. Ayrıca her kelime için ayrı bir model çağrısı gerektiğinden uzun paragraflarda çok yavaştır; cümle bazında çalışmak daha uygundur.

Sonuçlar veri setine göre değişti. Haber sınıflandırma veri setlerinde (ör. siyaset, spor) daha yüksek başarı alındı: kelimeler değişse de metin aynı konuyla ilgili kalır. Duygu analizi (sentiment analysis) veri setlerinde ise başarı düştü. Sunucu bunu "bu film çok iyi" örneğiyle açıkladı: "iyi" kelimesinin yerine "kötü" gelmesi dil modeli açısından gayet olasıdır, ama bu değişiklik etiketi tersine çevirir.

## 5. Vektör tabanlı artırma

Buraya kadarki yöntemler metnin kendisini değiştirip okunabilir yeni bir cümle üretir. Artırma, cümle vektörleri üzerinde de yapılabilir. Sunumda üç vektör tabanlı yöntem anlatıldı.

### 5.1 Dropout

Dropout, ağ eğitilirken bazı nöronların rastgele devre dışı bırakılmasıdır; böylece aşırı öğrenme önlenir. Normalde eğitim bittikten sonra dropout kapatılır ve bir cümlenin (ör. BERT) temsili bütün nöronlar açıkken hesaplanır. Sunumdaki çalışmada dropout eğitimden sonra da açık bırakıldı; böylece aynı cümle için her seferinde farklı bir vektör elde edildi ve her farklı vektör bir artırılmış örnek gibi kullanıldı.

### 5.2 Mixup

Mixup'ta iki eğitim örneği ($i$ ve $j$) ve 0 ile 1 arasında bir katsayı kullanılır. İki noktanın arasındaki bir nokta yeni örnek olarak alınır, etiketler de aynı orana göre değiştirilir.

> **Ek bilgi (derste anlatılmadı):** Mixup'ın yaygın gösterimi $\tilde{x} = \lambda x_i + (1-\lambda) x_j$ ve $\tilde{y} = \lambda y_i + (1-\lambda) y_j$ biçimindedir; burada $\lambda \in [0,1]$ ve $y$ etiketler tek-sıcak (one-hot) vektörlerdir. Sunumdaki slaytta da büyük olasılıkla bu formül vardı, ancak bu anın karesi bulunmadığından birebir doğrulanamadı.

### 5.3 Gürültü

Cümle vektörleri oluşturulduktan sonra bunlara gürültü eklenerek model eğitilirse, bu da bir artırma yöntemi olarak düşünülebilir.

## 6. Deney düzeni ve ilk sonuçlar

### 6.1 Veri setleri ve alt kümeler

Çalışmada bütün artırma yöntemleri uygulanıp çok sayıda veri setinde karşılaştırıldı. Farklı sınıf sayılarına sahip ve farklı görevlere ait 10 veri seti seçildi. Her veri setinin bir alt kümesi kullanıldı: 1000 eğitim ve 4000 test örneği.

Veri setleri 50 bin, 100 bin örnek içerse de yalnız 1000 örnek alınmasının gerekçesi şuydu: veri zaten büyükken artırma yapmak başarıyı anlamlı biçimde değiştirmez. Sunucunun örneğiyle, 10 bin örneğe 10 bin gerçek örnek bile eklense başarı istatistiksel olarak anlamlı değişmez. Artırılmış örnek gerçek örnekten daha iyi olamayacağına göre, yöntemlerin etkisini görmek için az veride, az sayıda örnek eklendiğinde fark olup olmadığına bakılmalıdır.

### 6.2 Deney protokolü

Derin öğrenme modelleri her çalıştırmada farklı sonuç verebildiği için her yöntem farklı başlangıçlarla 20 kez çalıştırıldı. Her çalıştırmada 1000 gerçek örneğe yöntemin ürettiği 1000 örnek eklendi ve model 2000 örnekle eğitildi. Artırma kullanmadan yalnız gerçek verilerle eğitilen model "Vanilla" olarak adlandırıldı. Yöntemler Vanilla ile t-testi kullanılarak, anlamlılık düzeyi $\alpha = 0{,}05$ olacak biçimde karşılaştırıldı ve her veri setindeki galibiyet ve yenilgiler sayıldı.

Tablo uzun olduğu için sunumda yalnız Vanilla'ya kaybetmeyen yöntemler gösterildi. Altyazıya göre gürültünün 3 galibiyeti ve 1 yenilgisi, GPT-2'nin 1 galibiyeti ve 0 yenilgisi vardı; rastgele ekleme ve rastgele yer değiştirme için de birkaç galibiyet ve yenilgi söylendi. <!-- BELİRSİZ: sonuç tablosunun karesi yok; RI ve RS için söylenen "3 galibiyet, 2 yenilgi" sayısının hangi yönteme ait olduğu altyazıda net değil. -->

### 6.3 Cümle temsilinin etkisi

Sunucu önemli bir gözlemin altını çizdi: sonuçlar kullanılan cümle temsiline çok bağlıdır. Çalışmada cümle temsili olarak BERT kullanıldı, çünkü en başarılı temsil buydu. Sıfırdan eğitilen kelime gömmeleri, LSTM ya da TF-IDF gibi daha zayıf temsillerle Vanilla başarısı yaklaşık %70-80 civarındadır ve sayılan hemen her yöntem başarıyı artırır. BERT vektörleriyle ise Vanilla başarısı zaten yaklaşık %90-95'tir; çalışmanın amacı bu yüksek başarıyı daha da artırmaktı. İlk denemelerde yöntemlerin neredeyse hiçbiri ciddi bir artış sağlamadı.

## 7. Eğitim sırası ve müfredat öğrenme

### 7.1 Gerçek ve artırılmış örneklere farklı davranmak

İlk sonuçlardan sonra şu soru soruldu: gerçek ve artırılmış örnekleri ayırt edebiliyoruz ama eğitimde onlara aynı davranıyoruz. Eğitim sırasını değiştirirsek ya da onlara farklı muamele yaparsak başarı artar mı? Denenen sıralamalar slaytta şu çağrı dizileriyle verildi (ekrandan, 00:15:00):

| Yöntem | Eğitim |
|---|---|
| Vanilla | `Model.fit(x_train, y_train)` |
| Mixed | `Model.fit(x_mixed, y_mixed)` |
| Augmented Data First | `Model.fit(x_aug, y_aug); Model.fit(x_train, y_train);` |
| Augmented Data in the Middle | `Model.fit(x_train, y_train); Model.fit(x_aug, y_aug); Model.fit(x_train, y_train);` |
| Augmented Data After | `Model.fit(x_train, y_train); Model.fit(x_aug, y_aug);` |
| Curriculum Learning | `Model.fit(x_easy, y_easy); Model.fit(x_mixed, y_mixed);` |
| Random Curriculum Learning | `Model.fit(x_sub, y_sub); Model.fit(x_mixed, y_mixed);` |
| Anti Curriculum Learning | `Model.fit(x_hard, y_hard); Model.fit(x_mixed, y_mixed);` |
| Cyclical Curriculum Learning | `Model.fit(x_easy, y_easy); Model.fit(x_mixed, y_mixed); Model.fit(x_easy, y_easy);` |
| Modified Cyclical Curriculum Learning | `Model.fit(x_easy, y_easy); Model.fit(x_mixed, y_mixed); Model.fit(x_easy, y_easy);` |

Mixed, önceki deneylerde kullanılan, gerçek ve artırılmış verinin birleştirildiği eğitimdir. Artırılmış veriyi önce, ortada ya da sonra vermek (model kaldığı yerden eğitilmeye devam ederek) bazı iyileşmeler sağladı; ancak asıl iyileşmeler müfredat öğrenme tabanlı yöntemlerden geldi.

### 7.2 Müfredat öğrenme (curriculum learning)

Daha önce önerilmiş olan müfredat öğrenmede veri seti kolaydan zora sıralanır. Model önce kolay örneklerle, sonra giderek daha fazla örnekle ve en sonunda hepsiyle eğitilir. Örneklerin kolaylığı, normal veri setiyle bir kez eğitilen Vanilla modelinin her örnek için verdiği kayıp (loss) değerine göre belirlenir: kaybı düşük olan örnek kolaydır. Model daha sonra bu sırayla yeniden eğitilir. Yöntem insan öğrenmesinden ilham alır: bir kavramı öğrenirken de önce temel ve basit olanları, sonra giderek zor olanları öğreniriz.

Bunun tersi anti müfredat öğrenmedir (önce zor örnekler). Rastgele müfredat öğrenmede ise rastgele bir alt kümeyle başlanır, sonra hepsi kullanılır; yapı müfredata benzer ama sıra rastgeledir.

### 7.3 Döngüsel müfredat öğrenme ve değiştirilmiş sürümü

Döngüsel müfredat öğrenme (Cyclical Curriculum Learning, CCL) de daha önce önerilmiş bir yöntem olarak denendi. Kullanılan veri miktarı döngüsel olarak değişir. Sunucu üç yaklaşımı epoch başına kullanılan veri oranıyla karşılaştırdı: Vanilla her epoch'ta veri setinin hepsini, hiçbir sıra gözetmeden kullanır. Müfredat öğrenme kolaylardan başlayarak kullanılan veriyi giderek artırır ve bir noktadan sonra hepsini kullanır. CCL küçük bir kısımla başlar, sonra yaklaşık yarısını, sonra hepsini kullanır, ardından yine azaltır ve bu döngü sürer.

Bu çalışmada kullanılan Modified CCL'de eğitim kısmı tamamen aynıdır; fark, zorluk skorlarının belirlendiği kısımdadır. Özgün sürümde skorlar gerçek ve artırılmış verinin birleştirilip eğitildiği modelden alınıyordu. Değiştirilmiş sürümde Vanilla model yalnız gerçek örneklerle eğitildi, ama skorlar bu modelden bütün artırılmış örnekler de dahil edilerek alındı.

Sunucu CCL'nin neden daha iyi sonuç verdiğine dair kuramsal bir açıklama da bulunduğunu söyledi: Vanilla eğitimde kayıpların dağılımı yarım normal (half-normal) dağılıma dönüşür, kolay örneklere yeniden uygulandığında tekrar normale döner ve bu durumlar arasında geçiş yapmak mantıklı olur. <!-- BELİRSİZ: kuramsal açıklama altyazıda bozuk ve karesi yok; yalnız ana fikir aktarıldı. -->

## 8. Sonuçlar, süreler ve sınırlılıklar

### 8.1 Sıralamanın etkisi

Diğer sıralama yöntemleri Vanilla'ya karşı 3-0, 1-0 gibi sonuçlar alırken CCL ve Modified CCL çok daha iyi sonuçlar verdi; sunucuya göre burada sıralamanın önemi açıkça görülmektedir. <!-- BELİRSİZ: altyazıda "10.000 görebildiğimiz durum" geçiyor; büyük olasılıkla "10'a 0" kastediliyor. -->

Sunucu olası bir itirazı da kendisi tartıştı: bu iyileşmeler yalnız eğitim algoritmasından kaynaklanıyor olabilir mi? Yani hiç artırma kullanmadan Vanilla yerine CCL kullanılsa da başarı artar mı? Cevap evettir: CCL tek başına Vanilla'yı yaklaşık 7'ye 0 yener. Ancak Modified CCL artırmayla birlikte kullanıldığında galibiyet sayısı 10 ve 9'a çıktı. Yani sıralama ile artırmanın birleşimi her birinden daha iyi sonuç verdi; artırmanın katkısı bu biçimde ortaya çıktı.

### 8.2 Süre karşılaştırması

Artırma yöntemlerinde süre de önemlidir. Slayttaki tablo, 1000 örnek için ilk veri setinde ortalama bir bilgisayar ve GPU üzerindeki çalışma sürelerini veriyordu (ekrandan, 00:20:00):

| Yöntem | Çalışma süresi (ms) |
|---|---|
| bact_tr | 2.385.000 |
| sr | 2.26 |
| ei | 0.03 |
| rs | 0.03 |
| rd | 0.03 |
| aeda | 0.03 |
| w2v | 145.000 |
| gpt2 | 2.477.000 |
| tiny-imf | 216.000 |
| bert-imf | 2.173.000 |
| dropout | 152.000 |
| noise | 0.008 |
| mixup | 0.007 |

<!-- BELİRSİZ: tablodaki "2.385.000" gibi değerlerde noktaların binlik ayırıcı mı ondalık ayırıcı mı olduğu karede belli değil; "ei" satırı büyük olasılıkla rastgele ekleme (ri) yöntemidir. -->

Değerler küçükten büyüğe python ile sıralandığında en hızlı yöntemler mixup, noise ve basit EDA işlemleri (ei, rs, rd) ile aeda; en yavaşlar ise geri çeviri (bact_tr), GPT-2 ve BERT tabanlı mask fill (bert-imf) çıkar. Sunucunun yorumu: basit yöntemlerin neredeyse hiç maliyeti yoktur, gürültü ve mixup da öyledir; başka bir modele ihtiyaç duyan yöntemlerde süre giderek artar. Bir yöntem çok uzun sürüyorsa duruma göre onunla eğitim yapmak mümkün olmayabilir; bu da yöntem seçerken hesaba katılmalıdır.

### 8.3 Sonuç ve sınırlılıklar

Sunucu tekrar vurguladı: küçük modellerde ve zayıf temsillerde bütün yöntemler başarıyı artırabilirken, en iyi temsiller kullanıldığında başarıyı artırmak zordur. Metin üretirken hem performans hem hız önemlidir; yalnız artırma yöntemi değil, verinin sırası ve eğitim algoritması da önemlidir.

Çalışmanın bir sınırlılığı, artırılmış verinin eğitimden önce bir kez üretilmesidir (1000 örneğe karşılık 1000 artırılmış örnek). Görüntü veri setlerinde genelde çevrim içi (online) artırma kullanılır: her epoch'tan ya da her batch'ten önce eğitim anında yeni artırılmış örnekler üretilir. Buradaki bazı yöntemler çok uzun sürdüğü için online artırmayla çalışamaz. Online artırma, ileride incelenebilecek bir konu olarak bırakıldı.

## 9. Birinci sunum üzerine soru-cevap

**Soru (hoca):** Bundan sonraki aşamada çalışmaya ne gibi yenilikler eklemeyi düşünüyorsunuz?

**Cevap:** Online artırma incelenebilir. Bunun ötesinde, yalnız sınıflandırma başarısını artırmak yerine Türkçe GPT benzeri modellerin eğitimi gibi daha doğrudan faydalı alanlara geçmek düşünülüyor.

**Soru (hoca):** ChatGPT ve benzeri büyük dil modellerini eğitmek ve büyük verilerde test etmek çok ciddi işlem gücü ister. Bu zorluğu nasıl aşıyorsunuz, eğitim yerelde mi yapılıyor?

**Cevap:** Önce yerelde çalıştırılabilecek büyüklükte bir modelde ve küçük verilerle her şey denenip çalıştığından emin olunuyor. Sonra daha güçlü bir bilgisayarda ya da Colab Pro gibi bulut ortamlarında çalıştırılıyor. Bazı deneyler bunlara rağmen yapılamıyor.

**Soru (hoca):** Veriyi nasıl küçültüyorsunuz?

**Cevap:** Büyük veri Drive'a konup Colab'den oradan okunuyor. Çok büyük veride veri bir kez hazırlanıp bayt bayt dosyaya yazılıyor ve eğitim GPU/TPU'da doğrudan bu dosyadan okunarak yapılıyor.

Hoca bu noktada şunu ekledi: model veriyi dosya dosya görüyor ve bütün veriyi aynı anda görmüyorsa, öğrenmeyi pekiştirecek yinelemeli (iterative) bir eğitim mimarisi tasarlamak gerekir. Bu başlı başına yeni bir araştırma konusu olabilir ve özellikle büyük mimariler üzerine yenilikçi bir yaklaşım çıkabilir; ancak hem mimari hem donanım gerektirdiği için zor bir problemdir. Bulut hizmetlerinde projeler aracılığıyla ücretsiz ya da ücretsize yakın hesaplar edinmek de bir seçenektir.

## 10. İkinci sunum: ağ ve bilgi güvenliği

İkinci sunum ağ protokolü güvenliği başlıklı bir konu tanıtımıydı. Sunumun altyazısı büyük ölçüde bozuk olduğu için yalnız anlaşılabilen ana fikirler aktarılmıştır. <!-- BELİRSİZ: ikinci sunumun altyazısı Whisper tarafından büyük ölçüde bozuk yazılmış; ayrıntılar doğrulanamadı. -->

### 10.1 Bilgi güvenliği kavramı ve amaçları

Bilgi güvenliği, bir kurumun cihazlarını ve bu cihazlarda işlenen verileri korumayı amaçlayan çalışma alanıdır. Amaçları şunlardır:

- Veri bütünlüğünün korunması.
- Erişimin yönetimi.
- Mahremiyet ve gizliliğin korunması.
- Sistem devamlılığının sağlanması.

### 10.2 Tehdit türleri

Tehditler iki türe ayrıldı: dahili (iç) ve harici (dış) tehditler. Sunumda iç tehditlerin, yani bilgiyi ve bilgisayarı kullananlardan kaynaklanan ya da kötü niyetli hareketlerin yaklaşık %80, hedefli ya da hedefsiz dış saldırıların yaklaşık %20 olduğu söylendi.

İç tehdit unsurları arasında yetersiz ya da bilgisiz kullanıcılar ve çalışanlar, veri tabanı sistemine ve verinin imhasına yönelik riskler, kurumun bilgilerini bilen ve rakibe aktarabilecek kötü niyetli çalışanlar, sistem çökmesi ve doğal afetler sayıldı.

Dış tehditler iki türdür: saldırganın ağa erişim elde etmek için kullanıcıyı manipüle etmesi ve uzak bir konumdaki bilgisayardan teknik yöntemlerle yasa dışı erişim elde edilmesi.

### 10.3 Korunma yöntemleri

İç tehditlere karşı korunmanın büyük ölçüde teknolojiye ve standart uygulamalara bağlı olduğu söylendi. Sayılan önlemler: parolaların düzenli değiştirilmesi, kullanıcı hesaplarının denetimi, kişisel hesaplar ve grup tanımları, uzaktan erişimin kısıtlanması ve hata toleransı.

Dış tehditlere karşı ağda şu önlemler gerektiği belirtildi: fiziksel korunma (kilitler, güvenlik görevlileri), şifreleme, kimlik doğrulama, açık anahtarlı şifreleme ve sanal yerel ağ (VLAN).

### 10.4 Saldırgan türleri ve sayıları

Saldırgan türleri olarak profesyonel saldırganlar, deneyimsiz genç saldırganlar, kurum çalışanları, endüstri ve teknoloji casusları ve yabancı devletler sayıldı.

Slayttaki pasta grafiği saldırganların niteliklerine göre tahmini sayılarını gösteriyordu (ekrandan, 00:30:00):

| Saldırgan niteliği | Tahmini sayı |
|---|---|
| Başlangıç düzeyinde | Milyonlarca |
| Orta seviye | Onbinlerce |
| Yırtıcı | Binlerce |
| Çok tehlikeli | Yüzlerce |

Grafiğe göre nitelik arttıkça saldırgan sayısı azalır: en kalabalık grup başlangıç düzeyindeki saldırganlardır, çok tehlikeli saldırganlar ise en az sayıdadır.

## 11. İkinci sunum üzerine geri bildirim

Hoca sunumdan sonra yöntemin nasıl test edileceğini sordu: bir simülasyon ya da fizibilite çalışması yapılmış mı, yapılacaksa bulgular neler?

Ardından hoca çalışmanın orijinalliğini sordu: çalışma nasıl bir yenilik (novelty) ekliyor? Doktora düzeyinde bir çalışmanın özgün bir katkı içermesi gerektiğini hatırlattı.

> **Hocanın vurgusu:** Ağ güvenliği çok geniş bir alandır; ne yapılacağı netleşmelidir. Çalışma veri analiziyle mi, makine öğrenmesiyle mi, yoksa bir simülasyonla mı yürütülecek? Bunu netleştirmek için önce bol bol makale okunmalı ve birkaç makaleyle konu daraltılmalıdır. Konu muğlak kalırsa görüşülen hocalar da alanın kendi çalışma alanlarına uygun olup olmadığını söylemekte zorlanır.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:21:42): Metin veri artırma çalışmasının bundan sonraki aşamasında hangi yenilikler eklenebilir?

> Derste verilen cevap: Çevrim içi (online) artırmanın incelenmesi ve büyük dil modellerinin (ör. Türkçe GPT benzeri modeller) eğitimi gibi daha doğrudan faydalı alanlara geçilmesi.

**Soru 2** (derste sözlü, 00:22:28): Büyük dil modellerini eğitmek ve test etmek için gereken işlem gücü sorunu nasıl aşılabilir? Eğitim yerelde mi yapılmalı?

> Derste verilen cevap: Önce yerelde küçük modellerde ve küçük verilerle deneme yapılıp yöntemin çalıştığından emin olunur; sonra daha güçlü donanımda ya da Colab gibi bulut ortamlarında çalıştırılır. Hoca, veriyi parça parça gören modeller için öğrenmeyi pekiştiren yinelemeli bir eğitim mimarisi tasarlamanın kendi başına bir araştırma konusu olabileceğini ekledi.

**Soru 3** (derste sözlü, 00:23:14): Bellek ya da donanım sınırına takılan çok büyük bir veriyle nasıl çalışılır?

> Derste verilen cevap: Veri bulut depolamaya konup oradan okunur; çok büyük veride veri bir kez hazırlanıp bayt düzeyinde bir dosyaya yazılır ve eğitim GPU/TPU üzerinde doğrudan bu dosyadan okunarak yapılır.

**Soru 4** (derste sözlü, 00:30:54): Önerilen bir ağ güvenliği yaklaşımı nasıl test edilir? Simülasyon ya da fizibilite çalışması yapıldı mı, bulgular neler?

> Derste tam bir cevap verilmedi. Hocanın geri bildirimine göre önerilen yöntemin simülasyon, veri analizi ya da makine öğrenmesiyle nasıl doğrulanacağı baştan belirlenmelidir.

**Soru 5** (derste sözlü, 00:32:08): Çalışmanın orijinalliği nereden geliyor, nasıl bir yenilik (novelty) ekliyor?

> Derste cevap verilmedi. Hoca doktora çalışmasının özgün bir katkı içermesi gerektiğini ve bunun için önce literatürün okunup problemin daraltılması gerektiğini vurguladı.

**Soru 6** (ekrandan, 00:10:00): Iterative Mask Fill algoritmasında `SELECT_WORD` adımı neden en yüksek skorlu kelimeyi doğrudan seçmek yerine skorlarla orantılı rastgele seçim yapar?

> **Çözüm (derste verilmedi):** Skorlar $p = \text{scores}/\text{sum}$ ile normalize edilip olasılık olarak kullanıldığında yüksek skorlu kelimelerin seçilme şansı yüksek kalır, ama düşük skorlu adaylar da seçilebilir. Her zaman en yüksek skorlu kelime seçilseydi MLM çoğu konumda özgün kelimeyi geri döndüreceği için cümle az değişirdi ve aynı cümleden hep aynı artırılmış cümle elde edilirdi. Rastgele seçim hem çeşitliliği hem de aynı cümleden birden çok farklı örnek üretmeyi sağlar.

## Dersin Toparlaması

Bu derste iki seminer sunumu izlendi. Birinci sunum, metin veri artırmanın görüntüye göre neden zor olduğunu, EDA, AEDA, geri çeviri, GPT-2 ve maskeli dil modeline dayanan Iterative Mask Fill gibi metin düzeyindeki yöntemleri ve dropout, mixup, gürültü gibi vektör düzeyindeki yöntemleri karşılaştırdı. Deneylerin ana dersi, güçlü bir cümle temsili (BERT) kullanıldığında artırmanın tek başına az kazanç sağladığı, ancak artırılmış verinin eğitime hangi sırayla verildiği değiştirildiğinde, özellikle döngüsel müfredat öğrenmenin değiştirilmiş sürümüyle birlikte, belirgin iyileşmeler elde edildiğiydi. Yöntemlerin süre maliyeti de seçimde hesaba katılması gereken bir etkendir.

İkinci sunum bilgi güvenliğinin amaçlarını, iç ve dış tehditleri, korunma önlemlerini ve saldırgan türlerini tanıttı. Hocanın iki sunuma verdiği geri bildirimler seminer çalışmaları için genel ilkeler içeriyordu: çalışmanın özgün katkısı açıkça ortaya konmalı, önerilen yöntemin nasıl test edileceği belirlenmeli ve araştırma problemi bol makale okunarak netleştirilmelidir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
