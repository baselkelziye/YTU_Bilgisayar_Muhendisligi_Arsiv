# Ders 1 Genişletilmiş Notu: Kullanım Senaryosu Şeması, Sınıfların Belirlenmesi ve Alan Modeli, Tasarıma Giriş: Bağlaşım ve Uyum

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Satış İşlemi Kullanım Öyküsünün Hatırlanması
- 2. Kullanım Öyküsünden Kullanım Senaryosu Şemasına
- 3. Ödeme Varyasyonları, Fiş ve Makbuz Basma
- 4. Kullanım Senaryoları Arasında Kalıtım
- 5. Kullanım Senaryosu Şeması Bir Akış Şeması Değildir
- 6. Sınıfların Belirlenmesi: Yöntem
- 7. Market Kasası Örneğinde Aday Sınıfların Çıkarılması
- 8. Aday Sınıfların Değerlendirilmesi
- 9. Alan Modelinin (Sınıf Şemasının) Kurulması
- 10. Adet Nereye Konmalı? Satış Kalemi ve Primitive Obsession
- 11. Ders Notundaki Alan Modeliyle Karşılaştırma
- 12. Nesneye Yönelik Tasarıma Giriş
- 13. Bağlaşım ve Bağlaşımın Ölçülmesi
- 14. Uyum ve Katmanlı Mimari
- 15. Tasarım Kalıpları
- Örnek Sorular
- Dersin Toparlaması

## 1. Satış İşlemi Kullanım Öyküsünün Hatırlanması

Ders, önceki haftalarda metin olarak yazılan market kasası (satış noktası) kullanım öyküsünün şemaya dökülmesiyle başladı. Hoca bir yanda ders notu PDF'ini, öbür yanda Violet UML aracını açarak çalıştı. Kullanım öyküsünün başlığı ve üst bilgileri ekranda şöyleydi (ekrandan, 00:15:00):

- **Kullanım öyküsü:** Satış İşlemi
- **Birincil aktör:** Kasiyer
- **İlgililer ve ilgi alanları:**
  - Kasiyer: Doğru ve hızlı giriş ister; kasa açığı maaşından kesildiğinden ödeme hataları istemez.
  - Satıcı: Satış komisyonlarının güncellenmesini ister.
  - Müşteri: En az çaba ile hızlı hizmet ister. Ürün iadesinde kullanmak üzere fiş ister.
- **Ön koşullar:** Kasiyerin kimliği doğrulanır.
- **Son koşullar:** Ödeme tahsil edilir. Satış kaydedilir. Fiş yazılır.

Slaytta ayrıca iki hatırlatma vardı: kullanım öyküsünde yer alacak her şey verilen ilgi alanlarına giren şeyler olmalıdır; aktör ise sistem ile etkileşimde bulunan varlıktır ve bir insan ya da bir yazılım veya donanım olabilir (ekrandan, 00:15:00).

Ana öykünün adımları da ekrandaydı (ekrandan, 01:10:00):

1. Müşteri kasaya alacağı ürünlerle gelir.
2. Kasiyer yeni bir satış işlemi başlatır.
3. Kasiyer ürünün barkodunu girer.
4. Sistem bir satış kalemi maddesi oluşturur. Bu maddede ürün tanımı, fiyatı ve toplam bedel (aynı maldan birden fazla alınmış olabilir) yer alır.
5. Kasiyer 3. ve 4. adımları müşterinin alacağı tüm ürünler için tekrarlar.
6. Sistem toplam bedeli KDV ile birlikte hesaplar.
7. Kasiyer müşteriye toplamı bildirir ve ödeme ister.
8. Müşteri ödemeyi yapar ve sistem ödemeyi tahsil eder.
9. Sistem tamamlanan işlemin kaydını tutmayı tamamlar ve harici envanter ile mali sistemlere gerekli bilgileri gönderir.
10. Sistem fiş verir.
11. Müşteri ürünlerle birlikte ayrılır.

> **Ders sonrası not:** Karedeki slaytta 4. adım "satış kanalı maddesi" diye yazılmış görünüyor; hoca derste bunun "satış kalemi" olması gerektiğini ve sınıf belirlerken bu terimi kaçırmamak gerektiğini vurguladı. Yukarıda doğru terim kullanıldı.

## 2. Kullanım Öyküsünden Kullanım Senaryosu Şemasına

### 2.1 Birincil aktör ve ana senaryo

Şemaya önce birincil aktör (kasiyer) ve ana kullanım senaryosu (satış) konur. Aktör ile kullanım senaryosu arasındaki etkileşim (*interaction*) düz bir çizgiyle çizilir; bu çizgide ok yoktur.

Şemada yalnız her kullanım senaryosunun birincil aktörü gösterilir. İlgililer ve ilgi alanlarında geçen satıcı ve müşteri gibi aktörleri de çizmek şemayı gereksiz yere karmaşıklaştırır. Ancak satıcının ya da müşterinin birincil aktör olduğu başka bir kullanım senaryosu varsa, o senaryo çizilirken o aktör de şemaya eklenir ve kendi senaryosuyla ilişkilendirilir.

### 2.2 Ön koşullar, son koşullar ve fiş basma

Hoca önceki dersten şunu hatırlattı: ön koşullar `«include»` ilişkisiyle ana senaryoya bağlanır. Son koşullara da bakılır. Ödeme tahsilatı zaten senaryo olarak eklenecekti. Satışın kaydedilmesi ise bir veritabanı güncellemesi ya da nesne oluşturma işidir; bunu ayrı bir kullanım senaryosu olarak göstermeye gerek yoktur.

Fiş yazılması ise ayrı düşünülmeye değer, çünkü ödeme türüne göre fişin biçimi değişebilir. Bu yüzden "Fiş basma" senaryosu eklendi. Fişi asıl basan sistemdir, yani kasadır. Hoca kasanın tek başına bir aktör sayılamayacağını, ama bir bütün olarak bakıldığında sistemin bir aktör olarak değerlendirilebileceğini söyledi ve şemaya "Sistem" aktörünü ekledi (ekrandan, 00:25:00). Hoca, bir donanım ögesinin içinde çalışan yazılımı göstermek için ayrı bir gösterim bulunduğunu, ancak kullandığı araçta bu gösterimin olmadığını da belirtti.

### 2.3 Adacıklar hakkında ipucu

Bu aşamada şemada birbirine bağlı olmayan iki "adacık" oluştu: kasiyer–satış ve sistem–fiş basma. Hoca bunun önemli bir ipucu olduğunu söyledi. Kullanım senaryosu şemasında adacık varsa büyük ihtimalle bir şey eksik yapılıyordur ve bakmak gerekir. Ancak bütün senaryolar çizilmeden bu yüzden şüphelenmek doğru değildir; hepsi çizildikten sonra adacık kalıp kalmadığı kontrol edilir. Kullanım senaryosu şemasında adacık kalması mümkündür.

> **Hocanın vurgusu:** Sınıf şemasında ise adacık olmamalıdır. Bütün programlama bileşenleri bir şekilde birbiriyle ilişkilidir; sınıf şemasındaki bir adacık bir şeyin unutulduğu anlamına gelir.

### 2.4 Login, yeni satış başlatma, ödeme tahsili

Ön koşul olan kimlik doğrulama kısaca "Login" senaryosu olarak eklendi. Her satışın ön koşulu olduğu için her satışta mutlaka login yapılır; bu yüzden "Satış `«include»` Login" ilişkisi kuruldu. Hoca, login'in birincil aktörünün sistem olarak da düşünülebileceğini (kullanıcı bilgileri girilince sistem denetler ve izin verir) ve sisteme farklı aktörlerin de login olabileceğini söyledi. Ancak her kullanım senaryosunun mutlaka bir birincil aktörü olmalıdır; bu yüzden kasiyer ile login arasına bir çizgi kondu.

Ana öyküdeki "Kasiyer yeni bir satış işlemi başlatır" adımında kasiyerin bunu nasıl yapacağı (bir tuşa mı basacağı vb.) ayrıca yazılmalıdır. Bu ayrıntı ayrı bir kullanım senaryosunda açıklanacağı ve her satışta yapılacağı için "Yeni satış başlatma" senaryosu `«include»` ile satışa bağlandı.

