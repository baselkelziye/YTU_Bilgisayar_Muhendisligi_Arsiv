# Ders 7 Çalışma Özeti: İlişkisel Cebirde Join, Semijoin ve Antijoin Sorguları; SQL'e Giriş, GROUP BY, HAVING ve İç İçe Sorgular

## Genel Konular

- Join ve sorgu kurma düşüncesi
  - Join, arka planda kartezyen çarpım ve ardından bir yüklemle süzme içerir: $T_1 \bowtie_p T_2 \equiv \sigma_p(T_1 \times T_2)$ (ekrandan, 00:05:00).
  - Join, DISTINCT ve GROUP BY bir sorgudaki en yüklü işlemlerdir.
  - Sorgu yazarken önce üç soru sorulur: arama nerede yapılıyor (arama anahtarı), istenen bilgi nerede, bu bilgiler hangi tablolara dağılmış. Yalnız gereken tablolar join edilir.
  - Örnekler öğrenci kayıt veritabanı üzerindedir: STUDENT(SId, SName, GradYear, MajorId), DEPT(DId, DName), COURSE(CId, Title, DeptId), SECTION(SectId, CourseId, Prof, YearOffered), ENROLL(EId, StudentId, SectionId, Grade) (ekrandan, 00:05:00).
- Çok tablolu join örnekleri (ekrandan, 00:05:00 ve 00:25:00)
  - Öğrenciler ve bölüm adları: $STUDENT \bowtie_{MajorId=DId} DEPT$.
  - Joe'nun 2004'te aldığı notlar: önce $\sigma_{SName='Joe'}$ ve $\sigma_{YearOffered=2004}$ ile daraltılır, sonra STUDENT–ENROLL–SECTION join edilir, en son $\pi_{Grade}$ alınır.
  - Dairesel sorgu (circular query): "Joe'nun mezun olduğu yıl aldığı notlar". $YearOffered = GradYear$ yüklemi STUDENT ile SECTION'ı doğrudan bağlar; üç tablo için üç yüklem oluşur ama ikisi yeterlidir.
  - En çok A verilen şubeler: önceki derste bulunan en büyük A sayısı (Q20) ile şube başına A sayısı (Q19) $MaxCountOfEId = CountOfEId$ koşuluyla join edilir.
  - Self-join (recursive join): "Joe ile aynı bölümdeki öğrenciler". Joe'nun MajorId'si bulunur, $\rho$ ile JoesMajor olarak yeniden adlandırılır ve STUDENT ile $MajorId = JoesMajor$ üzerinden join edilir.
- Semijoin ve antijoin sorguları
  - Semijoin ($\ltimes$): sol tablonun, sağ tabloda en az bir eşi olan satırları. "En az bir öğrencisi olan bölümler": $DEPT \ltimes_{DId=MajorId} STUDENT$ (ekrandan, 00:30:00).
  - Einstein'dan ders alan öğrenciler: Einstein'ın şubeleri → bu şubelere kayıtlar → bu kayıtların öğrencileri; iki semijoin ile (ekrandan, 00:30:00).
  - Antijoin ($\triangleright$): sol tablonun, sağda hiç eşi olmayan satırları. Sorguda olumsuzluk ("hiç", "kimse") varsa akla antijoin gelmelidir.
  - "Kimsenin F almadığı şubeler": önce F verilmiş kayıtlar bulunur, SECTION ile bunlar arasında antijoin yapılır.
  - "Hiç F vermemiş profesörler" ve "verdiği her şubede en az bir F veren profesörler" sorguları: antijoin koşulu şube üzerinden değil profesör üzerinden kurulur.
- "Hiçbiri" ve "hepsi" kalıpları
  - "not exists X" antijoin ile yazılır.
  - "for all X" $\equiv$ "not exists not X": iki olumsuzluk içerir, bölmeye (division) ya da iki antijoine karşılık gelir; SQL'de iki iç içe NOT EXISTS ile yazılır.
- Outer join ile sayım
  - STUDENT ile ENROLL full (ya da left) outer join edildiğinde ders almamış öğrenciler NULL'larla görünür.
  - Ders almamışları da sıfır olarak saymak için önce outer join, sonra SId'ye göre gruplama ve COUNT(EId) yapılır.
- İlişkisel cebir ağacı
  - Yapraklarda tablolar, iç düğümlerde operatörler, kökte son operatör bulunur. İşlem aşağıdan yukarı yürür, sonuç kümesi kökten çıkar.
  - Optimizer bu ağacı eşdeğer ve daha verimli bir ağaca dönüştürür.
