# Ders 7 Çalışma Özeti

## Genel Konular

- Ders bir soru-cevap oturumu olarak yürütüldü
  - Konu, öğrencilerin hazırladığı TÜBİTAK proje önerileri (özellikle 1512 programının ikinci aşama başvuru formu) üzerineydi.
  - Hoca form alanlarının nasıl doldurulacağını, proje önerisinde nelere dayanılması gerektiğini örneklerle açıkladı.
- Proje önerisinde iddiaların dayanağı
  - Proje başvurusu yapılmış ve bitmiş bir iş değildir; yapılacak iş anlatılır.
  - Ancak öneride verilen her sayı ya da bulgu bir dayanağa sahip olmalıdır: kendi yaptığın test, ön uygulama ya da pilot çalışmanın sonucu ya da literatürde başkasının elde edip yayımladığı ve atıf verilen sonuç.
  - "Yapsak kesin böyle çıkar", "bence böyledir" gibi dayanaksız ifadeler kabul görmez; yapılmamış bir çalışmanın sonucunu varmış gibi göstermek uydurmadır.
  - Bir ihtiyacın varlığını göstermek için tek bir kişinin (örneğin dersin hocasının) görüşüne dayanmaya gerek yoktur; literatürde konu üzerine çok sayıda çalışma varsa ihtiyaç ve hatta geliştirilecek materyalin özellikleri literatür taramasına dayanarak anlatılabilir.
- Örneklem büyüklüğü
  - Yalnız 35 kişiden toplanan bir ihtiyaç analiziyle genellenebilir bir iddia ortaya konamaz; hakemin ilk tepkisi "35 kişiyle ihtiyaç analizi mi olur?" olur.
  - Küçük bir grupta yapılan istatistik, grubun kendine özgü durumunu "normal" gibi gösterebilir; gerçek dağılım ancak çok büyük örneklemde görülür.
  - Genel ilke: örneklem ne kadar büyükse o kadar iyidir. Hoca bunu derin öğrenme modellerinin (örneğin ChatGPT) milyonlarca, sonraki sürümlerde milyarlarca kaynakla eğitilmesine ve Nyquist örnekleme teoremine benzetti.
- İş planı, iş paketleri ve Gantt diyagramı
  - Proje, birbiriyle ilişkili ama birbirinden ayrılabilen işlere (iş paketlerine) bölünür; örneğin veri toplama bir iş paketi, verinin temizlenmesi, normalizasyonu ve korelasyonlarının bulunması ikinci bir iş paketidir.
  - İş paketlerinin bir kısmı paralel yürüyebilir, bir kısmı ardışık olur; bu karar ekibin büyüklüğüne ve kapsamına göre verilir. Gerekirse ek personel istihdam edilerek işler paralelleştirilebilir.
  - Takvim bir Gantt diyagramı olarak hazırlanır.
  - Her iş paketi için formda: iş paketi numarası ve adı, açıklama (hangi işler yapılacak, kimler sorumlu) ve ölçülebilir ara çıktı yazılır.
- Ölçülebilir çıktı
  - "Bir veri seti oluşturulacaktır" bir hedeftir ama ölçülebilir değildir.
  - "Şu sınıflara sahip, her sınıftan en az şu kadar örnek içeren bir veri seti oluşturulacaktır" ölçülebilir bir çıktıdır.
- Yöntem bölümü (C.3) (ekrandan, 00:25:00)
  - Form alanı: teknolojik doğrulama faaliyetlerinde uygulanacak yöntem, uygulamalar, kullanılacak teknik ve araçlar ile varsa uyulacak standartlar açıklanır (en fazla 3000 karakter).
  - "Yapay zekâ kullanacağız" düzeyinde bir açıklama yeterli değildir.
  - Önce sistem alt problemlere ayrılır; her alt problem için olası yöntemler, hangisinin hangi koşulda başarılı olduğu ve neden seçildiği anlatılır.
- Bütçe (maliyet) formları
  - Personel (kendiniz dahil; maaş, kaç ay çalışacağı, görevi), seyahat, malzeme ve hizmet alımı (örneğin akademik danışmanlık) için tahmini maliyetler yazılır.
  - 1512 ticari beklentisi olan bir programdır; sonunda bir ürün çıkması beklenir.
  - Finansal plan ayrı bir Excel dosyası olarak doldurulup PDF olarak yüklenir.
