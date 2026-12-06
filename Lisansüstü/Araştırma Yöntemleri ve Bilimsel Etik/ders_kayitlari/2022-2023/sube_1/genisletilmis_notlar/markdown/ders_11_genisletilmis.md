# Ders 11 Genişletilmiş Notu: Öğrenci Proje Önerisi Sunumları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin biçimi
- 2. Sunum 1: Türkçe sosyal medya gönderilerinden depresyon tespiti
- 3. Sunum 2: 112 acil çağrılarının otomatik yönlendirilmesi
- 4. Sunum 3: Olası İstanbul depreminde afet koordinasyonu
- 5. Sunum 4: Yapay zekâ ile özel sektörde liderlik araştırmasında nedensel ilişkiler
- 6. Hocanın sunumlar üzerine genel değerlendirmesi
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin biçimi

Bu kayıt bir Zoom oturumudur. Hoca konu anlatmaz; dönem boyunca grup hâlinde hazırlanan araştırma projesi önerilerinin sunumları yapılır. Gruplar ekranlarını paylaşarak slaytlarını sunar; sunanların kamera görüntüsü ekranın sağ üst köşesinde görünür (ekrandan, 00:05:00). Bu derste dört grup sunum yapar. Her sunumdan sonra soru alınır, dersin sonunda hoca sunumlar hakkında genel bir değerlendirme yapar.

Sunumlar, önceki derslerde ele alınan TÜBİTAK tipi proje önerisi formunun bölümlerini izler: konunun önemi ve özgün değeri, literatür özeti, yöntem, proje yönetimi (iş paketleri, iş-zaman çizelgesi, risk yönetimi, araştırma olanakları), yaygın etki ve bütçe. Bu not her sunumu sunuluş sırasıyla verir; böylece bu bölümlerin farklı projelerde nasıl doldurulduğu görülebilir.

## 2. Sunum 1: Türkçe sosyal medya gönderilerinden depresyon tespiti

Projenin başlığı "Sosyal medyada Türkçe gönderilerden depresyon tespiti ve takip edilen profillerin depresiflik etkisinin makine öğrenmesi yöntemleriyle analizi"dir.

### 2.1 Konunun önemi

Grup önce depresyonu tanıtır. Slayttaki tanım şöyledir (ekrandan, 00:05:00): "Depresyon bireylerin nasıl hissettiğini, nasıl düşündüğünü ve nasıl davrandığını olumsuz etkileyen yaygın ve ciddi ancak tedavi edilebilen tıbbi bir hastalıktır." Slaytta şu maddeler yer alır:

- Kendine zarar verme eğilimi
- Erken teşhis ile daha az zarar görme
- Sözlü ve yazılı ifadeler ile depresyon tespiti
- DSÖ'ne göre dünyanın %3,8'i

Sunan öğrenci %3,8'i "her bin kişiden 38 kişi" diye açıklar. Hastalığın ciddiyeti kendine zarar verme ve intihara kadar varabilen sonuçlarından anlaşılır; ama erken teşhis edilirse kişi daha az zararla iyileşebilir.

Klinikte depresyon, psikolog ya da psikiyatristin uyguladığı bir ölçekle tespit edilir: ölçekteki her sorunun cevabının bir puanı vardır, puanlar toplanır ve toplamın ölçekteki yerine göre depresyonun şiddeti belirlenir, tedavi de buna göre önerilir. Literatürde buna ek olarak yazılı ifadeler, kaydedilen konuşmalar ve EEG sinyalleri de kullanılmıştır. Bilgisayar biliminde ise doğal dil işleme yöntemleriyle sosyal medya gönderilerinden depresyon tespit edilebildiği gösterilmiştir. Grubun gerekçesi şudur: depresyondaki kişiler profesyonel yardım istemeyebilir, ama sosyal medyaya gönderi atma davranışları değişmez; bu da sosyal medyayı tespit için avantajlı bir kaynak yapar.

### 2.2 Özgün değer ve literatür

Grup iki özgün değer öne sürer. Birincisi dildir: incelenen bir derleme çalışmasında değerlendirilen 97 çalışmanın büyük çoğunluğu İngilizce gönderiler üzerinedir; diğer diller arasında en çok Çince (7 çalışma) vardır, diğer dillerden birer çalışma bulunur ve Türkçe sosyal medya gönderileriyle yapılmış bir çalışma yoktur. İkincisi "depresyon bulaşıcıdır" fikridir. Literatürde lise öğrencileriyle yapılmış bir çalışmada depresif ve depresif olmayan öğrenciler aynı sınıfa konmuş, depresif olmayan öğrencilerin zamanla depresif davranışlar göstermeye başladığı görülmüştür. Grup bu etkinin sosyal medyada, takip edilen hesaplar üzerinden de görülüp görülmediğini araştırmak ister.

Literatürden aldıkları yöntem bulguları slaytta şöyle özetlenir (ekrandan, 00:10:00):

- BERT, NLP çalışmalarında başarılı [4,5]
- BERT, bağlam ve sırayı korur.
- BERTurk, medikal metinlerin sınıflandırılmasında %93 F-score [16]
- Depresyon tespitinde derin öğrenme metotları daha başarılı [2, 9]

Ön işleme konusunda literatürden noktalama işaretlerinin temizlenmesi, metnin küçük harfe çevrilmesi gibi adımlar alınır. Depresyon tespiti ve duygu analizi çalışmalarında emojilerin kullanılmasının başarıyı artırdığı görülmüştür; grup da emojileri kullanacaktır.

### 2.3 BERT ve BERTurk

