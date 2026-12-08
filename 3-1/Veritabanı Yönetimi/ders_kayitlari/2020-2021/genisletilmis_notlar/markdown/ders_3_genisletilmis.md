# Ders 3 Genişletilmiş Notu: ER Modelinde Anahtarlar, Zayıf Varlıklar, Çok Dereceli Bağıntılar, EER ve UML ile Modelleme

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Veritabanı Tasarımının Aşamaları
- 2. Varlık Seti ve Bağıntı: Küçük Dünyayı Okumak
- 3. ER Notasyonları
- 4. Var Olma Bağımlılığı ve Katılım
- 5. Bağıntının Derecesi, Rolleri ve Nitelikleri
- 6. Anahtarlar ve Zayıf Varlık Kümeleri
- 7. Bağıntılarda Anahtar Belirleme
- 8. Çok Dereceli Bağıntılar
- 9. EER: Genelleme ve Özelleştirme
- 10. Aggregation (Kümeleme)
- 11. UML ile Modelleme
- 12. COMPANY Veritabanı Örneği
- 13. İlk Tasarım Sonrası İyileştirmeler
- 14. Diğer Tasarım Örnekleri
- Örnek Sorular

## 1. Veritabanı Tasarımının Aşamaları

Ders, önceki haftanın ER (varlık-bağıntı) tasarımına girişini hatırlatarak başladı. Veritabanı tasarımının ilk aşaması gereksinimlerin toplanması ve analizidir (requirements collection and analysis). Slayttaki tanıma göre VT tasarımcısı, veri gereksinimlerini anlamak ve belgelemek için müstakbel veritabanı kullanıcılarıyla görüşmeler (interview) yapar. Bu aşamanın çıktısı veri gereksinimleridir; bunun yanında uygulama için işlevsel gereksinimler (functional requirements) de çıkar (ekrandan, 00:05:00).

Hoca bu iki çıktıyı basit iki soruyla ayırdı: veri gereksinimi "ne saklanacak?", işlevsel gereksinim "neler yapılacak?" sorusunun cevabıdır. İşlevsel gereksinimler cümlenin fiil kısmına karşılık gelir.

Sonraki adım kavramsal şemadır: küçük dünyanın varlık setleri, bağıntıları ve bunlar üzerindeki kısıtlamalarla çizilmiş tasarımı. Ardından bu üst seviye modelden gerçekleştirme veri modeline, yani ilişkisel tablolara dönüşüm yapılır. Bu dönüşümde dosyanın yapısı, kayıtları ve kayıtların nitelikleri belirlenir.

Tasarım mantıksal ve fiziksel olarak iki kısımda incelenir. Bu dersin konusu mantıksal tasarımdır. Fiziksel tasarımın kendi dünyası vardır ve günümüzde çoğu iş sistem tarafından otomatik yapılır; yazılım ve donanım desteği gibi bazı kritik kararları yine yönetici ya da belli bir ekip verir.

Hoca, veritabanı tasarımının "iki kere iki dört eder" gibi kesin bir matematik modeli olmadığını vurguladı. Bazı kurallar ve prensipler vardır, ama bir yerden sonra yılların getirdiği tecrübe, bir meleke gerekir. Aynı küçük dünya çok farklı şekillerde modellenebilir ve bu modeller ileride fiziksel veritabanını olumlu ya da olumsuz yönde mutlaka etkiler. Bu yüzden bazı şeylerden kaçınmak, bazı şeylerin de mutlaka olmasını sağlamak gerekir.

## 2. Varlık Seti ve Bağıntı: Küçük Dünyayı Okumak

### 2.1 Varlık seti

Varlık seti, aynı niteliklere sahip varlıklardan oluşan bir kümedir. Gereksinim cümlelerinde bunlar özne olarak görünür: "öğrenciler ...", "işçiler ..." gibi. Hoca, öznelerin bize varlıkları hissettirmesi gerektiğini, ama bunun mutlak bir kural olmadığını söyledi. Her özneyi varlık yaparsak yanlış olur.

Genel kural şudur: varlıklar listeleniyor, sorgulanıyor, takip ediliyorsa orada bir varlık seti tanımlamak gerekir.

Hoca bunu bir üniversite örneğiyle açıkladı. Gereksinim listesinde "öğrenciler bu üniversiteye kaydolur, üniversitede bölümler vardır, bölümlerde hocalar ve dersler vardır" denmiş olsun. "Üniversite" cümlede özne gibi görünür, ama bu küçük dünyada tek bir üniversite vardır; bu bir üniversite veritabanıdır ve başka bir üniversiteye de taşınabilir. Burada üniversite varlık seti değildir. Gereksinim "Türkiye'deki bütün üniversitelerdeki bütün öğrenciler takip edilecek, bir öğrenci birden çok üniversiteye kayıtlı olabilir" deseydi, artık bir üniversite listesi olurdu ve üniversite bir varlık seti olmalıydı. Hoca'nın özeti: ezbere değil, o küçük dünyayı anlamak gerekiyor.

### 2.2 Bağıntı

Bağıntı, varlık setlerinin birbirleriyle olan alakasıdır ve cümlede bir fiil olarak görünür: "öğrenci bu üniversiteye aittir", "şu kişi bu üniversitede çalışır". Bu çalışma olayının birçok ikilisi vardır; bu ikililerin hepsi birlikte bir bağıntı kümesi (bağıntı seti) oluşturur.

## 3. ER Notasyonları

Hoca, geçen hafta başlanan notasyonları slayt üzerinden tekrar etti (ekrandan, 00:20:00):

- Varlık (Entity): düz dikdörtgen, ör. Employee.
- Zayıf varlık (Weak entity): çift çizgili dikdörtgen, ör. Employee-job-history.
- Bağıntı (Relationship): baklava, ör. works-in.
- Anahtar nitelik (identifier, key): altı çizili elips, ör. emp-id.
- Anahtar olmayan nitelik (descriptor): düz elips, ör. emp-name.
- Çok değerli nitelik (multivalued descriptor): çift çizgili elips, ör. degrees.
- Birleşik nitelik (complex/composite attribute): alt niteliklere dallanan elips, ör. address → street, city, state, zip-code.
- Türetilmiş nitelik (derived attribute): kesikli elips.
- E1 - R = E2: E2'nin R'ye total katılımı (çift çizgi).
- E1 1 - R - N E2: E1:E2 için 1:N eleman sayısı oranı.

Altı çizili nitelik biricik (unique) olduğunu, yani anahtar olduğunu belirtir. Hoca, birincil anahtar (primary key) seçiminin ilişkisel modele ait bir mesele olduğunu, burada yalnız biricikliğin ifade edildiğini söyledi. Altı çizili iki nitelik birlikte ise anahtar birleşiktir.

Hoca, bu notasyonun veritabanı kitaplarının yaklaşık %80'inde kullanıldığını, %20'sinin UML ya da farklı varyasyonlar kullandığını söyledi. Bu derste bu çizim kurallarına uyulmalıdır.

> **Hocanın vurgusu:** Bu çizim kuralları dışındaki bir çizim bu ders için hatalı olur, bir mana ifade etmez.

### 3.1 Türetilmiş nitelik

Türetilmiş (derived) nitelik veritabanında fiziksel olarak saklanmaz, ama çıkarımı yapılabilir. Bunun için kapsamlı bir stored procedure değil, küçük bir fonksiyon yeterlidir.

İlk akla gelen örnek yaştır. Hoca sınıfa, bir çalışanın yaş bilgisinin neden saklanmadığını sordu.

**Soru:** Yaş bilgisi neden veritabanında saklanmaz? Özel bir bilgi olduğu için mi? **Cevap:** Hayır, yaş kişiye özgü bir bilgi değildir; milyonlarca insanın yaşı aynıdır. Asıl sebep yaşın her yıl değişmesidir. Yaş saklanırsa takvim ilerledikçe bütün kayıtlarda güncellenmesi gerekir; bu, ayrı bir fonksiyon ve sürekli bir yük demektir. Doğum tarihi saklanırsa, yaşa ihtiyaç olmadıkça hiçbir yük oluşmaz. Gerektiğinde yaş = bugünün tarihi - doğum tarihi diye hesaplanır.

Bu örnekten genel bir kural çıkar: bir değeri saklamak sürekli güncelleme yükü getiriyorsa, ya da değer çoğu zaman sorgulanmayacaksa ve sorgulandığında başka değerlerden hesaplanabiliyorsa, o nitelik türetilmiş olarak çizilir (kesikli elips).

## 4. Var Olma Bağımlılığı ve Katılım

Slayttaki tanım şudur: B varlık kümesindeki her bir b varlığı, A varlık kümesindeki bir a varlığı ile mutlaka bir bağıntı kurmak zorundaysa "B varlık kümesi A varlık kümesine var olma bağımlıdır" denir. A birincil varlık, B ikincil varlık olarak adlandırılır. Bu, total/partial participation kavramına karşılık gelir (ekrandan, 00:25:00).

Bağıntıdaki tek çizgi kısmi (partial) katılımdır: E1'deki varlıkların hepsi değil, bazıları bağıntıda yer alır. Çift çizgi ise E2'deki istisnasız bütün varlıkların bağıntıda yer aldığını söyler. Varlık seti ilişkisel modelde kayıtlara karşılık gelir; dosyada bir milyon kayıt varsa, çift çizgi bu bir milyon kaydın hepsinin bağıntıda yer aldığını ifade eder.

### 4.1 Department - is-managed-by - Employee

Slayttaki örnekte Department 1 - is-managed-by - 1 Employee bağıntısı vardır ve departman tarafı çift çizgilidir. Burada bir varsayım gerekmez: istisnasız her departmanın bir yöneticisi (bölüm başkanı) olur, bir çalışan da bu küçük dünyada birden çok departmanı yönetmez. Bu yüzden bağıntı 1:1'dir.

Departman tarafının çift çizgi olmasının sebebini hoca bir benzetmeyle anlattı: köy muhtarsız olmaz, iğne ustasız olmaz; her departmanın başında mutlaka bir yönetici vardır. Çalışan tarafı ise kısmidir. Bir milyon çalışan ve yüz departman varsa bir milyon çalışandan yalnız yüzü bu bağıntıda yer alır.

### 4.2 Office - is-occupied-by - Employee

Office 1 - is-occupied-by - N Employee örneğinde bir ofiste birden çok çalışan oturabilir (hoca, bölümde asistanların ikişer oturduğunu örnek verdi), bir çalışan ise birden çok ofiste olamaz. Bağıntı 1:N'dir.

