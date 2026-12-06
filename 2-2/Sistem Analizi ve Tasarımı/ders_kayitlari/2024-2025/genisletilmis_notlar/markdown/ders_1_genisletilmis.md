# Ders 1 Genişletilmiş Notu: Gereksinim Analizi, Kullanım Senaryosu Modellemesi ve Bilgi Toplama Yöntemleri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin planı ve gereksinim analizinin yeri
- 2. Gereksinim analizinin tanımı ve çıktıları
- 3. Gereksinim analizine başlarken ve mevcut sistemin analizi
- 4. Sistem analizi yöntemleri, SRS ve tanımlama aşaması
- 5. İdari incelemede önemli noktalar
- 6. İş analizi ve kullanım senaryosu modellemesi
- 7. Aktörler, senaryolar ve semboller
- 8. Örnek diyagram: servis takip sistemi
- 9. Kullanım senaryosu belgesi
- 10. Senaryolar arası ilişkiler
- 11. Sözleşmeler (contracts)
- 12. Bilgi toplama yöntemleri
- 13. Kişisel görüşme: yapılandırılmış ve yapılandırılmamış görüşme
- 14. Anket yöntemi
- 15. İş gereksinimleri dokümanı (BRD)
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin planı ve gereksinim analizinin yeri

Önceki derslerde bir bilgi sistemi geliştirme sürecinin ön inceleme ve fizibilite safhaları tamamlanmıştı. Bu dersle birlikte sıradaki safhaya, gereksinim analizine geçildi. Hoca gereksinim analizinin genellikle iki aşamadan oluştuğunu söyledi:

- İş analizi (business requirements): problemin ne olduğunun anlaşıldığı aşama. Modellemesi için en yaygın yöntem kullanım senaryosu (use case) modellemesidir. Bu aşamada bilginin nasıl toplanacağı, özellikle bir işletmede var olan sistemin nasıl inceleneceği de ele alınır.
- İşlevsel çözümleme (functional specification): iş tarafındaki dilin ve yapılması gerekenlerin teknik tarafa nasıl tercüme edileceğinin belirlendiği aşama.

Dersin slaytında bu derste işlenecek başlıklar şöyle verildi (ekrandan, 00:05:00): Gereksinim Analizi, İş Analizi, Kullanım Senaryoları, Bilgi Toplama Yöntemleri. İşlevsel çözümleme bir sonraki derse bırakıldı.

## 2. Gereksinim analizinin tanımı ve çıktıları

Gereksinim analizi, bilgi sistemi geliştirme sürecinde fizibiliteden sonra gelen fazdır. Bu fazda şu sorulara cevap aranır: Problem nedir? Bu problemin çözümleri nelerdir, yani nasıl çözebiliriz? Oluşturacağımız sistem nasıl çalışacak?

Önce problemin ne olduğu anlaşılmaya çalışılır; iş analizi tam olarak bu safhadır. Sonra işlevsel çözümleme gelir: iş tarafındaki ihtiyaçlar teknik tarafa tercüme edilir ve çözümler oluşturulur. Problemi en uygun şekilde çözen ve çalışan bir bilgi sistemi için hangi ana öğelerin olması gerektiği ve bu öğelerin hangi işlevleri yerine getireceği ayrıntılarıyla bu safhada tanımlanır. Bilgi kaynakları (nerelerden bilgi toplanacağı) ve bilgi sisteminin ihtiyaçları da bu safhada belirlenir.

Fazın sonunda üretilen çıktılar şunlardır:

- Gereksinimler: kullanıcının sistemdeki bütün ihtiyaçları.
- Varsa mevcut sistemin analizi: mevcut sistem ne durumda?
- Bir çözüm önerisi taslağı (özellikle ikinci aşamada) ve en uygun çözümün değerlendirmesi.
- Yeni bir sistem geliştirmeye ihtiyaç olmadığı görülürse, var olan sistemin nasıl iyileştirilebileceğine dair öneriler.

Son madde önemlidir: her zaman yepyeni bir sistem geliştirmek gerekmeyebilir. Mevcut sistemin birkaç modifikasyonla iyileştirilebileceğinin görülmesi de bir gereksinim analizi çıktısıdır.

## 3. Gereksinim analizine başlarken ve mevcut sistemin analizi

### 3.1 Öncelikle yapılacaklar

Slaytta gereksinim analizine başlarken yapılacaklar şöyle sıralandı (ekrandan, 00:10:00):

- Fizibilite raporları gözden geçirilmeli
- Tüm teknik terimler incelenmeli
- Ayrıntılı inceleme planı yapılmalı
- Proje grubunun görev dağılımı yapılmalı (Gantt)
- Denetleme mekanizması kurulmalı

Fizibilite raporları önceki hafta oluşturulmuştu: alternatifleriyle birlikte çözüme katkı sağlama potansiyeli yüksek çözümler teknik, sosyal, yasal, zaman ve ekonomik fizibilite açılarından bir araya getirilmişti. Bu raporlar mutlaka gözden geçirilir. Yönetim açısından bir ayrıntılı inceleme planı yapılır.

Görev dağılımı zaman fizibilitesinde yapılmıştı. Ancak analizle birlikte bütün gereksinimler ortaya çıktığında Gantt diyagramındaki iş kırılım yapısı değişebilir. Değişince Gantt diyagramı ve görev dağılımı da güncellenir. Son olarak geri besleme açısından bir denetleme mekanizması kurulur: bir iş yapılıp bir çıktı üretildiğinde bu çıktının doğruluğunun nasıl kanıtlanacağı belirlenmelidir.

### 3.2 Mevcut sistemin analizi

Varsa mevcut sistemin de analizi yapılır. Bunun için sistemin nasıl çalıştığı ve bu çalışmanın neye mal olduğu anlaşılmalıdır. Hoca, sistem analistinin pek çok özelliği olması gerektiğini önceki derslerde söylediğini hatırlattı; analist mevcut sistemi incelerken şu soruların cevabını çıkarır:

- Hangi bilgi kaynakları var?
- Hangi donanım ve yazılımlar kullanılıyor?
- Bilgi sistemindeki işlemlerde hangi bilgiler kullanılıyor; bunların hacimleri, miktarları, boyutları ne kadar?
- Sistemin içiyle ve dışıyla olan bilgi etkileşimleri neler?
- Sistemin döngüleri ve süreleri neler? Öğrenci bilgi sistemi örneğinde güz, bahar ve yaz dönemleri birer döngüdür.
- Arşivleme için ne kullanılıyor, araçları neler?
- Hangi raporlar oluşturuluyor, formatları neler?
- Bilgi sisteminin tarafları, yani çalışan personel kimler?
- Mevcut sistemin maliyetleri neler?

Mevcut sistemin durumu analizin başında mutlaka özetlenir. Böylece geliştirilecek sistemin farkları ya da ekleri açıkça ortaya çıkar; ya da yeni bir sistem geliştirmek yerine birkaç güncellemeyle mevcut sistemle devam edilmesine karar verilebilir.

## 4. Sistem analizi yöntemleri, SRS ve tanımlama aşaması

### 4.1 Akış diyagramları ya da prototip

Sistem analizi safhasında genellikle iki yöntem kullanılır (ekrandan, 00:15:00):

- Gereksinimler önceden müşteri ile saptanırsa **akış diyagramları gösterimi**: bilişim alanı (bilgi sisteminin hizmet ettiği alan), işlevler, ara birimler (farklı sistemlerle ve insanla etkileşim noktaları) ve kabul kriterleri (işin doğru yapılıp yapılmadığına nasıl karar verileceği) belirlenip diyagramlarla, iş akışı şeklinde gösterilir.
- Gereksinimler önceden saptanmazsa **prototip** oluşturulur: prototip üzerinden müşteri ile tartışılarak gereksinimler kararlaştırılır.

