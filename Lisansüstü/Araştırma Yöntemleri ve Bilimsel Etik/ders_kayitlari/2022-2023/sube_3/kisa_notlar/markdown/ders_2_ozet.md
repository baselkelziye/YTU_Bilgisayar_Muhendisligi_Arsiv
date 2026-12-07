# Ders 2 Çalışma Özeti

## Genel Konular

- Bilgiye erişim ve kütüphane
  - Bilgiye erişimin kronolojik olarak ilk noktası kütüphanedir. Kütüphane sayısı arttıkça her birine tek tek gitmek ve hepsini taramak zorlaşır; bu sorunu kolaylaştırmak için indeks yapıları ortaya çıkmıştır.
  - Günümüzde kütüphaneler dijitalleşmiştir. Üniversite kütüphanesi hem basılı kitap ve tez arşivi hem de dijital yayın abonelikleri sunar.
  - Slayttaki veriye göre üniversite kütüphanesinde 2015 yılında 130.301 kitap ve toplam 9754 tez (1.508 doktora, 8.082 yüksek lisans) bulunuyordu; çevrimiçi olmayan bir tez kütüphaneden istenebilir (ekrandan, 00:20:00).
  - Ulusal tez merkezi devreye alındıktan sonra tezler sisteme eklenmeye başlanmış, ancak önceki tezlerin tamamı eklenmemiştir. Bu eski tezlerin basılı hâlleri kütüphanede bulunabilir.
- Dijital abonelikler ve kampüs dışından erişim
  - Üniversite IEEE, ACM, Springer, ScienceDirect gibi kaynaklara abonedir. Bu abonelikler genellikle konuma (üniversitenin IP adresine) bağlıdır.
  - Kampüs dışından erişim için iki yol vardır: ters vekil sunucu (reverse proxy) ve kütüphanenin birleşik arama hizmeti (altyazıda "VETIS" olarak geçiyor). <!-- BELİRSİZ: hizmetin adı altyazıda "wetis/VETIS" olarak geçiyor; kesin adı karelerden doğrulanamadı. -->
  - Normal vekil sunucu iç ağdan dışarı giden istekleri filtreler. Ters vekil sunucuda dışarıdan gelen istek kullanıcı adı ve şifreyle doğrulanır, üniversitenin iç ağı üzerinden yeniden dışarı çıkar; böylece kullanıcı dünyanın neresinde olursa olsun üniversitenin içindeymiş gibi görünür.
  - Birleşik arama hizmetinde kütüphane kullanıcı hesabıyla giriş yapılır; yapılan bir anahtar kelime araması üniversitenin abone olduğu bütün yayınlarda yürütülür ve sonuçların özetleri listelenir.
- İndeksler
  - Bir alandaki dergi ve makale sayısı çok büyüktür. Hocanın kaba hesabına göre bir dergide yılda 200 makale ve konuyla ilgili yalnız 30 kaliteli dergi varsa bir yılda 6000 yayın eder; tek tek taramak mümkün değildir.
  - İndeks, dergileri ve makaleleri bir veri tabanında toplayan üçüncü taraf bir yapıdır. Abonelere yeni sayıları bildirir ve indeks üzerinden doğrudan arama yapılmasını sağlar.
  - Slayta göre bir dergi bir veri tabanında indekslendiği anda o veri tabanının bütün kullanıcılarına ulaşır; bazı veri tabanları yalnız başlıkları, bazıları tam metni, bazıları yalnız özet ve kaynakçayı indeksler. İndekse girmek için resmî başvuru gerekir (ekrandan, 00:25:00).
  - Biyomedikal alana yönelik indeksler (Ovid, BIOSIS gibi) de vardır. Bilgisayar mühendisliği için öne çıkanlar SCI/SCIE ve Scopus'tur (ekrandan, 00:30:00).
- İndeks neden gerekir
  - Yazar açısından: makalelerin kaç kez atıf aldığını görmek, h-indeksi belirlemek, bir makaleye atıf yapan sonraki makaleleri bulmak (atıf indeksleme, literatürde ileriye doğru bakmanın bir yoludur) (ekrandan, 00:35:00).
  - Dergi açısından: indekslenmek derginin geniş kitleye ulaşmasını, güvenilir kaynak olarak itibar kazanmasını ve okuyucu sayısının artmasını sağlar.