Satış kalemi oluşturma ve toplam bedelin hesaplanması da başlı başına işlevler olarak düşünülebilir, ama bunlar fazla ince ayrıntıdır. Ödeme tahsili ise ayrı bir kullanım senaryosu olmaya uygundur, çünkü kredi kartıyla ödemede provizyon alma gibi işler burada yapılır. Her satış mutlaka bir ödeme tahsili içerdiği için "Satış `«include»` Ödeme tahsil" ilişkisi kuruldu. Hoca, "Ödeme tahsil" yerine yalnız "Ödeme" yazmanın şemayı daha sade tutacağını da ekledi.

Provizyon yalnız kredi kartı, banka kartı ya da yemek kartıyla yapılan ödemelerde alınır; her ödemede yoktur. Bu yüzden provizyon `«extend»` ilişkisiyle gösterildi. Ana öykünün 10. adımında "Sistem fiş verir" dendiği için fiş basmanın birincil aktörünün gerçekten sistem olduğu doğrulandı. Başarılı her satış mutlaka fiş vermeyi içerdiğinden "Satış `«include»` Fiş basma" ilişkisi kuruldu.

### 2.5 Alternatif akışlar

Alternatif akışlara da bakmak gerekir. Örneğin geçersiz barkod durumu, ayrıntılarıyla birlikte aynı kullanım senaryosu metninde yazılmıştır. Bu yüzden şemada ayrıca gösterilmesine gerek yoktur. Eğer bu durumun ayrıntıları ayrı bir yerde yazılsaydı, "Geçersiz barkod" senaryosu eklenip `«extend»` ile satışa doğru çizilecek ve metinde "ilgili kullanım senaryosuna bakınız" diye işaret edilecekti. Ürün silme alternatif akışı için de aynı durum geçerlidir.

## 3. Ödeme Varyasyonları, Fiş ve Makbuz Basma

Ödeme tahsilinin varyasyonları nakit, kredi kartı ve yemek kartıdır. Bunların hepsi ödemenin bir varyasyonu olduğu için varyasyondan ödeme tahsiline doğru `«extend»` okları çizildi.

> **Hocanın vurgusu:** Hem doğru etiketi koymak hem de okun yönünü doğru koymak gerekir ve bunların hepsi tutarlı olmalıdır. "Nakit `«extend»` Ödeme tahsil" şöyle okunur: nakit, ödemenin bir varyasyonudur.

Yemek kartıyla yapılan ödemede normal fiş basılmaz; marketin logosu bulunan, yasal farkları olan matbu bir makbuz basılır. Bunun için "Makbuz basma" senaryosu eklendi. Makbuz yalnız yemek kartıyla ödemede basıldığı için "Yemek Kartı `«include»` Makbuz basma" ilişkisi kuruldu. Öte yandan normal fiş nakit ve kredi kartında basılır, yemek kartında basılmaz. Hoca bu durumu şöyle modelledi: makbuz basma, fiş basmanın bir varyasyonudur; ödeme yemek kartıyla yapılmışsa fiş yerine makbuz basılır. Bu yüzden makbuz basmadan fiş basmaya doğru bir `«extend»` oku çizildi.

Ekrandaki son şema şöyleydi (ekrandan, 00:40:00):

| Kaynak | İlişki | Hedef |
|---|---|---|
| Kasiyer | etkileşim (düz çizgi) | Satış |
| Kasiyer | etkileşim (düz çizgi) | Login |
| Sistem | etkileşim (düz çizgi) | Fiş basma |
| Satış | `«include»` | Yeni satış başlatma |
| Satış | `«include»` | Login |
| Satış | `«include»` | Fiş basma |
| Satış | `«include»` | Ödeme tahsil |
| Nakit | `«extend»` | Ödeme tahsil |
| Kredi Kartı | `«extend»` | Ödeme tahsil |
| Yemek Kartı | `«extend»` | Ödeme tahsil |
| Provizyon | `«extend»` | Ödeme tahsil |
| Yemek Kartı | `«include»` | Makbuz basma |
| Makbuz basma | `«extend»` | Fiş basma |

Bu şema şöyle okunur: satışta fiş basılır, ama bazı durumlarda fiş yerine makbuz basılır ve yemek kartıyla yapılan ödemelerde makbuz mutlaka basılır.

> **Ek bilgi (derste anlatılmadı):** UML'de `«include»` oku temel kullanım senaryosundan, her zaman çağrılan senaryoya doğru çizilir. `«extend»` oku ise yalnız belli koşullarda devreye giren senaryodan, genişlettiği temel senaryoya doğru çizilir. Bu yüzden iki okun yönü birbirinin tersidir.

## 4. Kullanım Senaryoları Arasında Kalıtım

Önceki dersten kalan bir konu da kalıtımdı. Violet aracında kullanım senaryosu şeması bileşenleri arasında bir genelleme (*generalization*) oku da vardır. Bu, sınıf şemalarındaki kalıtım okunun aynısıdır; kullanım senaryosu şemalarında da kalıtım kullanılabilir.

Nesneye yönelik programlamada sınıf düzeyinde yapılan kalıtım neyse, kullanım senaryolarında da kalıtım odur. Türetilmiş (alt) kullanım senaryosu, üst kullanım senaryosunun bütün adımlarını varyasyonlarıyla birlikte içerir, ama başka adımlar da içerebilir ya da bazı adımları değiştirebilir.

Hoca, kullanım senaryoları arasında kalıtımın pek gerekli olmadığını düşündüğünü söyledi: böyle bir örnek bulmak için uzun süre düşünmek gerekir. Sınıflar arası kalıtımda ise örnek bulmak çok kolaydır. Örneğin kalemden tükenmez kalem, ondan da daha özel bir kalem türü türetilebilir; yapıştırıcıdan kuvvetli yapıştırıcı, iki bileşenli yapıştırıcı, deri yapıştırıcısı türetilebilir. Önceki yıldaki nesneye yönelik programlama dersinde kalıtımın doğru kullanılması gerektiği, deneyimli tasarımcıların "is-a" ilişkisinin tam oturmadığı durumlarda kalıtım yerine parça-bütün ya da sahiplik gibi ilişkileri tercih ettiği de hatırlatıldı.

Bu örnekte makbuz basma, fiş basmanın özelleşmiş hâli olarak kalıtımla da gösterilebilir. Fişte de makbuzda da alınan bütün kalemler birim fiyatı, adedi ve KDV oranıyla satır satır yazılır. Fişin başlığında mağaza, kasiyer adı ve tarih gibi bilgiler vardır; makbuzun başlığı ise firmanın logosuyla birlikte zaten matbu basılı olduğu için bu bilgiler yazılmaz. Yani bazı adımlar "override" edilmiş olur. Bu bakışla `«extend»` yerine kalıtım ilişkisi de kullanılabilir.

> **Hocanın vurgusu:** Kullanım senaryoları arasında kalıtım kurulup kurulmadığına bakılmaz. Ama en az bir `«include»` ve en az bir `«extend»` olup olmadığına ve bütün `«include»` ile `«extend»` oklarının doğru yönde olup olmadığına özellikle bakılır. Emin olamayıp dört `«include»` okunun ikisini bir yöne, ikisini öbür yöne çizmek konunun bilinmediğini gösterir.

Hoca bu örnekte varyasyon olarak `«extend»` gösterimini tercih ettiğini, ama kalıtım olarak göstermenin de bu örneğin bu kısmı için yanlış olmayacağını söyledi.

## 5. Kullanım Senaryosu Şeması Bir Akış Şeması Değildir

Hoca, fiş basmayı "Satış `«include»` Fiş basma" olarak çizdiğini, "Ödeme tahsil → Fiş basma" diye çizmediğini özellikle belirtti; zaten öyle çizilmemelidir.

> **Hocanın vurgusu:** Kullanım senaryosu şeması bir akış şeması gibi düşünülmemelidir. Önce login olunuyor, sonra satış başlıyor, sonra ödeme, sonra fiş basma diye kasiyerden login'e, login'den satışa oklar çizmek yanlıştır. Aktörden kullanım senaryosuna yalnız düz çizgi çizilir. Şemanın bileşenleri ve aradaki ilişki türleri işlerin akış sırasını anlatmaz.

