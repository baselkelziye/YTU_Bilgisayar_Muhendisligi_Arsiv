# Ders 3 Çalışma Özeti: ER Modelinde Anahtarlar, Zayıf Varlıklar, Çok Dereceli Bağıntılar, EER ve UML ile Modelleme

## Genel Konular

- Veritabanı tasarımının aşamaları (tekrar)
  - Gereksinimlerin toplanması ve analizi: VT tasarımcısı, veri gereksinimlerini anlamak ve belgelemek için müstakbel kullanıcılarla görüşür. Çıktısı veri gereksinimleri ve uygulama için işlevsel gereksinimlerdir (ekrandan, 00:05:00).
  - Veri gereksinimi "ne saklanacak", işlevsel gereksinim "neler yapılacak" sorusunun cevabıdır.
  - Kavramsal şema: varlık setleri, bağıntılar ve kısıtlamalarla küçük dünyanın tasarımı. Ardından üst seviye modelden gerçekleştirme (ilişkisel) modeline dönüşüm gelir.
  - Ders mantıksal tasarımı kapsar. Fiziksel tasarımın çoğu günümüzde sistem tarafından otomatik yapılır.
  - Tasarımın "2+2=4" gibi kesin bir matematiği yoktur; aynı küçük dünya farklı biçimlerde modellenebilir ve seçim ileride fiziksel sistemi olumlu ya da olumsuz etkiler.
- Varlık seti ve bağıntı kavramları
  - Varlık seti: aynı niteliklere sahip varlıkların kümesi. Gereksinim cümlelerinin özneleri ipucu verir, ama her özne varlık seti olmaz.
  - Kural: varlıklar listeleniyor, sorgulanıyor ve takip ediliyorsa varlık seti tanımlanır. Tek bir üniversitenin veritabanında "üniversite" varlık seti değildir; Türkiye'deki bütün üniversiteler takip ediliyorsa varlık setidir.
  - Bağıntı: varlık setleri arasındaki alaka (bir fiil). Aynı türden birçok ikili bir bağıntı kümesi oluşturur.
- ER notasyonları (ekrandan, 00:20:00)
  - Dikdörtgen varlık, çift çizgili dikdörtgen zayıf varlık, baklava bağıntıdır.
  - Altı çizili nitelik anahtar (biricik), çift çizgili elips çok değerli, dallanan elips birleşik (composite), kesikli elips türetilmiş (derived) niteliktir.
  - Bağıntıdaki tek çizgi kısmi (partial), çift çizgi tam (total) katılımdır. Kenarlardaki 1/N eleman sayısını (cardinality ratio) gösterir.
  - Bağıntının derecesi içindeki varlık sayısıdır. Rekürsif bağıntıda aynı varlık seti iki kez yer alır; burada ve 2'den büyük derecelerde rol adları (manager, subordinate gibi) yazmak tasarımı netleştirir.
- Türetilmiş nitelik
  - Fiziksel olarak saklanmaz, küçük bir fonksiyonla ihtiyaç anında hesaplanır.
  - Örnek: yaş saklanmaz, doğum tarihi saklanır; yaş = bugünün tarihi - doğum tarihi. Yaş her yıl değiştiği için saklanırsa sürekli güncelleme yükü getirir.
- Eleman sayısı (cardinality ratio) ve var olma bağımlılığı
  - Dört kombinasyon: 1:1, 1:N, N:1, N:N.
  - Var olma bağımlılığı: B'deki her b varlığı A'daki bir a varlığıyla mutlaka bağıntı kurmak zorundaysa B, A'ya var olma bağımlıdır (A birincil, B ikincil varlık). Bu, total katılımdır (ekrandan, 00:25:00).
  - Department 1 - is-managed-by - 1 Employee: her departmanın mutlaka bir yöneticisi vardır (departman tarafı total), çalışanların çok azı yöneticidir (çalışan tarafı kısmi).
  - Office 1 - is-occupied-by - N Employee: boş ofis olmadığı bilgisi müşteriden öğrenildiği için ofis tarafı total; her çalışanın bir ofisi olduğu için çalışan tarafı da total.
