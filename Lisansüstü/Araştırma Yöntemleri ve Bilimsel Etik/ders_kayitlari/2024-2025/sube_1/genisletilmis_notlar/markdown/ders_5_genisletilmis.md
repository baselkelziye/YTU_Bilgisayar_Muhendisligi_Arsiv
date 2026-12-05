# Ders 5 Genişletilmiş Notu: Bilimsel Makale Yazımı ve IMRAD Yapısı

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Bilimsel Yazım Nedir?
- 2. Bilimsel Yazımın Kökeni ve IMRAD
- 3. IMRAD Kullanan Yayın Türleri ve Bilimsel Makale Türleri
- 4. Konferans mı, Dergi mi? Hakem Değerlendirme Türleri
- 5. Makalenin Biçimi ve Bölümleri
- 6. Başlık Nasıl Hazırlanır?
- 7. Yazarlar ve Adresler
- 8. Özet (Abstract) Nasıl Hazırlanır?
- 9. Giriş Nasıl Yazılır?
- 10. Materyal ve Yöntem Nasıl Yazılır?
- 11. Bulgular ve Tartışma
- 12. Teşekkür ve Kaynaklar
- 13. Proje Önerisi Değerlendirmelerinden Genel İlkeler
- Örnek Sorular
- Dersin Toparlaması

## 1. Bilimsel Yazım Nedir?

Önceki derslerde bilimsel çalışmanın ne olduğu, literatür taramasının nasıl yapılacağı ve araştırma destek programları konuşulmuştu. Bu ders ve bir sonraki ders bilimsel yazımın nasıl yapılacağına, hangi ölçütlerin ve biçim kurallarının uygulanacağına ayrıldı. Yazılacak metin bir makale ya da bildiri ise başka, tez ise başka, bir proje raporu ise başka kurallar geçerlidir. Bu derste en genel durum olan makale ve bildiri (scientific paper) yazımı ele alındı; tez yazımı ve LaTeX uygulaması sonraki derslere bırakıldı.

Bilimsel yazımın tanımı şöyle kuruldu: Ele alınmış bir problem, bu probleme önerilen bir çözüm ve bu çözümden elde edilen deneysel sonuçlar vardır. Bu sonuçların başkalarınca incelenebilmesi, bilime katkı sunulabilmesi ve literatüre girebilmesi için akademik bir biçimde metne dökülmesi gerekir. Örneğin doktora öğrencileri bir makale, yüksek lisans öğrencileri bir bildiri yazmak zorundadır. Bulunan sonuçları akademik biçimde yazmaya genel olarak bilimsel yazım denir.

Bilimsel yazımda edebi yön pek bulunmaz; elde edilen bulgular açık bir şekilde ifade edilir. Slayttaki alıntı bunu özetler (ekrandan, 00:05:00):

> "State your facts as simply as possible, even boldly. No one wants flowers of eloquence or literary ornaments in a research article." (R. B. McKerrow)

Aynı slaytta açıklık ihtiyacı (the need for clarity), sinyallerin alınması ve anlaşılması ve bilimsel makalenin dili başlıkları yer alıyordu.

## 2. Bilimsel Yazımın Kökeni ve IMRAD

### 2.1 Betimleyici makalelerden yapılandırılmış makalelere

Slayta göre ilk dergiler "betimleyici" (descriptive) diye nitelenen makaleler yayımlıyordu ve gözlemler çoğunlukla basit kronolojik sırayla verilirdi (ekrandan, 00:10:00). Tipik bir bilim insanı "Önce şunu gördüm, sonra bunu gördüm" ya da "Önce şunu yaptım, sonra bunu yaptım" diye rapor ederdi. Hoca bunu, önceden makalelerin bir şeyin tanımlarını vermek amacıyla yazıldığı, sonra ise bu tanımlardan yola çıkarak yeni ürünler ya da yöntemler ortaya konduğu şeklinde açıkladı.

Slaytta Pasteur'ün deneylerini çok ayrıntılı anlatmayı gerekli gördüğü belirtiliyordu. Yetkin meslektaşları Pasteur'ün deneylerini tekrarlayabildiği için deneylerin tekrarlanabilirliği (reproducibility of experiments) bilim felsefesinin temel ilkelerinden biri haline geldi ve ayrı bir yöntem bölümü, yüksek düzeyde yapılandırılmış IMRAD biçimine giden yolu açtı.

> **Hocanın vurgusu:** Bilimsel bir çalışmanın en önemli özelliği tekrarlanabilir olmasıdır. Bir yöntem ortaya koyduğunuzda, başka biri de sizin yönteminizi kullanarak sizin sonuçlarınıza benzer sonuçlar elde edebilmelidir. Bunu en iyi sunacağınız yer de makaledir.

Hoca, IMRAD'ın zaman içinde, özellikle İkinci Dünya Savaşı dönemi tıbbi araştırmalarıyla gelişen bir gelenek olduğunu, tarihçeye dair slaytların okunabileceğini söyleyerek bu kısmı kısa geçti.

### 2.2 IMRAD'ın bölümleri

IMRAD bir kısaltmadır: Introduction, Methods (sıklıkla Materials and Methods), Results and Discussion.

**Giriş (Introduction):** Çalışmayı yapma motivasyonu, ele alınan problem, bu problemle ilgili daha önce kimlerin hangi yöntemleri önerdiği, bu yöntemlerle hangi başarıların ya da başarısızlıkların elde edildiği burada yazılır. Literatürün analizi giriş bölümünde yapılır. Geniş bir bölümdür. Sonunda makalenin organizasyonu verilir: genellikle girişin son paragrafı "Bu makalenin organizasyonu şöyledir: İkinci bölümde ..., üçüncü bölümde ..., dördüncü bölümde ..." biçiminde bölümleri kısaca özetler.

**Materyal ve Yöntem (Materials and Methods):** Bir veri seti üzerinde çalışılıyorsa bu bir materyaldir; bir problem uzayı da materyal olarak tanıtılabilir. Veri setinin özellikleri, içerdiği zorluklar ve kolaylıklar anlatılır. Ardından hangi deneysel çalışmaların, yöntemlerin ve algoritmaların kullanıldığı anlatılır.

**Bulgular (Results):** İyisiyle kötüsüyle elde edilen deneysel sonuçlar sunulur.

**Tartışma (Discussion):** Sonuçlar üzerine tartışma yapılır: hangi seçim sonuçları iyileştirdi, hangisi kötüleştirdi, hangi parametre başarıyı artırdı ya da azalttı, hangi yöntem kayda değer bir iyileşme sağlamadı.