## 6. Sınıfların Belirlenmesi: Yöntem

Analiz çalışmasının son aşamasında problem alanındaki tüm varlıklar, bunların nitelikleri ve aralarındaki ilişkiler belirlenir. Bunun için bir sınıf şeması (alan modeli) hazırlanır. Problem alanındaki bileşenler nesneler olarak koda aktarılacağı için önce bu nesnelerin sınıfları bulunmalıdır. Bu iş, kullanıcı gereksinimleri belgesinden yapılır; özellikle de kullanım senaryosu metinlerinden.

Slayttaki yöntem şöyleydi (ekrandan, 01:05:00):

- Kullanıcı gereksinimleri belgesinden ve kullanım senaryolarından sınıfların elde edilmesi:
  - İsimlerin taranarak aday sınıfların elde edilmesi.
  - Adaylar aşağıdaki kurallardan birini sağlamalıdır:
    - 1. Saklanan bilgi: Sistemin çalışması süresince bu varlığın durumu saklanmalıdır.
    - 2. Gereksinim duyulan hizmetler: Bu varlığın hizmetlerine ihtiyaç duyan başka varlıklar vardır.
    - 3. Gerekli varlıklar: Problemin çözümü ile ilgili bilgi üreten veya problemin çözümü için bilgi tüketen varlıklar.
  - Değinilen kurallardan birini sağlayamayan adayları, bir başka sınıfın üye alanı olarak değerlendirebiliriz.
- Örnek gereksinim belgesinden (metin ve senaryolardan) sınıfları oluştur.

Bir varlığın mutlaka bir adı olur; isimsiz varlık olmaz. Bu yüzden dil bilgisi anlamındaki isimler (*noun*) aranır. İlk başta hiç çekinmeden bütün isimler işaretlenir. Sonra her isim üç kurala göre kontrol edilir. Genelde birini sağlayan diğerini de sağlar, ama üçünü birden sağlaması gerekmez. Biri bile sağlanıyorsa aday gerçek bir varlık olarak yazılıma dahil edilir. Hiçbirini sağlamayan ya da kurallarla çok çelişen bir aday, uygun bir sınıfın üye alanı olarak düşünülebilir.

Sıfatlar genelde bir varlığın niteliğini gösterir, yani büyük olasılıkla bir sınıfın üye alanı olur. Ancak ayrıca sıfat aramaya gerek yoktur. İsimler değerlendirilirken bazıları okunur okunmaz üye alan olarak anlaşılır, bazen de önce sınıf sanılan bir aday sonradan üye alana indirilir. Hoca bunun "promote" değil "demote" etmek olduğunu söyledi.

## 7. Market Kasası Örneğinde Aday Sınıfların Çıkarılması

Hoca adayları bir metin düzenleyicide listeledi. Önce gereksinim belgesinin genel metni tarandı:

- "Program" bir isimdir, ama zaten elde edilmeye çalışılan bilgi sisteminin bütünüdür; aday değildir.
- "Kasa" bir adaydır.
- "Kasada yapılan alışveriş işlemleri": "alışveriş" bir eylemin adıdır, aday olarak yazıldı.
- Mali bilgilerin harici bütçe sistemine, mal çıkış bilgilerinin harici envanter sistemine iletilmesi kısmı, problemi odaklı tutmak için çıkarıldı; dış sistemler dahil edilmeyecek.
- Saklanan işlemler üzerinde raporlamalar ve analizler yapılabilmelidir: "rapor" bir adaydır.
- Sistem yapılan alışverişler karşılığında müşteriye fiş vermelidir: "müşteri" ve "fiş" adaydır.
- Yapılan her satış için KDV hesaplanır: "satış" ve "KDV" adaydır.
- Şirketin birden fazla şubesi vardır: "şube" adaydır. Tüm şubelerin işlemleri merkez sunucuya iletilir: "merkez sunucu" da bir isimdir, ama şu an sistem düzeyiyle değil iş mantığı düzeyiyle ilgilenildiği için alınmadı.

Ardından kullanım senaryosu metnine geçildi. Hoca aktörlerin kendilerini zaten sınıf olarak göstereceğini, istenirse bu aşamada yazılabileceğini söyledi. Genelde önce gereksinim metninden başlayıp belli bir sınıf şemasına ulaştıktan sonra senaryo metnine gittiğini, ama iki sıranın da aynı sonucu vereceğini ekledi. Senaryodan kasiyer, ürün, ödeme ve barkod adayları çıktı. Hoca barkodun "ürünün barkodu" olduğunu, yani ürün sınıfının üye alanı olacağının sezilmesi gerektiğini, ama o anda fark edilmese bile sonradan fark edileceğini söyledi. 4. adımdaki "satış kalemi" de bir isimdir ve hoca bunu modellemede kaçırmamak gerektiğini vurgulamak için listeye parantez içinde not etti. Bu maddedeki "ürün tanımı", "fiyat" ve "toplam bedel" de listeye eklendi.

İlk aday listesi şuydu (ekrandan, 01:10:00): Kasa, Alış-veriş, Rapor, Müşteri, Fiş, Satış, KDV, Şube, Kasiyer, Ürün, Ödeme, Barkod. Daha sonra ürün tanımı, fiyat, toplam bedel ve "Mal" da eklendi.

## 8. Aday Sınıfların Değerlendirilmesi

### 8.1 Kasa

Saklanan bilgi açısından: kasadan satış işlemleri yapılır, kasiyerin login olup olmadığı tutulur, kasa normalde barkod okuma modundadır ve belli bir tuşa basınca ürün silme moduna geçer. Bu durum bilgisinin saklanması gerekir. Kasa problemin çözümüyle ilgili bilgi üreten bir varlıktır (fiş ise bilgiyi tüketen taraftır). Hizmetlerine ihtiyaç duyulur ve bunun için yapılan işlemlerin her birini saklaması gerekir. Kasa üç kuralı da sağlar; sınıf olarak eklendi.

### 8.2 Alış-veriş ve satış

Alışveriş içinde hangi üründen kaç adet alındığı, fiyatlar, toplam ve ödeme bilgisi saklanmalıdır. Bu bilgilere ihtiyaç duyan başka varlıklar da vardır. İlk turda alışveriş de alındı. Satışa gelindiğinde ise ikisinin aynı şey olduğu fark edildi. Market toptancıdan da mal alır, ama yazılan sistem yalnız yazar kasa tarafını kodladığı için bu problem alanında alışveriş ile satış eş anlamlıdır. Hoca daha kısa ve anlamlı olduğu için "Satış"ı seçti, "Alış-veriş"i eş anlamlı olarak eledi.

### 8.3 Rapor

Rapor, yapılmış ve bitmiş işler üzerinden farklı gösterimler ve kırılımlar üretir; bu açıdan durumunun saklanmasına gerek yok gibidir. Öte yandan gün sonunda hangi kasadan ne kadar işlem yapıldığı, ay sonunda en çok satış yapan şube ya da kasiyer gibi sorgular, raporların farklı biçimleri (kenar boşlukları, grafikler vb.) düşünülünce saklanacak bilgi vardır. Hoca, aslında alınabileceğini ama problemi çözümüne odaklı tutmak için almadığını söyledi: "aslında olur fakat basitlik için almadım".

### 8.4 Müşteri

Müşterinin kasaya gelmesi ve ürünlerle ayrılması fiziksel olaylardır, bilgi sistemiyle ilgisi yoktur. Müşterinin adı, kimlik ve telefon bilgileri yalnız müşteri sadakat kartı uygulamalarında sorulur. Bu uygulamalarda müşteriye özel kampanya ve indirimler planlanır; hoca bunun karşılığında elde edilen verinin çok değerli olduğunu, veri madenciliği, büyük veri ve yapay zekâ konularının hız kazanmasıyla verinin değerinin sürekli arttığını söyledi. Gereksinim belgesinde böyle bir sadakat uygulaması yoktur. Bu yüzden müşteri elendi: "mevcut gereksinimlerde eklemedik ama sadakat uygulaması varsa olur".

