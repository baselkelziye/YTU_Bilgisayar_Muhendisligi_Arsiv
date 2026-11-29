# Ders 8 Çalışma Özeti

## Genel Konular

- Seminer sunumu 1: Metin veri artırma (text augmentation) yöntemleri
  - Veri artırma (data augmentation), elimizdeki eğitim örneklerinden yeni örnekler türetme işlemidir. Derin öğrenmede daha çok veri genelde daha iyi model demektir; yeni veri toplamak ve etiketlemek ise bir noktadan sonra maliyetlidir.
  - Veri artırma yalnız veri azlığı için değil, aşırı öğrenmeyi (overfitting) azaltmak ve modelin veriyi farklı açılardan görmesini sağlamak için de kullanılır; bir düzenlileştirme (regularization) tekniği olarak da görülür.
  - Görüntü, metin, ses ve tablo verisi için yapılabilir. Literatürde en yaygın ve en başarılı olduğu alan görüntülerdir; metin için daha az çalışılmıştır.
  - Metnin kendine özgü zorlukları: bir görüntüyü gri tonlamaya çevirmek, aynalamak ya da geometrik dönüşüm uygulamak sınıfı (ör. kedi) değiştirmez; metinde ise döndürme, yakınlaştırma gibi işlemler yoktur, kelimelerin yerini değiştirmek ya da bir kısmını atmak anlamı değiştirebilir. Anlam değişince üretilen örnek faydadan çok zarar verir.