- SQL'e giriş
  - SQL bir sorgulama dilidir, programlama dili değildir: değişken ve döngü yoktur.
  - DDL: CREATE TABLE ile nitelikler, alanlar ve kısıtlar (PRIMARY KEY, FOREIGN KEY, UNIQUE, NOT NULL) tanımlanır. Tablo oluşturma sırası önemlidir.
  - Tablo kopyalama: CREATE TABLE ... AS SELECT. Yalnız şema kopyalamak için WHERE'e hep yanlış olan bir koşul yazılır.
  - DROP TABLE veriyi ve tanımı siler; DELETE ve TRUNCATE yalnız veriyi siler.
  - ALTER TABLE ile yeni sütun eklenir; yeni sütun baştan NOT NULL olamaz.
- SELECT–FROM–WHERE
  - SQL'deki SELECT dikey seçimdir ($\pi$), cebirdeki $\sigma$ değildir. Koşul WHERE'de, tablolar FROM'da yazılır.
  - SQL çoklu küme (multiset, bag) esaslıdır; küme davranışı için PRIMARY KEY, UNIQUE ya da DISTINCT kullanılır.
  - Veri tipleri: tam (NUMERIC, DECIMAL, INTEGER, SMALLINT) ve yaklaşık sayısal tipler; NUMERIC(p, s)'de $p$ toplam basamak, $s$ ondalık basamak sayısıdır.
  - Yerleşik fonksiyonlar: CAST, string birleştirme, EXTRACT(YEAR FROM CURRENT_DATE), SUBSTRING, LIKE, CURRENT_USER ve CASE ile koşullu sütun.
  - FROM'da birden çok tablo kartezyen çarpımdır; JOIN ... ON ile join koşulu FROM içinde yazılabilir. Outer join'ler ancak bu biçimde yazılır.
  - $k$ tabloyu birleştirmek için $k-1$ join koşulu gerekir; dairesel sorguda bir fazlası olur.
- GROUP BY ve HAVING
  - İşlem sırası: FROM → WHERE → GROUP BY → HAVING → SELECT → (UNION) → ORDER BY.
  - SELECT'te yalnız gruplama nitelikleri ve kümeleme fonksiyonları yer alabilir. Kümeleme fonksiyonu WHERE'de kullanılamaz.
  - GROUP BY yazılmadan kümeleme fonksiyonu kullanılırsa bütün tablo tek gruptur; SELECT'te sıradan bir nitelik gösterilemez.
  - HAVING gruplara uygulanan süzgeçtir; koşulunda kümeleme fonksiyonu bulunur.
- İç içe sorgular, UNION ve ORDER BY
  - $T_1 \ltimes_{A=B} T_2$ SQL'de `A IN (SELECT B FROM T2)`, antijoin `A NOT IN (...)` ile yazılır.
  - UNION iki SELECT'in sonucunu birleştirir; ORDER BY birleşimden sonra en son uygulanır, varsayılan sıra artandır, azalan için DESC yazılır.
  - INSERT, DELETE ve UPDATE örnekleri; şirket (company) veritabanında "5 numaralı bölümün bütün projelerinde çalışanlar" gibi bölme gerektiren sorgu iki NOT EXISTS ile yazılır.
  - View'lar sorgu yazmayı kolaylaştıran sanal tablolardır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Dersin asıl kazanımı sorgulama düşüncesidir
  - Amaç istenen sorguyu kısa sürede yazabilmektir. Bu beceri makinede deneyerek, yanılarak kazanılır; örnek veritabanını doldurup sorguları denemek önerildi.
  - Burada öğrenilen kalıplar (öğrenci kayıt, şirket veritabanı gibi 4-5 tablolu küçük dünyalar) başka şemalara uygulanabilmelidir.
- Join sırası mantığı değiştirmez, ortak nitelik ister
  - STUDENT, ENROLL ve SECTION farklı sırada join edilebilir; optimizer sırayı zaten değiştirir. Ama ortak niteliği olmayan iki tablo (ör. STUDENT ile SECTION) normalde doğrudan join edilemez; dairesel sorguda $GradYear = YearOffered$ bu bağı kurar.
  - Join koşulu her zaman yabancı anahtar–birincil anahtar üzerinden olmak zorunda değildir.