Müşteri gereksinimlerini doğru veremiyorsa analistin oturup bir iş akışı çıkarması beklenemez. Gereksinimler proje ilerledikçe yavaş yavaş ortaya çıkacaksa bir prototip oluşturup onu güncelleyerek ve büyüterek ilerlemek daha doğru bir sistem analizi yöntemidir.

> **Hocanın vurgusu:** İki yol var: gereksinimler biliniyorsa iş akış diyagramları yapılır, bilinmiyorsa prototip oluşturulur.

### 4.2 SRS belgesi ve tanımlama aşaması

Gereksinim analizinin birkaç çıktısı vardır ama temel çıktı SRS denen belgedir. Bu belge, analist başta olmak üzere müşteriyle ortak çalışılarak sistemdeki bütün gereksinimlerin ortaya konduğu bir dokümandır. Hoca buna aynı zamanda sistemin prototipi de denebileceğini söyledi.

> **Ders sonrası not:** Hoca SRS kısaltmasını dersin başında "System Requirement Specification" (sistem gereksinimleri spesifikasyonu), dersin sonunda ve akış anlatımında "Software Requirement Specification" (yazılım gereksinimleri spesifikasyonu) olarak kullandı. Yazılım mühendisliğinde SRS kısaltması büyük olasılıkla en yaygın olarak "Software Requirements Specification" için kullanılır.

SRS ile birlikte bir sistem geliştirme planı oluşturulur ve plan spesifikasyonla birlikte gözden geçirilir; takvimde güncellenmesi gereken işler varsa Gantt diyagramına geri dönülür. Yani sistem geliştirme planı ve sistem analizi iç içe yürütülür. Bu aşamada bilgi sisteminin hangi işlevlere sahip olacağı, hangi gereksinimleri karşılayıp onlara çözüm üreteceği tanımlandığı için bu aşamaya **tanımlama aşaması** adı verilir.

### 4.3 Gereksinim analizinin akışı

Hoca ders kitabında yer alan bir akış diyagramını anlattı. Altyazıdan kurulan akış şöyledir:

```text
Fizibilite (konu, kaynaklar, yapılabilirlik, zamanlama tespiti)
  -> Plan / yol haritası
  -> İdari inceleme: revize edilir ya da kabul edilir
  -> Kabul edildiyse:
       Gereksinimler biliniyor mu?
         Evet  -> iş akışları ile gösterim -> SRS beslenir
         Hayır -> prototip model -> gereksinimler ortaya çıkarılır
  -> Gereksinimler teknik incelemeden geçer
       gerekiyorsa revize edilir; bilinen gereksinimler SRS'e eklenir
  -> SRS tamamlanınca: yazılım planı ile karşılaştırılır
       Uyuşuyorsa -> gereksinimler bulunmuş ve tanımlanmıştır -> Tasarım
       Uyuşmuyorsa -> ilgili kısım (plan ya da gereksinimler) revize edilir
```

<!-- BELİRSİZ: kitaptaki akış diyagramının karesi yok; kutu adları ve okların yönü altyazıdan kuruldu -->

Bu revizyon döngüsünün amacı, tasarıma doğru analiz modelinin ve doğru çıktıların girdi olarak verilmesini sağlamaktır.

## 5. İdari incelemede önemli noktalar

Akıştaki idari inceleme, bilgi sisteminin idare açısından bazı sorulara cevap verebiliyor olmasını ister. Slayttaki sorular (ekrandan, 00:20:00) ve hocanın açıklamaları şöyledir:

- **İhtiyaçlar, işletmenin genel stratejileriyle uyumlu mu?** Belirlenen gereksinimler işletmenin beklentileri çerçevesinde mi, yoksa başka bir yöne mi gidiyor?
- **Kararlarda bilgi/deneyim ve öngörü birlikte kullanıldı mı?** Öngörü (foresight) ileriye yönelik bir projeksiyondur. Bilgi sisteminin yaşam süresi düşünüldüğünde yalnız günü kurtaran değil, ileriyi de düşünen çözümler gerekir.
- **Çekişen gereksinimlerden hangisi daha çok fayda sağlar?** Çakışan gereksinimler arasında seçim yapılır: kâr hangisinden daha çok gelir, verim hangisiyle daha çok artar?
- **Yeni çözümün somut mali faydası nedir?** Ekonomik fizibiliteden beslenerek tartışılır.
- **Organizasyonda değişiklik (-/+) olasılığı nedir?** Değişiklik zaman, hız, sistem ya da kaynak gereksinimi ve insan gücü açısından olumlu ya da olumsuz olabilir. Örneğin sistem işleri hızlandırıp verimi artırırken daha fazla personel gerektirebilir ya da personel ihtiyacını azaltabilir; artı ve eksiler değerlendirilir.
- **Hızlı/ayrıntılı raporlama yapılıyor mu?** Raporlama yönetim için her zaman önemlidir; rapor çıktıları ihtiyaç olarak çalışılmış olmalıdır.
- **Bilgi akışı/güncelleme planlı mı?** Yasal fizibilitede kişisel verilerin korunması konusu ele alınmıştı; örneğin müşterinin verisinin silinmesini talep edebilmesi gibi durumların planlanmış olması gerekir.
- **Yeni çözüm mevcuttan somut biçimde iyi/hızlı mı?**
- **Teknolojiler bilginin hacmiyle uyumlu mu?** Seçilen teknoloji bilginin hacmi ve artma potansiyeliyle uyumlu olmalıdır.
- **Kullanıcı etkileşimi / veri organizasyonu düzgün mü?** Kullanıcılar sistemi kabul edip düzgün kullanacak ve fayda sağlayacak mı? Arka taraftaki veri katmanı düzgün organize edilmiş mi?

Analiz modeli bu noktaları iyi karşılıyorsa yönetim ve üst yönetim açısından iyi bir analizdir; eksikler varsa idare revizyon ister.

## 6. İş analizi ve kullanım senaryosu modellemesi

### 6.1 İş analizinin amacı

Gereksinim analizinin ilk safhası olan iş analizinde problemin ne olduğu ve onu çözmek için nelerin gerektiği ortaya çıkarılır: hangi faaliyetler, hangi işlevler, hangi senaryolar ve hangi roller gereklidir?

Hoca çevik süreçlerde kullanım senaryoları yerine kullanıcı hikâyelerinin (user story) de kullanıldığını, ancak bu dersin temel süreci anlatması nedeniyle o tarafa girilmeyeceğini söyledi. Çevik süreçlerde iş analizinin nasıl yapıldığı 4. sınıftaki çevik yazılım geliştirme dersinin konusudur. Bu derste iş analizi, iş modellemesi ve problemin parçalarını ifade etme kullanım senaryoları üzerinden yapılacaktır.

### 6.2 Kullanım senaryosu modellemesi nedir?

Kullanım senaryosu modellemesi, problemin ne olduğunu ve onu çözmek için hangi akışlara, parçalara, işlevlere, yani hangi senaryolara ihtiyaç duyulduğunu bulup ortaya çıkaran modellemedir. Slayttaki tanımlar şöyledir (ekrandan, 00:25:00):

- Kullanım senaryosu diyagramı, kullanıcının bakış açısından sistemin fonksiyonel çözümlemesini tanımlar.
- Sistemin ihtiyaçlarını yerine getirmek için gereken davranışlar için kullanılır.
- Aktörler: kullanıcılar, dış sistemler, fiziksel çevre etmenleri, ...
- Senaryolar: bir olay akışı şeklinde sistemce sağlanan fonksiyonellik. Ön koşulları ve son koşulları, senaryo, birincil ve ilgili aktörleri olmalıdır.

Modellemenin sonucunda iki tür çıktı oluşur:

- Genellikle çok büyük olmayan sistemlerde bir tane **kullanım senaryosu diyagramı**. Bu çok basit bir diyagramdır. Amacı iş tarafıyla gereksinim analistinin daha rahat konuşmasını, iki tarafın birbirini daha iyi anlamasını sağlamaktır.
- Diyagramdaki her senaryo için bir **kullanım senaryosu belgesi** (form). Böylece işin parçaları, senaryoları ve bu senaryoların nasıl çalışıp sonuç ürettiği ifade edilir. Yani bir diyagram ve ona bağlı n senaryo için n tane rapor çıkar.

Modellemede sistem kapalı kutu gibi düşünülür. Kullanıcı açısından bakılır: karşımda bir bilgi sistemi var, çalışıyor ve ben ondan hizmet alacağım. Hangi hizmetleri alacağım, sistemin fonksiyonları ne olacak? Sistem, gereksinimleri yerine getirmek için hangi davranışları sergilemeli? Kullanım senaryosu modellemesi bu fonksiyonel çözümlemeyi tanımlamak için yapılır.

## 7. Aktörler, senaryolar ve semboller

### 7.1 Senaryo ve aktör benzetmesi

Kullanım senaryolarında iki temel bileşen vardır: senaryolar ve aktörler. Hoca terimlerin nereden geldiğini şöyle açıkladı: senaryo; sinema, tiyatro gibi sanatların metnidir, repliklerin bütünüdür, bir olay akışıdır. Senaryo varsa onu oynayacak, işletecek aktörlere de ihtiyaç vardır. Kullanım senaryosu modellemesi bu terimleri aynen almıştır.

Senaryo, sistemin sağladığı işlevlerin bir olay akışı, iş akışı şeklinde ifade edilmesidir. Bir senaryonun:

- Ön koşulları olabilir: bunlar olmazsa senaryo işlemez.
- Son koşulları olabilir: senaryo bitince bunların olması garanti edilir.
- Ana senaryosu, yani akışı olmalıdır.
- En az bir birinci aktörü (başrol oyuncusu) olmalıdır; çoğunlukla ona destek olan ilgili aktörler de yer alır.

Bir senaryonun aktörü bilgi sisteminin kullanıcıları, bilgi sistemiyle etkileşime geçen dış sistemler ya da fiziksel çevredeki çeşitli etmenler olabilir. Aktörün insan olması gerekmez; cansız varlıklar, sistemler, hatta fiziksel varlıklar da aktör olabilir.

### 7.2 Semboller

Kullanım senaryosu diyagramında dört şekil vardır (ekrandan, 00:30:00):

| Sembol | Anlamı |
|---|---|
| Çöp adam | Aktör |
| Çizgi | İlişkiler |
| Elips | Kullanım senaryosu |
| Dikdörtgen | Sistem |

Aktörün çöp adamla gösterilmesinin bir nedeni, analistin müşterinin yanında kâğıt üzerinde hızlıca çizebilmesidir. Senaryolar elipslerle gösterilir ve içine senaryonun adı yazılır. Aktörler senaryolara çizgilerle, gerektiğinde oklu çizgilerle bağlanır. Bunların dışında çeşitli bağlantı tipleri için kesikli oklar da kullanılır. İstenirse sistemin sınırları, yani modellenen sistemin tamamı bir dikdörtgen içine alınarak gösterilir.

## 8. Örnek diyagram: servis takip sistemi

### 8.1 Diyagramın okunması

Slayttaki örnek kullanım senaryosu diyagramı şöyledir (ekrandan, 00:35:00). Slaytta "Aktörler insan olmak zorunda değildir", "Aktörler ve sistem etkileşimini gösterir", "Burada üç senaryo mevcuttur" notları vardır.

| Aktör | Bağlı olduğu senaryo(lar) |
|---|---|
| GPS System | Report location |
| Operator | Find arrival times, Report error |

Sistem sınırının içinde üç elips vardır: "Report location", "Find arrival times", "Report error". Yani sistem üç senaryoyu işlevsellik olarak yerine getirir. Operatör bir insandır; ekran üzerinden varış zamanlarını bulabileceği ve hataları raporlayacağı senaryoları işletir. Bunu operatör aktörünün bu iki elipse çizgiyle bağlanmasından anlarız. GPS sistemi ise "Report location" senaryosuna bağlıdır.

### 8.2 Hocanın yorumu: öğrenci servisi takip uygulaması

Hoca diyagramı bir öğrenci servisi takip uygulaması olarak yorumladı. Araçlarda GPS sistemi vardır ve periyodik olarak "ben buradayım" diyerek coğrafi koordinatlarını gönderir. Sistem bu veriyle bir şeyler yapmalıdır; bu yüzden konumun bildirildiği "Report location" senaryosu tanımlanmış ve aktörü GPS sistemi olarak belirlenmiştir. Ana veri buradan gelir.

Operatör, araçların kampüse tahmini geliş zamanlarını hesaplatabilir. Büyük olasılıkla konum bilgileri bir yerde depolanacak, kampüsün konumu zaten bellidir; aradaki mesafe ortalama hıza bölünerek bir tahmini varış zamanı (estimated time of arrival, ETA) bulunur. Hata durumunda raporlama ayrı bir işlevselliktir.

Hoca slaytın üzerine bir harita çizdi (ekrandan, 00:35:00): kampüs ve iki servis aracı, araçların koordinatları $(x_1, y_1)$ ve $(x_2, y_2)$. Operatör koordinatları ve en kısa rotayı biliyorsa yolun uzunluğunu ortalama hıza bölerek bir araç için örneğin 12 dakika, diğeri için 18 dakika diyebilir. Ama bunun için konumu almak, yolun mesafesini bilmek, hıza bölmek gibi pek çok işlem gerekir.

Sistem bunu bir harita servisinin API'si üzerinden alıyorsa durum değişir: servis iki koordinatı ve kampüsü alıp tahmini geliş sürelerini söyler. Yolda kaza olmuşsa aracı başka bir yoldan getirebilir; örneğin bir araç için 11 dakika, yolu kapalı olan diğer araç için 18 yerine 25 dakika verebilir. Bu durumda "Find arrival times" için yeni bir aktöre ihtiyaç olur: harita servisi. Bu servis analiz modelinde aktör olarak konur ve "Find arrival times" senaryosuna bağlanır. Böylece müşteriye şu gösterilebilir: araçların geliş zamanlarını operatör ekrandan takip edecek, ama bu iş için harita servisinden süre ve rota alınması gerekiyor.

> **Hocanın vurgusu:** Aktör fiziksel bir sistem (GPS cihazı), tamamen başka bir servis, başka bir bilgi sisteminin çıktısı ya da düz bir insan olabilir. Hepsi aktördür.

### 8.3 Birincil aktör ve destek aktörü

Slayttaki tanımlar şöyledir (ekrandan, 00:40:00):

- **Use-case model:** isteklerin anlaşılıp ifade edilmesini sağlayan bir yöntem.
- **Aktör:** sistemin kullanıcıları (insan, başka sistem veya cihaz). Aktörler hizmet ister ya da verir; yani ilişki iki yönlü olabilir.
- **Birincil aktör:** asıl faydayı sağlayan, işlemleri başlatan kullanıcı.
- **Destek aktörü:** bilgi-destek sağlayan aktör(ler).
- **Senaryo:** anlamlı bir sonuca ulaşmak için aktörle sistem arasında gerçekleşen olaylar zinciri.

Hoca slaytın köşesine "Find arrival times" senaryosunu, bir yanında harita servisi, diğer yanında operatör olacak şekilde çizdi. "Find arrival times" için birincil aktör operatör, destek aktörü harita servisidir.

### 8.4 Senaryolar nasıl yazılır?

Senaryolar "şu lazım, şu özellik var" gibi bir liste halinde yazılmaz. Sistem kapalı bir kutudur; sistemin nasıl davranacağı, nasıl hizmet vereceği ve sorumlulukları aktör-sistem etkileşimleri üzerinden ifade edilir. Bu etkileşimlerin hepsi etken cümlelerle yazılır.