BERT, 2018'de Google'ın duyurduğu bir derin öğrenme modelidir. Cümleyi iki yönden ele alır; bu sayede bağlamı korur ve örneğin cümledeki ilk kelime ile son kelime arasındaki bağlantıyı da yakalar. BERT önce büyük derlemlerle önceden eğitilir (pre-training); sonra nispeten küçük verilerle farklı problemlere uyarlanır. Bu uyarlamaya ince ayar (fine-tuning) denir. Grup, BERT'in ilk makalesindeki önceden eğitim ve ince ayar şemasını slaytta gösterir. Türkçe metin kullanacakları için BERT'in Türkçe sürümü olan BERTurk'ü seçerler. Sunuma göre BERTurk'ün eğitildiği derlem yaklaşık 35 GB büyüklüğündedir ve 4,5 milyara yakın token içerir.

> **Ek bilgi (derste anlatılmadı):** BERT'in "iki yönlü" olması, her kelimenin temsilinin hem solundaki hem sağındaki kelimelere bakılarak hesaplanması demektir. Model önceden eğitimde cümledeki bazı kelimeleri gizleyip onları tahmin etmeyi öğrenir (maskeli dil modeli). İnce ayarda modelin üstüne göreve özgü küçük bir katman (örneğin sınıflandırıcı) eklenir ve bütün ağ yeni veriyle kısa süre eğitilir.

### 2.4 Veri toplama ve etiketleme

Türkçe sosyal medya gönderilerinden depresyon tespiti için hazır bir veri seti olmadığından grup veriyi kendisi toplayacaktır. Platform Twitter'dır, dolayısıyla Twitter API kullanılacaktır. Grup, API ücretlerinin yakın zamanda arttığını, ancak akademik kullanımın hâlâ ücretsiz olduğunu belirtir.

Toplanan tweetlerin "depresif / depresif değil" diye etiketlenmesi gerekir. Eskiden etiketleme elle ya da başkalarına elle yaptırılarak yapılırdı. Grup, 2023'te yapılmış bir çalışmaya göre ChatGPT ile yapılan etiketlemenin Amazon Mechanical Turk'te (arka planda insanların etiketlediği bir platform) yapılan etiketlemeden daha doğru olduğunu aktarır. Doğruluk eşit olsa bile ChatGPT yaklaşık 20 kat daha ucuz olduğu için ekonomik açıdan mantıklıdır.

### 2.5 Ön işleme

Toplanan veri literatürdeki ön işleme adımlarından geçirilir:

- Noktalama işaretlerinin temizlenmesi.
- Küçük harfe çevirme. Grup, BERT modellerinin büyük-küçük harfe duyarlı sürümleriyle de çalışılabileceğini, ama bu zorluğu ortadan kaldırmak için küçük harfe çevirmeyi tercih ettiklerini söyler.
- Emojilerin bir sözlük yardımıyla kelimeye dönüştürülmesi. Örneğin gülen yüz emojisi "mutlu" kelimesine çevrilir; böylece emojinin taşıdığı duygu metne bir kelime olarak girer.

### 2.6 Model mimarisi

Grubun temel hedefi, bir kişinin depresif olup olmadığını ve kişinin takip ettiği hesapların depresifliğinin kişinin depresifliğine etkisini anlamaktır. Bunun için iki sınıflandırıcı planlanır. Asıl amaç profili sınıflandırmaktır; ama profil sınıflandırılırken kullanıcıların tweetleri de değerlendirildiği için bir de tweet seviyesi sınıflandırıcı gerekir. Mimari şeması (ekrandan, 00:15:00) şöyledir:

```text
1) Tweet Seviyesi Sınıflandırıcı
   Takip edilen her bir kişinin tweetleri
     --(BERT model)--> Öznitelikler: tweet embeddingleri
     --> Tweet Depresyon Sınıflandırıcı
     --> Çıktı: Tweet depresif / depresif değil
     (sınıflandırıcının çıktısı 2. bloktaki son iki özniteliği besler)

2) Profil Seviyesi Sınıflandırıcı (öznitelikler)
   - Attığı tweet sayısı
   - Takip ettiği kişi sayısı
   - Takipçi sayısı
   - Kendi tweetlerindeki depresif tweet sayısı
   - Kendi tweetlerinin depresiflik oranı
   - Kendi tweetlerinin embeddingleri
   - Takip ettiği kişilerin depresiflik oranı
   - Takip ettiği depresif kişi sayısı
     --> Profil Depresyon Sınıflandırıcı
     --> Çıktı: Kişi depresif / depresif değil
```

Tweet seviyesinde tweetler BERT ile gömmelere (embedding) çevrilir, bu gömmeler öznitelik olarak sınıflandırıcıya verilir. Profil seviyesindeki özniteliklerden tweet sayısı, takip edilen kişi sayısı ve takipçi sayısı literatürdeki başka çalışmalarda da kullanılmıştır; kendi tweetlerinin gömmeleri de literatürde vardır. Kendi tweetlerinin depresiflik oranı ve depresif tweet sayısı, tweet seviyesi sınıflandırıcının çıktısından hesaplanır; bunlar da literatürde geçer. En alttaki iki öznitelik, yani takip edilen kişilerin depresiflik oranı ve takip edilen depresif kişi sayısı, grubun özgün katkısıdır.

Sınıflandırıcı olarak çok katmanlı algılayıcı (multilayer perceptron, MLP) kullanılacaktır; problem iki sınıflıdır. Tweet seviyesinde BERTurk'ün verdiği öznitelikler MLP ile sınıflandırılır. Profil seviyesinde ise BERTurk öznitelikleriyle birlikte profil öznitelikleri de eklenerek yeniden sınıflandırma yapılır.

