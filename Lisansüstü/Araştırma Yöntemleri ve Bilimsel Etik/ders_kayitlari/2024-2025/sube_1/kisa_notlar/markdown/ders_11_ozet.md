# Ders 11 Çalışma Özeti

## Genel Konular

- Dersin biçimi: araştırma projesi önerisi sunumları
  - Bu derste yeni bir konu anlatılmadı. Üç öğrenci grubu, dönem boyunca hazırladıkları araştırma projesi önerilerini TÜBİTAK proje başvurusu biçiminde sundu.
  - Sunumlar başvurunun bölümlerini izledi: özgün değer (konu, literatür, amaç ve hedefler, araştırma sorusu ve hipotez), yöntem, proje yönetimi (iş-zaman çizelgesi, iş paketleri, risk yönetimi), araştırma olanakları ve yaygın etki.
  - Hoca her sunumdan sonra önerinin bir hakem karşısında ne kadar savunulabilir olduğunu sınayan sorular sordu.
- Birinci öneri: perakende ortamında ses ve akustik verilerle müşteri deneyiminin incelenmesi
  - Araştırma sorusu: sessizlik, farklı tempolarda müzik ve gürültü gibi akustik koşullar müşterinin ruh halini, memnuniyetini ve davranışını ölçülebilir ve öngörülebilir biçimde etkiler mi?
  - Hipotez: farklı akustik ortam koşullarının müşteri deneyimi üzerinde anlamlı bir etkisi vardır.
  - Deneysel tasarım: orta ölçekli bir süpermarkette ürün yerleşimi, aydınlatma ve sıcaklık sabit tutulup yalnız ses değiştirilir. Bağımsız değişken üç ses ortamıdır: sessiz (kontrol grubu), müzikli (beş tür, üç tempo) ve gürültülü (kayıtlı mağaza sesleri).
  - Bağımlı değişkenler: müşteri memnuniyeti ve ruh hali (7'li Likert ölçekli anket), davranış (mağazada geçen süre, satın alınan ürün sayısı, harcanan para; gözlem ve kamera ile).
  - Analiz: ses kayıtlarında gürültü temizleme ve MFCC, spektral özellikler gibi akustik özniteliklerin çıkarılması; eksik anket verisinin ortalama ya da medyanla doldurulması; betimsel istatistikler; gruplar arası fark için varyans analizi (ANOVA); karar ağaçları, rastgele orman, SVM, MLP ve CNN modelleri; doğruluk, F1, kesinlik (precision) ve duyarlılık (recall) ile değerlendirme.
  - Etik: katılımcılardan onay, gönüllülük, kamera ve ses kaydı nedeniyle KVKK kapsamında anonimlik ve gizlilik, etik kurul onayı.
- İkinci öneri: derin öğrenme tabanlı kalp sağlığı risk analizi ve tahmin sistemi
  - Özgün değer olarak EKG gibi sinyal verileri yerine geçmiş sağlık verileri (kolesterol, tansiyon, kan şekeri, trombosit gibi sayısal değerler) üzerinden erken risk tahmini ve kullanıcının anlık yazdığı ya da söylediği belirtilerin doğal dil işlemeyle modele katılması öne sürüldü.
  - Yöntem: veri temizleme, standart normalizasyon ve aykırı değer analizi; zamana bağlı ardışık veriler için LSTM; anahtar kelime çıkarımı için önceden eğitilmiş Türkçe BERT tipi modeller (BERTurk, Türkçe RoBERTa); konuşmayı metne çevirmek için hazır bir API; Flutter ile mobil uygulama.
  - Proje yönetimi: 36 ay, altı iş paketi, her iş paketi için başarı ölçütü ve bir risk yönetimi tablosu (risk tanımı ve B planı).
- Üçüncü öneri: görme engelli bireyler için görsel soru-cevap sistemi
  - Üç modül çift yönlü bağlıdır: ses işleme (konuşmadan metne ve sesli yanıt), doğal dil işleme (soruyu anlamlandırma ve gruplandırma), görüntü işleme (ortam tasviri, nesne tespiti, nesnenin rengi ve sayısı).
  - Yöntem: YOLO ve ResNet ile nesne tespiti, K-Means ve Elbow yöntemiyle renk tespiti, görüntü segmentasyonu ve kümeleme ile ortam tasviri, BERT ve Türkçe dil modelleriyle soru gruplandırma; açık kaynaklı veri kümelerine (MS COCO) ek olarak Türkçe ses ve metin verisi toplanması.
  - Her iş paketinde yapılacak işler, ara çıktılar ve sayısal bir başarı ölçütü (örneğin %90 ya da %95 doğruluk) tanımlandı.

## Hocanın Özellikle Vurguladığı Kısımlar

- "Araştırma olanakları" kuruluşta hali hazırda bulunan altyapıdır
  - Proje için satın alınacak ya da temin edilecek ekipman olanak değildir; bunlar bütçenin ve ekonomik fizibilitenin konusudur.
  - Hazır Python kütüphaneleri gibi ücretsiz araçlar da ayrı bir maliyet kalemi sayılmaz; "yazılım temin edeceğiz" demek yanlış olur.
- Literatürde "hiç çalışma yok" iddiası kanıtsız yazılmaz
  - Böyle bir iddia kaynakla desteklenmelidir. Doğrusu çoğu zaman "sınırlı" ya da "daha az çalışılmış" demektir.
- Verinin nerede ve nasıl saklanacağı açıkça yazılmalıdır
  - "Bulut ortamında saklanacak" demek yetmez. Hangi ortam, kimin altyapısı, yasal olarak mümkün olup olmadığı ve güvenliği somut olarak belirtilmelidir; özellikle sağlık verisi gibi hassas verilerde.
- Yöntem seçimi gerekçelendirilmeli ve güncel olmalıdır
  - Word2Vec bazı aşamalarda basit ve yetersiz kalan eski bir yöntemdir. AR-GE niteliği öne çıkan bir öneride daha yeni yöntemler düşünülmelidir.
  - Eğitilmiş bir modele girdi verip çıktı almak (çıkarım), modeli eğitmekle aynı maliyette değildir; çıkarım gecikmesi eğitim süresiyle karıştırılmamalıdır.
  - Elbow yöntemi, küme sayısını 1'den belli bir üst sınıra kadar deneyip skorun belirgin biçimde kırıldığı noktayı seçmek için kullanılır.
- Bir araştırma projesinin literatüre katkısı olmalıdır
  - Yalnız var olan yöntemleri bir araya getiren, yeni bir yöntem sunmayan bir öneri, araştırma projesi destek programının doğasına aykırıdır.
- Sunum becerisi
  - Sunumda slayttaki metin okunmaz; konuşmacı kendi cümlelerini kurar.

## Kısa Tekrar Notları

- Proje önerisi bölümleri: özgün değer, araştırma sorusu ve hipotez, amaç ve hedefler, yöntem, iş-zaman çizelgesi, iş paketleri, risk yönetimi (B planı), araştırma olanakları, yaygın etki (bilimsel, ekonomik, toplumsal).
- Deneysel tasarımda bağımsız değişken değiştirilir, diğer çevresel faktörler sabit tutulur; değişkenin olmadığı koşul kontrol grubudur.
- Bağımlı değişkenler ölçülebilir tanımlanmalıdır: Likert ölçekli anket, süre, adet, tutar gibi.
- Gruplar arası fark için varyans analizi (ANOVA); sınıflandırma modelleri için doğruluk, F1, precision, recall.
- Pilot çalışma, asıl projenin uygulanabilirliğini küçük ölçekte sınar.
- Paralel yürütülebilen iş paketleri iş-zaman çizelgesinde aynı aylara konabilir.
- Her iş paketi için ölçülebilir bir başarı ölçütü yazılır.
- Olanak = kuruluşta mevcut olan; temin edilecek her şey bütçeye girer.
- "Hiç çalışma yok" yerine kaynakla desteklenen "sınırlı çalışma var" ifadesi kullanılır.
- Kişisel ve sağlık verisinde KVKK, anonimleştirme, etik kurul onayı ve somut saklama altyapısı belirtilir.
- Literatüre yeni bir katkı sunmayan öneri, araştırma projesi olarak zayıftır.

## Detaylı Açıklamalar

- Birinci önerinin yöntem bölümü, deneysel araştırma tasarımının tipik bir örneğiydi. Akış altı adımdan oluşuyordu: deney ortamının hazırlanması, ekipman ve araçların kurulumu, katılımcıların seçimi ve bilgilendirilmesi, deneylerin gerçekleştirilmesi, veri toplama ve veri analizi (ekrandan, 00:15:00). Veri toplama araçları üç başlıktaydı: 7'li Likert ölçekli anketler (çok olumsuzdan çok olumluya yedi seviye), gözlemler ve kameralar, ses kayıt cihazları (ekrandan, 00:20:00). Tutarlılığı ölçmek için aynı konuda birden fazla soru sorulması planlandı. Grup 15 katılımcıyla küçük bir mağazada pilot çalışma yaptığını, müzikli ortamın sessiz ortama göre memnuniyeti ve mağazada geçen süreyi artırdığını, gürültülü ortamın ise azalttığını aktardı.
- Aynı grubun iş-zaman çizelgesi sekiz aşamalıydı: deneysel altyapı hazırlığı ve sistem kurulumu, veri toplama ve sensör entegrasyonu, sensör verilerinin ön işlenmesi, veri saklama altyapısının geliştirilmesi, gerçek zamanlı veri akışı ve görselleştirme, makine öğrenmesi modellerinin geliştirilmesi, optimizasyon ve model performans testi, test ortamı kurulumu ve model doğrulama (ekrandan, 00:25:00). Birbirinden bağımsız ya da aynı anda yürütülebilen görevler aynı aylara yerleştirildi; örneğin altyapı hazırlığı sürerken üçüncü aydan itibaren veri toplamaya başlanması.
- Araştırma olanakları tablosunda yüksek kaliteli ses kayıt cihazları, video kayıt sistemleri, akustik analiz yazılımları, makine öğrenmesi altyapısı ve veri tabanı "kuruluşta bulunan altyapı" olarak listelenmişti (ekrandan, 00:30:00). Hoca bunların proje için temin edilecek şeyler olduğunu, olanak bölümüne ise yalnız hali hazırda bulunanların yazılacağını söyledi. Satın alınacak malzeme ekonomik fizibilite ve bütçe tarafına aittir.
- İkinci önerinin risk yönetimi tablosu, her riskin hangi iş paketinde fark edilebileceğini ve B planını gösteriyordu (ekrandan, 00:55:00): hatalı ya da yapay veri (kaynakların güvenilirliği araştırılır), global olarak kapsayıcı olmayan veri (eksik coğrafi bölgelerden veri eklenir), veri yığılması (veri kümesi dengelenir), aşırı öğrenme (veri çeşitliliği ve düzenlileştirme), yanlış gereksinimler (toplantıyla güncelleme), test için yetersiz zaman (ara sürümlerle sürekli test), uygulama mağazasının reddi (ret nedeni analiz edilip düzeltme). Hoca, sağlık verisinin "bulut ortamında" saklanacağı ifadesine itiraz etti: böyle bir öneride verinin hangi ortamda, kimin altyapısında saklanacağı ve bunun yasal olarak mümkün olup olmadığı açıkça yazılmalıdır.
- Üçüncü önerinin yöntem sorularında hoca önce Elbow yönteminin rolünü sordu. Renk tespiti için pikseller kümelenecek, 12 aday renk varsa K-Means için küme sayısı 1'den 12'ye kadar denenecek ve skorun belirgin kırıldığı nokta seçilecekti. Ardından metin ön işleme ve vektörleştirme tartışıldı. Grubun ön işleme dediği şey durak kelimelerin (stop words) atılması, gereksiz karakterlerin temizlenmesi ve hatalı kelimelerin düzeltilmesiydi. Hoca Word2Vec'in eski ve bazı aşamalarda yetersiz bir yöntem olduğunu, %90-95 gibi hedefler konduğunda bu seçimin zorlayacağını söyledi; büyük modellerin gecikmesine dair itiraza da eğitilmiş bir modele girdi verip çıktı almanın eğitimle aynı maliyette olmadığını belirterek cevap verdi.
- Son olarak bir grubun "literatüre doğrudan yeni bir yöntem katkımız yok, var olan algoritmaları bir araya getiriyoruz" demesi üzerine hoca, bunun bir araştırma projesinin doğasına aykırı olduğunu vurguladı. Bir öneri, var olanı birleştirmenin ötesinde literatüre bir katkı iddia etmeli ve bunu savunabilmelidir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
