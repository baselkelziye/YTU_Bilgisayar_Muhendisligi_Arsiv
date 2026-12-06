# Ders 2 Çalışma Özeti

## Genel Konular

- Bilimsel bilgiye erişim: kütüphaneden dijital kütüphaneye
  - Bilginin toplu bulunduğu yer tarihsel olarak kütüphanedir; günümüzde araştırma için fiziksel kütüphaneye gidilmez, dijital kütüphaneler internet üzerinden kullanılır.
  - Dijitalleşme erişimi kolaylaştırsa da yayın sayısı ve yayın kanalı arttıkça taranması gereken kaynak miktarı da artar. Tek bir kütüphane yerine 80 ayrı kütüphaneyi gezmek zorunda kalmak gibi bir durum ortaya çıkar.
- Üniversite kütüphanesinin sundukları (ekrandan, 00:15:00)
  - Slayttaki rakamlar 2015 faaliyet raporundan alınmıştır: 2015'te 130.301 kitap; üniversitede yapılmış toplam 9754 tez (1.508 doktora, 8.082 yüksek lisans).
  - Ders sonrası not: slayttaki alt kalemlerin toplamı 1.508 + 8.082 = 9.590'dır, slayttaki 9754 toplamıyla tutmaz; farkın nedeni derste açıklanmadı.
  - Çevrimiçi olmayan bir tezi talep etmek mümkündür. Tez veritabanı görece yenidir; eski tezlerin hepsine elektronik olarak ulaşılamayabilir.
  - Kütüphanenin birçok dijital yayına, indekse ve dijital kütüphaneye üyeliği vardır. Bu üyelikler genellikle konum tabanlıdır: kampüs ağından, üniversitenin IP adreslerinden biriyle çıkan trafik üyelik kapsamında sayılır.
  - Kampüs dışından erişim için ters vekil sunucu (reverse proxy) kullanılır: kullanıcı adı ve şifreyle kampüsteki vekil sunucuya bağlanılır, trafik oradan üniversitenin IP adresiyle dışarı çıkar.
  - Daha yeni bir alternatif olarak kütüphane hesabıyla kullanılan bir uzaktan erişim hizmeti de vardır. <!-- BELİRSİZ: hizmetin adı altyazıda "VETIS/Vetus" olarak geçiyor, karelerde görünmüyor. -->
- Makale, bildiri ve dergi yayını
  - Dergide yayımlanan yazıya makale, konferansta sunulana bildiri denir. Konferans bildirileri genellikle "proceedings" denen bir kitapta toplanır.
  - Dergiler yılda belirli sayıda (2, 4, 8 gibi) sayı çıkarır; arada özel sayılar (special issue) olabilir.
- İndeksler
  - Bir konuda yüzlerce dergi olabilir; her birinin her sayısını tek tek taramak makul değildir. İndeksler bu sorunu çözer.
  - Mantık veritabanındaki indeksle aynıdır: üçüncü taraf bir yapı dergilerle anlaşır, kullanıcı aramayı tek bir yerden yapar, indeks aramayı bütün dergilerin bulunduğu veritabanında çalıştırır.
  - Bir dergi bir veritabanında indekslendiğinde o veritabanının bütün kullanıcılarına açılır. Bazı veritabanları yalnız başlıkları, bazıları tam metni, bazıları yalnız özet ve/veya kaynakçayı indeksler. Dergi, istediği indekse resmî olarak başvurmalıdır (ekrandan, 00:20:00).
  - Alana göre farklı indeksler vardır: medikal alanda Excerpta Medica (EMBASE) ve PubMed; bilgisayar mühendisliğinde daha çok Scopus, SCI ve SCI-Expanded (SCIE).
  - SCIE, Thomson Reuters ürünüdür, bilim ve teknik alanlardaki dergileri kapsar ve veri analizi seçenekleri sunar. Scopus, Elsevier tarafından yönetilir; bilim, teknoloji, tıp, sosyal bilimler ve sanat-beşerî bilimler dergilerini indeksler, araştırma analizi ve takip araçları sunar (ekrandan, 00:25:00).
- Neden kabul görmüş indeksler: hakemlik ve etik
  - Bir indeks kurmanın önünde büyük bir engel yoktur; bu yüzden hangi indeksin seçileceği etikle ilgilidir.
  - Bir yayının bilimsel sayılması için şartlardan biri hakem değerlendirmesinden (peer review, kör ya da çift kör) geçmesidir. Hakem, konusunda en az yazar düzeyinde yetkin biri olmalıdır.
  - Saygın dergilerde yayın süreci yaklaşık bir yıl sürer; hakem yorumları, düzeltmeler ve yeniden gönderimler süreci uzatır ama yayın düzgün kontrol edilmiş olur.
  - Hakemsiz, ücret karşılığı birkaç haftada yayın yapan dergiler ve onları toplayan sahte indeksler vardır.