Araştırma sorusu bu iki düzenin karşılaştırılmasıyla sınanacaktır. Yalnız BERTurk öznitelikleriyle elde edilen sınıflandırma sonucu, takip edilen profillere ait öznitelikler eklendiğinde elde edilen sonuçla kıyaslanır. Başarı artarsa "takip edilen kişilerin depresif olması kişinin depresif olmasını etkiler" yorumu yapılacak, böyle bir etki bulunmazsa "etkilememiştir" denecektir.

### 2.7 Değerlendirme, iş takvimi ve riskler

Değerlendirmede sınıflandırmada sık kullanılan metrikler kullanılacaktır: doğruluk (accuracy), kesinlik (precision), duyarlılık (recall) ve F1 skoru. Grup, taradığı makalelerde beş farklı algoritmanın başarısının bu şekilde raporlandığını, kendi sonuçlarını da benzer biçimde değerlendireceklerini söyler.

İş takvimi 9 aylıktır ve beş iş paketinden oluşur (ekrandan, 00:20:00):

| İP No | İş paketi adı | Projenin başarısındaki önemi | Aylar |
|---|---|---|---|
| 1 | Sosyal medya üzerinden veri toplanması | %10 | 1, 2, 3 |
| 2 | Verilerin ön işlemesi | %20 | 3, 4, 5 |
| 3 | Tweet seviyesinde sınıflandırma modeli eğitimi | %30 | 4, 5, 6, 7 |
| 4 | Profil seviyesinde sınıflandırma modeli eğitimi | %30 | 5, 6, 7, 8 |
| 5 | Bir web servisi geliştirilmesi | %10 | 9 |

Paketler birbiriyle örtüşür; örneğin veri toplamanın son ayında ön işleme başlar. Başarıdaki paylar toplamı %100'dür (10 + 20 + 30 + 30 + 10).

Risk planında şu riskler ve tedbirler sayılır:

- Toplanan veride etiketlerin dağılımı dengeli değilse: dengeli bir dağılım elde edilene kadar yeni veri toplanır ya da mevcut veriden dengeli bir seçim yapılır. <!-- BELİRSİZ: altyazı bu maddede bozuk; ikinci seçenek tahminen "mevcut veri setinden seçim" -->
- ChatGPT ile etiketleme düzgün olmazsa: etiketleme Amazon Mechanical Turk ile yapılır.
- Ön işleme sonucunda oluşan özniteliklerin başarıyı düşürmesi durumunda: farklı ön işleme yöntemleri denenir.
- Gömmelerin başarıyı düşürmesi durumunda: fastText ya da word2vec (CBOW) gibi farklı gömme modelleri denenir.
- MLP sınıflandırıcının başarısı düşük olursa: başka bir sınıflandırıcı kullanılır.

Beklenen çıktılar uluslararası bir dergi makalesi, ulusal bir konferans sunumu, bir yüksek lisans tezi ve bir web servis uygulamasıdır.

## 3. Sunum 2: 112 acil çağrılarının otomatik yönlendirilmesi

### 3.1 112'nin tarihçesi ve işleyişi

İkinci grup, 112 Acil Çağrı Merkezine gelen aramaların otomatik olarak yönlendirilmesi üzerine bir proje sunar. 112, Avrupa Birliği'nde 1991'de bütün acil servislere tek numaradan ulaşılabilmesi için belirlenmiş ortak numaradır. Sunuma göre Türkiye'de tek numaraya geçiş 2005'te Antalya'daki bir pilot projeyle başlamış, 2021'de bütün acil çağrıların 112 üzerinden alınması tamamlanmıştır. Bugün polis, itfaiye, ambulans, jandarma, sahil güvenlik, orman yangını ve afet kurtarma gibi hizmetlere 112 üzerinden ulaşılır.

Sunumun özet slaytı problemi üç adımda kurar (ekrandan, 00:30:00):

- **Sorun:** Acil yardım servisinde gerekli operatörlere yönlendirme işleminin insan yordamı ile yapılması ve bundan kaynaklı sorunlar.
- **Soruna yaklaşım prensipleri:** Kazazede faydası gözetimi; istihdam maliyeti.
- **Çözüm:** Süreç otonom çalışabilir mi?

Grup sorunu önce insan odaklı düşünür: 112'yi arayan kişi o anda heyecanlıdır, konuşma güçlüğü yaşayabilir ve doğru iletişim kuramayabilir; bu yüzden ilk ilke kazazedenin faydasıdır. Öte yandan çağrı merkezinde ne kadar çok personel olursa o kadar çok çağrıya hizmet verilir, ama bu da istihdam maliyeti doğurur.

"112'yi aradığımda ne oluyor?" slaytı süreci üç aşamada gösterir (ekrandan, 00:35:00): (1) çağrı alma, (2) çağrı yönlendirme, (3) sevk ve yönlendirme. Arayan kişiyi önce bir ön çağrı operatörü karşılar. Bu operatör çağrının gerçek olup olmadığını ve ne tür bir yardıma ihtiyaç olduğunu anlamaya çalışır; çağrıyı ilgili birimin (polis, sağlık, itfaiye, jandarma gibi) operatörüne aktarır. Örneğin havale geçiren biri için yapılan çağrı önce ön operatöre, oradan sağlık operatörüne gider. Arka taraftaki operatör daha bilgilidir; kişinin yerini ve durumunu öğrenir, en yakın sağlık kuruluşuyla iletişime geçer ve gerekiyorsa polisi ve itfaiyeyi de koordine eder. Bu yapıda arayan kişi derdini önce ön operatöre, sonra arka operatöre anlatmak zorunda kalır; konuşulanlar tekrar edilir ve zaman kaybedilir. Grubun fikri, ön çağrı operatörünün işini makine öğrenmesi ve NLP teknikleriyle otomatikleştirmektir.

### 3.2 Asılsız çağrıların büyüklüğü