Ofis tarafındaki çift çizgi, boş ofis olmadığını söyler. Bu bilgi havada kalıyorsa ne yapılır? Gereksinim analizinde müşteriye "sizin ortamınızda boş ofis olur mu?" diye sorulur. "Olur" denirse ofis tarafı kısmi çizilir. Bu örnekte sorulmuş ve boş ofis olmadığı öğrenilmiştir. Çalışan tarafı için sormaya gerek yoktur: bir çalışanın oturduğu bir oda olmalıdır, koridorda oturamaz. Bu yüzden iki taraf da totaldir.

## 5. Bağıntının Derecesi, Rolleri ve Nitelikleri

Hoca, bağıntı türlerini özetleyen tabloyu üzerinden geçti (ekrandan, 00:30:00):

| Kavram | Örnek |
|---|---|
| Rekürsif ikili (recursive binary) | Employee (manager: 1, subordinate: N) - manages - Employee |
| İkili (binary) | Department N - is-subunit-of - 1 Division |
| Üçlü (ternary) | Employee N - uses - N Project, Skill N |
| Bire bir (one-to-one) | Department 1 - is-managed-by - 1 Employee |
| Bire çok (one-to-many) | Department 1 - has - N Employee |
| Çoka çok (many-to-many) | Employee N - works-on - N Project; nitelikler: task-assignment, start-date |
| Var olma, seçimli (optional) | Department = is-managed-by - Employee |
| Var olma, zorunlu (mandatory) | Office = is-occupied-by = Employee |

### 5.1 Eleman sayısı oranı

Kenarlara yazılan değerler 1 ya da N'dir; bu yüzden dört kombinasyon vardır: 1:1, 1:N, N:1, N:N. Literatürde buna cardinality ratio denir. Öğrenci-ders örneğinde bir öğrenci N ders alabilir, bir derste N öğrenci olabilir; burada varsayıma gerek yoktur, bağıntı açıkça N:N'dir. Küme gösteriminde E1 öğrencisi T1 dersini almış, T1 dersinde E2 de vardır; bir noktadan iki çizgi çıkması o tarafın N olduğunu gösterir.

Bazen durum muğlaktır. O zaman verilen karar bir varsayımla açıklanır ("şöyle varsaydığım için N yazdım" gibi). Hoca bu varsayımın uç bir şey olmaması gerektiğini ekledi.

### 5.2 Rekürsif bağıntı ve roller

Bir bağıntıda en az iki varlık yer almalıdır, ama bu varlıklar aynı set olabilir. Aynı set iki kez yer alıyorsa bağıntı rekürsiftir. Employee-manages-Employee örneğinde her çalışanın bir amiri, o amirin de başka bir amiri vardır. Tabloyu okurken: bir çalışanın N tane altında çalışanı (subordinate) vardır; bir çalışanın bir yöneticisi vardır. 1 yazan taraf manager rolündedir.

Bağıntıya verilen ad, küçük dünyadaki olaya uygun ve anlamlı olmalıdır. "X" gibi bir ad, sonra tasarıma bakan kişi için hiçbir şey ifade etmez. Rol adları özellikle rekürsif bağıntılarda ve derecesi 2'den büyük bağıntılarda yararlıdır. Müşteri-araba arasındaki rent (kiralama) bağıntısında roller zaten bellidir; müşteri müşteri rolünde, araba araba rolündedir, ayrıca yazmaya gerek yoktur. Anlam açık değilse rol belirtilmelidir.

### 5.3 Üçlü bağıntının okunması

Employee-uses-Project-Skill örneğinde bir işçi bir projede bir yeteneğini (ör. C programlama dili) kullanır. Bu cümlede üç özne vardır; olay doğal olarak üçlü bir bağıntıdır.

Okuma kuralı: bir kenardaki değerin anlamı, diğer iki varlıktan birer örnek alındığında ortaya çıkar.

- Skill kenarı: bir işçi bir projede kaç yetenek kullanır? C, Java, JavaScript kullanmış olabilir; N.
- Project kenarı: bir işçi bir yeteneğini (ör. C dilini) kaç projede kullanır? Çok projede; N. Yalnız bir projede kullanabiliyor olsaydı 1 yazılırdı.
- Employee kenarı: bir projede bir yetenek (o projede C ile yazma işi) kaç işçi tarafından kullanılır? Birden çok kişi yapıyorsa N, tek kişi yüklendiyse 1.

Hoca, bu küçük dünyanın üçlü bağıntı kullanmadan ifade edilmesinin pek mümkün olmadığını, sebebini ilerideki slaytlarda göstereceğini söyledi. İleride aggregation gibi başka bir karar durumunun da çıkacağını ekledi.

### 5.4 Bağıntının nitelikleri

Employee-works-on-Project bağıntısında task-assignment ve start-date adlı iki nitelik vardır. Varlık setlerinin nitelikleri olduğu gibi, birçok ikiliden oluşan bağıntı setinin de nitelikleri olabilir. Anlamı: bir işçi bir projede şu görevi aldı ve bu göreve şu tarihte başladı.

**Soru:** Employee bir tabloda saklanıyor, peki start-date ve task-assignment nerede saklanıyor? **Cevap:** Bağıntı da çoğu zaman (belli kurallara göre) ayrı bir tabloda, yani ayrı bir dosyada saklanır. O dosyanın kayıtları bağıntının ikilileridir; start-date ve task-assignment da bu kayıtların nitelikleri olur. 1:1 ve 1:N bağıntılarda ne olacağına dair kurallar ilişkisel modele geçişte görülecek.

Hoca, tablodaki bütün 1 ve N'lerin çalışırken mutlaka tahlil edilmesini, "neden burada 1, neden burada N" sorusunun cevaplanmasını istedi.

## 6. Anahtarlar ve Zayıf Varlık Kümeleri

### 6.1 Anahtar türleri

Slayttaki tanımlar şöyledir (ekrandan, 00:40:00):

- Anahtar: varlık/bağıntı kümesindeki varlık/bağıntıları birbirinden ayırt etmek için kullanılan nitelik veya nitelik grubu.
- Süper anahtar (superkey): bütün anahtarlar süper anahtardır.
- Aday anahtar (candidate key, BA): bir varlık/bağıntı kümesinin K süper anahtarının hiçbir öz alt kümesi süper anahtar değilse, K o kümenin aday anahtarıdır. Diğer bir ifadeyle aday anahtar = minimal süper anahtar.

Anahtar, bir varlık seti içindeki elemanları biricik kılar ve arama için olmazsa olmazdır; öğrenciler için bu öğrenci numarasıdır.

Hoca kavramları bir öğrencinin nitelikleri üzerinden anlattı. Bir öğrencinin bütün nitelikleri (yaşı, arabası, adresi, ortalaması, numarası...) birlikte alınırsa öğrencileri ayırt etmeye yeter, hatta fazladır; bu bir süper anahtardır. Bir adım ileri gidip, on nitelik içinden bütün varlıkları ayırt etmeye yeten minimal bir grup aranır; buna minimal süper anahtar denir. Böyle birden çok grup olabilir: biri üç nitelikli, biri dört nitelikli, biri iki nitelikli. Bunların hepsi aday anahtardır. Aralarından biri seçilir ve ilişkisel modelde birincil anahtar olur.

### 6.2 Zayıf varlık kümesi

Slayttaki tanım: bir varlık kümesinde anahtar bulunamıyorsa (bütün nitelikler bir arada olsa da anahtar olmuyorsa) bu kümeye zayıf varlık kümesi denir. Anahtarı olan varlık kümesine güçlü varlık kümesi denir. İki kural vardır:

- Zayıf varlık kümesi, güçlü bir varlık kümesi ile 1-1 veya N-1 tipinde var olma bağımlı bir bağıntı kurmalıdır. Zayıf varlıktaki bütün elemanlar bu bağıntıda yer almalıdır. Hoca, bunun çoğu zaman N-1 olduğunu söyledi.
- Zayıf varlık kümesindeki, aynı güçlü varlığa bağlı olan varlıkları ayırt edebilmek için ayırt edici nitelik(ler) (AN) tanımlamak gerekir.

İkinci maddenin anlamı şudur: zayıf varlıklar tek başlarına ayırt edilemez. Ama güçlü varlığın biricik bir anahtarı vardır ve bu anahtarın altında, ona bağlı zayıf varlıklar arasında ayırt edici bir nitelik seçilebilir.

**Soru:** Zayıf varlığı biraz açabilir misiniz? **Cevap:** Hoca, notasyonun önce gösterildiğini, ayrıntılı açıklamanın anahtar konusunda geleceğini söyledi; açıklama yukarıdaki tanım ve aşağıdaki örneklerle yapıldı.

### 6.3 Lise-Öğrenci örneği

Slayttaki ilk örnekte LİSE (isim altı çizili) 1 - kayıtlı - N ÖĞRENCİ (öğrNo, altı kesik çizili) vardır; ÖĞRENCİ çift dikdörtgendir ve öğrenci tarafı çift çizgilidir (ekrandan, 00:45:00).

Küçük dünya, Milli Eğitim Bakanlığı'nın Türkiye'deki bütün liseleri ve lise öğrencilerini tuttuğu bir veritabanıdır. Bir lisede birden çok öğrenci olabilir, bir öğrenci tek bir liseye kayıtlıdır; bağıntı 1:N'dir.

- Öğrenci tarafı totaldir: öğrenciysek mutlaka bir liseye kayıtlıyız. Okuldan atılan öğrenci öğrencilik vasfını kaybeder; uzaklaştırma alan öğrenci yine bağlıdır.
- Lise tarafı kısmidir: lise kapanmış ama adı listede duruyor olabilir ya da yeni kurulmuş ve henüz öğrenci almamış olabilir.

Lisenin anahtarı adıdır. Hoca bunun çok güçlü bir anahtar olmadığını, Türkiye'de aynı adlı birçok lise olduğunu, sadeleştirmek için böyle tasarlandığını söyledi. Belki bir ID verilebilir ya da aynı şehirde lise adlarının farklı olduğu varsayımıyla şehir + isim birlikte anahtar olabilir.