### 8.5 Fiş

Fişe yazılacak her şey yapılan alışveriş işleminin ayrıntılarıdır. Fiş bir girdi almaz, bilgi üretmez, ancak bilgi tüketir. Kullanım senaryosu şemasında fiş, makbuz ve fatura ayrımı yapılmıştı; bu ayrıntılar dahil edilseydi fiş sınıf olarak alınabilirdi. Ama fiş, üç kuralı sağlayan nesnelerin bilgilerinden üretilen, kendine özgü bir biçimi olmayan bir çıktıdır (adı yaz, bir satır ekle, metne ekle). Bu yüzden elendi: "mevcut gereksinimlerde eklemedik ama fiş/fatura ayrımı varsa olur".

### 8.6 KDV

Hangi ürünün KDV'sinin ne olduğu saklanmalıdır. Ama konuşurken bile "ürünün KDV'si" denir; yani KDV başlı başına bir varlık değil, ürünün üye alanıdır.

### 8.7 Şube

Zincir marketlerde (hatta tek marketlerde bile) fişin başında firma unvanı, merkez adresi ve işlemin yapıldığı şubenin adı ile adresi yazar. Bu yüzden şube bilgilerinin saklanması gerekir ve bu varlığın hizmetlerine ihtiyaç duyan başka varlıklar vardır. Ayrıca hangi barkoda hangi ürünün karşılık geldiğini belirleme, yani ürün kataloğunu tutma sorumluluğunun en uygun yeri de şube olacaktır. Hoca, bu aşamada şubenin üç kuraldan ikisini kesin sağladığını, tasarıma gelindiğinde üçünü de sağlayacağını söyledi. Bir sınıf analizde gözden kaçarsa tasarımda fark edilip geri dönülerek eklenir; bunun maliyeti, kodlamaya geçilmediği için çok büyük olmaz.

### 8.8 Kasiyer

Fişin üstüne kasiyerin adı yazılacaksa saklanması gerekir. Ayrıca ön koşulda kasiyerin login olması istenir; kasiyerin kullanıcı hesabı bilgileri ve login olup olmadığı durumu saklanmalıdır. Kasiyer daha çok fiziksel bir aktördür ve yaptığı işlerin çoğunun kod karşılığı yoktur. Ama login aşamasında kasanın, kendisinde login olmuş bir kasiyer olup olmadığını denetlemesi gerekir; teknik olarak belli süre geçerli bir oturum anahtarı (token) gibi bir yapı düşünülebilir. Kasiyer en az iki kuralı sağladığı için sınıf olarak alındı.

> **Ders sonrası not:** Hoca, ders notundaki çözümde login kısmı devreye alınmadığı için kasiyerin yer almadığını, derste login de modellendiği için kasiyerin eklendiğini belirtti.

### 8.9 Ürün ve mal

Ürünün adı, barkodu, birim fiyatı ve KDV oranı saklanmalıdır. Fiş yazılırken ya da satış kalemi oluşturulurken ürünün bu bilgilerine ihtiyaç duyulur; ürüne "KDV oranın ne?" diye sorulur. Hoca, gereksinimlerde olmasa da bazı ürünlerin küçüklere satışının yasak olduğunu ve böyle bir ürün okutulduğunda uyarı çıkması gerekebileceğini de örnek verdi. Ürün kuralları sağlar ve sınıf olarak alındı. Metinde atlanan "mal" ismi de bulundu; o da ürün ile eş anlamlı olduğu için elendi.

### 8.10 Ödeme, barkod ve toplam bedel

Ödeme, toplam hesaplandıktan sonra istenir; provizyon gibi işler kodlanacağı için hizmetlerine ihtiyaç vardır. Ödeme sınıf olarak alındı.

Barkod bilgisinin saklanması gerekir, ama başlı başına bir varlık değildir; basitçe ürünün `String` türünde bir üye alanıdır. Ürün tanımı ve fiyat da ürünün üye alanlarıdır.

Toplam bedel hesaplanan bir değerdir. Hesaplandıktan sonra saklanması gerekir, ama ayrıca bir hizmetine ihtiyaç duyulmaz; bilgi üretmez ya da tüketmez, kendisi bir bilgi parçasıdır. Bu yüzden üye alandır. Hoca bunun satış sınıfına mı ödeme sınıfına mı konacağının tartışılabileceğini söyledi ve son kararın ödemenin üye alanı olmak olacağını belirtti.

### 8.11 Son liste

Derste ulaşılan son değerlendirme (ekrandan, 02:05:00):

| Aday | Karar | Not |
|---|---|---|
| Kasa | + | |
| Alış-veriş | − | Satış ile eş anlamlı |
| Rapor | − | Aslında olur, fakat basitlik için alınmadı |
| Müşteri | − | Mevcut gereksinimlerde eklenmedi, ama sadakat uygulaması varsa olur |
| Fiş | − | Mevcut gereksinimlerde eklenmedi, ama fiş/fatura ayrımı varsa olur |
| Satış | + | |
| KDV | − | Ürünün üye alanı |
| Şube | + | |
| Kasiyer | + | |
| Ürün | + | |
| Ödeme | + | |
| Barkod | − | Ürünün üye alanı |
| Ürün tanımı | − | Ürünün üye alanı |
| Fiyat | − | Ürünün üye alanı |
| Toplam bedel | − | Ödemenin üye alanı (karede soru işaretiyle) |
| Mal | − | Ürün ile eş anlamlı |

Hoca, bu aşamada sınıf sorumluluk kartları (CRC kartları) da oluşturulabileceğini, ama yalnız kartlarla kalmayıp sınıf şemasının da çizilmesini önerdiğini söyledi. Sorumlulukların doğru yere dağıtılması, bir işin nasıl yapılacağıyla ilgili olduğu için daha çok tasarım konusudur. Sınıflar arasındaki ilişki türleri sahiplik, kullanma ve kalıtımdır.

## 9. Alan Modelinin (Sınıf Şemasının) Kurulması

### 9.1 Kasa ve satış

Şemaya kasadan başlandı. Hoca, bir sınıfın mutlaka bir üye alanı olması gerektiğini, üye alanı olmayan, yalnız metotlardan oluşan bir sınıfın mantıksız olduğunu hatırlattı. Kasa için o anda bir üye alan akla gelmese de diğer sınıflarla kurulacak her ilişki bir üye alan olarak kendini gösterecektir.

Kasa satışları saklar. Gün sonunda kasa raporu alınır ve bütün satış işlemini kasa koordine eder; bu yüzden satışların çalışma zamanında da saklanması gerekir. Bir kasa sıfır ya da daha fazla satış saklar (o gün hiç satış yapılmamış olabilir). Bu yüzden ilişki Kasa 1 → * Satış oldu. Fişte satışın tarih ve saat bilgisi bulunduğu için Satış'a `tarih: Date` üye alanı eklendi.

### 9.2 Şube ve kasa

Fiş yazılırken şubeyle ilgili bilgiler eklenecek ve bu işi kasa yapacaktır. Bir kasa belli bir şubenin demirbaşıdır. Kasanın başka şubeye taşınması, bakıma girmesi ya da arıza nedeniyle kapatılması gibi durumların ayrıntılı prosedürleri olabilir. Hoca, bu kuralların olacağını düşünerek bu ilişkiyi basit bir ilişki değil, parça-bütün ilişkisi olarak çizdi. Bir şubede iş yapılabilmesi için en az bir kasa olmalıdır; bu yüzden kasa tarafındaki nicelik 1..* oldu. Elmas tarafı, aksi belirtilmedikçe zaten 1 demektir. Hoca bu ilişkinin çift yönlü olduğunu ve elmasın bir ok ucu olarak da düşünülmesi gerektiğini belirtti.

### 9.3 Kasiyer

Bir kasiyer bir kasaya oturum açmışsa o kasanın o anki kullanıcısıdır. Bir kasada 0 ya da 1 kasiyer bulunur: login olunmamışsa değer boştur (`null`), olunmuşsa boş değildir. Bu yüzden Kasa 1 → 0..1 Kasiyer ilişkisi kuruldu.