Sunuma göre Türkiye'de ön çağrı operatörüne gelen çağrıların %70-90'ı asılsızdır ya da yanlış aramalardır. Paylaşılan bir istatistiğe göre sekiz ayda gelen yaklaşık 5 milyon çağrıdan yalnız 550 bini gerçektir:

$$\frac{550\,000}{5\,000\,000} = 0{,}11 \Rightarrow \text{yaklaşık } \%11$$

Grup bunu "neredeyse yüzde on" diye özetler. Bu oran, ön çağrı katmanında çok sayıda personel gerektirir; sunuma göre yalnız İstanbul'da yaklaşık 1500 çağrı merkezi personeli vardır.

> **Ders sonrası not:** İkinci konuşmacı aynı istatistiği "5 milyon çağrıdan 450 bin küsuru asılsız" diye aktarır. Bu, ilk konuşmacının verdiği rakamla çelişir; 550 bin gerçek çağrı varsa asılsız çağrılar yaklaşık 4,45 milyondur. Büyük olasılıkla konuşmacı "4 milyon 450 bin" demek istemiştir.

İkinci konuşmacı karşılaştırma için bir Almanya araştırmasını aktarır: orada asılsız çağrı oranı %3-4 arasındadır ve böyle bir ön yönlendirme katmanı yoktur; arayan doğrudan asıl operatöre bağlanır. Türkiye'de oran çok yüksek olduğu için ön katman gereklidir. Grubun önerisi, bankalarda ve fatura ödeme servislerinde kullanılan sesli asistanlara benzer bir sistemi ön tarafa koymaktır. Bu sistem çok kısa süren aramaları ve anlamsız konuşmaları (telefonun çalışıp çalışmadığını test etmek için yapılan aramalar, cepte yanlışlıkla yapılan aramalar gibi) kimseye yönlendirmeden ayıklayacaktır. Böylece daha az insan gücüyle daha etkin bir hizmet verilebilir; nüfus arttıkça operatör sayısını artırmak yerine daha etkili bir çözüm sağlanmış olur.

### 3.3 Önerilen sistemin işlevleri

"112 Çağrılarında Doğal Dil İşleme Entegrasyonu" slaytı sistemin üç işlevini gösterir: asılsız çağrı tespiti, çoklu dil desteği ve afet tespiti (ekrandan, 00:45:00). Slayttaki açıklamaya göre bu süreçlerin doğru işlemesi ve entegrasyonu, acil yardım çağrılarının daha etkin ve hızlı yönetilmesini sağlayarak gerçek acil durumlara müdahale kapasitesini artırır.

Afet tespiti fikri son depremden sonra ortaya çıkmıştır. Büyük olaylarda 112'nin müdahalesi, olay yerine ilk giden ekibin ön rapor çıkarmasını bekler: olay nedir, kaç kişi etkilenmiştir? Bu da gecikmeye yol açar. Grup, deprem ya da terör saldırısı gibi küçük bir alanda kısa sürede çok kişiyi etkileyen olaylarda çok sayıda arama geleceğini, çağrıların konusuna ve adresine göre etiketlenip incelenmesiyle olayın büyüklüğünün, nasıl bir ön ekip gönderilmesi ve kaç hastaneye haber verilmesi gerektiğinin yalnız aramalardan kestirilebileceğini öne sürer.

### 3.4 Yöntem

**Çoklu dil.** 112'yi Türkiye'de yaşayan yabancılar da aradığı için sistemin birden fazla dili desteklemesi gerekir. Grup bu nedenle çok dilli modelleri seçer ve bunlara Türkçe için ince ayar yapmayı planlar.

**Veri.** Projenin birden fazla görevi olduğu için aynı veriler birden fazla görevde kullanılacaktır. Örneğin konuşmayı metne çevirme görevi için verinin illa acil çağrı kaydı olması gerekmez; transkripti olan herhangi bir ses verisi bu görevi çözmeye yeter. Konu sınıflandırma için var olan bir konu sınıflandırma modeline grubun konuları üzerinde ince ayar yapılacaktır. Adres tespiti için bir adlandırılmış varlık tanıma (NER) modeli kullanılacak; bu model yalnız adreslerin etiketlendiği bir veriyle eğitilecektir.

**Ses ön işleme.** Grup transkripti değil sesi ön işlemeye odaklanır, çünkü acil durumda arka plan gürültüsü çok değişkendir: trafik kazasında araçların sesi, bağırışlar gibi. Ses verisi normalize edilecek ve gürültüsü azaltılacaktır. Gürültü azaltma için 2012 tarihli bir makaleye dayanan, spektral çıkarma tabanlı bir Kalman filtresi uygulanacaktır. Bu yöntemde sinyalin spektral bileşenlerini ortaya çıkarmak için bir filtreleme yapılır; filtrede kullanılacak katsayılar, spektral çıkarma yöntemiyle iyileştirilmiş sinyal kullanılarak belirlenir. Önce örnekleme frekansı belirlenir, sonra hızlı Fourier dönüşümü (FFT) ile frekans bileşenleri elde edilir ve sinyalin frekans spektrumu gürültünün spektrumundan ayrılır. <!-- BELİRSİZ: altyazı bu bölümde çok bozuk; spektrumun neye ayrıldığı ve sonraki adım net değil -->

> **Ek bilgi (derste anlatılmadı):** Spektral çıkarma, gürültünün genlik spektrumunu (örneğin konuşma olmayan bölümlerden) kestirip bunu gürültülü sinyalin spektrumundan çıkararak temiz sinyale yaklaşmaya dayanan klasik bir gürültü azaltma yöntemidir. Kalman filtresi ise ölçümlerdeki gürültüyü, sinyalin bir durum modeline göre adım adım tahmin edip düzelterek azaltan özyinelemeli bir kestiricidir. İkisinin birleştirildiği yöntemlerde spektral çıkarmanın çıktısı Kalman filtresinin parametrelerini kestirmek için kullanılır.

