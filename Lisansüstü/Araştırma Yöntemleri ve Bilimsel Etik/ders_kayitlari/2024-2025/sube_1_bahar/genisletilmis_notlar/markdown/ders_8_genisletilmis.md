# Ders 8 Genişletilmiş Notu: Proje Önerisi Sunumları ve Geri Bildirim

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin biçimi
- 2. Birinci öneri: İngilizce tweet'lerde ironi tespiti
- 3. Birinci sunuma geri bildirim: öneri dili ve slayt tasarımı
- 4. İkinci öneri: IoT tabanlı afet sonrası yönetim sistemi
- 5. İkinci sunuma geri bildirim ve genel sunum ilkeleri
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin biçimi

Bu kayıt bir Zoom oturumudur ve dönem boyunca hazırlanan araştırma projesi önerilerinin öğrenci grupları tarafından sunulduğu haftalardan biridir. Öneriler TÜBİTAK 1001 başvuru biçimine göre hazırlanmıştır; slayt kapaklarında ve başlıklarında TÜBİTAK ve üniversite logoları, "TÜBİTAK 1001 Proje Sunumu" ifadesi görülür (ekrandan, 00:10:00). Birinci grup sunumunu sınıftan, kendi bilgisayarından ekran paylaşarak yapar; ikinci grup çevrim içi bağlanır ve sunarken kameraları açıktır (ekrandan, 00:50:00).

Derste iki öneri sunulur. Her sunumun ardından hoca hem slaytların biçimi hem de bir proje önerisinin nasıl yazılıp anlatılması gerektiği üzerine geri bildirim verir. Bu not, sunumların akademik içeriğini dersteki sırayla aktarır; ancak dersin asıl öğretici kısmı hocanın geri bildirimleridir (Bölüm 3 ve 5). Önerilerde anlatılanlar öğrencilerin planlarıdır; bazı teknik ifadelerin düzeltmeleri "Ders sonrası not" bloklarında verilmiştir.

## 2. Birinci öneri: İngilizce tweet'lerde ironi tespiti

Birinci grubun önerisinin başlığı "Sosyal Medyada İroni ve Alay Unsurlarının Otomatik Tespiti: İngilizce Tweet'ler Üzerine Bir Doğal Dil İşleme Yaklaşımı"dır (ekrandan, 00:10:00). Grup, İngilizceyi küresel bir dil olduğu için seçtiğini, başka dillerde de çalışmalar bulunduğunu belirtir.

### 2.1 Problem ve gerekçe

Grup, araştırmanın gerekliliğini dört başlıkta toplar: anlam belirsizliği ve ifade karmaşası, anlamsal yanlış yorumlamaya dayalı yanlış sınıflandırma, mevcut ironi tespit modellerinin performansının belli bir düzeyde kalması ve sosyal medya içeriklerinin analizindeki yetersizlik. İlk iki madde birbirine paraleldir: yazılı sosyal medya dilinde bir ifadenin ironik olduğu ilk okumada anlaşılmayabilir.

Bunu göstermek için grup, bir komedyenin bilinen bir esprisini örnek verir: büyükannesinin her gün yeni insanlarla tanışmasını sağlayan bir şeyin olduğunu, bunun da Alzheimer olduğunu söyleyen bir cümle. Bu ifadenin ironik olduğu yazılı metinde ilk bakışta anlaşılmayabilir ve birçok dil işleme modeli de bunu kolayca yakalayamaz.

Problem tanımı slaytında iki madde vardır (ekrandan, 00:20:00):

- SemEval-2018 Task 3A veri seti üzerinden bir uygulama.
- Sosyal medya dilinde ironik ifadeler yüzeysellikten çok bağlamsal derinlik taşır. Klasik metin madenciliği yöntemleri bu tür ifadeleri ayırt etmekte yetersiz kalabilir. İroni, çoğunlukla söylenenin tersini ima eder.

Yöntem bölümünü sunan öğrenci, teknik problemi şöyle açıklar: kısa bir tweet'ten bağlamı anlamak zordur. Örneğin siyasi bir içerikte "haha I love this guy" diye atılan bir tweet'in ironik olup olmadığını anlamak için yazarın o kişi hakkındaki geçmiş görüşlerini bilmek gerekebilir. Önerilen çalışmada böyle bir geçmiş bilgisi yoktur; yalnız kısa cümlelerden yapı anlaşılmaya çalışılacağı için frekans temelli bir yaklaşım seçilmiştir.

### 2.2 Literatür taraması

Literatür slaytında üç başlık vardır (ekrandan, 00:15:00):

- **İroninin türleri ve sınıflandırılması:** Literatürde verbal irony, situational irony ve sarcasm gibi farklı ironi türleri tanımlanmıştır. Sarkazm (alaycı ironi) daha agresif bir ton taşıdığı için farklı tespit yöntemleri gerektirir. Bu ayrımlar sınıflandırma modellerinin eğitiminde dikkate alınmalıdır.
- **Derin öğrenme ve dil temsilleri:** BERT, RoBERTa, GPT gibi bağlamsal dil modelleriyle ironi tespitinde önemli artışlar sağlanmıştır; bu modeller cümlenin anlamını yalnız kelime düzeyinde değil bağlam içinde yorumlayabilir. Sunucu, bu çalışmaların bir ifadeyi önceki ve sonraki cümlelerle birlikte analiz ettiğini ekler.
- **Çoklu modalite (metin + emoji + görsel):** Bazı çalışmalar tweet'lerdeki emoji, resim, hashtag gibi yardımcı öğelerin ironik ifadeyi belirlemede etkili olduğunu göstermiştir; bu yüzden çoklu modalitelerin birlikte işlendiği modeller yaygınlaşmaktadır. Sunucu, internet "meme"lerini de bu tür içeriğe örnek verir.