Günümüz makalelerinde bunlara ek olarak bir **Sonuç (Conclusion)** bölümü bulunur. Bu bölümde girişte ele alınan problem kısaca özetlenir, makalenin genel özeti verilir ve gelecekte yapılacaklar belirtilir.

## 3. IMRAD Kullanan Yayın Türleri ve Bilimsel Makale Türleri

### 3.1 Yayın türleri

IMRAD düzenini kullanan akademik yayınlar dergi makaleleri (journal), konferans bildirileri ve konferanslarda sunulan posterlerdir. Poster en öz ve kısa olanıdır; bildiri ondan biraz daha geniş, makale ise çok daha geniştir. Bunların nasıl indekslendiği ve aranacağı dönemin ilk haftalarında konuşulmuştu. IMRAD bir akademik çalışmada bulunması gereken asgari bölümleri verir; uzunluk ise çalışmanın derinliğine ve yayının türüne göre değişir.

### 3.2 Yayın kuralları örneği

Slaytta Journal of Bacteriology'nin Ocak 1998 tarihli yazarlara talimatlarından bir alıntı vardı (ekrandan, 00:15:00): Bir konferans raporunda, sempozyum bildirisinde ya da teknik bültende yayımlanmış, internetten erişilebilen bir bilgisayarda paylaşılmış ya da CD-ROM gibi başka bir erişilebilir kaynakta sunulmuş bir makale veya özü, önceden yayımlanmış olduğu gerekçesiyle ASM dergilerine gönderilemez. İçeriği internetten erişilebilen bir tez ya da doktora tezinde yer almış bir makale de aynı gerekçeyle kabul edilmez.

Aynı slayt bilimsel makalenin organizasyonunu da tanımlıyordu: Makale geçerli bir yayının gereksinimlerini karşılayacak biçimde, belirgin ve açıkça ayırt edilen bileşenlerle, yüksek düzeyde stilize edilmiş olarak düzenlenir. Temel bilimlerde bileşenlerin en yaygın adlandırması Introduction, Methods, Results ve Discussion'dır (dolayısıyla IMRAD kısaltması). Aslında "Materials and Methods" başlığı yalın "Methods" başlığından daha yaygın olabilir, ama kısaltmaya yerleşen ikincisidir.

> **Ders sonrası not:** Hoca bu slaytı anlatırken dergilerin yazarlara verdiği biçim kurallarına (satır aralıkları, başlık ile özet arasındaki boşluklar gibi) değindi. Slayttaki alıntının asıl konusu ise biçim değil, önceden yayımlanmış (prior publication) sayılan içeriğin dergiye gönderilememesidir.

Hoca, konferansların "paper submission" sayfalarında iki satır arasındaki boşluk, başlık ile özet arasındaki boşluk gibi biçim kurallarının bulunduğunu, bunlara ek olarak IMRAD bölümlerinin de bulunması gerektiğini söyledi.

### 3.3 Bilimsel makale türleri

Bilimsel makale özgün bir araştırmanın raporudur ve yazarın literatüre katkısını göstermek için yazılır. Özgünlüğü genellikle hakemler değerlendirir. Slayta göre (ekrandan, 00:20:00) özgün olmayan ya da bilimsel makale sayılmayan raporlar için şu terimler kullanılır: derleme (review paper), konferans raporu (conference report) ve toplantı özeti (meeting abstract).

- **Derleme (review):** Hemen her şeyi gözden geçirebilir; en tipik olarak belirli bir konu alanındaki son çalışmaları ya da belirli bir kişi veya grubun çalışmalarını. Derleme, **daha önce yayımlanmış** bilgiyi özetlemek, analiz etmek, değerlendirmek ya da sentezlemek için tasarlanır. Hoca bunun "survey" olarak da görüldüğünü, bir derleme için bir konuda 200-300 makalenin okunup karşılaştırılabileceğini söyledi.
- **Meta-analiz:** Hoca, tıp alanında çok yapılan meta-analizlerin derlemeden çok daha kapsamlı olduğunu anlattı. Belirli bir konuda yapılmış bütün çalışmaların analizlerini karşılaştırır. Örnek olarak COVID döneminde dağıtılan favipiravir ilacını verdi: Bazı çalışmalar ilacın faydalı olduğunu, bazıları faydası olmadığını söylüyordu. Meta-analiz bütün bu çalışmaların analizlerini karşılaştırarak ilacın gerçekten kayda değer bir faydası ya da zararı olup olmadığını değerlendirir.
- **Konferans raporu:** Bir sempozyum, ulusal ya da uluslararası kongre, çalıştay ya da yuvarlak masa toplantısının bildiri kitabında (kitap ya da dergi biçiminde) yayımlanan metin. Slayta göre bu tür konferanslar normalde özgün verilerin sunumu için tasarlanmaz ve bildiri kitapları birincil yayın sayılmaz; konferans sunumları çoğu zaman derleme niteliğindedir. Bu ön raporlar genellikle bilimsel makale sayılmaz; çalışma daha sonra, eksikler giderilip tüm deneysel ayrıntılar kaydedildikten sonra bir birincil dergide yayımlanır.

## 4. Konferans mı, Dergi mi? Hakem Değerlendirme Türleri

### 4.1 Konferans ve dergi karşılaştırması