**Konuşmadan metne.** Transkript için Facebook'un geliştirdiği çok dilli bir konuşmadan metne (speech-to-text) modeli kullanılacak ve Türkçe için ince ayar yapılacaktır. <!-- BELİRSİZ: modelin adı altyazıda net değil -->

**Sahte çağrı filtresi.** Slaytta iki ölçüt vardır: çok kısa süreli aramalar ve anlamsız konuşmalar (ekrandan, 00:40:00). Gürültü temizliği ve filtrelemeden sonra transkript oluşturulamayan çağrı anlamlandırılamayan bir çağrıdır ve sahte olarak etiketlenir. Ancak grup bu çağrıyı tamamen düşürmek yerine bir ön operatöre aktarmanın daha doğru olacağını düşünür.

**Çağrı analizi.** Slayt üç adım sayar: konu tespiti, adres tespiti ve büyük ölçekli olay tespiti; yanında İstanbul haritası üzerinde renkli noktalarla gösterilmiş çağrı konumları vardır (ekrandan, 00:50:00). Büyük ölçekli olay tespiti için çağrılar konu ve adrese göre gruplanır ve her olay türü için bir adım büyüklüğü belirlenir:

- **Deprem:** Etki alanı büyük olduğu için ölçek ilçedir. Bir ilçeden deprem konulu çağrı gelir ve komşu ilçelerden de deprem çağrıları gelirse bu ilçeler birbirine bağlanarak olayın etki alanı büyütülür.
- **Silahlı saldırı:** Ölçek mahalleye düşürülür. Bir mahalleden ve hemen komşu mahalleden silahlı saldırı çağrısı gelirse olayın kapsamı genişletilir. Farklı ilçelerdeki mahallelerden gelen aynı konulu çağrılar birbirine bağlanmaz.

Bu şekilde çağrıların sayısı ve konumlarından olayın boyutu kestirilecektir.

## 4. Sunum 3: Olası İstanbul depreminde afet koordinasyonu

### 4.1 Amaç ve özgün değer

Üçüncü grubun konusu olası bir İstanbul depreminde afet koordinasyonudur. Grup konuyu Şubat ayında yaşanan depremin ardından seçmiştir. Proje, dünyadaki geçmiş deprem verilerini makine öğrenmesi yöntemleriyle kullanarak depremi "tehlikeli" ya da "tehlikesiz" diye sınıflandıran bir model kurmayı, bu modelle İstanbul'da depreme karşı risk taşıyan bölgeleri sınıflandırmayı hedefler. Elde edilen çıktıların ilgili kurumların koordinasyon çalışmalarına ön hazırlık olması ve sınırlı kaynakların en verimli şekilde kullanılması amaçlanır.

Özgün değer slaytındaki ifade şöyledir (ekrandan, 00:55:00): "Proje, derin öğrenme ve makine öğrenmesi teknikleri ile tahminleme modeli geliştirmeyi ve acil durum müdahale ekipleri arasındaki koordinasyonu sağlayacaktır." Grup İstanbul'u seçme nedenini, kentin Türkiye'nin en önemli ekonomik, ticari ve kültürel merkezi olması ve orada olacak bir depremin yalnız çevre illeri değil bütün ülkeyi etkileyecek olmasıyla açıklar. Projenin dayandığı araştırma sorusu şudur: makine öğrenmesi teknikleriyle mevcut verilerden deprem tahmin edilebilir mi; olası bir afette hasar nasıl en aza indirilir ve koordinasyon nasıl en üst düzeye çıkarılır?

### 4.2 Veri ve yöntem

Grup, akademik kaynakların ve kurum raporlarının yanında açık veri kaynaklarını (kurumların veri portalları ve Kaggle gibi siteler) birleştirerek projeye özgü bir veri tabanı kurmayı planlar. Dünya çapındaki veriler için ABD'de üniversitelerin bir konsorsiyum olarak kurduğu IRIS adlı kuruluşun veri seti, Kaggle'daki deprem veri setleri ve İstanbul'a özgü yerel kurum verileri kullanılacaktır.

Farklılık olarak veri tabanına jeolojik (toprak yapısı) parametreler eklenecektir. Deprem kayıtlarında depremin enlem ve boylamı bulunur. ABD Jeoloji Araştırmaları Kurumu'nun (United States Geological Survey) dünyanın her yerindeki jeolojik yapıyı etiketleyen veri seti, bu enlem-boylam üzerinden eşleştirilerek veri tabanına katılacaktır.

Literatürde deprem tahmini ya da depremin tehlikeli/tehlikesiz diye sınıflandırılması için destek vektör makineleri, evrişimsel sinir ağları ve hibrit sinir ağları kullanılmıştır. Grup, ikili bir sınıflandırma yapacağı için lojistik regresyonun uygun olduğunu düşünür. Sonuçta İstanbul'un hangi bölgelerinin daha tehlikeli olduğu ortaya konacak, çıktılar Python'ın Matplotlib ve Seaborn kütüphaneleriyle görselleştirilecek ve ilgili kurumlara bir karar destek mekanizması olarak sunulacaktır.

> **Ek bilgi (derste anlatılmadı):** Lojistik regresyon, öznitelikleri doğrusal olarak birleştirip sonucu sigmoid fonksiyonundan geçirerek bir örneğin pozitif sınıfa ait olma olasılığını veren ikili sınıflandırma modelidir. Olasılık bir eşik değerin (genelde 0,5) üstündeyse örnek pozitif sınıfa atanır.

### 4.3 Proje yönetimi

