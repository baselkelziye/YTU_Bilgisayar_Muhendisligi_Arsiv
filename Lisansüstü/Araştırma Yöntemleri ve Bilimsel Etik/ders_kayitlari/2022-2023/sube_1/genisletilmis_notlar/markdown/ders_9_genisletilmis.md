# Ders 9 Genişletilmiş Notu: Proje Önerisinde İş Paketleri, Başarı Ölçütü ve Amaç-Hedef Yazımı

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin biçimi
- 2. İş paketi tablosu
- 3. Birinci örnek: sistem çağrısı verisiyle anomali tespiti
- 4. Veri toplamanın sistematiği
- 5. Proje sorusu ile proje yazımı sorusu arasındaki fark
- 6. İkinci örnek: acil çağrıların otomatik yönlendirilmesi
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin biçimi

Bu kayıt kısa bir Zoom oturumudur. Kaydın başında ekranda yalnız "kamera kapalı" simgesi görünür (ekrandan, 00:05:00). Bu hafta, dönem boyunca gruplar hâlinde hazırlanan TÜBİTAK 1001 tipi araştırma projesi önerisiyle ilgili sorulara ayrılmıştır. İki öğrenci sırayla ekran paylaşır: birincisi Overleaf'te LaTeX ile hazırladığı formun iş paketi tablolarını (ekrandan, 00:10:00, 00:15:00, 00:20:00), ikincisi Google Docs'ta hazırladığı formun "Amaç ve Hedefler" bölümünü (ekrandan, 00:25:00, 00:30:00) gösterir. Hoca her iki formu da okuyup yorumlar.

## 2. İş paketi tablosu

Paylaşılan formdaki "3.1.2. İş Paketleri" başlığının açıklaması şöyledir (ekrandan, 00:10:00): Proje, izlenebilir ve ölçülebilir hedefleri olan iş paketlerinden (İP) oluşur. İP'ler oluşturulurken birbiriyle ilişkili görevlerin bir araya getirilmesi beklenir. Bir İP'nin başarıyla tamamlanıp tamamlanmadığının izlenebilmesi için her İP'nin hedefi, başarı ölçütü ve ara çıktıları somut biçimde belirtilir. İP tablosu her İP için ayrı hazırlanır, İP sayısına göre çoğaltılır.

Tablonun alanları şunlardır:

- **İP No ve İP Adı**
- **İP Hedefi**
- **İP Kapsamında Yapılacak İşler/Görevler** ve bunların kimler tarafından gerçekleştirileceği
- **İP'nin Başarı Ölçütü:** Formdaki açıklamaya göre, her iş paketinin hangi kriterleri sağladığında başarılı sayılacağı ölçülebilir ve izlenebilir şekilde, nitel ve/veya nicel olarak belirtilir (ekrandan, 00:20:00).
- **Ara Çıktılar:** İP için öngörülen ve başarı ölçütünün gerçekleşeceğini somut olarak gösteren çıktılar: teknik rapor, liste, diyagram, analiz/ölçüm sonucu, algoritma, yazılım, anket formu, verim, ham veri vb. (ekrandan, 00:10:00).

> **Ek bilgi (derste anlatılmadı):** TÜBİTAK ARDEB 1001 programı, üniversite ve araştırma kurumlarındaki araştırmacıların bilimsel ve teknolojik araştırma projelerini destekleyen programdır. Başvuru formunda iş paketleri ayrıca bir iş-zaman çizelgesi ve risk yönetimi tablosuyla ilişkilendirilir.

## 3. Birinci örnek: sistem çağrısı verisiyle anomali tespiti

### 3.1 Öğrencinin yazdığı ilk iş paketi

Birinci öğrencinin grubu, Linux sistem çağrılarından oluşan ADFA-LD veri setiyle anomali (saldırı) tespiti yapan bir proje önermektedir. Ekrandaki ilk İP tablosu şöyledir (ekrandan, 00:10:00, 00:15:00):

