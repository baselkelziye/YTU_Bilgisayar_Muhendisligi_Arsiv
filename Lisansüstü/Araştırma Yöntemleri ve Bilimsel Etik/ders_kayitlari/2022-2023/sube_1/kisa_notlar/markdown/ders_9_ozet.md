# Ders 9 Çalışma Özeti

## Genel Konular

- Ders biçimi: proje önerisi yazımıyla ilgili soru-cevap
  - Kayıt kısa bir Zoom oturumudur. Başta ekranda yalnız "kamera kapalı" simgesi görünür (ekrandan, 00:05:00); sonra iki öğrenci sırayla ekran paylaşarak hazırladıkları TÜBİTAK 1001 tipi proje önerisi formunu gösterir ve soru sorar (ekrandan, 00:10:00, 00:15:00, 00:20:00, 00:25:00, 00:30:00).
  - Birinci soru grubu iş paketi (İP) tablosunun doldurulmasıyla, ikinci soru grubu "Amaç ve Hedefler" bölümünün maddeleriyle ilgilidir.
- İş paketi tablosunun yapısı (ekrandan, 00:10:00)
  - Formdaki açıklamaya göre proje, izlenebilir ve ölçülebilir hedefleri olan iş paketlerinden oluşur; bir İP'de birbiriyle ilişkili görevler bir araya getirilir.
  - Her İP için ayrı tablo hazırlanır: İP no, İP adı, İP hedefi, İP kapsamında yapılacak işler/görevler ve kimler tarafından yapılacağı, İP'nin başarı ölçütü, ara çıktılar.
  - Başarı ölçütü, iş paketinin hangi kriterleri sağladığında başarılı sayılacağını ölçülebilir ve izlenebilir biçimde, nitel ve/veya nicel olarak belirtir (ekrandan, 00:20:00).
  - Ara çıktılar, başarı ölçütünün gerçekleştiğini somut olarak gösteren teknik rapor, liste, diyagram, analiz/ölçüm sonucu, algoritma, yazılım, anket formu, ham veri gibi çıktılardır.
- Örnek 1: sistem çağrısı verisiyle anomali tespiti projesi
  - Öğrencinin İP 1'i: "Veri Seti Çalışması ve Model Oluşturulması"; hedef: ADFA-LD veri setinin çalışılıp başarısı en az %80 olan bir model oluşturulması; görevler: veri setiyle yapılmış geçmiş çalışmaların araştırılması ve bir anomali modeli oluşturulması; ara çıktılar: model ve yazılımı, başarı sonucu ve kullanılan başarı metrikleri (ekrandan, 00:10:00, 00:15:00).
  - Hocanın eleştirileri: "başarı" belirsizdir (doğruluk mu, başka bir metrik mi?), başarı ölçütünde açıkça tanımlanmalıdır; %80'in altında kalınırsa ne yapılacağı risk planında yazılmalıdır; "model oluşturulması" demek yüzeysel ve yavan kalır, hangi modelin, neden ve nasıl kurulacağı anlatılmalıdır.
  - Veri seti çalışması ile model oluşturmanın aynı İP'de olması, veri setine bir şey eklenip eklenmeyeceğine bağlıdır; hazır veri doğrudan kullanılacaksa birlikte olabilir.
  - Öğrencinin İP 2'si: bir Linux uygulamasının yaptığı sistem çağrılarının modele girdi olacak biçime getirilmesi (strace ile çağrıların elde edilmesi, veri setindeki çağrı kimlikleriyle eşleştirilmesi) (ekrandan, 00:20:00).
  - Hoca bunun yanında ayrı bir iş paketi önerir: strace ile veri toplamanın sistematiği. Bir uygulama (web sunucusu, tarayıcı) farklı girdilerde farklı yollar izler ve farklı çağrı dizileri üretir; uygulamanın farklı durumlardaki davranışını toplayacak otomatik bir düzen (sandbox vb.) kurulmalıdır.
  - Tarayıcıda her sekmenin ayrı iş parçacığı olması sorusuna hoca, çağrıların süreç bazında bütün hâlinde ya da iş parçacığı bazında ayrı ele alınabileceğini, kullanılan veri setinde nasıl yapıldığına bakılarak karar verilebileceğini söyler.
- Örnek 2: acil çağrı merkezine gelen aramaların otomatik yönlendirilmesi projesi
  - Amaçlar: arayanın konuşmasından kişisel bilgilerin çıkarılması, arama sebebi olan konunun tespiti ve ilgili birime yönlendirme, çağrıların otomatikleştirilmesi (ekrandan, 00:25:00).
  - Hedefler: sahte aramaların oranını %67'den %X'e indirmek, insan operatör sayısını %50 azaltmak, afet/savaş gibi olağanüstü durumlarda cevapsız çağrı bırakmamak, saatlik çözülen çağrı sayısını %X artırmak, konu tespit süresini A saniyeden B saniyeye düşürmek (ekrandan, 00:25:00, 00:30:00).
  - Hoca maddeleri genel olarak uygun bulur, yalnız "cevapsız çağrı bırakmamak" maddesini uygun bulmaz: açık ve ölçülebilir değildir, teknik olarak sağlanamayabilir (arayanın beklemeden kapatması, büyük afetlerde hatların çökmesi, ani yığılma). Mevcut cevapsız çağrı oranı biliniyorsa onu belirli bir oranda azaltmak gibi ölçülebilir biçimde yazılmalı ya da çıkarılmalıdır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Başarı ölçütü tanımlı ve ölçülebilir olmalıdır
  - "%80 başarı" yazmak yetmez; hangi metrikle ölçüldüğü (doğruluk vb.) belirtilmelidir.