Proje yönetimi slaytı dört başlık gösterir: iş zaman çizelgesi, iş paketleri, risk yönetim planı ve araştırma olanakları (ekrandan, 01:00:00). Proje 7 iş paketinden oluşur ve toplam süresi 18 aydır. İlk paket, yaklaşık 3 ay sürecek olan veri tabanının oluşturulmasıdır. Sonraki paketler sırasıyla lojistik regresyon modelinin oluşturulması ve ayarlanması, İstanbul'un tehlikeli deprem alanlarının belirlenmesi, proje çıktılarının ilgili kurumlara sunulması, deprem koordinasyon planının oluşturulması, pilot çalışmalar ve koordinasyon planının bütünüyle hayata geçirilip projenin kapanmasıdır.

Risk yönetiminde üç risk tanımlanır:

- **Proje süresinin uzaması ve kaynak yetersizliği:** İstanbul'un en riskli bölgesinin analizi yapılır ve çözüm önce en riskli bölgeler için getirilir.
- **Model performansının düşük olması:** Parametre ayarlarıyla oynanır, alternatif algoritmalarla farklı modeller geliştirilir.
- **Mevsim farklılığından doğan sorunlar:** Mevsim bir parametre olarak eklenir ve gerekirse farklı parametrelerle ayrı bir model üretilir.

Araştırma olanakları olarak açık veri kaynakları ve İstanbul'a özgü bir deprem çalışması sayılır. <!-- BELİRSİZ: altyazıda adı geçen 2019 tarihli İstanbul deprem çalışmasının tam adı anlaşılmıyor -->

### 4.4 Yaygın etki

Proje 18 ayda tamamlanacak; çıktı olarak iki uluslararası konferans bildirisi ve uluslararası hakemli dergilerde iki makale planlanır. Araştırmacı yetiştirme açısından iki yüksek lisans ve bir doktora öğrencisine burs verilmesi öngörülür. Ekonomik ve sosyal etki olarak afet sonrası hızlı müdahalenin kentin daha hızlı toparlanmasını sağlayacağı söylenir. Toplumsal ve ulusal güvenlik etkisi olarak hasarın hızlı tespiti, acil durum planları ve gıda, su gibi temel ihtiyaçların lojistiğinin önceden planlanması; ayrıca deprem sonrası enerji kullanımının optimizasyonu ve geçmiş verilerden ekonomik eğilimlerin tahmin edilerek politika yapıcılara destek verilmesi sayılır.

## 5. Sunum 4: Yapay zekâ ile özel sektörde liderlik araştırmasında nedensel ilişkiler

### 5.1 Konunun önemi ve özgün değeri

Dördüncü grubun projesi "Yapay zekâ ile özel sektörde liderlik araştırmasında nedensel ilişkileri belirleme"dir. Sunum içindekiler slaytıyla başlar: özgün değer (konunun önemi, amaç ve hedefler), yöntem, proje yönetimi, yaygın etki, bütçe ve gerekçesi.

Grup, 2020'den beri yapılan araştırmaların yapay zekâ algoritmalarının sağlık, enerji, tarım ve finans gibi birçok sektörde verimlilik artışına yol açabildiğini gösterdiğini aktarır. Özel sektörde liderlik davranışlarının analizi, şirketlerin hangi yönetici özelliklerinin daha başarılı sonuç verdiğini ve çalışan motivasyonunu artırdığını anlamasına yarar. Liderlerin davranışlarından veri toplanıp analiz edilerek liderlere geri bildirim verilebilir ve güçlü ve zayıf yönleri belirlenebilir.

Özgün değer slaytındaki maddeler şunlardır (ekrandan, 01:10:00):

- Özel sektörde liderlik araştırması üzerinde nedensellik ilişkileri için uygulanarak yapay zekâ yöntemiyle **ilk kez** incelenecektir.
- Literatürde geçen yapay zekâ **yöntemlerinden** makine öğrenimi ve doğal dil işleme kullanılacaktır. Bu algoritmalar R veya Python gibi farklı yazılım dilleri üzerinden uygulanarak geleceğe yönelik tahmin modelleri analiz edilecektir. Bu proje, özel sektördeki bir örgüt içerisindeki çalışan-yönetici arasındaki ilişkiyi iyileştirme gibi birçok çözüm bekleyen konuya **yeni bir yaklaşım** kazandıracaktır.
- Özel sektör seçilmesinin nedeni ise özel sektördeki lider davranışlarının yapılacak olan çalışma için daha belirleyici ve açıklanabilirliği yüksek olduğu düşüncesidir.
- Doğal dil işleme ve makine öğrenimi sonuçları incelenerek çalışanlar için **sistematik** bir model oluşturulacaktır.

Grubun hipotezi, yapay zekâ ile özel sektörde liderlik araştırmasındaki nedensel ilişkilerin belirlenebileceğidir. Hedefler sırasıyla örneklem grubundan veri toplanması, algoritma seçimi ve veriye uygulanması, hipotezin algoritmanın tahmin sonuçlarına göre analiz edilmesidir.

### 5.2 Yöntem

Yöntem beş adımdan oluşur:

1. **Veri toplama:** Veri toplama aracı olarak anket kullanılacaktır.
2. **Yazılım:** R ve Python kullanılacak; Python için PyCharm geliştirme ortamı tercih edilir.
3. **NLP:** Ankette açık uçlu sorular olacağından cevapların sınıflandırılması için NLP kullanılacaktır. Grup bunun için BERT tabanlı bir dil modelini kullanacaktır. <!-- BELİRSİZ: altyazıda model adı "Berk Dil modeli" diye bozuk yazılmış; büyük olasılıkla BERT kastediliyor -->
4. **Algoritma:** Literatürde en çok kullanılan yöntemlerden biri olduğu için denetimli bir makine öğrenmesi modeli olan Random Forest seçilmiştir. Eğitim veri seti ve seçilen özniteliklere göre model ağaçlarının düğümlerini oluşturur.
5. **Sonuçların yorumlanması:** Analiz sonucunda örgüt içi refah ve çalışan-yönetici ilişkileri hakkında yorum çıkarılacaktır.