Sunucu ayrıca ironide yüzeydeki anlam ile kastedilen anlam arasındaki duygu çelişkisinin tespitin özü olduğunu söyler. Başka dillerdeki çalışmalarda da genellikle BERT tabanlı yaklaşımlar kullanıldığını belirtir. Bir sonraki slaytta yer alan Venn şemasında dramatik, durumsal (situational) ve sözel (verbal) ironinin ortak ve ayrı özellikleri gösterilir; örneğin sözel ironi "bir karakterin bir şey söyleyip tersini kastetmesi" olarak tanımlanır ve sarkazmın bir sözel ironi biçimi olabileceği belirtilir (ekrandan, 00:45:00).

### 2.3 Amaç, güçlü ve zayıf yönler

Projenin amacı, doğal dil işleme alanında Harmony Search kullanılarak ve diğer modellerin yaklaşımları da test edilerek ironik ve alaycı ifadelerin otomatik tespitidir. Beklenen kullanım alanları sosyal medya moderasyonu, ticari ve politik karar destek ve reklam içeriklerine yönelik endüstriyel projelerdir.

Grup bir güçlü-zayıf yön analizi verir:

- **Güçlü yönler:** Harmony Search algoritmasının kullanılmasıyla yeni bir yaklaşım; büyük verilerde başarılı ve ölçeklenebilir olması; önceki modellere göre performans avantajı beklentisi.
- **Zayıf yönler:** Harmony Search'ün uygulanmasının görece zor olması ve uzmanlık gerektirmesi; veri setinin kaliteli ve doğru olma zorunluluğu (zayıf veride başarı düşer).
- **Fırsatlar:** sosyal medya moderasyonu, pazarlama analitiği, çok dilli ve kültürler arası ironi tespiti potansiyeli.
- **Tehditler:** doğal dil işleme alanındaki hızlı değişime ayak uyduramama, veri gizliliği düzenlemeleri.

### 2.4 Veri seti

Grup, SemEval (Semantic Evaluation) yarışmalarının 2018 yılındaki ironi tespiti görevinin veri setini seçmiştir. Seçim gerekçeleri: veri setinin dengeli olması ve dil bilimciler tarafından elle etiketlenmiş olması. Sunucu veri setinde yaklaşık 2300 ironik ve 2300 ironik olmayan örnek bulunduğunu, bölmenin yaklaşık %80 eğitim / %20 test olduğunu söyler.

> **Ders sonrası not:** SemEval-2018 Task 3 veri setinin eğitim kısmı büyük olasılıkla yaklaşık 3800 tweet (ironik ve ironik olmayan sınıflar yaklaşık eşit), test kısmı yaklaşık 800 tweet'tir; sunumda sözlü verilen "2300 + 2300" sayısı bu yüzden kesin değildir. Veri setinin dengeli olduğu doğrudur.

Veri setinin yapısı üç sütundan oluşur: benzersiz bir indeks, etiket (1 = ironik, 0 = ironik değil) ve tweet metni. Ayrıca eğitim, test ve testin doğru etiketli hali (karşılaştırma için "gold test") ayrı dosyalardır.

### 2.5 Veri ön işleme

Grup ön işleme adımlarını ironi tespitinin özel ihtiyaçlarına göre uyarladığını anlatır:

- **Küçük harfe dönüştürme:** "Love" ile "love" gibi büyük-küçük harf farkı olan yazımların aynı kelimeye işaret etmesi için uygulanır. Ancak sunucu, tamamı büyük harfle yazılmış vurgulu bir ifadenin ironiye işaret edebileceğini de belirtir; bu yüzden temizlik anlamlı işaretleri bozmayacak şekilde yapılmalıdır.
- **Noktalama ve özel karakter temizliği:** Yalnız anlamsız noktalama ve karakterler temizlenir. Örneğin olumsuz bir cümlenin sonuna gülen yüz konması cümleyi ironik hale getirebilir; bu tür işaretler korunur.
- **Durak kelimeler (stop words):** İngilizcede tek başına anlam taşımayan "the", "a" gibi kelimeler önce çıkarılmış, ancak anlama katkıda bulundukları ve başarıyı artırdıkları görüldüğü için geri eklenmiştir.
- **Tokenizasyon ve köke indirme:** Cümle basit parçalara bölünür; "running" gibi kelimeler "run" köküne indirilir.

> **Ders sonrası not:** Sunucu "running" kelimesinin "run" köküne indirilmesini tokenizasyonun parçası olarak anlattı. Tokenizasyon metni parçalara (token) bölmektir; bir kelimeyi köküne indirmek ayrı bir adımdır ve kök bulma (stemming) ya da sözlük biçimine indirme (lemmatization) olarak adlandırılır.

### 2.6 Özellik çıkarımı: TF-IDF

Tweet'lerin sayısal matrislere dönüştürülmesi için TF-IDF (Term Frequency – Inverse Document Frequency) seçilmiştir. Gerekçeler: küçük veri setlerinde başarılı çalışması, Naive Bayes, lojistik regresyon, random forest gibi klasik sınıflandırıcılarla uyumu ve uygulamasının kolay olması. Word2Vec bağlamı yakalamada, RoBERTa ise hem biçim hem bağlamda çok başarılıdır; ancak yapıları ve hesaplama maliyetleri yüksek olduğu için grup TF-IDF ile ilerlemeye karar vermiştir.

> **Ek bilgi (derste anlatılmadı):** TF-IDF'de bir terimin bir belgedeki ağırlığı, o belgede geçme sıklığı (TF) ile tüm belgelerde ne kadar nadir olduğunun ölçüsünün (IDF, genellikle $\log\frac{N}{df_t}$) çarpımıdır. Böylece her belgede geçen sıradan kelimelerin ağırlığı düşer, ayırt edici kelimelerin ağırlığı artar.

### 2.7 Özellik seçimi ve Harmony Search

TF-IDF sonucunda matrisler çok büyür. "Özellik Seçimi Sorunu" slaytında bu durum özetlenir (ekrandan, 00:45:00):