- İndekslerin yazar ve dergi açısından yararları (ekrandan, 00:30:00)
  - Yazar: yayınlarının kaç kez atıf aldığını görmek, h-indeksini belirlemek, önceki makalelere atıf yapan makaleleri bulmak (atıf indeksleme, belirli bir makaleden başlayarak literatürde ileriye bakmayı sağlar).
  - Dergi: geniş kitleye erişilebilir olmak, alanında güvenilir kaynak olarak itibar kazanmak, okuyucu sayısını artırmak.
- SCI ve SCIE farkı (ekrandan, 00:35:00)
  - SCI eski, SCIE sonradan kurulmuş indekstir; bu yüzden SCI'daki dergiler görece eski dergilerdir ve SCI daha prestijli sanılır.
  - Thomson Reuters'ın açıklamasına göre dergi kabul ölçütleri aynıdır; tek fark depolama ortamıdır: SCI yalnız CD/DVD'de, SCIE çevrimiçidir. SCI'daki her dergi SCIE'de de vardır, tersi geçerli değildir. Bugün iki indeks de çevrimiçidir.
- Doğru dergiyi bulma (ekrandan, 00:40:00)
  - İndekslerin araçları kullanılır: Master Journal List, IEEE Xplore dergi araması, Elsevier Journal Finder, ACM, ScienceDirect, Springer Journal Suggester (özete göre dergi önerir).
  - Konuya özgü, derin anahtar kelimeler kullanılır (yalnız "network security" değil, örneğin "SSL").
  - Her derginin amaç ve kapsamı (Aims and Scope) dikkatle okunur. Kapsamı "her şey" olan dergilerden uzak durulur.
  - Tereddüt varsa dergide benzer konuda yayın olup olmadığına bakılır.
  - Literatür taramasında bulunan yayınların yayımlandığı dergiler de potansiyel hedef dergilerdir.
- Sahte dergiler ve dolandırıcılık (ekrandan, 00:45:00)
  - Sahte dergiler, oltalama (phishing) e-postaları, gerçek indeksleri taklit eden adlar.
  - WASET örneği: farklı şehirlerde aynı ayda düzenlenen "konferansların" sayfalarında açıklama, dergi, komite ve hatta konferans fotoğrafları aynıdır.
- Açık erişim (ekrandan, 00:55:00)
  - Açık erişim, erişim ücreti gibi kısıtlamalardan ve birçok kullanım kısıtlamasından arınmış çevrimiçi araştırma çıktısıdır. Slaytta yeşil ve altın açık erişim türleri anılır.
  - İyi tarafı: yayın herkese ulaşır (iyi örnek: Directory of Open Access Journals, DOAJ).
  - Kötü tarafı: yayın başına ücret alınınca kabul sayısını artırma güdüsü doğar. Bilimsel değeri olmayan bir makale 304 açık erişimli dergiye gönderilmiş, yarısından fazlası kabul etmiştir.
- Dergi kalitesi ve etki faktörü (impact factor)
  - Eugene Garfield'ın önerdiği dergi etki faktörü her yıl açıklanır; bir dergideki yayınlara yapılan atıf sayısının yayın sayısına oranıdır.
  - Kaliteyi tam göstermez; atıf sayısı manipüle edilebilir. Slaytta 10 manipülasyon yöntemi listelenmiştir (ekrandan, 01:00:00).
  - Journal Citation Reports (Clarivate Analytics) üzerinden derginin atıf ve etki faktörü bilgileri kontrol edilebilir.
- Destekler ve burslar (giriş) (ekrandan, 01:10:00)
  - Teknopark/Teknoloji Transfer Ofisi (TTO), Bilimsel Araştırma Projeleri Koordinatörlüğü (BAP), kalkınma ajansları, TÜBİTAK destekleri ve bursları, Kalkınma Bakanlığı; ayrıca Avrupa Birliği projeleri. Ayrıntılar sonraki derse bırakılmıştır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Hakem değerlendirmesi bilimselliğin şartıdır
  - Değerlendirmeden geçmeyen yazı, herkesin kendi blogunda yazabileceği iddialardan farksızdır; bilimsellik doğrulanabilirlik ve kontrol edilebilirlikten gelir.
- Kapsamı belirsiz dergilerden uzak durun
  - "Included but not limited to" diye her konuyu kapsayan dergiler "ne iş olsa yaparız" mantığındadır.
- Her teklifi doğrulayın
  - Gelen davet e-postalarında derginin adını, nerede indekslendiğini mutlaka kontrol edin; SCI-Expanded'ı ya da dergi adlarını harf oyunlarıyla taklit edenler vardır.
