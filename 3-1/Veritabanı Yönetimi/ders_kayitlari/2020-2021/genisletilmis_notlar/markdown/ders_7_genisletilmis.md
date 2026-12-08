# Ders 7 Genişletilmiş Notu: İlişkisel Cebirde Join, Semijoin ve Antijoin Sorguları; SQL'e Giriş, GROUP BY, HAVING ve İç İçe Sorgular

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin amacı: sorgulama düşüncesi
- 2. Join ve çok tablolu sorgular
- 3. Semijoin ve antijoin sorguları
- 4. Outer join ile sayım
- 5. İlişkisel cebir ağacı
- 6. SQL'e giriş: DDL ve tablo işlemleri
- 7. SELECT–FROM–WHERE, veri tipleri ve fonksiyonlar
- 8. GROUP BY kuralları ve tipik hatalar
- 9. HAVING
- 10. İç içe sorgular, UNION, ORDER BY ve güncelleme komutları
- Örnek Sorular

## 1. Dersin amacı: sorgulama düşüncesi

Ders ilişkisel cebirin son, en zor sorgularıyla başlayıp SQL'e geçer. Hocaya göre bu dersin en önemli çıktısı, bir sorguyu okuyup kısa sürede yazabilme becerisidir. Bu beceri yalnız dinleyerek değil, makine başında deneyip yanılarak kazanılır. Ders boyunca kullanılan veritabanları (öğrenci kayıt veritabanı ve şirket veritabanı) dört beş tabloluk küçük şemalardır; gerçek hayattaki sorgular da çoğunlukla iki-dört tabloyla bu çapta kalır. Önemli olan buradaki kalıpları başka "küçük dünyalara" uygulayabilmektir.

Öğrenci kayıt veritabanının şeması her slaytın köşesinde durur (ekrandan, 00:05:00):

```text
STUDENT(SId, SName, GradYear, MajorId)
DEPT(DId, DName)
COURSE(CId, Title, DeptId)
SECTION(SectId, CourseId, Prof, YearOffered)
ENROLL(EId, StudentId, SectionId, Grade)
```

Slaytta gösterilen ENROLL verisi şöyledir (ekrandan, 00:20:00):

| EId | StudentId | SectionId | Grade |
|---|---|---|---|
| 14 | 1 | 13 | A |
| 24 | 1 | 43 | C |
| 34 | 2 | 43 | B+ |
| 44 | 4 | 33 | B |
| 54 | 4 | 53 | A |
| 64 | 6 | 53 | A |

## 2. Join ve çok tablolu sorgular

### 2.1 Join'in anlamı ve maliyeti

Join, kartezyen çarpımın ardından bir yüklemle süzmedir (ekrandan, 00:05:00):

$$T_1 \bowtie_p T_2 \equiv \sigma_p(T_1 \times T_2)$$

Arka planda kartezyen çarpım bulunduğu için join sistemin en yüklü işlemlerinden biridir. Hoca, masum görünen DISTINCT'in de aynı sınıfta olduğunu vurguladı: bir sorguda DISTINCT, GROUP BY ve join en yorucu işlemlerdir. Hangi tabloların join edileceği ve yüklemin ne olacağı sorguya göre belirlenir. Yüklem çoğu zaman birbirine işaret eden tablolar arasındaki yabancı anahtar ilişkisine göre şekillenir, ama böyle olmak zorunda değildir.

İlk örnek "bütün öğrenciler ve bölümlerinin adı"dır. Öğrencinin bölüm numarası STUDENT'te, bölüm adı DEPT'tedir; bu yüzden yabancı anahtar üzerinden join yapılır (ekrandan, 00:05:00):

$$Q24:\ STUDENT \bowtie_{MajorId=DId} DEPT$$

### 2.2 Joe'nun 2004'te aldığı notlar

Hoca sorgu yazmadan önce sorunun tam anlaşılmasını ister: arama nerede yapılıyor, istenen bilgi nerede, bu bilgi hangi tablolara dağılmış? Bu sorguda arama anahtarları "Joe" (STUDENT) ve "2004" (SECTION), istenen bilgi ise Grade'dir (ENROLL). Bilgi üç tabloya dağıldığı için üçü birleştirilir: STUDENT ile ENROLL $SId = StudentId$ üzerinden, ara sonuç ile SECTION $SectionId = SectId$ üzerinden.

Slayttaki çözüm, join'den önce yalnız ilgilenilen satırları seçerek daha verimli yazılmıştır (ekrandan, 00:05:00):

```text
Q25: σ SName='Joe' (STUDENT)
Q26: (Q25 JOIN SId=StudentId ENROLL)
Q27: σ YearOffered=2004 (SECTION)
Q28: (Q26 JOIN SectId=SectionId Q27)
Q29: π Grade (Q28)
```

Join sırası farklı da olabilir: önce SECTION ile ENROLL, sonra STUDENT join edilebilir; süzgeçler de sona bırakılabilir. Bunların hepsi mantıksal olarak doğrudur. Hoca, gereksiz bir tabloyla join yapılsa bile veritabanının optimizer'ının bunu büyük olasılıkla ayıklayacağını, sistemin en karmaşık parçasının bu optimizer olduğunu söyledi. Ancak mühendislik yaklaşımı olarak yalnız gereken tablolar üzerinde çalışmak gerekir. Join sırası performansı etkiler, ama hangi sıranın en iyi olduğunu kullanıcı bilemez; sistem sırayı kendisi değiştirir.

Bir kısıt vardır: STUDENT ile SECTION doğrudan join edilemez, çünkü ortak bir nitelikleri yoktur (SId, SName, GradYear, MajorId'nin hiçbiri SECTION'da yok).

### 2.3 Dairesel sorgu: mezuniyet yılında alınan notlar