- Yüksek boyutluluk ve aşırı öğrenme: 20.000'den fazla özellik → overfitting.
- İşlem süresi ve model performansı için özellik azaltımı şarttır.
- İki aşamalı çözüm: filtreleme + Harmony Search.

Harmony Search, müzisyenlerin uyumlu bir armoni bulmak için çalgılarının perdesini ayarlamasından esinlenen meta-sezgisel bir arama algoritmasıdır. Sunucunun anlatımına göre rastgele bir aday küme seçilir, kalan olasılıklar arasında rastgele denemeler yapılır, müzik aletlerindeki perde ayarına benzeyen bir ayarla sezgisel olarak iyileştirilir ve iterasyonlarla en iyi özellik kümesine yaklaşılır.

"Harmony Search Parametreleri" slaytındaki değerler şunlardır (ekrandan, 00:25:00):

- HMS (harmoni belleği boyutu): 50
- HMCR (harmoni belleğini dikkate alma oranı): 0,7
- PAR (perde ayarlama oranı): 0,3
- İterasyon: 10.000
- Amaç fonksiyonu: 5 katlı çapraz doğrulama ile F1 skoru
- Adımlar: Başlat → Harmoni üret → İyileştir → Değerlendir → Güncelle → Sonlandır

Aynı slayttaki akış şeması, yeni bir harmoninin her bileşeninin nasıl üretildiğini gösterir (ekrandan, 00:25:00):

```text
ran() < HMCR ?
  Hayır -> Random Selection:    trial1 = ran() x (UB - LB)
  Evet  -> Memory Consideration: trial2 = HM( int(ran() x HMS) + 1 )
           ran() < PAR ?
             Hayır -> trial2 olduğu gibi kalır
             Evet  -> Pitch Adjustment:
                      ran() < 0.5 ?
                        Evet  -> trial3 = trial2 - ran() x bw
                        Hayır -> trial4 = trial2 + ran() x bw
```

Burada $\text{ran}()$ 0 ile 1 arasında düzgün dağılımlı rastgele sayı, HM harmoni belleği, UB ve LB değişkenin üst ve alt sınırı, $bw$ perde ayarının bant genişliğidir. HMCR = 0,7 için bileşenlerin yaklaşık %70'i bellekten, %30'u rastgele seçilir; bellekten alınanların da yaklaşık %30'u (PAR = 0,3) küçük bir kaydırmaya uğrar.

> **Ders sonrası not:** Slayttaki rastgele seçim formülü $\text{ran}() \times (UB-LB)$ biçimindedir; standart Harmony Search'te bu değer büyük olasılıkla $LB + \text{ran}() \times (UB-LB)$ olarak yazılır, aksi halde alt sınır sıfırdan farklıysa değer aralığın dışına düşebilir.

> **Ek bilgi (derste anlatılmadı):** Özellik seçiminde Harmony Search genellikle ikili (binary) biçimde kullanılır: her harmoni, her özelliğin seçilip seçilmediğini gösteren 0/1 değerli bir vektördür. Amaç fonksiyonu, seçilen özellik alt kümesiyle eğitilen sınıflandırıcının çapraz doğrulama başarısıdır; bellekteki en kötü harmoni, daha iyi bir yeni harmoniyle değiştirilir.

### 2.8 Sınıflandırıcılar ve sonuçlar

Üçüncü sunucu, üç denetimli makine öğrenmesi algoritmasının seçildiğini anlatır:

- **Naive Bayes:** Metin sınıflandırmada yaygın ve başarılıdır; farklı öğrenme prensibiyle probleme farklı bir bakış açısı katar.
- **Random Forest:** Eğitim verisinden çok sayıda karar ağacı oluşturur; yüksek doğruluğu nedeniyle seçilmiştir. Dezavantaj olarak ağaçların oluşturulmasının yavaş olabileceği ve modelin yorumlanabilirliğinin azalabileceği söylenir.
- **Destek vektör makineleri (SVM):** Yüksek boyutlu uzayda verileri en iyi ayıran sınırı bulan güçlü bir algoritmadır; maksimum marj yaklaşımıyla karar sınırını belirleyen vektörlere (destek vektörlerine) odaklanır. Yüksek boyutlu verilerde etkilidir ama parametre ayarının iyi yapılması gerekir.

> **Ders sonrası not:** Sunucu Random Forest'ta "sonuçta nihai bir karar ağacı ortaya çıktığını" söyledi. Random Forest tek bir nihai ağaç üretmez; çok sayıda ağacın tahminleri oylama (sınıflandırmada çoğunluk oyu) ile birleştirilir.

Grup, sözlü olarak üç algoritma içinde en iyi doğruluğu ortalama %66,49 ile Random Forest'ın verdiğini, diğer ikisinin birbirine yakın olduğunu ve hız ile doğruluk açısından Random Forest'ın tercih edildiğini söyler. KNN'in basit ve sezgisel olmasına karşın doğruluğunun düşük kaldığı, CNN'in ise metin sınıflandırmada da kullanılmakla birlikte çok veri ve uzun eğitim süresi gerektirdiği için seçilmediği belirtilir. Bu anlatım biçimi hocanın geri bildiriminin ana konusu olacaktır (Bölüm 3.1).

Başarıyı artırmak için önerilen yollar: özellik mühendisliği, veri setini ya da ifade kalıplarını genişletme, alternatif ve meta-sezgisel algoritmalar, tek bir sınıflandırıcı yerine birden fazlasını birleştiren topluluk (ensemble) modeller.

### 2.9 Proje yönetimi ve iş paketleri

Dördüncü sunucu proje yönetimi kısmını anlatır. İş-zaman çizelgesi 36 aylık bir Gantt şemasıdır ve 8 iş paketi içerir; her iş paketinin proje başarısındaki önemi %12,5 olarak eşit dağıtılmıştır ($8 \times 12{,}5 = 100$) (ekrandan, 00:30:00). Sunucu, teorik iş paketlerine daha az, uygulama iş paketlerine daha çok süre ayırmayı tercih ettiklerini söyler. Şemadaki iş paketleri şunlardır:

- 1. Harmoni arama algoritması için teorik veri toplanması
- 2. Harmoni araması için kaba kodun yazılması
- 3. Doğal dil işleme hakkında teorik bilgilerin ve uygulamaların araştırılması
- 4. Literatür taramasının ve arama algoritmalarının araştırılması
- 5. Özgeçmişlerden ve iş ilanlarından doğal dil işleme yöntemleriyle bilgi çıkarımının yapılması
- 6. Harmony tabanlı MSD
- 7. İngilizce tweet'lerden ironi tespiti
- 8. Derleme oluşturma ve açıklama

<!-- BELİRSİZ: 6. iş paketindeki "MSD" kısaltmasının açılımı derste söylenmedi. -->

Her iş paketi için bir tablo hazırlanmıştır: hedef, yapılacak işler, başarı ölçütü, ara çıktılar, risk yönetimi ve B planı. Sunucunun anlattığı örnekler:

- **1. iş paketi:** Başarı ölçütü, Harmony Search'ün bu proje için uygun bir algoritma olup olmadığının teyit edilmesidir; teyit edilemezse proje çıkmaza gireceği için ilk iş paketine konmuştur. Ara çıktılar: sezgisel algoritmalarla ilgili doküman ve ironi tespitine uygulanabilirlik üzerine kısa bir değerlendirme raporu. Risk: algoritmanın uygun olmaması; B planı: alternatif arama algoritmaları.
- **2. iş paketi:** Ana kodun yazılması; ara çıktılar kodun kendisi ve satırların işlevinin açıklaması. Risk: kodun kararlı çalışmaması; tedbir: kodu çok sayıda örnekle deneyerek olgunlaştırmak.
- **3. iş paketi (ekrandan, 00:35:00):** Hedef, ironi tespitinin bağlı olduğu doğal dil işleme konusunda yetkinlik kazanmak ve hedef çalışmaya uyarlanabilecek paralel çalışmaları bulmaktır. Başarı ölçütü: önceki çalışmalar incelendiğinde ironi tespitinin doğal dil işleme ile başarıyla yapılabileceğinin teyit edilmesi. Ara çıktılar: literatürdeki yaklaşımların özetlendiği teknik rapor, önceki ironi tespiti çalışmalarının derlendiği belge, yaygın algoritmaların (ör. Naive Bayes, SVM, LSTM) listesi. Risk: alanın genişliği nedeniyle odağın dağılması; B planı: akademik danışmanlık desteğiyle kapsamın netleştirilmesi.
- **4. iş paketi:** Başarı ölçütü, Harmony Search'ün güçlü ve zayıf yönlerinin diğer arama algoritmalarıyla karşılaştırılmasıdır. Risk: literatürde dağınık ya da konu dışı kaynakların çokluğu; tedbir: anahtar kelimelerle aramanın sınırlarını daraltmak.

Araştırma altyapısı olarak yüksek performanslı bir bilgisayar, Python 3 ve doğal dil işleme kütüphaneleri, Excel ve GitHub gibi araçlar sayılır. Beklenen ekonomik etki etkili bir veri setinin oluşturulması, hedef kitle ise akademisyenler, öğrenciler ve örneğin reklam şirketleri için yazılım geliştiren Ar-Ge firmalarıdır.

## 3. Birinci sunuma geri bildirim: öneri dili ve slayt tasarımı

### 3.1 Proje önerisi bitmiş bir çalışma gibi anlatılmaz

Hoca, slaytlarda CNN, RNN gibi pek çok yöntemin sayıldığını hatırlatıp grubun bunları uygulayıp uygulamadığını sorar. Ardından temel eleştirisini yapar: sunum, "şunları yaptık, bunları tercih etmedik" diye, sanki çalışma bitmiş de bitmiş bir çalışma anlatılıyormuş gibi yapılmıştır. Oysa bu bir proje önerisidir ve öneride sonuç beklenmez.

Hocanın tarif ettiği doğru kurgu şudur: Proje önerisinde bir proje önerilir. Riskleri nelerdir, literatürde bununla ilgili neler yapılmıştır, ne eksik kalmıştır, o eksik nasıl tamamlanacaktır ve bunun için hangi yöntem uygulanacaktır, bunlar yazılır. Dil "uyguladık" değil "uygulayacağız"dır. Yöntemin neden seçildiği de literatüre dayandırılır: geçmişte bu ya da benzer bir soruyu çözmek için şu yöntemler uygulanmıştır; biz de kendi araştırma sorumuzu bu yöntemi kullanarak cevaplamayı planlıyoruz. Öneri bu anlamda bir plandır.

> **Hocanın vurgusu:** Proje önerisinde "yaptık" denmez, "yapmayı planlıyoruz" denir. Literatürde ne yapıldığı, neyin eksik kaldığı ve bu eksiğin hangi yöntemle nasıl giderileceği anlatılır.

Bununla birlikte ön deneme yapmak yasak değildir. Literatüre bakıldıktan ve literatürdeki yöntemlere atıf yapıldıktan sonra küçük bir veri üzerinde **pilot çalışma** yapılabilir. Bu durumda "pilot çalışmada şunları denedik, şu yöntem iyi sonuç verdi, bu yüzden asıl çalışmada bunu kullanmayı planlıyoruz" denebilir. Böylece ön sonuçlar, bitmiş bir çalışmanın sonucu olarak değil, yöntem seçiminin gerekçesi olarak sunulur. Yöntem tercihi, ya önceki literatüre atıf yapılarak ya da pilot çalışmaya dayanarak gerekçelendirilir.

### 3.2 Slayt tasarımı