Öğrenci tarafında ise müşterinin istediği nitelikler (numara, ad, adres gibi) bir araya gelse bile Türkiye'deki bütün lise öğrencilerini ayırt etmeye yetmez. Yalnız öğrenci numarası tutuluyorsa öğrenci zaten zayıf olmaya mahkûmdur, çünkü farklı liseler aynı numaralandırmayı kullanır. Hoca, müşterinin istediğinin dışına çıkıp fazladan nitelik eklememenin fiziksel tasarımda performans açısından da işe yaradığını söyledi. Bu durumda öğrenci zayıf varlıktır ve öğrNo, her lise içinde öğrencileri ayırt eden ayırt edici niteliktir; altı tam değil kesik kesik çizilir.

### 6.4 Satış formu - Satır örneği

Aynı slayttaki ikinci örnek bir muhasebe veritabanıdır: SatışFormu (satışno altı çizili, tarih, genelToplam kesikli) 1 - SS - N Satır (Satırno, altı kesik çizili). Satır çift dikdörtgen, SS çift baklavadır (ekrandan, 00:45:00).

Her satışa bir satış numarası verilir; hangi tarihte olduğu tutulur; genel toplam türetilmiş niteliktir. Formun içindeki satırların numarası her formda 1, 2, 3, 4 diye gider. Tutulacak bilgi bundan ibaretse Satır güçlü varlık olamaz, zayıf varlıktır. Satır, SatışFormu'na total olarak bağlıdır ve satış numarası altında satır numaraları farklıdır; Satırno ayırt edici niteliktir, SS de belirleyici bağıntıdır.

Hoca belirleyici bağıntının neden çift çizildiğini şöyle açıkladı: zayıf varlık başka varlıklarla da bağıntı içinde olabilir, ama anahtarını belirleyen güçlü varlık bu bağıntıdaki varlıktır. Zayıf varlığı çift çizgiyle belirttiğimiz gibi bu bağıntıyı da çift çizgiyle belirtiriz.

## 7. Bağıntılarda Anahtar Belirleme

Aradan sonra hoca, artık elimizdeki malzemelerle bazı kuralları ezberlemeden çıkarabileceğimizi söyledi. Slayttaki kurallar şunlardır (ekrandan, 01:00:00):

- N-N bağıntı kümesinin anahtarı, bağıntı içerisindeki varlık kümelerinin anahtarlarının hepsidir.
- 1-N bağıntı kümesinin anahtarı N tarafındaki varlığın anahtarıdır.
- 1-1 bağıntı kümesinin anahtarı ise herhangi bir varlık kümesinin anahtarı olabilir.
- Zayıf varlık kümesinin anahtarı, var olma bağıntısı içerisindeki güçlü varlık küme(ler)inin BA'ları + AN'dir.

### 7.1 N-N bağıntıda neden iki anahtar birden?

Hoca sınıfa bu kuralı yorumlamasını sordu; bir öğrenci Employee-Project örneğini önerdi. Works-on bağıntısı da bir settir ve elemanlarının ayırt edilmesi gerekir. Anahtar task-assignment olabilir mi? Hayır; aynı görev birden çok işçiye o projede verilmiş olabilir. Start-date de biricik değildir; aynı gün birden çok kişi başlamış olabilir. Bir işçi P1 ve P2 projelerinde yer alabildiği için tek başına işçi ID'si de biricik değildir.

Öğrenci-ders kümesi üzerinden: E2 birden çok ikilide yer alır, birden çok öğrencisi olan bir dersin kodu da tekrar eder. Aynı ID tekrar edebilir (bir öğrenci birden çok ders alır), aynı ders kodu tekrar edebilir (bir derste birden çok öğrenci vardır), ama aynı (ID, ders kodu) ikilisi bir kez görünür. Bu yüzden N-N'de anahtar ikisi birdendir.

### 7.2 1-N ve 1-1 bağıntılar

Bağıntı 1-N olsaydı ve 100 numaralı öğrenci hem veritabanı hem işletim sistemleri dersini alsaydı, iki kayıt (100, VT) ve (100, İS) olurdu; ID tekrar eder. Ama her derste tek öğrenci olduğu için "VT" yalnız bir kez görünür; bir daha (200, VT) çıkamaz. Yani N tarafının anahtarı yeterlidir.

Department-is-subunit-of-Division örneğinde de durum aynıdır. Bir fakültede birden çok bölüm vardır, bir bölüm yalnız bir fakülteye aittir. Elektrik-Elektronik Fakültesi bağıntı kümesinde birçok kez geçer (Bilgisayar, Kontrol, Elektrik bölümleriyle), ama her bölüm yalnız bir kez geçer. Anahtar N tarafıdır.

1-1 bağıntıda her iki taraftaki varlık bağıntıda bir kez görünür; bu yüzden ikisinden biri anahtar olmaya yeter.

Zayıf varlıkta ise tanım gereği tek başına anahtar yoktur. Satır için anahtar satışNo + satırNo'dur: tek başına satırNo yetmez, ama ikisi birlikte bütün formların bütün satırlarını biricik kılar.

> **Hocanın vurgusu:** Bu kurallar kesinlikle ezbere olmamalı; tanımları anladıktan sonra bu çıkarımları yapabiliyor olmamız lazım.

## 8. Çok Dereceli Bağıntılar

### 8.1 Üçlü bağıntıda anahtar

Üçlü bağıntıda anahtar eleman sayılarına göre değişir ve eleman sayılarını belirlerken kullanılan anlamdan yola çıkarak bulunur. Tek bir varlığın anahtarı hiçbir zaman yeterli değildir; en az iki, en çok üç varlığın anahtarından oluşan bir grup seçilir. Bunun sebebi: bir kenardaki sayı, diğer iki varlıktan birer örnek alınarak belirlenmiştir; dolayısıyla tek bir varlık o kenarı belirlemeye yetmez.

Slaytta üçlü bağıntı için şu not da vardır: yukarıdaki üçlü bağıntıda (ÇALIŞAN-R-PROJE-MAKİNE) iki varlık arasındaki bağıntı, 3. varlıktan bağımsız bir şekilde ifade edilemiyor (ekrandan, 01:10:00).

#### 1-1-1: Technician - uses-notebook - Project

Slayttaki açıklama: bir teknisyen her proje için tam olarak bir notebook kullanır; her notebook her proje için bir teknisyene aittir; bir teknisyen yine de birçok projede çalışıp farklı projeler için farklı notebooklar tutabilir. Fonksiyonel bağımlılıklar (ekrandan, 01:10:00):

```text
emp-id, project-name   -> notebook-no
emp-id, notebook-no    -> project-name
project-name, notebook-no -> emp-id
```

Bir teknisyen bağıntıda bir kez mi görünür? Hayır; başka bir projede başka bir notebook kullanabilir, yani iki kez görünür. Proje ve notebook da tek başlarına tekrar edebilir. Ama (teknisyen, proje) ikilisi bir kez görünür, çünkü o teknisyen o projede tek notebook kullanır; (proje, notebook) da bir kez görünür. Dolayısıyla herhangi iki varlığın anahtarı yeterlidir.

Hoca, bu ince noktaların önemli olduğunu söyledi. Anahtar yanlış seçilirse proje belki yine çalışır, ama daha iyi bir tasarım olmaz: fiziksel olarak hantal bir sistem çıkar, sisteme yük gelir ya da doğruluk tehdit edilir.

#### 1-1-N: Project - assigned-to - Employee - Location

Slayttaki açıklama: bir projeye atanan her çalışan o proje için yalnız bir lokasyonda çalışır, ama farklı projeler için farklı lokasyonlarda olabilir. Belirli bir lokasyonda bir çalışan yalnız bir projede çalışır. Belirli bir lokasyonda bir projeye atanmış birçok çalışan olabilir. Fonksiyonel bağımlılıklar: `emp-id, loc-name -> project-name` ve `emp-id, project-name -> loc-name` (ekrandan, 01:15:00).

Hoca ikilileri tek tek denedi. (Proje, lokasyon) ikilisi: bir projede bir lokasyonda birden çok işçi olduğu için (P1, L1) birçok kez görünür; anahtar olamaz. (Çalışan, lokasyon) ikilisi: bir işçi bir odada yalnız bir projede çalıştığı için bir kez görünür; anahtar olabilir. (Çalışan, proje) da aynı sebeple anahtar olabilir.

#### 1-N-N: Manager - manages - Engineer - Project

Hoca bu örnekte anahtarı sınıfa sordu; bir öğrenci "engineer ve proje" cevabını verdi, hoca doğru dedi. Slayttaki açıklama: belirli bir projede çalışan her mühendisin tam olarak bir yöneticisi vardır; bir projenin her yöneticisi birçok mühendisi yönetebilir; bir mühendisin her yöneticisi o mühendisi birçok projede yönetebilir. Fonksiyonel bağımlılık: `project-name, emp-id -> mgr-id` (ekrandan, 01:15:00).

(Manager, engineer) ikilisi tekrar eder, çünkü Project kenarı N'dir; (manager, project) da tekrar eder. Ama (engineer, project) bir kez görünür, çünkü o mühendis o projede tek kişi tarafından yönetilir. Hoca, diyagramdaki N ve P harflerinin yalnız "çoklu" anlamına geldiğini, başka bir anlam yüklenmemesi gerektiğini belirtti.

#### N-N-N: Employee - skill-used - Project - Skill

Slayttaki açıklama: çalışanlar birçok projeden herhangi birinde birçok yetenek kullanabilir ve her projede çeşitli yeteneklere sahip birçok çalışan vardır. Fonksiyonel bağımlılık yoktur (ekrandan, 01:15:00). Herhangi iki varlık seçilirse ikili tekrar eder; örneğin bir işçi bir projede birden çok yetenek kullandığı için (çalışan, proje) tekrar eder. Bu yüzden üçünün anahtarı birden gerekir.

### 8.2 Üçlü bağıntı ikili bağıntılara bölünebilir mi?

Slayttaki örnekte SUPPLIER (Sname) - SUPPLY (Quantity) - PROJECT (Proj_name) - PART (Part_no) üçlü bağıntısı vardır: bir tedarikçi bir projeye belli miktarda parça tedarik eder (ekrandan, 01:20:00).

Kenarlarda değer yazılmamıştır. Hoca, bazı kitaplarda değer yazılmamışsa çoklu anlamına geldiğini, ama kendisinin değerleri hep yazdığını söyledi.

> **Hocanın vurgusu:** Sınavlarda ve ödevlerde 1 ya da N'yi mutlaka yazın; sonra "burada çokluyu kastettim" demeyin.

Eleman sayıları: bir tedarikçi bir projeye birden çok parça verebilir; bir projenin bir parçası birden çok tedarikçiden alınabilir (50 adetlik ihtiyacın 20'si bir tedarikçiden, 30'u başkasından); bir tedarikçi bir parçayı birden çok projeye verebilir. Hepsi N'dir.

