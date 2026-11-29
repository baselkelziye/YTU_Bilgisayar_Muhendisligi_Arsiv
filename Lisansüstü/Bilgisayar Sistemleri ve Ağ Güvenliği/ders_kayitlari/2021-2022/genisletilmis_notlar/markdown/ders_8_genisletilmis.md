# Ders 8 Genişletilmiş Notu: Hukuki ve Etik Konular: Siber Suçlar ve Fikri Mülkiyet

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin yeri ve planı
- 2. Siber suç ve bilgisayar suçu
- 3. CERT 2007 E-Crime Watch anketi
- 4. Neden hukuki yaptırımlar?
- 5. Kolluk kuvvetlerinin zorlukları ve siber suçlular
- 6. Siber suç kurbanları ve kolluk kuvvetleriyle çalışma
- 7. Fikri mülkiyet türleri
- 8. Ağ ve bilgisayar güvenliğiyle ilgili fikri mülkiyet
- 9. Türk Ceza Kanunu'nda bilişim suçları
- 10. Dijitalleşme ve yasal boşluklar
- 11. DMCA, dijital hak yönetimi ve gizlilik
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin yeri ve planı

Bu ders, birkaç haftadır süren yönetimsel güvenlik bölümünün son konusudur. Önceki haftalarda güvenlik yönetimi, risk değerlendirmesi, fiziksel güvenlik, insan kaynağı güvenliği ve güvenlik denetimi işlenmişti. Bu hafta hukuki ve etik konular ele alınır.

Bölümün planı slaytta dört başlık olarak verilir (ekrandan, 00:35:00):

- Siber suç ve bilgisayar suçu (Cybercrime and Computer Crime)
- Fikri mülkiyet (Intellectual Property)
- Gizlilik (Privacy)
- Etik konular (Ethical Issues)

Hoca, kaynak kitabın ABD ve Avrupa Birliği düzenlemelerine dayandığını, Türkiye için ise TCK'daki bilişim suçlarının internetten aranarak ulaşılabileceğini belirterek başlar.

## 2. Siber suç ve bilgisayar suçu

### 2.1 Kavramlar ve ana hedefler

Konu siber suçlar ve bilgisayar suçları çatısı altında incelenir. Siber suç daha geniş kapsamlı bir kavramdır. Bilgisayar suçu ise bilgisayar kullanılarak işlenen ya da bilgisayara zarar veren suç olarak düşünülebilir.

Siber suçların iki ana hedefi vardır:

- **Fikri ve sınai haklar (intellectual property):** telif hakları, patentler, firmalara ait gizli bilgiler, yazılımlar ve yazılım kodları.
- **Gizlilik (privacy):** kişiye ait özel bilgiler; sağlık kayıtları, adli kayıtlar, kredi kartı bilgileri, adres bilgileri.

### 2.2 Bilgisayarın rolüne göre üç kategori

ABD Adalet Bakanlığı bilgisayar suçlarını, suçta bilgisayarın oynadığı role göre üç kategoride değerlendirir:

- **Bilgisayarın hedef olduğu suçlar:** Doğrudan bilgisayar sistemini hedef alır. Saldırı, bilgisayardaki verinin bütünlüğüne, sistemin bütünlüğüne, verinin gizliliğine ve erişilebilirliğine yöneliktir.
- **Bilgisayarın depolama aracı olduğu suçlar:** Bilgisayar bir depo olarak düşünülür ve o depoya karşı ya da onu kullanarak suç işlenir. Örnekler: bilgisayar sistemindeki şifrelerin çalınması, bilgisayarda saklanan kredi kartı bilgilerinin çalınması, bilgisayarda çocuk istismarı içeren görüntü ya da kayıt bulundurulması.
- **Bilgisayarın iletişim aracı olduğu suçlar:** Bilgisayar suçu işlemek için iletişim aracı olarak kullanılır. Örnekler: çevrim içi kumar, çocuk istismarı içeriği dağıtımı, yasaklı madde ticareti, alkol ve silah ticareti.

### 2.3 Siber suçların hukuki gruplandırması

Hoca ardından madde numaralarıyla ("article 2, article 3" diye) gruplandırılmış siber suç listesini anlatır:

- Sisteme yasa dışı giriş (illegal access)
- Yasa dışı müdahale, iletişimin dinlenmesi (illegal interception)
- Verinin yasa dışı değiştirilmesi (data interference)
- Sisteme müdahale (system interference)
- Sistemin ve cihazların kötüye kullanımı (misuse of devices)
- Bilgisayar destekli sahtecilik ve dolandırıcılık (forgery, fraud)
- Çocuk istismarı içeriğiyle ilgili suçlar

<!-- BELİRSİZ: Bu liste 00:36:53-00:37:48 arasında bir slayttan anlatıldı; o anın karesi yok, maddeler altyazıdan kuruldu. Hoca kumarla ilgili suçları da saydı, ancak bunun slaytta olup olmadığı doğrulanamadı. -->

> **Ders sonrası not:** Hoca bu maddeleri "Amerikan kanunlarındaki article 2, article 3" diye andı. Bu madde numaralı suç listesi büyük olasılıkla Avrupa Konseyi'nin Siber Suç Sözleşmesi'ne (Budapeşte Sözleşmesi, 2001) aittir; ABD de bu sözleşmeye taraftır.

## 3. CERT 2007 E-Crime Watch anketi

### 3.1 Tablo

Hoca, CERT'in 2007 yılındaki E-Crime Watch anketinin sonuçlarını gösterir (ekrandan, 00:40:00). Tabloda her suç türü için katılımcıların yüzde kaçının bu suçla karşılaştığı (net %) ve suçun kaynağının içeriden (insider), dışarıdan (outsider) ya da bilinmeyen olduğu verilir.

| Suç türü | Net % | İçeriden % | Dışarıdan % | Bilinmeyen % |
|---|---|---|---|---|
| Virüs, solucan ve diğer kötü amaçlı kod | 74 | 18 | 46 | 26 |
| Bilgiye, sisteme ya da ağa yetkisiz erişim/kullanım | 55 | 25 | 30 | 10 |
| Yasa dışı spam e-posta üretimi | 53 | 6 | 38 | 17 |
| Casus yazılım (adware hariç) | 52 | 13 | 33 | 18 |
| Hizmet engelleme (DoS) saldırıları | 49 | 9 | 32 | 14 |
| Dolandırıcılık (kredi kartı vb.) | 46 | 19 | 28 | 5 |
| Oltalama (kurumu taklit ederek abonelerin ya da çalışanların kişisel verilerini toplama) | 46 | 5 | 35 | 12 |
| Diğer özel bilgilerin (müşteri, finans kayıtları vb.) çalınması | 40 | 23 | 16 | 6 |
| Fikri mülkiyet hırsızlığı | 35 | 24 | 12 | 6 |
| Özel ya da hassas bilginin kasıtlı ifşası | 35 | 17 | 12 | 9 |
| Müşteri kimlik hırsızlığı | 33 | 13 | 19 | 6 |
| Sabotaj (bilgi, sistem ya da ağın kasıtlı bozulması, silinmesi, tahribi) | 30 | 14 | 14 | 6 |
| Kurum ağındaki zombi makineler, botnet kullanımı | 30 | 6 | 19 | 10 |
| Web sitesi tahrifatı (defacement) | 24 | 4 | 14 | 7 |
| Şantaj (extortion) | 16 | 5 | 9 | 4 |
| Diğer | 17 | 6 | 8 | 7 |

> **Ek bilgi (derste anlatılmadı):** Satırlardaki içeriden, dışarıdan ve bilinmeyen yüzdelerinin toplamı net yüzdeye eşit değildir (örneğin kötü amaçlı kod satırında 18 + 46 + 26 = 90, net değer 74). Büyük olasılıkla bir katılımcı aynı suç türünü hem içeriden hem dışarıdan yaşamış olabildiği için kaynak sütunları ayrı ayrı sayılmıştır.

### 3.2 Hocanın yorumları

- En yaygın suç kötü amaçlı kod saldırılarıdır (%74); bunların büyük kısmı dışarıdan gelir (%46), içeriden oranı %18'dir.
- Yetkisiz erişim ve kullanımda (%55) içeriden oran %25, dışarıdan oran %30'dur.
- Fikri mülkiyet hırsızlığında (%35) içeriden oran %24, dışarıdan oran %12'dir. Kaynağı bilinen olayların yaklaşık üçte ikisi içeriden, üçte biri dışarıdan gelir.
- Gizli bilgilerin kasıtlı ifşasında (%35) içeriden oran %17'dir.
- Müşteri kimlik hırsızlığında içeriden ve dışarıdan oranlar birbirine yakındır (13 ve 19).
- Sabotajda (%30) oranların yarısı içeriden, yarısı dışarıdandır (14 ve 14).
- Zombi makinelerde içeriden oran yalnız %6'dır.

