# Ders 8 Çalışma Özeti

## Genel Konular

- Hukuki ve etik konulara giriş
  - Bu ders, yönetimsel güvenlik bölümünün son konusudur. Bölümün planı: siber suç ve bilgisayar suçu, fikri mülkiyet (intellectual property), gizlilik (privacy) ve etik konular (ekrandan, 00:35:00).
  - Siber suç daha geniş kapsamlı bir kavramdır. Bilgisayar suçu ise bilgisayar kullanılarak işlenen ya da bilgisayara zarar veren suçtur.
  - Siber suçların iki ana hedefi vardır:
    - Fikri ve sınai haklar: telif hakları, patentler, firmalara ait gizli bilgiler, yazılımlar ve kaynak kodlar.
    - Gizlilik: kişiye ait sağlık kayıtları, adli kayıtlar, kredi kartı bilgileri, adres bilgileri gibi özel veriler.
- Bilgisayar suçlarının üç kategorisi (ABD Adalet Bakanlığı sınıflaması)
  - Bilgisayarın hedef olduğu suçlar: doğrudan sistemi hedef alır; verinin bütünlüğüne, sistemin bütünlüğüne, verinin gizliliğine ve erişilebilirliğine yöneliktir.
  - Bilgisayarın depolama aracı olarak kullanıldığı suçlar: bilgisayarda saklanan şifrelerin ya da kredi kartı bilgilerinin çalınması, bilgisayarda yasa dışı içerik (çocuk istismarı içeren görüntüler gibi) bulundurulması.
  - Bilgisayarın iletişim aracı olarak kullanıldığı suçlar: çevrim içi kumar, çocuk istismarı içeriği dağıtımı, yasaklı madde, alkol ve silah ticareti.
- Siber suç türlerinin hukuki gruplandırması
  - Sisteme yasa dışı giriş, yasa dışı müdahale (interception), verinin değiştirilmesi, sisteme müdahale, cihazların ve sistemin kötüye kullanımı, bilgisayar destekli sahtecilik ve dolandırıcılık (fraud), çocuk istismarı içeriğiyle ilgili suçlar.
  - <!-- BELİRSİZ: Bu liste 00:36:53-00:37:48 arasında bir slayttan okundu; o anın karesi yok. Hoca "Amerikan kanunlarındaki article 2, article 3" dedi; madde numaralı bu liste büyük olasılıkla Avrupa Konseyi Siber Suç Sözleşmesi'ne (Budapeşte, 2001) aittir. -->
