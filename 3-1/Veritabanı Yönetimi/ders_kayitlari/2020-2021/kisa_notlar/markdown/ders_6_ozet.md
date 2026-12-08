# Ders 6 Çalışma Özeti: İlişkisel Cebir: Join Türleri, Bölme, Kümeleme Fonksiyonları ve Öğrenci Veritabanı Sorguları

## Genel Konular

- İlişkisel cebirin yeri
  - İlişkisel cebir ve SQL ikisi de sorgulama dilidir. SQL son kullanıcıya bakar; ilişkisel cebir makineye daha yakındır ve verinin nasıl erişileceğini daha ayrıntılı ifade eder.
  - İlişkisel cebiri anlamak SQL yazmayı kolaylaştırır. SQL'in standardı tek olsa da gerçekleştirimi veritabanından veritabanına değişir; bir sorgu bir sistemde çalışıp başka bir sistemde çalışmayabilir.
- Tek tablo operatörleri (hatırlatma)
  - Seçim (select, $\sigma_p(r)$): yatay seçim. $p$ yüklemi AND, OR, NOT ile kurulan bir ifadedir; yüklemi sağlayan satırlar seçilir.
  - İzdüşüm (project, $\pi_{A_1,\dots,A_k}(r)$): dikey seçim. Yüklem yoktur, yalnız istenen nitelikler alınır. Cebir küme esaslı olduğu için tekrar eden satırlar atılır; gerçek veritabanında atılmaz.
  - Yeniden adlandırma ($\rho$), genişletme (extend), kümeleme fonksiyonları ($\mathcal{F}$) ve sıralama (sort).
- İki tablo operatörleri (ekrandan, 00:15:00)
  - Birleşim $\cup$, kesişim $\cap$, fark $-$, bölme $\div$, kartezyen çarpım $\times$, theta-join $\bowtie_p$, natural join ($*$ ya da $\bowtie$), semijoin $\ltimes$, antijoin $\triangleright$, left/right/full outer join.
  - Birleşim, kesişim ve fark için iki tablo uyumlu (compatible) olmalıdır: aynı sayıda nitelik ve aynı alanlar (domain).
- Join türleri
  - Kartezyen çarpım: $r \times s = \{t\,q \mid t \in r \text{ and } q \in s\}$. Bütün satır eşleşmeleri yan yana gelir (ekrandan, 00:25:00).
  - Theta-join: $r_1 \bowtie_p r_2 = \sigma_p(r_1 \times r_2)$. Yüklem eşitliklerin birleşimiyse equi-join adını alır (ekrandan, 00:30:00).
  - Natural join: yüklem yazılmaz; iki tablodaki aynı adlı nitelikler üzerinden eşitlik varsayılır.
  - Outer join'ler: eşleşen satırlara ek olarak eşleşmeyen satırları da verir, karşı tarafı NULL ile doldurur.
  - Semijoin: $R \ltimes S = \pi_{a_1,\dots,a_n}(R * S)$; yalnız $R$'nin $S$ ile eşleşen satırları (ekrandan, 00:35:00).
  - Antijoin: $R$'nin $S$ ile eşleşmeyen satırları; left outer join ile yazılabilir (ekrandan, 00:45:00).
- Bölme (division)
  - $R(Z) \div S(X)$, $X \subseteq Z$, $Y = Z - X$. Sonuç, $S$'nin bütün satırlarıyla birlikte $R$'de görünen $Y$ değerleridir.
  - Formül (ekrandan, 01:10:00): $T_1 = \pi_Y(R)$, $T_2 = \pi_Y[(S \times T_1) - R]$, $T_3 = T_1 - T_2$.
- Kümeleme fonksiyonları ve gruplama
  - SUM, AVERAGE, MAXIMUM, MINIMUM ve COUNT. $\mathcal{F}$'nin sağına fonksiyon, soluna gruplama nitelikleri yazılır.
  - Gruplamadan sonra tabloda yalnız gruplama nitelikleri ve fonksiyon sonuçları kalır.
- Cebirin özellikleri
  - Birleşim ve kesişim değişmeli ve birleşmelidir; fark değişmeli değildir. Equi-join ve natural join değişmelidir; semijoin, antijoin ve bölme değişmeli değildir.
  - Tam küme (complete set): seçim, izdüşüm, birleşim, fark, yeniden adlandırma ve kartezyen çarpım. Join, bölme, semijoin, antijoin ve outer join bunlardan türetilebilir.