> **Hocanın vurgusu:** Edilgen cümle kullanılmaz. "Rapor hazırlanır", "şu bilgi girilir", "şu hesap yapılır" denirse işi kimin yapacağı belli olmaz. Cümleler özne, nesne ve yüklem içeren etken cümleler olmalıdır.

Senaryolarda "ne" sorusu cevaplanır: problem nedir? "Ben bunu şöyle çözerim" denmez; o yazılım tasarımında yapılacaktır. Kapalı kutu olarak ele alınan sistemin bitmiş ve çalışıyor olduğu varsayılır ve oluşabilecek senaryolar yazılır. Bunun için sistemin sınırları net belirlenmelidir: neler sistemin içinde, neler dışında; neler sistemin sorumluluğunda, neler değil.

## 9. Kullanım senaryosu belgesi

### 9.1 Belgenin bölümleri

Slayttaki "Kullanım Senaryolarında Yer Alan Bilgiler" şöyledir (ekrandan, 00:45:00):

- Önsöz
  - Birincil Aktör
  - İlgililer ve Beklentileri: sistemin çalışmasından etkilenen ve beklentileri olan diğer aktörler. İlk başta doğru tanımlanmazsa sistemin sınırları çizilemez, bazı durumlar unutulabilir.
  - Ön koşullar: senaryonun başlaması için gerekli koşullar.
  - Son koşullar: senaryo tamamlanınca sistemin olacağı durum (ilgililerin beklentileri).
- Ana Başarılı Senaryo: sistemin en doğal çalışma şekli, adım adım yazılır. Koşul-dallanma olmaz. Etken cümlelerle kimin ne yaptığı açık şekilde belirtilir. Üç tipi vardır: kullanıcı-sistem etkileşimi-tetikleme, onaylama, durum değişikliği-bilgi kaydı.
- Alternatif Akış: ana senaryo dışındaki başarılı-başarısız sonuçlara götüren kısım. Şart belli olmalı. Bunlarla tüm amaçlar sağlanmış olur.
- Sıra Dışı Durumlar: hata olunca yapılacaklar.
- Özel istekler: istenen hız, güvenlik vs gibi kalite kısıtları.
- Teknolojik beklentiler: dil-platform vs.

### 9.2 Örnek: "Find arrival times" belgesi

Hoca slaytın köşesine bir A4 sayfası çizerek "Kullanım Senaryosu 1: Find arrival times" belgesini kurdu (ekrandan, 00:45:00):

```text
Kullanım Senaryosu 1: Find arrival times
Önsöz
  Birincil aktör: Operatör
  İlgililer ve beklentileri:
    Harita servisi API'si -> verilen koordinatlar arasındaki
    mesafenin dakika cinsinden ifadesi
  Ön koşullar: (örnek) GPS sisteminin çalışıyor olması
  Son koşullar: servis araçlarının güzergâha bağlı tahmini
    geliş sürelerinin hesaplanmış olması
Ana başarılı senaryo:
  1. ... (etken cümle)
  2. ...
  3. ...
Alternatif akış:
  2a. ... durumunda ... yapılır
  2a1. ...
  2b. ... durumunda ... girdisiyle ... yapılır
Sıra dışı durumlar: ...
Özel istekler: ...
Teknolojik beklentiler: ...
```

Hoca ana başarılı senaryonun adımlarını doldurmadı; yalnız biçimi gösterdi. İlgililer ve beklentileri bölümü destek aktörlerini ve onların ne kattığını içerir. Son koşullar, senaryo bittiğinde sistemin hangi duruma geçeceğini, yani ilgililerin beklentilerinin nasıl karşılanacağını söyler.

Ana başarılı senaryoda aktör-sistem etkileşimleri yer alır ve sistemin en doğal çalışma şekli adım adım ifade edilir; koşul ya da dallanma olmaz. Genel olarak kullanıcı-sistem etkileşimi, sistemin kullanıcı davranışıyla tetiklenmesi, bir onay verilmesi, bir durum değişikliği ya da bir bilgi kaydı burada yer alır.

Ana senaryo baştan sona hatasız biçimde sonuca giden senaryodur. Dallanmalar alternatif akışta ele alınır: örneğin 2. adımda bir koşul oluşursa 2a, başka bir koşulda 2b yazılır; gerekirse 2a1, 2a2 gibi alt dallar açılır. Sıra dışı durumlarda istisnaların nasıl ele alınacağına dair özel ayrıntı verilir. Özel isteklerde kaliteye yönelik kısıtlar yer alır; hoca örnek olarak belli bir güvenlik seviyesi ya da SHA-256 gibi bir algoritmanın kullanılması ve bir raporun 10 milisaniyede üretilmesi isteğini verdi. Belli bir dil, platform ya da kütüphane kullanılacaksa bu en alttaki teknolojik beklentiler kısmına yazılır.

Diyagramdaki "Report error" için de ayrı bir belge (Kullanım Senaryosu 2) yazılır. Yani diyagramdaki bütün elipsler için birer senaryo belgesi gerekir.

> **Hocanın vurgusu:** Belgenin en önemli kısmı içerik, yani ana başarılı senaryo ve ona bağlı alternatif akışlardır.

## 10. Senaryolar arası ilişkiler

Gerçek bir sistemde senaryolar birbirinden bu kadar ayrık olmaz; aralarında ilişkiler vardır. Kullanım senaryosu modellemesindeki ilişki çeşitleri şunlardır:

- **İçerme (include):** ortak yapılan işler, örneğin giriş (kimlik doğrulama). Bir alt programa çağrı yapıp bir prosedürü çalıştırıp geri dönmeye benzer.
- **Genişletme (extend):** senaryo normal olarak çalışır, ama belli bir koşula bağlı olarak ilave bir senaryo daha çalışabilir; normal senaryoyu genişletir.
- **Özelleştirme:** genel senaryolardan daha özel senaryolar üretmek. Örneğin bir ödeme senaryosunun yanında nakit ödeme, kartla ödeme, çekle ödeme gibi özelleştirilmiş senaryolar olabilir.
- Bunlara ek olarak aktörleri senaryolara bağlayan bağıntı ilişkisi vardır.

### 10.1 Bağıntı ilişkisi

Slayttaki bilgiler şöyledir (ekrandan, 00:50:00):

- Senaryo ve aktörler belirlendikten sonra ilişkilendirilirler.
- Bağıntı İlişkisi (Association relation): bir aktörle senaryo arasındaki ilişki.
  - Bir aktör en az bir senaryoyla ilişkilidir.
  - Bir senaryo birden fazla aktörle bağıntılı olabilir.
  - İlişki yönlü (ok) ise birincil aktörler, yönsüz ise harici aktörler anlaşılır.

Hoca, hiçbir senaryoyla ilişkisi olmayan bir aktörün filmde rolü olmayan bir oyuncu gibi anlamsız olacağını söyledi.

Slayttaki örnek diyagram (ekrandan, 00:50:00), "Hastane Bilgi Sistemi" sınırı içinde:

| Aktör | Senaryo | Bağlantı |
|---|---|---|
| Hasta | Tahlil Ver | yönlü ok (birincil aktör) |
| Hasta | Tahlil Sonucu Al | yönlü ok (birincil aktör) |
| Laboratuvar | Tahlil Ver | yönsüz çizgi (destek aktörü) |

"Tahlil Ver" senaryosuna iki aktör de bağlıdır; okun yönünden tahlil vermenin birinci aktörünün hasta olduğu, laboratuvarın destek aktörü olduğu anlaşılır. "Tahlil Sonucu Al" senaryosunun laboratuvarla ilişkisi yoktur, yalnız hastayla ilişkilidir.

### 10.2 Genişletme ilişkisi (extend)