- Hakem değerlendirmesi (peer review)
  - Bilimsel yayının ortak tanımlarından biri, konusunda uzman başkaları tarafından değerlendirilmiş olmasıdır. Aksi hâlde yazı bir blog yazısından farksızdır.
  - Süreç: editör, gerekirse baş editör ve yardımcı editör, hakem seçimi, hakem değerlendirmesi, yazara geri dönüş, düzeltme ve tekrar gönderim.
- Doğru dergiyi bulmak
  - İndekslerin ve yayıncıların sunduğu araçlar kullanılabilir: IEEE'nin dergi arama aracı, Clarivate'in Master Journal List'i, Elsevier Journal Finder, Springer Journal Suggester.
  - Derginin amaç ve kapsamı (Aims and Scope) mutlaka okunmalıdır; son kararı editör verir (ekrandan, 00:45:00).
  - Derginin eski sayılarındaki benzer konulu yayınlara bakılmalıdır. Literatür taramasında bulunan yayınların yayımlandığı dergiler de doğal bir aday listesidir.
- Sahte dergi ve konferanslara dikkat
  - Slayttaki uyarılar: sahte dergiler ve oltalama e-postaları (ekrandan, 00:50:00).
  - Basılı çalışan gerçek bir dergi adına sahte web sitesi kurup ücret toplayan dolandırıcılar vardır.
  - WASET örneği: aynı tarihte farklı şehirlerde aynı metinle duyurulan, yalnız şehir fotoğrafı değişen, hakem süreci olmayan ve yüksek kayıt ücreti alan konferanslar.
- Açık erişim (Open Access)
  - Erişim ücreti ve birçok kullanım kısıtı olmayan çevrimiçi araştırma çıktısıdır; yeşil ve altın açık erişim türleri vardır (ekrandan, 00:55:00).
  - Klasik modelde yayın maliyeti abonelerden karşılanır ve erişim abonelerle sınırlıdır. Açık erişimde maliyeti yayın yapmak isteyen yazar öder; bu da "ne kadar çok kabul o kadar çok para" çarpıklığına yol açabilir.
  - İyi örnek: Directory of Open Access Journals (DOAJ). Kötü örnek: ciddi içerik hataları olan bir makale 304 dergiye gönderilmiş ve yarısından fazlası kabul etmiştir (Science dergisinin sahte makale deneyi).
- Dergi kalitesinin ölçülmesi: etki faktörü (impact factor)
  - Eugene Garfield (Thomson ISI) tarafından ortaya atılmıştır; bir dergideki "ortalama makalenin" belli bir yılda ya da dönemde ne sıklıkla atıf aldığını ölçer (ekrandan, 01:00:00).
  - Journal Citation Reports her yıl Clarivate tarafından yayımlanır.
  - Etki faktörü manipüle edilebilir; Falagas ve Alexiou on yol saymıştır (ekrandan, 01:05:00).
- Destekler ve burslar (bir sonraki konuya giriş)
  - Teknopark / Teknoloji Transfer Ofisi (TTO), Bilimsel Araştırma Projeleri Koordinatörlüğü (BAP), kalkınma ajansları, TÜBİTAK destek ve bursları, Kalkınma Bakanlığı (ekrandan, 01:15:00).
  - TÜBİTAK 1512 Bireysel Genç Girişim (BiGG) programının mevzuatının okunması önerildi.

## Hocanın Özellikle Vurguladığı Kısımlar

- Yayının kalitesi kadar nerede yayımlandığı da önemlidir
  - Literatürde yaptığını söylediği ile gerçekte yaptığı tutmayan yayınlarla karşılaşılır. Bundan korunmak için yayının kalitesine ve yayımlandığı yerin kalitesine bakılmalıdır; bunu belirleyen başlıca şey bulunduğu indekstir.
  - Akademik atama ve yükseltmelerde SCI/SCIE gibi indeks şartları ve Q1-Q4 sınıfları kullanılır.