> **Ders sonrası not:** Hoca casus yazılım için dışarıdan oranı 37 olarak, DoS için içeriden ve dışarıdan oranları 19 ve 28 olarak okudu. Slayttaki değerler casus yazılım için 13 / 33, DoS için 9 / 32'dir (ekrandan, 00:40:00).

Hoca bu oranların ABD için yapıldığını, Türkiye için benzer bir araştırmaya literatürde rastlamadığını ve böyle bir çalışmanın faydalı olacağını söyler.

### 3.3 İçeriden ve dışarıdan saldırgan

Bu noktada bir öğrenci, "içeriden" ifadesinin ilgili kurumun içi anlamına gelip gelmediğini sorar. Hoca, saldırının kurumun iç ağından (intranet) geldiğini söyler.

Hoca, önceki konulardaki insider/outsider gruplandırmasını hatırlatır. İçeriden saldırı; kurumun kendi personeli, ayrılan personeli, memnun olmayan ya da kızgın personeli ya da ele geçirilmiş (compromise edilmiş) personeli üzerinden yapılan saldırıdır. Personel bunu bilerek (kızgınlık, intikam alma motivasyonu) ya da bilmeyerek yapabilir. Bilmeyerek içeriden saldırıya örnek: çalışanın kendi bilgisayarındaki yanlış kullanım nedeniyle sistemin ele geçirilmesi ve saldırının bu bilgisayar üzerinden yapılması. Bu durum da içeriden saldırı sayılır.

## 4. Neden hukuki yaptırımlar?

Gizli bir bilgi bir değer taşıdığında ona saldırı olması da muhtemeldir. Saldırganın motivasyonu bir şey kazanmaktır:

- **Maddi getiri:** Fikri ve sınai haklar ekonomik casuslukla ele geçirilip başka bir yere satılabilir. Kredi kartı bilgileri ele geçirilip gelir elde edilebilir.
- **Manevi getiri:** Saldırganın kuruma karşı bir kızgınlığı vardır ve saldırıyı manevi tatmin için yapar.

Şimdiye kadar yönetimsel süreçte alınacak tedbirler lojik, insan ve fiziksel bağlamda değerlendirildi. Ancak hep şu söylendi: ne yapılırsa yapılsın sistem bir şekilde ele geçirilebilir. Saldırganın motivasyonunu kırmanın bir başka yolu **caydırıcılıktır**. Eylemler suç olarak tanımlanır ve cezalar caydırıcı olursa kişiler bunu yapmaktan kaçınır ya da eylemini gizli tutmak için çok daha fazla uğraşmak zorunda kalır. Bilgisayarla ilgili suçlardaki tutukluluk ve hükümlülük süreleri kişileri caydırır.

Ancak siber suçlar güncel teknolojik sistemlere ve dijital bilgilere karşı işlenir. Bu yüzden bunlarla ilgili kanun yapmak da, suçu takip edip araştırmak da zordur.

## 5. Kolluk kuvvetlerinin zorlukları ve siber suçlular

### 5.1 Kolluk kuvvetlerinin zorlukları

Slayttaki maddeler (ekrandan, 00:45:00):

- Kolluğun bilgisayar ve ağ saldırıları üzerindeki caydırıcı etkisi, suçluların yakalanma ve kovuşturulma başarısıyla ilişkilidir.
- Kolluk birimlerinin zorlukları:
  - Bu tür suçlarla uğraşmakta bilgili ve deneyimli araştırmacı eksikliği.
  - Gereken teknolojinin bütçeyi aşabilmesi.
  - Siber suçun küresel doğası.
  - Uzak ülkelerin kolluk birimleriyle işbirliği ve koordinasyon eksikliği.
- Siber Suç Sözleşmesi (Convention on Cybercrime), suçlar için ortak bir terminoloji ve kanunları küresel olarak uyumlaştırmak için bir çerçeve getirir.