- Bağıntı türleri ve örnekleri (ekrandan, 00:30:00)
  - Rekürsif ikili: Employee - manages - Employee (manager rolü 1, subordinate rolü N).
  - İkili: Department N - is-subunit-of - 1 Division.
  - Üçlü (ternary): Employee - uses - Project - Skill, üç kenar da N.
  - N:N bağıntının kendi nitelikleri olabilir: Employee - works-on - Project bağıntısında task-assignment ve start-date.
- Anahtarlar, güçlü ve zayıf varlık kümeleri (ekrandan, 00:40:00)
  - Anahtar: varlık/bağıntı kümesindeki elemanları birbirinden ayırt eden nitelik ya da nitelik grubu.
  - Süper anahtar (superkey): bütün anahtarlar süper anahtardır; bütün niteliklerin birlikte alınması da bir süper anahtardır.
  - Aday anahtar (candidate key, BA): hiçbir öz alt kümesi süper anahtar olmayan süper anahtar, yani minimal süper anahtar. Aday anahtarlardan biri ilişkisel modelde birincil anahtar olur.
  - Zayıf varlık kümesi: bütün nitelikler bir arada olsa da anahtar bulunamayan küme. Güçlü bir varlık kümesiyle 1-1 ya da N-1 tipinde var olma bağımlı bir bağıntı kurmalıdır (çoğu zaman N-1).
  - Ayırt edici nitelik (AN): aynı güçlü varlığa bağlı zayıf varlıkları ayırt eder; altı kesik kesik çizilir. Belirleyici bağıntı da çift çizgiyle çizilir.
- Zayıf varlık örnekleri (ekrandan, 00:45:00)
  - LİSE 1 - kayıtlı - N ÖĞRENCİ: öğrenci numarası farklı liselerde tekrar edebilir; öğrenci zayıf varlık, öğrNo ayırt edici nitelik. Öğrenci tarafı total, lise tarafı kısmi (yeni açılmış ya da kapanmış lise).
  - SatışFormu 1 - SS - N Satır: satır numarası her formda 1, 2, 3 diye başlar; Satır zayıf, Satırno ayırt edici nitelik. genelToplam türetilmiş niteliktir.
- Bağıntılarda anahtar belirleme (ekrandan, 01:00:00)
  - N-N bağıntı kümesinin anahtarı, içindeki varlık kümelerinin anahtarlarının hepsidir.
  - 1-N bağıntı kümesinin anahtarı N tarafındaki varlığın anahtarıdır.
  - 1-1 bağıntı kümesinin anahtarı iki taraftan herhangi birinin anahtarı olabilir.
  - Zayıf varlık kümesinin anahtarı: güçlü varlık kümesinin BA'sı + AN. Örnek: Satır için satışNo + satırNo.
- Çok dereceli (üçlü) bağıntılarda anahtar (ekrandan, 01:10:00 ve 01:15:00)
  - Üçlü bağıntıda tek varlığın anahtarı yeterli değildir; en az iki, en çok üç varlığın anahtarı gerekir.
  - 1-1-1 (Technician-uses-notebook-Project): herhangi iki varlığın anahtarı anahtar olur.
  - 1-1-N (Project-assigned-to-Employee-Location): emp-id + loc-name ya da emp-id + project-name; project + location olamaz.
  - 1-N-N (Manager-manages-Engineer-Project): engineer + project.
  - N-N-N (Employee-skill-used-Project-Skill): üç anahtarın hepsi.
- Üçlü bağıntı ile ikili bağıntılar aynı şey değildir (ekrandan, 01:20:00)
  - SUPPLY(Supplier, Project, Part, Quantity) yerine SUPPLIES, CAN_SUPPLY, USES ikilileri hangi tedarikçinin hangi projeye hangi parçayı verdiğini taşımaz: $(s,j,p) \neq (s,p)(j,p)(s,j)$.
  - Üçlü bağıntı zayıf varlık ile yazılabilir: SUPPLY zayıf varlık olur ve SS, SPJ, SP belirleyici bağıntılarıyla üç güçlü varlığa bağlanır; anahtarı üçünün anahtarlarıdır.
