# Ders 9 Genişletilmiş Notu: Öğrenci Proje Önerisi Sunumları ve Araştırma Sorusu Geri Bildirimi

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin biçimi
- 2. Sunum 1: Büyük dil modelleri ve klinik karar verme
- 3. Sunum 2: Yapay zekâ destekli çevrim içi terapi uygulaması
- 4. Sunum 3: Derin öğrenme ile meme kanserinde erken teşhis
- 5. Sunum 4: Borsa İstanbul teknoloji şirketlerinde finansal başarı tahmini
- 6. Hocanın genel geri bildirimleri
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin biçimi

Bu kayıt bir Zoom oturumudur ve dönemin son dersidir. Derste konu anlatımı yapılmaz; dört grup dönem boyunca hazırladıkları araştırma projesi önerilerini TÜBİTAK 1001 başvurusu yapısında sunar. Slaytlar grupların ekran paylaşımından görünür; bir grubun slayt altbilgisinde "Araştırma Yöntemleri ve Bilimsel Etik | Tübitak 1001 Proje Sunumu" yazar (ekrandan, 00:55:00).

Her sunumdan sonra hoca grubun slaytlarını kısaca birlikte gözden geçirir ve biçim, araştırma sorusu ve yöntem üzerine geri bildirim verir. Sunumların hepsi bir araştırma önerisinin standart bölümlerini izler:

- Giriş, problem ve motivasyon
- Özgün değer
- Araştırma sorusu ve hipotez
- Amaç ve hedefler
- Yöntem
- İş paketleri ve iş-zaman çizelgesi
- Risk yönetimi (her risk için B planı)
- Yaygın etki: öngörülen çıktılar, çıktıların paylaşımı ve öngörülen etkiler
- Bütçe ve kaynakça

## 2. Sunum 1: Büyük dil modelleri ve klinik karar verme

### 2.1 Motivasyon ve etik sorunlar

Grubun kapak slaytında "Büyük dil modelleri (LLM'ler), sağlık sektöründe önemli bir dönüşüm sağlayarak klinik karar verme süreçlerine yeni bir boyut kazandırmıştır" cümlesi yer alır (ekrandan, 00:05:00). Grup, yapay zekânın sağlık sektöründe hasta iletişimi, teşhis koyma, araştırma ve analiz alanlarında yardımcı olabileceğini söyler. Tıp alanında internette çok sayıda makale ve çalışma bulunduğu ve bunlar dil modellerine veri kaynağı olduğu için bir dil modelinin pek çok doktordan daha fazla tıbbi vakaya "hâkim" olabileceği iddia edilir.

Grup bu fırsatların yanında iki etik soruyu öne çıkarır:

- Teşhis koyarken ya da teşhisten sonra modeli pekiştirmeli öğrenmeyle yeniden eğitirken hasta verilerini kullanmak etik midir?
- Model yanlış teşhis koyar ve hastaya bir şey olursa modeli geliştirenler sorumlu tutulacak mıdır?

Önerilen akışta hasta modele soru sorar, model hastanın bilgilerini analiz ederek doktora bilgi ve öneri verir, doktor modelin yardımıyla teşhis koyar. Bir makaleden alınan örnekte hasta yakınmalarını anlatır, bir model teşhis koyar ve altta doktorun gerçek teşhisi verilir; iki teşhisin birbiriyle uyumlu olduğu gösterilir. <!-- BELİRSİZ: örnekteki modelin adı altyazıda "Creve Short" (daha iyi eğitilmiş bir "Long" sürümüyle) diye geçiyor; bu slaytın karesi yok, gerçek ad doğrulanamadı. -->

### 2.2 Araştırma sorusu, hipotez ve özgün değer

Araştırma sorusu: sağlık sektöründe Türkçe dilinde ince ayar (fine-tuning) yapılmış büyük dil modellerinin kullanımıyla hastalar ve sağlık profesyonelleri arasındaki iletişim nasıl iyileştirilebilir ve tedavi süreçlerine nasıl katkı sağlanabilir? Hipotez: Türkçe LLM'ler bu alanda faydalı olacaktır.

Özgün değer, Türkçe LLM'lerin sağlık alanı için ince ayarla uyarlanmasından gelir. Amaç, Türkçe konuşan hastalar ve sağlık profesyonelleri için medikal konularda soru sorup yanıt alınabilen, etkileşimli ve bilgi sağlayan bir araç geliştirmektir. Hedefler şöyle sıralanır:

- Geliştirme: Türkçe kullanıcılar için ince ayarlı, LLM tabanlı bir sağlık yardımcısı.
- Erişilebilirlik: web ve mobil uygulama olarak her yaştan ve her teknoloji becerisinden kullanıcıya ulaşmak.
- Doğruluk: projedeki sağlık profesyonelleri ve bilim insanlarıyla sürekli kalite kontrolü yürüterek güncel ve doğru bilgi vermek.
- Eğitim: kullanıcıları sağlık konularında bilinçlendirmek.
- Geri bildirim ve iyileştirme: kullanıcı geri bildirimleriyle düzenleme yapmak.
- Yaygınlaştırma: üniversite ve hastanelerle iş birliği.

Karar verme akışında klinik veri girişi LLM analizine gider, analiz sonuçları doktorun gözden geçirmesine aktarılır ve hasta bakım kararı olarak rapor oluşturulur.

### 2.3 Yöntem

Grubun yöntem slaytındaki adımlar (ekrandan, 00:10:00):

- Ön çalışma
- İş paketleri ilişkilendirme
- Model eğitimi (fine-tuning)
- Anket ve geri bildirim formları
- Kullanıcı testleri ve geri bildirim toplama
- Final değerlendirme ve raporlama

Araştırma tasarımı karma bir metodolojidir, yani hem nicel hem nitel veri toplama ve analize dayanır. Mevcut Türkçe sağlık veri setleri toplanır ve doğal dil işlemenin temel ön işleme adımlarından geçirilir. Değişkenler şöyle tanımlanır:

- Bağımsız değişkenler: LLM'lere ince ayar yapılması, veri setinin boyutu ve kalitesi, öğrenme oranı ve batch boyutu gibi eğitim parametreleri.
- Bağımlı değişkenler: modelin doğruluğu, kullanıcı memnuniyeti.

Veri toplama araçları Türkçe sağlık veri setleri (sağlık formları, medikal makaleler, hasta kayıtları) ile kullanıcı deneyimini ölçen anket ve geri bildirim formlarıdır. Nicel analizde doğruluk, recall ve F1 skoru gibi metriklerle model performansı ölçülür; nitel analizde tematik analiz yapılır ve kullanıcıların araç hakkındaki görüşleri değerlendirilir. Ön çalışmada seçilen sağlık veri seti üzerinde bir ön eğitim yapılıp başlangıç performansı ölçülür.