Hoca maddeleri şöyle açar. Suçu araştıracak kişinin bilgi ve deneyimi olmalı; kolluk ve adalet birimleri hangi tip suçla uğraştıklarının farkında olmalıdır. Bütçeleri iyi olmalı ve suçu araştıracak teknolojilere sahip olmalıdırlar. Araştırma teknolojisi ve insan kaynağı yoksa suçu ortaya çıkarmak ve failini bulmak kolay değildir.

Bilgisayar ağları dersinde de söylendiği gibi internet sınırları olmayan küresel bir yapıdır, ağların ağıdır. Suçlar genellikle küresel boyutta işlenir ya da küresel etki yapar. Suçu ve suçluyu takip etmek çoğu zaman tek bir ülkenin, tek bir otoritenin sınırları içinde kalmaz. Ülkelerin hukuki süreçleri ve kanunları birbirinden farklıdır. Ayrıca bazı ülkelere karşı işlenen suçlarda başka ülkelerin suçluyu kolladığı gözlemlenebilir. Bu durumda suçlunun takibi ve cezalandırılması zorlaşır.

### 5.2 Siber suçlular

Siber suçlulara bir profil çıkarmak kolay değildir. Bu kişiler bilgisayar yeteneği ve kıvraklığı yüksek kişilerdir; onları yakalayacak kişilerin de en az onlar kadar bilgisayar yetkinliğine sahip olması gerekir. Kolluk kuvvetlerinde bu yetkinlikte bilişim suç araştırmacısı bulmak pek olası değildir.

Bilişim sistemleriyle ilgili suçların davranış karakteristiği de çok geniştir. Ülkeler arasında düzenleme ve eşgüdüm olmadığı için dünyada siber suçlularla ilgili küresel bir veri tabanı da yoktur.

## 6. Siber suç kurbanları ve kolluk kuvvetleriyle çalışma

### 6.1 Kurbanlar

Slayttaki akış (ekrandan, 00:50:00):

```text
Kurbanlar, siber suçluların başarısından ve kolluğun başarısızlığından etkilenir
        |
        v
Bu kurumların çoğu saldırıları önlemek için teknik, fiziksel ve insan faktörü
kaynaklarına yeterince yatırım yapmamıştır
        |
        v
Bildirim oranları düşüktür: kolluğa güvensizlik, kurumsal itibar kaygısı,
hukuki sorumluluk (civil liability) kaygısı
```

Hocaya göre siber suçtan etkilenip zarar gören, ama kanuni olarak takip edemeyen ya da suçlusu bulunamayan herkes siber suçun kurbanıdır. Siber suçluların yetkinliği ve araştırma birimlerinin teknolojik ve insan kaynağı eksiklikleri nedeniyle suç cezasız kaldıkça suçlular cesaretlenir. Konu dönüp dolaşıp bütçe ve insan faktörüne gelir: kurumlar teknik, fiziksel ve insan kaynaklarına yatırım yaparak siber suçların kurbanı olmanın önüne geçebilir.

### 6.2 Kolluk kuvvetleriyle çalışma

Yalnız tedbir almak yeterli değildir. Güvenlik algılama (detection), önleme (prevention) ve tepki (reaction) olarak bir bütündür. Siber saldırıyı algılamak için gerekli tedbirler alınabilir, elektronik belgeler ve insan kaynağı hazırlanabilir.

BT güvenliğinden sorumlu yönetici şunları bilmelidir:

- Bir siber suç soruşturmasının ve hukuki kovuşturmanın nasıl yapıldığı.
- Kovuşturmada işe yarayacak bilgilerin, girdilerin ve delillerin neler olduğu ve bunların nasıl sağlanacağı.
- Siber suçun kurbanı olan kişilere nasıl davranılacağı, nasıl bir yol izleneceği.

Kurum kolluğa "saldırıya uğradık, gelin araştırın" dese bile gerekli belge ve verileri vermezse soruşturma uygun biçimde yapılamaz, suçlu bulunup hak ettiği cezayı alamaz. Ceza verilemezse potansiyel saldırganlara karşı caydırıcılık da oluşmaz. Bu yüzden yönetim hukuki süreci bir bütün olarak değerlendirmelidir.

## 7. Fikri mülkiyet türleri

Siber saldırıların bir hedefi fikri ve sınai haklardır. Üç temel tür vardır.

### 7.1 Patent