Hoca, genel olarak slaytlarda çok fazla metin olmaması gerektiğini, yalnız belli başlı noktaların yer alması ve bunların görülebilir olması gerektiğini söyler. Yazı tipleri çok küçük olmamalıdır. Hoca birinci grubun bazı slaytlarını iyi örnek olarak açtırır: ana noktaları belli, yazıları ne çok küçük ne çok büyük olan, yanında şekil bulunabilen slaytlar.

Kod konusunda hoca şunu söyler: slayta kod konabilir, ama kodun kendisi değil, ne yapılacağını anlatan sözde kod (pseudocode). Bu öneride kod yoktur çünkü bir araştırma önerisidir; ancak örneğin bitirme projesi gibi uygulanmış bir çalışma sunulurken hangi çalışmanın nasıl uygulandığını ve hangi kodların kullanıldığını göstermek için, yazı tipi çok küçük olmayacak şekilde sözde kod koymak yararlıdır.

Diyagram ve şemalar açık olmalıdır. Bir diyagrama bakan kişi orada ne yapıldığını, adım adım, diyagramdan anlayabilmelidir.

> **Hocanın vurgusu:** Slaytta az metin, belirgin ana noktalar, okunur yazı tipi; diyagramlar ise kendi başına anlaşılır olmalıdır.

### 3.3 Sunuş tekniği

Hoca, önceki derste anlattığı sunum tekniklerine gönderme yaparak şunları hatırlatır: slayt okunmaz, anlatılır; ne çok yavaş ne çok hızlı, ne çok yüksek ne çok kısık sesle konuşulur. Çevrim içi sunumlarda kamera açık olmalıdır, çünkü sunuşun nasıl yapıldığı da görülmelidir. Slaytların yalnız biçimine değil, konuşmacının slaytı okuyup okumadığına, konuşma hızına ve sesine, yani sunum tekniklerine ne kadar dikkat ettiğine bakılır.

## 4. İkinci öneri: IoT tabanlı afet sonrası yönetim sistemi

İkinci grubun önerisinin başlığı "IoT Teknolojilerini Kullanan Afet Sonrası Yönetim Sistemi"dir (ekrandan, 00:50:00). Amaç, nesnelerin interneti (IoT) teknolojileriyle gerçek zamanlı veri toplamak, analiz etmek ve afet sonrası yönetimde doğru kararlar almaktır. Sunumun içeriği: araştırma sorusu ve amaç, IoT teknolojisi, bulanık mantık tabanlı karar destek sistemi, proje hedefleri, planlama, yazılım geliştirme, yöntem ve beklenen çıktılar.

### 4.1 Araştırma sorusu ve amaç

Projenin ana araştırma sorusu şudur: IoT teknolojileri kullanılarak afet sonrası yönetim süreçlerinin verimliliği nasıl artırılabilir? Amaç, afet sonrası hızlı ve doğru bilgi toplayarak kaynakların daha verimli kullanılmasını sağlayan bir sistem geliştirmektir. Sistem, afet bölgesindeki bina hasarları ve insan yoğunluğu gibi kritik bilgileri değerlendirerek kurtarma ekiplerinin öncelik belirlemesine yardım edecektir.

### 4.2 IoT teknolojisi ve bulanık mantık

"IoT Teknolojisi Nedir?" slaytında tanım şöyledir (ekrandan, 00:50:00): IoT (Internet of Things, nesnelerin interneti), fiziksel nesnelerin sensörler, yazılımlar ve ağ bağlantılarıyla donatılarak birbirleriyle ya da merkezi sistemlerle veri alışverişi yapabilmesini sağlayan bir teknoloji ekosistemidir; akıllı ev cihazlarından endüstriyel makinelere kadar geniş bir yelpazede kullanılır. Slayttaki dört temel özellik:

- **Sensörler ve veri toplama:** Nesneler sıcaklık, nem, hareket, ışık gibi fiziksel verileri sensörlerle toplar (ör. akıllı termostatın ortam sıcaklığını ölçmesi).
- **Bağlantı (internet / ağ):** Toplanan veriler Wi-Fi, Bluetooth, GSM gibi protokollerle iletilir (ör. araçların trafik bilgisini buluta göndermesi).
- **Veri işleme ve analiz:** Veriler bulutta ya da yerel sunucularda işlenip anlamlı sonuçlara dönüştürülür (ör. fabrikalarda arızaların önceden tespiti).
- **Otonom karar alma:** Yapay zekâ, makine öğrenmesi ya da algoritmalarla sistem otomatik karar alabilir (ör. akıllı sulama sistemlerinin hava durumuna göre suyu ayarlaması).

Bulanık mantık, kesin olmayan ya da belirsiz verilerle karar alma süreçlerini simüle eden bir yapay zekâ yöntemi olarak tanımlanır. Afet yönetimi gibi karmaşık durumlarda belirsiz verileri işleyerek hızlı karar alınmasına yardım edecektir.

> **Ek bilgi (derste anlatılmadı):** Bulanık mantıkta bir değer bir kümeye ya ait ya değil diye değil, 0 ile 1 arasında bir üyelik derecesiyle ait olur (ör. bir bölgenin "yüksek hasarlı" olma derecesi 0,7). "Hasar yüksek VE yoğunluk fazla İSE öncelik yüksek" gibi kurallar bu derecelerle değerlendirilir ve sonuç durulaştırma (defuzzification) ile sayısal bir skora çevrilir.

### 4.3 Proje hedefleri

Grup altı hedef sayar:

- 1. IoT tabanlı hasar algılama altyapısı: afet bölgesinde sıcaklık, nem, bina hasar seviyesi gibi verilerin sensörlerle toplanması.
- 2. İnsan yoğunluğunun tespiti: baz istasyonlarından ve Wi-Fi ağlarından anonim verilerle bölgedeki insan yoğunluğunun tahmini.
- 3. Öncelik derecelerini belirleyen bir karar destek sistemi: örneğin bina hasarı yüksek ve insan yoğunluğu fazla bir bölge tespit edildiğinde yüksek öncelikli alarm.
- 4. Entegre yönetim platformu: verileri görselleştirerek operatörlerin strateji belirlemesine yardım.
- 5. Mevcut sistemlere katkı ve farklı afet türlerine uyarlanabilirlik.
- 6. Can kaybını azaltmak ve hızlı müdahale.