> **Ek bilgi (derste anlatılmadı):** Bağımsız değişken araştırmacının değiştirdiği ya da kontrol ettiği etkendir; bağımlı değişken bu değişime karşılık ölçülen sonuçtur. Karma yöntem (mixed methods), nicel ölçümlerin "ne kadar" sorusuna, nitel analizin ise "neden ve nasıl" sorusuna cevap vermesi için birlikte kullanılmasıdır.

### 2.4 İş paketleri, zaman çizelgesi ve riskler

Zaman çizelgesinde iş paketlerine yaklaşık 3-4'er ay ayrılır ve proje toplam 36 ay sürer. Altı iş paketi vardır:

1. Proje planlama ve ekip oluşturma: hedeflerin ve teslim tarihlerinin belirlenmesi, kaynakların tahsisi, rollerin ve sorumlulukların tanımlanması, risklerin belirlenmesi. Çıktılar: proje planı, ekip yapılandırması, risk yönetim planı.
2. Ön araştırma ve literatür taraması: veri tabanlarının ve tarama kriterlerinin belirlenmesi, ilgili çalışmaların değerlendirilip araştırma sorularıyla ilişkilendirilmesi. Çıktılar: kritik analiz, revize edilmiş araştırma soruları ve literatüre dayanan hipotezler.
3. Araştırma yönteminin geliştirilmesi ve test edilmesi: yöntem seçimi için kriterler, seçilen yöntemlere düzenlemeler, pilot çalışma ile test.
4. Veri toplama ve analiz: yöntem ve araçların belirlenmesi, verinin toplanması, analiz ve yorum. En büyük çıktı ham veri setidir.
5. Uygulama geliştirme ve test: gereksinimlerin belirlenmesi, uygulamanın tasarımı, geliştirilmesi ve test edilmesi.
6. Sonuçların değerlendirilmesi, raporlanması ve paylaşımı.

Risk-tedbir örnekleri:

- Ekip üyeleri arasında iş yükü dağılımı ve uyum sorunu → düzenli toplantılar ve belirlenmiş rol ve sorumluluklar çerçevesinde çalışma.
- Yöntemden beklenen verimin alınamaması → pilot testler ve gerekirse yöntemde değişiklik.
- Toplanan verilerde gizlilik ve güvenlik sorunları → güvenlik protokollerinin güçlendirilmesi, şifreleme.
- Uygulamanın kullanıcı beklentilerini karşılamaması → beta aşamasında kullanıcı geri bildirimi toplanması.

### 2.5 Yaygın etki

Beklenen çıktılar: akademik makaleler, LLM tabanlı yazılım prototipi, yazılım patent başvurusu, sağlık kuruluşlarıyla iş birliği anlaşmaları, yüksek lisans ve doktora öğrencileri için araştırma projeleri. Çıktıların paylaşımı slaytta tablo olarak verilir (ekrandan, 00:15:00):

| Etkinlik türü | Paydaş / olası kullanıcılar | Zaman ve süre |
|---|---|---|
| Çalıştay | Sağlık profesyonelleri, araştırmacılar | 1 gün (projenin 12. ayında) |
| Eğitim seminerleri | Sağlık profesyonelleri, dil bilimciler, mühendisler | 1 hafta (projenin 6. ve 18. ayında) |
| Web sayfası ve sosyal medya | Akademisyenler, sağlık profesyonelleri, genel kamuoyu | Tüm proje boyunca güncel kalacak |
| Makale yayınları | Akademik topluluk, sektör profesyonelleri | Proje sonrası ve sürekli olarak |

Öngörülen etkiler: hastaların kendi sağlık durumları hakkında bilinçlenmesi, sağlık profesyoneli-hasta iletişiminin iyileşmesi, dil modelleri ve yapay zekâ çözümleriyle yeni ticari ürün ve iş olanakları, hasta verilerinin gizliliğini ve güvenliğini sağlayan çözümler.

### 2.6 Literatürdeki modellerin performansı

Grup referans aldığı Almanac adlı klinik dil modelinin sonuçlarını aktarır: Almanac, Bard, Bing ve GPT-4 ile olgusallık (factuality), tamlık (completeness) ve tercih metriklerinde karşılaştırılmış ve genel olarak daha iyi bulunmuştur. Grubun en önemli saydığı doğru atıf yüzdesinde Almanac ve Bing %80'in üzerindedir; kötü niyetli istemlere (adversarial prompt) karşı dirençte Almanac %100 başarı göstermiştir. <!-- BELİRSİZ: grafik karesi yok; model adı altyazıda "Almanak" diye geçiyor, sayılar yalnız altyazıdan. -->

Uzun klinik metinler için LLM'ler yalnız kullanıcı sorularını kendi bilgileriyle cevaplamaz; doktorlar için literatür taraması, hasta kaydı ve klinik not incelemesi de yapabilir. Bunun için yüksek token kapasitesine sahip modeller gerekir; Clinical Longformer ve Clinical BigBird örnek verilir. Sağlık alanında özel eğitilmiş bu modellerin farklı veri setlerinde klasik modellere göre yaklaşık %5, soru cevaplama görevinde yer yer %15'e varan başarım farkı olduğu aktarılır. <!-- BELİRSİZ: soru cevaplama metrikleri altyazıda "Exec, Match ve Quesson Enzürek'te bir de F1 skor" diye geçiyor; büyük olasılıkla Exact Match ve F1, tablo karesi yok. -->

### 2.7 Gelecek vizyonu ve riskler

Grup bu modellerin bireyselleştirilmiş hasta bakımı, tıbbi araştırmaların hızlandırılması ve sağlık hizmetlerinin iyileştirilmesinde daha ucuz, hızlı ve erişilebilir biçimde kullanılabileceğini söyler. Riskler de vurgulanır: bir salgın döneminde model kasıtlı olarak yanlı eğitilirse insanları belli bir yöne yönlendirebilir; ayrıca modeller halüsinasyon görebilir, yani yanlış bilgi üretebilir. İkisinin de önlenmesi gerekir.

Grubun doktorun ortadan kalktığı varsayımsal bir akışı da vardır (ekrandan, 00:20:00). Akışın katılımcıları hasta, hasta verileri, LLM analizi, hemşire/hasta bakıcı ve tedavi kararlarıdır:

```text
1. Hasta            -> Hasta verileri     : veri girişi
2. Hasta verileri   -> LLM analizi        : veri iletimi
3. LLM analizi      -> Hemşire/bakıcı     : analiz sonuçları ve öneriler
4. Hemşire/bakıcı   -> Hasta              : bakım ve tedavi uygulaması
5. Hasta            -> Tedavi kararları   : tepki ve sonuçlar
6. Tedavi kararları -> LLM analizi        : tedavi değerlendirmesi
7. LLM analizi      -> Hemşire/bakıcı     : tedavi ayarlamaları ve öneriler
8. Hemşire/bakıcı   -> Hasta              : tedavi güncellemeleri ve uygulaması
Notlar: hastanın sürekli veri girişi; analiz, öneri ve sürekli öğrenme;
        bakım ve tedavi uygulamaları; tedavi sonuçlarını değerlendirme
```

Sunumdan sonra grup slaytların sırasını hoca ile birlikte gözden geçirir: LLM kullanım akışı, başarı ölçümü, hipotez ve araştırma sorusu, amaç ve hedefler, yöntemler, iş-zaman çizelgesi, iş paketleri, risk yönetimi, yaygın etki, referans modelin başarım grafikleri, gelecek vizyonu ve kaynaklar. Hoca sunumu beğendiğini söyler.

## 3. Sunum 2: Yapay zekâ destekli çevrim içi terapi uygulaması

### 3.1 Konu ve benzer uygulamalar

Projenin konusu, çevrim içi terapi uygulamasında yapay zekâ destekli yazılımlarla danışanın yüz ifadeleri ve biyosinyallerini kullanarak duygu tespiti yapmaktır. Kan basıncı, kalp atışı ve solunum sıklığı gibi faktörlerden danışanın duygu ve düşünceleri hakkında psikoloğa canlı veri akışı sağlanması planlanır. Konu hassas olduğu için verilerin en güvenli şekilde korunması temel bir gerekliliktir.

Var olan uygulamalar slaytta ikiye ayrılır (ekrandan, 00:25:00):

- Var olan çevrim içi terapi uygulamaları: Talkspace (mesajlaşma ve canlı video oturumları dahil lisanslı terapistlerle çevrim içi terapi), Ginger (metin ve video aracılığıyla lisanslı profesyonellerden duygusal destek ve terapi). Bunlarda yapay zekâ yoktur.
- Yapay zekâ terapist uygulamaları: Wysa (yapay zekâ destekli ruh sağlığı asistanı), Tess (metin yoluyla etkileşen psikolojik yapay zekâ).

Grup iki uçta da eksik görür: çevrim içi ortamda psikolog danışana yeterince etki edemeyebilir; yapay zekâ ise insan olmadığı için birçok eksik barındırır. Bu yüzden gerçek zamanlı yapay zekâ desteğini profesyonel terapiyle birleştiren hibrit bir yaklaşım önerilir: kullanıcının ihtiyacına göre kişiselleştirilen seanslar, yapay zekânın hızlı analitik gücü ile insan terapistin duygusal zekâsının birleşimi ve kullanıcı merkezli bir arayüz.

### 3.2 Bileşenler ve özgün değer

Planlanan bileşenler:

- Eulerian Video Magnification ile yüzdeki renk değişimleri ve mikro hareketlerden kan basıncı, stres seviyesi gibi fizyolojik faktörlerin tespiti.
- Danışanın göz ve ağız hareketlerinden duygusal durum analizi (görüntü işleme ve makine öğrenmesi).
- Verilerin görselleştirilmesi ve hem danışana hem psikoloğa anlaşılır biçimde sunulması.
- Siber güvenlik: şifreleme ve veri koruma protokolleri; danışanlar sırlarını paylaştığı için en önemli konulardan biridir.
- Hukuki danışmanlık: mahrem bilgilerin saklanması nedeniyle.
- Gerçek zamanlı çalışma için programın optimizasyonu ve gereken işlem kapasitesi.

İlgili araştırmalardan aktarılanlar: çevrim içi terapi yöntemleri başarı vaat eden bir dönüşümdür ve pandemiyle yaygınlaşmıştır; yapay zekâ büyük veri işleme yeteneğiyle ruh sağlığında tespit yapabilir; yapay zekâ ile gelişen uygulamalar tedaviyi önemli ölçüde iyileştirebilir. Özgün değer şöyle kurulur: pandemiyle çevrim içi terapiye başvuru artmış, ancak terapide duygusal anlayış ve derinlikte eksiklikler görülmüş, danışan ile danışman arasında bir "sanal duvar" oluşmuştur. Proje psikoloğun yerine geçmeyi değil, yapay zekâ analizleriyle ona derinlemesine bilgi sağlamayı hedefler.

Araştırma soruları ve hipotezler:

- Bu entegrasyon danışan ile danışman arasındaki iletişim engellerini nasıl etkiler ve terapi sürecinin genel verimliliğine katkısı nedir? Hipotez: daha derin bir empatik bağ kurulmasını sağlayarak verimliliği artırır.
- Yapay zekâ yardımıyla toplanan verilerin uzun vadeli tedavi sonuçlarına etkisi nedir? Hipotez: terapiyi kişiselleştirerek uzun vadeli başarıyı iyileştirir.
- Yapay zekâ araçlarının demografik gruplar üzerindeki etkisi nedir? Hipotez: cinsiyet ve kültürel arka plan gibi faktörlerden bağımsız olarak tutarlıdır.

### 3.3 Yöntem: Eulerian Video Magnification ve Haar Cascade

Grubun yöntem slaytı çalışmanın üç aşamada yürütüleceğini söyler; birinci aşama Eulerian Video Magnification yazılım altyapısının kullanımıdır (ekrandan, 00:30:00). Bu altyapı girdi olarak bir video dizisi alır ve zamansal filtreleme (temporal filtering) uygular; ortaya çıkan sinyaller, görülmesi zor bilgilerin görünür olması için güçlendirilir. Böylece yüze nüfuz eden kan ve kişinin hareketleri daha net görülür. Kan basıncı verileri stres seviyesi, kandaki oksijen miktarı ve solunum hızı gibi değerler hakkında bilgi verebilir.

Grup, bu algoritmayı arka planda kullandığını düşündüğü ticari bir platformdan esinlendiğini söyler; bu platform kan basıncı ve stres seviyesini bu algoritma temelinde ölçer. Algoritmayı kendi bilgisayarlarında çalıştırdıklarında yavaşlık gördükleri için projenin en büyük Ar-Ge kısmı algoritmanın hızlandırılması olacaktır. Algoritma renkleri zamana göre ayrıştırır, pikselleri ve renkleri büyütür; büyütülmüş görüntüde yüzün hangi bölgesinde kan basıncının yüksek ya da düşük olduğu görülebilir. <!-- BELİRSİZ: esinlenilen platformun adı altyazıda "Binah EO'y" diye geçiyor; karesi yok. -->