- Ara sonucu "kağıda yazıp" sabit olarak kullanmak yanlıştır
  - En büyük A sayısı 2 bulunduktan sonra sorguya "= 2" yazılmaz; ara tablo join ile kullanılır. SQL prosedürel bir dil değildir.
- Self-join'de sonucu analiz etmek
  - SName birincil anahtar olmadığı için birden çok Joe olabilir; o zaman sonuç farklı bölümlerdeki Joe'ların bölüm arkadaşlarının birleşimidir.
- Olumsuz sorgularda tipik hata
  - "Kimsenin F almadığı şubeler" için $Grade \ne 'F'$ ile join yazmak yanlıştır: bu, en az bir kişinin F dışında not aldığı şubeleri verir.
  - Doğrusu, en az bir F verilmiş şubeleri bulup dışlamaktır (antijoin, NOT IN).
- Negatifin negatifi en zor kısımdır
  - "Her şubede F vermiş profesörler" gibi sorgular SQL'in en zor noktasıdır; iki antijoin, bölme ya da iki NOT EXISTS gerektirir.
  - Antijoin koşulu profesör üzerinden kurulmalıdır. Şube üzerinden kurulursa bir şubede F verip başka şubede vermeyen profesör yanlış sınıflanır.
- COUNT NULL saymaz
  - Sayılacak nitelik birincil anahtar (EId) olmalıdır; Grade henüz girilmemiş olabilir. Outer join sonrasında COUNT(EId) sıfırları yakalar.
  - Gruplama nitelikleri eşleşmeyen taraftan (StudentId) değil, korunan taraftan (SId) seçilmelidir.
- Sözdizimi hatası vermeyen ama yanlış anlam taşıyan sorgular
  - Sorgu C kodu gibi dikkat ister: sözdizimi doğru olsa da anlam yanlış olabilir; adım adım iyileştirip makinede denemek gerekir.
  - "Her öğrenci" diyorsa gruplama SId'ye göre yapılır; isim gösterilmek isteniyorsa SName de gruplamaya eklenir. SId birincil anahtar olduğu için grup sayısı değişmez.
- SELECT'te tanımlanan ad WHERE'de kullanılamaz
  - İşlem sırası gereği SELECT en sonda çalışır; grup koşulu HAVING'e yazılır.

## Kısa Tekrar Notları

- $T_1 \bowtie_p T_2 = \sigma_p(T_1 \times T_2)$; join, DISTINCT ve GROUP BY en yüklü işlemlerdir.
- Dairesel sorgu: üç tablo, üç yüklem; iki yüklem yeterli.
- Self-join için $\rho$ ile yeniden adlandırma gerekir.
- Semijoin: "en az bir eşi olan"; antijoin: "hiç eşi olmayan".
- "Hiç / kimse" → antijoin, NOT IN, NOT EXISTS. "Hepsi / her" → not exists not → bölme, iki antijoin, iki NOT EXISTS.
- $Grade \ne 'F'$ ile join, "kimse F almadı" anlamına gelmez.
- Outer join önce, gruplama ve COUNT(EId) sonra yapılırsa sıfırlar görünür.
- SQL SELECT = $\pi$; WHERE = koşul; FROM = tablolar (kartezyen çarpım).
- SQL multiset esaslıdır; DISTINCT, PRIMARY KEY, UNIQUE ile küme davranışı elde edilir.
- İşlem sırası: FROM, WHERE, GROUP BY, HAVING, SELECT, UNION, ORDER BY.
- SELECT'te yalnız gruplama nitelikleri ve kümeleme fonksiyonları; WHERE'de kümeleme fonksiyonu yok.
- GROUP BY yoksa kümeleme fonksiyonu bütün tabloda çalışır (gizli boş GROUP BY).
- COUNT(DISTINCT MajorId), öğrencisi olan farklı bölümlerin sayısını verir; COUNT(MajorId) öğrenci sayısını verir.
- IN = semijoin, NOT IN = antijoin.
- DROP TABLE tanımı da siler; DELETE/TRUNCATE yalnız veriyi.
- ALTER TABLE ile eklenen sütun baştan NOT NULL olamaz.

## Detaylı Açıklamalar

### Joe sorguları ve dairesel sorgu

"Joe'nun 2004'te aldığı notlar" sorgusunda arama anahtarları (SName = 'Joe', YearOffered = 2004) ve istenen bilgi (Grade) üç tabloya dağılmıştır. Slayttaki çözüm önce süzer, sonra join eder (ekrandan, 00:05:00):