Bir senaryo başka senaryolarla extend şeklinde ilişkilendirilirse o senaryoya yeni işlevler kazandırılmış olur; genişleten senaryolara extension use case denir. Hoca hastane örneği üzerinden devam etti: iş analizi sonucunda sistemin tam olarak ilk çizildiği gibi olmadığı, başka işlevlerin de bulunduğu fark edilir.

- Hastaya kısa mesaj atılması: normalde "Tahlil Ver" tek başına çalışan anlamlı bir iştir, ama kısa mesajlı versiyonu da vardır. Bu yüzden "Kısa mesaj at" senaryosu "Tahlil Ver" senaryosuna extend edilir. Tahlil verme gerekirse bununla genişleyebilir; olmak zorunda değildir.
- E-posta ile sonuç gönderme: bir koşula bağlıdır ("sonuçlar çıktıysa"). Normalde hasta tahlil sonucunu gidip alabilir ya da sisteme girip ekranda görebilir; istenirse sonuçlar e-postayla da gönderilir. Bu senaryo "Tahlil Sonucu Al" senaryosunu genişletir.

<!-- BELİRSİZ: extend/include örnek diyagramının karesi yok; senaryo adları ve koşul yazısı altyazıdan alındı -->

### 10.3 İçerme ilişkisi (include)

Include ortak bir iştir. Hastane örneğinde sıra numarası almak birçok yerde çalışan ortak bir iştir ve "Tahlil Ver" senaryosuna include edilir. Bu, tahlil verme senaryosu çalışırken sıra numarası alma senaryosunun da mutlaka çalışması gerektiği anlamına gelir.

> **Ek bilgi (derste anlatılmadı):** UML gösteriminde include ve extend ilişkileri kesikli oklarla ve «include», «extend» etiketleriyle çizilir. Include oku temel senaryodan içerilen senaryoya, extend oku ise genişleten senaryodan temel senaryoya doğru yönelir. Extend ilişkisinin koşulu genellikle bir not ya da genişletme noktası olarak yazılır.

### 10.4 Kalıtım ilişkisi (genelleştirme)

Slayttaki bilgiler şöyledir (ekrandan, 00:55:00):

- (Inheritance Relation [Generalization]): bir aktörün kendisiyle aynı işlevleri meydana getiren aktörlerle olan ilişkisi.
- Aynı işlevleri kullanan aktörler için bir **soyut aktör** tanımlanır.
  - (Abstract Actor): kullanım senaryolarında birden fazla aktöre ait olabilecek ortak özellikleri taşıyan temel aktör.
- Sistem sınırı, sistemin adının yazıldığı bir dörtgendir. Önceki bileşenlerin tümünü kapsar.

Bu ilişki nesneye yönelik yaklaşımdaki genelleştirmeyle tamamen aynıdır. Slayttaki diyagram, "Hastane" sınırı içinde:

| Aktör | İlişki | Hedef |
|---|---|---|
| Laborant | yönlü ok | Tahlil Sonucu Al |
| Doktor | yönlü ok | Muayeneye Al |
| Hasta | yönlü ok | Kayıt Ol |
| Doktor | genelleştirme (içi boş üçgen uçlu ok) | Laborant |
| Hasta | genelleştirme (içi boş üçgen uçlu ok) | Laborant |

Doktor muayeneye alabilir; ama aynı zamanda laborantın özel bir halidir, yani laborant onu genelleştirir. Laborantın "Tahlil Sonucu Al" ile ilişkisi olduğu için, diyagramda doğrudan çizgi olmasa da doktor da laborant kimliği üzerinden tahlil sonucunu alabilir ve bu senaryonun birinci aktörü olabilir. Hasta da laborantın özel bir hali olarak modellenmiştir: hasta kayıt olabilir ve laborant üzerinden tahlil sonucu alabilir. Hoca, aynı şeyin hastadan "Tahlil Sonucu Al" senaryosuna doğrudan bir çizgiyle de çizilebileceğini, ancak soyut aktörün başka senaryolarda da ortak şablon olabileceği için böyle modellendiğini söyledi.

> **Hocanın vurgusu:** Analiz modeli tamamen işi nasıl anladığınıza ve nasıl modellediğinize bağlıdır. Aynı problemi çözen farklı modeller geliştirilebilir; bir işi yapan tek doğru kullanım senaryosu modeli yoktur.

### 10.5 Örnek: banka sistemi

Hoca son olarak üç aktörlü ve altı senaryolu bir banka diyagramını inceledi:

| Aktör | Senaryolar |
|---|---|
| Banka çalışanı | Hesap açma (open account) |
| Müşteri | Hesap açma, para yatırma (deposit fund), para çekme (withdraw fund) |
| Yabancı uyruklu müşteri | Döviz çevirme (convert currency); müşteriden kalıtımla diğerleri |

- Yabancı uyruklu müşteri aynı zamanda bir müşteridir (genelleştirme). Bu yüzden hesap açma, para yatırma ve para çekme senaryolarını da işletebilir.
- Para yatırma tek başına çalışabilir, ama diyagramdaki nota göre yatırılan tutar belli bir sınırın üstündeyse ya da müşterinin yaşı belli bir değerin üstündeyse "bonus hesapla" (calculate bonus) senaryosu çalışır. Bu bir extend ilişkisidir: yapmak zorunda değildir ama koşul oluşunca çalışır. Hoca bunu bankanın yüksek tutarlı yatırımlara küçük bir ek ödeme yapma politikası olarak yorumladı.
- Para yatırma ve para çekme, hesaptaki tutarın güncellenmesi senaryosunu mutlaka çalıştırır (include). Bu iş kendi akışı olduğu için ayrı bir senaryo olarak modellenmiştir.

<!-- BELİRSİZ: banka diyagramının karesi yok; yabancı uyruklu müşteri aktörünün diyagramdaki adı altyazıda bozuk ("NRFC customer"), bonus koşulunun değerleri altyazıda "10 bin doların üzeri veya yaş 55 üzeri" olarak geçiyor ve doğrulanamadı -->

Hoca derste ayrı bir senaryo belgesi örneği göstermeyeceğini, internetteki çok sayıdaki örnek kullanım senaryosunun incelenmesini önerdi.

## 11. Sözleşmeler (contracts)

### 11.1 Ne zaman gerekir?

Çok karmaşık olmayan sistemlerde senaryolar, gereksinimlerin, işin nasıl yapıldığının ve problemin parçalarının ortaya çıkarılması için temelde yeterlidir. Ama karmaşık işlemlerde yetersiz kalabilir. Örneğin:

- Bir son koşulu daha ayrıntılı anlatmak, o son koşulun oluşması için yapılan ilave işleri söylemek gerekebilir. İlave derken isteğe bağlı değil, mutlaka yapılacak ama senaryonun içinde yer almayan işler kastedilir.
- Ön koşullar sağlandığında sistemin hangi son durumu alacağı daha iyi açıklanmak istenebilir.
- Yalnız aktör-sistem etkileşimleri değil, sistem içindeki değişimlerin de teknik tarafa belirtilmesi gerekebilir.

Bu durumlarda sözleşme (contract) yazılır. Slayttaki bilgiler şöyledir (ekrandan, 01:00:00):

- Bazı durumlarda karmaşık işlemlerin daha iyi anlaşılabilmesi için.
- Ön koşullar sağlandığında sistemin alacağı son durumun daha iyi açıklanmasını sağlar.
- Aktör-sistem etkileşimi yanında sistem içi nesnelerdeki değişim de belirtilir.
- İşlemler belirlenir. Karmaşık olanları için sözleşme yazılır.
- Önemli olan son koşullardır (bir nesne yaratma, yok etme, bir özellik güncellenmesi, bir bağlantı oluşturma-koparma).
- Modele bazı eklentiler (nitelik gibi) yapılmasına neden olabilirler.
- İşin nasıl yapılacağını göstermezler. O, tasarımın işidir.

### 11.2 Örnek: çalışan çıkartma sözleşmesi