> **Ek bilgi (derste anlatılmadı):** Eulerian Video Magnification büyük olasılıkla 2012'de MIT'de geliştirilmiş bir yöntemdir. Her pikselin zaman içindeki değerini bir sinyal gibi ele alır, görüntüyü uzamsal olarak katmanlara ayırır, belirli bir frekans bandını (örneğin nabız frekansı) zamansal bant geçiren filtreyle seçip büyütür ve görüntüye geri ekler. Böylece çıplak gözle görülmeyen nabızla ilgili ten rengi değişimleri görünür hale gelir.

Yüz ifadeleri ve duygu tespiti grup için ikincil bir bileşendir, çünkü kullanıcının kamerası kötü olsa bile ifade bir ölçüde anlaşılabilir; yine de danışmanın ekranında bir fikir vermesi için eklenecektir. Yüz tespiti için Haar Cascade sınıflandırıcı kullanılacaktır:

- Göz, ağız gibi bölgeler dikdörtgen özelliklerle aranır; örneğin gözün çevresi daha karanlıktır ve piksel yoğunluğu farklıdır.
- İntegral görüntü sayesinde dikdörtgen bölgelerin yoğunluk toplamları çok hızlı hesaplanır.
- AdaBoost, kaskad içindeki basit (zayıf) sınıflandırıcıları birleştirerek daha güçlü bir sınıflandırıcı oluşturur.

### 3.4 Uygulama planı, iş paketleri ve testler

Proje uygulama planı bir sıra diyagramı olarak verilir (ekrandan, 00:35:00):

```text
Proje ekibi        -> Yazılım geliştirme : Eulerian Video Magnification entegrasyonu
Proje ekibi        -> Yazılım geliştirme : Web sitesi geliştirme
Proje ekibi        -> Yazılım geliştirme : Mobil uygulama geliştirme
Yazılım geliştirme -> Test               : İlk testler
Test               -> Kullanıcı g. b.    : Kullanıcıdan geri bildirim alınması
Kullanıcı g. b.    -> Yazılım geliştirme : Geliştirmeler için geri bildirim
Yazılım geliştirme -> Güvenlik incelemesi: Güvenlik ve veri koruma incelemesi
Güvenlik incelemesi-> Yazılım geliştirme : Güvenlik önerileri
Yazılım geliştirme -> Test               : Son testler
Test               -> Nihai ürün         : Ürünün nihai sürümü
```

Web sitesi, mobil uygulama, literatür taraması ve gerekirse veri toplama ve analizi aynı anda başlar; algoritmanın geliştirilmesi literatür taramasından sonra gelir ve en uzun süreyi kaplar. Algoritmanın doğru ölçüp ölçmediği kendi ortamlarında akıllı bilekliklerle karşılaştırılarak test edilecektir. Kullanıcıların hem sağlık verileri hem video kayıtları işlendiği için güvenlik ve veri koruma incelemesine ayrı bir aşama ayrılır.

İş paketleri:

1. Web sitesi hazırlama: arayüz tasarımı, önerilerin geliştirilmesi ve onay, içerik yönetim sisteminin kurulumu, içeriklerin hazırlanması.
2. Mobil uygulama geliştirme: kullanıcı gereksinimleri ve işlevsellik kriterleri, arayüz ve kullanıcı deneyimi tasarımı, iOS ve Android için kodlama ve test, beta sürüm ve geri bildirime göre nihai sürüm.
3. Literatür taraması, veri toplama ve analiz: algoritma geliştirme için yol haritası, terapi seanslarından veri toplama protokolleri, ön işleme ve temizleme, algoritmanın test ve optimizasyonu, sonuçların raporlanması.
4. Algoritma entegrasyonu: duygu analizi algoritmalarının seçimi ve optimizasyonu, fizyolojik tepki algoritmalarının entegrasyonu, mobil ve web için API'ler, veri tabanı tasarımı, yedekleme ve kurtarma senaryoları.
5. Test: kullanılabilirlik, sistem entegrasyonu, performans ve yük, güvenlik testleri ve geri bildirime göre güncelleme.
6. Masaüstü uygulaması ve test kullanıcı kitlesinin geri dönüşleri.
7. Teslim: belgeler, eğitim materyalleri, paketleme ve dağıtım, kullanıcı eğitimi ve destek, proje sonrası değerlendirme.

### 3.5 Risk yönetimi, donanım ve yazılım, yaygın etki, bütçe

Risk tablosu (ekrandan, 00:40:00):

| İP No | Riskin tanımı | Alınacak tedbir (B planı) |
|---|---|---|
| 1 | Bütçenin aşılması ile maddi kesintiler ve projenin aksaması | Ek gelir kaynağı elde etmek için başka bir kuruluşla anlaşmak |
| 2 | Dağıtım konumlarındaki ağ güvenliğinin yetersizliğinden veri kaybı veya veri değişikliği | Geçici olarak o bölgede hizmeti kaldırmak, altyapının iyileştirilmesi için internet sağlayıcıyla konuşmak |
| 3 | Yoğun günlerde aşırı yük nedeniyle web sitesi ve mobil uygulamanın bağlantısının yavaşlaması veya kopması | Önemli bölgelerde sistemi sürdürmek, diğer bölgelerde hizmeti bir süreliğine kapatmak |
| 4 | Yoğun siber saldırılarda sistemsel hatalar ve veri hırsızlığı | Saldırı geçene kadar sistemi tamamen kapatmak, sonra gerekli önlemleri almak |

Donanım ve yazılım: yapay zekâ eğitimini hızlandırmak için iş istasyonu ve GPU, geliştirme için Visual Studio ve JetBrains IDE'leri, veri güvenliği için güvenlik duvarı ve güvenlik yazılımları, arayüz etkinliğini ölçmek için ısı haritası (heatmap) ve tıklama izleme (click tracking) yazılımları. <!-- BELİRSİZ: donanım ve güvenlik ürünlerinin adları altyazıda bozuk ("HP, Z8, G4 Workstation ve Nvidia, Tesla ve UGPU", "Semantic Security ve Cisco Firewall"); karesi yok. -->

Yaygın etki: bilimsel çıktı olarak mental sağlık alanında proje üretme potansiyelinin artması; ekonomik çıktı olarak benzeri az bulunan bir uygulamanın uygulama mağazaları üzerinden yurt dışına satılması; toplumsal etki olarak psikolojik sağlık hizmetlerinin gelişmesi; ekonomik etki olarak sağlık teknolojisi pazarında rekabet ve yeni iş olanakları; siber güvenliğin güçlenmesi. Her etki için tahmini bir süre (ör. 1-1,5 yıl, 18-24 ay) verilir.

