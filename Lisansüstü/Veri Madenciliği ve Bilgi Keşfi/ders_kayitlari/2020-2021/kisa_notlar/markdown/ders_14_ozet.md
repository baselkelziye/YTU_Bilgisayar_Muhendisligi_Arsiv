# Ders 14 Çalışma Özeti

## Genel Konular

- Bu ders öğrenci proje sunumlarının üçüncü ve son oturumudur. Her öğrenci veri madenciliğiyle ilgili bir makaleyi yaklaşık 15 dakikada tanıttı; bazıları makaledeki yöntemi kendi kurduğu küçük bir uygulamayla denedi. Oturumda sekiz sunum yapıldı; hoca sunumlardan sonra yöntem, veri ve değerlendirme üzerine sorular sordu ve öneriler verdi.
- Rastgele alt küme öznitelik seçimi (RSFS) ile sınıflandırma başarısının iyileştirilmesi
  - RSFS, büyük veri setlerinde işe yarar öznitelikleri seçerek boyutu azaltan bir öznitelik seçimi algoritmasıdır; sınıflandırıcı olarak standart k-en yakın komşu (kNN) kullanılır. Temelinde rastgele orman fikri vardır.
  - Makaleye göre mevcut RSFS, öznitelik sayısı orta ve yüksek olan veri setlerinde iyi çalışır; öznitelik sayısı 9.000'in üzerine çıkınca sınıflandırma başarısı düşer (ekrandan, 00:20:00). Önerilen iyileştirme: veri önce eğitim ve test olarak ayrılır, rastgele öznitelik seçimi eğitim verisinde yapılır, sınıflandırma test verisinde denenir.
  - Adımlar: veri 2/3 eğitim, 1/3 test olarak ayrılır; öznitelikler normalize edilir (sıfır ortalama, birim standart sapma); her adımda öznitelik sayısının karekökü kadar (27 öznitelik için 5) rastgele öznitelik seçilir (ekrandan, 00:25:00); seçilen alt kümeyle kNN çalıştırılır ve recall tabanlı bir performans ölçütü hesaplanır; beklenen performansla o anki performans arasındaki fark, seçilen özniteliklerin ilgi düzeyine (relevance) eklenir.
  - 1000 iterasyondan sonra ilgi düzeyleri kümülatif normal dağılımla normalize edilir. Bir durdurma değeri ("delta val") 0,05'ten küçükse seçilecek öznitelik kalmamıştır; değilse 0,99 olasılığın üstündeki değerlerden en üstteki iki öznitelik son kümeye eklenir ve tekrar seçilmemeleri için havuzdan çıkarılır.
  - Öğrencinin uygulaması (Forest veri seti, 523 örnek, 27 öznitelik, 4 sınıf): 27 öznitelik 8'e indi. Makalenin seçtiği {1, 2, 3, 5, 10, 11, 14, 15} kümesiyle doğruluk 0,88, öğrencinin bulduğu {0, 1, 2, 4, 5, 9, 13, 14} kümesiyle 0,90 çıktı (ekrandan, 00:30:00).
  - Gözlemler: normalizasyon yöntemi (min-max ya da standart sapma) seçilen öznitelikleri değiştiriyor; kNN'deki k değeri bile sonucu etkiliyor; iki öznitelik kümesi farklı sınıflarda güçlü olduğu için bir topluluk (ensemble) modeli başarıyı artırabilir.