Hoca sınıfa çok iyi bir çalışmayı konferansa mı dergiye mi göndermenin daha mantıklı olduğunu sordu (aşağıdaki Örnek Sorular'a bakınız). Bir öğrencinin konferansların da dergi çıkardığını söylemesi üzerine hoca, konferansların "proceedings" denen bildiri kitabının dergiye benzese de dergi olmadığını, Q1 ve Q2 gibi dergi sınıflamalarına girmediğini açıkladı. Konferans bildirisi değerlidir ama "Q1 dergide yayınım var" demekle "konferansta yayınım var" demek farklı şeylerdir.

Normalde SCI kapsamındaki ya da Q1 bir dergide yayın çok daha prestijlidir. Ancak bazı konferanslar, örneğin bilgisayar ağları gibi bir alanda yalnızca gerçekten özgün çalışmaları kabul eden ve seyrek düzenlenen konferanslar, dergilerden daha prestijli olabilir ve kabul almak çok zordur. Konferansların kalitesini göstermek için kabul oranı bir metrik olarak kullanılır; dergilerde impact factor ne ise konferanslarda kabul oranı ya da özgünlük oranı benzer bir rol oynar.

Konferans bildirileri hacim ve sayfa sayısı olarak dergi makalelerinden daha kısadır. Dergilerde klasik bir araştırma makalesi örneğin 10 sayfaysa, derleme ve survey çok daha uzun olur; meta-analiz biraz daha farklıdır. Her türün kendine ait bir biçimi vardır.

Alanımızda Türkiye'de ve dünyada düzenli olarak düzenlenen IEEE konferansları vardır. Bunlar IEEE (ya da ACM) tarafından akreditasyondan geçirilerek kabul edilir; bir üniversitenin "konferans yapıyorum" demesi bunu sağlamaz. Akreditasyonda örneğin gönderilen çalışmalardan yazar adlarının silinmesi, değerlendirenin kimin çalışmasını okuduğunu bilmemesi (kör değerlendirme) gibi ölçütler aranır. Bu ölçütlerden geçen konferanslar daha seçici ve güvenilir hale gelir. Yazım mantığı ise konferans ve dergide aynıdır.

### 4.2 Kör değerlendirme türleri

Hoca hakem değerlendirmesinin türlerini şöyle sıraladı:

- **Kısmi kör (tek kör, single-blind):** Yazar, kendisini değerlendirenin kim olduğunu bilmez; ama makalede adı yazılı olduğu için hakem yazarı bilebilir.
- **En kötü durum:** Yazar hakemi, hakem de yazarı bilir. Hoca, bazı dergilerde yazarın gönderimle birlikte "Bu çalışmamı şu hakemler değerlendirebilir" diye hakem önerebildiğini ve bunun daha da kötü bir uygulama olduğunu söyledi.
- **Çift kör (double-blind):** Hakemler göndereni, gönderen de hakemleri bilmez. Taraflar arasında bir etkileşim olmaması için tam bağımsız değerlendirme budur.

## 5. Makalenin Biçimi ve Bölümleri

### 5.1 Şablona uyarlama

Deneysel çalışma bitip IMRAD'a uygun bir metin Word ya da LaTeX'te yazıldıktan sonra, bu metin olduğu gibi herhangi bir dergiye gönderilmez. Hangi organizasyona (konferans, dergi, poster) gönderiliyorsa onun biçimi bulunur ve içerik o biçime uyarlanır.

Hoca sınıfa makalelerin görsel olarak diğer metinlerden nasıl ayırt edildiğini sordu (Örnek Sorular'a bakınız). Öğrencilerden yazı tipi ve iki sütun cevapları geldi. Hoca ilk göze çarpanın iki sütunlu düzen olduğunu, bazı dergilerin tek sütun kullandığını söyledi. Yazı tipi olarak Times New Roman sık görülse de Arial gibi başka yazı tipleri de kullanılır. Bir diğer belirgin özellik metnin iki yana yaslı olmasıdır: Slaytlardaki gibi sola yaslı metinde sağ kenar düzensiz görünür, oysa akademik metinlerin neredeyse tamamında metin iki yana yaslıdır. Bunlar okumayı ve anlamayı kolaylaştıran, gelenek haline gelmiş kurallardır.

### 5.2 IMRAD dışındaki öğeler

Bir makale baştan sona incelendiğinde IMRAD'ın genel bölümlerinin yanında ek öğeler de vardır: çalışmanın başlığı, başlığın altında yazar listesi ve yazarların çalıştığı kurumlar ile iletişim bilgileri (affiliation), özet (abstract), en sonda teşekkür bölümü ve kaynakça. Slayttaki "How-to write a scientific paper" listesi dersin geri kalanının planını verdi (ekrandan, 00:25:00):

- How to prepare the title
- How to list the authors and addresses
- How to prepare the abstract
- How to write the introduction
- How to write the materials and methods section
- How to write results
- How to write discussion
- How to state the acknowledgments
- How to cite references

## 6. Başlık Nasıl Hazırlanır?

Hoca başlığın nasıl yazılması gerektiğini sınıfa sordu. Öğrencilerden anahtar kelimeleri içermesi ve içeriği yansıtması cevapları geldi. Hoca başlığın makalenin içeriği hakkında iyi bir fikir verecek şekilde içeriği yansıtması gerektiğini, uzunluğunun ise kararında olması gerektiğini söyledi: Ne çok kısa ne çok uzun. 25-30 kelimelik, her kavramı başka nitelemelerle açan başlıklar bir noktadan sonra anlaşılmaz hale gelir ve dikkati dağıtır. Hocanın önerisi en fazla 10-15 kelimedir; bazı konferans ve dergiler örneğin 12 kelime gibi bir sınır koyar.

Bu noktada hoca slayt hazırlamaya da değindi: Bir slaytın bir satırında yaklaşık altı kelimeyi çok geçmemek önerilir, en fazla yedi-sekiz kelime olabilir. Yirmi kelimelik satırlar slaytı şişirir ve okunabilirliği zorlaştırır.

Başlık çalışmanın hangi problem üzerinde olduğunu söylemeli ve yöntemlerle ilgili ipucu vermelidir. Çoğu çalışmayı okumadan önce başlığını okuruz. Örneğin "Breast Cancer Classification Using Machine Learning Methods" başlığından birinin göğüs kanseri üzerinde makine öğrenmesiyle sınıflandırma yaptığı anlaşılır. Olabildiğince az kelime kullanılmalı ama bu azlık ayrıntıları yok edecek düzeyde olmamalıdır. Yalnızca "Breast Cancer Classification" yazılırsa başlık ucu açık kalır: Neye göre, hangi alandan bir yaklaşımla sınıflandırılacağı belli olmaz.

Hoca, sağlıkla ilgili uzun bir başlık örneği de okudu ("On the addition to the method of microscopic research by a new way of producing colour contrast..." biçiminde) ve bunun biraz uzun olduğunu söyledi. <!-- BELİRSİZ: Bu uzun başlık örneğinin tam metni ve kaynağı slaytta olabilir; o ana ait kare yok, metin altyazıdan alındı. -->

Slayttaki ilkeler (ekrandan, 00:30:00):

- **Makalenin başlığı bir etikettir, cümle değildir!** Olağan özne-yüklem-nesne düzeni olmadığı için cümleden daha basit (ya da en azından genellikle daha kısa) olur, ama kelimelerin sırası daha da önemli hale gelir.
- **Kötü örnek:** "Oct-3 is a maternal factor required for the first mouse embryonic division" (Cell 64:1103, 1991). Hoca bu başlığın bir tanım ya da iddia cümlesi gibi kurulduğunu, başlığın ise çalışmayı ve kullanılan yöntemleri içermesi gerektiğini söyledi.
- Slayttaki alıntıya göre iddia eden cümle başlığı (assertive sentence title, AST) bazen bir sonucu cesurca öne sürer, oysa bu sonuç özette ya da başka yerlerde daha temkinli ifade edilir; AST'ler bilimsel raporu tek satıra indirgeyerek önemsizleştirir.
- **Kısaltmalar ve jargon:** Başlıklar neredeyse hiçbir zaman kısaltma, kimyasal formül, (genel ad yerine) özel ticari ad ve jargon içermemelidir.
- Başlığı tasarlarken yazar şunu sormalıdır: "Bu tür bir bilgiyi bir dizinde nasıl arardım?"

Hoca ayrıca soru cümlesi biçimindeki başlıkların bilimsel makalelerde pek tercih edilmediğini, bunun daha çok edebi eserlere uygun olduğunu ekledi.

## 7. Yazarlar ve Adresler

### 7.1 Yazar listesinin önemi ve sırası

Yazar listesi çalışmada kimlerin rol aldığını ve katkı verdiğini gösterir; yazarların sırası ayrıca önem taşır. Yazarların çalıştığı kurumlar da ayrı bir bilgidir: Örneğin yazarlardan biri üniversiteden, biri TÜBİTAK'tan ya da sanayideki bir kurumdan ise bu, üniversite-sanayi işbirliğine dair bilgi verir. Ayrıca çalışmayla ilgili bir şey sormak isteyen okuyucunun yazarlarla iletişim kurabilmesi için bilgiler doğru yazılmalıdır.

Sıralama kuralı şudur: Çalışmanın en fazla emeğini çeken kişi ilk sıraya yazılır. Tez çalışmalarından çıkan yayınlarda danışman genellikle en sona yazılır. Ama danışmanı her zaman en sona yazmak zorunlu değildir: Örneğin bir hastaneyle yürütülen, 7-8 kişilik disiplinler arası bir çalışmada danışman ortalarda olabilir. Her durumda en çok katkı veren en başta yer alır.

### 7.2 Yazarlık etiği

> **Hocanın vurgusu:** Yazar listesinde bulunmaması gereken kişiler olabilir; bu en büyük sorunlardan biridir. Bazen listede 30 kişi vardır ama çalışmayı gerçekten 3-5 kişi yapmıştır. Esas olan, çalışmaya **aktif** katkı veren kişilerin yazar olmasıdır.

Hoca "aktif katkı" ifadesini bilerek kullandığını belirtti: Dönemin son konusu olan etik kurallar ve yönetmeliklerde, çalışmaya aktif katkısı olmayan birinin bir makaleye dahil edilmesinin etik ihlal sayıldığını belirten yazılı bir madde vardır. Bilgisayarını ödünç veren arkadaşı, LaTeX kurallarını öğreten arkadaşı ya da yayına ihtiyacı olan akrabaları yazar listesine eklemek gibi uygulamalar ileride geri dönüp olumsuz sonuçlar doğurabilir.

### 7.3 Adların yazımı

Türkiye'de iki ya da üç ad sık kullanılır; herkesin tam adlarını uzun uzun yazmak gerekmez. İkinci ad kısaltılabilir ya da baş harfle yazılabilir. Bazı kültürlerde (hocanın örneğiyle El-Harezmi'nin baba ve dede adlarını içeren uzun adı gibi) adlar çok uzundur; bu durumlarda kısaltma yapmak gerekir. Kesin bir kural yoktur, dergiden dergiye değişir: Örneğin bazı dergiler üç adlı birinin ilk iki adının baş harfle, soyadının açık yazılmasını ister ("A. M. Soyad" biçiminde).

Slayttaki ilkeler (ekrandan, 00:35:00):

- Tercih edilen yazım normalde ad, ikinci adın baş harfi ve soyadıdır.
- Yalnızca baş harf kullanmak bilimde üzücü bir eğilim olmuştur ve literatürde karışıklık yaratabilir.
- Jonathan B. Jones adlı iki kişi varsa literatür hizmetleri onları adreslerinden ayırt edebilir. Ama onlarca kişi J. B. Jones adıyla yayın yapıyorsa (hele bazıları zaman zaman Jonathan B. Jones adını da kullanıyorsa) erişim hizmetlerinin düzeni koruması umutsuz bir iştir.
- Birçok bilim insanı yayımlanmış çalışmalarının bölüneceğini bildiği için adını değiştirme isteğine direnir.

### 7.4 İletişim bilgisi ve kurum

Soyadların yanında yazarların e-posta adresleri yazılır; kurumsal adres varsa onun yazılması daha mantıklıdır, başka çare yoksa kişisel adres yazılabilir. Adres, ev adresi değil yazarın çalıştığı ya da eğitim gördüğü kurumdur (institution). Örneğin doktora tezinden üretilen bir yayında yazarın hangi üniversitenin hangi bölümünde öğrenci olduğu belirtilmelidir. Bu bilgiler elektronik olarak indekslenir ve üniversite sıralamalarında (ilk 500'e, ilk 200'e girme gibi) üniversitenin akademik katkısı bu yayınlar üzerinden belirlenir.

## 8. Özet (Abstract) Nasıl Hazırlanır?

### 8.1 Özetin içeriği

Özet, IMRAD içindeki ana metnin küçük bir versiyonudur. Bir makaleyi baştan sona okumak istemeyen ya da makalede ilgilendiği bir şey olup olmadığına bakmak isteyen okuyucu özeti okur. Özette sırasıyla şunlar yer alır:

- Çalışmanın motivasyonu, 2-3 cümleyle (girişte ayrıntılı anlatılan şeyin kısası).
- Ele alınan problem, 1-2 cümleyle ("In this study ..." diye başlayan cümleler).
- Kullanılan yöntem, 1-2 cümleyle.
- Kullanılan metriklere göre elde edilen sonuçlar. Hocanın örneği: "Bu çalışmada makine öğrenmesinden SVM kullanılmış ve en yüksek başarı %80 doğrulukla elde edilmiştir" gibi cümleler.
- Kısa bir sonuç: Bu problem bu yöntemle daha etkin çözülebilmiş ya da çözülememiştir.

Böylece okuyucu hangi yöntemin, hangi veri seti ya da problem üzerinde, ne amaçla kullanıldığını öğrenir; daha fazla ayrıntı isterse makalenin geri kalanına geçer.

> **Hocanın vurgusu:** Makalelerde hep başarılı sonuçlar görülür, "kimse yoğurdum ekşi demez". Oysa bilimsel yayında "Bu yöntemi kullandık, şu sonuçları elde ettik; bu sonuçlar kayda değer bir iyileşme sağlamadı ya da daha kötü sonuç verdi" demek de gerekir ve bu özete yazılmalıdır.

### 8.2 Türkçe özet ile İngilizce abstract

Türkçe "Özet" ile İngilizce "Abstract" birbirinin karşılığı olmalıdır. Hoca, Türkçe dergilerde ret nedenlerinden birinin ikisinin birbirini tutmaması olduğunu söyledi. Birebir kelime çevirisi gerekmez ama cümle cümle aynı anlam yansıtılmalıdır; özetteki ikinci cümle ile abstracttaki ikinci cümlenin farklı şeyler söylemesi kabul edilmez. Günümüzde çeviri araçlarıyla bu kolayca sağlanabilir.

### 8.3 Dil, zaman kipi ve yasaklar

Özette genellikle geçmiş zaman (past tense) ya da present perfect kullanılır ve dil daha çok edilgendir. Hocanın örneği: "In this study, a breast cancer classification problem has been handled." "Ben bu deneyi yaptım", "biz yaptık" denmez; yapılmış ve bitmiş bir iş olduğunu vurgulamak için edilgen yapı ile geçmiş zaman ya da present perfect kullanılır. Bazı dergiler, çalışma bitmiş olduğu için mutlaka geçmiş zaman ister.

Slayttaki ilkeler (ekrandan, 00:40:00):

- Genellikle iyi bir özetin ardından iyi bir makale gelir; kötü bir özet gelecek sıkıntıların habercisidir.
- Sonuçların önemi, çoğu zaman üç kez verilmelerinden anlaşılır: bir kez özette, bir kez girişte ve bir kez de (muhtemelen daha ayrıntılı) tartışmada.
- Özetin çoğu ya da tamamı, yapılmış bir işi anlattığı için geçmiş zamanla yazılmalıdır.
- Özet, makalede yer almayan hiçbir bilgi ya da sonuç vermemelidir.
- Özette literatüre atıf **yapılmamalıdır**; daha önce yayımlanmış bir yöntemin değiştirilmesi gibi nadir durumlar hariç.

> **Ders sonrası not:** Altyazıda hocanın "makalede ifade edilmemiş bir sonucu ya da bilgiyi kesinlikle içermemiz lazım" dediği görülüyor; bu büyük olasılıkla bir konuşma ya da Whisper hatasıdır. Hem slayt hem hocanın hemen ardından söylediği "yapmadığınız, söylemediğiniz bir şeyi eklememek" ifadesi, makalede olmayan bilginin özete **konmaması** gerektiğini gösterir.

## 9. Giriş Nasıl Yazılır?

### 9.1 Girişin amacı

Giriş, okuyucunun çalışma hakkındaki ayrıntıları ilk öğrendiği yer ve çalışmanın en uzun bölümlerinden biridir. Çalışmanın motivasyonu ve ele alınan problem burada yazılır. Neden bu çalışmanın yapıldığı, onca konu varken neden bu konunun seçildiği ve çalışmanın gerçek katkısının ne olacağı ifade edilmelidir.

Slayttaki ilkeler (ekrandan, 00:45:00):

- Bilimsel bir makale okumak **bir polisiye okumakla aynı şey değildir**. Katilin uşak olduğunu en baştan bilmek isteriz (Ratnoff'tan alıntı).
- İyi bir giriş için önerilen kurallar:
  - (1) Giriş önce, mümkün olan bütün açıklıkla, incelenen problemin doğasını ve kapsamını sunmalıdır.
  - (2) Okuyucuyu yönlendirmek için ilgili literatürü gözden geçirmelidir.
  - (3) Araştırmanın yöntemini belirtmelidir; gerekli görülürse belirli bir yöntemin seçilme nedenleri de belirtilmelidir.
  - (4) Araştırmanın temel sonuçlarını belirtmelidir.
  - (5) Sonuçların işaret ettiği temel çıkarımları belirtmelidir. Okuyucu merakta bırakılmamalı, kanıtların gelişimini izleyebilmelidir. O. Henry tarzı sürpriz bir son iyi bir edebiyat olabilir ama bilimsel yöntemin kalıbına pek uymaz.

### 9.2 Hocanın eklemeleri

Hoca İngilizce yazımda "firstly, secondly, then" gibi sıralama ifadelerinin dikkatli kullanılması gerektiğini ve problemin açıkça tanımlanması gerektiğini söyledi: Neyin çözülmeye çalışıldığı net olmalıdır.

Literatür okuyucuya iyi bir şekilde aktarılmalıdır. "Şu problemi aldık, bununla ilgili üç çalışma koyduk" kabul edilebilir değildir. Hoca hakem olarak bir çalışmayı değerlendirirken kaç yayın tarandığına ve bu yayınların hangi zaman aralığını kapsadığına baktığını anlattı. Konuyla ilgili günümüzde pek çok çalışma varken yalnızca 20 yıl önceden üç yayın konmuşsa, çalışma içeriğine ve özgünlüğüne bakılmadan doğrudan reddedilebilir; çünkü düzgün bir literatür çalışması yapılmamıştır. Literatür mümkün olduğunca kapsamlı verilmelidir, ama bir araştırma makalesi için derleme düzeyinde tarama gerekmez; hocaya göre en az 20 civarında yayın yeterli olabilir, 50-100 yayın şart değildir.

Girişte araştırmanın metodolojisi anlatılır, yöntemlerin ayrıntısı değil. "Yapay sinir ağı kullandım, derin öğrenmenin şu yapısını kullandım" gibi ayrıntılar değil, çözüm önerisinin nasıl bir metodolojiyle kurulacağı anlatılır. Gerekirse görsel öğelerden yararlanılır: Örneğin bir veri setinin alınıp ön işlemden geçirildiği, ardından bir yöntemin uygulanıp çıktının elde edildiği akışı gösteren bir blok şeması verilebilir. Ayrıntılar Materyal ve Yöntem bölümünde gelecektir.

Son olarak elde edilmesi beklenen temel çıktılar ve hedefler belirtilir. Hocanın örneği: Bir anten tasarlanacaksa antenin veri aktarım kapasitesinin hangi standartlara uygun hale geleceği ve literatürdeki diğer çalışmaların ne kadar üzerine çıkacağı gibi hedefler yazılabilir.

## 10. Materyal ve Yöntem Nasıl Yazılır?

### 10.1 Bölümün yapısı ve içeriği

Materyal ve yöntem, dergiye ya da yayına göre tek bölüm ya da iki ayrı bölüm olabilir; bunun pek önemi yoktur, önemli olan gerekli açıklamaların bulunmasıdır. Çalışmanın temel ayrıntıları geçmiş zamanla verilir. Kullanılan deneysel yöntemler, bu yöntemlerin parametreleri ve bu parametrelerin çalışmaya nasıl uyarlandığı anlatılır. Hocanın örneği çok katmanlı algılayıcı (multi-layer perceptron) ağıdır: girdi sayısı, gizli katman sayısı, aktivasyon fonksiyonu, öğrenme oranı (learning rate), momentum oranı gibi parametreler ve bunların bu çalışmada nasıl seçildiği.

Bir veri üzerinde çalışılıyorsa (bilgisayar bilimlerinde genellikle öyledir) verinin kaç girdisi ve çıktısı olduğu, öznitelik (feature) ve örnek (sample) sayısı ciddi biçimde anlatılmalıdır. Okuyucunun aklında "Bu çalışma hangi tür veri üzerinde yapılıyor?" sorusu kalmamalıdır. İlk okuyucu hakem olduğu için, hangi verinin kullanıldığı belli değilse hakem doğrudan ret verebilir.

Slayttaki ilkeler (ekrandan, 00:50:00):

- Materyal ve Yöntem'de tam ayrıntı verilmelidir.
  - Bölümün çoğu geçmiş zamanla yazılmalıdır.
  - Temel amaç deney tasarımını anlatmak (ve gerekirse savunmak), ardından yetkin bir araştırmacının deneyleri tekrarlayabileceği kadar ayrıntı vermektir.
  - Okuyucuların çoğu (muhtemelen büyük kısmı) bu bölümü atlar. Ancak makale hakem değerlendirmesine girdiğinde iyi bir hakem Materyal ve Yöntem'i dikkatle okur.
  - Materyaller için tam teknik özellikler, miktarlar ve kaynak ya da hazırlama yöntemi verilmelidir.
  - Bölümde genellikle alt başlıklar bulunur; mümkünse Results bölümündeki alt başlıklarla "eşleşen" alt başlıklar kurulmalıdır.
- Araştırma yöntemleri anlatılırken yetkin bir araştırmacının deneyleri tekrarlayabileceği kadar ayrıntı verilmelidir.
  - Yöntem yeniyse (yayımlanmamışsa) gereken ayrıntının **tamamı** verilmelidir.
  - Yöntem daha önce standart bir dergide yayımlanmışsa yalnızca kaynak gösterilmelidir.

### 10.2 Bilinen ve yeni yöntemler

Hoca okuyucuların bu bölümü atlayabildiğini örnekle anlattı: Derin öğrenmede LSTM kullanan bir çalışmayı okuyan biri LSTM'i biliyorsa o kısmı geçebilir; ama LSTM'in bu çalışmayla nasıl ilişkilendirildiği yine bu bölümdedir. Hakemin ise bu lüksü yoktur, bölümü tamamen okumak zorundadır.

Herkesçe bilinen yöntem ve problemler (KNN algoritması, dinamik programlama, gezgin satıcı problemi gibi) bir derste ya da kitapta anlatır gibi sıfırdan tanıtılmaz; kısa özetleri verilir. Örneğin "In this study, SVM classification algorithm has been employed" denip SVM'in geçtiği yere bir kaynak numarası konur; SVM'i bilmeyen okuyucu o kaynağa bakar. Her yöntemi uzun uzun eklemek çalışmayı gereksiz yere şişirir.

Buna karşılık özgün bir yöntem öneriliyorsa, örneğin SVM ya da KNN gibi yeni bir sınıflandırma algoritması tasarlanmışsa, bütün ayrıntılar adım adım verilmelidir; gerekirse sözde kod ya da Python tarzı bir programlama dili gösterimiyle.

Alt başlıklara örnek olarak materyal altında veri seti ile kullanılan cihazlar ve araç gereçler, yöntem altında sınıflandırma algoritmaları ve diğer algoritmalar verilebilir. Bilgisayar bilimlerinde materyal genellikle veri setleridir; başka alanlarda deney malzemeleri olabilir. Performans metrikleri de yöntem altında bir alt başlık olabilir; özellikle yazar kendi önerdiği bir performans metriğini kullanıyorsa onu burada ayrıntılandırır.

### 10.3 Teleskopik yazım

Slayttaki ilkeler (ekrandan, 00:55:00):

- Materyal ve Yöntem bölümü genellikle kısa, kesik bilgiler verdiği için yazım bazen "teleskopik" olur.
  - Anlam için gerekli ayrıntılar atlanabilir.
  - En yaygın hata, eylemi, eylemi yapanı belirtmeden anlatmaktır.
  - Elbette hem taslakta hem de baskı provalarında yazım hatalarına her zaman dikkat edilmelidir.

Slayttaki iki örnek Örnek Sorular bölümünde ayrıntılı ele alındı. İlk örnekte, kan örneği alınan deneklerin yaşlarının 6 ay ile 22 yaş arasında olduğu belirtiliyordu. Hoca buradan genel bir ders çıkardı: Çalışmada seçilen sınırlar ve sayılar okuyucuda soru işareti bırakıyorsa gerekçeleri açıklanmalıdır. Örneğin bir çalışmada yorumlar üzerinden belirli sayıda (örneğin 11) özelliğin analiz edildiği durumda hakem neden o sayının seçildiğini sorabilir; bu tür seçimlerin nedenleri metinde verilmelidir.

## 11. Bulgular ve Tartışma

### 11.1 Bulgular (Results)

Bulgular bölümünde önceden belirlenen metriklere göre elde edilen deneysel çıktılar raporlanır ve önerilen yöntemin gerçekten başarı sağlayıp sağlamadığı ifade edilir. Çok sayıda yöntem ya da parametre kullanıldıysa birbirlerine göre üstünlükleri anlatılmalıdır: Örneğin 10 yöntemden biri daha başarılı çıktıysa neden daha başarılı olduğu açıklanmalıdır. Bulgular, "bir sonuç buldum, tabloya koydum, aynısını bir de pasta ya da çubuk grafik yaptım" demek değildir.

> **Hocanın vurgusu:** Aynı şeyi hem tablo hem şekil olarak sunmak anlamsız ve gereksiz görülür. Genellikle ret nedeni değildir ama düzeltme istenir. Deneysel sonuçlar tek ve özet bir biçimde verilmeli, açıklamaları sunulmalıdır.

Slayttaki ilkeler (ekrandan, 01:00:00):

- Bulgular bölümünün genellikle iki bileşeni vardır.
  - Önce deneylerin genel bir tanımı, "büyük resim" verilir; ama Materyal ve Yöntem'de verilen deneysel ayrıntılar tekrarlanmaz.
  - Sonra veriler sunulur. Bulgular geçmiş zamanla yazılmalıdır.
- Bulgular açık ve yalın biçimde yazılmalıdır, çünkü dünyaya katkı olarak sunulan yeni bilgiyi bulgular oluşturur.
  - Makalenin önceki kısımları (Giriş, Materyal ve Yöntem) bulguların neden ve nasıl elde edildiğini anlatmak için tasarlanır.
  - Sonraki kısım (Tartışma) ne anlama geldiklerini anlatmak için tasarlanır.
- **Tekrardan kaçının.** En yaygın kusur, şekil ve tabloları inceleyen okuyucuya zaten açık olanın kelimelerle tekrarlanmasıdır.

Hoca tekrara örnek verdi: Bulgular'ın başında "Bu çalışmada elde edilen sonuçlar listelenmiştir; bunlar içinde en çok başarıyı şu yöntem vermiştir" denip, aşağıda tablodan sonra "Tablo 1'de görüldüğü üzere en yüksek başarıyı şu yöntem vermiştir" diye aynı şeyin tekrar söylenmesi gereksizdir. Aynı kelimeler olmasa da aynı kavramları ifade eden farklı cümleler kurmak da yapılmamalıdır. Yapılmak istenen ama bu çalışmada yapılmayan deneyler ve gelecek çalışmalar Bulgular'da değil Tartışma'da yazılır.

### 11.2 Tartışma (Discussion)

Tartışma, girişin bir bakıma tersidir. Yine ele alınan problem, önerilen çözüm ve çıktılar ifade edilir ve bu çıktılar üzerinde tartışma ve analizler yapılır. İyi sonuçlar elde edilmiş olsa bile bunların hangi kısıtlar altında elde edildiği, her durumu kapsayıp kapsamadığı tartışılmalıdır. Olumsuz sonuçlar da ifade edilmeli, sonraki çalışmalar ve planlananlar eklenmelidir. Tartışma da bir özet niteliği taşır.

## 12. Teşekkür ve Kaynaklar

### 12.1 Teşekkür (Acknowledgments)

Çalışma maddi bir destekle yapılmış olabilir. TÜBİTAK ya da üniversitelerin BAP birimleri gibi kurumlar desteği genellikle bir yayına ya da ürüne dönüşmesi amacıyla verir. Bu durumda yayında desteği kimin hangi proje numarasıyla verdiği belirtilmelidir, örneğin "Bu çalışma şu yıllarda TÜBİTAK tarafından şu numaralı proje kapsamında desteklenmiştir." Veri sağlayan bir kurum (örneğin anlaşma yapılan bir hastane) ya da GPU ve sunucu gibi hesaplama kaynağı sağlayan bir yer varsa onlar da anılır. Çalışmayla ilgisi olmayan kişisel teşekkürler (örneğin aile üyelerine) makaleye yazılmaz; bunlar tezde yazılabilir. Makalede çalışmanın yapımında emeği geçenlere yer verilir.

### 12.2 Kaynaklar (References)

Bilim birikimli bir olgudur: Eskiye dayanarak yeni şeyler bulmaya çalışırız ve çalışma belirli kaynaklar üzerine kurulur. Hiç kaynak içermeyen bir çalışma doğrudan ret sebebidir. Literatür taranırken makalelerin farklı kaynaklara atıf yaptığı görülür; bu atıfların stilleri makaleden makaleye değişir. Hoca konunun bir kısmını bu derste anlattı, ayrıntısını ve LaTeX uygulamasını sonraki derse bıraktı.

Slayttaki ilkeler (ekrandan, 01:05:00):

- Dergiler kaynakları ele alış biçiminde büyük farklılık gösterir. Biri 52 bilimsel dergiye bakmış ve kaynak listelemede 33 farklı stil bulmuştur [M. O'Connor, Br. Med. J. 1 (6104):31, 1978].
  - Neredeyse sonsuz çeşitlilikte kaynak stili olsa da çoğu dergi kaynakları üç genel yoldan biriyle gösterir: "ad ve yıl", "alfabe-numara" ve "atıf sırası".
- **Ad ve yıl sistemi** (çoğu zaman Harvard sistemi diye anılır) uzun yıllardır çok popülerdir ve birçok dergi ile kitapta kullanılır.
  - Büyük avantajı yazar için kolaylıktır: Kaynaklar numarasız olduğu için kolayca eklenip çıkarılabilir.
- **Alfabe-numara sistemi**, alfabetik sıralanmış bir kaynak listesinden numarayla atıf yapmaktır ve ad-yıl sisteminin bir türevidir.
  - Numarayla atıf baskı masraflarını sınırlı tutar; alfabetik liste, özellikle uzunsa, yazarlar için hazırlaması ve okuyucular için kullanması görece kolaydır.
- **Atıf sırası sistemi**, kaynaklara makalede geçtikleri sırayla numarayla atıf yapmaktır.
  - Ad-yıl sisteminin önemli baskı masrafından kaçınır; okuyucular da metinde geçtikçe bir-iki-üç sırasıyla kaynaklara hızla başvurabildikleri için bu sistemi sever.

Hoca anlatıma atıf sırası sisteminden başladı, çünkü alanımızda en çok görülen budur: IEEE makalelerinde makalenin başından itibaren köşeli parantez içinde 1, 2, 3, ... diye artan sırada giden kaynaklar görülür ve bunlar makalenin sonundaki listede yer alır. Elektronik bir makalede örneğin [3]'e tıklanınca o çalışmanın adına, nerede, kimin tarafından, hangi yılda yayımlandığına erişilir.

Alfabe-numara sisteminde kaynak listesi alfabetik sıralanır; hoca bunun çok kullanılmadığını söyledi.

Ad-yıl (Harvard) sisteminde metin içinde alıntının yapıldığı yerde yazarın (genellikle soy)adı ve yıl yuvarlak parantez içinde verilir. Hoca bu sistemin daha çok sosyal bilimlerde karşılaşıldığını, Harvard adının yanıltıcı olmaması gerektiğini söyledi. Okuyucu açısından dezavantajı, kaynaklar numaralanmadığı için ilgili kaynağın uzun listede bulunmasının zor olmasıdır; özellikle 50-60 sayfalık bir makalede metindeki ad-yıl bilgisini listede aramak zahmetlidir.

## 13. Proje Önerisi Değerlendirmelerinden Genel İlkeler

Dersin ikinci bölümünde hoca, dönem projesi kapsamında gruplar halinde hazırlanan TÜBİTAK 1001 biçimli proje önerilerini gruplarla tek tek görüştü. Görüşmelerde verilen geri bildirimler, önceki derslerde anlatılan proje yazımı ilkelerinin ve bu dersteki başlık kurallarının uygulamasıydı. Gruplara özgü ayrıntılar bu nota alınmadı; genel ilkeler şunlardır:

- **Başlık:** Çok uzun başlıklar (birden çok kavramı iki noktayla art arda sıralayan başlıklar) kısaltılmalı, çok kısa başlıklar ise Ar-Ge niteliğini ve kullanılacak yöntemi yansıtacak şekilde genişletilmelidir. Başlıkta parantez içi açıklama kullanılmaz. Kullanılacak yöntemin adı başlıkta yer alabilir. Örneğin bir "önleme" sistemi aslında yalnızca uyarı veriyorsa başlık buna göre "uyarı sistemi" olarak düzeltilmelidir.
- **Tek odak:** Proje "İsviçre çakısı" gibi düşünülmemelidir; görüntü işleme ile bambaşka bir veri işleme işini aynı projede toplamak yerine tek bir konuya odaklanılmalıdır. Bütün bir sistemi (araç kontrolü, mobil uygulama, arka uç, güvenlik) tasarlamak yerine projenin hangi bileşene katkı vereceği netleştirilmelidir.
- **Ar-Ge niteliği:** Daha önce yapılmış çalışmaları ve yöntemleri yeniden uygulamak Ar-Ge değildir; literatür araştırılıp neyin yeni olacağı açıkça yazılmalıdır. Herkesin yaptığı sıradan bir makine öğrenmesi uygulaması izlenimi veren öneriler yeterli değildir.
- **Fizibilite:** Verinin nasıl toplanacağı, girdinin ve çıktının ne olacağı, hangi kısıtlar altında çalışılacağı belirtilmelidir. Fizibilitesi olmayan bir metodoloji kabul edilemez.
- **Teknik katkı:** Bilgisayar mühendisliği projesinde vurgulanması gereken, konunun sosyal faydası değil önerilen yöntemin teknik katkısıdır. Çıkan parametreleri yorumlamayı başka bir alanın uzmanına bırakmak, bilgisayar mühendisinin katkısını belirsizleştirir.
- **Literatür:** Literatür taraması yalnızca ulusal tez veri tabanına dayanmamalıdır; asıl kaynak makalelerdir.
- **Özgün yazım:** Öneri metinleri yapay zeka araçlarıyla üretilmemelidir. Hoca, bunun etik dersi kapsamında kabul edilebilir bir gerekçesinin olmadığını ve metinlerin kendi cümlelerle yazılması gerektiğini vurguladı.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:15:03): Şimdiye kadar okuduğunuz makaleleri düşünün. Görüntü olarak bir makaleyi sıradan metinlerden ayırt eden özellikler nelerdir?

> **Cevap (derste verildi):** İlk göze çarpan, metnin çoğu dergide iki sütun halinde (bazılarında tek, nadiren üç sütun) olmasıdır. Yazı tipi de belirgindir (Times New Roman sık görülür ama Arial gibi başka yazı tipleri de kullanılır). Bir diğer özellik metnin iki yana yaslı olmasıdır; akademik metinlerin neredeyse tamamında böyledir.

**Soru 2** (derste sözlü, 00:19:35): Çok iyi bir çalışma yaptınız. Konferansa mı göndermek daha mantıklıdır, dergiye mi?

> **Cevap (derste verildi):** Genel olarak SCI kapsamındaki ya da Q1 bir dergide yayın daha prestijlidir; bildiri kitapları dergi kategorisinde sayılmaz. Ancak kabul oranı çok düşük, seçici bazı konferanslar dergilerden daha prestijli olabilir. Konferans bildirileri daha kısa, dergi makaleleri daha uzundur; yazım mantığı ise aynıdır.

**Soru 3** (derste sözlü, 00:25:00): Bir çalışmanın başlığı nasıl yazılmalıdır?

> **Cevap (derste verildi):** Anahtar kelimeleri içermeli, problemi ve yöntemi yansıtmalı, ne çok kısa ne çok uzun olmalıdır (en fazla 10-15 kelime). Başlık bir etikettir, tam cümle ya da tanım değildir; kısaltma, jargon ve soru cümlesi biçiminden kaçınılır.

**Soru 4** (derste sözlü, 00:26:21): Bir slaytın bir satırında kaç kelime olması önerilir?

> **Cevap (derste verildi):** Yaklaşık altı kelimeyi çok geçmemek önerilir; en fazla yedi-sekiz kelime olabilir.

**Soru 5** (ekrandan, 00:55:00): "Blood samples were taken from 48 informed and consenting patients . . . the subjects ranged in age from 6 months to 22 years" (Pediatr. Res. 6:26, 1972). Bu cümlenin sorunu nedir?

> **Cevap (derste verildi):** Cümlede dil bilgisi hatası yoktur. Sorun teleskopik yazımdır: Cümle, 6 aylık bebeklerin nasıl "bilgilendirilmiş onam" verdiğini okuyucuya sorgulatır. Anlam için gerekli ayrıntı (örneğin onamı kimin verdiği) atlanmıştır. Hoca ayrıca 6 ay ve 22 yaş sınırlarının neye göre seçildiğinin de açıklanması gerektiğini söyledi.

**Soru 6** (ekrandan, 00:55:00): "We rely on theatrical calculations to give the lifetime of a star on the main sequence" (Annu. Rev. Astron. Astrophys. 1:100, 1963). Bu cümlede yanlış yazılmış kelimeyi bulun.

> **Cevap (derste verildi):** "theatrical" (teatral, abartılı) kelimesi yanlıştır; doğrusu "theoretical" (kuramsal) olmalıdır. Kelime gerçekten var olduğu için yazım denetleyicisi hata olarak işaretlemeyebilir; hoca bu yüzden yazım hatalarına ayrıca dikkat edilmesi gerektiğini söyledi.

## Dersin Toparlaması

Bu derste bilimsel makalenin iskeleti olan IMRAD yapısı ve bu yapının etrafındaki öğeler baştan sona ele alındı. Tekrarlanabilirlik ilkesinden doğan bu düzende giriş problemi, literatürü ve katkıyı; Materyal ve Yöntem tekrarlanabilir ayrıntıyı; Bulgular yeni bilgiyi; Tartışma ise bu bilginin anlamını, kısıtlarını ve geleceğini anlatır. Başlığın bir etiket olarak kurulması, yazarlığın yalnızca aktif katkıya dayanması, özetin makalenin dürüst ve kaynaksız bir küçük kopyası olması, bilinen yöntemlere kaynak gösterilip yeni yöntemlerin tam anlatılması ve sonuçların gereksiz tekrar olmadan sunulması dersin ana ilkeleriydi. Kaynak gösterme sistemlerine (atıf sırası, alfabe-numara, ad-yıl) giriş yapıldı.

Bir sonraki derste kaynak gösterme konusunun ayrıntılarına geçilmesi ve anlatılanların bir dergi makalesi ile bir konferans bildirisi üzerinden uygulamalı olarak incelenmesi planlandı. Dersin ikinci bölümündeki proje önerisi görüşmeleri, başlık yazımı, tek odak, Ar-Ge niteliği ve fizibilite ilkelerinin somut uygulamaları oldu.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