Hoca bir sözleşme örneği gösterdi:

```text
Sözleşme: Çalışan çıkartma
İşlem:       çalışan çıkartma (parametre: çalışan)
İlgili:      Senaryo 3 - Bölüm kapama
Ön koşul:    Bölüm kapama senaryosunun çalışmış olması
Son koşullar:
  - Bütün çalışanların tazminatı hesaplanmış olmalı
  - Uygun bölüme atanamayanların iş yeriyle bağlantısı kesilmeli
```

<!-- BELİRSİZ: sözleşme örneği slaytının karesi yok; alan adları ve ifadeler altyazıdan kuruldu -->

Bölüm kapatılırken o bölümdeki çalışanlar uygun bölümlere dağıtılır. Ama başka bir bölüme atanamayan bir çalışan kalabilir. Bu durumda tasarıma yol göstermek için bir not, yani sözleşme yazılır: bölüm kapama senaryosu çalıştığı halde ortada çalışan kaldıysa o çalışanın tazminatı hesaplanıp iş yeriyle bağlantısı kesilecektir. Bu, son koşullardaki "bir nesneyi yok etme" ya da "bir bağlantıyı koparma" türünden bir değişikliktir. Sözleşme işin nasıl yapılacağını anlatmaz; yalnız işlem sonunda neyin sağlanmış olması gerektiğini söyler.

Hoca sözleşmelerin çok sık ihtiyaç duyulan bir şey olmadığını, ders projesinde büyük olasılıkla gerekmeyeceğini, ama senaryoların tek başına yetmediği daha büyük ve karmaşık projelerde ilave son koşul açıklayıcıları olarak kullanılabileceğini belirtti.

## 12. Bilgi toplama yöntemleri

Şimdiye kadar iş analizinde problemin ne olduğunu ve nelerden oluştuğunu ifade etmek için kullanım senaryosu modellemesi anlatıldı. Sıradaki soru, senaryoları oluşturmak için gerekli bilgiye nasıl erişileceğidir. Araştırma ve bilgi toplama yöntemleri aslında daha genel bir konudur; derste bilgi sistemi analizi için yeterli olan kısmı ele alındı.

Slayttaki özet şöyledir (ekrandan, 01:05:00): araştırma sürecinde var olan sistemin eksik ya da yanlış anlaşılmaması için bilgi toplama önemlidir.

- **Gözleme Yaklaşımı**
  - Mevcut belge-form-dosya örneklemesi
  - İş ortamı gözlenmesi
- **Kişisel Görüşme Yöntemi** (Toplantı, Mülakat, Ortak Gereksinim Planlaması)
  - Yapılandırılmamış görüşme
  - Yapılandırılmış görüşme
- **Anket Yöntemi**
  - Açık uçlu sorular
  - Kapalı uçlu sorular

"Gözleme" burada gözlem yapma anlamındadır. Analist işin yapıldığı yere gider, sessiz bir şekilde oturup insanları izler. Hangi belgelerin, formların ve dosyaların kullanıldığına bakar; bunlar fiziksel ya da bilgisayarda olabilir. Kim ne yapıyor, kimin rolü ne, bir işin yapılması için hangi süreçlerden geçiliyor, kim onaylıyor, kim mühür vuruyor, kim sayıp bir yere yazıyor? İş ortamını gözlemek, işin nasıl yapıldığını, hangi gereksinimlerin ve senaryoların olması gerektiğini daha iyi ortaya çıkarır.

## 13. Kişisel görüşme: yapılandırılmış ve yapılandırılmamış görüşme

### 13.1 Görüşmenin hazırlığı ve yürütülmesi

Kişisel görüşmede aynı bilgiler sessiz kalmadan, konuşarak toplanır. Toplantı ve mülakat gibi yöntemler bu gruptadır; daha büyük ölçekte ortak gereksinim planlaması gibi aylar süren çalışmalar bile olabilir. Analist kullanıcının iş yerine gider, karşılıklı görüşür ve sorular sorar. Bunun için:

- Randevu alınmalı ve görüşme öncesinde hazırlanılmalıdır.
- Bir açılış konuşması yapılmalı, konular önceden belirlenmiş olmalıdır. Örneğin: "Bu toplantının amacı şu gereksinimleri ortaya çıkarmak, şu işin nasıl yapıldığını ve bu süreçte hangi onayların alındığını belirlemek."
- Görüşme boyunca not alınmalıdır.
- Hitap biçimine ve duruşa saygı açısından dikkat edilmelidir.
- Görüşmenin sonunda başlıca noktalar, sonra konuşulacaklar, hiç konuşulmayanlar ve sonraki görüşme planı belirlenmelidir.

Görüşme bir kişiyle ya da bir ekiple yapılabilir; ölçek ne olursa olsun iki çeşit görüşmeye ayrılır: yapılandırılmış ve yapılandırılmamış.

### 13.2 Yapılandırılmış görüşme

Slayttaki özellikler şöyledir (ekrandan, 01:10:00):

- Amaçlar saptanmış
- Kimle görüşüleceği belli
- Zamanı ve yeri belli
- Taraflara amaç, süre ve gerekli dokümanlar bildirilmiş
- Sorular belli
- Görüşmeden sonra en kısa zamanda sonuçlar değerlendirilip yorumlanmış
- Sonuçlar formal olarak yazılıp tüm ilgililere dağıtılmış

Yani bütün toplantı önceden planlanmıştır. Bir soru seti vardır ve o soru seti üzerinden mutabık kalınarak sonuçlar netleştirilir.

### 13.3 Yapılandırılmamış görüşme

Yapılandırılmamış görüşme bunun daha esnek halidir: daha genel, "sen konuş ben dinleyeyim" tarzında, anlık ortaya çıkan bir görüşmedir. Kiminle görüşüleceği değişebilir; görüşme sırasında bir kişinin daha katılmasına karar verilebilir. Zamanı ve yeri dinamik olarak belirlenebilir, sorular belli değildir. Müşterinin tam anlatamadığı ve kendini daha rahat ifade etmesi gereken genel konular konuşulur.

### 13.4 Karşılaştırma

Hoca iki görüşme türünü bir tablo üzerinden karşılaştırdı:

| Özellik | Yapılandırılmış | Yapılandırılmamış |
|---|---|---|
| Değerlendirme | Kolay (her şey belli) | Zor |
| Harcanan zaman | Az (konular ve maddeler önceden paylaşılmış) | Çok |
| Eğitim ihtiyacı | Sınırlı | Sınırsız (ne konuşulacağı belli değil) |
| Kendiliğinden ortaya çıkma | Az ya da yok | Fazla |
| Cevaplayanın kendi görüşünü ortaya koyması | Az | Fazla |
| Esneklik | Az (stabil) | Çok |
| Görüşmecinin kontrolü | Yüksek | Az |
| Doğruluk | Fazla | Az |
| Güvenilirlik | Fazla | Az |
| Genişlik ve derinlik | Az | Fazla (konu daha derine gidebilir) |

<!-- BELİRSİZ: karşılaştırma tablosunun karesi yok; satır adları altyazıdan kuruldu, "eğitim ihtiyacı" satırının slayttaki tam ifadesi doğrulanamadı -->

Yapılandırılmamış görüşmede daha çok zaman harcanır ama daha farklı yerlerden bilgi toplanabilir ve taraflar kendi görüşlerini rahatça ifade edebilir.

### 13.5 Toplantıda soruların sıralanması

Toplantı soruları iki şekilde sıralanabilir:

- **Tümevarım:** ayrıntılı kapalı sorulardan açık sorulara geçilir. Görüşülen kişi konuya giderek ısınır. Önce "şu mudur, bu mudur, şu kadar süre mi iyidir?" gibi kapalı sorular sorulur, sonra "siz ne düşünüyorsunuz?" türü sorulara geçilir.
- **Tümdengelim:** açık uçlu sorulardan kapalı uçlu sorulara doğru gidilir ve "şunlar ne olmalıdır?" gibi kapalı sorularla bitirilir. Görüşülen kişi konuya istekliyse ve fikirlerini serbestçe ifade ediyorsa bu sıralama daha mantıklıdır.