- Literatürdeki metin artırma yöntemleri (ekrandan, 00:05:00)
  - EDA (Easy Data Augmentation Techniques): Random Insert (rastgele bir kelimeyi rastgele bir yere ekleme), Random Delete (rastgele bir kelimeyi silme), Random Swap (kelimelerin yerini rastgele değiştirme), Synonym Replacement (rastgele seçilen kelimeyi WordNet'teki eş anlamlısıyla değiştirme). Sunumda eş anlamlı değiştirme ayrıca word2vec ile, kelimeye en yakın kelime vektörlerinden biri seçilerek yapıldı.
  - AEDA (An Easier Data Augmentation): cümlenin rastgele yerlerine noktalama işaretleri (nokta, virgül, noktalı virgül, iki nokta, ünlem, soru işareti) eklenir.
  - Geri çeviri (back translation): metin başka bir dile, sonra yeniden özgün dile çevrilir; cümle az da olsa değişir. Hangi dil ailesinin (benzer ya da uzak diller) kullanılacağı ayrıca araştırılabilir.
  - GPT-2 ile üretim: veri setindeki metin rastgele bir yerden bölünür, model kalanını kendi tahminiyle devam ettirir; böylece özgün yeni cümleler oluşur.
- Etiketi koruma ile çeşitlilik arasındaki ikilem
  - Metni çok değiştirmek anlamı ve etiketi bozabilir; çok az değiştirmek ise neredeyse aynı örneği eklemek gibidir, model ağırlıklarını yeterince değiştirmez. Hedef, etiketi koruyup metni yeterince değiştirmektir.
- Iterative Mask Fill (ekrandan, 00:10:00)
  - Maskeli dil modeli (masked language model, MLM) kullanır: cümlede bir kelime `<mask>` ile değiştirilince model o konuma gelebilecek kelimeleri olasılıklarıyla tahmin eder.
  - Algoritma: cümle kelimelere ayrılır; her $i$ konumu için sırayla kelime maskelenir, MLM'den en iyi $k$ tahmin ve skorları alınır, skorlar $p = \text{scores}/\text{sum}$ ile normalize edilip bir kelime bu olasılıklarla rastgele seçilir ve o konuma yazılır; sonra bir sonraki konuma geçilir.
  - Örnek: "We introduce a new language representation model called BERT" cümlesi adım adım "They developed a natural language processing system called BERT" cümlesine dönüşür. Bazı kelimeler aynı kalabilir.
  - Avantajı cümleyi eş anlamlı değiştirmeden çok daha fazla değiştirmesidir; bu aynı zamanda dezavantajıdır. Uzun paragraflarda yavaştır, cümle bazında kullanmak daha uygundur.
  - Haber sınıflandırma veri setlerinde başarıyı artırdı (konu kelimeleri değişse de metin aynı konuyla ilgili kalır); duygu analizinde (sentiment) başarıyı düşürdü, çünkü "iyi" kelimesinin yerine "kötü" gelmesi dil açısından olası olduğundan etiket bozulabilir.
- Vektör tabanlı artırma
  - Dropout: eğitim bittikten sonra dropout yeniden açılarak aynı cümlenin BERT temsili için farklı vektörler üretilir; her farklı vektör bir artırılmış örnek gibi kullanılır.
  - Mixup: iki eğitim örneği ($i$ ve $j$) ile 0-1 arasındaki bir katsayı kullanılarak iki noktanın arasındaki bir nokta alınır, etiketler de aynı oranda karıştırılır.
  - Gürültü (noise): cümle vektörlerine gürültü eklenerek eğitmek.
- Deney düzeni
  - Farklı sınıf sayılarına ve farklı görevlere sahip 10 veri seti seçildi; her birinden 1000 eğitim ve 4000 test örneğinden oluşan bir alt küme kullanıldı.
  - Gerekçe: veri seti zaten büyükken (ör. 10 bin örneğe 10 bin gerçek örnek bile eklense) başarı anlamlı değişmez; yöntemlerin etkisi az veride görülebilir.
  - 1000 gerçek + 1000 artırılmış = 2000 örnekle eğitim; artırma kullanmayan model "Vanilla". Her yöntem farklı başlangıçlarla 20 kez çalıştırıldı ve t-testi ile ($\alpha = 0{,}05$) karşılaştırıldı.
  - Cümle temsili sonucu çok etkiler: word2vec, LSTM ya da TF-IDF gibi zayıf temsillerde Vanilla başarısı yaklaşık %70-80'dir ve hemen her yöntem başarıyı artırır; BERT temsillerinde Vanilla zaten yaklaşık %90-95'tir ve artırma yöntemleri neredeyse hiç kazanç sağlamadı.
- Eğitim sırası ve müfredat öğrenme (ekrandan, 00:15:00)
  - Sorulan soru: gerçek ve artırılmış örnekleri ayırt edebildiğimize göre, onlara farklı davranmak ya da eğitim sırasını değiştirmek başarıyı artırır mı?
  - Denenen sıralamalar: Vanilla, Mixed, Augmented Data First, Augmented Data in the Middle, Augmented Data After, Curriculum Learning, Random Curriculum Learning, Anti Curriculum Learning, Cyclical Curriculum Learning, Modified Cyclical Curriculum Learning.
  - Müfredat öğrenme (curriculum learning): örnekler kolaydan zora sıralanır; model önce kolay örneklerle, sonra hepsiyle eğitilir. Kolaylık, Vanilla modelinin her örnek için verdiği kayıp (loss) değeriyle ölçülür; kaybı düşük örnek kolaydır. İnsan öğrenmesinden ilham alır.
  - Anti curriculum önce zor örneklerle, random curriculum rastgele bir alt kümeyle başlar.
  - Döngüsel müfredat öğrenme (Cyclical Curriculum Learning, CCL): kullanılan veri miktarı döngüsel olarak değişir (kolaylar, hepsi, yine kolaylar...).
  - Modified CCL: eğitim aynıdır, fark zorluk skorlarının belirlenmesindedir. Özgün CCL'de skorlar gerçek ve artırılmış verinin birlikte eğitildiği modelden alınırken, değiştirilmiş sürümde Vanilla model yalnız gerçek örneklerle eğitilip bütün (artırılmış dahil) örneklerin skorları bu modelden alınır.
- Sonuçlar ve süre karşılaştırması (ekrandan, 00:20:00)
  - CCL ve Modified CCL, Vanilla'ya karşı diğer sıralamalardan çok daha fazla galibiyet aldı. CCL artırma olmadan da Vanilla'yı yener (yaklaşık 7'ye 0), ancak Modified CCL ile artırma birlikte kullanılınca galibiyet sayısı 9-10'a çıktı; yani sıralama ile artırmanın birleşimi daha iyi sonuç verdi.
  - Basit yöntemlerin (rs, rd, aeda, noise, mixup) maliyeti neredeyse sıfırdır; başka bir modele ihtiyaç duyan yöntemlerde (geri çeviri, GPT-2, BERT tabanlı mask fill, dropout, word2vec) süre çok artar.
  - Sınırlılık: artırılmış veri eğitimden önce bir kez üretildi; görüntülerde yaygın olan çevrim içi (online) artırma (her epoch ya da batch öncesi yeniden üretme) yavaş yöntemler yüzünden yapılmadı ve gelecekte incelenebilir.
- Seminer sunumu 2: Ağ protokolü ve bilgi güvenliği
  - Bilgi güvenliği, kurumların cihazlarını ve bu cihazlarda işlenen verileri korumayı amaçlayan çalışma alanıdır. Amaçları: veri bütünlüğü, erişim yönetimi, mahremiyet ve gizlilik, sistem devamlılığı.
  - Tehdit türleri: dahili (iç) ve harici (dış). Sunumda iç tehditlerin yaklaşık %80, dış tehditlerin yaklaşık %20 olduğu söylendi.
  - İç tehdit unsurları: yetersiz ya da bilgisiz kullanıcı ve çalışan, veri imhası, kötü niyetli çalışan, sistem çökmesi, doğal afetler. Dış tehditler: kullanıcıyı manipüle ederek ağa erişim elde etme ve uzaktaki bir bilgisayardan teknik yöntemlerle yasa dışı erişim.
  - Korunma: parola değişimi, kullanıcı hesabı denetimi, grup tanımları, hata toleransı; fiziksel güvenlik (kilitler, güvenlik görevlileri), şifreleme, kimlik doğrulama, açık anahtarlı şifreleme ve sanal yerel ağ (VLAN).
  - Saldırgan türleri: profesyonel saldırganlar, deneyimsiz genç saldırganlar, kurum çalışanları, endüstri ve teknoloji casusları, yabancı devletler.
  - Saldırgan kaliteleri ve tahmini sayıları (ekrandan, 00:30:00): başlangıç düzeyinde milyonlarca, orta seviye onbinlerce, yırtıcı binlerce, çok tehlikeli yüzlerce.

## Hocanın Özellikle Vurguladığı Kısımlar

- Çalışmanın özgünlüğü (novelty)
  - Hoca bir sunumdan sonra çalışmanın orijinalliğinin nereden geldiğini ve ne yenilik eklediğini sordu; doktora düzeyinde bir çalışmanın özgün bir katkı içermesi gerektiğini vurguladı.
- Araştırma problemini netleştirmek
  - Ağ güvenliği gibi geniş bir konuda ne yapılacağı açık olmalıdır: veri analizi mi, makine öğrenmesi mi, simülasyon mu? Bunu netleştirmek için önce bol makale okunmalıdır; konu muğlak kalırsa görüşülen hocalar da alanın kendi çalışma alanlarına uygun olup olmadığını söylemekte zorlanır.
  - Önerilen yöntemin nasıl test edileceği (simülasyon, fizibilite çalışması) baştan düşünülmelidir.
- Büyük dil modelleriyle çalışmanın donanım sorunu
  - ChatGPT benzeri büyük dil modellerini eğitmek ve test etmek çok ciddi işlem gücü ister. Veriyi parça parça gören bir eğitim için öğrenmeyi pekiştirecek yinelemeli (iterative) bir eğitim düzeni tasarlamak gerekir; hocaya göre bu başlı başına yenilikçi bir araştırma konusu olabilir.

## Kısa Tekrar Notları

- Veri artırma: yeni örnek türetme; az veri, aşırı öğrenme ve düzenlileştirme için.
- Metin artırma görüntüden zordur: küçük değişiklik anlamı ve etiketi değiştirebilir.
- EDA: RI, RD, RS, SR. AEDA: rastgele noktalama ekleme. Geri çeviri, GPT-2 ile devam ettirme.
- İkilem: etiketi koru ama metni yeterince değiştir.
- Iterative Mask Fill: her kelimeyi sırayla maskele, MLM'nin en iyi $k$ tahmininden skorla orantılı rastgele seç. Haberde iyi, duygu analizinde kötü.
- Vektör tabanlı: dropout, mixup, gürültü.
- Deney: 10 veri seti, 1000 eğitim / 4000 test, 20 tekrar, t-testi ($\alpha=0{,}05$).
- Güçlü temsil (BERT) varken artırmanın kazancı küçüktür.
- Sıralama önemlidir: CCL ve Modified CCL artırmayla birlikte en iyi sonuçları verdi.
- Model gerektiren artırma yöntemleri çok yavaştır; online artırma gelecek çalışmadır.
- Bilgi güvenliği: bütünlük, erişim, gizlilik, devamlılık; iç ve dış tehditler; fiziksel ve teknik önlemler.
- Seminer çalışmasında özgünlük, test yöntemi ve makale okumayla netleşmiş bir problem tanımı beklenir.

## Detaylı Açıklamalar

- Bu kayıtta lisansüstü seminer dersi kapsamında iki öğrenci sunumu ve hocanın geri bildirimleri yer alır. Birinci sunum metin veri artırma yöntemlerini karşılaştıran bir deneysel çalışmayı, ikinci sunum ağ ve bilgi güvenliğine giriş niteliğindeki bir konu tanıtımını anlatır.
- Metin veri artırmada temel sorun, metne yapılan küçük bir değişikliğin anlamı değiştirebilmesidir. EDA'nın dört işlemi (ekrandan, 00:05:00) aynı örnek cümle üzerinde gösterildi: "A sad, superior human comedy played out on the back roads of life." cümlesinden SR ile "A lamentable, superior human comedy played out on the backward road of life.", RI ile "... played out on funniness the back roads of life.", RS ile "... played out on roads back the of life.", RD ile "A sad, superior human out on the roads of life." elde edilir. AEDA aynı cümleye yalnız noktalama ekler; örneğin "a sad , superior human comedy played out on the back roads ; of life ; ." gibi.
- Iterative Mask Fill algoritması (ekrandan, 00:10:00) şu adımlardan oluşur: önceden eğitilmiş bir MLM, döndürülecek tahmin sayısı $k$ ve artırılacak cümle girdidir. Cümle kelimelere ayrılır, uzunluğu $l$ bulunur; $i = 1 \ldots l$ için $i$. kelime `<mask>` yapılır, MLM'den skorlar ve tahminler alınır, `SELECT_WORD` ile bir kelime seçilir ve $i$. konuma yazılır. `SELECT_WORD` skorların toplamını alır, $p = \text{scores}/\text{sum}$ ile olasılıklara çevirir ve $1 \ldots k$ arasından bir $j$'yi $p$ olasılığıyla seçip `preds[j]` döndürür. Seçim her adımda güncellenmiş cümle üzerinden yapıldığı için değişiklikler birikir ve cümle başlangıçtakinden belirgin biçimde uzaklaşabilir.
- Deneylerde artırma yöntemlerinin Vanilla'ya karşı galibiyet ve yenilgileri t-testiyle sayıldı. Sunumdaki tabloda yalnız kaybetmeyen yöntemler gösterildi; örneğin gürültünün 3 galibiyet 1 yenilgisi, GPT-2'nin 1 galibiyet 0 yenilgisi olduğu söylendi. <!-- BELİRSİZ: sonuç tablosunun karesi yok; diğer yöntemlerin galibiyet/yenilgi sayıları altyazıda net değil. -->
- Eğitim sıralamaları (ekrandan, 00:15:00) şu çağrı dizileriyle tanımlandı:
  - Vanilla: `Model.fit(x_train, y_train)`; Mixed: `Model.fit(x_mixed, y_mixed)`.
  - Augmented Data First: `fit(x_aug, y_aug)` sonra `fit(x_train, y_train)`; Middle: train, aug, train; After: train, sonra aug.
  - Curriculum: `fit(x_easy, y_easy)` sonra `fit(x_mixed, y_mixed)`; Random Curriculum: `x_sub` sonra mixed; Anti Curriculum: `x_hard` sonra mixed.
  - Cyclical ve Modified Cyclical Curriculum: easy, mixed, easy (ikisinin farkı zorluk skorlarının hangi modelden alındığıdır).
- Süre karşılaştırması tablosu (ekrandan, 00:20:00), 1000 örnek için ortalama bir bilgisayar ve GPU üzerindeki çalışma süresini milisaniye olarak verir: bact_tr 2.385.000, sr 2.26, ei 0.03, rs 0.03, rd 0.03, aeda 0.03, w2v 145.000, gpt2 2.477.000, tiny-imf 216.000, bert-imf 2.173.000, dropout 152.000, noise 0.008, mixup 0.007. En hızlıdan en yavaşa sıra: mixup, noise, ei/rs/rd/aeda, sr, w2v, dropout, tiny-imf, bert-imf, bact_tr, gpt2 (python ile sıralandı). <!-- BELİRSİZ: tablodaki "2.385.000" gibi değerlerde noktanın binlik ayırıcı mı ondalık mı olduğu karede belli değil; "ei" büyük olasılıkla rastgele ekleme (ri) yöntemidir. -->
- İkinci sunumda bilgi güvenliğinin amaçları, iç ve dış tehditler, korunma yöntemleri ve saldırgan türleri anlatıldı. Saldırgan kaliteleri pasta grafiğinde (ekrandan, 00:30:00) sayıca en büyük grubun başlangıç düzeyindeki saldırganlar (milyonlarca), en küçük grubun çok tehlikeli saldırganlar (yüzlerce) olduğu gösterildi; aradaki gruplar orta seviye (onbinlerce) ve yırtıcı (binlerce) saldırganlardır. <!-- BELİRSİZ: ikinci sunumun altyazısı büyük ölçüde bozuk; iç/dış tehdit yüzdeleri yalnız sözlü anlatımdan alındı. -->

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