Sağdaki alternatif tasarımda üç ikili bağıntı vardır: SUPPLIER M - SUPPLIES - N PROJECT, SUPPLIER M - CAN_SUPPLY - N PART ve PROJECT M - USES - N PART. Slayttaki soru: "Which one conveys more information?" (Hangisi daha çok bilgi aktarır?) ve altında $(s,j,p) \neq (s,p)(j,p)(s,j)$ yazar.

Hoca'nın cevabı: ikili tasarımda tedarikçinin projeye tedarik yaptığı, projenin parçaları kullandığı ve tedarikçinin parçaları sağlayabildiği bilgisi vardır. Ama "bu tedarikçi bu parçayı hangi projeye sağladı?" bilgisi yoktur ve çıkarılamaz. Üçlü bağıntıdan ise ikili tasarımdaki bütün çıkarımlar yapılabilir; buna ek olarak hangi tedarikçinin hangi projeye hangi parçadan ne kadar verdiği de bilinir. Yani üçlü bağıntı ikilileri kapsar ve daha çok bilgi taşır. Üç ikiliden birer örnek almak, bir (s, j, p) üçlüsünü gerektirmez; ama bir üçlü, üç ikiliyi gerektirir.

### 8.3 Üçlü bağıntının zayıf varlıkla ifadesi

Hoca, "üçlü bağıntıyı ikililerle yapamayız" ifadesinin tam doğru olmadığını söyledi. Slayttaki alt diyagramda SUPPLY bir zayıf varlık olarak çizilmiştir (ekrandan, 01:20:00):

```text
SUPPLIER (Sname)  1 --SS--  N  SUPPLY (Quantity)  N --SPJ-- 1  PROJECT (Proj_name)
                               |
                               N
                              SP
                               1
                             PART (Part_no)
```

SUPPLY zayıftır; kendi anahtarı yoktur, tek niteliği olan Quantity de tekrar edebileceği için anahtar olamaz. SUPPLY, SS, SPJ ve SP belirleyici bağıntılarıyla üç güçlü varlığa bağlanır. Anahtarı üç güçlü varlığın anahtarlarının birleşimi olduğu için üçlü bağıntıya tam denk gelir ve bütün anlamı taşır. Hoca, üçlü bağıntıyla uğraşmak istemeyenlerin bu kalıbı kullanabileceğini söyledi: N-N-N ise üç güçlü varlığa da belirleyici bağıntıyla bağlanılır, diğer durumlarda tasarım farklılaşabilir.

Slaytta bir adım daha ileri giden bir soru da vardır: "One more step further: If we do not want to use weak entity type, how to design?" Bu soru derste cevaplanmadı (Örnek Sorular bölümüne bakın).

### 8.4 Beşli bağıntı: Student - enrolls-in - Class - Room - Day - Time

Slayttaki son örnekte beş varlık vardır: Student, Class, Room, Day, Time. Her kenarda bir soru işareti bulunur (ekrandan, 01:20:00). Küçük dünya bir ders programıdır: bir öğrenci bir derse, belirli bir günde, belirli bir sınıfta (ya da Zoom bağlantısında), belirli bir saatte kayıtlıdır. Örneğin veritabanı dersine cuma günü saat 9'da kayıt olunması.

Kural yine aynıdır: diğer bütün varlıklardan birer örnek alınır, bir cümle kurulur ve o kenardaki eleman sayısı belirlenir.

- Student kenarı: veritabanı dersi, cuma, saat 9, bu sınıf/bağlantı sabitlendiğinde kayıtlı öğrenci sayısı birden fazladır (o an 70 civarı öğrenci); N.
- Class kenarı: bir öğrenci ezbere N dedi; hoca yanlış olduğunu söyledi. Bir öğrenci cuma günü saat 9'da belirli bir sınıfta yalnız bir derse kayıtlı olabilir; aynı anda hem veritabanı hem işletim sistemleri dersini takip edemez. Bu yüzden 1'dir.

Hoca, Time varlığı modelde olmasaydı Class kenarının N olabileceğini söyledi; küçük bir değişiklik sonucu değiştirir. Diğer kenarların belirlenmesini öğrencilere bıraktı.

## 9. EER: Genelleme ve Özelleştirme

ER diyagramının yetmediği ya da yetse de daha iyi tasarım yapılabildiği durumlar için genişletilmiş ER (EER) kullanılır. Bunların başında "IS A" (ait olma) bağıntısı gelir: yolcu gemisi bir gemidir, yük gemisi bir gemidir, ama farklıdırlar. Yukarıdan aşağı bakınca özelleştirme (specialization), aşağıdan yukarı bakınca genelleştirme (generalization) vardır.

### 9.1 Gemi örneği

Slayttaki diyagram (ekrandan, 01:30:00):

```text
                 GEMİ (gNo [anahtar], ağırlık)
                      ||   (çift çizgi: total)
                     (d)   (disjoint)
          ____________|____________
         |                         |
  YOLCUGEMİSİ                  YÜKGEMİSİ
  (yolcuSayısı, kaliteSınıfı)  (yükKapasitesi, yükTürü)
```

Küçük dünyada gemiler numarası ve ağırlığıyla takip edilir. Yolcu gemileri için yolcu sayısı ve kalite sınıfı, yük gemileri için yük kapasitesi ve yük türü (kuru gıda, makine...) tutulur. Özelleştirme yapılmasaydı bütün nitelikler GEMİ'de yer alırdı ve birçok varlık için bazı nitelikler anlamsız olurdu. Veritabanında buna NULL denir: o varlık için anlamı yok ya da bilinmiyor. Alt tiplere ayırmak daha net bir tasarım verir ve gerçek hayatı daha iyi tanımlar.

Slayttaki kısıtlar:

- Katılım kısıtlaması: zorunlu (total) ya da seçimli (partial).
- Ayrıklık kısıtlaması: OR ya da AND.
- 4 farklı kısıtlama tanımlanabilir, ihtiyaca göre kullanılabilir.
- Supertype varlık nitelikleri/anahtarı, subtype varlıklarında geçerlidir.

Gemi örneğinde çift çizgi total anlamına gelir: her gemi iki gruptan birine dahildir. Bu küçük dünyada yolcu ve yük gemisi dışında bir gemi tutulmuyorsa (tanker yük gemisi sayılabilir) bu doğrudur. "d" ise ayrık (disjoint) anlamına gelir: bir yolcu gemisi aynı zamanda yük gemisi olamaz. Bu da müşteriye sorularak belirlenir. Örtüşme (overlap) olsaydı bir varlık iki alt tipte birden yer alabilirdi; örneğin bazı yolcu gemileri yük de taşıyabilir ve hem yolcu sayısı hem yük türü tutulabilirdi.

Üst tip (supertype) ve alt tipler (subtype) arasında, üst tipin bütün nitelikleri alt tipler için geçerlidir: yük gemisinin de numarası ve ağırlığı vardır. Ama yük gemisinin kalite sınıfı yoktur; yolcu gemisinin de yük kapasitesi yoktur.

Dört kombinasyon: total-disjoint, total-overlap, partial-disjoint, partial-overlap.

### 9.2 Diğer iki örnek

- Employee → Manager, Engineer, Technician, Secretary (disjoint, partial): bazı çalışanlar bu gruplardan hiçbirine girmez; arka planda sözleşmeli ya da ara sıra çalışan işçiler olabilir. Gruplar ayrıktır; bir mühendis sekreter, bir sekreter yönetici olamaz (ekrandan, 01:30:00).
- Individual → Employee, Customer (overlap, total): bir mağazayı takip eden bir veritabanı. Kaydedilen herkes ya çalışan ya müşteridir; ama bir çalışan o mağazadan alışveriş yapıp aynı zamanda müşteri olabilir. Örtüşme bu esnekliği sağlar.

Slayttaki alt tiplere giden çizgilerdeki ek işaret (alt küme sembolü) bunların birleşerek genellemeyi oluşturduğunu belirtir; hoca bunun kullanılmasının şart olmadığını söyledi.

## 10. Aggregation (Kümeleme)

Slayttaki tanım: aggregation, bir bağıntıyı (varlık kümeleri ve) bir bağıntı kümesi içerecek şekilde modellemek gerektiğinde kullanılır. Aggregation, bir bağıntı kümesini başka bağıntılara katılım amacıyla bir varlık kümesi gibi ele almayı sağlar (ekrandan, 01:40:00).

Hoca, buradaki aggregation tanımının UML'in standart aggregation tanımıyla bir alakası olmadığını, en azından kendisinin kuramadığını söyledi. Burada aggregation, üçlü bağıntıya bir alternatif olarak tanımlanır.

### 10.1 Sponsorluğun izlenmesi

Slayttaki diyagram:

```text
                Employees (ssn [anahtar], name, lot)
                      | N
                  Monitors (until)
                      | N
  .................................................................
  :  Projects (pid [anahtar], started_on, pbudget)                :
  :      N --- Sponsors (since) --- N  Departments (did [anahtar], :
  :                                      dname, budget)           :
  .................................................................
```

Küçük dünya: bir departman projelere sponsor olur, yani maddi destek verir; bir departman birden çok projeye, bir proje birden çok departmana sponsor olunabilir. Departmanın bütçesi, projenin maliyeti tutulur. Sponsorluğun ne zamandan beri sürdüğü (since) de tutulur. Ayrıca idari kadrodan bir çalışan bu sponsorluk olayını izler (monitor): iş usulüne uygun yürüyor mu, bir yolsuzluk var mı?

Çalışan projeyi ya da departmanı değil, sponsorluk olayını izler. Monitors bağıntısını Sponsors bağıntısına doğrudan bağlamak mümkün değildir; bir bağıntıda en az iki varlık olmalıdır ve bir bağıntıyı başka bir bağıntıya bağlayan bir notasyon yoktur. Bu yüzden Sponsors bağıntısı, kesikli kutuyla bir varlık gibi ele alınır ve Monitors buna bağlanır.

Monitors'un niteliği until'dir: bir çalışan bu sponsorluğu şu tarihe kadar izlemiştir. Örneğin 2000 yılında başlayan ve yirmi yıl süren bir sponsorluğu iki yıl bir çalışan, sonraki yıllarda başka bir çalışan izlemiş olabilir.

### 10.2 Aggregation mı, üçlü bağıntı mı?