| Alan | İçerik |
|---|---|
| İP No | 1 |
| İP Adı | Veri Seti Çalışması ve Model Oluşturulması |
| İP Hedefi | ADFA-LD veri setinin çalışılıp ve bu çalışmanın sonucunda başarısı en az %80 olan bir model oluşturulması |
| Görevler | 1. Bu veri seti ile yapılan geçmiş çalışmaların araştırılması; 2. Veri seti kullanılarak bir anomali modeli oluşturulması |
| Başarı Ölçütü | Oluşturulacak modelin en az %80 başarı elde etmesi |
| Ara Çıktılar | 1. Anomali modeli ve model yazılımı; 2. Modelin başarı sonucu ve kullanılan başarı metrikleri |

Öğrencinin anlatımına göre veri setinde (öğrencinin hatırladığı kadarıyla zararlı) sistem çağrıları vardır. Amaç, doğru girdi verildiğinde "bu bir anomalidir ya da değildir" çıktısını veren bir model elde etmektir. Model kullanılabilir olsun diye en az %80 başarı hedeflenmiştir. Öğrencinin sorusu: bu bir risk oluşturuyor, %80'in altında kalırsak ne yapacağız?

### 3.2 Hocanın değerlendirmesi

**Risk planı.** %80'i tutturamamak, yani hedefe ulaşamamak bir risktir ve bu durumda ne yapılacağı risk planında açıklanmalıdır.

**Başarının tanımı.** "Başarı" derken doğruluktan (accuracy) mı, başka bir şeyden mi söz edildiği belli değildir. Hedefte yazılsa bile başarı ölçütünde bunun daha açık belirtilmesinde fayda vardır.

**İP'nin kapsamı.** Hocaya göre veri seti çalışması ile model oluşturmanın aynı İP'de olması biraz değişiktir. Elde hazır bir veri seti vardır; bunun üzerinde bir şey yapılacak mı (yeni veri eklenecek mi), yoksa doğrudan alınıp kullanılacak mı? Doğrudan kullanılacaksa ikisinin aynı iş paketinde olması uygundur; bu karar grubundur. Hoca, söylediklerinin bir kısmının varsayımsal olduğunu da hatırlatır.

**Görevin içeriği.** Asıl sabit olan nokta şudur: bir uygulamanın bir sistem çağrısı dizisinin mi, yoksa bütün çağrılarının mı zararlı olup olmadığı söylenecek? Yapılmak istenen şey tariflenmelidir. "Model oluşturulması" deniyorsa hangi model, neyle, ne şekilde oluşturulacağı anlatılmalıdır.

Hocanın (varsayımsal olarak verdiği) örnek gerekçe şöyle kurulur:

- Literatüre bakıldığında bu problem için şu ve şu yöntemlerle model kurulmuş, en yüksek başarıyı şu vermiş; ya da benzer bir problem için şu kullanılmış.
- Sistem çağrıları birbirinden bağımsız yapılan işler değildir; aralarında bir sıra (sekans) vardır. Belli durumlar (state) vardır ve bu durumlardan başka durumlara geçilir.
- Böyle bir yapı aranıyorsa ve benzer bir problemi çözmek için gizli Markov modeli (Hidden Markov Model) kullanılmışsa, "biz de bunu kullanmak istiyoruz, burada bunu deneyeceğiz" denebilir.
- Başarının %80'in üstünde olması beklenir, çünkü diğer çalışmalarda böyle sonuçlar çıkmıştır.
- %80'in altında kalırsak alternatif olarak şu yöntemi de denemek istiyoruz.

> **Hocanın vurgusu:** İş paketinde yalnız "model oluşturacağız" deyip geçmek çok yüzeysel ve yavan kalır.

> **Ek bilgi (derste anlatılmadı):** Gizli Markov modeli, gözlenemeyen (gizli) durumlar arasında olasılıksal geçişler olduğunu ve her durumun gözlenen sembolleri belirli olasılıklarla ürettiğini varsayan bir dizi modelidir. Bu yüzden ses, metin ve sistem çağrısı dizileri gibi sıralı verilerde sık kullanılır.

## 4. Veri toplamanın sistematiği

### 4.1 Öğrencinin ikinci iş paketi

Öğrencinin ikinci İP'si şöyledir (ekrandan, 00:20:00):

| Alan | İçerik |
|---|---|
| İP No | 2 |
| İP Adı | Bir Linux uygulamasının yaptığı sistem çağrılarının modele input olarak verilecek bir formata getirilmesi |
| İP Hedefi | (boş) |
| Görevler | 1. User space uygulamalarının yaptığı sistem çağrılarının elde edilebilmesi; 2. Bu sistem çağrılarının veri setindeki sistem çağrısı id'leri ile eşleştirilmesi |
| Başarı Ölçütü | (formun açıklama metni duruyor, henüz doldurulmamış) |