Bütçe tablosu (ekrandan, 00:45:00):

| Harcama kalemi | Gerekçe | Tutar |
|---|---|---|
| Ar-Ge personel ücretleri | Yazılım mühendisleri, yapay zekâ uzmanları ve psikoloji alanında uzman danışmanlar | 250.000 TL |
| Yazılım lisans ücretleri | IDE lisans paketi ve mobil uygulama dağıtımı için gerekli hesaplar | 80.000 TL |
| Donanım ve sunucu maliyetleri | Video işleme ve yapay zekâ için yüksek işlem gücü, VRAM ve depolama; mobil test cihazları | 410.000 TL |
| Siber güvenlik ve veri koruma | Kişisel ve sağlık verilerinin korunması, düzenli penetrasyon testleri | 150.000 TL |
| Test ve değerlendirme | Farklı kullanıcı senaryolarında kapsamlı testler ve hata giderme | 25.000 TL |

Tablodaki kalemlerin toplamı $250{.}000 + 80{.}000 + 410{.}000 + 150{.}000 + 25{.}000 = 915{.}000$ TL'dir (toplam derste söylenmedi; tablodan hesaplandı, ara adım eklendi).

### 3.6 Hocanın geri bildirimi

Hoca sunumu beğendiğini söyler ve iki biçim düzeltmesi yapar:

- İlk beş slaytta çok fazla metin vardır; proje konusu gibi kısımlar kısaltılabilir, ayrıntıyı konuşmacı anlatır.
- Literatür taraması slaytında bir alıntı "…vaat etmektedir." diye noktayla bitip kaynak göstergesi noktadan sonra gelmiştir. Doğrusu, noktayı cümle sonuna değil kaynak göstergesinden sonra koymaktır.

> **Hocanın vurgusu:** Alıntı yaparken nokta kaynak göstergesinden sonra konur. Makale ya da rapor yazarken de buna dikkat edilmelidir.

## 4. Sunum 3: Derin öğrenme ile meme kanserinde erken teşhis

### 4.1 Giriş ve literatür

Grubun sunum içeriği giriş, özgün değer, amaç ve hedefler, yöntem, zaman çizelgesi ve iş paketleri, riskler ve yaygın etkidir (ekrandan, 00:50:00). Meme kanseri 2020'den bu yana dünyada yüksek artış oranına sahip bir hastalık olarak sunulur; meme görüntüleme erken teşhis ve müdahalede önemli rol oynar. Son on yılda derin öğrenme meme görüntüleme analizinde dikkate değer ilerleme göstermiştir. Literatürde analiz üç kategoride incelenir:

- Sınıflandırma: CNN, DenseNet, dikkat mekanizmasına dayalı görüntü dönüştürücüleri (vision transformer), GAN'lar, 3B U-Net mimarileri.
- Tespit: Faster R-CNN, YOLO dedektörleri, RetinaNet.
- Segmentasyon: alt örneklenmiş özellikleri piksel bazında tahmin için üst örnekleyen U-Net mimarileri.

### 4.2 Özgün değer ve araştırma soruları

Özgün değer slaytında (ekrandan, 01:10:00) literatürdeki çoğu model ve yöntemde gen, yaş, görüntü, terapi ve klinik kayıtlar gibi çok sayıda özniteliğin yer aldığı etiketli bir veri seti oluşturmanın zorluk olduğu belirtilir. Çözüm olarak yarı denetimli bir autoencoder ile az miktardaki etiketli veriden alınan bilgiyle etiketsiz verilerin de veri kümesine katılması önerilir.

Slayttaki araştırma soruları:

- Literatürdeki çalışmalar incelendiğinde derin öğrenme modeli kullanımında veri kümelerinde karşılaşılmış olan zorluklar nelerdir?
- Yarı denetimli, kendi kendine öğrenmeye dayalı bir model olan autoencoder kullanımı meme kanseri teşhisinde ne gibi bir yenilik getirir?

Hoca bu soruları sunumdan sonra değerlendirir (bölüm 6.2).

### 4.3 Veri setleri ve görüntü ön işleme

İki veri seti kullanılacaktır:

- Etiketsiz veri seti RSNA: yaklaşık 8000 katılımcı; her hastanın normalde 4 görüntüsü olması gerekirken bazı hastalarda 4 görüntü yoktur.
- Etiketli veri seti: 1566 katılımcı; her katılımcının kimliği farklı lezyonlar için ayrı kayıtta kullanılabildiğinden toplamda 6671 hasta varmış gibi görünür.

Görüntü ön işleme için 80 çalışmayı inceleyen bir derlemenin tablosu kullanılır (ekrandan, 00:55:00):

| Ön işleme yöntemi | Kullanan çalışma (/80) | Açıklama |
|---|---|---|
| Görüntü artırma (image augmentation) | 45 | Döndürme ve çevirme gibi geometrik dönüşümler, gürültü/distorsiyon ekleme, parça oluşturma (%50 örtüşen, örtüşmeyen ya da rastgele parçalar), SMOTE |
| ROI çıkarımı | 30 | Bölge büyütme, çekirdek segmentasyonu, Otsu yöntemi, Markov rastgele alanı |
| Ölçekleme (scaling) | 20 | Gauss piramidi, bikübik ve bilineer interpolasyon |
| Normalizasyon ve iyileştirme | 25 | Histogram eşitleme, adaptif ortalama, medyan filtre, log dönüşümleri |
| Artefakt giderme | 6 | Piksel yoğunluğuyla eşik belirleme, kenar kırpma, büyük bölgeleri çıkarma |
| Boya normalizasyonu ya da giderme (renk ayrıştırma) | 12 | Renk ayrıştırma ve normalizasyon |

En sık kullanılan adım görüntü artırmadır ve başarıyı artırdığı gözlenmiştir. Bir çalışma birden çok yöntem kullanabildiği için sütunun toplamı (138) 80'i aşar. Konuşmacı sözlü anlatımda ölçeklemenin ROI çıkarımından sonra geldiğini söyler, ancak tabloya göre normalizasyon (25) ölçeklemeden (20) daha sık kullanılmıştır. Artefakt giderme az kullanılmış olsa da derleme bunun büyük etkisi olduğunu belirtir.

### 4.4 Autoencoder ve U-Net birleşimi

Temel autoencoder üç aşamadan oluşur: kodlayıcı (encoder), gizli katman (hidden layer) ve kod çözücü (decoder). Kodlayıcı yüksek boyutlu veriyi daha düşük boyuta indirger ve gizli katmana getirir; kod çözücü veriyi bu temsilden yeniden inşa eder. Bu yapı verinin iyi özelliklerini çıkarmak için kullanılır. Hiperparametreler çalışma sırasında optimizasyonla belirlenecektir.