- Öğrenci kayıt veritabanı üzerinde sorgular
  - Şema (ekrandan, 02:00:00): STUDENT(SId, SName, GradYear, MajorId), DEPT(DId, DName), COURSE(CId, Title, DeptId), SECTION(SectId, CourseId, Prof, YearOffered), ENROLL(EId, StudentId, SectionId, Grade).
  - Seçim, izdüşüm, sıralama, yeniden adlandırma, genişletme, gruplama, birleşim ve çarpım örnekleri (Q1–Q20, Q52–Q54).

## Hocanın Özellikle Vurguladığı Kısımlar

- Operatörlerin en az ve en çok satır sayısını düşünmek
  - Seçimde sonuç 0 ile tablonun tamamı arasındadır. Kesişimde en çok küçük tablo kadar, join'de en çok kartezyen çarpım ($|R| \cdot |S|$) kadar satır çıkar. Bu alıştırma operatörü anlamayı kolaylaştırır.
- Kesişim ile join aynı şey değildir
  - Kesişim uyumluluk ister ve bütün nitelikler üzerinden karşılaştırır; join yalnız koşuldaki nitelikler üzerinden eşleştirir. Kesişim NULL'ları aynı sayar, join saymaz.
  - SQL join Venn şemaları yalnız sezgi verir: left outer join sonucu $A$ tablosu değildir, antijoin sonucu $A - B$ değildir, full outer join sonucu $A \cup B$ değildir.
- Semijoin ile antijoin tamamlayıcıdır
  - İkisinin sonuçlarının birleşimi sol tablonun kendisi, kesişimi boş kümedir.
- Bölme en zor operatördür
  - Sorgudaki "bütün" ya da "hepsi" sözcüğü bölmeye işaret eder: "Smith'in çalıştığı bütün projelerde çalışan işçiler".
  - Bölmede iki olumsuz anlam vardır. SQL'de iki iç içe NOT EXISTS ile yazılır.
- Gereksiz join en sık yapılan hatadır
  - Önce aranan bilginin hangi tablolarda olduğuna bakılır. Bilgi tek tablodaysa join yapılmaz. Örnek: MajorId zaten STUDENT tablosunda olduğu için "10 ya da 20 numaralı bölümden" koşulu için DEPT ile join gerekmez.
  - Join sistem için en maliyetli operatördür. Distinct ve gruplama da arka planda yüklü işlemlerdir.
- Gruplamadan sonra diğer niteliklere erişilemez
  - Dno'ya göre gruplandıktan sonra Super_ssn ya da Salary gibi niteliklere erişilemez. SQL'de GROUP BY varsa SELECT'te yalnız gruplama nitelikleri ve kümeleme fonksiyonları olur.
- COUNT NULL saymaz
  - En güvenlisi COUNT(*) ya da COUNT(birincil anahtar) kullanmaktır. NULL olabilen bir niteliği saymak eksik sonuç verir.
- İşlem sırası
  - İki seçim yer değiştirebilir; seçim ile izdüşüm her zaman değiştirilemez (Q6 doğru, Q7 yanlış).
  - Gruplamadan önce seçim yapmak ile sonra yapmak farklı sorgulardır (Q18–Q19).

## Kısa Tekrar Notları

- $\sigma$ satır seçer, $\pi$ sütun seçer; cebirde $\pi$ tekrarları atar.
- Theta-join $= \sigma_p(r_1 \times r_2)$; eşitlik koşulunda equi-join, ortak adlı nitelikler üzerinden natural join.
- Semijoin: sol tablonun eşleşen satırları. Antijoin: sol tablonun eşleşmeyen satırları. Semijoin $\cup$ antijoin $= R$, semijoin $\cap$ antijoin $= \emptyset$.
- Antijoin: $A \triangleright B = \pi_{A\text{ nitelikleri}}(\sigma_{B.c\ \text{is null}}(A \mathbin{\text{LEFT OUTER JOIN}}_{A.c = B.c} B))$.
- Bölme: $T_1 = \pi_Y(R)$, $T_2 = \pi_Y[(S \times T_1) - R]$, $R \div S = T_1 - T_2$. "Bütün" sözcüğü bölmeyi gösterir.
- $\mathcal{F}$'nin solu boşsa bütün tablo tek satıra iner; solda nitelik varsa grup sayısı kadar satır çıkar.
- Gruplamada $_{A,B}\mathcal{F}$ ile $_{B,A}\mathcal{F}$ denktir; sıralamada $S_{A,B}$ ile $S_{B,A}$ farklı sıralar verir (satır sayısı aynı).
- COUNT NULL saymaz; COUNT(*) ya da birincil anahtar güvenlidir. CountDistinct tekrarları ve NULL'ları atar.
- Birleşim ve kesişim değişmeli ve birleşmeli; fark, semijoin, antijoin ve bölme değişmeli değil.
- $R \cap S = (R \cup S) - ((R - S) \cup (S - R))$ (ekrandan, 01:40:00).
- Sort genelde en dıştaki operatördür; SQL'deki ORDER BY'a karşılık gelir.
- SQL'de `SELECT * FROM STUDENT, DEPT` kartezyen çarpımdır; WHERE'de join koşulu yazılınca join olur.