Öğrencinin düşüncesi şudur: bir uygulama strace ile çalıştırılınca yaptığı sistem çağrıları elde edilir. Modelin seçildiği ve nasıl girdi aldığının bilindiği varsayılırsa, strace çıktısındaki her çağrının veri setindeki kimliklerle eşleştirilip bir girdi dizisine dönüştürülmesi gerekir; bu da bir iş paketidir.

> **Ek bilgi (derste anlatılmadı):** strace, Linux'ta bir sürecin yaptığı sistem çağrılarını ve sinyalleri izleyip kaydeden bir araçtır. Her satırda çağrının adı, argümanları ve dönüş değeri görünür; `-f` seçeneğiyle alt süreçler ve iş parçacıkları da izlenir.

### 4.2 Hocanın eleştirisi: uygulamanın farklı durumları

Hoca bir sıkıntıya dikkat çeker: strace sana sistem çağrılarını söyler, ama uygulamanın nasıl çalıştığını (hangi durumda olduğunu) belirlemezsin. Bunu bir web sunucusu örneğiyle açıklar. Web sunucusunda doğrudan bir kullanıcı etkileşimi yoktur; dışarıdan bir istek gelir, karşılanır, cevap üretilir ve isteğin içeriğine göre belli dosyalara erişilir. Sunucuya hiç istek gelmezse kaydedilecek bir çağrı da yoktur. Ama bir web sayfasına tıklandığında, sayfada belki yüzlerce dosya vardır; bunlara erişirken yapılan çağrıların sayısı, miktarı ve sırası, daha basit bir yere yapılan erişimde oluşan çağrılardan farklıdır.

Tarayıcı da benzer bir örnektir: yeni bir sekme açıp var olan bir sayfaya gitmekle var olmayan bir sayfaya gitmek farklı çağrılar üretir; sayfaların içeriğine göre yapılan çağrılar değişir. Kullanıcı girdisi olan uygulamalar düz bir akış izlemez.

Bu yüzden hocaya göre yalnız strace çıktısını modele uygun biçime getirmek yetmez. Bir uygulamanın farklı durumlarda nasıl davrandığını toplayabilecek strace kayıtlarına ihtiyaç vardır. Bunun için bir yapı, bir sistematik, örneğin bir sandbox kurulmalıdır.

> **Hocanın vurgusu:** strace ile toplanan bilgiyi sisteme vermek için gerekenler bir iş paketidir (buradaki İP 2). Ama strace ile bilgi toplamayla ilgili de işi otomatik hâle getiren bir yapı kurmak, bir formalizasyon yapmak gerekir; bunun için de ayrı bir iş paketi olmalıdır.

**Soru:** Tarayıcıdaki sekmelerin her biri ayrı bir iş parçacığı (thread) olarak çalışıyor. Her iş parçacığını ayrı bir sistem çağrısı dizisi olarak mı ele almalıyız? Örneğin sekmeye tıklandığı anı başlangıç alıp bunu farklı bir iş gibi mi varsaymalıyız?

**Cevap:** Hangi tarayıcı olduğuna göre değişir, ama genelde arayüz için, eklentiler için, ayrıştırıcı (parser) için vb. ayrı birimler vardır. Hangisinin nerede ne yaptığını değerlendirirken bunlar bütün olarak da, ayrı ayrı da düşünülebilir. Hâlihazırda sistem çağrılarıyla ilgili bir veri seti kullanılıyorsa, veri setini hazırlayanların nasıl yaptığına bakıp ona göre karar vermek bir yöntemdir: bir sürece ait bütün iş parçacıklarının çağrılarını ayrı ayrı mı tutmuşlar, hepsini bir arada mı?

Öğrenci, hatırladığı kadarıyla veri setinde bir uygulamanın bütün sistem çağrılarının tek bir dizi olarak verildiğini, farklı iş parçacıklarına ayrılmadığını söyler.

## 5. Proje sorusu ile proje yazımı sorusu arasındaki fark