Kapalı uçlu soru şıklı, çoktan seçmeli sorudur; açık uçlu soru kullanıcının kendi cevabını ya da yorumunu yazdığı sorudur.

## 14. Anket yöntemi

### 14.1 Ne zaman kullanılır?

Anket yöntemi özellikle son kullanıcıya açılacak (örneğin bir uygulama mağazasında yayımlanacak) bilgi sistemlerinde son kullanıcıdan işlevsellik taleplerini almak için ya da holdingler gibi çok büyük kurumsal ölçekte geliştirilecek sistemlerde kullanılır.

### 14.2 Anket hazırlama ilkeleri

Slayttaki ilkeler şöyledir (ekrandan, 01:15:00):

- Sorular ve cevap alanlarından oluşan form.
- Açıklık: sorular tam ve açık olmalı, eksik olmamalı.
- Hatırlatma: değerlendirmede bilgi istenen olaydan geçen zaman, cevaplayan için önemi dikkate alınmalı.
- Cevap arzusu oluşturma: özel yaşamla ilgisiz, cevaplaması kolay, ilgi çekici sorular olmalı.
- Hataya engel olma: hatasız cevap için eleme sorusu ya da çoktan seçmeli cevaplama tercih edilmeli.
- İfade kolaylığı: görsel öğelerle istenen cevap desteklenebilir.
- Cevaplayıcıyı şartlandırma: şartlandırma olmamalı, seçim özgürlüğü bırakılmalı.

Hoca bazı maddeleri açtı. Bilgi istenen olayın üzerinden zaman geçmişse soruda bir hatırlatma yapılmalıdır. İlgi çekici bir anket, cevaplayana katkı sağladığı hissini vererek cevap arzusu oluşturur. Hatayı önlemek için kontrol soruları da konabilir; böylece cevaplayanın anketi rastgele mi yoksa okuyarak tutarlı biçimde mi doldurduğu anlaşılır. Şartlandırmaya örnek olarak "sizce de böyle olmaması gerekmiyor mu?" ya da "en iyi olduğu bilinenler içinden hangisini seçersiniz?" gibi ifadeler verildi; kullanıcı şıklar arasında tamamen özgür seçim yapabilmelidir.

### 14.3 Anketin avantajları ve dezavantajları

Avantajları:

- Çok kişiden veri toplamak mümkündür; amaç da zaten budur.
- Düzgün hazırlanmışsa hızlı cevaplanır.
- Büyük bir popülasyondan çok düşük maliyetle ya da maliyetsiz veri toplanabilir.
- Kimlik verisi alınmamalıdır; kimlik gizli kalınca katılanlar düşüncelerini rahat aktarır.
- Analiz hızlı yapılabilir.

Dezavantajları:

- Özellikle e-postayla gönderilen anketlere ilgi düşüktür; çok uzun anketler yarıda bırakılır.
- Herkes tüm soruları cevaplamayabilir, yanlış cevaplayabilir ya da hep aynı şıkkı işaretleyip geçebilir.
- Gönüllü bilgi edinme kısıtlı, esneklik azdır. Açık uçlu bir yorum alanı eklenebilir, ama çoğu kişi oraya uzun bir şey yazmaz.
- Kişisel görüşmede karşıdakinin beden dili gözlenerek doğru söyleyip söylemediği, ilgilenip ilgilenmediği anlaşılabilir; ankette bu mümkün değildir.
- Bulanık soru bulanık cevap üretir; o zaman hiçbir bilgi doğru alınamaz.

> **Hocanın vurgusu:** Kimliğin gizli kalması özellikle önemlidir. Hoca bir kurum içi memnuniyet anketi örneği verdi: birim, bölüm, akademik/idari personel, unvan, cinsiyet ve kıdem aralığı soruları art arda sorulunca bu filtrelerin kesişiminde iki üç, belki bir kişi kalır ve cevaplayanın kimliği fiilen ortaya çıkar. Bu durumda düşünceler rahat aktarılamaz.

Hoca anket düzenlemenin zor olduğunu, ama büyük bir kitleden veri almak için en iyi yöntem olduğunu söyledi.

### 14.4 Açık uçlu sorular

Slayttaki bilgiler şöyledir (ekrandan, 01:20:00). Açık uçlu soru cevaplayıcıdan kendi ifadelerinden oluşan yanıt ister.

Avantajlar:

- Önceden hazırlanmış cevaplarla alınamayacak bilgiler alınabilir.
- Cevaplayıcı bakış açısı ile yanıtladığından gerçek görüşleri daha iyi anlaşılır, endişenin içeriği ve öncelik sırası anlaşılır.
- Cevaplayıcının duygularını ifade etmesini ve aktarmasını sağlar.

Dezavantajlar:

- Tamamlanması zahmetlidir, zaman alır, yorucudur.
- Cevaplayıcı çabadan kaçarak eksik yanıt verebilir.
- Verilerin işlenmesi ve analizi çok çaba ve zaman gerektirir.
- Cevaplayanın eğitim seviyesi cevabın kapsamını etkiler.
- Sayısal bilgi almak için en iyi-en kötü üç madde istenebilir, bunlar sıralanarak değerlendirilebilir.

Hoca, cevaplayan kendini ifade ettiği için endişelerin ve tehlikeli görülen noktaların bu cevaplardan anlaşılabileceğini; buna karşılık cevapların tek tek okunup değerlendirilmesi gerektiğini ve kullanıcının "ne yazacağım" diyerek kısa ya da gerçek hissiyatını yansıtmayan yanıtlar verebileceğini ekledi.

### 14.5 Kapalı uçlu sorular

Kapalı uçlu sorularda sabit bir seçenek kümesinden seçim istenir: çoktan seçmeli, iki cevaplı, sıralama gibi biçimleri vardır.

Avantajlar:

- Cevap kolay ve hızlı işaretlenir.
- Kodlaması ve sonuçlarının işlenmesi kolay, hızlı ve sorunsuzdur.
- Hatırlamayı kolaylaştırır. "Hangi eğitimleri aldınız?" diye açık sorulduğunda çoğu kişi bazılarını unutur; şıklar listelendiğinde "evet, bunu almıştım" diye daha kolay hatırlar.

Dezavantajlar:

- Cevap olasılıkları anketin amacına uygun ve düzgün hazırlanmalıdır.
- Herkesi aynı kefeye koyar; cevaplayıcı yorum yapamaz.
- Konuyla ilgili gerçek duyguyu yansıtmayan seçenekler olabilir. Hiçbir şık tam uymadığında en yakını işaretlenir; ince ama önemli bir fark varsa kaybolur.
- Kişinin cevabı yoksa da bir şık işaretlemesi gerekir; bunun için genelde "fikrim yok" seçeneği eklenir. Ancak cevaplayan her soruya "fikrim yok" diyebilir.
- Bütün sorular kapalı uçlu olursa cevaplayan kendi görüşünü ifade edemediği için engellenmiş hissedebilir.

> **Hocanın vurgusu:** Ankette bir denge kurulmalı; hem kapalı hem açık uçlu sorular yer almalıdır.

### 14.6 Açık ve kapalı uçlu soruların karşılaştırılması

| Özellik | Kapalı uçlu | Açık uçlu |
|---|---|---|
| Tamamlanma | Hızlı | Yavaş (yazmak gerekir) |
| Araştırma kapsamı | Dar (yalnız şıklar okunur) | Geniş (kullanıcı fikrini özgürce verir) |
| Genişlik ve derinlik | Az | Daha geniş ve derin |
| Hazırlama | Zor | Kolay |
| Okuma ve analiz | Kolay | Zor |