Patent, buluşu yapanın haklarını korur. Faydalı bir ürün (utility patent), bir tasarım (design patent) ya da keşfedilen bir bitki (plant patent) patentlenebilir. Patente karşı suç; patentli ürünün yetkisiz biçimde üretilmesi, kullanılması, satılması ya da taklidinin üretilmesidir.

### 7.2 Telif hakkı

Telif hakkı (copyright), bir ürünün ya da fikrin özgünlüğünü belirleyen ve yaratıcısını ortaya koyan haktır. Slayttaki maddeler (ekrandan, 00:55:00):

Telif hakkı sahibinin ihlale karşı korunan münhasır hakları:

- Çoğaltma hakkı (reproduction right)
- Değiştirme hakkı (modification right)
- Dağıtım hakkı (distribution right)
- Kamu önünde icra hakkı (public-performance right); örneğin bir müzik ya da sanat etkinliği
- Kamu önünde sergileme hakkı (public-display right); örneğin bir resmin ya da portrenin halka gösterilmesi

Telif hakkının uygulandığı eserler:

- Edebi eserler
- Müzik eserleri
- Dramatik eserler
- Pandomim ve koreografi eserleri
- Resim, grafik ve heykel eserleri
- Sinema ve diğer görsel-işitsel eserler
- Ses kayıtları
- Mimari eserler
- Yazılımla ilgili eserler

Bu eserleri izinsiz kullanan, dağıtan ya da satanlar hakkında hukuki süreç başlatılabilir.

### 7.3 Tescilli marka

Tescilli marka (trademark) bir isim, bir sembol ya da bir cihaz olabilir. Örnekler: Coca-Cola adı, Nike, Adidas, ağ cihazı üreticisi Cisco. Tescilli markaların izinsiz kullanılması ya da taklit edilmesi suç teşkil edebilir.

## 8. Ağ ve bilgisayar güvenliğiyle ilgili fikri mülkiyet

### 8.1 Dört örnek tür

Ağ ve bilgisayar güvenliği bağlamında birçok fikri mülkiyet türü önemlidir. Slayttaki en belirgin örnekler (ekrandan, 01:00:00):

- **Yazılım:** ticari yazılım firmalarının ürettiği programlar, shareware, bir kurumun iç kullanım için ürettiği özel (proprietary) yazılım, bireylerin ürettiği yazılım.
- **Veri tabanları:** potansiyel ticari değeri olacak biçimde toplanmış ve düzenlenmiş veri.
- **Dijital içerik:** ses ve video dosyaları, çoklu ortam ders içerikleri, web sitesi içeriği ve her türlü özgün dijital eser.
- **Algoritmalar:** patentlenebilir algoritmaya örnek RSA açık anahtarlı şifreleme sistemidir.

Hoca veri tabanlarının önemini şöyle açıklar: bugün asıl değerli olan yazılımdan çok veri kümesi ve ondan anlamlı sonuçlar elde etmektir; hareket (işlem) bilgileri de bir değerdir. Algoritmalar için de bir algoritma geliştirildiğinde patentlenerek başkalarının kullanması engellenebilir.

> **Ek bilgi (derste anlatılmadı):** RSA algoritmasının ABD patenti 1983'te alınmış ve 2000 yılında sona ermiştir; o tarihten beri algoritma serbestçe kullanılabilmektedir.

### 8.2 Kapalı ve açık algoritmalar

Sesli ve görüntülü iletişim platformlarının (Zoom gibi), içerik dağıtım ve video akışı hizmetlerinin (Netflix, Prime gibi) ya da mesajlaşma uygulamalarının (Skype gibi) kullandığı dağıtım ve iletişim protokolleri açık değildir. Bunlar kapalı (proprietary), patentli algoritmalardır ve yalnız sahibi tarafından kullanılır.

Açık algoritmalar ise RFC belgeleriyle yayımlanır ve herkes tarafından kullanılabilir. Hoca, Cisco'nun uzun süre yalnız kendisinin kullandığı bir yönlendirme algoritmasının 2013'te alınan bir kararla açılıp RFC belgesi olarak yayımlandığını örnek verir. Böylece algoritmalar da bir fikri hak olarak karşımıza çıkar.

> **Ders sonrası not:** Söz konusu algoritma büyük olasılıkla Cisco'nun EIGRP protokolüdür. Cisco 2013'te EIGRP'yi açacağını duyurmuş ve IETF taslağı yayımlamıştır; bilgilendirici RFC 7868 olarak yayımlanması büyük olasılıkla 2016'dadır.