- Girişimci bilgileri
  - Girişimi birden fazla kişi ortak başlatabilir, ama TÜBİTAK tek bir tam yetkili kişiyi muhatap alır.
  - Girişimcinin yetenek ve birikimi kısmında ortakların birikimleri birlikte anlatılarak ekibin işi yapabilecek kapasitede olduğu gösterilebilir.
  - Formdaki alanlar opsiyonel değildir; her yer doldurulur. Ayrıntı için başvuru kılavuzu ve uygulama esasları okunmalıdır.
- Sunum kuralları hatırlatması
  - Bir slayt yaklaşık bir dakika olarak düşünülür; 15 dakikalık sunum için yaklaşık 15 slayt idealdir.
  - Ayrılan süre aşılmaz; yazıyla dolu slayt kullanılmaz.

## Hocanın Özellikle Vurguladığı Kısımlar

- Dayanaksız sayı verilemez
  - Öneride bir sayı ya da bulgu kullanılacaksa ya kendi ön çalışmanın sonucu ya da literatürde atıf verilen bir sonuç olmalıdır; uydurma kabul edilemez.
- Örneklem büyüklüğü
  - Küçük örneklemle genelleme yapılamaz; hakem ilk bunu sorgular. "Ne kadar çok, o kadar iyi."
- Hakem değerlendirmesi değişkendir
  - Hakemler çok hoşgörülü de çok titiz de olabilir; bu yüzden öneri ideale ve doğru olana olabildiğince yakın hazırlanmalıdır.
- Ölçülebilir ara çıktı
  - Her iş paketinin sonunda ölçülebilir bir çıktı tanımlanmalıdır. İş paketlerinin nasıl yazılacağını anlamak için programın hakem değerlendirme formuna bakılmalıdır.
  <!-- BELİRSİZ: Altyazıda "1500'ün ikinin hakem değerlendirme kısmı" geçiyor; büyük olasılıkla 1512 programının değerlendirme formu kastediliyor. -->
- Yöntem somut olmalı
  - "Yapay zekâ kullanacağız" düzeyinde yöntem yazılırsa hakem bunu geçersiz sayar; her alt problem için seçilen yöntem gerekçesiyle anlatılmalıdır.

## Kısa Tekrar Notları

- Proje önerisi yapılacak işi anlatır, bitmiş iş beklenmez.
- Önerideki her sayının dayanağı: kendi ön çalışman ya da literatürde atıf verilen sonuç.
- İhtiyaç, literatür taramasıyla gösterilebilir; tek bir kişinin görüşü gerekmez.
- 35 kişilik bir analiz genellenebilir sonuç vermez; büyük örneklem tercih edilir.
- İş paketi = birbirinden ayrılabilen iş birimi; paralel/ardışık ilişkileri Gantt diyagramında gösterilir.
- Her iş paketinde: ad, açıklama, sorumlular, ölçülebilir ara çıktı.
- Ölçülebilir çıktı: sayı ve özellikle tanımlanmış hedef (örneğin sınıf sayısı ve sınıf başına örnek sayısı).
- Yöntem bölümü: alt problemler, olası yöntemler, seçim gerekçesi; teknik, araç ve standartlar.
- Bütçe: personel, seyahat, malzeme, hizmet alımı; finansal plan ayrı Excel dosyasıyla.
- Ortak girişimde TÜBİTAK tek tam yetkili kişiyi muhatap alır.
- Sunumda bir slayt yaklaşık bir dakika.

## Detaylı Açıklamalar