```text
Q25: σ SName='Joe' (STUDENT)
Q26: Q25 JOIN SId=StudentId ENROLL
Q27: σ YearOffered=2004 (SECTION)
Q28: Q26 JOIN SectId=SectionId Q27
Q29: π Grade (Q28)
```

Aynı sonuç farklı join sıralarıyla da (önce SECTION–ENROLL, sonra STUDENT) yazılabilir; hepsi mantıksal olarak doğrudur ve optimizer sırayı kendisi seçer. "Mezun olduğu yıl aldığı notlar" (Q29') sorgusunda 2004 yerine $YearOffered = GradYear$ yazılır. Bunun için GradYear join sırasında hâlâ elde olmalıdır, yani STUDENT'ten erken izdüşüm alınmamalıdır. Bu yüklem STUDENT ile SECTION'ı doğrudan bağladığı için önce Joe ile SECTION join edilip, sonra ENROLL ile SId = StudentId üzerinden birleştirilebilir. Üç tablo için üç yüklem vardır ama ikisi yeterlidir; bu tip sorguya dairesel sorgu denir.

### En çok A verilen şubeler ve self-join

Slayttaki ENROLL verisinde A alan kayıtlar EId 14, 54, 64'tür; Q19 şube başına A sayısını (13 → 1, 53 → 2), Q20 bunların en büyüğünü (2) verir (ekrandan, 00:20:00). Q30, Q20 ile Q19'u $MaxCountOfEId = CountOfEId$ koşuluyla join eder; Q31 sonucu SECTION ile birleştirip şube bilgisini getirir (ekrandan, 00:25:00). Bu veride en çok A verilen şube 53'tür (python ile doğrulandı). En büyük değer birden çok şubede çıkabileceği için sonuç tek satır olmak zorunda değildir.

<!-- BELİRSİZ: Hoca 00:20:31 civarında "30 ve 53" diye iki şube sayıyor; slayttaki Q19 tablosunda yalnız 13 ve 53 görünüyor ve en büyük değer yalnız 53'te. -->

"Joe ile aynı bölümdeki öğrenciler" için (ekrandan, 00:25:00):

```text
Q32: π MajorId (σ SName='Joe' (STUDENT))
Q33: ρ MajorId→JoesMajor (Q32)
Q34: Q33 JOIN MajorId=JoesMajor STUDENT
```

Yeniden adlandırma, yüklemi doğru yazabilmek için gereklidir.

### Antijoin sorguları

"Kimsenin F almadığı şubeler" için önce $\sigma_{Grade='F'}(ENROLL)$ ile F verilmiş kayıtlar bulunur, sonra $SECTION \triangleright_{SectId=SectionId}$ bu kümeyle yapılır. "Hiç F vermemiş profesörler" için F verilmiş şubeler (semijoin ile) bulunur, Prof niteliği BadProf olarak yeniden adlandırılır ve SECTION ile $Prof = BadProf$ üzerinden antijoin yapılır; tekrarsız profesör listesi gruplama ile alınır. "Verdiği her şubede en az bir F veren profesörler" sorgusunda F verilmemiş şubelerin profesörleri (iyi profesörler) bulunup dışlanır. Bu, iki olumsuzluk ("verilmemiş", "vermemiş") içerdiği için bölmeye karşılık gelir.

### GROUP BY, HAVING ve sayım

"Her öğrencinin adı ve aldığı ders sayısı" sorgusu adım adım düzeltildi: yalnız ENROLL üzerinde gruplama ders almamışları kaçırır; önce sayıp sonra full join etmek sayıyı NULL bırakır; önce outer join edip SName'e göre gruplamak aynı adlı farklı öğrencileri birleştirir. Doğrusu outer join sonrası `GROUP BY SId, SName` ve `COUNT(EId)` kullanmaktır. "2008'de 4'ten fazla şube veren profesörler" sorgusu, SELECT'te tanımlanan sayıyı WHERE'de kullanarak yazılamaz; ya iki aşamalı sorgu ya da `HAVING COUNT(SectionId) > 4` kullanılır.

<!-- BELİRSİZ: 00:30'dan sonraki SQL slaytlarının karesi yok; SQL ifadeleri altyazıdaki anlatımdan kurulmuştur, slayttaki birebir yazım görülmedi. -->

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