Slayttaki notlar: burada aggregation en iyisidir, çünkü "monitors" kendi tanımlayıcı niteliği olan ayrı bir bağıntıdır. Üçlü bağıntıyla tasarlansaydı, "since" niteliği her izleme için tekrar ederdi. "Until" saklanması gerekmiyorsa üçlü bağıntı kullanılabilir.

Hoca, slayttaki bu son maddeyi bir gün önce, kafa karıştıran iki satırın yerine daha basit olsun diye kendisinin eklediğini söyledi. until olmasaydı, sponsorluk belli bir tarihte başlar ve onu bir kişi izlerdi; Monitors kaldırılıp Employee doğrudan Sponsors'a bağlanabilir, üçlü bağıntıda çalışanın rolü "izleyen" olarak yazılabilirdi. Hem since hem until olduğunda ise üçlü bağıntıda, örneğin 2000-2002 arasını bir çalışan, 2002-2008 arasını başka bir çalışan izlediğinde, aynı sponsorluğun since değeri her izleme kaydında tekrar ederdi.

Hoca bunun zor bir örnek olduğunu, her kitapta geçmediğini ve başka bir kitaptan aldığını, ama bu tür durumlarda çok işe yaradığını söyledi.

## 11. UML ile Modelleme

### 11.1 Temel notasyon

UML'de sınıf kutusunun üç bölmesi vardır: sınıf adı, nitelikler ve operasyonlar (ör. Car: vin, mileage; accelerate(), brake()). Veritabanı tasarımında operasyon yoktur; yalnız varlık setleri ve nitelikler tutulur (ekrandan, 01:45:00).

UML'de dört tür ilişki (relationship) vardır:

- Association: Car - Driver, düz çizgi. ER'deki ilk öğrendiğimiz bağıntıdır.
- Generalization: Sedan → Car, içi boş üçgen. Bütün sedanlar bir arabadır; sedan arabanın alt kümesidir.
- Aggregation (Part_of): Car Pool ◇- Car, içi boş baklava. Parçası olma ilişkisi; Car Pool'daki arabalar tek başına da anlamlıdır.
- Composition: Car ◆- Frame, içi dolu baklava. Parça tek başına anlam taşımaz; pencere ancak bir arabanın penceresi olarak bir şey ifade eder.

Slaytın sağ tarafındaki ER karşılıkları (ekrandan, 01:45:00):

| Kavram | UML gösterimi |
|---|---|
| Reflexive association | Employee: manager 1, managed * |
| Binary association | Department * --- 1 Division |
| Ternary association | Skill (skill used, *), Project (assignment, *), Employee (*) bir baklavaya bağlı |
| One-to-one | Department 1 --- manager --- 1 Employee |
| One-to-many | Department 1 --- * Employee |
| Many-to-many | Employee * --- * Project; WorkAssignment ilişki sınıfı (task-assignment, start-date) kesikli çizgiyle bağlı |
| Existence, optional | Department 0..1 --- manager --- 1 Employee |
| Existence, mandatory | Office 1 --- occupant --- 0..* Employee |

Department-Division örneği yine 1:N'dir; UML'de 1 ve * (yıldız) ile gösterilir. Bu gösterimin farkı, eleman sayısının ve var olma durumunun aynı yerde yazılmasıdır. Hoca bunu ER'deki tek/çift çizgiden daha kullanışlı bulduğunu söyledi.

Optional örneğini okurken hoca önce yanlış taraftan başladı, sonra düzeltti. Doğru okuma: Employee yanındaki 1, her departmanın mutlaka bir yöneticisi olduğunu söyler. Department yanındaki 0..1 ise bir çalışanın en fazla bir departmanı yönettiğini ya da hiç yönetmediğini söyler; çalışanların belki yüzde biri departman yönetir.

Mandatory örneğinde: Office yanındaki 1, her çalışanın tam olarak bir ofisi olduğunu söyler (ofissiz çalışan yok, birden çok ofisi olan da yok). Employee yanındaki 0..* ise bir ofiste birden çok çalışan olabileceğini, ofisin boş da kalabileceğini söyler.

Many-to-many örneğinde WorkAssignment, ER'deki works-on bağıntısının iki niteliğini (task-assignment, start-date) taşır. Hoca bunun ayrı bir varlık seti olarak değil, bağıntıya ait iki nitelik olarak düşünüldüğünü vurguladı.

### 11.2 Genelleme, composition ve aggregation yapıları

Slaytın sol tarafında UML genelleme yapıları vardır (ekrandan, 02:00:00): Employee → Manager, Engineer, Technician, Secretary ve Individual → Employee, Customer. İkinci örnekte "Complete enumeration of sub-classes" notu düşülmüştür; ayrıca Employee ve Customer'dan türeyen bir EmpCust sınıfı vardır. Hoca, iki alt sınıfın birlikte alınmasıyla oluşan EmpCust'u da bir genelleştirme olarak anlattı.

Sağ tarafta composition ve aggregation yapıları vardır. Slayttaki tanımlar:

- Composition: parçalar tek başına bulunamaz, bir mana ifade etmiyorlar. Parça, kümeye var olma bağımlıdır. Örnek: Software Product ◆- Program, Electronic Documentation. Program ya da elektronik dokümantasyon tek başına bir anlam taşımaz, ikisi birlikte bir yazılım ürünü olur. Ürünün anahtarı vardır, parçaların tek başına yoktur.
- Aggregation: parçalar kendi başlarına bir mana ifade ediyorlar. Örneğin Course silinse Teacher mevcut kalabilir. Örnek: Course ◇- Teacher, Text Book.

Hoca, composition'ın ER'deki karşılığının zayıf varlık ile güçlü varlık ilişkisi olduğunu söyledi. Aggregation için önce bunun ER'deki genelleştirmeye karşılık geldiğini söyledi, sonra düzeltti: aggregation'da üst tip/alt tip ilişkisi yoktur, Course'un nitelikleri Teacher için geçerli değildir; aggregation daha çok bir bağıntı gibidir. Bu UML aggregation tanımının, bir önceki bölümde ER'ye eklenen aggregation tanımıyla da ilgisi yoktur; o tanım belirli bir kitaba özgüdür.

### 11.3 n-ary bağıntı ve birincil anahtar

UML'de n dereceli bağıntılar bir baklava ve rol adlarıyla çizilir: Student (enrollee), Course (class), Room (location), Day (scheduled day), Time (meeting time) (ekrandan, 02:05:00).

Birincil anahtar «pk» stereotipiyle yazılır, ör. Car: «pk» vin, mileage, color. Composition örneğinde Invoice («pk» inv_num, customer_id, inv_date) ◆— 1..* LineItem («pk» inv_num, «pk» line_num, description, amount) vardır. Bu, satış formu-satır örneğinin aynısıdır: satış numarası ve onun içindeki satır numarası birlikte birincil anahtardır. LineItem tarafındaki 1..*, bir faturada en az bir satır olması gerektiğini söyler; hiç satırı olmayan bir satış formu olamaz, çünkü form bir satış yapıldığı için ortaya çıkar.

UML'de kullanılabilecek çokluk yazımları: 0..*, 0..1, 0..n, 1..n, yalnız n, yalnız 1.

### 11.4 UML ile örnekler

Bölüm-öğrenci örneğinde bölüm tarafındaki 0.. ifadesi bir bölümde hiç öğrenci olmayabileceğini (var olma durumunu), öğrenci tarafındaki 1 (ya da 1..1) her öğrencinin tam olarak bir bölümde olduğunu söyler. Lise-öğrenci örneğinde de ayırt edici nitelik UML'de yazılmıştır. Hoca, burada composition notasyonu da kullanılabileceğini, UML standardında bunun composition olarak geçtiğini hatırladığını, ama kullandığı kaynakta böyle gösterilmediği için kendisinin de öyle yazmadığını söyledi.

Slayttaki büyük UML örneğinde (ekrandan, 02:10:00):

```text
GEMİ (gNo BA, ağırlık)
  └─ genelleme: YOLCUGEMİSİ (yolcuSayısı, kaliteSınıfı), YÜKGEMİSİ (yükKapasitesi, yükTürü)

Personel (pNo BA, pAdı)
  └─ genelleme {zorunlu, OR}: AkdPer (ünvan, dalı), İdariPer (eğitim, görevi)
       AkdPer
         └─ genelleme {zorunlu, OR}: Kadrolu (kadroDer, aylıkMaas),
                                     YarıZamanlı (sözleşmeTar, dersBaşınaÜcr),
                                     Yabancı (ülkesi, dili)

AkdBir (aNo BA, adı, kurTarih) 1..1 ---- 0..* Personel
AkdBir 0..1 ---- 0..1 Kadrolu
```

Gemi örneğinde UML'de genelleme kısıtları çıkmamıştır; ER'de "d" ve çift çizgi yazılırdı. Kısıt notasyonu hatırlanmıyorsa en azından süslü parantez içinde yazmakta fayda vardır. Personel örneğinde {zorunlu, OR} vardır: bütün personel iki gruptan birine dahildir. Hoca önce "iki grup kesişebilir" dedi, sonra düzeltti: OR, ya bu ya o demektir, yani ayrık (disjoint); AND ise ikisinde birden olabilmek, yani örtüşen (overlap) demektir. Hoca disjoint/overlap ifadesini ya da D/O yazmayı daha açık bulduğunu, OR/AND'in kafa karıştırdığını söyledi. Akademik personel de mutlaka üç gruptan birindedir.

AkdBir-Personel arasında genelleme değil, bir bağıntı vardır: bir akademik birimde (ör. Bilgisayar Mühendisliği) birden çok personel çalışır, bir personel bir birimde çalışır. AkdBir-Kadrolu arasındaki 0..1 - 0..1 bağıntısının anlamını hoca sınıfa sordu (Örnek Sorular bölümüne bakın).

Hoca ayrıca bir başka örnekte Bina-Oda composition'ından söz etti: oda numarası farklı binalarda aynı olabilir, bina içinde ise biriciktir. Burada oda zayıf varlıktır ve anahtarı bina numarası + oda numarasıdır. Bölüm-Personel composition'ında ise personelin kendi biricik anahtarı vardır, zayıf varlık yoktur. Demek ki UML'deki composition tanımı ER'deki zayıf varlığa tam denk gelmez: composition görülen her yerde zayıf varlık olmayabilir. Ama composition, parçanın bütünle birlikte olma zorunluluğunu (var olma durumunu) ifade eder.

## 12. COMPANY Veritabanı Örneği