- Riskler risk planında karşılanmalıdır
  - Hedefin tutturulamaması bir risktir; örneğin %80'in altında kalınırsa denenecek alternatif yöntem risk planında yazılır.
- Yöntem seçimi gerekçelendirilmelidir
  - Örnek gerekçe: sistem çağrıları birbirinden bağımsız değildir, aralarında bir sıra ve durum geçişleri vardır; literatürde benzer bir problem için gizli Markov modeli kullanılmışsa "biz de bunu deneyeceğiz, %80'in altında kalırsak şu yöntemi deneyeceğiz" gibi yazılabilir (hocanın varsayımsal örneği).
- Hedefler açık, ölçülebilir ve gerçekçi olmalıdır
  - Ölçülemeyen ya da teknik olarak garanti edilemeyen bir madde hedef tanımına uymaz.
- Ders sorularının odağı proje yazımıdır
  - Hoca, soruların projenin nasıl yapılacağından çok önerinin nasıl yazılacağıyla ilgili olmasını bekler.

## Kısa Tekrar Notları

- İP tablosu: no, ad, hedef, görevler ve sorumlular, başarı ölçütü, ara çıktılar.
- Başarı ölçütü: hangi kriter sağlanınca İP başarılı sayılır; nitel/nicel, ölçülebilir, izlenebilir.
- "Model oluşturulacak" yetmez: hangi model, neden (literatür gerekçesi), nasıl, hedef tutmazsa alternatif ne.
- Veri toplama (ör. strace ile) da ayrı ve sistematik bir iş paketi olabilir; uygulamanın farklı durumlardaki davranışı toplanmalıdır.
- Hedef maddeleri sayısal ve ölçülebilir yazılır (%X'ten %Y'ye, A saniyeden B saniyeye); "hiç cevapsız çağrı bırakmamak" gibi garanti edilemeyen maddeler yeniden yazılır ya da çıkarılır.

## Detaylı Açıklamalar

- İş paketi tablosunun ruhu
  - TÜBİTAK 1001 formunda proje, her biri izlenebilir ve ölçülebilir hedefe sahip iş paketlerine bölünür. Her iş paketinin hedefi, başarı ölçütü ve ara çıktıları somut yazılmalıdır ki projenin ilerleyişi izlenebilsin. Derste gösterilen örnekte hedef ve başarı ölçütü "en az %80 başarılı model" olarak yazılmıştı. Hoca burada iki eksik görür: başarının hangi metrikle ölçüleceği belirsizdir ve bu hedef tutturulamazsa ne yapılacağı yazılmamıştır. İkincisi risk planının konusudur.
- Görevlerin içeriği
  - "Model oluşturulması" görevi, değerlendiren için hiçbir şey söylemez. Görevde hangi yöntemin kullanılacağı, neden seçildiği ve nasıl deneneceği yazılmalıdır. Hoca bunu sistem çağrısı örneğiyle somutlaştırır: çağrılar bağımsız olaylar değil, durumlar arasında geçişlerle oluşan dizilerdir; böyle bir yapı için literatürde gizli Markov modeli kullanılmışsa bu seçimin gerekçesi olur. Hedefin neden %80 olduğu da benzer çalışmalarda elde edilen sonuçlarla gerekçelendirilebilir.
- Veri toplamanın sistematiği
  - Öğrenci, strace çıktısının modele girdi olacak biçime çevrilmesini (çağrıların veri setindeki kimliklerle eşleştirilmesi) ayrı bir iş paketi olarak yazmıştır. Hoca bunu yerinde bulur, ama asıl eksik olanın veri toplama düzeni olduğunu söyler. Bir web sunucusuna istek gelmezse kaydedilecek çağrı yoktur; gelen isteğin içeriğine göre farklı dosyalara erişilir, farklı sayıda ve sırada çağrı yapılır. Tarayıcıda var olan ve olmayan bir sayfaya gitmek farklı çağrı dizileri üretir. Bu yüzden bir uygulamanın farklı durumlardaki davranışını toplayan otomatik bir düzen (ör. sandbox) kurmak ve bunu formalize etmek ayrı bir iş paketi olmalıdır.
- Amaç ve hedef ayrımı
  - Acil çağrı örneğinde amaçlar genel yönelimleri (bilgi çıkarma, konu tespiti, yönlendirme, otomasyon), hedefler ise sayısal değişimleri (oran, süre, operatör sayısı) anlatır. Form, amaç ve hedeflerin açık, ölçülebilir, gerçekçi ve proje süresince ulaşılabilir olmasını ister (ekrandan, 00:25:00). Hocanın itiraz ettiği madde bu tanıma uymaz: arayanın beklemeden kapatması da cevapsız çağrıdır, büyük bir depremde ya da ani yığılmada hatlar zaten erişilemez olur. Öğrencinin asıl kastettiği (aynı sürede cevaplanabilen çağrı sayısını artırmak) ölçülebilir bir hedef olarak yeniden yazılabilir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