- Etki faktörü kesin bir kalite ölçüsü değildir
  - Ortalama almak her yerde kullanılan bir yöntemdir ama editör ya da hakemin dergiye atıf istemesi gibi yollarla kolayca bozulabilir.
- h-indeksini araştırın
  - Hoca h-indeksinin tanımını ve hesaplanışını ayrıntılı okumayı istemiştir.

## Kısa Tekrar Notları

- Makale = dergi yayını, bildiri = konferans yayını; bildiriler proceedings kitabında toplanır.
- İndeks: birçok dergiyi tek yerden aranabilir kılan üçüncü taraf veritabanı.
- Kampüs dışından kütüphane üyeliklerine ters vekil sunucuyla erişilir.
- Bilimsel yayın = hakemli yayın (kör / çift kör).
- SCI ve SCIE arasında kabul ölçütü farkı yoktur; fark tarihsel depolama ortamıdır.
- Dergi seçerken: araç önerisi + Aims and Scope + dergide benzer yayın var mı + literatürdeki yayınların dergileri.
- Sahte dergi, oltalama e-postası, WASET tipi kopya konferanslar.
- Açık erişim: herkese açık ama ücret güdüsü kalite sorununa yol açabilir; DOAJ iyi örnektir.
- Etki faktörü: atıf / yayın sayısı; manipüle edilebilir; JCR'de yayımlanır.
- h-indeksi yazar, etki faktörü dergi için kullanılan ölçülerdir.

## Detaylı Açıklamalar

- **Bilgiye erişimin değişen zorluğu.** Hoca, dijitalleşmenin erişimi kolaylaştırdığını ama yeni bir sorun doğurduğunu anlatır: kaynak sayısı arttıkça taranacak yer de artar. Tek kütüphane olan bir ülkede o kütüphaneye gidip her şeye bakılabilir; 80 kütüphane olsa her birini gezmek gerekir. İndeksler bu dağınıklığı tek bir arama noktasında toplar. Bir kullanıcı indekse üyeyse indeksin kapsadığı bütün dergilere erişebilir.
- **Kütüphane ve uzaktan erişim.** Üniversitenin dijital kütüphane üyelikleri çoğunlukla IP tabanlıdır. Kampüs ağından çıkan istek üyelik kapsamında sayılır; cep telefonunun mobil verisiyle çıkılırsa bu geçerli olmaz. Normal bir vekil sunucu içeriden dışarı çıkan trafiği filtreler; ters vekil sunucuda ise kampüs dışındaki kullanıcı kimlik bilgileriyle kampüsteki sunucuya bağlanır ve oradan dışarı çıkar, böylece yayıncı onu üniversitenin bir IP adresinden geliyor görür. Slaytta kurulum için kütüphanenin vekil sunucu ayar belgesine yönlendirme vardır (ekrandan, 00:15:00).
- **İndekslerin etik boyutu.** Herkes bir indeks kurabilir ve dergilerle anlaşabilir. Hakemsiz, ücret karşılığı hızlı yayın yapan dergiler bir araya getirilip "indeks" adı altında sunulabilir. Bu yüzden akademide ve tez mezuniyet koşullarında kabul görmüş indeksler (Scopus, SCI, SCIE) istenir. Hoca, bu indekslerin bile her zaman sorunsuz olmadığını, editör kurulunun bir grup tarafından ele geçirildiği ve grup üyelerinin kısa sürede aynı dergide çok sayıda yayın yaptığı vakalar olduğunu, böyle bir derginin bir dönem kara listeye alındığını anlatır.
- **Atıfın anlamı.** İndeksler kim kime atıf vermiş sorusunu kolayca cevaplar. On yıl önce yapılmış ve hiç atıf almamış bir yayın birçok nedenle böyle kalmış olabilir, ama ilk düşünülmesi gereken, alanda çalışanların ona ihtiyaç duymadığıdır. Her yayın yüzlerce atıf almak zorunda değildir, ama sıfır atıf dikkat çekici bir durumdur.
- **h-indeksi.** Hoca kabataslak bir tarif verir (atıf alan yayınlar sıralanır, sıralamadaki konuma karşılık gelen atıf sayısına bakılır) ve tanımın ayrıntısının okunmasını ister.
  - > **Ders sonrası not:** h-indeksinin kesin tanımı büyük olasılıkla şudur: yazarın en az $h$ atıf almış en az $h$ yayını varsa ve bu koşulu sağlayan en büyük sayı $h$ ise, h-indeksi $h$'dir.