- Korelasyon tabanlı öznitelik ağırlıklandırmalı Naive Bayes (CFW-NB)
  - Naive Bayes sınıflandırması: $c(x) = \arg\max_{c \in C} P(c)\,P(a_1, a_2, \dots, a_m \mid c)$; öznitelikler koşullu bağımsızsa $P(a_1, \dots, a_m \mid c) = \prod_i P(a_i \mid c)$ olur ve model $\arg\max_c P(c)\prod_i P(a_i \mid c)$ biçimine sadeleşir.
  - Bağımsızlık ilişkisizliği gerektirir, ama ilişkisizlik bağımsızlığı gerektirmez.
  - Naive Bayes'i iyileştirme yaklaşımları altı gruptur: yapı genişletme, örnek seçimi, öznitelik seçimi, örnek ağırlıklandırma, ince ayar ve öznitelik ağırlıklandırma.
  - Öznitelik ağırlıklı Naive Bayes (FWNB): bağımlı özniteliklerde $P(a_1, \dots, a_m \mid c) \approx \prod_i P(a_i \mid c)^{W_i}$ yazılır (ekrandan, 00:40:00).
  - CFW'de bir özniteliğin ağırlığı, öznitelik-sınıf korelasyonu (karşılıklı alaka) ile ortalama öznitelik-öznitelik korelasyonu (ortalama karşılıklı artıklık) arasındaki farkın sigmoid dönüşümüdür (ekrandan, 00:35:00): $W_i = \dfrac{1}{1 + e^{-D_i}}$. $D_i$ büyükse ağırlık 1'e, küçükse 0'a yaklaşır. Sınıfla yüksek, diğer özniteliklerle düşük ilişkili öznitelikler en öngörücüdür.
  - Deneyler: 36 UCI veri setinde ortalama doğruluk CFW için 84,41, NB için 83,31; CFW, NB'ye karşı 12 kazanma, 24 beraberlik, 0 kayıp (ekrandan, 00:45:00). CLLFW (85,07) ve MSEFW (85,12) biraz daha yüksek ama hesaplama yükleri çok fazla. Metin sınıflandırmada multinomial ve complement NB'ye uygulanan CFW her veri setinde daha iyi.
  - Kısıt: CFW nominal öznitelik ister; sayısal öznitelikler önce ayrıklaştırılmalıdır (MDL tabanlı yöntem). Öğrenci vote veri setinde WEKA ile makaledeki 92,11 değerini elde etti.
- EEG verisinden derin öğrenmeyle Parkinson tespiti
  - EEG, kafa derisine yerleştirilen elektrotlarla beyindeki elektriksel aktiviteyi ölçer; çalışmada 14 elektrot kullanılmış. 20 Parkinson hastası ve 20 sağlıklı kişiden veri alınmış.
  - Ön işleme (ekrandan, 00:55:00): göz kırpma etkisi için ±100 µV'yi aşan genlikler atılmış, 128 Hz örnekleme, 1-49 Hz için 6. dereceden bant geçiren filtre; sonunda 1588 epoch kalmış.
  - 13 katmanlı CNN (evrişim, max pooling, dropout, tam bağlı); girdi 256 × 14; çıkış normal/Parkinson. 10 katlı çapraz doğrulama, eğitim verisinin %20'si doğrulama, öğrenme oranı 0,0001, Adam, ReLU, son katmanda softmax (ekrandan, 01:00:00). Sonuç: %88 doğruluk, %91 duyarlılık, %84 özgüllük.
  - Dropout kullanılmayınca eğitim başarısı artarken doğrulama başarısı düşüyor, yani aşırı öğrenme görülüyor.
  - Öğrenci açık bir EEG veri setinde ICA ve bant geçiren filtre uygulayıp alfa, beta, teta, delta bantlarının ortalama ve medyan değerlerini öznitelik olarak çıkardı (ekrandan, 01:05:00); ses kaydı veri setinde ise çok yüksek başarı elde etti.