## 9. Türk Ceza Kanunu'nda bilişim suçları

Hoca, Türkiye'de bilişim suçlarının nasıl düzenlendiğini göstermek için internette bir avukatın hazırladığı bir yazıyı açar (ekrandan, 01:05:00). 5237 sayılı Türk Ceza Kanunu, "Bilişim Alanında İşlenen Suçlar" başlığı altında bilişim suçlarını 243 ile 245. maddeler arasında düzenler:

| Madde | Suç |
|---|---|
| TCK m.243 | Bilişim sistemine girme suçu |
| TCK m.244 | Sistemi engelleme, bozma, erişilmez kılma, verileri yok etme veya değiştirme suçu |
| TCK m.245 | Banka veya kredi kartının kötüye kullanılması suçu |
| TCK m.245/a | Yasak cihaz veya program kullanma suçu |

Ekrandaki yazıda bilişim sistemine girme suçu şöyle tanımlanır (ekrandan, 01:05:00): bir bilişim sistemindeki verilere uzaktan bağlanarak ya da sisteme bizzat fiziki yakınlıkla erişmek. Bu, bilişim suçları içinde işlenmesi en basit suç tipidir; örneğin bir kişinin sosyal medya ya da e-posta hesabına izni olmadan şifresini ya da diğer güvenlik önlemlerini devre dışı bırakarak erişmek. Yazıda ayrıca mağdurun rızasının bu suçta hukuka uygunluk nedeni olduğu belirtilir: hak sahibi başkasına sisteme girme izni vermiş ya da şifresini vermişse fiil hukuka uygun hale gelir.

Hoca, bu maddelerin yanında dijital ortamda hakaret, dijital ortamda kişilik haklarına müdahale ve dijital ortamda yasa dışı içerik dağıtımı gibi suçların da dijital ortamla ilişkili olduğunu söyler. Bu suçlar madde madde gruplandırılıp ilgili kanun maddeleriyle eşleştirilebilir. Patent alırken hangi kanun ve yönetmeliklerin uygulandığı ve bunların Türkiye'de ve dünyada nasıl takip edildiği de aynı bağlamda incelenebilecek konulardır.

## 10. Dijitalleşme ve yasal boşluklar

Hoca, siber suçlarla ilgili dünyada oturmuş ortak bir düzenleme hâlâ olmadığını vurgular. İnternetin ve sistemlerin yaygınlığı ülkeden ülkeye değişir: bazı ülkelerde hemen her şey dijitalleşmişken bazılarında bu kadar yaygın değildir ve bazı ülkelerde dijital suçlarla ilgili düzenlemeler hâlâ gelişmemiştir. Türk Ceza Kanunu açısından da bilişim suçlarında yasal boşluklar bulunduğu, bu konunun akademik çalışmalara konu olduğu belirtilir.

Bunun nedeni dijitalleşmenin her alana yayılmasıdır:

- Sağlık, alışveriş, eğitim ve çalışma verilerimiz dijital ortamdadır.
- Hastanelerdeki hayati cihazlar bilgisayar ağına bağlıdır.
- İnsanlarda kullanılan ortez ve protezlerin bir kısmı yarı akıllı ya da tamamen akıllı cihazlardır; bunların ele geçirilip insana zarar verilmesi mümkündür.
- Evdeki klima, buzdolabı, çamaşır makinesi, süpürge ve akıllı robotlar ağa bağlıdır.

İnsan bu cihazlarla ne kadar etkileşirse işlenecek suçlar da o kadar çeşitlenir. Kanunların ve yönetmeliklerin bu gelişmeyi yakalaması kolay değildir.