Önerilen sistemde autoencoder'dan çıkarılan özellikler U-Net'in girdisine verilir. U-Net'in atlama (skip) bağlantıları ayrıntıyı koruyarak daha keskin bir segmentasyon sağlar. Grubun gerekçesi şudur: segmentasyon daha iyi yapılırsa öznitelikler de daha iyi çıkarılır ve teşhiste daha doğru bir oran elde edilir.

> **Ek bilgi (derste anlatılmadı):** U-Net'te kodlayıcı tarafındaki her çözünürlük katmanının çıktısı, kod çözücü tarafında aynı çözünürlükteki katmana doğrudan eklenir (skip connection). Alt örneklemede kaybolan ince uzamsal ayrıntı böylece geri kazanılır; bu, sınırları keskin segmentasyon maskeleri üretmeyi sağlar.

### 4.5 Proje yönetimi, riskler ve yaygın etki

Zaman çizelgesi dört iş paketinden oluşur: araştırma ve analiz, model geliştirme ve test, uygulama ve validasyon, dağıtım ve eğitim. <!-- BELİRSİZ: iş paketlerine ayrılan süreler altyazıda karışık okunuyor ("4 ay kadar ... 20 ay ... 10 ay ... 6 ay"); hangi sürenin hangi pakete ait olduğu ve çizelge karesi doğrulanamadı. --> İş paketlerinin içeriği (ekrandan, 01:00:00):

- Araştırma ve analiz: literatür taraması, mevcut yöntemleri inceleme, en uygun yöntemi belirleme, gerekli veri setlerini tanımlama, veri seti hazırlığı.
- Model geliştirme ve test: model mimarisini belirleme, eğitim, hiperparametre ayarı, test, başarımı artırmak için iyileştirme.
- Uygulama ve validasyon: modeli gerçek dünya verileriyle değerlendirme (anonimleştirilmiş hastane verileri gibi), klinik uygulamadaki başarısı için kapsamlı validasyon.
- Dağıtım ve eğitim: modelin tıp pratisyenlerine ve sağlık kuruluşlarına dağıtımı, eğitim materyalleri, eğitim ve bilgilendirme oturumları. Asıl kullanıcılar hastalar değil, doktorlar ve tıp öğrencileridir.

Riskler ve tedbirler:

- Araştırma ve analiz: yetersiz ya da eksik veri → veri toplamada eksik ve hatalı veriler denetlenir, gerekirse ek veri toplama aşaması planlanır.
- Model geliştirme ve test: modelin beklenen başarıyı sağlayamaması → ek optimizasyon, farklı bir öğrenme yaklaşımı, modelin güncellenmesi ya da değiştirilmesi.
- Uygulama ve validasyon: gerçek dünya verilerinde başarı ölçütlerinin karşılanamaması → düzenli doğrulama ve test, hiperparametre güncelleme.
- Dağıtım ve eğitim: modelin başarıyla dağıtılamaması ya da kullanıcıların yeterli eğitim alamaması → sağlık kuruluşlarıyla iş birliği, düzenli eğitim oturumları, geri bildirimle revizyon.

Öngörülen çıktılar: dergi ve uluslararası konferans yayınları; hastane, klinik ve tarama merkezlerine lisanslanabilir ürün; raporlar ve seminerlerle farkındalık; 4 yüksek lisans tezi. Paylaşım kanalları web sitesi, fuarlar ve basın bültenleridir. Öngörülen etkiler slaytta üç başlıkta verilir (ekrandan, 01:05:00):

- Toplumsal/kültürel etki: erken teşhisin tedavi başarısını artırması, tıp öğrencilerinin eğitimine katkı, doktorların daha kısa sürede etkili teşhis koyması.
- Ekonomik etki: mamografi cihazlarına entegre edilirse medikal cihaz pazarında büyüme, sağlık turizmine katkı.
- Ulusal güvenlik etkisi: sağlık eğitimi ve farkındalığının artması, sağlık teknolojilerinde milli üretim artışı, daha etkili sağlık hizmetleri.

## 5. Sunum 4: Borsa İstanbul teknoloji şirketlerinde finansal başarı tahmini

### 5.1 Konu ve özgün değer

Proje, Borsa İstanbul'daki teknoloji şirketlerinin finansal raporlarından yararlanarak bir başarı tahmini yapmayı ve bu tahmine göre bir karara varmayı amaçlar. Teknoloji sektöründe 68 şirket bulunur. Zaman serisi yöntemleri ile karar ağacı yöntemleri birleştirilerek şirketlerin geçmiş verilerinden gelecekteki kâr/zarar miktarı ve başarılı/başarısız kararı üretilecektir.

Literatürde Borsa İstanbul şirketleri üzerinde, teknoloji sektörüne özel ve çok sektörlü çalışmalar vardır; ancak bunlar yalnız zaman serisi tahmini yapıp orada bırakmıştır. Grubun özgün değer olarak sunduğu fark, tahmin sonucuna göre hangi aksiyonun alınması gerektiğini öneren bir karar ağacı katmanıdır.

### 5.2 Veri kaynağı: KAP ve XBRL

Kamuyu Aydınlatma Platformu (KAP), sermaye piyasası ve borsa mevzuatı uyarınca kamuya açıklanması gereken bildirimlerin elektronik imzalı olarak iletildiği ve duyurulduğu elektronik sistemdir; borsanın resmi bildirim platformu da denebilir (ekrandan, 01:15:00). Şirketler mali durumlarını belirli dönemlerde bildirmek zorundadır ve bu bildirimler finansal raporlardır.

KAP bir web sitesi olduğu için oradan HTML çıktısı gelir ve bundan işlenebilir veri elde etmek zordur. Grup bu nedenle eXtensible Business Reporting Language (XBRL) formatını kullanmayı seçer:

- XML tabanlıdır ve uluslararası standartlarla desteklenir; dünyada aynı şekilde kullanılır.
- Her finansal kalem bir anahtarla tutulur (anahtar-değer yapısı).
- Çok dil desteği vardır (Türkçe, İngilizce vb.).
- Grubun aktardığına göre veriler 2009'dan itibaren dijital olarak yayımlanır ve XBRL verisi tamamen açık değildir, KAP'ın ücretli API'leri üzerinden alınır.

### 5.3 Algoritmalar

Üç algoritma kullanılacaktır.