- EER: genelleme ve özelleştirme ("IS A") (ekrandan, 01:30:00)
  - GEMİ (gNo, ağırlık) üst tipi; YOLCUGEMİSİ (yolcuSayısı, kaliteSınıfı) ve YÜKGEMİSİ (yükKapasitesi, yükTürü) alt tipleri. Özelleştirme yapılmazsa birçok varlıkta anlamsız NULL nitelikler oluşur.
  - Katılım kısıtı (zorunlu/total, seçimli/partial) ve ayrıklık kısıtı (disjoint/d, overlap/o) birleşerek dört kısıt verir.
  - Örnekler: gemi (disjoint, total), Employee - Manager/Engineer/Technician/Secretary (disjoint, partial), Individual - Employee/Customer (overlap, total).
  - Üst tipin nitelikleri ve anahtarı alt tiplerde de geçerlidir.
- Aggregation (kümeleme) (ekrandan, 01:40:00)
  - Bir bağıntı kümesini başka bir bağıntıya katılabilen bir varlık gibi ele almayı sağlar.
  - Departments - Sponsors (since) - Projects bağıntısını Employees - Monitors (until) izler. Monitors ayrı ve kendi niteliği olan bir bağıntıdır.
  - Üçlü bağıntı kullanılsaydı her izleme kaydı için since tekrar ederdi. until saklanmayacaksa üçlü bağıntı kullanılabilir.