- **SCI ve SCIE.** SCI kâğıt döneminde kurulmuştur. SCIE, teknolojiye ayak uydurmak için CD/DVD tabanlı olarak sonradan oluşturulmuştur. SCI'ya eski dergiler, SCIE'ye görece yeni dergiler üye olduğu için SCI'nın daha prestijli olduğu algısı oluşmuştur. Slayttaki Thomson Reuters mektubuna göre kabul ölçütleri aynıdır, tek fark depolama ortamıdır ve SCI'nın yer kısıtı vardır (ekrandan, 00:35:00).
- **Doğru dergi.** Araçların önerdiği dergiler bir başlangıçtır; karar araştırmacınındır. Aims and Scope okunur. Örneğin ağ güvenliğiyle ilgili bir çalışma için "Computer Network Security" gibi adı ve kapsamı uyan bir dergi muhtemelen doğru yerdir. Adı yalnız "Computer Networks" olan bir dergide tereddüt varsa, dergide SSL gibi aynı konuda yayın olup olmadığına bakılır. Ayrıca makalenin girişi ve ilgili çalışmalar bölümü için yapılan literatür taramasında bulunan yayınların dergileri de doğal adaylardır.
- **WASET örneği.** Hoca kuruluşun sitesini canlı açar. Aynı ayda onlarca şehirde konferans görünür. Farklı şehirlerdeki iki arkeoloji konferansının açıklama metinleri, eşleştikleri özel dergi sayıları, komite listeleri (aynı sırayla) ve kayıt ücretleri (500, 400, 300) aynıdır; konferans fotoğrafları bile aynıdır. Hoca toplu fotoğraftaki 23 kişiye fotoğrafçıyı ekleyip 24 kişi sayar, yarısı organizatör olsa bile 12 kişi × 500 = 6000 Euro gelir hesaplar. Uluslararası bu tür yapıları denetleyen bir kurum yoktur; asıl denetim, akademik atama ve yükseltmede hakem heyetinin yayınların nerede ve nasıl yayımlandığını değerlendirmesiyle olur.
- **Dergilerin gelir modeli ve açık erişim.** Dergiler ayakta kalmak için gelir bulmalıdır. Bazı yayıncılar, çalışma bir proje desteğiyle yapılmışsa yayın ücreti ister. Klasik model abonelik gelirine dayanır. Açık erişim modelinde yayın başına ücret alınır ve yayın herkese açılır; bu, bilginin her ülkeden erişilebilir olması açısından iyidir. Ancak ücret işin içine girince kabul edilen her yayın gelir demektir. Slayttaki deneyde ciddi içerik hataları olan bir makale 304 dergiye gönderilmiş ve yarısından fazlası kabul etmiştir (ekrandan, 00:55:00). Büyük yayıncılar dışındaki birçok açık erişim dergisi "ücreti öde, yayını çıkar" mantığıyla çalışır.
- **Etki faktörü ve manipülasyonu.** Hoca etki faktörünü, dergide bir önceki yılda yayımlanmış yayınlara o yıl yapılan atıfların yayın sayısına bölünmesi olarak anlatır.
  - > **Ders sonrası not:** Dergi etki faktörünün standart tanımı büyük olasılıkla önceki iki yılı kapsar: $Y$ yılının etki faktörü = $Y$ yılında, $Y-1$ ve $Y-2$ yıllarında yayımlanan yayınlara yapılan atıf sayısı ÷ $Y-1$ ve $Y-2$ yıllarında yayımlanan atıf yapılabilir yayın sayısı.
  - Slayttaki manipülasyon yolları (ekrandan, 01:00:00): kaynakçada editörün ya da bağlı dergilerin makalelerini eklemeyi istemek; atıflı özet yazıları ("geçen yıl dergide ne yayımlandı") yayımlamak; başyazı ve okuyucu yorumlarıyla öz atıfı şişirmek; paya atıf ekleyen ama "atıf yapılabilir" sayılmayan yazılar yayımlamak; çok atıf alan derleme makalelerinin oranını artırmak; negatif sonuçlu çalışmaları kalitesine bakmadan reddetmek; doğrulayıcı çalışmaları reddetmek; büyük ve aktif gruplardan ve çok yazarlı makaleleri kabulde kayırmak; ünlü bilim insanlarının çalışmalarını kalitesine bakmadan çekmek; ağırlıkla "popüler" konularda yayın yapmak.
  - Hoca örnek olarak, uzun bir değerlendirme sürecinin sonunda editörün dergideki önceki yayınlara atıf istemesini, editörün dergide geçen yılın bütün yayınlarına atıf veren bir yazı yayımlamasını, hakem sürecini atlayıp çok atıf alan tanınmış araştırmacıları davet etmesini ve kapsamı genişletip popüler konulara yönelmesini anlatır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