- Bu derste yeni bir konu anlatılmadı; öğrencilerin proje önerisi hazırlarken karşılaştığı sorular yanıtlandı. Sorular, önceki derslerde anlatılan proje destekleri, bilimsel yöntem ve sunum teknikleri konularının uygulamasıydı.
- İlk soru, henüz yapılmamış bir ihtiyaç analizinin sonuçlarının öneride kullanılıp kullanılamayacağıydı. Hoca, proje önerisinin yapılacak işi anlattığını, ama öneride verilecek bir sayının mutlaka bir dayanağı olması gerektiğini söyledi: ya yapılmış testlerin, ön uygulamanın, küçük bir pilot çalışmanın sonucu ya da literatür taramasında bulunmuş, bir başkasının elde edip yayımladığı ve atıf verilen sonuç. Yapılmamış bir çalışmanın sonucunu varmış gibi göstermek kabul edilemez.
- Etkileşimli dil öğrenme materyali örneğinde hoca, böyle bir materyale ihtiyaç olduğunu göstermek için dersi yürüten kişinin görüşüne gerek olmadığını belirtti. Etkileşimin öğrenmeyi ve kavrayışı artırdığına dair çok sayıda çalışma vardır; bunlardan biri ya da bir grubu, genel olarak ya da İngilizce öğretimi özelinde atıfla verilebilir. Hatta geliştirilecek materyalin hangi özelliklere sahip olması gerektiği de literatür taramasına dayanarak anlatılabilir.
- Örneklem konusunda hoca, yalnız 35 öğrenciden toplanan bir ihtiyaç analiziyle genel bir iddia ortaya konamayacağını söyledi. Küçük bir grupta yapılan istatistik, grubun kendine özgü özelliklerini "normal" gibi gösterebilir; gerçek dağılım ancak çok büyük sayıda bireyde görülür. Bu yüzden hakemin ilk itirazı örneklemin küçüklüğü olur. Örneklemi büyütmek (örneğin yalnız bir dersi alanlar yerine bütün lisans öğrencilerini kapsamak) mümkünse her zaman daha iyidir. Hoca bunu derin öğrenme modellerinin giderek daha büyük veriyle eğitilmesine ve Nyquist teoremine (bir sinyalin karakterini bilmek için en yüksek frekansının iki katıyla örnekleme yapılması) benzetti.
- İş planı sorusunda hoca iş paketi kavramını açıkladı. Örneğin bir projede veri toplama bir iş paketi, toplanan verinin temizlenmesi, normalizasyonu ve korelasyonlarının bulunması ikinci bir iş paketi olabilir. Bazı paketler çakışabilir, bazıları ardışık olur. Bu karar ekibin kapsamına göre verilir; iki kişilik ekip bununla sınırlı değildir, bir işin belli sürede bitmesi için ek personel çalıştırılabilir. Paketler bir Gantt diyagramına yerleştirilir. Formda her iş paketi için çerçeveli bir alan bulunur: iş paketi numarası, adı, açıklama ve çıktı. Açıklamada hangi işlerin yapılacağı ve kimin sorumlu olduğu, çıktıda ölçülebilir ara sonuç yazılır.
- Hoca bir veri toplama iş paketi örneği verdi: mevcut veri setlerinden projedeki altı sınıfa ait veri toplanır; bu veri setlerinde bulunmayan diğer iki sınıfın verisi iki bursiyer tarafından, biri iPhone biri Android işletim sistemli iki farklı cihazla, belirli süre ve faaliyet türlerinde kaydedilir; sonra mevcut ve yeni toplanan veriler normalize edilerek eşitlenir. Çıktı "bir veri seti oluşturulacaktır" diye değil, "her sınıftan en az şu kadar örnek içeren, şu sınıflara sahip bir veri seti oluşturulacaktır" diye yazılırsa ölçülebilir olur.
- Yöntem bölümünde (ekrandan, 00:25:00) form, teknolojik doğrulama faaliyetlerinde uygulanacak yöntemin, uygulamaların, kullanılacak teknik ve araçların ve varsa uyulacak standartların açıklanmasını ister. Hoca, görme engelli bireylerin alışverişini kolaylaştıracak sesli bir uygulama örneğinde sistemi alt problemlere ayırdı: kişinin rafa yaklaştığını anlamak, raf ile kişinin cihazı arasında iletişim kurmak (örneğin RFID ile), kişinin söylediği ürün adını (meyve adları ya da ambalajlı ürün markaları gibi) anlamak. Konuşmadan metin çıkarmada hangi yöntemlerin bulunduğu, hangisinin hangi koşulda başarılı olduğu ve neden birinin seçildiği anlatılmalıdır.
- Bütçe kısmında personel giderleri (kendiniz dahil), seyahat, malzeme ve hizmet alımı için tahmini maliyet formları doldurulur. Örneğin ekipte ses tanıma bilgisi yoksa akademik danışmanlık alınacağı ve bunun yaklaşık maliyeti yazılır. Finansal plan ayrıca Excel dosyasıyla hazırlanıp PDF olarak yüklenir.
- Girişimci bilgilerinde hoca, girişimin birden fazla ortakla başlatılabileceğini ama TÜBİTAK'ın tek bir tam yetkili kişiyi muhatap aldığını anlattı. Yetenek ve birikim kısmında ise ortakların birikimleri birlikte anlatılarak ekibin işi yapabilecek kapasitede olduğu gösterilebilir. Hoca, programda değişiklik olmuş olabileceği için başvuru kılavuzu ve uygulama esaslarının mutlaka okunmasını istedi.
- Sunum için önceki derste anlatılan kurallar hatırlatıldı: bir slayt yaklaşık bir dakikadır, 15 dakikalık sunum için 15 slayt idealdir, süre aşılmaz, slaytlar yazıyla doldurulmaz, renk ve yazı tipi sade seçilir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