- UML ile modelleme (ekrandan, 01:45:00)
  - Sınıf kutusu: ad, nitelikler, operasyonlar. VT tasarımında yalnız ad ve nitelikler kullanılır.
  - İlişkiler: association, generalization (Sedan bir Car'dır), aggregation (Car Pool - Car, içi boş baklava), composition (Car - Frame, içi dolu baklava).
  - Çokluklar: 1, *, 0..1, 1..*, 0..* gibi. Bu gösterimde eleman sayısı ve var olma durumu aynı yerde yazılır.
  - Composition: parçalar tek başına anlam taşımaz ve kümeye var olma bağımlıdır (Software Product - Program, Electronic Documentation). Aggregation: parçalar tek başına anlamlıdır; Course silinse Teacher kalabilir (ekrandan, 02:00:00).
  - Birincil anahtar «pk» ile gösterilir. Invoice (pk inv_num) - LineItem (pk inv_num, pk line_num) composition örneği, satış formu-satır örneğine denk gelir (ekrandan, 02:05:00).
- COMPANY veritabanı örneği (ekrandan, 02:15:00 ve 02:35:00)
  - Gereksinimlerden dört varlık seti çıkar: DEPARTMENT, PROJECT, EMPLOYEE, DEPENDENT. Şirket tek olduğu için varlık seti değildir.
  - İlk tasarımda bazı nitelikler (manager, managerStartDate, controllingDept, worksOnProjects, supervisor, department) başka varlığa işaret eder; bunlar bağıntıya dönüştürülür: WORKS_FOR, MANAGES (Start_date), WORKS_ON (Hours), CONTROLS, SUPERVISION, DEPENDENTS_OF.
  - DEPENDENT zayıf varlıktır; ayırt edici niteliği Name'dir. Number_of_employees türetilmiş niteliktir.
- İlk tasarım sonrası iyileştirmeler (ekrandan, 02:25:00 ve 02:30:00)
  - Başka varlığa işaret eden nitelik bağıntıya dönüşmeli.
  - Çok değer alabilen nitelik varlık kümesine (ya da çok değerli niteliğe) dönüşmeli.
  - Tek niteliği ve tek bağıntısı olan varlık kümesi niteliğe dönüşmeli.
  - Mümkünse yukarıdan aşağıya ya da aşağıdan yukarıya genelleme yapılmalı; bağıntı dereceleri yeniden değerlendirilip gerekirse kümeleme kullanılmalı.
  - Fazlalıkların çıkarılması: bir bağıntı çıkarıldığında bilgi kaybı olmuyorsa gereksizdir (redundant). Diyagramdaki çevrimler kontrol edilir.
- Diğer örnekler (ekrandan, 02:40:00, 02:45:00 ve 02:50:00)
  - Şehir-Ülke-Nehir: nehri ülkeye değil şehre bağlamak, aynı sayıda varlık ve bağıntıyla daha çok bilgi taşır.
  - Bölüm-Personel: yönetici yalnız o bölümün personelinden olabiliyorsa "sahip" bağıntısına bir "yönetici mi" niteliği yeter; herhangi bir personel olabiliyorsa ayrı bir "yönetir" bağıntısı gerekir.
  - Satış formu: SATIŞ, SATIR (zayıf), PARÇA; satırToplamFiyat ve genelToplam türetilmiştir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Ezber değil, küçük dünyayı anlamak
  - Her 1 ya da N, total ya da kısmi kararı gereksinimlerden çıkarılmalıdır. Belirsizse müşteriye sorulur ya da makul bir varsayım yazılır.
  - Çalışırken çözümlü diyagramları önce anlayarak okuyup sonra kapatarak kendi çiziminizi karşılaştırma önerildi.
- Eleman sayısını belirleme yöntemi
  - Bir kenara ne yazılacağını bulmak için diğer bütün varlıklardan birer örnek alınıp cümle kurulur. Üçlü ve beşli bağıntılarda da bu kural geçerlidir.
  - Kenara bir şey yazılmamışsa bazı kitaplar bunu çoklu sayar; hoca sınav ve ödevlerde 1 ya da N'nin mutlaka yazılmasını istedi.
- Notasyona uyulması
  - Bu dersin çizim kuralları dışındaki bir çizim hatalı sayılır.
- İki varlık seti arasında kaç bağıntı tanımlanabilir?
  - Hoca bunu sınavda sorduğunu ve tuzak soru gibi olduğunu söyledi. Cevap: sınır yoktur; küçük dünyada her ayrı olay (ör. çalışma ve yönetme) için ayrı bir bağıntı tanımlanır. Bağıntı türü olarak dört çeşit vardır.
- Türetilmiş nitelik saklanmaz
  - Yaş, çalışan sayısı, satır toplamı ve genel toplam gibi değerler ihtiyaç anında hesaplanır. Saklanırsa her ekleme, silme ya da güncellemede değiştirilmeleri gerekir.
- Yanlış anahtar seçimi
  - Tasarım çalışabilir ama hantal olur ya da doğruluğu tehdit edilir.

## Kısa Tekrar Notları

- Varlık seti: takip edilen, listelenen öznelerin kümesi. Bağıntı: fiil.
- Tek çizgi kısmi, çift çizgi total katılım. Çift dikdörtgen zayıf varlık, çift baklava belirleyici bağıntı.
- Altı çizili anahtar, kesik altı çizili ayırt edici nitelik, kesikli elips türetilmiş, çift elips çok değerli nitelik.
- Süper anahtar ⊇ aday anahtar (minimal süper anahtar) ⊇ seçilen birincil anahtar.
- Zayıf varlık: güçlü varlıkla 1-1 ya da N-1, var olma bağımlı; anahtar = güçlünün BA'sı + AN.
- N-N bağıntının anahtarı iki tarafın anahtarı; 1-N'de N tarafı; 1-1'de herhangi biri.
- Üçlü bağıntı: 1-1-1'de herhangi iki, 1-1-N'de N ile 1'lerden biri, 1-N-N'de iki N, N-N-N'de üçü.
- Üçlü bağıntı üç ikili bağıntıya eşit değildir.
- EER: (disjoint/overlap) × (total/partial) = 4 kısıt.
- Aggregation: bağıntı kümesine başka bir bağıntı bağlamak gerektiğinde kullanılır.
- UML: içi dolu baklava composition, içi boş baklava aggregation, üçgen generalization; çokluk ve var olma aynı yerde.
- İyileştirmeler: nitelik → bağıntı, çok değerli nitelik → varlık, tek nitelikli varlık → nitelik, genelleme, gereksiz bağıntıyı çıkar.

## Detaylı Açıklamalar

- Varlık seti mi, değil mi?
  - Aynı kelime iki farklı gereksinimde farklı rol oynayabilir. Tek bir üniversitenin veritabanında "üniversite" bir varlık seti olmaz, çünkü listelenecek birden çok üniversite yoktur. Türkiye'deki bütün üniversiteleri ve öğrencileri takip eden bir sistemde ise üniversite bir varlık setidir. COMPANY örneğinde de tek şirket olduğu için şirket varlık seti değildir.
- Total ve kısmi katılımın küçük dünyadan çıkarılması
  - Department-is-managed-by-Employee örneğinde her departmanın bir yöneticisi olmak zorundadır; hoca bunu "köy muhtarsız olmaz" diye anlattı. Bir milyon çalışan ve yüz departman varsa yalnız yüz çalışan bu bağıntıda yer alır; bu yüzden çalışan tarafı kısmidir.
  - Office-is-occupied-by-Employee örneğinde boş ofis olup olmadığı belirsizdir. Bu, gereksinim analizinde müşteriye sorulur. Boş ofis yoksa ofis tarafı total çizilir. Çalışanın bir ofisi olması ise sormadan bellidir.
- Anahtarın bağıntı tipinden çıkarılması
  - N-N öğrenci-ders bağıntısında aynı öğrenci numarası birden çok derste, aynı ders kodu birden çok öğrencide tekrar eder. Ancak (öğrenci, ders) ikilisi bir kez görünür. Bu yüzden anahtar ikisinin birlikte anahtarıdır.
  - Bağıntı 1-N olsaydı (her derste tek öğrenci), ders kodu bağıntı kümesinde bir kez görünürdü; N tarafının anahtarı yeterli olurdu. Department-is-subunit-of-Division örneğinde de bölüm (N tarafı) bağıntı kümesinde tekrar etmez.
  - Works-on bağıntısının task-assignment ya da start-date nitelikleri anahtar olamaz; aynı görev ya da aynı başlangıç tarihi birden çok kayıtta görülebilir.
- Üçlü bağıntıların okunması
  - Bir kenardaki sayı, diğer iki varlıktan birer örnek alınınca o kenardaki varlıktan kaç tane eşleştiğidir. Employee-uses-Skill-Project örneğinde bir çalışan bir projede birden çok yetenek (C, Java, JavaScript) kullanabildiği için Skill kenarı N'dir.
  - 1-1-N Project-assigned-to-Employee-Location örneğinde aynı proje ve lokasyonda birden çok çalışan olduğu için (proje, lokasyon) ikilisi tekrar eder. Çalışan bir lokasyonda yalnız bir projede çalıştığı için (çalışan, lokasyon) ikilisi tekrar etmez.
  - Ders programı örneğinde (Student-enrolls-in-Class-Room-Day-Time) Student kenarı N'dir. Class kenarı 1'dir, çünkü bir öğrenci belirli gün, saat ve sınıfta yalnız bir derse kayıtlıdır. Time kaldırılsaydı Class kenarı N olurdu.
- Aggregation ile üçlü bağıntının farkı
  - Bir departman bir projeye belli bir tarihten (since) beri sponsor olur. Bu sponsorluğu yıllar içinde farklı çalışanlar sırayla izleyebilir (until). Monitors bağıntısı sponsorluğa bağlanınca since bir kez saklanır, izleme kayıtları ayrı tutulur.
  - Üçlü bağıntıda since her izleme kaydında tekrar ederdi. until gerekmiyorsa üçlü bağıntı ve çalışana "izleyen" rolü yeterlidir.
- UML ile ER arasındaki denklik
  - UML composition, ER'deki zayıf varlık ile güçlü varlık ilişkisine benzer: Bina-Oda örneğinde oda numarası yalnız bina içinde biriciktir. Ancak UML'de composition görülen her yerde zayıf varlık yoktur; Bölüm-Personel composition'ında personelin kendi anahtarı vardır.
  - Ders kaynaklarındaki ER'ye eklenmiş aggregation tanımı, UML'deki aggregation tanımıyla aynı değildir.
  - UML örneğinde genelleme kısıtları {zorunlu, OR} biçiminde yazılmıştır. Hoca OR'u ayrık (disjoint), AND'i örtüşen (overlap) olarak yorumladı ve D/O yazmanın daha açık olduğunu söyledi (ekrandan, 02:10:00).
- Gereksiz bağıntı örneği
  - GRADE_ASSIGNMENT bir SECTION ve bir PROF ile bağlıdır, SECTION da teaches ile tek bir PROF'a bağlıdır. Bir section tek profesör tarafından veriliyorsa, notu veren profesör section'dan çıkarılabilir; assigns bağıntısı gereksizdir.
  - Bir section birden çok profesör tarafından verilebiliyorsa (ör. farklı dönemlerde) notu hangisinin verdiği bilinemez ve assigns gereklidir.
- Örnek 3'teki düzeltme
  - "Her personel en fazla bir bölüme bağlıdır" ifadesi personelin hiçbir bölüme atanmamış olabileceğini de anlatır. Hoca slayttaki sahip bağıntısında bölüm tarafının 1..1 yerine 0..1 olması gerektiğini söyledi.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