- SCI ile SCIE arasında gerçek bir kalite farkı yoktur
  - Hoca, indeksin sahibi kuruluşun 2010 yılındaki açıklamasına dayanarak SCI'nin ilk çıkan, SCIE'nin elektronik yayınlarla açılan indeks olduğunu; SCI'deki dergiler daha eski olduğu için daha prestijli görünse de girmenin anlamca farkı olmadığını söyledi.
- Bilim ne içindir: atıf
  - Yayın yapmak tek başına amaç değildir. Bir işin kayda değerliğinin makul ölçüsü ondan yararlanan kişi sayısıdır; bu da atıflarla ölçülür. Otuz yıl hiç atıf almamış bir yayın anlamlı değildir.
- Dergi öneren araçlar yalnız başlangıç noktasıdır
  - Araç bir dergi önerdi diye oraya göndermek zorunlu değildir; önerilen derginin kapsamı mutlaka kontrol edilmelidir. Kapsam dışı gönderim, saniyeler içinde ya da aylar sonra "kapsamımız dışında" cevabıyla döner.
- Para işin içine girince "mertlik bozulur"
  - Hızlı yayın sözü veren, hakeme göndermeden ücret karşılığı kabul eden dergi ve konferanslar akademik yükselme baskısıyla beslenir. İşin içinde ne kadar az emek ve ne kadar hızlı sonuç vaadi varsa o kadar şüphelenmek gerekir.

## Kısa Tekrar Notları

- Kütüphane: basılı kitap, tez arşivi, dijital abonelikler; abonelikler genellikle IP/konum tabanlıdır.
- Kampüs dışı erişim: ters vekil sunucu ya da kütüphanenin birleşik arama hizmeti.
- Ters vekil sunucu: dış istek kimlik doğrulamasıyla üniversite ağından geçip dışarı çıkar; kullanıcı üniversite içindeymiş gibi görünür.
- İndeks: dergileri ve makaleleri tek veri tabanında toplar, aramayı ve atıf takibini kolaylaştırır.
- Bilgisayar mühendisliği için ana indeksler: SCI/SCIE (Thomson Reuters, bugün Clarivate) ve Scopus (Elsevier).
- h-indeks: yayınlar atıf sayısına göre büyükten küçüğe sıralanır, sıra numarası atıf sayısıyla karşılaştırılır; büyük değer daha iyi akademik performans gösterir (ayrıntısı derste okumaya bırakıldı).
- Hakem değerlendirmesi bilimsel yayının ayırt edici şartıdır.
- Dergi seçimi: araçlar, Aims and Scope, eski sayılar, literatür taramasındaki dergiler.
- Sahte dergi/konferans, oltalama e-postası, WASET örneği.
- Açık erişim: yazar öder; DOAJ iyi örnek; sahte makaleyi 304 dergiden yarısından fazlası kabul etti.
- Etki faktörü: $\text{IF}_{1992} = B/C$; beş yıllık IF: $A/B$ (1987-91 makaleleri).
- Etki faktörü on farklı yolla manipüle edilebilir.

## Detaylı Açıklamalar

### Kütüphaneden indekse

Bilgiye erişim tarihsel olarak kütüphaneyle başlar. Bir kütüphane olduğunda herkes oraya gitmek zorundadır; seksen kütüphane olduğunda ise seksen ayrı yere gitmek gerekir. İki durum da araştırmacı için sorundur. İndeksler bu sorunu çözmek için kurulmuştur. Bugün kütüphaneler hem fiziksel hem dijitaldir: üniversite kütüphanesi basılı kitapların ve tezlerin yanında birçok dijital kaynağa abonelik sunar. Üniversitede onlarca fakülte ve bölüm olduğu için abonelikler yalnız bilgisayar mühendisliğini değil kimyadan mimarlığa her alanı kapsar.

### Kampüs dışından erişim