**Facebook Prophet.** Facebook'un Veri Bilimi Ekibi tarafından, temel modelin ayrıntılarını bilmeden makul parametrelerle kullanılabilmesi amacıyla geliştirilmiş zaman serisi tahmin yöntemidir (Taylor ve Letham, 2017; ekrandan, 01:20:00). Açık kaynaktır ve Python kütüphanesiyle doğrudan kullanılabilir. Finansal tablolar belli periyotlarla yayımlandığı için zaman serisi yöntemlerine uygun girdi sağlar; geçmiş periyodik verilerden şirketin gelecek dönem kâr/zarar durumu tahmin edilmeye çalışılacaktır. Grubun vurguladığı güçlü yanlar, aykırı değerlere ve gürültüye karşı dayanıklılık ile tatil günleri ya da bildirim yapılamayan dönemler gibi eksik verileri tamamlayabilmesidir. Borsa İstanbul özelinde bu algoritmanın kullanıldığı makaleler ve bir doktora tezi olduğu belirtilir.

> **Ders sonrası not:** Konuşmacı Prophet için "gürültüye karşı duyarlı" der; kastedilen anlam gürültüye karşı dayanıklı (robust) olmasıdır. Ayrıca algoritma altyazıda "bias tabanlı" diye geçer; büyük olasılıkla Bayesçi (Bayesian) tahmin kastedilmiştir, çünkü Prophet parametrelerini Stan üzerinde Bayesçi yöntemlerle kestirir.

**LSTM (Long Short-Term Memory).** Yapay sinir ağı tabanlı bir algoritmadır. Konuşmacı adın "uzun ve kısa" diye zıt anlamda okunmaması gerektiğini, "kısa süreli belleği uzun süre saklayabilen" anlamına geldiğini açıklar; "uzun"dan sonra virgül konmuş gibi düşünmek kafa karışıklığını giderir. 2009'dan beri yayımlanan finansal verilerdeki çok sayıda küçük değeri uzun süre saklayıp aralarında ilişki kurabilmesi, onu uzun dönem analizlerde güçlü kılar; Borsa İstanbul özelinde bununla yapılmış çalışmalar da vardır. Konuşmacı LSTM'in geri beslemeli sinir ağlarını desteklediğini ve bir modeli bir yıl boyunca sıfırlamadan eğitmeye devam ettikçe giderek iyileşeceğini söyler.

> **Ders sonrası not:** LSTM'deki geri besleme (yinelemeli bağlantı), ağın bir dizinin önceki adımlarından gelen durumu taşımasını sağlar; modelin zaman içinde eğitilmeye devam ettikçe kendiliğinden iyileşmesi bu yapıdan gelen bir özellik değildir, büyük olasılıkla yeni verilerle sürekli yeniden eğitim (çevrim içi öğrenme) kastedilmiştir.

**Karar ağaçları.** Klasik veri madenciliğinde ikili ağaçlar biçiminde kurulur. Finansal kalemler sayısal olduğu için entropi hesabı ağacı kurarken faydalıdır. Grup karar ağacını tek başına bir model olarak değil, yüzlerce finansal kalem içinden entropi hesabıyla en faydalı olanları seçip diğer iki algoritmaya girdi hazırlamak için kullanmayı önerir. Slaytta bu şöyle özetlenir: finansal tablolardan gelen her girdi türüyle karar ağaçları oluşturulacak, finansal başarı tahminlemesi bu ağaçlara göre yapılabilecek; XBRL'de kalemler başlıklar altında ayrıştırıldığından bu yapı düğümlerin belirlenmesinde ve entropi hesaplarında önemli rol oynayacaktır (ekrandan, 01:35:00).

> **Ek bilgi (derste anlatılmadı):** Bir düğümdeki sınıf oranları $p_i$ ise entropi $H = -\sum_i p_i \log_2 p_i$ olur. Karar ağacı, bölünme sonrası ağırlıklı entropiyi en çok düşüren (bilgi kazancı en yüksek) özelliği seçer; bu yüzden bilgi kazancı sıralaması bir özellik seçimi yöntemi olarak da kullanılabilir.

### 5.4 Örnek finansal tablo

Kullanılacak değişkenlere örnek olarak bir şirketin özet kâr/zarar tablosu gösterilir (ekrandan, 01:25:00). Tablonun bazı satırları (TL, konsolide):

| Kalem | 2020/12 | 2021/12 | 2022/12 | 2023/12 |
|---|---|---|---|---|
| Hasılat | 5.102.474.678 | 6.070.637.396 | 17.259.428.754 | 28.762.319.095 |
| Satışların maliyeti | -4.856.809.089 | -5.770.742.400 | -16.286.556.663 | -27.082.415.326 |
| Brüt kâr (zarar) | 245.665.589 | 299.894.996 | 972.872.091 | 1.679.903.769 |
| Esas faaliyet kârı (zararı) | 168.230.182 | 207.344.508 | 587.769.292 | 1.154.820.115 |
| Net dönem kârı (zararı) | 64.640.650 | 67.149.241 | 109.508.802 | 228.902.979 |

Tabloda brüt kâr, hasılat ile satışların maliyetinin toplamına (maliyet negatif yazıldığı için farkına) eşittir; örneğin 2023 için $28.762.319.095 - 27.082.415.326 = 1.679.903.769$ TL. Bu ilişki dört yılın hepsinde tutar (python ile kontrol edildi). Gerçek finansal raporlarda yüzlerce kalem vardır; tablo bunun özetidir.

### 5.5 İş paketleri, riskler ve yaygın etki

Proje altı iş paketine ayrılır ve aylara bölünür:

1. Proje planlaması: literatürdeki eksikliklerden özgün bir projenin kararlaştırılması, hedeflerin ve adımların belirlenmesi.
2. Teknoloji ve metotların belirlenmesi: veri toplama araçları ve en uygun finansal tahminleme modellerine karar verilmesi.
3. Veri toplama: güvenilir kaynaklardan şirket verilerinin elde edilmesi, kategorilere ayrılması ve işlenebilir hale getirilmesi.
4. Verilerin işlenmesi ve analizi: modellerin kurulması ve tahminlerin üretilmesi.
5. Test ve başarı analizi: hata analizi, hataların azaltılması, gerekirse modelin revizyonu.
6. Görselleştirme ve yorumlama: sonuçların anlaşılır hale getirilmesi.

Riskler: teknoloji ve metotların projeye uymaması → araştırmanın genişletilip yeni yöntemler bulunması; verilerde eksik ya da hatalı kayıt → yeni şirketlere odaklanma ya da yazılımla düzenleme; testte beklenenden fazla hata → modelin geliştirilmesi, gerekirse yeni tahmin yöntemleri eklenmesi.