Hoca, laboratuvarda kullanılacak COMPANY (fabrika/şirket) veritabanının gereksinim listesini okudu. Slayttaki gereksinimler (ekrandan, 02:15:00):

- Şirket DEPARTMENT'lara ayrılmıştır. Her departmanın bir adı, numarası ve onu yöneten bir çalışanı vardır. Departman yöneticisinin başlangıç tarihi takip edilir. Bir departmanın birkaç lokasyonu olabilir.
- Her departman birkaç PROJECT'i kontrol eder. Her projenin biricik bir adı, biricik bir numarası vardır ve tek bir lokasyonda bulunur.
- Her EMPLOYEE'nin sosyal güvenlik numarası, adresi, maaşı ve doğum tarihi saklanır.
  - Her çalışan bir departman için çalışır (works for), ama birkaç projede çalışabilir (work on).
  - Bir çalışanın her projede haftada şu an kaç saat çalıştığı takip edilir.
  - Her çalışanın doğrudan amiri (direct supervisor) de takip edilir.
- Her çalışanın birkaç DEPENDENT'ı (bakmakla yükümlü olduğu aile bireyi) olabilir.
  - Her dependent için adı, cinsiyeti, doğum tarihi ve çalışanla yakınlığı takip edilir.

Hoca, müşterinin derdini anlattığı bu tür metinlerden tasarımın %80'inin kolayca çıktığını, kritik ve karar gerektiren %20'lik kısmın zor olduğunu söyledi. Tek bir şirket olduğu için şirket özne olsa da varlık seti değildir. Dependent'lar, sigorta ya da emeklilik sandığı gibi haklardan yararlanmaları için tutulur.

### 12.1 İlk tasarım

Slaytta kırmızıyla işaretlenen öznelerden dört varlık tipi çıkar: DEPARTMENT, PROJECT, EMPLOYEE ve DEPENDENT. İlk nitelikler gereksinim tanımından türetilmiştir (ekrandan, 02:20:00):

| DEPARTMENT | PROJECT | EMPLOYEE | DEPENDENT |
|---|---|---|---|
| number BA | number BA | Ssn BA | name |
| name | name | fName | dependsToEmp |
| manager | location | lName | birthDate |
| managerStartDate | controllingDept | department | relationships |
| locations | | birthDate | |
| | | salary | |
| | | worksOnProjects | |
| | | supervisor | |
| | | adress | |

Department, project ve employee için anahtar seçilebildi; dependent için seçilemedi. İsim, dependsToEmp, birthDate ve relationship anahtar olamaz.

İlk tasarımda bazı nitelikler dikkat çeker: manager ve managerStartDate, departmanın yöneticisinin bir çalışan olduğunu ve bu yönetmenin bir başlangıç tarihi olduğunu söyler. Bunlar departmanın kendi niteliği olmaktan çıkıp bağıntıya dönüşmelidir. controllingDept, proje ile departman arasında bir bağıntıyı; worksOnProjects, çalışan ile proje arasında bir bağıntıyı gerektirir.

**Soru:** Manager'ı employee ile bir bağıntı olarak kurabilir miyiz? Sonuçta manager da bir çalışan. **Cevap:** Evet, manager esasında bir employee'dir ve yönetme olayı departman ile çalışan arasında bir bağıntıdır. Ayrıca employee'deki supervisor niteliği de bir bağıntıyı hissettirir: bir işçinin amiri yine bir işçidir; burada çalışan ile çalışan arasında bir bağıntı kurulur.

### 12.2 Bağıntılara dönüştürülmüş diyagram

Bu adımlardan sonra şu manzara çıkar: EMPLOYEE works for DEPARTMENT, EMPLOYEE manages DEPARTMENT (başlama tarihiyle), EMPLOYEE works on PROJECT ve DEPARTMENT controls PROJECT. Hoca yine, bunun "iki kere iki dört" gibi kesin bir kuralla değil, ana hatlarıyla yapıldığını hatırlattı.

Nihai ER diyagramı (ekrandan, 02:35:00):

```text
EMPLOYEE (Ssn [anahtar], Name(Fname, Minit, Lname), Bdate, Address, Salary, Gender)
DEPARTMENT (Number [anahtar], Name [anahtar], Locations [çok değerli],
            Number_of_employees [türetilmiş])
PROJECT (Number [anahtar], Name [anahtar], Location)
DEPENDENT [zayıf] (Name [ayırt edici], Gender, Birth_date, Relationship)

EMPLOYEE  N -- WORKS_FOR -- 1  DEPARTMENT      (iki taraf total)
EMPLOYEE  1 -- MANAGES (Start_date) -- 1  DEPARTMENT   (departman tarafı total)
DEPARTMENT 1 -- CONTROLS -- N  PROJECT         (proje tarafı total)
EMPLOYEE  M -- WORKS_ON (Hours) -- N  PROJECT  (iki taraf total)
EMPLOYEE (Supervisor 1) -- SUPERVISION -- (Supervisee N) EMPLOYEE   [rekürsif]
EMPLOYEE  1 == DEPENDENTS_OF == N  DEPENDENT   [belirleyici bağıntı, dependent total]
```

DEPENDENT zayıftır: niteliklerin hiçbiri, tek başına ya da birlikte, dependent'ları ayırt etmeye yetmez. Farklı çalışanların aynı adlı ve aynı doğum tarihli çocukları olabilir. Ama bir çalışanın iki çocuğuna aynı adı verdiği görülmemiştir. Bu yüzden belirli bir SSN'ye sahip çalışanın altında name ayırt edici niteliktir ve altı kesik çizilir. DEPENDENTS_OF da belirleyici bağıntı olduğu için çift çizilmiştir. SUPERVISION rekürsif bağıntıdır; yönetilen (supervisee) rolü N'dir, yani bir amir birden çok kişiyi yönetir.

### 12.3 Number_of_employees neden türetilmiş?

Hoca, diyagramdaki Number_of_employees niteliğinin türetilmiş olduğunu hatırlattı ve bunun nasıl hesaplanabileceğini sordu. Cevap: çalışanları departmana göre gruplayıp saymak (SELECT COUNT ... GROUP BY) yeterlidir. Bu küçük SQL cümlesi bir fonksiyon olarak saklanırsa, fonksiyon çağrıldığında sayı otomatik hesaplanır.

> **Ek bilgi (derste anlatılmadı):** Derste tam sorgu yazılmadı. EMPLOYEE tablosunda çalışanın departmanını tutan bir sütun (ör. Dno) olduğu varsayılırsa sorgu büyük olasılıkla `SELECT Dno, COUNT(*) FROM EMPLOYEE GROUP BY Dno;` biçiminde olur. Tablo ve sütun adları ilişkisel modele geçince belirlenecektir.

Saklanırsa ne yük getirir? Bölüme insanlar girip çıkar; her ekleme ya da silmede bu niteliğin de güncellenmesi gerekir. Yaş örneğinde olduğu gibi, değişen bir bilgiyi statik olarak tutmanın anlamı yoktur; gerektiğinde hesaplamak daha makuldür.

Hoca, kendisinin daha çok ER'ye alıştığını, ama UML'in de günümüzde birçok tasarımda kullanıldığını söyledi. Aynı COMPANY tasarımının UML karşılığının da çalışılmasını istedi.

## 13. İlk Tasarım Sonrası İyileştirmeler

### 13.1 Dönüşüm kuralları

Slayttaki kurallar (ekrandan, 02:25:00):

- Eğer mevcut nitelik başka bir varlığa işaret ediyorsa: nitelik → bağıntı haline dönüşmeli.
- Eğer mevcut nitelik çok değer alabiliyorsa: nitelik → varlık kümesi haline dönüşmeli.
- Eğer mevcut varlık kümesi sadece 1 niteliğe sahip ve bir bağıntısı varsa: varlık kümesi → nitelik haline dönüşmeli.
- Varlık kümeleri arasında "genelleme" mümkünse yapılmalı. Yukarıdan aşağıya (top-down), aşağıdan yukarıya (bottom-up) yaklaşımlar kullanılmalı.
- Bağıntıların dereceleri tekrar değerlendirilmeli, gerekirse "kümeleme" ile daha açık yapılanmalar kullanılmalı.

COMPANY örneğinde ilk kural controllingDept ve manager için uygulandı. İkinci kural için hoca iki niteliği karşılaştırdı: worksOnProjects de çok değerlidir, ama başka bir varlığa (PROJECT) işaret ettiği için bağıntıya dönüştü. Locations ise başka bir varlıkla bağıntı içinde olmadığı için çok değerli nitelik olarak kaldı; istenirse ayrı bir varlık kümesine de dönüştürülebilir. Üçüncü kural bu tasarımda karşılaşılmayan bir durumdur. Hoca, bu kuralların el yordamıyla (sezgisel) kurallar olduğunu, uygulanıp uygulanmamasının yine bir meleke meselesi olduğunu söyledi.

### 13.2 Fazlalıkların çıkarılması

Slayttaki kural: bir bağıntı diyagramdan çıkarıldığı zaman bilgi kaybı olmuyorsa, bu bağıntının fazladan/gereksiz (redundant) olduğuna karar verilmiş olur. Genelde diyagramdaki çevrimler kontrol edilir; çevrim içindeki bir bağıntının fazladan olma ihtimali vardır (ekrandan, 02:30:00).

Bu adım önemlidir, çünkü diyagramdaki her varlık ve bağıntı ilişkisel modelde ayrı bir tabloya dönüşecek ve sisteme ayrı bir yük getirecektir. Bu yüzden diyagram çizildikten sonra üzerinden geçilip fazlalık aranmalıdır.

Slayttaki örnek:

```text
GRADE_ASSIGNMENT  * -- has -- 1  GRADE
GRADE_ASSIGNMENT  * -- has -- 1  SECTION
GRADE_ASSIGNMENT  * -- assigns -- 1  PROF
SECTION           * -- teaches -- 1  PROF
```

Küçük dünya: bir öğrenciye bir section'da bir not verilir ve notu profesör verir. Slayttaki soru: bir SECTION'a ait not girişi takip ediliyor; girilen bir not (GRADE) bir SECTION için ise ve o SECTION bir PROF tarafından veriliyorsa "assigns" bağıntısına ihtiyaç olacak mıdır? Slayttaki cevap: elbette olmayacaktır.