## Detaylı Açıklamalar

- **Kartezyen çarpım ve theta-join.** Join, kartezyen çarpımdan sonra bir seçim yapmaktır. Ekrandaki örnekte (00:30:00) Employees(Employee, Project) tablosunda Smith–A, Black–A, Black–B; Projects(Code, Name) tablosunda A–Venus, B–Mars vardır. $Employees \bowtie_{Project = Code} Projects$ sonucu Smith–A–A–Venus, Black–A–A–Venus ve Black–B–B–Mars satırlarıdır. Kartezyen çarpımın $3 \times 2 = 6$ satırından Smith–A–B–Mars gibi satırlar elenir, çünkü "Smith A projesinde çalışıyor, B projesinin adı Mars" bir anlam taşımaz. Join'in görevi anlamlı satırları seçmektir.

- **Semijoin ve antijoin örneği.** Employee(Name, EmpId, DeptName) tablosunda Harry (3415, Finance), Sally (2241, Sales), George (3401, Finance), Harriet (2202, Production) vardır; Dept tablosunda yalnız Sales ve Production bulunur. $Employee \ltimes Dept$ sonucu Sally ve Harriet'tir (ekrandan, 00:35:00): "kayıtlı bir departmanda çalışan işçiler". $Employee \triangleright Dept$ sonucu Harry ve George'dur (ekrandan, 00:45:00). İkisinin birleşimi Employee tablosunun tamamıdır. DeptName burada yabancı anahtar değildir, çünkü Finance Dept tablosunda yoktur. Semijoin değişmeli değildir: $Dept \ltimes Employee$ "içinde işçi olan departmanlar" demektir ve bambaşka bir sorgudur.

- **Antijoin'in join ile yazılması.** Slayttaki "Antijoin cannot be simulated by a JOIN" cümlesini hoca yanlış bulup düzeltti: antijoin join ile yazılabilir. Önce $A$ ile $B$ ortak nitelik $c$ üzerinden left outer join yapılır; $B$ ile eşleşmeyen $A$ satırlarında $B.c$ NULL olur. Sonra $B.c$ NULL olan satırlar seçilir, en sonda $A$'nın nitelikleri alınır (ekrandan, 00:45:00).

- **Bölme örneği.** Ekrandaki $R(A,B)$ tablosunda $(a1,b1), (a2,b1), (a3,b1), (a4,b1), (a1,b2), (a3,b2), (a2,b3), (a3,b3), (a4,b3), (a1,b4), (a2,b4), (a3,b4)$, $S(A)$ tablosunda $a1, a2, a3$ vardır (ekrandan, 01:15:00). $T_1 = \pi_B(R) = \{b1,b2,b3,b4\}$. $S \times T_1$ bütün olası $(a,b)$ eşlerini üretir; bundan $R$ çıkarılınca $R$'de olmayan eşler kalır: $(a2,b2)$ ve $(a1,b3)$. Bunların $B$ değerleri $T_2 = \{b2, b3\}$ olur, yani istenmeyen değerler. Sonuç $T_1 - T_2 = \{b1, b4\}$. Python ile doğrulandı. Gerçek hayattan örnek: SSN_PNOS ÷ SMITH_PNOS ($Pno = \{1,2\}$) sonucu 123456789 ve 453453453 numaralı işçilerdir, yani Smith'in çalıştığı bütün projelerde çalışanlar.

- **Kümeleme ve gruplama örneği (ekrandan, 01:35:00).** EMPLOYEE tablosunda 8 işçi vardır. $\mathcal{F}_{COUNT\ Ssn,\ AVERAGE\ Salary}(EMPLOYEE)$ tek satır verir: 8 ve 35125. $_{Dno}\mathcal{F}_{COUNT\ Ssn,\ AVERAGE\ Salary}(EMPLOYEE)$ ise departman sayısı kadar satır verir: Dno 5 için 4 işçi ve 33250, Dno 4 için 3 işçi ve 31000, Dno 1 için 1 işçi ve 55000. $\rho$ ile sonuç nitelikleri Dno, No_of_employees, Average_sal olarak adlandırılır. Sistem gruplamayı sıralama ya da hash ile yapar. Python ile doğrulandı.