Kasiyerin satışla ilişkilendirilmesi de tartışıldı. "Bu satışı hangi kasiyer yaptı" sorusu için Satış'tan Kasiyer'e bir ilişki iyi olur. Fiş basma anlık bir iş olduğundan o anda kasiyer bilgisi kasada da vardır; ama sonradan geriye dönüp sorgulamak için satıştan kasiyere ilişki gerekir. Bir satış mutlaka bir kasiyer tarafından yapılır. Kasiyer nesnesinden "şu tarihte hangi satışları yaptın" diye sorgulamak gerekseydi ilişki çift yönlü yapılabilirdi; o zaman kasiyerden satışa doğru da 1 → * bir ilişki olurdu.

Hoca bunun gereksiz olduğuna karar verdi, çünkü kasa zaten yapılan satışları tutar. Bir kasiyerin o gün ne kadar satış yaptığını bulmak için kasadaki satışlar tek tek taranır. Her satışı kimin yaptığına bakılır (örneğin "bu satışı Kasiyer X yapmış, onun hanesine yaz; şunu Kasiyer Y yapmış, onun hanesine yaz") ve sonra en büyük değer bulunur. Belirli bir kasiyerin satışlarını merak eden bir yönetici için de aynı tarama yapılır. Bu yol biraz daha verimsizdir, ama bu sorgu sık yapılmayacağı için kabul edilebilir.

> **Hocanın vurgusu:** Önceki yılın dersinden hatırlayın: ilişki çift yönlü oldukça tutarlılık kontrolünün sağlanması için daha fazla çalışmak gerekir. Temel ihtiyaçlar tek yönlü ilişkiyle karşılanabiliyorsa tek yönlü ilişki kullanılır.

Hoca ayrıca, ileride yanlış bir karar verildiği fark edilirse geri dönülüp yeniden karar verileceğini; önemli olanın artıları ve eksileri tartışıp gerekçeli karar vermek olduğunu söyledi.

### 9.4 Ürün ve şube

Ürünün üye alanları eklendi: `tanım, barkod: String` ve `fiyat, KDV: double`. Barkod `String` tutulur, çünkü barkodlarda bazen harf geçebilir ve bazı barkodlar çok haneli olduğu için sayısal türe sığmaz. Barkod üzerinde sağlama (*checksum*) hesabı gibi işler kodlanacak olsaydı ayrı bir Barkod sınıfı düşünülebilirdi; burada buna gerek yoktur.

Ürün kataloğunu tutma işi şubeye verildi. Bir ürün aynı zincirin birçok şubesinde satılabilir. Ürünün hangi şubelerde satıldığını bilmesine gerek yoktur; böyle bir sorgu gerekirse şubeler üzerinden bakılır. Ürün tarafına elmas konsaydı "bir ürün yalnız bir şubede satılır" anlamı çıkardı, bu da doğru değildir. Bu yüzden Şube 1 → * Ürün tek yönlü ilişkisi kuruldu (ekrandan, 02:00:00).

## 10. Adet Nereye Konmalı? Satış Kalemi ve Primitive Obsession

### 10.1 Adeti ürüne koymak

Bir satışta en az bir ürün satılmış olmalıdır; bu yüzden ilk çizimde Satış 1 → 1..* Ürün ilişkisi kuruldu. Ardından kullanım senaryosunda özellikle vurgulanan "aynı maldan birden fazla alınmış olabilir" bilgisinin (adet) nereye konacağı tartışıldı.

Adeti ürüne koymak ilk başta mantıklı görünür. Hoca şu senaryoyu verdi: bir müşteri aynı sudan iki koli, yani 24 şişe alır. Sonra başka bir müşteri bir şişe alır. Ardından iki kişi gelip iki şişe alır. Adet ürün sınıfında tutulursa ürün nesnesine önce 24 yazılır, sonra 24 silinip 1 yazılır, sonra 2 yazılır. Satışlar aynı ürün nesnesiyle ilişkili olduğu için geriye dönük toplam yapıldığında kasadaki ilk satış da sanki son yazılan adet kadar satılmış gibi görünür. Bu tutarsızlıktır; adet ürüne konmamalıdır.

### 10.2 Paralel diziler

Adeti satışa koymak da tek başına yetmez, çünkü bir satış birden fazla ürünle ilişkilidir ve tek bir adet alanı konamaz. Akla gelen bir çözüm, satışta iki dizi tutmaktır (ekrandan, 01:55:00):

```text
Satış
- tarih : Date
- ürünler [] : Ürün
- adetler [] : int
```

`ürünler` dizisinin sıfırıncı gözündeki ürün, `adetler` dizisinin sıfırıncı gözündeki sayı kadar satılmıştır; yani aynı indis eşleşir. Hoca, yıldızlı ilişkileri dizilerde tutmanın verimsiz olduğunu, bağlı liste (*linked list*) ya da eşleme tablosu (*hash map*) yapılarının daha rahat olduğunu da ekledi. Bağlı listede belli bir sıradaki elemana ulaşmak için listenin başından o kadar adım ilerlemek gerekir. Bu yapıyla iki ayrı liste tutmak gereksiz hesaplama yükü getirir.

### 10.3 Kod kusuru: Primitive Obsession