Hoca'nın açıklaması: bir profesör bir section'da not verdiyse o section'ı veren profesördür. Section tek profesör tarafından veriliyorsa notu veren profesör section üzerinden bulunabilir; assigns gereksizdir. Ancak bu çıkarım için section-profesör bağıntısının section tarafından bakıldığında 1 olması gerekir. Bir section birden çok profesör tarafından verilebiliyorsa (ör. farklı dönemlerde farklı profesörler) notu hangisinin verdiği bilinemez ve assigns gereklidir. Yani bir şey çıkarılırken diğer noktaların bir sakatlık doğurup doğurmadığı değerlendirilmelidir.

Bu iki iyileştirme aşamasından sonra COMPANY'deki dönüşümler yapılır: manager of department "manages" bağıntısına, works on "works on" bağıntısına dönüşür.

### 13.3 İki varlık arasında birden çok bağıntı

Slaytta "in general, more than one relationship type can exist between the same participating entity types" ifadesi vardır. Hoca bunu sınavda sorduğunu ve tuzak soru gibi olduğunu söyledi.

**Soru:** İki varlık seti arasında kaç tane bağıntı tanımlayabiliriz? Bire bir, bire çok, çoka bir, çoka çok mu? **Cevap:** Çeşit olarak dört tür vardır, ama sorulan bağıntının sayısıdır. Bunun bir sınırı yoktur: küçük dünyanın gerektirdiği kadar, onlarca ya da yüzlerce bağıntı olabilir. Employee ile Department arasında çalışma (WORKS_FOR) ve yönetme (MANAGES) olmak üzere iki ayrı olay vardır; başka bir olay çıkarsa başka bir bağıntı tanımlanır. Burada kastedilen aynı olayın farklı örnekleri değil, farklı olaylardır.

> **Hocanın vurgusu:** Bu madde önemli; sınavda soruluyor ve tuzak soru gibi oluyor.

## 14. Diğer Tasarım Örnekleri

Hoca, örnekleri çalışırken önce anlayarak okumayı, sonra çözümü kapatıp gereksinimlerden kendi tasarımını çizerek karşılaştırmayı önerdi. Zor olan, şekle bakıp anlamak değil, küçük dünyayı kâğıda taşımaktır.

### 14.1 Örnek 2: Şehir, ülke ve nehir

Slaytta şehirleri, ülkeleri ve nehirleri gösteren bir veritabanı tasarımı vardır (ekrandan, 02:40:00). İlk tasarım:

```text
ER:  Şehir N == R == 1 Ülke      (iki taraf total)
     Ülke  N -- S == M Nehir     (nehir tarafı total)
UML: Şehir 1..* ---- 1..1 Ülke
     Ülke  1..* ---- 0..* Nehir
```

Bir şehir bir ülkededir, bir ülkede birden çok şehir vardır. Ülke tarafı da totaldir: tek şehirden oluşan bir ülkede bile bir şehir vardır. İkinci bağıntı bir nehrin hangi ülkelerden geçtiğini söyler, ama hangi şehirlerden geçtiğini saklayamaz.

Slayttaki soru: nehirlerin hangi şehirlerden geçtiğini tutmak istersek? İkinci tasarım:

```text
ER:  Şehir N == R -- 1 Ülke
     Şehir N -- S == M Nehir
UML: Şehir 1..* ---- 1..1 Ülke
     Şehir 1..* ---- 0..* Nehir
```

Aynı sayıda malzeme (üç varlık, iki bağıntı) kullanılır, ama nehir ülkeye değil şehre bağlanır. Bir nehir birden çok şehirden geçer, bir şehirden birden çok nehir geçebilir. Nehir bir şehirden geçiyorsa ve o şehir bir ülkeye aitse, nehrin o ülkeden geçtiği de çıkarılabilir. Böylece daha akıllıca bir tasarım olur.

Hoca bir farka da dikkat çekti: bağıntı kümelerinin büyüklüğü farklıdır. Bir nehir 10 ülkeden geçiyorsa ilk tasarımda o nehir için 10 kayıt olur. Her ülkede nehrin geçtiği 10 şehir varsa ikinci tasarımda 100 kayıt olur. Fiziksel olarak daha çok bilgi tutulur, ama tasarım aşamasında fiziksel büyüklüğe çok bakılmaz; o sonraki aşamadır.

### 14.2 Örnek 3: Bölüm ve personel

Slayttaki metin (ekrandan, 02:45:00): bir şirketteki bölümler ve personel bilgilerini tutan Bölüm-Personel veritabanını düşünelim. Her bölüm çok sayıda personele sahiptir ve her personel en fazla bir bölüme bağlıdır. Bir bölümün sadece bir yöneticisi (mutlaka) vardır. Aşağıdaki durumlar birbirinden bağımsız olarak cevaplanacaktır.

Hoca ifadeleri dikkatle okumak gerektiğini vurguladı: tasarımdaki her çizgi, her notasyon bir ifadeye karşılık gelir. "Bir şirketteki" ifadesi tek şirket olduğunu, şirketin varlık seti olmadığını söyler.

Slayttaki sahip bağıntısı B 1..1 ==> sahip 0..* P biçimindedir. P tarafındaki 0..*, bazı bölümlerde (ör. yeni kurulmuş) hiç personel olmayabileceğini söyler. Hoca, B tarafında bir yanlışlık olduğunu belirtti: "her personel en fazla bir bölüme bağlıdır" ifadesi personelin hiçbir bölüme bağlı olmayabileceğini (fakülteye gelmiş ama henüz ataması yapılmamış) de anlatır; bu yüzden B tarafı 1..1 değil 0..1 olmalıdır.

> **Ders sonrası not:** Slaytta sahip bağıntısının bölüm tarafında 1..1 yazar; hocanın derste yaptığı düzeltmeye göre metindeki "en fazla bir bölüme" ifadesiyle uyumlu çokluk 0..1'dir.

Birinci durum ve ikinci durumun çözümü Örnek Sorular bölümündedir.

### 14.3 Örnek 4: Satış formu

Slayttaki satış formu içeriği (ekrandan, 02:50:00):

| SatırNo | ParçaNo | Parçaİsim | Tanım | Miktar | Birim Fiyat | Toplam |
|---|---|---|---|---|---|---|
| 1 | 23645 | ayakkabı | Spor, basketbol | 1 | 110 | 110 |
| 2 | 12674 | gomlek | klasik tarz | 2 | 80 | 160 |
| 3 | ... | | ... | | | |

Formun üstünde SatışNO: 12 ve Tarih: 11.06.2009, altında GenelToplam: 880 yazar. Satır toplamları miktar × birim fiyattır: $1 \times 110 = 110$, $2 \times 80 = 160$. Genel toplam, üç noktayla gösterilen diğer satırları da içerdiği için tabloda görünen iki satırın toplamından (270) büyüktür.

Bu bir mağazanın muhasebe veritabanıdır. Satış formlarında satış numarası vardır; her satışta satılan malzemelerin parça numarası, adı, tanımı, kaç tane satıldığı, birim fiyatı, satır toplamı ve genel toplam tutulur. Veritabanı SATIŞ, PARÇA ve SATIR olmak üzere üç varlık setinden oluşur; aynı parça numarası farklı satırlarda tekrar edebilir. Çözüm Örnek Sorular bölümündedir.

## Örnek Sorular

**1. (derste sözlü, 00:19:15)** Bir çalışanın yaş bilgisi neden veritabanında saklanmaz?

> **Çözüm:** Yaş her yıl değişir; saklanırsa bütün kayıtların sürekli güncellenmesi gerekir. Değişmeyen doğum tarihi saklanır ve yaş gerektiğinde bugünün tarihi - doğum tarihi olarak hesaplanır. Yaş türetilmiş (derived) niteliktir.

**2. (derste sözlü, 00:59:54)** N-N bağıntıda bağıntı kümesinin anahtarı neden iki taraftaki varlıkların anahtarlarının ikisi birdendir? 1-1 bağıntıda neden birinin anahtarı yeterlidir?

> **Çözüm:** N-N'de bir öğrenci birden çok ders aldığı için öğrenci ID'si, bir derste birden çok öğrenci olduğu için ders kodu bağıntı kümesinde tekrar eder. Ama (ID, ders kodu) ikilisi bir kez görünür. 1-N'de N tarafındaki varlık bağıntı kümesinde bir kez görünür. 1-1'de iki taraf da bir kez görünür; biri yeterlidir.

**3. (ekrandan, 01:00:00)** Anahtar belirleme kurallarına göre önceki örneklerdeki bağıntıların anahtarlarını belirleyiniz.

> **Çözüm (derste verilenler):** SatışFormu-Satır (zayıf varlık): Satır'ın anahtarı satışNo + satırNo. Department N - is-subunit-of - 1 Division: N tarafı olan Department'ın anahtarı.

> **Çözüm (derste verilmedi):** Kurallar diğer örneklere uygulanırsa: Employee-works-on-Project (N-N): emp-id + projenin anahtarı. Department-is-managed-by-Employee (1-1): departman ya da çalışan anahtarından herhangi biri. Office-is-occupied-by-Employee (1-N): N tarafı olan Employee'nin anahtarı. Employee-manages-Employee (rekürsif, 1-N): subordinate rolündeki çalışanın anahtarı. Lise-kayıtlı-Öğrenci: öğrenci zayıf olduğu için anahtarı lise ismi + öğrNo.

**4. (ekrandan, 01:10:00)** 1-1-1 Technician - uses-notebook - Project bağıntısında anahtar nedir?

> **Çözüm:** Tek bir varlığın anahtarı yetmez; bir teknisyen farklı projelerde farklı notebooklar kullanabilir. (teknisyen, proje), (teknisyen, notebook) ve (proje, notebook) ikililerinin her biri bir kez görünür. Herhangi iki varlığın anahtarı anahtar olabilir.

**5. (ekrandan, 01:15:00; derste sözlü, 01:14:13)** 1-1-N Project-assigned-to-Employee-Location ve 1-N-N Manager-manages-Engineer-Project bağıntılarında anahtar nedir?

> **Çözüm:** assigned-to'da (proje, lokasyon) tekrar eder, çünkü aynı projede aynı lokasyonda birçok çalışan vardır. Anahtar (çalışan, lokasyon) ya da (çalışan, proje) olur. manages'ta bir öğrencinin cevabı doğruydu: anahtar (engineer, project), çünkü bir mühendis bir projede tek yönetici tarafından yönetilir. N-N-N skill-used bağıntısında ise üç anahtarın hepsi gerekir.

**6. (ekrandan, 01:20:00)** SUPPLIER-SUPPLY-PROJECT-PART üçlü bağıntısı ile SUPPLIES, CAN_SUPPLY, USES ikili bağıntıları arasında hangisi daha çok bilgi aktarır?