Öngörülen çıktılar slaytta verilir (ekrandan, 01:30:00): 1 ulusal ve 1 uluslararası dergi makalesi ile 2 konferans bildirisi (dergi makalelerinin SCI indeksli bir dergide, ulusal makalenin üniversitenin yayımladığı bir dergide yayımlanması planlanır); ekonomik çıktı olarak teknoloji sektöründe finansal başarısızlığı öngören yapay zekâ tabanlı tahmin modelleri. Araştırmacı yetiştirme için bir doktora ve bir yüksek lisans öğrencisine burs verilmesi; paylaşım için projenin 24. ayında 1-2 günlük seminer ve 36. ayında 1-2 günlük çalıştay planlanır. Öngörülen etkiler şirketlerin rekabet gücünün artması, bankacılık, sigortacılık ve yatırım danışmanlığında yeni iş fırsatları ve finansal sistem istikrarına katkıdır.

### 5.6 Hocanın geri bildirimi

Hoca slaytları gözden geçirirken önceki gruplara yaptığı uyarıyı tekrarlar: özgün değer gibi slaytlarda tam cümleler yerine ana noktalar yazılmalı, ayrıntıyı konuşmacı anlatmalıdır. Sunumda ayrı bir literatür slaytı olmadığını fark eder; grup literatürün raporda bulunduğunu ve özgün değer bölümüne yedirildiğini söyler.

## 6. Hocanın genel geri bildirimleri

### 6.1 Slayt ve yazım biçimi

- Slaytlar uzun metin içermemeli; ana noktalar yazılır, ayrıntıyı sunan kişi anlatır. Bu uyarı birden fazla gruba yapılır.
- Alıntıda nokta kaynak göstergesinden sonra konur. Bu, makale ve rapor yazımında da geçerlidir.

### 6.2 İyi bir araştırma sorusu nasıl kurulur

Hoca meme kanseri grubunun araştırma sorularını (bölüm 4.2) ekranda birlikte inceler ve araştırma sorusunun nasıl kurulması gerektiğini anlatır:

- "Literatürde karşılaşılmış zorluklar nelerdir?" sorusu araştırmaya bir başlangıç olabilir, ama bir araştırma sorusu değildir. Önce zorluklar görülür, bunlardan bir araştırma boşluğu (research gap) çıkarılır ya da bir zorluk keşfedilir; araştırma sorusu bu boşluğu kapatmaya yönelik olarak yazılır.
- Çok betimleyici (descriptive) sorulardan kaçınılmalıdır. "Şunlar şunlar nelerdir?" gibi sorular betimleyicidir ve uygun değildir.
- "What" ile başlayan sorular yerine "how" ve "why" ile başlayan sorular genelde iyi araştırma sorularıdır.
- İyi araştırma sorusu hazırlamayı anlatan kaynaklara ve makalelerde araştırma sorularının nasıl sorulduğuna bakılmalıdır.

> **Hocanın vurgusu:** Önce literatürde bir boşluk bulunur, sonra o boşluğun nasıl doldurulacağına yönelik bir araştırma sorusu sorulur. Soru betimleyici olmamalı; "what" yerine "how" ya da "why" ile kurulmalıdır.

### 6.3 Yöntem ile araştırma sorusu arasındaki uyum

Hoca veri setlerini ve yöntemi beğendiğini söyler, ardından yöntemin değerlendirilmesinde sorulacak soruları sıralar: önceki yöntemler nasıldır, bu yöntemler nasıl geliştirilebilir ve seçilen yöntem uygulandığında araştırma sorusuna cevap verebilecek sonuçlar elde edilebilir mi? Araştırmada yöntemin araştırma sorusunu cevaplayacak biçimde seçilmesi gerekir.

## Örnek Sorular

**1. (ekrandan, 01:10:00; değerlendirme derste sözlü, 01:07:44)** Bir grubun proje önerisindeki araştırma soruları şunlardır:

- Literatürdeki çalışmalar incelendiğinde derin öğrenme modeli kullanımında veri kümelerinde karşılaşılmış olan zorluklar nelerdir?
- Yarı denetimli, kendi kendine öğrenmeye dayalı bir model olan autoencoder kullanımı meme kanseri teşhisinde ne gibi bir yenilik getirir?

Bu sorular iyi bir araştırma sorusu ölçütlerine göre nasıl değerlendirilir?

> **Cevap (derste verildi):** Birinci soru betimleyicidir ve literatür incelemesinin başlangıç adımıdır; zorluklar belirlendikten sonra bir araştırma boşluğu çıkarılmalı ve soru bu boşluğu kapatmaya yönelik kurulmalıdır. İkinci soru da "ne gibi bir yenilik" diye sorulduğu için betimleyici kalır. İyi araştırma soruları genelde "how" ya da "why" ile kurulur ve seçilen yöntem uygulandığında cevaplanabilecek nitelikte olmalıdır.

**2. (derste sözlü, 00:47:33)** Bir slaytta alıntı yapılan cümle "…vaat etmektedir." diye noktayla bitiyor ve kaynak göstergesi noktadan sonra geliyor. Bu yazımda ne düzeltilmelidir?

> **Cevap (derste verildi):** Nokta cümlenin sonuna değil, kaynak göstergesinden sonra konmalıdır: "…vaat etmektedir [1]." biçiminde.

## Dersin Toparlaması

Bu son derste dört grup araştırma projesi önerilerini TÜBİTAK 1001 yapısında sundu: Türkçe ince ayarlı büyük dil modelleriyle sağlıkta hasta-profesyonel iletişimi, Eulerian Video Magnification ve Haar Cascade ile duygu ve biyosinyal tespiti yapan hibrit çevrim içi terapi, yarı denetimli autoencoder ve U-Net ile meme kanserinde erken teşhis, KAP verileri ve XBRL üzerinden Prophet, LSTM ve entropi tabanlı karar ağaçlarıyla finansal başarı tahmini. Sunumlar bir araştırma önerisinin bütün bölümlerini somut örneklerle gösterdi: araştırma sorusu ve hipotez, bağımlı ve bağımsız değişkenler, karma yöntem, iş paketleri ve zaman çizelgesi, risk-tedbir tabloları, yaygın etki ve bütçe.

Hocanın geri bildirimleri dönem boyunca işlenen araştırma yöntemi ilkelerini bağladı. İyi bir araştırma sorusu literatürdeki bir boşluktan çıkar, betimleyici değildir ve "nasıl" ya da "neden" diye sorar. Seçilen yöntem bu soruyu cevaplayacak sonuçlar üretebilmelidir. Sunumda slaytlar ana noktaları taşır, yazımda ise alıntı ve kaynak gösterme kurallarına dikkat edilir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