Hoca burada "code smell" kavramını tanıttı ve bunu "kod kusuru" diye çevirdiğini söyledi. Kod kusuru bir hata değildir. Kodun yazıldığı genel programlama yaklaşımının (örneğin nesneye yönelik programlama) ve özel olarak programlama dilinin (Java, C# vb.) önerilerine ve standart uygulamalarına uymayan, esnek olmayan, yanlış biçimde kurulmuş bir çözümdür. Paralel adet dizisinin özel bir adı vardır: **Primitive Obsession**, yani ilkel türlerin aşırı ve takıntılı biçimde kullanılması. Bu şekilde problem çözülebilir, ama doğru bir modelleme değildir.

İyi bir tasarım, problemle aynı düzeyde parçalara ayrılabilen bir tasarımdır. Buradaki problem, kullanım senaryosunun 4. adımındaki satış kalemi maddesidir: satış ile ürün arasında bir ilişki vardır, ama her satış işleminde bu ilişkinin adet bilgisi değişir. Yani problemin bir alt parçası vardır.

### 10.4 Doğru çözüm: SatışKalemi

Satış ile ürün arasındaki doğrudan ilişki kırılır ve araya **SatışKalemi** sınıfı girer:

- Bir satış bir ya da daha fazla satış kalemi içerir (Satış 1 → 1..* SatışKalemi).
- Her satış kalemi bir ürünle ilişkilidir (SatışKalemi 1 → 1 Ürün).
- Adet için en doğru, en uygun yer SatışKalemi'dir (`adet: int`).

Hoca, sınıfa başka bir ad da verilebileceğini, ama müşterinin kullandığı terimle (satış kalemi) adlandırmanın, ileride geri dönüp baktığında müşteriyle aynı dili konuşmayı sağlayacağı için en doğrusu olduğunu söyledi.

### 10.5 Aynı örüntü: abonelik

Bu örüntü başka problemlerde de görülür. Bir internet servis sağlayıcısının bir dolu paketi vardır: erişim hakkı, kota, yükleme ve indirme hızı, ücret. Her müşteri farklı bir pakete abonedir ve aboneliklerin başlangıç ve bitiş tarihleri vardır. Bu tarihler tarifeye konamaz, çünkü bir tarifeye çok sayıda müşteri abonedir; "hangi müşterinin başlangıç tarihi?" sorusu yanıtsız kalır. Bu yüzden müşteri ile tarife doğrudan ilişkilendirilmez:

```text
Müşteri ---> Abonelik ---> Tarife
             - başlangıç tarihi
             - bitiş tarihi
```

Müşterinin aboneliği vardır, bir abonelik de bir tarifeyle ilişkilidir. Başlangıç ve bitiş tarihi gibi bilgiler aboneliğin niteliğidir.

### 10.6 Ödeme

Son olarak ödeme eklendi. Ödeme kasada saklanabilir gibi görünse de mutlaka belli bir satıştan kaynaklandığı için satışla ilişkilendirilmesi doğrudur: bir satış mutlaka bir ödeme içerir (Satış 1 → 1 Ödeme).

Hoca bu sırada araçtaki çizgi bükme seçeneklerinden (HV, VH) bahsederken yatay (*horizontal*) ve dikey (*vertical*) kelimelerini karıştırmamak için bir ipucu verdi: *horizon* "ufuk" demektir ve ufuk yataydır; ayrıca "horizontal" kelimesindeki E harfinin ortasındaki çizgi yataydır. *Vertical* ise V harfiyle başlar; dik açı gösterilirken çizilen köşe işareti V harfine benzer.

Kasa için şube ilişkisini gösteren `şubesi: Şube`, Şube için de `kasalar: LinkedList<Kasa>` üye alanları yazıldı. Hoca, her okun hangi üye alana karşılık geldiğini şemada tek tek yazmanın zorunlu olmadığını, bu ayrıntıların daha çok tasarımda belirleneceğini söyledi.

Derste çizilen son alan modeli (ekrandan, 02:10:00):

| Kaynak | İlişki | Hedef | Nicelik |
|---|---|---|---|
| Kasa | ilişki (tek yönlü) | Satış | 1 → * |
| Şube | parça-bütün (boş elmas Şube tarafında) | Kasa | 1 → 1..* |
| Kasa | ilişki (tek yönlü) | Kasiyer | 1 → 0..1 |
| Satış | ilişki (tek yönlü) | Kasiyer | * → 1 |
| Şube | ilişki (tek yönlü) | Ürün | 1 → * |
| Satış | ilişki (tek yönlü) | SatışKalemi | 1 → 1..* |
| SatışKalemi | ilişki (tek yönlü) | Ürün | 1 → 1 |
| Satış | ilişki (tek yönlü) | Ödeme | 1 → 1 |

| Sınıf | Üye alanlar |
|---|---|
| Ürün | `tanım, barkod : String`; `fiyat, KDV : double` |
| Satış | `tarih : Date` |
| SatışKalemi | `adet : int` |
| Kasa | `şubesi : Şube` |
| Şube | `kasalar : LinkedList<Kasa>` |
| Kasiyer | (derste yazılmadı) |
| Ödeme | (derste yazılmadı; toplam bedelin burada tutulması önerildi) |

Bu sırada bir öğrencinin ders duyuruları için farklı bir platform önermesi üzerine hoca, kullanılabilirliğin (en beceriksiz kullanıcının bile bir arayüzü ne kadar kolay kullanabildiği) bir yazılım kalitesi ölçütü olduğunu ve yazılım kalitesi konusunda kuramsal olarak işleneceğini belirtti.

## 11. Ders Notundaki Alan Modeliyle Karşılaştırma

Hoca derste kurulan modeli ders notundaki alan modeliyle karşılaştırdı. Ders notundaki model şöyleydi (ekrandan, 02:10:00):

| Kaynak | İlişki | Hedef | Nicelik |
|---|---|---|---|
| Satış | parça-bütün (dolu elmas Satış tarafında) | SatışKalemi | 1 → 1..* |
| SatışKalemi | "içerir »" | Ürün | 1 → 1 |
| Satış | "içerir" | Ödeme | 1 → 1 |
| Şube | "stoklanır" | Ürün | 1 → * |
| Şube | parça-bütün (dolu elmas Şube tarafında) | Kasa | |
| Kasa | "« kaydeder" | Satış | |

| Sınıf | Üye alanlar |
|---|---|
| SatışKalemi | `miktar : int` |
| Ürün | `tanim : String`; `fiyat, kdv : double`; `barkod : String` |
| Satış | `tarih : Date` |
| Şube | `ad, adres : String` |
| Ödeme | `miktar : double` |
| Kasa | (yok) |

Farklar ve hocanın yorumları:

- Ders notunda ilişkilerin mantıksal adları (stoklanır, içerir, kaydeder) yazılmıştır. Hoca, ilişkinin niteliğini (adını) yazmanın şart olmadığını, ama niceliğini yazmanın gerektiğini söyledi.
- Ders notunda Kasa → Satış ilişkisinde satış tarafındaki yıldızın düştüğünü, oraya yıldız konması gerektiğini belirtti; bunu ciddi bir kusur olarak nitelendirdi. Satış → Ödeme ilişkisinde de bir niceliğin unutulduğunu söyledi.
- Ders notunda parça-bütün ilişkileri dolu elmasla (daha güçlü sahiplik) çizilmiştir; hoca bunun kavramsal modelde çok fark etmediğini söyledi.
- Ödeme miktarının ödemenin üye alanı olarak gösterilmesi mantıklıdır. Her satışta kalemlerin fiyatı ile adedi çarpılıp toplanarak bulunabilir, ama bunu sürekli hesaplamak yerine satış kesinleşip ödeme kabul edildiğinde bir kez hesaplayıp saklamak daha yararlıdır.
- Derste kurulan modelde ek olarak Kasiyer vardır.

## 12. Nesneye Yönelik Tasarıma Giriş

Analizde işin ne olduğu anlaşıldı; tasarımda bunun nasıl çözüleceği ayrıntılı biçimde yürütülür. Hoca, koddan başka üretilen her şeyin "artifact" olarak adlandırıldığını hatırlattı. Slayttaki giriş şöyleydi (ekrandan, 02:15:00):

- "Nasıl?" sorusuna yanıt aranır.
- Nesne modeli: analizden tasarıma. Doğrudan problem alanı ile ilgili nesnelerden oluşan model, yardımcı nesnelerle zenginleştirilir.
- Ana işlem grupları:
  - Nesne tasarımı: problem alanı ile ilgili nesneler.
  - Sistem tasarımı: alt yapıyı ve gereçleri oluşturan nesneler.
- Sistem katmanında bulunabilecek bileşenler:
  - Yazılım mimarisi: istemci-sunucu, eşler arası, olay tabanlı vb.
  - Kullanıcı arayüzü
  - Veri yönetimi
  - Ağ programlama
- Sistem katmanını çoğunlukla kendimiz sıfırdan oluşturmayız, hazır altyapı programlarını (framework) kullanırız.

Az önce oluşturulan alan modeli metotlarla ve yeni keşfedilecek yardımcı nesnelerle zenginleştirilir. Nesne tasarımı ile sistem tasarımı birbirinden tamamen bağımsız değildir, etkileşim içindedir. Sistem tasarımındaki her alt başlık (mimari, kullanıcı arayüzü, verinin nasıl saklanıp indeksleneceği, ağ haberleşmesi) ayrı bir uzmanlık alanıdır. Bunlar ücretli ya da açık kaynak çeşitli framework ve kod kütüphaneleriyle büyük ölçüde kolaylaştırıldığı için dersin odağı nesne tasarımıdır.

### 12.1 İyi tasarımın öznel ölçütleri

- **Parçalara ayrılabilirlik:** Tasarımın, üzerinde çalışılan problemle aynı düzeyde parçalara ayrılabilmesi.
- **Birleştirilebilirlik:** Bir parçanın başka tasarımlarda da kullanılabilecek şekilde diğer parçalarla birleştirilebilmesi.
- **Anlaşılabilirlik:** Bir parçanın hem kendi içinde kolay anlaşılabilmesi hem de onu anlamak için ilişkide olduğu diğer parçalara mümkünse ihtiyaç duyulmaması.
- **Süreklilik:** Yapılacak küçük değişikliklerin etkilerinin mümkün olduğunca az sınıfa yayılması. Örneğin derste kurulan modelde kasa sınıfı satış sınıfına bağımlıdır; satış sınıfında yapılan bir değişiklik kasa sınıfında hata ortaya çıkarabilir. Bunun mümkün olduğunca az olması istenir.
- **Koruma:** Büyük değişikliklerin mümkün olduğunca az yayılması.

Bu ölçütler biraz özneldir; daha nesnel ilkelere ihtiyaç vardır. Bunların en temel ikisi **bağlaşım** (*coupling*) ve **uyum**dur (*cohesion*). Bu iki ilke hem birbirine hem de uygulama alanına bağlıdır. Başka ilkeler de vardır, ama odak bu ikisidir. Bağlaşımın düşük, uyumun yüksek olması istenir.

## 13. Bağlaşım ve Bağlaşımın Ölçülmesi

### 13.1 Tanım

Bağlaşım, bir parçanın diğer parçalara bağımlılık oranı ya da onlarla ilişkide olma düzeyidir. Parça sınıf, paket ya da modül düzeyinde düşünülebilir, ama genelde sınıf düzeyinde konuşulur. Bağımlılık şu durumlarda doğar: bir sınıf diğerinin hizmetlerinden yararlanıyorsa, onun iç yapısından ya da çalışma ilkelerinden haberdar olması gerekiyorsa veya aralarında kalıtım (genelleme-özelleşme) ilişkisi varsa. UML sınıf şemasında bir sınıftan diğerine ok varsa o yönde bir bağımlılık vardır; çift yönlü ok varsa çift yönde bağımlılık vardır.

### 13.2 İki tasarımın karşılaştırılması

Hoca aynı problemi çözen iki tasarım çizdi (ekrandan, 02:25:00):

```text
Tasarım I                 Tasarım II
A --1--> B                A --1--> B
         |                |
         1                1
         v                v
         C                D   (A --1--> D)
```

Yani Tasarım I'de A → B ve B → C, Tasarım II'de A → B ve A → D ilişkileri vardır. Önce öğrencilere hangisinin bağlaşımının daha düşük olduğu soruldu. Hoca ilk çizimde bir niceliği yıldız yapmıştı, sonra bunun yanıltıcı olabileceğini söyleyerek düzeltti.

> **Hocanın vurgusu:** Tanımdaki anahtar kelime şudur: ilişkide bulunulan diğer **sınıfların** sayısı arttıkça bağlaşım artar, **nesnelerin** sayısı değil. Niceliğin yıldız olmasına kanmayın; B ile D arasındaki bağlaşım, yıldız olsa da olmasa da bağlaşım açısından aynıdır.

Bağlaşım önce sınıf düzeyinde hesaplanır: bir sınıfın bağlaşımı, ihtiyaç duyduğu (ok çizdiği) sınıf sayısıdır. Sonra sistem düzeyinde iki ölçüt tanımlandı: toplam bağlaşım ve en büyük bağlaşım. Hoca, en büyük bağlaşım ölçütünü oyun kuramındaki yaklaşımla açıkladı: birden fazla plan varken genelde en kötü durumda en az risk oluşturan seçim yapılır. Bağlaşımın düşük olması istendiği için en kötü hâlden, yani en büyük bağlaşımdan kaçınılır. En küçük bağlaşım ölçütü işe yaramaz, çünkü iki tasarımda da sıfır değeri vardır.

Ekrandaki hesap (ekrandan, 02:30:00):

| Ölçüt | Tasarım I | Tasarım II |
|---|---|---|
| bağ(A) | 1 | 2 |
| bağ(B) | 1 | 0 |
| bağ(C) / bağ(D) | 0 | 0 |
| Toplam bağlaşım | 2 | 2 |
| En büyük bağlaşım | 1 | 2 |

> **Ders sonrası not:** Karedeki Tasarım II notunda üçüncü sınıf "bağ(C)" diye yazılmış; Tasarım II'deki sınıf D olduğu için bu değer bağ(D)'dir.

Toplamlar eşit çıktığı için en büyük bağlaşıma bakıldı. En kötü durumda Tasarım II daha kötü bir duruma düştüğü için (en büyük bağlaşım 2) Tasarım I tercih edildi.

### 13.3 Dolaylı bağlaşım

Sonra şu fark edildi: Tasarım I'de A, B'ye; B de C'ye bağlıdır. A'nın kaynak kodu C olmadan kullanılamaz, çünkü A'yı kullanmak için B'ye, B'yi kullanmak için de C'ye ihtiyaç vardır. Yani A ile C arasında dolaylı bir bağlantı vardır. Dolaylı ilişkilerin hesaba katılıp katılmayacağı genel kalite politikasına bağlıdır. Katılacaksa doğrudan bağlaşımla aynı ağırlıkla katılması doğru olmaz; hoca dolaylı bağlaşımı yarım bağlaşım olarak saydı.

Bu durumda Tasarım I'de bağ(A) 1'den 1,5'e, toplam bağlaşım 2'den 2,5'e, en büyük bağlaşım 1'den 1,5'e çıktı. Tasarım II'de dolaylı ilişki olmadığı için değerler değişmedi (ekrandan, 02:30:00):

| Ölçüt (dolaylı ilişki yarım ağırlıkla) | Tasarım I | Tasarım II |
|---|---|---|
| bağ(A) | 1,5 | 2 |
| bağ(B) | 1 | 0 |
| bağ(C) / bağ(D) | 0 | 0 |
| Toplam bağlaşım | 2,5 | 2 |
| En büyük bağlaşım | 1,5 | 2 |

Bu kez ölçütler çelişti: toplam bağlaşıma bakılırsa Tasarım II, en büyük bağlaşıma bakılırsa Tasarım I daha iyidir. Hoca kesin bir kazanan belirlenemediğini, iki tasarımın da olabileceğini söyleyip Tasarım I'i seçti.

## 14. Uyum ve Katmanlı Mimari

### 14.1 Tanım ve yararları

Uyum, bir parçanın sorumluluklarının birbirleriyle uyumlu olmasıdır. Hoca bu tanımın tanımlanan kavramı kullanarak açıklandığını, yani bir "tavuk-yumurta" durumu olduğunu belirtti ve daha net bir tanım verdi: uyum, bir parçanın sorumluluklarının birbirine yakın alanda olma düzeyidir.

Yüksek uyumun yararları:

- Sınıfın anlaşılması kolaylaşır.
- Sorumlulukları uyumlu bir sınıfın benzer ihtiyaçlarda yeniden kullanılabilme olasılığı artar.
- Bakım kolaylaşır, çünkü sınıfın değişikliklerden etkilenme olasılığı düşer. Bir gereksinim değiştiğinde uyumu yüksek bir sınıf o sorumluluklara hiç bulaşmadığı için etkilenmez.

Genelde düşük bağlaşım gözetilerek yapılan iyi bir tasarım yüksek uyumu da beraberinde getirir. Tersi de doğrudur: yüksek bağlaşımlı kötü bir tasarımın uyumu da genellikle düşüktür.

### 14.2 Kalıcılık örneği

Hoca ilginç bir durum gösterdi. Sistemin kalıcılığının sağlanması gerekir; bu yüzden bir veritabanı olacak ve nesnelerin durumları saklanacak. İki tasarım karşılaştırıldı (ekrandan, 02:35:00):

- **Tasarım I:** A, B ve C kendilerini veritabanına kendileri yazar ve oradan kendileri okur. A → B, B → C ilişkilerinin yanında A, B ve C'den «DB»'ye birer bağımlılık vardır.
- **Tasarım II:** Bu işlerden sorumlu ayrı bir V sınıfı vardır ("veritabanı"nın V'si). V bu işi yapacaksa A, B ve C nesnelerinin durum bilgilerine sahip olmalıdır; bu yüzden V'den A, B ve C'ye ilişkiler ve V'den «DB»'ye bir bağımlılık vardır.

Bağlaşım sayıldığında (ekrandan, 02:40:00):

| Ölçüt | Tasarım I | Tasarım II |
|---|---|---|
| Toplam bağlaşım (tek yönlü) | 5 | 6 |
| Toplam bağlaşım (veritabanı ilişkileri çift yönlü) | 8 | 11 |

Tasarım I'de 2 sınıflar arası ilişki ile 3 veritabanı ilişkisi vardır (toplam 5). Veritabanı katmanı da sınıfların kayıt yapısını bilecekse bu üç ilişki çift yönlü olur ve toplam 8'e çıkar. Tasarım II'de A → B, B → C, V'den A, B ve C'ye üç ilişki ve V → DB ilişkisi vardır (toplam 6). V–DB ilişkisi çift yönlü yapılınca 7 olur. Nesneler değiştiklerinde bunu anında V'ye bildirmeleri gerekiyorsa V ile A, B ve C arasındaki ilişkiler de çift yönlü olur.

<!-- BELİRSİZ: Karede Tasarım II'nin çift yönlü toplamı 11 olarak yazılmış ve hoca da 11 dedi; karedeki çizgiler sayıldığında 6 ilişkiden 4'ü çift yönlüdür ve toplam büyük olasılıkla 10'dur. Ayrıca karedeki notta bu değer "topBağÇift(I)" diye etiketlenmiş; Tasarım II'ye aittir. Sonuç (Tasarım II'nin bağlaşımının daha yüksek olması) değişmez. -->

Bağlaşıma bakarak Tasarım I'i seçmek yanlış bir karar olur. Diyelim ki veritabanı değişti: ticari bir veritabanının lisans bedelleri pahalı gelmeye başladı ve açık kaynak bir veritabanına geçilecek, ya da ilişkisel veritabanı yerine başka türde (örneğin uzamsal) bir veritabanı kullanılacak. Tasarım I'de bu değişikliğe ait kodların bütün iç mantık sınıflarında yazılması gerekir. Tasarım II'de ise yalnız V sınıfını değiştirmek yeter. Örnekte yalnız üç sınıf vardır, ama gerçekte kalıcılığı sağlanması gereken yüzlerce sınıf olacaktır; değişikliği yüz yerde mi, bir yerde mi yapmak daha iyidir? Tasarım II'de bir terslik çıksa bile iş mantığı sınıflarının kodu bundan etkilenmez, yalnız V etkilenir.

> **Hocanın vurgusu:** Burada bağlaşıma bakmadan doğrudan uyuma bakılır. Tasarım I'de her sınıfın hem iş mantığıyla ilgili hem de sistem (kalıcılık) katmanıyla ilgili sorumlulukları vardır; uyum düşüktür. Tasarım II'de A, B ve C yalnız iş mantığıyla, V ve DB yalnız veritabanı katmanıyla uğraşır; herkes kendi işine odaklanmıştır ve uyum yüksektir. Bu yüzden karar Tasarım II'dir.

Bu örnek, katmanlı bir mimarinin (iş mantığı katmanı ve veritabanı katmanı) neden işe yaradığını gösterir.

> **Ek bilgi (derste anlatılmadı):** Kalıcılık işini iş mantığı sınıflarından ayıran bu yaklaşım, uygulamada genellikle "veri erişim katmanı" ya da "veri erişim nesnesi" (DAO, *Data Access Object*) adıyla bilinir. Amaç, veritabanı teknolojisi değiştiğinde yalnız bu katmanın değişmesini sağlamaktır.

## 15. Tasarım Kalıpları

Hoca tasarım kalıpları (*design patterns*) konusunun ayrıntısını sonraki çalışmalara bıraktı, ama önemini vurguladı. Tasarım kalıpları, modelleme alanında sık karşılaşılan problemler için doğru, düzgün, esnek ve iyi çözüm önerileridir. Bina mimarisinde de tasarım kalıpları vardır; yazılım tasarım kalıplarıyla ilgili de UML kadar çok kitap bulunması konunun önemini gösterir.

> **Hocanın vurgusu:** Yazılım geliştirme alanında çalışacaksanız tasarım kalıplarını bilmeniz gerekir.

## Örnek Sorular

**Soru 1** (ekrandan, 02:25:00; derste sözlü, 02:21:15)

Aşağıdaki iki tasarımdan hangisinin bağlaşımı daha düşüktür?

```text
Tasarım I : A --1--> B,  B --1--> C
Tasarım II: A --1--> B,  A --1--> D
```

> **Çözüm (derste verildi):** Sınıf bağlaşımları Tasarım I için bağ(A)=1, bağ(B)=1, bağ(C)=0; Tasarım II için bağ(A)=2, bağ(B)=0, bağ(D)=0. Toplam bağlaşım ikisinde de 2'dir. En büyük bağlaşım Tasarım I'de 1, Tasarım II'de 2'dir; en kötü durumdan kaçınma ölçütüyle Tasarım I seçilir. A'nın C'ye dolaylı bağımlılığı yarım ağırlıkla katılırsa Tasarım I'de toplam 2,5, en büyük 1,5 olur. Bu durumda toplam ölçüte göre Tasarım II, en büyük ölçüte göre Tasarım I daha iyidir; kesin bir kazanan yoktur (ekrandan, 02:30:00).

**Soru 2** (ekrandan, 02:35:00; derste sözlü, 02:34:04)

A, B ve C sınıflarının durumları bir veritabanında saklanacaktır. Tasarım I'de her sınıf kendini veritabanına kendisi yazar ve okur. Tasarım II'de bu işten sorumlu ayrı bir V sınıfı vardır ve V, A, B ve C'nin durum bilgilerine erişir. Hangi tasarım seçilmelidir?

> **Çözüm (derste verildi):** Bağlaşım sayıları Tasarım II'yi daha kötü gösterse de (5'e karşı 6; çift yönlü ilişkilerle 8'e karşı daha fazla) Tasarım II seçilmelidir. Tasarım II'de uyum yüksektir: iş mantığı sınıfları yalnız iş mantığıyla, V yalnız kalıcılıkla uğraşır. Veritabanı değiştiğinde yalnız V değişir; Tasarım I'de ise bütün iş mantığı sınıfları değişir.

**Soru 3** (derste sözlü, 01:48:05)

Market kasası alan modelinde bir satışta bir üründen kaç adet alındığı bilgisi hangi sınıfta tutulmalıdır?

> **Çözüm (derste verildi):** Üründe tutulursa her yeni satış önceki adedin üzerine yazar ve geçmiş satışlar tutarsız görünür. Satışta paralel `ürünler[]` ve `adetler[]` dizileri tutmak "Primitive Obsession" kod kusurudur. Doğru çözüm, Satış ile Ürün arasına SatışKalemi sınıfını koymaktır: Satış 1 → 1..* SatışKalemi, SatışKalemi 1 → 1 Ürün; adet SatışKalemi'nin üye alanıdır.

**Soru 4** (derste sözlü, 00:41:48)

Yemek kartıyla ödemede fiş yerine makbuz basılıyorsa bu durum kullanım senaryosu şemasında nasıl gösterilir?

> **Çözüm (derste verildi):** "Yemek Kartı `«include»` Makbuz basma" (yemek kartında makbuz mutlaka basılır) ve "Makbuz basma `«extend»` Fiş basma" (makbuz basma fiş basmanın bir varyasyonudur). Makbuz basma fiş basmanın özelleşmiş hâli sayılarak `«extend»` yerine kalıtım (genelleme) oku da kullanılabilir (ekrandan, 00:40:00).

## Dersin Toparlaması

Bu derste nesneye yönelik çözümleme süreci market kasası örneği üzerinden tamamlandı. Önce satış işlemi kullanım öyküsü bir kullanım senaryosu şemasına dönüştürüldü. Her durumda yapılan adımlar `«include»`, yalnız bazı durumlarda yapılan varyasyonlar `«extend»` ile gösterildi. Şemanın bir akış şeması olmadığı, aktörden senaryoya yalnız düz çizgi çizildiği ve ok yönlerinin tutarlı olması gerektiği vurgulandı. Ardından gereksinim metni ve senaryo metnindeki isimler taranarak aday sınıflar çıkarıldı. Adaylar saklanan bilgi, gereksinim duyulan hizmetler ve gerekli varlıklar kurallarıyla elendi; Kasa, Satış, SatışKalemi, Ürün, Şube, Kasiyer ve Ödeme sınıflarından oluşan alan modeli kuruldu. Adet bilgisinin yeri tartışılırken ara sınıf örüntüsü ve "Primitive Obsession" kod kusuru tanıtıldı.

Dersin son bölümünde nesneye yönelik tasarıma giriş yapıldı. Nesne tasarımı ile sistem tasarımı ayrıldı ve iyi tasarımın en temel iki nesnel ilkesi olan bağlaşım ve uyum işlendi. Bağlaşım için toplam ve en büyük bağlaşım ölçütleri ile dolaylı bağlaşım hesabı gösterildi. Kalıcılık örneğinde, bağlaşım sayısı daha yüksek olsa bile uyumu yüksek, katmanlı tasarımın neden tercih edildiği açıklandı. Tasarım kalıpları konusu, yazılım geliştirme alanında çalışacak herkes için önemli bir sonraki konu olarak işaret edildi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