"Joe'nun mezun olduğu yıl aldığı notlar" (Q29') sorgusunda yıl artık sabit verilmez (ekrandan, 00:10:00). Bilgi yine STUDENT, ENROLL ve SECTION'a dağılmıştır. Aynı çözüm, 2004 yerine $YearOffered = GradYear$ yazılarak kullanılabilir. Bunun için join anında hem YearOffered hem GradYear elde olmalıdır; bu yüzden STUDENT'ten erken bir dikey seçim (izdüşüm) alınmamalıdır.

Bu sorguda yeni bir imkan doğar: $GradYear = YearOffered$ yüklemi STUDENT ile SECTION'ı doğrudan bağlar. Önce Joe'nun kayıtları ile SECTION bu koşulla join edilir; böylece Joe'nun mezuniyet yılında açılan şubeler bulunur. Sonra bu ara sonuç ENROLL ile birleştirilir. Hoca bu adımda önce "SectionId de olabilir, StudentId de" dedi, ardından düzeltti: o yılda açılan şubelerin hepsini Joe almamış olabilir, bu yüzden ENROLL ile koşulun öğrenci üzerinden ($SId = StudentId$) kurulması gerekir.

> **Ders sonrası not:** Ara sonuç yalnız Joe'yu ve o yıl açılan şubeleri içerdiği için, ENROLL ile birleştirirken hem $SId = StudentId$ hem $SectId = SectionId$ koşulu birlikte yazılmazsa sonuç büyük olasılıkla yanlış olur: yalnız SectionId kullanılırsa başka öğrencilerin notları, yalnız StudentId kullanılırsa Joe'nun başka yıllardaki notları da gelir. Slayttaki "3 yüklemden 2'si yeterli" ifadesi, YearOffered = GradYear koşulunun SECTION'a ENROLL üzerinden ulaşıldıktan sonra uygulandığı sıra için geçerlidir.

Slayt bu durumu şöyle özetler (ekrandan, 00:10:00): "select YearOffered=GradYear, only after joining with SECTION; there are 3 predicates to join 3 tables, but only 2 is enough; named as circular query." Normalde $k$ tablo için $k-1$ join koşulu gerekir; burada üç tablo için üç koşul oluşmuştur.

**Soru:** İki koşulu da yazmaya gerek var mı? **Cevap:** Hoca, bu sırada ikisinden birinin yeterli olduğunu söyledi. (Yukarıdaki ders sonrası nota bakın.)

Hoca, bu tür sorguları kendi kurduğunuz veritabanını veriyle doldurup denemenizi önerdi.

### 2.4 En çok A verilen şubeler

Önceki derste "herhangi bir şubede verilen en çok A sayısı" üç adımda bulunmuştu (ekrandan, 00:20:00):

```text
Q18: σ Grade='A' (ENROLL)
Q19: SectionId F Count(EId) (Q18)
Q20: F Max(CountOfEId) (Q19)
```

Slayttaki veride Q18 üç satırdır (EId 14, 54, 64); Q19 şube 13 için 1, şube 53 için 2 verir; Q20 tüm tablo üzerinde gruplamasız çalışır ve 2 bulur.

Şimdi soru "en çok A veren şubeler hangileri?" olur. En büyük değer ile şube başına değerler eşitlenerek join yapılır (ekrandan, 00:25:00):

```text
Q30: (Q20 JOIN MaxCountOfEId=CountOfEId Q19)
Q31: (Q30 JOIN SectionId=SectId SECTION)
```

Buradaki join koşulu da yabancı anahtar değildir; kartezyen çarpımda iki sayının eşit olduğu satırlar yakalanır. En büyük değer birden çok şubede görülebileceği için sonuç tek satır olmak zorunda değildir. Slayttaki veride sonuç yalnız şube 53'tür (python ile doğrulandı).

<!-- BELİRSİZ: Hoca 00:20:31 civarında "30 ve 53" diye iki şube sayıyor; slayttaki Q19 tablosunda yalnız 13 ve 53 var ve en büyük değer (2) yalnız 53'te. -->

Hoca aynı kalıbın "en yüksek maaşı hangi bölümdeki işçi alıyor" gibi sorulara da uyduğunu söyledi: önce gruplayıp her grubun değeri, sonra en büyük değer, sonra eşitleme join'i. Bazı öğrencilerin yaptığı bir hatayı da belirtti: en büyük değeri (2) bulup kağıda yazmak, sonra sorguya "= 2" koymak yanlıştır. SQL ve ilişkisel cebir prosedürel değildir; değer bir değişkende saklanıp aktarılmaz, ara tablo join ile kullanılır.

### 2.5 Self-join: Joe ile aynı bölümdeki öğrenciler

Bir tablonun kendisiyle join edilmesine self-join ya da recursive join denir (ekrandan, 00:25:00). "Joe ile aynı bölümdeki öğrenciler" için yalnız STUDENT tablosu yeterlidir:

```text
Q32: π MajorId (σ SName='Joe' (STUDENT))
Q33: ρ MajorId→JoesMajor (Q32)
Q34: (Q33 JOIN MajorId=JoesMajor STUDENT)
```

Q32'de önce yatay süzgeçle Joe seçilir, sonra dikey seçimle yalnız MajorId alınır. Q33'te nitelik yeniden adlandırılır; slayttaki nota göre yüklemi doğru yazabilmek için bu gereklidir. Burada da Joe'nun bölümünü bulup sorguya "MajorId = bilgisayar" diye sabit yazmak doğru değildir.

Hoca sonucun analizine dikkat çekti: SName birincil anahtar olmadığı için birden çok Joe olabilir. Biri elektronik, biri bilgisayar bölümündeyse sonuç kümesinde iki bölümün öğrencileri birlikte çıkar. Sonuçtaki herkes aynı bölümde değildir, ama her biri "bir Joe ile aynı bölümde olma" koşulunu sağlar.

## 3. Semijoin ve antijoin sorguları

### 3.1 Semijoin

Semijoin, diğer join'lerle de yazılabilir; ama kalıp anlaşıldığında tek satırla iş görülür. Slayt: "Q24 lists pairs of matching records. Sometimes, we only need if there is a match." (ekrandan, 00:30:00)

"En az bir öğrencisi olan bölümler" (list departments that have at least 1 student in their major) sorgusu:

$$Q35:\ DEPT \ltimes_{DId=MajorId} STUDENT$$

Q35, ilk tablonun ikinci tablodaki bir kayıtla eşleşen kayıtlarından oluşur. Bir bölümün DId'si STUDENT'in MajorId sütununda geçiyorsa o bölümde öğrenci vardır. Eşdeğer join yazımı (ekrandan, 00:30:00):

```text
Q36: (DEPT JOIN DId=MajorId STUDENT)
Q37: DId,DName F (Q36)
```

Q36'da öğrencisi olmayan bölümler zaten düşer (onları korumak isteseydik outer join gerekirdi). Q37'de yalnız DEPT tarafındaki nitelikler alınır; slayttaki nota göre groupby operatörü izdüşüm alıp tekrarları atar. DId birincil anahtar olduğu için burada izdüşüm de aynı sonucu verirdi. Hoca, slaytın kenarına semijoinin sonucunun yalnız $R$'nin sütunlarından oluştuğunu ve bir seçim işlemine ($\sigma_p(R)$) benzediğini çizdi (ekrandan, 00:30:00).

"Profesör Einstein'dan ders almış öğrenciler" (ekrandan, 00:30:00):

```text
Q38: σ Prof='Einstein' (SECTION)
Q39: (ENROLL SEMIJOIN SectionId=SectId Q38)
Q40: (STUDENT SEMIJOIN SId=StudentId Q39)
```

Düşünce sırası geriye doğrudur: önce Einstein'ın şubeleri bulunur, sonra bu şubelerden birine ait kayıtlar, sonra bu kayıtlara sahip öğrenciler. STUDENT'e dikey seçim yapılmadığı için öğrencinin bütün nitelikleri gelir.

### 3.2 Antijoin

Antijoin semijoinin tersidir. Hocaya göre sorguda olumsuz bir anlam varsa en azından antijoin akla gelmelidir. "Hiç öğrencisi olmayan bölümler" (list departments that have no students major): DEPT ile STUDENT arasında $DId = MajorId$ koşuluyla antijoin yapılır; STUDENT'in MajorId sütununda hiç geçmeyen bölümler sonuçtur.

### 3.3 Kimsenin F almadığı şubeler

"Find the sections where nobody received a grade of F." Hoca önce yanlış çözümden başladı: SECTION ile ENROLL'u $SectId = SectionId$ üzerinden join edip $Grade \ne 'F'$ koşulu koymak. Bu sorgu, en az bir kişinin F dışında not aldığı şubeleri bulur. Bir şubede hem A alan hem F alan varsa, A alan kayıt yüzünden şube sonuçta çıkar; oysa aranan kimsenin F almadığı şubelerdir.

Doğru düşünce olumsuzdur: önce en az bir F verilmiş kayıtlar bulunur ($Q42:\ \sigma_{Grade='F'}(ENROLL)$), sonra SECTION ile bu küme arasında $SectId = SectionId$ üzerinden antijoin yapılır (Q43). Bu kümede bir satırı olan şube "kimse F almadı" koşulunu sağlamaz ve dışlanır.

### 3.4 "Hiçbiri" ve "hepsi" kalıpları

Hoca olumsuz sorguları iki kalıba bağladı:

- not exists $X$: $X$ koşulunu sağlayan hiçbir satır olmasın. Örnek: F alma koşulu hiç görünmesin. Antijoin ile yazılır.
- for all $X$: kümedeki herkes $X$'i sağlasın. Bu, not exists not $X$ demektir: $X$'i sağlamayan kimse olmasın.

İkinci kalıpta iki olumsuzluk vardır ve bu bölmeyi (division) hatırlatmalıdır; bölmenin açılımında da iki dışlama (iki fark işlemi) vardı. "For all" tipindeki sorgular bölme ile, SQL'de ise iki iç içe NOT EXISTS ile yazılır. Hoca bunların SQL'in en zor noktası olduğunu, bu düşünceyi kurmanın ayrı bir beceri ve zaman gerektirdiğini söyledi.

> **Hocanın vurgusu:** Negatifin negatifi SQL'in en zor kısmıdır; for all tipindeki sorgular bölmeye ya da iki NOT EXISTS'e karşılık gelir.

"Herkesin A aldığı şubeler" (find those sections in which everyone got an A): A dışında not içeren kayıtlar $\sigma_{Grade \ne 'A'}(ENROLL)$ ile bulunur; SECTION ile bu küme arasında antijoin yapılınca A dışında not verilmiş şubeler dışlanır.

### 3.5 Hiç F vermemiş profesörler

"Professors who have never given an F." İlk adım yine antijoini düşünmektir. $Grade \ne 'F'$ ile SECTION–ENROLL join'i, F dışında en az bir not vermiş (ama F de vermiş olabilecek) profesörleri bulur; bu yanlıştır. Doğru çözüm:

```text
Q44: σ Grade='F' (ENROLL)                      F verilmiş kayıtlar
Q45: SECTION SEMIJOIN SectId=SectionId Q44            en az bir F verilmiş şubeler
Q46: ρ Prof→BadProf (Q45)                      bu şubelerin profesörleri: "kötü" profesörler
Q47: SECTION ANTIJOIN Prof=BadProf Q46                kötü profesörlere ait olmayan şubeler
     sonra Prof'a göre gruplanarak tekrarsız profesör listesi
```

Zor olan nokta antijoin koşulunun şube değil profesör üzerinden kurulmasıdır.

**Soru:** Burada yeniden adlandırma yapmak ve koşulu yazmak gerekiyor mu, yazmasak olmaz mı? **Cevap:** Koşul yazılmazsa join natural join olur ve iki taraftaki aynı adlı nitelikler (SectId dahil) üzerinden eşleşir. Q45'teki şubeler SECTION'daki aynı şubelerle eşleşeceği için antijoin yalnız o şubeleri atar, profesörleri değil; istenen sonuç çıkmaz. Aranan, kötü profesör listesinde olmayan profesörlerdir.

Aradan sonra hoca bunu bir örnekle açtı: bir profesör bir şubede hiç F vermemiş, başka bir şubede bir F vermiş olsun. Koşul şube üzerinden kurulursa F'siz şube sonuçta kalır ve profesör "hiç F vermemiş" gibi görünür. Bu yüzden koşul profesörler üzerinden olmalıdır.

### 3.6 Verdiği her şubede F veren profesörler

İlişkisel cebirdeki son ve en zor sorgu: "verdiği her şubede en az bir F vermiş profesörler." Hiç F verilmemiş şubeler daha önce Q43'te bulunmuştu. Bu şubeleri veren profesörler ("iyi" profesörler) bulunur ve SECTION ile profesör üzerinden antijoin yapılarak dışlanır. Kalanlar, F'siz hiçbir şubesi olmayan, yani her şubesinde F vermiş profesörlerdir. Burada iki olumsuzluk vardır ("verilmemiş", "vermemiş"): iki antijoin, yani bölme; SQL'de iki NOT EXISTS.

Hoca, sorgu ağaçları bölümünde bu sorgunun (Q51) ağacını gösterirken slayttaki bir yazım hatasını düzeltti: F verilmiş şubeleri dışlayan antijoinin sonucu "good professor" olarak adlandırılmalıdır, ikinci antijoin ise "bad professor" (her şubesinde F veren) sonucunu verir.

## 4. Outer join ile sayım

STUDENT ile ENROLL full outer join edildiğinde (ekranda gösterildi) ders almış öğrenciler 1, 2, 4 ve 6'dır; 3, 5, 7, 8 ve 9 hiç ders almamıştır. Bu öğrenciler sonuçta görünür ama ENROLL tarafındaki sütunları NULL olur. Bu tabloda full outer join, STUDENT left outer join ENROLL ile aynı sonucu verir: ENROLL'da olup STUDENT'te olmayan bir öğrenci olamaz (yabancı anahtar), yani sağ tarafta eşleşmeyen satır yoktur.

"En az bir ders almış her öğrencinin kayıt sayısı" (show the number of enrollments for each student that has taken at least one course) kolaydır: yalnız ENROLL yeterlidir, StudentId'ye göre gruplanıp COUNT(EId) alınır. COUNT(Grade) risklidir: not henüz girilmemişse Grade NULL olur ve COUNT NULL saymaz. Bu yüzden birincil anahtar sayılır.

"Bütün öğrencilerin kayıt sayısı, sıfır ders alanlar dahil" sorgusunda ENROLL yetmez. STUDENT ile ENROLL left (ya da full) outer join edilir, SId'ye göre gruplanır ve COUNT(EId) alınır. Hoca önce "StudentId'ye göre de olur" dedi, sonra düzeltti: StudentId ENROLL tarafından gelir ve eşleşmeyen öğrenciler için NULL'dır, bu yüzden gruplama korunan taraftaki SId'ye göre yapılmalıdır. COUNT(EId) eşleşmeyenler için 0 verir; COUNT(\*) ise onları 1 sayar. Slayttaki veriyle sonuç: öğrenci 1 → 2, 2 → 1, 4 → 2, 6 → 1, 3, 5, 7, 8, 9 → 0 (sqlite ile doğrulandı; StudentId'ye göre gruplanınca eşleşmeyen beş öğrenci tek bir NULL grubunda birleşiyor).

> **Hocanın vurgusu:** Sorgu yazmak C kodu yazmak gibidir: sözdizimi hatası vermeyen bir sorgu yanlış anlam taşıyabilir. Tekrar tekrar ve makinede denemek gerekir.

## 5. İlişkisel cebir ağacı

<!-- BELİRSİZ: Kayıtta 01:08:49 ile 01:09:22 arasında boşluk var; ağaç anlatımının başı altyazıda yok. -->

Bir ilişkisel cebir ifadesi ağaçla gösterilebilir. Yapraklarda her zaman tablolar (dosyaların açılması), iç düğümlerde operatörler bulunur; son operatör köktedir ve cevap kümesi kökten çıkar. İşleme sırası aşağıdan yukarıdır. Slayttaki ifadeye göre ağaç sorgunun karmaşıklığına ve içerdiği işlemlere dair iyi bir görsel fikir verir. Optimizasyon, sorgu ağacını eşdeğer bir ağaca dönüştürerek yapılır: kullanıcı ifadeyi bir biçimde yazar, optimizer ağacı daha verimli işlenecek hale getirir. Hoca, sınavda "ilişkisel cebir ifadesini yazın ya da ağacını çizin" ya da "bu ağaç ne yapıyor?" tarzında soruların gelebileceğini söyledi.

"Bu ağaç ne yapıyor?" sorusunda adımları sıralamak (A notlarını seçiyor, gruplandırıyor, sayıyor, en büyüğünü buluyor) yeterli değildir; sorgunun anlamı Türkçe olarak analitik biçimde söylenmelidir. Q21 ağacı için cevap: "bir şubede verilen en çok A sayısı kaçtır?" Bu ağacın şubeyi de bulması için alt ağaç (şube başına A sayısı) ile join edilip $CountOfEId = MaxCountOfEId$ koşulu kurulmalıdır.

Hoca, slayttaki ağaçta gruplamanın cebir notasyonuyla yazılmadığını ve bunun kaynaklar arası bir tutarsızlık olduğunu belirtti: doğrusu $\mathcal{F}$'nin sol tarafı boş, sağ tarafı $MAX(CountOfEId)$ olmalıdır, yani bütün tablo üzerinde en büyük değer bulunur.

## 6. SQL'e giriş: DDL ve tablo işlemleri

### 6.1 SQL nedir

SQL bir sorgulama dilidir, programlama dili değildir: değişken tanımlama, döngü gibi yapılar yoktur; kendine özgü bir yapısı vardır. Tarihçesi slaytlarda okunabilir.

### 6.2 CREATE TABLE ve kısıtlar

Laboratuvarda da yapılan şema oluşturma, şirket veritabanı üzerinden hatırlatıldı. DEPARTMENT tablosu oluşturulurken nitelikler, alanları ve kısıtları yanlarına yazılır. Birincil anahtar olan Dnumber için ayrıca NOT NULL yazmaya gerek yoktur; birincil anahtar zaten NULL olamaz. Dname ise bir aday anahtardır ve UNIQUE ile belirtilebilir. Sözdizimi veritabanından veritabanına değişebilir.

Tablo oluşturma sırası önemlidir: var olmayan bir tabloya referans verilemez. DEPT_LOCATIONS, DEPARTMENT'a referans verdiği için DEPARTMENT önce oluşturulmalıdır. Daha zor durum EMPLOYEE'dir: EMPLOYEE kendine (yönetici ilişkisi) referans verir. Çözüm, tabloyu önce bu kısıt olmadan oluşturmak, sonra ALTER TABLE ile kısıtı eklemektir. CONSTRAINT anahtar kelimesiyle kısıtlara ad verilebilir.

### 6.3 Tablo kopyalama

- Veriyle birlikte kopya: `CREATE TABLE EMPLOYEE_COPY AS SELECT * FROM EMPLOYEE` (altyazıdan). Şema da kopyalanır.
- Join sonucundan tablo: "işçiler ve bölüm adları" tablosu, EMPLOYEE ile DEPARTMENT'ı join eden bir alt sorgudan oluşturulur. Hoca bunu bir view ya da geçici ara tablo oluşturmaya benzetti.
- Yalnız şema kopyalamak: aynı komutun WHERE kısmına her zaman yanlış olan bir koşul yazılır. Böylece hiç veri çekilmez, sistem yükü de oluşmaz.

<!-- BELİRSİZ: 00:30'dan sonraki SQL slaytlarının karesi yok; her zaman yanlış koşulun slayttaki birebir yazımı görülmedi. Bu bölümdeki SQL ifadeleri altyazıdaki anlatımdan kurulmuştur. -->

### 6.4 DROP, DELETE, TRUNCATE ve ALTER TABLE

DROP TABLE verinin yanında tanımı (şemayı) da siler; tablo artık hiçbir sorguda anlam taşımaz. DELETE ve TRUNCATE yalnız içerikteki veriyi siler.

ALTER TABLE ile tabloya yeni nitelik eklenebilir, ama eklenen niteliğe baştan NOT NULL kısıtı konamaz (slayt: "the not null constraint is not allowed for such an attribute"). Sütun eklendiği anda bütün satırlarda değeri NULL'dır. Zorunlu olması isteniyorsa önce bütün satırlara veri girilir, sonra ALTER TABLE ile NOT NULL yapılır. Slaytta ALTER TABLE'ın başka kısıtları da sayıldı: var olan bir sütunun boyutu, içinde veri olmasa bile küçültülemez (ör. VARCHAR(20) → VARCHAR(10)); isteğe bağlı bir sütun zorunlu hale getirilemez. Bu kurallar sistemden sisteme değişebilir; hata alınınca dokümantasyona bakmak gerekir.

Bir tablodan sütun çıkarmak gerektiğinde arka planda şu yapılır: istenmeyen sütun hariç yeni bir kopya tablo oluşturulur, eski tablo silinir, yeni tablonun adı değiştirilir. Birincil anahtarın bir parçası olan bir sütun çıkarılmak istenirse sistem izin vermez, çünkü tekillik kısıtı bozulur.

## 7. SELECT–FROM–WHERE, veri tipleri ve fonksiyonlar

### 7.1 SELECT'in anlamı

En küçük SQL ifadesi yalnız SELECT'tir: `SELECT 2*2` 4 döndürür, tarih fonksiyonu seçilirse sistem zamanı gelir. Hoca bir kavram karmaşasına dikkat çekti: SQL'deki SELECT, ilişkisel cebirdeki $\sigma$ (yatay seçim) değil, dikey seçimdir ($\pi$): hangi niteliklerin istendiğini söyler. Koşul (arama anahtarları) WHERE'de, tablolar FROM'da yazılır. Adlandırma tarihsel olarak böyle olmuştur.

### 7.2 Küme ve çoklu küme

İlişkisel cebirin sonuçları kümedir (tekrar içermez). SQL ise çoklu küme (multiset, bag) esaslıdır; tekrar içerebilir. SQL'i küme gibi davrandırmak için birincil anahtar, UNIQUE nitelikler ya da sorgu çıktısında DISTINCT kullanılır. Bunların hiçbiri zorunlu değildir: birincil anahtarı olmayan, bütün satırları aynı bir tablo bile olabilir.

### 7.3 Veri tipleri

Sayısal tipler tam (exact) ve yaklaşık (approximate) diye ikiye ayrılır; bu ayrım verinin makinede nasıl saklandığıyla ilgilidir. NUMERIC, DECIMAL, INTEGER, SMALLINT tam tiplerdir; yaklaşık tipler daha geniş bir aralığı kapsar. NUMERIC(p, s)'de precision ($p$) toplam basamak sayısı, scale ($s$) ondalık noktadan sonraki basamak sayısıdır; tam sayı tiplerinin scale'i yoktur. Hocanın örneğinde NUMERIC(5, 3) bir sütuna çok basamaklı bir ondalık sayı yazılırsa noktadan sonraki üç basamak saklanır, gerisi atılır. En verimli veri tipini seçmek performansı etkiler ve uzmanlık ister. Alfasayısal tipler (VARCHAR, CHAR), tarih ve uzamsal tipler de vardır.

> **Ek bilgi (derste anlatılmadı):** Yaklaşık sayısal tipler büyük olasılıkla REAL, FLOAT ve DOUBLE PRECISION'dır; bunlar kayan noktalı gösterimle saklandığı için bazı ondalık değerleri tam olarak tutamaz. Para gibi kesinlik isteyen değerler için NUMERIC/DECIMAL tercih edilir.

### 7.4 Yerleşik fonksiyonlar ve öğrenci veritabanında basit sorgular

Slaytta yaygın SQL tarih ve aralık fonksiyonları listelendi. Örneğin bir alt dize aranabilir; hoca "substring Einstein from 2..." diye okudu. Bu fonksiyonlar ezberlenmez, ihtiyaç oldukça dokümantasyona bakarak öğrenilir.

<!-- BELİRSİZ: SUBSTRING örneğinin slayttaki tam parametreleri okunamadı ("from 2.3" diye duyuldu); SUBSTRING('Einstein' FROM 2 FOR 3) olsaydı sonuç 'ins' olurdu. -->

Öğrenci veritabanında tek tablolu (join'siz) örnekler:

- Her öğrenci için yeni bir kimlik ve mezuniyet on yılı (graduation decade): kimlik, "Student" gibi bir dize ile SId'nin string birleştirmesiyle (concatenation) üretilir; on yıl, GradYear'ın 10'a bölünüp tamsayıya çevrilmesiyle (CAST) bulunur. 2004 → 2000, 2015 → 2010 (python ile doğrulandı).
- Mezuniyetten bu yana geçen yıl: `EXTRACT(YEAR FROM CURRENT_DATE) - GradYear AS AlumniYears`. EXTRACT bugünün tarihinden yılı çeker.
- Öğrenci mezun mu: bir önceki sorgunun AlumniYears değeri sıfırdan büyükse "alumni", değilse "in school" yazan koşullu bir sütun (Q69'a dayanır). Sonuç bütün öğrencileri ve her birinin durumunu listeler.

### 7.5 FROM, kartezyen çarpım ve JOIN ... ON

FROM'a yüklemsiz birden çok tablo yazılırsa kartezyen çarpım oluşur. "Bütün öğrenci adı çiftleri" (all pairs of student names) sorgusu STUDENT'i iki takma adla (S1, S2) kendisiyle çarpar; her ad kendisiyle de eşleşir. "Farklı ad çiftleri" istenirse `S1.SName <> S2.SName` koşulu eklenir ve çarpım join'e dönüşür.

Join koşulu FROM içinde de yazılabilir: `STUDENT S JOIN DEPT D ON MajorId = DId`. Hoca bunun SQL'e 2000'lerden sonra (2003 sürümü olabilir dedi) geldiğini söyledi. Bu yazımın avantajı, left, right ve full outer join'in ancak bu biçimde ifade edilebilmesidir; WHERE'de mümkün değildir.

> **Ders sonrası not:** Hoca JOIN ... ON yazımının 2003 sürümüyle geldiğini düşündüğünü söyledi; bu yazım büyük olasılıkla SQL-92 standardıyla gelmiştir.

Daha çok tablo da birleştirilebilir: "her öğrencinin ders aldığı hocalar" sorgusunda STUDENT, ENROLL ve SECTION iki join koşuluyla birleşir. $k$ tabloyu birleştirmek için $k-1$ join koşulu gerekir. "Öğrencilerin ve profesörlerinin adları" aynı join'in koşullarını WHERE'e taşır. Joe'nun mezuniyet yılındaki notları SQL'de üç tablo ve WHERE'de üç eşitlikle yazılır: $SId = StudentId$, $SectionId = SectId$, $GradYear = YearOffered$; ayrıca $SName = 'Joe'$.

WHERE'deki yüklem AND ve OR ile birleşen alt yüklemler içerebilir; LIKE ve EXTRACT gibi fonksiyonlar da kullanılır. Adının tamamı hatırlanmayan, J ile başlayan öğrenciler LIKE ile aranabilir. CURRENT_USER o an veritabanına bağlı kullanıcıyı verir; örneğin bağlı profesörün derslerinde verdiği notlar listelenebilir.

## 8. GROUP BY kuralları ve tipik hatalar

### 8.1 İşlem sırası ve kurallar

GROUP BY'da sık hata yapıldığı için kurallar dikkatle çalışılmalıdır. İşlem sırası: FROM (tablolar açılır, çarpım ya da join), WHERE (süzgeç), GROUP BY (gruplama), SELECT. Slayttaki kurallar:

- Gruplama nitelikleri GROUP BY'da, kümeleme fonksiyonları SELECT'te (ya da HAVING'de) bulunur. COUNT, MAX, SUM gibi fonksiyonlar WHERE'de olamaz; her grup için ayrı çalışırlar.
- SELECT'te yalnız gruplama nitelikleri bulunabilir; bir nitelik ancak kümeleme fonksiyonu içinde kullanılıyorsa SELECT'e girebilir. SectionId'ye göre gruplanan ENROLL'da Grade SELECT'e çıkamaz, çünkü gruptaki her satırın notu farklıdır; EId ise COUNT(EId) olarak çıkabilir. Hoca bu maddeyi çok önemli diye işaretledi.
- GROUP BY boşsa ve SELECT'te kümeleme fonksiyonu varsa, yalnız kümeleme fonksiyonunun sonucu gösterilebilir. Bu durumda bütün tablo tek bir gruptur; COUNT(EId) toplam satır sayısını, SUM(Salary) bütün maaşların toplamını verir.

Örnek: "her bölümde en küçük ve en büyük mezuniyet yılı". STUDENT yeterlidir; MajorId'ye göre gruplanır, SELECT'te MIN(GradYear) ve MAX(GradYear) yazılır. Birden çok fonksiyon yazılabilir. Gruplama niteliği MajorId SELECT'te görünebilir ama görünmek zorunda değildir.

### 8.2 En çok A verilen şubeler, SQL'de

İlişkisel cebirdeki düşünce aynen izlenir: Q83 önce A alan kayıtları seçer (WHERE önce işlenir), SectionId'ye göre gruplar ve her şubedeki A sayısını bulur; Q84 bunların en büyüğünü bulur; sonra ikisi NumberOfAs = MaxAs koşuluyla join edilir. Hoca iki yanlış kısayol gösterdi:

- Q83 üzerinde tek adımda `SELECT SectionId, MAX(NumberOfAs) FROM Q83`: SELECT'te kümeleme fonksiyonu olduğu için gizli bir boş GROUP BY vardır; bütün tablo tek grup olduğundan SectionId SELECT'te görünemez. Anlam olarak da en büyük değer bulunur ama ona ait şube bulunmuş olmaz.
- `WHERE NumberOfAs = MAX(NumberOfAs)`: kümeleme fonksiyonu WHERE'de hiçbir zaman kullanılamaz.

Bir tablodaki en büyük ya da en küçük değeri bulmak kolaydır; zor olan, en büyük ya da en küçük değeri içeren grubu bulmaktır ve bunun kalıbı yukarıdaki iki adım artı join'dir.

### 8.3 Her öğrencinin adı ve ders sayısı

"Show the name of each student and the number of courses they took" sorgusu adım adım iyileştirildi:

1. Q86: ENROLL StudentId'ye göre gruplanıp her öğrencinin ders sayısı (HowMany) bulunur. Q87: ad için Q86 STUDENT ile join edilir. Slayttaki koşulda "Q.StudentId" yanlış yazılmış, STUDENT tarafında SId olmalı. Slayta göre bu çözüm "teknik olarak doğrudur" ama hiç ders almamış öğrencileri göstermez; raporlamada sıfırlar da görülmek istenebilir.
2. Acele bir düzeltme: Q87'de STUDENT ile Q86'yı full join yapmak (koşul artık FROM'da). Sorun, sayımın join'den önce yapılmış olmasıdır: ders almamış öğrencilerin HowMany değeri 0 değil NULL çıkar.
3. Önce STUDENT ile ENROLL full join edilir, sonra gruplanır ve COUNT(EId) alınır. COUNT NULL saymadığı için ders almayanlar 0 olur. Ad gösterilmek istendiği için gruplama SName'e göre yapılmıştır.
4. Son sorun: SName'e göre gruplama aynı adlı farklı öğrencileri birleştirir; aynı adı taşıyan üç öğrenci varsa sayıları toplanır. "Her öğrenci" dendiği için gruplama SId'ye göre olmalıdır. Ad da gösterilmek isteniyorsa `GROUP BY SId, SName` yazılır. Slayttaki nota göre bunun GROUP BY SId'den farkı yoktur: SId birincil anahtar olduğundan yanına eklenen nitelikler grup sayısını değiştirmez.

Genel kural: SELECT'te görünmesi istenen nitelikler, gruplamaya zarar vermemek şartıyla GROUP BY'a eklenir. Gruplama niteliği birincil anahtar olmasaydı, eklenen nitelikler grup sayısını değiştirebilirdi.

> **Hocanın vurgusu:** Bir sorgu "teknik olarak doğru" olsa da eksik olabilir. Sorguyu kıvamına getirmek için adım adım iyileştirmek gerekir.

### 8.4 Tekrarsız bölüm adları ve gruplamanın maliyeti

"2004'te mezun olan öğrencilerin bölüm adları, tekrarsız" (list of all major department names of students graduating in 2004 with no duplicates): $GradYear = 2004$ olan öğrenciler DEPT ile join edilir; çok öğrenci aynı bölümden mezun olacağı için DName tekrar eder. Tekrarlar DName'e göre gruplamayla atılabilir (ilişkisel cebirde $\mathcal{F}$'nin soluna gruplama niteliği yazmak DISTINCT'in gerçeklemesiydi) ya da DISTINCT ile. 2004'te mezun vermeyen bir bölüm (ör. elektrik) sonuçta çıkmaz.

İkisi de yüklü işlemdir. Sırasız bir listede gruplama için ya sıralanıp gruplar ortaya çıkarılır ya da hashing ile satırlar sepetlere dağıtılır. Sonuç kümesi ana belleğe sığmıyorsa disk üzerinde işlenir ve çok sayıda disk G/Ç'si gerekir. Buradaki WHERE süzgeci sonuç kümesini küçülttüğü için yük biraz azalır.

### 8.5 Farklı bölümlerin sayısı

"Show the number of different majors that students have taken": öğrencisi olan farklı bölümlerin sayısı istenir.

- `SELECT COUNT(DId) FROM DEPT` yanlıştır: bütün bölümleri sayar.
- `SELECT COUNT(MajorId) FROM STUDENT` yanlıştır: tekrar eden MajorId'leri de sayar, yani öğrenci sayısını verir.
- Doğrusu `SELECT COUNT(DISTINCT MajorId) FROM STUDENT`.
- Alternatif (hoca alıştırma olarak önerdi): iki aşamalı sorgu; önce MajorId'ye göre gruplanır, sonra oluşan grupların sayısı sayılır.

## 9. HAVING

HAVING, gruplara uygulanan süzgeçtir; bütün gruplar sonuca çıkmaz. Örnek: "2008'de 4'ten fazla şube veren profesörler" (professors who taught more than 4 sections in 2008).

1. SECTION'dan $YearOffered = 2008$ olanlar seçilir (önce bu süzgeç).
2. Prof'a göre gruplanır, `COUNT(SectionId) AS HowMany` ile her profesörün 2008'de verdiği şube sayısı bulunur.
3. Yanlış yol: HowMany'yi WHERE'e taşıyıp `HowMany > 4` yazmak. İşlem sırası FROM, WHERE, GROUP BY, SELECT olduğundan SELECT'te tanımlanan bir değer o sorgunun başka bir yerinde kullanılamaz.
4. HAVING bilinmiyorsa iki aşamalı çözüm: bu sorgunun sonucu (Q94) üzerinde ikinci bir sorguyla `WHERE HowMany > 4` uygulanır.
5. Kısa çözüm: `GROUP BY Prof HAVING COUNT(SectionId) > 4`. Her grup için koşul sağlanıyorsa o profesör sonuca çıkar.

İşlem sırası FROM, WHERE, GROUP BY, HAVING, SELECT olur. HAVING koşulu gruplar üzerinde bir kümeleme fonksiyonu (COUNT, SUM gibi) içermelidir; başka bir koşul yazılamaz. SELECT en son işlenir ve orada üretilenler bu sorguda kullanılamaz, ancak başka bir sorguda kullanılabilir. Hoca bu sıranın anlaşılması, gerekirse ezberlenmesi ve yazılan sorgunun bu sıraya göre kontrol edilmesi gerektiğini vurguladı.

## 10. İç içe sorgular, UNION, ORDER BY ve güncelleme komutları

### 10.1 IN ve NOT IN

İç içe sorgular ya semijoin ya antijoindir:

$$T_1 \ltimes_{A=B} T_2 \;\Longleftrightarrow\; \texttt{SELECT * FROM T1 WHERE A IN (SELECT B FROM T2)}$$

$T_1$'in satırının çıkması için $A$ değerinin $T_2$'nin $B$ sütununda geçmesi gerekir. Geçmemesi isteniyorsa NOT IN yazılır; bu antijoindir.

- En az bir öğrencisi olan bölümler: DEPT dışta, STUDENT içte; `DId IN (SELECT MajorId FROM STUDENT)`.
- Einstein'dan ders almış öğrenciler: en içte Einstein'ın şubeleri, onu içeren ENROLL kayıtları, onu içeren öğrenciler; iki IN ile. İkisi de olumlu olduğu için kurgusu kolaydır.
- Kimsenin F almadığı şubeler: SECTION'ın SectId'si, F verilmiş ENROLL kayıtlarının SectionId kümesinde NOT IN olmalıdır. $Grade \ne 'F'$ ile IN yazmak yine "en az bir kişinin F dışında not aldığı şubeler"i verir.

### 10.2 UNION ve ORDER BY

UNION iki SELECT'in sonucunu birleştirir; düşünce olarak kolaydır. Sonuçta tekrarlar çıkabilir. İşlem sırasına UNION da eklenince ORDER BY en sona gelir; ORDER BY kullanıcıya bakan bir işlemdir ve bütün işlemlerden sonra sonucu sıralar. Varsayılan sıra artandır; azalan sıra için DESC yazılır.

Örnek: "number of math majors per graduation year, sorted by count descending and then year". GradYear'a göre gruplanıp her yılın öğrenci sayısı (HowMany) bulunur, `ORDER BY HowMany DESC, GradYear` ile sıralanır. Hem sayı hem yıl GROUP BY'dan çıkan bilgiler olduğu için ORDER BY'da kullanılabilir.

> **Ders sonrası not:** Hoca slayttaki sorgunun "math majors" dediği halde matematik bölümüyle ilgili bir WHERE koşulu içermediğini, bunun bir yanlışlık olduğunu belirtti; sorgu bütün bölümler için sayım yapar.

UNION ile birleşen sonucun tamamı üzerinde GROUP BY yapılmak isteniyorsa parantez kullanılmalı ya da birleşim bir alt sorgu yapılıp ikinci bir sorgu yazılmalıdır. Aksi halde sona yazılan GROUP BY yalnız ikinci SELECT'e uygulanır, çünkü WHERE'den sonra işlenir.

### 10.3 INSERT, DELETE ve UPDATE

Hoca güncelleme örneklerinin üzerinden hızlıca geçti ve kendi başınıza incelenmesini istedi:

- INSERT örneği: STUDENT'e SId'si 22, adı John olan bir öğrenci eklenir; MajorId ve GradYear değerleri elle yazılmaz, SId'si 1 olan öğrencinin satırından SELECT ile çekilir. Yani yeni öğrenci, 1 numaralı öğrenciyle aynı bölüm ve mezuniyet yılına sahip olur.
- DELETE örneği: SECTION tablosunun satırlarını siler.
- UPDATE örneği: 20 numaralı bölümün öğrencilerinin GradYear'ını bir artırır ve MajorId'lerini 10 yapar. Hoca bunu 20 numaralı bölümün kapanması gibi yorumladı: yabancı anahtar tanımında böyle bir otomatik davranış tanımlanmadığı için 20 numaralı bölüm silindiğinde öğrencilerin MajorId'si kendiliğinden 10 olmaz; bu UPDATE ile ayrıca yapılır.

### 10.4 Şirket veritabanı ve iki NOT EXISTS

Şirket veritabanındaki örnekler daha sonraya bırakıldı ama çalışılması istendi. Bunların en zoru iki NOT EXISTS içeren sorgudur: "retrieve the name of each employee who works on all the projects controlled by department number 5". 5 numaralı bölümün kontrol ettiği projeleri bulmak kolaydır. Sorguyu zorlaştıran "all" sözcüğüdür: "bu projelerden birinde çalışan" deseydi tek bir iç içe sorgu ya da join yeterdi. "Hepsi" dendiği için bölme gerekir ve SQL'de iki katlı NOT EXISTS ile yazılır. Hoca, slayttaki kümelerin biçimlendirilmesi nedeniyle bu çözümün normalden de karışık göründüğünü, ama özünde normal zorlukta olduğunu söyledi.

### 10.5 View'lar

Normal (regular) view'lar kullanıcıya sorgu yazmayı kolaylaştıran sanal tablolardır. Hoca, ilişkisel cebirde ve SQL'de en çok A veren şubeleri bulurken kullanılan üç ara tablonun da bu amaca hizmet ettiğini hatırlattı. Slaytların sonunda SQL sorgularının genel bir özeti yer alır.

## Örnek Sorular

**Soru 1** (ekrandan, 00:05:00): The grades Joe received during 2004.

> **Çözüm (derste verildi):** $Q25 = \sigma_{SName='Joe'}(STUDENT)$; $Q26 = Q25 \bowtie_{SId=StudentId} ENROLL$; $Q27 = \sigma_{YearOffered=2004}(SECTION)$; $Q28 = Q26 \bowtie_{SectId=SectionId} Q27$; $Q29 = \pi_{Grade}(Q28)$.

**Soru 2** (ekrandan, 00:05:00): (Q29') Find the grades Joe received during his graduation year.

> **Çözüm (derste verildi):** Soru 1'deki join yapılır, ama 2004 yerine SECTION ile birleştirildikten sonra $YearOffered = GradYear$ seçilir. Üç tabloyu birleştirmek için üç yüklem oluşur, ikisi yeterlidir; bu sorguya dairesel sorgu denir. SQL'de WHERE'de $SId = StudentId$, $SectionId = SectId$, $GradYear = YearOffered$ ve $SName = 'Joe'$ yazılır.

**Soru 3** (ekrandan, 00:25:00): The sections that gave out the most A's (remember Q20).

> **Çözüm (derste verildi):** $Q30 = Q20 \bowtie_{MaxCountOfEId=CountOfEId} Q19$; $Q31 = Q30 \bowtie_{SectionId=SectId} SECTION$. Slayttaki veride Q19 = {13: 1, 53: 2}, Q20 = 2, sonuç şube 53 (python ile doğrulandı).

**Soru 4** (ekrandan, 00:25:00): List students that have the same major as Joe.

> **Çözüm (derste verildi):** $Q32 = \pi_{MajorId}(\sigma_{SName='Joe'}(STUDENT))$; $Q33 = \rho_{MajorId \to JoesMajor}(Q32)$; $Q34 = Q33 \bowtie_{MajorId=JoesMajor} STUDENT$. Birden çok Joe varsa hepsinin bölüm arkadaşları sonuca girer.

**Soru 5** (ekrandan, 00:30:00): List departments that have at least 1 student in their major.

> **Çözüm (derste verildi):** $Q35 = DEPT \ltimes_{DId=MajorId} STUDENT$. Eşdeğeri: $Q36 = DEPT \bowtie_{DId=MajorId} STUDENT$, $Q37 = {}_{DId,DName}\mathcal{F}(Q36)$. SQL: `SELECT * FROM DEPT WHERE DId IN (SELECT MajorId FROM STUDENT)`.

**Soru 6** (ekrandan, 00:30:00): The students who took a course from Professor Einstein.

> **Çözüm (derste verildi):** $Q38 = \sigma_{Prof='Einstein'}(SECTION)$; $Q39 = ENROLL \ltimes_{SectionId=SectId} Q38$; $Q40 = STUDENT \ltimes_{SId=StudentId} Q39$. SQL'de iki iç içe IN ile yazılır.

**Soru 7** (derste sözlü, 02:34:54): Einstein sorgusundaki iki IN'in ikisi de NOT IN yapılırsa sorgu ne bulur?

> **Çözüm (derste verildi):** Hoca, Einstein'ın vermediği şubelere ait kayıtları içermeyen öğrencileri, yani bütün derslerini Einstein'dan almış, Einstein dışında hiç ders almamış öğrencileri bulacağını söyledi.

**Soru 8** (derste sözlü, 00:32:20): Find the sections where nobody received a grade of F.

> **Çözüm (derste verildi):** $Grade \ne 'F'$ ile join yanlıştır (en az bir kişinin F dışında not aldığı şubeleri verir). Doğrusu: $Q42 = \sigma_{Grade='F'}(ENROLL)$, $Q43 = SECTION \triangleright_{SectId=SectionId} Q42$. SQL'de `SectId NOT IN (SELECT SectionId FROM ENROLL WHERE Grade = 'F')`.

**Soru 9** (derste sözlü, 00:39:21): Find those sections in which everyone got an A.

> **Çözüm (derste verildi):** A dışında not içeren kayıtlar $\sigma_{Grade \ne 'A'}(ENROLL)$ ile bulunur; SECTION ile bu küme arasında $SectId = SectionId$ üzerinden antijoin yapılır.

**Soru 10** (derste sözlü, 00:41:06): Professors who have never given an F.

> **Çözüm (derste verildi):** $Q44 = \sigma_{Grade='F'}(ENROLL)$; $Q45 = SECTION \ltimes_{SectId=SectionId} Q44$; Prof, BadProf olarak yeniden adlandırılır; $SECTION \triangleright_{Prof=BadProf}$ ile kötü profesörler dışlanır, sonra Prof'a göre gruplanır. Antijoin koşulu profesör üzerinden olmalıdır.

**Soru 11** (derste sözlü, 00:44:43): Verdiği bütün şubelerde en az bir F veren profesörler.

> **Çözüm (derste verildi):** Hiç F verilmemiş şubeler (Q43) bulunur; bu şubelerin profesörleri (iyi profesörler) SECTION'dan profesör üzerinden antijoin ile dışlanır. İki olumsuzluk olduğu için bu bir bölmedir; SQL'de iki NOT EXISTS ile yazılır.

**Soru 12** (derste sözlü, 01:04:45): Show the number of enrollments for each student that has taken at least one course; sonra bütün öğrenciler için (sıfır ders alanlar dahil).

> **Çözüm (derste verildi):** Birincisi: ENROLL, StudentId'ye göre gruplanır, COUNT(EId). İkincisi: STUDENT left/full outer join ENROLL, SId'ye göre gruplanır, COUNT(EId). Slayt verisiyle: 1 → 2, 2 → 1, 4 → 2, 6 → 1; 3, 5, 7, 8, 9 → 0 (sqlite ile doğrulandı).

**Soru 13** (derste sözlü, 02:10:28): Show the name of each student and the number of courses they took (sıfırlar dahil).

> **Çözüm (derste verildi):** Önce STUDENT ile ENROLL outer join, sonra `GROUP BY SId, SName` ve `COUNT(EId)`. Sayımı join'den önce yapmak NULL verir; yalnız SName'e göre gruplamak aynı adlı öğrencileri birleştirir.

**Soru 14** (derste sözlü, 02:20:37): List of all major department names of students graduating in 2004 with no duplicates.

> **Çözüm (derste verildi):** $GradYear = 2004$ olan öğrenciler DEPT ile $MajorId = DId$ üzerinden join edilir; DName'e göre gruplanır ya da `SELECT DISTINCT DName` kullanılır.

**Soru 15** (derste sözlü, 02:24:34): Show the number of different majors that students have taken.

> **Çözüm (derste verildi):** `SELECT COUNT(DISTINCT MajorId) FROM STUDENT`. COUNT(MajorId) öğrenci sayısını, DEPT üzerinde COUNT(DId) bütün bölümleri sayar.

**Soru 16** (derste sözlü, 02:27:33): Professors who taught more than 4 sections in 2008.

> **Çözüm (derste verildi):** `SELECT Prof, COUNT(SectionId) AS HowMany FROM SECTION WHERE YearOffered = 2008 GROUP BY Prof HAVING COUNT(SectionId) > 4`. HowMany'yi WHERE'de kullanmak kurallara aykırıdır.

**Soru 17** (derste sözlü, 02:42:42): Bu INSERT ifadesi ne yapıyor? (STUDENT'e SId, SName, MajorId, GradYear değerleriyle bir kayıt ekleyen ve bir kısmını SELECT ile çeken ifade.)

> **Çözüm (derste verildi):** SId'si 22, adı John olan yeni bir öğrenci eklenir; MajorId ve GradYear değerleri SId'si 1 olan öğrencinin satırından çekilir, yani yeni öğrenci 1 numaralı öğrenciyle aynı bölüm ve mezuniyet yılına sahip olur.

<!-- BELİRSİZ: INSERT ifadesinin slayttaki birebir yazımı görülmedi; anlatım altyazıdan alınmıştır. -->

**Soru 18** (derste sözlü, 02:46:12): Retrieve the name of each employee who works on all the projects controlled by department number 5.

> **Çözüm (derste verilmedi):** Ders sırasında yalnız iki NOT EXISTS gerektirdiği söylendi. Şirket veritabanının büyük olasılıkla kullanılan şemasıyla (EMPLOYEE(Ssn, Fname, Lname, ...), PROJECT(Pnumber, Dnum, ...), WORKS_ON(Essn, Pno, ...)) bir çözüm:

```sql
SELECT E.Fname, E.Lname
FROM EMPLOYEE E
WHERE NOT EXISTS (
    SELECT *
    FROM PROJECT P
    WHERE P.Dnum = 5
      AND NOT EXISTS (
          SELECT *
          FROM WORKS_ON W
          WHERE W.Essn = E.Ssn
            AND W.Pno = P.Pnumber
      )
);
```

> Okunuşu: "5 numaralı bölümün, bu işçinin çalışmadığı hiçbir projesi yoktur." Bu, "for all X = not exists not X" kalıbıdır.

> Bu sorgu sqlite üzerinde küçük bir örnek veriyle denendi: 5 numaralı bölümün iki projesinin ikisinde de çalışan işçiler döndü, yalnız birinde çalışan işçi dönmedi. Şema adları slayttakinden farklı olabilir.

## Dersin Toparlaması

Bu derste ilişkisel cebirin en zor sorguları tamamlandı. Çok tablolu join'de önce sorunun hangi tablolara dağıldığı belirlendi. Dairesel sorgu, eşitleme join'i ile en büyük değeri taşıyan grubu bulma ve self-join örnekleri işlendi. Semijoin "en az bir eşi olan", antijoin "hiç eşi olmayan" kayıtları verir. "Hiç" içeren sorgular antijoinle, "hepsi" içeren sorgular iki olumsuzlukla (bölme, iki antijoin, iki NOT EXISTS) çözülür. Antijoin koşulunun hangi nitelik üzerinden kurulduğu sonucu belirler. Outer join'den sonra COUNT(birincil anahtar) ile sıfırlar yakalanır. Sorgu ağaçları işlem sırasını gösterir ve optimizer bu ağaçları eşdeğer biçimlere dönüştürür.

SQL bölümünde aynı düşünce SQL sözdizimine taşındı. SELECT'in dikey seçim olduğu, SQL'in çoklu küme esaslı olduğu, tablo oluşturma ve değiştirme kuralları ve yerleşik fonksiyonlar görüldü. Ardından GROUP BY'ın işlem sırası ve kuralları, HAVING, IN/NOT IN ile semijoin/antijoin, UNION ve ORDER BY işlendi. Hoca, şirket veritabanındaki iki NOT EXISTS'li bölme sorgusunun ve güncelleme örneklerinin kendi başına çalışılmasını istedi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