Öğrenci bir iş paketi daha soracakken hoca bir ayrım yapar. Bu derste beklediği sorular proje yazımıyla ilgili sorulardır: "iş paketinin şurasına şunu yazdık, uygun mu?", "%80 yazmamız uygun mu?" gibi. Öğrencinin soruları ise giderek projenin nasıl yapılacağına kaymaktadır. Hoca bunları bir yere kadar konuşabileceklerini, ama asıl beklediğinin önerinin yazımıyla ilgili kısım olduğunu belirtir.

## 6. İkinci örnek: acil çağrıların otomatik yönlendirilmesi

### 6.1 Projenin fikri

İkinci öğrencinin grubu, 112 acil çağrı merkezine gelen aramaları analiz edip konusuna göre doğru birime ya da operatöre yönlendiren bir sistem önermektedir. Öğrencinin anlatımına göre şu an çağrıları ilk karşılayan bir ekip vardır; bu ekip yalnız çağrının ne tür olduğunu öğrenip uygun ekibe aktarır. Proje bunu otomatik yapmayı ve arayanın konuşmasından bilgileri (örneğin yangın ihbarında adresi) çıkarıp arkadaki operatöre otomatik iletmeyi amaçlar. Böylece daha az hata, daha hızlı cevap, sonradan işlenebilecek raporlar ve daha az personelle aynı işin yapılması hedeflenir.

### 6.2 Formdaki amaç ve hedefler

Formun "1.2. Amaç ve Hedefler" bölümünün açıklaması: proje önerisinin amacı ve hedefleri açık, ölçülebilir, gerçekçi ve proje süresince ulaşılabilir nitelikte olacak şekilde yazılır (ekrandan, 00:25:00). Öğrencinin maddeleri (ekrandan, 00:25:00, 00:30:00):

Amaç:

- Arayan kişinin konuşmasındaki kişisel bilgilerin çıkarılması
- Arama sebebi olan konunun tespiti ve aramanın ilgili birime yönlendirilmesi
- Çağrıların otomatize edilmesi

Hedef:

- %67'lik sahte aramaları %X'e indirmek
- İnsan operatör sayısını %50 azaltmak
- Afet, savaş gibi olağanüstü durumlarda cevapsız çağrı bırakmamak
- Saatlik çözümlenen çağrı sayısını %X artırmak
- Çağrının konusunun tespitini A saniyeden B saniyeye düşürmek

Öğrenci, hedeflerin doğrudan oran içeren somut maddeler olması gerektiğini konuştuklarını, örneğin bir operatörün 30 saniyede yaptığı konu tespitini 5 saniyeye düşürmeyi hedeflediklerini söyler.

### 6.3 Hocanın değerlendirmesi

Hoca maddeleri genel olarak uygun bulur; tek itirazı üçüncü hedef maddesinedir: "Afet, savaş gibi olağanüstü durumlarda cevapsız çağrı bırakmamak." Bu bir amaç olabilir, ama teknik olarak mümkün olmayabilir. Ayrıca şu sorular cevapsızdır: şu anki cevapsız çağrı sayısı biliniyor mu? Afet durumunda cevapsız çağrı miktarı biliniyor mu? Genel çağrılar içinde ne kadarı cevapsız kalıyor? Bu bilinirse hedef, bu oranı azaltmak olarak yazılabilir.

Hoca mantığı da açıklar: konuşmadan bilgi çıkarılıp normalde sorularla elde edilecek bilgiler otomatik dolduruluyorsa süreç zaten hızlanır; hızlanınca cevaplanabilen çağrı sayısı artar ve cevapsız çağrı azalır. Ama sıfır cevapsız çağrı her zaman sağlanamaz:

- Biri 112'yi arar, "lütfen bekleyin" denir, kişi hemen kapatır; bu da cevapsız çağrıdır.
- Küçük bir depremde bile GSM hatlarının çöktüğü, hiçbir hattın doğru düzgün çalışmadığı görülmüştür; zaten ulaşılamaz.
- Saldırı gibi özel durumlarda herkes aynı anda aramaya başlar, yığılma çok fazla olur ve yine cevapsız çağrı kalır.

> **Hocanın vurgusu:** Bu madde açık ve ölçülebilir değildir, hedef tanımına uymaz. Ya farklı biçimde formüle edilmeli ya da hiç yazılmamalıdır. İddialı bir maddedir.