- **Öğrenci veritabanı sorguları.** Q1: $\sigma_{GradYear=2004}(STUDENT)$. Q2: $\sigma_{GradYear=2004 \wedge (MajorId=10 \vee MajorId=20)}(STUDENT)$; aynı sorgu iç içe iki seçimle de yazılır (Q3). Bu, sistemin yüklemi CNF biçimine getirip parçalamasına karşılık gelir. Q6: $\pi_{SName}(\sigma_{MajorId=10}(STUDENT))$ doğrudur; Q7: $\sigma_{MajorId=10}(\pi_{SName}(STUDENT))$ yanlıştır, çünkü izdüşümden sonra MajorId kalmaz. Q12: $_{MajorId}\mathcal{F}_{Min(GradYear), Max(GradYear)}(STUDENT)$ sonucu 10: 2004–2005, 20: 2001–2005, 30: 2003–2004 olur. Q13: $_{MajorId, GradYear}\mathcal{F}_{Count(SId)}(STUDENT)$, her bölümde her yıl kaç öğrencinin mezun olduğunu verir (ekrandan, 02:15:00).

- **Sayma sorguları (ekrandan, 02:25:00).** Q14 tablonun tamamında en küçük mezuniyet yılını bulur. Q15 ($_{MajorId}\mathcal{F}(STUDENT)$) MajorId'leri tekrarsız listeler; $\pi_{MajorId}(STUDENT)$ ile denktir. DEPT üzerinden DId listelemek yanlış olur, çünkü öğrencisi olmayan bölümler de çıkar. Q16 ($\mathcal{F}_{Count(MajorId)}(STUDENT)$) bir bölümü olan öğrencileri sayar, çünkü COUNT NULL'ları atlar; aynı sonuç STUDENT ile DEPT inner join yapılarak da bulunur. Q17 farklı bölüm sayısını CountDistinct ile verir; hoca bunu iki adımda da yazdı: $Q' = {}_{MajorId}\mathcal{F}(STUDENT)$, $Q'' = \mathcal{F}_{Count(MajorId)}(Q')$.

- **En çok A notu verilen şube (ekrandan, 02:40:00).** Q18: $\sigma_{Grade='A'}(ENROLL)$ ile A notları seçilir. Q19: $_{SectionId}\mathcal{F}_{Count(EId)}(Q18)$ ile şube başına A sayısı bulunur (13: 1, 53: 2). Q20: $\mathcal{F}_{Max(CountOfEId)}(Q19)$ sonucu 2'dir. Q20'de SectionId kaybolduğu için şubeyi bulmak için Q19 ile Q20, $CountOfEId = MaxOfCountOfEId$ koşuluyla join edilir ve SectionId alınır; sonuç 53'tür. Python ile doğrulandı.

- **Birleşim ve çarpım (ekrandan, 02:45:00).** Öğrenci ve profesör adlarının listesi için şemalar uyumlu hale getirilir: $Q52 = \rho_{SName, Person}(\pi_{SName}(STUDENT))$, $Q53 = \rho_{Prof, Person}(\pi_{Prof}(SECTION))$, $Q54 = Q52 \cup Q53$. Her öğrenci ve bölümünün adı için $STUDENT \bowtie_{MajorId = DId} DEPT$ yazılır. SQL'de FROM'a iki tablo yazmak kartezyen çarpımdır; WHERE'e ya da INNER JOIN ... ON'a join koşulu yazılınca join olur.

- **Ders sonrası notlar.**
  - Hoca kartezyen çarpımın en az satır sayısını tartışırken bir tablo boşsa sonucun öteki tablo kadar (NULL'larla) olacağını söyledi. Doğrusu: kartezyen çarpımda satır sayısı her zaman $|r| \cdot |s|$'dir; tablolardan biri boşsa sonuç da boştur. NULL ile doldurma outer join'e özgüdür.
  - Hoca birleşimin en az satır sayısını tekrarlar nedeniyle 1 olarak söyledi. Küme esaslı cebirde bir tablonun kendi içinde tekrar satırı olmadığından birleşimin en az satır sayısı büyük olasılıkla $\max(|r|, |s|)$'dir.
  - Hoca theta-join anlatırken yüklem eşitlikse "theta-join olur" dedi; slayta göre eşitliklerden oluşan yükleme sahip theta-join'e equi-join denir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