Değerlendirmede modelin doğruluğu için %80 alt sınır belirlenmiştir. Sonuçlar istatistik paket programı SPSS'te yorumlanacaktır. Gruplar arası karşılaştırma için tek yönlü ANOVA kullanılacak; hangi gruplar arasında anlamlı fark olduğunu bulmak için post-hoc Tukey testi uygulanacaktır. Testler %95 güven düzeyinde yapılacağından anlamlılık eşiği $\alpha = 0{,}05$'tir: $p < 0{,}05$ ise fark anlamlı kabul edilir.

> **Ek bilgi (derste anlatılmadı):** Tek yönlü ANOVA, üç ya da daha fazla grubun ortalamalarının eşit olduğu sıfır hipotezini tek bir testle sınar; anlamlı sonuç yalnız "en az bir grubun ortalaması farklı" der, hangisinin farklı olduğunu söylemez. Tukey HSD gibi post-hoc testler, ikili karşılaştırmaları çoklu karşılaştırma hatasını kontrol ederek yapar ve farkın hangi grup çiftlerinden geldiğini gösterir.

### 5.3 Proje yönetimi ve riskler

İş-zaman çizelgesi beş iş paketinden oluşur; bütün paketleri bursiyerler yürütecektir (ekrandan, 01:15:00):

| No | İş paketi | Zaman aralığı | Başarı ölçütü ve projeye katkısı |
|---|---|---|---|
| 1 | Örneklem grubunun belirlenmesi | ilk üç paket toplam 5 ay | Verilerin kaynağının bulunması projenin başlatılabilmesi için elzemdir (%20). |
| 2 | Verilerin alınması | (aynı 5 ay içinde) | İşlenebilmesi için örneklemden veriler temin edilmelidir (%15). |
| 3 | Bilgisayar programlarının kurulumu | (aynı 5 ay içinde) | Programların kurulumu makine öğrenimi uygulamasını yapabilmek için gereklidir (%15). |
| 4 | NLP ve makine öğrenimi uygulaması | 2 ay | Gerekli analizlerin yapımı için verilerin işlenmesi gerçekleştirilmiş olacaktır (%30). |
| 5 | Modelleme | 2 ay | Projenin asıl amaçlanan analizi modelleme sonrasında elde edilen sonuçlara bağlıdır (%20). |

Sunan öğrenci ilk üç paketin sürelerini sırasıyla 1, 3 ve 1 ay olarak verir; toplam süre $5 + 2 + 2 = 9$ aydır. Başarı ölçütleri toplamı $20 + 15 + 15 + 30 + 20 = 100$'dür; en büyük pay NLP ve makine öğrenimi paketindedir. Program kurulumunda R ve Python'ın lisans işlemleri tamamlanacak; dördüncü pakette önce NLP, sonra denetimli makine öğrenimi uygulanacaktır.

Risk yönetiminde beş risk ve tedbir sayılır:

- **İncelenecek örgütün yeterli büyüklükte olmaması** (algoritmaların uygulanamaması): Boyut yetersizse farklı bir örgütle devam edilir.
- **Veri tabanına eksik ya da yanlış veri girilmesi:** Gürültü giderme yöntemleri kullanılır; mümkünse yeniden veri alınır; en kötü durumda eksik değere özellik grubunun ortalaması atanır ya da bu kayıtlar silinir.
- **Sürüm uyumsuzlukları:** Program ve kütüphane kurulumlarında sürümlerin uyumu kontrol edilir.
- **Kodun çalışmaması ya da yanlış çıktı vermesi:** Kod çalışıyor görünse bile mümkünse bir uzmana inceletilir.
- **Modelin yanlış kurulması ya da yorumlanması:** Sonuçlar kontrollü biçimde incelenir, soru işaretleri uzmana danışılarak giderilir.

### 5.4 Yaygın etki ve bütçe

Yaygın etki bölümündeki çıktı tablosunda (ekrandan, 01:20:00) çıktı türü "Ekonomik/Ticari/Sosyal Çıktılar"dır. Çıktı şöyle tanımlanır: liderlik araştırması alanını yeni yönlere taşıyarak neyin, neden ve kimin farklı liderlik türlerinden yararlanacağına dair daha kapsamlı bir anlayış sağlanması amaçlanan bu projede makine öğrenmesi kullanılarak nedensel ilişkiler incelenecek, sonuçlar benzer hipoteze sahip araştırmacılarla bir çalıştayda sunulacaktır. Öngörülen zaman aralığı 12-18 aydır.

Diğer çıktı türü araştırmacı yetiştirmedir: proje sonuçları yeni projeler için ön çalışma niteliği taşır, projede yer alan bursiyer öğrenci yazım ve metodolojiye katılarak akademik deneyim kazanır. Yayma etkinliği olarak çalıştay, olası kullanıcılar olarak üniversitelerin akademik çalışanları belirtilir. Öngörülen etkiler toplumsal-kültürel etki (refah ve eğitim seviyesinin iyileşmesine katkı) ve ekonomik etkidir (şirketlerin doğru lider seçmesi ve bunun ekonomik gelişmeye katkısı); ekonomik etkinin oluşması toplumsal etkiden daha uzun sürecektir. Grup, projenin ulusal güvenlik etkisi olmadığını belirtir.