### 4.4 Proje planlaması

"Proje Planlaması" slaytı beş aşamadan oluşur (ekrandan, 00:55:00):

- **A. Proje hazırlık aşaması:** İhtiyaç analizi (afet yönetimindeki mevcut sorunların tespiti, AFAD, yerel yönetimler ve üniversitelerle görüşmeler, literatür taramasıyla benzer sistemlerin incelenmesi); kapsam belirleme (sistem sınırları, minimum çalışan ürün (MVP) için gereken temel özellikler, başarı kriterleri). Sunucu, ilk aşamada deprem verilerine odaklanacaklarını söyler.
- **B. Teknik tasarım:** Donanım altyapısı (uygun sensör seçimi, ör. ivmeölçer ve jiroskop; GSM, Wi-Fi, LoRa gibi iletim protokolleri; enerji yönetimi); yazılım mimarisi (veri toplama ve iletişim modülleri, bulut tabanlı depolama, belirsiz veriler için bulanık mantık motoru, kullanıcı dostu görselleştirme arayüzü).
- **C. Geliştirme süreci:** Çevik (agile) metodoloji; iki haftalık sprint'ler, her sprint sonunda gösterilebilir çıktı, sürekli entegrasyon ve test. Örneğin ilk sprint'te yalnız sensör verileri toplanır, ikincisinde bu veriler bulanık mantıkla işlenir. Pilot uygulama sınırlı bir alanda (üniversite kampüsü) yapılır.
- **D. Test ve doğrulama:** Birim testleri (her modülün ayrı ayrı test edilmesi), entegrasyon testleri (bileşenlerin birlikte çalışması, ör. sensörlerin bulutla iletişimi), saha testleri (gerçekçi afet senaryolarında performans), kullanıcı kabul testleri.
- **E. Dağıtım ve yaygınlaştırma:** Pilot bölge uygulaması, kullanıcı ve operatör eğitimleri, uzun dönemli bakım planı, ülke genelinde ölçeklendirme stratejisi.

Ayrıca afet yönetiminden sorumlu kurumlar, belediyeler ve ilgili bakanlıklarla mevzuata uygun veri paylaşımı için resmi görüşmeler planlanır.

### 4.5 Yazılım geliştirme ve mimari

Sistemin yazılım mimarisi bir binaya benzetilir. Temel katmanda IoT cihazları bulunur: Arduino ve C++ ile sensörlerden (ivmeölçer, barometre) gelen sinyaller işlenir. Orta katta bulut katmanı vardır: veriler bulut veritabanına aktarılır, Python ile yazılan bulanık mantık modülü arka planda bir aciliyet skoru hesaplar. Çatı katında, harita üzerinde renkli alarmlarla durumu gerçek zamanlı gösteren canlı bir kullanıcı arayüzü bulunur. Büyük veri işleme için Apache Spark kullanılması planlanır. İletişimde düşük güç tüketen ama kesintisiz veri ileten protokoller hedeflenir.

### 4.6 Pilot saha çalışması

"Pilot Saha Çalışması" slaytında dört başlık vardır (ekrandan, 01:00:00):

- **Uygulama alanı:** 5 stratejik bina, 7 baz istasyonu, 50 Wi-Fi erişim noktası, 10 IoT sensörü (Arduino Mega + ADXL345 / BMP180). Sunucu ADXL'nin deprem sarsıntısını ölçen bir ivmeölçer, BMP'nin sıcaklık ve basınç sensörü, Arduino Mega'nın ise bu sensörlerin verilerini toplayan ve kontrol eden kart olduğunu açıklar.
- **Veri toplama:** Normal koşullarda 24 saatte bir; anormal durumlarda anında veri iletimi. Bu, hızlı müdahale için önemlidir.
- **Test senaryoları:** 5,5 şiddetinde deprem; iletişim kesintisi gibi simüle edilmiş afet durumları.
- **İzlenen metrikler:** Veri doğruluğu ≥ %90, sistem tepki süresi < 10 saniye, 72 saat kesintisiz çalışma kapasitesi.
- **Değerlendirme:** Afet yönetimi ve belediye ekiplerinin katılımıyla performans analizi yapılacak; başarılı sonuç elde edilirse sistem beş büyükşehirde ölçekli uygulamaya geçecektir.

Bu metrikler üzerine hoca soru sorar (Bölüm 5.1).

### 4.7 Paydaş eğitimi

Grup, yalnız sistemi kurmanın yeterli olmadığını, kullanacak teknik ekiplerin, operatörlerin ve yöneticilerin eğitilmesi gerektiğini anlatır. Eğitim oryantasyonla başlar, sanal gerçeklik (VR) tabanlı afet simülasyonuyla gerçek senaryolar deneyimlenir, veri analizi ve alarm yönetimi için atölye çalışmaları yapılır. Hedef kitleye özel modüller vardır: teknik ekipler arıza giderme, operatörler alarm yönetimi, yöneticiler raporlama üzerine eğitilir. Eğitim yıllık olarak tekrarlanır, sınav ve sertifikayla değerlendirilir.

### 4.8 Yöntem

"Yöntem" slaytında yedi madde vardır (ekrandan, 01:05:00):