> **Çözüm:** Üçlü bağıntı. İkililerden, bir tedarikçinin bir parçayı hangi projeye sağladığı çıkarılamaz: $(s,j,p) \neq (s,p)(j,p)(s,j)$. Üçlü bağıntıdan ise üç ikilinin bilgisi çıkarılabilir, ayrıca miktar (Quantity) üçlüye bağlı tutulur.

**7. (ekrandan, 01:20:00)** One more step further: If we do not want to use weak entity type, how to design? (Zayıf varlık tipi kullanmak istemezsek nasıl tasarlarız?)

> **Çözüm (derste verilmedi):** SUPPLY'a kendine ait bir anahtar (ör. supply_no) verilip güçlü bir varlık yapılabilir. SUPPLY, SUPPLIER, PROJECT ve PART ile N:1 tipinde üç ikili bağıntıyla bağlanır ve Quantity niteliğini taşır. Her SUPPLY kaydı tam olarak bir tedarikçi, bir proje ve bir parçaya bağlı olduğundan bilgi kaybı olmaz. Ancak aynı (tedarikçi, proje, parça) üçlüsünün iki kez girilmemesi artık diyagramla değil, ayrıca tanımlanacak bir kısıtla sağlanır.

**8. (ekrandan, 01:20:00; derste sözlü, 01:25:02)** Student - enrolls-in - Class - Room - Day - Time bağıntısında soru işaretli kenarların eleman sayıları nedir?

> **Çözüm (derste verilenler):** Student kenarı N: belirli bir ders, gün, saat ve sınıfta birçok öğrenci kayıtlıdır. Class kenarı 1: bir öğrenci belirli gün, saat ve sınıfta yalnız bir derse kayıtlıdır. Bir öğrenci ezbere N cevabını vermiş, hoca bunun yanlış olduğunu göstermişti. Time modelde olmasaydı Class kenarı N olabilirdi.

> **Çözüm (derste verilmedi):** Aynı yöntemle, büyük olasılıkla şu varsayımlarla: Room kenarı 1, çünkü bir öğrencinin belirli bir dersi belirli gün ve saatte tek bir sınıfta yapılır. Day kenarı N, çünkü aynı ders aynı sınıfta aynı saatte haftanın birden çok gününde olabilir. Time kenarı N, çünkü aynı ders aynı gün aynı sınıfta birden çok saatte olabilir (ör. ardışık iki saat). Farklı bir ders programı varsayımı bu sonuçları değiştirebilir.

**9. (derste sözlü, 02:10:12)** UML örneğinde akademik birim (AkdBir) ile Kadrolu arasındaki 0..1 - 0..1 bağıntısı nasıl bir küçük dünyayı tarif ediyor olabilir?

> **Çözüm:** Sınıftan cevap gelmedi; hoca cevabı kendisi verdi. Personel ile birim arasındaki "çalışma" bağıntısı zaten ayrıca vardır. Bu 1:1 bağıntı büyük olasılıkla bir yönetme olayıdır: bir kadrolu personel bir birimi yönetir, bir birim de bir kişi tarafından yönetilir. Diyagramda bağıntıya ad verilmemiştir; hoca da bunu tahmin olarak söyledi.

**10. (derste sözlü, 02:23:10)** COMPANY örneğinde manager'ı employee ile bir bağıntı olarak kurabilir miyiz?

> **Çözüm:** Evet. Manager esasında bir employee'dir; yönetme olayı DEPARTMENT ile EMPLOYEE arasında MANAGES bağıntısıdır ve Start_date bu bağıntının niteliğidir. Benzer şekilde supervisor niteliği de EMPLOYEE ile EMPLOYEE arasında rekürsif SUPERVISION bağıntısına dönüşür.

**11. (ekrandan, 02:30:00)** GRADE_ASSIGNMENT örneğinde, girilen bir not bir SECTION için ise ve o SECTION bir PROF tarafından veriliyorsa "assigns" bağıntısına ihtiyaç olacak mıdır?

> **Çözüm:** Olmayacaktır; notu veren profesör section'ın teaches bağıntısından bulunur. Ancak bir section birden çok profesör tarafından verilebiliyorsa (ör. farklı dönemlerde) assigns gerekir, çünkü notu hangi profesörün verdiği section'dan çıkarılamaz.

**12. (derste sözlü, 02:30:53)** İki varlık seti arasında kaç tane bağıntı tanımlayabiliriz?

> **Çözüm:** Bağıntı türü olarak dört çeşit vardır (1:1, 1:N, N:1, N:N), ama bağıntı sayısının sınırı yoktur. Küçük dünyadaki her ayrı olay için ayrı bir bağıntı tanımlanır; ör. EMPLOYEE ile DEPARTMENT arasında WORKS_FOR ve MANAGES.

**13. (derste sözlü, 02:33:06)** COMPANY diyagramındaki Number_of_employees nasıl türetilir, fiziksel olarak saklanırsa sisteme nasıl bir yük getirir?

> **Çözüm:** Çalışanlar departmana göre gruplanıp sayılarak (SELECT COUNT ile GROUP BY) hesaplanır; bu sorgu bir fonksiyon olarak saklanabilir. Saklanırsa her çalışan ekleme ya da silme işleminde bu niteliğin de güncellenmesi gerekir. Değişen bir bilgiyi statik tutmak anlamsızdır.

**14. (ekrandan, 02:40:00)** Şehir-Ülke-Nehir tasarımında nehirlerin hangi şehirlerden geçtiğini tutmak istersek ne yapılır?

> **Çözüm:** Nehir-ülke bağıntısı yerine nehir-şehir bağıntısı kurulur (Şehir N - S - M Nehir; UML'de Şehir 1..* - 0..* Nehir). Nehrin geçtiği ülkeler, geçtiği şehirlerin ait olduğu ülkelerden çıkarılır. Aynı sayıda varlık ve bağıntıyla daha çok bilgi taşınır.

**15. (ekrandan, 02:45:00)** Bölüm-Personel veritabanında (her bölüm çok sayıda personele sahiptir, her personel en fazla bir bölüme bağlıdır, bir bölümün mutlaka tek yöneticisi vardır):
(a) Bir bölümün yöneticisi ancak o bölüme bağlı bir personel olabiliyorsa nasıl bir ER modeli çizilebilir?
(b) Bir bölümün yöneticisi herhangi bir personel olabiliyorsa nasıl bir ER modeli çizilebilir?

> **Çözüm:** (a) Yalnız bir "sahip" bağıntısı yeterlidir: B 1..1 ==> sahip 0..* P. Bu bağıntıya "yöneticimi" adlı bir nitelik (ilişki sınıfı) eklenir; bölümün yöneticisi olan personel için true, diğerleri için false olur. Hoca B tarafının 1..1 değil 0..1 olması gerektiğini söyledi. (b) Yönetici bölüm dışından ya da başka bir bölümden olabileceği için (a)'daki tasarım geçerliliğini kaybeder. Ayrı bir "yönetir" bağıntısı çizilir: B 0..1 <== yönetir 1..1 P. Her bölümün mutlaka tek bir yöneticisi vardır; bir personel ise çoğu zaman yönetici değildir.

**16. (ekrandan, 02:50:00)** Satış formuna karşılık gelen veritabanı SATIŞ, PARÇA ve SATIR olmak üzere 3 varlık setinden oluşmaktadır (aynı ParçaNolu parçalar farklı satırlarda tekrar edebilir). Bu varlık setlerini, özelliklerini ve aralarındaki ilişkileri gösteren ER diyagramını çiziniz.

> **Çözüm (slayttaki çözüm):**
>
> ```text
> SATIŞ (sNO BA, tarih, genelToplam [türetilmiş])
>     1..1 ==> sahip 0..* SATIR (satırNo AN, satırToplamFiyat [türetilmiş])
> SATIR 0..* ==> var 0..1 PARÇA (pNo BA, isim, fiyat, tanım)
>     "var" bağıntısının niteliği: miktar
> ```
>
> SATIR zayıf varlıktır; anahtarı sNO + satırNo'dur. Her satırda bir parça vardır; aynı parça birden çok satırda geçebilir (ör. fatura güncellenip aynı parçadan bir daha eklenmesi). Miktar, satır ile parça arasındaki bağıntıya aittir. Slayttaki nota göre genelToplam ve satırToplamFiyatı türetilmiş niteliklerdir ve kavramsal tasarımda yazılmasa da olur. Hoca, satış formu kesinleştikten sonra genel toplamın bir daha değişmediğini, yani aslında statik olduğunu kabul etti; ama miktar × fiyat çarpımlarından SQL cümlesiyle hesaplanabildiği için saklamaya gerek olmadığını söyledi.

## Dersin Toparlaması

Bu derste ER modelinin bütün temel malzemeleri tamamlandı. Varlık seti ve bağıntının küçük dünyadan nasıl okunduğu, total ve kısmi katılımın gereksinimlerden (gerekirse müşteriye sorarak) nasıl belirlendiği, türetilmiş niteliğin neden saklanmadığı görüldü. Anahtar kavramı süper anahtar, aday anahtar ve birincil anahtar olarak ayrıştırıldı. Anahtarı olmayan zayıf varlık kümelerinin güçlü varlığın anahtarı ile ayırt edici nitelik birlikte tanımlandığı gösterildi. Bağıntılarda ve çok dereceli bağıntılarda anahtarın eleman sayılarından ezbersiz nasıl çıkarıldığı örneklerle işlendi. Üçlü bağıntının ikililerle eşdeğer olmadığı, ama zayıf varlıkla ifade edilebildiği görüldü. EER'de genelleme/özelleştirme kısıtları, bağıntıyı başka bir bağıntıya bağlamak için aggregation ve aynı kavramların UML karşılıkları incelendi.

Son bölümde COMPANY veritabanı gereksinimlerden adım adım tasarlandı. İlk tasarımdan sonra uygulanan iyileştirmeler (niteliği bağıntıya ya da varlığa dönüştürme, genelleme ve gereksiz bağıntıları çıkarma) ve birkaç küçük tasarım örneği üzerinden, küçük bir ifade değişikliğinin tasarımı nasıl değiştirdiği gösterildi. Hoca, kalan örneklerden birkaçının bir sonraki derste çözüleceğini, ardından ilişkisel modele geçileceğini söyledi. ER diyagramlarından tabloların, anahtarların ve yabancı anahtarların nasıl oluşturulacağı orada görülecek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