Hoca bunu sınav türlerine benzetti: test sınavını hazırlamak zor, okumak hızlıdır; klasik sınavı hazırlamak kolay, okumak uzun zaman alır. Ayrıca bu karşılaştırmanın yapılandırılmış ve yapılandırılmamış görüşme farkına benzediğini belirtti.

### 14.7 Anket formu düzeni

Slayttaki ilkeler şöyledir (ekrandan, 01:25:00):

- Sorular genelden özele ya da özelden genele sıralanabilir.
- Cevaplama direnciyle karşılaşmamak için genelden özele tercih edilir.
- Sorular basitten zora dizilmeli.
- Önceki soru(lar) sonraki soruya hazırlayıcı olmalı.
- Cevaplayıcının ilgisi ve işbirliği bu şekilde sağlanmalı.
- Sorular arasında bağlantı kurularak ani konu değişikleri yapılmamalı.

Doğrudan en zor sorudan başlanmamalı, daldan dala atlanmamalıdır. Ani konu değişikliği cevaplayanın dikkatini dağıtır ve anketin özenle hazırlanmadığı izlenimini verir; bu da cevaplamada isteksizliğe ve hedeflenen verilere ulaşamamaya yol açar.

## 15. İş gereksinimleri dokümanı (BRD)

Hoca dersin akışını özetledi: iş analizi gerekir; bunun için kullanım senaryosu modellemesi kullanılabilir; senaryoları oluşturmak için bilgi toplanır; bunun için ortam gözlenebilir, bireysel ya da toplu görüşmeler ve toplantılar yapılabilir, geniş bir kitle ve son kullanıcılar söz konusuysa anket yapılabilir.

Toplanan bilgiler bir kenara bırakılmaz; hepsi bir **iş gereksinimleri dokümanı** (Business Requirements Document, BRD) ile rapor haline getirilir. Bu doküman gereksinim analizinin birinci aşamasının çıktısıdır ve bir teknik rapordur. İçeriği şöyledir:

- Özet
- Raporun amacı ve hedefi: iş gereksinimlerinin ne olduğu ve neden amaçlandığı
- İhtiyaç: sistem neden lazım?
- Sistemin kapsamı: sistemin sınırları
- Mali analiz (fizibiliteden gelir)
- Üst seviyede işlevsel gereksinimler, örneğin bir kullanım senaryosu modeli
- Kaynak ihtiyaçları
- Güncellenmiş Gantt diyagramı
- Gerekiyorsa güncellenmiş maliyet-fayda analizi (ekonomik fizibilite)

Alternatif olarak bilgiler bir araştırma raporu halinde de yazılabilir: başlık, içindekiler, amaç, metodoloji, sonuç ve ekler; ayrıca yönetici için amaç, yöntem ve sonuçlardan oluşan bir özet rapor. Ancak hocaya göre bu ders için doğru olan iş gereksinimleri dokümanını oluşturmaktır. Hoca kapsamı daha iyi anlamak için internetteki örnek BRD belgelerine bakılmasını önerdi.

<!-- BELİRSİZ: BRD içeriği slaytının karesi yok; maddeler altyazıdan kuruldu -->

## Örnek Sorular

Bu derste ekranda ayrı bir soru ya da alıştırma gösterilmedi. Aşağıdaki sorular hocanın ders sırasında sözlü olarak sorup cevapladığı sorulardır.

### Soru 1 (derste sözlü, 00:39:27)

Servis takip sistemi diyagramında (aktörler: GPS System, Operator; senaryolar: Report location, Find arrival times, Report error) varış süreleri bir harita servisinden alınıyorsa, "Find arrival times" senaryosunun birinci aktörü ve destek aktörü kimdir?

**Çözüm (derste verildi):** Birinci aktör operatördür; işlemi başlatan ve asıl faydayı sağlayan odur. Harita servisi API'si süre ve rota bilgisini sağladığı için destek aktörüdür ve diyagrama aktör olarak eklenip "Find arrival times" senaryosuna bağlanır.

### Soru 2 (derste sözlü, 00:40:52)

Kullanım senaryolarında neden edilgen (pasif) cümle kullanılmaz?

**Çözüm (derste verildi):** Edilgen cümlede ("rapor hazırlanır", "bilgi girilir") etkileşimin sorumlusunun kim olduğu ortaya çıkmaz. Senaryodaki her adımda kimin ne yaptığı açıkça belirtilmelidir; bu yüzden özne, nesne ve yüklem içeren etken cümleler kullanılır.

### Soru 3 (derste sözlü, 00:50:31)

Hastane Bilgi Sistemi diyagramında Hasta, "Tahlil Ver" ve "Tahlil Sonucu Al" senaryolarına yönlü oklarla; Laboratuvar ise "Tahlil Ver" senaryosuna yönsüz çizgiyle bağlıdır. Tahlil vermenin birinci aktörü kimdir?

**Çözüm (derste verildi):** Yönlü ok birincil aktörü gösterdiği için birinci aktör hastadır. Laboratuvar yönsüz çizgiyle bağlı olduğu için bu senaryoda destek aktörüdür.

### Soru 4 (derste sözlü, 00:49:37)

Bir kullanım senaryosu modelinde hiçbir senaryoyla ilişkisi olmayan bir aktör bulunabilir mi?

**Çözüm (derste verildi):** Bulunamaz. Bir aktör en az bir senaryoyla ilişkili olmalıdır; aksi halde filmde rolü olmayan bir oyuncu gibi modelde hiçbir anlamı olmaz. Buna karşılık bir senaryo birden fazla aktörle bağıntılı olabilir.

### Soru 5 (derste sözlü, 00:54:58)

Kalıtım diyagramında Doktor ve Hasta, içi boş üçgen uçlu oklarla Laborant'a bağlıdır ve yalnız Laborant "Tahlil Sonucu Al" senaryosuna bağlıdır. Doktor tahlil sonucu alabilir mi?

**Çözüm (derste verildi):** Alabilir. Laborant soyut (temel) aktördür; Doktor laborantın özel bir hali olduğu için laborant kimliği üzerinden "Tahlil Sonucu Al" senaryosunun birinci aktörü olabilir. Aynı durum Hasta için de geçerlidir.

## Dersin Toparlaması

Bu derste gereksinim analizinin ilk aşaması olan iş analizi işlendi. Gereksinim analizi fizibiliteden gelen planı ve raporları temel alır, varsa mevcut sistemi inceler ve gereksinimlerin biliniyor olup olmamasına göre akış diyagramları ya da prototip yoluyla ilerler. Temel çıktı olan SRS belgesi plan ile birlikte gözden geçirilir ve idari incelemede işletme stratejisi, mali fayda, organizasyonel etki, raporlama ve teknoloji uyumu gibi açılardan değerlendirilir. İş analizinin modelleme aracı kullanım senaryosu modellemesidir: aktörler (insan, sistem, cihaz), senaryolar (elipsler), sistem sınırı ve bağıntı, include, extend, genelleştirme ilişkileri bir diyagramda gösterilir; her senaryo için önsöz, ana başarılı senaryo, alternatif akış, sıra dışı durumlar, özel istekler ve teknolojik beklentilerden oluşan bir belge yazılır. Karmaşık işlemlerde son koşulları ayrıntılandırmak için sözleşmeler kullanılır.

Senaryolar için gereken bilgi gözleme, kişisel görüşme (yapılandırılmış ya da yapılandırılmamış) ve anket (açık ya da kapalı uçlu sorular) yöntemleriyle toplanır; toplanan bilgiler iş gereksinimleri dokümanında (BRD) raporlanır. Bir sonraki derste gereksinim analizinin ikinci aşaması olan işlevsel çözümlemeye, SRS belgesine ve kullanım senaryosu modelinden yola çıkarak geleneksel ve nesneye yönelik kavramsal analiz modellerinin nasıl oluşturulacağına geçilecek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