Bütçe bölümünde makine ve teçhizat giderleri için 18.100 TL, seyahat giderleri için bursiyerler başına yaklaşık 4 bin TL, bursiyer ücretleri için 78.480 TL sayılır ve toplam bütçe 100.579 TL olarak verilir. <!-- BELİRSİZ: kalemler altyazıdan tam çıkmıyor; 18.100 + 4.000 + 78.480 = 100.580 TL eder, söylenen toplam 100.579 TL; bütçe slaytı karelerde yok -->

## 6. Hocanın sunumlar üzerine genel değerlendirmesi

Hoca sunumlar boyunca ve dersin sonunda, iyi bir akademik sunumun ilkelerini hatırlatır. Bunlar önceki derslerdeki sunum teknikleri konusunun uygulamasıdır.

**Teknik hazırlık.** Bir grupta bir konuşmacının bağlantısı koptuğunda grubun diğer üyesi sunumu sürdürür; hoca, aksaklığın her zaman olabileceğini, ama olmaması için çok çalışmak gerektiğini, olduğunda da bunu dile getirip özür dilemenin doğru olduğunu söyler. Sunum saati önceden bilindiği için ekip kendi arasında önceden bağlantı kurup kamera, mikrofon ve paylaşım gibi her şeyi denemeli, olası sorunları ortadan kaldırmalıdır. Deneme hangi bilgisayarla yapıldıysa sunum da o düzenle yapılmalıdır. Hocaya göre bu tür teknik sorunlar sunum sırasında geçerli bir mazeret değildir.

**Sunanın görünür olması ve sunum dili.** Sunum süresince sunanın kamerasının açık olması gerekir. Diksiyon, konuşma, kıyafet, nereye bakıldığı, slaytın nasıl okunduğu ve nasıl anlatıldığı sunumun bir parçasıdır.

**Kendini ve ekibi tanıtmak.** Hocaya göre bu derste sunanların çoğu kendini ya da grup arkadaşlarını düzgün tanıtmamıştır. Sunuma başlayan kişi kendini ve ekibini tanıtmalıdır.

**Slayt tasarımı.** Hoca, sunum teknikleri dersinde "nasıl olmaz" örneği olarak özellikle kötü hazırlanmış bir sunum göstermiştir. O sunuma benzeyen, birbirinden alakasız slaytları görmek onu üzmektedir.

> **Hocanın vurgusu:** Süre kullanımı çok önemlidir. Sunumun süresi bellidir; dört kişilik bir ekipte her kişi yaklaşık beş dakika, üç kişilik bir ekipte yaklaşık altı-yedi dakika konuşmalıdır. Bir kişinin dokuz-on dakika, diğerinin bir dakika konuşması makul ve mantıklı değildir.

**Etkileşim.** Sunum yalnız kendi işini anlatıp çekilmek değildir. Dinleyenler başka grupların sunumlarını dinleyip yorum yapmalı ve soru sormalı; sunan grup da bu sorulara uydurma olmayan, ayakları yere basan, makul cevaplar vermelidir.

## Örnek Sorular

**Soru 1** (derste sözlü, 01:04:57): İstanbul depremi projesinde coğrafi yapıdan bir öznitelik çıkarılacağı söylendi. Bu nasıl yapılacak?

> **Cevap (derste verildi):** ABD Jeoloji Araştırmaları Kurumu'nun dünyanın her yerindeki toprak yapısını açıklayan bir veri tabanı vardır. Geçmiş deprem kayıtlarında depremin enlem ve boylamı zaten bulunur. Bu enlem-boylam değerlerine en yakın jeolojik kayıt, bir tablo arama işlemine (Excel'deki DÜŞEYARA/VLOOKUP gibi) benzer biçimde eşleştirilerek veri tabanına eklenecektir. Soruyu soran, harita görüntülerinin işlenmesiyle yapılacağını düşünmüştü; grup, jeolojik özelliklerin hem görüntü hem de sayısal veri hâlinde bulunduğunu ve sayısal veriyi kullanacaklarını belirtir.

**Soru 2** (derste sözlü, 01:23:40): Liderlik projesinde modelin çıktısı nedir? Davranışların sınıflandırılmasından mı bahsediliyor?

> **Cevap (derste verildi):** Anketlerdeki ölçekli ve açık uçlu cevaplar sınıflandırılarak iyi bir liderde bulunması beklenen özellikler elde edilecektir. Soruyu soran bunu şöyle özetler ve grup onaylar: model iyi bir liderin yetkinlik özelliklerini bulacak, en azından bunlara birer ağırlık atayacaktır.

## Dersin Toparlaması

Bu derste dört grup, dönem boyunca hazırladıkları araştırma projesi önerilerini sundu: Türkçe tweetlerden depresyon tespiti ve takip edilen hesapların etkisi, 112 acil çağrılarının NLP ile otomatik yönlendirilmesi, olası İstanbul depremi için risk sınıflandırması ve afet koordinasyonu, yapay zekâ ile liderlik araştırmasında nedensel ilişkiler. Sunumlar bir proje önerisinin bölümlerinin pratikte nasıl doldurulduğunu gösterdi: literatürdeki boşluktan özgün değerin çıkarılması (Türkçe veri eksikliği, yeni bir öznitelik), hipotezin sınanabilir bir karşılaştırmaya bağlanması (öznitelik ekleyince başarının artıp artmadığı), iş paketlerinin süre ve başarıdaki payla tanımlanması, risklerin karşısına B planı yazılması ve yaygın etkinin çıktı türlerine göre sıralanması.

Hocanın değerlendirmesi ise sunumun kendisine yönelikti: teknik hazırlığın önceden yapılması, kendini ve ekibi tanıtma, süreyi ekip içinde dengeli paylaşma, sade ve tutarlı slaytlar ve soru-cevapta gerçekçi cevaplar. Sunumlar sonraki derste devam edecektir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