- Kalp hastalığı tahmininde makine öğrenmesi yöntemlerinin karşılaştırılması
  - UCI Statlog kalp veri seti: 270 örnek (120 hasta, 150 sağlıklı), 13 öznitelik (yaş, cinsiyet, göğüs ağrısı tipi, tansiyon, kolesterol, açlık kan şekeri > 120, en yüksek kalp hızı, thal vb.).
  - Altı yöntem (yapay sinir ağları, destek vektör makineleri, lojistik regresyon, kNN, sınıflandırma ağacı, Naive Bayes), 10 katlı çapraz doğrulama; karşılaştırma için karışıklık matrisi ve ROC eğrileri (ekrandan, 01:15:00).
  - Metrikler: accuracy, sensitivity, specificity, precision, negatif öngörü değeri, yanlış pozitif oranı, yanlış sınıflandırma oranı ve F1 skoru (precision ile recall'un harmonik ortalaması).
  - En iyi sonuç: %85 doğruluk, %89 duyarlılık, %81 özgüllükle lojistik regresyon (ekrandan, 01:20:00). Makalede pozitif sınıf "hastalık yok" olarak alınmış.
  - Öğrenci makaledeki iki tablonun değerlerinin birbirini tutmadığını gösterdi; kendi denemesinde Random Forest 0,78, Gradient Boosting 0,80 doğruluk verdi.
- Öneri sistemlerinde yeni ve tekrar eden öğelerin tüketimi
  - Yaklaşımlar: içerik tabanlı, işbirlikçi filtreleme (bellek tabanlı: kullanıcı ya da öğe; model tabanlı: kümeleme, matris ayrıştırma vb.) ve hibrit.
  - Matris ayrıştırma seyrek kullanıcı × öğe matrislerinde çalışır; kullanıcıları ve öğeleri öğe puanlarından türetilen faktör vektörleriyle tanımlar; arama ve satın alma geçmişi gibi örtük geri bildirimi de hesaba katar (ekrandan, 01:35:00).
  - Yeni öğe tüketimi keşif (exploration), tekrar eden tüketim sömürü (exploitation) olarak ele alınır. Müzik ve Reddit'te tekrar oranı yüksek, fiziksel konumlarda düşük.
  - Karşılaştırılan modeller: global popülerlik, NMF, hiyerarşik Bayes Poisson, LDA, MPE ve bireysel ile popülasyon bileşenlerini beta önseliyle ağırlıklandıran önerilen karışım modeli (ekrandan, 01:40:00). Ölçütler: ortalama log olasılık ve Recall@K.
  - Öğrencinin denemesi: hazır verilen eğitim, doğrulama ve test dosyalarının rolleri değiştirildiğinde sonucu yalnız test olarak kullanılan dosya belirliyordu (ekrandan, 01:45:00).
- Sosyal ulaşım için büyük veri
  - GPS izleri, toplu taşıma kartları, telefon kayıtları ve sosyal medya mesajları mekânsal, zamansal ve duygusal bilgi taşıyan "sosyal sinyaller"dir (ekrandan, 01:55:00). Analiz yaklaşımları: istatistiksel analiz, veri madenciliği ve görsel analitik.
  - Kitle kaynak kullanımı, web tabanlı etmenler, araçsal tasarsız ağlar ve araçtan altyapıya (V2I) iletişim; ACP yaklaşımı (yapay sistemler, hesaplamalı deneyler, paralel yürütme) ve CPSS tabanlı paralel sürüş sistemi modeli (ekrandan, 02:05:00).
- Araç ağları için makine öğrenmesi
  - Otomasyon önceden tanımlı talimatları uygular; otonom sistem bilinmeyen durumlara uyum sağlayıp kendi kararını verir.
  - Kategoriler (ekrandan, 02:15:00): denetimli öğrenme (sınıflandırma ve regresyon), denetimsiz öğrenme (k-means ile tıkanıklık kontrolü, boyut indirgeme), pekiştirmeli öğrenme (Q-öğrenme ile kaynak yönetimi).
- Kısa sohbet mesajlarında duygu analizi
  - Metinden duygu tanıma: dil işleme tabanlı (kelime ve anlam tabanlı) ve makine öğrenmesi tabanlı (ön işleme, belirteçleme, etiketleme, öznitelik çıkarma; Naive Bayes ve SVM en iyi) yöntemler (ekrandan, 02:25:00).
  - Duygu sözlüğü emoji oylamasıyla valence-arousal uzayında kurulur; kelime ile emoji arasındaki ilişki $PMI(\text{word}, \text{tag}) = \log_2 \dfrac{p(\text{word}, \text{tag})}{p(\text{word})\,p(\text{tag})}$ ile ölçülür (ekrandan, 02:30:00).
  - Mesajdaki duygu dağılımı küme içi kareler toplamıyla seçilen küme sayısıyla kümelenir; iki kişinin valence-zaman ve arousal-zaman dizileri arasındaki öklid uzaklığından duygu benzerliği hesaplanır (ekrandan, 02:35:00). Valence iyi tahmin edildi, arousal edilemedi.

## Hocanın Özellikle Vurguladığı Kısımlar

- "Feature" için Türkçede "öznitelik" teriminin kullanılması
  - Hoca veri madenciliğinde "özellik" yerine "öznitelik" denmesinin daha doğru ve anlaşılır olduğunu söyledi.
- Kazanma, beraberlik ve kayıp istatistiği
  - Yalnız ortalama başarıyı değil, yöntemin kaç veri setinde kazanıp kaç tanesinde kaybettiğini de vermek güzel bir değerlendirmedir; hoca tezlerde ve bildirilerde bu tür değerlendirmeleri önerdi.
- Öznitelik ağırlıklandırma ile öznitelik eleme karşılaştırılmalı
  - Hoca CFW sunumunda ağırlık vermenin yanında öznitelik eleme ve azaltmayla karşılaştırma yapılarak hangisinin daha verimli olduğunun gösterilmesini istedi.
- Uygulama yapmak
  - Makaledeki yöntemi kendi kodunla denemek konuyu çok daha iyi anlatır; RSFS ve kalp hastalığı sunumlarındaki denemeler bu yüzden övüldü. Kapalı veri için makalenin yazarına e-posta atıp akademik amaçla veri istenebilir.
- Veri bölmesinin ve veri setinin önemi
  - Öneri sistemi sunumunda doğrulama kümesinin eğitim kümesinden büyük olması hocaya ilginç geldi; eski veri setleri yerine güncel ve daha zengin veri setlerine geçmek gerektiğini söyledi.
- Apriori'de budama
  - Dönem sonunda hoca Apriori'de bir iterasyondan diğerine geçerken aday üretme ve budama (pruning) adımının çok önemli olduğunu hatırlattı.

## Kısa Tekrar Notları

- RSFS: her adımda $\sqrt{m}$ rastgele öznitelik, kNN ile recall tabanlı performans, ilgi düzeyi güncellemesi, 1000 iterasyon, kümülatif normal ile normalize, 0,99 olasılık eşiği.
- Normalizasyon yöntemi ve kNN'nin k değeri seçilen öznitelikleri ve başarıyı değiştirebilir.
- Naive Bayes: $\arg\max_c P(c)\prod_i P(a_i \mid c)$; bağımsızlık → ilişkisizlik, tersi doğru değil.
- FWNB: $P(a_1, \dots, a_m \mid c) \approx \prod_i P(a_i \mid c)^{W_i}$; CFW'de $W_i$, (öznitelik-sınıf) − (ortalama öznitelik-öznitelik) korelasyon farkının sigmoididir.
- CFW, 36 UCI veri setinde NB'ye karşı 12/24/0; nominal öznitelik ister.
- EEG-Parkinson: 14 kanal, 128 Hz, 1-49 Hz bant geçiren filtre, 256 × 14 girdi, 13 katmanlı CNN, %88 doğruluk; dropout aşırı öğrenmeyi önler.
- Kalp veri seti: 270 örnek, 13 öznitelik; en iyi lojistik regresyon (%85). Pozitif sınıfın hangi sınıf olduğuna dikkat.
- F1 skoru precision ve recall'un harmonik ortalamasıdır.
- Öneri sistemleri: içerik tabanlı, işbirlikçi (bellek/model tabanlı), hibrit; matris ayrıştırma seyrekliği çözer; keşif ve sömürü.
- Recall@K yüksek, log kaybı düşük olmalı.
- PMI, iki olayın birlikte görülme olasılığının bağımsızlık varsayımındaki olasılığa oranının logaritmasıdır.
- Küme sayısı küme içi kareler toplamının değişimine bakılarak seçilebilir.

## Detaylı Açıklamalar

- **RSFS ve iyileştirilmesi.** RSFS her iterasyonda öznitelik sayısının karekökü kadar özniteliği rastgele seçer, bu alt kümeyle kNN sınıflandırması yapar ve recall tabanlı bir performans değeri hesaplar. Bu değer, o ana kadar biriken beklenen performansla karşılaştırılır; fark, alt kümedeki her özniteliğin ilgi düzeyine eklenir. Böylece sık sık iyi sonuç veren alt kümelerde yer alan özniteliklerin ilgi düzeyi yükselir. Öğrencinin örneğinde ilk adımda beklenen ve gerçekleşen performans aynı olduğu için (yaklaşık %54) ilgi düzeyleri sıfır kaldı; ikinci adımda performans beklenenden biraz yüksek çıktığı için seçilen öznitelikler (22, 24, 9, 1, 25) pozitif ilgi kazandı. Bin iterasyon sonunda ilgi düzeyleri kümülatif normal dağılımla olasılığa çevrilir; 0,99'un üstündekilerden en iyi ikisi son kümeye alınır ve havuzdan çıkarılır. Öğrenci bu çıkarma adımı makalede açık yazılmadığı için ilk kodunun durmadan aynı sekiz özniteliği seçtiğini anlattı. Makalenin iyileştirmesi, seçimi eğitim verisinde yapıp başarıyı test verisinde ölçmektir; böylece daha tutarlı ve daha az sayıda öznitelik elde edilir.
- **CFW-NB.** Naive Bayes'in koşullu bağımsızlık varsayımı gerçek verilerde çoğu zaman bozulur. Öznitelik ağırlıklandırma, her olasılığa bir üs (ağırlık) vererek bu bozulmayı yumuşatır; öngörücü özniteliklere daha büyük ağırlık verilir. CFW'nin fikri, bir özniteliğin sınıfla ilişkisi ne kadar yüksek ve diğer özniteliklerle ilişkisi (artıklığı) ne kadar düşükse o kadar değerli olmasıdır. Ağırlık bu iki korelasyonun farkının sigmoididir; ağırlıklar veri setinden kolayca hesaplandığı için yöntem basit ve hızlıdır. Ağırlıklandırma filtreleri arasında CLLFW ve MSEFW ortalamada biraz daha iyi olsa da hesaplama yükleri çok yüksektir.
- **EEG ile Parkinson tespiti.** Çalışma bu alanda derin öğrenmeyle yapılmış ilk çalışmadır; öznitelik çıkarma ya da seçme gerekmemesi avantaj, denek sayısının az olması dezavantajdır. Makalede klinikteki sunucuya kaydedilen EEG'nin buluttaki modelle teşhis edildiği web tabanlı bir tanı sistemi de önerilmiş.
- **Kalp hastalığı karşılaştırması.** Gerçek pozitif sayısına göre en iyi yöntem lojistik regresyon (133), gerçek negatife göre en iyi yöntem destek vektör makineleridir; kalp hastalığı olan örnekleri tahmin etmek için özgüllüğü en yüksek olan SVM önerilmiş. ROC eğrisinin altındaki alan 1'e ne kadar yakınsa sınıflayıcı o kadar iyidir; hastalık var sınıfı için yapay sinir ağları, yok sınıfı için SVM en iyi eğriyi vermiş.
- **Öneri sistemlerinde karışım modeli.** Önerilen model, bir kullanıcının bir öğeyi tüketme olasılığını bireysel bileşen (kullanıcının kendi geçmişi) ile popülasyon bileşeninin (bütün kullanıcıların tercihleri) ağırlıklı toplamı olarak verir; ağırlık beta önseliyle hesaplanır, kullanıcı hakkında veri yoksa varsayılan bir değer kullanılır. Değerlendirmede log olasılık yüksek (kaybı düşük), Recall@K yüksek olmalıdır. Öğrenci yayımlanan kodun Python 2 ile yazıldığını, diğer modellerin kodunun verilmediğini ve verinin yalnız hazır matrisler biçiminde paylaşıldığını, bu yüzden karşılaştırmanın tam güvenilir olmadığını gösterdi.
- **Sohbet mesajlarında duygu analizi.** Duygu sözlüğü, emojilerin insanlara oylatılıp valence-arousal uzayına yerleştirilmesi ve kelimelerin emojilerle PMI üzerinden ilişkilendirilmesiyle kurulur. Konuşmanın bağlamı da hesaba katılınca duygular daha iyi tahmin edilmiş; zamanla eski duyguların sonraki duygular üzerindeki etkisi azalmaktadır. Kişilerin arousal değerlendirmesi çok kişisel olduğu için bu boyut iyi tahmin edilememiştir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