Öğrenci asıl kastettiğinin belirli bir sürede cevaplanabilen çağrı sayısını artırmak olduğunu açıklar: örneğin 200 operatör varken aynı anda 500 çağrı geldiğinde cevaplanamayan çağrılar kalmaktadır; otomasyonla çok daha fazla çağrıyı karşılayabilecek bir düzene geçmek hedeflenmektedir. Hoca bunun yerine böyle bir maddenin yazılabileceğini onaylar.

## Örnek Sorular

**Soru 1** (ekrandan, 00:10:00; derste sözlü, 00:10:12): Bir iş paketinin hedefi ve başarı ölçütü "ADFA-LD veri setiyle başarısı en az %80 olan bir model oluşturulması" olarak yazılmıştır. Bu ifade uygun mudur, %80'in altında kalınırsa ne yapılır?

> **Cevap (derste verildi):** "Başarı"nın hangi metrikle ölçüldüğü (doğruluk vb.) başarı ölçütünde açıkça tanımlanmalıdır. %80'in tutturulamaması bir risktir; bu durumda ne yapılacağı (ör. denenecek alternatif yöntem) risk planında yazılır. Ayrıca "model oluşturulması" yerine hangi modelin, literatüre dayanan hangi gerekçeyle ve nasıl kurulacağı anlatılmalıdır.

**Soru 2** (ekrandan, 00:20:00; derste sözlü, 00:15:05): "Bir Linux uygulamasının sistem çağrılarının modele girdi olacak formata getirilmesi (strace çıktısının veri setindeki çağrı kimlikleriyle eşleştirilmesi)" ayrı bir iş paketi olabilir mi?

> **Cevap (derste verildi):** Olabilir, ama yeterli değildir. Uygulamalar farklı girdilerde farklı çağrı dizileri ürettiği için, uygulamanın farklı durumlardaki davranışını strace ile toplayan otomatik ve sistematik bir düzen (sandbox vb.) kurmak ayrı bir iş paketi olarak eklenmelidir.

**Soru 3** (derste sözlü, 00:19:28): Tarayıcıdaki her sekme ayrı bir iş parçacığıysa, her iş parçacığı ayrı bir sistem çağrısı dizisi olarak mı ele alınmalıdır?

> **Cevap (derste verildi):** İkisi de mümkündür (süreç bütün olarak ya da iş parçacıkları ayrı ayrı). Kullanılan veri setini hazırlayanların çağrıları nasıl tuttuğuna bakıp ona göre karar vermek bir yöntemdir.

**Soru 4** (ekrandan, 00:25:00; derste sözlü, 00:27:26): Bir acil çağrı projesinin hedefleri arasında "afet, savaş gibi olağanüstü durumlarda cevapsız çağrı bırakmamak" maddesi uygun mudur?

> **Cevap (derste verildi):** Uygun değildir: açık ve ölçülebilir değildir, teknik olarak da garanti edilemez (arayanın beklemeden kapatması, hatların çökmesi, ani yığılma). Mevcut cevapsız çağrı oranı biliniyorsa onu belirli bir oranda azaltmak ya da birim zamanda cevaplanan çağrı sayısını artırmak gibi ölçülebilir bir hedefle değiştirilmeli ya da çıkarılmalıdır.

## Dersin Toparlaması

Bu oturumda proje önerisi formunun iki bölümü gerçek taslaklar üzerinden ele alındı. İş paketlerinde her İP'nin hedefinin, görevlerinin, başarı ölçütünün ve ara çıktılarının somut ve ölçülebilir yazılması gerektiği; "başarı"nın metriğiyle tanımlanması, hedef tutmazsa yapılacakların risk planına konması ve yöntem seçiminin literatüre dayanarak gerekçelendirilmesi gerektiği görüldü. Sistem çağrısı örneği, veri toplamanın kendisinin de sistematik bir iş paketi olabileceğini gösterdi.

Amaç ve hedefler bölümünde ise hedeflerin açık, ölçülebilir, gerçekçi ve ulaşılabilir olması gerektiği vurgulandı. Sayısal değişim içeren maddeler (oran, süre, operatör sayısı) bu tanıma uyarken, "hiç cevapsız çağrı bırakmamak" gibi garanti edilemeyen ve ölçülemeyen bir madde yeniden yazılmalı ya da çıkarılmalıdır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