- CERT 2007 E-Crime Watch anketi (ekrandan, 00:40:00)
  - Her suç türü için anket katılımcılarının yüzde kaçının bu suçla karşılaştığı (net %) ve kaynağın içeriden (insider), dışarıdan (outsider) ya da bilinmeyen olduğu verilir.
  - Tablo:

    | Suç türü | Net % | İçeriden % | Dışarıdan % | Bilinmeyen % |
    |---|---|---|---|---|
    | Virüs, solucan ve diğer kötü amaçlı kod | 74 | 18 | 46 | 26 |
    | Bilgiye, sisteme ya da ağa yetkisiz erişim/kullanım | 55 | 25 | 30 | 10 |
    | Yasa dışı spam e-posta üretimi | 53 | 6 | 38 | 17 |
    | Casus yazılım (adware hariç) | 52 | 13 | 33 | 18 |
    | Hizmet engelleme (DoS) saldırıları | 49 | 9 | 32 | 14 |
    | Dolandırıcılık (kredi kartı vb.) | 46 | 19 | 28 | 5 |
    | Oltalama (phishing) | 46 | 5 | 35 | 12 |
    | Diğer özel bilgilerin (müşteri, finans kayıtları) çalınması | 40 | 23 | 16 | 6 |
    | Fikri mülkiyet hırsızlığı | 35 | 24 | 12 | 6 |
    | Özel ya da hassas bilginin kasıtlı ifşası | 35 | 17 | 12 | 9 |
    | Müşteri kimlik hırsızlığı | 33 | 13 | 19 | 6 |
    | Sabotaj (bilgi, sistem ya da ağın kasıtlı bozulması/silinmesi) | 30 | 14 | 14 | 6 |
    | Kurum ağındaki zombi makineler / botnet | 30 | 6 | 19 | 10 |
    | Web sitesi tahrifatı (defacement) | 24 | 4 | 14 | 7 |
    | Şantaj (extortion) | 16 | 5 | 9 | 4 |
    | Diğer | 17 | 6 | 8 | 7 |

  - Fikri mülkiyet hırsızlığında kaynağı bilinen olayların yaklaşık üçte ikisi içeriden gelir (24'e karşı 12). Sabotajda içeriden ve dışarıdan oranlar eşittir.
  - Bu oranlar ABD içindir; hoca Türkiye için benzer bir araştırmaya literatürde rastlamadığını söyledi.
- Hukuki yaptırımların güvenlikteki yeri
  - Saldırganın motivasyonu bir kazanç elde etmektir: maddi getiri (fikri hakları ya da kredi kartı bilgilerini satmak, ekonomik casusluk) ya da manevi tatmin (kuruma kızgınlık, intikam).
  - Lojik, insan ve fiziksel tedbirler ne kadar iyi olursa olsun sistem bir şekilde ele geçirilebilir. Bunu engellemenin bir başka yolu caydırıcılıktır: eylemin suç olarak tanımlanması ve cezaların caydırıcı olması.
- Kolluk kuvvetlerinin zorlukları (ekrandan, 00:45:00)
  - Caydırıcılık, suçluların yakalanma ve kovuşturulma başarısıyla ilişkilidir.
  - Bu tür suçlarda bilgili ve deneyimli araştırmacı eksikliği.
  - Gereken teknolojinin bütçeyi aşabilmesi.
  - Siber suçun küresel doğası: internet sınırları olmayan bir ağlar ağıdır; suçlu çoğu zaman tek bir ülkenin yetki alanında değildir.
  - Uzak ülkelerin kolluk birimleriyle işbirliği eksikliği; ülkelerin kanunları birbirinden farklıdır.
  - Siber Suç Sözleşmesi (Convention on Cybercrime), suçlar için ortak bir terminoloji ve kanunları küresel olarak uyumlaştırmak için bir çerçeve getirir.
- Siber suçlular
  - Profil çıkarmak zordur; bilgisayar yetkinliği yüksek kişilerdir, bu yüzden onları araştıranların da en az onlar kadar yetkin olması gerekir.
  - Davranış karakteristikleri çok geniştir ve ülkeler arası düzenleme birliği olmadığı için küresel bir siber suçlu veri tabanı yoktur.
- Siber suç kurbanları (ekrandan, 00:50:00)
  - Kurbanlar, siber suçluların başarısından ve kolluğun başarısızlığından etkilenir; suç cezasız kaldıkça cesaretlenme artar.
  - Kurumların çoğu saldırıları önlemek için teknik, fiziksel ve insan faktörü kaynaklarına yeterince yatırım yapmamıştır.
  - Bildirim oranları düşüktür: kolluğa güvensizlik, kurumsal itibar kaygısı ve hukuki sorumluluk (civil liability) kaygısı.
- Kolluk kuvvetleriyle çalışma
  - Güvenlik algılama (detection), önleme (prevention) ve tepki (reaction) olarak bir bütündür; yalnız tedbir almak yeterli değildir.
  - BT güvenliğinden sorumlu yönetici, bir siber suç soruşturmasının ve kovuşturmasının nasıl yürüdüğünü, hangi bilgi ve delillerin işe yarayacağını ve bunların nasıl sağlanacağını, kurbanlara nasıl davranılacağını bilmelidir.
  - Kolluğa gerekli belge ve veriler verilmezse suçlu bulunamaz ve caydırıcılık oluşmaz.
- Fikri mülkiyet türleri
  - Patent: buluşu yapanın haklarını korur. Faydalı ürün (utility) patenti, tasarım patenti ve keşfedilen bir bitki için bitki patenti olabilir. İhlal: patentli ürünün yetkisiz üretilmesi, kullanılması, satılması ya da taklidinin üretilmesi.
  - Telif hakkı (copyright): bir ürünün ya da fikrin özgünlüğünü ve yaratıcısını ortaya koyar.
  - Tescilli marka (trademark): bir isim, sembol ya da cihaz olabilir (Coca-Cola, Nike, Adidas, Cisco gibi). Kullanılması ya da taklit edilmesi suç teşkil edebilir.
- Telif hakkı sahibinin hakları ve kapsamı (ekrandan, 00:55:00)
  - Haklar: çoğaltma, değiştirme, dağıtım, kamu önünde icra (performans) ve kamu önünde sergileme.
  - Kapsam: edebi eserler, müzik eserleri, dramatik eserler, pandomim ve koreografi, resim/grafik/heykel, sinema ve diğer görsel-işitsel eserler, ses kayıtları, mimari eserler, yazılımla ilgili eserler.
- Ağ ve bilgisayar güvenliğiyle ilgili fikri mülkiyet (ekrandan, 01:00:00)
  - Yazılım: ticari yazılım firmalarının ürünleri, shareware, bir kurumun iç kullanım için ürettiği özel (proprietary) yazılım, bireylerin ürettiği yazılım.
  - Veri tabanları: potansiyel ticari değeri olacak biçimde toplanıp düzenlenmiş veri. Hocaya göre bugün asıl değerli olan yazılımdan çok veri kümesi ve ondan çıkarılan anlamlı sonuçlardır.
  - Dijital içerik: ses ve video dosyaları, çoklu ortam ders içerikleri, web sitesi içeriği ve her türlü özgün dijital eser.
  - Algoritmalar: patentlenebilir algoritmaya örnek RSA açık anahtarlı şifreleme sistemidir.
- Kapalı ve açık algoritmalar
  - Video konferans (Zoom), içerik dağıtımı ve video akışı (Netflix, Prime), mesajlaşma (Skype) protokolleri çoğunlukla kapalı (proprietary), patentli algoritmalardır.
  - Açık algoritmalar RFC belgeleriyle yayımlanır ve herkes kullanabilir.
  - Hoca, Cisco'nun uzun süre yalnız kendisinin kullandığı bir yönlendirme algoritmasını 2013'te açarak RFC olarak yayımladığını örnek verdi.
- Türk Ceza Kanunu'nda bilişim suçları (ekrandan, 01:05:00)
  - 5237 sayılı TCK, "Bilişim Alanında İşlenen Suçlar" başlığı altında bilişim suçlarını 243-245. maddeler arasında düzenler:
    - Bilişim sistemine girme suçu (TCK m.243).
    - Sistemi engelleme, bozma, erişilmez kılma, verileri yok etme veya değiştirme suçu (TCK m.244).
    - Banka veya kredi kartının kötüye kullanılması suçu (TCK m.245).
    - Yasak cihaz veya program kullanma suçu (TCK m.245/a).
  - Dijital ortamda hakaret ve kişilik haklarına müdahale gibi suçlar da dijital ortamla ilişkilidir.
- Dijitalleşme ve yasal boşluklar
  - Sağlık, alışveriş, eğitim ve çalışma verileri dijital ortamdadır. Hastanelerdeki hayati cihazlar, akıllı ortez ve protezler, klimadan çamaşır makinesine ve robot süpürgeye kadar ev aletleri ağa bağlıdır.
  - İnsan bu cihazlarla ne kadar etkileşirse suç türleri de o kadar çeşitlenir; kanun ve yönetmeliklerin bu hıza yetişmesi zordur.
  - E-ticaretin ve abonelikle çalışan dijital içerik platformlarının yaygınlaşmasıyla (özellikle pandemiyle) siber suçların etki alanı genişlemiştir.
- ABD düzenlemeleri, dijital hak yönetimi ve gizlilik
  - ABD Digital Millennium Copyright Act (DMCA, 1998): tersine mühendislik, şifreleme araştırması, güvenlik testi ve kişisel gizlilik konularını düzenler.
  - Dijital hak yönetimi (DRM) bileşenleri: içerik sağlayıcı, dağıtıcı, müşteri.
  - Gizlilik konusu AB'deki haklar, ABD'deki gizlilik politikaları ve ISO 27000 standartları ile iç içedir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Fikri mülkiyet hırsızlığı ve gizli bilgi ifşası gibi suçların önemli bir kısmı içeriden gelir.
  - İçeriden saldırı; kurumun kendi personelinin bilerek (kızgınlık, intikam) ya da bilmeyerek (kendi bilgisayarının ele geçirilmesi) yol açtığı saldırılardır.
- Teknik tedbirler hiçbir zaman yeterli değildir; caydırıcılık hukuki yaptırımla sağlanır.
  - Caydırıcılık için kolluk ve adalet birimlerinin bilgi, deneyim, bütçe ve teknolojiye sahip olması gerekir.
- Siber suçlar küreseldir, kanunlar ise ülkeden ülkeye değişir.
  - Siber suçlarla ilgili dünyada oturmuş ortak bir düzenleme hâlâ yoktur.
- Kurum yöneticisi soruşturma sürecini ve delil toplamayı iyi bilmelidir.
  - Kolluğa doğru belgeler verilmezse suçlu bulunamaz.
- Algoritmalar da fikri haktır.
  - Kapalı (patentli) ve açık (RFC ile yayımlanan) algoritmalar ayrımı.

## Kısa Tekrar Notları

- Siber suçların iki ana hedefi: fikri ve sınai haklar, gizlilik.
- Bilgisayar suçu kategorileri: hedef olarak bilgisayar, depolama aracı olarak bilgisayar, iletişim aracı olarak bilgisayar.
- CERT 2007 anketinde en yaygın suç: kötü amaçlı kod (%74); fikri mülkiyet hırsızlığında içeriden oran (%24) dışarıdan oranın (%12) iki katı.
- Saldırgan motivasyonu: maddi ya da manevi getiri. Karşı önlem: tedbirin yanında caydırıcılık.
- Kolluğun zorlukları: uzman eksikliği, bütçe, küresel suç, uluslararası işbirliği eksikliği.
- Kurbanlar düşük oranda bildirir: kolluğa güvensizlik, itibar ve hukuki sorumluluk kaygısı.
- Güvenlik: algılama, önleme, tepki.
- Fikri mülkiyet: patent (faydalı ürün, tasarım, bitki), telif hakkı, tescilli marka.
- Telif hakları: çoğaltma, değiştirme, dağıtım, kamu önünde icra, kamu önünde sergileme.
- Güvenlikle ilgili fikri mülkiyet: yazılım, veri tabanı, dijital içerik, algoritma (örnek: RSA).
- TCK 5237: m.243 bilişim sistemine girme, m.244 sistemi engelleme/bozma/verileri yok etme veya değiştirme, m.245 banka/kredi kartı kötüye kullanımı, m.245/a yasak cihaz veya program kullanma.
- DMCA (1998), DRM bileşenleri (içerik sağlayıcı, dağıtıcı, müşteri), gizlilik ve ISO 27000.

## Detaylı Açıklamalar

Bu ders, birkaç haftadır süren yönetimsel güvenlik bölümünü hukuki ve etik konularla kapatır. Önceki derslerde lojik, fiziksel ve insan kaynaklı güvenlik tedbirleri ele alınmıştı. Hocanın çıkış noktası şudur: ne kadar tedbir alınırsa alınsın bir sistem bir şekilde ele geçirilebilir. Saldırgan bir kazanç peşindedir; bu kazanç maddi (çalınan fikri hakların ya da kredi kartı bilgilerinin satılması, ekonomik casusluk) ya da manevi (kuruma duyulan kızgınlığın tatmini) olabilir. Bu motivasyonu kırmanın bir yolu, eylemin suç olarak tanımlanması ve cezaların caydırıcı olmasıdır. Ceza riski yüksekse kişi ya eylemden vazgeçer ya da eylemini gizlemek için çok daha fazla uğraşmak zorunda kalır.

Siber suç, bilgisayar suçundan daha geniş bir kavramdır. ABD Adalet Bakanlığı bilgisayar suçlarını bilgisayarın rolüne göre üçe ayırır. Birincisinde bilgisayar doğrudan hedeftir ve saldırı veri ile sistemin bütünlüğüne, gizliliğine ve erişilebilirliğine yöneliktir. İkincisinde bilgisayar bir depo olarak düşünülür; içinde saklanan şifrelerin ya da kart bilgilerinin çalınması ya da yasa dışı içeriğin bilgisayarda bulundurulması bu gruptadır. Üçüncüsünde bilgisayar bir iletişim aracıdır; çevrim içi kumar ya da yasaklı madde ve silah ticareti bu araçla yürütülür.

CERT'in 2007 E-Crime Watch anketi, suçların kaynağını içeriden, dışarıdan ve bilinmeyen olarak ayırır. En yaygın suç kötü amaçlı koddur ve büyük ölçüde dışarıdan gelir. Buna karşılık fikri mülkiyet hırsızlığında içeriden oran dışarıdan oranın iki katıdır; sabotajda ise iki oran eşittir. Hocanın vurguladığı nokta, içeriden saldırının yalnız kötü niyetli personelden gelmediğidir: kendi bilgisayarı ele geçirilen ve bunun farkında olmayan bir çalışan üzerinden yapılan saldırı da içeriden sayılır.

> **Ders sonrası not:** Hoca casus yazılım için dışarıdan oranı 37, DoS için içeriden ve dışarıdan oranları 19 ve 28 olarak okudu; slayttaki değerler casus yazılım için 13/33, DoS için 9/32'dir (ekrandan, 00:40:00).

Hukuki süreç kâğıt üzerinde kolay görünse de uygulamada zordur. Suçu araştıracak kolluk ve adalet birimlerinin hangi tür suçla uğraştığını bilmesi, bütçesinin ve teknolojisinin yeterli olması gerekir. İnternet küresel bir yapı olduğu için suçlu çoğu zaman başka bir ülkenin yetki alanındadır; ülkelerin kanunları farklıdır ve bazı ülkeler başka ülkelere karşı işlenen suçlara göz yumabilir. Siber suçluların profilini çıkarmak da zordur; bilgisayar yetkinliği yüksek kişiler oldukları için araştırmacıların da aynı düzeyde yetkin olması gerekir. Suç cezasız kaldıkça suçlular cesaretlenir. Kurumlar ise saldırıları önleyecek teknik, fiziksel ve insan kaynaklarına yeterince yatırım yapmaz ve itibar ya da hukuki sorumluluk kaygısıyla saldırıları bildirmekten kaçınır. Bu yüzden BT güvenliğinden sorumlu yöneticinin soruşturma sürecini, gerekli delilleri ve bunların nasıl sağlanacağını bilmesi gerekir.

Siber suçların asıl hedeflerinden biri fikri mülkiyettir. Patent buluşu korur, telif hakkı eserin özgünlüğünü ve yaratıcısını korur, tescilli marka ise isim, sembol ya da cihazı korur. Ağ ve bilgisayar güvenliği bağlamında yazılımlar, ticari değeri olan veri tabanları, dijital içerikler ve algoritmalar fikri mülkiyettir. RSA açık anahtarlı şifreleme sistemi patentlenebilir algoritmaya örnektir. Video konferans, video akışı ve mesajlaşma uygulamalarının protokolleri çoğunlukla kapalı ve patentlidir; RFC ile yayımlanan algoritmalar ise açıktır ve herkes kullanabilir.

Türkiye'de bilişim suçları 5237 sayılı TCK'nın 243-245. maddelerinde düzenlenmiştir (ekrandan, 01:05:00). Hoca, dijitalleşmenin sağlık, ticaret, eğitim ve ev aletlerine kadar yayıldığını, bu yüzden suç türlerinin çeşitlendiğini ve kanunların bu hıza yetişmekte zorlandığını vurguladı. Ders, ABD'deki DMCA (1998), dijital hak yönetimi ve gizlilik düzenlemelerine kısa bir bakışla kapandı. Hocaya göre kaynak ABD merkezli olduğu için ayrıntıya girmenin pratik bir anlamı yoktur; kanuni ve etik süreçler ülkeden ülkeye değişir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