- **1. Araştırma tasarımı:** Karma yöntem benimsenmiştir. Nicel veriler IoT sensörleri ve iletişim altyapısından, nitel veriler afet yönetimi uzmanlarıyla görüşmelerden gelir; sistem performansı gerçek saha testleri ve simülasyon analizleriyle ölçülür. Sunucu, sensör verilerinin uzmanlarca yorumlanıp değerlendirileceğini açıklar.
- **2. Veri toplama yöntemleri:** Donanım tabanlı toplama (ivmeölçer, barometre, jiroskop sensörleriyle bina hasarı), GSM altyapısıyla hücre sinyali yoğunluğundan nüfus yoğunluğu tahmini, Wi-Fi analiziyle cihaz sayımı ve bağlantı süresi.
- **3. Veri analiz yöntemleri:** Sensör verisi için Kalman filtresi ve normalizasyon; nüfus verisi için aykırı değer temizleme, zaman eşitleme ve mekânsal interpolasyon. Sunucu, Kalman filtresinin sensördeki hatalı verileri temizleyerek daha doğru sonuç verdiğini, mekânsal interpolasyonun ise ölçüm alınamayan yerler için tahmini değer ürettiğini açıklar.
- **4. İstatistiksel analiz:** Tanımlayıcı (ortalama, medyan, Pearson korelasyonu) ve çıkarımsal (ANOVA, regresyonla hasar tahmini). Korelasyonla sensör verisi ile hasar düzeyi arasındaki ilişki, regresyonla gelecekteki hasar tahmini elde edilir.
- **5. Makine öğrenmesi:** CNN tabanlı derin öğrenmeyle hasar sınıflandırma (hafif, orta, ağır); PCA ile özellik azaltımı ve model optimizasyonu, böylece analiz süresinin kısalması.
- **6. Çok kriterli karar analizi:** Belirsiz veriler için bulanık mantık tabanlı karar desteği; sensörlerin veri alamadığı ya da eksik veri olan durumlarda daha tutarlı kararlar.
- **7. Geçerlilik ve güvenilirlik:** İç geçerlilik için 10 katlı çapraz doğrulama; dış geçerlilik için 3 farklı lokasyonda test edilerek genellenebilirlik ölçümü.

> **Ek bilgi (derste anlatılmadı):** Araştırma yöntemlerinde iç geçerlilik, gözlenen sonucun gerçekten incelenen etkenden kaynaklandığına ne kadar güvenilebileceğini; dış geçerlilik ise sonuçların başka ortamlara ve örneklemlere ne kadar genellenebileceğini anlatır. Slayttaki eşleştirmede çapraz doğrulama modelin aynı veri kaynağı içindeki tutarlılığını, farklı lokasyonlarda test ise genellenebilirliği sınamak için kullanılmıştır.

### 4.9 İş paketleri, etkiler ve risk yönetimi

İş paketlerinde önce bina ve köprü gibi yapıların durumunu gerçek zamanlı tespit edecek IoT cihazlarının tasarımı ve üretimi, ardından verilerin toplanıp analiz edileceği ve kullanıcıya sunulacağı afet yönetim platformu, bulanık mantık tabanlı karar destek sistemi, GSM ve Wi-Fi verileriyle nüfus hareketi analizi altyapısı, gerçek koşullarda test ve yaygınlaştırma, son olarak iletişim altyapısının güçlendirilmesi ve veri güvenliği yer alır.

Beklenen etkiler üç başlıkta toplanır: toplumsal (afet sonrası can kaybının azaltılması), ekonomik (akıllı şehirler ve sigorta gibi sektörlerde kullanılabilecek teknolojiler, nitelikli istihdam) ve ulusal güvenlik (alternatif iletişim altyapısıyla kriz anında kesintisiz bilgi akışı, afet yönetim protokollerine entegrasyon).

"Risk Yönetimi" slaytında 12 risk ve her biri için B planı vardır (ekrandan, 01:10:00):

| No | Risk | Alınacak tedbir (B planı) |
|---|---|---|
| 1 | Veri akışının kesilmesi, karar süreçlerinin aksaması | Çoklu iletişim kanalları (GSM, Wi-Fi, LoRaWAN, uydu); otomatik yedekleme |
| 2 | Hassas bilgilerin sızması, sistem manipülasyonu | AES-256 şifreleme; düzenli penetrasyon testleri; çok faktörlü kimlik doğrulama (MFA) |
| 3 | Yanlış veri toplama, hatalı afet tespiti | Aylık saha bakımı; yedek sensörler; anlık arıza bildirimi |
| 4 | Sistemin kapanması, veri kaybı | UPS ve jeneratörlerle enerji yedeği |
| 5 | IoT cihazlarında pil bitimi | Güneş paneli entegrasyonu; düşük güç modu algoritmaları |
| 6 | Veri tabanı bozulması | RAID yapılandırması; günlük yedekleme |
| 7 | Yetkisiz personelin sisteme erişimi | Biyometrik kimlik doğrulama; rol tabanlı erişim kontrolü |
| 8 | Yanlış alarm üretimi | Simülasyon tabanlı eğitimler; çift onaylı komut sistemi |
| 9 | Siber fidye yazılımı saldırıları | Güncel antivirüs yazılımları; şüpheli aktivite izleme |
| 10 | Fiziksel altyapı hasarı | Su geçirmez muhafazalar; sismik izolatörler |
| 11 | Veri merkezi yangını | Gazlı söndürme sistemleri; yangına dayanıklı veri kasaları |
| 12 | GPS manipülasyonu | Kuantum tabanlı konumlama; yer tabanlı yedek navigasyon |

### 4.10 Araştırma altyapısı ve çıktılar

Son sunucu, sistemin farklı coğrafyalara uyarlanabilir olması gerektiğini vurgular ve gereken altyapıyı sayar: iletişim sorunlarını GSM ve Wi-Fi ağları üzerinde test etmek ve sensör geliştirmek için IoT laboratuvarında prototipler; gerçek zamanlı afet verisini işleyecek bir veri merkezi; üç eksenli ivmeölçer ve barometreyle binaların sarsıntıdaki tepkisini ölçecek bir saha test alanı; baz istasyonlarıyla yoğunluk modellemesi; insansız hava araçlarıyla afet sonrası nüfus dağılımının tespiti; bulanık mantık araç kutuları; Spark ile nüfus yoğunluğu kümeleme analizi; düşük güçle uzun mesafe iletişim ve uydu haberleşme modülüyle bir acil iletişim modeli.