Abonelikler üniversitenin IP adresine bağlı olduğu için kampüs dışındaki bir kullanıcı doğrudan erişemez. Ters vekil sunucuda kullanıcı dışarıdan sunucuya bağlanır, kullanıcı adı ve şifresiyle kimliğini doğrular; istek üniversitenin iç ağı üzerinden yayıncıya gider. Yayıncı isteği üniversiteden geliyor gibi görür. Hoca bunu, kötü amaçlı olmayan bir "aldatma" olarak niteledi. İkinci yolda kütüphane hesabıyla giriş yapılır ve tek bir arama kutusundan üniversitenin abone olduğu bütün kaynaklarda arama yapılır.

### İndeksin işlevi

Bir dergi yılda 4 ile 12 arasında sayı çıkarır, her sayıda en az 10-20 makale bulunur. Bir alanda onlarca, hatta yüzlerce dergi vardır. Bu yüzden indeks, makaleleri ve sayıları sürekli güncellenen bir veri tabanında tutar; aboneler yüzlerce dergiye tek tek bakmak yerine indeks üzerinde arama yapar. İndeks yazara atıf takibi ve h-indeks hesabı sağlar; literatür taramasında bir makaleden başlayıp ona atıf yapan sonraki çalışmalara ilerlemeyi kolaylaştırır. Dergiye ise görünürlük, itibar ve daha fazla gönderim kazandırır.

Herkes dergi ya da indeks kurabilir; bu yüzden "bilinen ve düzgün" indeksler önemlidir. SCI/SCIE gibi indeksler dergilerden düzenli yayın, makul sayıda makale ve gerçek hakem değerlendirmesi bekler. Bir derginin yalnız Google'da görünmesi bir şey ifade etmez.

### h-indeks

Hoca h-indeksi kaba hatlarıyla anlattı ve ayrıntısını okumayı ödev olarak bıraktı: yazarın bütün yayınları aldığı atıf sayısına göre büyükten küçüğe sıralanır; sıra numarası ile atıf sayısının karşılaştırıldığı noktaya bakılır ve indeks bir sayı olarak (örneğin 5 ya da 35) ifade edilir. Ne kadar büyükse o kadar iyidir.

### Doğru dergiyi bulmak ve tuzaklar

Dergi araması genellikle hazır bir çalışmanın nereye gönderileceğine karar vermek için yapılır. Araçlar (IEEE, Master Journal List, Elsevier Journal Finder, Springer Journal Suggester) özet ya da anahtar kelimelerle aday önerir. Ardından derginin Aims and Scope bölümü okunur, eski sayılarında benzer başlıklar aranır. Dikkat edilmesi gereken son nokta dolandırıcılıktır: gerçek bir basılı dergi adına sahte site açıp ücret alanlar, aynı metni farklı şehirler için kopyalayan ve hakem süreci olmayan konferanslar (WASET örneği) bulunur.

### Açık erişim ve etki faktörü

Bir derginin değerlendirme, dil düzenlemesi, basım ve dağıtım maliyeti ya abonelerden ya da yazardan karşılanır. Açık erişim yayını herkese açar ama yazarın ödeme yaptığı modelde dergiye "çok kabul, çok gelir" teşviki doğar. Sayfa sınırını aşan makaleler için ek sayfa ücreti alınabilir.

Etki faktörü bir derginin ortalama makalesinin atıf sıklığıdır. 1992 etki faktörü, 1992'de 1990-91 makalelerine yapılan atıfların ($B$) 1990-91'de yayımlanan makale sayısına ($C$) bölümüdür: $D = B/C$. Beş yıllık etki faktöründe 1992'deki atıflar 1987-91 makalelerine bakılarak hesaplanır: $C = A/B$ (ekrandan, 01:00:00). Hoca bu ölçütün kusursuz olmadığını, editörün yazardan dergideki makalelere atıf eklemesini istemesi, geçen yılın makalelerini özetleyip hepsine atıf veren yazılar yayımlamak, ünlü bir araştırmacıyı özel sayıya davet etmek gibi yollarla şişirilebildiğini anlattı. Bu davranışlar fark edildiğinde dergi indeksten çıkarılabilir ve akademik çevrede adı çıkar.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