Hukuk ve ekonomi gibi alanlarda da bilişim sistemi yapının ana aktörü haline gelmiştir ve bu alanlar siber suçlardan etkilenir. Eskiden siber suçlar daha çok bankacılığı ilgilendirirken, e-ticaretin yaygınlaşması ve toplam ticaretteki payının artmasıyla (özellikle pandemiyle) ticaret alanında da etkin bir aktör haline gelmiştir. Abonelik sistemiyle çalışan dijital içerik dağıtım platformları (Netflix, Prime, Amazon ve Türkiye'deki yerli dijital platformlar) yaygınlaştıkça siber suçların etki alanı da genişler.

## 11. DMCA, dijital hak yönetimi ve gizlilik

ABD'de 1998 tarihli Digital Millennium Copyright Act (DMCA) bulunur. Hoca bu kanunun tersine mühendislik (reverse engineering), şifreleme araştırmaları (encryption research), güvenlik testleri ve kişisel gizlilikle ilgili hususları belirlediğini söyler.

<!-- BELİRSİZ: Hoca bu bölümde "Gino Public License" gibi duyulan bir ifade de kullandı (01:11:54); büyük olasılıkla GNU General Public License kastedildi, ancak o anın karesi yok. -->

> **Ek bilgi (derste anlatılmadı):** DMCA genel olarak telif korumalı eserlere erişimi denetleyen teknik önlemlerin aşılmasını yasaklar. Tersine mühendislik, şifreleme araştırması, güvenlik testi ve kişisel gizliliğin korunması bu yasağın büyük olasılıkla belirli koşullara bağlı istisnalarıdır.

Dijital hak yönetimi (Digital Rights Management, DRM), dijital içeriğin kullanım haklarını yönetir. Bileşenleri içerik sağlayıcılar, dağıtıcılar ve müşterilerdir; hoca bu ağın sürekli geliştiğini belirtir.

Gizlilik konusu Avrupa Birliği'ndeki haklar, ABD'deki gizlilik (privacy) politikaları ve ISO standartlarıyla iç içedir. Güvenlik standartları anlatılırken ele alınan ISO 27000 ailesinde gizlilikle ilgili ifadeler ve bileşenler fazlasıyla mevcuttur. Hoca, kaynak ABD merkezli olduğu için bu ayrıntılara girmenin pratik bir anlamı olmadığını; ilgilenenlerin ABD, Avrupa ya da Türkiye'deki gizlilik düzenlemelerinin hangi kavramları ve hakları koruma altına aldığını inceleyebileceğini söyler.

## Örnek Sorular

### Soru 1

(derste sözlü, 00:39:14)

CERT 2007 anketindeki "içeriden" (insider) kaynak ifadesi ne anlama gelir?

> **Cevap (derste verildi):** Saldırının ilgili kurumun içinden, kurumun iç ağından (intranet) gelmesi demektir. İçeriden saldırı kurumun kendi personeli, ayrılan, memnun olmayan ya da ele geçirilmiş personeli üzerinden yapılır. Personelin bilmeden yol açtığı saldırılar da (örneğin kendi bilgisayarının ele geçirilip saldırının onun üzerinden yapılması) içeriden sayılır.

## Dersin Toparlaması

Bu derste yönetimsel güvenlik bölümü hukuki ve etik konularla kapatıldı. Siber suçların iki ana hedefi olan fikri mülkiyet ve gizlilik tanıtıldı, bilgisayar suçları bilgisayarın hedef, depo ve iletişim aracı olmasına göre üçe ayrıldı. CERT 2007 anketi, kötü amaçlı kodun en yaygın suç olduğunu, fikri mülkiyet hırsızlığı gibi suçlarda ise içeriden kaynağın baskın olduğunu gösterdi. Teknik tedbirlerin hiçbir zaman tam koruma sağlamadığı, caydırıcılığın hukuki yaptırımla sağlandığı, ancak uzman ve bütçe eksikliği ile siber suçun küresel doğası nedeniyle kolluğun ciddi zorluklarla karşılaştığı vurgulandı. Kurumların da algılama, önleme ve tepki bütünlüğü içinde soruşturma sürecini ve delil toplamayı bilmesi gerektiği belirtildi.

İkinci kısımda fikri mülkiyetin türleri (patent, telif hakkı, tescilli marka), telif hakkı sahibinin hakları ve güvenlik bağlamındaki fikri mülkiyet (yazılım, veri tabanı, dijital içerik, algoritma) ele alındı. Türkiye'de bilişim suçlarının 5237 sayılı TCK'nın 243-245. maddelerinde düzenlendiği gösterildi; dijitalleşmenin her alana yayılmasıyla kanunların suç türlerinin çeşitlenmesine yetişmekte zorlandığı vurgulandı. Ders, DMCA, dijital hak yönetimi ve gizlilik düzenlemelerine kısa bir bakışla sona erdi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