Beklenen çıktılar akademik (SCI kapsamındaki dergilerde makaleler, lisansüstü öğrencilerin bu konuda çalışmalarının desteklenmesi), toplumsal, ekonomik ve teknolojiktir. Paydaşlar olarak akademisyenler, IoT ve algoritma uzmanları, araştırma kurumları, afet yönetimi personeli, girişimler, yatırımcılar, üniversiteler ve Ar-Ge merkezleri sayılır.

## 5. İkinci sunuma geri bildirim ve genel sunum ilkeleri

### 5.1 Sayısal hedeflerin gerekçelendirilmesi

Pilot saha çalışması slaytı anlatılırken hoca, metriklerin (veri doğruluğu ≥ %90, tepki süresi < 10 s, 72 saat) nasıl belirlendiğini sorar. Öğrenci bu metriklerin performans analizi ve çalışmanın yaygınlaşabilmesi için önemli olduğunu söyler. Hoca soruyu daraltır: neden bu değerler, neden örneğin 10 saniyenin altı, neye göre? Öğrenci 10 saniyenin afet yönetiminde kritik bir süre olduğunu, üzerinin çok fazla olacağını söyler. Hoca "kim belirlemiş?" diye sorunca öğrenci bunun kendi araştırmalarında edindikleri bir bilgi olduğunu belirtir. Hoca bunun söylenmesi, yani bu tür konularda literatüre atıf yapılması gerektiğini vurgular.

> **Hocanın vurgusu:** Öneride verilen her sayısal hedef ya da eşik için "neden bu değer?" sorusunun cevabı hazır olmalı; değer bir kaynaktan geliyorsa o kaynağa atıf yapılmalıdır.

### 5.2 Slayt yoğunluğu ve üretken yapay zekâ

İkinci sunumun sonunda hoca aynı ilkeleri tekrarlar: slaytlar çok fazla metin içermemeli, metinler çok küçük olmamalıdır. Slaytlarda üretken bir yapay zekâ aracının kullanıldığının çok belli olduğunu söyler. Bu tür araçlar kullanıldığında içeriğin sadeleştirilmesi, oraya yazılan her şeyin anlaşılarak konması gerekir. Hoca fikri ve sunumu genel olarak beğendiğini de belirtir.

### 5.3 Süre ve prova

Hoca, iki sunumun da öngörülen süreyi aştığını, sorular ve geçişlerle birlikte sürenin hızla dolduğunu hatırlatır. Bu yüzden sunuma hazırlanırken süre tutarak alıştırma yapılması, konuşma hızının verilen süreye (ör. 20 dakika) göre ayarlanması gerektiğini söyler.

> **Hocanın vurgusu:** Pratik yapmak önemlidir: süre tutarak prova edin ve konuşma hızınızı sunum süresine göre ayarlayın.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:41:00): Slaytlarınızda CNN, RNN gibi birçok yöntem sayılıyor. Bu yöntemlerin hepsini uyguladınız mı?

> **Cevap (derste verilen yönlendirme):** Grup bazılarını denediğini söyler; altyazıda cevabın ayrıntısı anlaşılmıyor. Hocanın asıl noktası şudur: bir proje önerisinde yöntemler "uyguladık" diye değil "uygulamayı planlıyoruz" diye anlatılır. Literatürde benzer problemler için hangi yöntemlerin kullanıldığı gösterilir ve seçilen yöntem buna dayandırılır. Ön deneme yapıldıysa küçük veri üzerinde bir pilot çalışma olarak sunulur ve asıl çalışmadaki yöntem seçiminin gerekçesi olarak kullanılır.

<!-- BELİRSİZ: Öğrencinin bu soruya cevabı altyazıda bozuk (00:41:25–00:41:36). -->

**Soru 2** (derste sözlü, 01:00:35): Pilot saha çalışmasındaki metrikleri (veri doğruluğu ≥ %90, tepki süresi < 10 saniye, 72 saat kesintisiz çalışma) nasıl belirlediniz? Neden örneğin 10 saniyenin altı? Bu değeri kim belirlemiş?

> **Cevap (derste verilen):** Öğrenci, 10 saniyenin afet yönetiminde kritik bir süre olduğunu ve değerin kendi araştırmalarından geldiğini söyler. Hoca, bu durumda değerin kaynağının açıkça belirtilmesi, yani literatüre atıf yapılması gerektiğini söyler. Gerekçesi ve kaynağı gösterilmeyen bir eşik değerlendirici için keyfi görünür.

## Dersin Toparlaması

Bu derste iki araştırma projesi önerisi sunuldu: TF-IDF ve Harmony Search tabanlı özellik seçimiyle İngilizce tweet'lerde ironi tespiti ve IoT sensörleri, GSM/Wi-Fi tabanlı yoğunluk tahmini ve bulanık mantık karar desteğiyle afet sonrası yönetim sistemi. Her iki öneri de TÜBİTAK 1001 yapısını izleyerek problem, literatür, amaç, yöntem, iş paketleri, iş-zaman çizelgesi, risk yönetimi ve beklenen etkiler bölümlerini içeriyordu.

Hocanın geri bildirimlerinden çıkan ders şudur: bir proje önerisi bitmiş bir çalışmanın raporu değil, gerekçeli bir plandır. Literatürde ne yapıldığı ve neyin eksik kaldığı gösterilir, yöntem bu eksikliği giderecek şekilde literatüre ya da küçük bir pilot çalışmaya dayanarak seçilir, sayısal hedefler kaynakla gerekçelendirilir ve anlatım gelecek zaman kipinde yapılır. Sunuşta ise az metinli, okunur ve kendi başına anlaşılır slaytlar, slaytı okumadan yapılan anlatım ve süre tutularak yapılan prova önemlidir. Bu ilkeler, önceki derste anlatılan sunum teknikleriyle ve proje önerisinin bölümleriyle doğrudan bağlantılıdır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
